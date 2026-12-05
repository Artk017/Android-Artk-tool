package com.artk.tool.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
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
import com.artk.tool.core.LsposedState
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RunGate
import com.artk.tool.core.ScopeRestart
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
class MainActivity : ThemeActivity() {

    private val cache = mutableMapOf<Int, Fragment>()
    private var currentTab = R.id.navHome
    private var initialized = false

    private var selectedTabId by mutableStateOf(R.id.navHome)
    private var featuresEnabled by mutableStateOf(false)
    private var barCornerPercent by mutableStateOf(UiPrefs.DEFAULT_BAR_CORNER)
    private var indicatorCorner by mutableStateOf(UiPrefs.DEFAULT_CORNER)
    private var barScale by mutableStateOf(UiPrefs.DEFAULT_SCALE)

    /** 底栏外观即时预览：监听独立的 UI 偏好文件，与模块开关互不干扰 */
    private val uiPrefsListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        when (key) {
            UiPrefs.KEY_INDICATOR_CORNER -> indicatorCorner = UiPrefs.cornerPercent(this)
            UiPrefs.KEY_BAR_SCALE -> barScale = UiPrefs.barScale(this)
            UiPrefs.KEY_BAR_CORNER -> barCornerPercent = UiPrefs.barCornerPercent(this)
        }
    }

    /** 模块侧变化（总开关 / root 标记）→ 重算底栏可见项 */
    private val modulePrefsListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        if (key == ModulePrefs.KEY_MASTER || key == ModulePrefs.KEY_ROOT_VERIFIED) refreshGate()
    }

    /** LSPosed 状态 / 作用域重启在后台完成后由广播刷新 */
    private val stateReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            when (intent?.action) {
                RunGate.ACTION_STATE_CHANGED -> refreshGate()
                ScopeRestart.ACTION_RESTART_DONE -> updateScopeRestartButton()
            }
        }
    }

    /** 底栏顺序按用户要求：调试 / 功能 / 主页 / 搜索 / 设置。
     *  调试与主页、设置一样不受模块总开关限制（gated=false），始终可见。
     *  日志页已从底栏移除，改由设置页「查看日志」进入。 */
    private val tabs = listOf(
        BottomTab(R.id.navDebug, "调试", R.drawable.ic_nav_debug, R.drawable.ic_nav_debug_active, gated = false),
        BottomTab(R.id.navFeatures, "功能", R.drawable.ic_nav_grid, R.drawable.ic_nav_grid_active, gated = true),
        BottomTab(R.id.navHome, "主页", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active, gated = false),
        BottomTab(R.id.navSearch, "搜索", R.drawable.ic_nav_search, R.drawable.ic_nav_search_active, gated = true),
        BottomTab(R.id.navSettings, "设置", R.drawable.ic_nav_settings, R.drawable.ic_nav_settings_active, gated = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        barCornerPercent = UiPrefs.barCornerPercent(this)
        indicatorCorner = UiPrefs.cornerPercent(this)
        barScale = UiPrefs.barScale(this)
        featuresEnabled = RunGate.canUseFeatures(this)

        UiPrefs.registerListener(this, uiPrefsListener)
        ModulePrefs.registerListener(this, modulePrefsListener)
        // 启动即同步一份到 legacy shared_prefs，保证 Hook 侧 XSharedPreferences 读到最新配置
        ModulePrefs.mirrorForHook(this)
        ContextCompat.registerReceiver(
            this,
            stateReceiver,
            IntentFilter().apply {
                addAction(RunGate.ACTION_STATE_CHANGED)
                addAction(ScopeRestart.ACTION_RESTART_DONE)
            },
            ContextCompat.RECEIVER_NOT_EXPORTED
        )

        // 主题切换会 recreate，savedInstanceState 有时不保留页签；
        // 额外用偏好记录当前页签，保证切换后仍停留原页面
        val restored = savedInstanceState?.getInt(KEY_TAB)
            ?: UiPrefs.lastTab(this, R.id.navHome)
        selectedTabId = if (isTabAvailable(restored)) restored else R.id.navHome

        // 注意：必须在 apply 作用域之外取，否则 findViewById 会解析成 ComposeView 自己的，
        // 只会在它自己的子树里找，永远拿不到同级的 container（玻璃层因此一直是 null、从未创建）
        val backdropView = findViewById<View>(R.id.container)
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
                            onSelect = { showTab(it) },
                            // 采样页面内容做真实背景模糊（液态玻璃的透光来源）
                            backdropSource = backdropView
                        )
                    }
                }
            }
        }

        findViewById<View>(R.id.btnRestart).setOnClickListener {
            RestartUi.showOptions(this, findViewById(R.id.container))
        }

        // 作用域重启与电源重启并列放在右上角，按需显示
        findViewById<View>(R.id.btnScopeRestart).setOnClickListener {
            ScopeRestart.showPending(this, findViewById(R.id.container)) { updateScopeRestartButton() }
        }
        updateScopeRestartButton()

        showTab(selectedTabId)
        initialized = true

        // 后台预热：已授权时读一次 LSPosed 配置并缓存，避免主线程触发 su
        prewarmLsposedState()
    }

    override fun onResume() {
        super.onResume()
        refreshGate()
        prewarmLsposedState()
        updateScopeRestartButton()
    }

    override fun onDestroy() {
        if (initialized) {
            runCatching { unregisterReceiver(stateReceiver) }
        }
        ModulePrefs.unregisterListener(this, modulePrefsListener)
        UiPrefs.unregisterListener(this, uiPrefsListener)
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
        if (initialized && !isTabAvailable(currentTab)) showTab(R.id.navHome)
    }

    /** 右上角「重启作用域」按钮：与电源按钮并列，仅在确有作用域待重启时出现 */
    private fun updateScopeRestartButton() {
        findViewById<View>(R.id.btnScopeRestart).visibility =
            if (ScopeRestart.hasPending(this)) View.VISIBLE else View.GONE
    }

    private fun isTabAvailable(tabId: Int): Boolean {        val tab = tabs.firstOrNull { it.id == tabId } ?: return false
        return featuresEnabled || !tab.gated
    }

    private fun showTab(tabId: Int) {
        if (!isTabAvailable(tabId)) return

        val fragment = cache.getOrPut(tabId) {
            when (tabId) {
                R.id.navDebug -> DebugFragment()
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
        UiPrefs.setLastTab(this, tabId)
    }

    companion object {
        private const val KEY_TAB = "current_tab"
    }
}
