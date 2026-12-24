package com.artk.tool.core

import android.util.Log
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
 * 开机后偶发「复制配置失败」：刚重启时 su / LSPosed 库还在初始化，
 * 因此复制失败会重试；失败状态只缓存很短时间，便于页面自动恢复。
 */
object LsposedState {

    private const val CONFIG_DB = "/data/adb/lspd/config/modules_config.db"
    private const val CACHE_TTL_MS = 30_000L
    private const val FAIL_CACHE_TTL_MS = 2_000L
    private const val MAX_ATTEMPTS = 3

    data class State(
        val detected: Boolean = false,
        val enabled: Boolean = false,
        val scope: List<String> = emptyList(),
        val reason: String? = null
    ) {
        val scopeCount: Int get() = scope.size
        val failed: Boolean get() = !detected && reason?.contains("复制 LSPosed 配置失败") == true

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

    /** 防止 MainActivity 预热与 HomeFragment 同时触发重复探测（原来会跑两轮 su + 复制） */
    private val detectLock = Any()

    fun cached(): State? = cached

    fun detect(context: Context, force: Boolean = false): State {
        synchronized(detectLock) {
            val now = SystemClock.elapsedRealtime()
            val hit = cached
            if (!force && hit != null) {
                val ttl = if (hit.failed) FAIL_CACHE_TTL_MS else CACHE_TTL_MS
                if (now - cachedAt < ttl) return hit
            }

            val state = read(context)
            cached = state
            cachedAt = SystemClock.elapsedRealtime()
            return state
        }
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

        var lastError: String? = null
        repeat(MAX_ATTEMPTS) { attempt ->
            // 清掉上次残留，避免 WAL 与主库不匹配
            listOf(walFile, shmFile).forEach { it.delete() }

            // 一次 su 批量复制主库 + WAL + SHM：原来 3 次独立 su 各 fork 一次，
            // 是启动后 1 秒多的来源。批量后只 fork 一次，空 WAL/SHM 由底层自动删除。
            if (RootShell.copyToPrivateBatch(
                    listOf(
                        CONFIG_DB to dbFile,
                        "$CONFIG_DB-wal" to walFile,
                        "$CONFIG_DB-shm" to shmFile
                    )
                )
            ) {
                lastError = null
                return@repeat
            }

            lastError = "复制 LSPosed 配置失败（第 ${attempt + 1}/$MAX_ATTEMPTS 次）"
            Log.w("LsposedState", lastError!!)
            if (attempt < MAX_ATTEMPTS - 1) {
                Thread.sleep(300L * (attempt + 1))
            }
        }

        if (lastError != null) {
            Log.e("LsposedState", "复制主库最终失败: $CONFIG_DB")
            return State(detected = false, reason = "复制 LSPosed 配置失败（详见日志页）")
        }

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

                Log.i(
                    "LsposedState",
                    "检测完成: detected=true enabled=$enabled scope=${scope.size}"
                )
                State(
                    detected = true,
                    enabled = enabled,
                    scope = scope.sorted(),
                    reason = if (enabled) null else "模块未在 LSPosed 中启用"
                )
            }
        }.getOrElse { error ->
            Log.e("LsposedState", "解析配置失败: ${error.message}")
            State(detected = false, reason = "解析 LSPosed 配置失败：${error.message}")
        }
    }
}
