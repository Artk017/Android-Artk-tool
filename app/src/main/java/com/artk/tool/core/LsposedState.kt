package com.artk.tool.core

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.os.SystemClock
import java.io.File

/**
 * 读取 LSPosed 的真实状态。
 *
 * 为什么不用 XposedBridge 自检：LSPosed 的作用域里**不允许把模块自身加进去**，
 * 所以模块进程永远拿不到 XposedBridge，自检必然失败（会误报"未激活"）。
 *
 * 因此改为读框架自己的配置库：`/data/adb/lspd/config/modules_config.db`
 *   - `modules_state(module_pkg_name, user_id, enabled)` → 是否启用
 *   - `scope(module_pkg_name, app_pkg_name, user_id)`     → 勾选了哪些进程
 *
 * 读取需要 root（应用此时已获得授权），并在应用私有目录做只读副本，避免污染原库。
 * 结果缓存 30 秒，避免频繁触发 su。
 */
object LsposedState {

    private const val CONFIG_DB = "/data/adb/lspd/config/modules_config.db"
    private const val CACHE_TTL_MS = 30_000L

    data class State(
        val detected: Boolean = false,
        val enabled: Boolean = false,
        val scope: List<String> = emptyList(),
        val reason: String? = null
    ) {
        val scopeCount: Int get() = scope.size

        /** 关键作用域是否齐全，用于提示 */
        val missingKeyScopes: List<String>
            get() {
                val wanted = listOf(
                    "com.android.systemui" to "SystemUI",
                    "com.android.packageinstaller" to "安装器",
                    "com.android.settings" to "设置",
                    "com.heytap.market" to "软件商店"
                )
                return wanted.filter { (pkg, _) -> scope.none { it == pkg } }.map { it.second }
            }
    }

    @Volatile
    private var cached: State? = null

    @Volatile
    private var cachedAt = 0L

    fun cached(): State? = cached

    fun detect(context: Context, force: Boolean = false): State {
        val now = SystemClock.elapsedRealtime()
        val hit = cached
        if (!force && hit != null && now - cachedAt < CACHE_TTL_MS) return hit

        val state = read(context)
        cached = state
        cachedAt = now
        return state
    }

    private fun read(context: Context): State {
        val probe = RootShell.exec("ls -l $CONFIG_DB")
            ?: return State(detected = false, reason = "读取 LSPosed 配置需要 root 权限")

        if (probe.contains("No such file")) {
            return State(detected = false, reason = "未找到 LSPosed 配置，可能没有安装 LSPosed")
        }

        val dir = File(context.filesDir, "lspd").apply { mkdirs() }
        val dbFile = File(dir, "modules_config.db")
        val walFile = File(dir, "modules_config.db-wal")
        val shmFile = File(dir, "modules_config.db-shm")

        // 清掉上次残留，避免 WAL 与主库不匹配
        listOf(walFile, shmFile).forEach { it.delete() }

        if (!RootShell.copyToPrivate(CONFIG_DB, dbFile)) {
            return State(detected = false, reason = "复制 LSPosed 配置失败")
        }
        // WAL 里是最新提交，存在就必须一起复制，否则读到旧状态
        RootShell.copyToPrivate("$CONFIG_DB-wal", walFile)
        RootShell.copyToPrivate("$CONFIG_DB-shm", shmFile)

        return runCatching {
            val db = SQLiteDatabase.openDatabase(dbFile.path, null, SQLiteDatabase.OPEN_READONLY)
            db.use { database ->
                val pkg = context.packageName

                val enabled = database.rawQuery(
                    "SELECT enabled FROM modules_state WHERE module_pkg_name=? AND user_id=0",
                    arrayOf(pkg)
                ).use { cursor ->
                    cursor.moveToFirst() && cursor.getInt(0) == 1
                }

                val scope = mutableListOf<String>()
                database.rawQuery(
                    "SELECT app_pkg_name FROM scope WHERE module_pkg_name=? AND user_id=0",
                    arrayOf(pkg)
                ).use { cursor ->
                    while (cursor.moveToNext()) scope += cursor.getString(0)
                }

                State(
                    detected = true,
                    enabled = enabled,
                    scope = scope.sorted(),
                    reason = if (enabled) null else "模块未在 LSPosed 中启用"
                )
            }
        }.getOrElse { error ->
            State(detected = false, reason = "解析 LSPosed 配置失败：${error.message}")
        }
    }
}
