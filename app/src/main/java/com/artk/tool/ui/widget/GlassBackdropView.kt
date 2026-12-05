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
 * 液态玻璃的「背景采样 + 光学处理」层。
 *
 * 实现照搬 KernelSU v3.3.1 的 `LiquidGlassLens`（反编译自 `_ref/KernelSU_v3.3.1_32680-release.apk`，
 * 类名经 R8 混淆为 or1/nr1，shader 原文保留）：
 *
 *  - 用圆角矩形 SDF 区分「内部」与「边缘折射带」：内部直接采样不变形，
 *    只有离边缘 [refractionHeight] 以内才做位移，位移量按 `circleMap` 曲线从边缘向内的 0 收敛；
 *  - 位移方向 = 圆角矩形的梯度（法线）+ [depthEffect] × 向心方向，所以边缘像凸透镜一样把背景"卷"进来；
 *  - 色散：沿位移方向按红橙黄绿青蓝紫 7 次采样再合成，边缘出现真实的彩色分解。
 *
 * 模糊用 `Shader.TileMode.DECAL`（KernelSU 的 BlurEffect 也是 Decal），**不是 CLAMP**：
 * CLAMP 会在 View 边界把边缘像素横向拉伸，在 56dp 高的胶囊上下各压出一条假横线。
 *
 * 纯 AGSL 实现（API 33+），低版本/编译失败自动退化为纯模糊。
 */
class GlassBackdropView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    /** 被采样的背景视图（通常是 Activity 的内容容器） */
    var source: View? = null
        set(value) {
            field = value
            invalidate()
        }

    /** 背景高斯模糊半径（dp） */
    var blurRadiusDp: Float = 24f
        set(value) {
            field = value
            rebuildEffect()
        }

    /** 边缘折射带宽度（dp）：离边缘多深开始弯折 */
    var refractionHeightDp: Float = 9f
        set(value) {
            field = value
            rebuildEffect()
        }

    /** 边缘折射强度（dp）：越靠边位移越大 */
    var refractionAmountDp: Float = 7f
        set(value) {
            field = value
            rebuildEffect()
        }

    /** 色散强度（0 关闭；0.3~1.0 日常；白色背景上看不出，彩色内容上才有彩虹边） */
    var dispersion: Float = 0.7f
        set(value) {
            field = value
            rebuildEffect()
        }

    /** 是否叠加向心方向的位移（1=更"凸透镜"，0=只有法线方向） */
    var depthEffect: Boolean = true
        set(value) {
            field = value
            rebuildEffect()
        }

    /** 胶囊圆角半径（px），必须与 Compose 侧的形状一致，否则折射带位置会错 */
    var cornerRadiusPx: Float = 0f
        set(value) {
            field = value
            rebuildEffect()
        }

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
        rebuildEffect()
    }

    private fun rebuildEffect() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
        val density = resources.displayMetrics.density
        val blurPx = (blurRadiusDp * density).coerceAtLeast(0.01f)
        // Decal：边界外按透明处理，不会把边缘像素拉伸成一条横带
        val blur = RenderEffect.createBlurEffect(
            blurPx, blurPx, Shader.TileMode.DECAL
        )

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU || width <= 0 || height <= 0) {
            setRenderEffect(blur)
            return
        }

        val refract = runCatching {
            val r = cornerRadiusPx.coerceAtMost(minOf(width, height) / 2f)
            val shader = RuntimeShader(REFRACT_AGSL).apply {
                setFloatUniform("size", width.toFloat(), height.toFloat())
                setFloatUniform("offset", 0f, 0f)
                setFloatUniform("cornerRadii", r, r, r, r)
                setFloatUniform("refractionHeight", refractionHeightDp * density)
                // KernelSU 传的是负值：位移方向朝外，视觉上背景被"吸"向边缘
                setFloatUniform("refractionAmount", -refractionAmountDp * density)
                setFloatUniform("depthEffect", if (depthEffect) 1f else 0f)
                setFloatUniform("chromaticAberration", dispersion)
            }
            // inner 先执行：先模糊，再对模糊结果做折射（反过来会把折射细节糊掉）
            val chain = RenderEffect.createChainEffect(
                RenderEffect.createRuntimeShaderEffect(shader, "content"),
                blur
            )
            chain
        }.onFailure {
            android.util.Log.e("ArtkGlass", "折射 shader 失败: ${it.javaClass.simpleName}: ${it.message}")
        }.getOrNull()

        setRenderEffect(refract ?: blur)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        rebuildEffect()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) post(ticker)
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
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())
        canvas.translate(
            (sourceLocation[0] - selfLocation[0]).toFloat(),
            (sourceLocation[1] - selfLocation[1]).toFloat()
        )
        // 只画一次：重复 draw 会破坏 Compose 绘制状态机，整页内容重影
        runCatching { src.draw(canvas) }
        canvas.restore()
    }

    private companion object {
        const val REFRESH_INTERVAL_MS = 120L

        /** 原文照搬 KernelSU 的 LiquidGlassLens / LiquidGlassLensDispersion 着色器 */
        const val REFRACT_AGSL = """
            uniform shader content;

            uniform float2 size;
            uniform float2 offset;
            uniform float4 cornerRadii;
            uniform float refractionHeight;
            uniform float refractionAmount;
            uniform float depthEffect;
            uniform float chromaticAberration;

            float radiusAt(float2 coord, float4 radii) {
                if (coord.x >= 0.0) {
                    if (coord.y <= 0.0) return radii.y;
                    else return radii.z;
                } else {
                    if (coord.y <= 0.0) return radii.x;
                    else return radii.w;
                }
            }

            float sdRoundedRect(float2 coord, float2 halfSize, float radius) {
                float2 cornerCoord = abs(coord) - (halfSize - float2(radius));
                float outside = length(max(cornerCoord, 0.0)) - radius;
                float inside = min(max(cornerCoord.x, cornerCoord.y), 0.0);
                return outside + inside;
            }

            float2 gradSdRoundedRect(float2 coord, float2 halfSize, float radius) {
                float2 cornerCoord = abs(coord) - (halfSize - float2(radius));
                if (cornerCoord.x >= 0.0 || cornerCoord.y >= 0.0) {
                    return sign(coord) * normalize(max(cornerCoord, 0.0));
                } else {
                    float gradX = step(cornerCoord.y, cornerCoord.x);
                    return sign(coord) * float2(gradX, 1.0 - gradX);
                }
            }

            float circleMap(float x) {
                return 1.0 - sqrt(1.0 - x * x);
            }

            half4 main(float2 coord) {
                float2 halfSize = size * 0.5;
                float2 centeredCoord = (coord + offset) - halfSize;
                float radius = radiusAt(centeredCoord, cornerRadii);

                float sd = sdRoundedRect(centeredCoord, halfSize, radius);
                if (-sd >= refractionHeight) {
                    return content.eval(coord);
                }
                sd = min(sd, 0.0);

                float d = circleMap(1.0 - -sd / refractionHeight) * refractionAmount;
                float gradRadius = min(radius * 1.5, min(halfSize.x, halfSize.y));
                float2 grad = normalize(gradSdRoundedRect(centeredCoord, halfSize, gradRadius) + depthEffect * normalize(centeredCoord));

                float2 refractedCoord = coord + d * grad;
                float dispersionIntensity = chromaticAberration * ((centeredCoord.x * centeredCoord.y) / (halfSize.x * halfSize.y));
                float2 dispersedCoord = d * grad * dispersionIntensity;

                half4 color = half4(0.0);

                half4 red = content.eval(refractedCoord + dispersedCoord);
                color.r += red.r / 3.5;
                color.a += red.a / 7.0;

                half4 orange = content.eval(refractedCoord + dispersedCoord * (2.0 / 3.0));
                color.r += orange.r / 3.5;
                color.g += orange.g / 7.0;
                color.a += orange.a / 7.0;

                half4 yellow = content.eval(refractedCoord + dispersedCoord * (1.0 / 3.0));
                color.r += yellow.r / 3.5;
                color.g += yellow.g / 3.5;
                color.a += yellow.a / 7.0;

                half4 green = content.eval(refractedCoord);
                color.g += green.g / 3.5;
                color.a += green.a / 7.0;

                half4 cyan = content.eval(refractedCoord - dispersedCoord * (1.0 / 3.0));
                color.g += cyan.g / 3.5;
                color.b += cyan.b / 3.0;
                color.a += cyan.a / 7.0;

                half4 blue = content.eval(refractedCoord - dispersedCoord * (2.0 / 3.0));
                color.b += blue.b / 3.0;
                color.a += blue.a / 7.0;

                half4 purple = content.eval(refractedCoord - dispersedCoord);
                color.r += purple.r / 7.0;
                color.b += purple.b / 3.0;
                color.a += purple.a / 7.0;

                return color;
            }
        """
    }
}
