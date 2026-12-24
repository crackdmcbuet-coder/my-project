::: goals
- পূর্ণসাংখ্যিক, মূলদ ও অমূলদ সূচকের অর্থ ব্যাখ্যা করতে পারবে।
- মূলদ ও অমূলদ সূচকের সূত্র প্রমাণ করতে এবং অঙ্কে প্রয়োগ করতে পারবে।
- সূচক ও লগারিদমের সম্পর্ক ব্যাখ্যা করতে পারবে; লগারিদমের সূত্র প্রমাণ ও প্রয়োগ করতে পারবে।
- লগারিদমের ভিত্তি পরিবর্তন করতে পারবে।
- সূচকীয়, লগারিদমীয় ও পরমমান ফাংশনের ধারণা ব্যাখ্যা করে সমস্যা সমাধান করতে পারবে।
- এই তিন রকম ফাংশনের লেখচিত্র আগ্রহ নিয়ে আঁকতে এবং লেখচিত্রের সাহায্যে ফাংশন উপস্থাপন করতে পারবে।
- ক্যালকুলেটরের সাহায্যে লগ ও প্রতিলগ বের করতে পারবে।
:::

## ৯.১ পূর্ণসাংখ্যিক সূচক ও সূচকের সূত্র

ব্যাংকে রাখা $1000$ টাকা বছরে $10\%$ চক্রবৃদ্ধি মুনাফা পেলে প্রতি বছর তা আগের বছরের $1.1$ গুণ হয়। তিন বছর পরে তাই জমে $1000\times 1.1\times 1.1\times 1.1 = 1331$ টাকা। দেশের জনসংখ্যাও অনেকটা এভাবেই বাড়ে: যত মানুষ, বৃদ্ধিও তত বেশি। যেখানে একই গুণ বারবার ঘটে, সেখানেই লাগে **সূচক**। আর “কত বছরে টাকা দ্বিগুণ হবে?” এমন উল্টো প্রশ্নের উত্তর দেয় **লগারিদম**।

::: fig চিত্র: প্রতি ধাপে দ্বিগুণ হলে $n$ ধাপ পরে পরিমাণ $2^n$
<svg viewBox="0 0 430 256" width="400" class="anim">
<line x1="40" y1="210" x2="410" y2="210" class="axis arrow"/>
<line x1="40" y1="210" x2="40" y2="18" class="axis arrow"/>
<rect x="62" y="200" width="40" height="10" rx="0" class="fillA sA s1"/>
<text x="82" y="193" class="num b s1" text-anchor="middle">1</text>
<text x="82" y="227" class="num" text-anchor="middle">0</text>
<rect x="128" y="190" width="40" height="20" rx="0" class="fillA sA s2"/>
<text x="148" y="183" class="num b s2" text-anchor="middle">2</text>
<text x="148" y="227" class="num" text-anchor="middle">1</text>
<text x="115" y="203" class="num tB small s2" text-anchor="middle">×2</text>
<rect x="194" y="170" width="40" height="40" rx="0" class="fillA sA s3"/>
<text x="214" y="163" class="num b s3" text-anchor="middle">4</text>
<text x="214" y="227" class="num" text-anchor="middle">2</text>
<text x="181" y="198" class="num tB small s3" text-anchor="middle">×2</text>
<rect x="260" y="130" width="40" height="80" rx="0" class="fillA sA s4"/>
<text x="280" y="123" class="num b s4" text-anchor="middle">8</text>
<text x="280" y="227" class="num" text-anchor="middle">3</text>
<text x="247" y="188" class="num tB small s4" text-anchor="middle">×2</text>
<rect x="326" y="50" width="40" height="160" rx="0" class="fillA sA s5"/>
<text x="346" y="43" class="num b s5" text-anchor="middle">16</text>
<text x="346" y="227" class="num" text-anchor="middle">4</text>
<text x="313" y="168" class="num tB small s5" text-anchor="middle">×2</text>
<text x="225" y="248" class="bn" text-anchor="middle">কত ধাপ পরে (n)</text>
<text x="52" y="24" class="bn" text-anchor="start">পরিমাণ</text>
</svg>
:::

::: steps এক নজরে পুরো অধ্যায়
1. **সূচক (৯.১–৯.৩):** $a^n$ মানে কী, তা প্রথমে পূর্ণসংখ্যা, তারপর ভগ্নাংশ ও অমূলদ $n$-এর জন্য জানবে; সূত্রগুলো প্রমাণ করে অঙ্কে লাগাবে।
2. **লগারিদম (৯.৪):** $2^3=8$ কথাটিই উল্টো দিক থেকে লিখলে $\log_2 8=3$। তাই সূচকের সূত্র কাজে লাগিয়েই লগের সূত্রগুলো প্রমাণ করা যায়।
3. **ফাংশন (৯.৫–৯.৭):** সূচককে চলক ধরলে $y=a^x$; এর বিপরীত ফাংশন $y=\log_a x$। সঙ্গে থাকবে পরমমান ফাংশন এবং ডোমেন-রেঞ্জ।
4. **লেখচিত্র (৯.৮):** ফাংশনগুলোকে ছবিতে আঁকবে এবং ছবি দেখে তাদের স্বভাব বুঝবে।
:::

### চারটি সংখ্যার সেট

সূত্রের সঙ্গে লেখা থাকে “$a\in R$”, “$n\in N$” এমন শর্ত। শর্ত পড়তে হলে চারটি প্রতীক চিনতে হবে।

::: formula সেটের প্রতীক
- $N$ = সকল **স্বাভাবিক সংখ্যার** সেট: $1, 2, 3, \ldots$
- $Z$ = সকল **পূর্ণসংখ্যার** সেট: $\ldots, -2, -1, 0, 1, 2, \ldots$
- $Q$ = সকল **মূলদ সংখ্যার** সেট: যেসব সংখ্যা $\dfrac pq$ আকারে লেখা যায় ($p, q$ পূর্ণসংখ্যা, $q\neq 0$)
- $R$ = সকল **বাস্তব সংখ্যার** সেট: মূলদ ও অমূলদ সব মিলিয়ে
:::

::: fig চিত্র: $N\subset Z\subset Q\subset R$; $R$ এর ভেতরে কিন্তু $Q$ এর বাইরে যারা, তারা অমূলদ
<svg viewBox="0 0 440 230" width="420" class="anim">
<rect x="6" y="8" width="428" height="214" rx="12" class="fillW sA s4"/>
<rect x="20" y="40" width="290" height="168" rx="12" class="fillA sA s3"/>
<rect x="34" y="74" width="206" height="120" rx="12" class="fillB sB s2"/>
<rect x="48" y="112" width="122" height="66" rx="12" class="fillC sC s1"/>
<text x="62" y="134" class="lbl b tC s1" text-anchor="middle">N</text>
<text x="114" y="160" class="num s1" text-anchor="middle">1, 2, 3, …</text>
<text x="50" y="96" class="lbl b tB s2" text-anchor="middle">Z</text>
<text x="206" y="140" class="num s2" text-anchor="middle">0</text>
<text x="206" y="160" class="num s2" text-anchor="middle">−1, −2</text>
<text x="36" y="62" class="lbl b tA s3" text-anchor="middle">Q</text>
<text x="276" y="112" class="num s3" text-anchor="middle">½</text>
<text x="276" y="136" class="num s3" text-anchor="middle">−¾</text>
<text x="276" y="160" class="num s3" text-anchor="middle">0.6</text>
<text x="22" y="31" class="lbl b s4" text-anchor="middle">R</text>
<text x="372" y="92" class="bn s4" text-anchor="middle">অমূলদ</text>
<text x="372" y="118" class="num s4" text-anchor="middle">√2</text>
<text x="372" y="140" class="num s4" text-anchor="middle">√5</text>
<text x="372" y="162" class="num s4" text-anchor="middle">π</text>
</svg>
:::

এই অংশে সূচকের ক্ষেত্রও এই ক্রমে বড়ো হবে: প্রথমে $n\in N$, তারপর $n\in Z$। সূচক $Q$-এর সদস্য হলে কী হয়, তা পাবে ৯.২-এ।

### $a^n$ এর অর্থ: ভিত্তি ও সূচক

::: concept বারবার গুণের সংক্ষিপ্ত রূপ
$3+3+3+3$ না লিখে আমরা লিখি $4\times 3$। একইভাবে $3\cdot 3\cdot 3\cdot 3$ না লিখে লিখি $3^4$। নিচের সংখ্যাটি বলে **কাকে** গুণ করছি, ওপরের ছোটো সংখ্যাটি বলে গুণে সেটি **কতবার** আছে।
:::

::: fig চিত্র: $3^4$ এর ভিত্তি $3$, সূচক $4$
<svg viewBox="0 0 400 176" width="390" class="anim">
<text x="120" y="120" class="num tA s1" text-anchor="middle" style="font-size:46px">3</text>
<text x="147" y="92" class="num tB s2" text-anchor="middle" style="font-size:26px">4</text>
<line x1="78" y1="142" x2="106" y2="122" class="aux arrow s1"/>
<text x="74" y="160" class="bn tA s1" text-anchor="middle">ভিত্তি (নিধান)</text>
<line x1="196" y1="52" x2="162" y2="78" class="hl arrow s2"/>
<text x="200" y="34" class="bn tB s2" text-anchor="middle">সূচক (ঘাত)</text>
<text x="188" y="118" class="num big s3" text-anchor="middle">=</text>
<rect x="212" y="94" width="32" height="34" rx="4" class="fillA sA s3"/>
<text x="228" y="117" class="num s3" text-anchor="middle">3</text>
<rect x="258" y="94" width="32" height="34" rx="4" class="fillA sA s3"/>
<text x="274" y="117" class="num s3" text-anchor="middle">3</text>
<text x="251" y="116" class="num b s3" text-anchor="middle">·</text>
<rect x="304" y="94" width="32" height="34" rx="4" class="fillA sA s3"/>
<text x="320" y="117" class="num s3" text-anchor="middle">3</text>
<text x="297" y="116" class="num b s3" text-anchor="middle">·</text>
<rect x="350" y="94" width="32" height="34" rx="4" class="fillA sA s3"/>
<text x="366" y="117" class="num s3" text-anchor="middle">3</text>
<text x="343" y="116" class="num b s3" text-anchor="middle">·</text>
<path d="M212 136 v8 h170 v-8" class="thin s4"/>
<text x="297" y="162" class="bn s4" text-anchor="middle">4 টি উৎপাদক, গুণফল 81</text>
</svg>
:::

::: formula সংজ্ঞা ১ ও ২: ধনাত্মক পূর্ণসাংখ্যিক সূচক
সকল $a\in R$ এর জন্য

- **সংজ্ঞা ১:** $a^1=a$
- **সংজ্ঞা ২:** $a^n=\underbrace{a\cdot a\cdot a\cdots a}_{n\text{ সংখ্যক উৎপাদক}}$, যেখানে $n\in N,\ n>1$

$a^n$ হলো $a$ এর $n$ ঘাত। এখানে $a$ কে বলে **নিধান বা ভিত্তি** (base), $n$ কে বলে **ঘাত বা সূচক** (exponent)।
:::

::: example অতিরিক্ত উদাহরণ: ভিত্তি ও সূচক চেনা
ভিত্তি ও সূচক বলো এবং মান বের করো: (ক) $3^4$  (খ) $\left(\dfrac23\right)^4$  (গ) $(-2)^4$  (ঘ) $-2^4$

::: sol
**(ক)** ভিত্তি $3$, সূচক $4$; $\ 3^4=3\cdot3\cdot3\cdot3=81$

**(খ)** ভিত্তি $\dfrac23$, সূচক $4$; $\ \left(\dfrac23\right)^4=\dfrac23\cdot\dfrac23\cdot\dfrac23\cdot\dfrac23=\dfrac{16}{81}$

**(গ)** ভিত্তি $-2$, সূচক $4$; $\ (-2)^4=(-2)(-2)(-2)(-2)=16$

**(ঘ)** বন্ধনী নেই, তাই ভিত্তি শুধু $2$, সূচক $4$; ঋণ চিহ্নটি বাইরে থাকে: $\ -2^4=-(2\cdot2\cdot2\cdot2)=-16$
:::
:::

::: warn
$(-2)^4=16$ কিন্তু $-2^4=-16$। আবার $\left(\dfrac23\right)^4=\dfrac{16}{81}$ কিন্তু $\dfrac{2^4}{3}=\dfrac{16}{3}$। ঋণাত্মক সংখ্যা বা ভগ্নাংশের ঘাত নিতে **বন্ধনী বাদ দেবে না**।
:::

### অমূলদ সূচক

::: concept যাকে সরাসরি গোনা যায় না, তার কাছে পৌঁছানো
$3^4$ মানে চারটি $3$ এর গুণ। কিন্তু $3^{\sqrt5}$? $\sqrt5$ সংখ্যক $3$ তো নেওয়া যায় না। তাই অন্য পথ: $\sqrt5=2.236067977\cdots$ এর কাছাকাছি **মূলদ** সংখ্যা নিই, যেমন $2.23$, $2.236$, … । ক্যালকুলেটরে এদের জন্য $3^p$ এর মান মেলে। $p$ যত $\sqrt5$ এর কাছে যায়, $3^p$ তত একটি নির্দিষ্ট সংখ্যার কাছে যায়। সেই সংখ্যাটিই $3^{\sqrt5}$।
:::

::: formula অমূলদ সূচকের অর্থ
$a>0$ এবং $x$ অমূলদ হলে $a^x$ এর মান এমনভাবে স্থির করা হয় যেন $x$ এর মূলদ আসন্ন মান $p$ এর জন্য $a^p$ এর মান $a^x$ এর মানের আসন্ন হয়।
:::

::: example উদাহরণ: $3^{\sqrt5}$ এর মানের দিকে এগোনো
$\sqrt5$ এর সাতটি আসন্ন মান নিয়ে $3^{\sqrt5}$ এর মান অনুমান করো।

::: sol
$\sqrt5=2.236067977\cdots$ থেকে একটি একটি করে দশমিক অঙ্ক বাড়িয়ে $p_1, p_2, \ldots, p_7$ নিই। প্রতিটির জন্য $q=3^p$ ক্যালকুলেটরে বের করি (বাড়তি অঙ্ক কেটে বাদ দেওয়া হয়েছে)।

| ধাপ | $\sqrt5$ এর আসন্ন মান $p$ | $q=3^p$ | $3^{\sqrt5}-q$ (প্রায়) |
|---|---|---|---|
| $1$ | $p_1=2.23$ | $q_1=11.5872505$ | $0.0775$ |
| $2$ | $p_2=2.236$ | $q_2=11.6638822$ | $0.00087$ |
| $3$ | $p_3=2.2360$ | $q_3=11.6638822$ | $0.00087$ |
| $4$ | $p_4=2.23606$ | $q_4=11.66465109$ | $0.00010$ |
| $5$ | $p_5=2.236067$ | $q_5=11.6647407$ | $0.000013$ |
| $6$ | $p_6=2.2360679$ | $q_6=11.6647523$ | $0.000001$ |
| $7$ | $p_7=2.23606797$ | $q_7=11.6647532$ | $0.0000001$ |

$p_3$ এর নতুন অঙ্কটি $0$, তাই $p_3=p_2$ এবং $q_3=q_2$। শেষ কলামের ফাঁক দ্রুত শূন্যের দিকে যাচ্ছে।

**উত্তর:** $3^{\sqrt5}=11.6647533\cdots$
:::
:::

::: fig চিত্র: দুই দিকের মূলদ $p$ থেকে $\sqrt5$ এর দিকে এগোলে $3^p$ এগোয় $11.66\ldots$ এর দিকে (অক্ষ দুটি $1.9$ ও $8$ থেকে শুরু)
<svg viewBox="0 0 466 318" width="430" class="anim">
<line x1="70" y1="226" x2="420" y2="226" class="grid"/>
<line x1="70" y1="190" x2="420" y2="190" class="grid"/>
<line x1="70" y1="154" x2="420" y2="154" class="grid"/>
<line x1="70" y1="118" x2="420" y2="118" class="grid"/>
<line x1="70" y1="82" x2="420" y2="82" class="grid"/>
<line x1="70" y1="262" x2="440" y2="262" class="axis arrow"/>
<line x1="70" y1="262" x2="70" y2="22" class="axis arrow"/>
<text x="450" y="266" class="lbl" text-anchor="middle">p</text>
<text x="70" y="17" class="num" text-anchor="middle">3<tspan dy="-6" font-size="75%">p</tspan></text>
<text x="62" y="230" class="num small" text-anchor="end">9</text>
<text x="62" y="194" class="num small" text-anchor="end">10</text>
<text x="62" y="158" class="num small" text-anchor="end">11</text>
<text x="62" y="122" class="num small" text-anchor="end">12</text>
<text x="62" y="86" class="num small" text-anchor="end">13</text>
<line x1="140" y1="262" x2="140" y2="226" class="dash thin s1"/>
<circle cx="140.0" cy="226.0" r="3.5" class="dot s1"/>
<text x="140" y="278" class="num small s1" text-anchor="middle">2</text>
<line x1="420" y1="262" x2="420" y2="47.202" class="dash thin s1"/>
<circle cx="420.0" cy="47.2" r="3.5" class="dot s1"/>
<text x="420" y="278" class="num small s1" text-anchor="middle">2.4</text>
<line x1="210" y1="262" x2="210" y2="188.376" class="dash thin s2"/>
<circle cx="210.0" cy="188.4" r="3.5" class="dot s2"/>
<text x="210" y="278" class="num small s2" text-anchor="middle">2.1</text>
<line x1="350" y1="262" x2="350" y2="99.5139" class="dash thin s2"/>
<circle cx="350.0" cy="99.5" r="3.5" class="dot s2"/>
<text x="350" y="278" class="num small s2" text-anchor="middle">2.3</text>
<line x1="280" y1="262" x2="280" y2="146.383" class="dash thin s3"/>
<circle cx="280.0" cy="146.4" r="3.5" class="dot s3"/>
<text x="280" y="278" class="num small s3" text-anchor="middle">2.2</text>
<line x1="305.248" y1="296" x2="305.248" y2="130.069" class="hl s4"/>
<line x1="305.248" y1="130.069" x2="70" y2="130.069" class="hl s5"/>
<text x="308.248" y="310" class="num tB s4" text-anchor="middle">√5 = 2.236…</text>
<text x="78" y="145" class="num small tB s5" text-anchor="start">11.66…</text>
<polyline points="84.0,253.3 98.0,246.7 112.0,239.9 126.0,233.0 140.0,226.0 154.0,218.8 168.0,211.4 182.0,203.9 196.0,196.2 210.0,188.4 224.0,180.3 238.0,172.1 252.0,163.7 266.0,155.2 280.0,146.4 294.0,137.4 308.0,128.3 322.0,118.9 336.0,109.3 350.0,99.5 364.0,89.5 378.0,79.3 392.0,68.8 406.0,58.1 420.0,47.2" pathLength="1" class="draw s6 aux"/>
<circle cx="305.2" cy="130.1" r="4.5" class="fillB sB s5"/>
</svg>
:::

::: warn
অমূলদ সূচকে শর্ত $a>0$, শুধু $a\neq0$ নয়। আসন্ন মান $p$ ভগ্নাংশ; ভিত্তি ঋণাত্মক হলে অনেক $p$ এর জন্য $a^p$ বাস্তব সংখ্যাই হয় না, যেমন $(-3)^{\frac12}=\sqrt{-3}$।
:::

### সূত্র ১: এক ঘাত করে বাড়া

::: formula সূত্র ১
$a\in R$ এবং $n\in N$ হলে
$$a^1=a,\qquad a^{n+1}=a^n\cdot a$$
:::

**প্রমাণ:** সংজ্ঞা ১ থেকে $a^1=a$। আবার $a^{n+1}$ মানে $(n+1)$ টি $a$ এর গুণ। প্রথম $n$ টিকে এক দলে নিলে পড়ে থাকে একটি $a$:
$$a^{n+1}=\underbrace{(a\cdot a\cdots a)}_{n\text{ সংখ্যক}}\cdot\, a=a^n\cdot a\qquad\textbf{(\text{প্রমাণিত})}$$

যেমন, $2^5=32$ জানা থাকলে $2^6=32\times2=64$। সূত্রটি ছোটো, কিন্তু পরের সব আরোহ প্রমাণে এটিই মূল হাতিয়ার।

::: steps গাণিতিক আরোহ পদ্ধতি যেভাবে চলে
1. **শুরু:** দেখাও, উক্তিটি $n=1$ এর জন্য সত্য।
2. **আরোহ কল্পনা:** ধরে নাও, উক্তিটি $n=k$ এর জন্য সত্য ($k\in N$)।
3. **পরের ধাপ:** ধাপ ২ কাজে লাগিয়ে দেখাও, উক্তিটি $n=k+1$ এর জন্যও সত্য।
4. **সিদ্ধান্ত:** তাহলে $1$ থেকে $2$, $2$ থেকে $3$, … এভাবে উক্তিটি সকল $n\in N$ এর জন্য সত্য।
:::

### সূত্র ২: গুণ করলে সূচক যোগ হয়

::: concept গুনে দেখো
$a^3\cdot a^4$ এ প্রথম দলে $3$ টি $a$, দ্বিতীয় দলে $4$ টি। দুই দল পাশাপাশি রাখলে মোট $3+4=7$ টি $a$ এর গুণ। তাই $a^3\cdot a^4=a^7$।
:::

::: fig চিত্র: $a^3\cdot a^4=a^{3+4}=a^7$
<svg viewBox="0 0 370 190" width="360" class="anim">
<rect x="24" y="40" width="34" height="34" rx="4" class="fillA sA s1"/>
<text x="41" y="63" class="lbl s1" text-anchor="middle">a</text>
<rect x="62" y="40" width="34" height="34" rx="4" class="fillA sA s1"/>
<text x="79" y="63" class="lbl s1" text-anchor="middle">a</text>
<rect x="100" y="40" width="34" height="34" rx="4" class="fillA sA s1"/>
<text x="117" y="63" class="lbl s1" text-anchor="middle">a</text>
<rect x="186" y="40" width="34" height="34" rx="4" class="fillB sB s2"/>
<text x="203" y="63" class="lbl s2" text-anchor="middle">a</text>
<rect x="224" y="40" width="34" height="34" rx="4" class="fillB sB s2"/>
<text x="241" y="63" class="lbl s2" text-anchor="middle">a</text>
<rect x="262" y="40" width="34" height="34" rx="4" class="fillB sB s2"/>
<text x="279" y="63" class="lbl s2" text-anchor="middle">a</text>
<rect x="300" y="40" width="34" height="34" rx="4" class="fillB sB s2"/>
<text x="317" y="63" class="lbl s2" text-anchor="middle">a</text>
<text x="79" y="28" class="bn tA s1" text-anchor="middle">3 টি</text>
<text x="260" y="28" class="bn tB s2" text-anchor="middle">4 টি</text>
<text x="162" y="63" class="num big s2" text-anchor="middle">×</text>
<rect x="54" y="112" width="34" height="34" rx="4" class="fillA sA s3"/>
<text x="71" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="92" y="112" width="34" height="34" rx="4" class="fillA sA s3"/>
<text x="109" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="130" y="112" width="34" height="34" rx="4" class="fillA sA s3"/>
<text x="147" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="168" y="112" width="34" height="34" rx="4" class="fillB sB s3"/>
<text x="185" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="206" y="112" width="34" height="34" rx="4" class="fillB sB s3"/>
<text x="223" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="244" y="112" width="34" height="34" rx="4" class="fillB sB s3"/>
<text x="261" y="135" class="lbl s3" text-anchor="middle">a</text>
<rect x="282" y="112" width="34" height="34" rx="4" class="fillB sB s3"/>
<text x="299" y="135" class="lbl s3" text-anchor="middle">a</text>
<line x1="79" y1="80" x2="109" y2="106" class="thin arrow s3"/>
<line x1="260" y1="80" x2="243" y2="106" class="thin arrow s3"/>
<path d="M54 152 v8 h262 v-8" class="thin s4"/>
<text x="185" y="180" class="bn b s4" text-anchor="middle">3 + 4 = 7 টি</text>
</svg>
:::

::: formula সূত্র ২: সূচকের মৌলিক সূত্র
$a\in R$ এবং $m, n\in N$ হলে
$$a^m\cdot a^n=a^{m+n}$$
:::

**প্রমাণ (গাণিতিক আরোহ পদ্ধতি):** যেকোনো একটি $m\in N$ স্থির রাখি এবং $n$ কে চলক ধরি। খোলা বাক্যটি হলো
$$a^m\cdot a^n=a^{m+n}\qquad\cdots(1)$$

**ধাপ ১:** $n=1$ হলে, বামপক্ষ $=a^m\cdot a^1=a^m\cdot a=a^{m+1}=$ ডানপক্ষ [সূত্র ১]। সুতরাং $n=1$ এর জন্য $(1)$ সত্য।

**ধাপ ২:** ধরি, $n=k$ এর জন্য $(1)$ সত্য; অর্থাৎ $a^m\cdot a^k=a^{m+k}$।

**ধাপ ৩:** $n=k+1$ হলে,
$$\begin{aligned}
a^m\cdot a^{k+1}&=a^m\cdot(a^k\cdot a) &&[\text{সূত্র ১}]\\
&=(a^m\cdot a^k)\cdot a &&[\text{গুণের সহযোজন বিধি}]\\
&=a^{m+k}\cdot a &&[\text{আরোহ কল্পনা}]\\
&=a^{(m+k)+1}=a^{m+(k+1)} &&[\text{সূত্র ১}]
\end{aligned}$$
অর্থাৎ $n=k+1$ এর জন্যও $(1)$ সত্য।

$m$ যেকোনো স্বাভাবিক সংখ্যা ছিল। তাই আরোহ পদ্ধতি অনুযায়ী সকল $m, n\in N$ এর জন্য $a^m\cdot a^n=a^{m+n}$। **(প্রমাণিত)**

::: warn
সূচক যোগ হয় শুধু **একই ভিত্তির গুণে**।

- $2^3\cdot 3^2\neq 6^5$, কারণ ভিত্তি আলাদা ($8\cdot 9=72$, কিন্তু $6^5=7776$)।
- $2^3+2^2\neq 2^5$, কারণ এটি যোগ, গুণ নয় ($8+4=12$, কিন্তু $2^5=32$)।
:::

### সূত্র ৩: ভাগ করলে সূচক বিয়োগ হয়

::: concept কাটাকাটি করে দেখো
$\dfrac{a^5}{a^3}$ এ ওপরে $5$ টি, নিচে $3$ টি $a$। তিন জোড়া কাটলে **ওপরে** থাকে $5-3=2$ টি, তাই ফল $a^2$। $\dfrac{a^3}{a^5}$ এ কাটার পরে $2$ টি $a$ থাকে **নিচে**, তাই ফল $\dfrac1{a^2}$। যেদিকে সূচক বড়ো, বাকিটা সেদিকেই থাকে।
:::

::: formula সূত্র ৩
$a\in R,\ a\neq0$ এবং $m, n\in N,\ m\neq n$ হলে
$$\frac{a^m}{a^n}=\begin{cases}a^{m-n}, & \text{যখন } m>n\\[6pt] \dfrac{1}{a^{n-m}}, & \text{যখন } m<n\end{cases}$$
:::

**প্রমাণ:** ভাগের সংজ্ঞা কাজে লাগবে: $c\neq0$ হলে $b\cdot c=d$ থেকে $\dfrac dc=b$। এখানে $a\neq0$ বলে $a$ এর কোনো ঘাতই শূন্য নয়, তাই এদের দিয়ে ভাগ করা যায়।

**(১) যখন $m>n$:** তখন $m-n\in N$, তাই সূত্র ২ খাটে।
$$a^{m-n}\cdot a^n=a^{(m-n)+n}=a^m\qquad\therefore\ \frac{a^m}{a^n}=a^{m-n}\quad[\text{ভাগের সংজ্ঞা}]$$

**(২) যখন $m<n$:** তখন $n-m\in N$।
$$a^{n-m}\cdot a^m=a^{(n-m)+m}=a^n\qquad\therefore\ \frac{a^m}{a^n}=\frac{a^m}{a^{n-m}\cdot a^m}=\frac1{a^{n-m}}\qquad\textbf{(\text{প্রমাণিত})}$$

পাঠ্যবইয়ের দ্রষ্টব্যে (পৃষ্ঠা ১৯৬) এই সূত্রটিও আরোহ পদ্ধতিতে প্রমাণ করতে বলা হয়েছে। চলো, করে ফেলি।

::: task দ্রষ্টব্য (পাঠ্যবই পৃষ্ঠা ১৯৬): সূত্র ৩ এর আরোহ প্রমাণ
গাণিতিক আরোহ পদ্ধতিতে সূত্র ৩ প্রমাণ করো।

::: sol
$a\neq0$; তাই $a$ এর যেকোনো ঘাত দিয়ে ভাগ করা যায়।

**(১) $m>n$:** $m-n=r$ ধরি; তাহলে $r\in N$ এবং $m=n+r$। $n$ স্থির রেখে $r$ এর ওপর আরোহ করে দেখাব,
$$\frac{a^{n+r}}{a^n}=a^r\qquad\cdots(1)$$

*$r=1$ হলে:* $\dfrac{a^{n+1}}{a^n}=\dfrac{a^n\cdot a}{a^n}=a=a^1$ [সূত্র ১]। সুতরাং $(1)$ সত্য।

*ধরি, $r=k$ এর জন্য $(1)$ সত্য;* অর্থাৎ $\dfrac{a^{n+k}}{a^n}=a^k$। তাহলে $r=k+1$ এর জন্য
$$\begin{aligned}
\frac{a^{n+k+1}}{a^n}&=\frac{a^{n+k}\cdot a}{a^n} &&[\text{সূত্র ১}]\\
&=\frac{a^{n+k}}{a^n}\cdot a\\
&=a^k\cdot a &&[\text{আরোহ কল্পনা}]\\
&=a^{k+1} &&[\text{সূত্র ১}]
\end{aligned}$$
সুতরাং সকল $r\in N$ এর জন্য $(1)$ সত্য। $r=m-n$ বসালে $\dfrac{a^m}{a^n}=a^{m-n}$।

**(২) $m<n$:** $n-m=r$ ধরি; তাহলে $r\in N$ এবং $n=m+r$। $m$ স্থির রেখে দেখাব,
$$\frac{a^m}{a^{m+r}}=\frac1{a^r}\qquad\cdots(2)$$

*$r=1$ হলে:* $\dfrac{a^m}{a^{m+1}}=\dfrac{a^m}{a^m\cdot a}=\dfrac1a=\dfrac1{a^1}$। সুতরাং $(2)$ সত্য।

*ধরি, $r=k$ এর জন্য $(2)$ সত্য।* তাহলে $r=k+1$ এর জন্য
$$\begin{aligned}
\frac{a^m}{a^{m+k+1}}&=\frac{a^m}{a^{m+k}\cdot a} &&[\text{সূত্র ১}]\\
&=\frac{a^m}{a^{m+k}}\cdot\frac1a\\
&=\frac1{a^k}\cdot\frac1a &&[\text{আরোহ কল্পনা}]\\
&=\frac1{a^k\cdot a}=\frac1{a^{k+1}} &&[\text{সূত্র ১}]
\end{aligned}$$
সুতরাং সকল $r\in N$ এর জন্য $(2)$ সত্য। $r=n-m$ বসালে $\dfrac{a^m}{a^n}=\dfrac1{a^{n-m}}$। **(প্রমাণিত)**
:::
:::
