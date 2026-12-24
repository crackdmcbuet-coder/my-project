# English for Today – Class One (উচ্চারণ ও অর্থসহ)

NCTB-এর প্রথম শ্রেণির ইংরেজি বইয়ের প্রতিটি পৃষ্ঠা হুবহু রেখে, তার পাশের পৃষ্ঠায় সব ইংরেজি লেখার বাংলা উচ্চারণ ও অর্থ যোগ করা হয়েছে।

- তৈরি বই: `output/English_For_Today_Class_1_Uccharon_Ortho.pdf`
- উচ্চারণ ও অর্থের ডেটা: `data/*.txt` (প্রতি লাইনে `English | উচ্চারণ | অর্থ`)

## আবার বানাতে

```sh
npm install
NODE_PATH=$(npm root -g) node build.mjs        # data/*.txt থেকে উচ্চারণ-অর্থের পৃষ্ঠা তৈরি করে
python3 merge.py source/Class_1_English.pdf    # মূল বইয়ের পৃষ্ঠার সাথে জোড়া লাগায়
```

মূল বইয়ের PDF `source/` ফোল্ডারে রাখতে হবে (রিপোজিটরিতে রাখা হয়নি)। Playwright (Chromium) ও `pypdf` লাগবে।

## সব বই

`./make_book.sh <কোড>` এক ধাপে একটি বই বানায় (ডেটা থেকে পাশের পৃষ্ঠা তৈরি + মূল বইয়ের সাথে জোড়া লাগানো)।

| কোড | বই | ডেটা | মূল PDF (`source/`) | তৈরি বই |
|---|---|---|---|---|
| `e1` | English for Today, Class One | `data/` | `Class_1_English.pdf` | `output/English_For_Today_Class_1_Uccharon_Ortho.pdf` |
| `e2` | English for Today, Class Two | `data2/` | `book2.pdf` | `output2/English_For_Today_Class_2_Uccharon_Ortho.pdf` |
| `e3` | English for Today, Class Three | `data_e3/` | `english3.pdf` | `output_e3/English_For_Today_Class_3_Uccharon_Ortho.pdf` |
| `m1` | প্রাথমিক গণিত, প্রথম শ্রেণি | `data_m1/` | `math1.pdf` | `output_m1/Prathomik_Gonit_Class_1_Somadhan.pdf` |
| `m2` | প্রাথমিক গণিত, দ্বিতীয় শ্রেণি | `data_m2/` | `math2.pdf` | `output_m2/Prathomik_Gonit_Class_2_Somadhan.pdf` |
| `m3` | প্রাথমিক গণিত, তৃতীয় শ্রেণি | `data_m3/` | `math3.pdf` | `output_m3/Prathomik_Gonit_Class_3_Somadhan.pdf` |

- ইংরেজি বইয়ে পাশের পৃষ্ঠা "উচ্চারণ ও অর্থ"; গণিত বইয়ে "সমাধান ও সহজ ব্যাখ্যা" (প্রশ্ন, উত্তর, এক-দুই লাইনের ব্যাখ্যা)।
- ডেটা ফাইলের নিয়ম: `briefs/english_brief.md` ও `briefs/math_brief.md`; ফাইল যাচাই: `python3 tools/check_data.py <ফাইল>`।
- কোনো পৃষ্ঠার লেখা ৯pt-এর নিচে নামলে `build.mjs` নিজে থেকেই সেটি ৩ পৃষ্ঠায় ভাগ করে (`AUTO_SPLIT` দিয়ে সীমা বদলানো যায়)।
- গণিতের ডেটায় `৩/৫` লিখলে তা উপরে-নিচে ভগ্নাংশ হিসেবে ছাপা হয়।
- PDF-এ বাংলা সংখ্যা (০–৯) Noto Sans Bengali ফন্ট থেকে নেওয়া হয়, কারণ Hind Siliguri-র ৪০০/৫০০/৬০০ ওজনে "১" অক্ষরটি বিকৃত।

## Word (.docx) সংস্করণ

`./make_docx.sh <কোড>` একই ডেটা থেকে বইটির Word ফাইল বানায় (তৈরি বইয়ের পাশেই, একই নামে `.docx`)।

- মূল বইয়ের প্রতিটি পৃষ্ঠা ছবি হিসেবে থাকে; তার পরের পৃষ্ঠা থেকে সেই পৃষ্ঠার "উচ্চারণ ও অর্থ" বা "সমাধান ও সহজ ব্যাখ্যা" সাধারণ লেখা ও টেবিল হিসেবে থাকে, তাই Word-এ সরাসরি সম্পাদনা করা যায়।
- পাতার মাপ A4। PDF-এর মতো এক পৃষ্ঠায় আঁটানোর জন্য লেখা ছোট করা হয় না; লেখা বেশি হলে পরের পাতায় গড়ায়।
- যাচাই: `python3 tools/check_docx.py <ডেটা ফোল্ডার> <মূল PDF> <docx>` — ডেটার প্রতিটি লেখা ফাইলে আছে কি না এবং প্রতিটি মূল পৃষ্ঠার ছবি আছে কি না দেখে।
- `python3 tools/fit_docx.py <কোড>` ফাইলটি LibreOffice দিয়ে ছেপে দেখে; কোনো অংশের শেষ পাতায় মাত্র এক-দুই লাইন গড়ালে সেই অংশের লেখা এক ধাপ ছোট করে (১০০% → ৯৪% → ৮৮% → ৮২%) আবার বানায়। ফল `docx_fit/<কোড>.json`-এ থাকে, `make_docx.sh` সেটি পড়ে। Word-এর সাজানো LibreOffice থেকে সামান্য আলাদা হতে পারে, তাই এটি বাড়তি পাতা কমায়, শূন্য হওয়ার নিশ্চয়তা দেয় না।
- বাংলা লেখার ফন্ট হিসেবে `Nirmala UI` বলা আছে (Windows-এ থাকে); না থাকলে Word নিজের বাংলা ফন্ট বসায়।
- লাগে: npm-এর `docx` প্যাকেজ, `pdftoppm` (Poppler), আর `fit_docx.py`-এর জন্য LibreOffice।
