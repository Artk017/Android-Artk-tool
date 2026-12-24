package com.artk.tool.core

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import android.content.SharedPreferences

/**
 * 主题偏好：主题颜色（跟随系统/浅色/深色）、主题风格（6 套强调色）、界面语言。
 *
 * 主题色模式通过 AppCompatDelegate.setDefaultNightMode 控制，风格通过在
 * [com.artk.tool.ui.ThemeActivity] 的 super.onCreate 之前 setTheme 应用。
 */
object ThemePrefs {

    const val KEY_COLOR_MODE = "theme_color_mode"
    const val KEY_STYLE = "theme_style"
    const val KEY_LANGUAGE = "app_language"

    const val MODE_FOLLOW = 0
    const val MODE_LIGHT = 1
    const val MODE_DARK = 2

    /** 风格下标，对应 styles.xml 的 Theme.ArtkTool[.Xxx] */
    const val STYLE_BLUE = 0
    const val STYLE_GREEN = 1
    const val STYLE_ORANGE = 2
    const val STYLE_PURPLE = 3
    const val STYLE_ROSE = 4
    const val STYLE_GRAPHITE = 5

    const val LANG_FOLLOW = 0
    const val LANG_SIMPLIFIED = 1
    const val LANG_TRADITIONAL = 2
    const val LANG_ENGLISH = 3

    val COLOR_MODES = arrayOf("跟随系统", "浅色", "深色")
    val STYLES = arrayOf("科技蓝", "翡翠绿", "暖阳橙", "雅致紫", "玫瑰红", "石墨灰")
    val LANGUAGES = arrayOf("简体中文", "繁體中文", "English")

    /**
     * 主题/语言属于纯 UI 偏好，必须用应用自己的普通 SharedPreferences：
     * Activity.onCreate 阶段 Hook 侧的 RemotePreferences 尚未连接，
     * 若走 ModulePrefs 会读到空缓存导致主题不生效。
     */
    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences("artk_ui_prefs", Context.MODE_PRIVATE)

    fun colorMode(context: Context): Int =
        prefs(context).getInt(KEY_COLOR_MODE, MODE_FOLLOW)

    fun setColorMode(context: Context, mode: Int) {
        prefs(context).edit().putInt(KEY_COLOR_MODE, mode).apply()
        applyNightMode(context)
    }

    fun style(context: Context): Int =
        prefs(context).getInt(KEY_STYLE, STYLE_BLUE)

    fun setStyle(context: Context, style: Int) {
        prefs(context).edit().putInt(KEY_STYLE, style).apply()
    }

    fun language(context: Context): Int =
        prefs(context).getInt(KEY_LANGUAGE, LANG_SIMPLIFIED).coerceIn(LANG_SIMPLIFIED, LANG_ENGLISH)

    fun setLanguage(context: Context, lang: Int) {
        // 同步写入：setApplicationLocales 会立即重启进程，apply() 异步可能来不及落盘
        prefs(context).edit().putInt(KEY_LANGUAGE, lang).commit()
    }

    /** 解析当前实际是否处于深色：显式深色 → true；显式浅色 → false；跟随系统 → 由配置决定。 */
    fun isDark(context: Context): Boolean = when (colorMode(context)) {
        MODE_DARK -> true
        MODE_LIGHT -> false
        else -> (context.resources.configuration.uiMode and
            android.content.res.Configuration.UI_MODE_NIGHT_MASK) ==
            android.content.res.Configuration.UI_MODE_NIGHT_YES
    }

    /** 当前主题资源 ID：只按风格选择；深浅由 AppCompatDelegate + values-night 自动处理。 */
    fun themeRes(context: Context): Int = when (style(context).coerceIn(0, STYLES.lastIndex)) {
        STYLE_GREEN -> com.artk.tool.R.style.Theme_ArtkTool_Green
        STYLE_ORANGE -> com.artk.tool.R.style.Theme_ArtkTool_Orange
        STYLE_PURPLE -> com.artk.tool.R.style.Theme_ArtkTool_Purple
        STYLE_ROSE -> com.artk.tool.R.style.Theme_ArtkTool_Rose
        STYLE_GRAPHITE -> com.artk.tool.R.style.Theme_ArtkTool_Graphite
        else -> com.artk.tool.R.style.Theme_ArtkTool
    }

    fun applyNightMode(context: Context) {
        val mode = when (colorMode(context)) {
            MODE_LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            MODE_DARK -> AppCompatDelegate.MODE_NIGHT_YES
            else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        if (AppCompatDelegate.getDefaultNightMode() != mode) {
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    /** 语言 → BCP47 tag，null 表示跟随系统。 */
    fun languageTag(context: Context): String? = when (language(context)) {
        LANG_SIMPLIFIED -> "zh-Hans-CN"
        LANG_TRADITIONAL -> "zh-Hant-TW"
        LANG_ENGLISH -> "en-US"
        else -> null
    }
}
