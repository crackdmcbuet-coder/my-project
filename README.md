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

## Class Two বই

একই স্ক্রিপ্ট দিয়ে Class Two বইটিও তৈরি হয় (ডেটা `data2/`, ফলাফল `output2/`):

```
DATA_DIR=data2 OUT_DIR=output2 PAGE_W=552.332 PAGE_H=720 NODE_PATH=$(npm root -g) node build.mjs
OUT_DIR=output2 BOOK_TITLE="English for Today — Class Two (উচ্চারণ ও অর্থসহ)" python3 merge.py source/book2.pdf output2/English_For_Today_Class_2_Uccharon_Ortho.pdf
```
