### $f(x)=2^x$ এর লেখচিত্র অঙ্কন

লেখচিত্র হলো ছকের ছবি: প্রতিটি ক্রমজোড় $(x,y)$ একটি বিন্দু, আর বিন্দুগুলো মসৃণ রেখায় জুড়লেই ফাংশনের চেহারা ফুটে ওঠে।

::: steps সূচক ফাংশনের লেখচিত্র আঁকার ধাপ
1. **ছক বানাও:** $x$ এর কয়েকটি ঋণাত্মক মান, $0$ এবং কয়েকটি ধনাত্মক মান নিয়ে $y$ বের করো।
2. **অক্ষ ও স্কেল ঠিক করো:** $XOX'$ ও $YOY'$ আঁকো; সবচেয়ে বড়ো $y$ যেন কাগজে আঁটে, সেভাবে একক বেছে নাও।
3. **বিন্দু বসাও:** প্রতিটি $(x,y)$ ছক কাগজে চিহ্নিত করো।
4. **মসৃণ বক্ররেখা টানো:** বাঁ থেকে ডানে সব বিন্দু জুড়ে দাও; স্কেল দিয়ে সোজা টুকরো জুড়বে না।
5. **যাচাই করো:** রেখাটি $(0,1)$ দিয়ে গেছে কি না এবং $x$-অক্ষকে কোথাও ছোঁয়নি কি না দেখো।
:::

$y=2^x$ ধরে মানের ছক:

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y=2^x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ | $8$ |

যেমন $x=-3$ হলে $y=2^{-3}=\dfrac1{2^3}=\dfrac18$। (শেষ স্তম্ভটি পাঠ্যবইয়ে নেই; আকৃতি স্পষ্ট করতে যোগ করা হয়েছে।)

::: fig চিত্র: $y=2^x$ এর লেখচিত্র (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="-20 -8 430 428" width="390" class="anim">
<path d="M45 379V39M79 379V39M113 379V39M147 379V39M181 379V39M215 379V39M249 379V39M283 379V39M317 379V39M351 379V39M45 379H351M45 345H351M45 311H351M45 277H351M45 243H351M45 209H351M45 175H351M45 141H351M45 107H351M45 73H351M45 39H351" class="grid"/>
<line x1="33" y1="345" x2="365" y2="345" class="axis arrow2 s1"/>
<line x1="215" y1="391" x2="215" y2="25" class="axis arrow2 s1"/>
<text x="371" y="350" class="lbl s1">X</text>
<text x="27" y="350" class="lbl s1" text-anchor="end">X′</text>
<text x="215" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="215" y="408" class="lbl s1" text-anchor="middle">Y′</text>
<text x="210" y="361" class="lbl s1" text-anchor="end">O</text>
<text x="79" y="362" class="num small s1" text-anchor="middle">−4</text><text x="113" y="362" class="num small s1" text-anchor="middle">−3</text><text x="147" y="362" class="num small s1" text-anchor="middle">−2</text><text x="181" y="362" class="num small s1" text-anchor="middle">−1</text><text x="249" y="362" class="num small s1" text-anchor="middle">1</text><text x="283" y="362" class="num small s1" text-anchor="middle">2</text><text x="317" y="362" class="num small s1" text-anchor="middle">3</text>
<text x="209" y="281" class="num small s1" text-anchor="end">2</text><text x="209" y="247" class="num small s1" text-anchor="end">3</text><text x="209" y="213" class="num small s1" text-anchor="end">4</text><text x="209" y="179" class="num small s1" text-anchor="end">5</text><text x="209" y="145" class="num small s1" text-anchor="end">6</text><text x="209" y="111" class="num small s1" text-anchor="end">7</text><text x="209" y="77" class="num small s1" text-anchor="end">8</text>
<circle cx="113" cy="340.8" r="3.4" class="dot s2"/>
<circle cx="147" cy="336.5" r="3.4" class="dot s3"/>
<circle cx="181" cy="328" r="3.4" class="dot s4"/>
<circle cx="215" cy="311" r="3.4" class="dot s5"/>
<text x="225" y="324" class="num s5" text-anchor="start">(0, 1)</text>
<circle cx="249" cy="277" r="3.4" class="dot s6"/>
<text x="259" y="285" class="num s6" text-anchor="start">(1, 2)</text>
<circle cx="283" cy="209" r="3.4" class="dot s7"/>
<text x="293" y="217" class="num s7" text-anchor="start">(2, 4)</text>
<circle cx="317" cy="73" r="3.4" class="dot s8"/>
<text x="327" y="81" class="num s8" text-anchor="start">(3, 8)</text>
<path d="M58.6 343.6 C64.4 343.4 70.2 343.2 76 343 C81.8 342.8 87.6 342.5 93.4 342.1 C99.2 341.8 105 341.4 110.8 340.9 C116.6 340.5 122.4 339.9 128.2 339.2 C134 338.5 139.8 337.7 145.6 336.7 C151.4 335.8 157.2 334.6 163 333.2 C168.9 331.8 174.7 330.2 180.5 328.2 C186.3 326.2 192.1 323.9 197.9 321 C203.7 318.2 209.5 314.9 215.3 310.8 C221.1 306.8 226.9 302 232.7 296.2 C238.5 290.5 244.3 283.7 250.1 275.5 C255.9 267.3 261.7 257.6 267.5 245.9 C273.3 234.1 279.1 220.3 284.9 203.6 C290.7 186.9 296.5 167.2 302.3 143.4 C308.1 119.5 313.9 91.5 319.7 57.5" pathLength="1" class="draw sB thick s9"/>
<line x1="58.6" y1="343.6" x2="54.5" y2="343.7" class="arrow sB s10"/>
<line x1="319.7" y1="57.5" x2="323.8" y2="32.6" class="arrow sB thick s10"/>
<text x="288.1" y="124" class="lbl tB s10" text-anchor="end">y = <tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">x</tspan></text>
<text x="113" y="289" class="bn small tA s10" text-anchor="middle">শূন্যের কাছে, কিন্তু</text>
<text x="113" y="305" class="bn small tA s10" text-anchor="middle">কখনো শূন্য নয়</text>
</svg>
:::

**বাঁ দিকে কী হয়?** $x$ ঋণাত্মক হয়ে যত দূরে যায়, $2^x$ তত ছোটো হয়, কারণ $2^{-n}=\dfrac1{2^n}$ এর হর বিশাল হতে থাকে। **ডান দিকে** উল্টো: মান লাগামছাড়া বাড়ে।

| $x$ | $-20$ | $-10$ | $-5$ | $0$ | $5$ | $10$ | $20$ |
|---|---|---|---|---|---|---|---|
| $2^x$ | $0.00000095$ | $0.00098$ | $0.03125$ | $1$ | $32$ | $1024$ | $1048576$ |

($x=-20$ ও $x=-10$ এর মান আসন্ন।)

::: formula $y=2^x$ এর আচরণ ও রেঞ্জ
- $x\to-\infty$ হলে $y\to0$; কিন্তু $y$ কখনো $0$ হয় না। তাই লেখচিত্র $x$-অক্ষের কাছে আসতেই থাকে, ছোঁয় না।
- $x\to\infty$ হলে $y\to\infty$।
- $x=0$ হলে $y=1$; লেখচিত্র $y$-অক্ষকে $(0,1)$ বিন্দুতে ছেদ করে।
- তাই ডোমেন $(-\infty,\infty)$ এবং রেঞ্জ $(0,\infty)$।
:::

"$x\to-\infty$" পড়ো "$x$ ঋণাত্মক অসীমের দিকে যায়": $x$ ঋণাত্মক এবং $|x|$ যথেচ্ছ বড়ো। এটি $x$ এর কোনো নির্দিষ্ট মান নয়, একটি ঝোঁক।

::: warn
লেখচিত্রের বাঁ প্রান্ত $x$-অক্ষে ঠেকিয়ে দেওয়া বা অক্ষের নিচে নামানো খুব প্রচলিত ভুল। $2^x=0$ বা $2^x<0$ এর কোনো বাস্তব সমাধান নেই, তাই বক্ররেখাটি সব সময় $x$-অক্ষের **উপরে** থাকবে।
:::

### ভিত্তি বদলালে লেখচিত্র কেমন হয়

::: fig চিত্র: $y=a^x$ এর দুই রকম চেহারা
<svg viewBox="-20 -8 590 276" width="530" class="anim">
<path d="M24 214V44M58 214V44M92 214V44M126 214V44M160 214V44M194 214V44M228 214V44M24 214H228M24 180H228M24 146H228M24 112H228M24 78H228M24 44H228" class="grid"/>
<line x1="12" y1="214" x2="242" y2="214" class="axis arrow2 s1"/>
<line x1="126" y1="214" x2="126" y2="30" class="axis arrow s1"/>
<text x="248" y="219" class="lbl s1">X</text>
<text x="6" y="219" class="lbl s1" text-anchor="end">X′</text>
<text x="126" y="23" class="lbl s1" text-anchor="middle">Y</text>
<text x="121" y="230" class="lbl s1" text-anchor="end">O</text>
<path d="M24 209.8 C29.9 209.2 35.8 208.6 41.7 207.9 C47.6 207.2 53.5 206.3 59.4 205.3 C65.3 204.2 71.1 203 77 201.5 C82.9 200 88.8 198.2 94.7 196 C100.6 193.9 106.5 191.3 112.4 188.2 C118.3 185.1 124.2 181.5 130.1 177.1 C136 172.6 141.9 167.4 147.8 161 C153.7 154.7 159.5 147.2 165.4 138 C171.3 128.9 177.2 118.1 183.1 105.1 C189 92 194.9 76.5 200.8 57.8" pathLength="1" class="draw sB thick s2"/>
<line x1="200.8" y1="57.8" x2="204.9" y2="44.2" class="arrow sB thick s2"/>
<circle cx="126" cy="180" r="3" class="dot s3"/>
<text x="134" y="194" class="num s3" text-anchor="start">(0, 1)</text>
<text x="126" y="256" class="bn tB s2" text-anchor="middle">a &gt; 1: বাঁ থেকে ডানে ওঠে</text>
<path d="M323 214V44M357 214V44M391 214V44M425 214V44M459 214V44M493 214V44M527 214V44M323 214H527M323 180H527M323 146H527M323 112H527M323 78H527M323 44H527" class="grid"/>
<line x1="311" y1="214" x2="541" y2="214" class="axis arrow2 s1"/>
<line x1="425" y1="214" x2="425" y2="30" class="axis arrow s1"/>
<text x="547" y="219" class="lbl s1">X</text>
<text x="305" y="219" class="lbl s1" text-anchor="end">X′</text>
<text x="425" y="23" class="lbl s1" text-anchor="middle">Y</text>
<text x="420" y="230" class="lbl s1" text-anchor="end">O</text>
<path d="M350.2 57.8 C356.1 76.5 362 92 367.9 105.1 C373.8 118.1 379.7 128.9 385.6 138 C391.5 147.2 397.3 154.7 403.2 161 C409.1 167.4 415 172.6 420.9 177.1 C426.8 181.5 432.7 185.1 438.6 188.2 C444.5 191.3 450.4 193.9 456.3 196 C462.2 198.2 468.1 200 474 201.5 C479.9 203 485.7 204.2 491.6 205.3 C497.5 206.3 503.4 207.2 509.3 207.9 C515.2 208.6 521.1 209.2 527 209.8" pathLength="1" class="draw sA thick s4"/>
<line x1="350.2" y1="57.8" x2="346.1" y2="44.2" class="arrow sA thick s4"/>
<circle cx="425" cy="180" r="3" class="dot s5"/>
<text x="433" y="174" class="num s5" text-anchor="start">(0, 1)</text>
<text x="425" y="256" class="bn tA s4" text-anchor="middle">0 &lt; a &lt; 1: বাঁ থেকে ডানে নামে</text>
</svg>
:::

**ওঠে না নামে, কেন?** $x_2>x_1$ নাও। তাহলে $\dfrac{a^{x_2}}{a^{x_1}}=a^{x_2-x_1}$, যার সূচক $x_2-x_1$ ধনাত্মক।

- $a>1$ হলে $a^{x_2-x_1}>1$, তাই $a^{x_2}>a^{x_1}$: $x$ বাড়লে মান বাড়ে।
- $0<a<1$ হলে $a^{x_2-x_1}<1$, তাই $a^{x_2}<a^{x_1}$: $x$ বাড়লে মান কমে।

::: compare $a>1$ বনাম $0<a<1$
| বৈশিষ্ট্য | $a>1$ | $0<a<1$ |
|---|---|---|
| উদাহরণ | $2^x,\ 10^x,\ e^x$ | $\left(\dfrac12\right)^x,\ \left(\dfrac23\right)^x$ |
| $x$ বাড়লে $y$ | বাড়ে | কমে |
| $x\to\infty$ হলে | $y\to\infty$ | $y\to0$ |
| $x\to-\infty$ হলে | $y\to0$ | $y\to\infty$ |
| $y$-অক্ষকে ছেদ | $(0,1)$ | $(0,1)$ |
| ডোমেন ও রেঞ্জ | $(-\infty,\infty)$ ও $(0,\infty)$ | $(-\infty,\infty)$ ও $(0,\infty)$ |
:::

দুই ক্ষেত্রেই ভিন্ন $x$ এর জন্য ভিন্ন $y$ পাওয়া যায়, অর্থাৎ সূচক ফাংশন **এক-এক**। পরের অনুচ্ছেদে লগারিদমীয় ফাংশন গড়তে এই কথাটিই লাগবে।

::: example অতিরিক্ত উদাহরণ: হিসাব না করে তুলনা
কোনটি বড়ো? (ক) $2^{\sqrt3}$ ও $2^{1.7}$ (খ) $\left(\dfrac12\right)^{\sqrt3}$ ও $\left(\dfrac12\right)^{1.7}$

::: sol
$\sqrt3=1.732\ldots$, তাই $\sqrt3>1.7$।

**(ক)** ভিত্তি $2>1$, তাই সূচক বড়ো হলে মানও বড়ো: $2^{\sqrt3}>2^{1.7}$।

**(খ)** ভিত্তি $\dfrac12<1$, তাই সূচক বড়ো হলে মান ছোটো: $\left(\dfrac12\right)^{\sqrt3}<\left(\dfrac12\right)^{1.7}$।

**উত্তর:** (ক) $2^{\sqrt3}$, (খ) $\left(\dfrac12\right)^{1.7}$
:::
:::

### কাজ: চারটি লেখচিত্র

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২১৩)
লেখচিত্র অঙ্কন করো, যেখানে $-3\leq x\leq3$:

(ক) $y=2^{-x}$  (খ) $y=4^x$  (গ) $y=2^{\frac x2}$  (ঘ) $y=\left(\dfrac32\right)^x$

::: sol
প্রতিটিতে $x=-3,-2,-1,0,1,2,3$ নিয়ে ছক বানাই, বিন্দুগুলো বসাই এবং মসৃণ বক্ররেখায় যুক্ত করি। ডোমেন $-3\leq x\leq3$ দেওয়া আছে, তাই রেখাটি দুই প্রান্তের বিন্দুতেই শেষ হবে।

**(ক) $y=2^{-x}$**

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y$ | $8$ | $4$ | $2$ | $1$ | $\dfrac12$ | $\dfrac14$ | $\dfrac18$ |

যেমন $x=-3$ হলে $y=2^{-(-3)}=2^3=8$।

::: fig চিত্র: $y=2^{-x}$, $-3\leq x\leq3$ (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="-20 -8 365 398" width="325" class="anim">
<path d="M42 357V37M74 357V37M106 357V37M138 357V37M170 357V37M202 357V37M234 357V37M266 357V37M298 357V37M42 357H298M42 325H298M42 293H298M42 261H298M42 229H298M42 197H298M42 165H298M42 133H298M42 101H298M42 69H298M42 37H298" class="grid"/>
<line x1="30" y1="325" x2="312" y2="325" class="axis arrow2 s1"/>
<line x1="170" y1="369" x2="170" y2="23" class="axis arrow2 s1"/>
<text x="318" y="330" class="lbl s1">X</text>
<text x="24" y="330" class="lbl s1" text-anchor="end">X′</text>
<text x="170" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="170" y="386" class="lbl s1" text-anchor="middle">Y′</text>
<text x="165" y="341" class="lbl s1" text-anchor="end">O</text>
<text x="74" y="342" class="num small s1" text-anchor="middle">−3</text><text x="106" y="342" class="num small s1" text-anchor="middle">−2</text><text x="138" y="342" class="num small s1" text-anchor="middle">−1</text><text x="202" y="342" class="num small s1" text-anchor="middle">1</text><text x="234" y="342" class="num small s1" text-anchor="middle">2</text><text x="266" y="342" class="num small s1" text-anchor="middle">3</text>
<text x="164" y="265" class="num small s1" text-anchor="end">2</text><text x="164" y="233" class="num small s1" text-anchor="end">3</text><text x="164" y="201" class="num small s1" text-anchor="end">4</text><text x="164" y="169" class="num small s1" text-anchor="end">5</text><text x="164" y="137" class="num small s1" text-anchor="end">6</text><text x="164" y="105" class="num small s1" text-anchor="end">7</text><text x="164" y="73" class="num small s1" text-anchor="end">8</text>
<circle cx="74" cy="69" r="3.4" class="dot s2"/>
<text x="66" y="77" class="num s2" text-anchor="end">(−3, 8)</text>
<circle cx="106" cy="197" r="3.4" class="dot s3"/>
<text x="98" y="205" class="num s3" text-anchor="end">(−2, 4)</text>
<circle cx="138" cy="261" r="3.4" class="dot s4"/>
<text x="130" y="269" class="num s4" text-anchor="end">(−1, 2)</text>
<circle cx="170" cy="293" r="3.4" class="dot s5"/>
<text x="180" y="289" class="num s5" text-anchor="start">(0, 1)</text>
<circle cx="202" cy="309" r="3.4" class="dot s6"/>
<circle cx="234" cy="317" r="3.4" class="dot s7"/>
<circle cx="266" cy="321" r="3.4" class="dot s8"/>
<path d="M74 69 C79.3 98.6 84.7 123.1 90 144 C95.3 164.9 100.7 182.2 106 197 C111.3 211.8 116.7 224 122 234.5 C127.3 244.9 132.7 253.6 138 261 C143.3 268.4 148.7 274.5 154 279.7 C159.3 285 164.7 289.3 170 293 C175.3 296.7 180.7 299.8 186 302.4 C191.3 305 196.7 307.2 202 309 C207.3 310.8 212.7 312.4 218 313.7 C223.3 315 228.7 316.1 234 317 C239.3 317.9 244.7 318.7 250 319.3 C255.3 320 260.7 320.5 266 321" pathLength="1" class="draw sB thick s9"/>
<text x="202" y="248.2" class="lbl tB s9" text-anchor="start">y = <tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">−x</tspan></text>
</svg>
:::

$2^{-x}=\left(\dfrac12\right)^x$, ভিত্তি $1$ এর চেয়ে ছোটো; তাই $x$ বাড়লে লেখচিত্র নামে। এটি $y$-অক্ষের সাপেক্ষে $y=2^x$ এর প্রতিবিম্ব: $y=2^x$ এর উপর $(3,8)$, এখানে $(-3,8)$।

**(খ) $y=4^x$**

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y$ | $\dfrac1{64}$ | $\dfrac1{16}$ | $\dfrac14$ | $1$ | $4$ | $16$ | $64$ |

$y$ এর মান $64$ পর্যন্ত যায়, তাই $y$-অক্ষে $1$ ঘর $=8$ একক নিই ($x$-অক্ষে $1$ ঘর $=1$ একক)। এই স্কেলে $x\leq0$ এর বিন্দুগুলো অক্ষের গায়ে লেগে আছে মনে হয়; আসলে তারা অক্ষের উপরে, ডান পাশের বড়ো করা ছবিতে তা স্পষ্ট।

::: fig চিত্র: $y=4^x$, $-3\leq x\leq3$; ডানে $-3\leq x\leq1$ অংশটি বড়ো করে
<svg viewBox="-20 -8 610 386" width="550" class="anim">
<path d="M32 330V42M61 330V42M90 330V42M119 330V42M148 330V42M177 330V42M206 330V42M235 330V42M264 330V42M32 330H264M32 298H264M32 266H264M32 234H264M32 202H264M32 170H264M32 138H264M32 106H264M32 74H264M32 42H264" class="grid"/>
<line x1="20" y1="330" x2="278" y2="330" class="axis arrow2 s1"/>
<line x1="148" y1="330" x2="148" y2="28" class="axis arrow s1"/>
<text x="284" y="335" class="lbl s1">X</text>
<text x="14" y="335" class="lbl s1" text-anchor="end">X′</text>
<text x="148" y="21" class="lbl s1" text-anchor="middle">Y</text>
<text x="143" y="346" class="lbl s1" text-anchor="end">O</text>
<text x="61" y="347" class="num small s1" text-anchor="middle">−3</text><text x="90" y="347" class="num small s1" text-anchor="middle">−2</text><text x="119" y="347" class="num small s1" text-anchor="middle">−1</text><text x="177" y="347" class="num small s1" text-anchor="middle">1</text><text x="206" y="347" class="num small s1" text-anchor="middle">2</text><text x="235" y="347" class="num small s1" text-anchor="middle">3</text>
<text x="142" y="270" class="num small s1" text-anchor="end">16</text><text x="142" y="238" class="num small s1" text-anchor="end">24</text><text x="142" y="206" class="num small s1" text-anchor="end">32</text><text x="142" y="174" class="num small s1" text-anchor="end">40</text><text x="142" y="142" class="num small s1" text-anchor="end">48</text><text x="142" y="110" class="num small s1" text-anchor="end">56</text><text x="142" y="78" class="num small s1" text-anchor="end">64</text>
<circle cx="61" cy="329.9" r="3.2" class="dot s2"/>
<circle cx="90" cy="329.8" r="3.2" class="dot s3"/>
<circle cx="119" cy="329" r="3.2" class="dot s4"/>
<circle cx="148" cy="326" r="3.2" class="dot s5"/>
<circle cx="177" cy="314" r="3.2" class="dot s6"/>
<circle cx="206" cy="266" r="3.2" class="dot s7"/>
<circle cx="235" cy="74" r="3.2" class="dot s8"/>
<path d="M61 329.9 C63.4 329.9 65.8 329.9 68.2 329.9 C70.7 329.9 73.1 329.9 75.5 329.9 C77.9 329.9 80.3 329.8 82.8 329.8 C85.2 329.8 87.6 329.8 90 329.8 C92.4 329.7 94.8 329.7 97.2 329.6 C99.7 329.6 102.1 329.6 104.5 329.5 C106.9 329.4 109.3 329.4 111.8 329.3 C114.2 329.2 116.6 329.1 119 329 C121.4 328.9 123.8 328.7 126.2 328.6 C128.7 328.4 131.1 328.2 133.5 328 C135.9 327.8 138.3 327.5 140.8 327.2 C143.2 326.8 145.6 326.5 148 326 C150.4 325.5 152.8 325 155.2 324.3 C157.7 323.7 160.1 322.9 162.5 322 C164.9 321.1 167.3 320 169.8 318.7 C172.2 317.4 174.6 315.8 177 314 C179.4 312.2 181.8 310 184.2 307.4 C186.7 304.8 189.1 301.7 191.5 298 C193.9 294.3 196.3 290 198.8 284.7 C201.2 279.5 203.6 273.4 206 266 C208.4 258.6 210.8 249.9 213.2 239.5 C215.7 229 218.1 216.8 220.5 202 C222.9 187.2 225.3 169.9 227.8 149 C230.2 128.1 232.6 103.6 235 74" pathLength="1" class="draw sB thick s9"/>
<text x="227" y="79" class="num s8" text-anchor="end">(3, 64)</text>
<text x="198" y="269" class="num s7" text-anchor="end">(2, 16)</text>
<text x="148" y="368" class="bn small" text-anchor="middle">পুরো লেখ (y-অক্ষে 1 ঘর = 8)</text>
<path d="M365 330V42M387.5 330V42M410 330V42M432.5 330V42M455 330V42M477.5 330V42M500 330V42M522.5 330V42M545 330V42M365 330H545M365 298H545M365 266H545M365 234H545M365 202H545M365 170H545M365 138H545M365 106H545M365 74H545M365 42H545" class="grid"/>
<line x1="353" y1="330" x2="559" y2="330" class="axis arrow2 s1"/>
<line x1="500" y1="330" x2="500" y2="28" class="axis arrow s1"/>
<text x="565" y="335" class="lbl s1">X</text>
<text x="347" y="335" class="lbl s1" text-anchor="end">X′</text>
<text x="500" y="21" class="lbl s1" text-anchor="middle">Y</text>
<text x="495" y="346" class="lbl s1" text-anchor="end">O</text>
<text x="365" y="347" class="num small s1" text-anchor="middle">−3</text><text x="410" y="347" class="num small s1" text-anchor="middle">−2</text><text x="455" y="347" class="num small s1" text-anchor="middle">−1</text><text x="545" y="347" class="num small s1" text-anchor="middle">1</text>
<text x="494" y="206" class="num small s1" text-anchor="end">2</text><text x="494" y="142" class="num small s1" text-anchor="end">3</text><text x="494" y="78" class="num small s1" text-anchor="end">4</text>
<circle cx="365" cy="329" r="3.2" class="dot s10"/>
<circle cx="410" cy="326" r="3.2" class="dot s10"/>
<circle cx="455" cy="314" r="3.2" class="dot s10"/>
<circle cx="500" cy="266" r="3.2" class="dot s10"/>
<circle cx="545" cy="74" r="3.2" class="dot s10"/>
<path d="M365 329 C368.8 328.9 372.5 328.7 376.2 328.6 C380 328.4 383.8 328.2 387.5 328 C391.2 327.8 395 327.5 398.8 327.2 C402.5 326.8 406.2 326.5 410 326 C413.8 325.5 417.5 325 421.2 324.3 C425 323.7 428.8 322.9 432.5 322 C436.2 321.1 440 320 443.8 318.7 C447.5 317.4 451.2 315.8 455 314 C458.8 312.2 462.5 310 466.2 307.4 C470 304.8 473.8 301.7 477.5 298 C481.2 294.3 485 290 488.8 284.7 C492.5 279.5 496.2 273.4 500 266 C503.8 258.6 507.5 249.9 511.2 239.5 C515 229 518.8 216.8 522.5 202 C526.2 187.2 530 169.9 533.8 149 C537.5 128.1 541.2 103.6 545 74" pathLength="1" class="draw sA thick s11"/>
<text x="537" y="66" class="num s10" text-anchor="end">(1, 4)</text>
<text x="508" y="280" class="num s10" text-anchor="start">(0, 1)</text>
<text x="455" y="368" class="bn small s10" text-anchor="middle">গোড়ার অংশ বড়ো করে (1 একক = 2 ঘর)</text>
</svg>
:::

**(গ) $y=2^{\frac x2}$**

$2^{\frac x2}=\left(\sqrt2\right)^x$ এবং $\sqrt2\approx1.414$। আসন্ন মান দুই দশমিক স্থান পর্যন্ত:

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y$ | $\dfrac1{2\sqrt2}$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $1$ | $\sqrt2$ | $2$ | $2\sqrt2$ |
| আসন্ন $y$ | $0.35$ | $0.5$ | $0.71$ | $1$ | $1.41$ | $2$ | $2.83$ |

::: fig চিত্র: $y=2^{\frac x2}$, $-3\leq x\leq3$ (উভয় অক্ষে $2$ ঘর $=1$ একক)
<svg viewBox="-20 -8 445 264" width="390" class="anim">
<path d="M24 214V38M46 214V38M68 214V38M90 214V38M112 214V38M134 214V38M156 214V38M178 214V38M200 214V38M222 214V38M244 214V38M266 214V38M288 214V38M310 214V38M332 214V38M354 214V38M376 214V38M24 214H376M24 192H376M24 170H376M24 148H376M24 126H376M24 104H376M24 82H376M24 60H376M24 38H376" class="grid"/>
<line x1="12" y1="192" x2="390" y2="192" class="axis arrow2 s1"/>
<line x1="200" y1="226" x2="200" y2="24" class="axis arrow2 s1"/>
<text x="396" y="197" class="lbl s1">X</text>
<text x="6" y="197" class="lbl s1" text-anchor="end">X′</text>
<text x="200" y="17" class="lbl s1" text-anchor="middle">Y</text>
<text x="200" y="243" class="lbl s1" text-anchor="middle">Y′</text>
<text x="195" y="208" class="lbl s1" text-anchor="end">O</text>
<text x="68" y="209" class="num small s1" text-anchor="middle">−3</text><text x="112" y="209" class="num small s1" text-anchor="middle">−2</text><text x="156" y="209" class="num small s1" text-anchor="middle">−1</text><text x="244" y="209" class="num small s1" text-anchor="middle">1</text><text x="288" y="209" class="num small s1" text-anchor="middle">2</text><text x="332" y="209" class="num small s1" text-anchor="middle">3</text>
<text x="194" y="108" class="num small s1" text-anchor="end">2</text><text x="194" y="64" class="num small s1" text-anchor="end">3</text>
<circle cx="68" cy="176.4" r="3.4" class="dot s2"/>
<text x="68" y="166.4" class="num s2" text-anchor="middle">0.35</text>
<circle cx="112" cy="170" r="3.4" class="dot s3"/>
<text x="112" y="160" class="num s3" text-anchor="middle">0.5</text>
<circle cx="156" cy="160.9" r="3.4" class="dot s4"/>
<text x="156" y="150.9" class="num s4" text-anchor="middle">0.71</text>
<circle cx="200" cy="148" r="3.4" class="dot s5"/>
<text x="208" y="163" class="num s5" text-anchor="start">(0, 1)</text>
<circle cx="244" cy="129.8" r="3.4" class="dot s6"/>
<text x="251" y="143.8" class="num s6" text-anchor="start">1.41</text>
<circle cx="288" cy="104" r="3.4" class="dot s7"/>
<text x="297" y="116" class="num s7" text-anchor="start">(2, 2)</text>
<circle cx="332" cy="67.5" r="3.4" class="dot s8"/>
<text x="341" y="75.5" class="num s8" text-anchor="start">2.83</text>
<path d="M68 176.4 C75.3 175.5 82.7 174.6 90 173.5 C97.3 172.4 104.7 171.3 112 170 C119.3 168.7 126.7 167.3 134 165.8 C141.3 164.3 148.7 162.7 156 160.9 C163.3 159.1 170.7 157.1 178 155 C185.3 152.9 192.7 150.5 200 148 C207.3 145.5 214.7 142.7 222 139.7 C229.3 136.7 236.7 133.4 244 129.8 C251.3 126.2 258.7 122.3 266 118 C273.3 113.7 280.7 109.1 288 104 C295.3 98.9 302.7 93.4 310 87.3 C317.3 81.3 324.7 74.7 332 67.5" pathLength="1" class="draw sB thick s9"/>
<text x="259.4" y="77.6" class="lbl tB s9" text-anchor="middle">y = <tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">x/2</tspan></text>
</svg>
:::

**(ঘ) $y=\left(\dfrac32\right)^x$**

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y$ | $\dfrac8{27}$ | $\dfrac49$ | $\dfrac23$ | $1$ | $\dfrac32$ | $\dfrac94$ | $\dfrac{27}8$ |
| দশমিকে $y$ | $0.30$ | $0.44$ | $0.67$ | $1$ | $1.5$ | $2.25$ | $3.375$ |

($x\geq0$ এর দশমিক মানগুলো হুবহু সঠিক; বাকি তিনটি দুই দশমিক স্থান পর্যন্ত আসন্ন।) যেমন $x=-2$ হলে $y=\left(\dfrac32\right)^{-2}=\left(\dfrac23\right)^2=\dfrac49\approx0.44$।

::: fig চিত্র: $y=\left(\frac32\right)^x$, $-3\leq x\leq3$ (উভয় অক্ষে $2$ ঘর $=1$ একক)
<svg viewBox="-20 -8 445 286" width="390" class="anim">
<path d="M24 236V38M46 236V38M68 236V38M90 236V38M112 236V38M134 236V38M156 236V38M178 236V38M200 236V38M222 236V38M244 236V38M266 236V38M288 236V38M310 236V38M332 236V38M354 236V38M376 236V38M24 236H376M24 214H376M24 192H376M24 170H376M24 148H376M24 126H376M24 104H376M24 82H376M24 60H376M24 38H376" class="grid"/>
<line x1="12" y1="214" x2="390" y2="214" class="axis arrow2 s1"/>
<line x1="200" y1="248" x2="200" y2="24" class="axis arrow2 s1"/>
<text x="396" y="219" class="lbl s1">X</text>
<text x="6" y="219" class="lbl s1" text-anchor="end">X′</text>
<text x="200" y="17" class="lbl s1" text-anchor="middle">Y</text>
<text x="200" y="265" class="lbl s1" text-anchor="middle">Y′</text>
<text x="195" y="230" class="lbl s1" text-anchor="end">O</text>
<text x="68" y="231" class="num small s1" text-anchor="middle">−3</text><text x="112" y="231" class="num small s1" text-anchor="middle">−2</text><text x="156" y="231" class="num small s1" text-anchor="middle">−1</text><text x="244" y="231" class="num small s1" text-anchor="middle">1</text><text x="288" y="231" class="num small s1" text-anchor="middle">2</text><text x="332" y="231" class="num small s1" text-anchor="middle">3</text>
<text x="194" y="130" class="num small s1" text-anchor="end">2</text><text x="194" y="86" class="num small s1" text-anchor="end">3</text>
<circle cx="68" cy="201" r="3.4" class="dot s2"/>
<text x="68" y="191" class="num s2" text-anchor="middle">0.30</text>
<circle cx="112" cy="194.4" r="3.4" class="dot s3"/>
<text x="112" y="184.4" class="num s3" text-anchor="middle">0.44</text>
<circle cx="156" cy="184.7" r="3.4" class="dot s4"/>
<text x="156" y="174.7" class="num s4" text-anchor="middle">0.67</text>
<circle cx="200" cy="170" r="3.4" class="dot s5"/>
<text x="208" y="185" class="num s5" text-anchor="start">(0, 1)</text>
<circle cx="244" cy="148" r="3.4" class="dot s6"/>
<text x="251" y="162" class="num s6" text-anchor="start">1.5</text>
<circle cx="288" cy="115" r="3.4" class="dot s7"/>
<text x="297" y="127" class="num s7" text-anchor="start">2.25</text>
<circle cx="332" cy="65.5" r="3.4" class="dot s8"/>
<text x="341" y="73.5" class="num s8" text-anchor="start">3.375</text>
<path d="M68 201 C75.3 200.1 82.7 199.1 90 198 C97.3 197 104.7 195.8 112 194.4 C119.3 193.1 126.7 191.7 134 190 C141.3 188.4 148.7 186.6 156 184.7 C163.3 182.7 170.7 180.5 178 178.1 C185.3 175.6 192.7 173 200 170 C207.3 167 214.7 163.8 222 160.1 C229.3 156.5 236.7 152.5 244 148 C251.3 143.5 258.7 138.6 266 133.2 C273.3 127.7 280.7 121.7 288 115 C295.3 108.3 302.7 100.9 310 92.8 C317.3 84.6 324.7 75.5 332 65.5" pathLength="1" class="draw sB thick s9"/>
<text x="259.4" y="90.8" class="lbl tB s9" text-anchor="middle">y = <tspan font-family="KaTeX_Main" font-style="normal">(3/2)</tspan><tspan dy="-6" font-size="11">x</tspan></text>
</svg>
:::

(খ), (গ) ও (ঘ) তিনটিতেই ভিত্তি $1$ এর চেয়ে বড়ো, তাই তিনটিই বাঁ থেকে ডানে ওঠে।
:::
:::

সবগুলো একই ছক কাগজে বসালে ভিত্তির প্রভাব এক নজরে ধরা পড়ে।

::: fig চিত্র: এক কাগজে পাঁচটি সূচক ফাংশন — সবাই $(0,1)$ দিয়ে যায়
<svg viewBox="-20 -8 445 373" width="400" class="anim">
<path d="M28 335V29M82 335V29M136 335V29M190 335V29M244 335V29M298 335V29M352 335V29M28 335H352M28 299H352M28 263H352M28 227H352M28 191H352M28 155H352M28 119H352M28 83H352M28 47H352" class="grid"/>
<line x1="16" y1="335" x2="366" y2="335" class="axis arrow2 s1"/>
<line x1="190" y1="335" x2="190" y2="15" class="axis arrow s1"/>
<text x="372" y="340" class="lbl s1">X</text>
<text x="10" y="340" class="lbl s1" text-anchor="end">X′</text>
<text x="190" y="8" class="lbl s1" text-anchor="middle">Y</text>
<text x="185" y="351" class="lbl s1" text-anchor="end">O</text>
<text x="28" y="352" class="num small s1" text-anchor="middle">−3</text><text x="82" y="352" class="num small s1" text-anchor="middle">−2</text><text x="136" y="352" class="num small s1" text-anchor="middle">−1</text><text x="244" y="352" class="num small s1" text-anchor="middle">1</text><text x="298" y="352" class="num small s1" text-anchor="middle">2</text><text x="352" y="352" class="num small s1" text-anchor="middle">3</text>
<text x="184" y="267" class="num small s1" text-anchor="end">2</text><text x="184" y="231" class="num small s1" text-anchor="end">3</text><text x="184" y="195" class="num small s1" text-anchor="end">4</text><text x="184" y="159" class="num small s1" text-anchor="end">5</text><text x="184" y="123" class="num small s1" text-anchor="end">6</text><text x="184" y="87" class="num small s1" text-anchor="end">7</text><text x="184" y="51" class="num small s1" text-anchor="end">8</text>
<path d="M28 47 C37 80.3 46 107.8 55 131.4 C64 154.9 73 174.4 82 191 C91 207.6 100 221.4 109 233.2 C118 244.9 127 254.7 136 263 C145 271.3 154 278.2 163 284.1 C172 290 181 294.8 190 299 C199 303.2 208 306.6 217 309.5 C226 312.5 235 314.9 244 317 C253 319.1 262 320.8 271 322.3 C280 323.7 289 325 298 326 C307 327 316 327.9 325 328.6 C334 329.4 343 330 352 330.5" pathLength="1" class="draw sD thick s2"/>
<text x="18" y="44" class="lbl tD s2" text-anchor="end"><tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">−x</tspan></text>
<path d="M28 322.3 C37 321.5 46 320.7 55 319.9 C64 319 73 318 82 317 C91 316 100 314.8 109 313.6 C118 312.4 127 311 136 309.5 C145 308.1 154 306.5 163 304.7 C172 303 181 301.1 190 299 C199 296.9 208 294.7 217 292.2 C226 289.7 235 287 244 284.1 C253 281.1 262 278 271 274.5 C280 271 289 267.2 298 263 C307 258.8 316 254.3 325 249.4 C334 244.4 343 239.1 352 233.2" pathLength="1" class="draw sC thick s3"/>
<text x="360" y="241.2" class="lbl tC s3" text-anchor="start"><tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">x/2</tspan></text>
<path d="M28 324.3 C37 323.6 46 322.8 55 321.9 C64 321.1 73 320.1 82 319 C91 317.9 100 316.7 109 315.4 C118 314.1 127 312.6 136 311 C145 309.4 154 307.6 163 305.6 C172 303.6 181 301.4 190 299 C199 296.6 208 293.9 217 290.9 C226 287.9 235 284.6 244 281 C253 277.4 262 273.3 271 268.9 C280 264.4 289 259.5 298 254 C307 248.5 316 242.5 325 235.8 C334 229.1 343 221.7 352 213.5" pathLength="1" class="draw sA thick s4"/>
<text x="360" y="211.5" class="lbl tA s4" text-anchor="start"><tspan font-family="KaTeX_Main" font-style="normal">(3/2)</tspan><tspan dy="-6" font-size="11">x</tspan></text>
<path d="M28 330.5 C37 330 46 329.4 55 328.6 C64 327.9 73 327 82 326 C91 325 100 323.7 109 322.3 C118 320.8 127 319.1 136 317 C145 314.9 154 312.5 163 309.5 C172 306.6 181 303.2 190 299 C199 294.8 208 290 217 284.1 C226 278.2 235 271.3 244 263 C253 254.7 262 244.9 271 233.2 C280 221.4 289 207.6 298 191 C307 174.4 316 154.9 325 131.4 C334 107.8 343 80.3 352 47" pathLength="1" class="draw sB thick s5"/>
<text x="360" y="52" class="lbl tB s5" text-anchor="start"><tspan font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-6" font-size="11">x</tspan></text>
<path d="M28 334.4 C37 334.3 46 334.1 55 333.9 C64 333.6 73 333.3 82 332.8 C91 332.2 100 331.5 109 330.5 C118 329.5 127 328.1 136 326 C145 323.9 154 321.2 163 317 C172 312.8 181 307.3 190 299 C199 290.7 208 279.6 217 263 C226 246.4 235 224.3 244 191 C253 157.7 262 113.5 271 47" pathLength="1" class="draw sR thick s6"/>
<text x="271" y="39" class="lbl tR s6" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">4</tspan><tspan dy="-6" font-size="11">x</tspan></text>
<circle cx="190" cy="299" r="4" class="dot s7"/>
<text x="196.5" y="137" class="num b s7" text-anchor="start">(0, 1)</text>
<line x1="211.6" y1="144.2" x2="191.6" y2="288.2" class="lead arrow s7"/>
</svg>
:::

::: tip এক নজরে লেখচিত্র চেনা
- প্রতিটি $y=a^x$ যায় $(0,1)$ ও $(1,a)$ দিয়ে। তাই লেখচিত্রে $x=1$-এ উচ্চতা দেখলেই ভিত্তি $a$ জানা যায়।
- $a>1$ হলে ভিত্তি যত বড়ো, $(0,1)$ এর ডানে রেখা তত খাড়া: $4^x$, তারপর $2^x$, $\left(\dfrac32\right)^x$, $2^{\frac x2}$।
- $y=a^x$ ও $y=a^{-x}$ পরস্পর $y$-অক্ষের সাপেক্ষে প্রতিবিম্ব।
:::
