package com.artk.tool.hook.qq

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.io.File
import java.lang.reflect.Constructor
import java.lang.reflect.Proxy
import java.util.Locale

/**
 * 「保存收藏表情到相册」：把「保存」按钮直接加进 QQ 自己的长按气泡，而不是另弹一个窗。
 *
 * QQ 9.5.0 实测结构（jadx 反编译，见 hooklab/reports/single/）：
 *  - `QQEmoticonPanelLinearLayoutHelper.showUniPopupEmo` → `showUniPopUpPreview`
 *  - `UniPopupPresets.a(x, Function0, Function0, Function0)` 返回 `com.tencent.qqnt.emotion.widget.s`
 *    模板配置（`TemplateType.A`），其中 `b()` 是 `List<c>` 按钮，`f()` 是 `Function2<String,Boolean,Unit>`
 *    点击回调，A 模板原本只有 `moveToFront`/`delete` 两个按钮
 *  - `c(String id, String text, Typeface, Float, boolean, Integer, Integer, d)` 是单个按钮配置
 *  - `s.g()` 是预览 `x`，`x.c()` 就是 `FavoriteEmoticonInfo`
 *  - `UniPopupHelper.l(...)` 负责按配置渲染气泡与按钮样式
 *
 * 这里 hook `a()` 的返回值，追加 `c("save","保存",...)` 并用动态代理包装回调处理 "save"。
 * 整条链路只用宿主自己的类与资源，不引入模块自带 UI 库（AppCompat/COUI 会因资源 ID
 * 与宿主资源表冲突而崩溃），视觉与「移到最前 / 删除」完全一致。
 */
object SaveFavoriteEmoticonHook {
    const val FEATURE_ID = "qq_save_favorite_emoticon"
    private const val TAG = "ArtkTool"

    private const val CLASS_PRESETS = "com.tencent.qqnt.emotion.widget.UniPopupPresets"
    private const val CLASS_TEMPLATE = "com.tencent.qqnt.emotion.widget.s"
    private const val CLASS_BUTTON = "com.tencent.qqnt.emotion.widget.c"
    private const val CLASS_HELPER = "com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper"

    /** 由 showUniPopUpPreview 的 Context 参数缓存，避免依赖 hidden API 拿 Application。 */
    @Volatile
    private var hostContext: Context? = null

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: android.content.SharedPreferences): Boolean {
        val presets = runCatching { Class.forName(CLASS_PRESETS, false, classLoader) }.getOrNull() ?: return false
        val templateA = presets.declaredMethods.firstOrNull { m ->
            m.name == "a" && m.parameterTypes.size == 4 &&
                m.parameterTypes[0].name.startsWith("com.tencent.qqnt.emotion.widget.")
        }?.apply { isAccessible = true } ?: return false
        val templateClass = runCatching { Class.forName(CLASS_TEMPLATE, false, classLoader) }.getOrNull() ?: return false
        val buttonClass = runCatching { Class.forName(CLASS_BUTTON, false, classLoader) }.getOrNull() ?: return false
        val templateCtor: Constructor<*> = templateClass.declaredConstructors.firstOrNull {
            it.parameterTypes.size == 8
        }?.apply { isAccessible = true } ?: return false
        val buttonCtor: Constructor<*> = buttonClass.declaredConstructors.firstOrNull {
            it.parameterTypes.size == 8 && it.parameterTypes[0] == String::class.java &&
                it.parameterTypes[1] == String::class.java
        }?.apply { isAccessible = true } ?: return false

        // 缓存宿主 Context：保存时要写 MediaStore / 弹 Toast，不用去碰 hidden API。
        runCatching {
            val helper = Class.forName(CLASS_HELPER, false, classLoader)
            helper.declaredMethods.firstOrNull { m ->
                m.name == "showUniPopUpPreview" && m.parameterTypes.size == 4 &&
                    m.parameterTypes[0] == Context::class.java
            }?.apply { isAccessible = true }?.let { m ->
                xp.hook(m).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    hostContext = chain.args[0] as? Context
                    chain.proceed()
                }
            }
        }.onFailure { Log.w(TAG, "缓存 QQ Context 失败: ${it.message}") }

        return runCatching {
            xp.hook(templateA).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val original = chain.proceed()
                if (HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    runCatching { withSaveButton(templateClass, templateCtor, buttonCtor, chain.args[0], original) }
                        .onFailure { Log.w(TAG, "注入 QQ 保存按钮失败: ${it.javaClass.simpleName}: ${it.message}") }
                        .getOrDefault(original)
                } else original
            }
        }.isSuccess
    }

    /** 复制一份模板配置，只在按钮列表尾部加一个「保存」，其余字段原样保留。 */
    private fun withSaveButton(
        templateClass: Class<*>,
        templateCtor: Constructor<*>,
        buttonCtor: Constructor<*>,
        preview: Any?,
        original: Any?
    ): Any {
        if (original == null || !templateClass.isInstance(original) || preview == null) return original ?: Any()
        val get = { name: String -> templateClass.getDeclaredMethod(name).apply { isAccessible = true }.invoke(original) }
        @Suppress("UNCHECKED_CAST")
        val buttons = (get("b") as? List<Any?>)?.toMutableList() ?: return original
        // a() 每次都新建模板配置，不会重复注入同一个实例
        // c("save", "保存", null, null, true, null, null, null)：与 A 模板按钮同样的默认样式
        val saveButton = buttonCtor.newInstance("save", "保存", null, null, true, null, null, null)
        val newButtons = ArrayList<Any?>(buttons).apply { add(saveButton) }

        val callback = get("f")
        val callbackType = templateCtor.parameterTypes[6]
        val wrapped = Proxy.newProxyInstance(templateClass.classLoader, arrayOf(callbackType)) { _, method, args ->
            val id = args?.getOrNull(0)
            if (method.name == "invoke" && id == "save") {
                runCatching { onSave(preview) }
                    .onFailure { Log.w(TAG, "保存收藏表情失败: ${it.javaClass.simpleName}: ${it.message}") }
                kotlin.Unit
            } else if (callback != null && method.name == "invoke") {
                method.invoke(callback, *(args ?: emptyArray()))
            } else {
                kotlin.Unit
            }
        }
        return templateCtor.newInstance(
            get("h"), get("g"), get("c"), get("e"), get("d"),
            newButtons, wrapped, get("a")
        )
    }

    /** 从预览配置 x.c() 取 FavoriteEmoticonInfo，再取原图 path 写相册。 */
    private fun onSave(preview: Any) {
        val info = runCatching {
            preview.javaClass.getDeclaredMethod("c").apply { isAccessible = true }.invoke(preview)
        }.getOrNull() ?: return
        val context = hostContext ?: currentApplication() ?: return
        val source = pathOf(info)?.let(::File)?.takeIf { it.isFile && it.length() > 0 }
        Thread {
            val saved = source?.let { runCatching { save(context, it) }.getOrDefault(false) } == true
            Handler(Looper.getMainLooper()).post {
                Toast.makeText(
                    context,
                    if (saved) "已保存到相册" else "保存失败：表情原图不可用",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }.start()
    }

    /** 从 EmoticonInfo（含父类）里取缓存原图路径，供两个保存入口复用。 */
    internal fun pathOf(info: Any): String? = runCatching {
        generateSequence(info.javaClass as Class<*>?) { it.superclass }
            .mapNotNull { clazz -> runCatching { clazz.getDeclaredField("path").also { it.isAccessible = true } }.getOrNull() }
            .firstOrNull()?.get(info) as? String
    }.getOrNull()

    internal fun currentApplication(): Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        at.getMethod("currentApplication").invoke(null) as? Context
    }.getOrNull()

    internal fun save(context: Context, source: File): Boolean {
        val extension = source.extension.lowercase(Locale.ROOT).ifBlank { "png" }
        val mimeType = when (extension) {
            "jpg", "jpeg" -> "image/jpeg"
            "gif" -> "image/gif"
            "webp" -> "image/webp"
            "bmp" -> "image/bmp"
            else -> "image/png"
        }
        val name = "QQ_收藏表情_${System.currentTimeMillis()}.$extension"
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, name)
            put(MediaStore.Images.Media.MIME_TYPE, mimeType)
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/QQ收藏表情")
            put(MediaStore.Images.Media.IS_PENDING, 1)
        }
        val resolver = context.contentResolver
        val uri: Uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
        return try {
            val copied = source.inputStream().use { input ->
                resolver.openOutputStream(uri)?.use { output -> input.copyTo(output) } ?: error("无法写入相册")
            }
            values.clear()
            values.put(MediaStore.Images.Media.IS_PENDING, 0)
            resolver.update(uri, values, null, null)
            copied > 0
        } catch (_: Exception) {
            resolver.delete(uri, null, null)
            false
        }
    }
}
