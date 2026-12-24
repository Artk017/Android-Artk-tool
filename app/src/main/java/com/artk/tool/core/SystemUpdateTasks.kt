package com.artk.tool.core

import android.util.Log
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import java.util.concurrent.atomic.AtomicBoolean

/** Detects an Android build change and refreshes ART output and Hook point results once. */
object SystemUpdateTasks {
    private const val PREFS = "system_update_tasks"
    private const val KEY_BUILD = "completed_build"
    private const val KEY_PENDING = "pending_build"
    private val running = AtomicBoolean(false)

    fun register(context: Context) {
        val app = context.applicationContext
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action == ProbeRunner.ACTION_DETECT_FINISHED) complete(context)
            }
        }
        runCatching {
            androidx.core.content.ContextCompat.registerReceiver(
                app, receiver, IntentFilter(ProbeRunner.ACTION_DETECT_FINISHED),
                androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
            )
        }
        runIfBuildChanged(app)
    }

    fun runIfBuildChanged(context: Context) {
        val app = context.applicationContext
        val prefs = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val build = android.os.Build.FINGERPRINT ?: "unknown"
        val completed = prefs.getString(KEY_BUILD, null)
        if (completed == null && prefs.getString(KEY_PENDING, null) == null) {
            // Establish a baseline on first install; only subsequent OS build changes trigger a full pass.
            prefs.edit().putString(KEY_BUILD, build).apply()
            return
        }
        if (build == "unknown" || (prefs.getString(KEY_BUILD, null) == build && prefs.getString(KEY_PENDING, null) == null)) return
        if (!running.compareAndSet(false, true)) return
        if (!ProbeRunner.canDetect(app)) {
            running.set(false)
            Log.w("SystemUpdateTasks", "系统版本变化已记录，等待 root 后重试 DEX 优化与 Hook 扫描")
            return
        }
        prefs.edit().putString(KEY_PENDING, build).apply()
        Log.i("SystemUpdateTasks", "检测到系统构建变化，开始强制 DEX 优化")
        DexOptimizer.optimize(app, DexOptimizer.targetPackages(), onResult = { _, _ -> }, onDone = { _, _ ->
            Log.i("SystemUpdateTasks", "DEX 优化结束，开始 Hook 点扫描")
            ProbeService.start(app)
            // Keep pending until the scan completion broadcast arrives; the next app start retries if interrupted.
        })
    }

    private fun complete(context: Context) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val pending = prefs.getString(KEY_PENDING, null) ?: return
        prefs.edit().putString(KEY_BUILD, pending).remove(KEY_PENDING).apply()
        running.set(false)
        Log.i("SystemUpdateTasks", "系统更新后的 DEX 优化与 Hook 扫描已完成")
    }
}
