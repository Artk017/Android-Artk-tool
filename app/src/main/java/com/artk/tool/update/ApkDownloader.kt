package com.artk.tool.update

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.core.content.FileProvider
import com.artk.tool.R
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

/** 应用内更新：下载 APK 到 app 外部私有目录，完成后拉起系统安装器。 */
object ApkDownloader {

    private var downloading = false

    fun downloadAndInstall(activity: Activity, url: String, version: String) {
        if (downloading) {
            Toast.makeText(activity, R.string.update_downloading, Toast.LENGTH_SHORT).show()
            return
        }
        downloading = true
        val main = Handler(Looper.getMainLooper())
        Toast.makeText(activity, R.string.update_downloading, Toast.LENGTH_SHORT).show()

        Thread {
            val result = runCatching { download(activity, url, version) }
            main.post {
                downloading = false
                if (activity.isFinishing || activity.isDestroyed) return@post
                result.fold(
                    onSuccess = { file -> install(activity, file) },
                    onFailure = { e ->
                        Toast.makeText(activity,
                            activity.getString(R.string.update_download_fail, e.message.orEmpty()),
                            Toast.LENGTH_LONG).show()
                    }
                )
            }
        }.start()
    }

    private fun download(context: Context, url: String, version: String): File {
        val dir = File(context.getExternalFilesDir("update"), "apk").apply { mkdirs() }
        val file = File(dir, "ArtkTool-${version}.apk")
        var connection: HttpURLConnection? = null
        try {
            connection = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 15_000
                readTimeout = 30_000
                instanceFollowRedirects = true
            }
            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw IllegalStateException("HTTP ${connection.responseCode}")
            }
            connection.inputStream.use { input ->
                FileOutputStream(file).use { out -> input.copyTo(out, 64 * 1024) }
            }
            if (file.length() < 1024 * 1024) {
                file.delete()
                throw IllegalStateException("APK 文件异常")
            }
            return file
        } finally {
            connection?.disconnect()
        }
    }

    private fun install(activity: Activity, file: File) {
        runCatching {
            val uri: Uri = FileProvider.getUriForFile(
                activity, "${activity.packageName}.fileprovider", file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            activity.startActivity(intent)
        }.onFailure {
            Toast.makeText(activity, R.string.update_install_fail, Toast.LENGTH_LONG).show()
        }
    }
}
