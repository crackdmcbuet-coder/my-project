## ১.২ ভাগের সাহায্যে বর্গমূল নির্ণয়

মৌলিক গুণনীয়ক দিয়ে বর্গমূল বের করতে হলে সংখ্যাটিকে আগে ভাঙতে হয়। সংখ্যা বড় হলে সেই কাজ লম্বা হয়ে যায়। তখন কাজে লাগে **ভাগ পদ্ধতি**: সাধারণ ভাগের মতো করে সাজিয়ে বর্গমূলের অঙ্কগুলো বাম দিক থেকে একটি একটি করে বের করা। (পাঠ্যবইয়ে এই অংশের নম্বর ১.৩।)

### দুটি করে অঙ্ক নিয়ে জোড়া করি কেন?

::: concept বর্গমূলের এক অঙ্ক, সংখ্যার এক জোড়া
ছোট সংখ্যা দিয়ে দেখো।

| বর্গমূল | বর্গমূলের অঙ্ক | বর্গসংখ্যা | বর্গসংখ্যার অঙ্ক |
|---|---|---|---|
| $1$ থেকে $9$ | $1$টি | $1$ থেকে $81$ | $1$ বা $2$টি |
| $10$ থেকে $99$ | $2$টি | $100$ থেকে $9801$ | $3$ বা $4$টি |
| $100$ থেকে $999$ | $3$টি | $10000$ থেকে $998001$ | $5$ বা $6$টি |

বর্গমূলে একটি অঙ্ক বাড়লে বর্গসংখ্যায় দুটি অঙ্কের জায়গা বাড়ে। তাই সংখ্যাটিকে ডান দিক থেকে দুটি করে অঙ্কে ভাগ করলে **প্রতিটি ভাগ থেকে বর্গমূলের একটি করে অঙ্ক** পাওয়া যায়।
:::

### ভাগ পদ্ধতির নয়টি ধাপ

::: example উদাহরণ ২
ভাগের সাহায্যে $2304$ এর বর্গমূল নির্ণয় করো।

::: sol
::: fig চিত্র: ভাগের সাহায্যে $\sqrt{2304}$, ধাপে ধাপে
<svg viewBox="0 0 357 156" width="446" class="anim">
<text x="74" y="36" class="num s1" text-anchor="middle">2</text>
<text x="86" y="36" class="num s1" text-anchor="middle">3</text>
<text x="106" y="36" class="num s1" text-anchor="middle">0</text>
<text x="118" y="36" class="num s1" text-anchor="middle">4</text>
<line x1="69" y1="18" x2="91" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="101" y1="18" x2="123" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="134" y1="16" x2="134" y2="69" pathLength="1" class="draw s3 "/>
<text x="148" y="36" class="num b tA s4" text-anchor="middle">4</text>
<text x="74" y="63" class="num s4" text-anchor="middle">1</text>
<text x="86" y="63" class="num s4" text-anchor="middle">6</text>
<line x1="66" y1="70" x2="134" y2="70" pathLength="1" class="draw s5 "/>
<text x="86" y="90" class="num s5" text-anchor="middle">7</text>
<text x="106" y="90" class="num s6" text-anchor="middle">0</text>
<text x="118" y="90" class="num s6" text-anchor="middle">4</text>
<line x1="66" y1="70" x2="66" y2="123" pathLength="1" class="draw s6 "/>
<text x="47" y="90" class="num s7" text-anchor="middle">8</text>
<text x="56" y="90" class="num b tB s8" text-anchor="middle">8</text>
<text x="160" y="36" class="num b tB s8" text-anchor="middle">8</text>
<text x="86" y="117" class="num s8" text-anchor="middle">7</text>
<text x="106" y="117" class="num s8" text-anchor="middle">0</text>
<text x="118" y="117" class="num s8" text-anchor="middle">4</text>
<line x1="66" y1="124" x2="134" y2="124" pathLength="1" class="draw s9 "/>
<text x="118" y="144" class="num s9 b tC" text-anchor="middle">0</text>
<text x="190" y="36" class="num s8" text-anchor="start"><tspan class="bn">বর্গমূল</tspan></text>
<text x="190" y="63" class="num s4" text-anchor="start">4 × 4 = 16</text>
<text x="190" y="90" class="num s6" text-anchor="start"><tspan class="bn"><tspan class="num">16</tspan> বাদ দিয়ে <tspan class="num">04</tspan> নামাও</tspan></text>
<text x="190" y="117" class="num s8" text-anchor="start">88 × 8 = 704</text>
<text x="190" y="144" class="num s9" text-anchor="start"><tspan class="bn">ভাগশেষ</tspan> 0</text>
</svg>
:::

::: steps $\sqrt{2304}$ বের করার নয়টি ধাপ
1. **সংখ্যা লেখো:** $2304$ লেখো, অঙ্কগুলোর মাঝে একটু ফাঁক রাখো।
2. **জোড়া করো:** ডান দিক থেকে দুটি করে অঙ্ক নিয়ে মাথায় দাগ দাও: $\overline{23}\ \overline{04}$।
3. **খাড়া দাগ দাও:** সংখ্যাটির ডান পাশে একটি খাড়া দাগ দাও। এর ডানে বর্গমূল লেখা হবে।
4. **প্রথম অঙ্ক বের করো:** প্রথম জোড়া $23$। $4^2=16$, কিন্তু $5^2=25$ বড় হয়ে যায়। তাই প্রথম অঙ্ক $4$। ডানে $4$ আর $23$ এর নিচে $16$ লেখো।
5. **বিয়োগ করো:** $23-16=7$।
6. **পরের জোড়া নামাও:** $7$ এর ডানে $04$ বসাও, হলো $704$। এর বাম পাশে খাড়া দাগ দাও।
7. **দ্বিগুণ করো:** এ পর্যন্ত পাওয়া বর্গমূল $4$ এর দ্বিগুণ $8$। এটি বাম পাশে লেখো, আর $8$ এর ডানে একটি অঙ্কের জায়গা ফাঁকা রাখো।
8. **পরের অঙ্ক খোঁজো:** ফাঁকা জায়গায় এমন সবচেয়ে বড় অঙ্ক চাই, যা বসিয়ে সেই অঙ্ক দিয়েই গুণ করলে গুণফল $704$ এর বেশি হয় না। $88\times 8=704$, তাই অঙ্কটি $8$। এটি বাম পাশে ও বর্গমূলে, **দুই জায়গাতেই** বসাও।
9. **শেষ করো:** $704-704=0$। আর কোনো জোড়া নেই, ভাগশেষও নেই। খাড়া দাগের ডানে পাওয়া $48$ হলো বর্গমূল।
:::

**যাচাই:** $48\times 48=2304$।

**উত্তর:** $\sqrt{2304}=48$
:::
:::

### দ্বিগুণ করতে হয় কেন?

::: concept একটি বর্গকে চার টুকরো করে দেখো
$2304$টি ছোট ঘর দিয়ে একটি বড় বর্গ বানাতে চাই। প্রথম অঙ্ক $4$ আসলে দশকের ঘরের $4$, অর্থাৎ $40$। তাই প্রথমে $40\times 40=1600$ ঘরের একটি বর্গ বসালাম। বাকি থাকল $704$ ঘর।

বর্গটিকে বড় করতে হলে **দুই পাশে** সমান চওড়া দুটি ফালি আর কোনায় একটি ছোট বর্গ বসাতে হবে। ফালি দুটির মোট দৈর্ঘ্য $40+40=80$। দ্বিগুণ করা হয় এই দুই ফালির জন্যই।

::: fig চিত্র: $48\times48$ বর্গের চার টুকরো
<svg viewBox="0 0 433.2 265.2" width="440" class="anim">
<rect x="60" y="40" width="176" height="176" class="fillA sA s1"/>
<text x="148" y="124" class="num s1" text-anchor="middle">40 × 40</text>
<text x="148" y="144" class="num s1" text-anchor="middle">= 1600</text>
<text x="148" y="28" class="num s1" text-anchor="middle">40</text>
<text x="46" y="133" class="num s1" text-anchor="middle">40</text>
<rect x="236" y="40" width="35.2" height="176" class="fillB sB s2"/>
<rect x="60" y="216" width="176" height="35.2" class="fillB sB s2"/>
<text x="253.6" y="133" class="num s2" text-anchor="middle">320</text>
<text x="148" y="238.6" class="num s2" text-anchor="middle">40 × 8 = 320</text>
<text x="253.6" y="28" class="num s2" text-anchor="middle">8</text>
<text x="46" y="238.6" class="num s2" text-anchor="middle">8</text>
<rect x="236" y="216" width="35.2" height="35.2" class="fillC sC s3"/>
<text x="253.6" y="238.6" class="num s3" text-anchor="middle">64</text>
<text x="293.2" y="70" class="num s1" text-anchor="start">2304 − 1600 = 704</text>
<text x="293.2" y="120" class="num s4" text-anchor="start">320 + 320 + 64</text>
<text x="293.2" y="144" class="num s4" text-anchor="start">= (80 + 8) × 8</text>
<text x="293.2" y="168" class="num s4" text-anchor="start">= 88 × 8 = 704</text>
</svg>
:::

ফালি $8$ ঘর চওড়া হলে মোট লাগে $80\times 8+8\times 8=88\times 8=704$ ঘর, ঠিক যতগুলো বাকি ছিল। তাই $8$ এর ডানে $8$ বসিয়ে $88$ বানিয়ে আবার $8$ দিয়েই গুণ করি।
:::

::: tip পরের অঙ্ক তাড়াতাড়ি আন্দাজ করা
ভাজ্যের শেষ অঙ্কটি ঢেকে রেখে বাকিটাকে দ্বিগুণ করা সংখ্যা দিয়ে ভাগ করো। যেমন $704$ এর $4$ ঢাকলে থাকে $70$, আর $70\div 8$ করলে ভাগফল $8$। আগে $8$ দিয়ে চেষ্টা করো। গুণফল বড় হয়ে গেলে এক কমিয়ে আবার দেখো। ভাগফল $9$ এর বেশি এলে $9$ থেকে শুরু করো, কারণ এক ঘরে একটিই অঙ্ক বসে।
:::

::: warn দুটি সাধারণ ভুল
- জোড়া করা শুরু হয় **ডান দিক থেকে**, বাম দিক থেকে নয়। $31684$ এর জোড়া $3\ \overline{16}\ \overline{84}$; $\overline{31}\ \overline{68}\ 4$ নয়।
- বাম পাশে পাওয়া বর্গমূলের **দ্বিগুণ** বসে, বর্গ নয়। $4$ এর জন্য বসবে $8$, $16$ নয়।
:::

### বামের শেষ অঙ্কটি একা পড়ে গেলে

সংখ্যাটির অঙ্ক যদি বিজোড় সংখ্যক হয়, তবে জোড়া করতে করতে একেবারে বামে একটি অঙ্ক একা থেকে যায়। তার জোড়া খোঁজার দরকার নেই। **ওই একা অঙ্কটিকেই প্রথম ভাগ ধরে** কাজ শুরু করো। চাইলে মনে মনে তার আগে একটি $0$ ভাবতে পারো: $3$ মানে $03$।

::: example উদাহরণ ৩
ভাগের সাহায্যে $31684$ এর বর্গমূল নির্ণয় করো।

::: sol
অঙ্ক $5$টি, তাই জোড়া হলো $3\ \overline{16}\ \overline{84}$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{31684}$
<svg viewBox="0 0 344 210" width="413" class="anim">
<text x="74" y="36" class="num s1" text-anchor="middle">3</text>
<text x="94" y="36" class="num s1" text-anchor="middle">1</text>
<text x="106" y="36" class="num s1" text-anchor="middle">6</text>
<text x="126" y="36" class="num s1" text-anchor="middle">8</text>
<text x="138" y="36" class="num s1" text-anchor="middle">4</text>
<line x1="89" y1="18" x2="111" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="121" y1="18" x2="143" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="154" y1="16" x2="154" y2="69" pathLength="1" class="draw s3 "/>
<text x="168" y="36" class="num b tA s4" text-anchor="middle">1</text>
<text x="74" y="63" class="num s4" text-anchor="middle">1</text>
<line x1="66" y1="70" x2="154" y2="70" pathLength="1" class="draw s5 "/>
<text x="74" y="90" class="num s5" text-anchor="middle">2</text>
<text x="94" y="90" class="num s6" text-anchor="middle">1</text>
<text x="106" y="90" class="num s6" text-anchor="middle">6</text>
<line x1="66" y1="70" x2="66" y2="123" pathLength="1" class="draw s6 "/>
<text x="47" y="90" class="num s7" text-anchor="middle">2</text>
<text x="56" y="90" class="num b tB s8" text-anchor="middle">7</text>
<text x="180" y="36" class="num b tB s8" text-anchor="middle">7</text>
<text x="74" y="117" class="num s8" text-anchor="middle">1</text>
<text x="94" y="117" class="num s8" text-anchor="middle">8</text>
<text x="106" y="117" class="num s8" text-anchor="middle">9</text>
<line x1="66" y1="124" x2="154" y2="124" pathLength="1" class="draw s9 "/>
<text x="94" y="144" class="num s9" text-anchor="middle">2</text>
<text x="106" y="144" class="num s9" text-anchor="middle">7</text>
<text x="126" y="144" class="num s10" text-anchor="middle">8</text>
<text x="138" y="144" class="num s10" text-anchor="middle">4</text>
<line x1="66" y1="124" x2="66" y2="177" pathLength="1" class="draw s10 "/>
<text x="38" y="144" class="num s11" text-anchor="middle">3</text>
<text x="47" y="144" class="num s11" text-anchor="middle">4</text>
<text x="56" y="144" class="num b tC s12" text-anchor="middle">8</text>
<text x="192" y="36" class="num b tC s12" text-anchor="middle">8</text>
<text x="94" y="171" class="num s12" text-anchor="middle">2</text>
<text x="106" y="171" class="num s12" text-anchor="middle">7</text>
<text x="126" y="171" class="num s12" text-anchor="middle">8</text>
<text x="138" y="171" class="num s12" text-anchor="middle">4</text>
<line x1="66" y1="178" x2="154" y2="178" pathLength="1" class="draw s13 "/>
<text x="138" y="198" class="num s13 b tC" text-anchor="middle">0</text>
<text x="222" y="63" class="num s4" text-anchor="start">1 × 1 = 1</text>
<text x="222" y="117" class="num s8" text-anchor="start">27 × 7 = 189</text>
<text x="222" y="171" class="num s12" text-anchor="start">348 × 8 = 2784</text>
</svg>
:::

**প্রথম অঙ্ক:** $1^2=1$, কিন্তু $2^2=4$, যা $3$ এর চেয়ে বড়। তাই প্রথম অঙ্ক $1$। বিয়োগ করে $3-1=2$।

**দ্বিতীয় অঙ্ক:** $16$ নামিয়ে হলো $216$। $1$ এর দ্বিগুণ $2$। এখন $2$ এর ডানে কোন অঙ্ক বসবে, তা একটি একটি করে দেখি।

| অঙ্ক | গুণ | গুণফল | $216$ এর সাথে তুলনা |
|---|---|---|---|
| $9$ | $29\times 9$ | $261$ | বড়, চলবে না |
| $8$ | $28\times 8$ | $224$ | বড়, চলবে না |
| $7$ | $27\times 7$ | $189$ | ছোট, **চলবে** |

তাই দ্বিতীয় অঙ্ক $7$। বিয়োগ করে $216-189=27$।

**তৃতীয় অঙ্ক:** $84$ নামিয়ে হলো $2784$। এ পর্যন্ত বর্গমূল $17$, এর দ্বিগুণ $34$। $34$ এর ডানে $8$ বসালে $348\times 8=2784$। তাই তৃতীয় অঙ্ক $8$, ভাগশেষ $0$।

**যাচাই:** $178\times 178=31684$।

**উত্তর:** $\sqrt{31684}=178$
:::
:::

::: warn দ্বিগুণ করবে পুরো বর্গমূলটিকে
তৃতীয় অঙ্ক খোঁজার সময় শুধু $7$ কে নয়, এ পর্যন্ত পাওয়া পুরো $17$ কে দ্বিগুণ করতে হয়: $17\times 2=34$।
:::

::: tip বর্গমূলে $0$ বসবে কখন?
একটি জোড়া নামানোর পর যদি দেখো $1$ বসালেও গুণফল বড় হয়ে যায়, তবে বর্গমূলে $0$ বসাও এবং **পরের জোড়াটিও নামাও**। $0$ লিখতে ভুলে গেলে উত্তরের একটি অঙ্ক হারিয়ে যাবে। নিচের কাজে $10404$ এর বেলায় এটি দেখতে পাবে।
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ৬)
ভাগের সাহায্যে $1444$ এবং $10404$ এর বর্গমূল নির্ণয় করো।

::: sol
**$1444$ এর বর্গমূল:** জোড়া $\overline{14}\ \overline{44}$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{1444}$
<svg viewBox="0 0 192 156" width="221" class="anim">
<text x="74" y="36" class="num s1" text-anchor="middle">1</text>
<text x="86" y="36" class="num s1" text-anchor="middle">4</text>
<text x="106" y="36" class="num s1" text-anchor="middle">4</text>
<text x="118" y="36" class="num s1" text-anchor="middle">4</text>
<line x1="69" y1="18" x2="91" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="101" y1="18" x2="123" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="134" y1="16" x2="134" y2="69" pathLength="1" class="draw s3 "/>
<text x="148" y="36" class="num b tA s4" text-anchor="middle">3</text>
<text x="86" y="63" class="num s4" text-anchor="middle">9</text>
<line x1="66" y1="70" x2="134" y2="70" pathLength="1" class="draw s5 "/>
<text x="86" y="90" class="num s5" text-anchor="middle">5</text>
<text x="106" y="90" class="num s6" text-anchor="middle">4</text>
<text x="118" y="90" class="num s6" text-anchor="middle">4</text>
<line x1="66" y1="70" x2="66" y2="123" pathLength="1" class="draw s6 "/>
<text x="47" y="90" class="num s7" text-anchor="middle">6</text>
<text x="56" y="90" class="num b tB s8" text-anchor="middle">8</text>
<text x="160" y="36" class="num b tB s8" text-anchor="middle">8</text>
<text x="86" y="117" class="num s8" text-anchor="middle">5</text>
<text x="106" y="117" class="num s8" text-anchor="middle">4</text>
<text x="118" y="117" class="num s8" text-anchor="middle">4</text>
<line x1="66" y1="124" x2="134" y2="124" pathLength="1" class="draw s9 "/>
<text x="118" y="144" class="num s9 b tC" text-anchor="middle">0</text>
</svg>
:::

- $3^2=9$, কিন্তু $4^2=16$, যা $14$ এর চেয়ে বড়। তাই প্রথম অঙ্ক $3$ এবং $14-9=5$।
- $44$ নামিয়ে হলো $544$। $3$ এর দ্বিগুণ $6$।
- $68\times 8=544$। তাই দ্বিতীয় অঙ্ক $8$, ভাগশেষ $0$।

$\therefore \sqrt{1444}=38$। যাচাই: $38\times 38=1444$।

**$10404$ এর বর্গমূল:** জোড়া $1\ \overline{04}\ \overline{04}$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{10404}$
<svg viewBox="0 0 224 156" width="258" class="anim">
<text x="74" y="36" class="num s1" text-anchor="middle">1</text>
<text x="94" y="36" class="num s1" text-anchor="middle">0</text>
<text x="106" y="36" class="num s1" text-anchor="middle">4</text>
<text x="126" y="36" class="num s1" text-anchor="middle">0</text>
<text x="138" y="36" class="num s1" text-anchor="middle">4</text>
<line x1="89" y1="18" x2="111" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="121" y1="18" x2="143" y2="18" pathLength="1" class="draw s2 aux"/>
<line x1="154" y1="16" x2="154" y2="69" pathLength="1" class="draw s3 "/>
<text x="168" y="36" class="num b tA s4" text-anchor="middle">1</text>
<text x="74" y="63" class="num s4" text-anchor="middle">1</text>
<line x1="66" y1="70" x2="154" y2="70" pathLength="1" class="draw s5 "/>
<text x="94" y="90" class="num s6" text-anchor="middle">0</text>
<text x="106" y="90" class="num s6" text-anchor="middle">4</text>
<text x="180" y="36" class="num b tB s7" text-anchor="middle">0</text>
<text x="126" y="90" class="num s8" text-anchor="middle">0</text>
<text x="138" y="90" class="num s8" text-anchor="middle">4</text>
<line x1="66" y1="70" x2="66" y2="123" pathLength="1" class="draw s8 "/>
<text x="38" y="90" class="num s9" text-anchor="middle">2</text>
<text x="47" y="90" class="num s9" text-anchor="middle">0</text>
<text x="56" y="90" class="num b tC s10" text-anchor="middle">2</text>
<text x="192" y="36" class="num b tC s10" text-anchor="middle">2</text>
<text x="106" y="117" class="num s10" text-anchor="middle">4</text>
<text x="126" y="117" class="num s10" text-anchor="middle">0</text>
<text x="138" y="117" class="num s10" text-anchor="middle">4</text>
<line x1="66" y1="124" x2="154" y2="124" pathLength="1" class="draw s11 "/>
<text x="138" y="144" class="num s11 b tC" text-anchor="middle">0</text>
</svg>
:::

- $1^2=1$, তাই প্রথম অঙ্ক $1$ এবং $1-1=0$।
- $04$ নামিয়ে হলো $4$। $1$ এর দ্বিগুণ $2$। $2$ এর ডানে $1$ বসালেও $21\times 1=21$, যা $4$ এর চেয়ে বড়। তাই দ্বিতীয় অঙ্ক $0$।
- পরের $04$ নামিয়ে হলো $404$। এ পর্যন্ত বর্গমূল $10$, এর দ্বিগুণ $20$।
- $202\times 2=404$। তাই তৃতীয় অঙ্ক $2$, ভাগশেষ $0$।

$\therefore \sqrt{10404}=102$। যাচাই: $102\times 102=10404$।

**উত্তর:** $\sqrt{1444}=38$ এবং $\sqrt{10404}=102$
:::
:::

### বর্গমূলের একক স্থানীয় অঙ্ক চেনা

বর্গসংখ্যার শেষ অঙ্ক দেখে বর্গমূলের শেষ অঙ্ক অনেকটা আন্দাজ করা যায়।

| বর্গসংখ্যার একক অঙ্ক | $0$ | $1$ | $4$ | $5$ | $6$ | $9$ |
|---|---|---|---|---|---|---|
| বর্গমূলের একক অঙ্ক | $0$ | $1$ বা $9$ | $2$ বা $8$ | $5$ | $4$ বা $6$ | $3$ বা $7$ |

দুটি সম্ভাবনা থাকলে কোনটি ঠিক, তা বুঝতে সংখ্যাটিকে কাছের চেনা বর্গের সাথে তুলনা করো।

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ৬)
$529$, $3925$, $5041$ এবং $4489$ এর বর্গমূলের একক স্থানীয় অঙ্ক নির্ণয় করো।

::: sol
**$529$:** একক অঙ্ক $9$, তাই বর্গমূলের একক অঙ্ক $3$ বা $7$। $20^2=400$ এবং $25^2=625$, আর $529$ এ দুটির মাঝে। তাই বর্গমূল $20$ ও $25$ এর মাঝে। সেখানে শেষে $3$ আছে শুধু $23$ এর, আর $7$ নেই কোনোটির। $23^2=529$। একক অঙ্ক $3$।

**$5041$:** একক অঙ্ক $1$, তাই বর্গমূলের একক অঙ্ক $1$ বা $9$। $70^2=4900$ এবং $75^2=5625$, তাই বর্গমূল $70$ ও $75$ এর মাঝে। সেখানে মানায় শুধু $71$, আর $71^2=5041$। একক অঙ্ক $1$।

**$4489$:** একক অঙ্ক $9$, তাই বর্গমূলের একক অঙ্ক $3$ বা $7$। $65^2=4225$ এবং $70^2=4900$, তাই বর্গমূল $65$ ও $70$ এর মাঝে। সেখানে মানায় শুধু $67$, আর $67^2=4489$। একক অঙ্ক $7$।

**$3925$:** $62^2=3844$ এবং $63^2=3969$। $3925$ এ দুটি পরপর বর্গসংখ্যার মাঝে পড়ে, তাই এটি **পূর্ণবর্গ নয়** এবং এর বর্গমূল কোনো পূর্ণসংখ্যা নয়। তাই আগের তিনটির মতো বর্গমূলের একক অঙ্ক এখানে শেষ অঙ্ক দেখে বলা যায় না।

সম্ভবত $3969$ ছাপতে গিয়ে $3925$ হয়েছে। সংখ্যাটি $3969$ হলে $\sqrt{3969}=63$, একক অঙ্ক $3$।

**উত্তর:** $529$ এর $3$, $5041$ এর $1$, $4489$ এর $7$; $3925$ পূর্ণবর্গ নয় ($3969$ ধরলে $3$)।
:::
:::

::: warn শেষ অঙ্ক দেখেই পূর্ণবর্গ বলা যায় না
$3925$ এর শেষে $5$ আছে বলে মনে হতে পারে বর্গমূলের শেষেও $5$ হবে। কিন্তু এই কৌশল খাটে শুধু তখনই, যখন সংখ্যাটি সত্যিই পূর্ণবর্গ।
:::

### বর্গমূলে কয়টি অঙ্ক থাকবে

::: formula ফোঁটার নিয়ম
পূর্ণবর্গ সংখ্যার একক স্থানীয় অঙ্কের উপর একটি ফোঁটা দাও। তারপর বাম দিকে **এক অঙ্ক পরপর** ফোঁটা দিয়ে যাও। যত ফোঁটা, বর্গমূলে তত অঙ্ক।
:::

ফোঁটা আসলে জোড়া গোনারই আরেক উপায়: প্রতিটি জোড়ার ডান অঙ্কে একটি ফোঁটা পড়ে, আর বামে একা অঙ্ক থাকলে তাতেও একটি পড়ে।

::: fig চিত্র: একক থেকে এক অঙ্ক পরপর ফোঁটা
<svg viewBox="0 0 420 162" width="420" class="anim">
<text x="28" y="44" class="num big" text-anchor="middle">8</text>
<text x="46" y="44" class="num big" text-anchor="middle">1</text>
<circle cx="46" cy="24" r="3.5" class="fillB hl s1"/>
<line x1="176" y1="38" x2="206" y2="38" class="arrow s2"/>
<text x="216" y="44" class="num s2"><tspan class="bn">ফোঁটা </tspan>1<tspan class="bn">টি</tspan>, √81 = 9</text>
<text x="28" y="92" class="num big" text-anchor="middle">1</text>
<text x="46" y="92" class="num big" text-anchor="middle">0</text>
<text x="64" y="92" class="num big" text-anchor="middle">0</text>
<circle cx="64" cy="72" r="3.5" class="fillB hl s3"/>
<circle cx="28" cy="72" r="3.5" class="fillB hl s4"/>
<line x1="176" y1="86" x2="206" y2="86" class="arrow s5"/>
<text x="216" y="92" class="num s5"><tspan class="bn">ফোঁটা </tspan>2<tspan class="bn">টি</tspan>, √100 = 10</text>
<text x="28" y="140" class="num big" text-anchor="middle">4</text>
<text x="46" y="140" class="num big" text-anchor="middle">7</text>
<text x="64" y="140" class="num big" text-anchor="middle">0</text>
<text x="82" y="140" class="num big" text-anchor="middle">8</text>
<text x="100" y="140" class="num big" text-anchor="middle">9</text>
<circle cx="100" cy="120" r="3.5" class="fillB hl s6"/>
<circle cx="64" cy="120" r="3.5" class="fillB hl s7"/>
<circle cx="28" cy="120" r="3.5" class="fillB hl s8"/>
<line x1="176" y1="134" x2="206" y2="134" class="arrow s9"/>
<text x="216" y="140" class="num s9"><tspan class="bn">ফোঁটা </tspan>3<tspan class="bn">টি</tspan>, √47089 = 217</text>
</svg>
:::

::: tip না এঁকে ফোঁটা গোনা
অঙ্কসংখ্যা জোড় হলে তার অর্ধেক। বিজোড় হলে $1$ যোগ করে অর্ধেক। যেমন $47089$ এ $5$টি অঙ্ক। $(5+1)\div 2=3$, তাই ফোঁটা $3$টি।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭)
$3136$, $1234321$ এবং $52900$ এর বর্গমূল কত অঙ্কবিশিষ্ট, তা নির্ণয় করো।

::: sol
::: fig চিত্র: কাজের তিনটি সংখ্যায় ফোঁটা
<svg viewBox="0 0 420 162" width="420" class="anim">
<text x="28" y="44" class="num big" text-anchor="middle">3</text>
<text x="46" y="44" class="num big" text-anchor="middle">1</text>
<text x="64" y="44" class="num big" text-anchor="middle">3</text>
<text x="82" y="44" class="num big" text-anchor="middle">6</text>
<circle cx="82" cy="24" r="3.5" class="fillB hl s1"/>
<circle cx="46" cy="24" r="3.5" class="fillB hl s2"/>
<line x1="176" y1="38" x2="206" y2="38" class="arrow s3"/>
<text x="216" y="44" class="num s3"><tspan class="bn">ফোঁটা </tspan>2<tspan class="bn">টি</tspan>, √3136 = 56</text>
<text x="28" y="92" class="num big" text-anchor="middle">1</text>
<text x="46" y="92" class="num big" text-anchor="middle">2</text>
<text x="64" y="92" class="num big" text-anchor="middle">3</text>
<text x="82" y="92" class="num big" text-anchor="middle">4</text>
<text x="100" y="92" class="num big" text-anchor="middle">3</text>
<text x="118" y="92" class="num big" text-anchor="middle">2</text>
<text x="136" y="92" class="num big" text-anchor="middle">1</text>
<circle cx="136" cy="72" r="3.5" class="fillB hl s4"/>
<circle cx="100" cy="72" r="3.5" class="fillB hl s5"/>
<circle cx="64" cy="72" r="3.5" class="fillB hl s6"/>
<circle cx="28" cy="72" r="3.5" class="fillB hl s7"/>
<line x1="176" y1="86" x2="206" y2="86" class="arrow s8"/>
<text x="216" y="92" class="num s8"><tspan class="bn">ফোঁটা </tspan>4<tspan class="bn">টি</tspan>, √1234321 = 1111</text>
<text x="28" y="140" class="num big" text-anchor="middle">5</text>
<text x="46" y="140" class="num big" text-anchor="middle">2</text>
<text x="64" y="140" class="num big" text-anchor="middle">9</text>
<text x="82" y="140" class="num big" text-anchor="middle">0</text>
<text x="100" y="140" class="num big" text-anchor="middle">0</text>
<circle cx="100" cy="120" r="3.5" class="fillB hl s9"/>
<circle cx="64" cy="120" r="3.5" class="fillB hl s10"/>
<circle cx="28" cy="120" r="3.5" class="fillB hl s11"/>
<line x1="176" y1="134" x2="206" y2="134" class="arrow s12"/>
<text x="216" y="140" class="num s12"><tspan class="bn">ফোঁটা </tspan>3<tspan class="bn">টি</tspan>, √52900 = 230</text>
</svg>
:::

| সংখ্যা | অঙ্কসংখ্যা | ফোঁটার সংখ্যা | বর্গমূল (যাচাই) |
|---|---|---|---|
| $3136$ | $4$ | $4\div 2=2$ | $56$ |
| $1234321$ | $7$ | $(7+1)\div 2=4$ | $1111$ |
| $52900$ | $5$ | $(5+1)\div 2=3$ | $230$ |

**উত্তর:** যথাক্রমে $2$, $4$ ও $3$ অঙ্কবিশিষ্ট।
:::
:::
