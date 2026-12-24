package com.artk.tool.core

import android.util.Log
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 以 root 身份执行命令（仅在用户已主动授权 root 后使用）。
 *
 * 启动时不会主动调用；所有 su 命令都只由用户点击触发。
 */
object RootShell {

    /** 执行命令并返回 stdout；失败或超时返回 null。只记录失败，成功不打日志。 */
    /**
     * 一次 su 调用批量复制多个 root 文件到应用私有目录。
     *
     * 相比逐个调用 [copyToPrivate]（每个文件都要 fork 一次 su，约 100~250ms），
     * 这里只启动一个 su 进程，用 shell 重定向直接落盘，耗时从秒级降到百毫秒级。
     * 另外 WAL/SHM 在 LSPosed 里可能不存在（checkpoint 完成），这类"空文件"会被删除，
     * 避免 SQLite 打开空 WAL 报 malformed。
     *
     * @param pairs 源路径 → 目标文件；第一个必须是主库，必须存在且非空
     * @return 主库是否复制成功
     */
    fun copyToPrivateBatch(pairs: List<Pair<String, File>>, timeoutSeconds: Long = 10): Boolean {
        if (pairs.isEmpty()) return false
        val primary = pairs.first().second
        val script = buildString {
            pairs.forEachIndexed { index, (remote, target) ->
                if (index > 0) append("; ")
                append("cat '").append(remote).append("' > '").append(target.absolutePath).append("' 2>/dev/null")
            }
            append("; chmod 644 ")
            pairs.forEach { append("'").append(it.second.absolutePath).append("' ") }
        }
        val result = exec(script, timeoutSeconds) ?: run {
            runCatching { primary.delete() }
            Log.w("RootShell", "批量复制失败: ${pairs.first().first}")
            return false
        }
        // exec 成功（code=0）不代表主库有内容：源不存在时 cat 会写空文件
        if (!primary.exists() || primary.length() == 0L) {
            runCatching { primary.delete() }
            return false
        }
        // 空的 WAL/SHM 删掉，交给 SQLite 按主库自身状态打开
        pairs.drop(1).forEach { (_, target) ->
            if (!target.exists() || target.length() == 0L) runCatching { target.delete() }
        }
        return true
    }

    /**
     * 后台执行长脚本，不阻塞调用线程、不读 stdout。
     *
     * 用于「一键检测」这类需要 60 秒以上、且 App 可能被切到后台的流程：
     * 脚本交给独立 su 进程跑，不依赖 App 进程是否存活/被冻结；
     * 结束后把 EXIT_CODE 写到 [markerFile]，调用方轮询该文件判断完成。
     *
     * 输出重定向到 /dev/null，避免子进程继承 stdout 导致管道不关闭。
     */
    fun execLongBackground(command: String, markerFile: File): Boolean = runCatching {
        markerFile.delete()
        val script = "($command); echo \$? > '${markerFile.absolutePath}'"
        ProcessBuilder("su", "-c", "nohup sh -c '$script' >/dev/null 2>&1 &")
            .redirectErrorStream(true)
            .start()
            .destroy()
        true
    }.getOrDefault(false)

    fun exec(command: String, timeoutSeconds: Long = 6, mountMaster: Boolean = false): String? {
        return try {
            val process = if (mountMaster) {
                ProcessBuilder("su", "-M", "-c", command)
            } else {
                ProcessBuilder("su", "-c", command)
            }
                .redirectErrorStream(true)
                .start()

            // ⚠️ 必须先 waitFor 再读 stdout：
            // 原来的写法 `inputStream.readText()` 会阻塞到流关闭，如果 su 派生的子进程
            // （如 am start 拉起的应用）继承了 stdout，readText 会一直卡住，
            // timeoutSeconds 完全失效——表现就是「检测卡在某一步，回到 App 才好」。
            // 这里把输出读取放到独立线程，主线程严格按 timeout 等待。
            val output = StringBuilder()
            val reader = Thread {
                try {
                    process.inputStream.bufferedReader().use { it.readText() }.let {
                        synchronized(output) { output.append(it) }
                    }
                } catch (_: Throwable) {
                }
            }.apply { isDaemon = true }
            reader.start()

            val finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS)
            if (!finished) {
                process.destroyForcibly()
                Log.w("RootShell", "exec 超时: $command")
                return null
            }
            reader.join(500)
            val code = process.exitValue()
            val text = synchronized(output) { output.toString() }
            if (code == 0) {
                text
            } else {
                Log.e("RootShell", "exec 失败(code=$code): ${text.take(200).replace('\n', ' ')}")
                null
            }
        } catch (t: Throwable) {
            Log.e("RootShell", "exec 异常: ${t.javaClass.simpleName}: ${t.message}")
            null
        }
    }

    /**
     * 把 root 侧的文件以二进制方式复制到应用私有目录。
     * 走 `cat` + stdout，落盘文件属主是应用自己，后续 SQLite 只读打开不会踩权限。
     * 只记录失败，成功不打日志。
     */
    fun copyToPrivate(remotePath: String, target: File, timeoutSeconds: Long = 12): Boolean {
        return try {
            if (target.exists() && !target.delete()) {
                Log.w("RootShell", "删除旧副本失败: ${target.name}")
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
                Log.e("RootShell", "copy 超时: $remotePath")
                target.delete()
                return false
            }
            val code = process.exitValue()
            val size = target.length()
            val errText = stderr.toString().trim().take(200)
            if (code == 0 && size > 0) {
                true
            } else {
                Log.e(
                    "RootShell",
                    "copy 失败: ${target.name} code=$code size=$size stderr=${errText.ifEmpty { "(空)" }}"
                )
                target.delete()
                false
            }
        } catch (t: Throwable) {
            Log.e("RootShell", "copy 异常: ${t.javaClass.simpleName}: ${t.message}")
            runCatching { target.delete() }
            false
        }
    }
}
