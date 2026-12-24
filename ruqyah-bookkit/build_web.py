#!/usr/bin/env python3
"""Build the web edition of a book: BOOK/web/index.html, style.css and app.js.

Usage: python3 build_web.py BOOK_FOLDER
       python3 build_web.py --info BOOK_FOLDER    the book's figure names as JSON (shots.js reads this)

BOOK_FOLDER holds bn.txt, en.txt and book.py. The page carries both
languages, the full text, and the figures that the manuscripts place with
"@fig: name" lines and book.py defines. The work is done in webkit.py;
styles and behaviour are web/style.css and web/app.js of this kit, copied
into the book's web folder on every build.
"""
import json
import sys

import webkit


def main(argv):
    args = [a for a in argv if not a.startswith("--")]
    if len(args) != 1 or any(a != "--info" for a in argv if a.startswith("--")):
        raise SystemExit(__doc__.strip())
    if "--info" in argv:
        book = webkit.Book(args[0])
        print(json.dumps({"figures": book.order, "web_only": sorted(book.web_only)}))
    else:
        webkit.build(args[0])


if __name__ == "__main__":
    main(sys.argv[1:])
