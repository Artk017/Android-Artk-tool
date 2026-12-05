package com.artk.tool.core

import android.content.Context
import android.content.SharedPreferences
import io.github.libxposed.service.XposedService
import io.github.libxposed.service.XposedServiceHelper
import java.util.concurrent.CopyOnWriteArrayList

/**
 * 模块开关的持久化层。
 *
 * 存储走 libxposed 的 RemotePreferences（Binder 通道）：app 侧与宿主侧读写同一份
 * 由 LSPosed 管理的数据，不再依赖 world-readable 的 SharedPreferences 文件，
 * 因此彻底避开 LSPosed 2.2+ 对 legacy nsp 的废弃警告。
 *
 * 连接是异步的：[XposedServiceHelper.registerListener] 在服务可用时回调。
 * 连接成功前 UI 仍可用——读写先落到本地 SharedPreferences 作为缓存，
 * 服务就绪后 [onServiceReady] 会把缓存整体迁移到 RemotePreferences。
 *
 * 键名规则 `feature_<id>`，与 [Feature.id] 一一对应；Hook 侧经
 * [com.artk.tool.entry.HookPrefs] 用 XposedInterface.getRemotePreferences 读取同一组键。
 */
object ModulePrefs {

    const val FILE_NAME = "artk_module_prefs"
    const val KEY_MASTER = "master_enabled"
    const val KEY_ROOT_VERIFIED = "root_verified"

    private const val KEY_PREFIX = "feature_"
    private const val KEY_PENDING_RESTART = "pending_restart_scopes"

    /** 本地缓存（服务未连上时兜底，保证 UI 不卡顿）。 */
    @Volatile
    private var localPrefs: SharedPreferences? = null

    /** libxposed 远端偏好；仅当框架可用且模块已启用时非空。 */
    @Volatile
    private var remotePrefs: SharedPreferences? = null

    @Volatile
    private var listenerRegistered = false

    private val readyCallbacks = CopyOnWriteArrayList<(Boolean) -> Unit>()

    /** 模块当前是否通过 libxposed 服务连上（即模块真正在框架里生效）。 */
    val isRemoteReady: Boolean get() = remotePrefs != null

    /** 注册服务监听。应在 Application.onCreate 调用一次。 */
    fun init(context: Context) {
        localPrefs = context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
        if (listenerRegistered) return
        listenerRegistered = true
        runCatching {
            XposedServiceHelper.registerListener(object : XposedServiceHelper.OnServiceListener {
                override fun onServiceBind(service: XposedService) {
                    try {
                        val prefs = service.getRemotePreferences(FILE_NAME)
                        remotePrefs = prefs
                        migrateLocalToRemote(prefs)
                        AppLog.i("ModulePrefs", "libxposed 远端偏好已连接")
                        readyCallbacks.forEach { runCatching { it(true) } }
                    } catch (t: Throwable) {
                        AppLog.w("ModulePrefs", "获取远端偏好失败: ${t.message}")
                    }
                }

                override fun onServiceDied(service: XposedService) {
                    remotePrefs = null
                    AppLog.w("ModulePrefs", "libxposed 服务断开，回退本地缓存")
                    readyCallbacks.forEach { runCatching { it(false) } }
                }
            })
        }.onFailure {
            AppLog.w("ModulePrefs", "注册 XposedServiceHelper 失败: ${it.message}")
        }
    }

    /** 注册"远端偏好就绪"回调（UI 可据此刷新模块状态）。 */
    fun addOnReadyCallback(callback: (Boolean) -> Unit) {
        readyCallbacks.add(callback)
        if (remotePrefs != null) runCatching { callback(true) }
    }

    fun removeOnReadyCallback(callback: (Boolean) -> Unit) {
        readyCallbacks.remove(callback)
    }

    /** UI 侧访问当前生效的偏好（远端优先，未连上时用本地缓存）。 */
    fun prefs(context: Context): SharedPreferences =
        remotePrefs ?: localPrefs
            ?: context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
                .also { localPrefs = it }

    /** 兼容旧调用点：libxposed RemotePreferences 走 Binder，无需镜像文件。 */
    fun mirrorForHook(context: Context) = Unit

    /** 偏好变化时同时监听本地与远端，保证连接前后 UI 都能刷新。 */
    fun registerListener(context: Context, listener: SharedPreferences.OnSharedPreferenceChangeListener) {
        prefs(context).registerOnSharedPreferenceChangeListener(listener)
        localPrefs?.registerOnSharedPreferenceChangeListener(listener)
    }

    fun unregisterListener(context: Context, listener: SharedPreferences.OnSharedPreferenceChangeListener) {
        prefs(context).unregisterOnSharedPreferenceChangeListener(listener)
        localPrefs?.unregisterOnSharedPreferenceChangeListener(listener)
    }

    /**
     * 服务就绪后，把本地缓存里的键补写远端，避免升级后开关丢失。
     * 关键：只补远端「缺失」的键，绝不覆盖远端已有值——否则本地的旧默认值
     * 会在每次绑定时把用户改过的配置冲掉，表现为重启后恢复默认。
     */
    private fun migrateLocalToRemote(remote: SharedPreferences) {
        val local = localPrefs ?: return
        val snapshot = local.all
        if (snapshot.isEmpty()) return
        val editor = remote.edit()
        var migrated = 0
        snapshot.forEach { (key, value) ->
            if (remote.contains(key)) return@forEach
            when (value) {
                is Boolean -> editor.putBoolean(key, value)
                is Int -> editor.putInt(key, value)
                is Long -> editor.putLong(key, value)
                is Float -> editor.putFloat(key, value)
                is String -> editor.putString(key, value)
                else -> return@forEach
            }
            migrated++
        }
        if (migrated > 0) editor.apply()
        AppLog.i("ModulePrefs", "已迁移 $migrated 个本地键到远端偏好（远端已有键不覆盖）")
    }

    fun isMasterEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_MASTER, true)

    fun setMasterEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_MASTER, enabled).apply()
    }

    fun isEnabled(context: Context, id: String): Boolean =
        isMasterEnabled(context) && prefs(context).getBoolean(KEY_PREFIX + id, false)

    fun setEnabled(context: Context, id: String, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_PREFIX + id, enabled).apply()
    }

    /**
     * 多选模式的当前值（"0"/"1"/"2"）。捕获历史 boolean 脏数据并清理，
     * 避免 SharedPreferencesImpl.getString 抛 ClassCastException 导致分类页闪退。
     */
    fun getMode(context: Context, id: String, default: String = "0"): String {
        val key = KEY_PREFIX + id
        return try {
            prefs(context).getString(key, default) ?: default
        } catch (e: ClassCastException) {
            AppLog.w("ModulePrefs", "键 $key 存在历史 boolean 脏数据，已清理回默认 $default")
            prefs(context).edit().remove(key).apply()
            default
        }
    }

    fun setMode(context: Context, id: String, value: String) {
        prefs(context).edit().putString(KEY_PREFIX + id, value).apply()
    }

    /** 标记某作用域改动后待重启 */
    fun markPendingRestart(context: Context, scopeKey: String) {
        val set = getPendingRestart(context).toMutableSet()
        set.add(scopeKey)
        prefs(context).edit().putStringSet(KEY_PENDING_RESTART, set).apply()
    }

    /** 某作用域是否待重启 */
    fun isRestartPending(context: Context, scopeKey: String): Boolean =
        getPendingRestart(context).contains(scopeKey)

    fun getPendingRestart(context: Context): Set<String> =
        runCatching {
            prefs(context).getStringSet(KEY_PENDING_RESTART, emptySet()) ?: emptySet()
        }.getOrDefault(emptySet())

    /** 清除某作用域的待重启标记 */
    fun clearPendingRestart(context: Context, scopeKey: String) {
        val set = getPendingRestart(context).toMutableSet()
        set.remove(scopeKey)
        prefs(context).edit().putStringSet(KEY_PENDING_RESTART, set).apply()
    }

    fun enabledIds(context: Context): Set<String> {
        if (!isMasterEnabled(context)) return emptySet()
        return prefs(context).all.asSequence()
            .filter { (key, value) -> key.startsWith(KEY_PREFIX) && value == true }
            .map { it.key.removePrefix(KEY_PREFIX) }
            .toSet()
    }

    fun enabledCount(context: Context): Int = enabledIds(context).size

    fun isRootVerified(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ROOT_VERIFIED, false)

    fun setRootVerified(context: Context, verified: Boolean) {
        prefs(context).edit().putBoolean(KEY_ROOT_VERIFIED, verified).apply()
    }
}
