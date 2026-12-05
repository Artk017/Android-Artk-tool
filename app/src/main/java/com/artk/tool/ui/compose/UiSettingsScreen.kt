package com.artk.tool.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlin.math.roundToInt
import com.artk.tool.R

/** 主题风格 → 代表色，顺序必须与 ThemePrefs.STYLES 一致。 */
private val STYLE_COLOR_RES = intArrayOf(
    R.color.accent_blue,
    R.color.accent_green,
    R.color.accent_orange,
    R.color.accent_purple,
    R.color.accent_rose,
    R.color.accent_graphite
)

/**
 * 界面设置页（Compose）。
 *
 * 布局：两段式分组——「外观」管主题颜色与主题风格，「底栏」管实时预览与三个尺寸参数。
 * 整页可滚动，预览卡固定高度，避免旧版用 weight 撑满时把参数区挤到底部、也没有多余空白。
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
    style: Int,
    styleLabels: Array<String>,
    onStyleChange: (Int) -> Unit,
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            SectionHeader("外观")
            GroupCard {
                ThemeColorPicker(themeColor, themeColorLabels, onThemeColorChange)
                HorizontalDivider()
                StylePicker(styleLabels, style, onStyleChange)
            }

            Spacer(Modifier.height(18.dp))

            SectionHeader("底栏")
            GroupCard {
                PreviewCard(
                    tabs = tabs,
                    barCornerPercent = barCornerPercent,
                    indicatorCornerPercent = indicatorCornerPercent,
                    barScalePercent = barScalePercent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                )
                HorizontalDivider()
                SliderItem(
                    title = "底栏四角弧度",
                    valueText = "$barCornerPercent%",
                    value = barCornerPercent.toFloat(),
                    valueRange = 0f..50f,
                    onValueChange = { onBarCornerChange(it.roundToInt()) }
                )
                HorizontalDivider()
                SliderItem(
                    title = "选中高光四角弧度",
                    valueText = "$indicatorCornerPercent%",
                    value = indicatorCornerPercent.toFloat(),
                    valueRange = 0f..50f,
                    onValueChange = { onIndicatorCornerChange(it.roundToInt()) }
                )
                HorizontalDivider()
                SliderItem(
                    title = "底栏整体缩放",
                    valueText = "$barScalePercent%",
                    value = barScalePercent.toFloat(),
                    valueRange = 80f..120f,
                    onValueChange = { onScaleChange(it.roundToInt()) }
                )
            }

            Text(
                text = "底栏参数实时生效；切换主题风格会重新加载界面",
                color = colors.text2,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.dp, bottom = 28.dp)
            )
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    val colors = artkColors()
    Text(
        text = text,
        color = colors.text2,
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 6.dp, bottom = 8.dp)
    )
}

@Composable
private fun GroupCard(content: @Composable ColumnScope.() -> Unit) {
    val colors = artkColors()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.card),
        content = content
    )
}

/** 主题颜色：跟随系统 / 浅色 / 深色 */
@Composable
private fun ThemeColorPicker(current: Int, labels: Array<String>, onSelect: (Int) -> Unit) {
    val colors = artkColors()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text("主题颜色", color = colors.text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            labels.forEachIndexed { index, label ->
                val selected = index == current
                Text(
                    text = label,
                    color = if (selected) colors.card else colors.text2,
                    fontSize = 13.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) colors.accent else colors.bg)
                        .clickableNoRipple { onSelect(index) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }
    }
}

/** 主题风格：6 套强调色，色点直观展示，两行三列 */
@Composable
private fun StylePicker(labels: Array<String>, current: Int, onSelect: (Int) -> Unit) {
    val colors = artkColors()
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text("主题风格", color = colors.text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(12.dp))
        labels.mapIndexed { index, label -> index to label }
            .chunked(3)
            .forEachIndexed { rowIndex, rowItems ->
                if (rowIndex > 0) Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rowItems.forEach { (index, label) ->
                        StyleDotItem(
                            label = label,
                            dotColor = Color(
                                ContextCompat.getColor(
                                    context,
                                    STYLE_COLOR_RES[index.coerceIn(0, STYLE_COLOR_RES.lastIndex)]
                                )
                            ),
                            selected = index == current,
                            modifier = Modifier.weight(1f),
                            onClick = { onSelect(index) }
                        )
                    }
                    // 补齐空位，保持每列等宽
                    repeat(3 - rowItems.size) { Spacer(Modifier.weight(1f)) }
                }
            }
    }
}

@Composable
private fun StyleDotItem(
    label: String,
    dotColor: Color,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val colors = artkColors()
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickableNoRipple(onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .border(2.dp, colors.accent, CircleShape)
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = label,
            color = if (selected) colors.accent else colors.text2,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal
        )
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
            .clip(RoundedCornerShape(20.dp))
            .background(colors.card)
            .padding(16.dp)
    ) {
        Text(
            text = "实时预览",
            color = colors.text,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium
        )

        // 模拟页面底栏区域，能真实反映缩放与圆角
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
                repeat(2) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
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
            steps = 0,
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
