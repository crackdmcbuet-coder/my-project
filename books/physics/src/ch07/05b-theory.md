### শব্দের বেগের পার্থক্য (পাঠ্যবই ৭.৩.২)

::: concept হাতে হাতে বালতি পাঠানো
আগুন নেভাতে লোকেরা লাইন করে দাঁড়িয়ে বালতি হাতে হাতে এগিয়ে দেয়। লোকেরা চটপটে হলে বালতি দ্রুত পৌঁছায়, ভারী আর ধীর হলে দেরি হয়। শব্দও এক কণা থেকে পাশের কণায় কম্পন পৌঁছে দিয়ে এগোয়। তাই মাধ্যমের কণা কতটা চটপটে, কতটা ভারী আর কত জোরে আগের জায়গায় ফিরতে চায়, তার উপর শব্দের বেগ নির্ভর করে।
:::

::: cards বাতাসে শব্দের বেগ কিসে বদলায়
- **তাপমাত্রা**
  তাপমাত্রা বাড়লে বেগ বাড়ে: $v\propto\sqrt T$
- **চাপ**
  চাপের উপর বেগ নির্ভর করে না।
- **ঘনত্ব ও জলীয়বাষ্প**
  ঘনত্ব কমলে বেগ বাড়ে: $v\propto\dfrac{1}{\sqrt\rho}$। জলীয়বাষ্প ঘনত্ব কমায়, তাই বেগ বাড়ায়।
- **স্থিতিস্থাপকতা**
  মাধ্যমের স্থিতিস্থাপকতার উপর বেগ নির্ভর করে।
:::

::: formula তাপমাত্রার সাথে বাতাসে শব্দের বেগ
বাতাসে শব্দের বেগ **কেলভিন** তাপমাত্রার বর্গমূলের সমানুপাতিক।

$$v\propto\sqrt{T} \qquad\Rightarrow\qquad \frac{v_1}{v_2}=\sqrt{\frac{T_1}{T_2}}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $v_1,\ v_2$ | $T_1$ ও $T_2$ তাপমাত্রায় শব্দের বেগ | $\mathrm{m\,s^{-1}}$ |
| $T_1,\ T_2$ | পরম (কেলভিন) তাপমাত্রা | $\mathrm{K}$ |

সেলসিয়াসে দেওয়া থাকলে আগে $273$ যোগ করে কেলভিনে নাও।
:::

::: fig চিত্র: তাপমাত্রা বাড়লে শব্দের বেগ বাড়ে, তবে সমানুপাতে নয়, বর্গমূলের সমানুপাতে
<svg viewBox="0 0 560 300" width="480" class="anim">
<line x1="180" y1="40" x2="180" y2="250" class="grid"/>
<text x="180" y="268" class="num small" text-anchor="middle">100</text>
<line x1="290" y1="40" x2="290" y2="250" class="grid"/>
<text x="290" y="268" class="num small" text-anchor="middle">200</text>
<line x1="400" y1="40" x2="400" y2="250" class="grid"/>
<text x="400" y="268" class="num small" text-anchor="middle">300</text>
<line x1="510" y1="40" x2="510" y2="250" class="grid"/>
<text x="510" y="268" class="num small" text-anchor="middle">400</text>
<line x1="70" y1="200" x2="510" y2="200" class="grid"/>
<text x="62" y="204" class="num small" text-anchor="end">100</text>
<line x1="70" y1="150" x2="510" y2="150" class="grid"/>
<text x="62" y="154" class="num small" text-anchor="end">200</text>
<line x1="70" y1="100" x2="510" y2="100" class="grid"/>
<text x="62" y="104" class="num small" text-anchor="end">300</text>
<line x1="70" y1="50" x2="510" y2="50" class="grid"/>
<text x="62" y="54" class="num small" text-anchor="end">400</text>
<line x1="70" y1="250" x2="70" y2="28" class="axis arrow"/>
<line x1="70" y1="250" x2="530" y2="250" class="axis arrow"/>
<text x="62" y="264" class="num small" text-anchor="end">0</text>
<text x="300" y="290" class="bn" text-anchor="middle">কেলভিন তাপমাত্রা T (K)</text>
<text x="78" y="24" class="bn" text-anchor="start">বেগ v (m/s)</text>
<path d="M70.0 250.0 L74.4 229.9 L78.8 221.6 L83.2 215.2 L87.6 209.8 L92.0 205.1 L96.4 200.8 L100.8 196.8 L105.2 193.2 L109.6 189.7 L114.0 186.5 L118.4 183.4 L122.8 180.4 L127.2 177.6 L131.6 174.8 L136.0 172.2 L140.4 169.6 L144.8 167.2 L149.2 164.8 L153.6 162.4 L158.0 160.1 L162.4 157.9 L166.8 155.8 L171.2 153.6 L175.6 151.6 L180.0 149.5" class="dash aux s1"/>
<path d="M180.0 149.5 L185.5 147.1 L191.0 144.6 L196.5 142.3 L202.0 140.0 L207.5 137.7 L213.0 135.5 L218.5 133.3 L224.0 131.1 L229.5 129.0 L235.0 127.0 L240.5 124.9 L246.0 122.9 L251.5 121.0 L257.0 119.0 L262.5 117.1 L268.0 115.2 L273.5 113.4 L279.0 111.5 L284.5 109.7 L290.0 107.9 L295.5 106.2 L301.0 104.4 L306.5 102.7 L312.0 101.0 L317.5 99.3 L323.0 97.6 L328.5 96.0 L334.0 94.4 L339.5 92.8 L345.0 91.2 L350.5 89.6 L356.0 88.0 L361.5 86.5 L367.0 84.9 L372.5 83.4 L378.0 81.9 L383.5 80.4 L389.0 78.9 L394.5 77.5 L400.0 76.0 L405.5 74.6 L411.0 73.1 L416.5 71.7 L422.0 70.3 L427.5 68.9 L433.0 67.5 L438.5 66.1 L444.0 64.8 L449.5 63.4 L455.0 62.1 L460.5 60.7 L466.0 59.4 L471.5 58.1 L477.0 56.8 L482.5 55.5 L488.0 54.2 L493.5 52.9 L499.0 51.6 L504.5 50.3 L510.0 49.1" class="aux thick draw s1" pathLength="1"/>
<circle cx="381.3" cy="81" r="4" class="fillRed s2"/>
<circle cx="403.3" cy="75.1302" r="4" class="fillRed s3"/>
<text x="370" y="52" class="bn small b s2" text-anchor="end">10°C (283 K): 338 m/s</text>
<line x1="350" y1="57" x2="379.3" y2="76" class="lead s2"/>
<text x="425" y="130" class="bn small b s3" text-anchor="middle">30°C (303 K): 349.7 m/s</text>
<line x1="425" y1="116" x2="406.3" y2="80.15" class="lead s3"/>
</svg>
:::

::: warn সেলসিয়াস বসালে সর্বনাশ
$10^\circ\mathrm C$ থেকে $30^\circ\mathrm C$ হলে তাপমাত্রা "তিন গুণ" হয় না। কেলভিনে সেটি $283\,\mathrm K$ থেকে $303\,\mathrm K$, মাত্র একটু বেশি। তাই বেগও একটু বাড়ে, $\sqrt3$ গুণ নয়।
:::

::: formula ঘনত্বের সাথে বাতাসে শব্দের বেগ
বাতাসে শব্দের বেগ বাতাসের ঘনত্বের বর্গমূলের ব্যস্তানুপাতিক।

$$v\propto\frac{1}{\sqrt{\rho}}$$

এখানে $\rho$ বাতাসের ঘনত্ব, একক $\mathrm{kg\,m^{-3}}$। **বাতাসের চাপের উপর শব্দের বেগ নির্ভর করে না।**
:::

::: fig চিত্র: হালকা পানির অণু ঢুকলে বাতাসের ঘনত্ব কমে
<svg viewBox="0 0 560 216" width="520" class="anim">
<text x="140" y="24" class="bn b s1" text-anchor="middle">শুষ্ক বাতাস</text>
<rect x="20" y="34" width="240" height="120" rx="8" class="fillW s1"/>
<circle cx="42" cy="55" r="11" class="fillB sB s1"/>
<circle cx="78" cy="57" r="11" class="fillB sB s1"/>
<circle cx="122" cy="53" r="11" class="fillB sB s1"/>
<circle cx="154" cy="52" r="11" class="fillB sB s1"/>
<circle cx="191" cy="57" r="11" class="fillB sB s1"/>
<circle cx="237" cy="55" r="11" class="fillB sB s1"/>
<circle cx="39" cy="92" r="11" class="fillB sB s1"/>
<circle cx="85" cy="97" r="11" class="fillB sB s1"/>
<circle cx="120" cy="93" r="11" class="fillB sB s1"/>
<circle cx="155" cy="90" r="11" class="fillB sB s1"/>
<circle cx="195" cy="92" r="11" class="fillB sB s1"/>
<circle cx="229" cy="99" r="11" class="fillB sB s1"/>
<circle cx="43" cy="131" r="11" class="fillB sB s1"/>
<circle cx="80" cy="129" r="11" class="fillB sB s1"/>
<circle cx="119" cy="131" r="11" class="fillB sB s1"/>
<circle cx="163" cy="132" r="11" class="fillB sB s1"/>
<circle cx="192" cy="136" r="11" class="fillB sB s1"/>
<circle cx="234" cy="137" r="11" class="fillB sB s1"/>
<text x="420" y="24" class="bn b s2" text-anchor="middle">জলীয়বাষ্পযুক্ত বাতাস</text>
<rect x="300" y="34" width="240" height="120" rx="8" class="fillW s2"/>
<circle cx="325" cy="59" r="11" class="fillB sB s2"/>
<circle cx="360" cy="53" r="6" class="fillBlue nostroke s2"/>
<circle cx="398" cy="58" r="11" class="fillB sB s2"/>
<circle cx="437" cy="52" r="11" class="fillB sB s2"/>
<circle cx="479" cy="55" r="6" class="fillBlue nostroke s2"/>
<circle cx="509" cy="55" r="11" class="fillB sB s2"/>
<circle cx="328" cy="93" r="11" class="fillB sB s2"/>
<circle cx="365" cy="92" r="11" class="fillB sB s2"/>
<circle cx="401" cy="95" r="6" class="fillBlue nostroke s2"/>
<circle cx="442" cy="93" r="11" class="fillB sB s2"/>
<circle cx="477" cy="96" r="11" class="fillB sB s2"/>
<circle cx="511" cy="92" r="11" class="fillB sB s2"/>
<circle cx="323" cy="131" r="6" class="fillBlue nostroke s2"/>
<circle cx="357" cy="128" r="11" class="fillB sB s2"/>
<circle cx="395" cy="134" r="11" class="fillB sB s2"/>
<circle cx="443" cy="131" r="11" class="fillB sB s2"/>
<circle cx="479" cy="135" r="6" class="fillBlue nostroke s2"/>
<circle cx="519" cy="134" r="11" class="fillB sB s2"/>
<text x="140" y="176" class="bn b tB s1" text-anchor="middle">ঘনত্ব বেশি, বেগ কম</text>
<text x="420" y="176" class="bn b tA s2" text-anchor="middle">ঘনত্ব কম, বেগ বেশি</text>
<circle cx="60" cy="200" r="9" class="fillB sB"/>
<text x="76" y="205" class="bn small" text-anchor="start">নাইট্রোজেন ও অক্সিজেনের অণু (ভারী)</text>
<circle cx="350" cy="200" r="6" class="fillBlue nostroke"/>
<text x="364" y="205" class="bn small" text-anchor="start">পানির অণু (হালকা)</text>
</svg>
:::

এ কারণে তাপমাত্রা একই থাকলে বর্ষার ভেজা বাতাসে শব্দ শুষ্ক বাতাসের চেয়ে একটু দ্রুত চলে।

### নানা মাধ্যমে শব্দের বেগ

শব্দ যান্ত্রিক তরঙ্গ, তাই মাধ্যমের স্থিতিস্থাপকতার উপর তার বেগ নির্ভর করে। তরল ও কঠিনের গঠন বাতাসের মতো নয়, শব্দের বেগও সেখানে আলাদা। সাধারণভাবে **বাতাসের চেয়ে তরলে বেশি, আর কঠিনে তার চেয়েও বেশি**।

| মাধ্যম | অবস্থা | শব্দের বেগ $(\mathrm{m/s})$ | বাতাসের কত গুণ (প্রায়) |
|---|---|---|---|
| বাতাস | গ্যাস | $330$ | $1$ |
| হাইড্রোজেন | গ্যাস | $1{,}284$ | $3.9$ |
| পারদ | তরল | $1{,}450$ | $4.4$ |
| পানি | তরল | $1{,}493$ | $4.5$ |
| লোহা | কঠিন | $5{,}130$ | $15.5$ |
| হীরা | কঠিন | $12{,}000$ | $36.4$ |

::: fig চিত্র: টেবিল ৭.০১-এর দণ্ডচিত্র: ছয় মাধ্যমে শব্দের বেগ
<svg viewBox="0 0 560 292" width="520" class="anim">
<line x1="115" y1="20" x2="115" y2="242" class="grid"/>
<text x="115" y="260" class="num small" text-anchor="middle">0</text>
<line x1="175" y1="20" x2="175" y2="242" class="grid"/>
<text x="175" y="260" class="num small" text-anchor="middle">2,000</text>
<line x1="235" y1="20" x2="235" y2="242" class="grid"/>
<text x="235" y="260" class="num small" text-anchor="middle">4,000</text>
<line x1="295" y1="20" x2="295" y2="242" class="grid"/>
<text x="295" y="260" class="num small" text-anchor="middle">6,000</text>
<line x1="355" y1="20" x2="355" y2="242" class="grid"/>
<text x="355" y="260" class="num small" text-anchor="middle">8,000</text>
<line x1="415" y1="20" x2="415" y2="242" class="grid"/>
<text x="415" y="260" class="num small" text-anchor="middle">10,000</text>
<line x1="475" y1="20" x2="475" y2="242" class="grid"/>
<text x="475" y="260" class="num small" text-anchor="middle">12,000</text>
<text x="106" y="44" class="bn b" text-anchor="end">বাতাস</text>
<rect x="115" y="26" width="9.9" height="26" rx="2" class="fillA sA s1"/>
<text x="130.9" y="44" class="num b s1" text-anchor="start">330</text>
<text x="106" y="80" class="bn b" text-anchor="end">হাইড্রোজেন</text>
<rect x="115" y="62" width="38.52" height="26" rx="2" class="fillA sA s2"/>
<text x="159.52" y="80" class="num b s2" text-anchor="start">1,284</text>
<text x="106" y="116" class="bn b" text-anchor="end">পারদ</text>
<rect x="115" y="98" width="43.5" height="26" rx="2" class="fillC sC s3"/>
<text x="164.5" y="116" class="num b s3" text-anchor="start">1,450</text>
<text x="106" y="152" class="bn b" text-anchor="end">পানি</text>
<rect x="115" y="134" width="44.79" height="26" rx="2" class="fillC sC s4"/>
<text x="165.79" y="152" class="num b s4" text-anchor="start">1,493</text>
<text x="106" y="188" class="bn b" text-anchor="end">লোহা</text>
<rect x="115" y="170" width="153.9" height="26" rx="2" class="fillB sB s5"/>
<text x="274.9" y="188" class="num b s5" text-anchor="start">5,130</text>
<text x="106" y="224" class="bn b" text-anchor="end">হীরা</text>
<rect x="115" y="206" width="360" height="26" rx="2" class="fillB sB s6"/>
<text x="467" y="224" class="num b s6" text-anchor="end">12,000</text>
<line x1="115" y1="20" x2="115" y2="242" class="axis"/>
<line x1="115" y1="242" x2="500" y2="242" class="axis arrow"/>
<text x="300" y="282" class="bn" text-anchor="middle">শব্দের বেগ (m/s)</text>
<rect x="330" y="60" width="14" height="14" rx="0" class="fillA sA"/>
<text x="350" y="72" class="bn small" text-anchor="start">গ্যাস</text>
<rect x="330" y="82" width="14" height="14" rx="0" class="fillC sC"/>
<text x="350" y="94" class="bn small" text-anchor="start">তরল</text>
<rect x="330" y="104" width="14" height="14" rx="0" class="fillB sB"/>
<text x="350" y="116" class="bn small" text-anchor="start">কঠিন</text>
</svg>
:::

::: tip টেবিল ৭.০১ মনে রাখার ছড়া
**"বাতাসে হাঁটি, পারদে পা, পানি পেরিয়ে লোহার হীরা"** — **বা**তাস, **হা**ইড্রোজেন, **পারদ**, **পানি**, **লোহা**, **হীরা**: এই ক্রমে বেগ বাড়তেই থাকে।
:::

::: warn "ঘনত্ব বাড়লে বেগ কমে, তাহলে লোহায় এত বেশি কেন?"
$v\propto\dfrac1{\sqrt\rho}$ সম্পর্কটি বাতাসের জন্য বলা হয়েছে। বাতাস আর লোহার তুলনায় শুধু ঘনত্ব দেখলে চলবে না। লোহার ঘনত্ব বেশি, কিন্তু তার স্থিতিস্থাপকতা বাতাসের তুলনায় আরও বহু গুণ বেশি। তাই লোহায় শব্দ অনেক দ্রুত চলে।
:::

::: compare বাতাস, তরল ও কঠিনে শব্দ
| বিষয় | বাতাস | তরল (পানি) | কঠিন (লোহা) |
|---|---|---|---|
| শব্দের বেগ | সবচেয়ে কম, $330\,\mathrm{m/s}$ | মাঝারি, $1493\,\mathrm{m/s}$ | সবচেয়ে বেশি, $5130\,\mathrm{m/s}$ |
| $0.1\,\mathrm s$-এ যায় | $33\,\mathrm m$ | $149.3\,\mathrm m$ | $513\,\mathrm m$ |
| $1\,\mathrm{kHz}$ শব্দের $\lambda$ | $0.33\,\mathrm m$ | $1.49\,\mathrm m$ | $5.13\,\mathrm m$ |
| কণাগুলো | দূরে দূরে | কাছাকাছি | খুব কাছাকাছি, শক্ত বাঁধনে |
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ২০২)
একটি টেবিলের এক মাথায় কান লাগিয়ে রাখো, আর অন্য মাথায় কাউকে হালকা টোকা দিতে বলো।

::: sol
**কী দেখবে:** কান টেবিলে লাগানো থাকলে টোকা খুব স্পষ্ট শোনা যায়। কান তুলে নিলে একই টোকা অনেক ক্ষীণ লাগে।

::: fig চিত্র: টেবিলে টোকা: একই শব্দ দুই পথে কানে আসে
<svg viewBox="0 0 560 268" width="480" class="anim">
<rect x="90" y="150" width="380" height="18" rx="0" class="fillN sN"/>
<rect x="110" y="168" width="14" height="90" rx="0" class="fillN sN"/>
<rect x="436" y="168" width="14" height="90" rx="0" class="fillN sN"/>
<line x1="20" y1="258" x2="540" y2="258" class="thick"/>
<ellipse cx="120" cy="128" rx="26" ry="22" class="fillN sN"/>
<path d="M98 118 q22 -30 46 0" class="thick"/>
<ellipse cx="120" cy="146" rx="6" ry="4" class="fillR sR"/>
<circle cx="141" cy="128" r="1.8" class="dot"/>
<path d="M452 146 l-6 -26 l10 -3 l10 26 Z M456 117 l30 -28 l16 14 l-34 36 Z" class="fillN sN s1"/>
<line x1="425" y1="159" x2="150" y2="159" class="arrow hl thick s2"/>
<line x1="425" y1="112" x2="165" y2="112" class="arrow aux dash s3"/>
<text x="290" y="102" class="bn b tA s3" text-anchor="middle">বাতাস দিয়ে: ক্ষীণ শব্দ, বেগ কম</text>
<text x="280" y="200" class="bn b tB s2" text-anchor="middle">টেবিলের কাঠ দিয়ে:</text>
<text x="280" y="220" class="bn b tB s2" text-anchor="middle">স্পষ্ট শব্দ, বেগ বেশি</text>
<text x="100" y="60" class="bn b" text-anchor="middle">কান টেবিলে লাগানো</text>
<line x1="100" y1="66" x2="118" y2="141" class="lead"/>
<text x="470" y="60" class="bn b s1" text-anchor="middle">হালকা টোকা</text>
<line x1="470" y1="66" x2="484" y2="90" class="lead s1"/>
<path d="M438.7 145.9 A12 12 0 0 1 445.9 138.7" class="hl s1"/>
<path d="M431.2 143.2 A20 20 0 0 1 443.2 131.2" class="hl s1"/>
</svg>
:::

**কারণ:** কান লাগানো থাকলে শব্দ আসে কাঠের ভেতর দিয়ে, কান তুললে আসে বাতাসের ভেতর দিয়ে।

**সিদ্ধান্ত:** শব্দ সঞ্চালনের মাধ্যম হিসেবে কঠিন পদার্থ বাতাসের চেয়ে অনেক ভালো।
:::
:::

::: example উদাহরণ ৭ (পাঠ্যবই পৃষ্ঠা ২০২-২০৩)
এক জায়গায় শীতকালে তাপমাত্রা $10^\circ\mathrm C$ এবং শব্দের বেগ $338\,\mathrm{m/s}$। গ্রীষ্মকালে তাপমাত্রা $30^\circ\mathrm C$ হলে সেখানে শব্দের বেগ কত?

::: sol
**দেওয়া আছে:**

- শীতে: $T_2=273+10=283\,\mathrm K$, $v_2=338\,\mathrm{m\,s^{-1}}$
- গ্রীষ্মে: $T_1=273+30=303\,\mathrm K$

**নির্ণেয়:** গ্রীষ্মে শব্দের বেগ $v_1$

**সূত্র:** $v\propto\sqrt T$, তাই $\dfrac{v_1}{v_2}=\sqrt{\dfrac{T_1}{T_2}}$

$$\begin{aligned}
v_1 &= v_2\sqrt{\frac{T_1}{T_2}} \\
&= 338\times\sqrt{\frac{303}{283}} \\
&= 338\times1.0347 \\
&\approx 349.7\,\mathrm{m\,s^{-1}}
\end{aligned}$$

**উত্তর:** গ্রীষ্মে শব্দের বেগ প্রায় $349.7\,\mathrm{m/s}$। (পাঠ্যবইয়ে $349.6\,\mathrm{m/s}$ দেওয়া আছে; একই সূত্রে হিসাব করলে $349.74\,\mathrm{m/s}$ আসে, পার্থক্যটি খুবই সামান্য।)
:::
:::

::: example বাড়তি উদাহরণ ৩
$0^\circ\mathrm C$ তাপমাত্রায় বাতাসে শব্দের বেগ $332\,\mathrm{m/s}$। কত তাপমাত্রায় বেগ এর দ্বিগুণ হবে?

::: sol
**দেওয়া আছে:** $T_1=273\,\mathrm K$, $v_1=332\,\mathrm{m\,s^{-1}}$, $v_2=2v_1$

**নির্ণেয়:** $T_2$

**সূত্র:** $\dfrac{v_2}{v_1}=\sqrt{\dfrac{T_2}{T_1}}$

$$\begin{aligned}
2 &= \sqrt{\frac{T_2}{273}} \\
4 &= \frac{T_2}{273} \\
T_2 &= 4\times273 = 1092\,\mathrm K \\
&= (1092-273)^\circ\mathrm C = 819^\circ\mathrm C
\end{aligned}$$

**উত্তর:** $1092\,\mathrm K$ বা $819^\circ\mathrm C$। বেগ দ্বিগুণ করতে কেলভিন তাপমাত্রা **চার গুণ** করতে হয়।
:::
:::

::: example বাড়তি উদাহরণ ৪
$1026\,\mathrm m$ লম্বা একটি লোহার পাইপের এক মাথায় টোকা দেওয়া হলো। অন্য মাথায় কান রাখলে লোহা ও বাতাসের ভেতর দিয়ে আসা শব্দ দুটি কত সময়ের ব্যবধানে শোনা যাবে? (লোহায় বেগ $5130\,\mathrm{m/s}$, বাতাসে $330\,\mathrm{m/s}$)

::: sol
**সূত্র:** $t=\dfrac{s}{v}$

$$\begin{aligned}
\text{লোহা দিয়ে: } t_1 &= \frac{1026}{5130} = 0.20\,\mathrm s \\
\text{বাতাস দিয়ে: } t_2 &= \frac{1026}{330} \approx 3.11\,\mathrm s \\
t_2-t_1 &\approx 3.11-0.20 = 2.91\,\mathrm s
\end{aligned}$$

**উত্তর:** ব্যবধান প্রায় $2.91\,\mathrm s$। এটি $0.1\,\mathrm s$-এর বেশি, তাই একটি টোকা দুবার শোনা যাবে।
:::
:::

::: tip তাপমাত্রা বদলালে ন্যূনতম দূরত্বও বদলায়
$d=\dfrac{v\times0.1}{2}$, তাই বেগ বাড়লে প্রতিধ্বনি শোনার ন্যূনতম দূরত্বও বাড়ে। $v=330\,\mathrm{m/s}$ হলে $16.5\,\mathrm m$, কিন্তু $30^\circ\mathrm C$-এর $349.7\,\mathrm{m/s}$ বেগে তা প্রায় $17.5\,\mathrm m$। গরমের দিনে প্রতিধ্বনি শুনতে একটু বেশি দূরে দাঁড়াতে হয়।
:::
