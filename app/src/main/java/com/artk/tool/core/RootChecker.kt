package com.artk.tool.core

import android.content.Context
import android.content.pm.PackageManager
import java.io.File
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException

/**
 * Root 环境检测。
 *
 * 设计原则（硬约束）：
 *  1. **应用绝不自行提权**。启动、进页面、点开关都不会触发 `su`；
 *  2. [detectEnvironment] 只做只读探测（文件存在 + 包名存在），不执行任何命令；
 *  3. 只有用户在界面上**明确点击「检测 root 授权」**时，才会调用 [requestVerify] 发起一次 `su`，
 *     此时由系统 / KernelSU / Magisk 弹出授权框，是否给由用户决定。
 */
object RootChecker {

    enum class Env(val label: String) {
        KERNELSU("KernelSU"),
        MAGISK("Magisk"),
        APATCH("APatch"),
        SUPERSU("SuperSU"),
        UNKNOWN("未知 root"),
        NONE("未检测到")
    }

    private val SU_PATHS = arrayOf(
        "/system/bin/su",
        "/system/xbin/su",
        "/sbin/su",
        "/su/bin/su",
        "/data/adb/ksu/bin/su",
        "/debug_ramdisk/su",
        "/system/sbin/su"
    )

    /** 环境探测调用频繁，只在结果变化时记一条，避免日志刷屏。 */
    private var lastLoggedEnv: Env? = null

    private val MANAGER_PACKAGES = linkedMapOf(
        "me.weishu.kernelsu" to Env.KERNELSU,
        "com.rifsxd.ksunext" to Env.KERNELSU,
        "com.topjohnwu.magisk" to Env.MAGISK,
        "io.github.huskydg.magisk" to Env.MAGISK,
        "me.bmax.apatch" to Env.APATCH,
        "eu.chainfire.supersu" to Env.SUPERSU
    )

    /** 只读探测：不执行 su，不会弹任何授权框。 */
    fun detectEnvironment(context: Context): Env {
        val manager = MANAGER_PACKAGES.entries.firstOrNull { (pkg, _) -> isPackageInstalled(context, pkg) }
        if (manager != null) {
            logEnv(manager.value)
            return manager.value
        }
        val suExists = SU_PATHS.any { runCatching { File(it).exists() }.getOrDefault(false) }
        val result = if (suExists) Env.UNKNOWN else Env.NONE
        logEnv(result)
        return result
    }

    private fun logEnv(env: Env) {
        if (lastLoggedEnv == env) return
        lastLoggedEnv = env
        AppLog.d(AppLog.Category.ROOT, "RootChecker", "只读环境探测: ${env.label}")
    }

    /**
     * 用户主动点击后才调用：发起一次 `su -c id`。
     * 返回 true 表示拿到 uid=0；超时或异常都按失败处理，不会阻塞界面。
     */
    fun requestVerify(): Boolean {
        val executor = Executors.newSingleThreadExecutor()
        val future = executor.submit<Boolean> {
            runCatching {
                val process = ProcessBuilder("su", "-c", "id")
                    .redirectErrorStream(true)
                    .start()
                val output = process.inputStream.bufferedReader().use { it.readText() }
                process.waitFor(3, TimeUnit.SECONDS)
                output.contains("uid=0")
            }.getOrDefault(false)
        }
        val granted = try {
            future.get(8, TimeUnit.SECONDS)
        } catch (timeout: TimeoutException) {
            future.cancel(true)
            false
        } catch (t: Throwable) {
            false
        } finally {
            executor.shutdownNow()
        }
        AppLog.i(
            AppLog.Category.ROOT, "RootChecker",
            "su -c id 验证: ${if (granted) "uid=0 授权成功" else "失败或未授权"}"
        )
        return granted
    }

    private fun isPackageInstalled(context: Context, packageName: String): Boolean = try {
        context.packageManager.getPackageInfo(packageName, 0)
        true
    } catch (notFound: PackageManager.NameNotFoundException) {
        false
    } catch (t: Throwable) {
        false
    }
}
