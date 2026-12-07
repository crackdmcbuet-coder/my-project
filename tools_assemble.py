"""Join part files into one text, merging sentences split across files.
usage: tools_assemble.py OUT [--head TEXT] file1 [file2 ...]   ('--head' inserts a line)"""
import sys, re
out = sys.argv[1]; args = sys.argv[2:]
body, notes = [], []
pending_join = False
i = 0
while i < len(args):
    if args[i] == '--head':
        body.append(args[i+1]); pending_join = False; i += 2; continue
    lines = open(args[i], encoding='utf-8').read().rstrip('\n').split('\n')
    i += 1
    b = [l for l in lines if not re.match(r'^\[\^[^\]]+\]:', l)]
    notes += [l for l in lines if re.match(r'^\[\^[^\]]+\]:', l)]
    while b and not b[0].strip(): b.pop(0)
    while b and not b[-1].strip(): b.pop()
    if pending_join and b and body:
        body[-1] = body[-1].rstrip() + ' ' + b.pop(0).lstrip()
    body += b
    last = body[-1].strip() if body else ''
    pending_join = bool(last) and not re.search(r'[।?!:”»)\]’"]$', last) and not last.startswith(('#', '@'))
    if pending_join: print('join after', args[i-1], '…', last[-40:])
text = []
for l in body:
    if text and l.strip() and text[-1].strip(): text.append('')
    text.append(l)
open(out, 'w', encoding='utf-8').write('\n'.join(text).rstrip() + '\n\n' + '\n'.join(notes) + '\n')
