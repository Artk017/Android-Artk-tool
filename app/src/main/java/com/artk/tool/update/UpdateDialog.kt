package com.artk.tool.update

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.view.ViewGroup
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.content.ContextCompat
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.Dialog
import com.itos.coui.theme.CouiTheme

/**
 * 检查更新弹窗（COUI-Kit 版）。
 *
 * 不再使用传统 View / layout：把 [ComposeView] 挂到 Activity 的 content 上，
 * 内部用 COUI `Dialog` 展示版本、更新日志与下载进度。
 * 关闭时移除 ComposeView，避免残留视图；下载由 [ApkDownloader] 负责（通知栏进度 + 安装）。
 */
object UpdateDialog {

    fun show(activity: Activity, release: ReleaseInfo, hasUpdate: Boolean, urls: List<String>) {
        val root = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        val composeView = ComposeView(activity).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
        }
        val progressText = mutableStateOf("")
        val visibleState = mutableStateOf(true)

        composeView.setContent {
            val visible by visibleState
            val progress by progressText
            CouiTheme {
                Dialog(
                    visible = visible,
                    onDismissRequest = { visibleState.value = false },
                    title = activity.getString(R.string.update_title),
                    message = buildString {
                        append(activity.getString(R.string.update_current, BuildConfig.VERSION_NAME))
                        append('\n')
                        append(activity.getString(R.string.update_latest_version, release.tag))
                        append("\n\n")
                        append(release.notes.lineSequence().map {
                            it.replace(Regex("^#{1,6}\\s*"), "")
                                .replace(Regex("^[-*+]\\s+"), "• ")
                                .replace("**", "").replace("`", "")
                        }.joinToString("\n").trim()
                            .ifBlank { activity.getString(R.string.update_no_notes) })
                        if (progress.isNotEmpty()) append("\n\n").append(progress)
                    },
                    confirmAction = CouiDialogAction(
                        text = if (hasUpdate && urls.isNotEmpty())
                            activity.getString(R.string.update_download_install)
                        else activity.getString(android.R.string.ok),
                        onClick = {
                            if (!hasUpdate || urls.isEmpty()) {
                                visibleState.value = false
                            } else {
                                startDownload(activity, urls, release.version, progressText, visibleState)
                            }
                        }
                    ),
                    dismissAction = CouiDialogAction(
                        text = activity.getString(android.R.string.cancel),
                        onClick = { visibleState.value = false }
                    )
                )
            }
        }
        root.addView(composeView)

        // 弹窗关闭后移除承载视图
        composeView.post(object : Runnable {
            override fun run() {
                if (!visibleState.value) {
                    (composeView.parent as? ViewGroup)?.removeView(composeView)
                } else composeView.postDelayed(this, 100L)
            }
        })
    }

    private fun startDownload(
        activity: Activity,
        urls: List<String>,
        version: String,
        progressText: MutableState<String>,
        visibleState: MutableState<Boolean>
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(activity, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            activity.requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 7301)
        }
        ApkDownloader.download(
            activity, urls, version,
            onProgress = { percent ->
                activity.runOnUiThread {
                    progressText.value = if (percent < 0)
                        activity.getString(R.string.update_progress_unknown)
                    else activity.getString(R.string.update_progress, percent)
                }
            },
            onSuccess = { file ->
                activity.runOnUiThread {
                    progressText.value = activity.getString(R.string.update_progress_done)
                    ApkDownloader.install(activity, file)
                    visibleState.value = false
                }
            },
            onError = { e ->
                activity.runOnUiThread {
                    progressText.value = activity.getString(R.string.update_download_fail, e.message.orEmpty())
                }
            }
        )
    }
}
