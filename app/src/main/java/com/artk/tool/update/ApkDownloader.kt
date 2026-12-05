package com.artk.tool.update

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import androidx.core.content.FileProvider
import com.artk.tool.R
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

/**
 * 应用内更新下载。
 *
 * 相比旧版只弹一个 Toast 就闷头下载：
 *  - 每 1% 回调一次进度，弹窗里的进度条与百分比实时更新；源文件没给长度时走不确定进度；
 *  - 通知栏同步维护一条带进度的通知（下载中 / 完成可点击 / 失败），切走或锁屏也能看到；
 *  - 多下载地址（Gitee 优先、GitHub 兜底），任一失败自动切下一个，避免国内直连 GitHub 超时就全盘失败；
 *  - 通知点击回到主界面，完成后由前台 Activity 拉起系统安装器。
 */
object ApkDownloader {

    private const val CHANNEL_ID = "artk_update"
    private const val CHANNEL_NAME = "应用更新"
    private const val NOTIF_ID = 7301

    private var running = false

    fun isDownloading(): Boolean = running

    /**
     * 开始下载。[onProgress] 的 -1 表示「长度未知」，其余为 0..100；
     * 三个回调都在主线程执行。
     */
    fun download(
        context: Context,
        urls: List<String>,
        version: String,
        onProgress: (Int) -> Unit,
        onSuccess: (File) -> Unit,
        onError: (Throwable) -> Unit
    ) {
        if (running || urls.isEmpty()) return
        running = true
        val app = context.applicationContext
        val main = Handler(Looper.getMainLooper())
        ensureChannel(app)
        // 立即发一条通知，哪怕连接还没建立，用户也能看到「正在下载」
        notifyProgress(app, -1)

        Thread {
            var lastError: Throwable? = null
            for ((index, url) in urls.withIndex()) {
                val result = runCatching {
                    fetch(app, url, version) { percent ->
                        main.post {
                            onProgress(percent)
                            notifyProgress(app, percent)
                        }
                    }
                }
                if (result.isSuccess) {
                    val file = result.getOrThrow()
                    main.post {
                        running = false
                        notifyDone(app)
                        onSuccess(file)
                    }
                    return@Thread
                }
                lastError = result.exceptionOrNull()
                if (index < urls.lastIndex) {
                    main.post {
                        onProgress(-1)
                        notifyRetry(app)
                    }
                }
            }
            val err = lastError ?: IllegalStateException("无可用下载地址")
            main.post {
                running = false
                notifyFailed(app)
                onError(err)
            }
        }.start()
    }

    private fun fetch(
        context: Context,
        url: String,
        version: String,
        onPercent: (Int) -> Unit
    ): File {
        val dir = File(context.getExternalFilesDir("update"), "apk").apply { mkdirs() }
        val file = File(dir, "ArtkTool-$version.apk")
        var connection: HttpURLConnection? = null
        try {
            connection = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 12_000
                readTimeout = 25_000
                instanceFollowRedirects = true
            }
            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw IllegalStateException("HTTP ${connection.responseCode}")
            }
            val total = connection.contentLengthLong
            if (total <= 0) onPercent(-1)
            var read = 0L
            var lastPercent = -2
            connection.inputStream.use { input ->
                FileOutputStream(file).use { out ->
                    val buffer = ByteArray(64 * 1024)
                    while (true) {
                        val n = input.read(buffer)
                        if (n < 0) break
                        out.write(buffer, 0, n)
                        read += n
                        if (total > 0) {
                            val percent = (read * 100 / total).toInt().coerceIn(0, 99)
                            if (percent != lastPercent) {
                                lastPercent = percent
                                onPercent(percent)
                            }
                        }
                    }
                }
            }
            if (file.length() < 1024 * 1024) {
                file.delete()
                throw IllegalStateException("APK 文件异常")
            }
            onPercent(100)
            return file
        } catch (t: Throwable) {
            file.delete()
            throw t
        } finally {
            connection?.disconnect()
        }
    }

    /** 拉起系统安装器（需要前台 Activity，后台启动会被系统拦截） */
    fun install(context: Context, file: File) {
        runCatching {
            val uri: Uri = FileProvider.getUriForFile(
                context, "${context.packageName}.fileprovider", file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.onFailure {
            android.widget.Toast.makeText(context, R.string.update_install_fail, android.widget.Toast.LENGTH_LONG).show()
        }
    }

    // ---------- 通知 ----------

    private fun ensureChannel(context: Context) {
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "应用更新下载进度"
            setShowBadge(false)
        }
        nm.createNotificationChannel(channel)
    }

    private fun builder(context: Context, title: String, text: String): Notification.Builder =
        Notification.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle(title)
            .setContentText(text)
            .setContentIntent(openAppIntent(context))
            .setOnlyAlertOnce(true)

    private fun openAppIntent(context: Context): PendingIntent {
        val intent = Intent().apply {
            setClassName(context.packageName, "com.artk.tool.ui.MainActivity")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        return PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun notifyProgress(context: Context, percent: Int) {
        notifySafely(context) {
            val nm = context.getSystemService(NotificationManager::class.java) ?: return@notifySafely
            val text = if (percent < 0) "正在下载更新…" else "已下载 $percent%"
            val builder = builder(context, "正在下载更新", text).setOngoing(true)
            if (percent < 0) builder.setProgress(100, 0, true)
            else builder.setProgress(100, percent, false)
            nm.notify(NOTIF_ID, builder.build())
        }
    }

    private fun notifyRetry(context: Context) {
        notifySafely(context) {
            val nm = context.getSystemService(NotificationManager::class.java) ?: return@notifySafely
            nm.notify(
                NOTIF_ID,
                builder(context, "正在下载更新", "当前源不可用，正在切换备用源…")
                    .setProgress(100, 0, true)
                    .setOngoing(true)
                    .build()
            )
        }
    }

    private fun notifyDone(context: Context) {
        notifySafely(context) {
            val nm = context.getSystemService(NotificationManager::class.java) ?: return@notifySafely
            nm.notify(
                NOTIF_ID,
                builder(context, "更新下载完成", "点击打开应用完成安装")
                    .setSmallIcon(android.R.drawable.stat_sys_download_done)
                    .setProgress(0, 0, false)
                    .setOngoing(false)
                    .setAutoCancel(true)
                    .build()
            )
        }
    }

    private fun notifyFailed(context: Context) {
        notifySafely(context) {
            val nm = context.getSystemService(NotificationManager::class.java) ?: return@notifySafely
            nm.notify(
                NOTIF_ID,
                builder(context, "更新下载失败", "请检查网络后重试")
                    .setProgress(0, 0, false)
                    .setOngoing(false)
                    .setAutoCancel(true)
                    .build()
            )
        }
    }

    /** 没授予通知权限时静默降级为「只有弹窗内进度」 */
    private fun notifySafely(context: Context, block: () -> Unit) {
        runCatching {
            val nm = context.getSystemService(NotificationManager::class.java)
            if (nm != null && nm.areNotificationsEnabled()) block()
        }
    }
}
