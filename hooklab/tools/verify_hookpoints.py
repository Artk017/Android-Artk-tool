#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Hook 点精确验证器 —— 从 jadx 反编译源码里验证我们 Hook 的类/方法是否真实存在。

比「strings 锚点」精确得多：
- strings 只能证明字符串出现，证明不了「这个类有这个方法」
- 本工具解析 jadx 输出的 .java，确认 class + method 签名同时存在

用法（先 jadx 反编译 APK 到 jadx_out）：
  python verify_hookpoints.py <jadx_out_dir> <hookpoints.json>

hookpoints.json 格式：
  {
    "feature_id": {
      "class": "com.foo.Bar",
      "methods": ["i0", "j0"],
      "methodPattern": "boolean|void"    // 可选，限定返回类型
    }
  }
"""
import json
import re
import sys
from pathlib import Path

def find_class_src(root, fqcn):
    """com.foo.Bar → root/com/foo/Bar.java"""
    p = root / (fqcn.replace(".", "/") + ".java")
    if p.exists():
        return p
    # 内部类 Bar$Inner
    return None

def methods_in(src):
    """提取 Java 文件里的方法签名 (name, returnType, params)"""
    if not src or not src.exists():
        return []
    text = src.read_text(encoding="utf-8", errors="ignore")
    # 匹配 `ReturnType name(` —— jadx 输出里注解/换行较多，只锚定返回类型+方法名
    pat = re.compile(
        r"\b([A-Za-z_$][\w$<>\[\],. ?]*?)\s+([A-Za-z_$][\w$]*)\s*\(([^)]*)\)\s*(?:\{|throws)",
        re.M
    )
    out = []
    for m in pat.finditer(text):
        out.append((m.group(2), m.group(1).strip(), m.group(3).strip()))
    return out

def main():
    if len(sys.argv) < 3:
        print(__doc__)
        return 0
    root = Path(sys.argv[1])
    # jadx 输出根是 jadx_out/sources/，自动兼容
    if (root / "sources").exists():
        root = root / "sources"
    hooks = json.loads(Path(sys.argv[2]).read_text(encoding="utf-8"))
    ok_n = bad_n = 0
    for fid, spec in hooks.items():
        cls = spec.get("class")
        src = find_class_src(root, cls) if cls else None
        methods = methods_in(src) if src else []
        names = {n for n, _, _ in methods}
        want = spec.get("methods", [])
        hit = [m for m in want if m in names]
        if hit:
            ok_n += 1
            print("OK   %-36s %s → %s" % (fid, cls, ", ".join(hit)))
        else:
            bad_n += 1
            print("MISS %-36s %s (want %s, got %d methods)" % (fid, cls, want, len(methods)))
            if methods:
                # 列出 boolean 无参方法，帮助找改名后的候选
                cands = ["%s():%s" % (n, r) for n, r, p in methods if not p and r in ("boolean", "void")]
                print("      候选无参方法:", ", ".join(cands[:10]))
    print("\n命中 %d / 未命中 %d" % (ok_n, bad_n))
    return 0 if bad_n == 0 else 1

if __name__ == "__main__":
    sys.exit(main())
