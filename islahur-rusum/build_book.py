#!/usr/bin/env python3
"""Build an A5 Bengali book (PDF + DOCX with real footnotes) from the simple markup.
Usage: build_book.py out_basename file1.txt [file2.txt ...]
"""
import re, sys, subprocess, os
from xml.sax.saxutils import escape

BN = str.maketrans('0123456789', '০১২৩৪৫৬৭৮৯')

STYLES = '''
<office:font-face-decls>
 <style:font-face style:name="Tiro Bangla" svg:font-family="'Tiro Bangla'"/>
 <style:font-face style:name="Hind Siliguri" svg:font-family="'Hind Siliguri'"/>
 <style:font-face style:name="Amiri" svg:font-family="Amiri"/>
</office:font-face-decls>
<office:styles>
 <style:default-style style:family="paragraph">
  <style:paragraph-properties fo:text-align="justify" fo:line-height="160%" fo:margin-bottom="0.18cm" fo:orphans="2" fo:widows="2"/>
  <style:text-properties style:font-name="Tiro Bangla" fo:font-size="11pt" style:font-name-complex="Tiro Bangla" style:font-size-complex="11pt" style:font-name-asian="Tiro Bangla" fo:language="bn" fo:country="BD" style:language-complex="bn" style:country-complex="BD"/>
 </style:default-style>
 <style:style style:name="Standard" style:family="paragraph"/>
 <style:style style:name="Body" style:family="paragraph"><style:paragraph-properties fo:text-indent="0.6cm"/></style:style>
 <style:style style:name="Chapter" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:break-before="page" fo:margin-top="1.2cm" fo:margin-bottom="0.6cm" fo:keep-with-next="always"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="17pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="17pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Section" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-top="0.5cm" fo:margin-bottom="0.3cm" fo:keep-with-next="always"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="13.5pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="13.5pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="SubHead" style:family="paragraph"><style:paragraph-properties fo:text-align="start" fo:margin-top="0.25cm" fo:keep-with-next="always"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="11.5pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="11.5pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Arabic" style:family="paragraph"><style:paragraph-properties fo:text-align="center" style:writing-mode="rl-tb" fo:line-height="190%" fo:keep-with-next="always"/><style:text-properties style:font-name="Amiri" fo:font-size="14.5pt" style:font-name-complex="Amiri" style:font-size-complex="14.5pt" style:language-complex="ar" style:country-complex="SA"/></style:style>
 <style:style style:name="Center" style:family="paragraph"><style:paragraph-properties fo:text-align="center"/></style:style>
 <style:style style:name="Verse" style:family="paragraph"><style:paragraph-properties fo:margin-left="1.1cm" fo:margin-bottom="0.05cm" fo:text-align="start"/><style:text-properties fo:font-style="italic" style:font-style-complex="italic"/></style:style>
 <style:style style:name="Footnote" style:family="paragraph"><style:paragraph-properties fo:margin-left="0.4cm" fo:text-indent="-0.4cm" fo:line-height="135%" fo:margin-bottom="0.05cm"/><style:text-properties fo:font-size="8.5pt" style:font-size-complex="8.5pt"/></style:style>
 <style:style style:name="Footer" style:family="paragraph"><style:paragraph-properties fo:text-align="center"/><style:text-properties fo:font-size="9pt" style:font-size-complex="9pt"/></style:style>
 <style:style style:name="TitleArabic" style:family="paragraph"><style:paragraph-properties fo:text-align="center" style:writing-mode="rl-tb" fo:margin-top="2cm" fo:margin-bottom="0.4cm"/><style:text-properties style:font-name="Amiri" fo:font-size="24pt" fo:font-weight="bold" style:font-name-complex="Amiri" style:font-size-complex="24pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Title" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.3cm"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="26pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="26pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Subtitle" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="1.4cm"/><style:text-properties fo:font-size="12.5pt" style:font-size-complex="12.5pt"/></style:style>
 <style:style style:name="Author" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.1cm"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="15pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="15pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Small" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="1.2cm"/><style:text-properties fo:font-size="10.5pt" style:font-size-complex="10.5pt"/></style:style>
 <style:style style:name="Label" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.05cm"/><style:text-properties fo:font-size="10.5pt" style:font-size-complex="10.5pt"/></style:style>
 <style:style style:name="Translator" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="1.6cm"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="13pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="13pt" style:font-weight-complex="bold"/></style:style>
</office:styles>
<office:automatic-styles>
 <style:page-layout style:name="pm1"><style:page-layout-properties fo:page-width="14.8cm" fo:page-height="21cm" fo:margin-top="1.7cm" fo:margin-bottom="1.5cm" fo:margin-left="1.8cm" fo:margin-right="1.8cm" style:footnote-max-height="7cm"><style:footnote-sep style:width="0.018cm" style:distance-before-sep="0.1cm" style:distance-after-sep="0.1cm" style:adjustment="left" style:rel-width="30%" style:color="#000000"/></style:page-layout-properties><style:footer-style><style:header-footer-properties fo:min-height="0.6cm" fo:margin-top="0.3cm"/></style:footer-style></style:page-layout>
</office:automatic-styles>
<office:master-styles>
 <style:master-page style:name="Standard" style:page-layout-name="pm1"><style:footer><text:p text:style-name="Footer"><text:page-number text:select-page="current">1</text:page-number></text:p></style:footer></style:master-page>
</office:master-styles>
'''

def inline(s, notes, counter):
    out = []
    pos = 0
    for m in re.finditer(r'\[\^([^\]]+)\]', s):
        out.append(escape(s[pos:m.start()]))
        key = m.group(1)
        counter[0] += 1
        lab = str(counter[0]).translate(BN)
        body = escape(notes.get(key, ''))
        out.append(f'<text:note text:id="n{counter[1]}_{counter[0]}" text:note-class="footnote"><text:note-citation text:label="{lab}">{lab}</text:note-citation><text:note-body><text:p text:style-name="Footnote">{body}</text:p></text:note-body></text:note>')
        pos = m.end()
    out.append(escape(s[pos:]))
    return ''.join(out)

def p(style, xml):
    return f'<text:p text:style-name="{style}">{xml}</text:p>'

def build_file(text, fileno, meta):
    notes = {}
    lines = []
    for ln in text.split('\n'):
        m = re.match(r'^\s*\[\^([^\]]+)\]:\s*(.*)$', ln)
        if m:
            notes[m.group(1)] = m.group(2).strip()
        else:
            lines.append(ln)
    counter = [0, fileno]
    body = []
    para = []
    def flush():
        if para:
            body.append(p('Body', inline(' '.join(para), notes, counter)))
            para.clear()
    for ln in lines:
        s = ln.strip()
        if not s:
            flush(); continue
        if s.startswith('%'):
            k, _, v = s[1:].partition(':'); meta[k.strip()] = v.strip(); continue
        if s.startswith('# '):
            flush(); counter[0] = 0
            body.append(p('Chapter', inline(s[2:], notes, counter))); continue
        if s.startswith('## '):
            flush(); body.append(p('Section', inline(s[3:], notes, counter))); continue
        if s.startswith('@sub:'):
            flush(); body.append(p('SubHead', inline(s[5:].strip(), notes, counter))); continue
        if s.startswith('@ar:'):
            flush(); body.append(p('Arabic', escape(s[4:].strip()))); continue
        if s.startswith('@center:'):
            flush(); body.append(p('Center', inline(s[8:].strip(), notes, counter))); continue
        if s.startswith('|'):
            flush(); body.append(p('Verse', inline(s[1:].strip(), notes, counter))); continue
        para.append(s)
    flush()
    return body

def title_page(meta):
    if 'title' not in meta:
        return []
    t = []
    if meta.get('title_ar'): t.append(p('TitleArabic', escape(meta['title_ar'])))
    t.append(p('Title', escape(meta['title'])))
    if meta.get('subtitle'): t.append(p('Subtitle', escape(meta['subtitle'])))
    if meta.get('author'): t.append(p('Author', escape(meta['author'])))
    t.append(p('Small', escape(meta.get('extra', ''))))
    if meta.get('translator'):
        t.append(p('Label', 'অনুবাদ'))
        t.append(p('Translator', escape(meta['translator'])))
    if meta.get('publisher'): t.append(p('Author', escape(meta['publisher'])))
    return t

def main():
    out = sys.argv[1]
    meta = {}
    bodies = []
    for i, f in enumerate(sys.argv[2:]):
        bodies += build_file(open(f, encoding='utf-8').read(), i, meta)
    content = title_page(meta) + bodies
    doc = ('<?xml version="1.0" encoding="UTF-8"?>\n<office:document xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" '
           'xmlns:style="urn:oasis:names:tc:opendocument:xmlns:style:1.0" xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0" '
           'xmlns:fo="urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0" xmlns:svg="urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0" '
           'office:version="1.2" office:mimetype="application/vnd.oasis.opendocument.text">'
           + STYLES + '<office:body><office:text>' + '\n'.join(content) + '</office:text></office:body></office:document>')
    fodt = out + '.fodt'
    open(fodt, 'w', encoding='utf-8').write(doc)
    d = os.path.dirname(os.path.abspath(out))
    for fmt in ('pdf', 'docx'):
        subprocess.run(['soffice', '--headless', '--convert-to', fmt, '--outdir', d, fodt], check=True, capture_output=True)
    print('built', out + '.pdf', out + '.docx')

if __name__ == '__main__':
    main()
