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
 * 供「日志」页展示与复制，方便在实机上排查问题。
 * 日志只保存在内存，不写文件，不泄露隐私。
 */
object AppLog {

    data class Entry(
        val time: String,
        val level: String,
        val tag: String,
        val message: String
    ) {
        fun format(): String = "$time [$level/$tag] $message"
    }

    private const val MAX_ENTRIES = 500
    private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private val entries = Collections.synchronizedList(mutableListOf<Entry>())

    fun d(tag: String, message: String) = add("D", tag, message)
    fun i(tag: String, message: String) = add("I", tag, message)
    fun w(tag: String, message: String) = add("W", tag, message)
    fun e(tag: String, message: String) = add("E", tag, message)

    private fun add(level: String, tag: String, message: String) {
        val entry = Entry(timeFormat.format(Date()), level, tag, message)
        synchronized(entries) {
            // 连续去重：同级别/来源/内容的日志只记一条（防止轮询类消息刷屏）
            if (entries.isNotEmpty()) {
                val last = entries[entries.size - 1]
                if (last.level == level && last.tag == tag && last.message == message) return
            }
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

    fun snapshot(): List<Entry> = synchronized(entries) { entries.toList() }

    fun text(): String =
        if (snapshot().isEmpty()) "（暂无日志）" else snapshot().joinToString("\n") { it.format() }

    fun clear() = synchronized(entries) { entries.clear() }
}
