package com.artk.tool.ui

import android.os.Bundle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import com.artk.tool.R
import com.artk.tool.core.UiPrefs
import com.artk.tool.core.ThemePrefs
import com.artk.tool.ui.compose.BottomTab
import com.artk.tool.ui.compose.UiSettingsScreen

/**
 * 界面设置（全 Compose 页面）。
 *
 * 三项参数实时生效：底栏四角弧度、选中高光四角弧度、整体缩放。
 * 写回 UiPrefs 后，主界面通过 SharedPreferences 监听即时重组。
 */
class UiSettingsActivity : ThemeActivity() {

    private var barCornerPercent by mutableIntStateOf(UiPrefs.DEFAULT_BAR_CORNER)
    private var indicatorCornerPercent by mutableIntStateOf(UiPrefs.DEFAULT_CORNER)
    private var barScalePercent by mutableIntStateOf((UiPrefs.DEFAULT_SCALE * 100).toInt())
    private var themeColor by mutableIntStateOf(ThemePrefs.MODE_FOLLOW)
    private var themeStyle by mutableIntStateOf(ThemePrefs.STYLE_BLUE)

    private val previewTabs = listOf(
        BottomTab(R.id.navHome, "首页", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
        BottomTab(R.id.navFeatures, "功能", R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = false),
        BottomTab(R.id.navSearch, "搜索", R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = false),
        BottomTab(R.id.navSettings, "设置", R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        barCornerPercent = UiPrefs.barCornerPercent(this)
        indicatorCornerPercent = UiPrefs.cornerPercent(this)
        barScalePercent = (UiPrefs.barScale(this) * 100).toInt()
        themeColor = ThemePrefs.colorMode(this)
        themeStyle = ThemePrefs.style(this)

        val root = ComposeView(this).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        }
        setContentView(root)

        root.setContent {
            MaterialTheme {
                UiSettingsScreen(
                    tabs = previewTabs,
                    barCornerPercent = barCornerPercent,
                    indicatorCornerPercent = indicatorCornerPercent,
                    barScalePercent = barScalePercent,
                    themeColor = themeColor,
                    themeColorLabels = ThemePrefs.COLOR_MODES,
                    onThemeColorChange = {
                        themeColor = it
                        ThemePrefs.setColorMode(this, it)
                    },
                    style = themeStyle,
                    styleLabels = ThemePrefs.STYLES,
                    onStyleChange = {
                        themeStyle = it
                        ThemePrefs.setStyle(this, it)
                        // 风格决定 XML 主题资源，必须重建界面才能生效
                        recreate()
                    },
                    onBarCornerChange = {
                        barCornerPercent = it
                        UiPrefs.setBarCornerPercent(this, it)
                    },
                    onIndicatorCornerChange = {
                        indicatorCornerPercent = it
                        UiPrefs.setCornerPercent(this, it)
                    },
                    onScaleChange = {
                        barScalePercent = it
                        UiPrefs.setBarScale(this, it / 100f)
                    },
                    onReset = {
                        barCornerPercent = UiPrefs.DEFAULT_BAR_CORNER
                        indicatorCornerPercent = UiPrefs.DEFAULT_CORNER
                        barScalePercent = (UiPrefs.DEFAULT_SCALE * 100).toInt()
                        UiPrefs.setBarCornerPercent(this, barCornerPercent)
                        UiPrefs.setCornerPercent(this, indicatorCornerPercent)
                        UiPrefs.setBarScale(this, barScalePercent / 100f)
                        // 主题风格一并回到默认（科技蓝）
                        if (themeStyle != ThemePrefs.STYLE_BLUE) {
                            themeStyle = ThemePrefs.STYLE_BLUE
                            ThemePrefs.setStyle(this, themeStyle)
                            recreate()
                        }
                    },
                    onBack = { finish() }
                )
            }
        }
    }
}
