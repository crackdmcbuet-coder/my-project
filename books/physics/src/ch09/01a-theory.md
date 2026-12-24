::: goals
- প্রতিসরণের দুটি সূত্র ব্যাখ্যা করতে এবং অঙ্কে কাজে লাগাতে পারবে।
- প্রতিসরণাঙ্ক কী, তা ব্যাখ্যা করতে পারবে।
- পূর্ণ অভ্যন্তরীণ প্রতিফলন কখন ও কেন হয়, তা ব্যাখ্যা করতে পারবে।
- অপটিক্যাল ফাইবারের ব্যবহার ব্যাখ্যা করতে পারবে।
- লেন্স কী এবং তা কত রকম, বলতে পারবে।
- আলোক রশ্মির ক্রিয়ারেখা এঁকে লেন্সের বিভিন্ন রাশি বর্ণনা করতে পারবে।
- রশ্মিচিত্র এঁকে লেন্সে সৃষ্ট প্রতিবিম্বের জায়গা, আকার ও প্রকৃতি বর্ণনা করতে পারবে।
- লেন্সের ক্ষমতা ব্যাখ্যা করতে পারবে।
:::

## ৯.১ আলোর প্রতিসরণ, প্রতিসরণাঙ্ক ও প্রতিসরণের সূত্র

পানিভরা গ্লাসে একটা চামচ ডোবালে মনে হয় চামচটা পানির তলে এসে ভেঙে গেছে। চামচ ভাঙেনি, দিক বদলেছে আলো। শূন্যস্থানে আলো প্রতি সেকেন্ডে $2.99792458\times10^8\,\mathrm{m}$ যায়; অন্য কোনো মাধ্যমে ঢুকলে এই বেগ কমে যায়, আর বেগের এই তফাতের জন্যই এক মাধ্যম থেকে অন্য মাধ্যমে যাওয়ার সময় আলোক রশ্মি বেঁকে যায়। এই একটি ঘটনা থেকেই আসে অপটিক্যাল ফাইবার, মরীচিকা আর লেন্স।

::: fig চিত্র: এক নজরে পুরো অধ্যায়
<svg viewBox="0 0 560 372" width="520" class="anim">
<rect x="6.0" y="6.0" width="262.0" height="160.0" rx="10" class="fillY sN s1"/>
<text x="20.0" y="31.0" class="bn b tB s1" text-anchor="start">১. বেগ কমে</text>
<rect x="18.0" y="44.0" width="238.0" height="70.0" rx="6" class="fillW nostroke s1"/>
<text x="137.0" y="134.0" class="bn small s1" text-anchor="middle">প্রতিসরণাঙ্ক দিয়ে মাপা হয়</text>
<text x="137.0" y="154.0" class="bn small s1" text-anchor="middle">কত গুণ কমল: n = c/v</text>
<line x1="30.0" y1="66.0" x2="240.0" y2="66.0" class="dash sG thin s1"/>
<text x="64.0" y="60.0" class="bn small s1" text-anchor="middle">শূন্যস্থান</text>
<text x="64.0" y="98.0" class="bn small s1" text-anchor="middle">পানি</text>
<line x1="110.0" y1="56.0" x2="240.0" y2="56.0" class="arrow sR thick s1"/>
<line x1="110.0" y1="94.0" x2="208.0" y2="94.0" class="arrow sA thick s1"/>
<line x1="270.0" y1="86.0" x2="290.0" y2="86.0" class="arrow s2"/>
<rect x="292.0" y="6.0" width="262.0" height="160.0" rx="10" class="fillA sA s2"/>
<text x="306.0" y="31.0" class="bn b tA s2" text-anchor="start">২. রশ্মি বাঁকে</text>
<rect x="304.0" y="44.0" width="238.0" height="70.0" rx="6" class="fillW nostroke s2"/>
<text x="423.0" y="134.0" class="bn small s2" text-anchor="middle">প্রতিসরণের দুটি সূত্র</text>
<text x="423.0" y="154.0" class="bn small s2" text-anchor="middle">n₁ sin θ₁ = n₂ sin θ₂</text>
<rect x="304.0" y="79.0" width="238.0" height="35.0" class="nostroke s2" style="fill:#cfe6fb"/>
<line x1="423.0" y1="46.0" x2="423.0" y2="112.0" class="dash thin s2"/>
<line x1="389.3" y1="50.7" x2="423.0" y2="79.0" pathLength="1" class="draw sR thick s2"/>
<polygon points="411.7,69.5 401.1,66.5 406.9,59.6" class="nostroke s2" style="fill:#d92d20"/>
<line x1="423.0" y1="79.0" x2="442.4" y2="111.7" pathLength="1" class="draw sR thick s2"/>
<polygon points="439.1,106.2 430.2,99.9 437.9,95.3" class="nostroke s2" style="fill:#d92d20"/>
<path d="M423 168 V188 H137 V204" class="s3"/>
<line x1="137.0" y1="196.0" x2="137.0" y2="206.0" class="arrow s3"/>
<line x1="423.0" y1="188.0" x2="423.0" y2="206.0" class="arrow s4"/>
<rect x="6.0" y="206.0" width="262.0" height="160.0" rx="10" class="fillC sC s3"/>
<text x="20.0" y="231.0" class="bn b tC s3" text-anchor="start">৩. পূর্ণ অভ্যন্তরীণ প্রতিফলন</text>
<rect x="18.0" y="244.0" width="238.0" height="70.0" rx="6" class="fillW nostroke s3"/>
<text x="137.0" y="334.0" class="bn small s3" text-anchor="middle">অপটিক্যাল ফাইবার, রংধনু,</text>
<text x="137.0" y="354.0" class="bn small s3" text-anchor="middle">মরীচিকা</text>
<rect x="18.0" y="258.0" width="238.0" height="56.0" class="nostroke s3" style="fill:#cfe6fb"/>
<line x1="67.0" y1="302.0" x2="137.0" y2="258.0" pathLength="1" class="draw sR thick s3"/>
<polygon points="109.7,275.1 103.7,284.3 98.9,276.7" class="nostroke s3" style="fill:#d92d20"/>
<line x1="137.0" y1="258.0" x2="207.0" y2="302.0" pathLength="1" class="draw sR thick s3"/>
<polygon points="179.7,284.9 168.9,283.3 173.7,275.7" class="nostroke s3" style="fill:#d92d20"/>
<line x1="137.0" y1="248.0" x2="137.0" y2="308.0" class="dash thin s3"/>
<rect x="292.0" y="206.0" width="262.0" height="160.0" rx="10" class="fillD sD s4"/>
<text x="306.0" y="231.0" class="bn b tD s4" text-anchor="start">৪. লেন্স</text>
<rect x="304.0" y="244.0" width="238.0" height="70.0" rx="6" class="fillW nostroke s4"/>
<text x="423.0" y="334.0" class="bn small s4" text-anchor="middle">উত্তল ও অবতল লেন্স, প্রতিবিম্ব,</text>
<text x="423.0" y="354.0" class="bn small s4" text-anchor="middle">লেন্সের ক্ষমতা</text>
<line x1="312.0" y1="279.0" x2="536.0" y2="279.0" class="thin sG s4"/>
<path d="M400 248 Q414 279 400 310 Q386 279 400 248" class="fillA sA s4"/>
<line x1="316.0" y1="261.0" x2="400.0" y2="261.0" class="sR s4"/>
<line x1="400.0" y1="261.0" x2="530.0" y2="287.0" class="arrow sR s4"/>
<line x1="316.0" y1="297.0" x2="400.0" y2="297.0" class="sR s4"/>
<line x1="400.0" y1="297.0" x2="530.0" y2="271.0" class="arrow sR s4"/>
<circle cx="490.0" cy="279.0" r="3" class="dot s4"/>
</svg>
:::

### এক মাধ্যম থেকে আরেক মাধ্যমে: তিনটি ঘটনা

আলো যখন এক মাধ্যম থেকে অন্য মাধ্যমের সীমানায় পৌঁছায়, তখন তিনটি ভিন্ন ঘটনা ঘটতে পারে।

::: fig চিত্র: দুই মাধ্যমের সীমানায় আলোর তিন পরিণতি
<svg viewBox="0 0 560 300" width="500" class="anim">
<rect x="120.0" y="20.0" width="320.0" height="120.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="120.0" y="140.0" width="320.0" height="140.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="120.0" y1="140.0" x2="440.0" y2="140.0" class=""/>
<line x1="280.0" y1="24.0" x2="280.0" y2="272.0" class="dash thin"/>
<text x="24.0" y="60.0" class="bn b" text-anchor="start">প্রথম মাধ্যম</text>
<text x="24.0" y="80.0" class="bn small" text-anchor="start">(বাতাস)</text>
<text x="24.0" y="250.0" class="bn b tA" text-anchor="start">দ্বিতীয় মাধ্যম</text>
<text x="24.0" y="270.0" class="bn small tA" text-anchor="start">(পানি)</text>
<line x1="165.1" y1="43.6" x2="280.0" y2="140.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="232.1,99.8 221.6,96.8 227.4,90.0" class="nostroke s1" style="fill:#d92d20"/>
<text x="190.0" y="34.0" class="bn tR s1" text-anchor="middle">আপতিত রশ্মি</text>
<line x1="280.0" y1="140.0" x2="387.2" y2="50.0" pathLength="1" class="draw sB s2"/>
<polygon points="342.8,87.3 338.0,97.2 332.3,90.3" class="nostroke s2" style="fill:#c2410c"/>
<text x="450.0" y="60.0" class="bn b tB s2" text-anchor="start">১. প্রতিফলন</text>
<text x="450.0" y="78.0" class="bn small s2" text-anchor="start">আলো ফিরে আসে</text>
<line x1="446.0" y1="56.0" x2="389.2" y2="54.0" class="lead s2"/>
<line x1="280.0" y1="140.0" x2="364.1" y2="259.4" pathLength="1" class="draw sA thick s3"/>
<polygon points="329.1,209.7 319.7,204.1 327.0,199.0" class="nostroke s3" style="fill:#1b6ca8"/>
<text x="450.0" y="222.0" class="bn b tA s3" text-anchor="start">২. প্রতিসরণ</text>
<text x="450.0" y="240.0" class="bn small s3" text-anchor="start">আলো ভেতরে ঢোকে</text>
<line x1="446.0" y1="218.0" x2="345.4" y2="229.9" class="lead s3"/>
<circle cx="290.7" cy="165.9" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="308.7" cy="167.9" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="302.7" cy="186.8" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="324.1" cy="186.4" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="315.0" cy="207.4" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="339.3" cy="205.0" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="327.6" cy="227.9" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="354.3" cy="223.8" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<circle cx="340.3" cy="248.3" r="2.6" class="nostroke s4" style="fill:#f59e0b"/>
<text x="196.0" y="190.0" class="bn b s4" text-anchor="middle" style="fill:#9a5b00">৩. শোষণ</text>
<text x="196.0" y="208.0" class="bn small s4" text-anchor="middle">খানিকটা আলো</text>
<text x="196.0" y="224.0" class="bn small s4" text-anchor="middle">মাধ্যম শুষে নেয়</text>
<line x1="232.0" y1="188.0" x2="292.4" y2="176.5" class="lead s4"/>
</svg>
:::

::: cards তিন ঘটনার পরিচয়
- **প্রতিফলন**
  খানিকটা আলো প্রথম মাধ্যমে ফিরে আসে। এটি আগের অধ্যায়ের বিষয়।
- **প্রতিসরণ**
  আলো দ্বিতীয় মাধ্যমে প্রবেশ করে। এই অধ্যায়ের মূল বিষয়।
- **শোষণ**
  খানিকটা আলো দ্বিতীয় মাধ্যম শুষে নেয়। এটি নিয়ে এখানে আলোচনা নেই।
:::

::: formula আলোর প্রতিসরণ (refraction of light)
আলো এক মাধ্যম থেকে অন্য মাধ্যমে তির্যকভাবে প্রবেশ করার সময় মাধ্যম দুটির সীমানায় দিক পরিবর্তন করে। আলোর এই দিক পরিবর্তনের ঘটনাই **আলোর প্রতিসরণ**।
:::

### বেগ কমলে রশ্মি বাঁকে কেন?

::: concept মাঠ থেকে কাদায় নামা সারি
কয়েকজন বন্ধু হাত ধরে এক সারিতে তেরছাভাবে মাঠ থেকে কাদায় নামছে। যে প্রান্ত আগে কাদায় পড়ে, তার গতি আগে কমে যায়; অন্য প্রান্ত তখনো শক্ত মাঠে জোরে হাঁটছে। ফলে পুরো সারিটাই ঘুরে যায়, চলার দিকও বদলে যায়। আলোর বেলায় মাঠ হলো বাতাস, আর কাদা হলো পানি বা কাচ। সারিটি যদি সোজাসুজি (লম্বভাবে) কাদায় নামত, সবার গতি একসাথে কমত, দিক বদলাত না।
:::

::: fig চিত্র: এক প্রান্ত আগে ধীর হলে পুরো সারি ঘুরে যায়
<svg viewBox="0 0 560 330" width="500" class="anim">
<rect x="10.0" y="10.0" width="540.0" height="150.0" class="nostroke" style="fill:#f4f1ea"/>
<rect x="10.0" y="160.0" width="540.0" height="160.0" class="nostroke" style="fill:#e6cfa8"/>
<line x1="10.0" y1="160.0" x2="550.0" y2="160.0" class=""/>
<text x="20.0" y="32.0" class="bn" text-anchor="start">শক্ত মাঠ (জোরে হাঁটা যায়)</text>
<text x="20.0" y="308.0" class="bn" text-anchor="start">কাদা (হাঁটা ধীর)</text>
<line x1="127.9" y1="124.6" x2="206.4" y2="31.1" class="thick s1" style="stroke:#93a4b8"/>
<circle cx="127.9" cy="124.6" r="5" class="nostroke s1" style="fill:#93a4b8"/>
<circle cx="147.5" cy="101.3" r="5" class="nostroke s1" style="fill:#93a4b8"/>
<circle cx="167.1" cy="77.9" r="5" class="nostroke s1" style="fill:#93a4b8"/>
<circle cx="186.7" cy="54.5" r="5" class="nostroke s1" style="fill:#93a4b8"/>
<circle cx="206.4" cy="31.1" r="5" class="nostroke s1" style="fill:#93a4b8"/>
<line x1="170.0" y1="160.0" x2="248.5" y2="66.4" class="thick s2" style="stroke:#1b6ca8"/>
<circle cx="170.0" cy="160.0" r="5" class="nostroke s2" style="fill:#1b6ca8"/>
<circle cx="189.6" cy="136.6" r="5" class="nostroke s2" style="fill:#1b6ca8"/>
<circle cx="209.3" cy="113.2" r="5" class="nostroke s2" style="fill:#1b6ca8"/>
<circle cx="228.9" cy="89.8" r="5" class="nostroke s2" style="fill:#1b6ca8"/>
<circle cx="248.5" cy="66.4" r="5" class="nostroke s2" style="fill:#1b6ca8"/>
<line x1="248.5" y1="66.4" x2="360.0" y2="160.0" class="arrow sR s3"/>
<line x1="170.0" y1="160.0" x2="210.1" y2="237.6" class="arrow sR s3"/>
<line x1="210.1" y1="237.6" x2="360.0" y2="160.0" class="thick s4" style="stroke:#18794e"/>
<circle cx="210.1" cy="237.6" r="5" class="nostroke s4" style="fill:#18794e"/>
<circle cx="247.6" cy="218.2" r="5" class="nostroke s4" style="fill:#18794e"/>
<circle cx="285.1" cy="198.8" r="5" class="nostroke s4" style="fill:#18794e"/>
<circle cx="322.5" cy="179.4" r="5" class="nostroke s4" style="fill:#18794e"/>
<circle cx="360.0" cy="160.0" r="5" class="nostroke s4" style="fill:#18794e"/>
<line x1="237.7" y1="290.8" x2="387.6" y2="213.3" class="thick s5" style="stroke:#7fb89a"/>
<circle cx="237.7" cy="290.8" r="5" class="nostroke s5" style="fill:#7fb89a"/>
<circle cx="275.2" cy="271.5" r="5" class="nostroke s5" style="fill:#7fb89a"/>
<circle cx="312.6" cy="252.1" r="5" class="nostroke s5" style="fill:#7fb89a"/>
<circle cx="350.1" cy="232.7" r="5" class="nostroke s5" style="fill:#7fb89a"/>
<circle cx="387.6" cy="213.3" r="5" class="nostroke s5" style="fill:#7fb89a"/>
<path d="M204.0 160 A34 34 0 0 0 191.9 134.0" class="arc s2"/>
<text x="216.0" y="146.0" class="lbl s2" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<path d="M308.0 160 A52 52 0 0 0 313.8 183.9" class="arc s4"/>
<text x="294.0" y="180.0" class="lbl s4" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="156.0" y="152.0" class="lbl s2" text-anchor="middle">A</text>
<text x="252.5" y="54.4" class="lbl s2" text-anchor="middle">B</text>
<text x="374.0" y="152.0" class="lbl s3" text-anchor="middle">C</text>
<text x="196.1" y="251.6" class="lbl s3" text-anchor="middle">D</text>
<text x="326.3" y="109.2" class="lbl s3" text-anchor="middle">v<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan><tspan dy="-4" class="lbl"> t</tspan></text>
<text x="166.1" y="204.8" class="lbl s3" text-anchor="middle">v<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan><tspan dy="-4" class="lbl"> t</tspan></text>
<text x="404.0" y="60.0" class="bn small s3" text-anchor="start">B প্রান্ত শক্ত মাঠে:</text>
<text x="404.0" y="78.0" class="bn small s3" text-anchor="start">বেশি পথ যায়</text>
<text x="20.0" y="214.0" class="bn small s3" text-anchor="start">A প্রান্ত কাদায়:</text>
<text x="20.0" y="232.0" class="bn small s3" text-anchor="start">কম পথ যায়</text>
<text x="424.0" y="236.0" class="bn small tC s5" text-anchor="start">সারি ঘুরে গেল,</text>
<text x="424.0" y="254.0" class="bn small tC s5" text-anchor="start">চলার দিকও বদলাল</text>
</svg>
:::

### প্রতিসরণাঙ্ক

কোন মাধ্যমে আলো কতটা ধীর হয়, তা একটিমাত্র সংখ্যা দিয়ে বলা যায়। সেই সংখ্যাটির নাম **প্রতিসরণাঙ্ক** (refractive index)।

::: formula প্রতিসরণাঙ্ক
কোনো মাধ্যমে আলোর বেগ শূন্যস্থানে আলোর বেগের যত গুণ কম, সেটিই ওই মাধ্যমের প্রতিসরণাঙ্ক।

$$n=\frac{c}{v}\qquad\qquad v=\frac{c}{n}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---:|
| $n$ | মাধ্যমের প্রতিসরণাঙ্ক | একক নেই |
| $c$ | শূন্যস্থানে আলোর বেগ: $2.99\times10^8\,\mathrm{m/s}$, ব্যবহারিক ক্ষেত্রে $3\times10^8\,\mathrm{m/s}$ ধরা হয় | $\mathrm{m\,s^{-1}}$ |
| $v$ | মাধ্যমে আলোর বেগ | $\mathrm{m\,s^{-1}}$ |

::: cards সূত্রটি থেকে তিনটি কথা
- **একক নেই**
  দুটি বেগের অনুপাত, তাই $n$ শুধু একটি সংখ্যা।
- **মান $1$ থেকে বেশি**
  আলোর সর্বোচ্চ বেগ $c$। যেকোনো মাধ্যমে $v<c$, তাই $n>1$। শূন্য মাধ্যমে $n=1$।
- **$n$ বড় মানে আলো ধীর**
  $c$ নির্দিষ্ট, তাই $n$ যত বড়, $v$ তত ছোট।
:::

**পানির প্রতিসরণাঙ্ক।** $20^\circ\mathrm{C}$ তাপমাত্রার পানিতে আলোর বেগ $2.26\times10^8\,\mathrm{m/s}$। তাই

$$n=\frac{c}{v}=\frac{3\times10^8\,\mathrm{m/s}}{2.26\times10^8\,\mathrm{m/s}}=1.33$$

অর্থাৎ শূন্যস্থানে আলোর বেগ এই পানিতে আলোর বেগের $1.33$ গুণ।

**ফাইবারের ভেতরে আলোর বেগ।** অপটিক্যাল ফাইবারের কাচের তন্তুর প্রতিসরণাঙ্ক $1.5$। তাই

$$v=\frac{c}{n}=\frac{3\times10^8\,\mathrm{m\,s^{-1}}}{1.50}=2.00\times10^8\,\mathrm{m\,s^{-1}}$$

**টেবিল ৯.০১: বিভিন্ন মাধ্যমে আলোর প্রতিসরণাঙ্ক**

| মাধ্যম | প্রতিসরণাঙ্ক, $n$ | যা মনে রাখবে |
|:---|:---:|:---|
| শূন্য মাধ্যম | $1.00$ | তুলনার ভিত্তি |
| বাতাস | $1.00029$ | $1$-এর এত কাছে যে অঙ্কে $1$ ধরি |
| পানি ($20^\circ\mathrm{C}$) | $1.33$ | প্রায় $\dfrac43$ |
| সাধারণ কাচ | $1.52$ | প্রায় $\dfrac32$ |
| হীরা | $2.42$ | টেবিলে সবচেয়ে বেশি |

::: example উদাহরণ: পাঁচ মাধ্যমে আলোর বেগ (পাঠ্যবই পৃষ্ঠা ২৪৩-২৪৪)
টেবিল ৯.০১-এর মাধ্যমগুলোতে আলোর বেগ কত, বের করো।

::: sol
**দেওয়া আছে:** শূন্যস্থানে আলোর বেগ $c=3\times10^8\,\mathrm{m\,s^{-1}}$ এবং টেবিলের $n$-এর মান।

**নির্ণেয়:** প্রতিটি মাধ্যমে আলোর বেগ $v$।

**সূত্র:** $n=\dfrac cv$, অর্থাৎ $v=\dfrac cn$

| মাধ্যম | হিসাব | বেগ, $v$ |
|:---|:---:|:---:|
| শূন্য মাধ্যম | $\dfrac{3\times10^8}{1.00}$ | $3\times10^8\,\mathrm{m\,s^{-1}}$ |
| বাতাস | $\dfrac{3\times10^8}{1.00029}$ | $3\times10^8\,\mathrm{m\,s^{-1}}$ (প্রায়) |
| পানি | $\dfrac{3\times10^8}{1.33}$ | $2.26\times10^8\,\mathrm{m\,s^{-1}}$ |
| সাধারণ কাচ | $\dfrac{3\times10^8}{1.52}$ | $1.97\times10^8\approx2\times10^8\,\mathrm{m\,s^{-1}}$ |
| হীরা | $\dfrac{3\times10^8}{2.42}$ | $1.24\times10^8\,\mathrm{m\,s^{-1}}$ |

**উত্তর:** শূন্য মাধ্যম ও বাতাসে $3\times10^8$, পানিতে $2.26\times10^8$, সাধারণ কাচে প্রায় $2\times10^8$ এবং হীরাতে $1.24\times10^8\,\mathrm{m\,s^{-1}}$।
:::
:::

::: fig চিত্র: প্রতিসরণাঙ্ক যত বেশি, আলো তত ধীর
<svg viewBox="0 0 560 262" width="500" class="anim">
<line x1="130.0" y1="24.0" x2="130.0" y2="218.0" class="axis"/>
<text x="130.0" y="236.0" class="num" text-anchor="middle">0</text>
<line x1="240.0" y1="24.0" x2="240.0" y2="218.0" class="grid"/>
<text x="240.0" y="236.0" class="num" text-anchor="middle">1</text>
<line x1="350.0" y1="24.0" x2="350.0" y2="218.0" class="grid"/>
<text x="350.0" y="236.0" class="num" text-anchor="middle">2</text>
<line x1="460.0" y1="24.0" x2="460.0" y2="218.0" class="grid"/>
<text x="460.0" y="236.0" class="num" text-anchor="middle">3</text>
<line x1="130.0" y1="218.0" x2="498.5" y2="218.0" class="axis arrow"/>
<text x="295.0" y="256.0" class="bn small" text-anchor="middle">আলোর বেগ (×10⁸ ms⁻¹)</text>
<text x="120.0" y="50.0" class="bn" text-anchor="end">শূন্য মাধ্যম</text>
<rect x="130.0" y="32.0" width="330.0" height="26.0" class="fillGold nostroke s1"/>
<text x="138.0" y="50.0" class="num s1" text-anchor="start">n = 1.00</text>
<text x="468.0" y="50.0" class="num b s1" text-anchor="start">3</text>
<text x="120.0" y="87.0" class="bn" text-anchor="end">বাতাস</text>
<rect x="130.0" y="69.0" width="329.9" height="26.0" class="fillY nostroke s2"/>
<text x="138.0" y="87.0" class="num s2" text-anchor="start">n = 1.00029</text>
<text x="467.9" y="87.0" class="num b s2" text-anchor="start">3</text>
<text x="120.0" y="124.0" class="bn" text-anchor="end">পানি (20°C)</text>
<rect x="130.0" y="106.0" width="248.1" height="26.0" class="fillBlue nostroke s3"/>
<text x="138.0" y="124.0" class="num tW s3" text-anchor="start">n = 1.33</text>
<text x="386.1" y="124.0" class="num b s3" text-anchor="start">2.26</text>
<text x="120.0" y="161.0" class="bn" text-anchor="end">সাধারণ কাচ</text>
<rect x="130.0" y="143.0" width="217.1" height="26.0" class="fillGreen nostroke s4"/>
<text x="138.0" y="161.0" class="num tW s4" text-anchor="start">n = 1.52</text>
<text x="355.1" y="161.0" class="num b s4" text-anchor="start">1.97 ≈ 2</text>
<text x="120.0" y="198.0" class="bn" text-anchor="end">হীরা</text>
<rect x="130.0" y="180.0" width="136.4" height="26.0" class="nostroke s5" style="fill:#8b6fd0"/>
<text x="138.0" y="198.0" class="num tW s5" text-anchor="start">n = 2.42</text>
<text x="274.4" y="198.0" class="num b s5" text-anchor="start">1.24</text>
</svg>
:::

::: example বাড়তি উদাহরণ: বেগ থেকে প্রতিসরণাঙ্ক
একটি স্বচ্ছ পদার্থে আলোর বেগ $1.8\times10^8\,\mathrm{m\,s^{-1}}$। পদার্থটির প্রতিসরণাঙ্ক কত?

::: sol
**দেওয়া আছে:** $c=3\times10^8\,\mathrm{m\,s^{-1}}$, $v=1.8\times10^8\,\mathrm{m\,s^{-1}}$

**নির্ণেয়:** প্রতিসরণাঙ্ক $n$

**সূত্র:** $n=\dfrac cv$

$$n=\frac{3\times10^8\,\mathrm{m\,s^{-1}}}{1.8\times10^8\,\mathrm{m\,s^{-1}}}=1.67$$

**উত্তর:** প্রতিসরণাঙ্ক $1.67$ (একক নেই)।
:::
:::

::: example বাড়তি উদাহরণ: ফাইবারে আলোর সময়
$10\,\mathrm{km}$ লম্বা একটি ফাইবারের কাচের তন্তুর প্রতিসরণাঙ্ক $1.5$। তন্তু বরাবর সোজা গেলে এক মাথা থেকে অন্য মাথায় যেতে আলোর কত সময় লাগবে?

::: sol
**দেওয়া আছে:** দূরত্ব $s=10\,\mathrm{km}=10^4\,\mathrm{m}$, $n=1.5$, $c=3\times10^8\,\mathrm{m\,s^{-1}}$

**নির্ণেয়:** সময় $t$

**সূত্র:** $v=\dfrac cn$ এবং $t=\dfrac sv$

$$\begin{aligned}
v&=\frac{3\times10^8\,\mathrm{m\,s^{-1}}}{1.5}=2\times10^8\,\mathrm{m\,s^{-1}}\\
t&=\frac{10^4\,\mathrm{m}}{2\times10^8\,\mathrm{m\,s^{-1}}}=5\times10^{-5}\,\mathrm{s}
\end{aligned}$$

**উত্তর:** $5\times10^{-5}\,\mathrm{s}$, অর্থাৎ এক সেকেন্ডের কুড়ি হাজার ভাগের এক ভাগ।
:::
:::

::: warn তরঙ্গদৈর্ঘ্যের কথাও বলতে হয়
শূন্য মাধ্যম ছাড়া অন্য যেকোনো মাধ্যমের প্রতিসরণাঙ্ক আলোর **তরঙ্গদৈর্ঘ্যের** ওপর নির্ভর করে। একই কাচে লাল আর বেগুনি আলোর জন্য $n$ সামান্য আলাদা। তাই প্রতিসরণাঙ্ক নিখুঁতভাবে বলতে হলে কোন তরঙ্গদৈর্ঘ্যের আলোতে মাপা হয়েছে, সেটিও বলে দিতে হয়।
:::
