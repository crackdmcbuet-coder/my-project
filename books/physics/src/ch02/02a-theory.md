## ২.২ স্কেলার-ভেক্টর, দূরত্ব-সরণ, দ্রুতি-বেগ

কোনো বস্তুর অবস্থান বোঝাতে দূরত্বের সঙ্গে দিকও বলতে হয়, সেটি তুমি আগের অংশে দেখেছ। এবার দেখবে কোন রাশির দিক লাগে আর কোনটির লাগে না। এই একটি পার্থক্য থেকেই দূরত্ব ও সরণ এবং দ্রুতি ও বেগ আলাদা হয়ে যায়।

::: tree এই অংশের বড় ছবি
- **রাশি** — যা মাপা যায়
  - **স্কেলার** — শুধু মান
    - **দূরত্ব** — কতটা পথ
    - **দ্রুতি** — সময়ের সাথে দূরত্ব পরিবর্তনের হার
  - **ভেক্টর** — মান ও দিক
    - **সরণ** — অবস্থান কতটা ও কোন দিকে বদলাল
    - **বেগ** — সময়ের সাথে সরণ পরিবর্তনের হার
:::

### স্কেলার ও ভেক্টর রাশি (পাঠ্যবই ২.৩)

::: concept রাশি কী?
তোমার বন্ধু বলল, “আজ আমার খুব আনন্দ।” কতটা আনন্দ, তা কোনো যন্ত্র দিয়ে মেপে সংখ্যায় বলা যায় না। কিন্তু জ্বর হলে থার্মোমিটারে মেপে তাপমাত্রা বলা যায়। সুস্থ শরীরের তাপমাত্রা $37^\circ\mathrm{C}$ বা $98.4^\circ\mathrm{F}$। তাই তাপমাত্রা একটি রাশি, আনন্দ বা দুঃখ রাশি নয়।
:::

::: formula রাশি (Quantity)
ভৌত জগতে যা কিছু পরিমাপ করা যায়, তাকে **রাশি** বলে।
:::

সব রাশি এক রকম নয়। “তাপমাত্রা $37^\circ\mathrm{C}$” বললে আর কিছু জানার থাকে না। কিন্তু “বাসা থেকে $1\,\mathrm{km}$ দূরে” বললে প্রশ্ন থেকে যায়, কোন দিকে? এ জন্য রাশি দুই ভাগে বিভক্ত।

::: fig চিত্র: স্কেলার রাশিতে মান বললেই চলে, ভেক্টর রাশিতে মান ও দিক দুটিই লাগে
<svg viewBox="0 0 520 215" width="500" class="anim">
<rect x="6" y="8" width="240" height="200" rx="8" class="fillA sA"/>
<rect x="274" y="8" width="240" height="200" rx="8" class="fillB sB"/>
<text x="126" y="34" class="bn b tA" text-anchor="middle">স্কেলার: শুধু মান</text>
<text x="394" y="34" class="bn b tB" text-anchor="middle">ভেক্টর: মান + দিক</text>
<rect x="62" y="56" width="18" height="100" rx="9" class="fillW s1"/>
<rect x="67" y="92" width="8" height="74" class="fillRed nostroke s1"/>
<circle cx="71.0" cy="170.0" r="15" class="fillRed s1"/>
<line x1="80.0" y1="70.0" x2="88.0" y2="70.0" class="thin s1"/>
<line x1="80.0" y1="85.0" x2="88.0" y2="85.0" class="thin s1"/>
<line x1="80.0" y1="100.0" x2="88.0" y2="100.0" class="thin s1"/>
<line x1="80.0" y1="115.0" x2="88.0" y2="115.0" class="thin s1"/>
<line x1="80.0" y1="130.0" x2="88.0" y2="130.0" class="thin s1"/>
<line x1="80.0" y1="145.0" x2="88.0" y2="145.0" class="thin s1"/>
<line x1="77.0" y1="92.0" x2="116.0" y2="92.0" class="lead s2"/>
<text x="122" y="97" class="num b s2" text-anchor="start">37°C</text>
<text x="122" y="120" class="bn s2" text-anchor="start">এটুকুতেই</text>
<text x="122" y="140" class="bn s2" text-anchor="start">সব বলা শেষ</text>
<line x1="300.0" y1="150.0" x2="440.0" y2="80.0" class="draw thick hl arrow s3" pathLength="1"/>
<circle cx="300.0" cy="150.0" r="4" class="dot s3"/>
<text x="312" y="184" class="bn tB s4" text-anchor="start">দৈর্ঘ্য = মান</text>
<line x1="350.0" y1="170.0" x2="358.0" y2="123.0" class="lead s4"/>
<text x="505" y="122" class="bn tB s5" text-anchor="end">তিরের মাথা</text>
<text x="505" y="140" class="bn tB s5" text-anchor="end">= দিক</text>
<line x1="462.0" y1="108.0" x2="443.0" y2="84.0" class="lead s5"/>
</svg>
:::

::: formula স্কেলার রাশি (Scalar Quantity)
যে রাশি শুধু একটি **মান** দিয়ে সম্পূর্ণ প্রকাশ করা যায়, তাকে স্কেলার রাশি বলে। উদাহরণ: তাপমাত্রা, সময়, দৈর্ঘ্য, ভর।
:::

::: formula ভেক্টর রাশি (Vector Quantity)
যে রাশি সম্পূর্ণ প্রকাশ করতে **মান ও দিক** দুটিই লাগে, তাকে ভেক্টর রাশি বলে। উদাহরণ: অবস্থান, বেগ, বল।
:::

ভেক্টরের মান ও দিক আলাদা করে না বলে একাধিক মান দিয়েও বোঝানো যায়। যেমন “পূর্ব দিকে $3\,\mathrm{km}$, তারপর উত্তর দিকে $4\,\mathrm{km}$” বললে জায়গাটি কত দূরে ও কোন দিকে, দুটিই ঠিক হয়ে যায়।

::: compare স্কেলার বনাম ভেক্টর
| বৈশিষ্ট্য | স্কেলার রাশি | ভেক্টর রাশি |
|---|---|---|
| প্রকাশে যা লাগে | শুধু মান | মান ও দিক |
| কখন বদলায় | মান বদলালে | মান, দিক বা দুটিই বদলালে |
| দুটি রাশি সমান হয় | মান সমান হলে | মান ও দিক দুটিই এক হলে |
| লেখার নিয়ম | সাধারণ অক্ষর: $A$ | মোটা অক্ষর $\mathbf{A}$ বা উপরে তির $\vec{A}$ |
| ছবিতে দেখানো | দিক দেখানোর দরকার নেই | তির দিয়ে: দৈর্ঘ্য মান, মাথা দিক |
| উদাহরণ | তাপমাত্রা, সময়, দৈর্ঘ্য, ভর, দূরত্ব, দ্রুতি | অবস্থান, সরণ, বেগ, বল |
:::

#### ভেক্টর লেখার নিয়ম

::: cards ভেক্টর চেনানোর দুই উপায়
- **ছাপায়: মোটা অক্ষর (Bold)**
  $\mathbf{x},\ \mathbf{y},\ \mathbf{A},\ \mathbf{B}$। বই বা কম্পিউটারে অক্ষর মোটা করা সহজ।
- **হাতে: উপরে তির**
  $\vec{x},\ \vec{y},\ \vec{A},\ \vec{B}$। পরীক্ষার খাতায় এভাবেই লিখবে।
:::

#### কখন দুটি ভেক্টর সমান?

ভেক্টরকে তির দিয়ে আঁকা হয়। তিরের দৈর্ঘ্য রাশিটির মান, আর তিরের মাথা তার দিক বোঝায়। তিরটি কাগজের কোন জায়গায় আঁকা হলো, তাতে কিছু যায় আসে না।

::: fig চিত্র ২.০৩ (নতুন করে আঁকা): চারটি ভেক্টরের তুলনা
<svg viewBox="0 0 500 232" width="480" class="anim">
<line x1="30.0" y1="165.0" x2="126.0" y2="49.8" class="draw thick sA arrow s1" pathLength="1"/>
<text x="62" y="102" class="lbl b tA s1" text-anchor="middle">A</text>
<line x1="140.0" y1="175.0" x2="236.0" y2="59.8" class="draw thick sA arrow s2" pathLength="1"/>
<text x="172" y="112" class="lbl b tA s2" text-anchor="middle">B</text>
<line x1="362.0" y1="175.0" x2="266.0" y2="59.8" class="draw thick sB arrow s3" pathLength="1"/>
<text x="336" y="112" class="lbl b tB s3" text-anchor="middle">C</text>
<line x1="452.0" y1="140.0" x2="400.8" y2="78.6" class="draw thick sD arrow s4" pathLength="1"/>
<text x="444" y="104" class="lbl b tD s4" text-anchor="middle">D</text>
<text x="130" y="204" class="bn tA s2" text-anchor="middle">A ও B: মান সমান, দিক এক</text>
<text x="130" y="223" class="bn b tA s2" text-anchor="middle">তাই একই ভেক্টর</text>
<text x="318" y="204" class="bn tB s3" text-anchor="middle">C: মান সমান,</text>
<text x="318" y="223" class="bn b tB s3" text-anchor="middle">দিক ভিন্ন</text>
<text x="440" y="204" class="bn tD s4" text-anchor="middle">D: দিক C-এর,</text>
<text x="440" y="223" class="bn b tD s4" text-anchor="middle">মান কম</text>
</svg>
:::

| তুলনা | মান | দিক | সিদ্ধান্ত |
|---|---|---|---|
| $\vec{A}$ ও $\vec{B}$ | সমান | এক | $\vec{A}=\vec{B}$, অবস্থান ভিন্ন হলেও |
| $\vec{A}$ ও $\vec{C}$ | সমান | ভিন্ন | $\vec{A}\neq\vec{C}$ |
| $\vec{C}$ ও $\vec{D}$ | ভিন্ন | এক | $\vec{C}\neq\vec{D}$ |

::: tip মনে রাখার উপায়
কোনো রাশির মান বলার পর নিজেকে প্রশ্ন করো, **“কোন দিকে?”** প্রশ্নটির অর্থ থাকলে রাশিটি ভেক্টর, না থাকলে স্কেলার। “ভর $5\,\mathrm{kg}$, কোন দিকে?” অর্থহীন, তাই ভর স্কেলার। “বল দিলাম, কোন দিকে?” অর্থপূর্ণ, তাই বল ভেক্টর।
:::

### দূরত্ব ও সরণ (পাঠ্যবই ২.৪)

::: concept হাঁটা পথ আর সোজা তির
বাসা থেকে স্কুলে যেতে তুমি গলি ঘুরে, মোড় পেরিয়ে অনেকটা পথ হাঁটো। পায়ে হাঁটা পুরো পথটুকু হলো **দূরত্ব**। এবার ভাবো, একটি পাখি বাসা থেকে সোজা উড়ে স্কুলে গেল। বাসা থেকে স্কুল পর্যন্ত টানা সেই সোজা তিরটি হলো তোমার **সরণ**।
:::

::: formula দূরত্ব (Distance)
কোনো বস্তু যে পথ ধরে চলে, সেই পথের মোট দৈর্ঘ্যকে অতিক্রান্ত **দূরত্ব** বলে। এর শুধু মান আছে, তাই এটি স্কেলার।
:::

::: formula সরণ (Displacement)
শুরুর অবস্থানের সাপেক্ষে শেষ অবস্থানকে, অর্থাৎ শুরু ও শেষ অবস্থানের পার্থক্যকে **সরণ** বলে। এর মান শুরু থেকে শেষ বিন্দুর সরলরৈখিক দূরত্ব, আর দিক শুরু থেকে শেষ বিন্দুর দিকে। তাই এটি ভেক্টর।
:::

নিচের রাস্তাটি $A$ থেকে শুরু হয়েছে। রাস্তা ধরে $A$ থেকে কত কিলোমিটার এলে, দাগের সংখ্যাগুলো তা দেখায়। আগে পথ ধরে এগোও, তারপর সোজা তিরটি দেখো।

::: fig চিত্র ২.০৪ (নতুন করে আঁকা): আঁকাবাঁকা পথে সাইকেল চালিয়ে $A$ থেকে $B$, তারপর $C$
<svg viewBox="0 0 520 390" width="480" class="anim">
<rect x="4" y="4" width="512" height="382" rx="8" class="fillY nostroke"/>
<path d="M87.0 368.6 C87.8 358.6 87.8 349.4 91.6 341.0 C95.4 332.6 96.9 321.5 110.0 318.0" style="stroke:#6b7686;stroke-width:9"/>
<path d="M87.0 368.6 C87.8 358.6 87.8 349.4 91.6 341.0 C95.4 332.6 96.9 321.5 110.0 318.0" style="stroke:#ffffff;stroke-width:5"/>
<path d="M110.0 180.0 C95.4 186.7 78.1 179.2 68.6 169.0 C59.1 158.7 53.7 132.9 53.0 118.4 C52.2 103.8 59.1 91.5 64.0 81.6" style="stroke:#6b7686;stroke-width:9"/>
<path d="M110.0 180.0 C95.4 186.7 78.1 179.2 68.6 169.0 C59.1 158.7 53.7 132.9 53.0 118.4 C52.2 103.8 59.1 91.5 64.0 81.6" style="stroke:#ffffff;stroke-width:5"/>
<path d="M110.0 318.0 C123.1 314.5 152.4 324.4 170.2 319.8 C188.0 315.2 206.6 305.3 216.7 290.4 C226.7 275.5 221.3 245.2 230.6 230.6 C239.9 216.0 262.3 217.6 272.3 203.0 C282.4 188.4 294.2 163.5 290.9 143.2 C287.5 122.9 267.7 90.3 252.2 81.4" pathLength="1" class="draw s1" style="stroke:#6b7686;stroke-width:9"/>
<path d="M110.0 318.0 C123.1 314.5 152.4 324.4 170.2 319.8 C188.0 315.2 206.6 305.3 216.7 290.4 C226.7 275.5 221.3 245.2 230.6 230.6 C239.9 216.0 262.3 217.6 272.3 203.0 C282.4 188.4 294.2 163.5 290.9 143.2 C287.5 122.9 267.7 90.3 252.2 81.4" pathLength="1" class="draw s1" style="stroke:#ffffff;stroke-width:5"/>
<path d="M252.2 81.4 C236.6 72.5 213.4 81.7 197.4 89.6 C181.4 97.6 170.6 114.0 156.0 129.0 C141.4 144.1 124.6 173.3 110.0 180.0" pathLength="1" class="draw s3" style="stroke:#6b7686;stroke-width:9"/>
<path d="M252.2 81.4 C236.6 72.5 213.4 81.7 197.4 89.6 C181.4 97.6 170.6 114.0 156.0 129.0 C141.4 144.1 124.6 173.3 110.0 180.0" pathLength="1" class="draw s3" style="stroke:#ffffff;stroke-width:5"/>
<line x1="108.2" y1="311.2" x2="111.8" y2="324.8" class="aux thick"/>
<text x="128" y="334" class="num" text-anchor="middle">0</text>
<line x1="195.1" y1="301.5" x2="202.8" y2="313.1" class="aux thick s1"/>
<text x="205" y="329" class="num s1" text-anchor="middle">1</text>
<line x1="229.1" y1="221.4" x2="238.9" y2="231.5" class="aux thick s1"/>
<text x="252" y="240" class="num s1" text-anchor="middle">2</text>
<line x1="283.7" y1="159.3" x2="297.5" y2="161.7" class="aux thick s1"/>
<text x="311" y="166" class="num s1" text-anchor="middle">3</text>
<line x1="248.7" y1="87.5" x2="255.6" y2="75.3" class="aux thick s1"/>
<text x="260" y="69" class="num s1" text-anchor="middle">4</text>
<line x1="176.5" y1="116.7" x2="166.0" y2="107.4" class="aux thick s3"/>
<text x="163" y="99" class="num s3" text-anchor="middle">5</text>
<line x1="112.9" y1="186.4" x2="107.1" y2="173.6" class="aux thick s3"/>
<text x="96" y="202" class="num s3" text-anchor="middle">6</text>
<line x1="46.7" y1="126.4" x2="60.6" y2="124.7" class="aux thick"/>
<text x="36" y="131" class="num" text-anchor="middle">7</text>
<line x1="110.0" y1="318.0" x2="252.2" y2="81.4" class="draw thick hl arrow s2" pathLength="1"/>
<line x1="153.1" y1="236.6" x2="161.7" y2="241.7" class="aux s2"/>
<line x1="200.5" y1="157.7" x2="209.1" y2="162.9" class="aux s2"/>
<line x1="110.0" y1="318.0" x2="110.0" y2="180.0" class="draw thick sC arrow s4" pathLength="1"/>
<line x1="105.0" y1="226.0" x2="115.0" y2="226.0" class="aux s4"/>
<text x="94" y="312" class="lbl b" text-anchor="end">A</text>
<text x="256" y="115" class="lbl b tB s2" text-anchor="start">B</text>
<text x="124" y="206" class="lbl b tC s4" text-anchor="start">C</text>
<text x="198" y="194" class="num b tB s2" text-anchor="start">3 km</text>
<text x="102" y="262" class="num b tC s4" text-anchor="end">1.5 km</text>
<circle cx="110" cy="318" r="6" class="fillBlue"><animateMotion path="M0.0 0.0 C13.1 -3.5 42.4 6.4 60.2 1.8 C78.0 -2.8 96.6 -12.7 106.7 -27.6 C116.7 -42.5 111.3 -72.8 120.6 -87.4 C129.9 -102.0 152.3 -100.4 162.3 -115.0 C172.4 -129.6 184.2 -154.5 180.9 -174.8 C177.5 -195.1 157.7 -227.7 142.2 -236.6 C126.6 -245.5 103.4 -236.3 87.4 -228.4 C71.4 -220.4 60.6 -204.0 46.0 -189.0 C31.4 -173.9 14.6 -144.7 0.0 -138.0" dur="9s" repeatCount="indefinite"/></circle>
<rect x="326" y="60" width="182" height="86" rx="8" class="fillB sB s2"/>
<text x="417" y="84" class="bn b tB s2" text-anchor="middle">A থেকে B</text>
<text x="417" y="108" class="bn s2" text-anchor="middle">দূরত্ব (পথ ধরে) 4 km</text>
<text x="417" y="130" class="bn s2" text-anchor="middle">সরণ (সোজা তির) 3 km</text>
<rect x="326" y="170" width="182" height="86" rx="8" class="fillC sC s4"/>
<text x="417" y="194" class="bn b tC s4" text-anchor="middle">A থেকে C</text>
<text x="417" y="218" class="bn s4" text-anchor="middle">দূরত্ব (পথ ধরে) 6 km</text>
<text x="417" y="240" class="bn s4" text-anchor="middle">সরণ (সোজা তির) 1.5 km</text>
<text x="417" y="300" class="bn small" text-anchor="middle">দাগের সংখ্যা: A থেকে</text>
<text x="417" y="318" class="bn small" text-anchor="middle">রাস্তা ধরে দূরত্ব (km)</text>
</svg>
:::

::: steps ছবিটি পড়ার ধাপ
1. **$A$ থেকে $B$, পথ ধরে:** রাস্তার দাগ $0$ থেকে $4$ পর্যন্ত। দূরত্ব $4\,\mathrm{km}$। দিক বলার দরকার নেই।
2. **$A$ থেকে $B$, সোজা তির:** সরণ $\overrightarrow{AB}$, মান $3\,\mathrm{km}$, দিক $A$ থেকে $B$-এর দিকে।
3. **আরও $2\,\mathrm{km}$ চলে $C$:** মোট দূরত্ব $4+2=6\,\mathrm{km}$।
4. **$A$ থেকে $C$, সোজা তির:** সরণ $\overrightarrow{AC}$, মান মাত্র $1.5\,\mathrm{km}$, দিক $A$ থেকে $C$-এর দিকে।
:::

::: fig চিত্র: দূরত্ব বাড়লেও সরণ কমতে পারে
<svg viewBox="0 0 480 186" width="440" class="anim">
<text x="52" y="58" class="num b" text-anchor="middle">A → B</text>
<rect x="100" y="20" width="208" height="26" class="fillA sA s1"/>
<rect x="100" y="54" width="156" height="26" class="fillB sB s2"/>
<text x="110" y="38" class="bn small tA s1" text-anchor="start">দূরত্ব</text>
<text x="110" y="72" class="bn small tB s2" text-anchor="start">সরণ</text>
<text x="316" y="38" class="num b tA s1" text-anchor="start">4 km</text>
<text x="264" y="72" class="num b tB s2" text-anchor="start">3 km</text>
<text x="52" y="146" class="num b" text-anchor="middle">A → C</text>
<rect x="100" y="108" width="312" height="26" class="fillA sA s3"/>
<rect x="100" y="142" width="78" height="26" class="fillB sB s4"/>
<text x="110" y="126" class="bn small tA s3" text-anchor="start">দূরত্ব</text>
<text x="110" y="160" class="bn small tB s4" text-anchor="start">সরণ</text>
<text x="420" y="126" class="num b tA s3" text-anchor="start">6 km</text>
<text x="186" y="160" class="num b tB s4" text-anchor="start">1.5 km</text>
<line x1="100.0" y1="10.0" x2="100.0" y2="178.0" class="axis"/>
</svg>
:::

::: warn বেশি পথ মানেই বেশি সরণ নয়
$B$ পার হয়ে $C$-তে পৌঁছাতে $A$ থেকে অতিক্রান্ত মোট দূরত্ব $4\,\mathrm{km}$ থেকে বেড়ে $6\,\mathrm{km}$ হলো, অথচ $A$ থেকে সরণের মান $3\,\mathrm{km}$ থেকে কমে $1.5\,\mathrm{km}$ হলো। চলতে থাকলে দূরত্ব কখনো কমে না, কিন্তু সরণ বাড়তে, কমতে, এমনকি শূন্যও হতে পারে।
:::

#### উল্টো পথে সরণ

$A$ থেকে $B$ পর্যন্ত রাস্তা $4\,\mathrm{km}$, $B$ থেকে $A$ পর্যন্তও $4\,\mathrm{km}$। দূরত্ব দুটি সমান। সরণ দুটির মানও সমান, $3\,\mathrm{km}$, কিন্তু দিক বিপরীত। তাই সরণ দুটি সমান নয়, একটি অন্যটির ঋণাত্মক।

::: fig চিত্র: $\overrightarrow{AB}$ ও $\overrightarrow{BA}$ বিপরীত সরণ
<svg viewBox="0 0 420 130" width="400" class="anim">
<circle cx="60.0" cy="45.0" r="4" class="dot"/>
<circle cx="360.0" cy="45.0" r="4" class="dot"/>
<text x="42" y="50" class="lbl b" text-anchor="middle">A</text>
<text x="378" y="50" class="lbl b" text-anchor="middle">B</text>
<line x1="66.0" y1="45.0" x2="354.0" y2="45.0" class="draw thick hl arrow s1" pathLength="1"/>
<text x="210" y="33" class="bn tB s1" text-anchor="middle">A থেকে B: সরণ 3 km</text>
<circle cx="60.0" cy="95.0" r="4" class="dot"/>
<circle cx="360.0" cy="95.0" r="4" class="dot"/>
<text x="42" y="100" class="lbl b" text-anchor="middle">A</text>
<text x="378" y="100" class="lbl b" text-anchor="middle">B</text>
<line x1="354.0" y1="95.0" x2="66.0" y2="95.0" class="draw thick sD arrow s2" pathLength="1"/>
<text x="210" y="118" class="bn tD s2" text-anchor="middle">B থেকে A: সরণ 3 km, উল্টো দিকে</text>
</svg>
:::

::: formula বিপরীত সরণ ও মাত্রা
$$\overrightarrow{AB}=-\overrightarrow{BA}$$

$$[\text{সরণ}]=\mathbf{L}\ (\text{ভেক্টর}) \qquad [\text{দূরত্ব}]=\mathrm{L}\ (\text{স্কেলার})$$

দুটোরই মাত্রা দৈর্ঘ্যের মাত্রা এবং একক মিটার ($\mathrm{m}$)।
:::

::: compare দূরত্ব বনাম সরণ
| বৈশিষ্ট্য | দূরত্ব | সরণ |
|---|---|---|
| অর্থ | অতিক্রান্ত পথের মোট দৈর্ঘ্য | শুরু ও শেষ অবস্থানের পার্থক্য |
| রাশির ধরন | স্কেলার | ভেক্টর |
| পথের উপর নির্ভরতা | কোন পথে চলা হলো তার উপর নির্ভর করে | শুধু শুরু ও শেষ বিন্দুর উপর নির্ভর করে |
| মানের তুলনা | সরণের মানের সমান বা বেশি | দূরত্বের সমান বা কম |
| শুরুর বিন্দুতে ফিরে এলে | শূন্য নয় | শূন্য |
| $A\to B$ ও $B\to A$ (একই পথে) | সমান | বিপরীত: $\overrightarrow{AB}=-\overrightarrow{BA}$ |
| মাত্রা ও একক | $\mathrm{L}$, মিটার | $\mathbf{L}$, মিটার |
:::

::: tip কখন দূরত্ব ও সরণের মান সমান?
একই দিকে সোজা পথে চললে দুটির মান সমান। পথ একটু বাঁকলেই বা পিছনে ফিরলেই দূরত্ব বড় হয়ে যায়।
:::

::: example বাড়তি উদাহরণ: সমকোণে বাঁক নেওয়া পথ
রিমি $P$ বিন্দু থেকে পূর্ব দিকে $300\,\mathrm{m}$ হেঁটে $Q$ বিন্দুতে এল। সেখান থেকে উত্তর দিকে $400\,\mathrm{m}$ হেঁটে $R$ বিন্দুতে পৌঁছাল। তার অতিক্রান্ত দূরত্ব ও সরণের মান কত?

::: sol
**দেওয়া আছে:** $PQ=300\,\mathrm{m}$ (পূর্ব), $QR=400\,\mathrm{m}$ (উত্তর), $\angle PQR=90^\circ$

**নির্ণেয়:** দূরত্ব এবং সরণের মান $PR$

::: fig চিত্র: রিমির পথ ও সরণ
<svg viewBox="0 0 400 290" width="340" class="anim">
<circle cx="90.0" cy="240.0" r="4" class="dot"/>
<line x1="90.0" y1="240.0" x2="236.0" y2="240.0" class="draw thick sA arrow s1" pathLength="1"/>
<line x1="240.0" y1="240.0" x2="240.0" y2="44.0" class="draw thick sA arrow s2" pathLength="1"/>
<path d="M216 240 v-24 h24" class="thin s2"/>
<line x1="90.0" y1="240.0" x2="237.0" y2="44.0" class="draw thick hl arrow s3" pathLength="1"/>
<text x="76" y="246" class="lbl b" text-anchor="middle">P</text>
<text x="254" y="256" class="lbl b s1" text-anchor="start">Q</text>
<text x="240" y="32" class="lbl b s2" text-anchor="middle">R</text>
<text x="165" y="262" class="bn tA s1" text-anchor="middle">300 m (পূর্ব)</text>
<text x="252" y="146" class="bn tA s2" text-anchor="start">400 m (উত্তর)</text>
<text x="150" y="140" class="bn b tB s3" text-anchor="end">সরণ 500 m</text>
<line x1="350.0" y1="90.0" x2="350.0" y2="50.0" class="thin arrow"/>
<text x="350" y="40" class="bn small" text-anchor="middle">উত্তর</text>
<line x1="350.0" y1="90.0" x2="384.0" y2="90.0" class="thin arrow"/>
<text x="372" y="108" class="bn small" text-anchor="middle">পূর্ব</text>
</svg>
:::

**দূরত্ব:** পথের দুই অংশ যোগ করি।

$$PQ+QR = 300\,\mathrm{m}+400\,\mathrm{m}=700\,\mathrm{m}$$

**সরণ:** পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
PR &= \sqrt{PQ^2+QR^2} \\
&= \sqrt{(300\,\mathrm{m})^2+(400\,\mathrm{m})^2} \\
&= \sqrt{250000\,\mathrm{m^2}} \\
&= 500\,\mathrm{m}
\end{aligned}$$

**উত্তর:** দূরত্ব $700\,\mathrm{m}$; সরণের মান $500\,\mathrm{m}$, দিক $P$ থেকে $R$-এর দিকে (পূর্ব দিক থেকে প্রায় $53^\circ$ উত্তরে)।
:::
:::
