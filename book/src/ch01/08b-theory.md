### নির্দিষ্ট দশমিক স্থান পর্যন্ত মান ও আসন্ন মান

অসীম দশমিকের সব অঙ্ক লেখা অসম্ভব, তাই কোথাও থামতে হয়। থামার দুটি উপায় আছে, আর দুটির উত্তর সব সময় এক হয় না।

::: concept কেটে ফেলা, না কাছেরটি নেওয়া?
একটি কাঠির দৈর্ঘ্য $7.8$ সেমি। «পুরো কত সেন্টিমিটার আছে?» জিজ্ঞেস করলে উত্তর $7$, বাকিটুকু কেটে বাদ। কিন্তু «মোটামুটি কত সেন্টিমিটার?» জিজ্ঞেস করলে উত্তর $8$, কারণ $7.8$ আছে $8$ এর বেশি কাছে। প্রথমটি **মান**, দ্বিতীয়টি **আসন্ন মান**।
:::

::: formula মান ও আসন্ন মান নির্ণয়ের নিয়ম
**মান:** যত দশমিক স্থান চাওয়া হয়েছে, তত স্থান পর্যন্ত অঙ্কগুলো হুবহু লেখো, পরের সব অঙ্ক বাদ দাও।

**আসন্ন মান:** চাওয়া স্থানের ঠিক **পরের অঙ্কটি** দেখো।

- পরের অঙ্ক $5,6,7,8$ বা $9$ হলে শেষ রাখা অঙ্কের সাথে $1$ যোগ করো।
- পরের অঙ্ক $0,1,2,3$ বা $4$ হলে শেষ রাখা অঙ্ক যেমন আছে তেমনই থাকবে। তখন মান ও আসন্ন মান একই।

$n$ দশমিক স্থান পর্যন্ত আসন্ন মান পেতে অন্তত $n+1$ স্থান পর্যন্ত অঙ্ক বের করতে হয়।
:::

নিচের সংখ্যারেখায় দেখো, নিয়মটি আসলে «কোনটি বেশি কাছে» তারই উত্তর। চার দশমিক স্থানের পরের অঙ্ক $5$ বা বেশি হলে সংখ্যাটি মাঝবিন্দুতে বা তার ডানে পড়ে। ঠিক মাঝবিন্দুতে পড়লে দুই দিকই সমান দূরে, তখন নিয়ম অনুযায়ী বড়টি নেওয়া হয়।

::: fig চিত্র: $5.4325893\ldots$ ডান দিকের $5.4326$ এর বেশি কাছে
<svg viewBox="0 0 420 150" width="420" class="anim">
<rect x="70" y="61" width="140" height="26" class="fillA s2" style="stroke:none"/>
<rect x="210" y="61" width="140" height="26" class="fillB s2" style="stroke:none"/>
<line x1="70" y1="74" x2="350" y2="74" class="s1"/>
<line x1="70" y1="64" x2="70" y2="84" class="s1"/>
<line x1="350" y1="64" x2="350" y2="84" class="s1"/>
<line x1="210" y1="61" x2="210" y2="87" class="dash s2"/>
<text x="70" y="106" class="num s1" text-anchor="middle">5.4325</text>
<text x="350" y="106" class="num s1" text-anchor="middle">5.4326</text>
<text x="210" y="106" class="num s2" text-anchor="middle">5.43255</text>
<text x="210" y="126" class="bn small s2" text-anchor="middle">ঠিক মাঝখান</text>
<text x="70" y="126" class="bn small tA s4" text-anchor="middle">মান</text>
<text x="350" y="126" class="bn small tB s4" text-anchor="middle">আসন্ন মান</text>
<circle cx="320.0" cy="74" r="4" class="dot s3"/>
<text x="320.0" y="50" class="num b s3" text-anchor="middle">5.4325893…</text>
</svg>
:::

::: compare $5.4325893\ldots$ এর মান বনাম আসন্ন মান
| বিষয় | মান | আসন্ন মান |
|---|---|---|
| কী করি | বাকি অঙ্ক কেটে ফেলি | পরের অঙ্ক দেখে কাছেরটি নিই |
| পরের অঙ্ক দেখতে হয়? | না | হ্যাঁ |
| চার দশমিক স্থান পর্যন্ত | $5.4325$ | $5.4326$ (পরের অঙ্ক $8$) |
| দুই দশমিক স্থান পর্যন্ত | $5.43$ | $5.43$ (পরের অঙ্ক $2$) |
| অন্তত কত স্থান বের করতে হয় | $n$ | $n+1$ |
:::

::: example সসীম দশমিকেও একই নিয়ম
$7.2965$ এর দুই দশমিক স্থান পর্যন্ত মান ও আসন্ন মান লেখো।

::: sol
**মান:** দুই দশমিক স্থান রেখে বাকিটা বাদ দিলে $7.29$।

**আসন্ন মান:** তৃতীয় দশমিক স্থানের অঙ্ক $6$, যা $5$ এর বেশি। তাই শেষ রাখা অঙ্কের সাথে $1$ যোগ হবে। শেষ অঙ্ক $9$, সুতরাং হাতে $1$ থেকে যায়:

$$7.29+0.01=7.30$$

**উত্তর:** মান $7.29$, আসন্ন মান $7.30$।
:::
:::

::: warn আসন্ন মানে তিনটি সাধারণ ভুল
- **শেষের শূন্য মুছে ফেলা:** দুই দশমিক স্থান চাইলে $7.3$ নয়, $7.30$ লেখো। শূন্যটি জানায় যে দ্বিতীয় স্থানও হিসাব করা হয়েছে।
- **ধাপে ধাপে আসন্ন করা:** $2.3446$ থেকে আগে $2.345$, তারপর $2.35$ লেখা ভুল। মূল সংখ্যার তৃতীয় দশমিক স্থানে $4$ আছে, তাই দুই দশমিক স্থান পর্যন্ত আসন্ন মান $2.34$।
- **পরের অঙ্ক বের না করা:** বর্গমূল ঠিক তিন দশমিক স্থান পর্যন্ত বের করে থেমে গেলে আসন্ন মান বলা যায় না, চতুর্থ অঙ্কটি লাগবেই।
:::

### বর্গমূল ও তার আসন্ন মান

::: example উদাহরণ ২০
$13$ এর বর্গমূল নির্ণয় করো এবং তিন দশমিক স্থান পর্যন্ত আসন্ন মান লেখো।

::: sol
$3^2=9<13<16=4^2$, তাই প্রথম অঙ্ক $3$।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $\sqrt{13}$
<svg viewBox="0 0 339 276" width="359" class="anim">
<text x="114 123" y="24" class="num b" text-anchor="middle">13</text>
<text x="83" y="24" class="num tB b s1" text-anchor="middle">3</text>
<text x="96" y="24" class="num s1" text-anchor="middle">)</text>
<text x="123" y="44" class="num s1" text-anchor="middle">9</text>
<line x1="108" y1="49" x2="131" y2="49" class="thin s1"/>
<text x="254" y="44" class="num small tD s1">3 × 3</text>
<text x="123" y="64" class="num s2" text-anchor="middle">4</text>
<text x="132 141" y="64" class="num tA s2" text-anchor="middle">00</text>
<text x="74" y="64" class="num s2" text-anchor="middle">6</text>
<text x="83" y="64" class="num tB b s2" text-anchor="middle">6</text>
<text x="96" y="64" class="num s2" text-anchor="middle">)</text>
<text x="123 132 141" y="84" class="num s2" text-anchor="middle">396</text>
<line x1="117" y1="89" x2="149" y2="89" class="thin s2"/>
<text x="254" y="84" class="num small tD s2">66 × 6</text>
<text x="141" y="104" class="num s3" text-anchor="middle">4</text>
<text x="150 159 168 177" y="104" class="num tA s3" text-anchor="middle">0000</text>
<text x="56 65 74" y="104" class="num s3" text-anchor="middle">720</text>
<text x="83" y="104" class="num tB b s3" text-anchor="middle">5</text>
<text x="96" y="104" class="num s3" text-anchor="middle">)</text>
<text x="141 150 159 168 177" y="124" class="num s3" text-anchor="middle">36025</text>
<line x1="135" y1="129" x2="185" y2="129" class="thin s3"/>
<text x="254" y="124" class="num small tD s3">7205 × 5</text>
<text x="150 159 168 177" y="144" class="num s4" text-anchor="middle">3975</text>
<text x="186 195" y="144" class="num tA s4" text-anchor="middle">00</text>
<text x="47 56 65 74" y="144" class="num s4" text-anchor="middle">7210</text>
<text x="83" y="144" class="num tB b s4" text-anchor="middle">5</text>
<text x="96" y="144" class="num s4" text-anchor="middle">)</text>
<text x="150 159 168 177 186 195" y="164" class="num s4" text-anchor="middle">360525</text>
<line x1="144" y1="169" x2="203" y2="169" class="thin s4"/>
<text x="254" y="164" class="num small tD s4">72105 × 5</text>
<text x="159 168 177 186 195" y="184" class="num s5" text-anchor="middle">36975</text>
<text x="204 213" y="184" class="num tA s5" text-anchor="middle">00</text>
<text x="38 47 56 65 74" y="184" class="num s5" text-anchor="middle">72110</text>
<text x="83" y="184" class="num tB b s5" text-anchor="middle">5</text>
<text x="96" y="184" class="num s5" text-anchor="middle">)</text>
<text x="159 168 177 186 195 204 213" y="204" class="num s5" text-anchor="middle">3605525</text>
<line x1="153" y1="209" x2="221" y2="209" class="thin s5"/>
<text x="254" y="204" class="num small tD s5">721105 × 5</text>
<text x="177 186 195 204 213" y="224" class="num s6" text-anchor="middle">91975</text>
<text x="222 231" y="224" class="num tA s6" text-anchor="middle">00</text>
<text x="29 38 47 56 65 74" y="224" class="num s6" text-anchor="middle">721110</text>
<text x="83" y="224" class="num tB b s6" text-anchor="middle">1</text>
<text x="96" y="224" class="num s6" text-anchor="middle">)</text>
<text x="177 186 195 204 213 222 231" y="244" class="num s6" text-anchor="middle">7211101</text>
<line x1="171" y1="249" x2="239" y2="249" class="thin s6"/>
<text x="254" y="244" class="num small tD s6">7211101 × 1</text>
<text x="177 186 195 204 213 222 231" y="264" class="num s6" text-anchor="middle">1986399</text>
<text x="140" y="24" class="num s1" text-anchor="middle">(</text>
<text x="152" y="24" class="num tB b s1" text-anchor="middle">3</text>
<text x="158" y="24" class="num tB b s2" text-anchor="middle">.</text>
<text x="164" y="24" class="num tB b s2" text-anchor="middle">6</text>
<text x="173" y="24" class="num tB b s3" text-anchor="middle">0</text>
<text x="182" y="24" class="num tB b s3" text-anchor="middle">5</text>
<text x="191" y="24" class="num tB b s4" text-anchor="middle">5</text>
<text x="200" y="24" class="num tB b s5" text-anchor="middle">5</text>
<text x="209" y="24" class="num tB b s6" text-anchor="middle">1</text>
<text x="215" y="24" class="num tB s6">…</text>
</svg>
:::

**কঠিন জায়গাটি:** $13-9=4$ এর পরে $00$ নামিয়ে $400$ পাই, আর $66\times6=396$ বিয়োগ করলে থাকে $4$। আবার $00$ নামালে $400$। এখন ভাগফল $36$ এর দ্বিগুণ $72$, কিন্তু $721\times1=721>400$। তাই নতুন অঙ্ক $0$। ভাগফলে $0$ বসিয়ে **আরও এক জোড়া** $00$ নামাও, সংখ্যাটি হয় $40000$। ভাগফল $360$ এর দ্বিগুণ $720$, আর $7205\times5=36025$।

বাকি ধাপগুলো আগের মতোই: $72105\times5=360525$, $721105\times5=3605525$ এবং $7211101\times1=7211101$।

$$\therefore \sqrt{13}=3.605551\ldots$$

চতুর্থ দশমিক স্থানের অঙ্ক $5$, তাই তৃতীয় স্থানের $5$ এর সাথে $1$ যোগ হবে।

**উত্তর:** বর্গমূল $3.605551\ldots$ এবং তিন দশমিক স্থান পর্যন্ত আসন্ন মান $3.606$।
:::
:::

::: warn মাঝের শূন্য হারিয়ে ফেলা
$\sqrt{13}$ এর বেলায় $0$ না লিখলে উত্তর হয়ে যায় $3.65\ldots$। নিয়মটি মনে রাখো: **এক জোড়া নামালে ভাগফলে একটি অঙ্ক বসবেই**, সেটি $0$ হলেও।
:::

::: tip উত্তর যাচাই
আসন্ন মানকে বর্গ করলে মূল সংখ্যার খুব কাছে আসা উচিত। $3.606^2=13.003236$, যা $13$ এর খুব কাছে। কিন্তু $3.65^2=13.3225$ বেশ দূরে, তাই ভুলটি সঙ্গে সঙ্গে ধরা পড়ে।
:::

::: example দশমিক সংখ্যার বর্গমূল
$2.375$ এর বর্গমূল তিন দশমিক স্থান পর্যন্ত মান ও আসন্ন মানসহ নির্ণয় করো।

::: sol
**জোড়া বানানো:** দশমিক বিন্দু থেকে ডানে জোড়া করলে $37$ হয়, তারপর $5$ একা থাকে। তাই ডানে একটি শূন্য দিয়ে $50$ বানাও। আসন্ন মানের জন্য চারটি দশমিক অঙ্ক দরকার, তাই চার জোড়া নাও: $2.\,37\,50\,00\,00$।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $\sqrt{2.375}$
<svg viewBox="0 0 294 236" width="314" class="anim">
<text x="108" y="24" class="num b" text-anchor="middle">2</text>
<text x="115.5" y="24" class="num b" text-anchor="middle">.</text>
<text x="123 132 141 150 159 168 177 186" y="24" class="num b" text-anchor="middle">37500000</text>
<text x="83" y="24" class="num tB b s1" text-anchor="middle">1</text>
<text x="96" y="24" class="num s1" text-anchor="middle">)</text>
<text x="108" y="44" class="num s1" text-anchor="middle">1</text>
<line x1="102" y1="49" x2="122" y2="49" class="thin s1"/>
<text x="209" y="44" class="num small tD s1">1 × 1</text>
<text x="108" y="64" class="num s2" text-anchor="middle">1</text>
<text x="123 132" y="64" class="num tA s2" text-anchor="middle">37</text>
<text x="74" y="64" class="num s2" text-anchor="middle">2</text>
<text x="83" y="64" class="num tB b s2" text-anchor="middle">5</text>
<text x="96" y="64" class="num s2" text-anchor="middle">)</text>
<text x="108 123 132" y="84" class="num s2" text-anchor="middle">125</text>
<line x1="102" y1="89" x2="140" y2="89" class="thin s2"/>
<text x="209" y="84" class="num small tD s2">25 × 5</text>
<text x="123 132" y="104" class="num s3" text-anchor="middle">12</text>
<text x="141 150" y="104" class="num tA s3" text-anchor="middle">50</text>
<text x="65 74" y="104" class="num s3" text-anchor="middle">30</text>
<text x="83" y="104" class="num tB b s3" text-anchor="middle">4</text>
<text x="96" y="104" class="num s3" text-anchor="middle">)</text>
<text x="123 132 141 150" y="124" class="num s3" text-anchor="middle">1216</text>
<line x1="117" y1="129" x2="158" y2="129" class="thin s3"/>
<text x="209" y="124" class="num small tD s3">304 × 4</text>
<text x="141 150" y="144" class="num s4" text-anchor="middle">34</text>
<text x="159 168" y="144" class="num tA s4" text-anchor="middle">00</text>
<text x="56 65 74" y="144" class="num s4" text-anchor="middle">308</text>
<text x="83" y="144" class="num tB b s4" text-anchor="middle">1</text>
<text x="96" y="144" class="num s4" text-anchor="middle">)</text>
<text x="141 150 159 168" y="164" class="num s4" text-anchor="middle">3081</text>
<line x1="135" y1="169" x2="176" y2="169" class="thin s4"/>
<text x="209" y="164" class="num small tD s4">3081 × 1</text>
<text x="150 159 168" y="184" class="num s5" text-anchor="middle">319</text>
<text x="177 186" y="184" class="num tA s5" text-anchor="middle">00</text>
<text x="47 56 65 74" y="184" class="num s5" text-anchor="middle">3082</text>
<text x="83" y="184" class="num tB b s5" text-anchor="middle">1</text>
<text x="96" y="184" class="num s5" text-anchor="middle">)</text>
<text x="150 159 168 177 186" y="204" class="num s5" text-anchor="middle">30821</text>
<line x1="144" y1="209" x2="194" y2="209" class="thin s5"/>
<text x="209" y="204" class="num small tD s5">30821 × 1</text>
<text x="159 168 177 186" y="224" class="num s5" text-anchor="middle">1079</text>
<text x="201" y="24" class="num s1" text-anchor="middle">(</text>
<text x="213" y="24" class="num tB b s1" text-anchor="middle">1</text>
<text x="219" y="24" class="num tB b s2" text-anchor="middle">.</text>
<text x="225" y="24" class="num tB b s2" text-anchor="middle">5</text>
<text x="234" y="24" class="num tB b s3" text-anchor="middle">4</text>
<text x="243" y="24" class="num tB b s4" text-anchor="middle">1</text>
<text x="252" y="24" class="num tB b s5" text-anchor="middle">1</text>
<text x="258" y="24" class="num tB s5">…</text>
</svg>
:::

এখানে প্রথমে $1$, তারপর $25\times5=125$, $304\times4=1216$, $3081\times1=3081$ এবং $30821\times1=30821$ বিয়োগ হয়েছে।

$$\therefore \sqrt{2.375}=1.5411\ldots$$

চতুর্থ দশমিক স্থানের অঙ্ক $1$, যা $5$ এর ছোট। তাই তৃতীয় স্থানের অঙ্ক বদলাবে না।

**উত্তর:** তিন দশমিক স্থান পর্যন্ত মান $1.541$ এবং আসন্ন মানও $1.541$।
:::
:::

::: warn জোড়া গোনা শুরু দশমিক বিন্দু থেকে
$2.375$ কে ডান প্রান্ত থেকে জোড়া করে $2.3\,75$ ভাবলে পুরো হিসাব ভুল হবে। দশমিক অংশে জোড়া সব সময় **বিন্দুর ঠিক পর থেকে** শুরু, আর দরকারি শূন্য বসে একেবারে ডানে।
:::

::: example উদাহরণ ২১
$4.4623845\ldots$ এর $1,2,3,4$ ও $5$ দশমিক স্থান পর্যন্ত মান ও আসন্ন মান কত?

::: sol
প্রতিবার চাওয়া স্থানের ঠিক পরের অঙ্কটি দেখো:

| দশমিক স্থান | মান | পরের অঙ্ক | কী করতে হবে | আসন্ন মান |
|---|---|---|---|---|
| এক | $4.4$ | $6$ | $1$ যোগ | $4.5$ |
| দুই | $4.46$ | $2$ | অপরিবর্তিত | $4.46$ |
| তিন | $4.462$ | $3$ | অপরিবর্তিত | $4.462$ |
| চার | $4.4623$ | $8$ | $1$ যোগ | $4.4624$ |
| পাঁচ | $4.46238$ | $4$ | অপরিবর্তিত | $4.46238$ |

(পাঠ্যবইয়ে পাঁচ দশমিক স্থান পর্যন্ত মান $4.462238$ ছাপা আছে, সেটি ছাপার ভুল। সঠিক মান $4.46238$।)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮)
$29$ এর বর্গমূল নির্ণয় করো ও বর্গমূলের দুই দশমিক স্থান পর্যন্ত মান ও আসন্ন মান লেখো।

::: sol
$5^2=25<29<36=6^2$, তাই প্রথম অঙ্ক $5$। অবশিষ্ট $29-25=4$, এরপর $00$ জোড়া নামিয়ে এগোও।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $\sqrt{29}$
<svg viewBox="0 0 303 236" width="323" class="anim">
<text x="114 123" y="24" class="num b" text-anchor="middle">29</text>
<text x="83" y="24" class="num tB b s1" text-anchor="middle">5</text>
<text x="96" y="24" class="num s1" text-anchor="middle">)</text>
<text x="114 123" y="44" class="num s1" text-anchor="middle">25</text>
<line x1="108" y1="49" x2="131" y2="49" class="thin s1"/>
<text x="218" y="44" class="num small tD s1">5 × 5</text>
<text x="123" y="64" class="num s2" text-anchor="middle">4</text>
<text x="132 141" y="64" class="num tA s2" text-anchor="middle">00</text>
<text x="65 74" y="64" class="num s2" text-anchor="middle">10</text>
<text x="83" y="64" class="num tB b s2" text-anchor="middle">3</text>
<text x="96" y="64" class="num s2" text-anchor="middle">)</text>
<text x="123 132 141" y="84" class="num s2" text-anchor="middle">309</text>
<line x1="117" y1="89" x2="149" y2="89" class="thin s2"/>
<text x="218" y="84" class="num small tD s2">103 × 3</text>
<text x="132 141" y="104" class="num s3" text-anchor="middle">91</text>
<text x="150 159" y="104" class="num tA s3" text-anchor="middle">00</text>
<text x="56 65 74" y="104" class="num s3" text-anchor="middle">106</text>
<text x="83" y="104" class="num tB b s3" text-anchor="middle">8</text>
<text x="96" y="104" class="num s3" text-anchor="middle">)</text>
<text x="132 141 150 159" y="124" class="num s3" text-anchor="middle">8544</text>
<line x1="126" y1="129" x2="167" y2="129" class="thin s3"/>
<text x="218" y="124" class="num small tD s3">1068 × 8</text>
<text x="141 150 159" y="144" class="num s4" text-anchor="middle">556</text>
<text x="168 177" y="144" class="num tA s4" text-anchor="middle">00</text>
<text x="47 56 65 74" y="144" class="num s4" text-anchor="middle">1076</text>
<text x="83" y="144" class="num tB b s4" text-anchor="middle">5</text>
<text x="96" y="144" class="num s4" text-anchor="middle">)</text>
<text x="141 150 159 168 177" y="164" class="num s4" text-anchor="middle">53825</text>
<line x1="135" y1="169" x2="185" y2="169" class="thin s4"/>
<text x="218" y="164" class="num small tD s4">10765 × 5</text>
<text x="150 159 168 177" y="184" class="num s5" text-anchor="middle">1775</text>
<text x="186 195" y="184" class="num tA s5" text-anchor="middle">00</text>
<text x="38 47 56 65 74" y="184" class="num s5" text-anchor="middle">10770</text>
<text x="83" y="184" class="num tB b s5" text-anchor="middle">1</text>
<text x="96" y="184" class="num s5" text-anchor="middle">)</text>
<text x="150 159 168 177 186 195" y="204" class="num s5" text-anchor="middle">107701</text>
<line x1="144" y1="209" x2="203" y2="209" class="thin s5"/>
<text x="218" y="204" class="num small tD s5">107701 × 1</text>
<text x="159 168 177 186 195" y="224" class="num s5" text-anchor="middle">69799</text>
<text x="140" y="24" class="num s1" text-anchor="middle">(</text>
<text x="152" y="24" class="num tB b s1" text-anchor="middle">5</text>
<text x="158" y="24" class="num tB b s2" text-anchor="middle">.</text>
<text x="164" y="24" class="num tB b s2" text-anchor="middle">3</text>
<text x="173" y="24" class="num tB b s3" text-anchor="middle">8</text>
<text x="182" y="24" class="num tB b s4" text-anchor="middle">5</text>
<text x="191" y="24" class="num tB b s5" text-anchor="middle">1</text>
<text x="197" y="24" class="num tB s5">…</text>
</svg>
:::

| নামানোর পরে সংখ্যা | ভাগফলের দ্বিগুণ | নতুন অঙ্ক ও গুণফল | অবশিষ্ট |
|---|---|---|---|
| $400$ | $5\times2=10$ | $103\times3=309$ | $91$ |
| $9100$ | $53\times2=106$ | $1068\times8=8544$ | $556$ |
| $55600$ | $538\times2=1076$ | $10765\times5=53825$ | $1775$ |
| $177500$ | $5385\times2=10770$ | $107701\times1=107701$ | $69799$ |

$\therefore \sqrt{29}=5.3851\ldots$। তৃতীয় দশমিক স্থানের অঙ্ক $5$, তাই আসন্ন মান $5.38+0.01=5.39$।

**উত্তর:** $\sqrt{29}=5.3851\ldots$; মান $5.38$, আসন্ন মান $5.39$।
:::
:::
