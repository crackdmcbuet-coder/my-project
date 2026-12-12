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
 <style:style style:name="ChapSub" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.5cm" fo:keep-with-next="always"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="12pt" fo:font-weight="600" style:font-name-complex="Hind Siliguri" style:font-size-complex="12pt"/></style:style>
 <style:style style:name="TocTitle" style:family="paragraph"><style:paragraph-properties fo:text-align="center" fo:break-before="page" fo:margin-top="0.6cm" fo:margin-bottom="0.5cm"/><style:text-properties style:font-name="Hind Siliguri" fo:font-size="17pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="17pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Toc1" style:family="paragraph"><style:paragraph-properties fo:text-align="start" fo:margin-top="0.22cm" fo:margin-bottom="0.03cm" fo:line-height="125%" fo:margin-right="0.6cm" fo:text-indent="0cm"><style:tab-stops><style:tab-stop style:position="11.2cm" style:type="right" style:leader-style="dotted" style:leader-text="."/></style:tab-stops></style:paragraph-properties><style:text-properties style:font-name="Hind Siliguri" fo:font-size="10.5pt" fo:font-weight="bold" style:font-name-complex="Hind Siliguri" style:font-size-complex="10.5pt" style:font-weight-complex="bold"/></style:style>
 <style:style style:name="Toc2" style:family="paragraph"><style:paragraph-properties fo:text-align="start" fo:margin-left="0.5cm" fo:margin-bottom="0.02cm" fo:line-height="125%"><style:tab-stops><style:tab-stop style:position="10.7cm" style:type="right" style:leader-style="dotted" style:leader-text="."/></style:tab-stops></style:paragraph-properties><style:text-properties fo:font-size="9.5pt" style:font-size-complex="9.5pt"/></style:style>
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

HEADS = []
def h(style, lvl, xml):
    return f'<text:h text:style-name="{style}" text:outline-level="{lvl}">{xml}</text:h>'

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
            HEADS.append((1, s[2:]))
            body.append(h('Chapter', 1, inline(s[2:], notes, counter))); continue
        if s.startswith('## '):
            flush(); HEADS.append((2, s[3:]))
            body.append(h('Section', 2, inline(s[3:], notes, counter))); continue
        if s.startswith('@chapsub:'):
            flush(); body.append(p('ChapSub', inline(s[9:].strip(), notes, counter))); continue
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

def toc_xml(pages):
    out=[p('TocTitle','সূচিপত্র')]
    for i,(lvl,t) in enumerate(HEADS):
        pg=pages[i] if pages else '০০০'
        out.append(p('Toc1' if lvl==1 else 'Toc2', escape(t)+'<text:tab/>'+pg))
    return out

def write_fodt(path, content, footer):
    st = STYLES if footer else STYLES.replace('<text:page-number text:select-page="current">1</text:page-number>','')
    doc = ('<?xml version="1.0" encoding="UTF-8"?>\n<office:document xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" '
           'xmlns:style="urn:oasis:names:tc:opendocument:xmlns:style:1.0" xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0" '
           'xmlns:fo="urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0" xmlns:svg="urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0" '
           'office:version="1.2" office:mimetype="application/vnd.oasis.opendocument.text">'
           + st + '<office:body><office:text>' + '\n'.join(content) + '</office:text></office:body></office:document>')
    open(path,'w',encoding='utf-8').write(doc)

def convert(fodt, fmt, d):
    subprocess.run(['soffice','--headless','--convert-to',fmt,'--outdir',d,fodt],check=True,capture_output=True)

def outline_pages(pdf):
    from pypdf import PdfReader
    r=PdfReader(pdf); res=[]
    def walk(o):
        for x in o:
            if isinstance(x,list): walk(x)
            else: res.append(r.get_destination_page_number(x)+1)
    walk(r.outline); return res

def stamp(pdf):
    from pypdf import PdfReader, PdfWriter
    from reportlab.pdfgen import canvas
    from reportlab.pdfbase import pdfmetrics
    from reportlab.pdfbase.ttfonts import TTFont
    import io
    pdfmetrics.registerFont(TTFont('TiroB', os.path.expanduser('~/.fonts/TiroBangla-Regular.ttf')))
    r=PdfReader(pdf); w=PdfWriter()
    for i,pg in enumerate(r.pages):
        if i>0:
            W=float(pg.mediabox.width); buf=io.BytesIO(); c=canvas.Canvas(buf,pagesize=(W,float(pg.mediabox.height)))
            c.setFont('TiroB',9); c.drawCentredString(W/2, 0.95*28.35, str(i+1).translate(BN)); c.save()
            buf.seek(0); pg.merge_page(PdfReader(buf).pages[0])
        w.add_page(pg)
    w.write(pdf)

def main():
    args=sys.argv[1:]; want_toc = '--toc' in args; args=[a for a in args if a!='--toc']
    out=args[0]; meta={}; bodies=[]
    for i,f in enumerate(args[1:]):
        bodies += build_file(open(f,encoding='utf-8').read(), i, meta)
    d=os.path.dirname(os.path.abspath(out)); tp=title_page(meta)
    fodt=out+'.fodt'
    pages=None
    if want_toc:
        write_fodt(fodt, tp+toc_xml(None)+bodies, False); convert(fodt,'pdf',d)
        nums=outline_pages(out+'.pdf')
        assert len(nums)==len(HEADS), (len(nums),len(HEADS))
        pages=[str(n).translate(BN) for n in nums]
        content=tp+toc_xml(pages)+bodies
        write_fodt(fodt, content, False); convert(fodt,'pdf',d)
        assert outline_pages(out+'.pdf')==nums, 'pagination shifted'
    else:
        content=tp+bodies
        write_fodt(fodt, content, False); convert(fodt,'pdf',d)
    stamp(out+'.pdf')
    write_fodt(fodt, content, True); convert(fodt,'docx',d)
    os.remove(fodt)
    print('built', out+'.pdf', out+'.docx')

if __name__ == '__main__':
    main()
