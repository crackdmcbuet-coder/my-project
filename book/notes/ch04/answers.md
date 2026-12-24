# অধ্যায় ৪ «সূচক ও লগারিদম» — উত্তরমালা (answer key) transcription

Source: textbook উত্তরমালা, PDF page 354 (printed page ৩৪৯). All chapter-4 answers are on that single page
(PDF 353 ends with অনুশীলনী ৩.৫, PDF 355 starts with অনুশীলনী ৫.১). Zoomed at 200 dpi; nothing illegible — no [?] marks.
A bar over a digit ($\bar{2}$) is the textbook's notation for a negative characteristic (পূর্ণক).

"Checked" remarks below are the mapper's own sympy/float verification, not part of the key.

## অনুশীলনী ৪.১ (questions PDF 85–86)

| প্রশ্ন | উত্তর (key) | checked |
|---|---|---|
| ১ | $27$ | ok |
| ২ | $\sqrt{7}$ | ok |
| ৩ | $\dfrac{10}{7}$ | ok |
| ৪ | $\dfrac{ab}{3a+2b}$ | ok |
| ৫ | $\dfrac{a^8}{b^4}$ | ok |
| ৬ | $1$ | ok |
| ৭ | $4$ | ok |
| ৮ | $\dfrac{1}{9}$ | ok |
| ১৭ | $\dfrac{3}{2}$ | ok |
| ১৮ | $3$ | ok |
| ১৯ | $5$ | ok |
| ২০ | $0, 1$ | ok |

**NO entry in the key:** ৯, ১০, ১১, ১২, ১৩, ১৪, ১৫ (প্রমাণ করো), ১৬ (দেখাও যে), ২১ (ক, খ), ২২ (ক, খ, গ).

Mapper-computed values for the unkeyed numeric parts (verify again when solving):
- ২১ (ক): $\dfrac{1}{2}$  (reading the expression as $\left(\frac PQ\right)^{a+b}\times\left(\frac QR\right)^{b+c}\div\left\{2(RP)^{a-c}\right\}$)
- ২২ (ক): $X=\dfrac{ab}{3a+2b}$ (same as প্রশ্ন ৪) · ২২ (গ): $Z=25+25^x=30 \Rightarrow x=\dfrac12$

## অনুশীলনী ৪.২ (questions PDF 91)

| প্রশ্ন | উত্তর (key) | checked |
|---|---|---|
| ১ (ক) | $4$ | ok |
| ১ (খ) | $\dfrac{1}{3}$ | ok |
| ১ (গ) | $\dfrac{1}{2}$ | ok |
| ১ (ঘ) | $4$ | ok |
| ১ (ঙ) | $\dfrac{5}{6}$ | ok |
| ২ (ক) | $125$ | ok |
| ২ (খ) | $5$ | ok |
| ২ (গ) | $4$ | ok |
| ৪ (ক) | $\log_{10}2$ | ok |
| ৪ (খ) | $\dfrac{13}{15}$ | ok |
| ৪ (গ) | $0$ | ok |

**NO entry in the key:** ৩ (ক, খ, গ) (দেখাও যে), ৫ (ক, খ, গ).

Mapper-computed values for the unkeyed numeric parts of প্রশ্ন ৫ ($x=2,y=3,z=5,w=7$):
- ৫ (ক): $\log_3\sqrt{y^3}=\log_3\sqrt{27}=\dfrac32$
- ৫ (খ): $7\log\dfrac{10}{9}-2\log\dfrac{25}{12}+3\log\dfrac{81}{80}=-\log 2=\log\dfrac12\ (\approx -0.30103)$.
  Careful: the middle fraction is $\dfrac{z^2}{x^2y}=\dfrac{25}{12}$, NOT $\dfrac{25}{24}$ as in প্রশ্ন ৪ (ক), so the result is $-\log 2$, not $\log 2$.
- ৫ (গ): both sides equal $\dfrac32$ (proof; same pattern as পাঠ্যবইয়ের উদাহরণ ১০).

## অনুশীলনী ৪.৩ (questions PDF 96)

| প্রশ্ন | উত্তর (key) | checked |
|---|---|---|
| ৬ (ক) | $6.530\times10^{3}$ | ok |
| ৬ (খ) | $6.0831\times10^{1}$ | ok |
| ৬ (গ) | $2.45\times10^{-4}$ | ok |
| ৬ (ঘ) | $3.75\times10^{7}$ | ok |
| ৬ (ঙ) | $1.4\times10^{-7}$ | ok |
| ৭ (ক) | $100000$ | ok |
| ৭ (খ) | $0.00001$ | ok |
| ৭ (গ) | $25300$ | ok |
| ৭ (ঘ) | $0.009813$ | ok |
| ৭ (ঙ) | $0.0000312$ | ok |
| ৮ (ক) | $3$ | ok |
| ৮ (খ) | $1$ | ok |
| ৮ (গ) | $0$ | ok |
| ৮ (ঘ) | $\bar{2}$ | ok |
| ৮ (ঙ) | $\bar{5}$ | ok |
| ৯ (ক) | পূর্ণক $1$, অংশক $.43136$ | ok ($\log 27=1.43136$) |
| ৯ (খ) | পূর্ণক $1$, অংশক $.80035$ | ok ($\log 63.147=1.80035$) |
| ৯ (গ) | পূর্ণক $0$, অংশক $.14768$ | ok ($\log 1.405=0.14768$) |
| ৯ (ঘ) | পূর্ণক $\bar{2}$, অংশক $.65896$ | ok ($\log 0.0456=-1.34104$) |
| ৯ (ঙ) | পূর্ণক $\bar{4}$, অংশক $.82802$ | ok ($\log 0.000673=-3.17198$) |
| ১০ (ক) | $1.66706$ | ok ($\log 46.458$) |
| ১০ (খ) | $\bar{1}.64562$ | **KEY MISPRINT**: $\log(0.79\times0.56)=\log 0.4424=-0.35418=\bar{1}.64582$ |
| ১০ (গ) | $0.81358$ | ok ($\log 6.51$) |
| ১০ (ঘ) | $\bar{3}.78888$ | ok ($\log 0.00615=-2.21112$) |
| ১১ (ক) | $0.95424$ | ok ($2\times0.47712$) |
| ১১ (খ) | $1.44710$ | **see note** |
| ১১ (গ) | $1.62325$ | **see note** |

**NO entry in the key:** ১, ২, ৩, ৪, ৫ (বহুনির্বাচনি).
Mapper-computed MCQ answers: ১ → (খ) $a\neq0$; ২ → (ঘ) $\sqrt[3]{25}$; ৩ → (গ) $a>0,\ a\neq1$; ৪ → (গ) $1\le a<10$; ৫ → (ঘ) $\bar3$.

**Note on প্রশ্ন ১১.** The question prints $\log 7 = 0.85410$; the true value is $\log 7 = 0.84510$ (digits transposed in the question).
- With the printed $0.85410$: $\log 28 = 2(0.30103)+0.85410 = 1.45616$, $\log 42 = 0.30103+0.47712+0.85410 = 1.63225$.
- With the true $0.84510$: $\log 28 = 1.44716$, $\log 42 = 1.62325$.
- The key's (গ) $1.62325$ agrees with the TRUE value, so the key was computed with $0.84510$; the key's (খ) $1.44710$ is then a
  further small misprint for $1.44716$ (actual $\log 28 = 1.447158$).

## নমুনা প্রশ্ন (PDF 97) — NO entries in the key at all

Mapper-computed answers (verify again when solving):
- বহুনির্বাচনি ১: $\log_x 4=2 \Rightarrow x^2=4,\ x>0 \Rightarrow x=2$ → (ক)
- বহুনির্বাচনি ২: $a=\log_2 3,\ b=\log_2 5$. (i) $\dfrac ab=\log_5 3$ — সত্য; (ii) $a+b=\log_2 15\neq\log_2 8$ — মিথ্যা;
  (iii) $a^2+b^2\approx 2.512+5.391=7.903\neq 8$ — মিথ্যা. Only (i) is true, and **none of the four printed options (ক) i ও ii, (খ) i ও iii, (গ) ii ও iii, (ঘ) i, ii ও iii matches** — the question as printed is faulty.
- বহুনির্বাচনি ৩ ($0.0225$): $2.25\times10^{-2}$ → (গ)
- বহুনির্বাচনি ৪: পূর্ণক $\bar2$ → (ক)
- সৃজনশীল ৫: (ক) $\log_{\sqrt3}9=4$; (খ) লব $=\log 3+3\log 5$, so $A=1$; (গ) $B=8\cdot3^x=72 \Rightarrow x=2$
- সংক্ষিপ্ত-উত্তর ৬: (ক) প্রমাণ ($25^n-4=(5^n-2)(5^n+2)$); (খ) $x=2$ (for $a>0,\ a\neq1$); (গ) $y=\sqrt3$; (ঘ) $1234567$ has $7$ digits → পূর্ণক $6$
