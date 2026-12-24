package com.artk.tool.core

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import com.artk.tool.BuildConfig
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 静默检测 + 报告导出。
 *
 * ## 静默检测原理
 * 探测只能在宿主进程内做（反射宿主的 ClassLoader）。旧实现用 `am force-stop` +
 * `am start -n` 逐个强行拉起应用，会抢前台、打断用户、耗时 75 秒以上，还可能触发
 * BAL / 旋转副作用——问题很大。
 *
 * 新实现零干扰：探测代码本来就由 LSPosed 注入到每个作用域进程，且在
 * Application.onCreate 时注册了 [HookPrefs.ACTION_REQUEST_PROBE] 接收器。
 * 这里只需：
 *  1. 用 root `ps -A` 查出**当前正在运行**的目标进程；
 *  2. 给它们发一条广播，让各进程**在自己内部**做纯反射探测并回传结果；
 *  3. 没运行的应用跳过（用户下次打开时会自动探测并落盘）。
 * 全程不杀进程、不启动 Activity、不抢前台，用户无感知，几秒完成。
 *
 * ## 报告
 * 生成一份带设备/版本/时间上下文的纯文本，写进剪贴板，用户直接粘贴给开发者即可定位：
 * 是哪个包、哪个版本、哪一项功能、卡在哪个类名上。
 */
object ProbeRunner {

    /**
     * 需要逐个拉起的普通应用。
     *
     * 不写死列表：直接取功能清单里出现过的所有作用域包，排除 SystemUI / system_server
     * （常驻进程，分别用 killall 与开机探测处理），避免以后新增作用域时漏掉。
     */
    private val LAUNCH_SCOPES: List<ScopeProcess>
        get() = FeatureCatalog.allFeatures
            .map { it.scope }
            .distinct()
            .filter { it != ScopeProcess.SYSTEM_UI && it != ScopeProcess.SYSTEM_SERVER }

    /**
     * 执行一键检测。
     *
     * @param onProgress 进度回调（主线程不保证，调用方自行切线程）
     * @param onDone 全部下发完成（不代表结果已全部回传，UI 仍需轮询刷新）
     */
    const val ACTION_DETECT_FINISHED = "com.artk.tool.action.DETECT_FINISHED"
    const val ACTION_DETECT_FAILED = "com.artk.tool.action.DETECT_FAILED"
    /** 检测进度广播（done/total/label），UI 据此显示实时进度。 */
    const val ACTION_PROBE_PROGRESS = "com.artk.tool.action.PROBE_PROGRESS"
    const val EXTRA_DONE = "done"
    const val EXTRA_TOTAL = "total"
    const val EXTRA_LABEL = "label"
    const val EXTRA_ERROR = "error"
    private const val KEY_LAST_TEST_FAILURE = "probe_last_test_failure"

    fun lastTestFailure(context: Context): String? = FeatureProbe.prefs(context.applicationContext)
        .getString(KEY_LAST_TEST_FAILURE, null)?.takeIf { it.isNotBlank() }

    private fun saveTestFailure(context: Context, detail: String) {
        FeatureProbe.prefs(context.applicationContext).edit().putString(KEY_LAST_TEST_FAILURE, detail).apply()
        log(detail)
    }

    /** 静态结果已落盘，UI 可立即刷新（不必等运行时探测的 6 秒）。 */
    const val ACTION_STATIC_DONE = "com.artk.tool.action.STATIC_DONE"

    /**
     * 静默检测：静态 dex 分析为主（覆盖所有包、零干扰），运行时探测为辅。
     *
     * 流程：
     *  1. 用 root 对每个作用域包跑 `unzip -p <apk> 'classes*.dex' | strings`，
     *     一次拿到全部类名/方法名/字符串，按 [StaticProbe] 锚点判定所有功能；
     *  2. 静态结果直接落盘（不覆盖已有运行时 OK 结果）；
     *  3. 对正在运行的进程额外发广播做运行时探测（拿更精确的方法签名结果）。
     *
     * 全程不 force-stop、不 am start、不抢前台，用户无感知。
     */
    fun detectAll(
        context: Context,
        onProgress: (done: Int, total: Int, label: String) -> Unit,
        onDone: () -> Unit
    ) {
        Thread {
            try {
            val pkgs = StaticProbe.packagesToScan().toList().sorted()
            val total = pkgs.size + 1 // +1 = 广播补充阶段
            var done = 0

            // ---- 阶段 1：静态 dex 扫描 ----
            val texts = mutableMapOf<String, String>()
            for (pkg in pkgs) {
                onProgress(done, total, pkg.substringAfterLast('.'))
                val apk = packageApkPath(pkg)
                if (apk != null) {
                    // 一次 strings 拿到该包所有 dex 的明文（类名/方法名/字符串）
                    val text = RootShell.exec(
                        "unzip -p '$apk' 'classes*.dex' 2>/dev/null | strings",
                        timeoutSeconds = 90
                    ).orEmpty()
                    texts[pkg] = text
                    log("静态扫描 $pkg: ${text.length} 字节")
                } else {
                    log("静态扫描 $pkg: APK 路径未找到")
                }
                done++
                onProgress(done, total, pkg.substringAfterLast('.'))
            }

            // 静态结果落盘（保留运行时 OK、粘性 OK 由 FeatureProbe.save 处理）
            val staticResults = StaticProbe.probe(texts)
            saveStaticResults(context, staticResults, pkgs)
            // 立即通知 UI 刷新静态结果（不让用户等运行时探测的 6 秒）
            runCatching {
                context.sendBroadcast(Intent(ACTION_STATIC_DONE).setPackage(context.packageName))
            }

            // ---- 阶段 2：给运行中的进程发广播，补充精确探测 ----
            onProgress(done, total, "补充探测")
            val running = runningPackages()
            for (pkg in pkgs) {
                if (!running.contains(pkg)) continue
                val intent = Intent(HookPrefs.ACTION_REQUEST_PROBE)
                    .setPackage(pkg)
                    .putExtra(HookPrefs.EXTRA_HOST_PACKAGE, pkg)
                    .putExtra("token", HookPrefs.HOST_START_TOKEN)
                runCatching { context.sendBroadcast(intent) }
                    .onFailure { log("广播 $pkg 失败: ${it.message}") }
            }
            log("广播补充：${pkgs.filter { running.contains(it) }}")
            done++
            onProgress(done, total, "补充探测")

            onDone()

            // 运行时探测是异步补充（下次打开应用时结果会自然落盘），
            // 不在这里空等 6 秒——静态结果已是主体，秒级收尾。
            ProbeNotifier.notifyFromPrefs(context)
            runCatching {
                context.sendBroadcast(Intent(ACTION_DETECT_FINISHED).setPackage(context.packageName))
            }
            } catch (error: Throwable) {
                val detail = "批量 Hook 扫描异常\n${error.javaClass.name}: ${error.message.orEmpty()}\n${error.stackTraceToString().take(6000)}"
                saveTestFailure(context, detail)
                runCatching {
                    context.sendBroadcast(Intent(ACTION_DETECT_FAILED).setPackage(context.packageName)
                        .putExtra(EXTRA_ERROR, detail))
                }
            }
        }.apply { isDaemon = true }.start()
    }

    /** 单项静态 Hook 点测试；无静态锚点的功能改为请求对应宿主进程运行时探测。 */
    fun testFeature(context: Context, feature: Feature, onDone: (String) -> Unit = {}) {
        Thread {
            try {
            val pkg = feature.scope.packageName
            val apk = packageApkPath(pkg)
            if (apk == null) {
                onDone("找不到目标 APK：$pkg")
                return@Thread
            }
            val text = RootShell.exec("unzip -p '$apk' 'classes*.dex' 2>/dev/null | strings", timeoutSeconds = 90).orEmpty()
            val result = StaticProbe.probeFeature(feature.id, text)
            if (result != null) {
                val status = if (result.ok) FeatureProbe.Status.OK else FeatureProbe.Status.MISS
                val previous = FeatureProbe.loadByPackage(context.applicationContext)[pkg].orEmpty()
                    .filterNot { it.featureId == feature.id }.map { it.encode() }
                FeatureProbe.save(context.applicationContext, pkg,
                    previous + "${feature.id}|${status.name}|静态: ${result.hit}", System.currentTimeMillis())
                onDone("${feature.title}：${status.label} · ${result.hit}")
            } else {
                val intent = Intent(HookPrefs.ACTION_REQUEST_PROBE).setPackage(pkg)
                    .putExtra(HookPrefs.EXTRA_HOST_PACKAGE, pkg).putExtra("token", HookPrefs.HOST_START_TOKEN)
                val sent = runCatching { context.sendBroadcast(intent); true }.getOrDefault(false)
                onDone(if (sent) "已向 $pkg 请求运行时探测；打开宿主应用后查看结果" else "运行时探测请求失败：$pkg")
            }
            } catch (error: Throwable) {
                val detail = "功能测试异常 · ${feature.title} · ${feature.scope.packageName}\n${error.javaClass.name}: ${error.message.orEmpty()}\n${error.stackTraceToString().take(6000)}"
                saveTestFailure(context, detail)
                onDone("测试异常，已保存崩溃信息：${error.javaClass.simpleName}: ${error.message.orEmpty()}")
            }
        }.apply { isDaemon = true }.start()
    }

    /** 用 pm path 取包的 APK 路径。 */
    private fun packageApkPath(pkg: String): String? = runCatching {
        RootShell.exec("pm path $pkg", timeoutSeconds = 6)
            ?.lineSequence()?.firstOrNull { it.startsWith("package:") }
            ?.removePrefix("package:")?.trim()
    }.getOrNull()

    /**
     * 把静态结果按包分组写入 prefs。
     * 只写「新增」结果：已有运行时 OK 的功能不覆盖（运行时更精确）。
     */
    private fun saveStaticResults(
        context: Context,
        results: List<StaticProbe.StaticResult>,
        pkgs: List<String>
    ) {
        val existing = FeatureProbe.loadAll(context)
        for (pkg in pkgs) {
            val lines = results.filter { r ->
                FeatureCatalog.allFeatures.firstOrNull { it.id == r.featureId }?.scope?.packageName == pkg
            }.map { r ->
                val status = if (r.ok) FeatureProbe.Status.OK.name else FeatureProbe.Status.MISS.name
                val detail = if (r.ok) "静态: ${r.hit}" else "静态: ${r.hit}"
                "${r.featureId}|$status|$detail"
            }
            if (lines.isEmpty()) continue
            // 静态结果作为基线；已有运行时 OK 的保留（不覆盖成静态）
            val merged = lines.map { line ->
                val id = line.substringBefore('|')
                val prev = existing[id]
                if (prev?.status == FeatureProbe.Status.OK && !prev.detail.startsWith("静态:")) {
                    prev.encode()
                } else line
            }
            FeatureProbe.save(context, pkg, merged, System.currentTimeMillis())
        }
    }

    /** 用 root 查当前运行的进程包名集合（ps -A 的输出按包名匹配）。 */
    private fun runningPackages(): Set<String> {
        val out = RootShell.exec("ps -A -o CMD", timeoutSeconds = 6) ?: return emptySet()
        return out.lineSequence()
            .map { it.trim().substringBefore(' ') }
            .filter { it.contains('.') }
            .toSet()
    }

    private fun log(msg: String) {
        android.util.Log.i("ArtkTool", msg)
    }

    /**
     * 拉起安装器进程。
     *
     * 安装器的 VIEW 入口只注册了 `content` scheme，`file://` 会落到系统「打开方式」
     * 选择器上，所以必须用本模块 FileProvider 提供一个带读权限的 content URI。
     * 负载是 assets 里那个无代码无权限的空壳 APK，只为触发进程存活足够长的探测窗口。
     */
    private fun triggerInstaller(context: Context): Boolean {
        return try {
            val apk = java.io.File(context.cacheDir, "probe_trigger.apk")
            context.assets.open("probe_trigger.apk").use { input ->
                apk.outputStream().use { out -> input.copyTo(out) }
            }
            val uri = androidx.core.content.FileProvider.getUriForFile(
                context, "${context.packageName}.probe", apk
            )
            log("触发安装器 uri=$uri")
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (t: Throwable) {
            log("触发安装器失败: ${t.javaClass.simpleName}: ${t.message}")
            false
        }
    }

    /** 清掉触发用临时文件，不在任何目录留垃圾。 */
    private fun cleanupTrigger(context: Context) {
        runCatching { java.io.File(context.cacheDir, "probe_trigger.apk").delete() }
    }

    /** 该作用域是否需要手动触发（没有桌面入口，如安装器）。 */
    fun needsManualTrigger(context: Context, scope: ScopeProcess): Boolean = runCatching {
        context.packageManager.getLaunchIntentForPackage(scope.packageName) == null
    }.getOrDefault(false)

    /**
     * 生成诊断报告文本。
     *
     * 结构按「设备上下文 → 逐分类 → 逐功能」排列，便于开发者一眼看出
     * "某应用某版本上某项功能因为找不到某个类而不可用"。
     */
    fun buildReport(context: Context): String {
        val sb = StringBuilder()
        val device = DeviceInfo.read()
        val results = FeatureProbe.loadAll(context)
        val probeAt = FeatureProbe.lastProbeTime(context)
        val fmt = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())

        sb.appendLine("=== Artk Tool 功能检测报告 ===")
        sb.appendLine("模块版本: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
        sb.appendLine("设备: ${device.brand} ${device.model}")
        sb.appendLine("系统: Android ${device.androidRelease} (SDK ${device.sdkInt})")
        sb.appendLine("ROM: ${device.romVersion}")
        sb.appendLine("ABI: ${device.abi}")
        sb.appendLine("探测时间: " + if (probeAt > 0) fmt.format(Date(probeAt)) else "未检测")
        sb.appendLine("报告生成: ${fmt.format(Date())}")
        sb.appendLine()

        for (section in FeatureCatalog.sections) {
            val features = section.features.filter { it.implemented }
            if (features.isEmpty()) continue
            val pkg = section.targetPackage ?: features.first().scope.packageName
            // 注意用 ${...}：写成 "$section.title" 会被解析为 "${section}.title"，
            // 输出整段 data class toString
            sb.appendLine("[${section.title}]  $pkg  ${versionOf(context, pkg)}")
            for (f in features) {
                val r = results[f.id]
                val status = when (r?.status) {
                    FeatureProbe.Status.OK -> "可用"
                    FeatureProbe.Status.MISS -> "不可用"
                    FeatureProbe.Status.SKIPPED -> "已停用"
                    FeatureProbe.Status.IN_APP -> "无需注入"
                    null -> "未检测"
                }
                sb.append("  - ${f.title}: $status")
                if (r != null && r.detail.isNotBlank()) sb.append("  (${r.detail})")
                sb.appendLine()
            }
            sb.appendLine()
        }

        // 已停用项单独列出：这些 implemented=false，不会出现在上面的分组里，
        // 但开发者需要知道"不是没探测到，而是主动停用了"
        val disabled = FeatureCatalog.allFeatures.filter {
            it.feasibility == Feasibility.NOT_APPLICABLE
        }
        if (disabled.isNotEmpty()) {
            sb.appendLine("--- 已停用 ---")
            for (f in disabled) {
                sb.appendLine("  - ${f.title}: ${f.summary}")
            }
            sb.appendLine()
        }

        // 汇总，方便快速扫一眼
        val ok = results.values.count { it.status == FeatureProbe.Status.OK }
        val miss = results.values.count { it.status == FeatureProbe.Status.MISS }
        sb.appendLine("--- 汇总 ---")
        sb.appendLine("可用 $ok / 不可用 $miss / 共 ${results.size} 项已探测")
        if (miss > 0) {
            sb.appendLine("不可用项: " + results.values
                .filter { it.status == FeatureProbe.Status.MISS }
                .joinToString(", ") { it.featureId })
        }
        sb.appendLine()

        // 自动旋转追踪：用于定位「跑完检测后自动旋转被打开」的问题
        sb.append(RotationTracker.report())
        return sb.toString()
    }

    private fun versionOf(context: Context, pkg: String): String = runCatching {
        val info = context.packageManager.getPackageInfo(pkg, 0)
        "v${info.versionName ?: "?"}"
    }.getOrDefault("未安装")

    /**
     * 把报告写入剪贴板，并同时导出到手机公共目录，方便直接发文件给开发者。
     *
     * 文件固定写到 `artk_tool_tmp`（项目约定的唯一临时目录），不污染其它位置。
     * app 本身没有任何存储权限，公共目录只能借 root 写：把文本 base64 后
     * 通过 root shell 解码落盘，避免中文与特殊字符的转义问题。
     *
     * @return (剪贴板是否成功, 导出文件绝对路径或 null)
     */
    fun copyReport(context: Context): Pair<Boolean, String?> {
        val text = runCatching { buildReport(context) }.getOrNull() ?: return false to null
        val clipOk = runCatching {
            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            cm.setPrimaryClip(ClipData.newPlainText("Artk Tool 检测报告", text))
            true
        }.getOrDefault(false)

        val filePath = exportByRoot(context, text) ?: exportToPrivate(context, text)

        return clipOk to filePath
    }

    /** 借 root 写到公共目录；无 root 或失败返回 null。 */
    private fun exportByRoot(context: Context, text: String): String? {
        if (!RunGate.isRootGranted(context)) return null
        return runCatching {
            val b64 = android.util.Base64.encodeToString(
                text.toByteArray(Charsets.UTF_8), android.util.Base64.NO_WRAP
            )
            val target = "$EXPORT_DIR/probe_report.txt"
            // 单行命令内完成：建目录 → 解码落盘 → 放开读权限
            val cmd = "mkdir -p $EXPORT_DIR && printf '%s' '$b64' | base64 -d > $target && chmod 644 $target"
            val out = RootShell.exec(cmd, timeoutSeconds = 10)
            // 校验真的写成功（长度 > 0）
            val size = RootShell.exec("stat -c %s $target 2>/dev/null", timeoutSeconds = 4)
                ?.trim()?.toLongOrNull() ?: 0L
            if (size > 0) target else null
        }.getOrNull()
    }

    /** 无 root 时退回 app 私有外部目录（无需权限，路径较深但可用）。 */
    private fun exportToPrivate(context: Context, text: String): String? = runCatching {
        val dir = context.getExternalFilesDir(null) ?: return null
        val f = java.io.File(dir, "probe_report.txt")
        f.writeText(text)
        f.absolutePath
    }.getOrNull()

    /** 检测报告的固定导出目录（与项目其它临时文件保持一致）。 */
    private const val EXPORT_DIR = "/storage/emulated/0/artk_tool_tmp"

    /** 是否具备 root（批量杀进程需要）。 */
    fun canDetect(context: Context): Boolean = RunGate.isRootGranted(context)

    /** 打开本模块通知/无操作占位，保持 API 对称（预留：未来可直接分享到 IM）。 */
    fun shareIntent(context: Context): Intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, buildReport(context))
    }

    /** 供 UI 展示的简短环境串。 */
    fun envSummary(): String {
        val d = DeviceInfo.read()
        return "${d.brand} ${d.model} · Android ${d.androidRelease} (SDK ${Build.VERSION.SDK_INT})"
    }
}
