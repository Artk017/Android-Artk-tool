package com.artk.tool

import android.app.Application
import com.artk.tool.core.AppLog
import com.artk.tool.core.ChargeInfoController
import com.artk.tool.core.ModulePrefs
import com.artk.tool.core.ThemePrefs
import com.artk.tool.ui.ThemeActivity

/**
 * 应用入口：尽早连接 libxposed service，让 app 侧开关写入 RemotePreferences
 * （Binder 通道，宿主侧可读），不依赖任何 world-readable 文件。
 */
class ArtkApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLog.i("ArtkApp", "Artk Tool 启动，初始化 libxposed 服务")
        ThemePrefs.applyNightMode(this)
        ModulePrefs.init(this)
        ChargeInfoController.init(this)
        com.artk.tool.core.SystemUpdateTasks.register(this)
    }
}
