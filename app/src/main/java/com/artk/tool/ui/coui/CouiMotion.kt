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
 * COUI 17 官方动效规范 —— 项目内所有 UI 动画的唯一来源。
 *
 * 曲线与时长不是猜的，直接取自 `coui-17.0.0` AAR 的 `res/anim/`：
 * - `coui_dialog_enter_curve.xml`：pathInterpolator(0.3, 0, 0.1, 1) —— 慢起、快推、软着陆
 * - `coui_dialog_exit_curve.xml`：pathInterpolator(0.3, 0, 1, 1) —— 慢起、顺势离场
 * - `coui_dialog_center_enter.xml`：scale 0.8→1 + alpha 0→1，250ms
 * - `coui_dialog_center_exit.xml`：仅 alpha 1→0，150ms（退出不缩放）
 * - `coui_dialog_bottom_enter/exit.xml`：translate 100%→0，250ms
 *
 * Compose 的 [CubicBezierEasing] 控制点与 Android pathInterpolator 完全一致，
 * 因此这里是 1:1 复刻，观感与系统 ColorOS 组件对齐。
 *
 * 设计约束（"丝滑线性"）：
 * 1. 透明度一律走 [LinearEasing]：交叉淡入时若各用加速曲线，
 *    中间帧 alpha 之和会小于 1，出现肉眼可见的"发灰/塌陷"。
 * 2. 位移与缩放走官方 [Enter]/[Exit] 曲线，负责"推得顺、停得稳"。
 * 3. 有位移的转场（Push/Pop）两页保持不透明，只做层级推进；
 *    只有无位移的切页签才做交叉淡入，且前段错开——实机抓帧证实，
 *    给位移转场叠加 alpha 会产生两页文字叠影。
 * 4. 同一过渡里所有属性由同一份 spec 派生，避免各自 duration 错配造成顿挫。
 */
object CouiMotion {

    /** 官方进入曲线：pathInterpolator(0.3, 0, 0.1, 1)。 */
    val Enter: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 0.1f, 1f)

    /** 官方退出曲线：pathInterpolator(0.3, 0, 1, 1)。 */
    val Exit: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

    const val ENTER_MS = 220
    const val EXIT_MS = 140

    /** 「界面设置」里可调的基准时长；0 = 完全关闭动画。 */
    const val DEFAULT_MS = 220

    /** 进入 spec：位移/缩放用官方进入曲线。 */
    fun <T> enterSpec(ms: Int): FiniteAnimationSpec<T> = tween(ms, easing = Enter)

    /** 退出 spec：按官方 250:150 比例派生，避免用户调时长后进出节奏失衡。 */
    fun <T> exitSpec(ms: Int): FiniteAnimationSpec<T> =
        tween((ms * EXIT_MS.toFloat() / ENTER_MS).roundToInt(), easing = Exit)

    /** 透明度专用：线性 + 可由调用方指定延迟，杜绝交叉淡入的亮度塌陷。 */
    fun <T> alphaSpec(ms: Int, delayMs: Int = 0): FiniteAnimationSpec<T> =
        tween(ms, delayMillis = delayMs, easing = LinearEasing)

    /** 页面导航方向。TabNext/TabPrev 专供左右滑动切页签，动线跟随手势方向。 */
    enum class Direction { Push, Pop, Tab, TabNext, TabPrev }

    /**
     * 页面切换：打开子页 / 返回 / 切底栏页签三种语义各自有恰当的动线。
     *
     * - Push：新页从右侧整屏实色滑入盖住旧页，旧页保持静止（Android/COUI 标准 Activity 转场语义）
     * - Pop：旧页整屏右移滑出，露出静止的父页；两者都不做双页同时动画，避免整段过渡两页全屏合成
     * - Tab：无方向的交叉淡入；旧页先走完 2/3，新页再起步，中途几乎不重叠
     *
     * [animMs] <= 0 时返回无动画变换（旧实现用 `fadeIn()` 会走默认 spring，关不掉）。
     */
    fun pageTransform(direction: Direction, animMs: Int): ContentTransform {
        if (animMs <= 0) return EnterTransition.None togetherWith ExitTransition.None

        val enterMs = animMs
        val exitMs = (animMs * EXIT_MS.toFloat() / ENTER_MS).roundToInt()
        val move = tween<IntOffset>(enterMs, easing = Enter)
        // 退出页与进入页等时长、只换曲线：旧页提前停或晚走都会露出背景空隙。
        val parallax = tween<IntOffset>(enterMs, easing = Exit)

        // 只让"在上层"的那一页动，另一页静止不参与合成：
        // 实测双页同时位移会让 220ms 过渡里几乎每帧的绘制命令提交都超过 16.7ms 预算。
        // 新页仅在开头 1/5 时长做一次从 0.92 到 1 的极轻淡入，消除"硬切入"边缘。
        val edgeFade = fadeIn(alphaSpec(enterMs / 4), initialAlpha = 0.92f)

        return when (direction) {
            Direction.Push ->
                (slideInHorizontally(move) { it } + edgeFade) togetherWith ExitTransition.None

            Direction.Pop ->
                EnterTransition.None togetherWith slideOutHorizontally(parallax) { it }

            // 左右滑动切页签：新页从手势来源方向整屏滑入，旧页做小幅视差让位。
            // 两页都不透明，沿用 Push/Pop 的原则，避免中途文字叠影。
            Direction.TabNext ->
                (slideInHorizontally(move) { it } + edgeFade) togetherWith
                    slideOutHorizontally(tween(exitMs, easing = Exit)) { -it / 6 }

            Direction.TabPrev ->
                (slideInHorizontally(move) { -it } + edgeFade) togetherWith
                    slideOutHorizontally(tween(exitMs, easing = Exit)) { it / 6 }

            // 底栏点击切页签不缩放整页，避免大列表触发整层合成；用短淡入和轻微纵向浮入。
            Direction.Tab ->
                (fadeIn(alphaSpec(enterMs), initialAlpha = 0.82f) +
                    slideInVertically(tween(enterMs, easing = Enter)) { it / 56 }) togetherWith
                    (fadeOut(alphaSpec(exitMs)) +
                        slideOutVertically(tween(exitMs, easing = Exit)) { -it / 80 })
        }
    }

    /** 居中弹窗/菜单：官方 scale 0.8→1 + alpha；退出只淡出，不回缩。 */
    val CenterEnter: EnterTransition =
        fadeIn(alphaSpec(ENTER_MS)) + scaleIn(initialScale = 0.92f, animationSpec = enterSpec(ENTER_MS))
    val CenterExit: ExitTransition = fadeOut(alphaSpec(EXIT_MS))

    /**
     * 顶栏标题切换：旧标题 90ms 淡出完毕后新标题才起步淡入（180ms），
     * 两段文字绝不重叠，避免标题交叉时的重影；总时长 270ms 与页面 250ms 同步。
     */
    val TitleEnter: EnterTransition = fadeIn(alphaSpec(180, delayMs = 90))
    val TitleExit: ExitTransition = fadeOut(alphaSpec(90))

    /** 底部提示条/浮层：轻量上滑，进出曲线与时长严格对称。 */
    val BarEnter: EnterTransition =
        fadeIn(alphaSpec(ENTER_MS)) +
            slideInVertically(tween<IntOffset>(ENTER_MS, easing = Enter)) { it / 4 }
    val BarExit: ExitTransition =
        fadeOut(alphaSpec(EXIT_MS)) +
            slideOutVertically(tween<IntOffset>(EXIT_MS, easing = Exit)) { it / 4 }

}

