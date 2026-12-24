package com.artk.tool.hook.android

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.core.HookPrefs

/**
 * 功能：点击状态栏返回顶部模式（statusbar_scroll_to_top_mode），三档可选。
 *
 * hook `com.android.server.OplusScrollToTopRusHelper.isInWhiteList(...)` before：
 *  - "0" 默认：chain.proceed() 走系统白名单；
 *  - "1" 禁用：直接 return false；
 *  - "2" 移除白名单限制：直接 return true。
 *
 * 作用域 system_server（packageName == "android"），改完需重启系统生效。
 * libxposed 版：不调 chain.proceed() 即短路原方法，直接返回自造结果。
 */
object ScrollToTopModeHook {

    const val FEATURE_ID = "statusbar_scroll_to_top_mode"

    private const val TAG = "ArtkTool"
    private const val CLASS_NAME = "com.android.server.OplusScrollToTopRusHelper"
    private const val MODE_DISABLE = "1"
    private const val MODE_ALLOW = "2"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = runCatching { Class.forName(CLASS_NAME, false, classLoader) }.getOrNull()
        if (clazz == null) {
            HookLog.info(xp, TAG, "类不存在: $CLASS_NAME，statusbar_scroll_to_top_mode 未生效")
            return false
        }
        val target = clazz.declaredMethods.firstOrNull { it.name == "isInWhiteList" }
        if (target == null) {
            HookLog.info(xp, TAG, "类存在但无 isInWhiteList 方法: $CLASS_NAME")
            return false
        }
        val registered = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (!HookPrefs.isMasterEnabled(prefs)) return@intercept chain.proceed()
                when (HookPrefs.getMode(prefs, FEATURE_ID, "0")) {
                    MODE_DISABLE -> false
                    MODE_ALLOW -> true
                    else -> chain.proceed()
                }
            }
        }
        if (registered.isSuccess) {
            HookLog.info(
                xp, TAG,
                "已 hook $CLASS_NAME.isInWhiteList(${target.parameterTypes.joinToString(",") { it.simpleName }})"
            )
            return true
        }
        xp.log(Log.WARN, TAG, "hook 注册失败: $CLASS_NAME.isInWhiteList → ${registered.exceptionOrNull()?.message}")
        return false
    }
}
