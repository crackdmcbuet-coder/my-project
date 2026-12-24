"""Make the reference .docx that gives the Word edition its fonts, page size and box styles.

usage: make-reference-docx.py OUT.docx
"""
import subprocess
import sys

from docx import Document
from docx.enum.style import WD_STYLE_TYPE
from docx.oxml import OxmlElement
from docx.oxml.ns import qn
from docx.shared import Mm, Pt, RGBColor

out = sys.argv[1]
with open(out, "wb") as fh:
    fh.write(subprocess.run(["pandoc", "--print-default-data-file", "reference.docx"], check=True, capture_output=True).stdout)

FONT = "Noto Sans Bengali"
doc = Document(out)
for s in doc.sections:
    s.page_width, s.page_height = Mm(210), Mm(297)
    s.left_margin = s.right_margin = Mm(19)
    s.top_margin = s.bottom_margin = Mm(19)


def set_font(style, size=None, bold=None, color=None):
    rpr = style.element.get_or_add_rPr()
    fonts = rpr.find(qn("w:rFonts"))
    if fonts is None:
        fonts = OxmlElement("w:rFonts")
        rpr.insert(0, fonts)
    for a in ("w:ascii", "w:hAnsi", "w:cs", "w:eastAsia"):
        fonts.set(qn(a), FONT)
    for a in ("w:asciiTheme", "w:hAnsiTheme", "w:cstheme", "w:eastAsiaTheme"):
        if fonts.get(qn(a)) is not None:
            del fonts.attrib[qn(a)]
    if size:
        style.font.size = Pt(size)
        cs = rpr.find(qn("w:szCs"))
        if cs is None:
            cs = OxmlElement("w:szCs")
            rpr.append(cs)
        cs.set(qn("w:val"), str(int(size * 2)))
    if bold is not None:
        style.font.bold = bold
        if bold and rpr.find(qn("w:bCs")) is None:
            rpr.append(OxmlElement("w:bCs"))
    if color:
        style.font.color.rgb = RGBColor.from_string(color)


def box(style, fill, bar):
    ppr = style.element.get_or_add_pPr()
    for tag in ("w:pBdr", "w:shd"):
        old = ppr.find(qn(tag))
        if old is not None:
            ppr.remove(old)
    bdr = OxmlElement("w:pBdr")
    left = OxmlElement("w:left")
    for k, v in (("w:val", "single"), ("w:sz", "24"), ("w:space", "6"), ("w:color", bar)):
        left.set(qn(k), v)
    bdr.append(left)
    ppr.append(bdr)
    if fill:
        shd = OxmlElement("w:shd")
        for k, v in (("w:val", "clear"), ("w:color", "auto"), ("w:fill", fill)):
            shd.set(qn(k), v)
        ppr.append(shd)
    style.paragraph_format.left_indent = Mm(4)
    style.paragraph_format.space_before = Pt(2)
    style.paragraph_format.space_after = Pt(4)


names = {s.name: s for s in doc.styles}
for name, size, bold, color in [
    ("Normal", 11, None, None), ("Body Text", 11, None, None), ("First Paragraph", 11, None, None), ("Compact", 11, None, None),
    ("Title", 22, True, "0F4C75"), ("Subtitle", 13, False, "5B6676"),
    ("Heading 1", 19, True, "0F4C75"), ("Heading 2", 16, True, "0F4C75"), ("Heading 3", 13.5, True, "1B6CA8"),
    ("Heading 4", 12, True, "334155"), ("Heading 5", 11, True, "334155"),
]:
    if name in names:
        set_font(names[name], size, bold, color)
if "Body Text" in names:
    names["Body Text"].paragraph_format.line_spacing = 1.25

BOXES = {
    "goals": ("F6F3FB", "5B3FA0"), "concept": ("EAF2FB", "1B6CA8"), "formula": ("FDF6DC", "A16207"),
    "tip": ("E9F7EF", "1E7B4A"), "warn": ("FDECEA", "B42318"), "example": ("F8FAFC", "0F4C75"),
    "task": ("FBF6EF", "A16207"), "q": ("F3F5FA", "C2410C"), "sol": (None, "C7D3E3"), "fig": (None, "FFFFFF"),
    "summary": ("EEF3F7", "334155"), "steps": ("F5F8FB", "334155"), "cards": ("F5F8FB", "334155"),
    "tree": ("F5F8FB", "334155"), "compare": ("F5F8FB", "334155"),
}
base = names.get("Body Text") or names["Normal"]
for key, (fill, bar) in BOXES.items():
    st = doc.styles.add_style(f"Box {key}", WD_STYLE_TYPE.PARAGRAPH)
    st.base_style = base
    set_font(st, 11)
    if key == "fig":
        st.paragraph_format.alignment = 1  # centred
        st.paragraph_format.space_after = Pt(4)
    else:
        box(st, fill, bar)

# grid lines for every table
tbl = names.get("Table")
if tbl is not None:
    tblpr = tbl.element.find(qn("w:tblPr"))
    if tblpr is None:
        tblpr = OxmlElement("w:tblPr")
        tbl.element.append(tblpr)
    old = tblpr.find(qn("w:tblBorders"))
    if old is not None:
        tblpr.remove(old)
    borders = OxmlElement("w:tblBorders")
    for side in ("top", "left", "bottom", "right", "insideH", "insideV"):
        el = OxmlElement(f"w:{side}")
        for k, v in (("w:val", "single"), ("w:sz", "4"), ("w:space", "0"), ("w:color", "B9C2D0")):
            el.set(qn(k), v)
        borders.append(el)
    tblpr.append(borders)

doc.save(out)
