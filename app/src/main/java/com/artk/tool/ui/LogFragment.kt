package com.artk.tool.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.AppLog
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

/**
 * 日志页：RecyclerView 逐行渲染（长列表滑动流畅），顶部按来源/级别分类过滤。
 * 过滤器：全部 / 错误 / 警告 / 各日志来源（按当前日志里实际出现的 tag 动态生成）。
 */
class LogFragment : Fragment(R.layout.fragment_log) {

    private lateinit var adapter: LogAdapter
    private lateinit var chipContainer: android.widget.LinearLayout

    private var all: List<AppLog.Entry> = emptyList()
    private var selectedLabel = LABEL_ALL

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        chipContainer = view.findViewById(R.id.chipContainer)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerLog)
        recycler.setHasFixedSize(true)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        adapter = LogAdapter()
        recycler.adapter = adapter

        view.findViewById<MaterialButton>(R.id.btnCopyLog).setOnClickListener {
            val text = AppLog.text()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("artk-logs", text))
            Snackbar.make(view, R.string.log_copied, Snackbar.LENGTH_SHORT).show()
        }
        view.findViewById<MaterialButton>(R.id.btnClearLog).setOnClickListener {
            AppLog.clear()
            selectedLabel = LABEL_ALL
            refresh()
            Snackbar.make(view, R.string.log_cleared, Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    private fun refresh() {
        all = AppLog.snapshot()
        rebuildChips()
        applyFilter()
    }

    /** 过滤器定义：标签 → 谓词。 */
    private fun buildFilters(): List<Pair<String, (AppLog.Entry) -> Boolean>> = buildList {
        add(LABEL_ALL to { true })
        add("错误" to { it.level == "E" })
        add("警告" to { it.level == "W" })
        all.map { it.tag }.distinct().forEach { tag ->
            add(tag to { e -> e.tag == tag })
        }
    }

    private fun rebuildChips() {
        chipContainer.removeAllViews()
        buildFilters().forEach { (label, predicate) ->
            chipContainer.addView(makeChip(label, predicate))
        }
    }

    private fun makeChip(label: String, predicate: (AppLog.Entry) -> Boolean): TextView {
        val selected = label == selectedLabel
        return TextView(requireContext()).apply {
            text = label
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(dp(14), dp(6), dp(14), dp(6))
            val margin = dp(8)
            (layoutParams as? android.widget.LinearLayout.LayoutParams)
                ?: android.widget.LinearLayout.LayoutParams(
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
                ).also { layoutParams = it }
            (layoutParams as android.widget.LinearLayout.LayoutParams).marginEnd = margin
            setOnClickListener {
                selectedLabel = label
                rebuildChips()
                applyFilter()
            }
            // 选中态：主题蓝底白字；未选中：浅灰底深字
            background = GradientDrawable().apply {
                cornerRadius = dp(16).toFloat()
                setColor(if (selected) Color.parseColor("#2B7DE9") else Color.WHITE)
            }
            setTextColor(if (selected) Color.WHITE else Color.parseColor("#444444"))
        }
    }

    private fun applyFilter() {
        val predicate = buildFilters().firstOrNull { it.first == selectedLabel }?.second
        adapter.submit(all.filter { predicate?.invoke(it) ?: true })
    }

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    companion object {
        private const val LABEL_ALL = "全部"
    }
}
