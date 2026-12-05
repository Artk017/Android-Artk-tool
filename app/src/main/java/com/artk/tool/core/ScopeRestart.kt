package com.artk.tool.core

import android.content.Context
import android.widget.Toast
import com.artk.tool.R
import com.artk.tool.ui.ArtkDialog
import com.google.android.material.snackbar.Snackbar

/**
 * 作用域快捷重启：注入类功能改动后需重启对应宿主进程才生效。
 *
 * - system_server（android）：软重启（ksud soft-reboot），等价重启 framework
 * - 其它 scope：force-stop 对应包；SystemUI 用 killall 更彻底（含子进程）
 */
object ScopeRestart {

    /** 重启作用域完成后广播，所有功能列表刷新以清除黄色标题 */
    const val ACTION_RESTART_DONE = "com.artk.tool.action.RESTART_DONE"

    /** 单作用域重启命令 */
    private fun commandFor(scope: ScopeProcess): String = when (scope) {
        ScopeProcess.SYSTEM_SERVER ->
            "if [ -x /data/adb/ksud ]; then /data/adb/ksud soft-reboot; " +
                "elif [ -x /data/adb/ksu/bin/ksud ]; then /data/adb/ksu/bin/ksud soft-reboot; " +
                "else /system/bin/svc power reboot || /system/bin/reboot; fi"
        ScopeProcess.SYSTEM_UI -> "killall com.android.systemui"
        else -> "am force-stop ${scope.packageName}"
    }

    /** 重启指定作用域；返回命令是否提交成功 */
    fun restart(
        context: Context, scope: ScopeProcess, anchor: android.view.View, onDone: () -> Unit = {}
    ): Boolean {
        // 用户已表达重启意图：无论 root 是否就绪都清除待重启标记，
        // 避免重启失败/未授权时标题仍黄、反复提示。
        ModulePrefs.clearAllPendingRestart()
        onDone()
        context.sendBroadcast(android.content.Intent(ACTION_RESTART_DONE).setPackage(context.packageName))
        if (!RunGate.isRootGranted(context)) return false
        Snackbar.make(anchor, "正在重启 ${scope.label} 作用域…", Snackbar.LENGTH_SHORT).show()
        Thread { RootShell.exec(commandFor(scope), timeoutSeconds = 5) }.start()
        return true
    }

    /** 一键重启所有待重启作用域：合并为一条命令一次性执行 */
    fun restartAllPending(
        context: Context, anchor: android.view.View, onDone: () -> Unit = {}
    ): Boolean {
        val pending = ModulePrefs.getPendingRestart()
        if (pending.isEmpty()) {
            Toast.makeText(context, R.string.scope_restart_none_pending, Toast.LENGTH_SHORT).show()
            return false
        }
        // system_server 放最后（重启 framework 会带走其它进程）
        val scopes = ScopeProcess.entries.filter { it.prefKey in pending }
        val ordered = scopes.filter { it != ScopeProcess.SYSTEM_SERVER } +
            scopes.filter { it == ScopeProcess.SYSTEM_SERVER }
        val script = ordered.joinToString("; ") { commandFor(it) }
        // 先清标记再判断是否 root，避免"重启了仍提示"
        ModulePrefs.clearAllPendingRestart()
        onDone()
        context.sendBroadcast(android.content.Intent(ACTION_RESTART_DONE).setPackage(context.packageName))
        if (!RunGate.isRootGranted(context)) return false
        Snackbar.make(anchor, "正在重启 ${ordered.size} 个待重启作用域…", Snackbar.LENGTH_SHORT).show()
        Thread { RootShell.exec(script, timeoutSeconds = 8) }.start()
        return true
    }

    /** 当前待重启的作用域（按枚举顺序，天然去重）。 */
    fun pendingScopes(): List<ScopeProcess> {
        val pending = ModulePrefs.getPendingRestart()
        return ScopeProcess.entries.filter { it.prefKey in pending }
    }

    /** 顶栏按钮是否该出现——只在有作用域确实需要重启时才显示。 */
    fun hasPending(): Boolean = ModulePrefs.getPendingRestart().isNotEmpty()

    /**
     * 顶栏重启入口：只列出**确实需要重启**的作用域，不需要的不出现、也不会被重启。
     *
     * 底部「重启」= 一次性重启全部待重启作用域；点列表里某一项 = 只重启那一个。
     */
    fun showPending(
        context: Context,
        anchor: android.view.View,
        onDone: () -> Unit = {}
    ) {
        val pending = pendingScopes()
        if (pending.isEmpty()) {
            Toast.makeText(context, R.string.scope_restart_none_pending, Toast.LENGTH_SHORT).show()
            return
        }
        ArtkDialog.showItemsWithAction(
            context = context,
            title = context.getString(R.string.scope_restart_title),
            items = pending.map { it.label }.toTypedArray(),
            actionLabel = context.getString(R.string.scope_restart_now),
            onAction = {
                if (!restartAllPending(context, anchor, onDone)) {
                    Toast.makeText(context, R.string.root_required_title, Toast.LENGTH_SHORT).show()
                }
            },
            onPick = { index ->
                if (!restart(context, pending[index], anchor, onDone)) {
                    Toast.makeText(context, R.string.root_required_title, Toast.LENGTH_SHORT).show()
                }
            }
        )
    }
}
