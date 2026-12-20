package com.artk.tool.core

import android.content.Context
import android.content.Intent
import android.widget.Toast
import android.util.Log
import com.artk.tool.R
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

    /** 常规软件运行态缓存：进入分类页时静默探测一次，改设置时直接读，避免每次跑 root。 */
    private val runningCache = java.util.concurrent.ConcurrentHashMap<String, Boolean>()

    /** pidof 实际检测（只在后台线程调用）。 */
    private fun probeRunning(scope: ScopeProcess): Boolean {
        if (scope.isSystem) return true
        val out = runCatching { RootShell.exec("pidof ${scope.packageName}", timeoutSeconds = 3) }.getOrNull()
        return !out.isNullOrBlank() && out.trim().split(Regex("\\s+")).all { it.toLongOrNull() != null }
    }

    /**
     * 进入常规软件分类页时调用：后台静默探测一次运行态并缓存。
     * 这样改设置时无需再跑 root 命令，也不会卡顿。
     */
    fun probeRunningStateAsync(scope: ScopeProcess, onDone: ((Boolean) -> Unit)? = null) {
        if (scope.isSystem) return
        Thread {
            val running = probeRunning(scope)
            runningCache[scope.packageName] = running
            Log.i("ScopeRestart", "静默检测 ${scope.label} 运行态: $running")
            onDone?.invoke(running)
        }.start()
    }

    /** 常规软件（商店/浏览器/天气/桌面/Telegram）改设置后的处理：
     *  - 未运行：直接标记已生效，不提示（下次启动自然注入）；
     *  - 运行中：立即 force-stop 重启注入，不提示。
     * 系统级应用不调用本方法，保持现有「提示重启作用域」逻辑。
     */
    fun handleRegularAppChange(context: Context, scope: ScopeProcess): Boolean {
        if (scope.isSystem) return false
        // 优先读缓存（进页面时已静默探测）；没有缓存才同步兜底探测
        val running = runningCache[scope.packageName] ?: probeRunning(scope).also {
            runningCache[scope.packageName] = it
        }
        ModulePrefs.markApplied(context, featuresOf(listOf(scope)))
        if (running) {
            Thread { RootShell.exec(commandFor(scope), timeoutSeconds = 5) }.start()
            android.widget.Toast.makeText(context.applicationContext, "正在重启 ${scope.label} 以应用设置", android.widget.Toast.LENGTH_SHORT).show()
        } else {
            Log.i("ScopeRestart", "${scope.label} 未运行，配置将在下次启动时生效")
        }
        context.sendBroadcast(Intent(ACTION_RESTART_DONE).setPackage(context.packageName))
        return true
    }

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
}
