package com.artk.tool.hook.qq

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.io.File

/**
 * 「保存选中的收藏表情」：在 QQ「我收藏的表情 → 管理」的多选底栏里加一个保存按钮。
 *
 * QQ 9.5.0 实测结构（jadx 反编译，见 hooklab/reports/single/）：
 *  - `com.tencent.mobileqq.activity.FavEmosmManageActivity.doOnCreate` setContentView(R.layout.g6t)，
 *    创建 `com.tencent.mobileqq.emosm.o`（favEmosmView，继承 BaseAdapter，同时是 OnClickListener）
 *  - 编辑模式切换 `o.h()`：`f232319m`（R.id.bum，LinearLayout）就是多选底栏容器，
 *    进入编辑模式 setVisibility(VISIBLE)，退出 GONE；底栏原有 `q53`（分享）、`q52`（删除）等 ImageView
 *  - 已选状态：`EmoticonInfo.isChecked` 布尔字段；`o` 继承 BaseAdapter，可经 getCount()/getItem(i) 遍历
 *  - 原图缓存路径：FavoriteEmoticonInfo 继承链上的 `path` 字段（见 [SaveFavoriteEmoticonHook.pathOf]）
 *
 * 这里 hook `doOnCreate` 的 after，往宿主底栏容器 addView 一个与现有按钮同布局参数、
 * 同着色（qui_common_icon_primary）的 ImageView，点击后批量写 MediaStore。
 * 图标只用宿主/framework 资源，不引入模块自带 UI 库，避免资源 ID 冲突。
 */
object SaveManagedEmoticonHook {
    const val FEATURE_ID = "qq_save_managed_emoticons"
    private const val TAG = "ArtkTool"
    private const val BAR_TAG = "artk_save_managed_emoticons"
    private const val CLASS_ACTIVITY = "com.tencent.mobileqq.activity.FavEmosmManageActivity"
    private const val CLASS_PAGE = "com.tencent.mobileqq.emosm.o"

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: android.content.SharedPreferences): Boolean {
        val activityClass = runCatching { Class.forName(CLASS_ACTIVITY, false, classLoader) }.getOrNull() ?: return false
        val doOnCreate = activityClass.declaredMethods.firstOrNull { m ->
            m.name == "doOnCreate" && m.parameterTypes.size == 1 && m.parameterTypes[0] == Bundle::class.java
        }?.apply { isAccessible = true } ?: return false

        return runCatching {
            xp.hook(doOnCreate).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val result = chain.proceed()
                if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    val activity = chain.thisObject as? Activity
                    if (activity != null) {
                        activity.window.decorView.post {
                            runCatching { inject(activity, classLoader) }
                                .onFailure { Log.w(TAG, "注入管理页保存按钮失败: ${it.javaClass.simpleName}: ${it.message}") }
                        }
                    }
                }
                result
            }
        }.isSuccess
    }

    /** 找到编辑模式底栏，追加一个与现有图标同款式的保存按钮。 */
    private fun inject(activity: Activity, classLoader: ClassLoader) {
        val res = activity.resources
        val pkg = activity.packageName
        val barId = res.getIdentifier("bum", "id", pkg)
        if (barId == 0) return
        val bar = activity.findViewById<LinearLayout>(barId) ?: return
        if (bar.findViewWithTag<View>(BAR_TAG) != null) return

        val page = runCatching {
            val pageClass = Class.forName(CLASS_PAGE, false, classLoader)
            activity.javaClass.declaredFields.firstOrNull { pageClass.isAssignableFrom(it.type) }
                ?.apply { isAccessible = true }?.get(activity)
        }.getOrNull() ?: return

        // 拿底栏里已有的分享按钮作样式参考（布局权重 / 缩放 / 着色）
        val refId = res.getIdentifier("q53", "id", pkg)
        val ref = if (refId != 0) activity.findViewById<ImageView>(refId) else null
        val colorId = res.getIdentifier("qui_common_icon_primary", "color", pkg)
        // 用宿主 QUI 图标库里的「储存空间」图标，与底栏其它 QUI 图标同体系；
        // 名字按候选顺序探测，取第一个真实存在的 drawable，最后才回退 framework 图标。
        val drawableId = listOf("qui_storage", "qui_folder_icon_secondary", "qui_download")
            .firstNotNullOfOrNull { res.getIdentifier(it, "drawable", pkg).takeIf { id -> id != 0 } } ?: 0

        val button = ImageView(activity).apply {
            tag = BAR_TAG
            // 宿主没有合适的下载图标时回退 framework 图标（framework 资源 ID 不与宿主表冲突）
            setImageResource(if (drawableId != 0) drawableId else android.R.drawable.ic_menu_save)
            if (colorId != 0) setColorFilter(activity.getColor(colorId))
            contentDescription = "保存到本地"
            scaleType = ref?.scaleType ?: ImageView.ScaleType.CENTER
            val lp = runCatching {
                LinearLayout.LayoutParams(ref?.layoutParams as LinearLayout.LayoutParams)
            }.getOrDefault(LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f))
            layoutParams = lp
            setOnClickListener {
                runCatching { saveSelected(activity, page) }
                    .onFailure { Log.w(TAG, "批量保存收藏表情失败: ${it.javaClass.simpleName}: ${it.message}") }
            }
        }
        bar.addView(button)
        Log.i(TAG, "管理页底栏已加入「保存到本地」按钮")
    }

    /** 遍历 BaseAdapter 拿 isChecked 的项，逐个取 path 写相册，结果汇总成一条 Toast。 */
    private fun saveSelected(context: Activity, page: Any) {
        val selected = selectedInfos(page)
        if (selected.isEmpty()) {
            Toast.makeText(context, "请先勾选表情", Toast.LENGTH_SHORT).show()
            return
        }
        Toast.makeText(context, "正在保存 ${selected.size} 张表情…", Toast.LENGTH_SHORT).show()
        Thread {
            var ok = 0
            selected.forEach { info ->
                val source = SaveFavoriteEmoticonHook.pathOf(info)
                    ?.let(::File)?.takeIf { it.isFile && it.length() > 0 }
                if (source != null && runCatching { SaveFavoriteEmoticonHook.save(context, source) }.getOrDefault(false)) ok++
            }
            Handler(Looper.getMainLooper()).post {
                Toast.makeText(context, "已保存 $ok/${selected.size} 张到相册", Toast.LENGTH_SHORT).show()
            }
        }.start()
    }

    private fun selectedInfos(page: Any): List<Any> = runCatching {
        val getCount = page.javaClass.getMethod("getCount")
        val getItem = page.javaClass.getMethod("getItem", Int::class.javaPrimitiveType)
        val count = (getCount.invoke(page) as? Int) ?: 0
        (0 until count).mapNotNull { getItem.invoke(page, it) }.filter { info ->
            runCatching {
                generateSequence(info.javaClass as Class<*>?) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("isChecked").apply { isAccessible = true } }.getOrNull() }
                    .firstOrNull()?.getBoolean(info) == true
            }.getOrDefault(false)
        }
    }.getOrDefault(emptyList())
}
