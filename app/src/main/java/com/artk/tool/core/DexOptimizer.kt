package com.artk.tool.core

import android.content.Context
import android.widget.Toast

/**
 * 强制重新优化 dex —— 照抄 LuckyTool 的 RestartMenuUtils.optimizeApps。
 *
 * ## 原理
 * Android 应用安装/升级时会把 dex 编译成 ART 机器码（oat），结果缓存在
 * `/data/app/<pkg>/oat/` 和 profile 文件里。Hook 框架注入、模块升级或系统大版本更新后，
 * 旧缓存可能失效，导致方法被内联/优化掉、Hook 挂不上。强制重新编译可以刷新这些产物。
 *
 * LuckyTool 的实现（`PackagesService$...onBind$1.performDexOptMode`）：
 *  - SDK >= 37：`cmd package compile -f -m <mode> <pkg>`（root shell）
 *  - SDK < 37：`IPackageManager.performDexOptMode(...)`（Hidden API）
 *
 * 我们是 root shell 直接跑命令，SDK 37 这条就够用，不依赖 Hidden API。
 *
 * 参数 `-m` 取系统属性 `pm.dexopt.install`，默认 `speed-profile`，与系统安装时一致。
 *
 * ## ⚠️ 重要：compile 不能修复 Hook 点失效
 * `pm compile` 只重建 ART 机器码（oat），解决「方法被内联导致 hook 挂不上」。
 * 但应用版本升级后方法名变化（如浏览器 i0→j0）导致的失效，compile 无能为力——
 * 那需要更新 Hook 点映射（见 _ref/version_db/）。
 * 因此本实现在重编译后额外 force-stop 宿主进程，让模块重新注入并重新定位 Hook。
 */
object DexOptimizer {
    const val ACTION_PROGRESS = "com.artk.tool.action.DEX_PROGRESS"
    const val ACTION_FINISHED = "com.artk.tool.action.DEX_FINISHED"
    const val EXTRA_DONE = "done"
    const val EXTRA_TOTAL = "total"
    const val EXTRA_LABEL = "label"
    const val EXTRA_SUCCESS = "success"
    data class Snapshot(val active: Boolean, val done: Int, val total: Int, val label: String, val success: Int)
    private const val TASK_PREFS = "feature_test_dex_task"

    fun snapshot(context: Context): Snapshot {
        val p = context.applicationContext.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE)
        return Snapshot(p.getBoolean("active", false), p.getInt("done", 0), p.getInt("total", 0),
            p.getString("label", "") ?: "", p.getInt("success", 0))
    }

    fun packageResults(context: Context): Map<String, Boolean> {
        val p = context.applicationContext.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE)
        return p.all.mapNotNull { (key, value) ->
            if (!key.startsWith("result_")) null else (key.removePrefix("result_") to (value as? Boolean ?: return@mapNotNull null))
        }.toMap()
    }

    private fun saveSnapshot(context: Context, active: Boolean, done: Int, total: Int, label: String, success: Int = 0) {
        context.applicationContext.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE).edit()
            .putBoolean("active", active).putInt("done", done).putInt("total", total)
            .putString("label", label).putInt("success", success).apply()
    }

    /**
     * 后台批量优化指定包。全程用独立 su 进程，不依赖 app 存活。
     *
     * @param packages 要优化的包名列表（通常是作用域包）
     * @param onResult 每包结果回调 (包名, 是否成功)，非主线程
     */
    fun optimize(
        context: Context,
        packages: List<String>,
        onProgress: (Int, Int, String) -> Unit = { _, _, _ -> },
        onResult: (String, Boolean) -> Unit,
        onDone: (Int, Int) -> Unit = { _, _ -> }
    ) {
        if (packages.isEmpty()) return
        Thread {
            // 取系统属性决定编译模式，与 LuckyTool 一致
            val mode = runCatching {
                RootShell.exec("getprop pm.dexopt.install", timeoutSeconds = 4)
                    ?.trim()?.takeIf { it.isNotBlank() }
            }.getOrNull() ?: "speed-profile"

            fun report(done: Int, label: String) {
                saveSnapshot(context, true, done, packages.size, label)
                onProgress(done, packages.size, label)
                runCatching {
                    context.sendBroadcast(android.content.Intent(ACTION_PROGRESS).setPackage(context.packageName)
                        .putExtra(EXTRA_DONE, done).putExtra(EXTRA_TOTAL, packages.size).putExtra(EXTRA_LABEL, label))
                }
            }
            report(0, "准备优化")
            var successCount = 0
            for ((index, pkg) in packages.withIndex()) {
                report(index, pkg)
                // -f 强制；-m 模式；最后一参是包名
                val cmd = "cmd package compile -f -m $mode $pkg"
                val out = runCatching {
                    RootShell.exec(cmd, timeoutSeconds = 120)
                }.getOrNull().orEmpty()

                // cmd package compile 成功时最后一行是 "Success"
                val ok = out.lineSequence()
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .lastOrNull() == "Success"

                // 关键补充：杀掉宿主进程，让 LSPosed 模块重新注入、重新定位 Hook。
                // 只 compile 不重启，旧进程里已内联的方法永远不会被重新 hook。
                if (ok && pkg != "com.android.systemui") {
                    runCatching {
                        RootShell.exec("am force-stop $pkg", timeoutSeconds = 8)
                    }
                }
                if (ok) successCount++
                context.applicationContext.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE).edit()
                    .putBoolean("result_$pkg", ok).apply()
                onResult(pkg, ok)
                report(index + 1, pkg)
            }
            onDone(successCount, packages.size)
            saveSnapshot(context, false, packages.size, packages.size, "优化完成", successCount)
            runCatching {
                context.sendBroadcast(android.content.Intent(ACTION_FINISHED).setPackage(context.packageName)
                    .putExtra(EXTRA_DONE, packages.size).putExtra(EXTRA_TOTAL, packages.size)
                    .putExtra(EXTRA_SUCCESS, successCount))
            }
        }.apply { isDaemon = true }.start()
    }

    /** 作用域内可优化的包（排除 system_server / app 自身，编译它们无意义）。 */
    fun targetPackages(): List<String> = FeatureCatalog.allFeatures
        .map { it.scope.packageName }
        .distinct()
        .filter { it != "android" && it != "system" && it != "com.artk.tool" }
}
