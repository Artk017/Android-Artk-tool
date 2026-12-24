package com.artk.tool.hook.packageinstaller

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import android.view.ViewGroup
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Constructor
import java.lang.reflect.Method

/**
 * 功能：显示更多安装包信息（installer_more_apk_info）。
 *
 * 三个 hook 点（V17 已核验）：
 *  - `ApkInfo.<init>(int,String,String,String,int,String,long)` after：缓存待装 APK 元数据；
 *  - `SourceInfo.<init>(String,String,boolean,int)` after：缓存安装来源；
 *  - `ApkInfoView.loadApkInfo(...)` after：从参数里找缓存对象，往容器插自绘信息卡片。
 *
 * 不需要 DexKit：类名已确认，方法按名字匹配以兼容不同版本参数个数。
 */
object ApkInfoHook {

    const val FEATURE_ID = "installer_more_apk_info"

    private const val TAG = "ArtkTool"
    private const val CLASS_APK_INFO = "com.android.packageinstaller.oplus.common.ApkInfo"
    private const val CLASS_SOURCE_INFO = "com.android.packageinstaller.oplus.common.SourceInfo"
    private const val CLASS_APK_INFO_VIEW = "com.android.packageinstaller.oplus.view.ApkInfoView"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var anyHooked = false
        val apkCtor = findCtor(
            classLoader, CLASS_APK_INFO,
            listOf(
                java.lang.Integer.TYPE, String::class.java, String::class.java,
                String::class.java, java.lang.Integer.TYPE, String::class.java, java.lang.Long.TYPE
            )
        )
        if (apkCtor != null) {
            anyHooked = register(xp, prefs, apkCtor) { chain ->
                val result = chain.proceed()
                InstallerApkInfoCard.cacheApk(chain.thisObject, chain.args)
                result
            } || anyHooked
        } else {
            xp.log(Log.WARN, TAG, "installer_more_apk_info：未找到 ApkInfo 构造函数")
        }

        val sourceCtor = findCtor(
            classLoader, CLASS_SOURCE_INFO,
            listOf(String::class.java, String::class.java, java.lang.Boolean.TYPE, java.lang.Integer.TYPE)
        )
        if (sourceCtor != null) {
            anyHooked = register(xp, prefs, sourceCtor) { chain ->
                val result = chain.proceed()
                InstallerApkInfoCard.cacheSource(chain.thisObject, chain.args)
                result
            } || anyHooked
        } else {
            HookLog.info(xp, TAG, "installer_more_apk_info：SourceInfo 构造函数未命中（不影响 ApkInfo 卡片）")
        }

        // V17 上 loadApkInfo 被混淆为 a(ApkInfo, SourceInfo, boolean, int)。
        // 按「方法名 or 参数签名」双条件匹配，兼容新旧版本：
        //  - 旧版：方法名 loadApkInfo；
        //  - V17：void a(ApkInfo, SourceInfo, boolean, int)。
        val apkInfoClass = runCatching { Class.forName(CLASS_APK_INFO, false, classLoader) }.getOrNull()
        val sourceInfoClass = runCatching { Class.forName(CLASS_SOURCE_INFO, false, classLoader) }.getOrNull()
        val viewClass = runCatching { Class.forName(CLASS_APK_INFO_VIEW, false, classLoader) }.getOrNull()
        val loadApkInfo = viewClass?.declaredMethods
            ?.firstOrNull { m ->
                if (m.name == "loadApkInfo") return@firstOrNull true
                if (m.returnType != java.lang.Void.TYPE || m.parameterTypes.size != 4) return@firstOrNull false
                val p = m.parameterTypes
                p[0] == apkInfoClass && p[1] == sourceInfoClass &&
                    p[2] == java.lang.Boolean.TYPE && p[3] == java.lang.Integer.TYPE
            }
            ?.apply { isAccessible = true }
        if (loadApkInfo != null) {
            anyHooked = register(xp, prefs, loadApkInfo) { chain ->
                val result = chain.proceed()
                val container = chain.thisObject as? ViewGroup
                    ?: chain.args.firstNotNullOfOrNull { it as? ViewGroup }
                if (container != null) {
                    runCatching { InstallerApkInfoCard.attach(container, chain.args) }
                        .onFailure { xp.log(Log.WARN, TAG, "插入 APK 信息卡片失败: ${it.message}") }
                } else {
                    xp.log(Log.WARN, TAG, "插入 APK 信息卡片跳过：thisObject/args 中无 ViewGroup")
                }
                result
            } || anyHooked
        } else {
            xp.log(Log.WARN, TAG, "installer_more_apk_info：未找到 ApkInfoView.loadApkInfo/a(ApkInfo,SourceInfo,boolean,int)")
        }

        return anyHooked
    }

    private fun findCtor(
        classLoader: ClassLoader,
        className: String,
        parameterTypes: List<Class<*>>
    ): Constructor<*>? {
        val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
            ?: return null
        return clazz.declaredConstructors.firstOrNull {
            it.parameterTypes.size == parameterTypes.size &&
                it.parameterTypes.contentEquals(parameterTypes.toTypedArray())
        }?.apply { isAccessible = true }
    }

    private fun register(
        xp: XposedInterface,
        prefs: SharedPreferences,
        executable: java.lang.reflect.Executable,
        handler: (io.github.libxposed.api.XposedInterface.Chain) -> Any?
    ): Boolean {
        val registered = runCatching {
            xp.hook(executable).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (HookPrefs.isEnabled(prefs, FEATURE_ID)) handler(chain) else chain.proceed()
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "已 hook ${executable.declaringClass.simpleName}.${executable.name}")
            return true
        }
        xp.log(Log.WARN, TAG, "hook ${executable.name} 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }
}
