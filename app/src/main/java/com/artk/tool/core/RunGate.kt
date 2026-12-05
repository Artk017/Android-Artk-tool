package com.artk.tool.core

import android.content.Context

/**
 * 运行条件总闸：模块能真正工作，必须同时满足
 *  1. 已获得 root 授权（用户主动检测通过）；
 *  2. LSPosed 已启用本模块（本进程能被注入 XposedBridge）。
 *
 * 只有 [isReady] 为 true 时，界面才展示「模块总开关」，功能开关才允许操作。
 */
object RunGate {

    fun isRootGranted(context: Context): Boolean =
        RootChecker.detectEnvironment(context) != RootChecker.Env.NONE &&
            ModulePrefs.isRootVerified(context)

    fun isModuleActive(): Boolean = ModuleStatus.detect().active

    fun isReady(context: Context): Boolean = isRootGranted(context) && isModuleActive()
}
