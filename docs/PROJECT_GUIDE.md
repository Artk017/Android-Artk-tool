# 项目结构与维护指南

## 项目概况

Android Artk Tool 是面向 ColorOS / OPlus 的 LSPosed 模块。仓库由一个 Android 应用模块和一个 Python 逆向分析工具箱组成：应用负责设置界面与 Hook；`hooklab` 用于分析宿主 APK、定位 Hook 点并维护版本适配记录。

当前 Android 版本以 [`app/build.gradle.kts`](../app/build.gradle.kts) 为准：`0.5.0`（versionCode `15`），最低 Android API 31，使用 compileSdk 37.1、AGP 9.5.3、Kotlin Compose 插件 2.4.20 与 libxposed API 102。

## 目录职责

| 路径 | 职责 |
|---|---|
| `app/src/main/java/com/artk/tool/entry` | libxposed 模块入口；按包名和功能清单分派 Hook |
| `app/src/main/java/com/artk/tool/hook` | 按宿主应用或系统域放置 Hook 实现 |
| `app/src/main/java/com/artk/tool/core` | 功能目录、偏好读写、root/LSPosed 状态、探测、备份和运行状态等共享逻辑 |
| `app/src/main/java/com/artk/tool/ui` | Activity、Compose 页面和界面组件 |
| `app/src/main/java/com/artk/tool/update` | 更新检查、下载和更新提示 |
| `app/src/main/res` | Android 字符串、主题、图标和 XML 资源 |
| `app/src/main/resources/META-INF/xposed` | libxposed 模块声明与入口元数据 |
| `data/compat` | 随仓库共享的宿主版本兼容记录 |
| `data/version_db.json` | 兼容数据的合并索引/导出文件 |
| `hooklab/tools`、`hooklab/adapt.py` | APK 检索、反编译、差异比较和兼容数据命令 |
| `hooklab/version_db`、`hooklab/cloud` | 本地分析数据库及导出副本；修改时核对贡献指南中的同步流程 |
| `hooklab/reports` | 逆向分析产物与配置报告，体积较大且更新频繁 |
| `docs` | 项目说明、截图和维护文档 |
| `_ref`、`.workbuddy`、构建目录 | 本机参考材料、工作区数据或生成内容；不属于日常源码入口 |

## 关键数据流

1. UI 通过 `FeatureCatalog` 展示功能与状态，并经 `ModulePrefs` / `HookPrefs` 保存设置。
2. `ArtkEntry` 收到 libxposed 生命周期回调后，根据包名筛选已实现功能并调用对应 Hook。
3. Hook 从共享偏好读取启用状态；宿主版本变化时，使用 `hooklab` 定位实现差异，并将证据记录进兼容数据库。

新增功能通常涉及功能目录、设置 UI、Hook 实现、入口分派、资源字符串和宿主版本记录。改动时应检查这些位置之间的功能 ID、包名和开关键是否一致。

## 常用命令

```powershell
./gradlew.bat :app:assembleDebug
python hooklab/adapt.py help
python hooklab/tools/version_db_tool.py --help
```

APK 输出位于 `app/build/outputs/apk/`。Hook 验证需要安装模块并在目标设备的 LSPosed 作用域中检查；单纯构建成功不能证明宿主 Hook 点仍然有效。

## 当前整理建议

- 以构建脚本作为版本事实来源，避免 README 的版本号和功能数量手工漂移。
- `README.md` 中存在历史说明：提到旧 UI 路径、旧 API/入口描述、旧功能数量及旧路线图。逐段验证后再更新，避免把旧实测记录误当成当前行为。
- `README.en.md` 原先是通用模板占位内容，应与中文主说明保持一致的安装、构建和兼容边界。
- `hooklab` 同时保存原始版本库、导出副本和共享兼容记录；按 `hooklab/CONTRIBUTING.md` 约定维护并校验，避免只改其中一处。
- 目前没有明显的模块边界问题需要一次性大规模搬文件。后续可优先拆分超长入口分派和大 UI 文件，并为功能目录与资源字符串建立自动一致性检查。

