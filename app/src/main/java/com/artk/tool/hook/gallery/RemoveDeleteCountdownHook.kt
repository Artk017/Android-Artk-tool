package com.artk.tool.hook.gallery

import android.content.SharedPreferences
import android.content.res.Resources
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.util.concurrent.ConcurrentHashMap

/**
 * 最近删除 → 彻底删除的确认弹窗会给「永久删除」按钮挂 3 秒倒计时。
 *
 * 承载倒计时的 `CountDownTimer` 子类是宿主混淆类（17.24.84 为 ml7、17.31.14 为 hw8），
 * 每版必变，因此不按类名定位：hook framework 的 `CountDownTimer.start()`，
 * 用「直接父类 + 构造器签名 (Button, String, Resources)」识别目标，再直接调用 `onFinish()`
 * 让按钮立即可点，跳过 start()。相册进程里另一个倒计时 ile 的构造器是 (hle, long, long)，不会被命中。
 */
object RemoveDeleteCountdownHook {
    const val FEATURE_ID = "gallery_remove_delete_countdown"
    private const val TAG = "ArtkTool"

    private val TIMER_CTOR = arrayOf(Button::class.java, String::class.java, Resources::class.java)
    private val verdicts = ConcurrentHashMap<Class<*>, Boolean>()

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val start = runCatching { CountDownTimer::class.java.getDeclaredMethod("start") }.getOrNull() ?: return false
        val registered = runCatching {
            xp.hook(start).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                val timer = chain.thisObject
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID) || !isDeleteCountdown(timer.javaClass)) {
                    chain.proceed()
                } else {
                    val enabled = runCatching {
                        timer.javaClass.getDeclaredMethod("onFinish").also { it.isAccessible = true }.invoke(timer)
                    }.onFailure {
                        xp.log(Log.WARN, TAG, "永久删除确认按钮立即启用失败: ${it.message}")
                    }.isSuccess
                    // 启用失败时让倒计时照常运行，不要留下永远禁用的按钮
                    if (enabled) timer else chain.proceed()
                }
            }
        }
        if (registered.isFailure) {
            xp.log(Log.WARN, TAG, "永久删除倒计时 Hook 失败: ${registered.exceptionOrNull()?.message}")
        }
        return registered.isSuccess
    }

    /** 结果按类缓存：start() 每次弹窗只调用一次，但避免重复反射构造器表。 */
    private fun isDeleteCountdown(cls: Class<*>): Boolean {
        verdicts[cls]?.let { return it }
        val verdict = cls.superclass == CountDownTimer::class.java &&
            runCatching { cls.declaredConstructors.any { it.parameterTypes.contentEquals(TIMER_CTOR) } }
                .getOrDefault(false)
        verdicts[cls] = verdict
        return verdict
    }
}
