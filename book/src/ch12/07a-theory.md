## ১২.৪ লৈখিক পদ্ধতি: লেখচিত্র ও সমাধানের সংখ্যা

প্রতিস্থাপন, অপনয়ন ও আড়গুণনে আমরা হিসাব করে সমাধান বের করেছি। **লৈখিক পদ্ধতিতে (Graphical Method)** সমীকরণ দুটির ছবি আঁকা হয়, আর ছবি দেখেই বোঝা যায় সমাধান আছে কি না, থাকলে কয়টি।

### লেখচিত্র কী?

::: concept সমীকরণের ছবি
$2x+y=3$ সমীকরণে $x$-এর একটি মান বসালে $y$-এর একটি মান মেলে। যেমন $x=0$ হলে $y=3$, আর $x=1$ হলে $y=1$। প্রতিটি জোড়া $(x,y)$ ছক কাগজের একটি বিন্দু। এমন সব বিন্দু একসঙ্গে যে ছবি তৈরি করে, সেটিই সমীকরণটির **লেখচিত্র** বা লেখ।
:::

::: formula দুই চলকের সরল সমীকরণের লেখ
- $x$ ও $y$-এর সম্পর্ককে যে চিত্রে দেখানো হয়, তাকে ঐ সম্পর্কের **লেখচিত্র** বলে।
- দুই চলকবিশিষ্ট প্রত্যেক সরল সমীকরণের লেখ একটি **সরলরেখা**, আর তাতে **অসংখ্য বিন্দু** থাকে।
- রেখার উপরের প্রত্যেক বিন্দুর স্থানাঙ্ক সমীকরণটিকে সিদ্ধ করে; অর্থাৎ প্রতিটি বিন্দুই সমীকরণটির একটি সমাধান।
- লেখটি নির্দিষ্ট করতে **দুই বা ততোধিক** বিন্দু লাগে।
:::

**লেখ কেন সোজা হয়?** $2x+y=3$ থেকে $y=3-2x$। এখানে $x$-এর মান $1$ বাড়লে $y$-এর মান প্রতিবারই ঠিক $2$ কমে। সিঁড়ির সব ধাপ সমান বলে ধাপের কোণাগুলো এক সরলরেখায় পড়ে।

::: fig চিত্র: $2x+y=3$ — প্রতি ধাপে ডানে $1$ একক, নিচে $2$ একক; তাই লেখটি সরলরেখা
<svg viewBox="0 0 328 380" width="270" class="anim">
<line x1="34" y1="346" x2="34" y2="34" class="grid"/>
<line x1="60" y1="346" x2="60" y2="34" class="grid"/>
<line x1="86" y1="346" x2="86" y2="34" class="grid"/>
<line x1="112" y1="346" x2="112" y2="34" class="grid"/>
<line x1="138" y1="346" x2="138" y2="34" class="grid"/>
<line x1="164" y1="346" x2="164" y2="34" class="grid"/>
<line x1="190" y1="346" x2="190" y2="34" class="grid"/>
<line x1="216" y1="346" x2="216" y2="34" class="grid"/>
<line x1="242" y1="346" x2="242" y2="34" class="grid"/>
<line x1="268" y1="346" x2="268" y2="34" class="grid"/>
<line x1="294" y1="346" x2="294" y2="34" class="grid"/>
<line x1="34" y1="346" x2="294" y2="346" class="grid"/>
<line x1="34" y1="320" x2="294" y2="320" class="grid"/>
<line x1="34" y1="294" x2="294" y2="294" class="grid"/>
<line x1="34" y1="268" x2="294" y2="268" class="grid"/>
<line x1="34" y1="242" x2="294" y2="242" class="grid"/>
<line x1="34" y1="216" x2="294" y2="216" class="grid"/>
<line x1="34" y1="190" x2="294" y2="190" class="grid"/>
<line x1="34" y1="164" x2="294" y2="164" class="grid"/>
<line x1="34" y1="138" x2="294" y2="138" class="grid"/>
<line x1="34" y1="112" x2="294" y2="112" class="grid"/>
<line x1="34" y1="86" x2="294" y2="86" class="grid"/>
<line x1="34" y1="60" x2="294" y2="60" class="grid"/>
<line x1="34" y1="34" x2="294" y2="34" class="grid"/>
<line x1="24" y1="216" x2="304" y2="216" class="axis arrow2 s1"/>
<line x1="138" y1="356" x2="138" y2="24" class="axis arrow2 s1"/>
<text x="313" y="221" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">X</text>
<text x="11" y="221" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">X′</text>
<text x="142" y="21" class="lbl s1" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">Y</text>
<text x="144" y="368" class="lbl s1" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">Y′</text>
<text x="129" y="231" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">O</text>
<circle cx="112" cy="86" r="3.4" class="dot s2"/>
<text x="103" y="90" class="num s2" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(−1, 5)</text>
<circle cx="138" cy="138" r="3.4" class="dot s3"/>
<text x="147" y="134" class="num s3" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(0, 3)</text>
<circle cx="164" cy="190" r="3.4" class="dot s4"/>
<text x="173" y="186" class="num s4" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(1, 1)</text>
<circle cx="190" cy="242" r="3.4" class="dot s5"/>
<text x="187" y="262" class="num s5" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(2, −1)</text>
<circle cx="216" cy="294" r="3.4" class="dot s6"/>
<text x="225" y="290" class="num s6" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(3, −3)</text>
<line x1="112" y1="86" x2="138" y2="86" class="hl s7"/>
<line x1="138" y1="86" x2="138" y2="138" class="aux s7"/>
<line x1="138" y1="138" x2="164" y2="138" class="hl s8"/>
<line x1="164" y1="138" x2="164" y2="190" class="aux s8"/>
<line x1="164" y1="190" x2="190" y2="190" class="hl s9"/>
<line x1="190" y1="190" x2="190" y2="242" class="aux s9"/>
<line x1="190" y1="242" x2="216" y2="242" class="hl s10"/>
<line x1="216" y1="242" x2="216" y2="294" class="aux s10"/>
<line x1="88.6" y1="39.2" x2="239.4" y2="340.8" class="draw thick s11" pathLength="1"/>
<text x="216.0" y="96.4" class="bn tB s7" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">ডানে 1 ঘর</text>
<text x="216.0" y="119.8" class="bn tA s7" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">নিচে 2 ঘর</text>
<text x="245.4" y="330.4" class="num s11" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">2x + y = 3</text>
<text x="34" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−4</text>
<text x="60" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−3</text>
<text x="86" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−2</text>
<text x="112" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−1</text>
<text x="164" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">1</text>
<text x="190" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">2</text>
<text x="216" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">3</text>
<text x="242" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">4</text>
<text x="268" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">5</text>
<text x="294" y="230" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">6</text>
<text x="133" y="350" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−5</text>
<text x="133" y="324" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−4</text>
<text x="133" y="298" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−3</text>
<text x="133" y="272" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−2</text>
<text x="133" y="246" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−1</text>
<text x="133" y="194" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">1</text>
<text x="133" y="168" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">2</text>
<text x="133" y="142" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">3</text>
<text x="133" y="64" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">6</text>
<text x="133" y="38" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">7</text>
</svg>
:::

### লেখচিত্র আঁকার নিয়ম

::: steps একটি সমীকরণের লেখ আঁকার ধাপ
1. **$y$-কে আলাদা করো:** সমীকরণটিকে $y=\ldots$ আকারে লেখো।
2. **ছক বানাও:** $x$-এর তিনটি সুবিধাজনক মান নিয়ে $y$-এর মান বের করো।
3. **অক্ষ আঁকো:** ছক কাগজে $XOX'$ হলো $x$-অক্ষ, $YOY'$ হলো $y$-অক্ষ, আর $O$ মূলবিন্দু।
4. **একক ঠিক করো:** যেমন, ক্ষুদ্রতম বর্গের প্রতি বাহু $=1$ একক। খাতায় এটি লিখে দাও।
5. **বিন্দু বসাও:** $(x,y)$ বিন্দুতে আগে $x$ ধরে ডানে বা বাঁয়ে, পরে $y$ ধরে উপরে বা নিচে যাও।
6. **যোগ করো:** স্কেল দিয়ে বিন্দুগুলো যোগ করে রেখাটি দুই দিকে বাড়িয়ে দাও।
:::

::: tip দুটি বিন্দুই যথেষ্ট, তবু তিনটি কেন?
দুটি বিন্দু দিয়ে সব সময়ই একটি সরলরেখা টানা যায়, তাই একটি বিন্দু ভুল হলেও ধরা পড়ে না। তৃতীয় বিন্দুটি **পরীক্ষক**: তিনটি বিন্দু এক রেখায় না পড়লে বুঝবে ছকে বা বিন্দু বসানোতে ভুল আছে।
:::

::: tip মান ও একক বাছাই
- $y$-এর সূত্রে ভগ্নাংশ থাকলে $x$-এর এমন মান নাও, যাতে $y$ পূর্ণসংখ্যা হয়।
- স্থানাঙ্কে $\dfrac12$ থাকলে ক্ষুদ্রতম বর্গের **দুই** বাহুর দৈর্ঘ্যকে $1$ একক ধরো; তখন $\dfrac12$ মানে ঠিক এক ঘর।
:::

::: warn
$(-1,5)$ আর $(5,-1)$ এক বিন্দু নয়। প্রথম সংখ্যাটি $x$ (ডানে-বাঁয়ে), দ্বিতীয়টি $y$ (উপরে-নিচে)। আর দুটি সমীকরণের লেখ একই ছক কাগজে, **একই অক্ষ ও একই একক** নিয়ে আঁকতে হবে।
:::

এবার একসঙ্গে দুটি সমীকরণের লেখ আঁকি। দুটি সরলরেখা তিনভাবে থাকতে পারে: একটির উপর আরেকটি, পাশাপাশি সমান্তরাল, অথবা পরস্পরছেদী।

### সমাপতিত রেখা: অসংখ্য সমাধান

::: example উদাহরণ: যে জোটের দুটি লেখ মিলে যায়
লেখচিত্রের সাহায্যে সমীকরণজোটটির সমাধান সম্পর্কে সিদ্ধান্ত নাও:
$$2x+y=3\quad\ldots(1)\qquad\qquad 4x+2y=6\quad\ldots(2)$$

::: sol
**সমীকরণ (1) থেকে:** $y=3-2x$

- $x=-1$ হলে $y=3-2(-1)=5$
- $x=0$ হলে $y=3-0=3$
- $x=3$ হলে $y=3-2\times3=-3$

| $x$ | $-1$ | $0$ | $3$ |
|---|---|---|---|
| $y$ | $5$ | $3$ | $-3$ |

**সমীকরণ (2) থেকে:** $2y=6-4x$, অর্থাৎ $y=\dfrac{6-4x}{2}$

- $x=-2$ হলে $y=\{6-4(-2)\}\div2=14\div2=7$
- $x=0$ হলে $y=(6-0)\div2=3$
- $x=6$ হলে $y=(6-24)\div2=-18\div2=-9$

| $x$ | $-2$ | $0$ | $6$ |
|---|---|---|---|
| $y$ | $7$ | $3$ | $-9$ |

ছক কাগজে $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ, $O$ মূলবিন্দু। ক্ষুদ্রতম বর্গের প্রতি বাহুর দৈর্ঘ্য $=1$ একক। (1)-এর তিনটি বিন্দু বসিয়ে যোগ করি, তারপর (2)-এর তিনটি বিন্দু বসিয়ে যোগ করি।

::: fig চিত্র: $2x+y=3$ (নীল) ও $4x+2y=6$ (কমলা) — একটি অন্যটির উপর সমাপতিত
<svg viewBox="0 0 428 428" width="320" class="anim">
<line x1="34" y1="394" x2="34" y2="34" class="grid"/>
<line x1="52" y1="394" x2="52" y2="34" class="grid"/>
<line x1="70" y1="394" x2="70" y2="34" class="grid"/>
<line x1="88" y1="394" x2="88" y2="34" class="grid"/>
<line x1="106" y1="394" x2="106" y2="34" class="grid"/>
<line x1="124" y1="394" x2="124" y2="34" class="grid"/>
<line x1="142" y1="394" x2="142" y2="34" class="grid"/>
<line x1="160" y1="394" x2="160" y2="34" class="grid"/>
<line x1="178" y1="394" x2="178" y2="34" class="grid"/>
<line x1="196" y1="394" x2="196" y2="34" class="grid"/>
<line x1="214" y1="394" x2="214" y2="34" class="grid"/>
<line x1="232" y1="394" x2="232" y2="34" class="grid"/>
<line x1="250" y1="394" x2="250" y2="34" class="grid"/>
<line x1="268" y1="394" x2="268" y2="34" class="grid"/>
<line x1="286" y1="394" x2="286" y2="34" class="grid"/>
<line x1="304" y1="394" x2="304" y2="34" class="grid"/>
<line x1="322" y1="394" x2="322" y2="34" class="grid"/>
<line x1="340" y1="394" x2="340" y2="34" class="grid"/>
<line x1="358" y1="394" x2="358" y2="34" class="grid"/>
<line x1="376" y1="394" x2="376" y2="34" class="grid"/>
<line x1="394" y1="394" x2="394" y2="34" class="grid"/>
<line x1="34" y1="394" x2="394" y2="394" class="grid"/>
<line x1="34" y1="376" x2="394" y2="376" class="grid"/>
<line x1="34" y1="358" x2="394" y2="358" class="grid"/>
<line x1="34" y1="340" x2="394" y2="340" class="grid"/>
<line x1="34" y1="322" x2="394" y2="322" class="grid"/>
<line x1="34" y1="304" x2="394" y2="304" class="grid"/>
<line x1="34" y1="286" x2="394" y2="286" class="grid"/>
<line x1="34" y1="268" x2="394" y2="268" class="grid"/>
<line x1="34" y1="250" x2="394" y2="250" class="grid"/>
<line x1="34" y1="232" x2="394" y2="232" class="grid"/>
<line x1="34" y1="214" x2="394" y2="214" class="grid"/>
<line x1="34" y1="196" x2="394" y2="196" class="grid"/>
<line x1="34" y1="178" x2="394" y2="178" class="grid"/>
<line x1="34" y1="160" x2="394" y2="160" class="grid"/>
<line x1="34" y1="142" x2="394" y2="142" class="grid"/>
<line x1="34" y1="124" x2="394" y2="124" class="grid"/>
<line x1="34" y1="106" x2="394" y2="106" class="grid"/>
<line x1="34" y1="88" x2="394" y2="88" class="grid"/>
<line x1="34" y1="70" x2="394" y2="70" class="grid"/>
<line x1="34" y1="52" x2="394" y2="52" class="grid"/>
<line x1="34" y1="34" x2="394" y2="34" class="grid"/>
<line x1="24" y1="196" x2="404" y2="196" class="axis arrow2 s1"/>
<line x1="214" y1="404" x2="214" y2="24" class="axis arrow2 s1"/>
<text x="413" y="201" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">X</text>
<text x="11" y="201" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">X′</text>
<text x="218" y="21" class="lbl s1" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">Y</text>
<text x="220" y="416" class="lbl s1" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">Y′</text>
<text x="205" y="211" class="lbl s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">O</text>
<line x1="161.8" y1="37.6" x2="338.2" y2="390.4" class="draw sA s4" pathLength="1" style="stroke-width:8px;stroke:#8fc3ee"/>
<circle cx="196" cy="106" r="3.4" class="dot s2"/>
<text x="186" y="110" class="num tA s2" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(−1, 5)</text>
<circle cx="214" cy="142" r="3.4" class="dot s2"/>
<text x="223" y="144" class="num s2" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(0, 3)</text>
<circle cx="268" cy="250" r="3.4" class="dot s2"/>
<text x="278" y="254" class="num tA s2" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(3, −3)</text>
<line x1="161.8" y1="37.6" x2="338.2" y2="390.4" class="draw hl s8" pathLength="1" style="stroke-width:1.8px"/>
<circle cx="178" cy="70" r="5.5" class="fillW hl s6"/>
<text x="167" y="74" class="num tB s6" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(−2, 7)</text>
<circle cx="214" cy="142" r="5.5" class="fillW hl s6"/>
<circle cx="214" cy="142" r="2.6" class="dot s6"/>
<circle cx="322" cy="358" r="5.5" class="fillW hl s6"/>
<text x="333" y="362" class="num tB s6" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(6, −9)</text>
<text x="255.4" y="77.2" class="num tA s4" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(1) 2x + y = 3</text>
<text x="255.4" y="98.8" class="num tB s8" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">(2) 4x + 2y = 6</text>
<text x="255.4" y="122.2" class="bn s9" text-anchor="start" style="paint-order:stroke;stroke:#fff;stroke-width:4px">একই রেখা (সমাপতিত)</text>
<text x="34" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−10</text>
<text x="70" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−8</text>
<text x="106" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−6</text>
<text x="142" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−4</text>
<text x="178" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−2</text>
<text x="286" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">4</text>
<text x="322" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">6</text>
<text x="358" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">8</text>
<text x="394" y="210" class="num small s1" text-anchor="middle" style="paint-order:stroke;stroke:#fff;stroke-width:4px">10</text>
<text x="209" y="380" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−10</text>
<text x="209" y="344" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−8</text>
<text x="209" y="308" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−6</text>
<text x="209" y="272" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−4</text>
<text x="209" y="236" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">−2</text>
<text x="209" y="164" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">2</text>
<text x="209" y="92" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">6</text>
<text x="209" y="56" class="num small s1" text-anchor="end" style="paint-order:stroke;stroke:#fff;stroke-width:4px">8</text>
</svg>
:::

**পর্যবেক্ষণ:** দ্বিতীয় রেখাটি প্রথমটির ঠিক উপরে পড়েছে। এমন রেখাকে **সমাপতিত** বলে; চোখে দেখা যায় একটিমাত্র রেখা।

**কারণ:** (2)-এর উভয়পক্ষকে $2$ দিয়ে ভাগ করলে $2x+y=3$, অর্থাৎ (1) পাওয়া যায়। সমীকরণ দুটি আসলে একই সম্পর্কের দুই রূপ।

রেখার প্রতিটি বিন্দুই উভয় সমীকরণের সমাধান। রেখায় বিন্দু অসংখ্য, তাই সমাধানও অসংখ্য।

**উত্তর:** জোটটি সমঞ্জস্য ও পরস্পর নির্ভরশীল; সমাধান অসংখ্য, যেমন $(-2,7)$, $(-1,5)$, $(0,3)$, $(3,-3)$।
:::
:::
