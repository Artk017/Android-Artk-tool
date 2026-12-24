package com.artk.tool.hook.systemui

import com.artk.tool.core.HookLog
import android.app.Notification
import android.app.NotificationManager
import android.content.Context
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import android.os.UserHandle
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode

/**
 * 功能：移除开发者选项通知（system_remove_developer_notification）。
 *
 * ColorOS 在开启开发者模式后，SystemUI 会常驻一条
 * id=10002、标题为「"开发者选项"已开启」的通知。
 *
 * 两层处理：
 *  1. Hook `NotificationManager.notify*`：开关开启时直接短路这条通知的发布；
 *  2. 轮询 `cancel(10002)`：处理「开启开关前通知已经挂在那里」的情况，
 *     让开关切换后 1.5 秒内生效，不必重启 SystemUI。
 */
object RemoveDeveloperNotificationHook {

    const val FEATURE_ID = "system_remove_developer_notification"

    private const val TAG = "ArtkTool"
    private const val DEVELOPER_NOTIFICATION_ID = 10002
    private const val POLL_INTERVAL_MS = 1500L

    @Volatile
    private var prefsRef: SharedPreferences? = null

    @Volatile
    private var pollStarted = false

    private val handler = Handler(Looper.getMainLooper())
    private val cancelTask = object : Runnable {
        override fun run() {
            runCatching {
                val prefs = prefsRef
                if (prefs != null && HookPrefs.isEnabled(prefs, FEATURE_ID)) {
                    cancelDeveloperNotification()
                }
            }
            handler.postDelayed(this, POLL_INTERVAL_MS)
        }
    }

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        prefsRef = prefs

        val candidates = arrayOf(
            arrayOf<Class<*>>(Int::class.javaPrimitiveType!!, Notification::class.java),
            arrayOf<Class<*>>(String::class.java, Int::class.javaPrimitiveType!!, Notification::class.java),
            arrayOf<Class<*>>(
                String::class.java, Int::class.javaPrimitiveType!!,
                Notification::class.java, UserHandle::class.java
            ),
            arrayOf<Class<*>>(
                Int::class.javaPrimitiveType!!, Notification::class.java, UserHandle::class.java
            )
        )
        val names = arrayOf("notify", "notify", "notifyAsUser", "notify")

        var hooked = 0
        names.indices.forEach { i ->
            val method = runCatching {
                NotificationManager::class.java.getDeclaredMethod(names[i], *candidates[i])
            }.getOrNull() ?: return@forEach
            val registered = runCatching {
                xp.hook(method).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                    val currentPrefs = prefsRef
                    if (currentPrefs != null &&
                        HookPrefs.isEnabled(currentPrefs, FEATURE_ID) &&
                        isDeveloperNotification(chain.args)
                    ) {
                        HookLog.info(xp, TAG, "已拦截开发者选项通知（id=$DEVELOPER_NOTIFICATION_ID）")
                        null
                    } else {
                        chain.proceed()
                    }
                }
            }
            if (registered.isSuccess) {
                hooked++
            } else {
                xp.log(
                    Log.WARN, TAG,
                    "hook ${names[i]}${candidates[i].contentToString()} 失败：${registered.exceptionOrNull()?.message}"
                )
            }
        }

        if (!pollStarted) {
            pollStarted = true
            handler.post(cancelTask)
            HookLog.info(xp, TAG, "开发者选项通知轮询移除已启动")
        }
        if (HookPrefs.isEnabled(prefs, FEATURE_ID)) cancelDeveloperNotification()

        HookLog.info(xp, TAG, "通知发布 hook 注册数：$hooked")
        return hooked > 0
    }

    private fun isDeveloperNotification(args: List<Any?>?): Boolean {
        if (args.isNullOrEmpty()) return false
        val id = args.firstNotNullOfOrNull { it as? Int } ?: return false
        val notification = args.firstNotNullOfOrNull { it as? Notification } ?: return false
        val title = runCatching { notification.extras?.getString("android.title") }.getOrNull().orEmpty()
        return id == DEVELOPER_NOTIFICATION_ID || title.contains("开发者选项")
    }

    private fun cancelDeveloperNotification() {
        val context = currentApplication() ?: return
        val manager = runCatching {
            context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        }.getOrNull() ?: return
        runCatching { manager.cancel(DEVELOPER_NOTIFICATION_ID) }
    }

    private fun currentApplication(): Context? = runCatching {
        val at = Class.forName("android.app.ActivityThread")
        val current = runCatching { at.getMethod("currentApplication").invoke(null) }.getOrNull()
        if (current is Context) return@runCatching current
        val thread = at.getMethod("currentActivityThread").invoke(null)
        val field = at.getDeclaredField("mInitialApplication")
        field.isAccessible = true
        field.get(thread) as? Context
    }.getOrNull()
}
