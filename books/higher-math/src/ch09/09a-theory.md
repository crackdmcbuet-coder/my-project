## ৯.৬ লগারিদমীয় ফাংশন ও বিপরীত ফাংশন

সূচকীয় ফাংশন বলে দেয়, *সূচক জানা থাকলে মান কত*। এবার প্রশ্নটা উল্টে দাও: *মান জানা থাকলে সূচক কত?* এই উল্টো প্রশ্নের উত্তর দেয় লগারিদমীয় ফাংশন।

::: concept একই গল্প, দুই দিক থেকে
একটি জীবাণু প্রতি ঘণ্টায় সংখ্যায় দ্বিগুণ হয়, শুরুতে ছিল $1$টি।

- **সামনের প্রশ্ন:** $3$ ঘণ্টা পর কয়টি? উত্তর $2^3=8$টি। এখানে সময় দিয়ে সংখ্যা পেলে।
- **উল্টো প্রশ্ন:** কত ঘণ্টা পর $8$টি হবে? উত্তর $\log_2 8=3$ ঘণ্টা। এখানে সংখ্যা দিয়ে সময় পেলে।

প্রথমটি $y=2^x$ এর কাজ, দ্বিতীয়টি তার বিপরীত ফাংশনের কাজ।
:::

::: fig চিত্র: $y=2^x$ বাঁ থেকে ডানে নেয়, $x=\log_2 y$ ঠিক সেই পথেই ফিরিয়ে আনে
<svg viewBox="0 0 480 240" width="430" class="anim">
<ellipse cx="110" cy="130" rx="52" ry="100" class="fillA sA"/>
<ellipse cx="370" cy="130" rx="52" ry="100" class="fillB sB"/>
<text x="110" y="20" class="bn small tA b" text-anchor="middle">সূচক (সব বাস্তব সংখ্যা)</text>
<text x="370" y="20" class="bn small tB b" text-anchor="middle">মান (ধনাত্মক সংখ্যা)</text>
<text x="104" y="65" class="num" text-anchor="middle">−1</text><text x="376" y="65" class="num" text-anchor="middle">1/2</text>
<line x1="124" y1="56" x2="352" y2="56" class="sA arrow s1"/>
<line x1="352" y1="66" x2="124" y2="66" class="sB arrow s3"/>
<text x="104" y="101" class="num" text-anchor="middle">0</text><text x="376" y="101" class="num" text-anchor="middle">1</text>
<line x1="124" y1="92" x2="352" y2="92" class="sA arrow s1"/>
<line x1="352" y1="102" x2="124" y2="102" class="sB arrow s3"/>
<text x="104" y="137" class="num" text-anchor="middle">1</text><text x="376" y="137" class="num" text-anchor="middle">2</text>
<line x1="124" y1="128" x2="352" y2="128" class="sA arrow s1"/>
<line x1="352" y1="138" x2="124" y2="138" class="sB arrow s3"/>
<text x="104" y="173" class="num" text-anchor="middle">2</text><text x="376" y="173" class="num" text-anchor="middle">4</text>
<line x1="124" y1="164" x2="352" y2="164" class="sA arrow s1"/>
<line x1="352" y1="174" x2="124" y2="174" class="sB arrow s3"/>
<text x="104" y="209" class="num" text-anchor="middle">3</text><text x="376" y="209" class="num" text-anchor="middle">8</text>
<line x1="124" y1="200" x2="352" y2="200" class="sA arrow s1"/>
<line x1="352" y1="210" x2="124" y2="210" class="sB arrow s3"/>
<text x="240" y="44" class="num tA s1" text-anchor="middle">y = 2<tspan dy="-6" font-size="11">x</tspan></text>
<text x="240" y="228" class="num tB s3" text-anchor="middle">x = log<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> y</tspan></text>
</svg>
:::

### সূচকীয় ফাংশনের বিপরীত ফাংশন আছে কেন

কোনো ফাংশনকে উল্টাতে হলে তাকে **এক-এক** ও **সার্বিক** হতে হয়। $f(x)=a^x$ (যেখানে $a>0$, $a\neq1$) দুটি শর্তই মানে, যদি কোডোমেন হিসেবে তার রেঞ্জ $(0,\infty)$ ধরা হয়।

- **এক-এক:** ধরো $a^{x_1}=a^{x_2}$। তাহলে $a^{x_1-x_2}=1$। যেহেতু $a>0$ ও $a\neq1$, তাই $x_1-x_2=0$, অর্থাৎ $x_1=x_2$। দুটি আলাদা সূচক কখনো একই মান দেয় না।
- **সার্বিক:** রেঞ্জ $(0,\infty)$, তাই যেকোনো ধনাত্মক $y$ নিলেই এমন একটি $x$ আছে যেন $a^x=y$।

সুতরাং প্রতিটি ধনাত্মক $y$ এর জন্য ঠিক একটি $x$ পাওয়া যায়। ওই $x$-ই হলো **$y$ এর $a$ ভিত্তিক লগারিদম**।

::: formula সূচকীয় ফাংশনের বিপরীত ফাংশন
$f(x)=y=a^x$ হলে
$$f^{-1}(y)=x=\log_a y \qquad (a>0,\ a\neq1,\ y>0)$$
অর্থাৎ $y=a^x$ এবং $x=\log_a y$ একই সম্পর্কের দুটি রূপ।
:::

একটি ফাংশন আর তার বিপরীত ফাংশন পরপর চালালে শুরুর সংখ্যাটিই ফিরে আসে। তাই

$$\log_a\left(a^x\right)=x\ \ (x\in R) \qquad\text{এবং}\qquad a^{\log_a x}=x\ \ (x>0)$$

যেমন, $\log_2\left(2^5\right)=5$ এবং $2^{\log_2 7}=7$।

### লগারিদমীয় ফাংশনের সংজ্ঞা

ইনপুটকে $x$ আর আউটপুটকে $y$ লেখাই নিয়ম। তাই $f^{-1}(y)=\log_a y$ এর চলকের নাম বদলে $\log_a x$ লেখা হয়।

::: formula সংজ্ঞা: লগারিদমীয় ফাংশন
$$f(x)=\log_a x,\qquad a>0,\ a\neq1,\ x>0$$
:::

শর্ত তিনটি ঠিক লগারিদমের সংজ্ঞার শর্ত; কেন দরকার, তা ৯.৪ এ দেখেছ। ফাংশনের ভাষায় $x>0$ শর্তটিই $\log_a x$ এর **ডোমেন** ঠিক করে দেয়।

::: cards পরিচিত তিনটি লগারিদমীয় ফাংশন
- **$f(x)=\log_3 x$**
  ভিত্তি $3$। প্রশ্নটি হলো: $3$ এর কোন ঘাত $x$?
- **$f(x)=\log_e x$**
  ভিত্তি $e\approx2.718$। এর আরেক নাম স্বাভাবিক লগারিদম, সংক্ষেপে $\ln x$।
- **$f(x)=\log_{10}x$**
  ভিত্তি $10$। এর আরেক নাম সাধারণ লগারিদম।
:::

::: example অতিরিক্ত উদাহরণ: লগারিদমীয় ফাংশনের মান
$f(x)=\log_3 x$ হলে $f(27)$, $f(1)$, $f(\sqrt3)$ ও $f\left(\dfrac19\right)$ নির্ণয় করো। $f(0)$ ও $f(-3)$ কি আছে?

::: sol
প্রতিবার নিজেকে জিজ্ঞেস করো: $3$ এর কোন ঘাত এই সংখ্যাটি?

$$\begin{aligned}
f(27)&=\log_3 3^3=3 \\
f(1)&=\log_3 3^0=0 \\
f(\sqrt3)&=\log_3 3^{\frac12}=\frac12 \\
f\left(\tfrac19\right)&=\log_3 3^{-2}=-2
\end{aligned}$$

$3^y$ কখনো $0$ বা ঋণাত্মক হয় না। তাই $f(0)$ ও $f(-3)$ সংজ্ঞায়িত নয়।

**উত্তর:** $3,\ 0,\ \dfrac12,\ -2$; $f(0)$ ও $f(-3)$ নেই।
:::
:::

### $y=\log_2 x$ এর লেখচিত্র

$y=\log_2 x$ আঁকতে নতুন করে লগ হিসাব করতে হয় না। $y=2^x$ এর লেখচিত্র জানা থাকলে সেটিকে $y=x$ রেখায় রাখা আয়নায় দেখলেই হয়।

::: concept আয়নার নিয়ম কেন খাটে
$y=2^x$ এর উপর $(2,4)$ আছে, কারণ $2^2=4$। কথাটি উল্টালে $\log_2 4=2$, তাই $y=\log_2 x$ এর উপর আছে $(4,2)$। অর্থাৎ বিপরীত ফাংশনে গেলে প্রতিটি বিন্দু $(p,q)$ বদলে $(q,p)$ হয়।

$(p,q)$ ও $(q,p)$ এর মধ্যবিন্দু $\left(\dfrac{p+q}{2},\dfrac{p+q}{2}\right)$, যা $y=x$ রেখার উপর। আর $p\neq q$ হলে এদের সংযোজক রেখার ঢাল $\dfrac{p-q}{q-p}=-1$, তাই সেটি $y=x$ এর উপর লম্ব। সুতরাং বিন্দু দুটি $y=x$ রেখার সাপেক্ষে একে অপরের প্রতিবিম্ব।
:::

**ধাপ ১:** $y=2^x$ এর মানের ছক নাও।

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|---|
| $y=2^x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ |

**ধাপ ২:** দুই সারি অদলবদল করলেই $y=\log_2 x$ এর ছক।

| $x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ |
|---|---|---|---|---|---|---|
| $y=\log_2 x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |

**ধাপ ৩:** বিন্দুগুলো ছক কাগজে বসিয়ে মসৃণ বক্ররেখায় যুক্ত করো।

::: fig চিত্র: $y=x$ রেখার সাপেক্ষে $y=2^x$ এর প্রতিফলনই $y=\log_2 x$ (উভয় অক্ষে প্রতি ঘর $=1$ একক)
<svg viewBox="0 0 412 412" width="430" class="anim">
<path d="M26 26V386M56 26V386M86 26V386M116 26V386M146 26V386M176 26V386M206 26V386M236 26V386M266 26V386M296 26V386M326 26V386M356 26V386M386 26V386M26 386H386M26 356H386M26 326H386M26 296H386M26 266H386M26 236H386M26 206H386M26 176H386M26 146H386M26 116H386M26 86H386M26 56H386M26 26H386" class="grid"/>
<line x1="18" y1="266" x2="394" y2="266" class="axis arrow2"/>
<line x1="146" y1="394" x2="146" y2="18" class="axis arrow2"/>
<text x="404" y="271" class="lbl small" text-anchor="middle">X</text>
<text x="8" y="271" class="lbl small" text-anchor="middle">X′</text>
<text x="159" y="14" class="lbl small" text-anchor="middle">Y</text>
<text x="159" y="406" class="lbl small" text-anchor="middle">Y′</text>
<text x="137" y="261" class="lbl small" text-anchor="middle">O</text>
<text x="56" y="280" class="num small" text-anchor="middle">−3</text>
<text x="86" y="280" class="num small" text-anchor="middle">−2</text>
<text x="116" y="280" class="num small" text-anchor="middle">−1</text>
<text x="176" y="280" class="num small" text-anchor="middle">1</text>
<text x="206" y="280" class="num small" text-anchor="middle">2</text>
<text x="236" y="280" class="num small" text-anchor="middle">3</text>
<text x="266" y="280" class="num small" text-anchor="middle">4</text>
<text x="296" y="280" class="num small" text-anchor="middle">5</text>
<text x="326" y="280" class="num small" text-anchor="middle">6</text>
<text x="356" y="280" class="num small" text-anchor="middle">7</text>
<text x="140" y="360" class="num small" text-anchor="end">−3</text>
<text x="140" y="330" class="num small" text-anchor="end">−2</text>
<text x="140" y="210" class="num small" text-anchor="end">2</text>
<text x="140" y="180" class="num small" text-anchor="end">3</text>
<text x="140" y="150" class="num small" text-anchor="end">4</text>
<text x="140" y="120" class="num small" text-anchor="end">5</text>
<text x="140" y="90" class="num small" text-anchor="end">6</text>
<text x="140" y="60" class="num small" text-anchor="end">7</text>
<path d="M26.0 264.1 L32.0 263.8 L38.0 263.5 L44.0 263.2 L50.0 262.7 L56.0 262.3 L62.0 261.7 L68.0 261.1 L74.0 260.3 L80.0 259.5 L86.0 258.5 L91.9 257.4 L97.8 256.2 L103.7 254.7 L109.5 253.1 L115.3 251.2 L121.0 249.2 L126.6 246.9 L132.1 244.3 L137.4 241.4 L142.6 238.3 L147.6 234.9 L152.4 231.3 L157.0 227.3 L161.4 223.2 L165.6 218.8 L169.6 214.3 L173.4 209.6 L176.9 204.7 L180.3 199.7 L183.5 194.6 L186.5 189.4 L189.4 184.1 L192.2 178.7 L194.9 173.2 L197.4 167.7 L199.8 162.1 L202.0 156.5 L204.2 150.9 L206.3 145.2 L208.3 139.5 L210.2 133.8 L212.1 128.0 L213.8 122.2 L215.6 116.3 L217.2 110.5 L218.8 104.6 L220.4 98.8 L221.9 92.9 L223.3 86.9 L224.7 81.0 L226.1 75.1 L227.4 69.1 L228.7 63.2 L229.9 57.3 L231.2 51.3 L232.4 45.4 L233.5 39.4 L234.6 33.5 L235.7 27.5 L236.0 26.0" pathLength="1" class="draw s2 sA thick"/>
<text x="236.0" y="50.0" class="num tA s2" text-anchor="start">y = 2<tspan dy="-6" font-size="11">x</tspan></text>
<line x1="26" y1="386" x2="386" y2="26" class="dash sC s3"/>
<text x="329.0" y="50.0" class="num tC s3" text-anchor="end">y = x</text>
<line x1="116" y1="251.0" x2="161.0" y2="296" class="aux dash thin s4"/>
<line x1="146" y1="236" x2="176" y2="266" class="aux dash thin s4"/>
<line x1="176" y1="206" x2="206" y2="236" class="aux dash thin s4"/>
<line x1="206" y1="146" x2="266" y2="206" class="aux dash thin s4"/>
<path d="M147.9 386.0 L148.2 380.0 L148.5 374.0 L148.8 368.0 L149.3 362.0 L149.7 356.0 L150.3 350.0 L150.9 344.0 L151.7 338.0 L152.5 332.0 L153.5 326.0 L154.6 320.1 L155.8 314.2 L157.3 308.3 L158.9 302.5 L160.8 296.7 L162.8 291.0 L165.1 285.4 L167.7 279.9 L170.6 274.6 L173.7 269.4 L177.1 264.4 L180.8 259.6 L184.7 255.0 L188.8 250.6 L193.2 246.4 L197.7 242.4 L202.4 238.6 L207.3 235.1 L212.3 231.7 L217.4 228.5 L222.6 225.5 L227.9 222.6 L233.3 219.8 L238.8 217.1 L244.3 214.6 L249.9 212.2 L255.5 210.0 L261.1 207.8 L266.8 205.7 L272.5 203.7 L278.2 201.8 L284.0 199.9 L289.8 198.2 L295.7 196.4 L301.5 194.8 L307.4 193.2 L313.2 191.6 L319.1 190.1 L325.1 188.7 L331.0 187.3 L336.9 185.9 L342.9 184.6 L348.8 183.3 L354.7 182.1 L360.7 180.8 L366.6 179.6 L372.6 178.5 L378.5 177.4 L384.5 176.3 L386.0 176.0" pathLength="1" class="draw s6 hl thick"/>
<text x="305.0" y="213.5" class="num tB s6" text-anchor="start">y = log<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> x</tspan></text>
<text x="213.5" y="143.0" class="num small tA s2" text-anchor="start">(2, 4)</text>
<text x="272.0" y="219.5" class="num small tB s6" text-anchor="start">(4, 2)</text>
<circle cx="56" cy="262.2" r="3" class="dot s1"/>
<circle cx="86" cy="258.5" r="3" class="dot s1"/>
<circle cx="116" cy="251.0" r="3" class="dot s1"/>
<circle cx="146" cy="236" r="3" class="dot s1"/>
<circle cx="176" cy="206" r="3" class="dot s1"/>
<circle cx="206" cy="146" r="3" class="dot s1"/>
<circle cx="149.8" cy="356" r="3" class="dot s5"/>
<circle cx="153.5" cy="326" r="3" class="dot s5"/>
<circle cx="161.0" cy="296" r="3" class="dot s5"/>
<circle cx="176" cy="266" r="3" class="dot s5"/>
<circle cx="206" cy="236" r="3" class="dot s5"/>
<circle cx="266" cy="206" r="3" class="dot s5"/>
</svg>
:::

লেখচিত্র থেকে যা দেখা যায়:

- $x$ ধনাত্মক থেকে যত $0$ এর কাছে যায়, $y$ তত নিচে নামে: $x\to0^+$ হলে $y\to-\infty$ ($0^+$ মানে $x$ সবসময় $0$ এর চেয়ে বড় থেকে $0$ এর দিকে যাচ্ছে)। লেখটি $y$-অক্ষকে কখনো ছোঁয় না।
- $\log_2 1=0$, তাই লেখটি $(1,0)$ বিন্দু দিয়ে যায়।
- $x$ বাড়লে $y$ ও বাড়ে, তবে ধীরে: $x\to\infty$ হলে $y\to\infty$।

::: formula $y=\log_2 x$ এর ডোমেন ও রেঞ্জ
$$\text{ডোমেন}=(0,\infty)\qquad \text{রেঞ্জ}=(-\infty,\infty)$$
$y=2^x$ এর রেঞ্জ হয়েছে $\log_2 x$ এর ডোমেন, আর $y=2^x$ এর ডোমেন হয়েছে $\log_2 x$ এর রেঞ্জ। তাই পাঠ্যবইয়ে $\log_2 x$ এর ডোমেনকে $R$ ও রেঞ্জকে $D$ লেখা হয়েছে: অক্ষর দুটি $y=2^x$ এর রেঞ্জ ($R$) ও ডোমেন ($D$) বোঝায়; এই $R$ বাস্তব সংখ্যার সেট নয়।
:::

::: compare $y=2^x$ বনাম $y=\log_2 x$
| বৈশিষ্ট্য | $y=2^x$ | $y=\log_2 x$ |
|---|---|---|
| ডোমেন | $(-\infty,\infty)$ | $(0,\infty)$ |
| রেঞ্জ | $(0,\infty)$ | $(-\infty,\infty)$ |
| যে বিন্দু দিয়ে যায় | $(0,1)$ | $(1,0)$ |
| যে অক্ষের কাছে যায় কিন্তু ছোঁয় না | $x$-অক্ষ | $y$-অক্ষ |
| $x$ বাড়লে | খুব দ্রুত বাড়ে | ধীরে ধীরে বাড়ে |
:::

### যেকোনো ফাংশনের বিপরীত ফাংশন নির্ণয়

লগের বেলায় যা করলে, সব এক-এক ফাংশনে সেটাই নিয়ম: $x$ ও $y$ এর ভূমিকা বদলে দাও।

::: steps বিপরীত ফাংশন নির্ণয়ের ধাপ
1. **যাচাই করো:** ফাংশনটি প্রদত্ত ডোমেনে এক-এক কি না দেখো। কোডোমেন হিসেবে রেঞ্জ নিলে সেটি সার্বিকও হয়।
2. **$y$ ধরো:** $y=f(x)$ লেখো।
3. **$x$ আলাদা করো:** সমীকরণ থেকে $x$ কে $y$ এর মাধ্যমে প্রকাশ করো। এটিই $x=f^{-1}(y)$।
4. **নাম বদলাও:** $y$ এর জায়গায় $x$ বসিয়ে $f^{-1}(x)$ লেখো।
5. **ডোমেন লেখো:** $f$ এর রেঞ্জ হবে $f^{-1}$ এর ডোমেন, আর $f$ এর ডোমেন হবে $f^{-1}$ এর রেঞ্জ।
6. **মিলিয়ে নাও:** $f\left(f^{-1}(x)\right)=x$ হয় কি না দেখো।
:::

ধাপ ১ লেখচিত্র দেখেও করা যায়। $x$-অক্ষের সমান্তরাল কোনো রেখা যদি লেখচিত্রকে একাধিক বিন্দুতে ছেদ করে, তবে একই $y$ এর জন্য একাধিক $x$ আছে, তাই ফাংশনটি এক-এক নয়।

::: fig চিত্র: ডোমেন ছোট করে $x\geq0$ নিলে $y=x^2$ এক-এক হয়ে যায়
<svg viewBox="0 0 460 260" width="430" class="anim">
<line x1="31.6" y1="200" x2="208.4" y2="200" class="axis arrow"/><line x1="120" y1="222" x2="120" y2="44" class="axis arrow"/>
<path d="M58.9 56.4 L62.0 70.4 L65.0 83.7 L68.1 96.3 L71.1 108.1 L74.2 119.2 L77.2 129.6 L80.3 139.3 L83.3 148.3 L86.4 156.6 L89.5 164.1 L92.5 170.9 L95.6 177.0 L98.6 182.4 L101.7 187.1 L104.7 191.0 L107.8 194.3 L110.8 196.8 L113.9 198.6 L116.9 199.6 L120.0 200.0 L123.1 199.6 L126.1 198.6 L129.2 196.8 L132.2 194.3 L135.3 191.0 L138.3 187.1 L141.4 182.4 L144.4 177.0 L147.5 170.9 L150.6 164.1 L153.6 156.6 L156.7 148.3 L159.7 139.3 L162.8 129.6 L165.8 119.2 L168.9 108.1 L171.9 96.3 L175.0 83.7 L178.0 70.4 L181.1 56.4" pathLength="1" class="draw s1 sA thick"/>
<line x1="36.8" y1="96" x2="203.2" y2="96" class="dash hl s2"/>
<line x1="68" y1="96" x2="68" y2="200" class="dash thin s3"/><circle cx="68" cy="96" r="3.5" class="dot s3"/>
<text x="68" y="216" class="num small s3" text-anchor="middle">−2</text>
<line x1="172" y1="96" x2="172" y2="200" class="dash thin s3"/><circle cx="172" cy="96" r="3.5" class="dot s3"/>
<text x="172" y="216" class="num small s3" text-anchor="middle">2</text>
<text x="217.5" y="89" class="num small tB s2" text-anchor="end">y = 4</text>
<text x="120" y="20" class="num tA" text-anchor="middle">y = x<tspan dy="-6" font-size="11">2</tspan></text>
<text x="120" y="248" class="bn small tB b s4" text-anchor="middle">দুই জায়গায় ছেদ: এক-এক নয়</text>
<line x1="251.6" y1="200" x2="428.4" y2="200" class="axis arrow"/><line x1="340" y1="222" x2="340" y2="44" class="axis arrow"/>
<path d="M340.0 200.0 L341.5 199.9 L343.1 199.6 L344.6 199.2 L346.1 198.6 L347.6 197.8 L349.2 196.8 L350.7 195.6 L352.2 194.3 L353.7 192.7 L355.3 191.0 L356.8 189.1 L358.3 187.1 L359.9 184.8 L361.4 182.4 L362.9 179.8 L364.4 177.0 L366.0 174.1 L367.5 170.9 L369.0 167.6 L370.6 164.1 L372.1 160.4 L373.6 156.6 L375.1 152.5 L376.7 148.3 L378.2 143.9 L379.7 139.3 L381.2 134.6 L382.8 129.6 L384.3 124.5 L385.8 119.2 L387.4 113.8 L388.9 108.1 L390.4 102.3 L391.9 96.3 L393.5 90.1 L395.0 83.7 L396.5 77.1 L398.0 70.4 L399.6 63.5 L401.1 56.4" pathLength="1" class="draw s1 sA thick"/>
<line x1="256.8" y1="96" x2="423.2" y2="96" class="dash hl s2"/>
<line x1="392" y1="96" x2="392" y2="200" class="dash thin s3"/><circle cx="392" cy="96" r="3.5" class="dot s3"/>
<text x="392" y="216" class="num small s3" text-anchor="middle">2</text>
<text x="437.5" y="89" class="num small tB s2" text-anchor="end">y = 4</text>
<text x="340" y="20" class="num tA" text-anchor="middle">y = x<tspan dy="-6" font-size="11">2</tspan><tspan dy="6">, x ≥ 0</tspan></text>
<text x="340" y="248" class="bn small tC b s4" text-anchor="middle">এক জায়গায় ছেদ: এক-এক</text>
</svg>
:::

::: example অতিরিক্ত উদাহরণ: সরলরৈখিক ফাংশন
$f(x)=2x-5$ এর বিপরীত ফাংশন নির্ণয় করো।

::: sol
**এক-এক:** $2x_1-5=2x_2-5$ হলে $x_1=x_2$। রেঞ্জ $R$।

ধরি, $y=2x-5$। তাহলে
$$\begin{aligned}
2x&=y+5 \\
x&=\frac{y+5}{2} \\
\therefore f^{-1}(y)&=\frac{y+5}{2}
\end{aligned}$$
$y$ এর জায়গায় $x$ বসিয়ে, $f^{-1}(x)=\dfrac{x+5}{2}$।

**যাচাই:** $f\left(\dfrac{x+5}{2}\right)=2\cdot\dfrac{x+5}{2}-5=x$।

**উত্তর:** $f^{-1}(x)=\dfrac{x+5}{2}$, ডোমেন $R$।
:::
:::

::: example অতিরিক্ত উদাহরণ: ভগ্নাংশ আকারের ফাংশন
$f(x)=\dfrac{x+3}{x-2}$, $x\neq2$ এর বিপরীত ফাংশন নির্ণয় করো।

::: sol
**এক-এক:** $\dfrac{x+3}{x-2}=\dfrac{(x-2)+5}{x-2}=1+\dfrac{5}{x-2}$। দুটি মান সমান হলে $\dfrac{5}{x_1-2}=\dfrac{5}{x_2-2}$, তাই $x_1=x_2$।

ধরি, $y=\dfrac{x+3}{x-2}$। আড়গুণ করে $x$ যুক্ত পদগুলো এক পাশে আনি:
$$\begin{aligned}
y(x-2)&=x+3 \\
xy-2y&=x+3 \\
xy-x&=2y+3 \\
x(y-1)&=2y+3 \\
x&=\frac{2y+3}{y-1},\quad y\neq1
\end{aligned}$$
$\therefore f^{-1}(x)=\dfrac{2x+3}{x-1}$, $x\neq1$।

**যাচাই:** $f(3)=\dfrac{6}{1}=6$ এবং $f^{-1}(6)=\dfrac{15}{5}=3$।

**উত্তর:** $f^{-1}(x)=\dfrac{2x+3}{x-1}$, $x\neq1$।
:::
:::

::: example অতিরিক্ত উদাহরণ: সূচকীয় ও লগারিদমীয় ফাংশন
বিপরীত ফাংশন নির্ণয় করো: (ক) $f(x)=3^{x-1}+2$  (খ) $g(x)=\log_2(x+1)$, $x>-1$

::: sol
**(ক)** ধরি, $y=3^{x-1}+2$। $3^{x-1}>0$, তাই $y>2$। ভিন্ন $x$ এ $3^{x-1}$ ভিন্ন, তাই ফাংশনটি এক-এক।
$$\begin{aligned}
3^{x-1}&=y-2 \\
x-1&=\log_3(y-2) \\
x&=1+\log_3(y-2)
\end{aligned}$$
$\therefore f^{-1}(x)=1+\log_3(x-2)$, $x>2$।

যাচাই: $f(3)=3^2+2=11$ এবং $f^{-1}(11)=1+\log_3 9=3$।

**(খ)** ধরি, $y=\log_2(x+1)$। লগারিদম এক-এক এবং $y$ যেকোনো বাস্তব সংখ্যা হতে পারে।
$$\begin{aligned}
x+1&=2^y \\
x&=2^y-1
\end{aligned}$$
$\therefore g^{-1}(x)=2^x-1$, $x\in R$।

যাচাই: $g(7)=\log_2 8=3$ এবং $g^{-1}(3)=2^3-1=7$।

**উত্তর:** (ক) $f^{-1}(x)=1+\log_3(x-2)$, $x>2$; (খ) $g^{-1}(x)=2^x-1$।
:::
:::

::: tip
$f$ এর লেখচিত্রের যেকোনো একটি বিন্দু $(p,q)$ নাও এবং দেখো $f^{-1}(q)=p$ হয় কি না। না মিললে হিসাবে নিশ্চিত ভুল আছে। তবে একটি বিন্দু মিললেই প্রমাণ হয় না; পূর্ণ যাচাই হলো $f\left(f^{-1}(x)\right)=x$।
:::

::: warn
- $f^{-1}(x)$ মানে $\dfrac{1}{f(x)}$ **নয়**। যেমন $f(x)=3x$ হলে $f^{-1}(x)=\dfrac x3$, কিন্তু $\dfrac{1}{f(x)}=\dfrac{1}{3x}$।
- বিপরীত ফাংশনের ডোমেন লিখতে ভুলো না। $f(x)=x^2$, $x\geq0$ এর বিপরীত ফাংশন $\sqrt{x}$, $x\geq0$; বর্গমূলের আগে $\pm$ বসবে না।
:::
