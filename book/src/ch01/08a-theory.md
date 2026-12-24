## ১.৮ অসীম দশমিক ভগ্নাংশ, বর্গমূল ও আসন্ন মান

এতক্ষণ যেসব দশমিক নিয়ে কাজ করলে, সেগুলোর অঙ্ক হয় শেষ হয়, নয়তো একই দল ঘুরে ঘুরে আসে। এবার তৃতীয় ধরনের দশমিক, যেখানে এ দুটির কোনোটিই ঘটে না।

### অসীম দশমিক ভগ্নাংশ

::: concept অঙ্ক চলতেই থাকে, কিন্তু একই দল ফেরে না
$0.\dot2\dot7=0.272727\ldots$ এর পরের অঙ্ক জিজ্ঞেস করলে সঙ্গে সঙ্গে বলতে পারবে, কারণ $27$ বারবার ফিরে আসে। কিন্তু $5.134248513942301\ldots$ এর পরের অঙ্ক কত? এখানে কোনো দল পর্যায়ক্রমে ফিরে আসছে না, আবার অঙ্কও শেষ হচ্ছে না। তাই আগের অঙ্ক দেখে পরেরটি বলা যাচ্ছে না।
:::

::: formula অসীম দশমিক ভগ্নাংশ
যে দশমিক ভগ্নাংশে দুটি শর্তই একসঙ্গে পূরণ হয়, সেটি **অসীম দশমিক ভগ্নাংশ**:

- দশমিক বিন্দুর ডানের অঙ্ক কখনো **শেষ হয় না**;
- এক বা একাধিক অঙ্কের কোনো দল **বারবার পর্যায়ক্রমে আসে না**।

যেমন: $5.134248513942301\ldots$ এবং $\sqrt2=1.4142135\ldots$। এ ধরনের সংখ্যা **অমূলদ**।
:::

::: compare আবৃত্ত দশমিক বনাম অসীম দশমিক
| বৈশিষ্ট্য | আবৃত্ত দশমিক | অসীম দশমিক |
|---|---|---|
| অঙ্ক কি শেষ হয়? | না | না |
| একই দল কি ঘুরে আসে? | হ্যাঁ | না |
| পরের অঙ্ক কীভাবে পাবে? | আবৃত্ত অংশ দেখেই | সাধারণত হিসাব করে বের করতে হয় |
| $\dfrac pq$ আকারে লেখা যায়? | যায়, তাই মূলদ | যায় না, তাই অমূলদ |
| উদাহরণ | $0.\dot2\dot7,\ 3.8\dot3$ | $\sqrt2,\ \sqrt7$ |
:::

::: warn পরীক্ষায় কারণ লিখতে হলে
দুটি কথাই লেখো: «অঙ্ক শেষ হয় না» এবং «কোনো দল পুনরাবৃত্ত হয় না»। শুধু প্রথমটি লিখলে আবৃত্ত দশমিকও তাতে পড়ে যায়।
:::

### ভাগ প্রক্রিয়ায় বর্গমূল নির্ণয়

$\sqrt2$ এর অঙ্কগুলো কীভাবে পাওয়া যায়? সরল ভাবনাটি হলো দুই দিক থেকে চেপে ধরা।

- $1^2=1<2<4=2^2$, তাই $\sqrt2$ আছে $1$ ও $2$ এর মাঝে।
- $1.4^2=1.96<2<2.25=1.5^2$, তাই $\sqrt2$ আছে $1.4$ ও $1.5$ এর মাঝে।
- $1.41^2=1.9881<2<2.0164=1.42^2$, তাই $\sqrt2$ আছে $1.41$ ও $1.42$ এর মাঝে।

::: fig চিত্র: প্রতি ধাপে $10$ গুণ বড় করে দেখা — $\sqrt2$ কখনোই ঠিক দাগের উপর পড়ে না
<svg viewBox="0 0 420 262" width="420" class="anim">
<line x1="60" y1="44" x2="360" y2="44" class="s1"/>
<line x1="60" y1="36" x2="60" y2="52" class="thin s1"/>
<line x1="90" y1="40" x2="90" y2="48" class="thin s1"/>
<line x1="120" y1="40" x2="120" y2="48" class="thin s1"/>
<line x1="150" y1="40" x2="150" y2="48" class="thin s1"/>
<line x1="180" y1="40" x2="180" y2="48" class="thin s1"/>
<line x1="210" y1="40" x2="210" y2="48" class="thin s1"/>
<line x1="240" y1="40" x2="240" y2="48" class="thin s1"/>
<line x1="270" y1="40" x2="270" y2="48" class="thin s1"/>
<line x1="300" y1="40" x2="300" y2="48" class="thin s1"/>
<line x1="330" y1="40" x2="330" y2="48" class="thin s1"/>
<line x1="360" y1="36" x2="360" y2="52" class="thin s1"/>
<text x="48" y="49" class="num s1" text-anchor="end">1</text><text x="372" y="49" class="num s1">2</text>
<line x1="180" y1="44" x2="210" y2="44" class="hl thick s2"/>
<circle cx="184.3" cy="44" r="3" class="dot s2"/>
<text x="184.3" y="30" class="num tB b s2" text-anchor="middle">√2</text>
<text x="177" y="65" class="num small s2" text-anchor="middle">1.4</text><text x="213" y="65" class="num small s2" text-anchor="middle">1.5</text>
<line x1="180" y1="71" x2="60" y2="124" class="dash aux s3"/><line x1="210" y1="71" x2="360" y2="124" class="dash aux s3"/>
<line x1="60" y1="136" x2="360" y2="136" class="s3"/>
<line x1="60" y1="128" x2="60" y2="144" class="thin s3"/>
<line x1="90" y1="132" x2="90" y2="140" class="thin s3"/>
<line x1="120" y1="132" x2="120" y2="140" class="thin s3"/>
<line x1="150" y1="132" x2="150" y2="140" class="thin s3"/>
<line x1="180" y1="132" x2="180" y2="140" class="thin s3"/>
<line x1="210" y1="132" x2="210" y2="140" class="thin s3"/>
<line x1="240" y1="132" x2="240" y2="140" class="thin s3"/>
<line x1="270" y1="132" x2="270" y2="140" class="thin s3"/>
<line x1="300" y1="132" x2="300" y2="140" class="thin s3"/>
<line x1="330" y1="132" x2="330" y2="140" class="thin s3"/>
<line x1="360" y1="128" x2="360" y2="144" class="thin s3"/>
<text x="48" y="141" class="num s3" text-anchor="end">1.4</text><text x="372" y="141" class="num s3">1.5</text>
<line x1="90" y1="136" x2="120" y2="136" class="hl thick s4"/>
<circle cx="102.6" cy="136" r="3" class="dot s4"/>
<text x="106" y="127" class="num tB b s4" text-anchor="middle">√2</text>
<text x="87" y="157" class="num small s4" text-anchor="middle">1.41</text><text x="123" y="157" class="num small s4" text-anchor="middle">1.42</text>
<line x1="90" y1="163" x2="60" y2="216" class="dash aux s5"/><line x1="120" y1="163" x2="360" y2="216" class="dash aux s5"/>
<line x1="60" y1="228" x2="360" y2="228" class="s5"/>
<line x1="60" y1="220" x2="60" y2="236" class="thin s5"/>
<line x1="90" y1="224" x2="90" y2="232" class="thin s5"/>
<line x1="120" y1="224" x2="120" y2="232" class="thin s5"/>
<line x1="150" y1="224" x2="150" y2="232" class="thin s5"/>
<line x1="180" y1="224" x2="180" y2="232" class="thin s5"/>
<line x1="210" y1="224" x2="210" y2="232" class="thin s5"/>
<line x1="240" y1="224" x2="240" y2="232" class="thin s5"/>
<line x1="270" y1="224" x2="270" y2="232" class="thin s5"/>
<line x1="300" y1="224" x2="300" y2="232" class="thin s5"/>
<line x1="330" y1="224" x2="330" y2="232" class="thin s5"/>
<line x1="360" y1="220" x2="360" y2="236" class="thin s5"/>
<text x="48" y="233" class="num s5" text-anchor="end">1.41</text><text x="372" y="233" class="num s5">1.42</text>
<line x1="180" y1="228" x2="210" y2="228" class="hl thick s6"/>
<circle cx="186.4" cy="228" r="3" class="dot s6"/>
<text x="186.4" y="214" class="num tB b s6" text-anchor="middle">√2</text>
<text x="175" y="249" class="num small s6" text-anchor="middle">1.414</text><text x="215" y="249" class="num small s6" text-anchor="middle">1.415</text>
</svg>
:::

প্রতিবার এভাবে বর্গ করে দেখা কষ্টকর। **ভাগ প্রক্রিয়া** একই কাজ গুছিয়ে করে, প্রতি ধাপে বর্গমূলের একটি করে নতুন অঙ্ক দেয়।

::: steps ভাগ প্রক্রিয়ায় বর্গমূল নির্ণয়ের ধাপ
1. **জোড়া বানাও:** দশমিক বিন্দু থেকে শুরু করে বাঁয়ে ও ডানে দুটি করে অঙ্কের জোড়া করো। ডানে অঙ্ক ফুরালে $00$ জোড়া বসাও।
2. **প্রথম অঙ্ক:** প্রথম জোড়া (বা একা অঙ্ক) থেকে সবচেয়ে বড় যে পূর্ণবর্গ বিয়োগ করা যায়, তার বর্গমূলই ভাগফলের প্রথম অঙ্ক। বিয়োগ করো।
3. **জোড়া নামাও:** অবশিষ্টের ডানে পরের জোড়াটি নামাও। দশমিকের পরের প্রথম জোড়া নামানোর সময় ভাগফলে দশমিক বিন্দু দাও।
4. **দ্বিগুণ করো:** এ পর্যন্ত পাওয়া ভাগফলকে (দশমিক বিন্দু বাদ দিয়ে) $2$ দিয়ে গুণ করে বাঁয়ে লেখো।
5. **নতুন অঙ্ক খোঁজো:** দ্বিগুণের ডানে একটি অঙ্ক $d$ বসিয়ে যে সংখ্যা হয়, তাকে $d$ দিয়েই গুণ করো। গুণফল নামানো সংখ্যার চেয়ে বড় হবে না, এমন **সবচেয়ে বড়** $d$ নাও। $d$ ভাগফলেও বসাও।
6. **বিয়োগ করে চালিয়ে যাও:** গুণফল বিয়োগ করে আবার ৩ নম্বর ধাপে ফেরো, যতক্ষণ না দরকারি সংখ্যক অঙ্ক পাও।
:::

::: concept কেন ভাগফলকে দ্বিগুণ করতে হয়?
ধরো $200$ বর্গ একক কাগজ থেকে পূর্ণসংখ্যা বাহুর সবচেয়ে বড় বর্গ বানাবে। প্রথমে $10\times10$ বর্গ নিলে $100$ খরচ হলো, বাকি $100$। বর্গটির দুই পাশে $d$ চওড়া দুটি ফালি আর কোণে একটি $d\times d$ টুকরো লাগালে বাহু হয় $10+d$। এতে লাগে

$$10d+10d+d^2=(20+d)\times d$$

দুটি ফালি আছে বলেই $10$ দ্বিগুণ হয়ে $20$ হলো। $d=4$ হলে লাগে $24\times4=96$, আর $d=5$ হলে লাগত $25\times5=125$, যা $100$ এর বেশি। তাই $d=4$।
:::

::: fig চিত্র: $200$ বর্গ একক থেকে সবচেয়ে বড় বর্গ কাটা — বাহু $10+4=14$
<svg viewBox="0 0 430 236" width="400" class="anim">
<rect x="50" y="34" width="130" height="130" class="fillA s1"/>
<rect x="180" y="34" width="52" height="130" class="fillB s2"/>
<rect x="50" y="164" width="130" height="52" class="fillB s2"/>
<rect x="180" y="164" width="52" height="52" class="fillC s3"/>
<text x="115" y="104" class="num s1" text-anchor="middle">10 × 10 = 100</text>
<text x="206" y="95" class="num s2" text-anchor="middle">10 × 4</text>
<text x="206" y="113" class="num s2" text-anchor="middle">= 40</text>
<text x="115" y="195" class="num s2" text-anchor="middle">10 × 4 = 40</text>
<text x="206" y="186" class="num s3" text-anchor="middle">4 × 4</text>
<text x="206" y="204" class="num s3" text-anchor="middle">= 16</text>
<text x="115" y="24" class="num tA b s1" text-anchor="middle">10</text>
<text x="206" y="24" class="num tB b s2" text-anchor="middle">4</text>
<text x="38" y="104" class="num tA b s1" text-anchor="end">10</text>
<text x="38" y="195" class="num tB b s2" text-anchor="end">4</text>
<text x="258" y="70" class="num s1">200 − 100 = 100</text>
<text x="258" y="108" class="num s3">40 + 40 + 16 = 96</text>
<text x="258" y="132" class="num tB b s4">(20 + 4) × 4 = 96</text>
<text x="258" y="170" class="num s5">100 − 96 = 4</text>
<text x="258" y="192" class="bn small s5">বাড়তি থাকল</text>
</svg>
:::

::: formula পদ্ধতিটির মূল সূত্র
ভাগফলের আগের অংশ (দশমিক বিন্দু ছাড়া) $a$ এবং নতুন অঙ্ক $d$ হলে নতুন সংখ্যাটি $10a+d$, আর

$$(10a+d)^2=100a^2+(20a+d)\times d$$

$a^2$ আগেই বিয়োগ করা আছে, তাই নতুন ধাপে বিয়োগ করতে হয় শুধু $(20a+d)\times d$। এখানে $20a+d$ মানে $a$ এর দ্বিগুণের ডানে $d$ বসানো।
:::

::: tip অনুমানের কৌশল
$d$ আন্দাজ করতে নামানো সংখ্যার **শেষ অঙ্ক বাদ দিয়ে** তাকে ভাগফলের দ্বিগুণ দিয়ে ভাগ করো। যেমন $11900$ এর বেলায় $1190\div282\approx4.2$, তাই আগে $d=4$ পরীক্ষা করো। গুণফল বড় হয়ে গেলে এক কমাও। ভাগফল $9$ এর বেশি এলে $d=9$ থেকে শুরু করো, আর $1$ এর কম এলে $d=0$।
:::

### $2$ এর বর্গমূল

::: example ভাগ প্রক্রিয়ায় $\sqrt2$ নির্ণয় (পাঠ্যবই পৃষ্ঠা ১৭)
ভাগ প্রক্রিয়ায় $2$ এর বর্গমূলের দশমিকের পর সাতটি অঙ্ক বের করো।

::: sol
$2=2.00\,00\,00\,\ldots$। প্রথম অঙ্ক $1$, কারণ $1^2=1\leq2$ কিন্তু $2^2=4>2$। বিয়োগ করলে থাকে $1$, এবার $00$ জোড়া নামিয়ে এগোও।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $\sqrt2$ (কমলা = নতুন অঙ্ক, নীল = নামানো জোড়া, বেগুনি = কোন গুণফল বিয়োগ হলো)
<svg viewBox="0 0 348 356" width="368" class="anim">
<text x="114" y="24" class="num b" text-anchor="middle">2</text>
<text x="83" y="24" class="num tB b s1" text-anchor="middle">1</text>
<text x="96" y="24" class="num s1" text-anchor="middle">)</text>
<text x="114" y="44" class="num s1" text-anchor="middle">1</text>
<line x1="108" y1="49" x2="122" y2="49" class="thin s1"/>
<text x="263" y="44" class="num small tD s1">1 × 1</text>
<text x="114" y="64" class="num s2" text-anchor="middle">1</text>
<text x="123 132" y="64" class="num tA s2" text-anchor="middle">00</text>
<text x="74" y="64" class="num s2" text-anchor="middle">2</text>
<text x="83" y="64" class="num tB b s2" text-anchor="middle">4</text>
<text x="96" y="64" class="num s2" text-anchor="middle">)</text>
<text x="123 132" y="84" class="num s2" text-anchor="middle">96</text>
<line x1="108" y1="89" x2="140" y2="89" class="thin s2"/>
<text x="263" y="84" class="num small tD s2">24 × 4</text>
<text x="132" y="104" class="num s3" text-anchor="middle">4</text>
<text x="141 150" y="104" class="num tA s3" text-anchor="middle">00</text>
<text x="65 74" y="104" class="num s3" text-anchor="middle">28</text>
<text x="83" y="104" class="num tB b s3" text-anchor="middle">1</text>
<text x="96" y="104" class="num s3" text-anchor="middle">)</text>
<text x="132 141 150" y="124" class="num s3" text-anchor="middle">281</text>
<line x1="126" y1="129" x2="158" y2="129" class="thin s3"/>
<text x="263" y="124" class="num small tD s3">281 × 1</text>
<text x="132 141 150" y="144" class="num s4" text-anchor="middle">119</text>
<text x="159 168" y="144" class="num tA s4" text-anchor="middle">00</text>
<text x="56 65 74" y="144" class="num s4" text-anchor="middle">282</text>
<text x="83" y="144" class="num tB b s4" text-anchor="middle">4</text>
<text x="96" y="144" class="num s4" text-anchor="middle">)</text>
<text x="132 141 150 159 168" y="164" class="num s4" text-anchor="middle">11296</text>
<line x1="126" y1="169" x2="176" y2="169" class="thin s4"/>
<text x="263" y="164" class="num small tD s4">2824 × 4</text>
<text x="150 159 168" y="184" class="num s5" text-anchor="middle">604</text>
<text x="177 186" y="184" class="num tA s5" text-anchor="middle">00</text>
<text x="47 56 65 74" y="184" class="num s5" text-anchor="middle">2828</text>
<text x="83" y="184" class="num tB b s5" text-anchor="middle">2</text>
<text x="96" y="184" class="num s5" text-anchor="middle">)</text>
<text x="150 159 168 177 186" y="204" class="num s5" text-anchor="middle">56564</text>
<line x1="144" y1="209" x2="194" y2="209" class="thin s5"/>
<text x="263" y="204" class="num small tD s5">28282 × 2</text>
<text x="159 168 177 186" y="224" class="num s6" text-anchor="middle">3836</text>
<text x="195 204" y="224" class="num tA s6" text-anchor="middle">00</text>
<text x="38 47 56 65 74" y="224" class="num s6" text-anchor="middle">28284</text>
<text x="83" y="224" class="num tB b s6" text-anchor="middle">1</text>
<text x="96" y="224" class="num s6" text-anchor="middle">)</text>
<text x="159 168 177 186 195 204" y="244" class="num s6" text-anchor="middle">282841</text>
<line x1="153" y1="249" x2="212" y2="249" class="thin s6"/>
<text x="263" y="244" class="num small tD s6">282841 × 1</text>
<text x="159 168 177 186 195 204" y="264" class="num s7" text-anchor="middle">100759</text>
<text x="213 222" y="264" class="num tA s7" text-anchor="middle">00</text>
<text x="29 38 47 56 65 74" y="264" class="num s7" text-anchor="middle">282842</text>
<text x="83" y="264" class="num tB b s7" text-anchor="middle">3</text>
<text x="96" y="264" class="num s7" text-anchor="middle">)</text>
<text x="168 177 186 195 204 213 222" y="284" class="num s7" text-anchor="middle">8485269</text>
<line x1="153" y1="289" x2="230" y2="289" class="thin s7"/>
<text x="263" y="284" class="num small tD s7">2828423 × 3</text>
<text x="168 177 186 195 204 213 222" y="304" class="num s8" text-anchor="middle">1590631</text>
<text x="231 240" y="304" class="num tA s8" text-anchor="middle">00</text>
<text x="20 29 38 47 56 65 74" y="304" class="num s8" text-anchor="middle">2828426</text>
<text x="83" y="304" class="num tB b s8" text-anchor="middle">5</text>
<text x="96" y="304" class="num s8" text-anchor="middle">)</text>
<text x="168 177 186 195 204 213 222 231 240" y="324" class="num s8" text-anchor="middle">141421325</text>
<line x1="162" y1="329" x2="248" y2="329" class="thin s8"/>
<text x="263" y="324" class="num small tD s8">28284265 × 5</text>
<text x="177 186 195 204 213 222 231 240" y="344" class="num s8" text-anchor="middle">17641775</text>
<text x="131" y="24" class="num s1" text-anchor="middle">(</text>
<text x="143" y="24" class="num tB b s1" text-anchor="middle">1</text>
<text x="149" y="24" class="num tB b s2" text-anchor="middle">.</text>
<text x="155" y="24" class="num tB b s2" text-anchor="middle">4</text>
<text x="164" y="24" class="num tB b s3" text-anchor="middle">1</text>
<text x="173" y="24" class="num tB b s4" text-anchor="middle">4</text>
<text x="182" y="24" class="num tB b s5" text-anchor="middle">2</text>
<text x="191" y="24" class="num tB b s6" text-anchor="middle">1</text>
<text x="200" y="24" class="num tB b s7" text-anchor="middle">3</text>
<text x="209" y="24" class="num tB b s8" text-anchor="middle">5</text>
<text x="215" y="24" class="num tB s8">…</text>
</svg>
:::

প্রতি ধাপে নতুন অঙ্ক কীভাবে বাছা হলো, দেখো:

| নামানোর পরে সংখ্যা | ভাগফলের দ্বিগুণ | নতুন অঙ্ক $d$ ও গুণফল | এর চেয়ে বড় অঙ্ক চলবে না কেন |
|---|---|---|---|
| $100$ | $1\times2=2$ | $24\times4=96$ | $25\times5=125>100$ |
| $400$ | $14\times2=28$ | $281\times1=281$ | $282\times2=564>400$ |
| $11900$ | $141\times2=282$ | $2824\times4=11296$ | $2825\times5=14125>11900$ |
| $60400$ | $1414\times2=2828$ | $28282\times2=56564$ | $28283\times3=84849>60400$ |
| $383600$ | $14142\times2=28284$ | $282841\times1=282841$ | $282842\times2=565684>383600$ |
| $10075900$ | $141421\times2=282842$ | $2828423\times3=8485269$ | $2828424\times4=11313696>10075900$ |
| $159063100$ | $1414213\times2=2828426$ | $28284265\times5=141421325$ | $28284266\times6=169705596>159063100$ |

সাতটি অঙ্কের পরেও অবশিষ্ট $17641775$, অর্থাৎ শূন্য হয়নি।

**উত্তর:** $\sqrt2=1.4142135\ldots$, একটি অসীম দশমিক ভগ্নাংশ।
:::
:::

::: concept প্রক্রিয়াটি কেন কখনো শেষ হবে না?
কোনো ধাপে অবশিষ্ট $0$ হলে $\sqrt2$ হতো একটি সসীম দশমিক, অর্থাৎ মূলদ সংখ্যা। অঙ্কের কোনো দল ঘুরে ঘুরে এলেও $\sqrt2$ হতো আবৃত্ত দশমিক, সেটিও মূলদ। কিন্তু আগেই প্রমাণ করেছ, $\sqrt2$ অমূলদ। তাই অঙ্কগুলো কখনো শেষও হবে না, আবৃত্তও হবে না।
:::
