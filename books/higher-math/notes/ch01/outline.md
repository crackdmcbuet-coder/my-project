# অধ্যায় ১ «সেট ও ফাংশন» — outline (PDF pages 6-42; printed page = PDF page − 5)

The chapter has two halves: **সেট** (theory PDF 6-23, অনুশীলনী ১.১ on PDF 24-27) and **ফাংশন** (theory PDF 27-40,
অনুশীলনী ১.২ on PDF 40-41), followed by one page of **নমুনা প্রশ্ন** (PDF 42). No theorem is called "উপপাদ্য" in this
chapter: results are numbered **প্রতিজ্ঞা ১-৯**, definitions **সংজ্ঞা ১-১১**, examples **উদাহরণ ১-৩৬**. There are no
সম্পাদ্য and no অনুসিদ্ধান্ত. The textbook writes the number sets as plain italic $N, Z, Q, R$.

## (a) THEORY

### Part ১.১ — সেট, উপসেট ও সেটের সমতা (PDF 6-8)

| PDF | item |
|---|---|
| 6 | Chapter title; intro; 12 learning outcomes (সার্বিক/উপসেট/পূরক/শক্তি সেট; সংযোগ, ছেদ, অন্তর; ধর্মাবলির প্রমাণ; সমতুল ও অসীম সেট; সংযোগের শক্তি সেট সূত্র; জীবনভিত্তিক সমস্যা; অন্বয় ও ফাংশন; ডোমেন ও রেঞ্জ; এক-এক, সার্বিক; বিপরীত ফাংশন; লেখচিত্র দিয়ে ফাংশন যাচাই; লেখচিত্র অঙ্কন) |
| 6 | **সেট (Set)**: definition; তালিকা পদ্ধতি (Tabular form) with $S=\{1,4,9,\ldots,100\}$; উপাদান, $x\in A$, $x\notin A$ |
| 7 | সেট গঠন পদ্ধতি (Set builder method): $S=\{x : x,\ 100$ থেকে বড় নয় এমন পূর্ণবর্গ সংখ্যা$\}$ |
| 7 | **কাজ**: (ক) explain why $S$ is a set; (খ) write $S$ another way |
| 7 | **সার্বিক সেট (Universal Set)**: $S=\{x: x$ ধনাত্মক পূর্ণসংখ্যা, $5x\le 16\}$, $T=\{\ldots x^2<20\}$, $P=\{\ldots \sqrt{x}\le 2\}$, $U$ = positive integers; definition |
| 7 | **কয়েকটি বিশেষ সংখ্যা সেট**: $N$, $Z$, $Q=\{x: x=\frac{p}{q}$, $p$ integer, $q$ positive integer$\}$, $R$ |
| 7 | **উপসেট (Subset)**: definition, $A\subseteq B$, $A\nsubseteq B$; $\{2,3\}\subseteq\{2,3,5,7\}$, $\{1,3\}\nsubseteq\{2,3,5,7\}$ |
| 7 | **উদাহরণ ১**: relation among $A$ = positive integers, $B=\{0\}$, $X$ = integers ($A\subseteq X$, $B\subseteq X$, $B\nsubseteq A$) |
| 8 | **কাজ**: $X$ = integers; (ক) three subsets of $X$; (খ) two subsets neither of which is a subset of the other |
| 8 | **ফাঁকা সেট (Empty Set)**: $\varnothing$ or $\{\}$ |
| 8 | **উদাহরণ ২**: $\{x: x\in R,\ x^2<0\}$ is empty |
| 8 | **উদাহরণ ৩**: $F$ = African World Cup winners up to 2014 is empty |
| 8 | **সেট সমতা (Equality of Sets)**: $\{1,2,3,4\}=\{1,2,2,3,4,4,4\}$; $A=B \iff A\subseteq B$ and $B\subseteq A$ |
| 8 | **প্রকৃত উপসেট (Proper Subset)**: $A\subset B \iff A\subseteq B,\ A\ne B$; (ক) $A\subseteq A$; (খ) $\varnothing\subseteq A$ with reason; remark that $\varnothing$ is a proper subset of any set (as printed) |

### Part ১.২ — সেট প্রক্রিয়া, শক্তি সেট ও ভেনচিত্র (PDF 8-11)

| PDF | item |
|---|---|
| 8 | **সেটের অন্তর (Difference of Sets)**: $A\setminus B=\{x: x\in A,\ x\notin B\}$, "A বাদ B", $A\setminus B\subseteq A$ |
| 8 | **উদাহরণ ৪**: $A=\{0,\ldots,9\}$, $B=\{0,2,4,6,8,10\}$, $A\setminus B=\{1,3,5,7,9\}$ |
| 9 | **পূরক সেট (Complementary Set)**: $A'$ or $A^c=U\setminus A$ |
| 9 | **উদাহরণ ৫**: $U$ = integers, $A$ = negative integers, $A'=\{0,1,2,\ldots\}$ |
| 9 | **শক্তি সেট (Power Set)**: $P(A)$; table for $A=\varnothing,\{a\},\{a,b\},\{a,b,c\}$ |
| 9 | **কাজ**: (ক) $U=\{1,\ldots,10\}$, list (১) $A=\{x: 5x>37\}$ (২) $B=\{x: x+5<12\}$ (৩) $C=\{x: 6<2x<17\}$ (৪) $D=\{x: x^2<37\}$; (খ) $U=\{x\in Z^+: 1\le x\le 20\}$, list multiples of 2, 5, 10 as $A,B,C$ and say which of $C\subset A$, $B\subset A$, $C\subset B$ are true; (গ) $P(A)$ for $A=\{a,b,c,d,e\}$ (32 subsets) |
| 9 | **উদাহরণ ৬**: $A=\{a,b\}$, $B=\{b,c\}$: show $P(A)\cup P(B)\subseteq P(A\cup B)$ |
| 10 | **কাজ**: (ক) $A=\{1,2,3\}$, $B=\{1,2\}$, $C=\{2,3\}$, $D=\{1,3\}$: show $P(A)=\{A,B,C,D,\{1\},\{2\},\{3\},\varnothing\}$; (খ) $A=\{1,2\}$, $B=\{2,5\}$: show (১) $P(A)\cap P(B)=P(A\cap B)$, (২) $P(A)\cup P(B)\ne P(A\cup B)$ |
| 10 | **ভেনচিত্র (Venn Diagram)**: John Venn (1834-1923) |
| 10 | **উদাহরণ ৭**: Venn picture of $A'$ (shaded circle $A$ inside rectangle $U$) |
| 10 | **সেটের সংযোগ (Union)**: $A\cup B=\{x: x\in A$ অথবা $x\in B\}$ |
| 10 | **সেটের ছেদ (Intersection)**: $A\cap B=\{x: x\in A$ এবং $x\in B\}$ |
| 10 | **উদাহরণ ৮**: $U=\{0,\ldots,9\}$, $A$ = primes, $B$ = odd numbers: $A\cup B$, $A\cap B$, $A'$, $B'$, $A'\cup B'$, $A'\cap B'$, $(A\cap B)'$, $(A\cup B)'$ |
| 11 | **কাজ**: show the sets of উদাহরণ ৮ in Venn diagrams |
| 11 | **নিশ্ছেদ সেট (Disjoint Set)**: $A\cap B=\varnothing$ |
| 11 | **উদাহরণ ৯**: positive integers and negative integers are disjoint |
| 11 | **উদাহরণ ১০**: $A=\{x\in R: 0\le x\le 2\}$, $B=\{x\in N: 0\le x\le 2\}$: $B\subseteq A$, $A\cup B=A$, $A\cap B=B=\{1,2\}$ |
| 11 | **উদাহরণ ১১**: $A=\{x\in R: 1\le x\le 2\}$, $B=\{x\in R: 0<x<1\}$: union $\{0<x\le 2\}$, disjoint |
| 11 | **কার্তেসীয় গুণজসেট (Cartesian Product Set)**: $A\times B=\{(x,y): x\in A,\ y\in B\}$ |
| 11 | **উদাহরণ ১২**: $A=\{1,2\}$, $B=\{a,b,c\}$, six ordered pairs |

### Part ১.৩ — সেট প্রক্রিয়ার প্রতিজ্ঞা ও প্রমাণ (PDF 11-15)

| PDF | item |
|---|---|
| 11-12 | **সেট প্রক্রিয়ার কতিপয় প্রতিজ্ঞা** ($A,B,C\subseteq U$): (ক) বিনিময়বিধি $A\cup B=B\cup A$, $A\cap B=B\cap A$; (খ) সংযোগবিধি; (গ) বণ্টনবিধি $A\cup(B\cap C)=(A\cup B)\cap(A\cup C)$, $A\cap(B\cup C)=(A\cap B)\cup(A\cap C)$; (ঘ) ডি মরগ্যানের সূত্র; (ঙ) অন্যান্য সূত্র (১)-(৯): $A\cup A=A$, $A\cap A=A$; $A\cup\varnothing=A$, $A\cap\varnothing=\varnothing$; $A\cup U=U$, $A\cap U=A$; $A\subseteq B\Rightarrow B'\subseteq A'$; $A\subseteq B\Rightarrow A\cup B=B$; $A\subseteq B\Rightarrow A\cap B=A$; $A\subseteq A\cup B$; $A\cap B\subseteq A$; $A\setminus B=A\cap B'$ |
| 12 | **বিনিময়বিধির যাচাইকরণ**: two Venn diagrams (shaded union, shaded intersection) + numeric check with $A=\{1,2,4\}$, $B=\{2,3,5\}$ |
| 12-13 | **সংযোগবিধির যাচাইকরণ**: two three-circle Venn diagrams + check with $A=\{a,b,c,d\}$, $B=\{b,c,f\}$, $C=\{c,d,g\}$ |
| 13 | **কাজ**: verify the বণ্টনবিধি with $A=\{1,2,3,6\}$, $B=\{2,3,4,5\}$, $C=\{3,5,6,7\}$, also by Venn diagram |
| 13 | দ্রষ্টব্য: union and intersection are each distributive over the other |
| 13 | **প্রতিজ্ঞা ১ (ডি মরগ্যানের সূত্র)**: (ক) $(A\cup B)'=A'\cap B'$ — element proof given; (খ) $(A\cap B)'=A'\cup B'$ — "নিজে করো" |
| 13-14 | **প্রতিজ্ঞা ২**: $A\setminus B=A\cap B'$ — proof given |
| 14 | **প্রতিজ্ঞা ৩**: (ক) $A\times(B\cap C)=(A\times B)\cap(A\times C)$ — proof given; (খ) $A\times(B\cup C)=(A\times B)\cup(A\times C)$ — "নিজে করো" |
| 14-15 | **সেট প্রক্রিয়াসংক্রান্ত আরও কতিপয় প্রতিজ্ঞা**: (ক) $A\subseteq A$; (খ) $\varnothing\subseteq A$; (গ) $A=B\iff A\subseteq B$ and $B\subseteq A$; (ঘ) $A\subseteq\varnothing\Rightarrow A=\varnothing$; (ঙ) $A\subseteq B$, $B\subseteq C\Rightarrow A\subseteq C$; (চ) $A\cap B\subseteq A$, $A\cap B\subseteq B$; (ছ) $A\subseteq A\cup B$, $B\subseteq A\cup B$. Proofs given only for (ঘ) and (ছ); the others "নিজে করো" |
| 15 | **কাজ** (all sets $\subseteq U$): (ক) show $A\cap(B\cap C)=(A\cap B)\cap(A\cap C)$; (খ) show $A\subset B$ iff any one of (১) $A\cap B=A$ (২) $A\cup B=B$ (৩) $B'\subset A'$ (৪) $A\cap B'=\varnothing$ (৫) $B\cup A'=U$; (গ) show (১) $A\setminus B\subset A\cup B$ (২) $A'\setminus B'=B\setminus A$ (৩) $A\setminus B\subset A$ (৪) $A\subset B\Rightarrow A\cup(B\setminus A)=B$ (৫) $A\cap B=\varnothing\Rightarrow A\subset B'$, $A\cap B'=A$, $A\cup B'=B'$; (ঘ) show (১) $(A\cap B)'=A'\cup B'$ (২) $(A\cup B\cup C)'=A'\cap B'\cap C'$ (৩) $(A\cap B\cap C)'=A'\cup B'\cup C'$ |

### Part ১.৪ — সমতুল সেট, সান্ত ও অনন্ত সেট (PDF 16-20)

| PDF | item |
|---|---|
| 16 | **এক-এক মিল (One-One Correspondence)**: three people $\{a,b,c\}$ and ages $\{30,40,50\}$; **সংজ্ঞা ১**; notation $A\leftrightarrow B$, $x\leftrightarrow y$ |
| 16 | **সমতুল সেট (Equivalent Set)**: arrow diagram $\{1,2,3\}\leftrightarrow\{a,b,c\}$; **সংজ্ঞা ২**, notation $A\sim B$; properties (ক) $A\sim A$ (খ) $A\sim B\Rightarrow B\sim A$ (গ) $A\sim B$, $B\sim C\Rightarrow A\sim C$ |
| 16-17 | **উদাহরণ ১৩**: $\{1,2,\ldots,n\}\sim\{1,3,5,\ldots,2n-1\}$ with diagram; মন্তব্য $k\leftrightarrow 2k-1$ |
| 17 | **উদাহরণ ১৪**: $N\sim\{2,4,6,\ldots\}$ with diagram; মন্তব্য $n\leftrightarrow 2n$ |
| 17 | দ্রষ্টব্য: $\varnothing\sim\varnothing$ |
| 17 | **প্রতিজ্ঞা ৪**: $A\sim A$ — proof + diagram |
| 17 | **প্রতিজ্ঞা ৫**: $A\sim B$ and $B\sim C\Rightarrow A\sim C$ — proof |
| 17-18 | **ব্যবধি (Interval)**: (ক) খোলা $(a,b)$; (খ) বদ্ধ $[a,b]$; (গ) খোলা-বদ্ধ $(a,b]$ and বদ্ধ-খোলা $[a,b)$ |
| 18 | **সান্ত ও অনন্ত সেট (Finite and Infinite Sets)**: counting $A=\{15,\ldots,22\}$ by matching with $\{1,\ldots,8\}$ (diagram); **সংজ্ঞা ৩**; (ক) $\varnothing$ finite, 0 members; (খ) $A\sim J_m=\{1,2,\ldots,m\}\Rightarrow$ finite with $m$ members; (গ) notation $n(A)$ |
| 18 | দ্রষ্টব্য (ক) $J_1,J_2,J_3$, $n(J_m)=m$; (খ) $n(A)$ only for finite sets; (গ) equivalent sets: one finite $\Rightarrow$ the other finite, $n(A)=n(B)$ |
| 18 | **প্রতিজ্ঞা ৬**: $A$ finite, $B$ a proper subset of $A\Rightarrow B$ finite and $n(B)<n(A)$ (stated without proof) |
| 18 | **প্রতিজ্ঞা ৭**: $A$ is infinite iff $A$ is equivalent to one of its proper subsets (stated without proof) |
| 19 | দ্রষ্টব্য: $N$ is an infinite set |
| 19 | **সান্ত সেটের উপাদান সংখ্যা**: $n(A)=p$, $n(B)=q$, $A\cap B=\varnothing$; diagram showing $A\cup B\sim J_{p+q}$ |
| 19 | **প্রতিজ্ঞা ৮**: disjoint finite sets: $n(A\cup B)=n(A)+n(B)$; extension to three and four pairwise disjoint sets |
| 19-20 | **প্রতিজ্ঞা ৯**: $n(A\cup B)=n(A)+n(B)-n(A\cap B)$ — proof via the disjoint pieces $A\setminus B$, $A\cap B$, $B\setminus A$ (Venn diagram) |
| 20 | **কাজ**: (ক) all possible one-one correspondences for (১) $A=\{a,b\}$, $B=\{1,2\}$ (২) $A=\{a,b,c\}$, $B=\{a,b,c\}$; (খ) for each correspondence of (ক) list $F=\{(x,y): x\in A,\ y\in B,\ x\leftrightarrow y\}$; (গ) $A=\{a,b,c,d\}$, $B=\{1,2,3,4\}$: a subset $F$ of $A\times B$ giving a one-one correspondence with $a\leftrightarrow 3$; (ঘ) show $\{1,2,\ldots,n\}\sim\{1,2,2^2,\ldots,2^{n-1}\}$; (ঙ) show $S=\{3^n: n=0$ or $n\in N\}\sim N$; (চ) a proper subset of that $S$ equivalent to $S$; (ছ) show the set of odd natural numbers is infinite |

### Part ১.৫ — বাস্তব সমস্যা সমাধানে সেট (PDF 20-23)

| PDF | item |
|---|---|
| 20 | **বাস্তব সমস্যা সমাধানে সেট**: Venn diagrams with the number of elements written in each region |
| 20-21 | **উদাহরণ ১৫**: 50 people, 35 English, 25 both, everyone at least one: Bangla $=40$, only Bangla $=15$ (Venn diagram) |
| 21-22 | **উদাহরণ ১৬**: 35 girls, দৌড়/সাঁতার/নাচ, three-circle Venn with $x$, $2x$, $y$: (ক) diagram (খ) $x=6$ (গ) set $J\cap D\cap S'$ (ঘ) $y=2$ |
| 22-23 | **উদাহরণ ১৭**: 24 students, 18 basketball, 12 volleyball, $n(B\cap V)=x$: (ক) $n(B\cup V)=30-x$ (খ) least $x=6$ (গ) greatest $x=12$ (Venn diagram) |
| 23 | **কাজ**: (ক) 30 students, 20 football, 15 chess, all at least one — both? (খ) 50 Bangla, 20 English, 10 both — at least one? (গ) 100 students: French 42, German 30, Spanish 28, F&S 10, G&S 8, G&F 5, all three 3 — (১) none (২) exactly one (৩) exactly two; (ঘ) 50 students: Biology 29, Higher Math 24, both 11 — neither? |

### Part ১.৬ — অন্বয় ও ফাংশন (PDF 27-29)

| PDF | item |
|---|---|
| 27 | Heading **ফাংশন (Function)**; **অন্বয় (Relation)**: everyday relations |
| 27 | **উদাহরণ ১৮**: $A=\{0,1,2,3\}$, the relation $x<y$ as $S\subset A\times A$ (six pairs) |
| 27-28 | **উদাহরণ ১৯**: family $F=\{a,\ldots,f\}$, "brother of" relation $B=\{(c,d),(c,e),(d,c),(d,e)\}$ |
| 28 | **সংজ্ঞা ৪ (অন্বয়)**: any subset $R\subseteq X\times Y$ of non-empty sets |
| 28 | **কাজ**: describe "x is the square of y" on $Z$ as a set of ordered pairs |
| 28 | **ফাংশন (Function)**; **উদাহরণ ২০**: $p=2\pi r$, $p=f(r)$; function as a relation $\{(r,p)\}$ |
| 28 | **সংজ্ঞা ৫ (ফাংশন)**; **সংজ্ঞা ৬ (ডোমেন ও কোডোমেন)** $f: X\to Y$; **সংজ্ঞা ৭ (প্রতিবিম্ব/ইমেজ ও প্রাক প্রতিবিম্ব)** $y=f(x)$; **সংজ্ঞা ৮ (রেঞ্জ)** রেঞ্জ $f=\{f(x): x\in X\}\subseteq Y$ |
| 29 | **উদাহরণ ২১**: $f: x\to 2x+1$, $x\in Z$; ডোম $f=Z$, রেঞ্জ = odd integers |
| 29 | **উদাহরণ ২২**: $F=\{(0,0),(1,1),(-1,1),(2,4),(-2,4),(3,9),(-3,9)\}$; ডোম, রেঞ্জ $\{0,1,4,9\}$, $F(x)=x^2$; rule: a set of ordered pairs is a function only when different pairs have different first components |
| 29 | **উদাহরণ ২৩**: the same $F$ as two arrow diagrams (onto its range $B$; into a larger codomain $Y=\{0,\ldots,9\}$) |

### Part ১.৭ — বিপরীত ফাংশন ও ফাংশনের ডোমেন-রেঞ্জ নির্ণয় (PDF 29-32)

| PDF | item |
|---|---|
| 29-30 | **বিপরীত ফাংশন (Inverse Function)**: three arrow diagrams $A\to B$, $A\to C$, $A\to D$: (ক) one-one but not onto; (খ) onto but not one-one; (গ) one-one and onto, so an inverse exists |
| 30 | **সংজ্ঞা ৯ (বিপরীত ফাংশন)**: $f: A\to B$ one-one and onto, $g(b)=a\iff f(a)=b$, $g=f^{-1}$; for the third diagram $f^{-1}(1)=b$, $f^{-1}(2)=a$, $f^{-1}(3)=c$ |
| 30 | **উদাহরণ ২৪**: $A=\{2,3,5,7\}$, $B=\{1,2,4,7,10\}$, divisibility relation $D=\{(2,2),(2,4),(2,10),(5,10),(7,7)\}$ with diagram |
| 30 | **উদাহরণ ২৫**: $L=\{(x,y): x,y\in R,\ x<y\}$ |
| 30-31 | **উদাহরণ ২৬**: four arrow diagrams $X\to Y$; which relation is not a function (the first: $2\to 4$, $2\to 5$, $3\to 4$, $3\to 5$) |
| 31 | **উদাহরণ ২৭**: $f: x\to 2x^2+1$, domain $\{1,2,3\}$, range $\{3,9,19\}$ |
| 31 | **উদাহরণ ২৮**: $f: x\to mx+c$, $f(2)=7$, $f(4)=-1$: (ক) $m=-4$, $c=15$ (খ) $f(5)=-5$ (গ) preimage of 3 is 3 |
| 31 | **কাজ**: is $F=\{(-2,4),(-1,1),(0,0),(1,1),(2,4)\}$ a function? domain, range, a formula |
| 31 | মন্তব্য: a function is fixed by its domain and rule; when the domain is not stated, take every $x$ for which $F(x)$ is defined |
| 31-32 | **উদাহরণ ২৯**: $F(x)=\sqrt{1-x}$: ডোম $F=\{x\in R: x\le 1\}$; $F(-3)=2$, $F(0)=1$, $F(\frac12)=\frac{1}{\sqrt2}$, $F(1)=0$, $F(2)$ undefined |
| 32 | **কাজ**: (ক) four arrow diagrams — which relation is not a function, with reason (read the diagrams on the page); (খ) $f: x\to 4x+2$, domain $D=\{-1,3,5\}$ — range; (গ) $A=\{-2,-1,0,1,2\}$, list $S$, decide which are functions, give ডোম $S$ and রেঞ্জ $S$ for (১) $x+y=1$ (২) $x-y=1$ (৩) $y=x^2$ (৪) $y^2=x$; (ঘ) $F(x)=2x-1$: (১) $F(-2)$, $F(0)$, $F(2)$ (২) $F\left(\frac{a+1}{2}\right)$ (৩) $x$ when $F(x)=5$ (৪) $x$ when $F(x)=y$ |

### Part ১.৮ — এক-এক ফাংশন ও সার্বিক ফাংশন (PDF 32-35)

| PDF | item |
|---|---|
| 32-33 | **এক-এক ফাংশন (One-One Function)**: diagram $1\to 3$, $2\to 4$, $3\to 7$; **সংজ্ঞা ১০**: $x_1\ne x_2\Rightarrow f(x_1)\ne f(x_2)$; working test $f(x_1)=f(x_2)\Rightarrow x_1=x_2$ |
| 33 | **উদাহরণ ৩০**: $f(x)=3x+5$, $x\in R$ is one-one |
| 33 | **উদাহরণ ৩১**: $F: R\to R$, $F(x)=x^2$ is not one-one ($F(-1)=F(1)$) |
| 33 | দ্রষ্টব্য: the inverse relation of a function need not be a function |
| 33 | **উদাহরণ ৩২**: $f(x)=\dfrac{x}{x-2}$, $x\ne 2$: (ক) $f(5)=\dfrac53$ (খ) $f^{-1}(2)=4$ |
| 33-34 | **উদাহরণ ৩৩**: $f(x)=3x+1$, $0\le x\le 2$: (ক) range $\{y: 1\le y\le 7\}$ (খ) one-one (গ) $f^{-1}: x\to\frac13(x-1)$, $1\le x\le 7$; graph of $f$ and $f^{-1}$ on one grid |
| 34 | **সার্বিক ফাংশন (Onto Function)**: diagram $A=\{1,2,3\}\to B=\{5,7,9\}$; **সংজ্ঞা ১১**: for every $b\in B$ there is $a\in A$ with $f(a)=b$, i.e. $B$ = রেঞ্জ $f$ |
| 34-35 | **উদাহরণ ৩৪**: $f(x)=x+5$, $g(x)=x-5$ on $R$: show $g=f^{-1}$ (one-one, onto, then the inverse) |
| 35 | **কাজ**: (ক) find $f^{-1}$ if it exists: (১) $f(x)=\dfrac{3}{x-1}$, $x\ne 1$ (২) $f(x)=\dfrac{2x}{x-2}$, $x\ne 2$ (৩) $f: x\to\dfrac{2x+3}{2x-1}$, $x\ne\dfrac12$; (খ) $f(x)=\dfrac{4x-9}{x-2}$, $x\ne 2$: (১) $f^{-1}(-1)$ and $f^{-1}(1)$ (২) $x$ with $4f^{-1}(x)=x$; (গ) $f(x)=\dfrac{2x+2}{x-1}$, $x\ne 1$: (১) $f^{-1}(3)$ (২) $f^{-1}(p)=kp$, express $k$ in terms of $p$; (ঘ) is $F$ a function, its domain and range, is it one-one: (১) $\{(x,y)\in R^2: y=x\}$ (২) $y=x^2$ (৩) $y^2=x$ (৪) $y=\sqrt{x}$; (ঙ) $f:\{-2,-1,0,1,2\}\to\{-8,-1,0,1,8\}$, $f(x)=x^3$: one-one and onto; (চ) $f:\{1,2,3,4\}\to R$, $f(x)=2x+1$: one-one but not onto |

### Part ১.৯ — অন্বয় ও ফাংশনের লেখচিত্র (PDF 36-40)

| PDF | item |
|---|---|
| 36 | **অন্বয় ও ফাংশনের লেখচিত্র**: axes $XOX'$, $YOY'$, মূলবিন্দু $O$; method: table of values on $a\le x\le b$, plot, join |
| 36 | **সরলরৈখিক ফাংশন**: $f(x)=mx+b$, slope $m$, y-intercept $b$; worked case $f(x)=3x+2$ with table $x=-2,\ldots,2$, $y=-4,-1,2,5,8$ and graph |
| 36-37 | **দ্বিঘাত ফাংশন (Quadratic Function)**: $y=ax^2+bx+c$, $a\ne 0$; worked case $y=x^2-4x-1$, table $x=-1,\ldots,5$, $y=4,-1,-4,-5,-4,-1,4$, graph; properties (ক) parabola-shaped (খ) symmetric about a line parallel to the y-axis (or the y-axis) (গ) least or greatest value at one point |
| 37 | **বৃত্তের লেখচিত্র**: $S=\{(x,y): (x-p)^2+(y-q)^2=r^2\}$ is a circle, centre $(p,q)$, radius $r$; মন্তব্য on plotting many points versus using a compass |
| 37-38 | **উদাহরণ ৩৫**: $S=\{(x,y): x^2+y^2=16\}$, circle with centre $(0,0)$, radius 4, graph |
| 38 | **কাজ**: (ক) express $y$ as a function of $x$: (১) $y-2=3(x-5)$ (২) $y-5=-2(x+1)$ (৩) $y-2=\frac12(x+3)$ (৪) $y-5=\frac43(x-3)$; (খ) draw the graphs of (১) $y=3x-1$ (২) $x+y=3$ (৩) $x^2+y^2=9$ (৪) $y=\frac13x+1$ |
| 38-40 | **উদাহরণ ৩৬**: $f: x\to\dfrac{2x-1}{2x+3}$: (ক) $f\left(-\frac13\right)=-\frac57$ (খ) one-one, ডোম $f=R\setminus\{-\frac32\}$ (গ) $f^{-1}(x)=\dfrac{1+3x}{2(1-x)}$, and $2f^{-1}(x)=x$ gives $x=-1$ |

## (b) EXERCISES

### অনুশীলনী ১.১ — PDF 24-27 — 30 questions, no printed answers

A shared stem is printed before Q2: "প্রত্যেক $n\in N$ এর জন্য $A_n=\{n,2n,3n,\ldots\}$ হলে (২-৪) নং প্রশ্নের উত্তর দাও".

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 24 | MCQ (i/ii/iii statements) | subsets $4^n$; definition of $Q$; open interval | 0 |
| 2 | 24 | MCQ | $A_1\cap A_2$ | 0 |
| 3 | 24 | MCQ | $A_3\cap A_6$ | 0 |
| 4 | 24 | MCQ | $A_2\cap A_3$ | 0 |
| 5 | 24 | short | list odd/prime sets in $U=\{1,\ldots,20\}$ | 4 (ক-ঘ) |
| 6 | 24 | short, needs Venn figure | $3x$, $x$, $2x+8$ with $n(A)=n(B)$ | 3 (ক-গ) |
| 7 | 24 | short | $n(A\cap B)$, $n(A'\cup B)$, positive integers | 0 (two values) |
| 8 | 24 | short | $n(A\cap B)$, $n(A'\cap B')$, even integers | 0 (two values) |
| 9 | 25 | proof | $A\setminus A=\varnothing$; $A\setminus(A\setminus A)=A$ | 2 (ক-খ) |
| 10 | 25 | proof | $A\times(B\cup C)=(A\times B)\cup(A\times C)$ | 0 |
| 11 | 25 | proof | $A\subset B$, $C\subset D\Rightarrow A\times C\subset B\times D$ | 0 |
| 12 | 25 | proof | $\{1,\ldots,n\}\sim\{1,2,2^2,\ldots,2^{n-1}\}$ | 0 |
| 13 | 25 | proof | set of square numbers is infinite | 0 |
| 14 | 25 | proof | disjoint sets: $n(A\cup B)=p+q$ | 0 |
| 15 | 25 | proof | three-set inclusion-exclusion formula | 0 |
| 16 | 25 | short | verify three relations; find $(A\cap B)\cup(A\cap B')$ | 2 (ক with i-iii, খ) |
| 17 | 25 | word problem | 30 students, three subjects, none? | 0 |
| 18 | 25 | short, needs Venn figure | three circles in a row: $8,x,6,4,y$ | 3 (ক-গ) |
| 19 | 25-26 | short, needs Venn figure | three-circle Venn, $n(U)=50$, find $x$ | 3 (ক-গ) |
| 20 | 26 | short + diagram | Venn diagram for $A\cap B=\varnothing$, $A\cap C=\varnothing$, $C\subset B$ | 0 |
| 21 | 26 | short | real intervals $A=(2,5]$, $B=[1,3)$ | 3 (ক-গ) |
| 22 | 26 | short | intervals inside $U=\{x<10\}$ | 4 (ক-ঘ) |
| 23 | 26 | short | find $A\cup B$, verify subset relations | 2 (ক-খ) |
| 24 | 26 | short | find $A\cap B$, verify subset relations | 2 (ক-খ) |
| 25 | 26 | word problem | three magazines, percentages | 2 (ক-খ) |
| 26 | 27 | creative (ক-খ-গ) | $A$ from a quadratic; $P(B\cap C)$; Cartesian product law | 3 (ক-গ) |
| 27 | 27 | creative / word problem (ক-খ-গ) | 100 students, three games, 7 none | 3 (ক-গ; গ asks two things) |
| 28 | 27 | short | $P(\varnothing)$ and $P(\{\varnothing\})$ | 0 (two sets) |
| 29 | 27 | discussion (printed in red) | village mason paradox | 0 |
| 30 | 27 | discussion | $A=\{x: x\notin A\}$, Russell-type paradox | 0 |

### অনুশীলনী ১.২ — PDF 40-41 — 12 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 40 | MCQ | $F(x)=\sqrt{x-1}$, find $F(10)$ | 0 |
| 2 | 40 | MCQ (i/ii/iii statements) | half circle $x^2+y^2=25$, $x\ge 0$ | 0 |
| 3 | 40 | MCQ | solve $\sqrt{x-1}=2$ | 0 |
| 4 | 40 | short (long) | five relations: domain, range, inverse, function?, one-one? | 5 (ক-ঙ), each with tasks (i)-(iii) |
| 5 | 40-41 | short | $F(x)=\sqrt{x-1}$: values and solving | 4 (ক-ঘ) |
| 6 | 41 | short / proof | $F(x)=x^3$: domain, range, one-one, inverse | 4 (ক-ঘ) |
| 7 | 41 | proof | one-one and onto: $ax+b$; $\sqrt{1-x^2}$ on $[0,1]$ | 2 (ক-খ) |
| 8 | 41 | proof / short | show $g=f^{-1}$; find $f^{-1}$ of $5x-4$ | 2 (ক-খ) |
| 9 | 41 | graph | four linear relations: draw, decide function | 4 (ক-ঘ) |
| 10 | 41 | graph | circle and parabola: draw, decide function | 2 (ক-খ) |
| 11 | 41 | creative (ক-খ-গ) | $F(x)=2x-1$: values, one-one, table and graph | 3 (ক-গ) |
| 12 | 41 | creative (ক-খ-গ) | $f(x)=3x+3$, $g(x)=\frac{x-3}{3}$: $g^{-1}(-3)$, onto, $g=f^{-1}$ | 3 (ক-গ) |

### নমুনা প্রশ্ন — PDF 42 — 6 questions, no printed answers

Sub-headings as printed: **বহুনির্বাচনি প্রশ্ন** (Q1-4), **সৃজনশীল প্রশ্ন** (Q5), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (Q6).
Shared stem printed before Q3: "$F(x)=-\sqrt{x-4}$ — উপরের তথ্যের আলোকে ৩ নং ও ৪ নং প্রশ্নের উত্তর দাও".

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 42 | MCQ | domain of $F(x)=\sqrt{x-1}$ | 0 |
| 2 | 42 | MCQ (i/ii/iii statements) | range, inverse, function for a five-pair $S$ | 0 |
| 3 | 42 | MCQ | $F(x)=-2$, find $x$ | 0 |
| 4 | 42 | MCQ | value of $F(a^2+4)$ | 0 |
| 5 | 42 | creative (ক-খ-গ) | $f(x)=\sqrt{x-4}$: domain, one-one, inverse by graph | 3 (ক-গ) |
| 6 | 42 | short answer | inverse relation; $F^{-1}$ of $x^2$; graph of a line; one-one | 4 (ক-ঘ) |

## Things to watch

- Q6, Q18, Q19 of অনুশীলনী ১.১ depend on Venn figures printed on PDF 24, 25 and 26. Q19's statement is on PDF 25 but
  its figure and sub-parts are on PDF 26.
- অনুশীলনী ১.১ Q1 (ii) prints $Q=\{\frac{p}{q}: p,q\in Z\}$ with no condition $q\ne 0$ (the theory on PDF 7 requires $q$ to
  be a positive integer), so statement (ii) is not correct as printed.
- অনুশীলনী ১.১ Q8: $U$ is "জোড় পূর্ণসংখ্যা" (even integers, so negatives and 0 are included); Q7 uses positive integers.
- অনুশীলনী ১.১ Q21 gives no universal set; take $U=R$.
- অনুশীলনী ১.১ Q10 is the same statement as প্রতিজ্ঞা ৩ (খ) and as Q26 (গ); Q12 is the same as কাজ (ঘ) on PDF 20; Q14 is প্রতিজ্ঞা ৮.
- নমুনা প্রশ্ন Q6 (ক) prints a lowercase "$s^{-1}$" for $S^{-1}$. Q6 (খ) asks for $F^{-1}(x)$ of $F(x)=x^2$ on $R$, which is
  not one-one, so only the inverse relation exists.
- PDF 8 says "ফাঁকা সেট … যেকোনো সেটের প্রকৃত উপসেট"; this fails for $\varnothing$ itself.
- PDF 15 কাজ (ক) is printed as $A\cap(B\cap C)=(A\cap B)\cap(A\cap C)$ (true, but not the distributive law).
- উদাহরণ ৩৩ (ক) prints the range as "রেঞ্জ $f : R=\{y: 1\le y\le 7\}$" (here $R$ is a name for the range, not the real numbers);
  its part (খ) argument is terse.
