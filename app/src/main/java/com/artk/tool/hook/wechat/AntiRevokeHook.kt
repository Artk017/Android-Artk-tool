package com.artk.tool.hook.wechat

import com.artk.tool.core.HookLog
import android.content.SharedPreferences
import android.util.Log
import com.artk.tool.core.HookPrefs
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedInterface.ExceptionMode
import java.lang.reflect.Method

/**
 * 微信消息防撤回（wechat_anti_revoke）：保留原消息，同时保留「XXX撤回了一条消息」提示。
 *
 * 8.0.81 反编译确认（hooklab/reports/single/o61_u.java）：
 *   `o61.u.B7(String subType, Map, p0)` 在 `subType=="revokemsg"` 时调
 *   `d(session, msgSvrId, p0, replacemsg, announcementId, tag)`；
 *   `d()` 用 `ik().S3(talker, msgSvrId)` 查出**原消息对象** `i9`，
 *   然后把它**原地改写**：`Y0/x3(replacemsg)`（服务端下发的撤回提示文案）、
 *   `setType(268445456)`（纯文本）或 `285222674`（图片/视频，走 revokemsgcontent XML）、
 *   `ba.q(...)`，最后 `((j9) i9.b().v()).ke(msgId, i9, true)` 覆盖原记录 ——
 *   也就是说微信的「撤回」不是删除，而是把原消息记录改写成系统提示。
 *
 * 早期实现直接短路 `B7` 的 revokemsg 分支，原消息保住了，但提示也没了。
 * 现改为 hook `com.tencent.mm.storage.j9.ke(long, i9, boolean)`：
 * 开关开启且 `msg.getType()` 是撤回系统类型时，先 `i9.A1(msg)` 克隆一份、
 * `setMsgId(0)` 后用宿主自己的 `j9.Dc(i9)` 插入一条**新**系统提示，
 * 再短路原 `ke` 让原记录保持原样。`d()` 后续的 `RevokeMsgEvent` / 引用处理照常执行。
 *
 * 插入失败时仍然短路 `ke`（退化为「原消息保留、无提示」，不会丢消息），
 * 所有反射用 runCatching，异常不冒泡到宿主。
 */
object AntiRevokeHook {

    const val FEATURE_ID = "wechat_anti_revoke"

    private const val TAG = "ArtkTool"
    private const val CLASS_STORAGE = "com.tencent.mm.storage.j9"
    private const val CLASS_MSG = "com.tencent.mm.storage.i9"
    private const val CLASS_MSG_BASE = "tm.d8"

    private const val TYPE_REVOKE_TEXT = 268445456
    private const val TYPE_REVOKE_MEDIA = 285222674

    fun apply(xp: XposedInterface, classLoader: ClassLoader, prefs: SharedPreferences): Boolean {
        val storage = runCatching { Class.forName(CLASS_STORAGE, false, classLoader) }.getOrNull()
        val msgClass = runCatching { Class.forName(CLASS_MSG, false, classLoader) }.getOrNull()
        if (storage == null || msgClass == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：j9 / i9 类不存在")
            return false
        }
        val ke = storage.declaredMethods.firstOrNull { m ->
            m.name == "ke" && m.parameterTypes.size == 3 &&
                m.parameterTypes[0] == java.lang.Long.TYPE &&
                m.parameterTypes[1] == msgClass &&
                m.parameterTypes[2] == java.lang.Boolean.TYPE
        }?.apply { isAccessible = true }
        if (ke == null) {
            xp.log(Log.WARN, TAG, "$FEATURE_ID 未生效：j9.ke(long, i9, boolean) 未命中")
            return false
        }

        val clone: Method? = runCatching {
            msgClass.getDeclaredMethod("A1", msgClass).apply { isAccessible = true }
        }.getOrNull()
        val setMsgId: Method? = runCatching {
            Class.forName(CLASS_MSG_BASE, false, classLoader)
                .getDeclaredMethod("setMsgId", java.lang.Long.TYPE).apply { isAccessible = true }
        }.getOrNull()
        val insert: Method? = storage.declaredMethods.firstOrNull { m ->
            m.name == "Dc" && m.parameterTypes.size == 1 && m.parameterTypes[0] == msgClass
        }?.apply { isAccessible = true }
        HookLog.info(xp, TAG, "$FEATURE_ID 依赖就绪: clone=${clone != null} setMsgId=${setMsgId != null} insert=${insert != null}")

        val registered = runCatching {
            xp.hook(ke).setExceptionMode(ExceptionMode.PROTECTIVE).intercept { chain ->
                if (!HookPrefs.isEnabled(prefs, FEATURE_ID)) return@intercept chain.proceed()
                val msg = chain.args.getOrNull(1) ?: return@intercept chain.proceed()
                val type = runCatching { msg.javaClass.getMethod("getType").invoke(msg) as? Int }.getOrNull()
                if (type != TYPE_REVOKE_TEXT && type != TYPE_REVOKE_MEDIA) return@intercept chain.proceed()

                // 把宿主改写好的撤回提示作为新消息插入；原记录不覆盖。
                // 注意 setMsgId(J) 返回 void，Method.invoke 返回 null，
                // 不能用 ?: 判空（会把成功调用误判成「不可用」而跳过插入）。
                val inserted = runCatching {
                    val cloneMethod = clone ?: error("clone 不可用")
                    val setMsgIdMethod = setMsgId ?: error("setMsgId 不可用")
                    val insertMethod = insert ?: error("insert 不可用")
                    val copy = cloneMethod.invoke(null, msg) ?: error("clone 返回空")
                    setMsgIdMethod.invoke(copy, 0L)
                    val newId = insertMethod.invoke(chain.thisObject, copy)
                    HookLog.info(xp, TAG, "已保留原消息并插入撤回提示 (type=$type id=$newId)")
                }
                inserted.onFailure {
                    xp.log(Log.WARN, TAG,
                        "撤回提示插入失败（原消息仍保留）: ${it.javaClass.simpleName} ${it.message} / cause=${it.cause}")
                }
                0 // ke 返回 int；短路覆盖，原消息记录保持原样
            }
        }
        if (registered.isSuccess) {
            HookLog.info(xp, TAG, "$FEATURE_ID 已 hook $CLASS_STORAGE.ke")
            return true
        }
        xp.log(Log.WARN, TAG, "$FEATURE_ID hook 失败: ${registered.exceptionOrNull()?.message}")
        return false
    }
}
