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

    /**
     * 在创建 base context 时就把「夜间模式 + 界面语言」写进 Configuration。
     *
     * 为什么不让 AppCompatDelegate 负责夜间模式：它只在 `super.onCreate` 里通过
     * `applyDayNight()` 更新 Resources，而本类为了语言覆盖已经自建了 ConfigurationContext，
     * 运行时 `setDefaultNightMode` 在这种 context 下不会重建当前 Activity——
     * 结果就是「选了深色，页面还是浅色」，冷启动反而正常。
     *
     * 直接写进 config 后，任何 Activity（包括 recreate 出来的）一创建就是正确配色，
     * 与 AppCompat 的时序彻底解耦。
     */
    override fun attachBaseContext(newBase: Context) {
        val tag = ThemePrefs.languageTag(newBase)
        val nightMode = when (ThemePrefs.colorMode(newBase)) {
            ThemePrefs.MODE_LIGHT -> Configuration.UI_MODE_NIGHT_NO
            ThemePrefs.MODE_DARK -> Configuration.UI_MODE_NIGHT_YES
            else -> -1
        }
        // 跟随系统且没有语言覆盖时保持原样，省掉一次 Context 包装
        if (tag == null && nightMode == -1) {
            super.attachBaseContext(newBase)
            return
        }
        val config = Configuration(newBase.resources.configuration)
        if (nightMode != -1) {
            config.uiMode = (config.uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or nightMode
        }
        if (tag != null) {
            config.setLocale(java.util.Locale.forLanguageTag(tag.replace('-', '_')))
        }
        super.attachBaseContext(newBase.createConfigurationContext(config))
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
            return
        }
        // 后台页面不经过 attachBaseContext 重建，深浅可能与偏好不符，回来时补一次重建
        if (nightModeMismatch()) recreate()
    }

    /** 当前 uiMode 与用户选择的深浅是否不一致（跟随系统时永远一致） */
    private fun nightModeMismatch(): Boolean {
        val expected = when (ThemePrefs.colorMode(this)) {
            ThemePrefs.MODE_DARK -> Configuration.UI_MODE_NIGHT_YES
            ThemePrefs.MODE_LIGHT -> Configuration.UI_MODE_NIGHT_NO
            else -> return false
        }
        val current = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return current != expected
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
