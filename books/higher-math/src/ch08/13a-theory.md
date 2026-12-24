## ৮.৯ সহজ ত্রিকোণমিতিক সমীকরণ

এতক্ষণ কোণ দেওয়া থাকত, তুমি অনুপাতের মান বের করতে। এবার কাজটি উল্টো: অনুপাতের একটি শর্ত দেওয়া থাকবে, কোণটি তোমাকে খুঁজতে হবে।

::: concept একই মান, একাধিক কোণ
ধরো, নাগরদোলার কেন্দ্র থেকে তোমার আসনের উচ্চতা ব্যাসার্ধের ঠিক অর্ধেক। তুমি তখন কোথায়? হয় **উঠছ**, নয় **নামছ** — একবার পুরো ঘুরতে এই উচ্চতা দুবার আসে।

ত্রিকোণমিতিক সমীকরণও তেমন। $\sin\theta=\dfrac12$ মানে শুধু $\theta=\dfrac{\pi}{6}$ নয়; $\sin\dfrac{5\pi}{6}$ এর মানও $\dfrac12$। কোন কোন কোণ উত্তরে থাকবে, তা ঠিক করে দেয় প্রশ্নে দেওয়া **ব্যবধি** (যেমন $0<\theta<2\pi$)।
:::

::: formula ত্রিকোণমিতিক সমীকরণ
যে সমীকরণে অজানা কোণটি ত্রিকোণমিতিক অনুপাতের ভেতরে থাকে এবং যা কোণের কেবল বিশেষ কিছু মানে সত্য হয়, তাকে **ত্রিকোণমিতিক সমীকরণ** বলে। প্রদত্ত ব্যবধির যেসব মান সমীকরণটিকে সিদ্ধ করে, সেগুলোই তার **সমাধান**।
:::

::: compare অভেদ বনাম সমীকরণ
| বৈশিষ্ট্য | অভেদ | সমীকরণ |
|---|---|---|
| কখন সত্য | দুই পক্ষ সংজ্ঞায়িত এমন সব $\theta$ এর জন্য | বিশেষ কিছু $\theta$ এর জন্য |
| উদাহরণ | $\sin^2\theta+\cos^2\theta=1$ | $\sin\theta+\cos\theta=\sqrt2$ |
| কাজ | প্রমাণ করা | সমাধান করা |
| ব্যবধি | লাগে না | উত্তর ব্যবধির ওপর নির্ভর করে |
:::

### অনুপাতের মান থেকে কোণ পড়া

সব সমীকরণ শেষে গিয়ে দাঁড়ায় $\sin\theta=k$, $\cos\theta=k$ বা $\tan\theta=k$ রূপে। তাই আগে এই শেষ ধাপটি শিখে নাও। এখানে $\alpha$ হলো এমন **সূক্ষ্মকোণ**, যার অনুপাতের মান $\lvert k\rvert$, অর্থাৎ চিহ্ন বাদ দিলে যা থাকে।

::: fig চিত্র: একই সূক্ষ্মকোণ $\alpha$ থেকে চার চতুর্ভাগে চারটি কোণ; প্রতি ঘরে লেখা অনুপাত ও তার বিপরীত অনুপাত ধনাত্মক
<svg viewBox="0 0 440 300" width="400" class="anim">
<line x1="35.0" y1="150.0" x2="405.0" y2="150.0" class="axis arrow"/>
<line x1="220.0" y1="285.0" x2="220.0" y2="15.0" class="axis arrow"/>
<text x="416.0" y="155.0" class="lbl" text-anchor="middle">X</text>
<text x="233.0" y="23.0" class="lbl" text-anchor="middle">Y</text>
<line x1="220.0" y1="150.0" x2="301.9" y2="92.6" class="arrow sA s1"/>
<text x="309.9" y="89.6" class="num b tA s1" text-anchor="start">α</text>
<text x="315.0" y="52.0" class="bn s1" text-anchor="middle">সব ধনাত্মক</text>
<path d="M 254.0 150.0 A 34 34 0 0 0 247.9 130.5" pathLength="1" class="arc draw s1"/>
<text x="264.8" y="139.9" class="lbl s1" text-anchor="middle">α</text>
<line x1="220.0" y1="150.0" x2="138.1" y2="92.6" class="arrow sB s2"/>
<text x="130.1" y="89.6" class="num b tB s2" text-anchor="end">π − α</text>
<text x="125.0" y="52.0" class="bn s2" text-anchor="middle">sin ধনাত্মক</text>
<path d="M 192.1 130.5 A 34 34 0 0 0 186.0 150.0" pathLength="1" class="arc draw s2"/>
<text x="175.2" y="139.9" class="lbl s2" text-anchor="middle">α</text>
<line x1="220.0" y1="150.0" x2="138.1" y2="207.4" class="arrow sC s3"/>
<text x="130.1" y="219.4" class="num b tC s3" text-anchor="end">π + α</text>
<text x="125.0" y="256.0" class="bn s3" text-anchor="middle">tan ধনাত্মক</text>
<path d="M 186.0 150.0 A 34 34 0 0 0 192.1 169.5" pathLength="1" class="arc draw s3"/>
<text x="175.2" y="168.1" class="lbl s3" text-anchor="middle">α</text>
<line x1="220.0" y1="150.0" x2="301.9" y2="207.4" class="arrow sD s4"/>
<text x="309.9" y="219.4" class="num b tD s4" text-anchor="start">2π − α</text>
<text x="315.0" y="256.0" class="bn s4" text-anchor="middle">cos ধনাত্মক</text>
<path d="M 247.9 169.5 A 34 34 0 0 0 254.0 150.0" pathLength="1" class="arc draw s4"/>
<text x="264.8" y="168.1" class="lbl s4" text-anchor="middle">α</text>
</svg>
:::

::: steps মান থেকে কোণ বের করার নিয়ম
1. **সূক্ষ্মকোণ $\alpha$ বের করো:** চিহ্ন বাদ দিয়ে আদর্শ কোণের ছক দেখো।
2. **চতুর্ভাগ বাছো:** অনুপাতের চিহ্ন যে দুটি চতুর্ভাগে মেলে, সে দুটি নাও।
3. **কোণ লেখো:** প্রথমে $\alpha$, দ্বিতীয়তে $\pi-\alpha$, তৃতীয়তে $\pi+\alpha$, চতুর্থে $2\pi-\alpha$।
4. **ব্যবধি মেলাও:** দেওয়া সীমার বাইরের কোণ বাদ দাও।
:::

::: formula $0$ থেকে $2\pi$ এর মধ্যে সমাধান
| সমীকরণ | $k>0$ হলে $\theta$ | $k<0$ হলে $\theta$ |
|---|---|---|
| $\sin\theta=k$ | $\alpha,\ \ \pi-\alpha$ | $\pi+\alpha,\ \ 2\pi-\alpha$ |
| $\cos\theta=k$ | $\alpha,\ \ 2\pi-\alpha$ | $\pi-\alpha,\ \ \pi+\alpha$ |
| $\tan\theta=k$ | $\alpha,\ \ \pi+\alpha$ | $\pi-\alpha,\ \ 2\pi-\alpha$ |

**শর্ত:** $\sin$ ও $\cos$ এর সারিতে $0<\lvert k\rvert<1$; $\tan$ এর সারিতে $k\neq0$ যেকোনো বাস্তব সংখ্যা।
:::

নিয়মটি কেন ঠিক? আগের অনুচ্ছেদের সূত্রগুলোই কারণ। যেমন $\cos(2\pi-\alpha)=\cos\alpha$, তাই $\alpha$ ও $2\pi-\alpha$ দুটিতেই $\cos$ এর মান এক। আবার $\tan(\pi+\alpha)=\tan\alpha$, তাই $\tan$ এর জোড়া হলো $\alpha$ ও $\pi+\alpha$।

$\sin\theta$ বা $\cos\theta$ এর মান $0$, $1$ বা $-1$ হলে প্রান্তিক রশ্মি অক্ষের ওপরে পড়ে; তখন নিচের ছক থেকে সরাসরি লেখো $(0\le\theta\le2\pi)$:

| সমীকরণ | মান $0$ | মান $1$ | মান $-1$ |
|---|---|---|---|
| $\sin\theta$ | $0,\ \pi,\ 2\pi$ | $\dfrac{\pi}{2}$ | $\dfrac{3\pi}{2}$ |
| $\cos\theta$ | $\dfrac{\pi}{2},\ \dfrac{3\pi}{2}$ | $0,\ 2\pi$ | $\pi$ |

আর $\tan\theta=0$ হলে $\sin\theta=0$, তাই $\theta=0,\ \pi,\ 2\pi$। $\tan\theta=\pm1$ এর জন্য আলাদা নিয়ম লাগে না; $\alpha=\dfrac{\pi}{4}$ নিয়ে আগের ছকটিই খাটাও।

::: warn ঋণাত্মক কোণকে উত্তর ভেবো না
$\tan\theta=-\sqrt3$ দেখে অনেকে $\theta=-\dfrac{\pi}{3}$ লিখে থেমে যায়। কোণটি সমীকরণ সিদ্ধ করে ঠিকই, কিন্তু $0<\theta<2\pi$ ব্যবধিতে নেই। $\alpha$ সব সময় ধনাত্মক সূক্ষ্মকোণ ধরো, চিহ্নটি কাজে লাগাও শুধু চতুর্ভাগ বাছতে।
:::

::: example অতিরিক্ত উদাহরণ: $\sin\theta$ এর মান ঋণাত্মক
$\sin\theta=-\dfrac12$ এবং $0<\theta<2\pi$ হলে $\theta$ এর মান নির্ণয় করো।

::: sol
**সূক্ষ্মকোণ:** $\sin\alpha=\dfrac12=\sin\dfrac{\pi}{6}$, তাই $\alpha=\dfrac{\pi}{6}$।

**চতুর্ভাগ:** $\sin\theta$ ঋণাত্মক, তাই $\theta$ তৃতীয় বা চতুর্থ চতুর্ভাগে।

তৃতীয় চতুর্ভাগে $\theta=\pi+\dfrac{\pi}{6}=\dfrac{7\pi}{6}$

চতুর্থ চতুর্ভাগে $\theta=2\pi-\dfrac{\pi}{6}=\dfrac{11\pi}{6}$

দুটি মানই $0<\theta<2\pi$ মেনে চলে।

**উত্তর:** $\theta=\dfrac{7\pi}{6},\ \dfrac{11\pi}{6}$
:::
:::

::: example উদাহরণ ২৬
$\tan\theta=-\sqrt3$ এবং $\dfrac{\pi}{2}<\theta<2\pi$ হলে $\theta$ এর মান কত?

::: sol
**সূক্ষ্মকোণ:** $\tan\alpha=\sqrt3=\tan\dfrac{\pi}{3}$, তাই $\alpha=\dfrac{\pi}{3}$।

**চতুর্ভাগ:** $\tan\theta$ ঋণাত্মক, তাই $\theta$ দ্বিতীয় বা চতুর্থ চতুর্ভাগে।

::: fig চিত্র: $\tan\theta=-\sqrt3$ এর দুটি কোণ; দুই রশ্মি একই সরলরেখার দুই দিক
<svg viewBox="0 0 340 260" width="320" class="anim">
<line x1="30.0" y1="130.0" x2="310.0" y2="130.0" class="axis arrow"/>
<line x1="170.0" y1="245.0" x2="170.0" y2="15.0" class="axis arrow"/>
<text x="321.0" y="135.0" class="lbl" text-anchor="middle">X</text>
<text x="183.0" y="23.0" class="lbl" text-anchor="middle">Y</text>
<line x1="170.0" y1="130.0" x2="117.5" y2="39.1" class="arrow sA s1"/>
<path d="M 196.0 130.0 A 26 26 0 0 0 157.0 107.5" pathLength="1" class="draw s2 sA"/>
<text x="108.5" y="45.1" class="num b tA s2" text-anchor="end">θ = 2π/3</text>
<line x1="170.0" y1="130.0" x2="222.5" y2="220.9" class="arrow sB s3"/>
<path d="M 214.0 130.0 A 44 44 0 1 0 192.0 168.1" pathLength="1" class="draw s4 sB"/>
<text x="231.5" y="220.9" class="num b tB s4" text-anchor="start">θ = 5π/3</text>
<path d="M 140.0 78.0 A 60 60 0 0 0 110.0 130.0" pathLength="1" class="arc draw s2"/>
<text x="101.0" y="96.0" class="num s2" text-anchor="middle">π/3</text>
<path d="M 200.0 182.0 A 60 60 0 0 0 230.0 130.0" pathLength="1" class="arc draw s4"/>
<text x="239.0" y="174.0" class="num s4" text-anchor="middle">π/3</text>
</svg>
:::

দ্বিতীয় চতুর্ভাগে,

$$\begin{aligned}
\tan\theta &= -\sqrt3=-\tan\frac{\pi}{3}\\[9pt]
&=\tan\left(\pi-\frac{\pi}{3}\right)=\tan\frac{2\pi}{3}\\[9pt]
\therefore\ \theta&=\frac{2\pi}{3}
\end{aligned}$$

চতুর্থ চতুর্ভাগে,

$$\begin{aligned}
\tan\theta &= -\sqrt3=-\tan\frac{\pi}{3}\\[9pt]
&=\tan\left(2\pi-\frac{\pi}{3}\right)=\tan\frac{5\pi}{3}\\[9pt]
\therefore\ \theta&=\frac{5\pi}{3}
\end{aligned}$$

**ব্যবধি:** $\dfrac{2\pi}{3}$ ও $\dfrac{5\pi}{3}$ দুটিই $\dfrac{\pi}{2}$ এর চেয়ে বড়ো ও $2\pi$ এর চেয়ে ছোটো, তাই দুটিই গ্রহণযোগ্য।

**উত্তর:** $\theta=\dfrac{2\pi}{3},\ \dfrac{5\pi}{3}$
:::
:::

::: tip ব্যবধি বদলালে উত্তরও বদলায়
উদাহরণ ২৬-এ ব্যবধিটি $\dfrac{\pi}{2}<\theta<\pi$ হলে উত্তর হতো শুধু $\dfrac{2\pi}{3}$; আর $\pi<\theta<\dfrac{3\pi}{2}$ হলে কোনো সমাধানই থাকত না। তাই প্রশ্ন পড়ার সময়ই ব্যবধির নিচে দাগ দিয়ে রাখো।
:::
