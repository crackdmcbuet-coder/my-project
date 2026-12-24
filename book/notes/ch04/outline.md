# অধ্যায় ৪ «সূচক ও লগারিদম» (Exponents and Logarithms) — outline

PDF pages 80–97 (printed pages ৭৫–৯২; printed = PDF − 5). Answer key: PDF 354 only (see answers.md).
The chapter has NO theorems (উপপাদ্য), NO constructions (সম্পাদ্য) and NO geometric figures. It has সূত্র ১–১০,
সংজ্ঞা ১–২, অনুসিদ্ধান্ত ১, উদাহরণ ১–১৫, seven "কাজ" boxes (one of them an unboxed fill-in table), three exercises
and a closing "নমুনা প্রশ্ন" set.

## (a) THEORY

### PDF 80 (পৃ. ৭৫) — chapter opener
- Title: অধ্যায় ৪ · সূচক ও লগারিদম (Exponents and Logarithms).
- Intro: big/small numbers written compactly with exponents; scientific form; logarithm grows out of exponents; before
  calculators logs were the only way to do heavy computation.
- Learning goals (১০টি): মূলদ সূচক ব্যাখ্যা; ধনাত্মক পূর্ণ-সাংখ্যিক, শূন্য ও ঋণাত্মক পূর্ণ-সাংখ্যিক সূচক ব্যাখ্যা ও প্রয়োগ; সূচকের নিয়মাবলি
  বর্ণনা ও প্রয়োগ; $n$ তম মূল ও মূলদ ভগ্নাংশ সূচক, $n$ তম মূলকে সূচক আকারে প্রকাশ; লগারিদম ব্যাখ্যা; লগারিদমের সূত্রাবলি প্রমাণ ও প্রয়োগ;
  সাধারণ ও স্বাভাবিক লগারিদম ব্যাখ্যা; সংখ্যার বৈজ্ঞানিক রূপ; সাধারণ লগারিদমের পূর্ণক ও অংশক; ক্যালকুলেটরে সাধারণ ও স্বাভাবিক লগারিদম নির্ণয়।

### PDF 81 (পৃ. ৭৬) — সূচক (Exponents or Indices)
- Definition: সূচকীয় রাশি = সূচক ও ভিত্তি সংবলিত রাশি.
- **কাজ (বক্স)**: fill the table — columns "একই সংখ্যা বা রাশির ক্রমিক গুণ | সূচকীয় রাশি | ভিত্তি | ঘাত বা সূচক";
  rows: $2\times2\times2$ → $2^3$, $2$, $3$ (given); $3\times3\times3\times3$ → __, $3$, __; $a\times a\times a$ → $a^3$, __, __;
  $b\times b\times b\times b\times b$ → __, __, $5$.
- Definition of $a^n$: $a$ real, $n$ positive integer, $a\times a\times\cdots\times a$ ($n$ বার) $=a^n$; $n$ = সূচক বা ঘাত, $a$ = ভিত্তি.
- Remark: exponent may also be a negative integer or a positive/negative fraction; $a^n$ is defined for $a\in R$, $n\in Q$;
  irrational exponents exist but are outside the secondary syllabus.
- Heading **সূচকের সূত্রাবলি (Laws of Indices)**; assume $a\in R$, $m,n\in N$.
  - **সূত্র ১ (গুণ):** $a^m\times a^n=a^{m+n}$
  - **সূত্র ২ (ভাগ):** $\dfrac{a^m}{a^n}=a^{m-n}$ যখন $m\ge n$ (as printed); $=\dfrac{1}{a^{n-m}}$ যখন $n>m$
- **কাজ-ধর্মী ছক (unboxed, "নিচের ছকের খালি ঘরগুলো পূরণ করো")**: two columns.
  Left ($a\neq0$, $m>n$; $m=5,n=3$): $a^5\times a^3=(a\times a\times a\times a\times a)\times(a\times a\times a)=a^8=a^{5+3}$ (given);
  $\dfrac{a^5}{a^3}=$ __ (to fill). Right ($a\neq0$, $n>m$; $m=3,n=5$): $a^3\times a^5=$ __ (to fill);
  $\dfrac{a^3}{a^5}=\dfrac{a\times a\times a}{a\times a\times a\times a\times a}=\dfrac1{a^2}=\dfrac1{a^{5-3}}$ (given).

### PDF 82 (পৃ. ৭৭)
- Restatement of সূত্র ১ ও ২ "সাধারণভাবে".
- **সূত্র ৩ (গুণফলের ঘাত):** $(ab)^n=a^n\times b^n$ — numeric illustration $(5\times2)^3=5^3\times2^3$, then general derivation.
- **সূত্র ৪ (ভাগফলের ঘাত):** $\left(\dfrac ab\right)^n=\dfrac{a^n}{b^n}$, $(b\neq0)$ — illustration $\left(\dfrac52\right)^3=\dfrac{5^3}{2^3}$, general derivation.
- **সূত্র ৫ (ঘাতের ঘাত):** $(a^m)^n=a^{mn}$ — derivation ($n$ সংখ্যক $a^m$ এর গুণ → সূচকে $n$ সংখ্যক $m$ এর যোগ).
- Heading **শূন্য ও ঋণাত্মক সূচক (Zero and Negative Indices)** — why definitions of $a^0$, $a^{-n}$ are needed (extend the laws to all integers).
  - **সংজ্ঞা ১ (শূন্য সূচক):** $a^0=1$, $(a\neq0)$
  - **সংজ্ঞা ২ (ঋণাত্মক সূচক):** $a^{-n}=\dfrac1{a^n}$, $(a\neq0,\ n\in N)$
  - Consequence: laws hold for all integer $m,n$, and $\dfrac{a^m}{a^n}=a^{m-n}$ always.

### PDF 83 (পৃ. ৭৮)
- Justification: $\dfrac{a^n}{a^n}=a^{n-n}=a^0$ but also $=1$ ⇒ $a^0=1$; $\dfrac1{a^n}=\dfrac{a^0}{a^n}=a^{0-n}=a^{-n}$.
- **উদাহরণ ১** — মান নির্ণয়: ক) $\dfrac{5^2}{5^3}$ ($=\frac15$)  খ) $\left(\frac23\right)^5\times\left(\frac23\right)^{-5}$ ($=1$).
- **উদাহরণ ২** — সরল করো: ক) $\dfrac{5^4\times8\times16}{2^5\times125}$ ($=20$)  খ) $\dfrac{3\cdot2^n-4\cdot2^{n-2}}{2^n-2^{n-1}}$ ($=4$).
- **উদাহরণ ৩** — দেখাও যে $(a^p)^{q-r}\cdot(a^q)^{r-p}\cdot(a^r)^{p-q}=1$ (cyclic exponent sum is zero).
- **কাজ (বক্স)** খালি ঘর পূরণ: ক) $3\times3\times3\times3=3^{\square}$  খ) $5^{\square}\times5^3=5^5$  গ) $a^2\times a^{\square}=a^{-3}$
  ঘ) $(-5)^0=\square$  ঙ) $\dfrac{4}{4^{\square}}=1$.

### PDF 84 (পৃ. ৭৯) — $n$ তম মূল ($n$ th Root)
- $5^{1/2}\times5^{1/2}=\left(5^{1/2}\right)^2=5$ ⇒ $5^{1/2}$ is the বর্গমূল (দ্বিতীয় মূল) of $5$, written $\sqrt5$.
- $5^{1/3}\times5^{1/3}\times5^{1/3}=5$ ⇒ $5^{1/3}$ is the ঘনমূল (তৃতীয় মূল), written $\sqrt[3]{5}$.
- General: $\left(a^{1/n}\right)^n=a$; $a$ এর $n$ তম মূল $=a^{1/n}=\sqrt[n]{a}$.
- **উদাহরণ ৪** — সরল করো: ক) $(12)^{-\frac12}\times\sqrt[3]{54}$  খ) $(-3)^3\times\left(-\frac12\right)^2$ (solution continues on PDF 85).

### PDF 85 (পৃ. ৮০), top part
- End of উদাহরণ ৪: ক) $=\dfrac{\sqrt3}{\sqrt[3]{4}}$; খ) $=-\dfrac{27}{4}$.
- **কাজ (বক্স)** সরল করো: ক) $\dfrac{2^4\cdot2^2}{32}$  খ) $\left(\frac23\right)^{\frac52}\times\left(\frac23\right)^{-\frac52}$  গ) $8^{\frac34}\div8^{\frac12}$.
- **লক্ষণীয়:** ক) $a>0,\ a\neq1$ শর্তে $a^x=a^y$ হলে $x=y$;  খ) $a>0,\ b>0,\ x\neq0$ শর্তে $a^x=b^x$ হলে $a=b$.
- **উদাহরণ ৫** — সমাধান করো $4^{x+1}=32$ (same base $2$; $x=\frac32$).
- Then **অনুশীলনী ৪.১** begins (see part b).

### PDF 87 (পৃ. ৮২) — লগারিদম (Logarithms)
- Purpose; "লগ (Log)". $2^3=8 \Leftrightarrow \log_2 8=3$; $2^{-3}=\frac18 \Leftrightarrow \log_2\frac18=-3$.
- **Definition:** $a^x=N$ $(a>0,\ a\neq1)$ হলে $x=\log_a N$ কে $N$ এর $a$ ভিত্তিক লগ বলা হয়.
- **দ্রষ্টব্য:** $a>0$ ⇒ $a^x$ always positive ⇒ only positive numbers have a (real) log; zero and negative numbers have none.
- **কাজ (বক্স)** — convert index form to log form, two tables.
  Left table (fill the "লগের মাধ্যমে" column): $10^2=100$; $3^{-2}=\frac19$; $2^{\frac12}=\sqrt2$; $2^{-\frac12}=\frac1{\sqrt2}$; $\sqrt[4]{2^4}=2$.
  Right table (complete the dotted cells): $10^0=1 \mid \log_{10}1=0$; $e^0=\ldots \mid \log_e 1=\ldots$; $a^0=1 \mid \ldots=\ldots$;
  $10^1=10 \mid \log_{10}10=1$; $e^1=\ldots \mid \ldots=\ldots$; $\ldots=\ldots \mid \log_a a=1$.
- Heading **লগারিদমের সূত্রাবলি (Laws of Logarithms)**; assume $a>0,\ a\neq1$; $b>0,\ b\neq1$; $M>0,\ N>0$.
  - **সূত্র ৬ (শূন্য ও এক লগ):** ক) $\log_a 1=0$  খ) $\log_a a=1$ — with proof from $a^0=1$, $a^1=a$.
  - **সূত্র ৭ (গুণফলের লগ):** $\log_a(MN)=\log_a M+\log_a N$ (proof on PDF 88).

### PDF 88 (পৃ. ৮৩)
- Proof of সূত্র ৭ (let $\log_a M=x$, $\log_a N=y$ …).
- **দ্রষ্টব্য:** $\log_a(MNP\ldots)=\log_a M+\log_a N+\log_a P+\ldots$
- **দ্রষ্টব্য:** $\log_a(M\pm N)\neq\log_a M\pm\log_a N$
- **সূত্র ৮ (ভাগফলের লগ):** $\log_a\dfrac MN=\log_a M-\log_a N$ — with proof.
- **সূত্র ৯ (ঘাতের লগ):** $\log_a M^r=r\log_a M$ — with proof.
- **দ্রষ্টব্য:** $(\log_a M)^r$ and $r\log_a M$ need not be equal; e.g. $(\log_2 4)^5=2^5=32$ but $5\log_2 4=10$.
- **সূত্র ১০ (ভিত্তি পরিবর্তন):** $\log_a M=\log_b M\times\log_a b$ — proof starts (continues on PDF 89).

### PDF 89 (পৃ. ৮৪)
- End of proof of সূত্র ১০.
- **অনুসিদ্ধান্ত ১:** $\log_a b=\dfrac1{\log_b a}$ অথবা $\log_b a=\dfrac1{\log_a b}$ — proof by putting $M=a$ in সূত্র ১০.
- **উদাহরণ ৬** — মান নির্ণয়: ক) $\log_{10}100$ ($=2$)  খ) $\log_3\frac19$ ($=-2$)  গ) $\log_{\sqrt3}81$ ($=8$).
- **উদাহরণ ৭** — ক) $5\sqrt5$ এর $5$ ভিত্তিক লগ ($=\frac32$)  খ) $400$ এর লগ $4$ হলে ভিত্তি কত (solution continues on PDF 90).

### PDF 90 (পৃ. ৮৫)
- End of উদাহরণ ৭ খ): $a^4=400=(2\sqrt5)^4$ ⇒ ভিত্তি $2\sqrt5$.
- **উদাহরণ ৮** — $x$ নির্ণয়: ক) $\log_{10}x=-2$ ($x=0.01$)  খ) $\log_x 324=4$ ($x=3\sqrt2$).
- **উদাহরণ ৯** — প্রমাণ: $3\log_{10}2+\log_{10}5=\log_{10}40$.
- **উদাহরণ ১০** — সরল করো $\dfrac{\log_{10}\sqrt{27}+\log_{10}8-\log_{10}\sqrt{1000}}{\log_{10}1.2}$ (continues on PDF 91).

### PDF 91 (পৃ. ৮৬), top part
- End of উদাহরণ ১০: result $\dfrac32$. Then **অনুশীলনী ৪.২** (see part b).

### PDF 92 (পৃ. ৮৭) — সংখ্যার বৈজ্ঞানিক বা আদর্শ রূপ (Scientific or Standard Form of Numbers)
- Illustrations: আলোর গতি $300000$ কি.মি./সে. $=3\times10^8$ মি./সে.; হাইড্রোজেন পরমাণুর ব্যাসার্ধ $0.0000000037$ সে.মি. $=3.7\times10^{-9}$ সে.মি.
- **Definition:** $a\times10^n$ আকার, যেখানে $1\le a<10$ এবং $n\in Z$ — সংখ্যাটির বৈজ্ঞানিক বা আদর্শ রূপ.
- **কাজ (বক্স)** বৈজ্ঞানিক আকারে প্রকাশ করো: ক) $15000$  খ) $0.000512$  গ) $123.000512$.
- Heading **লগারিদম পদ্ধতি (Logarithmic Method)** — two kinds:
  - ক) **স্বাভাবিক লগারিদম (Natural Logarithm):** জন নেপিয়ার (John Napier, 1550–1617), ১৬১৪ সালে $e$ ভিত্তিক; $e=2.71828\ldots$ অমূলদ;
    নেপিরিয়ান / $e$ ভিত্তিক / তত্ত্বীয় লগারিদম; $\log_e x=\ln x$.
  - খ) **সাধারণ লগারিদম (Common Logarithm):** হেনরি ব্রিগস (Henry Briggs, 1561–1630), ১৬২৪ সালে $10$ ভিত্তিক লগ টেবিল (লগ সারণি);
    ব্রিগস / $10$ ভিত্তিক / ব্যাবহারিক লগারিদম; $\log_{10}x$.
  - **দ্রষ্টব্য:** base not written ⇒ $e$ for algebraic expressions, $10$ for numbers; log tables use base $10$.

### PDF 93 (পৃ. ৮৮) — সাধারণ লগের পূর্ণক (Characteristics of Common Log)
- $N=a\times10^n$ ($N>0$, $1\le a<10$, $n\in Z$) ⇒ $\log N=n+\log a$; $n$ = $\log N$ এর **পূর্ণক**.
- **দ্রষ্টব্য + ছক ১:** number with $m$ digits in its integer part ⇒ পূর্ণক $=m-1$ (positive/zero).
  Table rows: $6237$, $623.7$, $62.37$, $6.237$, $0.6237$ with scientific form, exponent, digit count, পূর্ণক ($3,2,1,0,-1$).
- **দ্রষ্টব্য:** no integer part and $k$ zeros between the decimal point and the first significant digit ⇒ পূর্ণক $=-(k+1)$.
- Bar notation: negative পূর্ণক written with a bar on top, e.g. $-3$ → $\bar3$ (otherwise the whole log incl. অংশক would read negative).

### PDF 94 (পৃ. ৮৯)
- **ছক ২:** $0.6237$, $0.06237$, $0.006237$ → পূর্ণক $\bar1,\bar2,\bar3$.
- **দ্রষ্টব্য:** পূর্ণক may be positive or negative, but অংশক is always positive (অঋণাত্মক).
- **উদাহরণ ১১** — লগের পূর্ণক নির্ণয়: ক) $5570$ ($3$)  খ) $45.70$ ($1$)  গ) $0.4305$ ($\bar1$)  ঘ) $0.000435$ ($\bar4$) — each by both
  methods (scientific form; digit/zero counting).

### PDF 95 (পৃ. ৯০) — সাধারণ লগের অংশক (Mantissa of Common Log)
- অংশক: a non-negative number less than $1$, generally irrational, taken to a fixed number of decimals; from log table or
  calculator (book uses the calculator).
- **উদাহরণ ১২** — $\log 2717$: calculator keys AC, log, 2717, = → $3.43409$; পূর্ণক $3$, অংশক $.43409$.
- **উদাহরণ ১৩** — $\log 43.517=1.63866$; পূর্ণক $1$, অংশক $.63866$.
- **উদাহরণ ১৪** — $\log 0.00836=-2.07779=-3+0.92221=\bar3.92221$; পূর্ণক $-3$, অংশক $.92221$.
- **উদাহরণ ১৫** — $\log_e 10=\dfrac1{\log_{10}e}=\dfrac1{\log_{10}2.71828}=\dfrac1{0.43429}=2.30259$ (প্রায়); alternative: AC, ln, 10, =.
- **কাজ (বক্স)** ক্যালকুলেটর দিয়ে $10$ ও $e$ ভিত্তিক লগ নির্ণয়: ক) $2550$  খ) $52.143$  গ) $0.4145$  ঘ) $0.0742$.
  (Mapper values: $\log$: $3.40654,\ 1.71720,\ -0.38248=\bar1.61752,\ -1.12960=\bar2.87040$; $\ln$: $7.84385,\ 3.95399,\ -0.88068,\ -2.60099$.)

## (b) EXERCISES

### অনুশীলনী ৪.১ — 22 questions — PDF 85 (প্রশ্ন ১–৮) and PDF 86 (প্রশ্ন ৯–২২)

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short (সরল করো) | $\dfrac{7^3\times7^{-3}}{3\times3^{-4}}$ | 1 | 85 |
| ২ | short (সরল) | $\dfrac{\sqrt[3]{7^2}\cdot\sqrt[3]{7}}{\sqrt7}$ | 1 | 85 |
| ৩ | short (সরল) | $(2^{-1}+5^{-1})^{-1}$ | 1 | 85 |
| ৪ | short (সরল) | $(2a^{-1}+3b^{-1})^{-1}$ | 1 | 85 |
| ৫ | short (সরল) | $\left(\dfrac{a^2b^{-1}}{a^{-2}b}\right)^2$ | 1 | 85 |
| ৬ | short (সরল) | $\sqrt{x^{-1}y}\cdot\sqrt{y^{-1}z}\cdot\sqrt{z^{-1}x}$, $(x>0,y>0,z>0)$ | 1 | 85 |
| ৭ | short (সরল) | $\dfrac{2^{n+4}-4\cdot2^{n+1}}{2^{n+2}\div2}$ | 1 | 85 |
| ৮ | short (সরল) | $\dfrac{3^{m+1}}{(3^m)^{m-1}}\div\dfrac{9^{m+1}}{(3^{m-1})^{m+1}}$ | 1 | 85 |
| ৯ | proof | $\dfrac{4^n-1}{2^n-1}=2^n+1$ | 1 | 86 |
| ১০ | proof | $\dfrac{2^{2p+1}\cdot3^{2p+q}\cdot5^{p+q}\cdot6^p}{3^{p-2}\cdot6^{2p+2}\cdot10^p\cdot15^q}=\dfrac12$ | 1 | 86 |
| ১১ | proof | $\left(\dfrac{a^l}{a^m}\right)^n\cdot\left(\dfrac{a^m}{a^n}\right)^l\cdot\left(\dfrac{a^n}{a^l}\right)^m=1$ | 1 | 86 |
| ১২ | proof | $\dfrac{a^{p+q}}{a^{2r}}\times\dfrac{a^{q+r}}{a^{2p}}\times\dfrac{a^{r+p}}{a^{2q}}=1$ | 1 | 86 |
| ১৩ | proof | $\left(\dfrac{x^a}{x^b}\right)^{\frac1{ab}}\cdot\left(\dfrac{x^b}{x^c}\right)^{\frac1{bc}}\cdot\left(\dfrac{x^c}{x^a}\right)^{\frac1{ca}}=1$ | 1 | 86 |
| ১৪ | proof | $\left(\dfrac{x^a}{x^b}\right)^{a+b}\cdot\left(\dfrac{x^b}{x^c}\right)^{b+c}\cdot\left(\dfrac{x^c}{x^a}\right)^{c+a}=1$ | 1 | 86 |
| ১৫ | proof | $\left(\dfrac{x^p}{x^q}\right)^{p+q-r}\cdot\left(\dfrac{x^q}{x^r}\right)^{q+r-p}\cdot\left(\dfrac{x^r}{x^p}\right)^{r+p-q}=1$ | 1 | 86 |
| ১৬ | proof (দেখাও যে) | $a^x=b$, $b^y=c$, $c^z=a$ ⇒ $xyz=1$ | 1 | 86 |
| ১৭ | short (সমাধান) | $4^x=8$ | 1 | 86 |
| ১৮ | short (সমাধান) | $2^{2x+1}=128$ | 1 | 86 |
| ১৯ | short (সমাধান) | $(\sqrt3)^{x+1}=(\sqrt[3]{3})^{2x-1}$ | 1 | 86 |
| ২০ | short (সমাধান) | $2^x+2^{1-x}=3$ (quadratic in $2^x$) | 1 | 86 |
| ২১ | creative-style (ক, খ) | $P=x^a$, $Q=x^b$, $R=x^c$; ক) $\left(\frac PQ\right)^{a+b}\times\left(\frac QR\right)^{b+c}\div2(RP)^{a-c}$ এর মান; খ) দেখাও যে $\left(\frac PQ\right)^{a^2+ab+b^2}\times\left(\frac QR\right)^{b^2+bc+c^2}\times\left(\frac RP\right)^{c^2+ca+a^2}=1$ | 2 | 86 |
| ২২ | creative (ক, খ, গ) | $X=(2a^{-1}+3b^{-1})^{-1}$, $Y=\sqrt[pq]{\frac{x^p}{x^q}}\times\sqrt[qr]{\frac{x^q}{x^r}}\times\sqrt[rp]{\frac{x^r}{x^p}}$, $Z=\frac{25^{m+1}}{(5^{m-1})^{m+1}}\div\frac{5^{m+1}}{(5^m)^{m-1}}+(5^2)^x$, $p,q,r>0$; ক) $X$-এর সরলমান; খ) দেখাও যে $Y=1$; গ) $Z=30$ হলে $x$ | 3 | 86 |

Group headings printed in the book: "সরল করো (১ - ৮):", "প্রমাণ করো (৯ - ১৫):", "সমাধান করো (১৭ - ২০):".

### অনুশীলনী ৪.২ — 5 questions (17 sub-parts) — PDF 91

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short (মান নির্ণয়) | ক) $\log_3 81$ খ) $\log_5\sqrt[3]{5}$ গ) $\log_4 2$ ঘ) $\log_{2\sqrt5}400$ ঙ) $\log_5(\sqrt[3]{5}\cdot\sqrt5)$ | 5 | 91 |
| ২ | short ($x$ নির্ণয়) | ক) $\log_5 x=3$ খ) $\log_x 25=2$ গ) $\log_x\frac1{16}=-2$ | 3 | 91 |
| ৩ | proof (দেখাও যে) | ক) $5\log_{10}5-\log_{10}25=\log_{10}125$ খ) $\log_{10}\frac{50}{147}=\log_{10}2+2\log_{10}5-\log_{10}3-2\log_{10}7$ গ) $3\log_{10}2+2\log_{10}3+\log_{10}5=\log_{10}360$ | 3 | 91 |
| ৪ | short (সরল করো) | ক) $7\log_{10}\frac{10}9-2\log_{10}\frac{25}{24}+3\log_{10}\frac{81}{80}$ খ) $\log_7(\sqrt[5]{7}\cdot\sqrt7)-\log_3\sqrt[3]{3}+\log_4 2$ গ) $\log_e\frac{a^3b^3}{c^3}+\log_e\frac{b^3c^3}{d^3}+\log_e\frac{c^3d^3}{a^3}-3\log_e b^2c$ | 3 | 91 |
| ৫ | creative (ক, খ, গ) | $x=2,y=3,z=5,w=7$; ক) $\sqrt{y^3}$ এর $3$ ভিত্তিক লগ; খ) $w\log\frac{xz}{y^2}-x\log\frac{z^2}{x^2y}+y\log\frac{y^4}{x^4z}$ এর মান; গ) দেখাও যে $\dfrac{\log\sqrt{y^3}+y\log x-\frac yx\log(xz)}{\log(xy)-\log z}=\log_y\sqrt{y^3}$ | 3 | 91 |

### অনুশীলনী ৪.৩ — 11 questions (5 MCQ + 6 multi-part = 27 sub-parts) — PDF 96

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | কোন শর্তে $a^0=1$? ক) $a=0$ খ) $a\neq0$ গ) $a>0$ ঘ) $a\neq1$ | – | 96 |
| ২ | MCQ | $\sqrt[3]{5}\cdot\sqrt[3]{5}$ এর মান: ক) $\sqrt[6]{5}$ খ) $(\sqrt[3]{5})^3$ গ) $(\sqrt5)^3$ ঘ) $\sqrt[3]{25}$ | – | 96 |
| ৩ | MCQ | $\log_a a=1$ সঠিক কোন শর্তে? ক) $a>0$ খ) $a\neq1$ গ) $a>0,a\neq1$ ঘ) $a\neq0,a>1$ | – | 96 |
| ৪ | MCQ | $a\times10^n$ আকারের শর্ত: ক) $1<a<10$ খ) $1\le a\le10$ গ) $1\le a<10$ ঘ) $1<a\le10$ | – | 96 |
| ৫ | MCQ | $0.0035$ এর সাধারণ লগের পূর্ণক: ক) $3$ খ) $1$ গ) $\bar2$ ঘ) $\bar3$ | – | 96 |
| ৬ | short | বৈজ্ঞানিক রূপে প্রকাশ: ক) $6530$ খ) $60.831$ গ) $0.000245$ ঘ) $37500000$ ঙ) $0.00000014$ | 5 | 96 |
| ৭ | short | সাধারণ দশমিক রূপে প্রকাশ: ক) $10^5$ খ) $10^{-5}$ গ) $2.53\times10^4$ ঘ) $9.813\times10^{-3}$ ঙ) $3.12\times10^{-5}$ | 5 | 96 |
| ৮ | short | পূর্ণক বের করো (ক্যালকুলেটর ছাড়া): ক) $4820$ খ) $72.245$ গ) $1.734$ ঘ) $0.045$ ঙ) $0.000036$ | 5 | 96 |
| ৯ | short (calculator) | পূর্ণক ও অংশক: ক) $27$ খ) $63.147$ গ) $1.405$ ঘ) $0.0456$ ঙ) $0.000673$ | 5 | 96 |
| ১০ | short (calculator) | গুণফল/ভাগফলের সাধারণ লগ (৫ দশমিক স্থান): ক) $5.34\times8.7$ খ) $0.79\times0.56$ গ) $22.2642\div3.42$ ঘ) $0.19926\div32.4$ | 4 | 96 |
| ১১ | short | $\log2=0.30103$, $\log3=0.47712$, $\log7=0.85410$ (as printed) হলে: ক) $\log9$ খ) $\log28$ গ) $\log42$ | 3 | 96 |

### নমুনা প্রশ্ন — 6 questions, own numbering ১–৬ — PDF 97
Printed sub-headings: "বহুনির্বাচনি প্রশ্ন" (১–৪), "সৃজনশীল প্রশ্ন" (৫), "সংক্ষিপ্ত-উত্তর প্রশ্ন" (৬).

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | $\log_x 4=2$ হলে $x$: ক) $2$ খ) $\pm2$ গ) $4$ ঘ) $10$ | – | 97 |
| ২ | MCQ (i/ii/iii) | $a=\log_2 3$, $b=\log_2 5$ হলে— (i) $\frac ab=\log_5 3$ (ii) $a+b=\log_2 8$ (iii) $a^2+b^2=8$; ক) i ও ii খ) i ও iii গ) ii ও iii ঘ) i, ii ও iii | – | 97 |
| ৩ | MCQ (stem: "$0.0225$ সংখ্যাটি বিবেচনা করে ৩ ও ৪ নং প্রশ্নের উত্তর দাও") | বৈজ্ঞানিক আকার: ক) $225\times10^{-4}$ খ) $22.5\times10^{-3}$ গ) $2.25\times10^{-2}$ ঘ) $.225\times10^{-1}$ | – | 97 |
| ৪ | MCQ (same stem) | সাধারণ লগের পূর্ণক: ক) $\bar2$ খ) $\bar1$ গ) $0$ ঘ) $2$ | – | 97 |
| ৫ | creative (ক, খ, গ) | $A=\dfrac{7\log\left(\frac{16}{15}\right)+5\log\left(\frac{25}{24}\right)-13\log\left(\frac23\right)}{\log3+3\log5}$, $B=\dfrac{3^{2x+3}-9\cdot3^{2x-1}}{3^{x+2}\div3}$; ক) $\sqrt3$ ভিত্তিতে $9$ এর লগ; খ) দেখাও যে $A=1$; গ) $B=72$ হলে $x$ | 3 | 97 |
| ৬ | short (ক–ঘ) | ক) দেখাও যে $\dfrac{25^n-4}{5^n+2}+2=5^n$ খ) $(\sqrt[3]{a})^{x-2}=1$ হলে $x$ গ) $\log_y 27=6$ হলে $y$ ঘ) ক্যালকুলেটর ছাড়া $1234567$-এর সাধারণ লগের পূর্ণক | 4 | 97 |

## Things a writer must watch
- অনুশীলনী ৪.৩ প্রশ্ন ১১: printed $\log7=0.85410$ is a misprint for $0.84510$; key answers were made with $0.84510$ (see answers.md).
- অনুশীলনী ৪.৩ প্রশ্ন ১০ (খ): key $\bar1.64562$, correct $\bar1.64582$.
- নমুনা প্রশ্ন ২: only statement (i) is true; no printed option fits.
- অনুশীলনী ৪.২ প্রশ্ন ৫ (খ): middle fraction evaluates to $\frac{25}{12}$ (not $\frac{25}{24}$) ⇒ value $-\log2$.
- পাঠ্যবইয়ের সূত্র ২ prints "যখন $m\ge n$" although $a^0$ is defined only afterwards — explain with $m>n$ first, then note $m=n$ gives $a^0=1$.
- No figures are needed by any question; figures in the companion are free infographics (number-line/scale of powers of ten,
  index ↔ log "triangle", laws charts, characteristic counting diagrams, calculator key sequences).
