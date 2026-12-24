## ১০.৩ দূরত্ব, সরণ, দ্রুতি ও বেগ

গতি কত রকম, তা জানা হলো। এবার গতি **মাপতে** শিখব। কতটা পথ গেলে, শুরু থেকে কত দূরে পৌঁছালে, কত তাড়াতাড়ি গেলে আর কোন দিকে গেলে — এই চারটি প্রশ্নের উত্তরই এই অংশের চারটি রাশি।

::: cards চারটি প্রশ্ন, চারটি রাশি
- **দূরত্ব (distance)**
  মোট কতটা পথ চলা হলো?
- **সরণ (displacement)**
  শুরু থেকে শেষ পর্যন্ত সোজাসুজি কতটা, আর কোন দিকে?
- **দ্রুতি (speed)**
  একক সময়ে কতটা পথ চলা হলো?
- **বেগ (velocity)**
  নির্দিষ্ট দিকে দ্রুতি কত?
:::

### দূরত্ব ও সরণ (পাঠ-৯)

::: concept আঁকাবাঁকা পথ, সোজা তীর
তোমার বাড়ি থেকে স্কুলের রাস্তা হয়তো এঁকেবেঁকে গেছে। হেঁটে গেলে তোমাকে সেই পুরো বাঁকা পথটাই পার হতে হয়। এই পুরো পথের দৈর্ঘ্য হলো **দূরত্ব**।

এবার ভাবো, একটি পাখি তোমার বাড়ির ছাদ থেকে সোজা উড়ে স্কুলের ছাদে গেল। পাখির সেই সোজা পথটির মতো, শুরু থেকে শেষ পর্যন্ত সোজা মাপটাই হলো **সরণ**।
:::

::: fig চিত্র: একই যাত্রার দূরত্ব (কমলা পথ) ও সরণ (সবুজ তীর)
<svg viewBox="0 0 520 235" width="520" class="anim">
<path d="M80 176 C95 40 190 30 220 100 S300 165 335 90 S430 50 440 176" style="stroke:#ead9c5;stroke-width:16"/>
<path d="M80 176 C95 40 190 30 220 100 S300 165 335 90 S430 50 440 176" pathLength="1" class="draw s2 hl thick"/>
<path d="M38 176 V150 L60 132 L82 150 V176 Z" class="fillY sB s1" transform="translate(-20 14)"/>
<rect x="32" y="172" width="14" height="18" class="fillN sN s1"/>
<g class="s1"><rect x="452" y="146" width="54" height="44" class="fillA sA"/><path d="M448 146 H510 L479 126 Z" class="fillB sB"/><rect x="472" y="170" width="14" height="20" class="fillN sN"/></g>
<line x1="80" y1="176" x2="434" y2="176" class="thick sC arrow s4"/>
<circle cx="80" cy="176" r="4" class="dot"/><circle cx="440" cy="176" r="4" class="dot"/>
<text x="40" y="212" class="bn s1" text-anchor="middle">বাড়ি (শুরু)</text>
<text x="478" y="212" class="bn s1" text-anchor="middle">স্কুল (শেষ)</text>
<text x="258" y="32" class="bn b tB s3" text-anchor="middle">দূরত্ব: পুরো আঁকাবাঁকা পথ</text>
<text x="260" y="200" class="bn b tC s5" text-anchor="middle">সরণ: সোজা তীর</text>
<circle cx="80" cy="176" r="6" class="fillRed nostroke s3"><animateMotion dur="5s" repeatCount="indefinite" path="M0 0 C15 -136 110 -146 140 -76 S220 -11 255 -86 S350 -126 360 0"/></circle>
</svg>
:::

::: formula দূরত্ব (distance)
কোনো বস্তু যেকোনো দিকে চলে মোট যে দৈর্ঘ্যের পথ অতিক্রম করে, তাকে **দূরত্ব** বলে।
:::

::: formula সরণ (displacement)
নির্দিষ্ট দিকে সোজাসুজি অতিক্রান্ত দূরত্বকে **সরণ** বলে। অর্থাৎ বস্তুর প্রথম অবস্থান থেকে শেষ অবস্থান পর্যন্ত সরলরৈখিক দূরত্বই তার সরণ।
:::

#### আনিলার হাঁটা

আনিলা একটি নির্দিষ্ট বিন্দু থেকে $10$ মিটার দক্ষিণে গেল। তারপর উল্টা ঘুরে $4$ মিটার উত্তরে এল। ছবিতে প্রতিটি ধাপ মিলিয়ে দেখো।

::: fig চিত্র: আনিলার দূরত্ব ও সরণ (পাঠ্যবইয়ের চিত্র ১০.১১ অনুসরণে, স্কেলে আঁকা)
<svg viewBox="0 0 520 295" width="520" class="anim">
<rect x="75" y="150" width="380" height="9" class="fillC nostroke"/>
<line x1="75" y1="150" x2="455" y2="150" class="sC"/>
<line x1="105" y1="150" x2="105" y2="159" class="thin"/>
<text x="105" y="174" class="num" text-anchor="middle">0</text>
<line x1="137" y1="150" x2="137" y2="159" class="thin"/>
<text x="137" y="174" class="num" text-anchor="middle">1</text>
<line x1="169" y1="150" x2="169" y2="159" class="thin"/>
<text x="169" y="174" class="num" text-anchor="middle">2</text>
<line x1="201" y1="150" x2="201" y2="159" class="thin"/>
<text x="201" y="174" class="num" text-anchor="middle">3</text>
<line x1="233" y1="150" x2="233" y2="159" class="thin"/>
<text x="233" y="174" class="num" text-anchor="middle">4</text>
<line x1="265" y1="150" x2="265" y2="159" class="thin"/>
<text x="265" y="174" class="num" text-anchor="middle">5</text>
<line x1="297" y1="150" x2="297" y2="159" class="thin"/>
<text x="297" y="174" class="num" text-anchor="middle">6</text>
<line x1="329" y1="150" x2="329" y2="159" class="thin"/>
<text x="329" y="174" class="num" text-anchor="middle">7</text>
<line x1="361" y1="150" x2="361" y2="159" class="thin"/>
<text x="361" y="174" class="num" text-anchor="middle">8</text>
<line x1="393" y1="150" x2="393" y2="159" class="thin"/>
<text x="393" y="174" class="num" text-anchor="middle">9</text>
<line x1="425" y1="150" x2="425" y2="159" class="thin"/>
<text x="425" y="174" class="num" text-anchor="middle">10</text>
<text x="69" y="174" class="bn small" text-anchor="end">মি.</text>
<line x1="223" y1="22" x2="307" y2="22" class="arrow2 sD"/>
<text x="213" y="27" class="bn b tD" text-anchor="end">উত্তর</text>
<text x="317" y="27" class="bn b tD">দক্ষিণ</text>
<line x1="105" y1="180" x2="105" y2="282" class="dash thin sG s1"/>
<line x1="425" y1="180" x2="425" y2="246" class="dash thin sG s3"/>
<line x1="297" y1="180" x2="297" y2="282" class="dash thin sG s5"/>
<g transform="translate(105 150) scale(1 1)" class="s1"><path d="M-4 -22 V-3 H1 M5 -22 V-3 H10" style="stroke:#d9a679;stroke-width:4"/><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L12 -20 H-12 Z" style="fill:#5b8def;stroke:#33415c;stroke-width:1"/><path d="M-5 -47 L-11 -30 M5 -47 L12 -32" style="stroke:#d9a679;stroke-width:3.5"/><path d="M-9 -60 C-14 -52 -13 -44 -9 -42 C-6 -48 -6 -56 -6 -60 Z" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="105" y="68" class="bn b s1" text-anchor="middle">শুরু</text>
<line x1="105" y1="208" x2="425" y2="208" class="hl thick arrow s2"/>
<text x="201" y="201" class="bn tB s2" text-anchor="middle">প্রথমে 10 মি.</text>
<g transform="translate(425 150) scale(-1 1)" class="s3"><path d="M-4 -22 V-3 H1 M5 -22 V-3 H10" style="stroke:#d9a679;stroke-width:4"/><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L12 -20 H-12 Z" style="fill:#5b8def;stroke:#33415c;stroke-width:1"/><path d="M-5 -47 L-11 -30 M5 -47 L12 -32" style="stroke:#d9a679;stroke-width:3.5"/><path d="M-9 -60 C-14 -52 -13 -44 -9 -42 C-6 -48 -6 -56 -6 -60 Z" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="425" y="68" class="bn s3" text-anchor="middle">ঘুরল</text>
<line x1="425" y1="240" x2="297" y2="240" class="aux thick arrow s4"/>
<text x="361" y="233" class="bn tA s4" text-anchor="middle">তারপর 4 মি.</text>
<g transform="translate(297 150) scale(-1 1)" class="s5"><path d="M-4 -22 V-3 H1 M5 -22 V-3 H10" style="stroke:#d9a679;stroke-width:4"/><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L12 -20 H-12 Z" style="fill:#5b8def;stroke:#33415c;stroke-width:1"/><path d="M-5 -47 L-11 -30 M5 -47 L12 -32" style="stroke:#d9a679;stroke-width:3.5"/><path d="M-9 -60 C-14 -52 -13 -44 -9 -42 C-6 -48 -6 -56 -6 -60 Z" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="297" y="68" class="bn b s5" text-anchor="middle">শেষ</text>
<line x1="105" y1="276" x2="297" y2="276" class="sC arrow s6" style="stroke-width:3"/>
<text x="201" y="268" class="bn b tC s6" text-anchor="middle">সরণ 6 মি.</text>
</svg>
:::

::: example পাঠ্যবইয়ের উদাহরণ: আনিলার দূরত্ব ও সরণ (পৃষ্ঠা ৮৭)
আনিলা $10$ মিটার দক্ষিণে গিয়ে ঘুরে $4$ মিটার উত্তরে এল। তার অতিক্রান্ত দূরত্ব ও সরণ কত?

::: sol
**দেওয়া আছে:** দক্ষিণে গেল $10$ মিটার, তারপর উত্তরে এল $4$ মিটার।

**দূরত্ব:** দূরত্বে সব পথ যোগ হয়, দিক যা-ই হোক।
$$10+4 = 14 \text{ মিটার}$$

**সরণ:** উত্তর ও দক্ষিণ পরস্পরের উল্টা দিক। উত্তরে ফেরার $4$ মিটার তাকে আবার শুরুর বিন্দুর কাছে এনেছে। তাই বিয়োগ করতে হবে।
$$10-4 = 6 \text{ মিটার}$$

আনিলা শেষে শুরুর বিন্দুর দক্ষিণে আছে, তাই সরণের দিক দক্ষিণ।

**উত্তর:** দূরত্ব $14$ মিটার, সরণ $6$ মিটার (দক্ষিণ দিকে)।
:::
:::

::: steps সোজা রাস্তায় দূরত্ব ও সরণ বের করার ধাপ
1. **একটি রেখা আঁকো:** রেখায় শুরুর বিন্দু চিহ্নিত করো, আর কোন পাশ কোন দিক তা লেখো।
2. **প্রতিটি চলা তীর দিয়ে দেখাও:** তীরের পাশে মাপ লেখো।
3. **দূরত্ব বের করো:** সব কটি মাপ যোগ করো।
4. **সরণ বের করো:** একই দিকে চললে যোগ করো, উল্টা দিকে চললে বড়টি থেকে ছোটটি বিয়োগ করো।
5. **দিক লেখো:** শুরুর বিন্দু থেকে শেষ বিন্দু যে দিকে, সেটাই সরণের দিক।
:::

::: example পাঠ্যবইয়ের উদাহরণ: মিসেস রাশিদার হাঁটা (পৃষ্ঠা ৮৮)
মিসেস রাশিদা সামনের দিকে $7$ কিলোমিটার হাঁটলেন। এরপর বাঁক নিয়ে পেছনের দিকে $5$ কিলোমিটার হাঁটলেন। তাঁর অতিক্রান্ত দূরত্ব ও সরণ কত?

::: sol
::: fig চিত্র: মিসেস রাশিদার দূরত্ব ও সরণ (পাঠ্যবইয়ের চিত্র ১০.১২ অনুসরণে, স্কেলে আঁকা)
<svg viewBox="0 0 520 295" width="520" class="anim">
<rect x="60" y="150" width="410" height="9" class="fillC nostroke"/>
<line x1="60" y1="150" x2="470" y2="150" class="sC"/>
<line x1="90" y1="150" x2="90" y2="159" class="thin"/>
<text x="90" y="174" class="num" text-anchor="middle">0</text>
<line x1="140" y1="150" x2="140" y2="159" class="thin"/>
<text x="140" y="174" class="num" text-anchor="middle">1</text>
<line x1="190" y1="150" x2="190" y2="159" class="thin"/>
<text x="190" y="174" class="num" text-anchor="middle">2</text>
<line x1="240" y1="150" x2="240" y2="159" class="thin"/>
<text x="240" y="174" class="num" text-anchor="middle">3</text>
<line x1="290" y1="150" x2="290" y2="159" class="thin"/>
<text x="290" y="174" class="num" text-anchor="middle">4</text>
<line x1="340" y1="150" x2="340" y2="159" class="thin"/>
<text x="340" y="174" class="num" text-anchor="middle">5</text>
<line x1="390" y1="150" x2="390" y2="159" class="thin"/>
<text x="390" y="174" class="num" text-anchor="middle">6</text>
<line x1="440" y1="150" x2="440" y2="159" class="thin"/>
<text x="440" y="174" class="num" text-anchor="middle">7</text>
<text x="54" y="174" class="bn small" text-anchor="end">কিমি</text>
<line x1="223" y1="22" x2="307" y2="22" class="arrow2 sD"/>
<text x="213" y="27" class="bn b tD" text-anchor="end">পেছন</text>
<text x="317" y="27" class="bn b tD">সামনে</text>
<line x1="90" y1="180" x2="90" y2="282" class="dash thin sG s1"/>
<line x1="440" y1="180" x2="440" y2="246" class="dash thin sG s3"/>
<line x1="190" y1="180" x2="190" y2="282" class="dash thin sG s5"/>
<g transform="translate(90 150) scale(1 1)" class="s1"><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L11 -3 H-11 Z" style="fill:#c0567f;stroke:#33415c;stroke-width:1"/><path d="M-6 -50 L10 -28 M-10 -8 H10" style="stroke:#f5b301;stroke-width:2.5"/><path d="M5 -47 L13 -32" style="stroke:#d9a679;stroke-width:3.5"/><circle cx="-9" cy="-58" r="4.5" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="90" y="68" class="bn b s1" text-anchor="middle">শুরু</text>
<line x1="90" y1="208" x2="440" y2="208" class="hl thick arrow s2"/>
<text x="315" y="201" class="bn tB s2" text-anchor="middle">প্রথমে 7 কিমি</text>
<g transform="translate(440 150) scale(-1 1)" class="s3"><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L11 -3 H-11 Z" style="fill:#c0567f;stroke:#33415c;stroke-width:1"/><path d="M-6 -50 L10 -28 M-10 -8 H10" style="stroke:#f5b301;stroke-width:2.5"/><path d="M5 -47 L13 -32" style="stroke:#d9a679;stroke-width:3.5"/><circle cx="-9" cy="-58" r="4.5" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="440" y="68" class="bn s3" text-anchor="middle">বাঁক নিলেন</text>
<line x1="440" y1="240" x2="190" y2="240" class="aux thick arrow s4"/>
<text x="315" y="233" class="bn tA s4" text-anchor="middle">তারপর 5 কিমি</text>
<g transform="translate(190 150) scale(-1 1)" class="s5"><path d="M-6 -1 H2 M3 -1 H11" style="stroke:#333;stroke-width:3"/><path d="M-6 -50 H6 L11 -3 H-11 Z" style="fill:#c0567f;stroke:#33415c;stroke-width:1"/><path d="M-6 -50 L10 -28 M-10 -8 H10" style="stroke:#f5b301;stroke-width:2.5"/><path d="M5 -47 L13 -32" style="stroke:#d9a679;stroke-width:3.5"/><circle cx="-9" cy="-58" r="4.5" style="fill:#2b2118;stroke:none"/><circle cx="0" cy="-59" r="8" style="fill:#d9a679;stroke:#7a5533;stroke-width:.8"/><path d="M-8.5 -58 C-9 -70 8 -71 8 -61 C3 -64 -3 -63 -5 -57 Z" style="fill:#2b2118;stroke:none"/><circle cx="4.5" cy="-59" r="1" style="fill:#222;stroke:none"/></g>
<text x="190" y="68" class="bn b s5" text-anchor="middle">শেষ</text>
<line x1="90" y1="276" x2="190" y2="276" class="sC arrow s6" style="stroke-width:3"/>
<text x="204" y="281" class="bn b tC s6">সরণ 2 কিমি</text>
</svg>
:::

**দেওয়া আছে:** সামনে $7$ কিলোমিটার, পেছনে $5$ কিলোমিটার।

**দূরত্ব** (মোট পথ):
$$7+5 = 12 \text{ কিলোমিটার}$$

**সরণ** (প্রথম থেকে শেষ বিন্দু পর্যন্ত সোজা পথ):
$$7-5 = 2 \text{ কিলোমিটার}$$

**উত্তর:** দূরত্ব $12$ কিলোমিটার, সরণ $2$ কিলোমিটার (সামনের দিকে)।
:::
:::

::: task সমাধান কর (পাঠ্যবই পৃষ্ঠা ৮৮)
রাশেদ সাহেব সকালে উত্তর দিকে $4$ কিলোমিটার সাইকেল চালিয়ে গেলেন। তারপর বাঁক নিয়ে দক্ষিণ দিকে $7$ কিলোমিটার এলেন। তিনি কত দূরত্ব অতিক্রম করলেন এবং তাঁর সরণ কত?

::: sol
::: fig চিত্র: রাশেদ সাহেবের পথ (উপরে উত্তর, নিচে দক্ষিণ; স্কেলে আঁকা)
<svg viewBox="0 0 480 340" width="440" class="anim">
<rect x="221" y="22" width="18" height="306" class="fillGray nostroke"/>
<line x1="230" y1="24" x2="230" y2="326" class="dash thin sG"/>
<line x1="221" y1="310" x2="239" y2="310" class="thin"/>
<line x1="221" y1="270" x2="239" y2="270" class="thin"/>
<line x1="221" y1="230" x2="239" y2="230" class="thin"/>
<line x1="221" y1="190" x2="239" y2="190" class="thin"/>
<line x1="221" y1="150" x2="239" y2="150" class="thin"/>
<line x1="221" y1="110" x2="239" y2="110" class="thin"/>
<line x1="221" y1="70" x2="239" y2="70" class="thin"/>
<line x1="221" y1="30" x2="239" y2="30" class="thin"/>
<line x1="52" y1="86" x2="52" y2="34" class="arrow sD"/>
<line x1="52" y1="86" x2="52" y2="138" class="arrow sD"/>
<text x="52" y="24" class="bn b tD" text-anchor="middle">উত্তর</text>
<text x="52" y="160" class="bn b tD" text-anchor="middle">দক্ষিণ</text>
<circle cx="230" cy="190" r="6" class="fillGold s1"/>
<line x1="150" y1="205" x2="224" y2="192" class="lead s1"/>
<text x="146" y="210" class="bn b s1" text-anchor="end">শুরু</text>
<line x1="206" y1="184" x2="206" y2="33" class="hl thick arrow s2"/>
<text x="196" y="112" class="bn tB s2" text-anchor="end">উত্তরে 4 কিমি</text>
<line x1="256" y1="30" x2="256" y2="308" class="aux thick arrow s4"/>
<text x="268" y="112" class="bn tA s4">দক্ষিণে 7 কিমি</text>
<circle cx="230" cy="30" r="5" class="fillBlue nostroke s3"/>
<line x1="234" y1="28" x2="330" y2="28" class="lead s3"/>
<text x="336" y="33" class="bn s3">এখানে বাঁক নিলেন</text>
<circle cx="230" cy="310" r="6" class="fillRed s5"/>
<line x1="150" y1="310" x2="224" y2="310" class="lead s5"/>
<text x="146" y="315" class="bn b s5" text-anchor="end">শেষ</text>
<line x1="239" y1="190" x2="296" y2="190" class="dash thin sG s6"/>
<line x1="239" y1="310" x2="296" y2="310" class="dash thin sG s6"/>
<line x1="292" y1="190" x2="292" y2="308" class="sC arrow s6" style="stroke-width:3"/>
<text x="306" y="246" class="bn b tC s6">সরণ 3 কিমি</text>
<text x="306" y="266" class="bn tC s6">দক্ষিণ দিকে</text>
<line x1="20" y1="250" x2="60" y2="250" class="thick"/>
<line x1="20" y1="245" x2="20" y2="255" class=""/>
<line x1="60" y1="245" x2="60" y2="255" class=""/>
<text x="40" y="272" class="bn small" text-anchor="middle">1 কিমি</text>
</svg>
:::

**দেওয়া আছে:** উত্তরে $4$ কিলোমিটার, দক্ষিণে $7$ কিলোমিটার।

**দূরত্ব:**
$$4+7 = 11 \text{ কিলোমিটার}$$

**সরণ:** দক্ষিণে ফেরার প্রথম $4$ কিলোমিটারে তিনি শুরুর বিন্দুতেই ফিরে আসেন। বাকি পথটুকু তাঁকে শুরুর বিন্দু থেকে আরও দক্ষিণে নিয়ে যায়।
$$7-4 = 3 \text{ কিলোমিটার}$$

**উত্তর:** দূরত্ব $11$ কিলোমিটার, সরণ $3$ কিলোমিটার দক্ষিণ দিকে।
:::
:::

::: example বাড়তি উদাহরণ ১: যেখান থেকে শুরু, সেখানেই শেষ
মিতু পূর্ব দিকে $12$ মিটার গিয়ে একই পথে $12$ মিটার পশ্চিমে ফিরে এল। দূরত্ব ও সরণ কত?

::: sol
**দেওয়া আছে:** পূর্বে $12$ মিটার, পশ্চিমে $12$ মিটার।

**দূরত্ব** $= 12+12 = 24$ মিটার।

**সরণ** $= 12-12 = 0$। প্রথম ও শেষ অবস্থান একই, তাই তাদের মাঝে কোনো ফাঁক নেই।

**উত্তর:** দূরত্ব $24$ মিটার, সরণ শূন্য।
:::
:::

::: example বাড়তি উদাহরণ ২: না ঘুরে একই দিকে চলা
তিথি পশ্চিম দিকে $3$ কিলোমিটার হেঁটে একটু থামল, তারপর একই দিকে আরও $2$ কিলোমিটার হাঁটল। দূরত্ব ও সরণ কত?

::: sol
**দেওয়া আছে:** পশ্চিমে $3$ কিলোমিটার, আবার পশ্চিমে $2$ কিলোমিটার।

**দূরত্ব** $= 3+2 = 5$ কিলোমিটার।

**সরণ** $= 3+2 = 5$ কিলোমিটার, কারণ সে সোজা একই দিকে গেছে।

**উত্তর:** দূরত্ব $5$ কিলোমিটার, সরণ $5$ কিলোমিটার পশ্চিম দিকে।
:::
:::

::: compare দূরত্ব বনাম সরণ
| বৈশিষ্ট্য | দূরত্ব | সরণ |
|:---|:---|:---|
| কী মাপে | অতিক্রান্ত মোট পথ | শুরু থেকে শেষ পর্যন্ত সোজা দূরত্ব |
| দিক | দিক বলতে হয় না | দিক বলতে হয় |
| পথের উপর নির্ভরতা | কোন পথে গেলে তার উপর নির্ভর করে | শুধু প্রথম ও শেষ অবস্থানের উপর নির্ভর করে |
| কোনটি বড় | সরণের সমান বা তার চেয়ে বেশি | কখনো দূরত্বের চেয়ে বেশি নয় |
| শুরুর বিন্দুতে ফিরে এলে | শূন্য হয় না | শূন্য হয় |
| একক | মিটার | মিটার |
| আনিলার বেলায় | $14$ মিটার | $6$ মিটার, দক্ষিণ দিকে |
:::

::: warn উল্টা দিকে ফিরলে দূরত্ব কমে না
অনেকে ফেরার পথটুকু দূরত্ব থেকেও বিয়োগ করে ফেলে। মনে রেখো, দূরত্বে সব পথ **যোগ** হয়। বিয়োগ করতে হয় শুধু **সরণে**, তা-ও উল্টা দিকে চললে।
:::

::: tip মনে রাখার উপায়
**দূরত্ব** = পায়ের হিসাব: পা যতটা পথ চলেছে, সবটুকু। **সরণ** = সোজা তীরের হিসাব: শুরু থেকে শেষ, আর তীরের মাথা দেখায় দিক।
:::
