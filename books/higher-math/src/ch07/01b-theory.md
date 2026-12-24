### ধারা (Series)

::: concept তালিকা থেকে যোগ
তুমি প্রথম দিন $1$ টাকা, দ্বিতীয় দিন $4$ টাকা, তৃতীয় দিন $9$ টাকা জমালে। প্রতিদিনের জমার তালিকা $1, 4, 9, \ldots$ একটি অনুক্রম। মোট জমা জানতে চাইলে লিখতে হবে $1+4+9+\cdots$। কমার জায়গায় যোগ চিহ্ন বসতেই তালিকাটি হয়ে গেল ধারা।
:::

::: formula ধারার সংজ্ঞা
কোনো অনুক্রমের পদগুলো পরপর যোগ চিহ্ন $(+)$ দিয়ে যুক্ত করলে একটি **ধারা** (series) পাওয়া যায়। যেমন:

$$1+4+9+16+\cdots \qquad\qquad \frac12+\frac14+\frac18+\frac1{16}+\cdots$$
:::

::: compare অনুক্রম বনাম ধারা
| বৈশিষ্ট্য | অনুক্রম | ধারা |
|---|---|---|
| কী | নিয়মে সাজানো রাশির তালিকা | সেই রাশিগুলোর যোগ |
| পদের মাঝে | কমা | যোগ চিহ্ন |
| উদাহরণ | $\dfrac12,\ \dfrac14,\ \dfrac18,\ \ldots$ | $\dfrac12+\dfrac14+\dfrac18+\cdots$ |
| সংক্ষেপে | $\{u_n\}$ | $u_1+u_2+u_3+\cdots$ |
| মূল প্রশ্ন | $n$ তম পদ কত? | যোগফল কত, আদৌ আছে কি? |
:::

#### গুণোত্তর ধারা ও সমান্তর ধারা

একটি ধারার চরিত্র নির্ভর করে তার পাশাপাশি দুটি পদের সম্পর্কের উপর।

::: cards পাশাপাশি দুই পদের সম্পর্ক
- **সমান্তর ধারা**
  পরপর দুই পদের **অন্তর** সমান, একে $d$ বলে।<br>$u_2-u_1=u_3-u_2=d$<br>যেমন $1+2+3+\cdots$; এখানে $d=1$
- **গুণোত্তর ধারা**
  পরপর দুই পদের **অনুপাত** সমান, একে $r$ বলে।<br>$u_2\div u_1=u_3\div u_2=r$<br>যেমন $2+6+18+\cdots$; এখানে $r=3$
- **কোনোটিই নয়**
  অন্তরও সমান নয়, অনুপাতও নয়। যেমন $1+4+9+16+\cdots$।
:::

::: example উদাহরণ (অতিরিক্ত): কোনটি কোন ধারা
ধারাগুলো সমান্তর, গুণোত্তর, নাকি কোনোটিই নয়?

(ক) $7+4+1-2-\cdots$  (খ) $2-6+18-54+\cdots$  (গ) $1+4+9+16+\cdots$

::: sol
**(ক)** অন্তর: $4-7=-3,\ 1-4=-3,\ -2-1=-3$। সব অন্তর সমান, তাই এটি সমান্তর ধারা; $d=-3$।

**(খ)** অনুপাত: $\dfrac{-6}2=-3,\ \dfrac{18}{-6}=-3,\ \dfrac{-54}{18}=-3$। সব অনুপাত সমান, তাই এটি গুণোত্তর ধারা; $r=-3$।

**(গ)** অন্তর: $4-1=3,\ 9-4=5$, সমান নয়। অনুপাত: $\dfrac41=4,\ \dfrac94$, সমান নয়।

**উত্তর:** (ক) সমান্তর; (খ) গুণোত্তর; (গ) কোনোটিই নয়।
:::
:::

::: warn
অন্তর বা অনুপাত নেওয়ার সময় সব সময় **পরের পদ থেকে আগের পদ** বিয়োগ করো, কিংবা **পরের পদকে আগের পদ দিয়ে** ভাগ করো। উল্টো করলে $\dfrac12+\dfrac14+\cdots$ এর $r$ ভুল করে $2$ হয়ে যাবে। আর শুধু প্রথম দুটি পদ দেখে সিদ্ধান্ত নিও না।
:::

#### পদসংখ্যা অনুযায়ী ধারার ভাগ

::: tree ধারার শ্রেণিবিভাগ (পদসংখ্যা অনুযায়ী)
- **ধারা**
  - **সসীম বা সান্ত ধারা (Finite series)** — পদসংখ্যা নির্দিষ্ট, শেষ পদ আছে
    - **উদাহরণ** — $1+2+3+\cdots+100$
  - **অসীম বা অনন্ত ধারা (Infinite series)** — পদের শেষ নেই, শেষ পদও নেই
    - **উদাহরণ** — $1+2+3+4+\cdots$
:::

::: tip
শেষটা দেখলেই চেনা যায়। "$\cdots$" এর পরে একটি শেষ পদ থাকলে সসীম, আর "$+\cdots$" দিয়েই লেখা শেষ হলে অসীম।
:::

### অসীম ধারা (Infinite Series)

::: formula অসীম ধারার সংজ্ঞা
$u_1, u_2, u_3, \ldots, u_n, \ldots$ বাস্তব সংখ্যার একটি অনুক্রম হলে

$$u_1+u_2+u_3+\cdots+u_n+\cdots$$

কে বাস্তব সংখ্যার একটি **অসীম ধারা** বলে। ধারাটির $n$ তম পদ $u_n$।
:::

যেমন $u_n=\dfrac1{2^n}$ হলে অসীম ধারাটি $\dfrac12+\dfrac14+\dfrac18+\cdots+\dfrac1{2^n}+\cdots$।

### অসীম ধারার আংশিক সমষ্টি (Partial Sum)

::: concept সব যোগ করা যায় না, তাই একটু একটু করে
অসীমসংখ্যক পদ বসে বসে যোগ করে শেষ করা অসম্ভব। তাই প্রথমে একটি পদ নিই, তারপর দুটি পদের যোগফল, তারপর তিনটি পদের। প্রতিবারের যোগফল লিখে রাখলে দেখা যায় ফলটি কোন দিকে যাচ্ছে। মাঝপথের এই যোগফলগুলোই আংশিক সমষ্টি।
:::

::: formula আংশিক সমষ্টি
$u_1+u_2+u_3+\cdots+u_n+\cdots$ অসীম ধারার

$$\begin{aligned}
\text{১ম আংশিক সমষ্টি}\quad S_1&=u_1\\
\text{২য় আংশিক সমষ্টি}\quad S_2&=u_1+u_2\\
\text{৩য় আংশিক সমষ্টি}\quad S_3&=u_1+u_2+u_3\\
n\text{ তম আংশিক সমষ্টি}\quad S_n&=u_1+u_2+u_3+\cdots+u_n
\end{aligned}$$

অর্থাৎ $n$ তম আংশিক সমষ্টি হলো ধারাটির **প্রথম $n$ সংখ্যক পদের সমষ্টি**।
:::

::: tip
$S_n$ পাওয়া যায় $S_{n-1}$ এর সঙ্গে আর একটিমাত্র পদ যোগ করে: $S_n=S_{n-1}+u_n$। তাই $S_n$ জানা থাকলে পদও বের করা যায়: $u_1=S_1$, আর $n\geq2$ হলে $u_n=S_n-S_{n-1}$।
:::

::: warn
$u_n$ আর $S_n$ গুলিয়ে ফেলো না। $\dfrac12+\dfrac14+\dfrac18+\cdots$ ধারায় $u_3=\dfrac18$ (শুধু তৃতীয় পদ), কিন্তু $S_3=\dfrac12+\dfrac14+\dfrac18=\dfrac78$ (প্রথম তিন পদের যোগফল)।
:::

::: example উদাহরণ ১ (ক)
$1+2+3+4+\cdots$ অসীম ধারাটির আংশিক সমষ্টি নির্ণয় করো।

::: sol
এটি একটি সমান্তর ধারা; প্রথম পদ $a=1$ এবং সাধারণ অন্তর $d=2-1=1$।

$$\begin{aligned}
S_n&=\frac n2\{2a+(n-1)d\}\\
&=\frac n2\{2\cdot1+(n-1)\cdot1\}\\
&=\frac n2(2+n-1)\\
&=\frac{n(n+1)}2
\end{aligned}$$

এবার $n$ এর বড় বড় মান বসিয়ে দেখি:

$$\begin{aligned}
S_{10}&=\frac{10\times11}2=55\\
S_{1000}&=\frac{1000\times1001}2=500500\\
S_{100000}&=\frac{100000\times100001}2=5000050000
\end{aligned}$$

$n$ যত বড় হয়, $S_n$ তত বড় হতে থাকে এবং যেকোনো সংখ্যাকেই একসময় ছাড়িয়ে যায়। তাই $S_n$ কোনো নির্দিষ্ট সংখ্যার কাছে গিয়ে থামে না।

**উত্তর:** $S_n=\dfrac{n(n+1)}2$; অসীম ধারাটির কোনো সমষ্টি নেই।
:::
:::

::: concept $\dfrac{n(n+1)}2$ কেন হয়
যোগফলটি একবার সোজা, একবার উল্টো করে লিখে উপর-নিচে যোগ করো:

$$\begin{aligned}
S_n&=1+2+\cdots+(n-1)+n\\
S_n&=n+(n-1)+\cdots+2+1\\
2S_n&=(n+1)+(n+1)+\cdots+(n+1)\quad[\,n\text{ সংখ্যক}\,]
\end{aligned}$$

তাই $2S_n=n(n+1)$, অর্থাৎ $S_n=\dfrac{n(n+1)}2$।
:::

::: example উদাহরণ ১ (খ)
$1-1+1-1+\cdots$ অসীম ধারাটির আংশিক সমষ্টি নির্ণয় করো।

::: sol
$$\begin{aligned}
S_1&=1\\
S_2&=1-1=0\\
S_3&=1-1+1=1\\
S_4&=1-1+1-1=0
\end{aligned}$$

$n$ জোড় হলে পদগুলো $(1-1)$ জোড়ায় জোড়ায় কেটে যায়, তাই $S_n=0$। $n$ বিজোড় হলে জোড়া বাঁধার পর একটি $1$ বাকি থাকে, তাই $S_n=1$।

আংশিক সমষ্টি পালা করে $1,0,1,0,\ldots$ হতেই থাকে। এমন একটি নির্দিষ্ট সংখ্যা নেই, যাকে ধারাটির সমষ্টি বলা যায়।

**উত্তর:** $n$ বিজোড় হলে $S_n=1$, $n$ জোড় হলে $S_n=0$; ধারাটির নির্দিষ্ট সমষ্টি নেই।
:::
:::

::: warn
অসীম ধারায় ইচ্ছেমতো বন্ধনী বসানো যায় না। $1-1+1-1+\cdots$ এ $(1-1)+(1-1)+\cdots$ করলে $0$ আসে, আবার $1-(1-1)-(1-1)-\cdots$ করলে $1$ আসে। একই ধারার দুই রকম "ফল" কোনোটিই তার সমষ্টি নয়। সিদ্ধান্ত নিতে হয় $S_1,S_2,S_3,\ldots$ দেখে।
:::

::: example উদাহরণ (অতিরিক্ত): যে ধারার সমষ্টি আছে
$\dfrac12+\dfrac14+\dfrac18+\dfrac1{16}+\cdots$ ধারাটির আংশিক সমষ্টি নির্ণয় করো এবং $n$ বাড়ালে কী হয় দেখো।

::: sol
এটি গুণোত্তর ধারা; $a=\dfrac12,\ r=\dfrac12$। $r<1$ হওয়ায়

$$\begin{aligned}
S_n&=\frac{a(1-r^n)}{1-r}\\
&=\frac{\frac12\left(1-\frac1{2^n}\right)}{1-\frac12}\\
&=1-\frac1{2^n}
\end{aligned}$$

তাই $S_1=\dfrac12,\ S_2=\dfrac34,\ S_3=\dfrac78,\ S_4=\dfrac{15}{16}$ এবং $S_{10}=1-\dfrac1{1024}=\dfrac{1023}{1024}$।

::: fig চিত্র: প্রতিবার ফাঁকা অংশের অর্ধেক ভরে, তাই আংশিক সমষ্টি $1$ এর কাছে যায়
<svg viewBox="0 0 520 214" width="490" class="anim">
<text x="50" y="47" class="lbl s1" text-anchor="end">S<tspan dy="4" font-size="10">1</tspan></text>
<rect x="60" y="28" width="192" height="26" class="fillA s1"/>
<text x="156" y="46" class="num small s1" text-anchor="middle">1/2</text>
<text x="456" y="46" class="num b s1" text-anchor="start">= 1/2</text>
<text x="50" y="87" class="lbl s2" text-anchor="end">S<tspan dy="4" font-size="10">2</tspan></text>
<rect x="60" y="68" width="192" height="26" class="fillA s2"/>
<text x="156" y="86" class="num small s2" text-anchor="middle">1/2</text>
<rect x="252" y="68" width="96" height="26" class="fillB s2"/>
<text x="300" y="86" class="num small s2" text-anchor="middle">1/4</text>
<text x="456" y="86" class="num b s2" text-anchor="start">= 3/4</text>
<text x="50" y="127" class="lbl s3" text-anchor="end">S<tspan dy="4" font-size="10">3</tspan></text>
<rect x="60" y="108" width="192" height="26" class="fillA s3"/>
<text x="156" y="126" class="num small s3" text-anchor="middle">1/2</text>
<rect x="252" y="108" width="96" height="26" class="fillB s3"/>
<text x="300" y="126" class="num small s3" text-anchor="middle">1/4</text>
<rect x="348" y="108" width="48" height="26" class="fillC s3"/>
<text x="372" y="126" class="num small s3" text-anchor="middle">1/8</text>
<text x="456" y="126" class="num b s3" text-anchor="start">= 7/8</text>
<text x="50" y="167" class="lbl s4" text-anchor="end">S<tspan dy="4" font-size="10">4</tspan></text>
<rect x="60" y="148" width="192" height="26" class="fillA s4"/>
<text x="156" y="166" class="num small s4" text-anchor="middle">1/2</text>
<rect x="252" y="148" width="96" height="26" class="fillB s4"/>
<text x="300" y="166" class="num small s4" text-anchor="middle">1/4</text>
<rect x="348" y="148" width="48" height="26" class="fillC s4"/>
<text x="372" y="166" class="num small s4" text-anchor="middle">1/8</text>
<rect x="396" y="148" width="24" height="26" class="fillD s4"/>
<text x="410" y="143" class="num small s4" text-anchor="middle">1/16</text>
<text x="456" y="166" class="num b s4" text-anchor="start">= 15/16</text>
<line x1="444" y1="14" x2="444" y2="188" class="dash hl s5"/>
<line x1="60" y1="188" x2="444" y2="188" class="thin"/>
<text x="60" y="205" class="num" text-anchor="middle">0</text>
<text x="444" y="205" class="num b s5" text-anchor="middle">1</text>
</svg>
:::

$n$ যত বড় হয়, $\dfrac1{2^n}$ তত $0$ এর কাছে যায়, আর $S_n$ তত $1$ এর কাছে যায়। তাই ধারাটির সমষ্টি $1$। শুরুর রুটির গল্পের উত্তরও এটিই: মোট একটি রুটি।

**উত্তর:** $S_n=1-\dfrac1{2^n}$; ধারাটির সমষ্টি $1$।
:::
:::

### সমষ্টি আছে, না নেই?

::: fig চিত্র: তিনটি অসীম ধারার আংশিক সমষ্টি $S_n$ এর তিন রকম আচরণ
<svg viewBox="0 0 590 228" width="560" class="anim">
<text x="106" y="18" class="num b" text-anchor="middle">1 + 2 + 3 + 4 + …</text>
<line x1="30" y1="176" x2="180" y2="176" class="axis arrow"/>
<line x1="34" y1="180" x2="34" y2="38" class="axis arrow"/>
<text x="184" y="192" class="lbl" text-anchor="middle">n</text>
<text x="42" y="46" class="lbl" text-anchor="start">S<tspan dy="4" font-size="10">n</tspan></text>
<line x1="31" y1="136" x2="37" y2="136" class="thin"/>
<text x="27" y="140" class="num small" text-anchor="end">5</text>
<line x1="31" y1="96" x2="37" y2="96" class="thin"/>
<text x="27" y="100" class="num small" text-anchor="end">10</text>
<line x1="31" y1="56" x2="37" y2="56" class="thin"/>
<text x="27" y="60" class="num small" text-anchor="end">15</text>
<text x="59" y="192" class="num small" text-anchor="middle">1</text>
<text x="84" y="192" class="num small" text-anchor="middle">2</text>
<line x1="59" y1="168" x2="84" y2="152" class="thin aux s2"/>
<text x="109" y="192" class="num small" text-anchor="middle">3</text>
<line x1="84" y1="152" x2="109" y2="128" class="thin aux s3"/>
<text x="134" y="192" class="num small" text-anchor="middle">4</text>
<line x1="109" y1="128" x2="134" y2="96" class="thin aux s4"/>
<text x="159" y="192" class="num small" text-anchor="middle">5</text>
<line x1="134" y1="96" x2="159" y2="56" class="thin aux s5"/>
<circle cx="59" cy="168" r="3.5" class="dot s1"/>
<circle cx="84" cy="152" r="3.5" class="dot s2"/>
<circle cx="109" cy="128" r="3.5" class="dot s3"/>
<circle cx="134" cy="96" r="3.5" class="dot s4"/>
<circle cx="159" cy="56" r="3.5" class="dot s5"/>
<text x="106" y="218" class="bn b tB s6" text-anchor="middle">সীমাহীনভাবে বাড়ে</text>
<text x="294" y="18" class="num b" text-anchor="middle">1 − 1 + 1 − 1 + …</text>
<line x1="218" y1="176" x2="368" y2="176" class="axis arrow"/>
<line x1="222" y1="180" x2="222" y2="38" class="axis arrow"/>
<text x="372" y="192" class="lbl" text-anchor="middle">n</text>
<text x="230" y="46" class="lbl" text-anchor="start">S<tspan dy="4" font-size="10">n</tspan></text>
<line x1="219" y1="76" x2="225" y2="76" class="thin"/>
<text x="215" y="80" class="num small" text-anchor="end">1</text>
<text x="247" y="192" class="num small" text-anchor="middle">1</text>
<text x="272" y="192" class="num small" text-anchor="middle">2</text>
<line x1="247" y1="76" x2="272" y2="176" class="thin aux s8"/>
<text x="297" y="192" class="num small" text-anchor="middle">3</text>
<line x1="272" y1="176" x2="297" y2="76" class="thin aux s9"/>
<text x="322" y="192" class="num small" text-anchor="middle">4</text>
<line x1="297" y1="76" x2="322" y2="176" class="thin aux s10"/>
<text x="347" y="192" class="num small" text-anchor="middle">5</text>
<line x1="322" y1="176" x2="347" y2="76" class="thin aux s11"/>
<circle cx="247" cy="76" r="3.5" class="dot s7"/>
<circle cx="272" cy="176" r="3.5" class="dot s8"/>
<circle cx="297" cy="76" r="3.5" class="dot s9"/>
<circle cx="322" cy="176" r="3.5" class="dot s10"/>
<circle cx="347" cy="76" r="3.5" class="dot s11"/>
<text x="294" y="218" class="bn b tD s12" text-anchor="middle">দুলতে থাকে</text>
<text x="482" y="18" class="num b" text-anchor="middle">1/2 + 1/4 + 1/8 + …</text>
<line x1="406" y1="176" x2="556" y2="176" class="axis arrow"/>
<line x1="410" y1="180" x2="410" y2="38" class="axis arrow"/>
<text x="560" y="192" class="lbl" text-anchor="middle">n</text>
<text x="418" y="46" class="lbl" text-anchor="start">S<tspan dy="4" font-size="10">n</tspan></text>
<line x1="407" y1="126" x2="413" y2="126" class="thin"/>
<text x="403" y="130" class="num small" text-anchor="end">½</text>
<line x1="407" y1="76" x2="413" y2="76" class="thin"/>
<text x="403" y="80" class="num small" text-anchor="end">1</text>
<line x1="410" y1="76" x2="550" y2="76" class="dash hl s13"/>
<text x="435" y="192" class="num small" text-anchor="middle">1</text>
<text x="460" y="192" class="num small" text-anchor="middle">2</text>
<line x1="435" y1="126" x2="460" y2="101" class="thin aux s14"/>
<text x="485" y="192" class="num small" text-anchor="middle">3</text>
<line x1="460" y1="101" x2="485" y2="88.5" class="thin aux s15"/>
<text x="510" y="192" class="num small" text-anchor="middle">4</text>
<line x1="485" y1="88.5" x2="510" y2="82.25" class="thin aux s16"/>
<text x="535" y="192" class="num small" text-anchor="middle">5</text>
<line x1="510" y1="82.25" x2="535" y2="79.125" class="thin aux s17"/>
<circle cx="435" cy="126" r="3.5" class="dot s13"/>
<circle cx="460" cy="101" r="3.5" class="dot s14"/>
<circle cx="485" cy="88.5" r="3.5" class="dot s15"/>
<circle cx="510" cy="82.25" r="3.5" class="dot s16"/>
<circle cx="535" cy="79.125" r="3.5" class="dot s17"/>
<text x="482" y="218" class="bn b tC s18" text-anchor="middle">1-এর দিকে যায়</text>
</svg>
:::

::: formula অসীম ধারার সমষ্টি বলতে কী বোঝায়
$n$ যত ইচ্ছা বড় করলে $S_n$ যদি একটি **নির্দিষ্ট সংখ্যা** $S$ এর যত ইচ্ছা কাছে যায়, তবে $S$ হলো অসীম ধারাটির সমষ্টি। এমন কোনো নির্দিষ্ট সংখ্যা না থাকলে ধারাটির সমষ্টি নেই।
:::

::: compare আংশিক সমষ্টি দেখে সিদ্ধান্ত
| ধারা | $S_n$ | $n$ বাড়লে $S_n$ | সমষ্টি |
|---|---|---|---|
| $1+2+3+4+\cdots$ | $\dfrac{n(n+1)}2$ | সীমাহীনভাবে বাড়ে | নেই |
| $1-1+1-1+\cdots$ | $1$ বা $0$ | $1$ ও $0$ এর মধ্যে দোলে | নেই |
| $\dfrac12+\dfrac14+\dfrac18+\cdots$ | $1-\dfrac1{2^n}$ | $1$ এর কাছে যায় | $1$ |
:::

::: warn
"$S_n$ বাড়ছে, তাই সমষ্টি নেই" — এই যুক্তি ভুল। $\dfrac12+\dfrac14+\dfrac18+\cdots$ ধারাতেও $S_n$ প্রতিবার বাড়ে, কিন্তু কখনো $1$ ছাড়ায় না, তাই সমষ্টি আছে। আসল প্রশ্ন হলো $S_n$ **একটি নির্দিষ্ট সংখ্যার** যত ইচ্ছা কাছে যায় কি না।
:::

যেকোনো অসীম ধারায় নিচের ধাপগুলো চলে। গুণোত্তর ধারায় শুধু $r$ দেখেই সিদ্ধান্ত নেওয়া যায়, সেটি ৭.২-এ।

::: steps অসীম ধারার সমষ্টি আছে কি না পরীক্ষা
1. **ধরন চেনো:** অন্তর সমান (সমান্তর), নাকি অনুপাত সমান (গুণোত্তর)?
2. **$S_n$ বের করো:** প্রথম $n$ পদের সমষ্টির সূত্র বসাও, অথবা $S_1,S_2,S_3,\ldots$ হিসাব করে ধাঁচ খোঁজো।
3. **$n$ বড় করো:** $S_n$ কি কোনো একটি নির্দিষ্ট সংখ্যার দিকে যায়?
4. **সিদ্ধান্ত নাও:** গেলে সেই সংখ্যাটিই সমষ্টি। না গেলে (যেমন সীমাহীনভাবে বাড়লে, কিংবা $1$ ও $0$ এর মতো আলাদা মানে বারবার ফিরে এলে) সমষ্টি নেই।
:::
