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
 * 填充与未填充的交界 y，文字贴着该交界、位于填充的上方（未填充一侧）。
 * `mProgressRect` 由 `COUIVerticalSeekBar.draw` 每帧按动画/变形值更新，
 * 比 progress*height/max 更准（拖动中的弹簧动画也能跟随）。
 *
 * 26.13.2 / SystemUI 17.99.02 实机量测后的三项修正：
 *  1. **安全带**：纯跟随会把低百分比文字送进宿主原生图标区（实测控制中心轨道
 *     248x552，图标在 [1208,1352]，即距顶 368~512），14% 时与图标重叠；
 *     高百分比文字又会被胶囊圆角（半径=轨道宽/2）裁掉。故把基线夹在
 *     「圆角以下、图标区以上」的区间内，其余区间仍跟随填充。
 *  2. **对比色**：被夹进浅色填充区时白字会看不见/像被覆盖，改深色文字。
 *  3. **字号自适应**：音量条缩小态轨道变细，固定 12dp 会溢出细条，
 *     按轨道宽度缩放，极窄时省略 `%`。
 */
internal object PercentTextDrawer {

    private const val TAG = "ArtkTool"

    /** 诊断日志节流：同一条 bar 的百分比/位置/样式没变就不重复打。 */
    private val lastLog = HashMap<String, String>()

    /** 落在浅色填充区时使用的深色文字，避免白字压白底。 */
    private val ON_FILL_COLOR = Color.argb(230, 26, 32, 46)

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
        val trackWidth = (rect?.width()?.toFloat() ?: view.width.toFloat()).coerceAtLeast(1f)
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

        val paint = TextPaint().apply {
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }
        val gap = 3f * density

        // 1. 字号按轨道宽度自适应：缩小态的细条放不下 12dp 的「81%」。
        val available = (trackWidth - 2 * gap).coerceAtLeast(1f)
        var label = "$percent%"
        paint.textSize = 12f * density
        var measured = paint.measureText(label)
        var size = if (measured > available) {
            (paint.textSize * available / measured).coerceAtLeast(6f * density)
        } else paint.textSize
        paint.textSize = size
        if (paint.measureText(label) > available) {
            // 极窄轨道：去掉百分号，仍放不下再缩一次字号
            label = "$percent"
            measured = paint.measureText(label)
            if (measured > available) {
                size = (size * available / measured).coerceAtLeast(6f * density)
                paint.textSize = size
            }
        }

        val metrics = paint.fontMetrics
        val textHeight = metrics.descent - metrics.ascent

        // 2. 安全带：上边界避开胶囊圆角，下边界避开宿主原生图标区。
        //    实测图标中心距轨道底约 0.45*宽、图标上沿距底约 0.74*宽；
        //    体积小的轨道用高度比例兜底，避免细条上区间被压没。
        val corner = trackWidth / 2f
        val topInset = minOf(corner * 0.5f, textHeight * 1.6f).coerceAtLeast(gap)
        val iconZone = maxOf(trackWidth * 0.78f, trackHeight * 0.34f)
        val iconTop = trackBottom - iconZone
        val minBaseline = trackTop + topInset - metrics.ascent
        val maxBaseline = iconTop - gap - metrics.descent
        // 文字放在交界的「未填充」一侧：自下而上填充时即填充上方。
        val rawBaseline = if (fromTop) edge + gap - metrics.ascent else edge - gap - metrics.descent
        val baseline = rawBaseline.coerceIn(minBaseline, maxOf(maxBaseline, minBaseline))

        // 3. 对比色：被夹进浅色填充区时用深色，未填充区仍用纯白（不加阴影/描边）。
        val centerY = baseline + (metrics.ascent + metrics.descent) / 2f
        val onFill = if (fromTop) centerY <= edge else centerY >= edge
        paint.color = if (onFill) ON_FILL_COLOR else color

        runCatching { canvas.drawText(label, centerX, baseline, paint) }

        // 仅在百分比/位置/样式变化时打一条日志，动画期间不刷屏。
        val key = "$percent/$label/${size.toInt()}/${baseline.toInt()}/$onFill"
        if (lastLog[tag] != key) {
            lastLog[tag] = key
            Log.i(TAG, "$tag 位置跟随: $percent% label=$label size=${size.toInt()} " +
                "track=$rect fill=$fill edge=${edge.toInt()} safe=[${minBaseline.toInt()}," +
                "${maxBaseline.toInt()}] baseline=${baseline.toInt()} onFill=$onFill " +
                "fromTop=$fromTop fromBottom=$fromBottom")
        }
    }
}
