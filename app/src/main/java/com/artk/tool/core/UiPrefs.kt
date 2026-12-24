package com.artk.tool.core

import android.util.Log
import android.content.Context
import android.content.SharedPreferences

/**
 * 界面偏好（底栏外观、上次停留页签）。
 *
 * 与模块开关**分文件存储**：这些是纯 UI 状态，既不该同步进宿主进程可读的
 * RemotePreferences，也不该被 `migrateLocalToRemote` 当成用户配置搬运。
 * 与 [ThemePrefs] 共用 `artk_ui_prefs`，两者都是界面层数据。
 */
object UiPrefs {

    /** 底栏选中高光（指示器）的圆角百分比：0=直角，50=正圆 */
    const val KEY_INDICATOR_CORNER = "ui_indicator_corner"

    /** 底栏整体缩放：1.0 为原始大小 */
    const val KEY_BAR_SCALE = "ui_bar_scale"

    /** 底栏整体四角弧度（相对高度 56dp 的百分比）：50 = 全圆胶囊，0 = 直角 */
    const val KEY_BAR_CORNER = "ui_bar_corner"

    /** 上次停留的底栏页签 id（主题切换 recreate 后恢复用） */
    const val KEY_LAST_TAB = "ui_last_tab"

    /** 页面切换动画时长（ms）：0=关闭，其余为基准时长；默认取 COUI 官方 250ms */
    const val KEY_ANIM_MS = "ui_anim_ms"
    /** 首页状态卡是否显示 */
    const val KEY_SHOW_HERO = "ui_show_hero"

    const val DEFAULT_CORNER = 32
    const val DEFAULT_SCALE = 1.0f
    const val DEFAULT_BAR_CORNER = 50
    const val DEFAULT_ANIM_MS = 250 // = CouiMotion.ENTER_MS，来自 coui-17.0.0 官方曲线时长
    const val DEFAULT_SHOW_HERO = true

    fun animMs(context: Context): Int =
        prefs(context).getInt(KEY_ANIM_MS, DEFAULT_ANIM_MS)

    fun setAnimMs(context: Context, ms: Int) =
        prefs(context).edit().putInt(KEY_ANIM_MS, ms).apply()

    fun showHero(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SHOW_HERO, DEFAULT_SHOW_HERO)

    fun setShowHero(context: Context, show: Boolean) =
        prefs(context).edit().putBoolean(KEY_SHOW_HERO, show).apply()


    private const val FILE_NAME = "artk_ui_prefs"

    fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun registerListener(
        context: Context,
        listener: SharedPreferences.OnSharedPreferenceChangeListener
    ) {
        prefs(context).registerOnSharedPreferenceChangeListener(listener)
    }

    fun unregisterListener(
        context: Context,
        listener: SharedPreferences.OnSharedPreferenceChangeListener
    ) {
        prefs(context).unregisterOnSharedPreferenceChangeListener(listener)
    }

    fun cornerPercent(context: Context): Int =
        prefs(context).getInt(KEY_INDICATOR_CORNER, DEFAULT_CORNER).coerceIn(0, 50)

    fun setCornerPercent(context: Context, percent: Int) {
        prefs(context).edit()
            .putInt(KEY_INDICATOR_CORNER, percent.coerceIn(0, 50))
            .apply()
    }

    fun barCornerPercent(context: Context): Int =
        prefs(context).getInt(KEY_BAR_CORNER, DEFAULT_BAR_CORNER).coerceIn(0, 50)

    fun setBarCornerPercent(context: Context, percent: Int) {
        prefs(context).edit()
            .putInt(KEY_BAR_CORNER, percent.coerceIn(0, 50))
            .apply()
    }

    fun barScale(context: Context): Float =
        prefs(context).getFloat(KEY_BAR_SCALE, DEFAULT_SCALE).coerceIn(0.8f, 1.2f)

    fun setBarScale(context: Context, scale: Float) {
        prefs(context).edit()
            .putFloat(KEY_BAR_SCALE, scale.coerceIn(0.8f, 1.2f))
            .apply()
    }

    fun lastTab(context: Context, fallback: Int): Int =
        prefs(context).getInt(KEY_LAST_TAB, fallback)

    fun setLastTab(context: Context, tabId: Int) {
        prefs(context).edit().putInt(KEY_LAST_TAB, tabId).apply()
    }

    /**
     * 一次性迁移：旧版本把 `ui_*` 写在模块偏好（RemotePreferences）里，
     * 迁移后归位到 UI 偏好文件，否则用户调过的底栏弧度/缩放会被重置成默认值。
     *
     * 只在远端偏好就绪时执行（旧值很可能在远端）；写入 UI 偏好会触发已注册的
     * 监听器，界面自动刷新，无需重启。目标文件已有值时直接跳过，幂等。
     */
    fun migrateLegacy(context: Context) {
        if (!ModulePrefs.isRemoteReady) return
        val target = prefs(context)
        if (target.contains(KEY_BAR_CORNER) || target.contains(KEY_INDICATOR_CORNER) ||
            target.contains(KEY_BAR_SCALE)
        ) {
            return
        }
        val legacy = ModulePrefs.prefs(context)
        val editor = target.edit()
        var moved = 0
        legacy.all.forEach { (key, value) ->
            if (!key.startsWith("ui_")) return@forEach
            when (value) {
                is Int -> editor.putInt(key, value)
                is Float -> editor.putFloat(key, value)
                else -> return@forEach
            }
            moved++
        }
        if (moved > 0) {
            editor.apply()
            Log.i("UiPrefs", "已从模块偏好迁移 $moved 个界面项")
        }
    }
}
