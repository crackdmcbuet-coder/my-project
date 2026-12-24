## ৪.২ n তম মূল ও মূলদ সূচক

এ পর্যন্ত সূচক ছিল পূর্ণসংখ্যা: $5^3$, $5^0$, $5^{-2}$। এবার প্রশ্ন — সূচক যদি ভগ্নাংশ হয়, যেমন $5^{\frac12}$ বা $5^{\frac13}$, তবে তার অর্থ কী? "অর্ধেক বার গুণ" বলে তো কিছু হয় না। উত্তর পাওয়া যায় সূচকের সূত্রগুলোকে ভগ্নাংশ সূচকেও খাটতে দিলে: তখন দেখা যায়, ভগ্নাংশ সূচক আসলে **মূল** (root)-এরই আরেক রকম লেখা।

### বর্গমূল: সূচক যখন $\frac12$

::: concept বর্গমূল মানে উল্টো প্রশ্ন
"$3$ এর বর্গ কত?" — উত্তর $9$। উল্টো প্রশ্ন: "কোন ধনাত্মক সংখ্যার বর্গ $9$?" — উত্তর $3$; এটিই $9$ এর বর্গমূল, $\sqrt9=3$।

একইভাবে যে ধনাত্মক সংখ্যার বর্গ $5$, সেটি $5$ এর বর্গমূল $\sqrt5$। $2^2=4$ আর $3^2=9$, তাই $\sqrt5$ কোনো পূর্ণসংখ্যা নয় ($\sqrt5\approx2.236$)। তবু এমন সংখ্যা সত্যিই আছে — নিচের ছবির হেলানো নীল বর্গটির বাহুর দৈর্ঘ্য ঠিক $\sqrt5$ একক।
:::

::: fig চিত্র: $3\times3$ ঘরের ভেতরে হেলানো বর্গটির ক্ষেত্রফল $9-4=5$ বর্গ একক, তাই তার বাহু $\sqrt5$ একক
<svg viewBox="0 0 470 210" width="450" class="anim">
<polygon points="60,30 110,30 60,130" class="fillB nostroke s3"/>
<polygon points="110,30 210,30 210,80" class="fillB nostroke s3"/>
<polygon points="210,80 210,180 160,180" class="fillB nostroke s3"/>
<polygon points="160,180 60,180 60,130" class="fillB nostroke s3"/>
<polygon points="110,30 210,80 160,180 60,130" class="fillA nostroke s2"/>
<line x1="60" y1="80" x2="210" y2="80" class="thin sG s1"/>
<line x1="60" y1="130" x2="210" y2="130" class="thin sG s1"/>
<line x1="110" y1="30" x2="110" y2="180" class="thin sG s1"/>
<line x1="160" y1="30" x2="160" y2="180" class="thin sG s1"/>
<rect x="60" y="30" width="150" height="150" class="s1"/>
<polygon points="110,30 210,80 160,180 60,130" pathLength="1" class="draw s2 sA thick"/>
<text x="74" y="58" class="num b tB s3" text-anchor="middle">1</text>
<text x="188" y="48" class="num b tB s3" text-anchor="middle">1</text>
<text x="196" y="158" class="num b tB s3" text-anchor="middle">1</text>
<text x="84" y="172" class="num b tB s3" text-anchor="middle">1</text>
<text x="135" y="122" class="num big b tA s4" text-anchor="middle">5</text>
<text x="147" y="76" class="num b tA s5" text-anchor="middle">√5</text>
<text x="250" y="52" class="bn s1">বড় বর্গ: 3 × 3 = 9 ঘর</text>
<text x="250" y="88" class="bn tB s3">চার কোনার ত্রিভুজ: 4 × 1 = 4 ঘর</text>
<text x="250" y="124" class="bn tA s4">নীল বর্গ: 9 − 4 = 5 ঘর</text>
<text x="250" y="160" class="bn b s5">বাহু × বাহু = 5, তাই বাহু = √5</text>
</svg>
:::

এবার $5^{\frac12}$ এর অর্থ বের করো। সূচকের গুণের সূত্র ($a^m\times a^n=a^{m+n}$) ভগ্নাংশ সূচকেও মানলে

$$5^{\frac12}\times5^{\frac12}=5^{\frac12+\frac12}=5^{1}=5$$

আবার একই সংখ্যাকে দুবার গুণ করা মানেই তার বর্গ: $5^{\frac12}\times5^{\frac12}=\left(5^{\frac12}\right)^2$। সুতরাং

$$\left(5^{\frac12}\right)^2=5$$

অর্থাৎ $5^{\frac12}$ এমন একটি সংখ্যা যার বর্গ (দ্বিতীয় ঘাত) $5$। এমন সংখ্যাকেই তো $5$ এর **বর্গমূল** বা **দ্বিতীয় মূল** বলে। তাই

$$5^{\frac12}=\sqrt5$$

### ঘনমূল: সূচক যখন $\frac13$

একই যুক্তি তিনবার গুণের বেলায়:

$$5^{\frac13}\times5^{\frac13}\times5^{\frac13}=5^{\frac13+\frac13+\frac13}=5^{3\times\frac13}=5$$

বামপক্ষ হলো $\left(5^{\frac13}\right)^3$, কাজেই $\left(5^{\frac13}\right)^3=5$। যে সংখ্যার ঘন (তৃতীয় ঘাত) $5$, সেটি $5$ এর **ঘনমূল** বা **তৃতীয় মূল**; ঘনমূলের চিহ্ন $\sqrt[3]{\phantom{5}}$ দিয়ে লেখা হয়

$$5^{\frac13}=\sqrt[3]{5}$$

ছবিতে ভাবলে: যে ঘনকের আয়তন $5$ ঘন একক, তার প্রতিটি ধার $\sqrt[3]{5}\approx1.71$ একক। সহজ সংখ্যায়, $2^3=8$ বলে $\sqrt[3]{8}=8^{\frac13}=2$।

::: fig চিত্র: ঘাত আর মূল একে অপরের উল্টো কাজ — যে পথে যাওয়া, তার উল্টো পথে ফেরা
<svg viewBox="0 0 420 235" width="400" class="anim">
<rect x="50" y="22" width="64" height="36" rx="6" class="fillA sA s1"/>
<text x="82" y="46" class="num big b tA s1" text-anchor="middle">5</text>
<rect x="306" y="22" width="64" height="36" rx="6" class="fillB sB s1"/>
<text x="338" y="46" class="num big b tB s1" text-anchor="middle">25</text>
<line x1="120" y1="32" x2="300" y2="32" class="sA arrow s2"/>
<text x="210" y="25" class="bn tA s2" text-anchor="middle">বর্গ করো (দ্বিতীয় ঘাত)</text>
<line x1="300" y1="48" x2="120" y2="48" class="sB arrow s3"/>
<text x="210" y="67" class="bn tB s3" text-anchor="middle">বর্গমূল নাও (দ্বিতীয় মূল)</text>
<rect x="50" y="100" width="64" height="36" rx="6" class="fillA sA s4"/>
<text x="82" y="124" class="num big b tA s4" text-anchor="middle">2</text>
<rect x="306" y="100" width="64" height="36" rx="6" class="fillB sB s4"/>
<text x="338" y="124" class="num big b tB s4" text-anchor="middle">8</text>
<line x1="120" y1="110" x2="300" y2="110" class="sA arrow s5"/>
<text x="210" y="103" class="bn tA s5" text-anchor="middle">ঘন করো (তৃতীয় ঘাত)</text>
<line x1="300" y1="126" x2="120" y2="126" class="sB arrow s6"/>
<text x="210" y="145" class="bn tB s6" text-anchor="middle">ঘনমূল নাও (তৃতীয় মূল)</text>
<rect x="50" y="178" width="64" height="36" rx="6" class="fillA sA s7"/>
<text x="82" y="202" class="num big b tA s7" text-anchor="middle">3</text>
<rect x="306" y="178" width="64" height="36" rx="6" class="fillB sB s7"/>
<text x="338" y="202" class="num big b tB s7" text-anchor="middle">81</text>
<line x1="120" y1="188" x2="300" y2="188" class="sA arrow s8"/>
<text x="210" y="181" class="bn tA s8" text-anchor="middle">চতুর্থ ঘাত নাও</text>
<line x1="300" y1="204" x2="120" y2="204" class="sB arrow s9"/>
<text x="210" y="223" class="bn tB s9" text-anchor="middle">চতুর্থ মূল নাও</text>
</svg>
:::

### $n$ তম মূল

::: concept নকশাটা ধরে ফেলো
সূচক $\dfrac12$ হলে **দুবার** গুণ করলে ভিত্তি ফিরে আসে; সূচক $\dfrac13$ হলে **তিনবার**। তাহলে সূচক $\dfrac1n$ হলে $n$ বার গুণ করলে ভিত্তি ফিরে আসার কথা। সত্যিই তাই — $n$ সংখ্যক $a^{\frac1n}$ গুণ করলে সূচকে $n$ সংখ্যক $\dfrac1n$ যোগ হয়, আর সেই যোগফল $n\times\dfrac1n=1$।
:::

$$\underbrace{a^{\frac1n}\times a^{\frac1n}\times\cdots\times a^{\frac1n}}_{n\ \text{সংখ্যক}}
=a^{\frac1n+\frac1n+\cdots+\frac1n}=a^{n\times\frac1n}=a^{1}=a$$

বামপক্ষ $n$ সংখ্যক $a^{\frac1n}$ এর গুণফল, অর্থাৎ $\left(a^{\frac1n}\right)^n$। তাই $a^{\frac1n}$ এর $n$ তম ঘাত $a$; উল্টো দিক থেকে বললে, $a$ এর $n$ তম মূল হলো $a^{\frac1n}$।

::: formula $n$ তম মূল
$$\left(a^{\frac1n}\right)^n=a\qquad\text{এবং}\qquad a \text{ এর } n \text{ তম মূল}=a^{\frac1n}=\sqrt[n]{a}$$

এখানে $a>0$ এবং $n$ একটি স্বাভাবিক সংখ্যা ($n\geq2$)। $n=2$ হলে চিহ্নের কাঁধে $2$ লেখা হয় না: $\sqrt[2]{a}=\sqrt a$।
:::

::: compare মূল আকার ও সূচক আকার — একই সংখ্যার দুই রকম লেখা
| নাম | মূল আকার | সূচক আকার | উদাহরণ |
|---|---|---|---|
| বর্গমূল (দ্বিতীয় মূল) | $\sqrt a$ | $a^{\frac12}$ | $\sqrt{49}=49^{\frac12}=7$ |
| ঘনমূল (তৃতীয় মূল) | $\sqrt[3]{a}$ | $a^{\frac13}$ | $\sqrt[3]{125}=125^{\frac13}=5$ |
| চতুর্থ মূল | $\sqrt[4]{a}$ | $a^{\frac14}$ | $\sqrt[4]{16}=16^{\frac14}=2$ |
| $n$ তম মূল | $\sqrt[n]{a}$ | $a^{\frac1n}$ | $\sqrt[5]{32}=32^{\frac15}=2$ |
:::

মূলকে সূচক আকারে লেখার সুবিধা হলো, তখন মূলযুক্ত রাশিতেও সূচকের সব সূত্র সরাসরি চালানো যায়। যেমন $\sqrt[3]{5}\times\sqrt[3]{5}=5^{\frac13}\times5^{\frac13}=5^{\frac23}$।

::: warn
- $a^{\frac12}$ মানে $a$ এর অর্ধেক নয়: $16^{\frac12}=\sqrt{16}=4$, কিন্তু $16\times\dfrac12=8$।
- $a^{\frac1n}$ ও $\sqrt[n]{a}$ দিয়ে ধনাত্মক $a$ এর **ধনাত্মক** মূলটিকেই বোঝানো হয়: $\sqrt{9}=3$, $-3$ নয় (যদিও $(-3)^2=9$)।
- ভিত্তি ঋণাত্মক হলে জোড় মূল বাস্তব সংখ্যায় পাওয়া যায় না: কোনো বাস্তব সংখ্যার বর্গ $-4$ হয় না, তাই $(-4)^{\frac12}$ বাস্তব সংখ্যা নয়। (বিজোড় মূলে এ অসুবিধা নেই: $\sqrt[3]{-8}=-2$, কারণ $(-2)^3=-8$।) ঝামেলা এড়াতে ভগ্নাংশ সূচকের হিসাবে ভিত্তি ধনাত্মক ধরা হয়।
:::

### মূলদ সূচক $a^{\frac mn}$

ধরো $a>0$। সূচকের লব $1$ না হয়ে অন্য পূর্ণসংখ্যা $m$ হলে ঘাতের ঘাতের সূত্র $(a^m)^n=a^{mn}$ দিয়ে সূচকটিকে দুই টুকরো করো:

$$a^{\frac mn}=a^{\frac1n\times m}=\left(a^{\frac1n}\right)^m=\left(\sqrt[n]{a}\right)^m
\qquad\text{অথবা}\qquad
a^{\frac mn}=a^{m\times\frac1n}=\left(a^m\right)^{\frac1n}=\sqrt[n]{a^m}$$

::: formula মূলদ সূচক
$a>0$, $m$ পূর্ণসংখ্যা এবং $n$ স্বাভাবিক সংখ্যা ($n\geq2$) হলে

$$a^{\frac mn}=\left(\sqrt[n]{a}\right)^m=\sqrt[n]{a^m}\qquad\qquad a^{-\frac mn}=\frac{1}{a^{\frac mn}}$$

সূচকের পাঁচটি সূত্রই মূলদ সূচকের জন্যও খাটে।
:::

::: cards ভগ্নাংশ সূচক পড়ার তিন চাবি
- **হর → কোন মূল**
  $a^{\frac m{\color{#c2410c}n}}$ এর হর $n$ বলে দেয় $n$ তম মূল নিতে হবে।
- **লব → কোন ঘাত**
  লব $m$ বলে দেয় মূলটিকে $m$ তম ঘাতে তুলতে হবে।
- **ঋণাত্মক চিহ্ন → বিপরীত**
  সূচকের আগে $-$ থাকলে পুরো রাশিটি হরে চলে যায়: $a^{-\frac mn}=\dfrac1{a^{\frac mn}}$।
:::

::: fig চিত্র: $8^{\frac23}$ এর মান — হর $3$ দেখে ঘনমূল, লব $2$ দেখে বর্গ: $8^{\frac23}=\left(\sqrt[3]{8}\right)^2=2^2=4$
<svg viewBox="0 0 440 190" width="420" class="anim">
<text x="208" y="56" font-size="36" font-weight="700" font-family="KaTeX_Main, Times New Roman, serif" class="s1" text-anchor="middle">8</text>
<text x="238" y="22" class="num b tC s1" text-anchor="middle">2</text>
<line x1="229" y1="27" x2="247" y2="27" class="thin s1"/>
<text x="238" y="43" class="num b tB s1" text-anchor="middle">3</text>
<path d="M 238 48 Q 238 84 168 104" class="dash thin sB s2"/>
<path d="M 248 18 Q 297 22 297 100" class="dash thin sC s4"/>
<rect x="40" y="122" width="64" height="38" rx="6" class="fillA sA s1"/>
<text x="72" y="147" class="num big b tA s1" text-anchor="middle">8</text>
<line x1="110" y1="141" x2="184" y2="141" class="sB arrow s2"/>
<text x="147" y="118" class="bn tB s2" text-anchor="middle">হর 3</text>
<text x="147" y="134" class="bn tB s2" text-anchor="middle">ঘনমূল</text>
<rect x="190" y="122" width="64" height="38" rx="6" class="fillB sB s3"/>
<text x="222" y="147" class="num big b tB s3" text-anchor="middle">2</text>
<line x1="260" y1="141" x2="334" y2="141" class="sC arrow s4"/>
<text x="297" y="118" class="bn tC s4" text-anchor="middle">লব 2</text>
<text x="297" y="134" class="bn tC s4" text-anchor="middle">বর্গ</text>
<rect x="340" y="122" width="64" height="38" rx="6" class="fillC sC s5"/>
<text x="372" y="147" class="num big b tC s5" text-anchor="middle">4</text>
<text x="72" y="178" class="bn small s1" text-anchor="middle">ভিত্তি</text>
<text x="222" y="178" class="bn small s3" text-anchor="middle">মূল নেওয়ার পর</text>
<text x="372" y="178" class="bn small s5" text-anchor="middle">মান</text>
</svg>
:::

::: tip
মান বের করার সময় **আগে মূল, পরে ঘাত** নিলে সংখ্যা ছোট থাকে। $8^{\frac23}$ কে $\sqrt[3]{8^2}=\sqrt[3]{64}$ ধরলেও উত্তর $4$, কিন্তু $\left(\sqrt[3]{8}\right)^2=2^2$ অনেক সহজ। আরও সহজ উপায়: ভিত্তিকে আগে ঘাত আকারে লিখে নাও — $8^{\frac23}=(2^3)^{\frac23}=2^{3\times\frac23}=2^2=4$।
:::

::: example বাড়তি উদাহরণ ক
মান নির্ণয় করো: (ক) $27^{\frac23}$ &emsp; (খ)&nbsp;$16^{-\frac34}$ &emsp; (গ)&nbsp;$\left(\dfrac{25}{9}\right)^{\frac32}$

::: sol
প্রতিটিতে ভিত্তিকে ঘাত আকারে লিখে $(a^m)^n=a^{mn}$ সূত্র ব্যবহার করো।

**(ক)** $27=3^3$
$$27^{\frac23}=(3^3)^{\frac23}=3^{3\times\frac23}=3^2=9$$

**(খ)** $16=2^4$
$$16^{-\frac34}=(2^4)^{-\frac34}=2^{4\times\left(-\frac34\right)}=2^{-3}=\frac1{2^3}=\frac18$$

**(গ)** $\dfrac{25}{9}=\left(\dfrac53\right)^2$
$$\left(\frac{25}{9}\right)^{\frac32}=\left\{\left(\frac53\right)^2\right\}^{\frac32}=\left(\frac53\right)^{2\times\frac32}=\left(\frac53\right)^3=\frac{125}{27}$$

**উত্তর:** (ক) $9$ &emsp; (খ)&nbsp;$\dfrac18$ &emsp; (গ)&nbsp;$\dfrac{125}{27}$
:::
:::

::: example বাড়তি উদাহরণ খ
সরল করো: $\sqrt2\times\sqrt[3]{2}\div\sqrt[6]{2}$

::: sol
তিনটি মূলের ক্রম আলাদা ($2$, $3$, $6$), তাই মূল চিহ্নের ভেতরের সংখ্যাগুলোকে সরাসরি গুণ-ভাগ করা যায় না। সবগুলোকে সূচক আকারে লেখো — ভিত্তি একই ($2$) হওয়ায় সূচকগুলো যোগ-বিয়োগ হবে।

$$\begin{aligned}
\sqrt2\times\sqrt[3]{2}\div\sqrt[6]{2} &= 2^{\frac12}\times2^{\frac13}\div2^{\frac16} \\
&= 2^{\frac12+\frac13-\frac16} \\
&= 2^{\frac{3+2-1}{6}} \\
&= 2^{\frac46}=2^{\frac23} \\
&= \sqrt[3]{2^2}=\sqrt[3]{4}
\end{aligned}$$

**উত্তর:** $\sqrt[3]{4}$
:::
:::

### মূল ও সূচকযুক্ত রাশির সরলীকরণ

::: steps মূলযুক্ত রাশি সরল করার ধাপ
1. **মূলকে সূচকে লেখো:** $\sqrt[n]{a}$ এর জায়গায় $a^{\frac1n}$, আর হরে থাকা ঘাতকে ঋণাত্মক সূচকে: $\dfrac1{a^k}=a^{-k}$।
2. **ভিত্তি ভাঙো:** প্রতিটি ভিত্তিকে মৌলিক উৎপাদকের ঘাতে লেখো ($12=2^2\times3$, $54=2\times3^3$)।
3. **সূচক বণ্টন করো:** $(ab)^n=a^nb^n$ ও $(a^m)^n=a^{mn}$ দিয়ে বন্ধনী খোলো।
4. **একই ভিত্তি একত্র করো:** গুণে সূচক যোগ, ভাগে সূচক বিয়োগ।
5. **উত্তর সাজাও:** ঋণাত্মক সূচক থাকলে হরে নাও, ভগ্নাংশ সূচককে চাইলে আবার মূল আকারে লেখো।
:::

::: example উদাহরণ ৪
সরল করো: (ক) $(12)^{-\frac12}\times\sqrt[3]{54}$ &emsp; (খ)&nbsp;$(-3)^3\times\left(-\dfrac12\right)^2$

::: sol
**(ক)** $12=2^2\times3$ এবং $54=2\times3^3$। আলাদা করে দুটি অংশ সাজাও:

$$\begin{aligned}
(12)^{-\frac12} &= (2^2\times3)^{-\frac12}=(2^2)^{-\frac12}\times3^{-\frac12}=2^{-1}\times3^{-\frac12} \\
\sqrt[3]{54} &= (2\times3^3)^{\frac13}=2^{\frac13}\times(3^3)^{\frac13}=2^{\frac13}\times3^{1}
\end{aligned}$$

এখন গুণ করে একই ভিত্তির সূচক যোগ করো:

$$\begin{aligned}
(12)^{-\frac12}\times\sqrt[3]{54} &= 2^{-1}\times3^{-\frac12}\times2^{\frac13}\times3^{1} \\
&= 2^{-1+\frac13}\times3^{1-\frac12} \\
&= 2^{-\frac23}\times3^{\frac12} \\
&= \frac{3^{\frac12}}{2^{\frac23}} \\[5pt]
&= \frac{\sqrt3}{\sqrt[3]{2^2}}=\frac{\sqrt3}{\sqrt[3]{4}}
\end{aligned}$$

**(খ)** এখানে সূচক পূর্ণসংখ্যা, তাই সরাসরি গুণ করো। ঋণাত্মক সংখ্যা তিনবার (বিজোড় বার) গুণ করলে ফল ঋণাত্মক, দুবার (জোড় বার) গুণ করলে ধনাত্মক।

$$\begin{aligned}
(-3)^3\times\left(-\frac12\right)^2 &= (-3)\times(-3)\times(-3)\times\left(-\frac12\right)\times\left(-\frac12\right) \\[5pt]
&= -27\times\frac14 \\[5pt]
&= -\frac{27}{4}
\end{aligned}$$

**উত্তর:** (ক) $\dfrac{\sqrt3}{\sqrt[3]{4}}$ &emsp; (খ)&nbsp;$-\dfrac{27}{4}$
:::
:::

::: warn
- $(-3)^2=9$, কিন্তু $-3^2=-9$। বন্ধনী থাকলে তবেই ঋণাত্মক চিহ্নটি ঘাতের ভেতরে পড়ে।
- $\sqrt{a+b}\neq\sqrt a+\sqrt b$: যেমন $\sqrt{9+16}=\sqrt{25}=5$, অথচ $\sqrt9+\sqrt{16}=3+4=7$। সূচকের সূত্র গুণ-ভাগে খাটে, যোগ-বিয়োগে নয়।
- আলাদা ভিত্তির সূচক যোগ করা যায় না: $2^{\frac13}\times3^{\frac12}$ কে আর একত্র করা যায় না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৮০)
সরল করো: (ক) $\dfrac{2^4\cdot2^2}{32}$ &emsp; (খ)&nbsp;$\left(\dfrac23\right)^{\frac52}\times\left(\dfrac23\right)^{-\frac52}$ &emsp; (গ)&nbsp;$8^{\frac34}\div8^{\frac12}$

::: sol
**(ক)** $32=2^5$ লিখে নাও।

$$\frac{2^4\cdot2^2}{32}=\frac{2^{4+2}}{2^5}=\frac{2^6}{2^5}=2^{6-5}=2^1=2$$

**(খ)** ভিত্তি একই ($\dfrac23$), তাই সূচক যোগ হবে।

$$\left(\frac23\right)^{\frac52}\times\left(\frac23\right)^{-\frac52}=\left(\frac23\right)^{\frac52+\left(-\frac52\right)}=\left(\frac23\right)^{0}=1$$

**(গ)** ভিত্তি একই ($8$), ভাগে সূচক বিয়োগ হবে। শেষে $8=2^3$ বসাও।

$$\begin{aligned}
8^{\frac34}\div8^{\frac12} &= 8^{\frac34-\frac12}=8^{\frac{3-2}{4}}=8^{\frac14} \\
&= (2^3)^{\frac14}=2^{\frac34}
\end{aligned}$$

মূল আকারে $8^{\frac14}=\sqrt[4]{8}$।

**উত্তর:** (ক) $2$ &emsp; (খ)&nbsp;$1$ &emsp; (গ)&nbsp;$\sqrt[4]{8}$ বা $2^{\frac34}$
:::
:::
