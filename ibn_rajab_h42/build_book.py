#!/usr/bin/env python3
"""Build an A5 Bengali book (FODT -> PDF + DOCX) from the simple markup.

Usage: build_book.py OUT_BASENAME file1.txt [file2.txt ...]
"""
import re
import subprocess
import sys
from pathlib import Path
from xml.sax.saxutils import escape

BN_DIGITS = str.maketrans("0123456789", "০১২৩৪৫৬৭৮৯")


def bn(n):
    return str(n).translate(BN_DIGITS)


def inline(text):
    """Escape and convert **bold** to a span (rarely used)."""
    t = escape(text)
    t = re.sub(r"\*\*(.+?)\*\*", r'<text:span text:style-name="B">\1</text:span>', t)
    return t


class Chapter:
    def __init__(self, lines):
        self.notes = {}
        self.body = []
        for ln in lines:
            m = re.match(r"^\s*\[\^(\w+)\]:\s*(.*)$", ln)
            if m:
                self.notes[m.group(1)] = m.group(2).strip()
            else:
                self.body.append(ln)
        self.counter = 0

    def with_notes(self, text):
        out = []
        pos = 0
        for m in re.finditer(r"\[\^(\w+)\]", text):
            out.append(inline(text[pos:m.start()]))
            key = m.group(1)
            if key not in self.notes:
                raise SystemExit(f"missing footnote {key}")
            self.counter += 1
            lab = bn(self.counter)
            out.append(
                f'<text:note text:id="ftn{id(self)}_{self.counter}" text:note-class="footnote">'
                f'<text:note-citation text:label="{lab}">{lab}</text:note-citation>'
                f'<text:note-body><text:p text:style-name="Footnote">{inline(self.notes[key])}</text:p>'
                f"</text:note-body></text:note>"
            )
            pos = m.end()
        out.append(inline(text[pos:]))
        return "".join(out)


def parse(files):
    meta = {}
    xml = []
    for f in files:
        lines = Path(f).read_text(encoding="utf-8").splitlines()
        rest = []
        for ln in lines:
            m = re.match(r"^%(\w+):\s*(.*)$", ln)
            if m:
                meta[m.group(1)] = m.group(2).strip()
            else:
                rest.append(ln)
        ch = Chapter(rest)
        para = []

        def flush():
            if para:
                xml.append(f'<text:p text:style-name="Body">{ch.with_notes(" ".join(para))}</text:p>')
                para.clear()

        for ln in ch.body:
            s = ln.rstrip()
            if not s.strip():
                flush()
                continue
            if s.startswith("# "):
                flush()
                xml.append(f'<text:h text:style-name="Chapter" text:outline-level="1">{ch.with_notes(s[2:].strip())}</text:h>')
            elif s.startswith("## "):
                flush()
                xml.append(f'<text:h text:style-name="Section" text:outline-level="2">{ch.with_notes(s[3:].strip())}</text:h>')
            elif s.startswith("@sub:"):
                flush()
                xml.append(f'<text:p text:style-name="SubHead">{ch.with_notes(s[5:].strip())}</text:p>')
            elif s.startswith("@ar:"):
                flush()
                xml.append(f'<text:p text:style-name="Arabic">{ch.with_notes(s[4:].strip())}</text:p>')
            elif s.startswith("@center:"):
                flush()
                xml.append(f'<text:p text:style-name="Center">{ch.with_notes(s[8:].strip())}</text:p>')
            elif s.startswith("| "):
                flush()
                xml.append(f'<text:p text:style-name="Verse">{ch.with_notes(s[2:].strip())}</text:p>')
            else:
                para.append(s.strip())
        flush()
    return meta, xml


def title_page(meta):
    if "title" not in meta:
        return ""
    p = []
    if meta.get("title_ar"):
        p.append(f'<text:p text:style-name="TitleArabic">{escape(meta["title_ar"])}</text:p>')
    p.append(f'<text:p text:style-name="Title">{escape(meta["title"])}</text:p>')
    if meta.get("subtitle"):
        p.append(f'<text:p text:style-name="Subtitle">{escape(meta["subtitle"])}</text:p>')
    p.append('<text:p text:style-name="Spacer"/>')
    if meta.get("author"):
        p.append(f'<text:p text:style-name="Author">{escape(meta["author"])}</text:p>')
    if meta.get("extra"):
        p.append(f'<text:p text:style-name="Subtitle">{escape(meta["extra"])}</text:p>')
    p.append('<text:p text:style-name="Spacer"/>')
    if meta.get("translator"):
        p.append('<text:p text:style-name="Label">অনুবাদ</text:p>')
        p.append(f'<text:p text:style-name="Translator">{escape(meta["translator"])}</text:p>')
    p.append('<text:p text:style-name="Spacer"/>')
    if meta.get("publisher"):
        p.append(f'<text:p text:style-name="Publisher">{escape(meta["publisher"])}</text:p>')
    return "\n".join(p)


STYLES = """
<office:font-face-decls>
 <style:font-face style:name="Tiro Bangla" svg:font-family="'Tiro Bangla'"/>
 <style:font-face style:name="Hind Siliguri" svg:font-family="'Hind Siliguri'"/>
 <style:font-face style:name="Amiri" svg:font-family="Amiri"/>
</office:font-face-decls>
<office:styles>
 <style:default-style style:family="paragraph">
  <style:paragraph-properties fo:text-align="justify" fo:line-height="160%"/>
  <style:text-properties style:font-name="Tiro Bangla" fo:font-size="11pt" style:font-name-complex="Tiro Bangla" style:font-size-complex="11pt" fo:language="bn" fo:country="BD" style:language-complex="bn" style:country-complex="BD"/>
 </style:default-style>
 <style:style style:name="Standard" style:family="paragraph"/>
 <style:style style:name="Body" style:family="paragraph">
  <style:paragraph-properties fo:text-align="justify" fo:text-indent="0.6cm" fo:margin-bottom="0.12cm" fo:line-height="160%" fo:orphans="2" fo:widows="2"/>
 </style:style>
 <style:style style:name="Chapter" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:break-before="page" fo:margin-top="0.6cm" fo:margin-bottom="0.6cm" fo:keep-with-next="always"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="17pt" style:font-size-complex="17pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Section" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-top="0.45cm" fo:margin-bottom="0.25cm" fo:keep-with-next="always"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="13.5pt" style:font-size-complex="13.5pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="SubHead" style:family="paragraph">
  <style:paragraph-properties fo:text-align="start" fo:margin-top="0.25cm" fo:margin-bottom="0.1cm" fo:keep-with-next="always"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="11.5pt" style:font-size-complex="11.5pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Arabic" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" style:writing-mode="rl-tb" fo:line-height="190%" fo:margin-top="0.15cm" fo:margin-bottom="0.1cm" fo:keep-with-next="always"/>
  <style:text-properties style:font-name="Amiri" style:font-name-complex="Amiri" fo:font-size="14.5pt" style:font-size-complex="14.5pt" style:language-complex="ar" style:country-complex="SA"/>
 </style:style>
 <style:style style:name="Center" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.2cm"/>
 </style:style>
 <style:style style:name="Verse" style:family="paragraph">
  <style:paragraph-properties fo:text-align="start" fo:margin-left="1.1cm" fo:line-height="150%"/>
  <style:text-properties fo:font-style="italic" style:font-style-complex="italic"/>
 </style:style>
 <style:style style:name="Footnote" style:family="paragraph">
  <style:paragraph-properties fo:text-align="justify" fo:margin-left="0.4cm" fo:text-indent="-0.4cm" fo:line-height="130%"/>
  <style:text-properties fo:font-size="8.5pt" style:font-size-complex="8.5pt"/>
 </style:style>
 <style:style style:name="Footer" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center"/>
  <style:text-properties fo:font-size="9pt" style:font-size-complex="9pt"/>
 </style:style>
 <style:style style:name="TitleArabic" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" style:writing-mode="rl-tb" fo:margin-top="0.2cm" fo:margin-bottom="0.3cm" fo:line-height="150%"/>
  <style:text-properties style:font-name="Amiri" style:font-name-complex="Amiri" fo:font-size="17pt" style:font-size-complex="17pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Title" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.3cm" fo:line-height="130%"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="26pt" style:font-size-complex="26pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Subtitle" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.2cm" fo:line-height="140%"/>
  <style:text-properties fo:font-size="12pt" style:font-size-complex="12pt"/>
 </style:style>
 <style:style style:name="Author" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-bottom="0.1cm"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="15pt" style:font-size-complex="15pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Label" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center"/>
  <style:text-properties fo:font-size="11pt" style:font-size-complex="11pt"/>
 </style:style>
 <style:style style:name="Translator" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="14pt" style:font-size-complex="14pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Publisher" style:family="paragraph">
  <style:paragraph-properties fo:text-align="center" fo:margin-top="0.2cm"/>
  <style:text-properties style:font-name="Hind Siliguri" style:font-name-complex="Hind Siliguri" fo:font-size="13pt" style:font-size-complex="13pt" fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <style:style style:name="Spacer" style:family="paragraph">
  <style:paragraph-properties fo:margin-top="0.6cm"/>
 </style:style>
 <style:style style:name="B" style:family="text">
  <style:text-properties fo:font-weight="bold" style:font-weight-complex="bold"/>
 </style:style>
 <text:notes-configuration text:note-class="footnote" style:num-format="1" text:start-value="0" text:footnotes-position="page" text:start-numbering-at="document"/>
</office:styles>
<office:automatic-styles>
 <style:page-layout style:name="pm1">
  <style:page-layout-properties fo:page-width="14.8cm" fo:page-height="21cm" fo:margin-top="1.7cm" fo:margin-bottom="1.5cm" fo:margin-left="1.8cm" fo:margin-right="1.8cm" style:footnote-max-height="7cm">
   <style:footnote-sep style:width="0.018cm" style:distance-before-sep="0.15cm" style:distance-after-sep="0.15cm" style:line-style="solid" style:adjustment="left" style:rel-width="30%" style:color="#000000"/>
  </style:page-layout-properties>
  <style:footer-style><style:header-footer-properties fo:min-height="0.6cm" fo:margin-top="0.3cm"/></style:footer-style>
 </style:page-layout>
</office:automatic-styles>
<office:master-styles>
 <style:master-page style:name="Standard" style:page-layout-name="pm1">
  <style:footer><text:p text:style-name="Footer"><text:page-number text:select-page="current"/></text:p></style:footer>
 </style:master-page>
</office:master-styles>
"""


def main():
    out = Path(sys.argv[1])
    files = sys.argv[2:]
    meta, body = parse(files)
    doc = f"""<?xml version="1.0" encoding="UTF-8"?>
<office:document xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0"
 xmlns:style="urn:oasis:names:tc:opendocument:xmlns:style:1.0"
 xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0"
 xmlns:fo="urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0"
 xmlns:svg="urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0"
 office:version="1.3" office:mimetype="application/vnd.oasis.opendocument.text">
{STYLES}
<office:body><office:text>
{title_page(meta)}
{chr(10).join(body)}
</office:text></office:body></office:document>
"""
    fodt = out.with_suffix(".fodt")
    fodt.write_text(doc, encoding="utf-8")
    for fmt in ("pdf", "docx:MS Word 2007 XML"):
        subprocess.run(["soffice", "--headless", "--convert-to", fmt, "--outdir", str(out.parent), str(fodt)],
                       check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    print("built", out.with_suffix(".pdf"), out.with_suffix(".docx"))


if __name__ == "__main__":
    main()
