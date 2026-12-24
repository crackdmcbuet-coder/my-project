## ১৬.২ চতুর্ভুজক্ষেত্রের ক্ষেত্রফল

ত্রিভুজের ক্ষেত্রফল মাপতে পারলে চতুর্ভুজের জন্য নতুন করে প্রায় কিছুই শিখতে হয় না। একটি কর্ণ টানলেই যেকোনো চতুর্ভুজ দুটি ত্রিভুজ হয়ে যায়। এই একটি কথা থেকেই এ অংশের সব ক'টি সূত্র বেরিয়ে আসবে।

::: concept মূল বুদ্ধি: কর্ণ টানো, দুটি ত্রিভুজ বানাও
একটি চারকোনা কাগজ এক কোণ থেকে বিপরীত কোণ বরাবর কাটো। হাতে এল দুটি ত্রিভুজ। কাগজ বাড়েনি, কমেওনি। তাই

$$\text{চতুর্ভুজক্ষেত্রের ক্ষেত্রফল} = \text{দুই ত্রিভুজক্ষেত্রের ক্ষেত্রফলের যোগফল}$$

- আয়ত, বর্গ, সামান্তরিক ও রম্বসে কর্ণটি **সমান দুটি** ত্রিভুজ বানায়। তাই একটি ত্রিভুজের ক্ষেত্রফলকে $2$ দিয়ে গুণ করলেই চলে।
- ট্রাপিজিয়ামে ত্রিভুজ দুটি সাধারণত সমান নয়। তাই আলাদা করে বের করে যোগ করতে হয়।
:::

::: fig চিত্র: একটি কর্ণ চতুর্ভুজকে দুটি ত্রিভুজে ভাগ করে
<svg viewBox="0 0 320 220" width="320" class="anim">
<polygon points="40,170 240,190 280,60" class="fillA s3 thin"/>
<polygon points="40,170 280,60 90,40" class="fillB s4 thin"/>
<polygon points="40,170 240,190 280,60 90,40" pathLength="1" class="draw s1"/>
<line x1="40" y1="170" x2="280" y2="60" pathLength="1" class="draw s2 hl"/>
<text x="28" y="180" class="lbl" text-anchor="middle">A</text>
<text x="248" y="208" class="lbl" text-anchor="middle">B</text>
<text x="294" y="58" class="lbl" text-anchor="middle">C</text>
<text x="80" y="32" class="lbl" text-anchor="middle">D</text>
<text x="195" y="150" class="bn s3" text-anchor="middle">১ম ত্রিভুজ</text>
<text x="128" y="82" class="bn s4" text-anchor="middle">২য় ত্রিভুজ</text>
</svg>
:::

::: tree চতুর্ভুজ পরিবার: কে কার বিশেষ রূপ
- **চতুর্ভুজ** — চার বাহুর ক্ষেত্র
  - **ট্রাপিজিয়াম** — এক জোড়া বিপরীত বাহু সমান্তরাল
  - **সামান্তরিক** — দুই জোড়া বিপরীত বাহুই সমান্তরাল
    - **আয়ত** — একটি কোণ সমকোণ, তাই সব কোণই সমকোণ
    - **রম্বস** — চারটি বাহু সমান
    - **বর্গ** — বাহুও সমান, কোণও সমকোণ; তাই আয়তও, রম্বসও
:::

### ১. আয়তক্ষেত্র

::: concept আগে গুনে দেখো
মেঝের দৈর্ঘ্য $5$ মিটার, প্রস্থ $3$ মিটার। $1$ মিটার বাহুর বর্গাকার টাইল বসালে প্রতি সারিতে $5$টি করে $3$ সারি, মোট $5\times3=15$টি টাইল লাগে। অর্থাৎ ক্ষেত্রফল $15$ বর্গমিটার, যা দৈর্ঘ্য ও প্রস্থের গুণফল।
:::

::: fig চিত্র: আয়তক্ষেত্র $ABCD$ ও তার কর্ণ
<svg viewBox="0 0 320 220" width="320" class="anim">
<polygon points="45,180 265,180 265,50" class="fillA s3 thin"/>
<polygon points="45,180 265,180 265,50 45,50" pathLength="1" class="draw s1"/>
<line x1="45" y1="180" x2="265" y2="50" pathLength="1" class="draw s2 hl"/>
<path d="M256 180 l0 -9 l9 -0" class="thin s3"/>
<text x="33" y="192" class="lbl" text-anchor="middle">A</text>
<text x="277" y="192" class="lbl" text-anchor="middle">B</text>
<text x="277" y="46" class="lbl" text-anchor="middle">C</text>
<text x="33" y="46" class="lbl" text-anchor="middle">D</text>
<text x="155" y="200" class="lbl s1" text-anchor="middle">a</text>
<text x="282" y="120" class="lbl s1" text-anchor="middle">b</text>
<text x="143" y="106" class="lbl s2" text-anchor="middle">d</text>
</svg>
:::

ধরো $ABCD$ আয়তক্ষেত্রের দৈর্ঘ্য $AB=a$, প্রস্থ $BC=b$ এবং কর্ণ $AC=d$। কর্ণ $AC$ আয়তক্ষেত্রকে সমান দুটি সমকোণী ত্রিভুজে ভাগ করে। তাই

$$\begin{aligned}
\text{আয়তক্ষেত্রের ক্ষেত্রফল} &= 2\times\triangle ABC\text{-এর ক্ষেত্রফল} \\
&= 2\times\frac12\cdot a\cdot b = ab
\end{aligned}$$

$\triangle ABC$-এ $\angle B$ সমকোণ, $AC$ অতিভুজ। পিথাগোরাসের উপপাদ্য থেকে $d^2=a^2+b^2$।

::: formula আয়তক্ষেত্রের সূত্র
দৈর্ঘ্য $a$, প্রস্থ $b$ হলে

$$\text{ক্ষেত্রফল}=ab \qquad \text{পরিসীমা } s=2(a+b) \qquad \text{কর্ণ } d=\sqrt{a^2+b^2}$$
:::

::: warn
পরিসীমা হলো ধার বরাবর **দৈর্ঘ্য** (মিটার), আর ক্ষেত্রফল হলো ভিতরের **জায়গা** (বর্গমিটার)। বেড়া দিতে পরিসীমা লাগে, ঘাস বা টাইল লাগাতে ক্ষেত্রফল। একক লেখার সময় দুটি গুলিয়ে ফেলো না।
:::

### ২. বর্গক্ষেত্র

বর্গ হলো এমন আয়ত, যার দৈর্ঘ্য ও প্রস্থ সমান। তাই আয়তের সূত্রে $b=a$ বসালেই বর্গের সব সূত্র পাওয়া যায়।

::: fig চিত্র: বর্গক্ষেত্র, প্রতি বাহু $a$, কর্ণ $d=\sqrt2\,a$
<svg viewBox="0 0 270 220" width="240" class="anim">
<polygon points="60,190 210,190 210,40" class="fillA s3 thin"/>
<polygon points="60,190 210,190 210,40 60,40" pathLength="1" class="draw s1"/>
<line x1="60" y1="190" x2="210" y2="40" pathLength="1" class="draw s2 hl"/>
<path d="M201 190 l0 -9 l9 -0" class="thin s3"/>
<text x="48" y="202" class="lbl" text-anchor="middle">A</text>
<text x="222" y="202" class="lbl" text-anchor="middle">B</text>
<text x="222" y="36" class="lbl" text-anchor="middle">C</text>
<text x="48" y="36" class="lbl" text-anchor="middle">D</text>
<text x="135" y="209" class="lbl s1" text-anchor="middle">a</text>
<text x="227" y="119" class="lbl s1" text-anchor="middle">a</text>
<text x="124" y="106" class="lbl s2" text-anchor="middle">d</text>
</svg>
:::

$$\begin{aligned}
\text{ক্ষেত্রফল} &= a\cdot a = a^2 \\
\text{পরিসীমা} &= 2(a+a) = 4a \\
\text{কর্ণ} &= \sqrt{a^2+a^2}=\sqrt{2a^2}=\sqrt2\,a
\end{aligned}$$

::: formula বর্গক্ষেত্রের সূত্র
প্রতি বাহু $a$ হলে

$$\text{ক্ষেত্রফল}=a^2 \qquad \text{পরিসীমা } s=4a \qquad \text{কর্ণ } d=\sqrt2\,a$$
:::

::: tip
শুধু কর্ণ দেওয়া থাকলে বাহু বের না করেও ক্ষেত্রফল পাওয়া যায়। $d=\sqrt2\,a$ হলে $d^2=2a^2$, তাই $a^2=\dfrac{d^2}{2}$। কর্ণ $10$ মিটার হলে ক্ষেত্রফল $\dfrac{100}{2}=50$ বর্গমিটার।
:::

::: example অতিরিক্ত উদাহরণ (ক): কর্ণ থেকে বর্গের সবকিছু
একটি বর্গক্ষেত্রের কর্ণ $8\sqrt2$ মিটার। এর বাহু, পরিসীমা ও ক্ষেত্রফল নির্ণয় করো।

::: sol
বাহু $a$ মিটার হলে $\sqrt2\,a=8\sqrt2$, অর্থাৎ $a=8$।

পরিসীমা $=4a=4\times8=32$ মিটার।

ক্ষেত্রফল $=a^2=8^2=64$ বর্গমিটার। মিলিয়ে দেখো: $\dfrac{d^2}{2}=\dfrac{128}{2}=64$।

**উত্তর:** বাহু $8$ মিটার, পরিসীমা $32$ মিটার, ক্ষেত্রফল $64$ বর্গমিটার
:::
:::

### ৩. সামান্তরিকক্ষেত্র

#### (ক) ভূমি ও উচ্চতা দেওয়া থাকলে

::: concept কেটে সরিয়ে আয়ত বানাও
একটি সামান্তরিকের বাঁ দিক থেকে সমকোণী ত্রিভুজটি কেটে ডান দিকে বসাও। হয়ে গেল একটি আয়ত! এর দৈর্ঘ্য সামান্তরিকের ভূমি $b$, প্রস্থ সামান্তরিকের উচ্চতা $h$। তাই ক্ষেত্রফল $bh$।
:::

::: fig চিত্র: বাঁ দিকের ত্রিভুজ ডানে সরালে সামান্তরিক হয় আয়ত
<svg viewBox="0 0 320 208" width="320" class="anim">
<polygon points="90,160 210,160 260,50 90,50" class="fillA s1 thin"/>
<polygon points="40,160 90,160 90,50" class="fillB s1 dash"/>
<line x1="90" y1="50" x2="90" y2="160" class="aux dash s2"/>
<polygon points="210,160 260,160 260,50" class="fillB s4"/>
<line x1="72" y1="130" x2="236" y2="130" class="arrow hl s3"/>
<path d="M99 160 l0 -9 l-9 -0" class="thin s2"/>
<line x1="40" y1="187" x2="210" y2="187" class="thin arrow2 s1"/>
<text x="125" y="202" class="lbl s1" text-anchor="middle">b</text>
<text x="102" y="96" class="lbl s2" text-anchor="middle">h</text>
<text x="165" y="110" class="bn s3 tB" text-anchor="middle">সরাও</text>
<text x="30" y="172" class="lbl" text-anchor="middle">A</text>
<text x="210" y="176" class="lbl" text-anchor="middle">B</text>
<text x="272" y="48" class="lbl" text-anchor="middle">C</text>
<text x="80" y="44" class="lbl" text-anchor="middle">D</text>
<text x="90" y="176" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

এবার কর্ণ দিয়ে একই ফল দেখো। ধরো $ABCD$ সামান্তরিকের ভূমি $AB=b$ এবং উচ্চতা $DE=h$, যেখানে $DE\perp AB$। কর্ণ $BD$ একে সমান দুটি ত্রিভুজে ভাগ করে।

::: fig চিত্র: ভূমি $AB=b$, উচ্চতা $DE=h$
<svg viewBox="0 0 320 220" width="320" class="anim">
<polygon points="40,170 220,170 100,50" class="fillA s3 thin"/>
<polygon points="40,170 220,170 280,50 100,50" pathLength="1" class="draw s1"/>
<line x1="220" y1="170" x2="100" y2="50" pathLength="1" class="draw s2 hl"/>
<line x1="100" y1="50" x2="100" y2="170" class="aux dash s4"/>
<path d="M109 170 l0 -9 l-9 -0" class="thin s4"/>
<text x="30" y="182" class="lbl" text-anchor="middle">A</text>
<text x="228" y="186" class="lbl" text-anchor="middle">B</text>
<text x="292" y="46" class="lbl" text-anchor="middle">C</text>
<text x="90" y="42" class="lbl" text-anchor="middle">D</text>
<text x="100" y="187" class="lbl s4" text-anchor="middle">E</text>
<line x1="40" y1="198" x2="220" y2="198" class="thin arrow2 s1"/>
<text x="130" y="213" class="lbl s1" text-anchor="middle">b</text>
<text x="88" y="120" class="lbl s4" text-anchor="middle">h</text>
</svg>
:::

$$\begin{aligned}
\text{সামান্তরিকক্ষেত্রের ক্ষেত্রফল} &= 2\times\triangle ABD\text{-এর ক্ষেত্রফল} \\
&= 2\times\frac12\cdot b\cdot h = bh
\end{aligned}$$

::: formula সামান্তরিকের সূত্র: ভূমি ও উচ্চতা
ভূমি $b$ এবং ঐ ভূমির উপর উচ্চতা (লম্ব দূরত্ব) $h$ হলে

$$\text{ক্ষেত্রফল}=bh$$
:::

::: warn
সামান্তরিকের **হেলানো বাহু উচ্চতা নয়**। দুই সন্নিহিত বাহু $12$ ও $8$ বলে ক্ষেত্রফল $12\times8=96$ লেখা ভুল। উচ্চতা সবসময় ভূমির উপর **লম্ব**, আর হেলানো বাহু হলো সমকোণী ত্রিভুজের অতিভুজ, তাই উচ্চতার চেয়ে বড়।
:::

::: example অতিরিক্ত উদাহরণ (খ): একই ক্ষেত্রফল, দুই রকম উচ্চতা
একটি সামান্তরিকের সন্নিহিত দুই বাহু $15$ সেমি ও $10$ সেমি। $15$ সেমি বাহুর উপর উচ্চতা $8$ সেমি। ক্ষেত্রফল এবং $10$ সেমি বাহুর উপর উচ্চতা নির্ণয় করো।

::: sol
$15$ সেমি বাহুকে ভূমি ধরলে

ক্ষেত্রফল $=bh=15\times8=120$ বর্গ সেমি।

এবার $10$ সেমি বাহুকে ভূমি ধরো, উচ্চতা $h_1$ সেমি। ক্ষেত্রটি একই, তাই ক্ষেত্রফলও একই:

$$10\,h_1=120 \quad\Rightarrow\quad h_1=12$$

**উত্তর:** ক্ষেত্রফল $120$ বর্গ সেমি; অপর উচ্চতা $12$ সেমি
:::
:::

#### (খ) একটি কর্ণ ও তার উপর লম্ব দেওয়া থাকলে

ধরো $ABCD$ সামান্তরিকের কর্ণ $AC=d$। কর্ণের বিপরীত কৌণিক বিন্দু $D$ থেকে $AC$-এর উপর লম্ব $DE=h$। এখন $\triangle ACD$-এর ভূমি $d$, উচ্চতা $h$।

::: fig চিত্র: কর্ণ $AC=d$ এবং $D$ থেকে তার উপর লম্ব $DE=h$
<svg viewBox="0 0 330 215" width="330" class="anim">
<polygon points="40,180 290,50 110,50" class="fillB s3 thin"/>
<polygon points="40,180 220,180 290,50 110,50" pathLength="1" class="draw s1"/>
<line x1="40" y1="180" x2="290" y2="50" pathLength="1" class="draw s2 hl"/>
<line x1="110" y1="50" x2="148.3" y2="123.7" class="aux dash s4"/>
<path d="M156.3 119.5 l-4.2 -8 l-8 4.2" class="thin s4"/>
<text x="28" y="190" class="lbl" text-anchor="middle">A</text>
<text x="228" y="196" class="lbl" text-anchor="middle">B</text>
<text x="302" y="46" class="lbl" text-anchor="middle">C</text>
<text x="100" y="42" class="lbl" text-anchor="middle">D</text>
<text x="150.3" y="141.7" class="lbl s4" text-anchor="middle">E</text>
<text x="143" y="86" class="lbl s4" text-anchor="start">h</text>
<text x="222" y="102" class="lbl s2" text-anchor="middle">d</text>
</svg>
:::

$$\begin{aligned}
\text{সামান্তরিকক্ষেত্রের ক্ষেত্রফল} &= 2\times\triangle ACD\text{-এর ক্ষেত্রফল} \\
&= 2\times\frac12\cdot d\cdot h = dh
\end{aligned}$$

::: formula সামান্তরিকের সূত্র: কর্ণ ও লম্ব
একটি কর্ণ $d$ এবং বিপরীত কৌণিক বিন্দু থেকে ঐ কর্ণের উপর লম্ব $h$ হলে

$$\text{ক্ষেত্রফল}=dh$$
:::

::: warn
$dh$-এর আগে $\dfrac12$ বসিও না। $\dfrac12dh$ হলো কেবল **একটি** ত্রিভুজের ক্ষেত্রফল; সামান্তরিকে এমন দুটি ত্রিভুজ আছে। আর (ক) ও (খ)-এর $h$ এক জিনিস নয়: একটি ভূমির উপর লম্ব, অন্যটি কর্ণের উপর লম্ব।
:::

### ৪. রম্বস

::: concept রম্বস তার ঘেরা আয়তের অর্ধেক
রম্বসের চার শীর্ষ দিয়ে কর্ণ দুটির সমান্তরাল রেখা টানলে একটি আয়ত পাওয়া যায়, যার বাহু $d_1$ ও $d_2$। কর্ণ দুটি আয়তটিকে চারটি ছোট আয়তে ভাগ করে, আর রম্বসের বাহু প্রতিটি ছোট আয়তকে ঠিক অর্ধেক করে। তাই রম্বসের ক্ষেত্রফল $d_1d_2$-এর অর্ধেক।
:::

::: fig চিত্র: রম্বস $ABCD$ ও তাকে ঘিরে $d_1\times d_2$ আয়ত
<svg viewBox="0 0 340 240" width="340" class="anim">
<rect x="40" y="50" width="260" height="140" class="dash aux s4"/>
<polygon points="40,120 300,120 170,50" class="fillB s3 thin"/>
<polygon points="40,120 170,190 300,120 170,50" pathLength="1" class="draw s1"/>
<line x1="40" y1="120" x2="300" y2="120" pathLength="1" class="draw s2 hl"/>
<line x1="170" y1="190" x2="170" y2="50" pathLength="1" class="draw s2 hl"/>
<path d="M179 120 l0 -9 l-9 -0" class="thin s3"/>
<text x="26" y="125" class="lbl" text-anchor="middle">A</text>
<text x="170" y="208" class="lbl" text-anchor="middle">B</text>
<text x="314" y="125" class="lbl" text-anchor="middle">C</text>
<text x="170" y="40" class="lbl" text-anchor="middle">D</text>
<text x="160" y="136" class="lbl" text-anchor="middle">O</text>
<text x="100" y="114" class="lbl s2" text-anchor="middle">d<tspan dy="4" font-size="11">1</tspan></text>
<text x="178" y="165" class="lbl s2" text-anchor="start">d<tspan dy="4" font-size="11">2</tspan></text>
</svg>
:::

ধরো $ABCD$ রম্বসের কর্ণ $AC=d_1$ ও $BD=d_2$ পরস্পর $O$ বিন্দুতে ছেদ করে। রম্বসের কর্ণদ্বয় পরস্পরকে **সমকোণে সমদ্বিখণ্ডিত** করে। তাই $DO\perp AC$ এবং $DO=\dfrac{d_2}{2}$; এটিই $\triangle ACD$-এর উচ্চতা।

$$\begin{aligned}
\text{রম্বসের ক্ষেত্রফল} &= 2\times\triangle ACD\text{-এর ক্ষেত্রফল} \\
&= 2\times\frac12\cdot d_1\cdot\frac{d_2}{2} \\
&= \frac12d_1d_2
\end{aligned}$$

::: formula রম্বসের সূত্র
কর্ণদ্বয় $d_1$ ও $d_2$ হলে

$$\text{ক্ষেত্রফল}=\frac12d_1d_2$$

প্রতি বাহু $a$ হলে পরিসীমা $=4a$, এবং অর্ধকর্ণ দুটি দিয়ে তৈরি সমকোণী ত্রিভুজ থেকে

$$a^2=\left(\frac{d_1}{2}\right)^2+\left(\frac{d_2}{2}\right)^2$$
:::

::: tip
রম্বসও একটি সামান্তরিক। তাই ভূমি ও উচ্চতা জানা থাকলে $bh$ সূত্রটিও খাটে। প্রশ্নে কী দেওয়া আছে, সেটি দেখে সূত্র বেছে নাও।
:::

### ৫. ট্রাপিজিয়ামক্ষেত্র

::: concept দুটি ট্রাপিজিয়াম জোড়া দাও
হুবহু একই মাপের দুটি ট্রাপিজিয়াম নাও। একটিকে $180^\circ$ ঘুরিয়ে অন্যটির পাশে বসালে একটি সামান্তরিক হয়। তার ভূমি $(a+b)$, উচ্চতা $h$, ক্ষেত্রফল $(a+b)h$। একটি ট্রাপিজিয়াম তার অর্ধেক।
:::

::: fig চিত্র: একই মাপের দুটি ট্রাপিজিয়াম মিলে একটি সামান্তরিক
<svg viewBox="0 0 310 190" width="310" class="anim">
<polygon points="30,150 170,150 130,60 60,60" class="fillA s1"/>
<polygon points="270,60 130,60 170,150 240,150" class="fillB s2"/>
<line x1="60" y1="60" x2="60" y2="150" class="aux dash s1"/>
<path d="M69 150 l0 -9 l-9 -0" class="thin s1"/>
<text x="100" y="168" class="lbl s1" text-anchor="middle">a</text>
<text x="95" y="52" class="lbl s1" text-anchor="middle">b</text>
<text x="71" y="110" class="lbl s1" text-anchor="middle">h</text>
<text x="200" y="52" class="lbl s2" text-anchor="middle">a</text>
<text x="205" y="168" class="lbl s2" text-anchor="middle">b</text>
</svg>
:::

কর্ণ দিয়েও প্রমাণ করা যায়। ধরো $AB\parallel CD$, $AB=a$, $CD=b$ এবং সমান্তরাল বাহু দুটির মধ্যবর্তী লম্ব দূরত্ব $CE=AF=h$, যেখানে $CE\perp AB$ এবং $AF\perp CD$।

::: fig চিত্র: কর্ণ $AC$ ট্রাপিজিয়ামকে দুটি ত্রিভুজে ভাগ করে; দুটিরই উচ্চতা $h$
<svg viewBox="0 0 330 225" width="330" class="anim">
<polygon points="80,180 290,180 210,60" class="fillA s3 thin"/>
<polygon points="80,180 210,60 45,60" class="fillB s4 thin"/>
<polygon points="80,180 290,180 210,60 45,60" pathLength="1" class="draw s1"/>
<line x1="80" y1="180" x2="210" y2="60" pathLength="1" class="draw s2 hl"/>
<line x1="210" y1="60" x2="210" y2="180" class="aux dash s3"/>
<path d="M201 180 l0 -9 l9 -0" class="thin s3"/>
<line x1="80" y1="180" x2="80" y2="60" class="aux dash s4"/>
<path d="M89 60 l0 9 l-9 -0" class="thin s4"/>
<text x="68" y="194" class="lbl" text-anchor="middle">A</text>
<text x="302" y="190" class="lbl" text-anchor="middle">B</text>
<text x="222" y="54" class="lbl" text-anchor="middle">C</text>
<text x="34" y="56" class="lbl" text-anchor="middle">D</text>
<text x="210" y="197" class="lbl s3" text-anchor="middle">E</text>
<text x="82" y="50" class="lbl s4" text-anchor="middle">F</text>
<text x="222" y="130" class="lbl s3" text-anchor="middle">h</text>
<text x="92" y="112" class="lbl s4" text-anchor="middle">h</text>
<line x1="80" y1="208" x2="290" y2="208" class="thin arrow2 s1"/>
<text x="185" y="221" class="lbl s1" text-anchor="middle">a</text>
<line x1="45" y1="34" x2="210" y2="34" class="thin arrow2 s1"/>
<text x="128" y="27" class="lbl s1" text-anchor="middle">b</text>
</svg>
:::

$$\begin{aligned}
\text{ট্রাপিজিয়ামের ক্ষেত্রফল} &= \triangle ABC + \triangle ACD \\
&= \frac12\,AB\cdot CE+\frac12\,CD\cdot AF \\
&= \frac12ah+\frac12bh \\
&= \frac{h(a+b)}{2}
\end{aligned}$$

::: formula ট্রাপিজিয়ামের সূত্র
সমান্তরাল বাহু দুটি $a$ ও $b$ এবং তাদের মধ্যবর্তী লম্ব দূরত্ব $h$ হলে

$$\text{ক্ষেত্রফল}=\frac{h(a+b)}{2}$$

অর্থাৎ (সমান্তরাল বাহু দুটির গড়) $\times$ (লম্ব দূরত্ব)।
:::

::: warn
$a$ ও $b$ হবে **সমান্তরাল** বাহু দুটি, হেলানো বাহু নয়। হেলানো বাহু দেওয়া থাকলে আগে লম্ব টেনে পিথাগোরাস দিয়ে $h$ বের করতে হয় (উদাহরণ ১৪ দেখো)।
:::

::: example অতিরিক্ত উদাহরণ (গ): সরাসরি সূত্র
একটি ট্রাপিজিয়ামের সমান্তরাল বাহু $18$ সেমি ও $12$ সেমি, মধ্যবর্তী লম্ব দূরত্ব $7$ সেমি। ক্ষেত্রফল কত?

::: sol
$$\frac{h(a+b)}{2}=\frac{7\times(18+12)}{2}=\frac{7\times30}{2}=105$$
**উত্তর:** $105$ বর্গ সেমি
:::
:::
