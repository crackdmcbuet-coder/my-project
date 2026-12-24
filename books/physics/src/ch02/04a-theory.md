## ২.৪ পড়ন্ত বস্তুর সূত্র

আগের অংশে সমত্বরণের তিনটি সমীকরণ পেয়েছ। সমত্বরণের সবচেয়ে চেনা উদাহরণ হলো উপর থেকে ছেড়ে দেওয়া বস্তুর পতন: পৃথিবীর আকর্ষণে তার বেগ প্রতি সেকেন্ডে প্রায় একই পরিমাণে বাড়ে। পাঠ্যবইয়ের ২.৮ অনুচ্ছেদে এই পতনের সূত্রগুলোই আছে।

### মুক্তভাবে পড়া ও $g$

::: concept প্রতি সেকেন্ডে সমান হারে বেগ জমা
একটি মাটির ব্যাংকে প্রতিদিন ঠিক $10$ টাকা করে ফেললে $3$ দিনে জমে $30$ টাকা। পড়ন্ত বলও তেমনি প্রতি সেকেন্ডে $9.8\,\mathrm{m/s}$ করে বেগ “জমায়”: $1$ সেকেন্ড পরে $9.8$, $2$ সেকেন্ড পরে $19.6$, $3$ সেকেন্ড পরে $29.4\,\mathrm{m/s}$। বেগ বাড়তে থাকে বলে পরের প্রতিটি সেকেন্ডে বলটি আগের চেয়ে বেশি পথ নামে।
:::

::: formula মাধ্যাকর্ষণজনিত ত্বরণ $g$ (acceleration due to gravity)
পৃথিবীর আকর্ষণে মুক্তভাবে পড়ন্ত বস্তুর যে ত্বরণ হয়, তাকে মাধ্যাকর্ষণজনিত ত্বরণ বলে। এর প্রতীক $g$, দিক খাড়া নিচের দিকে, আর পৃথিবীর কাছাকাছি এর মান
$$g = 9.8\,\mathrm{m/s^2}$$
:::

::: fig চিত্র: স্থির অবস্থান থেকে ছেড়ে দেওয়া বলের অবস্থান ও বেগ, প্রতি সেকেন্ডে (দূরত্বগুলো স্কেলমতো আঁকা; বাতাসের বাধা ধরা হয়নি)
<svg viewBox="0 0 520 422" width="500" class="anim">
<rect x="20" y="43" width="118" height="12" rx="2" class="fillN sN"/>
<rect x="20" y="55" width="60" height="355.16" rx="0" class="fillGray"/>
<rect x="38" y="82" width="24" height="26" rx="2" class="fillA sA"/>
<rect x="38" y="137" width="24" height="26" rx="2" class="fillA sA"/>
<rect x="38" y="192" width="24" height="26" rx="2" class="fillA sA"/>
<rect x="38" y="247" width="24" height="26" rx="2" class="fillA sA"/>
<rect x="38" y="302" width="24" height="26" rx="2" class="fillA sA"/>
<rect x="38" y="357" width="24" height="26" rx="2" class="fillA sA"/>
<line x1="10" y1="410.16" x2="510" y2="410.16" class="thick sG"/>
<line x1="230" y1="52" x2="230" y2="387.16" class="dash thin"/>
<text x="230" y="16" class="bn b" text-anchor="middle">অবস্থান</text>
<text x="170" y="16" class="bn b" text-anchor="middle">সময়</text>
<text x="345" y="16" class="bn b tR" text-anchor="middle">বেগ</text>
<text x="455" y="16" class="bn b tA" text-anchor="middle">মোট দূরত্ব</text>
<circle cx="230" cy="52" r="10" class="fillGold sB s1"/>
<text x="192" y="57" class="num s1" text-anchor="end">t = 0 s</text>
<text x="345" y="57" class="num tR s1" text-anchor="middle">v = 0</text>
<text x="455" y="57" class="num tA s1" text-anchor="middle">h = 0</text>
<circle cx="230" cy="89.24" r="10" class="fillGold sB s3"/>
<text x="192" y="94.24" class="num s3" text-anchor="end">t = 1 s</text>
<text x="345" y="94.24" class="num tR s3" text-anchor="middle">v = 9.8 m/s</text>
<text x="455" y="94.24" class="num tA s3" text-anchor="middle">h = 4.9 m</text>
<circle cx="230" cy="200.96" r="10" class="fillGold sB s5"/>
<text x="192" y="205.96" class="num s5" text-anchor="end">t = 2 s</text>
<text x="345" y="205.96" class="num tR s5" text-anchor="middle">v = 19.6 m/s</text>
<text x="455" y="205.96" class="num tA s5" text-anchor="middle">h = 19.6 m</text>
<line x1="252" y1="101.24" x2="252" y2="188.96" class="arrow2 aux s4"/>
<text x="264" y="150.1" class="num s4" text-anchor="start">14.7 m</text>
<circle cx="230" cy="387.16" r="10" class="fillGold sB s7"/>
<text x="192" y="392.16" class="num s7" text-anchor="end">t = 3 s</text>
<text x="345" y="392.16" class="num tR s7" text-anchor="middle">v = 29.4 m/s</text>
<text x="455" y="392.16" class="num tA s7" text-anchor="middle">h = 44.1 m</text>
<line x1="252" y1="212.96" x2="252" y2="375.16" class="arrow2 aux s6"/>
<text x="264" y="299.06" class="num s6" text-anchor="start">24.5 m</text>
<text x="264" y="75.62" class="num s2" text-anchor="start">4.9 m</text>
<line x1="252" y1="60" x2="252" y2="83.24" class="arrow2 aux s2"/>
<circle cx="230" cy="52" r="6" class="fillRed nostroke"><animate attributeName="cy" values="52.0;52.4;53.5;55.4;58.0;61.3;65.4;70.2;75.8;82.2;89.2;97.1;105.6;114.9;125.0;135.8;147.3;159.6;172.7;186.4;201.0;216.2;232.2;249.0;266.5;284.8;303.7;323.5;344.0;365.2;387.2" dur="3s" repeatCount="indefinite"/></circle>
</svg>
:::

ছবিতে পরপর তিন সেকেন্ডে বল নেমেছে $4.9$, $14.7$ ও $24.5\,\mathrm{m}$। ফাঁকগুলো ক্রমেই বড় হচ্ছে, এটাই ত্বরণের চিহ্ন।

### গ্যালিলিওর তিনটি সূত্র

::: formula পড়ন্ত বস্তুর সূত্র (Laws of Falling Bodies)
**প্রথম সূত্র:** স্থির অবস্থান ও একই উচ্চতা থেকে বিনা বাধায় পড়ন্ত সব বস্তু সমান সময়ে সমান পথ অতিক্রম করে।

**দ্বিতীয় সূত্র:** স্থির অবস্থান থেকে বিনা বাধায় পড়ন্ত বস্তুর নির্দিষ্ট সময়ে $(t)$ প্রাপ্ত বেগ $(v)$ ঐ সময়ের সমানুপাতিক।
$$v \propto t$$

**তৃতীয় সূত্র:** স্থির অবস্থান থেকে বিনা বাধায় পড়ন্ত বস্তু নির্দিষ্ট সময়ে যে দূরত্ব $(h)$ অতিক্রম করে, তা ঐ সময়ের $(t)$ বর্গের সমানুপাতিক।
$$h \propto t^2$$
:::

::: tip মনে রাখার উপায়
**“সমান, সময়, বর্গ”**: প্রথম সূত্রে সব বস্তু *সমান*, দ্বিতীয় সূত্রে বেগ চলে *সময়ের* সাথে, তৃতীয় সূত্রে দূরত্ব চলে সময়ের *বর্গের* সাথে। সময় $2$ গুণ হলে বেগ $2$ গুণ, দূরত্ব $4$ গুণ।
:::

::: fig চিত্র: সময় $1:2:3$ হলে বেগ $1:2:3$, কিন্তু দূরত্ব $1:4:9$
<svg viewBox="0 0 540 240" width="500" class="anim">
<line x1="20" y1="185" x2="170" y2="185" class="axis"/>
<text x="95" y="232" class="bn b tD" text-anchor="middle">সময় t</text>
<rect x="32" y="168" width="34" height="17" rx="2" class="fillD sD s1"/>
<text x="49" y="162" class="num s1" text-anchor="middle">1</text>
<text x="49" y="204" class="num small s1" text-anchor="middle">1 s</text>
<rect x="77" y="151" width="34" height="34" rx="2" class="fillD sD s2"/>
<text x="94" y="145" class="num s2" text-anchor="middle">2</text>
<text x="94" y="204" class="num small s2" text-anchor="middle">2 s</text>
<rect x="122" y="134" width="34" height="51" rx="2" class="fillD sD s3"/>
<text x="139" y="128" class="num s3" text-anchor="middle">3</text>
<text x="139" y="204" class="num small s3" text-anchor="middle">3 s</text>
<line x1="200" y1="185" x2="350" y2="185" class="axis"/>
<text x="275" y="232" class="bn b tB" text-anchor="middle">বেগ v</text>
<rect x="212" y="168" width="34" height="17" rx="2" class="fillB sB s1"/>
<text x="229" y="162" class="num s1" text-anchor="middle">1</text>
<text x="229" y="204" class="num small s1" text-anchor="middle">1 s</text>
<rect x="257" y="151" width="34" height="34" rx="2" class="fillB sB s2"/>
<text x="274" y="145" class="num s2" text-anchor="middle">2</text>
<text x="274" y="204" class="num small s2" text-anchor="middle">2 s</text>
<rect x="302" y="134" width="34" height="51" rx="2" class="fillB sB s3"/>
<text x="319" y="128" class="num s3" text-anchor="middle">3</text>
<text x="319" y="204" class="num small s3" text-anchor="middle">3 s</text>
<line x1="380" y1="185" x2="530" y2="185" class="axis"/>
<text x="455" y="232" class="bn b tA" text-anchor="middle">দূরত্ব h</text>
<rect x="392" y="168" width="34" height="17" rx="2" class="fillA sA s1"/>
<text x="409" y="162" class="num s1" text-anchor="middle">1</text>
<text x="409" y="204" class="num small s1" text-anchor="middle">1 s</text>
<rect x="437" y="117" width="34" height="68" rx="2" class="fillA sA s2"/>
<text x="454" y="111" class="num s2" text-anchor="middle">4</text>
<text x="454" y="204" class="num small s2" text-anchor="middle">2 s</text>
<rect x="482" y="32" width="34" height="153" rx="2" class="fillA sA s3"/>
<text x="499" y="26" class="num s3" text-anchor="middle">9</text>
<text x="499" y="204" class="num small s3" text-anchor="middle">3 s</text>
</svg>
:::

::: cards সূত্রগুলো খাটার শর্ত
- **স্থির অবস্থান থেকে**
  বস্তুকে ছেড়ে দিতে হবে, ছুড়ে দেওয়া চলবে না। অর্থাৎ $u=0$।
- **বিনা বাধায়**
  বাতাসের বাধা থাকবে না, বা এত কম হবে যে উপেক্ষা করা যায়।
- **একই উচ্চতা থেকে**
  প্রথম সূত্রে দুই বা তার বেশি বস্তুর তুলনা করা হয়, তাই শুরুর উচ্চতা এক হতে হবে।
:::

::: warn প্রথম সূত্রের ভুল অর্থ
“সমান সময়ে সমান পথ” মানে এই নয় যে একটি বস্তু প্রতি সেকেন্ডে সমান পথ নামে। একটি বস্তু পরপর সেকেন্ডে $4.9$, $14.7$, $24.5\,\mathrm{m}$ নামে, এগুলো সমান নয়। সূত্রটি **ভিন্ন ভিন্ন বস্তুর তুলনা**: একসঙ্গে ছাড়া হালকা ও ভারী বস্তু একই সময়ে একই পথ নামবে।
:::

### পড়ন্ত বস্তুর সমীকরণ

গতির সমীকরণে মাত্র দুটি প্রতীক বদলাও: দূরত্ব $s$-এর জায়গায় উচ্চতা $h$, ত্বরণ $a$-এর জায়গায় $g$।

::: compare গতির সমীকরণ থেকে পড়ন্ত বস্তুর সমীকরণ
| সমত্বরণের সমীকরণ | নিচে নামার সময় | স্থির থেকে পড়লে $(u=0)$ |
|---|---|---|
| $v=u+at$ | $v=u+gt$ | $v=gt$ |
| $s=ut+\dfrac12at^2$ | $h=ut+\dfrac12gt^2$ | $h=\dfrac12gt^2$ |
| $v^2=u^2+2as$ | $v^2=u^2+2gh$ | $v^2=2gh$ |
:::

::: formula পড়ন্ত বস্তুর তিনটি সমীকরণ
$$v = u + gt \qquad h = ut + \frac12 gt^2 \qquad v^2 = u^2 + 2gh$$

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---:|
| $u$ | আদি বেগ (শুরুর মুহূর্তের বেগ) | $\mathrm{m/s}$ |
| $v$ | শেষ বেগ ($t$ সময় পরের বেগ) | $\mathrm{m/s}$ |
| $g$ | মাধ্যাকর্ষণজনিত ত্বরণ, $9.8$ | $\mathrm{m/s^2}$ |
| $t$ | অতিক্রান্ত সময় | $\mathrm{s}$ |
| $h$ | $t$ সময়ে অতিক্রান্ত উচ্চতা | $\mathrm{m}$ |
:::

#### উপরে ছুড়লে কী বদলায়

$g$ সব সময় নিচের দিকে। বস্তু উপরে উঠতে থাকলে $g$ তার বেগের উল্টো দিকে কাজ করে, তাই বেগ কমায়। অর্থাৎ $g$ তখন **মন্দন**, সমীকরণে $g$-এর জায়গায় বসে $-g$।

::: formula খাড়া উপরে ছোড়া বস্তুর সমীকরণ
$$v = u - gt \qquad h = ut - \frac12 gt^2 \qquad v^2 = u^2 - 2gh$$
সর্বোচ্চ বিন্দুতে $v=0$, তাই সর্বোচ্চ উচ্চতা $h=\dfrac{u^2}{2g}$ এবং সেখানে উঠতে সময় $t=\dfrac{u}{g}$।
:::

::: fig চিত্র: তিন ধরনের শুরু। $g$ প্রতিবারই নিচের দিকে; চিহ্ন ঠিক হয় বেগ $u$-এর দিকের সাথে মিলিয়ে
<svg viewBox="0 0 545 266" width="520">
<rect x="10" y="8" width="165" height="250" rx="10" class="fillA sA"/>
<text x="92" y="32" class="bn b tA" text-anchor="middle">ছেড়ে দেওয়া</text>
<circle cx="67" cy="80" r="11" class="fillGold sB"/>
<line x1="67" y1="94" x2="67" y2="140" class="arrow dash sB"/>
<line x1="130" y1="85" x2="130" y2="150" class="arrow thick sG"/>
<text x="142" y="122" class="lbl" text-anchor="start">g</text>
<text x="92" y="212" class="bn" text-anchor="middle">u = 0</text>
<text x="92" y="238" class="bn b" text-anchor="middle">g ধনাত্মক</text>
<rect x="190" y="8" width="165" height="250" rx="10" class="fillB sB"/>
<text x="272" y="32" class="bn b tB" text-anchor="middle">নিচে ছোড়া</text>
<circle cx="247" cy="80" r="11" class="fillGold sB"/>
<line x1="247" y1="94" x2="247" y2="158" class="arrow thick sB"/>
<text x="235" y="132" class="lbl" text-anchor="end">u</text>
<line x1="310" y1="85" x2="310" y2="150" class="arrow thick sG"/>
<text x="322" y="122" class="lbl" text-anchor="start">g</text>
<text x="272" y="212" class="bn" text-anchor="middle">u নিচের দিকে</text>
<text x="272" y="238" class="bn b" text-anchor="middle">g ধনাত্মক</text>
<rect x="370" y="8" width="165" height="250" rx="10" class="fillD sD"/>
<text x="452" y="32" class="bn b tD" text-anchor="middle">উপরে ছোড়া</text>
<circle cx="427" cy="165" r="11" class="fillGold sB"/>
<line x1="427" y1="151" x2="427" y2="77" class="arrow thick sB"/>
<text x="415" y="117" class="lbl" text-anchor="end">u</text>
<line x1="490" y1="85" x2="490" y2="150" class="arrow thick sG"/>
<text x="502" y="122" class="lbl" text-anchor="start">g</text>
<text x="452" y="212" class="bn" text-anchor="middle">u উপরের দিকে</text>
<text x="452" y="238" class="bn b" text-anchor="middle">g ঋণাত্মক</text>
</svg>
:::

::: compare নিচে পড়া বনাম খাড়া উপরে ওঠা
| বৈশিষ্ট্য | স্থির থেকে নিচে পড়া | খাড়া উপরে ওঠা |
|---|---|---|
| আদি বেগ | $u=0$ | $u$ শূন্য নয়, উপরের দিকে |
| $g$-এর ভূমিকা | ত্বরণ | মন্দন |
| সমীকরণে $g$-এর চিহ্ন | ধনাত্মক | ঋণাত্মক |
| বেগের মান | সমান হারে বাড়ে | সমান হারে কমে |
| পরপর সেকেন্ডের পথ | বাড়তে থাকে | কমতে থাকে |
| বেগ কখন শূন্য | একেবারে শুরুতে | সর্বোচ্চ বিন্দুতে |
:::

::: warn চূড়ায় বেগ শূন্য, কিন্তু $g$ শূন্য নয়
সর্বোচ্চ বিন্দুতে বলের বেগ মুহূর্তের জন্য শূন্য হয়। ত্বরণ তখনও $9.8\,\mathrm{m/s^2}$, নিচের দিকে। তা না হলে বলটি আর ফিরে আসত না।
:::

### সমীকরণ থেকে তিনটি সূত্র

::: steps গ্যালিলিওর সূত্র আসলে গতির সমীকরণই
1. **শর্ত বসাও:** বস্তু স্থির অবস্থান থেকে পড়ে, তাই $u=0$। বাধা নেই, তাই ত্বরণ সব সময় $g$।
2. **দ্বিতীয় সূত্র:** $v=u+gt$ থেকে $v=gt$। $g$ ধ্রুব, তাই $v\propto t$।
3. **তৃতীয় সূত্র:** $h=ut+\dfrac12gt^2$ থেকে $h=\dfrac12gt^2$। $\dfrac12g$ ধ্রুব, তাই $h\propto t^2$।
4. **প্রথম সূত্র:** $v=gt$ বা $h=\dfrac12gt^2$, কোথাও ভর $m$ নেই। হালকা-ভারী সব বস্তুর জন্য $g$ একই, তাই সমান সময়ে অর্জিত বেগ ও অতিক্রান্ত দূরত্বও সমান।
:::

অঙ্কে সূত্র দুটি অনুপাত আকারে কাজে লাগে:
$$\frac{v_1}{v_2}=\frac{t_1}{t_2} \qquad\qquad \frac{h_1}{h_2}=\frac{t_1^2}{t_2^2}$$

| সময় $t$ (s) | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|
| বেগ $v=gt$ (m/s) | $0$ | $9.8$ | $19.6$ | $29.4$ |
| দূরত্ব $h=\frac12gt^2$ (m) | $0$ | $4.9$ | $19.6$ | $44.1$ |

::: fig চিত্র: স্থির থেকে পড়ন্ত বস্তুর $v$–$t$ ও $h$–$t$ লেখচিত্র (টেবিলের মান থেকে আঁকা)
<svg viewBox="0 0 560 342" width="560" class="anim">
<line x1="48" y1="270" x2="48" y2="60" class="grid"/>
<text x="48" y="288" class="num" text-anchor="middle">0</text>
<line x1="113" y1="270" x2="113" y2="60" class="grid"/>
<text x="113" y="288" class="num" text-anchor="middle">1</text>
<line x1="178" y1="270" x2="178" y2="60" class="grid"/>
<text x="178" y="288" class="num" text-anchor="middle">2</text>
<line x1="243" y1="270" x2="243" y2="60" class="grid"/>
<text x="243" y="288" class="num" text-anchor="middle">3</text>
<text x="41" y="275" class="num" text-anchor="end">0</text>
<line x1="48" y1="200" x2="243" y2="200" class="grid"/>
<text x="41" y="205" class="num" text-anchor="end">10</text>
<line x1="48" y1="130" x2="243" y2="130" class="grid"/>
<text x="41" y="135" class="num" text-anchor="end">20</text>
<line x1="48" y1="60" x2="243" y2="60" class="grid"/>
<text x="41" y="65" class="num" text-anchor="end">30</text>
<line x1="48" y1="270" x2="257" y2="270" class="axis arrow"/>
<line x1="48" y1="270" x2="48" y2="44" class="axis arrow"/>
<text x="145.5" y="308" class="bn" text-anchor="middle">সময় t (s)</text>
<text x="52" y="36" class="bn" text-anchor="middle">বেগ v (m/s)</text>
<circle cx="48" cy="270" r="4" class="fillRed s1"/>
<circle cx="113" cy="201.4" r="4" class="fillRed s2"/>
<circle cx="178" cy="132.8" r="4" class="fillRed s3"/>
<circle cx="243" cy="64.2" r="4" class="fillRed s4"/>
<path d="M48.0 270.0 L56.1 261.4 L64.2 252.8 L72.4 244.3 L80.5 235.7 L88.6 227.1 L96.8 218.6 L104.9 210.0 L113.0 201.4 L121.1 192.8 L129.2 184.2 L137.4 175.7 L145.5 167.1 L153.6 158.5 L161.8 149.9 L169.9 141.4 L178.0 132.8 L186.1 124.2 L194.2 115.7 L202.4 107.1 L210.5 98.5 L218.6 89.9 L226.8 81.3 L234.9 72.8 L243.0 64.2" pathLength="1" class="draw thick sB s5"/>
<line x1="325" y1="270" x2="325" y2="60" class="grid"/>
<text x="325" y="288" class="num" text-anchor="middle">0</text>
<line x1="390" y1="270" x2="390" y2="60" class="grid"/>
<text x="390" y="288" class="num" text-anchor="middle">1</text>
<line x1="455" y1="270" x2="455" y2="60" class="grid"/>
<text x="455" y="288" class="num" text-anchor="middle">2</text>
<line x1="520" y1="270" x2="520" y2="60" class="grid"/>
<text x="520" y="288" class="num" text-anchor="middle">3</text>
<text x="318" y="275" class="num" text-anchor="end">0</text>
<line x1="325" y1="228" x2="520" y2="228" class="grid"/>
<text x="318" y="233" class="num" text-anchor="end">10</text>
<line x1="325" y1="186" x2="520" y2="186" class="grid"/>
<text x="318" y="191" class="num" text-anchor="end">20</text>
<line x1="325" y1="144" x2="520" y2="144" class="grid"/>
<text x="318" y="149" class="num" text-anchor="end">30</text>
<line x1="325" y1="102" x2="520" y2="102" class="grid"/>
<text x="318" y="107" class="num" text-anchor="end">40</text>
<line x1="325" y1="60" x2="520" y2="60" class="grid"/>
<text x="318" y="65" class="num" text-anchor="end">50</text>
<line x1="325" y1="270" x2="534" y2="270" class="axis arrow"/>
<line x1="325" y1="270" x2="325" y2="44" class="axis arrow"/>
<text x="422.5" y="308" class="bn" text-anchor="middle">সময় t (s)</text>
<text x="329" y="36" class="bn" text-anchor="middle">দূরত্ব h (m)</text>
<circle cx="325" cy="270" r="4" class="fillRed s6"/>
<circle cx="390" cy="249.42" r="4" class="fillRed s7"/>
<circle cx="455" cy="187.68" r="4" class="fillRed s8"/>
<circle cx="520" cy="84.78" r="4" class="fillRed s9"/>
<path d="M325.0 270.0 L333.1 269.7 L341.2 268.7 L349.4 267.1 L357.5 264.9 L365.6 262.0 L373.8 258.4 L381.9 254.2 L390.0 249.4 L398.1 244.0 L406.2 237.8 L414.4 231.1 L422.5 223.7 L430.6 215.7 L438.8 207.0 L446.9 197.6 L455.0 187.7 L463.1 177.1 L471.2 165.8 L479.4 153.9 L487.5 141.4 L495.6 128.2 L503.8 114.4 L511.9 99.9 L520.0 84.8" pathLength="1" class="draw thick sA s10"/>
<text x="104" y="195.4" class="num tB s2" text-anchor="end">9.8</text>
<text x="169" y="126.8" class="num tB s3" text-anchor="end">19.6</text>
<text x="234" y="58.2" class="num tB s4" text-anchor="end">29.4</text>
<text x="380" y="243.42" class="num tA s7" text-anchor="end">4.9</text>
<text x="445" y="181.68" class="num tA s8" text-anchor="end">19.6</text>
<text x="510" y="78.78" class="num tA s9" text-anchor="end">44.1</text>
<text x="145" y="330" class="bn b tB s5" text-anchor="middle">সরলরেখা: v ∝ t</text>
<text x="422" y="330" class="bn b tA s10" text-anchor="middle">পরাবৃত্ত: h ∝ t²</text>
</svg>
:::

$v$–$t$ রেখা মূলবিন্দু দিয়ে যাওয়া **সরলরেখা**, কারণ বেগ সময়ের সমানুপাতিক। $h$–$t$ রেখা ক্রমে খাড়া হওয়া **পরাবৃত্ত** (parabola), কারণ দূরত্ব সময়ের বর্গের সমানুপাতিক।
