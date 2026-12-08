"""Clean an OpenITI text slice into paragraphs and split into chunks.
usage: tools_clean_openiti.py SRC START END OUT_FULL CHUNK_DIR TARGET_CHARS [strip_fn_markers]"""
import re, sys
src, a, b, out, cdir, target = sys.argv[1], int(sys.argv[2]), int(sys.argv[3]), sys.argv[4], sys.argv[5], int(sys.argv[6])
strip_fn = len(sys.argv) > 7
lines = open(src, encoding='utf-8').read().split('\n')[a-1:b]
paras, cur = [], []
for l in lines:
    if l.startswith('# Page') or re.fullmatch(r'### \| \[ص: \d+\]', l.strip()):
        continue
    if l.startswith('~~'):
        cur.append(l[2:])
        continue
    if cur: paras.append(' '.join(cur)); cur = []
    if l.startswith('### | '): cur = ['## ' + l[6:]]
    elif l.startswith('# '): cur = [l[2:]]
    elif l.strip(): cur = [l]
if cur: paras.append(' '.join(cur))
def clean(p):
    p = re.sub(r'PageV\d+P\d+', '', p)
    p = re.sub(r'\bms\d+\b', '', p)
    if strip_fn: p = re.sub(r'\s?\(\d+\)\s?(?=[\s.,،:؛)]|$)', ' ', p)
    p = re.sub(r'\s+', ' ', p).strip()
    p = re.sub(r' ([.,،:؛])', r'\1', p)
    return p
paras = [clean(p) for p in paras if clean(p) and clean(p) != '##']
open(out, 'w', encoding='utf-8').write('\n\n'.join(paras) + '\n')
chunks, cur, n = [], [], 0
for p in paras:
    if n and n + len(p) > target:
        chunks.append(cur); cur, n = [], 0
    cur.append(p); n += len(p)
if cur: chunks.append(cur)
for i, c in enumerate(chunks, 1):
    open(f'{cdir}/part{i}.txt', 'w', encoding='utf-8').write('\n\n'.join(c) + '\n')
print(len(paras), 'paras', len(chunks), 'chunks', [sum(map(len, c)) for c in chunks])
