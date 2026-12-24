# অধ্যায় ৯ «সূচকীয় ও লগারিদমীয় ফাংশন» — textbook answer key transcription

## Result: the textbook prints NO answers for this chapter

- All of PDF pages 198-227 (printed 193-222) were read, the exercise pages also at 200-500 dpi.
- The book has no collected উত্তরমালা (PDF 338-342 are an appendix).
- Neither **অনুশীলনী ৯.১** (PDF 210-212), nor **অনুশীলনী ৯.২** (PDF 225-226), nor **নমুনা প্রশ্ন** (PDF 227) prints any answer
  next to or after its questions. No MCQ has a marked option.
- Therefore **every question below has NO entry in a key**; every final answer must rest on the writer's own working,
  verified twice by independent means.

## Questions with no printed answer (= all of them)

| exercise | questions without a key entry |
|---|---|
| অনুশীলনী ৯.১ (PDF 210-212) | 1, 2, 3, 4 (ক-খ), 5 (ক-ঙ), 6 (ক-গ), 7 (ক-চ), 8 (ক-গ), 9 (ক-ঘ) — all 9 |
| অনুশীলনী ৯.২ (PDF 225-226) | 1 (ক-গ), 2 (ক-জ; খ has (১), (২)), 3 (ক-চ), 4 (ক-গ), 5, 6 (ক-গ), 7 (ক-গ), 8 (ক-গ) — all 8 |
| নমুনা প্রশ্ন (PDF 227) | 1, 2, 3, 4 (MCQ), 5 (ক-গ), 6 (ক-গ) — all 6 |

## "Built-in" answers: results that the question itself states (show/prove questions)

These are not a key, but the target is printed in the question, so the writer's derivation must end exactly there.

### অনুশীলনী ৯.১
- 1: $\left(a^{\frac{m}{n}}\right)^p = a^{\frac{mp}{n}}$ 2: $\left(a^{\frac{1}{m}}\right)^{\frac{1}{n}} = a^{\frac{1}{mn}}$ 3: $(ab)^{\frac{m}{n}} = a^{\frac{m}{n}} b^{\frac{m}{n}}$
- 4 (ক): $= a - b$ 4 (খ): $= a^{\frac32} + a^{\frac{-3}{2}} - 1$
- 6 (ক): $x^{q-r} \cdot y^{r-p} \cdot z^{p-q} = 1$ 6 (খ): $pqr = 1$ 6 (গ): $xyz = 1$
- 7 (ক): $ax^3 + by^3 + cz^3 = 3axyz$ 7 (খ): $x^3 - 3cx - 2a = 0$ 7 (গ): $3a^3 + 9a = 8$
  7 (ঘ): $\left(\frac{a}{b}\right)^{\frac32} + \left(\frac{b}{a}\right)^{\frac23} = a^{\frac12} + b^{-\frac13}$ 7 (ঙ): $b^3 - 3b^2 - 6b - 4 = 0$ 7 (চ): sum $= 1$
- 5, 8, 9: nothing printed.

### অনুশীলনী ৯.২
- 1 (ক): $= 0$ 1 (খ): $= 8$ 1 (গ): $= b$
- 2 (ক): $a^a b^b c^c = 1$ 2 (খ)(১): $a^{y+z} b^{z+x} c^{x+y} = 1$ 2 (খ)(২): $a^{y^2+yz+z^2} \cdot b^{z^2+zx+x^2} \cdot c^{x^2+xy+y^2} = 1$
  2 (গ): $x = \frac{1+\sqrt5}{2}$ 2 (ঘ): $= 2\log_k(x - \sqrt{x^2-1})$ 2 (ঙ): $x\log_k\left(\frac{b}{a}\right) = \log_k a$
  2 (চ): $(b-c)\log_k p + (c-a)\log_k q + (a-b)\log_k r = 0$ 2 (ছ): $a^a = b^b = c^c$ 2 (জ): $x^y y^x = y^z z^y = z^x x^z$
- 3-8: nothing printed.

### নমুনা প্রশ্ন
- 6 (খ): $2a^3 - 6a = 5$. Everything else: nothing printed.

## Mapper's sanity values (NOT from the textbook — computed once with sympy/by hand; writers must re-derive and re-verify)

### অনুশীলনী ৯.১
- 5 (ক) $\dfrac{a^2-b^2}{ab}$; (খ) $\dfrac{\sqrt a}{b}$; (গ) $1$; (ঘ) $1$; (ঙ) $\left(\dfrac{a}{b}\right)^{a+b}$
- 8 (ক) $xyz = 0$ (since $a^{xyz} = c^z = 1$, $a \ne 1$); (খ) $ab+bc+ca = 0$; (গ) $\dfrac{x}{y} = \dfrac32$
- 9 (ক) $x = 0$ (with $t = 3^x$: $27t^3 + 9t^2 - 36 = 0 \Rightarrow (t-1)(3t^2+4t+4) = 0$);
  (খ) $x = 1, y = 1$; (গ) $x = -2, y = -2$; (ঘ) $x = -1, y = 1$

### অনুশীলনী ৯.২
- 5: domain $(-1, 1)$, range $R$.
- 6 (ক) domain $[-5,5]$, range $[0,5]$; (খ) domain $[-2,2]$, range $[0,4]$ (value $0$ for $x \le 0$, $2x$ for $x > 0$);
  (গ) domain $R$, range $\{-1, 0, 1\}$.
- 4 (ক) inverse $y = \log_2(1-x)$; $f$: domain $R$, range $(-\infty,1)$. (খ) inverse $y = 10^x$; $f$: domain $(0,\infty)$,
  range $R$. (গ) inverse $y = \sqrt{x}$, $x > 0$; $f$: domain $(0,\infty)$, range $(0,\infty)$.
- 7 (reading (ii) as $6^x \cdot \dfrac{6^{y-2}}{3} = 72$, see outline): (ক) $2x + y = 7$, $x + y = 5$; (খ) $x = 2$, $y = 3$;
  (গ) adjacent sides unequal with a right angle → আয়ত; area $6$ sq units; diagonal $\sqrt{13}$ units.
- 8 (ক) domain $R$, range $(0,\infty)$; (গ) inverse $y = \log_2 x$, one-one.

### নমুনা প্রশ্ন
- 1: (ঘ) $x$. 2: (গ) $i$ ও $iii$ (statement (ii) equals $\frac18$, not $2$). 3: (গ) $a = c^{\frac{z}{x}}$. 4: (ক) $\frac1x + \frac1z = \frac2y$.
- 5 (ক) $R$; (খ) $x = 0$; (গ) $q(x) = 3^{x+1}$, domain $R$, range $(0,\infty)$.
- 6 (ক) $m$ (for $m > 0$); (গ) $D_f = (2,\infty)$, $R_f = R$.

### কাজ boxes
- PDF 210: ক(১) $8$, ক(২) $\frac19$; ঘ(১) $x = \frac32$, ঘ(২) $x = \frac13$, ঘ(৩) $x = 5$; ঙ(১) $a$, ঙ(২) $x^3$.
- PDF 216: ক) $a^a b^b c^c = 1$; চ) $A = 2^{\frac32} = 2\sqrt2$.
- PDF 217: ক) (১) $y = 2^x$, (৩) $y = 4^x$, (৫) $y = 5^x$ are exponential; (২) $y = 3x$, (৪) $y = x+3$, (৬) $y = 5x$ are linear.
  খ) only (১) $y = -3^x$ is of exponential type (it is $-1$ times the exponential function $3^x$).
- PDF 219 inverses: ক) $\frac{x-2}{3}$; খ) $\sqrt{x-3}$, $x \ge 3$; গ) $\sqrt[3]{x+1}$; ঘ) $\frac4x$; ঙ) $\frac x3$; চ) $\frac{x+1}{x-2}$;
  ছ) $-\log_2 x$; জ) $\log_4 x$.
- PDF 220: domains $(-2,2)$, $(-3,3)$, $(-4,4)$, $(-5,5)$; range $R$ in each case.
