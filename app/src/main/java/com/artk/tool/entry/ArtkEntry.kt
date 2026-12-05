package com.artk.tool.entry

import android.content.SharedPreferences
import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.hook.android.ScrollToTopModeHook
import com.artk.tool.hook.systemui.ChargeInfoNotificationHook
import com.artk.tool.hook.systemui.ChargingComponentHook
import com.artk.tool.hook.systemui.DisableHighVolumeWarningHook
import com.artk.tool.hook.systemui.RemoveUsbConnectDialogHook
import com.artk.tool.hook.systemui.StatusBarBluetoothIconHook

/**
 * libxposed API 102 模块入口（对应 META-INF/xposed/java_init.list）。
 *
 * 由 LSPosed 反射实例化并 attach framework，构造器里不要做任何初始化。
 * 偏好通过 [XposedInterface.getRemotePreferences] 走 Binder 读取，
 * 与 app 侧的 `XposedService.getRemotePreferences` 是同一份数据。
 */
class ArtkEntry : XposedModule() {

    private val tag = "ArtkTool"

    override fun onPackageLoaded(param: XposedModuleInterface.PackageLoadedParam) {
        val packageName = param.packageName ?: return

        // 共享的偏好读取器：宿主侧只需一份，传给各 Hook。
        val prefs = runCatching { getRemotePreferences(ModulePrefs.FILE_NAME) }.getOrNull()
        if (prefs == null) {
            log(Log.WARN, tag, "偏好读取器不可用，跳过 $packageName")
            return
        }

        val matched = FeatureCatalog.allFeatures.filter { feature ->
            feature.scope.packageName == packageName &&
                (feature.isModeFeature || ModulePrefs.isEnabled(prefs, feature.id))
        }

        if (matched.isEmpty()) {
            if (ModulePrefs.isScopedPackage(packageName)) {
                log(Log.INFO, tag, "$packageName: 已加载，无启用功能")
            }
            return
        }

        log(Log.INFO, tag, "$packageName: 命中 ${matched.size} 项 → ${matched.joinToString(", ") { it.title }}")

        var chargingHookApplied = false
        for (feature in matched) {
            when (feature.id) {
                StatusBarBluetoothIconHook.FEATURE_ID ->
                    StatusBarBluetoothIconHook.apply(this, param.defaultClassLoader, prefs)
                DisableHighVolumeWarningHook.FEATURE_ID ->
                    DisableHighVolumeWarningHook.apply(this, param.defaultClassLoader, prefs)
                ScrollToTopModeHook.FEATURE_ID ->
                    ScrollToTopModeHook.apply(this, param.defaultClassLoader, prefs)
                RemoveUsbConnectDialogHook.FEATURE_ID ->
                    RemoveUsbConnectDialogHook.apply(this, param.defaultClassLoader, prefs)
                ChargeInfoNotificationHook.FEATURE_ID ->
                    ChargeInfoNotificationHook.apply(this, param.defaultClassLoader, prefs)
                ChargingComponentHook.FEATURE_TECH, ChargingComponentHook.FEATURE_WATTAGE ->
                    // 两个开关共用同一 Hook，只注册一次
                    if (!chargingHookApplied) {
                        chargingHookApplied = true
                        ChargingComponentHook.apply(this, param.defaultClassLoader, prefs)
                    }
            }
        }
    }
}

/** Hook 侧读取 RemotePreferences 的入口（无 XSharedPreferences，无文件权限依赖）。 */
object ModulePrefs {

    const val FILE_NAME = "artk_module_prefs"
    const val KEY_MASTER = "master_enabled"
    private const val KEY_PREFIX = "feature_"

    fun isMasterEnabled(prefs: SharedPreferences): Boolean =
        runCatching { prefs.getBoolean(KEY_MASTER, true) }.getOrDefault(true)

    fun isEnabled(prefs: SharedPreferences, featureId: String): Boolean {
        if (!isMasterEnabled(prefs)) return false
        return runCatching { prefs.getBoolean(KEY_PREFIX + featureId, false) }.getOrDefault(false)
    }

    fun getMode(prefs: SharedPreferences, featureId: String, default: String = "0"): String =
        runCatching { prefs.getString(KEY_PREFIX + featureId, default) ?: default }
            .getOrDefault(default)

    fun isScopedPackage(packageName: String): Boolean =
        FeatureCatalog.allFeatures.any { it.scope.packageName == packageName }
}
