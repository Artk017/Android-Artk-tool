package com.artk.tool.update

import android.app.Activity
import android.net.Uri
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 更新检查的界面层：后台线程取版本，回主线程弹窗。
 * 网络失败、解析失败都只提示，不抛异常。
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
        if (releases.isEmpty()) {
            MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.update_title)
                .setMessage(R.string.update_failed)
                .setPositiveButton(R.string.update_open_github) { _, _ -> open(activity, UpdateChecker.GITHUB_REPO) }
                .setNeutralButton(R.string.update_open_gitee) { _, _ -> open(activity, UpdateChecker.GITEE_REPO) }
                .setNegativeButton(R.string.action_close, null)
                .show()
            return
        }

        val current = BuildConfig.VERSION_NAME
        val newest = releases.maxByOrNull { it.version }
        val hasUpdate = newest != null && UpdateChecker.compareVersion(newest.version, current) > 0

        val message = buildString {
            appendLine(activity.getString(R.string.update_current, current))
            appendLine()
            releases.forEach { release ->
                appendLine("【${release.source}】${release.tag}")
                appendLine(release.notes.take(220).ifBlank { activity.getString(R.string.update_no_notes) })
                appendLine()
            }
            append(
                if (hasUpdate) {
                    activity.getString(R.string.update_available, newest?.tag.orEmpty())
                } else {
                    activity.getString(R.string.update_latest)
                }
            )
        }

        MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.update_title)
            .setMessage(message)
            .setPositiveButton(R.string.update_open_github) { _, _ ->
                open(activity, releases.firstOrNull { it.source == "GitHub" }?.pageUrl ?: UpdateChecker.GITHUB_REPO)
            }
            .setNeutralButton(R.string.update_open_gitee) { _, _ ->
                open(activity, releases.firstOrNull { it.source == "Gitee" }?.pageUrl ?: UpdateChecker.GITEE_REPO)
            }
            .setNegativeButton(R.string.action_close, null)
            .show()
    }

    private fun open(activity: Activity, url: String) {
        runCatching {
            activity.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, Uri.parse(url)))
        }.onFailure {
            Toast.makeText(activity, R.string.update_no_browser, Toast.LENGTH_SHORT).show()
        }
    }
}
