package com.artk.tool.entry

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XSharedPreferences
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.callbacks.XC_LoadPackage
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.hook.systemui.StatusBarBluetoothIconHook

/**
 * 模块入口。由 `assets/xposed_init` 指定，LSPosed 加载模块时反射实例化。
 *
 * 当前阶段仅有 UI，本类只做两件事：
 *  1. 读取用户在界面里配置的开关；
 *  2. 把"当前宿主进程命中了哪些已开启的功能"写进日志，用于验证开关链路是否打通。
 *
 * 不注册任何实质 Hook —— 功能实现留到下一阶段按 [FeatureCatalog] 的加载点逐个补齐。
 */
class ArtkEntry : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        val packageName = lpparam.packageName ?: return
        // 模块自身进程被 LSPosed 注入时（New XSharedPreferences 前提）打点确认
        if (packageName == "com.artk.tool") {
            log("module app process injected: ${lpparam.processName}")
            return
        }
        val matched = FeatureCatalog.allFeatures.filter { feature ->
            feature.scope.packageName == packageName && HookPrefs.isEnabled(feature.id)
        }

        if (matched.isEmpty()) {
            // 没有开启的功能就不要污染宿主日志
            if (!HookPrefs.isScopedPackage(packageName)) return
            log("${lpparam.processName}: 已加载，无启用功能 | ${HookPrefs.debugState(packageName)}")
            return
        }

        log(
            "${lpparam.processName}: 命中 ${matched.size} 项 → " +
                matched.joinToString(", ") { it.title }
        )

        // 按 feature id 分派具体 Hook 实现。新增功能在此追加分支。
        for (feature in matched) {
            when (feature.id) {
                StatusBarBluetoothIconHook.FEATURE_ID ->
                    StatusBarBluetoothIconHook.apply(lpparam.classLoader)
            }
        }
    }

    private fun log(message: String) {
        XposedBridge.log("[$TAG] $message")
    }

    companion object {
        private const val TAG = "ArtkTool"
    }
}

/**
 * Hook 侧读取开关的入口。
 *
 * LSPosed 支持用 XSharedPreferences 读取模块自身的私有偏好文件，
 * 因此这里不需要 MODE_WORLD_READABLE（Android 17 上已不可用）。
 */
object HookPrefs {

    private const val MODULE_PACKAGE = "com.artk.tool"
    private const val FILE_NAME = "artk_module_prefs"
    private const val KEY_MASTER = "master_enabled"
    private const val KEY_PREFIX = "feature_"

    @Volatile
    private var cache: XSharedPreferences? = null

    private fun prefs(): XSharedPreferences? {
        val current = cache
        if (current != null) return current
        return runCatching {
            XSharedPreferences(MODULE_PACKAGE, FILE_NAME).also {
                it.makeWorldReadable()
                it.reload()
                cache = it
            }
        }.getOrNull()
    }

    fun isMasterEnabled(): Boolean =
        runCatching { prefs()?.getBoolean(KEY_MASTER, true) ?: true }.getOrDefault(true)

    fun isEnabled(featureId: String): Boolean {
        if (!isMasterEnabled()) return false
        return runCatching {
            prefs()?.getBoolean(KEY_PREFIX + featureId, false) ?: false
        }.getOrDefault(false)
    }

    fun isScopedPackage(packageName: String): Boolean =
        FeatureCatalog.allFeatures.any { it.scope.packageName == packageName }

    /** 诊断：Hook 侧偏好文件是否真的可读（写入 LSPosed 日志排查用）。 */
    fun debugState(packageName: String): String {
        val p = prefs()
        val file = p?.file
        val canRead = file?.canRead()?.toString() ?: "null"
        val master = runCatching { p?.getBoolean(KEY_MASTER, true)?.toString() }.getOrDefault("ERR")
        val feature = runCatching {
            p?.getBoolean(KEY_PREFIX + "statusbar_hide_bt_icon", false)?.toString()
        }.getOrDefault("ERR")
        return "pkg=$packageName file=${file?.absolutePath} canRead=$canRead " +
            "master=$master bt=$feature"
    }

    /** 供宿主进程内主动刷新（例如收到模块广播后），下一阶段接上。 */
    fun reload() {
        runCatching { prefs()?.reload() }
    }
}
