## ১.৩ দশমিক ও সাধারণ ভগ্নাংশের বর্গমূল

পূর্ণসংখ্যার বর্গমূল বের করতে তুমি শিখেছ। এবার $26.5225$-এর মতো দশমিক সংখ্যা আর $\dfrac{64}{81}$-এর মতো সাধারণ ভগ্নাংশের পালা। ভাগের নিয়মটি আগের মতোই থাকবে, শুধু দশমিক বিন্দুর দিকে নজর রাখতে হবে। (পাঠ্যবইয়ের অনুচ্ছেদ ১.৪, ১.৫ ও ১.৬)

::: tree কোন সংখ্যার বর্গমূল কোন পথে
- **বর্গমূল নির্ণয়**
  - **দশমিক ভগ্নাংশ** — দশমিক বিন্দু থেকে জোড়া বানিয়ে ভাগ
    - **ভাগ মিলে যায়** — ঠিক মান, যেমন $\sqrt{26.5225}=5.15$
    - **ভাগ মেলে না** — আসন্ন মান, যেমন $\sqrt{123}\approx 11.09$
  - **সাধারণ ভগ্নাংশ** — লঘিষ্ঠ আকার করে হর দেখো
    - **হর পূর্ণবর্গ** — লব ও হরের আলাদা বর্গমূল (লব পূর্ণবর্গ না হলে লবের আসন্ন মান)
    - **হর পূর্ণবর্গ নয়** — আগে গুণ করে হরকে পূর্ণবর্গ করো
:::

### দশমিক সংখ্যার দুই অংশ ও জোড়া বানানো

::: concept ছোট সংখ্যা দিয়ে শুরু
$0.5\times 0.5=0.25$, তাই $\sqrt{0.25}=0.5$। আবার $0.12\times 0.12=0.0144$, তাই $\sqrt{0.0144}=0.12$।

দশমিকের পরের অঙ্কগুলো গুনে দেখো:

- $0.5$-এ $1$টি অঙ্ক, তার বর্গ $0.25$-এ $2$টি।
- $0.12$-তে $2$টি অঙ্ক, তার বর্গ $0.0144$-এ $4$টি।

বর্গ করলে দশমিকের পরের অঙ্কসংখ্যা **দ্বিগুণ** হয়। তাই উল্টো পথে, বর্গমূল করার সময়, দশমিকের পরের **প্রতি দুই অঙ্ক** থেকে বর্গমূলের **একটি অঙ্ক** আসে। জোড়া বানানোর কারণ এটাই।
:::

::: fig চিত্র: বড় বর্গের ক্ষেত্রফল $1$; রঙিন বর্গের বাহু $0.5$, ক্ষেত্রফল $0.25$ ($100$ ঘরের $25$টি)
<svg viewBox="0 0 300 250" width="250" class="anim">
<rect x="50" y="20" width="200" height="200" class="fillW"/>
<rect x="50" y="120" width="100" height="100" class="fillB s2"/>
<line x1="70" y1="20" x2="70" y2="220" class="grid s1"/>
<line x1="50" y1="40" x2="250" y2="40" class="grid s1"/>
<line x1="90" y1="20" x2="90" y2="220" class="grid s1"/>
<line x1="50" y1="60" x2="250" y2="60" class="grid s1"/>
<line x1="110" y1="20" x2="110" y2="220" class="grid s1"/>
<line x1="50" y1="80" x2="250" y2="80" class="grid s1"/>
<line x1="130" y1="20" x2="130" y2="220" class="grid s1"/>
<line x1="50" y1="100" x2="250" y2="100" class="grid s1"/>
<line x1="150" y1="20" x2="150" y2="220" class="grid s1"/>
<line x1="50" y1="120" x2="250" y2="120" class="grid s1"/>
<line x1="170" y1="20" x2="170" y2="220" class="grid s1"/>
<line x1="50" y1="140" x2="250" y2="140" class="grid s1"/>
<line x1="190" y1="20" x2="190" y2="220" class="grid s1"/>
<line x1="50" y1="160" x2="250" y2="160" class="grid s1"/>
<line x1="210" y1="20" x2="210" y2="220" class="grid s1"/>
<line x1="50" y1="180" x2="250" y2="180" class="grid s1"/>
<line x1="230" y1="20" x2="230" y2="220" class="grid s1"/>
<line x1="50" y1="200" x2="250" y2="200" class="grid s1"/>
<rect x="50" y="20" width="200" height="200"/>
<rect x="50" y="120" width="100" height="100" pathLength="1" class="draw s2 hl"/>
<rect x="70" y="156" width="60" height="26" rx="5" class="fillW sB s3"/>
<text x="100" y="174" class="num b tB s3" text-anchor="middle">0.25</text>
<text x="100" y="240" class="num tB s2" text-anchor="middle">0.5</text>
<text x="42" y="174" class="num tB s2" text-anchor="end">0.5</text>
<text x="150" y="13" class="num" text-anchor="middle">1</text>
<text x="262" y="125" class="num" text-anchor="start">1</text>
</svg>
:::

::: formula দশমিক ভগ্নাংশের দুটি অংশ
দশমিক বিন্দুর **বাম** পাশের অংশ হলো **অখণ্ড** বা **পূর্ণ অংশ**, আর **ডান** পাশের অংশ হলো **দশমিক অংশ**।

যেমন $26.5225$-এর অখণ্ড অংশ $26$ এবং দশমিক অংশ $.5225$।
:::

::: fig চিত্র: জোড়া গোনা সব সময় দশমিক বিন্দু থেকে শুরু; বামে গেলে বামদিকে, ডানে গেলে ডানদিকে
<svg viewBox="40 0 250 128" width="300" class="anim">
<text x="110" y="72" class="num big b" text-anchor="middle">2</text>
<text x="134" y="72" class="num big b" text-anchor="middle">6</text>
<text x="176" y="72" class="num big b" text-anchor="middle">5</text>
<text x="200" y="72" class="num big b" text-anchor="middle">2</text>
<text x="224" y="72" class="num big b" text-anchor="middle">2</text>
<text x="248" y="72" class="num big b" text-anchor="middle">5</text>
<circle cx="155" cy="69" r="3" class="dot"/>
<line x1="102" y1="48" x2="142" y2="48" pathLength="1" class="draw s2 sA"/>
<line x1="168" y1="48" x2="208" y2="48" pathLength="1" class="draw s4 sB"/>
<line x1="216" y1="48" x2="256" y2="48" pathLength="1" class="draw s5 sB"/>
<line x1="150" y1="32" x2="96" y2="32" class="sA arrow s1"/>
<line x1="160" y1="32" x2="262" y2="32" class="sB arrow s3"/>
<text x="118" y="20" class="bn tA s1" text-anchor="middle">বামদিকে</text>
<text x="212" y="20" class="bn tB s3" text-anchor="middle">ডানদিকে</text>
<rect x="66" y="92" width="80" height="26" rx="6" class="fillA sA s2"/>
<text x="106" y="110" class="bn small tA s2" text-anchor="middle">অখণ্ড অংশ</text>
<rect x="164" y="92" width="96" height="26" rx="6" class="fillB sB s5"/>
<text x="212" y="110" class="bn small tB s5" text-anchor="middle">দশমিক অংশ</text>
</svg>
:::

::: steps দশমিক সংখ্যার বর্গমূল করার চারটি নিয়ম
1. **অখণ্ড অংশে দাগ:** এককের ঘর থেকে শুরু করে বামদিকে প্রতি দুই অঙ্কের উপর দাগ দাও। বামে একটি অঙ্ক একা থাকলে তার উপরেও একটি দাগ দাও।
2. **দশমিক অংশে দাগ:** বিন্দুর ঠিক ডানের অঙ্ক থেকে শুরু করে ডানদিকে জোড়ায় জোড়ায় দাগ দাও। শেষে একটি অঙ্ক একা থাকলে তার পরে $0$ বসিয়ে জোড়া পূর্ণ করো।
3. **বর্গমূলে বিন্দু:** সাধারণ নিয়মে ভাগ করো। অখণ্ড অংশের কাজ শেষ হলে, দশমিক অংশের প্রথম জোড়া নামানোর **আগেই** বর্গমূলে দশমিক বিন্দু বসাও।
4. **জোড়া শূন্যের বদলে শূন্য:** অখণ্ড অংশ $0$ হলে, বিন্দুর ঠিক পরের প্রতি জোড়া শূন্যের জন্য বর্গমূলেও বিন্দুর পরে একটি করে $0$ বসাও। যেমন $\sqrt{0.0025}=0.05$।
:::

::: tip ভাগের নিয়মটি মনে আছে তো?
প্রতি ধাপে বাম পাশের **ভাজক** এভাবে বানাও: এ পর্যন্ত পাওয়া বর্গমূলের অঙ্কগুলোর (দশমিক বিন্দু না ধরে) **দ্বিগুণ** লেখো, তার ডানে নতুন অঙ্কটি বসাও, তারপর ওই নতুন অঙ্ক দিয়েই গুণ করো। যে **সবচেয়ে বড়** অঙ্ক নিলে গুণফল ভাজ্যের চেয়ে বড় হয় না, সেটিই নতুন অঙ্ক।
:::

::: warn চতুর্থ নিয়মটি কখন খাটে
অখণ্ড অংশের কাজ শেষে কিছু **বাকি থাকলে** চোখ বুজে $0$ বসাবে না, ভাগ করে দেখো। যেমন $5.00$-এ $2^2=4$, বাকি $1$। প্রথম জোড়া $00$ নামালে হয় $100$, আর $42\times 2=84$। তাই বিন্দুর পরের অঙ্ক $2$, $0$ নয়: $\sqrt{5}=2.2\ldots$
:::

::: example উদাহরণ ১
$26.5225$-এর বর্গমূল নির্ণয় করো।

::: sol
অখণ্ড অংশের জোড়া $\overline{26}$, দশমিক অংশের জোড়া $\overline{52}$ ও $\overline{25}$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{26.5225}$
<svg viewBox="0 0 270 207" width="270" class="anim">
<text x="99" y="34" class="num" text-anchor="middle">2</text>
<text x="113" y="34" class="num" text-anchor="middle">6</text>
<line x1="93" y1="17" x2="119" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="137" y="34" class="num" text-anchor="middle">5</text>
<text x="151" y="34" class="num" text-anchor="middle">2</text>
<line x1="131" y1="17" x2="157" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="175" y="34" class="num" text-anchor="middle">2</text>
<text x="189" y="34" class="num" text-anchor="middle">5</text>
<line x1="169" y1="17" x2="195" y2="17" pathLength="1" class="draw s1 sA"/>
<circle cx="125" cy="32" r="1.8" class="dot"/>
<line x1="203" y1="14" x2="203" y2="65" pathLength="1" class="draw s1"/>
<text x="221" y="34" class="num b tB s2" text-anchor="middle">5</text>
<text x="113" y="59" class="num s3" text-anchor="middle">5</text>
<text x="99" y="59" class="num s3" text-anchor="middle">2</text>
<line x1="86" y1="67" x2="203" y2="67" pathLength="1" class="draw s4"/>
<text x="151" y="87" class="num s4" text-anchor="middle">2</text>
<text x="137" y="87" class="num s4" text-anchor="middle">5</text>
<text x="113" y="87" class="num s4" text-anchor="middle">1</text>
<circle cx="228" cy="32" r="1.8" class="dot s4"/>
<line x1="100" y1="67" x2="100" y2="120" pathLength="1" class="draw s5"/>
<text x="92" y="87" class="num tA s5" text-anchor="end">101</text>
<text x="238" y="34" class="num b tB s5" text-anchor="middle">1</text>
<text x="151" y="112" class="num s6" text-anchor="middle">1</text>
<text x="137" y="112" class="num s6" text-anchor="middle">0</text>
<text x="113" y="112" class="num s6" text-anchor="middle">1</text>
<line x1="100" y1="120" x2="203" y2="120" pathLength="1" class="draw s7"/>
<text x="189" y="140" class="num s7" text-anchor="middle">5</text>
<text x="175" y="140" class="num s7" text-anchor="middle">2</text>
<text x="151" y="140" class="num s7" text-anchor="middle">1</text>
<text x="137" y="140" class="num s7" text-anchor="middle">5</text>
<line x1="124" y1="120" x2="124" y2="173" pathLength="1" class="draw s8"/>
<text x="116" y="140" class="num tA s8" text-anchor="end">1025</text>
<text x="249" y="34" class="num b tB s8" text-anchor="middle">5</text>
<text x="189" y="165" class="num s9" text-anchor="middle">5</text>
<text x="175" y="165" class="num s9" text-anchor="middle">2</text>
<text x="151" y="165" class="num s9" text-anchor="middle">1</text>
<text x="137" y="165" class="num s9" text-anchor="middle">5</text>
<line x1="124" y1="173" x2="203" y2="173" pathLength="1" class="draw s10"/>
<text x="189" y="193" class="num s10" text-anchor="middle">0</text>
</svg>
:::

১. প্রথম জোড়া $26$। $5^2=25$ এবং $6^2=36>26$, তাই প্রথম অঙ্ক $5$। বাকি $26-25=1$।

২. অখণ্ড অংশ শেষ, তাই বর্গমূলে $5$-এর পরে **দশমিক বিন্দু** বসাও। এবার $52$ নামালে হয় $152$।

৩. $5$-এর দ্বিগুণ $10$। $101\times 1=101$, কিন্তু $102\times 2=204>152$। তাই পরের অঙ্ক $1$। বাকি $152-101=51$।

৪. $25$ নামালে হয় $5125$। $51$-এর দ্বিগুণ $102$। $1025\times 5=5125$, তাই পরের অঙ্ক $5$। বাকি $0$।

**যাচাই:** $5.15\times 5.15=26.5225$

**উত্তর:** $5.15$
:::
:::

::: concept নিয়মটি কেন ঠিক? ভগ্নাংশ করে দেখো
$26.5225=\dfrac{265225}{10000}$। এখানে $515^2=265225$ এবং $100^2=10000$। তাহলে

$$\frac{515}{100}\times\frac{515}{100}=\frac{265225}{10000}$$

অর্থাৎ $\sqrt{26.5225}=\dfrac{515}{100}=5.15$। বিন্দু সরিয়ে দিলে কাজটি আসলে পূর্ণসংখ্যা $265225$-এর বর্গমূল; বিন্দু শুধু ঠিক জায়গায় ফেরত বসাতে হয়।
:::

::: example উদাহরণ ২
$0.002916$-এর বর্গমূল নির্ণয় করো।

::: sol
জোড়াগুলো হলো $\overline{0}\,.\,\overline{00}\;\;\overline{29}\;\;\overline{16}$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{0.002916}$
<svg viewBox="0 0 319 154" width="319" class="anim">
<text x="113" y="34" class="num" text-anchor="middle">0</text>
<line x1="107" y1="17" x2="119" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="137" y="34" class="num" text-anchor="middle">0</text>
<text x="151" y="34" class="num" text-anchor="middle">0</text>
<line x1="131" y1="17" x2="157" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="175" y="34" class="num" text-anchor="middle">2</text>
<text x="189" y="34" class="num" text-anchor="middle">9</text>
<line x1="169" y1="17" x2="195" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="213" y="34" class="num" text-anchor="middle">1</text>
<text x="227" y="34" class="num" text-anchor="middle">6</text>
<line x1="207" y1="17" x2="233" y2="17" pathLength="1" class="draw s1 sA"/>
<circle cx="125" cy="32" r="1.8" class="dot"/>
<line x1="241" y1="14" x2="241" y2="65" pathLength="1" class="draw s1"/>
<text x="259" y="34" class="num b tB s2" text-anchor="middle">0</text>
<circle cx="266" cy="32" r="1.8" class="dot s2"/>
<text x="276" y="34" class="num b tB s2" text-anchor="middle">0</text>
<text x="287" y="34" class="num b tB s2" text-anchor="middle">5</text>
<text x="189" y="59" class="num s3" text-anchor="middle">5</text>
<text x="175" y="59" class="num s3" text-anchor="middle">2</text>
<line x1="162" y1="67" x2="241" y2="67" pathLength="1" class="draw s4"/>
<text x="227" y="87" class="num s4" text-anchor="middle">6</text>
<text x="213" y="87" class="num s4" text-anchor="middle">1</text>
<text x="189" y="87" class="num s4" text-anchor="middle">4</text>
<line x1="176" y1="67" x2="176" y2="120" pathLength="1" class="draw s5"/>
<text x="168" y="87" class="num tA s5" text-anchor="end">104</text>
<text x="298" y="34" class="num b tB s5" text-anchor="middle">4</text>
<text x="227" y="112" class="num s6" text-anchor="middle">6</text>
<text x="213" y="112" class="num s6" text-anchor="middle">1</text>
<text x="189" y="112" class="num s6" text-anchor="middle">4</text>
<line x1="176" y1="120" x2="241" y2="120" pathLength="1" class="draw s7"/>
<text x="227" y="140" class="num s7" text-anchor="middle">0</text>
</svg>
:::

১. অখণ্ড অংশ $0$, তাই বর্গমূলের অখণ্ড অংশও $0$। এরপর দশমিক বিন্দু বসাও।

২. বিন্দুর পরে প্রথম জোড়া $00$। এর জন্য বর্গমূলে বিন্দুর পরে একটি $0$ বসাও। এ পর্যন্ত হলো $0.0$।

৩. পরের জোড়া $29$। $5^2=25$ এবং $6^2=36>29$, তাই অঙ্কটি $5$। বাকি $29-25=4$।

৪. $16$ নামালে হয় $416$। $5$-এর দ্বিগুণ $10$ এবং $104\times 4=416$। তাই অঙ্কটি $4$। বাকি $0$।

**যাচাই:** $0.054\times 0.054=0.002916$

**উত্তর:** $0.054$
:::
:::

::: warn দশমিকের পরে একা অঙ্ক থাকলে আগে জোড়া পূর্ণ করো
$0.4$ দেখে অনেকে লেখে $\sqrt{0.4}=0.2$। এটি ভুল, কারণ $0.2\times 0.2=0.04$।

$4$ এখানে একা, তাই জোড়া বানাতে $0.4$-কে লেখো $0\,.\,\overline{40}$। $6^2=36$ আর $7^2=49$, তাই $\sqrt{0.4}$ হবে $0.6$-এর একটু বেশি।
:::

