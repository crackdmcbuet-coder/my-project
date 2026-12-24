::: goals
- সমীকরণের চারটি বিধি — পক্ষান্তরবিধি, বর্জনবিধি, আড়গুণনবিধি ও প্রতিসাম্যবিধি — উদাহরণ দিয়ে বুঝিয়ে বলতে পারবে।
- বিধিগুলো কাজে লাগিয়ে এক চলকের সরল সমীকরণ সমাধান করতে পারবে।
- বাস্তব সমস্যা পড়ে নিজেই সমীকরণ গঠন করে সমাধান করতে পারবে।
- লেখচিত্র কী, তা বলতে পারবে।
- অক্ষ এঁকে, সুবিধাজনক একক নিয়ে ছক কাগজে বিন্দু পাতন করতে পারবে।
- লেখচিত্র এঁকে সমীকরণের সমাধান বের করতে পারবে।
:::

## ৭.১ পূর্ব পাঠের পুনরালোচনা

ধরো, তোমার কাছে কিছু চকলেট আছে। বন্ধু আরও $3$টি দিল, এখন মোট $7$টি। শুরুতে কয়টি ছিল? অজানা সংখ্যাটিকে $x$ ধরলে কথাটি হয়ে যায় $x+3=7$। এটাই একটি সমীকরণ। এই অধ্যায়ে এমন সমীকরণ সমাধান করবে, গল্প থেকে সমীকরণ বানাবে, আর শেষে ছবি এঁকে উত্তর বের করবে। তার আগে ষষ্ঠ শ্রেণির দরকারি কথাগুলো ঝালিয়ে নাও।

::: tree এক ছবিতে পুরো অধ্যায়
- **সরল সমীকরণ**
  - **ঝালাই** — ৭.১
    - **মূল ও স্বতঃসিদ্ধ** — দুই পক্ষ সমান রাখার নিয়ম
  - **সমাধান** — ৭.২
    - **চারটি বিধি** — পক্ষান্তর, বর্জন, আড়গুণন, প্রতিসাম্য
  - **গঠন** — ৭.৩
    - **গল্প থেকে সমীকরণ** — অজানাকে $x$ ধরা
  - **লেখচিত্র** — ৭.৪ থেকে ৭.৬
    - **বিন্দু পাতন** — অক্ষ, একক, $(x,y)$
    - **ছবিতে সমাধান** — রেখা দেখে মূল
:::

### যোগ ও গুণের বিনিময়বিধি

::: concept জায়গা বদলালে ফল বদলায় না
ডান পকেটে $2$ টাকা আর বাম পকেটে $5$ টাকা থাকলে মোট $7$ টাকা। পকেট অদলবদল করলেও মোট $7$ টাকাই। গুণেও তাই: $3$ সারিতে $4$টি করে চেয়ার আর $4$ সারিতে $3$টি করে চেয়ার, দুইবারই $12$টি।
:::

::: formula যোগ ও গুণের বিনিময়বিধি
$a,\ b$ এর যেকোনো মানের জন্য
$$a+b=b+a \qquad\qquad ab=ba$$
:::

::: fig চিত্র: একই $12$টি গোল্লা, শুধু ঘুরিয়ে দেখা, তাই $3\times4=4\times3$
<svg viewBox="0 0 420 160" width="380" class="anim">
<circle cx="50" cy="40" r="8" class="fillA sA s1"/>
<circle cx="78" cy="40" r="8" class="fillA sA s1"/>
<circle cx="106" cy="40" r="8" class="fillA sA s1"/>
<circle cx="134" cy="40" r="8" class="fillA sA s1"/>
<circle cx="50" cy="68" r="8" class="fillA sA s1"/>
<circle cx="78" cy="68" r="8" class="fillA sA s1"/>
<circle cx="106" cy="68" r="8" class="fillA sA s1"/>
<circle cx="134" cy="68" r="8" class="fillA sA s1"/>
<circle cx="50" cy="96" r="8" class="fillA sA s1"/>
<circle cx="78" cy="96" r="8" class="fillA sA s1"/>
<circle cx="106" cy="96" r="8" class="fillA sA s1"/>
<circle cx="134" cy="96" r="8" class="fillA sA s1"/>
<circle cx="302" cy="26" r="8" class="fillB sB s3"/>
<circle cx="330" cy="26" r="8" class="fillB sB s3"/>
<circle cx="358" cy="26" r="8" class="fillB sB s3"/>
<circle cx="302" cy="54" r="8" class="fillB sB s3"/>
<circle cx="330" cy="54" r="8" class="fillB sB s3"/>
<circle cx="358" cy="54" r="8" class="fillB sB s3"/>
<circle cx="302" cy="82" r="8" class="fillB sB s3"/>
<circle cx="330" cy="82" r="8" class="fillB sB s3"/>
<circle cx="358" cy="82" r="8" class="fillB sB s3"/>
<circle cx="302" cy="110" r="8" class="fillB sB s3"/>
<circle cx="330" cy="110" r="8" class="fillB sB s3"/>
<circle cx="358" cy="110" r="8" class="fillB sB s3"/>
<text x="92" y="142" class="num tA b s1" text-anchor="middle">3 × 4 = 12</text>
<text x="330" y="142" class="num tB b s3" text-anchor="middle">4 × 3 = 12</text>
<line x1="178" y1="68" x2="262" y2="68" class="arrow s2"/>
<text x="220" y="56" class="bn small s2" text-anchor="middle">ঘুরিয়ে দেখো</text>
</svg>
:::

::: warn বিয়োগ ও ভাগে এই বিধি চলে না
$7-3=4$, কিন্তু $3-7=-4$। আবার $6\div2=3$, কিন্তু $2\div6=\dfrac13$। তাই বিয়োগ ও ভাগে সংখ্যার জায়গা অদলবদল করবে না।
:::

### গুণের বণ্টনবিধি

::: concept বাইরের গুণ সবাই সমান পায়
$3$ জন বন্ধুর প্রত্যেককে $4$টি পেনসিল ও $2$টি কলম দেবে। প্রতি জনে $4+2=6$টি, তাই মোট $3\times6=18$টি। আলাদা করে গুনলে পেনসিল $3\times4=12$টি, কলম $3\times2=6$টি, মোট $18$টি। দুই হিসাবই এক।
:::

::: formula গুণের বণ্টনবিধি
$a,\ b,\ c$ এর যেকোনো মানের জন্য
$$a(b+c)=ab+ac \qquad\qquad (b+c)a=ba+ca$$
:::

::: fig চিত্র: $3(4+2)=3\times4+3\times2=18$; পুরো আয়ত আর দুই টুকরোর যোগফল সমান
<svg viewBox="0 0 460 180" width="410" class="anim">
<rect x="60" y="40" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="94" y="40" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="128" y="40" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="162" y="40" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="196" y="40" width="34" height="34" rx="0" class="fillB sB s2"/>
<rect x="230" y="40" width="34" height="34" rx="0" class="fillB sB s2"/>
<rect x="60" y="74" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="94" y="74" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="128" y="74" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="162" y="74" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="196" y="74" width="34" height="34" rx="0" class="fillB sB s2"/>
<rect x="230" y="74" width="34" height="34" rx="0" class="fillB sB s2"/>
<rect x="60" y="108" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="94" y="108" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="128" y="108" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="162" y="108" width="34" height="34" rx="0" class="fillA sA s1"/>
<rect x="196" y="108" width="34" height="34" rx="0" class="fillB sB s2"/>
<rect x="230" y="108" width="34" height="34" rx="0" class="fillB sB s2"/>
<text x="128" y="30" class="num tA b s1" text-anchor="middle">4</text>
<text x="230" y="30" class="num tB b s2" text-anchor="middle">2</text>
<text x="44" y="96" class="num b s1" text-anchor="middle">3</text>
<text x="128" y="164" class="num tA b s1" text-anchor="middle">3 × 4 = 12</text>
<text x="230" y="164" class="num tB b s2" text-anchor="middle">3 × 2 = 6</text>
<rect x="296" y="64" width="150" height="52" rx="5" class="fillC sC s3"/>
<text x="371" y="86" class="bn s3" text-anchor="middle">মোট ঘর</text>
<text x="371" y="107" class="num tC b s3" text-anchor="middle">12 + 6 = 18</text>
</svg>
:::

::: example উদাহরণ: বণ্টনবিধির ব্যবহার (বাড়তি)
বন্ধনী তুলে লেখো: (ক) $3(x+2)$  (খ) $(x+5)4$  (গ) বণ্টনবিধি দিয়ে $7\times102$ এর মান বের করো।

::: sol
**(ক)** $3(x+2)=3\times x+3\times2=3x+6$

**(খ)** $(x+5)4=x\times4+5\times4=4x+20$  (বিনিময়বিধি থেকে $x\times4=4x$)

**(গ)** $7\times102=7(100+2)=7\times100+7\times2=700+14=714$

**উত্তর:** (ক) $3x+6$  (খ) $4x+20$  (গ) $714$
:::
:::

::: warn বন্ধনীর ভেতরের সব পদে গুণ করো
$3(x+2)$ মানে $3x+2$ নয়। $x=1$ বসিয়ে দেখো: $3(1+2)=9$, কিন্তু $3\times1+2=5$। সঠিক রূপ $3x+6$, যেখানে $3\times1+6=9$।
:::

### সমীকরণ চেনা

::: concept সমীকরণ হলো সমান দাঁড়িপাল্লা
দাঁড়িপাল্লার দুই পাশের ওজন সমান হলে পাল্লা সোজা থাকে। সমীকরণের সমান চিহ্নটিও বলে, বাম পাশে যা আছে আর ডান পাশে যা আছে, তাদের মান সমান। তফাত হলো, এখানে অন্তত একটি সংখ্যা অজানা। সেই অজানা সংখ্যার জায়গায় বসে $x$, $y$ বা $z$ এর মতো অক্ষর, যার নাম **চলক** বা অজ্ঞাত রাশি।
:::

::: fig চিত্র: $x+3=7$ সমীকরণের কোন অংশের কী নাম
<svg viewBox="0 0 500 150" width="440" class="anim">
<rect x="44" y="46" width="52" height="52" rx="8" class="fillA sA s1"/>
<text x="70" y="79" class="lbl big b tA s1" text-anchor="middle">x</text>
<line x1="70" y1="100" x2="70" y2="120" class="thin s1"/>
<text x="70" y="138" class="bn small s1" text-anchor="middle">চলক</text>
<rect x="134" y="46" width="52" height="52" rx="8" class="fillB sB s2"/>
<text x="160" y="79" class="num big b tB s2" text-anchor="middle">+</text>
<line x1="160" y1="100" x2="160" y2="120" class="thin s2"/>
<text x="160" y="138" class="bn small s2" text-anchor="middle">প্রক্রিয়া চিহ্ন</text>
<rect x="224" y="46" width="52" height="52" rx="8" class="fillW s3"/>
<text x="250" y="79" class="num big b s3" text-anchor="middle">3</text>
<line x1="250" y1="100" x2="250" y2="120" class="thin s3"/>
<text x="250" y="138" class="bn small s3" text-anchor="middle">সংখ্যা</text>
<rect x="314" y="46" width="52" height="52" rx="8" class="fillC sC s4"/>
<text x="340" y="79" class="num big b tC s4" text-anchor="middle">=</text>
<line x1="340" y1="100" x2="340" y2="120" class="thin s4"/>
<text x="340" y="138" class="bn small s4" text-anchor="middle">সমান চিহ্ন</text>
<rect x="404" y="46" width="52" height="52" rx="8" class="fillW s3"/>
<text x="430" y="79" class="num big b s3" text-anchor="middle">7</text>
<line x1="430" y1="100" x2="430" y2="120" class="thin s3"/>
<text x="430" y="138" class="bn small s3" text-anchor="middle">সংখ্যা</text>
<path d="M44 34 V24 H276 V34" class="thin s5"/>
<text x="160" y="16" class="bn s5" text-anchor="middle">বামপক্ষ</text>
<path d="M404 34 V24 H456 V34" class="thin s5"/>
<text x="430" y="16" class="bn s5" text-anchor="middle">ডানপক্ষ</text>
</svg>
:::

::: formula সমীকরণ, ঘাত ও সরল সমীকরণ
- **সমীকরণ:** চলক, প্রক্রিয়া চিহ্ন ও সমান চিহ্ন আছে এমন গাণিতিক বাক্য।
- **প্রক্রিয়া চিহ্ন:** $+,\ -,\ \times,\ \div$; এগুলো বলে কোন হিসাব করতে হবে।
- **ঘাত:** চলকের মাথায় যে সূচক থাকে। $x$ মানে $x^1$, তাই এর ঘাত $1$; $x^2$ এর ঘাত $2$। সমীকরণে চলকের সবচেয়ে বড় ঘাতটিই সমীকরণের ঘাত।
- **সরল সমীকরণ:** যে সমীকরণের ঘাত $1$ (এক ঘাতবিশিষ্ট সমীকরণ)। এতে চলক একটি বা একাধিক হতে পারে।
:::

::: compare রাশি না সমীকরণ, সরল না সরল নয়
| উদাহরণ | সমান চিহ্ন ও চলক | সিদ্ধান্ত |
|---|---|---|
| $x+3$ | সমান চিহ্ন নেই | শুধু রাশি, সমীকরণ নয় |
| $4+3=7$ | চলক নেই | সমীকরণ নয় |
| $x+3=7$ | দুটোই আছে, ঘাত $1$ | সরল সমীকরণ |
| $x^2+3=7$ | দুটোই আছে, ঘাত $2$ | সমীকরণ, কিন্তু সরল নয় |
:::

পাঠ্যবইয়ের ছয়টি সরল সমীকরণে চলক ও প্রক্রিয়া চিহ্ন খুঁজে দেখো:

| সমীকরণ | চলক | চলকের সংখ্যা | লেখা প্রক্রিয়া চিহ্ন | ঘাত |
|---|---|---|---|---|
| $x+3=7$ | $x$ | এক | $+$ | $1$ |
| $2y-1=y+3$ | $y$ | এক | $-,\ +$ | $1$ |
| $3z-5=0$ | $z$ | এক | $-$ | $1$ |
| $4x+3=x-1$ | $x$ | এক | $+,\ -$ | $1$ |
| $x+4y-1=0$ | $x,\ y$ | দুই | $+,\ -$ | $1$ |
| $2x-y+1=x+y$ | $x,\ y$ | দুই | $-,\ +$ | $1$ |

::: tip কয়টি চলক, কীভাবে গুনবে
একই অক্ষর কয়বার এল তা নয়, **কয়টি আলাদা অক্ষর** আছে তা গোনো। $4x+3=x-1$ এ $x$ দুইবার আছে, তবু চলক একটিই। এই অধ্যায়ে শুধু এক চলকের সরল সমীকরণ সমাধান করবে।
:::
