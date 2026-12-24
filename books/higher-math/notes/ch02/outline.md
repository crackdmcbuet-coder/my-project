# অধ্যায় ২ «বীজগাণিতিক রাশি» (Algebraic Expression) — outline

PDF pages 43-67 (printed pages 38-62; printed = PDF − 5). Pure algebra chapter: the only figure is the
"চক্রাকার ক্রম" circle on PDF p54. No theorem is called উপপাদ্য N here — the chapter uses **প্রতিজ্ঞা ১-৪** and
**অনুসিদ্ধান্ত ১-৩**. There are no সম্পাদ্য. No answers are printed anywhere (see answers.md).

## (a) THEORY

### p43 — chapter opening
- Definition: বীজগাণিতিক রাশি (algebraic expression) — numbers and number-symbols joined by $+,-,\times,\div$, ঘাত or মূলদ চিহ্ন;
  examples $2x,\ 2x+3ay,\ 6x+4y^2+a+\sqrt z$.
- Learning goals (7 bullets): বহুপদীর ধারণা; এক চলকবিশিষ্ট বহুপদী; বহুপদীর গুণ ও ভাগ; ভাগশেষ উপপাদ্য ও উৎপাদক উপপাদ্য দিয়ে উৎপাদকে
  বিশ্লেষণ; সমমাত্রিক, প্রতিসম, চক্রক্রমিক রাশি ব্যাখ্যা; এদের উৎপাদক নির্ণয়; মূলদ ভগ্নাংশকে আংশিক ভগ্নাংশে প্রকাশ।
- Heading **চলক, ধ্রুবক ও বহুপদী**: চলক, ডোমেন, ধ্রুবক; বহুপদী = terms that are a constant × non-negative integer powers of variables.

### p44 — এক চলকের বহুপদী
- Forms $a,\ ax+b,\ ax^2+bx+c,\ ax^3+bx^2+cx+d$; general term $cx^p$ ($p$ non-negative integer).
- Definitions: সহগ (coefficient), পদের মাত্রা/ঘাত (degree), বহুপদীর মাত্রা, মুখ্যপদ, মুখ্যসহগ, ধ্রুবপদ.
  Example $2x^6-3x^5-x^4+2x-5$: degree 6, মুখ্যপদ $2x^6$, মুখ্যসহগ 2, ধ্রুবপদ $-5$.
- Non-zero constant = polynomial of degree 0 ($a=ax^0$); 0 = শূন্য বহুপদী, degree অসংজ্ঞায়িত.
- আদর্শ রূপ (standard form) = descending powers; notation $P(x), Q(x)$; $P(a)$ = value at $x=a$.
- **উদাহরণ ১** — $P(x)=3x^3+2x^2-7x+8$; find $P(2)=26$, $P(-2)=6$, $P(\tfrac12)=\tfrac{43}{8}$.
- Heading **দুই চলকের বহুপদী** (starts p44, continues p45): examples $2x+3y-1$, $x^2-4xy+y^2-5x+7y+1$,
  $8x^3+y^3+10x^2y+6xy^2-6x+2$.

### p45
- Two variables: term $cx^py^q$, coefficient, term degree $p+q$, degree of polynomial; notation $P(x,y)$;
  example $P(x,y)=8x^3+y^3-4x^2+7xy+2y-5$, degree 3, $P(1,0)=-1$.
- Heading **তিন চলকের বহুপদী**: term $cx^py^qz^r$, degree $p+q+r$; $P(x,y,z)=x^3+y^3+z^3-3xyz$, degree 3, $P(1,1,-2)=0$.
- **কাজ (p45)** — 4 parts:
  - ক) which are polynomials (12 items): (১) $2x^3$ (২) $7-3a^2$ (৩) $x^3+x^{-2}$ (৪) $\dfrac{a^2+a}{a^3-a}$ (৫) $5x^2-2xy+3y^2$
    (৬) $6a+3b$ (৭) $c^2+\dfrac2c-3$ (৮) $3\sqrt{n-4}$ (৯) $2x(x^2+3y)$ (১০) $3x-(2y+4z)$ (১১) $\dfrac6x+2y$ (১২) $\dfrac34x-2y$
  - খ) number of variables and degree (6 items): (১) $x^2+10x+5$ (২) $3a+2b$ (৩) $4xyz$ (৪) $2m^2n-mn^2$ (৫) $7a+b-2$ (৬) $6a^2b^2c^2$
  - গ) for each of 5 polynomials: ($i$) standard form as polynomial in $x$ + degree, মুখ্যসহগ, ধ্রুবপদ; ($ii$) same as polynomial
    in $y$: (১) $3x^2-y^2+x-3$ (২) $x^2-x^6+x^4+3$ (৩) $5x^2y-4x^4y^4-2$ (৪) $x+2x^2+3x^3+6$ (৫) $3x^3y+2xyz-x^4$
  - ঘ) $P(x)=2x^2+3$: find $P(5),\ P(6),\ P(\tfrac12)$.

### p46 — বহুপদীর গুণফল ও ভাগফল; ভাগ সূত্র
- Sum, difference, product of polynomials are polynomials; quotient may or may not be ($x\div x^3$ discussion).
- **উদাহরণ ২** — $(x^2+2)(x+1)=x^3+x^2+2x+2$; degree $2+1=3$, মুখ্যসহগ $1\times1$.
- **উদাহরণ ৩** — $(x^2+1)(x-6)\div(2x^2+3)$: quotient $\tfrac12x-3$, remainder $-\tfrac x2+3$; quotient degree $3-2=1$, মুখ্যসহগ $\tfrac12$.
- **দ্রষ্টব্য**: (ক) product: degree = sum of degrees, মুখ্যসহগ = product; (খ) exact quotient $R(x)=P(x)/Q(x)$: degree = difference,
  মুখ্যসহগ = quotient of leading coefficients.
- **ভাগ সূত্র** (division algorithm): $\deg Q\le\deg P$ ⇒ quotient $F(x)$, remainder $R(x)$ with (ক) both polynomials,
  (খ) $\deg F=\deg P-\deg Q$, (গ) $R=0$ or $\deg R<\deg Q$, (ঘ) $P(x)=F(x)Q(x)+R(x)$ for all $x$.

### p47 — সমতা সূত্র; অভেদ; start of ভাগশেষ ও উৎপাদক উপপাদ্য
- **সমতা সূত্র**: (ক) $ax+b=px+q$ for all $x$ ⇒ $a=p,\ b=q$ (put $x=0,1$); (খ) quadratic case (put $x=0,1,-1$);
  (গ) general: equal polynomials have equal coefficients of like powers. **মন্তব্য**: notation $a_0, a_1,\ldots$
- **অভেদ (Identity)**: $P(x)\equiv Q(x)$; sign $\equiv$; examples $x(x+2)=x^2+2x$, $(x+y)^2=x^2+2xy+y^2$.
- Heading **ভাগশেষ ও উৎপাদক উপপাদ্য** (one-variable polynomials only).
- **উদাহরণ ৪** — $P(x)=x^2-5x+6$ divided by $x-4$ (long division): remainder $2=P(4)$.

### p48
- **উদাহরণ ৫** — $P(x)=ax^3+bx+c$ divided by $x-m$ (long division): remainder $am^3+bm+c=P(m)$.
- **প্রতিজ্ঞা ১ (ভাগশেষ উপপাদ্য)**: dividing $P(x)$ by $x-a$ leaves remainder $P(a)$. Proof via $P(x)=(x-a)Q(x)+R$.
- **উদাহরণ ৬** — remainder of $x^3-8x^2+6x+60$ on division by $x+2$: $P(-2)=8$.
- **প্রতিজ্ঞা ২**: dividing $P(x)$ by $ax+b$ ($a\ne0$) leaves remainder $P(-\tfrac ba)$ (stated, proof "like প্রতিজ্ঞা ১").
- **উদাহরণ ৭** — $36x^2-8x+5$ divided by $2x-1$: remainder $P(\tfrac12)=10$.

### p49
- **উদাহরণ ৮** — $5x^3+6x^2-ax+6$ divided by $x-2$ leaves 6 ⇒ $a=32$.
- **উদাহরণ ৯** — $P(x)=x^3+5x^2+6x+8$, same remainder for $x-a$ and $x-b$ ($a\ne b$) ⇒ $a^2+b^2+ab+5a+5b+6=0$.
- **প্রতিজ্ঞা ৩ (উৎপাদক উপপাদ্য)**: $P(a)=0$ ⇒ $x-a$ is a factor. Proof.
- Heading **উৎপাদক উপপাদ্যের বিপরীত উপপাদ্য** — **প্রতিজ্ঞা ৪**: $x-a$ a factor ⇒ $P(a)=0$. Proof.
- **উদাহরণ ১০** (starts p49, ends p50) — $x-1$ is a factor of $ax^3+bx^2+cx+d$ iff $a+b+c+d=0$.

### p50
- End of উদাহরণ ১০; **মন্তব্য**: $x-1$ is a factor iff the sum of coefficients is 0.
- **উদাহরণ ১১** — integer coefficients, $x-r$ a factor: (ক) integer $r$ divides $d$; (খ) $r=\tfrac pq$ in lowest terms ⇒
  $p\mid d$, $q\mid a$ (rational root theorem for a cubic).
- **দ্রষ্টব্য**: to factor, test $P(r)$ then $P(\tfrac rs)$ with $r$ = divisors of ধ্রুবপদ, $s$ = divisors of মুখ্যসহগ.

### p51
- **উদাহরণ ১২** — factor $x^3-6x^2+11x-6=(x-1)(x-2)(x-3)$ (test $\pm1,\pm2,\pm3,\pm6$; constant $k=1$).
- **দ্রষ্টব্য**: find one factor $(x-r)$, write $P(x)=(x-r)Q(x)$ by division or regrouping, continue with $Q(x)$.
- **উদাহরণ ১৩** (starts p51, ends p52) — factor $18x^3+15x^2-x-2$; sets $F_1$ (divisors of $-2$), $F_2$ (divisors of 18).

### p52
- End of উদাহরণ ১৩: $P(-\tfrac12)=0$ ⇒ $(2x+1)$; result $(2x+1)(3x+2)(3x-1)$.
- **উদাহরণ ১৪** — factor the two-variable quadratic $-3x^2-2xy+8y^2+11x-8y-6$ by combining the $x$-part and $y$-part:
  $(-3x+4y+2)(x+2y-3)$ or $(3x-4y-2)(-x-2y+3)$; check via the $xy$ coefficient.
- **কাজ (p52-53)** — 8 lettered parts:
  - ক) $P(x)=2x^4-6x^3+5x-2$: remainder on division by (১) $x-1$ (২) $x-2$ (৩) $x+2$ (৪) $x+3$ (৫) $2x-1$ (৬) $2x+1$
  - খ) remainder by ভাগশেষ উপপাদ্য: (১) $4x^3-7x+10$ by $x-2$ (২) $5x^3-11x^2-3x+4$ by $x+1$ (৩) $2y^3-y^2-y-4$ by $y+3$
    (৪) $2x^3+x^2-18x+10$ by $2x+1$

### p53
- কাজ continued:
  - গ) show $(x-1)$ is a factor of $3x^3-4x^2+4x-3$
  - ঘ) $x+3$ a factor of $2x^3+x^2+ax-9$: find $a$
  - ঙ) show $x-3$ is a factor of $x^3-4x^2+4x-3$
  - চ) $P(x)=2x^3-5x^2+7x-8$: remainder on division by $x-2$
  - ছ) show $x+1$ and $x-1$ are factors of $4x^4-5x^3+5x-4$
  - জ) factor: (১) $x^3+2x^2-5x-6$ (২) $x^3+4x^2+x-6$ (৩) $a^3-a^2-10a-8$ (৪) $x^4+3x^3+5x^2+8x+5$ (৫) $-2x^2+6y^2+xy+8x-2y-8$
- Heading **সমমাত্রিক বহুপদী, প্রতিসম ও চক্রক্রমিক রাশি**
  - **সমমাত্রিক বহুপদী** (homogeneous polynomial): all terms same degree; examples $x^2+2xy+5y^2$, $ax^2+2hxy+by^2$,
    $2x^2y+y^2z+9z^2x-5xyz$.
  - **প্রতিসম রাশি** (symmetric expression): unchanged when any two variables are interchanged; $a+b+c$, $ab+bc+ca$,
    $x^2+y^2+z^2+xy+yz+zx$; non-example $2x^2+5xy+6y^2$.
  - **চক্রক্রমিক রাশি** (cyclic / cyclically symmetric expression) definition (continues p54).

### p54
- Figure: circle with ১ম → ২য় → ৩য় arrows (cyclic order).
- Examples: $x^2+y^2+z^2+xy+yz+zx$, $x^2y+y^2z+z^2x$ cyclic; $x^2-y^2+z^2$ not cyclic.
- Every symmetric expression in three variables is cyclic, not conversely: $x^2(y-z)+y^2(z-x)+z^2(x-y)$ cyclic but not symmetric.
- **দ্রষ্টব্য**: notation $F(x,y)$, $F(x,y,z)$.
- **কাজ (p54)** — show $\dfrac xy+\dfrac yz+\dfrac zx$ is not symmetric but is cyclic.
- Heading **চক্র-ক্রমিক বহুপদীর উৎপাদকে বিশ্লেষণ**: no fixed rule; regroup, or treat as polynomial in one variable + উৎপাদক উপপাদ্য +
  cyclic/homogeneous properties. Facts: (ক) if $(a-b)$ is a factor of a cyclic polynomial then so are $(b-c)$, $(c-a)$;
  (খ) homogeneous cyclic polynomial of degree 1 is $k(a+b+c)$, of degree 2 is $k(a^2+b^2+c^2)+m(ab+bc+ca)$;
  (গ) (p55 top) polynomials equal for all values have equal corresponding coefficients.

### p55
- **উদাহরণ ১৫** — factor $bc(b-c)+ca(c-a)+ab(a-b)$ by two methods (regrouping; factor theorem + cyclic argument,
  $k$ from $a=0,b=1,c=2$): $-(a-b)(b-c)(c-a)$.
- **উদাহরণ ১৬** (starts p55, ends p56) — factor $a^3(b-c)+b^3(c-a)+c^3(a-b)$.

### p56
- End of উদাহরণ ১৬: $-(a-b)(b-c)(c-a)(a+b+c)$.
- **উদাহরণ ১৭** — factor $(b+c)(c+a)(a+b)+abc=(a+b+c)(bc+ca+ab)$ (put $a=-b-c$; find $k=0,\ m=1$).
- **মন্তব্য**: উদাহরণ ১৬, ১৭ can also be done by the first method of উদাহরণ ১৫.
- **একটি বিশেষ বীজগাণিতিক সূত্র**: $a^3+b^3+c^3-3abc=(a+b+c)(a^2+b^2+c^2-ab-bc-ca)$; proof, first method (direct algebra)
  starts here.

### p57
- Proof continued: end of first method; second method (homogeneous cyclic polynomial idea; $k=1,\ m=-1$).
- **অনুসিদ্ধান্ত ১**: $a^3+b^3+c^3-3abc=\tfrac12(a+b+c)\{(a-b)^2+(b-c)^2+(c-a)^2\}$ with proof.
- **অনুসিদ্ধান্ত ২**: $a+b+c=0$ ⇒ $a^3+b^3+c^3=3abc$.
- **অনুসিদ্ধান্ত ৩**: $a^3+b^3+c^3=3abc$ ⇒ $a+b+c=0$ or $a=b=c$.
- **উদাহরণ ১৮** — factor $(a-b)^3+(b-c)^3+(c-a)^3=3(a-b)(b-c)(c-a)$.

### p58
- **কাজ (p58)** — 3 parts:
  - ক) factor (8 items): (১) $a(b^2-c^2)+b(c^2-a^2)+c(a^2-b^2)$ (২) $a^2(b-c)+b^2(c-a)+c^2(a-b)$
    (৩) $a(b-c)^3+b(c-a)^3+c(a-b)^3$ (৪) $bc(b^2-c^2)+ca(c^2-a^2)+ab(a^2-b^2)$ (৫) $a^4(b-c)+b^4(c-a)+c^4(a-b)$
    (৬) $a^2(b-c)^3+b^2(c-a)^3+c^2(a-b)^3$ (৭) $x^4(y^2-z^2)+y^4(z^2-x^2)+z^4(x^2-y^2)$ (৮) $a^3(b-c)+b^3(c-a)+c^3(a-b)$
  - খ) if $\dfrac{x^2-yz}{a}=\dfrac{y^2-zx}{b}=\dfrac{z^2-xy}{c}\ne0$, show $(a+b+c)(x+y+z)=ax+by+cz$
  - গ) if $(a+b+c)(ab+bc+ca)=abc$, show $(a+b+c)^3=a^3+b^3+c^3$
- Heading **মূলদ ভগ্নাংশ (Rational Fractions)**: polynomial over polynomial; examples $\dfrac{x}{(x-a)(x-b)}$, $\dfrac{a^2+a+1}{(a-b)(a-c)}$.
- **উদাহরণ ১৯** — simplify $\dfrac{a}{(a-b)(a-c)}+\dfrac{b}{(b-c)(b-a)}+\dfrac{c}{(c-a)(c-b)}=0$.
- **উদাহরণ ২০** (statement on p58, solution p59) — simplify
  $\dfrac{a^2-(b-c)^2}{(a+c)^2-b^2}+\dfrac{b^2-(c-a)^2}{(a+b)^2-c^2}+\dfrac{c^2-(a-b)^2}{(b+c)^2-a^2}=1$.

### p59
- Solution of উদাহরণ ২০.
- **উদাহরণ ২১** — simplify $\dfrac{(ax+1)^2}{(x-y)(z-x)}+\dfrac{(ay+1)^2}{(x-y)(y-z)}+\dfrac{(az+1)^2}{(y-z)(z-x)}=-a^2$.
- **উদাহরণ ২২** (starts p59, ends p60) — simplify $\dfrac{1}{x+a}+\dfrac{2x}{x^2+a^2}+\dfrac{4x^3}{x^4+a^4}+\dfrac{8x^7}{a^8-x^8}=\dfrac{1}{a-x}$
  (telescoping from the right).

### p60
- End of উদাহরণ ২২.
- **কাজ (p60)** — simplify (5 items), all with denominators $(a-b)(a-c)$, $(b-c)(b-a)$, $(c-a)(c-b)$; numerators:
  ক) $b+c,\ c+a,\ a+b$ খ) $a^3-1,\ b^3-1,\ c^3-1$ গ) $bc(a+d),\ ca(b+d),\ ab(c+d)$ ঘ) $a^3+a^2+1,\ b^3+b^2+1,\ c^3+c^2+1$
  ঙ) $a^2+bc,\ b^2+ca,\ c^2+ab$.
- Heading **আংশিক ভগ্নাংশ (Partial Fractions)**: definition; illustration $\dfrac{3x-8}{x^2-5x+6}=\dfrac{2}{x-2}+\dfrac{1}{x-3}$.
- প্রকৃত ভগ্নাংশ (proper fraction) / অপ্রকৃত ভগ্নাংশ (improper fraction) (continues p61).

### p61
- Examples: $\dfrac{x^2+1}{(x+1)(x+2)(x-3)}$ proper; $\dfrac{2x^4}{x+1}$, $\dfrac{x^3+3x^2+2}{x+2}$ improper;
  improper = polynomial + proper: $\dfrac{x^3+3x^2+2}{x+2}=(x^2+x-2)+\dfrac{6}{x+2}$.
- The five cases: (ক) distinct real linear factors; (খ) degree of numerator ≥ degree of denominator (divide first);
  (গ) repeated real linear factors; (ঘ) non-repeated real quadratic factor; (ঙ) repeated quadratic factor.
- **Case ক — উদাহরণ ২৩** — $\dfrac{5x-7}{(x-1)(x-2)}=\dfrac{2}{x-1}+\dfrac{3}{x-2}$; **মন্তব্য** + check (check finishes p62).

### p62
- **উদাহরণ ২৪** — $\dfrac{x+5}{(x-1)(x-2)(x-3)}=\dfrac{3}{x-1}-\dfrac{7}{x-2}+\dfrac{4}{x-3}$.
- **Case খ — উদাহরণ ২৫** (starts p62, ends p63) — $\dfrac{(x-1)(x-5)}{(x-2)(x-4)}=1+\dfrac{3}{2(x-2)}-\dfrac{3}{2(x-4)}$.

### p63
- **উদাহরণ ২৬** — $\dfrac{2x^3}{(x-1)(x-2)(x-3)}=2+\dfrac{1}{x-1}-\dfrac{16}{x-2}+\dfrac{27}{x-3}$.
- **Case গ — উদাহরণ ২৭** (starts p63, ends p64) — $\dfrac{x}{(x-1)^2(x-2)}=\dfrac{-2}{x-1}+\dfrac{-1}{(x-1)^2}+\dfrac{2}{x-2}$
  (substitution + comparing the $x^2$ coefficient).

### p64
- **Case ঘ — উদাহরণ ২৮** — $\dfrac{x}{(x-1)(x^2+4)}=\dfrac{1}{5(x-1)}-\dfrac{x-4}{5(x^2+4)}$ (form $\dfrac{A}{x-1}+\dfrac{Bx+C}{x^2+4}$).
- **Case ঙ — উদাহরণ ২৯** (starts p64, ends p65) — $\dfrac{1}{x(x^2+1)^2}=\dfrac1x-\dfrac{x}{x^2+1}-\dfrac{x}{(x^2+1)^2}$
  (form $\dfrac Ax+\dfrac{Bx+C}{x^2+1}+\dfrac{Dx+E}{(x^2+1)^2}$, comparing coefficients).

### p65 (top half)
- End of উদাহরণ ২৯.
- **কাজ (p65)** — partial fractions (6 items): ক) $\dfrac{x^2+x+1}{x^3+x^2-6x}$ খ) $\dfrac{x^2}{x^4+x^2-2}$ গ) $\dfrac{x^3}{x^4+3x^2+2}$
  ঘ) $\dfrac{x^2}{(x-1)^3(x-2)}$ ঙ) $\dfrac{1}{1-x^3}$ চ) $\dfrac{2x}{(x+1)(x^2+1)^2}$.

## (b) EXERCISES

### অনুশীলনী ২ (PDF p65 bottom – p66) — 8 questions

| Q | type | description | sub-parts | PDF page |
|---|---|---|---|---|
| ১ | proof | $P(x)\equiv ax^5+bx^4+cx^3+cx^2+bx+a$ ($a\ne0$): $x-r$ a factor ⇒ $rx-1$ a factor | 1 | 65 |
| ২ | short (factorise) | ক) $x^4+7x^3+17x^2+17x+6$ খ) $x^3+2x^2+2x+1$ গ) $x(y^2+z^2)+y(z^2+x^2)+z(x^2+y^2)+3xyz$ ঘ) $(x+1)^2(y-z)+(y+1)^2(z-x)+(z+1)^2(x-y)$ ঙ) $b^2c^2(b^2-c^2)+c^2a^2(c^2-a^2)+a^2b^2(a^2-b^2)$ চ) $15x^2+2xy-24y^2-x+24y-6$ ছ) $15x^2-24y^2-6z^2+2xy-xz+24yz$ | 7 (ক-ছ) | 65 |
| ৩ | proof | $\dfrac1{a^3}+\dfrac1{b^3}+\dfrac1{c^3}=\dfrac3{abc}$ ⇒ $bc+ca+ab=0$ or $a=b=c$ | 1 | 66 |
| ৪ | proof | $x=b+c-a,\ y=c+a-b,\ z=a+b-c$ ⇒ $x^3+y^3+z^3-3xyz=4(a^3+b^3+c^3-3abc)$ | 1 | 66 |
| ৫ | short (simplify) | ক) $\dfrac{(a+b)^2-ab}{(b-c)(a-c)}+\dfrac{(b+c)^2-bc}{(c-a)(b-a)}+\dfrac{(c+a)^2-ca}{(a-b)(c-b)}$ খ) $\dfrac{a}{(a-b)(a-c)(x-a)}+\dfrac{b}{(b-c)(b-a)(x-b)}+\dfrac{c}{(c-a)(c-b)(x-c)}$ গ) $\dfrac1{(1+x)}+\dfrac2{(1+x^2)}+\dfrac4{(1+x^4)}+\dfrac8{(1+x^8)}+\dfrac{16}{(x^{16}-1)}$ | 3 (ক-গ) | 66 |
| ৬ | short (partial fractions) | ক) $\dfrac{5x+4}{x(x+2)}$ খ) $\dfrac{x+2}{x^2-7x+12}$ গ) $\dfrac{x^2-9x-6}{x(x-2)(x+3)}$ ঘ) $\dfrac{x^2-4x-7}{(x+1)(x^2+4)}$ ঙ) $\dfrac{x^2}{(2x+1)(x+3)^2}$ | 5 (ক-ঙ) | 66 |
| ৭ | creative (ক-খ-গ) | $F(x,y,z)=x^3+y^3+z^3-3xyz$: ক) show cyclic; খ) factorise, and if $F=0$, $x+y+z\ne0$ show $x^2+y^2+z^2=xy+yz+zx$; গ) with $x=b+c-a$ etc. show $F(a,b,c):F(x,y,z)=1:4$ | 3 | 66 |
| ৮ | creative (ক-খ-গ) | $P(x)=7x^2-3x+4x^4-a+12x^3$, $Q(x)=6x^3+x^2-9x+26$: ক) standard form + মুখ্যসহগ; খ) $(x+2)$ a factor of $P$ ⇒ find $a$; গ) show $P$, $Q$ have a common factor | 3 | 66 |

### নমুনা প্রশ্ন (PDF p66 bottom – p67) — 7 questions, numbered 1-7 afresh

Sub-headings as printed: **বহুনির্বাচনি প্রশ্ন** (1-4), **সৃজনশীল প্রশ্ন** (5-6), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (7).

| Q | type | description | sub-parts | PDF page |
|---|---|---|---|---|
| ১ | MCQ | which expression is প্রতিসম: ক) $a+b+c$ খ) $xy-yz+zx$ গ) $x^2-y^2+z^2$ ঘ) $2a^2-5bc-c^2$ | 1 | 66 |
| ২ | MCQ (multiple-statement) | $P(x,y,z)=x^3+y^3+z^3-3xyz$: ($i$) চক্রক্রমিক ($ii$) প্রতিসম ($iii$) $P(1,-2,1)=0$; options ক) $i,ii$ খ) $i,iii$ গ) $ii,iii$ ঘ) $i,ii,iii$ | 1 | 67 |
| — | stem for 3-4 | $P(x)=x^5-x^4+x^3-x^2+x-1$ ("উপরের তথ্যের আলোকে ৩ নং ও ৪ নং প্রশ্নের উত্তর দাও") | — | 67 |
| ৩ | MCQ | a factor of $P(x)$: (ক) $x+1$ (খ) $x^2-x-1$ (গ) $x^2+x-1$ (ঘ) $x-1$ | 1 | 67 |
| ৪ | MCQ | value of $P(-2)$: (ক) $-63$ (খ) $-55$ (গ) $-47$ (ঘ) $-31$ | 1 | 67 |
| ৫ | creative (ক-খ-গ) | $P(a,b,c)=(a+b+c)(ab+bc+ca)$, $Q=a^{-3}+b^{-3}+c^{-3}-3a^{-1}b^{-1}c^{-1}$: ক) is $P$ cyclic and symmetric, with reason; খ) $Q=0$ ⇒ $a=b=c$ or $ab+bc+ca=0$; গ) $P(a,b,c)=abc$ ⇒ $\dfrac{1}{(a+b+c)^7}=\dfrac1{a^7}+\dfrac1{b^7}+\dfrac1{c^7}$ | 3 | 67 |
| ৬ | creative (ক-খ-গ) | $P(x)=18x^3+bx^2-x-2$, $Q(x)=4x^4+12x^3+7x^2-3x-2$: ক) degree of the quotient $\dfrac{Q(x)}{P(x)}$; খ) $3x+2$ a factor of $P(x)$ ⇒ find $b$; গ) $\dfrac{8x^2-2}{Q(x)}$ into partial fractions | 3 | 67 |
| ৭ | short (3 independent parts) | ক) $x-2$ a factor of $x^4-5x^3+7x^2-a$ ⇒ show $a=4$; খ) factorise $4a^4+12a^3+7a^2-3a-2$; গ) simplify $\dfrac{a^2}{(a-b)(a-c)}+\dfrac{b^2}{(b-c)(b-a)}+\dfrac{c^2}{(c-a)(c-b)}$ | 3 | 67 |

## Remarks for writers

- No printed answers anywhere: verify each result twice (sympy + substitution / second method). Unofficial reference
  values are in answers.md section B.
- Misprints / oddities seen in the textbook (do not copy them):
  - p63 উদাহরণ ২৭: the equation labels are off — the assumed identity carries no label, the cleared identity is labelled (1),
    and the text then refers to "(2)". Use (1) for the assumed form and (2) for the cleared identity.
  - p62 heading of case খ drops the word "হর" ("লবের ঘাত অপেক্ষা ক্ষুদ্রতর" should read "লবের ঘাত হর অপেক্ষা ক্ষুদ্রতর", as on p61).
  - p55 উদাহরণ ১৫, second method: the last term is printed $b^2(b-b)$ (i.e. $ab(a-b)$ with $a=b$) — fine, just terse.
  - p67 নমুনা প্রশ্ন: the shared stem of MCQ 3-4 is printed *before* the line that announces it; MCQ 1-2 use "ক)" and
    MCQ 3-4 use "(ক)" option style.
  - p46 দ্রষ্টব্য (খ) calls the exact quotient $R(x)$, while the ভাগ সূত্র below it uses $F(x)$ for quotient and $R(x)$ for remainder.
  - অনুশীলনী ২ Q১: the claim needs $r\ne0$, which follows from $P(0)=a\ne0$.
  - অনুশীলনী ২ Q৮(গ) relies on $a=2$ from (খ); নমুনা প্রশ্ন Q৬(গ) is independent of $b$.
  - কাজ p53 জ(৪): $x^4+3x^3+5x^2+8x+5=(x+1)(x^3+2x^2+3x+5)$ and the cubic has no rational root (stop there).
  - কাজ p58 ক(৮) is the same expression as উদাহরণ ১৬.
