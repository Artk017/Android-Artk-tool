package com.artk.tool.ui.compose

import android.graphics.BlurMaskFilter
import android.graphics.Paint
import android.os.Build
import android.view.View
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.artk.tool.ui.widget.GlassBackdropView

/** 底栏一项。gated = true 表示未获得 root 时隐藏。 */
data class BottomTab(
    val id: Int,
    val label: String,
    val iconRes: Int,
    val activeIconRes: Int,
    val gated: Boolean
)

private val DefaultAccent = Color(0xFF2B7DE9)
private val DefaultInactive = Color(0xFF9A9AA0)

private val ItemSize = 44.dp
private val BarHeight = 56.dp
private val BarPad = 6.dp
private val BarCorner = 28.dp
private val IndicatorSize = 40.dp

/** 玻璃模糊半径（dp）。太薄看不出折射，太厚会糊成一片。 */
private const val BLUR_RADIUS_DP = 26f

/**
 * 液态玻璃胶囊底栏（Compose 自绘，纯图标）。
 *
 * 真正的玻璃质感由三层叠出来：
 *  1. [GlassBackdropView] 把页面内容采进胶囊并高斯模糊——这是「透光」的关键，
 *     没有它就只是一块磨砂白塑料；
 *  2. 低不透明度的竖向色调渐变，只负责给玻璃染色与压暗，不遮住背景；
 *  3. 顶部高光描边 + 内侧模糊暗边，模拟玻璃厚度与受光面。
 *
 * 选中高光（squircle）用同一套材质，但因为底下没有额外内容，走纯渐变玻璃即可。
 *
 * 性能：
 *  - 玻璃绘制走 [drawWithCache]，Path / Paint / 模糊遮罩只在尺寸变化时重建
 *  - 背景采样层 120ms 轮询刷新，不每帧重放整页 displaylist
 *  - 指示器位移与压缩都用 Compose 动画在同一帧内完成，不触发额外布局
 *
 * @param backdropSource 被采样的背景容器（通常是 Activity 的 content container）。
 *                       传 null（如设置页预览）时退回纯渐变玻璃。
 */
@Composable
fun LiquidGlassBottomBar(
    tabs: List<BottomTab>,
    granted: Boolean,
    selectedId: Int,
    indicatorCornerPercent: Int,
    barCornerPercent: Int,
    barScale: Float,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    backdropSource: View? = null
) {
    val colors = artkColors()
    val effectiveBarPercent = if (barCornerPercent == 50 && colors.barCornerPercent != 50)
        colors.barCornerPercent else barCornerPercent
    val effectiveIndicatorPercent = if (indicatorCornerPercent == 32 && colors.indicatorCornerPercent != 32)
        colors.indicatorCornerPercent else indicatorCornerPercent
    val visible = remember(tabs, granted) { tabs.filter { granted || !it.gated } }
    if (visible.isEmpty()) return

    val canBlur = backdropSource != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val isDark = colors.bg.luminance() < 0.5f

    val selectedIndex = visible.indexOfFirst { it.id == selectedId }.coerceAtLeast(0)
    val barCorner = BarHeight * (effectiveBarPercent.coerceIn(0, 50) / 100f)
    val barShape = RoundedCornerShape(barCorner)

    val indicatorX by animateDpAsState(
        targetValue = BarPad + ItemSize * selectedIndex + (ItemSize - IndicatorSize) / 2,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessLow),
        label = "indicatorX"
    )
    val settling by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(dampingRatio = 0.30f, stiffness = Spring.StiffnessMediumLow),
        label = "settling"
    )

    Box(
        modifier = modifier
            .scale(barScale)
            .height(BarHeight)
            .clip(barShape)
    ) {
        // 1) 背景采样 + 高斯模糊：玻璃下面是真的背景，不是一块白色
        if (canBlur) {
            AndroidView(
                factory = { ctx ->
                    GlassBackdropView(ctx).apply {
                        blurRadiusDp = BLUR_RADIUS_DP
                        source = backdropSource
                    }
                },
                update = { it.source = backdropSource },
                modifier = Modifier.matchParentSize()
            )
        }

        // 2) 玻璃染色：有真实模糊时压到很低的不透明度，让背景透出来
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    glassTintBrush(
                        tint = colors.accentSoft,
                        topAlpha = when {
                            canBlur && isDark -> 0.22f
                            canBlur -> 0.38f
                            else -> colors.barTopAlpha
                        },
                        bottomAlpha = when {
                            canBlur && isDark -> 0.06f
                            canBlur -> 0.13f
                            else -> colors.barBottomAlpha
                        }
                    )
                )
        )

        // 3) 顶部受光高光 + 内侧暗边（玻璃厚度）
        Box(
            modifier = Modifier
                .matchParentSize()
                .glassOverlay(
                    shape = barShape,
                    radius = barCorner,
                    innerShadeAlpha = if (canBlur) 0.16f else 0.10f,
                    borderAlpha = 1.0f
                )
        )

        // 4) 选中高光：同材质玻璃，方形带弧
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = indicatorX)
                .size(IndicatorSize)
                .scale(
                    scaleX = 1f + 0.12f * (1f - settling),
                    scaleY = 1f - 0.08f * (1f - settling)
                )
                .glassSurface(
                    shape = RoundedCornerShape(percent = effectiveIndicatorPercent.coerceIn(0, 50)),
                    radius = IndicatorSize * (effectiveIndicatorPercent / 100f),
                    topAlpha = colors.barTopAlpha,
                    bottomAlpha = colors.barBottomAlpha,
                    tint = colors.accent,
                    innerShadeAlpha = 0.14f,
                    borderAlpha = 1.0f
                )
        )

        Row(modifier = Modifier.align(Alignment.CenterStart).padding(horizontal = BarPad)) {
            visible.forEach { tab ->
                val selected = tab.id == selectedId
                val interaction = remember { MutableInteractionSource() }
                val pressed by interaction.collectIsPressedAsState()
                val pressScale by animateFloatAsState(
                    targetValue = if (pressed) 0.82f else 1f,
                    animationSpec = spring(dampingRatio = 0.32f, stiffness = Spring.StiffnessMediumLow),
                    label = "press"
                )
                val tint by animateColorAsState(
                    targetValue = if (selected) colors.accent else colors.navInactive,
                    label = "tint"
                )

                Box(
                    modifier = Modifier
                        .size(ItemSize)
                        .selectable(
                            selected = selected,
                            interactionSource = interaction,
                            indication = null
                        ) { onSelect(tab.id) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(if (selected) tab.activeIconRes else tab.iconRes),
                        contentDescription = tab.label,
                        modifier = Modifier.size(23.dp).scale(pressScale),
                        tint = tint
                    )
                }
            }
        }
    }
}

/** 玻璃染色用的竖向渐变：顶部偏白、底部收暗，alpha 很低以保留通透感 */
private fun glassTintBrush(tint: Color, topAlpha: Float, bottomAlpha: Float): Brush =
    Brush.verticalGradient(
        0f to blendWhite(tint, 0.72f).copy(alpha = topAlpha),
        0.42f to blendWhite(tint, 0.52f).copy(alpha = (topAlpha + bottomAlpha) / 2f),
        1f to tint.copy(alpha = bottomAlpha)
    )

/**
 * 玻璃完整材质（不透明背景 + 高光 + 内阴影），用于选中高光这类自带底色的块。
 */
private fun Modifier.glassSurface(
    shape: RoundedCornerShape,
    radius: Dp,
    topAlpha: Float,
    bottomAlpha: Float,
    tint: Color = Color.White,
    innerShadeAlpha: Float = 0.10f,
    borderAlpha: Float = 0.95f
): Modifier = this
    .clip(shape)
    .background(glassTintBrush(tint, topAlpha, bottomAlpha))
    .glassOverlay(shape, radius, innerShadeAlpha, borderAlpha)

/**
 * 只负责「顶部高光描边 + 内侧模糊暗边」，不带背景色。
 * 这样它可以叠在模糊层之上，不影响透光。
 * 用 drawWithCache 缓存 Paint / Path，绘制阶段零分配。
 */
private fun Modifier.glassOverlay(
    shape: RoundedCornerShape,
    radius: Dp,
    innerShadeAlpha: Float = 0.10f,
    borderAlpha: Float = 0.95f
): Modifier = this
    .border(
        width = 0.9.dp,
        brush = Brush.verticalGradient(
            0f to Color.White.copy(alpha = borderAlpha),
            0.45f to Color.White.copy(alpha = borderAlpha * 0.34f),
            1f to Color.White.copy(alpha = 0.05f)
        ),
        shape = shape
    )
    .drawWithCache {
        val radiusPx = radius.toPx().coerceAtMost(size.minDimension / 2f)
        val clipPath = Path().apply {
            addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(radiusPx)))
        }
        val inset = 1.2.dp.toPx()
        val stroke = 6.dp.toPx()
        val innerPath = Path().apply {
            addRoundRect(
                RoundRect(
                    inset,
                    inset,
                    size.width - inset,
                    size.height - inset,
                    CornerRadius((radiusPx - inset).coerceAtLeast(0f))
                )
            )
        }
        val paint = Paint().apply {
            isAntiAlias = true
            style = Paint.Style.STROKE
            strokeWidth = stroke
            color = Color.Black.copy(alpha = innerShadeAlpha).toArgb()
            maskFilter = BlurMaskFilter(stroke * 0.7f, BlurMaskFilter.Blur.NORMAL)
        }

        onDrawWithContent {
            drawContent()
            drawIntoCanvas { canvas ->
                canvas.save()
                canvas.clipPath(clipPath)
                canvas.nativeCanvas.drawPath(innerPath.asAndroidPath(), paint)
                canvas.restore()
            }
        }
    }

/** 与白色按比例混合，保留玻璃通透同时带入主题色调 */
private fun blendWhite(color: Color, whiteRatio: Float): Color = Color(
    red = color.red + (1f - color.red) * whiteRatio,
    green = color.green + (1f - color.green) * whiteRatio,
    blue = color.blue + (1f - color.blue) * whiteRatio,
    alpha = color.alpha
)
