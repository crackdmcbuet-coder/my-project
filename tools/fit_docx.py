#!/usr/bin/env python3
"""Tune a Word edition so that no section ends on a nearly empty page.

usage: python3 tools/fit_docx.py <e1|e2|e3|m1|m2|m3>

Builds the .docx (./make_docx.sh), renders it with LibreOffice, and looks at the last page of every companion
section.  Where that page is nearly empty (only a line or two spilled over) the section's text is reduced one
step (100% -> 94% -> 88% -> 82%, i.e. 12pt -> about 10pt at the smallest) and the book is rebuilt.  A section
that still spills at 82% goes back to 100%.  The result is written to docx_fit/<code>.json, which make_docx.sh
reads.  Word lays text out a little differently from LibreOffice, so this reduces stray pages; it cannot
guarantee there are none."""
import json, os, re, shutil, subprocess, sys, tempfile
import numpy as np
from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
STEPS = [1.0, 0.94, 0.88, 0.82]
SPARSE = 0.16          # last page counts as "nearly empty" when its content ends in the top 16% of the page


def build(code):
    out = subprocess.run(['./make_docx.sh', code, '--print-path'], cwd=ROOT, capture_output=True, text=True, check=True).stdout
    return os.path.join(ROOT, re.search(r'^PATH=(.*)$', out, re.M).group(1))


def measure(docx):
    """-> list of sections: {'pdf': original page number, 'pages': n, 'tail': fill of last page (0..1)}, and blank pages"""
    tmp = tempfile.mkdtemp(prefix='fitdocx-')
    try:
        prof = 'file://' + os.path.join(tmp, 'profile')
        subprocess.run(['soffice', f'-env:UserInstallation={prof}', '--headless', '--convert-to', 'pdf', '--outdir', tmp, docx],
                       capture_output=True, check=True, timeout=900)
        pdf = os.path.join(tmp, os.path.basename(docx)[:-5] + '.pdf')
        lst = subprocess.run(['pdfimages', '-list', pdf], capture_output=True, text=True).stdout.splitlines()[2:]
        pic_pages = sorted({int(l.split()[0]) for l in lst if l.strip()})
        subprocess.run(['pdftoppm', '-r', '14', '-gray', '-png', pdf, os.path.join(tmp, 't')], check=True, stderr=subprocess.DEVNULL)
        files = sorted((f for f in os.listdir(tmp) if f.startswith('t-')), key=lambda f: int(re.search(r'(\d+)\.png$', f).group(1)))
        fill = []
        for f in files:
            a = np.asarray(Image.open(os.path.join(tmp, f)))
            rows = np.where((a < 200).any(axis=1))[0]
            fill.append(0.0 if len(rows) == 0 else (rows[-1] + 1) / a.shape[0])
        n = len(files)
        sections, blank = [], []
        for k, p in enumerate(pic_pages):
            last = (pic_pages[k + 1] - 1) if k + 1 < len(pic_pages) else n
            comp = list(range(p + 1, last + 1))
            blank += [q for q in comp if fill[q - 1] == 0.0]
            if comp:
                sections.append({'pdf': k + 1, 'pages': len(comp), 'tail': fill[comp[-1] - 1]})
        return sections, blank, n
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


def main(code):
    os.makedirs(os.path.join(ROOT, 'docx_fit'), exist_ok=True)
    path = os.path.join(ROOT, 'docx_fit', f'{code}.json')
    scales, gave_up = {}, set()
    json.dump(scales, open(path, 'w'))
    for rnd in range(len(STEPS) + 1):
        docx = build(code)
        sections, blank, n = measure(docx)
        bad = [s for s in sections if s['pages'] > 1 and s['tail'] < SPARSE]
        print(f'{code} round {rnd}: {n} pages, blank {blank}, nearly empty last pages {len(bad)}, reduced sections {len(scales)}', flush=True)
        todo = [s for s in bad if s['pdf'] not in gave_up]
        if not todo:
            break
        for s in todo:
            cur = scales.get(str(s['pdf']), 1.0)
            i = STEPS.index(cur)
            if i + 1 < len(STEPS):
                scales[str(s['pdf'])] = STEPS[i + 1]
            else:                       # the smallest size did not help: keep full-size text
                scales.pop(str(s['pdf']), None)
                gave_up.add(s['pdf'])
        json.dump(dict(sorted(scales.items(), key=lambda kv: int(kv[0]))), open(path, 'w'), indent=0)
    print(f'{code} done: {n} pages; reduced {len(scales)} sections {dict(sorted(scales.items(), key=lambda kv: int(kv[0])))}; '
          f'left spilling: {sorted(gave_up)}; blank pages: {blank}')


if __name__ == '__main__':
    main(sys.argv[1])
