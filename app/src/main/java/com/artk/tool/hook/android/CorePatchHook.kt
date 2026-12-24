package com.artk.tool.hook.android

import com.artk.tool.core.HookLog
import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule

/**
 * system_server 层的「允许降级安装」—— 照抄 LSPosed CorePatch N 的
 * [PackageManagerServiceUtilsHook](https://github.com/LSPosed/CorePatch)。
 *
 * ## 为什么必须在 system_server
 * 安装器 UI 层（`OplusInstallerHook` 的 v3(7/8)→g3）只跳过「版本异常」确认弹窗，
 * 真正的 versionCode 降级校验在 system_server 的
 * `PackageManagerServiceUtils.checkDowngrade()`，它抛异常时 PMS 拒绝安装，
 * 表现就是「已安装高版本，此安装包无法安装」。
 * 必须 Hook 这个方法并在开关打开时短路，才能让系统接受低版本安装。
 *
 * ## 为什么用 onSystemServerStarting
 * CorePatch N 在 `onSystemServerStarting` 里挂载（框架启动早期）。
 * 之前的 ArtkEntry 只有 `onPackageLoaded`，system_server 的包加载阶段太晚，
 * 这就是此前 system_server Hook 一直挂不上的原因。
 *
 * ## 只搬降级必需的一小块
 * CorePatch 完整版有 20 个 Hook（签名校验、sharedUser、摘要等）。
 * 这里只实现降级最核心的 checkDowngrade，逻辑与上游逐字对应：
 * ```
 * PackageManagerServiceUtils.declaredMethods
 *   .filter { name == "checkDowngrade" && returnType == void }
 *   .filter { lastParam == PackageInfoLite }
 *   .forEach { hookBefore(it) { if (bypassDowngrade) returnAndSkip(null) } }
 * ```
 */
object CorePatchHook {

    const val FEATURE_ALLOW_DOWNGRADE = "installer_allow_downgrade"
    private const val TAG = "ArtkTool"

    /** 是否已挂载（每个 system_server 进程一次）。 */
    @Volatile
    private var applied = false

    /**
     * 在 system_server 启动早期调用。
     *
     * @param module 模块实例，用于 hook / log
     * @param cl system_server 的 ClassLoader（SystemServerStartingParam.getClassLoader）
     * @param prefs 模块偏好（读开关）
     */
    @SuppressLint("PrivateApi")
    fun apply(module: XposedModule, cl: ClassLoader, prefs: android.content.SharedPreferences) {
        if (applied) return
        applied = true

        val clazz = runCatching { cl.loadClass("com.android.server.pm.PackageManagerServiceUtils") }
            .getOrElse {
                module.log(Log.WARN, TAG, "CorePatch: PackageManagerServiceUtils 不存在: ${it.message}")
                return
            }

        // SDK 33+ (V17=37)：checkDowngrade 在 PackageManagerServiceUtils 里。
        // 上游还兼容了低版本（PackageManagerService.checkDowngrade），V17 不需要。
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            module.log(Log.WARN, TAG, "CorePatch: SDK ${Build.VERSION.SDK_INT} < 33，跳过")
            return
        }

        val targets = clazz.declaredMethods.filter { m ->
            m.name == "checkDowngrade" &&
                m.returnType == java.lang.Void.TYPE &&
                m.parameterTypes.lastOrNull()?.name == "android.content.pm.PackageInfoLite"
        }

        if (targets.isEmpty()) {
            module.log(Log.WARN, TAG, "CorePatch: checkDowngrade(PackageInfoLite) 未命中")
            return
        }

        var hooked = 0
        targets.forEach { method ->
            val registered = runCatching {
                module.hook(method).intercept(object : XposedInterface.Hooker {
                    override fun intercept(chain: XposedInterface.Chain): Any? {
                        // 开关关闭时原样放行；打开时短路 checkDowngrade，不抛「版本过低」异常
                        if (HookPrefs.isEnabled(prefs, FEATURE_ALLOW_DOWNGRADE)) {
                            return null
                        }
                        return chain.proceed()
                    }
                })
            }
            if (registered.isSuccess) hooked++ else {
                module.log(Log.WARN, TAG, "CorePatch: hook ${method.name} 失败: ${registered.exceptionOrNull()?.message}")
            }
        }

        HookLog.info(
            module, TAG,
            "CorePatch: 已 hook PackageManagerServiceUtils.checkDowngrade $hooked/${targets.size} 个重载（允许降级 install）"
        )
    }
}
