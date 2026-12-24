### তড়িৎ ক্ষেত্র ও তড়িৎ বিভবের তুলনা

একই চার্জ $q$ তার চারপাশে ক্ষেত্রও তৈরি করে, বিভবও তৈরি করে। ক্ষেত্র জানায় **বলের** কথা, বিভব জানায় **কাজের** কথা।

::: compare তড়িৎ ক্ষেত্র বনাম তড়িৎ বিভব
| বৈশিষ্ট্য | তড়িৎ ক্ষেত্র $E$ | তড়িৎ বিভব $V$ |
|---|---|---|
| কী বোঝায় | একক ধনাত্মক চার্জের উপর বল | অসীম থেকে একক ধনাত্মক চার্জ আনতে কাজ |
| সংজ্ঞার সূত্র | $E = \dfrac{F}{q_0}$ | $V = \dfrac{W}{q_0}$ |
| রাশির ধরন | ভেক্টর (মান ও দিক) | স্কেলার (শুধু মান ও চিহ্ন) |
| বিন্দু চার্জের জন্য | $k\dfrac{q}{r^2}$ | $k\dfrac{q}{r}$ |
| দূরত্ব দ্বিগুণ হলে | চার ভাগের এক ভাগ | অর্ধেক |
| একক | $\mathrm{N\,C^{-1}}$ | $\mathrm{V}$ বা $\mathrm{J\,C^{-1}}$ |
| একাধিক চার্জ থাকলে | দিক ধরে ভেক্টর যোগ | চিহ্নসহ সাধারণ যোগ |
:::

### ১০.৬.১ বিভব পার্থক্য (Potential Difference)

বৈদ্যুতিক লাইনের গায়ে ‘বিপজ্জনক দশ হাজার ভোল্ট’ লেখা থাকে। এই সতর্কবাণী কেন, আর ইলেকট্রিক শক আসলে কী? দুটি প্রশ্নের উত্তরই বিভব পার্থক্যে।

::: concept পানির তলের সাথে মিল
দুটি পাত্র নল দিয়ে জুড়ে দিলে পানি উঁচু তল থেকে নিচু তলের দিকে যায়। কোন পাত্রে কত পানি আছে তাতে কিছু আসে যায় না, দরকার **তলের পার্থক্য**। তল সমান হলেই প্রবাহ থেমে যায়। চার্জের বেলায় বিভব হলো সেই তলের উচ্চতা।
:::

::: fig চিত্র: বিভব পার্থক্য থাকলে চার্জ চলে, না থাকলে চলে না
<svg viewBox="0 0 560 354" width="500" class="anim">
<rect x="4" y="4" width="552" height="168" rx="8" class="fillW sG s1"/>
<text x="280" y="24" class="bn b tC s1" text-anchor="middle">পার্থক্য আছে → প্রবাহ আছে</text>
<rect x="30" y="46" width="66" height="100" style="fill:#9ccdf3;stroke:none" class="s1"/>
<rect x="176" y="106" width="66" height="40" style="fill:#9ccdf3;stroke:none" class="s1"/>
<rect x="94" y="130" width="84" height="16" style="fill:#9ccdf3;stroke:none" class="s1"/>
<path d="M30 36 V146 H242 V36 M96 36 V130 H176 V36" class="s1"/>
<line x1="108.0" y1="137.0" x2="164.0" y2="137.0" class="arrow aux thick s2"/>
<text x="136" y="122" class="bn small tA s2" text-anchor="middle">পানি</text>
<text x="136" y="163" class="bn small s1" text-anchor="middle">পানির তল অসমান</text>
<rect x="368" y="87" width="80" height="10" style="fill:#d9a066;stroke:#8a5a17" class="s1"/>
<circle cx="340" cy="92" r="34" class="fillR sR s1"/>
<circle cx="476" cy="92" r="34" class="fillA sA s1"/>
<g class="s1"><circle cx="326.0" cy="78.0" r="7" class="fillRed nostroke"/><path d="M322.5 78.0 h7 M326.0 74.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="352.0" cy="78.0" r="7" class="fillRed nostroke"/><path d="M348.5 78.0 h7 M352.0 74.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="326.0" cy="104.0" r="7" class="fillRed nostroke"/><path d="M322.5 104.0 h7 M326.0 100.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="352.0" cy="104.0" r="7" class="fillRed nostroke"/><path d="M348.5 104.0 h7 M352.0 100.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="476.0" cy="92.0" r="7" class="fillRed nostroke"/><path d="M472.5 92.0 h7 M476.0 88.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s2"><circle cx="380.0" cy="92.0" r="6" class="fillRed nostroke"/><path d="M377.0 92.0 h6 M380.0 89.0 v6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;56 0" dur="2s" begin="0s" repeatCount="indefinite"/></g>
<line x1="386.0" y1="76.0" x2="430.0" y2="76.0" class="arrow sR thick s2"/>
<text x="408" y="68" class="bn small tR s2" text-anchor="middle">চার্জ</text>
<text x="340" y="150" class="bn small s1" text-anchor="middle">বেশি বিভব</text>
<text x="476" y="150" class="bn small s1" text-anchor="middle">কম বিভব</text>
<rect x="4" y="182" width="552" height="168" rx="8" class="fillW sG s3"/>
<text x="280" y="202" class="bn b tR s3" text-anchor="middle">পার্থক্য নেই → প্রবাহ নেই</text>
<rect x="30" y="254" width="66" height="70" style="fill:#9ccdf3;stroke:none" class="s3"/>
<rect x="176" y="254" width="66" height="70" style="fill:#9ccdf3;stroke:none" class="s3"/>
<rect x="94" y="308" width="84" height="16" style="fill:#9ccdf3;stroke:none" class="s3"/>
<path d="M30 214 V324 H242 V214 M96 214 V308 H176 V214" class="s3"/>
<text x="136" y="300" class="bn small tA s4" text-anchor="middle">স্থির</text>
<text x="136" y="341" class="bn small s3" text-anchor="middle">পানির তল সমান</text>
<rect x="368" y="265" width="80" height="10" style="fill:#d9a066;stroke:#8a5a17" class="s3"/>
<circle cx="340" cy="270" r="34" class="fillD sD s3"/>
<circle cx="476" cy="270" r="34" class="fillD sD s3"/>
<g class="s3"><circle cx="328.0" cy="270.0" r="7" class="fillRed nostroke"/><path d="M324.5 270.0 h7 M328.0 266.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="352.0" cy="270.0" r="7" class="fillRed nostroke"/><path d="M348.5 270.0 h7 M352.0 266.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="464.0" cy="270.0" r="7" class="fillRed nostroke"/><path d="M460.5 270.0 h7 M464.0 266.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="488.0" cy="270.0" r="7" class="fillRed nostroke"/><path d="M484.5 270.0 h7 M488.0 266.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<text x="408" y="256" class="bn small tR s4" text-anchor="middle">স্থির</text>
<text x="340" y="328" class="bn small s3" text-anchor="middle">সমান বিভব</text>
<text x="476" y="328" class="bn small s3" text-anchor="middle">সমান বিভব</text>
</svg>
:::

| পানির বেলায় | চার্জের বেলায় |
|---|---|
| পানি | চার্জ |
| পানির তলের উচ্চতা | বিভব |
| দুই তলের উচ্চতার পার্থক্য | বিভব পার্থক্য |
| সংযোগকারী নল | পরিবাহী তার (বা তোমার শরীর) |
| পানির স্রোত | বিদ্যুৎ প্রবাহ |

::: formula বিভব পার্থক্য
দুটি বিন্দুর বিভবের বিয়োগফলকে তাদের বিভব পার্থক্য বলে। এক বিন্দু থেকে অন্য বিন্দুতে একক ধনাত্মক চার্জ নিতে যে কাজ হয়, এর মান তার সমান।

$$V_A - V_B = \frac{W}{q}$$

এখানে $W$ হলো $q$ চার্জকে সমবেগে $B$ থেকে $A$ বিন্দুতে নিতে কাজ ($\mathrm{J}$)। বিভব পার্থক্যের এককও ভোল্ট ($\mathrm{V}$)। (পাঠ্যবইয়ে এই সূত্র আলাদা করে লেখা নেই; বিভবের সংজ্ঞা $V = \dfrac{W}{q_0}$ থেকেই এটি আসে।)
:::

যেমন, দুই বিন্দুর বিভব পার্থক্য $2\,\mathrm{V}$ মানে তাদের একটি থেকে অন্যটিতে $1\,\mathrm{C}$ চার্জ নিতে $2\,\mathrm{J}$ কাজ হয়।

::: example বাড়তি উদাহরণ ৪: বিভব পার্থক্য থেকে কাজ
$A$ বিন্দুর বিভব $12\,\mathrm{V}$ এবং $B$ বিন্দুর বিভব $5\,\mathrm{V}$। $3\,\mathrm{C}$ চার্জকে $B$ থেকে $A$ বিন্দুতে নিতে কত কাজ করতে হবে?

::: sol
**দেওয়া আছে:** $V_A = 12\,\mathrm{V}$, $V_B = 5\,\mathrm{V}$, $q = 3\,\mathrm{C}$

**নির্ণেয়:** কাজ $W$

**সূত্র:** $W = q\,(V_A - V_B)$

$$\begin{aligned}
W &= 3\times(12-5) \\
&= 3\times7 \\
&= 21\,\mathrm{J}
\end{aligned}$$

**উত্তর:** $21\,\mathrm{J}$ কাজ করতে হবে।
:::
:::

#### ইলেকট্রিক শক কীভাবে লাগে

::: steps শক লাগার ধাপ
1. **পার্থক্য তৈরি:** যে জায়গাটা তুমি ছুঁয়েছ তার বিভব বেশি, তোমার শরীরের বিভব কম।
2. **পথ তৈরি:** ছোঁয়ামাত্র দুটির মধ্যে চার্জ চলার পথ তৈরি হয়।
3. **প্রবাহ:** বেশি বিভবের জায়গা থেকে চার্জ তোমার শরীরে চলে আসে।
4. **ক্ষতি:** কতটা চার্জ প্রবাহিত হলো, তার উপর ক্ষতির মাত্রা নির্ভর করে। অসতর্ক হলে মৃত্যুও হতে পারে।
:::

যে বস্তু ছুঁয়েছ তার বিভব **ধনাত্মক বা ঋণাত্মক** দুটোই হতে পারে। এক ক্ষেত্রে শরীর থেকে ইলেকট্রন চলে যায়, অন্য ক্ষেত্রে শরীরে ইলেকট্রন আসে। দুটোই বিদ্যুৎ প্রবাহ, পার্থক্য শুধু দিকে; তাই শক দুই ক্ষেত্রেই লাগে।

::: fig চিত্র: ছোঁয়া বস্তুর বিভব $+$ বা $-$, প্রবাহ দুই ক্ষেত্রেই হয়
<svg viewBox="0 0 560 240" width="520" class="anim">
<rect x="4" y="4" width="270" height="232" rx="8" class="fillW sG "/>
<text x="139" y="26" class="bn b tR" text-anchor="middle">(ক) ধনাত্মক বিভবের বস্তু</text>
<rect x="8" y="204" width="262" height="28" class="fillN nostroke"/><line x1="8.0" y1="204.0" x2="270.0" y2="204.0" class="sN thick"/>
<text x="200" y="223" class="bn small" text-anchor="middle">মাটি: 0 V</text>
<path d="M52 146 V204 M34 204 h36" class="thick sG"/>
<circle cx="52" cy="112" r="34" class="fillR sR"/>
<g class=""><circle cx="38.0" cy="100.0" r="7" class="fillRed nostroke"/><path d="M34.5 100.0 h7 M38.0 96.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="66.0" cy="100.0" r="7" class="fillRed nostroke"/><path d="M62.5 100.0 h7 M66.0 96.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="38.0" cy="124.0" r="7" class="fillRed nostroke"/><path d="M34.5 124.0 h7 M38.0 120.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="66.0" cy="124.0" r="7" class="fillRed nostroke"/><path d="M62.5 124.0 h7 M66.0 120.5 v7" style="stroke:#fff;stroke-width:1.8"/></g>
<path d="M200 160 L190 200 M200 160 L210 200" style="stroke:#4b5563;stroke-width:9;stroke-linecap:round;fill:none"/>
<path d="M190 201 h-5 M210 201 h5" style="stroke:#1f2937;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M200 124 L200 158" style="stroke:#3b6ea5;stroke-width:20;stroke-linecap:round;fill:none"/>
<path d="M200 122 L88 112" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M200 122 L219 158" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<circle cx="200" cy="100" r="12" style="fill:#e0ab80;stroke:#7a4b28"/>
<path d="M188 98 a12 12 0 0 1 24 0 q-12 -7 -24 0z" style="fill:#26201c;stroke:none"/>
<g class="s2"><circle cx="166.0" cy="117.0" r="6" class="fillBlue nostroke"/><path d="M163.0 117.0 h6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;-66 -4" dur="2s" begin="0s" repeatCount="indefinite"/></g>
<line x1="162.0" y1="92.0" x2="104.0" y2="92.0" class="arrow sA thick s2"/>
<text x="139" y="54" class="bn small tA b s2" text-anchor="middle">ইলেকট্রন শরীর থেকে যায়</text>
<line x1="134.0" y1="60.0" x2="134.0" y2="84.0" class="lead s2"/>
<rect x="286" y="4" width="270" height="232" rx="8" class="fillW sG "/>
<text x="421" y="26" class="bn b tA" text-anchor="middle">(খ) ঋণাত্মক বিভবের বস্তু</text>
<rect x="290" y="204" width="262" height="28" class="fillN nostroke"/><line x1="290.0" y1="204.0" x2="552.0" y2="204.0" class="sN thick"/>
<text x="482" y="223" class="bn small" text-anchor="middle">মাটি: 0 V</text>
<path d="M334 146 V204 M316 204 h36" class="thick sG"/>
<circle cx="334" cy="112" r="34" class="fillA sA"/>
<g class=""><circle cx="320.0" cy="100.0" r="7" class="fillBlue nostroke"/><path d="M316.5 100.0 h7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="348.0" cy="100.0" r="7" class="fillBlue nostroke"/><path d="M344.5 100.0 h7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="320.0" cy="124.0" r="7" class="fillBlue nostroke"/><path d="M316.5 124.0 h7" style="stroke:#fff;stroke-width:1.8"/></g>
<g class=""><circle cx="348.0" cy="124.0" r="7" class="fillBlue nostroke"/><path d="M344.5 124.0 h7" style="stroke:#fff;stroke-width:1.8"/></g>
<path d="M482 160 L472 200 M482 160 L492 200" style="stroke:#4b5563;stroke-width:9;stroke-linecap:round;fill:none"/>
<path d="M472 201 h-5 M492 201 h5" style="stroke:#1f2937;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M482 124 L482 158" style="stroke:#3b6ea5;stroke-width:20;stroke-linecap:round;fill:none"/>
<path d="M482 122 L370 112" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M482 122 L501 158" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<circle cx="482" cy="100" r="12" style="fill:#e0ab80;stroke:#7a4b28"/>
<path d="M470 98 a12 12 0 0 1 24 0 q-12 -7 -24 0z" style="fill:#26201c;stroke:none"/>
<g class="s4"><circle cx="386.0" cy="113.0" r="6" class="fillBlue nostroke"/><path d="M383.0 113.0 h6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;66 4" dur="2s" begin="0s" repeatCount="indefinite"/></g>
<line x1="386.0" y1="92.0" x2="444.0" y2="92.0" class="arrow sA thick s4"/>
<text x="421" y="54" class="bn small tA b s4" text-anchor="middle">ইলেকট্রন শরীরে আসে</text>
<line x1="416.0" y1="60.0" x2="416.0" y2="84.0" class="lead s4"/>
</svg>
:::

::: warn “বেশি থেকে কম” কথাটি ধনাত্মক চার্জের জন্য
ধনাত্মক চার্জ বেশি বিভব থেকে কম বিভবের দিকে যায়। ইলেকট্রন ঋণাত্মক, তাই সে যায় উল্টো দিকে: কম বিভব থেকে বেশি বিভবের দিকে। ধাতব তারে আসলে ইলেকট্রনই চলে।
:::

#### কাক কেন শক খায় না

চার্জ প্রবাহিত হয় বিভব **পার্থক্যের** জন্য, বিভবের মানের জন্য নয়। হাইভোল্টেজ তারে বসা কাকের শরীরের বিভব তারের বিভবের সমান হয়ে যায়। পার্থক্য শূন্য, তাই চার্জ প্রবাহিত হয় না এবং কাক শক খায় না। মাটিতে দাঁড়ানো মানুষ একই তার ছুঁলে একদিকে তারের উচ্চ বিভব, অন্যদিকে মাটির শূন্য বিভব; তখন শরীরের ভেতর দিয়ে প্রচুর চার্জ মাটিতে যায়।

::: fig চিত্র: একই $10\,000\,\mathrm{V}$ তার, দুই রকম ফল
<svg viewBox="0 0 560 276" width="520" class="anim">
<rect x="4" y="4" width="270" height="268" rx="8" class="fillW sG "/>
<rect x="286" y="4" width="270" height="268" rx="8" class="fillW sG "/>
<text x="139" y="28" class="bn b tC" text-anchor="middle">কাক: শক নেই</text>
<text x="421" y="28" class="bn b tR" text-anchor="middle">মানুষ: ভয়ংকর শক</text>
<rect x="8" y="238" width="262" height="30" class="fillN nostroke"/><line x1="8.0" y1="238.0" x2="270.0" y2="238.0" class="sN thick"/>
<rect x="290" y="238" width="262" height="30" class="fillN nostroke"/><line x1="290.0" y1="238.0" x2="552.0" y2="238.0" class="sN thick"/>
<text x="139" y="258" class="bn small" text-anchor="middle">মাটি: 0 V</text>
<text x="372" y="258" class="bn small" text-anchor="middle">মাটি: 0 V</text>
<line x1="8.0" y1="130.0" x2="270.0" y2="130.0" class="thick sB"/>
<path d="M126 128 v-12 M135 128 v-12" style="stroke:#11161e;stroke-width:2"/>
<path d="M112 108 L82 119 L85 109 L114 98z" style="fill:#2b3340;stroke:#11161e"/>
<ellipse cx="130" cy="104" rx="24" ry="13" transform="rotate(-18 130 104)" style="fill:#2b3340;stroke:#11161e"/>
<circle cx="152" cy="88" r="10" style="fill:#2b3340;stroke:#11161e"/>
<path d="M160 83 L177 90 L160 93z" style="fill:#4b5563;stroke:#11161e"/>
<path d="M142 98 Q124 94 106 111 Q128 114 142 98z" style="fill:#465063;stroke:#11161e;stroke-width:1"/>
<circle cx="155" cy="86" r="2" style="fill:#fff;stroke:none"/>
<text x="40" y="120" class="num small tB s1" text-anchor="middle">10 000 V</text>
<text x="228" y="120" class="num small tB s1" text-anchor="middle">10 000 V</text>
<text x="139" y="158" class="bn small s2" text-anchor="middle">তার = কাক = 10 000 V</text>
<rect x="54" y="170" width="170" height="30" rx="8" class="fillC sC s3"/>
<text x="139" y="190" class="bn b tC s3" text-anchor="middle">বিভব পার্থক্য = 0</text>
<text x="139" y="220" class="bn small s3" text-anchor="middle">মাটির সাথে সংযোগ নেই</text>
<path d="M290 58 H330 Q366 60 380 142" class="thick sB"/>
<text x="300" y="50" class="bn small tB s4" text-anchor="start">ছেঁড়া তার, 10 000 V</text>
<path d="M440 194 L430 234 M440 194 L450 234" style="stroke:#4b5563;stroke-width:9;stroke-linecap:round;fill:none"/>
<path d="M430 235 h-5 M450 235 h5" style="stroke:#1f2937;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M440 158 L440 192" style="stroke:#a85454;stroke-width:20;stroke-linecap:round;fill:none"/>
<path d="M440 156 L381 144" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M440 156 L456 196" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<circle cx="440" cy="134" r="12" style="fill:#e0ab80;stroke:#7a4b28"/>
<path d="M428 132 a12 12 0 0 1 24 0 q-12 -7 -24 0z" style="fill:#26201c;stroke:none"/>
<path d="M388 145 L438 156 L438 190 L431 226" class="arrow sR thick s6" style="stroke-width:3"/>
<text x="545" y="100" class="bn small tR s6" text-anchor="end">চার্জ শরীর</text>
<text x="545" y="116" class="bn small tR s6" text-anchor="end">দিয়ে মাটিতে</text>
<line x1="480.0" y1="120.0" x2="440.0" y2="168.0" class="lead s6"/>
<rect x="466" y="176" width="86" height="48" rx="8" class="fillR sR s5"/>
<text x="509" y="196" class="bn small tR s5" text-anchor="middle">পার্থক্য</text>
<text x="509" y="214" class="num tR s5" text-anchor="middle">10 000 V</text>
</svg>
:::

একই কারণে দশ বা বিশ হাজার ভোল্টের লাইনে কর্মীরা হেলিকপ্টার থেকে **খালি হাতে** কাজ করতে পারেন। তাঁরা শূন্যে থাকেন, মাটির সাথে সংযোগ থাকে না। তার ছোঁয়ার পর শরীরের বিভব তারের সমান হয়ে যায়।

::: fig চিত্র: হেলিকপ্টারে ঝুলে কাজ করা কর্মীর শরীর ও তারের বিভব সমান
<svg viewBox="0 0 560 316" width="500" class="anim">
<path d="M4 286 h552" class="sN thick"/>
<rect x="4" y="286" width="552" height="26" class="fillN nostroke"/>
<text x="280" y="304" class="bn small" text-anchor="middle">মাটি: 0 V (অনেক নিচে, শরীরের সাথে কোনো সংযোগ নেই)</text>
<line x1="150.0" y1="30.0" x2="330.0" y2="30.0" class="thick sG"/>
<line x1="240.0" y1="30.0" x2="240.0" y2="42.0" class="thick"/>
<path d="M282 58 L372 50 L380 34 L390 36 L386 62 L282 80z" class="fillB sB"/>
<ellipse cx="240" cy="68" rx="56" ry="27" class="fillB sB"/>
<path d="M190 58 Q202 44 224 43 L224 66 H185z" class="fillA sA"/>
<path d="M212 94 v12 M264 94 v12 M190 106 h98" class="thick"/>
<line x1="4.0" y1="196.0" x2="556.0" y2="196.0" class="thick sB"/>
<text x="60" y="186" class="bn small tB" text-anchor="middle">তার: 10 000 V</text>
<path d="M240 106 L240 146" class="thick sG s1"/>
<path d="M240 172 L240 194" style="stroke:#2f7d4f;stroke-width:18;stroke-linecap:round"/>
<path d="M240 200 L226 222 L228 236 M240 200 L254 222 L252 236" style="stroke:#4b5563;stroke-width:8;stroke-linecap:round;fill:none"/>
<path d="M240 170 L206 178 L198 194 M240 170 L274 178 L282 194" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<circle cx="240" cy="150" r="11" style="fill:#e0ab80;stroke:#7a4b28"/>
<path d="M227 148 a13 13 0 0 1 26 0z" class="fillGold sN"/>
<text x="400" y="132" class="bn small tC s1" text-anchor="start">কর্মীর শরীর: 10 000 V</text>
<line x1="396.0" y1="132.0" x2="248.0" y2="180.0" class="lead s1"/>
<rect x="390" y="142" width="160" height="30" rx="8" class="fillC sC s2"/>
<text x="470" y="162" class="bn small tC s2" text-anchor="middle">পার্থক্য = 0, শক নেই</text>
<text x="20" y="72" class="bn small" text-anchor="start">হেলিকপ্টার</text>
<line x1="84.0" y1="68.0" x2="182.0" y2="68.0" class="lead"/>
</svg>
:::

::: compare কাক ও মাটিতে দাঁড়ানো মানুষ
| বিষয় | তারে বসা কাক | মাটিতে দাঁড়ানো মানুষ |
|---|---|---|
| ছোঁয়া তারের বিভব | $10\,000\,\mathrm{V}$ | $10\,000\,\mathrm{V}$ |
| শরীরের অন্য প্রান্ত কোথায় | একই তারে | মাটিতে |
| সেই প্রান্তের বিভব | $10\,000\,\mathrm{V}$ | $0\,\mathrm{V}$ |
| বিভব পার্থক্য | $0$ | $10\,000\,\mathrm{V}$ |
| চার্জ প্রবাহ | হয় না | প্রচুর হয় |
| ফল | শক খায় না | মারাত্মক শক |
:::

::: warn নিজে কখনো পরীক্ষা করবে না
কাক নিরাপদ কেবল যতক্ষণ সে **একটি** তারেই থাকে। একই সাথে অন্য বিভবের কিছু (আরেকটি তার বা মাটির সাথে যুক্ত খুঁটি) ছুঁলে সেও শক খাবে। ছেঁড়া তার দেখলে কাছে যাবে না, বড়দের ও বিদ্যুৎ অফিসকে জানাবে।
:::

::: compare বিভব বনাম বিভব পার্থক্য
| বৈশিষ্ট্য | তড়িৎ বিভব | বিভব পার্থক্য |
|---|---|---|
| কয়টি বিন্দু লাগে | একটি | দুটি |
| কিসের কাজ | অসীম থেকে ওই বিন্দুতে একক চার্জ আনার | এক বিন্দু থেকে অন্য বিন্দুতে একক চার্জ নেওয়ার |
| সূত্র | $V = \dfrac{W}{q_0}$ | $V_A - V_B = \dfrac{W}{q}$ |
| চার্জ প্রবাহ ঠিক করে কি | না, শুধু মান জেনে বলা যায় না | হ্যাঁ, পার্থক্য থাকলেই চার্জ চলতে চায় |
| একক | ভোল্ট | ভোল্ট |
:::

#### পৃথিবীর বিভব শূন্য কেন

পাহাড়ের উচ্চতা মাপতে যেমন সমুদ্রতলকে শূন্য ধরি, বিভব মাপতেও তেমন একটা নির্দিষ্ট শুরুর জায়গা লাগে। সেই জায়গা হলো **পৃথিবী, যার বিভব শূন্য ধরা হয়**।

::: concept সমুদ্রে এক বালতি পানি
সমুদ্রে এক বালতি পানি ঢালো বা তুলে নাও, পানির তল বদলাবে না। পৃথিবীও এত বিশাল যে তাকে খানিকটা চার্জ দিলে তার বিভব বাড়ে না, খানিকটা চার্জ নিলেও কমে না। যার মান বদলায় না, তাকেই মাপের ভিত্তি ধরা সুবিধাজনক।
:::

::: fig চিত্র: পৃথিবীকে $0\,\mathrm{V}$ ধরে অন্য সব বস্তুর বিভব মাপা
<svg viewBox="0 0 560 248" width="480" class="anim">
<line x1="80.0" y1="222.0" x2="380.0" y2="222.0" class="grid"/>
<text x="72" y="227" class="num" text-anchor="end">−200</text>
<line x1="80.0" y1="186.0" x2="380.0" y2="186.0" class="grid"/>
<text x="72" y="191" class="num" text-anchor="end">−100</text>
<line x1="80.0" y1="114.0" x2="380.0" y2="114.0" class="grid"/>
<text x="72" y="119" class="num" text-anchor="end">+100</text>
<line x1="80.0" y1="78.0" x2="380.0" y2="78.0" class="grid"/>
<text x="72" y="83" class="num" text-anchor="end">+200</text>
<line x1="80.0" y1="42.0" x2="380.0" y2="42.0" class="grid"/>
<text x="72" y="47" class="num" text-anchor="end">+300</text>
<line x1="80.0" y1="240.0" x2="80.0" y2="26.0" class="axis arrow"/>
<text x="80" y="16" class="num" text-anchor="middle">V (volt)</text>
<line x1="80.0" y1="150.0" x2="440.0" y2="150.0" class="thick sN s1"/>
<text x="72" y="155" class="num b" text-anchor="end">0</text>
<text x="448" y="155" class="bn b s1" text-anchor="start">পৃথিবী = 0 V</text>
<rect x="130" y="42" width="60" height="108" class="fillR sR s2"/>
<text x="160" y="34" class="bn tR s2" text-anchor="middle">A: +300 V</text>
<rect x="250" y="150" width="60" height="72" class="fillA sA s3"/>
<text x="280" y="240" class="bn tA s3" text-anchor="middle">B: −200 V</text>
<line x1="380.0" y1="44.0" x2="380.0" y2="220.0" class="arrow2 sD thick s4"/>
<line x1="190.0" y1="42.0" x2="390.0" y2="42.0" class="dash thin sD s4"/>
<line x1="310.0" y1="222.0" x2="390.0" y2="222.0" class="dash thin sD s4"/>
<text x="392" y="100" class="bn small tD s4" text-anchor="start">A ও B-এর পার্থক্য</text>
<text x="392" y="120" class="num small tD s4" text-anchor="start">300 − (−200) = 500 V</text>
</svg>
:::

#### ভূমির সাথে লাগানো (Earthing)

ভারী বৈদ্যুতিক যন্ত্রপাতি সব সময় ভালো করে মাটির সাথে যুক্ত রাখা হয়। একে **আর্থিং** বলে। দুর্ঘটনায় হঠাৎ প্রচুর চার্জ যন্ত্রে চলে এলেও তা দ্রুত ও নিরাপদে মাটিতে চলে যায়, আশপাশের মানুষের ক্ষতি হয় না।

::: fig চিত্র: আর্থিং করা যন্ত্রে চার্জ মোটা তার দিয়ে মাটিতে চলে যায়
<svg viewBox="0 0 560 280" width="520" class="anim">
<rect x="4" y="196" width="552" height="82" class="fillN nostroke"/><line x1="4.0" y1="196.0" x2="556.0" y2="196.0" class="sN thick"/>
<rect x="180" y="66" width="120" height="126" rx="8" class="fillGray thick"/>
<circle cx="240" cy="136" r="36" class="fillA sA thick"/>
<circle cx="240" cy="136" r="24" class="fillW sA"/>
<rect x="192" y="76" width="40" height="14" rx="3" class="fillW"/>
<circle cx="280" cy="83" r="6" class="fillB sB"/>
<path d="M192 192 v4 M288 192 v4" class="thick"/>
<path d="M4 110 H130 Q150 110 160 112 L181 116" class="sR thick s1"/>
<path d="M181 116 l8 -7 M181 116 l10 1 M181 116 l7 8" class="sR s1"/>
<text x="84" y="96" class="bn small tR s1" text-anchor="middle">ছেঁড়া বিদ্যুৎবাহী তার</text>
<path d="M300 170 H340 V252" style="stroke:#2f9e44;stroke-width:6;fill:none" class="s2"/>
<rect x="334" y="222" width="12" height="46" class="fillGold sN s2"/>
<text x="110" y="40" class="bn" text-anchor="middle">যন্ত্রের ধাতব খোল</text>
<line x1="160.0" y1="46.0" x2="190.0" y2="70.0" class="lead"/>
<text x="360" y="132" class="bn tC b s2" text-anchor="start">মোটা আর্থিং তার</text>
<line x1="358.0" y1="136.0" x2="341.0" y2="172.0" class="lead s2"/>
<text x="372" y="250" class="bn small s2" text-anchor="start">মাটিতে পোঁতা ধাতব দণ্ড</text>
<line x1="370.0" y1="246.0" x2="347.0" y2="246.0" class="lead s2"/>
<text x="100" y="240" class="bn b" text-anchor="middle">পৃথিবী: বিভব 0 V</text>
<g class="s3"><circle cx="306.0" cy="170.0" r="6" class="fillBlue nostroke"/><path d="M303.0 170.0 h6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;30 0" dur="1.5s" begin="0s" repeatCount="indefinite"/></g>
<g class="s3"><circle cx="340.0" cy="190.0" r="6" class="fillBlue nostroke"/><path d="M337.0 190.0 h6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;0 46" dur="1.5s" begin="0s" repeatCount="indefinite"/></g>
<g class="s3"><circle cx="200.0" cy="176.0" r="6" class="fillBlue nostroke"/><path d="M197.0 176.0 h6" style="stroke:#fff;stroke-width:1.8"/><animateTransform attributeName="transform" type="translate" values="0 0;90 -4" dur="1.5s" begin="0s" repeatCount="indefinite"/></g>
<line x1="362.0" y1="182.0" x2="362.0" y2="216.0" class="arrow aux thick s3"/>
<text x="372" y="190" class="bn small tA s3" text-anchor="start">চার্জ মাটিতে যায়</text>
<path d="M510 152 L500 192 M510 152 L520 192" style="stroke:#4b5563;stroke-width:9;stroke-linecap:round;fill:none"/>
<path d="M500 193 h-5 M520 193 h5" style="stroke:#1f2937;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M510 116 L510 150" style="stroke:#7a5aa6;stroke-width:20;stroke-linecap:round;fill:none"/>
<path d="M510 114 L480 150" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<path d="M510 114 L529 150" style="stroke:#c98f63;stroke-width:6;stroke-linecap:round;fill:none"/>
<circle cx="510" cy="92" r="12" style="fill:#e0ab80;stroke:#7a4b28"/>
<path d="M498 90 a12 12 0 0 1 24 0 q-12 -7 -24 0z" style="fill:#26201c;stroke:none"/>
<text x="500" y="74" class="bn small tC s4" text-anchor="middle">মানুষ নিরাপদ</text>
</svg>
:::

::: cards ছবির অংশগুলোর কাজ
- **ধাতব খোল**
  যন্ত্রের বাইরের অংশ, মানুষ এটাই ছোঁয়। ছেঁড়া বিদ্যুৎবাহী তার এতে লাগলে খোলটি আহিত হতে পারে।
- **মোটা আর্থিং তার**
  চার্জ চলার সহজ পথ, খোল থেকে মাটি পর্যন্ত।
- **মাটিতে পোঁতা দণ্ড**
  তারকে মাটির সাথে ভালোভাবে যুক্ত রাখে।
- **পৃথিবী**
  প্রচুর চার্জ নিয়েও বিভব শূন্যই রাখে, তাই খোলের বিভবও শূন্যের কাছে থাকে।
:::

::: tip মনে রাখার সংকেত
**“মান নয়, ব্যবধান”**: শক, বিদ্যুৎ প্রবাহ, আর্থিং সব প্রশ্নেই আগে খোঁজো দুই প্রান্তের বিভব কত, তারপর বিয়োগ করো। ব্যবধান শূন্য হলে প্রবাহও শূন্য।
:::
