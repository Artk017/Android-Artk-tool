package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.app.AlarmManager
import android.content.Context
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong

/**
 * 功能：闹钟图标临近显示（statusbar_alarm_icon_window），12/10/8/6 小时可选。
 *
 * 【真机 PJZ110 / ColorOS V17 / SystemUI 17.99.02，全部经 hooklab 反编译确认】
 *  - `OplusPhoneStatusBarPolicyExImpl.updateAlarm(boolean)` 是入口，但有两条分支：
 *      * `!FeatureOption.isExpRegion()`（国内正式版）：
 *        `CommonSettingsValueProxy.getStatusBarAlarmIconState(context) == 1` → 直接 setIconVisibility 后 return，
 *        **完全不读 getNextAlarmClock()**。闹钟 app 只要存在启用的重复闹钟就把该设置保持为 1，
 *        于是周一到周六 19:50 的闹钟会让图标常驻 6 天——这正是要修的现象。
 *      * `isExpRegion()`：读 `alarmManager.getNextAlarmClock(-2)`，仅判 `triggerTime > 0`。
 *  - 两条分支最终都汇到 `StatusBarIconControllerImpl.setIconVisibility(String, boolean)`，
 *    且该类有 `public final Context mContext`，可直接取 AlarmManager。故选它做唯一 hook 点，
 *    不依赖混淆名、不受分支差异影响。
 *  - 反编译确认方法体（hooklab/reports/single/com_android_systemui_statusbar_phone_ui_StatusBarIconControllerImpl.java:372）：
 *    `setIconVisibility` 内含 `if (iconHolder == null || iconHolder.isVisible() == z) return` 去重，
 *    因此必须源头替换参数（libxposed Chain.proceed(Object[])），不能靠"事后补一次调用"。
 *
 * 【2026-12-20 修复：重复闹钟第二天不再显示】
 * 旧实现只在「窗口起点」与「响铃时刻」各 postDelayed 一次长延时刷新，
 * 而 Handler 延时基于 uptimeMillis（深睡冻结），几十小时的任务会被拖到很晚甚至丢失；
 * SystemUI 进程重启后静态排期归零，系统又不会因 ALARM_STATE 未变化再调 updateAlarm，
 * 于是必须手动开关一次闹钟（触发 NEXT_ALARM_CLOCK_CHANGED）才能恢复。
 * 现在改为 **30 秒周期重判定**：短延时 Handler 在息屏深睡后唤醒很快补上，
 * 每次用 System.currentTimeMillis()（wall clock）重新读 nextAlarmClock 并调用
 * setIconVisibility 走本 hook，天然覆盖跨天、重复闹钟、进程重启与深睡。
 */
object StatusBarAlarmIconWindowHook {

    const val FEATURE_ID = "statusbar_alarm_icon_window"

    private const val TAG = "ArtkTool"
    private const val CLASS_NAME = "com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl"
    private const val HOUR_MS = 60L * 60L * 1000L
    private const val POLL_INTERVAL_MS = 30_000L
    private const val LOG_INTERVAL_MS = 10L * 60L * 1000L

    /** 模式下标 → 提前小时数：0=默认(系统原样), 1=12h, 2=10h, 3=8h, 4=6h。 */
    private val HOURS = intArrayOf(0, 12, 10, 8, 6)

    private val handler = Handler(Looper.getMainLooper())
    private val loggedSlot = AtomicBoolean(false)
    private val lastAllowed = AtomicBoolean(false)
    private val lastLogAt = AtomicLong(0L)
    private val pollStarted = AtomicBoolean(false)

    /** 第一次真实 hook 命中后记录，供周期重判定反射调用原方法。 */
    @Volatile
    private var iconController: Any? = null

    @Volatile
    private var visibilityMethod: Method? = null

    @Volatile
    private var alarmSlot: String? = null

    private val pollTask = object : Runnable {
        override fun run() {
            runCatching { refresh() }
            handler.postDelayed(this, POLL_INTERVAL_MS)
        }
    }

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_NAME, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_NAME")
            return false
        }
        val method = clazz.declaredMethods.firstOrNull {
            it.name == "setIconVisibility" &&
                it.parameterTypes.size == 2 &&
                it.parameterTypes[0] == String::class.java &&
                it.parameterTypes[1] == java.lang.Boolean.TYPE
        }?.apply { isAccessible = true }
        if (method == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：setIconVisibility(String,boolean) 不存在")
            return false
        }

        val registered = runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (!HookPrefs.isMasterEnabled(prefs)) return@intercept chain.proceed()
                val hours = HOURS.getOrElse(
                    HookPrefs.getMode(prefs, FEATURE_ID, "0").toIntOrNull() ?: 0
                ) { 0 }
                val slot = chain.args.getOrNull(0) as? String
                if (hours <= 0 || slot == null || !isAlarmSlot(slot)) {
                    chain.proceed()
                } else {
                    if (loggedSlot.compareAndSet(false, true)) {
                        HookLog.info(xp, TAG, "$FEATURE_ID 命中闹钟 slot = $slot")
                    }
                    val owner = chain.thisObject
                    // 缓存反射入口，周期重判定不依赖系统再次调用 setIconVisibility。
                    iconController = owner
                    visibilityMethod = method
                    alarmSlot = slot
                    startPoll()

                    val trigger = nextAlarmTrigger(owner)
                    if (trigger <= 0L) {
                        // 取不到下次响铃（反射失败 / 无闹钟）时放行系统判定，
                        // 绝不因模块自身异常把图标永久隐藏，比原行为更糟。
                        chain.proceed()
                    } else {
                        val systemVisible = chain.args.getOrNull(1) as? Boolean == true
                        val allowed = (trigger - System.currentTimeMillis()).let {
                            it > 0 && it <= hours * HOUR_MS
                        }
                        logWindow(xp, hours, systemVisible, allowed, trigger)
                        // 源头替换参数：窗口外一律隐藏，窗口内保持系统判定
                        chain.proceed(arrayOf<Any?>(slot, systemVisible && allowed))
                    }
                }
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_NAME.setIconVisibility(String,boolean)")
            startPoll()
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    private fun startPoll() {
        if (pollStarted.compareAndSet(false, true)) {
            handler.post(pollTask)
        }
    }

    /** 周期重判定：调用原方法触发本 hook，用最新 wall clock 与 nextAlarmClock 重新算窗口。 */
    private fun refresh() {
        val owner = iconController ?: return
        val method = visibilityMethod ?: return
        val slot = alarmSlot ?: return
        // 传 true 作为 systemVisible；窗口内才会被放行，窗口外会被源头改成 false。
        runCatching { method.invoke(owner, slot, true) }
    }

    /** 避免 30 秒一次刷屏：只在窗口状态翻转时记，或最长每 10 分钟记一次。 */
    private fun logWindow(xp: XposedInterface, hours: Int, systemVisible: Boolean, allowed: Boolean, trigger: Long) {
        val now = System.currentTimeMillis()
        val changed = lastAllowed.compareAndSet(!allowed, allowed)
        if (changed || now - lastLogAt.get() > LOG_INTERVAL_MS) {
            lastLogAt.set(now)
            HookLog.info(xp, TAG, "$FEATURE_ID 窗口 ${hours}h: systemVisible=$systemVisible allowed=$allowed trigger=$trigger")
        }
    }

    /** AOSP 状态栏闹钟 slot 为 "alarm_clock"，宽松匹配防资源名差异。 */
    private fun isAlarmSlot(slot: String): Boolean =
        slot.equals("alarm_clock", ignoreCase = true) || slot.contains("alarm", ignoreCase = true)

    /** 从 mContext 取 AlarmManager，读下一次响铃时间（UTC 毫秒）；取不到返回 0。 */
    private fun nextAlarmTrigger(owner: Any?): Long {
        if (owner == null) return 0L
        return runCatching {
            val field = runCatching { owner.javaClass.getField("mContext") }.getOrNull()
                ?: owner.javaClass.declaredFields.firstOrNull { it.type == Context::class.java }
            val ctx = field?.apply { isAccessible = true }?.get(owner) as? Context ?: return 0L
            val am = ctx.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return 0L
            am.nextAlarmClock?.triggerTime ?: 0L
        }.getOrDefault(0L)
    }
}
