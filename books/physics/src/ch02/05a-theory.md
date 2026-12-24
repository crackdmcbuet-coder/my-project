## ২.৫ লেখচিত্রে গতি

এতক্ষণ গতিকে দেখেছ সমীকরণ দিয়ে। এবার একই দূরত্ব, বেগ ও ত্বরণকে দেখবে **লেখচিত্র** (graph) দিয়ে। লেখচিত্রের বড় সুবিধা হলো, এক নজরেই বোঝা যায় বস্তুটি স্থির, সমান বেগে চলছে, নাকি বেগ বাড়াচ্ছে। শুধু সময় আর দূরত্বের কয়েকটি মাপ থাকলেই লেখচিত্র থেকে বেগ ও ত্বরণ দুটিই বের করা যায়।

::: fig চিত্র: একটি লেখচিত্র থেকে পরেরটি পাওয়ার শৃঙ্খল (সমত্বরণে চলা বস্তুর জন্য)
<svg viewBox="0 0 520 190" width="520" class="anim">
<rect x="8" y="30" width="140" height="150" rx="8" class="fillA sA s1"/>
<text x="78" y="52" class="bn b tA s1" text-anchor="middle">দূরত্ব–সময়</text>
<line x1="32" y1="150" x2="130" y2="150" class="axis arrow s1"/><line x1="32" y1="150" x2="32" y2="70" class="axis arrow s1"/>
<text x="78" y="170" class="bn small s1" text-anchor="middle">বক্ররেখা</text>
<path d="M32 150 L36 149.8 L40 149.3 L44 148.5 L48 147.4 L52 145.9 L56 144.1 L60 141.9 L64 139.4 L68 136.6 L72 133.5 L76 130 L80 126.2 L84 122.1 L88 117.7 L92 112.9 L96 107.8 L100 102.3 L104 96.5 L108 90.4 L112 84" class="sA thick draw s2" pathLength="1"/>
<line x1="151" y1="105" x2="186" y2="105" class="sB arrow s3"/>
<text x="168" y="20" class="bn b tB s3" text-anchor="middle">ঢাল নাও</text>
<line x1="168" y1="26" x2="168" y2="99" class="lead s3"/>
<rect x="190" y="30" width="140" height="150" rx="8" class="fillB sB s4"/>
<text x="260" y="52" class="bn b tB s4" text-anchor="middle">বেগ–সময়</text>
<line x1="214" y1="150" x2="312" y2="150" class="axis arrow s4"/><line x1="214" y1="150" x2="214" y2="70" class="axis arrow s4"/>
<text x="260" y="170" class="bn small s4" text-anchor="middle">সরলরেখা</text>
<line x1="214" y1="150" x2="294" y2="84" class="sB thick draw s5" pathLength="1"/>
<line x1="333" y1="105" x2="368" y2="105" class="sB arrow s6"/>
<text x="350" y="20" class="bn b tB s6" text-anchor="middle">ঢাল নাও</text>
<line x1="350" y1="26" x2="350" y2="99" class="lead s6"/>
<rect x="372" y="30" width="140" height="150" rx="8" class="fillC sC s7"/>
<text x="442" y="52" class="bn b tC s7" text-anchor="middle">ত্বরণ–সময়</text>
<line x1="396" y1="150" x2="494" y2="150" class="axis arrow s7"/><line x1="396" y1="150" x2="396" y2="70" class="axis arrow s7"/>
<text x="442" y="170" class="bn small s7" text-anchor="middle">অনুভূমিক রেখা</text>
<line x1="396" y1="110" x2="476" y2="110" class="sC thick draw s8" pathLength="1"/>
</svg>
:::

### লেখচিত্রের ঢাল কী বলে

::: concept পাহাড়ের ঢাল আর রেখার ঢাল
খাড়া পাহাড়ে এক পা এগোলেই অনেকটা উপরে ওঠা যায়, মৃদু ঢালে সামান্য। দূরত্ব–সময় লেখচিত্রও তেমন: ডানদিকে $1\,\mathrm{s}$ এগোলে রেখাটি যত বেশি উপরে ওঠে, বস্তুটি ঐ $1\,\mathrm{s}$-এ তত বেশি পথ যায়। তাই রেখা **যত খাড়া, বেগ তত বেশি**; রেখা অনুভূমিক হলে বস্তু থেমে আছে।
:::

::: fig চিত্র: একই লেখচিত্রে তিনটি বস্তু; যার রেখা যত খাড়া তার বেগ তত বেশি
<svg viewBox="0 0 520 265" width="480" class="anim">
<line x1="144" y1="30" x2="144" y2="220" class="grid"/><line x1="208" y1="30" x2="208" y2="220" class="grid"/><line x1="272" y1="30" x2="272" y2="220" class="grid"/><line x1="336" y1="30" x2="336" y2="220" class="grid"/><line x1="400" y1="30" x2="400" y2="220" class="grid"/><line x1="80" y1="172.5" x2="400" y2="172.5" class="grid"/><line x1="80" y1="125" x2="400" y2="125" class="grid"/><line x1="80" y1="77.5" x2="400" y2="77.5" class="grid"/><line x1="80" y1="30" x2="400" y2="30" class="grid"/>
<line x1="80" y1="220" x2="416" y2="220" class="axis arrow"/><line x1="80" y1="220" x2="80" y2="16" class="axis arrow"/>
<line x1="80" y1="220" x2="80" y2="224" class="axis"/><text x="80" y="238" class="num small" text-anchor="middle">0</text><line x1="144" y1="220" x2="144" y2="224" class="axis"/><text x="144" y="238" class="num small" text-anchor="middle">1</text><line x1="208" y1="220" x2="208" y2="224" class="axis"/><text x="208" y="238" class="num small" text-anchor="middle">2</text><line x1="272" y1="220" x2="272" y2="224" class="axis"/><text x="272" y="238" class="num small" text-anchor="middle">3</text><line x1="336" y1="220" x2="336" y2="224" class="axis"/><text x="336" y="238" class="num small" text-anchor="middle">4</text><line x1="400" y1="220" x2="400" y2="224" class="axis"/><text x="400" y="238" class="num small" text-anchor="middle">5</text>
<line x1="76" y1="172.5" x2="80" y2="172.5" class="axis"/><text x="72" y="176.5" class="num small" text-anchor="end">5</text><line x1="76" y1="125" x2="80" y2="125" class="axis"/><text x="72" y="129" class="num small" text-anchor="end">10</text><line x1="76" y1="77.5" x2="80" y2="77.5" class="axis"/><text x="72" y="81.5" class="num small" text-anchor="end">15</text><line x1="76" y1="30" x2="80" y2="30" class="axis"/><text x="72" y="34" class="num small" text-anchor="end">20</text>
<text x="240" y="256" class="bn" text-anchor="middle">সময় (s)</text>
<text x="28" y="125" class="bn" text-anchor="middle" transform="rotate(-90 28 125)">দূরত্ব (m)</text>
<line x1="80" y1="220" x2="336" y2="30" class="sB thick draw s1" pathLength="1"/>
<text x="346" y="36" class="bn tB s1" text-anchor="start">সাইকেল: 5 m/s</text>
<line x1="80" y1="220" x2="400" y2="125" class="sA thick draw s2" pathLength="1"/>
<text x="410" y="130" class="bn tA s2" text-anchor="start">দৌড়: 2 m/s</text>
<line x1="80" y1="172.5" x2="400" y2="172.5" class="sC thick draw s3" pathLength="1"/>
<text x="410" y="177.5" class="bn tC s3" text-anchor="start">স্থির গাছ: 0</text>
<line x1="208" y1="125" x2="272" y2="125" class="dash sB s4"/><line x1="272" y1="125" x2="272" y2="77.5" class="dash sB s5"/>
<text x="240" y="141" class="num small tB s4" text-anchor="middle">1 s</text>
<text x="278" y="107.2" class="num small tB s5" text-anchor="start">5 m</text>
</svg>
:::

::: formula ঢাল (slope) থেকে বেগ ও ত্বরণ
কোনো রেখার ঢাল হলো উল্লম্ব অক্ষ বরাবর পরিবর্তন আর অনুভূমিক অক্ষ বরাবর পরিবর্তনের অনুপাত।

$$\text{দূরত্ব–সময় লেখচিত্রের ঢাল} = \frac{s_2-s_1}{t_2-t_1} = \text{বেগ } (v)$$

$$\text{বেগ–সময় লেখচিত্রের ঢাল} = \frac{v_2-v_1}{t_2-t_1} = \text{ত্বরণ } (a)$$
:::

| প্রতীক | অর্থ | একক (SI) |
|---|:---|---|
| $t_1,\ t_2$ | শুরুর ও শেষের সময় | $\mathrm{s}$ |
| $s_1,\ s_2$ | ঐ দুই সময়ে অতিক্রান্ত দূরত্ব | $\mathrm{m}$ |
| $v_1,\ v_2$ | ঐ দুই সময়ে বেগ | $\mathrm{m/s}$ |
| $v$ | বেগ (দূরত্ব–সময়ের ঢাল) | $\mathrm{m/s}$ |
| $a$ | ত্বরণ (বেগ–সময়ের ঢাল) | $\mathrm{m/s^2}$ |

এই অংশের সব বস্তু সরলরেখায় একই দিকে চলছে। তাই এখানে দূরত্ব ও সরণের মান সমান, এবং দূরত্ব–সময়ের ঢালকে সরাসরি বেগ বলা যায়।

::: tip এককই সূত্র মনে করিয়ে দেয়
ঢালের একক = উল্লম্ব অক্ষের একক ÷ অনুভূমিক অক্ষের একক। $\mathrm{m} \div \mathrm{s} = \mathrm{m/s}$ মানে বেগ; $\mathrm{m/s} \div \mathrm{s} = \mathrm{m/s^2}$ মানে ত্বরণ। কোন লেখচিত্রের ঢাল কী, ভুলে গেলে এককটা দেখে নাও।
:::

### লেখচিত্রের আকার দেখে গতি চেনা

::: fig চিত্র: স্থির, সমবেগ ও সমত্বরণের দূরত্ব–সময় (উপরে) এবং বেগ–সময় (নিচে) লেখচিত্র
<svg viewBox="0 0 520 316" width="520" class="anim">
<rect x="44" y="8" width="146" height="300" rx="8" class="fillC nostroke" style="opacity:.45"/>
<text x="116" y="28" class="bn b tC" text-anchor="middle">স্থির বস্তু</text>
<line x1="66" y1="130" x2="174" y2="130" class="axis arrow"/><line x1="66" y1="130" x2="66" y2="50" class="axis arrow"/><text x="118" y="148" class="bn small" text-anchor="middle">সময়</text>
<line x1="66" y1="88" x2="158" y2="88" class="sC thick draw s1" pathLength="1"/>
<text x="24" y="90" class="bn b" text-anchor="middle" transform="rotate(-90 24 90)">দূরত্ব</text>
<line x1="66" y1="262" x2="174" y2="262" class="axis arrow"/><line x1="66" y1="262" x2="66" y2="182" class="axis arrow"/><text x="118" y="280" class="bn small" text-anchor="middle">সময়</text>
<line x1="66" y1="262" x2="158" y2="262" class="sC thick draw s2" pathLength="1" style="stroke-width:4"/>
<text x="24" y="222" class="bn b" text-anchor="middle" transform="rotate(-90 24 222)">বেগ</text>
<rect x="202" y="8" width="146" height="300" rx="8" class="fillA nostroke" style="opacity:.45"/>
<text x="274" y="28" class="bn b tA" text-anchor="middle">সমবেগ</text>
<line x1="224" y1="130" x2="332" y2="130" class="axis arrow"/><line x1="224" y1="130" x2="224" y2="50" class="axis arrow"/><text x="276" y="148" class="bn small" text-anchor="middle">সময়</text>
<line x1="224" y1="130" x2="312" y2="62" class="sA thick draw s3" pathLength="1"/>
<line x1="224" y1="262" x2="332" y2="262" class="axis arrow"/><line x1="224" y1="262" x2="224" y2="182" class="axis arrow"/><text x="276" y="280" class="bn small" text-anchor="middle">সময়</text>
<line x1="224" y1="220" x2="316" y2="220" class="sA thick draw s4" pathLength="1"/>
<rect x="360" y="8" width="146" height="300" rx="8" class="fillB nostroke" style="opacity:.45"/>
<text x="432" y="28" class="bn b tB" text-anchor="middle">সমত্বরণ</text>
<line x1="382" y1="130" x2="490" y2="130" class="axis arrow"/><line x1="382" y1="130" x2="382" y2="50" class="axis arrow"/><text x="434" y="148" class="bn small" text-anchor="middle">সময়</text>
<path d="M382 130 L387.5 129.7 L393 128.9 L398.5 127.6 L404 125.8 L409.5 123.4 L415 120.4 L420.5 117 L426 113 L431.5 108.5 L437 103.4 L442.5 97.9 L448 91.8 L453.5 85.1 L459 77.9 L464.5 70.2 L470 62" class="sB thick draw s5" pathLength="1"/>
<line x1="382" y1="262" x2="490" y2="262" class="axis arrow"/><line x1="382" y1="262" x2="382" y2="182" class="axis arrow"/><text x="434" y="280" class="bn small" text-anchor="middle">সময়</text>
<line x1="382" y1="262" x2="470" y2="194" class="sB thick draw s6" pathLength="1"/>
<text x="116" y="298" class="bn small s2" text-anchor="middle">বেগ = 0</text>
<text x="274" y="298" class="bn small s4" text-anchor="middle">বেগ বদলায় না</text>
<text x="432" y="298" class="bn small s6" text-anchor="middle">বেগ সমহারে বাড়ে</text>
</svg>
:::

সমত্বরণের ছবিতে বস্তু স্থির অবস্থা থেকে যাত্রা করেছে, তাই বেগের রেখা মূলবিন্দু থেকে শুরু। আদি বেগ $u$ থাকলে রেখাটি বেগ-অক্ষের $u$ মান থেকে শুরু হতো, কিন্তু তখনও সরলরেখাই থাকত।

| গতি | দূরত্ব–সময় লেখচিত্র | বেগ–সময় লেখচিত্র | ত্বরণ–সময় লেখচিত্র |
|:---|:---|:---|:---|
| স্থির | অনুভূমিক রেখা | সময়-অক্ষে মিশে থাকে, $v=0$ | সময়-অক্ষে মিশে থাকে, $a=0$ |
| সমবেগ | হেলানো সরলরেখা | অনুভূমিক রেখা ($v$ ধ্রুব) | সময়-অক্ষে মিশে থাকে, $a=0$ |
| সমত্বরণ | ক্রমশ খাড়া হওয়া বক্ররেখা | উপরের দিকে ওঠা সরলরেখা | অনুভূমিক রেখা ($a$ ধ্রুব) |
| সমমন্দন | ক্রমশ কম খাড়া হওয়া বক্ররেখা | নিচের দিকে নামা সরলরেখা | সময়-অক্ষের নিচে অনুভূমিক রেখা |

::: compare দূরত্ব–সময় বনাম বেগ–সময় লেখচিত্র
| বৈশিষ্ট্য | দূরত্ব–সময় লেখচিত্র | বেগ–সময় লেখচিত্র |
|---|---|---|
| উল্লম্ব অক্ষে | দূরত্ব ($\mathrm{m}$) | বেগ ($\mathrm{m/s}$) |
| ঢাল থেকে পাই | বেগ | ত্বরণ |
| অনুভূমিক রেখার অর্থ | বস্তু স্থির | বস্তু সমবেগে চলছে |
| হেলানো সরলরেখার অর্থ | সমবেগ | সমত্বরণ বা সমমন্দন |
| স্থির অবস্থা থেকে সমত্বরণে | বক্ররেখা | মূলবিন্দুগামী সরলরেখা |
| সরাসরি পড়া যায় | কোনো মুহূর্তে কত দূরে | কোনো মুহূর্তে কত বেগ |
:::

::: warn অনুভূমিক রেখা মানেই “থেমে আছে” নয়
আগে **উল্লম্ব অক্ষের নাম** পড়ো। দূরত্ব–সময়ে অনুভূমিক রেখা মানে বস্তু স্থির। কিন্তু বেগ–সময়ে অনুভূমিক রেখা মানে বেগ একই আছে, অর্থাৎ বস্তুটি সমবেগে চলছে আর তার ত্বরণ শূন্য। শুধু রেখাটি সময়-অক্ষের সঙ্গে মিশে গেলে, অর্থাৎ $v=0$ হলে, বস্তুটি স্থির।
:::

### আদর্শ পরিবেশ ও air track

গতির সমীকরণ বা লেখচিত্র নিয়ে হিসাব করার সময় আমরা একটি **আদর্শ পরিবেশ** ধরে নিই: কোনো ঘর্ষণ নেই এবং চলার সময় বস্তুর শক্তি অন্য কোনোভাবে ক্ষয় হচ্ছে না। বাস্তবে ঘর্ষণ থাকেই। এ কারণে দূরত্ব, বেগ বা ত্বরণের সত্যিকার নিখুঁত উপাত্ত জোগাড় করা সহজ নয়।

::: concept ক্যারম বোর্ডে পাউডার
ক্যারম বোর্ডে পাউডার ছিটালে ঘর্ষণ কমে, গুটি অনেক দূর পিছলে যায়। এবার ভাবো, গুটিটি যদি বোর্ড ছুঁয়েই না থাকে, বাতাসে ভেসে থাকে! তখন ঘর্ষণ প্রায় থাকবেই না। air track ঠিক এই কাজটাই করে।
:::

::: fig চিত্র: air track-এর সরল গঠন; বাতাসের পাতলা আস্তরণে বস্তুটি রেল না ছুঁয়ে ভাসে (আস্তরণটি বোঝার জন্য মোটা করে আঁকা)
<svg viewBox="0 0 520 256" width="500" class="anim">
<rect x="70" y="170" width="400" height="46" rx="4" class="fillGray sG"/>
<text x="270" y="199" class="bn" text-anchor="middle">ফাঁপা রেল, ভেতরে চাপযুক্ত বাতাস</text>
<rect x="90" y="216" width="14" height="30" rx="0" class="fillGray sG"/><rect x="436" y="216" width="14" height="30" rx="0" class="fillGray sG"/><line x1="60" y1="246" x2="480" y2="246" class="thick sN"/>
<rect x="8" y="176" width="42" height="34" rx="5" class="fillA sA"/><line x1="50" y1="193" x2="68" y2="193" class="arrow sA s1"/>
<text x="8" y="232" class="bn tA" text-anchor="start">ব্লোয়ার</text>
<line x1="84" y1="168" x2="84" y2="157" class="arrow sA thin s2"/><line x1="103" y1="168" x2="103" y2="157" class="arrow sA thin s2"/><line x1="122" y1="168" x2="122" y2="157" class="arrow sA thin s2"/><line x1="141" y1="168" x2="141" y2="157" class="arrow sA thin s2"/><line x1="160" y1="168" x2="160" y2="157" class="arrow sA thin s2"/><line x1="179" y1="168" x2="179" y2="157" class="arrow sA thin s2"/><line x1="198" y1="168" x2="198" y2="157" class="arrow sA thin s2"/><line x1="217" y1="168" x2="217" y2="157" class="arrow sA thin s2"/><line x1="236" y1="168" x2="236" y2="157" class="arrow sA thin s2"/><line x1="255" y1="168" x2="255" y2="157" class="arrow sA thin s2"/><line x1="274" y1="168" x2="274" y2="157" class="arrow sA thin s2"/><line x1="293" y1="168" x2="293" y2="157" class="arrow sA thin s2"/><line x1="312" y1="168" x2="312" y2="157" class="arrow sA thin s2"/><line x1="331" y1="168" x2="331" y2="157" class="arrow sA thin s2"/><line x1="350" y1="168" x2="350" y2="157" class="arrow sA thin s2"/><line x1="369" y1="168" x2="369" y2="157" class="arrow sA thin s2"/><line x1="388" y1="168" x2="388" y2="157" class="arrow sA thin s2"/><line x1="407" y1="168" x2="407" y2="157" class="arrow sA thin s2"/><line x1="426" y1="168" x2="426" y2="157" class="arrow sA thin s2"/><line x1="445" y1="168" x2="445" y2="157" class="arrow sA thin s2"/><line x1="464" y1="168" x2="464" y2="157" class="arrow sA thin s2"/>
<circle cx="84" cy="170" r="1.8" class="dot"/><circle cx="103" cy="170" r="1.8" class="dot"/><circle cx="122" cy="170" r="1.8" class="dot"/><circle cx="141" cy="170" r="1.8" class="dot"/><circle cx="160" cy="170" r="1.8" class="dot"/><circle cx="179" cy="170" r="1.8" class="dot"/><circle cx="198" cy="170" r="1.8" class="dot"/><circle cx="217" cy="170" r="1.8" class="dot"/><circle cx="236" cy="170" r="1.8" class="dot"/><circle cx="255" cy="170" r="1.8" class="dot"/><circle cx="274" cy="170" r="1.8" class="dot"/><circle cx="293" cy="170" r="1.8" class="dot"/><circle cx="312" cy="170" r="1.8" class="dot"/><circle cx="331" cy="170" r="1.8" class="dot"/><circle cx="350" cy="170" r="1.8" class="dot"/><circle cx="369" cy="170" r="1.8" class="dot"/><circle cx="388" cy="170" r="1.8" class="dot"/><circle cx="407" cy="170" r="1.8" class="dot"/><circle cx="426" cy="170" r="1.8" class="dot"/><circle cx="445" cy="170" r="1.8" class="dot"/><circle cx="464" cy="170" r="1.8" class="dot"/>
<g><animateTransform attributeName="transform" type="translate" values="-80 0;140 0;-80 0" dur="7s" repeatCount="indefinite"/><path d="M190 152 h70 v-26 h-70 z" class="fillB sB s3"/><rect x="222" y="100" width="6" height="26" rx="0" class="fillRed sR s3"/></g>
<line x1="300" y1="132" x2="350" y2="132" class="arrow sB s4"/><text x="325" y="122" class="bn tB s4" text-anchor="middle">গতি</text>
<path d="M140 169 V84 H160 V169" class="sD thick s5" style="fill:none"/><circle cx="150" cy="84" r="4" class="fillGold s5"/>
<path d="M380 169 V84 H400 V169" class="sD thick s5" style="fill:none"/><circle cx="390" cy="84" r="4" class="fillGold s5"/>
<line x1="150" y1="78" x2="205" y2="48" class="lead s5"/><line x1="390" y1="78" x2="320" y2="48" class="lead s5"/>
<text x="262" y="38" class="bn tD s5" text-anchor="middle">ইলেকট্রনিক সংকেতে সময় মাপা</text>
<text x="20" y="142" class="bn tA s2" text-anchor="start">বাতাসের</text><text x="20" y="158" class="bn tA s2" text-anchor="start">আস্তরণ</text><line x1="74" y1="152" x2="86" y2="160" class="lead s2"/>
<text x="268" y="92" class="bn tB s3" text-anchor="middle">ভাসমান বস্তু</text><line x1="262" y1="97" x2="250" y2="130" class="lead s3"/>
</svg>
:::

::: cards air track-এর কোন অংশের কী কাজ
- **ব্লোয়ার ও ফাঁপা রেল**
  রেলের ভেতরে বাতাস ঢোকানো হয়, আর তা উপরের সারি সারি ছোট ছিদ্র দিয়ে বেরিয়ে আসে।
- **বাতাসের আস্তরণ**
  রেল ও বস্তুর মাঝে পাতলা স্তর তৈরি করে; দুটির ছোঁয়া লাগে না।
- **ভাসমান বস্তু**
  প্রায় ঘর্ষণবিহীন অবস্থায় রেল বরাবর চলে।
- **বৈদ্যুতিক স্পার্ক বা ইলেকট্রনিক সংকেত**
  কোন সময়ে বস্তু কোন অবস্থানে আছে, তা মাপতে সাহায্য করে।
:::

রোজকার জীবনে এমন যন্ত্র হাতের কাছে থাকে না। তাই পাঠ্যবইয়ে ধরে নেওয়া হয়েছে যে আদর্শ পরিবেশে দুই সেট উপাত্ত পাওয়া গেছে। এবার সেই উপাত্ত নিয়েই কাজ।
