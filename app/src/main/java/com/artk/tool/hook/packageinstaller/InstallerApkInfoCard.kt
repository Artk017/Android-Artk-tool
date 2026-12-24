package com.artk.tool.hook.packageinstaller

import android.content.Context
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
 * 设计目标：作为宿主安装页里的一整张连续卡片，而不是多个割裂的小块。
 *  - 单张 COUI 风格卡片，统一圆角 / 内边距 / 取色，与宿主页列表项对齐
 *  - 只有一层标题（卡片标题 + 小节标签），不再出现三个同级的 16sp 大标题
 *  - 版本对比收进一个淡色面板，中间用箭头连接，消除两栏之间的空洞
 *  - 信息行固定标签宽度、值可换行，长包名 / 签名摘要不再被挤成省略号
 *  - 外层限高容器不显示滚动条、不画边缘渐变，看起来就是嵌入的一张卡片
 *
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

        val card = details.card().apply {
            addView(header(details, source))
            addView(versionPanel(details, installed, incoming, meta), sectionParams(details, 14))
            addView(View(ctx).apply { setBackgroundColor(details.divider) },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, details.dp(1)).apply {
                    topMargin = details.dp(16)
                    bottomMargin = details.dp(14)
                })
            addView(details.sectionLabel("安装包信息"))
            infoRows(details, ctx, incoming, meta).forEach { addView(it) }
        }
        details.addView(card)
        scroller.limitTo(container)
    }

    /** 卡片头：左侧标题，右侧安装来源（有值时才显示），一行内解决，不另起标题块。 */
    private fun header(v: DetailsView, source: SourceMeta?): LinearLayout =
        LinearLayout(v.context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(v.text("安装包详情", 15f, v.primary, medium = true),
                LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            val name = source?.sourceName?.takeIf { it.isNotBlank() && !source.unknown }
            if (!name.isNullOrBlank()) {
                addView(v.text("来源 $name", 11f, v.secondary,
                    ellipsize = TextUtils.TruncateAt.END).apply { gravity = Gravity.END },
                    LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 0.6f).apply {
                        marginStart = v.dp(12)
                    })
            }
        }

    /** 版本对比：淡色面板 + 小节标签 + 当前 → 即将安装，中间用箭头连起来。 */
    private fun versionPanel(
        v: DetailsView,
        installed: PackageInfo?,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): LinearLayout = LinearLayout(v.context).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(v.dp(14), v.dp(12), v.dp(14), v.dp(14))
        background = GradientDrawable().apply {
            setColor(v.panel)
            setCornerRadius(v.dp(14).toFloat())
        }
        addView(v.sectionLabel("版本对比"))

        val line = LinearLayout(v.context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            isBaselineAligned = false
        }
        val currentVersion = installed?.versionName ?: "未安装"
        val currentCode = installed?.let { safeLongVersionCode(it).toString() }
        line.addView(v.versionColumn("当前版本", currentVersion, currentCode),
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        line.addView(v.text("→", 16f, v.secondary, medium = true).apply {
            gravity = Gravity.CENTER
        }, LinearLayout.LayoutParams(v.dp(30), ViewGroup.LayoutParams.WRAP_CONTENT))
        val newVersion = incoming?.versionName ?: meta.versionName.orEmpty()
        val newCode = incoming?.let { safeLongVersionCode(it).toString() }
        line.addView(v.versionColumn("即将安装", newVersion, newCode),
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))

        addView(line, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = v.dp(10) })
    }

    private fun infoRows(
        v: DetailsView,
        ctx: Context,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): List<LinearLayout> {
        val rows = mutableListOf<LinearLayout>()
        rows.add(v.row("包名", meta.packageName ?: "暂无信息"))

        var size = meta.size
        if (!meta.apkPath.isNullOrBlank()) {
            val file = File(meta.apkPath)
            if (file.isFile) size = file.length()
        }
        rows.add(v.row("安装包大小", if (size > 0) Formatter.formatFileSize(ctx, size) else "暂无信息"))

        val ai = incoming?.applicationInfo
        if (ai != null) {
            rows.add(v.row("最低 / 目标 SDK", "${ai.minSdkVersion} / ${ai.targetSdkVersion}"))
            val minOs = readMeta(ai.metaData, "minOsdkVersion")
            val maxOs = readMeta(ai.metaData, "maxOsdkVersion")
            if (minOs != null || maxOs != null) {
                rows.add(v.row("OS 版本范围", "${minOs ?: "不限"} ~ ${maxOs ?: "不限"}"))
            }
        }
        signatureDigest(incoming)?.let { rows.add(v.row("签名摘要", it)) }
        return rows
    }

    private fun sectionParams(v: DetailsView, topDp: Int) = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { topMargin = v.dp(topDp) }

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

    /** 两张颜色按权重混合，用于生成与卡片同色系的面板 / 分隔线。 */
    private fun mix(a: Int, b: Int, f: Float): Int {
        val inv = 1f - f
        val r = (((a shr 16) and 0xFF) * inv + ((b shr 16) and 0xFF) * f).toInt()
        val g = (((a shr 8) and 0xFF) * inv + ((b shr 8) and 0xFF) * f).toInt()
        val bl = ((a and 0xFF) * inv + (b and 0xFF) * f).toInt()
        return (0xFF shl 24) or (r shl 16) or (g shl 8) or bl
    }

    private class DetailsView(context: Context) : LinearLayout(context) {

        val primary: Int
        val secondary: Int
        val cardColor: Int
        val panel: Int
        val divider: Int

        init {
            val dark = (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) ==
                android.content.res.Configuration.UI_MODE_NIGHT_YES
            primary = themeColor(if (dark) 0xFFF2F2F2.toInt() else 0xFF191919.toInt(), "couiColorLabelPrimary")
            secondary = themeColor(if (dark) 0xFFAAAAAA.toInt() else 0xFF757575.toInt(), "couiColorLabelSecondary")
            cardColor = themeColor(if (dark) 0xFF242424.toInt() else 0xFFFFFFFF.toInt(), "couiColorCardBackground")
            panel = mix(cardColor, secondary, 0.10f)
            divider = mix(cardColor, primary, 0.09f)
            orientation = VERTICAL
            setPadding(0, dp(12), 0, dp(8))
        }

        fun card(): LinearLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = GradientDrawable().apply {
                setColor(cardColor)
                setCornerRadius(dp(20).toFloat())
            }
            layoutParams = LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        fun sectionLabel(value: String): TextView =
            text(value, 11f, secondary, medium = true)

        /** 固定标签宽度，值右对齐且允许换行，长内容不再挤成一行省略号。 */
        fun row(key: String, value: String): LinearLayout = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(38)
            addView(text(key, 12f, secondary, medium = true),
                LayoutParams(dp(96), ViewGroup.LayoutParams.WRAP_CONTENT))
            addView(text(value, 13f, primary).apply {
                gravity = Gravity.END
            }, LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                marginStart = dp(8)
            })
        }

        fun versionColumn(label: String, version: String, code: String?): LinearLayout =
            LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                addView(text(label, 11f, secondary, medium = true))
                addView(text(version, 16f, primary, medium = true,
                    ellipsize = TextUtils.TruncateAt.MIDDLE),
                    LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    ).apply { topMargin = dp(5) })
                if (!code.isNullOrBlank()) {
                    addView(text("版本号 $code", 11f, secondary, ellipsize = TextUtils.TruncateAt.END),
                        LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                        ).apply { topMargin = dp(2) })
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

    /** 只用于超长内容时限高；不显示滚动条、不画边缘渐变，视觉上仍是嵌入的一张卡片。 */
    private class MaxHeightScrollView(context: Context) : ScrollView(context) {

        private var limited = false

        init {
            isVerticalScrollBarEnabled = false
            overScrollMode = OVER_SCROLL_NEVER
            isHorizontalFadingEdgeEnabled = false
            isVerticalFadingEdgeEnabled = false
        }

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
                    // 多留一些余量给安装按钮，避免信息卡片把底部操作区挤出屏幕
                    val reserve = maxOf(occupiedBelow, (160 * density + 0.5f).toInt())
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
