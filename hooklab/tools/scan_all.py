#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
scan_all —— 并行批量扫描多个 APK，提取指定类的方法清单。

电脑性能好的时候用这个，多进程同时跑，比逐个快数倍。

用法：
  python scan_all.py "*.apk" <类名关键字...>
  python scan_all.py apks/ TitleBarHome InputCursorBar
  python scan_all.py --list apks/                      # 列出目录里的 APK

输出：reports/scan_<时间戳>.md  +  控制台摘要
"""

import sys
import time
import argparse
from pathlib import Path
from concurrent.futures import ProcessPoolExecutor, as_completed

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
REPORTS = ROOT / "reports"

def _worker(args):
    apk, keywords = args
    sys.path.insert(0, str(HERE))
    from fast_dex import Dex
    import zipfile, re
    t0 = time.time()
    out = {}
    try:
        z = zipfile.ZipFile(apk)
        for n in z.namelist():
            if not re.fullmatch(r"classes\d*\.dex", n):
                continue
            data = z.read(n)
            if data[:4] != b"dex\n":
                continue
            for cls, methods in Dex(data).methods_by_class().items():
                for kw in keywords:
                    if kw in cls:
                        out.setdefault(cls, set()).update(methods)
    except Exception as e:
        return str(apk), {}, "ERROR: %s" % e
    return str(apk), out, "%.2fs" % (time.time() - t0)

def find_apks(pattern):
    p = Path(pattern)
    if p.is_dir():
        return sorted(p.rglob("*.apk"))
    if p.parent.exists() and "*" in pattern:
        return sorted(p.parent.glob(p.name))
    return [p] if p.exists() else []

def main():
    ap = argparse.ArgumentParser(description="并行批量扫描 APK 方法清单")
    ap.add_argument("target", help="APK 文件/目录/glob 模式")
    ap.add_argument("keywords", nargs="*", help="类名关键字")
    ap.add_argument("--list", action="store_true", help="只列出 APK")
    ap.add_argument("-j", type=int, default=4, help="并行进程数（默认4）")
    args = ap.parse_args()

    apks = find_apks(args.target)
    if not apks:
        print("没找到 APK:", args.target)
        return 1
    if args.list:
        for a in apks:
            print("%8.1f MB  %s" % (a.stat().st_size / 1048576, a))
        print("共 %d 个" % len(apks))
        return 0
    if not args.keywords:
        print("请提供类名关键字")
        return 1

    REPORTS.mkdir(exist_ok=True)
    t0 = time.time()
    tasks = [(a, args.keywords) for a in apks]
    all_results = {}
    with ProcessPoolExecutor(max_workers=args.j) as ex:
        futures = {ex.submit(_worker, t): t for t in tasks}
        for fut in as_completed(futures):
            apk_path, methods, timing = fut.result()
            all_results[apk_path] = methods
            print("[%s] %s → %d 类" % (timing, Path(apk_path).name, len(methods)))

    # 生成报告
    import datetime
    stamp = datetime.datetime.now().strftime("%Y%m%d_%H%M%S")
    report = REPORTS / ("scan_%s.md" % stamp)
    lines = ["# APK 方法扫描报告", "", "生成时间: %s" % stamp,
             "关键字: %s" % ", ".join(args.keywords),
             "APK 数: %d, 总耗时 %.2fs" % (len(apks), time.time() - t0), ""]
    for apk, classes in sorted(all_results.items()):
        lines.append("## %s" % Path(apk).name)
        lines.append("")
        for cls, methods in sorted(classes.items()):
            lines.append("### %s (%d)" % (cls, len(methods)))
            for name, ret, params in sorted(methods):
                lines.append("- `%s %s(%s)`" % (ret, name, ", ".join(params)))
            lines.append("")
    report.write_text("\n".join(lines), encoding="utf-8")
    print("\n报告: %s" % report)
    return 0

if __name__ == "__main__":
    sys.exit(main())
