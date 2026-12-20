package com.artk.tool.ui.coui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.NavRow
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.Screen
import com.itos.coui.icons.CouiIcons
import com.artk.tool.ui.coui.ArtkIcons

/** 功能顶层：普通分类 + 「软件相关」二级分组入口。 */
@Composable
fun FeaturesScreen(padding: PaddingValues, nav: NavState, tick: MutableIntState) {
    val entries = FeatureCatalog.topLevelEntries
    val context = LocalContext.current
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
    val context = LocalContext.current
    // 软件相关：全部用对应软件的真实图标；未安装的软件整行灰色禁用。
    data class AppInfo(val installed: Boolean, val icon: ImageBitmap?)
    val appInfo: Map<String, AppInfo> = sections.mapNotNull { section ->
        val pkg = section.targetPackage ?: return@mapNotNull null
        val installed = runCatching {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(pkg, 0)
            true
        }.getOrDefault(false)
        val bitmap: ImageBitmap? = if (installed) runCatching {
            val drawable = context.packageManager.getApplicationIcon(pkg)
            (drawable as? android.graphics.drawable.BitmapDrawable)?.bitmap?.asImageBitmap()
                ?: drawable.toBitmap().asImageBitmap()
        }.getOrNull() else null
        section.title to AppInfo(installed, bitmap)
    }.toMap()
    // 未安装的软件排到最后
    val sortedSections = sections.sortedBy { appInfo[it.title]?.installed == false }
    CouiPage(padding, scrollKey = "software_group") {
        CouiGroup(title = "软件") {
            sortedSections.forEachIndexed { index, section ->
                if (index > 0) CouiDivider()
                val kinds = FeatureCatalog.byKind(section)
                val info = appInfo[section.title]
                val installed = info?.installed ?: true  // 无 targetPackage 的系统项默认可用
                NavRow(
                    title = section.title,
                    summary = kinds.joinToString(" · ") { "${it.first.label} ${it.second.size} 项" },
                    icon = iconFor(section.title, false),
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
    title == "应用详情" -> ArtkIcons.Info
    title == "桌面" -> ArtkIcons.Apps
    // 应用侧：软件相关分组页优先用应用真实图标，这里是兜底
    title == "软件商店" -> ArtkIcons.Store
    title == "浏览器" -> ArtkIcons.Browser
    title == "天气" -> ArtkIcons.Sun
    title == "Telegram" -> ArtkIcons.Plane
    title == "负一屏" -> ArtkIcons.Apps
    title == "番茄小说" -> ArtkIcons.Apps
    else -> ArtkIcons.Apps
}
