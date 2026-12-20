package com.artk.tool.core

import android.content.Context
import android.content.Intent

/**
 * 运行条件总闸：模块能真正工作，必须同时满足
 *  1. 已获得 root 授权（用户主动检测通过）；
 *  2. LSPosed 中该模块处于启用状态（读框架配置库判断，不依赖自注入）；
 *  3. 模块总开关处于打开状态。
 *
 * 「功能」「搜索」两个页面由总开关联动：总开关关闭时底栏只保留「首页」「设置」。
 * 「模块总开关」自身的显示条件只有 1 + 2，不能包含 3，否则关掉后就再也打不开。
 */
object RunGate {

    /** 运行条件发生变化时通知 MainActivity 重新计算底栏可见项。 */
    const val ACTION_STATE_CHANGED = "com.artk.tool.action.RUNTIME_STATE_CHANGED"

    fun notifyStateChanged(context: Context) {
        runCatching {
            context.sendBroadcast(Intent(ACTION_STATE_CHANGED).setPackage(context.packageName))
        }
    }

    /**
     * Root 是否可用。参照 LuckyTool：模块 hook 能生效本身就证明设备已 root，
     * 以 libxposed 服务连接为首选依据；服务未连（模块未激活）时用只读环境探测兜底。
     * 不再依赖 isRootVerified（UI 重构后已无设置入口，永远是 false）。
     */
    fun isRootGranted(context: Context): Boolean =
        ModulePrefs.isRemoteReady || RootChecker.detectEnvironment(context) != RootChecker.Env.NONE

    /** 模块在 LSPosed 中是否激活：以 libxposed 服务连接为准（LuckyTool 同款做法），零 root、零卡顿。 */
    fun isModuleEnabled(context: Context): Boolean = ModulePrefs.isRemoteReady

    /** LSPosed 激活状态对应的显示文案，供 UI 直接用。 */
    fun lsposedStatusLabel(): String =
        if (ModulePrefs.isRemoteReady) "已激活 · 服务已连接" else "未激活 · 请在 LSPosed 勾选本模块"

    /**
     * 功能开关是否允许操作。
     *
     * 只读已缓存状态：搜索页 / 分类详情在 onCreate/onViewCreated 同步调用本方法，
     * 若在这里触发 [LsposedState.detect] 会在主线程跑 su + 复制数据库，造成切页卡顿。
     * LSPosed 状态由 MainActivity 在后台预热并通过广播刷新，这里绝不主动探测。
     */
    fun isReady(context: Context): Boolean =
        ModulePrefs.isRemoteReady && ModulePrefs.isMasterEnabled(context)

    /**
     * 底栏「功能 / 搜索」是否可见。
     *
     * 只读已缓存的 LSPosed 状态：LSPosed 检测会在后台线程预热并广播刷新，
     * 这里同步调用 su 会造成主线程卡顿（甚至 ANR），因此绝不在主线程重新探测。
     */
    fun canUseFeatures(context: Context): Boolean =
        ModulePrefs.isRemoteReady && ModulePrefs.isMasterEnabled(context)
}
