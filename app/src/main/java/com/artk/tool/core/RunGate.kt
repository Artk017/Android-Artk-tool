package com.artk.tool.core

import android.content.Context

/**
 * 运行条件总闸：模块能真正工作，必须同时满足
 *  1. 已获得 root 授权（用户主动检测通过）；
 *  2. LSPosed 中该模块处于启用状态（读框架配置库判断，不依赖自注入）。
 *
 * 只有 [isReady] 为 true 时，界面才展示「模块总开关」，功能开关才允许操作。
 */
object RunGate {

    fun isRootGranted(context: Context): Boolean =
        RootChecker.detectEnvironment(context) != RootChecker.Env.NONE &&
            ModulePrefs.isRootVerified(context)

    /** 模块在 LSPosed 中是否启用；内部有 30s 缓存，避免频繁 su */
    fun isModuleEnabled(context: Context): Boolean =
        LsposedState.detect(context).enabled

    fun isReady(context: Context): Boolean =
        isRootGranted(context) && isModuleEnabled(context)
}
