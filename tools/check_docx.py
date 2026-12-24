#!/usr/bin/env python3
"""Check a Word edition against its data: every text field of every data line must be present in the
.docx, and there must be one picture per original page.  usage: check_docx.py <data dir> <original.pdf> <book.docx>"""
import glob, html, re, sys, zipfile
from pypdf import PdfReader

data, orig, docx = sys.argv[1:4]
z = zipfile.ZipFile(docx)
xml = z.read('word/document.xml').decode('utf8')
text = html.unescape(''.join(re.findall(r'<w:t[^>]*>([^<]*)</w:t>', xml)))
norm = lambda s: re.sub(r'\s+', '', s)
hay = norm(text)
missing, fields = [], 0
for f in sorted(glob.glob(f'{data}/*.txt')):
    for n, line in enumerate(open(f, encoding='utf8'), 1):
        m = re.match(r'^([HSIWPNCTQE]):\s*(.*)$', line.strip())
        if not m:
            continue
        for fld in re.split(r' \|(?: |$)', m.group(2)):
            fld = fld.strip()
            if not fld:
                continue
            # a trailing Bengali "(speaker)" tag is printed as a separate run; "↵" is a line break
            for piece in re.split(r'↵', fld):
                piece = norm(piece)
                if not piece:
                    continue
                fields += 1
                if piece not in hay:
                    tagless = norm(re.sub(r'\s*\(([\u0980-\u09FF\s\d/,-]+)\)$', '', fld))
                    if tagless and tagless in hay:
                        continue
                    missing.append(f'{f}:{n}: {fld[:70]}')
pages = len(PdfReader(orig).pages)
pics = len([n for n in z.namelist() if n.startswith('word/media/')])
drawings = xml.count('<w:drawing>')
ok = not missing and pics == pages == drawings
print(f'{docx}: {fields} text fields checked, missing {len(missing)}; pictures {pics} / drawings {drawings} / original pages {pages}; '
      f'{"OK" if ok else "PROBLEM"}')
for m in missing[:15]:
    print('  missing:', m)
sys.exit(0 if ok else 1)
