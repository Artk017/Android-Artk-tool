#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
dex_grep —— 不反编译，直接读 dex 的字符串表 / 类名 / 方法名做关键字检索。

过去为了找一个字符串（如 "noforwards"、"暂未开通"）要把 262MB APK 全量 jadx 4 分钟，
再 grep 153402 个 Java 文件。dex 的 string_ids 本来就存着所有字符串常量，
只读索引表通常 1-3 秒就能定位到「哪个 dex、哪个字符串、哪些类/方法名相关」。

典型流程：
  python tools/dex_grep.py apks/xxx.apk noforwards 去赚更多
  # 找到类名线索后：
  python tools/decompile_one.py apks/xxx.apk com.xxx.TheClass
  # 只有确实要看方法体时才全量反编译：
  python tools/decompile.py jadx apks/xxx.apk --fast

用法：
  python dex_grep.py <APK> <关键字...> [-i] [--limit N] [--save]
"""

import argparse
import json
import re
import sys
import time
import zipfile
from datetime import datetime
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
REPORTS = ROOT / "reports" / "dex_grep"

sys.path.insert(0, str(HERE))
from fast_dex import Dex  # noqa: E402


def match(value, keywords, ignore_case):
    v = value.lower() if ignore_case else value
    return any((k.lower() in v if ignore_case else k in v) for k in keywords)


def scan(apk, keywords, ignore_case, limit):
    out = []
    with zipfile.ZipFile(apk) as z:
        for n in z.namelist():
            if not re.fullmatch(r"classes\d*\.dex", n):
                continue
            data = z.read(n)
            if data[:4] != b"dex\n":
                continue
            dex = Dex(data)
            strings = [s for s in dex.strings if match(s, keywords, ignore_case)]
            classes = []
            methods = []
            for cls, ms in dex.methods_by_class().items():
                if match(cls, keywords, ignore_case):
                    classes.append(cls)
                for name, ret, params in ms:
                    if match(name, keywords, ignore_case):
                        methods.append("%s->%s(%s)" % (cls, name, ", ".join(params)))
            out.append({
                "dex": n,
                "strings": strings[:limit] if limit else strings,
                "stringTotal": len(strings),
                "classes": classes[:limit] if limit else classes,
                "classTotal": len(classes),
                "methods": methods[:limit] if limit else methods,
                "methodTotal": len(methods),
            })
    return out


def main():
    ap = argparse.ArgumentParser(description="dex 字符串/类/方法名秒级检索")
    ap.add_argument("apk", help="APK 路径")
    ap.add_argument("keywords", nargs="+", help="关键字")
    ap.add_argument("-i", "--ignore-case", action="store_true", help="忽略大小写")
    ap.add_argument("--limit", type=int, default=40, help="每个 dex 每类结果最多打印多少条，0=不限")
    ap.add_argument("--save", action="store_true", help="把结果写入 reports/dex_grep/")
    a = ap.parse_args()

    apk = Path(a.apk)
    if not apk.exists():
        print("APK 不存在:", apk)
        return 1

    t0 = time.time()
    results = scan(apk, a.keywords, a.ignore_case, a.limit)
    for r in results:
        print("\n== %s ==" % r["dex"])
        print("字符串命中 %d%s：" % (r["stringTotal"], "（显示前 %d）" % a.limit if a.limit and r["stringTotal"] > a.limit else ""))
        for s in r["strings"]:
            print("  ", repr(s))
        if r["classTotal"]:
            print("类名命中 %d：" % r["classTotal"])
            for c in r["classes"]:
                print("  ", c)
        if r["methodTotal"]:
            print("方法名命中 %d：" % r["methodTotal"])
            for m in r["methods"]:
                print("  ", m)
        if not (r["stringTotal"] or r["classTotal"] or r["methodTotal"]):
            print("  （无命中）")
    print("\n耗时 %.2fs，关键字: %s" % (time.time() - t0, ", ".join(a.keywords)))
    print("下一步：命中类名/方法名 → decompile_one.py；确需方法体 → decompile.py jadx --fast")

    if a.save:
        REPORTS.mkdir(parents=True, exist_ok=True)
        stamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        p = REPORTS / ("%s_%s.json" % (apk.stem, stamp))
        p.write_text(json.dumps({"apk": str(apk), "keywords": a.keywords, "results": results},
                                ensure_ascii=False, indent=2), encoding="utf-8")
        print("报告:", p)
    return 0


if __name__ == "__main__":
    sys.exit(main())
