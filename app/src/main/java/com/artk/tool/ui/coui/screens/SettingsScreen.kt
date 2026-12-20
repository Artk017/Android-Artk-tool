package com.artk.tool.ui.coui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.artk.tool.BuildConfig
import com.artk.tool.R
import com.artk.tool.core.ConfigBackup
import com.artk.tool.ui.coui.ArtkIcons
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.NavRow
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.Screen
import com.artk.tool.ui.coui.tag
import com.artk.tool.update.UpdateChecker
import com.artk.tool.update.UpdateUi
import com.itos.coui.icons.CouiIcons

@Composable
fun SettingsScreen(padding: PaddingValues, nav: NavState, tick: MutableIntState) {
    val context = LocalContext.current
    val activity = context as? android.app.Activity
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue

    val uiIcon = ArtkIcons.Settings
    val logIcon = ArtkIcons.Log
    val labIcon = ArtkIcons.Lab
    val updateIconNew = ArtkIcons.Update
    val githubPainter = painterResource(R.drawable.ic_github)
    val giteePainter = painterResource(R.drawable.ic_gitee)

    // SAF 文件选择：导出用 CreateDocument 写到用户指定位置，导入用 OpenDocument 读回。
    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument(ConfigBackup.MIME)
    ) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        val msg = runCatching {
            val text = ConfigBackup.exportJson(context)
            context.contentResolver.openOutputStream(uri)?.use { it.write(text.toByteArray(Charsets.UTF_8)) }
                ?: throw IllegalStateException("无法写入所选文件")
            "配置已导出"
        }.getOrElse { "导出失败：${it.message}" }
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        val msg = runCatching {
            val text = context.contentResolver.openInputStream(uri)?.use {
                it.readBytes().toString(Charsets.UTF_8)
            } ?: throw IllegalStateException("无法读取所选文件")
            val result = ConfigBackup.importJson(context, text)
            tick.intValue++
            result.message
        }.getOrElse { "导入失败：${it.message}" }
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }

    CouiPage(padding) {
        CouiGroup(title = "更新与工具") {
            NavRow("检查更新", "当前 ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                icon = updateIconNew) { activity?.let { UpdateUi.checkAndShow(it) } }
            CouiDivider()
            NavRow("界面设置", "颜色模式、主题风格与界面语言", uiIcon) { nav.open(Screen.UiSettings) }
            CouiDivider()
            NavRow("查看日志", icon = logIcon) { nav.open(Screen.Logs) }
            CouiDivider()
            NavRow("功能测试", icon = labIcon) { nav.open(Screen.FeatureTest) }
        }

        CouiGroup(title = "配置管理") {
            NavRow("导出配置", "备份全部功能开关与界面外观", ArtkIcons.Export) {
                exportLauncher.launch(ConfigBackup.suggestedFileName())
            }
            CouiDivider()
            NavRow("导入配置", "从 JSON 文件恢复配置", ArtkIcons.Import) {
                importLauncher.launch(arrayOf("*/*"))
            }
        }

        CouiGroup(title = "关于与支持") {
            NavRow("GitHub 仓库", UpdateChecker.GITHUB_REPO, painter = githubPainter) {
                openUrl(context, UpdateChecker.GITHUB_REPO)
            }
            CouiDivider()
            NavRow("Gitee 仓库", UpdateChecker.GITEE_REPO, painter = giteePainter) {
                openUrl(context, UpdateChecker.GITEE_REPO)
            }
        }

        // Debug 专属：界面代号速查表。release 下 DebugMarks.index() 为空，整块不渲染。
        val marks = com.artk.tool.ui.coui.DebugMarks.index()
        if (marks.isNotEmpty()) {
            CouiGroup(title = "界面代号索引（仅 Debug）") {
                marks.forEach { line ->
                    androidx.compose.material3.Text(
                        text = line,
                        style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                        modifier = androidx.compose.ui.Modifier
                            .tag("artk:index:$line")
                            .padding(horizontal = 16.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }

}

private fun openUrl(context: android.content.Context, url: String) {
    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
}
