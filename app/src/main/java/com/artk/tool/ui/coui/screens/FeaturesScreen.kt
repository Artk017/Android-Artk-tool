package com.artk.tool.ui.coui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.MutableIntState
import androidx.compose.ui.graphics.vector.ImageVector
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.NavRow
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.Screen
import com.itos.coui.icons.CouiIcons
import com.artk.tool.ui.coui.ArtkIcons
import com.artk.tool.ui.coui.rememberAppIcons

/** 功能顶层：普通分类 + 「软件相关」二级分组入口。 */
@Composable
fun FeaturesScreen(padding: PaddingValues, nav: NavState, tick: MutableIntState) {
    val entries = FeatureCatalog.topLevelEntries
    CouiPage(padding, scrollKey = "features") {
        CouiGroup(title = "功能分类") {
            entries.forEachIndexed { index, entry ->
                if (index > 0) CouiDivider()
                val section = FeatureCatalog.sections.firstOrNull { it.title == entry.title }
                NavRow(
                    title = entry.title,
                    icon = iconFor(entry.title, entry.isGroup),
                    value = if (entry.isGroup) "${FeatureCatalog.sectionsOfGroup(entry.title).size} 个"
                        else "${section?.features?.size ?: 0} 项"
                ) {
                    if (entry.isGroup) nav.open(Screen.SoftwareGroup(entry.title))
                    else nav.open(Screen.Category(entry.title))
                }
            }
        }
    }
}

/** 「软件相关」分组页：列出组内软件。 */
@Composable
fun SoftwareGroupScreen(
    padding: PaddingValues,
    nav: NavState,
    tick: MutableIntState,
    groupTitle: String
) {
    val sections = FeatureCatalog.sectionsOfGroup(groupTitle)
    val pkgs = remember(groupTitle) { sections.mapNotNull { it.targetPackage }.distinct() }
    // 安装状态与真实图标走进程级缓存 + 后台解码：组合阶段零 PackageManager / Bitmap 操作，
    // 页面切换动画的首帧不再被图标解码阻塞。
    val appInfo = rememberAppIcons(pkgs)
    // 未安装的软件排到最后
    val sortedSections = sections.sortedBy { section ->
        section.targetPackage?.let { appInfo[it]?.installed == false } ?: false
    }
    CouiPage(padding, scrollKey = "software_group") {
        CouiGroup(title = "软件") {
            sortedSections.forEachIndexed { index, section ->
                if (index > 0) CouiDivider()
                val kinds = FeatureCatalog.byKind(section)
                val info = section.targetPackage?.let { appInfo[it] }
                val installed = info?.installed ?: true  // 无 targetPackage 的系统项默认可用
                NavRow(
                    title = section.title,
                    summary = kinds.joinToString(" · ") { "${it.first.label} ${it.second.size} 项" },
                    icon = if (info?.icon != null) null else iconFor(section.title, false),
                    imageBitmap = info?.icon,
                    value = if (installed) "${section.features.size} 项" else "未安装",
                    enabled = installed
                ) { nav.open(Screen.Category(section.title)) }
            }
        }
    }
}

/** CouiIcons 的 getter 是 @Composable（日夜资源），映射函数也必须是 Composable。 */
@Composable
private fun iconFor(title: String, isGroup: Boolean): ImageVector = when {
    isGroup -> ArtkIcons.Apps
    // 系统侧：图标与实际界面/组件域对应
    title == "状态栏" -> ArtkIcons.StatusBar
    title == "控制中心" -> ArtkIcons.Tune
    title == "通知栏" -> ArtkIcons.Bell
    title == "充电显示" -> ArtkIcons.Battery
    title == "声音与音量" -> ArtkIcons.Volume
    title == "系统交互" -> ArtkIcons.Settings
    title == "安装器" -> ArtkIcons.Install
    title == "桌面" -> ArtkIcons.Apps
    // 应用侧：软件相关分组页优先用应用真实图标，这里是兜底
    title == "软件商店" -> ArtkIcons.Store
    title == "浏览器" -> ArtkIcons.Browser
    title == "天气" -> ArtkIcons.Sun
    title == "Telegram" -> ArtkIcons.Plane
    title == "番茄小说" -> ArtkIcons.Apps
    else -> ArtkIcons.Apps
}
