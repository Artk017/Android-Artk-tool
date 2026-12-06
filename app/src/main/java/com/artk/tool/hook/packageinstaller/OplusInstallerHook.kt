package com.artk.tool.hook.packageinstaller

import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.Chain
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Executable
import java.lang.reflect.Method

/**
 * OPlus 定制安装器：`OPlusPackageInstallerActivity` 上的两个纯拦截功能。
 *
 * - `installer_skip_scan`：before `checkToScanRisk(...)`，先手动调 `initiateInstall()`，
 *   再短路原方法；顺序不能反，否则安装流程会停在扫描前。
 * - `installer_allow_downgrade`：intercept `showVersionDialog(int)`，参数 7/8 时
 *   调 `startInstallFlow()` 跳过确认弹窗；其它类型正常放行。
 *
 * 类名与成员名取自 LuckyTool 1.3.5 的 V17 核验结果，不需要 DexKit。
 */
object OplusInstallerHook {

    const val FEATURE_SKIP_SCAN = "installer_skip_scan"
    const val FEATURE_ALLOW_DOWNGRADE = "installer_allow_downgrade"

    private const val TAG = "ArtkTool"
    private const val CLASS_ACTIVITY = "com.android.packageinstaller.oplus.OPlusPackageInstallerActivity"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val clazz = runCatching { Class.forName(CLASS_ACTIVITY, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "安装器 Hook 未生效：类不存在 $CLASS_ACTIVITY")
            return false
        }

        val initiateInstall = findNoArg(clazz, "initiateInstall")
        val startInstallFlow = findNoArg(clazz, "startInstallFlow")
        var anyHooked = false

        // 1) 跳过 APK 扫描
        val checkToScanRisk = findByName(clazz, "checkToScanRisk")
        if (checkToScanRisk != null && initiateInstall != null) {
            anyHooked = register(xp, prefs, checkToScanRisk, FEATURE_SKIP_SCAN) { chain ->
                // before：先推进安装，再掐掉扫描方法体。
                initiateInstall.invoke(chain.thisObject)
                null
            } || anyHooked
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_skip_scan 未挂载：checkToScanRisk=${checkToScanRisk != null} initiateInstall=${initiateInstall != null}"
            )
        }

        // 2) 允许降级 / 同版本覆盖
        val showVersionDialog = clazz.declaredMethods.firstOrNull {
            it.name == "showVersionDialog" &&
                it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == java.lang.Integer.TYPE
        }?.apply { isAccessible = true }
        if (showVersionDialog != null && startInstallFlow != null) {
            anyHooked = register(xp, prefs, showVersionDialog, FEATURE_ALLOW_DOWNGRADE) { chain ->
                val type = chain.getArg(0) as? Int
                if (type == 7 || type == 8) {
                    startInstallFlow.invoke(chain.thisObject)
                    null
                } else {
                    chain.proceed()
                }
            } || anyHooked
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_allow_downgrade 未挂载：showVersionDialog=${showVersionDialog != null} startInstallFlow=${startInstallFlow != null}"
            )
        }

        return anyHooked
    }

    private fun register(
        xp: XposedInterface,
        prefs: SharedPreferences,
        executable: Executable,
        featureId: String,
        handler: (Chain) -> Any?
    ): Boolean {
        val registered = runCatching {
            xp.hook(executable).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (HookPrefs.isEnabled(prefs, featureId)) handler(chain) else chain.proceed()
            }
        }
        if (registered.isSuccess) {
            xp.log(Log.INFO, TAG, "已 hook ${executable.declaringClass.simpleName}.${executable.name}")
            return true
        }
        xp.log(Log.WARN, TAG, "hook ${executable.name} 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }

    private fun findNoArg(clazz: Class<*>, name: String): Method? =
        clazz.declaredMethods.firstOrNull {
            it.name == name && it.parameterTypes.isEmpty()
        }?.apply { isAccessible = true }

    private fun findByName(clazz: Class<*>, name: String): Method? =
        clazz.declaredMethods.firstOrNull { it.name == name }?.apply { isAccessible = true }
}
