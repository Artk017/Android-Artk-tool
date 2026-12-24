package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.graphics.Color
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.Log
import android.widget.TextView
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.core.HookPrefs
import java.lang.reflect.Method

/**
 * 功能：状态栏时钟「小时位的 1」显示红色（statusbar_clock_red_one）。
 *
 * 【定位过程，真机 PJZ110 / ColorOS V17 / SystemUI 17.99.02，全部经 hooklab 反编译确认】
 *  - 状态栏时钟真实类不是 AOSP 的 Clock，而是 com.oplus.systemui.statusbar.widget.StatClock
 *    （继承 com.android.systemui.statusbar.policy.Clock）。还有 OplusKeyguardStatusBarClock /
 *    SimpleQsClock 等同族控件。
 *  - StatClock 重写了 setText(CharSequence, BufferType)，内部有去重：
 *      if (TextUtils.equals(charSequence, getText())) return;
 *    所以「先 proceed 再 setText 红色 Spannable」无效——文本 toString 相同会被去重拦截。
 *  - 正解：hook TextView.setText(CharSequence, BufferType)，用 chain.proceed(newArgs)
 *    把传入参数直接替换成带 ForegroundColorSpan 的文本，从源头生效，任何路径都覆盖不了。
 *
 *  - 不短路、不 setTextColor：Span 优先级高于 setTextColor，时间整体色仍随 tint 与图标一致，
 *    仅小时位 '1' 恒红。hook 只对时钟类名匹配（含 Clock）的实例生效。
 *
 * 颜色：反射 com.android.systemui.R$color.red_clock_hour_color，失败回退 #FFE53935。
 */
object StatusBarRedOneHook {

    const val FEATURE_ID = "statusbar_clock_red_one"

    private const val TAG = "ArtkTool"

    /** 状态栏/锁屏/Q S 的时钟控件类名片段（运行时按 owner.javaClass.name 匹配）。 */
    private val CLOCK_MARKERS = listOf(
        "com.oplus.systemui.statusbar.widget.StatClock",
        "com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock",
        "com.oplus.systemui.qs.widget.SimpleQsClock",
        "com.android.systemui.statusbar.policy.Clock"
    )

    private val FALLBACK_RED = Color.parseColor("#FFE53935")

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val red = resolveSystemRed(classLoader).also {
            HookLog.info(xp, TAG, "$FEATURE_ID 颜色=${Integer.toHexString(it)}" +
                (if (it == FALLBACK_RED) "(回退)" else "(系统 red_clock_hour_color)"))
        }

        val tvClass = runCatching { Class.forName("android.widget.TextView", false, classLoader) }.getOrNull()
            ?: run {
                xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：TextView 类不存在")
                return false
            }

        // 只需 hook 2 参重载：1 参 setText(CharSequence) 内部最终也走 2 参。
        val method = findSetText(tvClass)
        if (method == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：TextView.setText(CharSequence,BufferType) 不存在")
            return false
        }

        val registered = runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                // TextView.setText 是系统高频调用：先查开关（HookPrefs 500ms 内存快照，零 IPC），
                // 关闭时直接放行，连类名匹配都不做，把额外开销压到最低。
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    chain.proceed()
                } else {
                    val owner = chain.thisObject
                    val isClock = owner != null && CLOCK_MARKERS.any { owner.javaClass.name == it }
                    if (!isClock) {
                        chain.proceed()
                    } else {
                        val original = chain.args.getOrNull(0) as? CharSequence
                        val marked = if (original.isNullOrEmpty()) null else markOne(original, red)
                        if (marked == null) {
                            chain.proceed()
                        } else {
                            // 用替换后的参数调用原方法，从源头带上红色 Span。
                            chain.proceed(arrayOf<Any?>(marked, TextView.BufferType.SPANNABLE))
                        }
                    }
                }
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook TextView.setText(CharSequence,BufferType)")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    /** 时间字符串前 2 位（小时）里的 '1' 染红，返回带 Span 的文本；无 '1' 时返回 null。 */
    private fun markOne(time: CharSequence, red: Int): CharSequence? {
        val spannable = SpannableString(time)
        val limit = minOf(2, time.length)
        var changed = false
        for (i in 0 until limit) {
            if (time[i] == '1') {
                spannable.setSpan(ForegroundColorSpan(red), i, i + 1, 0)
                changed = true
            }
        }
        return if (changed) spannable else null
    }

    private fun resolveSystemRed(classLoader: ClassLoader): Int = runCatching {
        val rColor = Class.forName("com.android.systemui.R\$color", false, classLoader)
        val field = rColor.getDeclaredField("red_clock_hour_color")
        field.isAccessible = true
        field.get(null) as Int
    }.getOrElse { FALLBACK_RED }

    private fun findSetText(clazz: Class<*>): Method? =
        clazz.declaredMethods.firstOrNull {
            it.name == "setText" &&
                it.parameterTypes.size == 2 &&
                it.parameterTypes[0] == CharSequence::class.java &&
                it.parameterTypes[1] == TextView.BufferType::class.java
        }?.apply { isAccessible = true }
}
