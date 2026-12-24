## ৫.২ সরল সমীকরণের সমাধান

*(পাঠ্যবইয়ের অনুচ্ছেদ ৫.৩, পৃষ্ঠা ৯৬–৯৯)*

সমীকরণ চিনতে শিখেছ। এবার কাজ হলো সমীকরণের ভেতরে লুকিয়ে থাকা অজানা সংখ্যাটি খুঁজে বের করা।

### সমাধান ও মূল কাকে বলে

::: concept লুকানো সংখ্যা খোঁজা
আগের অংশের ছকে দেখেছ, $x+1=5$ সমীকরণে $x$ এর জায়গায় $2$, $3$ বা $5$ বসালে দুই পক্ষ মেলে না। শুধু $4$ বসালেই বামপক্ষ $=4+1=5=$ ডানপক্ষ। তাই এই সমীকরণের লুকানো সংখ্যা $4$।
:::

::: formula সমাধান, মূল ও সিদ্ধ হওয়া
- **সমীকরণের সমাধান:** সমীকরণ থেকে চলকের মান বের করার প্রক্রিয়া।
- **মূল:** চলকের যে মান পাওয়া যায়। যেমন, $x+1=5$ সমীকরণের মূল $4$।
- **সিদ্ধ হওয়া:** মূলটি চলকের জায়গায় বসালে বামপক্ষ ও ডানপক্ষ সমান হয়। তখন বলি, মূলটি দ্বারা সমীকরণটি *সিদ্ধ* হয়।
:::

প্রতিবার একটি একটি করে সংখ্যা বসিয়ে খোঁজা কষ্টকর। মূল $\dfrac94$ বা $-2$ হলে আন্দাজ করাও কঠিন। তাই একটি নিশ্চিত নিয়ম দরকার। নিয়মটির লক্ষ্য একটাই: **এক পক্ষে শুধু চলক, অন্য পক্ষে শুধু সংখ্যা।** সাধারণত চলকটিকে বামপক্ষে রাখা হয়।

::: tip চলক ডানপক্ষে থাকলে
$12=x+5$ আর $x+5=12$ একই কথা। সমান দুটি রাশির জায়গা বদলালে সমতা নষ্ট হয় না। তাই চাইলে শুরুতেই দুই পক্ষ অদলবদল করে চলককে বামে এনে নাও।
:::

### সমাধানের হাতিয়ার: চারটি স্বতঃসিদ্ধ

::: concept সমীকরণ যেন দাঁড়িপাল্লা
সমান চিহ্নটি দাঁড়িপাল্লার মাঝের কাঁটার মতো। দুই পাল্লা সমান আছে। এখন এক পাল্লায় যা করবে, অন্য পাল্লাতেও ঠিক তা-ই করলে পাল্লা সমানই থাকবে।

::: fig চিত্র: দুই পাল্লা থেকেই $1$ সরালে দাঁড়িপাল্লা সমান থাকে
<svg viewBox="0 0 560 170" width="540" class="anim">
<line x1="14.0" y1="92" x2="122.0" y2="92" class="thick"/>
<line x1="68" y1="92" x2="68" y2="108"/>
<rect x="43.5" y="61" width="30" height="30" rx="3" class="fillB sB"/>
<text x="58.5" y="81" class="lbl" text-anchor="middle">x</text>
<rect x="75.5" y="74" width="17" height="17" rx="3" class="fillA sA"/>
<text x="84" y="87.5" class="num small" text-anchor="middle">1</text>
<line x1="138.0" y1="92" x2="246.0" y2="92" class="thick"/>
<line x1="192" y1="92" x2="192" y2="108"/>
<rect x="155" y="74" width="17" height="17" rx="3" class="fillA sA"/>
<text x="163.5" y="87.5" class="num small" text-anchor="middle">1</text>
<rect x="174" y="74" width="17" height="17" rx="3" class="fillA sA"/>
<text x="182.5" y="87.5" class="num small" text-anchor="middle">1</text>
<rect x="193" y="74" width="17" height="17" rx="3" class="fillA sA"/>
<text x="201.5" y="87.5" class="num small" text-anchor="middle">1</text>
<rect x="212" y="74" width="17" height="17" rx="3" class="fillA sA"/>
<text x="220.5" y="87.5" class="num small" text-anchor="middle">1</text>
<rect x="183.5" y="55" width="17" height="17" rx="3" class="fillA sA"/>
<text x="192" y="68.5" class="num small" text-anchor="middle">1</text>
<line x1="68" y1="108" x2="192" y2="108" class="thick"/>
<polygon points="130,108 116,140 144,140" class="fillW"/>
<text x="130" y="164" class="num b" text-anchor="middle">x + 1 = 5</text>
<line x1="262" y1="80" x2="304" y2="80" class="hl arrow s1"/>
<text x="283" y="46" class="bn tB small s1" text-anchor="middle">দুই দিক</text>
<text x="283" y="63" class="bn tB small s1" text-anchor="middle">থেকেই −1</text>
<line x1="316.0" y1="92" x2="424.0" y2="92" class="thick s2"/>
<line x1="370" y1="92" x2="370" y2="108" class="s2"/>
<rect x="355" y="61" width="30" height="30" rx="3" class="fillB sB s2"/>
<text x="370" y="81" class="lbl s2" text-anchor="middle">x</text>
<line x1="440.0" y1="92" x2="548.0" y2="92" class="thick s2"/>
<line x1="494" y1="92" x2="494" y2="108" class="s2"/>
<rect x="457" y="74" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="465.5" y="87.5" class="num small s2" text-anchor="middle">1</text>
<rect x="476" y="74" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="484.5" y="87.5" class="num small s2" text-anchor="middle">1</text>
<rect x="495" y="74" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="503.5" y="87.5" class="num small s2" text-anchor="middle">1</text>
<rect x="514" y="74" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="522.5" y="87.5" class="num small s2" text-anchor="middle">1</text>
<line x1="370" y1="108" x2="494" y2="108" class="thick s2"/>
<polygon points="432,108 418,140 446,140" class="fillW s2"/>
<text x="432" y="164" class="num b tC s3" text-anchor="middle">x = 4</text>
</svg>
:::
:::

যে কথা এতই স্পষ্ট যে প্রমাণ ছাড়াই মেনে নেওয়া যায়, তাকে **স্বতঃসিদ্ধ** বলে। সমীকরণ সমাধানে এমন চারটি স্বতঃসিদ্ধ লাগে।

::: formula চারটি স্বতঃসিদ্ধ
$a=b$ হলে,

| নং | উভয়পক্ষে যা করি | যা পাই |
|---|---|---|
| (১) | একই রাশি $c$ **যোগ** | $a+c=b+c$ |
| (২) | একই রাশি $c$ **বিয়োগ** | $a-c=b-c$ |
| (৩) | একই রাশি $c$ দ্বারা **গুণ** | $ac=bc$ বা $ca=cb$ |
| (৪) | **অশূন্য** একই রাশি $c$ দ্বারা **ভাগ** | $\dfrac ac=\dfrac bc$, যেখানে $c\neq 0$ |

এখানে $a,\ b,\ c$ ধনাত্মক বা ঋণাত্মক যেকোনো পূর্ণসংখ্যা বা ভগ্নাংশ হতে পারে।
:::

ছোট সংখ্যা দিয়ে মিলিয়ে দেখি। ধরো $a=12$, $b=12$ এবং $c=3$।

::: cards $12=12$ থেকে শুরু, $c=3$
- **(১) যোগ**
  $12+3=12+3$, দুই পক্ষই $15$
- **(২) বিয়োগ**
  $12-3=12-3$, দুই পক্ষই $9$
- **(৩) গুণ**
  $12\times3=12\times3$, দুই পক্ষই $36$
- **(৪) ভাগ**
  $\dfrac{12}3=\dfrac{12}3$, দুই পক্ষই $4$
:::

::: warn $0$ দিয়ে ভাগ করা যায় না
(৪) নম্বর নিয়মে $c\neq0$ শর্তটি কেন? $6\div0$ মানে এমন একটি সংখ্যা, যাকে $0$ দিয়ে গুণ করলে $6$ হয়। কিন্তু যেকোনো সংখ্যাকে $0$ দিয়ে গুণ করলে $0$-ই হয়। তাই এমন সংখ্যা নেই, $0$ দিয়ে ভাগেরও কোনো অর্থ নেই।
:::

::: warn শুধু এক পক্ষে কাজ করা যাবে না
$x+1=5$ থেকে শুধু বামপক্ষের $1$ সরিয়ে $x=5$ লিখলে ভুল হবে। মিলিয়ে দেখো: $5+1=6$, যা $5$-এর সমান নয়।

::: fig চিত্র: শুধু এক পাল্লা থেকে সরালে পাল্লা হেলে যায়
<svg viewBox="0 36 560 152" width="500" class="anim">
<line x1="14.0" y1="102" x2="122.0" y2="102" class="thick"/>
<line x1="68" y1="102" x2="68" y2="118"/>
<rect x="43.5" y="71" width="30" height="30" rx="3" class="fillB sB"/>
<text x="58.5" y="91" class="lbl" text-anchor="middle">x</text>
<rect x="75.5" y="84" width="17" height="17" rx="3" class="fillA sA"/>
<text x="84" y="97.5" class="num small" text-anchor="middle">1</text>
<line x1="138.0" y1="102" x2="246.0" y2="102" class="thick"/>
<line x1="192" y1="102" x2="192" y2="118"/>
<rect x="155" y="84" width="17" height="17" rx="3" class="fillA sA"/>
<text x="163.5" y="97.5" class="num small" text-anchor="middle">1</text>
<rect x="174" y="84" width="17" height="17" rx="3" class="fillA sA"/>
<text x="182.5" y="97.5" class="num small" text-anchor="middle">1</text>
<rect x="193" y="84" width="17" height="17" rx="3" class="fillA sA"/>
<text x="201.5" y="97.5" class="num small" text-anchor="middle">1</text>
<rect x="212" y="84" width="17" height="17" rx="3" class="fillA sA"/>
<text x="220.5" y="97.5" class="num small" text-anchor="middle">1</text>
<rect x="183.5" y="65" width="17" height="17" rx="3" class="fillA sA"/>
<text x="192" y="78.5" class="num small" text-anchor="middle">1</text>
<line x1="68" y1="118" x2="192" y2="118" class="thick"/>
<polygon points="130,118 116,150 144,150" class="fillW"/>
<text x="130" y="180" class="bn" text-anchor="middle">x + 1 = 5 (সমান)</text>
<line x1="262" y1="90" x2="304" y2="90" class="hl arrow s1"/>
<text x="283" y="56" class="bn tB small s1" text-anchor="middle">শুধু বাম</text>
<text x="283" y="73" class="bn tB small s1" text-anchor="middle">থেকে −1</text>
<g transform="rotate(7 432 118)">
<line x1="316.0" y1="102" x2="424.0" y2="102" class="thick s2"/>
<line x1="370" y1="102" x2="370" y2="118" class="s2"/>
<rect x="355" y="71" width="30" height="30" rx="3" class="fillB sB s2"/>
<text x="370" y="91" class="lbl s2" text-anchor="middle">x</text>
<line x1="440.0" y1="102" x2="548.0" y2="102" class="thick s2"/>
<line x1="494" y1="102" x2="494" y2="118" class="s2"/>
<rect x="457" y="84" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="465.5" y="97.5" class="num small s2" text-anchor="middle">1</text>
<rect x="476" y="84" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="484.5" y="97.5" class="num small s2" text-anchor="middle">1</text>
<rect x="495" y="84" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="503.5" y="97.5" class="num small s2" text-anchor="middle">1</text>
<rect x="514" y="84" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="522.5" y="97.5" class="num small s2" text-anchor="middle">1</text>
<rect x="485.5" y="65" width="17" height="17" rx="3" class="fillA sA s2"/>
<text x="494" y="78.5" class="num small s2" text-anchor="middle">1</text>
<line x1="370" y1="118" x2="494" y2="118" class="thick s2"/>
</g>
<polygon points="432,118 418,150 446,150" class="fillW s2"/>
<text x="432" y="180" class="bn tB s3" text-anchor="middle">আর সমান নেই, ডান দিক ভারী</text>
</svg>
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯৭)
চারটি স্বতঃসিদ্ধের প্রত্যেকটির একটি করে উদাহরণ লিখে সরল করো।

::: sol
এর অনেক রকম উত্তর হতে পারে। একটি নমুনা:

**(১) যোগের স্বতঃসিদ্ধ:** $x-4=6$ এর উভয়পক্ষে $4$ যোগ করি।
$$x-4+4=6+4 \quad\text{বা, }\ x=10$$

**(২) বিয়োগের স্বতঃসিদ্ধ:** $y+6=2$ এর উভয়পক্ষ থেকে $6$ বিয়োগ করি।
$$y+6-6=2-6 \quad\text{বা, }\ y=-4$$

**(৩) গুণের স্বতঃসিদ্ধ:** $\dfrac z5=3$ এর উভয়পক্ষকে $5$ দ্বারা গুণ করি।
$$\dfrac z5\times5=3\times5 \quad\text{বা, }\ z=15$$

**(৪) ভাগের স্বতঃসিদ্ধ:** $4x=20$ এর উভয়পক্ষকে $4$ দ্বারা ভাগ করি $(4\neq0)$।
$$\dfrac{4x}4=\dfrac{20}4 \quad\text{বা, }\ x=5$$
:::
:::

### কোন হাতিয়ার কখন লাগবে

চলকের সাথে যে কাজটি করা আছে, তার **উল্টো কাজটি** উভয়পক্ষে করলে বাড়তি সংখ্যাটি সরে যায়।

::: compare উল্টো কাজ দিয়ে সংখ্যা সরানো
| চলকের সাথে যা আছে | উভয়পক্ষে যা করব | উদাহরণ |
|---|---|---|
| যোগ, যেমন $x+1$ | বিয়োগ | $x+1-1=x$ |
| বিয়োগ, যেমন $x-3$ | যোগ | $x-3+3=x$ |
| গুণ, যেমন $2x$ | ভাগ | $\dfrac{2x}2=x$ |
| ভাগ, যেমন $\dfrac x3$ | গুণ | $\dfrac x3\times3=x$ |
:::
