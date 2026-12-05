package com.artk.tool.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.artk.tool.R

/**
 * 主界面：底部悬浮胶囊导航 + 四个页面（首页 / 功能 / 搜索 / 设置）。
 *
 * 导航栏视觉照 LuckyTool：选中项用实心图标 + 强调色，未选中用描边图标 + 灰色，
 * 胶囊高度压到 ~62dp，图标与标签紧凑排布。
 */
class MainActivity : AppCompatActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome

    private lateinit var tabs: List<Tab>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tabs = listOf(
            Tab(R.id.navHome, R.id.navHomeIcon, R.id.navHomeLabel, R.drawable.ic_nav_home, R.drawable.ic_nav_home_active),
            Tab(R.id.navFeatures, R.id.navFeaturesIcon, R.id.navFeaturesLabel, R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active),
            Tab(R.id.navSearch, R.id.navSearchIcon, R.id.navSearchLabel, R.drawable.ic_nav_search, R.drawable.ic_nav_search_active),
            Tab(R.id.navSettings, R.id.navSettingsIcon, R.id.navSettingsLabel, R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active)
        )

        tabs.forEach { tab ->
            findViewById<LinearLayout>(tab.containerId).setOnClickListener { showTab(tab.containerId) }
        }

        showTab(savedInstanceState?.getInt(KEY_TAB) ?: R.id.navHome)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_TAB, currentTab)
    }

    private fun showTab(tabId: Int) {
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
                .replace(R.id.container, fragment)
                .commit()
        }
        currentTab = tabId
        bindNavState(tabId)
    }

    private fun bindNavState(selectedId: Int) {
        val active = ContextCompat.getColor(this, R.color.accent)
        val inactive = ContextCompat.getColor(this, R.color.nav_inactive)

        tabs.forEach { tab ->
            val selected = tab.containerId == selectedId
            val icon = findViewById<ImageView>(tab.iconId)
            val label = findViewById<TextView>(tab.labelId)

            icon.setImageResource(if (selected) tab.activeIconRes else tab.iconRes)
            icon.setColorFilter(if (selected) active else inactive)
            label.setTextColor(if (selected) active else inactive)
            label.alpha = if (selected) 1f else 0.92f
            icon.alpha = if (selected) 1f else 0.92f
        }
    }

    private data class Tab(
        val containerId: Int,
        val iconId: Int,
        val labelId: Int,
        val iconRes: Int,
        val activeIconRes: Int
    )

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
