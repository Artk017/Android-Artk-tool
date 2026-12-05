package com.artk.tool.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.Feasibility
import com.artk.tool.core.Feature
import com.artk.tool.core.ModulePrefs
import com.google.android.material.materialswitch.MaterialSwitch

/**
 * 开关行 / 分组标题两态列表，供分类详情页与搜索结果共用。
 * 只负责渲染与回调，不执行任何 Hook。
 */
class FeatureRowAdapter(
    private val rootGranted: Boolean,
    private val onToggle: (Feature, Boolean) -> Unit,
    private val onSelectMode: (Feature) -> Unit,
    private val onLongPress: (Feature) -> Unit,
    private val onLocked: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    sealed interface Row {
        data class Header(val text: String) : Row
        data class Item(val feature: Feature) : Row
    }

    private val rows = mutableListOf<Row>()

    fun submit(newRows: List<Row>) {
        rows.clear()
        rows.addAll(newRows)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = rows.size

    override fun getItemViewType(position: Int): Int = when (rows[position]) {
        is Row.Header -> TYPE_HEADER
        is Row.Item -> TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            HeaderHolder(inflater.inflate(R.layout.item_header, parent, false))
        } else {
            ItemHolder(inflater.inflate(R.layout.item_switch_row, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val row = rows[position]) {
            is Row.Header -> (holder as HeaderHolder).bind(row.text)
            is Row.Item -> (holder as ItemHolder).bind(row.feature, position == rows.lastIndex)
        }
    }

    private class HeaderHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val text: TextView = view.findViewById(R.id.tvHeader)
        fun bind(value: String) {
            text.text = value
        }
    }

    private inner class ItemHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val title: TextView = view.findViewById(R.id.tvTitle)
        private val desc: TextView = view.findViewById(R.id.tvDesc)
        private val switch: MaterialSwitch = view.findViewById(R.id.switchFeature)
        private val divider: View = view.findViewById(R.id.dividerSwitch)
        private val container: View = view.findViewById(R.id.rowSwitch)

        fun bind(feature: Feature, isLast: Boolean) {
            val context = itemView.context
            title.text = feature.title
            // 仅当「待重启」状态时才标黄：改动了注入类功能但还没重启对应作用域
            val pending = feature.needsRestart && ModulePrefs.isRestartPending(feature.scope.prefKey)
            title.setTextColor(
                if (pending)
                    ContextCompat.getColor(context, R.color.status_probe)
                else ContextCompat.getColor(context, R.color.text_primary)
            )

            val feasible = feature.feasibility != Feasibility.NOT_APPLICABLE
            val enabled = feasible && rootGranted

            val isMode = feature.isModeFeature
            if (isMode) {
                // 多选模式功能：隐藏开关，摘要显示「当前模式: X」；
                // 「需要重启」只在真正待重启(pending)时显示，避免永远挂着静态提示。
                switch.visibility = View.GONE
                val mode = ModulePrefs.getMode(context, feature.id, "0").toIntOrNull() ?: 0
                val current = feature.modeOptions.getOrNull(mode) ?: feature.modeOptions.firstOrNull().orEmpty()
                val pending = feature.needsRestart && ModulePrefs.isRestartPending(feature.scope.prefKey)
                desc.text = buildString {
                    append(feature.summary)
                    append('\n')
                    append(context.getString(R.string.mode_current))
                    append(": ")
                    append(current)
                    if (pending) {
                        append('\n')
                        append(context.getString(R.string.mode_needs_reboot))
                    }
                }
            } else {
                switch.visibility = View.VISIBLE
                switch.setOnCheckedChangeListener(null)
                switch.isChecked = feasible && ModulePrefs.isEnabled(context, feature.id)
                switch.isEnabled = enabled
                switch.alpha = if (enabled) 1f else 0.4f
                switch.setOnCheckedChangeListener { _, checked -> onToggle(feature, checked) }
                desc.text = feature.summary
            }

            container.alpha = if (enabled) 1f else 0.55f
            container.setOnClickListener {
                when {
                    !rootGranted -> onLocked()
                    feasible && isMode -> onSelectMode(feature)
                    feasible -> switch.toggle()
                }
            }
            container.setOnLongClickListener {
                onLongPress(feature)
                true
            }
            divider.visibility = if (isLast) View.GONE else View.VISIBLE
        }
    }

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ITEM = 1
    }
}
