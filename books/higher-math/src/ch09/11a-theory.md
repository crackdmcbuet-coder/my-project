## ৯.৮ ফাংশনের লেখচিত্র

সূত্র দেখে একটি ফাংশনের মান বের করা যায়, কিন্তু সে কোথায় বাড়ে, কোথায় কমে, কত দূর যায়, তা এক নজরে ধরা পড়ে ছবিতে। এই অংশে সূচকীয় ফাংশন $y=a^x$ ও লগারিদমীয় ফাংশন $y=\log_a x$ এর ছবি আঁকবে এবং ছবি থেকেই ডোমেন ও রেঞ্জ পড়বে। (পরমমান ফাংশন $y=\lvert x\rvert$ এর লেখচিত্র আগের অংশেই দেখেছ।)

### লেখচিত্র কী

::: concept লেখচিত্র হলো ফাংশনের ছবি
প্রতি ঘণ্টায় জ্বর মেপে ছক কাগজে বিন্দু বসালে যে রেখাটি পাও, সেটি দেখে জ্বর কখন বাড়ল আর কখন কমল, সঙ্গে সঙ্গে বলা যায়। ফাংশনের বেলায়ও তাই: প্রতিটি $x$ এর জন্য $y=f(x)$ বের করে $(x,y)$ বিন্দুটি বসাও। সবগুলো বিন্দু মিলে যে রেখা হয়, সেটিই ফাংশনের ছবি।
:::

::: formula ফাংশনের লেখচিত্র
$f$ ফাংশনের ডোমেনের সকল $x$ এর জন্য $(x,\,f(x))$ বিন্দুগুলোর সেট সমতলে স্থাপন করলে যে জ্যামিতিক চিত্র পাওয়া যায়, তাকে $f$ এর **লেখচিত্র** বলে।

$$(p,q)\ \text{বিন্দুটি লেখচিত্রের উপর} \iff q=f(p)$$
:::

ছবি থেকে ডোমেন ও রেঞ্জ পড়ার সহজ উপায় হলো *ছায়া* ভাবা। রেখাটির উপর-নিচ থেকে আলো ফেললে $x$-অক্ষে যে ছায়া পড়ে তা **ডোমেন**, আর পাশ থেকে আলো ফেললে $y$-অক্ষে যে ছায়া পড়ে তা **রেঞ্জ**।

::: fig চিত্র: $x$-অক্ষের উপর ছায়া ডোমেন (নীল), $y$-অক্ষের উপর ছায়া রেঞ্জ (সবুজ)
<svg viewBox="0 0 380 262" width="360" class="anim">
<path d="M50 32V228M90 32V228M130 32V228M170 32V228M210 32V228M250 32V228M290 32V228M330 32V228M50 228H330M50 200H330M50 172H330M50 144H330M50 116H330M50 88H330M50 60H330M50 32H330" class="grid"/><line x1="42.0" y1="200" x2="340.0" y2="200" class="axis arrow2"/><line x1="170" y1="236.0" x2="170" y2="22.0" class="axis arrow2"/>
<text x="345.0" y="205.0" class="lbl" text-anchor="start">X</text><text x="39.0" y="205.0" class="lbl" text-anchor="end">X′</text><text x="170.0" y="16.0" class="lbl" text-anchor="middle">Y</text>
<text x="170.0" y="253.0" class="lbl" text-anchor="middle">Y′</text><text x="165.0" y="214.0" class="lbl" text-anchor="end">O</text><path d="M90.0 187.6 L95.0 186.9 L100.0 186.2 L105.0 185.5 L110.0 184.8 L115.0 184.0 L120.0 183.1 L125.0 182.3 L130.0 181.3 L135.0 180.4 L140.0 179.3 L145.0 178.3 L150.0 177.1 L155.0 175.9 L160.0 174.7 L165.0 173.4 L170.0 172.0 L175.0 170.5 L180.0 169.0 L185.0 167.4 L190.0 165.7 L195.0 163.9 L200.0 162.0 L205.0 160.1 L210.0 158.0 L215.0 155.8 L220.0 153.5 L225.0 151.1 L230.0 148.6 L235.0 145.9 L240.0 143.1 L245.0 140.1 L250.0 137.0 L255.0 133.7 L260.0 130.3 L265.0 126.7 L270.0 122.8 L275.0 118.8 L280.0 114.6 L285.0 110.2 L290.0 105.5 L295.0 100.6 L300.0 95.4 L305.0 90.0 L310.0 84.3 L315.0 78.2 L320.0 71.9 L325.0 65.3 L330.0 58.2" pathLength="1" class="hl thick draw s1"/>
<circle cx="90" cy="187.6" r="3" class="dot s1"/><circle cx="330" cy="58.2" r="3" class="dot s1"/><line x1="90" y1="187.6" x2="90" y2="200" class="dash aux s2"/>
<line x1="330" y1="58.2" x2="330" y2="200" class="dash aux s2"/><line x1="90" y1="200" x2="330" y2="200" class="sA thick s3"/><line x1="90" y1="187.6" x2="170" y2="187.6" class="dash sC s4"/>
<line x1="330" y1="58.2" x2="170" y2="58.2" class="dash sC s4"/><line x1="170" y1="187.6" x2="170" y2="58.2" class="sC thick s5"/><text x="250.0" y="220.0" class="bn tA s3" text-anchor="middle">ডোমেন</text>
<text x="160.0" y="121.0" class="bn tC s5" text-anchor="end">রেঞ্জ</text><text x="90.0" y="217.0" class="lbl s3" text-anchor="middle">a</text><text x="330.0" y="217.0" class="lbl s3" text-anchor="middle">b</text>
</svg>
:::

::: steps যেকোনো ফাংশনের লেখচিত্র আঁকার ধাপ
1. **ডোমেন দেখো:** $x$ এর কোন কোন মান নেওয়া যাবে, আগে ঠিক করো।
2. **ছক বানাও:** সুবিধাজনক কয়েকটি $x$ নিয়ে $y$ বের করো।
3. **বিন্দু বসাও:** স্কেল ঠিক করে ছক কাগজে বিন্দুগুলো স্থাপন করো।
4. **প্রান্তের আচরণ ভাবো:** $x$ খুব বড় বা খুব ছোট হলে $y$ কোথায় যায়, দেখো।
5. **মসৃণ রেখায় যোগ করো:** স্কেল দিয়ে ভাঙা রেখা নয়, হাতে মসৃণ বক্ররেখা টানো এবং দুই প্রান্তে তীর দাও।
:::

### $y=a^x$ এর লেখচিত্র

সূচকীয় ফাংশনে $a>0$ এবং $a\neq1$। তাই দুটি ক্ষেত্র আলাদা করে দেখতে হবে: $a>1$ এবং $0<a<1$। দুই ক্ষেত্রেই $x$ এর যেকোনো বাস্তব মানের জন্য $a^x$ ধনাত্মক; তাই রেখাটি পুরোপুরি $x$-অক্ষের উপরে থাকে।

#### (i) যখন $a>1$

::: concept দ্বিগুণ হওয়ার গল্প
একটি পাত্রে জীবাণুর পরিমাণ প্রতি ঘণ্টায় দ্বিগুণ হয়, এখন আছে $1$ একক। $x$ ঘণ্টা পরে থাকবে $2^x$ একক: $2,4,8,16,\ldots$, খুব দ্রুত বাড়ে। পেছনে তাকাও: $1$ ঘণ্টা আগে ছিল $\dfrac12$, $2$ ঘণ্টা আগে $\dfrac14$, $10$ ঘণ্টা আগে $\dfrac1{1024}$। যত পেছনে যাও তত কমে, কিন্তু কখনো একদম শূন্য হয় না। $y=2^x$ এর ছবিটি ঠিক এই গল্পই বলে।
:::

**ধাপ ১ (ডান দিক):** $x$ বাড়লে $a^x$ বাড়ে। কারণ $h>0$ হলে $a^h>1$, ফলে
$$a^{x+h}=a^x\cdot a^h>a^x$$
আর $x\to\infty$ হলে $y\to\infty$।

**ধাপ ২ (মাঝখান):** $x=0$ হলে $y=a^0=1$। তাই $a$ যা-ই হোক, রেখাটি $(0,1)$ বিন্দু দিয়ে যায়।

**ধাপ ৩ (বাঁ দিক):** $x$ ঋণাত্মক হয়ে শূন্য থেকে যত দূরে সরে, $y$ তত ছোট হয়। যেমন $x=-n$ হলে $y=a^{-n}=\dfrac1{a^n}$; $n$ বড় হলে হর বিশাল, ভগ্নাংশটি শূন্যের কাছে। অর্থাৎ $x\to-\infty$ হলে $y\to0$।

::: fig চিত্র: $y=a^x$, যখন $a>1$ (বাঁ থেকে ডানে ঊর্ধ্বগামী)
<svg viewBox="0 0 410 265" width="390" class="anim">
<path d="M30 44V226M64 44V226M98 44V226M132 44V226M166 44V226M200 44V226M234 44V226M268 44V226M302 44V226M336 44V226M370 44V226M30 226H370M30 200H370M30 174H370M30 148H370M30 122H370M30 96H370M30 70H370M30 44H370" class="grid"/><line x1="22.0" y1="200" x2="380.0" y2="200" class="axis arrow2"/><line x1="200" y1="234.0" x2="200" y2="34.0" class="axis arrow2"/>
<text x="385.0" y="205.0" class="lbl" text-anchor="start">X</text><text x="19.0" y="205.0" class="lbl" text-anchor="end">X′</text><text x="200.0" y="28.0" class="lbl" text-anchor="middle">Y</text>
<text x="200.0" y="251.0" class="lbl" text-anchor="middle">Y′</text><text x="195.0" y="214.0" class="lbl" text-anchor="end">O</text><circle cx="200" cy="174" r="3" class="dot s1"/>
<text x="191.0" y="166.0" class="num small s1" text-anchor="end">(0, 1)</text><path d="M200.0 174.0 L202.7 173.0 L205.3 172.0 L208.0 171.0 L210.6 169.9 L213.3 168.8 L215.9 167.6 L218.6 166.4 L221.2 165.1 L223.9 163.8 L226.6 162.5 L229.2 161.1 L231.9 159.6 L234.5 158.1 L237.2 156.5 L239.8 154.9 L242.5 153.2 L245.2 151.5 L247.8 149.6 L250.5 147.8 L253.1 145.8 L255.8 143.8 L258.4 141.7 L261.1 139.5 L263.8 137.2 L266.4 134.9 L269.1 132.5 L271.7 129.9 L274.4 127.3 L277.0 124.6 L279.7 121.8 L282.3 118.8 L285.0 115.8 L287.7 112.7 L290.3 109.4 L293.0 106.0 L295.6 102.5 L298.3 98.8 L300.9 95.1 L303.6 91.1 L306.2 87.1 L308.9 82.8 L311.6 78.5 L314.2 73.9 L316.9 69.2 L319.5 64.3 L322.2 59.2 L324.8 54.0 L327.5 48.5" pathLength="1" class="hl thick draw s2"/><path d="M36.8 197.3 L40.2 197.1 L43.6 197.0 L47.0 196.9 L50.4 196.7 L53.8 196.6 L57.2 196.4 L60.6 196.2 L64.0 196.0 L67.4 195.8 L70.8 195.6 L74.2 195.4 L77.6 195.2 L81.0 195.0 L84.4 194.7 L87.8 194.5 L91.2 194.2 L94.6 193.9 L98.0 193.7 L101.4 193.3 L104.8 193.0 L108.2 192.7 L111.6 192.3 L115.0 192.0 L118.4 191.6 L121.8 191.2 L125.2 190.8 L128.6 190.3 L132.0 189.8 L135.4 189.4 L138.8 188.8 L142.2 188.3 L145.6 187.7 L149.0 187.2 L152.4 186.5 L155.8 185.9 L159.2 185.2 L162.6 184.5 L166.0 183.8 L169.4 183.0 L172.8 182.1 L176.2 181.3 L179.6 180.4 L183.0 179.4 L186.4 178.5 L189.8 177.4 L193.2 176.3 L196.6 175.2 L200.0 174.0" pathLength="1" class="hl thick draw s3"/>
<line x1="327.5" y1="48.5" x2="330.9" y2="41.2" class="hl thick arrow s4"/><line x1="36.8" y1="197.3" x2="33.4" y2="197.4" class="hl thick arrow s4"/><circle cx="234" cy="158.4" r="3" class="dot s5"/>
<text x="243.0" y="164.4" class="num small s5" text-anchor="start">(1, a)</text><text x="322.8" y="98.6" class="num tB s2" text-anchor="start">y = a<tspan dy="-6" font-size="12">x</tspan></text><text x="322.8" y="116.6" class="num small tB s2" text-anchor="start">a &gt; 1</text>
<text x="101.4" y="181.0" class="num small tA s4" text-anchor="middle">y → 0</text>
</svg>
:::

::: formula $y=a^x,\ a>1$
ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$। রেখাটি $(0,1)$ বিন্দুগামী এবং সর্বত্র ঊর্ধ্বগামী।
:::

রেঞ্জে সব ধনাত্মক সংখ্যা কেন আছে? যেকোনো $y>0$ নাও; $x=\log_a y$ বসালে $a^x=y$ হয়। অর্থাৎ প্রতিটি ধনাত্মক $y$ কোনো না কোনো $x$ থেকে পাওয়া যায়, আর শূন্য বা ঋণাত্মক $y$ কখনোই পাওয়া যায় না।

::: warn
রেখাটি বাঁ দিকে $x$-অক্ষের *খুব কাছে* যায়, কিন্তু তাকে ছোঁয় না, কাটেও না। কারণ $a^x=0$ সমীকরণের কোনো সমাধান নেই। খাতায় আঁকার সময় রেখাটিকে $x$-অক্ষের সাথে মিশিয়ে দিলে রেঞ্জ $(0,\infty)$ এর সাথে ছবিটি মিলবে না।
:::

#### (ii) যখন $0<a<1$

::: concept অর্ধেক হওয়ার গল্প
একটি ওষুধের পরিমাণ রক্তে প্রতি ঘণ্টায় অর্ধেক হয়। এখন $1$ একক থাকলে $x$ ঘণ্টা পরে থাকে $\left(\dfrac12\right)^x$ একক: $\dfrac12,\dfrac14,\dfrac18,\ldots$। এবার সামনে গেলে কমে, আর পেছনে তাকালে বাড়ে। গল্পটি আগেরটির ঠিক উল্টো।
:::

**ধাপ ১ (ডান দিক):** ভগ্নাংশকে বারবার নিজের সাথে গুণ করলে ছোট হতে থাকে। তাই $x\to\infty$ হলে $y\to0$।

**ধাপ ২ (মাঝখান):** $x=0$ হলে $y=a^0=1$; এই রেখাও $(0,1)$ বিন্দুগামী।

**ধাপ ৩ (বাঁ দিক):** $x$ ঋণাত্মক দিকে যত দূরে যায়, $y$ তত বাড়ে; $x\to-\infty$ হলে $y\to\infty$।

$a=\dfrac12$ নিয়ে ধাপ ৩ মিলিয়ে দেখো:

| $x$ | $-1$ | $-2$ | $-3$ | $\cdots$ | $-n$ |
|---|---|---|---|---|---|
| $y=\left(\frac12\right)^x$ | $2$ | $2^2=4$ | $2^3=8$ | $\cdots$ | $2^n$ |

$n\to\infty$ হলে $2^n\to\infty$, অর্থাৎ $y\to\infty$।

::: fig চিত্র: $y=a^x$, যখন $0<a<1$ (বাঁ থেকে ডানে নিম্নগামী)
<svg viewBox="0 0 410 265" width="390" class="anim">
<path d="M30 44V226M64 44V226M98 44V226M132 44V226M166 44V226M200 44V226M234 44V226M268 44V226M302 44V226M336 44V226M370 44V226M30 226H370M30 200H370M30 174H370M30 148H370M30 122H370M30 96H370M30 70H370M30 44H370" class="grid"/><line x1="22.0" y1="200" x2="380.0" y2="200" class="axis arrow2"/><line x1="200" y1="234.0" x2="200" y2="34.0" class="axis arrow2"/>
<text x="385.0" y="205.0" class="lbl" text-anchor="start">X</text><text x="19.0" y="205.0" class="lbl" text-anchor="end">X′</text><text x="200.0" y="28.0" class="lbl" text-anchor="middle">Y</text>
<text x="200.0" y="251.0" class="lbl" text-anchor="middle">Y′</text><text x="195.0" y="214.0" class="lbl" text-anchor="end">O</text><circle cx="200" cy="174" r="3" class="dot s1"/>
<text x="209.0" y="166.0" class="num small s1" text-anchor="start">(0, 1)</text><path d="M72.5 48.5 L75.2 54.0 L77.8 59.2 L80.5 64.3 L83.1 69.2 L85.8 73.9 L88.4 78.5 L91.1 82.8 L93.8 87.1 L96.4 91.1 L99.1 95.1 L101.7 98.8 L104.4 102.5 L107.0 106.0 L109.7 109.4 L112.3 112.7 L115.0 115.8 L117.7 118.8 L120.3 121.8 L123.0 124.6 L125.6 127.3 L128.3 129.9 L130.9 132.5 L133.6 134.9 L136.2 137.2 L138.9 139.5 L141.6 141.7 L144.2 143.8 L146.9 145.8 L149.5 147.8 L152.2 149.6 L154.8 151.5 L157.5 153.2 L160.2 154.9 L162.8 156.5 L165.5 158.1 L168.1 159.6 L170.8 161.1 L173.4 162.5 L176.1 163.8 L178.8 165.1 L181.4 166.4 L184.1 167.6 L186.7 168.8 L189.4 169.9 L192.0 171.0 L194.7 172.0 L197.3 173.0 L200.0 174.0" pathLength="1" class="hl thick draw s2"/><path d="M200.0 174.0 L203.4 175.2 L206.8 176.3 L210.2 177.4 L213.6 178.5 L217.0 179.4 L220.4 180.4 L223.8 181.3 L227.2 182.1 L230.6 183.0 L234.0 183.8 L237.4 184.5 L240.8 185.2 L244.2 185.9 L247.6 186.5 L251.0 187.2 L254.4 187.7 L257.8 188.3 L261.2 188.8 L264.6 189.4 L268.0 189.8 L271.4 190.3 L274.8 190.8 L278.2 191.2 L281.6 191.6 L285.0 192.0 L288.4 192.3 L291.8 192.7 L295.2 193.0 L298.6 193.3 L302.0 193.7 L305.4 193.9 L308.8 194.2 L312.2 194.5 L315.6 194.7 L319.0 195.0 L322.4 195.2 L325.8 195.4 L329.2 195.6 L332.6 195.8 L336.0 196.0 L339.4 196.2 L342.8 196.4 L346.2 196.6 L349.6 196.7 L353.0 196.9 L356.4 197.0 L359.8 197.1 L363.2 197.3" pathLength="1" class="hl thick draw s3"/>
<line x1="72.5" y1="48.5" x2="69.1" y2="41.2" class="hl thick arrow s4"/><line x1="363.2" y1="197.3" x2="366.6" y2="197.4" class="hl thick arrow s4"/><circle cx="234" cy="183.8" r="3" class="dot s5"/>
<text x="243.0" y="178.8" class="num small s5" text-anchor="start">(1, a)</text><text x="77.2" y="98.6" class="num tB s2" text-anchor="end">y = a<tspan dy="-6" font-size="12">x</tspan></text><text x="77.2" y="116.6" class="num small tB s2" text-anchor="end">0 &lt; a &lt; 1</text>
<text x="298.6" y="181.0" class="num small tA s4" text-anchor="middle">y → 0</text>
</svg>
:::

::: formula $y=a^x,\ 0<a<1$
ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$। রেখাটি $(0,1)$ বিন্দুগামী এবং সর্বত্র নিম্নগামী।
:::

**দুই ক্ষেত্রের সম্পর্ক:** $\left(\dfrac12\right)^x=2^{-x}$। তাই $2^x$ এ $x=2$ বসালে যা পাও, $\left(\dfrac12\right)^x$ এ $x=-2$ বসালেও তা-ই পাও। একটি রেখা অন্যটির $y$-অক্ষ সাপেক্ষে আয়না-ছবি। সাধারণভাবে $y=a^x$ ও $y=\left(\dfrac1a\right)^x$ এর জন্যও কথাটি সত্য।

::: fig চিত্র: $y=2^x$ ও $y=\left(\frac12\right)^x$ পরস্পরের প্রতিবিম্ব; আয়না হলো $y$-অক্ষ
<svg viewBox="0 0 380 300" width="370" class="anim">
<path d="M54 31.0V259M96 31.0V259M138 31.0V259M180 31.0V259M222 31.0V259M264 31.0V259M306 31.0V259M33.0 259H327.0M33.0 235H327.0M33.0 211H327.0M33.0 187H327.0M33.0 163H327.0M33.0 139H327.0M33.0 115H327.0M33.0 91H327.0M33.0 67H327.0M33.0 43H327.0" class="grid"/><line x1="25.0" y1="235" x2="337.0" y2="235" class="axis arrow2"/><line x1="180" y1="267.0" x2="180" y2="21.0" class="axis arrow2"/>
<text x="342.0" y="240.0" class="lbl" text-anchor="start">X</text><text x="22.0" y="240.0" class="lbl" text-anchor="end">X′</text><text x="180.0" y="15.0" class="lbl" text-anchor="middle">Y</text>
<text x="180.0" y="284.0" class="lbl" text-anchor="middle">Y′</text><text x="175.0" y="249.0" class="lbl" text-anchor="end">O</text><text x="54.0" y="250.0" class="num small" text-anchor="middle">−3</text>
<text x="96.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="138.0" y="250.0" class="num small" text-anchor="middle">−1</text><text x="174.0" y="95.5" class="num small" text-anchor="end">6</text>
<text x="174.0" y="47.5" class="num small" text-anchor="end">8</text><text x="222.0" y="250.0" class="num small" text-anchor="middle">1</text><text x="264.0" y="250.0" class="num small" text-anchor="middle">2</text>
<text x="306.0" y="250.0" class="num small" text-anchor="middle">3</text><path d="M37.2 232.7 L42.8 232.5 L48.5 232.3 L54.1 232.0 L59.8 231.7 L65.4 231.4 L71.1 231.0 L76.7 230.6 L82.3 230.2 L88.0 229.7 L93.6 229.2 L99.3 228.7 L104.9 228.0 L110.6 227.4 L116.2 226.6 L121.9 225.8 L127.5 224.9 L133.1 223.9 L138.8 222.8 L144.4 221.7 L150.1 220.4 L155.7 218.9 L161.4 217.4 L167.0 215.6 L172.6 213.7 L178.3 211.7 L183.9 209.4 L189.6 206.9 L195.2 204.1 L200.9 201.1 L206.5 197.8 L212.2 194.2 L217.8 190.2 L223.4 185.8 L229.1 181.0 L234.7 175.8 L240.4 170.0 L246.0 163.7 L251.7 156.7 L257.3 149.0 L262.9 140.6 L268.6 131.4 L274.2 121.3 L279.9 110.2 L285.5 98.1 L291.2 84.7 L296.8 70.0 L302.5 53.9 L308.1 36.2" pathLength="1" class="sA thick draw s1"/><line x1="37.2" y1="232.7" x2="32.2" y2="232.9" class="sA thick arrow s2"/>
<line x1="308.1" y1="36.2" x2="309.6" y2="31.4" class="sA thick arrow s2"/><path d="M51.9 36.2 L57.5 53.9 L63.2 70.0 L68.8 84.7 L74.5 98.1 L80.1 110.2 L85.8 121.3 L91.4 131.4 L97.1 140.6 L102.7 149.0 L108.3 156.7 L114.0 163.7 L119.6 170.0 L125.3 175.8 L130.9 181.0 L136.6 185.8 L142.2 190.2 L147.8 194.2 L153.5 197.8 L159.1 201.1 L164.8 204.1 L170.4 206.9 L176.1 209.4 L181.7 211.7 L187.3 213.7 L193.0 215.6 L198.6 217.4 L204.3 218.9 L209.9 220.4 L215.6 221.7 L221.2 222.8 L226.9 223.9 L232.5 224.9 L238.1 225.8 L243.8 226.6 L249.4 227.4 L255.1 228.0 L260.7 228.7 L266.4 229.2 L272.0 229.7 L277.6 230.2 L283.3 230.6 L288.9 231.0 L294.6 231.4 L300.2 231.7 L305.9 232.0 L311.5 232.3 L317.2 232.5 L322.8 232.7" pathLength="1" class="hl thick draw s3"/><line x1="51.9" y1="36.2" x2="50.4" y2="31.4" class="hl thick arrow s4"/>
<line x1="322.8" y1="232.7" x2="327.8" y2="232.9" class="hl thick arrow s4"/><line x1="138" y1="187" x2="222" y2="187" class="dash thin s5"/><circle cx="222" cy="187" r="3" class="dot s5"/>
<text x="231.0" y="193.0" class="num small s5" text-anchor="start">(1, 2)</text><circle cx="138" cy="187" r="3" class="dot s5"/><text x="129.0" y="193.0" class="num small s5" text-anchor="end">(−1, 2)</text>
<line x1="96" y1="139" x2="264" y2="139" class="dash thin s6"/><circle cx="264" cy="139" r="3" class="dot s6"/><text x="273.0" y="145.0" class="num small s6" text-anchor="start">(2, 4)</text>
<circle cx="96" cy="139" r="3" class="dot s6"/><text x="87.0" y="145.0" class="num small s6" text-anchor="end">(−2, 4)</text><text x="298.6" y="100.6" class="num tA s1" text-anchor="start">y = 2<tspan dy="-6" font-size="12">x</tspan></text>
<text x="61.4" y="100.6" class="num tB s3" text-anchor="end">y = (½)<tspan dy="-6" font-size="12">x</tspan></text>
</svg>
:::

::: tip
$a^x$ দেখে আগে ভিত্তি দেখো: ভিত্তি $1$ এর বেশি হলে রেখা **ওঠে**, $1$ এর কম হলে **নামে**। $e^{-x}$ এর মতো ঋণাত্মক ঘাত থাকলে আগে $\left(\dfrac1e\right)^x$ লিখে নাও; $\dfrac1e<1$, তাই নামবে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২১৭)
নিচের ফাংশনগুলোর লেখচিত্র আঁকো এবং ডোমেন ও রেঞ্জ নির্ণয় করো।

(ক) $f(x)=2^x$  (খ) $f(x)=\left(\dfrac12\right)^x$  (গ) $f(x)=e^x,\ 2<e<3$  (ঘ) $f(x)=e^{-x},\ 2<e<3$  (ঙ) $f(x)=3^x$

::: sol
প্রতিটি ক্ষেত্রে $y=f(x)$ ধরে কয়েকটি বিন্দুর ছক বানাই। লেখচিত্রে উভয় অক্ষে প্রতি ঘর $=1$ একক।

**(ক) ও (খ)**

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $2^x$ | $\frac18$ | $\frac14$ | $\frac12$ | $1$ | $2$ | $4$ | $8$ |
| $\left(\frac12\right)^x$ | $8$ | $4$ | $2$ | $1$ | $\frac12$ | $\frac14$ | $\frac18$ |

::: fig চিত্র: (ক) $y=2^x$ এবং (খ) $y=\left(\frac12\right)^x$
<svg viewBox="0 0 590 306" width="560" class="anim">
<path d="M48 28.2V257M82 28.2V257M116 28.2V257M150 28.2V257M184 28.2V257M218 28.2V257M252 28.2V257M34.4 257H265.6M34.4 235H265.6M34.4 213H265.6M34.4 191H265.6M34.4 169H265.6M34.4 147H265.6M34.4 125H265.6M34.4 103H265.6M34.4 81H265.6M34.4 59H265.6M34.4 37H265.6" class="grid"/><line x1="26.4" y1="235" x2="275.6" y2="235" class="axis arrow2"/><line x1="150" y1="265.0" x2="150" y2="18.2" class="axis arrow2"/>
<text x="280.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="23.4" y="240.0" class="lbl" text-anchor="end">X′</text><text x="150.0" y="12.2" class="lbl" text-anchor="middle">Y</text>
<text x="150.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="145.0" y="249.0" class="lbl" text-anchor="end">O</text><text x="48.0" y="250.0" class="num small" text-anchor="middle">−3</text>
<text x="82.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="116.0" y="250.0" class="num small" text-anchor="middle">−1</text><text x="184.0" y="250.0" class="num small" text-anchor="middle">1</text>
<text x="218.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="252.0" y="250.0" class="num small" text-anchor="middle">3</text><text x="144.0" y="195.5" class="num small" text-anchor="end">2</text>
<text x="144.0" y="151.5" class="num small" text-anchor="end">4</text><text x="144.0" y="107.5" class="num small" text-anchor="end">6</text><text x="144.0" y="63.5" class="num small" text-anchor="end">8</text>
<circle cx="82" cy="229.5" r="3" class="dot s1"/><circle cx="116" cy="224.0" r="3" class="dot s2"/><circle cx="150" cy="213" r="3" class="dot s3"/>
<text x="157.0" y="226.0" class="num small s3" text-anchor="start">(0, 1)</text><circle cx="184" cy="191" r="3" class="dot s4"/><text x="191.0" y="199.0" class="num small s4" text-anchor="start">(1, 2)</text>
<circle cx="218" cy="147" r="3" class="dot s5"/><text x="225.0" y="155.0" class="num small s5" text-anchor="start">(2, 4)</text><circle cx="252" cy="59" r="3" class="dot s6"/>
<text x="259.0" y="67.0" class="num small s6" text-anchor="start">(3, 8)</text><path d="M41.2 232.6 L45.7 232.4 L50.2 232.1 L54.7 231.8 L59.2 231.5 L63.7 231.2 L68.2 230.8 L72.7 230.5 L77.2 230.0 L81.7 229.5 L86.2 229.0 L90.7 228.4 L95.2 227.8 L99.7 227.1 L104.2 226.4 L108.7 225.5 L113.2 224.6 L117.7 223.6 L122.2 222.5 L126.7 221.3 L131.2 220.0 L135.7 218.6 L140.2 217.0 L144.7 215.3 L149.1 213.4 L153.6 211.3 L158.1 209.0 L162.6 206.5 L167.1 203.8 L171.6 200.8 L176.1 197.5 L180.6 193.9 L185.1 190.0 L189.6 185.6 L194.1 180.9 L198.6 175.7 L203.1 170.0 L207.6 163.8 L212.1 156.9 L216.6 149.4 L221.1 141.2 L225.6 132.2 L230.1 122.4 L234.6 111.5 L239.1 99.7 L243.6 86.7 L248.1 72.4 L252.6 56.8 L257.1 39.7" pathLength="1" class="hl thick draw s7"/><line x1="41.2" y1="232.6" x2="36.2" y2="232.8" class="hl thick arrow s8"/>
<line x1="257.1" y1="39.7" x2="258.4" y2="34.9" class="hl thick arrow s8"/><text x="50.0" y="30.0" class="num tB s7" text-anchor="middle">y = 2<tspan dy="-6" font-size="12">x</tspan></text><text x="150.0" y="296.0" class="bn" text-anchor="middle">চিত্র (ক)</text>
<path d="M343 28.2V257M377 28.2V257M411 28.2V257M445 28.2V257M479 28.2V257M513 28.2V257M547 28.2V257M329.4 257H560.6M329.4 235H560.6M329.4 213H560.6M329.4 191H560.6M329.4 169H560.6M329.4 147H560.6M329.4 125H560.6M329.4 103H560.6M329.4 81H560.6M329.4 59H560.6M329.4 37H560.6" class="grid"/><line x1="321.4" y1="235" x2="570.6" y2="235" class="axis arrow2"/><line x1="445" y1="265.0" x2="445" y2="18.2" class="axis arrow2"/>
<text x="575.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="318.4" y="240.0" class="lbl" text-anchor="end">X′</text><text x="445.0" y="12.2" class="lbl" text-anchor="middle">Y</text>
<text x="445.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="440.0" y="249.0" class="lbl" text-anchor="end">O</text><text x="343.0" y="250.0" class="num small" text-anchor="middle">−3</text>
<text x="377.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="411.0" y="250.0" class="num small" text-anchor="middle">−1</text><text x="479.0" y="250.0" class="num small" text-anchor="middle">1</text>
<text x="513.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="547.0" y="250.0" class="num small" text-anchor="middle">3</text><text x="439.0" y="195.5" class="num small" text-anchor="end">2</text>
<text x="439.0" y="151.5" class="num small" text-anchor="end">4</text><text x="439.0" y="107.5" class="num small" text-anchor="end">6</text><text x="439.0" y="63.5" class="num small" text-anchor="end">8</text>
<circle cx="343" cy="59" r="3" class="dot s1"/><text x="336.0" y="67.0" class="num small s1" text-anchor="end">(−3, 8)</text><circle cx="377" cy="147" r="3" class="dot s2"/>
<text x="370.0" y="155.0" class="num small s2" text-anchor="end">(−2, 4)</text><circle cx="411" cy="191" r="3" class="dot s3"/><text x="404.0" y="199.0" class="num small s3" text-anchor="end">(−1, 2)</text>
<circle cx="445" cy="213" r="3" class="dot s4"/><text x="438.0" y="226.0" class="num small s4" text-anchor="end">(0, 1)</text><circle cx="479" cy="224.0" r="3" class="dot s5"/>
<circle cx="513" cy="229.5" r="3" class="dot s6"/><path d="M337.9 39.7 L342.4 56.8 L346.9 72.4 L351.4 86.7 L355.9 99.7 L360.4 111.5 L364.9 122.4 L369.4 132.2 L373.9 141.2 L378.4 149.4 L382.9 156.9 L387.4 163.8 L391.9 170.0 L396.4 175.7 L400.9 180.9 L405.4 185.6 L409.9 190.0 L414.4 193.9 L418.9 197.5 L423.4 200.8 L427.9 203.8 L432.4 206.5 L436.9 209.0 L441.4 211.3 L445.8 213.4 L450.3 215.3 L454.8 217.0 L459.3 218.6 L463.8 220.0 L468.3 221.3 L472.8 222.5 L477.3 223.6 L481.8 224.6 L486.3 225.5 L490.8 226.4 L495.3 227.1 L499.8 227.8 L504.3 228.4 L508.8 229.0 L513.3 229.5 L517.8 230.0 L522.3 230.5 L526.8 230.8 L531.3 231.2 L535.8 231.5 L540.3 231.8 L544.8 232.1 L549.3 232.4 L553.8 232.6" pathLength="1" class="hl thick draw s7"/><line x1="337.9" y1="39.7" x2="336.6" y2="34.9" class="hl thick arrow s8"/>
<line x1="553.8" y1="232.6" x2="558.8" y2="232.8" class="hl thick arrow s8"/><text x="545.0" y="30.0" class="num tB s7" text-anchor="middle">y = (½)<tspan dy="-6" font-size="12">x</tspan></text><text x="445.0" y="296.0" class="bn" text-anchor="middle">চিত্র (খ)</text>
</svg>
:::

(ক) ভিত্তি $2>1$, রেখাটি ঊর্ধ্বগামী। $x$ এর সকল বাস্তব মানের জন্য $2^x$ সংজ্ঞায়িত ও ধনাত্মক; $x\to-\infty$ হলে $y\to0$ এবং $x\to\infty$ হলে $y\to\infty$।

**উত্তর:** ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$।

(খ) ভিত্তি $\dfrac12<1$, রেখাটি নিম্নগামী। $x\to\infty$ হলে $y\to0$ এবং $x\to-\infty$ হলে $y\to\infty$।

**উত্তর:** ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$।

**(গ) ও (ঘ)** এখানে $e\approx2.718$। দুই দশমিক স্থান পর্যন্ত আসন্ন মান:

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $e^x$ | $0.14$ | $0.37$ | $1$ | $2.72$ | $7.39$ |
| $e^{-x}$ | $7.39$ | $2.72$ | $1$ | $0.37$ | $0.14$ |

::: fig চিত্র: (গ) $y=e^x$ এবং (ঘ) $y=e^{-x}$
<svg viewBox="0 0 590 306" width="560" class="anim">
<path d="M48 28.2V257M82 28.2V257M116 28.2V257M150 28.2V257M184 28.2V257M218 28.2V257M252 28.2V257M34.4 257H265.6M34.4 235H265.6M34.4 213H265.6M34.4 191H265.6M34.4 169H265.6M34.4 147H265.6M34.4 125H265.6M34.4 103H265.6M34.4 81H265.6M34.4 59H265.6M34.4 37H265.6" class="grid"/><line x1="26.4" y1="235" x2="275.6" y2="235" class="axis arrow2"/><line x1="150" y1="265.0" x2="150" y2="18.2" class="axis arrow2"/>
<text x="280.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="23.4" y="240.0" class="lbl" text-anchor="end">X′</text><text x="150.0" y="12.2" class="lbl" text-anchor="middle">Y</text>
<text x="150.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="145.0" y="249.0" class="lbl" text-anchor="end">O</text><text x="48.0" y="250.0" class="num small" text-anchor="middle">−3</text>
<text x="82.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="116.0" y="250.0" class="num small" text-anchor="middle">−1</text><text x="184.0" y="250.0" class="num small" text-anchor="middle">1</text>
<text x="218.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="252.0" y="250.0" class="num small" text-anchor="middle">3</text><text x="144.0" y="195.5" class="num small" text-anchor="end">2</text>
<text x="144.0" y="151.5" class="num small" text-anchor="end">4</text><text x="144.0" y="107.5" class="num small" text-anchor="end">6</text><text x="144.0" y="63.5" class="num small" text-anchor="end">8</text>
<circle cx="82" cy="232.0" r="3" class="dot s1"/><circle cx="116" cy="226.9" r="3" class="dot s2"/><circle cx="150" cy="213" r="3" class="dot s3"/>
<text x="157.0" y="226.0" class="num small s3" text-anchor="start">(0, 1)</text><circle cx="184" cy="175.2" r="3" class="dot s4"/><text x="191.0" y="183.2" class="num small s4" text-anchor="start">(1, 2.72)</text>
<circle cx="218" cy="72.4" r="3" class="dot s5"/><text x="225.0" y="80.4" class="num small s5" text-anchor="start">(2, 7.39)</text><path d="M41.2 234.1 L45.0 234.0 L48.8 233.9 L52.6 233.7 L56.4 233.6 L60.1 233.4 L63.9 233.2 L67.7 233.0 L71.5 232.8 L75.3 232.6 L79.1 232.3 L82.9 231.9 L86.7 231.6 L90.5 231.2 L94.3 230.7 L98.0 230.2 L101.8 229.7 L105.6 229.0 L109.4 228.3 L113.2 227.5 L117.0 226.7 L120.8 225.7 L124.6 224.6 L128.4 223.4 L132.1 222.0 L135.9 220.5 L139.7 218.7 L143.5 216.8 L147.3 214.7 L151.1 212.3 L154.9 209.6 L158.7 206.6 L162.5 203.3 L166.3 199.5 L170.0 195.3 L173.8 190.7 L177.6 185.4 L181.4 179.6 L185.2 173.0 L189.0 165.7 L192.8 157.6 L196.6 148.4 L200.4 138.2 L204.2 126.8 L207.9 114.1 L211.7 99.8 L215.5 83.9 L219.3 66.1 L223.1 46.1" pathLength="1" class="hl thick draw s6"/>
<line x1="41.2" y1="234.1" x2="36.2" y2="234.2" class="hl thick arrow s7"/><line x1="223.1" y1="46.1" x2="224.0" y2="41.2" class="hl thick arrow s7"/><text x="50.0" y="30.0" class="num tB s6" text-anchor="middle">y = e<tspan dy="-6" font-size="12">x</tspan></text>
<text x="150.0" y="296.0" class="bn" text-anchor="middle">চিত্র (গ)</text><path d="M343 28.2V257M377 28.2V257M411 28.2V257M445 28.2V257M479 28.2V257M513 28.2V257M547 28.2V257M329.4 257H560.6M329.4 235H560.6M329.4 213H560.6M329.4 191H560.6M329.4 169H560.6M329.4 147H560.6M329.4 125H560.6M329.4 103H560.6M329.4 81H560.6M329.4 59H560.6M329.4 37H560.6" class="grid"/><line x1="321.4" y1="235" x2="570.6" y2="235" class="axis arrow2"/>
<line x1="445" y1="265.0" x2="445" y2="18.2" class="axis arrow2"/><text x="575.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="318.4" y="240.0" class="lbl" text-anchor="end">X′</text>
<text x="445.0" y="12.2" class="lbl" text-anchor="middle">Y</text><text x="445.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="440.0" y="249.0" class="lbl" text-anchor="end">O</text>
<text x="343.0" y="250.0" class="num small" text-anchor="middle">−3</text><text x="377.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="411.0" y="250.0" class="num small" text-anchor="middle">−1</text>
<text x="479.0" y="250.0" class="num small" text-anchor="middle">1</text><text x="513.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="547.0" y="250.0" class="num small" text-anchor="middle">3</text>
<text x="439.0" y="195.5" class="num small" text-anchor="end">2</text><text x="439.0" y="151.5" class="num small" text-anchor="end">4</text><text x="439.0" y="107.5" class="num small" text-anchor="end">6</text>
<text x="439.0" y="63.5" class="num small" text-anchor="end">8</text><circle cx="377" cy="72.4" r="3" class="dot s1"/><text x="370.0" y="80.4" class="num small s1" text-anchor="end">(−2, 7.39)</text>
<circle cx="411" cy="175.2" r="3" class="dot s2"/><text x="404.0" y="183.2" class="num small s2" text-anchor="end">(−1, 2.72)</text><circle cx="445" cy="213" r="3" class="dot s3"/>
<text x="438.0" y="226.0" class="num small s3" text-anchor="end">(0, 1)</text><circle cx="479" cy="226.9" r="3" class="dot s4"/><circle cx="513" cy="232.0" r="3" class="dot s5"/>
<path d="M371.9 46.1 L375.7 66.1 L379.5 83.9 L383.3 99.8 L387.1 114.1 L390.8 126.8 L394.6 138.2 L398.4 148.4 L402.2 157.6 L406.0 165.7 L409.8 173.0 L413.6 179.6 L417.4 185.4 L421.2 190.7 L425.0 195.3 L428.7 199.5 L432.5 203.3 L436.3 206.6 L440.1 209.6 L443.9 212.3 L447.7 214.7 L451.5 216.8 L455.3 218.7 L459.1 220.5 L462.8 222.0 L466.6 223.4 L470.4 224.6 L474.2 225.7 L478.0 226.7 L481.8 227.5 L485.6 228.3 L489.4 229.0 L493.2 229.7 L497.0 230.2 L500.7 230.7 L504.5 231.2 L508.3 231.6 L512.1 231.9 L515.9 232.3 L519.7 232.6 L523.5 232.8 L527.3 233.0 L531.1 233.2 L534.9 233.4 L538.6 233.6 L542.4 233.7 L546.2 233.9 L550.0 234.0 L553.8 234.1" pathLength="1" class="hl thick draw s6"/><line x1="371.9" y1="46.1" x2="371.0" y2="41.2" class="hl thick arrow s7"/><line x1="553.8" y1="234.1" x2="558.8" y2="234.2" class="hl thick arrow s7"/>
<text x="545.0" y="30.0" class="num tB s6" text-anchor="middle">y = e<tspan dy="-6" font-size="12">−x</tspan></text><text x="445.0" y="296.0" class="bn" text-anchor="middle">চিত্র (ঘ)</text>
</svg>
:::

(গ) ভিত্তি $e>1$, তাই রেখাটি ঊর্ধ্বগামী এবং সর্বদা $x$-অক্ষের উপরে।

**উত্তর:** ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$।

(ঘ) $e^{-x}=\left(\dfrac1e\right)^x$ এবং $0<\dfrac1e<1$, তাই রেখাটি নিম্নগামী। $x\to\infty$ হলে $y\to0$ এবং $x\to-\infty$ হলে $y\to\infty$।

**উত্তর:** ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$।

**(ঙ)**

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $3^x$ | $\frac19$ | $\frac13$ | $1$ | $3$ | $9$ |

::: fig চিত্র: (ঙ) $y=3^x$; ডানে $2^x$, $e^x$ ও $3^x$ একসাথে
<svg viewBox="0 0 590 306" width="560" class="anim">
<path d="M48 28.2V257M82 28.2V257M116 28.2V257M150 28.2V257M184 28.2V257M218 28.2V257M252 28.2V257M34.4 257H265.6M34.4 235H265.6M34.4 213H265.6M34.4 191H265.6M34.4 169H265.6M34.4 147H265.6M34.4 125H265.6M34.4 103H265.6M34.4 81H265.6M34.4 59H265.6M34.4 37H265.6" class="grid"/><line x1="26.4" y1="235" x2="275.6" y2="235" class="axis arrow2"/><line x1="150" y1="265.0" x2="150" y2="18.2" class="axis arrow2"/>
<text x="280.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="23.4" y="240.0" class="lbl" text-anchor="end">X′</text><text x="150.0" y="12.2" class="lbl" text-anchor="middle">Y</text>
<text x="150.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="145.0" y="249.0" class="lbl" text-anchor="end">O</text><text x="48.0" y="250.0" class="num small" text-anchor="middle">−3</text>
<text x="82.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="116.0" y="250.0" class="num small" text-anchor="middle">−1</text><text x="184.0" y="250.0" class="num small" text-anchor="middle">1</text>
<text x="218.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="252.0" y="250.0" class="num small" text-anchor="middle">3</text><text x="144.0" y="195.5" class="num small" text-anchor="end">2</text>
<text x="144.0" y="151.5" class="num small" text-anchor="end">4</text><text x="144.0" y="107.5" class="num small" text-anchor="end">6</text><text x="144.0" y="63.5" class="num small" text-anchor="end">8</text>
<circle cx="82" cy="232.6" r="3" class="dot s1"/><circle cx="116" cy="227.7" r="3" class="dot s2"/><circle cx="150" cy="213" r="3" class="dot s3"/>
<text x="157.0" y="226.0" class="num small s3" text-anchor="start">(0, 1)</text><circle cx="184" cy="169" r="3" class="dot s4"/><text x="191.0" y="177.0" class="num small s4" text-anchor="start">(1, 3)</text>
<circle cx="218" cy="37" r="3" class="dot s5"/><text x="225.0" y="45.0" class="num small s5" text-anchor="start">(2, 9)</text><path d="M41.2 234.3 L44.9 234.3 L48.6 234.2 L52.3 234.1 L56.0 233.9 L59.7 233.8 L63.4 233.7 L67.1 233.5 L70.8 233.3 L74.5 233.1 L78.2 232.8 L81.9 232.6 L85.6 232.3 L89.3 231.9 L93.0 231.5 L96.7 231.1 L100.4 230.6 L104.1 230.0 L107.8 229.4 L111.5 228.7 L115.2 227.9 L118.8 227.0 L122.5 225.9 L126.2 224.8 L129.9 223.5 L133.6 222.0 L137.3 220.4 L141.0 218.5 L144.7 216.4 L148.4 214.1 L152.1 211.4 L155.8 208.4 L159.5 205.1 L163.2 201.3 L166.9 197.0 L170.6 192.2 L174.3 186.7 L178.0 180.6 L181.7 173.7 L185.4 165.9 L189.1 157.2 L192.8 147.3 L196.5 136.2 L200.2 123.6 L203.9 109.5 L207.6 93.6 L211.3 75.6 L215.0 55.4 L218.7 32.6" pathLength="1" class="hl thick draw s6"/>
<line x1="41.2" y1="234.3" x2="36.2" y2="234.3" class="hl thick arrow s7"/><line x1="218.7" y1="32.6" x2="219.5" y2="27.7" class="hl thick arrow s7"/><text x="50.0" y="30.0" class="num tB s6" text-anchor="middle">y = 3<tspan dy="-6" font-size="12">x</tspan></text>
<text x="150.0" y="296.0" class="bn" text-anchor="middle">চিত্র (ঙ)</text><path d="M343 28.2V257M377 28.2V257M411 28.2V257M445 28.2V257M479 28.2V257M513 28.2V257M547 28.2V257M329.4 257H560.6M329.4 235H560.6M329.4 213H560.6M329.4 191H560.6M329.4 169H560.6M329.4 147H560.6M329.4 125H560.6M329.4 103H560.6M329.4 81H560.6M329.4 59H560.6M329.4 37H560.6" class="grid"/><line x1="321.4" y1="235" x2="570.6" y2="235" class="axis arrow2"/>
<line x1="445" y1="265.0" x2="445" y2="18.2" class="axis arrow2"/><text x="575.6" y="240.0" class="lbl" text-anchor="start">X</text><text x="318.4" y="240.0" class="lbl" text-anchor="end">X′</text>
<text x="445.0" y="12.2" class="lbl" text-anchor="middle">Y</text><text x="445.0" y="282.0" class="lbl" text-anchor="middle">Y′</text><text x="440.0" y="249.0" class="lbl" text-anchor="end">O</text>
<text x="343.0" y="250.0" class="num small" text-anchor="middle">−3</text><text x="377.0" y="250.0" class="num small" text-anchor="middle">−2</text><text x="411.0" y="250.0" class="num small" text-anchor="middle">−1</text>
<text x="479.0" y="250.0" class="num small" text-anchor="middle">1</text><text x="513.0" y="250.0" class="num small" text-anchor="middle">2</text><text x="547.0" y="250.0" class="num small" text-anchor="middle">3</text>
<text x="439.0" y="195.5" class="num small" text-anchor="end">2</text><text x="439.0" y="151.5" class="num small" text-anchor="end">4</text><text x="439.0" y="107.5" class="num small" text-anchor="end">6</text>
<text x="439.0" y="63.5" class="num small" text-anchor="end">8</text><path d="M336.2 232.6 L340.7 232.4 L345.2 232.1 L349.7 231.8 L354.2 231.5 L358.7 231.2 L363.2 230.8 L367.7 230.5 L372.2 230.0 L376.7 229.5 L381.2 229.0 L385.7 228.4 L390.2 227.8 L394.7 227.1 L399.2 226.4 L403.7 225.5 L408.2 224.6 L412.7 223.6 L417.2 222.5 L421.7 221.3 L426.2 220.0 L430.7 218.6 L435.2 217.0 L439.7 215.3 L444.1 213.4 L448.6 211.3 L453.1 209.0 L457.6 206.5 L462.1 203.8 L466.6 200.8 L471.1 197.5 L475.6 193.9 L480.1 190.0 L484.6 185.6 L489.1 180.9 L493.6 175.7 L498.1 170.0 L502.6 163.8 L507.1 156.9 L511.6 149.4 L516.1 141.2 L520.6 132.2 L525.1 122.4 L529.6 111.5 L534.1 99.7 L538.6 86.7 L543.1 72.4 L547.6 56.8 L552.1 39.7" pathLength="1" class="sA thick draw s8"/><line x1="336.2" y1="232.6" x2="331.2" y2="232.8" class="sA thick arrow s9"/>
<line x1="552.1" y1="39.7" x2="553.4" y2="34.9" class="sA thick arrow s9"/><path d="M336.2 234.1 L340.0 234.0 L343.8 233.9 L347.7 233.7 L351.5 233.6 L355.3 233.4 L359.1 233.2 L362.9 233.0 L366.7 232.8 L370.6 232.5 L374.4 232.2 L378.2 231.9 L382.0 231.5 L385.8 231.1 L389.7 230.7 L393.5 230.2 L397.3 229.6 L401.1 229.0 L404.9 228.2 L408.7 227.4 L412.6 226.5 L416.4 225.5 L420.2 224.4 L424.0 223.1 L427.8 221.7 L431.6 220.1 L435.5 218.4 L439.3 216.4 L443.1 214.2 L446.9 211.7 L450.7 209.0 L454.6 205.9 L458.4 202.4 L462.2 198.5 L466.0 194.2 L469.8 189.3 L473.6 183.9 L477.5 177.8 L481.3 171.0 L485.1 163.4 L488.9 154.9 L492.7 145.4 L496.6 134.8 L500.4 122.9 L504.2 109.6 L508.0 94.6 L511.8 78.0 L515.6 59.3 L519.5 38.4" pathLength="1" class="hl thick draw s9"/><line x1="336.2" y1="234.1" x2="331.2" y2="234.2" class="hl thick arrow s10"/>
<line x1="519.5" y1="38.4" x2="520.4" y2="33.5" class="hl thick arrow s10"/><path d="M336.2 234.3 L339.9 234.3 L343.6 234.2 L347.2 234.1 L350.9 233.9 L354.6 233.8 L358.3 233.7 L361.9 233.5 L365.6 233.3 L369.3 233.1 L373.0 232.9 L376.6 232.6 L380.3 232.3 L384.0 231.9 L387.7 231.5 L391.3 231.1 L395.0 230.6 L398.7 230.1 L402.4 229.5 L406.0 228.8 L409.7 228.0 L413.4 227.1 L417.1 226.1 L420.8 224.9 L424.4 223.7 L428.1 222.3 L431.8 220.6 L435.5 218.8 L439.1 216.8 L442.8 214.5 L446.5 211.9 L450.2 209.0 L453.8 205.7 L457.5 202.0 L461.2 197.9 L464.9 193.2 L468.5 187.9 L472.2 182.0 L475.9 175.3 L479.6 167.8 L483.2 159.3 L486.9 149.7 L490.6 139.0 L494.3 126.9 L498.0 113.2 L501.6 97.9 L505.3 80.6 L509.0 61.1 L512.7 39.2" pathLength="1" class="sC thick draw s10"/><line x1="336.2" y1="234.3" x2="331.2" y2="234.3" class="sC thick arrow s11"/>
<line x1="512.7" y1="39.2" x2="513.5" y2="34.3" class="sC thick arrow s11"/><circle cx="445" cy="213" r="3" class="dot s8"/><text x="437.0" y="207.0" class="num small s8" text-anchor="end">(0, 1)</text>
<text x="548.4" y="98.6" class="num tA s8" text-anchor="start">2<tspan dy="-6" font-size="12">x</tspan></text><text x="525.8" y="56.8" class="num tB s9">e<tspan dy="-6" font-size="12">x</tspan></text><text x="494.2" y="56.8" class="num tC s10" text-anchor="end">3<tspan dy="-6" font-size="12">x</tspan></text>
<text x="445.0" y="296.0" class="bn" text-anchor="middle">তিনটি একসাথে</text>
</svg>
:::

ভিত্তি $3>1$, তাই রেখাটি ঊর্ধ্বগামী এবং সর্বদা $x$-অক্ষের উপরে।

**উত্তর:** ডোমেন $D_f=(-\infty,\infty)$, রেঞ্জ $R_f=(0,\infty)$।
:::
:::

শেষ চিত্রের ডান অংশে লক্ষ করো: ভিত্তি যত বড়, $y$-অক্ষের ডানে রেখা তত খাড়া ওঠে, কিন্তু বাঁ পাশে তত দ্রুত $x$-অক্ষের কাছে নামে। $2<e<3$ বলেই $e^x$ এর রেখাটি $2^x$ ও $3^x$ এর মাঝখানে।
