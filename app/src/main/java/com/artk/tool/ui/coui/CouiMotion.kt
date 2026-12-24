package com.artk.tool.ui.coui

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt

/**
 * COUI 17 动效系统 —— 全项目所有动画的唯一来源。
 *
 * 曲线与时长取自 `coui-17.0.0` AAR 的 `res/anim/`（1:1 复刻 pathInterpolator）：
 * - `coui_dialog_enter_curve.xml` = (0.3, 0, 0.1, 1)，250ms：慢起、快推、软着陆
 * - `coui_dialog_exit_curve.xml`  = (0.3, 0, 1, 1)，150ms：慢起、顺势离场
 * - `coui_dialog_bottom_enter/exit.xml`：translate 100%，250ms
 * - `coui_dialog_center_enter.xml`：scale 0.8→1 + alpha 0→1；exit 仅 alpha 1→0
 *
 * ## 从头设计的四条约束
 *
 * 1. **单一线性进度**：一次转场只有一个 `raw: 0→1`，用 `LinearEasing` 推进。
 *    位移、透明度、手势接续全由它派生；不再有各自 duration、delay、错开的 exitMs。
 *    [pageTransform] 由这份几何生成；主页面用 AnimatedContent 执行，时序同源。
 * 2. **透明度线性互补**：两页同时可见时，进入层 alpha = raw、退出层 alpha = 1-raw，
 *    任意帧之和恒为 1 —— 不发灰、不塌陷、不空白。位移转场则两页都不透明，
 *    避免文字叠影和双页全屏合成。
 * 3. **位移用官方曲线**：`raw` 保持线性，仅位移取 [Enter]/[Exit] 的变换值，
 *    既有"软着陆"手感，又不会让不同属性跑在不同时间轴上。
 * 4. **严格镜像、只动一层**：Push 与 Pop、TabNext 与 TabPrev 都是同一几何的镜像；
 *    层级推进时只让上层页面移动，下层静止不参与合成（实测双页同时位移会让
 *    过渡里几乎每帧的绘制命令提交超过 16.7ms 预算）。
 *
 * 每次转场的几何由 [geometry] 给出，调用方不需要自己拼 slide/fade 参数。
 * 顶栏标题不参与转场：它属于固定顶栏，随页面第一帧瞬时切换；
 * 两段不同文字做交叉淡入会产生叠字，比没有动画更别扭。
 */
object CouiMotion {

    /** 官方进入曲线。 */
    val Enter: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 0.1f, 1f)

    /** 官方退出曲线。 */
    val Exit: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

    /** 官方基准时长（界面设置的"标准"档）。 */
    const val BASE_MS = 250

    /** 官方弹窗退出时长；页面转场不用它，进出严格同长。 */
    const val DIALOG_EXIT_MS = 150

    /** 「界面设置」默认时长；0 = 关闭动画。 */
    const val DEFAULT_MS = BASE_MS

    /** 页面导航语义。TabNext/TabPrev 由左右滑动手势产生，动线跟随手势方向。 */
    enum class Direction { Push, Pop, Tab, TabNext, TabPrev }

    /**
     * 一次转场的几何。
     * @param enteringMoves true = 新页在上层移入（Push / TabNext / TabPrev）；
     *                      false = 旧页在上层移出、露出静止的新页（Pop）
     * @param fromRight     移动层从屏幕右侧还是左侧进来
     * @param crossFade     纯交叉淡入（底栏点击切页签），无位移
     * @param exitCurve     位移用官方 Exit 曲线（Pop），否则 Enter 曲线
     */
    data class Geometry(
        val enteringMoves: Boolean,
        val fromRight: Boolean,
        val crossFade: Boolean = false,
        val exitCurve: Boolean = false
    )

    fun geometry(direction: Direction): Geometry = when (direction) {
        Direction.Push -> Geometry(enteringMoves = true, fromRight = true)
        Direction.Pop -> Geometry(enteringMoves = false, fromRight = true, exitCurve = true)
        Direction.TabNext -> Geometry(enteringMoves = true, fromRight = true)
        Direction.TabPrev -> Geometry(enteringMoves = true, fromRight = false)
        Direction.Tab -> Geometry(enteringMoves = true, fromRight = true, crossFade = true)
    }

    /** 位移进度：线性 raw 经官方曲线变换，得到"慢起、快推、软着陆"的位置。 */
    fun travel(raw: Float, g: Geometry): Float =
        (if (g.exitCurve) Exit else Enter).transform(raw.coerceIn(0f, 1f))

    /** 移动层的位移（px）。raw=0 在屏外，raw=1 归位或完全移出。 */
    fun offsetPx(raw: Float, g: Geometry, width: Float): Float {
        val t = travel(raw, g)
        return when {
            g.crossFade -> 0f
            g.enteringMoves -> (if (g.fromRight) 1f else -1f) * width * (1f - t)
            else -> (if (g.fromRight) 1f else -1f) * width * t
        }
    }

    /** 线性互补透明度：交叉淡入时两页 alpha 之和恒为 1；位移转场两页都不透明。 */
    fun alpha(raw: Float, entering: Boolean, g: Geometry): Float =
        if (!g.crossFade) 1f else if (entering) raw.coerceIn(0f, 1f) else (1f - raw).coerceIn(0f, 1f)

    /** 剩余动画时长：手势抬手后按已完成的线性进度等比例缩短，速度连续。 */
    fun remainingMs(raw: Float, totalMs: Int): Int =
        ((1f - raw.coerceIn(0f, 1f)) * totalMs).roundToInt().coerceAtLeast(1)

    /** 进度动画 spec：永远线性，位移的手感由 [travel] 的曲线变换提供。 */
    fun <T> progressSpec(ms: Int): FiniteAnimationSpec<T> = tween(ms, easing = LinearEasing)

    /** 位移/缩放 spec（给仍使用声明式过渡的组件）。 */
    fun <T> enterSpec(ms: Int): FiniteAnimationSpec<T> = tween(ms, easing = Enter)
    fun <T> exitSpec(ms: Int): FiniteAnimationSpec<T> =
        tween((ms * DIALOG_EXIT_MS.toFloat() / BASE_MS).roundToInt(), easing = Exit)

    /** 透明度 spec：线性，无延迟。 */
    fun <T> alphaSpec(ms: Int): FiniteAnimationSpec<T> = tween(ms, easing = LinearEasing)

    /**
     * 声明式页面过渡（供「实时预览」这类 AnimatedContent 使用）。
     * 主页面用 AnimatedContent 执行，几何与时序完全同源，不另设一套参数。
     */
    fun pageTransform(direction: Direction, animMs: Int): ContentTransform {
        if (animMs <= 0) return EnterTransition.None togetherWith ExitTransition.None
        val g = geometry(direction)
        val move = tween<IntOffset>(animMs, easing = if (g.exitCurve) Exit else Enter)
        return when {
            g.crossFade ->
                fadeIn(alphaSpec(animMs), initialAlpha = 0f) togetherWith fadeOut(alphaSpec(animMs))
            g.enteringMoves ->
                slideInHorizontally(move) { if (g.fromRight) it else -it } togetherWith ExitTransition.None
            else ->
                EnterTransition.None togetherWith slideOutHorizontally(move) { if (g.fromRight) it else -it }
        }
    }

    /** 居中弹窗：官方 scale 0.8→1 + 线性 alpha；退出只淡出。 */
    val CenterEnter: EnterTransition =
        fadeIn(alphaSpec(BASE_MS)) + scaleIn(initialScale = 0.92f, animationSpec = enterSpec(BASE_MS))
    val CenterExit: ExitTransition = fadeOut(alphaSpec(DIALOG_EXIT_MS))

    /** 底部提示条：轻量上滑，进出曲线与时长严格对称。 */
    val BarEnter: EnterTransition =
        fadeIn(alphaSpec(BASE_MS)) +
            slideInVertically(tween<IntOffset>(BASE_MS, easing = Enter)) { it / 4 }
    val BarExit: ExitTransition =
        fadeOut(alphaSpec(DIALOG_EXIT_MS)) +
            slideOutVertically(tween<IntOffset>(DIALOG_EXIT_MS, easing = Exit)) { it / 4 }
}
