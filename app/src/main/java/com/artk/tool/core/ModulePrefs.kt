package com.artk.tool.core

import android.util.Log
import android.content.Context
import android.content.SharedPreferences
import io.github.libxposed.service.XposedService
import io.github.libxposed.service.XposedServiceHelper
import java.util.concurrent.CopyOnWriteArrayList

/**
 * 模块开关的持久化层（app 侧）。
 *
 * 存储走 libxposed 的 RemotePreferences（Binder 通道）：app 侧与宿主侧读写同一份
 * 由 LSPosed 管理的数据，不再依赖 world-readable 的 SharedPreferences 文件，
 * 因此彻底避开 LSPosed 2.2+ 对 legacy nsp 的废弃警告。
 *
 * 连接是异步的：[XposedServiceHelper.registerListener] 在服务可用时回调。
 * 连接成功前 UI 仍可用——读写先落到本地 SharedPreferences 作为缓存，
 * 服务就绪后会把本地独有的键迁移到 RemotePreferences。
 *
 * 键名规则 `feature_<id>`，与 [Feature.id] 一一对应；Hook 侧读同一组键，
 * 唯一入口是 [HookPrefs]（宿主进程内用 XposedInterface.getRemotePreferences 取）。
 *
 * 偏好变化监听有一处历史坑：UI 若在服务连上**之前**注册监听，拿到的是本地缓存实例，
 * 服务随后切换成远端后监听仍挂在旧实例上，表现为「界面设置不再实时生效」。
 * 现在监听统一只挂在当前生效的实例上，切换时由 [rebindListeners] 迁移。
 */
object ModulePrefs {

    /** 与 Hook 侧共用同一个偏好文件名，避免两边各写一份常量而漂移。 */
    const val FILE_NAME = HookPrefs.FILE_NAME
    const val KEY_MASTER = HookPrefs.KEY_MASTER
    const val KEY_ROOT_VERIFIED = HookPrefs.KEY_ROOT_VERIFIED

    private const val KEY_PREFIX = "feature_"

    /** 已生效基线的存储文件（app 侧私有，不进 RemotePreferences）。 */
    private const val STATE_FILE = "artk_state_prefs"

    /** 每个功能最近一次改配置的时间戳前缀，配合宿主启动戳判断手动重启。 */
    private const val KEY_CHANGED_PREFIX = "changed_"

    /** 本地缓存（服务未连上时兜底，保证 UI 不卡顿）。 */
    @Volatile
    private var localPrefs: SharedPreferences? = null

    /** Application context，用于服务就绪后做一次性 UI 偏好迁移。 */
    @Volatile
    private var appContext: Context? = null

    /** libxposed 远端偏好；仅当框架可用且模块已启用时非空。 */
    @Volatile
    private var remotePrefs: SharedPreferences? = null

    @Volatile
    private var listenerRegistered = false

    private val readyCallbacks = CopyOnWriteArrayList<(Boolean) -> Unit>()

    /** 已注册的 UI 监听器；切换偏好实例时需要在新实例上重挂。 */
    private val changeListeners =
        CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener>()

    /** 这些监听器当前挂在哪个实例上（local 或 remote）。 */
    @Volatile
    private var listenerHost: SharedPreferences? = null

    /** 模块当前是否通过 libxposed 服务连上（即模块真正在框架里生效）。 */
    val isRemoteReady: Boolean get() = remotePrefs != null

    /** 注册服务监听。应在 Application.onCreate 调用一次。 */
    fun init(context: Context) {
        appContext = context.applicationContext
        localPrefs = context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
        if (listenerRegistered) return
        listenerRegistered = true
        runCatching {
            XposedServiceHelper.registerListener(object : XposedServiceHelper.OnServiceListener {
                override fun onServiceBind(service: XposedService) {
                    try {
                        val prefs = service.getRemotePreferences(FILE_NAME)
                        // 先把本地独有的键补进远端，再把监听迁到远端实例上，
                        // 避免 UI 在迁移写入时就收到一堆半成品回调。
                        migrateLocalToRemote(prefs)
                        remotePrefs = prefs
                        rebindListeners(prefs)
                        // 旧版本的 ui_* 存在这份偏好里，归位到 UI 偏好文件
                        appContext?.let { ctx -> runCatching { UiPrefs.migrateLegacy(ctx) } }
                        Log.i("ModulePrefs", "libxposed 远端偏好已连接")
                        readyCallbacks.forEach { runCatching { it(true) } }
                    } catch (t: Throwable) {
                        Log.w("ModulePrefs", "获取远端偏好失败: ${t.message}")
                    }
                }

                override fun onServiceDied(service: XposedService) {
                    remotePrefs = null
                    localPrefs?.let { rebindListeners(it) }
                    Log.w("ModulePrefs", "libxposed 服务断开，回退本地缓存")
                    readyCallbacks.forEach { runCatching { it(false) } }
                }
            })
        }.onFailure {
            Log.w("ModulePrefs", "注册 XposedServiceHelper 失败: ${it.message}")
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

    /**
     * 偏好变化监听：只挂在「当前生效的那一个」prefs 实例上。
     * 同时挂 local 与 remote 会导致一次写入触发两次回调，因此不这么做。
     */
    fun registerListener(context: Context, listener: SharedPreferences.OnSharedPreferenceChangeListener) {
        if (changeListeners.contains(listener)) return
        val host = prefs(context)
        runCatching { host.registerOnSharedPreferenceChangeListener(listener) }
        changeListeners.add(listener)
        listenerHost = host
    }

    fun unregisterListener(context: Context, listener: SharedPreferences.OnSharedPreferenceChangeListener) {
        changeListeners.remove(listener)
        runCatching { listenerHost?.unregisterOnSharedPreferenceChangeListener(listener) }
        runCatching { localPrefs?.unregisterOnSharedPreferenceChangeListener(listener) }
        runCatching { remotePrefs?.unregisterOnSharedPreferenceChangeListener(listener) }
    }

    /** 偏好实例切换（本地 ↔ 远端）时把已注册的监听器搬过去。 */
    private fun rebindListeners(newHost: SharedPreferences) {
        val old = listenerHost
        if (old === newHost) return
        changeListeners.forEach { listener ->
            if (old != null) runCatching { old.unregisterOnSharedPreferenceChangeListener(listener) }
            runCatching { newHost.registerOnSharedPreferenceChangeListener(listener) }
        }
        listenerHost = newHost
    }

    /**
     * 服务就绪后，把本地缓存里的键补写远端，避免升级后开关丢失。
     * 关键：只补远端「缺失」的键，绝不覆盖远端已有值——否则本地的旧默认值
     * 会在每次绑定时把用户改过的配置冲掉，表现为重启后恢复默认。
     *
     * 只迁移「模块自己的键」（主开关 / root 标记 / feature_*）：
     * 界面偏好与页签等 UI 状态归 UiPrefs（独立文件），不应进入宿主可读的通道。
     */
    private fun migrateLocalToRemote(remote: SharedPreferences) {
        val local = localPrefs ?: return
        val snapshot = local.all
        if (snapshot.isEmpty()) return
        val editor = remote.edit()
        var migrated = 0
        snapshot.forEach { (key, value) ->
            if (!isModuleKey(key)) return@forEach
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
        Log.i("ModulePrefs", "已迁移 $migrated 个本地键到远端偏好（远端已有键不覆盖）")
    }

    /** 属于模块配置的键：主开关、root 标记、feature_*。 */
    private fun isModuleKey(key: String): Boolean =
        key == KEY_MASTER || key == KEY_ROOT_VERIFIED || key.startsWith(KEY_PREFIX)

    fun isMasterEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_MASTER, true)

    fun setMasterEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_MASTER, enabled).apply()
    }

    /**
     * 功能自身开关值，**不含**主开关。
     * 值比对必须用它：关掉总开关只让功能不生效，并不代表配置变了，不该整页标黄。
     */
    fun rawEnabled(context: Context, id: String): Boolean {
        val key = KEY_PREFIX + id
        return try {
            prefs(context).getBoolean(key, false)
        } catch (e: ClassCastException) {
            Log.w("ModulePrefs", "键 $key 不是布尔（多为多选模式功能），按未启用处理")
            false
        }
    }

    fun isEnabled(context: Context, id: String): Boolean =
        isMasterEnabled(context) && rawEnabled(context, id)

    /** 静默写入（状态校正用）：不记 changed 时间戳，避免被误判为需要重启。 */
    fun setEnabledQuiet(context: Context, id: String, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_PREFIX + id, enabled).apply()
    }

    fun setEnabled(context: Context, id: String, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_PREFIX + id, enabled).apply()
        markChanged(context, id)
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
            Log.w("ModulePrefs", "键 $key 存在历史 boolean 脏数据，已清理回默认 $default")
            prefs(context).edit().remove(key).apply()
            default
        }
    }

    fun setMode(context: Context, id: String, value: String) {
        prefs(context).edit().putString(KEY_PREFIX + id, value).apply()
        markChanged(context, id)
    }

    // region 已生效基线：精确判定「哪个功能真的需要重启」

    /** 功能的当前配置值：布尔功能 "1"/"0"，多选模式功能为下标字符串。 */
    private fun valueOf(feature: Feature, all: Map<String, Any?>): String =
        if (feature.isModeFeature) {
            (all[KEY_PREFIX + feature.id] as? String) ?: "0"
        } else {
            if (all[KEY_PREFIX + feature.id] as? Boolean == true) "1" else "0"
        }

    /** 当前值 vs 宿主已生效值。 */
    data class FeatureState(val value: String, val applied: String) {
        val dirty: Boolean get() = value != applied

        /** 开关本身是否为开（不含主开关，主开关的影响在调用方单独叠加）。 */
        val on: Boolean get() = value == "1"
    }

    /**
     * 批量读取功能状态：一次远端偏好快照 + 一次本地基线快照。
     *
     * 基线缺失（首次运行 / 升级）时以当前值落盘为基线，避免一上来全部标黄。
     * 只有 [Feature.needsRestart] 为真的功能参与判定（未接入、免注入的天然不黄）。
     *
     * 这样「改 A 而 B 同作用域也变黄」「改回原值仍黄」都不会再出现——
     * 判定只看该功能自己的值，与「哪个页面点过开关」无关。
     */
    fun readStates(context: Context, features: List<Feature>): Map<String, FeatureState> {
        val all = runCatching { prefs(context).all }.getOrDefault(emptyMap())
        val sp = statePrefs(context)
        reconcileHostRestarts(context, all, sp)
        val applied = runCatching { sp.all }.getOrDefault(emptyMap())

        val out = HashMap<String, FeatureState>(features.size)
        val fresh = LinkedHashMap<String, String>()
        features.forEach { feature ->
            val value = valueOf(feature, all)
            val key = appliedKey(feature.id)
            val base = applied[key] as? String ?: run {
                if (feature.needsRestart) fresh[key] = value
                value
            }
            out[feature.id] = FeatureState(value, if (feature.needsRestart) base else value)
        }
        if (fresh.isNotEmpty()) {
            val editor = sp.edit()
            fresh.forEach { (k, v) -> editor.putString(k, v) }
            editor.apply()
        }
        return out
    }

    /** 该功能是否需要重启作用域才生效。 */
    fun isDirty(context: Context, feature: Feature): Boolean {
        if (!feature.needsRestart) return false
        return readStates(context, listOf(feature))[feature.id]?.dirty == true
    }

    /** 是否还有任何功能没生效。 */
    fun hasDirty(context: Context): Boolean = dirtyScopes(context).isNotEmpty()

    /** 真正需要重启的作用域（按功能值差异推导，不是「本页改过什么」）。 */
    fun dirtyScopes(context: Context): List<ScopeProcess> {
        val states = readStates(context, FeatureCatalog.allFeatures)
        val scopes = FeatureCatalog.allFeatures
            .filter { it.needsRestart && states[it.id]?.dirty == true }
            .mapTo(mutableSetOf()) { it.scope }
        if (scopes.isEmpty()) return emptyList()
        return ScopeProcess.entries.filter { it in scopes }
    }

    /** 重启某作用域之后调用：把这些功能的当前值记为「已生效」。 */
    fun markApplied(context: Context, features: List<Feature>) {
        if (features.isEmpty()) return
        val all = runCatching { prefs(context).all }.getOrDefault(emptyMap())
        val editor = statePrefs(context).edit()
        features.forEach { editor.putString(appliedKey(it.id), valueOf(it, all)) }
        editor.apply()
    }

    /** 记录配置变更时刻；宿主在它之后重启过，就算手动重启也已生效。 */
    private fun markChanged(context: Context, id: String) {
        statePrefs(context).edit().putLong(KEY_CHANGED_PREFIX + id, System.currentTimeMillis()).apply()
    }

    private fun changedAt(sp: SharedPreferences, id: String): Long =
        runCatching { sp.getLong(KEY_CHANGED_PREFIX + id, 0L) }.getOrDefault(0L)

    /** HostStartedReceiver 写入：某作用域最近一次被注入/重启的时刻。 */
    fun markHostStarted(context: Context, packageName: String) {
        statePrefs(context).edit()
            .putLong(HookPrefs.KEY_HOST_START_PREFIX + packageName, System.currentTimeMillis())
            .apply()
    }

    private fun hostStartedAt(context: Context, packageName: String): Long =
        runCatching {
            statePrefs(context).getLong(HookPrefs.KEY_HOST_START_PREFIX + packageName, 0L)
        }.getOrDefault(0L)

    /**
     * 宿主进程自己重启过的情况：Hook 侧写入的 host_start_<pkg> 晚于配置变更时刻，
     * 就把这些功能的基线推到当前值，不再要求用户走模块内的「重启作用域」。
     */
    private fun reconcileHostRestarts(
        context: Context,
        all: Map<String, Any?>,
        sp: SharedPreferences
    ) {
        val editor = sp.edit()
        var reconciled = false
        FeatureCatalog.allFeatures.forEach { feature ->
            if (!feature.needsRestart) return@forEach
            val started = hostStartedAt(context, feature.scope.packageName)
            if (started <= 0L) return@forEach
            val at = changedAt(sp, feature.id)
            if (at > started) return@forEach
            val value = valueOf(feature, all)
            val key = appliedKey(feature.id)
            if (sp.getString(key, null) != value) {
                editor.putString(key, value)
                reconciled = true
            }
        }
        if (reconciled) editor.apply()
    }

    private fun statePrefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(STATE_FILE, Context.MODE_PRIVATE)

    private fun appliedKey(id: String) = "applied_$id"

    // endregion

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
