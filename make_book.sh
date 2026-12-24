#!/usr/bin/env bash
# Build one book: ./make_book.sh <e1|e2|e3|m1|m2|m3>
set -euo pipefail
cd "$(dirname "$0")"
case "${1:-}" in
  e1) DATA=data;    OUT=output;    SRC=source/Class_1_English.pdf; W=522;     H=684;     MODE=;     NAME=English_For_Today_Class_1_Uccharon_Ortho;  TITLE="English for Today — Class One (উচ্চারণ ও অর্থসহ)";;
  e2) DATA=data2;   OUT=output2;   SRC=source/book2.pdf;           W=522;     H=684;     MODE=;     NAME=English_For_Today_Class_2_Uccharon_Ortho;  TITLE="English for Today — Class Two (উচ্চারণ ও অর্থসহ)";;
  e3) DATA=data_e3; OUT=output_e3; SRC=source/english3.pdf;        W=522;     H=684;     MODE=;     NAME=English_For_Today_Class_3_Uccharon_Ortho;  TITLE="English for Today — Class Three (উচ্চারণ ও অর্থসহ)";;
  m1) DATA=data_m1; OUT=output_m1; SRC=source/math1.pdf;           W=522;     H=684;     MODE=math; NAME=Prathomik_Gonit_Class_1_Somadhan;          TITLE="প্রাথমিক গণিত — প্রথম শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  m2) DATA=data_m2; OUT=output_m2; SRC=source/math2.pdf;           W=522;     H=684;     MODE=math; NAME=Prathomik_Gonit_Class_2_Somadhan;          TITLE="প্রাথমিক গণিত — দ্বিতীয় শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  m3) DATA=data_m3; OUT=output_m3; SRC=source/math3.pdf;           W=522;     H=684;     MODE=math; NAME=Prathomik_Gonit_Class_3_Somadhan;          TITLE="প্রাথমিক গণিত — তৃতীয় শ্রেণি (সমাধান ও সহজ ব্যাখ্যাসহ)";;
  *) echo "usage: $0 <e1|e2|e3|m1|m2|m3>"; exit 2;;
esac
mkdir -p "$OUT"
# companion pages are the size of the book's inner pages (522 x 684 pt; only the covers are larger);
# a page whose text would be under 9pt is split into three
AUTO_SPLIT=${AUTO_SPLIT:-9} MODE=$MODE DATA_DIR=$DATA OUT_DIR=$OUT PAGE_W=$W PAGE_H=$H NODE_PATH=$(npm root -g) node build.mjs
OUT_DIR=$OUT BOOK_TITLE="$TITLE" python3 merge.py "$SRC" "$OUT/$NAME.pdf"
