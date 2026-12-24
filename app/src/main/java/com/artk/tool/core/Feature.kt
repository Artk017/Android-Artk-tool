package com.artk.tool.core

import android.content.Context

/**
 * 功能可行性等级，取自 _ref/00-功能清单-总索引.md 的口径。
 */
/** 软件相关页面里功能的性质分类。 */
enum class FeatureKind(val label: String) {
    /** 去广告 / 去推荐 / 去推广 */
    AD("广告类"),
    /** 界面与行为设置调整 */
    SETTINGS("设置类")
}

enum class Feasibility(val label: String) {
    READY("可写"),
    NEEDS_PROBE("待取证"),
    NOT_APPLICABLE("不适用"),
    NO_INJECT("免注入"),
    MODULE_ONLY("仅模块")
}

/** 功能生效所在的宿主进程，决定了模块作用域必须包含哪个包。 */
enum class ScopeProcess(val packageName: String, val label: String) {
    SYSTEM_UI("com.android.systemui", "SystemUI"),
    SYSTEM_SERVER("android", "system_server"),
    PACKAGE_INSTALLER("com.android.packageinstaller", "安装器"),
    SETTINGS("com.android.settings", "设置"),
    MARKET("com.heytap.market", "软件商店"),
    BROWSER("com.heytap.browser", "浏览器"),
    WEATHER("com.coloros.weather2", "天气"),
    LAUNCHER("com.android.launcher", "桌面"),
    TELEGRAM("org.telegram.messenger", "Telegram"),
    GALLERY("com.coloros.gallery3d", "相册"),
    QQ("com.tencent.mobileqq", "QQ"),
    WECHAT("com.tencent.mm", "微信"),
    // 待开发功能的作用域（只渲染开关，尚未实现 Hook）
    FANQIE_NOVEL("com.dragon.read", "番茄小说");

    val prefKey: String get() = packageName

    /**
     * 系统级应用：SystemUI / system_server / 安装器 / 设置。
     * 这些保持现有逻辑（改设置后提示重启作用域）。
     * 其余（商店/浏览器/天气/桌面/Telegram）是常规软件：未运行不提示、运行中改完直接重启。
     */
    val isSystem: Boolean get() = this == SYSTEM_UI || this == SYSTEM_SERVER ||
        this == PACKAGE_INSTALLER || this == SETTINGS
}

/**
 * 一个功能开关的静态描述。本阶段只承载 UI，不含任何 Hook 实现。
 *
 * @param id       持久化键名，写入 SharedPreferences 的 `feature_<id>`
 * @param title    开关标题
 * @param summary  一句话说明（来自逆向结论）
 * @param hookPoint 关键 Hook 点 / 实现要点，长按条目可见
 * @param verified 是否已在本机（PJZ110 / Android 17）真机核验了 Hook 点的**存在性**。
 *                注意：核验过类名不等于模块已实现该功能，实现与否看 [implemented]。
 * @param implemented 模块内是否已有落地实现（Hook 或 app 侧逻辑）。false 表示只有清单，
 *                开关不产生任何效果，UI 必须如实标注，否则用户会误判模块失效。
 * @param modeOptions 非空时本功能是「多选模式」而非布尔开关：持久化为字符串值，
 *                    下标 0..n-1 对应选项，Hook 侧按值分派（如 0=默认/1=禁用/2=移除白名单）。
 */
data class Feature(
    val id: String,
    val title: String,
    val summary: String,
    val hookPoint: String,
    val scope: ScopeProcess,
    val feasibility: Feasibility,
    val verified: Boolean,
    val implemented: Boolean = false,
    val modeOptions: List<String> = emptyList(),
    /** 依赖开关：仅在指定功能已开启时本功能才在 UI 中显示。 */
    val requireFeatureId: String? = null,
    /** 动作型功能：隐藏开关，点击整行直接执行（如「读取聊天列表」）。 */
    val isAction: Boolean = false,
    /** 软件相关分组内按性质归类（广告类 / 设置类）。 */
    val kind: FeatureKind = FeatureKind.SETTINGS,
    /** 该开关对应软件包名：用于显示真实应用图标、未安装时置灰。 */
    val targetPackage: String? = null,
    /** 即使未实现也允许交互（用于显隐子功能的总开关）。 */
    val forceInteractive: Boolean = false
) {
    val isModeFeature: Boolean get() = modeOptions.isNotEmpty()

    /**
     * 注入类功能改动后需重启作用域进程才生效；免注入功能即时生效。
     * 未实现的功能没有 Hook 可重启，因此不产生「待重启」提示。
     */
    val needsRestart: Boolean get() = implemented && feasibility != Feasibility.NO_INJECT
}

data class Section(
    val title: String,
    val features: List<Feature>,
    val iconRes: Int = 0,
    val colorRes: Int = 0,
    /** 本分类实际作用于的应用包名；展示真实应用图标、未安装时禁用会用到。 */
    val targetPackage: String? = null
)

/** 二级分组：把若干同类 Section 收纳到一个顶层入口下。 */
data class CategoryGroup(
    val title: String,
    val iconRes: Int,
    val colorRes: Int,
    val sectionTitles: List<String>
)

/** 功能页顶层入口：普通分类或分组。 */
data class CategoryEntry(
    val title: String,
    val iconRes: Int,
    val isGroup: Boolean,
    /** 非空时展示该应用的真实图标；应用未安装时整行置灰禁用。 */
    val targetPackage: String? = null
)

/** 按依赖开关过滤功能列表：用于分类页与搜索页，保证条件功能只在前置功能开启时出现。 */
fun List<Feature>.visible(context: Context): List<Feature> = filter { feature ->
    val dependency = feature.requireFeatureId
    dependency == null || ModulePrefs.isEnabled(context, dependency)
}
