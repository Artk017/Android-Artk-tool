#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
adapt —— 一键适配入口（新手友好）

把常用流程串成几个简单命令，不用记每个工具的参数。

用法：
  python adapt.py status                          # 看当前有哪些异常 Hook 点
  python adapt.py pull <包名> [文件名]             # 从手机抓 APK 到 apks/
  python adapt.py find <APK> <关键字...>           # 秒级查类名/方法名
  python adapt.py grep <APK> <字符串...>          # 秒级查 dex 字符串常量（不用全量反编译）
  python adapt.py one <APK> <类名...>              # 单类/批量类反编译，看方法体
  python adapt.py full <APK> [--fast] [--split]    # 全量反编译（已多核+缓存优化）
  python adapt.py diff <旧APK> <新APK> <关键字...>  # 对比版本差异
  python adapt.py scan <目录|glob> <关键字...>      # 并行批量扫描
  python adapt.py export                          # 导出数据库供上传
  python adapt.py help                            # 显示这个帮助
"""

import sys
import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parent
TOOLS = ROOT / "tools"
APKS = ROOT / "apks"


def run(script, args):
    return subprocess.run([sys.executable, str(TOOLS / script)] + args, cwd=ROOT).returncode


def cmd_pull(pkg, name=None):
    APKS.mkdir(exist_ok=True)
    r = subprocess.run(["adb", "shell", "pm", "path", pkg], capture_output=True, text=True)
    paths = [l.strip().replace("package:", "") for l in r.stdout.splitlines() if l.startswith("package:")]
    if not paths:
        print("找不到包:", pkg)
        return 1
    base = next((p for p in paths if p.endswith("base.apk")), paths[0])
    version = subprocess.run(
        ["adb", "shell", "dumpsys", "package", pkg], capture_output=True, text=True
    ).stdout
    import re
    m = re.search(r"versionName=([^\s]+)", version)
    ver = m.group(1) if m else "unknown"
    dest = APKS / (name or ("%s_%s.apk" % (pkg, ver)))
    subprocess.run(["adb", "pull", base, str(dest)])
    print("已保存:", dest)
    return 0


def main():
    if len(sys.argv) < 2:
        print(__doc__)
        return 0
    cmd = sys.argv[1].lower()
    args = sys.argv[2:]
    if cmd in ("help", "-h", "--help"):
        print(__doc__)
        return 0
    if cmd == "status":
        return run("version_db_tool.py", ["bad"])
    if cmd == "export":
        return run("version_db_tool.py", ["export"])
    if cmd == "pull" and args:
        return cmd_pull(args[0], args[1] if len(args) > 1 else None)
    if cmd == "find" and len(args) >= 2:
        return run("fast_dex.py", args)
    if cmd == "grep" and len(args) >= 2:
        return run("dex_grep.py", args)
    if cmd == "one" and len(args) >= 2:
        return run("decompile_one.py", args)
    if cmd == "full" and args:
        return run("decompile.py", ["jadx"] + args)
    if cmd == "diff" and len(args) >= 3:
        return run("hook_diff.py", args)
    if cmd == "scan" and len(args) >= 2:
        return run("scan_all.py", args)
    print(__doc__)
    return 1


if __name__ == "__main__":
    sys.exit(main())
