#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
decompile_one —— 单类/批量类反编译（jadx --single-class），秒级看方法体。

全量 jadx 反编译一个 38MB APK 要 4m45s，但绝大多数时候只需要看一两个类的方法体。
本工具只反编译指定类，典型 6-11 秒；多个类时用 -j 并行跑，总耗时接近单个类的耗时。

前提：jadx 在 PATH，或设置 JADX 环境变量指向 jadx.bat。

用法：
  python decompile_one.py <apk> <类名全限定名> [更多类名...] [-j N] [--out 目录]
  python decompile_one.py apks/tg.apk 'org.telegram.tgnet.TLRPC$TL_message'

输出：reports/single/<类名>.java（或 --out 指定目录）

注意：
- 类名含 $（内部类）时必须加引号，避免 shell 展开
- jadx 单类输出会包含该文件的所有内部类，巨型文件（如 TLRPC）输出可达数 MB
- 如果连类全名都不知道，先用 fast_dex.py / dex_grep.py 找类名
"""

import argparse
import os
import shutil
import subprocess
import sys
import time
from concurrent.futures import ThreadPoolExecutor, as_completed
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
OUT = ROOT / "reports" / "single"


def find_jadx():
    env = os.environ.get("JADX")
    if env:
        return env
    for p in [
        "/d/Android/tools/jadx/bin/jadx.bat",
        "D:/Android/tools/jadx/bin/jadx.bat",
        shutil.which("jadx"),
        shutil.which("jadx.bat"),
    ]:
        if p and Path(p).exists():
            return p
    return shutil.which("jadx") or shutil.which("jadx.bat")


def decompile(jadx, apk, cls, out_dir):
    safe = cls.replace("$", "_").replace(".", "_")
    target = out_dir / (safe + ".java")
    r = subprocess.run(
        [jadx, "--single-class", cls, "--single-class-output", str(target), str(apk)],
        capture_output=True, text=True
    )
    if target.exists():
        return cls, target, target.stat().st_size / 1024, None
    return cls, target, 0, (r.stderr[:200] if r.stderr else r.stdout[:200])


def main():
    ap = argparse.ArgumentParser(description="单类/批量类反编译")
    ap.add_argument("apk", help="APK 路径")
    ap.add_argument("classes", nargs="+", help="类名全限定名")
    ap.add_argument("-j", "--jobs", type=int, default=min(os.cpu_count() or 4, 8),
                    help="并行 jadx 进程数（默认 ≤8）")
    ap.add_argument("--out", help="输出目录，默认 reports/single")
    a = ap.parse_args()

    apk = Path(a.apk)
    jadx = find_jadx()
    if not jadx:
        print("找不到 jadx，请设置 JADX 环境变量指向 jadx.bat")
        return 1
    if not apk.exists():
        print("APK 不存在:", apk)
        return 1

    out_dir = Path(a.out) if a.out else OUT
    out_dir.mkdir(parents=True, exist_ok=True)
    t0 = time.time()
    workers = max(1, min(a.jobs, len(a.classes)))
    results = []
    with ThreadPoolExecutor(max_workers=workers) as ex:
        futures = [ex.submit(decompile, jadx, apk, cls, out_dir) for cls in a.classes]
        for f in as_completed(futures):
            results.append(f.result())

    for cls, target, kb, err in sorted(results):
        if err is None:
            print("✓ %s → %s (%.1f KB)" % (cls, target.name, kb))
        else:
            print("✗ %s 失败: %s" % (cls, err))
    print("\n总耗时 %.1fs（%d 类 / %d 并行）" % (time.time() - t0, len(results), workers))
    print("输出目录:", out_dir)
    return 0


if __name__ == "__main__":
    sys.exit(main())
