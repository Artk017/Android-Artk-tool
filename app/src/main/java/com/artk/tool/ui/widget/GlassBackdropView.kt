package com.artk.tool.ui.widget

import android.content.Context
import android.graphics.Canvas
import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.os.Build
import android.util.AttributeSet
import android.view.View
import androidx.annotation.RequiresApi

/**
 * 液态玻璃的「背景采样层」。
 *
 * Compose 没有 backdrop blur，这里用 View 层解决：在 [onDraw] 里把 [source]（页面内容容器）
 * 原样画进自己的画布，再对整个 View 应用 RenderEffect——得到的就是「透过玻璃看到的背景」。
 * 上层再叠 Compose 的色调、镜面高光与内暗晕，才像真正的液态玻璃。
 *
 * **边缘折射**：用 AGSL（RuntimeShader, API 33+）在 GPU 上把接近边缘的采样坐标向中心收缩，
 * 等效于玻璃边缘把背景放大——这是玻璃与磨砂塑料最本质的区别。
 * 不能靠在 onDraw 里画第二遍实现：重复 `source.draw()` 会破坏 Compose 的绘制状态机，
 * 页面会出现内容重影（实机已验证）。
 *
 * 低版本 / 着色器编译失败时回退为「纯模糊 + Compose 侧高光」，不影响可用性。
 *
 * 刷新策略：**120ms 轮询**而不是每帧 invalidate。每帧重放整页 displaylist 会明显掉帧，
 * 而模糊半径较大时背景变化本来就看不出差别。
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
            refreshEffect()
        }

    /** 边缘折射带宽度（dp）：这一圈里背景被放大，形成透镜感 */
    var edgeRefractionDp: Float = 10f
        set(value) {
            field = value
            refreshEffect()
        }

    /** 边缘放大倍数。太大会像错位，1.05~1.10 才像折射 */
    var edgeZoom: Float = 1.08f
        set(value) {
            field = value
            refreshEffect()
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
        refreshEffect()
    }

    private fun refreshEffect() {
        if (!blurSupported) return
        val px = (blurRadiusDp * resources.displayMetrics.density).coerceAtLeast(1f)
        val blur = RenderEffect.createBlurEffect(px, px, Shader.TileMode.CLAMP)
        // 没尺寸时算不出折射（需要 size uniform），先只上模糊，onSizeChanged 再补
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && width > 0 && height > 0) {
            val refract = runCatching {
                val shader = RuntimeShader(REFRACT_AGSL).apply {
                    setFloatUniform("size", width.toFloat(), height.toFloat())
                    setFloatUniform("edge", edgeRefractionDp * resources.displayMetrics.density)
                    setFloatUniform("zoom", edgeZoom)
                }
                // chain 的 inner 先执行：先折射变形，再整体模糊
                RenderEffect.createChainEffect(
                    blur, RenderEffect.createRuntimeShaderEffect(shader, "content")
                )
            }.getOrNull()
            if (refract != null) {
                setRenderEffect(refract)
                return
            }
        }
        setRenderEffect(blur)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        refreshEffect()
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
        // 只画一次：重复 draw 会让 Compose 的内容出现重影
        runCatching { src.draw(canvas) }
        canvas.restore()
    }

    private companion object {
        const val REFRESH_INTERVAL_MS = 120L

        /**
         * 边缘折射：靠近边缘时把采样坐标向中心收缩，等效于把背景放大。
         * edge 是折射带宽度（px），zoom 是边缘处的放大倍数。
         */
        const val REFRACT_AGSL = """
            uniform shader content;
            uniform float2 size;
            uniform float edge;
            uniform float zoom;

            half4 main(float2 coord) {
                float2 c = size * 0.5;
                float2 d = coord - c;
                float dist = min(size.x * 0.5 - abs(d.x), size.y * 0.5 - abs(d.y));
                float t = 1.0 - smoothstep(0.0, max(edge, 0.001), dist);
                float2 src = c + d / (1.0 + (zoom - 1.0) * t);
                return content.eval(src);
            }
        """
    }
}
