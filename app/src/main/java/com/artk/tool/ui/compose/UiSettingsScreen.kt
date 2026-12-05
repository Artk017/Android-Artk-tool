package com.artk.tool.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import com.artk.tool.R


/**
 * 界面设置页（Compose）。
 *
 * 布局思路：把空间集中给"实时预览"，参数区做成一张紧凑的分组卡（三项共用一张卡、内部分隔线），
 * 避免旧版"一项一张大卡"导致的大量空白。顶栏右侧放「重置」，不额外占一行。
 */
@Composable
fun UiSettingsScreen(
    tabs: List<BottomTab>,
    barCornerPercent: Int,
    indicatorCornerPercent: Int,
    barScalePercent: Int,
    onBarCornerChange: (Int) -> Unit,
    onIndicatorCornerChange: (Int) -> Unit,
    onScaleChange: (Int) -> Unit,
    themeColor: Int,
    themeColorLabels: Array<String>,
    onThemeColorChange: (Int) -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    val colors = artkColors()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bg)
            .systemBarsPadding()
    ) {
        // 顶栏
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleIconButton(iconRes = R.drawable.ic_back, label = "返回", onClick = onBack)

            Text(
                text = "界面设置",
                color = colors.text,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 14.dp)
            )

            Text(
                text = "重置",
                color = colors.accent,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(colors.accent.copy(alpha = 0.10f))
                    .padding(horizontal = 14.dp, vertical = 7.dp)
                    .clickableNoRipple(onReset)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp)
        ) {
            // 主题颜色：跟随系统 / 浅色 / 深色
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(colors.card)
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Text(
                    text = "主题颜色",
                    color = colors.text,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    themeColorLabels.forEachIndexed { index, label ->
                        val selected = index == themeColor
                        Text(
                            text = label,
                            color = if (selected) colors.card else colors.text2,
                            fontSize = 13.sp,
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (selected) colors.accent else colors.bg)
                                .clickableNoRipple { onThemeColorChange(index) }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            PreviewCard(
                tabs = tabs,
                barCornerPercent = barCornerPercent,
                indicatorCornerPercent = indicatorCornerPercent,
                barScalePercent = barScalePercent,
                modifier = Modifier.weight(1f)
            )

            Spacer(Modifier.height(14.dp))

            // 参数分组卡：三项共用，紧凑排布
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(colors.card)
            ) {
                SliderItem(
                    title = "底栏四角弧度",
                    valueText = "$barCornerPercent%",
                    value = barCornerPercent.toFloat(),
                    valueRange = 0f..50f,
                    steps = 0,
                    onValueChange = { onBarCornerChange(it.roundToInt()) }
                )
                HorizontalDivider()
                SliderItem(
                    title = "选中高光四角弧度",
                    valueText = "$indicatorCornerPercent%",
                    value = indicatorCornerPercent.toFloat(),
                    valueRange = 0f..50f,
                    steps = 0,
                    onValueChange = { onIndicatorCornerChange(it.roundToInt()) }
                )
                HorizontalDivider()
                SliderItem(
                    title = "底栏整体缩放",
                    valueText = "$barScalePercent%",
                    value = barScalePercent.toFloat(),
                    valueRange = 80f..120f,
                    steps = 0,
                    onValueChange = { onScaleChange(it.roundToInt()) }
                )
            }

        }
    }
}

@Composable
private fun PreviewCard(
    tabs: List<BottomTab>,
    barCornerPercent: Int,
    indicatorCornerPercent: Int,
    barScalePercent: Int,
    modifier: Modifier = Modifier
) {
    val colors = artkColors()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.card)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "实时预览",
                color = colors.text,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )

        }

        // 模拟页面底栏区域，占比更大，能真实反映缩放与圆角
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 12.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(colors.bg)
        ) {
            // 模拟页面内容：几条卡片占位，让预览不显得空
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .padding(top = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                repeat(4) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(colors.card.copy(alpha = 0.72f))
                    )
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 22.dp)
            ) {
                LiquidGlassBottomBar(
                    tabs = tabs,
                    granted = true,
                    selectedId = tabs.firstOrNull()?.id ?: 0,
                    indicatorCornerPercent = indicatorCornerPercent,
                    barCornerPercent = barCornerPercent,
                    barScale = barScalePercent / 100f,
                    onSelect = {}
                )
            }
        }
    }
}

@Composable
private fun SliderItem(
    title: String,
    valueText: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    onValueChange: (Float) -> Unit
) {
    val colors = artkColors()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                color = colors.text,
                fontSize = 15.sp,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = valueText,
                color = colors.accent,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .padding(top = 2.dp),
            colors = SliderDefaults.colors(
                thumbColor = colors.accent,
                activeTrackColor = colors.accent,
                inactiveTrackColor = colors.accent.copy(alpha = 0.16f),
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun HorizontalDivider() {
    val colors = artkColors()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)
            .height(1.dp)
            .background(colors.divider)
    )
}

@Composable
private fun CircleIconButton(iconRes: Int, label: String, onClick: () -> Unit) {
    val colors = artkColors()
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(colors.card)
            .clickableNoRipple(onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = label,
            modifier = Modifier.size(20.dp),
            tint = colors.text
        )
    }
}

/** 去掉水波纹，保持与其余页面一致的静态质感 */
@Composable
private fun Modifier.clickableNoRipple(onClick: () -> Unit): Modifier {
    val interaction = remember { MutableInteractionSource() }
    return clickable(interactionSource = interaction, indication = null, onClick = onClick)
}
