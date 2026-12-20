package com.artk.tool.hook.telegram

import android.content.Intent
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 读取 Telegram 会话列表（聊天列表）并在本模块 App 内展示。
 *
 * ## 定位方式：协议类特征，不碰混淆名
 * Telegram 13.4.2 的业务类名被 R8 混淆（MessagesController→o77, ChatsActivity→短名），
 * 但 **TLRPC 协议类不混淆**。会话列表的两种网络响应都会经过：
 *
 * ```
 * org.telegram.tgnet.TLRPC$TL_messages_dialogs.readParams(InputSerializedData, boolean)
 * org.telegram.tgnet.TLRPC$TL_messages_dialogsSlice.readParams(InputSerializedData, boolean)
 * ```
 *
 * hookAfter 时对象的 `dialogs` / `chats` / `users` 三个 ArrayList 已填充完毕，
 * 直接反射读取即可拿到完整会话列表——不依赖任何混淆类名/字段。
 *
 * ## 数据字段（TLRPC.Dialog）
 * - `id`        会话 id（用户为正、群聊为负、频道为 -100xxx）
 * - `peer`      Peer 对象（user_id / chat_id / channel_id）
 * - `unread_count` 未读数
 * - `pinned`    是否置顶
 * - `folder_id` 文件夹
 * - `top_message` 置顶/最新消息 id
 *
 * 会话标题在 `chats`（TLRPC.Chat.title）和 `users`（TLRPC.User.first_name/last_name）里，
 * 按 peer id 关联。
 *
 * ## 回传
 * 结果按行编码成 `标题|未读|置顶|id`，广播给 app 落盘到
 * `artk_probe_prefs` 的 `tg_chat_list` 键，由「功能测试」页展示。
 */
object ChatListHook {

    const val FEATURE_ID = "telegram_read_chat_list"

    /** app 侧接收聊天列表的广播 action。 */
    const val ACTION_CHAT_LIST = "com.artk.tool.action.TELEGRAM_CHAT_LIST"
    const val EXTRA_CHAT_LINES = "chat_lines"
    const val EXTRA_CHAT_TIME = "chat_time"

    private const val TAG = "ArtkTool"
    private const val TLRPC = "org.telegram.tgnet.TLRPC"

    /** 两个会话列表响应类，readParams 后字段已填充。 */
    private val RESPONSE_CLASSES = listOf(
        "org.telegram.tgnet.TLRPC\$TL_messages_dialogs",
        "org.telegram.tgnet.TLRPC\$TL_messages_dialogsSlice"
    )

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        var hooked = 0
        for (className in RESPONSE_CLASSES) {
            val ok = runCatching {
                val clazz = Class.forName(className, false, classLoader)
                val readParams = clazz.declaredMethods.firstOrNull {
                    it.name == "readParams" && it.parameterTypes.size == 2
                } ?: return@runCatching

                // 复用 CorePatch XposedHelper 的 hookAfter 封装思路：
                // 用 PROTECTIVE 异常模式包住，任何反射失败都不影响 Telegram 正常运行。
                xp.hook(readParams)
                    .setExceptionMode(ExceptionMode.PROTECTIVE)
                    .intercept { chain ->
                        val result = chain.proceed()
                        runCatching { capture(chain.thisObject, classLoader) }
                            .onFailure { Log.w(TAG, "Telegram 会话列表读取失败: ${it.message}") }
                        result
                    }
                hooked++
                Log.i(TAG, "Telegram: 已 hook $className.readParams")
            }
            if (ok.isFailure) {
                Log.w(TAG, "Telegram: hook $className 失败: ${ok.exceptionOrNull()?.message}")
            }
        }
        return hooked > 0
    }

    /**
     * 从 messages_Dialogs 对象里读 dialogs/chats/users，组装成文本行广播回 app。
     * 全部用反射按字段名读取——TLRPC 协议字段不混淆。
     */
    private fun capture(obj: Any?, classLoader: ClassLoader) {
        if (obj == null) return

        val dialogs = field(obj, "dialogs") as? List<*> ?: return
        val chats = field(obj, "chats") as? List<*> ?: emptyList<Any>()
        val users = field(obj, "users") as? List<*> ?: emptyList<Any>()
        if (dialogs.isEmpty()) return

        // id → 标题：群聊/频道取 Chat.title，用户取 first_name + last_name
        val titles = HashMap<Long, String>()
        for (c in chats) {
            val id = num(field(c ?: continue, "id")) ?: continue
            val title = str(field(c, "title"))
            if (title.isNotBlank()) titles[id] = title
        }
        for (u in users) {
            val id = num(field(u ?: continue, "id")) ?: continue
            val first = str(field(u, "first_name"))
            val last = str(field(u, "last_name"))
            val name = listOf(first, last).filter { it.isNotBlank() }.joinToString(" ")
            if (name.isNotBlank() && !titles.containsKey(id)) titles[id] = name
        }

        val lines = ArrayList<String>(dialogs.size)
        for (d in dialogs) {
            if (d == null) continue
            val id = num(field(d, "id")) ?: continue
            val peer = field(d, "peer")
            val peerId = if (peer != null) {
                num(field(peer, "user_id")) ?: num(field(peer, "chat_id"))
                    ?: num(field(peer, "channel_id")) ?: id
            } else id
            val unread = num(field(d, "unread_count"))?.toInt() ?: 0
            val pinned = field(d, "pinned") as? Boolean ?: false
            val title = titles[peerId] ?: titles[id] ?: "会话 $peerId"
            lines.add("$title|$unread|${if (pinned) 1 else 0}|$peerId")
        }

        if (lines.isEmpty()) return
        Log.i(TAG, "Telegram: 捕获 ${lines.size} 个会话")

        // 广播回 app（RemotePreferences 对宿主只读，走广播）
        val ctx = currentApplication()
        if (ctx == null) {
            Log.w(TAG, "Telegram: 拿不到 Context，会话列表未回传")
            return
        }
        runCatching {
            ctx.sendBroadcast(
                Intent(ACTION_CHAT_LIST)
                    .setPackage(HookPrefs.MODULE_PACKAGE)
                    .putStringArrayListExtra(EXTRA_CHAT_LINES, lines)
                    .putExtra(EXTRA_CHAT_TIME, System.currentTimeMillis())
                    .putExtra("token", HookPrefs.HOST_START_TOKEN)
            )
        }.onFailure { Log.w(TAG, "Telegram: 回传失败 ${it.message}") }
    }

    private fun field(obj: Any, name: String): Any? = runCatching {
        var c: Class<*>? = obj.javaClass
        while (c != null) {
            val f = c.declaredFields.firstOrNull { it.name == name }
            if (f != null) {
                f.isAccessible = true
                return f.get(obj)
            }
            c = c.superclass
        }
        null
    }.getOrNull()

    private fun num(v: Any?): Long? = when (v) {
        is Number -> v.toLong()
        else -> null
    }

    private fun str(v: Any?): String = (v as? String)?.trim() ?: ""

    private fun currentApplication(): android.content.Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val method = at.getDeclaredMethod("currentApplication")
        method.isAccessible = true
        method.invoke(null) as? android.content.Context
    }.getOrNull()
}
