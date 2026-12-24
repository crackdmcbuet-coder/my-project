## ১.৯ অন্বয় ও ফাংশনের লেখচিত্র

সূত্র বলে দেয় কোন $x$ এর জন্য কোন $y$। লেখচিত্র সেই একই কথা ছবিতে দেখায়: কোথায় মান বাড়ছে, কোথায় কমছে, কোথায় সবচেয়ে ছোট — সব এক নজরে।

::: concept ক্রমজোড় মানে ছক কাগজের একটি বিন্দু
সিনেমা হলে আসন খুঁজতে দুটি তথ্য লাগে: কোন কলাম আর কোন সারি। ছক কাগজেও তাই। $(3,2)$ মানে মূলবিন্দু থেকে ডানে $3$ ঘর, তারপর উপরে $2$ ঘর।

অন্বয় হলো ক্রমজোড়ের সেট। প্রতিটি ক্রমজোড় একটি বিন্দু, তাই অন্বয়ের সব ক্রমজোড় বসিয়ে দিলে যে ছবি পাওয়া যায়, সেটিই তার **লেখচিত্র**।
:::

::: formula অক্ষ, মূলবিন্দু ও লেখচিত্র
- $O$ বিন্দুতে পরস্পর লম্ব দুটি সরলরেখা $XOX'$ ও $YOY'$ নেওয়া হয়।
- $XOX'$ হলো **$x$ অক্ষ**, $YOY'$ হলো **$y$ অক্ষ**, আর ছেদবিন্দু $O$ হলো **মূলবিন্দু** $(0,0)$।
- $y=f(x)$ এর লেখচিত্র হলো $\{(x,y): x\in \text{ডোম } f,\ y=f(x)\}$ সেটের সব বিন্দু। $x$ স্বাধীন চলক, $y$ অধীন চলক।
:::

::: fig চিত্র: $P(3,2)$ ও $Q(-2,-1)$ বিন্দু স্থাপন
<svg viewBox="-6 -4 326 262" width="320" class="anim">
<path d="M22 22V232 M52 22V232 M82 22V232 M112 22V232 M142 22V232 M172 22V232 M202 22V232 M232 22V232 M262 22V232 M292 22V232 M22 232H292 M22 202H292 M22 172H292 M22 142H292 M22 112H292 M22 82H292 M22 52H292 M22 22H292" class="grid"/>
<rect x="239" y="64" width="51" height="16" class="fillW nostroke"/>
<rect x="43.5" y="178" width="65" height="16" class="fillW nostroke"/>
<line x1="16" y1="142" x2="300" y2="142" class="axis arrow2 s1"/>
<line x1="142" y1="238" x2="142" y2="14" class="axis arrow2 s1"/>
<text x="308" y="147" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="147" class="lbl s1" text-anchor="middle">X′</text>
<text x="154" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="156" y="244" class="lbl s1" text-anchor="middle">Y′</text>
<text x="133" y="157" class="lbl s1" text-anchor="middle">O</text>
<line x1="52" y1="139" x2="52" y2="145" class="axis s1"/>
<text x="52" y="157" class="num small s1" text-anchor="middle">−3</text>
<line x1="112" y1="139" x2="112" y2="145" class="axis s1"/>
<text x="112" y="157" class="num small s1" text-anchor="middle">−1</text>
<line x1="172" y1="139" x2="172" y2="145" class="axis s1"/>
<text x="172" y="157" class="num small s1" text-anchor="middle">1</text>
<line x1="202" y1="139" x2="202" y2="145" class="axis s1"/>
<text x="202" y="157" class="num small s1" text-anchor="middle">2</text>
<line x1="232" y1="139" x2="232" y2="145" class="axis s1"/>
<text x="232" y="157" class="num small s1" text-anchor="middle">3</text>
<line x1="262" y1="139" x2="262" y2="145" class="axis s1"/>
<text x="262" y="157" class="num small s1" text-anchor="middle">4</text>
<line x1="139" y1="202" x2="145" y2="202" class="axis s1"/>
<text x="136" y="206" class="num small s1" text-anchor="end">−2</text>
<line x1="139" y1="112" x2="145" y2="112" class="axis s1"/>
<text x="136" y="116" class="num small s1" text-anchor="end">1</text>
<line x1="139" y1="82" x2="145" y2="82" class="axis s1"/>
<text x="136" y="86" class="num small s1" text-anchor="end">2</text>
<line x1="139" y1="52" x2="145" y2="52" class="axis s1"/>
<text x="136" y="56" class="num small s1" text-anchor="end">3</text>
<line x1="232" y1="142" x2="232" y2="82" class="dash aux s2"/>
<line x1="142" y1="82" x2="232" y2="82" class="dash aux s3"/>
<circle cx="232" cy="82" r="3.2" class="dot s4"/>
<text x="240" y="76" class="num s4" text-anchor="start">P(3, 2)</text>
<line x1="82" y1="142" x2="82" y2="172" class="dash aux s5"/>
<line x1="142" y1="172" x2="82" y2="172" class="dash aux s5"/>
<circle cx="82" cy="172" r="3.2" class="dot s6"/>
<text x="76" y="190" class="num s6" text-anchor="middle">Q(−2, −1)</text>
</svg>
:::

::: steps যেকোনো লেখচিত্র আঁকার ধাপ
1. **তালিকা করো:** $a\le x\le b$ ব্যবধি থেকে $x$ এর কয়েকটি সুবিধাজনক মান নিয়ে প্রতিটির জন্য $y$ বের করো।
2. **অক্ষ ও একক ঠিক করো:** $XOX'$ ও $YOY'$ আঁকো। ছক কাগজের কত ঘরকে $1$ একক ধরলে, তা লিখে রাখো।
3. **বিন্দু বসাও:** তালিকার প্রতিটি $(x,y)$ বিন্দু $xy$ সমতলে বসাও।
4. **যোগ করো:** বিন্দুগুলো এক রেখায় থাকলে রুলার দিয়ে, বাঁক থাকলে মসৃণ বক্ররেখায় যোগ করো।
:::

::: warn বিন্দু যোগ করার আগে ডোমেন দেখো
ডোমেন যদি শুধু বিচ্ছিন্ন কয়েকটি সংখ্যা হয়, যেমন $\{-1,0,1,2\}$, তবে লেখচিত্র কেবল সেই কয়টি আলাদা বিন্দু; রেখা টেনে যোগ করা ভুল। ডোমেন $R$ বা কোনো ব্যবধি হলে তবেই মাঝের বিন্দুগুলোও থাকে এবং যোগ করা যায়।
:::

### লেখচিত্র দেখে ফাংশন চেনা

::: concept খাড়া রেখা কী জিজ্ঞেস করে?
ফাংশনের শর্ত হলো একটি $x$ এর জন্য একটিমাত্র $y$। একই $x$ এর সব বিন্দু থাকে একটি খাড়া রেখার উপর। যেমন $(3,1)$ ও $(3,5)$ দুটিই $x=3$ রেখায়। তাই কোনো খাড়া রেখা লেখচিত্রকে দুবার ছুঁলে বুঝবে, একটি $x$ এর দুটি $y$ আছে।
:::

::: formula উল্লম্ব রেখা পরীক্ষা
$y$ অক্ষের সমান্তরাল **প্রতিটি** রেখা যদি লেখচিত্রকে **সর্বাধিক একটি** বিন্দুতে ছেদ করে, তবে অন্বয়টি ফাংশন (যেখানে $y$ কে $x$ এর উপর নির্ভরশীল ধরা হয়)।

এমন একটিও রেখা পাওয়া গেলে যা দুই বা তার বেশি বিন্দুতে ছেদ করে, অন্বয়টি ফাংশন নয়।
:::

::: fig চিত্র: চারটি লেখচিত্রে উল্লম্ব রেখা পরীক্ষা
<svg viewBox="0 0 680 199" width="600" class="anim">
<line x1="12" y1="86.5" x2="158" y2="86.5" class="axis arrow2 s1"/>
<line x1="85" y1="159" x2="85" y2="14" class="axis arrow2 s1"/>
<line x1="33" y1="130.5" x2="145" y2="32.5" pathLength="1" class="draw thick sA s2"/>
<line x1="111" y1="20.5" x2="111" y2="152.5" class="dash hl s3"/>
<circle cx="111" cy="62.2" r="3.4" class="dot s3"/>
<text x="85" y="184.5" class="bn tC s3" text-anchor="middle">১ বার ছেদ: ফাংশন</text>
<line x1="182" y1="86.5" x2="328" y2="86.5" class="axis arrow2 s1"/>
<line x1="255" y1="159" x2="255" y2="14" class="axis arrow2 s1"/>
<path d="M203 28.5 Q255 194.5 307 28.5" pathLength="1" class="draw thick sA s4"/>
<line x1="281" y1="20.5" x2="281" y2="152.5" class="dash hl s5"/>
<circle cx="281" cy="90.8" r="3.4" class="dot s5"/>
<text x="255" y="184.5" class="bn tC s5" text-anchor="middle">১ বার ছেদ: ফাংশন</text>
<line x1="352" y1="86.5" x2="498" y2="86.5" class="axis arrow2 s1"/>
<line x1="425" y1="159" x2="425" y2="14" class="axis arrow2 s1"/>
<circle cx="425" cy="86.5" r="50" pathLength="1" class="draw thick sA s6"/>
<line x1="451" y1="20.5" x2="451" y2="152.5" class="dash hl s7"/>
<circle cx="451" cy="43.8" r="3.4" class="dot s7"/>
<circle cx="451" cy="129.2" r="3.4" class="dot s7"/>
<text x="425" y="184.5" class="bn tB s7" text-anchor="middle">২ বার ছেদ: ফাংশন নয়</text>
<line x1="522" y1="86.5" x2="668" y2="86.5" class="axis arrow2 s1"/>
<line x1="595" y1="159" x2="595" y2="14" class="axis arrow2 s1"/>
<path d="M655 32.5 Q535 86.5 655 140.5" pathLength="1" class="draw thick sA s8"/>
<line x1="621" y1="20.5" x2="621" y2="152.5" class="dash hl s9"/>
<circle cx="621" cy="51" r="3.4" class="dot s9"/>
<circle cx="621" cy="122" r="3.4" class="dot s9"/>
<text x="595" y="184.5" class="bn tB s9" text-anchor="middle">২ বার ছেদ: ফাংশন নয়</text>
</svg>
:::

::: example বাড়তি উদাহরণ ১ (বিন্দু থেকে সিদ্ধান্ত)
$S_1=\{(-1,2),(0,1),(1,2),(2,5)\}$ এবং $S_2=\{(1,0),(2,1),(2,-1),(5,2)\}$। লেখচিত্রের সাহায্যে কোনটি ফাংশন?

::: sol
**$S_1$:** চারটি বিন্দুর $x$ স্থানাঙ্ক $-1,0,1,2$, সব আলাদা। তাই কোনো খাড়া রেখায় একটির বেশি বিন্দু নেই। $(-1,2)$ ও $(1,2)$ একই *অনুভূমিক* রেখায় আছে, তাতে সমস্যা নেই।

**$S_2$:** $(2,1)$ ও $(2,-1)$ দুটিই $x=2$ খাড়া রেখায় আছে। অর্থাৎ $x=2$ এর দুটি $y$।

**উত্তর:** $S_1$ ফাংশন, $S_2$ ফাংশন নয়।
:::
:::

::: tip অনুভূমিক রেখা দিয়ে এক-এক যাচাই
লেখচিত্রটি ফাংশনের হলে এবার *অনুভূমিক* রেখা টানো। প্রতিটি অনুভূমিক রেখা সর্বাধিক একবার ছেদ করলে ফাংশনটি এক-এক, কারণ তখন একই $y$ দুটি ভিন্ন $x$ থেকে আসে না।
:::

### সরলরৈখিক ফাংশন

::: concept রিকশাভাড়া
রিকশায় উঠলেই $20$ টাকা, তারপর প্রতি কিলোমিটারে $15$ টাকা। $x$ কিলোমিটারের ভাড়া $y=15x+20$ টাকা। $x$ যতবার $1$ বাড়ে, $y$ ততবার *সমান* $15$ বাড়ে। সমান হারে ওঠে বলেই লেখচিত্র সোজা রেখা।
:::

::: formula সরলরৈখিক ফাংশন (Linear Function)
$$f(x)=mx+b \qquad (m,\ b \text{ বাস্তব সংখ্যা})$$
লেখচিত্র একটি সরলরেখা; এর **ঢাল** $m$ এবং **$y$ অক্ষের ছেদক** $b$, অর্থাৎ রেখাটি $(0,b)$ বিন্দু দিয়ে যায়।
:::

**কেন এমন হয়?** $x=0$ বসালে $f(0)=m\cdot 0+b=b$, তাই রেখাটি $y$ অক্ষকে $(0,b)$ বিন্দুতে ছেদ করে। আর রেখার যেকোনো দুটি বিন্দু $(x_1,y_1)$, $(x_2,y_2)$ নিলে

$$\frac{y_2-y_1}{x_2-x_1}=\frac{(mx_2+b)-(mx_1+b)}{x_2-x_1}=\frac{m(x_2-x_1)}{x_2-x_1}=m \qquad (x_1\ne x_2)$$

যে দুটি বিন্দুই নাও, অনুপাত একই থাকে। এটিই ঢাল: $x$ এক ঘর ডানে গেলে $y$ যত ঘর বদলায়।

::: fig চিত্র: ঢালের চিহ্ন দেখে রেখার দিক
<svg viewBox="0 0 510 199" width="460" class="anim">
<line x1="12" y1="86.5" x2="158" y2="86.5" class="axis arrow2 s1"/>
<line x1="85" y1="159" x2="85" y2="14" class="axis arrow2 s1"/>
<line x1="31" y1="152.5" x2="118.8" y2="20.9" pathLength="1" class="draw thick sC s2"/>
<text x="85" y="184.5" class="bn s2" text-anchor="middle">m &gt; 0 : ডানে উঠছে</text>
<line x1="182" y1="86.5" x2="328" y2="86.5" class="axis arrow2 s1"/>
<line x1="255" y1="159" x2="255" y2="14" class="axis arrow2 s1"/>
<line x1="221.2" y1="20.9" x2="309" y2="152.5" pathLength="1" class="draw thick sB s3"/>
<text x="255" y="184.5" class="bn s3" text-anchor="middle">m &lt; 0 : ডানে নামছে</text>
<line x1="352" y1="86.5" x2="498" y2="86.5" class="axis arrow2 s1"/>
<line x1="425" y1="159" x2="425" y2="14" class="axis arrow2 s1"/>
<line x1="357.5" y1="56.5" x2="492.5" y2="56.5" pathLength="1" class="draw thick sA s4"/>
<text x="425" y="184.5" class="bn s4" text-anchor="middle">m = 0 : অনুভূমিক</text>
</svg>
:::

::: example $f(x)=3x+2$ এর লেখচিত্র (পাঠ্যবই পৃষ্ঠা ৩১)
$f(x)=mx+b$ এ $m=3$, $b=2$ নিয়ে পাওয়া ফাংশনের লেখচিত্র আঁকো।

::: sol
**ধাপ ১ (তালিকা):** $y=3x+2$ থেকে

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $3x+2$ | $-6+2$ | $-3+2$ | $0+2$ | $3+2$ | $6+2$ |
| $y$ | $-4$ | $-1$ | $2$ | $5$ | $8$ |

**ধাপ ২ (বিন্দু ও রেখা):** ছক কাগজের প্রতি ঘরকে $1$ একক ধরে $(-2,-4)$, $(-1,-1)$, $(0,2)$, $(1,5)$, $(2,8)$ বসাই। সবগুলো এক সরলরেখায় পড়ে; রুলার দিয়ে যোগ করে দুই দিকে বাড়িয়ে দিই।

**মিলিয়ে দেখা:** রেখাটি $y$ অক্ষকে $(0,2)$ বিন্দুতে কাটে, তাই $b=2$। $1$ ঘর ডানে গেলে $3$ ঘর উপরে ওঠে, তাই $m=3$।
:::
:::

::: fig চিত্র: $f(x)=3x+2$; কমলা ধাপটি ঢাল $\dfrac{3}{1}=3$ দেখাচ্ছে
<svg viewBox="-6 -4 296 372" width="330" class="anim">
<path d="M22 22V342 M42 22V342 M62 22V342 M82 22V342 M102 22V342 M122 22V342 M142 22V342 M162 22V342 M182 22V342 M202 22V342 M222 22V342 M242 22V342 M262 22V342 M22 342H262 M22 322H262 M22 302H262 M22 282H262 M22 262H262 M22 242H262 M22 222H262 M22 202H262 M22 182H262 M22 162H262 M22 142H262 M22 122H262 M22 102H262 M22 82H262 M22 62H262 M22 42H262 M22 22H262" class="grid"/>
<rect x="109" y="295" width="58" height="16" class="fillW nostroke"/>
<rect x="57" y="226" width="58" height="16" class="fillW nostroke"/>
<rect x="91" y="166" width="44" height="16" class="fillW nostroke"/>
<rect x="169" y="115" width="44" height="16" class="fillW nostroke"/>
<rect x="189" y="55" width="44" height="16" class="fillW nostroke"/>
<rect x="147.5" y="185" width="9" height="16" class="fillW nostroke"/>
<rect x="168" y="145" width="9" height="16" class="fillW nostroke"/>
<line x1="16" y1="222" x2="270" y2="222" class="axis arrow2 s1"/>
<line x1="142" y1="348" x2="142" y2="14" class="axis arrow2 s1"/>
<text x="278" y="227" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="227" class="lbl s1" text-anchor="middle">X′</text>
<text x="154" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="156" y="354" class="lbl s1" text-anchor="middle">Y′</text>
<text x="152" y="237" class="lbl s1" text-anchor="middle">O</text>
<line x1="182" y1="219" x2="182" y2="225" class="axis s1"/>
<text x="182" y="237" class="num small s1" text-anchor="middle">2</text>
<line x1="222" y1="219" x2="222" y2="225" class="axis s1"/>
<text x="222" y="237" class="num small s1" text-anchor="middle">4</text>
<line x1="139" y1="262" x2="145" y2="262" class="axis s1"/>
<text x="136" y="266" class="num small s1" text-anchor="end">−2</text>
<line x1="139" y1="142" x2="145" y2="142" class="axis s1"/>
<text x="136" y="146" class="num small s1" text-anchor="end">4</text>
<line x1="139" y1="102" x2="145" y2="102" class="axis s1"/>
<text x="136" y="106" class="num small s1" text-anchor="end">6</text>
<circle cx="102" cy="302" r="3.2" class="dot s2"/>
<text x="110" y="307" class="num s2" text-anchor="start">(−2, −4)</text>
<circle cx="122" cy="242" r="3.2" class="dot s3"/>
<text x="114" y="238" class="num s3" text-anchor="end">(−1, −1)</text>
<circle cx="142" cy="182" r="3.2" class="dot s4"/>
<text x="134" y="178" class="num s4" text-anchor="end">(0, 2)</text>
<circle cx="162" cy="122" r="3.2" class="dot s5"/>
<text x="170" y="127" class="num s5" text-anchor="start">(1, 5)</text>
<circle cx="182" cy="62" r="3.2" class="dot s6"/>
<text x="190" y="67" class="num s6" text-anchor="start">(2, 8)</text>
<line x1="90" y1="338" x2="194" y2="26" pathLength="1" class="draw s7 sA thick"/>
<line x1="142" y1="182" x2="162" y2="182" pathLength="1" class="draw hl s8"/>
<line x1="162" y1="182" x2="162" y2="122" pathLength="1" class="draw hl s9"/>
<text x="152" y="197" class="num tB s8" text-anchor="middle">1</text>
<text x="169" y="157" class="num tB s9" text-anchor="start">3</text>
</svg>
:::

::: tip দুটি বিন্দুই যথেষ্ট
সরলরেখা আঁকতে দুটি বিন্দু লাগে, তবু তৃতীয় একটি বিন্দু নাও। তিনটি এক রেখায় না পড়লে হিসাবে ভুল আছে। $x$ এর সহগ ভগ্নাংশ হলে $x$ এর এমন মান নাও যাতে হর কেটে যায়।
:::

::: example বাড়তি উদাহরণ ২ (দুটি বিন্দু থেকে ফাংশন)
একটি সরলরৈখিক ফাংশনের লেখচিত্র $(1,1)$ ও $(3,5)$ বিন্দু দিয়ে যায়। ফাংশনটি নির্ণয় করো।

::: sol
ঢাল $m=\dfrac{5-1}{3-1}=\dfrac{4}{2}=2$। তাই $f(x)=2x+b$।

$(1,1)$ রেখার উপর আছে, তাই $f(1)=1$:
$$2\cdot 1+b=1 \quad\Rightarrow\quad b=-1$$
যাচাই: $f(3)=2\cdot 3-1=5$, যা দ্বিতীয় বিন্দুর সাথে মেলে।

**উত্তর:** $f(x)=2x-1$
:::
:::
