# অধ্যায় ১০ «দ্বিপদী বিস্তৃতি (Binomial Expansion)» — outline

PDF pages 228-243 (printed pages 223-238). Chapter 11 starts on PDF 244.
The chapter has two big un-numbered theory headings (`দ্বিপদী $(1+y)^n$ এর বিস্তৃতি`, `$(x+y)^n$ দ্বিপদী এর বিস্তৃতি`), a few
bold minor headings, **no উপপাদ্য N, no অনুসিদ্ধান্ত, no সম্পাদ্য**, 10 worked examples (উদাহরণ ১-১০), 3 কাজ boxes, two
exercises (অনুশীলনী ১০.১, অনুশীলনী ১০.২) and a closing **নমুনা প্রশ্ন** section. The only "figure" is the zig-zag diagram
of Pascal's rule on PDF 230; everything else is tables / number triangles.
The textbook prints no answers for any exercise (see answers.md).

## (a) THEORY

### PDF 228 (printed 223)
- Chapter title **দ্বিপদী বিস্তৃতি (Binomial Expansion)**; intro paragraph: for powers above 3 direct multiplication is
  laborious; a formula for any অঋণাত্মক পূর্ণসাংখ্যিক ঘাত will be derived; at this level the power stays within
  $n \le 8$; a triangle called প্যাসকেলের ত্রিভুজ (Pascal's triangle) will be used. (The last sentence of the intro is
  printed incomplete: "দ্বিপদী রাশির ঘাত ধনাত্মক বা ঋণাত্মক পূর্ণসংখ্যা" — ignore.)
- Learning goals (5 bullets): দ্বিপদী বিস্তৃতি বর্ণনা; প্যাসকেল ত্রিভুজ বর্ণনা; স্বাভাবিক সংখ্যার ঘাতের জন্য দ্বিপদী বিস্তৃতি
  বর্ণনা; $n!$ ও ${}^nC_r$ এর মান নির্ণয়; দ্বিপদী বিস্তৃতি ব্যবহার করে গাণিতিক সমস্যা সমাধান।
- Heading **দ্বিপদী $(1+y)^n$ এর বিস্তৃতি**:
  - Definition: দ্বিপদী রাশি (Binomials) = an algebraic expression made of two terms; examples
    $a+b,\ x-y,\ 1+x,\ 1-x^2,\ a^2-b^2$.
  - Repeated multiplication of $(1+y)$: $(1+y)^2=(1+y)(1+y)=1+2y+y^2$;
    $(1+y)^3=(1+y)(1+y)^2=(1+y)(1+2y+y^2)=1+3y+3y^2+y^3$.

### PDF 229 (printed 224)
- Long multiplication gets longer as the power grows → need an easy method for $(1+y)^n$, $n=0,1,2,3,4,\ldots$
  (non-negative values only in this part).
- **Table 1** (columns: $n$ এর মান | $(1+y)^n$ | প্যাসকেল ত্রিভুজ | পদসংখ্যা) for $n=0\ldots5$:
  $1$; $1+y$; $1+2y+y^2$; $1+3y+3y^2+y^3$; $1+4y+6y^2+4y^3+y^4$; $1+5y+10y^2+10y^3+5y^4+y^5$; পদসংখ্যা $1,2,3,4,5,6$.
- Two conclusions: ক) the expansion of $(1+y)^n$ has $(n+1)$ terms (one more than the power);
  খ) the power of $y$ rises from $0$ through $1,2,3,\ldots$ up to $n$.
- Bold heading **দ্বিপদী সহগ**: the coefficients of the powers of $y$ are called দ্বিপদী সহগ (coefficient); the
  leading $1$ is to be regarded as a coefficient too.
- **Table 2** — the coefficients arranged as a triangle for $n=0\ldots5$: `1` / `1 1` / `1 2 1` / `1 3 3 1` /
  `1 4 6 4 1` / `1 5 10 10 5 1`.
- Name: first used by Blaise Pascal → প্যাসকেলের ত্রিভুজ (Pascal's triangle); it gives the coefficients easily.

### PDF 230 (printed 225)
- Bold heading **প্যাসকেলের ত্রিভুজের ব্যবহার**: $1$ at the left and right ends; every inner number = sum of the two
  numbers just above it.
- **Figure (zig-zag diagram):** row $n=5 \to\ 1\ 5\ 10\ 10\ 5\ 1$ above, row $n=6 \to\ 1\ 6\ 15\ 20\ 15\ 6\ 1$ below,
  slanted lines joining each pair of upper neighbours to the number below them ($1+5=6$, $5+10=15$, $10+10=20$, …).
- Results: $(1+y)^5=1+5y+10y^2+10y^3+5y^4+y^5$; $(1+y)^6=1+6y+15y^2+20y^3+15y^4+6y^5+y^6$;
  $(1+y)^7=1+7y+21y^2+35y^3+35y^4+21y^5+7y^6+y^7$.
- **কাজ box (PDF 230):** find $(1+y)^8$, $(1+y)^9$, $(1+y)^{10}$ using the expansions above.
- Weakness of the method: to get $(1+y)^5$ one needs $(1+y)^4$; each coefficient needs the two above it → want a direct
  way. Coefficients depend on the power $n$ and on the position of the term.
- New symbol $\dbinom{n}{r}$: $n$ = power, $r$ related to the position of the term. Illustration $n=4$: 5 terms
  $T_1,T_2,T_3,T_4,T_5$; coefficients $1,4,6,4,1$; with the new symbol
  $\binom40,\binom41,\binom42,\binom43,\binom44$.

### PDF 231 (printed 226)
- Values: $\binom40=1$, $\binom41=\frac41=4$, $\binom42=\frac{4\times3}{1\times2}=6$,
  $\binom43=\frac{4\times3\times2}{1\times2\times3}=4$, $\binom44=\frac{4\times3\times2\times1}{1\times2\times3\times4}=1$.
- **Table 3** — Pascal's triangle written with the new symbol for $n=1\ldots5$ (row $n$: $\binom n0,\binom n1,\ldots,\binom nn$).
- Reading the table: third term ($T_{2+1}$) of $(1+y)^4$ has coefficient $\binom42$; third ($T_{2+1}$) and fourth
  ($T_{3+1}$) terms of $(1+y)^5$ have coefficients $\binom52$ and $\binom53$.
  **In general the $(r+1)$-th term $T_{r+1}$ of $(1+y)^n$ has coefficient $\binom nr$.**
- From the two slanted sides of the triangle: $\binom10=\binom20=\binom30=\cdots=\binom n0=1$;
  $\binom11=1,\ \binom21=2,\ \binom31=3,\ \ldots,\ \binom n1=n$.
- With $n=5$: $\binom50=1,\ \binom51=5,\ \binom52=\frac{5\times4}{1\times2}=10,\ \binom53=\frac{5\times4\times3}{1\times2\times3}=10,\
  \binom54=\frac{5\times4\times3\times2}{1\times2\times3\times4}=5$.

### PDF 232 (printed 227)
- $\binom55=\frac{5\times4\times3\times2\times1}{1\times2\times3\times4\times5}=1$.
- Pattern: $\binom53=\dfrac{5\times(5-1)\times(5-2)}{1\times2\times3}$,
  $\binom64=\dfrac{6\times(6-1)\times(6-2)\times(6-3)}{1\times2\times3\times4}$.
- **General rule:** $\binom n0=1,\ \binom nn=1$,
  $\dbinom nr=\dfrac{n\times(n-1)\times(n-2)\cdots(n-r+1)}{1\times2\times3\times4\cdots\times r}$.
- Using the symbol: $(1+y)^4=\binom40y^0+\binom41y^1+\binom42y^2+\binom43y^3+\binom44y^4=1+4y+6y^2+4y^3+y^4$;
  $(1+y)^5=\binom50y^0+\cdots+\binom55y^5=1+5y+10y^2+10y^3+5y^4+y^5$.
- $(1+y)^n=\binom n0y^0+\binom n1y^1+\binom n2y^2+\binom n3y^3+\cdots+\binom nny^n$.
- **Boxed formula:** $(1+y)^n=1+ny+\dfrac{n(n-1)}{1\cdot2}y^2+\dfrac{n(n-1)(n-2)}{1\cdot2\cdot3}y^3+\cdots+y^n$.
- **উদাহরণ ১** (starts here, ends PDF 233): expand $(1+3x)^5$ — two ways: Pascal's triangle (triangle rows 0-5
  written out), then the binomial formula.

### PDF 233 (printed 228)
- উদাহরণ ১ (cont.): $1+5(3x)+10(3x)^2+10(3x)^3+5(3x)^4+1(3x)^5=1+15x+90x^2+270x^3+405x^4+243x^5$; second method
  (labelled "দ্বিপদী উপপাদ্যের সাহায্যে") with $\binom5r(3x)^r$ and $\frac51,\frac{5\cdot4}{1\cdot2},\ldots$ gives the same.
- **উদাহরণ ২:** expand $(1-3x)^5$ — again both ways (Pascal's triangle, then "দ্বিপদী বিস্তৃতির সাহায্যে") →
  $1-15x+90x^2-270x^3+405x^4-243x^5$.
- **মন্তব্য:** the expansions of $(1+3x)^5$ and $(1-3x)^5$ are the same except for the signs of the coefficients,
  which alternate $+,-,+,\ldots$; one can be obtained from the other.
- **কাজ box (PDF 233):** expand $(1+2x^2)^7$ and $(1-2x^2)^7$.

### PDF 234 (printed 229)
- **উদাহরণ ৩:** expand $\left(1+\dfrac2x\right)^8$ up to the fifth term (binomial formula) →
  $1+\dfrac{16}x+\dfrac{112}{x^2}+\dfrac{448}{x^3}+\dfrac{1120}{x^4}$. Note in brackets: "do it yourself with
  Pascal's triangle".
- **উদাহরণ ৪:** coefficients of $x^3$ and $x^6$ in $\left(1-\dfrac{x^2}4\right)^8$ → expansion
  $1-2x^2+\dfrac74x^4-\dfrac78x^6+\cdots$; $x^3$ does not occur so its coefficient is $0$; coefficient of $x^6$ is $-\dfrac78$.
- **কাজ box (PDF 234):** verify the truth (of উদাহরণ ৪'s result) with Pascal's triangle.

### PDF 235 (printed 230) — after অনুশীলনী ১০.১ (top half of the page)
- Big heading **$(x+y)^n$ দ্বিপদী এর বিস্তৃতি**: general form $(x+y)^n$, $n$ a positive integer; the expansion of
  $(x+y)^n$ is known as **দ্বিপদী উপপাদ্য**.
- Derivation: start from $(1+y)^n=1+\binom n1y+\binom n2y^2+\binom n3y^3+\cdots+\binom nry^r+\cdots+\binom nny^n$;
  write $(x+y)^n=\left[x\left(1+\frac yx\right)\right]^n=x^n\left(1+\frac yx\right)^n$; expand the bracket with $\frac yx$
  in place of $y$ (using $\binom nn=1$); multiply $x^n$ through:
  $x^n+\binom n1\left(x^n\cdot\frac yx\right)+\binom n2\left(x^n\cdot\frac{y^2}{x^2}\right)+\binom n3\left(x^n\cdot\frac{y^3}{x^3}\right)+\cdots+x^n\cdot\frac{y^n}{x^n}$.

### PDF 236 (printed 231)
- **Boxed formula (দ্বিপদী উপপাদ্যের সাধারণ আকার):**
  $(x+y)^n=x^n+\binom n1x^{n-1}y+\binom n2x^{n-2}y^2+\binom n3x^{n-3}y^3+\cdots+y^n$.
- Observations: similar to $(1+y)^n$; the power of $x$ falls from $n$ to $0$; in every term the powers of $x$ and
  $y$ add up to $n$; the power of $y$ rises from $0$ in the first term to $n$ in the last.
- **উদাহরণ ৫:** expand $(x+y)^5$ and from it get $(3+2x)^5$ (put $x=3$, $y=2x$) →
  $x^5+5x^4y+10x^3y^2+10x^2y^3+5xy^4+y^5$; $243+810x+1080x^2+720x^3+240x^4+32x^5$.
- **উদাহরণ ৬:** expand $\left(x+\dfrac1{x^2}\right)^6$ in descending powers of $x$ up to the fourth term and identify
  the term free of $x$ ($x$ মুক্ত পদ) → $x^6+6x^3+15+20\dfrac1{x^3}+\cdots$; $x$ মুক্ত পদ $15$.
- **উদাহরণ ৭** (statement here, solution PDF 237): first four terms of $\left(2-\dfrac x2\right)^7$ in ascending
  powers of $x$; use it to find $(1.995)^7$ to four decimal places.

### PDF 237 (printed 232)
- উদাহরণ ৭ solution: $128-224x+168x^2-70x^3+\cdots$; $2-\frac x2=1.995 \Rightarrow x=0.01$;
  $128-224(0.01)+168(0.01)^2-70(0.01)^3+\cdots$; $(1.995)^7=125.7767$.
- Minor heading **$n!$ এবং ${}^nC_r$ এর মান নির্ণয়**:
  - $2=2\cdot1$, $6=3\cdot2\cdot1$, $24=4\cdot3\cdot2\cdot1$, $120=5\cdot4\cdot3\cdot2\cdot1,\ldots$ written as
    $2!,\ 3!,\ 4!,\ 5!,\ldots$
  - $4!=4\cdot(4-1)\cdot(4-2)\cdot(4-3)$, $5!=5\cdot(5-1)\cdot(5-2)\cdot(5-3)\cdot(5-4)$.
  - **Definition:** $n!=n(n-1)(n-2)(n-3)\cdots3\cdot2\cdot1$, read ফ্যাক্টোরিয়াল (Factorial) $n$; $3!$ = ফ্যাক্টোরিয়াল তিন,
    $4!$ = ফ্যাক্টোরিয়াল চার.
  - $\binom53=\dfrac{5\cdot4\cdot3}{1\cdot2\cdot3}=\dfrac{5\cdot4\cdot3\cdot2\cdot1}{(1\cdot2\cdot3)\cdot(2\cdot1)}=\dfrac{5!}{3!\times2!}=\dfrac{5!}{3!\times(5-3)!}$.

### PDF 238 (printed 233)
- $\binom74=\dfrac{7\cdot6\cdot5\cdot4}{1\cdot2\cdot3\cdot4}=\dfrac{7!}{4!\times3!}=\dfrac{7!}{4!\times(7-4)!}$.
- **General:** $\dbinom nr=\dfrac{n!}{r!(n-r)!}={}^nC_r$; $\binom74={}^7C_4$, $\binom53={}^5C_3$; $\binom nr$ and
  ${}^nC_r$ have the same value; $\binom n1={}^nC_1,\ \binom n2={}^nC_2,\ \ldots,\ \binom nn={}^nC_n$.
- $0!=1$: $\binom nn={}^nC_n=\dfrac{n!}{n!(n-n)!}=\dfrac{n!}{n!(0)!}=\dfrac1{0!}$, and $\binom nn=1$, so $0!=1$.
- **"মনে রাখতে হবে" box:** $n!=n(n-1)(n-2)\cdots3\cdot2\cdot1$; $\binom nr={}^nC_r$, ${}^nC_n=1$;
  $\binom nr={}^nC_r=\dfrac{n!}{r!(n-r)!}$, $\binom n0={}^nC_0=1$; $\binom nn={}^nC_n=1$, $0!=1$.
- Binomial theorem with ${}^nC_r$: $(1+y)^n=1+{}^nC_1y+{}^nC_2y^2+{}^nC_3y^3+\cdots+{}^nC_ry^r+\cdots+{}^nC_ny^n$,
  or $(1+y)^n=1+ny+\dfrac{n(n-1)}{2!}y^2+\dfrac{n(n-1)(n-2)}{3!}y^3+\cdots+y^n$.

### PDF 239 (printed 234)
- **Boxed:** $(1+y)^n=1+ny+\dfrac{n(n-1)}{1\cdot2}y^2+\dfrac{n(n-1)(n-2)}{1\cdot2\cdot3}y^3+\cdots+y^n$.
- Likewise $(x+y)^n=x^n+{}^nC_1x^{n-1}y+{}^nC_2x^{n-2}y^2+{}^nC_3x^{n-3}y^3+\cdots+{}^nC_rx^{n-r}y^r+\cdots+{}^nC_ny^n$, or
  $(x+y)^n=x^n+nx^{n-1}y+\dfrac{n(n-1)}{2!}x^{n-2}y^2+\dfrac{n(n-1)(n-2)}{3!}x^{n-3}y^3+\cdots+y^n$.
- **Boxed:** $(x+y)^n=x^n+nx^{n-1}y+\dfrac{n(n-1)}{1\cdot2}x^{n-2}y^2+\dfrac{n(n-1)(n-2)}{1\cdot2\cdot3}x^{n-3}y^3+\cdots+y^n$.
- **লক্ষণীয় (সাধারণ পদ)**, for positive integer $n$:
  - $(1+y)^n$: সাধারণ পদ বা $(r+1)$ তম পদ $T_{r+1}=\binom nry^r$ বা ${}^nC_ry^r$; $\binom nr$ / ${}^nC_r$ = দ্বিপদী সহগ.
  - $(x+y)^n$: সাধারণ পদ বা $(r+1)$ তম পদ $T_{r+1}=\binom nrx^{n-r}y^r$ বা ${}^nC_rx^{n-r}y^r$.
- **উদাহরণ ৮:** expand $\left(x-\dfrac1{x^2}\right)^5$ (full, with ${}^5C_r$) →
  $x^5-5x^2+\dfrac{10}x-\dfrac{10}{x^4}+\dfrac5{x^7}-\dfrac1{x^{10}}$.

### PDF 240 (printed 235)
- **উদাহরণ ৯:** first four terms of $\left(2x^2-\dfrac1{x^2}\right)^8$ → $256x^{16}-1024x^{12}+1792x^8-1792x^4+\cdots$.
- **উদাহরণ ১০** (creative style, ক-খ-গ; ends PDF 241): in the expansion of $\left(k-\dfrac x3\right)^7$ the
  coefficient of $k^3$ is $560$.
  ক) for $k=1$ expand up to the fourth term → $1-\dfrac{7x}3+\dfrac{7x^2}3-\dfrac{35x^3}{27}+\cdots$;
  খ) find $x$ → expansion up to the sixth term, $\dfrac{35x^4}{81}=560$, $x^4=1296$;
  গ) if the coefficient of $x^3$ is 15 times that of $x^5$, find $k$.

### PDF 241 (printed 236) — top third
- উদাহরণ ১০ (cont.): (খ) $\therefore x=6$; (গ) coefficients $\dfrac{-35k^4}{27}$ and $\dfrac{-7k^2}{81}$,
  $\dfrac{k^4}{k^2}=\dfrac{27\times7\times15}{35\times81}$, $k^2=1$, $\therefore k=1$.
- Then অনুশীলনী ১০.২ starts.

### Summary list of worked examples and কাজ boxes

| item | PDF | what it does |
|---|---|---|
| উদাহরণ ১ | 232-233 | expand $(1+3x)^5$, Pascal and formula |
| উদাহরণ ২ | 233 | expand $(1-3x)^5$, both ways; sign remark |
| উদাহরণ ৩ | 234 | $\left(1+\frac2x\right)^8$ up to fifth term |
| উদাহরণ ৪ | 234 | coefficients of $x^3$, $x^6$ in $\left(1-\frac{x^2}4\right)^8$ |
| উদাহরণ ৫ | 236 | expand $(x+y)^5$, deduce $(3+2x)^5$ |
| উদাহরণ ৬ | 236 | $\left(x+\frac1{x^2}\right)^6$ four terms, $x$-free term |
| উদাহরণ ৭ | 236-237 | $\left(2-\frac x2\right)^7$ four terms, then $(1.995)^7$ |
| উদাহরণ ৮ | 239 | full expansion of $\left(x-\frac1{x^2}\right)^5$ with ${}^5C_r$ |
| উদাহরণ ৯ | 240 | first four terms of $\left(2x^2-\frac1{x^2}\right)^8$ |
| উদাহরণ ১০ (ক, খ, গ) | 240-241 | $\left(k-\frac x3\right)^7$: expand, find $x$, find $k$ |
| কাজ | 230 | $(1+y)^8$, $(1+y)^9$, $(1+y)^{10}$ from Pascal's triangle |
| কাজ | 233 | expand $(1+2x^2)^7$ and $(1-2x^2)^7$ |
| কাজ | 234 | verify উদাহরণ ৪ with Pascal's triangle |

## (b) EXERCISES

### অনুশীলনী ১০.১ — PDF 235 (printed 230) — 6 questions, no printed answers

| Q | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short (expansion) | expand $(1+y)^5$ by Pascal's triangle or the binomial expansion; with it find ক) $(1-y)^5$ and খ) $(1+2x)^5$ | main + 2 (ক, খ) | 235 |
| ২ | short | first four terms, ascending powers of $x$: ক) $(1+4x)^6$ খ) $(1-3x)^7$ | 2 | 235 |
| ৩ | short + approximation | first four terms of $(1+x^2)^8$; use the result to find $(1.01)^8$ | 1 (two tasks) | 235 |
| ৪ | short | first three terms, ascending powers of $x$: ক) $(1-2x)^5$ খ) $(1+3x)^9$ | 2 | 235 |
| ৫ | short | first four terms (binomial expansion or Pascal's triangle, either): ক) $(1-2x^2)^7$ খ) $\left(1+\dfrac2x\right)^4$ গ) $\left(1-\dfrac1{2x}\right)^7$ | 3 | 235 |
| ৬ | short | expand up to $x^3$: ক) $(1-x)^6$ খ) $(1+2x)^6$ | 2 | 235 |

### অনুশীলনী ১০.২ — PDF 241-242 (printed 236-237) — 13 questions, no printed answers

| Q | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | binomial coefficients in the expansion of $(x+y)^5$; options ক) $5,10,10,5$ খ) $1,5,10,10,5,1$ গ) $10,5,5,10$ ঘ) $1,2,3,3,2,1$ | 4 options | 241 |
| ২ | MCQ | term free of $x$ in $\left(x^2+\dfrac1{x^2}\right)^4$; options ক) $4$ খ) $6$ গ) $8$ ঘ) $0$ | 4 options | 241 |
| ৩ | MCQ | coefficients of $(x+y)^4$ arranged (which number triangle?); four triangular arrays as options (see below) | 4 options | 241 |
| ৪ | short (expansion) | expand in full: ক) $(2+x^2)^5$ খ) $\left(2-\dfrac1{2x}\right)^6$ | 2 | 241 |
| ৫ | short | first four terms: ক) $(2+3x)^6$ খ) $\left(4-\dfrac1{2x}\right)^5$ | 2 | 242 |
| ৬ | short (unknowns) | $\left(p-\dfrac12x\right)^6=r-96x+sx^2+\cdots$; find $p$, $r$, $s$ | 1 | 242 |
| ৭ | short + approximation | expand $\left(2+\dfrac x4\right)^6$ in ascending powers up to $x^3$; with it find $(1.9975)^6$ to four decimals | 1 (two tasks) | 242 |
| ৮ | short (approximation) | find $(1.99)^5$ to four decimal places by the binomial theorem | 1 | 242 |
| ৯ | short (unknown power) | in $\left(1+\dfrac x4\right)^n$ the coefficient of the third term is twice that of the fourth; find $n$, the number of terms and the middle term | 1 (three tasks) | 242 |
| ১০ | short (unknown) | in $\left(x^2+\dfrac kx\right)^6$ the coefficient of $x^3$ is $160$; find $k$ | 1 | 242 |
| ১১ | creative (ক-খ-গ) | $(A+Bx)^n$: ক) $A=1,B=2,n=5$ expand with Pascal's triangle; খ) $B=3,n=7$, coefficient of $x^4$ is $22680$, find $A$; গ) $A=2,B=1$, coefficients of fifth and sixth terms equal, find $n$ | 3 | 242 |
| ১২ | proof | $a_1,a_2,a_3,a_4$ coefficients of four consecutive terms of $(1+x)^n$; prove $\dfrac{a_1}{a_1+a_2}+\dfrac{a_3}{a_3+a_4}=\dfrac{2a_2}{a_2+a_3}$ | 1 | 242 |
| ১৩ | short (comparison) | which is larger: $99^{50}+100^{50}$ or $101^{50}$? | 1 | 242 |

Options of প্রশ্ন ৩ exactly as printed (each is a centred number triangle):

- ক) rows `4` / `1 4 1` / `1 5 5 1` / `1 6 10 6 1`
- খ) rows `1` / `1 1` / `1 2 1` / `1 3 3 1` / `1 4 6 4 1`
- গ) rows `2` / `2 3 2` / `1 5 5 2` / `2 7 10 7 2`
- ঘ) rows `6` / `6 12 6` / `6 18 18 6` / `6 24 36 24 6`

### নমুনা প্রশ্ন — PDF 242-243 (printed 237-238) — 7 questions (numbering restarts at ১), no printed answers

Sub-headings as printed: **বহুনির্বাচনি প্রশ্ন** (১-৪), **সৃজনশীল প্রশ্ন** (৫-৬), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (৭).

| Q | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | coefficient of $x$ in $(1-x)\left(1+\dfrac x2\right)^8$; options ক) $-1$ খ) $\dfrac12$ গ) $3$ ঘ) $-\dfrac12$ | 4 options | 242 |
| ২ | MCQ (multiple statement) | in the expansion of $(1+2x+x^2)^3$: (i) পদসংখ্যা $7$ (ii) ২য় পদ $6x$ (iii) শেষ পদ $x^6$; options ক) i, ii খ) i, iii গ) ii, iii ঘ) i, ii ও iii | 4 options | 243 |
| — | shared stem for ৩ and ৪ | $\left(x+\dfrac1x\right)^n$, where $n$ is an even number | — | 243 |
| ৩ | MCQ | if the $(r+1)$-th term is free of $x$, value of $r$; options ক) $0$ খ) $\dfrac n2$ গ) $n$ ঘ) $2n$ | 4 options | 243 |
| ৪ | MCQ | for $n=4$, the fourth term; options ক) $4$ খ) $4x$ গ) $\dfrac4x$ ঘ) $\dfrac4{x^2}$ | 4 options | 243 |
| ৫ | creative (ক-খ-গ) | $A=(1+x)^7$, $B=(1-x)^8$: ক) expand $A$ with Pascal's triangle; খ) expand $B$ to four terms and use it for $(0.99)^8$ to four decimals; গ) coefficient of $x^7$ in $AB$ | 3 | 243 |
| ৬ | creative (ক-খ-গ) | $A=\left(2x^2-\dfrac1{2x^3}\right)^{10}$, $B=\left(3k-\dfrac{2x}3\right)^5$: ক) value of the middle term of $A$; খ) the $x$-free term of $A$; গ) coefficient of $k^3$ in $B$ is $30$, find $x$ | 3 | 243 |
| ৭ | short | ক) expand $(1-2x^2)^5$ by Pascal's triangle; খ) coefficient of $x^3$ in $\left(1+\dfrac x2\right)^8$; গ) coefficient of $k^3$ in $\left(2k-\dfrac x2\right)^5$ is $720$, find $x$; ঘ) $\dbinom n5=\dbinom n7$, find $n$ | 4 | 243 |

## (c) NOTES for writers

1. **No answer key.** Every exercise answer must be computed and verified twice (see answers.md).
2. **Heading names.** Exercise headings must be exactly `## অনুশীলনী ১০.১`, `## অনুশীলনী ১০.২` and `## নমুনা প্রশ্ন`
   (the build's render.mjs treats headings starting with "অনুশীলনী" or "নমুনা প্রশ্ন" as exercises). নমুনা প্রশ্ন has its
   own numbering ১-৭ and three printed sub-headings (use `###` for them).
3. **Concepts used by the exercises but never defined in the theory pages** — the writer of section ১০.৪ should
   explain them briefly so the exercise solutions can lean on them:
   - **মধ্যপদ** (অনুশীলনী ১০.২ প্রশ্ন ৯; নমুনা প্রশ্ন ৬ ক): $(x+y)^n$ has $n+1$ terms; for even $n$ the single middle term
     is $T_{\frac n2+1}$ (for odd $n$ there are two middle terms).
   - **$x$ মুক্ত / $x$ বর্জিত পদ** (introduced only through উদাহরণ ৬): put the power of $x$ in $T_{r+1}$ equal to $0$.
   - Symmetry ${}^nC_r={}^nC_{n-r}$ (needed for নমুনা প্রশ্ন ৭ ঘ; visible in the triangle but not stated).
   - Approximation by a binomial expansion ($(1.995)^7$, উদাহরণ ৭) — used in ১০.১ প্রশ্ন ৩, ১০.২ প্রশ্ন ৭-৮, নমুনা ৫ খ.
4. **Real roots printed incompletely in উদাহরণ ১০:** (খ) $x^4=1296$ gives $x=\pm6$ (book: $x=6$); (গ) $k^2=1$ gives
   $k=\pm1$ (book: $k=1$). The same situation arises in নমুনা প্রশ্ন ৬ (গ) ($x^2=\frac14$) and ৭ (গ) ($x^2=36$): give both
   real values and say so.
5. **Wording slips in the textbook:** উদাহরণ ১'s second method is headed "দ্বিপদী উপপাদ্যের সাহায্যে" and উদাহরণ ২'s
   "দ্বিপদী বিস্তৃতির সাহায্যে" (same method). The মন্তব্য on PDF 233 says the two expansions are "একই" — meaning identical
   apart from the alternating signs. The "মনে রাখতে হবে" box (PDF 238) repeats ${}^nC_n=1$ twice. The intro says the
   power stays within $n\le8$, yet the কাজ on PDF 230 asks for $(1+y)^9,(1+y)^{10}$ and নমুনা প্রশ্ন ৬ has power $10$.
   অনুশীলনী ১০.১ প্রশ্ন ৫ writes "প্যাসক্যাল ত্রিভুজ", নমুনা ৭ (ক) "প্যাসক্যাল এর ত্রিভুজ বিধি" — elsewhere "প্যাসকেলের ত্রিভুজ".
6. **Typography:** নমুনা প্রশ্ন ৬ and ৭ (ক), (ঘ) are set in a different font (upright A, B); ৭ (ঘ) prints small
   $\binom n5=\binom n7$ — checked at 200 dpi. অনুশীলনী ১০.২ প্রশ্ন ১২ prints "$a_1, a_2, a_3\ a_4$" (comma missing).
7. **অনুশীলনী ১০.১ প্রশ্ন ৫ (খ):** $\left(1+\frac2x\right)^4$ has only five terms in all; "first four" is still fine.
   **প্রশ্ন ৩ / approximations:** the question for $(1.01)^8$ states no precision — give the four-term sum $1.082856$
   and mention $\approx1.0829$.
8. **নমুনা প্রশ্ন ২:** $(1+2x+x^2)^3=(1+x)^6$ — that is the intended route (statements read in ascending powers of $x$).
9. **Figures worth drawing (all optional, none is needed to understand a question):** animated Pascal's triangle
   (rows appearing one by one, the zig-zag "sum of the two above" arrows of PDF 230); a diagram mapping the terms
   $T_1,\ldots,T_{n+1}$ to $\binom n0,\ldots,\binom nn$; powers of $x$ falling / powers of $y$ rising in $(x+y)^n$;
   the four option triangles of অনুশীলনী ১০.২ প্রশ্ন ৩ can be typeset as centred rows (table or small SVG).

### Mapper's own reference results (NOT printed in the textbook — computed with sympy, script
`/tmp/claude-0/s/518729737290/scratchpad/work-hmath/ch10/mapcheck.py`; writers must re-derive and re-verify independently)

কাজ boxes:
- PDF 230: $(1+y)^8$ coefficients $1,8,28,56,70,56,28,8,1$; $(1+y)^9$: $1,9,36,84,126,126,84,36,9,1$;
  $(1+y)^{10}$: $1,10,45,120,210,252,210,120,45,10,1$.
- PDF 233: $(1\pm2x^2)^7=1\pm14x^2+84x^4\pm280x^6+560x^8\pm672x^{10}+448x^{12}\pm128x^{14}$.
- PDF 234: row 8 of the triangle $1,8,28,56,70,\ldots$ with $y=-\frac{x^2}4$ gives $1-2x^2+\frac74x^4-\frac78x^6+\frac{35}{128}x^8-\cdots$.

অনুশীলনী ১০.১:
- ১) $1+5y+10y^2+10y^3+5y^4+y^5$; ক) $1-5y+10y^2-10y^3+5y^4-y^5$; খ) $1+10x+40x^2+80x^3+80x^4+32x^5$
- ২) ক) $1+24x+240x^2+1280x^3$; খ) $1-21x+189x^2-945x^3$
- ৩) $1+8x^2+28x^4+56x^6$; with $x^2=0.01$: $1.082856$ (exact value $1.0828567\ldots$)
- ৪) ক) $1-10x+40x^2$; খ) $1+27x+324x^2$
- ৫) ক) $1-14x^2+84x^4-280x^6$; খ) $1+\frac8x+\frac{24}{x^2}+\frac{32}{x^3}$; গ) $1-\frac7{2x}+\frac{21}{4x^2}-\frac{35}{8x^3}$
- ৬) ক) $1-6x+15x^2-20x^3$; খ) $1+12x+60x^2+160x^3$

অনুশীলনী ১০.২:
- ১) খ  ২) খ ($6$)  ৩) খ
- ৪) ক) $32+80x^2+80x^4+40x^6+10x^8+x^{10}$; খ) $64-\frac{96}x+\frac{60}{x^2}-\frac{20}{x^3}+\frac{15}{4x^4}-\frac3{8x^5}+\frac1{64x^6}$
- ৫) ক) $64+576x+2160x^2+4320x^3$; খ) $1024-\frac{640}x+\frac{160}{x^2}-\frac{20}{x^3}$
- ৬) $p=2$, $r=64$, $s=60$ ($-3p^5=-96$, $r=p^6$, $s=\frac{15}4p^4$)
- ৭) $64+48x+15x^2+\frac52x^3$; $x=-0.01$: $63.5214975 \to 63.5215$
- ৮) $(2-0.01)^5=31.2079601 \to 31.2080$
- ৯) $n=8$; পদসংখ্যা $9$; মধ্যপদ $T_5=\frac{35}{128}x^4$
- ১০) $20k^3=160$, $k=2$
- ১১) ক) $1+10x+40x^2+80x^3+80x^4+32x^5$; খ) $2835A^3=22680$, $A=2$; গ) $n=14$
- ১২) proof (identity checked numerically for $n=3\ldots14$, all positions)
- ১৩) $101^{50}$ is larger ($101^{50}-99^{50}=2\left[{}^{50}C_1100^{49}+{}^{50}C_3100^{47}+\cdots\right]>100^{50}$)

নমুনা প্রশ্ন:
- ১) গ ($3$)  ২) ঘ  ৩) খ ($\frac n2$)  ৪) ঘ ($\frac4{x^2}$)
- ৫) ক) $1+7x+21x^2+35x^3+35x^4+21x^5+7x^6+x^7$; খ) $1-8x+28x^2-56x^3$, $(0.99)^8\approx0.922744\to0.9227$; গ) $35$
  (via $AB=(1-x^2)^7(1-x)$)
- ৬) ক) $T_6=-\dfrac{252}{x^5}$; খ) $T_5=840$; গ) $120x^2=30$, $x=\pm\frac12$
- ৭) ক) $1-10x^2+40x^4-80x^6+80x^8-32x^{10}$; খ) $7$; গ) $20x^2=720$, $x=\pm6$; ঘ) $n=12$

## (d) WORK PACKAGES (plan returned as structured output)

1. theory `১০.১ দ্বিপদী রাশি ও প্যাসকেলের ত্রিভুজ` — PDF 228-230 (up to and including the কাজ box on PDF 230).
2. theory `১০.২ দ্বিপদী সহগের চিহ্ন ও সরাসরি বিস্তৃতির সূত্র` — PDF 230-234 (from "এই পদ্ধতির দুর্বলতা" below the কাজ box on
   PDF 230 to the কাজ box at the bottom of PDF 234; উদাহরণ ১-৪, কাজ PDF 233 and 234).
3. exercise `অনুশীলনী ১০.১` questions 1-6 — PDF 235.
4. theory `১০.৩ দ্বিপদী উপপাদ্যের সাধারণ আকার` — PDF 235-237 (from the heading on PDF 235 to the end of উদাহরণ ৭ on PDF 237).
5. theory `১০.৪ ফ্যাক্টোরিয়াল, nCr ও সাধারণ পদ` — PDF 237-241 (from the minor heading on PDF 237 to the end of উদাহরণ ১০
   on PDF 241; উদাহরণ ৮-১০; plus মধ্যপদ / $x$ মুক্ত পদ enrichment and the chapter summary).
6. exercise `অনুশীলনী ১০.২` questions 1-7 — PDF 241-242.
7. exercise `অনুশীলনী ১০.২` questions 8-13 — PDF 242.
8. exercise `নমুনা প্রশ্ন` questions 1-7 — PDF 242-243.
