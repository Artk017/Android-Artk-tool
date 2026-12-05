package com.artk.tool.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.Feature
import com.artk.tool.core.ChargeInfoController
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Feasibility
import com.artk.tool.core.RunGate
import com.artk.tool.core.ScopeRestart
import com.google.android.material.snackbar.Snackbar
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeProcess
import com.artk.tool.core.Section

/**
 * 分类详情页：一个分类下的全部功能开关。
 * 顶栏结构对齐 LuckyTool：圆形返回、大标题、圆形电源按钮（用于重启宿主进程）。
 */
class CategoryActivity : ThemeActivity() {

    private lateinit var section: Section
    private lateinit var adapter: FeatureRowAdapter
    /** 当前的重启提示条，改回原值时用于撤掉残留提示 */
    private var restartSnackbar: Snackbar? = null
    /** 重启作用域后刷新列表，清除黄色"待重启"标题 */
    private val restartDoneReceiver = object : android.content.BroadcastReceiver() {
        override fun onReceive(context: android.content.Context?, intent: android.content.Intent?) {
            if (intent?.action == ScopeRestart.ACTION_RESTART_DONE && ::adapter.isInitialized) {
                refreshRows()
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        androidx.core.content.ContextCompat.registerReceiver(
            this, restartDoneReceiver,
            android.content.IntentFilter(ScopeRestart.ACTION_RESTART_DONE),
            androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
        )

        val title = intent.getStringExtra(EXTRA_SECTION_TITLE).orEmpty()
        section = FeatureCatalog.sections.firstOrNull { it.title == title }
            ?: run {
                finish()
                return
            }

        findViewById<TextView>(R.id.tvCategoryTitle).text = section.title
        // 顶栏摘要与页脚统计小字按用户要求去除
        findViewById<TextView>(R.id.tvCategorySummary).visibility = View.GONE
        findViewById<TextView>(R.id.tvCategoryFooter).visibility = View.GONE

        adapter = FeatureRowAdapter(
            rootGranted = isRootGranted(),
            onToggle = { feature, checked ->
                ModulePrefs.setEnabled(this, feature.id, checked)
                if (feature.id == ChargeInfoController.FEATURE_ID) {
                    ChargeInfoController.onToggleChanged(this, checked)
                }
                if (feature.needsRestart) promptRestart(feature)
                refreshRows()
            },
            onSelectMode = { feature ->
                ModeDialog.show(this, feature) { value ->
                    ModulePrefs.setMode(this, feature.id, value)
                    refreshRows()
                    if (feature.needsRestart) promptRestart(feature)
                }
            },
            onLongPress = { feature -> showDetail(feature) },
            onLocked = { showRootRequiredDialog() }
        )

        val recycler = findViewById<RecyclerView>(R.id.recyclerRows)
        recycler.setHasFixedSize(true)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submit(FeatureRowAdapter.snapshot(this, section.features))

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<ImageView>(R.id.btnScopeRestart).setOnClickListener {
            ScopeRestart.showPending(this, findViewById(R.id.recyclerRows)) { refreshRows() }
        }
        findViewById<ImageView>(R.id.btnPower).setOnClickListener { showRestartDialog() }
        updateRestartButton()
    }

    /** 偏好 / 待重启状态变化后重建快照（列表不再逐行读 Binder） */
    private fun refreshRows() {
        if (!::section.isInitialized || !::adapter.isInitialized) return
        adapter.submit(FeatureRowAdapter.snapshot(this, section.features))
        updateRestartButton()
    }

    /** 顶栏重启按钮只在「确实有作用域待重启」时出现，无事可做时不占位 */
    private fun updateRestartButton() {
        val pending = ScopeRestart.hasPending(this)
        findViewById<ImageView>(R.id.btnScopeRestart).visibility =
            if (pending) View.VISIBLE else View.GONE
        if (!pending) restartSnackbar?.dismiss()
    }

    /** 改动注入类功能后提示重启作用域；已改回原值则不提示，并撤掉残留提示条 */
    private fun promptRestart(feature: Feature) {
        if (!ModulePrefs.isDirty(this, feature)) return
        restartSnackbar?.dismiss()
        restartSnackbar = Snackbar.make(
            findViewById(R.id.recyclerRows),
            getString(R.string.scope_restart_hint),
            Snackbar.LENGTH_LONG
        ).setAction(R.string.scope_restart_action) {
            ScopeRestart.restart(this, feature.scope, findViewById(R.id.recyclerRows)) {
                refreshRows()
            }
        }
        restartSnackbar?.show()
    }

    private fun isRootGranted(): Boolean = RunGate.isReady(this)

    private fun showRootRequiredDialog() {
        ArtkDialog.showMessage(this,
            getString(R.string.root_required_title), getString(R.string.root_required_msg))
    }

    private fun showDetail(feature: Feature) {
        ArtkDialog.showMessage(this, feature.title,
                buildString {
                    appendLine(feature.summary)
                    appendLine()
                    appendLine("${getString(R.string.detail_scope)}：${feature.scope.label}（${feature.scope.packageName}）")
                    appendLine("${getString(R.string.detail_status)}：${feature.feasibility.label}")
                    appendLine(
                        "${getString(R.string.detail_implement)}：" +
                            if (feature.implemented) getString(R.string.implemented_yes)
                            else getString(R.string.feature_not_implemented)
                    )
                    appendLine("${getString(R.string.detail_hook)}：${feature.hookPoint}")
                    appendLine()
                    append(if (feature.verified) getString(R.string.verified_yes) else getString(R.string.verified_no))
                }
        )
    }

    private fun showRestartDialog() {
        RestartUi.showOptions(this, findViewById(R.id.recyclerRows))
    }

    companion object {
        const val EXTRA_SECTION_TITLE = "section_title"
    }

    override fun onDestroy() {
        runCatching { unregisterReceiver(restartDoneReceiver) }
        super.onDestroy()
    }
}
