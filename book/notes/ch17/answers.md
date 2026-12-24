# অধ্যায় ১৭ «পরিসংখ্যান» — উত্তরমালা (answer key) transcription

Source: PDF page 359 (printed ৩৫৪), bottom of the page, heading «অনুশীলনী ১৭». Zoomed at 200 dpi; everything legible,
no [?] marks needed. PDF 360 starts «স্মরণীয় কয়েকজন গণিতবিদ», so the key ends on PDF 359.

## অনুশীলনী ১৭ — what the key actually prints

| প্রশ্ন | উত্তরমালায় যা আছে |
|---|---|
| ৫ | নিজে কর |
| ৬ | $60$ কেজি |

That is the COMPLETE key for this chapter (two entries).

### Questions with NO entry in the key

- অনুশীলনী ১৭: **১, ২, ৩, ৪** (MCQ), **৭** (ক, খ, গ), **৮** (ক, খ, গ) — no entry. ৫ has only "নিজে কর" (no real answer).
- **নমুনা প্রশ্ন** (PDF 349): ALL of ১–৬ — the key has no «নমুনা প্রশ্ন» block at all.

## Reference answers computed by the mapper (NOT from the key — writers must re-derive and verify)

Script: /tmp/claude-0/s/518729737290/scratchpad/work/ch17/verify.py

### অনুশীলনী ১৭

| প্রশ্ন | computed answer | note |
|---|---|---|
| ১ | (ঘ) শ্রেণির গণসংখ্যা | |
| ২ | (গ) $ii$ ও $iii$ | classes are printed $6^\circ-8^\circ,\ 8^\circ-10^\circ,\ 10^\circ-12^\circ$ (shared limits ⇒ continuous classes, width $8-6=2$, so statement $i$ "শ্রেণিব্যাপ্তি $3$" is false); $n=18$, $n/2=9$, cumulative $5, 14, 18$ ⇒ median class $8^\circ-10^\circ$ (true); temperature is a continuous variable (true). See the ambiguity note in outline.md. |
| ৩ | (ঘ) $i$, $ii$ ও $iii$ | mode is a measure of central tendency, the most frequent value, and need not be unique |
| ৪ | (ক) $L+\left(\dfrac n2-F_c\right)\times\dfrac{h}{F_m}$ | |
| ৫ | drawing (key: নিজে কর) | same table as উদাহরণ ৫: midpoints $35.5, 45.5, \ldots, 95.5$; cumulative frequencies $6, 14, 24, 36, 41, 48, 50$ |
| ৬ | $60$ কেজি — matches the key | $n=50$ (even); cumulative $2, 8, 16, 32, 44, 50$; $25$th and $26$th terms are both $60$ |
| ৭ (ক) | descriptive | raw/unorganised (অবিন্যস্ত) data, discrete variable; class frequency = number of data values falling in that class |
| ৭ (খ) | depends on the class width chosen | $50$ values, min $32$, max $98$, range $=(98-32)+1=67$. With width $10$: $67/10=6.7\Rightarrow 7$ classes. Classes $31-40, 41-50, \ldots, 91-100$ give frequencies $3, 5, 7, 13, 10, 7, 5$ (total $50$). (Starting at the minimum, $32-41,\ldots,92-101$: $4, 4, 7, 13, 10, 7, 5$.) |
| ৭ (গ) | $68.1$ for classes $31-40,\ldots,91-100$ | $a=65.5$, $h=10$, $\sum f_iu_i=13$, $\bar x=65.5+\dfrac{13}{50}\times10=68.1$. (Classes $32-41,\ldots$ give $68.9$; the exact mean of the raw data is $3391/50=67.82$.) |
| ৮ (ক) | first class midvalue $35$; last class frequency $2$ | bars read from the figure: $30-40:3,\ 40-50:6,\ 50-60:11,\ 60-70:8,\ 70-80:2$ |
| ৮ (খ) | table: $30-40:3,\ 40-50:6,\ 50-60:11,\ 60-70:8,\ 70-80:2$, $n=30$ | |
| ৮ (গ) | $55.45$ (প্রায়) | $n/2=15$, cumulative $3, 9, 20, 28, 30$ ⇒ median class $50-60$; $50+(15-9)\times\dfrac{10}{11}=\dfrac{610}{11}\approx55.45$ |

### নমুনা প্রশ্ন

| প্রশ্ন | computed answer | note |
|---|---|---|
| ১ | (খ) কেন্দ্রীয় প্রবণতা | |
| ২ | (ক) $i$ ও $ii$ | a histogram needs continuous class intervals on the $x$-axis and frequencies on the $y$-axis; midvalues are needed for the polygon, not the histogram |
| ৩ | (গ) $9.5^\circ$ | sum $=95$, $95/10=9.5$ |
| ৪ | (ক) $9.5^\circ$ | sorted $5,6,7,8,9,10,11,12,13,14$; $(9+10)/2=9.5$ |
| ৫ (ক) | $60-64$ | $n=60$, $n/2=30$; cumulative $4, 12, 22, 42, 54, 60$ |
| ৫ (খ) | $62.78$ (প্রায়) with the textbook convention $L=60$ | $f_1=20-10=10$, $f_2=20-12=8$, $h=5$: $60+\dfrac{10}{18}\times5\approx62.78$. (With the true lower boundary $59.5$ it would be $62.28$; the textbook's own examples ১৩–১৫ use the printed lower limit, so $62.78$ is the house answer.) |
| ৫ (গ) | drawing | midvalues $47, 52, 57, 62, 67, 72$; end points on the axis at $42$ and $77$ |
| ৬ (ক) | $38$ | textbook definition: পরিসর $=$ (সর্বোচ্চ $-$ সর্বনিম্ন) $+1$ ⇒ $42=(79-x)+1$ ⇒ $x=38$ |
| ৬ (খ) | $2c-a$ | $c=\dfrac{a+b}{2}$ |
| ৬ (গ) | $43$ | $40+\dfrac{3}{3+5}\times8=43$ |
