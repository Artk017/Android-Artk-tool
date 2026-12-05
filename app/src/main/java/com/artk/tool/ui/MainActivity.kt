package com.artk.tool.ui

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import com.artk.tool.R
import com.artk.tool.core.LsposedState
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RunGate
import com.artk.tool.core.UiPrefs
import com.artk.tool.ui.compose.BottomTab
import com.artk.tool.ui.compose.LiquidGlassBottomBar

/**
 * 主界面：底部液态玻璃胶囊导航（Compose 实现）+ 四个 Fragment 页面。
 *
 * 未获得 root 时只保留「首页」「设置」；授权后恢复「功能」「搜索」。
 */
class MainActivity : AppCompatActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome

    private var selectedTabId by mutableStateOf(R.id.navHome)
    private var rootGranted by mutableStateOf(false)
    private var barCornerPercent by mutableStateOf(UiPrefs.DEFAULT_BAR_CORNER)
    private var indicatorCorner by mutableStateOf(UiPrefs.DEFAULT_CORNER)
    private var barScale by mutableStateOf(UiPrefs.DEFAULT_SCALE)

    /** 界面设置变化时只更新对应 state，避免整页重建 */
    private val uiPrefsListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        when (key) {
            UiPrefs.KEY_INDICATOR_CORNER -> indicatorCorner = UiPrefs.cornerPercent(this)
            UiPrefs.KEY_BAR_SCALE -> barScale = UiPrefs.barScale(this)
            UiPrefs.KEY_BAR_CORNER -> barCornerPercent = UiPrefs.barCornerPercent(this)
        }
    }

    private val tabs = listOf(
        BottomTab(R.id.navHome, "首页", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
        BottomTab(R.id.navFeatures, "功能", R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = true),
        BottomTab(R.id.navSearch, "搜索", R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = true),
        BottomTab(R.id.navSettings, "设置", R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rootGranted = RunGate.isRootGranted(this)
        barCornerPercent = UiPrefs.barCornerPercent(this)
        indicatorCorner = UiPrefs.cornerPercent(this)
        barScale = UiPrefs.barScale(this)
        ModulePrefs.prefs(this).registerOnSharedPreferenceChangeListener(uiPrefsListener)
        val restored = savedInstanceState?.getInt(KEY_TAB) ?: R.id.navHome
        selectedTabId = if (isTabAvailable(restored)) restored else R.id.navHome

        findViewById<ComposeView>(R.id.navCompose).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    LiquidGlassBottomBar(
                        tabs = tabs,
                        granted = rootGranted,
                        selectedId = selectedTabId,
                        indicatorCornerPercent = indicatorCorner,
                        barCornerPercent = barCornerPercent,
                        barScale = barScale,
                        onSelect = { showTab(it) }
                    )
                    }
                }
            }
        }

        showTab(selectedTabId)

        // 后台预热：读一次 LSPosed 配置并缓存，功能页/搜索页判断时不再等 su
        Thread { LsposedState.detect(applicationContext) }.start()
    }

    override fun onResume() {
        super.onResume()
        val granted = RunGate.isRootGranted(this)
        if (granted != rootGranted) {
            rootGranted = granted
            if (!isTabAvailable(currentTab)) showTab(R.id.navHome)
        }
    }

    override fun onDestroy() {
        ModulePrefs.prefs(this).unregisterOnSharedPreferenceChangeListener(uiPrefsListener)
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_TAB, currentTab)
    }

    private fun isTabAvailable(tabId: Int): Boolean {
        val tab = tabs.firstOrNull { it.id == tabId } ?: return false
        return rootGranted || !tab.gated
    }

    private fun showTab(tabId: Int) {
        if (!isTabAvailable(tabId)) return

        val fragment = cache.getOrPut(tabId) {
            when (tabId) {
                R.id.navFeatures -> FeaturesFragment()
                R.id.navSearch -> SearchFragment()
                R.id.navSettings -> SettingsFragment()
                else -> HomeFragment()
            }
        }
        if (tabId != currentTab || supportFragmentManager.fragments.isEmpty()) {
            supportFragmentManager.beginTransaction()
                .setCustomAnimations(R.anim.frag_in, R.anim.frag_out)
                .replace(R.id.container, fragment)
                .commit()
        }
        currentTab = tabId
        selectedTabId = tabId
    }

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
