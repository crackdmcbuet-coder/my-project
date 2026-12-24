### গাণিতিক উদাহরণ: ভাসা, ডোবা ও ঘনত্ব

::: formula ভাসমান বস্তুর কত অংশ ডোবে
ভাসার শর্ত: বস্তুর ভর = অপসারিত তরলের ভর, অর্থাৎ $V\rho=V_1\rho_W$।
$$\frac{V_1}{V}=\frac{\rho}{\rho_W}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $V$ | বস্তুর মোট আয়তন | $\mathrm{m^3}$ |
| $V_1$ | ডোবা অংশের আয়তন | $\mathrm{m^3}$ |
| $\rho$ | বস্তুর ঘনত্ব | $\mathrm{kg\,m^{-3}}$ |
| $\rho_W$ | তরলের ঘনত্ব (সমুদ্রের পানির জন্য $\rho_S$) | $\mathrm{kg\,m^{-3}}$ |
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৩৯): কাঠের কত শতাংশ ডোবে
এক টুকরো কাঠ পানিতে ভাসালে তার কত শতাংশ ডুবে থাকবে? কাঠের ঘনত্ব $\rho=0.5\times10^3\,\mathrm{kg/m^3}$, পানির ঘনত্ব $\rho_W=10^3\,\mathrm{kg/m^3}$।

::: sol
**দেওয়া আছে:** $\rho=0.5\times10^3\,\mathrm{kg/m^3}$, $\rho_W=10^3\,\mathrm{kg/m^3}$

**নির্ণেয়:** $\dfrac{V_1}{V}\times100\%$

**সূত্র:** কাঠের ভর $V\rho$ আর অপসারিত পানির ভর $V_1\rho_W$ সমান, তাই $V\rho=V_1\rho_W$।

$$\begin{aligned}
\frac{V_1}{V} &= \frac{\rho}{\rho_W} \\
&= \frac{0.5\times10^3}{10^3}\times100\% \\
&= 50\%
\end{aligned}$$

**উত্তর:** কাঠের $50\%$ ডুবে থাকবে।
:::
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৩৯): নদী থেকে সমুদ্রে
$10\,\mathrm{kg}$ ভরের একটি কাঠ নদীর পানিতে ভেসে সমুদ্রে গেল। নদীতে সেটি অর্ধেক ডুবেছিল। সমুদ্রে কতটুকু ডুববে? সমুদ্রের পানির ঘনত্ব $\rho_S=1.03\times10^3\,\mathrm{kg/m^3}$।

::: sol
**দেওয়া আছে:** নদীতে $V_1=\dfrac12V$, $\rho_W=10^3\,\mathrm{kg/m^3}$, $\rho_S=1.03\times10^3\,\mathrm{kg/m^3}$

**নির্ণেয়:** সমুদ্রে ডোবা অংশ $\dfrac{V_1}{V}\times100\%$

**ধাপ ১, কাঠের ঘনত্ব (নদী থেকে):**
$$\begin{aligned}
V\rho &= \tfrac12V\rho_W \\
\rho &= \tfrac12\rho_W \\
&= 0.5\times10^3\,\mathrm{kg/m^3}
\end{aligned}$$
**ধাপ ২, সমুদ্রে ডোবা অংশ:** $V\rho=V_1\rho_S$
$$\begin{aligned}
\frac{V_1}{V} &= \frac{\rho}{\rho_S} \\
&= \frac{0.5\times10^3}{1.03\times10^3}\times100\% \\
&\approx 48.5\%
\end{aligned}$$

**উত্তর:** সমুদ্রে কাঠের $48.5\%$ ডুববে। লোনা পানির ঘনত্ব বেশি, তাই কম পানি সরিয়েই কাঠের ওজন সামলানো যায়। ($10\,\mathrm{kg}$ ভরটি হিসাবে লাগেনি, কারণ $V$ কাটা যায়।)
:::
:::

::: fig চিত্র: একই কাঠ নদীতে $50\%$ ও সমুদ্রে $48.5\%$ ডোবে ($V$ মোট আয়তন, $V_1$ ডোবা অংশ)
<svg viewBox="0 0 560 302" width="510" class="anim">
<rect x="20" y="120" width="240" height="130" rx="0" class="fillA nostroke"/>
<line x1="20" y1="120" x2="260" y2="120" class="sA"/>
<path d="M20 75 V250 H260 V75" class="thick sG"/>
<rect x="70" y="70" width="110" height="100" rx="2" class="fillN sN"/>
<rect x="70" y="120" width="110" height="50" rx="0" class="sN" style="fill:#b98a52"/>
<text x="125" y="150" class="num b" text-anchor="middle">V<tspan dy="4" font-size="10">1</tspan><tspan dy="-4"> (50%)</tspan></text>
<text x="125" y="98.0" class="bn small" text-anchor="middle">পানির উপরে</text>
<line x1="198" y1="70" x2="198" y2="170" class="hl arrow2"/>
<line x1="180" y1="70" x2="204" y2="70" class="thin"/>
<line x1="180" y1="170" x2="204" y2="170" class="thin"/>
<text x="208" y="142.0" class="lbl tB" text-anchor="start">V</text>
<text x="140" y="272" class="bn b" text-anchor="middle">নদীর পানি</text>
<rect x="300" y="120" width="240" height="130" rx="0" class="nostroke" style="fill:#a5cdf0"/>
<line x1="300" y1="120" x2="540" y2="120" class="sA"/>
<path d="M300 75 V250 H540 V75" class="thick sG"/>
<rect x="350" y="68.5" width="110" height="100" rx="2" class="fillN sN s2"/>
<rect x="350" y="120" width="110" height="48.5" rx="0" class="sN s2" style="fill:#b98a52"/>
<text x="405" y="150" class="num b s2" text-anchor="middle">V<tspan dy="4" font-size="10">1</tspan><tspan dy="-4"> (48.5%)</tspan></text>
<text x="405" y="96.5" class="bn small s2" text-anchor="middle">পানির উপরে</text>
<line x1="478" y1="68.5" x2="478" y2="168.5" class="hl arrow2 s2"/>
<line x1="460" y1="68.5" x2="484" y2="68.5" class="thin s2"/>
<line x1="460" y1="168.5" x2="484" y2="168.5" class="thin s2"/>
<text x="488" y="140.5" class="lbl tB s2" text-anchor="start">V</text>
<text x="420" y="272" class="bn b" text-anchor="middle">সমুদ্রের পানি</text>
<text x="140" y="292" class="num small" text-anchor="middle">10³ kg/m³</text>
<text x="420" y="292" class="num small" text-anchor="middle">1.03 × 10³ kg/m³</text>
</svg>
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৪০): আর্কিমিডিসের মুকুট
সোনার মুকুটের ভর বাতাসে $10\,\mathrm{kg}$; পানিতে ডুবিয়ে মাপলে আপাতভর $9.4\,\mathrm{kg}$। মুকুটের ঘনত্ব কত?

::: sol
**দেওয়া আছে:** $V\rho=10\,\mathrm{kg}$, $V\rho-V\rho_W=9.4\,\mathrm{kg}$, $\rho_W=10^3\,\mathrm{kg/m^3}$

**নির্ণেয়:** মুকুটের ঘনত্ব $\rho$

**অপসারিত পানির ভর:**
$$\begin{aligned}
V\rho_W &= 10\,\mathrm{kg}-9.4\,\mathrm{kg} \\
&= 0.6\,\mathrm{kg}
\end{aligned}$$
**মুকুটের আয়তন:**
$$\begin{aligned}
V &= \frac{0.6\,\mathrm{kg}}{10^3\,\mathrm{kg/m^3}} \\
&= 0.6\times10^{-3}\,\mathrm{m^3}
\end{aligned}$$
**মুকুটের ঘনত্ব:**
$$\begin{aligned}
\rho &= \frac{10\,\mathrm{kg}}{0.6\times10^{-3}\,\mathrm{m^3}} \\
&\approx 16{,}666\,\mathrm{kg/m^3}
\end{aligned}$$

**উত্তর:** $16{,}666\,\mathrm{kg/m^3}$ (প্রায়)। খাঁটি সোনার ঘনত্ব $19{,}300\,\mathrm{kg/m^3}$, মুকুটের ঘনত্ব তার চেয়ে কম; তাই মুকুটে **খাদ মেশানো আছে**।
:::
:::

::: fig চিত্র: মুকুট পানিতে ডোবালে আপাত ভর $0.6\,\mathrm{kg}$ কমে
<svg viewBox="0 0 540 260" width="480" class="anim">
<line x1="80" y1="14" x2="180" y2="14" class="thick sG"/>
<line x1="130" y1="14" x2="130" y2="28" class="sG"/>
<rect x="88" y="28" width="84" height="34" rx="6" class="fillC sC"/>
<text x="130" y="50" class="num b" text-anchor="middle">10 kg</text>
<line x1="350" y1="14" x2="450" y2="14" class="thick sG s1"/>
<line x1="400" y1="14" x2="400" y2="28" class="sG s1"/>
<rect x="358" y="28" width="84" height="34" rx="6" class="fillC sC s1"/>
<text x="400" y="50" class="num b s1" text-anchor="middle">9.4 kg</text>
<rect x="330" y="112" width="140" height="113" rx="0" class="fillA nostroke s1"/>
<line x1="330" y1="112" x2="470" y2="112" class="sA s1"/>
<path d="M330 95 V225 H470 V95" class="thick sG s1"/>
<line x1="130" y1="62" x2="130" y2="140" class="sG"/>
<path d="M113 166 L130 140 L147 166" class="thin sG"/>
<path d="M100 188 L94 152 L113 168 L130 144 L147 168 L166 152 L160 188 Z" class="fillGold sN"/>
<circle cx="94" cy="150" r="3.5" class="fillRed nostroke"/>
<circle cx="130" cy="142" r="3.5" class="fillRed nostroke"/>
<circle cx="166" cy="150" r="3.5" class="fillRed nostroke"/>
<line x1="100" y1="180" x2="160" y2="180" class="sN thin"/>
<line x1="400" y1="62" x2="400" y2="140" class="sG s1"/>
<path d="M383 166 L400 140 L417 166" class="thin sG s1"/>
<path d="M370 188 L364 152 L383 168 L400 144 L417 168 L436 152 L430 188 Z" class="fillGold sN s1"/>
<circle cx="364" cy="150" r="3.5" class="fillRed nostroke s1"/>
<circle cx="400" cy="142" r="3.5" class="fillRed nostroke s1"/>
<circle cx="436" cy="150" r="3.5" class="fillRed nostroke s1"/>
<line x1="370" y1="180" x2="430" y2="180" class="sN thin s1"/>
<text x="130" y="248" class="bn" text-anchor="middle">বাতাসে মাপা ভর</text>
<text x="400" y="248" class="bn s1" text-anchor="middle">পানিতে আপাত ভর</text>
<rect x="190" y="100" width="120" height="56" rx="8" class="fillB sB s2"/>
<text x="250" y="123" class="bn tB s2" text-anchor="middle">কমেছে 0.6 kg</text>
<text x="250" y="143" class="bn small s2" text-anchor="middle">= সরানো পানির ভর</text>
</svg>
:::

::: tip পানিতে মেপে ঘনত্ব বের করার শর্টকাট
$$\rho=\frac{\text{বাতাসে ভর}}{\text{বাতাসে ভর}-\text{পানিতে আপাত ভর}}\times\rho_W$$
মুকুটের বেলায় $\dfrac{10}{0.6}\times10^3\approx16{,}666\,\mathrm{kg/m^3}$।
:::

::: example বাড়তি উদাহরণ ৪: পাথরের ঘনত্ব
একটি পাথরের ওজন বাতাসে $50\,\mathrm{N}$, পানিতে $30\,\mathrm{N}$। পাথরটির ঘনত্ব কত?

::: sol
**দেওয়া আছে:** প্রকৃত ওজন $V\rho g=50\,\mathrm{N}$, আপাত ওজন $30\,\mathrm{N}$

**প্লবতা:** $V\rho_W g=50-30=20\,\mathrm{N}$

$$\begin{aligned}
\frac{V\rho g}{V\rho_W g} &= \frac{50}{20} \\
\frac{\rho}{\rho_W} &= 2.5 \\
\rho &= 2.5\times10^3\,\mathrm{kg/m^3}
\end{aligned}$$

**উত্তর:** $2.5\times10^3\,\mathrm{kg/m^3}$; পানির চেয়ে বেশি, তাই পাথর ডোবে।
:::
:::

::: example বাড়তি উদাহরণ ৫: ভাসমান বস্তু থেকে ঘনত্ব
একটি প্লাস্টিকের ব্লক পানিতে ভাসলে তার এক-চতুর্থাংশ পানির উপরে থাকে। ব্লকটির ঘনত্ব কত?

::: sol
উপরে $\dfrac14$, তাই ডোবা অংশ $\dfrac{V_1}{V}=1-\dfrac14=\dfrac34$।

$$\begin{aligned}
\rho &= \frac{V_1}{V}\times\rho_W \\
&= \frac34\times10^3 \\
&= 750\,\mathrm{kg/m^3}
\end{aligned}$$

**উত্তর:** $750\,\mathrm{kg/m^3}$
:::
:::

### ভাবনার প্রশ্ন: ভাসমান বরফ গললে কী হয়

::: task ভেবে দেখো (পাঠ্যবই পৃষ্ঠা ১৪০)
এক গ্লাস পানিতে এক টুকরো বরফ ভাসছে। বরফটি গলে যাওয়ার পর গ্লাসে পানির উচ্চতা বাড়বে, নাকি সমান থাকবে?

::: sol
**উত্তর: সমান থাকবে।**

বরফের ভর $m$ ও পানির ঘনত্ব $\rho_W$ ধরো।

1. **ভাসার সময়:** বরফ নিজের ভরের সমান ভরের পানি সরায়। তাই ডোবা অংশের আয়তন $V_1=\dfrac{m}{\rho_W}$।
2. **গলার পর:** ভর $m$-ই থাকে, কিন্তু এখন তা পানি। সেই পানির আয়তন $V_2=\dfrac{m}{\rho_W}$।
3. **তুলনা:** $V_1=V_2$। অর্থাৎ বরফের ডোবা অংশ যতটুকু জায়গা জুড়ে ছিল, গলা পানি ঠিক সেই জায়গাটুকুই ভরে দেয়। তাই পানির তল ওঠেও না, নামেও না।
:::
:::

::: fig চিত্র: বরফের ডোবা অংশের জায়গাটুকু গলা পানি ঠিক ভরে দেয়, তাই পানির তল বদলায় না
<svg viewBox="0 0 560 276" width="480" class="anim">
<rect x="50" y="90" width="160" height="150" rx="0" class="fillA nostroke"/>
<line x1="50" y1="90" x2="210" y2="90" class="sA"/>
<path d="M50 40 V240 H210 V40" class="thick sG"/>
<rect x="350" y="90" width="160" height="150" rx="0" class="fillA nostroke s2"/>
<line x1="350" y1="90" x2="510" y2="90" class="sA s2"/>
<path d="M350 40 V240 H510 V40" class="thick sG s2"/>
<rect x="90" y="83.6" width="80" height="80" rx="5" class="sA" style="fill:#f2fbff"/>
<text x="130" y="128" class="bn" text-anchor="middle">বরফ</text>
<rect x="390" y="90" width="80" height="73.6" rx="0" class="dash aux s3" style="fill:#a9d3f5"/>
<text x="430" y="122" class="bn small s3" text-anchor="middle">বরফগলা</text>
<text x="430" y="138" class="bn small s3" text-anchor="middle">পানি</text>
<line x1="212" y1="90" x2="348" y2="90" class="dash hl s4"/>
<text x="280" y="80" class="bn tB s4" text-anchor="middle">একই তল</text>
<line x1="230" y1="160" x2="330" y2="160" class="arrow thick sG s1"/>
<text x="280" y="150" class="bn s1" text-anchor="middle">বরফ গলে</text>
<text x="130" y="264" class="bn" text-anchor="middle">গলার আগে</text>
<text x="430" y="264" class="bn s2" text-anchor="middle">গলার পরে</text>
</svg>
:::

::: concept বরফের উপরের অংশটা তাহলে কোথায় গেল?
বরফের ঘনত্ব পানির চেয়ে কম, তাই সমান ভরের বরফ পানির চেয়ে বেশি জায়গা নেয়। গললে আয়তন কমে যায়, আর সেই কমাটুকু ঠিক পানির উপরে ভেসে থাকা অংশের সমান।
:::

### নিজেকে যাচাই করো

::: q ক্যু ১
তরলের ভেতর চাপের সূত্রটি লেখো এবং প্রতিটি প্রতীকের অর্থ বলো।
:::
::: sol
$P=h\rho g$; এখানে $P$ চাপ, $h$ তরলের পৃষ্ঠ থেকে গভীরতা, $\rho$ তরলের ঘনত্ব এবং $g$ মাধ্যাকর্ষণজনিত ত্বরণ।
:::

::: q ক্যু ২
প্লবতা কাকে বলে?
:::
::: sol
তরলে ডোবানো বস্তুর উপর তরল যে লব্ধি ঊর্ধ্বমুখী বল দেয়, তাকে প্লবতা বলে। এর মান অপসারিত তরলের ওজনের সমান।
:::

::: q ক্যু ৩
নদীর বাঁধের নিচের দিক উপরের দিকের চেয়ে মোটা করে বানানো হয় কেন?
:::
::: sol
$P=h\rho g$ অনুযায়ী গভীরতা বাড়লে পানির চাপ বাড়ে। বাঁধের নিচের অংশে গভীরতা সবচেয়ে বেশি, তাই চাপও সবচেয়ে বেশি। এই বেশি চাপ সহ্য করার জন্য নিচের দিক মোটা করা হয়।
:::

::: q ক্যু ৪
একই মানুষ নদীর চেয়ে সমুদ্রে সহজে ভাসে কেন?
:::
::: sol
সমুদ্রের লোনা পানির ঘনত্ব নদীর পানির চেয়ে বেশি। প্লবতা $F=V\rho g$ তরলের ঘনত্বের সমানুপাতিক। তাই একই আয়তন ডুবলে সমুদ্রে প্লবতা বেশি হয়, শরীরের কম অংশ ডুবিয়েই ওজনের সমান প্লবতা পাওয়া যায়।
:::

::: q ক্যু ৫
একটি লোহার বল পানির $2\,\mathrm{m}$ নিচে থেকে $4\,\mathrm{m}$ নিচে নামানো হলো। বলের গভীরতায় পানির চাপ ও বলের উপর প্লবতা কীভাবে বদলাবে?
:::
::: sol
চাপ $P=h\rho g$, গভীরতা দ্বিগুণ হওয়ায় পানির চাপ দ্বিগুণ হবে: $19{,}600\,\mathrm{Pa}$ থেকে $39{,}200\,\mathrm{Pa}$। প্লবতা $F=V\rho g$; বলের আয়তন ও পানির ঘনত্ব একই, তাই প্লবতা বদলাবে না।
:::

::: q MCQ ১
পানির $20\,\mathrm{m}$ গভীরে শুধু পানির চাপ কত?

(ক) $1.96\times10^3\,\mathrm{Pa}$  (খ) $1.96\times10^4\,\mathrm{Pa}$  (গ) $1.96\times10^5\,\mathrm{Pa}$  (ঘ) $1.96\times10^6\,\mathrm{Pa}$
:::
::: sol
$P=20\times1000\times9.8=196000=1.96\times10^5\,\mathrm{Pa}$

**উত্তর:** (গ)
:::

::: q MCQ ২
তরলের ভেতর কোনো বিন্দুতে চাপ কোনটির উপর নির্ভর করে **না**?

(ক) পাত্রের তলার ক্ষেত্রফল  (খ) গভীরতা  (গ) তরলের ঘনত্ব  (ঘ) মাধ্যাকর্ষণজনিত ত্বরণ
:::
::: sol
$P=h\rho g$-এ $h$, $\rho$ ও $g$ আছে, ক্ষেত্রফল $A$ নেই।

**উত্তর:** (ক)
:::

::: q MCQ ৩
একটি বস্তুর ঘনত্ব $800\,\mathrm{kg/m^3}$। পানিতে ভাসলে এর কত অংশ পানির **উপরে** থাকবে?

(ক) $80\%$  (খ) $50\%$  (গ) $25\%$  (ঘ) $20\%$
:::
::: sol
ডোবা অংশ $\dfrac{800}{1000}=80\%$, তাই উপরে থাকবে $100\%-80\%=20\%$। (ক) হলো ডোবা অংশ, উপরের অংশ নয়।

**উত্তর:** (ঘ)
:::

::: q MCQ ৪
কোনো বস্তুকে পানির ভেতরে যেখানেই রাখা হয়, সেখানেই স্থির থাকে। কোন শর্তটি সঠিক?

(ক) $W>F_B$  (খ) $W=F_B$  (গ) $W<F_B$  (ঘ) $F_B=0$
:::
::: sol
স্থির থাকতে হলে লব্ধি বল শূন্য হতে হবে, অর্থাৎ ওজন ও প্লবতা সমান। সাবমেরিনে এটি করা হয়।

**উত্তর:** (খ)
:::

::: q MCQ ৫
সমুদ্রের পানিতে পুরোপুরি ডোবানো বস্তুর ক্ষেত্রে:

i. প্লবতা অপসারিত পানির ওজনের সমান

ii. একই বস্তু নদীর পানিতে পুরো ডোবালে যে প্লবতা, তার চেয়ে এখানে প্লবতা বেশি

iii. গভীরতা বাড়ালে প্লবতা বাড়ে

নিচের কোনটি সঠিক?

(ক) i ও ii  (খ) i ও iii  (গ) ii ও iii  (ঘ) i, ii ও iii
:::
::: sol
i সঠিক, এটিই আর্কিমিডিসের নীতি। ii সঠিক, কারণ সমুদ্রের পানির ঘনত্ব বেশি। iii ভুল, পুরো ডোবা বস্তুর প্লবতা গভীরতার উপর নির্ভর করে না।

**উত্তর:** (ক)
:::
