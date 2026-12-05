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
 * 视觉结构对齐 LuckyTool：浅灰背景、白色圆角卡片、大标题、圆形图标按钮。
 */
class MainActivity : AppCompatActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome

    private val tabs = listOf(
        Tab(R.id.navHome, R.id.navHomeIcon, R.id.navHomeLabel),
        Tab(R.id.navFeatures, R.id.navFeaturesIcon, R.id.navFeaturesLabel),
        Tab(R.id.navSearch, R.id.navSearchIcon, R.id.navSearchLabel),
        Tab(R.id.navSettings, R.id.navSettingsIcon, R.id.navSettingsLabel)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tabs.forEach { tab ->
            findViewById<LinearLayout>(tab.containerId).setOnClickListener { showTab(tab.containerId) }
        }

        val restored = savedInstanceState?.getInt(KEY_TAB)
        showTab(restored ?: R.id.navHome)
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
            icon.setColorFilter(if (selected) active else inactive)
            label.setTextColor(if (selected) active else inactive)
            label.alpha = if (selected) 1f else 0.9f
            icon.alpha = if (selected) 1f else 0.9f
        }
    }

    private data class Tab(val containerId: Int, val iconId: Int, val labelId: Int)

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
