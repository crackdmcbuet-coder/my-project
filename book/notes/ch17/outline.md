# অধ্যায় ১৭ «পরিসংখ্যান (Statistics)» — outline

PDF pages 331–349 (printed ৩২৬–৩৪৪; printed = PDF − 5). Answer key: PDF 359 (only two entries, see answers.md).

Flow: chapter intro + goals (331) → উপাত্তের উপস্থাপন, গণসংখ্যা নিবেশন সারণি (331–332) → ক্রমযোজিত গণসংখ্যা (332–333) →
চলক, বিচ্ছিন্ন ও অবিচ্ছিন্ন চলক (333–334) → উপাত্তের লেখচিত্র, গণসংখ্যা বহুভুজ (334–337) → অজিভ রেখা (337–338) →
কেন্দ্রীয় প্রবণতা, গাণিতিক গড়, সংক্ষিপ্ত পদ্ধতি, গুরুত্বযুক্ত গড় (338–341) → মধ্যক (341–344) → প্রচুরক (344–347) →
অনুশীলনী ১৭ (347–348) → নমুনা প্রশ্ন (349).

No theorems, corollaries or constructions in this chapter. 15 worked examples, 9 "কাজ" boxes, 2 boxed notes,
7 graph figures in the theory + 1 graph figure in the exercise (question ৮ depends on it).

---

## (a) THEORY

### PDF 331 (printed ৩২৬)
- Chapter title: অধ্যায় ১৭ পরিসংখ্যান (Statistics); introductory paragraph.
- Learning goals (6 bullets): explain ক্রমযোজিত গণসংখ্যা, গণসংখ্যা বহুভুজ, অজিভ রেখা; interpret data with polygon and ogive;
  explain the measures of central tendency; explain why the short method is needed; find গড়, মধ্যক, প্রচুরক by the short
  method; interpret polygon and ogive graphs.
- Heading **উপাত্তের উপস্থাপন (Presentation of Data)**: numeric (non-qualitative) information = data (উপাত্ত); raw data is
  অবিন্যস্ত; must be arranged and tabulated. Recap of the procedure: পরিসর → শ্রেণি ব্যবধান ও শ্রেণি সংখ্যা → ট্যালি চিহ্ন →
  গণসংখ্যা নিবেশন সারণি.
- **উদাহরণ ১** (statement starts here): frequency table of 31 January minimum temperatures (Srimangal).

### PDF 332 (printed ৩২৭)
- উদাহরণ ১ data (31 values): 14, 14, 14, 13, 12, 13, 10, 10, 11, 12, 11, 10, 9, 8, 9, 11, 10, 10, 8, 9, 7, 6, 6, 6, 6, 7, 8,
  9, 9, 8, 7 (all in °C).
  Solution: smallest 6, largest 14; **পরিসর $=(14-6)+1=9$**; class interval 3 ⇒ number of classes $9/3=3$.
  Table: $6^\circ-8^\circ$: 11; $9^\circ-11^\circ$: 13; $12^\circ-14^\circ$: 7; total 31. Term: গণসংখ্যা = ঘটন সংখ্যা.
- **কাজ** (p. ৩২৭): split the class into two groups; make the frequency table of the members' weights (kg). [activity
  needing own data]
- Heading **ক্রমযোজিত সংখ্যা (Cumulative Frequency)**: terms শ্রেণির সীমা, নিম্নসীমা, উচ্চসীমা; cumulative frequency = running
  total; table for উদাহরণ ১: 11, $(11+13)=24$, $(24+7)=31$.
- **উদাহরণ ২** (statement): cumulative frequency table of English marks of 40 students (full marks 100).
  Data: 70, 40, 35, 60, 55, 58, 45, 60, 65, 80, 70, 46, 50, 60, 65, 70, 58, 60, 48, 70, 36, 85, 60, 50, 46, 65, 55, 61,
  72, 85, 90, 68, 65, 50, 40, 56, 60, 65, 46, 76.

### PDF 333 (printed ৩২৮)
- উদাহরণ ২ solution: formula **পরিসর = (সর্বোচ্চ মান − সর্বনিম্ন মান) + 1** $=(90-35)+1=56$; class interval 5 ⇒
  $56/5=11.2$ ⇒ 12 classes (rule: a decimal is rounded UP to the next whole number).
  Table (class: frequency, cumulative): 35–39: 2, 2 · 40–44: 2, 4 · 45–49: 5, 9 · 50–54: 3, 12 · 55–59: 5, 17 ·
  60–64: 7, 24 · 65–69: 6, 30 · 70–74: 5, 35 · 75–79: 1, 36 · 80–84: 1, 37 · 85–89: 2, 39 · 90–94: 1, 40. (verified)
- Heading **চলক (Variable)**: the numbers used in data are values of a variable (temperature in Ex. 1, marks in Ex. 2).
- Heading **বিচ্ছিন্ন ও অবিচ্ছিন্ন চলক (Discrete and Continuous Variable)**: discrete = only whole-number values (marks,
  population); continuous = any real value (temperature, age, height, weight); between two values of a continuous
  variable any number is also a possible value.
- Rule — making class intervals continuous: take the midpoint of a class's upper limit and the next class's lower limit
  ⇒ **প্রকৃত উচ্চসীমা** of that class and **প্রকৃত নিম্নসীমা** of the next. For উদাহরণ ১: first class $5.5^\circ$ to $8.5^\circ$,
  second $8.5^\circ$ to $11.5^\circ$.

### PDF 334 (printed ৩২৯)
- **কাজ** (p. ৩২৯): form a group of at most 40 classmates; with their weights/heights make a frequency table and a
  cumulative frequency table. [activity needing own data] — belongs to the চলক/সারণি block above.
- Heading **উপাত্তের লেখচিত্র (Graphs or Plots of Data)**: why graphs; up to class 8: রেখাচিত্র, আয়তলেখ; here: গণসংখ্যা
  বহুভুজ and অজিভ রেখা from frequency / cumulative tables.
- Heading **গণসংখ্যা বহুভুজ (Frequency Polygon)**: first draw the histogram of continuous data, then the polygon.
- **উদাহরণ ৩**: weights of 60 class-10 students — 46–50: 5, 51–55: 10, 56–60: 20, 61–65: 15, 66–70: 10.
  (ক) draw the histogram (খ) draw the frequency polygon from the histogram.
  Solution table: continuous class limits 45.5–50.5, 50.5–55.5, 55.5–60.5, 60.5–65.5, 65.5–70.5; class midpoints 48, 53,
  58, 63, 68. (ক) scale: one square = 5 units; $x$-axis class limits starting at 45.5 with a break mark (ছেদ চিহ্ন)
  between the origin and 45.5; $y$-axis frequency.

### PDF 335 (printed ৩৩০)
- Figure: histogram of উদাহরণ ৩ ($x$: 45.5 … 70.5, $y$: 0–25).
- (খ) method: mark the midpoints of the top sides of the rectangles, join them by line segments; join the two end
  points to the $x$-axis (at the midpoints of the empty classes before the first and after the last class).
  Figure: histogram with the polygon on it.
- **Boxed definition — গণসংখ্যা বহুভুজ**: the graph obtained by joining, in order, the points showing frequency against
  the class intervals of continuous data; the segments pass through the class midpoints.
- **উদাহরণ ৪**: draw the polygon of: 10–20: 8, 20–30: 10, 30–40: 15, 40–50: 30, 50–60: 45, 60–70: 41, 70–80: 15,
  80–90: 7 (midpoints 15, 25, …, 85 given in the table). Solution: $x$: one square = 10 units, $y$: one square = 5
  units; draw histogram, mark midpoints, join, close onto the $x$-axis.

### PDF 336 (printed ৩৩১)
- Figure for উদাহরণ ৪ (histogram + polygon; $x$: 10–100, $y$: 0–45).
- **কাজ** (p. ৩৩১): draw the frequency polygon of your classmates' Bangla marks in the first terminal exam. [own data]
- **উদাহরণ ৫**: science marks of 50 class-10 students — 31–40: 6, 41–50: 8, 51–60: 10, 61–70: 12, 71–80: 5, 81–90: 7,
  91–100: 2; draw the polygon WITHOUT a histogram. Solution: data discrete; use class midpoints
  $\dfrac{31+40}{2}=35.5$, then 45.5, 55.5, 65.5, 75.5, 85.5, 95.5. Scale as printed: $x$: one square = one unit(!),
  $y$: one square = 2 units (the figure actually uses 10 units per square on $x$).

### PDF 337 (printed ৩৩২)
- Figure for উদাহরণ ৫ (shaded polygon; $x$: 10–100, $y$: 0–14; starts on the axis near 30, ends near 100).
- **কাজ** (p. ৩৩২) — has concrete data, fully solvable: draw the frequency polygon of the heights of 100 college students:
  141–150: 5, 151–160: 16, 161–170: 56, 171–180: 11, 181–190: 12.
- Heading **ক্রমযোজিত গণসংখ্যা লেখচিত্র বা অজিভ রেখা (Cumulative Frequency Graph or Ogive Graph)**: put the UPPER limits of
  the classes on the $x$-axis and the cumulative frequencies on the $y$-axis.
- **উদাহরণ ৬**: marks (out of 50) of 60 students — 1–10: 8, 11–20: 12, 21–30: 15, 31–40: 18, 41–50: 7; draw the ogive.
  Solution: cumulative 8, $8+12=20$, $15+20=35$, $18+35=53$, $7+53=60$. Scale: on both axes one square = 2 units.

### PDF 338 (printed ৩৩৩)
- Figure: ogive of উদাহরণ ৬ — through (0,0), (10,8), (20,20), (30,35), (40,53), (50,60).
- **কাজ** (p. ৩৩৩): cumulative frequency table and ogive of the maths marks of classmates who scored 50 or more. [own data]
- Heading **কেন্দ্রীয় প্রবণতা (Central Tendency)**: ordered data cluster near a middle value; in a frequency table one
  middle class has the largest frequency; this tendency = কেন্দ্রীয় প্রবণতা; the central value represents the data.
  Measures: (১) গাণিতিক গড় (২) মধ্যক (৩) প্রচুরক.
- Heading **গাণিতিক গড় (Arithmetic Average or Mean)**: sum ÷ number; for many data the direct way is long and
  error-prone ⇒ classify and use the short method.
- **উদাহরণ ৭** (statement): mean of marks — 25–34: 5, 35–44: 10, 45–54: 15, 55–64: 20, 65–74: 30, 75–84: 16, 85–94: 4.

### PDF 339 (printed ৩৩৪)
- উদাহরণ ৭ solution: formula **শ্রেণি মধ্যমান = (শ্রেণির ঊর্ধ্বমান + শ্রেণির নিম্নমান) / 2**; table with $x_i$ = 29.5, 39.5, …,
  89.5 and $f_ix_i$ = 147.5, 395, 742.5, 1190, 2085, 1275 [misprint, correct value 1272], 358; $n=100$,
  $\sum f_ix_i=6190$; formula **গড় $=\dfrac1n\sum_{i=1}^{k}f_ix_i$** $=6190/100=61.9$.
- Heading **শ্রেণিবিন্যাসকৃত উপাত্তের গাণিতিক গড় (সহজ পদ্ধতি)** — 5 steps: (১) find the class midvalues; (২) choose a
  convenient midvalue as আনুমানিক গড় $a$; (৩) ধাপ বিচ্যুতি $u=\dfrac{\text{মধ্যমান}-\text{আনুমানিক গড়}}{\text{ব্যাপ্তি}}$;
  (৪) multiply each $u$ by its class frequency; (৫) find the mean of the deviations and add the assumed mean.
- **সংক্ষিপ্ত পদ্ধতি formula**: $\bar x=a+\dfrac{\sum_{i=1}^{k}f_iu_i}{n}\times h$, where $\bar x$ = mean, $a$ = assumed mean,
  $f_i$ = frequency of class $i$, $u_if_i$ = frequency × step deviation of class $i$, $h$ = class width, $k$ = number of
  classes, $n$ = total frequency.

### PDF 340 (printed ৩৩৫)
- **উদাহরণ ৮**: production cost (in hundred taka) — 2–6: 1, 6–10: 9, 10–14: 21, 14–18: 47, 18–22: 52, 22–26: 36,
  26–30: 19, 30–34: 3; mean cost by the short method. Table: midvalues 4, 8, …, 32; $a=20$, $h=4$; $u_i=-4,\ldots,3$;
  $f_iu_i=-4,-27,-42,-47,0,36,38,9$; $n=188$, $\sum f_iu_i=-37$; $\bar x=20+\dfrac{-37}{188}\times4=20-0.79=19.21$;
  conclusion "approximately 19 hundred taka".
- Heading **গুরুত্ব যুক্ত উপাত্তের গড় নির্ণয় (Determination of Weighted Average)**: values $x_1,\ldots,x_n$ with weights
  $w_1,\ldots,w_n$; formula **$\overline{x_w}=\dfrac{\sum_{i=1}^{n}x_iw_i}{\sum_{i=1}^{n}w_i}$**.
- **উদাহরণ ৯** (statement): mean pass rate of 6 university departments — pass rate (%) / students: গণিত 70 / 80,
  পরিসংখ্যান 80 / 120, ইংরেজি 50 / 100, বাংলা 90 / 225, প্রাণিবিদ্যা 60 / 135, রাষ্ট্রবিজ্ঞান 85 / 300.

### PDF 341 (printed ৩৩৬)
- উদাহরণ ৯ solution: $x_iw_i$ = 5600, 9600, 5000, 20250, 8100, 25500; $\sum w_i=960$, $\sum x_iw_i=74050$;
  $\overline{x_w}=74050/960=77.14$.
- **কাজ** (p. ৩৩৬): collect the SSC pass rates and candidate numbers of some schools of your upazila and find the mean
  pass rate. [own data — weighted mean]
- Heading **মধ্যক (Median)**: the middle value of ordered data. Rule: $n$ odd ⇒ value of the $\dfrac{n+1}{2}$-th term;
  $n$ even ⇒ mean of the $\dfrac n2$-th and $\left(\dfrac n2+1\right)$-th terms.
- **উদাহরণ ১০**: heights (cm) of 51 students — 150: 4, 155: 6, 160: 12, 165: 16, 170: 8, 175: 5; find the median.
  Cumulative: 4, 10, 22, 38, 46, 51.

### PDF 342 (printed ৩৩৭)
- উদাহরণ ১০ conclusion: $n=51$ odd ⇒ $\dfrac{51+1}{2}=26$-th term $=165$ cm; remark: terms 23 to 38 all equal 165.
- **উদাহরণ ১১**: maths marks of 60 students — 40: 2, 45: 4, 50: 4, 55: 3, 60: 7, 70: 10, 80: 16, 85: 6, 90: 4, 95: 3,
  100: 1; median. Cumulative 2, 6, 10, 13, 20, 30, 46, 52, 56, 59, 60; $n=60$ even ⇒ (30th + 31st)/2 $=(70+80)/2=75$.
- **কাজ** (p. ৩৩৭), two parts: (ক) with the heights (cm) of 49 classmates make a frequency table and find the median
  without a formula; (খ) drop 9 of them and find the median height of the remaining 40. [own data]
- Heading **শ্রেণিবিন্যস্ত উপাত্তের মধ্যক নির্ণয়**: the median is the value of the $\dfrac n2$-th term; formula
  **মধ্যক $=L+\left(\dfrac n2-F_c\right)\times\dfrac{h}{f_m}$**, $L$ = lower limit of the median class, $n$ = total
  frequency, $F_c$ = cumulative frequency of the class before the median class, $f_m$ = frequency of the median class,
  $h$ = class width.

### PDF 343 (printed ৩৩৮)
- **উদাহরণ ১২** (creative style, ক-খ-গ): time (seconds) — 30–35: 3, 36–41: 10, 42–47: 18, 48–53: 25, 54–59: 8, 60–65: 6.
  (ক) what is a frequency distribution table? (খ) find the median (গ) draw the polygon.
  Solution: (ক) definition. (খ) cumulative 3, 13, 31, 56, 64, 70; $n=70$, $n/2=35$ ⇒ median class 48–53; $L=48$,
  $F_c=31$, $f_m=25$, $h=6$; median $=48+(35-31)\times\dfrac{6}{25}=48.96$. (গ) midvalue of the class before the first
  = 26.5, after the last = 68.5; $x$: midvalues with a break mark from 0 to 26.5; $y$: side of one smallest square = 2.

### PDF 344 (printed ৩৩৯)
- উদাহরণ ১২ (গ) table of midvalues 32.5, 38.5, 44.5, 50.5, 56.5, 62.5 with frequencies, and the polygon figure
  (points (26.5,0), (32.5,3), (38.5,10), (44.5,18), (50.5,25), (56.5,8), (62.5,6), (68.5,0)).
- **কাজ** (p. ৩৩৯): two groups; time each member needs to solve a problem — (ক) frequency table (খ) median from the
  table. [own data]
- Heading **প্রচুরক (Mode)**: the value that occurs most often; data can have one or several modes; no repeated value ⇒
  no mode.
- Heading **শ্রেণিবিন্যস্ত উপাত্তের প্রচুরক নির্ণয়**: formula **প্রচুরক $=L+\dfrac{f_1}{f_1+f_2}\times h$**, $L$ = lower limit of the
  modal class, $f_1$ = frequency of the modal class − frequency of the previous class, $f_2$ = frequency of the modal
  class − frequency of the next class, $h$ = class width.
- **উদাহরণ ১৩** (creative style, statement): 31–40: 4, 41–50: 6, 51–60: 8, 61–70: 12, 71–80: 9, 81–90: 7, 91–100: 4.
  (ক) what is central tendency? (খ) find the mode (গ) draw the ogive.

### PDF 345 (printed ৩৪০)
- উদাহরণ ১৩ solution: (ক) definition of central tendency. (খ) largest frequency 12 in 61–70; $L=61$, $f_1=12-8=4$,
  $f_2=12-9=3$, $h=10$; mode $=61+\dfrac{4}{4+3}\times10=61+5.7=66.7$ (exact 66.71).
  (গ) table: classes 31–40 … 91–100, "অবিচ্ছিন্ন শ্রেণি ব্যাপ্তি" 30–40, 40–50, …, 90–100, cumulative 4, 10, 18, 30, 39, 46,
  50; $x$: break mark from 0 to 30; $y$: side of one smallest square = 5 units; plot at the upper limits, start from
  30 on the $x$-axis, join smoothly.

### PDF 346 (printed ৩৪১)
- Figure: ogive of উদাহরণ ১৩ — (30,0), (40,4), (50,10), (60,18), (70,30), (80,39), (90,46), (100,50).
- **উদাহরণ ১৪**: mode of 41–50: 25, 51–60: 20, 61–70: 15, 71–80: 8 — modal class is the FIRST class; $L=41$,
  $f_1=25-0=25$, $f_2=25-20=5$, $h=10$; mode $=41+\dfrac{25}{30}\times10=49.33$.
- **উদাহরণ ১৫**: mode of 11–20: 4, 21–30: 16, 31–40: 20, 41–50: 25 — modal class is the LAST class; $L=41$,
  $f_1=25-20=5$, $f_2=25-0=25$, $h=10$; mode $=41+\dfrac{5}{30}\times10=42.67$ (প্রায়).

### PDF 347 (printed ৩৪২), top of the page
- **Boxed rule**: if the first class is the modal class, take the frequency of the class before it as zero; if the last
  class is the modal class, take the frequency of the class after it as zero.
- Then the heading «অনুশীলনী ১৭» begins on the same page.

---

## (b) EXERCISES

### অনুশীলনী ১৭ — 8 questions — PDF 347 (১–৪), PDF 348 (৫–৮)

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | what shows the count of data in a class | 4 options | 347 |
| ২ | MCQ (multiple-statement) | table $6^\circ-8^\circ$: 5, $8^\circ-10^\circ$: 9, $10^\circ-12^\circ$: 4; statements $i$ শ্রেণিব্যাপ্তি 3, $ii$ মধ্যক শ্রেণি $8^\circ-10^\circ$, $iii$ তাপমাত্রা অবিচ্ছিন্ন চলক | 3 statements, 4 options | 347 |
| ৩ | MCQ (multiple-statement) | properties of the mode: $i$ measure of central tendency, $ii$ most frequent value, $iii$ may not be unique | 3 statements, 4 options | 347 |
| ৪ | MCQ | pick the median formula ($n$, $L$, $F_c$, $F_m$, $h$) | 4 options | 347 |
| ৫ | graph drawing | polygon AND ogive: 31–40: 6, 41–50: 8, 51–60: 10, 61–70: 12, 71–80: 5, 81–90: 7, 91–100: 2 (50 students) | 2 graphs | 348 |
| ৬ | short computation | median of weights 45: 2, 50: 6, 55: 8, 60: 16, 65: 12, 70: 6 (50 students) | 1 | 348 |
| ৭ | creative (ক-খ-গ) | 50 raw maths marks: type of data, frequency table, mean by short method | 3 | 348 |
| ৮ | creative (ক-খ-গ), depends on a figure | read histogram + polygon: midvalue & frequency, table, median | 3 | 348 |

Option lists (verbatim content):
- ১: ক) শ্রেণি সীমা খ) শ্রেণির মধ্যবিন্দু গ) শ্রেণি সংখ্যা ঘ) শ্রেণির গণসংখ্যা
- ২, ৩: ক) $i$ ও $ii$ খ) $i$ ও $iii$ গ) $ii$ ও $iii$ ঘ) $i$, $ii$ ও $iii$
- ৪: ক) $L+\left(\dfrac n2-F_c\right)\times\dfrac{h}{F_m}$ খ) $L+\left(\dfrac n2-F_m\right)\times\dfrac{h}{F_m}$
  গ) $L-\left(\dfrac n2-F_c\right)\times\dfrac{h}{F_m}$ ঘ) $L-\left(\dfrac n2-F_m\right)\times\dfrac{h}{F_m}$
  (stem: data count $n$, lower limit of the median class $L$, cumulative frequency of the class before the median class
  $F_c$, frequency of the median class $F_m$, class width $h$)

Question ৭ data (50 values, three printed lines of 20 + 20 + 10):
76, 65, 98, 79, 64, 68, 56, 73, 83, 57, 55, 92, 45, 77, 87, 46, 32, 75, 89, 48,
97, 88, 65, 73, 93, 58, 41, 69, 63, 39, 84, 56, 45, 73, 93, 62, 67, 69, 65, 53,
78, 64, 85, 53, 73, 34, 75, 82, 67, 62.
Parts: (ক) what kind of data is this? what does the frequency of a class indicate in a distribution? (খ) make a
frequency table with a suitable class interval (গ) find the mean of the marks by the short method.

Question ৮ figure (PDF 348): histogram with a frequency polygon on it. $x$-axis labelled 30, 40, 50, 60, 70, 80, 90, 100
with a break mark near the origin; $y$-axis 0–11. Bars: 30–40 height 3, 40–50 height 6, 50–60 height 11, 60–70 height 8,
70–80 height 2 (alternating light/dark grey). Polygon dots at (35,3), (45,6), (55,11), (65,8), (75,2); as printed, the
polygon comes down to the axis at about $x=20$ on the left and at $x=80$ on the right (a correct drawing would use 25
and 85). No stem text; parts: (ক) class midvalue of the first class and frequency of the last class (খ) express the
information of the figure as a table (গ) find the median of the distribution from that table.

### নমুনা প্রশ্ন — 6 questions, numbering restarts at ১ — PDF 349 (printed ৩৪৪)

Printed big heading «নমুনা প্রশ্ন» with sub-headings বহুনির্বাচনি প্রশ্ন (১–৪), সৃজনশীল প্রশ্ন (৫), সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).
Not in the answer key.

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | name of clustering near a middle value | 4 options | 349 |
| ২ | MCQ (multiple-statement) | what is needed to draw a histogram | 3 statements, 4 options | 349 |
| ৩ | MCQ (shared stem with ৪) | mean of 10 daily temperatures | 4 options | 349 |
| ৪ | MCQ (shared stem with ৩) | median of the same 10 temperatures | 4 options | 349 |
| ৫ | creative (ক-খ-গ) | weights of 60 students: median class, mode, polygon with description | 3 | 349 |
| ৬ | short answer | range → minimum; upper limit from midvalue; mode from given values | 3 (ক, খ, গ) | 349 |

Details:
- ১: ordered raw data cluster near a middle value; this tendency is called — ক) প্রচুরক খ) কেন্দ্রীয় প্রবণতা গ) গড় ঘ) মধ্যক
- ২: to draw a histogram one needs — $(i)$ $x$ অক্ষ বরাবর অবিচ্ছিন্ন শ্রেণিব্যাপ্তি $(ii)$ $y$ অক্ষ বরাবর গণসংখ্যা $(iii)$ শ্রেণির
  মধ্যমান; options ক) $i$ ও $ii$ খ) $i$ ও $iii$ গ) $ii$ ও $iii$ ঘ) $i$, $ii$ ও $iii$
- Shared stem for ৩ and ৪: winter temperatures (°C) of 10 days in a region of Bangladesh:
  $10^\circ, 9^\circ, 8^\circ, 6^\circ, 11^\circ, 12^\circ, 7^\circ, 13^\circ, 14^\circ, 5^\circ$.
- ৩: mean temperature — ক) $8^\circ$ খ) $8.5^\circ$ গ) $9.5^\circ$ ঘ) $9^\circ$
- ৪: median — ক) $9.5^\circ$ খ) $9^\circ$ গ) $8.5^\circ$ ঘ) $8^\circ$
- ৫: weights (kg) of 60 students — 45–49: 4, 50–54: 8, 55–59: 10, 60–64: 20, 65–69: 12, 70–74: 6.
  (ক) find the median class (খ) find the mode (গ) draw the frequency polygon with description.
- ৬: (ক) range 42 and highest value 79 ⇒ find the lowest value (খ) lower limit $a$ and class midvalue $c$ ⇒ find the
  upper limit (গ) for the mode, $L=40$, $f_1=3$, $f_2=5$, $h=8$ ⇒ find the mode.

---

## Notes for writers (misprints, conventions, ambiguities)

1. **পরিসর convention**: the textbook uses পরিসর = (সর্বোচ্চ − সর্বনিম্ন) + 1 (উদাহরণ ১, ২). Use it everywhere, including
   নমুনা প্রশ্ন ৬ (ক) (answer 38, not 37).
2. **Number of classes**: range ÷ class interval, rounded UP when not whole (উদাহরণ ২).
3. **Median/mode formulas use the PRINTED lower limit** of the class even for inclusive classes (উদাহরণ ১২: $L=48$,
   $h=6$; ১৩: $L=61$, $h=10$; ১৪, ১৫: $L=41$). Follow the textbook so that answers agree; a one-line remark that a
   stricter treatment would use the true boundary is optional.
4. **Misprint, উদাহরণ ৭ (PDF 339)**: $f_ix_i$ for class 75–84 is printed 1275; $79.5\times16=1272$. The printed total
   6190 and the mean 61.9 are correct (they correspond to 1272).
5. **উদাহরণ ৮ (PDF 340)**: the final formula line prints the upper index of the sum as $n$ (should be $k$);
   $-37\times4/188=-0.787$, mean 19.21 correct.
6. **উদাহরণ ৫ (PDF 336)**: text says "$x$-axis: one square = one unit" but the figure uses 10 per square.
7. **উদাহরণ ৪/৫ and exercise ৮ figures**: the printed polygons do not always touch the axis exactly at the midpoints of
   the neighbouring empty classes; in our own figures use the correct points (previous/next class midvalue).
8. **উদাহরণ ১৩ (গ)**: for the ogive the book loosely rewrites 31–40 … as continuous classes 30–40, 40–50, … (not
   30.5–40.5); the ogive is plotted at upper limits 40, 50, …, 100 starting from (30, 0).
9. **উদাহরণ ৬**: the printed ogive starts from the origin (0,0).
10. **অনুশীলনী ১৭ প্রশ্ন ২ ambiguity**: classes $6^\circ-8^\circ$, $8^\circ-10^\circ$, $10^\circ-12^\circ$ share end points, so they
    are continuous classes of width 2 ⇒ statement $i$ ("শ্রেণিব্যাপ্তি 3") is false ⇒ answer (গ). (Reading 6–8 as the three
    values 6, 7, 8 would make $i$ true, but then 8 would belong to two classes.) No key entry; the writer should state
    the reasoning.
11. **অনুশীলনী ১৭ প্রশ্ন ৭ (খ)/(গ)** depend on the chosen class interval; recommended: width 10, classes 31–40 … 91–100,
    frequencies 3, 5, 7, 13, 10, 7, 5, mean 68.1 by the short method ($a=65.5$). Say explicitly that another valid
    choice of classes gives a slightly different mean.
12. Seven of the nine কাজ boxes ask for the student's own class data (no fixed answer): give the method and a small
    illustrative data set. The কাজ on PDF 337 (heights of 100 college students) has data and must be fully solved
    with a figure.
13. Symbols: the theory writes the median-class frequency as $f_m$, exercise ৪ writes it $F_m$.
