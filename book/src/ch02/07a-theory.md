## ২.৫ ফাংশনের লেখচিত্র ও সমন্বিত উদাহরণ

$y=2x$ সূত্রটি দেখে $x$ বাড়লে $y$ কীভাবে বদলায়, তা চোখে দেখা যায় না। কিন্তু সূত্রটির একটি ছবি আঁকতে পারলে এক নজরেই বোঝা যায়। ফাংশনের এই ছবিই হলো **লেখচিত্র (Graph)**।

### অক্ষ, মূলবিন্দু ও স্থানাঙ্ক

::: concept বিন্দুর ঠিকানা
শ্রেণিকক্ষে কারও আসন বোঝাতে বলা হয় — "ডান দিকে $3$ নম্বর কলাম, সামনে থেকে $4$ নম্বর সারি"। দুটি সংখ্যা **নির্দিষ্ট ক্রমে** বললেই আসনটি পাওয়া যায়।

সমতলের বিন্দুর বেলাতেও তাই। আগে দুটি পরস্পর লম্ব রেখা ঠিক করি। তারপর ওই রেখা দুটি থেকে বিন্দুটি কত দূরে ও কোন দিকে, তা একটি ক্রমজোড় $(x,y)$ দিয়ে জানিয়ে দিই। ফরাসি দার্শনিক ও গণিতবিদ রেনে দেকার্ত (Rene Descartes, ১৫৯৬–১৬৫০) এভাবেই বীজগণিতের সংখ্যাকে জ্যামিতির বিন্দুর সাথে যুক্ত করেছিলেন।
:::

::: formula অক্ষ ও মূলবিন্দু
সমতলে দুটি সরলরেখা $XOX'$ ও $YOY'$ পরস্পর লম্বভাবে $O$ বিন্দুতে ছেদ করলে—

- রেখা দুটির প্রত্যেকটিকে **অক্ষ (axis)** বলে।
- অনুভূমিক রেখা $XOX'$ হলো **$x$-অক্ষ**, উল্লম্ব রেখা $YOY'$ হলো **$y$-অক্ষ**।
- অক্ষ দুটির ছেদবিন্দু $O$ হলো **মূলবিন্দু (Origin)**; এর স্থানাঙ্ক $(0,0)$।
:::

::: fig চিত্র: $P$ বিন্দুর স্থানাঙ্ক — $PM=ON=x$ এবং $PN=OM=y$
<svg viewBox="0 0 338 294" width="330" class="anim">
<path d="M26 268V26M48 268V26M70 268V26M92 268V26M114 268V26M136 268V26M158 268V26M180 268V26M202 268V26M224 268V26M246 268V26M268 268V26M290 268V26M312 268V26M26 268H312M26 246H312M26 224H312M26 202H312M26 180H312M26 158H312M26 136H312M26 114H312M26 92H312M26 70H312M26 48H312M26 26H312" class="grid"/>
<line x1="6" y1="158" x2="332" y2="158" class="axis arrow2 s1"/>
<text x="328" y="149" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="149" class="lbl s1" text-anchor="middle">X′</text>
<line x1="158" y1="288" x2="158" y2="6" class="axis arrow2 s2"/>
<text x="171" y="17" class="lbl s2" text-anchor="middle">Y</text>
<text x="172" y="286" class="lbl s2" text-anchor="middle">Y′</text>
<text x="148" y="174" class="lbl s2" text-anchor="middle">O</text>
<rect x="158" y="70" width="110" height="88" class="fillA s6" stroke="none" opacity=".5"/>
<circle cx="268" cy="70" r="3.2" class="dot s3"/>
<text x="272" y="60" class="lbl s3" text-anchor="middle">P(x, y)</text>
<line x1="268" y1="70" x2="268" y2="158" pathLength="1" class="draw s4 sB thick"/>
<path d="M259 158v-9h9" class="thin s4"/>
<text x="270" y="175" class="lbl s4" text-anchor="middle">N</text>
<text x="280" y="119" class="lbl tB s4" text-anchor="middle">y</text>
<line x1="268" y1="70" x2="158" y2="70" pathLength="1" class="draw s5 sA thick"/>
<path d="M158 79h9v-9" class="thin s5"/>
<text x="145" y="75" class="lbl s5" text-anchor="middle">M</text>
<text x="213.0" y="62" class="lbl tA s5" text-anchor="middle">x</text>
<text x="213.0" y="175" class="lbl tA s6" text-anchor="middle">x</text>
<text x="147" y="119" class="lbl tB s6" text-anchor="middle">y</text>
</svg>
:::

ছবিতে $P$ থেকে $x$-অক্ষ $XOX'$-এর উপর $PN$ এবং $y$-অক্ষ $YOY'$-এর উপর $PM$ লম্ব টানা হয়েছে। তাহলে $PMON$ একটি আয়ত, কারণ এর $M$, $O$ ও $N$ কোণ সমকোণ। আয়তের বিপরীত বাহু সমান। এখানে $P$ আছে $O$-এর ডানে ও উপরে, তাই $x$ ও $y$ দুটিই ধনাত্মক এবং—

- $PM=ON=x$, যা $YOY'$ (অর্থাৎ $y$-অক্ষ) থেকে $P$-এর লম্ব দূরত্ব।
- $PN=OM=y$, যা $XOX'$ (অর্থাৎ $x$-অক্ষ) থেকে $P$-এর লম্ব দূরত্ব।

::: formula স্থানাঙ্ক, ভুজ ও কোটি
অক্ষ দুটি থেকে কোনো বিন্দুর লম্ব দূরত্বকে **যথাযথ চিহ্নসহ** লিখলে যে সংখ্যা দুটি পাওয়া যায়, তা-ই বিন্দুটির **স্থানাঙ্ক**। $P(x,y)$ বিন্দুর ক্ষেত্রে—

- $x$ হলো **ভুজ (abscissa)** বা $x$ স্থানাঙ্ক,
- $y$ হলো **কোটি (ordinate)** বা $y$ স্থানাঙ্ক।

এভাবে পাওয়া $(x,y)$-কে **কার্তেসীয় স্থানাঙ্ক** বলে।
:::

**চিহ্ন কীভাবে ঠিক হয়?** দূরত্ব নিজে ঋণাত্মক নয়; চিহ্নটি দিক বোঝায়।

::: cards চিহ্ন মানে দিক
- **ভুজ ধনাত্মক**
  মূলবিন্দু থেকে ডানে যাও, $OX$ বরাবর।
- **ভুজ ঋণাত্মক**
  মূলবিন্দু থেকে বামে যাও, $OX'$ বরাবর।
- **কোটি ধনাত্মক**
  উপরে যাও, $OY$-এর দিকে।
- **কোটি ঋণাত্মক**
  নিচে যাও, $OY'$-এর দিকে।
:::

::: example অতিরিক্ত উদাহরণ: ছক কাগজে বিন্দু স্থাপন
ছক কাগজে $A(3,4)$, $B(-4,2)$, $C(-2,-3)$ ও $D(4,-2)$ বিন্দু স্থাপন করো।

::: sol
স্কেল: উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহু $=1$ একক। প্রতিবার মূলবিন্দু $O$ থেকে শুরু করি; আগে $x$, পরে $y$।

| বিন্দু | ভুজ দেখে | কোটি দেখে |
|---|---|---|
| $A(3,4)$ | ডানে $3$ ঘর | উপরে $4$ ঘর |
| $B(-4,2)$ | বামে $4$ ঘর | উপরে $2$ ঘর |
| $C(-2,-3)$ | বামে $2$ ঘর | নিচে $3$ ঘর |
| $D(4,-2)$ | ডানে $4$ ঘর | নিচে $2$ ঘর |

::: fig চিত্র: $O$ থেকে আগে ডানে বা বামে, তারপর উপরে বা নিচে
<svg viewBox="0 0 340 292" width="350" class="anim">
<path d="M26 266V26M50 266V26M74 266V26M98 266V26M122 266V26M146 266V26M170 266V26M194 266V26M218 266V26M242 266V26M266 266V26M290 266V26M314 266V26M26 266H314M26 242H314M26 218H314M26 194H314M26 170H314M26 146H314M26 122H314M26 98H314M26 74H314M26 50H314M26 26H314" class="grid"/>
<line x1="6" y1="146" x2="334" y2="146" class="axis arrow2 s1"/>
<text x="330" y="137" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="137" class="lbl s1" text-anchor="middle">X′</text>
<line x1="170" y1="286" x2="170" y2="6" class="axis arrow2 s2"/>
<text x="183" y="17" class="lbl s2" text-anchor="middle">Y</text>
<text x="184" y="284" class="lbl s2" text-anchor="middle">Y′</text>
<text x="160" y="162" class="lbl s2" text-anchor="middle">O</text>
<path d="M50 143v6" class="thin s1"/>
<text x="47" y="162" class="num small s1" text-anchor="middle">−5</text>
<path d="M74 143v6" class="thin s1"/>
<text x="71" y="162" class="num small s1" text-anchor="middle">−4</text>
<path d="M98 143v6" class="thin s1"/>
<text x="95" y="162" class="num small s1" text-anchor="middle">−3</text>
<path d="M122 143v6" class="thin s1"/>
<text x="119" y="139" class="num small s1" text-anchor="middle">−2</text>
<path d="M194 143v6" class="thin s1"/>
<text x="194" y="162" class="num small s1" text-anchor="middle">1</text>
<path d="M218 143v6" class="thin s1"/>
<text x="218" y="162" class="num small s1" text-anchor="middle">2</text>
<path d="M242 143v6" class="thin s1"/>
<text x="242" y="162" class="num small s1" text-anchor="middle">3</text>
<path d="M266 143v6" class="thin s1"/>
<text x="266" y="139" class="num small s1" text-anchor="middle">4</text>
<path d="M290 143v6" class="thin s1"/>
<text x="290" y="162" class="num small s1" text-anchor="middle">5</text>
<path d="M167 242h6" class="thin s2"/>
<text x="177" y="246" class="num small s2" text-anchor="start">−4</text>
<path d="M167 218h6" class="thin s2"/>
<text x="177" y="222" class="num small s2" text-anchor="start">−3</text>
<path d="M167 194h6" class="thin s2"/>
<text x="177" y="198" class="num small s2" text-anchor="start">−2</text>
<path d="M167 170h6" class="thin s2"/>
<text x="177" y="174" class="num small s2" text-anchor="start">−1</text>
<path d="M167 122h6" class="thin s2"/>
<text x="163" y="126" class="num small s2" text-anchor="end">1</text>
<path d="M167 98h6" class="thin s2"/>
<text x="163" y="102" class="num small s2" text-anchor="end">2</text>
<path d="M167 74h6" class="thin s2"/>
<text x="163" y="78" class="num small s2" text-anchor="end">3</text>
<path d="M167 50h6" class="thin s2"/>
<text x="163" y="54" class="num small s2" text-anchor="end">4</text>
<path d="M170 143H242V50" pathLength="1" class="draw s3 sA"/>
<circle cx="242" cy="50" r="3.2" class="dot s4"/>
<text x="242" y="40" class="num s4" text-anchor="middle"><tspan class="lbl">A</tspan>(3, 4)</text>
<path d="M170 143H74V98" pathLength="1" class="draw s5 sB"/>
<circle cx="74" cy="98" r="3.2" class="dot s6"/>
<text x="74" y="88" class="num s6" text-anchor="middle"><tspan class="lbl">B</tspan>(−4, 2)</text>
<path d="M170 149H122V218" pathLength="1" class="draw s7 sC"/>
<circle cx="122" cy="218" r="3.2" class="dot s8"/>
<text x="122" y="238" class="num s8" text-anchor="middle"><tspan class="lbl">C</tspan>(−2, −3)</text>
<path d="M170 149H266V194" pathLength="1" class="draw s9 sD"/>
<circle cx="266" cy="194" r="3.2" class="dot s10"/>
<text x="266" y="214" class="num s10" text-anchor="middle"><tspan class="lbl">D</tspan>(4, −2)</text>
</svg>
:::
:::
:::

::: tip অক্ষের উপরের বিন্দু
$x$-অক্ষের উপরের সব বিন্দুর কোটি $0$, যেমন $(5,0)$। $y$-অক্ষের উপরের সব বিন্দুর ভুজ $0$, যেমন $(0,-3)$।
:::

::: warn
$(3,4)$ ও $(4,3)$ আলাদা বিন্দু। স্থানাঙ্ক ক্রমজোড়, তাই ক্রম উল্টালে বিন্দুও বদলে যায়। প্রথম সংখ্যাটি সব সময় ভুজ।
:::

### ফাংশনের লেখচিত্র আঁকার পদ্ধতি

$y=f(x)$ ফাংশনে $x$-এর প্রতিটি মান থেকে $y$-এর একটি মান পাওয়া যায়, অর্থাৎ একটি ক্রমজোড় $(x,y)$ পাওয়া যায়। প্রতিটি ক্রমজোড় সমতলের একটি বিন্দু। এ রকম সব বিন্দু মিলেই ফাংশনটির লেখচিত্র।

সাধারণত **$x$-অক্ষ বরাবর স্বাধীন চলকের** মান আর **$y$-অক্ষ বরাবর অধীন চলকের** মান বসানো হয়।

::: steps $y=f(x)$-এর লেখচিত্র আঁকার ধাপ
1. **মান বাছাই করো:** ডোমেন থেকে $x$-এর কয়েকটি সুবিধাজনক মান নাও।
2. **$y$ নির্ণয় করো:** প্রতিটি $x$ সূত্রে বসিয়ে $y=f(x)$ বের করো এবং ছকে লেখো।
3. **ক্রমজোড় লেখো:** ছক থেকে $(x,y)$ ক্রমজোড়গুলো তৈরি করো।
4. **বিন্দু স্থাপন করো:** ছক কাগজে অক্ষ দুটি আঁকো, স্কেল লেখো, তারপর বিন্দুগুলো বসাও।
5. **যোগ করো:** $x$-এর মানের ক্রম অনুসারে বিন্দুগুলো রেখা টেনে যুক্ত করো।
:::

::: example উদাহরণ ২২
$y=2x$ ফাংশনের লেখচিত্র অঙ্কন করো, যেখানে $-3\leq x\leq 3$।

::: sol
**ধাপ ১ ও ২ — মানের ছক:** ডোমেন $-3\leq x\leq 3$ থেকে $x$-এর পূর্ণসংখ্যা মানগুলো নিই। যেমন $x=-3$ হলে $y=2\times(-3)=-6$, আবার $x=2$ হলে $y=2\times 2=4$।

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y=2x$ | $-6$ | $-4$ | $-2$ | $0$ | $2$ | $4$ | $6$ |

**ধাপ ৩ — ক্রমজোড়:**
$$(-3,-6),\ (-2,-4),\ (-1,-2),\ (0,0),\ (1,2),\ (2,4),\ (3,6)$$

**ধাপ ৪ — বিন্দু স্থাপন:** ছক কাগজে $XOX'$-কে $x$-অক্ষ, $YOY'$-কে $y$-অক্ষ এবং $O$-কে মূলবিন্দু ধরি। উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহুকে $1$ একক ধরে বিন্দু সাতটি বসাই।

**ধাপ ৫ — যোগ:** বিন্দুগুলো একই সরলরেখায় পড়ে। স্কেল দিয়ে এগুলো যোগ করলেই নির্ণেয় লেখচিত্র পাওয়া যায়।

::: fig চিত্র: $y=2x$, $-3\leq x\leq 3$ (স্কেল: ক্ষুদ্রতম বর্গের বাহু $=1$ একক)
<svg viewBox="0 0 404 360" width="400" class="anim">
<path d="M26 334V26M48 334V26M70 334V26M92 334V26M114 334V26M136 334V26M158 334V26M180 334V26M202 334V26M224 334V26M246 334V26M268 334V26M290 334V26M312 334V26M334 334V26M356 334V26M378 334V26M26 334H378M26 312H378M26 290H378M26 268H378M26 246H378M26 224H378M26 202H378M26 180H378M26 158H378M26 136H378M26 114H378M26 92H378M26 70H378M26 48H378M26 26H378" class="grid"/>
<line x1="6" y1="180" x2="398" y2="180" class="axis arrow2 s1"/>
<text x="394" y="171" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="171" class="lbl s1" text-anchor="middle">X′</text>
<line x1="202" y1="354" x2="202" y2="6" class="axis arrow2 s2"/>
<text x="215" y="17" class="lbl s2" text-anchor="middle">Y</text>
<text x="216" y="352" class="lbl s2" text-anchor="middle">Y′</text>
<text x="214" y="196" class="lbl s2" text-anchor="middle">O</text>
<path d="M70 177v6" class="thin s1"/>
<text x="67" y="196" class="num small s1" text-anchor="middle">−6</text>
<path d="M114 177v6" class="thin s1"/>
<text x="111" y="196" class="num small s1" text-anchor="middle">−4</text>
<path d="M158 177v6" class="thin s1"/>
<text x="155" y="196" class="num small s1" text-anchor="middle">−2</text>
<path d="M246 177v6" class="thin s1"/>
<text x="246" y="196" class="num small s1" text-anchor="middle">2</text>
<path d="M290 177v6" class="thin s1"/>
<text x="290" y="196" class="num small s1" text-anchor="middle">4</text>
<path d="M334 177v6" class="thin s1"/>
<text x="334" y="196" class="num small s1" text-anchor="middle">6</text>
<path d="M199 312h6" class="thin s2"/>
<text x="209" y="316" class="num small s2" text-anchor="start">−6</text>
<path d="M199 268h6" class="thin s2"/>
<text x="209" y="272" class="num small s2" text-anchor="start">−4</text>
<path d="M199 224h6" class="thin s2"/>
<text x="209" y="228" class="num small s2" text-anchor="start">−2</text>
<path d="M199 136h6" class="thin s2"/>
<text x="195" y="140" class="num small s2" text-anchor="end">2</text>
<path d="M199 92h6" class="thin s2"/>
<text x="195" y="96" class="num small s2" text-anchor="end">4</text>
<path d="M199 48h6" class="thin s2"/>
<text x="195" y="52" class="num small s2" text-anchor="end">6</text>
<circle cx="136" cy="312" r="3.2" class="dot s3"/>
<text x="127" y="317" class="num small s3" text-anchor="end">(−3, −6)</text>
<circle cx="158" cy="268" r="3.2" class="dot s4"/>
<text x="149" y="273" class="num small s4" text-anchor="end">(−2, −4)</text>
<circle cx="180" cy="224" r="3.2" class="dot s5"/>
<text x="171" y="229" class="num small s5" text-anchor="end">(−1, −2)</text>
<circle cx="202" cy="180" r="3.2" class="dot s6"/>
<text x="194" y="173" class="num small s6" text-anchor="end">(0, 0)</text>
<circle cx="224" cy="136" r="3.2" class="dot s7"/>
<text x="233" y="141" class="num small s7" text-anchor="start">(1, 2)</text>
<circle cx="246" cy="92" r="3.2" class="dot s8"/>
<text x="255" y="97" class="num small s8" text-anchor="start">(2, 4)</text>
<circle cx="268" cy="48" r="3.2" class="dot s9"/>
<text x="277" y="53" class="num small s9" text-anchor="start">(3, 6)</text>
<line x1="136" y1="312" x2="268" y2="48" pathLength="1" class="draw s10 hl"/>
<text x="276.8" y="75" class="num tB s10" text-anchor="start"><tspan class="lbl">y</tspan> = 2<tspan class="lbl">x</tspan></text>
</svg>
:::

লেখচিত্রটি মূলবিন্দুগামী একটি সরলরেখাংশ। $x$ প্রতি $1$ ঘর ডানে গেলে $y$ ঠিক $2$ ঘর উপরে ওঠে।
:::
:::

::: warn ডোমেনের বাইরে রেখা টানা
এখানে $-3\leq x\leq 3$ দেওয়া, তাই লেখচিত্র $(-3,-6)$ থেকে $(3,6)$ পর্যন্ত। পাঠ্যবইয়ের ছবিতে রেখাটি দুই দিকে তীরচিহ্ন দিয়ে আরও বাড়ানো আছে; সেটি শর্তহীন $y=2x$ ফাংশনের পুরো সরলরেখা দেখায়।
:::

### সরলরেখা, না বক্ররেখা?

বিন্দুগুলো সরলরেখায় যুক্ত হবে, নাকি মসৃণ বক্ররেখায়, তা **ফাংশনের প্রকৃতির উপর নির্ভর করে**। $y=2x$ সরলরেখা দিয়েছে। এবার $x^2$ আছে এমন একটি ফাংশন দেখো।

::: example অতিরিক্ত উদাহরণ: বক্ররেখার লেখচিত্র
$y=x^2$ ফাংশনের লেখচিত্র অঙ্কন করো, যেখানে $-2\leq x\leq 2$।

::: sol
| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $y=x^2$ | $4$ | $1$ | $0$ | $1$ | $4$ |

$(-2,4)$, $(-1,1)$, $(0,0)$, $(1,1)$, $(2,4)$ বিন্দুগুলো এক সরলরেখায় নেই। তাই স্কেল দিয়ে নয়, খালি হাতে মসৃণভাবে যোগ করি।

::: fig চিত্র: $y=x^2$, $-2\leq x\leq 2$ (উভয় অক্ষে ক্ষুদ্রতম বর্গের বাহু $=1$ একক)
<svg viewBox="0 0 324 256" width="310" class="anim">
<path d="M26 230V26M60 230V26M94 230V26M128 230V26M162 230V26M196 230V26M230 230V26M264 230V26M298 230V26M26 230H298M26 196H298M26 162H298M26 128H298M26 94H298M26 60H298M26 26H298" class="grid"/>
<line x1="6" y1="196" x2="318" y2="196" class="axis arrow2 s1"/>
<text x="314" y="187" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="187" class="lbl s1" text-anchor="middle">X′</text>
<line x1="162" y1="250" x2="162" y2="6" class="axis arrow2 s2"/>
<text x="175" y="17" class="lbl s2" text-anchor="middle">Y</text>
<text x="176" y="248" class="lbl s2" text-anchor="middle">Y′</text>
<text x="152" y="212" class="lbl s2" text-anchor="middle">O</text>
<path d="M60 193v6" class="thin s1"/>
<text x="57" y="212" class="num small s1" text-anchor="middle">−3</text>
<path d="M94 193v6" class="thin s1"/>
<text x="91" y="212" class="num small s1" text-anchor="middle">−2</text>
<path d="M128 193v6" class="thin s1"/>
<text x="125" y="212" class="num small s1" text-anchor="middle">−1</text>
<path d="M196 193v6" class="thin s1"/>
<text x="196" y="212" class="num small s1" text-anchor="middle">1</text>
<path d="M230 193v6" class="thin s1"/>
<text x="230" y="212" class="num small s1" text-anchor="middle">2</text>
<path d="M264 193v6" class="thin s1"/>
<text x="264" y="212" class="num small s1" text-anchor="middle">3</text>
<path d="M159 162h6" class="thin s2"/>
<text x="155" y="166" class="num small s2" text-anchor="end">1</text>
<path d="M159 128h6" class="thin s2"/>
<text x="155" y="132" class="num small s2" text-anchor="end">2</text>
<path d="M159 94h6" class="thin s2"/>
<text x="155" y="98" class="num small s2" text-anchor="end">3</text>
<path d="M159 60h6" class="thin s2"/>
<text x="155" y="64" class="num small s2" text-anchor="end">4</text>
<circle cx="94" cy="60" r="3.2" class="dot s3"/>
<text x="85" y="65" class="num small s3" text-anchor="end">(−2, 4)</text>
<circle cx="128" cy="162" r="3.2" class="dot s4"/>
<text x="119" y="167" class="num small s4" text-anchor="end">(−1, 1)</text>
<circle cx="162" cy="196" r="3.2" class="dot s5"/>
<text x="170" y="227" class="num small s5" text-anchor="start">(0, 0)</text>
<circle cx="196" cy="162" r="3.2" class="dot s6"/>
<text x="205" y="167" class="num small s6" text-anchor="start">(1, 1)</text>
<circle cx="230" cy="60" r="3.2" class="dot s7"/>
<text x="239" y="65" class="num small s7" text-anchor="start">(2, 4)</text>
<path d="M94 60Q162 332 230 60" pathLength="1" class="draw s8 hl"/>
<text x="221.5" y="111.0" class="num tB s8" text-anchor="start"><tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan>²</text>
</svg>
:::
:::
:::

::: compare সরলরেখা বনাম বক্ররেখা
| বৈশিষ্ট্য | $y=2x$ | $y=x^2$ |
|---|---|---|
| $x$-এর ঘাত | $1$ | $2$ |
| $x$ সমান হারে বাড়লে $y$ | সমান হারে বাড়ে ($2, 4, 6$) | অসমান হারে বদলায় ($0, 1, 4$) |
| লেখচিত্র | সরলরেখা | বক্ররেখা |
| যোগ করার উপায় | স্কেল দিয়ে | খালি হাতে, মসৃণভাবে |
:::

::: tip কয়টি বিন্দু নেবে?
$y=ax+b$ আকারের ফাংশনের লেখচিত্র সরলরেখা। দুটি বিন্দুই তা আঁকার জন্য যথেষ্ট, তবে তৃতীয় একটি বিন্দু নাও। তিনটি এক রেখায় না পড়লে বুঝবে হিসাবে ভুল আছে। বক্ররেখার জন্য বেশি বিন্দু নিতে হয়।
:::
