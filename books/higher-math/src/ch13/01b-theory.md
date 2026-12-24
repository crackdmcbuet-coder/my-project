### সংজ্ঞা ৪ ও ৫: একতলীয় ও নৈকতলীয় রেখা

::: concept এক টুকরা কার্ডবোর্ডের পরীক্ষা
দুটি সোজা কাঠি শূন্যে ধরো। এক টুকরা শক্ত চ্যাপ্টা কার্ডবোর্ড কি এমনভাবে বসানো যায়, যাতে দুটি কাঠিই পুরোপুরি তার গায়ে লেগে থাকে? গেলে কাঠি দুটি একতলীয়, কোনোভাবেই না গেলে নৈকতলীয়।
:::

::: formula সংজ্ঞা ৪: একতলীয় রেখা (Coplanar straight lines)
একাধিক সরলরেখা একই সমতলে থাকলে, অথবা তাদের **সবগুলোর মধ্য দিয়ে একটি সমতল আঁকা সম্ভব** হলে, তাদের **একতলীয় রেখা** বলে।
:::

মূল ঘনকে $AB$ ও $CD$ দুটিই $ABCD$ সমতলে, তাই তারা একতলীয়। কিন্তু $EF$ এই সমতলে নেই; $AB$, $CD$, $EF$ তিনটি একসাথে একতলীয় নয়।

::: fig চিত্র: একতলীয় রেখা: বাঁয়ে একই পৃষ্ঠে, ডানে ঘনকের ভিতর দিয়ে যাওয়া তলে
<svg viewBox="0 0 580 280" width="540">
<polygon points="200,90 60,90 60,230 200,230" class="nostroke fillA"/>
<line x1="60" y1="90" x2="60" y2="230" class="thin"/>
<line x1="200" y1="230" x2="200" y2="90" class="thin"/>
<line x1="114" y1="36" x2="254" y2="36" class="thin"/>
<line x1="254" y1="176" x2="114" y2="176" class="thin dash"/>
<line x1="114" y1="176" x2="114" y2="36" class="thin dash"/>
<line x1="200" y1="90" x2="254" y2="36" class="thin"/>
<line x1="60" y1="90" x2="114" y2="36" class="thin"/>
<line x1="200" y1="230" x2="254" y2="176" class="thin"/>
<line x1="60" y1="230" x2="114" y2="176" class="thin dash"/>
<line x1="200" y1="90" x2="60" y2="90" class="thick sA"/>
<line x1="60" y1="230" x2="200" y2="230" class="thick sA"/>
<line x1="254" y1="36" x2="254" y2="176" class="thick sB"/>
<text x="213" y="107" class="lbl" text-anchor="middle">A</text>
<text x="46" y="92" class="lbl" text-anchor="middle">B</text>
<text x="46" y="238" class="lbl" text-anchor="middle">C</text>
<text x="212" y="246" class="lbl" text-anchor="middle">D</text>
<text x="268" y="184" class="lbl" text-anchor="middle">E</text>
<text x="267" y="34" class="lbl" text-anchor="middle">F</text>
<text x="101" y="32" class="lbl" text-anchor="middle">G</text>
<text x="157" y="268" class="bn" text-anchor="middle">AB ও CD একতলীয়; EF সেই তলের বাইরে</text>
<polygon points="350,90 350,230 544,176 544,36" class="nostroke fillD"/>
<line x1="490" y1="90" x2="350" y2="90" class="thin"/>
<line x1="350" y1="230" x2="490" y2="230" class="thin"/>
<line x1="490" y1="230" x2="490" y2="90" class="thin"/>
<line x1="404" y1="36" x2="544" y2="36" class="thin"/>
<line x1="544" y1="176" x2="404" y2="176" class="thin dash"/>
<line x1="404" y1="176" x2="404" y2="36" class="thin dash"/>
<line x1="490" y1="90" x2="544" y2="36" class="thin"/>
<line x1="350" y1="90" x2="404" y2="36" class="thin"/>
<line x1="490" y1="230" x2="544" y2="176" class="thin"/>
<line x1="350" y1="230" x2="404" y2="176" class="thin dash"/>
<line x1="350" y1="90" x2="350" y2="230" class="thick sD"/>
<line x1="544" y1="36" x2="544" y2="176" class="thick sD"/>
<text x="503" y="107" class="lbl" text-anchor="middle">A</text>
<text x="336" y="92" class="lbl" text-anchor="middle">B</text>
<text x="336" y="238" class="lbl" text-anchor="middle">C</text>
<text x="502" y="246" class="lbl" text-anchor="middle">D</text>
<text x="558" y="184" class="lbl" text-anchor="middle">E</text>
<text x="557" y="34" class="lbl" text-anchor="middle">F</text>
<text x="391" y="32" class="lbl" text-anchor="middle">G</text>
<line x1="350" y1="90" x2="544" y2="36" class="thin sD"/>
<line x1="350" y1="230" x2="544" y2="176" class="thin dash sD"/>
<text x="447" y="268" class="bn" text-anchor="middle">BC ও EF একতলীয় (তল BCEF)</text>
</svg>
:::

::: warn
“একই পৃষ্ঠে নেই, তাই একতলীয় নয়” এমন ভেবো না। $BC$ ও $EF$ ঘনকের কোনো একটি পৃষ্ঠে একসাথে নেই, তবু $BCEF$ নামের তেরছা সমতলটি দুটির মধ্য দিয়েই যায়; তাই তারা একতলীয়। সমতলটি আঁকা **সম্ভব** কি না, সেটিই আসল প্রশ্ন।
:::

::: formula সংজ্ঞা ৫: নৈকতলীয় রেখা (Skew or non coplanar lines)
একাধিক সরলরেখা একই সমতলে না থাকলে, এবং তাদের মধ্য দিয়ে **কোনো একটি সমতল আঁকা সম্ভব না** হলে, তাদের **নৈকতলীয় রেখা** বলে।
:::

::: example উদাহরণ (নিজেদের): কেন $AB$ ও $EF$ নৈকতলীয়
মূল ঘনকে দেখাও যে, $AB$ ও $EF$ একই সমতলে থাকতে পারে না।

::: sol
1. ধরি, $AB$ ও $EF$ দুটিই একটি সমতলে আছে। তাহলে $A$, $B$, $F$, $E$ চারটি বিন্দুই সেই সমতলে।
2. $A$, $B$, $F$ একই সরলরেখায় নেই। একই রেখায় নয় এমন তিনটি বিন্দু দিয়ে একটিই সমতল যায়; এখানে সেটি উপরের পৃষ্ঠ $ABGF$।
3. সুতরাং $E$ বিন্দুকেও $ABGF$ সমতলে থাকতে হবে। কিন্তু $E$ আছে $F$ এর ঠিক নিচে, ঘনকের তলার পৃষ্ঠে। তাই এটি অসম্ভব।

$\therefore AB$ ও $EF$ নৈকতলীয়। **(দেখানো হলো)**

::: fig চিত্র: $A$, $B$, $F$ ঠিক করে দেয় তল $ABGF$, কিন্তু $E$ তার বাইরে
<svg viewBox="0 0 420 256" width="390" class="anim">
<polygon points="60,90 200,90 254,36 114,36" class="nostroke fillA s2"/>
<line x1="60" y1="90" x2="60" y2="230" class="thin"/>
<line x1="60" y1="230" x2="200" y2="230" class="thin"/>
<line x1="200" y1="230" x2="200" y2="90" class="thin"/>
<line x1="114" y1="36" x2="254" y2="36" class="thin"/>
<line x1="254" y1="176" x2="114" y2="176" class="thin dash"/>
<line x1="114" y1="176" x2="114" y2="36" class="thin dash"/>
<line x1="200" y1="90" x2="254" y2="36" class="thin"/>
<line x1="60" y1="90" x2="114" y2="36" class="thin"/>
<line x1="200" y1="230" x2="254" y2="176" class="thin"/>
<line x1="60" y1="230" x2="114" y2="176" class="thin dash"/>
<line x1="200" y1="90" x2="60" y2="90" class="thick sA"/>
<line x1="254" y1="36" x2="254" y2="176" class="thick sB"/>
<text x="213" y="107" class="lbl" text-anchor="middle">A</text>
<text x="46" y="92" class="lbl" text-anchor="middle">B</text>
<text x="46" y="238" class="lbl" text-anchor="middle">C</text>
<text x="212" y="246" class="lbl" text-anchor="middle">D</text>
<text x="268" y="184" class="lbl" text-anchor="middle">E</text>
<text x="267" y="34" class="lbl" text-anchor="middle">F</text>
<text x="101" y="32" class="lbl" text-anchor="middle">G</text>
<circle cx="254" cy="176" r="4" class="dot s3"/>
<line x1="300" y1="140" x2="264" y2="170" class="arrow hl s3"/>
<text x="304" y="120" class="bn small tB s3" text-anchor="start">E এই তলে নেই</text>
<text x="304" y="64" class="bn small tA s2" text-anchor="start">A, B, F দিয়ে</text>
<text x="304" y="82" class="bn small tA s2" text-anchor="start">একমাত্র তল ABGF</text>
</svg>
:::
:::
:::

**হাতে-কলমে:** একটি পেনসিলের উপর আরেকটি আড়াআড়ি রেখে যোগ বা গুণ চিহ্নের মতো বানাও। উপর থেকে দেখলে মনে হয় তারা ছেদ করেছে, কিন্তু পাশ থেকে দেখলে বোঝা যায় একটি আরেকটির উপরে। তাদের মাঝরেখা দুটি কখনো মেলে না, আবার সমান্তরালও নয়; অর্থাৎ নৈকতলীয়।

::: fig চিত্র: আড়াআড়ি রাখা দুটি পেনসিল: উপর থেকে ও পাশ থেকে
<svg viewBox="0 0 540 206" width="500" class="anim">
<rect x="30" y="86" width="150" height="18" class="fillA sA s1"/><polygon points="180,86 180,104 204,95" class="fillW sA s1"/>
<rect x="96" y="40" width="18" height="128" class="fillB sB s2"/><polygon points="96,40 114,40 105,16" class="fillW sB s2"/>
<text x="108" y="196" class="bn small" text-anchor="middle">উপর থেকে: যোগচিহ্ন</text>
<rect x="270" y="110" width="150" height="24" class="fillA sA s1"/><polygon points="420,110 420,134 448,122" class="fillW sA s1"/>
<circle cx="345" cy="98" r="12" class="fillB sB s2"/>
<line x1="256" y1="122" x2="462" y2="122" class="dash thin aux s3"/>
<circle cx="345" cy="98" r="2.5" class="dot s3"/>
<line x1="357" y1="98" x2="490" y2="98" class="thin dash hl s3"/>
<line x1="480" y1="99" x2="480" y2="121" class="thin arrow2 s3"/>
<line x1="462" y1="122" x2="490" y2="122" class="dash thin aux s3"/>
<text x="492" y="114" class="bn small tB s3" text-anchor="start">ফাঁক</text>
<text x="362" y="196" class="bn small" text-anchor="middle">পাশ থেকে: একটি আরেকটির উপরে</text>
</svg>
:::

### সংজ্ঞা ৬: সমান্তরাল সরলরেখা

::: formula সংজ্ঞা ৬: সমান্তরাল সরলরেখা (Parallel lines)
দুটি **একতলীয়** সরলরেখা যদি পরস্পরকে ছেদ না করে, অর্থাৎ তাদের কোনো **সাধারণ বিন্দু না থাকে**, তবে তারা **সমান্তরাল**।
:::

শর্ত দুটি: (১) একতলীয় হতে হবে, (২) সাধারণ বিন্দু থাকবে না। মূল ঘনকে $AB$ ও $CD$ দুটি শর্তই মানে, তাই $AB\parallel CD$।

::: warn
শূন্যে “কখনো মেলে না” মানেই সমান্তরাল নয়। $AB$ ও $EF$ যত বাড়াও মিলবে না, তবু তারা সমান্তরাল নয়, কারণ তারা একতলীয়ই নয়। সংজ্ঞা লিখতে গিয়ে “একতলীয়” শব্দটি বাদ দিলে সংজ্ঞাটি ভুল হয়ে যায়।
:::

::: compare তিন জোড়া রেখার তুলনা
| প্রশ্ন | ছেদকারী ($AB$, $AF$) | সমান্তরাল ($AB$, $CD$) | নৈকতলীয় ($AB$, $EF$) |
|---|---|---|---|
| একতলীয়? | হ্যাঁ | হ্যাঁ | না |
| সাধারণ বিন্দু | একটি ($A$) | নেই | নেই |
| কার্ডবোর্ড বসে? | বসে | বসে | বসে না |
:::

::: example উদাহরণ (নিজেদের): $AB$ এর সাথে বাকি ১১টি ধার
মূল ঘনকের (আড়ালের শীর্ষ $H$) বাকি $11$টি ধারের মধ্যে কোনগুলো $AB$ কে ছেদ করে, কোনগুলো $AB$ এর সমান্তরাল, আর কোনগুলো $AB$ এর সাথে নৈকতলীয়?

::: sol
::: steps দুটি রেখা যাচাইয়ের নিয়ম
1. **সাধারণ বিন্দু আছে?** রেখা দুটি বাড়ালে কোথাও মিললে তারা ছেদকারী।
2. **না থাকলে, দিক কি এক?** এক হলে তারা একতলীয় ও সমান্তরাল।
3. **বিন্দুও নেই, দিকও আলাদা?** তাহলে নৈকতলীয়।
:::

- **ছেদ করে:** $A$ বিন্দুতে $AD$, $AF$ এবং $B$ বিন্দুতে $BC$, $BG$; মোট $4$টি।
- **সমান্তরাল:** $CD$, $GF$, $HE$; মোট $3$টি।
- **নৈকতলীয়:** $DE$, $CH$, $EF$, $GH$; মোট $4$টি।

::: fig চিত্র: $AB$ এর সাপেক্ষে ঘনকের ধারগুলো
<svg viewBox="0 0 500 256" width="450">
<line x1="200" y1="90" x2="60" y2="90" class="thin"/>
<line x1="60" y1="230" x2="200" y2="230" class="thick sA"/>
<line x1="114" y1="36" x2="254" y2="36" class="thick sA"/>
<line x1="254" y1="176" x2="114" y2="176" class="thick sA dash"/>
<line x1="200" y1="230" x2="200" y2="90" class="thick sC"/>
<line x1="200" y1="90" x2="254" y2="36" class="thick sC"/>
<line x1="60" y1="90" x2="60" y2="230" class="thick sC"/>
<line x1="60" y1="90" x2="114" y2="36" class="thick sC"/>
<line x1="200" y1="230" x2="254" y2="176" class="thick sB"/>
<line x1="60" y1="230" x2="114" y2="176" class="thick sB dash"/>
<line x1="254" y1="36" x2="254" y2="176" class="thick sB"/>
<line x1="114" y1="176" x2="114" y2="36" class="thick sB dash"/>
<text x="213" y="107" class="lbl" text-anchor="middle">A</text>
<text x="46" y="92" class="lbl" text-anchor="middle">B</text>
<text x="46" y="238" class="lbl" text-anchor="middle">C</text>
<text x="212" y="246" class="lbl" text-anchor="middle">D</text>
<text x="268" y="184" class="lbl" text-anchor="middle">E</text>
<text x="267" y="34" class="lbl" text-anchor="middle">F</text>
<text x="101" y="32" class="lbl" text-anchor="middle">G</text>
<text x="101" y="170" class="lbl tD" text-anchor="middle">H</text>
<line x1="60" y1="90" x2="200" y2="90" class="thick"/>
<line x1="296" y1="80" x2="330" y2="80" class="thick "/>
<text x="338" y="85" class="bn" text-anchor="start">AB নিজে</text>
<line x1="296" y1="110" x2="330" y2="110" class="thick sA"/>
<text x="338" y="115" class="bn" text-anchor="start">AB এর সমান্তরাল</text>
<line x1="296" y1="140" x2="330" y2="140" class="thick sC"/>
<text x="338" y="145" class="bn" text-anchor="start">AB কে ছেদ করে</text>
<line x1="296" y1="170" x2="330" y2="170" class="thick sB"/>
<text x="338" y="175" class="bn" text-anchor="start">AB এর সাথে নৈকতলীয়</text>
</svg>
:::

যাচাই: $4+3+4=11$, অর্থাৎ কোনো ধার বাদ পড়েনি।

**উত্তর:** ছেদকারী $AD, AF, BC, BG$; সমান্তরাল $CD, GF, HE$; নৈকতলীয় $DE, CH, EF, GH$
:::
:::

