package com.artk.tool.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.AppLog

/**
 * 日志列表：一行一条日志，RecyclerView 渲染，长列表滑动流畅。
 * [filterTag] 非空时只显示该来源的日志。
 */
class LogAdapter : RecyclerView.Adapter<LogAdapter.Holder>() {

    private val items = mutableListOf<AppLog.Entry>()

    fun submit(newItems: List<AppLog.Entry>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_log, parent, false)
        return Holder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.bind(items[position])
    }

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        private val level: TextView = view.findViewById(R.id.tvLevel)
        private val tag: TextView = view.findViewById(R.id.tvTag)
        private val time: TextView = view.findViewById(R.id.tvTime)
        private val message: TextView = view.findViewById(R.id.tvMessage)

        fun bind(entry: AppLog.Entry) {
            level.text = entry.level
            tag.text = entry.tag
            time.text = entry.time
            message.text = entry.message

            // 级别配色：错误红 / 警告橙 / 信息蓝 / 调试灰
            val color = when (entry.level) {
                "E" -> 0xFFD9534F.toInt()
                "W" -> 0xFFF0A030.toInt()
                "I" -> 0xFF2B7DE9.toInt()
                else -> 0xFF8A8A8E.toInt()
            }
            level.setTextColor(color)
        }
    }
}
