package com.artk.tool.hook.systemui

import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import com.artk.tool.entry.HookPrefs
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

/**
 * 功能：未连接蓝牙时隐藏状态栏蓝牙图标（statusbar_hide_bt_icon）。
 *
 * 实现照 `_ref/LuckyTool-功能分析合集-20261205/V17-可行性确认.md` 第 4 节复刻：
 *  - hook `com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl`
 *    里名字含 "updateBluetooth" 的方法（V17 实测为 `updateBluetooth$1()V`），
 *    旧类名 `com.oplusos.systemui.statusbar.phone.PhoneStatusBarPolicyEx` 作兜底；
 *  - before：读 `bluetoothController.mEnabled` / `.mConnectionState`
 *    （字段名在宿主 dex 中未混淆，仍按名字优先、类型兜底查找）；
 *  - 蓝牙已开启但未连接（`mConnectionState != 2`）→
 *    `statusBarIconController.setIconVisibility(slotBluetooth, false)` 并 `setResult(null)`。
 *
 * 状态栏图标只有一个出口 `setIconVisibility(slot, visible)`，掐掉原方法体即可让本轮不点亮；
 * 连接设备后 state==2，不拦，图标照常出现。
 *
 * 开关在每次回调里现读（HookPrefs.reload() + isEnabled），模块内切换无需重启 SystemUI；
 * 但 hook 注册本身发生在进程加载期，新装/更新模块后仍需重启 SystemUI 一次。
 */
object StatusBarBluetoothIconHook {

    /** 对应 FeatureCatalog 里的功能 id，持久化键为 `feature_<id>`。 */
    const val FEATURE_ID = "statusbar_hide_bt_icon"

    private const val TAG = "ArtkTool"
    private const val CLASS_PRIMARY = "com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl"
    private const val CLASS_FALLBACK = "com.oplusos.systemui.statusbar.phone.PhoneStatusBarPolicyEx"

    /** BluetoothAdapter.STATE_CONNECTED */
    private const val STATE_CONNECTED = 2

    private val callback = object : XC_MethodHook() {
        override fun beforeHookedMethod(param: MethodHookParam) {
            val owner = param.thisObject ?: return
            // 现读开关：XSharedPreferences 缓存文件内容，reload 保证热切换生效
            HookPrefs.reload()
            if (!HookPrefs.isEnabled(FEATURE_ID)) return
            runCatching { hideIfDisconnected(owner, param) }.onFailure {
                log("蓝牙图标 hook 执行失败: $it")
            }
        }
    }

    /**
     * 在 SystemUI 进程内注册 hook。
     * @return 是否成功命中并注册（写日志供 LSPosed 管理器排查）
     */
    fun apply(classLoader: ClassLoader): Boolean {
        for (className in arrayOf(CLASS_PRIMARY, CLASS_FALLBACK)) {
            val clazz = runCatching { XposedHelpers.findClass(className, classLoader) }.getOrNull()
            if (clazz == null) {
                log("类不存在，跳过: $className")
                continue
            }
            val target = findUpdateMethod(clazz)
            if (target == null) {
                log("类存在但未找到 updateBluetooth* 方法: $className")
                continue
            }
            val registered = runCatching { XposedBridge.hookMethod(target, callback) }
            if (registered.isSuccess) {
                log(
                    "已 hook $className.${target.name}" +
                        "(${target.parameterTypes.joinToString(",") { it.simpleName }})"
                )
                return true
            }
            log("hook 注册失败: $className.${target.name} → ${registered.exceptionOrNull()}")
        }
        log("statusbar_hide_bt_icon 未生效：两个候选类均未命中")
        return false
    }

    /** 名含匹配取目标方法；同名单冲突时优先无参版本（V17 的 updateBluetooth$1 为 ()V）。 */
    private fun findUpdateMethod(clazz: Class<*>): Method? =
        clazz.declaredMethods
            .filter { !it.isSynthetic && it.name.contains("updateBluetooth") }
            .maxByOrNull { if (it.parameterTypes.isEmpty()) 1 else 0 }

    private fun hideIfDisconnected(owner: Any, param: XC_MethodHook.MethodHookParam) {
        val controller = findField(owner.javaClass, "bluetoothController", "BluetoothController")
            ?.get(owner) ?: return

        val enabledField = findField(controller.javaClass, "mEnabled", null) ?: return
        val stateField = findField(controller.javaClass, "mConnectionState", null) ?: return
        val enabled = enabledField.getBoolean(controller)
        val connectionState = stateField.getInt(controller)

        // 蓝牙没开：系统原逻辑本来就会隐藏图标，不用拦
        if (!enabled || connectionState == STATE_CONNECTED) return

        val iconController = findField(owner.javaClass, "statusBarIconController", "StatusBarIconController")
            ?.get(owner) ?: return
        val slot = findField(owner.javaClass, "slotBluetooth", null)?.get(owner) as? String ?: return

        setIconVisibility(iconController, slot, false)
        param.result = null
    }

    /**
     * 字段查找：先按名字（含父类链），找不到再按类型名兜底（防混淆改名）。
     * 实例字段限定（跳过 static），命中即设 accessible。
     */
    private fun findField(clazz: Class<*>, name: String, typeNameHint: String?): Field? {
        var c: Class<*>? = clazz
        while (c != null && c != Any::class.java) {
            for (f in c.declaredFields) {
                if (f.name == name && (typeNameHint == null || f.type.name.contains(typeNameHint))) {
                    f.isAccessible = true
                    return f
                }
            }
            c = c.superclass
        }
        if (typeNameHint != null) {
            var c2: Class<*>? = clazz
            while (c2 != null && c2 != Any::class.java) {
                for (f in c2.declaredFields) {
                    if (!Modifier.isStatic(f.modifiers) && f.type.name.contains(typeNameHint)) {
                        f.isAccessible = true
                        return f
                    }
                }
                c2 = c2.superclass
            }
        }
        return null
    }

    /** setIconVisibility(String, boolean)：实现在 StatusBarIconControllerImpl，接口亦有声明，public 链上必可取。 */
    private fun setIconVisibility(iconController: Any, slot: String, visible: Boolean) {
        val candidates = iconController.javaClass.methods +
            iconController.javaClass.declaredMethods
        for (m in candidates) {
            if (m.name == "setIconVisibility" && m.parameterTypes.size == 2 &&
                m.parameterTypes[0] == String::class.java &&
                m.parameterTypes[1] == Boolean::class.javaPrimitiveType
            ) {
                m.isAccessible = true
                m.invoke(iconController, slot, visible)
                return
            }
        }
        throw NoSuchMethodException("setIconVisibility(String, boolean) on ${iconController.javaClass.name}")
    }

    private fun log(message: String) {
        XposedBridge.log("[$TAG] $message")
    }
}
