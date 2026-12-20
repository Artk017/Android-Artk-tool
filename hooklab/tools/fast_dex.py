#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
快速 DEX 方法提取器 —— 不反编译，只读 dex 索引表，秒级定位类的方法列表。

原理：dex 的 method_ids 表里每条记录自带 class_idx + name_idx + proto_idx，
直接遍历就能得到「哪个类有哪些方法」，完全不需要解析 class_defs / class_data，
更不需要 jadx 全量反编译（262MB / 21 dex 要 4 分钟）。

对比：本工具 1-3 秒。

用法：
  python fast_dex.py <apk> <类名关键字> [更多关键字...]
"""

import sys
import zipfile
import struct
import re
import time
from collections import defaultdict

def uleb128(data, off):
    result = 0
    shift = 0
    while True:
        b = data[off]
        off += 1
        result |= (b & 0x7f) << shift
        if not (b & 0x80):
            break
        shift += 7
    return result, off

def mutf8_decode(raw):
    try:
        return raw.decode("utf-8")
    except UnicodeDecodeError:
        out = bytearray()
        i = 0
        while i < len(raw):
            if raw[i] == 0xC0 and i + 1 < len(raw) and raw[i + 1] == 0x80:
                out.append(0)
                i += 2
            else:
                out.append(raw[i])
                i += 1
        return out.decode("utf-8", "ignore")

class Dex:
    def __init__(self, data):
        self.d = data
        h = struct.unpack_from("<20I", data, 0x20)
        self.string_size, self.string_off = h[6], h[7]
        self.type_size,   self.type_off   = h[8], h[9]
        self.proto_size,  self.proto_off  = h[10], h[11]
        self.method_size, self.method_off = h[14], h[15]
        # 预解析所有字符串（定长表，快）
        self.strings = []
        for i in range(self.string_size):
            off = struct.unpack_from("<I", data, self.string_off + i * 4)[0]
            _, p = uleb128(data, off)
            end = data.index(b"\x00", p)
            self.strings.append(mutf8_decode(data[p:end]))

    def type_name(self, idx):
        if idx == 0 or idx >= self.type_size:
            return "?"
        sidx = struct.unpack_from("<I", self.d, self.type_off + idx * 4)[0]
        return self.strings[sidx] if sidx < len(self.strings) else "?"

    def proto_sig(self, idx):
        if idx >= self.proto_size:
            return ("?", [])
        shorty_idx, ret_idx, params_off = struct.unpack_from("<III", self.d, self.proto_off + idx * 12)
        ret = self.type_name(ret_idx)
        params = []
        if params_off:
            n = struct.unpack_from("<I", self.d, params_off)[0]
            for i in range(n):
                t = struct.unpack_from("<H", self.d, params_off + 4 + i * 2)[0]
                params.append(self.type_name(t))
        return ret, params

    def methods_by_class(self):
        """直接遍历 method_ids（自带 class_idx），按类分组。"""
        out = defaultdict(list)
        for i in range(self.method_size):
            cidx, pidx, nidx = struct.unpack_from("<HHI", self.d, self.method_off + i * 8)
            cls = self.type_name(cidx)
            name = self.strings[nidx] if nidx < len(self.strings) else "?"
            ret, params = self.proto_sig(pidx)
            out[cls].append((name, ret, tuple(params)))
        return out

def scan(apk, keywords):
    z = zipfile.ZipFile(apk)
    dex_names = [n for n in z.namelist() if re.fullmatch(r"classes\d*\.dex", n)]
    result = defaultdict(set)
    for n in dex_names:
        data = z.read(n)
        if data[:4] != b"dex\n":
            continue
        for cls, methods in Dex(data).methods_by_class().items():
            for kw in keywords:
                if kw in cls:
                    result[cls].update(methods)
    return result

def main():
    if len(sys.argv) < 3:
        print(__doc__)
        return 0
    apk = sys.argv[1]
    kws = [a for a in sys.argv[2:] if not a.startswith("--")]
    t0 = time.time()
    res = scan(apk, kws)
    print("耗时 %.2fs，命中 %d 个类\n" % (time.time() - t0, len(res)))
    for cls, methods in sorted(res.items()):
        print("== %s (%d methods) ==" % (cls, len(methods)))
        for name, ret, params in sorted(methods):
            print("  %s %s(%s)" % (ret, name, ", ".join(params)))
        print()
    return 0

if __name__ == "__main__":
    sys.exit(main())
