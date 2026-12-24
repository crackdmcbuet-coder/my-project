# অধ্যায় ৭ «অসীম ধারা (Infinite Series)» — outline

PDF pages 141-150 (printed pages 136-145). Chapter 8 starts on PDF 151.
The chapter has no numbered sub-sections, no theorems, no constructions and **no figures**. Headings are un-numbered.

## (a) THEORY

### PDF 141 (printed 136)
- Chapter title, intro paragraph (অনুক্রম ও সসীম ধারা were treated in general math; putting + signs before the terms of a
  sequence gives a series).
- Learning goals (5 bullets): অনুক্রমের ধারণা ব্যাখ্যা; অসীম ধারা চিহ্নিত করা; অসীম গুণোত্তর ধারার সমষ্টি থাকার শর্ত ব্যাখ্যা;
  অসীম গুণোত্তর ধারার সমষ্টি নির্ণয়; আবৃত্ত দশমিক সংখ্যাকে অনন্ত গুণোত্তর ধারায় প্রকাশ ও সাধারণ ভগ্নাংশে রূপান্তর।
- Heading **অনুক্রম**:
  - relation $n \mapsto n^2$ from $N=\{1,2,3,4,\ldots\}$ to $\{1,4,9,16,\ldots\}$, shown as a two-row arrow table
    ($1,2,3,4,\cdots,n,\cdots$ ↓ $1,4,9,16,\cdots,n^2,\cdots$).
  - Definition of অনুক্রম (Sequence): quantities arranged one after another by a definite rule so that how each is
    related to the previous and the next one is known.
  - The relation is a function, written $f(n)=n^2$; সাধারণ পদ $n^2$; number of terms of any sequence is infinite.
  - Notation: $\{n^2\},\ n=1,2,3,4,\ldots$ or $\{n^2\}_{n=1}^{+\infty}$ or simply $\{n^2\}$.
  - প্রথম পদ, দ্বিতীয় পদ, তৃতীয় পদ …; for $1,4,9,16,\ldots$ first term $=1$, second term $=4$.
  - "four more examples of sequences" announced (listed on the next page).

### PDF 142 (printed 137)
- The four example sequences:
  ক) $\frac12,\frac1{2^2},\frac1{2^3},\frac1{2^4},\ldots,\frac1{2^n},\ldots$
  খ) $3,1,-1,-3,\ldots,(5-2n),\ldots$
  গ) $1,\frac23,\frac35,\frac47,\ldots,\frac{n}{2n-1},\ldots$
  ঘ) $\frac12,\frac15,\frac1{10},\frac1{17},\ldots,\frac{1}{n^2+1},\ldots$
- **কাজ box (PDF 142)** — three parts:
  - ক) find the general term of: (১) $\frac12,-\frac23,\frac34,-\frac45,\ldots$ (২) $\frac12,\frac34,\frac56,\frac78,\ldots$
    (৩) $\frac12,\frac12,\frac{3}{2^3},\frac{4}{2^4},\ldots$ (৪) $1,\sqrt2,\sqrt3,2,\ldots$
  - খ) write the sequences from the general terms: (১) $1+(-1)^n$ (২) $1-(-1)^n$ (৩) $1+\left(-\frac12\right)^n$
    (৪) $\dfrac{n^2}{\sqrt[n]{\pi}}$ (৫) $\dfrac{\ln n}{n}$ (৬) $\cos\left(\dfrac{n\pi}{2}\right)$
  - গ) each student writes a general term of their own and then the sequence (open-ended).
- Heading **ধারা**:
  - Definition: joining the terms of a sequence with + signs gives a ধারা (series); examples $1+4+9+16+\ldots$ and
    $\frac12+\frac14+\frac18+\frac1{16}+\ldots$
  - গুণোত্তর ধারা: ratio of two consecutive terms equal; সমান্তর ধারা: difference of two consecutive terms equal.
  - Classification by number of terms: ক) সসীম বা সান্ত ধারা (Finite series) খ) অসীম বা অনন্ত ধারা (Infinite series).
- Heading **অসীম ধারা (Infinite Series)**: for a sequence of real numbers $u_1,u_2,u_3,\ldots,u_n,\ldots$ the expression
  $u_1+u_2+u_3+\ldots+u_n+\ldots$ is an infinite series of real numbers; its $n$-th term is $u_n$.
- Heading **অসীম ধারার আংশিক সমষ্টি (Partial Sum of Infinite Series)** — starts at the bottom of the page.

### PDF 143 (printed 138)
- Partial sums: $S_1=u_1$, $S_2=u_1+u_2$, $S_3=u_1+u_2+u_3$, …, $S_n=u_1+u_2+u_3+\ldots+u_n$; the $n$-th partial sum
  = sum of the first $n$ terms.
- **উদাহরণ ১** — partial sums of two infinite series:
  ক) $1+2+3+4+\ldots$ (AP, $a=1,d=1$): $S_n=\frac n2\{2a+(n-1)d\}=\frac{n(n+1)}{2}$; $S_{10}=55$, $S_{1000}=500500$,
  $S_{100000}=5000050000$; grows without bound → no sum.
  খ) $1-1+1-1+\ldots$: $S_1=1,S_2=0,S_3=1,S_4=0$; $S_n=1$ ($n$ odd), $0$ ($n$ even) → no definite sum.
- Heading **অসীম গুণোত্তর ধারার সমষ্টি (Sum of Infinite Geometric Series)** — starts at the bottom:
  $a+ar+ar^2+ar^3+\ldots$ has first term $a$ and common ratio $r$.

### PDF 144 (printed 139)
- $n$-th term $=ar^{n-1}$, $n\in N$.
- For $r\neq1$: $S_n=a+ar+\ldots+ar^{n-1}$; $S_n=a\cdot\dfrac{r^n-1}{r-1}$ when $r>1$ and $S_n=a\cdot\dfrac{1-r^n}{1-r}$ when $r<1$.
- "লক্ষ করি" — four cases:
  - ক) $|r|<1$ ($-1<r<1$): as $n\to\infty$, $|r^n|\to0$ — প্রান্তীয় মান (Limiting value) $0$; so
    $S_n=\frac{a(1-r^n)}{1-r}=\frac{a}{1-r}-\frac{ar^n}{1-r}\to\frac{a}{1-r}$; $S_\infty=\dfrac{a}{1-r}$.
  - খ) $|r|>1$ ($r>1$ or $r<-1$): $|r^n|$ grows without bound → no sum.
  - গ) $r=-1$: series $a-a+a-a+\ldots$, $(-1)^n=\pm1$, no limiting value → no sum.
  - ঘ) $r=1$: series $a+a+a+\ldots$, $S_n=na$ → no sum.
- **Boxed rule:** if $|r|<1$, i.e. $-1<r<1$, the infinite geometric series $a+ar+ar^2+\ldots$ has sum $S=\dfrac{a}{1-r}$;
  for every other value of $r$ the infinite series has no sum.
- **মন্তব্য:** the sum (if it exists) is written $S_\infty$ and called the অসীমতক সমষ্টি; $S_\infty=\dfrac{a}{1-r}$ when $|r|<1$.

### PDF 145 (printed 140)
- **কাজ box (PDF 145)**:
  - ক) given $a$ and $r$, write the series and find its অসীমতক সমষ্টি if it exists:
    (১) $a=4,\ r=\frac12$ (২) $a=2,\ r=-\frac13$ (৩) $a=\frac13,\ r=3$ (৪) $a=5,\ r=\frac{1}{10^2}$
    (৫) $a=1,\ r=-\frac27$ (৬) $a=81,\ r=-\frac13$
  - খ) each student writes one infinite geometric series (open-ended).
- **উদাহরণ ২** — sum to infinity of three geometric series (if it exists):
  ক) $\frac13+\frac1{3^2}+\frac1{3^3}+\frac1{3^4}+\ldots$ → $\frac12$
  খ) $1+0.1+0.01+0.001+\ldots$ → $\frac{10}{9}=1\frac19$
  গ) $1+\frac1{\sqrt2}+\frac12+\frac1{2\sqrt2}+\frac14+\ldots$ → $\frac{\sqrt2}{\sqrt2-1}=3.414$ (আসন্ন)
- Heading **পৌনঃপুনিক দশমিকের সাধারণ ভগ্নাংশে রূপান্তর**.
- **উদাহরণ ৩** (statement here, solution on PDF 146) — convert recurring decimals to fractions:
  ক) $0.\dot5$ খ) $0.\dot1\dot2$ গ) $1.\dot23\dot1$

### PDF 146 (printed 141)
- Solution of উদাহরণ ৩: ক) $0.5+0.05+0.005+\ldots$, $a=0.5,r=0.1$ → $\frac59$; খ) $0.12+0.0012+0.000012+\ldots$,
  $a=0.12,r=0.01$ → $\frac{4}{33}$; গ) $1+(0.231+0.000231+\ldots)$, $a=0.231,r=0.001$ → $1+\frac{231}{999}=\frac{410}{333}$.
- **উদাহরণ ৪** — $\dfrac{1}{2x+1}+\dfrac{1}{(2x+1)^2}+\dfrac{1}{(2x+1)^3}+\ldots$ is an infinite geometric series
  (a creative-style example with ক/খ/গ):
  ক) $x=1$: common ratio → $\frac13$ (solved on this page).
  খ) $x=\frac32$: fifth term and sum of the first $10$ terms.
  গ) condition on $x$ for the sum to infinity to exist, and that sum.

### PDF 147 (printed 142)
- উদাহরণ ৪ খ): series $\frac14+\frac1{4^2}+\frac1{4^3}+\ldots$, $a=\frac14,r=\frac14$; fifth term $ar^{5-1}=\frac1{4^5}$;
  $S_{10}=\frac{a(1-r^n)}{1-r}=\frac13\left(1-\frac1{4^{10}}\right)$.
- উদাহরণ ৪ গ): $a=\frac{1}{2x+1}$, $r=\frac{1}{2x+1}$; condition $\left|\frac{1}{2x+1}\right|<1$; case analysis on the sign of $2x+1$
  (multiplying an inequality by a positive number keeps its sign, by a negative number reverses it):
  $2x+1>0\Rightarrow x>0$; $2x+1<0\Rightarrow$ continues on next page.

### PDF 148 (printed 143) — top part
- উদাহরণ ৪ গ) finished: $2x+1<0\Rightarrow x<-1$; condition $x<-1$ অথবা $x>0$;
  $S_\infty=\dfrac{a}{1-r}=\dfrac{\frac{1}{2x+1}}{1-\frac{1}{2x+1}}=\dfrac{1}{2x}$.
- Then the heading **অনুশীলনী ৭**.

## (b) EXERCISES

No answers are printed anywhere for either exercise (see answers.md).

### অনুশীলনী ৭ — PDF 148-149 (printed 143-144), 11 questions

| no. | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | 12th term of $1,3,5,7,\ldots$; options ক) $12$ খ) $13$ গ) $23$ ঘ) $25$ | 4 options | 148 |
| ২ | MCQ | $n$-th term $\frac{1}{n(n+1)}$, third term; options ক) $\frac13$ খ) $\frac16$ গ) $\frac1{12}$ ঘ) $\frac1{20}$ | 4 options | 148 |
| ৩ | MCQ (multiple-statement) | $u_n=1-(-1)^n$: $(i)$ 10th term $0$, $(ii)$ 15th term $2$, $(iii)$ sum of first 12 terms $12$; options ক) $i,ii$ খ) $i,iii$ গ) $ii,iii$ ঘ) $i,ii,iii$ | 3 statements, 4 options | 148 |
| ৪ | short | 10th, 15th and $r$-th term of given sequences: ক) $2,4,6,8,10,12,\ldots$ খ) $n$-th term $=\frac{1}{n(n+1)},\ n\in N$ গ) $0,1,0,1,0,1,\ldots$ ঘ) $5,\frac53,\frac59,\frac5{27},\frac5{81},\ldots$ ঙ) $n$-th term $=\frac{1-(-1)^{3n}}{2}$ | 5 (ক-ঙ), 3 results each | 148 |
| ৫ | short | $u_n=\frac1n$: ক) $n$ when $u_n<10^{-5}$ খ) $n$ when $u_n>10^{-5}$ গ) limiting value of $u_n$ for large $n$ | 3 (ক-গ) | 149 |
| ৬ | short | sum to infinity of geometric series if it exists: ক) $1+\frac12+\frac14+\frac18+\ldots$ খ) $8+2+\frac12+\frac18+\frac1{32}+\ldots$ গ) $1+2+4+8+16+\ldots$ ঘ) $\frac12+\left(-\frac14\right)+\frac18+\left(-\frac1{16}\right)+\ldots$ | 4 (ক-ঘ) | 149 |
| ৭ | short | sum of first $n$ terms: ক) $7+77+777+\ldots$ খ) $5+55+555+\ldots$ | 2 (ক-খ) | 149 |
| ৮ | short | condition on $x$ and sum to infinity of $\frac{1}{x+1}+\frac{1}{(x+1)^2}+\frac{1}{(x+1)^3}+\ldots$ | 1 (two results) | 149 |
| ৯ | short | recurring decimals to rational fractions: ক) $0.\dot2\dot7$ খ) $0.0\dot12\dot3$ গ) $3.0\dot40\dot3$ | 3 (ক-গ) | 149 |
| ১০ | creative (ক-খ-গ) | three consecutive GP terms, sum $24\frac45$, product $64$: ক) form two equations খ) first term and common ratio গ) sum to infinity when $r=\frac15$ | 3 (ক-গ) | 149 |
| ১১ | word problem (ক-খ-গ) | four dogs at corners of a 1 km square chase the dog on the right, half the distance each time: ক) final position and distance run by each খ) same when each runs $\frac1k$ of the distance before turning গ) same questions for an equilateral triangle | 3 (ক-গ) | 149 |

Notes on reading:
- Q৯ dot positions (checked at 500 dpi): ক) dots on $2$ and $7$; খ) $0.0\dot12\dot3$ — dots on $1$ and $3$ (the first $0$ after
  the point does not repeat); গ) $3.0\dot40\dot3$ — dots on $4$ and the final $3$ (the first $0$ after the point does not repeat).
- Q১০: the mixed number is $24\frac45=\frac{124}{5}$.
- Q১১ has no figure in the textbook; the solution needs the writer's own figures (nested squares / nested triangles).
  "এক কিলোমিটার বাহুবিশিষ্ট" — side $=1$ km. In গ) the triangle's side is not restated; take it as $1$ km as well and say so.

### নমুনা প্রশ্ন — PDF 150 (printed 145), 6 questions (numbering restarts at ১)

The page has three sub-headings: **বহুনির্বাচনি প্রশ্ন** (১-৪), **সৃজনশীল প্রশ্ন** (৫), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (৬).

| no. | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | $n$-th term $\frac{1-(-1)^n}{2}$, 20th term; options ক) $0$ খ) $1$ গ) $-1$ ঘ) $2$ | 4 options | 150 |
| ২ | MCQ (multiple-statement) | $u_n=\frac1n$ and $u_n<10^{-4}$, value of $n$: $(i)\ n<10^3$ $(ii)\ n<10^4$ $(iii)\ n>10^4$; options ক) $iii$ খ) $i,iii$ গ) $ii,iii$ ঘ) $i,ii,iii$ | 3 statements, 4 options | 150 |
| — | shared stem for ৩ and ৪ | "পার্শ্বের ধারাটি লক্ষ করো এবং ৩ ও ৪ নম্বর প্রশ্নের উত্তর দাও।" $4+\frac43+\frac49+\ldots$ | — | 150 |
| ৩ | MCQ | 10th term of that series; options ক) $\frac4{3^{10}}$ খ) $\frac4{3^9}$ গ) $\frac4{3^{11}}$ ঘ) $\frac4{3^{12}}$ | 4 options | 150 |
| ৪ | MCQ | sum to infinity of that series; options ক) $3$ খ) $\frac{28}{5}$ গ) $6$ ঘ) $\frac{59}{10}$ | 4 options | 150 |
| ৫ | creative (ক-খ-গ) | $a+ab+ab^2+\ldots$ is a geometric series: ক) seventh term খ) sum to infinity (if any) when $a=1,\ b=\frac12$ গ) replace $a$ by $3$, $ab$ by $33$, $ab^2$ by $333$ and find the sum of the first $n$ terms | 3 (ক-গ) | 150 |
| ৬ | short | ক) 15th term of $\frac12,1,\frac32,2,\frac52,\ldots$ খ) sum to infinity of $\frac15-\frac2{5^2}+\frac4{5^3}-\frac8{5^4}+\ldots$ গ) $2.\dot30\dot5$ as a rational fraction ঘ) common ratio of an infinite GP with first term $\frac12$ and sum to infinity $\frac13$ | 4 (ক-ঘ) | 150 |

Notes on reading:
- নমুনা ৬(ক): the textbook calls the comma-separated list "ধারাটির" although it is printed as a sequence; it is arithmetic
  with common difference $\frac12$.
- নমুনা ৬(গ): dots on $3$ and $5$ → $2.305305305\ldots$ (checked at 500 dpi).
- নমুনা ৬(ঘ) is typeset "(ঘ)" in a different font from the others; content is clear.

## (c) Naming used in the plan

- The first exercise is printed as **অনুশীলনী ৭** → plan name `অনুশীলনী ৭`.
- The second block is printed only as **নমুনা প্রশ্ন** (its own big heading on PDF 150, question numbers restart at ১, so
  it cannot be merged into অনুশীলনী ৭). In the plan it is named `অনুশীলনী ৭ — নমুনা প্রশ্ন` so that the heading
  `## অনুশীলনী ৭ — নমুনা প্রশ্ন` starts with "অনুশীলনী" and the build styles and indexes it as an exercise
  (render.mjs treats any `##` title beginning with অনুশীলনী as an exercise). Inside that section keep the textbook's
  three sub-headings (`###` বহুনির্বাচনি প্রশ্ন / সৃজনশীল প্রশ্ন / সংক্ষিপ্ত-উত্তর প্রশ্ন) and the shared stem before ৩-৪.

## (d) Planned parts

1. theory `৭.১ অনুক্রম, ধারা ও অসীম ধারার আংশিক সমষ্টি` — PDF 141-143 (up to the end of উদাহরণ ১).
2. theory `৭.২ অসীম গুণোত্তর ধারার সমষ্টি` — PDF 143-145 (from the heading at the bottom of 143 to the end of উদাহরণ ২).
3. theory `৭.৩ পৌনঃপুনিক দশমিকের ভগ্নাংশে রূপান্তর ও চলকযুক্ত গুণোত্তর ধারা` — PDF 145-148 (উদাহরণ ৩, উদাহরণ ৪).
4. exercise `অনুশীলনী ৭` questions 1-7 — PDF 148-149.
5. exercise `অনুশীলনী ৭` questions 8-11 — PDF 149.
6. exercise `অনুশীলনী ৭ — নমুনা প্রশ্ন` questions 1-6 — PDF 150.
