#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
adb_mark —— 按界面代号一步定位/点击元素（配合 Debug 版 Artk Tool 的界面代号）。

Debug 版把代号写进 content-description（如 `artk:F41:fanqie_unlock_vip`），
界面上不显示任何 `[F41]` 前缀，视觉与正式版一致。完整代号表在
模块「设置 → 界面代号索引」页。
本工具 dump 界面后按代号找到 bounds，直接算出中心点执行 input tap，
免去「截图 → 肉眼看坐标 → 猜位置」的循环。

用法：
  python adb_mark.py find F41            # 只查坐标，不点击
  python adb_mark.py tap F41             # 查到就点击
  python adb_mark.py tap artk:F41:fanqie_unlock_vip   # 按完整标识点击
  python adb_mark.py tap T1              # 底栏「功能」
  python adb_mark.py list               # 列出当前界面所有代号与坐标

代号规则见 app/src/main/java/com/artk/tool/ui/coui/DebugMarks.kt：
  P01..P10 页面 / T1..T4 底栏 / G01 分组 / C01.. 分类 / F01.. 功能 / Rxx 杂项
代号不可见，全部来自 content-desc；底栏 T1..T4 由本脚本按底部区域文本补全。
仅 Debug 包有代号；release 包 dump 里搜不到属正常。
"""

import re
import subprocess
import sys
import tempfile
import os

DUMP_REMOTE = "/storage/emulated/0/artk_tool_tmp/window.xml"
PKG = "com.artk.tool"


def adb(*args: str) -> str:
    r = subprocess.run(["adb", *args], capture_output=True, text=True, encoding="utf-8", errors="ignore")
    return r.stdout or ""


def dump_nodes() -> list[tuple[str, str, tuple[int, int, int, int]]]:
    """返回 (text, content_desc, bounds) 列表。"""
    # Git Bash 会把 /sdcard/... 转成 Windows 路径，必须禁用路径转换
    env = dict(os.environ, MSYS_NO_PATHCONV="1")
    subprocess.run(["adb", "shell", "uiautomator", "dump", DUMP_REMOTE],
                   capture_output=True, text=True, env=env)
    with tempfile.TemporaryDirectory() as td:
        local = os.path.join(td, "window.xml")
        subprocess.run(["adb", "pull", DUMP_REMOTE, local],
                       capture_output=True, text=True, env=env)
        if not os.path.exists(local):
            raise RuntimeError("uiautomator dump 失败（设备未连接或界面不可读）")
        with open(local, encoding="utf-8", errors="ignore") as f:
            xml = f.read()
    out = []
    for node in re.findall(r"<node[^>]*>", xml):
        t = re.search(r'text="([^"]*)"', node)
        d = re.search(r'content-desc="([^"]*)"', node)
        b = re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', node)
        if not b:
            continue
        box = tuple(int(b.group(i)) for i in range(1, 5))
        out.append((t.group(1) if t else "", d.group(1) if d else "", box))

    # 底栏 tab 兜底：COUI 的 CouiNavigationItem 只有 title/icon，无法单独加
    # semantics 标记。按底部区域文本节点的横向顺序补 artk:T<n>: 标记，
    # 不依赖具体语言文案，界面切到英文/繁体后代号依然可用。
    tabs = sorted(
        [(i, text, box) for i, (text, desc, box) in enumerate(out)
         if not desc and text.strip() and box[1] > 2800 and (box[2] - box[0]) < 300],
        key=lambda it: it[2][0]
    )
    for n, (i, text, _) in enumerate(tabs[:4], start=1):
        out[i] = (text, f"artk:T{n}:{text}", out[i][2])
    return out


def code_of(desc: str) -> str:
    """从 `artk:代号:完整标识` 里取出代号。"""
    m = re.match(r"artk:([^:]+)(?::.*)?$", desc)
    return m.group(1) if m else ""


def match(code: str, nodes) -> tuple[str, str, tuple[int, int, int, int]] | None:
    """先精确匹配 content-desc 的代号，再兼容旧的 `[代号]` 可见前缀。"""
    for text, desc, box in nodes:
        if code_of(desc) == code:
            return text, desc, box
    for text, desc, box in nodes:
        if text.startswith(f"[{code}]"):
            return text, desc, box
    for text, desc, box in nodes:
        if code in text or code in desc:
            return text, desc, box
    return None


def center(box) -> tuple[int, int]:
    return (box[0] + box[2]) // 2, (box[1] + box[3]) // 2


def main() -> int:
    if len(sys.argv) < 2:
        print(__doc__)
        return 0
    action = sys.argv[1]
    nodes = dump_nodes()
    if action == "list":
        for text, desc, box in nodes:
            code = code_of(desc)
            if code or text.startswith("["):
                label = text or desc.rsplit(":", 1)[-1]
                print(f"{center(box)}  {code or '?':<5} {label}")
        return 0
    if action not in ("find", "tap"):
        print("未知操作:", action)
        return 1
    if len(sys.argv) < 3:
        print("缺少代号，例如: python adb_mark.py tap F41")
        return 1
    code = sys.argv[2]
    hit = match(code, nodes)
    if not hit:
        print(f"未找到代号 {code}。当前界面可用代号：")
        for text, desc, _ in nodes:
            c = code_of(desc)
            if c:
                print(f"  {c:<5} {text or desc.rsplit(':', 1)[-1]}")
        return 2
    text, desc, box = hit
    x, y = center(box)
    print(f"命中 {text or desc}  bounds={box}  中心=({x},{y})")
    if action == "tap":
        adb("shell", "input", "tap", str(x), str(y))
        print("已点击")
    return 0


if __name__ == "__main__":
    sys.exit(main())
