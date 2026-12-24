## ১১.৬ বিদ্যুতের নিরাপদ ব্যবহার ও বাসাবাড়ির বর্তনী

সাবস্টেশন পেরিয়ে বিদ্যুৎ এবার আমাদের ঘরে ঢুকবে। এই অংশে দুটি প্রশ্নের উত্তর খুঁজব: বিদ্যুৎ কখন বিপজ্জনক, আর বাসার বর্তনী কীভাবে সাজালে তা নিরাপদ থাকে। (পাঠ্যবইয়ে এগুলো অনুচ্ছেদ ১১.৫ ও ১১.৬, পৃষ্ঠা ৩২০-৩২৫।)

### ঘরে ও বাইরে বিদ্যুতের ব্যবহার

::: cards একই বিদ্যুৎ, নানা কাজ
- **আলো ও বাতাস**
  বৈদ্যুতিক বাতি, ফ্যান, এসি
- **তথ্য ও বিনোদন**
  টেলিভিশন, কম্পিউটার, মোবাইলের ব্যাটারি চার্জ
- **খাবার**
  ফ্রিজে সংরক্ষণ, ইলেকট্রিক হিটারে রান্না, মাইক্রোওয়েভ ওভেনে গরম করা
- **কাপড়**
  ইস্ত্রি, ওয়াশিং মেশিন
- **বাসার বাইরে**
  স্কুল, কলেজ, বিশ্ববিদ্যালয়, খেত-খামার, কারখানা, হাসপাতাল
:::

### 220 V কেন বিপজ্জনক

আমাদের দেশে বাসায় সাধারণত $220\,\mathrm{V}$ এসি (AC) বিদ্যুৎ আসে। এই ভোল্টেজের তার ছুঁলে বৈদ্যুতিক শক লাগে, এমনকি মৃত্যুও হতে পারে। তাই যন্ত্রপাতি এমনভাবে বানানো হয়, যেন ভুল করেও কেউ সরাসরি এই ভোল্টেজের সংস্পর্শে না আসে।

::: concept ক্ষতি করে প্রবাহ, আর প্রবাহ ঠিক করে রোধ
শরীরও একটি রোধ। লাইভ তার ছুঁয়ে মাটিতে দাঁড়ালে শরীরের এক প্রান্তে $220\,\mathrm{V}$, অন্য প্রান্তে $0\,\mathrm{V}$। তখন ও'মের সূত্র মেনেই শরীরের ভেতর দিয়ে বিদ্যুৎ চলে। শুকনো চামড়া অনেকটা প্রায় বন্ধ কলের মতো: পানি চুঁইয়ে পড়ে। চামড়া ভিজে গেলে কলটি যেন হঠাৎ পুরো খুলে যায়।
:::

| তথ্য (পাঠ্যবই) | মান |
|:---|:---:|
| সরাসরি হৃৎপিণ্ড দিয়ে গেলে যে প্রবাহে মৃত্যু হতে পারে | মাত্র $10\,\mathrm{mA}$ |
| শুকনো চামড়ার রোধ | প্রায় $100{,}000\,\Omega$ |
| ভেজা চামড়ার রোধ | হাজার গুণ কম, অর্থাৎ প্রায় $100\,\Omega$ |

::: example ও'মের সূত্রে শরীরের প্রবাহ (পাঠ্যবই পৃষ্ঠা ৩২১-এর যুক্তি)
$220\,\mathrm{V}$ তার ছুঁলে শুকনো ও ভেজা অবস্থায় শরীরের ভেতর দিয়ে কত বিদ্যুৎ চলবে? ফলাফল $10\,\mathrm{mA}$-এর সাথে তুলনা করো।

::: sol
**দেওয়া আছে:** $V = 220\,\mathrm{V}$, শুকনো রোধ $R_1 = 100{,}000\,\Omega$, ভেজা রোধ $R_2 = \dfrac{100{,}000}{1000}\,\Omega = 100\,\Omega$

**নির্ণেয়:** প্রবাহ $I_1$ ও $I_2$

**সূত্র:** $I = \dfrac{V}{R}$

$$\begin{aligned}
I_1 &= \frac{220\,\mathrm{V}}{100{,}000\,\Omega} = 0.0022\,\mathrm{A} = 2.2\,\mathrm{mA} \\
I_2 &= \frac{220\,\mathrm{V}}{100\,\Omega} = 2.2\,\mathrm{A} = 2200\,\mathrm{mA} \\
\frac{I_2}{10\,\mathrm{mA}} &= \frac{2200\,\mathrm{mA}}{10\,\mathrm{mA}} = 220
\end{aligned}$$

**উত্তর:** শুকনো অবস্থায় $2.2\,\mathrm{mA}$, ভেজা অবস্থায় $2.2\,\mathrm{A}$। ভেজা অবস্থার প্রবাহ প্রাণঘাতী হতে পারে এমন মানের $220$ গুণ।
:::
:::

::: fig চিত্র: একই $220\,\mathrm{V}$, কিন্তু ভেজা শরীরে প্রবাহ হাজার গুণ বেশি
<svg viewBox="0 0 560 330" width="540" class="anim">
<rect x="4" y="30" width="267" height="290" rx="10" class="fillW sG"/>
<text x="137" y="22" class="bn b tC" text-anchor="middle">শুকনো চামড়া</text>
<line x1="14" y1="62" x2="260" y2="62" class="sR" style="stroke-width:4"/>
<text x="200" y="52" class="bn small tR" text-anchor="middle">220 V লাইভ তার</text>
<rect x="14" y="276" width="246" height="30" rx="0" class="fillN sN"/>
<text x="212" y="296" class="bn small" text-anchor="middle">মাটি (0 V)</text>
<path d="M71 190 L68 272 M89 190 L92 272" class="" style="stroke:#5b3fa0;stroke-width:11;stroke-linecap:round"/>
<line x1="64" y1="126" x2="52" y2="176" class="" style="stroke:#e0ac7c;stroke-width:9;stroke-linecap:round"/>
<line x1="96" y1="124" x2="118" y2="68" class="" style="stroke:#e0ac7c;stroke-width:9;stroke-linecap:round"/>
<rect x="60" y="116" width="40" height="80" rx="12" class="fillA sA"/>
<circle cx="80" cy="96" r="17" class="" style="fill:#f0c8a0;stroke:#8a5a17"/>
<path d="M63 93 A17 17 0 0 1 97 93 Z" class="" style="fill:#3b2a1d;stroke:none"/>
<circle cx="75" cy="99" r="1.4" class="dot"/>
<circle cx="85" cy="99" r="1.4" class="dot"/>
<path d="M85 150 c-10 -8 -8 -18 -1 -14 l1 2 l1 -2 c7 -4 9 6 -1 14 z" class="fillRed nostroke"/>
<polygon points="129.0,64.0 123.2,65.7 126.1,71.1 120.7,68.2 119.0,74.0 117.3,68.2 111.9,71.1 114.8,65.7 109.0,64.0 114.8,62.3 111.9,56.9 117.3,59.8 119.0,54.0 120.7,59.8 126.1,56.9 123.2,62.3" class="fillGold sB s1"/>
<polyline points="118,68 97,124 84,142 87,190 92,268" class="arrow s2 sR" style="stroke-width:2.4;fill:none"/>
<circle cx="105.8" cy="100.5" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="3s" begin="-0.50s" repeatCount="indefinite" path="M12.2 -32.5 L-8.8 23.5 L-21.8 41.5 L-18.8 89.5 L-13.8 167.5"/></circle>
<circle cx="85.4" cy="164.1" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="3s" begin="-1.50s" repeatCount="indefinite" path="M32.6 -96.1 L11.6 -40.1 L-1.4 -22.1 L1.6 25.9 L6.6 103.9"/></circle>
<circle cx="89.8" cy="233.4" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="3s" begin="-2.50s" repeatCount="indefinite" path="M28.2 -165.4 L7.2 -109.4 L-5.8 -91.4 L-2.8 -43.4 L2.2 34.6"/></circle>
<text x="196" y="104" class="bn s1" text-anchor="middle">শরীরের রোধ</text>
<text x="196" y="126" class="num b s1" text-anchor="middle">100,000 Ω</text>
<rect x="140" y="148" width="116" height="76" rx="8" class="fillC sC s3"/>
<text x="198" y="170" class="bn small s3" text-anchor="middle">প্রবাহ I = V/R</text>
<text x="198" y="200" class="num big b s3 tC" text-anchor="middle">2.2 mA</text>
<line x1="116" y1="139" x2="92" y2="144" class="lead"/>
<rect x="289" y="30" width="267" height="290" rx="10" class="fillW sG"/>
<text x="422" y="22" class="bn b tR" text-anchor="middle">ভেজা চামড়া</text>
<line x1="299" y1="62" x2="545" y2="62" class="sR" style="stroke-width:4"/>
<text x="485" y="52" class="bn small tR" text-anchor="middle">220 V লাইভ তার</text>
<rect x="299" y="276" width="246" height="30" rx="0" class="fillN sN"/>
<text x="497" y="296" class="bn small" text-anchor="middle">মাটি (0 V)</text>
<ellipse cx="365" cy="277" rx="56" ry="8" class="fillBlue sA" style="opacity:.75"/>
<path d="M356 190 L353 272 M374 190 L377 272" class="" style="stroke:#5b3fa0;stroke-width:11;stroke-linecap:round"/>
<line x1="349" y1="126" x2="337" y2="176" class="" style="stroke:#e0ac7c;stroke-width:9;stroke-linecap:round"/>
<line x1="381" y1="124" x2="403" y2="68" class="" style="stroke:#e0ac7c;stroke-width:9;stroke-linecap:round"/>
<rect x="345" y="116" width="40" height="80" rx="12" class="fillA sA"/>
<circle cx="365" cy="96" r="17" class="" style="fill:#f0c8a0;stroke:#8a5a17"/>
<path d="M348 93 A17 17 0 0 1 382 93 Z" class="" style="fill:#3b2a1d;stroke:none"/>
<circle cx="360" cy="99" r="1.4" class="dot"/>
<circle cx="370" cy="99" r="1.4" class="dot"/>
<path d="M370 150 c-10 -8 -8 -18 -1 -14 l1 2 l1 -2 c7 -4 9 6 -1 14 z" class="fillRed nostroke"/>
<polygon points="414.0,64.0 408.2,65.7 411.1,71.1 405.7,68.2 404.0,74.0 402.3,68.2 396.9,71.1 399.8,65.7 394.0,64.0 399.8,62.3 396.9,56.9 402.3,59.8 404.0,54.0 405.7,59.8 411.1,56.9 408.2,62.3" class="fillGold sB s1"/>
<polyline points="403,68 382,124 369,142 372,190 377,268" class="arrow s2 sR" style="stroke-width:2.4;fill:none"/>
<circle cx="396.9" cy="84.3" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-0.10s" repeatCount="indefinite" path="M6.1 -16.3 L-14.9 39.7 L-27.9 57.7 L-24.9 105.7 L-19.9 183.7"/></circle>
<circle cx="384.7" cy="116.8" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-0.30s" repeatCount="indefinite" path="M18.3 -48.8 L-2.7 7.2 L-15.7 25.2 L-12.7 73.2 L-7.7 151.2"/></circle>
<circle cx="369.3" cy="146.8" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-0.50s" repeatCount="indefinite" path="M33.7 -78.8 L12.7 -22.8 L-0.3 -4.8 L2.7 43.2 L7.7 121.2"/></circle>
<circle cx="371.5" cy="181.4" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-0.70s" repeatCount="indefinite" path="M31.5 -113.4 L10.5 -57.4 L-2.5 -39.4 L0.5 8.6 L5.5 86.6"/></circle>
<circle cx="373.7" cy="216.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-0.90s" repeatCount="indefinite" path="M29.3 -148.0 L8.3 -92.0 L-4.7 -74.0 L-1.7 -26.0 L3.3 52.0"/></circle>
<circle cx="375.9" cy="250.7" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1.2s" begin="-1.10s" repeatCount="indefinite" path="M27.1 -182.7 L6.1 -126.7 L-6.9 -108.7 L-3.9 -60.7 L1.1 17.3"/></circle>
<text x="481" y="104" class="bn s1" text-anchor="middle">শরীরের রোধ</text>
<text x="481" y="126" class="num b s1" text-anchor="middle">100 Ω</text>
<rect x="425" y="148" width="116" height="76" rx="8" class="fillR sR s3"/>
<text x="483" y="170" class="bn small s3" text-anchor="middle">প্রবাহ I = V/R</text>
<text x="483" y="200" class="num big b s3 tR" text-anchor="middle">2.2 A</text>
<line x1="401" y1="139" x2="377" y2="144" class="lead"/>
<text x="118" y="141" class="bn small" text-anchor="start" style="font-size:11px">হৃৎপিণ্ড</text>
<text x="403" y="141" class="bn small" text-anchor="start" style="font-size:11px">হৃৎপিণ্ড</text>
</svg>
:::

::: fig চিত্র: কোন প্রবাহ কত বড়
<svg viewBox="0 0 560 170" width="530" class="anim">
<rect x="40" y="84" width="120" height="14" rx="0" class="fillC nostroke"/>
<rect x="160" y="84" width="360" height="14" rx="0" class="fillR nostroke"/>
<line x1="40" y1="98" x2="528" y2="98" class="axis arrow"/>
<line x1="40.0" y1="84" x2="40.0" y2="104" class="axis"/>
<text x="40.0" y="120" class="num" text-anchor="middle">1 mA</text>
<line x1="160.0" y1="84" x2="160.0" y2="104" class="axis"/>
<text x="160.0" y="120" class="num" text-anchor="middle">10 mA</text>
<line x1="280.0" y1="84" x2="280.0" y2="104" class="axis"/>
<text x="280.0" y="120" class="num" text-anchor="middle">100 mA</text>
<line x1="400.0" y1="84" x2="400.0" y2="104" class="axis"/>
<text x="400.0" y="120" class="num" text-anchor="middle">1 A</text>
<line x1="520.0" y1="84" x2="520.0" y2="104" class="axis"/>
<text x="520.0" y="120" class="num" text-anchor="middle">10 A</text>
<text x="73.1" y="26" class="bn b tC s1" text-anchor="middle">শুকনো শরীর</text>
<text x="73.1" y="46" class="num tC s1" text-anchor="middle">2.2 mA</text>
<line x1="81.1" y1="54" x2="81.1" y2="82" class="arrow s1"/>
<text x="182.0" y="26" class="bn b tR s2" text-anchor="middle">মৃত্যু হতে পারে</text>
<text x="182.0" y="46" class="num tR s2" text-anchor="middle">10 mA</text>
<line x1="160.0" y1="54" x2="160.0" y2="82" class="arrow s2"/>
<text x="353.0" y="26" class="bn b tA s3" text-anchor="middle">100 W বাল্ব</text>
<text x="353.0" y="46" class="num tA s3" text-anchor="middle">0.45 A</text>
<line x1="359.0" y1="54" x2="359.0" y2="82" class="arrow s3"/>
<text x="449.1" y="26" class="bn b tR s4" text-anchor="middle">ভেজা শরীর</text>
<text x="449.1" y="46" class="num tR s4" text-anchor="middle">2.2 A</text>
<line x1="441.1" y1="54" x2="441.1" y2="82" class="arrow s4"/>
<text x="280" y="150" class="bn small" text-anchor="middle">প্রতিটি বড় দাগে প্রবাহ আগেরটির 10 গুণ</text>
</svg>
:::

::: warn "শুকনো হাতে ধরলে কিছু হয় না" ভুল ধারণা
$2.2\,\mathrm{mA}$ হিসাবটি পুরো শুকনো চামড়ার জন্য। হাত ঘামলে বা চামড়া কাটা থাকলে রোধ অনেক কমে যায়, প্রবাহও বেড়ে যায়। তাই শুকনো হাতেও খোলা তার ধরা যাবে না।
:::

**সবচেয়ে বিপজ্জনক অবস্থা:** ভেজা পায়ে ভেজা মাটিতে দাঁড়িয়ে বিদ্যুৎস্পৃষ্ট হওয়া। তখন চামড়ার রোধও কম, মাটির সাথে সংযোগও ভালো।

**বিদ্যুৎস্পৃষ্ট মানুষ সরে আসে না কেন?** শরীরের ভেতর দিয়ে বিদ্যুৎ চলার সময় সে হাত-পা নাড়াতে পারে না। বিপদ বুঝতে পারলেও তাই নিজেকে সরিয়ে আনতে পারে না।

::: warn কাউকে বিদ্যুৎস্পৃষ্ট হতে দেখলে
তাকে খালি হাতে ধরবে না; ধরলে তোমার শরীর দিয়েও বিদ্যুৎ চলবে। আগে মেইন সুইচ বন্ধ করো, বড়দের ডাকো, তারপর দ্রুত চিকিৎসার ব্যবস্থা করো।
:::

### নিরাপত্তার ছয়টি বিষয়

সাধারণ সতর্কতা মানলে বিদ্যুৎ নিরাপদেই ব্যবহার করা যায়। পাঠ্যবই ছয়টি বিষয় জানতে বলে।

::: tree নিরাপদ বিদ্যুৎ
- **নিরাপদ ব্যবহার**
  - **তার ও পরিবেশ**
    - **(a) অপরিবাহক আস্তরণ** — খোলা তার ঢাকা
    - **(b) ভালো সংযোগ** — বাড়তি রোধ নয়
    - **(c) আর্দ্রতা** — পানি থেকে দূরে
  - **বর্তনীর ব্যবস্থা**
    - **(d) ব্রেকার ও ফিউজ** — বেশি প্রবাহ বন্ধ
    - **(e) সঠিক সংযোগ** — সুইচ লাইভ তারে
    - **(f) গ্রাউন্ড** — কাঠামো ভূমিতে যুক্ত
:::

::: tip মনে রাখার সংকেত
**আ-সং-আ-ফি-সু-গ্রা:** **আ**স্তরণ, **সং**যোগ, **আ**র্দ্রতা, **ফি**উজ, **সু**ইচ, **গ্রা**উন্ড। বাক্যে: "**আ**মার **সং**সারে **আ**গে **ফি**উজ, **সু**ইচ, **গ্রা**উন্ড।"
:::

### (a) বিদ্যুৎ অপরিবাহক আস্তরণ ও শর্ট সার্কিট

খোলা তার বিপজ্জনক। তাই তারকে প্লাস্টিক বা অন্য অপরিবাহী পদার্থের আস্তরণ (insulation) দিয়ে ঢেকে রাখা হয়। আস্তরণ দুটি কাজ করে: মানুষকে তারের ছোঁয়া থেকে বাঁচায়, আর পাশাপাশি দুই তারকে একে অন্যের গায়ে লাগতে দেয় না।

::: formula শর্ট সার্কিট (Short Circuit)
কোনো রোধ ছাড়াই উৎসের পজিটিভ ও নেগেটিভ ভোল্টেজের প্রান্ত সরাসরি স্পর্শ করলে তাকে শর্ট সার্কিট বলে। বাসার লাইনে এর মানে লাইভ ও নিউট্রাল তার সরাসরি লেগে যাওয়া।

$$I = \frac{V}{R}, \qquad R \to 0 \ \Rightarrow\ I \text{ অত্যন্ত বড়}$$
:::

::: fig চিত্র: স্বাভাবিক বর্তনী ও শর্ট সার্কিট
<svg viewBox="0 0 560 290" width="540" class="anim">
<rect x="4" y="30" width="267" height="206" rx="10" class="fillW sG"/>
<text x="137" y="21" class="bn b tC" text-anchor="middle">স্বাভাবিক বর্তনী</text>
<polyline points="128,72 44,72 44,196 128,196" class="" style="stroke-width:2.4"/>
<polyline points="128,72 218,72 218,196 128,196" class="" style="stroke-width:2.4"/>
<circle cx="93.7" cy="72.0" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L124.3 0.0 L124.3 124.0 L-49.7 124.0 L-49.7 0.0 L0.0 0.0"/></circle>
<circle cx="193.0" cy="72.0" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L25.0 0.0 L25.0 124.0 L-149.0 124.0 L-149.0 0.0 L0.0 0.0"/></circle>
<circle cx="218.0" cy="146.3" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L0.0 49.7 L-174.0 49.7 L-174.0 -74.3 L0.0 -74.3 L0.0 0.0"/></circle>
<circle cx="168.3" cy="196.0" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L-124.3 0.0 L-124.3 -124.0 L49.7 -124.0 L49.7 0.0 L0.0 0.0"/></circle>
<circle cx="69.0" cy="196.0" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L-25.0 0.0 L-25.0 -124.0 L149.0 -124.0 L149.0 0.0 L0.0 0.0"/></circle>
<circle cx="44.0" cy="121.7" r="3.4" class="" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="5s" repeatCount="indefinite" path="M0.0 0.0 L0.0 -49.7 L174.0 -49.7 L174.0 74.3 L0.0 74.3 L0.0 0.0"/></circle>
<circle cx="44" cy="134" r="17" class="fillY "/>
<path d="M35 134 q4.5 -10 9 0 q4.5 10 9 0" class=""/>
<text x="66" y="139" class="num" text-anchor="start">220 V</text>
<circle cx="218" cy="134" r="15" class="fillGold "/>
<line x1="207.395" y1="123.395" x2="228.605" y2="144.605" class=""/>
<line x1="207.395" y1="144.605" x2="228.605" y2="123.395" class=""/>
<line x1="235.6" y1="141.3" x2="241.1" y2="143.6" class="hl "/>
<line x1="225.3" y1="151.6" x2="227.6" y2="157.1" class="hl "/>
<line x1="210.7" y1="151.6" x2="208.4" y2="157.1" class="hl "/>
<line x1="200.4" y1="141.3" x2="194.9" y2="143.6" class="hl "/>
<line x1="200.4" y1="126.7" x2="194.9" y2="124.4" class="hl "/>
<line x1="210.7" y1="116.4" x2="208.4" y2="110.9" class="hl "/>
<line x1="225.3" y1="116.4" x2="227.6" y2="110.9" class="hl "/>
<line x1="235.6" y1="126.7" x2="241.1" y2="124.4" class="hl "/>
<text x="188" y="128" class="bn small" text-anchor="end">বাল্বের</text>
<text x="188" y="144" class="bn small" text-anchor="end">রোধ</text>
<text x="137" y="225" class="bn small tC" text-anchor="middle">রোধ প্রবাহকে সীমায় রাখে</text>
<rect x="289" y="30" width="267" height="206" rx="10" class="fillW sG"/>
<text x="422" y="21" class="bn b tR" text-anchor="middle">শর্ট সার্কিট</text>
<polyline points="413,72 329,72 329,196 413,196" class="s2" style="stroke:#ffb37a;stroke-width:11;opacity:.8"/>
<polyline points="413,72 329,72 329,196 413,196" class="sR" style="stroke-width:2.4"/>
<polyline points="413,72 503,72 503,196 413,196" class="" style="stroke-width:2.4"/>
<circle cx="329" cy="134" r="17" class="fillY "/>
<path d="M320 134 q4.5 -10 9 0 q4.5 10 9 0" class=""/>
<text x="351" y="139" class="num" text-anchor="start">220 V</text>
<circle cx="503" cy="134" r="15" class="fillW "/>
<line x1="492.395" y1="123.395" x2="513.605" y2="144.605" class=""/>
<line x1="492.395" y1="144.605" x2="513.605" y2="123.395" class=""/>
<line x1="413" y1="72" x2="413" y2="196" class="sR s1" style="stroke-width:4"/>
<circle cx="413" cy="72" r="4" class="dot s1"/>
<circle cx="413" cy="196" r="4" class="dot s1"/>
<circle cx="355.0" cy="72.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L58.0 0.0 L58.0 124.0 L-26.0 124.0 L-26.0 0.0 L0.0 0.0"/></circle>
<circle cx="407.0" cy="72.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L6.0 0.0 L6.0 124.0 L-78.0 124.0 L-78.0 0.0 L0.0 0.0"/></circle>
<circle cx="413.0" cy="118.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L0.0 78.0 L-84.0 78.0 L-84.0 -46.0 L0.0 -46.0 L0.0 0.0"/></circle>
<circle cx="413.0" cy="170.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L0.0 26.0 L-84.0 26.0 L-84.0 -98.0 L0.0 -98.0 L0.0 0.0"/></circle>
<circle cx="387.0" cy="196.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L-58.0 0.0 L-58.0 -124.0 L26.0 -124.0 L26.0 0.0 L0.0 0.0"/></circle>
<circle cx="335.0" cy="196.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L-6.0 0.0 L-6.0 -124.0 L78.0 -124.0 L78.0 0.0 L0.0 0.0"/></circle>
<circle cx="329.0" cy="150.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L0.0 -78.0 L84.0 -78.0 L84.0 46.0 L0.0 46.0 L0.0 0.0"/></circle>
<circle cx="329.0" cy="98.0" r="3.4" class="s2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="1s" repeatCount="indefinite" path="M0.0 0.0 L0.0 -26.0 L84.0 -26.0 L84.0 98.0 L0.0 98.0 L0.0 0.0"/></circle>
<path d="M361 62 q-5 -4.0 0 -8.0 q5 -4.0 0 -8.0" class="hl s3"/>
<path d="M371 62 q-5 -4.0 0 -8.0 q5 -4.0 0 -8.0" class="hl s3"/>
<path d="M381 62 q-5 -4.0 0 -8.0 q5 -4.0 0 -8.0" class="hl s3"/>
<polygon points="424.0,196.0 417.6,197.9 420.8,203.8 414.9,200.6 413.0,207.0 411.1,200.6 405.2,203.8 408.4,197.9 402.0,196.0 408.4,194.1 405.2,188.2 411.1,191.4 413.0,185.0 414.9,191.4 420.8,188.2 417.6,194.1" class="fillGold sB s3"/>
<text x="421" y="108" class="bn small tR s1" text-anchor="start">রোধ ছাড়া</text>
<text x="421" y="124" class="bn small tR s1" text-anchor="start">সরাসরি পথ</text>
<text x="481" y="139" class="bn small" text-anchor="end">নেভা</text>
<text x="422" y="225" class="bn small tR s3" text-anchor="middle">প্রচণ্ড প্রবাহ, তার গরম</text>
<rect x="20" y="246" width="235" height="36" rx="8" class="fillC sC"/>
<text x="137" y="269" class="num" text-anchor="middle">R = 484 Ω → I = 0.45 A</text>
<rect x="305" y="246" width="235" height="36" rx="8" class="fillR sR s4"/>
<text x="422" y="269" class="num s4" text-anchor="middle">R = 0.5 Ω → I = 440 A</text>
</svg>
:::

::: steps শর্ট সার্কিট থেকে আগুন
1. **আস্তরণ নষ্ট:** পুরোনো, কাটা বা গলে যাওয়া প্লাস্টিক তার ঢেকে রাখতে পারে না।
2. **দুই তার স্পর্শ করে:** প্রবাহ যন্ত্রের রোধ এড়িয়ে সরাসরি পথ পায়।
3. **প্রবাহ বেড়ে যায়:** $R$ প্রায় শূন্য, তাই $I=\dfrac VR$ বিশাল।
4. **তার গরম হয়:** তাপ $I^2R$; $I$ বড় হলে $I^2$ আরও অনেক বড়।
5. **আগুন:** প্লাস্টিক পুড়ে আগুন ধরে যায়।
:::

::: example বাড়তি উদাহরণ ১: শর্ট সার্কিটে প্রবাহ
$220\,\mathrm{V}$ লাইনে $100\,\mathrm{W}$ বাল্ব (রোধ $484\,\Omega$) জ্বলছে। হঠাৎ দুই তার লেগে গেল; তারসহ পুরো পথের রোধ তখন মাত্র $0.5\,\Omega$। আগের ও পরের প্রবাহ কত? শর্ট সার্কিটে প্রতি সেকেন্ডে কত তাপ তৈরি হয়?

::: sol
**দেওয়া আছে:** $V = 220\,\mathrm{V}$, $R_1 = 484\,\Omega$, $R_2 = 0.5\,\Omega$

**সূত্র:** $I = \dfrac VR,\quad P = I^2R$

$$\begin{aligned}
I_1 &= \frac{220}{484}\,\mathrm{A} = 0.45\,\mathrm{A} \\
I_2 &= \frac{220}{0.5}\,\mathrm{A} = 440\,\mathrm{A} \\
P &= I_2^2R_2 = (440)^2\times0.5\,\mathrm{W} = 96800\,\mathrm{W}
\end{aligned}$$

**উত্তর:** স্বাভাবিক প্রবাহ $0.45\,\mathrm{A}$, শর্ট সার্কিটে $440\,\mathrm{A}$। প্রতি সেকেন্ডে $96800\,\mathrm{J}$ তাপ তৈরি হয়; তাই মুহূর্তেই আগুন ধরতে পারে।
:::
:::

::: compare স্বাভাবিক বর্তনী বনাম শর্ট সার্কিট
| বিষয় | স্বাভাবিক বর্তনী | শর্ট সার্কিট |
|---|---|---|
| প্রবাহের পথ | যন্ত্রের রোধের ভেতর দিয়ে | রোধ এড়িয়ে সরাসরি |
| পথের রোধ | যথেষ্ট | প্রায় শূন্য |
| প্রবাহ | নিরাপদ সীমায় | অত্যন্ত বেশি |
| তারের তাপ | নগণ্য | প্রচণ্ড |
| যন্ত্র | চলে | চলে না |
| ফল | কাজ হয় | আস্তরণ পোড়ে, আগুন লাগে |
:::

### (b) ভালো সংযোগ

হিটার বা ইস্ত্রির মতো যন্ত্র অনেক বিদ্যুৎ নেয়। তারের জোড়া বা প্লাগ ঢিলা হলে দুই ধাতু খুব অল্প জায়গায় ছুঁয়ে থাকে। ওই সরু জায়গায় **বাড়তি রোধ** তৈরি হয়, আর সেখানে $I^2R$ হারে তাপ জমে। তাপে আস্তরণ পুড়ে যেতে পারে, সংযোগও নষ্ট হতে পারে।

::: fig চিত্র: ঢিলা সংযোগ গরম হয় কেন
<svg viewBox="0 0 560 196" width="520" class="anim">
<rect x="4" y="30" width="267" height="158" rx="10" class="fillW sG"/>
<text x="137" y="21" class="bn b tC" text-anchor="middle">শক্ত, পরিষ্কার সংযোগ</text>
<rect x="14" y="104" width="92" height="28" rx="5" class="fillRed sR"/>
<rect x="168" y="104" width="92" height="28" rx="5" class="fillRed sR"/>
<rect x="106" y="111" width="62" height="14" rx="" class="" style="fill:#d98b4a;stroke:#8a5a17"/>
<rect x="118" y="105" width="38" height="26" rx="3" class="fillGray sG"/>
<circle cx="137" cy="118" r="6" class="fillW"/>
<line x1="133" y1="118" x2="141" y2="118" class=""/>
<text x="137" y="58" class="bn small tC" text-anchor="middle">রোধ প্রায় নেই, তাপও নগণ্য</text>
<text x="137" y="170" class="bn small tC" text-anchor="middle">পুরো তার শক্ত করে ধরা</text>
<rect x="289" y="30" width="267" height="158" rx="10" class="fillW sG"/>
<text x="422" y="21" class="bn b tR" text-anchor="middle">ঢিলা সংযোগ</text>
<rect x="299" y="104" width="92" height="28" rx="5" class="fillRed sR"/>
<rect x="453" y="104" width="92" height="28" rx="5" class="fillRed sR"/>
<rect x="391" y="111" width="28" height="14" rx="" class="" style="fill:#d98b4a;stroke:#8a5a17"/>
<rect x="427" y="111" width="26" height="14" rx="" class="" style="fill:#d98b4a;stroke:#8a5a17"/>
<circle cx="423" cy="121" r="20" class="s2" style="fill:#ffb37a;stroke:none;opacity:.6"/>
<line x1="417" y1="123" x2="429" y2="123" class="sR s1" style="stroke-width:3"/>
<path d="M413 92 q-5 -6.0 0 -12.0 q5 -6.0 0 -12.0" class="hl s2"/>
<path d="M423 92 q-5 -6.0 0 -12.0 q5 -6.0 0 -12.0" class="hl s2"/>
<path d="M433 92 q-5 -6.0 0 -12.0 q5 -6.0 0 -12.0" class="hl s2"/>
<text x="422" y="58" class="bn small tR s1" text-anchor="middle">বাড়তি রোধ R → I²R তাপ</text>
<text x="422" y="170" class="bn small tR s3" text-anchor="middle">আস্তরণ পুড়ে যেতে পারে</text>
<path d="M377 104 h14 v28 h-10 z" class="s3" style="fill:#4a3a34;stroke:none"/>
<path d="M467 104 h-14 v28 h9 z" class="s3" style="fill:#4a3a34;stroke:none"/>
<text x="38" y="96" class="bn small" text-anchor="middle">আস্তরণ</text>
</svg>
:::

::: example বাড়তি উদাহরণ ২: ঢিলা প্লাগের তাপ
একটি হিটার $10\,\mathrm{A}$ বিদ্যুৎ নেয়। প্লাগের সংযোগের রোধ ভালো অবস্থায় $0.01\,\Omega$, ঢিলা হলে $0.5\,\Omega$। দুই ক্ষেত্রে সংযোগে তাপ উৎপাদনের হার কত?

::: sol
**দেওয়া আছে:** $I = 10\,\mathrm{A}$, $R_1 = 0.01\,\Omega$, $R_2 = 0.5\,\Omega$

**সূত্র:** $P = I^2R$

$$\begin{aligned}
P_1 &= (10)^2\times0.01\,\mathrm{W} = 1\,\mathrm{W} \\
P_2 &= (10)^2\times0.5\,\mathrm{W} = 50\,\mathrm{W}
\end{aligned}$$

**উত্তর:** ভালো সংযোগে $1\,\mathrm{W}$, ঢিলা সংযোগে $50\,\mathrm{W}$। ছোট্ট একটি জায়গায় $50\,\mathrm{W}$ তাপ প্লাস্টিক পোড়ানোর জন্য যথেষ্ট।
:::
:::

### (c) আর্দ্রতা

পানি বিদ্যুৎ পরিবহন করে। তাই ভেজা জায়গায় বিপদ তিন দিক থেকে আসে।

::: cards পানি ও বিদ্যুৎ একসাথে কেন নয়
- **বর্তনীতে পানি ঢুকলে**
  পানি দুই তারের মাঝে পরিবাহী পথ বানায়, ফলে শর্ট সার্কিট হতে পারে।
- **যন্ত্র পানিতে পড়লে**
  হেয়ার ড্রায়ার বা ইস্ত্রি পানিতে পড়ে গেলে সেই পানি ছুঁলেই শক লাগে।
- **শরীর ভেজা থাকলে**
  চামড়ার রোধ হাজার গুণ কমে, প্রবাহ হাজার গুণ বাড়ে।
:::

**করণীয়:** ভেজা হাতে সুইচ বা প্লাগ ধরবে না। বেসিন, বালতি বা বাথরুমের কাছে হেয়ার ড্রায়ার ও ইস্ত্রি ব্যবহার করবে না।
