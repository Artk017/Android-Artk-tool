package com.artk.tool.entry

import com.artk.tool.core.HookLog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.util.Log
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.Feasibility
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.browser.BrowserExitButtonHook
import com.artk.tool.hook.browser.BrowserWeatherAdHook
import com.artk.tool.hook.browser.BrowserHomeShortcutsHook
import com.artk.tool.hook.browser.BrowserSearchAssistHook
import com.artk.tool.hook.browser.BrowserSearchSuggestHook
import com.artk.tool.hook.launcher.LauncherRamInfoHook
import com.artk.tool.hook.android.CorePatchHook
import com.artk.tool.hook.android.ScrollToTopModeHook
import com.artk.tool.hook.market.MarketHook
import com.artk.tool.hook.packageinstaller.ApkInfoHook
import com.artk.tool.hook.packageinstaller.HideInstallRecommendationsHook
import com.artk.tool.hook.packageinstaller.DisableAppDetailHook
import com.artk.tool.hook.packageinstaller.OplusInstallerHook
import com.artk.tool.hook.packageinstaller.SkipInstallPermissionHook
import com.artk.tool.hook.systemui.ChargeInfoNotifyHook
import com.artk.tool.hook.systemui.ControlCenterProgressPercentHook
import com.artk.tool.hook.systemui.ChargingComponentHook
import com.artk.tool.hook.systemui.DisableHighVolumeWarningHook
import com.artk.tool.hook.systemui.RemoveDeveloperNotificationHook
import com.artk.tool.hook.systemui.RemoveRotationButtonHook
import com.artk.tool.hook.systemui.RemoveUsbConnectDialogHook
import com.artk.tool.hook.systemui.StatusBarBluetoothIconHook
import com.artk.tool.hook.systemui.StatusBarRedOneHook
import com.artk.tool.hook.systemui.StatusBarAlarmIconWindowHook
import com.artk.tool.hook.systemui.StatusBarChargeColorHook
import com.artk.tool.hook.systemui.VolumeBarPercentHook
import com.artk.tool.hook.weather.WeatherAdHook

/**
 * libxposed API 102 模块入口（对应 META-INF/xposed/java_init.list）。
 *
 * 由 LSPosed 反射实例化并 attach framework，构造器里不要做任何初始化。
 * 偏好通过 `XposedInterface.getRemotePreferences` 走 Binder 读取，
 * 与 app 侧的 `XposedService.getRemotePreferences` 是同一份数据。
 *
 * **挂载策略**：只要该包在作用域内、且功能在模块里已有实现（[FeatureCatalog]
 * 的 `implemented == true`），就无条件挂上 Hook，由 Hook 内部现读开关决定是否生效。
 * 早先的「包加载时开关为开才挂」有个硬伤：先关后开的功能永远不会补挂，
 * 用户必须重启宿主进程才能生效。改为无条件挂载后，开关切换在半秒内生效，
 * 代价由 [HookPrefs] 的 TTL 快照抵消，高频方法不会逐次走 IPC。
 */
class ArtkEntry : XposedModule() {

    private val tag = "ArtkTool"

    /** 每个宿主进程只注册一次静默探测接收器。 */
    @Volatile
    private var probeReceiverRegistered = false

    /**
     * system_server 启动早期挂载框架层 Hook。
     *
     * 之前只有 onPackageLoaded，system_server 的包加载回调太晚，
     * CorePatch 必须在框架方法被 ART 优化之前 hook，否则 checkDowngrade
     * 可能已被内联/优化导致 hook 失效。这里照抄 CorePatch N 的时机。
     */
    override fun onSystemServerStarting(param: XposedModuleInterface.SystemServerStartingParam) {
        runCatching {
            val prefs = getRemotePreferences(HookPrefs.FILE_NAME)
            if (prefs == null) {
                log(Log.WARN, tag, "system_server 偏好读取器不可用，跳过 CorePatch")
                return
            }
            CorePatchHook.apply(this, param.classLoader, prefs)
        }.onFailure {
            log(Log.WARN, tag, "onSystemServerStarting 异常: ${it.javaClass.simpleName}: ${it.message}")
        }
    }

    override fun onPackageLoaded(param: XposedModuleInterface.PackageLoadedParam) {
        val packageName = param.packageName ?: return

        // 共享的偏好读取器：宿主侧只需一份，传给各 Hook。
        val prefs = runCatching { getRemotePreferences(HookPrefs.FILE_NAME) }.getOrNull()
        if (prefs == null) {
            log(Log.WARN, tag, "偏好读取器不可用，跳过 $packageName")
            return
        }

        // 宿主进程每次被注入都通知 app 记启动戳：用户手动杀掉并重开软件后，
        // app 侧据此把「改过配置但还没重启」的待重启状态自动收敛为已生效。
        // RemotePreferences 对宿主只读，所以走广播；onPackageLoaded 太早拿不到
        // Application Context，再挂一个 Application.onCreate 兜底。
        notifyHostStarted(this, param.defaultClassLoader, packageName, prefs)

        val matched = FeatureCatalog.allFeatures.filter { feature ->
            feature.scope.packageName == packageName &&
                feature.implemented &&
                // 免注入 / 仅模块类功能跑在 app 进程，宿主里没有可挂的点
                feature.feasibility != Feasibility.NO_INJECT &&
                feature.feasibility != Feasibility.MODULE_ONLY
        }

        if (matched.isEmpty()) {
            if (HookPrefs.isScopedPackage(packageName)) {
                HookLog.info(this, tag, "$packageName: 已加载，无已实现功能")
            }
            return
        }


        HookLog.info(
            this, tag,
            "$packageName: 挂载 ${matched.size} 项 → ${matched.joinToString(", ") { it.title }}"
        )

        // 充电动画的两个目标类只挂一次（瓦数功能同时包含 updateChargeAnim / updateAllIconAndBg）。
        var chargingHookApplied = false
        for (feature in matched) {
            when (feature.id) {
                StatusBarBluetoothIconHook.FEATURE_ID ->
                    StatusBarBluetoothIconHook.apply(this, param.defaultClassLoader, prefs)
                StatusBarRedOneHook.FEATURE_ID ->
                    StatusBarRedOneHook.apply(this, param.defaultClassLoader, prefs)
                StatusBarAlarmIconWindowHook.FEATURE_ID ->
                    StatusBarAlarmIconWindowHook.apply(this, param.defaultClassLoader, prefs)
                StatusBarChargeColorHook.FEATURE_ID ->
                    StatusBarChargeColorHook.apply(this, param.defaultClassLoader, prefs)
                DisableHighVolumeWarningHook.FEATURE_ID ->
                    DisableHighVolumeWarningHook.apply(this, param.defaultClassLoader, prefs)
                ScrollToTopModeHook.FEATURE_ID ->
                    ScrollToTopModeHook.apply(this, param.defaultClassLoader, prefs)
                RemoveUsbConnectDialogHook.FEATURE_ID ->
                    RemoveUsbConnectDialogHook.apply(this, param.defaultClassLoader, prefs)
                RemoveDeveloperNotificationHook.FEATURE_ID ->
                    RemoveDeveloperNotificationHook.apply(this, param.defaultClassLoader, prefs)
                RemoveRotationButtonHook.FEATURE_ID ->
                    RemoveRotationButtonHook.apply(this, param.defaultClassLoader, prefs)
                MarketHook.FEATURE_SPLASH, MarketHook.FEATURE_UPDATE_ADS,
                MarketHook.FEATURE_MINE_ADS, MarketHook.FEATURE_EXPAND_LIST,
                MarketHook.FEATURE_SEARCH_ADS ->
                    MarketHook.apply(this, param.defaultClassLoader, prefs)
                BrowserExitButtonHook.FEATURE_ID ->
                    BrowserExitButtonHook.apply(this, param.defaultClassLoader, prefs)
                BrowserHomeShortcutsHook.FEATURE_ID ->
                    BrowserHomeShortcutsHook.apply(this, param.defaultClassLoader, prefs)
                BrowserSearchSuggestHook.FEATURE_ID ->
                    BrowserSearchSuggestHook.apply(this, param.defaultClassLoader, prefs)
                BrowserSearchAssistHook.FEATURE_ID ->
                    BrowserSearchAssistHook.apply(this, param.defaultClassLoader, prefs)
                BrowserWeatherAdHook.FEATURE_ID ->
                    BrowserWeatherAdHook.apply(this, param.defaultClassLoader, prefs)
                WeatherAdHook.FEATURE_ID ->
                    WeatherAdHook.apply(this, param.defaultClassLoader, prefs)
                LauncherRamInfoHook.FEATURE_ID ->
                    LauncherRamInfoHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.telegram.ChatListHook.FEATURE_ID ->
                    com.artk.tool.hook.telegram.ChatListHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.telegram.TelegramNoForwardLimitHook.FEATURE_ID -> {
                    com.artk.tool.hook.telegram.TelegramNoForwardLimitHook.apply(this, param.defaultClassLoader, prefs)
                    com.artk.tool.hook.telegram.TelegramForwardUiHook.apply(this, param.defaultClassLoader, prefs)
                }
                com.artk.tool.hook.telegram.TelegramRemoveAdsHook.FEATURE_ID ->
                    com.artk.tool.hook.telegram.TelegramRemoveAdsHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.telegram.TelegramDownloadProgressHook.FEATURE_ID ->
                    com.artk.tool.hook.telegram.TelegramDownloadProgressHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.telegram.TelegramSpeedBoostHook.FEATURE_ID ->
                    com.artk.tool.hook.telegram.TelegramSpeedBoostHook.apply(this, param.defaultClassLoader, prefs)
                DisableAppDetailHook.FEATURE_ID ->
                    DisableAppDetailHook.apply(this, param.defaultClassLoader, prefs)
                OplusInstallerHook.FEATURE_SKIP_SCAN, OplusInstallerHook.FEATURE_ALLOW_DOWNGRADE ->
                    OplusInstallerHook.apply(this, param.defaultClassLoader, prefs)
                ApkInfoHook.FEATURE_ID ->
                    ApkInfoHook.apply(this, param.defaultClassLoader, prefs)
                HideInstallRecommendationsHook.FEATURE_ID ->
                    HideInstallRecommendationsHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.gallery.RemoveDeleteCountdownHook.FEATURE_ID ->
                    com.artk.tool.hook.gallery.RemoveDeleteCountdownHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.qq.SaveFavoriteEmoticonHook.FEATURE_ID -> {
                    com.artk.tool.hook.qq.SaveFavoriteEmoticonHook.apply(this, param.defaultClassLoader, prefs)
                    // 同一开关的另一入口：表情放大后长按的「分享至」面板
                    com.artk.tool.hook.qq.SaveSharePanelEmoticonHook.apply(this, param.defaultClassLoader, prefs)
                }
                com.artk.tool.hook.qq.SaveManagedEmoticonHook.FEATURE_ID ->
                    com.artk.tool.hook.qq.SaveManagedEmoticonHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.wechat.AntiRevokeHook.FEATURE_ID ->
                    com.artk.tool.hook.wechat.AntiRevokeHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.wechat.ShowFullMessageHook.FEATURE_ID ->
                    com.artk.tool.hook.wechat.ShowFullMessageHook.apply(this, param.defaultClassLoader, prefs)
                SkipInstallPermissionHook.FEATURE_ID ->
                    SkipInstallPermissionHook.apply(this, param.defaultClassLoader, prefs)
                com.artk.tool.hook.fanqie.FanqieVipHook.FEATURE_ID ->
                    com.artk.tool.hook.fanqie.FanqieVipHook.apply(this, param.defaultClassLoader, prefs)
                ChargeInfoNotifyHook.FEATURE_ID ->
                    ChargeInfoNotifyHook.apply(this, prefs)
                ControlCenterProgressPercentHook.FEATURE_ID ->
                    ControlCenterProgressPercentHook.apply(this, param.defaultClassLoader, prefs)
                VolumeBarPercentHook.FEATURE_ID ->
                    VolumeBarPercentHook.apply(this, param.defaultClassLoader, prefs)
                ChargingComponentHook.FEATURE_WATTAGE ->
                    if (!chargingHookApplied) {
                        chargingHookApplied = true
                        ChargingComponentHook.apply(this, param.defaultClassLoader, prefs)
                    }
            }
        }
    }

    companion object {
        @Volatile
        private var hostStartSent = false
    }

    /**
     * onPackageLoaded 发生在 Application 创建之前，这时通常拿不到 Context。
     * 先试一次反射；无论成功与否都挂 Application.onCreate 兜底，进程内只发一次。
     */
    private fun notifyHostStarted(
        xp: XposedInterface,
        classLoader: ClassLoader,
        packageName: String,
        prefs: SharedPreferences
    ) {
        sendHostStarted(currentApplication(), packageName)
        reportProbe(classLoader, packageName, currentApplication())

        runCatching {
            val appClass = Class.forName("android.app.Application", false, classLoader)
            val onCreate = appClass.getDeclaredMethod("onCreate")
            xp.hook(onCreate).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                val ctx = chain.thisObject as? Context
                sendHostStarted(ctx, packageName)
                // onCreate 后 Context 才可靠，探测放在这里保证能发广播
                reportProbe(classLoader, packageName, ctx)
                // 充电信息通知改挂 SystemUI 进程（LuckyTool 同款思路），开机后必定常驻
                if (packageName == "com.android.systemui") {
                    ctx?.let { ChargeInfoNotifyHook.install(it, prefs) }
                }
                // 注册静默探测接收器：app 请求时在本进程内做纯反射探测，
                // 不 force-stop、不 am start、不抢前台（见 ProbeRunner.detectSilent）
                if (ctx != null && !probeReceiverRegistered) {
                    probeReceiverRegistered = true
                    registerProbeReceiver(ctx, classLoader, packageName)
                }
                result
            }
        }.onFailure { log(Log.WARN, tag, "宿主启动通知 Hook 注册失败: ${it.message}") }
    }

    /**
     * 在宿主进程内探测本包各功能的 Hook 点是否可定位，并广播回 app。
     * 探测纯反射、零副作用，即使全部 MISS 也不会影响宿主。
     *
     * ⚠️ 必须用**真实进程名**而不是 LSPosed 给的 packageName：
     * 实测出现过 SystemUI 进程被报成 `android` 的情况，结果拿着 SystemUI 的
     * ClassLoader 去探测 `com.android.server.*`，必然全 MISS，把本来正常的功能
     * 误报成「不可用」。用 Application.getProcessName() 校正后才可靠。
     */
    private fun reportProbe(classLoader: ClassLoader, packageName: String, context: Context?) {
        if (context == null) return

        val realProcess = runCatching {
            android.app.Application.getProcessName()
        }.getOrNull()?.takeIf { it.isNotBlank() } ?: packageName

        // 进程名与目标包不一致 → 这次注入拿到的 ClassLoader 不属于该包，跳过
        if (realProcess != packageName) {
            HookLog.info(this, tag, "跳过探测：当前进程 $realProcess ≠ 目标包 $packageName")
            return
        }

        // ⚠️ 必须延迟：Application.onCreate 时宿主的次要 dex 往往还没加载完，
        // 像软件商店的 a.a.a.no2（在 classes7.dex）会被误判成「类不存在」→ 误报不可用。
        // 等 2.5 秒后类加载完毕再探测，结果才准确。
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            doProbe(classLoader, packageName, context)
        }, 2500)
    }

    /**
     * 在宿主进程注册静默探测接收器。
     *
     * app 侧发一条 [HookPrefs.ACTION_REQUEST_PROBE] 广播，正在运行的宿主进程收到后
     * 直接在**本进程内**做一次纯反射探测并回传结果——全程不杀进程、不启动 Activity、
     * 不抢前台，用户无任何感知。这就是静默检测的核心。
     *
     * 只响应交给本包的请求（extra 指定 target），避免一条广播让所有宿主重复探测。
     */
    private fun registerProbeReceiver(ctx: Context, classLoader: ClassLoader, packageName: String) {
        runCatching {
            val receiver = object : android.content.BroadcastReceiver() {
                override fun onReceive(c: Context, intent: Intent) {
                    val target = intent.getStringExtra(HookPrefs.EXTRA_HOST_PACKAGE)
                    // 未指定目标 = 广播给所有；指定了则只让对应进程响应
                    if (target != null && target != packageName) return
                    // token 校验：只接受来自本模块 app 的请求
                    if (intent.getStringExtra("token") != HookPrefs.HOST_START_TOKEN) return
                    HookLog.info(this@ArtkEntry, tag, "$packageName: 收到静默探测请求")
                    doProbe(classLoader, packageName, c)
                }
            }
            val filter = android.content.IntentFilter(HookPrefs.ACTION_REQUEST_PROBE)
            androidx.core.content.ContextCompat.registerReceiver(
                ctx,
                receiver,
                filter,
                androidx.core.content.ContextCompat.RECEIVER_EXPORTED
            )
            HookLog.info(this, tag, "$packageName: 静默探测接收器已注册")
        }.onFailure {
            log(Log.WARN, tag, "$packageName: 注册静默探测接收器失败: ${it.message}")
        }
    }

    private fun doProbe(classLoader: ClassLoader, packageName: String, context: Context) {
        val results = runCatching {
            com.artk.tool.core.FeatureProbe.probePackage(packageName, classLoader)
        }.getOrElse {
            log(Log.WARN, tag, "$packageName: 探测异常 ${it.message}")
            return
        }
        if (results.isEmpty()) return

        val okCount = results.count { it.status == com.artk.tool.core.FeatureProbe.Status.OK }
        HookLog.info(this, tag, "$packageName: 探测 ${results.size} 项，可用 $okCount 项")

        val lines = results.map { it.encode() }
        runCatching {
            context.sendBroadcast(
                Intent(HookPrefs.ACTION_PROBE_RESULT)
                    .setPackage(HookPrefs.MODULE_PACKAGE)
                    .putExtra(HookPrefs.EXTRA_HOST_PACKAGE, packageName)
                    .putStringArrayListExtra(HookPrefs.EXTRA_PROBE_LINES, ArrayList(lines))
                    .putExtra(HookPrefs.EXTRA_PROBE_TIME, System.currentTimeMillis())
                    .putExtra("token", HookPrefs.HOST_START_TOKEN)
            )
        }.onFailure { log(Log.WARN, tag, "探测结果回传失败: ${it.message}") }
    }

    private fun sendHostStarted(context: Context?, packageName: String) {
        if (context == null || hostStartSent) return
        hostStartSent = true
        // 同样用真实进程名校正，避免 SystemUI 的启动被记到 android 名下
        val realProcess = runCatching {
            android.app.Application.getProcessName()
        }.getOrNull()?.takeIf { it.isNotBlank() } ?: packageName
        if (realProcess != packageName) return
        runCatching {
            context.sendBroadcast(
                Intent(HookPrefs.ACTION_HOST_STARTED)
                    .setPackage(HookPrefs.MODULE_PACKAGE)
                    .putExtra(HookPrefs.EXTRA_HOST_PACKAGE, packageName)
                    .putExtra("token", HookPrefs.HOST_START_TOKEN)
            )
            HookLog.info(this, tag, "已通知 app：宿主 $packageName 重启")
        }.onFailure { log(Log.WARN, tag, "宿主启动通知发送失败: ${it.message}") }
    }

    /** 宿主进程的 Application Context（onPackageLoaded 阶段可能为空，故有 onCreate 兜底）。 */
    private fun currentApplication(): Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val current = runCatching { at.getMethod("currentApplication").invoke(null) }.getOrNull()
        if (current is Context) return@runCatching current
        val thread = at.getMethod("currentActivityThread").invoke(null)
        val field = at.getDeclaredField("mInitialApplication")
        field.isAccessible = true
        field.get(thread) as? Context
    }.getOrNull()
}
