package com.artk.tool.core

/**
 * 功能可行性等级，取自 _ref/00-功能清单-总索引.md 的口径。
 */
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
    LAUNCHER("com.android.launcher", "桌面");

    val prefKey: String get() = packageName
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
    val modeOptions: List<String> = emptyList()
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
    val subtitle: String,
    val features: List<Feature>,
    val iconRes: Int = 0,
    val colorRes: Int = 0
)
