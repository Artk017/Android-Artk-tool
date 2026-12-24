package com.artk.tool.hook.packageinstaller

import com.artk.tool.core.HookLog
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
 * ### 混淆名与版本（候选名按「当前版本 → 历史版本」排序）
 * 安装器 17.0.1 把 Activity 的方法整体重排成单字母：扫描判定 `t2`→`t`、
 * 继续安装 `P2`→`B`、版本对话框分发器 `v3`→`S`、安装入口 `g3`→`J`。
 * 语义由反编译方法体确认（`t()` 的 else 分支调 `B()`；`S(int)` 内 removeDialog/showDialog；
 * `J()` 含 `startAppdetail: ... reason:`）。候选名与探测共用 [SCAN_METHODS] 等常量，
 * 下次混淆名再变只需同时补名单，并对 `onCreateDialog` 的 7/8 分支复核语义。
 *
 * ### 跳过 APK 扫描（installer_skip_scan）
 * `t2()` 是「是否需要扫描」的分支器：
 * ```
 * this.A2 = System.currentTimeMillis();
 * if (this.L1 || this.P) { B3(); }                    // 需要扫描 → 扫描 UI
 * else { this.G0.setVisibility(8); P2(); }            // 不扫描 → 继续安装
 * ```
 * 短路 t2() 并调 `P2()` 等价于它自身的 else 分支，只跳过耗时统计 A2 的赋值，
 * 不改安装状态机，安全。
 *
 * ### 允许降级安装（installer_allow_downgrade）— 照抄 LuckyTool
 *
 * V17 混淆对应关系（dexdump 字符串特征反查确认）：
 *  - `showVersionDialog(int)` = **`v3(I)V`**（字符串 `showDialogInner` 所在方法）
 *  - `startInstallFlow()`    = **`g3()V`**（字符串 `startAppdetail` + `reason` 所在方法）
 *
 * LuckyTool 的实现（HookOplusPackageInstallerActivity.java）：
 *   intercept v3(int)：参数 7 或 8 时，调 `g3()` 后 **return null**（短路原方法，不弹窗）；
 *   其他参数 `chain.proceed()`。
 *
 * ⚠️ 之前失败的原因不是"方法选错"，而是没有正确短路原方法。
 * 必须 `intercept` + `return null`，让 v3(7/8) 的方法体（showDialog）完全不执行；
 * 若错误地让原方法继续执行，g3() 内部 e3() 会再次触发 v3(7)，形成无限递归。
 * 这里额外加 [inInstallFlow] 重入保护作为双保险。
 */
object OplusInstallerHook {

    const val FEATURE_SKIP_SCAN = "installer_skip_scan"
    const val FEATURE_ALLOW_DOWNGRADE = "installer_allow_downgrade"

    private const val TAG = "ArtkTool"
    private const val CLASS_ACTIVITY = "com.android.packageinstaller.oplus.OPlusPackageInstallerActivity"

    /**
     * 扫描判定入口候选名。V17 混淆为 t2（内部决定走 B3 扫描还是 P2 继续安装），
     * 内部对应 checkToScanRisk。无参 void 实例方法。
     */
    internal val SCAN_METHODS = arrayOf("t", "t2", "checkToScanRisk")

    /**
     * 扫描后继续安装流程的方法。V17 为 P2（解析包信息、进入安装确认页），
     * 内部对应 initiateInstall。无参 void 实例方法。
     */
    internal val CONTINUE_AFTER_SCAN_METHODS = arrayOf("B", "P2", "initiateInstall")

    /** 版本异常对话框分发器（LuckyTool: showVersionDialog，V17 混淆为 v3）。 */
    internal val VERSION_DIALOG_METHODS = arrayOf("S", "v3", "showVersionDialog")

    /** 真正进入安装流程的方法（LuckyTool: startInstallFlow，V17 混淆为 g3）。 */
    internal val START_INSTALL_METHODS = arrayOf("J", "g3", "startInstallFlow")

    /** 重入保护：正在 g3() 里时，v3 一律放行，杜绝 v3→g3→e3→v3 递归。 */
    @Volatile
    private var inInstallFlow = false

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

        // 「允许降级安装」：照抄 LuckyTool —— intercept v3(int)，7/8 时调 g3() 并 return null。
        val versionDialog = findMethod(clazz, VERSION_DIALOG_METHODS) {
            it.parameterTypes.size == 1 && it.parameterTypes[0] == java.lang.Integer.TYPE &&
                it.returnType == java.lang.Void.TYPE && !Modifier.isStatic(it.modifiers)
        }
        val startInstall = findMethod(clazz, START_INSTALL_METHODS) {
            it.parameterTypes.isEmpty() && it.returnType == java.lang.Void.TYPE &&
                !Modifier.isStatic(it.modifiers)
        }
        if (versionDialog != null && startInstall != null) {
            val registered = runCatching {
                xp.hook(versionDialog).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val type = chain.args[0] as? Int ?: -1
                    if (HookPrefs.isEnabled(prefs, FEATURE_ALLOW_DOWNGRADE) &&
                        (type == 7 || type == 8) && !inInstallFlow
                    ) {
                        inInstallFlow = true
                        try {
                            startInstall.invoke(chain.thisObject)
                        } finally {
                            inInstallFlow = false
                        }
                        // 关键：短路原方法，v3 的 showDialog 不执行（LuckyTool return null）
                        null
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                HookLog.info(
                    xp, TAG,
                    "已 hook OPlusPackageInstallerActivity.${versionDialog.name}(int) → ${startInstall.name}（允许降级，带重入保护）"
                )
            } else {
                xp.log(Log.WARN, TAG, "hook ${versionDialog.name} 失败: ${registered.exceptionOrNull()?.message}")
            }
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_allow_downgrade 未挂载：dialog=${versionDialog?.name} start=${startInstall?.name}"
            )
        }

        // 2) 跳过 APK 扫描：t2() 是「是否需要扫描」的分支器，短路它并调 P2() 等价于自身的
        //    else 分支（t2 源码：if (需要扫描) B3(); else { G0.setVisibility(8); P2(); }），
        //    只跳过耗时统计基准 A2 的赋值，不影响安装状态机，安全。
        val scanMethod = findMethod(clazz, SCAN_METHODS) {
            it.parameterTypes.isEmpty() && it.returnType == java.lang.Void.TYPE &&
                !Modifier.isStatic(it.modifiers)
        }
        val continueAfterScan = findMethod(clazz, CONTINUE_AFTER_SCAN_METHODS) {
            it.parameterTypes.isEmpty() && it.returnType == java.lang.Void.TYPE &&
                !Modifier.isStatic(it.modifiers)
        }
        if (scanMethod != null && continueAfterScan != null) {
            val registered = runCatching {
                xp.hook(scanMethod).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_SKIP_SCAN)) {
                        // 先推进到安装确认，再掐掉扫描方法体；顺序不能反。
                        continueAfterScan.invoke(chain.thisObject)
                        null
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                anyHooked = true
                HookLog.info(
                    xp, TAG,
                    "已 hook OPlusPackageInstallerActivity.${scanMethod.name} → 调 ${continueAfterScan.name}（跳过 APK 扫描）"
                )
            } else {
                xp.log(Log.WARN, TAG, "hook ${scanMethod.name} 失败: ${registered.exceptionOrNull()?.message}")
            }
        } else {
            xp.log(
                Log.WARN, TAG,
                "installer_skip_scan 未挂载：scan=${scanMethod?.name} continue=${continueAfterScan?.name}"
            )
        }

        return anyHooked
    }

    /**
     * 在候选名列表里找方法，并用 [signature] 二次校验。
     * 同时放宽为「名字匹配 + 签名匹配」，避免混淆名变化导致漏挂。
     */
    internal fun findMethod(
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
