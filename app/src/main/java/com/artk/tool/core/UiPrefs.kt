package com.artk.tool.core

import android.content.Context

/**
 * 界面相关的偏好项（底栏外观）。与模块开关共用同一个 prefs 文件。
 */
object UiPrefs {

    /** 底栏选中高光（指示器）的圆角百分比：0=直角，50=正圆 */
    const val KEY_INDICATOR_CORNER = "ui_indicator_corner"

    /** 底栏整体缩放：1.0 为原始大小 */
    const val KEY_BAR_SCALE = "ui_bar_scale"

    /** 底栏整体四角弧度（相对高度 56dp 的百分比）：50 = 全圆胶囊，0 = 直角 */
    const val KEY_BAR_CORNER = "ui_bar_corner"

    const val DEFAULT_CORNER = 32
    const val DEFAULT_SCALE = 1.0f
    const val DEFAULT_BAR_CORNER = 50

    fun cornerPercent(context: Context): Int =
        ModulePrefs.prefs(context).getInt(KEY_INDICATOR_CORNER, DEFAULT_CORNER).coerceIn(0, 50)

    fun setCornerPercent(context: Context, percent: Int) {
        ModulePrefs.prefs(context).edit()
            .putInt(KEY_INDICATOR_CORNER, percent.coerceIn(0, 50))
            .apply()
    }

    fun barCornerPercent(context: Context): Int =
        ModulePrefs.prefs(context).getInt(KEY_BAR_CORNER, DEFAULT_BAR_CORNER).coerceIn(0, 50)

    fun setBarCornerPercent(context: Context, percent: Int) {
        ModulePrefs.prefs(context).edit()
            .putInt(KEY_BAR_CORNER, percent.coerceIn(0, 50))
            .apply()
    }

    fun barScale(context: Context): Float =
        ModulePrefs.prefs(context).getFloat(KEY_BAR_SCALE, DEFAULT_SCALE).coerceIn(0.8f, 1.2f)

    fun setBarScale(context: Context, scale: Float) {
        ModulePrefs.prefs(context).edit()
            .putFloat(KEY_BAR_SCALE, scale.coerceIn(0.8f, 1.2f))
            .apply()
    }
}
