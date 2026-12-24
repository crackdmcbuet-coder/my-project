"""Merge the separately printed parts of a book into one PDF.

usage: merge.py OUT.pdf TITLE part1.pdf part2.pdf ...

Keeps every part's outline, and turns the table-of-contents links (printed as
https://toc.invalid/#anchor placeholders) into real links to the anchor's page.
"""
import os
import sys

from pypdf import PdfReader, PdfWriter
from pypdf.generic import ArrayObject, FloatObject, NameObject, NullObject

MARK = "toc.invalid/#"
out, title, files = sys.argv[1], sys.argv[2], sys.argv[3:]
w = PdfWriter()
dest = {}
base = 0
for f in files:
    r = PdfReader(f)
    for name, d in r.named_destinations.items():
        try:
            pn = r.get_destination_page_number(d)
        except Exception:
            continue
        if pn is None or pn < 0:
            continue
        top = None
        try:
            top = d.top
        except Exception:
            pass
        dest.setdefault(name.lstrip("/"), (base + pn, top))
    stem = os.path.splitext(os.path.basename(f))[0]
    dest.setdefault(stem, (base, None))  # a part's own name (ch01, ...) means its first page
    w.append(r, import_outline=True)
    base += len(r.pages)

fixed = missing = 0
for page in w.pages:
    for a in page.get("/Annots", []) or []:
        a = a.get_object()
        act = a.get("/A")
        if act is None:
            continue
        act = act.get_object()
        uri = str(act.get("/URI", ""))
        if act.get("/S") != "/URI" or MARK not in uri:
            continue
        key = uri.split("#", 1)[1]
        if key not in dest:
            missing += 1
            print('no target:', key, file=sys.stderr)
            continue
        pi, top = dest[key]
        a[NameObject("/Dest")] = ArrayObject([
            w.pages[pi].indirect_reference, NameObject("/XYZ"), NullObject(),
            FloatObject(top) if top is not None else NullObject(), NullObject(),
        ])
        del a["/A"]
        fixed += 1

w.add_metadata({"/Title": title})
with open(out, "wb") as fh:
    w.write(fh)
print(f"pages: {base}; contents links: {fixed} linked, {missing} without a target")
