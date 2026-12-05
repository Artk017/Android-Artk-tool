package com.artk.tool.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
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
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.artk.tool.R
import com.artk.tool.core.AppLog
import com.artk.tool.core.LsposedState
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RunGate
import com.artk.tool.core.UiPrefs
import com.artk.tool.ui.compose.BottomTab
import com.artk.tool.ui.compose.LiquidGlassBottomBar

/**
 * 主界面：底部液态玻璃胶囊导航（Compose 实现）+ 四个 Fragment 页面。
 *
 * 底栏可见项与「模块总开关」绑定：
 *  - 无 root：只保留「首页」「设置」
 *  - 有 root 但 LSPosed 未启用本模块：只保留「首页」「设置」
 *  - root + LSPosed 就绪但总开关关闭：只保留「首页」「设置」
 *  - 三者全部满足：显示四项；总开关关闭时若停在「功能 / 搜索」会自动回到首页
 */
class MainActivity : AppCompatActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome
    private var initialized = false

    private var selectedTabId by mutableStateOf(R.id.navHome)
    private var featuresEnabled by mutableStateOf(false)
    private var barCornerPercent by mutableStateOf(UiPrefs.DEFAULT_BAR_CORNER)
    private var indicatorCorner by mutableStateOf(UiPrefs.DEFAULT_CORNER)
    private var barScale by mutableStateOf(UiPrefs.DEFAULT_SCALE)

    /** 界面设置 / 总开关 / root 标记变化时只更新对应 state，避免整页重建 */
    private val appPrefsListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        when (key) {
            UiPrefs.KEY_INDICATOR_CORNER -> indicatorCorner = UiPrefs.cornerPercent(this)
            UiPrefs.KEY_BAR_SCALE -> barScale = UiPrefs.barScale(this)
            UiPrefs.KEY_BAR_CORNER -> barCornerPercent = UiPrefs.barCornerPercent(this)
            ModulePrefs.KEY_MASTER, ModulePrefs.KEY_ROOT_VERIFIED -> refreshGate()
        }
    }

    /** LSPosed 状态在后台读取完成后由 HomeFragment 广播过来 */
    private val stateReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == RunGate.ACTION_STATE_CHANGED) refreshGate()
        }
    }

    private val tabs = listOf(
        BottomTab(R.id.navHome, "首页", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
        BottomTab(R.id.navFeatures, "功能", R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = true),
        BottomTab(R.id.navSearch, "搜索", R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = true),
        BottomTab(R.id.navSettings, "设置", R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false),
        BottomTab(R.id.navLogs, "日志", R.drawable.ic_nav_logs, R.drawable.ic_nav_logs_active, gated = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        barCornerPercent = UiPrefs.barCornerPercent(this)
        indicatorCorner = UiPrefs.cornerPercent(this)
        barScale = UiPrefs.barScale(this)
        featuresEnabled = RunGate.canUseFeatures(this)

        val prefs = ModulePrefs.prefs(this)
        prefs.registerOnSharedPreferenceChangeListener(appPrefsListener)
        ContextCompat.registerReceiver(
            this,
            stateReceiver,
            IntentFilter(RunGate.ACTION_STATE_CHANGED),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )

        val restored = savedInstanceState?.getInt(KEY_TAB) ?: R.id.navHome
        selectedTabId = if (isTabAvailable(restored)) restored else R.id.navHome

        findViewById<ComposeView>(R.id.navCompose).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        LiquidGlassBottomBar(
                            tabs = tabs,
                            granted = featuresEnabled,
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

        findViewById<View>(R.id.btnRestart).setOnClickListener {
            RestartUi.showOptions(this, findViewById(R.id.container))
        }

        showTab(selectedTabId)
        initialized = true

        // 后台预热：已授权时读一次 LSPosed 配置并缓存，避免主线程触发 su
        prewarmLsposedState()
    }

    override fun onResume() {
        super.onResume()
        refreshGate()
        prewarmLsposedState()
    }

    override fun onDestroy() {
        if (initialized) {
            runCatching { unregisterReceiver(stateReceiver) }
        }
        ModulePrefs.prefs(this).unregisterOnSharedPreferenceChangeListener(appPrefsListener)
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_TAB, currentTab)
    }

    /** 仅在用户已主动授权 root 后才读 LSPosed 配置，绝不主动申请 root */
    private fun prewarmLsposedState() {
        if (!RunGate.isRootGranted(applicationContext)) return
        Thread {
            LsposedState.detect(applicationContext)
            RunGate.notifyStateChanged(applicationContext)
        }.start()
    }

    private fun refreshGate() {
        val enabled = RunGate.canUseFeatures(this)
        if (enabled == featuresEnabled && (!initialized || isTabAvailable(currentTab))) return
        featuresEnabled = enabled
        AppLog.i(AppLog.Category.MODULE, "MainActivity", "功能页可见性 → ${if (enabled) "显示" else "隐藏"}")
        if (initialized && !isTabAvailable(currentTab)) showTab(R.id.navHome)
    }

    private fun isTabAvailable(tabId: Int): Boolean {
        val tab = tabs.firstOrNull { it.id == tabId } ?: return false
        return featuresEnabled || !tab.gated
    }

    private fun showTab(tabId: Int) {
        if (!isTabAvailable(tabId)) return

        val fragment = cache.getOrPut(tabId) {
            when (tabId) {
                R.id.navFeatures -> FeaturesFragment()
                R.id.navSearch -> SearchFragment()
                R.id.navSettings -> SettingsFragment()
                R.id.navLogs -> LogFragment()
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
        AppLog.d(AppLog.Category.UI, "MainActivity", "切换页面 → ${tabs.first { it.id == tabId }.label}")
    }

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
