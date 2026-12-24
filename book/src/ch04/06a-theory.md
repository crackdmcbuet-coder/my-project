## ৪.৩ লগারিদম ও লগারিদমের সূত্রাবলি

সূচকে প্রশ্নটা ছিল: $2$ কে $3$ ঘাতে তুললে কত হয়? উত্তর $2^3=8$। এবার প্রশ্নটা উল্টে দাও: $2$ কে **কত ঘাতে** তুললে $8$ হয়? উত্তর $3$। এই "কত ঘাত" সংখ্যাটিরই নাম **লগারিদম** (Logarithm), সংক্ষেপে **লগ** (Log)। সূচকীয় রাশির অজানা ঘাত বের করতে লগ লাগে; আবার লগ নিলে গুণ হয়ে যায় যোগ আর ভাগ হয়ে যায় বিয়োগ — তাই বড় বড় সংখ্যার গুণফল, ভাগফল সহজে বের করতেও লগ কাজে আসে।

### লগারিদম কী

::: concept লগ মানে "কত ঘাত?"
একটি কাগজ একবার ভাঁজ করলে $2$ স্তর, দুবারে $4$ স্তর, তিনবারে $8$ স্তর — প্রতি ভাঁজে স্তর দ্বিগুণ হয়, তাই $n$ বার ভাঁজে $2^n$ স্তর।

- "তিনবার ভাঁজে কত স্তর?" — এটি **সূচকের** প্রশ্ন: $2^3=8$।
- "কত বার ভাঁজ করলে $8$ স্তর হবে?" — এটি **লগের** প্রশ্ন: $\log_2 8=3$।

$\log_2 8$ কে পড়ো: "$2$ কে কত ঘাতে তুললে $8$ পাওয়া যায়?" দুটি বাক্য একই তথ্য দেয়, শুধু জানতে চাওয়া সংখ্যাটি আলাদা।

ঘাত ঋণাত্মক হলেও একই কথা: $2^{-3}=\dfrac{1}{2^3}=\dfrac18$, তাই $\log_2\dfrac18=-3$।
:::

::: fig চিত্র: একই তিনটি সংখ্যা, দুই রকম লেখা — সূচক রূপে যেটি সূচক, লগ রূপে সেটিই লগের মান
<svg viewBox="0 0 470 185" width="450" class="anim">
<rect x="20" y="34" width="180" height="84" rx="8" class="fillA sA s1"/>
<text x="110" y="24" class="bn b tA s1" text-anchor="middle">সূচক রূপ</text>
<g transform="scale(2)" class="s1">
<text x="33" y="46" class="num b tA">2</text>
<text x="41" y="38" class="num small b tB">3</text>
<text x="53" y="46" class="num b">=</text>
<text x="69" y="46" class="num b tC">8</text>
</g>
<line x1="210" y1="76" x2="260" y2="76" class="sD arrow2 s2"/>
<text x="235" y="64" class="bn small tD s2" text-anchor="middle">একই কথা</text>
<rect x="270" y="34" width="180" height="84" rx="8" class="fillB sB s3"/>
<text x="360" y="24" class="bn b tB s3" text-anchor="middle">লগ রূপ</text>
<g transform="scale(2)" class="s3">
<text x="146" y="46" class="num b">log</text>
<text x="166" y="51" class="num small b tA">2</text>
<text x="174" y="46" class="num b tC">8</text>
<text x="186" y="46" class="num b">=</text>
<text x="202" y="46" class="num b tB">3</text>
</g>
<rect x="20" y="138" width="130" height="32" rx="16" class="fillA sA s4"/>
<text x="85" y="159" class="bn tA s4" text-anchor="middle">ভিত্তি: 2</text>
<rect x="170" y="138" width="130" height="32" rx="16" class="fillB sB s5"/>
<text x="235" y="159" class="bn tB s5" text-anchor="middle">সূচক = লগ: 3</text>
<rect x="320" y="138" width="130" height="32" rx="16" class="fillC sC s6"/>
<text x="385" y="159" class="bn tC s6" text-anchor="middle">সংখ্যা: 8</text>
</svg>
:::

::: formula লগারিদমের সংজ্ঞা
$a>0,\ a\neq1$ এবং $a^x=N$ হলে $x$ কে বলা হয় $N$ এর **$a$ ভিত্তিক লগ**। লেখা হয়

$$x=\log_a N$$

অর্থাৎ $\quad a^x=N \iff \log_a N=x \qquad (a>0,\ a\neq1)$
:::

সংজ্ঞাটি দুই দিকেই কাজ করে: সূচক রূপ জানা থাকলে লগ রূপ লেখা যায়, আবার লগ রূপ জানা থাকলে সূচক রূপ। লগ সংক্রান্ত প্রায় সব অঙ্কের প্রথম ধাপ এই রূপ-বদল।

::: compare সূচক রূপ ↔ লগ রূপ
| সূচক রূপ | ভিত্তি | সূচক | লগ রূপ |
|---|---|---|---|
| $2^3=8$ | $2$ | $3$ | $\log_2 8=3$ |
| $2^{-3}=\dfrac18$ | $2$ | $-3$ | $\log_2\dfrac18=-3$ |
| $5^2=25$ | $5$ | $2$ | $\log_5 25=2$ |
| $10^{-1}=0.1$ | $10$ | $-1$ | $\log_{10}0.1=-1$ |
| $9^{\frac12}=3$ | $9$ | $\dfrac12$ | $\log_9 3=\dfrac12$ |
:::

::: tip
রূপ বদলের সময় মনে রাখো: **ভিত্তি ভিত্তিই থাকে** (লগে সেটি নিচে ছোট করে লেখা হয়), আর **সূচকটি সমান চিহ্নের ওপারে একা চলে যায়**। $\log_{\color{#0f4c75}a}{\color{#18794e}N}={\color{#c2410c}x}$ দেখলেই মনে মনে পড়ো ${\color{#0f4c75}a}^{\color{#c2410c}x}={\color{#18794e}N}$।
:::

#### শর্তগুলো কেন

::: cards সংজ্ঞার তিনটি শর্ত
- **ভিত্তি $a>0$**
  ভিত্তি ঋণাত্মক হলে সব ঘাতের বাস্তব মান পাওয়া যায় না — যেমন $(-4)^{\frac12}$ বাস্তব সংখ্যা নয়। আর $0$ এর ধনাত্মক ঘাত সবসময় $0$, ঋণাত্মক ঘাত অসংজ্ঞায়িত। তাই ভিত্তি সবসময় ধনাত্মক।
- **ভিত্তি $a\neq1$**
  $1$ এর যেকোনো ঘাতই $1$। তাই $1^x=5$ কখনো হয় না, আর $1^x=1$ সব $x$ এর জন্য হয় — কোনো নির্দিষ্ট উত্তর মেলে না।
- **সংখ্যা $N>0$**
  $a>0$ হলে $a^x$ সবসময় ধনাত্মক, $x$ ধনাত্মক বা ঋণাত্মক যা-ই হোক। তাই শুধু ধনাত্মক সংখ্যারই লগ আছে।
:::

শেষ শর্তটি ছবিতে দেখো। $y=2^x$ এর লেখ ডান দিকে দ্রুত ওপরে ওঠে, বাঁ দিকে $x$-অক্ষের খুব কাছে নেমে আসে (যেমন $2^{-1}=\frac12,\ 2^{-2}=\frac14,\ 2^{-3}=\frac18$), কিন্তু কখনো অক্ষটিকে ছোঁয় না বা তার নিচে নামে না।

::: fig চিত্র: $y=2^x$ এর লেখ। উচ্চতা $8$ থেকে লেখ ধরে নিচে নামলে $x=3$ পাওয়া যায়, অর্থাৎ $\log_2 8=3$। লেখটি পুরোটাই $x$-অক্ষের ওপরে, তাই $0$ বা ঋণাত্মক সংখ্যার লগ নেই
<svg viewBox="0 0 450 345" width="430" class="anim">
<line x1="40" y1="38" x2="40" y2="318" class="grid s1"/>
<line x1="85" y1="38" x2="85" y2="318" class="grid s1"/>
<line x1="130" y1="38" x2="130" y2="318" class="grid s1"/>
<line x1="175" y1="38" x2="175" y2="318" class="grid s1"/>
<line x1="265" y1="38" x2="265" y2="318" class="grid s1"/>
<line x1="310" y1="38" x2="310" y2="318" class="grid s1"/>
<line x1="355" y1="38" x2="355" y2="318" class="grid s1"/>
<line x1="400" y1="38" x2="400" y2="318" class="grid s1"/>
<line x1="40" y1="318" x2="400" y2="318" class="grid s1"/>
<line x1="40" y1="262" x2="400" y2="262" class="grid s1"/>
<line x1="40" y1="234" x2="400" y2="234" class="grid s1"/>
<line x1="40" y1="206" x2="400" y2="206" class="grid s1"/>
<line x1="40" y1="178" x2="400" y2="178" class="grid s1"/>
<line x1="40" y1="150" x2="400" y2="150" class="grid s1"/>
<line x1="40" y1="122" x2="400" y2="122" class="grid s1"/>
<line x1="40" y1="94" x2="400" y2="94" class="grid s1"/>
<line x1="40" y1="66" x2="400" y2="66" class="grid s1"/>
<line x1="40" y1="38" x2="400" y2="38" class="grid s1"/>
<line x1="30" y1="290" x2="414" y2="290" class="axis arrow s1"/>
<line x1="220" y1="328" x2="220" y2="26" class="axis arrow s1"/>
<text x="424" y="295" class="lbl s1">x</text>
<text x="228" y="30" class="lbl s1">y</text>
<text x="211" y="306" class="lbl s1" text-anchor="end">O</text>
<text x="85" y="306" class="num s1" text-anchor="middle">−3</text>
<text x="130" y="306" class="num s1" text-anchor="middle">−2</text>
<text x="175" y="306" class="num s1" text-anchor="middle">−1</text>
<text x="265" y="306" class="num s1" text-anchor="middle">1</text>
<text x="310" y="306" class="num s1" text-anchor="middle">2</text>
<text x="355" y="306" class="num s1" text-anchor="middle">3</text>
<text x="400" y="306" class="num s1" text-anchor="middle">4</text>
<text x="212" y="239" class="num s1" text-anchor="end">2</text>
<text x="212" y="183" class="num s1" text-anchor="end">4</text>
<text x="212" y="127" class="num s1" text-anchor="end">6</text>
<text x="212" y="71" class="num s1" text-anchor="end">8</text>
<circle cx="85" cy="286.5" r="3" class="dot s2"/>
<circle cx="130" cy="283" r="3" class="dot s2"/>
<circle cx="175" cy="276" r="3" class="dot s2"/>
<circle cx="220" cy="262" r="3" class="dot s2"/>
<circle cx="265" cy="234" r="3" class="dot s2"/>
<circle cx="310" cy="178" r="3" class="dot s2"/>
<circle cx="355" cy="66" r="3" class="dot s2"/>
<path d="M 40 288.2 L 49 288 L 58 287.7 L 67 287.3 L 76 287 L 85 286.5 L 94 286 L 103 285.4 L 112 284.7 L 121 283.9 L 130 283 L 139 282 L 148 280.8 L 157 279.4 L 166 277.8 L 175 276 L 184 273.9 L 193 271.5 L 202 268.8 L 211 265.6 L 220 262 L 229 257.8 L 238 253.1 L 247 247.6 L 256 241.2 L 265 234 L 274 225.7 L 283 216.1 L 292 205.1 L 301 192.5 L 310 178 L 319 161.3 L 328 142.2 L 337 120.2 L 346 95 L 355 66 L 359.5 49.9" pathLength="1" class="draw s3 sA thick"/>
<text x="366" y="112" class="lbl tA s3">y = 2</text>
<text x="405" y="103" class="lbl small tA s3">x</text>
<line x1="220" y1="66" x2="355" y2="66" class="dash sB s4"/>
<line x1="355" y1="66" x2="355" y2="284" class="dash sB arrow s4"/>
<rect x="48" y="84" width="150" height="58" rx="6" class="fillB sB s4"/>
<text x="123" y="106" class="bn tB s4" text-anchor="middle">উচ্চতা 8 → x = 3</text>
<text x="86" y="130" class="num b tB s4">log</text>
<text x="107" y="134" class="num small b tB s4">2</text>
<text x="116" y="130" class="num b tB s4">8 = 3</text>
<text x="40" y="338" class="bn small tC s5">লেখ x-অক্ষের খুব কাছে আসে, কিন্তু ছোঁয় না</text>
</svg>
:::

::: warn দুটি আলাদা কথা গুলিয়ে ফেলো না
- **যার লগ নেওয়া হচ্ছে** ($N$) তাকে ধনাত্মক হতেই হবে: $\log_2 0$, $\log_2(-8)$ এর কোনো বাস্তব মান নেই, কারণ $2$ এর কোনো ঘাতই $0$ বা $-8$ হয় না।
- কিন্তু **লগের মান** ($x$) ধনাত্মক, শূন্য বা ঋণাত্মক — সবই হতে পারে: $\log_2 8=3$, $\log_2 1=0$, $\log_2\dfrac18=-3$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৮২)
নিচের সারণিগুলোতে সূচক হতে লগের মাধ্যমে প্রকাশ করো (ফাঁকা ঘরগুলো পূরণ করো):

**প্রথম সারণি:** $10^2=100$, $\ 3^{-2}=\dfrac19$, $\ 2^{\frac12}=\sqrt2$, $\ 2^{-\frac12}=\dfrac1{\sqrt2}$, $\ \sqrt[4]{2^4}=2$

**দ্বিতীয় সারণি:**

| সূচকের মাধ্যমে | লগের মাধ্যমে | সূচকের মাধ্যমে | লগের মাধ্যমে |
|---|---|---|---|
| $10^0=1$ | $\log_{10}1=0$ | $10^1=10$ | $\log_{10}10=1$ |
| $e^0=\ldots$ | $\log_e 1=\ldots$ | $e^1=\ldots$ | $\ldots=\ldots$ |
| $a^0=1$ | $\ldots=\ldots$ | $\ldots=\ldots$ | $\log_a a=1$ |

::: sol
প্রতিটি সারিতে আগে ভিত্তি ও সূচক চিনে নাও, তারপর $a^x=N \iff \log_a N=x$ বসাও।

**প্রথম সারণি**

| সূচকের মাধ্যমে | ভিত্তি | সূচক | লগের মাধ্যমে |
|---|---|---|---|
| $10^2=100$ | $10$ | $2$ | $\log_{10}100=2$ |
| $3^{-2}=\dfrac19$ | $3$ | $-2$ | $\log_3\dfrac19=-2$ |
| $2^{\frac12}=\sqrt2$ | $2$ | $\dfrac12$ | $\log_2\sqrt2=\dfrac12$ |
| $2^{-\frac12}=\dfrac1{\sqrt2}$ | $2$ | $-\dfrac12$ | $\log_2\dfrac1{\sqrt2}=-\dfrac12$ |
| $\sqrt[4]{2^4}=2$ | $2^4=16$ | $\dfrac14$ | $\log_{16}2=\dfrac14$ |

শেষ সারির ব্যাখ্যা: চতুর্থ মূল মানে সূচক $\dfrac14$, তাই $\sqrt[4]{2^4}=\left(2^4\right)^{\frac14}=16^{\frac14}$। অর্থাৎ সূচক রূপটি $16^{\frac14}=2$; এখানে ভিত্তি $16$ ও সূচক $\dfrac14$। (বাম পাশ আগে সরল করে $2^{4\times\frac14}=2^1=2$ ধরলে লগ রূপ হয় $\log_2 2=1$ — এটিও সঠিক।)

**দ্বিতীয় সারণি** — এখানে $e$ একটি নির্দিষ্ট ধনাত্মক সংখ্যা ($e=2.71828\ldots$; পরের অনুচ্ছেদে এর পরিচয় পাবে)। যেকোনো অশূন্য সংখ্যার শূন্য ঘাত $1$ এবং এক ঘাত সংখ্যাটি নিজে।

| সূচকের মাধ্যমে | লগের মাধ্যমে | সূচকের মাধ্যমে | লগের মাধ্যমে |
|---|---|---|---|
| $10^0=1$ | $\log_{10}1=0$ | $10^1=10$ | $\log_{10}10=1$ |
| $e^0=1$ | $\log_e 1=0$ | $e^1=e$ | $\log_e e=1$ |
| $a^0=1$ | $\log_a 1=0$ | $a^1=a$ | $\log_a a=1$ |

দ্বিতীয় সারণি থেকে একটি নকশা চোখে পড়ে: ভিত্তি যা-ই হোক, **$1$ এর লগ $0$** এবং **ভিত্তির নিজের লগ $1$**। এটিই নিচের সূত্র ৬।
:::
:::

### লগারিদমের সূত্রাবলি

লগ যেহেতু সূচকেরই আরেক নাম, তাই সূচকের সূত্রগুলো থেকেই লগের সূত্রগুলো পাওয়া যায়। নিচের সব সূত্রে ধরা হবে

$$a>0,\ a\neq1;\qquad b>0,\ b\neq1;\qquad M>0,\ N>0$$

অর্থাৎ ভিত্তিগুলো ($a$, $b$) ধনাত্মক ও $1$ থেকে ভিন্ন, আর যাদের লগ নেওয়া হচ্ছে ($M$, $N$) তারা ধনাত্মক।

::: compare বড় ছবি: সূচকের সূত্র থেকে লগের সূত্র
| সূচকের ভাষায় | লগের ভাষায় | সূত্র |
|:---|:---|---|
| $a^0=1$ | $\log_a 1=0$ | ৬ (ক) |
| $a^1=a$ | $\log_a a=1$ | ৬ (খ) |
| $a^x\cdot a^y=a^{x+y}$ (গুণে সূচক যোগ) | $\log_a(MN)=\log_a M+\log_a N$ | ৭ |
| $\dfrac{a^x}{a^y}=a^{x-y}$ (ভাগে সূচক বিয়োগ) | $\log_a\dfrac MN=\log_a M-\log_a N$ | ৮ |
| $(a^x)^r=a^{rx}$ (ঘাতের ঘাতে সূচক গুণ) | $\log_a M^r=r\log_a M$ | ৯ |
:::

প্রতিটি প্রমাণের কৌশল একই: **লগকে একটি অক্ষর ধরো → সূচক রূপে লেখো → সূচকের সূত্র খাটাও → আবার লগ রূপে ফেরো।**

#### সূত্র ৬: শূন্য ও এক লগ

::: formula সূত্র ৬ (শূন্য ও এক লগ)
$a>0,\ a\neq1$ হলে

$$\text{(ক)}\ \ \log_a 1=0 \qquad\qquad \text{(খ)}\ \ \log_a a=1$$
:::

**প্রমাণ:** (ক) সূচকের সংজ্ঞা থেকে জানি $a^0=1$। এটি $a^x=N$ আকারের, যেখানে $x=0$, $N=1$। লগের সংজ্ঞা অনুযায়ী $\log_a 1=0$। (প্রমাণিত)

(খ) আবার $a^1=a$। এখানে $x=1$, $N=a$। লগের সংজ্ঞা অনুযায়ী $\log_a a=1$। (প্রমাণিত)

কথায়: "$a$ কে কত ঘাতে তুললে $1$ হয়?" — শূন্য ঘাতে। "$a$ কে কত ঘাতে তুললে $a$ হয়?" — এক ঘাতে। যেমন $\log_7 1=0$ এবং $\log_7 7=1$।

#### সূত্র ৭: গুণফলের লগ

::: concept গুণ বদলে যায় যোগে
$4=2^2$ আর $8=2^3$। গুণ করলে $4\times8=2^2\times2^3=2^{2+3}=2^5=32$ — সংখ্যা দুটি **গুণ** হলো, কিন্তু তাদের ঘাত দুটি **যোগ** হলো। ঘাতগুলোই তো লগ: $\log_2 4=2$, $\log_2 8=3$, $\log_2 32=5$। তাই $\log_2(4\times8)=\log_2 4+\log_2 8$।
:::

::: fig চিত্র: ওপরের সারিতে সংখ্যার গুণ $4\times8=32$, নিচের সারিতে তাদের লগের যোগ $2+3=5$
<svg viewBox="0 0 470 205" width="450" class="anim">
<text x="18" y="53" class="bn b s1">সংখ্যা</text>
<rect x="130" y="30" width="60" height="36" rx="6" class="fillA sA s1"/>
<text x="160" y="54" class="num big b tA s1" text-anchor="middle">4</text>
<text x="215" y="54" class="num big b s1" text-anchor="middle">×</text>
<rect x="240" y="30" width="60" height="36" rx="6" class="fillA sA s1"/>
<text x="270" y="54" class="num big b tA s1" text-anchor="middle">8</text>
<text x="325" y="54" class="num big b s2" text-anchor="middle">=</text>
<rect x="350" y="30" width="60" height="36" rx="6" class="fillA sA s2"/>
<text x="380" y="54" class="num big b tA s2" text-anchor="middle">32</text>
<line x1="160" y1="70" x2="160" y2="128" class="sD arrow s3"/>
<text x="167" y="102" class="num tD s3">log</text>
<text x="187" y="106" class="num small tD s3">2</text>
<line x1="270" y1="70" x2="270" y2="128" class="sD arrow s3"/>
<text x="277" y="102" class="num tD s3">log</text>
<text x="297" y="106" class="num small tD s3">2</text>
<line x1="380" y1="70" x2="380" y2="128" class="sD arrow s4"/>
<text x="387" y="102" class="num tD s4">log</text>
<text x="407" y="106" class="num small tD s4">2</text>
<text x="18" y="151" class="bn b s3">লগ (ভিত্তি 2)</text>
<rect x="130" y="134" width="60" height="36" rx="6" class="fillB sB s3"/>
<text x="160" y="158" class="num big b tB s3" text-anchor="middle">2</text>
<rect x="240" y="134" width="60" height="36" rx="6" class="fillB sB s3"/>
<text x="270" y="158" class="num big b tB s3" text-anchor="middle">3</text>
<rect x="350" y="134" width="60" height="36" rx="6" class="fillB sB s4"/>
<text x="380" y="158" class="num big b tB s4" text-anchor="middle">5</text>
<text x="215" y="158" class="num big b tC s5" text-anchor="middle">+</text>
<text x="325" y="158" class="num big b tC s5" text-anchor="middle">=</text>
<text x="270" y="196" class="bn tC s5" text-anchor="middle">ওপরে গুণ (×), নিচে যোগ (+)</text>
</svg>
:::

::: formula সূত্র ৭ (গুণফলের লগ)
$$\log_a(MN)=\log_a M+\log_a N$$

গুণফলের লগ = আলাদা আলাদা লগের যোগফল (সবগুলোর ভিত্তি একই হতে হবে)।
:::

**প্রমাণ:** ধরি, $\log_a M=x$ এবং $\log_a N=y$।

লগের সংজ্ঞা থেকে সূচক রূপে লিখলে $M=a^x$ এবং $N=a^y$।

$$\begin{aligned}
\text{এখন, } MN &= a^x\cdot a^y \\
&= a^{x+y} && [\text{সূচকের গুণের সূত্র}]
\end{aligned}$$

$MN=a^{x+y}$ কে লগ রূপে লিখলে

$$\begin{aligned}
\log_a(MN) &= x+y \\
\therefore\ \log_a(MN) &= \log_a M+\log_a N && [x,\ y \text{ এর মান বসিয়ে}]
\end{aligned}$$

**(প্রমাণিত)**

::: tip দুইয়ের বেশি উৎপাদক হলে
সূত্রটি বারবার খাটালে যত খুশি উৎপাদকের জন্যই পাওয়া যায়

$$\log_a(MNP\ldots)=\log_a M+\log_a N+\log_a P+\ldots$$

যেমন $\log_{10}30=\log_{10}(2\times3\times5)=\log_{10}2+\log_{10}3+\log_{10}5$।
:::

::: warn যোগফল বা বিয়োগফলের লগ ভাঙা যায় না
সাধারণভাবে

$$\log_a(M+N)\neq\log_a M+\log_a N \qquad \log_a(M-N)\neq\log_a M-\log_a N$$

পরীক্ষা করে দেখো: $\log_2(4+4)=\log_2 8=3$, অথচ $\log_2 4+\log_2 4=2+2=4$। আবার $\log_2(8-4)=\log_2 4=2$, অথচ $\log_2 8-\log_2 4=3-2=1$।

সূত্র ৭ কেবল **গুণফলের** লগের জন্য। $\log_a(M+N)$ বা $\log_a(M-N)$ ভাঙার কোনো সূত্র নেই। (বিশেষ কোনো মানে দুই পাশ হঠাৎ মিলে যেতে পারে, যেমন $M=N=2$ হলে $\log_2(2+2)=2=\log_2 2+\log_2 2$; সেটি সূত্র নয়, কাকতালীয়।)
:::

#### সূত্র ৮: ভাগফলের লগ

গুণে যেমন সূচক যোগ হয়, ভাগে তেমনি সূচক বিয়োগ হয়। তাই ভাগফলের লগ হবে লগের বিয়োগফল। যেমন $\dfrac{32}{4}=\dfrac{2^5}{2^2}=2^{5-2}=2^3$, অর্থাৎ $\log_2\dfrac{32}{4}=5-2=\log_2 32-\log_2 4$।

::: formula সূত্র ৮ (ভাগফলের লগ)
$$\log_a\frac MN=\log_a M-\log_a N$$

ভাগফলের লগ = লবের লগ $-$ হরের লগ।
:::

**প্রমাণ:** ধরি, $\log_a M=x$ এবং $\log_a N=y$। তাহলে $M=a^x$ এবং $N=a^y$।

$$\begin{aligned}
\text{এখন, } \frac MN &= \frac{a^x}{a^y} \\
&= a^{x-y} && [\text{সূচকের ভাগের সূত্র}]
\end{aligned}$$

লগ রূপে লিখলে

$$\begin{aligned}
\log_a\frac MN &= x-y \\[5pt]
\therefore\ \log_a\frac MN &= \log_a M-\log_a N && [x,\ y \text{ এর মান বসিয়ে}]
\end{aligned}$$

**(প্রমাণিত)**

::: tip বিপরীত সংখ্যার লগ
সূত্র ৮-এ $M=1$ বসালে, $\log_a 1=0$ বলে

$$\log_a\frac1N=\log_a 1-\log_a N=-\log_a N$$

অর্থাৎ কোনো সংখ্যাকে উল্টে দিলে তার লগের শুধু চিহ্ন বদলায়: $\log_2 8=3$, তাই $\log_2\dfrac18=-3$।
:::

::: warn
$\log_a\dfrac MN$ আর $\dfrac{\log_a M}{\log_a N}$ এক জিনিস নয়। যেমন $\log_2\dfrac{8}{2}=\log_2 4=2$, অথচ $\dfrac{\log_2 8}{\log_2 2}=\dfrac31=3$। একইভাবে $\log_a(MN)$ আর $\log_a M\times\log_a N$ এক জিনিস নয়: $\log_2(4\times8)=5$, অথচ $\log_2 4\times\log_2 8=2\times3=6$।
:::

#### সূত্র ৯: ঘাতের লগ

::: concept ঘাত নেমে আসে সামনে
ঘাত মানে বারবার গুণ, আর গুণফলের লগ মানে লগের যোগ। তাই
$$\log_a M^3=\log_a(M\cdot M\cdot M)=\log_a M+\log_a M+\log_a M=3\log_a M$$
ঘাতের $3$ টি লগের সামনে গুণক হয়ে নেমে এল। সূত্র ৯ বলে, ঘাত পূর্ণসংখ্যা না হয়ে ভগ্নাংশ বা ঋণাত্মক হলেও একই ঘটনা ঘটে।
:::

::: formula সূত্র ৯ (ঘাতের লগ)
$$\log_a M^r=r\log_a M$$

এখানে $\log_a M^r$ মানে $\log_a\left(M^r\right)$, অর্থাৎ আগে ঘাত, পরে লগ। শর্ত: $M>0$; $r$ যেকোনো বাস্তব সংখ্যা।
:::

**প্রমাণ:** ধরি, $\log_a M=x$। তাহলে $M=a^x$।

$$\begin{aligned}
\text{উভয় পক্ষের } r \text{ তম ঘাত নিয়ে, } M^r &= \left(a^x\right)^r \\
&= a^{rx} && [\text{ঘাতের ঘাতের সূত্র}]
\end{aligned}$$

লগ রূপে লিখলে

$$\begin{aligned}
\log_a M^r &= rx \\
\therefore\ \log_a M^r &= r\log_a M && [x \text{ এর মান বসিয়ে}]
\end{aligned}$$

**(প্রমাণিত)**

::: cards সূত্র ৯ এর তিনটি দরকারি রূপ
- **মূলের লগ**
  $\sqrt[n]{M}=M^{\frac1n}$, তাই $\log_a\sqrt[n]{M}=\dfrac1n\log_a M$। যেমন $\log_a\sqrt M=\dfrac12\log_a M$।
- **ভিত্তির ঘাতের লগ**
  $\log_a a^r=r\log_a a=r$। যেমন $\log_3 3^5=5$, $\log_{10}10^{-2}=-2$।
- **উল্টো দিকে ব্যবহার**
  লগের সামনের গুণককে ঘাতে তুলে দেওয়া যায়: $3\log_{10}2=\log_{10}2^3$, যা $\log_{10}8$ এর সমান।
:::

::: warn $(\log_a M)^r$ আর $r\log_a M$ এক নয়
$\log_a M^r$ এ ঘাতটি বসে আছে **$M$ এর ওপর**; কেবল তখনই সেটি সামনে আসে। ঘাতটি পুরো **লগের ওপর** থাকলে, অর্থাৎ $(\log_a M)^r$ হলে, সূত্র ৯ খাটে না — দুটির মান সমান নাও হতে পারে:

$$(\log_2 4)^5=\left(\log_2 2^2\right)^5=2^5=32 \qquad\text{কিন্তু}\qquad 5\log_2 4=5\times2=10$$
:::
