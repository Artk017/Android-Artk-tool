#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
批量下载 com.heytap.market 的 CN 版本 APK，测试 StaticProbe 锚点命中率。

用途：
  验证我们静默检测用的静态锚点，在不同版本的软件商店里是否仍然命中。
  命中率高 = 锚点稳；某个版本大量 MISS = 该版本改名了，需要补锚点。

下载源：apk.now（APKMirror 详情页被 Cloudflare 拦，apk.now 全程可直连）
链路：版本列表页 → 详情页 → /download/xxx → /download/log/<id> → 302 → CDN 直链

用法：
  python tools/anchor_test.py list                 # 列出所有 CN 版本
  python tools/anchor_test.py fetch 6              # 下载最近 6 个 CN 版本并测锚点
  python tools/anchor_test.py fetch 12-12-1 15-10-2   # 下载指定版本
  python tools/anchor_test.py test                 # 只测 apks/ 目录里的 APK（不下载）
  python tools/anchor_test.py fetch 6 --keep-apk    # 保留 APK（默认测完删除以省空间）

输出：
  apks/                         下载的 APK（默认测完删）
  reports/anchor_report.md      命中率表格报告
"""

import os
import re
import sys
import time
import shutil
import urllib.request
import urllib.error
from pathlib import Path

# ---------------------------------------------------------------- 配置
BASE = "https://apk.now"
LIST_URL = BASE + "/apk/heytap/app-market/"
UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

ROOT = Path(__file__).resolve().parent.parent
APK_DIR = ROOT / "apks"
REPORTS = ROOT / "reports"
REPORT = REPORTS / "anchor_report.md"

# 与 ArtkEntry / StaticProbe.kt 中 ANCHORS 对 Market 的定义保持一致
# featureId → 候选锚点组（每组内所有字符串必须出现，组间 OR）
MARKET_ANCHORS = {
    "market_remove_splash_ads":   [["SplashDtoV4"], ["getSplashData"]],
    "market_remove_update_ads":   [["processData", "mDataUtil"], ["processData", "no2"]],
    "market_remove_mine_ads":     [["MineFragment"], ["MineActionBarView"]],
    "market_expand_update_list":  [["UpdateListAdapter"], ["ExpUpdateListAdapter"]],
    "market_remove_search_ads":   [["SearchHomeCardAdapterPresenter"]],
}

# ---------------------------------------------------------------- HTTP
def http(url, timeout=60, binary=False):
    req = urllib.request.Request(url, headers={
        "User-Agent": UA,
        "Accept": "*/*" if binary else "text/html,application/xhtml+xml",
        "Accept-Language": "en-US,en;q=0.9",
    })
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return r.read() if binary else r.read().decode("utf-8", "ignore")

def http_final_url(url, timeout=30):
    """跟随 302，返回最终 URL 和 Content-Length（不下载内容）。"""
    req = urllib.request.Request(url, headers={"User-Agent": UA, "Accept": "*/*"})
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return r.geturl(), int(r.headers.get("Content-Length", 0))

# ---------------------------------------------------------------- 版本列表
def list_cn_versions():
    html = http(LIST_URL)
    slugs = re.findall(r'href="/apk/heytap/app-market/app-market-([^"]+)-release/"', html)
    # CN 版 = 纯数字版本（无 _in/_gl/_eu/_global 后缀）
    cn = [s for s in dict.fromkeys(slugs) if re.fullmatch(r"\d+(-\d+)+", s)]
    # 按版本号降序（大版本在前）
    cn.sort(key=lambda s: tuple(int(x) for x in s.split("-")), reverse=True)
    return cn

# ---------------------------------------------------------------- 下载链路
def version_download_url(slug):
    """解析出该版本的 CDN 直链。"""
    detail = BASE + "/apk/heytap/app-market/app-market-%s-release/" % slug
    html = http(detail)
    # 找二级下载页
    m = re.search(r'href="(/apk/heytap/app-market/app-market-%s-release/[^"]*apk-download/)"' % re.escape(slug), html)
    if not m:
        # 宽松匹配：任意 apk-download 链接
        m = re.search(r'href="(/apk/heytap/app-market/[^"]*apk-download/)"', html)
    if not m:
        raise RuntimeError("找不到二级下载页: " + detail)
    # 关键：二级页 URL 形如 /apk/.../app-market-12-12-1-android-apk-download/
    # 真正的确认页是 /download/app-market-12-12-1-android-apk-download/（根路径）
    filename = m.group(1).rstrip("/").split("/")[-1]
    confirm = BASE + "/download/" + filename + "/"
    html2 = http(confirm)
    # 找 /download/log/<id>
    m2 = re.search(r'/download/log/(\d+)', html2)
    if not m2:
        raise RuntimeError("找不到 download/log id: " + confirm)
    log_url = BASE + "/download/log/" + m2.group(1)
    final, size = http_final_url(log_url)
    return final, size

def download(url, dest, size_hint=0):
    """流式下载，带进度。"""
    req = urllib.request.Request(url, headers={"User-Agent": UA, "Accept": "*/*"})
    tmp = str(dest) + ".part"
    with urllib.request.urlopen(req, timeout=180) as r, open(tmp, "wb") as f:
        total = int(r.headers.get("Content-Length", 0)) or size_hint
        done = 0
        last = 0
        while True:
            chunk = r.read(1024 * 256)
            if not chunk:
                break
            f.write(chunk)
            done += len(chunk)
            pct = int(done * 100 / total) if total else 0
            if pct >= last + 10:
                print("    %d%% (%.1f/%.1f MB)" % (pct, done / 1048576, total / 1048576), flush=True)
                last = pct
    os.replace(tmp, dest)
    return dest.stat().st_size

# ---------------------------------------------------------------- 锚点检测
def dex_strings(apk):
    """解包 APK 全部 classes*.dex 并提取可打印字符串（纯 Python，不依赖 strings 命令）。

    Android 设备上用 `unzip -p ... | strings`；Windows 本地没有 strings，
    这里用 zipfile + 正则提取 ASCII 串，效果等价（锚点全是 ASCII 类名/方法名）。
    """
    import zipfile
    out = []
    pat = re.compile(rb"[\x20-\x7e]{4,}")  # 可打印 ASCII，长度 >= 4
    try:
        with zipfile.ZipFile(apk) as z:
            names = [n for n in z.namelist() if re.fullmatch(r"classes\d*\.dex", n)]
            for n in names:
                data = z.read(n)
                out.extend(m.group().decode("ascii", "ignore") for m in pat.finditer(data))
    except Exception as e:
        print("  dex_strings 失败: %s" % e, file=sys.stderr)
    return "\n".join(out)

def test_anchors(text):
    """返回 {featureId: (ok, hit)}"""
    out = {}
    for fid, groups in MARKET_ANCHORS.items():
        hit = None
        for g in groups:
            if all(a in text for a in g):
                hit = "+".join(g)
                break
        out[fid] = (hit is not None, hit or "MISS")
    return out

def version_name(apk):
    """从 APK 的 AndroidManifest.xml 里粗提 versionName（二进制 XML 里是明文字符串）。"""
    data = apk.read_bytes()[:3_000_000]
    m = re.search(rb"[\x20-\x7e]{0,20}(2[0-9]\.\d+\.\d+(?:_CN)?|\d{1,2}\.\d+\.\d+)[\x00-\x1f]", data)
    return m.group(1).decode() if m else "?"

# ---------------------------------------------------------------- 主流程
def cmd_list():
    cn = list_cn_versions()
    print("CN 版本共 %d 个（apk.now，无地区后缀）：" % len(cn))
    for i, s in enumerate(cn):
        print("  %2d. %s" % (i, s.replace("-", ".")))
    return cn

def cmd_fetch(selectors, keep=False):
    APK_DIR.mkdir(exist_ok=True)
    cn = list_cn_versions()

    if len(selectors) == 1 and selectors[0].isdigit():
        count = int(selectors[0])
        targets = cn[:count]
    else:
        # 支持 12-12-1 和 12.12.1 两种写法
        wanted = [s.replace(".", "-") for s in selectors]
        targets = [s for s in cn if s in wanted]
        missing = [s for s in wanted if s not in cn]
        if missing:
            print("未找到版本（用 list 查看）:", missing, file=sys.stderr)

    if not targets:
        print("没有要下载的版本", file=sys.stderr)
        return 1

    print("准备下载 %d 个版本: %s" % (len(targets), [t.replace("-", ".") for t in targets]))
    results = []
    for slug in targets:
        apk = APK_DIR / ("market-%s.apk" % slug)
        print("\n[%s]" % slug.replace("-", "."))
        try:
            if not apk.exists():
                url, size = version_download_url(slug)
                print("  CDN: %s (%.1f MB)" % (url.split("/")[-1], size / 1048576))
                got = download(url, apk, size)
                print("  下载完成 %.1f MB" % (got / 1048576))
            else:
                print("  已存在，跳过下载")

            text = dex_strings(apk)
            print("  dex strings: %.1f MB" % (len(text) / 1048576))
            r = test_anchors(text)
            results.append((slug, r))
            for fid, (ok, hit) in r.items():
                print("    %-30s %s  %s" % (fid, "OK  " if ok else "MISS", hit))

            if not keep:
                apk.unlink()
                print("  已删除 APK（--keep-apk 可保留）")
        except Exception as e:
            print("  失败: %s: %s" % (type(e).__name__, e), file=sys.stderr)
            results.append((slug, None))

    write_report(results)
    return 0

def cmd_test():
    """只测 market_versions/ 里已存在的 APK。"""
    if not APK_DIR.exists():
        print("目录不存在:", APK_DIR, file=sys.stderr)
        return 1
    results = []
    for apk in sorted(APK_DIR.glob("*.apk")):
        print("[%s]" % apk.name)
        text = dex_strings(apk)
        if not text:
            print("  无法读取 dex")
            results.append((apk.stem, None))
            continue
        r = test_anchors(text)
        results.append((apk.stem, r))
        for fid, (ok, hit) in r.items():
            print("  %-30s %s  %s" % (fid, "OK  " if ok else "MISS", hit))
    write_report(results)
    return 0

def write_report(results):
    lines = [
        "# com.heytap.market CN 版本 锚点命中率报告",
        "",
        "生成时间: %s" % time.strftime("%Y-%m-%d %H:%M:%S"),
        "锚点来源: 本脚本 MARKET_ANCHORS + app/src/main/java/com/artk/tool/core/StaticProbe.kt",
        "",
        "| 版本 | " + " | ".join(MARKET_ANCHORS.keys()) + " | 命中率 |",
        "|---|" + "---|" * (len(MARKET_ANCHORS) + 1),
    ]
    for slug, r in results:
        if not r:
            lines.append("| %s | %s | - |" % (slug.replace("-", "."), "下载失败" ))
            continue
        cells = []
        ok_count = 0
        for fid in MARKET_ANCHORS:
            ok, hit = r[fid]
            cells.append(("OK" if ok else "MISS") + ((" (" + hit + ")") if ok else ""))
            if ok:
                ok_count += 1
        rate = "%d/%d" % (ok_count, len(MARKET_ANCHORS))
        lines.append("| %s | %s | %s |" % (slug.replace("-", "."), " | ".join(cells), rate))
    REPORTS.mkdir(exist_ok=True)
    REPORT.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print("\n报告已写入: %s" % REPORT)

def main():
    if len(sys.argv) < 2:
        print(__doc__)
        return 0
    cmd = sys.argv[1].lower()
    keep = "--keep-apk" in sys.argv
    if cmd == "list":
        cmd_list()
        return 0
    elif cmd == "fetch":
        return cmd_fetch([a for a in sys.argv[2:] if not a.startswith("--")], keep)
    elif cmd == "test":
        return cmd_test()
    else:
        print(__doc__)
        return 1

if __name__ == "__main__":
    sys.exit(main())
