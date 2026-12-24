#!/usr/bin/env python3
"""Generates every Poralekha brand asset from one description of the open-book mark.

Run from the repository root:

    python3 docs/branding/make_icons.py            # rewrite the assets
    python3 docs/branding/make_icons.py --preview DIR   # also write preview sheets to DIR

Needs Pillow and numpy. Outputs:

    app/src/main/res/drawable/ic_launcher_background.xml   adaptive icon background (gradient)
    app/src/main/res/drawable/ic_launcher_foreground.xml   adaptive icon foreground (white book)
    app/src/main/res/drawable/ic_launcher_monochrome.xml   themed-icon layer (Android 13+)
    app/src/main/res/drawable/ic_stat_poralekha.xml        notification small icon
    app/src/main/res/mipmap-*dpi/ic_launcher(_round).png   launcher icons for Android 7.x
    docs/store-listing/graphics/icon-512.png               Play Store icon
    docs/store-listing/graphics/feature-graphic-1024x500.png

The vector XML and the PNGs come from the same paths, so they cannot drift apart. Paths use
absolute M / L / C / Z commands only; LauncherIconTest relies on that to check the safe zone.
"""
import argparse
import math
import os
import sys

import numpy as np
from PIL import Image, ImageDraw

GREEN = (0x15, 0x80, 0x3D)
TEAL = (0x0E, 0x74, 0x90)
VIEWPORT = 108.0          # adaptive icon layers are 108dp x 108dp
SAFE_RADIUS = 33.0        # launchers never mask inside the centred 66dp circle
ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
RES = os.path.join(ROOT, "app", "src", "main", "res")
GRAPHICS = os.path.join(ROOT, "docs", "store-listing", "graphics")


# ----------------------------------------------------------------------------- geometry
def cubic(p0, p1, p2, p3, t):
    u = 1 - t
    return tuple(u * u * u * a + 3 * u * u * t * b + 3 * u * t * t * c + t * t * t * d
                 for a, b, c, d in zip(p0, p1, p2, p3))


def subcurve(p0, p1, p2, p3, t0, t1):
    """Control points of the part of a cubic between t0 and t1 (de Casteljau twice)."""
    def split(points, t):
        a, b, c, d = points
        ab, bc, cd = lerp(a, b, t), lerp(b, c, t), lerp(c, d, t)
        abc, bcd = lerp(ab, bc, t), lerp(bc, cd, t)
        mid = lerp(abc, bcd, t)
        return (a, ab, abc, mid), (mid, bcd, cd, d)
    left, _ = split((p0, p1, p2, p3), t1)
    _, right = split(left, t0 / t1 if t1 else 0.0)
    return right


def lerp(a, b, t):
    return (a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t)


def t_for_x(curve, x):
    lo, hi = 0.0, 1.0
    for _ in range(50):
        mid = (lo + hi) / 2
        if cubic(*curve, mid)[0] < x:
            lo = mid
        else:
            hi = mid
    return (lo + hi) / 2


def shift(points, dy):
    return [(x, y + dy) for x, y in points]


def mirror(commands):
    return [(op, [(-x, y) for x, y in pts]) for op, pts in commands]


def transform(commands, scale, dx, dy):
    return [(op, [(dx + scale * x, dy + scale * y) for x, y in pts]) for op, pts in commands]


class Book:
    """The mark in its own coordinates: spine on x = 0, about 53 wide and 36 high."""
    GAP = 1.4            # half of the gap between the two pages
    HALF = 23.0          # outer edge of a page
    TOP_IN, TOP_OUT = -11.5, -15.2
    HEIGHT = 26.5        # page height along the spine and along the outer edge
    COVER_X, COVER_TOP, COVER_SIDE_BOTTOM, COVER_TIP = 26.4, -10.6, 16.0, 19.4
    # Bounding box centre (the top edge peaks at about y = -16.6).
    CENTER_Y = (-16.6 + 19.4) / 2

    def top_edge(self):
        return ((self.GAP, self.TOP_IN), (self.GAP + 6.1, self.TOP_IN - 4.2),
                (self.HALF - 7.5, self.TOP_OUT - 1.6), (self.HALF, self.TOP_OUT))

    def page(self):
        p0, p1, p2, p3 = self.top_edge()
        b3, b2, b1, b0 = shift([p0, p1, p2, p3], self.HEIGHT)
        return [("M", [p0]), ("C", [p1, p2, p3]), ("L", [b0]), ("C", [b1, b2, b3]), ("Z", [])]

    def line(self, x0, x1, depth, thickness):
        """A text line: a ribbon that follows the page's top edge, [depth] below it."""
        edge = self.top_edge()
        a, b, c, d = subcurve(*edge, t_for_x(edge, x0), t_for_x(edge, x1))
        top = shift([a, b, c, d], depth)
        low = shift([d, c, b, a], depth + thickness)
        return [("M", [top[0]]), ("C", top[1:]), ("L", [low[0]]), ("C", low[1:]), ("Z", [])]

    def lines(self, thickness=2.1):
        full = (5.6, 19.0)
        return (self.line(*full, 6.6, thickness) + self.line(*full, 11.9, thickness) +
                self.line(full[0], 13.2, 17.2, thickness))

    def cover(self):
        # Drawn under the pages: only a strip at the sides and below them shows, and the text
        # lines (holes in the pages) let it through, so its top edge must stay above the first line.
        g, x = self.GAP, self.COVER_X
        top_in = self.TOP_IN + 0.5
        notch = self.TOP_IN + self.HEIGHT + 1.7
        return [
            ("M", [(-g, top_in)]), ("L", [(-x, self.COVER_TOP)]), ("L", [(-x, self.COVER_SIDE_BOTTOM)]),
            ("C", [(-16.5, 13.8), (-7.0, 14.8), (0.0, self.COVER_TIP)]),
            ("C", [(7.0, 14.8), (16.5, 13.8), (x, self.COVER_SIDE_BOTTOM)]),
            ("L", [(x, self.COVER_TOP)]), ("L", [(g, top_in)]), ("L", [(g, notch)]), ("L", [(-g, notch)]),
            ("Z", []),
        ]

    def layers(self, scale, cx, cy, with_lines=True, cover_alpha=0.42):
        """[(commands, alpha, even_odd)] placed with the bounding box centred on (cx, cy).

        Each page is its own path (the text lines are holes in it, hence even-odd), which keeps
        every pathData short enough for lint's VectorPath check."""
        dy = cy - scale * self.CENTER_Y
        right = self.page() + (self.lines() if with_lines else [])
        return [
            (transform(self.cover(), scale, cx, dy), cover_alpha, False),
            (transform(mirror(right), scale, cx, dy), 1.0, with_lines),
            (transform(right, scale, cx, dy), 1.0, with_lines),
        ]


class StatBook(Book):
    """Simplified mark for the 24dp status-bar icon: no text lines, and the cover is an opaque
    band around the pages. At 24dp one unit is 0.38dp, so every stroke and gap is about 1dp or more."""
    GAP = 1.5
    HALF = 20.2
    BAND_GAP = 2.7       # between the pages and the band
    BAND = 3.5           # band thickness
    CENTER_Y = (-16.6 + 22.3) / 2

    def cover(self):
        g, x = self.GAP, self.COVER_X
        inner_x = self.HALF + self.BAND_GAP
        page_out = self.TOP_OUT + self.HEIGHT          # bottom of a page at its outer edge
        page_in = self.TOP_IN + self.HEIGHT            # bottom of a page at the spine
        in_out, in_tip = page_out + self.BAND_GAP, page_in + self.BAND_GAP + 0.9
        out_out, out_tip = in_out + self.BAND, in_tip + self.BAND + 0.2
        return [
            ("M", [(-x, self.COVER_TOP)]), ("L", [(-x, out_out)]),
            ("C", [(-17.5, out_out - 1.6), (-(g + 6.1), out_tip - 4.4), (0.0, out_tip)]),
            ("C", [(g + 6.1, out_tip - 4.4), (17.5, out_out - 1.6), (x, out_out)]),
            ("L", [(x, self.COVER_TOP)]), ("L", [(inner_x, self.COVER_TOP)]), ("L", [(inner_x, in_out)]),
            ("C", [(self.HALF - 6.0, in_out - 1.6), (g + 6.1, in_tip - 4.2), (0.0, in_tip)]),
            ("C", [(-(g + 6.1), in_tip - 4.2), (-(self.HALF - 6.0), in_out - 1.6), (-inner_x, in_out)]),
            ("L", [(-inner_x, self.COVER_TOP)]),
            ("Z", []),
        ]


# ----------------------------------------------------------------------------- vector XML
def fmt(value):
    text = f"{value:.2f}".rstrip("0").rstrip(".")
    return "0" if text in ("-0", "") else text


def path_data(commands):
    parts = []
    for op, pts in commands:
        parts.append(op + " ".join(f"{fmt(x)},{fmt(y)}" for x, y in pts))
    return " ".join(parts)


def vector_xml(size_dp, viewport, layers, comment):
    out = [
        '<?xml version="1.0" encoding="utf-8"?>',
        f"<!-- {comment} Generated by docs/branding/make_icons.py; edit the script, not this file. -->",
        '<vector xmlns:android="http://schemas.android.com/apk/res/android"',
        f'    android:width="{size_dp}dp"',
        f'    android:height="{size_dp}dp"',
        f'    android:viewportWidth="{fmt(viewport)}"',
        f'    android:viewportHeight="{fmt(viewport)}">',
    ]
    for commands, alpha, even_odd in layers:
        out.append("    <path")
        out.append('        android:fillColor="#FFFFFF"')
        if alpha < 1:
            out.append(f'        android:fillAlpha="{fmt(alpha)}"')
        if even_odd:
            out.append('        android:fillType="evenOdd"')
        out.append(f'        android:pathData="{path_data(commands)}" />')
    out.append("</vector>")
    return "\n".join(out) + "\n"


def background_xml():
    return f"""<?xml version="1.0" encoding="utf-8"?>
<!-- Adaptive icon background: the brand gradient, green to teal. Generated by docs/branding/make_icons.py. -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path android:pathData="M0,0 L108,0 L108,108 L0,108 Z">
        <aapt:attr name="android:fillColor">
            <gradient
                android:type="linear"
                android:startX="0"
                android:startY="0"
                android:endX="108"
                android:endY="108">
                <item android:offset="0" android:color="#{GREEN[0]:02X}{GREEN[1]:02X}{GREEN[2]:02X}" />
                <item android:offset="1" android:color="#{TEAL[0]:02X}{TEAL[1]:02X}{TEAL[2]:02X}" />
            </gradient>
        </aapt:attr>
    </path>
</vector>
"""


# ----------------------------------------------------------------------------- raster
SS = 8  # supersampling factor


def flatten(commands, steps=28):
    """Sub-paths as point lists."""
    subpaths, current, pen = [], [], None
    for op, pts in commands:
        if op == "M":
            if current:
                subpaths.append(current)
            current, pen = [pts[0]], pts[0]
        elif op == "L":
            current.append(pts[0])
            pen = pts[0]
        elif op == "C":
            for i in range(1, steps + 1):
                current.append(cubic(pen, pts[0], pts[1], pts[2], i / steps))
            pen = pts[2]
        elif op == "Z":
            if current:
                subpaths.append(current)
            current = []
    if current:
        subpaths.append(current)
    return subpaths


def coverage(commands, width, height, units_to_px, origin=(0.0, 0.0), even_odd=True):
    """Anti-aliased coverage (0..1 float array) of a path; units are multiplied by units_to_px."""
    big = np.zeros((height * SS, width * SS), dtype=bool)
    for sub in flatten(commands):
        mask = Image.new("1", (width * SS, height * SS), 0)
        pts = [((x - origin[0]) * units_to_px * SS, (y - origin[1]) * units_to_px * SS) for x, y in sub]
        ImageDraw.Draw(mask).polygon(pts, fill=1)
        arr = np.asarray(mask, dtype=bool)
        big = np.logical_xor(big, arr) if even_odd else np.logical_or(big, arr)
    return big.reshape(height, SS, width, SS).mean(axis=(1, 3))


def gradient(width, height, x0=0.0, y0=0.0, x1=None, y1=None):
    """Linear gradient from (x0, y0) to (x1, y1) in pixels, as a float RGB array."""
    x1 = width if x1 is None else x1
    y1 = height if y1 is None else y1
    ys, xs = np.mgrid[0:height, 0:width]
    dx, dy = x1 - x0, y1 - y0
    t = (((xs + 0.5 - x0) * dx + (ys + 0.5 - y0) * dy) / (dx * dx + dy * dy)).clip(0, 1)[..., None]
    return np.array(GREEN, dtype=float) * (1 - t) + np.array(TEAL, dtype=float) * t


def paint(rgb, layers, width, height, units_to_px, origin=(0.0, 0.0), colour=(255, 255, 255)):
    for commands, alpha, even_odd in layers:
        a = coverage(commands, width, height, units_to_px, origin, even_odd)[..., None] * alpha
        rgb = rgb * (1 - a) + np.array(colour, dtype=float) * a
    return rgb


def rounded_rect_mask(size, inset, radius):
    mask = Image.new("L", (size * SS, size * SS), 0)
    ImageDraw.Draw(mask).rounded_rectangle(
        [inset * SS, inset * SS, (size - inset) * SS - 1, (size - inset) * SS - 1], radius=radius * SS, fill=255)
    return np.asarray(mask.resize((size, size), Image.LANCZOS), dtype=float) / 255


def circle_mask(size, inset):
    mask = Image.new("L", (size * SS, size * SS), 0)
    ImageDraw.Draw(mask).ellipse([inset * SS, inset * SS, (size - inset) * SS - 1, (size - inset) * SS - 1], fill=255)
    return np.asarray(mask.resize((size, size), Image.LANCZOS), dtype=float) / 255


def to_image(rgb, alpha=None):
    data = np.clip(np.rint(rgb), 0, 255).astype(np.uint8)
    if alpha is None:
        return Image.fromarray(data, "RGB")
    a = np.clip(np.rint(alpha * 255), 0, 255).astype(np.uint8)
    return Image.fromarray(np.dstack([data, a]), "RGBA")


def composed(size, layers, window):
    """The adaptive layers flattened: [window] viewport units, centred, fill [size] pixels."""
    origin = ((VIEWPORT - window) / 2,) * 2
    px = size / window
    # Keep the gradient anchored to the full 108 viewport, as the launcher draws it.
    rgb = gradient(size, size, -origin[0] * px, -origin[1] * px, (VIEWPORT - origin[0]) * px, (VIEWPORT - origin[1]) * px)
    return paint(rgb, layers, size, size, px, origin)


# ----------------------------------------------------------------------------- outputs
FOREGROUND_SCALE = 0.90
LEGACY_DENSITIES = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}


def foreground_layers():
    return Book().layers(FOREGROUND_SCALE, VIEWPORT / 2, VIEWPORT / 2)


def monochrome_layers():
    return Book().layers(FOREGROUND_SCALE, VIEWPORT / 2, VIEWPORT / 2, cover_alpha=0.5)


def stat_layers():
    # 24dp status icon: the book fills the 20dp live area, everything fully opaque.
    return StatBook().layers(20.0 / 52.8, 12.0, 12.0, with_lines=False, cover_alpha=1.0)


def check_safe_zone(layers):
    worst = 0.0
    for commands, _, _ in layers:
        for _, pts in commands:
            for x, y in pts:
                worst = max(worst, math.hypot(x - VIEWPORT / 2, y - VIEWPORT / 2))
    if worst > SAFE_RADIUS:
        sys.exit(f"mark leaves the adaptive safe zone: {worst:.2f} > {SAFE_RADIUS}")
    return worst


def write(path, text):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8", newline="\n") as handle:
        handle.write(text)


def save_png(image, path):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    image.save(path, "PNG", optimize=True)


def legacy_icon(size, layers, round_shape):
    # Show a little more than the 72dp a launcher shows so the mark keeps some air in a small icon.
    rgb = composed(size, layers, window=76.0)
    unit = size / 48.0
    alpha = circle_mask(size, 2 * unit) if round_shape else rounded_rect_mask(size, 3 * unit, 9 * unit)
    return to_image(rgb, alpha)


def feature_graphic(width=1024, height=500):
    rgb = gradient(width, height)
    # Two soft discs for depth, then the mark in the middle.
    ys, xs = np.mgrid[0:height, 0:width]
    for cx, cy, radius, strength in ((150, 470, 300, 0.07), (930, 10, 260, 0.06)):
        disc = (np.hypot(xs - cx, ys - cy) < radius)[..., None] * strength
        rgb = rgb * (1 - disc) + 255 * disc
    book = Book()
    px = 6.4
    layers = book.layers(1.0, 0.0, 0.0)
    return to_image(paint(rgb, layers, width, height, px, (-width / 2 / px, -height / 2 / px)))


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("--preview", metavar="DIR", help="also write preview sheets to DIR")
    args = parser.parse_args()

    fg, mono, stat = foreground_layers(), monochrome_layers(), stat_layers()
    reach = max(check_safe_zone(fg), check_safe_zone(mono))

    drawable = os.path.join(RES, "drawable")
    write(os.path.join(drawable, "ic_launcher_background.xml"), background_xml())
    write(os.path.join(drawable, "ic_launcher_foreground.xml"),
          vector_xml(108, VIEWPORT, fg, "Adaptive icon foreground: the open-book mark, inside the 66dp safe zone."))
    write(os.path.join(drawable, "ic_launcher_monochrome.xml"),
          vector_xml(108, VIEWPORT, mono, "Themed-icon layer (Android 13+): only the alpha channel is used."))
    write(os.path.join(drawable, "ic_stat_poralekha.xml"),
          vector_xml(24, 24.0, stat, "Notification small icon: white on transparent."))

    for density, size in LEGACY_DENSITIES.items():
        folder = os.path.join(RES, f"mipmap-{density}")
        save_png(legacy_icon(size, fg, round_shape=False), os.path.join(folder, "ic_launcher.png"))
        save_png(legacy_icon(size, fg, round_shape=True), os.path.join(folder, "ic_launcher_round.png"))

    save_png(to_image(composed(512, fg, window=72.0)), os.path.join(GRAPHICS, "icon-512.png"))
    save_png(feature_graphic(), os.path.join(GRAPHICS, "feature-graphic-1024x500.png"))
    print(f"assets written; the mark reaches {reach:.2f} of the {SAFE_RADIUS:.0f}dp safe radius")

    if args.preview:
        previews(args.preview, fg, mono, stat)


def previews(folder, fg, mono, stat):
    os.makedirs(folder, exist_ok=True)
    size = 432
    full = composed(size, fg, window=72.0)
    sheet = Image.new("RGB", (size * 3 + 80, size + 40), (236, 240, 236))
    sheet.paste(to_image(full, circle_mask(size, 0)), (20, 20), to_image(full, circle_mask(size, 0)))
    squircle = to_image(full, rounded_rect_mask(size, 0, size * 0.28))
    sheet.paste(squircle, (size + 40, 20), squircle)
    # Themed icon: tint from the wallpaper palette on a dark tonal background.
    themed = paint(np.zeros((size, size, 3)) + np.array((27, 43, 36.0)), mono, size, size, size / 72.0,
                   ((VIEWPORT - 72) / 2,) * 2, colour=(168, 219, 187))
    themed_img = to_image(themed, circle_mask(size, 0))
    sheet.paste(themed_img, (size * 2 + 60, 20), themed_img)
    sheet.save(os.path.join(folder, "launcher.png"))

    small = Image.new("RGB", (48 * 6 + 70, 68), (236, 240, 236))
    for i, shape in enumerate((False, True)):
        icon = legacy_icon(48, fg, shape)
        small.paste(icon, (10 + i * 58, 10), icon)
        big = legacy_icon(96, fg, shape).resize((48, 48), Image.LANCZOS)
        small.paste(big, (130 + i * 58, 10), big)
    small.resize((small.width * 4, small.height * 4), Image.NEAREST).save(os.path.join(folder, "legacy-48.png"))

    for name, px in (("stat-24", 24), ("stat-96", 96)):
        rgb = paint(np.zeros((px, px, 3)) + 40.0, stat, px, px, px / 24.0)
        scale = 480 // px
        to_image(rgb).resize((px * scale, px * scale), Image.NEAREST).save(os.path.join(folder, f"{name}.png"))


if __name__ == "__main__":
    main()
