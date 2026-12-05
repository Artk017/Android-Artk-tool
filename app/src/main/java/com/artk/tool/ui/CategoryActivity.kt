package com.artk.tool.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Feasibility
import com.artk.tool.core.RunGate
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeProcess
import com.artk.tool.core.Section
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 分类详情页：一个分类下的全部功能开关。
 * 顶栏结构对齐 LuckyTool：圆形返回、大标题、圆形电源按钮（用于重启宿主进程）。
 */
class CategoryActivity : AppCompatActivity() {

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
        findViewById<TextView>(R.id.tvCategorySummary).text =
            section.features.joinToString(" · ") { it.title }

        adapter = FeatureRowAdapter(
            rootGranted = isRootGranted(),
            onToggle = { feature, checked ->
                ModulePrefs.setEnabled(this, feature.id, checked)
                updateFooter()
            },
            onSelectMode = { feature ->
                ModeDialog.show(this, feature) { value ->
                    ModulePrefs.setMode(this, feature.id, value)
                    adapter.notifyDataSetChanged()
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
        findViewById<ImageView>(R.id.btnPower).setOnClickListener { showRestartDialog() }

        updateFooter()
    }

    private fun updateFooter() {
        val ready = section.features.count { it.feasibility == Feasibility.READY }
        val probe = section.features.count { it.feasibility == Feasibility.NEEDS_PROBE }
        val verified = section.features.count { it.verified }
        val needsRestart = section.features.any { it.scope == ScopeProcess.SYSTEM_SERVER }

        val base = getString(R.string.category_footer_fmt, ready, probe, verified)
        val extra = if (needsRestart) "\n" + getString(R.string.category_needs_restart) else ""
        findViewById<TextView>(R.id.tvCategoryFooter).text = base + extra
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
