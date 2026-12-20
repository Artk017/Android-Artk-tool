package com.artk.tool.core

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

/**
 * Telegram 下载进度通知（常驻进度条）。
 *
 * Hook 层（Telegram 进程）广播进度 → 本类发通知栏进度通知。
 * 退出 Telegram 页面、切到其它 App 都能看到下载进度。
 */
object DownloadProgressNotifier {

    const val ACTION = "com.artk.tool.action.DOWNLOAD_PROGRESS"
    const val EXTRA_NAME = "name"
    const val EXTRA_PERCENT = "percent"
    const val EXTRA_SPEED = "speed"
    const val EXTRA_DONE = "done"

    // 换新 ID：旧渠道 importance 被系统锁成 LOW，删了重建也不生效
    private const val CHANNEL_ID = "artk_download_progress_v2"
    private const val CHANNEL_NAME = "Telegram 下载进度"
    private const val NOTIFY_ID = 7501

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val existing = nm.getNotificationChannel(CHANNEL_ID)
        if (existing != null && existing.importance >= NotificationManager.IMPORTANCE_DEFAULT) return
        // 渠道重要性只能创建时定，之后改不了——已存在且重要性偏低就删了重建
        if (existing != null) nm.deleteNotificationChannel(CHANNEL_ID)
        val channel = NotificationChannel(
            CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Telegram 下载进度，下载完成后自动消失"
            setShowBadge(false)
        }
        nm.createNotificationChannel(channel)
    }

    fun show(
        context: Context,
        name: String,
        percent: Int,
        speedKb: Long
    ) {
        ensureChannel(context)
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val speed = if (speedKb >= 1024) "%.1f MB/s".format(speedKb / 1024f) else "$speedKb KB/s"
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)?.let {
            PendingIntent.getActivity(context, 0, it, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        }
        val n = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle("Telegram 下载中")
            .setContentText("$name · $percent% · $speed")
            .setProgress(100, percent, false)
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .apply { if (intent != null) setContentIntent(intent) }
            .build()
        runCatching { nm.notify(NOTIFY_ID, n) }
    }

    fun finish(context: Context, name: String) {
        ensureChannel(context)
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)?.let {
            PendingIntent.getActivity(context, 0, it, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        }
        val n = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download_done)
            .setContentTitle("Telegram 下载完成")
            .setContentText(name)
            .setOngoing(false)
            .setAutoCancel(true)
            .apply { if (intent != null) setContentIntent(intent) }
            .build()
        runCatching { nm.notify(NOTIFY_ID, n) }
    }

    fun cancel(context: Context) {
        runCatching {
            context.getSystemService(NotificationManager::class.java)?.cancel(NOTIFY_ID)
        }
    }
}
