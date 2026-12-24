#!/bin/sh
# Copy the per-chapter planning notes (outline / answer-key transcription / question transcription) that the
# mapping agents write in the scratch work directories into the repository, so an interrupted job can resume
# in a fresh container. Usage: sync-notes.sh <scratch-root>
S="$1"; R="$(cd "$(dirname "$0")/../.." && pwd)"
sync() { # <work dir> <notes dir>
  [ -d "$1" ] || return 0
  for d in "$1"/ch*; do
    [ -d "$d" ] || continue
    mkdir -p "$2/$(basename "$d")"
    for f in outline.md answers.md questions.md; do [ -f "$d/$f" ] && cp "$d/$f" "$2/$(basename "$d")/$f"; done
  done
}
sync "$S/work" "$R/book/notes"
for b in higher-math biology physics chemistry science-6 science-7 science-8 math-6 math-7; do
  case $b in higher-math) w=work-hmath;; biology) w=work-bio;; *) w=work-$b;; esac
  sync "$S/$w" "$R/books/$b/notes"
done
