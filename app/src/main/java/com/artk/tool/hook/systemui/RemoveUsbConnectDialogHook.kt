package com.artk.tool.hook.systemui

import android.content.Context
import android.content.SharedPreferences
import android.os.SystemClock
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import com.artk.tool.entry.ModulePrefs
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能：移除 USB 连接对话框（system_remove_usb_dialog）。
 *
 * 移植自 LuckyTool v1.3.5 `com.luckyzyx.luckytool.hook.scopes.systemui.RemoveUSBConnectDialog`。
 * 本机（PJZ110 / OS V17.0.0）SystemUI 实测类名 `com.oplus.systemui.usb.UsbService`，
 * 目标方法/字段均存在：showUsbDialog(boolean) / onUsbSelect(int) /
 * changeUsbConfig(int, Context) / mNeedShowUsbDialog / mContext。
 *
 * 核心逻辑（与 LuckyTool 一致）：
 *  1. before `showUsbDialog(boolean)`：把 mNeedShowUsbDialog 置 false；
 *  2. 3 秒节流后强制 `onUsbSelect(1)`（文件传输/MTP）+ `changeUsbConfig(1, context)`；
 *  3. 直接短路原方法（return null），对话框不再弹出；
 *  4. 兜底 hook onUsbConnected / updateUsbNotification（版本差异时生效）。
 *
 * 副作用：插入 USB 会静默切到文件传输模式（MTP），且 ADB 通知照常更新。
 */
object RemoveUsbConnectDialogHook {

    const val FEATURE_ID = "system_remove_usb_dialog"

    private const val TAG = "ArtkTool"
    private const val CLASS_PRIMARY = "com.oplus.systemui.usb.UsbService"
    private const val CLASS_ALT1 = "com.oplusos.systemui.notification.usb.UsbService"
    private const val CLASS_ALT2 = "com.coloros.systemui.notification.usb.UsbService"

    private const val MODE_MTP = 1
    private const val THROTTLE_MS = 3000L

    @Volatile
    private var lastForceTime = 0L

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val clazz = listOf(CLASS_PRIMARY, CLASS_ALT1, CLASS_ALT2)
            .asSequence()
            .mapNotNull { runCatching { Class.forName(it, false, classLoader) }.getOrNull() }
            .firstOrNull()
        if (clazz == null) {
            xp.log(android.util.Log.WARN, TAG, "UsbService 类不存在，移除USB对话框未生效")
            return false
        }

        var hooked = false

        // 主路径：showUsbDialog(boolean)
        val showDialog = clazz.declaredMethods.firstOrNull {
            it.name == "showUsbDialog" && it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == Boolean::class.javaPrimitiveType
        }
        if (showDialog != null) {
            hooked = runCatching {
                xp.hook(showDialog).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (!ModulePrefs.isEnabled(prefs, FEATURE_ID)) return@intercept chain.proceed()
                    val owner = chain.thisObject
                    if (owner == null) return@intercept chain.proceed()
                    runCatching { suppressDialog(owner) }
                        .onFailure { xp.log(android.util.Log.WARN, TAG, "USB 对话框拦截失败: ${it.message}") }
                    // 短路：不执行原方法，对话框不显示
                    null
                }
            }.isSuccess
            if (hooked) {
                xp.log(android.util.Log.INFO, TAG, "已 hook ${clazz.name}.showUsbDialog(boolean)")
                return true
            }
        }

        // 兜底路径 1：onUsbConnected(...)
        val onConnected = clazz.declaredMethods.firstOrNull { it.name == "onUsbConnected" }
        if (onConnected != null) {
            hooked = runCatching {
                xp.hook(onConnected).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val result = chain.proceed()
                    if (!ModulePrefs.isEnabled(prefs, FEATURE_ID)) return@intercept result
                    val owner = chain.thisObject
                    val context = chain.args.lastOrNull() as? Context
                    if (owner != null && context != null) {
                        runCatching { forceMtp(owner, context) }
                            .onFailure { xp.log(android.util.Log.WARN, TAG, "USB 兜底强制失败: ${it.message}") }
                    }
                    result
                }
            }.isSuccess
            if (hooked) {
                xp.log(android.util.Log.INFO, TAG, "已 hook ${clazz.name}.onUsbConnected (兜底)")
                return true
            }
        }

        // 兜底路径 2：updateUsbNotification(...) 只把 NeedShowUsbDialog 标志位压掉
        val updateNotif = clazz.declaredMethods.firstOrNull { it.name == "updateUsbNotification" }
        if (updateNotif != null) {
            hooked = runCatching {
                xp.hook(updateNotif).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    if (ModulePrefs.isEnabled(prefs, FEATURE_ID)) {
                        chain.thisObject?.let { runCatching { setNeedShowDialogFalse(it) } }
                    }
                    chain.proceed()
                }
            }.isSuccess
            if (hooked) {
                xp.log(android.util.Log.INFO, TAG, "已 hook ${clazz.name}.updateUsbNotification (兜底)")
                return true
            }
        }

        xp.log(android.util.Log.WARN, TAG, "移除USB对话框未生效：无匹配方法")
        return false
    }

    /** 压标志位 + 节流强制 MTP。 */
    private fun suppressDialog(owner: Any) {
        setNeedShowDialogFalse(owner)
        val now = SystemClock.elapsedRealtime()
        if (now - lastForceTime < THROTTLE_MS) return
        lastForceTime = now

        invoke(owner, "onUsbSelect", MODE_MTP)
        val context = findField(owner.javaClass, "mContext", "android.content.Context")?.get(owner) as? Context
            ?: chainContextFallback(owner)
        if (context != null) invokeChangeUsbConfig(owner, context)
    }

    private fun forceMtp(owner: Any, context: Context) {
        setNeedShowDialogFalse(owner)
        val now = SystemClock.elapsedRealtime()
        if (now - lastForceTime < THROTTLE_MS) return
        lastForceTime = now
        invoke(owner, "onUsbSelect", MODE_MTP)
        invokeChangeUsbConfig(owner, context)
    }

    private fun setNeedShowDialogFalse(owner: Any) {
        val f = findField(owner.javaClass, "mNeedShowUsbDialog", null)
            ?: findField(owner.javaClass, "NeedShowUsbDialog", null)
            ?: return
        f.isAccessible = true
        if (f.type == Boolean::class.javaPrimitiveType || f.type == Boolean::class.java) {
            f.setBoolean(owner, false)
        }
    }

    /** changeUsbConfig 参数顺序在不同版本有 (int, Context) / (Context, int) 两种，按签名自适应。 */
    private fun invokeChangeUsbConfig(owner: Any, context: Context) {
        val m = owner.javaClass.methods.firstOrNull {
            it.name == "changeUsbConfig" && it.parameterTypes.size == 2 &&
                it.parameterTypes.contains(Context::class.java) &&
                it.parameterTypes.contains(Int::class.javaPrimitiveType)
        } ?: return
        m.isAccessible = true
        if (m.parameterTypes[0] == Int::class.javaPrimitiveType) {
            m.invoke(owner, MODE_MTP, context)
        } else {
            m.invoke(owner, context, MODE_MTP)
        }
    }

    private fun invoke(owner: Any, name: String, arg: Int) {
        val m: Method = owner.javaClass.methods.firstOrNull {
            it.name == name && it.parameterTypes.size == 1 &&
                it.parameterTypes[0] == Int::class.javaPrimitiveType
        } ?: return
        m.isAccessible = true
        m.invoke(owner, arg)
    }

    /** owner 是 Service 时本身就是 Context。 */
    private fun chainContextFallback(owner: Any): Context? = owner as? Context

    private fun findField(clazz: Class<*>, name: String, typeHint: String?): Field? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            for (f in c.declaredFields) {
                val nameOk = f.name == name || (typeHint == null && f.name.contains(name, ignoreCase = true))
                val typeOk = typeHint == null || f.type.name.contains(typeHint)
                if (nameOk && typeOk && !Modifier.isStatic(f.modifiers)) {
                    f.isAccessible = true
                    return f
                }
            }
            c = c.superclass
        }
        return null
    }
}
