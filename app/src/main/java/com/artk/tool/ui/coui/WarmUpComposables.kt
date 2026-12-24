package com.artk.tool.ui.coui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import kotlinx.coroutines.delay
import androidx.compose.runtime.MutableIntState
import com.artk.tool.ui.coui.screens.SoftwareGroupScreen

/**
 * 启动空闲期的**组合预热**：把主页面会用到的 COUI 组件在不可见容器里先组合一次。
 *
 * 冷启动后第一次导航之所以明显掉帧，framestats 显示是前 1~3 帧的
 * 「动画→遍历 16~38ms + 遍历→绘制 10~26ms」——即 COUI 组件类初始化、
 * 矢量/字体资源首次解析、布局测量的成本落在了动画开头。这些成本是进程级的，
 * 提前组合一次即可省掉；之后再进入任何页面都命中已加载的类与资源缓存。
 *
 * 容器是全屏且 alpha=0：让 COUI 组件按真实约束走一遍布局测量，
 * 与真实页面的测量路径一致；预热完成后 dispose，不长期占用组合树。
 * 用与真实页面相同的 [CouiPage] / [CouiGroup] / [NavRow] / [SwitchRow] /
 * COUI [Text]，保证预热覆盖的正是首次导航要付的那些成本。
 */
@Composable
fun WarmUpComposables(nav: NavState, tick: MutableIntState, padding: PaddingValues) {
    var visible by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1500)
        visible = false
    }
    if (!visible) return
    Box(
        Modifier
            .fillMaxSize()
            .graphicsLayer { alpha = 0f }
    ) {
        // 预组合真实的高成本页面：软件相关分组页是冷启动后最常见的第一次 Push，
        // 真实组合一次可提前付掉它自身的状态初始化、图标绑定与列表测量成本。
        SoftwareGroupScreen(padding, nav, tick, "软件相关")
        CouiPage(padding, scrollKey = "warmup") {
            // 与功能页 / 软件相关页同构：一个分组、十行条目、分隔线与开关行，
            // 让首次导航要付出的组合、测量与绘制成本在启动期就付清。
            CouiGroup(title = " ") {
                repeat(10) { index ->
                    if (index > 0) CouiDivider()
                    NavRow(
                        " ",
                        summary = " ",
                        icon = ArtkIcons.Apps,
                        value = " ",
                        debugCode = "warmup"
                    ) {}
                }
                CouiDivider()
                SwitchRow(" ", checked = false, onCheckedChange = {}, debugCode = "warmup_switch")
                Text(text = " ", kind = CouiTextKind.ItemTitle)
                Text(text = " ", kind = CouiTextKind.ItemSummary)
            }
        }
    }
}
