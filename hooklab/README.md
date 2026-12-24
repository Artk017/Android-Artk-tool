# hooklab — 逆向分析与版本适配工具箱

> **导航入口**：第一次进入先看 [PROJECT_MAP.md](PROJECT_MAP.md) 了解当前目录和数据状态；按流程做适配看本文件；贡献版本结论看 [CONTRIBUTING.md](CONTRIBUTING.md)；反复踩坑看 [EXPERIENCE.md](EXPERIENCE.md)。

> **定位：不只用于软件更新适配。任何关于软件逆向、反编译、Hook 点定位的操作都在这里做，缺什么工具就补什么。**
>
> 两个核心场景：
> 1. **版本适配**：宿主 App 更新后类名/方法名被 R8 重新混淆，Hook 失效 → 秒级定位变化
> 2. **新功能逆向**：给任意 App 加新功能（如 Telegram 解除转发限制）→ 从反编译到 Hook 点验证的完整工具链
>
> 目标：优先秒级定位（dex 索引/单类反编译），全量反编译只作最后手段且已做多核、缓存、按 dex 并行优化，把结论沉淀成团队共享的版本数据库。

## 工具箱能力一览

| 场景 | 用什么 |
|---|---|
| 查某个类的方法名/签名 | `fast_dex.py`（秒级，不反编译） |
| 查字符串/标志在不在 dex 里 | `dex_grep.py`（**0.2 秒**，不再为 grep 一个字符串全量反编译） |
| 对比两个版本改了什么 | `hook_diff.py` |
| 批量扫多个 APK | `scan_all.py`（多进程并行） |
| 看方法体逻辑（★快） | `decompile_one.py` 单类/批量反编译，**多类并行**，典型 5-11 秒 |
| 看方法体逻辑（全量） | `decompile.py jadx <APK> --fast` / `--split`，多核 + 缓存（最后手段） |
| 改 smali / 资源 / 重打包 | `decompile.py apktool <APK>` |
| 检查反编译工具 | `decompile.py check`（本机已装 JADX 1.5.7 / Apktool 3.0.3 / Java 21） |

> `decompile.py class` 的关键字按 dex 类名匹配（`Lcom/foo/Bar;`），
> 用简单类名（如 `SplashDtoV4`）或 `/` 分隔的路径（如 `cdo/splash/dto`）都能命中，
> 用 `.` 分隔的完整包名会匹配不上。
| 找某个字符串/标志在哪检查 | `grep` jadx 输出（如 `noforwards` → 定位到限制判定） |
| 验证 Hook 点 | 实机 LSPosed 日志 + 版本数据库 |
| 沉淀结论 | `version_db_tool.py export` → 上传 `data/compat/` |

---

## 1. 快速上手（5 分钟）

### 1.0 最简入口（推荐新手）

不想记每个工具的参数？用 `adapt.py`：

```bash
python adapt.py status              # 当前有哪些异常 Hook 点
python adapt.py pull com.heytap.browser    # 从手机抓 APK 到 apks/
python adapt.py find apks/xxx.apk TitleBarHome    # 查方法名
python adapt.py grep apks/xxx.apk noforwards     # 查 dex 字符串常量（0.2 秒）
python adapt.py one apks/xxx.apk com.xxx.TheClass # 单类看方法体
python adapt.py full apks/xxx.apk --fast          # 全量反编译（已优化）
python adapt.py diff old.apk new.apk TitleBarHome # 对比版本
python adapt.py export              # 导出数据库供上传
python adapt.py help                # 看全部命令
```

底层还是调用第 2 节的工具，只是参数更短。

### 1.1 环境要求

- Python 3.8+（已验证 3.13）
- 无需安装第三方库，全部标准库
- 手机 adb 可用（只在"抓当前版本 APK"时需要）

### 1.2 三分钟流程

假设浏览器更新后，`移除搜索栏内容推荐` 失效了：

```bash
cd "D:\download\Artk Projects\Android Artk tool\hooklab"

# ① 从手机抓当前版本 APK（2 秒）
adb shell pm path com.heytap.browser | sed 's/package://'
adb pull <上面输出的路径> apks/browser_new.apk

# ② 秒级查目标类的方法名（3.8 秒，对比 jadx 4 分钟）
python tools/fast_dex.py apks/browser_new.apk TitleBarHome

#   输出里找目标方法：
#   Z j0()        ← Z=boolean，就是热词判定（旧版叫 i0）

# ③ 有新旧两个版本？直接看差异（2.4 秒）
python tools/hook_diff.py apks/browser_old.apk apks/browser_new.apk TitleBarHome
#   ❌ 消失: i0()  →  ✅ 候选: j0()   [同签名: boolean 无参]

# ④ 改 Hook：优先用「特征定位」，实在不行才加方法名候选（见第 3 节）

# ⑤ 验证并记录到版本数据库
python tools/version_db_tool.py show com.heytap.browser
python tools/version_db_tool.py export
```

### 1.3 一句话记住

> **先 fast_dex 看方法名，能特征定位就别写死名字，验证完记进 version_db。**

---

## 2. 工具清单

| 工具 | 做什么 | 耗时 | 什么时候用 |
|---|---|---|---|
| `fast_dex.py` | 从 APK 提取指定类的方法名+签名 | 1-4 秒 | **最常用**。想知道"当前版本这个方法叫什么" |
| `dex_grep.py` | 直接读 dex 字符串表/类名/方法名做关键字检索 | 0.2 秒 | **找字符串/标志**，替代「全量反编译再 grep」 |
| `decompile_one.py` | 单类/批量类反编译，多类并行 | 5-11 秒 | 需要看方法体逻辑 |
| `decompile.py jadx` | 全量反编译（16 线程 + 精简输出 + 缓存 + `--fast`/`--split`） | 见下方基准 | 确实要 grep 方法体或看整体结构 |
| `hook_diff.py` | 对比两个版本的方法差异 | 2-5 秒 | 有旧版 APK 时，直接看出改名/新增/消失 |
| `scan_all.py` | 并行批量扫描多个 APK | 按 APK 数 | 一次要查几十个包；电脑性能好就调 `-j 8` |
| `verify_hookpoints.py` | 从 jadx 源码验证类/方法真实存在 | 秒级 | 需要确认反编译结果里的签名 |
| `anchor_test.py` | 静态锚点命中率测试 | 秒级/包 | 验证 dex 里字符串锚点是否还在 |
| `version_db_tool.py` | 版本数据库查询/导出/导入 | 秒级 | 查"这个版本哪些 Hook 点有问题" |

**全量反编译基准（LuckyTool 6MB / 16 核实测）**：

| 方式 | 耗时 |
|---|---|
| 旧 `-j 4` 默认参数 | 16.9s |
| 新 `--fast`（16 线程 + `--no-debug-info` + 精简输出） | 7.9s（约 2.1×） |
| 同一 APK 再次执行（缓存命中） | 0.2s |
| `dex_grep.py` 查一个字符串 | 0.16s |

所有工具都支持 `python tools/xxx.py --help`（或直接运行看顶部文档）。

---

## 3. 核心方法论：三层递进（重要）

### 第 1 层：特征定位 —— 最优，一劳永逸

**不要写死混淆名。用「不随版本变化的属性」在运行时定位。**

真实案例（浏览器热词判定方法，旧版 `i0()` → 新版 `j0()`）：

```kotlin
// ❌ 错误：写死方法名
val m = clazz.getDeclaredMethod("i0")

// ✅ 正确：用稳定特征
// 特征是「TitleBarHome 的 abstract boolean 无参方法」
val toggleNames = base.declaredMethods
    .filter { Modifier.isAbstract(it.modifiers) &&
              it.parameterTypes.isEmpty() &&
              it.returnType == Boolean::class.javaPrimitiveType }
    .map { it.name }   // 当前版本自动得到 j0，以后 k0 也行
```

**可用的稳定特征**（按可靠性排序）：

1. 继承关系（父类/接口）—— 最稳
2. 方法签名（参数类型 + 返回类型）—— 稳，注意参数里的混淆类也会变
3. 字符串常量（如 `checkToScanRisk`）—— 较稳
4. 字段类型组合（如"唯一的 boolean 字段"）—— 稳
5. 调用关系 —— 需要看方法体，到这一层就要 jadx 了

**判断口诀**：问自己"目标有没有不随版本变化的属性？"有就用第 1 层。

### 第 2 层：秒级 dex 扫描 —— 需要知道实际名字时

用 `fast_dex.py`。它只读 dex 的 `method_ids` 索引表（每条记录自带 class_idx + 方法名 + 签名），不解析代码、不反编译。

```bash
python tools/fast_dex.py apks/xxx.apk TitleBarHome InputCursorBar
# 输出: Z j0()  →  Z=boolean 无参
```

### 第 3 层：jadx 反编译 —— 最后手段

**找字符串/标志先别全量反编译**，dex 的 `string_ids` 本来就有全部字符串常量：

```bash
python tools/dex_grep.py apks/xxx.apk noforwards 暂未开通
python tools/decompile_one.py apks/xxx.apk com.xxx.TheClass   # 定位到类名后只看这一两个类
```

确实要看大量方法体时才全量，且用优化后的入口：

```bash
python tools/decompile.py jadx apks/xxx.apk --fast        # 16 线程 + simple 模式 + 缓存
python tools/decompile.py jadx apks/xxx.apk --split --fast # 多 dex APK 拆成多个 jadx 进程并行
python tools/decompile.py jadx apks/xxx.apk --force        # 忽略缓存强制重跑
python tools/verify_hookpoints.py reports/xxx_jadx examples/hookpoints.json
```

输出目录里 `.decompile_cache.json` 记录 APK 大小/修改时间与参数，未变化即秒级命中缓存。

---

## 4. 版本数据库

### 4.1 结构（本地按包/版本编辑，云端按包/版本发布）

```
version_db/                       ← 本地编辑区（每版本一个文件，方便修改）
  com.heytap.browser/
    40.10.23.9.1.json
  com.heytap.market/
    26.8.60_CN.json

cloud/                            ← 导出区（与云端 data/compat/ 结构完全一致）
  index.json                      ← 索引：有哪些包
  com.heytap.browser/
    40.10.23.9.1.json             ← 每个版本单独一个文件
    40.10.27.1.json
  com.heytap.market/
    26.11.3_CN.json

version_db/version_db_export.json ← 合并版（兼容旧工具/备份）
```

**为什么按包和版本拆分**：App 先读 index 得到清单，再检测用户实际安装了哪些软件，
**只下载已安装软件的数据**。用户没装 Telegram 就不会下载它的适配数据，
既省流量也不展示无关信息。

每条记录包含：

```json
{
  "package": "com.heytap.browser",
  "versionName": "40.10.23.9.1",
  "verifiedAt": "2026-12-07T00:30:00+08:00",
  "source": "实机 LSPosed 日志",
  "features": {
    "browser_remove_search_suggest": {
      "status": "OK_FEATURE_BASED",
      "hookPoint": "特征定位：TitleBarHome abstract boolean 无参方法",
      "evidence": "实机 titleBar=true card=true",
      "action": "可选，待办"
    }
  }
}
```

**status 取值**：`OK` / `OK_FEATURE_BASED` / `FIXED_FEATURE_BASED` / `PARTIAL` / `SUSPECT` / `HOOK_MISS` / `UNKNOWN`

### 4.2 常用命令

```bash
python tools/version_db_tool.py list                    # 列出所有版本
python tools/version_db_tool.py show com.heytap.browser # 看某版本的 Hook 点
python tools/version_db_tool.py bad                     # 只看异常项（★常用）
python tools/version_db_tool.py export                  # 导出上传文件
python tools/version_db_tool.py import data.json        # 导入别人的数据
```

### 4.3 上传与共享

执行 `export` 后，**把 `cloud/` 下的所有文件上传到仓库 `data/compat/`**：

```
本地 cloud/index.json                 → 云端 data/compat/index.json
本地 cloud/com.heytap.browser/40.10.27.1.json → 云端 data/compat/com.heytap.browser/40.10.27.1.json
...
```

其他人导入时支持两种方式：

```bash
python tools/version_db_tool.py import version_db/com.heytap.browser/40.10.27.1.json # 单版本
python tools/version_db_tool.py import cloud            # 整个目录（按 index 自动合并）
```

**数据只存电脑，不写手机**（避免占用设备空间）。

---

## 5. 目录结构

```
hooklab/
├── README.md              ← 你正在看
├── PROJECT_MAP.md         ← 目录导航与当前数据状态
├── EXPERIENCE.md          ← 精简经验（只记高频坑）
├── CONTRIBUTING.md        ← 如何参与完善（★请读）
├── adapt.py               ← 一键入口（status/pull/find/grep/one/full/diff/export）
├── .gitignore             ← 忽略 apks/、cache/、全量反编译产物
├── tools/
│   ├── fast_dex.py        秒级方法提取
│   ├── dex_grep.py        dex 字符串/类/方法名秒级检索（新增）
│   ├── decompile.py       统一反编译入口（多核/缓存/fast/split 优化）
│   ├── decompile_one.py  单类/批量类并行反编译
│   ├── hook_diff.py       版本差异对比
│   ├── scan_all.py        并行批量扫描
│   ├── verify_hookpoints.py  jadx 源码验证
│   ├── anchor_test.py     静态锚点测试
│   ├── adb_mark.py        通过 Debug UI 标记查找/点击控件
│   └── version_db_tool.py 数据库管理
├── version_db/            ← 本地编辑区（每版本一个文件）
├── cloud/                ← 导出区（结构与云端 data/compat/ 完全一致）
├── apks/                  ← 待分析 APK（本地大文件，已忽略）
├── reports/               ← 反编译/扫描产物；single/ 与 dex_grep/ 保留，全量产物已忽略
├── cache/                 ← dex 抽取与工具缓存（已忽略）
├── templates/             ← JSON 模板
└── examples/              ← 真实例子
```

---

## 6. 注意事项

- **APK 别提交到仓库**：`apks/` 里都是几十到几百 MB，只本地放；`.gitignore` 已忽略
- **全量反编译产物与 `cache/` 已忽略**，只保留 `reports/single/`、`reports/dex_grep/` 这类轻量结论
- **所有工具只读 APK，不修改、不安装到手机**
- 反编译结果缓存按「APK 大小 + 修改时间 + 参数」判定，APK 换了会自然失效；需要强刷加 `--force`

遇到问题先看 [EXPERIENCE.md](EXPERIENCE.md)，里面只记了真正会反复踩的坑。
