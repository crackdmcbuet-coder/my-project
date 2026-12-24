## ৩.৬ নিউটনের তৃতীয় গতি সূত্র

বল না থাকলে কী হয়, তা বলে প্রথম সূত্র। বল থাকলে কী হয়, তা বলে দ্বিতীয় সূত্র। একটি প্রশ্ন তবু বাকি থাকে: বলটি যে বস্তু *দিচ্ছে*, তার নিজের কী হয়? উত্তর দেয় তৃতীয় সূত্র (পাঠ্যবইয়ের ৩.৮ অনুচ্ছেদ)।

### তৃতীয় সূত্র: বল আসে জোড়ায়

::: concept দেয়ালে চাপ দিলে হাতেও চাপ লাগে কেন?
তুমি দেয়ালে জোরে চাপ দিলে হাতের তালুতেও চাপ টের পাও। তুমি দেয়ালকে ঠেলছ, দেয়ালও ঠিক ততটা জোরে তোমাকে ঠেলছে। একা একা বল দেওয়া যায় না: ছুঁতে গেলে ছোঁয়া খেতে হয়, ঠেলতে গেলে ঠেলা খেতে হয়।
:::

::: formula নিউটনের তৃতীয় সূত্র (Newton's Third Law of Motion)
একটি বস্তু যখন অন্য একটি বস্তুর উপর বল প্রয়োগ করে, তখন দ্বিতীয় বস্তুটিও প্রথম বস্তুর উপর **সমান** মানের এবং **বিপরীত** দিকের বল প্রয়োগ করে।

$$\vec{F}_{\text{A-এর উপর B}} = -\,\vec{F}_{\text{B-এর উপর A}}$$

ঋণাত্মক চিহ্নটি শুধু *বিপরীত দিক* বোঝায়; দুটি বলের মান সমান।
:::

| প্রতীক | অর্থ | একক (SI) |
|:---|:---|:---|
| $\vec{F}_{\text{A-এর উপর B}}$ | A বস্তুর উপর B যে বল প্রয়োগ করে | $\mathrm{N}$ |
| $\vec{F}_{\text{B-এর উপর A}}$ | B বস্তুর উপর A যে বল প্রয়োগ করে | $\mathrm{N}$ |

::: fig চিত্র: A ও B পরস্পরকে ঠেলছে; দুটি বল দুটি আলাদা বস্তুতে
<svg viewBox="0 0 500 215" width="500" class="anim">
<g class="s1">
<rect x="138" y="70" width="110" height="80" rx="6" class="fillA sA"/>
<text x="193" y="118" class="lbl big" text-anchor="middle">A</text>
</g>
<g class="s1">
<rect x="252" y="70" width="110" height="80" rx="6" class="fillB sB"/>
<text x="307" y="118" class="lbl big" text-anchor="middle">B</text>
</g>
<line x1="20" y1="150" x2="480" y2="150" class="thin"/>
<g class="s2">
<line x1="364" y1="95" x2="455" y2="95" class="arrow thick sB"/>
<text x="415" y="58" class="bn tB" text-anchor="middle">B-এর উপর</text>
<text x="415" y="76" class="bn tB" text-anchor="middle">A-এর বল</text>
</g>
<g class="s2">
<line x1="136" y1="95" x2="45" y2="95" class="arrow thick sA"/>
<text x="85" y="58" class="bn tA" text-anchor="middle">A-এর উপর</text>
<text x="85" y="76" class="bn tA" text-anchor="middle">B-এর বল</text>
</g>
<g class="s3">
<text x="415" y="116" class="lbl tB" text-anchor="middle">F</text>
<text x="85" y="116" class="lbl tA" text-anchor="middle">−F</text>
</g>
<g class="s4">
<rect x="70" y="170" width="360" height="32" rx="8" class="fillY sG"/>
<text x="250" y="191" class="bn" text-anchor="middle">মান সমান, দিক বিপরীত, বস্তু আলাদা</text>
</g>
</svg>
:::

::: cards সূত্রটির চারটি কথা
- **জোড়া**
  বল সব সময় দুটি বস্তুর মধ্যে কাজ করে, তাই বল পাওয়া যায় জোড়ায়।
- **সমান মান**
  বস্তু দুটি ছোট-বড় যা-ই হোক, দুটি বলের মান একই।
- **বিপরীত দিক**
  একটি ডানে হলে অন্যটি বামে; একটি নিচে হলে অন্যটি উপরে।
- **একই সময়ে**
  একটি আগে, অন্যটি পরে নয়; দুটি একসাথে শুরু ও একসাথে শেষ হয়।
:::

### “ক্রিয়া-প্রতিক্রিয়া” কথাটি নিয়ে সাবধান

সূত্রটি অনেক বইয়ে এভাবে লেখা থাকে: **প্রত্যেক ক্রিয়ার (action) একটি সমান ও বিপরীত প্রতিক্রিয়া (reaction) আছে।** কথাটি ভুল নয়। এখানে ক্রিয়া মানে একটি বল, প্রতিক্রিয়া মানে তার জোড়া বল। তবে এই রূপে বলা হয় না যে বল দুটি কোন কোন বস্তুর উপর কাজ করছে। গোলমাল বাধে সেখান থেকেই।

::: warn নামের ফাঁদ
- “প্রতিক্রিয়া” শুনে মনে হয় বলটি একটু *পরে* আসে। আসলে দুটি বল একই সঙ্গে কাজ করে।
- কোনটিকে ক্রিয়া আর কোনটিকে প্রতিক্রিয়া বলবে, তা তোমার ইচ্ছা; দুটির মর্যাদা সমান।
- পরীক্ষায় সূত্রটি লিখলে “এক বস্তু **অন্য বস্তুর উপর**” কথাটি রেখো।
:::

### বল দুটি কাটাকাটি হয়ে যায় না কেন?

বল দুটি সমান ও বিপরীত হলে যোগফল তো শূন্য হওয়ার কথা; তাহলে কোনো কিছু নড়ে কীভাবে? উত্তরটি এক লাইনের: **কাটাকাটি হতে হলে দুটি বলকে একই বস্তুর উপর কাজ করতে হয়; ক্রিয়া ও প্রতিক্রিয়া কাজ করে ভিন্ন ভিন্ন বস্তুর উপর।**

A বস্তুর গতি জানতে চাইলে শুধু A-এর উপর কাজ করা বলগুলো যোগ করতে হয়। A নিজে B-কে যে বল দেয়, সেটি B-এর হিসাবে যাবে, A-এর হিসাবে নয়।

::: fig চিত্র: বামে সাম্য বল (একই বস্তুতে), ডানে ক্রিয়া-প্রতিক্রিয়া (দুই বস্তুতে)
<svg viewBox="0 0 520 240" width="520" class="anim">
<rect x="5" y="5" width="245" height="230" rx="8" class="fillW sG"/>
<rect x="270" y="5" width="245" height="230" rx="8" class="fillW sG"/>
<text x="127" y="30" class="bn b" text-anchor="middle">সাম্য বল</text>
<text x="392" y="30" class="bn b" text-anchor="middle">ক্রিয়া-প্রতিক্রিয়া</text>
<rect x="92" y="80" width="70" height="60" rx="4" class="fillC sC"/>
<text x="127" y="115" class="bn small" text-anchor="middle">একটি বস্তু</text>
<line x1="20" y1="140" x2="235" y2="140" class="thin"/>
<g class="s1">
<line x1="90" y1="110" x2="30" y2="110" class="arrow thick sD"/>
<text x="55" y="98" class="num" text-anchor="middle">10 N</text>
</g>
<g class="s1">
<line x1="164" y1="110" x2="224" y2="110" class="arrow thick sD"/>
<text x="198" y="98" class="num" text-anchor="middle">10 N</text>
</g>
<g class="s2">
<text x="127" y="172" class="num" text-anchor="middle">10 − 10 = 0</text>
<text x="127" y="196" class="bn" text-anchor="middle">কাটাকাটি হয়,</text>
<text x="127" y="216" class="bn" text-anchor="middle">বস্তুর ত্বরণ নেই</text>
</g>
<rect x="342" y="80" width="48" height="60" rx="4" class="fillA sA"/>
<text x="366" y="116" class="lbl" text-anchor="middle">A</text>
<rect x="394" y="80" width="48" height="60" rx="4" class="fillB sB"/>
<text x="418" y="116" class="lbl" text-anchor="middle">B</text>
<line x1="285" y1="140" x2="500" y2="140" class="thin"/>
<g class="s3">
<line x1="340" y1="110" x2="284" y2="110" class="arrow thick sA"/>
<text x="312" y="98" class="num" text-anchor="middle">10 N</text>
</g>
<g class="s3">
<line x1="444" y1="110" x2="500" y2="110" class="arrow thick sB"/>
<text x="472" y="98" class="num" text-anchor="middle">10 N</text>
</g>
<g class="s4">
<text x="392" y="172" class="bn" text-anchor="middle">A পায় 10 N, B পায় 10 N</text>
<text x="392" y="196" class="bn" text-anchor="middle">কাটাকাটি হয় না,</text>
<text x="392" y="216" class="bn" text-anchor="middle">দুটিরই ত্বরণ হয়</text>
</g>
</svg>
:::

::: compare সাম্য বল বনাম ক্রিয়া-প্রতিক্রিয়া
| বৈশিষ্ট্য | সাম্য বল | ক্রিয়া-প্রতিক্রিয়া |
|---|---|---|
| কোথায় কাজ করে | একই বস্তুর উপর | দুটি ভিন্ন বস্তুর উপর |
| কাটাকাটি হয়? | হয়, লব্ধি বল শূন্য | হয় না |
| ত্বরণের উপর প্রভাব | বস্তুর ত্বরণ হয় না | অন্য বল না থাকলে দুটি বস্তুরই ত্বরণ হয় |
| বলের সংখ্যা | দুই বা তার বেশি | সব সময় ঠিক দুটি |
| বলের ধরন | আলাদা ধরনের হতে পারে | দুটি একই ধরনের (যেমন দুটিই মহাকর্ষ) |
| একটি সরিয়ে নিলে | অন্যটি থেকে যেতে পারে | অন্যটিও সঙ্গে সঙ্গে শেষ |
| কোন সূত্রের বিষয় | প্রথম সূত্র | তৃতীয় সূত্র |
:::

::: tip জোড়া বল চেনার উপায়
একটি বলকে “**ক**, **খ**-এর উপর বল দেয়” আকারে লেখো। নাম দুটি অদলবদল করো: “**খ**, **ক**-এর উপর বল দেয়”। পাওয়া গেল জোড়া বল। যেমন: পা মাটিকে ঠেলে ↔ মাটি পা-কে ঠেলে।
:::

#### টেবিলের উপর বই: কোনটি কার জোড়া?

টেবিলে রাখা বইয়ের উপর কাজ করে দুটি বল: পৃথিবীর টান, অর্থাৎ ওজন $W$ (নিচে) এবং টেবিলের ঠেলা $N$ (উপরে)। দুটি সমান ও বিপরীত হলেও এরা ক্রিয়া-প্রতিক্রিয়া **নয়**, কারণ দুটিই বইয়ের উপর কাজ করছে। এরা সাম্য বল, তাই বই স্থির থাকে।

::: fig চিত্র: বই, টেবিল ও পৃথিবী আলাদা করে আঁকা; একই রঙের দুটি বল পরস্পরের জোড়া
<svg viewBox="0 0 520 330" width="520" class="anim">
<g class="s1">
<rect x="205" y="75" width="110" height="30" rx="3" class="fillC sC"/>
<text x="345" y="96" class="bn" text-anchor="start">বই</text>
<line x1="340" y1="91" x2="315" y2="91" class="lead"/>
</g>
<g class="s2">
<rect x="150" y="170" width="220" height="14" rx="0" class="fillN sN"/>
<rect x="165" y="184" width="12" height="50" rx="0" class="fillN sN"/>
<rect x="343" y="184" width="12" height="50" rx="0" class="fillN sN"/>
<text x="400" y="182" class="bn" text-anchor="start">টেবিল</text>
<line x1="395" y1="177" x2="370" y2="177" class="lead"/>
</g>
<g class="s3">
<path d="M 130 322 A 190 190 0 0 1 390 322 Z" class="fillA sA"/>
<text x="260" y="313" class="bn" text-anchor="middle">পৃথিবী</text>
</g>
<g class="s4">
<line x1="240" y1="105" x2="240" y2="158" class="arrow thick sR"/>
<text x="253" y="140" class="lbl tR" text-anchor="start">W</text>
</g>
<g class="s4">
<line x1="275" y1="268" x2="275" y2="215" class="arrow thick sR"/>
<text x="288" y="232" class="lbl tR" text-anchor="start">W</text>
</g>
<g class="s5">
<line x1="285" y1="75" x2="285" y2="22" class="arrow thick sA"/>
<text x="298" y="40" class="lbl tA" text-anchor="start">N</text>
</g>
<g class="s5">
<line x1="215" y1="170" x2="215" y2="223" class="arrow thick sA"/>
<text x="228" y="212" class="lbl tA" text-anchor="start">N</text>
</g>
<g class="s4">
<text x="10" y="250" class="bn tR" text-anchor="start">বই পৃথিবীকে</text>
<text x="10" y="268" class="bn tR" text-anchor="start">উপরে টানে</text>
<line x1="100" y1="255" x2="272" y2="250" class="lead"/>
<text x="10" y="125" class="bn tR" text-anchor="start">পৃথিবী বইকে</text>
<text x="10" y="143" class="bn tR" text-anchor="start">নিচে টানে</text>
<line x1="100" y1="130" x2="238" y2="130" class="lead"/>
</g>
<g class="s5">
<text x="375" y="40" class="bn tA" text-anchor="start">টেবিল বইকে</text>
<text x="375" y="58" class="bn tA" text-anchor="start">উপরে ঠেলে</text>
<line x1="370" y1="45" x2="320" y2="45" class="lead"/>
<text x="10" y="193" class="bn tA" text-anchor="start">বই টেবিলকে</text>
<text x="10" y="211" class="bn tA" text-anchor="start">নিচে ঠেলে</text>
<line x1="100" y1="199" x2="213" y2="199" class="lead"/>
</g>
</svg>
:::

| বল | কে কাকে দেয় | এর জোড়া বল |
|:---|:---|:---|
| ওজন $W$ (নিচে) | পৃথিবী বইকে টানে | বই পৃথিবীকে $W$ বলে উপরে টানে |
| ঠেলা $N$ (উপরে) | টেবিল বইকে ঠেলে | বই টেবিলকে $N$ বলে নিচে ঠেলে |

### আপেল পড়ে পৃথিবীর দিকে, পৃথিবীও “পড়ে” আপেলের দিকে!

উপর থেকে $m$ ভরের একটি আপেল ছেড়ে দিলে পৃথিবীর মাধ্যাকর্ষণ বল তাকে নিচে টানে। তৃতীয় সূত্র বলে, আপেলও পৃথিবীকে ঠিক ততটা বলে উপরের দিকে টানছে।

::: fig চিত্র ৩.১২ (নতুন করে আঁকা): আপেল ও পৃথিবী পরস্পরকে সমান বলে টানে (মাপ স্কেল অনুযায়ী নয়)
<svg viewBox="0 0 520 360" width="520" class="anim">
<g class="s1">
<circle cx="260" cy="265" r="85" class="fillA sA"/>
<path d="M 200 225 Q 222 200 252 208 Q 262 226 240 238 Q 236 262 216 258 Q 196 250 200 225 Z" style="fill:#8fc98a;stroke:#5a9a55"/>
<path d="M 268 262 Q 296 250 314 272 Q 308 304 284 322 Q 270 300 268 262 Z" style="fill:#8fc98a;stroke:#5a9a55"/>
</g>
<g class="s1">
<text x="20" y="280" class="bn" text-anchor="start">পৃথিবী</text>
<text x="20" y="300" class="bn" text-anchor="start">ভর M</text>
<line x1="75" y1="282" x2="180" y2="275" class="lead"/>
</g>
<g class="s2">
<path d="M 260 34 C 250 26 236 34 239 51 C 242 68 253 70 260 65 C 267 70 278 68 281 51 C 284 34 270 26 260 34 Z" style="fill:#e0453a;stroke:#9c231b"/>
<path d="M 260 34 Q 261 24 266 19" style="fill:none;stroke:#6b4423;stroke-width:3"/>
<path d="M 263 27 Q 274 16 282 24 Q 273 33 263 27 Z" style="fill:#5aa845;stroke:#2f6d22"/>
<text x="20" y="45" class="bn" text-anchor="start">আপেল</text>
<text x="20" y="65" class="bn" text-anchor="start">ভর m</text>
<line x1="72" y1="48" x2="240" y2="48" class="lead"/>
</g>
<g class="s3">
<line x1="260" y1="70" x2="260" y2="112" class="arrow thick sR"/>
<text x="275" y="98" class="lbl tR" text-anchor="start">F</text>
<text x="345" y="88" class="bn tR" text-anchor="start">পৃথিবী আপেলকে</text>
<text x="345" y="106" class="bn tR" text-anchor="start">নিচে টানে</text>
<line x1="340" y1="93" x2="292" y2="93" class="lead"/>
</g>
<g class="s3">
<line x1="260" y1="178" x2="260" y2="136" class="arrow thick sA"/>
<text x="275" y="162" class="lbl tA" text-anchor="start">F</text>
<text x="375" y="152" class="bn tA" text-anchor="start">আপেল পৃথিবীকে</text>
<text x="375" y="170" class="bn tA" text-anchor="start">উপরে টানে</text>
<line x1="370" y1="157" x2="292" y2="157" class="lead"/>
</g>
<g class="s4">
<text x="375" y="268" class="bn b" text-anchor="start">দুটি তির</text>
<text x="375" y="288" class="bn" text-anchor="start">সমান লম্বা:</text>
<text x="375" y="308" class="num" text-anchor="start">F = mg</text>
</g>
</svg>
:::

::: formula আপেল ও পৃথিবীর মধ্যে বল
$$F = G\,\frac{mM}{R^2} = mg$$

আপেলের উপর $F$ নিচের দিকে, পৃথিবীর উপর একই $F$ উপরের দিকে।
:::

| প্রতীক | অর্থ | একক (SI) |
|:---|:---|:---|
| $F$ | দুটি বস্তুর পারস্পরিক আকর্ষণ বল | $\mathrm{N}$ |
| $G$ | মহাকর্ষীয় ধ্রুবক | $\mathrm{N\,m^2\,kg^{-2}}$ |
| $m$ | আপেলের (পড়ন্ত বস্তুর) ভর | $\mathrm{kg}$ |
| $M$ | পৃথিবীর ভর, $5.98\times10^{24}\,\mathrm{kg}$ | $\mathrm{kg}$ |
| $R$ | পৃথিবীর কেন্দ্র থেকে বস্তুর দূরত্ব (প্রায় ব্যাসার্ধের সমান) | $\mathrm{m}$ |
| $g$ | মাধ্যাকর্ষণজনিত ত্বরণ, $9.8\,\mathrm{m/s^2}$ | $\mathrm{m/s^2}$ |

#### পৃথিবীর ত্বরণ কত?

পৃথিবীর উপর বল যেহেতু আছে, দ্বিতীয় সূত্র অনুযায়ী তার ত্বরণও আছে। ধরি পৃথিবীর ত্বরণ $a$।

::: steps পৃথিবীর ত্বরণ বের করার ধাপ
1. **পৃথিবীর জন্য দ্বিতীয় সূত্র:** $F = Ma$
2. **বলের মান তৃতীয় সূত্র থেকে:** আপেলের উপর বল $mg$, তাই পৃথিবীর উপরও $F = mg$
3. **দুটি সমান করো:** $Ma = mg$
4. **$a$ বের করো:** $a = \dfrac{mg}{M} = \left(\dfrac{m}{M}\right)g$
:::

$m = 1\,\mathrm{kg}$ হলে,

$$\begin{aligned}
a &= \left(\frac{m}{M}\right)g \\
&= \frac{1\,\mathrm{kg}}{5.98\times10^{24}\,\mathrm{kg}}\times 9.8\,\mathrm{m/s^2} \\
&= 1.6\times10^{-24}\,\mathrm{m/s^2}
\end{aligned}$$

সংখ্যাটি এত ছোট যে পৃথিবীর এই নড়াচড়া মাপা অসম্ভব, তাই আমরা একে হিসাবে ধরি না। তবু নীতিগতভাবে সত্যি: লাফ দিয়ে নিচে পড়ার সময় তুমিও পুরো পৃথিবীকে নিজের দিকে একটু টেনে আনো।

::: compare একই বল, ভিন্ন ফল ($m = 1\,\mathrm{kg}$)
| রাশি | আপেল (বস্তু) | পৃথিবী |
|---|---|---|
| ভর | $1\,\mathrm{kg}$ | $5.98\times10^{24}\,\mathrm{kg}$ |
| বলের মান | $9.8\,\mathrm{N}$ | $9.8\,\mathrm{N}$ |
| বলের দিক | নিচে (পৃথিবীর দিকে) | উপরে (আপেলের দিকে) |
| ত্বরণ | $9.8\,\mathrm{m/s^2}$ | $1.6\times10^{-24}\,\mathrm{m/s^2}$ |
| চোখে ধরা পড়ে? | পড়ে | পড়ে না |
:::

::: warn বল সমান, ত্বরণ সমান নয়
“পৃথিবী বড়, তাই সে বেশি জোরে টানে” — কথাটি ভুল। দুজনের টান সমান। আলাদা হয় **ত্বরণ**, কারণ $a = \dfrac{F}{m}$: ভর যার বেশি, ত্বরণ তার কম।
:::

::: example বাড়তি উদাহরণ ১
$60\,\mathrm{kg}$ ভরের একজন মানুষ লাফ দিয়ে নিচে পড়ছে। (ক) সে পৃথিবীকে কত বলে টানছে? (খ) এতে পৃথিবীর ত্বরণ কত? ($M = 5.98\times10^{24}\,\mathrm{kg}$, $g = 9.8\,\mathrm{m/s^2}$)

::: sol
**দেওয়া আছে:** $m = 60\,\mathrm{kg}$, $M = 5.98\times10^{24}\,\mathrm{kg}$, $g = 9.8\,\mathrm{m/s^2}$

**নির্ণেয়:** পৃথিবীর উপর বল $F$ এবং পৃথিবীর ত্বরণ $a$

**সূত্র:** $F = mg$ এবং $a = \dfrac{F}{M}$

**(ক)** পৃথিবী মানুষটিকে যে বলে টানে, মানুষটিও পৃথিবীকে সেই বলে টানে।

$$F = mg = 60\times 9.8 = 588\,\mathrm{N}$$

**(খ)**

$$\begin{aligned}
a &= \frac{F}{M} = \frac{588}{5.98\times10^{24}} \\
&= 9.8\times10^{-23}\,\mathrm{m/s^2}
\end{aligned}$$

**উত্তর:** (ক) $588\,\mathrm{N}$, উপরের দিকে; (খ) প্রায় $9.8\times10^{-23}\,\mathrm{m/s^2}$
:::
:::
