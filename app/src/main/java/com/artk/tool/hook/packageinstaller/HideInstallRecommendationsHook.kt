package com.artk.tool.hook.packageinstaller

import android.view.View
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

object HideInstallRecommendationsHook {
    const val FEATURE_ID = "installer_hide_recommendations"
    private const val TAG = "ArtkTool"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val context = runCatching {
            Class.forName("com.android.packageinstaller.oplus.InstallAppProgress", false, classLoader)
                .getDeclaredConstructor().also { it.isAccessible = true }
        }.getOrNull() ?: return false
        val ids = runCatching {
            val activityClass = context.declaringClass
            val resources = activityClass.classLoader?.loadClass("android.view.View")
            resources != null
        }.getOrDefault(false)
        if (!ids) return false

        val setter = runCatching { View::class.java.getDeclaredMethod("setVisibility", Int::class.javaPrimitiveType) }
            .getOrNull() ?: return false
        val registered = runCatching {
            xp.hook(setter).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val view = chain.thisObject as? View
                val targetIds = view?.resources?.let { res ->
                    listOf("install_done_suggest_A", "install_done_suggest_A_title", "suggest_A_scroll_layout")
                        .map { res.getIdentifier(it, "id", view.context.packageName) }
                        .filter { it != 0 }
                }.orEmpty()
                val requested = chain.args.firstOrNull() as? Int
                if (HookPrefs.isEnabled(prefs, FEATURE_ID) && view != null &&
                    view.id in targetIds && requested == View.VISIBLE
                ) {
                    chain.proceed(arrayOf(View.GONE))
                } else {
                    chain.proceed()
                }
            }
        }
        if (registered.isFailure) {
            xp.log(Log.WARN, TAG, "安装完成页推荐隐藏 Hook 失败: ${registered.exceptionOrNull()?.message}")
        }
        return registered.isSuccess
    }
}
