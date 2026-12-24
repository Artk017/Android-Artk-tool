package com.artk.tool.ui.coui

import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import com.itos.coui.topappbar.TopAppBarButton
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import android.widget.Toast
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.Dialog
import com.itos.coui.dialog.CouiDialogPlacement
import com.itos.coui.sheet.BottomSheet
import com.artk.tool.core.ScopeRestart
import com.artk.tool.core.RootShell
import com.artk.tool.core.ScopeProcess
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.core.view.WindowCompat
import androidx.compose.ui.unit.dp
import com.artk.tool.core.ThemePrefs
import com.artk.tool.core.UiPrefs
import com.artk.tool.ui.coui.screens.CategoryScreen
import com.artk.tool.ui.coui.screens.ChatListScreen
import com.artk.tool.ui.coui.screens.FeatureTestScreen
import com.artk.tool.ui.coui.screens.FeaturesScreen
import com.artk.tool.ui.coui.screens.HomeScreen
import com.artk.tool.ui.coui.screens.SearchScreen
import com.artk.tool.ui.coui.screens.SettingsScreen
import com.artk.tool.ui.coui.screens.SoftwareGroupScreen
import com.artk.tool.ui.coui.screens.UiSettingsScreen
import com.itos.coui.icons.CouiIcons
import com.artk.tool.ui.coui.ArtkIcons
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Scaffold
import com.itos.coui.navigation.CouiNavigationBarDefaults
import com.itos.coui.navigation.CouiNavigationItem
import com.itos.coui.navigation.NavigationBar
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.theme.CouiPresets
import com.itos.coui.theme.CouiTheme
import com.itos.coui.topappbar.TopAppBar

/** 导航栈持有者，供各页面打开/关闭二级页。 */
class NavState(
    val stack: SnapshotStateList<Screen>,
    val tab: MutableIntState
) {
    /** 最近一次导航的方向，决定页面过渡动线（推进/返回/切页签）。 */
    val direction = mutableStateOf(CouiMotion.Direction.Tab)

    /** 页面退出（back/切tab）时重置滚动位置；进入子页再返回则由 PageScrollMemory 保留。 */
    private fun resetScroll(screen: Screen) {
        val key = when (screen) {
            Screen.Home -> "home"
            Screen.Features -> "features"
            is Screen.SoftwareGroup -> "software_group"
            Screen.ChatList -> "chatlist"
            Screen.FeatureTest -> "feature_test"
            Screen.UiSettings -> "ui_settings"
            Screen.Search -> "search"
            Screen.Settings -> "settings"
            is Screen.Category -> "category_${screen.title}"
        }
        PageScrollMemory.offsets.remove(key)
    }

    fun open(screen: Screen) {
        direction.value = CouiMotion.Direction.Push
        stack.add(screen)
    }
    fun back() {
        if (stack.isNotEmpty()) {
            direction.value = CouiMotion.Direction.Pop
            resetScroll(stack.removeAt(stack.lastIndex))
        }
    }
    fun selectTab(index: Int) {
        direction.value = CouiMotion.Direction.Tab
        applyTab(index)
    }

    /** 左右滑动切页签：动线跟随手势方向；越界由调用方拦截，不产生循环跳转。 */
    fun swipeTab(index: Int) {
        direction.value = if (index > tab.intValue) CouiMotion.Direction.TabNext
        else CouiMotion.Direction.TabPrev
        applyTab(index)
    }

    private fun applyTab(index: Int) {
        stack.forEach { resetScroll(it) }
        tab.intValue = index
        stack.clear()
    }
    val current: Screen get() = stack.lastOrNull() ?: RootTab.values()[tab.intValue].screen
}

@Composable
fun ArtkRoot() {
    val tab = rememberSaveable { mutableIntStateOf(RootTab.HOME.ordinal) }
    // 保存导航栈的 key 列表：Activity 被系统回收后重建仍能返回上一页，而非直接退到桌面
    val savedStackKeys = rememberSaveable { mutableStateListOf<String>() }
    // 首次组合就同步还原二级栈，避免恢复后的第一帧 BackHandler 仍为 disabled，
    // 用户刚回到应用时侧滑会直接把 Activity 退出到桌面。
    val stack = remember {
        mutableStateListOf<Screen>().apply {
            savedStackKeys.mapNotNull { screenFromKey(it) }.forEach { add(it) }
        }
    }
    // 栈变化时同步到可保存的 key 列表
    LaunchedEffect(stack.size, stack.lastOrNull()) {
        savedStackKeys.clear()
        savedStackKeys.addAll(stack.map { it.saveKey() })
    }
    val nav = remember { NavState(stack, tab) }
    val tick = rememberPrefTick()
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue
    val context = LocalContext.current
    PreloadAppIcons()
    val animMs = UiPrefs.animMs(context)
    var restartChooserOpen by remember { mutableStateOf(false) }
    // COUI BottomSheet 需要 MutableState<Boolean> 句柄，而不是 by 委托
    val scopeChooserVisible = remember { mutableStateOf(false) }

    // 保持返回回调挂在根组合层，不随主题内容重建；enabled 由已同步恢复的栈决定。
    BackHandler(enabled = stack.isNotEmpty()) { nav.back() }

    // 主题设置真正驱动 COUI：深浅与强调色都从偏好读取，切换后无需重建 Activity
    val dark = ThemePrefs.isDark(context)
    val scheme = (if (dark) CouiPresets.Dark else CouiPresets.Light)
        .copy(accent = accentFor(ThemePrefs.style(context)))
    // 状态栏跟随 COUI 深浅：深色界面用浅色状态栏图标，否则用户看不见
    val view = LocalView.current
    DisposableEffect(dark, view) {
        val activity = view.context as? ComponentActivity
        if (activity != null && !view.isInEditMode) {
            val window = activity.window
            window.statusBarColor = scheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !dark
        }
        onDispose { }
    }

    CouiTheme(darkTheme = dark, colorScheme = scheme) {
        val screen = nav.current
        val title = DebugMarks.mark(DebugMarks.pageCode(screen), screenTitle(context, screen))
        val colors = CouiPageDefaults.themeColors()

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        // 标题跟着页面节奏柔和切换，且不与旧标题重叠
                        AnimatedContent(
                            targetState = title,
                            transitionSpec = {
                                if (animMs <= 0) androidx.compose.animation.EnterTransition.None togetherWith
                                    androidx.compose.animation.ExitTransition.None
                                else CouiMotion.TitleEnter togetherWith CouiMotion.TitleExit
                            },
                            label = "topBarTitle"
                        ) { t -> Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, t), kind = CouiTextKind.TopBar) }
                    },
                    actions = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                            // 重启与软重启合并为一个入口，点击后自行选择
                            TopAppBarButton(onClick = { restartChooserOpen = true }) {
                                Icon(painterResource(com.artk.tool.R.drawable.ic_restart), "重启")
                            }
                            // 没有待重启作用域时完全不显示
                            if (ScopeRestart.hasPending(context)) {
                                TopAppBarButton(onClick = { scopeChooserVisible.value = true }) {
                                    Icon(ArtkIcons.Scope, "重启作用域")
                                }
                            }
                        }
                    },
                    navigationIcon = {
                        if (stack.isNotEmpty() && Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                            TopAppBarButton(onClick = { nav.back() }) {
                                Icon(CouiIcons.Filled.Back, "返回")
                            }
                        }
                    }
                )
            },
            bottomBar = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    NavigationBar(
                        items = RootTab.values().mapIndexed { index, item ->
                            val icon = when (item) {
                                RootTab.FEATURES -> ArtkIcons.Apps
                                RootTab.HOME -> ArtkIcons.Home
                                RootTab.SEARCH -> ArtkIcons.Search
                                RootTab.SETTINGS -> ArtkIcons.Settings
                            }
                            CouiNavigationItem(
                                DebugMarks.mark(DebugMarks.tabCode(index), L10n.of(context, item.label)),
                                icon,
                                icon
                            )
                        },
                        selectedIndex = tab.intValue,
                        dark = dark,
                        material = CouiNavigationBarDefaults.material(dark = dark, themeTint = colors.accent),
                        selectedColor = colors.accent,
                        unselectedColor = colors.summary,
                        onSelection = { nav.selectTab(it) }
                    )
                } else {
                    Row(Modifier.fillMaxWidth().padding(8.dp)) {
                        RootTab.values().forEachIndexed { index, item ->
                            Switch(checked = tab.intValue == index, onCheckedChange = { nav.selectTab(index) })
                            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, item.label), kind = CouiTextKind.ItemTitle)
                        }
                    }
                }
            },
            containerColor = colors.background
        ) { padding ->
            // 页面切换：推进/返回用 COUI 官方曲线做视差滑动，切页签用无塌陷交叉淡入
            val direction = nav.direction.value
            AnimatedContent(
                targetState = screen,
                modifier = Modifier.pointerInput(stack.isEmpty(), screen) {
                    if (stack.isEmpty()) {
                        var distance = 0f
                        detectHorizontalDragGestures(
                            onDragStart = { distance = 0f },
                            onDragEnd = {
                                if (kotlin.math.abs(distance) > 56.dp.toPx()) {
                                    val step = if (distance < 0f) 1 else -1
                                    // 钳制到合法范围：最左往左滑 / 最右往右滑时 target 仍是当前页，
                                    // 直接忽略，既不循环跳转也不播放切换动画。
                                    val target = (tab.intValue + step).coerceIn(0, RootTab.values().lastIndex)
                                    if (target != tab.intValue) nav.swipeTab(target)
                                }
                            }
                        ) { _, delta -> distance += delta }
                    }
                },
                transitionSpec = { CouiMotion.pageTransform(direction, animMs) },
                label = "page"
            ) { target ->
                // 每个过渡页面自带不透明底色：层级推进时新页整屏实色覆盖旧页，
                // 否则非卡片区域透明，旧页文字会从顶/底部透出来形成叠影。
                Box(Modifier.fillMaxSize().background(colors.background)
                    .tag(DebugMarks.pageTag(target))
                ) {
                    when (target) {
                        Screen.Home -> HomeScreen(padding, nav, tick)
                        Screen.Features -> FeaturesScreen(padding, nav, tick)
                        Screen.Search -> SearchScreen(padding, nav, tick)
                        Screen.Settings -> SettingsScreen(padding, nav, tick)
                        is Screen.SoftwareGroup -> SoftwareGroupScreen(padding, nav, tick, target.title)
                        is Screen.Category -> CategoryScreen(padding, nav, tick, target.title)
                        Screen.ChatList -> ChatListScreen(padding, nav)
                        Screen.FeatureTest -> FeatureTestScreen(padding, tick)
                        Screen.UiSettings -> UiSettingsScreen(padding, tick)
                    }
                }
            }
        }

        // 重启方式：COUI 官方确认弹窗（标题 + 说明 + 胶囊按钮栏）。
        // 旧实现用 SingleChoiceDialog 的空白单选圈表示"点一下立即执行"的动作，语义与样式都不对；
        // 软重启属于破坏性操作，放在 neutral 槽位由 COUI 用警示色绘制。
        if (restartChooserOpen) {
            Dialog(
                onDismissRequest = { restartChooserOpen = false },
                placement = CouiDialogPlacement.Center,
                title = L10n.of(context, "重启"),
                message = L10n.of(context, "重启会强制停止全部待重启作用域；软重启会重启系统框架，保留系统应用更新"),
                confirmAction = CouiDialogAction(
                    text = L10n.of(context, "重启"),
                    onClick = {
                        restartChooserOpen = false
                        if (!ScopeRestart.restartAll(context, view) { tick.intValue++ }) {
                            Toast.makeText(context, L10n.of(context, "请先授权 root / 没有待重启作用域"), Toast.LENGTH_SHORT).show()
                        }
                    }
                ),
                neutralAction = CouiDialogAction(
                    text = L10n.of(context, "软重启"),
                    onClick = {
                        restartChooserOpen = false
                        runCatching {
                            RootShell.exec("ksud soft-reboot", timeoutSeconds = 6)
                            Toast.makeText(context, L10n.of(context, "已执行 soft-reboot（保留系统应用更新）"), Toast.LENGTH_SHORT).show()
                        }.onFailure {
                            Toast.makeText(context, L10n.of(context, "软重启失败：${it.message}"), Toast.LENGTH_SHORT).show()
                        }
                    }
                ),
                dismissAction = CouiDialogAction(
                    text = L10n.of(context, "取消"),
                    onClick = { restartChooserOpen = false }
                )
            )
        }

        // 重启作用域：COUI 底部操作面板，任意数量的待重启项都能装下，
        // 用分组卡片 + 行组件与设置页保持一致，点一项只重启那一项。
        val pendingScopes = ScopeRestart.pendingScopes(context)
        BottomSheet(
            visible = scopeChooserVisible,
            onDismissRequest = { scopeChooserVisible.value = false }
        ) {
            CouiGroup(title = L10n.of(context, "重启作用域")) {
                if (pendingScopes.isEmpty()) {
                    NavRow(L10n.of(context, "暂无待重启作用域"), enabled = false) {}
                } else {
                    pendingScopes.forEachIndexed { index, scope ->
                        if (index > 0) CouiDivider()
                        NavRow(scope.label, icon = ArtkIcons.Scope) {
                            scopeChooserVisible.value = false
                            if (!ScopeRestart.restart(context, scope, view) { tick.intValue++ }) {
                                Toast.makeText(context, L10n.of(context, "请先授权 root"), Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }
        }
    }
}

/** 主题风格 → COUI 强调色，让主题设置在 COUI 界面真正可见。 */
private fun accentFor(style: Int): Color = when (style) {
    ThemePrefs.STYLE_GREEN -> Color(0xFF129B6F)
    ThemePrefs.STYLE_ORANGE -> Color(0xFFF27A1C)
    ThemePrefs.STYLE_PURPLE -> Color(0xFF8B5CF6)
    ThemePrefs.STYLE_ROSE -> Color(0xFFE2508C)
    ThemePrefs.STYLE_GRAPHITE -> Color(0xFF5F6B7A)
    else -> Color(0xFF2B7DE9) // 科技蓝 = COUI 原生强调色
}

private fun screenTitle(context: android.content.Context, screen: Screen): String = L10n.of(context, when (screen) {
    Screen.Home -> "Artk Tool"
    Screen.Features -> "功能"
    Screen.Search -> "搜索"
    Screen.Settings -> "设置"
    is Screen.SoftwareGroup -> screen.title
    is Screen.Category -> screen.title
    Screen.ChatList -> "会话列表"
    Screen.FeatureTest -> "功能测试"
    Screen.UiSettings -> "界面设置"
})
