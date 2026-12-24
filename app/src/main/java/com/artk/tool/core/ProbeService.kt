package com.artk.tool.core

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat

/**
 * 一键检测的前台服务。
 *
 * ## 为什么必须用前台服务
 * 检测过程要 60 秒以上，期间会连续拉起多个目标应用、本 App 会退到后台。
 * 实测：普通后台线程跑检测时，用户切到别的应用后**检测会卡住**，
 * 必须重新打开 Arkt Tool 才继续——这是 Android 12+ 对后台进程的冻结/限速
 * （cached app freeze）导致的：进程没有前台组件，系统随时冻结其线程。
 *
 * 前台服务 + PARTIAL_WAKE_LOCK 可以让进程在整个检测期间保持活跃，
 * 用户切到任何应用都不影响检测继续。
 */
class ProbeService : Service() {

    companion object {
        private const val CHANNEL_ID = "artk_probe_running"
        private const val NOTIFY_ID = 7410
        const val ACTION_START = "com.artk.tool.action.PROBE_START"

        /** 检测是否正在运行（进程内存中的标志，无需持久化） */
        @JvmStatic
        var running = false
            private set

        private const val TASK_PREFS = "feature_test_task"
        private const val KEY_ACTIVE = "active"
        private const val KEY_PHASE = "phase"
        private const val KEY_DONE = "done"
        private const val KEY_TOTAL = "total"
        private const val KEY_LABEL = "label"

        fun snapshot(context: Context): Snapshot {
            val p = context.applicationContext.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE)
            val active = p.getBoolean(KEY_ACTIVE, false)
            return Snapshot(active, p.getString(KEY_PHASE, "") ?: "", p.getInt(KEY_DONE, 0),
                p.getInt(KEY_TOTAL, 0), p.getString(KEY_LABEL, "") ?: "")
        }

        private fun saveSnapshot(context: Context, active: Boolean, phase: String, done: Int, total: Int, label: String) {
            context.getSharedPreferences(TASK_PREFS, Context.MODE_PRIVATE).edit()
                .putBoolean(KEY_ACTIVE, active).putString(KEY_PHASE, phase).putInt(KEY_DONE, done)
                .putInt(KEY_TOTAL, total).putString(KEY_LABEL, label).apply()
        }

        fun start(context: Context) {
            saveSnapshot(context.applicationContext, true, "准备扫描", 0, 0, "等待任务启动")
            val intent = Intent(context, ProbeService::class.java).setAction(ACTION_START)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }
    }

    data class Snapshot(val active: Boolean, val phase: String, val done: Int, val total: Int, val label: String)

    private var wakeLock: PowerManager.WakeLock? = null
    private val finishReceiver = object : android.content.BroadcastReceiver() {
        override fun onReceive(context: android.content.Context, intent: Intent) {
            if (intent.action == ProbeRunner.ACTION_DETECT_FAILED) {
                val detail = intent.getStringExtra(ProbeRunner.EXTRA_ERROR).orEmpty()
                saveSnapshot(this@ProbeService, false, "检测异常", 0, 0, detail.lineSequence().firstOrNull().orEmpty())
                sendBroadcast(Intent(ProbeRunner.ACTION_DETECT_FAILED).setPackage(packageName)
                    .putExtra(ProbeRunner.EXTRA_ERROR, detail))
                synchronized(this@ProbeService) { running = false }
                stopSelf()
            } else if (intent.action == ProbeRunner.ACTION_DETECT_FINISHED) {
                synchronized(this@ProbeService) { running = false }
                stopSelf()
            }
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        ensureChannel()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFY_ID,
                buildNotification("准备检测…"),
                android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            startForeground(NOTIFY_ID, buildNotification("准备检测…"))
        }
        acquireWakeLock()
        runCatching {
            androidx.core.content.ContextCompat.registerReceiver(
                this,
                finishReceiver,
                android.content.IntentFilter().apply {
                    addAction(ProbeRunner.ACTION_DETECT_FINISHED)
                    addAction(ProbeRunner.ACTION_DETECT_FAILED)
                },
                androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
            )
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 防重复：已经在跑就不再启动一次
        if (intent?.action == ACTION_START && !running) {
            running = true
            ProbeRunner.detectAll(
                context = this,
                onProgress = { done, total, label ->
                    saveSnapshot(this, true, if (label == "补充探测") "运行时补充" else "静态 DEX 扫描", done, total, label)
                    updateNotification("正在检测 $done/$total · $label")
                    // 广播给 UI（功能测试页）显示实时进度
                    runCatching {
                        sendBroadcast(
                            Intent(ProbeRunner.ACTION_PROBE_PROGRESS)
                                .setPackage(packageName)
                                .putExtra(ProbeRunner.EXTRA_DONE, done)
                                .putExtra(ProbeRunner.EXTRA_TOTAL, total)
                                .putExtra(ProbeRunner.EXTRA_LABEL, label)
                        )
                    }
                },
                onDone = {
                    saveSnapshot(this, false, "扫描完成", 1, 1, "静态扫描已完成，运行时结果可能稍后补充")
                    updateNotification("检测完成，正在汇总结果…")
                }
            )
        }
        // 不用 START_STICKY：检测是一次性任务，被杀不需要自动重启
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        wakeLock?.let { if (it.isHeld) it.release() }
        wakeLock = null
        synchronized(this) { running = false }
        runCatching { unregisterReceiver(finishReceiver) }
        super.onDestroy()
    }

    private fun acquireWakeLock() {
        val pm = getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return
        wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "artk:probe_detect").apply {
            setReferenceCounted(false)
            // 上限 5 分钟，异常情况下不会永久持有
            acquire(5 * 60 * 1000L)
        }
    }

    private fun ensureChannel() {
        val nm = getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            CHANNEL_ID, "检测进度", NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "一键检测进行中"
            setShowBadge(false)
        }
        nm.createNotificationChannel(channel)
    }

    private fun buildNotification(text: String): Notification {
        val intent = Intent(this, com.artk.tool.ui.MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pi = PendingIntent.getActivity(
            this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .setContentTitle("Artk Tool 功能检测")
            .setContentText(text)
            .setOngoing(true)
            .setContentIntent(pi)
            .build()
    }

    private fun updateNotification(text: String) {
        runCatching {
            (getSystemService(NotificationManager::class.java))
                ?.notify(NOTIFY_ID, buildNotification(text))
        }
    }
}
