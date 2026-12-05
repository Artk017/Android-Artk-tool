# Android Artk Tool

面向 **ColorOS / OPlus（OPPO / OnePlus / Realme）** 的 LSPosed 模块。
核验环境：OnePlus PJZ110（一加 13）/ Android 17 (SDK 37) / OPlusOS V17.0.0。

> 当前版本 **0.3.0**（`versionCode 6`）：底栏改为 **Compose 实现**（自绘液态玻璃：竖向白渐变 +
> 顶部高光描边 + 极淡柔和投影），结构参数与 LuckyTool 源码一致；「模块总开关」需 root 授权 + LSPosed 已启用
> 双条件。仍未挂接任何 Hook 实现。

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
- 底部导航为 **Compose 组件**（`ui/compose/LiquidGlassBottomBar.kt`），参数取自 LuckyTool 反编译源码
  `LiquidGlassBottomBarKt`：高度 **60dp**、圆角 30dp（CircleShape）、每项 **48×48dp**、图标 22dp、标签 10sp、
  选中指示器 `primary@15%` 圆形（颜色过渡动画）、**全宽 + 内容居中**（对应源码 `(maxWidth - n*48 - 8)/2` 留白算法）
- 玻璃质感 = 竖向白色渐变（0.92→0.70）+ 顶部高光描边（0.8dp 渐变）+ 极淡 ambient/spot 阴影，
  **不使用 Android elevation 系统阴影**（偏灰偏硬）；背景为纯色时不启用 backdrop blur（模糊纯色无收益）
- 图标双态：**选中=实心+蓝色，未选中=线框+灰色**

## Root 权限（重要）

本模块必须运行在已 root 且装了 LSPosed 的设备上，因此应用加了 root 门禁：

| 环节 | 行为 |
|---|---|
| 进页面 | 只做**只读探测**：查找 `su` 路径 + 查询已安装的 root 管理器包（`<queries>` 声明），**不执行任何命令** |
| 授权 | 仅当用户点「检测 root 授权（会请求 su）」并在确认弹窗点「立即检测」时，才发起一次 `su -c id`，由 KernelSU / Magisk 弹框，**是否给由你决定** |
| 未授权 | **界面降级**：底栏只留「首页/设置」，首页只显示 Root 权限卡片（设备信息、模块状态、总开关、支持开发全部隐藏） |
| 未授权 | 若从其它入口进入功能页，所有开关禁用并提示 |
| 已授权 | Root 卡片隐藏，设备信息 / 模块状态恢复，底栏补齐「功能/搜索」；`root_verified` 记入 SharedPreferences |
| 总开关 | 仅当 **root 已授权 + LSPosed 已启用本模块** 同时满足才显示；缺 LSPosed 激活时该卡片整块隐藏，功能开关也一并禁用 |
| 卸载 root | 下次进页面探测不到 su 时自动作废历史授权记录 |

> 应用不会在启动、切页、点开关时自行提权；`su` 只由上面那一次显式点击发起。

## 更新通道

| 平台 | 仓库 |
|---|---|
| GitHub | https://github.com/Artk017/Android-Artk-tool |
| Gitee（国内） | https://gitee.com/artk01337/android-artk-tool |

应用内「设置 → 检查更新」会同时请求两个平台的 Releases 接口（只读 GET，不携带任何凭据），
按语义化版本比较，任一平台更新即提示。两个平台互为备份。

## 功能清单（21 项 / 8 个分类）

数据来源：`_ref/00-功能清单-总索引.md` 的可行性论证结果。本仓库不含该逆向材料。

| # | 功能 | 作用进程 | 状态 |
|---|---|---|---|
| 1 | 未连接蓝牙时隐藏图标 | SystemUI | 可写 |
| 2 | 禁用高音量警告通知 | SystemUI | 可写 |
| 3 | 点击状态栏返回顶部模式 | system_server | 可写（未核验） |
| 4 | 充电组件显示实际充电技术 | SystemUI | 可写 |
| 5 | 替换充电技术绘制样式 | SystemUI | 不适用（V17 无入口） |
| 6 | 充电组件强制显示瓦数 | SystemUI | 可写 |
| 7 | 开关手电筒自动息屏 | SystemUI | 可写 |
| 8 | 音量键控制手电筒 | system_server | 可写 |
| 9 | 移除旋转屏幕按钮 | SystemUI | 可写 |
| 10 | 禁用启动 AppDetail | 安装器 | 待取证 |
| 11 | 跳过 APK 扫描 | 安装器 | 可写 |
| 12 | 允许降级安装 | 安装器 | 可写 |
| 13 | 显示更多安装包信息 | 安装器 | 可写 |
| 14 | 应用详情显示包名 | 设置 | 可写 |
| 15 | 应用详情显示首次安装时间 | 设置 | 可写 |
| 16 | 移除商店启动页应用推荐 | 软件商店 | 可写 |
| 17 | 移除更新下载页推荐 | 软件商店 | 待取证 |
| 18 | 移除「我的」页面推荐 | 软件商店 | 可写 |
| 19 | 默认展开更新列表 | 软件商店 | 待取证 |
| 20 | 浏览器简洁模式 | 浏览器 | 免注入 |
| 21 | 强制启用最近任务内存显示 | 桌面 | 仅模块 |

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
| Xposed API | `libs/XposedBridgeAPI-82.jar` | `compileOnly`，**不打包**，运行时由 LSPosed 提供 |

## 目录结构

```
app/src/main/
├── AndroidManifest.xml          # xposedmodule / xposeddescription / xposedminversion / xposedscope
├── assets/xposed_init           # 入口类名：com.artk.tool.entry.ArtkEntry
├── java/com/artk/tool/
│   ├── core/                    # Feature 模型、21 项清单、开关持久化、设备信息、模块状态探测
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

> 把 `com.artk.tool` 也勾上后，首页会自动从「模块未激活」变为「模块已激活」，
> 因为该状态是通过本进程能否加载 `XposedBridge` 真实判定的。

## 开关存储

- 文件：`/data/data/com.artk.tool/shared_prefs/artk_module_prefs.xml`
- 键名：`master_enabled`、`feature_<功能 id>`
- Hook 侧通过 `XSharedPreferences("com.artk.tool", "artk_module_prefs")` 读取，只读不写

## 路线图

- [x] 21 项功能开关 UI + 持久化
- [x] 双源更新检查
- [x] 界面视觉重做（对齐 LuckyTool）
- [ ] SystemUI 组（1/2/4/6/7/9）Hook 实现
- [ ] system_server 组（3/8）实现
- [ ] 安装器组（10–13）实现
- [ ] 商店组（16–19）实现
- [ ] 设置 / 浏览器 / 桌面组（14/15/20/21）
- [ ] 开关变更后按作用域软重启宿主进程

## 免责

仅供个人设备系统增强使用。修改系统进程行为存在风险，请自行评估并在可回滚的前提下使用。
