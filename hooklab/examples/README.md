# 完整适配案例（照着做一遍就会了）

## 案例：浏览器「移除搜索栏内容推荐」失效

### 现象

更新后功能不生效，但 LSPosed 日志说"Hook 已注册"。

### ① 看日志找线索

```bash
adb shell "su -c 'grep -a \"com.heytap.browser)\" \$(ls -t /data/adb/lspd/log/modules_*.log | head -1)'"
```

关键行：

```
移除搜索栏推荐：TitleBarHome 子类 i0() 全部未命中
移除搜索栏推荐 Hook 已注册 (titleBar=false, card=true)
```

`titleBar=false` 说明 `i0()` 没找到。

### ② fast_dex 秒级查当前方法名

```bash
python ../../tools/fast_dex.py ../../_ref/browser_current/base.apk TitleBarHome
```

输出：

```
== Lcom/heytap/browser/home/TitleBarHome; ==
  Z j0()      ← Z=boolean 无参，就是它
```

**结论**：方法名从 `i0` 变成了 `j0`。

### ③ 选择方案：特征定位（不要写死 j0）

```kotlin
// 从父类找 abstract boolean 无参方法，名字自动发现
val toggleNames = base.declaredMethods
    .filter { Modifier.isAbstract(it.modifiers) &&
              it.parameterTypes.isEmpty() &&
              it.returnType == Boolean::class.javaPrimitiveType }
    .map { it.name }
```

实机日志验证：

```
移除搜索栏推荐：特征定位到热词判定方法 [j0]
移除搜索栏推荐 Hook 已注册 (titleBar=true, card=true)
```

### ④ 记录到版本数据库

编辑 `version_db/com.heytap.browser/40.10.23.9.1.json`：

```json
"browser_remove_search_suggest": {
  "status": "OK_FEATURE_BASED",
  "hookPoint": "特征定位：TitleBarHome abstract boolean 无参方法",
  "evidence": "00:12 实机 titleBar=true card=true"
}
```

### ⑤ 验证数据库

```bash
python ../../tools/version_db_tool.py bad
# 需要关注的异常 Hook 点：无
```

---

## 另一个案例：两个版本对比

```bash
python ../../tools/hook_diff.py \
  ../../_ref/com.heytap.market/com.heytap.market_26.6.1_CN-*.apk \
  ../../_ref/com.heytap.market/com.heytap.market_26.7.2_CN-*.apk \
  UpdateListAdapter
```

输出会列出消失/新增的方法。看到 `a.a.a.crf` → `a.a.a.lxf` 这样的类名变化，就知道参数类型里的混淆类也换了， Hook 里的类名候选要更新。

---

## 更多工具用法

见 [../README.md](../README.md) 第 2、3 节。
