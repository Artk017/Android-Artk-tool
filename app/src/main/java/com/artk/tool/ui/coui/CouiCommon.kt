package com.artk.tool.ui.coui

import android.content.ClipData
import android.content.ClipboardManager
import android.widget.Toast
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.combinedClickable
import com.itos.coui.button.Button
import androidx.compose.foundation.layout.width
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.alpha
import com.itos.coui.scroll.couiVerticalScroll
import com.itos.coui.scroll.rememberCouiOverscrollEffect
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.coroutines.delay
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.dp
import com.artk.tool.core.Feature
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ScopeRestart
import com.artk.tool.core.FeatureControllerDispatch
import com.artk.tool.core.ProbeRunner
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Divider
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text

/** 页面路由：底栏 4 个根页 + 若干二级页。 */
sealed interface Screen {
    data object Home : Screen
    data object Features : Screen
    data object Search : Screen
    data object Settings : Screen
    data class SoftwareGroup(val title: String) : Screen
    data class Category(val title: String) : Screen
    data object ChatList : Screen
    data object Logs : Screen
    data object FeatureTest : Screen
    data object UiSettings : Screen
}

/** Screen 路由序列化：用于 rememberSaveable 保存导航栈（Activity 重建后恢复，避免侧滑直接退桌面）。 */
fun Screen.saveKey(): String = when (this) {
    Screen.Home -> "home"
    Screen.Features -> "features"
    Screen.Search -> "search"
    Screen.Settings -> "settings"
    Screen.ChatList -> "chatlist"
    Screen.Logs -> "logs"
    Screen.FeatureTest -> "featuretest"
    Screen.UiSettings -> "uisettings"
    is Screen.SoftwareGroup -> "softwaregroup:${title}"
    is Screen.Category -> "category:${title}"
}

fun screenFromKey(key: String): Screen? {
    val idx = key.indexOf(':')
    val kind = if (idx >= 0) key.substring(0, idx) else key
    val arg = if (idx >= 0) key.substring(idx + 1) else ""
    return when (kind) {
        "home" -> Screen.Home
        "features" -> Screen.Features
        "search" -> Screen.Search
        "settings" -> Screen.Settings
        "chatlist" -> Screen.ChatList
        "logs" -> Screen.Logs
        "featuretest" -> Screen.FeatureTest
        "uisettings" -> Screen.UiSettings
        "softwaregroup" -> Screen.SoftwareGroup(arg)
        "category" -> Screen.Category(arg)
        else -> null
    }
}

enum class RootTab(val label: String) {
    FEATURES("功能"), HOME("主页"), SEARCH("搜索"), SETTINGS("设置");

    val screen: Screen get() = when (this) {
        FEATURES -> Screen.Features
        HOME -> Screen.Home
        SEARCH -> Screen.Search
        SETTINGS -> Screen.Settings
    }
}

/** 开关状态刷新：ModulePrefs 走 RemotePreferences，写入后靠 tick 触发重组。 */
@Composable
fun rememberPrefTick(): MutableIntState = remember { mutableIntStateOf(0) }

/** 页面滚动位置记忆：按 scrollKey 保存，返回上一页时恢复（进程内存，退出 App 后清空）。 */
object PageScrollMemory {
    val offsets = mutableMapOf<String, Int>()
}

/** 可滚动的 COUI 页面容器（配合 Scaffold 的 padding）。 */
@Composable
fun CouiPage(
    padding: PaddingValues,
    scrollKey: String? = null,
    content: @Composable () -> Unit
) {
    // 用全局记忆恢复滚动位置：AnimatedContent 切换页会 dispose 子页，
    // rememberSaveable 在该层级会丢，故用进程级 map 按 key 保存。
    val scrollState = rememberScrollState(scrollKey?.let { PageScrollMemory.offsets[it] } ?: 0)
    // COUI 官方滚动：SpringOverScroller 惯性 + 边缘拉伸回弹，取代 Compose 默认 spline，
    // 与系统设置页的滚动手感一致。
    val overscroll = rememberCouiOverscrollEffect()
    DisposableEffect(scrollKey) {
        onDispose {
            if (scrollKey != null) PageScrollMemory.offsets[scrollKey] = scrollState.value
        }
    }
    // 文档要求：普通 Column 配滚动时 padding / consumeWindowInsets 放在滚动之后
    Column(
        Modifier
            .fillMaxSize()
            .couiVerticalScroll(state = scrollState, overscrollEffect = overscroll)
            .padding(padding)
            .consumeWindowInsets(padding)
    ) {
        content()
        // COUI NavigationBar 是浮动胶囊，不占 Scaffold padding，正文末尾留白避免遮挡
        Spacer(Modifier.height(88.dp))
    }
}

/** COUI 开关行（可选左侧图标）。 */
@Composable
fun SwitchRow(
    title: String,
    summary: String? = null,
    checked: Boolean,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    /** Debug 代号；留空时按标题自动推导。仅 debug 生效。 */
    debugCode: String? = null,
    /** Debug 完整标识；留空时按标题自动推导。 */
    debugTag: String? = null,
    /** 可选长按动作（如搜索结果长按跳到所属分类）。 */
    onLongClick: (() -> Unit)? = null,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = CouiPageDefaults.themeColors()
    val code = debugCode ?: DebugMarks.miscCode(title)
    val fullTag = debugTag ?: "artk:$code:$title"
    val toggle = { onCheckedChange(!checked) }
    Item(
        modifier = if (onLongClick != null) Modifier.combinedClickable(
            onClick = { if (enabled) toggle() },
            onLongClick = { onLongClick() }
        ) else Modifier,
        enabled = enabled,
        // COUI Switch：onCheckedChange=null 表示「整行拥有点击与语义」，
        // 必须给 Item 传 onClick，否则整行与开关都点不动
        onClick = if (enabled && onLongClick == null) toggle else null,
        icon = icon?.let { vector ->
            { Icon(vector, null, Modifier.size(22.dp), tint = colors.accent) }
        },
        summary = summary?.let { s ->
            { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, s), kind = CouiTextKind.ItemSummary, color = colors.summary) }
        },
        trailing = {
            Switch(checked = checked, onCheckedChange = null,
                onDragCheckedChange = onCheckedChange, enabled = enabled)
        }
    ) {
        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, DebugMarks.mark(code, title)),
            modifier = Modifier.tag(fullTag),
            kind = CouiTextKind.ItemTitle,
            color = if (enabled) colors.title else colors.disabled)
    }
}

/** COUI 点击行（可选左侧图标）。 */
@Composable
fun NavRow(
    title: String,
    summary: String? = null,
    icon: ImageVector? = null,
    /** 真实应用图标（Drawable 转 ImageBitmap），优先于 icon */
    imageBitmap: ImageBitmap? = null,
    /** 矢量品牌图标等 Painter，优先级最高 */
    painter: Painter? = null,
    value: String? = null,
    enabled: Boolean = true,
    /** Debug 代号；留空时优先按分类匹配，否则按标题散列。仅 debug 生效。 */
    debugCode: String? = null,
    debugTag: String? = null,
    /** 可选长按动作（如搜索结果长按跳到所属分类）。 */
    onLongClick: (() -> Unit)? = null,
    /** 有值时长按显示「复制名称 / 测试功能」菜单。 */
    onTestFeature: (() -> Unit)? = null,
    onClick: () -> Unit
) {
    val colors = CouiPageDefaults.themeColors()
    val code = debugCode ?: run {
        val c = DebugMarks.categoryCode(title)
        if (c != "R??") c else DebugMarks.miscCode(title)
    }
    val fullTag = debugTag ?: "artk:$code:$title"
    var actionMenuOpen by remember(title) { mutableStateOf(false) }
    var anchorRight by remember { mutableStateOf(0f) }
    var anchorBottom by remember { mutableStateOf(0f) }
    val density = androidx.compose.ui.platform.LocalDensity.current
    val gapPx = with(density) { 8.dp.toPx() }.toInt()
    val menuPosition = remember(anchorRight, anchorBottom, gapPx) {
        RightAlignedMenuPosition(anchorRight, anchorBottom, gapPx)
    }
    Box(Modifier.onGloballyPositioned { coords ->
        val p = coords.localToWindow(androidx.compose.ui.geometry.Offset.Zero)
        anchorRight = p.x + coords.size.width
        anchorBottom = p.y + coords.size.height
    }) {
        Item(
            modifier = when {
                onTestFeature != null -> Modifier.combinedClickable(
                    onClick = { if (enabled) onClick() },
                    onLongClick = { actionMenuOpen = true }
                )
                onLongClick != null -> Modifier.combinedClickable(
                    onClick = { if (enabled) onClick() },
                    onLongClick = onLongClick
                )
                else -> Modifier
            },
            enabled = enabled,
            onClick = if (enabled && onLongClick == null && onTestFeature == null) onClick else null,
            icon = when {
                painter != null -> { { Image(painter, null, Modifier.size(22.dp)) } }
                imageBitmap != null -> { {
                    Image(imageBitmap, null, Modifier.size(22.dp).alpha(if (enabled) 1f else 0.4f))
                } }
                icon != null -> { { Icon(icon, null, Modifier.size(22.dp), tint = if (enabled) colors.accent else colors.disabled) } }
                else -> null
            },
            summary = summary?.let { s ->
                { Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, s), kind = CouiTextKind.ItemSummary, color = if (enabled) colors.summary else colors.disabled) }
            },
            trailing = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (value != null) {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, value), kind = CouiTextKind.ItemValue, color = if (enabled) colors.summary else colors.disabled)
                        Spacer(Modifier.size(6.dp))
                    }
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "›"), kind = CouiTextKind.ItemValue, color = if (enabled) colors.summary else colors.disabled)
                }
            }
        ) {
            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, DebugMarks.mark(code, title)),
                modifier = Modifier.tag(fullTag),
                kind = CouiTextKind.ItemTitle,
                color = if (enabled) colors.title else colors.disabled)
        }
        if (onTestFeature != null) {
            FeatureActionPopup(
                title = title,
                expanded = actionMenuOpen,
                anchorRight = anchorRight,
                anchorBottom = anchorBottom,
                onDismiss = { actionMenuOpen = false },
                onTest = { actionMenuOpen = false; onTestFeature() }
            )
        }
    }
}


/** 右对齐下拉定位（照抄 LuckyTool CouiOverflowMenuPosition）：菜单右边缘对齐锚点右边缘 */
class RightAlignedMenuPosition(
    private val anchorRightPx: Float,
    private val anchorBottomPx: Float,
    private val gapPx: Int
) : androidx.compose.ui.window.PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: androidx.compose.ui.unit.IntRect,
        windowSize: androidx.compose.ui.unit.IntSize,
        layoutDirection: androidx.compose.ui.unit.LayoutDirection,
        contentSize: androidx.compose.ui.unit.IntSize
    ): androidx.compose.ui.unit.IntOffset {
        var x = anchorRightPx.toInt() - contentSize.width - gapPx
        if (x < gapPx) x = gapPx
        x = x.coerceAtMost(windowSize.width - contentSize.width - gapPx).coerceAtLeast(gapPx)
        var y = anchorBottomPx.toInt() + gapPx
        if (y + contentSize.height > windowSize.height) y = anchorBottomPx.toInt() - contentSize.height - gapPx
        if (y < gapPx) y = gapPx
        return androidx.compose.ui.unit.IntOffset(x, y)
    }
}

@Composable
private fun FeatureActionPopup(
    title: String,
    expanded: Boolean,
    anchorRight: Float,
    anchorBottom: Float,
    onDismiss: () -> Unit,
    onTest: () -> Unit
) {
    var render by remember(title) { mutableStateOf(false) }
    LaunchedEffect(expanded) {
        if (expanded) render = true else {
            delay(160)
            render = false
        }
    }
    val density = androidx.compose.ui.platform.LocalDensity.current
    val gapPx = with(density) { 8.dp.toPx() }.toInt()
    val position = remember(anchorRight, anchorBottom, gapPx) {
        RightAlignedMenuPosition(anchorRight, anchorBottom, gapPx)
    }
    val context = LocalContext.current
    val colors = CouiPageDefaults.themeColors()
    if (render) {
        androidx.compose.ui.window.Popup(
            popupPositionProvider = position,
            onDismissRequest = onDismiss,
            properties = androidx.compose.ui.window.PopupProperties(focusable = true)
        ) {
            AnimatedVisibility(
                visible = expanded,
                enter = CouiMotion.CenterEnter,
                exit = CouiMotion.CenterExit
            ) {
                Column(
                    Modifier.width(192.dp)
                        .shadow(8.dp, CouiPageDefaults.shape)
                        .clip(CouiPageDefaults.shape)
                        .background(com.itos.coui.theme.CouiTheme.colorScheme.menuSurface)
                        .padding(vertical = 4.dp)
                ) {
                    FeatureActionItem("复制名称", ArtkIcons.Copy) {
                        val clipboard = context.getSystemService(ClipboardManager::class.java)
                        clipboard?.setPrimaryClip(ClipData.newPlainText("功能名称", title))
                        Toast.makeText(context, "已复制：$title", Toast.LENGTH_SHORT).show()
                        onDismiss()
                    }
                    FeatureActionItem("测试功能", ArtkIcons.Scan) { onTest() }
                }
            }
        }
    }
}

@Composable
private fun FeatureActionItem(label: String, icon: ImageVector, onClick: () -> Unit) {
    val colors = CouiPageDefaults.themeColors()
    Row(
        Modifier.fillMaxWidth()
            .height(44.dp)
            .combinedClickable(onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, Modifier.size(20.dp), tint = colors.accent)
        Spacer(Modifier.size(10.dp))
        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, label), kind = CouiTextKind.ItemTitle, color = colors.title)
    }
}

/** 从功能行上下文菜单启动单项 Hook 点检测，并把结果回调到主线程。 */
fun runFeatureTest(context: android.content.Context, feature: Feature, onFinished: () -> Unit = {}) {
    if (!ProbeRunner.canDetect(context)) {
        Toast.makeText(context, "需要 root 权限才能测试 Hook 点", Toast.LENGTH_SHORT).show()
        return
    }
    Toast.makeText(context, "正在测试：${feature.title}", Toast.LENGTH_SHORT).show()
    ProbeRunner.testFeature(context, feature) { message ->
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            onFinished()
        }
    }
}

@Composable
fun ModeSelectRow(
    title: String,
    value: String,
    options: List<String>,
    currentIndex: Int,
    icon: ImageVector? = null,
    imageBitmap: ImageBitmap? = null,
    enabled: Boolean = true,
    /** Debug 代号，由分类页传功能代号；留空按标题散列。 */
    debugCode: String? = null,
    debugTag: String? = null,
    onTestFeature: (() -> Unit)? = null,
    onSelected: (Int) -> Unit
) {
    val colors = CouiPageDefaults.themeColors()
    val code = debugCode ?: DebugMarks.miscCode(title)
    val fullTag = debugTag ?: "artk:$code:$title"
    var expanded by remember { mutableStateOf(false) }
    var actionMenuOpen by remember(title) { mutableStateOf(false) }
    var render by remember { mutableStateOf(false) }
    // 展开时立即挂载 Popup；关闭时先播退场动画，结束后再卸载
    LaunchedEffect(expanded) {
        if (expanded) render = true
        else { kotlinx.coroutines.delay(160); render = false }
    }
    val density = androidx.compose.ui.platform.LocalDensity.current
    val localView = androidx.compose.ui.platform.LocalView.current
    var anchorRight by remember { mutableStateOf(0f) }
    var anchorBottom by remember { mutableStateOf(0f) }
    val densityPx = with(density) { 8.dp.toPx() }.toInt()
    val positionProvider = remember(anchorRight, anchorBottom, densityPx) {
        RightAlignedMenuPosition(anchorRight, anchorBottom, densityPx)
    }

    Box(Modifier.onGloballyPositioned { coords ->
        val p = coords.localToWindow(androidx.compose.ui.geometry.Offset.Zero)
        anchorRight = p.x + coords.size.width
        anchorBottom = p.y + coords.size.height
    }) {
        Item(
            modifier = if (onTestFeature != null) Modifier.combinedClickable(
                onClick = { if (enabled) expanded = true },
                onLongClick = { actionMenuOpen = true }
            ) else Modifier,
            enabled = enabled,
            onClick = if (enabled && onTestFeature == null) { { expanded = true } } else null,
            icon = when {
                imageBitmap != null -> { { Image(imageBitmap, null, Modifier.size(22.dp).alpha(if (enabled) 1f else 0.4f)) } }
                icon != null -> { { androidx.compose.material3.Icon(icon, null, Modifier.size(22.dp), tint = if (enabled) colors.accent else colors.disabled) } }
                else -> null
            },
            trailing = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, value), kind = CouiTextKind.ItemValue, color = if (enabled) colors.summary else colors.disabled)
                    Spacer(Modifier.size(8.dp))
                    Box(Modifier
                        .size(16.dp)
                        .onGloballyPositioned { coords ->
                            val p = coords.localToWindow(androidx.compose.ui.geometry.Offset.Zero)
                            anchorRight = p.x + coords.size.width
                            anchorBottom = p.y + coords.size.height
                        }
                    ) {
                        androidx.compose.material3.Icon(
                            painter = androidx.compose.ui.res.painterResource(com.artk.tool.R.drawable.ic_chevron_updown),
                            contentDescription = null, modifier = Modifier.size(16.dp), tint = colors.summary)
                    }
                }
            }
        ) {
            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, DebugMarks.mark(code, title)),
                modifier = Modifier.tag(fullTag),
                kind = CouiTextKind.ItemTitle, color = if (enabled) colors.title else colors.disabled)
        }

        if (render) {
            androidx.compose.ui.window.Popup(
                popupPositionProvider = positionProvider,
                onDismissRequest = { expanded = false },
                properties = androidx.compose.ui.window.PopupProperties(focusable = true, dismissOnClickOutside = true)
            ) {
                // 照抄 LuckyTool：CouiPageDefaults.shape + 8dp 阴影 + menuSurface + 8dp padding
                val menuShape = com.itos.coui.layout.CouiPageDefaults.shape
                val menuSurface = com.itos.coui.theme.CouiTheme.colorScheme.menuSurface
                AnimatedVisibility(
                    visible = expanded,
                    enter = CouiMotion.CenterEnter,
                    exit = CouiMotion.CenterExit
                ) {
                androidx.compose.foundation.layout.Column(
                    Modifier
                        .width(176.dp)
                        .shadow(8.dp, menuShape)
                        .clip(menuShape)
                        .background(menuSurface)
                        .padding(vertical = 4.dp)
                ) {
                    options.forEachIndexed { index, label ->
                        val isSelected = index == currentIndex
                        // 用 COUI Item 作为菜单项（等同 LuckyTool ChoiceRow），自带按压反馈与排版
                        Row(
                            Modifier
                                .height(36.dp)
                                
                                .combinedClickable(onClick = { onSelected(index); expanded = false })
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, label), kind = CouiTextKind.ItemTitle,
                                color = if (isSelected) colors.accent else colors.title,
                                modifier = Modifier.weight(1f))
                            if (isSelected) {
                                androidx.compose.material3.Icon(
                                    painter = androidx.compose.ui.res.painterResource(com.artk.tool.R.drawable.ic_check),
                                    contentDescription = null, modifier = Modifier.size(15.dp), tint = colors.accent)
                            }
                        }
                    }
                }
                }
            }
        }
        if (onTestFeature != null) {
            FeatureActionPopup(
                title = title,
                expanded = actionMenuOpen,
                anchorRight = anchorRight,
                anchorBottom = anchorBottom,
                onDismiss = { actionMenuOpen = false },
                onTest = { actionMenuOpen = false; onTestFeature() }
            )
        }
    }
}

/** 带标题与可选说明的 COUI 分组。 */
@Composable
fun CouiGroup(title: String? = null, footer: String? = null, content: @Composable () -> Unit) {
    val context = LocalContext.current
    Group(
        title = title?.let { L10n.of(context, it) },
        footer = footer?.let { L10n.of(context, it) },
        colors = CouiPageDefaults.themeColors()
    ) {
        content()
    }
}

/** 功能开关行（读 ModulePrefs，写入后 tick）。 */
@Composable
fun FeatureSwitchRow(
    feature: Feature,
    tick: MutableIntState,
    icon: ImageVector? = null,
    /** 覆盖默认说明（搜索页用来带上所属分类）。 */
    summary: String? = null,
    onTestFeature: (() -> Unit)? = null
) {
    val context = LocalContext.current
    // 读 tick 让写入后重算
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue
    val checked = ModulePrefs.isEnabled(context, feature.id)
    var actionMenuOpen by remember(feature.id) { mutableStateOf(false) }
    var anchorRight by remember { mutableStateOf(0f) }
    var anchorBottom by remember { mutableStateOf(0f) }
    Box(Modifier.onGloballyPositioned { coords ->
        val p = coords.localToWindow(androidx.compose.ui.geometry.Offset.Zero)
        anchorRight = p.x + coords.size.width
        anchorBottom = p.y + coords.size.height
    }) {
        SwitchRow(
            title = feature.title,
            summary = summary ?: if (feature.implemented || feature.forceInteractive) feature.summary else "待开发 · 暂不可用",
            checked = checked,
            enabled = feature.implemented || feature.forceInteractive,
            icon = icon,
            debugCode = DebugMarks.featureCode(feature.id),
            debugTag = DebugMarks.featureTag(feature),
            onLongClick = if (onTestFeature != null) {{ actionMenuOpen = true }} else null,
            onCheckedChange = { on ->
                ModulePrefs.setEnabled(context, feature.id, on)
                // 免注入功能必须走对应 controller 才会真正生效（如 pm revoke/grant 关通知）；
                // 这类功能即时生效，不触发重启作用域。
                val handled = FeatureControllerDispatch.onChanged(context, feature, on)
                if (!handled) ScopeRestart.handleRegularAppChange(context, feature.scope)
                tick.intValue++
            }
        )
        if (onTestFeature != null) {
            FeatureActionPopup(
                title = feature.title,
                expanded = actionMenuOpen,
                anchorRight = anchorRight,
                anchorBottom = anchorBottom,
                onDismiss = { actionMenuOpen = false },
                onTest = { actionMenuOpen = false; onTestFeature() }
            )
        }
    }
}

/** 分组内分隔线。 */
@Composable
fun CouiDivider() = Divider()

/**
 * 首页顶部状态卡：强调色渐变 + 大号状态文字，提升页面层次。
 * 用 COUI 文字角色保持字形/字号一致。
 */
@Composable
fun HeroCard(
    eyebrow: String,
    headline: String,
    detail: String,
    active: Boolean
) {
    val accent = CouiPageDefaults.themeColors().accent
    // 生效=主题蓝渐变；未生效=克制的灰蓝，避免"未生效"却很醒目的矛盾
    val base = if (active) accent else Color(0xFF7C8CA6)
    val brush = Brush.linearGradient(
        listOf(base.copy(alpha = 0.95f), base.copy(alpha = 0.62f))
    )
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(brush, RoundedCornerShape(24.dp))
            .padding(horizontal = 22.dp, vertical = 24.dp)
    ) {
        Column(Modifier.fillMaxWidth()) {
            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, eyebrow), kind = CouiTextKind.ItemSummary, color = Color.White.copy(alpha = 0.82f))
            Spacer(Modifier.height(8.dp))
            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, headline), kind = CouiTextKind.HomeTitle, color = Color.White)
            Spacer(Modifier.height(6.dp))
            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, detail), kind = CouiTextKind.ItemSummary, color = Color.White.copy(alpha = 0.86f))
        }
    }
}

/**
 * COUI 风格的重启提示条：替代 Material Snackbar 的大黑框。
 * 悬浮在底栏上方，圆角卡片 + COUI 按钮，淡入淡出并自动消失。
 */
@Composable
fun RestartHintBar(
    visible: Boolean,
    message: String,
    onRestart: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = CouiPageDefaults.themeColors()
    AnimatedVisibility(
        visible = visible,
        enter = CouiMotion.BarEnter,
        exit = CouiMotion.BarExit
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Row(
                Modifier
                    .padding(horizontal = 24.dp, vertical = 96.dp)
                    .background(colors.card, RoundedCornerShape(18.dp))
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, message), kind = CouiTextKind.ItemSummary, color = colors.title,
                    modifier = Modifier.weight(1f))
                Spacer(Modifier.size(12.dp))
                Button(text = "立即重启", onClick = {
                    onRestart()
                    onDismiss()
                })
            }
        }
    }
}
