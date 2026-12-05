package com.artk.tool.core

import android.os.Build

/**
 * 本机环境快照，用于首页展示与后续按版本路由 Hook 实现。
 *
 * 参考结论（_ref）：充电功能按 `SDK >= 34` 分支、手电筒按 `SDK >= 37` 分支，
 * 因此版本号必须在运行时读取，不能写死。
 */
data class DeviceInfo(
    val model: String,
    val brand: String,
    val androidRelease: String,
    val sdkInt: Int,
    val romVersion: String,
    val buildId: String,
    val abi: String,
    val fingerprint: String
) {

    val sdkSupportedForCharging: Boolean get() = sdkInt >= 34

    val sdkSupportedForFlashlight: Boolean get() = sdkInt >= 37

    companion object {

        fun read(): DeviceInfo = DeviceInfo(
            model = Build.MODEL ?: "unknown",
            brand = Build.MANUFACTURER ?: "unknown",
            androidRelease = Build.VERSION.RELEASE ?: "?",
            sdkInt = Build.VERSION.SDK_INT,
            romVersion = readSystemProperty("ro.build.version.oplusrom")
                ?: readSystemProperty("ro.oplus.version")
                ?: "unknown",
            buildId = readSystemProperty("ro.build.display.id") ?: Build.DISPLAY ?: "unknown",
            abi = Build.SUPPORTED_ABIS.firstOrNull() ?: "unknown",
            fingerprint = Build.FINGERPRINT ?: "unknown"
        )

        /**
         * 读取 ro.* 属性。SystemProperties 是隐藏 API，走反射并吞掉一切异常，
         * 读不到时返回 null 由调用方兜底。
         */
        private fun readSystemProperty(key: String): String? = runCatching {
            val clazz = Class.forName("android.os.SystemProperties")
            val get = clazz.getMethod("get", String::class.java)
            (get.invoke(null, key) as? String)?.takeIf { it.isNotBlank() }
        }.getOrNull()
    }
}
