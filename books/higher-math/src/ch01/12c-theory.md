### কাজের সমাধান

ভগ্নাংশ আকারের ফাংশনে কৌশল একটাই: আড়গুণ করো, $x$ যুক্ত সব পদ এক পাশে আনো, তারপর $x$ সাধারণ নিয়ে ভাগ করো।

::: task কাজ (ক) (পাঠ্যবই পৃষ্ঠা ৩০)
নিচের প্রতিটি এক-এক ফাংশনের জন্য $f^{-1}$ নির্ণয় করো, যদি বিদ্যমান হয়।

(১) $f(x)=\dfrac{3}{x-1},\ x\neq1$&emsp; (২) $f(x)=\dfrac{2x}{x-2},\ x\neq2$&emsp; (৩) $f:x\to\dfrac{2x+3}{2x-1},\ x\neq\dfrac12$

::: sol
প্রতিটি ফাংশন এক-এক দেওয়া আছে, আর কোডোমেন হিসেবে রেঞ্জকে নিলে সার্বিকও। তাই তিনটিরই $f^{-1}$ বিদ্যমান।

**(১)** ধরি, $y=\dfrac{3}{x-1}$। তাহলে

$$\begin{aligned}
y(x-1) &= 3 \\
xy-y &= 3 \\
xy &= y+3 \\
x &= \frac{y+3}{y},\quad y\neq0
\end{aligned}$$

$\therefore f^{-1}(x)=\dfrac{x+3}{x},\ x\neq0$

যাচাই: $f(4)=\dfrac{3}{3}=1$ এবং $f^{-1}(1)=\dfrac{1+3}{1}=4$, মিলেছে।

**(২)** ধরি, $y=\dfrac{2x}{x-2}$। তাহলে

$$\begin{aligned}
y(x-2) &= 2x \\
xy-2y &= 2x \\
xy-2x &= 2y \\
x(y-2) &= 2y \\
x &= \frac{2y}{y-2},\quad y\neq2
\end{aligned}$$

$\therefore f^{-1}(x)=\dfrac{2x}{x-2},\ x\neq2$

লক্ষ করো, এখানে $f^{-1}$ আর $f$ একই ফাংশন। যেমন $f(3)=6$ এবং $f(6)=\dfrac{12}{4}=3$।

**(৩)** ধরি, $y=\dfrac{2x+3}{2x-1}$। তাহলে

$$\begin{aligned}
y(2x-1) &= 2x+3 \\
2xy-y &= 2x+3 \\
2xy-2x &= y+3 \\
2x(y-1) &= y+3 \\
x &= \frac{y+3}{2(y-1)},\quad y\neq1
\end{aligned}$$

$\therefore f^{-1}(x)=\dfrac{x+3}{2(x-1)},\ x\neq1$

যাচাই: $f(1)=\dfrac{5}{1}=5$ এবং $f^{-1}(5)=\dfrac{8}{2\times4}=1$, মিলেছে।

**উত্তর:** (১) $\dfrac{x+3}{x},\ x\neq0$&emsp; (২) $\dfrac{2x}{x-2},\ x\neq2$&emsp; (৩) $\dfrac{x+3}{2(x-1)},\ x\neq1$
:::
:::

::: tip উত্তর মেলানোর শর্টকাট
$f(x)=\dfrac{ax+b}{cx+d}$ (যেখানে $ad\neq bc$) হলে

$$f^{-1}(x)=\frac{-dx+b}{cx-a}$$

অর্থাৎ $a$ ও $d$ জায়গা বদলায় এবং দুটিরই চিহ্ন পাল্টায়; $b$, $c$ যেমন ছিল তেমনই থাকে। (৩) এ $a=2,\ b=3,\ c=2,\ d=-1$, তাই $f^{-1}(x)=\dfrac{x+3}{2x-2}$। পরীক্ষার খাতায় পুরো ধাপ দেখাবে; সূত্রটি শুধু মিলিয়ে দেখার জন্য।
:::

::: task কাজ (খ) (পাঠ্যবই পৃষ্ঠা ৩০)
$f(x)=\dfrac{4x-9}{x-2},\ x\neq2$ ফাংশনের $f^{-1}$ বিদ্যমান হলে —

(১) $f^{-1}(-1)$ এবং $f^{-1}(1)$ নির্ণয় করো।  
(২) $x$ এর মান নির্ণয় করো, যেন $4f^{-1}(x)=x$ হয়।

::: sol
আগে $f^{-1}(x)$ বের করি। ধরি, $y=\dfrac{4x-9}{x-2}$। তাহলে

$$\begin{aligned}
y(x-2) &= 4x-9 \\
xy-2y &= 4x-9 \\
xy-4x &= 2y-9 \\
x(y-4) &= 2y-9 \\
x &= \frac{2y-9}{y-4},\quad y\neq4
\end{aligned}$$

$\therefore f^{-1}(x)=\dfrac{2x-9}{x-4},\ x\neq4$

**(১)** সূত্রে $x=-1$ ও $x=1$ বসিয়ে,
$$f^{-1}(-1)=\frac{2(-1)-9}{-1-4}=\frac{-11}{-5}=\frac{11}{5}$$
$$f^{-1}(1)=\frac{2(1)-9}{1-4}=\frac{-7}{-3}=\frac73$$

**(২)** $4f^{-1}(x)=x$ থেকে

$$\begin{aligned}
\frac{4(2x-9)}{x-4} &= x \\
8x-36 &= x(x-4) \\
8x-36 &= x^2-4x \\
x^2-12x+36 &= 0 \\
(x-6)^2 &= 0 \\
x &= 6
\end{aligned}$$

$x=6\neq4$, তাই মানটি গ্রহণযোগ্য। যাচাই: $f^{-1}(6)=\dfrac{12-9}{6-4}=\dfrac32$ এবং $4\times\dfrac32=6$।

**উত্তর:** (১) $f^{-1}(-1)=\dfrac{11}{5}$, $f^{-1}(1)=\dfrac73$&emsp; (২) $x=6$
:::
:::

::: task কাজ (গ) (পাঠ্যবই পৃষ্ঠা ৩০)
$f(x)=\dfrac{2x+2}{x-1},\ x\neq1$ ফাংশনের $f^{-1}$ বিদ্যমান হলে —

(১) $f^{-1}(3)$ নির্ণয় করো।  
(২) $f^{-1}(p)=kp$ হলে $k$ কে $p$ এর মাধ্যমে প্রকাশ করো।

::: sol
ধরি, $y=\dfrac{2x+2}{x-1}$। তাহলে

$$\begin{aligned}
y(x-1) &= 2x+2 \\
xy-y &= 2x+2 \\
xy-2x &= y+2 \\
x(y-2) &= y+2 \\
x &= \frac{y+2}{y-2},\quad y\neq2
\end{aligned}$$

$\therefore f^{-1}(x)=\dfrac{x+2}{x-2},\ x\neq2$

**(১)** $f^{-1}(3)=\dfrac{3+2}{3-2}=5$। যাচাই: $f(5)=\dfrac{12}{4}=3$।

**(২)** $f^{-1}(p)=\dfrac{p+2}{p-2}$ এবং দেওয়া আছে $f^{-1}(p)=kp$। তাহলে

$$\begin{aligned}
kp &= \frac{p+2}{p-2} \\
k &= \frac{p+2}{p(p-2)}
\end{aligned}$$

এখানে $p\neq2$ (কারণ $f^{-1}(2)$ সংজ্ঞায়িত নয়) এবং $p\neq0$। $p=0$ হলে বামপক্ষ $kp=0$, অথচ $f^{-1}(0)=-1$; তাই তখন কোনো $k$ নেই।

**উত্তর:** (১) $5$&emsp; (২) $k=\dfrac{p+2}{p(p-2)},\ p\neq0,2$
:::
:::

::: task কাজ (ঘ) (পাঠ্যবই পৃষ্ঠা ৩০)
প্রতিটি ক্ষেত্রে $F$ ফাংশন কি না নির্ণয় করো। ফাংশন হলে ডোমেন, রেঞ্জ এবং এক-এক কি না তা-ও নির্ণয় করো।

(১) $F=\{(x,y)\in\mathbb{R}^2:y=x\}$&emsp; (২) $F=\{(x,y)\in\mathbb{R}^2:y=x^2\}$

(৩) $F=\{(x,y)\in\mathbb{R}^2:y^2=x\}$&emsp; (৪) $F=\{(x,y)\in\mathbb{R}^2:y=\sqrt{x}\}$

::: sol
পরীক্ষা দুটি আলাদা। একটি $x$ এর জন্য একাধিক $y$ পেলে $F$ *ফাংশনই নয়*; একটি $y$ এর জন্য একাধিক $x$ পেলে ফাংশনটি *এক-এক নয়*।

::: fig চিত্র: চারটি অন্বয়ের লেখচিত্র; কমলা রেখা দেখাচ্ছে কোথায় পরীক্ষা ব্যর্থ হয়
<svg viewBox="0 0 470 420" width="460" class="anim">
<line x1="29.2" y1="95" x2="200.8" y2="95" class="axis arrow s1"/>
<line x1="115" y1="165.2" x2="115" y2="17" class="axis arrow s1"/>
<text x="196.8" y="86" class="lbl s1" text-anchor="middle">X</text>
<text x="103" y="25" class="lbl s1" text-anchor="middle">Y</text>
<path d="M 52.6 157.4 L 177.4 32.6" pathLength="1" class="draw sA thick s2"/>
<text x="129" y="13" class="bn b s2">(১) <tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan></text>
<text x="115" y="187" class="bn tC s3" text-anchor="middle">ফাংশন, এক-এক</text>
<line x1="264.2" y1="95" x2="435.8" y2="95" class="axis arrow s4"/>
<line x1="350" y1="165.2" x2="350" y2="17" class="axis arrow s4"/>
<text x="431.8" y="86" class="lbl s4" text-anchor="middle">X</text>
<text x="338" y="25" class="lbl s4" text-anchor="middle">Y</text>
<path d="M 308.4 28.4 L 310.5 34.9 L 312.6 41.1 L 314.6 46.9 L 316.7 52.4 L 318.8 57.6 L 320.9 62.4 L 323.0 66.9 L 325.0 71.0 L 327.1 74.9 L 329.2 78.4 L 331.3 81.5 L 333.4 84.4 L 335.4 86.8 L 337.5 89.0 L 339.6 90.8 L 341.7 92.3 L 343.8 93.5 L 345.8 94.3 L 347.9 94.8 L 350.0 95.0 L 352.1 94.8 L 354.2 94.3 L 356.2 93.5 L 358.3 92.3 L 360.4 90.8 L 362.5 89.0 L 364.6 86.8 L 366.6 84.4 L 368.7 81.5 L 370.8 78.4 L 372.9 74.9 L 375.0 71.0 L 377.0 66.9 L 379.1 62.4 L 381.2 57.6 L 383.3 52.4 L 385.4 46.9 L 387.4 41.1 L 389.5 34.9 L 391.6 28.4" pathLength="1" class="draw sA thick s5"/>
<line x1="282.4" y1="69" x2="417.6" y2="69" class="hl dash s6"/>
<circle cx="324" cy="69" r="4" class="dot s6"/>
<circle cx="376" cy="69" r="4" class="dot s6"/>
<text x="316" y="84" class="num small s6" text-anchor="end">(−1, 1)</text>
<text x="384" y="84" class="num small s6" text-anchor="start">(1, 1)</text>
<text x="364" y="13" class="bn b s5">(২) <tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan>²</text>
<text x="350" y="187" class="bn tA s6" text-anchor="middle">ফাংশন, এক-এক নয়</text>
<line x1="29.2" y1="305" x2="200.8" y2="305" class="axis arrow s7"/>
<line x1="115" y1="375.2" x2="115" y2="227" class="axis arrow s7"/>
<text x="196.8" y="296" class="lbl s7" text-anchor="middle">X</text>
<text x="103" y="235" class="lbl s7" text-anchor="middle">Y</text>
<path d="M 190.1 260.8 L 182.8 263.0 L 175.9 265.2 L 169.3 267.4 L 163.1 269.6 L 157.3 271.9 L 151.8 274.1 L 146.7 276.3 L 142.1 278.5 L 137.7 280.7 L 133.8 282.9 L 130.2 285.1 L 127.0 287.3 L 124.2 289.5 L 121.8 291.7 L 119.7 293.9 L 118.0 296.2 L 116.7 298.4 L 115.8 300.6 L 115.2 302.8 L 115.0 305.0 L 115.2 307.2 L 115.8 309.4 L 116.7 311.6 L 118.0 313.8 L 119.7 316.1 L 121.8 318.3 L 124.2 320.5 L 127.0 322.7 L 130.2 324.9 L 133.8 327.1 L 137.7 329.3 L 142.1 331.5 L 146.7 333.7 L 151.8 335.9 L 157.3 338.1 L 163.1 340.4 L 169.3 342.6 L 175.9 344.8 L 182.8 347.0 L 190.1 349.2" pathLength="1" class="draw sA thick s8"/>
<line x1="141" y1="245.2" x2="141" y2="364.8" class="hl dash s9"/>
<circle cx="141" cy="279" r="4" class="dot s9"/>
<circle cx="141" cy="331" r="4" class="dot s9"/>
<text x="149" y="296" class="num small s9">(1, 1)</text>
<text x="149" y="323" class="num small s9">(1, −1)</text>
<text x="129" y="223" class="bn b s8">(৩) <tspan class="lbl">y</tspan>² = <tspan class="lbl">x</tspan></text>
<text x="115" y="397" class="bn tB s9" text-anchor="middle">ফাংশন নয়</text>
<line x1="264.2" y1="305" x2="435.8" y2="305" class="axis arrow s10"/>
<line x1="350" y1="375.2" x2="350" y2="227" class="axis arrow s10"/>
<text x="431.8" y="296" class="lbl s10" text-anchor="middle">X</text>
<text x="338" y="235" class="lbl s10" text-anchor="middle">Y</text>
<path d="M 350.0 305.0 L 350.1 303.5 L 350.3 302.1 L 350.8 300.6 L 351.3 299.1 L 352.1 297.6 L 353.0 296.2 L 354.1 294.7 L 355.3 293.2 L 356.8 291.7 L 358.3 290.3 L 360.1 288.8 L 362.0 287.3 L 364.1 285.8 L 366.4 284.4 L 368.8 282.9 L 371.4 281.4 L 374.1 280.0 L 377.1 278.5 L 380.1 277.0 L 383.4 275.5 L 386.8 274.1 L 390.4 272.6 L 394.2 271.1 L 398.1 269.6 L 402.2 268.2 L 406.4 266.7 L 410.9 265.2 L 415.5 263.7 L 420.2 262.3 L 425.1 260.8" pathLength="1" class="draw sA thick s11"/>
<text x="364" y="223" class="bn b s11">(৪) <tspan class="lbl">y</tspan> = √<tspan class="lbl">x</tspan></text>
<text x="350" y="397" class="bn tC s12" text-anchor="middle">ফাংশন, এক-এক</text>
</svg>
:::

**(১)** প্রতি $x\in\mathbb{R}$ এর জন্য $y=x$ একটিই। তাই $F$ ফাংশন। যেকোনো বাস্তব $x$ বসানো যায় এবং যেকোনো বাস্তব $y$ পাওয়া যায়: ডোম $F=\mathbb{R}$, রেঞ্জ $F=\mathbb{R}$। $F(a)=F(b)$ হলে $a=b$, তাই $F$ এক-এক।

**(২)** প্রতি $x\in\mathbb{R}$ এর জন্য $x^2$ একটিই। তাই $F$ ফাংশন, ডোম $F=\mathbb{R}$। $x^2\geq0$, আর প্রতি $y\geq0$ এর জন্য $x=\sqrt{y}$ নিলে $x^2=y$; তাই রেঞ্জ $F=\{y\in\mathbb{R}:y\geq0\}$। $F(-1)=F(1)=1$, তাই $F$ এক-এক নয়।

**(৩)** $x=1$ হলে $y^2=1$, অর্থাৎ $y=1$ অথবা $y=-1$। $(1,1)\in F$ এবং $(1,-1)\in F$, একই প্রথম অংশের দুটি ভিন্ন দ্বিতীয় অংশ। তাই $F$ ফাংশন নয়।

**(৪)** $\sqrt{x}$ বাস্তব হতে হলে $x\geq0$, আর $\sqrt{x}$ বলতে শুধু অঋণাত্মক বর্গমূলটি বোঝায়। তাই প্রতি $x\geq0$ এর জন্য $y$ একটিই এবং $F$ ফাংশন। ডোম $F=\{x\in\mathbb{R}:x\geq0\}$। $y\geq0$ এবং প্রতি $y\geq0$ এর জন্য $x=y^2$ নিলে $\sqrt{x}=y$, তাই রেঞ্জ $F=\{y\in\mathbb{R}:y\geq0\}$। $\sqrt{a}=\sqrt{b}$ হলে বর্গ করে $a=b$, তাই $F$ এক-এক।

**উত্তর:**

| $F$ | ফাংশন? | ডোমেন | রেঞ্জ | এক-এক? |
|---|---|---|---|---|
| (১) $y=x$ | হ্যাঁ | $\mathbb{R}$ | $\mathbb{R}$ | হ্যাঁ |
| (২) $y=x^2$ | হ্যাঁ | $\mathbb{R}$ | $\{y:y\geq0\}$ | না |
| (৩) $y^2=x$ | না | — | — | — |
| (৪) $y=\sqrt{x}$ | হ্যাঁ | $\{x:x\geq0\}$ | $\{y:y\geq0\}$ | হ্যাঁ |
:::
:::

::: task কাজ (ঙ) (পাঠ্যবই পৃষ্ঠা ৩০)
$f:\{-2,-1,0,1,2\}\to\{-8,-1,0,1,8\}$ ফাংশনটি $f(x)=x^3$ দ্বারা সংজ্ঞায়িত হলে দেখাও যে, $f$ এক-এক এবং সার্বিক।

::: sol
ডোমেনে মাত্র পাঁচটি সদস্য, তাই সবগুলোর প্রতিবিম্ব বের করি:

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $f(x)=x^3$ | $-8$ | $-1$ | $0$ | $1$ | $8$ |

::: fig চিত্র: $f(x)=x^3$ — প্রত্যেক উপাদানে ঠিক একটি তীর
<svg viewBox="0 0 300 200" width="290" class="anim">
<ellipse cx="70" cy="108" rx="30" ry="82" class="fillA sA s1"/>
<ellipse cx="230" cy="108" rx="30" ry="82" class="fillC sC s1"/>
<text x="70" y="18" class="lbl s1" text-anchor="middle">A</text>
<text x="230" y="18" class="lbl s1" text-anchor="middle">B</text>
<text x="150" y="18" class="lbl s1" text-anchor="middle">f</text>
<text x="70" y="57" class="num s1" text-anchor="middle">−2</text>
<text x="70" y="85" class="num s1" text-anchor="middle">−1</text>
<text x="70" y="113" class="num s1" text-anchor="middle">0</text>
<text x="70" y="141" class="num s1" text-anchor="middle">1</text>
<text x="70" y="169" class="num s1" text-anchor="middle">2</text>
<text x="230" y="57" class="num s1" text-anchor="middle">−8</text>
<text x="230" y="85" class="num s1" text-anchor="middle">−1</text>
<text x="230" y="113" class="num s1" text-anchor="middle">0</text>
<text x="230" y="141" class="num s1" text-anchor="middle">1</text>
<text x="230" y="169" class="num s1" text-anchor="middle">8</text>
<line x1="83" y1="52" x2="215" y2="52" class="arrow aux s2"/>
<line x1="83" y1="80" x2="215" y2="80" class="arrow aux s3"/>
<line x1="83" y1="108" x2="215" y2="108" class="arrow aux s4"/>
<line x1="83" y1="136" x2="215" y2="136" class="arrow aux s5"/>
<line x1="83" y1="164" x2="215" y2="164" class="arrow aux s6"/>
</svg>
:::

**এক-এক:** পাঁচটি প্রতিবিম্ব $-8,-1,0,1,8$ পরস্পর ভিন্ন। অর্থাৎ $x_1\neq x_2$ হলে $f(x_1)\neq f(x_2)$। তাই $f$ এক-এক।

**সার্বিক:** রেঞ্জ $f=\{-8,-1,0,1,8\}$, যা কোডোমেনের সমান। তাই $f$ সার্বিক।

$\therefore f$ এক-এক এবং সার্বিক। **(দেখানো হলো)**
:::
:::

::: task কাজ (চ) (পাঠ্যবই পৃষ্ঠা ৩০)
$f:\{1,2,3,4\}\to\mathbb{R}$ ফাংশনটি $f(x)=2x+1$ দ্বারা সংজ্ঞায়িত। দেখাও যে, $f$ এক-এক ফাংশন কিন্তু সার্বিক ফাংশন নয়।

::: sol
**এক-এক:** ধরি, $a,b\in\{1,2,3,4\}$ এবং $f(a)=f(b)$। তাহলে $2a+1=2b+1$ বা, $2a=2b$ বা, $a=b$। তাই $f$ এক-এক।

**সার্বিক নয়:** $f(1)=3,\ f(2)=5,\ f(3)=7,\ f(4)=9$।

$\therefore$ রেঞ্জ $f=\{3,5,7,9\}\neq\mathbb{R}$

যেমন $4\in\mathbb{R}$, কিন্তু $2x+1=4$ হলে $x=\dfrac32\notin\{1,2,3,4\}$। অর্থাৎ $4$ কারও প্রতিবিম্ব নয়। তাই $f$ সার্বিক নয়। **(দেখানো হলো)**

::: fig চিত্র: $\mathbb{R}$ এর অসংখ্য সদস্যের মধ্যে মাত্র চারটি তীর পায়; $4$, $6$ বাদ পড়ে
<svg viewBox="0 0 300 240" width="290" class="anim">
<ellipse cx="70" cy="128" rx="32" ry="103" class="fillA sA s1"/>
<ellipse cx="230" cy="128" rx="32" ry="103" class="fillC sC s1"/>
<text x="70" y="17" class="lbl s1" text-anchor="middle">A</text>
<text x="230" y="17" class="lbl s1" text-anchor="middle">R</text>
<text x="150" y="17" class="lbl s1" text-anchor="middle">f</text>
<text x="70" y="94" class="num s1" text-anchor="middle">1</text>
<text x="70" y="120" class="num s1" text-anchor="middle">2</text>
<text x="70" y="146" class="num s1" text-anchor="middle">3</text>
<text x="70" y="172" class="num s1" text-anchor="middle">4</text>
<text x="230" y="55" class="num s1" text-anchor="middle">3</text>
<text x="230" y="81" class="num tB b s1" text-anchor="middle">4</text>
<text x="230" y="107" class="num s1" text-anchor="middle">5</text>
<text x="230" y="133" class="num tB b s1" text-anchor="middle">6</text>
<text x="230" y="159" class="num s1" text-anchor="middle">7</text>
<text x="230" y="185" class="num s1" text-anchor="middle">9</text>
<text x="230" y="211" class="num s1" text-anchor="middle">⋮</text>
<line x1="83" y1="89" x2="215" y2="50" class="arrow aux s2"/>
<line x1="83" y1="115" x2="215" y2="102" class="arrow aux s3"/>
<line x1="83" y1="141" x2="215" y2="154" class="arrow aux s4"/>
<line x1="83" y1="167" x2="215" y2="180" class="arrow aux s5"/>
</svg>
:::
:::
:::
