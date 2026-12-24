package com.artk.tool.ui.coui.screens

import androidx.core.graphics.drawable.toBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.ImageBitmap
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import com.artk.tool.core.Feature
import com.artk.tool.core.BrowserNotificationController
import com.artk.tool.core.FeatureCatalog
import com.artk.tool.core.FeatureKind
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeRestart
import com.artk.tool.core.ScopeProcess
import com.artk.tool.core.visible
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.FeatureSwitchRow
import com.artk.tool.ui.coui.ModeSelectRow
import com.artk.tool.ui.coui.NavRow
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.RestartHintBar
import com.artk.tool.ui.coui.runFeatureTest
import com.artk.tool.ui.coui.Screen
import com.itos.coui.icons.CouiIcons
import com.artk.tool.ui.coui.ArtkIcons
import kotlinx.coroutines.delay

/**
 * 分类详情页。
 * 属于「软件相关」的分类按 [FeatureKind] 拆成「广告类」「设置类」两个 COUI Group；
 * 其余分类保持单一分组。
 */
@Composable
fun CategoryScreen(
    padding: PaddingValues,
    nav: NavState,
    tick: MutableIntState,
    title: String
) {
    val context = LocalContext.current
    val view = LocalView.current
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue

    // 浏览器分类：后台校正「关闭通知」开关与系统实际权限状态（浏览器更新后可能被重置）
    LaunchedEffect(title) {
        if (title == "浏览器") {
            BrowserNotificationController.syncStateToPrefs(context) { changed ->
                if (changed) tick.intValue++
            }
        }
        // 进入常规软件分类页时静默探测一次运行态（问题5：供重启判断用，避免改设置时跑 root）
        val pkg = FeatureCatalog.sections.firstOrNull { it.title == title }?.targetPackage
        pkg?.let { packageName ->
            ScopeProcess.entries.firstOrNull { it.packageName == packageName && !it.isSystem }
                ?.let { scope -> ScopeRestart.probeRunningStateAsync(scope) }
        }
    }

    // 每次改动设置，只要存在待重启作用域就出现 COUI 提示条（自动消失）
    val firstCompose = remember { mutableStateOf(true) }
    var hintVisible by remember { mutableStateOf(false) }
    LaunchedEffect(revision) {
        if (firstCompose.value) {
            firstCompose.value = false
            return@LaunchedEffect
        }
        // revision 变化会取消上一次的 delay 协程，所以这里必须覆盖两种情况：
        // 有待重启项 → 显示并延时关闭；无待重启项（比如改回原值）→ 立即关闭，
        // 否则旧的显示状态会一直残留（改 A=1 再改回 0 提示条不消失）。
        if (ScopeRestart.hasPending(context)) {
            hintVisible = true
            delay(4500)
            hintVisible = false
        } else {
            hintVisible = false
        }
    }

    val section = FeatureCatalog.sections.firstOrNull { it.title == title } ?: return
    val visible = section.features.visible(context)
    // 带 targetPackage 的功能显示真实应用图标，未安装则置灰
    val featureIcons: Map<String, ImageBitmap> = visible.mapNotNull { f ->
        val pkg = f.targetPackage ?: return@mapNotNull null
        val installed = runCatching {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(pkg, 0); true
        }.getOrDefault(false)
        if (!installed) return@mapNotNull null
        val bmp = runCatching {
            val d = context.packageManager.getApplicationIcon(pkg)
            (d as? android.graphics.drawable.BitmapDrawable)?.bitmap?.asImageBitmap()
                ?: d.toBitmap().asImageBitmap()
        }.getOrNull()
        bmp?.let { f.id to it }
    }.toMap()
    fun isInstalled(f: com.artk.tool.core.Feature): Boolean {
        val pkg = f.targetPackage ?: return true
        return runCatching {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(pkg, 0); true
        }.getOrDefault(false)
    }
    // CouiIcons 的 getter 是 @Composable：在循环外一次性取值，
    // 循环内只传 ImageVector 值，避免多个组合位置复用导致图标漏画
    val adIcon = ArtkIcons.Block
    val settingsIcon = ArtkIcons.Tune
    val actionIcon = ArtkIcons.Chat
    val groups: List<Pair<String, List<Feature>>> =
        if (FeatureCatalog.isSoftwareSection(title)) {
            FeatureCatalog.byKind(section).map { (kind, list) ->
                kind.label to list.visible(context)
            }
        } else {
            listOf("功能" to visible)
        }

    Box(Modifier.fillMaxSize()) {
        CouiPage(padding, scrollKey = "category_$title") {
            groups.forEach { (groupTitle, features) ->
                CouiGroup(title = groupTitle) {
                    features.forEachIndexed { index, feature ->
                        if (index > 0) CouiDivider()
                        key(feature.id) {
                            when {
                                feature.isAction -> NavRow(
                                    feature.title,
                                    icon = actionIcon,
                                    debugCode = com.artk.tool.ui.coui.DebugMarks.featureCode(feature.id),
                                    debugTag = com.artk.tool.ui.coui.DebugMarks.featureTag(feature),
                                    onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } }
                                ) { onAction(context, feature, nav) }
                                feature.isModeFeature -> {
                                    val mode = ModulePrefs.getMode(context, feature.id)
                                    val idx = mode.toIntOrNull() ?: 0
                                    ModeSelectRow(
                                        title = feature.title,
                                        value = feature.modeOptions.getOrNull(idx) ?: "默认",
                                        options = feature.modeOptions,
                                        currentIndex = idx,
                                        icon = settingsIcon,
                                        imageBitmap = featureIcons[feature.id],
                                        enabled = feature.implemented && isInstalled(feature),
                                        debugCode = com.artk.tool.ui.coui.DebugMarks.featureCode(feature.id),
                                        debugTag = com.artk.tool.ui.coui.DebugMarks.featureTag(feature),
                                        onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } }
                                    ) { selected ->
                                        ModulePrefs.setMode(context, feature.id, selected.toString())
                                        ScopeRestart.handleRegularAppChange(context, feature.scope)
                                        tick.intValue++
                                    }
                                }
                                feature.feasibility != com.artk.tool.core.Feasibility.NOT_APPLICABLE ->
                                    FeatureSwitchRow(
                                        feature, tick,
                                        icon = if (feature.kind == FeatureKind.AD) adIcon else settingsIcon,
                                        onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } }
                                    )
                                else -> NavRow(
                                    feature.title,
                                    icon = settingsIcon,
                                    value = "暂不可用",
                                    debugCode = com.artk.tool.ui.coui.DebugMarks.featureCode(feature.id),
                                    debugTag = com.artk.tool.ui.coui.DebugMarks.featureTag(feature),
                                    onTestFeature = { runFeatureTest(context, feature) { tick.intValue++ } }
                                ) { }
                            }

                        }
                    }
                }
            }

            // Telegram 专属工具入口（读取会话列表是工具型功能，不是开关）
            if (title == "Telegram") {
                CouiGroup(title = "工具") {
                    NavRow("读取并查看会话列表", icon = actionIcon) { nav.open(Screen.ChatList) }
                }
            }
        }

        RestartHintBar(
            visible = hintVisible,
            message = "设置已保存，需重启作用域后生效",
            onRestart = {
                if (!ScopeRestart.restartAll(context, view) { tick.intValue++ })
                    Toast.makeText(context, "请先授权 root", Toast.LENGTH_SHORT).show()
            },
            onDismiss = { hintVisible = false }
        )
    }
}

private fun onAction(
    context: android.content.Context,
    feature: Feature,
    nav: NavState
) {
    when (feature.id) {
        com.artk.tool.hook.telegram.ChatListHook.FEATURE_ID -> nav.open(Screen.ChatList)
    }
}

