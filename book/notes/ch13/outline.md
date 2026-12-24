# অধ্যায় ১৩ «সসীম ধারা (Finite Series)» — outline

PDF pages 254–270 (printed ২৪৯–২৬৫; printed = PDF − 5). PDF 271 is the first page of chapter 14.
Reading order: intro + অনুক্রম + ধারা (254–255) → সমান্তর ধারা (255–260) → অনুশীলনী ১৩.১ (260–261) → ধারার বিভিন্ন সূত্র
(262–264) → গুণোত্তর ধারা (264–268) → অনুশীলনী ১৩.২ (269) → নমুনা প্রশ্ন (270).
The chapter has NO figures, NO theorems (উপপাদ্য), NO constructions (সম্পাদ্য), NO corollaries. Examples are numbered
উদাহরণ ১–১২ continuously. There are 5 "কাজ" boxes.
Answer key: PDF 358 only (see answers.md).

## (a) THEORY

### Chapter opening — PDF 254
- Intro paragraph: "ক্রম" in daily life (shop shelves, events, small→big …) → sequences and series.
- Learning goals (6 bullets): describe অনুক্রম & ধারা and their difference; explain সমান্তর ধারা; build & use formulas for the
  n-th term and sum of n terms of a সমান্তর ধারা; sum of squares and cubes of natural numbers; apply the various formulas;
  build & use formulas for the n-th term and sum of n terms of a গুণোত্তর ধারা.

### অনুক্রম (Sequence) — PDF 254–255
- p.254: the mapping $1\to 2,\ 2\to 4,\ 3\to 6,\ 4\to 8,\ldots,\ n\to 2n$ (two rows with arrows); natural numbers
  $\{1,2,3,\ldots\}$ → even numbers $\{2,4,6,\ldots\}$; definition: quantities arranged by a definite rule so that each
  term's relation to the previous and next term is known = অনুক্রম (Sequence).
- p.255: the relation is a function, $f(n)=2n$; সাধারণ পদ (general term) $2n$; infinitely many terms; notation
  $\{2n\},\ n=1,2,3,\ldots$ or $\{2n\}_{n=1}^{+\infty}$ or $\{2n\}$.
- p.255: প্রথম পদ, দ্বিতীয় পদ, তৃতীয় পদ …; e.g. $1,3,5,7,\ldots$ has first term $1$, second term $3$.
- p.255: four example sequences: $1,2,3,\ldots,n,\ldots$; $1,3,5,\ldots,2n-1,\ldots$; $1,4,9,\ldots,n^2,\ldots$;
  $\dfrac12,\dfrac23,\dfrac34,\ldots,\dfrac{n}{n+1},\ldots$
- p.255: মন্তব্য: a sequence can also be finite, e.g. $1,\dfrac12,\dfrac13,\ldots,\dfrac1n$.
- **কাজ (p.255, printed ২৫০):** ক) write the sequences whose general terms are (১) $\dfrac1n$ (২) $\dfrac{n-1}{n+1}$
  (৩) $\dfrac{1}{2^n}$ (৪) $\dfrac{1}{2^{n-1}}$ (৫) $(-1)^{n+1}\dfrac{n}{n+1}$ (৬) $(-1)^{n-1}\dfrac{n}{2n+1}$;
  খ) each student writes a general term of their own and the sequence (open-ended — give one or two model answers).

### ধারা (Series) — PDF 255
- Definition: joining the terms of a sequence with $+$ signs gives a ধারা (Series). $1+3+5+7+\cdots$ (successive
  difference equal) and $2+4+8+16+\cdots$ (successive ratio equal). The character of a series depends on the relation
  between two successive terms. Two important series: সমান্তর ধারা and গুণোত্তর ধারা.

### সমান্তর ধারা (Arithmetic Series) — PDF 255–256
- p.255: definition — the difference of any two adjacent terms is always the same.
- **উদাহরণ ১ (p.255–256):** shows $1+3+5+7+9+11$ is arithmetic (all successive differences $=2$).
- p.256: সাধারণ অন্তর (common difference) = (any term) − (previous term); here $2$. Number of terms fixed → সসীম বা সান্ত ধারা
  (Finite Series); not fixed → অসীম বা অনন্ত ধারা (Infinite Series), e.g. $1+4+7+10+\cdots$. Notation: first term $a$,
  common difference $d$; the series is $a+(a+d)+(a+2d)+\cdots$.

### সমান্তর ধারার সাধারণ পদ নির্ণয় — PDF 256–257
- p.256: 1st term $=a+(1-1)d$, 2nd $=a+(2-1)d$, 3rd $=a+(3-1)d$, 4th $=a+(4-1)d$, … ⇒ **$n$ তম পদ $=a+(n-1)d$** (the
  সাধারণ পদ). Putting $n=1,2,3,\ldots$ gives every term. Illustration: $a=3,\ d=2$ ⇒ $n$-th term $=3+(n-1)\times 2=2n+1$.
- **কাজ (p.256, printed ২৫১):** $a=5,\ d=7$: find the first six terms, the 22nd term, the $r$-th term and the $(2p+1)$-th
  term. [5, 12, 19, 26, 33, 40; 152; $7r-2$; $14p+5$]
- **উদাহরণ ২ (p.256–257):** which term of $5+8+11+14+\cdots$ is $383$ → $n=127$.

### সমান্তর ধারার $n$ সংখ্যক পদের সমষ্টি — PDF 257
- First term $a$, last term $p$, common difference $d$, number of terms $n$, sum $S_n$. Write the series forwards (1) and
  backwards (2), add: $2S_n=n(a+p)$ ⇒ **$S_n=\dfrac n2(a+p)$ … (3)**. Substituting $p=a+(n-1)d$:
  **$S_n=\dfrac n2\{2a+(n-1)d\}$ … (4)**.
- When to use which: (3) when $a$, $p$, $n$ are known; (4) when $a$, $d$, $n$ are known.

### প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার সমষ্টি নির্ণয় — PDF 258
- Same forwards/backwards trick on $1+2+3+\cdots+n$: $2S_n=n(n+1)$ ⇒ **$S_n=\dfrac{n(n+1)}{2}$ … (3)**.
- **উদাহরণ ৩ (p.258):** sum of the first $50$ natural numbers → $1275$.
- **উদাহরণ ৪ (p.258–259):** $1+2+3+\cdots+99$ → find $n=99$ from the $n$-th term, then $S_{99}=4950$ by formula (4);
  বিকল্প পদ্ধতি (p.259) with $S_n=\dfrac n2(a+p)$.
- **উদাহরণ ৫ (p.259):** sum of the first $30$ terms of $7+12+17+\cdots$ → $2385$.
- **উদাহরণ ৬ (p.259–260), creative-type ক/খ/গ:** Rashid saves $1200$ টাকা in the first month and $100$ টাকা more each
  following month. ক) express as a series up to $n$ terms [$1200+1300+1400+\cdots+(1100+100n)$]; খ) saving in the 18th
  month [$2900$ টাকা] and total of the first 18 months [$36900$ টাকা]; গ) in how many years the total is $106200$ টাকা
  [$n^2+23n-2124=0$ ⇒ $n=36$ months $=3$ years; $n=-59$ rejected].
  MISPRINT p.259: the series is printed with last term $(1100-100n)$; the line above it correctly has $1100+100n$.

### ধারার বিভিন্ন সূত্র — PDF 262–264
- **প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার বর্গের সমষ্টি (p.262):** $S_n=1^2+2^2+\cdots+n^2$. Uses the identity
  $r^3-(r-1)^3=3r^2-3r+1$ with $r=1,2,\ldots,n$, adds (telescoping): $n^3=3S_n-\dfrac{3n(n+1)}{2}+n$ ⇒
  **$S_n=\dfrac{n(n+1)(2n+1)}{6}$** (every algebra step of the simplification is printed).
- **প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার ঘনের সমষ্টি (p.263):** $S_n=1^3+2^3+\cdots+n^3$. Uses
  $(r+1)^2-(r-1)^2=4r$, multiplied by $r^2$: $(r+1)^2r^2-r^2(r-1)^2=4r^3$, with $r=1,\ldots,n$, adds (telescoping):
  $(n+1)^2n^2=4S_n$ ⇒ **$S_n=\left\{\dfrac{n(n+1)}{2}\right\}^2$**.
- **প্রয়োজনীয় সূত্র box (p.263):** ১. $1+2+\cdots+n=\dfrac{n(n+1)}{2}$; ২. $1^2+2^2+\cdots+n^2=\dfrac{n(n+1)(2n+1)}{6}$;
  ৩. $1^3+2^3+\cdots+n^3=\left\{\dfrac{n(n+1)}{2}\right\}^2$.
- **বিশেষ দ্রষ্টব্য (p.263):** $1^3+2^3+\cdots+n^3=(1+2+\cdots+n)^2$.
- **কাজ (p.264 top, printed ২৫৯):** ক) sum of the first $n$ even natural numbers [$n(n+1)$]; খ) sum of the squares of
  the first $n$ odd natural numbers [$\dfrac{n(2n-1)(2n+1)}{3}=\dfrac{n(4n^2-1)}{3}$].
- (No worked examples in this section.)

### গুণোত্তর ধারা (Geometric Series) — PDF 264
- Definition: the ratio of any term to its previous term is always the same; that quotient = সাধারণ অনুপাত (common ratio).
  Illustration $2+4+8+16+32$: ratios $\dfrac42=\dfrac84=\dfrac{16}{8}=\dfrac{32}{16}=2$ ⇒ common ratio $2$; number of terms
  fixed ⇒ গুণোত্তর সসীম ধারা. Bold remark: wide use in physical & life sciences, banks, insurance, technology. Number of
  terms not fixed ⇒ অনন্ত গুণোত্তর ধারা. Notation: first term $a$, common ratio $r$; series $a+ar+ar^2+ar^3+\cdots$.
- **কাজ (p.264 bottom, printed ২৫৯):** write the geometric series for ক) $a=4,\ r=10$; খ) $a=9,\ r=\dfrac13$;
  গ) $a=7,\ r=\dfrac1{10}$; ঘ) $a=3,\ r=1$; ঙ) $a=1,\ r=-\dfrac12$; চ) $a=3,\ r=-1$.

### গুণোত্তর ধারার সাধারণ পদ — PDF 265–266
- p.265: 1st $=ar^{1-1}$, 2nd $=ar^{2-1}$, 3rd $=ar^{3-1}$, 4th $=ar^{4-1}$ … ⇒ **$n$ তম পদ $=ar^{n-1}$** (সাধারণ পদ).
  MISPRINT p.265: the text says "put $r=1,2,3,\cdots$ successively in the $n$-th term" — it should be $n=1,2,3,\cdots$.
- **উদাহরণ ৭ (p.265):** 10th term of $2+4+8+16+\cdots$ → $1024$.
- **উদাহরণ ৮ (p.265):** general term of $128+64+32+\cdots$ → $\dfrac{1}{2^{n-8}}$.
- **উদাহরণ ৯ (p.265–266):** first and second terms $27$ and $9$; find the 5th term [$\dfrac13$] and 10th term [$\dfrac1{729}$].

### গুণোত্তর ধারার সমষ্টি নির্ণয় — PDF 266
- $S_n=a+ar+\cdots+ar^{n-1}$ (1); multiply by $r$ (2); subtract: $S_n(1-r)=a(1-r^n)$ ⇒
  **$S_n=\dfrac{a(1-r^n)}{1-r}$, যখন $r<1$**; and (2)−(1): **$S_n=\dfrac{a(r^n-1)}{r-1}$, যখন $r>1$**.
- **লক্ষণীয়:** if $r=1$ every term is $a$ (the book adds "and the series is arithmetic"), so $S_n=a+a+\cdots$ ($n$ terms) $=an$.
- **কাজ (p.266, printed ২৬১):** a man is hired from 1 April for one month to take a child to school; pay: 1 পয়সা on day 1,
  2 পয়সা on day 2, 4 পয়সা on day 3, doubling each day; how many টাকা after the month, weekly holidays included?
  [April = 30 days: $2^{30}-1=1073741823$ পয়সা $=10737418.23$ টাকা]
- **উদাহরণ ১০ (p.266–267):** sum of $12+24+48+\cdots+768$ → $n=7$, sum $1524$.
- **উদাহরণ ১১ (p.267):** sum of the first eight terms of $1+\dfrac12+\dfrac14+\dfrac18+\cdots$ → $\dfrac{255}{128}=1\dfrac{127}{128}$.
- **উদাহরণ ১২ (p.267–268), creative-type ক/খ/গ:** Palash Sarkar joins a job in January 2005 at a yearly salary of
  $120000$ টাকা, yearly increment $5000$ টাকা, $10\%$ of salary cut each year for ভবিষ্যতহবিল; at each year-end he deposits
  $12000$ টাকা in a bank at $12\%$ yearly compound profit; retires 31 December 2030.
  ক) which series does his basic salary follow? write it [arithmetic: $120000+125000+130000+\cdots$];
  খ) total salary received in service excluding the fund [26 years; $108000+112500+117000+\cdots$, $a=108000$, $d=4500$,
  $n=26$ ⇒ $4270500$ টাকা];
  গ) total with profit in that bank on 31 December 2031 [book: $12000\{1.12+(1.12)^2+\cdots+(1.12)^{26}\}
  =12000\times1.12\times\dfrac{(1.12)^{26}-1}{1.12-1}=12000\times1.12\times\dfrac{18.04}{0.12}=2020488$ টাকা (প্রায়)].
  Notes for the writer: $(1.12)^{26}=19.04007\ldots$; the unrounded product is $2020488.08$, whereas with the printed
  rounded value $18.04$ the product is exactly $2020480$ — the book's final figure comes from the unrounded power.
  The book counts the deposit period as "$(2031-2005)$ বা $26$ বছর".

## (b) EXERCISES

### অনুশীলনী ১৩.১ — PDF 260–261 (printed ২৫৫–২৫৬), 24 questions (all on arithmetic series)

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | number of terms of $13+20+27+34+\cdots+111$; options $10,13,15,20$ | 0 | 260 |
| ২ | MCQ (i/ii/iii) | $5+8+11+14+\cdots+62$: (i) finite (ii) geometric (iii) 19th term $59$ | 3 statements | 260 |
| ৩ | MCQ (shared stem for ৩–৪: $7+13+19+25+\cdots$) | 15th term; options $85,91,97,104$ | 0 | 260 |
| ৪ | MCQ (same stem) | sum of first 20 terms; options $141,1210,1280,2560$ | 0 | 260 |
| ৫ | short | common difference and 12th term of $2-5-12-19-\cdots$ | 0 | 260 |
| ৬ | short | which term of $8+11+14+17+\cdots$ is $392$ | 0 | 260 |
| ৭ | short | which term of $4+7+10+13+\cdots$ is $301$ | 0 | 260 |
| ৮ | short (literal) | $m$-th term $n$, $n$-th term $m$ ⇒ $(m+n)$-th term | 0 | 261 |
| ৯ | short | sum of $n$ terms of $1+3+5+7+\cdots$ | 0 | 261 |
| ১০ | short | sum of first 9 terms of $8+16+24+\cdots$ | 0 | 261 |
| ১১ | short | $5+11+17+23+\cdots+59=$ ? | 0 | 261 |
| ১২ | short | $29+25+21+\cdots-23=$ ? | 0 | 261 |
| ১৩ | short | 12th term $77$ ⇒ sum of first 23 terms | 0 | 261 |
| ১৪ | short | 16th term $-20$ ⇒ sum of first 31 terms | 0 | 261 |
| ১৫ | short | $9+7+5+\cdots$, sum of $n$ terms $=-144$, find $n$ | 0 | 261 |
| ১৬ | short | $2+4+6+8+\cdots$, sum of $n$ terms $=2550$, find $n$ | 0 | 261 |
| ১৭ | short | $S_n=n(n+1)$ ⇒ find the series | 0 | 261 |
| ১৮ | short | $S_n=n(n+1)$ ⇒ sum of 10 terms | 0 | 261 |
| ১৯ | short | $S_{12}=144$, $S_{20}=560$ ⇒ $S_6$ | 0 | 261 |
| ২০ | short (literal) | $S_m=n$, $S_n=m$ ⇒ $S_{m+n}$ | 0 | 261 |
| ২১ | proof | $p,q,r$-th terms $a,b,c$ ⇒ $a(q-r)+b(r-p)+c(p-q)=0$ | 0 | 261 |
| ২২ | proof | $1+3+5+7+\cdots+125=169+171+173+\cdots+209$ | 0 | 261 |
| ২৩ | word problem | loan $2500$ টাকা, instalments $1,3,5,\ldots$ টাকা; how many instalments | 0 | 261 |
| ২৪ | creative ক-খ-গ | arithmetic series, $l$-th term $l^2$, $k$-th term $k^2$: ক) two equations in $a,d$; খ) $(l+k)$-th term; গ) prove $S_{l+k}=\dfrac{l+k}{2}(l^2+k^2+l+k)$ | 3 | 261 |

Exact wording notes: ৮ "কোনো সমান্তর ধারার $m$ তম পদ $n$ এবং $n$ তম পদ $m$ হলে, ধারাটির $(m+n)$ তম পদ কত?";
১২ is printed "$29+25+21+\cdots-23=$ কত?" (last term $-23$); ২৩ "প্রত্যেক কিস্তি পূর্বের কিস্তি থেকে $2$ টাকা বেশি। যদি প্রথম কিস্তি
$1$ টাকা হয়"; ২৪ stem "কোন সমান্তর ধারার দুইটি নির্দিষ্ট পদ, $l$ তম পদ $l^2$ এবং $k$ তম পদ $k^2$।"

### অনুশীলনী ১৩.২ — PDF 269 (printed ২৬৪), 17 questions (geometric series + squares/cubes formulas)

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | $a,b,c,d$ four consecutive terms of an arithmetic series; options ক) $b=\dfrac{c+d}{2}$ খ) $a=\dfrac{b+c}{2}$ গ) $c=\dfrac{b+d}{2}$ ঘ) $d=\dfrac{a+c}{2}$ | 0 | 269 |
| ২ | short | 8th term of $64+32+16+8+\cdots$ | 0 | 269 |
| ৩ | short | sum of first fourteen terms of $3+9+27+\cdots$ | 0 | 269 |
| ৪ | short | which term of $128+64+32+\cdots$ is $\dfrac12$ | 0 | 269 |
| ৫ | short | geometric: 5th term $\dfrac{2\sqrt3}{9}$, 10th term $\dfrac{8\sqrt2}{81}$ ⇒ 3rd term | 0 | 269 |
| ৬ | short | which term of $\dfrac1{\sqrt2}-1+\sqrt2-\cdots$ is $8\sqrt2$ | 0 | 269 |
| ৭ | short | $5+x+y+135$ geometric ⇒ $x,y$ | 0 | 269 |
| ৮ | short | $3+x+y+z+243$ geometric ⇒ $x,y,z$ | 0 | 269 |
| ৯ | short | sum of first seven terms of $2-4+8-16+\cdots$ | 0 | 269 |
| ১০ | short | sum of $(2n+1)$ terms of $1-1+1-1+\cdots$ | 0 | 269 |
| ১১ | short | sum of first ten terms of $\log2+\log4+\log8+\cdots$ | 0 | 269 |
| ১২ | short | $2+4+8+16+\cdots$, sum of $n$ terms $=254$ ⇒ $n$ | 0 | 269 |
| ১৩ | short | sum of $(2n+2)$ terms of $2-2+2-2+\cdots$ | 0 | 269 |
| ১৪ | short | sum of cubes of first $n$ naturals $=441$ ⇒ $n$ and the sum of those numbers | 2 results | 269 |
| ১৫ | proof | $1^3+2^3+3^3+\cdots+10^3=(1+2+3+\cdots+10)^2$ | 0 | 269 |
| ১৬ | short | $\dfrac{1^3+2^3+3^3+\cdots+n^3}{1+2+3+\cdots+n}=210$ ⇒ $n$ | 0 | 269 |
| ১৭ | creative ক-খ-গ | SSC result spreads: $1$ person at $1{:}15$, $8$ at $1{:}20$, $27$ at $1{:}25$ …: ক) write the two patterns; খ) how many at exactly $2{:}10$ and total up to $2{:}10$; গ) at what time will $6175225$ people know | 3 | 269 |

Exact wording of ১৭: "দুপুর $1$টা $15$ মিনিটে $1$ জন এস.এস.সি পরীক্ষার ফলাফল জানতে পারল। $1$টা $20$ মিনিটে জানল $8$ জন, $1$টা $25$
মিনিটে জানল $27$ জন। এভাবে ফলাফল ছড়িয়ে পড়ল। ক) উদ্দীপকের আলোকে প্যাটার্ন দুইটি লিখ। খ) ঠিক $2$টা $10$ মিনিটে কত জন এবং $2$টা $10$
মিনিট পর্যন্ত মোট কত জন ফলাফল জানতে পারবে? গ) কয়টার সময় $6175225$ জন ফলাফল জানতে পারবে?"
(The "two patterns" are the time pattern $1{:}15,\ 1{:}20,\ 1{:}25,\ldots$ — arithmetic, difference 5 minutes — and the
people pattern $1,8,27,\ldots=1^3,2^3,3^3,\ldots$)

### নমুনা প্রশ্ন — PDF 270 (printed ২৬৫), 6 questions, numbering restarts at ১; NOT in the answer key

Printed under its own big heading «নমুনা প্রশ্ন» with three sub-headings: বহুনির্বাচনি প্রশ্ন (১–৪), সৃজনশীল প্রশ্ন (৫),
সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | general term of the sequence $5,8,11,\ldots,99$; options ক) $2n+1$ খ) $3n-1$ গ) $3n+1$ ঘ) $3n+2$ | 0 | 270 |
| ২ | MCQ (i/ii/iii) | $3+8+13+\cdots+73$: (i) finite (ii) arithmetic (iii) 11th term $53$; options ক) i ও ii খ) i ও iii গ) ii ও iii ঘ) i, ii ও iii | 3 statements | 270 |
| ৩ | MCQ (shared stem for ৩–৪: $\log2+\log4+\log8+\cdots$) | common difference; options ক) $2$ খ) $4$ গ) $\log2$ ঘ) $2\log2$ | 0 | 270 |
| ৪ | MCQ (same stem) | 7th term; options ক) $\log32$ খ) $\log64$ গ) $\log128$ ঘ) $\log256$ | 0 | 270 |
| ৫ | creative ক-খ-গ | a student saves $10$ টাকা in week 1 and $5$ টাকা more each following week: ক) sum of the first $20$ natural numbers; খ) express the savings as a series up to $n$ terms and find the total of the first $21$ weeks; গ) new series with first term = first week's saving and common ratio $10$; sum of its first $8$ terms by formula | 3 | 270 |
| ৬ | short, 4 independent parts | ক) general term of the sequence formed by the terms of $3+7+11+15+\cdots$; খ) which term of $256+128+64+\cdots$ is $\dfrac1{32}$; গ) by formula, sum of $8^2+9^2+10^2+\cdots+15^2$; ঘ) arithmetic series, 17th term $43$ ⇒ sum of first $33$ terms | 4 (ক–ঘ) | 270 |

## Notes / things to watch

1. Misprint, উদাহরণ ৬(ক), PDF 259: series printed as $1200+1300+1400+\cdots+(1100-100n)$; correct last term $1100+100n$.
2. Misprint, PDF 265: "…$n$ তম পদে পর্যায়ক্রমে $r=1,2,3,\cdots$ ইত্যাদি বসিয়ে" should read $n=1,2,3,\cdots$.
3. PDF 266: the two sum formulas are labelled "যখন $r<1$" and "যখন $r>1$". Both are algebraically valid for every
   $r\neq1$ (the labels are only a convenience so that numerator and denominator are positive); exercises ১৩.২ ৬, ৯, ১০, ১৩
   have negative $r$ and use the $r<1$ form. The লক্ষণীয় line says that for $r=1$ "the series is arithmetic" (it is the
   constant series, $d=0$) with $S_n=an$.
4. অনুশীলনী ১৩.২ ৮: $r^4=81$ gives $r=\pm3$; the key lists only $x=9,y=27,z=81$. The real second solution is
   $x=-9,\ y=27,\ z=-81$. (৭ has $r^3=27$, so only $r=3$.)
5. অনুশীলনী ১৩.২ ১১ and নমুনা প্রশ্ন ৩–৪: $\log2+\log4+\log8+\cdots$ is an ARITHMETIC series ($d=\log2$), although it sits in
   the geometric exercise.
6. অনুশীলনী ১৩.২ ১৭(গ): $6175225$ must be read as the cumulative total ($=2485^2$, $n=70$, time $=7{:}00$ সন্ধ্যা); it is
   not a perfect cube.
7. উদাহরণ ১২: figures in answers depend on reading "26 years" for both service (2005–2030 inclusive) and deposits; the
   printed intermediate value $18.04$ is rounded (see above).
8. No figures anywhere in the chapter; all infographics/animations are the writers' own additions (e.g. the
   forwards/backwards pairing for $S_n$, staircase/dot pictures for $1+2+\cdots+n$, doubling picture for a geometric series).
