package com.artk.tool.hook.packageinstaller

import com.artk.tool.core.HookLog
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能：禁用启动 AppDetail（installer_disable_app_detail）。
 *
 * OPlus 安装器在解析 APK 后会调用一个内部判定方法，决定「是否跳到 com.oplus.appdetail
 * 做风险扫描结果 / 应用详情展示」。该方法返回 int 状态码，9 表示「跳过验证、不跳转」。
 * 这里直接 Hook 这个判定并恒返回 9。
 *
 * 关键教训（0.4.3 修复）：早期实现按包名拦截 Activity.startActivity 指向
 * com.oplus.appdetail 的跳转，但 OPlus 的**安装确认页 InstallGuideActivity 也在该包内**，
 * 于是安装页面被一起拦掉，出现「点安装没反应 / 不显示安装页面」。
 * 正确做法是不碰 Activity 跳转，只改这个「要不要跳」的判定值。
 *
 * 判定类在 ColorOS 里是混淆名：安装器 17.0.0 基线为 `m1.c` 的 `static int(Context,String)`，
 * 17.0.1 重排为默认包 `x5.a(Context)`（内部返回 9 = customize api skip verification，
 * `x5.f(Activity,boolean)` 由 InstallStart / UninstallerActivity 调用并透传 a() 的非 0 结果）。
 * 用候选类名 + 两种签名校验定位；任何一步对不上就放弃挂载，绝不退化成按包名拦截 Activity，
 * 以免再次破坏安装流程。探测与挂载共用 [locateDecisionMethod]，避免锚点漂移。
 */
object DisableAppDetailHook {

    const val FEATURE_ID = "installer_disable_app_detail"

    private const val TAG = "ArtkTool"

    /** 跳过 appdetail 校验 / 不跳转的状态码。 */
    private const val SKIP_APPDETAIL_CODE = 9

    /**
     * 判定类候选名，按命中概率排序。
     * OPlus 每个版本类名不同（混淆器生成），这里收录已知样本；
     * 找不到就安全跳过，不影响安装。
     */
    internal val CANDIDATE_CLASSES = arrayOf(
        "x5",                   // 安装器 17.0.1：默认包，AppDetailRedirectionUtils
        "m1.c",                 // 17.0.0 基线实测
        "m1.b",                 // 相邻版本常见混淆名
        "com.oplus.appdetail.AppDetailRedirectionUtils",
        "com.android.packageinstaller.oplus.AppDetailRedirectionUtils"
    )

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val target = locateDecisionMethod(classLoader)
        if (target == null) {
            xp.log(
                Log.WARN, TAG,
                "$FEATURE_ID 未生效：未找到 AppDetail 跳转判定方法（已尝试 ${CANDIDATE_CLASSES.size} 个候选），" +
                    "为保证安装流程可用，已安全跳过"
            )
            return false
        }

        val hooked = runCatching {
            xp.hook(target).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (HookPrefs.isEnabled(prefs, FEATURE_ID)) SKIP_APPDETAIL_CODE
                else chain.proceed()
            }
        }
        if (hooked.isSuccess) {
            HookLog.info(
                xp, TAG,
                "已 hook ${target.declaringClass.name}.${target.name} → 恒返回 $SKIP_APPDETAIL_CODE（不跳 AppDetail）"
            )
            return true
        }
        xp.log(Log.WARN, TAG, "hook ${target.name} 失败: ${hooked.exceptionOrNull()?.message}")
        return false
    }

    /**
     * 定位判定方法：17.0.1 为 `static int(Context)`（x5.a），旧版为 `static int(Context, String)`。
     * 只做签名校验，不对 Activity 跳转做任何拦截；探测直接复用本方法。
     */
    internal fun locateDecisionMethod(classLoader: ClassLoader): Method? {
        for (className in CANDIDATE_CLASSES) {
            val method = runCatching {
                val clazz = Class.forName(className, false, classLoader)
                clazz.declaredMethods.firstOrNull {
                    if (!Modifier.isStatic(it.modifiers) || it.returnType != java.lang.Integer.TYPE) return@firstOrNull false
                    val p = it.parameterTypes
                    (p.size == 1 && p[0] == Context::class.java) ||
                        (p.size == 2 && p[0] == Context::class.java && p[1] == String::class.java)
                }?.apply { isAccessible = true }
            }.getOrNull()
            if (method != null) return method
        }
        return null
    }
}
