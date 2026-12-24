# Android Artk Tool

面向 **ColorOS / OPlus（OPPO / OnePlus / Realme）** 的 LSPosed 模块。
核验环境：OnePlus PJZ110（一加 13）/ Android 17 (SDK 37) / OPlusOS V17.0.0。

> 当前版本 **0.6.0**（`versionCode 16`）；版本号以 `app/build.gradle.kts` 为准。项目目录与维护说明见 [docs/PROJECT_GUIDE.md](docs/PROJECT_GUIDE.md)。
> 并新增「跳过安装允许」：点击 APK 后不再显示未知来源确认弹窗。
> 安装器现共五项功能：跳过安装允许、禁用启动 AppDetail、跳过 APK 扫描、
> 允许降级安装、显示更多安装包信息。
> 已接入 22 项功能的 Hook（蓝牙图标 / 高音量警告 / 回顶三档 / USB 对话框 / 充电瓦数 /
> 充电通知 / 音量键手电筒 / 移除旋转按钮 / 跳过安装允许 / 禁用 AppDetail / 跳过 APK 扫描 /
> 允许降级安装 / 显示更多安装包信息 / 移除开发者选项通知 / 移除启动页应用推荐 /
> 移除更新下载页推荐 / 移除「我的」页面推荐 / 默认展开更新列表 / 移除搜索页应用推荐 /
> 浏览器简洁模式 / 移除退出简洁模式按钮 / 移除主页快捷入口 / 移除搜索栏内容推荐 /
> 移除搜索页输入栏快捷项 / 关闭浏览器通知）。
> 「模块总开关」需 root 授权 + LSPosed 已启用双条件，位置在首页模块状态文字右侧；
> 关闭总开关后底栏只保留「首页 / 设置」。
> 手动杀掉并重开作用域应用（软件商店、浏览器等）也会自动记为已重启，不再残留「待重启」提示。

## 界面

| 授权后首页 | 功能 | 分类详情 |
|---|---|---|
| ![首页](docs/screenshots/home.png) | ![功能](docs/screenshots/features.png) | ![分类](docs/screenshots/category.png) |

| 未授权首页（降级） |
|---|
| ![未授权](docs/screenshots/home_no_root.png) |

| 搜索 | 设置 |
|---|---|
| ![搜索](docs/screenshots/search.png) | ![设置](docs/screenshots/settings.png) |

设计要点：

- 浅灰背景 `#F3F4F6` + 白色 20dp 圆角卡片，无阴影，靠留白分层
- 底部悬浮胶囊导航（首页 / 功能 / 搜索 / 设置），选中项蓝色高亮
- 页面标题 30sp 加粗左对齐；行标题 17sp，说明 12.5sp 灰
- 状态栏图标强制深色（`windowLightStatusBar=true`），浅色背景下不刺眼也不发虚
- 分类行 = 彩色圆角方形图标（彩色底 + 白色字形）+ 标题 + 功能摘要 + 箭头
- 开关使用 Material 3 `MaterialSwitch`，开启态为强调色 `#2B7DE9`
- 底部导航为 **Compose 组件**（`ui/compose/LiquidGlassBottomBar.kt`）：**纯图标、无文字**，
  高度 **56dp**、圆角 28dp、每项 **44×44dp**、图标 23dp，胶囊宽度随可见项数自适应（不铺满屏幕）
- 玻璃质感六层叠加：**背景采样层**（`ui/widget/GlassBackdropView`，把页面内容画进胶囊后
  38dp 高斯模糊，边缘再用 AGSL 着色器把采样坐标向中心收缩做**折射**）→ 低 alpha 主题染色 →
  顶部镜面高光带 → 径向暗角 → 内侧暗晕 → 1.4dp 高光描边，外加 18dp 外投影
- 选中高光：**与底栏同一套玻璃材质**的方形高光（squircle），
  圆角在「界面设置」里可调（0% 直角 ~ 50% 正圆，默认 32%），与图标严格居中对齐
- 动效：指示器 `spring(dampingRatio 0.45, StiffnessLow)` 滑动带轻微过冲；切换瞬间横向拉伸再回落；
  按下图标 `scale 0.80` 弹簧回弹；页面切换 `setCustomAnimations` 淡入 + 0.985→1 缩放 + 2% 位移

## 界面设置

「设置 → 界面设置」分「外观」「底栏」两组，写入 SharedPreferences 后主界面通过监听即时重组：

| 项 | 范围 | 说明 |
|---|---|---|
| 主题颜色 | 跟随系统 / 浅色 / 深色 | 写入 `Configuration.uiMode`，切换即时生效（含跨页同步） |
| 主题风格 | 6 套强调色 | 科技蓝 / 翡翠绿 / 暖阳橙 / 雅致紫 / 玫瑰红 / 石墨灰，切换后重载界面 |
| 底栏四角弧度 | 0% ~ 50% | 50 为全圆胶囊（默认），0 为直角矩形 |
| 底栏选中高光四角弧度 | 0% ~ 50% | 0 为直角，50 为正圆，默认 32% |
| 底栏整体缩放 | 80% ~ 120% | 只影响绘制比例，不改变布局占位 |

「重置」把底栏三项与主题风格一并恢复默认。

## 性能

- 玻璃绘制走 `drawWithCache`：Path / Paint / 模糊遮罩只在尺寸变化时重建，绘制阶段零分配
- 背景采样层按 **120ms 轮询**刷新，不每帧重放整页 displaylist；实测滚动 272 帧 0 jank
  （50/90/95 分位 5ms，99 分位 6ms）
- 列表状态走快照（`FeatureRowAdapter.snapshot`）：滚动时零 Binder 往返
- Hook 侧开关读取走 `HookPrefs` 的 500ms TTL 快照，高频方法（蓝牙状态、充电动画）基本不 IPC
- 底栏容器预留 76dp（含 120% 缩放余量），避免 `scale` 后触发额外裁剪层
- 列表 `setHasFixedSize(true)`；搜索输入 180ms 去抖，避免每次按键重建列表
- 界面设置通过 `OnSharedPreferenceChangeListener` 只更新对应 Compose state，不重建 Activity
- 图标双态：**选中=实心+蓝色，未选中=线框+灰色**

## Root 权限（重要）

本模块必须运行在已 root 且装了 LSPosed 的设备上，因此应用加了 root 门禁：

| 环节 | 行为 |
|---|---|
| 进页面 | 只做**只读探测**：查找 `su` 路径 + 查询已安装的 root 管理器包（`<queries>` 声明），**不执行任何命令** |
| 授权 | 仅当用户点「检测 root 授权（会请求 su）」并在确认弹窗点「立即检测」时，才发起一次 `su -c id`，由 KernelSU / Magisk 弹框，**是否给由你决定** |
| 未授权 | **界面降级**：底栏只留「首页/设置」，首页只显示 Root 权限卡片（设备信息、模块状态、总开关、支持开发全部隐藏） |
| 未授权 | 若从其它入口进入功能页，所有开关禁用并提示 |
| 已授权 | Root 卡片隐藏，设备信息 / 模块状态恢复；底栏是否补齐「功能/搜索」还要看 LSPosed 与总开关；`root_verified` 记入 SharedPreferences |
| 总开关 | 仅当 **root 已授权 + LSPosed 已启用本模块** 同时满足才显示，就放在首页「模块已启用」文字右边；不再单独占一张卡片，也没有「打开 LSPosed」按钮 |
| 底栏联动 | 「功能 / 搜索」= root 已授权 && LSPosed 已启用 && 总开关打开；关掉总开关时若停在功能页会自动回到首页，改动即时生效无需重启 |
| 功能开关 | 总开关关闭时全部禁用（Hook 侧 `ModulePrefs.enabledIds()` 也返回空集） |
| 模块状态 | 直接读 LSPosed 配置库判断，**不依赖把模块自身加入作用域**（LSPosed 不允许这么做） |
| 开机偶发失败 | 刚重启时 su / LSPosed 库可能未就绪，复制配置会重试 3 次；失败状态只缓存 2 秒，首页随后自动重测恢复 |
| 日志页 | 底栏「日志」记录 root 检测、su 命令、LSPosed 复制/解析、开关变化、重启命令等，支持一键复制，便于排查开机偶发问题 |
| 卸载 root | 下次进页面探测不到 su 时自动作废历史授权记录 |

> 应用不会在启动、切页、点开关时自行提权；`su` 只由上面那一次显式点击发起。

## 更新通道

| 平台 | 仓库 |
|---|---|
| GitHub | https://github.com/Artk017/Android-Artk-tool |
| Gitee（国内） | https://gitee.com/artk01337/android-artk-tool |

应用内「设置 → 检查更新」会同时请求两个平台的 Releases 接口（只读 GET，不携带任何凭据），
按语义化版本比较，任一平台更新即提示。两个平台互为备份。

## 功能清单（28 项 / 8 个分类）

数据来源：`_ref/00-功能清单-总索引.md` 的可行性论证结果。本仓库不含该逆向材料。

> 下表的「状态」是**反编译可行性结论**；当前 28 项功能在应用内均已接入实现（Hook 或免注入 root），
> 开关可直接切换：未连接蓝牙时隐藏图标、禁用高音量警告通知、点击状态栏返回顶部模式、
> 充电组件强制显示瓦数、移除 USB 连接对话框、通知栏显示充电信息、音量键控制手电筒、
> 移除旋转屏幕按钮、跳过安装允许、禁用启动 AppDetail、跳过 APK 扫描、允许降级安装、
> 显示更多安装包信息、移除开发者选项通知、移除启动页应用推荐、移除更新下载页推荐、
> 移除「我的」页面推荐、默认展开更新列表、移除搜索页应用推荐、浏览器简洁模式、
> 移除退出简洁模式按钮、移除主页快捷入口、移除搜索栏内容推荐、移除搜索页输入栏快捷项、
> 关闭浏览器通知。

> 下表是早期可行性论证快照（28 项）。应用内当前的分类与展示名以 `app/src/main/java/com/artk/tool/core/FeatureCatalog.kt` 的命名规范为准。

| # | 功能 | 作用进程 | 状态 |
|---|---|---|---|
| 1 | 未连接蓝牙时隐藏图标 | SystemUI | 可写 |
| 2 | 禁用高音量警告通知 | SystemUI | 可写 |
| 3 | 点击状态栏返回顶部模式 | system_server | 可写（未核验） |
| 4 | 充电组件显示实际充电技术 | SystemUI | 可写 |
| 5 | 替换充电技术绘制样式 | SystemUI | 不适用（V17 无入口） |
| 6 | 充电组件强制显示瓦数 | SystemUI | 可写 |
| 7 | 音量键控制手电筒 | system_server | 可写 |
| 8 | 移除旋转屏幕按钮 | SystemUI | 可写 |
| 9 | 跳过安装允许 | 安装器 | 可写 |
| 10 | 禁用启动 AppDetail | 安装器 | 可写 |
| 11 | 跳过 APK 扫描 | 安装器 | 可写 |
| 12 | 允许降级安装 | 安装器 | 可写 |
| 13 | 显示更多安装包信息 | 安装器 | 可写 |
| 14 | 应用详情显示包名 | 设置 | 可写 |
| 15 | 应用详情显示首次安装时间 | 设置 | 可写 |
| 16 | 移除商店启动页应用推荐 | 软件商店 | 可写 |
| 17 | 移除更新下载页推荐 | 软件商店 | 可写 |
| 18 | 移除「我的」页面推荐 | 软件商店 | 可写 |
| 19 | 默认展开更新列表 | 软件商店 | 可写 |
| 20 | 浏览器简洁模式 | 浏览器 | 免注入 |
| 21 | 强制启用最近任务内存显示 | 桌面 | 仅模块 |
| 22 | 移除开发者选项通知 | SystemUI | 可写 |
| 23 | 移除搜索页应用推荐 | 软件商店 | 可写 |
| 24 | 移除退出简洁模式按钮 | 浏览器 | 可写 |
| 25 | 移除主页快捷入口 | 浏览器 | 可写 |
| 26 | 移除搜索栏内容推荐 | 浏览器 | 可写 |
| 27 | 移除搜索页输入栏快捷项 | 浏览器 | 可写 |
| 28 | 关闭浏览器通知 | 浏览器 | 免注入 |

## 技术栈

| 项 | 版本 | 说明 |
|---|---|---|
| AGP | 9.5.3 | AGP 9 **内置 Kotlin**，不可再 apply `org.jetbrains.kotlin.android` |
| Gradle | 9.6.0 | wrapper 已固定 |
| JDK | 21 | AGP 9 要求 17+ |
| compileSdk / targetSdk | 37 | 对齐核验机 Android 17 |
| minSdk | 29 | 覆盖到 ColorOS 11 |
| UI | Material 3 + Fragment + RecyclerView | 页面层保持 View 体系 |
| 底栏 | **Jetpack Compose 1.9.x** | 仅底栏用 Compose（`ComposeView` 嵌入），实现液态玻璃质感 |
| Compose 编译器 | `org.jetbrains.kotlin.plugin.compose:2.2.10` | AGP 9 内置 Kotlin 下**必须**显式声明，`buildFeatures.compose = true` |
| Compose BOM | `2025.09.00` | BOM `2026.12.00` 要求 compileSdk ≥37.1，本机平台是 37.0，故锁 2025.09 |
| Xposed API | `io.github.libxposed:api:102.0.0` + `service:102.0.0` | API `compileOnly` 不打包，service 打进 APK 提供 RemotePreferences 通道 |

## 目录结构

```
app/src/main/
├── AndroidManifest.xml          # xposedmodule / xposeddescription / xposedminversion / xposedscope
├── assets/xposed_init           # 入口类名：com.artk.tool.entry.ArtkEntry
├── java/com/artk/tool/
│   ├── core/                    # Feature 模型、24 项清单、开关持久化、设备信息、模块状态探测
│   ├── entry/ArtkEntry.kt       # IXposedHookLoadPackage 入口（当前只读开关 + 记日志）
│   ├── ui/                      # MainActivity + 4 个页面 + 分类详情 + 行适配器
│   └── update/                  # GitHub / Gitee 双源检查 + 对话框
└── res/                         # Material3 主题、卡片布局、矢量图标、启动图标
```

## 构建

```bash
export JAVA_HOME="/c/Program Files/BellSoft/LibericaJDK-21"
export ANDROID_HOME="$LOCALAPPDATA/Android/Sdk"
./gradlew :app:assembleDebug
# 产物 app/build/outputs/apk/debug/app-debug.apk
```

## 安装与激活

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
# ColorOS 若报 Failure [-99]，走 root 通道：
adb push app-debug.apk /data/local/tmp/ && adb shell su -c 'pm install -r -g /data/local/tmp/app-debug.apk'
```

LSPosed 管理器 → 启用模块 → 勾选作用域（`system`、`com.android.systemui`、`com.android.packageinstaller`、
`com.android.settings`、`com.heytap.market`、`com.heytap.browser`、`com.android.launcher`、`com.artk.tool`）
→ 重启对应进程或整机。

> **注意**：LSPosed 的作用域里不能（也不需要）勾选模块自身 `com.artk.tool`。
> 首页的「模块已启用 / 未启用」改为直接读取 LSPosed 配置库判断：
> `/data/adb/lspd/config/modules_config.db` 的 `modules_state.enabled` 与 `scope` 表
> （需 root，读取前在应用私有目录做副本，结果缓存 30 秒）。

## 开关存储（libxposed API 102）

- 存储：`RemotePreferences` Binder 通道，由 LSPosed 管理，app 侧 `XposedService.getRemotePreferences()`、
  Hook 侧 `XposedInterface.getRemotePreferences()` 读写同一份数据，**不依赖任何 world-readable 文件**。
- 键名：`master_enabled`、`feature_<功能 id>`；多选模式功能存字符串下标（0=默认/1=禁用/2=移除白名单限制）
- 迁移原因：legacy `XSharedPreferences` 在本机（Android 17 / ColorOS / KernelSU）宿主里 `canRead=false`；
  而 nsp（`xposedsharedprefs=true`）会触发 LSPosed 2.2+ 的「使用了已废弃且即将移除的功能」警告。
  libxposed API 102 可同时解决这两个问题：模块列表显示 **API 102**，无废弃警告。
- 入口声明：`META-INF/xposed/{java_init.list,module.prop,scope.list}`，不再使用 `assets/xposed_init`
  和 manifest 的 `xposedmodule/xposedminversion/xposedsharedprefs` 元数据。
- 服务 Provider：manifest 声明 `io.github.libxposed.service.XposedProvider`（authority `com.artk.tool.XposedService`）。
- legacy 与 modern API 不可混用：全部 Hook 已改为 `hook(m).intercept { chain -> ... }` 拦截链模型。

## 已实现的 Hook

| 功能 | 宿主 | Hook 点 | 生效 |
|---|---|---|---|
| 未连接蓝牙时隐藏图标 | SystemUI | `OplusPhoneStatusBarPolicyExImpl.updateBluetooth$1()` before | 开关即时 |
| 禁用高音量警告通知 | SystemUI | `OplusPowerUI.start()` after → 注销 `mVolumeReceiver` | 需重启 SystemUI |
| 点击状态栏返回顶部模式 | system_server | `OplusScrollToTopRusHelper.isInWhiteList()` before 改返回值 | 需重启系统 |
| 移除 USB 连接对话框 | SystemUI | `UsbService.showUsbDialog(boolean)` before → 强制 `onUsbSelect(1)`+`changeUsbConfig(1,ctx)` 并短路 | 需重启 SystemUI |

移除 USB 连接对话框（设置键 `remove_usb_connect_dialog`）：
插入 USB 后不再弹模式选择框，静默切到文件传输（MTP）；3 秒内重复触发做节流。
本机 V17 实测类名为 `com.oplus.systemui.usb.UsbService`，`showUsbDialog(boolean)`、
`mNeedShowUsbDialog`、`onUsbSelect(int)`、`changeUsbConfig(int, Context)` 均存在；
另有 `onUsbConnected` / `updateUsbNotification` 兜底路径应对版本差异。

模式选择对话框采用单选列表：点选即生效并关闭，选项为「默认 / 禁用 / 移除白名单限制」，
摘要按 `当前模式: X / 需要重启系统` 显示。

## 路线图

- [x] 25 项功能开关 UI + 持久化
- [x] 双源更新检查
- [x] 界面视觉重做
- [x] SystemUI / system_server 组（1/2/3/7/8）Hook 实现
- [x] 安装器组（9–13）Hook 实现
- [x] 商店组（16–19、23）Hook 实现
- [ ] 设置 / 浏览器 / 桌面组（13/14/19/20）
- [ ] 开关变更后按作用域软重启宿主进程

## 免责

仅供个人设备系统增强使用。修改系统进程行为存在风险，请自行评估并在可回滚的前提下使用。
