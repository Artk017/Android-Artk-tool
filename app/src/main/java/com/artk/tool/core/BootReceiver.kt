package com.artk.tool.core

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 开机 / 应用更新后把 App 进程拉起来一次。
 *
 * **Hook 侧不需要自启动**：LSPosed 在宿主进程（SystemUI / system_server / 安装器…）
 * 启动时会自行注入模块并调用 `ArtkEntry.onPackageLoaded`，这里不做任何事。
 *
 * 这个 receiver 只为「跑在 App 进程里」的功能服务：充电信息通知需要常驻
 * BATTERY_CHANGED 监听并在充电时发通知，而 App 进程不启动就完全不会执行。
 *
 * `Application.onCreate` 里已经做过 init，所以这里主要是**触发进程启动**，
 * 顺带幂等地补一次初始化（`init` 内部有 registered 标记，重复调用无副作用）。
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            ACTION_QUICKBOOT -> Unit
            else -> return
        }
        val app = context.applicationContext
        ModulePrefs.init(app)
        ChargeInfoController.init(app)
        AppLog.i("BootReceiver", "开机/更新后自启：偏好与电池监听已就绪")
    }

    private companion object {
        /** 部分 OEM 在快速开机时发这个，而不是 BOOT_COMPLETED */
        const val ACTION_QUICKBOOT = "android.intent.action.QUICKBOOT_POWERON"
    }
}
