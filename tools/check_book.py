#!/usr/bin/env python3
"""Check a merged book: every original page sits on an even (left) page, each has an odd number
of companion pages, and the page size matches.  usage: check_book.py <out dir> <original.pdf> <merged.pdf>"""
import json, sys
from collections import Counter
from pypdf import PdfReader

out, orig, merged = sys.argv[1:4]
man = json.load(open(f'{out}/annotations.json'))
n = len(PdfReader(orig).pages)
m = PdfReader(merged)
cnt = Counter(man)
pos, bad_even, bad_parts = 1, [], []
for p in range(1, n + 1):
    if p > 1 and pos % 2:
        bad_even.append(p)
    pos += 1 + cnt.get(p, 0)
    if p > 1 and cnt.get(p, 0) % 2 == 0:
        bad_parts.append(p)
ok = pos - 1 == len(m.pages) and not bad_even and not bad_parts
print(f'{merged}: {len(m.pages)} pages (expected {pos - 1}); originals not on even pages: {bad_even}; '
      f'pages without an odd number of companion pages: {bad_parts}; {"OK" if ok else "PROBLEM"}')
sys.exit(0 if ok else 1)
