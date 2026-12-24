::: q ৬
$\triangle ABC$ এর $BC$, $CA$ ও $AB$ বাহুর মধ্যবিন্দু যথাক্রমে $D$, $E$, $F$।

(ক) $\overrightarrow{AB}$ ভেক্টরকে $\overrightarrow{BE}$ ও $\overrightarrow{CF}$ ভেক্টরের মাধ্যমে প্রকাশ করো।

(খ) প্রমাণ করো যে, $\overrightarrow{AD}+\overrightarrow{BE}+\overrightarrow{CF}=\underline{0}$

(গ) ভেক্টরের সাহায্যে প্রমাণ করো যে, $F$ বিন্দু দিয়ে অঙ্কিত $BC$ এর সমান্তরাল রেখা অবশ্যই $E$ বিন্দুগামী হবে।
:::
::: sol
::: fig চিত্র: $\triangle ABC$ এর তিন মধ্যমা $AD$, $BE$, $CF$
<svg viewBox="0 0 380 262" width="300" class="anim">
<polygon points="180,30 50,230 330,230" class="fillA"/>
<text x="180" y="20" class="lbl" text-anchor="middle">A</text>
<text x="36" y="244" class="lbl" text-anchor="middle">B</text>
<text x="344" y="244" class="lbl" text-anchor="middle">C</text>
<circle cx="190" cy="230" r="3" class="dot"/>
<circle cx="255" cy="130" r="3" class="dot"/>
<circle cx="115" cy="130" r="3" class="dot"/>
<text x="190" y="250" class="lbl" text-anchor="middle">D</text>
<text x="271" y="128" class="lbl" text-anchor="middle">E</text>
<text x="99" y="128" class="lbl" text-anchor="middle">F</text>
<line x1="180" y1="30" x2="190" y2="230" pathLength="1" class="draw s1 aux"/>
<line x1="180" y1="30" x2="183.6" y2="102" class="arrow s1 aux"/>
<line x1="50" y1="230" x2="255" y2="130" pathLength="1" class="draw s2 hl"/>
<line x1="50" y1="230" x2="123.8" y2="194" class="arrow s2 hl"/>
<line x1="330" y1="230" x2="115" y2="130" pathLength="1" class="draw s3 sC"/>
<line x1="330" y1="230" x2="252.6" y2="194" class="arrow s3 sC"/>
</svg>
:::

**(ক)** ত্রিভুজবিধি অনুসারে, $E$ ও $F$ মধ্যবিন্দু বলে,

$$\begin{aligned}
\overrightarrow{BE} &= \overrightarrow{AE}-\overrightarrow{AB}=\frac12\overrightarrow{AC}-\overrightarrow{AB} &&\cdots(1)\\
\overrightarrow{CF} &= \overrightarrow{AF}-\overrightarrow{AC}=\frac12\overrightarrow{AB}-\overrightarrow{AC} &&\cdots(2)
\end{aligned}$$

$\overrightarrow{AC}$ বাদ দিতে (1) কে $2$ দিয়ে গুণ করে (2) এর সাথে যোগ করি:

$$\begin{aligned}
2\overrightarrow{BE}+\overrightarrow{CF} &= \overrightarrow{AC}-2\overrightarrow{AB}+\frac12\overrightarrow{AB}-\overrightarrow{AC} \\
&= -\frac32\overrightarrow{AB}
\end{aligned}$$

$$\therefore \overrightarrow{AB}=-\frac23(2\overrightarrow{BE}+\overrightarrow{CF})=-\frac43\overrightarrow{BE}-\frac23\overrightarrow{CF}$$

**উত্তর:** $\overrightarrow{AB}=-\dfrac43\overrightarrow{BE}-\dfrac23\overrightarrow{CF}$

**(খ)** $\triangle ABD$, $\triangle BCE$ ও $\triangle CAF$-এ ত্রিভুজবিধি প্রয়োগ করে,

$$\begin{aligned}
\overrightarrow{AD} &= \overrightarrow{AB}+\overrightarrow{BD}=\overrightarrow{AB}+\frac12\overrightarrow{BC} \\
\overrightarrow{BE} &= \overrightarrow{BC}+\overrightarrow{CE}=\overrightarrow{BC}+\frac12\overrightarrow{CA} \\
\overrightarrow{CF} &= \overrightarrow{CA}+\overrightarrow{AF}=\overrightarrow{CA}+\frac12\overrightarrow{AB}
\end{aligned}$$

যোগ করে,

$$\begin{aligned}
\overrightarrow{AD}+\overrightarrow{BE}+\overrightarrow{CF} &= \frac32(\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}) \\
&= \frac32(\overrightarrow{AC}+\overrightarrow{CA}) \\
&= \frac32\,\underline{0}=\underline{0}
\end{aligned}$$

**(প্রমাণিত)**

**(গ)** **বিশেষ নির্বচন:** $\triangle ABC$ এর $AB$ ও $CA$ বাহুর মধ্যবিন্দু $F$ ও $E$। প্রমাণ করতে হবে, $F$ দিয়ে অঙ্কিত $BC$ এর সমান্তরাল রেখা $E$ বিন্দু দিয়ে যায়।

**অঙ্কন:** $F$, $E$ যোগ করি।

::: fig চিত্র: $F$ দিয়ে $BC$ এর সমান্তরাল রেখা $AC$ কে $E$ বিন্দুতে ছেদ করে
<svg viewBox="0 0 380 262" width="300" class="anim">
<polygon points="180,30 50,230 330,230" class="fillA"/>
<text x="180" y="20" class="lbl" text-anchor="middle">A</text>
<text x="36" y="244" class="lbl" text-anchor="middle">B</text>
<text x="344" y="244" class="lbl" text-anchor="middle">C</text>
<circle cx="115" cy="130" r="3" class="dot"/>
<text x="99" y="122" class="lbl" text-anchor="middle">F</text>
<line x1="60" y1="130" x2="320" y2="130" class="dash aux s1"/>
<circle cx="255" cy="130" r="3" class="dot s2"/>
<text x="273" y="122" class="lbl s2" text-anchor="middle">E</text>
<line x1="115" y1="130" x2="255" y2="130" pathLength="1" class="draw s3 hl"/>
<line x1="115" y1="130" x2="193.4" y2="130" class="arrow s4 hl"/>
<line x1="50" y1="230" x2="206.8" y2="230" class="arrow s4 hl"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{FE}=\overrightarrow{AE}-\overrightarrow{AF}$ | বিয়োগের ত্রিভুজবিধি |
| ২. $\overrightarrow{FE}=\dfrac12\overrightarrow{AC}-\dfrac12\overrightarrow{AB}=\dfrac12(\overrightarrow{AC}-\overrightarrow{AB})$ | $E$, $F$ মধ্যবিন্দু |
| ৩. $\therefore \overrightarrow{FE}=\dfrac12\overrightarrow{BC}$ | $\overrightarrow{AC}-\overrightarrow{AB}=\overrightarrow{BC}$ |
| ৪. $FE\parallel BC$ | স্কেলার গুণিতক, এবং $F$ বিন্দু $BC$ রেখার উপর নেই |
| ৫. $F$ দিয়ে $BC$ এর সমান্তরাল রেখা একটিই আঁকা যায় | সমান্তরাল রেখার স্বীকার্য |
| ৬. $\therefore$ ঐ রেখাটিই $FE$, অর্থাৎ তা $E$ বিন্দুগামী | ধাপ ৪ ও ৫ **(প্রমাণিত)** |

::: tip অন্যভাবে: আগে থেকে $FE$ না এঁকে
ধরো, $F$ দিয়ে $BC$ এর সমান্তরাল রেখা $AC$ কে $X$ বিন্দুতে ছেদ করে। তাহলে $\overrightarrow{AX}=k\overrightarrow{AC}$ এবং $\overrightarrow{FX}=m\overrightarrow{BC}$ $(k, m$ স্কেলার$)$। এখন $\overrightarrow{AX}=\overrightarrow{AF}+\overrightarrow{FX}$ থেকে

$$k\overrightarrow{AC}=\frac12\overrightarrow{AB}+m(\overrightarrow{AC}-\overrightarrow{AB})$$

$$\text{বা, } (k-m)\overrightarrow{AC}+\left(m-\frac12\right)\overrightarrow{AB}=\underline{0}$$

$\overrightarrow{AB}$ ও $\overrightarrow{AC}$ অশূন্য ও অসমান্তরাল, তাই ১ নং প্রশ্নের ফল অনুযায়ী $m=\dfrac12$ এবং $k=m=\dfrac12$। সুতরাং $\overrightarrow{AX}=\dfrac12\overrightarrow{AC}$, অর্থাৎ $X$-ই মধ্যবিন্দু $E$।
:::
:::

### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৭
(ক) দেখাও যে, $\underline{a}$, $\underline{b}$ প্রত্যেকে অশূন্য ভেক্টর হলে, $\underline{a}=m\underline{b}$ হতে পারে কেবলমাত্র যদি $\underline{a}$, $\underline{b}$ এর সমান্তরাল হয়।

(খ) $A$, $B$, $C$, $D$ বিন্দুগুলোর অবস্থান ভেক্টর যথাক্রমে $\underline{a},\ \underline{b},\ \underline{c},\ \underline{d}$ হলে দেখাও যে, $ABCD$ সামান্তরিক হবে যদি এবং কেবল যদি $\underline{b}-\underline{a}=\underline{c}-\underline{d}$ হয়।

(গ) $\triangle ABC$-এ $BC$ এর মধ্যবিন্দু $D$। দেখাও যে, $\overrightarrow{AB}+\overrightarrow{AC}=2\overrightarrow{AD}$

(ঘ) কোন কোন শর্তে $\underline{u}$ এবং $\underline{v}$ কে বিপরীত ভেক্টর বলা যাবে?
:::
::: sol
**(ক)** ধরি, $\underline{a}=m\underline{b}$, যেখানে $\underline{a}\neq\underline{0}$, $\underline{b}\neq\underline{0}$।

$m=0$ হলে $\underline{a}=0\,\underline{b}=\underline{0}$ হতো, যা অসম্ভব। তাই $m\neq0$।

স্কেলার গুণিতকের সংজ্ঞা অনুসারে $m\underline{b}$ এর ধারক ও $\underline{b}$ এর ধারক অভিন্ন বা সমান্তরাল; $m>0$ হলে দিক একই, $m<0$ হলে দিক বিপরীত। যেহেতু $\underline{a}=m\underline{b}$, তাই $\underline{a}$ এর ধারকও $\underline{b}$ এর ধারকের সাথে অভিন্ন বা সমান্তরাল, অর্থাৎ $\underline{a}$, $\underline{b}$ সমান্তরাল ভেক্টর।

সুতরাং $\underline{a}$, $\underline{b}$ সমান্তরাল না হলে $\underline{a}=m\underline{b}$ হতে পারে না। **(দেখানো হলো)**

::: tip উল্টো দিকটিও সত্য
$\underline{a}$, $\underline{b}$ সমান্তরাল হলে এমন $m$ সত্যিই পাওয়া যায়: দিক একই হলে $m=\dfrac{\lvert\underline{a}\rvert}{\lvert\underline{b}\rvert}$, দিক বিপরীত হলে $m=-\dfrac{\lvert\underline{a}\rvert}{\lvert\underline{b}\rvert}$।
:::

**(খ)** অবস্থান ভেক্টর থেকে $\overrightarrow{AB}=\underline{b}-\underline{a}$ এবং $\overrightarrow{DC}=\underline{c}-\underline{d}$। এখানে $ABCD$ একটি চতুর্ভুজ, তাই $A$, $B$, $C$, $D$ সমরেখ নয়।

::: fig চিত্র: মূলবিন্দু $O$ সাপেক্ষে $A$, $B$, $C$, $D$; $\overrightarrow{AB}$ ও $\overrightarrow{DC}$ সমান
<svg viewBox="0 0 370 250" width="300" class="anim">
<polygon points="120,170 270,170 320,60 170,60" class="fillA"/>
<text x="22" y="240" class="lbl" text-anchor="middle">O</text>
<circle cx="40" cy="230" r="3" class="dot"/>
<text x="114" y="160" class="lbl" text-anchor="middle">A</text>
<text x="284" y="184" class="lbl" text-anchor="middle">B</text>
<text x="332" y="52" class="lbl" text-anchor="middle">C</text>
<text x="162" y="50" class="lbl" text-anchor="middle">D</text>
<line x1="40" y1="230" x2="120" y2="170" class="dash aux s1"/>
<line x1="40" y1="230" x2="270" y2="170" class="dash aux s1"/>
<line x1="40" y1="230" x2="320" y2="60" class="dash aux s1"/>
<line x1="40" y1="230" x2="170" y2="60" class="dash aux s1"/>
<line x1="120" y1="170" x2="270" y2="170" class="s2 hl"/>
<line x1="120" y1="170" x2="204" y2="170" class="arrow s2 hl"/>
<line x1="170" y1="60" x2="320" y2="60" class="s2 hl"/>
<line x1="170" y1="60" x2="254" y2="60" class="arrow s2 hl"/>
</svg>
:::

**প্রথম অংশ (সামান্তরিক হলে শর্তটি সত্য):** $ABCD$ সামান্তরিক হলে বিপরীত বাহু $AB$ ও $DC$ সমান ও সমান্তরাল, এবং $\overrightarrow{AB}$, $\overrightarrow{DC}$ এর দিক একই। তাই

$$\overrightarrow{AB}=\overrightarrow{DC} \quad\Rightarrow\quad \underline{b}-\underline{a}=\underline{c}-\underline{d}$$

**দ্বিতীয় অংশ (শর্তটি সত্য হলে সামান্তরিক):** $\underline{b}-\underline{a}=\underline{c}-\underline{d}$ হলে $\overrightarrow{AB}=\overrightarrow{DC}$। সমান ভেক্টর বলে

- $\lvert\overrightarrow{AB}\rvert=\lvert\overrightarrow{DC}\rvert$, অর্থাৎ $AB=DC$;
- এদের ধারক অভিন্ন বা সমান্তরাল। বিন্দু চারটি সমরেখ নয়, তাই ধারক অভিন্ন নয়; $\therefore AB\parallel DC$।

$ABCD$ চতুর্ভুজের এক জোড়া বিপরীত বাহু সমান ও সমান্তরাল, তাই $ABCD$ সামান্তরিক।

$\therefore ABCD$ সামান্তরিক হবে যদি এবং কেবল যদি $\underline{b}-\underline{a}=\underline{c}-\underline{d}$ হয়। **(দেখানো হলো)**

**(গ)** $\triangle ABD$ ও $\triangle ACD$-এ ত্রিভুজবিধি অনুসারে

$$\overrightarrow{AB}=\overrightarrow{AD}+\overrightarrow{DB},\qquad \overrightarrow{AC}=\overrightarrow{AD}+\overrightarrow{DC}$$

::: fig চিত্র: $D$, $BC$ এর মধ্যবিন্দু; $\overrightarrow{DB}$ ও $\overrightarrow{DC}$ পরস্পর বিপরীত
<svg viewBox="0 0 360 220" width="290">
<polygon points="140,30 50,190 310,190" class="fillA"/>
<text x="140" y="20" class="lbl" text-anchor="middle">A</text>
<text x="36" y="202" class="lbl" text-anchor="middle">B</text>
<text x="324" y="202" class="lbl" text-anchor="middle">C</text>
<text x="180" y="210" class="lbl" text-anchor="middle">D</text>
<circle cx="180" cy="190" r="3" class="dot"/>
<line x1="140" y1="30" x2="89.6" y2="119.6" class="arrow"/>
<line x1="140" y1="30" x2="235.2" y2="119.6" class="arrow"/>
<line x1="140" y1="30" x2="180" y2="190" class="hl"/>
<line x1="140" y1="30" x2="162.4" y2="119.6" class="arrow hl"/>
<line x1="180" y1="190" x2="107.2" y2="190" class="arrow aux"/>
<line x1="180" y1="190" x2="252.8" y2="190" class="arrow aux"/>
</svg>
:::

$D$, $BC$ এর মধ্যবিন্দু, তাই $\overrightarrow{DB}$ ও $\overrightarrow{DC}$ এর দৈর্ঘ্য সমান কিন্তু দিক বিপরীত; অর্থাৎ $\overrightarrow{DB}=-\overrightarrow{DC}$। যোগ করে,

$$\begin{aligned}
\overrightarrow{AB}+\overrightarrow{AC} &= 2\overrightarrow{AD}+\overrightarrow{DB}+\overrightarrow{DC} \\
&= 2\overrightarrow{AD}-\overrightarrow{DC}+\overrightarrow{DC} \\
&= 2\overrightarrow{AD}
\end{aligned}$$

**(দেখানো হলো)**

**(ঘ)** নিচের **তিনটি শর্ত একসাথে** পূরণ হলে $\underline{u}$ ও $\underline{v}$ কে পরস্পরের বিপরীত ভেক্টর বলা যাবে:

1. দৈর্ঘ্য সমান: $\lvert\underline{u}\rvert=\lvert\underline{v}\rvert$;
2. $\underline{u}$ ও $\underline{v}$ এর ধারক রেখা অভিন্ন বা সমান্তরাল;
3. $\underline{u}$ ও $\underline{v}$ এর দিক পরস্পর বিপরীত।

::: fig চিত্র: $\overrightarrow{AB}=\underline{u}$ ও $\overrightarrow{CD}=\underline{v}$ বিপরীত ভেক্টর
<svg viewBox="0 0 340 120" width="280">
<line x1="60" y1="40" x2="280" y2="40" class="hl arrow"/>
<line x1="280" y1="90" x2="60" y2="90" class="aux arrow"/>
<text x="170" y="28" class="lbl" text-anchor="middle" text-decoration="underline">u</text>
<text x="170" y="110" class="lbl" text-anchor="middle" text-decoration="underline">v</text>
<text x="46" y="45" class="lbl" text-anchor="middle">A</text>
<text x="296" y="45" class="lbl" text-anchor="middle">B</text>
<text x="296" y="95" class="lbl" text-anchor="middle">C</text>
<text x="46" y="95" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**উত্তর:** দৈর্ঘ্য সমান, ধারক অভিন্ন বা সমান্তরাল এবং দিক বিপরীত — এই তিন শর্তে। সংক্ষেপে $\underline{v}=-\underline{u}$, অর্থাৎ $\underline{u}+\underline{v}=\underline{0}$।
:::
