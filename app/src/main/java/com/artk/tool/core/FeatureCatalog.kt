package com.artk.tool.core

import com.artk.tool.R

import com.artk.tool.core.Feasibility.NEEDS_PROBE
import com.artk.tool.core.Feasibility.MODULE_ONLY
import com.artk.tool.core.Feasibility.NO_INJECT
import com.artk.tool.core.Feasibility.READY
import com.artk.tool.core.ScopeProcess.BROWSER
import com.artk.tool.core.ScopeProcess.LAUNCHER
import com.artk.tool.core.ScopeProcess.MARKET
import com.artk.tool.core.ScopeProcess.PACKAGE_INSTALLER
import com.artk.tool.core.ScopeProcess.SETTINGS
import com.artk.tool.core.ScopeProcess.SYSTEM_SERVER
import com.artk.tool.core.ScopeProcess.SYSTEM_UI

/**
 * 功能清单数据源。
 *
 * 来源：_ref/00-功能清单-总索引.md（21 项，核验机 OnePlus PJZ110 / Android 17 / OPlusOS V17.0.0）。
 * 本阶段只作为 UI 开关的渲染数据，不包含任何 Hook 逻辑。
 */
object FeatureCatalog {

    val sections: List<Section> = listOf(
        Section(
            title = "状态栏",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            subtitle = "SystemUI / system_server · 3 项",
            features = listOf(
                Feature(
                    id = "statusbar_hide_bt_icon",
                    title = "未连接蓝牙时隐藏图标",
                    summary = "蓝牙未连接时不再常驻状态栏图标",
                    hookPoint = "OplusPhoneStatusBarPolicyExImpl.updateBluetooth\$1() before",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "statusbar_mute_volume_warning",
                    title = "禁用高音量警告通知",
                    summary = "关闭音量过高时的系统警告与耳机保护提示",
                    hookPoint = "OplusPowerUI.start() after → 注销 mVolumeReceiver",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "statusbar_scroll_to_top_mode",
                    title = "点击状态栏返回顶部模式",
                    summary = "点状态栏回到列表顶部，可选三种触发模式",
                    hookPoint = "OplusScrollToTopRusHelper.isInWhiteList before → 0/1/2",
                    scope = SYSTEM_SERVER,
                    feasibility = READY,
                    verified = false,
                    modeOptions = listOf("默认", "禁用", "移除白名单限制")
                )
            )
        ),
        Section(
            title = "锁屏 · 充电",
            iconRes = R.drawable.ic_cat_charge,
            colorRes = R.color.cat_charge,
            subtitle = "SystemUI · 3 项",
            features = listOf(
                Feature(
                    id = "charge_show_technology",
                    title = "充电组件显示实际充电技术",
                    summary = "锁屏充电动画上显示真实充电技术名称",
                    hookPoint = "FrameChargeLevelAndLogoView.updateChargeAnim(OplusChargeInfo)",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "charge_force_wattage",
                    title = "充电组件强制显示瓦数",
                    summary = "充电时始终显示实时功率数值",
                    hookPoint = "同 updateChargeAnim + chargeWattageLayout / chargeWattage 可见性",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "charge_info_notification",
                    title = "通知栏显示充电信息",
                    summary = "充电时常驻通知显示电压、电流、功率、电量与温度，锁屏可见",
                    hookPoint = "免注入：app 注册 BATTERY_CHANGED + BatteryManager 发布 ongoing 通知",
                    scope = SYSTEM_UI,
                    feasibility = NO_INJECT,
                    verified = false
                )
            )
        ),
        Section(
            title = "手电筒 · 手势",
            iconRes = R.drawable.ic_cat_flashlight,
            colorRes = R.color.cat_flashlight,
            subtitle = "SystemUI / system_server · 3 项",
            features = listOf(
                Feature(
                    id = "flashlight_auto_screen_off",
                    title = "开关手电筒自动息屏",
                    summary = "打开手电筒后自动熄屏，避免误触",
                    hookPoint = "OplusFlashlightQuickAffordanceConfig.onTriggered(Expandable) intercept",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "flashlight_volume_key",
                    title = "音量键控制手电筒",
                    summary = "息屏状态下长按音量键开关手电筒",
                    hookPoint = "OplusScreenOffTorchHelper.getInstance(Context) after（oplus-services.jar）",
                    scope = SYSTEM_SERVER,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "rotation_button_remove",
                    title = "移除旋转屏幕按钮",
                    summary = "不再弹出自动旋转的悬浮按钮",
                    hookPoint = "shared.rotation.FloatingRotationButton.updateDimensionResources()",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = true
                )
            )
        ),
        Section(
            title = "安装器",
            iconRes = R.drawable.ic_cat_installer,
            colorRes = R.color.cat_installer,
            subtitle = "packageinstaller · 4 项",
            features = listOf(
                Feature(
                    id = "installer_disable_app_detail",
                    title = "禁用启动 AppDetail",
                    summary = "安装完成后不跳转应用详情页",
                    hookPoint = "字符串常量 last_time_redirecting_app_detail 定位",
                    scope = PACKAGE_INSTALLER,
                    feasibility = NEEDS_PROBE,
                    verified = false
                ),
                Feature(
                    id = "installer_skip_scan",
                    title = "跳过 APK 扫描",
                    summary = "跳过安装前的安全扫描等待",
                    hookPoint = "before：先 initiateInstall() 再 setResult(null)",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "installer_allow_downgrade",
                    title = "允许降级安装",
                    summary = "允许安装版本号低于当前已安装的 APK",
                    hookPoint = "showVersionDialog(int) 参数 7/8 → 直接走安装流程",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "installer_more_apk_info",
                    title = "显示更多安装包信息",
                    summary = "安装界面展示包名、版本、签名等完整信息",
                    hookPoint = "ApkInfo.<init> / SourceInfo.<init> + ApkInfoView.loadApkInfo",
                    scope = PACKAGE_INSTALLER,
                    feasibility = READY,
                    verified = true
                )
            )
        ),
        Section(
            title = "应用详情",
            iconRes = R.drawable.ic_cat_appinfo,
            colorRes = R.color.cat_appinfo,
            subtitle = "com.android.settings · 2 项",
            features = listOf(
                Feature(
                    id = "appinfo_show_package",
                    title = "应用详情显示包名",
                    summary = "在应用信息页直接显示包名",
                    hookPoint = "AppInfoFeature.setAppLabelAndIcon / mRootView",
                    scope = SETTINGS,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "appinfo_show_first_install",
                    title = "应用详情显示首次安装时间",
                    summary = "展示首次安装时间，而非仅更新时间",
                    hookPoint = "同上，数据取原生 firstInstallTime 字段",
                    scope = SETTINGS,
                    feasibility = READY,
                    verified = true
                )
            )
        ),
        Section(
            title = "软件商店",
            iconRes = R.drawable.ic_cat_market,
            colorRes = R.color.cat_market,
            subtitle = "com.heytap.market · 4 项",
            features = listOf(
                Feature(
                    id = "market_remove_splash_ads",
                    title = "移除启动页应用推荐",
                    summary = "启动图不再展示推荐位",
                    hookPoint = "SplashDtoV4 返回 null，或 isEmptySplash() 恒 true",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "market_remove_update_ads",
                    title = "移除更新下载页推荐",
                    summary = "更新页中的推荐卡片整块移除",
                    hookPoint = "La/a/a/xp2.processData(List,int,ps2,Context) after 清空",
                    scope = MARKET,
                    feasibility = NEEDS_PROBE,
                    verified = false
                ),
                Feature(
                    id = "market_remove_mine_ads",
                    title = "移除“我的”页面推荐",
                    summary = "个人中心不再插入推荐位",
                    hookPoint = "MineFragment.ࢯ(ViewLayerWrapDto, Z)V before",
                    scope = MARKET,
                    feasibility = READY,
                    verified = true
                ),
                Feature(
                    id = "market_expand_update_list",
                    title = "默认展开更新列表",
                    summary = "进入更新页自动展开全部可更新应用",
                    hookPoint = "addDataAndNotifyChanged(List) / 5 个 List 方法候选",
                    scope = MARKET,
                    feasibility = NEEDS_PROBE,
                    verified = false
                )
            )
        ),
        Section(
            title = "浏览器",
            iconRes = R.drawable.ic_cat_browser,
            colorRes = R.color.cat_browser,
            subtitle = "com.heytap.browser · 1 项",
            features = listOf(
                Feature(
                    id = "browser_simple_mode",
                    title = "浏览器简洁模式",
                    summary = "一键进入浏览器简洁模式（无需注入）",
                    hookPoint = "显式 Intent 拉起 BrowserPreferenceActivity + key.fragment.name",
                    scope = BROWSER,
                    feasibility = NO_INJECT,
                    verified = true
                )
            )
        ),
        Section(
            title = "系统",
            iconRes = R.drawable.ic_cat_statusbar,
            colorRes = R.color.cat_statusbar,
            subtitle = "SystemUI · 2 项",
            features = listOf(
                Feature(
                    id = "system_permission_monitor",
                    title = "显示权限监控开关",
                    summary = "让开发者选项里的「禁用系统优化」开关在中文下显示",
                    hookPoint = "免注入：Settings.Secure system_opt_enable=1，绕过 ROM 的语言限制",
                    scope = SYSTEM_UI,
                    feasibility = NO_INJECT,
                    verified = false
                ),
                Feature(
                    id = "system_remove_usb_dialog",
                    title = "移除 USB 连接对话框",
                    summary = "连接 USB 后不再弹出模式选择框，默认进入文件传输",
                    hookPoint = "com.oplus.systemui.usb.UsbService.showUsbDialog(boolean) before → 强制 onUsbSelect(1)+changeUsbConfig(1)",
                    scope = SYSTEM_UI,
                    feasibility = READY,
                    verified = false
                )
            )
        ),
        Section(
            title = "桌面",
            iconRes = R.drawable.ic_cat_launcher,
            colorRes = R.color.cat_launcher,
            subtitle = "launcher · 1 项",
            features = listOf(
                Feature(
                    id = "launcher_ram_in_recents",
                    title = "强制启用最近任务内存显示",
                    summary = "最近任务界面显示可用内存信息",
                    hookPoint = "MemoryInfoManager.displaySwitch 反射置 true + 刷新 TextView",
                    scope = LAUNCHER,
                    feasibility = MODULE_ONLY,
                    verified = true
                )
            )
        )
    )

    val allFeatures: List<Feature> = sections.flatMap { it.features }

    fun totalCount(): Int = allFeatures.size

    fun readyCount(): Int = allFeatures.count { it.feasibility == READY }

    fun verifiedCount(): Int = allFeatures.count { it.verified }
}
