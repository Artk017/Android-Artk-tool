package com.artk.tool.update

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog as PlatformDialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import com.artk.tool.R
import com.itos.coui.button.Button
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.theme.CouiTheme

/**
 * 检查更新弹窗（COUI-Kit 版，2026-12-20 重设计）。
 *
 * 采用受约束的 COUI 风格窗口：更新说明完整显示在可滚动区域中，
 * 版本号对比和外部发布页入口不显示。
 * 按钮全部中文，下载中禁用避免重复点击；关闭后移除 ComposeView 承载视图。
 */
object UpdateDialog {

    private data class DownloadUi(
        val message: String = "",
        val percent: Int = -2, // -2 无进度 / -1 大小未知 / 0..100
        val downloading: Boolean = false,
        val error: Boolean = false
    )

    fun show(activity: Activity, release: ReleaseInfo, hasUpdate: Boolean, urls: List<String>) {
        val root = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        val composeView = ComposeView(activity).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
        }
        val downloadState = mutableStateOf(DownloadUi())
        val visibleState = mutableStateOf(true)

        composeView.setContent {
            val visible by visibleState
            val state by downloadState
            CouiTheme {
                if (visible) {
                    PlatformDialog(
                        onDismissRequest = { if (!state.downloading) visibleState.value = false },
                        properties = DialogProperties(
                            usePlatformDefaultWidth = false,
                            dismissOnBackPress = !state.downloading,
                            dismissOnClickOutside = !state.downloading
                        )
                    ) {
                        UpdateContent(
                            activity = activity,
                            release = release,
                            hasUpdate = hasUpdate && urls.isNotEmpty(),
                            state = state,
                            onClose = { visibleState.value = false },
                            onDownload = {
                                startDownload(activity, urls, release.version, downloadState, visibleState)
                            }
                        )
                    }
                }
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

    @Composable
    private fun UpdateContent(
        activity: Activity,
        release: ReleaseInfo,
        hasUpdate: Boolean,
        state: DownloadUi,
        onClose: () -> Unit,
        onDownload: () -> Unit
    ) {
        val colors = CouiPageDefaults.themeColors()
        val accent = colors.accent
        val lines = remember(release.notes) { parseNotes(release.notes) }
        Column(
            Modifier
                .widthIn(max = 340.dp)
                .fillMaxWidth()
                .heightIn(max = 680.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(colors.card)
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = activity.getString(R.string.update_title), kind = CouiTextKind.ItemTitle, color = colors.title)
                Text(
                    text = activity.getString(if (hasUpdate) R.string.update_state_new else R.string.update_state_latest),
                    kind = CouiTextKind.ItemValue,
                    color = accent,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.12f))
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }

            Spacer(Modifier.size(14.dp))
            Text(
                text = activity.getString(R.string.update_source, release.source),
                kind = CouiTextKind.ItemValue,
                color = colors.summary
            )
            Spacer(Modifier.size(16.dp))
            Text(text = activity.getString(R.string.update_notes_title), kind = CouiTextKind.ItemTitle, color = colors.title)
            Spacer(Modifier.size(8.dp))
            Column(
                Modifier
                    .fillMaxWidth()
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (lines.isEmpty()) {
                    Text(text = activity.getString(R.string.update_no_notes),
                        kind = CouiTextKind.ItemSummary, color = colors.summary)
                }
                lines.forEach { line ->
                    when (line.kind) {
                        KIND_TITLE -> Text(text = line.text,
                            modifier = Modifier.padding(top = 8.dp, bottom = 2.dp),
                            kind = CouiTextKind.ItemTitle, color = accent)
                        KIND_SECTION -> Text(text = line.text,
                            modifier = Modifier.padding(top = 6.dp, bottom = 2.dp),
                            kind = CouiTextKind.ItemTitle, color = colors.title)
                        KIND_BULLET -> Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                            Text(text = "•", kind = CouiTextKind.ItemSummary, color = accent)
                            Spacer(Modifier.size(6.dp))
                            Text(text = line.text, kind = CouiTextKind.ItemSummary, color = colors.summary)
                        }
                        else -> Text(text = line.text, modifier = Modifier.padding(vertical = 2.dp),
                            kind = CouiTextKind.ItemSummary, color = colors.summary)
                    }
                }
            }

            // 下载状态：独立一行 + 进度条
            if (state.message.isNotEmpty()) {
                Spacer(Modifier.size(12.dp))
                Text(text = state.message, kind = CouiTextKind.ItemSummary,
                    color = if (state.error) Color(0xFFE53935) else accent)
                if (state.percent in 0..100) {
                    Spacer(Modifier.size(6.dp))
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(colors.summary.copy(alpha = 0.2f))
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth(state.percent / 100f)
                                .fillMaxHeight()
                                .clip(CircleShape)
                                .background(accent)
                        )
                    }
                }
            }

            Spacer(Modifier.size(18.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (hasUpdate) {
                    Button(
                        text = activity.getString(R.string.update_close),
                        onClick = onClose,
                        enabled = !state.downloading
                    )
                }
                Button(
                    text = if (hasUpdate) activity.getString(R.string.update_download_install)
                    else activity.getString(R.string.update_got_it),
                    onClick = if (hasUpdate) onDownload else onClose,
                    enabled = !state.downloading
                )
            }
        }
    }

    private const val KIND_TITLE = 0
    private const val KIND_SECTION = 1
    private const val KIND_BULLET = 2
    private const val KIND_BODY = 3

    private data class NoteLine(val text: String, val kind: Int)

    /** 把 Release body 的 Markdown 解析成分层行，避免一整段纯文本堆叠。 */
    private fun parseNotes(raw: String): List<NoteLine> =
        raw.lineSequence().mapNotNull { line ->
            val s = line.trim().replace("**", "").replace("`", "")
            if (s.isBlank()) return@mapNotNull null
            when {
                s.startsWith("## ") -> NoteLine(s.removePrefix("## ").trim(), KIND_TITLE)
                s.startsWith("### ") -> NoteLine(s.removePrefix("### ").trim(), KIND_SECTION)
                s.startsWith("- ") || s.startsWith("* ") || s.startsWith("• ") ->
                    NoteLine(s.removePrefix("- ").removePrefix("* ").removePrefix("• ").trim(), KIND_BULLET)
                else -> NoteLine(s, KIND_BODY)
            }
        }.toList()

    private fun startDownload(
        activity: Activity,
        urls: List<String>,
        version: String,
        downloadState: MutableState<DownloadUi>,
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
                    downloadState.value = DownloadUi(
                        message = if (percent < 0)
                            activity.getString(R.string.update_progress_unknown)
                        else activity.getString(R.string.update_progress, percent),
                        percent = percent,
                        downloading = true
                    )
                }
            },
            onSuccess = { file ->
                activity.runOnUiThread {
                    downloadState.value = DownloadUi(
                        message = activity.getString(R.string.update_progress_done), percent = 100)
                    ApkDownloader.install(activity, file)
                    visibleState.value = false
                }
            },
            onError = { e ->
                activity.runOnUiThread {
                    downloadState.value = DownloadUi(
                        message = activity.getString(R.string.update_download_fail, e.message.orEmpty()),
                        error = true
                    )
                }
            }
        )
    }
}
