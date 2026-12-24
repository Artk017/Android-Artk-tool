package com.artk.tool.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.RunGate
import com.artk.tool.ui.coui.ArtkRoot

/**
 * 唯一 Activity：全部界面由 COUI-Kit Compose 组件构成。
 *
 * 本模块只面向 ColorOS 17，UI 层不再使用任何传统 View / Fragment / 自制玻璃控件，
 * 也不再有多 Activity 导航；页面切换在 [ArtkRoot] 的导航栈内完成。
 * 保留 [ThemeActivity] 作为基类仅用于主题与语言的 Configuration 处理。
 *
 * 模块激活状态参照 LuckyTool：以 libxposed 服务连接（ModulePrefs.isRemoteReady）为准，
 * 由 ArtkApp 注册的 XposedServiceHelper 回调驱动，不再跑 su 读 LSPosed 数据库。
 */
class MainActivity : ThemeActivity() {

    private val readyCallback: (Boolean) -> Unit = { RunGate.notifyStateChanged(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 12+ 系统开屏：首帧就绪后让图标轻微放大并柔和淡出，衔接 Compose 首页。
        splashScreen.setOnExitAnimationListener { splash ->
            val animator = splash.iconView?.animate()
            if (animator == null) {
                splash.remove()
            } else {
                animator.scaleX(1.12f)
                    .scaleY(1.12f)
                    .alpha(0f)
                    .setDuration(240L)
                    .withEndAction { splash.remove() }
                    .start()
            }
        }
        ModulePrefs.mirrorForHook(this)
        setContent { ArtkRoot() }
        // 服务连接/断开时广播刷新 UI（连接是在 ArtkApp 里异步完成的，可能晚于本 Activity）
        ModulePrefs.addOnReadyCallback(readyCallback)
    }

    override fun onDestroy() {
        ModulePrefs.removeOnReadyCallback(readyCallback)
        super.onDestroy()
    }
}
