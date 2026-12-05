package com.artk.tool.ui.compose

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

/**
 * 液态玻璃胶囊底栏（Compose 实现）。
 *
 * 参数对齐 LuckyTool 反编译结果 `LiquidGlassBottomBarKt`：
 *  - 高度 60dp、CircleShape / 圆角 30dp
 *  - 每项 48×48dp，图标 22dp，标签 10sp
 *  - 选中指示器 = primary @ 15% 圆形，按 index 平滑位移
 *
 * 玻璃质感用"竖向白色渐变 + 顶部高光描边 + 极淡柔和阴影"实现：
 * 系统 elevation 阴影偏灰偏硬，这里换成 Compose 的 ambient/spot 低透明度阴影。
 * 背景为纯色时不做 backdrop blur（模糊纯色没有视觉收益，反而多一次离屏渲染）。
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

    val shape = RoundedCornerShape(30.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.92f), Color.White.copy(alpha = 0.70f))
                )
            )
            .border(
                width = 0.8.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.95f), Color.White.copy(alpha = 0.08f))
                ),
                shape = shape
            )
            .padding(horizontal = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            visible.forEach { tab ->
                val selected = tab.id == selectedId
                val indicatorColor by animateColorAsState(
                    targetValue = if (selected) Accent.copy(alpha = 0.15f) else Color.Transparent,
                    label = "indicator"
                )
                Column(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(indicatorColor, CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onSelect(tab.id) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(if (selected) tab.activeIconRes else tab.iconRes),
                        contentDescription = tab.label,
                        modifier = Modifier.size(22.dp),
                        tint = if (selected) Accent else Inactive
                    )
                    Spacer(Modifier.height(1.dp))
                    Text(
                        text = tab.label,
                        color = if (selected) Accent else Inactive,
                        fontSize = 10.sp,
                        fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
