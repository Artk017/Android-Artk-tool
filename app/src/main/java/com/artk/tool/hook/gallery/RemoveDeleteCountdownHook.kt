package com.artk.tool.hook.gallery

import android.os.CountDownTimer
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

object RemoveDeleteCountdownHook {
    const val FEATURE_ID = "gallery_remove_delete_countdown"
    private const val TIMER_CLASS = "com.oplus.aiunit.vision.ml7"
    private const val TAG = "ArtkTool"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val timerClass = runCatching { Class.forName(TIMER_CLASS, false, classLoader) }.getOrNull() ?: return false
        val start = runCatching { CountDownTimer::class.java.getDeclaredMethod("start") }.getOrNull() ?: return false
        val registered = runCatching {
            xp.hook(start).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val timer = chain.thisObject
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID) || timerClass != timer.javaClass) {
                    chain.proceed()
                } else {
                    runCatching {
                        timer.javaClass.getDeclaredMethod("onFinish").also { it.isAccessible = true }.invoke(timer)
                    }.onFailure { xp.log(Log.WARN, TAG, "永久删除确认按钮立即启用失败: ${it.message}") }
                    timer
                }
            }
        }
        if (registered.isFailure) {
            xp.log(Log.WARN, TAG, "永久删除倒计时 Hook 失败: ${registered.exceptionOrNull()?.message}")
        }
        return registered.isSuccess
    }
}
