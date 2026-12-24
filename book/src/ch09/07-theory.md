## ৯.৪ বিশেষ কোণ ও পূরক কোণের ত্রিকোণমিতিক অনুপাত

এতক্ষণ অনুপাতের মান বের করতে হলে ত্রিভুজের বাহু অথবা অন্য একটি অনুপাত জানা লাগত। কিন্তু $30^\circ$, $45^\circ$ ও $60^\circ$ — এই তিনটি কোণের বেলায় শুধু কোণটি জানলেই চলে; জ্যামিতি থেকেই অনুপাতের *নিখুঁত* মান বেরিয়ে আসে।

### বিশেষ কিছু কোণের ত্রিকোণমিতিক অনুপাত

::: concept জ্যামিতি বক্সের দুটি ত্রিকোণী
তোমার জ্যামিতি বক্সে দুটি ত্রিকোণী (set square) আছে। একটির কোণ $30^\circ, 60^\circ, 90^\circ$; অন্যটির $45^\circ, 45^\circ, 90^\circ$। বাজারের ছোট ত্রিকোণী হোক বা শিক্ষকের বড় কাঠের ত্রিকোণী — কোণ একই, তাই ত্রিভুজগুলো সদৃশ, আর সদৃশ ত্রিভুজে বাহুর **অনুপাত** একই। অর্থাৎ প্রতিটি ত্রিকোণীর বাহুর অনুপাত একবার বের করলেই এই কোণগুলোর সব ত্রিকোণমিতিক অনুপাত চিরদিনের জন্য জানা হয়ে যায়।
:::

::: fig চিত্র: দুই ধরনের ত্রিকোণী ও তাদের বাহুর অনুপাত
<svg viewBox="0 0 460 215" width="430">
<polygon points="40,170 200,170 200,77.6" class="fillA sA"/>
<path d="M188 170 v-12 h12" class="thin"/>
<path d="M78 170 A38 38 0 0 0 72.9 151" class="arc"/>
<path d="M181 88.6 A22 22 0 0 0 200 99.6" class="arc"/>
<text x="94" y="163" class="num" text-anchor="middle">30°</text>
<text x="184" y="117" class="num" text-anchor="middle">60°</text>
<text x="120" y="190" class="num" text-anchor="middle">√3</text>
<text x="210" y="129" class="num">1</text>
<text x="112" y="113" class="num" text-anchor="middle">2</text>
<polygon points="280,170 400,170 400,50" class="fillB sB"/>
<path d="M388 170 v-12 h12" class="thin"/>
<path d="M310 170 A30 30 0 0 0 301.2 148.8" class="arc"/>
<path d="M382.3 67.7 A25 25 0 0 0 400 75" class="arc"/>
<text x="326" y="161" class="num" text-anchor="middle">45°</text>
<text x="385" y="93" class="num" text-anchor="middle">45°</text>
<text x="340" y="190" class="num" text-anchor="middle">1</text>
<text x="410" y="115" class="num">1</text>
<text x="328" y="104" class="num" text-anchor="middle">√2</text>
</svg>
:::

বাহুর এই অনুপাত ($1:\sqrt3:2$ এবং $1:1:\sqrt2$) কোথা থেকে এল, এবার সেটি প্রমাণসহ দেখি।

### $30^\circ$ ও $60^\circ$ কোণের অনুপাত নির্ণয়

মূল কৌশল হলো, $30^\circ$ কোণের সমকোণী ত্রিভুজটির নিচে তার একটি “আয়নার প্রতিচ্ছবি” বসানো। দুটি মিলে তখন একটি **সমবাহু ত্রিভুজ** হয়, আর $PM$ হয় সেই ত্রিভুজের একটি বাহুর ঠিক অর্ধেক। এখান থেকেই $PM$ ও অতিভুজের সম্পর্ক পাওয়া যায়।

::: fig চিত্র: $\angle XOZ=30^\circ$ থেকে সমবাহু $\triangle OPQ$ গঠন
<svg viewBox="0 0 320 290" width="340" class="anim">
<polygon points="50,150 205.9,60 205.9,240" class="fillA s9" style="stroke:none"/>
<line x1="50" y1="150" x2="290" y2="150" class="arrow s1"/>
<text x="38" y="155" class="lbl s1" text-anchor="middle">O</text>
<text x="302" y="155" class="lbl s1" text-anchor="middle">X</text>
<line x1="50" y1="150" x2="250.9" y2="34" class="arrow s2"/>
<text x="262" y="32" class="lbl s2" text-anchor="middle">Z</text>
<path d="M94 150 A44 44 0 0 0 88.1 128" pathLength="1" class="arc draw s3"/>
<text x="111" y="140" class="num s3" text-anchor="middle">30°</text>
<circle cx="205.9" cy="60" r="2.5" class="dot s4"/>
<text x="200" y="47" class="lbl s4" text-anchor="middle">P</text>
<line x1="205.9" y1="60" x2="205.9" y2="150" pathLength="1" class="draw s5"/>
<path d="M193.9 150 v-12 h12" class="thin s5"/>
<text x="219" y="167" class="lbl s5" text-anchor="middle">M</text>
<line x1="205.9" y1="150" x2="205.9" y2="240" pathLength="1" class="draw aux s6"/>
<line x1="199.9" y1="105" x2="211.9" y2="105" class="thin s6"/>
<line x1="199.9" y1="195" x2="211.9" y2="195" class="thin s6"/>
<text x="200" y="260" class="lbl s6" text-anchor="middle">Q</text>
<line x1="50" y1="150" x2="250.9" y2="266" class="aux arrow s7"/>
<text x="264" y="275" class="lbl s7" text-anchor="middle">Z′</text>
<path d="M88.1 172 A44 44 0 0 0 94 150" pathLength="1" class="arc draw s8"/>
<text x="111" y="169" class="num s8" text-anchor="middle">30°</text>
<path d="M183.4 73 A26 26 0 0 0 205.9 86" pathLength="1" class="arc draw s8"/>
<text x="185" y="99" class="num s8" text-anchor="middle">60°</text>
<path d="M205.9 214 A26 26 0 0 0 183.4 227" pathLength="1" class="arc draw s8"/>
<text x="185" y="211" class="num s8" text-anchor="middle">60°</text>
<text x="118" y="96" class="lbl s10" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">2</tspan>a</text>
<text x="118" y="214" class="lbl s10" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">2</tspan>a</text>
<text x="222" y="110" class="lbl s10" text-anchor="middle">a</text>
<text x="222" y="200" class="lbl s10" text-anchor="middle">a</text>
<text x="158" y="172" class="lbl s11" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">√</tspan><tspan style="font-family:KaTeX_Main;font-style:normal;text-decoration:overline">3</tspan>a</text>
</svg>
:::

**অঙ্কন:** $\angle XOZ=30^\circ$ নিই এবং $OZ$ বাহুতে যেকোনো বিন্দু $P$ নিই। $PM\perp OX$ আঁকি। $PM$ কে $Q$ পর্যন্ত বাড়াই যেন $MQ=PM$ হয়। $O,Q$ যোগ করে $Z'$ পর্যন্ত বাড়াই।

**বাহুর দৈর্ঘ্য নির্ণয়:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle POM$ ও $\triangle QOM$ এ $PM=QM$, $OM$ সাধারণ বাহু এবং $\angle PMO=\angle QMO=90^\circ$ | অঙ্কন অনুসারে; $PMQ$ সরলরেখা ও $PM\perp OX$ |
| ২. $\therefore \triangle POM\cong\triangle QOM$ | বাহু-কোণ-বাহু সর্বসমতা |
| ৩. $\angle QOM=\angle POM=30^\circ$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৪. $\angle OQM=\angle OPM=90^\circ-30^\circ=60^\circ$ | সূক্ষ্মকোণ দুটির সমষ্টি $90^\circ$ |
| ৫. $\angle POQ=30^\circ+30^\circ=60^\circ$ | ধাপ ৩ |
| ৬. $\therefore \triangle OPQ$ সমবাহু | তিনটি কোণই $60^\circ$ |
| ৭. $OP=2a$ ধরলে $PQ=2a$, তাই $PM=\dfrac12PQ=a$ | সমবাহু ত্রিভুজের বাহু সমান; $PM=MQ$ |
| ৮. $OM=\sqrt{OP^2-PM^2}=\sqrt{4a^2-a^2}=\sqrt3\,a$ | পিথাগোরাসের উপপাদ্য |

তাহলে একই $\triangle POM$ এর তিন বাহু $a$, $\sqrt3a$, $2a$ এবং তাতে $30^\circ$ ও $60^\circ$ দুটি কোণই আছে। কোন কোণ থেকে দেখছি, শুধু তার উপর বিপরীত ও সন্নিহিত বাহু বদলায়।

::: fig চিত্র: একই ত্রিভুজ, দুই কোণ থেকে দেখা
<svg viewBox="0 0 540 225" width="500" class="anim">
<text x="110" y="24" class="bn b" text-anchor="middle">30° কোণ থেকে</text>
<line x1="30" y1="170" x2="170" y2="89.2" class="thick sA"/>
<line x1="30" y1="170" x2="170" y2="170" class="thick sC s3"/>
<line x1="170" y1="170" x2="170" y2="89.2" class="thick sB s2"/>
<path d="M158 170 v-12 h12" class="thin"/>
<path d="M66 170 A36 36 0 0 0 61.2 152" class="arc s1"/>
<text x="82" y="163" class="num s1" text-anchor="middle">30°</text>
<text x="18" y="175" class="lbl" text-anchor="middle">O</text>
<text x="170" y="80" class="lbl" text-anchor="middle">P</text>
<text x="182" y="184" class="lbl" text-anchor="middle">M</text>
<text x="88" y="104" class="bn tA" text-anchor="end">অতিভুজ</text>
<text x="88" y="122" class="lbl tA" text-anchor="end"><tspan style="font-family:KaTeX_Main;font-style:normal">2</tspan>a</text>
<text x="180" y="126" class="bn tB s2">বিপরীত</text>
<text x="180" y="144" class="lbl tB s2">a</text>
<text x="100" y="190" class="bn tC s3" text-anchor="middle">সন্নিহিত</text>
<text x="100" y="213" class="lbl tC s3" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">√</tspan><tspan style="font-family:KaTeX_Main;font-style:normal;text-decoration:overline">3</tspan>a</text>
<text x="390" y="24" class="bn b" text-anchor="middle">60° কোণ থেকে</text>
<line x1="310" y1="170" x2="450" y2="89.2" class="thick sA"/>
<line x1="310" y1="170" x2="450" y2="170" class="thick sB s5"/>
<line x1="450" y1="170" x2="450" y2="89.2" class="thick sC s6"/>
<path d="M438 170 v-12 h12" class="thin"/>
<path d="M431 100.2 A22 22 0 0 0 450 111.2" class="arc s4"/>
<text x="432" y="126" class="num s4" text-anchor="middle">60°</text>
<text x="298" y="175" class="lbl" text-anchor="middle">O</text>
<text x="450" y="80" class="lbl" text-anchor="middle">P</text>
<text x="462" y="184" class="lbl" text-anchor="middle">M</text>
<text x="368" y="104" class="bn tA" text-anchor="end">অতিভুজ</text>
<text x="368" y="122" class="lbl tA" text-anchor="end"><tspan style="font-family:KaTeX_Main;font-style:normal">2</tspan>a</text>
<text x="460" y="126" class="bn tC s6">সন্নিহিত</text>
<text x="460" y="144" class="lbl tC s6">a</text>
<text x="380" y="190" class="bn tB s5" text-anchor="middle">বিপরীত</text>
<text x="380" y="213" class="lbl tB s5" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">√</tspan><tspan style="font-family:KaTeX_Main;font-style:normal;text-decoration:overline">3</tspan>a</text>
</svg>
:::

::: formula $30^\circ$ কোণের ছয়টি অনুপাত (বিপরীত $PM=a$, সন্নিহিত $OM=\sqrt3a$, অতিভুজ $OP=2a$)
$$\begin{aligned}
\sin30^\circ&=\frac{PM}{OP}=\frac{a}{2a}=\frac12 & \operatorname{cosec}30^\circ&=\frac{OP}{PM}=\frac{2a}{a}=2\\[6pt]
\cos30^\circ&=\frac{OM}{OP}=\frac{\sqrt3a}{2a}=\frac{\sqrt3}2 & \sec30^\circ&=\frac{OP}{OM}=\frac{2a}{\sqrt3a}=\frac2{\sqrt3}\\[6pt]
\tan30^\circ&=\frac{PM}{OM}=\frac{a}{\sqrt3a}=\frac1{\sqrt3} & \cot30^\circ&=\frac{OM}{PM}=\frac{\sqrt3a}{a}=\sqrt3
\end{aligned}$$
:::

::: formula $60^\circ$ কোণের ছয়টি অনুপাত (বিপরীত $OM=\sqrt3a$, সন্নিহিত $PM=a$, অতিভুজ $OP=2a$)
$$\begin{aligned}
\sin60^\circ&=\frac{OM}{OP}=\frac{\sqrt3a}{2a}=\frac{\sqrt3}2 & \operatorname{cosec}60^\circ&=\frac{OP}{OM}=\frac{2a}{\sqrt3a}=\frac2{\sqrt3}\\[6pt]
\cos60^\circ&=\frac{PM}{OP}=\frac{a}{2a}=\frac12 & \sec60^\circ&=\frac{OP}{PM}=\frac{2a}{a}=2\\[6pt]
\tan60^\circ&=\frac{OM}{PM}=\frac{\sqrt3a}{a}=\sqrt3 & \cot60^\circ&=\frac{PM}{OM}=\frac{a}{\sqrt3a}=\frac1{\sqrt3}
\end{aligned}$$
:::

লক্ষ করো, প্রতিটি অনুপাতে $a$ কেটে গেছে। তাই $P$ বিন্দু কাছে বা দূরে যেখানেই নাও, মান বদলায় না।

::: warn
কোণ দ্বিগুণ হলে অনুপাত দ্বিগুণ হয় **না**। $\sin30^\circ=\dfrac12$, কিন্তু $\sin60^\circ=\dfrac{\sqrt3}2$, এটি $2\times\dfrac12=1$ নয়। একইভাবে $\sin(30^\circ+30^\circ)$ আর $\sin30^\circ+\sin30^\circ$ এক কথা নয়।
:::

### $45^\circ$ কোণের অনুপাত নির্ণয়

সমকোণী ত্রিভুজের একটি সূক্ষ্মকোণ $45^\circ$ হলে অন্যটিও $90^\circ-45^\circ=45^\circ$। দুই কোণ সমান, তাই তাদের বিপরীত বাহুও সমান; ত্রিভুজটি *সমদ্বিবাহু সমকোণী*, যেন একটি বর্গক্ষেত্রকে কর্ণ বরাবর কেটে নেওয়া অর্ধেক।

::: fig চিত্র: $\angle XOZ=45^\circ$ হলে $PM=OM$
<svg viewBox="0 0 290 235" width="310" class="anim">
<polygon points="50,200 190,200 190,60" class="fillB s6" style="stroke:none"/>
<line x1="50" y1="200" x2="255" y2="200" class="arrow s1"/>
<text x="38" y="207" class="lbl s1" text-anchor="middle">O</text>
<text x="267" y="205" class="lbl s1" text-anchor="middle">X</text>
<line x1="50" y1="200" x2="224" y2="26" class="arrow s2"/>
<text x="235" y="24" class="lbl s2" text-anchor="middle">Z</text>
<path d="M90 200 A40 40 0 0 0 78.3 171.7" pathLength="1" class="arc draw s2"/>
<text x="105" y="188" class="num s2" text-anchor="middle">45°</text>
<circle cx="190" cy="60" r="2.5" class="dot s3"/>
<text x="180" y="52" class="lbl s3" text-anchor="middle">P</text>
<line x1="190" y1="60" x2="190" y2="200" pathLength="1" class="draw s3"/>
<path d="M178 200 v-12 h12" class="thin s3"/>
<text x="190" y="220" class="lbl s3" text-anchor="middle">M</text>
<path d="M170.2 79.8 A28 28 0 0 0 190 88" pathLength="1" class="arc draw s4"/>
<text x="173" y="108" class="num s4" text-anchor="middle">45°</text>
<line x1="120" y1="194" x2="120" y2="206" class="thin s5"/>
<line x1="184" y1="130" x2="196" y2="130" class="thin s5"/>
<text x="120" y="222" class="lbl s5" text-anchor="middle">a</text>
<text x="206" y="135" class="lbl s5" text-anchor="middle">a</text>
<text x="104" y="122" class="lbl s6" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">√</tspan><tspan style="font-family:KaTeX_Main;font-style:normal;text-decoration:overline">2</tspan>a</text>
</svg>
:::

**নির্ণয়:** $\angle XOZ=45^\circ$ এবং $OZ$ এর উপর $P$ একটি বিন্দু; $PM\perp OX$ আঁকি। $\triangle OPM$ এ $\angle POM=45^\circ$, সুতরাং $\angle OPM=45^\circ$। অতএব $PM=OM=a$ (ধরি)। পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
OP^2&=OM^2+PM^2=a^2+a^2=2a^2\\
\therefore\ OP&=\sqrt2\,a
\end{aligned}$$

::: formula $45^\circ$ কোণের ছয়টি অনুপাত (বিপরীত $PM=a$, সন্নিহিত $OM=a$, অতিভুজ $OP=\sqrt2a$)
$$\begin{aligned}
\sin45^\circ&=\frac{PM}{OP}=\frac{a}{\sqrt2a}=\frac1{\sqrt2} & \operatorname{cosec}45^\circ&=\frac1{\sin45^\circ}=\sqrt2\\[6pt]
\cos45^\circ&=\frac{OM}{OP}=\frac{a}{\sqrt2a}=\frac1{\sqrt2} & \sec45^\circ&=\frac1{\cos45^\circ}=\sqrt2\\[6pt]
\tan45^\circ&=\frac{PM}{OM}=\frac aa=1 & \cot45^\circ&=\frac1{\tan45^\circ}=1
\end{aligned}$$
:::

::: steps মান ভুলে গেলে পরীক্ষার খাতার কোণে যা করবে
1. **ত্রিভুজ আঁকো:** $30^\circ$ বা $60^\circ$ হলে $30^\circ$-$60^\circ$-$90^\circ$, আর $45^\circ$ হলে সমদ্বিবাহু সমকোণী ত্রিভুজ।
2. **বাহু বসাও:** প্রথমটিতে $1,\ \sqrt3,\ 2$ (ছোট কোণ $30^\circ$ এর সামনে ছোট বাহু $1$, সমকোণের সামনে $2$); দ্বিতীয়টিতে $1,\ 1,\ \sqrt2$।
3. **কোণে দাঁড়াও:** যে কোণের মান চাও সেখান থেকে বিপরীত ও সন্নিহিত বাহু চিনে নাও।
4. **অনুপাত লেখো:** সংজ্ঞা অনুযায়ী ভাগ করো।
:::

### তিনটি কোণ পাশাপাশি

::: compare $30^\circ$, $45^\circ$ ও $60^\circ$ এর অনুপাত
| অনুপাত | $30^\circ$ | $45^\circ$ | $60^\circ$ |
|---|---|---|---|
| $\sin$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $\dfrac{\sqrt3}2$ |
| $\cos$ | $\dfrac{\sqrt3}2$ | $\dfrac1{\sqrt2}$ | $\dfrac12$ |
| $\tan$ | $\dfrac1{\sqrt3}$ | $1$ | $\sqrt3$ |
| $\cot$ | $\sqrt3$ | $1$ | $\dfrac1{\sqrt3}$ |
| $\sec$ | $\dfrac2{\sqrt3}$ | $\sqrt2$ | $2$ |
| $\operatorname{cosec}$ | $2$ | $\sqrt2$ | $\dfrac2{\sqrt3}$ |
:::

::: tip মান ঠিক হলো কি না, এক নজরে যাচাই
কোণ $30^\circ\to45^\circ\to60^\circ$ বাড়লে $\sin$, $\tan$, $\sec$ বাড়ে; আর $\cos$, $\cot$, $\operatorname{cosec}$ কমে। দশমিকে $\dfrac12=0.5$, $\dfrac1{\sqrt2}\approx0.707$, $\dfrac{\sqrt3}2\approx0.866$।
:::

::: example অতিরিক্ত উদাহরণ: কোণ জানা, বাহু নির্ণয়
$\triangle ABC$ এ $\angle B=90^\circ$, $\angle C=30^\circ$ এবং অতিভুজ $AC=10$ সেমি। $AB$ ও $BC$ নির্ণয় করো।

::: sol
$\angle C$ এর বিপরীত বাহু $AB$, সন্নিহিত বাহু $BC$।

$$\begin{aligned}
\sin30^\circ&=\frac{AB}{AC} \;\Rightarrow\; \frac12=\frac{AB}{10} \;\Rightarrow\; AB=5\\[4pt]
\cos30^\circ&=\frac{BC}{AC} \;\Rightarrow\; \frac{\sqrt3}2=\frac{BC}{10} \;\Rightarrow\; BC=5\sqrt3
\end{aligned}$$

যাচাই: $5^2+(5\sqrt3)^2=25+75=100=10^2$।

**উত্তর:** $AB=5$ সেমি, $BC=5\sqrt3$ সেমি।
:::
:::

::: example অতিরিক্ত উদাহরণ: বাহু জানা, কোণ নির্ণয়
সমকোণী ত্রিভুজে সূক্ষ্মকোণ $\theta$ এর বিপরীত বাহু $4$ সেমি ও অতিভুজ $4\sqrt2$ সেমি। $\theta$ কত?

::: sol
$$\sin\theta=\frac{\text{বিপরীত}}{\text{অতিভুজ}}=\frac4{4\sqrt2}=\frac1{\sqrt2}=\sin45^\circ$$

$\theta$ সূক্ষ্মকোণ, আর সূক্ষ্মকোণ বাড়লে $\sin$ এর মানও বাড়ে; তাই একই মান দুটি আলাদা সূক্ষ্মকোণে হতে পারে না।

**উত্তর:** $\theta=45^\circ$
:::
:::

::: example অতিরিক্ত উদাহরণ: মান বসিয়ে সরল করা
মান নির্ণয় করো: $\tan^230^\circ+\sec^245^\circ-2\cos60^\circ$

::: sol
$$\begin{aligned}
\tan^230^\circ+\sec^245^\circ-2\cos60^\circ
&=\left(\frac1{\sqrt3}\right)^2+(\sqrt2)^2-2\cdot\frac12\\
&=\frac13+2-1\\
&=\frac43
\end{aligned}$$
**উত্তর:** $\dfrac43$
:::
:::

::: warn
$\tan^230^\circ$ মানে $(\tan30^\circ)^2$, অর্থাৎ আগে $\tan30^\circ$ এর মান, পরে বর্গ। এটি $\tan(30^2)^\circ$ বা $\tan 60^\circ$ নয়।
:::

### পূরক কোণের ত্রিকোণমিতিক অনুপাত

উপরের ছকটি আরেকবার দেখো: $\sin30^\circ=\cos60^\circ$, $\tan30^\circ=\cot60^\circ$, $\sec30^\circ=\operatorname{cosec}60^\circ$। এটি কাকতালীয় নয়। একই সমকোণী ত্রিভুজে $30^\circ$ এর *বিপরীত* বাহুটিই $60^\circ$ এর *সন্নিহিত* বাহু।

::: formula পূরক কোণ (complementary angle)
দুটি **সূক্ষ্মকোণের** পরিমাপের সমষ্টি $90^\circ$ হলে তাদের একটি অপরটির **পূরক কোণ**। সাধারণভাবে $\theta$ ও $(90^\circ-\theta)$ পরস্পর পূরক কোণ, যেখানে $0^\circ<\theta<90^\circ$।
:::

::: cards পূরক কোণের জোড়া
- **$30^\circ$ ও $60^\circ$**
  $30^\circ+60^\circ=90^\circ$
- **$15^\circ$ ও $75^\circ$**
  $15^\circ+75^\circ=90^\circ$
- **$45^\circ$ ও $45^\circ$**
  $45^\circ$ নিজেই নিজের পূরক
- **$\theta$ ও $90^\circ-\theta$**
  যেকোনো সূক্ষ্মকোণ $\theta$ এর জন্য
:::

#### সূত্রগুলো কেন সত্য

::: fig চিত্র: $\triangle POM$ এ $\angle POM=\theta$ হলে $\angle OPM=90^\circ-\theta$
<svg viewBox="0 0 320 215" width="340" class="anim">
<polygon points="50,180 220,180 220,60" class="fillC s5" style="stroke:none"/>
<line x1="50" y1="180" x2="288" y2="180" class="arrow s1"/>
<text x="38" y="186" class="lbl s1" text-anchor="middle">O</text>
<text x="300" y="185" class="lbl s1" text-anchor="middle">X</text>
<line x1="50" y1="180" x2="265" y2="28.2" class="arrow s2"/>
<text x="277" y="28" class="lbl s2" text-anchor="middle">Y</text>
<path d="M94 180 A44 44 0 0 0 85.9 154.6" pathLength="1" class="arc draw s2"/>
<text x="106" y="170" class="lbl s2" text-anchor="middle">θ</text>
<circle cx="220" cy="60" r="2.5" class="dot s3"/>
<text x="212" y="50" class="lbl s3" text-anchor="middle">P</text>
<line x1="220" y1="60" x2="220" y2="180" pathLength="1" class="draw s4"/>
<path d="M208 180 v-12 h12" class="thin s4"/>
<text x="220" y="200" class="lbl s4" text-anchor="middle">M</text>
<path d="M193.9 78.4 A32 32 0 0 0 220 92" pathLength="1" class="arc draw s5"/>
<text x="191" y="115" class="lbl s5" text-anchor="middle"><tspan style="font-family:KaTeX_Main;font-style:normal">90°−</tspan>θ</text>
</svg>
:::

$\angle XOY=\theta$ এবং $OY$ বাহুর উপর $P$ একটি বিন্দু; $PM\perp OX$ আঁকি। ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ এবং $\angle PMO=90^\circ$, কাজেই

$$\angle OPM+\angle POM=90^\circ \;\Rightarrow\; \angle OPM=90^\circ-\theta$$

এখন একই তিন বাহুকে দুই কোণ থেকে পড়ি:

| কোণ | বিপরীত বাহু | সন্নিহিত বাহু | অতিভুজ |
|---|---|---|---|
| $\angle POM=\theta$ | $PM$ | $OM$ | $OP$ |
| $\angle OPM=90^\circ-\theta$ | $OM$ | $PM$ | $OP$ |

বিপরীত ও সন্নিহিত বাহু জায়গা বদল করেছে, অতিভুজ একই আছে। তাই $\angle OPM$ এর প্রতিটি অনুপাত আসলে $\angle POM$ এর কোনো একটি অনুপাতের সমান:

$$\begin{aligned}
\sin(90^\circ-\theta)&=\frac{OM}{OP}=\cos\theta & \cos(90^\circ-\theta)&=\frac{PM}{OP}=\sin\theta\\[6pt]
\tan(90^\circ-\theta)&=\frac{OM}{PM}=\cot\theta & \cot(90^\circ-\theta)&=\frac{PM}{OM}=\tan\theta\\[6pt]
\sec(90^\circ-\theta)&=\frac{OP}{PM}=\operatorname{cosec}\theta & \operatorname{cosec}(90^\circ-\theta)&=\frac{OP}{OM}=\sec\theta
\end{aligned}$$

::: formula পূরক কোণের ছয়টি সূত্র ($\theta$ সূক্ষ্মকোণ)
| সূত্র | কথায় |
|:---|:---|
| $\sin(90^\circ-\theta)=\cos\theta$ | পূরক কোণের sine = কোণের cosine |
| $\cos(90^\circ-\theta)=\sin\theta$ | পূরক কোণের cosine = কোণের sine |
| $\tan(90^\circ-\theta)=\cot\theta$ | পূরক কোণের tangent = কোণের cotangent |
| $\cot(90^\circ-\theta)=\tan\theta$ | পূরক কোণের cotangent = কোণের tangent |
| $\sec(90^\circ-\theta)=\operatorname{cosec}\theta$ | পূরক কোণের secant = কোণের cosecant |
| $\operatorname{cosec}(90^\circ-\theta)=\sec\theta$ | পূরক কোণের cosecant = কোণের secant |
:::

::: tip “co” দেখলেই পূরক
**co**sine, **co**tangent, **co**secant নামের “co” এসেছে **co**mplementary (পূরক) থেকে। তাই মনে রাখার নিয়ম একটাই: পূরক কোণে গেলে “co” থাকলে উঠে যায়, না থাকলে বসে।
$$\sin\leftrightarrow\cos \qquad \tan\leftrightarrow\cot \qquad \sec\leftrightarrow\operatorname{cosec}$$
:::

::: warn
পূরক কোণে $\sin$ বদলে $\cos$ হয়, $\operatorname{cosec}$ **নয়**। $\operatorname{cosec}\theta$ হলো $\sin\theta$ এর *বিপরীত ভগ্নাংশ* (গুণাত্মক বিপরীত), আর $\cos\theta$ হলো *পূরক কোণের* $\sin$। দুটি আলাদা সম্পর্ক। আবার $\sin(90^\circ-\theta)$ কে $\sin90^\circ-\sin\theta$ লেখাও ভুল।
:::

::: example অতিরিক্ত উদাহরণ: অচেনা কোণ, তবু মান বের হয়
মান নির্ণয় করো: (ক) $\dfrac{\sin18^\circ}{\cos72^\circ}+\dfrac{\tan35^\circ}{\cot55^\circ}$  (খ) $\tan15^\circ\cdot\tan45^\circ\cdot\tan75^\circ$

::: sol
$18^\circ$ বা $15^\circ$ এর মান আমাদের জানা নেই, কিন্তু $18^\circ+72^\circ$, $35^\circ+55^\circ$ ও $15^\circ+75^\circ$ প্রতিটিই $90^\circ$।

**(ক)** $\cos72^\circ=\cos(90^\circ-18^\circ)=\sin18^\circ$ এবং $\cot55^\circ=\cot(90^\circ-35^\circ)=\tan35^\circ$

$$\therefore\ \frac{\sin18^\circ}{\sin18^\circ}+\frac{\tan35^\circ}{\tan35^\circ}=1+1=2$$

**(খ)** $\tan75^\circ=\tan(90^\circ-15^\circ)=\cot15^\circ$

$$\begin{aligned}
\tan15^\circ\cdot\tan45^\circ\cdot\tan75^\circ&=\tan15^\circ\cdot1\cdot\cot15^\circ\\
&=\tan15^\circ\cdot\frac1{\tan15^\circ}\\
&=1
\end{aligned}$$

**উত্তর:** (ক) $2$, (খ) $1$
:::
:::

::: example অতিরিক্ত উদাহরণ: $\sin$ ও $\cos$ সমান হলে কোণ নির্ণয়
$3\theta$ ও $2\theta$ সূক্ষ্মকোণ এবং $\sin3\theta=\cos2\theta$ হলে $\theta$ এর মান নির্ণয় করো।

::: sol
ডানপক্ষকে $\sin$ এ আনি, যাতে দুই পাশে একই অনুপাত থাকে।

$$\begin{aligned}
\sin3\theta&=\cos2\theta\\
\sin3\theta&=\sin(90^\circ-2\theta) &&[\because \sin(90^\circ-A)=\cos A]\\
3\theta&=90^\circ-2\theta &&[\text{দুটিই সূক্ষ্মকোণ}]\\
5\theta&=90^\circ\\
\theta&=18^\circ
\end{aligned}$$

যাচাই: $3\theta=54^\circ$, $2\theta=36^\circ$ এবং $54^\circ+36^\circ=90^\circ$, তাই $\sin54^\circ=\cos36^\circ$।

**উত্তর:** $\theta=18^\circ$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮৮)
$\sec(90^\circ-\theta)=\dfrac53$ হলে, $\operatorname{cosec}\theta-\cot\theta$ এর মান নির্ণয় করো।

::: sol
পূরক কোণের সূত্র থেকে $\sec(90^\circ-\theta)=\operatorname{cosec}\theta$, সুতরাং $\operatorname{cosec}\theta=\dfrac53$।

আবার $\operatorname{cosec}^2\theta-\cot^2\theta=1$ থেকে

$$\begin{aligned}
\cot^2\theta&=\operatorname{cosec}^2\theta-1\\
&=\left(\frac53\right)^2-1\\
&=\frac{25}9-1=\frac{16}9\\
\therefore\ \cot\theta&=\frac43 \qquad[\theta\text{ সূক্ষ্মকোণ, তাই }\cot\theta>0]
\end{aligned}$$

$$\therefore\ \operatorname{cosec}\theta-\cot\theta=\frac53-\frac43=\frac13$$

**উত্তর:** $\dfrac13$
:::
:::
