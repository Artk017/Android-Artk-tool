package com.artk.tool.core

import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 以 root 身份执行命令（仅在用户已主动授权 root 后使用）。
 *
 * 启动时不会主动调用；所有 su 命令都只由用户点击触发。
 */
object RootShell {

    /** 执行命令并返回 stdout；失败或超时返回 null。 */
    fun exec(command: String, timeoutSeconds: Long = 6): String? {
        AppLog.d("RootShell", "exec: su -c $command")
        return try {
            val process = ProcessBuilder("su", "-c", command)
                .redirectErrorStream(true)
                .start()
            val output = process.inputStream.bufferedReader().use { it.readText() }
            val finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS)
            if (!finished) {
                process.destroyForcibly()
                AppLog.w("RootShell", "exec 超时: $command")
                return null
            }
            val code = process.exitValue()
            val preview = output.take(200).replace('\n', ' ')
            if (code == 0) {
                AppLog.d("RootShell", "exec 成功($code): $preview")
                output
            } else {
                AppLog.e("RootShell", "exec 失败(code=$code): $preview")
                null
            }
        } catch (t: Throwable) {
            AppLog.e("RootShell", "exec 异常: ${t.javaClass.simpleName}: ${t.message}")
            null
        }
    }

    /**
     * 把 root 侧的文件以二进制方式复制到应用私有目录。
     * 走 `cat` + stdout，落盘文件属主是应用自己，后续 SQLite 只读打开不会踩权限。
     */
    fun copyToPrivate(remotePath: String, target: File, timeoutSeconds: Long = 12): Boolean {
        AppLog.d("RootShell", "copyToPrivate: $remotePath -> ${target.name}")
        return try {
            if (target.exists() && !target.delete()) {
                AppLog.w("RootShell", "删除旧副本失败: ${target.name}")
            }
            val process = ProcessBuilder("su", "-c", "cat '$remotePath'")
                .redirectErrorStream(false)
                .start()

            // stderr 单独消费，避免缓冲区满导致 cat 阻塞
            val stderr = StringBuilder()
            val errThread = Thread {
                try {
                    process.errorStream.bufferedReader().use { reader ->
                        var line: String?
                        while (reader.readLine().also { line = it } != null) {
                            if (stderr.length < 300) stderr.append(line).append('\n')
                        }
                    }
                } catch (_: Throwable) {
                }
            }
            errThread.isDaemon = true
            errThread.start()

            process.inputStream.use { input ->
                target.outputStream().use { output -> input.copyTo(output) }
            }
            errThread.join(1000)

            val finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS)
            if (!finished) {
                process.destroyForcibly()
                AppLog.e("RootShell", "copy 超时: $remotePath")
                target.delete()
                return false
            }
            val code = process.exitValue()
            val size = target.length()
            val errText = stderr.toString().trim().take(200)
            if (code == 0 && size > 0) {
                AppLog.d("RootShell", "copy 成功: ${target.name} ($size bytes)")
                true
            } else {
                AppLog.e(
                    "RootShell",
                    "copy 失败: ${target.name} code=$code size=$size stderr=${errText.ifEmpty { "(空)" }}"
                )
                target.delete()
                false
            }
        } catch (t: Throwable) {
            AppLog.e("RootShell", "copy 异常: ${t.javaClass.simpleName}: ${t.message}")
            runCatching { target.delete() }
            false
        }
    }
}
