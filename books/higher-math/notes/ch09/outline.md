# অধ্যায় ৯ «সূচকীয় ও লগারিদমীয় ফাংশন (Exponential and Logarithmic Function)» — outline

PDF pages 198-227 (printed pages 193-222). Chapter 10 starts on PDF 228.
The textbook's headings are un-numbered. There are no উপপাদ্য and no সম্পাদ্য; the numbered results are **সূত্র ১-১০**,
**অনুসিদ্ধান্ত ১-২**, **সংজ্ঞা ১-৬** (plus un-numbered সংজ্ঞা of মূল, লগারিদম, লগারিদমিক ফাংশন), **উদাহরণ ১-৩৬** and
**9 কাজ boxes** (PDF 203, 210, 216, 217, 218, 219, 220, 222, 225). Exercises: **অনুশীলনী ৯.১** (PDF 210-212, 9 questions), **অনুশীলনী ৯.২** (PDF 225-226, 8 questions),
**নমুনা প্রশ্ন** (PDF 227, 6 questions). No answers are printed anywhere (see answers.md).

Order in the book: indices theory (198-210) → অনুশীলনী ৯.১ → logarithm (212-216) → exponential / logarithmic /
absolute-value functions (216-221) → graphs of functions (221-225) → অনুশীলনী ৯.২ → নমুনা প্রশ্ন.

## (a) THEORY

### PDF 198 (printed 193)
- Chapter title; intro (uses: population growth, compound interest).
- Learning goals (9 bullets): explain rational and irrational exponents; prove and apply the laws for them; explain the
  relation between exponent and logarithm; prove and apply the laws of logarithm; change the base of a logarithm;
  explain exponential, logarithmic and absolute-value functions and solve problems; be keen to draw graphs of
  functions; present these functions by graphs; find log and antilog with a calculator.
- Heading **মূলদ ও অমূলদ সূচক**: recalled notation $R$ (real numbers), $N$ (natural numbers), $Z$ (integers), $Q$ (rational numbers).

### PDF 199 (printed 194)
- Meaning of $a^n$: $a$ an integer or fraction (positive or negative), $n$ a positive integer;
  $a^n = a \cdot a \cdot a \cdots$ ($n$ times); $a$ = **নিধান বা ভিত্তি (base)**, $n$ = **ঘাত বা সূচক (exponent)**.
  Illustrations: $3^4$ (base $3$, exponent $4$), $\left(\frac23\right)^4$ (base $\frac23$, exponent $4$).
- **সংজ্ঞা** (for all $a \in R$): ১. $a^1 = a$; ২. $a^n = a \cdot a \cdots a$ ($n$ factors), $n \in N$, $n > 1$.
- Sub-heading **অমূলদ সূচক**: $a^x$ ($a > 0$) is fixed so that for rational approximations $p$ of $x$, $a^p$ approximates
  $a^x$. Example $3^{\sqrt5}$ with $\sqrt5 = 2.236067977\cdots$:
  $p_1 = 2.23$, $p_2 = 2.236$, $p_3 = 2.2360$, $p_4 = 2.23606$, $p_5 = 2.236067$, $p_6 = 2.2360679$, $p_7 = 2.23606797$;
  $q_1 = 3^{2.23} = 11.5872505$, $q_2 = 3^{2.236} = 11.6638822$, $q_3 = 3^{2.2360} = 11.6638822$,
  $q_4 = 3^{2.23606} = 11.66465109$, $q_5 = 3^{2.236067} = 11.6647407$, $q_6 = 3^{2.2360679} = 11.6647523$,
  $q_7 = 3^{2.23606797} = 11.6647532$; in fact $3^{\sqrt5} = 11.6647533\cdots$ (all checked with python: correct).
- Heading **সূচক সম্পর্কিত সূত্র**
  - **সূত্র ১**: $a \in R$, $n \in N$ ⟹ $a^1 = a$, $a^{n+1} = a^n \cdot a$. Proof from the definition.

### PDF 200 (printed 195)
- **সূত্র ২**: $a \in R$; $m, n \in N$ ⟹ $a^m \cdot a^n = a^{m+n}$. Proof by **গাণিতিক আরোহ পদ্ধতি** on $n$ ($m$ fixed): $n = 1$ by
  সূত্র ১; assume $n = k$; then $a^m \cdot a^{k+1} = a^m(a^k \cdot a) = (a^m \cdot a^k) \cdot a = a^{m+k} \cdot a = a^{m+k+1}$. Boxed; called
  **সূচকের মৌলিক সূত্র**.
- **সূত্র ৩**: $a \in R$, $a \ne 0$; $m, n \in N$, $m \ne n$ ⟹ $\dfrac{a^m}{a^n} = a^{m-n}$ when $m > n$, $= \dfrac{1}{a^{n-m}}$ when $m < n$.
  Proof in two cases using সূত্র ২ and the definition of division.

### PDF 201 (printed 196)
- দ্রষ্টব্য: prove সূত্র ৩ by induction too (like সূত্র ২) — left to the reader.
- **সূত্র ৪**: $a \in R$; $m, n \in N$ ⟹ $(a^m)^n = a^{mn}$. **সূত্র ৫**: $a, b \in R$; $n \in N$ ⟹ $(a \cdot b)^n = a^n \cdot b^n$.
  Both printed without proof: "সূত্রদ্বয় আরোহ পদ্ধতিতে প্রমাণ করো" (they come back as কাজ ক, খ on PDF 203).
- Sub-heading **শূন্য ও ঋণাত্মক পূর্ণ সাংখ্যিক সূচক** — **সংজ্ঞা** ($a \in R$, $a \ne 0$): ৩. $a^0 = 1$; ৪. $a^{-n} = \dfrac{1}{a^n}$, $n \in N$.
- মন্তব্য: the extension is chosen so that $a^m \cdot a^n = a^{m+n}$ stays valid: $m = 0$ forces $a^0 = \frac{a^n}{a^n} = 1$;
  $m = -n$ forces $a^{-n} = \frac{1}{a^n}$.
- **উদাহরণ ১** (ক-চ) — direct use of the laws: $2^5 \cdot 2^6 = 2^{11}$; $\frac{3^5}{3^3} = 3^2$; $\frac{3^3}{3^5} = \frac{1}{3^2}$;
  $\left(\frac54\right)^3 = \frac{5^3}{4^3}$; $(4^2)^7 = 4^{14}$; $(a^2b^3)^5 = a^{10}b^{15}$.
- **উদাহরণ ২** (ক-চ, continues on 202) — zero and negative exponents: $6^0 = 1$; $(-6)^0 = 1$; $7^{-1} = \frac17$; $7^{-2} = \frac{1}{49}$;

### PDF 202 (printed 197)
- … $10^{-1} = \frac{1}{10} = 0.1$; $10^{-2} = \frac{1}{100}$.
- **উদাহরণ ৩** — extend $(a^m)^n = a^{mn}$ to $a \ne 0$, $m \in N$, $n \in Z$: three steps ($n > 0$ assumed; $n = 0$; $n = -k < 0$).
- **উদাহরণ ৪** — show $\dfrac{a^m}{a^n} = a^{m-n}$ for all $m, n \in N$, $a \ne 0$: cases $m > n$, $m < n$, $m = n$.
- দ্রষ্টব্য: the definitions give $a^m$ for every $m \in Z$ ($a \ne 0$).
- **সূত্র ৬** ($a \ne 0$, $b \ne 0$; $m, n \in Z$): ১. $a^m \cdot a^n = a^{m+n}$ ২. $\dfrac{a^m}{a^n} = a^{m-n}$ (continues)

### PDF 203 (printed 198)
- … ৩. $(a^m)^n = a^{mn}$ ৪. $(ab)^n = a^n b^n$ ৫. $\left(\dfrac ab\right)^n = \dfrac{a^n}{b^n}$.
- **কাজ box (PDF 203)** — 4 parts:
  - ক) by induction: $(a^m)^n = a^{mn}$, $a \in R$, $n \in N$.
  - খ) by induction: $(a \cdot b)^n = a^n \cdot b^n$, $a, b \in R$, $n \in N$.
  - গ) by induction: $\left(\frac1a\right)^n = \frac{1}{a^n}$, $a > 0$, $n \in N$; then with $(ab)^n = a^n b^n$ show
    $\left(\frac ab\right)^n = \frac{a^n}{b^n}$, $a, b \in R$, $b > 0$, $n \in N$.
  - ঘ) $a \ne 0$; $m, n \in Z$; accepting $a^m \cdot a^n = a^{m+n}$ for positive integer exponents, show it when
    (১) $m > 0$ and $n < 0$, (২) $m < 0$ and $n < 0$.
- Heading **মূল এর ব্যাখ্যা** — **সংজ্ঞা**: $n \in N$, $n > 1$, $a \in R$; if some $x \in R$ has $x^n = a$, that $x$ is an **$n$তম মূল** of $a$;
  $n = 2$ বর্গমূল, $n = 3$ ঘনমূল.
- **উদাহরণ ৫** (ক-ঘ) — examples of roots: $2$ and $-2$ are 4th roots of $16$; cube root of $-27$ is $-3$; $n$th root of $0$ is $0$;
  $-9$ has no square root.
- Notes: (i) $a > 0$: a unique positive $n$th root, written $\sqrt[n]{a}$ ($\sqrt a$ for $\sqrt[2]{a}$), called **মুখ্য $n$তম মূল**; when $n$ is
  even there is one more root, $-\sqrt[n]{a}$.

### PDF 204 (printed 199)
- (ii) $a < 0$, $n$ odd: exactly one $n$th root, and it is negative (printed "এই মূলকে $-\sqrt[n]{a}$ দ্বারা সূচিত করা হয়" — the leading
  "−" is a stray dash; the root is denoted $\sqrt[n]{a}$, as দ্রষ্টব্য ২ just below confirms); $a < 0$, $n$ even: no $n$th root.
  (iii) $\sqrt[n]{0} = 0$.
- দ্রষ্টব্য: ১. $a > 0 \Rightarrow \sqrt[n]{a} > 0$; ২. $a < 0$, $n$ odd $\Rightarrow \sqrt[n]{a} = -\sqrt[n]{|a|} < 0$.
- **উদাহরণ ৬** — principal root conventions: $\sqrt4 = 2$ ($\sqrt4 \ne -2$); $\sqrt[3]{-8} = -2 = -\sqrt[3]{8}$;
  $\sqrt{a^2} = |a| = a$ when $a \ge 0$, $-a$ when $a < 0$.
- **সূত্র ৭**: $a < 0$, $n \in N$, $n > 1$, $n$ odd ⟹ $\sqrt[n]{a} = -\sqrt[n]{|a|}$. Proof: $\sqrt[n]{a} = \sqrt[n]{-|a|} = \sqrt[n]{(-1)^n|a|} = -\sqrt[n]{|a|}$.
- **উদাহরণ ৭** — value of $-\sqrt[3]{27} = -\sqrt[3]{3^3} = -3$.
- **সূত্র ৮**: $a > 0$, $m \in Z$, $n \in N$, $n > 1$ ⟹ $(\sqrt[n]{a})^m = \sqrt[n]{a^m}$. Proof with $x = \sqrt[n]{a}$, $y = \sqrt[n]{a^m}$:
  $y^n = a^m = (x^n)^m = (x^m)^n$, principal root ⟹ $y = x^m$.
- **সূত্র ৯** (statement): $a > 0$, $\frac mn = \frac pq$ with $m, p \in Z$; $n, q \in N$; $n > 1$, $q > 1$ ⟹ $\sqrt[n]{a^m} = \sqrt[q]{a^p}$.

### PDF 205 (printed 200)
- Proof of সূত্র ৯ ($qm = pn$; $x = \sqrt[n]{a^m}$; $x^{nq} = a^{mq} = a^{pn}$; $(x^q)^n = (a^p)^n$; $x^q = a^p$).
- **অনুসিদ্ধান্ত ১**: $a > 0$; $n, k \in N$; $n > 1$ ⟹ $\sqrt[n]{a} = \sqrt[nk]{a^k}$.
- Heading **মূলদ ভগ্নাংশ সূচক**
  - **সংজ্ঞা ৫**: $a \in R$, $n \in N$, $n > 1$: $a^{\frac1n} = \sqrt[n]{a}$ when $a > 0$, or $a < 0$ and $n$ odd.
  - মন্তব্য: if $(a^m)^n = a^{mn}$ is to stay true, $\left(a^{\frac1n}\right)^n = a$, i.e. $a^{\frac1n}$ must be an $n$th root; the definition
    removes the ambiguity when several roots exist.
  - মন্তব্য: $a < 0$, $n$ odd: $a^{\frac1n} = \sqrt[n]{a} = -\sqrt[n]{|a|} = -|a|^{\frac1n}$.
  - মন্তব্য: even for rational $a$, $a^{\frac1n}$ is usually irrational; approximate values are used.
  - **সংজ্ঞা ৬**: $a > 0$, $m \in Z$, $n \in N$, $n > 1$: $a^{\frac mn} = \left(a^{\frac1n}\right)^m$.
  - দ্রষ্টব্য: $a^{\frac mn} = (\sqrt[n]{a})^m = \sqrt[n]{a^m}$; and if $\frac mn = \frac pq$ then $a^{\frac mn} = a^{\frac pq}$ (by সূত্র ৯).

### PDF 206 (printed 201)
- দ্রষ্টব্য: so $a^r$ is defined for $a > 0$, $r \in Q$, independent of how $r$ is written as a fraction.
- দ্রষ্টব্য: the laws of সূত্র ৬ hold for any exponent.
- **সূত্র ১০** ($a > 0$, $b > 0$; $r, s \in Q$): ক) $a^r \cdot a^s = a^{r+s}$ খ) $\dfrac{a^r}{a^s} = a^{r-s}$ গ) $(a^r)^s = a^{rs}$
  ঘ) $(ab)^r = a^r b^r$ ঙ) $\left(\dfrac ab\right)^r = \dfrac{a^r}{b^r}$. (No proof printed.)
- **অনুসিদ্ধান্ত ২**: ক) $a > 0$; $r_1, \ldots, r_k \in Q$ ⟹ $a^{r_1} \cdot a^{r_2} \cdots a^{r_k} = a^{r_1 + r_2 + \cdots + r_k}$;
  খ) $a_1, \ldots, a_n > 0$; $r \in Q$ ⟹ $(a_1 \cdot a_2 \cdots a_n)^r = a_1^r \cdot a_2^r \cdots a_n^r$.
- **উদাহরণ ৮** — show $a^{\frac mn} \cdot a^{\frac pq} = a^{\frac mn + \frac pq}$ ($a > 0$; $m, p \in Z$; $n, q \in N$; $n > 1$, $q > 1$) by a common denominator $nq$.
- **কয়েকটি প্রয়োজনীয় তথ্য**: (i) $a^x = 1$, $a > 0$, $a \ne 1$ ⟹ $x = 0$; (ii) $a^x = 1$, $a > 0$, $x \ne 0$ ⟹ $a = 1$;
  (iii) $a^x = a^y$, $a > 0$, $a \ne 1$ ⟹ $x = y$; (iv) $a^x = b^x$, $\frac ab > 0$, $x \ne 0$ ⟹ $a = b$.

### PDF 207 (printed 202)
- **উদাহরণ ৯** — $a^x = b$, $b^y = c$, $c^z = a$ ⟹ $xyz = 1$.
- **উদাহরণ ১০** — $a^b = b^a$ ⟹ $\left(\frac ab\right)^{\frac ab} = a^{\frac ab - 1}$; hence $a = 2b$ ⟹ $b = 2$.
- **উদাহরণ ১১** — solve $x^{x\sqrt x} = (x\sqrt x)^x$: $x = \frac94$.
- **উদাহরণ ১২** (continues on 208) — $a^x = b^y = c^z$ and $b^2 = ac$ ⟹ $\frac1x + \frac1z = \frac2y$.

### PDF 208 (printed 203)
- **উদাহরণ ১৩** — prove $\left(\frac{x^b}{x^c}\right)^{b+c} \times \left(\frac{x^c}{x^a}\right)^{c+a} \times \left(\frac{x^a}{x^b}\right)^{a+b} = 1$.
- **উদাহরণ ১৪** — $a^{\frac1x} = b^{\frac1y} = c^{\frac1z}$ and $abc = 1$ ⟹ $x + y + z = 0$ (set the common value $= k$).
- **উদাহরণ ১৫** (continues on 209) — simplify $\dfrac{1}{1 + a^{y-z} + a^{y-x}} + \dfrac{1}{1 + a^{z-x} + a^{z-y}} + \dfrac{1}{1 + a^{x-y} + a^{x-z}}$ $= 1$
  (multiply numerator and denominator by $a^{-y}$, $a^{-z}$, $a^{-x}$).

### PDF 209 (printed 204)
- **উদাহরণ ১৬** — $a = 2 + 2^{\frac23} + 2^{\frac13}$ ⟹ $a^3 - 6a^2 + 6a - 2 = 0$ (cube $a - 2$).
- **উদাহরণ ১৭** — solve $4^x - 3 \cdot 2^{x+2} + 2^5 = 0$: put $2^x = y$, $y^2 - 12y + 32 = 0$, $x = 2, 3$.

### PDF 210 (printed 205) — top
- **কাজ box (PDF 210)** — 7 parts:
  - ক) evaluate (১) $\dfrac{5^{n+2} + 35 \times 5^{n-1}}{4 \times 5^n}$ (২) $\dfrac{3^4 \cdot 3^8}{3^{14}}$
  - খ) show $\left(\dfrac{p^a}{p^b}\right)^{a^2+ab+b^2} \times \left(\dfrac{p^b}{p^c}\right)^{b^2+bc+c^2} \times \left(\dfrac{p^c}{p^a}\right)^{c^2+ca+a^2} = 1$
  - গ) $a = xy^{p-1}$, $b = xy^{q-1}$, $c = xy^{r-1}$ ⟹ $a^{q-r} \cdot b^{r-p} \cdot c^{p-q} = 1$
  - ঘ) solve (১) $4^x - 3^{x-\frac12} = 3^{x+\frac12} - 2^{2x-1}$ (২) $9^{2x} = 3^{x+1}$ (৩) $2^{x+3} + 2^{x+1} = 320$
  - ঙ) simplify (১) $\sqrt[12]{(a^8)\sqrt{(a^6)\sqrt{a^4}}}$ (২) $\left[1 - 1\{1 - (1 - x^3)^{-1}\}^{-1}\right]^{-1}$
  - চ) $\sqrt[x]{a} = \sqrt[y]{b} = \sqrt[z]{c}$ and $abc = 1$ ⟹ $x + y + z = 0$
  - ছ) $a^m \cdot a^n = (a^m)^n$ ⟹ $m(n-2) + n(m-2) = 0$
- then অনুশীলনী ৯.১ starts (see (b)).

### PDF 212 (printed 207) — from the heading **লগারিদম (Logarithm)**
- Etymology: Greek *Logos* (আলোচনা) + *arithmos* (সংখ্যা).
- **সংজ্ঞা**: if $a^x = b$ with $a > 0$, $a \ne 1$, $b > 0$, then $x$ is the $a$-ভিত্তিক লগারিদম of $b$: $x = \log_a b$; and conversely.
- **প্রতিলগ (antilogarithm)**: $b$ is the antilog of $x$ with respect to $a$: $b = \text{antilog}_a x$. The base of log and antilog is often
  left unwritten.
- **উদাহরণ ১৮** — antilog values: $\text{antilog}\,2.82679 = 671.1042668$; $\text{antilog}(9.82672 - 10) = 0.671$;
  $\text{antilog}(6.74429 - 10) = 0.000555$ (base $10$; checked with python).
- দ্রষ্টব্য: a scientific calculator gives approximate logarithms (details are in the general mathematics book).
- $\log_2 64 = 6$ since $2^6 = 64$; $\log_8 64 = 2$ since $8^2 = 64$: the logarithm of the same number differs with the base; any
  positive number other than $1$ can be a base (continues).

### PDF 213 (printed 208)
- … zero and negative numbers have no logarithm.
- দ্রষ্টব্য: for $a > 0$, $a \ne 1$, $b > 0$ the logarithm $\log_a b$ is unique. Hence ক) $\log_a b = x \iff a^x = b$;
  খ) $\log_a(a^x) = x$; গ) $a^{\log_a b} = b$.
- **উদাহরণ ১৯** (ক-ঙ) — exponent form ↔ log form: $4^2 = 16 \Rightarrow \log_4 16 = 2$; $5^{-2} = \frac{1}{25} \Rightarrow \log_5\frac{1}{25} = -2$;
  $10^3 = 1000 \Rightarrow \log_{10}1000 = 3$; $7^{\log_7 9} = 9$; $18 = \log_2(2^{18})$.
- Sub-heading **লগারিদমের সূত্রাবলি** (stated without proof — proved in the general mathematics book):
  ১. $\log_a a = 1$, $\log_a 1 = 0$ ২. $\log_a(M \times N) = \log_a M + \log_a N$ ৩. $\log_a\left(\frac MN\right) = \log_a M - \log_a N$
  ৪. $\log_a(M^N) = N\log_a M$ ৫. $\log_a M = \log_b M \times \log_a b$ [ভিত্তি পরিবর্তনের সূত্র].
- **উদাহরণ ২০** — $\log_2 5 + \log_2 7 + \log_2 3 = \log_2 105$. **উদাহরণ ২১** — $\log_3 20 - \log_3 5 = \log_3 4$.
  **উদাহরণ ২২** — $\log_5 64 = \log_5 2^6 = 6\log_5 2$.
- দ্রষ্টব্য: (i) for $x > 0$, $y > 0$, $a > 0$, $a \ne 1$: $x = y \iff \log_a x = \log_a y$; (ii) $a > 1$, $x > 1 \Rightarrow \log_a x > 0$;

### PDF 214 (printed 209)
- (iii) $0 < a < 1$, $0 < x < 1 \Rightarrow \log_a x > 0$; (iv) $a > 1$, $0 < x < 1 \Rightarrow \log_a x < 0$.
- **উদাহরণ ২৩** — find $x$: ক) $\log_{\sqrt8} x = 3\frac13$ ⟹ $x = 32$; খ) $\log_{10}[98 + \sqrt{x^2 - 12x + 36}] = 2$ ⟹ $x = 4$ or $8$.
- **উদাহরণ ২৪** — show $a^{\log_k b - \log_k c} \times b^{\log_k c - \log_k a} \times c^{\log_k a - \log_k b} = 1$ (take $\log_k$ of the product).
- **উদাহরণ ২৫** (continues on 215) — show $x^{\log_a y} = y^{\log_a x}$ (put $p = \log_a y$, $q = \log_a x$).

### PDF 215 (printed 210)
- **উদাহরণ ২৬** — show $\log_a p \times \log_p q \times \log_q r \times \log_r b = \log_a b$.
- **উদাহরণ ২৭** — show $\dfrac{1}{\log_a(abc)} + \dfrac{1}{\log_b(abc)} + \dfrac{1}{\log_c(abc)} = 1$.
- **উদাহরণ ২৮** — $p = \log_a(bc)$, $q = \log_b(ca)$, $r = \log_c(ab)$ ⟹ $\dfrac{1}{p+1} + \dfrac{1}{q+1} + \dfrac{1}{r+1} = 1$ (uses উদাহরণ ২৭).
- **উদাহরণ ২৯** (continues on 216) — $\dfrac{\log a}{y - z} = \dfrac{\log b}{z - x} = \dfrac{\log c}{x - y}$ ⟹ $a^x b^y c^z = 1$.

### PDF 216 (printed 211)
- **কাজ box (PDF 216)** — 6 parts:
  - ক) $\dfrac{\log a}{b - c} = \dfrac{\log b}{c - a} = \dfrac{\log c}{a - b}$ ⟹ find the value of $a^a \cdot b^b \cdot c^c$
  - খ) $a, b, c$ three consecutive positive integers ⟹ prove $\log(1 + ac) = 2\log b$
  - গ) $a^2 + b^2 = 7ab$ ⟹ show $\log\left(\dfrac{a+b}{3}\right) = \dfrac12\log(ab) = \dfrac12(\log a + \log b)$
  - ঘ) $\log\left(\dfrac{x+y}{3}\right) = \dfrac12(\log x + \log y)$ ⟹ show $\dfrac xy + \dfrac yx = 7$
  - ঙ) $x = 1 + \log_a(bc)$, $y = 1 + \log_b(ca)$, $z = 1 + \log_c(ab)$ ⟹ prove $xyz = xy + yz + zx$
  - চ) $2\log_8(A) = p$, $2\log_2(2A) = q$, $q - p = 4$ ⟹ find $A$
- Heading **সূচকীয়, লগারিদমীয় ও পরমমান ফাংশন**; sub-heading **সূচকীয় ফাংশন**:
  সারণি ১: $x = -2, -1, 0, 1, 2, 3$; $y = -4, -2, 0, 2, 4, 6$. সারণি ২: $x = 0, 1, 2, 3, 4, 5$; $y = 0, 1, 4, 9, 16, 25$.

### PDF 217 (printed 212)
- সারণি ৩: $x = 0, 1, \ldots, 10$; second row $1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024$ (the second row is labelled "$x$" in
  print — it is $y$).
- Reading the tables: সারণি ১ has equal differences → $y = 2x$ (straight line); সারণি ২ → $y = x^2$ (quadratic); সারণি ৩ → $y = 2^x$.
- **Definition**: সূচক ফাংশন $f(x) = a^x$ is defined for all real $x$, where $a > 0$ and $a \ne 1$. Examples printed:
  $y = 2^x$, $10^x$, $x^x$, $e^x$ (the "$x^x$" does not fit the definition — treat as a slip; do not present it as an example).
- দ্রষ্টব্য: domain $(-\infty, \infty)$, range $(0, \infty)$.
- **কাজ box (PDF 217)**:
  - ক) write the exponential function described by each table (some tables are NOT exponential):
    (১) $x = -2, -1, 0, 1, 2$; $y = \frac14, \frac12, 1, 2, 4$ (২) $x = -1, 0, 1, 2, 3$; $y = -3, 0, 3, 6, 9$
    (৩) $x = 1, 2, 3, 4, 5$; $y = 4, 16, 64, 256, 1024$ (৪) $x = -3, -2, -1, 0, 1$; $y = 0, 1, 2, 3, 4$
    (৫) $x = -2, -1, 0, 1, 2$; $y = \frac{1}{25}, \frac15, 1, 5, 25$ (৬) $x = 1, 2, 3, 4, 5$; $y = 5, 10, 15, 20, 25$
  - খ) which one denotes an exponential function: (১) $y = -3^x$ (২) $y = 3x$ (৩) $y = -2x - 3$ (৪) $y = 5 - x$ (৫) $y = x^2 + 1$ (৬) $y = 3x^2$

### PDF 218 (printed 213)
- **$f(x) = 2^x$ এর লেখচিত্র অঙ্কন**: table $x = -3, -2, -1, 0, 1, 2$; $y = \frac18, \frac14, \frac12, 1, 2, 4$; figure (curve through the
  plotted points on a grid, axes $XOX'$, $YOY'$). Observations: (i) $x \to -\infty \Rightarrow y \to 0$ (never $0$);
  (ii) $x \to \infty \Rightarrow y \to \infty$; hence range $(0, \infty)$.
- **কাজ box (PDF 218)** — draw the graph for $-3 \le x \le 3$: ক) $y = 2^{-x}$ খ) $y = 4^x$ গ) $y = 2^{\frac x2}$ ঘ) $y = \left(\frac32\right)^x$
- Sub-heading **লগারিদমীয় ফাংশন**: the exponential function is এক-এক and সার্বিক, so it has a বিপরীত ফাংশন:
  $f(x) = y = a^x \Rightarrow f^{-1}(y) = x = \log_a y$. **সংজ্ঞা**: লগারিদমিক ফাংশন $f(x) = \log_a x$, $a > 0$, $a \ne 1$, $x > 0$.
  Examples $\log_3 x$, $\log_e x$ (printed here as $\log_e x$; later as $\ln x$), $\log_{10} x$.

### PDF 219 (printed 214)
- **$y = \log_2 x$ এর লেখচিত্র অঙ্কন**: it is the inverse of $y = 2^x$, obtained as the reflection of $y = 2^x$ in the line $y = x$
  (figure with $y = 2^x$, $y = x$ and $y = \log_2 x$; plotted points $(1, 0)$, $(2, 1)$ …). Printed "ডোমেন $R = (0, \infty)$ এবং
  রেঞ্জ $D = (-\infty, \infty)$" (odd letters; meaning: domain $(0, \infty)$, range $(-\infty, \infty)$).
- **কাজ box (PDF 219)** — draw the graph and find the inverse function of: ক) $y = 3x + 2$ খ) $y = x^2 + 3$, $x \ge 0$
  গ) $y = x^3 - 1$ ঘ) $y = \dfrac4x$ ঙ) $y = 3x$ চ) $y = \dfrac{2x + 1}{x - 1}$ ছ) $y = 2^{-x}$ জ) $y = 4^x$
- **উদাহরণ ৩০** — domain and range of $f(x) = \dfrac{x}{|x|}$: $D_f = R - \{0\}$, $R_f = \{-1, 1\}$.
- **উদাহরণ ৩১** (continues on 220) — $y = f(x) = \ln\dfrac{a + x}{a - x}$, $a > 0$ ("এবং পূর্ণসংখ্যা"): domain and range. Sign cases
  (i) $a + x > 0$ and $a - x > 0$, (ii) both negative; small number-line figure with $-a$ and $a$.

### PDF 220 (printed 215)
- … (i) gives $(-a, a)$, (ii) gives $\varnothing$; $D_f = (-a, a)$. Range: $e^y = \dfrac{a + x}{a - x} \Rightarrow x = \dfrac{a(e^y - 1)}{e^y + 1}$, real for every
  real $y$; $R_f = R$.
- **কাজ box (PDF 220)** — domain and range of: ক) $y = \ln\dfrac{2 + x}{2 - x}$ খ) $y = \ln\dfrac{3 + x}{3 - x}$ গ) $y = \ln\dfrac{4 + x}{4 - x}$ ঘ) $y = \ln\dfrac{5 + x}{5 - x}$
- Sub-heading **পরমমান**: (treated fully in the general mathematics book) every real $x$ is zero, positive or negative but
  $|x|$ is always zero or positive (definition continues on 221).

### PDF 221 (printed 216)
- $|x| = x$ when $x \ge 0$, $= -x$ when $x < 0$. **উদাহরণ ৩২** — $|0| = 0$, $|3| = 3$, $|-3| = -(-3) = 3$.
- **পরমমান ফাংশন (Absolute Value Function)**: for $x \in R$, $y = f(x) = |x|$ ($= x$ for $x \ge 0$, $-x$ for $x < 0$);
  $D_f = R$, $R_f = [0, \infty)$; V-shaped graph (figure, arms labelled $y = -x$ and $y = x$).
- **উদাহরণ ৩৩** — $f(x) = e^{\frac{-|x|}{2}}$ for $-1 < x < 0$: $D_f = (-1, 0)$, $R_f = (e^{\frac{-1}{2}}, 1)$.
- Heading **ফাংশনের লেখচিত্র**: representing a function geometrically in a plane = drawing its graph. Methods for
  exponential, logarithmic and absolute-value functions.
- **(1) $y = f(x) = a^x$**: (i) $a > 1$: the function is always positive (steps on 222).

### PDF 222 (printed 217)
- (i) $a > 1$ — ধাপ ১: for positive $x$, $f(x)$ grows with $x$; ধাপ ২: $x = 0 \Rightarrow y = a^0 = 1$, point $(0, 1)$; ধাপ ৩: for negative
  $x$ with $|x|$ growing, $f(x)$ decreases, $x \to -\infty \Rightarrow y \to 0$. Figure ($y = a^x$, $a > 1$). $D_f = (-\infty, \infty)$, $R_f = (0, \infty)$.
- (ii) $0 < a < 1$ — ধাপ ১: $x \to \infty \Rightarrow y \to 0$; ধাপ ২: $(0, 1)$ on the curve; ধাপ ৩: $x$ negative and moving left ⟹ $y \to \infty$.
  Illustration $a = \frac12$, $x = -2, -3, \ldots, -n$: $y = 2^2, 2^3, \ldots, 2^n$. Figure ($y = a^x$, $0 < a < 1$). Same $D_f$, $R_f$.
- **কাজ box (PDF 222)** — draw the graph and find domain and range: ক) $f(x) = 2^x$ খ) $f(x) = \left(\frac12\right)^x$
  গ) $f(x) = e^x$, $2 < e < 3$ ঘ) $f(x) = e^{-x}$, $2 < e < 3$ ঙ) $f(x) = 3^x$
- **(2) $f(x) = \log_a x$**: (i) $0 < a < 1$: write $x = a^y$ (steps on 223).

### PDF 223 (printed 218)
- (i) $0 < a < 1$ — ধাপ ১: $y \to \infty \Rightarrow x \to 0$; ধাপ ২: $a^0 = 1 \Rightarrow y = \log_a 1 = 0$, curve through $(1, 0)$; ধাপ ৩:
  $y \to -\infty \Rightarrow x \to \infty$. Figure (decreasing curve). $D_f = (0, \infty)$, $R_f = (-\infty, \infty)$.
- (ii) $a > 1$ — ধাপ ১: $y \to \infty \Rightarrow x \to \infty$; ধাপ ২: through $(1, 0)$; ধাপ ৩: $y \to -\infty \Rightarrow x \to 0$. Figure (increasing
  curve). Same $D_f$, $R_f$.
- **উদাহরণ ৩৪** — graph of $f(x) = \log_{10} x$: through $(1, 0)$; $x \to 0 \Rightarrow y \to -\infty$; $x \to \infty \Rightarrow y \to \infty$; increasing;
  $D_f = (0, \infty)$, $R_f = (-\infty, \infty)$; figure.

### PDF 224 (printed 219)
- **উদাহরণ ৩৫** — graph of $f(x) = \ln x$: same reasoning with $e^0 = 1$; figure.
- **উদাহরণ ৩৬** (continues on 225) — $y = \dfrac{4 - x}{4 + x}$: ক) domain $= R - \{-4\}$; খ) inverse $f^{-1}(x) = \dfrac{4(1 - x)}{1 + x}$;
  গ) $g(x) = \ln y$: domain of $g$ — sign cases (i) $4 - x > 0$ and $4 + x > 0$, (ii) both negative.

### PDF 225 (printed 220) — top
- … (i) gives $(-4, 4)$, (ii) gives $\varnothing$ (printed "$(4, \infty) \cap (-\infty, 4) = \varnothing$" — should read $(-\infty, -4)$); domain $(-4, 4)$.
- **কাজ box (PDF 225)**: ক) draw $y = \log_{10} x$ using the table $x = 0.5, 1, 2, 3, 4, 5, 10, 12$;
  $y = -0.3, 0, 0.3, 0.5, 0.6, 0.7, 1, 1.07$ (printed values are rounded: $\log_{10}3 \approx 0.48$, $\log_{10}12 \approx 1.08$);
  খ) make a similar table for $y = \log_e x$ and draw its graph.
- then অনুশীলনী ৯.২ starts.

## (b) EXERCISES

### অনুশীলনী ৯.১ — PDF 210-212 — 9 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 210 | proof | $\left(a^{\frac mn}\right)^p = a^{\frac{mp}{n}}$; $m, p \in Z$, $n \in N$ | 0 |
| 2 | 210 | proof | $\left(a^{\frac1m}\right)^{\frac1n} = a^{\frac{1}{mn}}$; $m, n \in Z$, $m \ne 0$, $n \ne 0$ | 0 |
| 3 | 210 | proof | $(ab)^{\frac mn} = a^{\frac mn} b^{\frac mn}$; $m \in Z$, $n \in N$ | 0 |
| 4 | 210-211 | proof (দেখাও যে) | ক) $\left(a^{\frac13} - b^{\frac13}\right)\left(a^{\frac23} + a^{\frac13}b^{\frac13} + b^{\frac23}\right) = a - b$; খ) $\dfrac{a^3 + a^{-3} + 1}{a^{\frac32} + a^{\frac{-3}{2}} + 1} = a^{\frac32} + a^{\frac{-3}{2}} - 1$ | 2 (ক-খ) |
| 5 | 211 | short (সরল করো) | five index simplifications (see below) | 5 (ক-ঙ) |
| 6 | 211 | proof (দেখাও যে) | three conditional index identities | 3 (ক-গ) |
| 7 | 211 | proof (দেখাও যে) | six conditional identities with fractional indices / cubes | 6 (ক-চ) |
| 8 | 212 | short (মান নির্ণয়) | find $xyz$; $ab + bc + ca$; $\frac xy$ | 3 (ক-গ) |
| 9 | 212 | short (সমাধান করো) | exponential equation and three exponential systems | 4 (ক-ঘ) |

Exact statements:
- 5 ক) $\dfrac{\left(\frac{a+b}{b}\right)^{\frac{a}{a-b}} \times \left(\frac{a-b}{a}\right)^{\frac{a}{a-b}}}{\left(\frac{a+b}{b}\right)^{\frac{b}{a-b}} \times \left(\frac{a-b}{a}\right)^{\frac{b}{a-b}}}$
  খ) $\dfrac{a^{\frac32} + ab}{ab - b^3} - \dfrac{\sqrt a}{\sqrt a - b}$
  গ) $\dfrac{1}{1 + a^{-m}b^n + a^{-m}c^p} + \dfrac{1}{1 + b^{-n}c^p + b^{-n}a^m} + \dfrac{1}{1 + c^{-p}a^m + c^{-p}b^n}$
  ঘ) $\sqrt[bc]{\dfrac{x^{\frac bc}}{x^{\frac cb}}} \times \sqrt[ca]{\dfrac{x^{\frac ca}}{x^{\frac ac}}} \times \sqrt[ab]{\dfrac{x^{\frac ab}}{x^{\frac ba}}}$
  ঙ) $\dfrac{(a^2 - b^{-2})^a (a - b^{-1})^{b-a}}{(b^2 - a^{-2})^b (b + a^{-1})^{a-b}}$
- 6 ক) $x = a^{q+r}b^p$, $y = a^{r+p}b^q$, $z = a^{p+q}b^r$ ⟹ $x^{q-r} \cdot y^{r-p} \cdot z^{p-q} = 1$
  খ) $a^p = b$, $b^q = c$, $c^r = a$ ⟹ $pqr = 1$
  গ) $a^x = p$, $a^y = q$, $a^2 = (p^y q^x)^z$ ⟹ $xyz = 1$
- 7 ক) $x\sqrt[3]{a} + y\sqrt[3]{b} + z\sqrt[3]{c} = 0$ and $a^2 = bc$ ⟹ $ax^3 + by^3 + cz^3 = 3axyz$
  খ) $x = (a + b)^{\frac13} + (a - b)^{\frac13}$ and $a^2 - b^2 = c^3$ ⟹ $x^3 - 3cx - 2a = 0$
  গ) $a^2 + 2 = 3^{\frac23} + 3^{\frac{-2}{3}}$ and $a \ge 0$ ⟹ $3a^3 + 9a = 8$
  ঘ) $a^2 = b^3$ ⟹ $\left(\dfrac ab\right)^{\frac32} + \left(\dfrac ba\right)^{\frac23} = a^{\frac12} + b^{-\frac13}$
  ঙ) $b = 1 + 3^{\frac23} + 3^{\frac13}$ ⟹ $b^3 - 3b^2 - 6b - 4 = 0$
  চ) $a + b + c = 0$ ⟹ $\dfrac{1}{x^b + x^{-c} + 1} + \dfrac{1}{x^c + x^{-a} + 1} + \dfrac{1}{x^a + x^{-b} + 1} = 1$
- 8 ক) $a^x = b$, $b^y = c$, $c^z = 1$ ⟹ value of $xyz$ খ) $x^a = y^b = z^c$ and $xyz = 1$ ⟹ value of $ab + bc + ca$
  গ) $9^x = 27^y$ ⟹ value of $\dfrac xy$
- 9 ক) $3^{2x+2} + 27^{x+1} = 36$ খ) $5^x + 3^y = 8$, $5^{x-1} + 3^{y-1} = 2$
  গ) $4^{3y-2} = 16^{x+y}$, $3^{x+2y} = 9^{2x+1}$ ঘ) $2^{2x+1} \cdot 2^{3y+1} = 8$, $2^{x+2} \cdot 2^{y+2} = 16$

### অনুশীলনী ৯.২ — PDF 225-226 — 8 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 225 | proof (দেখাও যে) | three logarithm identities | 3 (ক-গ) |
| 2 | 225-226 | proof (দেখাও যে) | eight conditional logarithm identities; খ has (১), (২) | 8 (ক-জ), 9 proofs |
| 3 | 226 | graph | six graphs of transformed $3^x$ | 6 (ক-চ) |
| 4 | 226 | graph + inverse | inverse, graph, domain and range of three functions | 3 (ক-গ) |
| 5 | 226 | short | domain and range of $f(x) = \ln\dfrac{1 - x}{1 + x}$ | 0 |
| 6 | 226 | graph | three absolute-value graphs with domain and range | 3 (ক-গ) |
| 7 | 226 | creative (ক-খ-গ) | two exponential equations → linear system → rectangle | 3 |
| 8 | 226 | creative (ক-খ-গ) | $y = 2^x$: domain/range, graph and properties, inverse | 3 |

Exact statements:
- 1 ক) $\log_k(ab)\log_k\left(\dfrac ab\right) + \log_k(bc)\log_k\left(\dfrac bc\right) + \log_k(ca)\log_k\left(\dfrac ca\right) = 0$
  খ) $\log_{\sqrt a} b \times \log_{\sqrt b} c \times \log_{\sqrt c} a = 8$ গ) $\log_a\log_a\log_a\left(a^{a^{a^b}}\right) = b$
- 2 ক) $\dfrac{\log_k a}{b - c} = \dfrac{\log_k b}{c - a} = \dfrac{\log_k c}{a - b}$ ⟹ $a^a b^b c^c = 1$
  খ) $\dfrac{\log_k a}{y - z} = \dfrac{\log_k b}{z - x} = \dfrac{\log_k c}{x - y}$ ⟹ (১) $a^{y+z} b^{z+x} c^{x+y} = 1$
  (২) $a^{y^2+yz+z^2} \cdot b^{z^2+zx+x^2} \cdot c^{x^2+xy+y^2} = 1$
  গ) $\dfrac{\log_k(1 + x)}{\log_k x} = 2$ ⟹ $x = \dfrac{1 + \sqrt5}{2}$
  ঘ) $\log_k\dfrac{x - \sqrt{x^2 - 1}}{x + \sqrt{x^2 - 1}} = 2\log_k(x - \sqrt{x^2 - 1})$
  ঙ) $a^{3-x} b^{5x} = a^{5+x} b^{3x}$ ⟹ $x\log_k\left(\dfrac ba\right) = \log_k a$
  চ) $xy^{a-1} = p$, $xy^{b-1} = q$, $xy^{c-1} = r$ ⟹ $(b - c)\log_k p + (c - a)\log_k q + (a - b)\log_k r = 0$
  ছ) $\dfrac{ab\log_k(ab)}{a + b} = \dfrac{bc\log_k(bc)}{b + c} = \dfrac{ca\log_k(ca)}{c + a}$ ⟹ $a^a = b^b = c^c$
  জ) $\dfrac{x(y + z - x)}{\log_k x} = \dfrac{y(z + x - y)}{\log_k y} = \dfrac{z(x + y - z)}{\log_k z}$ ⟹ $x^y y^x = y^z z^y = z^x x^z$
- 3 লেখচিত্র অঙ্কন করো: ক) $y = 3^x$ খ) $y = -3^x$ গ) $y = 3^{x+1}$ ঘ) $y = -3^{x+1}$ ঙ) $y = 3^{-x+1}$ চ) $y = 3^{x-1}$
- 4 write the inverse function, draw the graph and find domain and range: ক) $y = 1 - 2^x$ খ) $y = \log_{10} x$ গ) $y = x^2$, $x > 0$
- 5 domain and range of $f(x) = \ln\dfrac{1 - x}{1 + x}$
- 6 graph with domain and range: ক) $f(x) = |x|$ when $-5 \le x \le 5$ খ) $f(x) = x + |x|$ when $-2 \le x \le 2$
  গ) $f(x) = \dfrac{|x|}{x}$ when $x \ne 0$; $f(x) = 0$ when $x = 0$
- 7 given $2^{2x} \cdot 2^{y-1} = 64 \cdots (i)$ and $6^x \cdot \dfrac{6^{y-2}}{3} = 72 \cdots (ii)$ [(ii) is damaged in print — see notes]:
  ক) reduce (i) and (ii) to linear equations in $x$, $y$; খ) solve the two equations and verify; গ) if $x$ and $y$ are the lengths
  of adjacent sides of a quadrilateral (included angle $90^\circ$), state whether it is a rectangle or a square and find its
  area and the length of its diagonal.
- 8 given $y = 2^x$: ক) domain and range; খ) draw the graph and write its properties; গ) find the inverse function, decide
  whether it is one-one, and draw the graph of the inverse function.

### নমুনা প্রশ্ন — PDF 227 — 6 questions (numbering restarts at ১), no printed answers

Sub-headings as printed: **বহুনির্বাচনি প্রশ্ন** (Q1-4), **সৃজনশীল প্রশ্ন** (Q5), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (Q6).
Shared stem printed between Q2 and Q3: "৩ ও ৪ নং প্রশ্নের উত্তর দাও যখন $x, y, z \ne 0$ এবং $a^x = b^y = c^z$".

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| 1 | 227 | MCQ | simplify $\left\{\left(x^{\frac1a}\right)^{\frac{a^2 - b^2}{a - b}}\right\}^{\frac{a}{a+b}}$; options ক) $0$ খ) $1$ গ) $a$ ঘ) $x$ | 4 options |
| 2 | 227 | MCQ (i/ii/iii statements) | for $a, b, p > 0$, $a \ne 1$, $b \ne 1$: (i) $\log_a P = \log_b P \times \log_a b$; (ii) $\log_a\sqrt a \times \log_b\sqrt b \times \log_c\sqrt c = 2$; (iii) $x^{\log_a y} = y^{\log_a x}$; options ক) i ও ii খ) ii ও iii গ) i ও iii ঘ) i, ii ও iii | 4 options |
| 3 | 227 | MCQ (shared stem) | which is correct: ক) $a = b^{\frac yz}$ খ) $a = c^{\frac zy}$ গ) $a = c^{\frac zx}$ ঘ) $a \ne \frac{b^2}{c}$ | 4 options |
| 4 | 227 | MCQ (shared stem) | if $b^2 = ac$: ক) $\frac1x + \frac1z = \frac2y$ খ) $\frac1x + \frac1y = \frac2z$ গ) $\frac1y + \frac1z = \frac2x$ ঘ) $\frac1x + \frac1y = \frac z2$ | 4 options |
| 5 | 227 | creative (ক-খ-গ) | $f(x) = 3^{2x+2}$, $g(x) = 27^{x+1}$: ক) domain of $f$; খ) $f(x) + g(x) = 36$, find $x$; গ) $q(x) = \dfrac{g(x)}{f(x)}$: draw the graph and read domain and range from it | 3 |
| 6 | 227 | short answer | ক) value of $\sqrt[16]{(m^{12})\sqrt{(m^5)\sqrt{m^6}}}$; খ) $a = 2^{\frac13} + 2^{-\frac13}$ ⟹ show $2a^3 - 6a = 5$; গ) $D_f$ and $R_f$ of $f(x) = \ln(x - 2)$ | 3 (ক-গ) |

## (c) Notes for writers

1. **Misprint, অনুশীলনী ৯.২ Q7 (ii)** (PDF 226, checked at 500 dpi): printed as $6^x \cdot \dfrac{6^{y\_\ 2}}{3} = 72$ — the minus sign of
   the exponent has dropped to the baseline. The intended equation is $6^x \cdot \dfrac{6^{y-2}}{3} = 72$: it gives
   $6^{x+y-2} = 216 = 6^3$, i.e. $x + y = 5$, and with (i) $2x + y = 7$ the solution $x = 2$, $y = 3$, which fits part (গ)
   (rectangle, area $6$, diagonal $\sqrt{13}$). The other conceivable reading $6^{\frac y2}$ gives $2x + y = 6$, which contradicts (i).
   Restate the question with $6^{y-2}$ and add one line saying how it is printed.
2. PDF 204 (ii): stray "−" before $\sqrt[n]{a}$ (see theory list). PDF 217: second row of সারণি ৩ labelled $x$ instead of $y$;
   "$x^x$" listed among exponential functions. PDF 219: "ডোমেন $R$ … রেঞ্জ $D$". PDF 225: "$(4, \infty) \cap (-\infty, 4) = \varnothing$" should
   be $(4, \infty) \cap (-\infty, -4)$. PDF 205 last দ্রষ্টব্য prints "$q \in Z, n > 1$" — should be $q \in N$, $q > 1$ (as in সূত্র ৯). PDF 219 উদাহরণ ৩১ says "$a > 0$ এবং পূর্ণসংখ্যা" (the argument does not need $a$ to be an integer).
3. উদাহরণ ৩০ ($\frac{x}{|x|}$, PDF 219) uses $|x|$ before the sub-heading পরমমান (PDF 220-221); the plan puts both in the same
   theory part so the writer can introduce $|x|$ first.
4. The index questions silently assume positive bases ($a, b, c, x, \ldots > 0$, bases $\ne 1$ where exponents are compared,
   denominators $\ne 0$); log questions assume $k > 0$, $k \ne 1$ and positive arguments. State the assumption once in each
   solution where it is used (e.g. ৯.১ Q6 খ needs $a \ne 1$; ৯.১ Q8 ক needs $a \ne 1$ and gives $xyz = 0$; ৯.১ Q8 খ needs the
   common value $\ne 1$; ৯.২ Q2 গ needs $x > 0$; নমুনা Q6 ক needs $m > 0$).
5. নমুনা Q2: the stem declares "$a, b, p > 0$" with a small $p$, the statements use capital $P$, and (ii) uses an undeclared
   base $c$; (ii) equals $\frac12 \cdot \frac12 \cdot \frac12 = \frac18$, so it is false. নমুনা Q3 option ঘ) "$a \ne \frac{b^2}{c}$" cannot be decided
   from the stem alone (it becomes false under Q4's extra condition) — it is not "the correct one".
6. নমুনা Q5 খ is the same equation as অনুশীলনী ৯.১ Q9 ক; নমুনা Q4 is উদাহরণ ১২; নমুনা Q2 (iii) is উদাহরণ ২৫; কাজ (PDF 210) চ is
   উদাহরণ ১৪ in root notation; কাজ (PDF 216) ক is অনুশীলনী ৯.২ Q2 ক with base-free logs; কাজ (PDF 216) ঙ uses উদাহরণ ২৭.
7. কাজ (PDF 217) খ: no option is literally of the form $a^x$; (১) $y = -3^x$ is the only exponential-type one. কাজ (PDF 217) ক:
   tables (২), (৪), (৬) are linear, not exponential — say so.
8. Figures the textbook has (all should be redrawn as SVG, most of them animated: axes → points → curve):
   PDF 218 graph of $y = 2^x$ with plotted points; PDF 219 $y = 2^x$, $y = x$, $y = \log_2 x$ together; PDF 219 number line
   for $(-a, a)$; PDF 221 $y = |x|$; PDF 222 $y = a^x$ for $a > 1$ and for $0 < a < 1$; PDF 223 $y = \log_a x$ for $0 < a < 1$ and
   for $a > 1$, and $y = \log_{10} x$; PDF 224 $y = \ln x$.
   Graphs the solutions need: কাজ PDF 218 (4), কাজ PDF 219 (8, each with its inverse), কাজ PDF 222 (5), কাজ PDF 225 (2);
   অনুশীলনী ৯.২ Q3 (6), Q4 (3, function with inverse), Q6 (3), Q8 (2); নমুনা Q5 গ (1). Compute the curve points with python.
9. The exact printed name of the last block is **নমুনা প্রশ্ন**; the build (render.mjs) treats a `##` heading that starts
   with "নমুনা প্রশ্ন" as an exercise, so the heading `## নমুনা প্রশ্ন` is used as it is. Inside it keep the three printed
   sub-headings (`###`) and the shared stem before Q3.

## (d) Planned parts (reading order)

1. theory `৯.১ পূর্ণসাংখ্যিক সূচক ও সূচকের সূত্র` — PDF 198-203 (to the end of the কাজ box on 203).
2. theory `৯.২ মূল ও মূলদ ভগ্নাংশ সূচক` — PDF 203-206 (from the heading মূল এর ব্যাখ্যা to কয়েকটি প্রয়োজনীয় তথ্য).
3. theory `৯.৩ সূচকের সূত্রের প্রয়োগ` — PDF 207-210 (উদাহরণ ৯-১৭ and the কাজ box on 210).
4. exercise `অনুশীলনী ৯.১` questions 1-5 — PDF 210-211.
5. exercise `অনুশীলনী ৯.১` questions 6-7 — PDF 211.
6. exercise `অনুশীলনী ৯.১` questions 8-9 — PDF 212.
7. theory `৯.৪ লগারিদম ও লগারিদমের সূত্রাবলি` — PDF 212-216 (from the heading লগারিদম to the end of the কাজ box on 216).
8. theory `৯.৫ সূচকীয় ফাংশন` — PDF 216-218 (from the heading on 216 to the end of the কাজ box on 218).
9. theory `৯.৬ লগারিদমীয় ফাংশন ও বিপরীত ফাংশন` — PDF 218-219 (from the sub-heading লগারিদমীয় ফাংশন to the end of the কাজ box on 219).
10. theory `৯.৭ ডোমেন-রেঞ্জ নির্ণয় ও পরমমান ফাংশন` — PDF 219-221 (উদাহরণ ৩০ to উদাহরণ ৩৩).
11. theory `৯.৮ ফাংশনের লেখচিত্র` — PDF 221-225 (from the heading ফাংশনের লেখচিত্র to the end of the কাজ box on 225).
12. exercise `অনুশীলনী ৯.২` questions 1-2 — PDF 225-226.
13. exercise `অনুশীলনী ৯.২` questions 3-5 — PDF 226.
14. exercise `অনুশীলনী ৯.২` questions 6-8 — PDF 226.
15. exercise `নমুনা প্রশ্ন` questions 1-6 — PDF 227.
