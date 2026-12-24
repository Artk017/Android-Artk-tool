package com.artk.tool.core

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.os.Build
import android.annotation.SuppressLint
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.artk.tool.R

/**
 * 功能检测结果通知。
 *
 * 需求是「非静默、有提示音」：
 *  - 渠道 importance 必须为 HIGH（只有创建时能定，后续改不了，所以用独立渠道 ID）；
 *  - 显式 `setSound(默认通知音)` + `setVibrate`，并 `setSilent(false)` 覆盖任何继承的静默状态；
 *  - 同时设 `PRIORITY_HIGH` 兼容旧版本。
 *
 * 点击通知直接进入「功能测试」页查看明细。
 */
object ProbeNotifier {

    private const val CHANNEL_ID = "artk_probe_result"
    private const val CHANNEL_NAME = "功能检测结果"
    private const val NOTIFY_ID = 7401

    /**
     * 创建渠道（幂等，但带自愈）。
     *
     * ⚠️ 关键坑：**如果渠道首次创建时应用还没拿到 POST_NOTIFICATIONS 权限，
     * Android 会把渠道降级标记（importance 降为 0/DEFAULT 且带上禁用原因码）**，
     * 之后用户再授予通知权限，渠道也不会自动恢复 —— 表现就是"通知能显示但没有声音"。
     * 因此这里检测到已有渠道的 importance 低于 HIGH 时，删掉重建。
     */
    private fun ensureChannel(context: Context): Boolean {
        val nm = context.getSystemService(NotificationManager::class.java) ?: return false

        val existing = nm.getNotificationChannel(CHANNEL_ID)
        if (existing != null) {
            if (existing.importance >= NotificationManager.IMPORTANCE_HIGH) return true
            // 被降级过：删除后重建，才能恢复提示音与横幅
            nm.deleteNotificationChannel(CHANNEL_ID)
        }

        val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_HIGH)
        channel.description = "一键检测完成后的结果提醒"
        channel.enableLights(true)
        channel.enableVibration(true)
        channel.vibrationPattern = longArrayOf(0, 180, 120, 180)
        channel.setShowBadge(true)
        // 显式指定声音，避免落到「静默」默认值
        channel.setSound(
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION),
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        nm.createNotificationChannel(channel)
        return true
    }

    private fun canPost(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = androidx.core.content.ContextCompat.checkSelfPermission(
                context, android.Manifest.permission.POST_NOTIFICATIONS
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
            if (!granted) return false
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled()
    }

    /**
     * 发检测完成通知。
     *
     * @param okCount 可用项数
     * @param missTitles 不可用功能名（空表示没有不可用的）
     * @param skippedCount 已停用/无需注入项数
     * @return 是否真的发出去了（无权限/关闭通知时 false）
     */
    @SuppressLint("MissingPermission")
    fun notifyDone(
        context: Context,
        okCount: Int,
        skippedCount: Int,
        missTitles: List<String>
    ): Boolean {
        if (!ensureChannel(context)) return false
        if (!canPost(context)) return false

        val hasMiss = missTitles.isNotEmpty()
        val title = if (hasMiss) "功能检测完成 · ${missTitles.size} 项不可用" else "功能检测完成"
        val summary = buildString {
            append("可用 $okCount 项")
            if (hasMiss) append(" · 不可用 ${missTitles.size} 项")
            if (skippedCount > 0) append(" · 已停用/无需注入 $skippedCount 项")
        }
        val detail = if (hasMiss) {
            "不可用：\n" + missTitles.joinToString("\n") { "· $it" } + "\n\n点击查看详情或复制报告发给开发者"
        } else {
            "当前系统版本下所有已实现功能均可用。点击查看详情"
        }

        // 声音/振动一律交给渠道（Android 8+ 的正确做法），通知级不再重复设置。
        //
        // ⚠️ 不要给单条通知 setGroup / setGroupAlertBehavior：
        // 实测加上之后系统会给通知打上 `SILENT` flag（flags=AUTO_CANCEL|SILENT），
        // 表现就是「通知能显示但完全没有提示音」。单条通知本就不需要分组。
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .setContentTitle(title)
            .setContentText(summary)
            .setStyle(NotificationCompat.BigTextStyle().bigText("$summary\n\n$detail"))
            .setAutoCancel(true)
            .setContentIntent(openProbeIntent(context))
            .build()

        return runCatching {
            val nm = NotificationManagerCompat.from(context)
            // 先撤掉上一条，避免历史通知残留被当成聚合组
            nm.cancel(NOTIFY_ID)
            nm.notify(NOTIFY_ID, notification)
            true
        }.getOrDefault(false)
    }

    /** 点击通知进入主界面（单 Activity 架构，用显式类名 + NEW_TASK）。 */
    private fun openProbeIntent(context: Context): PendingIntent {
        val intent = Intent().apply {
            setClassName(context.packageName, "com.artk.tool.ui.MainActivity")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        return PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    /**
     * 直接从已落盘的探测结果拼装并发送通知。
     *
     * 容灾入口：通知不能依赖「功能测试页」还活着——检测结束后页面会 startActivity 回跳，
     * Fragment 可能被销毁、轮询被 cancel，那样通知就永远不会发。这里只读 SharedPreferences，
     * 用 applicationContext，与 UI 生命周期完全解耦。
     */
    fun notifyFromPrefs(context: Context): Boolean {
        val appCtx = context.applicationContext
        val results = FeatureProbe.loadAll(appCtx)
        if (results.isEmpty()) return false
        val ok = results.values.count { it.status == FeatureProbe.Status.OK }
        val skipped = results.values.count {
            it.status == FeatureProbe.Status.SKIPPED || it.status == FeatureProbe.Status.IN_APP
        }
        val missIds = results.values
            .filter { it.status == FeatureProbe.Status.MISS }
            .map { it.featureId }
            .toSet()
        val missTitles = FeatureCatalog.allFeatures
            .filter { it.id in missIds }
            .map { it.title }
        return notifyDone(appCtx, ok, skipped, missTitles)
    }
}
