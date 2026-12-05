package com.artk.tool.ui.compose

import android.graphics.BlurMaskFilter
import android.graphics.Paint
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/** 底栏一项。gated = true 表示未获得 root 时隐藏。 */
data class BottomTab(
    val id: Int,
    val label: String,
    val iconRes: Int,
    val activeIconRes: Int,
    val gated: Boolean
)

private val Accent = Color(0xFF2B7DE9)
private val Inactive = Color(0xFF9A9AA0)

private val ItemSize = 44.dp
private val BarHeight = 56.dp
private val BarPad = 6.dp
private val BarCorner = 28.dp

/**
 * 液态玻璃胶囊底栏（Compose 自绘，只显示图标）。
 *
 * 玻璃三项构成：竖向半透明白渐变、顶部镜面高光描边、内侧模糊暗边（厚度感）。
 * 动效：
 *  - 指示器位移用 spring(dampingRatio≈0.45) → 到位轻微过冲（液态惯性）
 *  - 切换瞬间指示器横向拉伸再回落（被"甩"出去的液体感）
 *  - 按下图标 scale 0.82 → 弹簧回弹（果冻）
 * 宽度随可见项数自适应（不铺满）。
 */
@Composable
fun LiquidGlassBottomBar(
    tabs: List<BottomTab>,
    granted: Boolean,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val visible = remember(tabs, granted) { tabs.filter { granted || !it.gated } }
    if (visible.isEmpty()) return

    val selectedIndex = visible.indexOfFirst { it.id == selectedId }.coerceAtLeast(0)
    val shape = RoundedCornerShape(BarCorner)

    val indicatorX by animateDpAsState(
        targetValue = BarPad + ItemSize * selectedIndex,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessLow),
        label = "indicatorX"
    )
    // 0 → 1 的收束动画；用它驱动横向拉伸，切换时先撑开再回落
    val settling by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(dampingRatio = 0.30f, stiffness = Spring.StiffnessMediumLow),
        label = "settling"
    )

    Box(
        modifier = modifier
            .height(BarHeight)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    0f to Color.White.copy(alpha = 0.88f),
                    0.38f to Color.White.copy(alpha = 0.56f),
                    1f to Color.White.copy(alpha = 0.42f)
                )
            )
            .border(
                width = 0.9.dp,
                brush = Brush.verticalGradient(
                    0f to Color.White.copy(alpha = 0.98f),
                    0.5f to Color.White.copy(alpha = 0.34f),
                    1f to Color.White.copy(alpha = 0.05f)
                ),
                shape = shape
            )
            .glassInnerShade()
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = indicatorX + 4.dp, y = 4.dp)
                .size(width = ItemSize - 8.dp, height = ItemSize - 8.dp)
                .scale(scaleX = 1f + 0.14f * (1f - settling), scaleY = 1f - 0.10f * (1f - settling))
                .background(Accent.copy(alpha = 0.18f), CircleShape)
        )

        Row(modifier = Modifier.align(Alignment.CenterStart).padding(horizontal = BarPad)) {
            visible.forEach { tab ->
                val selected = tab.id == selectedId
                val interaction = remember { MutableInteractionSource() }
                val pressed by interaction.collectIsPressedAsState()
                val pressScale by animateFloatAsState(
                    targetValue = if (pressed) 0.80f else 1f,
                    animationSpec = spring(dampingRatio = 0.30f, stiffness = Spring.StiffnessMediumLow),
                    label = "press"
                )
                val tint by animateColorAsState(
                    targetValue = if (selected) Accent else Inactive,
                    label = "tint"
                )

                Box(
                    modifier = Modifier
                        .size(ItemSize)
                        .clip(CircleShape)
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

/**
 * 内侧暗边：在玻璃内沿画一圈带模糊的浅黑描边，营造玻璃厚度。
 */
private fun Modifier.glassInnerShade(): Modifier = drawWithContent {
    drawContent()
    drawIntoCanvas { canvas ->
        val inset = 1.2.dp.toPx()
        val stroke = 7.dp.toPx()
        val radius = CornerRadius(BarCorner.toPx())

        canvas.save()
        canvas.clipPath(
            Path().apply {
                addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(BarCorner.toPx())))
            }
        )
        val paint = Paint().apply {
            isAntiAlias = true
            style = Paint.Style.STROKE
            strokeWidth = stroke
            color = Color.Black.copy(alpha = 0.10f).toArgb()
            maskFilter = BlurMaskFilter(stroke * 0.75f, BlurMaskFilter.Blur.NORMAL)
        }
        canvas.nativeCanvas.drawPath(
            Path().apply {
                addRoundRect(
                    RoundRect(
                        inset,
                        inset,
                        size.width - inset,
                        size.height - inset,
                        radius
                    )
                )
            }.asAndroidPath(),
            paint
        )
        canvas.restore()
    }
}
