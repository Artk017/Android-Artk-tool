package com.artk.tool.ui

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.artk.tool.core.ThemePrefs

/**
 * 所有 Activity 的基类：在 super.onCreate 之前应用主题（风格 + 深浅），
 * 并按需覆盖界面语言。避免主题/语言切换后出现系统默认配色或文字。
 */
open class ThemeActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val tag = ThemePrefs.languageTag(newBase)
        if (tag == null) {
            super.attachBaseContext(newBase)
        } else {
            val locale = java.util.Locale.forLanguageTag(tag.replace('-', '_'))
            val config = Configuration(newBase.resources.configuration)
            config.setLocale(locale)
            super.attachBaseContext(newBase.createConfigurationContext(config))
        }
    }

    /** 本实例创建时使用的主题；onResume 只在此值变化时重建，避免无限 recreate 闪屏。 */
    private var appliedThemeRes: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        // 确保 locale 通过 AppCompatDelegate 生效（系统配置会覆盖 attachBaseContext）
        applyLocaleCompat(this)
        val theme = ThemePrefs.themeRes(this)
        appliedThemeRes = theme
        setTheme(theme)
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        // 仅当主题确实变化（例如从设置页改了风格/深浅返回）才重建
        if (appliedThemeRes != 0 && ThemePrefs.themeRes(this) != appliedThemeRes) {
            recreate()
        }
    }

    companion object {
        /** 应用语言偏好；AppCompatDelegate 全局生效，无需重建 Context。 */
        fun applyLanguage(context: Context) {
            applyLocaleCompat(context)
            (context as? android.app.Activity)?.recreate()
        }

        private fun applyLocaleCompat(context: Context) {
            val tag = ThemePrefs.languageTag(context)
            val locales = if (tag == null) {
                androidx.core.os.LocaleListCompat.getEmptyLocaleList()
            } else {
                androidx.core.os.LocaleListCompat.create(
                    java.util.Locale.forLanguageTag(tag.replace('-', '_'))
                )
            }
            if (androidx.appcompat.app.AppCompatDelegate.getApplicationLocales() != locales) {
                androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(locales)
            }
        }
    }
}
