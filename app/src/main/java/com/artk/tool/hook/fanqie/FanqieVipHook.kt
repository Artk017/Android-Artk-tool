package com.artk.tool.hook.fanqie

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Constructor

/**
 * 功能：番茄免费小说「解锁本地会员权益」（fanqie_unlock_vip）。
 *
 * 【方案来源：逆向 HookVip v4.1.7（2026-12-13）】
 * HookVip 的 `top.hookvip.pro.core.C1112` 用 DexKit 找到 VipInfoModel 的所有构造器，
 * 在 before 用 `C0609.case22` 改参数：
 *   args[0]=String("113143670061")  expireTime（秒级时间戳，≈5555 年）
 *   args[1]=String("1")             isVip
 *   args[2]=String("113143670061")  leftTime
 *   遍历参数：boolean → true；int → 1000000
 *
 * 【7.4.7.32 反编译复核】`com.dragon.read.user.model.VipInfoModel`（classes26.dex）
 * 8 参构造器 `expireTime/isVip/leftTime/isAutoCharge/isUnionVip/unionSource/isAdVip/subType`，
 * 字段 public final，必须在构造时从源头改参数；`PrivilegeManager` 的判定走 native 方法。
 *
 * 【7.4.9.32 失效原因与修复（2026-12-25）】
 * 新版本引入 KMP 会员层：`PrivilegeManager.isKmpEnabled()` 为 true 时
 * `isAnyVip()` / `b()` 等直接委托给 `IKmpPrivilegeManager kmpManager`，
 * 而 kmpManager 由 `com.dragon.read.kmp.vip.impl.privilege.x.privilegeManager()`
 * 提供（`KmpServiceManager.get(IKmpPrivilegeManager.class)`，兜底 `new v()`）。
 * 也就是说原先只 hook `PrivilegeManager` 的 native 判定会被整条 KMP 链路绕过。
 * 证据：
 *  - `reports/single/com_dragon_read_component_biz_impl_privilege_PrivilegeManager.java`
 *    :93 kmpManager 字段、:268 isKmpEnabled、:400 isAnyVip → kmpManager.isAnyVip()
 *  - `reports/single/com_dragon_read_kmp_vip_impl_privilege_x.java`
 *    isVip/isAnyVip/isVip(VipCommonSubType) 按 KmpPrivilegeManager.c() 分流
 *  - `cache/fanqie_kmp_pkg.txt`：`v` 实现 IKmpPrivilegeManager（19 方法，含 isVip/isAnyVip/
 *    hasNoAdPrivilege/hasNoAdFollAllScene/hasReadPaidBookPrivilege/De(int)）
 *
 * 故现在三层一起接管：VipInfoModel 构造器（数据源）+ PrivilegeManager（legacy）
 * + KMP 入口 `x` 与实现 `v`（新链路）。所有拦截在 chain 内现读开关，异常不冒泡到宿主。
 */
object FanqieVipHook {

    const val FEATURE_ID = "fanqie_unlock_vip"

    private const val TAG = "ArtkTool"
    private const val CLASS_VIP_INFO = "com.dragon.read.user.model.VipInfoModel"
    private const val CLASS_PRIVILEGE_MANAGER =
        "com.dragon.read.component.biz.impl.privilege.PrivilegeManager"
    private const val CLASS_KMP_ENTRY = "com.dragon.read.kmp.vip.impl.privilege.x"
    private const val CLASS_KMP_MANAGER = "com.dragon.read.kmp.vip.impl.privilege.v"

    /** 秒级过期时间戳，≈ 公元 5555 年（与 HookVip 一致）。 */
    private const val VIP_EXPIRE_TIME = "113143670061"
    private const val VIP_UNION_SOURCE = 1000000

    @Volatile
    private var applied = false

    /** legacy 无参 boolean 判定，全部强制 true；7.4.9.32 起补 isAnyVip。 */
    private val TRUE_METHODS = listOf(
        "isVip", "isAnyVip", "hasNoAdPrivilege", "isForeverNoAd", "hasNoAdFollAllScene",
        "hasNoAdForShortSeries", "hasNoAdReadConsumptionPrivilege", "canShowVipRelational",
        "hasReadPaidBookPrivilege", "adVipAvailable", "canReadShortStory"
    )

    /** 带单个 String 参数的方法：isBookAdFree 返回 int(1)，其余 boolean true。 */
    private val TRUE_STRING_METHODS = listOf("hasPrivilege", "isNoAd", "isBookAdFree")

    /** KMP 层的无参 boolean 判定。isEnabled/T0/isKmpEnabled 属开关状态，不动。 */
    private val KMP_TRUE_METHODS = listOf(
        "isVip", "isAnyVip", "hasNoAdPrivilege", "hasNoAdFollAllScene",
        "hasReadPaidBookPrivilege", "hasNoAdForShortSeries"
    )

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val constructorCount = hookVipInfoConstructors(xp, classLoader, prefs)
        var judgeCount = hookJudgeClass(
            xp, classLoader, prefs, CLASS_PRIVILEGE_MANAGER,
            TRUE_METHODS, TRUE_STRING_METHODS, oneArgBoolean = false
        )
        judgeCount += hookJudgeClass(
            xp, classLoader, prefs, CLASS_KMP_ENTRY,
            KMP_TRUE_METHODS, emptyList(), oneArgBoolean = true
        )
        judgeCount += hookJudgeClass(
            xp, classLoader, prefs, CLASS_KMP_MANAGER,
            KMP_TRUE_METHODS, emptyList(), oneArgBoolean = true
        )
        HookLog.info(xp, TAG, "$FEATURE_ID 判定方法共接管 $judgeCount 个")
        return constructorCount > 0
    }

    /** 构造期伪装会员数据模型：字段是 public final，after 改字段不可靠。 */
    private fun hookVipInfoConstructors(
        xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences
    ): Int {
        val clazz = runCatching { Class.forName(CLASS_VIP_INFO, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_VIP_INFO")
            return 0
        }
        val constructors: List<Constructor<*>> = clazz.declaredConstructors
            .filter { it.parameterTypes.any { t -> t == String::class.java } }
            .onEach { it.isAccessible = true }
        if (constructors.isEmpty()) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：$CLASS_VIP_INFO 无含 String 参数的构造器")
            return 0
        }

        var hooked = 0
        for (ctor in constructors) {
            val types = ctor.parameterTypes
            val registered = runCatching {
                xp.hook(ctor).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept chain.proceed()
                    val args: Array<Any?> = chain.args.toTypedArray()
                    var stringIndex = 0
                    for (i in types.indices) {
                        when {
                            types[i] == String::class.java -> {
                                stringIndex++
                                args[i] = when (stringIndex) {
                                    1 -> VIP_EXPIRE_TIME
                                    2 -> "1"
                                    3 -> VIP_EXPIRE_TIME
                                    else -> args[i]
                                }
                            }
                            types[i] == java.lang.Boolean.TYPE -> args[i] = true
                            types[i] == java.lang.Integer.TYPE -> args[i] = VIP_UNION_SOURCE
                        }
                    }
                    HookLog.info(xp, TAG, "[番茄会员] VipInfoModel 构造参数已伪装 (${types.size} 参)")
                    chain.proceed(args)
                }
            }
            if (registered.isSuccess) hooked++
            else xp.log(Log.WARN, TAG, "$FEATURE_ID hook 构造器失败: ${registered.exceptionOrNull()?.message}")
        }
        HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_VIP_INFO 的 $hooked 个构造器")
        return hooked
    }

    /**
     * 接管一层的会员判定方法：无参 boolean 按名单、单 String 参数按名单、
     * [oneArgBoolean] 为真时再按签名特征覆盖 `De(int)` / `isVip(VipCommonSubType)` 这类方法。
     * 只 hook 具体方法（非 abstract），类不存在时静默跳过以便兼容新旧版本。
     */
    private fun hookJudgeClass(
        xp: XposedInterface,
        classLoader: ClassLoader,
        prefs: SharedPreferences,
        className: String,
        noArgNames: List<String>,
        stringArgNames: List<String>,
        oneArgBoolean: Boolean
    ): Int {
        val clazz = runCatching { Class.forName(className, false, classLoader) }.getOrNull()
            ?: return 0
        var hooked = 0

        for (m in clazz.declaredMethods) {
            if (java.lang.reflect.Modifier.isAbstract(m.modifiers)) continue
            val params = m.parameterTypes
            val kind = when {
                params.isEmpty() && m.returnType == java.lang.Boolean.TYPE &&
                    m.name in noArgNames -> Kind.TRUE
                params.size == 1 && params[0] == String::class.java && m.name in stringArgNames ->
                    if (m.returnType == java.lang.Integer.TYPE) Kind.ONE else Kind.TRUE
                oneArgBoolean && params.size == 1 && m.returnType == java.lang.Boolean.TYPE &&
                    (params[0] == java.lang.Integer.TYPE ||
                        params[0].name.endsWith("VipCommonSubType")) -> Kind.TRUE
                else -> null
            } ?: continue

            val registered = runCatching {
                m.isAccessible = true
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        if (kind == Kind.ONE) 1 else true
                    } else chain.proceed()
                }
            }
            if (registered.isSuccess) hooked++
            else xp.log(Log.WARN, TAG, "$FEATURE_ID hook $className.${m.name} 失败: ${registered.exceptionOrNull()?.message}")
        }
        HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $className 判定方法 $hooked 个")
        return hooked
    }

    private enum class Kind { TRUE, ONE }
}
