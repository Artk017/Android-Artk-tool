package com.artk.tool.hook.browser

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.BrowserSimpleModeController
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 移除简洁模式左上角的「退出简洁模式」按钮及其引导气泡。
 *
 * 核验版本：com.heytap.browser 40.10.26.1 / OPlusOS V17。
 * `SimpleFrame.g0()` 是宿主自带的可见性判定：
 *  - `G0()` 用它决定是否把 exitView（R.id.epf / simple_home_exit_view）设为 GONE；
 *  - `x0()` 用它决定是否显示「点击切换默认模式」气泡。
 * 因此开关开启时让 g0() 恒返回 true，一个 Hook 同时去掉按钮和气泡，
 * 不需要改布局，也不会影响非简洁模式页面。
 */
object BrowserExitButtonHook {

    const val FEATURE_ID = "browser_remove_exit_button"

    private const val TAG = "ArtkTool"
    private const val SIMPLE_FRAME = "com.heytap.browser.main.home.simple.ui.SimpleFrame"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val clazz = runCatching { Class.forName(SIMPLE_FRAME, false, classLoader) }.getOrNull()
            ?: run {
                xp.log(Log.WARN, TAG, "移除退出按钮：SimpleFrame 不存在")
                return false
            }
        val method = clazz.declaredMethods.firstOrNull {
            it.name == "g0" && it.parameterTypes.isEmpty() && it.returnType == java.lang.Boolean.TYPE
        } ?: run {
            xp.log(Log.WARN, TAG, "移除退出按钮：g0() 签名未命中")
            return false
        }

        return runCatching {
            xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val enabled = HookPrefs.isEnabled(prefs, FEATURE_ID) &&
                    HookPrefs.isEnabled(prefs, BrowserSimpleModeController.FEATURE_ID)
                if (enabled) true else chain.proceed()
            }
            HookLog.info(xp, TAG, "移除退出按钮 Hook 已注册")
            true
        }.getOrElse {
            xp.log(Log.WARN, TAG, "移除退出按钮 Hook 注册失败: ${it.message}")
            false
        }
    }
}
