package com.artk.tool.core

import android.content.Context

/**
 * 免注入功能（[Feasibility.NO_INJECT]）的开关联动分派。
 *
 * 这些功能不通过 hook 生效，UI 只写偏好不会有任何实际效果，必须调用对应
 * controller 执行 root 命令 / 系统 API。历史 bug：UI 重构时丢了这条链路，
 * 「关闭浏览器通知」开关点了只改偏好、系统权限没变，进页面又被系统状态校正回来。
 */
object FeatureControllerDispatch {

    /** 开关切换后调用；返回 true 表示已由 controller 处理（无需通用重启作用域逻辑）。 */
    fun onChanged(context: Context, feature: Feature, enabled: Boolean): Boolean {
        return when (feature.id) {
            BrowserNotificationController.FEATURE_ID -> {
                BrowserNotificationController.onToggleChanged(context, enabled)
                true
            }
            BrowserSimpleModeController.FEATURE_ID -> {
                BrowserSimpleModeController.onToggleChanged(context, enabled)
                true
            }
            ChargeInfoController.FEATURE_ID -> {
                ChargeInfoController.onToggleChanged(context, enabled)
                true
            }
            else -> false
        }
    }
}
