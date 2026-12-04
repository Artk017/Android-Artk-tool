package com.artk.tool.ui

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.Feasibility
import com.artk.tool.core.Feature
import com.artk.tool.core.Section
import com.google.android.material.materialswitch.MaterialSwitch

/**
 * 分组 + 条目的两级列表。分组标题由 [Row.Header] 提供，开关由 [Row.Item] 提供。
 */
class FeatureAdapter(
    private val onToggle: (Feature, Boolean) -> Unit,
    private val onLongPress: (Feature) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    sealed interface Row {
        val key: String

        data class Header(val section: Section, val visibleCount: Int) : Row {
            override val key: String get() = "header_${section.title}"
        }

        data class Item(val feature: Feature) : Row {
            override val key: String get() = "item_${feature.id}"
        }
    }

    private val rows = mutableListOf<Row>()

    fun submit(newRows: List<Row>) {
        rows.clear()
        rows.addAll(newRows)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = rows.size

    override fun getItemViewType(position: Int): Int =
        when (rows[position]) {
            is Row.Header -> TYPE_HEADER
            is Row.Item -> TYPE_ITEM
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            HeaderHolder(inflater.inflate(R.layout.item_section, parent, false))
        } else {
            FeatureHolder(inflater.inflate(R.layout.item_feature, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val row = rows[position]) {
            is Row.Header -> (holder as HeaderHolder).bind(row)
            is Row.Item -> (holder as FeatureHolder).bind(row.feature)
        }
    }

    private class HeaderHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val title: TextView = view.findViewById(R.id.tvSectionTitle)
        private val subtitle: TextView = view.findViewById(R.id.tvSectionSubtitle)

        fun bind(row: Row.Header) {
            title.text = row.section.title
            subtitle.text = "${row.section.subtitle} · 显示 ${row.visibleCount} 项"
        }
    }

    private inner class FeatureHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val card: View = view
        private val title: TextView = view.findViewById(R.id.tvTitle)
        private val summary: TextView = view.findViewById(R.id.tvSummary)
        private val scope: TextView = view.findViewById(R.id.tvScope)
        private val status: TextView = view.findViewById(R.id.tvStatus)
        private val switch: MaterialSwitch = view.findViewById(R.id.switchFeature)

        fun bind(feature: Feature) {
            val context = card.context
            title.text = feature.title
            summary.text = feature.summary
            scope.text = feature.scope.label

            status.text = feature.feasibility.label
            val statusColor = when (feature.feasibility) {
                Feasibility.READY -> R.color.status_ready
                Feasibility.NEEDS_PROBE -> R.color.status_probe
                Feasibility.NOT_APPLICABLE -> R.color.status_disabled
                Feasibility.NO_INJECT -> R.color.status_no_inject
                Feasibility.MODULE_ONLY -> R.color.status_module_only
            }
            status.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(context, statusColor))

            switch.setOnCheckedChangeListener(null)
            switch.isChecked = com.artk.tool.core.ModulePrefs.isEnabled(context, feature.id)
            switch.isEnabled = feature.feasibility != Feasibility.NOT_APPLICABLE
            switch.alpha = if (feature.feasibility == Feasibility.NOT_APPLICABLE) 0.4f else 1f
            switch.setOnCheckedChangeListener { _, checked -> onToggle(feature, checked) }

            card.setOnClickListener { switch.toggle() }
            card.setOnLongClickListener {
                onLongPress(feature)
                true
            }
        }
    }

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ITEM = 1
    }
}
