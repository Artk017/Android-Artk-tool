package com.artk.tool.core

import android.content.Context
import android.content.SharedPreferences
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能可用性探测：在**宿主进程内**用反射检查每个功能的 Hook 点能否定位，
 * 不真正挂载 Hook，因此对宿主没有任何副作用。
 *
 * 为什么必须在宿主进程内做：
 *   Hook 目标是宿主自己的 ClassLoader 里的类，app 进程的 ClassLoader 看不到，
 *   任何跨进程的"版本号推断"都不准确（同一版本号可能因热修复/渠道包而类名不同）。
 *   只有宿主进程内 `Class.forName(..., classLoader)` 才是唯一真实答案。
 *
 * 结果如何回传：
 *   宿主注入时（[com.artk.tool.entry.ArtkEntry.onPackageLoaded]）执行探测，汇总成
 *   `id=OK|MISS:原因` 的多行文本，通过广播 [HookPrefs.ACTION_PROBE_RESULT] 发给 app，
 *   app 侧落盘后由「功能测试」页展示。
 *
 * 版本自适应策略：
 *   每个功能的探测规则都写成「候选类名列表 + 方法签名校验」，与各 Hook 的定位逻辑同源。
 *   遇到新版本只需在此文件补充候选，探测页会立刻反映哪些功能可用了。
 */
object FeatureProbe {

    /** 探测结论。 */
    enum class Status(val label: String) {
        OK("可用"),
        MISS("不可用"),
        SKIPPED("已停用"),
        IN_APP("无需注入")
    }

    data class Result(
        val featureId: String,
        val status: Status,
        /** 命中的类/方法，或失败原因。 */
        val detail: String
    ) {
        /** 序列化成 `id|status|detail`，便于广播传递。 */
        fun encode(): String = "$featureId|${status.name}|$detail"
    }

    // ---------------------------------------------------------------- 入口

    /**
     * 探测指定包下的所有功能。
     *
     * @param packageName 宿主包名
     * @param classLoader 宿主的 ClassLoader
     */
    fun probePackage(packageName: String, classLoader: ClassLoader): List<Result> =
        FeatureCatalog.allFeatures
            .filter { it.scope.packageName == packageName }
            .map { probe(it, classLoader) }

    fun probe(feature: Feature, cl: ClassLoader): Result = when (feature.id) {
        // ---------------- SystemUI ----------------
        "statusbar_hide_bt_icon" -> requireClass(cl, feature.id,
            "com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl",
            "com.oplusos.systemui.statusbar.phone.PhoneStatusBarPolicyEx")

        "statusbar_mute_volume_warning" -> requireClass(cl, feature.id,
            "com.oplusos.systemui.notification.power.OplusPowerUI",
            "com.oplus.systemui.statusbar.notification.power.OplusPowerUI")

        "statusbar_scroll_to_top_mode" -> requireClass(cl, feature.id,
            "com.android.server.OplusScrollToTopRusHelper")

        "statusbar_clock_red_one" -> requireClassMethod(cl, feature.id,
            "com.oplus.systemui.common.clock.OplusClockExImpl")

        "statusbar_alarm_icon_window" -> requireClassMethod(cl, feature.id,
            "com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl")

        "statusbar_charge_color" -> requireClassMethod(cl, feature.id,
            "com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel")

        "control_center_progress_percent" -> requireClass(cl, feature.id,
            "com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar")

        "volume_bar_percent_display" -> requireClass(cl, feature.id,
            "com.oplus.systemui.volume.OplusVolumeSeekBar")

        "charge_force_wattage" -> requireClass(cl, feature.id,
            "com.oplus.charge.view.FrameChargeLevelAndLogoView",
            "com.oplus.charge.view.ChargeLevelAndLogoView")

        "charge_info_notification" -> requireClassMethod(cl, feature.id,
            "com.oplus.systemui.statusbar.notification.power.OplusPowerUI",
            "com.oplusos.systemui.notification.power.OplusPowerUI")

        "rotation_button_remove" -> requireClass(cl, feature.id,
            "com.android.systemui.shared.rotation.FloatingRotationButton",
            "com.android.systemui.navigationbar.gestural.FloatingRotationButton",
            "com.android.systemui.statusbar.phone.FloatingRotationButton")

        "installer_hide_recommendations" -> requireClass(cl, feature.id,
            "com.android.packageinstaller.oplus.InstallAppProgress")

        // 7.4.9.32 起会员判定走 KMP 层，锚点优先指向新链路入口
        "fanqie_unlock_vip" -> requireClass(cl, feature.id,
            "com.dragon.read.kmp.vip.impl.privilege.x",
            "com.dragon.read.component.biz.impl.privilege.PrivilegeManager",
            "com.dragon.read.user.model.VipInfoModel")

        // Hook 按 CountDownTimer 子类构造器签名定位，探测不能以会变的混淆类名为锚点
        "gallery_remove_delete_countdown" -> requireClass(cl, feature.id,
            "com.oplus.gallery.business_lib.helper.BottomMenuHelper",
            "android.os.CountDownTimer")

        "qq_save_favorite_emoticon" -> requireClass(cl, feature.id,
            "com.tencent.qqnt.emotion.widget.UniPopupPresets",
            "com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper",
            "com.tencent.mobileqq.emoticonview.FavoriteEmoticonInfo")

        "qq_save_managed_emoticons" -> requireClass(cl, feature.id,
            "com.tencent.mobileqq.activity.FavEmosmManageActivity",
            "com.tencent.mobileqq.emosm.o")

        "wechat_anti_revoke" -> {
            val c = classOrNull(cl, "com.tencent.mm.storage.j9")
            val m = c?.declaredMethods?.firstOrNull {
                it.name == "ke" && it.parameterTypes.size == 3 &&
                    it.parameterTypes[0] == java.lang.Long.TYPE &&
                    it.parameterTypes[2] == java.lang.Boolean.TYPE
            }
            if (m != null) ok(feature.id, "j9.ke") else miss(feature.id, "j9.ke(long,i9,boolean) 未命中")
        }

        "wechat_show_full_message" -> {
            val c = classOrNull(cl, "com.tencent.mm.ui.chatting.viewitems.mg")
            val methods = c?.declaredMethods?.filter {
                it.returnType == java.lang.Void.TYPE && it.parameterTypes.size == 6 &&
                    it.parameterTypes[0].name == "com.tencent.mm.ui.chatting.viewitems.dg"
            }.orEmpty()
            if (methods.isNotEmpty()) ok(feature.id, "mg 同签名绑定方法 ×${methods.size}")
            else miss(feature.id, "mg void(dg,int,…) 绑定方法未命中")
        }

        "system_remove_usb_dialog" -> requireClass(cl, feature.id,
            "com.oplus.systemui.usb.UsbService",
            "com.oplusos.systemui.notification.usb.UsbService",
            "com.coloros.systemui.notification.usb.UsbService")

        "system_remove_developer_notification" -> requireClass(cl, feature.id,
            "com.android.systemui.statusbar.notification.collection.coordinator.DeveloperOptionsCoordinator",
            "com.android.systemui.statusbar.phone.PhoneStatusBarPolicy")

        // ---------------- 安装器 ----------------
        "installer_skip_install_permission" -> {
            val ops = classOrNull(cl, "android.app.AppOpsManager")
            if (ops == null) miss(feature.id, "AppOpsManager 不存在")
            else {
                val method = ops.declaredMethods.firstOrNull {
                    it.name == "noteOpNoThrow" && it.returnType == java.lang.Integer.TYPE
                }
                if (method == null) miss(feature.id, "AppOpsManager.noteOpNoThrow 未找到")
                else ok(feature.id, "AppOpsManager.${method.name}(${method.parameterTypes.size} 参)")
            }
        }

        "installer_disable_app_detail" -> {
            // L2 主路径：候选类 + 静态 (Context,String)→int 签名
            var hit = arrayOf(
                "m1.c", "m1.b",
                "com.oplus.appdetail.AppDetailRedirectionUtils",
                "com.android.packageinstaller.oplus.AppDetailRedirectionUtils"
            ).firstNotNullOfOrNull { name ->
                val c = classOrNull(cl, name) ?: return@firstNotNullOfOrNull null
                c.declaredMethods.firstOrNull {
                    Modifier.isStatic(it.modifiers) &&
                        it.returnType == java.lang.Integer.TYPE &&
                        it.parameterTypes.size == 2 &&
                        it.parameterTypes[0] == Context::class.java &&
                        it.parameterTypes[1] == String::class.java
                }?.let { FeatureLocator.Hit(name, it.name, "签名") }
            }
            // L3 兜底：LuckyTool 用 last_time_redirecting_app_detail 字符串定位，
            // 宿主类里通常有同名常量字段。用"类里存在该字符串常量"反查。
            if (hit == null) {
                hit = arrayOf("m1.c", "m1.b").firstNotNullOfOrNull { name ->
                    val c = classOrNull(cl, name) ?: return@firstNotNullOfOrNull null
                    val hasAnchor = c.declaredFields.any {
                        runCatching {
                            it.isAccessible = true
                            if (it.type == String::class.java && !Modifier.isStatic(it.modifiers)) {
                                it.get(null)?.toString()?.contains("app_detail") == true
                            } else false
                        }.getOrDefault(false)
                    }
                    if (hasAnchor) {
                        FeatureLocator.Hit(c.name, null, "字符串锚点:app_detail")
                    } else null
                }
            }
            hit?.let { ok(feature.id, it.detail) }
                ?: miss(feature.id, "AppDetail 跳转判定方法未命中")
        }

        "installer_skip_scan" -> {
            val c = classOrNull(cl, "com.android.packageinstaller.oplus.OPlusPackageInstallerActivity")
            if (c == null) miss(feature.id, "OPlusPackageInstallerActivity 不存在")
            else {
                val scan = noArgVoid(c, "t2") ?: noArgVoid(c, "checkToScanRisk")
                val cont = noArgVoid(c, "P2") ?: noArgVoid(c, "initiateInstall")
                if (scan == null) miss(feature.id, "扫描判定方法 t2 未命中")
                else if (cont == null) miss(feature.id, "继续安装方法 P2 未命中")
                else ok(feature.id, "${scan.name} + ${cont.name}")
            }
        }

        "installer_allow_downgrade" -> {
            val c = classOrNull(cl, "com.android.packageinstaller.oplus.OPlusPackageInstallerActivity")
            if (c == null) miss(feature.id, "OPlusPackageInstallerActivity 不存在")
            else {
                val dlg = c.declaredMethods.firstOrNull {
                    it.name == "v3" && it.parameterTypes.size == 1 &&
                        it.parameterTypes[0] == java.lang.Integer.TYPE &&
                        it.returnType == java.lang.Void.TYPE
                }
                val start = c.declaredMethods.firstOrNull {
                    (it.name == "g3" || it.name == "startInstallFlow") &&
                        it.parameterTypes.isEmpty() && it.returnType == java.lang.Void.TYPE
                }
                if (dlg == null) miss(feature.id, "版本对话框分发器 v3(int) 未命中")
                else if (start == null) miss(feature.id, "安装入口 g3() 未命中")
                else ok(feature.id, "v3(int) → ${start.name}（带重入保护）")
            }
        }

        "installer_more_apk_info" -> {
            val apkInfo = classOrNull(cl, "com.android.packageinstaller.oplus.common.ApkInfo")
            val view = classOrNull(cl, "com.android.packageinstaller.oplus.view.ApkInfoView")
            if (apkInfo == null) miss(feature.id, "ApkInfo 不存在")
            else if (view == null) miss(feature.id, "ApkInfoView 不存在")
            else ok(feature.id, "ApkInfo + ApkInfoView")
        }

        // ---------------- 设置 ----------------
        "appinfo_show_package", "appinfo_show_first_install" ->
            requireClass(cl, feature.id, "com.android.settings.applications.appinfo.AppInfoDashboardFragment")

        // ---------------- 软件商店 ----------------
        "market_remove_splash_ads" -> {
            // L1 哨兵分支：SplashDtoV4 存在 = v4 协议，否则 v2。
            // 这比枚举混淆类名稳：协议类和 App 版本号不是一一对应的（LuckyTool 实证）。
            val hit = FeatureLocator.findBySentinel(
                cl,
                listOf(
                    FeatureLocator.Branch(
                        "com.heytap.cdo.splash.domain.dto.v4.SplashDtoV4",
                        arrayOf("a.a.a.f64", "a.a.a.a84")
                    ),
                    FeatureLocator.Branch(null, arrayOf("a.a.a.f64", "a.a.a.a84"))
                )
            ) { c ->
                // 特征：static + 返回 boolean + 1 参（返回 null 表示不显示开屏）
                c.declaredMethods.firstOrNull {
                    Modifier.isStatic(it.modifiers) &&
                        it.returnType == java.lang.Boolean.TYPE &&
                        it.parameterTypes.size == 1
                }
            }
            hit?.let { ok(feature.id, it.detail) }
                ?: miss(feature.id, "Splash 校验方法未命中（v4/v2 哨兵与候选类都未找到）")
        }

        "market_remove_update_ads" -> {
            // 26.13.2_CN 起 processData 链路整体消失，主路径改为两个 Adapter 的
            // 未混淆方法 addDataAndNotifyChanged(List)（UI 前最后一道，与 MarketHook 一致）。
            val adapters = arrayOf(
                "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.UpdateListAdapter",
                "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.ExpUpdateListAdapter"
            )
            var hit = adapters.firstNotNullOfOrNull { name ->
                val c = classOrNull(cl, name) ?: return@firstNotNullOfOrNull null
                c.declaredMethods.firstOrNull {
                    it.name == "addDataAndNotifyChanged" &&
                        it.parameterTypes.size == 1 &&
                        List::class.java.isAssignableFrom(it.parameterTypes[0])
                }?.let { FeatureLocator.Hit(name, it.name, "adapter 签名") }
            }
            // 旧版（<=26.11.3_CN）兜底：候选类 + processData 签名
            if (hit == null) {
                hit = arrayOf("a.a.a.no2", "a.a.a.xp2", "a.a.a.ky7").firstNotNullOfOrNull { name ->
                    val c = classOrNull(cl, name) ?: return@firstNotNullOfOrNull null
                    c.declaredMethods.firstOrNull {
                        it.name == "processData" &&
                            it.parameterTypes.size == 4 &&
                            List::class.java.isAssignableFrom(it.parameterTypes[0]) &&
                            it.parameterTypes[1] == java.lang.Integer.TYPE &&
                            !Modifier.isAbstract(it.modifiers)
                    }?.let { FeatureLocator.Hit(name, it.name, "旧版 processData 签名") }
                }
            }
            // 下载页由另一个 Adapter 装配推荐卡，附记其存在性，便于升级时从探测报告看出链路是否完整。
            val downloadAdapter = classOrNull(
                cl,
                "com.heytap.market.appmanage.core.download.downloadmgr.DownloadManagerAdapter"
            )
            hit?.let {
                val detail = if (downloadAdapter != null) {
                    "${it.detail} + DownloadManagerAdapter"
                } else {
                    "${it.detail}（下载页 Adapter 缺失）"
                }
                ok(feature.id, detail)
            } ?: miss(feature.id, "addDataAndNotifyChanged / 旧版 processData 均未命中")
        }

        "market_remove_mine_ads" -> {
            val c = classOrNull(cl, "com.heytap.market.mine.MineFragment")
            if (c == null) miss(feature.id, "MineFragment 不存在")
            else {
                // 与 MarketHook 同款特征定位：void(ViewLayerWrapDto, boolean)，不依赖混淆方法名
                val m = c.declaredMethods.firstOrNull {
                    it.returnType == java.lang.Void.TYPE &&
                        it.parameterTypes.size == 2 &&
                        it.parameterTypes[0].name == "com.heytap.cdo.card.domain.dto.ViewLayerWrapDto" &&
                        it.parameterTypes[1] == java.lang.Boolean.TYPE &&
                        !Modifier.isStatic(it.modifiers)
                }
                if (m == null) miss(feature.id, "「我的」页 void(ViewLayerWrapDto,Z) 回调未命中")
                else ok(feature.id, "MineFragment.${m.name}")
            }
        }

        "market_expand_update_list" -> {
            val adapters = arrayOf(
                "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.UpdateListAdapter",
                "com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.ExpUpdateListAdapter"
            )
            // L2 主路径：类存在即可（原有逻辑）
            var hit = adapters.firstNotNullOfOrNull { name ->
                classOrNull(cl, name)?.let { FeatureLocator.Hit(it.name, null, "类名") }
            }
            // L3 增强：验证 setData(List) 及其写入的 boolean 展开标志
            // （LuckyTool 用 isMinorsMode 作指纹；这里退化为"写 boolean 字段"校验）
            if (hit != null) {
                val c = classOrNull(cl, hit.className)
                val setData = c?.declaredMethods?.firstOrNull {
                    it.name == "setData" && it.parameterTypes.size == 1 &&
                        List::class.java.isAssignableFrom(it.parameterTypes[0])
                }
                if (setData != null) {
                    val boolField = c.declaredFields.firstOrNull {
                        it.type == java.lang.Boolean.TYPE || it.type == java.lang.Boolean::class.java
                    }
                    if (boolField != null) {
                        hit = FeatureLocator.Hit(c.name, setData.name, "setData+boolean标志")
                    }
                }
            }
            hit?.let { ok(feature.id, it.detail) }
                ?: miss(feature.id, "UpdateListAdapter 未命中")
        }

        "market_remove_search_ads" -> {
            val c = classOrNull(
                cl, "com.heytap.market.search.core.fragment.home.SearchHomeCardAdapterPresenter"
            )
            if (c == null) miss(feature.id, "SearchHomeCardAdapterPresenter 不存在")
            else {
                val m = c.declaredMethods.firstOrNull {
                    it.parameterTypes.size == 2 && List::class.java.isAssignableFrom(it.parameterTypes[1])
                }
                if (m == null) miss(feature.id, "搜索页卡片装配方法未命中")
                else ok(feature.id, "SearchHomeCardAdapterPresenter.${m.name}")
            }
        }

        // ---------------- 浏览器 ----------------
        "browser_simple_mode" -> requireClass(cl, feature.id,
            "com.heytap.browser.main.home.simple.ui.SimpleFrame")

        "browser_remove_search_assist", "browser_remove_exit_button" ->
            requireClass(cl, feature.id, "com.heytap.browser.main.home.simple.ui.SimpleFrame")

        "browser_remove_search_suggest" -> requireClass(cl, feature.id,
            "com.heytap.browser.search.suggest.card.viewholder.DarkWordCard",
            "com.heytap.browser.search.input.BrowserInputComboView")

        "browser_remove_home_shortcuts" -> requireClass(cl, feature.id,
            "com.heytap.browser.browser_navi.simple.ui.SimpleHotsContainer")

        "browser_disable_notification" ->
            requireClass(cl, feature.id, "com.heytap.browser.main.home.simple.ui.SimpleFrame")

        "weather_remove_life_advice_ad" -> requireClass(cl, feature.id,
            "com.heytap.browser.webview.view.BaseWebView")

        // ---------------- 天气 ----------------
        "weather_remove_ad" -> requireClass(cl, feature.id,
            "com.oplus.weather.ad.OperationsCardAdManager",
            "com.oplus.weather.indexoperations.BannerController",
            "com.oplus.weather.main.view.itemview.OPPOFeedAdItemCreator")

        // ---------------- 桌面 ----------------
        "launcher_ram_in_recents" -> {
            val dh6 = classOrNull(cl, "dh6")
            val panel = classOrNull(cl, "com.oplus.quickstep.views.OplusClearAllPanelView")
            if (dh6 == null) miss(feature.id, "MemoryInfoManager(dh6) 不存在")
            else if (panel == null) miss(feature.id, "OplusClearAllPanelView 不存在")
            else {
                val refresh = panel.declaredMethods.firstOrNull {
                    it.name == "y" && it.parameterTypes.size == 1 &&
                        it.parameterTypes[0] == java.lang.Boolean.TYPE
                }
                if (refresh == null) miss(feature.id, "内存刷新入口 y(Z) 未命中")
                else ok(feature.id, "dh6 + ${panel.simpleName}.${refresh.name}")
            }
        }

        com.artk.tool.hook.fanqie.FanqieVipHook.FEATURE_ID -> run {
            val c = classOrNull(cl, "com.dragon.read.user.model.VipInfoModel")
                ?: return@run miss(feature.id, "VipInfoModel 未命中")
            val ctors = c.declaredConstructors.filter {
                it.parameterTypes.any { t -> t == String::class.java }
            }
            if (ctors.isEmpty()) miss(feature.id, "VipInfoModel 无含 String 参数的构造器")
            else ok(feature.id, "${c.name} 构造器 ${ctors.size} 个")
        }

        else -> Result(
            feature.id, Status.IN_APP,
            if (feature.scope == ScopeProcess.SYSTEM_SERVER || feature.scope == ScopeProcess.SYSTEM_UI) {
                "未配置探测规则"
            } else "未配置探测规则"
        )
    }

    // ---------------------------------------------------------------- 工具

    private fun ok(id: String, detail: String) = Result(id, Status.OK, detail)
    private fun miss(id: String, detail: String) = Result(id, Status.MISS, detail)

    /**
     * 类加载失败要留日志：Hook 侧能挂上但探测侧 MISS，通常是 ClassLoader 或
     * 加载时机差异，没有异常信息根本无法区分「类真没了」还是「探测拿错了 loader」。
     */
    private fun classOrNull(cl: ClassLoader, name: String): Class<*>? = try {
        Class.forName(name, false, cl)
    } catch (t: Throwable) {
        android.util.Log.w(
            "ArtkTool",
            "探测加载 $name 失败: ${t.javaClass.simpleName}: ${t.message}"
        )
        null
    }

    /** 任一候选类存在即视为可用（同一功能在不同 ROM 版本里类名不同）。 */
    private fun requireClass(cl: ClassLoader, id: String, vararg candidates: String): Result {
        for (name in candidates) {
            val c = classOrNull(cl, name) ?: continue
            return ok(id, c.name)
        }
        return miss(id, "候选类均未命中：${candidates.joinToString { it.substringAfterLast('.') }}")
    }

    /** 候选类存在且至少有一个方法（用于只需类+方法存在的场景）。 */
    private fun requireClassMethod(cl: ClassLoader, id: String, vararg candidates: String): Result {
        for (name in candidates) {
            val c = classOrNull(cl, name) ?: continue
            if (c.declaredMethods.isNotEmpty()) return ok(id, c.name)
        }
        return miss(id, "候选类/方法均未命中")
    }

    private fun noArgVoid(c: Class<*>, name: String): Method? =
        runCatching {
            c.declaredMethods.firstOrNull {
                it.name == name && it.parameterTypes.isEmpty() &&
                    it.returnType == java.lang.Void.TYPE && !Modifier.isStatic(it.modifiers)
            }?.apply { isAccessible = true }
        }.getOrNull()

    // ---------------------------------------------------------------- 持久化

    private const val PREFS = "artk_probe_prefs"
    private const val KEY_PREFIX = "probe_"
    private const val KEY_TIME_PREFIX = "probe_time_"

    /**
     * 探测数据格式版本。
     * 早期版本在 SystemUI 进程里把包名误判成 `android`，写入了 `probe_android` 脏数据，
     * 把「点击状态栏返回顶部模式」误报成不可用。升级 schema 后自动清空重来。
     */
    private const val SCHEMA = 3
    private const val KEY_SCHEMA = "probe_schema"

    fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** 数据格式升级时清空旧结果，避免脏数据继续误导用户。 */
    private fun ensureSchema(p: SharedPreferences) {
        if (p.getInt(KEY_SCHEMA, 0) == SCHEMA) return
        p.edit().clear().putInt(KEY_SCHEMA, SCHEMA).commit()
    }

    /** 保存某宿主包的探测结果（多行 `id|status|detail`）。
     *
     * ⚠️ **粘性 OK 策略**：一次 MISS 不覆盖历史 OK。
     * 实测首次注入时宿主 dex 尚未加载完（尤其商店 9 个 dex），会偶发 MISS；
     * 若直接覆盖，用户会看到明明能用的功能被误报"不可用"。
     * 只有连续 3 次 MISS 才把历史 OK 降级为 MISS（真失效）。
     */
    fun save(context: Context, packageName: String, lines: List<String>, atMillis: Long) {
        val p = prefs(context)
        val missKey = "miss_count_"

        // 先把本次结果按 id 拆开
        val incoming = lines.associate { line ->
            val parts = line.split('|', limit = 3)
            parts[0] to line
        }

        val merged = incoming.mapValues { (id, line) ->
            val statusName = line.split('|', limit = 3).getOrNull(1) ?: return@mapValues line
            val prevLine = p.getString(KEY_PREFIX + packageName, "")
                ?.split('\n')?.firstOrNull { it.startsWith("$id|") }
            val prevStatus = prevLine?.split('|', limit = 3)?.getOrNull(1)

            if (statusName == "MISS" && prevStatus == "OK") {
                val n = (p.getInt(missKey + id, 0) + 1)
                p.edit().putInt(missKey + id, n).apply()
                if (n < 3) {
                    // 连续 MISS 未达阈值：保留历史 OK，但在详情里标注
                    "$id|OK|${line.split('|', limit = 3).getOrNull(2)}（本次 MISS $n/3，保留上次 OK）"
                } else {
                    // 连续 3 次 MISS：真降级
                    line
                }
            } else {
                if (statusName != "MISS") p.edit().remove(missKey + id).apply()
                line
            }
        }.values.toList()

        p.edit()
            .putString(KEY_PREFIX + packageName, merged.joinToString("\n"))
            .putLong(KEY_TIME_PREFIX, atMillis)
            .putInt(KEY_SCHEMA, SCHEMA)
            .apply()
    }

    /** 读取所有宿主的探测结果：featureId -> Result。 */
    fun loadAll(context: Context): Map<String, Result> {
        val p = prefs(context)
        ensureSchema(p)
        val out = mutableMapOf<String, Result>()
        for (entry in p.all) {
            val key = entry.key
            if (!key.startsWith(KEY_PREFIX)) continue
            val text = entry.value as? String ?: continue
            for (line in text.split('\n')) {
                val parts = line.split('|', limit = 3)
                if (parts.size < 3) continue
                val status = runCatching { Status.valueOf(parts[1]) }.getOrNull() ?: continue
                out[parts[0]] = Result(parts[0], status, parts[2])
            }
        }
        return out
    }

    /** 按宿主包读取，避免同名功能结果在聚合视图中丢失来源。 */
    fun loadByPackage(context: Context): Map<String, List<Result>> {
        val p = prefs(context)
        ensureSchema(p)
        return p.all.mapNotNull { (key, value) ->
            if (!key.startsWith(KEY_PREFIX)) return@mapNotNull null
            val pkg = key.removePrefix(KEY_PREFIX)
            val text = value as? String ?: return@mapNotNull null
            val rows = text.lineSequence().mapNotNull { line ->
                val parts = line.split('|', limit = 3)
                if (parts.size < 3) return@mapNotNull null
                val status = runCatching { Status.valueOf(parts[1]) }.getOrNull() ?: return@mapNotNull null
                Result(parts[0], status, parts[2])
            }.toList()
            pkg to rows
        }.toMap()
    }

    fun lastProbeTime(context: Context): Long =
        prefs(context).getLong(KEY_TIME_PREFIX, 0L)
}
