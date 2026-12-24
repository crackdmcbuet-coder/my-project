# অধ্যায় ১৪ «সম্ভাবনা» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

## IMPORTANT: this textbook DOES print an answer key

Contrary to the briefing ("no collected answer key"), the book has a section **«অনুশীলনীর উত্তর»** that starts on
PDF page 321 (printed page ৩১৬) and runs to PDF page 332 (printed ৩২৭). PDF 333 onwards is «স্মরণীয় কয়েকজন গণিতবিদ».
The entries for **অনুশীলনী ১৪** are at the bottom of PDF 331 (printed ৩২৬) and the top of PDF 332 (printed ৩২৭).
Both were re-read at 200 dpi (zoom/z-331.jpg, zoom/z-332.jpg, crops zoom/k1.png, zoom/k2.png); every digit is legible,
nothing is marked [?].

Index of the whole key (for the other chapters): PDF 321: ১.১, ১.২ · 322: ১.২ (contd.), ২ · 323: ৫.১, ৫.২, ৫.৩ ·
324: ৫.৪, ৫.৫, ৫.৬, ৫.৭ · 325: ৫.৭ (contd.), ৬.১, ৬.২ · 326: ৬.২ (contd.), ৬.৩, ৭ · 327: ৭ (contd.), ৮.১, ৮.২, ৮.৩ ·
328: ৮.৩ (contd.), ৯.১, ৯.২, ১০.১ · 329: ১০.১ (contd.), ১০.২ · 330: ১১.১, ১১.২, ১১.৩ · 331: ১১.৪, ১৩, ১৪ ·
332: ১৪ (contd.). No entries at all for chapters ৩, ৪, ১২ and for no «নমুনা প্রশ্ন» section.

## অনুশীলনী ১৪ — printed answers (PDF 331-332)

| প্রশ্ন | অংশ | ছাপা উত্তর | mapper's check |
|---|---|---|---|
| ১ | ক) | $\dfrac{1}{2}$ | agrees ($15/30$) |
| ১ | খ) | $\dfrac{7}{30}$ | agrees (4, 8, 12, 16, 20, 24, 28) |
| ১ | গ) | $\dfrac{3}{30}$ | agrees; printed UNREDUCED, $=\dfrac{1}{10}$ |
| ১ | ঘ) | $\dfrac{4}{15}$ | agrees ($8/30$; numbers 23-30) |
| ২ | — | $\dfrac{1}{38}$ | agrees ($15/570$) |
| ৩ | — | $\dfrac{98}{639}$ | agrees (total $155+386+98=639$) |
| ৪ | ক) | $\dfrac{157}{1897}$ | agrees (total $157+52+1473+215=1897$) |
| ৪ | খ) | $\dfrac{1630}{1897}$ | agrees ($157+1473=1630$) |
| ৪ | গ) | $\dfrac{424}{1897}$ | agrees ($1897-1473=424$) |
| ৫ | ক) | $\dfrac{23}{1000}$ | agrees ($46/2000$) |
| ৫ | খ) | $\dfrac{1}{400}$ | agrees ($5/2000$) |
| ৮ | ক) | $\dfrac{8}{63}$ | agrees ($\frac49\times\frac27$) |
| ৮ | খ) | $\dfrac{25}{63}$ | agrees ($\frac59\times\frac57$) |
| ৯ | — | $\dfrac{4}{45}$ | agrees ($\frac29\times\frac25$) |

All printed answers were confirmed with python `fractions` (exact arithmetic) and by direct counting.

### Questions of অনুশীলনী ১৪ with NO entry in the key

- **৬** (probability tree for 1 coin + 1 die — a drawing)
- **৭** (table to fill in)
- **১০** ক), খ), গ) (all three sub-parts)

## নমুনা প্রশ্ন (PDF 319-320) — NO printed answers at all

Nothing is printed for: বহুনির্বাচনি ১, ২, ৩, ৪; সৃজনশীল ৫ (ক), (খ), (গ); সংক্ষিপ্ত-উত্তর ৬ (ক), (খ), (গ), (ঘ).

## «কাজ» boxes and worked examples

The textbook prints no answers for the three «কাজ» boxes (PDF 314, 315, 317). Worked examples ১-৯ carry their own
answers in the text (listed in outline.md).

## Mapper's own results for everything without a printed answer (verified with python, exact fractions + enumeration)

These are NOT textbook answers — writers must re-derive and verify them independently.

### অনুশীলনী ১৪
- ৬: sample space $\{H1,H2,H3,H4,H5,H6,T1,T2,T3,T4,T5,T6\}$ (coin first, as the question names the coin first); $12$ points,
  each with probability $\dfrac{1}{12}$.
- ৭: one toss: $\{H,T\}$, $P(T)=\dfrac12$. Two tosses: $\{HH,HT,TH,TT\}$, $P(1H)=\dfrac24=\dfrac12$ (exactly one $H$),
  $P(HT)=\dfrac14$. Three tosses: $\{HHH,HHT,HTH,HTT,THH,THT,TTH,TTT\}$, $P(HHT)=\dfrac18$, $P(2H)=\dfrac38$ (exactly two $H$).
- ১০ ক): two tosses, $S=\{LL,LC,CL,CC\}$. $P(\text{exactly one } L)=\dfrac24=\dfrac12$. «একটি $C$ না আসার সম্ভাবনা» is ambiguous:
  complement of "exactly one $C$" $=1-\dfrac12=\dfrac12$; if read as "no $C$ at all" ($LL$) it is $\dfrac14$. State the reading used.
- ১০ খ): four tosses, $16$ sample points: $LLLL, LLLC, LLCL, LLCC, LCLL, LCLC, LCCL, LCCC, CLLL, CLLC, CLCL, CLCC, CCLL, CCLC, CCCL, CCCC$.
- ১০ গ): each toss has $2$ outcomes, so $n$ tosses give $2\times2\times\cdots\times2=2^n$ outcomes (multiplication principle / induction; check $n=1,2,3,4$: $2,4,8,16$).

### নমুনা প্রশ্ন
- ১: $\dfrac16$ → (ক)
- ২: (i) at most one $H$: $\{HT,TH,TT\}$, $\dfrac34=0.75$ true; (ii) at least one $H$: $\{HH,HT,TH\}$, $\dfrac34=0.75$ true; (iii) true → (ঘ) $i, ii, iii$
- ৩: $\dfrac{12}{48}=\dfrac14$ → (ঘ)
- ৪: $\dfrac{12+20}{48}=\dfrac{32}{48}=\dfrac23$ → (খ)
- ৫ (total $8+10+7=25$): (ক) proof of $0\le P(A)\le1$ from $0\le m\le n$; (খ) (১) $\dfrac{8}{25}$, (২) $\dfrac{15}{25}=\dfrac35$;
  (গ) $\dfrac{10}{25}\times\dfrac{9}{24}\times\dfrac{8}{23}\times\dfrac{7}{22}=\dfrac{21}{1265}$ (also $=\binom{10}{4}/\binom{25}{4}=210/12650$)
- ৬: (ক) $\{2,3,4,6\}$: $\dfrac46=\dfrac23$; (খ) at most $2T$: $\dfrac78$; (গ) $\dfrac{1}{12}$; (ঘ) factors of $20$: $1,2,4,5,10,20$ → $\dfrac{6}{20}=\dfrac{3}{10}$

### «কাজ» boxes
- PDF 314 ক): (i) $\dfrac16$ (ii) $\dfrac36=\dfrac12$ (iii) $\{4,5,6\}$: $\dfrac12$ (iv) $\{1,2,3,4\}$: $\dfrac46=\dfrac23$.
  খ) (total $6+5+8=19$): (i) $\dfrac{5}{19}$ (ii) $\dfrac{6}{19}$ (iii) $\dfrac{8}{19}$ (iv) $\dfrac{13}{19}$.
- PDF 315: total $284+106+253+169=812$; not সমাজবিজ্ঞান: $\dfrac{812-253}{812}=\dfrac{559}{812}$ (already in lowest terms).
- PDF 317 ক): $8$ sample points; (i) all three the same $\{HHH,TTT\}$: $\dfrac28=\dfrac14$; (ii) at least $2T$: $\{HTT,THT,TTH,TTT\}$: $\dfrac48=\dfrac12$;
  (iii) at most $2T$ (all but $TTT$): $\dfrac78$. খ): tree die → coin → coin, $6\times2\times2=24$ sample points
  ($1HH,1HT,1TH,1TT,\ldots,6TT$).
