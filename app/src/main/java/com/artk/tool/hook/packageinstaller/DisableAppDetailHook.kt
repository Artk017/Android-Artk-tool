package com.artk.tool.hook.packageinstaller

import android.app.Activity
import android.content.Intent
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method

/**
 * 功能：禁用启动 AppDetail（installer_disable_app_detail）。
 *
 * OPlus 安装完 APK 后会跳到 `com.oplus.appdetail` 展示风险扫描结果 / 推荐页。
 * LuckyTool 用 DexKit 按字符串定位内部判定方法并令其恒返回“不跳转”，
 * 本模块不引入 DexKit，改为在安装器进程里拦 Activity 的 startActivity* 调用：
 * 目标 Intent 指向 `com.oplus.appdetail` 时直接丢弃，其余完全放行。
 *
 * 这是更稳定的接口级拦截，不依赖 OPlus 私有类名，开关切换即时生效。
 */
object DisableAppDetailHook {

    const val FEATURE_ID = "installer_disable_app_detail"

    private const val TAG = "ArtkTool"
    private const val APP_DETAIL_PACKAGE = "com.oplus.appdetail"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val activity = runCatching { Class.forName("android.app.Activity", false, classLoader) }.getOrNull()
        if (activity == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：Activity 类不可用")
            return false
        }

        val targets = activity.declaredMethods
            .filter {
                it.name.startsWith("startActivity") &&
                    it.parameterTypes.firstOrNull() == Intent::class.java
            }
            .distinctBy { it.name + it.parameterTypes.contentToString() }

        if (targets.isEmpty()) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：未找到 Activity.startActivity*")
            return false
        }

        var anyHooked = false
        for (target in targets) {
            val hooked = runCatching {
                xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val intent = chain.getArg(0) as? Intent
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID) && isAppDetail(intent)) {
                        // void 方法直接返回 null 即跳过原调用。
                        null
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (hooked.isSuccess) {
                anyHooked = true
                xp.log(Log.INFO, TAG, "已 hook Activity.${target.name} 用于拦截 AppDetail 跳转")
            } else {
                xp.log(
                    Log.WARN, TAG,
                    "hook Activity.${target.name} 失败: ${hooked.exceptionOrNull()?.message}"
                )
            }
        }
        return anyHooked
    }

    private fun isAppDetail(intent: Intent?): Boolean {
        if (intent == null) return false
        if (intent.component?.packageName == APP_DETAIL_PACKAGE) return true
        if (intent.getPackage() == APP_DETAIL_PACKAGE) return true
        return intent.action?.contains("appdetail", ignoreCase = true) == true
    }
}
