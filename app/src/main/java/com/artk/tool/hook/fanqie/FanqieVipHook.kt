package com.artk.tool.hook.fanqie

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Constructor
import java.lang.reflect.Method

/**
 * 功能：番茄免费小说「解锁会员」（fanqie_unlock_vip）。
 *
 * 【方案来源：逆向 HookVip v4.1.7（2026-12-13）】
 * HookVip 的 `top.hookvip.pro.core.C1112` 用 DexKit 找到 VipInfoModel 的所有构造器，
 * 在 before 用 `C0609.case22` 改参数：
 *   args[0]=String("113143670061")  expireTime（秒级时间戳，≈5555 年）
 *   args[1]=String("1")             isVip
 *   args[2]=String("113143670061")  leftTime
 *   遍历参数：boolean → true；int → 1000000
 * 另有两个辅助 hook（C0609(23) 伪装社交数据、C0609(24) 去广告），本功能不实现。
 *
 * 【本机反编译复核：com.dragon.read 7.4.7.32，apks/com.dragon.read_7.4.7.32.apk】
 * `reports/single/com_dragon_read_user_model_VipInfoModel.java`（classes26.dex）：
 * ```java
 * public VipInfoModel(String str, String str2, String str3,
 *                     boolean z19, boolean z29, int i19, boolean z39,
 *                     VipCommonSubType vipCommonSubType) {
 *     this.expireTime = str;      // @SerializedName("expire_time")
 *     this.isVip = str2;          // @SerializedName("is_vip")
 *     this.leftTime = str3;       // @SerializedName("left_time")
 *     this.isAutoCharge = z19;    // @SerializedName("is_auto_charge")
 *     this.isUnionVip = z29;      // @SerializedName("is_union_vip")
 *     this.unionSource = i19;     // @SerializedName("union_source")
 *     this.isAdVip = z39;         // @SerializedName("is_ad_vip")
 *     this.subType = vipCommonSubType;
 * }
 * ```
 * 字段全为 public final，因此必须在构造时从源头改参数，after 反射改 final 字段不可靠。
 *
 * 【实现差异】
 * - HookVip 用 DexKit 定位混淆类；本模块只适配已核验的 7.4.7.32，直接 Class.forName +
 *   按参数个数/类型匹配构造器即可，不引入 DexKit 依赖。
 * - 用 `parameterTypes[i]` 判定类型（而非 instanceof 实参），实参为 null 时也能正确改。
 * - String 参数按出现顺序赋 3 个值（不硬编码下标），兼容将来字段顺序调整。
 * - 挂载按开关 [HookPrefs.isEnabled] 在 intercept 内现读，与项目其它 Hook 一致。
 */
object FanqieVipHook {

    const val FEATURE_ID = "fanqie_unlock_vip"

    private const val TAG = "ArtkTool"
    private const val CLASS_VIP_INFO = "com.dragon.read.user.model.VipInfoModel"

    /** 秒级过期时间戳，≈ 公元 5555 年（与 HookVip 一致）。 */
    private const val VIP_EXPIRE_TIME = "113143670061"

    @Volatile
    private var applied = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val clazz = runCatching { Class.forName(CLASS_VIP_INFO, false, classLoader) }.getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类不存在 $CLASS_VIP_INFO")
            return false
        }

        // 与 HookVip 一致：hook 所有 public 构造器（不写死 8 参签名），
        // 只要含 3 个 String 参数就按序赋值，其余 boolean/int 按类型改。
        val constructors: List<Constructor<*>> = clazz.declaredConstructors
            .filter { it.parameterTypes.any { t -> t == String::class.java } }
            .onEach { it.isAccessible = true }
        if (constructors.isEmpty()) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：$CLASS_VIP_INFO 无含 String 参数的构造器")
            return false
        }

        var hooked = 0
        for (ctor in constructors) {
            val types = ctor.parameterTypes
            val registered = runCatching {
                xp.hook(ctor).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept chain.proceed()

                    // chain.args 是不可变 List，改成可写数组再按类型覆写
                    val args: Array<Any?> = chain.args.toTypedArray()
                    var stringIndex = 0
                    for (i in types.indices) {
                        when {
                            types[i] == String::class.java -> {
                                stringIndex++
                                args[i] = when (stringIndex) {
                                    1 -> VIP_EXPIRE_TIME       // expireTime
                                    2 -> "1"                   // isVip
                                    3 -> VIP_EXPIRE_TIME       // leftTime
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
            else xp.log(
                Log.WARN, TAG,
                "$FEATURE_ID hook 构造器失败: ${registered.exceptionOrNull()?.message}"
            )
        }
        HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_VIP_INFO 的 $hooked 个构造器")

        // ---------------------------------------------------------------- 会员判定入口
        // 反编译 com.dragon.read.component.biz.impl.privilege.PrivilegeManager (classes4.dex)：
        // 单例 getInstance()，持 private VipInfoModel vipInfoModel，native 判定方法
        // isVip()/hasPrivilege(String)/hasNoAdPrivilege()/isForeverNoAd()/... 全走 JNI。
        // 只改构造器还不够：服务器下发的 JSONUtils.fromJson(..., VipInfoModel.class)
        // 可能走 Unsafe 分配绕开构造器，且会员页读的是这些 native 判定的结果。
        // 对 native 方法做 before→true 替换（libxposed 可拦 ArtMethod 入口，实机验证）。
        val pm = runCatching {
            Class.forName(CLASS_PRIVILEGE_MANAGER, false, classLoader)
        }.getOrNull()
        if (pm == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID：未找到 $CLASS_PRIVILEGE_MANAGER，仅构造器生效")
            return hooked > 0
        }

        var judgeHooked = 0
        for (name in TRUE_METHODS) {
            val m: Method = runCatching {
                pm.getDeclaredMethod(name, *emptyArray()).apply { isAccessible = true }
            }.getOrNull() ?: continue
            val r = runCatching {
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) true else chain.proceed()
                }
            }
            if (r.isSuccess) judgeHooked++
        }
        // hasPrivilege(String privilegeId) / isNoAd(String) / isBookAdFree(String)
        for (name in TRUE_STRING_METHODS) {
            val m: Method = runCatching {
                pm.getDeclaredMethod(name, String::class.java).apply { isAccessible = true }
            }.getOrNull() ?: continue
            val r = runCatching {
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        if (name == "isBookAdFree") 1 else true
                    } else chain.proceed()
                }
            }
            if (r.isSuccess) judgeHooked++
        }
        HookLog.info(xp, TAG, "$FEATURE_ID 已 hook PrivilegeManager 判定方法 $judgeHooked 个")
        return hooked > 0
    }

    private const val CLASS_PRIVILEGE_MANAGER =
        "com.dragon.read.component.biz.impl.privilege.PrivilegeManager"

    /** 无参 boolean 判定，全部强制 true。 */
    private val TRUE_METHODS = listOf(
        "isVip", "hasNoAdPrivilege", "isForeverNoAd", "hasNoAdFollAllScene",
        "hasNoAdForShortSeries", "hasNoAdReadConsumptionPrivilege",
        "canShowVipRelational"
    )

    /** 带单个 String 参数的方法：isBookAdFree 返回 int(1)，其余 boolean true。 */
    private val TRUE_STRING_METHODS = listOf("hasPrivilege", "isNoAd", "isBookAdFree")

    private const val VIP_UNION_SOURCE = 1000000
}
