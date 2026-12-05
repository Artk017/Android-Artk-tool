package com.artk.tool.hook.android

import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import com.artk.tool.entry.HookPrefs

/**
 * 功能：点击状态栏返回顶部模式（statusbar_scroll_to_top_mode），三档可选。
 *
 * 实现照 `_ref/LuckyTool-功能分析合集-20261205/三个功能-实现分析.md` 第 3 节复刻：
 *  - hook `com.android.server.OplusScrollToTopRusHelper.isInWhiteList(...)` before；
 *  - 值 "0"（默认）不干预 → 走系统白名单；
 *  - 值 "1"（禁用）setResult(false) → 所有应用都不响应；
 *  - 值 "2"（移除白名单限制）setResult(true) → 所有应用都允许。
 *
 * `isInWhiteList` 入参（包名/uid/ComponentName）不参与判断，直接改写返回值即可。
 * 作用域为 system_server（packageName == "android"），改完需重启系统才生效。
 */
object ScrollToTopModeHook {

    /** 对应 FeatureCatalog 里的功能 id。 */
    const val FEATURE_ID = "statusbar_scroll_to_top_mode"

    private const val TAG = "ArtkTool"
    private const val CLASS_NAME = "com.android.server.OplusScrollToTopRusHelper"

    private const val MODE_DISABLE = "1"
    private const val MODE_ALLOW = "2"

    fun apply(classLoader: ClassLoader): Boolean {
        val clazz = runCatching { XposedHelpers.findClass(CLASS_NAME, classLoader) }.getOrNull()
        if (clazz == null) {
            log("类不存在: $CLASS_NAME，statusbar_scroll_to_top_mode 未生效")
            return false
        }
        val target = clazz.declaredMethods.firstOrNull { it.name == "isInWhiteList" }
        if (target == null) {
            log("类存在但无 isInWhiteList 方法: $CLASS_NAME")
            return false
        }
        val registered = runCatching { XposedBridge.hookMethod(target, before) }
        if (registered.isSuccess) {
            log("已 hook $CLASS_NAME.isInWhiteList(${target.parameterTypes.joinToString(",") { it.simpleName }})")
            return true
        }
        log("hook 注册失败: $CLASS_NAME.isInWhiteList → ${registered.exceptionOrNull()}")
        return false
    }

    private val before = object : XC_MethodHook() {
        override fun beforeHookedMethod(param: MethodHookParam) {
            // 总开关关闭时退回系统默认行为
            if (!HookPrefs.isMasterEnabled()) return
            when (HookPrefs.getMode(FEATURE_ID, "0")) {
                MODE_DISABLE -> param.result = java.lang.Boolean.FALSE
                MODE_ALLOW -> param.result = java.lang.Boolean.TRUE
                // "0" 默认：不干预
            }
        }
    }

    private fun log(message: String) {
        XposedBridge.log("[$TAG] $message")
    }
}
