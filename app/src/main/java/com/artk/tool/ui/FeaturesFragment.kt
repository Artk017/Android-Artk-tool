package com.artk.tool.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Feasibility
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.Section
import com.google.android.material.materialswitch.MaterialSwitch

/**
 * 功能页：分类列表，每行一个分类（彩色图标 + 标题 + 包含功能摘要 + 箭头）。
 */
class FeaturesFragment : Fragment(R.layout.fragment_features) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerCategories)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = CategoryAdapter(FeatureCatalog.sections) { section ->
            startActivity(
                Intent(requireContext(), CategoryActivity::class.java)
                    .putExtra(CategoryActivity.EXTRA_SECTION_TITLE, section.title)
            )
        }

        view.findViewById<TextView>(R.id.tvCategoryFooter).text = getString(
            R.string.features_footer_fmt,
            FeatureCatalog.totalCount(),
            FeatureCatalog.sections.size,
            FeatureCatalog.readyCount()
        )
    }

    private class CategoryAdapter(
        private val sections: List<Section>,
        private val onClick: (Section) -> Unit
    ) : RecyclerView.Adapter<CategoryAdapter.Holder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_category, parent, false)
            return Holder(view)
        }

        override fun getItemCount(): Int = sections.size

        override fun onBindViewHolder(holder: Holder, position: Int) {
            holder.bind(sections[position], position == sections.lastIndex)
        }

        inner class Holder(view: View) : RecyclerView.ViewHolder(view) {
            private val icon: ImageView = view.findViewById(R.id.ivCategoryIcon)
            private val title: TextView = view.findViewById(R.id.tvCategoryTitle)
            private val desc: TextView = view.findViewById(R.id.tvCategoryDesc)
            private val divider: View = view.findViewById(R.id.dividerCategory)

            fun bind(section: Section, isLast: Boolean) {
                val context = itemView.context
                // 图标自带配色（彩色圆角方块 + 白色字形），不要整体染色
                icon.setImageResource(section.iconRes)
                title.text = section.title
                desc.text = buildSummary(section)
                divider.visibility = if (isLast) View.GONE else View.VISIBLE
                itemView.setOnClickListener { onClick(section) }
            }

            private fun buildSummary(section: Section): String {
                val titles = section.features.joinToString(" · ") { it.title }
                val ready = section.features.count { it.feasibility == Feasibility.READY }
                val probe = section.features.count { it.feasibility == Feasibility.NEEDS_PROBE }
                val suffix = buildString {
                    append("${section.features.size} 项")
                    if (ready > 0) append(" · 可写 $ready")
                    if (probe > 0) append(" · 待取证 $probe")
                }
                return "$titles\n$suffix"
            }
        }
    }
}
