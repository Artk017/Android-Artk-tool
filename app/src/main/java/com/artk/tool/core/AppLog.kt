package com.artk.tool.core

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Collections
import java.util.Date
import java.util.Locale

/**
 * 应用内运行日志（内存环形缓冲，最多 500 条）。
 *
 * 记录 root 检测、LSPosed 读取、开关变化、重启命令等关键路径，
 * 供「日志」页按分类展示与复制，方便在实机上排查问题。
 * 日志只保存在内存，不写文件，不泄露隐私。
 */
object AppLog {

    /** 日志分类：与日志页筛选标签一一对应。 */
    enum class Category(val label: String) {
        ALL("全部"),
        ROOT("Root"),
        LSPOSED("LSPosed"),
        MODULE("模块"),
        UI("界面"),
        RESTART("重启"),
        OTHER("其他")
    }

    data class Entry(
        val time: String,
        val level: String,
        val category: Category,
        val tag: String,
        val message: String
    ) {
        fun format(): String = "$time [${category.label}/$level/$tag] $message"
    }

    private const val MAX_ENTRIES = 500
    private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private val entries = Collections.synchronizedList(mutableListOf<Entry>())

    // 兼容旧调用：按 tag 自动归类，保证既有埋点无需改动即可出现在正确分类下
    fun d(tag: String, message: String) = add("D", categoryFromTag(tag), tag, message)
    fun i(tag: String, message: String) = add("I", categoryFromTag(tag), tag, message)
    fun w(tag: String, message: String) = add("W", categoryFromTag(tag), tag, message)
    fun e(tag: String, message: String) = add("E", categoryFromTag(tag), tag, message)

    fun d(category: Category, tag: String, message: String) = add("D", category, tag, message)
    fun i(category: Category, tag: String, message: String) = add("I", category, tag, message)
    fun w(category: Category, tag: String, message: String) = add("W", category, tag, message)
    fun e(category: Category, tag: String, message: String) = add("E", category, tag, message)

    private fun add(level: String, category: Category, tag: String, message: String) {
        val entry = Entry(timeFormat.format(Date()), level, category, tag, message)
        synchronized(entries) {
            entries.add(entry)
            while (entries.size > MAX_ENTRIES) entries.removeAt(0)
        }
        when (level) {
            "E" -> Log.e(tag, message)
            "W" -> Log.w(tag, message)
            "D" -> Log.d(tag, message)
            else -> Log.i(tag, message)
        }
    }

    /** 按分类取快照，返回顺序为写入顺序（旧 → 新）。 */
    fun snapshot(category: Category = Category.ALL): List<Entry> = synchronized(entries) {
        if (category == Category.ALL) entries.toList()
        else entries.filter { it.category == category }
    }

    fun count(category: Category): Int = synchronized(entries) {
        if (category == Category.ALL) entries.size
        else entries.count { it.category == category }
    }

    /** 复制用纯文本，只包含当前分类。 */
    fun text(category: Category = Category.ALL): String {
        val list = snapshot(category)
        return if (list.isEmpty()) "（暂无日志）" else list.joinToString("\n") { it.format() }
    }

    fun clear() = synchronized(entries) { entries.clear() }

    private fun categoryFromTag(tag: String): Category = when {
        tag.contains("root", ignoreCase = true) -> Category.ROOT
        tag.contains("lsposed", ignoreCase = true) -> Category.LSPOSED
        tag.contains("restart", ignoreCase = true) -> Category.RESTART
        tag.contains("ui", ignoreCase = true) -> Category.UI
        else -> Category.OTHER
    }
}
