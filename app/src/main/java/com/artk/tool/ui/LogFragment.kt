package com.artk.tool.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.ColorStateList
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.AppLog
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.snackbar.Snackbar

/**
 * 日志页。
 *
 * 用 RecyclerView 替代原 HorizontalScrollView + 可选中 TextView：
 * 原生纵向滚动、不抢触摸事件，长列表也不会卡顿。
 * 顶部按分类筛选，「复制日志」只复制当前分类可见内容。
 */
class LogFragment : Fragment(R.layout.fragment_log) {

    private lateinit var recyclerView: RecyclerView
    private lateinit var summaryView: TextView
    private lateinit var emptyView: TextView
    private lateinit var chipGroup: ChipGroup
    private val adapter = LogAdapter()
    private val handler = Handler(Looper.getMainLooper())
    private val chipByCategory = mutableMapOf<AppLog.Category, Chip>()
    private val categoryByChipId = mutableMapOf<Int, AppLog.Category>()
    private var filter = AppLog.Category.ALL

    private val poll = object : Runnable {
        override fun run() {
            // 用户停在最新位置时才自动刷新；一旦向上翻阅就暂停，避免滚动位置跳动
            if (isAdded && recyclerView.computeVerticalScrollOffset() < 8) refresh()
            handler.postDelayed(this, 1_500L)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.rvLogs)
        summaryView = view.findViewById(R.id.tvLogSummary)
        emptyView = view.findViewById(R.id.tvLogEmpty)
        chipGroup = view.findViewById(R.id.chipCategories)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
        recyclerView.setHasFixedSize(true)

        buildChips()
        refresh()

        view.findViewById<MaterialButton>(R.id.btnCopyLog).setOnClickListener {
            val text = AppLog.text(filter)
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("artk-logs", text))
            Snackbar.make(view, R.string.log_copied, Snackbar.LENGTH_SHORT).show()
        }
        view.findViewById<MaterialButton>(R.id.btnRefreshLog).setOnClickListener { refresh() }
        view.findViewById<MaterialButton>(R.id.btnClearLog).setOnClickListener {
            AppLog.clear()
            refresh()
            Snackbar.make(view, R.string.log_cleared, Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::recyclerView.isInitialized) {
            refresh()
            handler.removeCallbacks(poll)
            handler.postDelayed(poll, 1_500L)
        }
    }

    override fun onPause() {
        handler.removeCallbacks(poll)
        super.onPause()
    }

    private fun buildChips() {
        AppLog.Category.values().forEach { category ->
            val chip = Chip(requireContext()).apply {
                id = View.generateViewId()
                isCheckable = true
                text = label(category)
                textSize = 12f
            }
            chipByCategory[category] = chip
            categoryByChipId[chip.id] = category
            chipGroup.addView(chip)
        }
        @Suppress("DEPRECATION")
        chipGroup.setOnCheckedChangeListener { _, checkedId ->
            filter = categoryByChipId[checkedId] ?: AppLog.Category.ALL
            applyChipColors()
            refresh()
        }
        chipByCategory[AppLog.Category.ALL]?.isChecked = true
        applyChipColors()
    }

    private fun label(category: AppLog.Category): String =
        "${category.label} ${AppLog.count(category)}"

    private fun applyChipColors() {
        val selected = ContextCompat.getColor(requireContext(), R.color.accent)
        val unselected = ContextCompat.getColor(requireContext(), R.color.accent_soft)
        val selectedText = ContextCompat.getColor(requireContext(), R.color.white)
        val unselectedText = ContextCompat.getColor(requireContext(), R.color.accent)
        chipByCategory.forEach { (category, chip) ->
            val active = chip.isChecked || category == filter
            chip.chipBackgroundColor = ColorStateList.valueOf(if (active) selected else unselected)
            chip.setTextColor(if (active) selectedText else unselectedText)
        }
    }

    private fun refresh() {
        if (!::recyclerView.isInitialized) return
        chipByCategory.forEach { (category, chip) -> chip.text = label(category) }
        val list = AppLog.snapshot(filter)
        adapter.submit(list)
        summaryView.text = getString(R.string.log_count_fmt, list.size)
        emptyView.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
    }
}
