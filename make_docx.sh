#!/usr/bin/env bash
# Build the Word (.docx) edition of one book: ./make_docx.sh <e1|e2|e3|m1|m2|m3>
# Each original page is a picture; the companion text after it is ordinary, editable Word text.
set -euo pipefail
cd "$(dirname "$0")"
case "${1:-}" in
  e1) DATA=data;    OUT=output;    SRC=source/Class_1_English.pdf; MODE=;     NAME=English_For_Today_Class_1_Uccharon_Ortho; TITLE="English for Today — Class One (উচ্চারণ ও অর্থসহ)";;
  e2) DATA=data2;   OUT=output2;   SRC=source/book2.pdf;           MODE=;     NAME=English_For_Today_Class_2_Uccharon_Ortho; TITLE="English for Today — Class Two (উচ্চারণ ও অর্থসহ)";;
  e3) DATA=data_e3; OUT=output_e3; SRC=source/english3.pdf;        MODE=;     NAME=English_For_Today_Class_3_Uccharon_Ortho; TITLE="English for Today — Class Three (উচ্চারণ ও অর্থসহ)";;
  m1) DATA=data_m1; OUT=output_m1; SRC=source/math1.pdf;           MODE=math; NAME=Prathomik_Gonit_Class_1_Somadhan;         TITLE="প্রাথমিক গণিত — প্রথম শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  m2) DATA=data_m2; OUT=output_m2; SRC=source/math2.pdf;           MODE=math; NAME=Prathomik_Gonit_Class_2_Somadhan;         TITLE="প্রাথমিক গণিত — দ্বিতীয় শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  m3) DATA=data_m3; OUT=output_m3; SRC=source/math3.pdf;           MODE=math; NAME=Prathomik_Gonit_Class_3_Somadhan;         TITLE="প্রাথমিক গণিত — তৃতীয় শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  *) echo "usage: $0 <e1|e2|e3|m1|m2|m3>"; exit 2;;
esac
# docx_fit/<code>.json (made by tools/fit_docx.py) lists the sections whose text is slightly reduced to save a nearly empty page
SCALES=docx_fit/$1.json MODE=$MODE DATA_DIR=$DATA BOOK_TITLE="$TITLE" NODE_PATH=$(npm root -g) node build_docx.mjs "$SRC" "$OUT/$NAME.docx"
if [ "${2:-}" = "--print-path" ]; then echo "PATH=$OUT/$NAME.docx"; fi
