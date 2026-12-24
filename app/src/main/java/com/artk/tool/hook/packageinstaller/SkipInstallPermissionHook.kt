package com.artk.tool.hook.packageinstaller

import com.artk.tool.core.HookLog
import android.app.AppOpsManager
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method

/**
 * 功能：跳过安装允许（installer_skip_install_permission）。
 *
 * 效果：安装 APK 时不再显示「允许"文件管理"安装应用吗？」未知来源确认弹窗
 * （以后都允许 / 允许本次安装 / 取消），直接继续安装。
 *
 * ## 原理
 * OPlusPackageInstallerActivity 在解析 APK 后检查来源安装权限：
 * ```
 * int opCode = AppOpsManager.permissionToOpCode("android.permission.REQUEST_INSTALL_PACKAGES");
 * int mode = appOps.noteOpNoThrow(opCode, uid, pkg, attributionTag, "Started package installation activity");
 * if (mode == 0) { j3(uri); return; }   // MODE_ALLOWED → 直接安装，不弹窗
 * ...
 * w3();                                  // 未授权 → 弹「允许安装应用吗？」对话框
 * ```
 * Hook `noteOpNoThrow` 的 **int 首参重载**，当 opCode 是 REQUEST_INSTALL_PACKAGES
 * 且开关开启时返回 `MODE_ALLOWED(0)`：安装器直接走 j3() 安装，弹窗不显示。
 * 等价于点「以后都允许」，但不写 AppOps 设置、可随时关掉恢复原状。
 *
 * ## 兼容性
 * V17 实际调用的是 `noteOpNoThrow(int, int, String, String, String)`（首参 int opCode），
 * 早期误判成 String 首参重载导致 hook 挂上却不生效。
 * 现同时覆盖 int 首参（5 参 / 4 参）与 String 首参（5 参 / 3 参）两种重载，
 * 只在 op 匹配 REQUEST_INSTALL_PACKAGES 时返回 0，不影响其它 AppOps 检查。
 * AppOpsManager 是 framework 类（boot classloader），用 Class.forName 默认加载器定位。
 */
object SkipInstallPermissionHook {

    const val FEATURE_ID = "installer_skip_install_permission"

    private const val TAG = "ArtkTool"
    private const val OP_REQUEST_INSTALL = "android:request_install_packages"
    private const val PERMISSION_REQUEST_INSTALL = "android.permission.REQUEST_INSTALL_PACKAGES"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val appOpsClass = runCatching { Class.forName("android.app.AppOpsManager") }.getOrNull()
        if (appOpsClass == null) {
            xp.log(Log.WARN, TAG, "skip_install_permission：未找到 AppOpsManager 类")
            return false
        }

        // V17 实际调用：noteOpNoThrow(int opCode, int uid, String pkg, String attributionTag, String message)
        // permissionToOpCode 是框架静态方法，用反射取，避免编译期 SDK 差异。
        val installOpCode = runCatching {
            val m = appOpsClass.getDeclaredMethod("permissionToOpCode", String::class.java)
            m.isAccessible = true
            m.invoke(null, PERMISSION_REQUEST_INSTALL) as Int
        }.getOrDefault(-1)

        val candidates = listOf(
            // 首参 int 的重载（V17 主路径），按参数个数优先 5 参
            IntOpCandidate(5), IntOpCandidate(4),
            // 首参 String 的重载（Pia V2 / 旧版兼容）
            StringOpCandidate(5), StringOpCandidate(3)
        )

        var hooked = false
        for (candidate in candidates) {
            val method = candidate.find(appOpsClass) ?: continue
            method.isAccessible = true
            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val matched = when (candidate) {
                        is IntOpCandidate -> (chain.args.firstOrNull() as? Int) == installOpCode
                        is StringOpCandidate -> {
                            val op = chain.args.firstOrNull() as? String
                            op == OP_REQUEST_INSTALL || op == PERMISSION_REQUEST_INSTALL
                        }
                    }
                    if (matched && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        AppOpsManager.MODE_ALLOWED
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                hooked = true
                HookLog.info(xp, TAG, "已 hook AppOpsManager.${method.name}${candidate.label}（跳过安装允许弹窗）")
            }
        }

        if (!hooked) {
            xp.log(Log.WARN, TAG, "skip_install_permission：未找到可用的 noteOpNoThrow 重载")
        }
        return hooked
    }

    private sealed class Candidate {
        abstract val label: String
        abstract fun find(clazz: Class<*>): Method?
    }

    private class IntOpCandidate(private val argCount: Int) : Candidate() {
        override val label = "(int×$argCount)"
        override fun find(clazz: Class<*>): Method? = clazz.declaredMethods.firstOrNull {
            it.name == "noteOpNoThrow" && it.parameterTypes.size == argCount &&
                it.parameterTypes[0] == java.lang.Integer.TYPE &&
                it.parameterTypes[1] == java.lang.Integer.TYPE &&
                it.returnType == java.lang.Integer.TYPE
        }
    }

    private class StringOpCandidate(private val argCount: Int) : Candidate() {
        override val label = "(String×$argCount)"
        override fun find(clazz: Class<*>): Method? = clazz.declaredMethods.firstOrNull {
            it.name == "noteOpNoThrow" && it.parameterTypes.size == argCount &&
                it.parameterTypes[0] == String::class.java &&
                it.returnType == java.lang.Integer.TYPE
        }
    }
}
