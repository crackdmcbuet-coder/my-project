### (ক) শ্রেণিসংযোগ বর্তনী

::: concept রেলগাড়ির বগির মতো
রেলগাড়িতে একটি বগির পেছনে আরেকটি বগি জোড়া থাকে। এক বগি থেকে পরেরটিতে যাওয়ার একটিই রাস্তা। শ্রেণিসংযোগেও বাল্ব বা যন্ত্রগুলো এভাবে একটির পর একটি বসে। প্রবাহকে সবগুলোর ভেতর দিয়ে পরপর যেতেই হয়।
:::

::: fig চিত্র: একটির শেষ প্রান্তের সাথে পরেরটির শুরুর প্রান্ত জোড়া
<svg viewBox="0 0 510 112" width="480" class="anim">
<line x1="0" y1="60" x2="38" y2="60"/>
<g class="s1">
<rect x="38" y="40" width="104" height="40" rx="8" class="fillA sA"/>
<text x="90" y="65" class="bn b" text-anchor="middle">প্রথমটি</text>
</g>
<g class="s1">
<line x1="142" y1="60" x2="198" y2="60"/>
</g>
<g class="s2">
<circle cx="170" cy="60" r="3.4" class="dot"/>
</g>
<g class="s2">
<rect x="198" y="40" width="104" height="40" rx="8" class="fillB sB"/>
<text x="250" y="65" class="bn b" text-anchor="middle">দ্বিতীয়টি</text>
</g>
<g class="s2">
<line x1="302" y1="60" x2="358" y2="60"/>
</g>
<g class="s3">
<circle cx="330" cy="60" r="3.4" class="dot"/>
</g>
<g class="s3">
<rect x="358" y="40" width="104" height="40" rx="8" class="fillC sC"/>
<text x="410" y="65" class="bn b" text-anchor="middle">তৃতীয়টি</text>
</g>
<g class="s3">
<line x1="462" y1="60" x2="500" y2="60"/>
</g>
<text x="170" y="104" class="bn small" text-anchor="middle">শেষ প্রান্ত + পরের শুরু</text>
<text x="330" y="104" class="bn small" text-anchor="middle">শেষ প্রান্ত + পরের শুরু</text>
<line x1="170" y1="90" x2="170" y2="66" class="lead"/>
<line x1="330" y1="90" x2="330" y2="66" class="lead"/>
</svg>
:::

::: formula শ্রেণিসংযোগ বা অনুক্রম সংযোগ (series connection)
রোধ, তড়িৎযন্ত্র বা উপকরণগুলো যদি পর্যায়ক্রমে এমনভাবে যুক্ত থাকে যে প্রথমটির এক প্রান্তের সাথে দ্বিতীয়টির এক প্রান্ত, দ্বিতীয়টির অপর প্রান্তের সাথে তৃতীয়টির এক প্রান্ত জোড়া লাগে এবং বাকিগুলোও এভাবে চলে, তবে তাকে **শ্রেণিসংযোগ** বলে। একে **সিরিজ সংযোগ**ও বলা হয়।
:::

নিচের চিত্রে বাল্ব $R_1$ ও $R_2$, অ্যামিটার A এবং চাবি $K$ একই লুপে পরপর যুক্ত। পাঠ্যবইয়ের চিত্রে চাবিটি খোলা আঁকা। প্রবাহ দেখানোর জন্য এখানে চাবি বন্ধ করা হয়েছে।

::: fig চিত্র ৯.৫: শ্রেণিসংযোগ বর্তনী (কমলা তীর = প্রচলিত তড়িৎ প্রবাহের দিক)
<svg viewBox="0 0 490 310" width="450" class="anim">
<line x1="100" y1="80" x2="100" y2="215"/><line x1="400" y1="80" x2="400" y2="215"/><line x1="100" y1="80" x2="400" y2="80"/><line x1="100" y1="215" x2="183" y2="215"/><line x1="207" y1="215" x2="299" y2="215"/><line x1="331" y1="215" x2="400" y2="215"/>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.00s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.88s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-1.75s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-2.62s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-3.50s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-4.38s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-5.25s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-6.12s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle>
<line x1="196.383" y1="68.5285" x2="200.479" y2="65.6606" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="189.08" y1="62.1799" x2="191.35" y2="57.7249" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="180" y1="60" x2="180" y2="55" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="170.92" y1="62.1799" x2="168.65" y2="57.7249" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="163.617" y1="68.5285" x2="159.521" y2="65.6606" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="163.617" y1="91.4715" x2="159.521" y2="94.3394" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="170.92" y1="97.8201" x2="168.65" y2="102.275" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="180" y1="100" x2="180" y2="105" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="189.08" y1="97.8201" x2="191.35" y2="102.275" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="196.383" y1="91.4715" x2="200.479" y2="94.3394" style="stroke:#e0c46a;stroke-width:1.2"/><circle cx="180" cy="80" r="16" style="fill:#fff6cf;stroke:#17202e"/><path d="M164.0 80.0 L172.0 80.0 C172.0 67.0 180.0 67.0 180.0 83.0 C180.0 67.0 188.0 67.0 188.0 80.0 L196.0 80.0" style="stroke:#b7791f"/>
<line x1="336.383" y1="68.5285" x2="340.479" y2="65.6606" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="329.08" y1="62.1799" x2="331.35" y2="57.7249" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="320" y1="60" x2="320" y2="55" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="310.92" y1="62.1799" x2="308.65" y2="57.7249" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="303.617" y1="68.5285" x2="299.521" y2="65.6606" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="303.617" y1="91.4715" x2="299.521" y2="94.3394" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="310.92" y1="97.8201" x2="308.65" y2="102.275" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="320" y1="100" x2="320" y2="105" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="329.08" y1="97.8201" x2="331.35" y2="102.275" style="stroke:#e0c46a;stroke-width:1.2"/><line x1="336.383" y1="91.4715" x2="340.479" y2="94.3394" style="stroke:#e0c46a;stroke-width:1.2"/><circle cx="320" cy="80" r="16" style="fill:#fff6cf;stroke:#17202e"/><path d="M304.0 80.0 L312.0 80.0 C312.0 67.0 320.0 67.0 320.0 83.0 C320.0 67.0 328.0 67.0 328.0 80.0 L336.0 80.0" style="stroke:#b7791f"/>
<circle cx="100" cy="148" r="17" class="fillA sA"/><text x="100" y="153.5" class="num b tA" text-anchor="middle">A</text>
<line x1="183" y1="208" x2="183" y2="222" style="stroke-width:3.4"/><line x1="191" y1="201" x2="191" y2="229" class="sR" style="stroke-width:2"/><line x1="199" y1="208" x2="199" y2="222" style="stroke-width:3.4"/><line x1="207" y1="201" x2="207" y2="229" class="sR" style="stroke-width:2"/><line x1="191" y1="215" x2="199" y2="215"/><text x="173" y="206" class="num b" text-anchor="middle">−</text><text x="218" y="206" class="num b tR" text-anchor="middle">+</text>
<circle cx="299" cy="215" r="3" class="dot"/><circle cx="331" cy="215" r="3" class="dot"/><line x1="299" y1="215" x2="331" y2="215" class="sC" style="stroke-width:2.6"/>
<text x="113" y="126" class="num b tR" text-anchor="middle">+</text>
<text x="113" y="182" class="num b" text-anchor="middle">−</text>
<text x="180" y="42" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">1</tspan></text>
<text x="320" y="42" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">2</tspan></text>
<text x="180" y="126" class="bn" text-anchor="middle">বাল্ব</text>
<text x="320" y="126" class="bn" text-anchor="middle">বাল্ব</text>
<text x="195" y="249" class="bn" text-anchor="middle">কোষ</text>
<text x="315" y="249" class="bn" text-anchor="middle">সুইচ (চাবি)</text>
<text x="315" y="203" class="lbl" text-anchor="middle">K</text>
<text x="76" y="153" class="bn" text-anchor="end">অ্যামিটার</text>
<g class="s1">
<polygon points="359,209 372,215 359,221" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s2">
<polygon points="394,176 400,163 406,176" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s3">
<polygon points="394,116 400,103 406,116" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s4">
<polygon points="368,74 355,80 368,86" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s5">
<polygon points="256,74 243,80 256,86" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s6">
<polygon points="134,74 121,80 134,86" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s7">
<polygon points="94,194 100,207 106,194" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s8">
<polygon points="129,209 142,215 129,221" style="fill:#e8590c;stroke:none"/>
</g>
<g class="s9">
<rect x="150" y="274" width="200" height="28" rx="7" class="fillB sB"/><text x="250" y="293" class="bn" text-anchor="middle">সব জায়গায় একই প্রবাহ</text>
</g>
</svg>
:::

::: steps প্রবাহ কোন পথে ঘোরে
1. **কোষের + প্রান্ত:** এখান থেকে বেরিয়ে প্রবাহ বন্ধ চাবি $K$ পার হয়।
2. **ডান বাহু:** প্রবাহ উপরে ওঠে।
3. **দুটি বাল্ব:** আগে $R_2$, তারপর $R_1$-এর ভেতর দিয়ে যায়।
4. **অ্যামিটার:** + প্রান্ত দিয়ে ঢুকে − প্রান্ত দিয়ে বের হয়।
5. **কোষের − প্রান্ত:** ঘুরে আবার কোষে ফিরে আসে।
:::

::: cards শ্রেণিসংযোগের দুটি নিয়ম
- **প্রবাহ একই**
  পথ একটিই। তাই বর্তনীর সব অংশে সব সময় একই পরিমাণ তড়িৎ প্রবাহ চলে।
- **বিভব পার্থক্য ভিন্ন হতে পারে**
  $R_1$ ও $R_2$-এর রোধ আলাদা হলে তাদের দুই প্রান্তের বিভব পার্থক্যও আলাদা হয়।
:::

::: warn "প্রথম বাল্বে প্রবাহ খরচ হয়ে যায়" — ভুল ধারণা
অনেকে ভাবে, প্রথম বাল্ব কিছু প্রবাহ খেয়ে ফেলে, তাই পরেরটি কম পায়। তা নয়। পাইপের এক মুখ দিয়ে যত পানি ঢোকে, অন্য মুখ দিয়ে ততটাই বের হয়। শ্রেণিসংযোগেও সব জায়গায় প্রবাহ সমান।
:::

#### অ্যামিটার কেন শ্রেণিতে, আর তার + প্রান্ত কোথায়

অ্যামিটার তড়িৎ প্রবাহ মাপে। যে প্রবাহ মাপব, তাকে যন্ত্রটির ভেতর দিয়েই যেতে হবে। তাই অ্যামিটার অন্যান্য উপকরণের সাথে **শ্রেণিতে** বসে।

অ্যামিটারের গায়ে + ও − চিহ্ন থাকলে **+ প্রান্তটি অবশ্যই কোষের ধনাত্মক প্রান্তের দিকে** যুক্ত করতে হবে। কোষের যে প্রান্ত থেকে ইলেকট্রন বের হয়, সেটি ঋণাত্মক প্রান্ত। অ্যামিটারের + যাবে ঠিক তার বিপরীত প্রান্তে।

::: example বাড়তি উদাহরণ ৪: শ্রেণিতে বিভব পার্থক্য (পাঠ্যবইয়ের বাইরে)
$10$ ও'ম ও $20$ ও'ম রোধের দুটি বাল্ব শ্রেণিতে যুক্ত। অ্যামিটারে পাঠ $0.5$ অ্যাম্পিয়ার। প্রতিটি বাল্বের দুই প্রান্তের বিভব পার্থক্য কত?

::: sol
**দেওয়া আছে:** $R_1 = 10$ ও'ম, $R_2 = 20$ ও'ম। শ্রেণিসংযোগ বলে দুটিতেই প্রবাহ $I = 0.5$ অ্যাম্পিয়ার।

**সূত্র:** ও'মের সূত্র $I = \dfrac{V}{R}$ থেকে $V = I \times R$।

$$\begin{aligned}
\text{প্রথম বাল্বে, } V &= 0.5 \times 10 = 5 \text{ ভোল্ট} \\
\text{দ্বিতীয় বাল্বে, } V &= 0.5 \times 20 = 10 \text{ ভোল্ট}
\end{aligned}$$

::: fig চিত্র: একই প্রবাহ, কিন্তু বিভব পার্থক্য ভিন্ন (কোন বাল্ব কত উজ্জ্বল, তা এখানে দেখানো হয়নি)
<svg viewBox="0 0 440 262" width="380" class="anim">
<line x1="100" y1="80" x2="100" y2="215"/><line x1="400" y1="80" x2="400" y2="215"/><line x1="100" y1="80" x2="400" y2="80"/><line x1="100" y1="215" x2="183" y2="215"/><line x1="207" y1="215" x2="299" y2="215"/><line x1="331" y1="215" x2="400" y2="215"/>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.00s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.88s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-1.75s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-2.62s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-3.50s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-4.38s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-5.25s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#f59f00;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-6.12s" repeatCount="indefinite" path="M210 215 L400 215 L400 80 L100 80 L100 215 L210 215"/></circle>
<line x1="196.383" y1="68.5285" x2="204.575" y2="62.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="189.08" y1="62.1799" x2="193.62" y2="53.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="180" y1="60" x2="180" y2="50" style="stroke:#f5a301;stroke-width:2"/><line x1="170.92" y1="62.1799" x2="166.38" y2="53.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="163.617" y1="68.5285" x2="155.425" y2="62.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="163.617" y1="91.4715" x2="155.425" y2="97.2073" style="stroke:#f5a301;stroke-width:2"/><line x1="170.92" y1="97.8201" x2="166.38" y2="106.73" style="stroke:#f5a301;stroke-width:2"/><line x1="180" y1="100" x2="180" y2="110" style="stroke:#f5a301;stroke-width:2"/><line x1="189.08" y1="97.8201" x2="193.62" y2="106.73" style="stroke:#f5a301;stroke-width:2"/><line x1="196.383" y1="91.4715" x2="204.575" y2="97.2073" style="stroke:#f5a301;stroke-width:2"/><circle cx="180" cy="80" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M164.0 80.0 L172.0 80.0 C172.0 67.0 180.0 67.0 180.0 83.0 C180.0 67.0 188.0 67.0 188.0 80.0 L196.0 80.0" style="stroke:#d9480f"/>
<line x1="336.383" y1="68.5285" x2="344.575" y2="62.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="329.08" y1="62.1799" x2="333.62" y2="53.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="320" y1="60" x2="320" y2="50" style="stroke:#f5a301;stroke-width:2"/><line x1="310.92" y1="62.1799" x2="306.38" y2="53.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="303.617" y1="68.5285" x2="295.425" y2="62.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="303.617" y1="91.4715" x2="295.425" y2="97.2073" style="stroke:#f5a301;stroke-width:2"/><line x1="310.92" y1="97.8201" x2="306.38" y2="106.73" style="stroke:#f5a301;stroke-width:2"/><line x1="320" y1="100" x2="320" y2="110" style="stroke:#f5a301;stroke-width:2"/><line x1="329.08" y1="97.8201" x2="333.62" y2="106.73" style="stroke:#f5a301;stroke-width:2"/><line x1="336.383" y1="91.4715" x2="344.575" y2="97.2073" style="stroke:#f5a301;stroke-width:2"/><circle cx="320" cy="80" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M304.0 80.0 L312.0 80.0 C312.0 67.0 320.0 67.0 320.0 83.0 C320.0 67.0 328.0 67.0 328.0 80.0 L336.0 80.0" style="stroke:#d9480f"/>
<circle cx="100" cy="148" r="17" class="fillA sA"/><text x="100" y="153.5" class="num b tA" text-anchor="middle">A</text>
<line x1="183" y1="208" x2="183" y2="222" style="stroke-width:3.4"/><line x1="191" y1="201" x2="191" y2="229" class="sR" style="stroke-width:2"/><line x1="199" y1="208" x2="199" y2="222" style="stroke-width:3.4"/><line x1="207" y1="201" x2="207" y2="229" class="sR" style="stroke-width:2"/><line x1="191" y1="215" x2="199" y2="215"/><text x="173" y="206" class="num b" text-anchor="middle">−</text><text x="218" y="206" class="num b tR" text-anchor="middle">+</text>
<circle cx="299" cy="215" r="3" class="dot"/><circle cx="331" cy="215" r="3" class="dot"/><line x1="299" y1="215" x2="331" y2="215" class="sC" style="stroke-width:2.6"/>
<text x="113" y="126" class="num b tR" text-anchor="middle">+</text>
<text x="113" y="182" class="num b" text-anchor="middle">−</text>
<text x="180" y="126" class="bn" text-anchor="middle">10 ও'ম</text>
<text x="320" y="126" class="bn" text-anchor="middle">20 ও'ম</text>
<text x="180" y="42" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">1</tspan></text>
<text x="320" y="42" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">2</tspan></text>
<g class="s2">
<rect x="140" y="138" width="80" height="26" rx="7" class="fillD sD"/><text x="180" y="156" class="num b tD" text-anchor="middle">V = 5 V</text>
</g>
<g class="s3">
<rect x="280" y="138" width="80" height="26" rx="7" class="fillD sD"/><text x="320" y="156" class="num b tD" text-anchor="middle">V = 10 V</text>
</g>
<g class="s1">
<text x="76" y="153" class="num b tA" text-anchor="end">I = 0.5 A</text>
</g>
<text x="195" y="249" class="bn" text-anchor="middle">কোষ</text>
<text x="315" y="249" class="bn" text-anchor="middle">চাবি (বন্ধ)</text>
<polygon points="394,156 400,143 406,156" style="fill:#e8590c;stroke:none"/>
<polygon points="256,74 243,80 256,86" style="fill:#e8590c;stroke:none"/>
</svg>
:::

**উত্তর:** $5$ ভোল্ট ও $10$ ভোল্ট। প্রবাহ এক হলেও বিভব পার্থক্য আলাদা।
:::
:::

### (খ) সমান্তরাল সংযোগ বর্তনী

::: concept নদীর ভাগ হওয়া ধারার মতো
একটি নদী চরের সামনে এসে দুই ধারায় ভাগ হলো। চর পেরিয়ে ধারা দুটি আবার এক হলো। সব পানি এক ধারায় যায়নি; কিছু গেছে ডান দিকে, কিছু বাঁ দিকে। সমান্তরাল সংযোগে প্রবাহও এভাবে একটি বিন্দুতে ভাগ হয়, পরে আরেকটি বিন্দুতে মিলে যায়।
:::

::: formula সমান্তরাল সংযোগ (parallel connection)
দুই বা তার বেশি রোধ, উপকরণ বা যন্ত্রের সবগুলোর এক প্রান্ত যদি একটি সাধারণ বিন্দুতে এবং অপর প্রান্তগুলো অন্য একটি সাধারণ বিন্দুতে যুক্ত থাকে, তবে তাকে **সমান্তরাল সংযোগ** বলে।
:::

::: fig চিত্র ৯.৬: সমান্তরাল বর্তনী (কমলা = মূল প্রবাহ, নীল ও সবুজ = দুই শাখার প্রবাহ)
<svg viewBox="0 0 500 312" width="400" class="anim">
<line x1="110" y1="55" x2="110" y2="270"/><line x1="390" y1="55" x2="390" y2="270"/>
<line x1="110" y1="55" x2="390" y2="55"/>
<line x1="110" y1="125" x2="390" y2="125"/>
<line x1="110" y1="195" x2="390" y2="195"/>
<line x1="110" y1="270" x2="178" y2="270"/><line x1="202" y1="270" x2="299" y2="270"/><line x1="331" y1="270" x2="390" y2="270"/>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.00s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-1.17s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-2.33s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-3.50s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-4.67s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-5.83s" repeatCount="indefinite" path="M205 270 L390 270 L390 125 L110 125 L110 270 L205 270"/></circle>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-0.00s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-0.92s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-1.83s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-2.75s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-3.67s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.5s" repeatCount="indefinite"/><animateMotion dur="5.5s" begin="-4.58s" repeatCount="indefinite" path="M205 270 L390 270 L390 195 L110 195 L110 270 L205 270"/></circle>
<line x1="266.383" y1="113.528" x2="274.575" y2="107.793" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="107.18" x2="263.62" y2="98.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="105" x2="250" y2="95" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="107.18" x2="236.38" y2="98.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="113.528" x2="225.425" y2="107.793" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="136.472" x2="225.425" y2="142.207" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="142.82" x2="236.38" y2="151.73" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="145" x2="250" y2="155" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="142.82" x2="263.62" y2="151.73" style="stroke:#f5a301;stroke-width:2"/><line x1="266.383" y1="136.472" x2="274.575" y2="142.207" style="stroke:#f5a301;stroke-width:2"/><circle cx="250" cy="125" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M234.0 125.0 L242.0 125.0 C242.0 112.0 250.0 112.0 250.0 128.0 C250.0 112.0 258.0 112.0 258.0 125.0 L266.0 125.0" style="stroke:#d9480f"/>
<line x1="266.383" y1="183.528" x2="274.575" y2="177.793" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="177.18" x2="263.62" y2="168.27" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="175" x2="250" y2="165" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="177.18" x2="236.38" y2="168.27" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="183.528" x2="225.425" y2="177.793" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="206.472" x2="225.425" y2="212.207" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="212.82" x2="236.38" y2="221.73" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="215" x2="250" y2="225" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="212.82" x2="263.62" y2="221.73" style="stroke:#f5a301;stroke-width:2"/><line x1="266.383" y1="206.472" x2="274.575" y2="212.207" style="stroke:#f5a301;stroke-width:2"/><circle cx="250" cy="195" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M234.0 195.0 L242.0 195.0 C242.0 182.0 250.0 182.0 250.0 198.0 C250.0 182.0 258.0 182.0 258.0 195.0 L266.0 195.0" style="stroke:#d9480f"/>
<line x1="178" y1="263" x2="178" y2="277" style="stroke-width:3.4"/><line x1="186" y1="256" x2="186" y2="284" class="sR" style="stroke-width:2"/><line x1="194" y1="263" x2="194" y2="277" style="stroke-width:3.4"/><line x1="202" y1="256" x2="202" y2="284" class="sR" style="stroke-width:2"/><line x1="186" y1="270" x2="194" y2="270"/><text x="168" y="261" class="num b" text-anchor="middle">−</text><text x="213" y="261" class="num b tR" text-anchor="middle">+</text>
<circle cx="299" cy="270" r="3" class="dot"/><circle cx="331" cy="270" r="3" class="dot"/><line x1="299" y1="270" x2="331" y2="270" class="sC" style="stroke-width:2.6"/>
<circle cx="110" cy="125" r="3.4" class="dot"/>
<circle cx="110" cy="195" r="3.4" class="dot"/>
<circle cx="390" cy="125" r="3.4" class="dot"/>
<circle cx="390" cy="195" r="3.4" class="dot"/>
<circle cx="250" cy="55" r="17" class="fillD sD"/><text x="250" y="60.5" class="num b tD" text-anchor="middle">V</text>
<text x="222" y="47" class="num b" text-anchor="middle">−</text>
<text x="278" y="47" class="num b tR" text-anchor="middle">+</text>
<text x="250" y="28" class="bn" text-anchor="middle">ভোল্টমিটার</text>
<text x="290" y="113" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">1</tspan></text>
<text x="290" y="183" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">2</tspan></text>
<text x="210" y="113" class="bn" text-anchor="middle">বাল্ব</text>
<text x="210" y="183" class="bn" text-anchor="middle">বাল্ব</text>
<text x="190" y="304" class="bn" text-anchor="middle">কোষ</text>
<text x="315" y="304" class="bn" text-anchor="middle">চাবি (বন্ধ)</text>
<text x="315" y="258" class="lbl" text-anchor="middle">K</text>
<text x="404" y="286" class="lbl" text-anchor="middle">Z</text>
<g class="s1">
<polygon points="356,264 369,270 356,276" style="fill:#e8590c;stroke:none"/><polygon points="384,241 390,228 396,241" style="fill:#e8590c;stroke:none"/><text x="406" y="240" class="bn small tB" text-anchor="start">মূল প্রবাহ</text>
</g>
<g class="s2">
<polygon points="344,189 331,195 344,201" style="fill:#18794e;stroke:none"/><polygon points="166,189 153,195 166,201" style="fill:#18794e;stroke:none"/><text x="338" y="183" class="lbl tC" text-anchor="middle">I<tspan dy="4" style="font-size:11px">2</tspan></text>
</g>
<g class="s3">
<polygon points="384,168 390,155 396,168" style="fill:#1b6ca8;stroke:none"/><polygon points="344,119 331,125 344,131" style="fill:#1b6ca8;stroke:none"/><polygon points="166,119 153,125 166,131" style="fill:#1b6ca8;stroke:none"/><polygon points="104,156 110,169 116,156" style="fill:#1b6ca8;stroke:none"/><text x="338" y="113" class="lbl tA" text-anchor="middle">I<tspan dy="4" style="font-size:11px">1</tspan></text>
</g>
<g class="s4">
<polygon points="104,229 110,242 116,229" style="fill:#e8590c;stroke:none"/><polygon points="134,264 147,270 134,276" style="fill:#e8590c;stroke:none"/><text x="96" y="240" class="bn small tB" text-anchor="end">আবার মিলিত</text>
</g>
</svg>
:::

এখানে $I_1$ ও $I_2$ হলো দুই বাল্বের শাখার প্রবাহ। পাঠ্যবইয়ের চিত্রে চাবি খোলা আঁকা; প্রবাহ দেখাতে আমরা বন্ধ করেছি। ভোল্টমিটারের ভেতর দিয়ে প্রবাহ অতি সামান্য, তাই সেখানে তীর দেওয়া হয়নি (এই তথ্যটি পাঠ্যবইয়ের বাইরের)।

::: steps প্রবাহ কীভাবে ভাগ হয় ও মেলে
1. **বের হওয়া:** কোষের + প্রান্ত থেকে চাবি $K$ হয়ে প্রবাহ ডান দিকের তারে আসে।
2. **ভাগ হওয়া:** ডান তারের সংযোগ বিন্দুতে কিছু প্রবাহ $R_2$-এর পথে, বাকিটা $R_1$-এর পথে যায়।
3. **বাল্ব জ্বলা:** দুটি শাখায় আলাদা প্রবাহ দুটি বাল্ব জ্বালায়।
4. **মিলে যাওয়া:** বাঁ দিকের তারে প্রবাহ দুটি মিলে কোষের − প্রান্তে ফেরে।
:::

::: cards সমান্তরাল সংযোগের দুটি নিয়ম
- **প্রবাহ ভিন্ন ভিন্ন**
  প্রতিটি উপকরণের ভেতর দিয়ে আলাদা প্রবাহ চলে। যে শাখায় রোধ কম, সেখানে প্রবাহ বেশি। রোধ সমান হলে শাখার প্রবাহও সমান।
- **বিভব পার্থক্য একই**
  সবগুলোর দুই প্রান্ত একই দুটি সাধারণ বিন্দুতে। তাই সবার বিভব পার্থক্য সমান।
:::

::: tip মনে রাখার ছন্দ
**শ্রেণিতে প্রবাহ সমান, সমান্তরালে ভোল্ট সমান।** অর্থাৎ এক পথে এক প্রবাহ, আর একই দুই বিন্দুতে একই বিভব পার্থক্য।
:::

#### ভোল্টমিটার কেন সমান্তরালে

ভোল্টমিটার মাপে **দুই বিন্দুর** বিভব পার্থক্য। তাই যন্ত্রটির দুই প্রান্ত সেই দুই বিন্দুতেই ছোঁয়াতে হয়। এতে ভোল্টমিটার আপনা থেকেই রোধকের সমান্তরালে বসে যায়।

::: warn ভোল্টমিটারের প্রান্ত উল্টো লাগিও না
ভোল্টমিটারের + প্রান্ত কোষের ধনাত্মক প্রান্ত বা ধনাত্মক বিভবের অংশের সাথে যুক্ত করতে হবে। উল্টো লাগালে যন্ত্রটি নষ্ট হয়ে যেতে পারে।
:::

::: example বাড়তি উদাহরণ ৫: সমান্তরালে প্রবাহ (পাঠ্যবইয়ের বাইরে)
$6$ ও'ম ও $12$ ও'ম রোধের দুটি বাল্ব $6$ ভোল্টের কোষের সাথে সমান্তরালে যুক্ত। কোন বাল্বে কত প্রবাহ চলবে?

::: sol
**দেওয়া আছে:** $R_1 = 6$ ও'ম, $R_2 = 12$ ও'ম। সমান্তরাল সংযোগ বলে দুটিরই বিভব পার্থক্য $V = 6$ ভোল্ট।

**সূত্র:** $I = \dfrac{V}{R}$

$$\begin{aligned}
\text{প্রথম বাল্বে, } I_1 &= \frac{6}{6} = 1 \text{ অ্যাম্পিয়ার} \\
\text{দ্বিতীয় বাল্বে, } I_2 &= \frac{6}{12} = 0.5 \text{ অ্যাম্পিয়ার}
\end{aligned}$$

দুই শাখার প্রবাহ মিলে মূল তারে আসে $1 + 0.5 = 1.5$ অ্যাম্পিয়ার।

::: fig চিত্র: একই বিভব পার্থক্য, কিন্তু প্রবাহ ভিন্ন (কোন বাল্ব কত উজ্জ্বল, তা এখানে দেখানো হয়নি)
<svg viewBox="0 0 470 240" width="440" class="anim">
<line x1="110" y1="50" x2="110" y2="195"/><line x1="390" y1="50" x2="390" y2="195"/>
<line x1="110" y1="50" x2="390" y2="50"/>
<line x1="110" y1="120" x2="390" y2="120"/>
<line x1="110" y1="195" x2="178" y2="195"/><line x1="202" y1="195" x2="299" y2="195"/><line x1="331" y1="195" x2="390" y2="195"/>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-0.00s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-1.17s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-2.33s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-3.50s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-4.67s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#74b9ff;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="7s" repeatCount="indefinite"/><animateMotion dur="7s" begin="-5.83s" repeatCount="indefinite" path="M205 195 L390 195 L390 50 L110 50 L110 195 L205 195"/></circle>
<circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.86s" repeatCount="indefinite"/><animateMotion dur="5.86s" begin="-0.00s" repeatCount="indefinite" path="M205 195 L390 195 L390 120 L110 120 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.86s" repeatCount="indefinite"/><animateMotion dur="5.86s" begin="-1.95s" repeatCount="indefinite" path="M205 195 L390 195 L390 120 L110 120 L110 195 L205 195"/></circle><circle cx="0" cy="0" r="4" opacity="0" style="fill:#69db7c;stroke:#c2410c;stroke-width:.8"><animate attributeName="opacity" values="1;1" dur="5.86s" repeatCount="indefinite"/><animateMotion dur="5.86s" begin="-3.91s" repeatCount="indefinite" path="M205 195 L390 195 L390 120 L110 120 L110 195 L205 195"/></circle>
<line x1="266.383" y1="38.5285" x2="274.575" y2="32.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="32.1799" x2="263.62" y2="23.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="30" x2="250" y2="20" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="32.1799" x2="236.38" y2="23.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="38.5285" x2="225.425" y2="32.7927" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="61.4715" x2="225.425" y2="67.2073" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="67.8201" x2="236.38" y2="76.7302" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="70" x2="250" y2="80" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="67.8201" x2="263.62" y2="76.7302" style="stroke:#f5a301;stroke-width:2"/><line x1="266.383" y1="61.4715" x2="274.575" y2="67.2073" style="stroke:#f5a301;stroke-width:2"/><circle cx="250" cy="50" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M234.0 50.0 L242.0 50.0 C242.0 37.0 250.0 37.0 250.0 53.0 C250.0 37.0 258.0 37.0 258.0 50.0 L266.0 50.0" style="stroke:#d9480f"/>
<line x1="266.383" y1="108.528" x2="274.575" y2="102.793" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="102.18" x2="263.62" y2="93.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="100" x2="250" y2="90" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="102.18" x2="236.38" y2="93.2698" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="108.528" x2="225.425" y2="102.793" style="stroke:#f5a301;stroke-width:2"/><line x1="233.617" y1="131.472" x2="225.425" y2="137.207" style="stroke:#f5a301;stroke-width:2"/><line x1="240.92" y1="137.82" x2="236.38" y2="146.73" style="stroke:#f5a301;stroke-width:2"/><line x1="250" y1="140" x2="250" y2="150" style="stroke:#f5a301;stroke-width:2"/><line x1="259.08" y1="137.82" x2="263.62" y2="146.73" style="stroke:#f5a301;stroke-width:2"/><line x1="266.383" y1="131.472" x2="274.575" y2="137.207" style="stroke:#f5a301;stroke-width:2"/><circle cx="250" cy="120" r="16" style="fill:#ffe066;stroke:#17202e"/><path d="M234.0 120.0 L242.0 120.0 C242.0 107.0 250.0 107.0 250.0 123.0 C250.0 107.0 258.0 107.0 258.0 120.0 L266.0 120.0" style="stroke:#d9480f"/>
<line x1="178" y1="188" x2="178" y2="202" style="stroke-width:3.4"/><line x1="186" y1="181" x2="186" y2="209" class="sR" style="stroke-width:2"/><line x1="194" y1="188" x2="194" y2="202" style="stroke-width:3.4"/><line x1="202" y1="181" x2="202" y2="209" class="sR" style="stroke-width:2"/><line x1="186" y1="195" x2="194" y2="195"/><text x="168" y="186" class="num b" text-anchor="middle">−</text><text x="213" y="186" class="num b tR" text-anchor="middle">+</text>
<circle cx="299" cy="195" r="3" class="dot"/><circle cx="331" cy="195" r="3" class="dot"/><line x1="299" y1="195" x2="331" y2="195" class="sC" style="stroke-width:2.6"/>
<circle cx="110" cy="120" r="3.4" class="dot"/>
<circle cx="390" cy="120" r="3.4" class="dot"/>
<text x="148" y="39" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">1</tspan></text>
<text x="148" y="109" class="lbl" text-anchor="middle">R<tspan dy="4" style="font-size:11px">2</tspan></text>
<text x="163" y="39" class="bn" text-anchor="start">= 6 ও'ম</text>
<text x="163" y="109" class="bn" text-anchor="start">= 12 ও'ম</text>
<polygon points="384,166 390,153 396,166" style="fill:#e8590c;stroke:none"/>
<g class="s1">
<polygon points="351,44 338,50 351,56" style="fill:#1b6ca8;stroke:none"/><text x="404" y="55" class="num b tA" text-anchor="start">1 A</text>
</g>
<g class="s2">
<polygon points="351,114 338,120 351,126" style="fill:#18794e;stroke:none"/><text x="404" y="125" class="num b tC" text-anchor="start">0.5 A</text>
</g>
<g class="s3">
<text x="404" y="165" class="num b tB" text-anchor="start">1.5 A</text>
</g>
<text x="190" y="229" class="bn" text-anchor="middle">কোষ, 6 V</text>
<text x="315" y="229" class="bn" text-anchor="middle">চাবি (বন্ধ)</text>
</svg>
:::

**উত্তর:** $1$ অ্যাম্পিয়ার ও $0.5$ অ্যাম্পিয়ার।
:::
:::
