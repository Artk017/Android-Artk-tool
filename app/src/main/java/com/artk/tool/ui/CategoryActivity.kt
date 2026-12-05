package com.artk.tool.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import com.artk.tool.core.RootChecker
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeProcess
import com.artk.tool.core.Section
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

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
            onLongPress = { feature -> showDetail(feature) },
            onLocked = { showRootRequiredDialog() }
        )

        val recycler = findViewById<RecyclerView>(R.id.recyclerRows)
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

    private fun isRootGranted(): Boolean =
        RootChecker.detectEnvironment(this) != RootChecker.Env.NONE &&
            ModulePrefs.isRootVerified(this)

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
        val processes = section.features.map { it.scope.packageName }.distinct()
        val command = processes.joinToString("\n") { "adb shell su -c \"killall $it\"" }

        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.action_restart_hint)
            .setMessage(
                "开关改动后需要让宿主进程重新加载模块。\n\n" +
                    "本应用不申请 root 权限，请用下面任一方式重启：\n" +
                    "1) 重启手机（最稳）\n" +
                    "2) 在 LSPosed 管理器中对本模块点「软重启」\n" +
                    "3) 电脑执行：\n$command"
            )
            .setPositiveButton("复制命令") { _, _ ->
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("artk-restart", command))
                Snackbar.make(findViewById(R.id.recyclerRows), "命令已复制", Snackbar.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    companion object {
        const val EXTRA_SECTION_TITLE = "section_title"
    }
}
