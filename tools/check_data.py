#!/usr/bin/env python3
"""Validate a data file for build.mjs: python3 tools/check_data.py <file> [first_page last_page]"""
import re, sys
need = {'H': 3, 'S': 4, 'I': 3, 'W': 3, 'P': 3, 'N': 1, 'C': 1, 'T': 1, 'Q': 4, 'E': 1}
path = sys.argv[1]
bad = 0; pages = {}; cur = None
for n, raw in enumerate(open(path, encoding='utf8'), 1):
    line = raw.strip()
    if not line or line.startswith('//'): continue
    if line.startswith('==='):
        parts = [x.strip() for x in line[3:].split('|')]
        if not parts[0].isdigit(): print(f'{n}: bad page header: {line}'); bad += 1; continue
        cur = int(parts[0])
        if cur in pages: print(f'{n}: duplicate page {cur}'); bad += 1
        pages[cur] = 1; continue
    if cur is None: print(f'{n}: content before first page'); bad += 1; continue
    if line == '>>>': pages[cur] += 1; continue
    m = re.match(r'^([HSIWPNCTQE]):\s*(.*)$', line)
    if not m: print(f'{n}: unknown line: {line[:80]}'); bad += 1; continue
    f = [x.strip() for x in re.split(r' \|(?: |$)', m.group(2))]
    if len(f) != need[m.group(1)]:
        print(f'{n}: {m.group(1)} needs {need[m.group(1)]} fields, got {len(f)}: {line[:90]}'); bad += 1
    elif m.group(1) != 'W' and m.group(1) != 'Q' and any(x == '' for x in f):
        print(f'{n}: empty field: {line[:90]}'); bad += 1
    elif m.group(1) == 'Q' and (f[0] == '' or f[1] == ''):
        print(f'{n}: Q needs a label and a question: {line[:90]}'); bad += 1
even = [p for p, k in pages.items() if k % 2 == 0]
if even: print('pages with an EVEN number of parts (must be 1, 3 or 5):', even); bad += 1
if len(sys.argv) > 3:
    want = set(range(int(sys.argv[2]), int(sys.argv[3]) + 1))
    if want - set(pages): print('missing pages:', sorted(want - set(pages))); bad += 1
    if set(pages) - want: print('pages outside range:', sorted(set(pages) - want)); bad += 1
print(f'{path}: {len(pages)} pages, {"OK" if not bad else str(bad) + " PROBLEM(S)"}')
sys.exit(1 if bad else 0)
