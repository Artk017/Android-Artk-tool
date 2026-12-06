package com.artk.tool.entry

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Feasibility
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.android.ScrollToTopModeHook
import com.artk.tool.hook.android.VolumeKeyFlashlightHook
import com.artk.tool.hook.packageinstaller.ApkInfoHook
import com.artk.tool.hook.packageinstaller.DisableAppDetailHook
import com.artk.tool.hook.packageinstaller.OplusInstallerHook
import com.artk.tool.hook.packageinstaller.SkipInstallPermissionHook
import com.artk.tool.hook.systemui.ChargingComponentHook
import com.artk.tool.hook.systemui.DisableHighVolumeWarningHook
import com.artk.tool.hook.systemui.RemoveRotationButtonHook
import com.artk.tool.hook.systemui.RemoveUsbConnectDialogHook
import com.artk.tool.hook.systemui.StatusBarBluetoothIconHook

/**
 * libxposed API 102 模块入口（对应 META-INF/xposed/java_init.list）。
 *
 * 由 LSPosed 反射实例化并 attach framework，构造器里不要做任何初始化。
 * 偏好通过 `XposedInterface.getRemotePreferences` 走 Binder 读取，
 * 与 app 侧的 `XposedService.getRemotePreferences` 是同一份数据。
 *
 * **挂载策略**：只要该包在作用域内、且功能在模块里已有实现（[FeatureCatalog]
 * 的 `implemented == true`），就无条件挂上 Hook，由 Hook 内部现读开关决定是否生效。
 * 早先的「包加载时开关为开才挂」有个硬伤：先关后开的功能永远不会补挂，
 * 用户必须重启宿主进程才能生效。改为无条件挂载后，开关切换在半秒内生效，
 * 代价由 [HookPrefs] 的 TTL 快照抵消，高频方法不会逐次走 IPC。
 */
class ArtkEntry : XposedModule() {

    private val tag = "ArtkTool"

    override fun onPackageLoaded(param: XposedModuleInterface.PackageLoadedParam) {
        val packageName = param.packageName ?: return

        // 共享的偏好读取器：宿主侧只需一份，传给各 Hook。
        val prefs = runCatching { getRemotePreferences(HookPrefs.FILE_NAME) }.getOrNull()
        if (prefs == null) {
            log(Log.WARN, tag, "偏好读取器不可用，跳过 $packageName")
            return
        }

        val matched = FeatureCatalog.allFeatures.filter { feature ->
            feature.scope.packageName == packageName &&
                feature.implemented &&
                // 免注入 / 仅模块类功能跑在 app 进程，宿主里没有可挂的点
                feature.feasibility != Feasibility.NO_INJECT &&
                feature.feasibility != Feasibility.MODULE_ONLY
        }

        if (matched.isEmpty()) {
            if (HookPrefs.isScopedPackage(packageName)) {
                log(Log.INFO, tag, "$packageName: 已加载，无已实现功能")
            }
            return
        }

        log(
            Log.INFO, tag,
            "$packageName: 挂载 ${matched.size} 项 → ${matched.joinToString(", ") { it.title }}"
        )

        // 充电动画的两个目标类只挂一次（瓦数功能同时包含 updateChargeAnim / updateAllIconAndBg）。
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
                RemoveRotationButtonHook.FEATURE_ID ->
                    RemoveRotationButtonHook.apply(this, param.defaultClassLoader, prefs)
                VolumeKeyFlashlightHook.FEATURE_ID ->
                    VolumeKeyFlashlightHook.apply(this, param.defaultClassLoader, prefs)
                DisableAppDetailHook.FEATURE_ID ->
                    DisableAppDetailHook.apply(this, param.defaultClassLoader, prefs)
                OplusInstallerHook.FEATURE_SKIP_SCAN, OplusInstallerHook.FEATURE_ALLOW_DOWNGRADE ->
                    OplusInstallerHook.apply(this, param.defaultClassLoader, prefs)
                ApkInfoHook.FEATURE_ID ->
                    ApkInfoHook.apply(this, param.defaultClassLoader, prefs)
                SkipInstallPermissionHook.FEATURE_ID ->
                    SkipInstallPermissionHook.apply(this, param.defaultClassLoader, prefs)
                ChargingComponentHook.FEATURE_WATTAGE ->
                    if (!chargingHookApplied) {
                        chargingHookApplied = true
                        ChargingComponentHook.apply(this, param.defaultClassLoader, prefs)
                    }
            }
        }
    }
}
