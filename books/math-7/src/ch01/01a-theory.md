::: goals
- সংখ্যার বর্গ ও বর্গমূল কী, তা ছবি ও উদাহরণ দিয়ে বোঝাতে পারবে।
- শেষের অঙ্ক দেখে কোন সংখ্যা পূর্ণবর্গ হতে পারে না, তা বলতে পারবে।
- মৌলিক গুণনীয়ক ও ভাগ — দুই পদ্ধতিতেই বর্গমূল বের করতে পারবে।
- দশমিক সংখ্যা ও সাধারণ ভগ্নাংশের বর্গমূল বের করতে পারবে।
- বাস্তব জীবনের সমস্যায় (সারি সাজানো, গাছ লাগানো) বর্গমূল ব্যবহার করতে পারবে।
- কোন সংখ্যা মূলদ আর কোনটি অমূলদ, তা চিনতে পারবে।
- সংখ্যারেখায় মূলদ ও অমূলদ সংখ্যার জায়গা দেখাতে পারবে।
:::

## ১.১ বর্গ, বর্গমূল ও পূর্ণবর্গ সংখ্যা

ধরো, তোমার কাছে $9$টি মার্বেল আছে। সমান সমান সারিতে সাজিয়ে একটি বর্গ বানাতে চাও। প্রতি সারিতে কয়টি রাখবে? এই ছোট প্রশ্নটিই পুরো অধ্যায়ের শুরু। এতে তুমি বর্গ আর বর্গমূল চিনবে। এরপর দেখবে, $2$-এর মতো কিছু সংখ্যার বর্গমূল দুটি পূর্ণসংখ্যার অনুপাতে লেখাই যায় না। সেখান থেকে আসবে নতুন এক ধরনের সংখ্যা: *অমূলদ সংখ্যা*।

::: steps পুরো অধ্যায়ের পথ এক নজরে
1. **বর্গ ও বর্গমূল:** $3^2=9$, তাই $\sqrt9=3$। কোন সংখ্যা পূর্ণবর্গ, তা চেনা।
2. **বর্গমূল বের করার দুই পদ্ধতি:** মৌলিক গুণনীয়ক দিয়ে এবং ভাগ দিয়ে।
3. **দশমিক ও ভগ্নাংশের বর্গমূল:** যেমন $\sqrt{0.36}=0.6$ এবং $\sqrt{\dfrac{64}{81}}=\dfrac89$।
4. **মূলদ ও অমূলদ সংখ্যা:** $\dfrac34$, $\sqrt{25}$ মূলদ; কিন্তু $\sqrt2$, $\sqrt3$ অমূলদ।
5. **সংখ্যারেখা ও বাস্তব সমস্যা:** সংখ্যার জায়গা দেখানো, গাছ বা মানুষকে বর্গাকারে সাজানো।
:::

::: compare আগাম পরিচয়: মূলদ ও অমূলদ সংখ্যা
| বৈশিষ্ট্য | মূলদ সংখ্যা | অমূলদ সংখ্যা |
|---|---|---|
| দুটি পূর্ণসংখ্যার অনুপাতে লেখা (হর $0$ নয়) | যায় | যায় না |
| উদাহরণ | $5=\dfrac51,\ \dfrac34,\ 0$ | $\sqrt2,\ \sqrt3,\ \sqrt5$ |
| কোথায় শিখেছ | আগের শ্রেণিতে | এই অধ্যায়ে শিখবে |
:::

### বর্গ ও বর্গমূল

::: concept মার্বেল দিয়ে বর্গ বানানো
$9$টি মার্বেল $3$টি সারিতে রাখো, প্রতি সারিতে $3$টি। সারির সংখ্যা আর প্রতি সারির মার্বেলের সংখ্যা সমান, তাই সাজানোটি দেখতে বর্গের মতো। একে দুই দিক থেকে পড়া যায়:

- **সামনে থেকে:** প্রতি সারিতে $3$টি হলে মোট কয়টি? $3\times3=9$। এটি হলো **বর্গ** করা।
- **উল্টো দিক থেকে:** মোট $9$টি হলে প্রতি সারিতে কয়টি? $3$টি। এটি হলো **বর্গমূল** বের করা।
:::

::: fig চিত্র: $9$টি মার্বেলের বর্গাকার সাজ এবং $3$ একক বাহুর বর্গক্ষেত্র
<svg viewBox="0 0 480 200" width="460" class="anim">
<rect x="20" y="16" width="150" height="150" class="fillA"/>
<circle cx="45" cy="41" r="12" class="dot s1"/>
<circle cx="95" cy="41" r="12" class="dot s1"/>
<circle cx="145" cy="41" r="12" class="dot s1"/>
<text x="180" y="46" class="bn small s1">সারি ১: 3টি</text>
<circle cx="45" cy="91" r="12" class="dot s2"/>
<circle cx="95" cy="91" r="12" class="dot s2"/>
<circle cx="145" cy="91" r="12" class="dot s2"/>
<text x="180" y="96" class="bn small s2">সারি ২: 3টি</text>
<circle cx="45" cy="141" r="12" class="dot s3"/>
<circle cx="95" cy="141" r="12" class="dot s3"/>
<circle cx="145" cy="141" r="12" class="dot s3"/>
<text x="180" y="146" class="bn small s3">সারি ৩: 3টি</text>
<text x="95" y="188" class="num b tA s4" text-anchor="middle">3 × 3 = 9</text>
<rect x="300" y="30" width="40" height="40" class="fillB s5"/>
<rect x="340" y="30" width="40" height="40" class="fillB s5"/>
<rect x="380" y="30" width="40" height="40" class="fillB s5"/>
<rect x="300" y="70" width="40" height="40" class="fillB s5"/>
<rect x="340" y="70" width="40" height="40" class="fillB s5"/>
<rect x="380" y="70" width="40" height="40" class="fillB s5"/>
<rect x="300" y="110" width="40" height="40" class="fillB s5"/>
<rect x="340" y="110" width="40" height="40" class="fillB s5"/>
<rect x="380" y="110" width="40" height="40" class="fillB s5"/>
<text x="360" y="22" class="bn small s5" text-anchor="middle">3 একক</text><text x="428" y="95" class="bn small s5">3 একক</text>
<text x="360" y="188" class="bn b tB s5" text-anchor="middle">ক্ষেত্রফল 9 বর্গ একক</text>
</svg>
:::

যে আয়তের বাহুগুলো সব সমান, সেটিই বর্গ। আয়তের ক্ষেত্রফল $=$ দৈর্ঘ্য $\times$ প্রস্থ। বর্গে দৈর্ঘ্য ও প্রস্থ একই, তাই একই সংখ্যা দুইবার গুণ হয়।

::: formula বর্গক্ষেত্রের ক্ষেত্রফল
বাহুর দৈর্ঘ্য $\text{ক}$ একক হলে
$$\text{ক্ষেত্রফল}=\text{ক}\times\text{ক}=\text{ক}^2\ \text{ বর্গ একক}$$
উল্টোভাবে, ক্ষেত্রফল $\text{ক}^2$ বর্গ একক হলে প্রতি বাহু $\text{ক}$ একক।
:::

::: formula বর্গ ও বর্গমূলের সংজ্ঞা
- **বর্গ:** কোনো সংখ্যাকে ওই সংখ্যা দিয়েই গুণ করলে যে গুণফল হয়, সেটি সংখ্যাটির বর্গ।
- **বর্গমূল:** যে সংখ্যাকে নিজের সাথে গুণ করা হলো, সেটি ওই গুণফলের বর্গমূল।

যেমন $2\times2=2^2=4$। তাই $2$-এর **বর্গ** $4$ এবং $4$-এর **বর্গমূল** $2$।
:::

::: warn
$3^2$ মানে $3\times3=9$; কখনোই $3\times2=6$ নয়। ওপরের ছোট $2$ বলে দেয়, $3$ সংখ্যাটি গুণে *কতবার* বসবে।
:::

::: example নিজে করে দেখি: বর্গ ও বর্গমূল
(ক) একটি বর্গাকার বাগানের বাহু $8$ মিটার। ক্ষেত্রফল কত?

(খ) একটি বর্গাকার মেঝের ক্ষেত্রফল $36$ বর্গমিটার। বাহু কত?

::: sol
**(ক)** ক্ষেত্রফল $=8^2=8\times8=64$ বর্গমিটার।

**(খ)** এমন সংখ্যা চাই, যাকে নিজের সাথে গুণ করলে $36$ হয়। $6\times6=36$, তাই বাহু $6$ মিটার।

**উত্তর:** (ক) $64$ বর্গমিটার; (খ) $6$ মিটার।
:::
:::

### পূর্ণবর্গ সংখ্যা

বাহুর দৈর্ঘ্য বদলালে ক্ষেত্রফল কীভাবে বদলায়, দেখো।

| বর্গের বাহু (মিটার) | ক্ষেত্রফল (বর্গমিটার) |
|---|---|
| $1$ | $1\times1=1=1^2$ |
| $2$ | $2\times2=4=2^2$ |
| $3$ | $3\times3=9=3^2$ |
| $5$ | $5\times5=25=5^2$ |
| $7$ | $7\times7=49=7^2$ |
| $a$ | $a\times a=a^2$ |

::: fig চিত্র: প্রথম পাঁচটি পূর্ণবর্গ সংখ্যা; ঠিক ততগুলো ছোট ঘর দিয়ে একটি পুরো বর্গ হয়
<svg viewBox="0 0 470 162" width="460" class="anim">
<rect x="20" y="112" width="18" height="18" class="fillA sA s1"/>
<text x="29" y="150" class="num s1" text-anchor="middle">1<tspan dy="-6" font-size="9">2</tspan><tspan dy="6"> = 1</tspan></text>
<rect x="74" y="112" width="18" height="18" class="fillB sB s2"/>
<rect x="92" y="112" width="18" height="18" class="fillB sB s2"/>
<rect x="74" y="94" width="18" height="18" class="fillB sB s2"/>
<rect x="92" y="94" width="18" height="18" class="fillB sB s2"/>
<text x="92" y="150" class="num s2" text-anchor="middle">2<tspan dy="-6" font-size="9">2</tspan><tspan dy="6"> = 4</tspan></text>
<rect x="146" y="112" width="18" height="18" class="fillC sC s3"/>
<rect x="164" y="112" width="18" height="18" class="fillC sC s3"/>
<rect x="182" y="112" width="18" height="18" class="fillC sC s3"/>
<rect x="146" y="94" width="18" height="18" class="fillC sC s3"/>
<rect x="164" y="94" width="18" height="18" class="fillC sC s3"/>
<rect x="182" y="94" width="18" height="18" class="fillC sC s3"/>
<rect x="146" y="76" width="18" height="18" class="fillC sC s3"/>
<rect x="164" y="76" width="18" height="18" class="fillC sC s3"/>
<rect x="182" y="76" width="18" height="18" class="fillC sC s3"/>
<text x="173" y="150" class="num s3" text-anchor="middle">3<tspan dy="-6" font-size="9">2</tspan><tspan dy="6"> = 9</tspan></text>
<rect x="236" y="112" width="18" height="18" class="fillD sD s4"/>
<rect x="254" y="112" width="18" height="18" class="fillD sD s4"/>
<rect x="272" y="112" width="18" height="18" class="fillD sD s4"/>
<rect x="290" y="112" width="18" height="18" class="fillD sD s4"/>
<rect x="236" y="94" width="18" height="18" class="fillD sD s4"/>
<rect x="254" y="94" width="18" height="18" class="fillD sD s4"/>
<rect x="272" y="94" width="18" height="18" class="fillD sD s4"/>
<rect x="290" y="94" width="18" height="18" class="fillD sD s4"/>
<rect x="236" y="76" width="18" height="18" class="fillD sD s4"/>
<rect x="254" y="76" width="18" height="18" class="fillD sD s4"/>
<rect x="272" y="76" width="18" height="18" class="fillD sD s4"/>
<rect x="290" y="76" width="18" height="18" class="fillD sD s4"/>
<rect x="236" y="58" width="18" height="18" class="fillD sD s4"/>
<rect x="254" y="58" width="18" height="18" class="fillD sD s4"/>
<rect x="272" y="58" width="18" height="18" class="fillD sD s4"/>
<rect x="290" y="58" width="18" height="18" class="fillD sD s4"/>
<text x="272" y="150" class="num s4" text-anchor="middle">4<tspan dy="-6" font-size="9">2</tspan><tspan dy="6"> = 16</tspan></text>
<rect x="344" y="112" width="18" height="18" class="fillA sA s5"/>
<rect x="362" y="112" width="18" height="18" class="fillA sA s5"/>
<rect x="380" y="112" width="18" height="18" class="fillA sA s5"/>
<rect x="398" y="112" width="18" height="18" class="fillA sA s5"/>
<rect x="416" y="112" width="18" height="18" class="fillA sA s5"/>
<rect x="344" y="94" width="18" height="18" class="fillA sA s5"/>
<rect x="362" y="94" width="18" height="18" class="fillA sA s5"/>
<rect x="380" y="94" width="18" height="18" class="fillA sA s5"/>
<rect x="398" y="94" width="18" height="18" class="fillA sA s5"/>
<rect x="416" y="94" width="18" height="18" class="fillA sA s5"/>
<rect x="344" y="76" width="18" height="18" class="fillA sA s5"/>
<rect x="362" y="76" width="18" height="18" class="fillA sA s5"/>
<rect x="380" y="76" width="18" height="18" class="fillA sA s5"/>
<rect x="398" y="76" width="18" height="18" class="fillA sA s5"/>
<rect x="416" y="76" width="18" height="18" class="fillA sA s5"/>
<rect x="344" y="58" width="18" height="18" class="fillA sA s5"/>
<rect x="362" y="58" width="18" height="18" class="fillA sA s5"/>
<rect x="380" y="58" width="18" height="18" class="fillA sA s5"/>
<rect x="398" y="58" width="18" height="18" class="fillA sA s5"/>
<rect x="416" y="58" width="18" height="18" class="fillA sA s5"/>
<rect x="344" y="40" width="18" height="18" class="fillA sA s5"/>
<rect x="362" y="40" width="18" height="18" class="fillA sA s5"/>
<rect x="380" y="40" width="18" height="18" class="fillA sA s5"/>
<rect x="398" y="40" width="18" height="18" class="fillA sA s5"/>
<rect x="416" y="40" width="18" height="18" class="fillA sA s5"/>
<text x="389" y="150" class="num s5" text-anchor="middle">5<tspan dy="-6" font-size="9">2</tspan><tspan dy="6"> = 25</tspan></text>
</svg>
:::

::: concept «পূর্ণ» কেন?
$9$টি ঘর দিয়ে একটি পুরো বর্গ হয়; কোনো ঘর বাড়তি থাকে না, কমও পড়ে না। কিন্তু $10$টি ঘর নিলে $3\times3$ বর্গ বানিয়ে $1$টি বেশি থাকে, আবার $4\times4$ বর্গ বানাতে $6$টি কম পড়ে। তাই $9$ পূর্ণবর্গ, $10$ পূর্ণবর্গ নয়।
:::

::: formula পূর্ণবর্গ সংখ্যা
$m$ একটি স্বাভাবিক সংখ্যা। যদি এমন একটি স্বাভাবিক সংখ্যা $n$ পাওয়া যায় যেন
$$m=n^2$$
হয়, তবে $m$ একটি **পূর্ণবর্গ সংখ্যা** (সংক্ষেপে বর্গসংখ্যা)। তখন $m$-এর বর্গমূল $n$, যা একটি স্বাভাবিক সংখ্যা।
:::

::: example নিজে করে দেখি: পূর্ণবর্গ কি না
$441$ ও $50$ পূর্ণবর্গ সংখ্যা কি?

::: sol
**$441$:** $21\times21=441$, অর্থাৎ $441=21^2$। $21$ একটি স্বাভাবিক সংখ্যা, তাই $441$ পূর্ণবর্গ এবং এর বর্গমূল $21$।

**$50$:** $7^2=49$ আর $8^2=64$। $50$ এই দুটির মাঝে পড়ে। $7$ ও $8$-এর মাঝে কোনো স্বাভাবিক সংখ্যা নেই, তাই $50$ পূর্ণবর্গ নয়।

**উত্তর:** $441$ পূর্ণবর্গ; $50$ পূর্ণবর্গ নয়।
:::
:::

::: tip
কোনো সংখ্যা পূর্ণবর্গ কি না বুঝতে তার ঠিক আগের ও পরের বর্গসংখ্যা খোঁজো। পরপর দুটি সংখ্যার বর্গের মাঝখানে পড়লে সেটি পূর্ণবর্গ নয়।
:::

### বর্গসংখ্যার ধর্ম

::: task সারণির খালি ঘর পূরণ (পাঠ্যবই পৃষ্ঠা ২)
$1$ থেকে $20$ পর্যন্ত সংখ্যার বর্গের সারণিতে $4,\ 7,\ 10,\ 12,\ 15,\ 20$-এর বর্গের ঘর খালি আছে। পূরণ করো।

::: sol
$$\begin{aligned}
4^2&=4\times4=16 & \qquad 7^2&=7\times7=49\\
10^2&=10\times10=100 & 12^2&=12\times12=144\\
15^2&=15\times15=225 & 20^2&=20\times20=400
\end{aligned}$$

পূর্ণ সারণি (মোটা অক্ষরের বর্গগুলো খালি ঘরে বসেছে):

| সংখ্যা | বর্গ | সংখ্যা | বর্গ | সংখ্যা | বর্গ | সংখ্যা | বর্গ |
|---|---|---|---|---|---|---|---|
| $1$ | $1$ | $6$ | $36$ | $11$ | $121$ | $16$ | $256$ |
| $2$ | $4$ | $7$ | $\mathbf{49}$ | $12$ | $\mathbf{144}$ | $17$ | $289$ |
| $3$ | $9$ | $8$ | $64$ | $13$ | $169$ | $18$ | $324$ |
| $4$ | $\mathbf{16}$ | $9$ | $81$ | $14$ | $196$ | $19$ | $361$ |
| $5$ | $25$ | $10$ | $\mathbf{100}$ | $15$ | $\mathbf{225}$ | $20$ | $\mathbf{400}$ |
:::
:::

এবার বর্গগুলোর শুধু **শেষ অঙ্ক** (একক স্থানীয় অঙ্ক) দেখো: $1, 4, 9, 6, 5, 6, 9, 4, 1, 0$। $11$ থেকে $20$-এর বেলায় ঠিক একই অঙ্কগুলো আবার আসে। $2, 3, 7, 8$ একবারও আসেনি।

::: concept কেন শুধু এই কয়টি অঙ্ক?
গুণফলের শেষ অঙ্ক ঠিক হয় কেবল সংখ্যা দুটির শেষ অঙ্ক দিয়ে। যেমন $13\times13$ করার সময় প্রথমেই $3\times3=9$ বসে শেষে, তাই $13^2=169$-এর শেষেও $9$। শেষ অঙ্ক হতে পারে মাত্র দশটি ($0$ থেকে $9$)। ওই দশটির বর্গ দেখলেই সব সংখ্যার বর্গের শেষ অঙ্ক জানা হয়ে যায়।
:::

::: fig চিত্র: সংখ্যার শেষ অঙ্ক থেকে তার বর্গের শেষ অঙ্ক
<svg viewBox="0 0 370 262" width="330" class="anim">
<text x="70" y="18" class="bn small" text-anchor="middle">সংখ্যার শেষ অঙ্ক</text><text x="300" y="18" class="bn small" text-anchor="middle">বর্গের শেষ অঙ্ক</text>
<circle cx="70" cy="46" r="15" class="fillW sA s1"/><text x="70" y="51" class="num b s1" text-anchor="middle">0</text>
<line x1="92" y1="46" x2="270" y2="46" class="arrow sA s1"/>
<rect x="282" y="31" width="36" height="30" rx="7" class="fillA sA s1"/><text x="300" y="51" class="num b s1" text-anchor="middle">0</text>
<circle cx="48" cy="84" r="15" class="fillW sB s2"/><text x="48" y="89" class="num b s2" text-anchor="middle">1</text>
<circle cx="92" cy="84" r="15" class="fillW sB s2"/><text x="92" y="89" class="num b s2" text-anchor="middle">9</text>
<line x1="114" y1="84" x2="270" y2="84" class="arrow sB s2"/>
<rect x="282" y="69" width="36" height="30" rx="7" class="fillB sB s2"/><text x="300" y="89" class="num b s2" text-anchor="middle">1</text>
<circle cx="48" cy="122" r="15" class="fillW sC s3"/><text x="48" y="127" class="num b s3" text-anchor="middle">2</text>
<circle cx="92" cy="122" r="15" class="fillW sC s3"/><text x="92" y="127" class="num b s3" text-anchor="middle">8</text>
<line x1="114" y1="122" x2="270" y2="122" class="arrow sC s3"/>
<rect x="282" y="107" width="36" height="30" rx="7" class="fillC sC s3"/><text x="300" y="127" class="num b s3" text-anchor="middle">4</text>
<circle cx="48" cy="160" r="15" class="fillW sD s4"/><text x="48" y="165" class="num b s4" text-anchor="middle">3</text>
<circle cx="92" cy="160" r="15" class="fillW sD s4"/><text x="92" y="165" class="num b s4" text-anchor="middle">7</text>
<line x1="114" y1="160" x2="270" y2="160" class="arrow sD s4"/>
<rect x="282" y="145" width="36" height="30" rx="7" class="fillD sD s4"/><text x="300" y="165" class="num b s4" text-anchor="middle">9</text>
<circle cx="48" cy="198" r="15" class="fillW sA s5"/><text x="48" y="203" class="num b s5" text-anchor="middle">4</text>
<circle cx="92" cy="198" r="15" class="fillW sA s5"/><text x="92" y="203" class="num b s5" text-anchor="middle">6</text>
<line x1="114" y1="198" x2="270" y2="198" class="arrow sA s5"/>
<rect x="282" y="183" width="36" height="30" rx="7" class="fillA sA s5"/><text x="300" y="203" class="num b s5" text-anchor="middle">6</text>
<circle cx="70" cy="236" r="15" class="fillW sB s6"/><text x="70" y="241" class="num b s6" text-anchor="middle">5</text>
<line x1="92" y1="236" x2="270" y2="236" class="arrow sB s6"/>
<rect x="282" y="221" width="36" height="30" rx="7" class="fillB sB s6"/><text x="300" y="241" class="num b s6" text-anchor="middle">5</text>
</svg>
:::

::: formula বর্গসংখ্যার একক স্থানীয় অঙ্ক
পূর্ণবর্গ সংখ্যার একক স্থানে কেবল $0, 1, 4, 5, 6$ বা $9$ থাকতে পারে; $2, 3, 7$ বা $8$ কখনো থাকে না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২)
১। কোনো সংখ্যার একক স্থানীয় অঙ্ক $0, 1, 4, 5, 6, 9$ হলেই কি সেটি বর্গসংখ্যা হবে?

২। কোনগুলো পূর্ণবর্গ: $2062,\ 1057,\ 23453,\ 33333,\ 1068,\ 3969,\ 14161$?

৩। এমন পাঁচটি সংখ্যা লেখো, যাদের একক স্থানের অঙ্ক দেখেই বলা যায় সেগুলো বর্গসংখ্যা নয়।

::: sol
**১।** না। যেমন $11$-এর শেষে $1$, কিন্তু $3^2=9$ ও $4^2=16$-এর মাঝে পড়ে বলে $11$ বর্গসংখ্যা নয়। একইভাবে $10, 14, 15, 26, 19$-এর শেষ অঙ্ক যথাক্রমে $0, 4, 5, 6, 9$, অথচ কোনোটিই বর্গসংখ্যা নয়। শেষ অঙ্ক এগুলোর একটি হলে সংখ্যাটি বর্গসংখ্যা *হতে পারে*, তবে *হবেই* এমন নয়।

**২।** আগে শেষ অঙ্ক দেখে বাছাই করি।

| সংখ্যা | শেষ অঙ্ক | সিদ্ধান্ত |
|---|---|---|
| $2062$ | $2$ | পূর্ণবর্গ নয় |
| $1057$ | $7$ | পূর্ণবর্গ নয় |
| $23453$ | $3$ | পূর্ণবর্গ নয় |
| $33333$ | $3$ | পূর্ণবর্গ নয় |
| $1068$ | $8$ | পূর্ণবর্গ নয় |
| $3969$ | $9$ | হতে পারে, যাচাই দরকার |
| $14161$ | $1$ | হতে পারে, যাচাই দরকার |

*$3969$ যাচাই:* $60^2=3600$ আর $70^2=4900$, তাই বর্গমূল থাকলে তা $60$ ও $70$-এর মাঝে। বর্গের শেষে $9$ হলে সংখ্যার শেষে $3$ বা $7$ থাকে। তাই দেখার মতো সংখ্যা কেবল $63$ ও $67$। $63\times63=3969$, মিলে গেল।

*$14161$ যাচাই:* $110^2=12100$ আর $120^2=14400$, তাই বর্গমূল থাকলে তা $110$ ও $120$-এর মাঝে। শেষে $1$, তাই সংখ্যাটির শেষে $1$ বা $9$; অর্থাৎ $111$ বা $119$। $14161$ সংখ্যাটি $14400$-এর কাছে, তাই $119$ আগে দেখি: $119\times119=14161$, মিলে গেল।

**উত্তর:** পূর্ণবর্গ $3969\ (=63^2)$ এবং $14161\ (=119^2)$।

**৩।** শেষে $2, 3, 7$ বা $8$ আছে এমন যেকোনো পাঁচটি সংখ্যা লেখো। যেমন $52$, $143$, $267$, $1008$, $3582$ সংখ্যাগুলোর কোনোটিই বর্গসংখ্যা নয়।
:::
:::
