# Android Artk Tool

面向 **ColorOS / OPlus（OPPO / OnePlus / Realme）** 的 LSPosed 模块。
核验环境：OnePlus PJZ110（一加 13）/ Android 17 (SDK 37) / OPlusOS V17.0.0。

> 当前阶段：**功能开关界面（仅 UI）**。所有开关已可持久化，但尚未挂接任何 Hook 实现。
> 版本 `0.1.0`，`versionCode 1`。

## 更新通道

| 平台 | 仓库 |
|---|---|
| GitHub | https://github.com/Artk017/Android-Artk-tool |
| Gitee（国内） | https://gitee.com/artk01337/android-artk-tool |

应用内「检查更新」会同时请求两个平台的 Releases 接口（只读 GET，不携带任何凭据），
按语义化版本比较，任一平台更新即提示。两个平台互为备份。

## 功能清单（21 项）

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
| 18 | 移除“我的”页面推荐 | 软件商店 | 可写 |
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
| UI | Material 3 + RecyclerView | 不用 Compose，规避 AGP 9 内置 Kotlin 的插件冲突 |
| Xposed API | `libs/XposedBridgeAPI-82.jar` | `compileOnly`，**不打包**，运行时由 LSPosed 提供 |

## 目录结构

```
app/src/main/
├── AndroidManifest.xml          # xposedmodule/xposeddescription/xposedminversion/xposedscope
├── assets/xposed_init           # 入口类名：com.artk.tool.entry.ArtkEntry
├── java/com/artk/tool/
│   ├── core/                    # Feature 模型、21 项清单、开关持久化、设备信息
│   ├── entry/ArtkEntry.kt       # IXposedHookLoadPackage 入口（当前只读开关 + 记日志）
│   ├── ui/                      # MainActivity + 分组列表 Adapter
│   └── update/UpdateChecker.kt  # GitHub / Gitee 双源版本检查
└── res/                         # Material3 主题、布局、图标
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

在 LSPosed 管理器中启用模块 → 勾选作用域（`system` / `com.android.systemui` / `com.android.packageinstaller` / `com.android.settings` / `com.heytap.market` / `com.heytap.browser` / `com.android.launcher`）→ 重启对应进程或整机。

## 开关存储

- 文件：`/data/data/com.artk.tool/shared_prefs/artk_module_prefs.xml`
- 键名：`master_enabled`、`feature_<功能 id>`
- Hook 侧通过 `XSharedPreferences("com.artk.tool", "artk_module_prefs")` 读取，只读不写

## 路线图

- [x] 21 项功能开关 UI + 持久化
- [x] 双源更新检查
- [ ] SystemUI 组（1/2/4/6/7/9）Hook 实现
- [ ] system_server 组（3/8）实现
- [ ] 安装器组（10–13）实现
- [ ] 商店组（16–19）实现
- [ ] 设置 / 浏览器 / 桌面组（14/15/20/21）
- [ ] 开关变更后按作用域软重启宿主进程

## 免责

仅供个人设备系统增强使用。修改系统进程行为存在风险，请自行评估并在可回滚的前提下使用。
