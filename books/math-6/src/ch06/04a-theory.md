## ৬.৪ সমান্তরাল রেখা

*(পাঠ্যবই পৃষ্ঠা ১১২–১১৪)*

রেললাইনের দুটি পাত, রুলটানা খাতার দাগ, মইয়ের ধাপ — এগুলো পাশাপাশি চলে, কিন্তু কখনও মেলে না। জ্যামিতিতে এমন রেখারই নাম **সমান্তরাল রেখা**।

### সমান্তরাল রেখা কাকে বলে

::: concept রেললাইন দিয়ে ভাবো
রেললাইনের দুই পাতের মাঝের ফাঁক সব জায়গায় সমান। ফাঁক কমতে থাকলে পাত দুটি একসময় মিলে যেত, আর ট্রেন পড়ে যেত! যে দুটি রেখার মাঝের ফাঁক কোথাও কমে না, বাড়েও না, তারা কোনোদিন মিলবে না।
:::

::: fig চিত্র: বাঁয়ে রেখা দুটি বাড়ালে মিলে যায়, ডানে কখনও মেলে না
<svg viewBox="0 0 540 190" width="500" class="anim">
<line x1="20" y1="60" x2="150" y2="84.4" class="s1"/>
<line x1="20" y1="150" x2="150" y2="117.5" class="s1"/>
<line x1="150" y1="84.4" x2="245" y2="102.2" class="dash aux s2"/>
<line x1="150" y1="117.5" x2="245" y2="93.8" class="dash aux s2"/>
<circle cx="225.6" cy="98.6" r="3" class="dot s2"/>
<text x="225.6" y="76.6" class="bn tB s2" text-anchor="middle">এখানে মিলে গেল</text>
<text x="130" y="180" class="bn b tB s2" text-anchor="middle">সমান্তরাল নয়</text>
<line x1="290" y1="60" x2="520" y2="60" class="arrow2 s3"/>
<line x1="290" y1="125" x2="520" y2="125" class="arrow2 s3"/>
<text x="405" y="180" class="bn b tC s4" text-anchor="middle">সমান্তরাল</text>
<line x1="340" y1="62" x2="340" y2="123" class="aux arrow2 s4"/>
<line x1="470" y1="62" x2="470" y2="123" class="aux arrow2 s4"/>
<text x="405" y="97" class="bn small tA s4" text-anchor="middle">ফাঁক সব জায়গায় সমান</text>
</svg>
:::

::: formula সমান্তরাল সরলরেখা
একই সমতলে থাকা দুটি সরলরেখা যদি একে অপরকে ছেদ না করে, তবে তাদের **সমান্তরাল সরলরেখা** বলে।

$AB$ ও $CD$ সমান্তরাল হলে সংক্ষেপে লেখা হয় $AB \parallel CD$।
:::

সংজ্ঞায় দুটি শর্ত আছে, দুটিই লাগবে:

::: cards সমান্তরাল হওয়ার দুই শর্ত
- **একই সমতলে থাকা**
  যেমন খাতার একই পাতায় আঁকা দুটি রেখা।
- **কখনও ছেদ না করা**
  দুই দিকে যত দূরই বাড়াও, রেখা দুটি মিলবে না।
:::

::: warn
- ছবিতে দুটি রেখা মেলেনি বলেই তারা সমান্তরাল নয়। রেখার শেষ নেই, তাই মনে মনে দুই দিকে **বাড়িয়ে** দেখো। উপরের বাঁয়ের ছবিতে বাড়ানোর পর রেখা দুটি মিলে গেছে।
- "একই সমতলে" কথাটি বাদ দিও না। ঘরের মেঝের সামনের ধার আর পেছনের দেয়ালের এক কোণের খাড়া ধার কখনও মেলে না, তবু তারা সমান্তরাল নয়; কারণ তারা একই সমতলে নেই।
:::

### লম্ব-দূরত্ব দিয়ে সমান্তরাল রেখা বোঝা

"মাঝের ফাঁক" মাপব কীভাবে? এক রেখার একটি বিন্দু থেকে অন্য রেখার উপর **লম্ব** এঁকে সেই লম্বের দৈর্ঘ্য মাপি।

::: fig চিত্র: $AB$ রেখার তিনটি বিন্দু থেকে $CD$ রেখার উপর লম্ব; $LM=PQ=RN$
<svg viewBox="0 0 420 175" width="400" class="anim">
<line x1="30" y1="60" x2="390" y2="60" class="arrow2 s1"/>
<line x1="30" y1="140" x2="390" y2="140" class="arrow2 s1"/>
<circle cx="90" cy="60" r="3" class="dot s1"/>
<text x="90" y="46" class="lbl s1" text-anchor="middle">A</text>
<circle cx="330" cy="60" r="3" class="dot s1"/>
<text x="330" y="46" class="lbl s1" text-anchor="middle">B</text>
<circle cx="90" cy="140" r="3" class="dot s1"/>
<text x="90" y="162" class="lbl s1" text-anchor="middle">C</text>
<circle cx="330" cy="140" r="3" class="dot s1"/>
<text x="330" y="162" class="lbl s1" text-anchor="middle">D</text>
<line x1="150" y1="60" x2="150" y2="140" pathLength="1" class="aux draw s2"/>
<path d="M 160 140 v -10 h -10" class="thin s2"/>
<text x="150" y="46" class="lbl s2" text-anchor="middle">L</text>
<text x="150" y="162" class="lbl s2" text-anchor="middle">M</text>
<text x="157" y="102" class="num small s2" text-anchor="start">2 সেমি</text>
<line x1="210" y1="60" x2="210" y2="140" pathLength="1" class="aux draw s3"/>
<path d="M 220 140 v -10 h -10" class="thin s3"/>
<text x="210" y="46" class="lbl s3" text-anchor="middle">P</text>
<text x="210" y="162" class="lbl s3" text-anchor="middle">Q</text>
<text x="217" y="102" class="num small s3" text-anchor="start">2 সেমি</text>
<line x1="270" y1="60" x2="270" y2="140" pathLength="1" class="aux draw s4"/>
<path d="M 280 140 v -10 h -10" class="thin s4"/>
<text x="270" y="46" class="lbl s4" text-anchor="middle">R</text>
<text x="270" y="162" class="lbl s4" text-anchor="middle">N</text>
<text x="277" y="102" class="num small s4" text-anchor="start">2 সেমি</text>
</svg>
:::

ছবিতে $AB \parallel CD$। চাঁদা দিয়ে $L$, $P$, $R$ বিন্দু থেকে $CD$-এর উপর তিনটি লম্ব $LM$, $PQ$, $RN$ আঁকা হয়েছে। রুলার দিয়ে মাপলে তিনটিই সমান পাওয়া যায়। এই ছবিতে প্রতিটি $2$ সেমি ধরা হয়েছে:

$$LM = PQ = RN = 2 \text{ সেমি}$$

$AB$-এর অন্য যেকোনো বিন্দু থেকে লম্ব আঁকলেও দৈর্ঘ্য একই হবে।

::: formula লম্ব-দূরত্ব ও সমান্তরাল রেখা
- **লম্ব-দূরত্ব:** দুটি সমান্তরাল রেখার একটির যেকোনো বিন্দু থেকে অন্যটির উপর আঁকা লম্বের দৈর্ঘ্য।
- রেখা দুটি সমান্তরাল হলে লম্ব-দূরত্ব সব জায়গায় সমান।
- উল্টো দিকেও সত্য: একটি রেখার যেকোনো দুটি বিন্দু (অন্য রেখাটির একই পাশে) থেকে অন্য রেখার লম্ব-দূরত্ব সমান হলে রেখা দুটি সমান্তরাল।
:::

::: warn
দূরত্ব মাপার রেখাটি অবশ্যই **লম্ব** হতে হবে, অর্থাৎ $90^\circ$ কোণে। রুলার হেলিয়ে ধরলে মাপ বেশি আসবে।
:::

::: fig চিত্র: $PQ$ লম্ব, তাই $P$ থেকে $CD$ পর্যন্ত সবচেয়ে ছোট পথ; $PS$ ও $PT$ হেলানো, তাই লম্বা
<svg viewBox="0 0 400 185" width="360" class="anim">
<line x1="30" y1="40" x2="370" y2="40" class="arrow2"/>
<line x1="30" y1="140" x2="370" y2="140" class="arrow2"/>
<line x1="190" y1="40" x2="190" y2="140" class="aux thick s1"/>
<path d="M 200 140 v -10 h -10" class="thin s1"/>
<line x1="190" y1="40" x2="110" y2="140" class="dash s2"/>
<line x1="190" y1="40" x2="310" y2="140" class="dash s3"/>
<circle cx="190" cy="40" r="3" class="dot "/>
<text x="190" y="27" class="lbl" text-anchor="middle">P</text>
<text x="190" y="162" class="lbl s1" text-anchor="middle">Q</text>
<text x="110" y="162" class="lbl s2" text-anchor="middle">S</text>
<text x="310" y="162" class="lbl s3" text-anchor="middle">T</text>
<text x="60" y="30" class="lbl" text-anchor="middle">A</text>
<text x="345" y="30" class="lbl" text-anchor="middle">B</text>
<text x="60" y="162" class="lbl" text-anchor="middle">C</text>
<text x="345" y="162" class="lbl" text-anchor="middle">D</text>
</svg>
:::

::: example উদাহরণ: রেখা দুটি কি সমান্তরাল?
মিতু একটি রেখার দুটি বিন্দু থেকে অন্য রেখার উপর লম্ব এঁকে মাপল। লম্ব দুটি একই পাশে আছে। কোন ক্ষেত্রে রেখা দুটি সমান্তরাল?

(ক) $2.5$ সেমি ও $2.5$ সেমি  (খ) $3$ সেমি ও $2.6$ সেমি

::: sol
**(ক)** দুই জায়গায় লম্ব-দূরত্ব সমান: $2.5 = 2.5$। তাই রেখা দুটি সমান্তরাল।

**(খ)** $3 \neq 2.6$। ফাঁক $3 - 2.6 = 0.4$ সেমি কমে গেছে। তাই রেখা দুটি সমান্তরাল নয়; যেদিকে ফাঁক কমছে, সেদিকে বাড়ালে তারা মিলে যাবে।

**উত্তর:** (ক) সমান্তরাল; (খ) সমান্তরাল নয়।
:::
:::

### রেখার বাইরের বিন্দু দিয়ে কয়টি সমান্তরাল রেখা?

::: concept একটিই পথ
$AB$ একটি রেখা, আর $P$ বিন্দুটি তার বাইরে। $P$ দিয়ে তুমি অসংখ্য রেখা আঁকতে পারো। কিন্তু একটু হেলে গেলেই রেখাটি কোনো না কোনো দিকে $AB$-এর কাছে আসতে আসতে মিলে যাবে। একেবারে না হেলা রেখা আছে মাত্র একটি।
:::

::: fig চিত্র: $P$ দিয়ে আঁকা কমলা রেখাগুলো $AB$-কে ছেদ করে; কেবল নীল রেখা $CD$ করে না
<svg viewBox="0 0 410 195" width="370" class="anim">
<line x1="25" y1="160" x2="385" y2="160" class="arrow2 s1"/>
<text x="45" y="182" class="lbl s1" text-anchor="middle">A</text>
<text x="365" y="182" class="lbl s1" text-anchor="middle">B</text>
<circle cx="200" cy="60" r="3" class="dot s2"/>
<text x="200" y="44" class="lbl s2" text-anchor="middle">P</text>
<line x1="234.8" y1="29.7" x2="71.2" y2="172" class="dash hl s3"/>
<circle cx="85" cy="160" r="3" class="dot s3"/>
<line x1="162.2" y1="29.7" x2="340" y2="172" class="dash hl s3"/>
<circle cx="325" cy="160" r="3" class="dot s3"/>
<line x1="25" y1="60" x2="385" y2="60" class="arrow2 aux thick s4"/>
<text x="45" y="48" class="lbl s4" text-anchor="middle">C</text>
<text x="365" y="48" class="lbl s4" text-anchor="middle">D</text>
</svg>
:::

::: formula একটিমাত্র সমান্তরাল রেখা
কোনো সরলরেখার **বাইরের** একটি বিন্দু দিয়ে ওই সরলরেখার সমান্তরাল **একটিমাত্র** সরলরেখা আঁকা যায়।
:::

লম্ব-দূরত্ব সমান রেখে এই রেখাটি নিজেই আঁকতে পারো।

::: steps $P$ বিন্দু দিয়ে $AB$-এর সমান্তরাল রেখা আঁকা
1. **লম্ব আঁকো:** চাঁদা দিয়ে $P$ থেকে $AB$-এর উপর $PM$ লম্ব আঁকো। মেপে দেখো; ধরো $PM = 3$ সেমি।
2. **আরেকটি বিন্দু নাও:** $AB$-এর উপর একটু দূরে $N$ বিন্দু নাও।
3. **সমান লম্ব আঁকো:** $N$ বিন্দুতে $P$ যে পাশে, সেই পাশেই $AB$-এর উপর লম্ব আঁকো। তা থেকে $NR = 3$ সেমি কেটে নাও।
4. **যোগ করো:** $P$ ও $R$ দিয়ে $CD$ রেখা আঁকো। দুই জায়গায় লম্ব-দূরত্ব সমান, তাই $CD \parallel AB$।
:::

::: fig চিত্র: লম্ব-দূরত্ব সমান রেখে $P$ দিয়ে সমান্তরাল রেখা আঁকা
<svg viewBox="0 0 410 190" width="370" class="anim">
<line x1="25" y1="150" x2="385" y2="150" class="arrow2"/>
<text x="45" y="172" class="lbl" text-anchor="middle">A</text>
<text x="365" y="172" class="lbl" text-anchor="middle">B</text>
<circle cx="130" cy="60" r="3" class="dot "/>
<text x="130" y="45" class="lbl" text-anchor="middle">P</text>
<line x1="130" y1="60" x2="130" y2="150" pathLength="1" class="aux draw s1"/>
<path d="M 140 150 v -10 h -10" class="thin s1"/>
<text x="130" y="172" class="lbl s1" text-anchor="middle">M</text>
<text x="122" y="109" class="num s1" text-anchor="end">3 সেমি</text>
<circle cx="280" cy="150" r="3" class="dot s2"/>
<text x="280" y="172" class="lbl s2" text-anchor="middle">N</text>
<line x1="280" y1="150" x2="280" y2="60" pathLength="1" class="aux draw s3"/>
<path d="M 290 150 v -10 h -10" class="thin s3"/>
<circle cx="280" cy="60" r="3" class="dot s3"/>
<text x="280" y="45" class="lbl s3" text-anchor="middle">R</text>
<text x="290" y="109" class="num s3" text-anchor="start">3 সেমি</text>
<line x1="25" y1="60" x2="385" y2="60" class="arrow2 hl s4"/>
<text x="45" y="48" class="lbl s4" text-anchor="middle">C</text>
<text x="365" y="48" class="lbl s4" text-anchor="middle">D</text>
</svg>
:::
