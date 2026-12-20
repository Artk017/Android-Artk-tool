package com.artk.tool.core

import android.app.NotificationManager
import android.content.Context

/**
 * 充电信息通知的 app 侧兼容入口。
 *
 * 通知已改为在 SystemUI 进程由 `ChargeInfoNotifyHook` 发布（与 LuckyTool 同款常驻方式），
 * 这里只保留两件事：
 *  1. 清掉旧版 app 进程前台服务留下的通知，避免升级后两条「充电信息」并存；
 *  2. 给 `FeatureControllerDispatch` / `BootReceiver` 一个稳定的调用入口。
 */
object ChargeInfoController {

    const val FEATURE_ID = "charge_info_notification"
    const val NOTIFICATION_ID = 20261205

    /** 旧实现由 ArtkApp.onCreate / BootReceiver 调用；现在只做一次清理。 */
    fun init(context: Context) {
        cancel(context)
    }

    /** 开关切换由 UI 调用；SystemUI 侧轮询会在 3 秒内自行收敛。 */
    fun onToggleChanged(context: Context, enabled: Boolean) {
        if (!enabled) cancel(context)
    }

    private fun cancel(context: Context) {
        (context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager)
            ?.cancel(NOTIFICATION_ID)
    }
}
