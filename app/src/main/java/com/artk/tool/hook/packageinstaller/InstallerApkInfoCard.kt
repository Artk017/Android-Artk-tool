package com.artk.tool.hook.packageinstaller

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.text.TextUtils
import android.text.format.Formatter
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.io.File
import java.security.MessageDigest
import java.util.Collections
import java.util.WeakHashMap

/**
 * 安装页「更多安装包信息」卡片。
 *
 * Kotlin 移植自 `_ref/LuckyTool-功能分析合集-20261205/apk-info-card/`，
 * 保留主题取色、版本对比、安装包信息、签名摘要与限高滚动逻辑。
 * 所有文案直接硬编码，避免依赖宿主混淆资源或模块资源注入。
 */
object InstallerApkInfoCard {

    private const val TAG = "artk.ApkDetailsContent"

    data class ApkMeta(
        val icon: Int,
        val apkPath: String?,
        val label: String?,
        val versionName: String?,
        val versionCode: Int,
        val packageName: String?,
        val size: Long
    )

    data class SourceMeta(
        val sourcePackage: String?,
        val sourceName: String?,
        val unknown: Boolean,
        val actionType: Int
    )

    private val apkCache = Collections.synchronizedMap(WeakHashMap<Any, ApkMeta>())
    private val sourceCache = Collections.synchronizedMap(WeakHashMap<Any, SourceMeta>())

    fun cacheApk(key: Any, args: List<Any?>) {
        apkCache[key] = ApkMeta(
            icon = args.getOrNull(0) as? Int ?: 0,
            apkPath = args.getOrNull(1) as? String,
            label = args.getOrNull(2) as? String,
            versionName = args.getOrNull(3) as? String,
            versionCode = args.getOrNull(4) as? Int ?: 0,
            packageName = args.getOrNull(5) as? String,
            size = args.getOrNull(6) as? Long ?: 0L
        )
    }

    fun cacheSource(key: Any, args: List<Any?>) {
        sourceCache[key] = SourceMeta(
            sourcePackage = args.getOrNull(0) as? String,
            sourceName = args.getOrNull(1) as? String,
            unknown = args.getOrNull(2) as? Boolean ?: false,
            actionType = args.getOrNull(3) as? Int ?: 0
        )
    }

    fun attach(container: ViewGroup, args: List<Any?>) {
        val meta = args.firstNotNullOfOrNull { apkCache[it] } ?: return
        val source = args.firstNotNullOfOrNull { sourceCache[it] }
        attach(container, meta, source)
    }

    fun attach(container: ViewGroup, meta: ApkMeta, source: SourceMeta?) {
        val ctx = container.context
        val pm = ctx.packageManager
        val incoming = archiveInfo(ctx, meta.apkPath)
        val installed = installedInfo(pm, meta.packageName)
        val icon = loadIcon(pm, incoming, meta)

        val scroller = container.findViewWithTag<View>(TAG) as? MaxHeightScrollView
            ?: MaxHeightScrollView(ctx).also {
                it.tag = TAG
                container.addView(
                    it,
                    LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                )
            }

        val details = (scroller.getChildAt(0) as? DetailsView) ?: DetailsView(ctx).also {
            scroller.removeAllViews()
            scroller.addView(
                it,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
        }
        details.removeAllViews()

        addHeader(details, meta, icon)
        details.addView(compareCard(details, installed, incoming, meta))
        details.addView(infoCard(details, ctx, incoming, meta).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = details.dp(12) }
        })
        scroller.limitTo(container)
    }

    private fun addHeader(v: DetailsView, meta: ApkMeta, icon: android.graphics.drawable.Drawable?) {
        val row = LinearLayout(v.context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        row.addView(ImageView(v.context).apply { icon?.let(::setImageDrawable) },
            LinearLayout.LayoutParams(v.dp(56), v.dp(56)))

        val col = LinearLayout(v.context).apply { orientation = LinearLayout.VERTICAL }
        val label = meta.label.takeUnless { it.isNullOrBlank() } ?: meta.packageName.orEmpty()
        col.addView(v.text(label, 20f, v.primary, medium = true, ellipsize = TextUtils.TruncateAt.END))

        val version = buildString {
            meta.versionName?.let(::append)
            if (meta.versionCode > 0) append("(${meta.versionCode})")
        }
        if (version.isNotBlank()) {
            col.addView(v.text(version, 13f, v.secondary, ellipsize = TextUtils.TruncateAt.MIDDLE),
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = v.dp(4) })
        }
        if (!meta.packageName.isNullOrBlank()) {
            col.addView(v.text(meta.packageName, 13f, v.secondary, ellipsize = TextUtils.TruncateAt.MIDDLE),
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = v.dp(2) })
        }
        row.addView(col, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
            marginStart = v.dp(14)
        })
        v.addView(row, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { bottomMargin = v.dp(20) })
    }

    private fun compareCard(
        v: DetailsView,
        installed: PackageInfo?,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): LinearLayout = v.card().apply {
        addView(v.text("版本对比", 16f, v.primary, medium = true))

        val line = LinearLayout(v.context).apply {
            orientation = LinearLayout.HORIZONTAL
            isBaselineAligned = false
        }
        val currentVersion = installed?.versionName ?: "未安装"
        val currentCode = installed?.let { safeLongVersionCode(it).toString() }
        line.addView(
            v.versionColumn("当前版本", currentVersion, currentCode),
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        )

        val divider = View(v.context)
        line.addView(divider, LinearLayout.LayoutParams(v.dp(28), 1))

        val newVersion = incoming?.versionName ?: meta.versionName.orEmpty()
        val newCode = incoming?.let { safeLongVersionCode(it).toString() }
        line.addView(
            v.versionColumn("即将安装", newVersion, newCode),
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        )

        addView(line, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = v.dp(16) })
    }

    private fun infoCard(
        v: DetailsView,
        ctx: Context,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): LinearLayout = v.card().apply {
        addView(v.text("安装包信息", 16f, v.primary, medium = true))
        addView(v.row("包名", meta.packageName ?: "暂无信息"))

        var size = meta.size
        if (!meta.apkPath.isNullOrBlank()) {
            val file = File(meta.apkPath)
            if (file.isFile) size = file.length()
        }
        addView(v.row("安装包大小", if (size > 0) Formatter.formatFileSize(ctx, size) else "暂无信息"))

        val ai = incoming?.applicationInfo
        if (ai != null) {
            addView(v.row("最低 SDK", ai.minSdkVersion.toString()))
            addView(v.row("目标 SDK", ai.targetSdkVersion.toString()))
            readMeta(ai.metaData, "minOsdkVersion")?.let { addView(v.row("最低 OS 版本", it)) }
            readMeta(ai.metaData, "maxOsdkVersion")?.let { addView(v.row("最高 OS 版本", it)) }
        }
        signatureDigest(incoming)?.let { addView(v.row("签名摘要", it)) }
    }

    private fun readMeta(bundle: android.os.Bundle?, key: String): String? {
        val value = bundle?.get(key)?.toString()?.trim().orEmpty()
        return value.ifBlank { null }
    }

    private fun signatureDigest(info: PackageInfo?): String? {
        val signature = runCatching { info?.signatures?.firstOrNull()?.toCharsString() }.getOrNull()
            ?: return null
        if (signature.isBlank()) return null
        val digest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray())
        val hex = digest.joinToString("") { "%02x".format(it) }
        return hex.take(16) + "…"
    }

    private fun archiveInfo(ctx: Context, path: String?): PackageInfo? {
        if (path.isNullOrBlank()) return null
        return runCatching {
            val pm = ctx.packageManager
            if (Build.VERSION.SDK_INT >= 33) {
                pm.getPackageArchiveInfo(path, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageArchiveInfo(path, 0)
            }
        }.getOrNull()
    }

    private fun installedInfo(pm: PackageManager, pkg: String?): PackageInfo? {
        if (pkg.isNullOrBlank()) return null
        return runCatching {
            if (Build.VERSION.SDK_INT >= 33) {
                pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(pkg, 0)
            }
        }.getOrNull()
    }

    private fun safeLongVersionCode(info: PackageInfo): Long =
        runCatching { info.longVersionCode }.getOrDefault(0L)

    private fun loadIcon(
        pm: PackageManager,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): android.graphics.drawable.Drawable? {
        runCatching {
            incoming?.applicationInfo?.let { ai: ApplicationInfo ->
                ai.sourceDir = meta.apkPath
                ai.publicSourceDir = meta.apkPath
                return ai.loadIcon(pm)
            }
            if (meta.icon != 0 && !meta.packageName.isNullOrBlank()) {
                return pm.getDrawable(meta.packageName, meta.icon, null)
            }
        }
        return null
    }

    private class DetailsView(context: Context) : LinearLayout(context) {

        val primary: Int
        val secondary: Int
        val cardColor: Int

        init {
            val dark = (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) ==
                android.content.res.Configuration.UI_MODE_NIGHT_YES
            primary = themeColor(if (dark) 0xFFF2F2F2.toInt() else 0xFF191919.toInt(), "couiColorLabelPrimary")
            secondary = themeColor(if (dark) 0xFFAAAAAA.toInt() else 0xFF757575.toInt(), "couiColorLabelSecondary")
            cardColor = themeColor(if (dark) 0xFF242424.toInt() else 0xFFFFFFFF.toInt(), "couiColorCardBackground")
            orientation = VERTICAL
            setPadding(0, dp(20), 0, dp(4))
        }

        fun card(): LinearLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(10))
            background = GradientDrawable().apply {
                setColor(cardColor)
                setCornerRadius(dp(20).toFloat())
            }
            layoutParams = LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        fun row(key: String, value: String): LinearLayout = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(44)
            setPadding(0, dp(8), 0, dp(8))
            addView(text(key, 14f, secondary, medium = true))
            addView(text(value, 14f, primary, ellipsize = TextUtils.TruncateAt.MIDDLE).apply {
                gravity = Gravity.END
            }, LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                marginStart = dp(12)
            })
        }

        fun versionColumn(label: String, version: String, code: String?): LinearLayout =
            LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                addView(text(label, 12f, secondary, medium = true))
                addView(text(version, 18f, primary, ellipsize = TextUtils.TruncateAt.MIDDLE),
                    LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    ).apply { topMargin = dp(6) })
                if (!code.isNullOrBlank()) {
                    addView(text("版本号 $code", 11f, secondary, ellipsize = TextUtils.TruncateAt.END),
                        LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                        ).apply { topMargin = dp(3) })
                }
            }

        fun text(
            value: String,
            sizeSp: Float,
            color: Int,
            medium: Boolean = false,
            ellipsize: TextUtils.TruncateAt? = null
        ): TextView = TextView(context).apply {
            text = value
            setTextSize(sizeSp)
            setTextColor(color)
            includeFontPadding = false
            textDirection = View.TEXT_DIRECTION_FIRST_STRONG
            if (medium) typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            if (ellipsize != null) {
                isSingleLine = true
                this.ellipsize = ellipsize
            }
        }

        fun dp(value: Int): Int = (value * resources.displayMetrics.density + 0.5f).toInt()

        private fun themeColor(fallback: Int, attrName: String): Int {
            val id = resources.getIdentifier(attrName, "attr", context.packageName)
            if (id == 0) return fallback
            val typed = TypedValue()
            if (!context.theme.resolveAttribute(id, typed, true)) return fallback
            if (typed.resourceId != 0) {
                return runCatching { context.getColor(typed.resourceId) }.getOrDefault(fallback)
            }
            if (typed.type in TypedValue.TYPE_FIRST_COLOR_INT..TypedValue.TYPE_LAST_COLOR_INT) {
                return typed.data
            }
            return fallback
        }
    }

    private class MaxHeightScrollView(context: Context) : ScrollView(context) {

        private var limited = false

        fun limitTo(container: ViewGroup) {
            if (limited) return
            limited = true
            container.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
                override fun onGlobalLayout() {
                    val lp = layoutParams ?: return
                    val rect = Rect()
                    container.rootView.getWindowVisibleDisplayFrame(rect)
                    val pos = IntArray(2)
                    container.getLocationOnScreen(pos)

                    var occupiedBelow = 0
                    val parent = container.parent
                    if (parent is ViewGroup) {
                        occupiedBelow = parent.paddingBottom
                        for (i in parent.indexOfChild(container) + 1 until parent.childCount) {
                            val child = parent.getChildAt(i)
                            if (child.visibility == View.VISIBLE) occupiedBelow += child.measuredHeight
                        }
                    }

                    val density = resources.displayMetrics.density
                    val reserve = maxOf(occupiedBelow, (120 * density + 0.5f).toInt())
                    val padding = container.paddingTop + container.paddingBottom
                    val max = (rect.bottom - pos[1]) - reserve - padding
                    if (max <= 0) return

                    val content = if (childCount > 0) getChildAt(0).measuredHeight else 0
                    val target = minOf(content, max)
                    if (target > 0 && lp.height != target) {
                        lp.height = target
                        setLayoutParams(lp)
                    }
                    container.viewTreeObserver.removeOnGlobalLayoutListener(this)
                }
            })
        }
    }
}
