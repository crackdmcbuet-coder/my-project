# অধ্যায় ২ «সেট ও ফাংশন» — outline (map)

PDF pages 26–47 (printed pages ২১–৪২; printed = PDF − 5). Answer key: PDF 350 (bottom) and 351 (top).
Chapter structure in reading order:

| block | PDF pages |
|---|---|
| Theory A: সেট … কার্তেসীয় গুণজ (+ উদাহরণ ১–১৪) | 26 – 36 (top) |
| **অনুশীলনী ২.১** (12 questions) | 36 – 37 (top half) |
| Theory B: অন্বয়, ফাংশন, ডোমেন ও রেঞ্জ, লেখচিত্র (+ উদাহরণ ১৫–২৫) | 37 (mid) – 45 (top) |
| **অনুশীলনী ২.২** (16 questions) | 45 – 46 (top half) |
| **নমুনা প্রশ্ন** (6 questions, numbering restarts at ১) | 46 (bottom) – 47 |

The chapter has no উপপাদ্য / অনুসিদ্ধান্ত / সম্পাদ্য. It has 25 worked examples and 9 "কাজ" boxes.

---

## (a) THEORY

### Proposed section ২.১ — সেট, প্রকাশের পদ্ধতি, সসীম–অসীম–ফাঁকা সেট (PDF 26–29)

| PDF | item |
|---|---|
| 26 | Chapter opening: Georg Cantor (১৮৪৫–১৯১৮), set theory; 11 learning outcomes (list → `goals` box) |
| 26 | **সেট (Set)** — definition: well-defined collection of objects of the real or thought world; examples (three textbooks, first ten odd naturals, integers, reals); named by capital letters $A, B, C, \ldots, X, Y, Z$ |
| 27 | Example set $A=\{2,4,6\}$; **উপাদান (element)**, symbol $\in$ ("belongs to"), $\notin$ ("does not belong to"), with $B=\{a,b\}$: $a\in B$, $b\in B$, $c\notin B$ |
| 27 | **সেট প্রকাশের পদ্ধতি** — two methods |
| 27 | **তালিকা পদ্ধতি (Roster / Tabular Method)** — all elements listed inside $\{\ \}$, separated by commas; $A=\{a,b\}$, $B=\{2,4,6\}$, $C=\{$নিলয়, তিশা, শুভ্রা$\}$ |
| 27 | **সেট গঠন পদ্ধতি (Set Builder Method / Rule Method)** — common property stated; $A=\{x : x$ স্বাভাবিক বিজোড় সংখ্যা$\}$; ':' read "এরূপ যেন / যেন" (such that) |
| 27 | **উদাহরণ ১** — $A=\{7,14,21,28\}$ to set-builder form ($x$ multiple of 7, $0<x\le 28$) |
| 27 | **উদাহরণ ২** — $B=\{x : x,\ 28$ এর গুণনীয়ক$\}$ to roster form ($\{1,2,4,7,14,28\}$) |
| 27–28 | **উদাহরণ ৩** — $C=\{x : x$ ধনাত্মক পূর্ণসংখ্যা, $x^2<18\}$ to roster form ($\{1,2,3,4\}$) |
| 28 | **কাজ** (2 parts): ক) $C=\{-9,-6,-3,3,6,9\}$ to set-builder; খ) $B=\{y : y$ পূর্ণসংখ্যা এবং $y^3\le 18\}$ to roster |
| 28 | **সসীম সেট (Finite Set)** — elements can be counted; $D=\{x,y,z\}$ (3), $E=\{3,6,9,\ldots,60\}$ (20), $F=\{x: x$ মৌলিক, $30<x<70\}$ (9) |
| 28 | **অসীম সেট (Infinite Set)** — counting never ends; odd naturals, $N=\{1,2,3,\ldots\}$, $Z=\{\ldots,-2,-1,0,1,2,\ldots\}$, $Q=\left\{\frac{a}{b}: a, b \text{ পূর্ণসংখ্যা}, b\ne 0\right\}$, $R$ |
| 28 | **উদাহরণ ৪** — proof (by contradiction, greatest element $K$, then $K+1$) that $N$ is an infinite set |
| 29 | **কাজ** (6 parts ক–চ): decide finite/infinite — $\{3,5,7\}$; $\{1,2,2^2,\ldots,2^{10}\}$; $\{3,3^2,3^3,\ldots\}$; $\{x: x$ পূর্ণসংখ্যা, $x<4\}$; $\left\{\frac{p}{q}: p, q$ সহমৌলিক, $q>1\right\}$; $\{y: y\in N,\ y^2<100<y^3\}$ |
| 29 | **ফাঁকা সেট (Empty Set)** — no element; symbols $\varnothing$ or $\{\ \}$; examples: three boys of a girls' school, $\{x\in N: 10<x<11\}$, $\{x\in N: x$ মৌলিক, $23<x<29\}$ |

### Proposed section ২.২ — ভেনচিত্র, উপসেট ও সেট প্রক্রিয়া (PDF 29–32)

| PDF | item |
|---|---|
| 29 | **ভেনচিত্র (Venn-Diagram)** — John Venn (১৮৩৪–১৯২৩); sets drawn as rectangles, circles, triangles |
| 29 | **উপসেট (Subset)** — from $A=\{a,b\}$: $\{a,b\},\{a\},\{b\},\varnothing$; symbol $\subseteq$; every set is a subset of itself; $\varnothing$ is a subset of every set; $P=\{1,2,3\}$, $Q=\{2,3\}$, $R=\{1,3\}$ |
| 29–30 | **প্রকৃত উপসেট (Proper Subset)** — subset with fewer elements; symbol $\subset$; $A=\{3,4,5,6\}$, $B=\{3,5\}$ ⇒ $B\subset A$; textbook states "$\varnothing$ is a proper subset of any set" (see notes — fails for $\varnothing$ itself) |
| 30 | **উদাহরণ ৫** — all subsets of $P=\{x,y,z\}$ (8) and its proper subsets (7) |
| 30 | **দ্রষ্টব্য (formula)** — $n$ elements ⇒ $2^n$ subsets, $2^n-1$ proper subsets |
| 30 | **সেটের সমতা** (English printed as "Equivalent Set" — it means *equal* sets) — $A=B$ iff $A\subseteq B$ and $B\subseteq A$; $\{3,5,7\}=\{5,3,3,7\}=\{7,7,3,5,5\}$; **দ্রষ্টব্য**: order and repetition do not change a set |
| 30 | **সেটের অন্তর (Difference of Sets)** — $A\setminus B$ or $A-B$ ("A বাদ B") $=\{x: x\in A,\ x\notin B\}$; $\{1,2,3,4,5\}-\{3,5\}=\{1,2,4\}$ |
| 30–31 | **উদাহরণ ৬** — $P$ = divisors of 12, $Q$ = multiples of 3 up to 12; find $P-Q$ ($\{1,2,4\}$) |
| 31 | **সার্বিক সেট (Universal Set)** — the fixed set of which all sets under discussion are subsets; symbol $U$; $C$ = even naturals, universal set $N$ |
| 31 | **পূরক সেট (Complement of a Set)** — $A^c$ or $A'$, $A^c=U\setminus A$; Venn figure (rectangle $U$, white circle $A$, shaded $A^c$); relative complement $Q^c=P\setminus Q$ |
| 31 | **উদাহরণ ৭** — $U=\{1,\ldots,7\}$, $A=\{2,4,6,7\}$, $B=\{1,3,5\}$: find $A^c$, $B^c$ |
| 31–32 | **সংযোগ সেট (Union of Sets)** — $A\cup B=\{x: x\in A$ অথবা $x\in B\}$ |
| 32 | **উদাহরণ ৮** — $C=\{3,4,5\}$, $D=\{4,6,8\}$: $C\cup D$ with Venn figure |
| 32 | **ছেদ সেট (Intersection of Sets)** — $A\cap B=\{x: x\in A$ এবং $x\in B\}$; two Venn figures ($A\cap B$; $A\cap B\cap C$ with three circles) |
| 32 | **উদাহরণ ৯** — $P=\{x\in N: 2<x\le 6\}$, $Q=\{x\in N: x$ জোড়, $x\le 8\}$: $P\cap Q=\{4,6\}$ with Venn figure |
| 32 | **নিশ্ছেদ সেট (Disjoint Set)** — $A\cap B=\varnothing$; $A=\{1,2,3\}$, $B=\{4,5\}$ |
| 32 | **কাজ** — $U=\{1,3,5,9,7,11\}$, $E=\{1,5,9\}$, $F=\{3,7,11\}$: find $E^c\cup F^c$ and $E^c\cap F^c$ |

### Proposed section ২.৩ — শক্তি সেট, ক্রমজোড় ও কার্তেসীয় গুণজ (PDF 33–36)

| PDF | item |
|---|---|
| 33 | **শক্তি সেট (Power Set)** — set of all subsets, $P(A)$; $A=\{m,n\}$ ⇒ $P(A)=\{\{m,n\},\{m\},\{n\},\varnothing\}$ |
| 33 | **উদাহরণ ১০** — number of elements of power sets of $A=\varnothing$, $B=\{a\}$, $C=\{a,b\}$ ($2^0, 2^1, 2^2$); rule: $n$ elements ⇒ $2^n$ |
| 33 | **কাজ** — $G=\{1,2,3\}$: find $P(G)$, show it has $2^3$ elements |
| 33 | **ক্রমজোড় (Ordered Pair)** — pair with fixed first/second position (আমেনা, সুমেনা merit list); $(x,y)=(a,b)$ iff $x=a$ and $y=b$ |
| 33–34 | **উদাহরণ ১১** — $(2x+y,\ 3)=(6,\ x-y)$: find $(x,y)$ ($(3,0)$) |
| 34 | **কার্তেসীয় গুণজ (Cartesian Product)** — wall-colour story $A=\{$সাদা, নীল$\}$, $B=\{$লাল, হলুদ, সবুজ$\}$, 6 pairs; $A\times B=\{(x,y): x\in A$ এবং $y\in B\}$, read "A ক্রস B" |
| 34 | **উদাহরণ ১২** — $P=\{1,2,3\}$, $Q=\{3,4\}$, $R=P\cap Q$: find $P\times R$ and $R\times Q$ |
| 34 | **কাজ** (2 parts): ক) $\left(\frac{x}{2}+\frac{y}{3},\ 1\right)=\left(1,\ \frac{x}{3}+\frac{y}{2}\right)$, find $(x,y)$; খ) $P=\{1,2,3\}$, $Q=\{3,4\}$, $R=\{x,y\}$: $(P\cup Q)\times R$ and $(P\cap Q)\times Q$ |
| 34–35 | **উদাহরণ ১৩** — set of naturals that leave remainder 23 when dividing 311 and 419 (common divisors of 288 and 396 greater than 23 ⇒ $\{36\}$) |
| 35–36 | **উদাহরণ ১৪** — 100 students, 88 pass Bangla, 80 Maths, 70 both: Venn diagram (regions $P, Q, R, F$ inside $U$), number failing both ($2$) |

### Proposed section ২.৪ — অন্বয়, ফাংশন, ডোমেন ও রেঞ্জ (PDF 37–40)

| PDF | item |
|---|---|
| 37 | **অন্বয় (Relation)** — country–capital arrow diagram (থাইল্যান্ড→ব্যাংকক, ভারত→নয়াদিল্লি, বাংলাদেশ→ঢাকা), as a set of ordered pairs |
| 38 | Definition — a non-empty subset $R$ of $A\times B$ is a relation from $A$ to $B$: $R\subseteq A\times B$ |
| 38 | **উদাহরণ ১৫** — $A=\{3,5\}$, $B=\{2,4\}$: $A\times B$; notation $x\,R\,y$ / $x\not R\,y$; relation for $x>y$ ($\{(3,2),(5,2),(5,4)\}$) and for $x<y$ ($\{(3,4)\}$) |
| 38 | Relation on a set: $R\subseteq A\times A$ is "A এর অন্বয়"; restated general definition |
| 38 | **উদাহরণ ১৬** — $P=\{2,3,4\}$, $Q=\{4,6\}$, relation $y=2x$ ⇒ $\{(2,4),(3,6)\}$ |
| 38 | **উদাহরণ ১৭** — $A=\{1,2,3\}$, $B=\{0,2,4\}$, relation $x=y-1$ ⇒ $\{(1,2),(3,4)\}$ |
| 39 | **কাজ** — $C=\{2,5,6\}$, $D=\{4,5\}$, relation $x\le y$: find the relation |
| 39 | **ফাংশন (Function)** — arrow diagram $A=\{1,2,3\}\to B=\{3,4,5\}$ with $y=x+2$; definition: each value of $x$ gives exactly one value of $y$; notations $y, f(x), g(x), F(x)$ |
| 39 | **স্বাধীন চলক / অধীন চলক** — with $y=x^2-2x+3$ |
| 39 | **উদাহরণ ১৮** — $f(x)=x^2-4x+3$, find $f(-1)$ ($8$) |
| 39 | **উদাহরণ ১৯** — $g(x)=x^3+ax^2-3x-6$, find $a$ so that $g(-2)=0$ ($a=2$) |
| 40 | **ডোমেন (Domain) ও রেঞ্জ (Range)** — set of first components / second components of a relation; notation ডোম $R$, রেঞ্জ $R$ |
| 40 | **উদাহরণ ২০** — $S=\{(2,1),(2,2),(3,2),(4,5)\}$: domain $\{2,3,4\}$, range $\{1,2,5\}$ |
| 40 | **উদাহরণ ২১** — $A=\{0,1,2,3\}$, $R=\{(x,y): x,y\in A,\ y=x+1\}$: roster form via value table, domain, range |
| 40 | **কাজ** (2 parts): ক) $S=\{(-3,8),(-2,3),(-1,0),(0,-1),(1,0),(2,3)\}$ domain & range; খ) $S=\{(x,y): x,y\in A,\ y-x=1\}$, $A=\{-3,-2,-1,0\}$: ডোম $S$, রেঞ্জ $S$ |

### Proposed section ২.৫ — ফাংশনের লেখচিত্র ও সমন্বিত উদাহরণ (PDF 40–45)

| PDF | item |
|---|---|
| 40–41 | **ফাংশনের লেখচিত্র (Graph of a Function)** — graph = picture of a function; René Descartes (১৫৯৬–১৬৫০); two perpendicular lines $XOX'$ ($x$-অক্ষ), $YOY'$ ($y$-অক্ষ), **অক্ষ (axis)**, **মূলবিন্দু (Origin)** $O$ |
| 41 | **স্থানাঙ্ক** — signed perpendicular distances; $P$ with $PN\perp XOX'$, $PM\perp YOY'$, $PM=ON=x$, $PN=OM=y$ ⇒ $P(x,y)$; figure: grid with axes, point $P(x,y)$, feet $M$, $N$ |
| 41 | **ভুজ (abscissa)**, **কোটি (ordinate)**, **কার্তেসীয় স্থানাঙ্ক**; independent variable along $x$-axis, dependent along $y$-axis |
| 41 | Method to draw the graph of $y=f(x)$: choose values from the domain → compute $y$ → ordered pairs → plot → join; **মন্তব্য**: straight or curved join depends on the function |
| 41–42 | **উদাহরণ ২২** — graph of $y=2x$ for $-3\le x\le 3$: value table (7 points), plotted line on graph paper, scale: one small square = 1 unit |
| 42 | **উদাহরণ ২৩** — $f(y)=\dfrac{y^3-3y^2+1}{y(1-y)}$: show $f\!\left(\dfrac1y\right)=f(1-y)$ |
| 43–44 | **উদাহরণ ২৪** (creative style ক-খ-গ) — $U=\{x\in N: x\le 6\}$, $A$ = primes $\le 5$, $B$ = evens $\le 6$, $C=A\setminus B$: ক) $A^c$; খ) show $A\cup B=(A\setminus B)\cup(B\setminus A)\cup(A\cap B)$; গ) show $(A\cap C)\times B=(A\times B)\cap(C\times B)$ |
| 44–45 | **উদাহরণ ২৫** (creative style ক-খ-গ) — $A=\{4,5,6,7\}$, $B=\{0,1,2,3\}$, $R=\{(x,y): x\in A, y\in A, y=x+1\}$: ক) $A$, $B$ disjoint; খ) $P(B)$ (16 subsets) supports $2^n$; গ) $R$ in roster form $\{(4,5),(5,6),(6,7)\}$ and its domain $\{4,5,6\}$ |

---

## (b) EXERCISES

### অনুশীলনী ২.১ — PDF 36–37 (12 questions; key on PDF 350–351)

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short | set-builder sets to roster form | 4 (ক–ঘ) | 36 |
| ২ | short | roster sets to set-builder form | 4 (ক–ঘ) | 36 |
| ৩ | short | $A=\{2,3,4\}$, $B=\{1,2,a\}$, $C=\{2,a,b\}$: difference, union, intersection | 5 (ক–ঙ) | 36 |
| ৪ | short (verify) | verify De Morgan and distributive laws numerically | 4 (ক–ঘ) | 36 |
| ৫ | short | power sets $P(Q)$, $P(R)$ of 2- and 3-element sets | 1 | 36 |
| ৬ | proof (show) | $P(A\cup B)$ has $2^n$ elements | 1 | 36 |
| ৭ | short | equal ordered pairs, solve for $x, y$ | 3 (ক–গ) | 36 |
| ৮ | short | Cartesian products of small sets | 3 (ক–গ) | 37 |
| ৯ | short | divisors of 35 and 45: union, intersection | 1 | 37 |
| ১০ | word problem | naturals leaving remainder 31 dividing 346, 556 | 1 | 37 |
| ১১ | word problem (Venn) | 30 students football/cricket, neither count | 1 | 37 |
| ১২ | creative (ক-খ-গ) | 100 students Bangla/English pass–fail; ordered pair; prime-factor sets | 3 | 37 |

Details: Q1 ক) $\{x\in N: x^2>9,\ x^3<130\}$; খ) $\{x\in Z: x^2>5,\ x^3\le 36\}$; গ) $\{x\in N: x$ divisor of 36 and multiple of 6$\}$;
ঘ) $\{x\in N: x^3>25,\ x^4<264\}$. Q2 ক) $\{3,5,7,9,11\}$; খ) $\{1,2,3,4,6,9,12,18,36\}$; গ) $\{4,8,\ldots,40\}$; ঘ) $\{\pm4,\pm5,\pm6\}$.
Q3 ক) $B\setminus C$; খ) $A\cup B$; গ) $A\cap C$; ঘ) $A\cup(B\cap C)$; ঙ) $A\cap(B\cup C)$.
Q4 $U=\{1,\ldots,7\}$, $A=\{1,3,5\}$, $B=\{2,4,6\}$, $C=\{3,4,5,6,7\}$: ক) $(A\cup B)'=A'\cap B'$; খ) $(B\cap C)'=B'\cup C'$;
গ) $(A\cup B)\cap C=(A\cap C)\cup(B\cap C)$; ঘ) $(A\cap B)\cup C=(A\cup C)\cap(B\cup C)$.
Q5 $Q=\{x,y\}$, $R=\{m,n,l\}$. Q6 $A=\{a,b\}$, $B=\{a,b,c\}$, $C=A\cup B$.
Q7 ক) $(x-1,\ y+2)=(y-2,\ 2x+1)$; খ) $(ax-cy,\ a^2-c^2)=(0,\ ay-cx)$; গ) $(6x-y,\ 13)=(1,\ 3x+2y)$.
Q8 ক) $P=\{a\}$, $Q=\{b,c\}$: $P\times Q$, $Q\times P$; খ) $A=\{3,4,5\}$, $B=\{4,5,6\}$, $C=\{x,y\}$: $(A\cap B)\times C$;
গ) $P=\{3,5,7\}$, $Q=\{5,7\}$, $R=P\setminus Q$: $(P\cup Q)\times R$.
Q12 stem: 100 students, 65 pass Bangla, 48 pass both Bangla and English, 15 fail both. ক) $(1,\ x+y)=(2x-y,\ 5)$, find $(x,y)$;
খ) number who passed only Bangla and (only) English; গ) union of the sets of prime factors of the two numbers
"passed both" (48) and "failed both" (15).

### অনুশীলনী ২.২ — PDF 45–46 (16 questions; key on PDF 351)

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | divisor set of 8 | 4 options | 45 |
| ২ | MCQ | relation from $C$ to $B$ is subset of $C\times B$ | 4 options | 45 |
| ৩ | MCQ | number of members of $P(A\cap B)$ | 4 options | 45 |
| ৪ | MCQ | roster form of primes between 13 and 17 | 4 options | 45 |
| ৫ | short | relation $x>y$ on $A=\{3,4\}$, $B=\{2,4\}$ | 1 | 45 |
| ৬ | short | relation $x+1<y$ on $C=\{2,5\}$, $D=\{4,6,7\}$ | 1 | 45 |
| ৭ | short | $f(x)=x^4+5x-3$: values at $-1$, $2$, $\frac12$ | 1 (3 values) | 45 |
| ৮ | short | find $k$ so that $f(-2)=0$ | 1 | 45 |
| ৯ | short | roots of $x^3-6x^2+11x-6$ | 1 | 45 |
| ১০ | short | $f(x)=\frac{2x+1}{2x-1}$: simplify $\frac{f(1/x^2)+1}{f(1/x^2)-1}$ | 1 | 45 |
| ১১ | proof (show) | $g(x)=\frac{1+x^2+x^4}{x^2}$: show $g(1/x^2)=g(x^2)$ | 1 | 45 |
| ১২ | short | domain and range of listed relations | 3 (ক–গ) | 46 |
| ১৩ | short | relation to roster form, domain, range | 2 (ক–খ) | 46 |
| ১৪ | graph | plot three points on graph paper | 1 (3 points) | 46 |
| ১৫ | graph + show | plot three points, show collinear | 1 | 46 |
| ১৬ | graph | draw graphs of two linear functions | 2 (ক–খ) | 46 |

Details: Q1 options ক) $\{8,16,24,\ldots\}$ খ) $\{1,2,4,8\}$ গ) $\{2,4,8\}$ ঘ) $\{1,2\}$. Q2 options ক) $R\subset C$ খ) $R\subset B$
গ) $R\subseteq C\times B$ ঘ) $C\times B\subseteq R$. Q3 $A=\{1,2\}$, $B=\{2,5\}$; options $1, 2, 3, 8$.
Q4 set $\{x\in N: 13<x<17$ এবং $x$ মৌলিক$\}$; options ক) $\varnothing$ খ) $\{\varnothing\}$ গ) $\{13,17\}$ ঘ) $\{14,15,16\}$.
Q8 $f(y)=y^3+ky^2-4y-8$. Q12 ক) $R=\{(2,1),(2,2),(2,3)\}$; খ) $S=\{(-2,4),(-1,1),(0,0),(1,1),(2,4)\}$;
গ) $F=\left\{\left(\frac12,0\right),(1,1),(1,-1),\left(\frac52,2\right),\left(\frac52,-2\right)\right\}$.
Q13 ক) $R=\{(x,y): x\in A, y\in A,\ x+y=1\}$, $A=\{-2,-1,0,1,2\}$; খ) $F=\{(x,y): x\in C, y\in C,\ y=2x\}$, $C=\{-1,0,1,2,3\}$.
Q14 points $(-3,2)$, $(0,-5)$, $\left(\frac12,-\frac56\right)$. Q15 points $(1,2)$, $(-1,1)$, $(11,7)$. Q16 ক) $y=3x+5$; খ) $x+y=2$.

### নমুনা প্রশ্ন — PDF 46–47 (6 questions, own numbering ১–৬; NO key entries)

Printed sub-headings: **বহুনির্বাচনি প্রশ্ন** (১–৪), **সৃজনশীল প্রশ্ন** (৫), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (৬).

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | number of elements of $A\times B$ | 4 options | 46 |
| ২ | MCQ (i, ii, iii type) | statements about $A\cup B=\{a,b,c\}$ | 3 statements, 4 options | 46 |
| ৩ | MCQ (shared stem) | set-builder form of $A=\{6,\ldots,13\}$ | 4 options | 47 |
| ৪ | MCQ (shared stem) | set of primes in $A$ | 4 options | 47 |
| ৫ | creative (ক-খ-গ) | $y=f(x)=\frac{4x-7}{2x-4}$: value, ratio, $f(y)=x$ | 3 | 47 |
| ৬ | short answer | Venn of $(A\cup B)'$; disjoint sets; root of cubic; subsets | 4 (ক–ঘ) | 47 |

Details: Q1 $A=\{2,3,4\}$, $B=\{1,2\}$; options ক) $16$টি খ) $8$টি গ) $6$টি ঘ) $5$টি.
Q2 $A\cup B=\{a,b,c\}$ হলে— $(i)$ $A=\{a,b\}$, $B=\{a,b,c\}$; $(ii)$ $P(A\cup B)$ এর উপাদান সংখ্যা আটটি; $(iii)$ $A$ একটি সসীম সেট;
options ক) $i$ ও $ii$ খ) $i$ ও $iii$ গ) $ii$ ও $iii$ ঘ) $i, ii$ ও $iii$.
Stem for Q3–Q4 (top of PDF 47): $A=\{6,7,8,9,10,11,12,13\}$.
Q3 options ক) $\{x\in N: 6<x<13\}$ খ) $\{x\in N: 6\le x<13\}$ গ) $\{x\in N: 6\le x\le 13\}$ ঘ) $\{x\in N: 6<x\le 13\}$.
Q4 options ক) $\{6,8,10,12\}$ খ) $\{7,9,11,13\}$ গ) $\{7,11,13\}$ ঘ) $\{9,12\}$.
Q5 ক) $f\!\left(-\frac12\right)$; খ) $\dfrac{f(x)+2}{f(x)-1}$; গ) show $f(y)=x$.
Q6 ক) $A$, $B$ subsets of $U$: mark $(A\cup B)'$ in a Venn diagram; খ) $A$, $B$ = sets of prime factors of 10 and 21: show
"$(A\cap B)$ is a disjoint set" (meaning $A\cap B=\varnothing$, so $A$ and $B$ are disjoint); গ) $f(x)=x^3-3x^2+3x-1$, $f(a)=0$, find $a$;
ঘ) subsets of $A=\{a,b,c\}$ and its proper subsets.

---

## Figures in the textbook (what the writers may want to redraw / animate)

| PDF | figure |
|---|---|
| 31 | complement: rectangle $U$, circle $A$, shaded outside ($A^c$) |
| 32 | union $C\cup D$ with elements placed (3, 5 ; 4 ; 6, 8) |
| 32 | intersection $A\cap B$ (two circles, lens shaded) and $A\cap B\cap C$ (three circles, centre shaded) |
| 32 | $P\cap Q$ with elements placed (3, 5 ; 4, 6 ; 2, 8) |
| 35 | Example 14: rectangle $U$, circles $B$, $M$, regions $P$, $Q$, $R$, outside $F$ |
| 37 | country → capital arrow diagram (two ovals) |
| 39 | function arrow diagram $A=\{1,2,3\}\to B=\{3,4,5\}$, arc labelled $f$ |
| 41 | coordinate grid with axes $XOX'$, $YOY'$, point $P(x,y)$, feet $M$, $N$ |
| 42 | graph of $y=2x$ through $(-3,-6)\ldots(3,6)$ on graph paper |

## Misprints / loose statements noticed in the textbook

- PDF 30: heading "সেটের সমতা (Equivalent Set)" — content is about *equal* sets ($A=B$), not equivalent sets.
- PDF 30: "ফাঁকা সেট বা $\varnothing$ যেকোনো সেটের প্রকৃত উপসেট" — true for every non-empty set, not for $\varnothing$ itself; the
  formula "$2^n-1$ proper subsets" is consistent with counting $\varnothing$ as proper and excluding the set itself.
- PDF 44: in $P(B)$ of উদাহরণ ২৫ the subset is printed "$\{0.3\}$" — it should be $\{0,3\}$.
- PDF 45: উদাহরণ ২৫ / অনুশীলনী ২.২ Q13 define $R$ with "$x\in A, y\in A$" (relation on $A$), as in উদাহরণ ২১ — not a misprint, but note that $B$ is not used in part গ.
- Answer key PDF 350, অনুশীলনী ২.১ Q2(ঘ): the key's set-builder form also contains $-7,-8,\ldots$ — wrong (see answers.md).
- Answer key PDF 351, অনুশীলনী ২.২ Q6: key gives $\{(2,4),(2,6)\}$ but with the printed $D=\{4,6,7\}$ the correct relation is
  $\{(2,4),(2,6),(2,7),(5,7)\}$ (see answers.md).
- নমুনা প্রশ্ন ২: statement $(i)$ is not a consequence of the hypothesis; নমুনা প্রশ্ন ৬(খ): "$(A\cap B)$ একটি নিশ্ছেদ সেট" is loose wording for "$A\cap B=\varnothing$".
- অনুশীলনী ২.১ Q12(খ): "শুধু বাংলায় ও ইংরেজিতে পাশ করেছে তাদের সংখ্যা" is ambiguous — give both "only Bangla" ($17$) and "only English" ($20$).
