::: goals
- ধনাত্মক পূর্ণসাংখ্যিক, শূন্য ও ঋণাত্মক পূর্ণসাংখ্যিক সূচকের অর্থ বুঝে ব্যবহার করতে পারবে।
- সূচকের সূত্রগুলো (গুণ, ভাগ, গুণফলের ঘাত, ভাগফলের ঘাত, ঘাতের ঘাত) বলতে এবং সেগুলো দিয়ে সমস্যা সমাধান করতে পারবে।
- $n$ তম মূল ও মূলদ (ভগ্নাংশ) সূচক ব্যাখ্যা করতে এবং $n$ তম মূলকে সূচক আকারে লিখতে পারবে।
- লগারিদম কী তা ব্যাখ্যা করতে এবং লগারিদমের সূত্রগুলো প্রমাণ ও প্রয়োগ করতে পারবে।
- সাধারণ লগারিদম ও স্বাভাবিক লগারিদম আলাদা করে চিনতে পারবে।
- সংখ্যাকে বৈজ্ঞানিক রূপে লিখতে এবং সাধারণ লগারিদমের পূর্ণক ও অংশক বের করতে পারবে।
- ক্যালকুলেটরের সাহায্যে সাধারণ ও স্বাভাবিক লগারিদম নির্ণয় করতে পারবে।
:::

## ৪.১ সূচক ও সূচকের সূত্রাবলি

আলো এক সেকেন্ডে প্রায় $300000000$ মিটার পথ যায়, আর একটি হাইড্রোজেন পরমাণুর ব্যাসার্ধ প্রায় $0.0000000037$ সেমি। এতগুলো শূন্য গুনে গুনে লিখতে গেলে ভুল হওয়াই স্বাভাবিক। সূচক ব্যবহার করলে সংখ্যা দুটি দাঁড়ায় $3\times10^8$ ও $3.7\times10^{-9}$ — ছোট, পরিষ্কার, হিসাবেও সুবিধা। আবার সূচক থেকেই জন্ম **লগারিদমের**, যা বড় বড় গুণ, ভাগ ও ঘাতের হিসাবকে যোগ, বিয়োগ ও গুণে নামিয়ে আনে। ক্যালকুলেটর ও কম্পিউটার আসার আগে বিজ্ঞানের ভারী হিসাব করার প্রধান উপায় ছিল এটিই।

পুরো অধ্যায়ে কোন পথে এগোবে, আগে এক নজরে দেখে নাও।

::: steps অধ্যায়ের পথ-নকশা
1. **সূচক ও তার সূত্র (৪.১):** একই সংখ্যার বারবার গুণকে ছোট করে লেখা — $a^n$; সূচকের পাঁচটি সূত্র; শূন্য ও ঋণাত্মক সূচক $a^0$, $a^{-n}$।
2. **$n$ তম মূল ও মূলদ সূচক (৪.২):** সূচক ভগ্নাংশ হলে কী হয় — $a^{\frac1n}=\sqrt[n]{a}$; সূচকযুক্ত সমীকরণের সমাধান।
3. **লগারিদম ও তার সূত্র (৪.৩):** সূচকের উল্টো প্রশ্ন — $a^x=N$ হলে $x=\log_a N$, যেখানে $a>0$ ও $a\neq1$; লগারিদমের সূত্রাবলি।
4. **সংখ্যার বৈজ্ঞানিক রূপ (৪.৪):** খুব বড় বা খুব ছোট সংখ্যাকে $a\times10^n$ আকারে লেখা, যেখানে $1\leq a<10$ ও $n$ পূর্ণসংখ্যা; সাধারণ ও স্বাভাবিক লগারিদম।
5. **পূর্ণক ও অংশক (৪.৪):** সাধারণ লগারিদমের দুই অংশ চেনা এবং ক্যালকুলেটরে লগের মান বের করা।
:::

### সূচকীয় রাশি: ভিত্তি ও সূচক (Exponents or Indices)

ষষ্ঠ শ্রেণিতে সূচকের ধারণা এবং সপ্তম শ্রেণিতে গুণ ও ভাগের সূচক নিয়ম তুমি পেয়েছ। এখানে সেগুলোই গুছিয়ে, কারণসহ দেখা হবে।

::: concept একই সংখ্যার বারবার গুণ
একটি কাগজ একবার ভাঁজ করলে $2$ স্তর হয়। আবার ভাঁজ করলে $2\times2=4$ স্তর, তৃতীয়বারে $2\times2\times2=8$ স্তর। এভাবে $10$ বার ভাঁজ করতে পারলে স্তর হতো $10$টি $2$-এর গুণফল, অর্থাৎ $1024$। এত লম্বা গুণ না লিখে ছোট করে লিখি $2^{10}$। একই সংখ্যাকে বারবার গুণ করার সংক্ষিপ্ত রূপ হলো **সূচকীয় রাশি**; এখানে উপরের ছোট $10$ হলো **সূচক**।
:::

::: fig চিত্র: কাগজ ভাঁজের সংখ্যা বাড়লে স্তরের সংখ্যা প্রতিবার দ্বিগুণ হয় — $2,\ 2^2,\ 2^3,\ 2^4,\ 2^5$
<svg viewBox="0 0 440 246" width="420" class="anim">
<line x1="24" y1="196" x2="420" y2="196" class="axis"/>
<rect x="40" y="186" width="44" height="10" class="fillA sA s1"/>
<rect x="120" y="176" width="44" height="20" class="fillA sA s2"/>
<rect x="200" y="156" width="44" height="40" class="fillA sA s3"/>
<rect x="280" y="116" width="44" height="80" class="fillA sA s4"/>
<rect x="360" y="36" width="44" height="160" class="fillB sB s5"/>
<text x="62" y="178" class="num s1" text-anchor="middle">2<tspan dy="-6" class="small">1</tspan><tspan dy="6"> = 2</tspan></text>
<text x="142" y="168" class="num s2" text-anchor="middle">2<tspan dy="-6" class="small">2</tspan><tspan dy="6"> = 4</tspan></text>
<text x="222" y="148" class="num s3" text-anchor="middle">2<tspan dy="-6" class="small">3</tspan><tspan dy="6"> = 8</tspan></text>
<text x="302" y="108" class="num s4" text-anchor="middle">2<tspan dy="-6" class="small">4</tspan><tspan dy="6"> = 16</tspan></text>
<text x="382" y="28" class="num b tB s5" text-anchor="middle">2<tspan dy="-6" class="small">5</tspan><tspan dy="6"> = 32</tspan></text>
<text x="62" y="214" class="bn s1" text-anchor="middle">1 ভাঁজ</text>
<text x="142" y="214" class="bn s2" text-anchor="middle">2 ভাঁজ</text>
<text x="222" y="214" class="bn s3" text-anchor="middle">3 ভাঁজ</text>
<text x="302" y="214" class="bn s4" text-anchor="middle">4 ভাঁজ</text>
<text x="382" y="214" class="bn s5" text-anchor="middle">5 ভাঁজ</text>
<text x="62" y="234" class="num small s1" text-anchor="middle">2</text>
<text x="142" y="234" class="num small s2" text-anchor="middle">2×2</text>
<text x="222" y="234" class="num small s3" text-anchor="middle">2×2×2</text>
<text x="302" y="234" class="num small s4" text-anchor="middle">2×2×2×2</text>
<text x="382" y="234" class="num small s5" text-anchor="middle">2×2×2×2×2</text>
</svg>
:::

::: formula সূচকীয় রাশি, ভিত্তি ও সূচক
$a$ যেকোনো বাস্তব সংখ্যা এবং $n$ যেকোনো ধনাত্মক পূর্ণসংখ্যা হলে

$$a^n=\underbrace{a\times a\times a\times\cdots\times a}_{n\ \text{সংখ্যক}\ a}$$

এখানে $a$ হলো **ভিত্তি** এবং $n$ হলো **সূচক বা ঘাত**। সূচক ও ভিত্তি নিয়ে গড়া $a^n$-এর মতো রাশিকে **সূচকীয় রাশি** বলে। কথাটি উল্টো দিক থেকেও সত্য: $a^n$ দেখলে বুঝবে, $n$ সংখ্যক $a$ পরপর গুণ করা হয়েছে।
:::

::: fig চিত্র: সূচকীয় রাশি $2^5$-এর অঙ্গ-পরিচয় — নিচের বড় সংখ্যাটি ভিত্তি, উপরের ছোটটি সূচক
<svg viewBox="0 0 490 176" width="460" class="anim">
<text x="70" y="118" font-size="64" font-family="KaTeX_Main, Times New Roman, serif" class="tA s1">2</text>
<text x="104" y="84" font-size="34" font-family="KaTeX_Main, Times New Roman, serif" class="tB s2">5</text>
<line x1="56" y1="144" x2="76" y2="124" class="aux arrow s1"/>
<text x="48" y="162" class="bn b tA s1" text-anchor="middle">ভিত্তি</text>
<line x1="150" y1="34" x2="126" y2="54" class="hl arrow s2"/>
<text x="154" y="32" class="bn b tB s2">সূচক বা ঘাত</text>
<text x="205" y="112" font-size="24" font-family="KaTeX_Main, Times New Roman, serif" class="s3" text-anchor="middle">=</text>
<text x="240" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="tA s3" text-anchor="middle">2</text>
<text x="260" y="111" font-size="19" font-family="KaTeX_Main, Times New Roman, serif" class="s3" text-anchor="middle">×</text>
<text x="280" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="tA s3" text-anchor="middle">2</text>
<text x="300" y="111" font-size="19" font-family="KaTeX_Main, Times New Roman, serif" class="s3" text-anchor="middle">×</text>
<text x="320" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="tA s3" text-anchor="middle">2</text>
<text x="340" y="111" font-size="19" font-family="KaTeX_Main, Times New Roman, serif" class="s3" text-anchor="middle">×</text>
<text x="360" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="tA s3" text-anchor="middle">2</text>
<text x="380" y="111" font-size="19" font-family="KaTeX_Main, Times New Roman, serif" class="s3" text-anchor="middle">×</text>
<text x="400" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="tA s3" text-anchor="middle">2</text>
<path d="M232 124 q0 7 7 7 h74 q7 0 7 7 q0 -7 7 -7 h74 q7 0 7 -7" pathLength="1" class="draw hl s4"/>
<text x="320" y="160" class="bn tB s4" text-anchor="middle">5 টি 2-এর ক্রমিক গুণ</text>
<text x="430" y="112" font-size="24" font-family="KaTeX_Main, Times New Roman, serif" class="s5" text-anchor="middle">=</text>
<text x="462" y="113" font-size="26" font-family="KaTeX_Main, Times New Roman, serif" class="b s5" text-anchor="middle">32</text>
</svg>
:::

পড়ার নিয়ম: $a^2$ হলো "$a$-এর বর্গ", $a^3$ হলো "$a$-এর ঘন", আর $a^n$ হলো "$a$-এর সূচক $n$" বা "$a$-এর ঘাত $n$"। সূচক $1$ হলে একটিই $a$ থাকে, তাই $a^1=a$।

::: warn
- $2^3$ মানে $2\times3=6$ নয়; $2^3=2\times2\times2=8$। সূচক বলে ভিত্তিটি *কয়টি* নিয়ে গুণ হবে; ভিত্তিকে সূচক দিয়ে গুণ করতে বলে না।
- বন্ধনী খেয়াল করো: $(-2)^4=(-2)\times(-2)\times(-2)\times(-2)=16$, কিন্তু $-2^4=-(2\times2\times2\times2)=-16$। বন্ধনী না থাকলে সূচকটি শুধু $2$-এর, চিহ্নের নয়।
:::

::: tip
ভিত্তি ঋণাত্মক হলে জোড় ঘাতে ফল ধনাত্মক, বিজোড় ঘাতে ঋণাত্মক: $(-2)^4=16$, $(-2)^5=-32$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭৬)
নিচের সারণিতে খালি ঘরগুলো পূরণ করো।

| একই সংখ্যা বা রাশির ক্রমিক গুণ | সূচকীয় রাশি | ভিত্তি | ঘাত বা সূচক |
|---|---|---|---|
| $2\times2\times2$ | $2^3$ | $2$ | $3$ |
| $3\times3\times3\times3$ | ▢ | $3$ | ▢ |
| $a\times a\times a$ | $a^3$ | ▢ | ▢ |
| $b\times b\times b\times b\times b$ | ▢ | ▢ | $5$ |

::: sol
যে সংখ্যাটি বারবার গুণ হচ্ছে সেটি ভিত্তি; সেটি যতবার আছে, সেই সংখ্যাই সূচক।

- **দ্বিতীয় সারি:** $3\times3\times3\times3$-এ $4$টি $3$ আছে। তাই সূচকীয় রাশি $3^4$, ভিত্তি $3$, সূচক $4$।
- **তৃতীয় সারি:** $a\times a\times a$-এ $3$টি $a$ আছে। তাই সূচকীয় রাশি $a^3$, ভিত্তি $a$, সূচক $3$।
- **চতুর্থ সারি:** $b\times b\times b\times b\times b$-এ $5$টি $b$ আছে। তাই সূচকীয় রাশি $b^5$, ভিত্তি $b$, সূচক $5$।

**উত্তর:** খালি ঘরগুলো সারি ধরে — দ্বিতীয় সারিতে $3^4$ ও $4$; তৃতীয় সারিতে $a$ ও $3$; চতুর্থ সারিতে $b^5$ ও $b$।
:::
:::

#### সূচক কেমন সংখ্যা হতে পারে

এতক্ষণ সূচক ছিল $1, 2, 3, \ldots$ অর্থাৎ ধনাত্মক পূর্ণসংখ্যা। কিন্তু সূচক ঋণাত্মক পূর্ণসংখ্যা, এমনকি ধনাত্মক বা ঋণাত্মক ভগ্নাংশও হতে পারে। পাঠ্যবইয়ের ভাষায়: ভিত্তি $a\in\mathbb{R}$ (বাস্তব সংখ্যার সেট) এবং সূচক $n\in\mathbb{Q}$ (মূলদ সংখ্যার সেট) এর জন্য $a^n$ সংজ্ঞায়িত; বিশেষ ক্ষেত্রে $n\in\mathbb{N}$ (স্বাভাবিক সংখ্যার সেট) ধরা হয়। কোন ধরনের সূচকে ভিত্তির উপর কী শর্ত লাগে (যেমন ঋণাত্মক সূচকে $a\neq0$), তা যথাস্থানে বলা হবে।

::: cards সূচকের ধরন ও কোথায় শিখবে
- **ধনাত্মক পূর্ণসংখ্যা**
  $2^5=32$ — বারবার গুণ। এই পাঠের শুরু এখান থেকেই।
- **শূন্য**
  $7^0=1$ — এই পাঠেই, "সংজ্ঞা ১"।
- **ঋণাত্মক পূর্ণসংখ্যা**
  $2^{-3}=\dfrac18$ — এই পাঠেই, "সংজ্ঞা ২"।
- **ভগ্নাংশ (মূলদ সূচক)**
  $5^{\frac12}=\sqrt5$ — পরের অনুচ্ছেদ ৪.২-এ।
- **অমূলদ**
  $2^{\sqrt3}$ — এমন সূচকও হয়, তবে মাধ্যমিক স্তরের পাঠ্যসূচির বাইরে।
:::

### সূচকের সূত্রাবলি (Laws of Indices)

নিচের সূত্রগুলোতে ধরা হলো $a\in\mathbb{R}$ এবং $m, n\in\mathbb{N}$, অর্থাৎ ভিত্তি যেকোনো বাস্তব সংখ্যা (হরে থাকলে অশূন্য) আর সূচক স্বাভাবিক সংখ্যা। প্রতিটি সূত্রের পেছনে একটাই বুদ্ধি: **গুণে মোট কয়টি $a$ আছে, তা গুনে ফেলা।**

#### সূত্র ১ (গুণ)

::: concept একই ভিত্তির গুণে সূচক যোগ হয়
$a^3$ মানে $3$টি $a$-এর গুণ, $a^2$ মানে $2$টি $a$-এর গুণ। দুটোকে গুণ করলে সব মিলিয়ে $3+2=5$টি $a$ গুণ হচ্ছে। তাই $a^3\times a^2=a^5$।
:::

::: fig চিত্র: $a^3\times a^2$ — দুই দলের সব $a$ এক সারিতে আনলে মোট $3+2=5$টি $a$, অর্থাৎ $a^5$
<svg viewBox="0 0 430 190" width="400" class="anim">
<rect x="40" y="24" width="118" height="48" rx="8" class="fillA sA s1"/>
<circle cx="66" cy="48" r="15" class="fillW sA s1"/>
<circle cx="99" cy="48" r="15" class="fillW sA s1"/>
<circle cx="132" cy="48" r="15" class="fillW sA s1"/>
<text x="66" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="99" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="132" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="180" y="54" class="num big s1" text-anchor="middle">×</text>
<rect x="202" y="24" width="85" height="48" rx="8" class="fillB sB s1"/>
<circle cx="228" cy="48" r="15" class="fillW sB s1"/>
<circle cx="261" cy="48" r="15" class="fillW sB s1"/>
<text x="228" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="261" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="99" y="94" class="num tA s1" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">3</tspan></text>
<text x="244" y="94" class="num tB s1" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">2</tspan></text>
<line x1="170" y1="92" x2="170" y2="120" class="aux arrow s2"/>
<text x="182" y="114" class="bn small tA s2">সব a একসাথে গুনি</text>
<rect x="40" y="128" width="184" height="48" rx="8" class="fillC sC s3"/>
<circle cx="66" cy="152" r="15" class="fillW sA s3"/>
<circle cx="99" cy="152" r="15" class="fillW sA s3"/>
<circle cx="132" cy="152" r="15" class="fillW sA s3"/>
<circle cx="165" cy="152" r="15" class="fillW sB s3"/>
<circle cx="198" cy="152" r="15" class="fillW sB s3"/>
<text x="66" y="157" class="lbl s3" text-anchor="middle">a</text>
<text x="99" y="157" class="lbl s3" text-anchor="middle">a</text>
<text x="132" y="157" class="lbl s3" text-anchor="middle">a</text>
<text x="165" y="157" class="lbl s3" text-anchor="middle">a</text>
<text x="198" y="157" class="lbl s3" text-anchor="middle">a</text>
<text x="240" y="158" class="num big tC s4">= <tspan class="lbl">a</tspan><tspan dy="-7" class="small">5</tspan><tspan dy="7"> = </tspan><tspan class="lbl">a</tspan><tspan dy="-7" class="small">3+2</tspan></text>
</svg>
:::

সাধারণভাবে, $a^m$-এ $m$টি এবং $a^n$-এ $n$টি $a$ আছে; গুণ করলে মোট $(m+n)$টি:

$$\begin{aligned}
a^m\times a^n &= \underbrace{(a\times a\times\cdots\times a)}_{m\ \text{সংখ্যক}}\times\underbrace{(a\times a\times\cdots\times a)}_{n\ \text{সংখ্যক}} \\
&= \underbrace{a\times a\times a\times\cdots\times a}_{(m+n)\ \text{সংখ্যক}} \\
&= a^{m+n}
\end{aligned}$$

::: formula সূত্র ১ (গুণ)
$$a^m\times a^n=a^{m+n}$$

একই ভিত্তির দুটি সূচকীয় রাশি গুণ করলে ভিত্তি একই থাকে, সূচক দুটি **যোগ** হয়। যেমন $5^3\times5^4=5^{3+4}=5^7$।
:::

#### সূত্র ২ (ভাগ)

::: concept ভাগে উপর-নিচের $a$ কাটাকাটি হয়
$\dfrac{a^5}{a^3}$-এ লবে $5$টি, হরে $3$টি $a$ ($a\neq0$)। হরের $3$টি $a$ লবের $3$টি $a$-এর সাথে কাটা যায়; লবে থাকে $5-3=2$টি $a$। তাই $\dfrac{a^5}{a^3}=a^2$।

উল্টোটা হলে, অর্থাৎ $\dfrac{a^3}{a^5}$-এ, কাটাকাটির পর বাড়তি $5-3=2$টি $a$ থেকে যায় **হরে**। তাই $\dfrac{a^3}{a^5}=\dfrac{1}{a^2}$।
:::

::: fig চিত্র: $\dfrac{a^5}{a^3}$ — উপর-নিচের তিন জোড়া $a$ কাটা গেলে লবে থাকে $5-3=2$টি $a$
<svg viewBox="0 0 440 160" width="410" class="anim">
<text x="52" y="66" class="num big" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">5</tspan></text>
<line x1="36" y1="78" x2="68" y2="78"/>
<text x="52" y="100" class="num big" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">3</tspan></text>
<text x="88" y="84" class="num big" text-anchor="middle">=</text>
<circle cx="130" cy="42" r="15" class="fillA sA"/>
<circle cx="166" cy="42" r="15" class="fillA sA"/>
<circle cx="202" cy="42" r="15" class="fillA sA"/>
<circle cx="238" cy="42" r="15" class="fillC sC"/>
<circle cx="274" cy="42" r="15" class="fillC sC"/>
<line x1="108" y1="78" x2="296" y2="78" class="thick"/>
<circle cx="130" cy="114" r="15" class="fillA sA"/>
<circle cx="166" cy="114" r="15" class="fillA sA"/>
<circle cx="202" cy="114" r="15" class="fillA sA"/>
<text x="130" y="47" class="lbl" text-anchor="middle">a</text>
<text x="166" y="47" class="lbl" text-anchor="middle">a</text>
<text x="202" y="47" class="lbl" text-anchor="middle">a</text>
<text x="238" y="47" class="lbl" text-anchor="middle">a</text>
<text x="274" y="47" class="lbl" text-anchor="middle">a</text>
<text x="130" y="119" class="lbl" text-anchor="middle">a</text>
<text x="166" y="119" class="lbl" text-anchor="middle">a</text>
<text x="202" y="119" class="lbl" text-anchor="middle">a</text>
<line x1="116" y1="56" x2="144" y2="28" pathLength="1" class="draw hl thick s1"/>
<line x1="116" y1="128" x2="144" y2="100" pathLength="1" class="draw hl thick s1"/>
<line x1="152" y1="56" x2="180" y2="28" pathLength="1" class="draw hl thick s2"/>
<line x1="152" y1="128" x2="180" y2="100" pathLength="1" class="draw hl thick s2"/>
<line x1="188" y1="56" x2="216" y2="28" pathLength="1" class="draw hl thick s3"/>
<line x1="188" y1="128" x2="216" y2="100" pathLength="1" class="draw hl thick s3"/>
<text x="312" y="72" class="num big tC s4">= <tspan class="lbl">a</tspan> × <tspan class="lbl">a</tspan> = <tspan class="lbl">a</tspan><tspan dy="-7" class="small">2</tspan></text>
<text x="312" y="104" class="num big tC s5">= <tspan class="lbl">a</tspan><tspan dy="-7" class="small">5−3</tspan></text>
<text x="256" y="17" class="bn small tC s4" text-anchor="middle">বাকি 2 টি a</text>
</svg>
:::

সাধারণভাবে ($a\neq0$), $m>n$ হলে হরের $n$টি $a$-ই লবের $n$টির সাথে কাটা যায়:

$$\begin{aligned}
\frac{a^m}{a^n} &= \frac{\overbrace{a\times a\times\cdots\times a}^{m\ \text{সংখ্যক}}}{\underbrace{a\times a\times\cdots\times a}_{n\ \text{সংখ্যক}}} \\
&= \underbrace{a\times a\times\cdots\times a}_{(m-n)\ \text{সংখ্যক}} = a^{m-n}
\end{aligned}$$

আর $n>m$ হলে লবের $m$টি $a$-ই কাটা যায়; লবে থাকে $1$ এবং হরে থাকে $(n-m)$টি $a$, তাই $\dfrac{a^m}{a^n}=\dfrac{1}{a^{n-m}}$।

::: formula সূত্র ২ (ভাগ)
$$\frac{a^m}{a^n}=\begin{cases} a^{m-n} & \text{যখন } m\geq n \\[6pt] \dfrac{1}{a^{n-m}} & \text{যখন } n>m \end{cases}\qquad (a\neq0)$$

একই ভিত্তির ভাগে সূচক **বিয়োগ** হয়: বড় সূচক থেকে ছোটটি বাদ যায়, আর বাড়তি $a$-গুলো যেদিকে বেশি ছিল সেদিকেই থাকে। যেমন $\dfrac{7^6}{7^2}=7^{6-2}=7^4$ এবং $\dfrac{7^2}{7^6}=\dfrac{1}{7^{6-2}}=\dfrac{1}{7^4}$।
:::

পাঠ্যবইয়ে প্রথম শর্তটি $m\geq n$ ছাপা আছে। $m>n$ হলে কাটাকাটির যুক্তি সরাসরি খাটে। $m=n$ হলে লব ও হর সমান, ভাগফল $1$; অথচ সূত্র দেয় $a^{m-m}=a^0$। এই $a^0$-এর মানে কী, তা একটু পরেই "শূন্য সূচক"-এ ঠিক করা হবে — এবং দেখবে মানটি $1$-ই ধরা হয়।

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭৬) — ছকের খালি ঘর
নিচের ছকের খালি ঘরগুলো পূরণ করো। বাঁ দিকের স্তম্ভে $a\neq0,\ m>n$ ($m=5,\ n=3$); ডান দিকের স্তম্ভে $a\neq0,\ n>m$ ($m=3,\ n=5$)। ছকে $a^5\times a^3$ এবং $\dfrac{a^3}{a^5}$ করে দেওয়া আছে; পূরণ করতে হবে $\dfrac{a^5}{a^3}$ এবং $a^3\times a^5$।

::: sol
**খালি ঘর ১:** $\dfrac{a^5}{a^3}$ (এখানে $m=5,\ n=3$)

$$\begin{aligned}
\frac{a^5}{a^3} &= \frac{a\times a\times a\times a\times a}{a\times a\times a} \\
&= a\times a \qquad [\text{লব ও হর থেকে } 3 \text{টি করে } a \text{ কেটে}] \\
&= a^2 = a^{5-3}
\end{aligned}$$

**খালি ঘর ২:** $a^3\times a^5$ (এখানে $m=3,\ n=5$)

$$\begin{aligned}
a^3\times a^5 &= (a\times a\times a)\times(a\times a\times a\times a\times a) \\
&= a\times a\times a\times a\times a\times a\times a\times a \\
&= a^8 = a^{3+5}
\end{aligned}$$

পূরণ করা ছকটি দাঁড়ায়:

| | $m=5,\ n=3$ ($m>n$) | $m=3,\ n=5$ ($n>m$) |
|---|---|---|
| গুণ | $a^5\times a^3=a^8=a^{5+3}$ | $a^3\times a^5=a^8=a^{3+5}$ |
| ভাগ | $\dfrac{a^5}{a^3}=a^2=a^{5-3}$ | $\dfrac{a^3}{a^5}=\dfrac{1}{a^2}=\dfrac{1}{a^{5-3}}$ |

লক্ষ করো: গুণে $m$, $n$-এর কোনটি বড় তাতে কিছু যায় আসে না, সূচক যোগই হয়। ভাগে কোনটি বড় তার উপর নির্ভর করে উত্তর লবে না হরে থাকবে।
:::
:::

::: warn
- সূত্র ১ ও ২ খাটে কেবল **একই ভিত্তির গুণ ও ভাগে**। যোগ-বিয়োগে খাটে না: $2^3+2^2=8+4=12$, কিন্তু $2^{3+2}=2^5=32$।
- ভিত্তি আলাদা হলে সূচক যোগ করা যায় না: $2^3\times5^2=8\times25=200$; এটি $10^5$ নয়, $10^6$-ও নয়।
- গুণে সূচক *গুণ* করে ফেলো না: $a^3\times a^2=a^5$, $a^6$ নয়।
:::
