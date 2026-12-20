package com.artk.tool.ui.coui

import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.artk.tool.BuildConfig
import com.artk.tool.core.Feature
import com.artk.tool.core.FeatureCatalog

/**
 * Debug 版界面代号：给每个页面、每个功能、每个入口一个稳定短代号，
 * 让 `adb shell uiautomator dump` 能直接按代号找到元素坐标，
 * 免去每次截图肉眼看坐标、猜点击位置的麻烦。
 *
 * 【仅 Debug】全部逻辑由 [BuildConfig.DEBUG] 控制，release 构建里
 * `enabled=false`，[mark] 原样返回文本、[tag] 返回原 Modifier，
 * 界面与正式版完全一致（编译期常量，R8 会消掉死分支）。
 *
 * 【代号规则】全部按固定的清单顺序生成，不随运行时状态变化：
 *  - 页面  P01..P11   按 [Screen] 定义顺序
 *  - 底栏  T1..T4     按 [RootTab]
 *  - 分类  C01..Cnn   按 [FeatureCatalog.sections]
 *  - 功能  F01..Fnn   按 [FeatureCatalog.allFeatures]（全局唯一，跨页面不重复）
 *  - 其他页内行 Rxx   按标题稳定排序（无对应功能/分类的杂项入口）
 *
 * 【代号不可见】代号只写进 semantics.contentDescription（如
 * `artk:F07:fanqie_unlock_vip`），界面上不显示任何 `[F07]` 前缀——
 * 视觉与正式版一致，但 `uiautomator dump` 的 `content-desc` 仍可读，
 * 配合 `hooklab/tools/adb_mark.py` 照样能按代号一步定位点击。
 * 完整代号对照表在 debug 版「设置 → 界面代号索引」里。
 */
object DebugMarks {

    val enabled: Boolean get() = BuildConfig.DEBUG

    /**
     * 标题原样返回（不再加可见代号前缀）。
     * 保留此函数是为了让各调用点不必改，且将来若想恢复可见代号只需改这里。
     */
    @Suppress("UNUSED_PARAMETER")
    fun mark(code: String, title: String): String = title

    // ---------------------------------------------------------------- 页面

    /** 页面代号：P01..P10，顺序与 Screen sealed interface 定义一致。 */
    fun pageCode(screen: Screen): String = when (screen) {
        Screen.Home -> "P01"
        Screen.Features -> "P02"
        Screen.Search -> "P03"
        Screen.Settings -> "P04"
        is Screen.SoftwareGroup -> "P05"
        is Screen.Category -> "P06"
        Screen.ChatList -> "P07"
        Screen.Logs -> "P08"
        Screen.FeatureTest -> "P09"
        Screen.UiSettings -> "P10"
    }

    /** 页面完整标识，用于 dump 时区分同名分类页（如不同 Category.title）。 */
    fun pageId(screen: Screen): String = when (screen) {
        is Screen.Category -> "category_${screen.title}"
        is Screen.SoftwareGroup -> "group_${screen.title}"
        Screen.Home -> "home"
        Screen.Features -> "features"
        Screen.Search -> "search"
        Screen.Settings -> "settings"
        Screen.ChatList -> "chatlist"
        Screen.Logs -> "logs"
        Screen.FeatureTest -> "feature_test"
        Screen.UiSettings -> "ui_settings"
    }

    fun tabCode(index: Int): String = "T${index + 1}"

    // ---------------------------------------------------------------- 功能 / 分类

    /** 功能代号：按全局清单顺序 F01..Fnn，跨页面唯一。 */
    fun featureCode(featureId: String): String {
        val i = FeatureCatalog.allFeatures.indexOfFirst { it.id == featureId }
        return if (i >= 0) "F${(i + 1).toString().padStart(2, '0')}" else "R??"
    }

    /** 分类代号：按 sections 顺序 C01..Cnn；分组入口固定 G01..Gnn。 */
    fun categoryCode(title: String): String {
        val i = FeatureCatalog.sections.indexOfFirst { it.title == title }
        if (i >= 0) return "C${(i + 1).toString().padStart(2, '0')}"
        val g = FeatureCatalog.groups.indexOfFirst { it.title == title }
        if (g >= 0) return "G${(g + 1).toString().padStart(2, '0')}"
        return "R??"
    }

    /** 功能行完整标识，形如 `artk:F07:fanqie_unlock_vip`。 */
    fun featureTag(feature: Feature): String =
        "artk:${featureCode(feature.id)}:${feature.id}"

    /** 分类入口完整标识。 */
    fun categoryTag(title: String): String = "artk:${categoryCode(title)}:$title"

    fun pageTag(screen: Screen): String = "artk:${pageCode(screen)}:${pageId(screen)}"

    fun tabTag(index: Int): String = "artk:${tabCode(index)}:${RootTab.values()[index].label}"

    /** 不属于功能/分类的杂项行：按标题稳定散列成 Rxx，保证同名行代号一致。 */
    fun miscCode(title: String): String {
        val n = (title.hashCode() and 0x7fffffff) % 90 + 10
        return "R$n"
    }

    /**
     * 一份纯文本代号表，供开发者/自动化脚本 `adb shell` 直接核对，
     * 也便于 debug 版设置页展示。release 返回空列表。
     */
    fun index(): List<String> = if (!enabled) emptyList() else buildList {
        add("页面")
        listOf(
            "P01 主页", "P02 功能", "P03 搜索", "P04 设置", "P05 软件相关分组",
            "P06 分类详情", "P07 会话列表", "P08 运行日志",
            "P09 功能测试", "P10 界面设置"
        ).forEach { add("  $it") }
        add("底栏")
        RootTab.values().forEachIndexed { i, t -> add("  T${i + 1} ${t.label}") }
        add("分组入口")
        FeatureCatalog.groups.forEachIndexed { i, g ->
            add("  G${(i + 1).toString().padStart(2, '0')} ${g.title}")
        }
        add("分类")
        FeatureCatalog.sections.forEachIndexed { i, s ->
            add("  C${(i + 1).toString().padStart(2, '0')} ${s.title}")
        }
        add("功能")
        FeatureCatalog.allFeatures.forEachIndexed { i, f ->
            add("  F${(i + 1).toString().padStart(2, '0')} ${f.title} (${f.id})")
        }
    }
}

/**
 * 语义标记扩展（顶层，供所有 Composable 直接用 `Modifier.tag(...)`）。
 * release 下原样返回，界面与正式版一致。
 */
fun Modifier.tag(fullId: String): Modifier =
    if (DebugMarks.enabled) this.semantics { contentDescription = fullId } else this
