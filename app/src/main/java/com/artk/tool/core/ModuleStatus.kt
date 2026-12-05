package com.artk.tool.core

/**
 * 模块是否已被 LSPosed 注入本进程。
 *
 * 只有当用户在 LSPosed 里勾选 `com.artk.tool` 作用域时，本进程才会被注入，
 * 此时 `XposedBridge` 才可加载，据此可以真实判断激活状态，而不是猜。
 */
object ModuleStatus {

    data class Info(val active: Boolean, val bridgeVersion: Int)

    fun detect(): Info = runCatching {
        val bridge = Class.forName("de.robv.android.xposed.XposedBridge")
        val version = bridge.getMethod("getXposedVersion").invoke(null) as? Int ?: 0
        Info(active = true, bridgeVersion = version)
    }.getOrDefault(Info(active = false, bridgeVersion = 0))
}
