::: goals
- সমতলে কোনো বিন্দুর কার্তেসীয় স্থানাঙ্ক কী, তা ব্যাখ্যা করতে এবং বিন্দু চিহ্নিত করতে পারবে।
- দুইটি বিন্দুর মধ্যবর্তী দূরত্ব নির্ণয় করতে পারবে।
- বিন্দুপাতন করে ত্রিভুজ ও চতুর্ভুজ আঁকতে এবং তাদের ধরন যাচাই করতে পারবে।
- বাহুর দৈর্ঘ্য থেকে ত্রিভুজ ও চতুর্ভুজের ক্ষেত্রফল নির্ণয় করতে পারবে।
- শীর্ষবিন্দুর স্থানাঙ্ক থেকে সরাসরি ত্রিভুজের ক্ষেত্রফল নির্ণয় করতে পারবে।
- সরলরেখার ঢাল কী, তা ব্যাখ্যা করতে পারবে।
- সরলরেখার সমীকরণ নির্ণয় করতে এবং তা লেখচিত্রে দেখাতে পারবে।
:::

## ১১.১ আয়তাকার কার্তেসীয় স্থানাঙ্ক ও দুই বিন্দুর মধ্যবর্তী দূরত্ব

দাবার বোর্ডে “e4” বললেই একটিমাত্র ঘর বোঝায়: কোন স্তম্ভ, আর কোন সারি। জ্যামিতিতেও একই বুদ্ধি খাটে। প্রতিটি বিন্দুকে দুটি সংখ্যা দিয়ে চেনালে জ্যামিতির প্রশ্ন বীজগণিতের হিসাবে বদলে যায়। তখন স্কেল দিয়ে না মেপেও দৈর্ঘ্য, ক্ষেত্রফল, এমনকি “ত্রিভুজটি সমকোণী কি না” বের করা যায়।

::: concept স্থানাঙ্ক জ্যামিতি কী?
জ্যামিতির যে শাখায় বিন্দু, সরলরেখা ও বক্ররেখাকে **বীজগণিতের ভাষায়** (সংখ্যা ও সমীকরণ দিয়ে) প্রকাশ করে আলোচনা করা হয়, তার নাম **স্থানাঙ্ক জ্যামিতি** (Coordinate Geometry)। এর আরেক নাম **বিশ্লেষণ জ্যামিতি** (Analytic Geometry)।

সমতলে সংখ্যা দিয়ে বিন্দু বসানোর এই পদ্ধতি চালু করেন ফরাসি গণিতবিদ **Rene Descartes** (ডেকার্তে)। তাঁর নাম থেকেই **কার্তেসীয় স্থানাঙ্ক** (Cartesian Coordinates) কথাটি এসেছে, আর তাঁকে বিশ্লেষণ জ্যামিতির প্রবর্তক বলা হয়।
:::

::: cards এক নজরে পুরো অধ্যায়: তিনটি অংশ
- **১ম অংশ: দূরত্ব**
  **১১.১** বিন্দুর ঠিকানা $(x,y)$ এবং দুই বিন্দুর মধ্যবর্তী দূরত্ব
- **২য় অংশ: ক্ষেত্রফল**
  **১১.২** বাহুর দৈর্ঘ্য ও পরিসীমা দিয়ে; **১১.৩** শীর্ষবিন্দুর স্থানাঙ্ক দিয়ে
- **৩য় অংশ: সরলরেখা**
  **১১.৪** ঢাল, অর্থাৎ রেখা কতটা খাড়া; **১১.৫** রেখার সমীকরণ
:::

বক্ররেখার সমীকরণ এই অধ্যায়ে নেই, তা উচ্চতর শ্রেণিতে পড়বে।

### সমতল ও বিন্দুর অবস্থান

::: compare সমতল বনাম বক্রতল
| বৈশিষ্ট্য | সমতল | বক্রতল |
|---|---|---|
| দেখতে | একেবারে সমান, কোথাও বাঁকা নয় | বাঁকানো |
| যেকোনো দুই বিন্দুর সংযোগ রেখাংশ | পুরোটাই তলের উপর থাকে | সবসময় তলের উপর থাকে না |
| উদাহরণ | টেবিলের উপরিভাগ, ঘরের মেঝে, বইয়ের মলাট, খাতার পাতা | ফুটবল বা বোতলের গা |
:::

এ অধ্যায়ের সব কাজ সমতলে।

::: concept একটি দূরত্ব যথেষ্ট নয়, দুটি লাগে
ধরো, খাতার পাতায় একটি ফোঁটা আছে। শুধু যদি বলো “বাম ধার থেকে $5$ সেমি দূরে”, তবে ফোঁটাটি একটি খাড়া রেখার যেকোনো জায়গায় হতে পারে। সঙ্গে “নিচের ধার থেকে $8$ সেমি উপরে” বললে জায়গা একটিই থাকে।

তাই সমতলে বিন্দুর সঠিক অবস্থান জানতে ওই সমতলের **দুইটি পরস্পরছেদী সরলরেখা** থেকে বিন্দুটির দূরত্ব জানতে হয়।
:::

::: warn দূরত্বের সঙ্গে দিকও লাগে
রেখার দুই পাশেই সমান দূরত্বে বিন্দু থাকতে পারে। শুধু “এই রেখা থেকে $3$ আর ওই রেখা থেকে $2$ একক দূরে” বললে মোট **চারটি** বিন্দু মেলে। কোন পাশে, তা জানাতে $+$ ও $-$ চিহ্ন ব্যবহার করা হয়। চিহ্নসহ দূরত্ব দিলে তবেই বিন্দু একটিমাত্র।
:::

### অক্ষ, মূলবিন্দু ও স্থানাঙ্ক

::: formula অক্ষ ও মূলবিন্দু
সমতলে পরস্পরকে **সমকোণে** ছেদ করে এমন দুইটি সরলরেখা $XOX'$ ও $YOY'$ আঁকা হলে:

- $XOX'$ হলো **$x$ অক্ষ** ($x$-axis)
- $YOY'$ হলো **$y$ অক্ষ** ($y$-axis)
- ছেদবিন্দু $O$ হলো **মূলবিন্দু** (origin), যার স্থানাঙ্ক $(0,0)$
:::

এবার সমতলে যেকোনো বিন্দু $P$ নাও। $P$ থেকে $x$ অক্ষের উপর লম্ব $PM$ এবং $y$ অক্ষের উপর লম্ব $PN$ আঁকো।

::: fig চিত্র: $P(x,y)$ বিন্দুর ভুজ ও কোটি
<svg viewBox="0 0 392 290" width="400" class="anim">
<line x1="18" y1="196" x2="374" y2="196" class="axis arrow2"/>
<line x1="128" y1="272" x2="128" y2="18" class="axis arrow2"/>
<text x="384" y="201" class="lbl" text-anchor="middle">X</text>
<text x="8" y="201" class="lbl" text-anchor="middle">X′</text>
<text x="128" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="128" y="287" class="lbl" text-anchor="middle">Y′</text>
<polygon points="128,196 264,196 264,94 128,94" class="fillA nostroke s3"/>
<line x1="26" y1="196" x2="366" y2="196" class="axis"/>
<line x1="128" y1="264" x2="128" y2="26" class="axis"/>
<text x="122" y="213" class="lbl" text-anchor="end">O</text>
<circle cx="264" cy="94" r="3.2" class="dot s1"/>
<text x="273" y="88" class="lbl s1" text-anchor="start">P(x, y)</text>
<line x1="264" y1="94" x2="264" y2="196" pathLength="1" class="draw s2 sB"/>
<text x="264" y="215" class="lbl s2" text-anchor="middle">M</text>
<path d="M264 185L253 185L253 196" class="thin s2"/>
<line x1="264" y1="94" x2="128" y2="94" pathLength="1" class="draw s3 sA"/>
<text x="120" y="99" class="lbl s3" text-anchor="end">N</text>
<path d="M128 105L139 105L139 94" class="thin s3"/>
<text x="196" y="85" class="lbl tA s4" text-anchor="middle">NP = OM = x</text>
<text x="196" y="187" class="bn tA s4" text-anchor="middle">ভুজ x</text>
<text x="273" y="143" class="lbl tB s5" text-anchor="start">MP = ON = y</text>
<text x="273" y="162" class="bn tB s5" text-anchor="start">কোটি y</text>
</svg>
:::

::: formula ভুজ, কোটি ও স্থানাঙ্ক
- **ভুজ** (abscissa) বা **$x$ স্থানাঙ্ক** ($x$-coordinate): $y$ অক্ষ থেকে $P$ এর (চিহ্নসহ) দূরত্ব, $NP=OM=x$
- **কোটি** (ordinate) বা **$y$ স্থানাঙ্ক** ($y$-coordinate): $x$ অক্ষ থেকে $P$ এর (চিহ্নসহ) দূরত্ব, $MP=ON=y$
- ভুজ ও কোটিকে একসঙ্গে বলে **স্থানাঙ্ক**। লেখা হয় $P(x,y)$, আগে ভুজ, পরে কোটি।

পরস্পর সমকোণে ছেদ করে এমন একজোড়া অক্ষের সাপেক্ষে মাপা হয় বলে একে **আয়তাকার কার্তেসীয় স্থানাঙ্ক** (Rectangular Cartesian Coordinates) বলে।
:::

::: warn কোন অক্ষ থেকে কোনটি?
ভুজ $x$ মাপা হয় **$y$ অক্ষ থেকে**, আর কোটি $y$ মাপা হয় **$x$ অক্ষ থেকে**। যেমন $(5,2)$ বিন্দুটি $x$ অক্ষ থেকে $2$ একক এবং $y$ অক্ষ থেকে $5$ একক দূরে।
:::

### ক্রমজোড়: আগে-পরে গুরুত্বপূর্ণ

$(x,y)$ একটি **ক্রমজোড়** (ordered pair): প্রথমটি ভুজ, দ্বিতীয়টি কোটি। ক্রম বদলালে সাধারণত বিন্দুও বদলে যায়।

::: formula ক্রমজোড়ের নিয়ম
$x\neq y$ হলে $(x,y)$ ও $(y,x)$ **দুইটি ভিন্ন বিন্দু**। $x=y$ হলে ক্রম বদলেও একই বিন্দু থাকে, যেমন $(3,3)$।
:::

::: fig চিত্র: $(2,4)$ আর $(4,2)$ আলাদা বিন্দু
<svg viewBox="0 0 262 262" width="300" class="anim">
<path d="M26 26V236M56 26V236M86 26V236M116 26V236M146 26V236M176 26V236M206 26V236M236 26V236M26 236H236M26 206H236M26 176H236M26 146H236M26 116H236M26 86H236M26 56H236M26 26H236" class="grid"/>
<line x1="18" y1="206" x2="244" y2="206" class="axis arrow2"/>
<line x1="56" y1="244" x2="56" y2="18" class="axis arrow2"/>
<text x="254" y="211" class="lbl" text-anchor="middle">X</text>
<text x="8" y="211" class="lbl" text-anchor="middle">X′</text>
<text x="56" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="56" y="259" class="lbl" text-anchor="middle">Y′</text>
<text x="86" y="219" class="num small" text-anchor="middle">1</text>
<text x="116" y="219" class="num small" text-anchor="middle">2</text>
<text x="146" y="219" class="num small" text-anchor="middle">3</text>
<text x="176" y="219" class="num small" text-anchor="middle">4</text>
<text x="206" y="219" class="num small" text-anchor="middle">5</text>
<text x="51" y="180" class="num small" text-anchor="end">1</text>
<text x="51" y="150" class="num small" text-anchor="end">2</text>
<text x="51" y="120" class="num small" text-anchor="end">3</text>
<text x="51" y="90" class="num small" text-anchor="end">4</text>
<text x="51" y="60" class="num small" text-anchor="end">5</text>
<text x="51" y="220" class="lbl" text-anchor="end">O</text>
<line x1="116" y1="206" x2="116" y2="86" class="dash sA s1"/>
<line x1="116" y1="86" x2="56" y2="86" class="dash sA s1"/>
<circle cx="116" cy="86" r="3.2" class="dot s2"/>
<text x="123" y="79" class="num b tA s2" text-anchor="start">(2, 4)</text>
<line x1="176" y1="206" x2="176" y2="146" class="dash sB s3"/>
<line x1="176" y1="146" x2="56" y2="146" class="dash sB s3"/>
<circle cx="176" cy="146" r="3.2" class="dot s4"/>
<text x="183" y="139" class="num b tB s4" text-anchor="start">(4, 2)</text>
</svg>
:::

### চিহ্নের নিয়ম ও চতুর্ভাগ

::: cards কোন দিকে গেলে কোন চিহ্ন
- **ডানে: $OX$ দিক**
  $y$ অক্ষের ডানে ভুজ ধনাত্মক, $x>0$
- **বামে: $OX'$ দিক**
  $y$ অক্ষের বামে ভুজ ঋণাত্মক, $x<0$
- **উপরে: $OY$ দিক**
  $x$ অক্ষের উপরে কোটি ধনাত্মক, $y>0$
- **নিচে: $OY'$ দিক**
  $x$ অক্ষের নিচে কোটি ঋণাত্মক, $y<0$
:::

ভুজ মাপা হয় $x$ অক্ষ বরাবর বা তার সমান্তরালে, কোটি মাপা হয় $y$ অক্ষ বরাবর বা তার সমান্তরালে।

::: formula অক্ষের উপরের বিন্দু
- $x$ অক্ষের উপর প্রতিটি বিন্দুর **কোটি** $0$, অর্থাৎ বিন্দুটি $(x,0)$ আকারের।
- $y$ অক্ষের উপর প্রতিটি বিন্দুর **ভুজ** $0$, অর্থাৎ বিন্দুটি $(0,y)$ আকারের।
:::

দুই অক্ষ মিলে সমতলকে চার ভাগে ভাগ করে। প্রতিটি ভাগকে বলে **চতুর্ভাগ** (quadrant)। $XOY$ প্রথম। সেখান থেকে **ঘড়ির কাঁটার বিপরীত দিকে** ঘুরে $YOX'$ দ্বিতীয়, $X'OY'$ তৃতীয় এবং $Y'OX$ চতুর্থ।

::: fig চিত্র: চারটি চতুর্ভাগ, তাদের ক্রম ও স্থানাঙ্কের চিহ্ন
<svg viewBox="0 0 412 292" width="420" class="anim">
<line x1="18" y1="146" x2="394" y2="146" class="axis arrow2"/>
<line x1="206" y1="274" x2="206" y2="18" class="axis arrow2"/>
<text x="404" y="151" class="lbl" text-anchor="middle">X</text>
<text x="8" y="151" class="lbl" text-anchor="middle">X′</text>
<text x="206" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="206" y="289" class="lbl" text-anchor="middle">Y′</text>
<rect x="206" y="26" width="180" height="120" class="fillA nostroke s1"/>
<text x="296" y="66.5" class="bn b tA s1" text-anchor="middle">১ম চতুর্ভাগ</text>
<text x="296" y="90.5" class="num big s1" text-anchor="middle">(+, +)</text>
<text x="296" y="114.5" class="lbl s1" text-anchor="middle">XOY</text>
<rect x="26" y="26" width="180" height="120" class="fillB nostroke s2"/>
<text x="116" y="66.5" class="bn b tB s2" text-anchor="middle">২য় চতুর্ভাগ</text>
<text x="116" y="90.5" class="num big s2" text-anchor="middle">(−, +)</text>
<text x="116" y="114.5" class="lbl s2" text-anchor="middle">YOX′</text>
<rect x="26" y="146" width="180" height="120" class="fillC nostroke s3"/>
<text x="116" y="186.5" class="bn b tC s3" text-anchor="middle">৩য় চতুর্ভাগ</text>
<text x="116" y="210.5" class="num big s3" text-anchor="middle">(−, −)</text>
<text x="116" y="234.5" class="lbl s3" text-anchor="middle">X′OY′</text>
<rect x="206" y="146" width="180" height="120" class="fillD nostroke s4"/>
<text x="296" y="186.5" class="bn b tD s4" text-anchor="middle">৪র্থ চতুর্ভাগ</text>
<text x="296" y="210.5" class="num big s4" text-anchor="middle">(+, −)</text>
<text x="296" y="234.5" class="lbl s4" text-anchor="middle">Y′OX</text>
<line x1="26" y1="146" x2="386" y2="146" class="axis"/>
<line x1="206" y1="266" x2="206" y2="26" class="axis"/>
<path d="M237 134.8A33 33 0 1 0 237 157.2" class="arc arrow s5"/>
<text x="203" y="160" class="lbl" text-anchor="end">O</text>
</svg>
:::

::: tip চিহ্ন দেখে চতুর্ভাগ চেনা
দুটি চিহ্ন দেখলেই চতুর্ভাগ বলা যায়, ছবি লাগে না। দুটিই $+$ হলে ১ম, দুটিই $-$ হলে ৩য়। চিহ্ন আলাদা হলে ভুজ দেখো: ভুজ $-$ হলে ২য়, ভুজ $+$ হলে ৪র্থ। অক্ষের উপরের বিন্দু কোনো চতুর্ভাগেই পড়ে না।
:::

::: steps সমতলে $(a,b)$ বিন্দু বসানোর ধাপ
1. **শুরু:** মূলবিন্দু $O$ তে দাঁড়াও।
2. **ভুজ:** $a$ ধনাত্মক হলে $\lvert a\rvert$ একক ডানে, ঋণাত্মক হলে $\lvert a\rvert$ একক বামে যাও।
3. **কোটি:** সেখান থেকে $b$ ধনাত্মক হলে $\lvert b\rvert$ একক উপরে, ঋণাত্মক হলে $\lvert b\rvert$ একক নিচে যাও।
4. **চিহ্ন দাও:** যেখানে পৌঁছালে সেখানে ফোঁটা দিয়ে পাশে $(a,b)$ লেখো।
:::

::: example নিজে দেখো: বিন্দুপাতন ও চতুর্ভাগ
$A(3,2)$, $B(-4,3)$, $C(-3,-2)$, $D(4,-2)$, $E(0,4)$ ও $F(-2,0)$ বিন্দুগুলো সমতলে বসাও এবং কোনটি কোথায় আছে বলো।

::: sol
উভয় অক্ষে ক্ষুদ্রতম বর্গের $1$ বাহু $=1$ একক ধরে বসানো হলো। নীল অংশ ভুজ, কমলা অংশ কোটি।

::: fig চিত্র: ছয়টি বিন্দুর অবস্থান
<svg viewBox="0 0 322 295" width="360" class="anim">
<path d="M26 26V269M53 26V269M80 26V269M107 26V269M134 26V269M161 26V269M188 26V269M215 26V269M242 26V269M269 26V269M296 26V269M26 269H296M26 242H296M26 215H296M26 188H296M26 161H296M26 134H296M26 107H296M26 80H296M26 53H296M26 26H296" class="grid"/>
<line x1="18" y1="161" x2="304" y2="161" class="axis arrow2"/>
<line x1="161" y1="277" x2="161" y2="18" class="axis arrow2"/>
<text x="314" y="166" class="lbl" text-anchor="middle">X</text>
<text x="8" y="166" class="lbl" text-anchor="middle">X′</text>
<text x="161" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="161" y="292" class="lbl" text-anchor="middle">Y′</text>
<text x="188" y="174" class="num small" text-anchor="middle">1</text>
<text x="215" y="174" class="num small" text-anchor="middle">2</text>
<text x="156" y="219" class="num small" text-anchor="end">−2</text>
<text x="156" y="111" class="num small" text-anchor="end">2</text>
<text x="156" y="57" class="num small" text-anchor="end">4</text>
<text x="156" y="175" class="lbl" text-anchor="end">O</text>
<line x1="161" y1="161" x2="242" y2="161" class="thick sA s1"/>
<line x1="242" y1="161" x2="242" y2="107" class="dash sB s1"/>
<circle cx="242" cy="107" r="3.2" class="dot s2"/>
<text x="249" y="101" class="num b s2" text-anchor="start">A(3, 2)</text>
<line x1="161" y1="161" x2="53" y2="161" class="thick sA s3"/>
<line x1="53" y1="161" x2="53" y2="80" class="dash sB s3"/>
<circle cx="53" cy="80" r="3.2" class="dot s4"/>
<text x="57" y="71" class="num b s4" text-anchor="middle">B(−4, 3)</text>
<line x1="161" y1="161" x2="80" y2="161" class="thick sA s5"/>
<line x1="80" y1="161" x2="80" y2="215" class="dash sB s5"/>
<circle cx="80" cy="215" r="3.2" class="dot s6"/>
<text x="80" y="233" class="num b s6" text-anchor="middle">C(−3, −2)</text>
<line x1="161" y1="161" x2="269" y2="161" class="thick sA s7"/>
<line x1="269" y1="161" x2="269" y2="215" class="dash sB s7"/>
<circle cx="269" cy="215" r="3.2" class="dot s8"/>
<text x="269" y="233" class="num b s8" text-anchor="middle">D(4, −2)</text>
<circle cx="161" cy="53" r="3.2" class="dot s9"/>
<text x="169" y="47" class="num b s9" text-anchor="start">E(0, 4)</text>
<circle cx="107" cy="161" r="3.2" class="dot s10"/>
<text x="107" y="153" class="num b s10" text-anchor="middle">F(−2, 0)</text>
</svg>
:::

| বিন্দু | ভুজ | কোটি | কোথায় |
|---|---|---|---|
| $A(3,2)$ | $+$ | $+$ | ১ম চতুর্ভাগ |
| $B(-4,3)$ | $-$ | $+$ | ২য় চতুর্ভাগ |
| $C(-3,-2)$ | $-$ | $-$ | ৩য় চতুর্ভাগ |
| $D(4,-2)$ | $+$ | $-$ | ৪র্থ চতুর্ভাগ |
| $E(0,4)$ | $0$ | $+$ | $y$ অক্ষের উপর (ধনাত্মক দিকে) |
| $F(-2,0)$ | $-$ | $0$ | $x$ অক্ষের উপর (ঋণাত্মক দিকে) |
:::
:::
