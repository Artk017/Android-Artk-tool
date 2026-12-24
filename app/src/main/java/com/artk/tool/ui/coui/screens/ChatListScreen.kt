package com.artk.tool.ui.coui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.artk.tool.core.ChatListStore
import com.artk.tool.core.RootShell
import com.artk.tool.core.RunGate
import com.artk.tool.ui.coui.CouiGroup
import com.artk.tool.ui.coui.CouiPage
import com.artk.tool.ui.coui.NavState
import com.itos.coui.dialog.CouiSingleChoiceItem
import com.itos.coui.dialog.SingleChoiceDialog
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Item
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ChatListScreen(padding: PaddingValues, nav: NavState) {
    val context = LocalContext.current
    var items by remember { mutableStateOf(emptyList<ChatListStore.ChatItem>()) }
    var refresh by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<ChatListStore.ChatItem?>(null) }

    LaunchedEffect(refresh) {
        val (_, _) = ChatListStore.readFromTelegramDb(context)
        items = ChatListStore.load(context)
            .mapNotNull { ChatListStore.parse(it) }
            .sortedWith(compareByDescending<ChatListStore.ChatItem> { it.unread }
                .thenByDescending { it.pinned })
    }

    CouiPage(padding) {
        CouiGroup(title = "会话列表 · ${items.size} 项") {
            items.forEach { item ->
                Item(
                    modifier = Modifier.combinedClickable(
                        onClick = { openChat(context, item) },
                        onLongClick = { selected = item }
                    ),
                    icon = {
                        Box(
                            Modifier.size(36.dp).background(colorFor(item.id), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, item.title.trim().take(1)),
                                kind = CouiTextKind.ItemValue, color = Color.White)
                        }
                    },
                    summary = {
                        Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (item.unread > 0) "未读 ${formatUnread(item.unread)}"
                            else "无未读 · ${item.username.ifBlank { "无公开链接" }}"),
                            kind = CouiTextKind.ItemSummary,
                            color = if (item.unread > 0) Color(0xFFE53935)
                                else CouiPageDefaults.themeColors().summary)
                    }
                ) {
                    Text(text = com.artk.tool.ui.coui.L10n.of(LocalContext.current, if (item.pinned) "📌 ${item.title}" else item.title),
                        kind = CouiTextKind.ItemTitle, color = CouiPageDefaults.themeColors().title)
                }
            }
        }
    }

    // 长按操作：COUI 单选弹窗承载四个动作，保持常驻以保留退场动画
    val target = selected
    SingleChoiceDialog(
        visible = target != null,
        onDismissRequest = { selected = null },
        // COUI 校验标题不可为空；弹窗常驻（visible=false 时也要传非空标题）
        title = target?.title?.takeIf { it.isNotBlank() } ?: "会话操作",
        items = listOf(
            CouiSingleChoiceItem("copy", "复制频道名称"),
            CouiSingleChoiceItem("open", "进入频道"),
            CouiSingleChoiceItem("read", "已读（需重启 TG）"),
            CouiSingleChoiceItem("mute", "静音（需重启 TG）")
        ),
        selectedValue = "",
        onItemSelected = { value: String ->
            target?.let { performAction(context, it, value, onRefresh = { refresh++ }) }
            selected = null
        }
    )
}

private fun performAction(
    context: Context,
    item: ChatListStore.ChatItem,
    action: String,
    onRefresh: () -> Unit
) {
    when (action) {
        "copy" -> {
            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            cm.setPrimaryClip(ClipData.newPlainText("channel", item.title))
            Toast.makeText(context, "已复制：${item.title}", Toast.LENGTH_SHORT).show()
        }
        "open" -> openChat(context, item)
        "read" -> modifyDb(context, item,
            "UPDATE dialogs SET unread_count=0, unread_count_i=0 WHERE did=${item.id}",
            "已标为已读（重启 Telegram 后生效）", onRefresh)
        "mute" -> modifyDb(context, item,
            "UPDATE dialogs SET flags=flags|8192 WHERE did=${item.id}",
            "已静音（重启 Telegram 后生效）", onRefresh)
    }
}

private fun openChat(context: Context, item: ChatListStore.ChatItem) {
    val url = if (item.username.isNotBlank()) "https://t.me/${item.username}"
        else "tg://openmessage?chat_id=${item.id}"
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))
            .setPackage("org.telegram.messenger"))
    }.onFailure { Toast.makeText(context, "跳转失败：${it.message}", Toast.LENGTH_SHORT).show() }
}

private fun modifyDb(
    context: Context,
    item: ChatListStore.ChatItem,
    sql: String,
    okMsg: String,
    onRefresh: () -> Unit
) {
    if (!RunGate.isRootGranted(context)) {
        Toast.makeText(context, "需要 root 权限", Toast.LENGTH_SHORT).show(); return
    }
    val src = "/data/data/org.telegram.messenger/files/cache4.db"
    val tmp = java.io.File(context.cacheDir, "tg_modify.db")
    var detail = ""
    val ok = runCatching {
        val owner = RootShell.exec("stat -c '%u:%g' '$src'", timeoutSeconds = 10, mountMaster = true)?.trim()
        if (owner.isNullOrBlank()) { detail = "取属主失败"; return@runCatching false }
        RootShell.exec("cp '$src' '${tmp.absolutePath}' && chmod 666 '${tmp.absolutePath}'",
            timeoutSeconds = 20, mountMaster = true)
        val db = android.database.sqlite.SQLiteDatabase.openDatabase(
            tmp.path, null, android.database.sqlite.SQLiteDatabase.OPEN_READWRITE)
        db.execSQL(sql); db.close()
        RootShell.exec("cat '${tmp.absolutePath}' > '$src' && chown $owner '$src' && chmod 600 '$src' && rm -f '$src-wal' '$src-shm'",
            timeoutSeconds = 20, mountMaster = true)
        true
    }.getOrDefault(false)
    tmp.delete()
    Toast.makeText(context, if (ok) okMsg else "修改失败: $detail", Toast.LENGTH_LONG).show()
    if (ok) onRefresh()
}

private fun colorFor(id: Long): Color {
    val palette = listOf(0xFFE57373, 0xFFF06292, 0xFFBA68C8, 0xFF9575CD, 0xFF64B5F6,
        0xFF4DD0E1, 0xFF4DB6AC, 0xFF81C784, 0xFFFFB74D, 0xFFA1887F)
    return Color(palette[Math.floorMod(id.hashCode(), palette.size)])
}

private fun formatUnread(n: Int): String = if (n >= 10000) "${n / 1000}k" else n.toString()
