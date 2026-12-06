package com.artk.tool.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.ChargeInfoController
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeRestart
import com.google.android.material.snackbar.Snackbar
import com.artk.tool.core.RunGate

/**
 * 搜索页：按标题 / 说明 / 进程 / 状态过滤 20 项功能，结果按分类分组展示，可直接开关。
 */
class SearchFragment : Fragment(R.layout.fragment_search) {

    private lateinit var adapter: FeatureRowAdapter
    /** 当前的重启提示条，改回原值时用于撤掉残留提示 */
    private var restartSnackbar: Snackbar? = null
    private val restartDoneReceiver = object : android.content.BroadcastReceiver() {
        override fun onReceive(context: android.content.Context?, intent: android.content.Intent?) {
            if (intent?.action == ScopeRestart.ACTION_RESTART_DONE && ::adapter.isInitialized) {
                refreshResults()
            }
        }
    }

    private lateinit var hintView: TextView

    private var pendingQuery = ""
    private val searchDebounce = Runnable { performSearch(pendingQuery) }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        hintView = view.findViewById(R.id.tvSearchHint)
        adapter = FeatureRowAdapter(
            rootGranted = isRootGranted(),
            onToggle = { feature, checked ->
                ModulePrefs.setEnabled(requireContext(), feature.id, checked)
                // 免注入功能由 app 进程自己执行，必须显式通知它切换
                if (feature.id == ChargeInfoController.FEATURE_ID) {
                    ChargeInfoController.onToggleChanged(requireContext(), checked)
                }
                if (feature.needsRestart) promptRestart(feature)
                refreshResults()
            },
            onSelectMode = { feature ->
                ModeDialog.show(requireContext(), feature) { value ->
                    ModulePrefs.setMode(requireContext(), feature.id, value)
                    if (feature.needsRestart) promptRestart(feature)
                    refreshResults()
                }
            },
            onLongPress = { feature -> showDetail(feature) },
            onLocked = { showRootRequiredDialog() }
        )

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerSearch)
        recycler.setHasFixedSize(true)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        val input = view.findViewById<EditText>(R.id.etSearch)
        input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
            override fun afterTextChanged(s: Editable?) {
                pendingQuery = s?.toString().orEmpty()
                view.removeCallbacks(searchDebounce)
                view.postDelayed(searchDebounce, 180)
            }
        })
    }

    override fun onStart() {
        super.onStart()
        androidx.core.content.ContextCompat.registerReceiver(
            requireContext(), restartDoneReceiver,
            android.content.IntentFilter(ScopeRestart.ACTION_RESTART_DONE),
            androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        runCatching { requireContext().unregisterReceiver(restartDoneReceiver) }
        super.onStop()
    }

    override fun onDestroyView() {
        view?.removeCallbacks(searchDebounce)
        super.onDestroyView()
    }

    private fun performSearch(raw: String) {
        val keyword = raw.trim()
        if (keyword.isEmpty()) {
            adapter.submit(emptyList())
            hintView.visibility = View.VISIBLE
            hintView.setText(R.string.search_empty_hint)
            return
        }

        val rows = mutableListOf<FeatureRowAdapter.Row>()
        FeatureCatalog.sections.forEach { section ->
            val matched = section.features.filter { it.matches(keyword) }
            if (matched.isNotEmpty()) {
                rows += FeatureRowAdapter.Row.Header(section.title)
                rows += FeatureRowAdapter.snapshot(requireContext(), matched)
            }
        }

        adapter.submit(rows)
        hintView.visibility = View.VISIBLE
        hintView.text = if (rows.isEmpty()) {
            getString(R.string.search_no_result)
        } else {
            getString(R.string.search_result_fmt, rows.count { it is FeatureRowAdapter.Row.Item })
        }
    }

    /** 开关 / 模式变化后重建结果快照：列表不再逐行读偏好（Binder） */
    private fun refreshResults() {
        if (!isAdded) return
        performSearch(pendingQuery)
        if (!ScopeRestart.hasPending(requireContext())) restartSnackbar?.dismiss()
    }

    private fun promptRestart(feature: com.artk.tool.core.Feature) {
        if (!ModulePrefs.isDirty(requireContext(), feature)) return
        val view = view ?: return
        restartSnackbar?.dismiss()
        restartSnackbar = Snackbar.make(view.findViewById(R.id.recyclerSearch),
            getString(R.string.scope_restart_hint), Snackbar.LENGTH_LONG)
            .setAction(R.string.scope_restart_action) {
                ScopeRestart.restart(requireContext(), feature.scope, view.findViewById(R.id.recyclerSearch)) {
                    refreshResults()
                }
            }
        restartSnackbar?.show()
    }

    private fun isRootGranted(): Boolean = RunGate.isReady(requireContext())

    private fun showRootRequiredDialog() {
        ArtkDialog.showMessage(requireContext(),
            getString(R.string.root_required_title), getString(R.string.root_required_msg))
    }

    private fun Feature.matches(keyword: String): Boolean =
        title.contains(keyword, true) ||
            summary.contains(keyword, true) ||
            scope.label.contains(keyword, true) ||
            scope.packageName.contains(keyword, true) ||
            feasibility.label.contains(keyword, true) ||
            hookPoint.contains(keyword, true)

    private fun showDetail(feature: Feature) {
        ArtkDialog.showMessage(requireContext(), feature.title,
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
                    append(getString(R.string.detail_hook) + "：" + feature.hookPoint)
                }
        )
    }
}
