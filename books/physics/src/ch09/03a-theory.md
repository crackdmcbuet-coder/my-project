## ৯.৩ প্রতিসরণের ব্যবহার ও লেন্সের প্রকারভেদ

আলো এক মাধ্যম থেকে আরেক মাধ্যমে গেলে বেঁকে যায়, আবার ঘন মাধ্যমে আটকেও থাকতে পারে। এ দুটি ঘটনা কাজে লাগিয়ে মানুষ ইন্টারনেটের তার থেকে শুরু করে চশমা পর্যন্ত বানিয়েছে। এই অংশে দেখবে চারটি ব্যবহার, তারপর চিনবে লেন্সের ধরনগুলো।

::: cards প্রতিসরণের চারটি ব্যবহার
- **অপটিক্যাল ফাইবার**
  আলো কাচের তন্তুতে আটকে থেকে বহু দূরে খবর নিয়ে যায়।
- **প্রিজম**
  আলোর দিক বদলায়, আর সাদা আলোর রংগুলো আলাদা করে।
- **পেরিস্কোপ ও বাইনোকুলার**
  ভেতরের প্রিজম আয়নার বদলে আলোকে ঘুরিয়ে দেয়।
- **লেন্স**
  চশমা, ক্যামেরা, টেলিস্কোপ ও মাইক্রোস্কোপের মূল অংশ।
:::

### ৯.৩.১ অপটিক্যাল ফাইবার (Optical Fibre)

::: concept আলোর জন্য পানির পাইপ
খোলা জায়গায় পানি ঢাললে তা ছড়িয়ে পড়ে, কিন্তু পাইপে ঢুকিয়ে দিলে পাইপ যেদিকে যায় পানিও সেদিকে যায়। আলোও খোলা জায়গায় সোজা চলে, ইচ্ছেমতো মোড় ঘোরানো যায় না। অপটিক্যাল ফাইবার হলো **আলোর পাইপ**। এর ভেতরে ঢুকলে আলো আর দেয়াল ভেদ করে বেরোতে পারে না, তাই ফাইবার যেদিকে বাঁকে, আলোও সেদিকে যায়।
:::

::: formula অপটিক্যাল ফাইবার
অত্যন্ত সরু কাচের তন্তু, যার ভেতরে **পূর্ণ অভ্যন্তরীণ প্রতিফলনের** মাধ্যমে আলো আটকে থেকে এক প্রান্ত থেকে অন্য প্রান্তে যায়।
:::

::: fig চিত্র: অপটিক্যাল ফাইবারের গঠন
<svg viewBox="0 0 520 190" width="480" class="anim">
<path d="M120 50 H330 A20 45 0 0 1 330 140 H120 A20 45 0 0 1 120 50 Z" class="sA fillA"/>
<ellipse cx="330" cy="95" rx="20" ry="45" class="fillA sA thick"/>
<path d="M330 75 H400 A9 20 0 0 1 400 115 H330 A9 20 0 0 1 330 75 Z" class="fillY sN"/>
<ellipse cx="400" cy="95" rx="9" ry="20" class="fillY sN thick"/>
<line x1="120" y1="75" x2="328" y2="75" class="dash thin sN"/>
<line x1="120" y1="115" x2="328" y2="115" class="dash thin sN"/>
<line x1="200" y1="20" x2="200" y2="62" class="lead s1"/>
<text x="200" y="15" class="bn b tA s1" text-anchor="middle">ক্ল্যাড (clad): বাইরের অংশ, n কম</text>
<line x1="370" y1="165" x2="370" y2="105" class="lead s2"/>
<text x="370" y="181" class="bn b s2" text-anchor="middle">কোর (core): ভেতরের অংশ, n বেশি</text>
<line x1="410" y1="95" x2="500" y2="95" pathLength="1" class="draw s3 sR"/>
<polygon points="468.5,95 459.5,99 459.5,91" class="s3" style="fill:#d92d20;stroke:none"/>
<text x="462" y="82" class="bn tR s3" text-anchor="middle">আলো</text>
</svg>
:::

::: compare কোর বনাম ক্ল্যাড
| বৈশিষ্ট্য | কোর (core) | ক্ল্যাড (clad) |
|---|---|---|
| অবস্থান | ভেতরের অংশ | বাইরের অংশ, কোরকে ঘিরে থাকে |
| উপাদান | কাচ | একই কাচ |
| প্রতিসরণাঙ্ক | বেশি (যেমন $n_2=1.50$) | কম (যেমন $n_1=1.45$) |
| আলোর সাপেক্ষে | ঘন মাধ্যম | হালকা মাধ্যম |
| কাজ | এর ভেতর দিয়ে আলো চলে | আলোকে কোরের ভেতরে ফিরিয়ে দেয় |
:::

::: warn কোনটির $n$ বেশি?
পূর্ণ অভ্যন্তরীণ প্রতিফলন হয় কেবল **ঘন থেকে হালকা** মাধ্যমে যাওয়ার সময়। তাই যে অংশে আলো থাকবে, সেই **কোরের** প্রতিসরণাঙ্কই বেশি হতে হবে। উল্টো হলে আলো বাইরে বেরিয়ে যেত।
:::

#### আলো কীভাবে এগোয়

::: fig চিত্র ৯.১১ (a) (নতুন করে আঁকা): বাঁকানো ফাইবারেও আলো বারবার প্রতিফলিত হয়ে এগিয়ে যায়। বোঝার সুবিধার জন্য ফাইবারটি অনেক মোটা করে আঁকা, তাই কোণগুলোও মাপমতো নয়।
<svg viewBox="0 0 540 220" width="520" class="anim">
<path d="M49.5 80.5 L57.4 83.3 L65.2 86 L72.9 88.7 L80.5 91.1 L88 93.4 L95.4 95.6 L102.7 97.5 L110 99.2 L117.1 100.6 L124.2 101.8 L131.2 102.8 L138.2 103.4 L145.1 103.8 L152.1 104 L159 103.9 L165.9 103.5 L172.9 102.9 L179.9 101.9 L187 100.8 L194.1 99.4 L201.4 97.7 L208.7 95.8 L216.1 93.7 L223.6 91.4 L231.2 89 L238.9 86.4 L246.6 83.6 L254.5 80.8 L262.5 77.9 L270.6 75 L278.7 72.1 L287 69.3 L295.4 66.5 L303.8 63.8 L312.4 61.3 L321 59 L329.7 56.9 L338.6 55 L347.4 53.4 L356.4 52 L365.4 51 L374.5 50.4 L383.5 50 L392.6 50.1 L401.7 50.4 L410.7 51.1 L419.7 52.2 L428.7 53.5 L437.6 55.2 L446.4 57.1 L455.1 59.3 L463.7 61.6 L472.2 64.2 L480.7 66.9 L489 69.6 L497.3 72.5 L505.4 75.4 L509.5 76.9 L504.4 91 L496.4 88.1 L488.3 85.2 L480.1 82.5 L471.9 79.8 L463.7 77.3 L455.4 74.9 L447.1 72.7 L438.8 70.8 L430.4 69.1 L422 67.7 L413.5 66.5 L405 65.7 L396.5 65.2 L388 65 L379.5 65.1 L371 65.6 L362.6 66.4 L354.1 67.5 L345.7 68.9 L337.3 70.6 L328.9 72.5 L320.6 74.6 L312.3 77 L304.1 79.5 L295.9 82.1 L287.8 84.9 L279.7 87.7 L271.6 90.6 L263.6 93.5 L255.6 96.4 L247.7 99.2 L239.8 101.9 L232 104.5 L224.2 106.9 L216.5 109.2 L208.8 111.3 L201.1 113.2 L193.5 114.8 L185.9 116.2 L178.3 117.3 L170.8 118.1 L163.3 118.7 L155.8 119 L148.3 119 L140.8 118.6 L133.3 118.1 L125.7 117.2 L118.2 116 L110.6 114.6 L103 113 L95.3 111.1 L87.6 109 L79.8 106.6 L72 104.2 L64.2 101.6 L56.3 98.8 L48.4 96 L44.4 94.6 Z" class="fillA sA"/>
<path d="M35.6 119 L43.6 121.9 L51.7 124.8 L59.9 127.5 L68.1 130.2 L76.3 132.7 L84.6 135.1 L92.9 137.3 L101.2 139.2 L109.6 140.9 L118 142.3 L126.5 143.5 L135 144.3 L143.5 144.8 L152 145 L160.5 144.9 L169 144.4 L177.4 143.6 L185.9 142.5 L194.3 141.1 L202.7 139.4 L211.1 137.5 L219.4 135.4 L227.7 133 L235.9 130.5 L244.1 127.9 L252.2 125.1 L260.3 122.3 L268.4 119.4 L276.4 116.5 L284.4 113.6 L292.3 110.8 L300.2 108.1 L308 105.5 L315.8 103.1 L323.5 100.8 L331.2 98.7 L338.9 96.8 L346.5 95.2 L354.1 93.8 L361.7 92.7 L369.2 91.9 L376.7 91.3 L384.2 91 L391.7 91 L399.2 91.4 L406.7 91.9 L414.3 92.8 L421.8 94 L429.4 95.4 L437 97 L444.7 98.9 L452.4 101 L460.2 103.4 L468 105.8 L475.8 108.4 L483.7 111.2 L491.6 114 L495.6 115.4 L490.5 129.5 L482.6 126.7 L474.8 124 L467.1 121.3 L459.5 118.9 L452 116.6 L444.6 114.4 L437.3 112.5 L430 110.8 L422.9 109.4 L415.8 108.2 L408.8 107.2 L401.8 106.6 L394.9 106.2 L387.9 106 L381 106.1 L374.1 106.5 L367.1 107.1 L360.1 108.1 L353 109.2 L345.9 110.6 L338.6 112.3 L331.3 114.2 L323.9 116.3 L316.4 118.6 L308.8 121 L301.1 123.6 L293.4 126.4 L285.5 129.2 L277.5 132.1 L269.4 135 L261.3 137.9 L253 140.7 L244.6 143.5 L236.2 146.2 L227.6 148.7 L219 151 L210.3 153.1 L201.4 155 L192.6 156.6 L183.6 158 L174.6 159 L165.5 159.6 L156.5 160 L147.4 159.9 L138.3 159.6 L129.3 158.9 L120.3 157.8 L111.3 156.5 L102.4 154.8 L93.6 152.9 L84.9 150.7 L76.3 148.4 L67.8 145.8 L59.3 143.1 L51 140.4 L42.7 137.5 L34.6 134.6 L30.5 133.1 Z" class="fillA sA"/>
<path d="M44.4 94.6 L52.4 97.4 L60.3 100.2 L68.1 102.9 L75.9 105.4 L83.7 107.8 L91.4 110 L99.1 112 L106.8 113.8 L114.4 115.4 L122 116.6 L129.5 117.7 L137 118.4 L144.5 118.8 L152 119 L159.5 118.9 L167 118.5 L174.6 117.8 L182.1 116.8 L189.7 115.5 L197.3 114 L204.9 112.3 L212.6 110.3 L220.3 108.1 L228.1 105.7 L235.9 103.2 L243.8 100.5 L251.7 97.8 L259.6 94.9 L267.6 92 L275.6 89.2 L283.7 86.3 L291.8 83.5 L300 80.8 L308.2 78.2 L316.5 75.8 L324.8 73.5 L333.1 71.5 L341.5 69.7 L349.9 68.2 L358.3 66.9 L366.8 66 L375.3 65.3 L383.8 65 L392.3 65.1 L400.8 65.4 L409.3 66.1 L417.7 67.1 L426.2 68.3 L434.6 69.9 L443 71.7 L451.3 73.8 L459.6 76.1 L467.8 78.5 L476 81.1 L484.2 83.8 L492.3 86.7 L500.4 89.5 L504.4 91 L495.6 115.4 L487.6 112.6 L479.7 109.8 L471.9 107.1 L464.1 104.6 L456.3 102.2 L448.6 100 L440.9 98 L433.2 96.2 L425.6 94.6 L418 93.4 L410.5 92.3 L403 91.6 L395.5 91.2 L388 91 L380.5 91.1 L373 91.5 L365.4 92.2 L357.9 93.2 L350.3 94.5 L342.7 96 L335.1 97.7 L327.4 99.7 L319.7 101.9 L311.9 104.3 L304.1 106.8 L296.2 109.5 L288.3 112.2 L280.4 115.1 L272.4 118 L264.4 120.8 L256.3 123.7 L248.2 126.5 L240 129.2 L231.8 131.8 L223.5 134.2 L215.2 136.5 L206.9 138.5 L198.5 140.3 L190.1 141.8 L181.7 143.1 L173.2 144 L164.7 144.7 L156.2 145 L147.7 144.9 L139.2 144.6 L130.7 143.9 L122.3 142.9 L113.8 141.7 L105.4 140.1 L97 138.3 L88.7 136.2 L80.4 133.9 L72.2 131.5 L64 128.9 L55.8 126.2 L47.7 123.3 L39.6 120.5 L35.6 119 Z" class="fillY nostroke"/>
<line x1="12.2" y1="87.2" x2="40" y2="106.8" pathLength="1" class="draw s1 sR"/>
<polygon points="29.8,99.6 20.1,97.7 24.7,91.1" class="s1" style="fill:#d92d20;stroke:none"/>
<line x1="40" y1="106.8" x2="92.7" y2="137.2" pathLength="1" class="draw s2 sR"/>
<polygon points="72.9,125.8 63.1,124.8 67.1,117.8" class="s2" style="fill:#d92d20;stroke:none"/>
<line x1="92.7" y1="137.2" x2="228.1" y2="132.9" pathLength="1" class="draw s3 sR"/>
<polygon points="171.7,134.7 162.8,139 162.6,131" class="s3" style="fill:#d92d20;stroke:none"/>
<line x1="228.1" y1="132.9" x2="326.5" y2="73.1" pathLength="1" class="draw s4 sR"/>
<polygon points="286.1,97.7 280.5,105.8 276.3,98.9" class="s4" style="fill:#d92d20;stroke:none"/>
<line x1="326.5" y1="73.1" x2="473.1" y2="80.2" pathLength="1" class="draw s5 sR"/>
<polygon points="411.6,77.2 402.4,80.8 402.8,72.8" class="s5" style="fill:#d92d20;stroke:none"/>
<line x1="473.1" y1="80.2" x2="501.7" y2="98.5" pathLength="1" class="draw s6 sR"/>
<polygon points="492.6,92.7 482.9,91.2 487.2,84.5" class="s6" style="fill:#d92d20;stroke:none"/>
<line x1="501.7" y1="98.5" x2="526.4" y2="118.8" pathLength="1" class="draw s7 sR"/>
<polygon points="520,113.6 510.5,110.9 515.6,104.8" class="s7" style="fill:#d92d20;stroke:none"/>
<line x1="150" y1="40" x2="150.3" y2="111" class="lead"/>
<text x="150" y="34" class="bn b tA" text-anchor="middle">ক্ল্যাড (n কম)</text>
<line x1="330" y1="170" x2="331.5" y2="91.4" class="lead"/>
<text x="330" y="186" class="bn b" text-anchor="middle">কোর (n বেশি)</text>
<line x1="150" y1="196" x2="228.1" y2="132.9" class="lead"/>
<text x="140" y="212" class="bn tR" text-anchor="middle">এখানে পূর্ণ অভ্যন্তরীণ প্রতিফলন</text>
<text x="20" y="24" class="num" text-anchor="start">(a)</text>
</svg>
:::

::: steps ফাইবারে আলোর যাত্রা
1. **প্রবেশ:** সংকেতবাহী আলো ফাইবারের এক প্রান্ত দিয়ে কোরে ঢোকে।
2. **দেয়ালে আঘাত:** আলো কোর ও ক্ল্যাডের বিভেদতলে খুব তির্যকভাবে পড়ে। আপতন কোণ ক্রান্তি কোণের চেয়ে বড় থাকে।
3. **পূর্ণ অভ্যন্তরীণ প্রতিফলন:** আলোর কোনো অংশই ক্ল্যাডে ঢোকে না, পুরোটাই কোরে ফিরে আসে।
4. **বারবার একই ঘটনা:** উল্টো দিকের দেয়ালেও একই ব্যাপার ঘটে। আলো আঁকাবাঁকা পথে এগোতে থাকে।
5. **বের হওয়া:** শত শত কিলোমিটার পেরিয়ে আলো অন্য প্রান্ত দিয়ে বেরিয়ে আসে।
:::

::: fig চিত্র ৯.১১ (b) (নতুন করে আঁকা): কোর থেকে ক্ল্যাডের দিকে যেতে গিয়ে আলোর পূর্ণ অভ্যন্তরীণ প্রতিফলন
<svg viewBox="0 0 540 205" width="520" class="anim">
<rect x="20" y="14" width="500" height="36" class="fillA sA"/>
<rect x="20" y="138" width="500" height="36" class="fillA sA"/>
<rect x="20" y="50" width="500" height="88" class="fillY nostroke"/>
<line x1="270" y1="50" x2="270" y2="125" class="s2 dash"/>
<text x="276" y="132" class="bn small s2" text-anchor="start">লম্ব</text>
<line x1="40" y1="98.9" x2="270" y2="50" pathLength="1" class="draw s1 sR"/>
<polygon points="170.9,71.1 162.9,76.8 161.3,69" class="s1" style="fill:#d92d20;stroke:none"/>
<line x1="270" y1="50" x2="500" y2="98.9" pathLength="1" class="draw s4 sR"/>
<polygon points="400.9,77.8 391.3,79.9 392.9,72" class="s4" style="fill:#d92d20;stroke:none"/>
<path d="M270 92 A42 42 0 0 1 228.9 58.7" class="arc s3"/>
<text x="226" y="103" class="lbl s3" text-anchor="middle">θ</text>
<path d="M270 86 A36 36 0 0 0 305.2 57.5" class="arc s5"/>
<text x="312" y="99" class="lbl s5" text-anchor="middle">θ</text>
<text x="40" y="37" class="bn b tA" text-anchor="start">ক্ল্যাড</text>
<text x="400" y="37" class="num" text-anchor="start">n₁ = 1.45</text>
<text x="40" y="126" class="bn b" text-anchor="start">কোর</text>
<text x="400" y="126" class="num" text-anchor="start">n₂ = 1.50</text>
<text x="40" y="161" class="bn b tA" text-anchor="start">ক্ল্যাড</text>
<text x="270" y="196" class="bn tR s5" text-anchor="middle">θ যদি 75° বা তার বেশি হয়, আলো কোরেই থেকে যায়</text>
<text x="4" y="200" class="num" text-anchor="start">(b)</text>
</svg>
:::

#### যোগাযোগে ফাইবার কেন এত কাজের

আগে তথ্য যেত বৈদ্যুতিক তার দিয়ে, বৈদ্যুতিক সংকেত হয়ে। এখন তারের জায়গা অনেকটাই নিয়েছে কাচের তন্তু, আর তথ্য যায় **আলোর সংকেত** হয়ে।

::: compare বৈদ্যুতিক তার বনাম অপটিক্যাল ফাইবার
| বৈশিষ্ট্য | বৈদ্যুতিক তার | অপটিক্যাল ফাইবার |
|---|---|---|
| তৈরি | ধাতু দিয়ে | অত্যন্ত সরু কাচের তন্তু দিয়ে |
| কী বহন করে | বৈদ্যুতিক সংকেত | আলোর সংকেত |
| কোন ঘটনায় চলে | পরিবাহীতে তড়িৎপ্রবাহ | পূর্ণ অভ্যন্তরীণ প্রতিফলন |
| সংকেত যে অংশে থাকে | ধাতব পরিবাহী | কোর |
:::

ফাইবার দিয়ে আলো শত শত কিলোমিটার যেতে পারে, কারণ এই কাচে আলোর **শোষণ খুবই কম**। তবে সব আলোর শোষণ সমান নয়। দৃশ্যমান আলোর শোষণ বেশি, তাই ফাইবারে ব্যবহার করা হয় লম্বা তরঙ্গদৈর্ঘ্যের **ইনফ্রারেড বা অবলাল রশ্মি**।

::: fig চিত্র: একই ফাইবারে দৃশ্যমান আলো ও ইনফ্রারেড রশ্মি (ধারণা বোঝানোর জন্য আঁকা, মাপমতো নয়)
<svg viewBox="0 0 560 200" width="520" class="anim">
<rect x="20" y="40" width="440" height="30" rx="6" class="fillA sA"/>
<g class="s1"><rect x="30.0" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="1.00"/></g>
<g class="s1"><rect x="60.4" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.72"/></g>
<g class="s2"><rect x="90.8" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.52"/></g>
<g class="s2"><rect x="121.2" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.37"/></g>
<g class="s3"><rect x="151.6" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.27"/></g>
<g class="s3"><rect x="182.0" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.19"/></g>
<g class="s4"><rect x="212.4" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.14"/></g>
<g class="s4"><rect x="242.8" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.10"/></g>
<g class="s5"><rect x="273.2" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.07"/></g>
<g class="s5"><rect x="303.6" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.05"/></g>
<g class="s6"><rect x="334.0" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.04"/></g>
<g class="s6"><rect x="364.4" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.03"/></g>
<g class="s7"><rect x="394.8" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.02"/></g>
<g class="s7"><rect x="425.2" y="49" width="24" height="12" rx="3" style="fill:#f5b301;stroke:none" opacity="0.01"/></g>
<text x="20" y="30" class="bn b" text-anchor="start">দৃশ্যমান আলো</text>
<text x="460" y="30" class="bn tR" text-anchor="end">শোষণ বেশি: অল্প দূরেই দুর্বল</text>
<text x="470" y="61" class="bn small s7" text-anchor="start">সংকেত ক্ষীণ</text>
<rect x="20" y="120" width="440" height="30" rx="6" class="fillA sA"/>
<g class="s8"><rect x="30.0" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="1.00"/></g>
<g class="s8"><rect x="60.4" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.96"/></g>
<g class="s9"><rect x="90.8" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.93"/></g>
<g class="s9"><rect x="121.2" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.90"/></g>
<g class="s10"><rect x="151.6" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.87"/></g>
<g class="s10"><rect x="182.0" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.84"/></g>
<g class="s11"><rect x="212.4" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.81"/></g>
<g class="s11"><rect x="242.8" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.78"/></g>
<g class="s12"><rect x="273.2" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.75"/></g>
<g class="s12"><rect x="303.6" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.73"/></g>
<g class="s13"><rect x="334.0" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.70"/></g>
<g class="s13"><rect x="364.4" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.68"/></g>
<g class="s14"><rect x="394.8" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.65"/></g>
<g class="s14"><rect x="425.2" y="129" width="24" height="12" rx="3" style="fill:#d92d20;stroke:none" opacity="0.63"/></g>
<text x="20" y="110" class="bn b" text-anchor="start">ইনফ্রারেড (অবলাল) রশ্মি</text>
<text x="460" y="110" class="bn tC" text-anchor="end">শোষণ খুব কম: বহু দূরেও সতেজ</text>
<text x="470" y="141" class="bn small s14" text-anchor="start">সংকেত স্পষ্ট</text>
<line x1="20" y1="172" x2="460" y2="172" class="arrow sG"/>
<text x="240" y="188" class="bn small" text-anchor="middle">ফাইবারের ভেতরে দূরত্ব</text>
</svg>
:::

::: tip মনে রাখার সংকেত: «কো-বে, ক্ল্যা-ক»
**কো**রে $n$ **বে**শি, **ক্ল্যা**ডে $n$ **ক**ম। আর ফাইবারের আলো চোখে দেখা যায় না, কারণ সেটি **ইনফ্রারেড**।
:::

#### কত ডিগ্রিতে আলো ফেলতে হবে

::: formula ফাইবারের ক্রান্তি কোণ
$$\sin\theta_c=\frac{n_1}{n_2}\qquad\Rightarrow\qquad \theta_c=\sin^{-1}\!\left(\frac{n_1}{n_2}\right)$$

| প্রতীক | অর্থ | একক |
|:---:|:---|:---:|
| $\theta_c$ | কোর ও ক্ল্যাডের বিভেদতলে ক্রান্তি কোণ | ডিগ্রি ($^\circ$) |
| $n_1$ | ক্ল্যাডের (হালকা মাধ্যমের) প্রতিসরণাঙ্ক | একক নেই |
| $n_2$ | কোরের (ঘন মাধ্যমের) প্রতিসরণাঙ্ক | একক নেই |

আলো কোরে আটকে থাকার শর্ত: আপতন কোণ $\theta>\theta_c$। ঠিক $\theta=\theta_c$ হলো সীমার অবস্থা: তখনও আলো ক্ল্যাডের ভেতরে ঢুকতে পারে না, তল ঘেঁষে যায়। তাই পাঠ্যবই সীমার মানটিকেও ধরে লেখে «$\theta_c$ বা তার চেয়ে বেশি»।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ২৫৩)
অপটিক্যাল ফাইবারের কোরের প্রতিসরণাঙ্ক $1.50$ এবং ক্ল্যাডের প্রতিসরণাঙ্ক $1.45$। পূর্ণ অভ্যন্তরীণ প্রতিফলন হওয়ার জন্য আলোকে কত ডিগ্রিতে আপতিত হতে হবে?

::: sol
**দেওয়া আছে:** ক্ল্যাডের প্রতিসরণাঙ্ক $n_1=1.45$, কোরের প্রতিসরণাঙ্ক $n_2=1.50$

**নির্ণেয়:** ক্রান্তি কোণ $\theta_c$

**সূত্র:** $\theta_c=\sin^{-1}\!\left(\dfrac{n_1}{n_2}\right)$

$$\begin{aligned}
\theta_c &= \sin^{-1}\!\left(\frac{1.45}{1.50}\right) \\
&= \sin^{-1}(0.97) \\
&= 75^\circ
\end{aligned}$$

**উত্তর:** আলোকরশ্মিকে $75^\circ$ বা তার চেয়ে বেশি কোণে আপতিত হতে হবে।
:::
:::

::: tip ক্যালকুলেটরে সাবধান
$\dfrac{1.45}{1.50}=0.9667$। একে $0.97$ লিখে $\sin^{-1}$ করলে $75.9^\circ$ আসে, আর পুরো মান রেখে করলে আসে $75.2^\circ$, অর্থাৎ প্রায় $75^\circ$। তাই ক্যালকুলেটরে **ভগ্নাংশটাই সরাসরি** বসাও: $\sin^{-1}(1.45\div1.50)$।
:::

::: fig চিত্র: কোর $1.50$, ক্ল্যাড $1.45$ হলে তিনটি আপতন কোণে তিন রকম ফল
<svg viewBox="0 0 560 250" width="520" class="anim">
<rect x="8" y="32" width="176" height="60" class="fillA nostroke"/>
<rect x="8" y="92" width="176" height="86" class="fillY nostroke"/>
<line x1="8" y1="92" x2="184" y2="92" class="sA"/>
<text x="14" y="48" class="bn small tA" text-anchor="start">ক্ল্যাড</text>
<text x="14" y="170" class="bn small" text-anchor="start">কোর</text>
<line x1="96" y1="50" x2="96" y2="152" class="dash thin"/>
<line x1="18" y1="137" x2="96" y2="92" pathLength="1" class="draw s1 sR"/>
<polygon points="64.8,110 59,118 55,111.1" class="s1" style="fill:#d92d20;stroke:none"/>
<path d="M96 118 A26 26 0 0 1 73.5 105" class="arc s1"/>
<line x1="96" y1="92" x2="174" y2="53.3" pathLength="1" class="draw s2 sR"/>
<polygon points="142.9,68.7 136.6,76.3 133.1,69.1" class="s2" style="fill:#d92d20;stroke:none"/>
<line x1="96" y1="92" x2="174" y2="137" class="s2 sR thin" opacity="0.5"/>
<text x="96" y="20" class="num b" text-anchor="middle">θ = 60°</text>
<text x="96" y="200" class="bn b tR s2" text-anchor="middle">ক্ল্যাডে পালিয়ে যায়</text>
<text x="96" y="220" class="bn small s2" text-anchor="middle">আপতন কোণ < θ<tspan dy="4" font-size="10">c</tspan></text>
<rect x="192" y="32" width="176" height="60" class="fillA nostroke"/>
<rect x="192" y="92" width="176" height="86" class="fillY nostroke"/>
<line x1="192" y1="92" x2="368" y2="92" class="sA"/>
<text x="198" y="48" class="bn small tA" text-anchor="start">ক্ল্যাড</text>
<text x="198" y="170" class="bn small" text-anchor="start">কোর</text>
<line x1="280" y1="50" x2="280" y2="152" class="dash thin"/>
<line x1="198" y1="113.7" x2="280" y2="92" pathLength="1" class="draw s3 sR"/>
<polygon points="247.4,100.6 239.8,106.8 237.7,99.1" class="s3" style="fill:#d92d20;stroke:none"/>
<path d="M280 118 A26 26 0 0 1 254.9 98.7" class="arc s3"/>
<line x1="280" y1="92" x2="362" y2="92" pathLength="1" class="draw s4 sR"/>
<polygon points="329.6,92 320.6,96 320.6,88" class="s4" style="fill:#d92d20;stroke:none"/>
<text x="280" y="20" class="num b" text-anchor="middle">θ = 75°</text>
<text x="280" y="200" class="bn b tB s4" text-anchor="middle">তল ঘেঁষে যায়</text>
<text x="280" y="220" class="bn small s4" text-anchor="middle">আপতন কোণ = θ<tspan dy="4" font-size="10">c</tspan></text>
<rect x="376" y="32" width="176" height="60" class="fillA nostroke"/>
<rect x="376" y="92" width="176" height="86" class="fillY nostroke"/>
<line x1="376" y1="92" x2="552" y2="92" class="sA"/>
<text x="382" y="48" class="bn small tA" text-anchor="start">ক্ল্যাড</text>
<text x="382" y="170" class="bn small" text-anchor="start">কোর</text>
<line x1="464" y1="50" x2="464" y2="152" class="dash thin"/>
<line x1="382" y1="106.5" x2="464" y2="92" pathLength="1" class="draw s5 sR"/>
<polygon points="431.5,97.7 423.4,103.2 422,95.3" class="s5" style="fill:#d92d20;stroke:none"/>
<path d="M464 118 A26 26 0 0 1 438.4 96.5" class="arc s5"/>
<line x1="464" y1="92" x2="546" y2="106.5" pathLength="1" class="draw s6 sR"/>
<polygon points="513.5,100.7 504,103.1 505.4,95.2" class="s6" style="fill:#d92d20;stroke:none"/>
<text x="464" y="20" class="num b" text-anchor="middle">θ = 80°</text>
<text x="464" y="200" class="bn b tC s6" text-anchor="middle">পূর্ণ অভ্যন্তরীণ প্রতিফলন</text>
<text x="464" y="220" class="bn small s6" text-anchor="middle">আপতন কোণ > θ<tspan dy="4" font-size="10">c</tspan></text>
</svg>
:::

::: warn কোণ মাপো লম্ব থেকে, দেয়াল থেকে নয়
আপতন কোণ $75^\circ$ মানে রশ্মি **লম্বের** সঙ্গে $75^\circ$ কোণে আছে। দেয়ালের সঙ্গে তখন কোণ মাত্র $90^\circ-75^\circ=15^\circ$। অর্থাৎ আলো প্রায় দেয়াল ঘেঁষে চলে। এ জন্যই ফাইবারের ছবিতে রশ্মিগুলো এত শোয়ানো।
:::

::: example বাড়তি উদাহরণ ১
একটি ফাইবারের কোরের প্রতিসরণাঙ্ক $1.48$ এবং ক্ল্যাডের $1.44$। কোরের ভেতরে একটি রশ্মি বিভেদতলে $70^\circ$ কোণে এবং আরেকটি $80^\circ$ কোণে পড়ল। কোনটি কোরে আটকে থাকবে?

::: sol
**দেওয়া আছে:** $n_1=1.44$, $n_2=1.48$, আপতন কোণ $70^\circ$ ও $80^\circ$

**নির্ণেয়:** কোন রশ্মির পূর্ণ অভ্যন্তরীণ প্রতিফলন হবে

**সূত্র:** $\theta_c=\sin^{-1}\!\left(\dfrac{n_1}{n_2}\right)$

$$\begin{aligned}
\theta_c &= \sin^{-1}\!\left(\frac{1.44}{1.48}\right) \\
&= \sin^{-1}(0.97297) \\
&= 76.6^\circ
\end{aligned}$$

- $70^\circ<76.6^\circ$, তাই প্রথম রশ্মির কিছুটা প্রতিসরিত হয়ে ক্ল্যাডে চলে যাবে।
- $80^\circ>76.6^\circ$, তাই দ্বিতীয় রশ্মির পূর্ণ অভ্যন্তরীণ প্রতিফলন হবে।

**উত্তর:** $80^\circ$ কোণে পড়া রশ্মিটি কোরে আটকে থাকবে।
:::
:::

::: example বাড়তি উদাহরণ ২
কোরের প্রতিসরণাঙ্ক $1.50$ হলে $300\,\mathrm{km}$ লম্বা ফাইবার পার হতে আলোর কত সময় লাগবে? (ধরে নাও আলো কোরের মাঝ বরাবর সোজা যায়; শূন্যস্থানে আলোর বেগ $c=3\times10^8\,\mathrm{m\,s^{-1}}$)

::: sol
**দেওয়া আছে:** $n=1.50$, $s=300\,\mathrm{km}=3\times10^5\,\mathrm{m}$, $c=3\times10^8\,\mathrm{m\,s^{-1}}$

**নির্ণেয়:** সময় $t$

**সূত্র:** $v=\dfrac{c}{n}$ এবং $t=\dfrac{s}{v}$

$$\begin{aligned}
v &= \frac{3\times10^8\,\mathrm{m\,s^{-1}}}{1.50} = 2\times10^8\,\mathrm{m\,s^{-1}} \\[4pt]
t &= \frac{3\times10^5\,\mathrm{m}}{2\times10^8\,\mathrm{m\,s^{-1}}} = 1.5\times10^{-3}\,\mathrm{s}
\end{aligned}$$

**উত্তর:** $1.5\times10^{-3}\,\mathrm{s}$, অর্থাৎ এক সেকেন্ডের হাজার ভাগের দেড় ভাগ।
:::
:::
