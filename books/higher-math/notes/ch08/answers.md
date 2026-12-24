# অধ্যায় ৮ «ত্রিকোণমিতি» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

## A. What the textbook prints

**The textbook prints NO answers for any exercise of this chapter.**

- There is no উত্তরমালা at the back of the book (PDF 338-342 are an appendix).
- Nothing is printed next to or after the questions of অনুশীলনী ৮.১ (PDF 164-165), অনুশীলনী ৮.২ (PDF 180-181),
  অনুশীলনী ৮.৩ (PDF 194-196) or নমুনা প্রশ্ন (PDF 196-197). All pages 151-197 were read; no answer list exists.
- Therefore **every question below has NO entry in a key**; each answer must rest on the writer's own working,
  verified twice by independent means.

### Questions with NO key entry (i.e. all of them)

| Exercise | Questions without a printed answer |
|---|---|
| অনুশীলনী ৮.১ | ১ (ক i-iii, খ i-iii), ২, ৩, ৪, ৫, ৬, ৭, ৮, ৯, ১০, ১১, ১২, ১৩ |
| অনুশীলনী ৮.২ | ১ (ক, খ), ২, ৩, ৪, ৫, ৬ (ক-চ), ৭, ৮, ৯, ১০, ১১ (ক-ঘ), ১২ |
| অনুশীলনী ৮.৩ | ১, ২, ৩ (ক-জ), ৪ (ক-ঙ), ৫ (ক-ঙ), ৬ (ক-ঘ), ৭ (ক-ঘ), ৮ (ক-ঙ), ৯ (ক-ছ), ১০ (ক-গ), ১১ |
| নমুনা প্রশ্ন | ১, ২, ৩, ৪, ৫ (ক-গ), ৬ (ক-গ), ৭ (ক-ঘ) |

## B. Target values that the QUESTIONS themselves state (printed in the question text, usable as a check)

These are "prove / show that" questions: the right-hand side is printed in the question.

| Exercise | Q | Printed target |
|---|---|---|
| ৮.১ | ২ | $\dfrac{D}{180}=\dfrac{R}{\pi}$ |
| ৮.১ | ১১ (hint) | one division of the clock $=\dfrac{360^\circ}{60}=6^\circ$; at 9:30 the gap between the hands is $\left(15+2\tfrac12\right)=17\tfrac12$ divisions |
| ৮.২ | ৬ক | $\tan A+\cot A=\sec A\,\mathrm{cosec}\,A$ |
| ৮.২ | ৬খ | $\sqrt{\dfrac{1+\cos\theta}{1-\cos\theta}}=\mathrm{cosec}\,\theta+\cot\theta=\sqrt{\dfrac{\sec\theta+1}{\sec\theta-1}}$ |
| ৮.২ | ৬গ | $\sqrt{\dfrac{1-\sin A}{1+\sin A}}=\sec A-\tan A$ |
| ৮.২ | ৬ঘ | $\sec^4\theta-\sec^2\theta=\tan^4\theta+\tan^2\theta$ |
| ৮.২ | ৬ঙ | $(\sec\theta-\cos\theta)(\mathrm{cosec}\,\theta-\sin\theta)(\tan\theta+\cot\theta)=1$ |
| ৮.২ | ৬চ | $\dfrac{\tan\theta+\sec\theta-1}{\tan\theta-\sec\theta+1}=\tan\theta+\sec\theta$ |
| ৮.২ | ৭ | $\tan A=\dfrac{\pm b}{\sqrt{a^2-b^2}}$ |
| ৮.২ | ৮ | $\cos\theta+\sin\theta=\sqrt2\cos\theta$ |
| ৮.২ | ১০ | $\sin\theta=\dfrac{x^2-1}{x^2+1}$ |
| ৮.৩ | ৪ক | $\cos\dfrac{17\pi}{10}+\cos\dfrac{13\pi}{10}+\cos\dfrac{9\pi}{10}+\cos\dfrac{\pi}{10}=0$ |
| ৮.৩ | ৪খ | $\sin^2\dfrac{\pi}{7}+\sin^2\dfrac{5\pi}{14}+\sin^2\dfrac{8\pi}{7}+\sin^2\dfrac{9\pi}{14}=2$ |
| ৮.৩ | ৪গ | $\sin\dfrac{7\pi}{3}\cos\dfrac{13\pi}{6}-\cos\dfrac{5\pi}{3}\sin\dfrac{11\pi}{6}=1$ |
| ৮.৩ | ৪ঘ | $\sin\dfrac{13\pi}{3}\cos\dfrac{13\pi}{6}-\sin\dfrac{11\pi}{6}\cos\left(-\dfrac{5\pi}{3}\right)=1$ |
| ৮.৩ | ৪ঙ | $\dfrac{\sin\theta+\cos\theta}{\sec\theta+\tan\theta}=\dfrac{14}{5}$ |
| নমুনা | ৫ক | $\tan 2A=\dfrac{2\tan A}{1-\tan^2A}$ for $A=\dfrac{\pi}{3}$ |
| নমুনা | ৫খ | $a\sin\theta+b\cos\theta=\pm\sqrt{a^2+b^2-p^2}$ |
| নমুনা | ৬খ | $p^n+q^n=2$ |

All of these were checked numerically/symbolically by the mapper (sympy) and hold as printed.

## C. Mapper's reference values — NOT FROM THE TEXTBOOK

Computed once by the mapping agent with python/sympy ($\pi=3.1416$ where the book demands it). They are **not** a
textbook key. Writers must still derive and double-check every answer themselves; use this list only to spot a
disagreement that needs a re-check.

### অনুশীলনী ৮.১ ($\pi = 3.1416$, answers are "প্রায়")
- ১ক: (i) $75^\circ30' \approx 1.3177$ rad; (ii) $55^\circ54'53'' \approx 0.9759$ rad; (iii) $33^\circ22'11'' \approx 0.5824$ rad
- ১খ: (i) $\dfrac{8\pi}{13}$ rad $=\dfrac{1440}{13}^\circ = 110^\circ46'9.23''$; (ii) $1.3177$ rad $\approx 75.4985^\circ \approx 75^\circ29'54.5''$ (i.e. about $75^\circ30'$); (iii) $0.9759$ rad $\approx 55.9148^\circ \approx 55^\circ54'53.35''$
- ৩: $2\times3.1416\times2.03 = 12.7549$ m (four decimals: $12.7549$)
- ৪: $6\times3.1416\times0.84 \approx 15.83$ m/s ($\approx 57$ km/h)
- ৫: smallest $\dfrac{\pi}{5}$, largest $\dfrac{\pi}{2}$
- ৬: $\dfrac{2\pi}{9},\ \dfrac{\pi}{3},\ \dfrac{4\pi}{9}$
- ৭: $\approx 561.997 \approx 562$ km
- ৮: $10^\circ6'3'' \approx 0.176293$ rad; distance $\approx 1135.33$ km
- ৯: arc $\approx 52.62$ m; speed $\approx 4.78$ m/s
- ১০: $\approx 0.9991$ km ($\approx 1$ km)
- ১১: $105^\circ=\dfrac{7\pi}{12}$ rad $\approx 1.8326$ rad
- ১২: arc $=60$ m, radius $\approx 57.30$ m, diameter $\approx 114.59$ m
- ১৩: $\approx 1.745$ km ($\approx 1745$ m)

### অনুশীলনী ৮.২
- ১ক: $\dfrac{1}{\sqrt6}=\dfrac{\sqrt6}{6}$; ১খ: $2$
- ২: $\tan\theta=\dfrac34$, $\sin\theta=-\dfrac35$
- ৩: $\cos A=-\dfrac{1}{\sqrt5}$, $\tan A=-2$
- ৪: $\sin A=\dfrac{\sqrt3}{2}$, $\tan A=\sqrt3$
- ৫: $\sin A=-\dfrac{5}{13}$, $\cos A=\dfrac{12}{13}$
- ৯: $\dfrac{x^2+y^2}{x^2-y^2}$
- ১১: ক $\dfrac{27}{4}$; খ $\dfrac{17}{12}$; গ $\dfrac58$; ঘ $\dfrac{5\sqrt3}{6}$ $\left(=\dfrac{1}{\sqrt3}+\dfrac{\sqrt3}{2}\right)$
- ১২: $2$ (reading $\times$ and $\div$ left to right: $\tfrac12\times1\div\tfrac12+1$)

### অনুশীলনী ৮.৩
- ১: (গ) $1$ (taking $A=45^\circ$); ২: (ঘ) $i$ ও $iii$
- ৩: ক $0$; খ $0$; গ অসংজ্ঞায়িত; ঘ $\dfrac{1}{\sqrt3}$; ঙ $\dfrac{2}{\sqrt3}$; চ অসংজ্ঞায়িত; ছ $-\dfrac12$; জ $\dfrac{\sqrt3}{2}$
- ৫: ক $0$; খ $1$; গ $2$; ঘ $2$; ঙ $2$
- ৭: ক $\dfrac{11\pi}{6}$; খ $\dfrac{2\pi}{3},\ \dfrac{4\pi}{3}$; গ $\dfrac{4\pi}{3}$; ঘ $\dfrac{7\pi}{4}$
- ৮ ($0<\theta<\frac{\pi}{2}$): ক $\dfrac{\pi}{6}$; খ $\dfrac{\pi}{3}$; গ $\dfrac{\pi}{6}$; ঘ $\dfrac{\pi}{6},\ \dfrac{\pi}{3}$; ঙ $\dfrac{\pi}{3}$
- ৯ ($0<\theta<2\pi$): ক $\dfrac{2\pi}{3},\dfrac{4\pi}{3}$; খ $\dfrac{\pi}{6},\dfrac{5\pi}{6}$; গ $\dfrac{\pi}{4},\dfrac{3\pi}{4},\dfrac{5\pi}{4},\dfrac{7\pi}{4}$; ঘ $\dfrac{\pi}{4},\dfrac{3\pi}{4},\dfrac{5\pi}{4},\dfrac{7\pi}{4}$; ঙ $\dfrac{\pi}{6},\dfrac{5\pi}{6},\dfrac{7\pi}{6},\dfrac{11\pi}{6}$; চ $\dfrac{\pi}{3},\dfrac{5\pi}{3}$; ছ ($0\le x\le2\pi$) $0,\dfrac{\pi}{3},\pi,\dfrac{5\pi}{3},2\pi$
- ১০: ক $\dfrac{7\pi}{360}\approx0.0611$ rad; খ $\approx393.4$ km; গ one way $\approx149074$ turns, round trip ("আসা যাওয়া") $\approx298148$ turns
- ১১: $\dfrac{7}{\sin15^\circ}=7(\sqrt6+\sqrt2)\approx27.05$ সেমি

### নমুনা প্রশ্ন
- ১: (ক) প্রথম; ২: (খ) $i$ ও $iii$; ৩: (ক) $\dfrac{2b}{a}$; ৪: (ঘ) $\dfrac{b}{\sqrt{a^2-b^2}}$
- ৫গ: $\theta=\dfrac{11\pi}{6}$ (the squared equation also gives $\dfrac{7\pi}{6}$, which fails the original equation)
- ৬ক: $172.5^\circ=172^\circ30'$ $\left(=\dfrac{23\pi}{24}\text{ rad}\right)$ (reflex angle $187.5^\circ$); ৬গ: $-10$
- ৭ক: $\approx56.1211^\circ\approx56^\circ7'15.9''$; ৭খ: অসংজ্ঞায়িত; ৭গ: $1$; ৭ঘ: $\dfrac{7\pi}{6}$
