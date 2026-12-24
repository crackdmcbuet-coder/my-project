#!/usr/bin/env python3
"""Build an A5 book (PDF + DOCX) from the plain-text manuscripts of a book folder.

Usage: python3 build_book.py OUTPUT_BASENAME part1.txt [part2.txt ...]
  for example: build_book.py BOOK/out/Name BOOK/bn.txt BOOK/en.txt

Markup (one construct per line, paragraphs separated by blank lines):
  %lang: bn|en          language of the part (digits, line spacing)
  %title_ar / %title / %subtitle / %author / %extra / %translabel /
  %translator / %publisher     title-page fields
  %toc: Heading         put the contents list of this part here
  # Chapter             ## Section            @sub: run-in bold heading
  @ar: Arabic line      @center: centred line @li: hanging list item
  @fig: name            the images fig/<lang>-<name>*.png beside the manuscript (made by
                        shots.js); a figure in WEB_ONLY of the folder's book.py is left out.
                        The build stops if book.py does not define the figure, if its image
                        is missing, or if a figure of book.py is not placed in the manuscript.
  | verse line          text[^3] ... [^3]: footnote text
  **bold**  inline
Needs LibreOffice (soffice), pdftotext, and the fonts Tiro Bangla,
Hind Siliguri and Amiri installed.
"""
import base64
import os
import re
import struct
import subprocess
import sys
from xml.sax.saxutils import escape

import webkit

BN_DIGITS = str.maketrans("0123456789", "০১২৩৪৫৬৭৮৯")
BODY, HEAD, ARAB = "Tiro Bangla", "Hind Siliguri", "Amiri"


def font(name, size, bold=False, italic=False, color=None):
    a = (f'style:font-name="{name}" style:font-name-asian="{name}" style:font-name-complex="{name}" '
         f'fo:font-size="{size}pt" style:font-size-asian="{size}pt" style:font-size-complex="{size}pt"')
    if bold:
        a += ' fo:font-weight="bold" style:font-weight-asian="bold" style:font-weight-complex="bold"'
    if italic:
        a += ' fo:font-style="italic" style:font-style-asian="italic" style:font-style-complex="italic"'
    if color:
        a += f' fo:color="{color}"'
    return f"<style:text-properties {a}/>"


def pstyle(name, para, text, extra=""):
    return (f'<style:style style:name="{name}" style:family="paragraph" {extra}>'
            f"<style:paragraph-properties {para}/>{text}</style:style>")


BODY_BN = 'fo:text-align="justify" fo:line-height="160%" fo:margin-bottom="0.22cm" fo:text-indent="0cm"'
BODY_EN = 'fo:text-align="justify" fo:line-height="140%" fo:margin-bottom="0.22cm" fo:text-indent="0cm"'
KEEP2 = ' fo:orphans="2" fo:widows="2"'
STYLES = "".join([
    pstyle("Body_bn", BODY_BN + KEEP2, font(BODY, 11)),
    pstyle("Body_en", BODY_EN + KEEP2, font(BODY, 10.5)),
    # Near a figure, widow control makes LibreOffice leave half a page empty; these copies go without it.
    pstyle("Body_bn_nf", BODY_BN, font(BODY, 11)),
    pstyle("Body_en_nf", BODY_EN, font(BODY, 10.5)),
    pstyle("Li_bn", 'fo:text-align="justify" fo:line-height="155%" fo:margin-bottom="0.14cm" fo:margin-left="0.6cm" fo:text-indent="-0.6cm"', font(BODY, 11)),
    pstyle("Li_en", 'fo:text-align="justify" fo:line-height="138%" fo:margin-bottom="0.14cm" fo:margin-left="0.6cm" fo:text-indent="-0.6cm"', font(BODY, 10.5)),
    pstyle("Chapter", 'fo:text-align="center" fo:line-height="140%" fo:margin-top="0.6cm" fo:margin-bottom="0.7cm" fo:break-before="page" fo:keep-with-next="always"', font(HEAD, 17, bold=True)),
    pstyle("Section", 'fo:text-align="center" fo:line-height="140%" fo:margin-top="0.45cm" fo:margin-bottom="0.3cm" fo:keep-with-next="always"', font(HEAD, 13.5, bold=True)),
    pstyle("SubHead", 'fo:text-align="start" fo:line-height="140%" fo:margin-top="0.25cm" fo:margin-bottom="0.12cm" fo:keep-with-next="always"', font(HEAD, 11.5, bold=True)),
    pstyle("Arabic", 'fo:text-align="center" fo:line-height="190%" fo:margin-top="0.1cm" fo:margin-bottom="0.2cm" style:writing-mode="rl-tb"', font(ARAB, 14.5)),
    pstyle("Center_bn", 'fo:text-align="center" fo:line-height="155%" fo:margin-bottom="0.22cm"', font(BODY, 11)),
    pstyle("Center_en", 'fo:text-align="center" fo:line-height="138%" fo:margin-bottom="0.22cm"', font(BODY, 10.5)),
    pstyle("Verse", 'fo:text-align="start" fo:line-height="150%" fo:margin-left="1.1cm" fo:margin-bottom="0.05cm"', font(BODY, 10.5, italic=True)),
    pstyle("Footnote", 'fo:text-align="justify" fo:line-height="130%" fo:margin-left="0.45cm" fo:text-indent="-0.45cm"', font(BODY, 8.5), 'style:class="extra"'),
    pstyle("Fig", 'fo:text-align="center" fo:margin-top="0.1cm" fo:margin-bottom="0.15cm"', font(BODY, 4)),
    pstyle("Footer", 'fo:text-align="center"', font(HEAD, 9)),
    '<style:style style:name="FooterBn" style:family="paragraph" style:parent-style-name="Footer"><style:text-properties fo:language="bn" fo:country="BD" style:language-complex="bn" style:country-complex="BD"/></style:style>',
    ('<style:style style:name="Toc" style:family="paragraph"><style:paragraph-properties fo:text-align="start" '
     'fo:line-height="150%" fo:margin-bottom="0.1cm"><style:tab-stops><style:tab-stop style:position="11.1cm" '
     'style:type="right" style:leader-style="dotted" style:leader-text="."/></style:tab-stops>'
     f'</style:paragraph-properties>{font(BODY, 10.5)}</style:style>'),
    pstyle("TitleArabic", 'fo:text-align="center" fo:margin-top="1.1cm" fo:margin-bottom="0.3cm" style:writing-mode="rl-tb"', font(ARAB, 21, bold=True), 'style:master-page-name="First"'),
    pstyle("TitleArabicBn", 'fo:text-align="center" fo:margin-top="1.1cm" fo:margin-bottom="0.3cm" style:writing-mode="rl-tb"', font(ARAB, 21, bold=True), 'style:master-page-name="FirstBn"'),
    pstyle("Title", 'fo:text-align="center" fo:line-height="115%" fo:margin-top="0.3cm" fo:margin-bottom="0.35cm"', font(HEAD, 22, bold=True)),
    pstyle("Subtitle", 'fo:text-align="center" fo:line-height="130%" fo:margin-bottom="1.0cm"', font(HEAD, 11.5)),
    pstyle("Author", 'fo:text-align="center" fo:line-height="130%" fo:margin-bottom="0.15cm"', font(HEAD, 13.5, bold=True)),
    pstyle("TitleSmall", 'fo:text-align="center" fo:line-height="140%" fo:margin-bottom="0.15cm"', font(BODY, 11)),
    pstyle("TransLabel", 'fo:text-align="center" fo:margin-top="1.0cm" fo:margin-bottom="0.1cm"', font(BODY, 11)),
    pstyle("Translator", 'fo:text-align="center" fo:margin-bottom="0.2cm"', font(HEAD, 13.5, bold=True)),
    pstyle("Publisher", 'fo:text-align="center" fo:margin-top="1.5cm"', font(HEAD, 13, bold=True)),
    '<style:style style:name="B" style:family="text"><style:text-properties fo:font-weight="bold" style:font-weight-asian="bold" style:font-weight-complex="bold"/></style:style>',
    f'<style:style style:name="ArInline" style:family="text">{font(ARAB, 12.5)}</style:style>',
    '<style:style style:name="Marker" style:family="text"><style:text-properties fo:font-size="2pt" style:font-size-complex="2pt" fo:color="#ffffff"/></style:style>',
    '<style:style style:name="FnAnchor" style:family="text"><style:text-properties style:text-position="super 62%"/></style:style>',
])

HEADER = f'''<?xml version="1.0" encoding="UTF-8"?>
<office:document xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:style="urn:oasis:names:tc:opendocument:xmlns:style:1.0" xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0" xmlns:fo="urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0" xmlns:svg="urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0" xmlns:draw="urn:oasis:names:tc:opendocument:xmlns:drawing:1.0" office:version="1.2" office:mimetype="application/vnd.oasis.opendocument.text">
<office:font-face-decls>
<style:font-face style:name="{BODY}" svg:font-family="'{BODY}'"/>
<style:font-face style:name="{HEAD}" svg:font-family="'{HEAD}'"/>
<style:font-face style:name="{ARAB}" svg:font-family="'{ARAB}'"/>
</office:font-face-decls>
<office:styles>
<style:default-style style:family="paragraph">{font(BODY, 11)}</style:default-style>
{STYLES}
<text:notes-configuration text:note-class="footnote" text:citation-style-name="FnAnchor" text:citation-body-style-name="FnAnchor" style:num-format="1" text:start-numbering-at="document" text:footnotes-position="page"/>
</office:styles>
<office:automatic-styles>
<style:style style:name="FigFrame" style:family="graphic"><style:graphic-properties style:vertical-pos="top" style:vertical-rel="baseline" fo:border="none" fo:padding="0cm"/></style:style>
<style:page-layout style:name="pm1"><style:page-layout-properties fo:page-width="14.8cm" fo:page-height="21cm" fo:margin-top="1.7cm" fo:margin-bottom="1.5cm" fo:margin-left="1.8cm" fo:margin-right="1.8cm" style:footnote-max-height="7cm"><style:footnote-sep style:width="0.018cm" style:distance-before-sep="0.2cm" style:distance-after-sep="0.15cm" style:adjustment="left" style:rel-width="30%" style:color="#000000"/></style:page-layout-properties><style:footer-style><style:header-footer-properties fo:min-height="0.7cm" fo:margin-top="0.3cm"/></style:footer-style></style:page-layout>
<style:page-layout style:name="pm2"><style:page-layout-properties fo:page-width="14.8cm" fo:page-height="21cm" fo:margin-top="1.7cm" fo:margin-bottom="1.5cm" fo:margin-left="1.8cm" fo:margin-right="1.8cm"/></style:page-layout>
</office:automatic-styles>
<office:master-styles>
<style:master-page style:name="Standard" style:page-layout-name="pm1"><style:footer><text:p text:style-name="Footer"><text:page-number text:select-page="current"/></text:p></style:footer></style:master-page>
<style:master-page style:name="First" style:page-layout-name="pm2" style:next-style-name="Standard"/>
<style:master-page style:name="StandardBn" style:page-layout-name="pm1"><style:footer><text:p text:style-name="FooterBn"><text:page-number text:select-page="current" style:num-format="Native Numbering"/></text:p></style:footer></style:master-page>
<style:master-page style:name="FirstBn" style:page-layout-name="pm2" style:next-style-name="StandardBn"/>
</office:master-styles>
<office:body><office:text>
'''
FOOTER = "</office:text></office:body></office:document>\n"


def digits(n, lang):
    return str(n).translate(BN_DIGITS) if lang == "bn" else str(n)


FIG_CM = 11.2
FIG_MAX_CM = 16.2  # the page's text height is 16.8 cm; a taller image would run into the page number
_BOOKS = {}


def book_of(folder):
    """What the book.py of this folder declares (no figures without a book.py)."""
    if folder not in _BOOKS:
        _BOOKS[folder] = webkit.Book(folder)
    return _BOOKS[folder]


def figure_files(part, name):
    """fig/<lang>-<name>.png, then -2, -3 ... for a figure drawn in several states; none for a web-only figure.

    A figure that book.py does not define, or one without an image, stops the build:
    the book is never made without a figure that its manuscript places.
    """
    book = book_of(part.dir)
    if name not in book.make:
        raise SystemExit(f'{part.file}: "@fig: {name}" is not defined in book.py')
    out = []
    while name not in book.web_only:
        suffix = "" if not out else f"-{len(out) + 1}"
        path = os.path.join(part.dir, "fig", f"{part.lang}-{name}{suffix}.png")
        if not os.path.exists(path):
            if not out:
                raise SystemExit(f'{part.file}: "@fig: {name}" has no image {path}; '
                                 f'run build_web.py and then shots.js for this book first')
            break
        out.append(path)
    return out


def check_figures(part):
    """Stop before any conversion if the manuscript and book.py do not name the same figures."""
    placed = [s.strip()[5:].strip() for s in part.lines if s.strip().startswith("@fig:")]
    for name in placed:
        figure_files(part, name)
    unplaced = [name for name in book_of(part.dir).order if name not in placed]
    if unplaced:
        raise SystemExit(f'{part.file}: no "@fig: {unplaced[0]}" line for a figure of book.py '
                         f'(not placed: {", ".join(unplaced)}); place it or take it out of FIGURES')


class Part:
    def __init__(self, path):
        self.file = os.path.basename(path)
        self.dir = os.path.dirname(os.path.abspath(path))
        self.meta, self.lines, self.notes = {}, [], {}
        for raw in open(path, encoding="utf-8").read().split("\n"):
            m = re.match(r"^%(\w+):\s*(.*)$", raw)
            if m and m.group(1) != "toc":
                self.meta[m.group(1)] = m.group(2).strip()
                continue
            m = re.match(r"^\[\^(\w+)\]:\s*(.*)$", raw)
            if m:
                self.notes[m.group(1)] = m.group(2).strip()
                continue
            self.lines.append(raw)
        self.lang = self.meta.get("lang", "bn")


def quotes(s):
    s = re.sub(r'(^|[\s(\[—])"', r"\1“", s).replace('"', "”")
    s = re.sub(r"(^|[\s(\[—“-])'", r"\1‘", s).replace("'", "’")
    return s


def inline(text, part, state):
    text = re.sub(r"\[সূরা [^\]]+\]", lambda m: m.group(0).replace(" ", "\u00a0"), text)
    out = escape(quotes(text))
    out = re.sub(r"\*\*(.+?)\*\*", r'<text:span text:style-name="B">\1</text:span>', out)
    out = re.sub(r"\{ar:(.+?)\}", r'<text:span text:style-name="ArInline">\1</text:span>', out)

    def note(m):
        key = m.group(1)
        if key not in part.notes:
            raise SystemExit(f"missing footnote [^{key}]")
        state["fn"] += 1
        label = digits(state["fn"], part.lang)
        body = inline(part.notes[key], part, {"fn": 0})
        return (f'<text:note text:note-class="footnote"><text:note-citation text:label="{label}">{label}</text:note-citation>'
                f'<text:note-body><text:p text:style-name="Footnote">{body}</text:p></text:note-body></text:note>')

    return re.sub(r"\[\^(\w+)\]", note, out)


def render(parts, pages=None):
    """pages: {marker: page} from the first pass; None => emit markers."""
    body, chap_no = [], 0
    for pi, part in enumerate(parts):
        L, m = part.lang, part.meta
        state = {"fn": 0}

        def p(style, text):
            body.append(f'<text:p text:style-name="{style}">{text}</text:p>')

        if "title" in m:
            first = "TitleArabicBn" if L == "bn" else "TitleArabic"
            p(first, escape(m.get("title_ar", "")))
            p("Title", escape(quotes(m["title"])))
            if "subtitle" in m:
                p("Subtitle", escape(m["subtitle"]))
            if "authorlabel" in m:
                p("TitleSmall", escape(m["authorlabel"]))
            if "author" in m:
                p("Author", escape(m["author"]))
            if "extra" in m:
                p("TitleSmall", escape(m["extra"]))
            if "translator" in m:
                p("TransLabel", escape(m.get("translabel", "")))
                p("Translator", escape(m["translator"]))
            if "publisher" in m:
                p("Publisher", escape(m["publisher"]))
        chapters = [(i, l[2:].strip()) for i, l in enumerate(part.lines) if l.startswith("# ")]
        toc_entries = []
        for i, title in chapters:
            chap_no += 1
            toc_entries.append((f"QZ{chap_no}QZ", re.sub(r"\[\^\w+\]", "", title)))
        chap_iter = iter(toc_entries)
        buf = []

        def flush():
            if buf:
                p(f"Body_{L}", inline(" ".join(buf), part, state))
                buf.clear()

        for line in part.lines:
            s = line.strip()
            if not s:
                flush()
                continue
            if s.startswith("%toc:"):
                flush()
                body.append(f'<text:p text:style-name="Chapter">{escape(s[5:].strip())}</text:p>')
                for marker, title in toc_entries:
                    pg = digits(pages.get(marker, ""), L) if pages else "0"
                    p("Toc", f"{escape(quotes(title))}<text:tab/>{pg}")
            elif s.startswith("# "):
                flush()
                marker, _ = next(chap_iter)
                state["fn"] = 0
                mk = "" if pages else f'<text:span text:style-name="Marker">{marker}</text:span>'
                p("Chapter", inline(s[2:].strip(), part, state) + mk)
            elif s.startswith("## "):
                flush()
                p("Section", inline(s[3:].strip(), part, state))
            elif s.startswith("@sub:"):
                flush()
                p("SubHead", inline(s[5:].strip(), part, state))
            elif s.startswith("@fig:"):
                flush()
                for path in figure_files(part, s[5:].strip()):
                    state["img"] = state.get("img", 0) + 1
                    raw = open(path, "rb").read()
                    w, h = struct.unpack(">II", raw[16:24])  # PNG header
                    wide, tall = f"{FIG_CM}", FIG_CM * h / w
                    if tall > FIG_MAX_CM:  # taller than the page: keep the proportions and fit the height
                        if pages is None:
                            print(f"note: {os.path.basename(path)} is {tall:.1f} cm tall at full width; printed at "
                                  f"{100 * FIG_MAX_CM / tall:.0f}% to fit the page. Split the figure if its text gets too small.", file=sys.stderr)
                        wide, tall = f"{FIG_CM * FIG_MAX_CM / tall:.2f}", FIG_MAX_CM
                    body.append(f'<text:p text:style-name="Fig"><draw:frame draw:style-name="FigFrame" draw:name="fig{pi}-{state["img"]}" '
                                f'text:anchor-type="as-char" svg:width="{wide}cm" svg:height="{tall:.2f}cm"><draw:image>'
                                f'<office:binary-data>{base64.b64encode(raw).decode()}</office:binary-data></draw:image></draw:frame></text:p>')
            elif s.startswith("@ar:"):
                flush()
                p("Arabic", inline(s[4:].strip(), part, state))
            elif s.startswith("@center:"):
                flush()
                p(f"Center_{L}", inline(s[8:].strip(), part, state))
            elif s.startswith("@li:"):
                flush()
                p(f"Li_{L}", inline(s[4:].strip(), part, state))
            elif s.startswith("| "):
                flush()
                p("Verse", inline(s[2:].strip(), part, state))
            else:
                buf.append(s)
        flush()
    fig_open = '<text:p text:style-name="Fig">'
    near = set()
    for i, entry in enumerate(body):
        if entry.startswith(fig_open):
            near.update(range(max(i - 4, 0), min(i + 4, len(body))))
    for i in near:
        body[i] = re.sub(r'^<text:p text:style-name="(Body_bn|Body_en)">', r'<text:p text:style-name="\1_nf">', body[i])
    return HEADER + "\n".join(body) + FOOTER


def convert(fodt, fmt, outdir):
    subprocess.run(["soffice", "--headless", "--convert-to", fmt, "--outdir", outdir, fodt],
                   check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)


def main():
    if len(sys.argv) < 3:
        raise SystemExit(__doc__.strip())
    out, files = sys.argv[1], sys.argv[2:]
    parts = [Part(f) for f in files]
    for part in parts:
        check_figures(part)
    outdir = os.path.dirname(os.path.abspath(out))
    os.makedirs(outdir, exist_ok=True)
    fodt = os.path.abspath(out) + ".fodt"
    open(fodt, "w", encoding="utf-8").write(render(parts))
    convert(fodt, "pdf", outdir)
    pdf = os.path.abspath(out) + ".pdf"
    npages = int(re.search(r"Pages:\s+(\d+)", subprocess.run(["pdfinfo", pdf], capture_output=True, text=True).stdout).group(1))
    pages = {}
    for n in range(1, npages + 1):
        txt = subprocess.run(["pdftotext", "-f", str(n), "-l", str(n), pdf, "-"], capture_output=True, text=True).stdout
        for mk in re.findall(r"QZ\d+QZ", txt):
            pages.setdefault(mk, n)
    open(fodt, "w", encoding="utf-8").write(render(parts, pages))
    convert(fodt, "pdf", outdir)
    convert(fodt, "docx", outdir)
    os.remove(fodt)
    print(f"built {pdf} ({npages} pages, {len(pages)} chapters located)")


if __name__ == "__main__":
    main()
