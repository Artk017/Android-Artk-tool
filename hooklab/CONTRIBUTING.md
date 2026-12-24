# 参与完善（重要）

这个工具箱**不是一个人的工程**。应用更新是持续发生的，一个人跟不过来。
请每一位遇到新问题的使用者，花 2 分钟按下面的格式留一条记录。

---

## 🔴 铁律：所有软件都要做版本匹配数据记录

**无一例外，包括以后新增的软件。**

- 每适配一个软件、每遇到一个新版本，都**必须**在 `version_db/<包名>/<版本>.json` 建记录
- 只改代码不记数据 = 未完成
- 非归档包的数据要 export 上传到仓库 `data/compat/`，供所有人同步

`com.oplus.pantanal.ums` 和 `mark.via` 当前在 `version_db_tool.py` 中标记为归档包：
保留本地历史记录，但不导出到 `cloud/`。新增包如需归档，应同步更新这个明确的归档名单。

这条规则对用户现有和将来添加的所有软件都生效。

---

## 为什么要你参与

- 我（原作者）只有一台测试机（PJZ110 / Android 17 / ColorOS V17），覆盖不到所有 ROM / 版本
- 每次适配都要反编译 + 实机验证，一个人做太慢
- 你踩过的坑，下一个人不该再踩一遍

**你只需要做三件事**：发现问题 → 用工具定位 → 追加一条版本记录。

---

## 标准贡献流程（约 2 分钟）

### 第 1 步：确认是版本适配问题

功能失效时先看 LSPosed 日志：

```bash
adb shell "su -c 'grep -a \"未命中\\|Hook 失败\" \$(ls -t /data/adb/lspd/log/modules_*.log | head -1)'"
```

如果看到方法名未命中，就是版本适配问题，继续。

### 第 2 步：秒级定位变化

```bash
cd hooklab
adb shell pm path <包名>      # 拿 APK 路径
adb pull <路径> apks/<包名>_<版本>.apk

python tools/fast_dex.py apks/<包名>_<版本>.apk <类名关键字>
```

有旧版 APK 就直接对比：

```bash
python tools/hook_diff.py apks/old.apk apks/new.apk <类名关键字>
```

### 第 3 步：追加版本记录（★最重要）

复制模板并填写：

```bash
cp templates/version.template.json version_db/<包名>/<版本号>.json
```

**必填字段**：

| 字段 | 填什么 |
|---|---|
| `package` / `versionName` | 包名和版本（`dumpsys package <pkg> \| grep versionName`） |
| `source` | 你怎么验证的：「实机 LSPosed 日志」/「静态 dex 分析」 |
| `features.<功能id>.status` | `OK` / `PARTIAL` / `HOOK_MISS` / `SUSPECT` |
| `features.<功能id>.hookPoint` | **改后**的正确类名/方法名，或特征描述 |
| `features.<功能id>.evidence` | 一句话证据（日志原文片段 / 实机现象） |

**选填**：`action`（给下一个人的待办）。

### 第 4 步：分享

```bash
python tools/version_db_tool.py export
```

把 `cloud/` 下的文件上传到仓库 `data/compat/`（`index.json` + 各版本文件），
`version_db/version_db_export.json` 只是合并备份，不再作为上传产物。
导入别人的数据：

```bash
python tools/version_db_tool.py import <单版本.json|合并.json|cloud目录>
```

---

## 遇到工具没覆盖的问题怎么办

工具解决不了时（比如需要看方法体逻辑），按这个顺序：

1. jadx 反编译（最后手段，慢）
2. 把结论记进 `version_db/`，哪怕只有一条
3. **如果该坑会反复出现** → 追加到 `EXPERIENCE.md`（只记通用结论，不记过程）
4. **如果发现了新的定位手法** → 更新 `README.md` 第 3 节「三层递进」

> ⚠️ EXPERIENCE.md 不是日记。判断标准：**下次还会遇到吗？** 是才记。

---

## 提交规范

- **不要提交 APK**（`apks/` 里都是大文件，本地留着即可）
- **不要提交 `cache/` 与全量反编译产物**（`.gitignore` 已处理）
- 只提交：
  - `version_db/<包名>/<版本>.json`（核心资产）
  - `cloud/` 下导出文件（与线上 `data/compat/` 对齐）
  - `version_db/version_db_export.json`（合并备份）
  - `EXPERIENCE.md` / `README.md` 的必要更新
  - `tools/` 下工具本身的改进

---

## 一个真实例子（照着写就行）

`version_db/com.heytap.browser/40.10.23.9.1.json`：

```json
{
  "package": "com.heytap.browser",
  "versionName": "40.10.23.9.1",
  "verifiedAt": "2026-12-07T00:30:00+08:00",
  "source": "实机 LSPosed 日志 + jadx 反编译确认",
  "features": {
    "browser_remove_search_suggest": {
      "status": "FIXED_FEATURE_BASED",
      "hookPoint": "特征定位：TitleBarHome abstract boolean 无参方法（当前 j0）；TextView.setHint + parent 校验",
      "evidence": "00:30 实机 titleBar=true card=true；搜索框热词 hint 清空"
    }
  }
}
```

**就这么多，不用写长篇。**

---

## 最后

你多记一条，全组人少踩一次坑。谢谢。
