package com.artk.tool.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.core.DeviceInfo
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.ModulePrefs
import com.artk.tool.update.ReleaseInfo
import com.artk.tool.update.UpdateChecker
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar

/**
 * 主界面：模块功能开关列表。
 *
 * 当前阶段只负责“渲染开关 + 持久化状态”，不执行任何 Hook。
 */
class MainActivity : AppCompatActivity() {

    private lateinit var adapter: FeatureAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var masterSwitch: MaterialSwitch
    private lateinit var summaryView: TextView
    private lateinit var deviceView: TextView

    private var searchQuery: String = ""
    private var checkingUpdate = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.app_name)

        masterSwitch = findViewById(R.id.switchMaster)
        summaryView = findViewById(R.id.tvSummary)
        deviceView = findViewById(R.id.tvDeviceInfo)
        recyclerView = findViewById(R.id.recycler)

        adapter = FeatureAdapter(
            onToggle = { feature, checked -> onFeatureToggled(feature, checked) },
            onLongPress = { feature -> showFeatureDetail(feature) }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // 先同步状态再挂监听，避免初始化时误触发保存与提示
        masterSwitch.isChecked = ModulePrefs.isMasterEnabled(this)
        masterSwitch.setOnCheckedChangeListener { _, checked ->
            ModulePrefs.setMasterEnabled(this, checked)
            refresh(forceTop = false)
            snack(if (checked) R.string.master_on else R.string.master_off)
        }

        deviceView.text = buildDeviceLine()
        refresh()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)

        val searchItem = menu.findItem(R.id.action_search)
        (searchItem.actionView as? SearchView)?.apply {
            queryHint = getString(R.string.action_search_hint)
            setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(text: String?): Boolean = false
                override fun onQueryTextChange(text: String?): Boolean {
                    searchQuery = text.orEmpty()
                    refresh()
                    return true
                }
            })
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_update -> {
            checkForUpdates()
            true
        }

        R.id.action_about -> {
            showAbout()
            true
        }

        else -> super.onOptionsItemSelected(item)
    }

    // region 列表

    private fun onFeatureToggled(feature: Feature, checked: Boolean) {
        ModulePrefs.setEnabled(this, feature.id, checked)
        updateSummary()
    }

    private fun refresh(forceTop: Boolean = true) {
        val rows = buildRows(searchQuery)
        adapter.submit(rows)
        if (forceTop) {
            recyclerView.post { recyclerView.scrollToPosition(0) }
        }
        updateSummary()
    }

    private fun buildRows(rawQuery: String): List<FeatureAdapter.Row> {
        val keyword = rawQuery.trim()
        val rows = mutableListOf<FeatureAdapter.Row>()

        FeatureCatalog.sections.forEach { section ->
            val visible = if (keyword.isEmpty()) {
                section.features
            } else {
                section.features.filter { it.matches(keyword) }
            }
            if (visible.isNotEmpty()) {
                rows += FeatureAdapter.Row.Header(section, visible.size)
                visible.forEach { rows += FeatureAdapter.Row.Item(it) }
            }
        }
        return rows
    }

    private fun updateSummary() {
        val enabled = ModulePrefs.enabledCount(this)
        summaryView.text = getString(
            R.string.summary_line,
            FeatureCatalog.totalCount(),
            FeatureCatalog.readyCount(),
            FeatureCatalog.verifiedCount(),
            enabled
        )
        masterSwitch.isChecked = ModulePrefs.isMasterEnabled(this)
    }

    private fun buildDeviceLine(): String {
        val device = DeviceInfo.read()
        return getString(
            R.string.device_line,
            "${device.brand} ${device.model}",
            device.androidRelease,
            device.sdkInt
        )
    }

    private fun Feature.matches(keyword: String): Boolean =
        title.contains(keyword, ignoreCase = true) ||
            summary.contains(keyword, ignoreCase = true) ||
            scope.label.contains(keyword, ignoreCase = true) ||
            feasibility.label.contains(keyword, ignoreCase = true)

    private fun showFeatureDetail(feature: Feature) {
        val verifiedText = if (feature.verified) {
            getString(R.string.verified_yes)
        } else {
            getString(R.string.verified_no)
        }
        MaterialAlertDialogBuilder(this)
            .setTitle(feature.title)
            .setMessage(
                buildString {
                    appendLine(feature.summary)
                    appendLine()
                    appendLine("${getString(R.string.detail_scope)}：${feature.scope.label}（${feature.scope.packageName}）")
                    appendLine("${getString(R.string.detail_status)}：${feature.feasibility.label}")
                    appendLine("${getString(R.string.detail_verified)}：$verifiedText")
                    appendLine()
                    append(getString(R.string.detail_hook, feature.hookPoint))
                }
            )
            .setPositiveButton(R.string.action_close, null)
            .show()
    }

    // endregion

    // region 更新与关于

    private fun checkForUpdates() {
        if (checkingUpdate) return
        checkingUpdate = true
        snack(R.string.update_checking)

        Thread {
            val releases = UpdateChecker.fetchAll()
            runOnUiThread {
                checkingUpdate = false
                showUpdateResult(releases)
            }
        }.start()
    }

    private fun showUpdateResult(releases: List<ReleaseInfo>) {
        if (releases.isEmpty()) {
            MaterialAlertDialogBuilder(this)
                .setTitle(R.string.update_title)
                .setMessage(R.string.update_failed)
                .setPositiveButton(R.string.action_close, null)
                .show()
            return
        }

        val current = BuildConfig.VERSION_NAME
        val newest = releases.maxByOrNull { it.version }
        val hasUpdate = newest != null && UpdateChecker.compareVersion(newest.version, current) > 0

        val body = buildString {
            appendLine(getString(R.string.update_current, current))
            appendLine()
            releases.forEach { release ->
                appendLine("【${release.source}】${release.tag}")
                appendLine(release.notes.take(240).ifBlank { getString(R.string.update_no_notes) })
                appendLine()
            }
            if (hasUpdate) append(getString(R.string.update_available, newest?.tag ?: ""))
            else append(getString(R.string.update_latest))
        }

        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.update_title)
            .setMessage(body)
            .setPositiveButton(R.string.update_open_github) { _, _ ->
                openUrl(releases.firstOrNull { it.source == "GitHub" }?.pageUrl ?: UpdateChecker.GITHUB_REPO)
            }
            .setNeutralButton(R.string.update_open_gitee) { _, _ ->
                openUrl(releases.firstOrNull { it.source == "Gitee" }?.pageUrl ?: UpdateChecker.GITEE_REPO)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun showAbout() {
        val device = DeviceInfo.read()
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.about_title)
            .setMessage(
                buildString {
                    appendLine(getString(R.string.about_version, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE))
                    appendLine()
                    appendLine(getString(R.string.about_device, "${device.brand} ${device.model}", device.androidRelease, device.sdkInt, device.romVersion))
                    appendLine()
                    appendLine(getString(R.string.about_stage))
                    appendLine()
                    appendLine(UpdateChecker.GITHUB_REPO)
                    append(UpdateChecker.GITEE_REPO)
                }
            )
            .setPositiveButton(R.string.update_open_github) { _, _ -> openUrl(UpdateChecker.GITHUB_REPO) }
            .setNeutralButton(R.string.update_open_gitee) { _, _ -> openUrl(UpdateChecker.GITEE_REPO) }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun openUrl(url: String) {
        runCatching {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }.onFailure {
            snack(R.string.update_no_browser)
        }
    }

    // endregion

    private fun snack(resId: Int) {
        Snackbar.make(recyclerView, resId, Snackbar.LENGTH_SHORT).show()
    }
}
