package com.artk.tool.hook.systemui

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import android.text.TextPaint
import android.util.Log
import android.view.View
import kotlin.math.abs

/**
 * 在垂直进度条上绘制百分比文字，位置跟随真实填充边界。
 *
 * 抄自 LuckyTool 1.3.5_beta 的 `EnableControlCenterProgressPercentDisplay` /
 * `VolumeBarPercentKt.drawVolumeBarPercent`，但把「固定画在 1/4 高度」改为
 * 从 `COUIVerticalSeekBar.mProgressRect`（父类 public final 字段，填充矩形）读出
 * 填充与未填充的交界 y，文字贴着该交界、位于填充的上方（未填充一侧），
 * 因此 26% / 45% / 80% 的文字会出现在各自对应的高度。
 *
 * `mProgressRect` 由 `COUIVerticalSeekBar.draw` 每次按当前动画/变形值更新，
 * 比 progress*height/max 更准（拖动中的弹簧动画也能跟随）。
 */
internal object PercentTextDrawer {

    private const val TAG = "ArtkTool"

    /** 诊断日志节流：同一条 bar 的百分比/边界没变就不重复打。 */
    private val lastLog = HashMap<String, String>()

    /**
     * @param rect  整条轨道（mBackgroundRect），为空时退回 View 边界
     * @param fill  填充矩形（mProgressRect），为空时按 progress 比例估算交界
     * @param min   ProgressBar.getMin()，避免进度不从 0 开始时算错
     * @param tag   用于区分控制中心 / 音量面板的日志
     */
    fun draw(
        view: View,
        canvas: Canvas,
        progress: Int,
        max: Int,
        min: Int = 0,
        rect: Rect? = null,
        fill: Rect? = null,
        color: Int = Color.WHITE,
        tag: String = "percent"
    ) {
        if (max <= min || view.width <= 0 || view.height <= 0) return
        val density = view.resources.displayMetrics.density
        val paint = TextPaint().apply {
            isAntiAlias = true
            this.color = color
            textSize = 12f * density
            textAlign = Paint.Align.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }
        val span = (max - min).toFloat()
        val ratio = ((progress - min) / span).coerceIn(0f, 1f)
        val percent = ((progress - min) * 100f / span + 0.5f).toInt()

        val centerX: Float
        val trackTop: Float
        val trackBottom: Float
        if (rect != null && !rect.isEmpty()) {
            centerX = rect.exactCenterX()
            trackTop = rect.top.toFloat()
            trackBottom = rect.bottom.toFloat()
        } else {
            centerX = view.width / 2.0f
            trackTop = 0f
            trackBottom = view.height.toFloat()
        }
        val trackHeight = trackBottom - trackTop
        if (trackHeight <= 0f) return

        val tol = 2f * density
        val f = fill ?: Rect()
        val fillUsable = !f.isEmpty()
        // 填充贴上边界 = 自上而下填充；填充贴下边界 = 自下而上填充。
        val fromTop = fillUsable && abs(f.top - trackTop) <= tol && abs(f.bottom - trackBottom) > tol
        val fromBottom = fillUsable && abs(f.bottom - trackBottom) <= tol && abs(f.top - trackTop) > tol
        // 填充与未填充的交界 y；没有 fill 时按比例估算（常规自下而上）。
        val edge = when {
            fillUsable -> if (fromTop) f.bottom.toFloat() else f.top.toFloat()
            else -> trackBottom - trackHeight * ratio
        }.coerceIn(trackTop, trackBottom)

        val metrics = paint.fontMetrics
        val gap = 3f * density
        // 文字放在交界的「未填充」一侧：自下而上填充时即填充上方。
        val rawBaseline = if (fromTop) edge + gap - metrics.ascent else edge - gap - metrics.descent
        val minBaseline = trackTop - metrics.ascent
        val maxBaseline = trackBottom - metrics.descent - density
        val baseline = rawBaseline.coerceIn(minBaseline, maxOf(maxBaseline, minBaseline))

        // 纯白色文字，不加阴影/描边（用户明确要求）。
        runCatching { canvas.drawText("$percent%", centerX, baseline, paint) }

        // 仅在百分比变化时打一条日志，动画期间不刷屏。
        val key = "$percent/$fromTop/$fromBottom"
        if (lastLog[tag] != key) {
            lastLog[tag] = key
            Log.i(TAG, "$tag 位置跟随: $percent% track=$rect fill=$fill edge=${edge.toInt()} " +
                "baseline=${baseline.toInt()} fromTop=$fromTop fromBottom=$fromBottom")
        }
    }
}
