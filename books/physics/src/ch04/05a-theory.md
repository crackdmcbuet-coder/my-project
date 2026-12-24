## ৪.৫ শক্তির নিত্যতা এবং রূপান্তর

বাতির সুইচ টিপলে বিদ্যুৎ আলো হয়ে যায়, গ্যাসের চুলায় জ্বালানি তাপ হয়ে যায়। শক্তি কি তাহলে এক জায়গায় ফুরিয়ে আরেক জায়গায় নতুন করে জন্মায়? না, শক্তি শুধু *রূপ বদলায়*। এই অংশের দুটি প্রশ্ন: মোট শক্তির কী হয় (নিত্যতা), আর কোন শক্তি কীভাবে কোন রূপ নেয় (রূপান্তর)।

### ৪.৫.১ শক্তির নিত্যতা (Conservation of Energy)

::: concept টাকা ভাঙানোর মতো
একটি $100$ টাকার নোট ভাঙিয়ে দুটি $50$ টাকা নিলে নোটের চেহারা বদলায়, মোট টাকা বদলায় না। শক্তিও তেমনি: বিভব শক্তি "ভাঙিয়ে" গতিশক্তি, গতিশক্তি ভাঙিয়ে তাপ বা শব্দ হয়, কিন্তু সব রূপ যোগ করলে মোট পরিমাণ একই থাকে।
:::

::: formula শক্তির নিত্যতার সূত্র (Law of Conservation of Energy)
শক্তির সৃষ্টিও নেই, ধ্বংসও নেই; শক্তি কেবল এক রূপ থেকে অন্য রূপে বদলায়, মোট পরিমাণ একই থাকে।

শুধু বিভব ও গতিশক্তির মধ্যে রূপান্তর হলে:
$$T + V = E = \text{ধ্রুবক}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $T$ | গতিশক্তি, $\frac12 mv^2$ | $\mathrm{J}$ |
| $V$ | বিভব (স্থিতি) শক্তি, $mgh$ | $\mathrm{J}$ |
| $E$ | মোট শক্তি | $\mathrm{J}$ |
:::

#### পড়ন্ত পাথর: শক্তিটা কোথায় গেল?

একটি পাথর উপরে তুললে তার মধ্যে বিভব শক্তি জমা হয়। ছেড়ে দেওয়ার পর কী হয়, ধাপে দেখো।

::: steps পড়ন্ত পাথরের শক্তি
1. **উপরে স্থির:** পুরো শক্তিটাই বিভব শক্তি, গতিশক্তি শূন্য।
2. **পড়ছে:** উচ্চতা কমে বলে বিভব শক্তি কমে, বেগ বাড়ে বলে গতিশক্তি বাড়ে। একটির যতটুকু কমে, অন্যটির ঠিক ততটুকু বাড়ে।
3. **মাটি ছোঁয়ার ঠিক আগে:** পুরো শক্তিটাই গতিশক্তি।
4. **আঘাত করে থেমে যাওয়ার পর:** বিভবও নেই, গতিও নেই। শক্তি তখন শব্দ ও তাপে বদলে গেছে: আঘাতের শব্দ শোনা যায়, আর আঘাতের জায়গাটা গরম হয়।
:::

::: fig চিত্র: $0.5\,\mathrm{kg}$ পাথর $10\,\mathrm{m}$ উঁচু থেকে পড়ছে — লাল অংশ কমে, নীল অংশ বাড়ে, মোট একই থাকে
<svg viewBox="0 0 540 354" width="500" class="anim">
<line x1="70" y1="40" x2="70" y2="300" class="axis"/>
<rect x="50" y="300" width="480" height="14" rx="0" class="fillN nostroke"/>
<line x1="50" y1="300" x2="530" y2="300" class="sN"/>
<text x="190" y="22" class="bn b tR" text-anchor="middle">বিভব শক্তি V</text>
<text x="390" y="22" class="bn b tA" text-anchor="middle">গতিশক্তি T</text>
<line x1="65" y1="52" x2="75" y2="52" class="axis s1"/>
<text x="60" y="57" class="num s1" text-anchor="end">10 m</text>
<circle cx="105" cy="52" r="10" class="fillGray sG s1"/>
<rect x="140" y="41" width="300" height="22" rx="0" class="fillRed nostroke s1"/>
<text x="290" y="57" class="num tW s1" text-anchor="middle">49 J</text>
<text x="452" y="57" class="bn small s1" text-anchor="start">মোট 49 J</text>
<line x1="65" y1="111" x2="75" y2="111" class="axis s2"/>
<text x="60" y="116" class="num s2" text-anchor="end">7.5 m</text>
<circle cx="105" cy="111" r="10" class="fillGray sG s2"/>
<rect x="140" y="100" width="225" height="22" rx="0" class="fillRed nostroke s2"/>
<text x="252.5" y="116" class="num tW s2" text-anchor="middle">36.75 J</text>
<rect x="365" y="100" width="75" height="22" rx="0" class="fillBlue nostroke s2"/>
<text x="402.5" y="116" class="num tW s2" text-anchor="middle">12.25 J</text>
<text x="452" y="116" class="bn small s2" text-anchor="start">মোট 49 J</text>
<line x1="65" y1="170" x2="75" y2="170" class="axis s3"/>
<text x="60" y="175" class="num s3" text-anchor="end">5 m</text>
<circle cx="105" cy="170" r="10" class="fillGray sG s3"/>
<rect x="140" y="159" width="150" height="22" rx="0" class="fillRed nostroke s3"/>
<text x="215" y="175" class="num tW s3" text-anchor="middle">24.5 J</text>
<rect x="290" y="159" width="150" height="22" rx="0" class="fillBlue nostroke s3"/>
<text x="365" y="175" class="num tW s3" text-anchor="middle">24.5 J</text>
<text x="452" y="175" class="bn small s3" text-anchor="start">মোট 49 J</text>
<line x1="65" y1="229" x2="75" y2="229" class="axis s4"/>
<text x="60" y="234" class="num s4" text-anchor="end">2.5 m</text>
<circle cx="105" cy="229" r="10" class="fillGray sG s4"/>
<rect x="140" y="218" width="75" height="22" rx="0" class="fillRed nostroke s4"/>
<text x="177.5" y="234" class="num tW s4" text-anchor="middle">12.25 J</text>
<rect x="215" y="218" width="225" height="22" rx="0" class="fillBlue nostroke s4"/>
<text x="327.5" y="234" class="num tW s4" text-anchor="middle">36.75 J</text>
<text x="452" y="234" class="bn small s4" text-anchor="start">মোট 49 J</text>
<line x1="65" y1="288" x2="75" y2="288" class="axis s5"/>
<text x="60" y="293" class="num s5" text-anchor="end">0 m</text>
<circle cx="105" cy="288" r="10" class="fillGray sG s5"/>
<rect x="140" y="277" width="300" height="22" rx="0" class="fillBlue nostroke s5"/>
<text x="290" y="293" class="num tW s5" text-anchor="middle">49 J</text>
<text x="452" y="293" class="bn small s5" text-anchor="start">মোট 49 J</text>
<rect x="140" y="322" width="300" height="24" rx="0" class="fillGold nostroke s6"/>
<text x="290" y="339" class="bn s6" text-anchor="middle">শব্দ + তাপ (মোট 49 J)</text>
<text x="105" y="339" class="bn small s6" text-anchor="middle">থামার পর</text>
</svg>
:::

**যোগফল কেন একই থাকে (সহজ প্রমাণ):** $m$ ভরের পাথর $h$ উচ্চতায় স্থির ছিল। $x$ দূরত্ব পড়ার পর তার উচ্চতা $h-x$ এবং $v^2 = 2gx$ (আদিবেগ শূন্য)। তাহলে

$$\begin{aligned}
V &= mg(h-x) \\
T &= \tfrac12 mv^2 = \tfrac12 m\,(2gx) = mgx \\
T+V &= mgx + mgh - mgx = mgh
\end{aligned}$$

ফলাফলে $x$ নেই, অর্থাৎ পথের যেকোনো জায়গায় মোট শক্তি $mgh$ (বাতাসের বাধা না ধরলে)।

::: warn মাটিতে পড়ে শক্তি "শেষ" হয়ে যায় না
পাথর থামলে $T=0$ ও $V=0$ দেখে অনেকে লেখে "শক্তি ধ্বংস হয়ে গেছে"। এটি ভুল। শক্তি পাথর ছেড়ে শব্দ ও তাপ হয়ে চারপাশে ছড়িয়ে গেছে।
:::

::: example বাড়তি উদাহরণ ১
$0.5\,\mathrm{kg}$ ভরের একটি পাথর $10\,\mathrm{m}$ উঁচু থেকে ছেড়ে দেওয়া হলো। (ক) শুরুতে বিভব শক্তি কত? (খ) $5\,\mathrm{m}$ উচ্চতায় গতিশক্তি কত? (গ) মাটি ছোঁয়ার ঠিক আগে বেগ কত? (ঘ) থেমে যাওয়ার পর কত শক্তি শব্দ ও তাপে রূপান্তরিত হলো? ($g = 9.8\,\mathrm{m\,s^{-2}}$, বাতাসের বাধা নেই)

::: sol
**দেওয়া আছে:** $m = 0.5\,\mathrm{kg}$, $h = 10\,\mathrm{m}$, $g = 9.8\,\mathrm{m\,s^{-2}}$

**সূত্র:** $V = mgh$, $T = \frac12 mv^2$, $T+V=$ ধ্রুবক

**(ক)** $V = 0.5\times 9.8\times 10 = 49\,\mathrm{J}$। শুরুতে $T=0$, তাই মোট শক্তি $49\,\mathrm{J}$।

**(খ)** $5\,\mathrm{m}$ উচ্চতায় $V = 0.5\times 9.8\times 5 = 24.5\,\mathrm{J}$
$$T = 49 - 24.5 = 24.5\,\mathrm{J}$$

**(গ)** মাটি ছোঁয়ার ঠিক আগে $V=0$, তাই $T = 49\,\mathrm{J}$
$$\begin{aligned}
\tfrac12\times 0.5\times v^2 &= 49 \\
v^2 &= 196 \\
v &= 14\,\mathrm{m\,s^{-1}}
\end{aligned}$$

**(ঘ)** গতিশক্তির পুরো $49\,\mathrm{J}$ শব্দ ও তাপে রূপান্তরিত হয়।

**উত্তর:** (ক) $49\,\mathrm{J}$ (খ) $24.5\,\mathrm{J}$ (গ) $14\,\mathrm{m\,s^{-1}}$ (ঘ) $49\,\mathrm{J}$
:::
:::

#### দুলন্ত পেন্ডুলাম: বিভব ⇄ গতি

সুতায় ছোট একটি পাথর ঝুলিয়ে একপাশে টেনে ছেড়ে দাও। এটাই একটি পেন্ডুলাম (pendulum)। একপাশে টানলে পাথরটি একটু উপরেও উঠে যায়, তাই তাতে বিভব শক্তি জমা হয়। নিচের ছবিতে সেই উচ্চতা $h$।

::: fig চিত্র: দুলন্ত পেন্ডুলাম — দুই প্রান্তে বিভব সর্বোচ্চ, মাঝখানে গতি সর্বোচ্চ
<svg viewBox="0 0 500 256" width="420">
<rect x="190" y="28" width="120" height="12" rx="0" class="fillGray sG"/>
<path d="M159.9 184.2 A170 170 0 0 0 340.1 184.2" class="dash aux"/>
<line x1="250" y1="40" x2="340.1" y2="184.2" class="dash thin"/>
<line x1="250" y1="40" x2="250" y2="210" class="dash thin"/>
<circle cx="340.1" cy="184.2" r="12" class="fillGray sG"/>
<circle cx="250" cy="210" r="12" class="fillGray sG"/>
<line x1="120" y1="210" x2="400" y2="210" class="dash sG thin"/>
<line x1="135.9" y1="184.2" x2="135.9" y2="210" class="hl thick"/>
<line x1="130.9" y1="184.2" x2="140.9" y2="184.2" class="hl"/>
<line x1="130.9" y1="210" x2="140.9" y2="210" class="hl"/>
<text x="125.914" y="199.168" class="lbl" text-anchor="end">h</text>
<g transform="rotate(32 250 40)"><line x1="250" y1="40" x2="250" y2="210" class="thick"/><circle cx="250" cy="210" r="12" class="fillGold sN"/><animateTransform attributeName="transform" type="rotate" values="32 250 40;-32 250 40;32 250 40" keyTimes="0;0.5;1" calcMode="spline" keySplines="0.37 0 0.63 1;0.37 0 0.63 1" dur="3s" repeatCount="indefinite"/></g>
<text x="80" y="150" class="bn b" text-anchor="middle">প্রান্ত</text>
<text x="80" y="170" class="bn tR" text-anchor="middle">বিভব সর্বোচ্চ</text>
<text x="80" y="190" class="num" text-anchor="middle">v = 0</text>
<text x="425" y="150" class="bn b" text-anchor="middle">প্রান্ত</text>
<text x="425" y="170" class="bn tR" text-anchor="middle">বিভব সর্বোচ্চ</text>
<text x="425" y="190" class="num" text-anchor="middle">v = 0</text>
<text x="250" y="246" class="bn tA b" text-anchor="middle">মাঝখান: গতি সর্বোচ্চ, বিভব সর্বনিম্ন</text>
</svg>
:::

::: steps একবার দুলে ফিরে আসা
1. **একপাশে টানা (a):** পাথর উঁচুতে, স্থির। শুধু বিভব শক্তি।
2. **ছেড়ে দিলে (b):** বলগুলো অসাম্য অবস্থায় থাকে বলে পাথর মাঝখানের দিকে নামতে থাকে; বিভব কমে, গতিশক্তি বাড়ে।
3. **মাঝখান (c):** সবচেয়ে নিচু জায়গা, বেগ সবচেয়ে বেশি। তাই এখানে না থেমে পাথর অন্যপাশে চলে যায়।
4. **অন্যপাশে ওঠা (d):** বেগ কমে, উচ্চতা বাড়ে; গতিশক্তি আবার বিভব শক্তি হয়।
5. **অন্য প্রান্ত (e):** বেগ শূন্য, শুধু বিভব শক্তি।
6. **ফেরা (f), (g), (h):** একই ঘটনা উল্টো দিকে ঘটে, পাথর আবার (a) অবস্থায় ফেরে।
:::

::: fig চিত্র ৪.০৪ (নতুন করে আঁকা): এক পূর্ণ দোলনে আটটি অবস্থা, ঘড়ির কাঁটার ক্রমে
<svg viewBox="0 0 640 582" width="520" class="anim">
<g class="s1"><text x="320" y="26" class="num" text-anchor="middle">(a)</text><line x1="296" y1="34" x2="344" y2="34" class="thick"/><line x1="320" y1="34" x2="288.4" y2="98.71" class=""/><circle cx="288.4" cy="98.71" r="8" class="fillGray sG"/><text x="320" y="134" class="num" text-anchor="middle">v = 0</text><line x1="294" y1="178" x2="346" y2="178" class="thin"/><rect x="324" y="142" width="16" height="36" rx="0" class="fillRed nostroke"/><text x="308" y="194" class="num tA b" text-anchor="middle">T</text><text x="332" y="194" class="num tR b" text-anchor="middle">V</text></g>
<g class="s2"><text x="475" y="56" class="num" text-anchor="middle">(b)</text><line x1="451" y1="64" x2="499" y2="64" class="thick"/><line x1="475" y1="64" x2="452.3" y2="132.3" class=""/><circle cx="452.3" cy="132.3" r="8" class="fillGray sG"/><line x1="464" y1="159" x2="486" y2="159" class="arrow thick" style="stroke:#e09a00"/><text x="455" y="163" class="lbl" text-anchor="middle">v</text><line x1="449" y1="208" x2="501" y2="208" class="thin"/><rect x="455" y="190" width="16" height="18" rx="0" class="fillBlue nostroke"/><rect x="479" y="190" width="16" height="18" rx="0" class="fillRed nostroke"/><text x="463" y="224" class="num tA b" text-anchor="middle">T</text><text x="487" y="224" class="num tR b" text-anchor="middle">V</text></g>
<g class="s3"><text x="575" y="212" class="num" text-anchor="middle">(c)</text><line x1="551" y1="220" x2="599" y2="220" class="thick"/><line x1="575" y1="220" x2="575" y2="292" class=""/><circle cx="575" cy="292" r="8" class="fillGray sG"/><line x1="556" y1="315" x2="594" y2="315" class="arrow thick" style="stroke:#e09a00"/><text x="547" y="319" class="lbl" text-anchor="middle">v</text><line x1="549" y1="364" x2="601" y2="364" class="thin"/><rect x="555" y="328" width="16" height="36" rx="0" class="fillBlue nostroke"/><text x="563" y="380" class="num tA b" text-anchor="middle">T</text><text x="587" y="380" class="num tR b" text-anchor="middle">V</text></g>
<g class="s4"><text x="475" y="372" class="num" text-anchor="middle">(d)</text><line x1="451" y1="380" x2="499" y2="380" class="thick"/><line x1="475" y1="380" x2="497.7" y2="448.3" class=""/><circle cx="497.7" cy="448.3" r="8" class="fillGray sG"/><line x1="464" y1="475" x2="486" y2="475" class="arrow thick" style="stroke:#e09a00"/><text x="455" y="479" class="lbl" text-anchor="middle">v</text><line x1="449" y1="524" x2="501" y2="524" class="thin"/><rect x="455" y="506" width="16" height="18" rx="0" class="fillBlue nostroke"/><rect x="479" y="506" width="16" height="18" rx="0" class="fillRed nostroke"/><text x="463" y="540" class="num tA b" text-anchor="middle">T</text><text x="487" y="540" class="num tR b" text-anchor="middle">V</text></g>
<g class="s5"><text x="320" y="402" class="num" text-anchor="middle">(e)</text><line x1="296" y1="410" x2="344" y2="410" class="thick"/><line x1="320" y1="410" x2="351.6" y2="474.7" class=""/><circle cx="351.6" cy="474.7" r="8" class="fillGray sG"/><text x="320" y="510" class="num" text-anchor="middle">v = 0</text><line x1="294" y1="554" x2="346" y2="554" class="thin"/><rect x="324" y="518" width="16" height="36" rx="0" class="fillRed nostroke"/><text x="308" y="570" class="num tA b" text-anchor="middle">T</text><text x="332" y="570" class="num tR b" text-anchor="middle">V</text></g>
<g class="s6"><text x="165" y="372" class="num" text-anchor="middle">(f)</text><line x1="141" y1="380" x2="189" y2="380" class="thick"/><line x1="165" y1="380" x2="187.7" y2="448.3" class=""/><circle cx="187.7" cy="448.3" r="8" class="fillGray sG"/><line x1="176" y1="475" x2="154" y2="475" class="arrow thick" style="stroke:#e09a00"/><text x="185" y="479" class="lbl" text-anchor="middle">v</text><line x1="139" y1="524" x2="191" y2="524" class="thin"/><rect x="145" y="506" width="16" height="18" rx="0" class="fillBlue nostroke"/><rect x="169" y="506" width="16" height="18" rx="0" class="fillRed nostroke"/><text x="153" y="540" class="num tA b" text-anchor="middle">T</text><text x="177" y="540" class="num tR b" text-anchor="middle">V</text></g>
<g class="s7"><text x="65" y="212" class="num" text-anchor="middle">(g)</text><line x1="41" y1="220" x2="89" y2="220" class="thick"/><line x1="65" y1="220" x2="65" y2="292" class=""/><circle cx="65" cy="292" r="8" class="fillGray sG"/><line x1="84" y1="315" x2="46" y2="315" class="arrow thick" style="stroke:#e09a00"/><text x="93" y="319" class="lbl" text-anchor="middle">v</text><line x1="39" y1="364" x2="91" y2="364" class="thin"/><rect x="45" y="328" width="16" height="36" rx="0" class="fillBlue nostroke"/><text x="53" y="380" class="num tA b" text-anchor="middle">T</text><text x="77" y="380" class="num tR b" text-anchor="middle">V</text></g>
<g class="s8"><text x="165" y="56" class="num" text-anchor="middle">(h)</text><line x1="141" y1="64" x2="189" y2="64" class="thick"/><line x1="165" y1="64" x2="142.3" y2="132.3" class=""/><circle cx="142.3" cy="132.3" r="8" class="fillGray sG"/><line x1="176" y1="159" x2="154" y2="159" class="arrow thick" style="stroke:#e09a00"/><text x="185" y="163" class="lbl" text-anchor="middle">v</text><line x1="139" y1="208" x2="191" y2="208" class="thin"/><rect x="145" y="190" width="16" height="18" rx="0" class="fillBlue nostroke"/><rect x="169" y="190" width="16" height="18" rx="0" class="fillRed nostroke"/><text x="153" y="224" class="num tA b" text-anchor="middle">T</text><text x="177" y="224" class="num tR b" text-anchor="middle">V</text></g>
<rect x="225" y="235" width="190" height="122" rx="8" class="fillW sG"/>
<rect x="240" y="250" width="14" height="14" rx="0" class="fillBlue nostroke"/>
<text x="264" y="262" class="bn tA" text-anchor="start">T — গতিশক্তি</text>
<rect x="240" y="276" width="14" height="14" rx="0" class="fillRed nostroke"/>
<text x="264" y="288" class="bn tR" text-anchor="start">V — স্থিতিশক্তি</text>
<line x1="236" y1="309" x2="256" y2="309" class="arrow thick" style="stroke:#e09a00"/>
<text x="266" y="314" class="bn" text-anchor="start">v — বেগ</text>
<text x="320" y="343" class="bn small" text-anchor="middle">ক্রম: (a) → (h) → (a)</text>
</svg>
:::

| অবস্থা | কোথায় | বেগ $v$ | গতিশক্তি $T$ | বিভব শক্তি $V$ |
|:---|:---|:---|:---|:---|
| (a) | বাম প্রান্ত | $0$ | $0$ | সর্বোচ্চ |
| (b) | বাম প্রান্ত ও মাঝের মধ্যে | ডানদিকে | $T=V$ | $V=T$ |
| (c) | মাঝখান | ডানদিকে, সর্বোচ্চ | সর্বোচ্চ | $0$ |
| (d) | মাঝ ও ডান প্রান্তের মধ্যে | ডানদিকে | $T=V$ | $V=T$ |
| (e) | ডান প্রান্ত | $0$ | $0$ | সর্বোচ্চ |
| (f) | ডান প্রান্ত ও মাঝের মধ্যে | বামদিকে | $T=V$ | $V=T$ |
| (g) | মাঝখান | বামদিকে, সর্বোচ্চ | সর্বোচ্চ | $0$ |
| (h) | মাঝ ও বাম প্রান্তের মধ্যে | বামদিকে | $T=V$ | $V=T$ |

(মাঝখানের উচ্চতাকে শূন্য ধরে বিভব শক্তি মাপা হয়েছে।)

::: fig চিত্র: অবস্থান বদলালে $T$ ও $V$ বদলায়, কিন্তু যোগফলের রেখাটি সমান থাকে
<svg viewBox="0 0 490 260" width="430" class="anim">
<line x1="70" y1="220" x2="430" y2="220" class="axis arrow"/>
<line x1="240" y1="235" x2="240" y2="30" class="axis arrow"/>
<line x1="80" y1="60" x2="400" y2="60" class="sC thick draw s1" pathLength="1"/>
<text x="408" y="64" class="bn tC s1" text-anchor="start">মোট T + V</text>
<path d="M80 60 Q240 380 400 60" class="sR thick draw s2" pathLength="1"/>
<path d="M80 220 Q240 -100 400 220" class="sA thick draw s3" pathLength="1"/>
<text x="100" y="160" class="lbl tA s3" text-anchor="middle">T</text>
<text x="376" y="140" class="lbl tR s2" text-anchor="middle">V</text>
<circle cx="126.9" cy="140" r="4" class="dot s4"/>
<circle cx="353.1" cy="140" r="4" class="dot s4"/>
<line x1="126.9" y1="140" x2="126.9" y2="220" class="dash thin s4"/>
<line x1="353.1" y1="140" x2="353.1" y2="220" class="dash thin s4"/>
<text x="240" y="145" class="num s4" text-anchor="middle">T = V</text>
<line x1="214" y1="140" x2="133" y2="140" class="lead s4"/>
<line x1="266" y1="140" x2="347" y2="140" class="lead s4"/>
<text x="80" y="240" class="bn small" text-anchor="middle">বাম প্রান্ত</text>
<text x="240" y="250" class="bn small" text-anchor="middle">মাঝখান</text>
<text x="400" y="240" class="bn small" text-anchor="middle">ডান প্রান্ত</text>
<text x="248" y="28" class="bn" text-anchor="start">শক্তি</text>
</svg>
:::

::: tip মনে রাখার সংকেত
**"প্রান্তে বিভব, মাঝে গতি।"** প্রান্তে বেগ শূন্য, তাই শুধু $V$; মাঝখানে উচ্চতা শূন্য, তাই শুধু $T$।
:::

::: warn পেন্ডুলাম তবু থেমে যায় কেন?
শক্তি ক্ষয় না হলে পেন্ডুলাম অনন্তকাল দুলত। বাস্তবে ঘর্ষণ ও অন্যান্য কারণে প্রতি দোলনে একটু শক্তি তাপ হয়ে বেরিয়ে যায়, তাই দোলন ছোট হতে হতে থামে। এতে নিত্যতার সূত্র ভাঙে না: পেন্ডুলামের শক্তি + বেরিয়ে যাওয়া তাপ = শুরুর শক্তি।
:::

::: example বাড়তি উদাহরণ ২
$0.2\,\mathrm{kg}$ ভরের একটি পেন্ডুলামকে একপাশে টেনে মাঝের অবস্থানের চেয়ে $0.1\,\mathrm{m}$ উঁচুতে তুলে ছেড়ে দেওয়া হলো। (ক) মাঝখানে বেগ কত? (খ) কত উচ্চতায় $T=V$ হবে? ($g = 9.8\,\mathrm{m\,s^{-2}}$, ঘর্ষণ নেই)

::: sol
**দেওয়া আছে:** $m = 0.2\,\mathrm{kg}$, $h = 0.1\,\mathrm{m}$, $g = 9.8\,\mathrm{m\,s^{-2}}$

**(ক)** প্রান্তের বিভব শক্তি = মাঝখানের গতিশক্তি:
$$\begin{aligned}
\tfrac12 mv^2 &= mgh \\
v &= \sqrt{2gh} = \sqrt{2\times 9.8\times 0.1} \\
&= \sqrt{1.96} = 1.4\,\mathrm{m\,s^{-1}}
\end{aligned}$$

**(খ)** মোট শক্তি $mgh = 0.2\times 9.8\times 0.1 = 0.196\,\mathrm{J}$। $T=V$ হলে প্রতিটি মোটের অর্ধেক, $0.098\,\mathrm{J}$।
$$h' = \frac{0.098}{0.2\times 9.8} = 0.05\,\mathrm{m}$$

**উত্তর:** (ক) $1.4\,\mathrm{m\,s^{-1}}$ (খ) $0.05\,\mathrm{m}$, অর্থাৎ সর্বোচ্চ উচ্চতার অর্ধেকে। (ক)-এর হিসাবে ভর কাটা যায়, তাই ভর বদলালেও বেগ একই থাকবে।
:::
:::
