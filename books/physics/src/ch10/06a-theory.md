## ১০.৬ তড়িৎ বিভব ও বিভব পার্থক্য

তড়িৎ ক্ষেত্র $E$ জানলে সেখানে রাখা চার্জ $q$ কত **বল** অনুভব করবে তা বলা যায়: $F = qE$। এবার প্রশ্নটা অন্য রকম: ওই চার্জকে সেখানে **নিয়ে যেতে কত কাজ** করতে হবে? এই প্রশ্নের উত্তর থেকেই আসে তড়িৎ বিভব।

### টেস্ট চার্জ আনতে কাজ লাগে কেন

::: concept স্প্রিং চেপে ধরার মতো
একটি স্প্রিং যত চাপো, সেটি তত জোরে তোমার হাতকে ঠেলে ফেরত পাঠাতে চায়; চাপ দিতে তোমাকে কাজ করতে হয়। ধনাত্মক চার্জ $q$-এর দিকে আরেকটি ধনাত্মক চার্জ $q_0$ ঠেলে আনাও তেমন। $q$ সব সময় $q_0$-কে দূরে ঠেলে, আর তুমি সেই ঠেলার বিপরীতে $q_0$-কে এগিয়ে আনো। তাই তোমাকে কাজ করতে হয়।
:::

যে ক্ষুদ্র ধনাত্মক চার্জ দিয়ে কোনো বিন্দুর অবস্থা পরীক্ষা করা হয়, তাকে **টেস্ট চার্জ** বলে; প্রতীক $q_0$। এটি খুব ছোট নেওয়া হয়, যাতে সে নিজে $q$-এর তৈরি ক্ষেত্রকে বদলে না দেয়।

::: fig চিত্র ১০.১৪ অবলম্বনে: ধনাত্মক চার্জ $q$ থেকে $r$ দূরত্বে টেস্ট চার্জ $q_0$
<svg viewBox="0 0 560 312" width="520" class="anim">
<line x1="162.0" y1="150.0" x2="218.0" y2="150.0" class="arrow sB s2"/>
<line x1="160.3" y1="158.4" x2="212.1" y2="179.8" class="arrow sB s2"/>
<line x1="210.2" y1="179.1" x2="243.5" y2="192.9" class="sB s2"/>
<line x1="155.6" y1="165.6" x2="195.2" y2="205.2" class="arrow sB s2"/>
<line x1="193.7" y1="203.7" x2="219.2" y2="229.2" class="sB s2"/>
<line x1="148.4" y1="170.3" x2="169.8" y2="222.1" class="arrow sB s2"/>
<line x1="169.1" y1="220.2" x2="182.9" y2="253.5" class="sB s2"/>
<line x1="140.0" y1="172.0" x2="140.0" y2="228.0" class="arrow sB s2"/>
<line x1="140.0" y1="226.0" x2="140.0" y2="262.0" class="sB s2"/>
<line x1="131.6" y1="170.3" x2="110.2" y2="222.1" class="arrow sB s2"/>
<line x1="110.9" y1="220.2" x2="97.1" y2="253.5" class="sB s2"/>
<line x1="124.4" y1="165.6" x2="84.8" y2="205.2" class="arrow sB s2"/>
<line x1="86.3" y1="203.7" x2="60.8" y2="229.2" class="sB s2"/>
<line x1="119.7" y1="158.4" x2="67.9" y2="179.8" class="arrow sB s2"/>
<line x1="69.8" y1="179.1" x2="36.5" y2="192.9" class="sB s2"/>
<line x1="118.0" y1="150.0" x2="62.0" y2="150.0" class="arrow sB s2"/>
<line x1="64.0" y1="150.0" x2="28.0" y2="150.0" class="sB s2"/>
<line x1="119.7" y1="141.6" x2="67.9" y2="120.2" class="arrow sB s2"/>
<line x1="69.8" y1="120.9" x2="36.5" y2="107.1" class="sB s2"/>
<line x1="124.4" y1="134.4" x2="84.8" y2="94.8" class="arrow sB s2"/>
<line x1="86.3" y1="96.3" x2="60.8" y2="70.8" class="sB s2"/>
<line x1="131.6" y1="129.7" x2="110.2" y2="77.9" class="arrow sB s2"/>
<line x1="110.9" y1="79.8" x2="97.1" y2="46.5" class="sB s2"/>
<line x1="140.0" y1="128.0" x2="140.0" y2="72.0" class="arrow sB s2"/>
<line x1="140.0" y1="74.0" x2="140.0" y2="38.0" class="sB s2"/>
<line x1="148.4" y1="129.7" x2="169.8" y2="77.9" class="arrow sB s2"/>
<line x1="169.1" y1="79.8" x2="182.9" y2="46.5" class="sB s2"/>
<line x1="155.6" y1="134.4" x2="195.2" y2="94.8" class="arrow sB s2"/>
<line x1="193.7" y1="96.3" x2="219.2" y2="70.8" class="sB s2"/>
<line x1="160.3" y1="141.6" x2="212.1" y2="120.2" class="arrow sB s2"/>
<line x1="210.2" y1="120.9" x2="243.5" y2="107.1" class="sB s2"/>
<line x1="216.0" y1="150.0" x2="382.0" y2="150.0" class="sB s2"/>
<circle cx="140" cy="150" r="22" class="fillR sR s1"/><text x="140" y="156" class="lbl s1" text-anchor="middle">q</text>
<circle cx="400" cy="150" r="18" class="fillR sR s3"/><text x="400" y="156" class="lbl s3" text-anchor="middle">q<tspan dy="4" font-size="11">0</tspan></text>
<line x1="418.0" y1="150.0" x2="500.0" y2="150.0" class="arrow sR thick s4"/>
<text x="478" y="172" class="bn tR b s4" text-anchor="middle">বিকর্ষণ বল</text>
<text x="400" y="104" class="bn tR b s3" text-anchor="middle">টেস্ট চার্জ</text>
<text x="400" y="122" class="bn small tR s3" text-anchor="middle">(ক্ষুদ্র, ধনাত্মক)</text>
<text x="300" y="60" class="bn tB s2" text-anchor="middle">বহির্মুখী বলরেখা</text>
<line x1="246.0" y1="64.0" x2="212.0" y2="79.0" class="lead s2"/>
<text x="480" y="196" class="bn small s4" text-anchor="middle">বলের দিক:</text>
<text x="480" y="213" class="bn small s4" text-anchor="middle">q থেকে দূরে</text>
<line x1="140.0" y1="272.0" x2="140.0" y2="300.0" class="thin sG s5"/>
<line x1="400.0" y1="174.0" x2="400.0" y2="300.0" class="dash thin sG s5"/>
<line x1="142.0" y1="290.0" x2="398.0" y2="290.0" class="arrow2 aux s5"/>
<rect x="257" y="278" width="26" height="24" class="fillW nostroke s5"/>
<text x="270" y="295" class="lbl tA s5" text-anchor="middle">r</text>
</svg>
:::

::: cards ছবিটি পড়ার নিয়ম
- **চার্জ $q$**
  ধনাত্মক চার্জ, এর জন্যই চারপাশে তড়িৎ ক্ষেত্র ও বিভব তৈরি হয়।
- **বলরেখা**
  $q$ ধনাত্মক, তাই তীরগুলো বাইরের দিকে।
- **টেস্ট চার্জ $q_0$**
  এর সাহায্যে আমরা ওই বিন্দুর বিভব মাপি।
- **দূরত্ব $r$**
  $q$ থেকে $q_0$ পর্যন্ত সরলরেখা বরাবর দূরত্ব।
:::

কুলম্বের সূত্র $F = k\dfrac{q\,q_0}{r^2}$ থেকে দুটি কথা পাওয়া যায়:

- $r$ যত ছোট, বিকর্ষণ বল তত বড়। তাই $q_0$-কে যত কাছে আনবে, মোট কাজ তত বেশি হবে।
- $r$ অসীম হলে $F = 0$। তাই অসীম দূরত্ব হলো হিসাব শুরু করার সুবিধাজনক জায়গা: সেখানে $q$-এর কোনো প্রভাব নেই।

::: fig চিত্র: অসীম থেকে $q_0$-কে ধাপে ধাপে কাছে আনা (তীর যত লম্বা, বল তত বেশি)
<svg viewBox="0 0 560 316" width="520" class="anim">
<rect x="4" y="17" width="552" height="92" rx="8" class="fillW sG s1"/>
<line x1="122.0" y1="65.0" x2="540.0" y2="65.0" class="dash thin sG s1"/>
<circle cx="100" cy="65" r="18" class="fillR sR s1"/><text x="100" y="71" class="lbl s1" text-anchor="middle">q</text>
<circle cx="480" cy="65" r="7" class="fillR sR s1"><animate attributeName="cx" values="535;480" dur="3s" repeatCount="indefinite"/></circle>
<circle cx="480" cy="65" r="15" class="fillR sR s1"/><text x="480" y="71" class="lbl s1" text-anchor="middle">q<tspan dy="4" font-size="11">0</tspan></text>
<text x="14" y="35" class="bn b s1" text-anchor="start">১. অসীম দূরত্বে</text>
<text x="548" y="35" class="bn small s1" text-anchor="end">বল শূন্য</text>
<rect x="4" y="117" width="552" height="92" rx="8" class="fillW sG s2"/>
<line x1="122.0" y1="165.0" x2="540.0" y2="165.0" class="dash thin sG s2"/>
<circle cx="100" cy="165" r="18" class="fillR sR s2"/><text x="100" y="171" class="lbl s2" text-anchor="middle">q</text>
<circle cx="300" cy="165" r="7" class="fillR sR s2"><animate attributeName="cx" values="535;300" dur="3s" repeatCount="indefinite"/></circle>
<circle cx="300" cy="165" r="15" class="fillR sR s2"/><text x="300" y="171" class="lbl s2" text-anchor="middle">q<tspan dy="4" font-size="11">0</tspan></text>
<text x="14" y="135" class="bn b s2" text-anchor="start">২. কাছে এলে</text>
<line x1="315.0" y1="165.0" x2="342.0" y2="165.0" class="arrow sR thick s2"/>
<text x="350" y="157" class="bn small tR s2" text-anchor="start">বিকর্ষণ বল</text>
<line x1="342.0" y1="191.0" x2="315.0" y2="191.0" class="arrow sC thick s2"/>
<text x="350" y="195" class="bn small tC s2" text-anchor="start">তোমার ঠেলা</text>
<text x="548" y="135" class="bn small s2" text-anchor="end">অল্প বল, অল্প ঠেলা</text>
<rect x="4" y="217" width="552" height="92" rx="8" class="fillW sG s3"/>
<line x1="122.0" y1="265.0" x2="540.0" y2="265.0" class="dash thin sG s3"/>
<circle cx="100" cy="265" r="18" class="fillR sR s3"/><text x="100" y="271" class="lbl s3" text-anchor="middle">q</text>
<circle cx="200" cy="265" r="7" class="fillR sR s3"><animate attributeName="cx" values="535;200" dur="3s" repeatCount="indefinite"/></circle>
<circle cx="200" cy="265" r="15" class="fillR sR s3"/><text x="200" y="271" class="lbl s3" text-anchor="middle">q<tspan dy="4" font-size="11">0</tspan></text>
<text x="14" y="235" class="bn b s3" text-anchor="start">৩. আরও কাছে</text>
<line x1="215.0" y1="265.0" x2="315.0" y2="265.0" class="arrow sR thick s3"/>
<text x="323" y="257" class="bn small tR s3" text-anchor="start">বিকর্ষণ বল</text>
<line x1="315.0" y1="291.0" x2="215.0" y2="291.0" class="arrow sC thick s3"/>
<text x="323" y="295" class="bn small tC s3" text-anchor="start">তোমার ঠেলা</text>
<text x="548" y="235" class="bn small s3" text-anchor="end">বেশি বল, বেশি ঠেলা</text>
</svg>
:::

::: steps বিভব মাপার কল্পিত পরীক্ষা
1. **শুরু অসীমে:** $q_0$ অনেক দূরে, তার উপর $q$-এর বল শূন্য।
2. **সমবেগে আনো:** বিকর্ষণ বলের ঠিক সমান ও বিপরীত বল দিয়ে $q_0$-কে এগিয়ে আনো। বেগ না বদলালে গতিশক্তিও বদলায় না, তাই পুরো কাজটা যায় বিকর্ষণ বলের বিপরীতে।
3. **থামো $r$ দূরত্বে:** এ পর্যন্ত মোট যত কাজ হলো, সেটা $W$।
4. **ভাগ করো:** $W$-কে $q_0$ দিয়ে ভাগ করলে প্রতি একক চার্জের জন্য কাজ পাবে। এটাই ওই বিন্দুর বিভব।
:::

### তড়িৎ বিভবের সংজ্ঞা

::: formula তড়িৎ বিভব (Electric Potential)
অসীম দূরত্ব থেকে একটি অতি ক্ষুদ্র ধনাত্মক টেস্ট চার্জকে সমবেগে তড়িৎ ক্ষেত্রের কোনো বিন্দুতে আনতে **প্রতি একক টেস্ট চার্জের জন্য যে কাজ** করতে হয়, তাকে ওই বিন্দুর তড়িৎ বিভব বলে।

$$V = \frac{W}{q_0}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $V$ বা $V(r)$ | $q$ থেকে $r$ দূরত্বের বিন্দুর তড়িৎ বিভব | ভোল্ট, $\mathrm{V}$ |
| $W$ | অসীম থেকে ওই বিন্দুতে আনতে মোট কাজ | জুল, $\mathrm{J}$ |
| $q_0$ | টেস্ট চার্জের মান | কুলম্ব, $\mathrm{C}$ |

::: warn হরে কোন চার্জ বসবে
পাঠ্যবইয়ে (পৃষ্ঠা ২৮৭) সূত্রটি $V = \dfrac{W}{q}$ ছাপা আছে। সংজ্ঞায় কিন্তু বলা হয়েছে “প্রতি একক টেস্ট চার্জের জন্য”, তাই এই হরের চার্জটি হলো **যে চার্জকে আনা হচ্ছে** (টেস্ট চার্জ $q_0$)। যে চার্জ ক্ষেত্র তৈরি করেছে, সেটি নয়।
:::

$q_0$ দিয়ে ভাগ করার সুবিধা কী? $q_0$ দ্বিগুণ নিলে বলও দ্বিগুণ, কাজও দ্বিগুণ হয়; ভাগফল $\dfrac{W}{q_0}$ একই থাকে। তাই বিভব টেস্ট চার্জের উপর নয়, শুধু ওই **বিন্দুর** উপর নির্ভর করে।

::: fig চিত্র: মোট কাজকে চার্জ দিয়ে ভাগ করলেই বিভব
<svg viewBox="0 0 560 176" width="500" class="anim">
<rect x="10" y="14" width="250" height="150" rx="8" class="fillY sN s1"/>
<text x="135" y="36" class="bn b s1" text-anchor="middle">মোট কাজ W = 6 J</text>
<rect x="28" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="43" y="67" class="num small s1" text-anchor="middle">1 J</text>
<rect x="65" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="80" y="67" class="num small s1" text-anchor="middle">1 J</text>
<rect x="102" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="117" y="67" class="num small s1" text-anchor="middle">1 J</text>
<rect x="139" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="154" y="67" class="num small s1" text-anchor="middle">1 J</text>
<rect x="176" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="191" y="67" class="num small s1" text-anchor="middle">1 J</text>
<rect x="213" y="50" width="30" height="24" rx="4" class="fillGold sN s1"/>
<text x="228" y="67" class="num small s1" text-anchor="middle">1 J</text>
<text x="135" y="100" class="bn s1" text-anchor="middle">আনা হলো মোট চার্জ 2 C</text>
<circle cx="95" cy="134" r="17" class="fillR sR s1"/><text x="95" y="140" class="lbl s1" text-anchor="middle"></text>
<text x="95" y="139" class="num s1" text-anchor="middle">1 C</text>
<circle cx="175" cy="134" r="17" class="fillR sR s1"/><text x="175" y="140" class="lbl s1" text-anchor="middle"></text>
<text x="175" y="139" class="num s1" text-anchor="middle">1 C</text>
<line x1="266.0" y1="89.0" x2="312.0" y2="89.0" class="arrow thick s2"/>
<text x="289" y="76" class="bn small s2" text-anchor="middle">ভাগ</text>
<rect x="320" y="14" width="230" height="150" rx="8" class="fillC sC s3"/>
<text x="435" y="36" class="bn b s3" text-anchor="middle">প্রতি 1 C-এর ভাগে</text>
<circle cx="352" cy="68" r="17" class="fillR sR s3"/>
<text x="352" y="73" class="num s3" text-anchor="middle">1 C</text>
<rect x="384" y="56" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="399" y="73" class="num small s3" text-anchor="middle">1 J</text>
<rect x="421" y="56" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="436" y="73" class="num small s3" text-anchor="middle">1 J</text>
<rect x="458" y="56" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="473" y="73" class="num small s3" text-anchor="middle">1 J</text>
<text x="500" y="73" class="num s3" text-anchor="start">= 3 J</text>
<circle cx="352" cy="110" r="17" class="fillR sR s3"/>
<text x="352" y="115" class="num s3" text-anchor="middle">1 C</text>
<rect x="384" y="98" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="399" y="115" class="num small s3" text-anchor="middle">1 J</text>
<rect x="421" y="98" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="436" y="115" class="num small s3" text-anchor="middle">1 J</text>
<rect x="458" y="98" width="30" height="24" rx="4" class="fillGold sN s3"/>
<text x="473" y="115" class="num small s3" text-anchor="middle">1 J</text>
<text x="500" y="115" class="num s3" text-anchor="start">= 3 J</text>
<text x="435" y="153" class="num b tC s4" text-anchor="middle">V = 6 J / 2 C = 3 V</text>
</svg>
:::

### বিভবের একক: ভোল্ট

::: formula $1$ ভোল্ট (Volt)
অসীম দূরত্ব থেকে $1\,\mathrm{C}$ ধনাত্মক চার্জকে তড়িৎ ক্ষেত্রের কোনো বিন্দুতে আনতে যদি $1\,\mathrm{J}$ কাজ হয়, তবে ওই বিন্দুর বিভব $1\,\mathrm{V}$।

$$1\,\mathrm{V} = \frac{1\,\mathrm{J}}{1\,\mathrm{C}} = 1\,\mathrm{J\,C^{-1}}$$
:::

তাহলে “কোনো বিন্দুর বিভব $50\,\mathrm{V}$” কথাটির মানে: অসীম থেকে প্রতি $1\,\mathrm{C}$ ধনাত্মক চার্জ সেখানে আনতে $50\,\mathrm{J}$ কাজ লাগে।

### বিন্দু চার্জের জন্য বিভব

::: formula বিন্দু চার্জের বিভব
$$V(r) = k\,\frac{q}{r}$$

এখানে $q$ হলো ক্ষেত্র সৃষ্টিকারী চার্জ, $r$ হলো চার্জ থেকে বিন্দুর দূরত্ব এবং $k = 9\times10^9\,\mathrm{N\,m^2\,C^{-2}}$।
:::

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $V(r)$ | $r$ দূরত্বে বিভব | $\mathrm{V}$ |
| $k$ | কুলম্বের সূত্রের ধ্রুবক | $\mathrm{N\,m^2\,C^{-2}}$ |
| $q$ | ক্ষেত্র সৃষ্টিকারী চার্জ (চিহ্নসহ) | $\mathrm{C}$ |
| $r$ | চার্জ থেকে দূরত্ব | $\mathrm{m}$ |

::: concept সূত্রটি কোথা থেকে এলো (আগ্রহীদের জন্য)
পাঠ্যবই শুধু ফলটি দিয়েছে; কুলম্বের সূত্র থেকে ধারণাটা এ রকম। $q_0$-কে $r_2$ থেকে সামান্য কাছে $r_1$-এ আনলে বল প্রায় $k\dfrac{q\,q_0}{r_1 r_2}$। তাহলে এই ছোট ধাপের কাজ

$$k\,\frac{q\,q_0}{r_1 r_2}\,(r_2 - r_1) = k\,q\,q_0\left(\frac{1}{r_1}-\frac{1}{r_2}\right)$$

অসীম থেকে $r$ পর্যন্ত এমন সব ছোট ধাপ যোগ করলে মাঝের পদগুলো কাটাকাটি যায়। থাকে শুধু শুরু আর শেষ:

$$W = k\,q\,q_0\left(\frac{1}{r}-0\right) \quad\Rightarrow\quad V = \frac{W}{q_0} = k\,\frac{q}{r}$$
:::

::: fig চিত্র: $q = 1\,\mathrm{nC}$ চার্জের জন্য $V$ বনাম $r$ লেখচিত্র
<svg viewBox="0 0 560 318" width="500" class="anim">
<line x1="70.0" y1="234.0" x2="473.2" y2="234.0" class="grid"/>
<text x="62" y="239" class="num" text-anchor="end">3</text>
<line x1="70.0" y1="198.0" x2="473.2" y2="198.0" class="grid"/>
<text x="62" y="203" class="num" text-anchor="end">6</text>
<line x1="70.0" y1="162.0" x2="473.2" y2="162.0" class="grid"/>
<text x="62" y="167" class="num" text-anchor="end">9</text>
<line x1="70.0" y1="126.0" x2="473.2" y2="126.0" class="grid"/>
<text x="62" y="131" class="num" text-anchor="end">12</text>
<line x1="70.0" y1="90.0" x2="473.2" y2="90.0" class="grid"/>
<text x="62" y="95" class="num" text-anchor="end">15</text>
<line x1="70.0" y1="54.0" x2="473.2" y2="54.0" class="grid"/>
<text x="62" y="59" class="num" text-anchor="end">18</text>
<line x1="142.0" y1="270.0" x2="142.0" y2="54.0" class="grid"/>
<text x="142" y="288" class="num" text-anchor="middle">1</text>
<line x1="214.0" y1="270.0" x2="214.0" y2="54.0" class="grid"/>
<text x="214" y="288" class="num" text-anchor="middle">2</text>
<line x1="286.0" y1="270.0" x2="286.0" y2="54.0" class="grid"/>
<text x="286" y="288" class="num" text-anchor="middle">3</text>
<line x1="358.0" y1="270.0" x2="358.0" y2="54.0" class="grid"/>
<text x="358" y="288" class="num" text-anchor="middle">4</text>
<line x1="430.0" y1="270.0" x2="430.0" y2="54.0" class="grid"/>
<text x="430" y="288" class="num" text-anchor="middle">5</text>
<text x="62" y="286" class="num" text-anchor="middle">0</text>
<line x1="70.0" y1="270.0" x2="494.8" y2="270.0" class="axis arrow"/>
<line x1="70.0" y1="270.0" x2="70.0" y2="34.0" class="axis arrow"/>
<text x="504.4" y="275" class="num" text-anchor="start">r (m)</text>
<text x="70" y="22" class="num" text-anchor="middle">V (volt)</text>
<text x="264.4" y="308" class="bn small" text-anchor="middle">চার্জ থেকে দূরত্ব</text>
<circle cx="106.0" cy="54.0" r="4" class="fillRed nostroke s1"/>
<text x="114" y="45" class="num small s1" text-anchor="start">(0.5, 18)</text>
<circle cx="142.0" cy="162.0" r="4" class="fillRed nostroke s2"/>
<text x="150" y="153" class="num small s2" text-anchor="start">(1, 9)</text>
<circle cx="214.0" cy="216.0" r="4" class="fillRed nostroke s3"/>
<text x="222" y="207" class="num small s3" text-anchor="start">(2, 4.5)</text>
<circle cx="286.0" cy="234.0" r="4" class="fillRed nostroke s4"/>
<text x="294" y="225" class="num small s4" text-anchor="start">(3, 3)</text>
<circle cx="358.0" cy="243.0" r="4" class="fillRed nostroke s5"/>
<text x="366" y="234" class="num small s5" text-anchor="start">(4, 2.25)</text>
<circle cx="430.0" cy="248.4" r="4" class="fillRed nostroke s6"/>
<text x="438" y="239.4" class="num small s6" text-anchor="start">(5, 1.8)</text>
<path d="M106.0 54.0 L109.6 73.6 L113.2 90.0 L116.8 103.8 L120.4 115.7 L124.0 126.0 L127.6 135.0 L131.2 142.9 L134.8 150.0 L138.4 156.3 L142.0 162.0 L145.6 167.1 L149.2 171.8 L152.8 176.1 L156.4 180.0 L160.0 183.6 L163.6 186.9 L167.2 190.0 L170.8 192.9 L174.4 195.5 L178.0 198.0 L181.6 200.3 L185.2 202.5 L188.8 204.5 L192.4 206.5 L196.0 208.3 L199.6 210.0 L203.2 211.6 L206.8 213.2 L210.4 214.6 L214.0 216.0 L217.6 217.3 L221.2 218.6 L224.8 219.8 L228.4 220.9 L232.0 222.0 L235.6 223.0 L239.2 224.0 L242.8 225.0 L246.4 225.9 L250.0 226.8 L253.6 227.6 L257.2 228.5 L260.8 229.2 L264.4 230.0 L268.0 230.7 L271.6 231.4 L275.2 232.1 L278.8 232.8 L282.4 233.4 L286.0 234.0 L289.6 234.6 L293.2 235.2 L296.8 235.7 L300.4 236.2 L304.0 236.8 L307.6 237.3 L311.2 237.8 L314.8 238.2 L318.4 238.7 L322.0 239.1 L325.6 239.6 L329.2 240.0 L332.8 240.4 L336.4 240.8 L340.0 241.2 L343.6 241.6 L347.2 241.9 L350.8 242.3 L354.4 242.7 L358.0 243.0 L361.6 243.3 L365.2 243.7 L368.8 244.0 L372.4 244.3 L376.0 244.6 L379.6 244.9 L383.2 245.2 L386.8 245.5 L390.4 245.7 L394.0 246.0 L397.6 246.3 L401.2 246.5 L404.8 246.8 L408.4 247.0 L412.0 247.3 L415.6 247.5 L419.2 247.7 L422.8 248.0 L426.4 248.2 L430.0 248.4 L433.6 248.6 L437.2 248.8 L440.8 249.0 L444.4 249.2 L448.0 249.4 L451.6 249.6 L455.2 249.8 L458.8 250.0 L462.4 250.2 L466.0 250.4" pathLength="1" class="draw thick aux s7"/>
<rect x="290" y="56" width="188" height="72" rx="8" class="fillA sA s8"/>
<text x="384" y="78" class="num s8" text-anchor="middle">q = 1 nC, V = kq/r</text>
<text x="384" y="98" class="bn small s8" text-anchor="middle">r দ্বিগুণ হলে V অর্ধেক</text>
<text x="384" y="117" class="bn small s8" text-anchor="middle">r অনেক বড় হলে V → 0</text>
</svg>
:::

লেখচিত্র থেকে দেখো: $r$ দ্বিগুণ হলে $V$ অর্ধেক, $r$ তিন গুণ হলে $V$ তিন ভাগের এক ভাগ। অর্থাৎ $V \propto \dfrac{1}{r}$। বক্ররেখাটি অক্ষের কাছাকাছি যায়, কিন্তু সসীম দূরত্বে কখনো শূন্য হয় না।

::: tree $q$-এর চিহ্ন ও দূরত্ব অনুযায়ী বিভব
- **বিন্দু চার্জের বিভব $V = k\dfrac{q}{r}$**
  - **$q$ ধনাত্মক** — $V$ ধনাত্মক; টেস্ট চার্জকে ঠেলে আনতে আমাদের কাজ করতে হয়
  - **$q$ ঋণাত্মক** — $V$ ঋণাত্মক; $q$ নিজেই টেস্ট চার্জকে টেনে আনে
  - **$r$ অসীম** — $V = 0$, $q$-এর চিহ্ন যা-ই হোক
:::

### বিভব একটি স্কেলার রাশি

কাজ ও চার্জ দুটোই স্কেলার, তাই এদের ভাগফল বিভবও **স্কেলার**: এর মান ও চিহ্ন ($+$ বা $-$) আছে, কোনো দিক নেই। এর বড় সুবিধা হলো, একাধিক চার্জ থাকলে কোনো বিন্দুর মোট বিভব পেতে প্রতিটির বিভব **চিহ্নসহ সাধারণভাবে যোগ** করলেই হয়।

::: fig চিত্র: দুটি সমান ও বিপরীত চার্জের ঠিক মাঝখানে $V = 0$, কিন্তু $E \neq 0$
<svg viewBox="0 0 560 200" width="480" class="anim">
<line x1="100.0" y1="96.0" x2="460.0" y2="96.0" class="dash thin sG"/>
<g class="s1"><circle cx="100.0" cy="96.0" r="18" class="fillRed nostroke"/><path d="M91.0 96.0 h18 M100.0 87.0 v18" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="460.0" cy="96.0" r="18" class="fillBlue nostroke"/><path d="M451.0 96.0 h18" style="stroke:#fff;stroke-width:1.8"/></g>
<text x="100" y="66" class="num tR s1" text-anchor="middle">+2 nC</text>
<text x="460" y="66" class="num tA s1" text-anchor="middle">−2 nC</text>
<circle cx="280" cy="96" r="5" class="dot s1"/>
<text x="280" y="120" class="lbl s1" text-anchor="middle">P</text>
<text x="190" y="118" class="num" text-anchor="middle">1 m</text>
<text x="370" y="118" class="num" text-anchor="middle">1 m</text>
<line x1="286.0" y1="88.0" x2="346.0" y2="88.0" class="arrow sR thick s2"/>
<line x1="286.0" y1="104.0" x2="346.0" y2="104.0" class="arrow sA thick s2"/>
<text x="280" y="46" class="bn small s2" text-anchor="middle">দুটি ক্ষেত্রই একই দিকে: যোগ হয়</text>
<line x1="308.0" y1="52.0" x2="314.0" y2="82.0" class="lead s2"/>
<rect x="50" y="136" width="216" height="56" rx="8" class="fillC sC s3"/>
<text x="158" y="158" class="bn small s3" text-anchor="middle">বিভব (স্কেলার)</text>
<text x="158" y="180" class="num b tC s3" text-anchor="middle">18 + (−18) = 0</text>
<rect x="294" y="136" width="216" height="56" rx="8" class="fillB sB s4"/>
<text x="402" y="158" class="bn small s4" text-anchor="middle">ক্ষেত্র (ভেক্টর)</text>
<text x="402" y="180" class="num b tB s4" text-anchor="middle">18 + 18 = 36 N/C</text>
</svg>
:::

::: warn বিভব শূন্য মানেই ক্ষেত্র শূন্য নয়
ছবির $P$ বিন্দুতে প্রতিটি চার্জের বিভবের মান $\dfrac{9\times10^9\times2\times10^{-9}}{1} = 18\,\mathrm{V}$; একটি $+$, অন্যটি $-$, যোগফল শূন্য। কিন্তু দুই চার্জের তড়িৎ ক্ষেত্র একই দিকে, তাই কাটাকাটি হয় না: $18 + 18 = 36\,\mathrm{N\,C^{-1}}$।
:::

### বাড়তি উদাহরণ

পাঠ্যবইয়ের এই অংশে কোনো গাণিতিক উদাহরণ নেই। সূত্রগুলো হাতে আনতে নিচের তিনটি করে দেখো।

::: example বাড়তি উদাহরণ ১: কাজ থেকে বিভব
অসীম থেকে $2\,\mu\mathrm{C}$ টেস্ট চার্জকে $A$ বিন্দুতে আনতে $6\times10^{-4}\,\mathrm{J}$ কাজ হলো। $A$ বিন্দুর বিভব কত?

::: sol
**দেওয়া আছে:** $q_0 = 2\,\mu\mathrm{C} = 2\times10^{-6}\,\mathrm{C}$, $W = 6\times10^{-4}\,\mathrm{J}$

**নির্ণেয়:** বিভব $V$

**সূত্র:** $V = \dfrac{W}{q_0}$

$$\begin{aligned}
V &= \frac{6\times10^{-4}\,\mathrm{J}}{2\times10^{-6}\,\mathrm{C}} \\
&= 3\times10^{2}\,\mathrm{J\,C^{-1}} \\
&= 300\,\mathrm{V}
\end{aligned}$$

**উত্তর:** $A$ বিন্দুর বিভব $300\,\mathrm{V}$।
:::
:::

::: example বাড়তি উদাহরণ ২: বিন্দু চার্জের বিভব
$4\,\mathrm{nC}$ বিন্দু চার্জ থেকে $0.5\,\mathrm{m}$ দূরে বিভব কত? দূরত্ব $1\,\mathrm{m}$ হলে কত হবে?

::: sol
**দেওয়া আছে:** $q = 4\,\mathrm{nC} = 4\times10^{-9}\,\mathrm{C}$, $r_1 = 0.5\,\mathrm{m}$, $r_2 = 1\,\mathrm{m}$, $k = 9\times10^9\,\mathrm{N\,m^2\,C^{-2}}$

**নির্ণেয়:** $V_1$ ও $V_2$

**সূত্র:** $V = k\dfrac{q}{r}$

$$\begin{aligned}
V_1 &= \frac{9\times10^9\times4\times10^{-9}}{0.5} = \frac{36}{0.5} = 72\,\mathrm{V} \\
V_2 &= \frac{9\times10^9\times4\times10^{-9}}{1} = 36\,\mathrm{V}
\end{aligned}$$

**উত্তর:** $0.5\,\mathrm{m}$ দূরে $72\,\mathrm{V}$, $1\,\mathrm{m}$ দূরে $36\,\mathrm{V}$। দূরত্ব দ্বিগুণ, তাই বিভব অর্ধেক।
:::
:::

::: example বাড়তি উদাহরণ ৩: বিভব থেকে কাজ
আগের উদাহরণের $0.5\,\mathrm{m}$ দূরের বিন্দুতে অসীম থেকে $2\,\mu\mathrm{C}$ চার্জ আনতে কত কাজ করতে হবে?

::: sol
**দেওয়া আছে:** $V = 72\,\mathrm{V}$, $q_0 = 2\times10^{-6}\,\mathrm{C}$

**নির্ণেয়:** কাজ $W$

**সূত্র:** $V = \dfrac{W}{q_0}$ থেকে $W = q_0V$

$$\begin{aligned}
W &= 2\times10^{-6}\times72 \\
&= 1.44\times10^{-4}\,\mathrm{J}
\end{aligned}$$

**উত্তর:** $1.44\times10^{-4}\,\mathrm{J}$ কাজ করতে হবে।
:::
:::

::: tip কোন সূত্র কখন
প্রশ্নে **কাজ বা জুল** থাকলে $V = \dfrac{W}{q_0}$ (হরে আনা চার্জ)। প্রশ্নে **দূরত্ব** থাকলে $V = k\dfrac{q}{r}$ (লবে ক্ষেত্র সৃষ্টিকারী চার্জ)। হিসাবের আগে $\mu\mathrm{C} \to 10^{-6}\,\mathrm{C}$, $\mathrm{nC} \to 10^{-9}\,\mathrm{C}$, $\mathrm{cm} \to \mathrm{m}$ করে নাও।
:::
