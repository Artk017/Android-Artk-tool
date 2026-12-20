package com.artk.tool.core

import android.content.Context
import android.content.SharedPreferences

/**
 * Telegram 会话列表的持久化（app 侧）。
 *
 * Hook 侧在 Telegram 进程内读到会话列表后广播过来，这里落盘，
 * 由「功能测试」页的 Telegram 条目点开查看。
 *
 * 每行格式：`标题|未读数|置顶(0/1)|会话id`
 */
object ChatListStore {

    private const val PREFS = "artk_chat_list"
    const val KEY_LINES = "lines"
    const val KEY_TIME = "time"

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun save(context: Context, lines: List<String>, at: Long) {
        prefs(context).edit()
            .putString(KEY_LINES, lines.joinToString("\n"))
            .putLong(KEY_TIME, at)
            .apply()
    }

    fun load(context: Context): List<String> {
        val raw = prefs(context).getString(KEY_LINES, null) ?: return emptyList()
        return raw.lineSequence().filter { it.isNotBlank() }.toList()
    }

    fun lastTime(context: Context): Long = prefs(context).getLong(KEY_TIME, 0L)

    fun clear(context: Context) {
        prefs(context).edit().clear().apply()
    }

    /** 解析一行。新格式5段(含username)，兼容旧4段。 */
    fun parse(line: String): ChatItem? {
        val p = line.split("|", limit = 5)
        if (p.size < 4) return null
        return ChatItem(
            title = p[0],
            unread = p[1].toIntOrNull() ?: 0,
            pinned = p[2] == "1",
            id = p[3].toLongOrNull() ?: 0L,
            username = if (p.size >= 5) p[4] else ""
        )
    }

    /**
     * 从 chats/users.data 的 TL 序列化 BLOB 里提取 username。
     * TL string 格式：[1字节长度][ASCII]，username 通常是 5~32 位 [A-Za-z0-9_]。
     * 用地毯式扫描找长度前缀匹配的串，排除与标题相同的（避免把名字当 username）。
     */
    private fun extractUsername(blob: ByteArray?, title: String): String {
        if (blob == null || blob.size < 3) return ""
        for (i in 0 until blob.size - 6) {
            val len = blob[i].toInt() and 0xFF
            if (len < 5 || len > 32 || i + 1 + len > blob.size) continue
            val ok = (1 until len).all { j ->
                val b = blob[i + 1 + j]
                (b >= 'A'.code.toByte() && b <= 'Z'.code.toByte()) ||
                (b >= 'a'.code.toByte() && b <= 'z'.code.toByte()) ||
                (b >= '0'.code.toByte() && b <= '9'.code.toByte()) || b == '_'.code.toByte()
            }
            if (!ok) continue
            val s = String(blob, i + 1, len)
            // 排除标题本身、排除全大写（多是 emoji/内部标识）
            if (s.equals(title, ignoreCase = true)) continue
            if (s.all { it == '_' || it.isUpperCase() || it.isDigit() }) continue
            return s
        }
        return ""
    }

    /**
     * 从 Telegram 的本地缓存数据库读取会话列表（root）。
     *
     * 比 Hook 网络响应更稳：Telegram 从缓存加载聊天列表时不走 TLRPC.readParams，
     * 但会话数据一定在 `/data/data/org.telegram.messenger/files/cache4.db` 的
     * `dialogs` / `users` / `chats` 三张表里。
     *
     * 用 root 把 db 复制到 app 私有目录后只读打开，避免直接并发访问宿主 db。
     *
     * @return (会话行列表, 错误信息)；成功时 error 为 null
     */
    fun readFromTelegramDb(context: Context): Pair<List<String>, String?> {
        if (!RunGate.isRootGranted(context)) {
            return emptyList<String>() to "需要 root 权限读取 Telegram 数据库"
        }
        val dbFile = java.io.File(context.cacheDir, "tg_cache4.db")
        // ⚠️ 必须 su -M（mountMaster）：
        // app 进程有 isolated mount namespace，默认 su 里看不到其它应用的 /data/data，
        // cat 会返回 1 且无任何错误输出。RootShell.exec(mountMaster=true) 就是 -M。
        val src = "/data/data/org.telegram.messenger/files/cache4.db"
        val cmd = "cat '$src' > '${dbFile.absolutePath}' && chmod 644 '${dbFile.absolutePath}'"
        val out = RootShell.exec(cmd, timeoutSeconds = 30, mountMaster = true)
        val size = if (dbFile.exists()) dbFile.length() else -1L
        if (out == null || size < 1000) {
            return emptyList<String>() to "复制 Telegram 数据库失败（size=$size，请确认已授权 root）"
        }

        return try {
            val db = android.database.sqlite.SQLiteDatabase.openDatabase(
                dbFile.path, null, android.database.sqlite.SQLiteDatabase.OPEN_READONLY
            )
            val lines = mutableListOf<String>()
            // did 负数=群聊/频道，对应 chats.uid = -did；正数=用户，对应 users.uid = did
            val cursor = db.rawQuery(
                """
                SELECT d.did, d.unread_count, d.pinned,
                       COALESCE(ch.name, u.name, '') AS title,
                       ch.data AS cdata, u.data AS udata
                FROM dialogs d
                LEFT JOIN chats ch ON ch.uid = -d.did
                LEFT JOIN users u ON u.uid = d.did
                ORDER BY d.pinned DESC, d.date DESC
                """.trimIndent(), null
            )
            cursor.use {
                while (it.moveToNext()) {
                    val did = it.getLong(0)
                    val unread = it.getInt(1)
                    val pinned = it.getInt(2)
                    val title = it.getString(3).ifBlank { "会话 $did" }
                    val blob = if (did < 0) it.getBlob(4) else it.getBlob(5)
                    val username = extractUsername(blob, title)
                    // 格式：标题|未读|置顶|id|username
                    lines.add("$title|$unread|${if (pinned != 0) 1 else 0}|$did|$username")
                }
            }
            db.close()
            if (lines.isNotEmpty()) save(context, lines, System.currentTimeMillis())
            lines to null
        } catch (t: Throwable) {
            emptyList<String>() to "读取失败: ${t.javaClass.simpleName}: ${t.message}"
        } finally {
            runCatching { dbFile.delete() }
        }
    }

    data class ChatItem(
        val title: String,
        val unread: Int,
        val pinned: Boolean,
        val id: Long,
        val username: String = ""
    )
}
