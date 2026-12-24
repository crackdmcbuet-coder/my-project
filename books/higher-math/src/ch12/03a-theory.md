## ১২.৩ স্কেলার গুণিতক, বণ্টন সূত্র ও অবস্থান ভেক্টর

### ভেক্টরের স্কেলার গুণিতক

::: concept সহজ ভাষায়: ভেক্টরকে টেনে লম্বা, ছোট বা উল্টো করা
ধরো $\underline{u}$ মানে "পূর্ব দিকে $1$ কদম"। তাহলে

- $3\underline{u}$ মানে পূর্ব দিকে $3$ কদম: দিক একই, দৈর্ঘ্য $3$ গুণ;
- $\dfrac12\underline{u}$ মানে পূর্ব দিকে আধা কদম: দিক একই, দৈর্ঘ্য অর্ধেক;
- $-2\underline{u}$ মানে **পশ্চিম** দিকে $2$ কদম: দৈর্ঘ্য $2$ গুণ, দিক উল্টো;
- $0\underline{u}$ মানে কোথাও না যাওয়া: শূন্য ভেক্টর।

অর্থাৎ সংখ্যাটির **পরম মান** ঠিক করে ভেক্টর কত গুণ লম্বা হবে, আর **চিহ্ন** ঠিক করে দিক একই থাকবে, না উল্টে যাবে।
:::

::: formula ভেক্টরের সংখ্যা গুণিতক বা স্কেলার গুণিতক (Scalar multiple of a vector)
$\underline{u}$ যেকোনো ভেক্টর ও $m$ যেকোনো বাস্তব সংখ্যা হলে $m\underline{u}$ একটি ভেক্টর, যেখানে

১. $m=0$ হলে $m\underline{u}=\underline{0}$ (শূন্য ভেক্টর)।

২. $m\neq0$ হলে $m\underline{u}$ এর দৈর্ঘ্য $\underline{u}$ এর দৈর্ঘ্যের $\lvert m\rvert$ গুণ, অর্থাৎ $\lvert m\underline{u}\rvert=\lvert m\rvert\,\lvert \underline{u}\rvert$; $m\underline{u}$ ও $\underline{u}$ এর ধারক অভিন্ন; এবং

- (ক) $m>0$ হলে $m\underline{u}$ এর দিক $\underline{u}$ এর দিকের **একমুখী**;
- (খ) $m<0$ হলে $m\underline{u}$ এর দিক $\underline{u}$ এর দিকের **বিপরীত**।
:::

::: fig চিত্র: $\underline{u}$ এর কয়েকটি স্কেলার গুণিতক
<svg viewBox="0 0 470 230" width="470" class="anim">
<line x1="140" y1="18" x2="140" y2="222" class="dash lead"/>
<circle cx="140" cy="40" r="3" class="dot s1"/>
<line x1="140" y1="40" x2="195" y2="40" class="arrow thick  s1"/>
<text x="167.5" y="32" class="lbl  s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<text x="280" y="45" class="bn  s1" text-anchor="start">মূল ভেক্টর</text>
<circle cx="140" cy="82" r="3" class="dot s2"/>
<line x1="140" y1="82" x2="250" y2="82" class="arrow thick sA s2"/>
<text x="195" y="74" class="lbl tA s2" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="280" y="87" class="bn tA s2" text-anchor="start">দৈর্ঘ্য 2 গুণ, একই দিক</text>
<circle cx="140" cy="124" r="3" class="dot s3"/>
<line x1="140" y1="124" x2="167.5" y2="124" class="arrow thick sC s3"/>
<text x="184" y="129" class="lbl tC s3" text-anchor="middle"><tspan class="num" font-style="normal">½</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="280" y="129" class="bn tC s3" text-anchor="start">দৈর্ঘ্য অর্ধেক, একই দিক</text>
<circle cx="140" cy="166" r="3" class="dot s4"/>
<line x1="140" y1="166" x2="85" y2="166" class="arrow thick sB s4"/>
<text x="112.5" y="158" class="lbl tB s4" text-anchor="middle"><tspan class="num" font-style="normal">−</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="280" y="171" class="bn tB s4" text-anchor="start">দৈর্ঘ্য সমান, উল্টো দিক</text>
<circle cx="140" cy="208" r="3" class="dot s5"/>
<line x1="140" y1="208" x2="30" y2="208" class="arrow thick sD s5"/>
<text x="85" y="200" class="lbl tD s5" text-anchor="middle"><tspan class="num" font-style="normal">−2</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="280" y="213" class="bn tD s5" text-anchor="start">দৈর্ঘ্য 2 গুণ, উল্টো দিক</text>
</svg>
:::

চিত্রে তুলনার সুবিধার জন্য ভেক্টরগুলোকে নিচে নিচে আঁকা হয়েছে। আসলে সবগুলো একই ধারক রেখার উপরেই নেওয়া যায়। সমান্তরাল রেখায় সরালে ভেক্টর বদলায় না।

::: formula সংজ্ঞা থেকে সরাসরি পাওয়া কথা
- (ক) $m=0$ অথবা $\underline{u}=\underline{0}$ হলে $m\underline{u}=\underline{0}$।
- (খ) $1\underline{u}=\underline{u}$ এবং $(-1)\underline{u}=-\underline{u}$।
:::

**কেন (খ) সত্য?** $1\underline{u}$ এর দৈর্ঘ্য $\lvert 1\rvert\,\lvert \underline{u}\rvert=\lvert \underline{u}\rvert$ ও দিক $\underline{u}$ এর দিক, তাই তা $\underline{u}$ নিজেই। আবার $(-1)\underline{u}$ এর দৈর্ঘ্য $\lvert -1\rvert\,\lvert \underline{u}\rvert=\lvert \underline{u}\rvert$ কিন্তু দিক উল্টো। এটাই বিপরীত ভেক্টর $-\underline{u}$ এর সংজ্ঞা।

::: warn
- $m\underline{u}$ একটি **ভেক্টর**, সংখ্যা নয়। তাই $0\underline{u}=0$ লেখা ভুল; লিখতে হবে $0\underline{u}=\underline{0}$।
- $m$ ঋণাত্মক হলে দৈর্ঘ্য $m\lvert \underline{u}\rvert$ নয়, $\lvert m\rvert\,\lvert \underline{u}\rvert$। দৈর্ঘ্য কখনো ঋণাত্মক হয় না।
:::

::: example বাড়তি উদাহরণ ঠ: গুণিতকের দৈর্ঘ্য ও দিক
$\underline{u}$ ভেক্টরের দৈর্ঘ্য $3$ সেমি, দিক পূর্ব। $2\underline{u}$, $-3\underline{u}$, $\dfrac12\underline{u}$ ও $0\underline{u}$ এর দৈর্ঘ্য ও দিক নির্ণয় করো।

::: sol
প্রতি ক্ষেত্রে দৈর্ঘ্য $=\lvert m\rvert\,\lvert \underline{u}\rvert=\lvert m\rvert\times3$ সেমি।

| ভেক্টর | $m$ | দৈর্ঘ্য (সেমি) | $m$ এর চিহ্ন | দিক |
|---|---|---|---|---|
| $2\underline{u}$ | $2$ | $2\times3=6$ | ধনাত্মক | পূর্ব |
| $-3\underline{u}$ | $-3$ | $3\times3=9$ | ঋণাত্মক | পশ্চিম |
| $\dfrac12\underline{u}$ | $\dfrac12$ | $\dfrac12\times3=1.5$ | ধনাত্মক | পূর্ব |
| $0\underline{u}$ | $0$ | $0$ | — | নির্দিষ্ট দিক নেই (শূন্য ভেক্টর) |
:::
:::

### গুণিতকের গুণিতক: $m(n\underline{u})=(mn)\underline{u}$

::: concept দুই বার গুণ মানে এক বারে গুণফল দিয়ে গুণ
আগে $2$ গুণ, তারপর $3$ গুণ লম্বা করলে মোট $6$ গুণ লম্বা হয়। আগে $3$ গুণ, পরে $2$ গুণ করলেও তা-ই। দিকের হিসাবও সংখ্যার গুণের মতো: দুই বার উল্টালে দিক আগের মতোই হয়ে যায়, যেমন $(-)\times(-)=(+)$।
:::

::: formula গুণিতকের সংযোগ নিয়ম
যেকোনো স্কেলার $m,n$ ও যেকোনো ভেক্টর $\underline{u}$ এর জন্য
$$m(n\underline{u})=n(m\underline{u})=(mn)\underline{u}$$
:::

**কেন সত্য?** দুটি ভেক্টর সমান হয় দৈর্ঘ্য ও দিক দুটোই মিললে।

- **দৈর্ঘ্য:** $\lvert m(n\underline{u})\rvert=\lvert m\rvert\,\lvert n\underline{u}\rvert=\lvert m\rvert\,\lvert n\rvert\,\lvert \underline{u}\rvert=\lvert mn\rvert\,\lvert \underline{u}\rvert=\lvert (mn)\underline{u}\rvert$
- **দিক:** $m$ ও $n$ এর চিহ্নের সব ক্ষেত্র নিচের ছকে দেখো। শেষ দুই কলাম সব সারিতে মিলে যায়।

| $m$ | $n$ | $n\underline{u}$ এর দিক | $mn$ | $m(n\underline{u})$ এর দিক | $(mn)\underline{u}$ এর দিক |
|---|---|---|---|---|---|
| $>0$ | $>0$ | $\underline{u}$ এর দিক | $>0$ | $\underline{u}$ এর দিক | $\underline{u}$ এর দিক |
| $<0$ | $<0$ | বিপরীত | $>0$ | $\underline{u}$ এর দিক | $\underline{u}$ এর দিক |
| $>0$ | $<0$ | বিপরীত | $<0$ | বিপরীত | বিপরীত |
| $<0$ | $>0$ | $\underline{u}$ এর দিক | $<0$ | বিপরীত | বিপরীত |

$m$ বা $n$ এর একটি বা উভয়ই $0$ হলে (অথবা $\underline{u}=\underline{0}$ হলে) সব পক্ষই $\underline{0}$। আর $mn=nm$ বলে $n(m\underline{u})=(nm)\underline{u}=(mn)\underline{u}$।

**রেখার উপর উদাহরণ:** একটি রেখায় $A,B,C,D,E,F,G$ বিন্দুগুলো সমান দূরত্বে আছে এবং $\overrightarrow{AB}=\underline{u}$।

::: fig চিত্র: $\overrightarrow{AG}=6\underline{u}=3(2\underline{u})=2(3\underline{u})$
<svg viewBox="0 0 500 166" width="500" class="anim">
<line x1="40" y1="50" x2="430" y2="50" class=""/>
<line x1="40" y1="44" x2="40" y2="56" class=""/>
<text x="40" y="74" class="lbl" text-anchor="middle">A</text>
<line x1="105" y1="44" x2="105" y2="56" class=""/>
<text x="105" y="74" class="lbl" text-anchor="middle">B</text>
<line x1="170" y1="44" x2="170" y2="56" class=""/>
<text x="170" y="74" class="lbl" text-anchor="middle">C</text>
<line x1="235" y1="44" x2="235" y2="56" class=""/>
<text x="235" y="74" class="lbl" text-anchor="middle">D</text>
<line x1="300" y1="44" x2="300" y2="56" class=""/>
<text x="300" y="74" class="lbl" text-anchor="middle">E</text>
<line x1="365" y1="44" x2="365" y2="56" class=""/>
<text x="365" y="74" class="lbl" text-anchor="middle">F</text>
<line x1="430" y1="44" x2="430" y2="56" class=""/>
<text x="430" y="74" class="lbl" text-anchor="middle">G</text>
<line x1="40" y1="50" x2="76" y2="50" class="arrow s1"/>
<text x="72" y="38" class="lbl s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="105" y1="50" x2="141" y2="50" class="arrow s2"/>
<text x="137" y="38" class="lbl s2" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="170" y1="50" x2="206" y2="50" class="arrow s3"/>
<text x="202" y="38" class="lbl s3" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="235" y1="50" x2="271" y2="50" class="arrow s4"/>
<text x="267" y="38" class="lbl s4" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="300" y1="50" x2="336" y2="50" class="arrow s5"/>
<text x="332" y="38" class="lbl s5" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="365" y1="50" x2="401" y2="50" class="arrow s6"/>
<text x="397" y="38" class="lbl s6" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="40" y1="105" x2="170" y2="105" class="arrow thick sA s7"/>
<text x="105" y="97" class="lbl tA s7" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="170" y1="105" x2="300" y2="105" class="arrow thick sA s8"/>
<text x="235" y="97" class="lbl tA s8" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="300" y1="105" x2="430" y2="105" class="arrow thick sA s9"/>
<text x="365" y="97" class="lbl tA s9" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="40" y1="150" x2="235" y2="150" class="arrow thick sB s11"/>
<text x="137.5" y="142" class="lbl tB s11" text-anchor="middle"><tspan class="num" font-style="normal">3</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="235" y1="150" x2="430" y2="150" class="arrow thick sB s12"/>
<text x="332.5" y="142" class="lbl tB s12" text-anchor="middle"><tspan class="num" font-style="normal">3</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="445" y="111" class="lbl tA s10" text-anchor="start"><tspan class="num" font-style="normal">3(2</tspan><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal">)</tspan></text>
<text x="445" y="156" class="lbl tB s13" text-anchor="start"><tspan class="num" font-style="normal">2(3</tspan><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal">)</tspan></text>
<text x="445" y="56" class="lbl s6" text-anchor="start"><tspan class="num" font-style="normal">6</tspan><tspan text-decoration="underline">u</tspan></text>
</svg>
:::

$$\begin{aligned}
\overrightarrow{AG} &= \overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CD}+\overrightarrow{DE}+\overrightarrow{EF}+\overrightarrow{FG} = 6\underline{u} \\
\overrightarrow{AG} &= \overrightarrow{AC}+\overrightarrow{CE}+\overrightarrow{EG} = 2\underline{u}+2\underline{u}+2\underline{u} = 3(2\underline{u}) \\
\overrightarrow{AG} &= \overrightarrow{AD}+\overrightarrow{DG} = 3\underline{u}+3\underline{u} = 2(3\underline{u})
\end{aligned}$$

$$\therefore\ 2(3\underline{u})=3(2\underline{u})=(2\times3)\underline{u}=6\underline{u}$$

::: example বাড়তি উদাহরণ ড: রেখার উপরের ভেক্টর
উপরের চিত্রে (ক) $\overrightarrow{BF}$, $\overrightarrow{GC}$ ও $\overrightarrow{DB}$ কে $\underline{u}$ এর মাধ্যমে প্রকাশ করো। (খ) $\overrightarrow{BF}$ কে $\overrightarrow{GA}$ এর গুণিতক আকারে লেখো।

::: sol
**(ক)** $B$ থেকে $F$ চার ঘর ডানে, তাই $\overrightarrow{BF}=4\underline{u}$।

$G$ থেকে $C$ চার ঘর **বামে**, তাই $\overrightarrow{GC}=-4\underline{u}$।

$D$ থেকে $B$ দুই ঘর বামে, তাই $\overrightarrow{DB}=-2\underline{u}$।

**(খ)** $\overrightarrow{GA}=-6\underline{u}$। এখন $\overrightarrow{BF}=m\,\overrightarrow{GA}$ ধরলে
$$4\underline{u}=m(-6\underline{u})=(-6m)\underline{u}$$
$$\therefore\ -6m=4 \quad\text{বা,}\quad m=-\frac46=-\frac23$$

**উত্তর:** (ক) $4\underline{u},\ -4\underline{u},\ -2\underline{u}$; (খ) $\overrightarrow{BF}=-\dfrac23\,\overrightarrow{GA}$
:::
:::

### সমান্তরাল ভেক্টর একে অপরের গুণিতক

::: formula সমান্তরাল ভেক্টরের সম্পর্ক
দুটি অশূন্য ভেক্টরের ধারক রেখা অভিন্ন বা সমান্তরাল হলে একটিকে অপরটির স্কেলার গুণিতক আকারে লেখা যায়। $AB\parallel CD$ হলে
$$\overrightarrow{AB}=m\,\overrightarrow{CD},\qquad \lvert m\rvert=\frac{\lvert \overrightarrow{AB}\rvert}{\lvert \overrightarrow{CD}\rvert}=\frac{AB}{CD}$$
- (ক) $m>0$ হলে $\overrightarrow{AB}$ ও $\overrightarrow{CD}$ **সমমুখী**;
- (খ) $m<0$ হলে $\overrightarrow{AB}$ ও $\overrightarrow{CD}$ **বিপরীতমুখী**।
:::

**কেন?** $\lvert m\rvert=\dfrac{AB}{CD}$ নিলে $m\,\overrightarrow{CD}$ এর দৈর্ঘ্য $\dfrac{AB}{CD}\times CD=AB$। এবার দিক মিলিয়ে $m$ এর চিহ্ন বেছে নিলেই দৈর্ঘ্য ও দিক দুটোই $\overrightarrow{AB}$ এর সাথে মিলে যায়।

::: steps $\overrightarrow{AB}=m\,\overrightarrow{CD}$ এর $m$ বের করার ধাপ
1. **অনুপাত নাও:** $\dfrac{AB}{CD}$ বের করো। এটাই $\lvert m\rvert$।
2. **দিক দেখো:** প্রথম অক্ষর থেকে দ্বিতীয় অক্ষরের দিকে তীর কল্পনা করো।
3. **চিহ্ন বসাও:** তীর দুটি সমমুখী হলে $m$ ধনাত্মক, বিপরীতমুখী হলে $m$ ঋণাত্মক।
:::

::: example বাড়তি উদাহরণ ঢ: দুই সমান্তরাল রেখাংশ
$AB\parallel CD$, $AB=6$ সেমি এবং $CD=4$ সেমি। $\overrightarrow{AB}$ কে $\overrightarrow{CD}$ এর মাধ্যমে এবং $\overrightarrow{CD}$ কে $\overrightarrow{AB}$ এর মাধ্যমে প্রকাশ করো, যখন ভেক্টর দুটি (ক) সমমুখী, (খ) বিপরীতমুখী।

::: fig চিত্র: সমান্তরাল রেখাংশ $AB$ ও $CD$
<svg viewBox="0 0 440 138" width="440" class="anim">
<line x1="40" y1="40" x2="172" y2="40" class="arrow thick sA s1"/>
<text x="28" y="45" class="lbl s1" text-anchor="middle">A</text>
<text x="186" y="45" class="lbl s1" text-anchor="middle">B</text>
<text x="106" y="30" class="bn s1" text-anchor="middle">6 সেমি</text>
<line x1="62" y1="90" x2="150" y2="90" class="arrow thick sB s2"/>
<text x="48" y="95" class="lbl s2" text-anchor="middle">C</text>
<text x="166" y="95" class="lbl s2" text-anchor="middle">D</text>
<text x="106" y="80" class="bn s2" text-anchor="middle">4 সেমি</text>
<text x="106" y="128" class="bn b s2" text-anchor="middle">(ক) সমমুখী</text>
<line x1="270" y1="40" x2="402" y2="40" class="arrow thick sA s3"/>
<text x="258" y="45" class="lbl s3" text-anchor="middle">A</text>
<text x="416" y="45" class="lbl s3" text-anchor="middle">B</text>
<text x="336" y="30" class="bn s3" text-anchor="middle">6 সেমি</text>
<line x1="380" y1="90" x2="292" y2="90" class="arrow thick sB s4"/>
<text x="278" y="95" class="lbl s4" text-anchor="middle">D</text>
<text x="396" y="95" class="lbl s4" text-anchor="middle">C</text>
<text x="336" y="80" class="bn s4" text-anchor="middle">4 সেমি</text>
<text x="336" y="128" class="bn b s4" text-anchor="middle">(খ) বিপরীতমুখী</text>
</svg>
:::

::: sol
$$\frac{AB}{CD}=\frac64=\frac32,\qquad \frac{CD}{AB}=\frac46=\frac23$$

**(ক)** সমমুখী, তাই গুণক ধনাত্মক: $\overrightarrow{AB}=\dfrac32\,\overrightarrow{CD}$ এবং $\overrightarrow{CD}=\dfrac23\,\overrightarrow{AB}$।

**(খ)** বিপরীতমুখী, তাই গুণক ঋণাত্মক: $\overrightarrow{AB}=-\dfrac32\,\overrightarrow{CD}$ এবং $\overrightarrow{CD}=-\dfrac23\,\overrightarrow{AB}$।
:::
:::

### তিন বিন্দু সমরেখ কি না

::: formula সমরেখ হওয়ার শর্ত
$A$ ও $B$ ভিন্ন বিন্দু হলে, $A,B,C$ সমরেখ হবে **যদি এবং কেবল যদি** $\overrightarrow{AC}$, $\overrightarrow{AB}$ এর স্কেলার গুণিতক হয়, অর্থাৎ কোনো বাস্তব সংখ্যা $m$ এর জন্য $\overrightarrow{AC}=m\,\overrightarrow{AB}$ হয়।
:::

**কেন?**

- $\overrightarrow{AC}=m\,\overrightarrow{AB}$ হলে $\overrightarrow{AC}$ ও $\overrightarrow{AB}$ এর ধারক অভিন্ন বা সমান্তরাল। কিন্তু দুটিই $A$ বিন্দু দিয়ে যায়, তাই ধারক একই রেখা। ফলে $A,B,C$ সমরেখ। ($m=0$ হলে $C$ ও $A$ একই বিন্দু, তখনও সমরেখ।)
- উল্টোভাবে, $A,B,C$ সমরেখ হলে $\overrightarrow{AB}$ ও $\overrightarrow{AC}$ এর ধারক একই, তাই $\overrightarrow{AC}$ কে $\overrightarrow{AB}$ এর গুণিতক হিসেবে লেখা যায়।

::: fig চিত্র: $\overrightarrow{AC}=m\,\overrightarrow{AB}$ হলে $C$ সর্বদা $AB$ রেখার উপরে (কমলা তীর $\overrightarrow{AC}$)
<svg viewBox="0 0 430 190" width="430" class="anim">
<line x1="15" y1="35" x2="290" y2="35" class="lead"/>
<line x1="110" y1="35" x2="260" y2="35" class="arrow thick sB s1"/>
<circle cx="110" cy="35" r="3" class="dot "/>
<circle cx="185" cy="35" r="3" class="dot "/>
<circle cx="260" cy="35" r="3" class="dot s1"/>
<text x="110" y="57" class="lbl" text-anchor="middle">A</text>
<text x="185" y="57" class="lbl" text-anchor="middle">B</text>
<text x="260" y="57" class="lbl tB s1" text-anchor="middle">C</text>
<text x="305" y="32" class="num s1" text-anchor="start">m = 2 &gt; 1</text>
<text x="305" y="52" class="bn small s1" text-anchor="start">C, B এর পরে</text>
<line x1="15" y1="97" x2="290" y2="97" class="lead"/>
<line x1="110" y1="97" x2="147.5" y2="97" class="arrow thick sB s2"/>
<circle cx="110" cy="97" r="3" class="dot "/>
<circle cx="185" cy="97" r="3" class="dot "/>
<circle cx="147.5" cy="97" r="3" class="dot s2"/>
<text x="110" y="119" class="lbl" text-anchor="middle">A</text>
<text x="185" y="119" class="lbl" text-anchor="middle">B</text>
<text x="147.5" y="119" class="lbl tB s2" text-anchor="middle">C</text>
<text x="305" y="94" class="num s2" text-anchor="start">m = ½</text>
<text x="305" y="114" class="bn small s2" text-anchor="start">C, A ও B এর মাঝে</text>
<line x1="15" y1="159" x2="290" y2="159" class="lead"/>
<line x1="110" y1="159" x2="35" y2="159" class="arrow thick sB s3"/>
<circle cx="110" cy="159" r="3" class="dot "/>
<circle cx="185" cy="159" r="3" class="dot "/>
<circle cx="35" cy="159" r="3" class="dot s3"/>
<text x="110" y="181" class="lbl" text-anchor="middle">A</text>
<text x="185" y="181" class="lbl" text-anchor="middle">B</text>
<text x="35" y="181" class="lbl tB s3" text-anchor="middle">C</text>
<text x="305" y="156" class="num s3" text-anchor="start">m = −1 &lt; 0</text>
<text x="305" y="176" class="bn small s3" text-anchor="start">C, A এর অপর পাশে</text>
</svg>
:::

::: tip
দুটি ভেক্টর শুধু সমান্তরাল দেখালেই বিন্দুগুলো সমরেখ হয় না। একটি **সাধারণ বিন্দু** থাকতে হয়। $\overrightarrow{AC}=m\,\overrightarrow{AB}$ এ সাধারণ বিন্দু $A$। কিন্তু $\overrightarrow{CD}=m\,\overrightarrow{AB}$ ($m\neq0$) থেকে শুধু বলা যায়, রেখা দুটি সমান্তরাল অথবা অভিন্ন।
:::

### সদৃশ ভেক্টর ও একক ভেক্টর

::: cards দুটি নতুন নাম
- **সদৃশ (similar) ভেক্টর**
  ধারক অভিন্ন বা সমান্তরাল **এবং** দিক একই। দৈর্ঘ্য সমান হওয়া জরুরি নয়। যেমন $\underline{u}$ ও $3\underline{u}$ ($\underline{u}\neq\underline{0}$)।
- **একক ভেক্টর (unit vector)**
  যে ভেক্টরের দৈর্ঘ্য $1$ একক। এটি শুধু দিক নির্দেশ করে, তাই একে দিক নির্দেশক একক ভেক্টরও বলে।
:::

::: compare সমান, সদৃশ ও বিপরীত ভেক্টর
| বৈশিষ্ট্য | সমান | সদৃশ | বিপরীত |
|---|---|---|---|
| ধারক | অভিন্ন বা সমান্তরাল | অভিন্ন বা সমান্তরাল | অভিন্ন বা সমান্তরাল |
| দিক | একই | একই | উল্টো |
| দৈর্ঘ্য | সমান | যেকোনো | সমান |
| $\underline{v}=m\underline{u}$ এ $m$ | $m=1$ | $m>0$ | $m=-1$ |
:::

::: example বাড়তি উদাহরণ ণ: একক ভেক্টর তৈরি
$\underline{u}$ এর দৈর্ঘ্য $5$ একক। $\underline{u}$ এর দিকে একটি একক ভেক্টর এবং $\underline{u}$ এর বিপরীত দিকে $2$ একক দৈর্ঘ্যের একটি ভেক্টর $\underline{u}$ এর মাধ্যমে লেখো।

::: sol
**একই দিকে একক ভেক্টর:** ধরি তা $m\underline{u}$, যেখানে $m>0$। দৈর্ঘ্য $1$ হতে হলে $m\times5=1$, অর্থাৎ $m=\dfrac15$। তাই ভেক্টরটি $\dfrac15\underline{u}$।

**বিপরীত দিকে $2$ একক:** ধরি তা $k\underline{u}$, যেখানে $k<0$। দৈর্ঘ্য $\lvert k\rvert\times5=2$, অর্থাৎ $\lvert k\rvert=\dfrac25$। $k$ ঋণাত্মক বলে $k=-\dfrac25$। তাই ভেক্টরটি $-\dfrac25\underline{u}$।

**উত্তর:** $\dfrac15\underline{u}$ এবং $-\dfrac25\underline{u}$
:::
:::
