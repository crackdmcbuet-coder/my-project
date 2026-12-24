::: goals
- সূক্ষ্মকোণের ছয়টি ত্রিকোণমিতিক অনুপাত বাহু দিয়ে লিখতে ও ব্যাখ্যা করতে পারবে।
- অনুপাতগুলোর পারস্পরিক সম্পর্ক বের করতে পারবে।
- ত্রিভুজ ছোট-বড় হলেও অনুপাত কেন একই (ধ্রুবক) থাকে, তা যাচাই ও প্রমাণ করে সমস্যায় কাজে লাগাতে পারবে।
- জ্যামিতির সাহায্যে $30^\circ, 45^\circ, 60^\circ$ কোণের অনুপাতের মান বের করে প্রয়োগ করতে পারবে।
- $0^\circ$ ও $90^\circ$ কোণের যেসব অনুপাতের অর্থ আছে, সেগুলোর মান বের করে প্রয়োগ করতে পারবে।
- ত্রিকোণমিতিক অভেদ প্রমাণ করতে পারবে।
- অভেদ ব্যবহার করে মান নির্ণয় ও অন্যান্য সমস্যা সমাধান করতে পারবে।
:::

## ৯.১ সমকোণী ত্রিভুজের বাহুর নামকরণ ও ত্রিকোণমিতিক অনুপাত

গাছে না উঠেই গাছের উচ্চতা, কিংবা নদী পার না হয়েই নদীর প্রস্থ মাপা যায় — দরকার শুধু একটি কোণ, একটি জানা দূরত্ব আর একটি সমকোণী ত্রিভুজ। এই কৌশলের নাম **ত্রিকোণমিতি (Trigonometry)**। শব্দটি এসেছে দুটি গ্রিক শব্দ থেকে: *trigonon* মানে ত্রিভুজ, *metron* মানে পরিমাপ। অর্থাৎ ত্রিভুজের বাহু ও কোণের সম্পর্ক নিয়ে যে গণিত, সেটাই ত্রিকোণমিতি।

::: steps পুরো অধ্যায়ের পথ এক নজরে
1. **বাহুর নাম:** একটি সূক্ষ্মকোণ বেছে নিয়ে অতিভুজ, বিপরীত বাহু ও সন্নিহিত বাহু চেনা।
2. **ছয়টি অনুপাত:** বাহুগুলোর ভাগফল — $\sin,\ \cos,\ \tan,\ \operatorname{cosec},\ \sec,\ \cot$।
3. **অভেদ:** পিথাগোরাসের উপপাদ্য থেকে $\sin^2\theta+\cos^2\theta=1$ ও আরও দুটি সূত্র; এগুলো দিয়ে প্রমাণ ও মান নির্ণয়।
4. **বিশেষ কোণ:** $30^\circ, 45^\circ, 60^\circ$ কোণের অনুপাতের মান।
5. **পূরক কোণ:** $\theta$ ও $90^\circ-\theta$ কোণের অনুপাতের সম্পর্ক।
6. **দুই প্রান্তের কোণ:** $0^\circ$ ও $90^\circ$ কোণের অনুপাত এবং মানের পূর্ণ ছক।
7. **প্রয়োগ:** সমীকরণ সমাধান করে কোণ এবং ত্রিভুজের অজানা বাহু বা কোণ নির্ণয়।
:::

::: concept লাঠির ছায়া দিয়ে গাছ মাপা
একই সময়ে সূর্যের আলো লাঠি ও গাছের ওপর একই কোণে পড়ে। তাই লাঠি ও তার ছায়া যে সমকোণী ত্রিভুজ বানায়, গাছ ও তার ছায়া ঠিক সেই *আকৃতিরই* বড় একটি ত্রিভুজ বানায়। $2$ মিটার লাঠির ছায়া $1.5$ মিটার এবং গাছের ছায়া $6$ মিটার হলে

$$\frac{h}{6}=\frac{2}{1.5}\quad\Rightarrow\quad h=\frac{2\times 6}{1.5}=8 \text{ মিটার}$$

এখানে কাজটা করে দিল “উচ্চতা ÷ ছায়া” অনুপাতটি। কোণ একই থাকলে এ অনুপাত বদলায় না — এই একটি কথার ওপরই পুরো অধ্যায় দাঁড়িয়ে আছে।

::: fig চিত্র: একই কোণ $\theta$, তাই “উচ্চতা ÷ ছায়া” দুই ত্রিভুজেই সমান
<svg viewBox="0 0 350 284" width="330" class="anim">
<line x1="10" y1="235" x2="340" y2="235"/>
<polygon points="30,235 67.5,235 67.5,185" class="fillB s1"/>
<line x1="67.5" y1="235" x2="67.5" y2="185" class="thick hl s1"/>
<text x="75.5" y="220" class="num s1" text-anchor="start">2 মি</text>
<text x="49" y="256" class="num s1" text-anchor="middle">1.5 মি</text>
<text x="49" y="276" class="bn s1" text-anchor="middle">লাঠির ছায়া</text>
<polygon points="150,235 300,235 300,35" class="fillA s2"/>
<line x1="300" y1="235" x2="300" y2="35" class="thick sC s2"/>
<circle cx="300" cy="53" r="22" class="fillC sC s2"/>
<text x="310" y="145" class="lbl s2" text-anchor="start">h = ?</text>
<text x="225" y="256" class="num s2" text-anchor="middle">6 মি</text>
<text x="225" y="276" class="bn s2" text-anchor="middle">গাছের ছায়া</text>
<path d="M 60.5 235 L 60.5 228 L 67.5 228" class="thin s1"/>
<path d="M 290 235 L 290 225 L 300 225" class="thin s2"/>
<path d="M 42 235 A 12 12 0 0 0 37.2 225.4" class="arc s3"/>
<text x="49.7" y="230.2" class="lbl s3" text-anchor="middle">θ</text>
<path d="M 174 235 A 24 24 0 0 0 164.4 215.8" class="arc s3"/>
<text x="181.3" y="224.3" class="lbl s3" text-anchor="middle">θ</text>
</svg>
:::
:::

::: cards ত্রিকোণমিতি কোথায় লাগে
- **জরিপ ও প্রকৌশল**
  জমি মাপা, সেতু ও ভবনের নকশা। প্রাচীন মিশর ও ব্যাবিলনেও এর ব্যবহারের নিদর্শন আছে।
- **জ্যোতির্বিজ্ঞান**
  পৃথিবী থেকে গ্রহ-নক্ষত্রের দূরত্ব হিসাব।
- **নেভিগেশন**
  জাহাজ বা বিমানের দিক ও অবস্থান ঠিক করা।
- **উচ্চতর গণিত**
  ক্যালকুলাসসহ গণিতের নানা শাখা।
:::

### সমকোণী ত্রিভুজের বাহুর নাম

সমকোণী ত্রিভুজকে মাটিতে দাঁড় করিয়ে ভাবলে তিন বাহুর নাম **অতিভুজ**, **ভূমি** (শোয়ানো বাহু) ও **উন্নতি** (খাড়া বাহু)। কিন্তু ত্রিভুজটি কাত হয়ে গেলে কোনটি “শোয়ানো” আর কোনটি “খাড়া” বলা মুশকিল। তাই ত্রিকোণমিতিতে নাম দেওয়া হয় *একটি সূক্ষ্মকোণের সাপেক্ষে*।

::: concept কোণটিতে দাঁড়িয়ে দেখো
ভাবো, তুমি বেছে নেওয়া সূক্ষ্মকোণটির শীর্ষে দাঁড়িয়ে আছ। যে দুটি বাহু তোমার পা ছুঁয়ে গেছে তার একটি অতিভুজ, অন্যটি **সন্নিহিত** (পাশের) বাহু। আর যে বাহুটি তোমাকে ছোঁয়নি, একেবারে সামনে আছে, সেটি **বিপরীত** বাহু।
:::

::: formula একটি সূক্ষ্মকোণের সাপেক্ষে তিন বাহু
- **অতিভুজ (hypotenuse):** সমকোণের বিপরীত বাহু; এটিই ত্রিভুজের বৃহত্তম বাহু।
- **বিপরীত বাহু (opposite side):** বেছে নেওয়া কোণটির ঠিক উল্টো দিকের বাহু।
- **সন্নিহিত বাহু (adjacent side):** কোণটি যে দুই বাহু দিয়ে তৈরি, তাদের মধ্যে যেটি অতিভুজ *নয়*।
:::

এবার একই $\triangle PON$-কে দুই কোণ থেকে দেখো ($\angle N=90^\circ$)।

::: fig চিত্র: একই ত্রিভুজ, কোণ বদলালে বিপরীত ও সন্নিহিত বাহু অদল-বদল হয়
<svg viewBox="0 0 500 240" width="470" class="anim">
<polygon points="70,170 170,170 170,30" class="fillA"/>
<line x1="70" y1="170" x2="170" y2="30" class="thick sA s1"/>
<line x1="70" y1="170" x2="170" y2="170" class="thick sC s3"/>
<line x1="170" y1="30" x2="170" y2="170" class="thick sB s2"/>
<path d="M 160 170 L 160 160 L 170 160" class="thin"/>
<path d="M 94 170 A 24 24 0 0 0 83.9 150.5" class="arc"/>
<text x="58" y="183" class="lbl" text-anchor="middle">O</text>
<text x="182" y="183" class="lbl" text-anchor="middle">N</text>
<text x="178" y="25" class="lbl" text-anchor="middle">P</text>
<text x="106" y="97" class="bn tA s1" text-anchor="end">অতিভুজ</text>
<text x="180" y="105" class="bn tB s2" text-anchor="start">বিপরীত</text>
<text x="120" y="197" class="bn tC s3" text-anchor="middle">সন্নিহিত</text>
<text x="120" y="225" class="bn b" text-anchor="middle">∠PON-এর জন্য</text>
<polygon points="320,170 420,170 420,30" class="fillA"/>
<line x1="320" y1="170" x2="420" y2="30" class="thick sA s1"/>
<line x1="320" y1="170" x2="420" y2="170" class="thick sB s2"/>
<line x1="420" y1="30" x2="420" y2="170" class="thick sC s3"/>
<path d="M 410 170 L 410 160 L 420 160" class="thin"/>
<path d="M 406.1 49.5 A 24 24 0 0 0 420 54" class="arc"/>
<text x="308" y="183" class="lbl" text-anchor="middle">O</text>
<text x="432" y="183" class="lbl" text-anchor="middle">N</text>
<text x="428" y="25" class="lbl" text-anchor="middle">P</text>
<text x="356" y="97" class="bn tA s1" text-anchor="end">অতিভুজ</text>
<text x="430" y="105" class="bn tC s3" text-anchor="start">সন্নিহিত</text>
<text x="370" y="197" class="bn tB s2" text-anchor="middle">বিপরীত</text>
<text x="370" y="225" class="bn b" text-anchor="middle">∠OPN-এর জন্য</text>
</svg>
:::

::: compare $\angle PON$ বনাম $\angle OPN$
| বাহু | $\angle PON$-এর জন্য | $\angle OPN$-এর জন্য |
|---|---|---|
| অতিভুজ | $OP$ | $OP$ |
| সন্নিহিত বাহু | $ON$ | $PN$ |
| বিপরীত বাহু | $PN$ | $ON$ |
:::

::: steps তিন বাহু চেনার নিয়ম
1. **সমকোণ খোঁজো:** তার উল্টো দিকের বাহুটিই অতিভুজ — কোণ যা-ই নাও, এটি বদলায় না।
2. **কোণটি দেখো:** যে সূক্ষ্মকোণ দেওয়া আছে, তাকে যে বাহু ছোঁয়নি সেটি বিপরীত বাহু।
3. **বাকিটি:** যে বাহু পড়ে রইল, সেটিই সন্নিহিত বাহু।
:::

::: warn
“নিচের বাহু মানেই সন্নিহিত, খাড়া বাহু মানেই বিপরীত” — এভাবে মুখস্থ কোরো না। ওপরের দ্বিতীয় চিত্রে খাড়া বাহু $PN$ সন্নিহিত, আর নিচের বাহু $ON$ বিপরীত। আগে দেখো কোন কোণের কথা বলা হয়েছে।
:::

### চিহ্ন লেখার রীতি ও গ্রিক বর্ণ

- শীর্ষবিন্দু বোঝাতে **বড় হাতের** ইংরেজি বর্ণ: $A, B, C, P$
- বাহু বা তার দৈর্ঘ্য বোঝাতে **ছোট হাতের** বর্ণ: $a, b, c, p$
- কোণ বোঝাতে প্রায়ই **গ্রিক** বর্ণ: $\theta, \phi, \alpha$

যে ছয়টি গ্রিক বর্ণ বেশি লাগে:

| বর্ণ | $\alpha$ | $\beta$ | $\gamma$ | $\theta$ | $\phi$ | $\omega$ |
|---|---|---|---|---|---|---|
| ইংরেজি নাম | alpha | beta | gamma | theta | phi | omega |
| উচ্চারণ | আলফা | বিটা | গামা | থিটা | ফাই | ওমেগা |

::: example উদাহরণ ১
নিচের তিনটি ত্রিভুজে $\theta$ কোণের জন্য অতিভুজ, বিপরীত বাহু ও সন্নিহিত বাহু চিহ্নিত করো।

::: fig চিত্র: উদাহরণ ১-এর তিনটি ত্রিভুজ
<svg viewBox="0 0 560 180" width="520">
<polygon points="147,150 147,84.4 24,150" class="fillA"/>
<path d="M 147 140 L 137 140 L 137 150" class="thin"/>
<text x="162" y="122.2" class="num" text-anchor="middle">8</text>
<text x="85.5" y="170" class="num" text-anchor="middle">15</text>
<text x="78.4" y="109" class="num" text-anchor="middle">17</text>
<path d="M 56 150 A 32 32 0 0 0 52.2 134.9" class="arc"/>
<text x="64.7" y="144.8" class="lbl" text-anchor="middle">θ</text>
<polygon points="330,70 330,145 192,70" class="fillA"/>
<path d="M 330 80 L 320 80 L 320 70" class="thin"/>
<path d="M 330 121 A 24 24 0 0 0 308.9 133.5" class="arc"/>
<text x="312.1" y="119.9" class="lbl" text-anchor="middle">θ</text>
<text x="345" y="112.5" class="lbl" text-anchor="middle">q</text>
<text x="261" y="60" class="lbl" text-anchor="middle">r</text>
<text x="253.8" y="125.7" class="lbl" text-anchor="middle">p</text>
<polygon points="476,60 384.8,133.8 521.6,116.4" class="fillA"/>
<path d="M 468.2 66.3 L 474.5 74.1 L 482.3 67.8" class="thin"/>
<path d="M 506.5 97.7 A 24 24 0 0 0 497.8 119.4" class="arc"/>
<text x="489.1" y="108.3" class="lbl" text-anchor="middle">θ</text>
<text x="477.5" y="51.1" class="lbl" text-anchor="middle">G</text>
<text x="371.9" y="144.2" class="lbl" text-anchor="middle">E</text>
<text x="534.6" y="126.6" class="lbl" text-anchor="middle">F</text>
<text x="86" y="33" class="bn" text-anchor="middle">(ক)</text>
<text x="262" y="33" class="bn" text-anchor="middle">(খ)</text>
<text x="455" y="33" class="bn" text-anchor="middle">(গ)</text>
</svg>
:::

::: sol
প্রতিবার আগে সমকোণের উল্টো দিক (অতিভুজ), তারপর $\theta$-এর উল্টো দিক (বিপরীত) দেখো।

**(ক)** সমকোণের বিপরীতে $17$। $\theta$-কে ছোঁয়নি $8$। বাকি রইল $15$।

**(খ)** সমকোণের বিপরীতে $p$। $\theta$ আছে $p$ ও $q$-এর মাঝে, তাই $r$ তার বিপরীতে; $q$ সন্নিহিত।

**(গ)** সমকোণ $G$ বিন্দুতে, তাই অতিভুজ $EF$। $\theta$ আছে $F$ বিন্দুতে; $F$-কে ছোঁয়নি $EG$। বাকি $FG$।

**উত্তর:**

| চিত্র | অতিভুজ | বিপরীত বাহু | সন্নিহিত বাহু |
|---|---|---|---|
| (ক) | $17$ একক | $8$ একক | $15$ একক |
| (খ) | $p$ | $r$ | $q$ |
| (গ) | $EF$ | $EG$ | $FG$ |
:::
:::

::: example উদাহরণ ২
চিত্রের ত্রিভুজে $\alpha$ ও $\beta$ কোণের জন্য অতিভুজ, সন্নিহিত বাহু ও বিপরীত বাহুর দৈর্ঘ্য নির্ণয় করো।

::: fig চিত্র: $7, 24, 25$ একক বাহুর সমকোণী ত্রিভুজ
<svg viewBox="0 0 385 145" width="370">
<polygon points="55.5,27.6 30,115 355,115" class="fillA"/>
<path d="M 52.7 37.2 L 62.3 40 L 65.1 30.4" class="thin"/>
<path d="M 36.7 92 A 24 24 0 0 1 54 115" class="arc"/>
<text x="58" y="99" class="lbl" text-anchor="middle">α</text>
<text x="28.3" y="72.1" class="num" text-anchor="middle">7</text>
<text x="209.4" y="61.9" class="num" text-anchor="middle">24</text>
<text x="192.5" y="135" class="num" text-anchor="middle">25</text>
<path d="M 293 115 A 62 62 0 0 1 295.5 97.6" class="arc"/>
<text x="281.7" y="109.5" class="lbl" text-anchor="middle">β</text>
</svg>
:::

::: sol
সমকোণটি $7$ ও $24$ একক বাহুর মাঝে, তাই তার বিপরীত বাহু $25$ একক অতিভুজ। মিলিয়ে নাও: $7^2+24^2=49+576=625=25^2$।

- $\alpha$ কোণটি $7$ ও $25$-এর মাঝে, তাই $24$ তার বিপরীত এবং $7$ সন্নিহিত।
- $\beta$ কোণটি $24$ ও $25$-এর মাঝে, তাই $7$ তার বিপরীত এবং $24$ সন্নিহিত।

**উত্তর:**

| কোণ | অতিভুজ | বিপরীত বাহু | সন্নিহিত বাহু |
|---|---|---|---|
| $\alpha$ | $25$ একক | $24$ একক | $7$ একক |
| $\beta$ | $25$ একক | $7$ একক | $24$ একক |
:::
:::

::: tip
একটি সমকোণী ত্রিভুজের দুই সূক্ষ্মকোণের মধ্যে একটির *বিপরীত* বাহুই অন্যটির *সন্নিহিত* বাহু। তাই একটি কোণের জন্য নাম বের করলেই অন্যটির জন্য শুধু অদল-বদল করে লিখে দেওয়া যায়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৭৬)
$\theta$ ও $\phi$ কোণের জন্য অতিভুজ, সন্নিহিত বাহু ও বিপরীত বাহু নির্দেশ করো।

::: fig চিত্র: (a), (b), (c)
<svg viewBox="0 0 610 185" width="540">
<polygon points="50,150 50,49.2 183.3,150" class="fillA"/>
<path d="M 50 140 L 60 140 L 60 150" class="thin"/>
<path d="M 50 73.2 A 24 24 0 0 0 69.1 63.7" class="arc"/>
<text x="65.6" y="85.5" class="lbl" text-anchor="middle">θ</text>
<path d="M 159.3 150 A 24 24 0 0 1 164.1 135.5" class="arc"/>
<text x="150.1" y="143.9" class="lbl" text-anchor="middle">ϕ</text>
<text x="40.1" y="164.9" class="lbl" text-anchor="middle">E</text>
<text x="43.8" y="41.7" class="lbl" text-anchor="middle">D</text>
<text x="196.6" y="159.5" class="lbl" text-anchor="middle">F</text>
<polygon points="370,50 226,50 370,158" class="fillA"/>
<path d="M 360 50 L 360 60 L 370 60" class="thin"/>
<path d="M 250 50 A 24 24 0 0 1 245.2 64.4" class="arc"/>
<text x="259.2" y="66.1" class="lbl" text-anchor="middle">ϕ</text>
<path d="M 370 134 A 24 24 0 0 0 350.8 143.6" class="arc"/>
<text x="354.3" y="131.7" class="lbl" text-anchor="middle">θ</text>
<text x="298" y="40" class="num" text-anchor="middle">12</text>
<text x="385" y="109" class="num" text-anchor="middle">9</text>
<text x="289" y="121" class="num" text-anchor="middle">15</text>
<polygon points="497,158 409.6,74 590.9,60.3" class="fillA"/>
<path d="M 489.8 151.1 L 496.7 143.9 L 503.9 150.8" class="thin"/>
<path d="M 426.9 90.6 A 24 24 0 0 0 433.6 72.2" class="arc"/>
<text x="442.6" y="90.8" class="lbl" text-anchor="middle">θ</text>
<path d="M 574.3 77.6 A 24 24 0 0 1 567 62.1" class="arc"/>
<text x="559.3" y="80.2" class="lbl" text-anchor="middle">ϕ</text>
<text x="442.9" y="131.8" class="lbl" text-anchor="middle">e</text>
<text x="554.8" y="124.6" class="lbl" text-anchor="middle">r</text>
<text x="499.2" y="57.2" class="lbl" text-anchor="middle">d</text>
<text x="110" y="21" class="num" text-anchor="middle">(a)</text>
<text x="298" y="21" class="num" text-anchor="middle">(b)</text>
<text x="500" y="21" class="num" text-anchor="middle">(c)</text>
</svg>
:::

::: fig চিত্র: (d), (e), (f)
<svg viewBox="0 0 610 215" width="540">
<polygon points="50,115 109.4,43.3 146.6,195" class="fillA"/>
<path d="M 56.4 107.3 L 64.1 113.7 L 57.7 121.4" class="thin"/>
<path d="M 94.1 61.8 A 24 24 0 0 0 115.1 66.6" class="arc"/>
<text x="101.5" y="82.4" class="lbl" text-anchor="middle">ϕ</text>
<path d="M 128.1 179.7 A 24 24 0 0 1 140.9 171.7" class="arc"/>
<text x="128" y="170.4" class="lbl" text-anchor="middle">θ</text>
<text x="36.1" y="121.3" class="lbl" text-anchor="middle">I</text>
<text x="112.5" y="34.7" class="lbl" text-anchor="middle">H</text>
<text x="154" y="211.9" class="lbl" text-anchor="middle">J</text>
<polygon points="250,70 397.8,44.2 269.3,180.9" class="fillA"/>
<path d="M 259.9 68.3 L 261.6 78.1 L 251.7 79.9" class="thin"/>
<path d="M 374.2 48.4 A 24 24 0 0 0 381.4 61.7" class="arc"/>
<text x="367" y="65.8" class="lbl" text-anchor="middle">ϕ</text>
<path d="M 265.2 157.2 A 24 24 0 0 1 285.8 163.4" class="arc"/>
<text x="279.4" y="152.4" class="lbl" text-anchor="middle">θ</text>
<text x="321.3" y="47.3" class="num" text-anchor="middle">36</text>
<text x="244.9" y="133" class="num" text-anchor="middle">27</text>
<text x="344.5" y="127.8" class="num" text-anchor="middle">45</text>
<polygon points="555,55 425.1,90.8 587.2,171.6" class="fillA"/>
<path d="M 545.4 57.7 L 548 67.3 L 557.7 64.6" class="thin"/>
<path d="M 448.2 84.5 A 24 24 0 0 1 446.6 101.5" class="arc"/>
<text x="459.9" y="99.2" class="lbl" text-anchor="middle">ϕ</text>
<path d="M 580.8 148.5 A 24 24 0 0 0 565.7 160.9" class="arc"/>
<text x="564.9" y="149.6" class="lbl" text-anchor="middle">θ</text>
<text x="486.1" y="63.5" class="lbl" text-anchor="middle">c</text>
<text x="585.5" y="114.3" class="lbl" text-anchor="middle">b</text>
<text x="499.4" y="149.6" class="lbl" text-anchor="middle">a</text>
<text x="60" y="21" class="num" text-anchor="middle">(d)</text>
<text x="300" y="21" class="num" text-anchor="middle">(e)</text>
<text x="480" y="21" class="num" text-anchor="middle">(f)</text>
</svg>
:::

::: sol
প্রতিটি চিত্রে সমকোণের উল্টো দিকের বাহু অতিভুজ। এরপর $\theta$-এর জন্য নাম বের করে $\phi$-এর জন্য বিপরীত ও সন্নিহিত অদল-বদল করা হয়েছে।

| চিত্র | অতিভুজ | $\theta$: বিপরীত | $\theta$: সন্নিহিত | $\phi$: বিপরীত | $\phi$: সন্নিহিত |
|---|---|---|---|---|---|
| (a) | $DF$ | $EF$ | $DE$ | $DE$ | $EF$ |
| (b) | $15$ | $12$ | $9$ | $9$ | $12$ |
| (c) | $d$ | $r$ | $e$ | $e$ | $r$ |
| (d) | $HJ$ | $HI$ | $IJ$ | $IJ$ | $HI$ |
| (e) | $45$ | $36$ | $27$ | $27$ | $36$ |
| (f) | $a$ | $c$ | $b$ | $b$ | $c$ |

যাচাই (দৈর্ঘ্য এককে): (b) $12^2+9^2=144+81=225=15^2$ এবং (e) $36^2+27^2=1296+729=2025=45^2$; অতিভুজ ঠিক ধরা হয়েছে।
:::
:::
