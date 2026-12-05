package com.artk.tool.core

import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 以 root 身份执行只读命令。
 *
 * 只在**已获得授权之后**使用（例如读取 LSPosed 配置）；启动时不会主动调用。
 */
object RootShell {

    /** 执行命令并返回 stdout；失败或超时返回 null。 */
    fun exec(command: String, timeoutSeconds: Long = 6): String? = try {
        val process = ProcessBuilder("su", "-c", command).redirectErrorStream(true).start()
        val output = process.inputStream.bufferedReader().use { it.readText() }
        process.waitFor(timeoutSeconds, TimeUnit.SECONDS)
        if (process.exitValue() == 0) output else null
    } catch (t: Throwable) {
        null
    }

    /**
     * 把 root 侧的文件以二进制方式复制到应用私有目录。
     * 走 `cat` + stdout，落盘文件属主是应用自己，后续 SQLite 只读打开不会踩权限。
     */
    fun copyToPrivate(remotePath: String, target: File, timeoutSeconds: Long = 8): Boolean {
        return try {
            if (target.exists()) target.delete()
            val process = ProcessBuilder("su", "-c", "cat '$remotePath'")
                .redirectErrorStream(false)
                .start()
            process.inputStream.use { input ->
                target.outputStream().use { output -> input.copyTo(output) }
            }
            val finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS)
            if (!finished) process.destroyForcibly()
            val ok = target.length() > 0
            if (!ok) target.delete()
            ok
        } catch (t: Throwable) {
            runCatching { target.delete() }
            false
        }
    }
}
