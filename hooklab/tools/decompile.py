#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
decompile —— 统一反编译入口（jadx / apktool）。

全量反编译已针对多核与重复执行做优化：
  * -j 默认吃满 CPU（最多 16），不再固定 4 线程
  * --no-debug-info / --comments-level none / --log-level error 减少解析与 IO
  * -Pdex-input.verify-checksum=no 跳过 dex 校验
  * 结果缓存：同一 APK 未变化且参数相同则秒级命中，--force 才重跑
  * --fast 用 -m simple（线性指令），grep 关键字够用，比 auto/restructure 快很多
  * --split 把多 dex 拆开并行跑多个 jadx 进程，适合 262MB 级 APK

用法：
  python decompile.py jadx <APK> [输出目录] [-j N] [--fast] [--split] [--force]
  python decompile.py class <APK> <类名关键字...>   # 委托 decompile_one.py，批量并行
  python decompile.py apktool <APK> [输出目录]
  python decompile.py check

性能参考（16 核 / JADX 1.5.7）：
  - 旧参数：jadx 全量 38MB Telegram 4m45s、262MB 浏览器 ~4min
  - 新默认：线程数 16 + 精简输出 + 缓存命中 0s
  - 若只查字符串/关键字，优先用 tools/dex_grep.py，不必全量反编译
"""

import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import time
import zipfile
from concurrent.futures import ThreadPoolExecutor, as_completed
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
REPORTS = ROOT / "reports"
CACHE = ROOT / "cache"

JADX_CANDIDATES = [
    Path("D:/Android/tools/jadx/bin/jadx.bat"),
    Path("D:/Android/tools/jadx/bin/jadx"),
    Path("C:/Tools/jadx/bin/jadx.bat"),
]
APKTOOL_CANDIDATES = [
    Path("D:/Android/tools/apktool/apktool.jar"),
    Path("D:/Android/tools/apktool.jar"),
]


def find_tool(candidates, name):
    for p in candidates:
        if p.exists():
            return p
    which = shutil.which(name)
    return Path(which) if which else None


def default_jobs():
    return min(os.cpu_count() or 8, 16)


def check():
    jadx = find_tool(JADX_CANDIDATES, "jadx")
    apktool = find_tool(APKTOOL_CANDIDATES, "apktool")
    print("JADX   :", jadx or "❌ 未找到")
    if jadx:
        r = subprocess.run([str(jadx), "--version"], capture_output=True, text=True, timeout=30)
        print("  版本 :", (r.stdout or r.stderr).strip().splitlines()[0] if (r.stdout or r.stderr) else "?")
    print("Apktool:", apktool or "❌ 未找到")
    if apktool:
        r = subprocess.run(["java", "-jar", str(apktool), "--version"], capture_output=True, text=True, timeout=30)
        print("  版本 :", (r.stdout or r.stderr).strip().splitlines()[0] if (r.stdout or r.stderr) else "?")
    print("Java   :", shutil.which("java") or "❌ 未找到")
    print("CPU    :", os.cpu_count(), "默认 jadx 线程:", default_jobs())
    return 0 if jadx and apktool else 1


def cache_key(apk, fast, split):
    st = apk.stat()
    raw = "%s|%d|%d|%s|%s" % (apk.name, st.st_size, int(st.st_mtime), fast, split)
    return hashlib.sha1(raw.encode()).hexdigest()[:16]


def jadx_cmd(jadx, out, target, jobs, fast):
    cmd = [
        str(jadx), "-d", str(out), "--no-res", "--no-debug-info",
        "--comments-level", "none", "--log-level", "error",
        "-Pdex-input.verify-checksum=no",
        "-j", str(jobs),
    ]
    if fast:
        cmd += ["-m", "simple"]
    cmd.append(str(target))
    return cmd


def run_jadx(jadx, out, target, jobs, fast):
    out.mkdir(parents=True, exist_ok=True)
    cmd = jadx_cmd(jadx, out, target, jobs, fast)
    print("  jadx -j %d %s → %s" % (jobs, "simple" if fast else "auto", out))
    t0 = time.time()
    r = subprocess.run(cmd, capture_output=True, text=True)
    # jadx 3 = finished with errors（少数方法反编译失败，源码仍然生成），不算整体失败。
    if r.returncode == 3:
        print("  jadx 完成，部分方法反编译失败（源码仍可用），耗时 %.1fs" % (time.time() - t0))
        return 0
    if r.returncode != 0:
        print("  exit=%d 耗时 %.1fs" % (r.returncode, time.time() - t0))
        print((r.stderr or r.stdout or "")[-1500:])
        return r.returncode
    print("  exit=0 耗时 %.1fs" % (time.time() - t0))
    return 0


def extract_dex(apk):
    """把 APK 里的 classes*.dex 解到 cache/dex/<标识>/，返回 dex 文件列表。"""
    st = apk.stat()
    dest = CACHE / "dex" / ("%s_%d_%d" % (apk.stem, st.st_size, int(st.st_mtime)))
    files = sorted(dest.glob("classes*.dex")) if dest.exists() else []
    if files:
        return files
    dest.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(apk) as z:
        for n in z.namelist():
            if re.fullmatch(r"classes\d*\.dex", n):
                (dest / n).write_bytes(z.read(n))
    return sorted(dest.glob("classes*.dex"))


def cmd_jadx(apk, out=None, jobs=None, fast=False, split=False, force=False):
    jadx = find_tool(JADX_CANDIDATES, "jadx")
    if not jadx:
        print("JADX 未找到，运行 python decompile.py check")
        return 1
    jobs = jobs or default_jobs()
    out = Path(out) if out else REPORTS / (apk.stem + ("_fast_jadx" if fast else "_jadx"))
    key = cache_key(apk, fast, split)
    marker = out / ".decompile_cache.json"

    if not force and marker.exists():
        try:
            if json.loads(marker.read_text(encoding="utf-8")).get("key") == key and (out / "sources").exists():
                print("命中缓存，跳过全量反编译: %s（--force 可强制重跑）" % out)
                return 0
        except Exception:
            pass

    print("jadx 全量反编译 → %s（%d 线程%s%s）" % (
        out, jobs, ", simple 模式" if fast else "", ", 分 dex 并行" if split else ""))
    t0 = time.time()
    if split:
        dex_files = extract_dex(apk)
        if not dex_files:
            print("APK 里没有 classes*.dex")
            return 1
        workers = min(len(dex_files), max(1, jobs // 2))
        per_job = max(1, jobs // workers)
        with ThreadPoolExecutor(max_workers=workers) as ex:
            futures = {
                ex.submit(run_jadx, jadx, out / ("dex_%02d" % i), dex, per_job, fast): dex
                for i, dex in enumerate(dex_files)
            }
            codes = [f.result() for f in as_completed(futures)]
        rc = 0 if all(c == 0 for c in codes) else 1
    else:
        rc = run_jadx(jadx, out, apk, jobs, fast)

    if rc == 0:
        marker.write_text(json.dumps({"key": key, "apk": str(apk), "jobs": jobs,
                                      "fast": fast, "split": split}, ensure_ascii=False), encoding="utf-8")
    print("总耗时 %.1fs，exit=%d" % (time.time() - t0, rc))
    return rc


def cmd_class(apk, keywords):
    """关键字 → fast_dex 找完整类名 → 批量并行单类反编译。"""
    sys.path.insert(0, str(HERE))
    from fast_dex import Dex
    matched = set()
    with zipfile.ZipFile(apk) as z:
        for n in z.namelist():
            if not re.fullmatch(r"classes\d*\.dex", n):
                continue
            data = z.read(n)
            if data[:4] != b"dex\n":
                continue
            for cls in Dex(data).methods_by_class().keys():
                for kw in keywords:
                    if kw in cls:
                        matched.add(cls)
    if not matched:
        print("没有类匹配关键字:", ", ".join(keywords))
        return 1
    names = [c[1:-1].replace("/", ".") for c in sorted(matched)]
    print("fast_dex 命中 %d 个类，委托 decompile_one.py 并行反编译" % len(names))
    one = HERE / "decompile_one.py"
    r = subprocess.run([sys.executable, str(one), str(apk)] + names)
    return r.returncode


def cmd_apktool(apk, out=None):
    apktool = find_tool(APKTOOL_CANDIDATES, "apktool")
    if not apktool:
        print("Apktool 未找到，运行 python decompile.py check")
        return 1
    out = Path(out) if out else REPORTS / (apk.stem + "_smali")
    print("apktool 解包 → %s" % out)
    r = subprocess.run(["java", "-jar", str(apktool), "d", str(apk), "-o", str(out), "-f"])
    return r.returncode


def main():
    if len(sys.argv) < 2:
        print(__doc__)
        return 0
    cmd = sys.argv[1].lower()
    if cmd == "check":
        return check()
    if cmd in ("help", "-h", "--help"):
        print(__doc__)
        return 0
    if cmd not in ("jadx", "class", "apktool"):
        print(__doc__)
        return 1

    ap = argparse.ArgumentParser(prog="decompile.py " + cmd, add_help=True)
    ap.add_argument("apk", help="APK 路径")
    if cmd == "jadx":
        ap.add_argument("out", nargs="?", help="输出目录")
        ap.add_argument("-j", "--jobs", type=int, default=default_jobs(), help="处理线程数，默认 CPU 核数(≤16)")
        ap.add_argument("--fast", action="store_true", help="-m simple，线性指令，grep 用，速度更快")
        ap.add_argument("--split", action="store_true", help="按 dex 拆成多个 jadx 进程并行")
        ap.add_argument("--force", action="store_true", help="忽略缓存，强制重跑")
        a = ap.parse_args(sys.argv[2:])
        apk = Path(a.apk)
        if not apk.exists():
            print("APK 不存在:", apk)
            return 1
        return cmd_jadx(apk, a.out, a.jobs, a.fast, a.split, a.force)
    if cmd == "class":
        a, rest = ap.parse_known_args(sys.argv[2:])
        if not rest:
            print("请提供类名关键字")
            return 1
        apk = Path(a.apk)
        if not apk.exists():
            print("APK 不存在:", apk)
            return 1
        return cmd_class(apk, rest)
    a, rest = ap.parse_known_args(sys.argv[2:])
    apk = Path(a.apk)
    if not apk.exists():
        print("APK 不存在:", apk)
        return 1
    return cmd_apktool(apk, rest[0] if rest else None)


if __name__ == "__main__":
    sys.exit(main())
