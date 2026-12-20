package com.artk.tool.ui.coui.screens

import androidx.compose.runtime.DisposableEffect
import android.content.Intent
import android.content.IntentFilter
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.foundation.combinedClickable
import kotlinx.coroutines.launch
import com.artk.tool.core.ProbeService
import com.artk.tool.core.ProbeRunner
import com.artk.tool.core.DexOptimizer
import com.artk.tool.ui.coui.ModeSelectRow
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.animation.AnimatedContent
import com.artk.tool.ui.coui.CouiMotion
import android.widget.Toast
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itos.coui.layout.Divider
import com.itos.coui.switch.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.artk.tool.core.AppLog
import com.artk.tool.core.FeatureProbe
import com.artk.tool.core.ThemePrefs
import com.artk.tool.ui.coui.ArtkIcons
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LogsScreen(padding: PaddingValues) {
    val entries = AppLog.snapshot().asReversed()
    CouiPage(padding) {
        CouiGroup(title = "运行日志 · ${entries.size} 条") {
            if (entries.isEmpty()) {
                Item { Text(text = "暂无日志", kind = CouiTextKind.ItemSummary,
                    color = CouiPageDefaults.themeColors().summary) }
            } else {
                entries.take(200).forEachIndexed { index, e ->
                    if (index > 0) CouiDivider()
                    Item(
                        summary = {
                            Text(text = e.message, kind = CouiTextKind.ItemSummary,
                                color = CouiPageDefaults.themeColors().summary)
                        }
                    ) {
                        Text(text = "[${e.level}] ${e.tag}", kind = CouiTextKind.ItemTitle,
                            color = CouiPageDefaults.themeColors().title)
                    }
                }
            }
        }
    }
}

@Composable
fun FeatureTestScreen(padding: PaddingValues, tick: MutableIntState) {
    val context = LocalContext.current
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue
    // 检测进度：订阅 ProbeService 广播，实时显示 0..100%
    var progress by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var progressLabel by remember { mutableStateOf("") }
    DisposableEffect(context) {
        val receiver = object : android.content.BroadcastReceiver() {
            override fun onReceive(c: android.content.Context, intent: Intent) {
                if (intent.action == com.artk.tool.core.ProbeRunner.ACTION_PROBE_PROGRESS) {
                    val done = intent.getIntExtra(com.artk.tool.core.ProbeRunner.EXTRA_DONE, 0)
                    val total = intent.getIntExtra(com.artk.tool.core.ProbeRunner.EXTRA_TOTAL, 0)
                    progress = done to total
                    progressLabel = intent.getStringExtra(com.artk.tool.core.ProbeRunner.EXTRA_LABEL) ?: ""
                } else if (intent.action == com.artk.tool.core.ProbeRunner.ACTION_DETECT_FINISHED) {
                    progress = null
                    progressLabel = ""
                    tick.intValue++  // 触发结果刷新
                }
            }
        }
        val filter = IntentFilter().apply {
            addAction(com.artk.tool.core.ProbeRunner.ACTION_PROBE_PROGRESS)
            addAction(com.artk.tool.core.ProbeRunner.ACTION_DETECT_FINISHED)
        }
        androidx.core.content.ContextCompat.registerReceiver(
            context, receiver, filter, androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
        )
        onDispose { runCatching { context.unregisterReceiver(receiver) } }
    }
    val results = FeatureProbe.loadAll(context)
    val at = FeatureProbe.lastProbeTime(context)
    val time = if (at > 0) SimpleDateFormat("MM-dd HH:mm", Locale.getDefault())
        .format(Date(at)) else "未探测"
    val okCount = results.values.count { it.status == FeatureProbe.Status.OK }
    val badCount = results.values.count { it.status == FeatureProbe.Status.MISS }
    val colors = CouiPageDefaults.themeColors()

    CouiPage(padding, scrollKey = "feature_test") {
        // 概览卡：探测统计
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(colors.card, RoundedCornerShape(18.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(ArtkIcons.Scan, contentDescription = null,
                modifier = Modifier.size(44.dp), tint = colors.accent)
            Spacer(Modifier.size(14.dp))
            Column(Modifier.weight(1f)) {
                Text(text = "Hook 点探测", kind = CouiTextKind.ItemTitle, color = colors.title)
                Spacer(Modifier.size(4.dp))
                Text(text = "最近探测 $time · 共 ${results.size} 项",
                    kind = CouiTextKind.ItemSummary, color = colors.summary)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = "$okCount 可用", kind = CouiTextKind.ItemValue, color = colors.accent)
                Text(text = "$badCount 不可用", kind = CouiTextKind.ItemValue, color = colors.summary)
            }
        }

        // 检测进度条（检测运行时显示）
        progress?.let { (done, total) ->
            Spacer(Modifier.size(8.dp))
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(colors.card, RoundedCornerShape(14.dp))
                    .padding(12.dp)
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "正在检测 $done/$total · $progressLabel",
                        kind = CouiTextKind.ItemSummary, color = colors.title,
                        modifier = Modifier.weight(1f))
                    Text(text = "${if (total > 0) done * 100 / total else 0}%",
                        kind = CouiTextKind.ItemValue, color = colors.accent)
                }
                Spacer(Modifier.size(8.dp))
                LinearProgressIndicator(
                    progress = { if (total > 0) done.toFloat() / total else 0f },
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.accent
                )
            }
        }
        // 检测工具：三个并排卡片按钮（图标在上、文字在下，整卡可点）
        Spacer(Modifier.size(4.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ToolCard(
                label = "一键检测", icon = ArtkIcons.Scan, modifier = Modifier.weight(1f),
                onClick = {
                    if (!ProbeRunner.canDetect(context)) {
                        Toast.makeText(context, "需要 root 权限", Toast.LENGTH_SHORT).show()
                    } else {
                        progress = 0 to 1
                        progressLabel = "准备中"
                        ProbeService.start(context)
                    }
                }
            )
            ToolCard(
                label = "优化 DEX", icon = ArtkIcons.Optimize, modifier = Modifier.weight(1f),
                onClick = {
                    Thread {
                        val packages = DexOptimizer.targetPackages()
                        packages.forEach { pkg ->
                            DexOptimizer.optimize(context, listOf(pkg)) { name, ok ->
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    Toast.makeText(context, "$name ${if (ok) "优化成功" else "优化失败"}",
                                        Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                        android.os.Handler(android.os.Looper.getMainLooper()).post {
                            Toast.makeText(context, "DEX 优化完成（${packages.size} 个包）", Toast.LENGTH_SHORT).show()
                            tick.intValue++
                        }
                    }.start()
                }
            )
            ToolCard(
                label = "复制结果", icon = ArtkIcons.Copy, modifier = Modifier.weight(1f),
                onClick = {
                    val (ok, detail) = ProbeRunner.copyReport(context)
                    Toast.makeText(context,
                        if (ok) "探测报告已复制${detail?.let { "：$it" }.orEmpty()}" else "复制失败：$detail",
                        Toast.LENGTH_LONG).show()
                }
            )
        }
        Spacer(Modifier.size(12.dp))

        // 探测结果按状态分组
        val groups = listOf(
            FeatureProbe.Status.OK to "可用",
            FeatureProbe.Status.MISS to "不可用",
            FeatureProbe.Status.SKIPPED to "已停用",
            FeatureProbe.Status.IN_APP to "无需注入"
        )
        groups.forEach { (status, label) ->
            val items = results.filter { it.value.status == status }
            if (items.isNotEmpty()) {
                CouiGroup(title = label) {
                    items.entries.forEachIndexed { index, (id, r) ->
                        if (index > 0) CouiDivider()
                        Item(
                            summary = {
                                Text(text = r.detail, kind = CouiTextKind.ItemSummary, color = colors.summary)
                            }
                        ) {
                            Text(text = id, kind = CouiTextKind.ItemTitle, color = colors.title)
                        }
                    }
                }
            }
        }
        if (results.isEmpty()) {
            CouiGroup(title = "探测结果") {
                Item { Text(text = "暂无探测结果，点上方「一键检测」开始",
                    kind = CouiTextKind.ItemSummary, color = colors.summary) }
            }
        }
    }
}

@Composable
fun UiSettingsScreen(padding: PaddingValues, tick: MutableIntState) {
    val context = LocalContext.current
    var revision by remember { mutableIntStateOf(0) }
    @Suppress("UNUSED_VARIABLE") val rev = revision

    val colorMode = ThemePrefs.colorMode(context)
    val style = ThemePrefs.style(context)
    val lang = ThemePrefs.language(context)

    val iconDark = ArtkIcons.Contrast
    val iconStyle = ArtkIcons.Palette
    val iconLang = ArtkIcons.Language

    CouiPage(padding, scrollKey = "ui_settings") {
        UiPreviewFrame(
            styleName = ThemePrefs.STYLES[style],
            dark = ThemePrefs.isDark(context),
            showHero = true,
            animMs = CouiMotion.DEFAULT_MS
        )

        CouiGroup(title = "外观") {
            ModeSelectRow("颜色模式", ThemePrefs.COLOR_MODES[colorMode], ThemePrefs.COLOR_MODES.toList(), colorMode, iconDark) {
                ThemePrefs.setColorMode(context, it); revision++; tick.intValue++
            }
            CouiDivider()
            ModeSelectRow("主题风格", ThemePrefs.STYLES[style], ThemePrefs.STYLES.toList(), style, iconStyle) {
                ThemePrefs.setStyle(context, it); revision++; tick.intValue++
            }
            CouiDivider()
            ModeSelectRow("界面语言", ThemePrefs.LANGUAGES[lang], ThemePrefs.LANGUAGES.toList(), lang, iconLang) {
                ThemePrefs.setLanguage(context, it); revision++; tick.intValue++
                com.artk.tool.ui.ThemeActivity.applyLanguage(context)
            }
        }

    }


}

/**
 * 真实界面预览：把主页的顶栏、状态卡、分组开关与底栏缩小放进一张卡里。
 * 深浅/主题色/状态卡/切换动画的任何改动都会在这里同步呈现。
 */
@Composable
private fun UiPreviewFrame(
    styleName: String,
    dark: Boolean,
    showHero: Boolean,
    animMs: Int
) {
    val colors = CouiPageDefaults.themeColors()
    val gridIcon = ArtkIcons.Apps
    val shieldIcon = ArtkIcons.Shield
    val sunIcon = ArtkIcons.Home
    val radarIcon = ArtkIcons.Search
    val settingIcon = ArtkIcons.Settings
    val brush = androidx.compose.ui.graphics.Brush.linearGradient(
        listOf(colors.accent.copy(alpha = 0.95f), colors.accent.copy(alpha = 0.62f))
    )

    Box(
        Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(410.dp)
            .clip(androidx.compose.foundation.shape.RoundedCornerShape(20.dp))
            .background(colors.background)
            .border(1.dp, colors.divider, androidx.compose.foundation.shape.RoundedCornerShape(20.dp))
    ) {
        Column(Modifier.fillMaxSize()) {
            // 模拟顶栏
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Text(text = "Artk Tool", kind = CouiTextKind.TopBar, color = colors.title)
                Spacer(Modifier.weight(1f))
                Text(text = "$styleName · ${if (dark) "深色" else "浅色"}",
                    kind = CouiTextKind.ItemSummary, color = colors.summary)
            }

            AnimatedContent(
                targetState = "$styleName-$dark",
                transitionSpec = {
                    CouiMotion.pageTransform(CouiMotion.Direction.Tab, animMs)
                },
                label = "previewTheme"
            ) {
                Column(Modifier.fillMaxWidth()) {
                    if (showHero) {
                        Box(
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
                                .background(brush, androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Column {
                                Text(text = "COLOROS 17", kind = CouiTextKind.ItemSummary,
                                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.85f))
                                Spacer(Modifier.height(4.dp))
                                Text(text = "模块已生效", kind = CouiTextKind.ItemTitle,
                                    color = androidx.compose.ui.graphics.Color.White)
                            }
                        }
                    }
                    Group(title = "模块状态", colors = CouiPageDefaults.themeColors()) {
                        Item(
                            icon = { Icon(shieldIcon, null, Modifier.size(20.dp), tint = colors.accent) },
                            summary = { Text(text = "已启用 · 功能开关生效中",
                                kind = CouiTextKind.ItemSummary, color = colors.summary) },
                            trailing = { Switch(checked = true, onCheckedChange = { }) }
                        ) {
                            Text(text = "模块总开关", kind = CouiTextKind.ItemTitle, color = colors.title)
                        }

                        Divider()
                        Item(
                            icon = { Icon(gridIcon, null, Modifier.size(20.dp), tint = colors.accent) },
                            trailing = { Text(text = "已就绪", kind = CouiTextKind.ItemValue,
                                color = colors.summary) }
                        ) {
                            Text(text = "LSPosed 状态", kind = CouiTextKind.ItemTitle, color = colors.title)
                        }

                    }
                }
            }

            Spacer(Modifier.weight(1f))
            // 模拟底部胶囊导航（第一项高亮，跟随主题强调色）
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Row(
                    Modifier.background(colors.card, androidx.compose.foundation.shape.RoundedCornerShape(24.dp))
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(28.dp)
                ) {
                    Icon(gridIcon, null, Modifier.size(20.dp), tint = colors.accent)
                    Icon(sunIcon, null, Modifier.size(20.dp), tint = colors.summary)
                    Icon(radarIcon, null, Modifier.size(20.dp), tint = colors.summary)
                    Icon(settingIcon, null, Modifier.size(20.dp), tint = colors.summary)
                }
            }
        }
    }
}


/** 功能测试页的并排工具卡：图标 + 文字，整卡可点。 */
@Composable
private fun ToolCard(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val colors = CouiPageDefaults.themeColors()
    Column(
        modifier
            .height(62.dp)
            .background(colors.card, RoundedCornerShape(12.dp))
            .combinedClickable(onClick = onClick)
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(19.dp), tint = colors.accent)
        Spacer(Modifier.size(3.dp))
        Text(text = label, kind = CouiTextKind.ItemSummary, color = colors.title)
    }
}
