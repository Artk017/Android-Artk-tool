package com.artk.tool.core

import android.util.Log
import io.github.libxposed.api.XposedInterface

/**
 * LSPosed 模块侧的统一日志入口。
 *
 * 大部分 Hook 已稳定且已实机核验，每次宿主进程启动都会输出的
 * 「挂载 / 已 hook / 探测 / 接收器注册 / 宿主重启通知」等 INFO 日志
 * 会把 LSPosed 模块日志刷满，因此例行成功日志默认静音，
 * 只保留 WARN 及以上（未命中、注册失败、异常）用于排查。
 *
 * 需要临时恢复详细日志时，把 [VERBOSE] 改成 true 重新构建即可。
 * WARN 及以上（未命中、失败、异常）仍由各 Hook 直接用 xp.log 输出，不经此层。
 */
object HookLog {

    private const val VERBOSE = false
    private const val TAG = "ArtkTool"

    fun info(xp: XposedInterface, tag: String, message: String) {
        if (VERBOSE) xp.log(Log.INFO, tag, message)
    }

    fun info(xp: XposedInterface, message: String) = info(xp, TAG, message)
}
