package com.artk.tool.ui.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.artk.tool.R

/**
 * Compose 侧主题色解析：从当前 Activity 主题读取 ?attr/artkXxx，
 * 与 XML 布局共用同一套配色，风格切换后 Compose 也会同步变化。
 */
data class ArtkColors(
    val accent: Color,
    val accentSoft: Color,
    val bg: Color,
    val card: Color,
    val text: Color,
    val text2: Color,
    val divider: Color,
    val navInactive: Color,
    val barCornerPercent: Int,
    val indicatorCornerPercent: Int,
    val barTopAlpha: Float,
    val barBottomAlpha: Float
)

@Composable
fun artkColors(): ArtkColors {
    val context = LocalContext.current
    fun resolve(attr: Int, fallback: Int): Color {
        val a = context.theme.obtainStyledAttributes(intArrayOf(attr))
        val res = try {
            Color(a.getColor(0, ContextCompat.getColor(context, fallback)))
        } finally {
            a.recycle()
        }
        return res
    }
    fun intAttr(attr: Int, fallback: Int): Int {
        val a = context.theme.obtainStyledAttributes(intArrayOf(attr))
        val v = try { a.getInt(0, fallback) } finally { a.recycle() }
        return v
    }
    fun floatAttr(attr: Int, fallback: Float): Float {
        val a = context.theme.obtainStyledAttributes(intArrayOf(attr))
        val v = try { a.getFloat(0, fallback) } finally { a.recycle() }
        return v
    }
    return ArtkColors(
        accent = resolve(R.attr.artkAccent, R.color.accent_blue),
        accentSoft = resolve(R.attr.artkAccentSoft, R.color.accent_blue_soft),
        bg = resolve(R.attr.artkBg, R.color.bg),
        card = resolve(R.attr.artkCard, R.color.card),
        text = resolve(R.attr.artkText, R.color.text_primary),
        text2 = resolve(R.attr.artkText2, R.color.text_secondary),
        divider = resolve(R.attr.artkDivider, R.color.divider),
        navInactive = resolve(R.attr.artkNavInactive, R.color.nav_inactive),
        barCornerPercent = intAttr(R.attr.artkBarCornerPercent, 50),
        indicatorCornerPercent = intAttr(R.attr.artkIndicatorCornerPercent, 32),
        barTopAlpha = floatAttr(R.attr.artkBarTopAlpha, 0.88f),
        barBottomAlpha = floatAttr(R.attr.artkBarBottomAlpha, 0.44f)
    )
}
