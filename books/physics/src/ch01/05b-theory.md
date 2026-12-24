### হিসাব করা রাশিতে ত্রুটি: ক্ষেত্রফল ও আয়তন

ক্ষেত্রফল বা আয়তন আমরা সরাসরি মাপি না, দৈর্ঘ্য মেপে গুণ করে পাই। দৈর্ঘ্যে ত্রুটি থাকলে গুণফলেও তা চলে আসে, এবং **আরও বড় হয়ে** আসে। হিসাবের ধাপগুলো সব সময় একই।

::: steps ত্রুটি হিসাবের ধাপ
1. **মাপা মান বের করো:** মাপা দৈর্ঘ্যগুলো দিয়ে ক্ষেত্রফল বা আয়তন হিসাব করো।
2. **সীমা ঠিক করো:** প্রতিটি দৈর্ঘ্যের সবচেয়ে কম ও সবচেয়ে বেশি মান লেখো।
3. **সর্বনিম্ন ও সর্বোচ্চ ফল বের করো:** সব কম মান গুণ করো; আলাদা করে সব বেশি মান গুণ করো।
4. **চূড়ান্ত ত্রুটি নাও:** মাপা মান থেকে দুই দিকের পার্থক্য বের করে **বড়টি** নাও।
5. **আপেক্ষিক ত্রুটি বের করো:** চূড়ান্ত ত্রুটিকে মাপা মান দিয়ে ভাগ করো, শতকরার জন্য $100\%$ দিয়ে গুণ করো।
:::

::: example উদাহরণ ২ (পাঠ্যবই পৃষ্ঠা ২৭-২৮)
বর্গাকৃতি একটি বইয়ের দৈর্ঘ্য মেপে পাওয়া গেল $10\,\mathrm{cm}$। মাপে আপেক্ষিক ত্রুটি $10\%$ হলে ক্ষেত্রফলে আপেক্ষিক ত্রুটি কত?

::: sol
**দেওয়া আছে:** দৈর্ঘ্য $=10\,\mathrm{cm}$; দৈর্ঘ্যে আপেক্ষিক ত্রুটি $=10\%$

**নির্ণেয়:** ক্ষেত্রফলে আপেক্ষিক ত্রুটি

**সূত্র:** বর্গের ক্ষেত্রফল $=(\text{দৈর্ঘ্য})^2$; আপেক্ষিক ত্রুটি $=\dfrac{\text{চূড়ান্ত ত্রুটি}}{\text{মাপা মান}}$

**হিসাব:** দৈর্ঘ্যে চূড়ান্ত ত্রুটি $=10\,\mathrm{cm}$ এর $10\% = 1\,\mathrm{cm}$। তাই দৈর্ঘ্য $9\,\mathrm{cm}$ থেকে $11\,\mathrm{cm}$ এর মধ্যে।

$$\begin{aligned}
\text{মাপা ক্ষেত্রফল} &= 10\times10 = 100\,\mathrm{cm^2}\\
\text{সবচেয়ে কম} &= 9\times9 = 81\,\mathrm{cm^2}\\
\text{সবচেয়ে বেশি} &= 11\times11 = 121\,\mathrm{cm^2}
\end{aligned}$$

::: fig চিত্র: একই কোণ থেকে আঁকা 9 cm, 10 cm ও 11 cm বাহুর বর্গ
<svg viewBox="0 0 470 286" width="470" class="anim">
<rect x="50" y="40" width="198" height="198" class="fillR sR s3"/>
<rect x="50" y="58" width="180" height="180" class="fillA sA s1"/>
<rect x="50" y="76" width="162" height="162" class="fillC sC s2"/>
<circle cx="203" cy="200" r="2.5" class="dot s2"/>
<line x1="203" y1="200" x2="296" y2="200" class="lead s2"/>
<text x="302" y="196" class="bn b s2" text-anchor="start">সবচেয়ে ছোট</text>
<text x="302" y="215" class="num s2" text-anchor="start">9 × 9 = 81 cm²</text>
<line x1="212" y1="238" x2="212" y2="244" class="thin s2"/>
<text x="212" y="258" class="num s2" text-anchor="middle">9</text>
<circle cx="221" cy="130" r="2.5" class="dot s1"/>
<line x1="221" y1="130" x2="296" y2="130" class="lead s1"/>
<text x="302" y="126" class="bn b s1" text-anchor="start">মাপা মান</text>
<text x="302" y="145" class="num s1" text-anchor="start">10 × 10 = 100 cm²</text>
<line x1="230" y1="238" x2="230" y2="244" class="thin s1"/>
<text x="230" y="258" class="num s1" text-anchor="middle">10</text>
<circle cx="239" cy="60" r="2.5" class="dot s3"/>
<line x1="239" y1="60" x2="296" y2="60" class="lead s3"/>
<text x="302" y="56" class="bn b s3" text-anchor="start">সবচেয়ে বড়</text>
<text x="302" y="75" class="num s3" text-anchor="start">11 × 11 = 121 cm²</text>
<line x1="248" y1="238" x2="248" y2="244" class="thin s3"/>
<text x="248" y="258" class="num s3" text-anchor="middle">11</text>
<text x="140" y="276" class="bn" text-anchor="middle">বাহুর দৈর্ঘ্য (cm)</text>
</svg>
:::

দুই দিকের পার্থক্য:

$$\begin{aligned}
\lvert 100-81\rvert &= 19\,\mathrm{cm^2}\\
\lvert 121-100\rvert &= 21\,\mathrm{cm^2}
\end{aligned}$$

::: fig চিত্র: দুই পার্থক্যের মধ্যে বড়টিই চূড়ান্ত ত্রুটি
<svg viewBox="0 0 520 128" width="520" class="anim">
<line x1="20" y1="70" x2="500" y2="70" class="axis"/>
<line x1="69.2" y1="60" x2="69.2" y2="80" class="thick"/>
<text x="69.2" y="98" class="num b" text-anchor="middle">81</text>
<text x="69.2" y="118" class="bn tC" text-anchor="middle">সর্বনিম্ন</text>
<line x1="251.6" y1="60" x2="251.6" y2="80" class="thick"/>
<text x="251.6" y="98" class="num b" text-anchor="middle">100</text>
<text x="251.6" y="118" class="bn tA" text-anchor="middle">মাপা</text>
<line x1="453.2" y1="60" x2="453.2" y2="80" class="thick"/>
<text x="453.2" y="98" class="num b" text-anchor="middle">121</text>
<text x="453.2" y="118" class="bn tB" text-anchor="middle">সর্বোচ্চ</text>
<line x1="248.6" y1="44" x2="69.2" y2="44" class="arrow s1"/>
<line x1="254.6" y1="44" x2="453.2" y2="44" class="arrow hl s2"/>
<text x="160.4" y="32" class="bn s1" text-anchor="middle">পার্থক্য 19 cm²</text>
<text x="352.4" y="32" class="bn b s2" text-anchor="middle">পার্থক্য 21 cm² (বড়টি নাও)</text>
<text x="508" y="58" class="num" text-anchor="end">cm²</text>
</svg>
:::

পার্থক্য দুটি সমান নয়, তাই বড়টি নিই। চূড়ান্ত ত্রুটি $=21\,\mathrm{cm^2}$।

$$\text{আপেক্ষিক ত্রুটি} = \frac{21\,\mathrm{cm^2}}{100\,\mathrm{cm^2}} = 0.21 = 21\%$$

**উত্তর:** ক্ষেত্রফলে আপেক্ষিক ত্রুটি $21\%$।
:::
:::

### ক্ষেত্রফলে প্রায় দ্বিগুণ, আয়তনে প্রায় তিন গুণ

দৈর্ঘ্যে ত্রুটি ছিল $10\%$, ক্ষেত্রফলে হলো $21\%$, মানে প্রায় দ্বিগুণ। কারণটি ছবিতে দেখো: বর্গের প্রতি বাহু $1\,\mathrm{cm}$ বাড়লে **দুই দিকে দুটি ফালি** যোগ হয়, আর কোণে ছোট্ট একটি টুকরো।

::: fig চিত্র: 10 cm বর্গ বেড়ে 11 cm হলে ঠিক কোন অংশগুলো যোগ হয়
<svg viewBox="0 0 510 256" width="510" class="anim">
<rect x="50" y="52" width="160" height="160" class="fillA sA s1"/>
<rect x="210" y="52" width="16" height="160" class="fillB sB s2"/>
<rect x="50" y="36" width="160" height="16" class="fillB sB s2"/>
<rect x="210" y="36" width="16" height="16" class="fillRed sR s3"/>
<text x="130" y="128" class="num s1" text-anchor="middle">10 × 10</text>
<text x="130" y="148" class="num b s1" text-anchor="middle">100 cm²</text>
<text x="130" y="230" class="num s1" text-anchor="middle">10 cm</text>
<text x="218" y="246" class="num s2" text-anchor="middle">1 cm</text>
<line x1="218" y1="234" x2="218" y2="216" class="lead s2"/>
<line x1="218" y1="44" x2="272" y2="44" class="lead s3"/>
<text x="278" y="49" class="bn s3" text-anchor="start">কোণের টুকরো 1 × 1 = 1 cm²</text>
<line x1="170" y1="44" x2="170" y2="20" class="lead s2"/>
<line x1="170" y1="20" x2="272" y2="20" class="lead s2"/>
<text x="278" y="25" class="bn s2" text-anchor="start">উপরের ফালি 10 × 1 = 10 cm²</text>
<line x1="218" y1="120" x2="272" y2="120" class="lead s2"/>
<text x="278" y="125" class="bn s2" text-anchor="start">পাশের ফালি 10 × 1 = 10 cm²</text>
<rect x="278" y="160" width="212" height="52" class="fillY sG s4" rx="8"/>
<text x="384" y="181" class="bn b s4" text-anchor="middle">বাড়তি 10 + 10 + 1 = 21 cm²</text>
<text x="384" y="201" class="bn s4" text-anchor="middle">দুই ফালি, তাই প্রায় দ্বিগুণ</text>
</svg>
:::

ঘনকের বেলায় লম্বা, চওড়া ও উঁচু, এই তিন দিকেই ফালি যোগ হয়। তাই আয়তনে ত্রুটি প্রায় তিন গুণ। পাঠ্যবই এটি তোমাকেই দেখাতে বলেছে; নিচে করে দেওয়া হলো।

::: example দেখাও: আয়তনে ত্রুটি প্রায় তিন গুণ (পাঠ্যবই পৃষ্ঠা ২৮)
একটি ঘনকের বাহু $10\,\mathrm{cm}$, মাপে আপেক্ষিক ত্রুটি $10\%$। আয়তনে আপেক্ষিক ত্রুটি বের করো।

::: sol
**দেওয়া আছে:** বাহু $=10\,\mathrm{cm}$, সীমা $9\,\mathrm{cm}$ থেকে $11\,\mathrm{cm}$

**সূত্র:** ঘনকের আয়তন $=(\text{বাহু})^3$

$$\begin{aligned}
\text{মাপা আয়তন} &= 10^3 = 1000\,\mathrm{cm^3}\\
\text{সবচেয়ে কম} &= 9^3 = 729\,\mathrm{cm^3}\\
\text{সবচেয়ে বেশি} &= 11^3 = 1331\,\mathrm{cm^3}\\
\lvert 1000-729\rvert &= 271\,\mathrm{cm^3}\\
\lvert 1331-1000\rvert &= 331\,\mathrm{cm^3}
\end{aligned}$$

বড়টি নিলে চূড়ান্ত ত্রুটি $331\,\mathrm{cm^3}$।

$$\text{আপেক্ষিক ত্রুটি} = \frac{331}{1000}\times100\% = 33.1\%$$

**উত্তর:** $33.1\%$, যা $10\%$ এর প্রায় তিন গুণ। (দেখানো হলো)
:::
:::

::: fig চিত্র: দৈর্ঘ্যে 10% ত্রুটি হলে ক্ষেত্রফল ও আয়তনে কত
<svg viewBox="0 0 460 232" width="430" class="anim">
<line x1="70" y1="200" x2="440" y2="200" class=""/>
<line x1="70" y1="200" x2="70" y2="20" class="axis"/>
<line x1="65" y1="200" x2="70" y2="200" class="thin"/>
<text x="60" y="205" class="num" text-anchor="end">0</text>
<line x1="65" y1="150" x2="70" y2="150" class="thin"/>
<text x="60" y="155" class="num" text-anchor="end">10</text>
<line x1="65" y1="100" x2="70" y2="100" class="thin"/>
<text x="60" y="105" class="num" text-anchor="end">20</text>
<line x1="65" y1="50" x2="70" y2="50" class="thin"/>
<text x="60" y="55" class="num" text-anchor="end">30</text>
<line x1="70" y1="150" x2="440" y2="150" class="grid"/>
<line x1="70" y1="100" x2="440" y2="100" class="grid"/>
<line x1="70" y1="50" x2="440" y2="50" class="grid"/>
<rect x="110" y="150" width="64" height="50" class="fillA sA s1"/>
<text x="142" y="142" class="num b s1" text-anchor="middle">10%</text>
<text x="142" y="220" class="bn s1" text-anchor="middle">দৈর্ঘ্য</text>
<rect x="225" y="95" width="64" height="105" class="fillB sB s2"/>
<text x="257" y="87" class="num b s2" text-anchor="middle">21%</text>
<text x="257" y="220" class="bn s2" text-anchor="middle">ক্ষেত্রফল</text>
<rect x="340" y="34.5" width="64" height="165.5" class="fillC sC s3"/>
<text x="372" y="26.5" class="num b s3" text-anchor="middle">33.1%</text>
<text x="372" y="220" class="bn s3" text-anchor="middle">আয়তন</text>
<text x="80" y="16" class="bn" text-anchor="start">আপেক্ষিক ত্রুটি (%)</text>
</svg>
:::

**‘প্রায়’ কেন?** দৈর্ঘ্যের আপেক্ষিক ত্রুটি $x$ হলে সবচেয়ে বড় দৈর্ঘ্য মাপা মানের $(1+x)$ গুণ। তাই

$$\begin{aligned}
\text{ক্ষেত্রফলে আপেক্ষিক ত্রুটি} &= (1+x)^2-1 = 2x+x^2\\
\text{আয়তনে আপেক্ষিক ত্রুটি} &= (1+x)^3-1 = 3x+3x^2+x^3
\end{aligned}$$

$x$ ছোট হলে $x^2$ ও $x^3$ খুবই ছোট, তখন থাকে শুধু $2x$ ও $3x$। ত্রুটি যত কম, ‘দ্বিগুণ’ ও ‘তিন গুণ’ কথা দুটি তত নিখুঁত:

| দৈর্ঘ্যে ত্রুটি | ক্ষেত্রফলে ত্রুটি | আয়তনে ত্রুটি |
|---|---|---|
| $10\%$ | $21\%$ | $33.1\%$ |
| $5\%$ | $10.25\%$ | $15.76\%$ |
| $1\%$ | $2.01\%$ | $3.03\%$ |

::: example উদাহরণ ৩ (পাঠ্যবই পৃষ্ঠা ২৮)
শুধু cm দাগ দেওয়া রুলারে একটি বাক্সের দৈর্ঘ্য, প্রস্থ ও উচ্চতা পাওয়া গেল $10\,\mathrm{cm}$, $5\,\mathrm{cm}$ ও $4\,\mathrm{cm}$। মাপে (আয়তনে) কত শতাংশ ত্রুটি আছে?

::: sol
**দেওয়া আছে:** রুলারের ক্ষুদ্রতম ঘর $1\,\mathrm{cm}$, তাই প্রতিটি মাপে ত্রুটি $\pm0.5\,\mathrm{cm}$

| মাপ | মান | সবচেয়ে কম | সবচেয়ে বেশি |
|---|---|---|---|
| দৈর্ঘ্য | $10\pm0.5\,\mathrm{cm}$ | $9.5\,\mathrm{cm}$ | $10.5\,\mathrm{cm}$ |
| প্রস্থ | $5\pm0.5\,\mathrm{cm}$ | $4.5\,\mathrm{cm}$ | $5.5\,\mathrm{cm}$ |
| উচ্চতা | $4\pm0.5\,\mathrm{cm}$ | $3.5\,\mathrm{cm}$ | $4.5\,\mathrm{cm}$ |

**নির্ণেয়:** আয়তনের আপেক্ষিক ত্রুটি (শতকরা)

**সূত্র:** আয়তন $V=$ দৈর্ঘ্য $\times$ প্রস্থ $\times$ উচ্চতা

$$\begin{aligned}
\text{মাপা আয়তন} &= 10\times5\times4 = 200\,\mathrm{cm^3}\\
\text{সবচেয়ে ছোট} &= 9.5\times4.5\times3.5 = 149.625\,\mathrm{cm^3}\\
\text{সবচেয়ে বড়} &= 10.5\times5.5\times4.5 = 259.875\,\mathrm{cm^3}
\end{aligned}$$

অর্থাৎ $149.625\,\mathrm{cm^3} < V < 259.875\,\mathrm{cm^3}$।

::: fig চিত্র: সবচেয়ে ছোট, মাপা ও সবচেয়ে বড় বাক্স (একই স্কেলে আঁকা, মাপ cm-এ)
<svg viewBox="0 0 520 204" width="520" class="anim">
<polygon points="22,78 43.6,56.4 157.6,56.4 136,78" class="fillC sC s2"/>
<polygon points="136,78 157.6,56.4 157.6,98.4 136,120" class="fillC sC s2"/>
<rect x="22" y="78" width="114" height="42" class="fillC sC s2"/>
<text x="89.8" y="24" class="bn b s2" text-anchor="middle">সবচেয়ে ছোট</text>
<text x="89.8" y="144" class="num s2" text-anchor="middle">9.5 × 4.5 × 3.5</text>
<text x="89.8" y="166" class="num b s2" text-anchor="middle">149.625 cm³</text>
<polygon points="188,72 212,48 332,48 308,72" class="fillA sA s1"/>
<polygon points="308,72 332,48 332,96 308,120" class="fillA sA s1"/>
<rect x="188" y="72" width="120" height="48" class="fillA sA s1"/>
<text x="260" y="24" class="bn b s1" text-anchor="middle">মাপা বাক্স</text>
<text x="260" y="144" class="num s1" text-anchor="middle">10 × 5 × 4</text>
<text x="260" y="166" class="num b s1" text-anchor="middle">200 cm³</text>
<polygon points="358,66 384.4,39.6 510.4,39.6 484,66" class="fillB sB s3"/>
<polygon points="484,66 510.4,39.6 510.4,93.6 484,120" class="fillB sB s3"/>
<rect x="358" y="66" width="126" height="54" class="fillB sB s3"/>
<text x="434.2" y="24" class="bn b s3" text-anchor="middle">সবচেয়ে বড়</text>
<text x="434.2" y="144" class="num s3" text-anchor="middle">10.5 × 5.5 × 4.5</text>
<text x="434.2" y="166" class="num b s3" text-anchor="middle">259.875 cm³</text>
<text x="260" y="192" class="bn s4" text-anchor="middle">কম 50.375 cm³  ←  মাপা মান থেকে  →  বেশি 59.875 cm³</text>
</svg>
:::

$$\begin{aligned}
200-149.625 &= 50.375\,\mathrm{cm^3}\\
259.875-200 &= 59.875\,\mathrm{cm^3}
\end{aligned}$$

বড়টি নিলে চূড়ান্ত ত্রুটি $=59.875\,\mathrm{cm^3}$।

$$\text{আপেক্ষিক ত্রুটি} = \frac{59.875}{200}\times100\% = 29.9375\% \cong 30\%$$

**উত্তর:** প্রায় $30\%$।
:::
:::

::: fig চিত্র: ত্রুটি হিসাবের প্রবাহচিত্র
<svg viewBox="0 0 520 312" width="520" class="anim">
<text x="125" y="18" class="bn b" text-anchor="middle">কী বের করবে</text>
<text x="385" y="18" class="bn b" text-anchor="middle">উদাহরণ ৩-এর হিসাব</text>
<rect x="15" y="30" width="220" height="38" class="fillA sA s1" rx="8"/>
<text x="125" y="54" class="bn b s1" text-anchor="middle">মাপা মান</text>
<rect x="265" y="30" width="240" height="38" class="fillW sA s1" rx="8"/>
<text x="385" y="54" class="bn s1" text-anchor="middle">10 × 5 × 4 = 200 cm³</text>
<line x1="235" y1="49" x2="265" y2="49" class="dash thin s1"/>
<rect x="15" y="88" width="220" height="38" class="fillC sC s2" rx="8"/>
<text x="125" y="112" class="bn b s2" text-anchor="middle">সর্বনিম্ন ও সর্বোচ্চ মান</text>
<rect x="265" y="88" width="240" height="38" class="fillW sC s2" rx="8"/>
<text x="385" y="112" class="bn s2" text-anchor="middle">149.625 ও 259.875 cm³</text>
<line x1="235" y1="107" x2="265" y2="107" class="dash thin s2"/>
<line x1="125" y1="68" x2="125" y2="86" class="arrow s2"/>
<rect x="15" y="146" width="220" height="38" class="fillB sB s3" rx="8"/>
<text x="125" y="170" class="bn b s3" text-anchor="middle">চূড়ান্ত ত্রুটি (বড় পার্থক্য)</text>
<rect x="265" y="146" width="240" height="38" class="fillW sB s3" rx="8"/>
<text x="385" y="170" class="bn s3" text-anchor="middle">259.875 − 200 = 59.875 cm³</text>
<line x1="235" y1="165" x2="265" y2="165" class="dash thin s3"/>
<line x1="125" y1="126" x2="125" y2="144" class="arrow s3"/>
<rect x="15" y="204" width="220" height="38" class="fillD sD s4" rx="8"/>
<text x="125" y="228" class="bn b s4" text-anchor="middle">আপেক্ষিক ত্রুটি</text>
<rect x="265" y="204" width="240" height="38" class="fillW sD s4" rx="8"/>
<text x="385" y="228" class="bn s4" text-anchor="middle">59.875 ÷ 200 = 0.299375</text>
<line x1="235" y1="223" x2="265" y2="223" class="dash thin s4"/>
<line x1="125" y1="184" x2="125" y2="202" class="arrow s4"/>
<rect x="15" y="262" width="220" height="38" class="fillR sR s5" rx="8"/>
<text x="125" y="286" class="bn b s5" text-anchor="middle">শতকরা ত্রুটি</text>
<rect x="265" y="262" width="240" height="38" class="fillW sR s5" rx="8"/>
<text x="385" y="286" class="bn s5" text-anchor="middle">0.299375 × 100% ≅ 30%</text>
<line x1="235" y1="281" x2="265" y2="281" class="dash thin s5"/>
<line x1="125" y1="242" x2="125" y2="260" class="arrow s5"/>
</svg>
:::

::: tip উত্তর ঠিক আছে কি না, দ্রুত যাচাই
গুণ করে পাওয়া রাশির আপেক্ষিক ত্রুটি মোটামুটি আলাদা আলাদা আপেক্ষিক ত্রুটির **যোগফলের** কাছাকাছি হয়। উদাহরণ ৩-এ $\dfrac{0.5}{10}+\dfrac{0.5}{5}+\dfrac{0.5}{4}=5\%+10\%+12.5\%=27.5\%$, আসল হিসাব $29.94\%$। এটি শুধু যাচাইয়ের জন্য; পরীক্ষায় পুরো হিসাব দেখাও।
:::

::: warn
- দুই পার্থক্যের **ছোটটি** (উদাহরণ ২-এ $19$, উদাহরণ ৩-এ $50.375$) নেওয়া যাবে না।
- ভাগ দেবে **মাপা মান** দিয়ে, সর্বোচ্চ বা সর্বনিম্ন মান দিয়ে নয়।
- $\pm0.5\,\mathrm{cm}$ ত্রুটি প্রতিটি বাহুতে আলাদা করে ধরতে হবে, শেষ আয়তনে একবার নয়।
:::

::: example বাড়তি উদাহরণ ২: কার্ডের ক্ষেত্রফল
cm দাগের রুলারে একটি আয়তাকার কার্ডের দৈর্ঘ্য $12\,\mathrm{cm}$ ও প্রস্থ $8\,\mathrm{cm}$ পাওয়া গেল। ক্ষেত্রফলের চূড়ান্ত ও আপেক্ষিক ত্রুটি কত?

::: sol
**দেওয়া আছে:** দৈর্ঘ্য $12\pm0.5\,\mathrm{cm}$, প্রস্থ $8\pm0.5\,\mathrm{cm}$

**সূত্র:** ক্ষেত্রফল $=$ দৈর্ঘ্য $\times$ প্রস্থ

$$\begin{aligned}
\text{মাপা ক্ষেত্রফল} &= 12\times8 = 96\,\mathrm{cm^2}\\
\text{সবচেয়ে কম} &= 11.5\times7.5 = 86.25\,\mathrm{cm^2}\\
\text{সবচেয়ে বেশি} &= 12.5\times8.5 = 106.25\,\mathrm{cm^2}\\
96-86.25 &= 9.75\,\mathrm{cm^2}\\
106.25-96 &= 10.25\,\mathrm{cm^2}
\end{aligned}$$

$$\text{আপেক্ষিক ত্রুটি} = \frac{10.25}{96}\times100\% \approx 10.68\%$$

**উত্তর:** চূড়ান্ত ত্রুটি $10.25\,\mathrm{cm^2}$, আপেক্ষিক ত্রুটি প্রায় $10.68\%$।
:::
:::

### নির্ভুলতা বজায় রাখার কৌশল

ত্রুটি শূন্য করা যায় না, কিন্তু অনেক কমানো যায়।

::: cards মাপ আরও নির্ভুল করার উপায়
- **সূক্ষ্ম যন্ত্র বেছে নাও**
  ছোট দৈর্ঘ্যে সাধারণ স্কেলের বদলে স্লাইড ক্যালিপার্স বা স্ক্রু-গেইজ।
- **একাধিকবার মাপো**
  কয়েকটি পাঠের গড় নাও; কোনো পাঠ বেখাপ্পা হলে আবার মেপে দেখো।
- **চোখ সোজা রাখো**
  দাগের ঠিক উপর থেকে লম্বভাবে তাকিয়ে পাঠ নাও।
- **শূন্য মিলিয়ে নাও**
  মাপার আগে দেখো যন্ত্র শূন্য দেখায় কি না এবং বস্তুর প্রান্ত শূন্য দাগে আছে কি না।
- **অনিশ্চয়তা লেখো**
  ফলাফলের সাথে $\pm$ মান ও একক দুটোই জানাও।
:::

::: fig চিত্র: বস্তুর প্রান্ত ঠিক 4 দাগের উপরে, কিন্তু স্কেল থেকে একটু উঁচুতে; বাঁকা চোখে তাকালে পাঠ বদলে যায়
<svg viewBox="0 0 480 222" width="480" class="anim">
<rect x="18.6667" y="170" width="389.333" height="42" class="fillY sG" rx="3"/>
<line x1="26.6667" y1="170" x2="26.6667" y2="186" class=""/>
<text x="26.6667" y="204" class="num" text-anchor="middle">0</text>
<line x1="80" y1="170" x2="80" y2="186" class=""/>
<text x="80" y="204" class="num" text-anchor="middle">1</text>
<line x1="133.333" y1="170" x2="133.333" y2="186" class=""/>
<text x="133.333" y="204" class="num" text-anchor="middle">2</text>
<line x1="186.667" y1="170" x2="186.667" y2="186" class=""/>
<text x="186.667" y="204" class="num" text-anchor="middle">3</text>
<line x1="240" y1="170" x2="240" y2="186" class=""/>
<text x="240" y="204" class="num" text-anchor="middle">4</text>
<line x1="293.333" y1="170" x2="293.333" y2="186" class=""/>
<text x="293.333" y="204" class="num" text-anchor="middle">5</text>
<line x1="346.667" y1="170" x2="346.667" y2="186" class=""/>
<text x="346.667" y="204" class="num" text-anchor="middle">6</text>
<line x1="400" y1="170" x2="400" y2="186" class=""/>
<text x="400" y="204" class="num" text-anchor="middle">7</text>
<rect x="26.6667" y="134" width="213.333" height="6" class="fillN sN"/>
<text x="70" y="125" class="bn" text-anchor="middle">বস্তু</text>
<line x1="240" y1="52" x2="240" y2="170" class="s1" style="stroke:#2e8b57"/>
<path d="M222 40 Q240 24 258 40 Q240 56 222 40 Z" class="fillW s1"/>
<circle cx="240" cy="41" r="6" class="fillBlue s1"/>
<text x="240" y="18" class="bn b s1" text-anchor="middle">ঠিক উপরে: 4</text>
<line x1="118.5" y1="52" x2="293.333" y2="170" class="s2 dash" style="stroke:#c0392b"/>
<path d="M100.5 40 Q118.5 24 136.5 40 Q118.5 56 100.5 40 Z" class="fillW s2"/>
<circle cx="118.5" cy="41" r="6" class="fillBlue s2"/>
<text x="118.5" y="18" class="bn b s2" text-anchor="middle">বাঁ থেকে: 5</text>
<line x1="396.4" y1="52" x2="186.667" y2="170" class="s3 dash" style="stroke:#c0392b"/>
<path d="M378.4 40 Q396.4 24 414.4 40 Q396.4 56 378.4 40 Z" class="fillW s3"/>
<circle cx="396.4" cy="41" r="6" class="fillBlue s3"/>
<text x="396.4" y="18" class="bn b s3" text-anchor="middle">ডান থেকে: 3</text>
</svg>
:::

::: tip মনে রাখার সূত্র: ‘সূ-বার-চোখ-শূন্য’
**সূ**ক্ষ্ম যন্ত্র, **বার**বার মাপা, **চোখ** সোজা, **শূন্য** মিলিয়ে নেওয়া।
:::
