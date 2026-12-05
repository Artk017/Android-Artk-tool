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
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 分类详情页：一个分类下的全部功能开关。
 * 顶栏结构对齐 LuckyTool：圆形返回、大标题、圆形电源按钮（用于重启宿主进程）。
 */
class CategoryActivity : ThemeActivity() {

    private lateinit var section: Section
    private lateinit var adapter: FeatureRowAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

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
                if (feature.id == "charge_info_notification") {
                    ChargeInfoController.onToggleChanged(this, checked)
                }
                if (feature.needsRestart) promptRestart(feature)
            },
            onSelectMode = { feature ->
                ModeDialog.show(this, feature) { value ->
                    ModulePrefs.setMode(this, feature.id, value)
                    adapter.notifyDataSetChanged()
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
        adapter.submit(section.features.map { FeatureRowAdapter.Row.Item(it) })

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<ImageView>(R.id.btnScopeRestart).setOnClickListener {
            ScopeRestart.showPicker(this, section.features.map { it.scope }, findViewById(R.id.recyclerRows))
        }
        findViewById<ImageView>(R.id.btnPower).setOnClickListener { showRestartDialog() }
    }

    /** 改动注入类功能后提示重启作用域，Snackbar 带「立即重启」动作 */
    private fun promptRestart(feature: Feature) {
        Snackbar.make(
            findViewById(R.id.recyclerRows),
            getString(R.string.scope_restart_hint),
            Snackbar.LENGTH_LONG
        ).setAction(R.string.scope_restart_action) {
            ScopeRestart.restart(this, feature.scope, findViewById(R.id.recyclerRows))
        }.show()
    }

    private fun isRootGranted(): Boolean = RunGate.isReady(this)

    private fun showRootRequiredDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.root_required_title)
            .setMessage(R.string.root_required_msg)
            .setPositiveButton(R.string.action_close, null)
            .show()
    }

    private fun showDetail(feature: Feature) {
        MaterialAlertDialogBuilder(this)
            .setTitle(feature.title)
            .setMessage(
                buildString {
                    appendLine(feature.summary)
                    appendLine()
                    appendLine("${getString(R.string.detail_scope)}：${feature.scope.label}（${feature.scope.packageName}）")
                    appendLine("${getString(R.string.detail_status)}：${feature.feasibility.label}")
                    appendLine("${getString(R.string.detail_hook)}：${feature.hookPoint}")
                    appendLine()
                    append(if (feature.verified) getString(R.string.verified_yes) else getString(R.string.verified_no))
                }
            )
            .setPositiveButton(R.string.action_close, null)
            .show()
    }

    private fun showRestartDialog() {
        RestartUi.showOptions(this, findViewById(R.id.recyclerRows))
    }

    companion object {
        const val EXTRA_SECTION_TITLE = "section_title"
    }
}
