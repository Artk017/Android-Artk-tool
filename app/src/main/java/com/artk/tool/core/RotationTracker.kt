package com.artk.tool.core

import android.content.Context
import android.provider.Settings
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 自动旋转异常追踪。
 *
 * 现象：运行「一键检测」后，`settings get system accelerometer_rotation` 从 0 变成 1。
 * 但检测页只是读探测结果，本身没有任何写设置的代码；最可能是检测过程中
 * 拉起的某个应用 / SystemUI 重启 / input keyevent 触发的。
 *
 * 这里在每个关键步骤**前后**采样并把时间线写进检测报告，用数据定位真凶，
 * 而不是靠猜。采样完全是只读的，不改变任何设置。
 */
object RotationTracker {

    data class Sample(
        val step: String,
        val value: Int,
        val atMillis: Long = System.currentTimeMillis()
    )

    private val samples = mutableListOf<Sample>()
    private val fmt = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

    /** 读取当前值；读不到返回 -1。使用 app 自己的 ContentResolver，只读。 */
    fun read(context: Context): Int = runCatching {
        Settings.System.getInt(
            context.applicationContext.contentResolver,
            Settings.System.ACCELEROMETER_ROTATION
        )
    }.getOrDefault(-1)

    /** 采样一个步骤。 */
    fun mark(context: Context, step: String): Int {
        val v = read(context)
        samples += Sample(step, v)
        android.util.Log.i("ArtkTool", "旋转采样 [$step] = $v")
        return v
    }

    fun start(context: Context) {
        samples.clear()
        mark(context, "开始")
    }

    /** 生成时间线文本；若中途发生变化，标注出来。 */
    fun report(): String {
        if (samples.isEmpty()) return "[自动旋转] 本次未采样\n"
        val sb = StringBuilder("[自动旋转追踪]\n")
        var prev: Int? = null
        samples.forEach { s ->
            val mark = if (prev != null && prev != s.value) "  ← 变化！" else ""
            sb.append("  ${fmt.format(Date(s.atMillis))} ${s.step}: $mark${s.value}\n")
            prev = s.value
        }
        val first = samples.first().value
        val last = samples.last().value
        if (first != last) {
            sb.append("  ⚠️ 检测期间自动旋转由 $first 变为 $last\n")
            // 找出第一次变化的步骤（只报一次）
            var before = first
            var reported = false
            for (s in samples) {
                if (!reported && s.value != before) {
                    sb.append("  → 首次变化发生在步骤「${s.step}」\n")
                    reported = true
                }
                before = s.value
            }
        } else {
            sb.append("  ✓ 检测期间未变化（始终 $first）\n")
        }
        return sb.toString()
    }

    fun lastValue(): Int = samples.lastOrNull()?.value ?: -1
}
