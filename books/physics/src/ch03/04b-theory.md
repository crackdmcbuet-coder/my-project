### সূত্রটি কোথায় খাটে, কীভাবে কাজে লাগে

দ্বিতীয় সূত্র শুধু সোজা পথের গতির জন্য নয়, **যেকোনো গতির** জন্য সত্যি। মহাকর্ষ বলের টানে সূর্যকে ঘিরে ঘুরতে থাকা গ্রহের গতিও এই সূত্র দিয়ে ব্যাখ্যা করা যায়। তবে এই বইয়ে আমরা সূত্রটি শুধু **রৈখিক গতিতে** (linear motion) ব্যবহার করব।

::: fig চিত্র: দ্বিতীয় সূত্র দুই দিকেই কাজ করে — বল থেকে গতি, আবার গতি থেকে বল
<svg viewBox="0 0 540 202" width="500" class="anim">
<text x="270" y="20" class="bn b tA" text-anchor="middle">বল জানা থাকলে গতি বের করা</text>
<rect x="10" y="32" width="140" height="58" rx="8" class="fillA sA s1"/>
<text x="80" y="56" class="bn b s1" text-anchor="middle">বল F, ভর m</text>
<text x="80" y="78" class="bn s1" text-anchor="middle">জানা আছে</text>
<line x1="150" y1="61" x2="196" y2="61" class="arrow s2"/>
<rect x="198" y="32" width="140" height="58" rx="8" class="fillC sC s2"/>
<text x="268" y="56" class="bn b s2" text-anchor="middle">ত্বরণ</text>
<text x="268" y="78" class="bn s2" text-anchor="middle">a = F ÷ m</text>
<line x1="338" y1="61" x2="384" y2="61" class="arrow s3"/>
<rect x="386" y="32" width="146" height="58" rx="8" class="fillB sB s3"/>
<text x="459" y="56" class="bn b s3" text-anchor="middle">বেগ ও দূরত্ব</text>
<text x="459" y="78" class="bn s3" text-anchor="middle">গতির সূত্র থেকে</text>
<text x="270" y="124" class="bn b tB" text-anchor="middle">গতি দেখে বল বের করা (ভর m জানা থাকলে)</text>
<rect x="386" y="136" width="146" height="58" rx="8" class="fillB sB s4"/>
<text x="459" y="160" class="bn b s4" text-anchor="middle">বেগ বা দূরত্ব</text>
<text x="459" y="182" class="bn s4" text-anchor="middle">মেপে জানা গেল</text>
<line x1="386" y1="165" x2="340" y2="165" class="arrow s5"/>
<rect x="198" y="136" width="140" height="58" rx="8" class="fillC sC s5"/>
<text x="268" y="160" class="bn b s5" text-anchor="middle">ত্বরণ a</text>
<text x="268" y="182" class="bn s5" text-anchor="middle">গতির সূত্র থেকে</text>
<line x1="198" y1="165" x2="152" y2="165" class="arrow s6"/>
<rect x="10" y="136" width="140" height="58" rx="8" class="fillA sA s6"/>
<text x="80" y="160" class="bn b s6" text-anchor="middle">বল</text>
<text x="80" y="182" class="bn s6" text-anchor="middle">F = ma</text>
</svg>
:::

ত্বরণ হলো বল আর গতির মাঝখানের সেতু। বল জানা থাকলে তাকে ভর দিয়ে ভাগ করে ত্বরণ, তারপর বেগ ও দূরত্ব পাওয়া যায়। উল্টোভাবে, চলন্ত বস্তুর ত্বরণ বের করতে পারলে আর তার ভর জানা থাকলে, দুটি গুণ করে বল পাওয়া যায়। গতির যে সূত্রগুলো আগের অধ্যায়ে শিখেছ (সমত্বরণের জন্য), সেগুলোই এখানে লাগবে:

$$v = u + at \qquad s = ut + \frac12 at^2 \qquad v^2 = u^2 + 2as$$

::: steps দ্বিতীয় সূত্রের অঙ্ক করার ধাপ
1. **তথ্য সাজাও:** $m$, $F$, $u$, $v$, $t$, $s$ এর কোনগুলো দেওয়া আছে লেখো। "স্থির" মানে $u = 0$, "থেমে গেল" মানে $v = 0$।
2. **একক ঠিক করো:** গ্রামকে $\mathrm{kg}$, $\mathrm{km/h}$ কে $\mathrm{m/s}$ করো।
3. **ত্বরণ বের করো:** বল দেওয়া থাকলে $a = \dfrac{F}{m}$, নইলে গতির সূত্র থেকে।
4. **যা চেয়েছে তা বের করো:** বেগ, দূরত্ব, বল বা ভর।
5. **বল কখন থামল দেখো:** বল থামার পর ত্বরণ শূন্য, বাকি পথ সমবেগের: $s = vt$।
:::

### পাঠ্যবইয়ের উদাহরণ

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ৭৭-৭৮): বল কিছুক্ষণ কাজ করে থেমে গেল
$5\,\mathrm{kg}$ ভরের একটি স্থির বস্তুর উপর $100\,\mathrm{N}$ বল $10\,\mathrm{s}$ পর্যন্ত প্রয়োগ করা হলো। (a) বল প্রয়োগের কারণে ত্বরণ কত? (b) $10\,\mathrm{s}$ পরে বেগ কত? (c) $20\,\mathrm{s}$ পরে বেগ কত? (d) $20\,\mathrm{s}$ সময়ে কতটুকু দূরত্ব অতিক্রম করেছে? (e) বেগ ও অতিক্রান্ত দূরত্বের গ্রাফ এঁকে দেখাও।

::: fig চিত্র: উদাহরণটির গতিপথ — প্রথম $10\,\mathrm{s}$ বল আছে, পরের $10\,\mathrm{s}$ বল নেই
<svg viewBox="0 0 540 172" width="500" class="anim">
<rect x="60" y="102" width="140" height="16" rx="0" class="fillB nostroke s2"/>
<rect x="200" y="102" width="280" height="16" rx="0" class="fillC nostroke s3"/>
<line x1="30" y1="100" x2="515" y2="100" class="thick"/>
<rect x="43" y="72" width="34" height="28" rx="0" class="fillGold s1"/>
<text x="60" y="91" class="num small s1" text-anchor="middle">5 kg</text>
<text x="60" y="50" class="num tA s1" text-anchor="middle">v = 0</text>
<text x="60" y="26" class="num b s1" text-anchor="middle">t = 0 s</text>
<text x="60" y="136" class="num s1" text-anchor="middle">0</text>
<line x1="60" y1="100" x2="60" y2="122" class="thin s1"/>
<rect x="183" y="72" width="34" height="28" rx="0" class="fillGold s2"/>
<text x="200" y="91" class="num small s2" text-anchor="middle">5 kg</text>
<text x="200" y="50" class="num tA s2" text-anchor="middle">v = 200 m/s</text>
<text x="200" y="26" class="num b s2" text-anchor="middle">t = 10 s</text>
<text x="200" y="136" class="num s2" text-anchor="middle">1000 m</text>
<line x1="200" y1="100" x2="200" y2="122" class="thin s2"/>
<rect x="463" y="72" width="34" height="28" rx="0" class="fillGold s3"/>
<text x="480" y="91" class="num small s3" text-anchor="middle">5 kg</text>
<text x="480" y="50" class="num tA s3" text-anchor="middle">v = 200 m/s</text>
<text x="480" y="26" class="num b s3" text-anchor="middle">t = 20 s</text>
<text x="480" y="136" class="num s3" text-anchor="middle">3000 m</text>
<line x1="480" y1="100" x2="480" y2="122" class="thin s3"/>
<line x1="77" y1="86" x2="117" y2="86" class="arrow thick sR s1"/>
<text x="124" y="91" class="num tR s1" text-anchor="start">100 N</text>
<text x="130" y="160" class="bn tB s2" text-anchor="middle">বল আছে: বেগ বাড়ছে</text>
<text x="340" y="160" class="bn tC s3" text-anchor="middle">বল নেই: সমবেগে চলছে</text>
</svg>
:::

::: sol
**দেওয়া আছে:** ভর $m = 5\,\mathrm{kg}$, বল $F = 100\,\mathrm{N}$, আদি বেগ $u = 0$, বল প্রয়োগের সময় $t = 10\,\mathrm{s}$

**নির্ণেয়:** ত্বরণ $a$, $10\,\mathrm{s}$ ও $20\,\mathrm{s}$ পরে বেগ $v$, $20\,\mathrm{s}$ এ দূরত্ব $s$ এবং গ্রাফ

**সূত্র:** $a = \dfrac{F}{m}$, $v = u + at$, $s = ut + \dfrac12 at^2$, সমবেগে $s = vt$

**(a) ত্বরণ**

$$a = \frac{F}{m} = \frac{100\,\mathrm{N}}{5\,\mathrm{kg}} = 20\,\mathrm{m/s^2}$$

**(b) $10\,\mathrm{s}$ পরে বেগ**

$$\begin{aligned}
v &= u + at \\
&= 0 + 20 \times 10\,\mathrm{m/s} \\
&= 200\,\mathrm{m/s}
\end{aligned}$$

**(c) $20\,\mathrm{s}$ পরে বেগ**

$10\,\mathrm{s}$ এর পর আর কোনো বল নেই, তাই ত্বরণও নেই। প্রথম সূত্র অনুযায়ী বেগ আর বদলাবে না। সুতরাং $20\,\mathrm{s}$ পরেও বেগ $200\,\mathrm{m/s}$।

**(d) $20\,\mathrm{s}$ এ অতিক্রান্ত দূরত্ব**

প্রথম $10\,\mathrm{s}$ সমত্বরণ, পরের $10\,\mathrm{s}$ সমবেগ; তাই দুই ভাগে হিসাব করতে হবে।

$$\begin{aligned}
s_1 &= ut + \frac12 at^2 = 0 + \frac12 \times 20 \times 10^2\,\mathrm{m} = 1000\,\mathrm{m} \\
s_2 &= vt = 200 \times 10\,\mathrm{m} = 2000\,\mathrm{m} \\
s &= s_1 + s_2 = 1000\,\mathrm{m} + 2000\,\mathrm{m} = 3000\,\mathrm{m} = 3\,\mathrm{km}
\end{aligned}$$

**(e) গ্রাফ:** নিচের চিত্রে দেখানো হয়েছে।

::: fig চিত্র (পাঠ্যবই চিত্র 3.06 অবলম্বনে): বেগ-সময় ও অবস্থান-সময় লেখচিত্র
<svg viewBox="0 0 540 262" width="510" class="anim">
<text x="52" y="232" class="num small" text-anchor="middle">0</text>
<line x1="97" y1="215" x2="97" y2="50" class="grid"/>
<text x="97" y="232" class="num small" text-anchor="middle">5</text>
<line x1="142" y1="215" x2="142" y2="50" class="grid"/>
<text x="142" y="232" class="num small" text-anchor="middle">10</text>
<line x1="187" y1="215" x2="187" y2="50" class="grid"/>
<text x="187" y="232" class="num small" text-anchor="middle">15</text>
<line x1="232" y1="215" x2="232" y2="50" class="grid"/>
<text x="232" y="232" class="num small" text-anchor="middle">20</text>
<line x1="52" y1="160" x2="232" y2="160" class="grid"/>
<text x="45" y="164" class="num small" text-anchor="end">100</text>
<line x1="52" y1="105" x2="232" y2="105" class="grid"/>
<text x="45" y="109" class="num small" text-anchor="end">200</text>
<line x1="52" y1="215" x2="250" y2="215" class="axis arrow"/>
<line x1="52" y1="215" x2="52" y2="33" class="axis arrow"/>
<text x="142" y="253" class="bn" text-anchor="middle">সময় (s)</text>
<text x="82" y="25" class="bn" text-anchor="middle">বেগ (m/s)</text>
<line x1="52" y1="215" x2="142" y2="105" pathLength="1" class="draw thick sR s2"/>
<line x1="52" y1="105" x2="142" y2="105" class="dash aux s3"/>
<line x1="142" y1="215" x2="142" y2="105" class="dash aux s3"/>
<circle cx="142" cy="105" r="3.5" class="dot s3"/>
<line x1="142" y1="105" x2="232" y2="105" pathLength="1" class="draw thick sA s4"/>
<text x="187" y="95" class="bn tA s4" text-anchor="middle">সমবেগ</text>
<text x="84" y="127" class="bn tR s2" text-anchor="middle">সমত্বরণ</text>
<circle cx="142" cy="105" r="5" class="fillGold"><animate attributeName="cx" values="52;232" dur="6s" repeatCount="indefinite"/><animate attributeName="cy" values="215;105;105" dur="6s" repeatCount="indefinite"/></circle>
<text x="332" y="232" class="num small" text-anchor="middle">0</text>
<line x1="377" y1="215" x2="377" y2="50" class="grid"/>
<text x="377" y="232" class="num small" text-anchor="middle">5</text>
<line x1="422" y1="215" x2="422" y2="50" class="grid"/>
<text x="422" y="232" class="num small" text-anchor="middle">10</text>
<line x1="467" y1="215" x2="467" y2="50" class="grid"/>
<text x="467" y="232" class="num small" text-anchor="middle">15</text>
<line x1="512" y1="215" x2="512" y2="50" class="grid"/>
<text x="512" y="232" class="num small" text-anchor="middle">20</text>
<line x1="332" y1="160" x2="512" y2="160" class="grid"/>
<text x="325" y="164" class="num small" text-anchor="end">1.0</text>
<line x1="332" y1="105" x2="512" y2="105" class="grid"/>
<text x="325" y="109" class="num small" text-anchor="end">2.0</text>
<line x1="332" y1="50" x2="512" y2="50" class="grid"/>
<text x="325" y="54" class="num small" text-anchor="end">3.0</text>
<line x1="332" y1="215" x2="530" y2="215" class="axis arrow"/>
<line x1="332" y1="215" x2="332" y2="33" class="axis arrow"/>
<text x="422" y="253" class="bn" text-anchor="middle">সময় (s)</text>
<text x="362" y="25" class="bn" text-anchor="middle">অবস্থান (km)</text>
<path d="M332 215 Q377 215 422 160" pathLength="1" class="draw thick sR s6"/>
<line x1="332" y1="160" x2="422" y2="160" class="dash aux s7"/>
<line x1="422" y1="215" x2="422" y2="160" class="dash aux s7"/>
<circle cx="422" cy="160" r="3.5" class="dot s7"/>
<line x1="422" y1="160" x2="512" y2="50" pathLength="1" class="draw thick sA s8"/>
<circle cx="512" cy="50" r="3.5" class="dot s8"/>
<text x="378" y="149" class="bn tR s6" text-anchor="middle">পরাবৃত্ত</text>
<text x="424" y="93" class="bn tA s8" text-anchor="middle">সরলরেখা</text>
<circle cx="422" cy="160" r="5" class="fillGold"><animate attributeName="cx" values="332;512" dur="6s" repeatCount="indefinite"/><animate attributeName="cy" values="215.0;214.4;212.8;210.1;206.2;201.2;195.2;188.1;179.8;170.4;160.0;149.0;138.0;127.0;116.0;105.0;94.0;83.0;72.0;61.0;50.0" dur="6s" repeatCount="indefinite"/></circle>
</svg>
:::

**উত্তর:** (a) $20\,\mathrm{m/s^2}$; (b) $200\,\mathrm{m/s}$; (c) $200\,\mathrm{m/s}$; (d) $3000\,\mathrm{m}$ বা $3\,\mathrm{km}$; (e) চিত্রে।
:::
:::

**গ্রাফ দুটি আঁকার বিন্দু:**

| সময় (s) | $0$ | $5$ | $10$ | $15$ | $20$ |
|---|---|---|---|---|---|
| বেগ (m/s) | $0$ | $100$ | $200$ | $200$ | $200$ |
| অবস্থান (m) | $0$ | $250$ | $1000$ | $2000$ | $3000$ |

::: compare গ্রাফ পড়া: প্রথম 10 s বনাম পরের 10 s
| বৈশিষ্ট্য | $0$ থেকে $10\,\mathrm{s}$ | $10$ থেকে $20\,\mathrm{s}$ |
|---|---|---|
| বল | $100\,\mathrm{N}$ | নেই |
| ত্বরণ | $20\,\mathrm{m/s^2}$ | $0$ |
| বেগ | $0$ থেকে $200\,\mathrm{m/s}$ | স্থির $200\,\mathrm{m/s}$ |
| বেগ-সময় লেখ | হেলানো সরলরেখা | সময়-অক্ষের সমান্তরাল |
| অবস্থান-সময় লেখ | ক্রমে খাড়া হওয়া বক্ররেখা | হেলানো সরলরেখা |
| দূরত্ব | $1000\,\mathrm{m}$ | $2000\,\mathrm{m}$ |
:::

::: tip উত্তর মিলিয়ে নেওয়ার সহজ উপায়
বেগ-সময় লেখের নিচের ক্ষেত্রফল বের করো। ত্রিভুজ: $\dfrac12 \times 10 \times 200 = 1000\,\mathrm{m}$, আয়তক্ষেত্র: $10 \times 200 = 2000\,\mathrm{m}$। যোগফল $3000\,\mathrm{m}$, অর্থাৎ (d)-এর উত্তর মিলে গেল।
:::

::: fig চিত্র: বেগ-সময় লেখের নিচের ক্ষেত্রফলই অতিক্রান্ত দূরত্ব
<svg viewBox="0 0 420 236" width="360" class="anim">
<polygon points="60,190 210,190 210,70" class="fillB nostroke s2"/>
<rect x="210" y="70" width="150" height="120" rx="0" class="fillC nostroke s3"/>
<text x="60" y="207" class="num small" text-anchor="middle">0</text>
<text x="135" y="207" class="num small" text-anchor="middle">5</text>
<text x="210" y="207" class="num small" text-anchor="middle">10</text>
<text x="285" y="207" class="num small" text-anchor="middle">15</text>
<text x="360" y="207" class="num small" text-anchor="middle">20</text>
<text x="53" y="134" class="num small" text-anchor="end">100</text>
<line x1="56" y1="130" x2="60" y2="130" class=""/>
<text x="53" y="74" class="num small" text-anchor="end">200</text>
<line x1="56" y1="70" x2="60" y2="70" class=""/>
<line x1="60" y1="190" x2="385" y2="190" class="axis arrow"/>
<line x1="60" y1="190" x2="60" y2="45" class="axis arrow"/>
<text x="210" y="228" class="bn" text-anchor="middle">সময় (s)</text>
<text x="94" y="38" class="bn" text-anchor="middle">বেগ (m/s)</text>
<polyline points="60,190 210,70 360,70" pathLength="1" class="draw thick s1"/>
<line x1="210" y1="190" x2="210" y2="70" class="dash s2"/>
<text x="160" y="162" class="num b tB s2" text-anchor="middle">1000 m</text>
<text x="285" y="135" class="num b tC s3" text-anchor="middle">2000 m</text>
</svg>
:::

::: warn পুরো 20 s এ ½at² বসিয়ো না
$\dfrac12 \times 20 \times 20^2 = 4000\,\mathrm{m}$ লিখলে ভুল হবে। $10\,\mathrm{s}$ এর পর ত্বরণ শূন্য, তাই সমত্বরণের সূত্র শুধু প্রথম $10\,\mathrm{s}$ এর জন্যই খাটে।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ৭৮): গতি দেখে ভর নির্ণয়
স্থির অবস্থা থেকে শুরু করে $10$ সেকেন্ডে একটি বস্তুকে $100\,\mathrm{m}$ দূরত্ব অতিক্রম করাতে $20\,\mathrm{N}$ বল দিতে হয়েছে। বস্তুটির ভর কত?

::: sol
**দেওয়া আছে:** $u = 0$, $t = 10\,\mathrm{s}$, $s = 100\,\mathrm{m}$, $F = 20\,\mathrm{N}$

**নির্ণেয়:** ভর $m$

**সূত্র:** $s = ut + \dfrac12 at^2$ এবং $F = ma$

$u = 0$ বলে $s = \dfrac12 at^2$, তাই

$$\begin{aligned}
a &= \frac{2s}{t^2} = \frac{2 \times 100}{10^2}\,\mathrm{m/s^2} = 2\,\mathrm{m/s^2} \\
m &= \frac{F}{a} = \frac{20}{2}\,\mathrm{kg} = 10\,\mathrm{kg}
\end{aligned}$$

**উত্তর:** বস্তুটির ভর $10\,\mathrm{kg}$।
:::
:::

### বাড়তি উদাহরণ

::: example বাড়তি উদাহরণ ১: ফুটবলে কিক
$0.4\,\mathrm{kg}$ ভরের একটি স্থির ফুটবলে কিক করায় সেটি $15\,\mathrm{m/s}$ বেগ পেল। পা ফুটবলকে $0.02\,\mathrm{s}$ ছুঁয়ে ছিল। গড়ে কত বল প্রয়োগ করা হয়েছে?

::: sol
**দেওয়া আছে:** $m = 0.4\,\mathrm{kg}$, $u = 0$, $v = 15\,\mathrm{m/s}$, $t = 0.02\,\mathrm{s}$

**নির্ণেয়:** গড় বল $F$

**সূত্র:** $F = \dfrac{mv - mu}{t}$

$$\begin{aligned}
F &= \frac{0.4 \times 15 - 0.4 \times 0}{0.02}\,\mathrm{N} \\
&= \frac{6}{0.02}\,\mathrm{N} \\
&= 300\,\mathrm{N}
\end{aligned}$$

**উত্তর:** $300\,\mathrm{N}$। সময় খুব কম বলেই সামান্য ভরবেগ বদলাতেও এত বড় বল লাগে।
:::
:::

::: example বাড়তি উদাহরণ ২: ব্রেক কষে থামা
$1000\,\mathrm{kg}$ ভরের একটি গাড়ি $20\,\mathrm{m/s}$ বেগে চলছিল। ব্রেক কষায় সমমন্দনে $5\,\mathrm{s}$ এ থেমে গেল। বল কত ও কোন দিকে? থামার আগে গাড়িটি কত দূর গেল?

::: fig চিত্র: ব্রেক কষলে বল ও ত্বরণ দুটিই বেগের বিপরীত দিকে
<svg viewBox="0 0 520 146" width="470" class="anim">
<line x1="15" y1="110" x2="505" y2="110" class="thick"/>
<path d="M36 100 V84 H50 L60 68 H84 L92 84 H104 V100 Z" class="fillBlue s1"/>
<circle cx="51" cy="101" r="9" class="fillGray s1"/>
<circle cx="89" cy="101" r="9" class="fillGray s1"/>
<path d="M254 100 V84 H268 L278 68 H302 L310 84 H322 V100 Z" class="fillBlue s2"/>
<circle cx="269" cy="101" r="9" class="fillGray s2"/>
<circle cx="307" cy="101" r="9" class="fillGray s2"/>
<path d="M376 100 V84 H390 L400 68 H424 L432 84 H444 V100 Z" class="fillBlue s3"/>
<circle cx="391" cy="101" r="9" class="fillGray s3"/>
<circle cx="429" cy="101" r="9" class="fillGray s3"/>
<line x1="108" y1="80" x2="168" y2="80" class="arrow thick sA s1"/>
<text x="140" y="66" class="num tA s1" text-anchor="middle">u = 20 m/s</text>
<line x1="254" y1="90" x2="204" y2="90" class="arrow thick sR s2"/>
<text x="198" y="95" class="lbl tR s2" text-anchor="end">F</text>
<line x1="324" y1="80" x2="360" y2="80" class="arrow thick sA s2"/>
<text x="344" y="66" class="num tA s2" text-anchor="middle">12 m/s</text>
<text x="288" y="134" class="num b s2" text-anchor="middle">t = 2 s</text>
<text x="410" y="54" class="num tA s3" text-anchor="middle">v = 0</text>
<text x="70" y="134" class="num b s1" text-anchor="middle">t = 0</text>
<text x="410" y="134" class="num b s3" text-anchor="middle">t = 5 s</text>
<text x="250" y="28" class="bn tR s2" text-anchor="middle">ব্রেকের বল বেগের বিপরীতে</text>
</svg>
:::

::: sol
**দেওয়া আছে:** $m = 1000\,\mathrm{kg}$, $u = 20\,\mathrm{m/s}$, $v = 0$, $t = 5\,\mathrm{s}$

**নির্ণেয়:** বল $F$ (মান ও দিক) এবং দূরত্ব $s$

**সূত্র:** $a = \dfrac{v-u}{t}$, $F = ma$, $s = ut + \dfrac12 at^2$

$$\begin{aligned}
a &= \frac{v-u}{t} = \frac{0-20}{5}\,\mathrm{m/s^2} = -4\,\mathrm{m/s^2} \\
F &= ma = 1000 \times (-4)\,\mathrm{N} = -4000\,\mathrm{N} \\
s &= ut + \frac12 at^2 = \left(20 \times 5 + \frac12 \times (-4) \times 5^2\right)\mathrm{m} \\
&= (100 - 50)\,\mathrm{m} = 50\,\mathrm{m}
\end{aligned}$$

ঋণাত্মক চিহ্ন বোঝায়, বল বেগের বিপরীত দিকে।

**উত্তর:** বল $4000\,\mathrm{N}$, গতির বিপরীত দিকে; দূরত্ব $50\,\mathrm{m}$।
:::
:::

::: example বাড়তি উদাহরণ ৩: শুরুতেই বেগ আছে
$2\,\mathrm{kg}$ ভরের একটি বস্তু $3\,\mathrm{m/s}$ বেগে চলছে। গতির দিকে $10\,\mathrm{N}$ বল $4\,\mathrm{s}$ প্রয়োগ করে ছেড়ে দেওয়া হলো। ঘর্ষণ না থাকলে শুরু থেকে $10\,\mathrm{s}$ এ মোট কত দূরত্ব যাবে?

::: sol
**দেওয়া আছে:** $m = 2\,\mathrm{kg}$, $u = 3\,\mathrm{m/s}$, $F = 10\,\mathrm{N}$; বল থাকে $4\,\mathrm{s}$, বল ছাড়া চলে $10 - 4 = 6\,\mathrm{s}$

**নির্ণেয়:** $10\,\mathrm{s}$ এ মোট দূরত্ব $s$

**সূত্র:** $a = \dfrac{F}{m}$, $v = u + at$, $s_1 = ut + \dfrac12 at^2$, $s_2 = vt$

$$\begin{aligned}
a &= \frac{F}{m} = \frac{10}{2}\,\mathrm{m/s^2} = 5\,\mathrm{m/s^2} \\
v &= u + at = (3 + 5 \times 4)\,\mathrm{m/s} = 23\,\mathrm{m/s} \\
s_1 &= ut + \frac12 at^2 = \left(3 \times 4 + \frac12 \times 5 \times 4^2\right)\mathrm{m} = (12 + 40)\,\mathrm{m} = 52\,\mathrm{m} \\
s_2 &= vt = 23 \times 6\,\mathrm{m} = 138\,\mathrm{m} \\
s &= s_1 + s_2 = (52 + 138)\,\mathrm{m} = 190\,\mathrm{m}
\end{aligned}$$

**উত্তর:** $190\,\mathrm{m}$
:::
:::
