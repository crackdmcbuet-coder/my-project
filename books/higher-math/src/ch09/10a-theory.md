## ৯.৭ ডোমেন-রেঞ্জ নির্ণয় ও পরমমান ফাংশন

সূচকীয় ও লগারিদমীয় ফাংশনের ডোমেন ও রেঞ্জ তুমি আগের দুই অনুচ্ছেদে দেখেছ। এবার সেই ধারণা একটু জটিল ফাংশনে কাজে লাগাবে। পথে দরকার হবে নতুন একটি ফাংশন — পরমমান ফাংশন $y=|x|$।

::: concept ডোমেন ও রেঞ্জ: কী ঢোকানো যায়, কী বেরোয়
ফাংশনকে একটি জুসের মেশিন ভাবো। মেশিনে যা যা দেওয়া *চলে*, তাদের সেট **ডোমেন** $D_f$। সেগুলো থেকে যা যা *বেরোয়*, তাদের সেট **রেঞ্জ** $R_f$। যেমন $f(x)=\dfrac1x$ এ $0$ দেওয়া চলে না, আর $0$ কখনো বেরোয়ও না; তাই $D_f=R_f=\mathbb{R}\setminus\{0\}$।
:::

::: cards কোথায় আটকাতে পারে? ডোমেন খোঁজার তিনটি প্রশ্ন
- **হর কি শূন্য হয়?**
  $\dfrac{1}{x-2}$ এ $x\neq 2$।
- **বর্গমূলের ভেতরটা কি ঋণাত্মক?**
  $\sqrt{x-2}$ এ $x-2\geq 0$, অর্থাৎ $x\geq 2$।
- **লগের ভেতরটা কি ধনাত্মক?**
  $\ln (x+1)$ এ $x+1>0$, অর্থাৎ $x>-1$।
:::

::: steps ডোমেন ও রেঞ্জ নির্ণয়ের ধাপ
1. **বাধা খোঁজো:** হর, বর্গমূল ও লগারিদম দেখে $x$ এর উপর শর্ত লেখো। প্রশ্নে $x$ এর সীমা বলা থাকলে সেটিও শর্ত।
2. **ডোমেন লেখো:** শর্তগুলো যে যে $x$ মানে, তাদের সেটই $D_f$।
3. **$x$ কে $y$ দিয়ে প্রকাশ করো:** $y=f(x)$ থেকে $x$ বের করো; অথবা ফাংশনটি ভাগে ভাগে দেখো।
4. **রেঞ্জ লেখো:** $y$ এর যে যে মানের জন্য ডোমেনের ভেতরে $x$ পাওয়া যায়, তাদের সেটই $R_f$।
:::

### পরমমান

::: concept শূন্য থেকে দূরত্ব
স্কুল থেকে $3$ কিমি পূর্বে বা $3$ কিমি পশ্চিমে — দুই ক্ষেত্রেই দূরত্ব $3$ কিমি। দিক বদলায়, দূরত্ব ঋণাত্মক হয় না। সংখ্যারেখায় শূন্য থেকে $x$ এর দূরত্বই $x$ এর **পরমমান**, লেখা হয় $|x|$।
:::

::: fig চিত্র: $3$ ও $-3$ দুটিই শূন্য থেকে $3$ একক দূরে
<svg viewBox="0 0 420 115" width="400" class="anim">
<line x1="16" y1="80" x2="404" y2="80" class="axis arrow2"/>
<line x1="42" y1="75" x2="42" y2="85" class="thin"/>
<text x="42" y="102" class="num" text-anchor="middle">−4</text>
<line x1="84" y1="75" x2="84" y2="85" class="thin"/>
<text x="84" y="102" class="num" text-anchor="middle">−3</text>
<line x1="126" y1="75" x2="126" y2="85" class="thin"/>
<text x="126" y="102" class="num" text-anchor="middle">−2</text>
<line x1="168" y1="75" x2="168" y2="85" class="thin"/>
<text x="168" y="102" class="num" text-anchor="middle">−1</text>
<line x1="210" y1="75" x2="210" y2="85" class="thin"/>
<text x="210" y="102" class="num" text-anchor="middle">0</text>
<line x1="252" y1="75" x2="252" y2="85" class="thin"/>
<text x="252" y="102" class="num" text-anchor="middle">1</text>
<line x1="294" y1="75" x2="294" y2="85" class="thin"/>
<text x="294" y="102" class="num" text-anchor="middle">2</text>
<line x1="336" y1="75" x2="336" y2="85" class="thin"/>
<text x="336" y="102" class="num" text-anchor="middle">3</text>
<line x1="378" y1="75" x2="378" y2="85" class="thin"/>
<text x="378" y="102" class="num" text-anchor="middle">4</text>
<circle cx="210" cy="80" r="4" class="dot"/>
<circle cx="336" cy="80" r="4" class="dot s1"/>
<line x1="210" y1="50" x2="336" y2="50" class="arrow2 aux s1"/>
<text x="273" y="40" class="num tA s1" text-anchor="middle">|3| = 3</text>
<line x1="336" y1="44" x2="336" y2="74" class="dash thin s1"/>
<line x1="210" y1="44" x2="210" y2="74" class="dash thin"/>
<circle cx="84" cy="80" r="4" class="dot s2"/>
<line x1="84" y1="50" x2="210" y2="50" class="arrow2 hl s2"/>
<text x="147" y="40" class="num tB s2" text-anchor="middle">|−3| = 3</text>
<line x1="84" y1="44" x2="84" y2="74" class="dash thin s2"/>
</svg>
:::

::: formula পরমমানের সংজ্ঞা
যেকোনো বাস্তব সংখ্যা $x$ এর জন্য
$$|x|=\begin{cases} x, & \text{যখন } x\geq 0 \\ -x, & \text{যখন } x<0 \end{cases}$$
তাই $|x|$ সবসময় শূন্য বা ধনাত্মক: $|x|\geq 0$।
:::

::: example উদাহরণ ৩২
$|0|$, $|3|$ ও $\lvert -3\rvert$ এর মান নির্ণয় করো।

::: sol
- $0\geq 0$, তাই প্রথম নিয়মে $|0|=0$।
- $3\geq 0$, তাই প্রথম নিয়মে $|3|=3$।
- $-3<0$, তাই দ্বিতীয় নিয়মে $\lvert -3\rvert=-(-3)=3$।

**উত্তর:** $0,\ 3,\ 3$
:::
:::

::: warn $-x$ দেখলেই ঋণাত্মক ভেবো না
$x$ নিজে ঋণাত্মক হলে $-x$ ধনাত্মক। যেমন $x=-7$ হলে $-x=7$। তাই সংজ্ঞার দ্বিতীয় সারিতেও $|x|$ ধনাত্মকই থাকে।
:::

### পরমমান ফাংশন (Absolute Value Function)

প্রতিটি বাস্তব $x$ এর সাথে তার পরমমান মিলিয়ে দিলে একটি ফাংশন পাওয়া যায়।

::: formula পরমমান ফাংশন
$x\in\mathbb{R}$ হলে
$$y=f(x)=|x|=\begin{cases} x, & \text{যখন } x\geq 0 \\ -x, & \text{যখন } x<0 \end{cases}$$
ডোমেন $D_f=\mathbb{R}$ এবং রেঞ্জ $R_f=[0,\infty)$।
:::

**কেন এমন ডোমেন ও রেঞ্জ?** সব বাস্তব সংখ্যারই পরমমান আছে, তাই ডোমেন $\mathbb{R}$। আর $|x|\geq 0$ বলে ঋণাত্মক কিছু বেরোয় না। উল্টো দিকে, $k\geq 0$ যা-ই হোক, $x=k$ বসালে $|k|=k$ পাওয়া যায়; তাই $0$ ও সব ধনাত্মক সংখ্যাই রেঞ্জে আছে।

**লেখচিত্র:** কয়েকটি বিন্দু নাও।

| $x$ | $-4$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ | $4$ |
|---|---|---|---|---|---|---|---|---|---|
| $y=\lvert x\rvert$ | $4$ | $3$ | $2$ | $1$ | $0$ | $1$ | $2$ | $3$ | $4$ |

$x\geq 0$ অংশে বিন্দুগুলো $y=x$ রেখায় আর $x<0$ অংশে $y=-x$ রেখায় পড়ে। দুই বাহু মূলবিন্দুতে মিলে ইংরেজি **V** অক্ষরের মতো আকার হয়।

::: fig চিত্র: $y=|x|$ এর V-আকৃতির লেখচিত্র
<svg viewBox="0 0 380 252" width="340" class="anim">
<line x1="30" y1="222" x2="30" y2="30" class="grid"/>
<line x1="62" y1="222" x2="62" y2="30" class="grid"/>
<line x1="94" y1="222" x2="94" y2="30" class="grid"/>
<line x1="126" y1="222" x2="126" y2="30" class="grid"/>
<line x1="158" y1="222" x2="158" y2="30" class="grid"/>
<line x1="190" y1="222" x2="190" y2="30" class="grid"/>
<line x1="222" y1="222" x2="222" y2="30" class="grid"/>
<line x1="254" y1="222" x2="254" y2="30" class="grid"/>
<line x1="286" y1="222" x2="286" y2="30" class="grid"/>
<line x1="318" y1="222" x2="318" y2="30" class="grid"/>
<line x1="350" y1="222" x2="350" y2="30" class="grid"/>
<line x1="30" y1="222" x2="350" y2="222" class="grid"/>
<line x1="30" y1="190" x2="350" y2="190" class="grid"/>
<line x1="30" y1="158" x2="350" y2="158" class="grid"/>
<line x1="30" y1="126" x2="350" y2="126" class="grid"/>
<line x1="30" y1="94" x2="350" y2="94" class="grid"/>
<line x1="30" y1="62" x2="350" y2="62" class="grid"/>
<line x1="30" y1="30" x2="350" y2="30" class="grid"/>
<line x1="20" y1="190" x2="360" y2="190" class="axis arrow2"/>
<line x1="190" y1="232" x2="190" y2="20" class="axis arrow2"/>
<text x="370" y="195" class="lbl" text-anchor="middle">X</text>
<text x="10" y="195" class="lbl" text-anchor="middle">X′</text>
<text x="204" y="20" class="lbl" text-anchor="middle">Y</text>
<text x="204" y="238" class="lbl" text-anchor="middle">Y′</text>
<text x="181" y="205" class="lbl" text-anchor="middle">O</text>
<text x="62" y="206" class="num small" text-anchor="middle">−4</text>
<text x="94" y="206" class="num small" text-anchor="middle">−3</text>
<text x="126" y="206" class="num small" text-anchor="middle">−2</text>
<text x="158" y="206" class="num small" text-anchor="middle">−1</text>
<text x="222" y="206" class="num small" text-anchor="middle">1</text>
<text x="254" y="206" class="num small" text-anchor="middle">2</text>
<text x="286" y="206" class="num small" text-anchor="middle">3</text>
<text x="318" y="206" class="num small" text-anchor="middle">4</text>
<text x="186" y="154" class="num small" text-anchor="end">1</text>
<text x="186" y="122" class="num small" text-anchor="end">2</text>
<text x="186" y="90" class="num small" text-anchor="end">3</text>
<text x="186" y="58" class="num small" text-anchor="end">4</text>
<path d="M 190.0 190.0 L 340.4 39.6" pathLength="1" class="draw s2 aux thick"/>
<path d="M 190.0 190.0 L 39.6 39.6" pathLength="1" class="draw s4 hl thick"/>
<circle cx="190" cy="190" r="3" class="dot s1"/>
<circle cx="222" cy="158" r="3" class="dot s1"/>
<circle cx="254" cy="126" r="3" class="dot s1"/>
<circle cx="286" cy="94" r="3" class="dot s1"/>
<circle cx="318" cy="62" r="3" class="dot s1"/>
<circle cx="158" cy="158" r="3" class="dot s3"/>
<circle cx="126" cy="126" r="3" class="dot s3"/>
<circle cx="94" cy="94" r="3" class="dot s3"/>
<circle cx="62" cy="62" r="3" class="dot s3"/>
<text x="298" y="119.2" class="num tA s2" text-anchor="start">y = x</text>
<text x="82" y="119.2" class="num tB s4" text-anchor="end">y = −x</text>
</svg>
:::

::: tip লেখচিত্র দেখে তিনটি কথা মনে রাখো
- সবচেয়ে নিচের বিন্দু $(0,0)$, তাই রেঞ্জ $0$ থেকে শুরু এবং $0$ সহ: $[0,\infty)$।
- $\lvert -x\rvert=|x|$, তাই $y$-অক্ষের দুই পাশ আয়নার প্রতিবিম্বের মতো।
- $|2|=\lvert -2\rvert$; দুটি আলাদা $x$ থেকে একই $y$ আসে। তাই পুরো $\mathbb{R}$ ডোমেনে $|x|$ এক-এক নয় এবং তার বিপরীত ফাংশন নেই।
:::

::: example অতিরিক্ত উদাহরণ
$f(x)=|x-2|+1$ এর ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
**ডোমেন:** হর, বর্গমূল বা লগ নেই; যেকোনো বাস্তব $x$ বসানো যায়। $\therefore D_f=\mathbb{R}$

**রেঞ্জ:** পরমমান কখনো ঋণাত্মক নয়, তাই
$$|x-2|\geq 0 \;\Rightarrow\; |x-2|+1\geq 1$$
$x=2$ বসালে ঠিক $1$ পাওয়া যায়। আবার $k\geq 1$ হলে $x=k+1$ বসিয়ে পাই
$$f(k+1)=|k+1-2|+1=(k-1)+1=k$$
অর্থাৎ $1$ বা তার বড় সব মান পাওয়া যায়। $\therefore R_f=[1,\infty)$

**উত্তর:** $D_f=\mathbb{R}$, $R_f=[1,\infty)$
:::
:::

### পরমমান দিয়ে ভাগ: $\dfrac{x}{|x|}$

পরমমান থাকলে সবচেয়ে নিরাপদ কৌশল হলো $x>0$, $x<0$ ও $x=0$ আলাদা করে দেখা।

::: example উদাহরণ ৩০
$f(x)=\dfrac{x}{|x|}$ এর ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
**ডোমেন:** হর $|x|=0$ হয় কেবল $x=0$ হলে। তখন $f(0)$ হতো $\dfrac00$, যা অসংজ্ঞায়িত। অন্য সব বাস্তব $x$ এর জন্য হর অশূন্য।
$$\therefore D_f=\mathbb{R}\setminus\{0\}$$

**রেঞ্জ:** সংজ্ঞা অনুসারে দুই ভাগে দেখি।

- $x>0$ হলে $|x|=x$, তাই $f(x)=\dfrac{x}{x}=1$।
- $x<0$ হলে $|x|=-x$, তাই $f(x)=\dfrac{x}{-x}=-1$।

$x$ যত ভিন্নই হোক, বেরোয় শুধু $1$ অথবা $-1$।
$$\therefore R_f=\{-1,1\}$$

::: fig চিত্র: $y=\dfrac{x}{|x|}$; ফাঁকা বৃত্ত মানে বিন্দুটি লেখচিত্রে নেই
<svg viewBox="0 0 348 204" width="330" class="anim">
<line x1="30" y1="174" x2="30" y2="30" class="grid"/>
<line x1="66" y1="174" x2="66" y2="30" class="grid"/>
<line x1="102" y1="174" x2="102" y2="30" class="grid"/>
<line x1="138" y1="174" x2="138" y2="30" class="grid"/>
<line x1="174" y1="174" x2="174" y2="30" class="grid"/>
<line x1="210" y1="174" x2="210" y2="30" class="grid"/>
<line x1="246" y1="174" x2="246" y2="30" class="grid"/>
<line x1="282" y1="174" x2="282" y2="30" class="grid"/>
<line x1="318" y1="174" x2="318" y2="30" class="grid"/>
<line x1="30" y1="174" x2="318" y2="174" class="grid"/>
<line x1="30" y1="138" x2="318" y2="138" class="grid"/>
<line x1="30" y1="102" x2="318" y2="102" class="grid"/>
<line x1="30" y1="66" x2="318" y2="66" class="grid"/>
<line x1="30" y1="30" x2="318" y2="30" class="grid"/>
<line x1="20" y1="102" x2="328" y2="102" class="axis arrow2"/>
<line x1="174" y1="184" x2="174" y2="20" class="axis arrow2"/>
<text x="338" y="107" class="lbl" text-anchor="middle">X</text>
<text x="10" y="107" class="lbl" text-anchor="middle">X′</text>
<text x="188" y="20" class="lbl" text-anchor="middle">Y</text>
<text x="188" y="190" class="lbl" text-anchor="middle">Y′</text>
<text x="165" y="117" class="lbl" text-anchor="middle">O</text>
<text x="66" y="118" class="num small" text-anchor="middle">−3</text>
<text x="102" y="118" class="num small" text-anchor="middle">−2</text>
<text x="138" y="118" class="num small" text-anchor="middle">−1</text>
<text x="210" y="118" class="num small" text-anchor="middle">1</text>
<text x="246" y="118" class="num small" text-anchor="middle">2</text>
<text x="282" y="118" class="num small" text-anchor="middle">3</text>
<line x1="174" y1="66" x2="310.8" y2="66" pathLength="1" class="draw s1 aux thick"/>
<line x1="174" y1="138" x2="37.2" y2="138" pathLength="1" class="draw s2 hl thick"/>
<circle cx="174" cy="66" r="4" class="fillW sA s1"/>
<circle cx="174" cy="138" r="4" class="fillW sB s2"/>
<text x="165" y="71" class="num small s1" text-anchor="end">1</text>
<text x="183" y="143" class="num small s2" text-anchor="start">−1</text>
<text x="253.2" y="57" class="num tA s1" text-anchor="middle">x &gt; 0 : y = 1</text>
<text x="94.8" y="158" class="num tB s2" text-anchor="middle">x &lt; 0 : y = −1</text>
</svg>
:::

**উত্তর:** $D_f=\mathbb{R}\setminus\{0\}$, $R_f=\{-1,1\}$
:::
:::

::: warn $\{-1,1\}$ আর $(-1,1)$ এক নয়
$\{-1,1\}$ সেটে মাত্র দুটি সংখ্যা। $(-1,1)$ ব্যবধিতে $-1$ ও $1$ এর *মাঝের* অসংখ্য সংখ্যা আছে, কিন্তু $-1$ ও $1$ নেই। এখানে উত্তর দ্বিতীয় বন্ধনীতেই লিখতে হবে।
:::

::: tip
পাঠ্যবইয়ে লেখা $R-\{0\}$ আর এখানকার $\mathbb{R}\setminus\{0\}$ একই সেট: শূন্য বাদে সব বাস্তব সংখ্যা। পরীক্ষায় যেকোনোটি লিখতে পারো।
:::
