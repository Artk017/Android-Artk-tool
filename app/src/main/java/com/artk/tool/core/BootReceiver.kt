package com.artk.tool.core

import android.util.Log
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 开机 / 应用更新后把 App 进程拉起来一次。
 *
 * **Hook 侧不需要自启动**：LSPosed 在宿主进程（SystemUI / system_server / 安装器…）
 * 启动时会自行注入模块并调用 `ArtkEntry.onPackageLoaded`，这里不做任何事。
 *
 * 充电信息通知已改由 SystemUI 侧的 `ChargeInfoNotifyHook` 常驻发布，
 * 不再依赖 App 进程自启动。这个 receiver 现在主要用于恢复偏好连接，
 * 并清理旧版 app 侧前台服务可能残留的通知。
 *
 * `Application.onCreate` 里已经做过 init，所以这里顺带幂等补一次初始化
 * （无副作用）。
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
        SystemUpdateTasks.runIfBuildChanged(app)
        Log.i("BootReceiver", "开机/更新后自启：偏好与电池监听已就绪")
    }

    private companion object {
        /** 部分 OEM 在快速开机时发这个，而不是 BOOT_COMPLETED */
        const val ACTION_QUICKBOOT = "android.intent.action.QUICKBOOT_POWERON"
    }
}
