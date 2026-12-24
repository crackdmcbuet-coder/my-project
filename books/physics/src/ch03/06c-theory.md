### ঘর্ষণহীন তলে পাথর ঠেলা

::: example উদাহরণ (a) (পাঠ্যবই পৃষ্ঠা ৮৭)
তুমি সম্পূর্ণ ঘর্ষণহীন একটি সমতলে দাঁড়িয়ে আছ। তোমার ভর $50\,\mathrm{kg}$, সামনে $100\,\mathrm{kg}$ ভরের একটি পাথর। তুমি ঠিক করলে $50\,\mathrm{N}$ বলে ধাক্কা দিয়ে পাথরটিকে এক মাথা থেকে অন্য মাথায় নিয়ে যাবে। $10\,\mathrm{s}$ পরে পাথরটির বেগ কত হবে?

::: sol
::: fig চিত্র ৩.১৪ (নতুন করে আঁকা): মানুষ পাথরকে ঠেলে, পাথরও মানুষকে ঠেলে
<svg viewBox="0 0 520 300" width="520" class="anim">
<rect x="10" y="215" width="500" height="8" class="fillN nostroke"/>
<line x1="10" y1="215" x2="510" y2="215"/>
<g><animateTransform attributeName="transform" type="translate" values="0 0;0 0;-2.50 0;-10.00 0;-22.50 0;-40 0;-40 0" keyTimes="0;0.3;0.4;0.5;0.6;0.7;1" dur="6s" repeatCount="indefinite"/><polyline points="150.0,153.0 173.0,181.0 161.0,209.0" style="fill:none;stroke:#335c8d;stroke-width:13;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="161.0,211.0 175.0,211.0" style="fill:none;stroke:#3a3a3a;stroke-width:8;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="150.0,153.0 127.0,179.0 99.0,208.0" style="fill:none;stroke:#3f6fa8;stroke-width:13;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="99.0,210.0 112.0,211.0" style="fill:none;stroke:#3a3a3a;stroke-width:8;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="181.0,112.0 152.0,149.0" style="fill:none;stroke:#2f8f5b;stroke-width:24;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="185.0,111.0 215.0,117.0 245.0,115.0" style="fill:none;stroke:#e3a877;stroke-width:8;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="201" cy="87" r="15" style="fill:#e3a877;stroke:#8a5a37"/>
<path d="M 186 87 A 15 15 0 0 1 213.0 78.0 Q 201 81.8 186 87" style="fill:#3b2a20;stroke:none"/>
<g class="s1">
<text x="150" y="40" class="bn b" text-anchor="middle">তোমার ভর 50 kg</text>
</g><g class="s2">
<line x1="165" y1="85" x2="95" y2="85" class="arrow thick sA"/>
<text x="100" y="72" class="num tA" text-anchor="middle">50 N</text>
</g></g>
<g><animateTransform attributeName="transform" type="translate" values="0 0;0 0;1.25 0;5.00 0;11.25 0;20 0;20 0" keyTimes="0;0.3;0.4;0.5;0.6;0.7;1" dur="6s" repeatCount="indefinite"/><path d="M 248.0 115.0 C 259.0 75.0 307.0 67.0 333.0 97.0 C 361.0 131.0 353.0 193.0 329.0 214.0 L 271.0 214.0 C 241.0 191.0 239.0 149.0 248.0 115.0 Z" style="fill:#d9c4ad;stroke:#8d7358"/>
<path d="M 273.0 103.0 Q 289.0 93.0 303.0 101.0 M 311.0 175.0 Q 325.0 167.0 333.0 153.0" class="thin" style="stroke:#a58c70;fill:none"/>
<g class="s1">
<text x="320" y="40" class="bn b" text-anchor="middle">পাথরের ভর 100 kg</text>
</g><g class="s2">
<line x1="355" y1="115" x2="425" y2="115" class="arrow thick sB"/>
<text x="395" y="103" class="num tB" text-anchor="middle">50 N</text>
</g></g>
<g class="s3">
<line x1="155" y1="258" x2="65" y2="258" class="arrow thick sC"/>
<text x="110" y="248" class="num tC" text-anchor="middle">1 m/s²</text>
<text x="110" y="282" class="bn tC" text-anchor="middle">তোমার ত্বরণ</text>
</g>
<g class="s3">
<line x1="330" y1="258" x2="375" y2="258" class="arrow thick sC"/>
<text x="352" y="248" class="num tC" text-anchor="middle">0.5 m/s²</text>
<text x="352" y="282" class="bn tC" text-anchor="middle">পাথরের ত্বরণ</text>
</g>
</svg>
:::

**দেওয়া আছে:** তোমার ভর $m_1 = 50\,\mathrm{kg}$, পাথরের ভর $m_2 = 100\,\mathrm{kg}$, বল $F = 50\,\mathrm{N}$

**নির্ণেয়:** দুজনের ত্বরণ, এবং $10\,\mathrm{s}$ পরে পাথরের বেগ (আদৌ এভাবে পাওয়া যাবে কি না)

**সূত্র:** তৃতীয় সূত্র এবং $a = \dfrac{F}{m}$

তুমি পাথরকে $50\,\mathrm{N}$ বলে ডানে ঠেললে পাথরও তোমাকে $50\,\mathrm{N}$ বলে বামে ঠেলবে।

পাথরের ত্বরণ (ডান দিকে):

$$a_2 = \frac{F}{m_2} = \frac{50}{100}\,\mathrm{m/s^2} = 0.5\,\mathrm{m/s^2}$$

তোমার ত্বরণ (বাম দিকে):

$$a_1 = \frac{F}{m_1} = \frac{50}{50}\,\mathrm{m/s^2} = 1\,\mathrm{m/s^2}$$

দুজন দুদিকে সরতে থাকায় মাঝখানে ফাঁক তৈরি হয়, হাত আর পাথরে পৌঁছায় না। তাই **টানা $10\,\mathrm{s}$ ধাক্কা দেওয়া সম্ভব নয়**, পাথরকে ঠেলতে ঠেলতে নিয়ে যাওয়াও সম্ভব নয়। তবে একবার নড়ে গেলে ঘর্ষণ না থাকায় পাথর নিজেই সরে অন্য প্রান্তে পৌঁছাবে। তুমি পৌঁছাবে উল্টো দিকের প্রান্তে, আরো আগে।

**উত্তর:** পাথরের ত্বরণ $0.5\,\mathrm{m/s^2}$ ডানে, তোমার $1\,\mathrm{m/s^2}$ বামে; $10\,\mathrm{s}$ ধরে ধাক্কা দেওয়া যায় না বলে $10\,\mathrm{s}$ ধাক্কার পরের বেগ বের করার প্রশ্নই ওঠে না।
:::
:::

::: warn ফাঁদ: সরাসরি $v = at$ বসিয়ে দেওয়া
$v = 0.5\times10 = 5\,\mathrm{m/s}$ লিখলে ধরে নেওয়া হয় যে $10\,\mathrm{s}$ ধরে বল কাজ করেছে। বাস্তবে হাত ছুটে গেলেই বল শূন্য, ত্বরণও শূন্য। আগে ভাবো: **বল কতক্ষণ কাজ করছে?**

পাঠ্যবইয়ে “তোমার ওজন $50\,\mathrm{kg}$” লেখা আছে; $\mathrm{kg}$ ভরের একক, তাই এখানে $50\,\mathrm{kg}$ হলো তোমার ভর।
:::

::: example উদাহরণ (b) (পাঠ্যবই পৃষ্ঠা ৮৮)
ওপরের উদাহরণে ধরা যাক তুমি পাথরটিকে $2\,\mathrm{s}$ ধাক্কা দিতে পেরেছ। তখন কী হবে?

::: sol
**দেওয়া আছে:** $u = 0$, $t = 2\,\mathrm{s}$, পাথরের ত্বরণ $0.5\,\mathrm{m/s^2}$, তোমার ত্বরণ $1\,\mathrm{m/s^2}$

**নির্ণেয়:** $2\,\mathrm{s}$ শেষে দুজনের বেগ ও তার পরের গতি

**সূত্র:** $v = u + at$

পাথরের বেগ (ডানে):

$$v = 0 + 0.5\times 2 = 1\,\mathrm{m/s}$$

তোমার বেগ (বামে):

$$v = 0 + 1\times 2 = 2\,\mathrm{m/s}$$

$2\,\mathrm{s}$ পরে আর কোনো অনুভূমিক বল নেই, তাই প্রথম সূত্র অনুযায়ী দুজনই সমবেগে চলতে থাকবে।

**উত্তর:** পাথর $1\,\mathrm{m/s}$ সমবেগে ডানে এবং তুমি $2\,\mathrm{m/s}$ সমবেগে বামে (পেছনে) সরে যেতে থাকবে।
:::
:::

::: fig চিত্র: মানুষ ও পাথরের বেগ-সময় লেখ (দুজনের দিক বিপরীত; লেখে শুধু বেগের মান দেখানো হয়েছে)
<svg viewBox="0 0 470 295" width="470" class="anim">
<line x1="130" y1="48.0" x2="130" y2="240" class="grid"/>
<line x1="190" y1="48.0" x2="190" y2="240" class="grid"/>
<line x1="250" y1="48.0" x2="250" y2="240" class="grid"/>
<line x1="310" y1="48.0" x2="310" y2="240" class="grid"/>
<line x1="370" y1="48.0" x2="370" y2="240" class="grid"/>
<line x1="430" y1="48.0" x2="430" y2="240" class="grid"/>
<line x1="70" y1="200.0" x2="430" y2="200.0" class="grid"/>
<line x1="70" y1="160" x2="430" y2="160" class="grid"/>
<line x1="70" y1="120.0" x2="430" y2="120.0" class="grid"/>
<line x1="70" y1="80" x2="430" y2="80" class="grid"/>
<line x1="70" y1="240" x2="455" y2="240" class="axis arrow"/>
<line x1="70" y1="240" x2="70" y2="32.0" class="axis arrow"/>
<text x="70" y="258" class="num" text-anchor="middle">0</text>
<text x="130" y="258" class="num" text-anchor="middle">1</text>
<text x="190" y="258" class="num" text-anchor="middle">2</text>
<text x="250" y="258" class="num" text-anchor="middle">3</text>
<text x="310" y="258" class="num" text-anchor="middle">4</text>
<text x="370" y="258" class="num" text-anchor="middle">5</text>
<text x="430" y="258" class="num" text-anchor="middle">6</text>
<text x="62" y="205.0" class="num" text-anchor="end">0.5</text>
<text x="62" y="165.0" class="num" text-anchor="end">1</text>
<text x="62" y="125.0" class="num" text-anchor="end">1.5</text>
<text x="62" y="85.0" class="num" text-anchor="end">2</text>
<text x="250" y="284" class="bn" text-anchor="middle">সময় (s)</text>
<text x="80" y="40.0" class="bn" text-anchor="start">বেগের মান (m/s)</text>
<line x1="70" y1="240" x2="190" y2="80" pathLength="1" class="draw s1 thick sA"/>
<line x1="70" y1="240" x2="190" y2="160" pathLength="1" class="draw s2 thick sB"/>
<g class="s3">
<line x1="190" y1="240" x2="190" y2="80" class="dash"/>
<circle cx="190" cy="80" r="3.5" class="dot"/><circle cx="190" cy="160" r="3.5" class="dot"/>
</g>
<line x1="190" y1="80" x2="430" y2="80" pathLength="1" class="draw s4 thick sA"/>
<line x1="190" y1="160" x2="430" y2="160" pathLength="1" class="draw s5 thick sB"/>
<g class="s4">
<text x="315" y="71" class="bn tA" text-anchor="middle">মানুষ (বামে): 2 m/s</text>
</g>
<g class="s5">
<text x="315" y="151" class="bn tB" text-anchor="middle">পাথর (ডানে): 1 m/s</text>
</g>
<g class="s3">
<text x="198" y="224.0" class="bn small" text-anchor="start">2 s-এ ধাক্কা শেষ</text>
</g>
</svg>
:::

লেখের ঢাল হলো ত্বরণ। প্রথম $2\,\mathrm{s}$ মানুষের রেখা বেশি খাড়া ($1\,\mathrm{m/s^2}$), পাথরের কম ($0.5\,\mathrm{m/s^2}$)। এরপর দুটি রেখাই অনুভূমিক, অর্থাৎ ত্বরণ শূন্য।

এই $2\,\mathrm{s}$-এ কে কতটা সরে? $s = \dfrac12at^2$ থেকে পাথর $\dfrac12\times0.5\times2^2 = 1\,\mathrm{m}$ এবং তুমি $\dfrac12\times1\times2^2 = 2\,\mathrm{m}$। অর্থাৎ মাঝে $3\,\mathrm{m}$ ফাঁক! হাত এত লম্বা নয়, তাই $2\,\mathrm{s}$ ধাক্কাও আসলে শুধু “ধরে নেওয়া”।

::: fig চিত্র: $0$, $1$ ও $2\,\mathrm{s}$ সময়ে মানুষ ও পাথরের অবস্থান (স্কেল অনুযায়ী)
<svg viewBox="0 0 500 340" width="500" class="anim">
<line x1="60" y1="20" x2="60" y2="290" class="grid"/>
<line x1="130" y1="20" x2="130" y2="290" class="grid"/>
<line x1="200" y1="20" x2="200" y2="290" class="grid"/>
<line x1="270" y1="20" x2="270" y2="290" class="grid"/>
<line x1="340" y1="20" x2="340" y2="290" class="grid"/>
<line x1="410" y1="20" x2="410" y2="290" class="grid"/>
<text x="60" y="310" class="num" text-anchor="middle">−3</text>
<text x="130" y="310" class="num" text-anchor="middle">−2</text>
<text x="200" y="310" class="num" text-anchor="middle">−1</text>
<text x="270" y="310" class="num" text-anchor="middle">0</text>
<text x="340" y="310" class="num" text-anchor="middle">1</text>
<text x="410" y="310" class="num" text-anchor="middle">2</text>
<text x="235.0" y="332" class="bn" text-anchor="middle">শুরুর স্পর্শবিন্দু থেকে দূরত্ব (m)</text>
<g class="s1">
<rect x="50" y="90" width="430" height="8" class="fillN nostroke"/>
<line x1="50" y1="90" x2="480" y2="90"/>
<text x="6" y="70" class="num" text-anchor="start">t = 0 s</text>
<polyline points="230.1,64.0 239.8,75.7 234.7,87.5" style="fill:none;stroke:#335c8d;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="234.7,88.3 240.6,88.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="230.1,64.0 220.4,74.9 208.7,87.1" style="fill:none;stroke:#3f6fa8;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="208.7,87.9 214.1,88.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="243.1,46.7 230.9,62.3" style="fill:none;stroke:#2f8f5b;stroke-width:10.08;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="244.8,46.3 257.4,48.8 270.0,48.0" style="fill:none;stroke:#e3a877;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="251.5" cy="36.2" r="6.3" style="fill:#e3a877;stroke:#8a5a37"/>
<path d="M 245.2 36.2 A 6.3 6.3 0 0 1 256.5 32.4 Q 251.5 34.0 245.2 36.2" style="fill:#3b2a20;stroke:none"/>
<path d="M 271.3 48.0 C 275.9 31.2 296.0 27.8 307.0 40.4 C 318.7 54.7 315.4 80.8 305.3 89.6 L 280.9 89.6 C 268.3 79.9 267.5 62.3 271.3 48.0 Z" style="fill:#d9c4ad;stroke:#8d7358"/>
<path d="M 281.8 43.0 Q 288.5 38.8 294.4 42.1 M 297.7 73.2 Q 303.6 69.8 307.0 64.0" class="thin" style="stroke:#a58c70;fill:none"/>
</g>
<g class="s2">
<rect x="50" y="180" width="430" height="8" class="fillN nostroke"/>
<line x1="50" y1="180" x2="480" y2="180"/>
<text x="6" y="160" class="num" text-anchor="start">t = 1 s</text>
<polyline points="195.1,154.0 204.8,165.7 199.7,177.5" style="fill:none;stroke:#335c8d;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="199.7,178.3 205.6,178.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="195.1,154.0 185.4,164.9 173.7,177.1" style="fill:none;stroke:#3f6fa8;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="173.7,177.9 179.1,178.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="208.1,136.7 195.9,152.3" style="fill:none;stroke:#2f8f5b;stroke-width:10.08;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="209.8,136.3 222.4,138.8 235.0,138.0" style="fill:none;stroke:#e3a877;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="216.5" cy="126.2" r="6.3" style="fill:#e3a877;stroke:#8a5a37"/>
<path d="M 210.2 126.2 A 6.3 6.3 0 0 1 221.5 122.4 Q 216.5 124.0 210.2 126.2" style="fill:#3b2a20;stroke:none"/>
<path d="M 288.8 138.0 C 293.4 121.2 313.5 117.8 324.5 130.4 C 336.2 144.7 332.9 170.8 322.8 179.6 L 298.4 179.6 C 285.8 169.9 285.0 152.3 288.8 138.0 Z" style="fill:#d9c4ad;stroke:#8d7358"/>
<path d="M 299.3 133.0 Q 306.0 128.8 311.9 132.1 M 315.2 163.2 Q 321.1 159.8 324.5 154.0" class="thin" style="stroke:#a58c70;fill:none"/>
<line x1="238.0" y1="166" x2="286.5" y2="166" class="arrow2 sR"/>
<text x="262" y="205" class="bn tR small" text-anchor="middle">0.75 m ফাঁক</text>
</g>
<g class="s3">
<rect x="50" y="270" width="430" height="8" class="fillN nostroke"/>
<line x1="50" y1="270" x2="480" y2="270"/>
<text x="6" y="250" class="num" text-anchor="start">t = 2 s</text>
<polyline points="90.1,244.0 99.8,255.7 94.7,267.5" style="fill:none;stroke:#335c8d;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="94.7,268.3 100.6,268.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="90.1,244.0 80.4,254.9 68.7,267.1" style="fill:none;stroke:#3f6fa8;stroke-width:5.46;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="68.7,267.9 74.1,268.3" style="fill:none;stroke:#3a3a3a;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="103.1,226.7 90.9,242.3" style="fill:none;stroke:#2f8f5b;stroke-width:10.08;stroke-linecap:round;stroke-linejoin:round"/>
<polyline points="104.8,226.3 117.4,228.8 130.0,228.0" style="fill:none;stroke:#e3a877;stroke-width:3.36;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="111.5" cy="216.2" r="6.3" style="fill:#e3a877;stroke:#8a5a37"/>
<path d="M 105.2 216.2 A 6.3 6.3 0 0 1 116.5 212.4 Q 111.5 214.0 105.2 216.2" style="fill:#3b2a20;stroke:none"/>
<path d="M 341.3 228.0 C 345.9 211.2 366.0 207.8 377.0 220.4 C 388.7 234.7 385.4 260.8 375.3 269.6 L 350.9 269.6 C 338.3 259.9 337.5 242.3 341.3 228.0 Z" style="fill:#d9c4ad;stroke:#8d7358"/>
<path d="M 351.8 223.0 Q 358.5 218.8 364.4 222.1 M 367.7 253.2 Q 373.6 249.8 377.0 244.0" class="thin" style="stroke:#a58c70;fill:none"/>
<line x1="133" y1="256" x2="337" y2="256" class="arrow2 sR"/>
<text x="235.0" y="250" class="bn tR small" text-anchor="middle">3 m ফাঁক</text>
</g>
</svg>
:::

::: tip ভরবেগ দিয়ে উত্তর যাচাই
শুরুতে মোট ভরবেগ শূন্য ছিল, পরেও শূন্য থাকবে। ডানদিক ধনাত্মক ধরলে: $100\times1 + 50\times(-2) = 0$। মিলে গেছে! ঘর্ষণহীন তলে দুজন পরস্পরকে ঠেললে **যার ভর অর্ধেক, তার বেগ দ্বিগুণ**।
:::

::: example বাড়তি উদাহরণ ২
ঘর্ষণহীন বরফের ওপর $40\,\mathrm{kg}$ ভরের মিতা ও $60\,\mathrm{kg}$ ভরের রনি মুখোমুখি স্থির দাঁড়িয়ে। মিতা রনিকে $120\,\mathrm{N}$ বলে $0.5\,\mathrm{s}$ ধাক্কা দিল। কার ত্বরণ ও বেগ কত হবে?

::: sol
**দেওয়া আছে:** $m_1 = 40\,\mathrm{kg}$, $m_2 = 60\,\mathrm{kg}$, $F = 120\,\mathrm{N}$, $t = 0.5\,\mathrm{s}$, $u = 0$

**নির্ণেয়:** দুজনের ত্বরণ ও বেগ

**সূত্র:** $a = \dfrac{F}{m}$, $v = u + at$; তৃতীয় সূত্রে দুজনের ওপরই বল $120\,\mathrm{N}$

মিতা:

$$\begin{aligned}
a_1 &= \frac{120}{40} = 3\,\mathrm{m/s^2} \\
v_1 &= 0 + 3\times0.5 = 1.5\,\mathrm{m/s}
\end{aligned}$$

রনি:

$$\begin{aligned}
a_2 &= \frac{120}{60} = 2\,\mathrm{m/s^2} \\
v_2 &= 0 + 2\times0.5 = 1\,\mathrm{m/s}
\end{aligned}$$

যাচাই: $40\times1.5 = 60\times1 = 60\,\mathrm{kg\,m/s}$, দুদিকে সমান ভরবেগ।

**উত্তর:** মিতার ত্বরণ $3\,\mathrm{m/s^2}$, বেগ $1.5\,\mathrm{m/s}$; রনির ত্বরণ $2\,\mathrm{m/s^2}$, বেগ $1\,\mathrm{m/s}$; দিক পরস্পর বিপরীত। ধাক্কা মিতা দিলেও সরে দুজনেই।
:::
:::

