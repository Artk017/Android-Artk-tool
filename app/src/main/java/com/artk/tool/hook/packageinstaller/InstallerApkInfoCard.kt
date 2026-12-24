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
import android.util.Log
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
 * 设计目标：作为宿主安装页里的一块连续内容，而不是另贴一张白卡。
 *  - 宿主 `apk_info_view` 自身就是白底，整页到 `permission_panel` 之前都是白色；
 *    再画一张 MATCH_PARENT 白卡会让圆角贴在屏幕左右边缘看不见、只在底部突然收尾，
 *    看起来像白色背景溢出屏幕。故不设卡片背景，内容直接落在宿主底色上。
 *  - 左右内边距与宿主「应用权限」标题对齐（dp(24)），上下留白收紧
 *  - 只有一层标题（卡片标题 + 小节标签），不再出现三个同级的 16sp 大标题
 *  - 版本对比收进唯一的淡色面板，中间用箭头连接，消除两栏之间的空洞
 *  - 信息行固定标签宽度、值可换行，长包名 / 签名摘要不再被挤成省略号
 *  - 外层限高容器不显示滚动条、不画边缘渐变，看起来就是嵌入的一段内容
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

        // 只有「已安装且版本确实变化」才需要对比：同版本覆盖安装（0.6.0 → 0.6.0）
        // 会画出两块一样的版本号；首次安装则没有可对比的旧版本。
        val currentVersion = installed?.versionName
        val currentCode = installed?.let { safeLongVersionCode(it) }
        val newVersion = incoming?.versionName ?: meta.versionName
        val newCode = incoming?.let { safeLongVersionCode(it) } ?: meta.versionCode.toLong()
        val showVersionCompare = installed != null &&
            (currentVersion != newVersion || currentCode != newCode)
        Log.d(TAG, "版本对比 ${if (showVersionCompare) "显示" else "隐藏"}: " +
            "$currentVersion/$currentCode → $newVersion/$newCode")

        val card = details.card().apply {
            addView(header(details))
            if (showVersionCompare) {
                addView(versionPanel(details, installed, incoming, meta), sectionParams(details, 12))
                addView(View(ctx).apply { setBackgroundColor(details.divider) },
                    LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, details.dp(1)).apply {
                        topMargin = details.dp(14)
                        bottomMargin = details.dp(12)
                    })
                addView(details.sectionLabel("安装包信息"))
            } else {
                // 没有版本对比时整块只有一组信息，不再叠一层「安装包信息」小标题，
                // 否则「安装包详情 / 安装包信息」双标题紧挨着反而割裂。
            }
            infoRows(details, ctx, incoming, meta).forEachIndexed { index, row ->
                if (index == 0 && !showVersionCompare) addView(row, sectionParams(details, 12))
                else addView(row)
            }
        }
        details.addView(card)
        scroller.limitTo(container)
    }

    /** 卡片头：只留一个与宿主同级的主标题；安装来源宿主本来就有「来自 …」，不再重复。 */
    private fun header(v: DetailsView): LinearLayout =
        LinearLayout(v.context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(v.text("安装包详情", 16f, v.primary, medium = true),
                LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        }

    /** 版本对比：淡色面板 + 小节标签 + 当前 → 即将安装，中间用箭头连起来。 */
    private fun versionPanel(
        v: DetailsView,
        installed: PackageInfo?,
        incoming: PackageInfo?,
        meta: ApkMeta
    ): LinearLayout = LinearLayout(v.context).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(v.dp(14), v.dp(12), v.dp(14), v.dp(12))
        background = GradientDrawable().apply {
            setColor(v.panel)
            setCornerRadius(v.dp(16).toFloat())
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
            panel = mix(cardColor, secondary, 0.08f)
            divider = mix(cardColor, primary, 0.07f)
            orientation = VERTICAL
            setPadding(0, dp(4), 0, dp(4))
        }

        fun card(): LinearLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            // 宿主 apk_info_view 已是白底；这里只负责对齐内边距，不画背景/圆角，
            // 否则 MATCH_PARENT 白卡贴满屏幕左右边缘，圆角看不见、只在底部突兀收尾。
            setPadding(dp(24), dp(8), dp(24), dp(8))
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
