package com.artk.tool.ui

import android.content.Context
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
 *
 * **状态快照**：[Row.Item] 自带 enabled / mode / pending，由调用方在 [snapshot]
 * 里一次性读出。列表滚动时不再逐行访问 RemotePreferences（Binder IPC），
 * 数据变更后调用方重建快照即可。
 *
 * 未实现（`Feature.implemented == false`）的功能：开关灰显、不可切换，摘要前加
 * 「待实现」标记，点击或长按都只弹详情——避免用户以为开关生效但模块坏了。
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
        data class Item(
            val feature: Feature,
            val enabled: Boolean = false,
            val mode: String = "0",
            val pending: Boolean = false
        ) : Row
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
            is Row.Item -> (holder as ItemHolder).bind(row, position == rows.lastIndex)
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

        fun bind(row: Row.Item, isLast: Boolean) {
            val feature = row.feature
            val context = itemView.context

            title.text = feature.title
            // 仅当「待重启」状态时才标黄：改动了注入类功能但还没重启对应作用域
            title.setTextColor(
                ContextCompat.getColor(
                    context,
                    if (row.pending) R.color.status_probe else R.color.text_primary
                )
            )

            val feasible = feature.feasibility != Feasibility.NOT_APPLICABLE
            val interactable = feasible && feature.implemented
            val enabled = interactable && rootGranted

            if (feature.isModeFeature) {
                // 多选模式功能：隐藏开关，摘要显示「当前模式: X」；
                // 「需要重启」只在真正待重启(pending)时显示，避免永远挂着静态提示。
                switch.visibility = View.GONE
                val mode = row.mode.toIntOrNull() ?: 0
                val current = feature.modeOptions.getOrNull(mode)
                    ?: feature.modeOptions.firstOrNull().orEmpty()
                desc.text = buildString {
                    append(feature.summary)
                    append('\n')
                    append(context.getString(R.string.mode_current))
                    append(": ")
                    append(current)
                    if (!feature.implemented) {
                        append('\n')
                        append(context.getString(R.string.feature_not_implemented))
                    }
                    if (row.pending) {
                        append('\n')
                        append(context.getString(R.string.mode_needs_reboot))
                    }
                }
            } else {
                switch.visibility = View.VISIBLE
                switch.setOnCheckedChangeListener(null)
                switch.isChecked = interactable && row.enabled
                switch.isEnabled = enabled
                switch.alpha = if (enabled) 1f else 0.4f
                switch.setOnCheckedChangeListener { _, checked -> onToggle(feature, checked) }
                desc.text = if (feature.implemented) {
                    feature.summary
                } else {
                    context.getString(R.string.feature_not_implemented) + " · " + feature.summary
                }
            }

            container.alpha = if (enabled) 1f else 0.55f
            container.setOnClickListener {
                when {
                    !rootGranted -> onLocked()
                    // 未实现的功能没有可切换的开关，只把详情摊开说明
                    !feature.implemented -> onLongPress(feature)
                    feasible && feature.isModeFeature -> onSelectMode(feature)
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

        /** 批量构建：一次读远端偏好 + 一次读本地基线，滚动时不再逐行访问 Binder。
         *  多选模式功能存的是字符串，不能走布尔读取，否则类转换异常。 */
        fun snapshot(context: Context, features: List<Feature>): List<Row.Item> {
            val master = ModulePrefs.isMasterEnabled(context)
            val states = ModulePrefs.readStates(context, features)
            return features.map { feature ->
                val state = states[feature.id]
                Row.Item(
                    feature = feature,
                    enabled = if (feature.isModeFeature) false else master && state?.on == true,
                    mode = state?.value ?: "0",
                    pending = state?.dirty == true
                )
            }
        }

        /** 单个功能（搜索结果等零散场景） */
        fun itemOf(context: Context, feature: Feature): Row.Item =
            snapshot(context, listOf(feature)).first()
    }
}
