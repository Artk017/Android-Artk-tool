package com.artk.tool.ui

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.artk.tool.R
import com.artk.tool.core.AppLog

/** 日志列表：最新一条在最上方，避免新日志插入时用户正在阅读的位置跳动。 */
class LogAdapter : RecyclerView.Adapter<LogAdapter.LogViewHolder>() {

    private val items = mutableListOf<AppLog.Entry>()
    private val levelBackgrounds = mutableMapOf<String, GradientDrawable>()

    fun submit(list: List<AppLog.Entry>) {
        items.clear()
        items.addAll(list.asReversed())
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_log, parent, false)
        return LogViewHolder(view)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        val entry = items[position]
        holder.level.text = entry.level
        holder.level.background = levelBackground(holder.itemView.context, entry.level)
        holder.time.text = entry.time
        holder.category.text = entry.category.label
        holder.tag.text = entry.tag
        holder.message.text = entry.message
    }

    override fun getItemCount(): Int = items.size

    private fun levelBackground(context: Context, level: String): GradientDrawable =
        levelBackgrounds.getOrPut(level) {
            val color = when (level) {
                "E" -> R.color.log_error
                "W" -> R.color.log_warn
                "I" -> R.color.log_info
                else -> R.color.log_debug
            }
            GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 8f
                setColor(ContextCompat.getColor(context, color))
            }
        }

    class LogViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val level: TextView = view.findViewById(R.id.tvLogLevel)
        val time: TextView = view.findViewById(R.id.tvLogTime)
        val category: TextView = view.findViewById(R.id.tvLogCategory)
        val tag: TextView = view.findViewById(R.id.tvLogTag)
        val message: TextView = view.findViewById(R.id.tvLogMessage)
    }
}
