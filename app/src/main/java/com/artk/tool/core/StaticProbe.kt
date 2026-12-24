package com.artk.tool.core

/**
 * 静态 dex 探测 —— 静默检测的核心。
 *
 * ## 原理
 * 不启动任何应用、不抢前台、不杀进程，直接用 root 读取宿主 APK 的 dex，
 * 用 `strings` 提取所有类名/方法名/字符串常量，按每个功能预置的「锚点」判定
 * Hook 点是否存在。一个包只需一次 strings 扫描即可判定它的全部功能。
 *
 * 为什么可行：dex 里类名以 `Lcom/xxx/yyy;` 明文存储，方法名、字符串常量也是明文，
 * 即使 R8 混淆成 a.a.a.no2，字符串本身依然可查（实测商店 9 dex 全部命中）。
 *
 * ## 与运行时探测（FeatureProbe）的关系
 * - 静态：覆盖所有包、零干扰、秒级；但只能查「名字存在」，查不到方法签名/字段类型
 * - 运行时：反射宿主 ClassLoader，能查签名，但必须进程在运行
 * 两者互补：静态为主保证结果完整，运行时结果（若已落盘）优先覆盖。
 *
 * ## 锚点规则
 * [ANCHORS] 里每个功能 = 若干候选组，每组是「必须同时出现的字符串」。
 * 任一组全部命中即判定可用（对应不同 ROM 版本的类名差异）。
 */
object StaticProbe {

    /** featureId → 候选锚点组（每组内的字符串必须全部出现，组之间 OR）。 */
    private val ANCHORS: Map<String, List<List<String>>> = mapOf(
        // ---------------- SystemUI ----------------
        "statusbar_hide_bt_icon" to listOf(
            listOf("OplusPhoneStatusBarPolicyExImpl"),
            listOf("PhoneStatusBarPolicyEx")
        ),
        "statusbar_mute_volume_warning" to listOf(
            listOf("OplusPowerUI"), listOf("OplusPowerUI")
        ),
        // 注意：此项 scope 是 system_server，Hook 类在 oplus-services.jar 而非宿主 APK，
        // 静态扫 APK 必然找不到。不配锚点，交给运行时探测（框架启动时已探测过）。
        // "statusbar_scroll_to_top_mode" 不在此表，
        "control_center_progress_percent" to listOf(listOf("OplusQsVerticalSeekBar")),
        "volume_bar_percent_display" to listOf(listOf("OplusVolumeSeekBar")),
        "charge_force_wattage" to listOf(
            listOf("FrameChargeLevelAndLogoView"),
            listOf("ChargeLevelAndLogoView")
        ),
        "charge_info_notification" to listOf(listOf("OplusPowerUI")),
        "rotation_button_remove" to listOf(listOf("FloatingRotationButton")),
        "system_remove_usb_dialog" to listOf(
            listOf("UsbService"), listOf("showUsbDialog")
        ),
        "system_remove_developer_notification" to listOf(
            listOf("DeveloperOptionsCoordinator"),
            listOf("PhoneStatusBarPolicy")
        ),

        // ---------------- 安装器 ----------------
        "installer_skip_install_permission" to listOf(listOf("AppOpsManager")),
        "installer_disable_app_detail" to listOf(
            listOf("last_time_redirecting_app_detail"),
            listOf("AppDetailRedirectionUtils"),
            listOf("count_canceled_by_app_detail")
        ),
        "installer_skip_scan" to listOf(
            // V17 混淆成 t2/P2（运行时探测用的就是这两个），静态必须一起认
            listOf("t2"), listOf("P2"),
            listOf("checkToScanRisk"), listOf("initiateInstall")
        ),
        "installer_allow_downgrade" to listOf(
            listOf("showDialogInner"), listOf("startAppdetail")
        ),
        "installer_more_apk_info" to listOf(
            listOf("ApkInfo"), listOf("ApkInfoView")
        ),

        // ---------------- 设置 ----------------
        "appinfo_show_package" to listOf(listOf("AppInfoDashboardFragment")),
        "appinfo_show_first_install" to listOf(listOf("AppInfoDashboardFragment")),

        // ---------------- 软件商店 ----------------
        "market_remove_splash_ads" to listOf(
            listOf("SplashDtoV4"), listOf("getSplashData")
        ),
        "market_remove_update_ads" to listOf(
            listOf("processData", "mDataUtil"),
            listOf("processData", "no2")
        ),
        "market_remove_mine_ads" to listOf(
            listOf("MineFragment"), listOf("MineActionBarView")
        ),
        "market_expand_update_list" to listOf(
            listOf("UpdateListAdapter"), listOf("ExpUpdateListAdapter")
        ),
        "market_remove_search_ads" to listOf(
            listOf("SearchHomeCardAdapterPresenter")
        ),

        // ---------------- 浏览器 ----------------
        "browser_simple_mode" to listOf(listOf("SimpleFrame")),
        "browser_remove_search_assist" to listOf(listOf("SimpleFrame")),
        "browser_remove_exit_button" to listOf(listOf("SimpleFrame")),
        "browser_remove_search_suggest" to listOf(
            listOf("DarkWordCard"), listOf("BrowserInputComboView")
        ),
        "browser_remove_home_shortcuts" to listOf(listOf("SimpleHotsContainer")),
        "browser_disable_notification" to listOf(listOf("SimpleFrame")),
        "weather_remove_life_advice_ad" to listOf(listOf("BaseWebView")),

        // ---------------- 天气 ----------------
        "weather_remove_ad" to listOf(
            listOf("OperationsCardAdManager"),
            listOf("BannerController"),
            listOf("OPPOFeedAdItemCreator")
        ),

        // ---------------- 桌面 ----------------
        "launcher_ram_in_recents" to listOf(
            listOf("OplusClearAllPanelView"), listOf("needMemoryDetail")
        )
    )

    /** 单个功能的静态判定结果。 */
    data class StaticResult(
        val featureId: String,
        val ok: Boolean,
        val hit: String   // 命中的锚点，便于报告里说明
    )

    /**
     * 用一批 dex strings 文本判定所有功能。
     * @param textByPackage 包名 → 该包所有 dex 的 strings 输出（大写小敏感，原样）
     */
    fun probe(textByPackage: Map<String, String>): List<StaticResult> {
        val out = mutableListOf<StaticResult>()
        for (feature in FeatureCatalog.allFeatures) {
            if (!feature.implemented) continue
            val anchors = ANCHORS[feature.id] ?: continue // 没配锚点的跳过（留给运行时探测）
            val text = textByPackage[feature.scope.packageName] ?: continue

            var hit: String? = null
            for (group in anchors) {
                if (group.all { text.contains(it) }) {
                    hit = group.joinToString("+")
                    break
                }
            }
            out += StaticResult(
                feature.id,
                hit != null,
                hit ?: "静态未命中（锚点: ${anchors.joinToString("/") { it.joinToString("+") }}）"
            )
        }
        return out
    }

    /** 对单个功能应用同一套锚点规则，供功能测试页的长按操作使用。 */
    fun probeFeature(featureId: String, text: String): StaticResult? {
        val anchors = ANCHORS[featureId] ?: return null
        val hit = anchors.firstOrNull { group -> group.all { anchor -> text.contains(anchor) } }
            ?.joinToString("+")
        return StaticResult(featureId, hit != null,
            hit ?: "静态未命中（锚点: ${anchors.joinToString("/") { it.joinToString("+") }}）")
    }

    /** 功能是否有静态锚点（用于 UI 提示哪些项来自静态探测）。 */
    fun hasAnchor(featureId: String): Boolean = ANCHORS.containsKey(featureId)

    /** 包名 → 需要探测的功能数（用于确定要扫哪些包）。 */
    fun packagesToScan(): Set<String> = ANCHORS.keys
        .mapNotNull { id -> FeatureCatalog.allFeatures.firstOrNull { it.id == id }?.scope?.packageName }
        .toSet()
}
