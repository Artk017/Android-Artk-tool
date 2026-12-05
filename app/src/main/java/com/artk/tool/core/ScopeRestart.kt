package com.artk.tool.core

import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.artk.tool.R
import com.artk.tool.ui.ArtkDialog
import com.google.android.material.snackbar.Snackbar

/**
 * 作用域重启。
 *
 * 判定依据是「功能当前值与宿主已生效值不同」，而不是「谁点过开关」——因此：
 *  - 只有真正需要重启的作用域会被列出、被重启，不需要的不会跟着重启；
 *  - 把开关改回原值后，该功能自动不再需要重启，黄色标题随之消失；
 *  - 同一作用域里没动过的功能，不会因为别的功能改过而一起标黄。
 *
 * system_server（android）：软重启（ksud soft-reboot），等价重启 framework；
 * 其它 scope：force-stop 对应包；SystemUI 用 killall 更彻底（含子进程）。
 */
object ScopeRestart {

    /** 重启作用域完成后广播，页面据此刷新黄色标题与重启按钮可见性 */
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

    private fun featuresOf(scopes: Collection<ScopeProcess>): List<Feature> =
        FeatureCatalog.allFeatures.filter { it.scope in scopes }

    /** 需要重启的作用域（由配置值差异推导，顺序固定）。 */
    fun pendingScopes(context: Context): List<ScopeProcess> = ModulePrefs.dirtyScopes(context)

    /** 是否还有作用域需要重启——决定顶栏按钮是否显示。 */
    fun hasPending(context: Context): Boolean = ModulePrefs.hasDirty(context)

    /**
     * 重启指定作用域，并把该作用域下功能的当前值记为已生效。
     * 未授权时直接返回 false 且**不**动基线：没真正重启，提示必须留着。
     */
    fun restart(
        context: Context, scope: ScopeProcess, anchor: android.view.View, onDone: () -> Unit = {}
    ): Boolean {
        if (!RunGate.isRootGranted(context)) return false
        ModulePrefs.markApplied(context, featuresOf(listOf(scope)))
        onDone()
        context.sendBroadcast(Intent(ACTION_RESTART_DONE).setPackage(context.packageName))
        Snackbar.make(anchor, "正在重启 ${scope.label} 作用域…", Snackbar.LENGTH_SHORT).show()
        Thread { RootShell.exec(commandFor(scope), timeoutSeconds = 5) }.start()
        return true
    }

    /** 一次性重启全部「确实需要重启」的作用域；不需要的不在列表里，也不会被执行。 */
    fun restartAll(
        context: Context, anchor: android.view.View, onDone: () -> Unit = {}
    ): Boolean {
        val scopes = pendingScopes(context)
        if (scopes.isEmpty()) {
            Toast.makeText(context, R.string.scope_restart_none_pending, Toast.LENGTH_SHORT).show()
            return false
        }
        if (!RunGate.isRootGranted(context)) return false
        ModulePrefs.markApplied(context, featuresOf(scopes))
        // system_server 放最后（重启 framework 会带走其它进程）
        val ordered = scopes.filter { it != ScopeProcess.SYSTEM_SERVER } +
            scopes.filter { it == ScopeProcess.SYSTEM_SERVER }
        val script = ordered.joinToString("; ") { commandFor(it) }
        onDone()
        context.sendBroadcast(Intent(ACTION_RESTART_DONE).setPackage(context.packageName))
        Snackbar.make(anchor, "正在重启 ${ordered.size} 个待重启作用域…", Snackbar.LENGTH_SHORT).show()
        Thread { RootShell.exec(script, timeoutSeconds = 8) }.start()
        return true
    }

    /**
     * 重启入口（分类页 / 主界面顶栏共用）：只列需要重启的作用域，
     * 底部「重启」= 一次性重启全部，点某一项 = 只重启那一个。
     */
    fun showPending(
        context: Context,
        anchor: android.view.View,
        onDone: () -> Unit = {}
    ) {
        val scopes = pendingScopes(context)
        if (scopes.isEmpty()) {
            Toast.makeText(context, R.string.scope_restart_none_pending, Toast.LENGTH_SHORT).show()
            return
        }
        ArtkDialog.showItemsWithAction(
            context = context,
            title = context.getString(R.string.scope_restart_title),
            items = scopes.map { it.label }.toTypedArray(),
            actionLabel = context.getString(R.string.scope_restart_now),
            onAction = {
                if (!restartAll(context, anchor, onDone)) {
                    Toast.makeText(context, R.string.root_required_title, Toast.LENGTH_SHORT).show()
                }
            },
            onPick = { index ->
                if (!restart(context, scopes[index], anchor, onDone)) {
                    Toast.makeText(context, R.string.root_required_title, Toast.LENGTH_SHORT).show()
                }
            }
        )
    }
}
