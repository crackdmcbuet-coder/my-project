# নবম-দশম শ্রেণি — অল-ইন-ওয়ান সহায়ক বই

এনসিটিবির ২০২৬ শিক্ষাবর্ষের পাঠ্যবই অনুসরণে তৈরি বাংলা সহায়ক বই: প্রতিটি ধারণার সহজ ব্যাখ্যা, সূত্র,
ইনফোগ্রাফিক, ধাপে ধাপে চলা (অ্যানিমেটেড) চিত্র এবং পাঠ্যবইয়ের প্রতিটি অনুশীলনীর পূর্ণ সমাধান।
এগুলো স্বতন্ত্র সহায়ক বই; এনসিটিবির প্রকাশনা নয়।

| বই | উৎস ফোল্ডার | PDF | ওয়েব সংস্করণ |
|---|---|---|---|
| গণিত (১৭ অধ্যায়) | `book/src/` | `book/dist/class-9-10-math-all-in-one.pdf` | `book/dist/web/` |
| উচ্চতর গণিত (১৪ অধ্যায়) | `books/higher-math/src/` | `books/higher-math/dist/…pdf` | `books/higher-math/dist/web/` |
| জীববিজ্ঞান (১৪ অধ্যায়) | `books/biology/src/` | `books/biology/dist/…pdf` | `books/biology/dist/web/` |

প্রতিটি বইয়ের দুটি সংস্করণ:

- **PDF** — ছাপা ও অফলাইনে পড়ার জন্য (A4, সূচিপত্র ও বুকমার্কসহ)।
- **ওয়েব সংস্করণ** — `dist/web/index.html` ব্রাউজারে খুললেই চলে; চিত্রগুলো ধাপে ধাপে আঁকা হয়, আর
  “অনুশীলন মোড” চালু করলে সমাধান লুকানো থাকে।

## Building

```
cd book/build
npm install
node check.mjs            # lint every chapter (math, KaTeX, boxes, figures, page width)
node build.mjs            # PDF  (needs Playwright's Chromium and python3 with pypdf)
node web.mjs              # web edition
BOOK=../../books/higher-math node build.mjs   # another book: point BOOK at its folder
```

Sources are Markdown with LaTeX math and inline SVG; the writing rules are in `book/build/AUTHORING.md`
(biology additions in `AUTHORING-BIO.md`) and a syntax tour in `book/build/sample.md`.
