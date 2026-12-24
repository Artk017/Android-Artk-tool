package com.artk.tool.ui.coui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.MutableIntState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.artk.tool.BuildConfig
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RunGate
import com.artk.tool.ui.coui.ArtkIcons
import com.artk.tool.ui.coui.CouiDivider
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.NavState
import com.artk.tool.ui.coui.SwitchRow
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Item
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text

@Composable
fun HomeScreen(padding: PaddingValues, nav: NavState, tick: MutableIntState) {
    val context = LocalContext.current
    @Suppress("UNUSED_VARIABLE") val revision = tick.intValue
    // 模块激活状态由 libxposed 服务连接驱动（LuckyTool 同款），连接可能在组合后才完成
    var serviceReady by remember { mutableStateOf(ModulePrefs.isRemoteReady) }
    DisposableEffect(Unit) {
        val cb: (Boolean) -> Unit = { serviceReady = it }
        ModulePrefs.addOnReadyCallback(cb)
        onDispose { ModulePrefs.removeOnReadyCallback(cb) }
    }
    val masterOn = ModulePrefs.isMasterEnabled(context)
    val colors = CouiPageDefaults.themeColors()

    // 本软件真实图标
    val appIcon: ImageBitmap? = runCatching {
        val drawable = context.packageManager.getApplicationIcon(context.packageName)
        (drawable as? android.graphics.drawable.BitmapDrawable)?.bitmap?.asImageBitmap()
            ?: drawable.toBitmap().asImageBitmap()
    }.getOrNull()

    CouiPage(padding, scrollKey = "home") {
        // 本软件信息头（紧凑卡片，带真实图标）
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(colors.card, RoundedCornerShape(18.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val icon = appIcon
            if (icon != null) {
                Image(icon, contentDescription = "Artk Tool 图标", modifier = Modifier.size(48.dp))
            } else {
                Icon(ArtkIcons.Apps, contentDescription = null, modifier = Modifier.size(48.dp), tint = colors.accent)
            }
            Spacer(Modifier.width(14.dp))
            androidx.compose.foundation.layout.Column {
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "Artk Tool"), kind = CouiTextKind.ItemTitle, color = colors.title)
                Spacer(Modifier.size(4.dp))
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "v${BuildConfig.VERSION_NAME} · ${if (masterOn) "模块已生效" else "模块已关闭"}"),
                    kind = CouiTextKind.ItemSummary, color = colors.summary)
            }
        }

        CouiGroup(title = "模块状态") {
            SwitchRow(
                title = "模块总开关",
                summary = if (masterOn) "已启用 · 功能开关生效中" else "已关闭 · 所有功能暂停",
                checked = masterOn,
                icon = ArtkIcons.Apps
            ) { ModulePrefs.setMasterEnabled(context, it); tick.intValue++ }
            CouiDivider()
            Item(
                icon = { Icon(ArtkIcons.Shield, null, Modifier.size(22.dp), tint = colors.accent) },
                trailing = {
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (serviceReady || RunGate.isRootGranted(context)) "已授权" else "未授权"),
                        kind = CouiTextKind.ItemValue, color = colors.summary)
                }
            ) {
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "Root 授权"), kind = CouiTextKind.ItemTitle, color = colors.title)
            }
            CouiDivider()
            Item(
                icon = { Icon(ArtkIcons.Module, null, Modifier.size(22.dp), tint = colors.accent) },
                trailing = {
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (serviceReady) "已激活 · 服务已连接" else "未激活 · 请检查 LSPosed 作用域"),
                        kind = CouiTextKind.ItemValue, color = colors.summary)
                }
            ) {
                Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, "LSPosed 状态"), kind = CouiTextKind.ItemTitle, color = colors.title)
            }
        }
    }
}
