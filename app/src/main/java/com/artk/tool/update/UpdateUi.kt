package com.artk.tool.update

import android.app.Activity
import android.widget.Toast
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.ui.ArtkDialog

/**
 * 更新检查的界面层：后台线程取版本，回主线程弹窗。
 * 只展示一个源的日志（优先带 APK 的源），发现新版本时可直接应用内下载安装。
 */
object UpdateUi {

    private var checking = false

    fun checkAndShow(activity: Activity) {
        if (checking) return
        checking = true
        Toast.makeText(activity, R.string.update_checking, Toast.LENGTH_SHORT).show()

        Thread {
            val releases = UpdateChecker.fetchAll()
            activity.runOnUiThread {
                checking = false
                if (activity.isFinishing || activity.isDestroyed) return@runOnUiThread
                show(activity, releases)
            }
        }.start()
    }

    private fun show(activity: Activity, releases: List<ReleaseInfo>) {
        val preferred = UpdateChecker.preferred(releases)
        if (preferred == null) {
            ArtkDialog.showMessage(activity,
                activity.getString(R.string.update_title),
                activity.getString(R.string.update_failed))
            return
        }

        val current = BuildConfig.VERSION_NAME
        val hasUpdate = UpdateChecker.compareVersion(preferred.version, current) > 0
        // 去掉 Markdown 标题符号，纯文本更清爽
        val notes = preferred.notes
            .lineSequence()
            .map { it.replace(Regex("^#{1,6}\\s*"), "").replace(Regex("^[-*+]\\s+"), "• ") }
            .joinToString("\n")
            .take(400)
            .ifBlank { activity.getString(R.string.update_no_notes) }

        val message = buildString {
            appendLine(activity.getString(R.string.update_current, current))
            appendLine(activity.getString(R.string.update_latest_version, preferred.tag))
            appendLine()
            appendLine(activity.getString(R.string.update_changelog))
            appendLine(notes)
        }

        val actions = mutableListOf<Pair<String, () -> Unit>>()
        if (hasUpdate && preferred.apkUrl != null) {
            actions += activity.getString(R.string.update_download_install) to {
                ApkDownloader.downloadAndInstall(activity, preferred.apkUrl!!, preferred.version)
            }
        }
        actions += activity.getString(R.string.update_open_release) to {
            open(activity, preferred.pageUrl)
        }
        ArtkDialog.showActions(activity, activity.getString(R.string.update_title), message, actions)
    }

    private fun open(activity: Activity, url: String) {
        runCatching {
            activity.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW,
                android.net.Uri.parse(url)))
        }.onFailure {
            Toast.makeText(activity, R.string.update_no_browser, Toast.LENGTH_SHORT).show()
        }
    }
}
