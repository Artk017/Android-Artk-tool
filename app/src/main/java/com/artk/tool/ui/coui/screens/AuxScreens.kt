package com.artk.tool.ui.coui.screens

import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.animation.AnimatedVisibility
import android.content.ClipData
import android.content.ClipboardManager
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
import com.itos.coui.dialog.CouiSingleChoiceItem
import com.itos.coui.dialog.SingleChoiceDialog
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
                Item { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "暂无日志"), kind = CouiTextKind.ItemSummary,
                    color = CouiPageDefaults.themeColors().summary) }
            } else {
                entries.take(200).forEachIndexed { index, e ->
                    if (index > 0) CouiDivider()
                    Item(
                        summary = {
                            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, e.message), kind = CouiTextKind.ItemSummary,
                                color = CouiPageDefaults.themeColors().summary)
                        }
                    ) {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "[${e.level}] ${e.tag}"), kind = CouiTextKind.ItemTitle,
                            color = CouiPageDefaults.themeColors().title)
                    }
                }
            }
        }
    }
}

@Composable
@OptIn(ExperimentalFoundationApi::class)
fun FeatureTestScreen(padding: PaddingValues, tick: MutableIntState) {
    val context = LocalContext.current
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue
    val task = remember { mutableStateOf(ProbeService.snapshot(context)) }
    val dexSnapshot = remember { DexOptimizer.snapshot(context) }
    val dex = remember { mutableStateOf(Triple(dexSnapshot.active, dexSnapshot.done, dexSnapshot.label)) }
    val dexTotal = remember { mutableIntStateOf(0) }
    val dexSuccess = remember { mutableIntStateOf(dexSnapshot.success) }
    val mainHandler = remember { android.os.Handler(android.os.Looper.getMainLooper()) }
    var selectedFeature by remember { mutableStateOf<com.artk.tool.core.Feature?>(null) }
    var crashExpanded by rememberSaveable { mutableStateOf(false) }

    DisposableEffect(context) {
        val receiver = object : android.content.BroadcastReceiver() {
            override fun onReceive(c: android.content.Context, intent: Intent) {
                when (intent.action) {
                    ProbeRunner.ACTION_PROBE_PROGRESS -> {
                        val done = intent.getIntExtra(ProbeRunner.EXTRA_DONE, 0)
                        val total = intent.getIntExtra(ProbeRunner.EXTRA_TOTAL, 0)
                        val label = intent.getStringExtra(ProbeRunner.EXTRA_LABEL).orEmpty()
                        task.value = ProbeService.Snapshot(true, if (label == "补充探测") "运行时补充" else "静态 DEX 扫描", done, total, label)
                    }
                    ProbeRunner.ACTION_STATIC_DONE, ProbeRunner.ACTION_DETECT_FINISHED -> {
                        task.value = ProbeService.snapshot(context)
                        tick.intValue++
                    }
                    ProbeRunner.ACTION_DETECT_FAILED -> {
                        task.value = ProbeService.snapshot(context)
                        crashExpanded = true
                        tick.intValue++
                    }
                    DexOptimizer.ACTION_PROGRESS -> {
                        dex.value = Triple(true, intent.getIntExtra(DexOptimizer.EXTRA_DONE, 0), intent.getStringExtra(DexOptimizer.EXTRA_LABEL).orEmpty())
                        dexTotal.intValue = intent.getIntExtra(DexOptimizer.EXTRA_TOTAL, 0)
                    }
                    DexOptimizer.ACTION_FINISHED -> {
                        dex.value = Triple(false, intent.getIntExtra(DexOptimizer.EXTRA_DONE, 0), "优化完成")
                        dexTotal.intValue = intent.getIntExtra(DexOptimizer.EXTRA_TOTAL, 0)
                        dexSuccess.intValue = intent.getIntExtra(DexOptimizer.EXTRA_SUCCESS, 0)
                        tick.intValue++
                    }
                }
            }
        }
        val filter = IntentFilter().apply {
            addAction(ProbeRunner.ACTION_PROBE_PROGRESS)
            addAction(ProbeRunner.ACTION_STATIC_DONE)
            addAction(ProbeRunner.ACTION_DETECT_FINISHED)
            addAction(ProbeRunner.ACTION_DETECT_FAILED)
            addAction(DexOptimizer.ACTION_PROGRESS)
            addAction(DexOptimizer.ACTION_FINISHED)
        }
        androidx.core.content.ContextCompat.registerReceiver(context, receiver, filter,
            androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED)
        onDispose { runCatching { context.unregisterReceiver(receiver) } }
    }

    val resultsByPackage = FeatureProbe.loadByPackage(context)
    val dexResults = DexOptimizer.packageResults(context)
    val featureById = com.artk.tool.core.FeatureCatalog.allFeatures.associateBy { it.id }
    val allResults = resultsByPackage.values.flatten()
    val found = allResults.count { it.status == FeatureProbe.Status.OK }
    val missed = allResults.count { it.status == FeatureProbe.Status.MISS }
    val scannedAt = FeatureProbe.lastProbeTime(context)
    val time = if (scannedAt > 0) SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(Date(scannedAt)) else "尚未扫描"
    val colors = CouiPageDefaults.themeColors()
    val lastFailure = ProbeRunner.lastTestFailure(context)
    val scanActive = task.value.active
    val dexActive = dex.value.first

    CouiPage(padding, scrollKey = "feature_test") {
        if (lastFailure != null) {
            CouiGroup(title = "最近崩溃信息") {
                Item(
                    modifier = Modifier.combinedClickable(onClick = { crashExpanded = !crashExpanded }, onLongClick = {
                        val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("crash", lastFailure))
                        Toast.makeText(context, "崩溃信息已复制", Toast.LENGTH_SHORT).show()
                    }),
                    summary = {
                        Text(
                            text = if (crashExpanded) lastFailure else lastFailure.lineSequence().take(2).joinToString("\n").take(220) + "\n点击展开 · 长按复制完整信息",
                            kind = CouiTextKind.ItemSummary,
                            color = colors.summary
                        )
                    }
                ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (crashExpanded) "收起异常详情" else "展开异常详情"), kind = CouiTextKind.ItemTitle, color = colors.title) }
            }
        }

        CouiGroup(title = "批量 Hook 扫描") {
            Item(
                icon = { Icon(ArtkIcons.Scan, null, Modifier.size(22.dp), tint = colors.accent) },
                summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "覆盖 ${com.artk.tool.core.StaticProbe.packagesToScan().size} 个目标包 · 上次 $time"), kind = CouiTextKind.ItemSummary, color = colors.summary) },
                trailing = {
                    com.itos.coui.button.Button(text = if (scanActive) "扫描中" else "开始扫描", onClick = {
                        if (scanActive || dexActive) return@Button
                        if (!ProbeRunner.canDetect(context)) Toast.makeText(context, "需要 root 权限才能扫描目标应用 DEX", Toast.LENGTH_LONG).show()
                        else ProbeService.start(context)
                    })
                }
            ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "静态定位 Hook 点"), kind = CouiTextKind.ItemTitle, color = colors.title) }
            if (scanActive) {
                CouiDivider()
                Item(summary = {
                    Column(Modifier.fillMaxWidth()) {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "${task.value.phase} · ${task.value.done}/${task.value.total} · ${task.value.label}"), kind = CouiTextKind.ItemSummary, color = colors.summary)
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(progress = { if (task.value.total > 0) task.value.done.toFloat() / task.value.total else 0f }, modifier = Modifier.fillMaxWidth(), color = colors.accent)
                    }
                }) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "任务进度"), kind = CouiTextKind.ItemTitle, color = colors.title) }
            }
            CouiDivider()
            Item(summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "已定位 $found · 未定位 $missed · 共 ${allResults.size} 项"), kind = CouiTextKind.ItemSummary, color = colors.summary) }) {
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "检测结果概览"), kind = CouiTextKind.ItemTitle, color = colors.title)
            }
        }

        CouiGroup(title = "DEX 优化") {
            Item(
                icon = { Icon(ArtkIcons.Optimize, null, Modifier.size(22.dp), tint = colors.accent) },
                summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "逐包重新编译，并强制停止成功优化的宿主应用以重新注入"), kind = CouiTextKind.ItemSummary, color = colors.summary) },
                trailing = {
                    com.itos.coui.button.Button(text = if (dexActive) "优化中" else "开始优化", onClick = {
                        if (scanActive || dexActive) return@Button
                        val packages = DexOptimizer.targetPackages()
                        if (!ProbeRunner.canDetect(context)) Toast.makeText(context, "需要 root 权限", Toast.LENGTH_SHORT).show()
                        else DexOptimizer.optimize(context, packages, onResult = { _, _ -> }, onDone = { _, _ -> })
                    })
                }
            ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "批量优化目标应用"), kind = CouiTextKind.ItemTitle, color = colors.title) }
            if (dexActive || dex.value.second > 0) {
                CouiDivider()
                Item(summary = {
                    Column(Modifier.fillMaxWidth()) {
                        val progress = if (dexTotal.intValue > 0) dex.value.second.toFloat() / dexTotal.intValue else 0f
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (dexActive) "${dex.value.second}/${dexTotal.intValue} · ${dex.value.third}" else "完成 ${dex.value.second} 包 · 成功 ${dexSuccess.intValue}"), kind = CouiTextKind.ItemSummary, color = colors.summary)
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(progress = { progress.coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth(), color = colors.accent)
                    }
                }) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "优化进度"), kind = CouiTextKind.ItemTitle, color = colors.title) }
            }
        }

        CouiGroup(title = "结果报告") {
            Item(
                icon = { Icon(ArtkIcons.Copy, null, Modifier.size(22.dp), tint = colors.accent) },
                summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "复制当前探测报告，便于定位未命中的 Hook 点"), kind = CouiTextKind.ItemSummary, color = colors.summary) },
                onClick = {
                    val (ok, detail) = ProbeRunner.copyReport(context)
                    Toast.makeText(context, if (ok) "报告已复制${detail?.let { "：$it" }.orEmpty()}" else "复制失败：$detail", Toast.LENGTH_LONG).show()
                }
            ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "复制探测报告"), kind = CouiTextKind.ItemTitle, color = colors.title) }
        }

        if (resultsByPackage.isEmpty()) {
            CouiGroup(title = "扫描结果") {
                Item { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "尚无结果。批量扫描会先检查所有目标包的 DEX，再向当前运行的宿主进程请求运行时补充。"), kind = CouiTextKind.ItemSummary, color = colors.summary) }
            }
        } else {
            resultsByPackage.toSortedMap().forEach { (pkg, rows) ->
                val appName = rows.firstNotNullOfOrNull { featureById[it.featureId]?.scope?.label } ?: pkg
                var expanded by rememberSaveable(pkg) { mutableStateOf(false) }
                CouiGroup(title = "$appName · ${rows.size}") {
                    Item(
                        modifier = Modifier.combinedClickable(onClick = { expanded = !expanded }, onLongClick = { expanded = !expanded }),
                        summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "$pkg · 最近扫描 $time" + (dexResults[pkg]?.let { " · DEX ${if (it) "成功" else "失败"}" } ?: "")), kind = CouiTextKind.ItemSummary, color = colors.summary) }
                    ) {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (expanded) "⌄ 宿主应用（点击收起）" else "› 宿主应用（点击展开）"), kind = CouiTextKind.ItemTitle, color = colors.title)
                    }
                    AnimatedVisibility(visible = expanded) {
                        Column {
                            rows.sortedBy { featureById[it.featureId]?.title ?: it.featureId }.forEach { result ->
                                val feature = featureById[result.featureId]
                                CouiDivider()
                                Item(
                                    modifier = Modifier.combinedClickable(
                                        onClick = { },
                                        onLongClick = { selectedFeature = feature }
                                    ),
                                    summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, result.detail), kind = CouiTextKind.ItemSummary, color = colors.summary) }
                                ) {
                                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, feature?.title ?: result.featureId), kind = CouiTextKind.ItemTitle, color = colors.title)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val target = selectedFeature
    SingleChoiceDialog(
        visible = target != null,
        onDismissRequest = { selectedFeature = null },
        title = target?.title?.takeIf { it.isNotBlank() } ?: "功能操作",
        items = listOf(
            CouiSingleChoiceItem("copy", "复制名称"),
            CouiSingleChoiceItem("test", "测试功能")
        ),
        selectedValue = "",
        onItemSelected = { action ->
            target?.let { feature ->
                if (action == "copy") {
                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("feature", feature.title))
                    Toast.makeText(context, "已复制：${feature.title}", Toast.LENGTH_SHORT).show()
                } else {
                    if (!ProbeRunner.canDetect(context)) {
                        Toast.makeText(context, "需要 root 权限才能测试 Hook 点", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "正在测试：${feature.title}", Toast.LENGTH_SHORT).show()
                        ProbeRunner.testFeature(context, feature) { message ->
                            mainHandler.post { Toast.makeText(context, message, Toast.LENGTH_LONG).show(); tick.intValue++ }
                        }
                    }
                }
            }
            selectedFeature = null
        }
    )
}

@Composable
fun UiSettingsScreen(padding: PaddingValues, tick: MutableIntState) {
    val context = LocalContext.current
    var revision by remember { mutableIntStateOf(0) }
    @Suppress("UNUSED_VARIABLE") val revisionRead = revision + tick.intValue

    val colorMode = ThemePrefs.colorMode(context)
    val style = ThemePrefs.style(context)
    val lang = ThemePrefs.language(context)
    val animMs = com.artk.tool.core.UiPrefs.animMs(context)
    val animOptions = listOf("关闭", "快速", "标准", "舒缓")
    val animValues = listOf(0, 160, 220, 300)
    val animIndex = animValues.indexOf(animMs).takeIf { it >= 0 } ?: 2
    val dark = ThemePrefs.isDark(context)

    CouiPage(padding, scrollKey = "ui_settings") {
        CouiGroup(title = "实时预览") {
            UiPreviewFrame(
                styleName = ThemePrefs.STYLES[style],
                dark = dark,
                animMs = animMs
            )
        }

        CouiGroup(title = "外观") {
            ModeSelectRow("颜色模式", ThemePrefs.COLOR_MODES[colorMode], ThemePrefs.COLOR_MODES.toList(), colorMode, ArtkIcons.Contrast) {
                ThemePrefs.setColorMode(context, it)
                revision++
                tick.intValue++
            }
            CouiDivider()
            ModeSelectRow("主题风格", ThemePrefs.STYLES[style], ThemePrefs.STYLES.toList(), style, ArtkIcons.Palette) {
                ThemePrefs.setStyle(context, it)
                revision++
                tick.intValue++
            }
            CouiDivider()
            val languageChoice = (lang - ThemePrefs.LANG_SIMPLIFIED).coerceIn(0, ThemePrefs.LANGUAGES.lastIndex)
            ModeSelectRow("界面语言", ThemePrefs.LANGUAGES[languageChoice], ThemePrefs.LANGUAGES.toList(), languageChoice, ArtkIcons.Language) {
                ThemePrefs.setLanguage(context, it + ThemePrefs.LANG_SIMPLIFIED)
                revision++
                tick.intValue++
                com.artk.tool.ui.ThemeActivity.applyLanguage(context)
            }
        }

        CouiGroup(title = "页面切换") {
            ModeSelectRow(
                title = "切换动画",
                value = animOptions[animIndex],
                options = animOptions,
                currentIndex = animIndex,
                icon = ArtkIcons.Tune
            ) {
                com.artk.tool.core.UiPrefs.setAnimMs(context, animValues[it])
                revision++
                tick.intValue++
            }
        }
    }
}

/** 当前首页的缩略预览：信息头、真实模块状态行与 COUI 底栏保持同一结构。 */
@Composable
private fun UiPreviewFrame(
    styleName: String,
    dark: Boolean,
    animMs: Int
) {
    val context = LocalContext.current
    val colors = CouiPageDefaults.themeColors()
    val masterOn = com.artk.tool.core.ModulePrefs.isMasterEnabled(context)
    val serviceReady = com.artk.tool.core.ModulePrefs.isRemoteReady
    val rootGranted = com.artk.tool.core.RunGate.isRootGranted(context)
    val stateKey = "$styleName-$dark-$animMs-$masterOn-$serviceReady-$rootGranted"

    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(colors.background)
            .border(1.dp, colors.divider, RoundedCornerShape(24.dp))
            .padding(12.dp)
    ) {
        AnimatedContent(
            targetState = stateKey,
            transitionSpec = { CouiMotion.pageTransform(CouiMotion.Direction.Tab, animMs) },
            label = "currentHomePreview"
        ) {
            Column(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "Artk Tool"), kind = CouiTextKind.TopBar, color = colors.title)
                    Spacer(Modifier.weight(1f))
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "$styleName · ${if (dark) "深色" else "浅色"}"), kind = CouiTextKind.ItemSummary, color = colors.summary)
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth()
                        .background(colors.card, RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(ArtkIcons.Apps, null, Modifier.size(40.dp), tint = colors.accent)
                    Spacer(Modifier.size(12.dp))
                    Column {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "Artk Tool"), kind = CouiTextKind.ItemTitle, color = colors.title)
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "v${com.artk.tool.BuildConfig.VERSION_NAME} · ${if (masterOn) "模块已生效" else "模块已关闭"}"), kind = CouiTextKind.ItemSummary, color = colors.summary)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Group(title = "模块状态", colors = colors) {
                    Item(
                        icon = { Icon(ArtkIcons.Apps, null, Modifier.size(20.dp), tint = colors.accent) },
                        summary = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (masterOn) "已启用 · 功能开关生效中" else "已关闭 · 所有功能暂停"), kind = CouiTextKind.ItemSummary, color = colors.summary) },
                        trailing = { Switch(checked = masterOn, onCheckedChange = null, enabled = false) }
                    ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "模块总开关"), kind = CouiTextKind.ItemTitle, color = colors.title) }
                    Divider()
                    Item(
                        icon = { Icon(ArtkIcons.Shield, null, Modifier.size(20.dp), tint = colors.accent) },
                        trailing = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (serviceReady || rootGranted) "已授权" else "未授权"), kind = CouiTextKind.ItemValue, color = colors.summary) }
                    ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "Root 授权"), kind = CouiTextKind.ItemTitle, color = colors.title) }
                    Divider()
                    Item(
                        icon = { Icon(ArtkIcons.Module, null, Modifier.size(20.dp), tint = colors.accent) },
                        trailing = { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (serviceReady) "已激活" else "未激活"), kind = CouiTextKind.ItemValue, color = colors.summary) }
                    ) { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "LSPosed 状态"), kind = CouiTextKind.ItemTitle, color = colors.title) }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(colors.card)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf(
                        "功能" to ArtkIcons.Apps,
                        "主页" to ArtkIcons.Home,
                        "搜索" to ArtkIcons.Search,
                        "设置" to ArtkIcons.Settings
                    ).forEachIndexed { index, (label, icon) ->
                        val selected = index == 1
                        Column(
                            Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) colors.accent.copy(alpha = 0.12f) else androidx.compose.ui.graphics.Color.Transparent)
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(icon, null, Modifier.size(18.dp), tint = if (selected) colors.accent else colors.summary)
                            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, label), kind = CouiTextKind.ItemSummary, color = if (selected) colors.accent else colors.summary)
                        }
                    }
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
        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, label), kind = CouiTextKind.ItemSummary, color = colors.title)
    }
}





