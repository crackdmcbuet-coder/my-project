#!/usr/bin/env python3
"""Interleave the original book pages with the generated উচ্চারণ ও অর্থ pages.

Usage: python3 merge.py <original.pdf> [output.pdf]

Layout: cover first, then every original page (left/even) is followed by its
annotation page(s) (right/odd), so a two-page view shows them side by side.
"""
import json
import sys
from pathlib import Path

from pypdf import PdfReader, PdfWriter

import os

root = Path(__file__).parent
ann_dir = root / os.environ.get("OUT_DIR", "output")
src = Path(sys.argv[1])
out = Path(sys.argv[2]) if len(sys.argv) > 2 else ann_dir / "English_For_Today_Class_1_Uccharon_Ortho.pdf"
title = os.environ.get("BOOK_TITLE", "English for Today — Class One (উচ্চারণ ও অর্থসহ)")

orig = PdfReader(str(src))
ann = PdfReader(str(ann_dir / "annotations.pdf"))
manifest = json.loads((ann_dir / "annotations.json").read_text())
assert len(manifest) == len(ann.pages), (len(manifest), len(ann.pages))

by_page = {}
for idx, pdf_page in enumerate(manifest):
    by_page.setdefault(pdf_page, []).append(idx)

w = PdfWriter()
missing = []
for n in range(1, len(orig.pages) + 1):
    w.add_page(orig.pages[n - 1])
    if n in by_page:
        for idx in by_page[n]:
            w.add_page(ann.pages[idx])
    else:
        missing.append(n)

w.add_metadata({"/Title": title})
w.compress_identical_objects()
with open(out, "wb") as f:
    w.write(f)
print(f"wrote {out} : {len(w.pages)} pages; original pages without annotation: {missing}")
