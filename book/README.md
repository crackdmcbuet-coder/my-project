# অষ্টম শ্রেণির গণিত — সহজ ব্যাখ্যা ও পূর্ণাঙ্গ সমাধান

এনসিটিবি-র ২০২৬ শিক্ষাবর্ষের অষ্টম শ্রেণির গণিত পাঠ্যবই (বাংলা ভার্সন) অনুসরণে লেখা একটি সহায়ক বই: প্রতিটি ধারণার সহজ ব্যাখ্যা, পাঠ্যবইয়ের উদাহরণ ও "কাজ", এবং ১১টি অধ্যায়ের সব অনুশীলনীর ধাপে ধাপে সমাধান।

## তৈরি ফাইল

| ফাইল | কীসের জন্য |
|---|---|
| [`class-8-math-all-in-one.pdf`](class-8-math-all-in-one.pdf) | পড়ার সংস্করণ (মোবাইল/কম্পিউটার): প্রচ্ছদসহ, সূচিপত্র থেকে ক্লিক করে যাওয়া যায় |
| [`class-8-math-print-interior.pdf`](class-8-math-print-interior.pdf) | ছাপার সংস্করণ, ভেতরের পৃষ্ঠা: B5 (১৭৬ × ২৫০ মিমি), বাঁধাইয়ের দিকে বাড়তি মার্জিন, পৃষ্ঠা সংখ্যা ৮-এর গুণিতক |
| [`class-8-math-print-cover.pdf`](class-8-math-print-cover.pdf) | ছাপার প্রচ্ছদ: সামনের ও পেছনের মলাট, চারদিকে ৩ মিমি ব্লিড (স্পাইন ছাপাখানা পৃষ্ঠা ও কাগজ অনুযায়ী বসাবে) |

লেখক, প্রকাশক ও মূল্য বসাতে `build.js`-এর `BOOK` অংশে `author`, `publisher`, `price` লিখে আবার বিল্ড করো।

## ফোল্ডার

| পথ | কী আছে |
|---|---|
| `content/chNN/*.md` | অধ্যায়ের লেখা (Markdown + KaTeX গণিত + ইনলাইন SVG চিত্র) |
| `content/preface.md` | ভূমিকা |
| `build.js` | Markdown → HTML → PDF |
| `book.css` | পৃষ্ঠার নকশা (B5) |

## বই তৈরি

```
npm install
node build.js --all                # তিনটি PDF-ই -> dist/
node build.js                      # শুধু পড়ার সংস্করণ
node build.js --edition print      # শুধু ছাপার ভেতরের পৃষ্ঠা
node build.js --edition cover      # শুধু ছাপার প্রচ্ছদ
node build.js --only ch03 --png    # একটি অধ্যায়ের প্রিভিউ
node build.js --check              # শুধু মার্কআপ/গণিতের ভুল খোঁজা
```

দরকার: Node.js, Playwright-এর Chromium, এবং `pdftotext`/`pdftoppm` (poppler)।

## লেখার নিয়ম সংক্ষেপে

- ফাইলের নাম বর্ণানুক্রমে সাজে: `NN-theory-*.md`, `NN-ex-<নম্বর>.md`, `90-summary.md`।
- বাক্স: `::: easy | def | formula | rule | example | work | theorem | tip | warn | summary | practice | q | sol` … `:::`
- গণিত: `$...$` ও `$$...$$` (KaTeX); সব সংখ্যা বাংলা অঙ্কে; গণিতের ভেতরে বাংলা শব্দ `\text{}`-এ।
- চিত্র: ইনলাইন `<svg ... data-caption="...">`।
