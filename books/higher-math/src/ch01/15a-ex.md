::: q ৭
(ক) $f:R\to R$ একটি ফাংশন যা $f(x)=ax+b;\ a,b\in R,\ a\neq 0$ দ্বারা সংজ্ঞায়িত হলে, দেখাও যে, $f$ এক-এক এবং সার্বিক।

(খ) $f:[0,1]\to[0,1]$ ফাংশনটি $f(x)=\sqrt{1-x^2}$ দ্বারা সংজ্ঞায়িত হলে, দেখাও যে, $f$ এক-এক এবং সার্বিক।
:::
::: sol
::: steps দুটি প্রমাণের একই কৌশল
1. **এক-এক:** ডোমেনের যেকোনো $x_1,x_2$ নিয়ে $f(x_1)=f(x_2)$ ধরো; সেখান থেকে $x_1=x_2$ দেখাও।
2. **সার্বিক:** কোডোমেনের যেকোনো $y$ নাও; $f(x)=y$ সমাধান করে $x$ বের করো।
3. **যাচাই:** পাওয়া $x$ টি ডোমেনের সদস্য কি না এবং সত্যিই $f(x)=y$ হয় কি না, দেখে নাও।
:::

**(ক)** দেওয়া আছে, $f(x)=ax+b$, যেখানে $a\neq 0$।

**এক-এক:** ধরি, $x_1,x_2\in R$ এবং $f(x_1)=f(x_2)$। তাহলে,

$$\begin{aligned}
ax_1+b &= ax_2+b \\
ax_1 &= ax_2 && [\text{উভয়পক্ষ থেকে } b \text{ বিয়োগ করে}] \\
x_1 &= x_2 && [a\neq 0 \text{ বলে } a \text{ দ্বারা ভাগ করে}]
\end{aligned}$$

$\therefore f$ এক-এক।

**সার্বিক:** ধরি, $y\in R$ কোডোমেনের যেকোনো সদস্য। $f(x)=y$ হলে,

$$ax+b=y \quad\text{বা,}\quad ax=y-b \quad\text{বা,}\quad x=\frac{y-b}{a}$$

$y,a,b$ বাস্তব এবং $a\neq 0$, তাই $\dfrac{y-b}{a}\in R$, অর্থাৎ $x$ ডোমেনের সদস্য। আর

$$f\left(\frac{y-b}{a}\right)=a\cdot\frac{y-b}{a}+b=(y-b)+b=y$$

অর্থাৎ $R$ এর প্রত্যেক $y$ ডোমেনের কোনো না কোনো সদস্যের প্রতিবিম্ব। $\therefore f$ সার্বিক।

সুতরাং $f$ এক-এক এবং সার্বিক। **(দেখানো হলো)**

**(খ)** দেওয়া আছে, $f(x)=\sqrt{1-x^2}$, ডোমেন $[0,1]$ ও কোডোমেন $[0,1]$।

**এক-এক:** ধরি, $x_1,x_2\in[0,1]$ এবং $f(x_1)=f(x_2)$। তাহলে,

$$\begin{aligned}
\sqrt{1-x_1^2} &= \sqrt{1-x_2^2} \\
1-x_1^2 &= 1-x_2^2 && [\text{বর্গ করে}] \\
x_1^2 &= x_2^2 \\
x_1 &= \pm x_2
\end{aligned}$$

$x_1$ ও $x_2$ কোনোটিই ঋণাত্মক নয়, তাই $x_1=-x_2$ হতে পারে কেবল যখন $x_1=x_2=0$। অতএব সব ক্ষেত্রেই $x_1=x_2$।

$\therefore f$ এক-এক।

**সার্বিক:** ধরি, $y\in[0,1]$ কোডোমেনের যেকোনো সদস্য। $f(x)=y$ হলে,

$$\begin{aligned}
\sqrt{1-x^2} &= y \\
1-x^2 &= y^2 \\
x^2 &= 1-y^2 \\
x &= \sqrt{1-y^2} && [\because x\geq 0]
\end{aligned}$$

$0\leq y\leq 1$ বলে $0\leq y^2\leq 1$, তাই $0\leq 1-y^2\leq 1$; ফলে $0\leq\sqrt{1-y^2}\leq 1$। অর্থাৎ $x=\sqrt{1-y^2}$ ডোমেন $[0,1]$ এর সদস্য। আর

$$\begin{aligned}
f\left(\sqrt{1-y^2}\right) &= \sqrt{1-\left(\sqrt{1-y^2}\right)^2} \\
&= \sqrt{1-(1-y^2)} \\
&= \sqrt{y^2} = y && [\because y\geq 0]
\end{aligned}$$

অর্থাৎ $[0,1]$ এর প্রত্যেক $y$ ডোমেনের কোনো সদস্যের প্রতিবিম্ব। $\therefore f$ সার্বিক।

সুতরাং $f$ এক-এক এবং সার্বিক। **(দেখানো হলো)**

::: fig চিত্র: $y=\sqrt{1-x^2},\ 0\leq x\leq 1$ — $[0,1]$ এর প্রতিটি $y$ এর জন্য ঠিক একটি $x$ আছে
<svg viewBox="0 0 280 270" width="270" class="anim">
<line x1="34" y1="236" x2="270" y2="236" class="axis arrow s1"/>
<line x1="34" y1="236" x2="34" y2="12" class="axis arrow s1"/>
<text x="272" y="228" class="lbl s1" text-anchor="middle">X</text>
<text x="48" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="26" y="251" class="lbl s1" text-anchor="middle">O</text>
<text x="234" y="252" class="num s1" text-anchor="middle">1</text>
<text x="24" y="40" class="num s1" text-anchor="middle">1</text>
<path d="M34 36 A200 200 0 0 1 234 236" pathLength="1" class="draw thick sA s2"/>
<circle cx="34" cy="36" r="3" class="dot s2"/>
<circle cx="234" cy="236" r="3" class="dot s2"/>
<line x1="34" y1="116" x2="194" y2="116" class="dash hl s3"/>
<text x="24" y="120" class="lbl s3" text-anchor="middle">y</text>
<circle cx="194" cy="116" r="3.5" class="dot s4"/>
<line x1="194" y1="116" x2="194" y2="236" class="dash hl s5"/>
<text x="194" y="252" class="lbl s5" text-anchor="middle">x</text>
</svg>
:::

::: warn
ডোমেন $[0,1]$ না হয়ে $[-1,1]$ হলে (খ) এর ফাংশনটি এক-এক হতো না; যেমন তখন $f(-1)=f(1)=0$। তাই $x_1=\pm x_2$ থেকে $x_1=x_2$ লেখার আগে **ডোমেনের কারণটি** অবশ্যই উল্লেখ করবে।
:::
:::

::: q ৮
(ক) যদি $f:R\to R$ এবং $g:R\to R$ ফাংশনদ্বয় $f(x)=x^3+5$ এবং $g(x)=(x-5)^{\frac13}$ দ্বারা সংজ্ঞায়িত হয়, তবে দেখাও যে, $g=f^{-1}$।

(খ) যদি $f:R\to R$ ফাংশনটি $f(x)=5x-4$ দ্বারা সংজ্ঞায়িত হয়, তবে $y=f^{-1}(x)$ নির্ণয় করো।
:::
::: sol
আগে দেখাতে হবে $f$ এক-এক ও সার্বিক — তবেই বিপরীত ফাংশন $f^{-1}$ আছে। তারপর $f^{-1}(x)$ বের করব।

**(ক)** দেওয়া আছে, $f(x)=x^3+5$ এবং $g(x)=(x-5)^{\frac13}=\sqrt[3]{x-5}$।

**এক-এক:** ধরি, $x_1,x_2\in R$ এবং $f(x_1)=f(x_2)$। তাহলে,

$$\begin{aligned}
x_1^3+5 &= x_2^3+5 \\
x_1^3 &= x_2^3 \\
x_1 &= x_2 && [\text{প্রত্যেক বাস্তব সংখ্যার বাস্তব ঘনমূল একটিই}]
\end{aligned}$$

$\therefore f$ এক-এক।

**সার্বিক:** যেকোনো $y\in R$ এর জন্য $f(x)=y$ হলে,

$$x^3+5=y \quad\text{বা,}\quad x^3=y-5 \quad\text{বা,}\quad x=\sqrt[3]{y-5}$$

ধনাত্মক, ঋণাত্মক, শূন্য — সব বাস্তব সংখ্যারই বাস্তব ঘনমূল আছে, তাই $x\in R$। আর $f\left(\sqrt[3]{y-5}\right)=(y-5)+5=y$। $\therefore f$ সার্বিক।

সুতরাং $f^{-1}:R\to R$ বিদ্যমান।

**বিপরীত ফাংশন:** ধরি, $f^{-1}(x)=y$। তাহলে $f(y)=x$, অর্থাৎ

$$\begin{aligned}
y^3+5 &= x \\
y^3 &= x-5 \\
y &= (x-5)^{\frac13}
\end{aligned}$$

$\therefore f^{-1}(x)=(x-5)^{\frac13}=g(x)$।

$f^{-1}$ ও $g$ উভয়ের ডোমেন $R$ এবং প্রত্যেক $x\in R$ এর জন্য $f^{-1}(x)=g(x)$। সুতরাং $g=f^{-1}$। **(দেখানো হলো)**

**(খ)** দেওয়া আছে, $f(x)=5x-4$।

**এক-এক:** $f(x_1)=f(x_2)$ হলে $5x_1-4=5x_2-4$ বা, $5x_1=5x_2$ বা, $x_1=x_2$। $\therefore f$ এক-এক।

**সার্বিক:** যেকোনো $y\in R$ এর জন্য $5x-4=y$ হলে $x=\dfrac{y+4}{5}\in R$ এবং $f\left(\dfrac{y+4}{5}\right)=(y+4)-4=y$। $\therefore f$ সার্বিক।

সুতরাং $f^{-1}$ বিদ্যমান। এখন, $y=f^{-1}(x)$ হলে $f(y)=x$, অর্থাৎ

$$\begin{aligned}
5y-4 &= x \\
5y &= x+4 \\
y &= \frac{x+4}{5}
\end{aligned}$$

**যাচাই:** $f(2)=5\cdot 2-4=6$ এবং $f^{-1}(6)=\dfrac{6+4}{5}=2$; ঠিক আগের সংখ্যায় ফিরে এলাম।

**উত্তর:** (খ) $y=f^{-1}(x)=\dfrac{x+4}{5}$
:::

::: q ৯
$S$ অন্বয়ের লেখচিত্র অঙ্কন করো এবং অন্বয়টি ফাংশন কিনা তা লেখচিত্র থেকে নির্ণয় করো।

(ক) $S=\{(x,y):2x-y+5=0\}$

(খ) $S=\{(x,y):x+y=1\}$

(গ) $S=\{(x,y):3x+y=4\}$

(ঘ) $S=\{(x,y):x=-2\}$
:::
::: sol
::: concept লেখচিত্র দেখে ফাংশন চেনা
ফাংশনে একটি $x$ এর জন্য একটির বেশি $y$ থাকতে পারে না। একই $x$ এর সব বিন্দু $y$-অক্ষের সমান্তরাল একটি রেখায় থাকে। তাই $y$-অক্ষের সমান্তরাল **কোনো** রেখা লেখচিত্রকে একাধিক বিন্দুতে ছেদ করলে অন্বয়টি ফাংশন নয়; এমন **প্রতিটি** রেখা সর্বোচ্চ একটি বিন্দুতে ছেদ করলে অন্বয়টি ফাংশন।
:::

নিচের চিত্রগুলোতে উভয় অক্ষে ছক কাগজের প্রতি বর্গঘরের বাহু $=1$ একক। কমলা ভাঙা রেখাটি $y$-অক্ষের সমান্তরাল পরীক্ষার রেখা।

**(ক)** $2x-y+5=0$ বা, $y=2x+5$। এটি $y=mx+b$ আকারের, তাই লেখচিত্র সরলরেখা।

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ |
|---|---|---|---|---|---|
| $y=2x+5$ | $-1$ | $1$ | $3$ | $5$ | $7$ |

বিন্দুগুলো ছক কাগজে বসিয়ে যোগ করি এবং রেখাটি উভয়দিকে বাড়িয়ে দিই।

::: fig চিত্র: $2x-y+5=0$ এর লেখচিত্র
<svg viewBox="0 0 264 288" width="265" class="anim">
<path d="M24 264V24 M48 264V24 M72 264V24 M96 264V24 M120 264V24 M144 264V24 M168 264V24 M192 264V24 M216 264V24 M240 264V24 M24 264H240 M24 240H240 M24 216H240 M24 192H240 M24 168H240 M24 144H240 M24 120H240 M24 96H240 M24 72H240 M24 48H240 M24 24H240" class="grid"/>
<line x1="16" y1="216" x2="248" y2="216" class="axis arrow2 s1"/>
<line x1="168" y1="272" x2="168" y2="16" class="axis arrow2 s1"/>
<text x="252" y="208" class="lbl s1" text-anchor="middle">X</text>
<text x="182" y="14" class="lbl s1" text-anchor="middle">Y</text>
<text x="172" y="230" class="lbl small s1" text-anchor="start">O</text>
<text x="24" y="230" class="num small s1" text-anchor="middle">−6</text>
<text x="48" y="230" class="num small s1" text-anchor="middle">−5</text>
<text x="72" y="230" class="num small s1" text-anchor="middle">−4</text>
<text x="120" y="230" class="num small s1" text-anchor="middle">−2</text>
<text x="144" y="230" class="num small s1" text-anchor="middle">−1</text>
<text x="216" y="230" class="num small s1" text-anchor="middle">2</text>
<text x="240" y="230" class="num small s1" text-anchor="middle">3</text>
<text x="163" y="268" class="num small s1" text-anchor="end">−2</text>
<text x="163" y="196" class="num small s1" text-anchor="end">1</text>
<text x="163" y="172" class="num small s1" text-anchor="end">2</text>
<text x="163" y="148" class="num small s1" text-anchor="end">3</text>
<text x="163" y="76" class="num small s1" text-anchor="end">6</text>
<text x="163" y="52" class="num small s1" text-anchor="end">7</text>
<text x="163" y="28" class="num small s1" text-anchor="end">8</text>
<line x1="84" y1="264" x2="204" y2="24" pathLength="1" class="draw thick sA s3"/>
<line x1="192" y1="264" x2="192" y2="24" class="dash hl s4"/>
<circle cx="96" cy="240" r="3" class="dot s2"/>
<text x="104" y="252" class="num small s2" text-anchor="start">(−3, −1)</text>
<circle cx="120" cy="192" r="3" class="dot s2"/>
<text x="112" y="187" class="num small s2" text-anchor="end">(−2, 1)</text>
<circle cx="144" cy="144" r="3" class="dot s2"/>
<text x="136" y="139" class="num small s2" text-anchor="end">(−1, 3)</text>
<circle cx="168" cy="96" r="3" class="dot s2"/>
<text x="160" y="91" class="num small s2" text-anchor="end">(0, 5)</text>
<circle cx="192" cy="48" r="3" class="dot s2"/>
<text x="200" y="60" class="num small s2" text-anchor="start">(1, 7)</text>
</svg>
:::

$y$-অক্ষের সমান্তরাল প্রতিটি রেখা লেখচিত্রকে ঠিক একটি বিন্দুতে ছেদ করে, অর্থাৎ প্রতিটি $x$ এর জন্য $y$ এর একটিই মান। $\therefore S$ একটি ফাংশন।

**(খ)** $x+y=1$ বা, $y=1-x$; এটিও সরলরেখা।

| $x$ | $-3$ | $-1$ | $0$ | $1$ | $3$ |
|---|---|---|---|---|---|
| $y=1-x$ | $4$ | $2$ | $1$ | $0$ | $-2$ |

::: fig চিত্র: $x+y=1$ এর লেখচিত্র
<svg viewBox="0 0 264 264" width="265" class="anim">
<path d="M24 240V24 M48 240V24 M72 240V24 M96 240V24 M120 240V24 M144 240V24 M168 240V24 M192 240V24 M216 240V24 M240 240V24 M24 240H240 M24 216H240 M24 192H240 M24 168H240 M24 144H240 M24 120H240 M24 96H240 M24 72H240 M24 48H240 M24 24H240" class="grid"/>
<line x1="16" y1="144" x2="248" y2="144" class="axis arrow2 s1"/>
<line x1="120" y1="248" x2="120" y2="16" class="axis arrow2 s1"/>
<text x="252" y="136" class="lbl s1" text-anchor="middle">X</text>
<text x="134" y="14" class="lbl s1" text-anchor="middle">Y</text>
<text x="124" y="158" class="lbl small s1" text-anchor="start">O</text>
<text x="24" y="158" class="num small s1" text-anchor="middle">−4</text>
<text x="48" y="158" class="num small s1" text-anchor="middle">−3</text>
<text x="72" y="158" class="num small s1" text-anchor="middle">−2</text>
<text x="96" y="158" class="num small s1" text-anchor="middle">−1</text>
<text x="144" y="158" class="num small s1" text-anchor="middle">1</text>
<text x="168" y="158" class="num small s1" text-anchor="middle">2</text>
<text x="216" y="158" class="num small s1" text-anchor="middle">4</text>
<text x="240" y="158" class="num small s1" text-anchor="middle">5</text>
<text x="115" y="244" class="num small s1" text-anchor="end">−4</text>
<text x="115" y="220" class="num small s1" text-anchor="end">−3</text>
<text x="115" y="196" class="num small s1" text-anchor="end">−2</text>
<text x="115" y="172" class="num small s1" text-anchor="end">−1</text>
<text x="115" y="100" class="num small s1" text-anchor="end">2</text>
<text x="115" y="76" class="num small s1" text-anchor="end">3</text>
<text x="115" y="52" class="num small s1" text-anchor="end">4</text>
<text x="115" y="28" class="num small s1" text-anchor="end">5</text>
<line x1="24" y1="24" x2="240" y2="240" pathLength="1" class="draw thick sA s3"/>
<line x1="192" y1="240" x2="192" y2="24" class="dash hl s4"/>
<circle cx="48" cy="48" r="3" class="dot s2"/>
<text x="56" y="44" class="num small s2" text-anchor="start">(−3, 4)</text>
<circle cx="96" cy="96" r="3" class="dot s2"/>
<text x="90" y="109" class="num small s2" text-anchor="end">(−1, 2)</text>
<circle cx="120" cy="120" r="3" class="dot s2"/>
<text x="128" y="116" class="num small s2" text-anchor="start">(0, 1)</text>
<circle cx="144" cy="144" r="3" class="dot s2"/>
<text x="150" y="138" class="num small s2" text-anchor="start">(1, 0)</text>
<circle cx="192" cy="192" r="3" class="dot s2"/>
<text x="200" y="188" class="num small s2" text-anchor="start">(3, −2)</text>
</svg>
:::

$y$-অক্ষের সমান্তরাল প্রতিটি রেখা লেখচিত্রকে ঠিক একটি বিন্দুতে ছেদ করে। $\therefore S$ একটি ফাংশন।

**(গ)** $3x+y=4$ বা, $y=4-3x$; এটিও সরলরেখা।

| $x$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|
| $y=4-3x$ | $7$ | $4$ | $1$ | $-2$ |

::: fig চিত্র: $3x+y=4$ এর লেখচিত্র
<svg viewBox="0 0 240 360" width="250" class="anim">
<path d="M24 336V24 M48 336V24 M72 336V24 M96 336V24 M120 336V24 M144 336V24 M168 336V24 M192 336V24 M216 336V24 M24 336H216 M24 312H216 M24 288H216 M24 264H216 M24 240H216 M24 216H216 M24 192H216 M24 168H216 M24 144H216 M24 120H216 M24 96H216 M24 72H216 M24 48H216 M24 24H216" class="grid"/>
<line x1="16" y1="216" x2="224" y2="216" class="axis arrow2 s1"/>
<line x1="96" y1="344" x2="96" y2="16" class="axis arrow2 s1"/>
<text x="228" y="208" class="lbl s1" text-anchor="middle">X</text>
<text x="110" y="14" class="lbl s1" text-anchor="middle">Y</text>
<text x="100" y="230" class="lbl small s1" text-anchor="start">O</text>
<text x="24" y="230" class="num small s1" text-anchor="middle">−3</text>
<text x="48" y="230" class="num small s1" text-anchor="middle">−2</text>
<text x="120" y="230" class="num small s1" text-anchor="middle">1</text>
<text x="144" y="230" class="num small s1" text-anchor="middle">2</text>
<text x="168" y="230" class="num small s1" text-anchor="middle">3</text>
<text x="192" y="230" class="num small s1" text-anchor="middle">4</text>
<text x="216" y="230" class="num small s1" text-anchor="middle">5</text>
<text x="91" y="340" class="num small s1" text-anchor="end">−5</text>
<text x="91" y="316" class="num small s1" text-anchor="end">−4</text>
<text x="91" y="292" class="num small s1" text-anchor="end">−3</text>
<text x="91" y="268" class="num small s1" text-anchor="end">−2</text>
<text x="91" y="244" class="num small s1" text-anchor="end">−1</text>
<text x="91" y="196" class="num small s1" text-anchor="end">1</text>
<text x="91" y="172" class="num small s1" text-anchor="end">2</text>
<text x="91" y="148" class="num small s1" text-anchor="end">3</text>
<text x="91" y="76" class="num small s1" text-anchor="end">6</text>
<text x="91" y="52" class="num small s1" text-anchor="end">7</text>
<text x="91" y="28" class="num small s1" text-anchor="end">8</text>
<line x1="64" y1="24" x2="168" y2="336" pathLength="1" class="draw thick sA s3"/>
<line x1="72" y1="336" x2="72" y2="24" class="dash hl s4"/>
<circle cx="72" cy="48" r="3" class="dot s2"/>
<text x="64" y="52" class="num small s2" text-anchor="end">(−1, 7)</text>
<circle cx="96" cy="120" r="3" class="dot s2"/>
<text x="104" y="122" class="num small s2" text-anchor="start">(0, 4)</text>
<circle cx="120" cy="192" r="3" class="dot s2"/>
<text x="128" y="190" class="num small s2" text-anchor="start">(1, 1)</text>
<circle cx="144" cy="264" r="3" class="dot s2"/>
<text x="152" y="262" class="num small s2" text-anchor="start">(2, −2)</text>
</svg>
:::

$y$-অক্ষের সমান্তরাল প্রতিটি রেখা লেখচিত্রকে ঠিক একটি বিন্দুতে ছেদ করে। $\therefore S$ একটি ফাংশন।

**(ঘ)** $x=-2$ শর্তে $y$ এর উল্লেখ নেই; অর্থাৎ $y$ যেকোনো বাস্তব সংখ্যা হতে পারে, কিন্তু $x$ সবসময় $-2$।

| $x$ | $-2$ | $-2$ | $-2$ | $-2$ |
|---|---|---|---|---|
| $y$ | $-2$ | $0$ | $1$ | $3$ |

::: fig চিত্র: $x=-2$ এর লেখচিত্র — $y$-অক্ষের সমান্তরাল সরলরেখা
<svg viewBox="0 0 264 240" width="265" class="anim">
<path d="M24 216V24 M48 216V24 M72 216V24 M96 216V24 M120 216V24 M144 216V24 M168 216V24 M192 216V24 M216 216V24 M240 216V24 M24 216H240 M24 192H240 M24 168H240 M24 144H240 M24 120H240 M24 96H240 M24 72H240 M24 48H240 M24 24H240" class="grid"/>
<line x1="16" y1="120" x2="248" y2="120" class="axis arrow2 s1"/>
<line x1="168" y1="224" x2="168" y2="16" class="axis arrow2 s1"/>
<text x="252" y="112" class="lbl s1" text-anchor="middle">X</text>
<text x="182" y="14" class="lbl s1" text-anchor="middle">Y</text>
<text x="172" y="134" class="lbl small s1" text-anchor="start">O</text>
<text x="24" y="134" class="num small s1" text-anchor="middle">−6</text>
<text x="48" y="134" class="num small s1" text-anchor="middle">−5</text>
<text x="72" y="134" class="num small s1" text-anchor="middle">−4</text>
<text x="96" y="134" class="num small s1" text-anchor="middle">−3</text>
<text x="144" y="134" class="num small s1" text-anchor="middle">−1</text>
<text x="192" y="134" class="num small s1" text-anchor="middle">1</text>
<text x="216" y="134" class="num small s1" text-anchor="middle">2</text>
<text x="240" y="134" class="num small s1" text-anchor="middle">3</text>
<text x="163" y="220" class="num small s1" text-anchor="end">−4</text>
<text x="163" y="196" class="num small s1" text-anchor="end">−3</text>
<text x="163" y="172" class="num small s1" text-anchor="end">−2</text>
<text x="163" y="148" class="num small s1" text-anchor="end">−1</text>
<text x="163" y="100" class="num small s1" text-anchor="end">1</text>
<text x="163" y="76" class="num small s1" text-anchor="end">2</text>
<text x="163" y="52" class="num small s1" text-anchor="end">3</text>
<text x="163" y="28" class="num small s1" text-anchor="end">4</text>
<line x1="120" y1="216" x2="120" y2="24" pathLength="1" class="draw thick sA s3"/>
<circle cx="120" cy="48" r="3" class="dot s2"/>
<text x="112" y="52" class="num small s2" text-anchor="end">(−2, 3)</text>
<circle cx="120" cy="96" r="3" class="dot s2"/>
<text x="112" y="100" class="num small s2" text-anchor="end">(−2, 1)</text>
<circle cx="120" cy="120" r="3" class="dot s2"/>
<text x="112" y="115" class="num small s2" text-anchor="end">(−2, 0)</text>
<circle cx="120" cy="168" r="3" class="dot s2"/>
<text x="112" y="172" class="num small s2" text-anchor="end">(−2, −2)</text>
</svg>
:::

লেখচিত্রটি নিজেই $y$-অক্ষের সমান্তরাল। একই $x=-2$ এর জন্য $y$ এর অসংখ্য মান পাওয়া যায়; যেমন $(-2,0)\in S$ এবং $(-2,1)\in S$। $\therefore S$ ফাংশন নয়।

**উত্তর:** (ক), (খ) ও (গ) ফাংশন; (ঘ) ফাংশন নয়।
:::
