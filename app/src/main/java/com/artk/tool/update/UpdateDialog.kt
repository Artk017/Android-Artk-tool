package com.artk.tool.update

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.os.Build
import android.view.View
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 检查更新弹窗。
 *
 * 与旧的 `ArtkDialog.showActions`（按钮竖排、无进度）相比：
 *  - 版本信息、更新日志、下载进度各有位置，日志区可滚动；
 *  - 底部「下载并安装」与「关闭」在同一水平线上；
 *  - 去掉了「打开发布页」——需要看发布页的用户从设置页的仓库入口进；
 *  - 下载中把进度实时喂给弹窗进度条，同时由 [ApkDownloader] 发通知栏进度。
 */
object UpdateDialog {

    fun show(activity: Activity, release: ReleaseInfo, hasUpdate: Boolean, urls: List<String>) {
        val view = View.inflate(activity, R.layout.dialog_update, null)

        val tvVersion = view.findViewById<TextView>(R.id.tvUpdateVersion)
        val tvNotes = view.findViewById<TextView>(R.id.tvUpdateNotes)
        val svNotes = view.findViewById<ScrollView>(R.id.svUpdateNotes)
        val progressBox = view.findViewById<View>(R.id.updateProgressBox)
        val pbUpdate = view.findViewById<ProgressBar>(R.id.pbUpdate)
        val tvProgress = view.findViewById<TextView>(R.id.tvUpdateProgress)
        val btnDownload = view.findViewById<TextView>(R.id.btnUpdateDownload)
        val btnClose = view.findViewById<TextView>(R.id.btnUpdateClose)

        val density = activity.resources.displayMetrics.density
        val accent = resolveAttr(activity, R.attr.artkAccent, R.color.accent_blue)
        val accentSoft = resolveAttr(activity, R.attr.artkAccentSoft, R.color.accent_blue_soft)

        // 版本信息两行展示
        tvVersion.text = buildString {
            append(activity.getString(R.string.update_current, BuildConfig.VERSION_NAME))
            append("\n")
            append(activity.getString(R.string.update_latest_version, release.tag))
        }

        // 去掉 Markdown 标题/列表符号
        tvNotes.text = release.notes
            .lineSequence()
            .map {
                it.replace(Regex("^#{1,6}\\s*"), "")
                    .replace(Regex("^[-*+]\\s+"), "• ")
                    .replace("**", "")
                    .replace("`", "")
            }
            .joinToString("\n")
            .trim()
            .ifBlank { activity.getString(R.string.update_no_notes) }

        // 日志区限高，长日志内部滚动，不把弹窗撑爆
        svNotes.post {
            val lineCount = tvNotes.lineCount.coerceAtLeast(1)
            val wanted = (lineCount * 20 + 8).coerceIn(56, 200)
            svNotes.layoutParams = svNotes.layoutParams.apply {
                height = (wanted * density).toInt()
            }
        }

        pbUpdate.progressTintList = ColorStateList.valueOf(accent)
        pbUpdate.progressBackgroundTintList = ColorStateList.valueOf(accentSoft)

        btnDownload.background = ContextCompat.getDrawable(activity, R.drawable.bg_pill_soft)
            ?.mutate()?.apply { setTint(accentSoft) }
        btnDownload.visibility = if (hasUpdate && urls.isNotEmpty()) View.VISIBLE else View.GONE
        btnClose.background = ContextCompat.getDrawable(activity, R.drawable.bg_dialog_close)
            ?.mutate()?.apply { setTint(accentSoft) }

        val dialog = MaterialAlertDialogBuilder(activity)
            .setView(view)
            .show()
        dialog.window?.setDimAmount(0.55f)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        val dm = activity.resources.displayMetrics
        val maxW = (320 * dm.density).toInt()
        val wanted = dm.widthPixels - (48 * dm.density).toInt()
        dialog.window?.setLayout(
            Math.min(wanted, maxW),
            android.view.WindowManager.LayoutParams.WRAP_CONTENT
        )

        btnClose.setOnClickListener { dialog.dismiss() }

        btnDownload.setOnClickListener {
            // Android 13+ 的通知权限：没授权就先申请，下载不因此中断
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(activity, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                activity.requestPermissions(
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS), 7301
                )
            }

            // 下载中：按钮变为不可点，进度区展开
            btnDownload.isEnabled = false
            btnDownload.alpha = 0.5f
            progressBox.visibility = View.VISIBLE
            pbUpdate.isIndeterminate = true
            tvProgress.text = activity.getString(R.string.update_progress_unknown)

            ApkDownloader.download(
                activity, urls, release.version,
                onProgress = { percent ->
                    if (percent < 0) {
                        pbUpdate.isIndeterminate = true
                        tvProgress.text = activity.getString(R.string.update_progress_unknown)
                    } else {
                        pbUpdate.isIndeterminate = false
                        pbUpdate.progress = percent
                        tvProgress.text = activity.getString(R.string.update_progress, percent)
                    }
                },
                onSuccess = { file ->
                    tvProgress.text = activity.getString(R.string.update_progress_done)
                    ApkDownloader.install(activity, file)
                    dialog.dismiss()
                },
                onError = { e ->
                    btnDownload.isEnabled = true
                    btnDownload.alpha = 1f
                    tvProgress.text = activity.getString(
                        R.string.update_download_fail, e.message.orEmpty()
                    )
                }
            )
        }
    }

    private fun resolveAttr(context: android.content.Context, attr: Int, fallback: Int): Int {
        val a = context.theme.obtainStyledAttributes(intArrayOf(attr))
        val value = try {
            a.getColor(0, ContextCompat.getColor(context, fallback))
        } finally {
            a.recycle()
        }
        return value
    }
}
