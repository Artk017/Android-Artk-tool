package com.artk.tool.hook.launcher

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import com.artk.tool.hook.HookReflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 功能：强制启用最近任务界面的内存信息显示（launcher_ram_in_recents）。
 *
 * 逆向结论（com.android.launcher 17.5.5 / ColorOS V17，类名混淆为 `dh6`，
 * 即源码中的 `MemoryInfoManager`，位于默认包）：
 *
 *   `boolean h()` = updateMemoDisplaySwitch()，内部逻辑：
 *     this.d = Settings.Secure.getInt(cr, "display_memory_information_recent_task", 0) == 1;
 *     boolean z2 = this.m;            // m = 版本是否允许
 *     if (this.d && z2) z = true;
 *     this.d = z;                     // 两者都为 true 才显示
 *
 *   而 `m` 在构造器里由 `qpa.a = SystemProperties.getInt("ro.product.first_api_level", 0)` 决定：
 *     first_api_level > 34 → 强制 m = false（出厂 Android 15+ 的设备被永久关闭内存显示）
 *     本机 Android 17（SDK 37）→ m 恒 false，因此内存信息永远不会显示。
 *
 * 实现：hook `dh6.h()` after，开关开启时强制 `this.d = true`，绕开出厂版本限制。
 * 渲染侧 `OplusClearAllPanelView.getIsMem()` 返回的就是 `dh6.a(ctx).d`，因此改 d 即生效。
 * 另 hook 构造器 after 兜底，保证首次创建时也置 true（构造器末尾会调 h()，
 * 多数情况下 h 的 after 已覆盖，构造器兜底防止某些分支未走到 h）。
 */
object LauncherRamInfoHook {

    const val FEATURE_ID = "launcher_ram_in_recents"

    private const val TAG = "ArtkTool"
    /** MemoryInfoManager 混淆类名（默认包） */
    private const val MEMORY_INFO_MANAGER = "dh6"
    /** updateMemoDisplaySwitch()V */
    private const val METHOD_UPDATE = "h"
    /** 显示开关字段 */
    private const val FIELD_DISPLAY = "d"
    /** 渲染侧：com.oplus.quickstep.views.OplusClearAllPanelView.y(Z)V 刷新内存显示 */
    private const val PANEL_VIEW = "com.oplus.quickstep.views.OplusClearAllPanelView"
    private const val METHOD_REFRESH = "y"

    @Volatile
    private var applied = false

    /** 触发日志只打一次，避免重复创建 View 时刷屏。 */
    @Volatile
    private var triggerLogged = false

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        if (applied) return true
        applied = true

        val clazz = runCatching { Class.forName(MEMORY_INFO_MANAGER, false, classLoader) }
            .getOrNull()
        if (clazz == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：类 $MEMORY_INFO_MANAGER 未找到")
            return false
        }

        val displayField = HookReflect.findField(clazz, FIELD_DISPLAY)
        if (displayField == null || displayField.type != java.lang.Boolean.TYPE) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：字段 $FIELD_DISPLAY 未找到或类型不符")
            return false
        }

        var hookedUpdate = false
        var hookedCtor = false

        // 主路径：h()V after → 强制 d = true
        val updateMethod = HookReflect.findMethod(clazz, METHOD_UPDATE)
        if (updateMethod != null && updateMethod.parameterTypes.isEmpty() &&
            updateMethod.returnType == java.lang.Void.TYPE
        ) {
            val registered = runCatching {
                xp.hook(updateMethod).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    val owner = chain.thisObject
                    if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching { displayField.setBoolean(owner, true) }
                    }
                    result
                }
            }
            hookedUpdate = registered.isSuccess
            if (hookedUpdate) {
                HookLog.info(xp, TAG, "$FEATURE_ID 已 hook ${MEMORY_INFO_MANAGER}.$METHOD_UPDATE()")
            } else {
                xp.log(Log.WARN, TAG, "$FEATURE_ID hook $METHOD_UPDATE() 失败: ${registered.exceptionOrNull()?.message}")
            }
        } else {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未找到无参 void $METHOD_UPDATE()")
        }

        // 兜底：构造器 after → 再置一次（构造器末尾会调 h()，双保险）
        val ctor = clazz.declaredConstructors.firstOrNull { it.parameterTypes.size == 1 }
        if (ctor != null) {
            ctor.isAccessible = true
            val registered = runCatching {
                xp.hook(ctor).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    val owner = chain.thisObject
                    if (owner != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                        runCatching { displayField.setBoolean(owner, true) }
                    }
                    result
                }
            }
            hookedCtor = registered.isSuccess
        }

        if (!hookedUpdate && !hookedCtor) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：h() 与构造器均未能 hook")
            return false
        }

        // 渲染侧兜底：hook OplusClearAllPanelView 构造器，创建后主动设 d=true 并调用 y(true)
        // 触发内存信息填充（y(Z) 无内部调用点，需外部主动触发）。
        val renderApplied = runCatching {
            val panelClass = Class.forName(PANEL_VIEW, false, classLoader)
            val refresh = HookReflect.findMethod(panelClass, METHOD_REFRESH, java.lang.Boolean.TYPE)
            val getInstance = HookReflect.findStaticContextMethod(clazz, "a", android.content.Context::class.java)
            val ctor = panelClass.declaredConstructors.firstOrNull { it.parameterTypes.size == 2 }
                ?: return false
            ctor.isAccessible = true
            xp.hook(ctor).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                val owner = chain.thisObject
                if (owner != null && refresh != null && getInstance != null &&
                    HookPrefs.isEnabled(prefs, FEATURE_ID)
                ) {
                    val ctx = (owner as? android.view.View)?.context
                    // 延迟触发：等 View 完成布局、单例初始化后再刷新
                    runCatching {
                        owner.javaClass.getMethod("postDelayed", Runnable::class.java, java.lang.Long.TYPE)
                            .invoke(owner, Runnable {
                                runCatching {
                                    val instance = ctx?.let { getInstance.invoke(null, it) }
                                    if (instance != null) {
                                        displayField.setBoolean(instance, true)
                                        refresh.invoke(owner, true)
                                        if (!triggerLogged) {
                                            triggerLogged = true
                                            HookLog.info(xp, TAG, "$FEATURE_ID 已主动触发内存刷新 y(true)")
                                        }
                                    }
                                }
                            }, 1200L)
                    }
                }
                result
            }
            true
        }.getOrDefault(false)

        HookLog.info(xp, TAG, "$FEATURE_ID Hook 已注册 (h=$hookedUpdate, ctor=$hookedCtor, refresh=$renderApplied)")
        return true
    }
}
