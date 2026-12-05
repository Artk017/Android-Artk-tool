package com.artk.tool.ui.widget

import android.content.Context
import android.graphics.Canvas
import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.util.AttributeSet
import android.view.View
import androidx.annotation.RequiresApi

/**
 * 液态玻璃的「背景采样层」。
 *
 * Compose 没有 backdrop blur，这里用 View 层解决：在 [onDraw] 里把 [source]（页面内容容器）
 * 原样画进自己的画布，再对整个 View 应用 RenderEffect 高斯模糊——得到的就是
 * 「透过玻璃看到的背景」。上层再叠 Compose 的色调、顶部高光与内侧暗边，
 * 才像真正的液态玻璃，而不是一块磨砂白塑料。
 *
 * 只支持 Android 12+（RenderEffect）；低版本由调用方回退到纯渐变玻璃。
 *
 * 刷新策略：**120ms 轮询**而不是每帧 invalidate。每帧重放整页 displaylist 会明显掉帧，
 * 而模糊半径较大时背景变化本来就看不出差别，8fps 足够跟手。
 */
class GlassBackdropView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    /** 被采样的背景视图，通常是 Activity 的内容容器 */
    var source: View? = null
        set(value) {
            field = value
            invalidate()
        }

    /** 模糊半径（dp），越大玻璃越厚 */
    var blurRadiusDp: Float = 26f
        set(value) {
            field = value
            if (blurSupported) applyBlur()
        }

    /** RenderEffect 是否可用（Android 12+） */
    val blurSupported: Boolean get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    private val sourceLocation = IntArray(2)
    private val selfLocation = IntArray(2)

    private val ticker = object : Runnable {
        override fun run() {
            if (source != null) invalidate()
            postDelayed(this, REFRESH_INTERVAL_MS)
        }
    }

    init {
        setWillNotDraw(false)
        isClickable = false
        isFocusable = false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) applyBlur()
    }

    @RequiresApi(Build.VERSION_CODES.S)
    private fun applyBlur() {
        val px = (blurRadiusDp * resources.displayMetrics.density).coerceAtLeast(1f)
        setRenderEffect(RenderEffect.createBlurEffect(px, px, Shader.TileMode.CLAMP))
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (blurSupported) post(ticker)
    }

    override fun onDetachedFromWindow() {
        removeCallbacks(ticker)
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) {
        val src = source ?: return
        if (width <= 0 || height <= 0) return
        src.getLocationOnScreen(sourceLocation)
        getLocationOnScreen(selfLocation)
        canvas.save()
        // 先裁到自身区域，再把背景按屏幕坐标对齐画进来
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())
        canvas.translate(
            (sourceLocation[0] - selfLocation[0]).toFloat(),
            (sourceLocation[1] - selfLocation[1]).toFloat()
        )
        runCatching { src.draw(canvas) }
        canvas.restore()
    }

    private companion object {
        const val REFRESH_INTERVAL_MS = 120L
    }
}
