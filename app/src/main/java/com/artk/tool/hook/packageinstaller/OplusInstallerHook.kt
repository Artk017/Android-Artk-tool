package com.artk.tool.hook.packageinstaller

import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.Chain
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * OPlus 定制安装器 `OPlusPackageInstallerActivity` 上的功能。
 *
 * ### 允许降级安装（installer_allow_downgrade）
 * 安装器在解析 APK 后比较版本：apkVersion < currentVersion 时调用 `v3(8)`
 * 弹出「已安装高版本…卸载后才能继续安装」对话框，其确认按钮只会 `finish()`，
 * 无法继续安装。LuckyTool 的做法是 Hook 版本弹窗方法（DexKit 按 `showDialogInner`
 * 字符串定位），参数 7/8 时不弹窗、直接调用安装流程方法 `g3()`（含
 * `startAppdetail…reason` 日志）。
 *
 * 0.4.3 修复：早期硬编码 `showVersionDialog` / `startInstallFlow` 方法名，
 * 但 OPlusOS V17 上它们被混淆为 `v3` / `g3`，导致 Hook 从未挂载、开关无效。
 * 现在采用「候选方法名 + 签名校验」定位，并对两个版本名都兼容。
 *
 * ### 跳过 APK 扫描（installer_skip_scan）
 * before `checkToScanRisk(...)`，先手动调 `initiateInstall()` 再短路原方法。
 * V17 上该方法已被重命名/内联，找不到时安全跳过，不影响安装。
 */
object OplusInstallerHook {

    const val FEATURE_SKIP_SCAN = "installer_skip_scan"
    const val FEATURE_ALLOW_DOWNGRADE = "installer_allow_downgrade"

    private const val TAG = "ArtkTool"
    private const val CLASS_ACTIVITY = "com.android.packageinstaller.oplus.OPlusPackageInstallerActivity"

    /**
     * 版本确认弹窗方法候选名。V17 混淆为 v3；旧版 / 未混淆为 showVersionDialog。
     * 签名统一为 `void (int)`。
     */
    private val VERSION_DIALOG_METHODS = arrayOf("v3", "showVersionDialog")

    /** 继续安装流程方法候选名。V17 混淆为 g3；旧版为 startInstallFlow。无参 void。 */
    private val CONTINUE_INSTALL_METHODS = arrayOf("g3", "startInstallFlow")

    /** 弹窗状态码：7=同版本替换，8=低版本（降级）。两者都应跳过确认弹窗。 */
    private val SKIP_DIALOG_CODES = setOf(7, 8)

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

        var anyHooked = false

        // 1) 允许降级安装：hook 版本弹窗方法，7/8 时直接走继续安装流程。
        val versionDialog = findMethod(clazz, VERSION_DIALOG_METHODS) { m ->
            m.parameterTypes.size == 1 && m.parameterTypes[0] == java.lang.Integer.TYPE &&
                m.returnType == java.lang.Void.TYPE
        }
        val continueInstall = findMethod(clazz, CONTINUE_INSTALL_METHODS) { m ->
            m.parameterTypes.isEmpty() && m.returnType == java.lang.Void.TYPE
        }
        if (versionDialog != null && continueInstall != null) {
            val registered = runCatching {
                xp.hook(versionDialog).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ALLOW_DOWNGRADE)) {
                        val code = chain.getArg(0) as? Int
                        if (code in SKIP_DIALOG_CODES) {
                            // 跳过「已安装高版本」弹窗，直接继续安装（等价点“替换当前应用”）。
                            continueInstall.invoke(chain.thisObject)
                            null
                        } else {
                            chain.proceed()
                        }
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                xp.log(
                    Log.INFO, TAG,
                    "已 hook ${versionDialog.declaringClass.simpleName}.${versionDialog.name} " +
                        "→ 参数 7/8 时调 ${continueInstall.name}（允许降级安装）"
                )
            } else {
                xp.log(
                    Log.WARN, TAG,
                    "installer_allow_downgrade hook 失败: ${registered.exceptionOrNull()?.message}"
                )
            }
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_allow_downgrade 未挂载：versionDialog=${versionDialog?.name} continueInstall=${continueInstall?.name}"
            )
        }

        // 2) 跳过 APK 扫描（V17 上方法已混淆/内联，找不到时安全跳过）。
        val initiateInstall = findMethod(clazz, arrayOf("initiateInstall")) { it.parameterTypes.isEmpty() }
        val checkToScanRisk = clazz.declaredMethods.firstOrNull {
            it.name.contains("ScanRisk", ignoreCase = true) ||
                it.name.contains("checkToScan", ignoreCase = true)
        }?.apply { isAccessible = true }
        if (checkToScanRisk != null && initiateInstall != null) {
            val registered = runCatching {
                xp.hook(checkToScanRisk).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_SKIP_SCAN)) {
                        initiateInstall.invoke(chain.thisObject)
                        null
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                xp.log(Log.INFO, TAG, "已 hook ${checkToScanRisk.name}（跳过 APK 扫描）")
            }
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_skip_scan 未挂载：checkToScanRisk=${checkToScanRisk?.name} initiateInstall=${initiateInstall?.name}"
            )
        }

        return anyHooked
    }

    /**
     * 在候选名列表里找方法，并用 [signature] 二次校验。
     * 同时放宽为「名字匹配 + 签名匹配」，避免混淆名变化导致漏挂。
     */
    private fun findMethod(
        clazz: Class<*>,
        names: Array<String>,
        signature: (Method) -> Boolean
    ): Method? {
        for (name in names) {
            val m = runCatching {
                clazz.declaredMethods.firstOrNull { it.name == name && signature(it) }
            }.getOrNull()
            if (m != null) return m.apply { isAccessible = true }
        }
        return null
    }
}
