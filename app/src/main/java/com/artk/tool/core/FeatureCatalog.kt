package com.artk.tool.core

import com.artk.tool.R

import com.artk.tool.core.CategoryEntry
import com.artk.tool.core.CategoryGroup
import com.artk.tool.core.Feasibility.NEEDS_PROBE
import com.artk.tool.core.Feasibility.NOT_APPLICABLE
import com.artk.tool.core.Feasibility.NO_INJECT
import com.artk.tool.core.Feasibility.READY
import com.artk.tool.core.ScopeProcess.BROWSER
import com.artk.tool.core.ScopeProcess.LAUNCHER
import com.artk.tool.core.ScopeProcess.MARKET
import com.artk.tool.core.ScopeProcess.PACKAGE_INSTALLER
import com.artk.tool.core.ScopeProcess.GALLERY
import com.artk.tool.core.ScopeProcess.QQ
import com.artk.tool.core.ScopeProcess.WECHAT
import com.artk.tool.core.ScopeProcess.SETTINGS
import com.artk.tool.core.ScopeProcess.SYSTEM_SERVER
import com.artk.tool.core.ScopeProcess.SYSTEM_UI
import com.artk.tool.core.ScopeProcess.TELEGRAM
import com.artk.tool.core.ScopeProcess.WEATHER
import com.artk.tool.core.ScopeProcess.FANQIE_NOVEL

/**
 * 功能清单数据源。
 *
 * 命名规范（2026-12-20 重设计）：
 *  - 分类名：2-6 字中文名词或官方应用名，按**界面域 / 组件域**划分；不用 `·` 拼接两个域，
 *    不用「杂项」「相关」兜底。只有对应独立界面/组件时才允许单功能分类（控制中心、桌面），
 *    不为凑数硬造分类。「软件相关」分组下统一按应用名分类。
 *  - 功能名：动词 + 对象，动词限定 移除 / 隐藏 / 显示 / 禁用 / 允许 / 跳过 / 强制 / 解除 /
 *    绕过 / 解锁 / 默认 / 启用 / 控制 等；必要时用「…时」带条件；全角标点，不混英文类名，
 *    不保留 LuckyTool 的「启用…显示」直译前缀；分类已说明的对象不再重复写进标题。
 *  - 页面不显示分组下方的说明小字（footer）；统计/作用域等信息不重复展示（2026-12-20 用户要求）。
 *  - `id` 是 SharedPreferences 持久化键与 Hook 分发键，重设计**不改动 id**，开关状态不丢失。
 *
 * 系统侧 9 类按界面域组织，应用侧 6 类归入「软件相关」分组；
 * 核验机 OnePlus PJZ110 / Android 17 / OPlusOS V17.0.0。
 */
object FeatureCatalog {

    /** 待开发功能开关：只渲染开关、尚未实现 Hook（verified/implemented=false，不触发重启）。 */
    private fun pending(
        id: String, title: String, summary: String, scope: ScopeProcess,
        kind: FeatureKind = FeatureKind.SETTINGS,
        modeOptions: List<String> = emptyList(),
        targetPackage: String? = null,
        requireFeatureId: String? = null,
        forceInteractive: Boolean = false
    ) = Feature(
        id = id, title = title, summary = summary,
        hookPoint = "待开发：仅开关占位，尚未实现 Hook",
        scope = scope, feasibility = NEEDS_PROBE, verified = false,
        implemented = false, kind = kind, modeOptions = modeOptions,
        targetPackage = targetPackage, requireFeatureId = requireFeatureId,
        forceInteractive = forceInteractive
    )

    val sections: List<Section> = listOf(
        // ===== 系统侧：按界面 / 组件域 =====
        Section(
            title = "状态栏",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            features = listOf(
                Feature(
                    id = "statusbar_hide_bt_icon",
                    title = "隐藏未连接的蓝牙图标",
                    summary = "蓝牙未连接时不再常驻状态栏图标",
                    hookPoint = "OplusPhoneStatusBarPolicyExImpl.updateBluetooth\$1() before",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.systemui.StatusBarRedOneHook.FEATURE_ID,
                    title = "标红状态栏时钟的「1」",
                    summary = "状态栏时钟小时位的数字 1 显示为红色",
                    hookPoint = "hook TextView.setText(CharSequence,BufferType) → 时钟控件（StatClock 等）用 proceed([带 ForegroundColorSpan 的文本]) 从源头把小时位 '1' 染红；真实时钟类是 StatClock 非 AOSP Clock",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.systemui.StatusBarAlarmIconWindowHook.FEATURE_ID,
                    title = "临近响铃时显示闹钟图标",
                    summary = "重复闹钟不再长期占用状态栏，仅在响铃前指定小时数才显示图标",
                    hookPoint = "hook StatusBarIconControllerImpl.setIconVisibility(String,boolean)：仅闹钟 slot 生效，按 AlarmManager.getNextAlarmClock().triggerTime 与当前时间差判定是否落在 N 小时窗口内，源头替换 visible 参数；30 秒周期重判定覆盖跨天/深睡/进程重启",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    modeOptions = listOf("默认", "响铃前 12 小时", "响铃前 10 小时", "响铃前 8 小时", "响铃前 6 小时")
                )
            )
        ),
        Section(
            title = "控制中心",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.systemui.ControlCenterProgressPercentHook.FEATURE_ID,
                    title = "控制中心进度条显示百分比",
                    summary = "控制中心亮度/音量滑动条上显示当前百分比，避开图标与圆角",
                    hookPoint = "hook com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar.onDraw(Canvas) after：getBackgroundRect() 取轨道，getField(\"mProgressRect\") 取填充交界，PercentTextDrawer 把文字夹在圆角与原生图标之间的安全带内，按轨道宽度自适应字号，落在浅色填充时自动改深色",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "通知栏",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            features = listOf(
                Feature(
                    id = "charge_info_notification",
                    title = "显示充电信息通知",
                    summary = "充电时常驻通知显示电压、电流、功率、电量与温度，锁屏可见",
                    hookPoint = "SystemUI 侧 ChargeInfoNotifyHook：Application.onCreate 后注册 BATTERY_CHANGED + OPlus ADDITIONAL_BATTERY_CHANGED，3 秒轮询兜底；读 level/batterycurrent/chargervoltage/chargertechnology/fast_chg_type/pps_chg_mode 实时字段，技术名按 LuckyTool StatusBarBatteryInfoNotify 映射",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                ),
                Feature(
                    id = "system_remove_developer_notification",
                    title = "移除开发者选项通知",
                    summary = "开启开发者模式后不再显示「开发者选项」常驻通知",
                    hookPoint = "NotificationManager.notify* before → 短路 id=10002；轮询 cancel 已发布的通知",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "充电显示",
            iconRes = R.drawable.ic_cat_charge,
            colorRes = R.color.cat_charge,
            features = listOf(
                Feature(
                    id = "charge_force_wattage",
                    title = "强制显示充电瓦数",
                    summary = "充电时始终显示实时功率数值",
                    hookPoint = "同 updateChargeAnim + chargeWattageLayout / chargeWattage 可见性",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.systemui.StatusBarChargeColorHook.FEATURE_ID,
                    title = "快充时显示紫色电池图标",
                    summary = "自家快充协议时状态栏电池图标紫色",
                    hookPoint = "hook LocationBasedBatteryViewModel.access\$updateChargeColor(vm) after：ChargeStateModel.superVoocCharging/wirelessVoocCharging 为真时把 vm.chargeIconColor 覆盖为系统 pps 紫色（battery_progress_bar_color_pps），普通充电/未充电放行原逻辑",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "声音与音量",
            iconRes = R.drawable.ic_cat_appinfo,
            colorRes = R.color.cat_appinfo,
            features = listOf(
                Feature(
                    id = "statusbar_mute_volume_warning",
                    title = "禁用高音量警告",
                    summary = "关闭音量过高时的系统警告与耳机保护提示",
                    hookPoint = "OplusPowerUI.start() after → 注销 mVolumeReceiver",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.systemui.VolumeBarPercentHook.FEATURE_ID,
                    title = "音量条显示百分比",
                    summary = "音量面板的音量条上显示当前百分比（非控制中心），避开图标与圆角",
                    hookPoint = "hook com.oplus.systemui.volume.OplusVolumeSeekBar.drawActiveTrack(Canvas) after：copyBackgroundRect(Rect) 取轨道，getField(\"mProgressRect\") 取填充交界，PercentTextDrawer 安全带避让 + 字号随轨道宽度缩放（缩小态自动变小、极窄省略百分号） + 自适应对比色",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "系统交互",
            iconRes = R.drawable.ic_cat_flashlight,
            colorRes = R.color.cat_flashlight,
            features = listOf(
                Feature(
                    id = "statusbar_scroll_to_top_mode",
                    title = "点击状态栏返回顶部",
                    summary = "点状态栏回到列表顶部，可选三种触发模式",
                    hookPoint = "OplusScrollToTopRusHelper.isInWhiteList before → 0/1/2",
                    scope = SYSTEM_SERVER,
                    feasibility = READY,
                    verified = false,
                    implemented = true,
                    modeOptions = listOf("默认", "禁用", "移除白名单限制")
                ),
                Feature(
                    id = "rotation_button_remove",
                    title = "移除旋转屏幕按钮",
                    summary = "不再弹出自动旋转的悬浮按钮",
                    hookPoint = "shared.rotation.FloatingRotationButton.updateDimensionResources() after → mKeyButtonView GONE",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "system_remove_usb_dialog",
                    title = "移除 USB 连接对话框",
                    summary = "连接 USB 后不再弹出模式选择框，默认进入文件传输",
                    hookPoint = "com.oplus.systemui.usb.UsbService.showUsbDialog(boolean) before → 强制 onUsbSelect(1)+changeUsbConfig(1)",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                )
            )
        ),
        Section(
            title = "安装器",
            iconRes = R.drawable.ic_cat_installer,
            colorRes = R.color.cat_installer,
            features = listOf(
                Feature(
                    id = "installer_skip_install_permission",
                    title = "跳过安装确认弹窗",
                    summary = "不显示「允许安装应用吗？」弹窗，直接安装",
                    hookPoint = "AppOpsManager.noteOpNoThrow → REQUEST_INSTALL_PACKAGES 恒返回 MODE_ALLOWED",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "installer_disable_app_detail",
                    title = "禁用安装后应用详情跳转",
                    summary = "安装完成后不跳转应用详情页",
                    hookPoint = "AppDetail 跳转判定 → 恒返回 9（跳过验证、不跳转）。安装器 17.0.1 为 x5.a(Context)，旧版为 m1.c 的 static int(Context,String)",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "installer_skip_scan",
                    title = "跳过 APK 扫描",
                    summary = "跳过安装前的安全扫描等待",
                    hookPoint = "OPlusPackageInstallerActivity 扫描判定 before → 调继续安装方法后短路（17.0.1 为 t()→B()，旧版 t2()→P2()）",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "installer_allow_downgrade",
                    title = "允许降级安装",
                    summary = "允许安装低于当前版本的软件",
                    hookPoint = "版本对话框分发器 void(int)：参数 7/8 调安装入口并短路原方法，带重入保护（17.0.1 为 S(int)→J()）",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                ),
                Feature(
                    id = "installer_more_apk_info",
                    title = "显示更多安装包信息",
                    summary = "安装界面展示包名、版本、签名等完整信息",
                    hookPoint = "ApkInfo.<init> / SourceInfo.<init> after 缓存 + ApkInfoView.loadApkInfo after 插卡片",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "installer_hide_recommendations",
                    title = "移除安装后应用推荐",
                    summary = "安装完成页不再显示“大家还喜欢”应用推荐",
                    hookPoint = "InstallAppProgress 中隐藏 install_done_suggest_A 及其标题和容器",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "桌面",
            iconRes = R.drawable.ic_cat_launcher,
            colorRes = R.color.cat_launcher,
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.launcher.LauncherRamInfoHook.FEATURE_ID,
                    title = "显示最近任务可用内存",
                    summary = "绕开出厂版本限制，在最近任务界面显示可用内存",
                    hookPoint = "MemoryInfoManager(dh6).h()V after 强制 d=true（m 被 first_api_level>34 强制 false 导致原永不显示）",
                    scope = LAUNCHER,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        // ===== 应用侧：归入「软件相关」分组 =====
        Section(
            title = "软件商店",
            iconRes = R.drawable.ic_cat_market,
            colorRes = R.color.cat_market,
            targetPackage = "com.heytap.market",
            features = listOf(
                Feature(
                    id = "market_remove_splash_ads",
                    title = "移除启动页应用推荐",
                    summary = "启动图不再展示推荐位",
                    hookPoint = "a.a.a.f64(SplashDtoV4)Z before → 恒返回 false（26.11.3_CN；旧版 a.a.a.a84）",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = "market_remove_update_ads",
                    title = "移除更新下载页推荐",
                    summary = "更新页与下载管理页的推荐卡片整块移除",
                    hookPoint = "更新页：UpdateListAdapter/ExpUpdateListAdapter.addDataAndNotifyChanged(List) 按 getCode 剔除 40065/40071/100019/7002（26.11.3_CN 及更早用 a.a.a.no2.processData，仅作兜底）；下载页：DownloadManagerAdapter 的 void(List<CardDto>) 混淆入口按运行时元素类型识别，替换为空列表，移除「下载更多美好/大家正在玩/近期预约推荐」",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = "market_remove_mine_ads",
                    title = "移除「我的」页面推荐",
                    summary = "个人中心不再插入推荐位",
                    hookPoint = "MineFragment 按签名特征定位 void(ViewLayerWrapDto, Z) 数据回调（26.13.2_CN 为 \u08B0，26.11.3_CN 为 \u08AF），从 getCards() 剔除 code=100011/155 推荐卡",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = "market_expand_update_list",
                    title = "默认展开更新列表",
                    summary = "进入更新页自动展开全部可更新应用",
                    hookPoint = "UpdateListAdapter/ExpUpdateListAdapter.ބ(List) before → 展开标记置 true",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = "market_remove_search_ads",
                    title = "移除搜索页应用推荐",
                    summary = "搜索页不再显示人气热搜、精品推荐、热门APP合集、大家正在搜，并隐藏「无更多内容」",
                    hookPoint = "SearchHomeCardAdapterPresenter 剔除 5001(按标题)/100004/100203；FooterLoadingView.showNoMoreRoot 短路",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    kind = FeatureKind.AD
                )
            )
        ),
        Section(
            title = "相册",
            iconRes = R.drawable.ic_cat_launcher,
            colorRes = R.color.cat_launcher,
            targetPackage = "com.coloros.gallery3d",
            features = listOf(
                Feature(
                    id = "gallery_remove_delete_countdown",
                    title = "移除彻底删除倒计时",
                    summary = "最近删除中点选彻底删除后可立即确认",
                    hookPoint = "hook framework 的 CountDownTimer.start()，按「直接父类为 CountDownTimer + 构造器签名 (Button, String, Resources)」识别永久删除确认框倒计时（17.24.84 为 ml7、17.31.14 为 hw8），命中时直接调用 onFinish() 让按钮立即可用并跳过 start()，保留二次确认与删除流程",
                    scope = GALLERY,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "QQ",
            iconRes = R.drawable.ic_cat_appinfo,
            colorRes = R.color.cat_market,
            targetPackage = "com.tencent.mobileqq",
            features = listOf(
                Feature(
                    id = "qq_save_favorite_emoticon",
                    title = "保存收藏表情到相册",
                    summary = "长按收藏表情后可直接保存原图到本地相册",
                    hookPoint = "Hook UniPopupPresets.a(x,...) 返回的 s 模板配置：往 List<c> 按钮追加 c(\"save\",\"保存\",…)，用动态代理包装 Function2 回调处理 save；气泡与按钮样式完全由 QQ 自己的 UniPopupHelper 渲染",
                    scope = QQ,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.qq.SaveManagedEmoticonHook.FEATURE_ID,
                    title = "保存选中的收藏表情",
                    summary = "管理页底栏批量保存已勾选的表情到相册",
                    hookPoint = "Hook FavEmosmManageActivity.doOnCreate after：往编辑模式底栏 R.id.bum 追加同款 ImageView，点击后遍历 com.tencent.mobileqq.emosm.o (BaseAdapter) 的 isChecked 项，按 path 批量写 MediaStore",
                    scope = QQ,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
        Section(
            title = "微信",
            iconRes = R.drawable.ic_cat_appinfo,
            colorRes = R.color.cat_appinfo,
            targetPackage = "com.tencent.mm",
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.wechat.AntiRevokeHook.FEATURE_ID,
                    title = "阻止消息撤回",
                    summary = "保留被撤回的原消息，并显示「XXX撤回了一条消息」提示",
                    hookPoint = "hook com.tencent.mm.storage.j9.ke(long, i9, boolean)：开关开启且 i9.getType() 为 268445456 / 285222674（撤回系统消息）时，先 i9.A1() 克隆、setMsgId(0)、j9.Dc() 插入一条新的撤回提示，再短路原 ke 让原记录保持原样；d() 后续事件照常执行（微信 8.0.81 反编译确认）",
                    scope = WECHAT,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.wechat.ShowFullMessageHook.FEATURE_ID,
                    title = "显示长消息全文",
                    summary = "长消息不再折叠成「全文」，聊天里直接显示完整内容",
                    hookPoint = "hook com.tencent.mm.ui.chatting.viewitems.mg 的 void(dg, int, t0, d, x, s0) 同签名绑定方法组（8.0.81 为 j0/k0/l0/m0，折叠逻辑在 m0）：after 从首参 dg.k 取 holder ig，把 ig.e(MMNeat7extView) 的 setMaxLines 放大到 1000、ig.f(全文 TextView) 设为 GONE、ig.g gravity 复位，等价强制走宿主「不折叠」分支（微信 8.0.81 smali 确认）",
                    scope = WECHAT,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                )
            )
        ),
        Section(
            title = "浏览器",
            iconRes = R.drawable.ic_cat_browser,
            colorRes = R.color.cat_browser,
            targetPackage = "com.heytap.browser",
            features = listOf(
                Feature(
                    id = "browser_simple_mode",
                    title = "启用浏览器简洁模式",
                    summary = "一键开关浏览器简洁模式",
                    hookPoint = "免注入：root 写 pref_setting_simple_mode=true + force-stop 浏览器",
                    scope = BROWSER,
                    feasibility = NO_INJECT,
                    verified = true,
                    implemented = true
                ),
                Feature(
                    id = BrowserNotificationController.FEATURE_ID,
                    title = "禁用浏览器通知",
                    summary = "关闭浏览器全部通知",
                    hookPoint = "免注入：root pm revoke/grant android.permission.POST_NOTIFICATIONS",
                    scope = BROWSER,
                    feasibility = NO_INJECT,
                    verified = true,
                    implemented = true,
                    requireFeatureId = BrowserSimpleModeController.FEATURE_ID
                ),
                Feature(
                    id = "browser_remove_search_assist",
                    title = "移除搜索页输入栏快捷项",
                    summary = "移除点击输入框后输入法上方的 www./m./https://、最常访问，保留无痕模式",
                    hookPoint = "g / InputCursorBar 的 textView0..3 设 GONE，textView4(无痕模式)保留",
                    scope = BROWSER,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    requireFeatureId = BrowserSimpleModeController.FEATURE_ID,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = "browser_remove_search_suggest",
                    title = "移除搜索栏内容推荐",
                    summary = "移除首页搜索栏滚动热词与搜索页搜索框下方推荐词",
                    hookPoint = "TitleBarHome.i0() 恒 false + DarkWordCard.setVisible() 恒 false",
                    scope = BROWSER,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    requireFeatureId = BrowserSimpleModeController.FEATURE_ID,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = "browser_remove_exit_button",
                    title = "移除退出简洁模式按钮",
                    summary = "简洁模式下隐藏左上角退出按钮与引导气泡",
                    hookPoint = "SimpleFrame.g0() 恒 true → G0() 隐藏 exitView，x0() 跳过引导气泡",
                    scope = BROWSER,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    requireFeatureId = BrowserSimpleModeController.FEATURE_ID
                ),
                Feature(
                    id = "browser_remove_home_shortcuts",
                    title = "移除主页快捷入口",
                    summary = "隐藏简洁模式搜索栏下方的入口",
                    hookPoint = "SimpleHotsContainer.onFinishInflate() 后整块 setVisibility(GONE)",
                    scope = BROWSER,
                    feasibility = READY,
                    verified = true,
                    implemented = true,
                    requireFeatureId = BrowserSimpleModeController.FEATURE_ID,
                    kind = FeatureKind.AD
                )
            )
        ),
        Section(
            title = "天气",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            targetPackage = "com.coloros.weather2",
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.weather.WeatherAdHook.FEATURE_ID,
                    title = "移除天气广告",
                    summary = "移除首页轮播中的广告页与信息流里的大广告卡片",
                    hookPoint = "NoticeDataUtils.createAdData 短路 TYPE_SDK_ADS 页；OPPOFeedAdItemCreator.create 返回 null",
                    scope = WEATHER,
                    feasibility = READY,
                    verified = false,
                    implemented = true,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = com.artk.tool.hook.browser.BrowserWeatherAdHook.FEATURE_ID,
                    title = "移除生活建议广告",
                    summary = "移除点击轮播卡片进入的「生活建议」H5 页面里的全部广告，只保留生活指数",
                    hookPoint = "浏览器 WebViewClient.onPageFinished → 天气详情 H5 注入 CSS 隐藏 heytapad-* 广告 + MutationObserver 持续清理",
                    scope = BROWSER,
                    feasibility = READY,
                    verified = false,
                    implemented = true,
                    kind = FeatureKind.AD
                )
            )
        ),
        Section(
            title = "Telegram",
            iconRes = R.drawable.ic_cat_ads,
            colorRes = R.color.cat_ads,
            targetPackage = "org.telegram.messenger",
            // 「读取会话列表」是工具型入口（顶部按钮读本地 cache4.db），
            // 不是需要开关的 Hook 功能，因此不放进功能列表，避免与按钮重复造成困惑。
            // ChatListHook 仍保留在代码中，供功能测试页的协议路径探测使用。
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.telegram.TelegramSpeedBoostHook.FEATURE_ID,
                    title = "绕过下载速度限制",
                    summary = "提高 Telegram 下载并行度（分块1MB/12并发），绕过客户端限速",
                    hookPoint = "f64.r() after → n=1MB, o/p=12, q=2000（FileLoadOperation.updateParams）",
                    scope = TELEGRAM,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.telegram.TelegramDownloadProgressHook.FEATURE_ID,
                    title = "显示下载进度",
                    summary = "下载时在通知栏显示进度条（文件名/速度/百分比），退出页面也能看到",
                    hookPoint = "dl3.k85.h(JJ) 下载进度回调 → 广播 → App 通知栏常驻进度",
                    scope = TELEGRAM,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                ),
                Feature(
                    id = com.artk.tool.hook.telegram.TelegramRemoveAdsHook.FEATURE_ID,
                    title = "移除频道广告",
                    summary = "拦截赞助消息请求，移除频道内 Premium 才隐藏的广告内容",
                    hookPoint = "TL_messages_getSponsoredMessages.deserializeResponse → 空响应；TL_messages_sponsoredMessages.readParams after → 清空列表",
                    scope = TELEGRAM,
                    feasibility = READY,
                    verified = false,
                    implemented = true,
                    kind = FeatureKind.AD
                ),
                Feature(
                    id = com.artk.tool.hook.telegram.TelegramNoForwardLimitHook.FEATURE_ID,
                    title = "解除拷贝和转发限制",
                    summary = "解除频道「禁止转发」限制，允许拷贝文字与转发消息",
                    hookPoint = "TLRPC\$TL_message.readParams after → noforwards=false；频道级 TL_*Full 同清",
                    scope = TELEGRAM,
                    feasibility = READY,
                    verified = false,
                    implemented = true
                )
            )
        ),
        Section(
            title = "番茄小说",
            targetPackage = "com.dragon.read",
            iconRes = R.drawable.ic_cat_ads, colorRes = R.color.cat_ads,
            features = listOf(
                Feature(
                    id = com.artk.tool.hook.fanqie.FanqieVipHook.FEATURE_ID,
                    title = "解锁本地会员权益",
                    summary = "伪装会员数据模型，解锁本地会员权益",
                    hookPoint = "三层接管：VipInfoModel 全部构造器 before 改 expireTime/leftTime=113143670061(≈5555年)、isVip=1、boolean→true、int→1000000；PrivilegeManager legacy 判定（含 isAnyVip）与 KMP 入口 x / 实现 v 的 boolean 判定统一返回 true。7.4.9.32 起 KMP 链路会绕过 native 判定，必须同时接管",
                    scope = FANQIE_NOVEL,
                    feasibility = READY,
                    verified = true,
                    implemented = true
                )
            )
        ),
    )

    /**
     * 二级分组「软件相关」：收纳第三方软件分类。
     * 组内每个软件的功能在分类页按 [FeatureKind] 再分为「广告类」「设置类」两个 Group。
     * 注意：sections 保持原样，搜索页与分类详情页仍按标题直接取用，分组只影响功能页顶层展示。
     */
    val groups: List<CategoryGroup> = listOf(
        CategoryGroup(
            title = "软件相关",
            iconRes = R.drawable.ic_cat_ads,
            colorRes = R.color.cat_ads,
            sectionTitles = listOf("软件商店", "浏览器", "天气", "Telegram", "番茄小说", "相册", "QQ", "微信")
        )
    )

    /** 该分类是否属于「软件相关」分组（用于分类页决定是否按广告类/设置类分 Group）。 */
    fun isSoftwareSection(title: String): Boolean =
        groups.any { title in it.sectionTitles }

    /** 把一个 Section 的功能按广告类 / 设置类归组，保持原有顺序。 */
    fun byKind(section: Section): List<Pair<FeatureKind, List<Feature>>> =
        FeatureKind.values().mapNotNull { kind ->
            val list = section.features.filter { it.kind == kind }
            if (list.isEmpty()) null else kind to list
        }

    /** 功能页顶层入口：被分组收纳的分类不单独出现，在原位置替换为分组入口。 */
    val topLevelEntries: List<CategoryEntry> = buildList {
        val groupedTitles = groups.flatMap { it.sectionTitles }.toSet()
        var groupsEmitted = false
        sections.forEach { section ->
            if (section.title in groupedTitles) {
                if (!groupsEmitted) {
                    groups.forEach { group ->
                        add(CategoryEntry(group.title, group.iconRes, true))
                    }
                    groupsEmitted = true
                }
            } else {
                add(CategoryEntry(section.title, section.iconRes, false))
            }
        }
    }

    /** 取分组下的子分类（保持 sections 中的原始顺序）。 */
    fun sectionsOfGroup(title: String): List<Section> {
        val group = groups.firstOrNull { it.title == title } ?: return emptyList()
        return sections.filter { it.title in group.sectionTitles }
    }

    val allFeatures: List<Feature> = sections.flatMap { it.features }

    fun totalCount(): Int = allFeatures.size

    fun readyCount(): Int = allFeatures.count { it.feasibility == READY }

    fun verifiedCount(): Int = allFeatures.count { it.verified }
}
