package com.artk.tool.ui.coui

import android.content.Context
import android.graphics.drawable.BitmapDrawable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.artk.tool.core.FeatureCatalog
import java.util.concurrent.ConcurrentHashMap

/**
 * 应用安装状态与真实图标的**进程级缓存**。
 *
 * 此前 `SoftwareGroupScreen` / `CategoryScreen` 在组合阶段同步调用
 * `PackageManager.getApplicationIcon()` 并把 Drawable 转 Bitmap，页面切换动画的
 * 首帧正好在组合里被图标解码阻塞，第一次进入「软件相关」明显掉帧（之后因系统
 * 缓存/JIT 预热而不明显）。这里把重活移到 [Dispatchers.IO]，组合只读缓存 Map，
 * 图标解码完成后再做一次轻量重组并写入缓存，后续进入零 IO。
 */
data class AppIconState(val installed: Boolean = true, val icon: ImageBitmap? = null)

object AppIconCache {

    private val loaded = ConcurrentHashMap<String, AppIconState>()

    /** 只返回已加载的项；未加载的包在界面上先显示兜底图标、按已安装处理。 */
    fun cached(pkgs: Collection<String>): Map<String, AppIconState> =
        pkgs.mapNotNull { p -> loaded[p]?.let { p to it } }.toMap()

    fun missing(pkgs: Collection<String>): List<String> =
        pkgs.filter { !loaded.containsKey(it) }.distinct()

    /** 必须在 IO 线程调用：一次加载多个包，避免逐项重复解码同一图标。 */
    fun load(context: Context, pkgs: Collection<String>) {
        val pm = context.applicationContext.packageManager
        pkgs.forEach { pkg ->
            val state = runCatching {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(pkg, 0)
                val drawable = pm.getApplicationIcon(pkg)
                val bitmap = (drawable as? BitmapDrawable)?.bitmap?.asImageBitmap()
                    ?: drawable.toBitmap().asImageBitmap()
                AppIconState(installed = true, icon = bitmap)
            }.getOrDefault(AppIconState(installed = false, icon = null))
            loaded[pkg] = state
        }
    }
}

/**
 * 组合安全的应用图标查询：命中缓存立即返回，未命中则后台加载后再重组一次。
 * [pkgs] 应来自稳定数据（如 [remember] 包裹的列表），避免每次重组重启加载。
 */
@Composable
fun rememberAppIcons(pkgs: List<String>): Map<String, AppIconState> {
    val context = LocalContext.current.applicationContext
    var state by remember { mutableStateOf(AppIconCache.cached(pkgs)) }
    val key = pkgs.joinToString(",")
    LaunchedEffect(key) {
        val todo = AppIconCache.missing(pkgs)
        if (todo.isNotEmpty()) {
            withContext(Dispatchers.IO) { AppIconCache.load(context, todo) }
            state = AppIconCache.cached(pkgs)
        }
    }
    return state
}

/** App 启动后空闲预热全部作用域应用图标：首次进入分组页时缓存已就绪，无异步重组。 */
@Composable
fun PreloadAppIcons() {
    val context = LocalContext.current.applicationContext
    LaunchedEffect(Unit) {
        val pkgs = FeatureCatalog.sections.mapNotNull { it.targetPackage }.distinct()
        withContext(Dispatchers.IO) {
            L10n.prewarm()
            AppIconCache.load(context, AppIconCache.missing(pkgs))
        }
    }
}
