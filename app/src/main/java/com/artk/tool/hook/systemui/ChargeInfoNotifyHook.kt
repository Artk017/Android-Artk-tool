package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.graphics.drawable.Icon
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.artk.tool.R
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import kotlin.math.abs

/**
 * 通知栏充电信息（charge_info_notification）—— SystemUI 侧实现。
 *
 * 参考 LuckyTool 1.3.5_beta 的 `StatusBarBatteryInfoNotify`：它把监听挂在
 * SystemUI 进程，天然常驻。之前放在 app 进程的 ChargeInfoService 会被 ColorOS
 * 回收 / 开机自启被拦，重启后通知就不见了，因此改为在 SystemUI 内注册广播。
 *
 * 不 hook 任何 SystemUI 方法体，只用标准 Context.registerReceiver 监听：
 *  - `BATTERY_CHANGED`
 *  - `ADDITIONAL_BATTERY_CHANGED`（OPlus，system uid 高频下发）
 * 再加一个 3 秒轮询兜底，保证开关切换 / 拔电 / 广播缺失时也能收敛。
 */
object ChargeInfoNotifyHook {

    const val FEATURE_ID = "charge_info_notification"

    private const val TAG = "ArtkTool"
    private const val CHANNEL_ID = "artk_charge_info_sysui"
    private const val NOTIFICATION_ID = 20261205
    private const val ACTION_ADDITIONAL = "android.intent.action.ADDITIONAL_BATTERY_CHANGED"
    private const val POLL_INTERVAL_MS = 3000L

    @Volatile
    private var prefsRef: SharedPreferences? = null

    @Volatile
    private var registered = false

    @Volatile
    private var pollStarted = false

    @Volatile
    private var additional: Bundle? = null

    private val handler = Handler(Looper.getMainLooper())

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent?) {
            if (intent?.action == ACTION_ADDITIONAL) {
                intent.extras?.let { additional = Bundle(it) }
            }
            runCatching { refresh(context) }
                .onFailure { Log.w(TAG, "充电信息广播刷新失败: ${it.message}") }
        }
    }

    private val pollTask = object : Runnable {
        override fun run() {
            currentApplication()?.let { runCatching { refresh(it) } }
            handler.postDelayed(this, POLL_INTERVAL_MS)
        }
    }

    /** 由 ArtkEntry 的功能分发调用；真正注册在 SystemUI Application.onCreate 后完成。 */
    fun apply(xp: XposedInterface, prefs: SharedPreferences): Boolean {
        prefsRef = prefs
        val ctx = currentApplication()
        if (ctx != null) install(ctx, prefs)
        HookLog.info(xp, TAG, "充电信息通知 SystemUI 侧就绪（Context=${ctx != null}）")
        return true
    }

    /** SystemUI Application.onCreate 之后调用，保证有可靠 Context。 */
    fun install(context: Context, prefs: SharedPreferences? = prefsRef) {
        if (prefs != null) prefsRef = prefs
        if (!registered) {
            runCatching {
                val filter = IntentFilter().apply {
                    addAction(Intent.ACTION_BATTERY_CHANGED)
                    addAction(ACTION_ADDITIONAL)
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    context.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
                } else {
                    @Suppress("UnspecifiedRegisterReceiverFlag")
                    context.registerReceiver(receiver, filter)
                }
                registered = true
                Log.i(TAG, "充电信息广播已注册（SystemUI）")
            }.onFailure { Log.w(TAG, "注册充电信息广播失败: ${it.message}") }
        }
        if (!pollStarted) {
            pollStarted = true
            handler.post(pollTask)
        }
        runCatching { refresh(context) }
    }

    private fun refresh(context: Context) {
        val prefs = prefsRef
        if (prefs == null || !HookPrefs.isEnabled(prefs, FEATURE_ID)) {
            cancel(context)
            return
        }
        val extra = additional
        val sticky = runCatching {
            context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        }.getOrNull()

        val status = extra.intOr(
            "status",
            sticky?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        )
        val charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL
        if (!charging) {
            cancel(context)
            return
        }

        val plugType = extra.intOr(
            "chargeplugged",
            sticky?.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) ?: 0
        )
        val plugged = when (plugType) {
            BatteryManager.BATTERY_PLUGGED_AC -> "AC"
            BatteryManager.BATTERY_PLUGGED_USB -> "USB"
            BatteryManager.BATTERY_PLUGGED_WIRELESS -> "WIRELESS"
            else -> "Battery"
        }
        val level = extra.intOr(
            "level",
            sticky?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        )
        val temp = extra.intOr(
            "temperature",
            sticky?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) ?: 0
        ) / 10.0

        val chargerVoltageMv = extra.intOr("chargervoltage", 0)
        val voltage = if (chargerVoltageMv > 0) chargerVoltageMv / 1000.0
        else (sticky?.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0) ?: 0) / 1000.0

        val currentMa = abs(extra.intOr("batterycurrent", 0))
        val watt = voltage * currentMa / 1000.0

        val wireless = plugType == BatteryManager.BATTERY_PLUGGED_WIRELESS ||
            extra.intOr("wireless_fast_chg_type", 0) > 0
        val tech = resolveTech(
            chargerTechnology = extra.intOr("chargertechnology", 0),
            usbFastChgType = extra.intOr("fast_chg_type", 0),
            ppsMode = extra.intOr("pps_chg_mode", 0),
            wireless = wireless
        )

        val first = mutableListOf<String>()
        first += "充电中${if (level >= 0) " · $level%" else ""}"
        if (voltage > 0) first += "电压：${String.format("%.2f", voltage)} V"
        if (temp > 0) first += "温度：${String.format("%.1f", temp)} °C"

        val second = mutableListOf<String>()
        if (currentMa > 0) second += "电流：$currentMa mA"
        if (watt > 0) second += "功率：${String.format("%.1f", watt)} W"
        second += "技术：$tech"
        second += "方式：$plugged"

        val text = first.joinToString(" | ") + "\n" + second.joinToString(" | ")
        post(context, text, first.joinToString(" | "))
    }

    private fun post(context: Context, text: String, titleLine: String) {
        createChannel(context)
        val notification = Notification.Builder(context, CHANNEL_ID)
            // 通知由 SystemUI 上下文发出，int 资源 id 会落到 com.android.systemui 包里；
            // 用 Icon.createWithResource 显式指向模块自己的充电图标（白描电池+闪电）。
            .setSmallIcon(Icon.createWithResource("com.artk.tool", R.drawable.ic_charge_notify))
            .setContentTitle("充电信息")
            .setContentText(titleLine)
            .setStyle(Notification.BigTextStyle().bigText(text))
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setShowWhen(true)
            .setWhen(System.currentTimeMillis())
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()
        (context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.notify(NOTIFICATION_ID, notification)
    }

    private fun cancel(context: Context) {
        (context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.cancel(NOTIFICATION_ID)
    }

    private fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val existing = nm.getNotificationChannel(CHANNEL_ID)
        if (existing != null && existing.importance == NotificationManager.IMPORTANCE_DEFAULT) return
        val channel = NotificationChannel(CHANNEL_ID, "充电信息", NotificationManager.IMPORTANCE_DEFAULT).apply {
            description = "充电时显示电压、电流、功率等信息"
            setShowBadge(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        nm.createNotificationChannel(channel)
    }

    /** LuckyTool StatusBarBatteryInfoNotify.sendNotification 的 OPlusOSVERSION>=34 技术映射。 */
    private fun resolveTech(
        chargerTechnology: Int,
        usbFastChgType: Int,
        ppsMode: Int,
        wireless: Boolean
    ): String = when (chargerTechnology) {
        1 -> when (usbFastChgType) {
            3 -> "PD"
            4 -> "QC"
            else -> "Normal"
        }
        2 -> if (wireless) "AirVOOC" else "VOOC"
        3 -> when {
            usbFastChgType == 5 -> when (ppsMode) {
                1 -> "PrivatePPS"
                2 -> "PublicPPS"
                else -> "Normal"
            }
            usbFastChgType == 6 -> when (ppsMode) {
                3 -> "PublicUFCS"
                4 -> "PrivateUFCS"
                else -> "Normal"
            }
            else -> if (wireless) "AirVOOC" else "SUPERVOOC"
        }
        else -> "Normal"
    }

    private fun Bundle?.intOr(key: String, fallback: Int): Int =
        if (this != null && containsKey(key)) getInt(key) else fallback

    private fun currentApplication(): Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val current = runCatching { at.getMethod("currentApplication").invoke(null) }.getOrNull()
        if (current is Context) return@runCatching current
        val thread = at.getMethod("currentActivityThread").invoke(null)
        val field = at.getDeclaredField("mInitialApplication")
        field.isAccessible = true
        field.get(thread) as? Context
    }.getOrNull()
}
