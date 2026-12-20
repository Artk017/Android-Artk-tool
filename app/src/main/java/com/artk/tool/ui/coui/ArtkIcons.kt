package com.artk.tool.ui.coui

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.artk.tool.R

/**
 * Artk Tool 自有图标集：每个图标都按功能语义专门设计，不套用无关图标。
 * 与 CouiIcons 一样用 @Composable getter 读取 vector 资源。
 */
object ArtkIcons {
    val Home: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_home)
    val Apps: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_apps)
    val Search: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_search)
    val Settings: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_settings)
    val Scope: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_scope)
    val Scan: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_scan)
    val Optimize: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_optimize)
    val Copy: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_copy)
    val Palette: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_palette)
    val Language: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_language)
    val Contrast: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_contrast)
    val Block: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_block)
    val Tune: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_tune)
    val Chat: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_chat)
    val StatusBar: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_statusbar)
    val Flashlight: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_flashlight)
    val Store: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_store)
    val Browser: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_browser)
    val Module: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_module)
    val Update: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_update)
    val Log: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_log)
    val Battery: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_battery)
    val Info: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_info)
    val Sun: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_sun)
    val Plane: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_plane)
    val Bell: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_bell)
    val Volume: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_volume)
    val Export: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_export)
    val Import: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_import)
    val Lab: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_lab)
    val Shield: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_shield)
    val Install: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_install)
    val Wifi: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_wifi)
    // 底栏选中态实心图标（ColorOS 原厂：选中图标放大变实心）
    val HomeFilled: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_home_filled)
    val AppsFilled: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_apps_filled)
    val SearchFilled: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_search_filled)
    val SettingsFilled: ImageVector
        @Composable get() = ImageVector.vectorResource(R.drawable.ic_settings_filled)

}
