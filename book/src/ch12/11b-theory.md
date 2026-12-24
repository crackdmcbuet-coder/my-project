### ক্ষেত্রফল ও পরিসীমার সমস্যা

::: concept বাইরের রাস্তা মানে দুই দিকেই বাড়ে
বাগানের বাইরে চারদিকে $2$ মিটার চওড়া রাস্তা থাকলে দৈর্ঘ্যের বাঁ দিকে $2$ ও ডান দিকে $2$, মোট $4$ মিটার বাড়ে। প্রস্থও একইভাবে উপরে-নিচে মিলে $4$ মিটার বাড়ে। বড় আয়ত থেকে বাগানটুকু বাদ দিলে যা থাকে, সেটিই রাস্তা।
:::

::: formula বাইরে চারদিকে $d$ চওড়া রাস্তার ক্ষেত্রফল
বাগানের দৈর্ঘ্য $x$, প্রস্থ $y$ হলে
$$\text{রাস্তার ক্ষেত্রফল}=(x+2d)(y+2d)-xy$$
:::

::: example উদাহরণ ১৪ (সৃজনশীল ধাঁচ)
একটি আয়তাকার বাগানের প্রস্থের দ্বিগুণ, দৈর্ঘ্য অপেক্ষা $10$ মিটার বেশি এবং বাগানটির পরিসীমা $100$ মিটার। বাগানের সীমানার বাইরে চারদিকে $2$ মিটার চওড়া রাস্তা আছে। রাস্তাটি ইট দিয়ে তৈরি করতে প্রতি বর্গমিটারে $110$ টাকা খরচ হয়।

(ক) বাগানের দৈর্ঘ্য $x$ মিটার ও প্রস্থ $y$ মিটার ধরে সমীকরণজোট গঠন করো।

(খ) বাগানটির দৈর্ঘ্য ও প্রস্থ নির্ণয় করো।

(গ) রাস্তাটি ইট দিয়ে তৈরি করতে মোট কত খরচ হবে?

::: sol
**(ক)** বাগানের দৈর্ঘ্য $x$ মিটার, প্রস্থ $y$ মিটার।

::: fig চিত্র: আয়তাকার বাগান
<svg viewBox="0 0 300 175" width="210">
<rect x="40" y="20" width="180" height="120" class="fillC"/>
<text x="130" y="85" class="bn" text-anchor="middle">বাগান</text>
<text x="130" y="161" class="bn" text-anchor="middle"><tspan class="lbl">x</tspan> মিটার</text>
<text x="230" y="85" class="bn"><tspan class="lbl">y</tspan> মিটার</text>
</svg>
:::

প্রস্থের দ্বিগুণ $2y$, যা দৈর্ঘ্য $x$ এর চেয়ে $10$ বেশি। আর পরিসীমা $2(x+y)$।
$$\begin{aligned}
2y&=x+10 \quad\cdots(1)\\
2(x+y)&=100 \quad\cdots(2)
\end{aligned}$$
এটিই নির্ণেয় সমীকরণজোট।

**(খ)** $(2)$ থেকে, $2x+2y=100$।

$(1)$ থেকে $2y=x+10$ বসিয়ে পাই,
$$\begin{aligned}
2x+x+10&=100\\
\text{বা, } 3x&=90\\
\therefore\ x&=30
\end{aligned}$$

$(1)$ এ $x=30$ বসিয়ে পাই,
$$\begin{aligned}
2y&=30+10\\
\text{বা, } 2y&=40\\
\therefore\ y&=20
\end{aligned}$$

**যাচাই:** $2\times 20=40=30+10$ এবং $2(30+20)=100$।

$\therefore$ বাগানটির দৈর্ঘ্য $30$ মিটার ও প্রস্থ $20$ মিটার।

**(গ)** রাস্তা প্রতি পাশে $2$ মিটার, তাই

রাস্তাসহ দৈর্ঘ্য $=30+2\times 2=34$ মিটার

রাস্তাসহ প্রস্থ $=20+2\times 2=24$ মিটার

::: fig চিত্র: চারদিকে $2$ মিটার রাস্তাসহ বাগান
<svg viewBox="0 0 420 270" width="380" class="anim">
<rect x="50" y="20" width="272" height="192" class="fillB s2"/>
<rect x="66" y="36" width="240" height="160" class="fillC s1"/>
<text x="186" y="110" class="bn s1" text-anchor="middle">বাগান</text>
<text x="186" y="188" class="bn s1" text-anchor="middle">30 মিটার</text>
<text x="298" y="110" class="bn s1" text-anchor="end">20 মিটার</text>
<line x1="50" y1="80" x2="66" y2="80" class="thick hl s3"/>
<line x1="46" y1="80" x2="40" y2="80" class="thin s3"/>
<text x="36" y="85" class="num tB s3" text-anchor="end">2 মি</text>
<line x1="110" y1="196" x2="110" y2="212" class="thick hl s3"/>
<text x="118" y="209" class="num small tB s3">2 মি</text>
<line x1="50" y1="230" x2="322" y2="230" class="aux arrow2 s4"/>
<text x="186" y="250" class="bn tA s4" text-anchor="middle">34 মিটার</text>
<line x1="338" y1="20" x2="338" y2="212" class="aux arrow2 s4"/>
<text x="348" y="120" class="bn tA s4">24 মিটার</text>
</svg>
:::

$$\begin{aligned}
\text{রাস্তার ক্ষেত্রফল}&=\text{রাস্তাসহ বাগানের ক্ষেত্রফল}-\text{বাগানের ক্ষেত্রফল}\\
&=(34\times 24-30\times 20)\text{ বর্গমিটার}\\
&=(816-600)\text{ বর্গমিটার}\\
&=216\text{ বর্গমিটার}
\end{aligned}$$

$\therefore$ মোট খরচ $=216\times 110=23760$ টাকা।

**উত্তর:** (ক) $2y=x+10,\ 2(x+y)=100$; (খ) দৈর্ঘ্য $30$ মিটার, প্রস্থ $20$ মিটার; (গ) $23760$ টাকা
:::
:::

::: tip রাস্তার ক্ষেত্রফল অন্যভাবে মেলানো
রাস্তাকে চারটি ফালিতে ভাগ করো। উপরে ও নিচে $34\times 2$ মাপের দুটি, পাশে $20\times 2$ মাপের দুটি। মোট $2\times 68+2\times 40=136+80=216$ বর্গমিটার, একই ফল।
:::

::: warn
- রাস্তাসহ দৈর্ঘ্য $30+2=32$ নয়, $30+4=34$ মিটার; রাস্তা দুই পাশেই আছে।
- রাস্তা বাগানের **ভেতরে** থাকলে উল্টোটা হয়: $d$ চওড়া রাস্তার জন্য ভেতরের দৈর্ঘ্য ও প্রস্থ $2d$ করে **কমে**। প্রশ্নে "বাইরে" না "ভেতরে", আগে দেখে নাও।
:::

### ঘড়ির কাঁটার সমস্যা

::: concept দুই কাঁটার দৌড়
ঘড়ির বৃত্তটি $60$টি ছোট ঘরে ভাগ করা। এক ঘণ্টায় মিনিটের কাঁটা $60$ ঘর ঘোরে, আর ঘণ্টার কাঁটা যায় মাত্র $5$ ঘর। তাই মিনিটের কাঁটা $\dfrac{60}{5}=12$ গুণ দ্রুত।

অর্থাৎ $y$ মিনিটে মিনিটের কাঁটা যায় $y$ ঘর, ঘণ্টার কাঁটা যায় $\dfrac{y}{12}$ ঘর। $2$টার সময় ঘণ্টার কাঁটা $10$ ঘর এগিয়ে আছে; মিনিটের কাঁটা পেছন থেকে দৌড়ে তাকে ধরে ফেললেই দুটি একটির উপর আরেকটি বসে।
:::

::: fig চিত্র: $2$টা থেকে শুরু করে কাঁটা দুটির মিলন ($x=2$); কমলা কাঁটা ঘণ্টার, নীল কাঁটা মিনিটের
<svg viewBox="0 0 530 270" width="500" class="anim">
<circle cx="125" cy="140" r="90" class="fillA"/>
<path d="M125.0 50.0L125.0 59.0M170.0 62.1L165.5 69.9M202.9 95.0L195.1 99.5M215.0 140.0L206.0 140.0M202.9 185.0L195.1 180.5M170.0 217.9L165.5 210.1M125.0 230.0L125.0 221.0M80.0 217.9L84.5 210.1M47.1 185.0L54.9 180.5M35.0 140.0L44.0 140.0M47.1 95.0L54.9 99.5M80.0 62.1L84.5 69.9"/>
<path d="M134.4 50.5L134.0 54.5M143.7 52.0L142.9 55.9M152.8 54.4L151.6 58.2M161.6 57.8L160.0 61.4M177.9 67.2L175.5 70.4M185.2 73.1L182.5 76.1M191.9 79.8L188.9 82.5M197.8 87.1L194.6 89.5M207.2 103.4L203.6 105.0M210.6 112.2L206.8 113.4M213.0 121.3L209.1 122.1M214.5 130.6L210.5 131.0M214.5 149.4L210.5 149.0M213.0 158.7L209.1 157.9M210.6 167.8L206.8 166.6M207.2 176.6L203.6 175.0M197.8 192.9L194.6 190.5M191.9 200.2L188.9 197.5M185.2 206.9L182.5 203.9M177.9 212.8L175.5 209.6M161.6 222.2L160.0 218.6M152.8 225.6L151.6 221.8M143.7 228.0L142.9 224.1M134.4 229.5L134.0 225.5M115.6 229.5L116.0 225.5M106.3 228.0L107.1 224.1M97.2 225.6L98.4 221.8M88.4 222.2L90.0 218.6M72.1 212.8L74.5 209.6M64.8 206.9L67.5 203.9M58.1 200.2L61.1 197.5M52.2 192.9L55.4 190.5M42.8 176.6L46.4 175.0M39.4 167.8L43.2 166.6M37.0 158.7L40.9 157.9M35.5 149.4L39.5 149.0M35.5 130.6L39.5 131.0M37.0 121.3L40.9 122.1M39.4 112.2L43.2 113.4M42.8 103.4L46.4 105.0M52.2 87.1L55.4 89.5M58.1 79.8L61.1 82.5M64.8 73.1L67.5 76.1M72.1 67.2L74.5 70.4M88.4 57.8L90.0 61.4M97.2 54.4L98.4 58.2M106.3 52.0L107.1 55.9M115.6 50.5L116.0 54.5" class="thin"/>
<text x="160.5" y="83.0" class="num small" text-anchor="middle">1</text>
<text x="186.5" y="109.0" class="num small" text-anchor="middle">2</text>
<text x="196.0" y="144.5" class="num small" text-anchor="middle">3</text>
<text x="186.5" y="180.0" class="num small" text-anchor="middle">4</text>
<text x="160.5" y="206.0" class="num small" text-anchor="middle">5</text>
<text x="125.0" y="215.5" class="num small" text-anchor="middle">6</text>
<text x="89.5" y="206.0" class="num small" text-anchor="middle">7</text>
<text x="63.5" y="180.0" class="num small" text-anchor="middle">8</text>
<text x="54.0" y="144.5" class="num small" text-anchor="middle">9</text>
<text x="63.5" y="109.0" class="num small" text-anchor="middle">10</text>
<text x="89.5" y="83.0" class="num small" text-anchor="middle">11</text>
<text x="125.0" y="73.5" class="num small" text-anchor="middle">12</text>
<line x1="125" y1="140" x2="161.4" y2="119.0" class="thick hl" style="stroke-width:6"/>
<line x1="125" y1="140" x2="125.0" y2="76.0" class="aux"/>
<circle cx="125" cy="140" r="3" class="dot"/>
<path d="M125.0 38.0 A 102 102 0 0 1 213.3 89.0" class="arc s1"/>
<text x="182" y="42" class="num tB s1">5<tspan class="lbl">x</tspan> ঘর</text>
<text x="125" y="258" class="bn b" text-anchor="middle">ঠিক 2টা</text>
<circle cx="375" cy="140" r="90" class="fillA s2"/>
<path d="M375.0 50.0L375.0 59.0M420.0 62.1L415.5 69.9M452.9 95.0L445.1 99.5M465.0 140.0L456.0 140.0M452.9 185.0L445.1 180.5M420.0 217.9L415.5 210.1M375.0 230.0L375.0 221.0M330.0 217.9L334.5 210.1M297.1 185.0L304.9 180.5M285.0 140.0L294.0 140.0M297.1 95.0L304.9 99.5M330.0 62.1L334.5 69.9" class="s2"/>
<path d="M384.4 50.5L384.0 54.5M393.7 52.0L392.9 55.9M402.8 54.4L401.6 58.2M411.6 57.8L410.0 61.4M427.9 67.2L425.5 70.4M435.2 73.1L432.5 76.1M441.9 79.8L438.9 82.5M447.8 87.1L444.6 89.5M457.2 103.4L453.6 105.0M460.6 112.2L456.8 113.4M463.0 121.3L459.1 122.1M464.5 130.6L460.5 131.0M464.5 149.4L460.5 149.0M463.0 158.7L459.1 157.9M460.6 167.8L456.8 166.6M457.2 176.6L453.6 175.0M447.8 192.9L444.6 190.5M441.9 200.2L438.9 197.5M435.2 206.9L432.5 203.9M427.9 212.8L425.5 209.6M411.6 222.2L410.0 218.6M402.8 225.6L401.6 221.8M393.7 228.0L392.9 224.1M384.4 229.5L384.0 225.5M365.6 229.5L366.0 225.5M356.3 228.0L357.1 224.1M347.2 225.6L348.4 221.8M338.4 222.2L340.0 218.6M322.1 212.8L324.5 209.6M314.8 206.9L317.5 203.9M308.1 200.2L311.1 197.5M302.2 192.9L305.4 190.5M292.8 176.6L296.4 175.0M289.4 167.8L293.2 166.6M287.0 158.7L290.9 157.9M285.5 149.4L289.5 149.0M285.5 130.6L289.5 131.0M287.0 121.3L290.9 122.1M289.4 112.2L293.2 113.4M292.8 103.4L296.4 105.0M302.2 87.1L305.4 89.5M308.1 79.8L311.1 82.5M314.8 73.1L317.5 76.1M322.1 67.2L324.5 70.4M338.4 57.8L340.0 61.4M347.2 54.4L348.4 58.2M356.3 52.0L357.1 55.9M365.6 50.5L366.0 54.5" class="thin s2"/>
<text x="410.5" y="83.0" class="num small s2" text-anchor="middle">1</text>
<text x="436.5" y="109.0" class="num small s2" text-anchor="middle">2</text>
<text x="446.0" y="144.5" class="num small s2" text-anchor="middle">3</text>
<text x="436.5" y="180.0" class="num small s2" text-anchor="middle">4</text>
<text x="410.5" y="206.0" class="num small s2" text-anchor="middle">5</text>
<text x="375.0" y="215.5" class="num small s2" text-anchor="middle">6</text>
<text x="339.5" y="206.0" class="num small s2" text-anchor="middle">7</text>
<text x="313.5" y="180.0" class="num small s2" text-anchor="middle">8</text>
<text x="304.0" y="144.5" class="num small s2" text-anchor="middle">9</text>
<text x="313.5" y="109.0" class="num small s2" text-anchor="middle">10</text>
<text x="339.5" y="83.0" class="num small s2" text-anchor="middle">11</text>
<text x="375.0" y="73.5" class="num small s2" text-anchor="middle">12</text>
<path d="M375.0 38.0 A 102 102 0 0 1 463.3 89.0" class="arc s3"/>
<path d="M463.3 89.0 A 102 102 0 0 1 467.8 97.6" class="thick hl s4"/>
<path d="M375.0 26.0 A 114 114 0 0 1 478.7 92.6" class="aux s3"/>
<text x="456" y="40" class="num tA s3"><tspan class="lbl">y</tspan> ঘর</text>
<text x="484" y="104" class="num tB small s4"><tspan class="lbl">y</tspan>/12</text>
<line x1="375" y1="140" x2="413.2" y2="122.6" class="thick hl s4" style="stroke-width:6"/>
<line x1="375" y1="140" x2="433.2" y2="113.4" class="aux s4"/>
<circle cx="375" cy="140" r="3" class="dot s2"/>
<text x="375" y="258" class="bn b s4" text-anchor="middle">2টা বেজে <tspan class="lbl">y</tspan> মিনিট: কাঁটা দুটি মিলেছে</text>
</svg>
:::

::: example উদাহরণ ১৫
ঘড়ির ঘণ্টা ও মিনিটের কাঁটা কতবার একটির উপর আরেকটি বসে? সময়গুলো নির্ণয় করো।

::: sol
ধরি, $x$টা বেজে $y$ মিনিটে কাঁটা দুটি মিলিত হয়। এখানে $x$ পূর্ণসংখ্যা: $x=0,1,2,\ldots,11$, যেখানে $0$ মানে $12$টা। কিন্তু $y$ ভগ্নাংশও হতে পারে।

**কাঁটার অবস্থান** ($12$ লেখা দাগ থেকে গোনা):

| কাঁটা | ঠিক $x$টায় | $y$ মিনিট পরে |
|---|---|---|
| ঘণ্টার কাঁটা | $5x$ ঘর | $5x+\dfrac{y}{12}$ ঘর |
| মিনিটের কাঁটা | $0$ ঘর | $y$ ঘর |

মিলিত হলে দুটির অবস্থান সমান:
$$\begin{aligned}
5x+\frac{y}{12}&=y\\[6pt]
\text{বা, } y-\frac{y}{12}&=5x\\[6pt]
\text{বা, } \frac{11y}{12}&=5x\\[6pt]
\therefore\ y&=\frac{60}{11}x
\end{aligned}$$

এখানে সমীকরণ একটিই, কিন্তু $x$ এর সম্ভাব্য মান মাত্র $12$টি। তাই প্রতিটি মান বসিয়ে $y$ বের করলেই সব সময় পাওয়া যায়:

| $x$ | মিলনের সময় | $x$ | মিলনের সময় |
|---|---|---|---|
| $0$ | $12$টা $0$ মিনিট | $6$ | $6$টা $32\frac{8}{11}$ মিনিট |
| $1$ | $1$টা $5\frac{5}{11}$ মিনিট | $7$ | $7$টা $38\frac{2}{11}$ মিনিট |
| $2$ | $2$টা $10\frac{10}{11}$ মিনিট | $8$ | $8$টা $43\frac{7}{11}$ মিনিট |
| $3$ | $3$টা $16\frac{4}{11}$ মিনিট | $9$ | $9$টা $49\frac{1}{11}$ মিনিট |
| $4$ | $4$টা $21\frac{9}{11}$ মিনিট | $10$ | $10$টা $54\frac{6}{11}$ মিনিট |
| $5$ | $5$টা $27\frac{3}{11}$ মিনিট | $11$ | $11$টা $60$ মিনিট $=12$টা |

$x=0$ ও $x=11$ দুটিতেই সময় $12$টা, অর্থাৎ একই মিলন। তাই $12$টি মান থেকে আলাদা মিলন পাওয়া যায় $12-1=11$টি।

**উত্তর:** $12$ ঘণ্টায় কাঁটা দুটি $11$ বার মিলিত হয়; সময়গুলো $x$টা $\dfrac{60}{11}x$ মিনিট, যেখানে $x=0,1,2,\ldots,10$
:::
:::

::: fig চিত্র: মিলনের $11$টি জায়গা; কমলা সংখ্যাগুলো $x$ এর মান। কাঁটা দুটি $x=2$ এর মিলনে আছে (ওয়েব সংস্করণে কাঁটা ঘোরে)
<svg viewBox="0 0 360 340" width="330">
<circle cx="180" cy="170" r="110" class="fillA"/>
<path d="M180.0 60.0L180.0 69.0M235.0 74.7L230.5 82.5M275.3 115.0L267.5 119.5M290.0 170.0L281.0 170.0M275.3 225.0L267.5 220.5M235.0 265.3L230.5 257.5M180.0 280.0L180.0 271.0M125.0 265.3L129.5 257.5M84.7 225.0L92.5 220.5M70.0 170.0L79.0 170.0M84.7 115.0L92.5 119.5M125.0 74.7L129.5 82.5"/>
<path d="M191.5 60.6L191.1 64.6M202.9 62.4L202.0 66.3M214.0 65.4L212.8 69.2M224.7 69.5L223.1 73.2M244.7 81.0L242.3 84.2M253.6 88.3L250.9 91.2M261.7 96.4L258.8 99.1M269.0 105.3L265.8 107.7M280.5 125.3L276.8 126.9M284.6 136.0L280.8 137.2M287.6 147.1L283.7 148.0M289.4 158.5L285.4 158.9M289.4 181.5L285.4 181.1M287.6 192.9L283.7 192.0M284.6 204.0L280.8 202.8M280.5 214.7L276.8 213.1M269.0 234.7L265.8 232.3M261.7 243.6L258.8 240.9M253.6 251.7L250.9 248.8M244.7 259.0L242.3 255.8M224.7 270.5L223.1 266.8M214.0 274.6L212.8 270.8M202.9 277.6L202.0 273.7M191.5 279.4L191.1 275.4M168.5 279.4L168.9 275.4M157.1 277.6L158.0 273.7M146.0 274.6L147.2 270.8M135.3 270.5L136.9 266.8M115.3 259.0L117.7 255.8M106.4 251.7L109.1 248.8M98.3 243.6L101.2 240.9M91.0 234.7L94.2 232.3M79.5 214.7L83.2 213.1M75.4 204.0L79.2 202.8M72.4 192.9L76.3 192.0M70.6 181.5L74.6 181.1M70.6 158.5L74.6 158.9M72.4 147.1L76.3 148.0M75.4 136.0L79.2 137.2M79.5 125.3L83.2 126.9M91.0 105.3L94.2 107.7M98.3 96.4L101.2 99.1M106.4 88.3L109.1 91.2M115.3 81.0L117.7 84.2M135.3 69.5L136.9 73.2M146.0 65.4L147.2 69.2M157.1 62.4L158.0 66.3M168.5 60.6L168.9 64.6" class="thin"/>
<text x="225.5" y="95.7" class="num small" text-anchor="middle">1</text>
<text x="258.8" y="129.0" class="num small" text-anchor="middle">2</text>
<text x="271.0" y="174.5" class="num small" text-anchor="middle">3</text>
<text x="258.8" y="220.0" class="num small" text-anchor="middle">4</text>
<text x="225.5" y="253.3" class="num small" text-anchor="middle">5</text>
<text x="180.0" y="265.5" class="num small" text-anchor="middle">6</text>
<text x="134.5" y="253.3" class="num small" text-anchor="middle">7</text>
<text x="101.2" y="220.0" class="num small" text-anchor="middle">8</text>
<text x="89.0" y="174.5" class="num small" text-anchor="middle">9</text>
<text x="101.2" y="129.0" class="num small" text-anchor="middle">10</text>
<text x="134.5" y="95.7" class="num small" text-anchor="middle">11</text>
<text x="180.0" y="83.5" class="num small" text-anchor="middle">12</text>
<circle cx="180.0" cy="48.0" r="4" class="fillB sB"/>
<text x="180.0" y="34.5" class="num tB b" text-anchor="middle">0</text>
<circle cx="246.0" cy="67.4" r="4" class="fillB sB"/>
<text x="255.7" y="56.7" class="num tB b" text-anchor="middle">1</text>
<circle cx="291.0" cy="119.3" r="4" class="fillB sB"/>
<text x="307.3" y="116.3" class="num tB b" text-anchor="middle">2</text>
<circle cx="300.8" cy="187.4" r="4" class="fillB sB"/>
<text x="318.6" y="194.4" class="num tB b" text-anchor="middle">3</text>
<circle cx="272.2" cy="249.9" r="4" class="fillB sB"/>
<text x="285.8" y="266.2" class="num tB b" text-anchor="middle">4</text>
<circle cx="214.4" cy="287.1" r="4" class="fillB sB"/>
<text x="219.4" y="308.8" class="num tB b" text-anchor="middle">5</text>
<circle cx="145.6" cy="287.1" r="4" class="fillB sB"/>
<text x="140.6" y="308.8" class="num tB b" text-anchor="middle">6</text>
<circle cx="87.8" cy="249.9" r="4" class="fillB sB"/>
<text x="74.2" y="266.2" class="num tB b" text-anchor="middle">7</text>
<circle cx="59.2" cy="187.4" r="4" class="fillB sB"/>
<text x="41.4" y="194.4" class="num tB b" text-anchor="middle">8</text>
<circle cx="69.0" cy="119.3" r="4" class="fillB sB"/>
<text x="52.7" y="116.3" class="num tB b" text-anchor="middle">9</text>
<circle cx="114.0" cy="67.4" r="4" class="fillB sB"/>
<text x="104.3" y="56.7" class="num tB b" text-anchor="middle">10</text>
<line x1="180" y1="170" x2="180" y2="118" transform="rotate(65.45 180 170)" class="thick hl" style="stroke-width:6"><animateTransform attributeName="transform" type="rotate" from="65.45 180 170" to="425.45 180 170" dur="66s" repeatCount="indefinite"/></line>
<line x1="180" y1="170" x2="180" y2="90" transform="rotate(65.45 180 170)" class="aux"><animateTransform attributeName="transform" type="rotate" from="65.45 180 170" to="4385.45 180 170" dur="66s" repeatCount="indefinite"/></line>
<circle cx="180" cy="170" r="3.5" class="dot"/>
</svg>
:::

::: tip কত সময় পরপর মিলন
$12$ ঘণ্টায় $11$টি মিলন সমান ব্যবধানে হয়। তাই একটি মিলন থেকে পরেরটি $\dfrac{12}{11}$ ঘণ্টা, অর্থাৎ $1$ ঘণ্টা $5\dfrac{5}{11}$ মিনিট পরে। পুরো দিনে ($24$ ঘণ্টায়) মিলন হয় $22$ বার।
:::

::: warn
"$2$টা $10$ মিনিটে মিলবে" ভাবা ভুল। মিনিটের কাঁটা $10$ ঘর যেতে যেতে ঘণ্টার কাঁটাও একটু এগিয়ে যায়; এজন্যই সমীকরণে $\dfrac{y}{12}$ থাকে।
:::

### ত্রিভুজের কোণের সমস্যা

জ্যামিতির সমস্যায় একটি শর্ত অনেক সময় প্রশ্নে লেখা থাকে না, জানা উপপাদ্য থেকে আনতে হয়। ত্রিভুজের কোণের বেলায় সেটি হলো: **তিন কোণের সমষ্টি $180^\circ$**।

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৪৬)
$ABC$ ত্রিভুজে $\angle B=2x^\circ$, $\angle C=x^\circ$, $\angle A=y^\circ$ এবং $\angle A=\angle B+\angle C$ হলে, $x$ ও $y$ এর মান নির্ণয় করো।

::: sol
::: fig চিত্র: ত্রিভুজ $ABC$ ও তার কোণ
<svg viewBox="0 50 360 166" width="320" class="anim">
<polygon points="120,86.1 60,190 300,190" pathLength="1" class="draw s1"/>
<text x="116" y="74" class="lbl s1" text-anchor="middle">A</text>
<text x="44" y="204" class="lbl s1" text-anchor="middle">B</text>
<text x="314" y="204" class="lbl s1" text-anchor="middle">C</text>
<path d="M252.0 190.0 A 48 48 0 0 1 258.4 166.0" class="arc s2"/>
<text x="238" y="182" class="lbl tB s2" text-anchor="middle">x°</text>
<path d="M84.0 190.0 A 24 24 0 0 0 72.0 169.2" class="arc s3"/>
<text x="102" y="178" class="lbl tB s3" text-anchor="middle"><tspan class="num">2</tspan>x°</text>
<path d="M110.0 103.4 A 20 20 0 0 0 137.3 96.1" class="aux s4"/>
<text x="129" y="133" class="lbl tA s4" text-anchor="middle">y°</text>
</svg>
:::

দেওয়া আছে, $\angle A=\angle B+\angle C$। কোণগুলোর মান বসিয়ে,
$$\begin{aligned}
y&=2x+x\\
\therefore\ y&=3x \quad\cdots(1)
\end{aligned}$$

ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$, অর্থাৎ $\angle A+\angle B+\angle C=180^\circ$।
$$\begin{aligned}
y+2x+x&=180\\
\therefore\ 3x+y&=180 \quad\cdots(2)
\end{aligned}$$

$(2)$ এ $y=3x$ বসিয়ে পাই,
$$\begin{aligned}
3x+3x&=180\\
\text{বা, } 6x&=180\\
\therefore\ x&=30
\end{aligned}$$

$(1)$ থেকে, $y=3\times 30=90$।

**যাচাই:** $\angle A=90^\circ$, $\angle B=60^\circ$, $\angle C=30^\circ$। এখানে $60^\circ+30^\circ=90^\circ=\angle A$ এবং সমষ্টি $90^\circ+60^\circ+30^\circ=180^\circ$।

**উত্তর:** $x=30,\ y=90$
:::
:::

::: tip
কোনো ত্রিভুজের একটি কোণ অপর দুটির সমষ্টির সমান হলে সেটি সব সময় $90^\circ$। কারণ $\angle A=\angle B+\angle C$ হলে $2\angle A=180^\circ$। তাই $y=90$ এক লাইনেই যাচাই করা যায়।
:::

::: compare কোন সমস্যায় কোন সমীকরণ
| সমস্যার ধরন | কী ধরবে | সমীকরণ লেখার চাবি |
|:---|:---|:---|
| দুই অঙ্কের সংখ্যা | দশকের অঙ্ক $x$, এককের অঙ্ক $y$ | সংখ্যা $10x+y$, উল্টালে $10y+x$ |
| বয়স | দুজনের **বর্তমান** বয়স | দুজনের বয়সেই একই যোগ বা বিয়োগ |
| ভগ্নাংশ | লব $x$, হর $y$ | $\dfrac{x}{y}$ আকারে লিখে আড়গুণন |
| আয়তক্ষেত্র | দৈর্ঘ্য $x$, প্রস্থ $y$ | পরিসীমা $2(x+y)$, ক্ষেত্রফল $xy$ |
| ঘড়ি | $x$টা $y$ মিনিট | $5x+\dfrac{y}{12}=y$ |
| ত্রিভুজের কোণ | কোণের মান $x$, $y$ দিয়ে | তিন কোণের সমষ্টি $180^\circ$ |
:::
