package com.artk.tool.update

import com.artk.tool.BuildConfig
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class ReleaseInfo(
    val source: String,
    val tag: String,
    val notes: String,
    val pageUrl: String,
    val apkUrl: String?
) {
    val version: String get() = tag.removePrefix("v").trim()
}

/**
 * 双源更新检查：GitHub Releases + Gitee Releases。
 *
 * 两个平台互为备份 —— Gitee 在国内访问稳定，GitHub 用于国际线路与 CI。
 * 只做只读 GET，不携带任何凭据。
 */
object UpdateChecker {

    const val GITHUB_REPO = "https://github.com/Artk017/Android-Artk-tool"
    const val GITEE_REPO = "https://gitee.com/artk01337/android-artk-tool"

    private const val GITHUB_LATEST =
        "https://api.github.com/repos/Artk017/Android-Artk-tool/releases/latest"
    private const val GITEE_LATEST =
        "https://gitee.com/api/v5/repos/artk01337/android-artk-tool/releases/latest"

    /** 同步方法，调用方需放在后台线程。失败源会被静默跳过。 */
    fun fetchAll(): List<ReleaseInfo> = listOfNotNull(
        fetch(GITHUB_LATEST, "GitHub"),
        fetch(GITEE_LATEST, "Gitee")
    )

    /**
     * 选一个源作为唯一展示源：优先 Gitee（国内下载稳定），否则退回第一个带 APK 的源。
     * 避免 GitHub / Gitee 两份日志重复显示。
     */
    fun preferred(releases: List<ReleaseInfo>): ReleaseInfo? =
        releases.firstOrNull { it.source == "Gitee" && it.apkUrl != null }
            ?: releases.firstOrNull { it.apkUrl != null }
            ?: releases.firstOrNull()

    /** 所有可用的 APK 下载地址，按「Gitee 优先、GitHub 兜底」排序，供下载失败时自动切换 */
    fun apkUrls(releases: List<ReleaseInfo>): List<String> =
        releases.mapNotNull { it.apkUrl }
            .distinct()
            .sortedBy { if (it.contains("gitee.com", ignoreCase = true)) 0 else 1 }

    /** 返回 a 相对 b 的结果：正数表示 a 更新。 */
    fun compareVersion(a: String, b: String): Int {
        val left = a.removePrefix("v").split(".", "-")
        val right = b.removePrefix("v").split(".", "-")
        val size = maxOf(left.size, right.size)
        for (i in 0 until size) {
            val l = left.getOrNull(i)?.toIntOrNull() ?: 0
            val r = right.getOrNull(i)?.toIntOrNull() ?: 0
            if (l != r) return l - r
        }
        return 0
    }

    private fun fetch(url: String, source: String): ReleaseInfo? {
        val body = httpGet(url) ?: return null
        return runCatching {
            val json = JSONObject(body)
            val tag = json.optString("tag_name").ifBlank { return null }
            val notes = json.optString("body").ifBlank { "（无更新说明）" }
            val page = when (source) {
                "GitHub" -> json.optString("html_url").ifBlank { "$GITHUB_REPO/releases/tag/$tag" }
                else -> "$GITEE_REPO/releases/tag/$tag"
            }
            val apk = json.optJSONArray("assets")?.let { assets ->
                (0 until assets.length())
                    .map { assets.getJSONObject(it) }
                    .firstOrNull { it.optString("name").endsWith(".apk", ignoreCase = true) }
                    ?.optString("browser_download_url")
                    ?.takeIf { it.isNotBlank() }
            }
            ReleaseInfo(source, tag, notes, page, apk)
        }.getOrNull()
    }

    private fun httpGet(url: String): String? {
        var connection: HttpURLConnection? = null
        return try {
            connection = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 8_000
                readTimeout = 12_000
                instanceFollowRedirects = true
                setRequestProperty("Accept", "application/vnd.github+json, application/json")
                setRequestProperty("User-Agent", "ArtkTool/${BuildConfig.VERSION_NAME}")
            }
            if (connection.responseCode !in 200..299) {
                null
            } else {
                connection.inputStream.bufferedReader().use { it.readText() }
            }
        } catch (t: Throwable) {
            null
        } finally {
            connection?.disconnect()
        }
    }
}
