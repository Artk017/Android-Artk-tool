package com.artk.tool.core

import android.content.SharedPreferences
import android.os.SystemClock

/**
 * Hook 侧读取开关的**唯一**入口（宿主进程内使用）。
 *
 * 偏好本体是 LSPosed 管理的 `RemotePreferences`，由 `XposedInterface.getRemotePreferences`
 * 拿到；app 侧通过 `XposedService.getRemotePreferences` 读写同一份数据，两侧键名一致。
 *
 * 为什么不直接 `prefs.getBoolean(...)`：
 * RemotePreferences 的每次 get 都是一次 IPC。当功能改为「无条件挂载、运行时读开关」
 * 之后，宿主里的高频方法（每次蓝牙状态变化、每帧充电动画）都会走到这里，
 * 逐次 IPC 会拖慢宿主。因此这里用一份 **TTL 快照**（默认 500ms）批量取 `all`，
 * 高频路径上基本零 IPC，同时保证开关切换在半秒内生效。
 *
 * 快照为空（服务尚未就绪 / 读取失败）时回退到直读，避免开机初段功能被误判为关闭。
 */
object HookPrefs {

    const val FILE_NAME = "artk_module_prefs"
    const val KEY_MASTER = "master_enabled"
    const val KEY_ROOT_VERIFIED = "root_verified"

    /** 宿主进程被注入后向模块 app 广播的启动通知（RemotePreferences 对宿主只读，不能写）。 */
    const val ACTION_HOST_STARTED = "com.artk.tool.action.HOST_STARTED"

    /** app → 宿主进程：请求静默重探测（宿主进程内纯反射，不抢前台、不重启应用）。 */
    const val ACTION_REQUEST_PROBE = "com.artk.tool.action.REQUEST_PROBE"

    /** 宿主进程回传功能可用性探测结果（多行 `id|status|detail`）。 */
    const val ACTION_PROBE_RESULT = "com.artk.tool.action.PROBE_RESULT"
    const val EXTRA_PROBE_LINES = "probe_lines"
    const val EXTRA_PROBE_TIME = "probe_time"
    const val EXTRA_HOST_PACKAGE = "host_package"
    const val HOST_START_TOKEN = "artk-host-start-20261206"
    const val MODULE_PACKAGE = "com.artk.tool"

    /** 宿主启动戳在 app 侧状态文件里的键前缀：host_start_<包名>。 */
    const val KEY_HOST_START_PREFIX = "host_start_"

    private const val KEY_PREFIX = "feature_"

    /** 快照有效期：开关切换的最大延迟，同时也是高频调用的 IPC 摊薄窗口。 */
    private const val SNAPSHOT_TTL_MS = 500L

    private class Snapshot(val at: Long, val values: Map<String, Any?>)

    @Volatile
    private var snapshot: Snapshot? = null

    /** 主开关是否打开（缺省视为打开，与 app 侧默认值一致）。 */
    fun isMasterEnabled(prefs: SharedPreferences): Boolean {
        val all = values(prefs)
        if (all.isEmpty()) return boolOf(prefs, KEY_MASTER, true)
        return all[KEY_MASTER] as? Boolean ?: true
    }

    /** 功能是否启用：主开关 + 自身开关同时为真。 */
    fun isEnabled(prefs: SharedPreferences, featureId: String): Boolean {
        if (!isMasterEnabled(prefs)) return false
        return boolKey(prefs, KEY_PREFIX + featureId, false)
    }

    /** 多选模式功能当前值（"0"/"1"/"2"）。历史 boolean 脏数据按默认值处理，不抛异常。 */
    fun getMode(prefs: SharedPreferences, featureId: String, default: String = "0"): String {
        val key = KEY_PREFIX + featureId
        val all = values(prefs)
        if (all.isEmpty()) {
            return runCatching { prefs.getString(key, default) }.getOrNull() ?: default
        }
        return all[key] as? String ?: default
    }

    fun isRootVerified(prefs: SharedPreferences): Boolean = boolKey(prefs, KEY_ROOT_VERIFIED, false)

    /** 该包是否出现在功能清单里（用于日志区分「已加载但无功能」与「未授权作用域」）。 */
    fun isScopedPackage(packageName: String): Boolean =
        FeatureCatalog.allFeatures.any { it.scope.packageName == packageName }

    // region 快照

    private fun values(prefs: SharedPreferences): Map<String, Any?> {
        val now = SystemClock.elapsedRealtime()
        snapshot?.let { if (now - it.at < SNAPSHOT_TTL_MS) return it.values }
        val fresh = runCatching { prefs.all }.getOrNull()
        if (fresh == null) {
            // 读失败不写快照，下一次调用立刻重试
            return snapshot?.values ?: emptyMap()
        }
        snapshot = Snapshot(now, fresh)
        return fresh
    }

    private fun boolKey(prefs: SharedPreferences, key: String, default: Boolean): Boolean {
        val all = values(prefs)
        if (all.isEmpty()) return boolOf(prefs, key, default)
        return all[key] as? Boolean ?: default
    }

    private fun boolOf(prefs: SharedPreferences, key: String, default: Boolean): Boolean =
        runCatching { prefs.getBoolean(key, default) }.getOrDefault(default)

    /** 丢掉快照，下一次读取立即回源（宿主进程内一般不需要手动调用）。 */
    fun invalidate() {
        snapshot = null
    }

    // endregion
}
