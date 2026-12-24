## অনুশীলনী ১.২

::: tip এই অনুশীলনীতে যা যা লাগবে
- **ডোমেন ও রেঞ্জ:** অন্বয় $S$ এর জোড়গুলোর প্রথম অংশকের সেট হলো ডোম $S$, আর দ্বিতীয় অংশকের সেট হলো রেঞ্জ $S$।
- **বিপরীত অন্বয়:** $S^{-1}=\{(y,x):(x,y)\in S\}$, অর্থাৎ $S$ এর প্রতিটি জোড়ের দুই অংশক অদলবদল করলে $S^{-1}$ পাওয়া যায়।
- **ফাংশন কিনা:** ভিন্ন ভিন্ন ক্রমজোড়ের প্রথম অংশক ভিন্ন হলে তবেই অন্বয়টি ফাংশন। লেখচিত্রে: কোনো উল্লম্ব রেখা একে একের বেশি বিন্দুতে ছেদ করবে না।
- **এক-এক:** $f(x_1)=f(x_2)$ হলে যদি $x_1=x_2$ হয়, তবে $f$ এক-এক।
- **সার্বিক:** রেঞ্জ $f$ = কোডোমেন হলে $f$ সার্বিক। $f$ এক-এক ও সার্বিক হলে $f^{-1}$ ফাংশন হয়।
- **বর্গমূল:** $\sqrt{\phantom{x}}$ চিহ্ন সবসময় অঋণাত্মক মান বোঝায়; তাই $\sqrt{a^2}=\lvert a\rvert$।
- **বৃত্ত:** $x^2+y^2=r^2$ এর লেখচিত্র একটি বৃত্ত, কেন্দ্র $(0,0)$, ব্যাসার্ধ $r$।
:::

::: q ১
যদি $F(x)=\sqrt{x-1}$ হয় তবে $F(10)=$ কত?

(ক) $9$  (খ) $3$  (গ) $-3$  (ঘ) $\sqrt{10}$
:::
::: sol
$x$ এর জায়গায় $10$ বসাও:

$$F(10)=\sqrt{10-1}=\sqrt{9}=3$$

$\sqrt{9}$ মানে $9$ এর অঋণাত্মক বর্গমূল, তাই $-3$ হবে না।

**উত্তর:** (খ)
:::

::: q ২
$S=\{(x,y):x^2+y^2-25=0$ এবং $x\ge 0\}$ হলে,

(i) অন্বয়টি ফাংশন নয়।

(ii) অন্বয়টির লেখচিত্র একটি অর্ধবৃত্ত।

(iii) অন্বয়টির লেখচিত্র $x$ অক্ষের উপর অর্ধতলে থাকবে।

নিচের কোনটি সঠিক?

(ক) $i, ii$  (খ) $i, iii$  (গ) $ii, iii$  (ঘ) $i, ii$ ও $iii$
:::
::: sol
$x^2+y^2-25=0$ বা, $x^2+y^2=5^2$; এটি $(0,0)$ কেন্দ্র ও $5$ ব্যাসার্ধের বৃত্ত। $x\ge 0$ শর্তে তার শুধু $y$ অক্ষের ডান দিকের অর্ধেক (অক্ষের উপরের দুই প্রান্তবিন্দুসহ) থাকে।

::: fig চিত্র: $x^2+y^2=25,\ x\ge 0$ — ডান দিকের অর্ধবৃত্ত; $x=3$ রেখা একে দুই বিন্দুতে ছেদ করে
<svg viewBox="0 0 265 310" width="285" class="anim">
<line x1="26" y1="28" x2="26" y2="292" class="grid"/>
<line x1="48" y1="28" x2="48" y2="292" class="grid"/>
<line x1="70" y1="28" x2="70" y2="292" class="grid"/>
<line x1="92" y1="28" x2="92" y2="292" class="grid"/>
<line x1="114" y1="28" x2="114" y2="292" class="grid"/>
<line x1="136" y1="28" x2="136" y2="292" class="grid"/>
<line x1="158" y1="28" x2="158" y2="292" class="grid"/>
<line x1="180" y1="28" x2="180" y2="292" class="grid"/>
<line x1="202" y1="28" x2="202" y2="292" class="grid"/>
<line x1="224" y1="28" x2="224" y2="292" class="grid"/>
<line x1="26" y1="292" x2="224" y2="292" class="grid"/>
<line x1="26" y1="270" x2="224" y2="270" class="grid"/>
<line x1="26" y1="248" x2="224" y2="248" class="grid"/>
<line x1="26" y1="226" x2="224" y2="226" class="grid"/>
<line x1="26" y1="204" x2="224" y2="204" class="grid"/>
<line x1="26" y1="182" x2="224" y2="182" class="grid"/>
<line x1="26" y1="160" x2="224" y2="160" class="grid"/>
<line x1="26" y1="138" x2="224" y2="138" class="grid"/>
<line x1="26" y1="116" x2="224" y2="116" class="grid"/>
<line x1="26" y1="94" x2="224" y2="94" class="grid"/>
<line x1="26" y1="72" x2="224" y2="72" class="grid"/>
<line x1="26" y1="50" x2="224" y2="50" class="grid"/>
<line x1="26" y1="28" x2="224" y2="28" class="grid"/>
<line x1="20" y1="160" x2="238" y2="160" class="axis arrow"/>
<line x1="70" y1="298" x2="70" y2="14" class="axis arrow"/>
<text x="242" y="165" class="lbl">X</text>
<text x="62" y="18" class="lbl" text-anchor="end">Y</text>
<text x="63" y="176" class="lbl" text-anchor="end">O</text>
<path d="M 70 50 A 110 110 0 0 1 70 270" pathLength="1" class="thick sA draw s1"/>
<circle cx="70" cy="50" r="3" class="dot s2"/>
<text x="62" y="64" class="num small s2" text-anchor="end">(0, 5)</text>
<circle cx="180" cy="160" r="3" class="dot s2"/>
<text x="186" y="153" class="num small s2" text-anchor="start">(5, 0)</text>
<circle cx="70" cy="270" r="3" class="dot s2"/>
<text x="62" y="272" class="num small s2" text-anchor="end">(0, −5)</text>
<line x1="136" y1="36.8" x2="136" y2="283.2" class="hl dash s3"/>
<text x="142" y="43.4" class="num small tB s3" text-anchor="start">x = 3</text>
<circle cx="136" cy="72" r="3.5" class="dot s4"/>
<text x="144" y="66" class="num small s4" text-anchor="start">(3, 4)</text>
<circle cx="136" cy="248" r="3.5" class="dot s4"/>
<text x="144" y="264" class="num small s4" text-anchor="start">(3, −4)</text>
</svg>
:::

- **(i) সত্য।** $x=3$ হলে $y^2=25-9=16$, অর্থাৎ $y=\pm 4$। তাই $(3,4)$ ও $(3,-4)$ দুটিই $S$ এ আছে। একই প্রথম অংশকের দুটি জোড় থাকায় $S$ ফাংশন নয়।
- **(ii) সত্য।** লেখচিত্রটি বৃত্তের ডান অর্ধেক, অর্থাৎ একটি অর্ধবৃত্ত।
- **(iii) মিথ্যা।** $(3,-4)\in S$ বিন্দুটি $x$ অক্ষের নিচে। শর্তটি $x\ge 0$, $y\ge 0$ নয়; তাই লেখচিত্র $y$ অক্ষের ডান অর্ধতলে থাকে, $x$ অক্ষের উপরের অর্ধতলে নয়।

সুতরাং (i) ও (ii) সঠিক।

**উত্তর:** (ক)
:::

::: q ৩
$F(x)=\sqrt{x-1}=2$ হলে $x$ এর মান কত?

(ক) $5$  (খ) $24$  (গ) $25$  (ঘ) $26$
:::
::: sol
$$\begin{aligned}
\sqrt{x-1} &= 2 \\
x-1 &= 4 \qquad [\text{উভয়পক্ষকে বর্গ করে}] \\
x &= 5
\end{aligned}$$

**যাচাই:** $F(5)=\sqrt{5-1}=\sqrt4=2$, মিলেছে।

**উত্তর:** (ক)
:::

::: q ৪
(i) নিচে প্রদত্ত $S$ অন্বয়গুলোর ডোমেন, রেঞ্জ ও বিপরীত অন্বয় নির্ণয় করো।

(ii) $S$ অথবা $S^{-1}$ অন্বয়গুলো ফাংশন কিনা তা নির্ধারণ করো।

(iii) ফাংশনগুলো এক-এক কিনা নির্ধারণ করো।

(ক) $S=\{(1,5),(2,10),(3,15),(4,20)\}$

(খ) $S=\{(-3,8),(-2,3),(-1,0),(0,-1),(1,0),(2,3),(3,8)\}$

(গ) $S=\left\{\left(\dfrac12,0\right),(1,1),(1,-1),\left(\dfrac52,2\right),\left(\dfrac52,-2\right)\right\}$

(ঘ) $S=\{(-3,-3),(-1,-1),(0,0),(1,1),(3,3)\}$

(ঙ) $S=\{(2,1),(2,2),(2,3)\}$
:::
::: sol
পাঁচটি অন্বয়েই একই তিনটি কাজ, তাই আগে পদ্ধতিটি দেখে নাও।

::: steps প্রতিটি অন্বয়ের জন্য যা করবে
1. **(i) ডোমেন, রেঞ্জ, বিপরীত:** প্রথম অংশকগুলো নিয়ে ডোমেন, দ্বিতীয় অংশকগুলো নিয়ে রেঞ্জ লেখো (একই উপাদান একবারই)। জোড়গুলো উল্টে $S^{-1}$ লেখো।
2. **(ii) ফাংশন কিনা:** $S$ এর প্রথম অংশকে কোনো পুনরাবৃত্তি না থাকলে $S$ ফাংশন। $S^{-1}$ এর প্রথম অংশকেও একইভাবে দেখো।
3. **(iii) এক-এক কিনা:** যেটি ফাংশন, তার দ্বিতীয় অংশকগুলো দেখো। সেখানেও পুনরাবৃত্তি না থাকলে ফাংশনটি এক-এক।
:::

**(ক)** $S=\{(1,5),(2,10),(3,15),(4,20)\}$

::: fig চিত্র: $S$ — প্রতিটি উপাদান থেকে একটি তীর, প্রতিটি উপাদানে একটি তীর
<svg viewBox="0 0 360 173" width="310" class="anim">
<ellipse cx="80" cy="95" rx="46" ry="68" class="fillA sA"/>
<text x="80" y="19" class="bn" text-anchor="middle">ডোমেন</text>
<ellipse cx="280" cy="95" rx="46" ry="68" class="fillC sC"/>
<text x="280" y="19" class="bn" text-anchor="middle">রেঞ্জ</text>
<text x="80" y="55" class="num" text-anchor="middle">1</text>
<text x="80" y="85" class="num" text-anchor="middle">2</text>
<text x="80" y="115" class="num" text-anchor="middle">3</text>
<text x="80" y="145" class="num" text-anchor="middle">4</text>
<text x="280" y="55" class="num" text-anchor="middle">5</text>
<text x="280" y="85" class="num" text-anchor="middle">10</text>
<text x="280" y="115" class="num" text-anchor="middle">15</text>
<text x="280" y="145" class="num" text-anchor="middle">20</text>
<line x1="102" y1="50" x2="260" y2="50" class="arrow aux s1"/>
<line x1="102" y1="80" x2="260" y2="80" class="arrow aux s2"/>
<line x1="102" y1="110" x2="260" y2="110" class="arrow aux s3"/>
<line x1="102" y1="140" x2="260" y2="140" class="arrow aux s4"/>
</svg>
:::

**(i)** ডোম $S=\{1,2,3,4\}$, রেঞ্জ $S=\{5,10,15,20\}$

$$S^{-1}=\{(5,1),(10,2),(15,3),(20,4)\}$$

**(ii)** $S$ এর প্রথম অংশক $1,2,3,4$ সবই ভিন্ন, তাই $S$ ফাংশন। $S^{-1}$ এর প্রথম অংশক $5,10,15,20$ সবই ভিন্ন, তাই $S^{-1}$ ও ফাংশন।

**(iii)** $S$ এ ভিন্ন ভিন্ন সদস্যের প্রতিবিম্ব $5,10,15,20$ ভিন্ন, তাই $S$ এক-এক। $S^{-1}$ এ প্রতিবিম্বগুলো $1,2,3,4$, এগুলোও ভিন্ন, তাই $S^{-1}$ ও এক-এক।

**(খ)** $S=\{(-3,8),(-2,3),(-1,0),(0,-1),(1,0),(2,3),(3,8)\}$

::: fig চিত্র: $S$ — প্রতিটি $x$ থেকে একটিই তীর, কিন্তু $8$, $3$ ও $0$ তে দুটি করে তীর (কমলা) এসেছে
<svg viewBox="0 0 360 263" width="310" class="anim">
<ellipse cx="80" cy="140" rx="46" ry="113" class="fillA sA"/>
<text x="80" y="19" class="bn" text-anchor="middle">ডোমেন</text>
<ellipse cx="280" cy="140" rx="46" ry="113" class="fillC sC"/>
<text x="280" y="19" class="bn" text-anchor="middle">রেঞ্জ</text>
<text x="80" y="55" class="num" text-anchor="middle">−3</text>
<text x="80" y="85" class="num" text-anchor="middle">−2</text>
<text x="80" y="115" class="num" text-anchor="middle">−1</text>
<text x="80" y="145" class="num" text-anchor="middle">0</text>
<text x="80" y="175" class="num" text-anchor="middle">1</text>
<text x="80" y="205" class="num" text-anchor="middle">2</text>
<text x="80" y="235" class="num" text-anchor="middle">3</text>
<text x="280" y="100" class="num" text-anchor="middle">8</text>
<text x="280" y="130" class="num" text-anchor="middle">3</text>
<text x="280" y="160" class="num" text-anchor="middle">0</text>
<text x="280" y="190" class="num" text-anchor="middle">−1</text>
<line x1="102" y1="50" x2="260" y2="95" class="arrow hl s1"/>
<line x1="102" y1="80" x2="260" y2="125" class="arrow hl s2"/>
<line x1="102" y1="110" x2="260" y2="155" class="arrow hl s3"/>
<line x1="102" y1="140" x2="260" y2="185" class="arrow aux s4"/>
<line x1="102" y1="170" x2="260" y2="155" class="arrow hl s5"/>
<line x1="102" y1="200" x2="260" y2="125" class="arrow hl s6"/>
<line x1="102" y1="230" x2="260" y2="95" class="arrow hl s7"/>
</svg>
:::

**(i)** ডোম $S=\{-3,-2,-1,0,1,2,3\}$, রেঞ্জ $S=\{-1,0,3,8\}$

$$S^{-1}=\{(8,-3),(3,-2),(0,-1),(-1,0),(0,1),(3,2),(8,3)\}$$

**(ii)** $S$ এর সাতটি জোড়ের প্রথম অংশক সবই ভিন্ন, তাই $S$ ফাংশন। কিন্তু $S^{-1}$ এ $(8,-3)$ ও $(8,3)$ জোড় দুটির প্রথম অংশক একই, অর্থাৎ $8$ এর দুটি প্রতিবিম্ব। তাই $S^{-1}$ ফাংশন নয়।

**(iii)** $-3\ne 3$, অথচ $S$ এ দুটিরই প্রতিবিম্ব $8$। তাই $S$ ফাংশনটি এক-এক নয়।

**(গ)** $S=\left\{\left(\dfrac12,0\right),(1,1),(1,-1),\left(\dfrac52,2\right),\left(\dfrac52,-2\right)\right\}$

::: fig চিত্র: $S$ — $1$ ও $\dfrac52$ থেকে দুটি করে তীর (কমলা) বেরিয়েছে, তাই $S$ ফাংশন নয়
<svg viewBox="0 0 360 203" width="310" class="anim">
<ellipse cx="80" cy="110" rx="46" ry="83" class="fillA sA"/>
<text x="80" y="19" class="bn" text-anchor="middle">ডোমেন</text>
<ellipse cx="280" cy="110" rx="46" ry="83" class="fillC sC"/>
<text x="280" y="19" class="bn" text-anchor="middle">রেঞ্জ</text>
<text x="80" y="85" class="num" text-anchor="middle">1/2</text>
<text x="80" y="115" class="num" text-anchor="middle">1</text>
<text x="80" y="145" class="num" text-anchor="middle">5/2</text>
<text x="280" y="55" class="num" text-anchor="middle">0</text>
<text x="280" y="85" class="num" text-anchor="middle">1</text>
<text x="280" y="115" class="num" text-anchor="middle">−1</text>
<text x="280" y="145" class="num" text-anchor="middle">2</text>
<text x="280" y="175" class="num" text-anchor="middle">−2</text>
<line x1="102" y1="80" x2="260" y2="50" class="arrow aux s1"/>
<line x1="102" y1="110" x2="260" y2="80" class="arrow hl s2"/>
<line x1="102" y1="110" x2="260" y2="110" class="arrow hl s3"/>
<line x1="102" y1="140" x2="260" y2="140" class="arrow hl s4"/>
<line x1="102" y1="140" x2="260" y2="170" class="arrow hl s5"/>
</svg>
:::

**(i)** ডোম $S=\left\{\dfrac12,1,\dfrac52\right\}$, রেঞ্জ $S=\{-2,-1,0,1,2\}$

$$S^{-1}=\left\{\left(0,\frac12\right),(1,1),(-1,1),\left(2,\frac52\right),\left(-2,\frac52\right)\right\}$$

**(ii)** $S$ এ $(1,1)$ ও $(1,-1)$ জোড় দুটির প্রথম অংশক একই, তাই $S$ ফাংশন নয়। $S^{-1}$ এর প্রথম অংশক $0,1,-1,2,-2$ সবই ভিন্ন, তাই $S^{-1}$ ফাংশন।

**(iii)** $S$ ফাংশনই নয়, তাই তার এক-এক হওয়ার প্রশ্ন আসে না। $S^{-1}$ ফাংশনে $1\ne -1$, অথচ দুটিরই প্রতিবিম্ব $1$। তাই $S^{-1}$ এক-এক নয়।

**(ঘ)** $S=\{(-3,-3),(-1,-1),(0,0),(1,1),(3,3)\}$

**(i)** ডোম $S=\{-3,-1,0,1,3\}$, রেঞ্জ $S=\{-3,-1,0,1,3\}$

প্রতিটি জোড়ের দুই অংশক সমান, তাই উল্টালেও জোড়গুলো বদলায় না:

$$S^{-1}=\{(-3,-3),(-1,-1),(0,0),(1,1),(3,3)\}=S$$

**(ii)** প্রথম অংশকগুলো সবই ভিন্ন, তাই $S$ ফাংশন; আর $S^{-1}=S$ বলে $S^{-1}$ ও ফাংশন।

**(iii)** এখানে $S(x)=x$, অর্থাৎ ভিন্ন ভিন্ন সদস্যের প্রতিবিম্বও ভিন্ন। তাই $S$ ও $S^{-1}$ উভয়ই এক-এক।

**(ঙ)** $S=\{(2,1),(2,2),(2,3)\}$

::: fig চিত্র: $S$ — একটি উপাদান $2$ থেকেই তিনটি তীর বেরিয়েছে
<svg viewBox="0 0 360 143" width="310" class="anim">
<ellipse cx="80" cy="80" rx="46" ry="53" class="fillA sA"/>
<text x="80" y="19" class="bn" text-anchor="middle">ডোমেন</text>
<ellipse cx="280" cy="80" rx="46" ry="53" class="fillC sC"/>
<text x="280" y="19" class="bn" text-anchor="middle">রেঞ্জ</text>
<text x="80" y="85" class="num" text-anchor="middle">2</text>
<text x="280" y="55" class="num" text-anchor="middle">1</text>
<text x="280" y="85" class="num" text-anchor="middle">2</text>
<text x="280" y="115" class="num" text-anchor="middle">3</text>
<line x1="102" y1="80" x2="260" y2="50" class="arrow hl s1"/>
<line x1="102" y1="80" x2="260" y2="80" class="arrow hl s2"/>
<line x1="102" y1="80" x2="260" y2="110" class="arrow hl s3"/>
</svg>
:::

**(i)** ডোম $S=\{2\}$, রেঞ্জ $S=\{1,2,3\}$

$$S^{-1}=\{(1,2),(2,2),(3,2)\}$$

**(ii)** $S$ এর তিনটি জোড়েরই প্রথম অংশক $2$, তাই $S$ ফাংশন নয়। $S^{-1}$ এর প্রথম অংশক $1,2,3$ সবই ভিন্ন, তাই $S^{-1}$ ফাংশন।

**(iii)** $S^{-1}$ ফাংশনে $1$, $2$ ও $3$ তিনটিরই প্রতিবিম্ব $2$। তাই $S^{-1}$ এক-এক নয়। ($S$ ফাংশন নয় বলে তার ক্ষেত্রে প্রশ্নটি আসে না।)

**উত্তর:** ডোমেন, রেঞ্জ ও $S^{-1}$ উপরে (i) অংশগুলোতে; বাকি সিদ্ধান্তগুলো এক নজরে:

| অন্বয় | $S$ ফাংশন? | $S$ এক-এক? | $S^{-1}$ ফাংশন? | $S^{-1}$ এক-এক? |
|---|---|---|---|---|
| (ক) | হ্যাঁ | হ্যাঁ | হ্যাঁ | হ্যাঁ |
| (খ) | হ্যাঁ | না | না | — |
| (গ) | না | — | হ্যাঁ | না |
| (ঘ) | হ্যাঁ | হ্যাঁ | হ্যাঁ | হ্যাঁ |
| (ঙ) | না | — | হ্যাঁ | না |
:::

::: tip
ছকটি থেকে একটি নিয়ম দেখা যায়: $S$ ফাংশন হলে, $S^{-1}$ ফাংশন হয় ঠিক তখনই যখন $S$ এক-এক। কারণ $S$ এর দ্বিতীয় অংশকগুলোই $S^{-1}$ এর প্রথম অংশক।
:::
