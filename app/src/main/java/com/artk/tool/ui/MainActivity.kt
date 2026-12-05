package com.artk.tool.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.artk.tool.R
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RootChecker

/**
 * 主界面：底部液态玻璃胶囊导航（参数取自 LuckyTool 反编译源码）。
 *
 * 未获得 root 时只保留「首页」「设置」两个入口；授权后恢复「功能」「搜索」。
 * 导航参数：高度 60dp、CircleShape(radius 30dp)、item 48×48dp、选中指示器 primary@15%。
 */
class MainActivity : AppCompatActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome

    private lateinit var tabs: List<Tab>
    private var rootGranted = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tabs = listOf(
            Tab(R.id.navHome, R.id.navHomeIcon, R.id.navHomeLabel,
                R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
            Tab(R.id.navFeatures, R.id.navFeaturesIcon, R.id.navFeaturesLabel,
                R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = true),
            Tab(R.id.navSearch, R.id.navSearchIcon, R.id.navSearchLabel,
                R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = true),
            Tab(R.id.navSettings, R.id.navSettingsIcon, R.id.navSettingsLabel,
                R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false)
        )

        tabs.forEach { tab ->
            findViewById<LinearLayout>(tab.containerId).setOnClickListener { showTab(tab.containerId) }
        }

        rootGranted = isRootGranted()
        applyNavGating()
        showTab(savedInstanceState?.getInt(KEY_TAB)?.takeIf { isTabAvailable(it) } ?: R.id.navHome)
    }

    override fun onResume() {
        super.onResume()
        val granted = isRootGranted()
        if (granted != rootGranted) {
            rootGranted = granted
            applyNavGating()
            if (!isTabAvailable(currentTab)) showTab(R.id.navHome) else bindNavState(currentTab)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_TAB, currentTab)
    }

    private fun isRootGranted(): Boolean =
        RootChecker.detectEnvironment(this) != RootChecker.Env.NONE &&
            ModulePrefs.isRootVerified(this)

    private fun isTabAvailable(tabId: Int): Boolean {
        val tab = tabs.firstOrNull { it.containerId == tabId } ?: return false
        return rootGranted || !tab.gated
    }

    /** 未授权时隐藏「功能」「搜索」两个入口 */
    private fun applyNavGating() {
        tabs.filter { it.gated }.forEach { tab ->
            findViewById<View>(tab.containerId).visibility =
                if (rootGranted) View.VISIBLE else View.GONE
        }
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
            val container = findViewById<LinearLayout>(tab.containerId)
            val icon = findViewById<ImageView>(tab.iconId)
            val label = findViewById<TextView>(tab.labelId)

            // 选中：48dp 圆形 primary@15% 指示器；未选中：圆形 mask 的按压反馈
            container.setBackgroundResource(
                if (selected) R.drawable.bg_nav_indicator else R.drawable.bg_nav_item_ripple
            )
            icon.setImageResource(if (selected) tab.activeIconRes else tab.iconRes)
            icon.setColorFilter(if (selected) active else inactive)
            label.setTextColor(if (selected) active else inactive)
        }
    }

    private data class Tab(
        val containerId: Int,
        val iconId: Int,
        val labelId: Int,
        val iconRes: Int,
        val activeIconRes: Int,
        val gated: Boolean
    )

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
