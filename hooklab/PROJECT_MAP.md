# Hooklab 项目索引

## 项目定位

Hooklab 是 Android APK 逆向与 Hook 版本适配工作区。主要工作是从 APK 的 DEX 索引快速找到类、方法和字符串，按需反编译，再把实际验证的 Hook 结论记录到版本数据库。它同时包含设备抓包、UI 标记点击和市场版本锚点扫描等辅助工具。

## 推荐工作流

1. `python adapt.py pull <package>` 从设备拉取 APK；若应用是 split APK，需注意当前入口只拉取一个 APK 路径。
2. 优先用 `python adapt.py grep <apk> <string>` 或 `find` 定位字符串、类和方法。
3. 有旧 APK 时用 `diff`；需要读方法体时用 `one`，最后才跑 `full`。
4. 在设备的 LSPosed 日志和功能表现中确认结果。
5. 将结论写进 `version_db/<package>/<version>.json`，用 `python adapt.py export` 更新 `cloud/` 和合并备份。

## 目录索引

| 路径 | 用途 |
|---|---|
| `adapt.py` | 简化入口，转发到 `tools/` 中的脚本 |
| `tools/fast_dex.py` | 读取 DEX 方法索引，不做反编译 |
| `tools/dex_grep.py` | 搜索 DEX 字符串、类名和方法名 |
| `tools/hook_diff.py` | 对比两个 APK 的类/方法签名 |
| `tools/decompile_one.py` | 指定类反编译 |
| `tools/decompile.py` | JADX 全量反编译、APKTool 解包、工具检查 |
| `tools/scan_all.py` | 并行扫描多个 APK |
| `tools/verify_hookpoints.py` | 用 JADX 源码检查类和方法是否存在 |
| `tools/version_db_tool.py` | 版本记录查询、导入、导出 |
| `tools/anchor_test.py` | 下载/检查商店 APK 的静态锚点命中情况 |
| `tools/adb_mark.py` | 通过 Debug UI 标记查找或点击设备界面控件 |
| `version_db/<package>/<version>.json` | 本地单版本记录，编辑来源 |
| `cloud/index.json`、`cloud/<package>/<version>.json` | App 可按包和版本下载的导出数据 |
| `version_db/version_db_export.json` | 合并版归档/兼容备份 |
| `examples/`、`templates/` | 示例 Hook 点和版本记录模板 |
| `apks/` | 本地 APK 输入目录，不提交 APK |
| `reports/` | DEX 搜索、反编译和扫描输出 |

## 数据现状

- 本地版本库包含 11 条单版本记录；`com.oplus.pantanal.ums` 和 `mark.via` 被 `version_db_tool.py` 明确列为归档包，不导出到云端。
- `cloud/index.json` 当前列出 6 个包、9 个版本文件。
- `apks/` 和 `reports/` 目录当前没有文件。父仓库工作树同时显示大量已跟踪 `reports/` 文件处于删除状态；本次整理没有恢复或删除这些文件。
- 云端导出使用 `cloud/<package>/<version>.json`。此前导入器与文档按扁平 `<package>.json` 处理，现已修正导入器以识别当前目录结构、旧式包聚合文件和单版本 JSON。

## 常用命令

```powershell
python adapt.py status
python adapt.py pull com.heytap.browser
python adapt.py grep apks\com.heytap.browser_40.10.27.1.apk noforwards
python adapt.py find apks\com.heytap.browser_40.10.27.1.apk TitleBarHome
python adapt.py one apks\com.heytap.browser_40.10.27.1.apk com.heytap.browser.home.TitleBarHome
python adapt.py diff apks\old.apk apks\new.apk TitleBarHome
python adapt.py export
python tools\version_db_tool.py import cloud
```

`anchor_test.py fetch` 会联网下载 APK；默认在锚点扫描后删除下载文件，保留文件需加 `--keep-apk`。`adb_mark.py tap` 会实际向连接设备发送点击。
