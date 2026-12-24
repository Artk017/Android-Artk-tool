#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
版本 Hook 点数据库 —— 查询 / 导入 / 导出。

数据保存在本地 `version_db/`，不写手机。导出会生成按包/版本拆分的 `cloud/`
文件和一个合并备份；云端发布使用拆分文件。

用法：
  python version_db_tool.py list                    # 列出已记录的版本
  python version_db_tool.py show <pkg> [version]    # 查看某版本的 Hook 点状态
  python version_db_tool.py bad                     # 列出所有 HOOK_MISS / SUSPECT / PARTIAL
  python version_db_tool.py export [out.json]       # 更新 cloud/ 和合并备份
  python version_db_tool.py import <in.json|目录>   # 导入单版本、合并文件或 cloud/ 目录
"""

import json
import sys
from pathlib import Path
from datetime import datetime

# Windows consoles may default to GBK, which cannot encode the status symbols below.
if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")

ROOT = Path(__file__).resolve().parent.parent
DB = ROOT / "version_db"
# 仅作历史档案保留在 version_db，不再导出到云端 data/compat。
ARCHIVED_PACKAGES = {"com.oplus.pantanal.ums", "mark.via"}

def load_all():
    out = []
    for f in sorted(DB.glob("*/*.json")):
        if f.name.startswith("_"):
            continue
        try:
            out.append(json.loads(f.read_text(encoding="utf-8")))
        except Exception as e:
            print("跳过损坏文件:", f, e, file=sys.stderr)
    return out

def cmd_list():
    print("已记录版本：")
    for r in load_all():
        features = r.get("features", {})
        bad = sum(1 for v in features.values() if v.get("status") in ("HOOK_MISS", "SUSPECT", "PARTIAL"))
        print("  %-32s %-18s %s  %d 项功能%s" % (
            r.get("package", "?"), r.get("versionName", "?"),
            r.get("verifiedAt", "")[:10], len(features),
            " (⚠️%d 异常)" % bad if bad else ""
        ))

def cmd_show(pkg, version=None):
    found = False
    for r in load_all():
        if r.get("package") != pkg:
            continue
        if version and r.get("versionName") != version:
            continue
        found = True
        print("=" * 60)
        print("%s %s  (verified %s)" % (pkg, r.get("versionName"), r.get("verifiedAt")))
        print("来源:", r.get("source", "?"))
        if r.get("note"):
            print("备注:", r["note"])
        print()
        for fid, v in r.get("features", {}).items():
            status = v.get("status", "?")
            icon = {"OK": "✅", "HOOK_MISS": "❌", "PARTIAL": "⚠️", "SUSPECT": "❓", "UNKNOWN": "❔"}.get(status, "•")
            print("  %s %-34s %s" % (icon, fid, status))
            if v.get("hookPoint"):
                print("      Hook点:", v["hookPoint"])
            if v.get("evidence"):
                print("      证据:", v["evidence"])
            if v.get("action"):
                print("      待办:", v["action"])
        if r.get("staticAnchorTest"):
            t = r["staticAnchorTest"]
            print("\n  静态锚点测试:", t.get("result", "?"))
            print("  ⚠️", t.get("caveat", ""))
    if not found:
        print("未找到:", pkg, version or "")

def cmd_bad():
    print("需要关注的异常 Hook 点：")
    n = 0
    for r in load_all():
        for fid, v in r.get("features", {}).items():
            if v.get("status") in ("HOOK_MISS", "SUSPECT", "PARTIAL"):
                n += 1
                print("  [%s] %-32s %-32s %s" % (
                    v["status"], r.get("package", "?"), r.get("versionName", "?"), fid
                ))
                if v.get("action"):
                    print("       →", v["action"])
    if n == 0:
        print("  无")

def cmd_export(out=None):
    """导出两套结构：
       1) cloud/  —— 按包和版本拆分（index.json + <包名>/<版本>.json）
       2) 合并版 version_db_export.json —— 兼容旧工具/备份
    """
    records = load_all()
    now = datetime.now().astimezone().isoformat(timespec="seconds")

    # 1) 生成 cloud/（每个版本一个独立文件：data/compat/<pkg>/<version>.json）
    #    单版本文件的 updatedAt 保留该版本自己的 verifiedAt（真实核验时间）；
    #    index.json 的 updatedAt 用实际导出/发布时间，供 App 显示「数据更新于」。
    cloud = DB.parent / "cloud"
    cloud.mkdir(exist_ok=True)
    by_pkg = {}
    for r in records:
        pkg = r.get("package", "unknown")
        if pkg in ARCHIVED_PACKAGES:
            continue
        by_pkg.setdefault(pkg, []).append(r)
    packages_meta = []
    for pkg, vers in by_pkg.items():
        pkgdir = cloud / pkg
        pkgdir.mkdir(exist_ok=True)
        file_names = []
        for r in vers:
            ver = r.get("versionName", "unknown")
            fname = "%s.json" % ver
            # 单版本文件：保留版本记录全部字段，updatedAt 用真实 verifiedAt
            (pkgdir / fname).write_text(
                json.dumps(r, ensure_ascii=False, indent=2), encoding="utf-8")
            file_names.append(fname)
        latest = max((r.get("verifiedAt", "") for r in vers), default="")
        packages_meta.append({
            "package": pkg,
            "versions": sorted(file_names),
            "updatedAt": latest
        })
    index = {
        "schema": 2,
        "updatedAt": now,
        "latestVerifiedAt": max((p["updatedAt"] for p in packages_meta), default=""),
        "description": "Artk Tool 适配数据索引。App 只下载已安装软件的版本文件。",
        "packages": packages_meta,
        "baseUrl_note": "各版本文件路径 = data/compat/<package>/<version>.json"
    }
    (cloud / "index.json").write_text(
        json.dumps(index, ensure_ascii=False, indent=2), encoding="utf-8")

    # 2) 合并版（兼容/备份）
    merged = {
        "schema": 1,
        "exportedAt": now,
        "description": "Artk Tool Hook 点版本兼容性数据库",
        "versions": records
    }
    target = Path(out) if out else DB / "version_db_export.json"
    target.write_text(json.dumps(merged, ensure_ascii=False, indent=2), encoding="utf-8")

    print("已导出 %d 个版本 / %d 个包" % (len(records), len(by_pkg)))
    print("  cloud/  → %s（index.json + 每个版本一个文件，可直接上传 data/compat/）" % cloud)
    print("  合并版  → %s" % target)
    print("  包列表:", ", ".join(p["package"] for p in packages_meta))

def cmd_import(src):
    """支持两种输入：
       - 合并版（含 versions 数组）
       - 单版本记录（含 package + versionName）
       - 按包独立版（含 package + versions）
       - 当前 cloud/ 结构（index.json + <package>/<version>.json）
       - 旧式按包聚合 JSON 目录
    """
    p = Path(src)
    incoming = []

    def read_records(path):
        try:
            payload = json.loads(path.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError) as e:
            print("跳过无法读取的文件:", path, e, file=sys.stderr)
            return []
        if isinstance(payload, dict) and isinstance(payload.get("versions"), list):
            return payload["versions"]
        if isinstance(payload, dict) and payload.get("package") and payload.get("versionName"):
            return [payload]
        return []

    if p.is_dir():
        idx = p / "index.json"
        if idx.exists():
            meta = json.loads(idx.read_text(encoding="utf-8"))
            for entry in meta.get("packages", []):
                if isinstance(entry, dict):
                    package = entry.get("package")
                    files = entry.get("versions", [])
                elif isinstance(entry, str):
                    package, files = entry, []
                else:
                    continue
                if not package:
                    continue
                package_dir = p / package
                if package_dir.is_dir():
                    for name in files:
                        f = package_dir / name
                        if f.is_file():
                            incoming.extend(read_records(f))
                else:
                    # Backward compatibility for the previous flat <package>.json export.
                    f = p / (package + ".json")
                    if f.is_file():
                        incoming.extend(read_records(f))
        else:
            for f in sorted(p.rglob("*.json")):
                incoming.extend(read_records(f))
    else:
        incoming = read_records(p)

    n = 0
    for r in incoming:
        pkg = r.get("package")
        ver = r.get("versionName")
        if not pkg or not ver:
            continue
        target = DB / pkg / (ver + ".json")
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_text(json.dumps(r, ensure_ascii=False, indent=2), encoding="utf-8")
        n += 1
    print("已导入 %d 个版本" % n)

def main():
    if len(sys.argv) < 2:
        print(__doc__)
        return 0
    cmd = sys.argv[1]
    if cmd == "list":
        cmd_list()
    elif cmd == "show" and len(sys.argv) >= 3:
        cmd_show(sys.argv[2], sys.argv[3] if len(sys.argv) > 3 else None)
    elif cmd == "bad":
        cmd_bad()
    elif cmd == "export":
        cmd_export(sys.argv[2] if len(sys.argv) > 2 else None)
    elif cmd == "import" and len(sys.argv) >= 3:
        cmd_import(sys.argv[2])
    else:
        print(__doc__)
    return 0

if __name__ == "__main__":
    sys.exit(main())
