#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
hook_diff —— 对比两个版本 APK 的 Hook 点差异，直接告诉你「方法改名成什么了」。

这是版本适配最核心的工具：应用更新后功能失效，多半是混淆名变了。
本工具秒级解析两个 APK 的 dex 索引表，对比同一个类的方法集合，
输出新增/消失/改名的方法，并给出候选替换。

用法：
  python hook_diff.py old.apk new.apk <类名关键字> [更多关键字...]
  python hook_diff.py old.apk new.apk TitleBarHome InputCursorBar

示例输出：
  com.heytap.browser.home.TitleBarHome
    ❌ 消失: i0()  →  ✅ 候选: j0()   [签名一致: boolean 无参]
    ✅ 新增: k1(Context)
    ➖ 未变: getContext(), ...
"""

import sys
import zipfile
import struct
import re
import time
from collections import defaultdict
from pathlib import Path

# 复用 fast_dex 的解析器
sys.path.insert(0, str(Path(__file__).resolve().parent))
from fast_dex import Dex

def collect(apk, keywords):
    """返回 {类名: {(方法名, 返回类型, (参数类型...))}}"""
    z = zipfile.ZipFile(apk)
    result = defaultdict(set)
    for n in z.namelist():
        if not re.fullmatch(r"classes\d*\.dex", n):
            continue
        data = z.read(n)
        if data[:4] != b"dex\n":
            continue
        for cls, methods in Dex(data).methods_by_class().items():
            for kw in keywords:
                if kw in cls:
                    result[cls].update(methods)
    return result

def sig_of(m):
    """方法签名：name|ret|params"""
    name, ret, params = m
    return "%s|%s|%s" % (name, ret, ",".join(params))

def shape_of(m):
    """「形状」：返回类型 + 参数类型（不含方法名）——用于找改名候选"""
    _, ret, params = m
    return (ret, tuple(params))

def compare(old, new):
    all_cls = sorted(set(old) | set(new))
    for cls in all_cls:
        om = old.get(cls, set())
        nm = new.get(cls, set())
        gone = om - nm
        added = nm - om
        same = om & nm
        if not gone and not added:
            continue
        print("\n" + "=" * 70)
        print(cls)
        print("=" * 70)
        print("  未变 %d / 消失 %d / 新增 %d" % (len(same), len(gone), len(added)))

        # 按「形状」配对：消失的方法找同签名的新方法作为改名候选
        new_by_shape = defaultdict(list)
        for m in added:
            new_by_shape[shape_of(m)].append(m)

        matched_new = set()
        if gone:
            print("\n  ❌ 消失的方法（可能改名）:")
            for m in sorted(gone):
                cands = new_by_shape.get(shape_of(m), [])
                # 排除已被其他消失方法匹配过的
                free = [c for c in cands if c not in matched_new]
                if free:
                    for c in free[:3]:
                        matched_new.add(c)
                    hint = " → ✅ 候选: " + ", ".join(sig_of(c).split("|")[0] for c in free[:3])
                    hint += "   [同签名: %s]" % sig_of(m).split("|", 1)[1]
                else:
                    hint = "   (新版本无同签名方法)"
                print("    - " + sig_of(m) + hint)

        rest = [m for m in added if m not in matched_new]
        if rest:
            print("\n  ✅ 新增方法:")
            for m in sorted(rest):
                print("    + " + sig_of(m))

def main():
    if len(sys.argv) < 4:
        print(__doc__)
        return 0
    old_apk, new_apk = sys.argv[1], sys.argv[2]
    kws = sys.argv[3:]
    t0 = time.time()
    print("解析旧版 %s ..." % old_apk)
    old = collect(old_apk, kws)
    print("解析新版 %s ..." % new_apk)
    new = collect(new_apk, kws)
    print("耗时 %.2fs，旧版命中 %d 类，新版命中 %d 类" % (time.time() - t0, len(old), len(new)))
    compare(old, new)
    return 0

if __name__ == "__main__":
    sys.exit(main())
