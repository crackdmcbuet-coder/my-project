### আর্কিমিডিসের নীতি এবং প্লবতা (Archimedes' Principle and Buoyancy)

::: concept পানিতে সবকিছু হালকা লাগে কেন
পুকুরে নেমে ভরা কলসি বা কোনো বন্ধুকে সহজেই তোলা যায়, কিন্তু পানির বাইরে আনলেই ভারী লাগে। কারণ পানি বস্তুকে নিচ থেকে উপরে ঠেলে। বস্তুটি যতটুকু পানির জায়গা দখল করে, এই ঠেলা ঠিক ততটুকু পানির ওজনের সমান।
:::

::: formula আর্কিমিডিসের নীতি
কোনো বস্তুকে তরলে ডোবালে তার ওজন যতটুকু কমে যায়, তা বস্তুটির সরিয়ে দেওয়া (অপসারিত) তরলের ওজনের সমান।

**প্লবতা (buoyancy):** ডোবানো বস্তুর উপর তরলের দেওয়া এই ঊর্ধ্বমুখী বল।
:::

#### নীতিটির প্রতিপাদন

হিসাব সহজ করতে একটি সিলিন্ডার নেওয়া হলো; অন্য যেকোনো আকৃতির বস্তুর জন্যও ফল একই। সিলিন্ডারের উচ্চতা $h$, উপরের ও নিচের তলের ক্ষেত্রফল $A$। তরলের পৃষ্ঠ থেকে উপরের তলের গভীরতা $h_1$ ও নিচের তলের গভীরতা $h_2$। তরলের ঘনত্ব $\rho$।

::: fig চিত্র ৫.০৪ অবলম্বনে: নিচের তলে বল বেশি, তাই লব্ধি বল উপরের দিকে (তীরের দৈর্ঘ্য বলের অনুপাতে)
<svg viewBox="0 0 530 330" width="520" class="anim">
<rect x="170" y="80" width="160" height="225" rx="0" class="fillA nostroke"/>
<ellipse cx="250" cy="305" rx="80" ry="13" class="fillA sG"/>
<rect x="171" y="290" width="158" height="14" rx="0" class="fillA nostroke"/>
<ellipse cx="250" cy="80" rx="80" ry="13" class="fillA sA"/>
<line x1="170" y1="35" x2="170" y2="305" class="thick sG"/>
<line x1="330" y1="35" x2="330" y2="305" class="thick sG"/>
<ellipse cx="250" cy="35" rx="86" ry="13" class="thick sG"/>
<rect x="205" y="130" width="70" height="90" rx="0" class="fillY nostroke"/>
<ellipse cx="240" cy="220" rx="35" ry="9" class="fillY sN"/>
<rect x="206" y="205" width="68" height="14" rx="0" class="fillY nostroke"/>
<ellipse cx="240" cy="130" rx="35" ry="9" class="sN" style="fill:#ffe27a"/>
<line x1="205" y1="130" x2="205" y2="220" class="sN"/>
<line x1="275" y1="130" x2="275" y2="220" class="sN"/>
<path d="M205 220 A35 9 0 0 1 275 220" class="dash thin sN"/>
<text x="220" y="135" class="lbl small" text-anchor="middle">A</text>
<text x="221" y="225" class="lbl small" text-anchor="middle">A</text>
<line x1="330" y1="80" x2="480" y2="80" class="thin s1"/>
<line x1="277" y1="130" x2="420" y2="130" class="thin s1"/>
<line x1="277" y1="220" x2="480" y2="220" class="thin s1"/>
<line x1="400" y1="80" x2="400" y2="130" class="hl arrow2 s1"/>
<text x="408" y="110" class="lbl s1" text-anchor="start">h<tspan dy="4" font-size="10">1</tspan></text>
<line x1="460" y1="80" x2="460" y2="220" class="hl arrow2 s1"/>
<text x="468" y="155" class="lbl s1" text-anchor="start">h<tspan dy="4" font-size="10">2</tspan></text>
<line x1="355" y1="130" x2="355" y2="220" class="hl arrow2 s1"/>
<text x="363" y="180" class="lbl s1" text-anchor="start">h</text>
<line x1="240" y1="103" x2="240" y2="128" class="sR thick arrow s2"/>
<line x1="240" y1="292" x2="240" y2="223" class="sC thick arrow s3"/>
<line x1="182" y1="178" x2="203" y2="178" class="sG arrow s4"/>
<line x1="298" y1="178" x2="277" y2="178" class="sG arrow s4"/>
<line x1="240" y1="200" x2="240" y2="155" class="sD thick arrow s5"/>
<text x="248" y="182" class="lbl tD s5" text-anchor="start">F</text>
<text x="140" y="104" class="bn small tR s2" text-anchor="end">F<tspan dy="4" font-size="10">1</tspan><tspan dy="-4"> (নিচের দিকে, ছোট)</tspan></text>
<line x1="144" y1="108" x2="237" y2="112" class="lead s2"/>
<text x="140" y="262" class="bn small tC s3" text-anchor="end">F<tspan dy="4" font-size="10">2</tspan><tspan dy="-4"> (উপরের দিকে, বড়)</tspan></text>
<line x1="144" y1="258" x2="237" y2="258" class="lead s3"/>
<text x="140" y="170" class="bn small s4" text-anchor="end">পাশের বল সমান,</text>
<text x="140" y="186" class="bn small s4" text-anchor="end">কাটাকাটি যায়</text>
<line x1="144" y1="174" x2="184" y2="178" class="lead s4"/>
<text x="352" y="262" class="bn tD s5" text-anchor="start">লব্ধি (প্লবতা)</text>
<text x="352" y="282" class="num tD s5" text-anchor="start">F = F<tspan dy="4" font-size="10">2</tspan><tspan dy="-4"> − </tspan>F<tspan dy="4" font-size="10">1</tspan></text>
<line x1="348" y1="258" x2="243" y2="196" class="lead s5"/>
</svg>
:::

| চিহ্ন | কী বোঝায় |
|:---|:---|
| $h_1$, $h_2$ | উপরের ও নিচের তলের গভীরতা; $h_2-h_1=h$ |
| $F_1$ | উপরের তলে তরলের **নিচমুখী** বল |
| $F_2$ | নিচের তলে তরলের **ঊর্ধ্বমুখী** বল; $h_2>h_1$ বলে $F_2>F_1$ |
| পাশের বল | চারপাশ থেকে সমান ও বিপরীত, তাই কাটাকাটি যায় |
| $F$ | লব্ধি ঊর্ধ্বমুখী বল, অর্থাৎ প্লবতা |

::: steps প্রতিপাদনের ধাপ
1. **দুই তলে চাপ:** উপরের তলে $P_1=h_1\rho g$, নিচের তলে $P_2=h_2\rho g$।
2. **দুই তলে বল:** $F_1=AP_1=Ah_1\rho g$ (নিচের দিকে), $F_2=AP_2=Ah_2\rho g$ (উপরের দিকে)।
3. **পাশের বল বাদ:** এক পাশের বলকে বিপরীত পাশের সমান বল কেটে দেয়।
4. **লব্ধি নাও:** $h_2>h_1$, তাই $F_2>F_1$; লব্ধি বল উপরের দিকে, $F=F_2-F_1$।
5. **সিদ্ধান্ত:** $Ah$ সিলিন্ডারের আয়তন, তাই $Ah\rho g$ হলো সমান আয়তনের তরলের ওজন।
:::

$$\begin{aligned}
F &= F_2-F_1 \\
&= Ah_2\rho g-Ah_1\rho g \\
&= A(h_2-h_1)\rho g \\
&= Ah\rho g
\end{aligned}$$

::: formula প্লবতার সূত্র
$$F = Ah\rho g = V\rho g$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $F$ | প্লবতা (ঊর্ধ্বমুখী বল) | $\mathrm{N}$ |
| $V=Ah$ | বস্তুর ডোবা অংশের আয়তন = অপসারিত তরলের আয়তন | $\mathrm{m^3}$ |
| $\rho$ | **তরলের** ঘনত্ব | $\mathrm{kg\,m^{-3}}$ |
| $g$ | মাধ্যাকর্ষণজনিত ত্বরণ | $\mathrm{m\,s^{-2}}$ |

ডোবা অবস্থায় বস্তুর আপাত ওজন = প্রকৃত ওজন − প্লবতা।
:::

::: warn তিনটি সাধারণ ভুল
- প্লবতার সূত্রে $\rho$ **তরলের** ঘনত্ব, বস্তুর নয়।
- $V$ শুধু **ডোবা অংশের** আয়তন, ভাসমান বস্তুর পুরো আয়তন নয়।
- পুরো ডুবে যাওয়ার পর আরও গভীরে নিলে চাপ বাড়ে, কিন্তু প্লবতা বাড়ে না; কারণ $F$ নির্ভর করে $h_2-h_1$-এর উপর, আলাদাভাবে $h_1$ বা $h_2$-এর উপর নয়।
:::

::: compare তরলের চাপ বনাম প্লবতা
| বৈশিষ্ট্য | তরলের চাপ | প্লবতা |
|---|---|---|
| কী | একক ক্ষেত্রফলে বল | ডোবানো বস্তুর উপর লব্ধি বল |
| সূত্র | $P=h\rho g$ | $F=V\rho g$ |
| একক | $\mathrm{Pa}$ | $\mathrm{N}$ |
| দিক | সব দিকে কাজ করে; স্কেলার | খাড়া উপরের দিকে; ভেক্টর |
| গভীরতা বাড়লে | বাড়ে | পুরো ডোবা বস্তুতে একই থাকে |
| বস্তুর আয়তন | নির্ভর করে না | ডোবা আয়তনের সমানুপাতিক |
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ১৩৮): রাবার ব্যান্ডে আলু
একটি রাবার ব্যান্ডের এক মাথায় বড় আলু বা অন্য কোনো ফল বেঁধে ঝোলাও, তারপর সেটি পানিতে ডুবিয়ে দেখো।

::: sol
**যা লাগবে:** রাবার ব্যান্ড, বড় আলু বা ফল, পানিভরা পাত্র, স্কেল।

**যা করবে:**

1. আলুটি রাবার ব্যান্ডে বেঁধে বাতাসে ঝোলাও। ব্যান্ডের দৈর্ঘ্য মেপে লেখো।
2. ঝোলানো অবস্থাতেই আলুটি পানিতে পুরো ডোবাও, যেন পাত্রের তলা না ছোঁয়। আবার দৈর্ঘ্য মাপো।

**যা দেখবে:** পানিতে ডোবালে রাবার ব্যান্ড বেশ খানিকটা খাটো হয়ে যায়।

**কারণ ও সিদ্ধান্ত:** পানির প্লবতা আলুকে উপরের দিকে ঠেলে, তাই ব্যান্ডের উপর টান কমে। অর্থাৎ ডুবন্ত বস্তুর ওজন কম মনে হয়; আলুর ভর কিন্তু একই থাকে।
:::
:::

::: fig চিত্র: একই আলু, বাতাসে রাবার ব্যান্ড লম্বা, পানিতে খাটো
<svg viewBox="0 0 540 256" width="480" class="anim">
<rect x="60" y="20" width="420" height="10" rx="3" class="fillGray sG"/>
<line x1="150" y1="30" x2="150" y2="150" class="thick sR"/>
<path d="M122 172 C120 152 142 148 156 150 C176 151 182 168 175 182 C164 194 126 192 122 172 Z" class="sN" style="fill:#c89b62"/>
<circle cx="138" cy="166" r="1.6" class="nostroke" style="fill:#7a4f1d"/>
<circle cx="156" cy="178" r="1.6" class="nostroke" style="fill:#7a4f1d"/>
<circle cx="164" cy="162" r="1.6" class="nostroke" style="fill:#7a4f1d"/>
<line x1="112" y1="30" x2="112" y2="150" class="aux arrow2"/>
<text x="104" y="94" class="bn tA" text-anchor="end">লম্বা ব্যান্ড</text>
<rect x="330" y="86" width="120" height="134" rx="0" class="fillA nostroke s1"/>
<line x1="330" y1="86" x2="450" y2="86" class="sA s1"/>
<path d="M330 72 V220 H450 V72" class="thick sG s1"/>
<line x1="390" y1="30" x2="390" y2="95" class="thick sR s2"/>
<path d="M362 117 C360 97 382 93 396 95 C416 96 422 113 415 127 C404 139 366 137 362 117 Z" class="sN s2" style="fill:#c89b62"/>
<circle cx="378" cy="111" r="1.6" class="nostroke s2" style="fill:#7a4f1d"/>
<circle cx="396" cy="123" r="1.6" class="nostroke s2" style="fill:#7a4f1d"/>
<circle cx="404" cy="107" r="1.6" class="nostroke s2" style="fill:#7a4f1d"/>
<line x1="352" y1="30" x2="352" y2="95" class="aux arrow2 s2"/>
<text x="322" y="56" class="bn tA s2" text-anchor="end">খাটো ব্যান্ড</text>
<line x1="190" y1="150" x2="310" y2="150" class="dash thin"/>
<line x1="310" y1="95" x2="328" y2="95" class="dash thin s2"/>
<line x1="304" y1="95" x2="304" y2="150" class="hl arrow2 s3"/>
<text x="296" y="127" class="bn small tB s3" text-anchor="end">যতটা খাটো</text>
<line x1="390" y1="186" x2="390" y2="140" class="sC thick arrow s3"/>
<text x="470" y="176" class="bn tC s3" text-anchor="start">প্লবতা</text>
<line x1="466" y1="171" x2="394" y2="168" class="lead s3"/>
<text x="150" y="204" class="bn small" text-anchor="middle">আলু</text>
<text x="470" y="120" class="bn small s2" text-anchor="start">আলু</text>
<line x1="466" y1="116" x2="412" y2="116" class="lead s2"/>
<text x="150" y="244" class="bn" text-anchor="middle">বাতাসে</text>
<text x="390" y="244" class="bn s1" text-anchor="middle">পানিতে ডোবানো</text>
</svg>
:::

::: example বাড়তি উদাহরণ ৩: লোহার ঘনক
$10\,\mathrm{cm}$ বাহুর একটি লোহার ঘনক ($\rho=7800\,\mathrm{kg\,m^{-3}}$) পানিতে পুরো ডোবানো হলো। প্লবতা ও আপাত ওজন কত?

::: sol
**দেওয়া আছে:** বাহু $0.1\,\mathrm{m}$, তাই $V=(0.1)^3=10^{-3}\,\mathrm{m^3}$; $\rho_W=1000\,\mathrm{kg\,m^{-3}}$

**নির্ণেয়:** প্লবতা $F$ ও আপাত ওজন

**প্রকৃত ওজন:**
$$\begin{aligned}
W &= V\rho g \\
&= 10^{-3}\times7800\times9.8 \\
&= 76.44\,\mathrm{N}
\end{aligned}$$
**প্লবতা:**
$$\begin{aligned}
F &= V\rho_W g \\
&= 10^{-3}\times1000\times9.8 \\
&= 9.8\,\mathrm{N}
\end{aligned}$$
**আপাত ওজন** $=76.44-9.8=66.64\,\mathrm{N}$

**উত্তর:** প্লবতা $9.8\,\mathrm{N}$, আপাত ওজন $66.64\,\mathrm{N}$।
:::
:::

### বস্তুর ভেসে থাকা বা ডুবে যাওয়া

ডোবানো বস্তুর উপর দুটি বল: নিচের দিকে নিজের ওজন $W$, উপরের দিকে প্লবতা $F_B$। পুরো ডোবানো অবস্থায় কোনটি বড়, তা দিয়েই ঠিক হয় বস্তুটি ভাসবে, স্থির থাকবে, না ডুববে।

::: fig চিত্র: ভাসা, স্থির থাকা ও ডোবা। বাঁয়ের দাগকাটা বাক্সটি পুরো ডোবানো অবস্থা, পাশেরটি শেষ অবস্থা যেখানে $W=F_B$
<svg viewBox="0 0 560 322" width="520" class="anim">
<rect x="10" y="75" width="170" height="190" rx="0" class="fillA nostroke"/>
<line x1="10" y1="75" x2="180" y2="75" class="sA"/>
<path d="M10 50 V265 H180 V50" class="thick sG"/>
<rect x="195" y="75" width="170" height="190" rx="0" class="fillA nostroke"/>
<line x1="195" y1="75" x2="365" y2="75" class="sA"/>
<path d="M195 50 V265 H365 V50" class="thick sG"/>
<rect x="380" y="75" width="170" height="190" rx="0" class="fillA nostroke"/>
<line x1="380" y1="75" x2="550" y2="75" class="sA"/>
<path d="M380 50 V265 H550 V50" class="thick sG"/>
<rect x="35" y="160" width="40" height="40" rx="3" class="sN s1 dash"/>
<line x1="48" y1="180" x2="48" y2="120" class="sC thick arrow s1"/>
<line x1="62" y1="180" x2="62" y2="216" class="sR thick arrow s1"/>
<text x="38" y="130" class="num small tC s1" text-anchor="end">F<tspan dy="4" font-size="10">B</tspan></text>
<text x="72" y="214" class="num small tR s1" text-anchor="start">W</text>
<rect x="110" y="59" width="40" height="40" rx="3" class="fillN sN s2"/>
<line x1="123" y1="79" x2="123" y2="43" class="sC thick arrow s2"/>
<line x1="137" y1="79" x2="137" y2="115" class="sR thick arrow s2"/>
<text x="113" y="53" class="num small tC s2" text-anchor="end">F<tspan dy="4" font-size="10">B</tspan></text>
<text x="147" y="113" class="num small tR s2" text-anchor="start">W</text>
<text x="55" y="252" class="bn small s1" text-anchor="middle">ডোবালে</text>
<line x1="80" y1="150" x2="112" y2="112" class="sD arrow s2"/>
<rect x="260" y="150" width="40" height="40" rx="3" class="fillD sD s3"/>
<line x1="273" y1="170" x2="273" y2="110" class="sC thick arrow s3"/>
<line x1="287" y1="170" x2="287" y2="230" class="sR thick arrow s3"/>
<text x="263" y="120" class="num small tC s3" text-anchor="end">F<tspan dy="4" font-size="10">B</tspan></text>
<text x="297" y="228" class="num small tR s3" text-anchor="start">W</text>
<rect x="445" y="140" width="40" height="40" rx="3" class="fillGray sG s4"/>
<line x1="458" y1="160" x2="458" y2="100" class="sC thick arrow s4"/>
<line x1="472" y1="160" x2="472" y2="256" class="sR thick arrow s4"/>
<text x="448" y="110" class="num small tC s4" text-anchor="end">F<tspan dy="4" font-size="10">B</tspan></text>
<text x="482" y="254" class="num small tR s4" text-anchor="start">W</text>
<text x="95" y="290" class="bn b tC s2" text-anchor="middle">ভাসে</text>
<text x="95" y="310" class="bn small s2" text-anchor="middle">ডোবালে W &lt; F<tspan dy="4" font-size="10">B</tspan></text>
<text x="280" y="290" class="bn b tD s3" text-anchor="middle">স্থির থাকে</text>
<text x="280" y="310" class="bn small s3" text-anchor="middle">W = F<tspan dy="4" font-size="10">B</tspan></text>
<text x="465" y="290" class="bn b tR s4" text-anchor="middle">ডোবে</text>
<text x="465" y="310" class="bn small s4" text-anchor="middle">W &gt; F<tspan dy="4" font-size="10">B</tspan></text>
</svg>
:::

::: tree পুরো ডোবানো অবস্থায় $W$ ও $F_B$ তুলনা
- **বস্তুর পরিণতি**
  - **ভাসে** — $W<F_B$; বস্তুর ঘনত্ব তরলের চেয়ে কম
  - **যেখানে রাখো সেখানেই স্থির** — $W=F_B$; দুই ঘনত্ব সমান
  - **ডোবে** — $W>F_B$; বস্তুর ঘনত্ব তরলের চেয়ে বেশি
:::

::: cards তিন শর্তের ব্যাখ্যা
- **প্লবতা বেশি: ভাসে**
  বস্তু উপরে উঠে কিছুটা পানির বাইরে বেরিয়ে আসে। এতে অপসারিত পানি ও প্লবতা কমে। যখন অপসারিত পানির ওজন বস্তুর ওজনের ঠিক সমান, তখন সেটি ভেসে থাকে।
- **সমান: স্থির**
  বস্তু উপরেও ওঠে না, নিচেও নামে না। দৈনন্দিন জীবনে এমনটা চোখে পড়ে না; সাবমেরিনে এটি করা হয়।
- **ওজন বেশি: ডোবে**
  বস্তু তলায় চলে যায়। তবু প্লবতা থাকে, তাই ডুবন্ত অবস্থায় ওজন আসলটির চেয়ে কম মনে হয়।
:::

ঘনত্বের সাথে সম্পর্কটি এক লাইনে বোঝা যায়। বস্তুর আয়তন $V$, ঘনত্ব $\rho$ ও তরলের ঘনত্ব $\rho_W$ হলে $W=V\rho g$ এবং পুরো ডোবা অবস্থায় $F_B=V\rho_W g$। দুই পাশে $Vg$ একই, তাই ওজন ও প্লবতার তুলনা মানে $\rho$ ও $\rho_W$-এর তুলনা।

::: compare ভাসমান বনাম ডুবন্ত বস্তু
| বৈশিষ্ট্য | ভাসমান বস্তু | ডুবে যাওয়া বস্তু |
|---|---|---|
| ঘনত্ব | তরলের চেয়ে কম | তরলের চেয়ে বেশি |
| পুরো ডোবালে | $F_B>W$ | $F_B<W$ |
| শেষ অবস্থায় প্লবতা | ওজনের ঠিক সমান | ওজনের চেয়ে কম |
| অপসারিত তরলের আয়তন | ডোবা অংশের সমান | পুরো বস্তুর সমান |
| আপাত ওজন | শূন্য | প্রকৃত ওজনের চেয়ে কম, শূন্য নয় |
| উদাহরণ | কাঠ, কর্ক, বরফ | লোহা, সোনা, পাথর |
:::

::: fig চিত্র: ট্যাংকের পানি কমিয়ে-বাড়িয়ে সাবমেরিন নিজের ওজন $W$ বদলায় ($F_B$ = পুরো ডোবা অবস্থার প্লবতা)
<svg viewBox="0 0 560 258" width="500" class="anim">
<rect x="10" y="60" width="540" height="190" rx="0" class="fillA nostroke"/>
<line x1="10" y1="60" x2="550" y2="60" class="thick sA"/>
<ellipse cx="95" cy="66" rx="70" ry="24" class="fillGray sG"/>
<rect x="81" y="26" width="28" height="18" rx="4" class="fillGray sG"/>
<line x1="99" y1="26" x2="99" y2="14" class="sG thick"/>
<rect x="57" y="60" width="76" height="18" rx="3" class="fillW sA"/>
<path d="M165 66 l12 -12 v24 Z" class="fillGray sG"/>
<ellipse cx="278" cy="150" rx="70" ry="24" class="fillGray sG s1"/>
<rect x="264" y="110" width="28" height="18" rx="4" class="fillGray sG s1"/>
<line x1="282" y1="110" x2="282" y2="98" class="sG thick s1"/>
<rect x="240" y="144" width="76" height="18" rx="3" class="fillW sA s1"/>
<rect x="241" y="153" width="74" height="8" rx="0" class="fillBlue nostroke s1"/>
<path d="M348 150 l12 -12 v24 Z" class="fillGray sG s1"/>
<ellipse cx="458" cy="206" rx="70" ry="24" class="fillGray sG s2"/>
<rect x="444" y="166" width="28" height="18" rx="4" class="fillGray sG s2"/>
<line x1="462" y1="166" x2="462" y2="154" class="sG thick s2"/>
<rect x="420" y="200" width="76" height="18" rx="3" class="fillW sA s2"/>
<rect x="421" y="201" width="74" height="16" rx="0" class="fillBlue nostroke s2"/>
<path d="M528 206 l12 -12 v24 Z" class="fillGray sG s2"/>
<text x="95" y="116" class="bn" text-anchor="middle">ট্যাংক খালি</text>
<text x="95" y="134" class="bn small tC" text-anchor="middle">W &lt; F<tspan dy="4" font-size="10">B</tspan><tspan dy="-4">: ভেসে ওঠে</tspan></text>
<text x="278" y="196" class="bn s1" text-anchor="middle">ট্যাংকে কিছু পানি</text>
<text x="278" y="214" class="bn small tD s1" text-anchor="middle">W = F<tspan dy="4" font-size="10">B</tspan><tspan dy="-4">: স্থির গভীরতা</tspan></text>
<text x="458" y="128" class="bn s2" text-anchor="middle">ট্যাংকে বেশি পানি</text>
<text x="458" y="146" class="bn small tR s2" text-anchor="middle">W &gt; F<tspan dy="4" font-size="10">B</tspan><tspan dy="-4">: নিচে নামে</tspan></text>
</svg>
:::

**সাবমেরিন (submarine)** পানির নিচ দিয়ে চলার সময় নিজের ওজন অপসারিত পানির ওজনের সমান করে নেয়। এ জন্য এর ভেতরের ট্যাংকে পানি ঢুকিয়ে ওজন বাড়ানো হয়, আর পানি বের করে ওজন কমানো হয়। আয়তন একই থাকে বলে ডোবা অবস্থায় প্লবতা বদলায় না।

::: tip মনে রাখার ছন্দ
**ওজন ভারী, তলায় বাড়ি; প্লবতা ভারী, ভাসতে পারি; দুই সমান, মাঝেই স্থান।**
:::
