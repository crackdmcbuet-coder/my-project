### সমান্তরাল সংযোগ (পাঠ্যবই ১১.২.৫)

::: formula সমান্তরাল সংযোগ (Parallel Connection)
কয়েকটি রোধের এক দিকের মাথাগুলো একটি বিন্দুতে (বা একই তারে) এবং অন্য দিকের মাথাগুলো আরেকটি বিন্দুতে যুক্ত থাকলে তাকে সমান্তরাল সংযোগ বলে। এখানে প্রতিটি রোধের দুই প্রান্তে **একই বিভব পার্থক্য** থাকে।
:::

::: concept নদীর দুই শাখা
একটি নদী দ্বীপের দুই পাশ দিয়ে দুই শাখায় ভাগ হয়ে আবার এক হলো। দুই শাখার পানি যোগ করলে মূল নদীর পানিই পাওয়া যায়, আর চওড়া শাখায় পানি যায় বেশি। সমান্তরাল বর্তনীতেও মোট প্রবাহ শাখাগুলোয় ভাগ হয়, আর **কম রোধের** শাখায় প্রবাহ বেশি হয়।
:::

::: fig চিত্র ১১.১৩: সমান্তরালে দুটি রোধ; $I$ প্রবাহ $B$-তে ভাগ হয়ে $E$-তে আবার মেলে
<svg viewBox="0 0 470 270" width="440" class="anim">
<g class="s1">
<line x1="100" y1="60" x2="100" y2="135" class="sR"/>
<line x1="83" y1="135" x2="117" y2="135" class="thick"/>
<line x1="91" y1="145" x2="109" y2="145" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="100" y1="145" x2="100" y2="220" class="sA"/>
<text x="72" y="145" class="lbl" text-anchor="middle">V</text>
<line x1="100" y1="220" x2="100" y2="233" class="sA"/>
<line x1="87" y1="233" x2="113" y2="233" class="sA"/>
<line x1="92" y1="238" x2="108" y2="238" class="sA"/>
<line x1="96.5" y1="243" x2="103.5" y2="243" class="sA"/>
</g>
<g class="s2">
<line x1="100" y1="60" x2="370" y2="60" class="sR"/>
<line x1="100" y1="220" x2="370" y2="220" class="sA"/>
</g>
<g class="s3">
<line x1="250" y1="60" x2="250" y2="119" class="sR"/>
<path d="M250 119 L258 122.5 L242 129.5 L258 136.5 L242 143.5 L258 150.5 L242 157.5 L250 161" class="sN thick"/>
<line x1="250" y1="161" x2="250" y2="220" class="sA"/>
<text x="266" y="145" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s4">
<line x1="370" y1="60" x2="370" y2="119" class="sR"/>
<path d="M370 119 L378 122.5 L362 129.5 L378 136.5 L362 143.5 L378 150.5 L362 157.5 L370 161" class="sN thick"/>
<line x1="370" y1="161" x2="370" y2="220" class="sA"/>
<text x="386" y="145" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s5">
<text x="100" y="48" class="lbl" text-anchor="middle">A</text>
<text x="250" y="48" class="lbl" text-anchor="middle">B</text>
<text x="370" y="48" class="lbl" text-anchor="middle">C</text>
<text x="84" y="217" class="lbl" text-anchor="middle">F</text>
<text x="250" y="242" class="lbl" text-anchor="middle">E</text>
<text x="370" y="242" class="lbl" text-anchor="middle">D</text>
<circle cx="100" cy="60" r="3" class="dot"/>
<circle cx="100" cy="220" r="3" class="dot"/>
<circle cx="250" cy="60" r="3" class="dot"/>
<circle cx="250" cy="220" r="3" class="dot"/>
<circle cx="370" cy="60" r="3" class="dot"/>
<circle cx="370" cy="220" r="3" class="dot"/>
<rect x="395" y="49" width="34" height="22" rx="7" class="fillR sR"/>
<text x="412" y="65" class="num tR" text-anchor="middle">V</text>
<rect x="395" y="209" width="34" height="22" rx="7" class="fillA sA"/>
<text x="412" y="225" class="num tA" text-anchor="middle">0</text>
</g>
<g class="s6">
<line x1="150" y1="75" x2="205" y2="75" class="sB thick arrow"/>
<text x="178" y="94" class="lbl tB" text-anchor="middle">I</text>
</g>
<g class="s7">
<line x1="226" y1="114" x2="226" y2="166" class="sC thick arrow"/>
<text x="208" y="146" class="lbl tC" text-anchor="middle">I<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="346" y1="114" x2="346" y2="166" class="sD thick arrow"/>
<text x="328" y="146" class="lbl tD" text-anchor="middle">I<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s8">
<line x1="205" y1="206" x2="150" y2="206" class="sB thick arrow"/>
<text x="178" y="198" class="lbl tB" text-anchor="middle">I</text>
</g>
<g class="s9">
<circle cx="118.6" cy="60" r="4" class="fillGold sB thin"><animateMotion dur="5s" repeatCount="indefinite" path="M0 0 L131.4 0 L131.4 160 L-18.6 160 L-18.6 0 L0 0"/></circle>
<circle cx="250" cy="83.6" r="4" class="fillGold sB thin"><animateMotion dur="5s" repeatCount="indefinite" path="M0 0 L0 136.4 L-150 136.4 L-150 -23.6 L0 -23.6 L0 0"/></circle>
<circle cx="231.4" cy="220" r="4" class="fillGold sB thin"><animateMotion dur="5s" repeatCount="indefinite" path="M0 0 L-131.4 0 L-131.4 -160 L18.6 -160 L18.6 0 L0 0"/></circle>
<circle cx="100" cy="196.4" r="4" class="fillGold sB thin"><animateMotion dur="5s" repeatCount="indefinite" path="M0 0 L0 -136.4 L150 -136.4 L150 23.6 L0 23.6 L0 0"/></circle>
<circle cx="207.5" cy="60" r="4" class="fillGold sB thin"><animateMotion dur="8s" repeatCount="indefinite" path="M0 0 L162.5 0 L162.5 160 L-107.5 160 L-107.5 0 L0 0"/></circle>
<circle cx="370" cy="112.5" r="4" class="fillGold sB thin"><animateMotion dur="8s" repeatCount="indefinite" path="M0 0 L0 107.5 L-270 107.5 L-270 -52.5 L0 -52.5 L0 0"/></circle>
<circle cx="262.5" cy="220" r="4" class="fillGold sB thin"><animateMotion dur="8s" repeatCount="indefinite" path="M0 0 L-162.5 0 L-162.5 -160 L107.5 -160 L107.5 0 L0 0"/></circle>
<circle cx="100" cy="167.5" r="4" class="fillGold sB thin"><animateMotion dur="8s" repeatCount="indefinite" path="M0 0 L0 -107.5 L270 -107.5 L270 52.5 L0 52.5 L0 0"/></circle>
</g>
</svg>
:::

::: steps প্রবাহের যাত্রাপথ
1. **বের হওয়া:** ব্যাটারির উচ্চ বিভবের প্রান্ত থেকে $I$ বের হয়ে $A$ হয়ে $B$-তে পৌঁছায়।
2. **ভাগ হওয়া:** $B$ বিন্দুতে $I$ দুই ভাগ হয়; $I_1$ যায় $R_1$ দিয়ে ($B\to E$), $I_2$ যায় $R_2$ দিয়ে ($C\to D$)।
3. **মিলে যাওয়া:** $E$ বিন্দুতে $I_1$ ও $I_2$ আবার এক হয়ে $I$ হয়।
4. **ফিরে আসা:** পুরো $I$ প্রবাহ $F$ হয়ে ব্যাটারিতে ফেরে। পথে চার্জ নতুন করে জন্মায় না, নষ্টও হয় না।
:::

| বিন্দু | বিভব | কেন |
|---|---|:---|
| $A,\ B,\ C$ | $V$ | একই তারে যুক্ত, তারের রোধ ধরা হয় না |
| $D,\ E,\ F$ | $0$ | একই তারে যুক্ত এবং $F$ ভূমিসংলগ্ন |

#### তুল্য রোধের প্রতিপাদন

$B$ বিন্দুতে যত প্রবাহ ঢোকে, ততটাই বের হয়:

$$I = I_1+I_2$$

প্রতিটি রোধে ও'মের সূত্র প্রয়োগ করি:

$$\begin{aligned}
I_1 &= \frac{V_B-V_E}{R_1} = \frac{V-0}{R_1} = \frac{V}{R_1} \\
I_2 &= \frac{V_C-V_D}{R_2} = \frac{V-0}{R_2} = \frac{V}{R_2}
\end{aligned}$$

দুটি যোগ করলে

$$\begin{aligned}
I &= \frac{V}{R_1}+\frac{V}{R_2} \\
&= V\left(\frac{1}{R_1}+\frac{1}{R_2}\right)
\end{aligned}$$

তুল্য রোধ $R$ হলে $I=\dfrac{V}{R}=V\cdot\dfrac{1}{R}$। কাজেই

$$\frac{1}{R} = \frac{1}{R_1}+\frac{1}{R_2}$$

রোধ দুইয়ের বেশি হলেও প্রতিটির বিভব পার্থক্য $V$, আর সব শাখার প্রবাহের যোগফলই মোট $I$:

$$\begin{aligned}
I &= \frac{V}{R_1}+\frac{V}{R_2}+\cdots+\frac{V}{R_n} \\
\therefore\ \frac{1}{R}=\frac{I}{V} &= \frac{1}{R_1}+\frac{1}{R_2}+\cdots+\frac{1}{R_n}
\end{aligned}$$

::: formula সমান্তরাল সংযোগের সূত্র
$$\frac{1}{R} = \frac{1}{R_1}+\frac{1}{R_2}+\frac{1}{R_3}+\cdots+\frac{1}{R_n}$$

শাখার প্রবাহ: $\ I_1=\dfrac{V}{R_1},\quad I_2=\dfrac{V}{R_2},\quad I=I_1+I_2$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $R_1, R_2, \ldots, R_n$ | আলাদা আলাদা রোধ | $\Omega$ |
| $R$ | তুল্য রোধ | $\Omega$ |
| $V$ | প্রতিটি রোধের দুই প্রান্তের বিভব পার্থক্য | $\mathrm{V}$ |
| $I_1, I_2$ | $R_1$ ও $R_2$-এর ভেতর দিয়ে প্রবাহ | $\mathrm{A}$ |
| $I$ | মোট প্রবাহ | $\mathrm{A}$ |

(পাঠ্যবইয়ের ৩১৭ পৃষ্ঠায় সাধারণ সূত্রটিতে $\dfrac{1}{R_2}$ ও $\dfrac{1}{R_3}$-এর মাঝের $+$ চিহ্নটি ছাপায় বাদ গেছে; সেখানে $+$ হবে।)
:::

::: fig চিত্র ১১.১৪: সমান্তরালে লাগানো $n$টি রোধ ⇒ একটি তুল্য রোধ $R$
<svg viewBox="0 0 530 185" width="520">
<line x1="50" y1="40" x2="50" y2="90" class="sR"/>
<line x1="33" y1="90" x2="67" y2="90" class="thick"/>
<line x1="41" y1="100" x2="59" y2="100" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="50" y1="100" x2="50" y2="150" class="sA"/>
<text x="22" y="100" class="lbl" text-anchor="middle">V</text>
<line x1="50" y1="150" x2="50" y2="163" class="sA"/>
<line x1="37" y1="163" x2="63" y2="163" class="sA"/>
<line x1="42" y1="168" x2="58" y2="168" class="sA"/>
<line x1="46.5" y1="173" x2="53.5" y2="173" class="sA"/>
<line x1="50" y1="40" x2="250" y2="40" class="sR"/>
<line x1="250" y1="40" x2="295" y2="40" class="sR dash"/>
<line x1="295" y1="40" x2="320" y2="40" class="sR"/>
<line x1="50" y1="150" x2="250" y2="150" class="sA"/>
<line x1="250" y1="150" x2="295" y2="150" class="sA dash"/>
<line x1="295" y1="150" x2="320" y2="150" class="sA"/>
<line x1="105" y1="40" x2="105" y2="74" class="sR"/>
<path d="M105 74 L113 77.5 L97 84.5 L113 91.5 L97 98.5 L113 105.5 L97 112.5 L105 116" class="sN thick"/>
<line x1="105" y1="116" x2="105" y2="150" class="sA"/>
<text x="117" y="100" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="165" y1="40" x2="165" y2="74" class="sR"/>
<path d="M165 74 L173 77.5 L157 84.5 L173 91.5 L157 98.5 L173 105.5 L157 112.5 L165 116" class="sN thick"/>
<line x1="165" y1="116" x2="165" y2="150" class="sA"/>
<text x="177" y="100" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="225" y1="40" x2="225" y2="74" class="sR"/>
<path d="M225 74 L233 77.5 L217 84.5 L233 91.5 L217 98.5 L233 105.5 L217 112.5 L225 116" class="sN thick"/>
<line x1="225" y1="116" x2="225" y2="150" class="sA"/>
<text x="237" y="100" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">3</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="320" y1="40" x2="320" y2="74" class="sR"/>
<path d="M320 74 L328 77.5 L312 84.5 L328 91.5 L312 98.5 L328 105.5 L312 112.5 L320 116" class="sN thick"/>
<line x1="320" y1="116" x2="320" y2="150" class="sA"/>
<text x="332" y="100" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">n</tspan><tspan dy="-4">&#8203;</tspan></text>
<polygon points="358,89 382,89 382,81 398,95 382,109 382,101 358,101" class="fillC sC"/>
<line x1="430" y1="40" x2="430" y2="90" class="sR"/>
<line x1="413" y1="90" x2="447" y2="90" class="thick"/>
<line x1="421" y1="100" x2="439" y2="100" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="430" y1="100" x2="430" y2="150" class="sA"/>
<line x1="430" y1="40" x2="495" y2="40" class="sR"/>
<line x1="430" y1="150" x2="495" y2="150" class="sA"/>
<line x1="495" y1="40" x2="495" y2="74" class="sR"/>
<path d="M495 74 L503 77.5 L487 84.5 L503 91.5 L487 98.5 L503 105.5 L487 112.5 L495 116" class="sN thick"/>
<line x1="495" y1="116" x2="495" y2="150" class="sA"/>
<text x="509" y="100" class="lbl tC b" text-anchor="start">R</text>
<line x1="430" y1="150" x2="430" y2="163" class="sA"/>
<line x1="417" y1="163" x2="443" y2="163" class="sA"/>
<line x1="422" y1="168" x2="438" y2="168" class="sA"/>
<line x1="426.5" y1="173" x2="433.5" y2="173" class="sA"/>
</svg>
:::

::: tip দুটি রোধের জন্য সহজ সূত্র
$\dfrac{1}{R}=\dfrac{1}{R_1}+\dfrac{1}{R_2}=\dfrac{R_1+R_2}{R_1R_2}$, তাই উল্টে নিলে

$$R=\frac{R_1R_2}{R_1+R_2} \qquad \text{(গুণফল} \div \text{যোগফল)}$$

- একই মানের $n$টি রোধ $r$ সমান্তরালে থাকলে $R=\dfrac{r}{n}$।
- তুল্য রোধ সবচেয়ে **ছোট** রোধটির চেয়েও ছোট। উত্তর মেলানোর এটি সবচেয়ে দ্রুত উপায়।
- প্রবাহ রোধের উল্টো অনুপাতে ভাগ হয়: $I_1:I_2=R_2:R_1$।
:::

::: warn তিনটি পরিচিত ভুল
- $\dfrac1R$ বের করেই থেমে যাওয়া। শেষে **উল্টে** $R$ নিতে হবে।
- $\dfrac1R=\dfrac1{R_1}+\dfrac1{R_2}$ থেকে $R=R_1+R_2$ লিখে ফেলা। $\dfrac12+\dfrac12=1$, কিন্তু $2+2=4$।
- "গুণফল ÷ যোগফল" তিনটি রোধে একবারে বসানো। এটি শুধু **দুটি** রোধের সূত্র; তিনটি হলে জোড়ায় জোড়ায় করো।
:::

#### রোধ যোগ করলে তুল্য রোধ কমে কেন?

$R=\rho\dfrac{L}{A}$ মনে করো। শ্রেণিতে রোধ জোড়া মানে তারটি যেন লম্বা হওয়া, তাই রোধ বাড়ে। সমান্তরালে রোধ জোড়া মানে তারটি যেন মোটা হওয়া, চার্জের জন্য চলার জায়গা বেশি, তাই রোধ কমে।

::: fig চিত্র: একই উপাদানের তার জুড়ে শ্রেণি ও সমান্তরাল সংযোগ বোঝা
<svg viewBox="0 0 520 190" width="500">
<line x1="260" y1="10" x2="260" y2="182" class="dash sG"/>
<text x="130" y="22" class="bn b tB" text-anchor="middle">শ্রেণি = লম্বা তার</text>
<text x="390" y="22" class="bn b tC" text-anchor="middle">সমান্তরাল = মোটা তার</text>
<path d="M30 60 H120 A8.4 15.0 0 0 1 120 90 H30 A8.4 15.0 0 0 1 30 60 Z" class="fillB sB"/><ellipse cx="30" cy="75.0" rx="8.4" ry="15.0" class="fillB sB"/>
<path d="M140 60 H230 A8.4 15.0 0 0 1 230 90 H140 A8.4 15.0 0 0 1 140 60 Z" class="fillY sN"/><ellipse cx="140" cy="75.0" rx="8.4" ry="15.0" class="fillY sN"/>
<text x="80" y="81" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="190" y="81" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="24" y1="108" x2="234" y2="108" class="arrow2 sB"/>
<text x="130" y="132" class="bn" text-anchor="middle">দৈর্ঘ্য L বাড়ল</text>
<text x="130" y="160" class="bn b tR" text-anchor="middle">রোধ বাড়ে</text>
<path d="M330 46 H440 A8.4 15.0 0 0 1 440 76 H330 A8.4 15.0 0 0 1 330 46 Z" class="fillB sB"/><ellipse cx="330" cy="61.0" rx="8.4" ry="15.0" class="fillB sB"/>
<path d="M330 78 H440 A8.4 15.0 0 0 1 440 108 H330 A8.4 15.0 0 0 1 330 78 Z" class="fillY sN"/><ellipse cx="330" cy="93.0" rx="8.4" ry="15.0" class="fillY sN"/>
<text x="390" y="67" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="390" y="99" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="462" y1="44" x2="462" y2="110" class="arrow2 sC"/>
<text x="390" y="132" class="bn" text-anchor="middle">প্রস্থচ্ছেদ A বাড়ল</text>
<text x="390" y="160" class="bn b tC" text-anchor="middle">রোধ কমে</text>
</svg>
:::

::: example বাড়তি উদাহরণ ৩: সমান্তরালে দুটি রোধ
চিত্র ১১.১৩-এর মতো বর্তনীতে $V=12\,\mathrm{V}$, $R_1=4\,\Omega$, $R_2=12\,\Omega$। তুল্য রোধ, $I_1$, $I_2$ ও $I$ কত?

::: fig চিত্র: সমান্তরালে $4\,\Omega$ ও $12\,\Omega$
<svg viewBox="0 0 490 205" width="430">
<line x1="80" y1="40" x2="80" y2="95" class="sR"/>
<line x1="63" y1="95" x2="97" y2="95" class="thick"/>
<line x1="71" y1="105" x2="89" y2="105" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="80" y1="105" x2="80" y2="160" class="sA"/>
<text x="56" y="105" class="num" text-anchor="end">12 V</text>
<line x1="80" y1="40" x2="380" y2="40" class="sR"/>
<line x1="80" y1="160" x2="380" y2="160" class="sA"/>
<line x1="220" y1="40" x2="220" y2="79" class="sR"/>
<path d="M220 79 L228 82.5 L212 89.5 L228 96.5 L212 103.5 L228 110.5 L212 117.5 L220 121" class="sN thick"/>
<line x1="220" y1="121" x2="220" y2="160" class="sA"/>
<line x1="380" y1="40" x2="380" y2="79" class="sR"/>
<path d="M380 79 L388 82.5 L372 89.5 L388 96.5 L372 103.5 L388 110.5 L372 117.5 L380 121" class="sN thick"/>
<line x1="380" y1="121" x2="380" y2="160" class="sA"/>
<text x="235" y="105" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan> = 4 Ω</text>
<text x="395" y="105" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan> = 12 Ω</text>
<circle cx="220" cy="40" r="3" class="dot"/>
<circle cx="220" cy="160" r="3" class="dot"/>
<line x1="80" y1="160" x2="80" y2="173" class="sA"/>
<line x1="67" y1="173" x2="93" y2="173" class="sA"/>
<line x1="72" y1="178" x2="88" y2="178" class="sA"/>
<line x1="76.5" y1="183" x2="83.5" y2="183" class="sA"/>
<line x1="115" y1="54" x2="165" y2="54" class="sB thick arrow"/>
<text x="140" y="74" class="num tB" text-anchor="middle">4 A</text>
<line x1="198" y1="74" x2="198" y2="126" class="sC thick arrow"/>
<text x="188" y="105" class="num tC" text-anchor="end">3 A</text>
<line x1="360" y1="74" x2="360" y2="126" class="sD thick arrow"/>
<text x="350" y="105" class="num tD" text-anchor="end">1 A</text>
</svg>
:::

::: sol
**দেওয়া আছে:** $V=12\,\mathrm{V}$, $R_1=4\,\Omega$, $R_2=12\,\Omega$

**নির্ণেয়:** $R$, $I_1$, $I_2$, $I$

**সূত্র:** $\dfrac1R=\dfrac1{R_1}+\dfrac1{R_2}$, $I_1=\dfrac{V}{R_1}$, $I_2=\dfrac{V}{R_2}$, $I=I_1+I_2$

$$\begin{aligned}
\frac1R &= \frac{1}{4\,\Omega}+\frac{1}{12\,\Omega} = \frac{3+1}{12\,\Omega} = \frac{1}{3\,\Omega} \\
\therefore\ R &= 3\,\Omega \\
I_1 &= \frac{12\,\mathrm{V}}{4\,\Omega} = 3\,\mathrm{A} \\
I_2 &= \frac{12\,\mathrm{V}}{12\,\Omega} = 1\,\mathrm{A} \\
I &= 3\,\mathrm{A}+1\,\mathrm{A} = 4\,\mathrm{A}
\end{aligned}$$

**যাচাই:** $\dfrac{V}{R}=\dfrac{12\,\mathrm{V}}{3\,\Omega}=4\,\mathrm{A}$, মিলে গেছে। $R$ ছোট রোধ $4\,\Omega$-এর চেয়েও ছোট।

**উত্তর:** $R=3\,\Omega$, $I_1=3\,\mathrm{A}$, $I_2=1\,\mathrm{A}$, $I=4\,\mathrm{A}$
:::
:::

::: example বাড়তি উদাহরণ ৪: সমান্তরালে তিনটি রোধ
$2\,\Omega$, $3\,\Omega$ ও $6\,\Omega$ রোধ তিনটি সমান্তরালে $6\,\mathrm{V}$ ব্যাটারির সাথে যুক্ত। তুল্য রোধ ও মোট প্রবাহ কত?

::: sol
**দেওয়া আছে:** $R_1=2\,\Omega$, $R_2=3\,\Omega$, $R_3=6\,\Omega$, $V=6\,\mathrm{V}$

**নির্ণেয়:** $R$ ও $I$

**সূত্র:** $\dfrac1R=\dfrac1{R_1}+\dfrac1{R_2}+\dfrac1{R_3}$, $I=\dfrac VR$

$$\begin{aligned}
\frac1R &= \frac{1}{2\,\Omega}+\frac{1}{3\,\Omega}+\frac{1}{6\,\Omega} = \frac{3+2+1}{6\,\Omega} = \frac{1}{1\,\Omega} \\
\therefore\ R &= 1\,\Omega \\
I &= \frac{6\,\mathrm{V}}{1\,\Omega} = 6\,\mathrm{A}
\end{aligned}$$

**যাচাই:** শাখার প্রবাহ $3\,\mathrm{A}$, $2\,\mathrm{A}$ ও $1\,\mathrm{A}$; যোগফল $6\,\mathrm{A}$।

**উত্তর:** $R=1\,\Omega$, $I=6\,\mathrm{A}$
:::
:::

### শ্রেণি বনাম সমান্তরাল

::: compare শ্রেণি সংযোগ বনাম সমান্তরাল সংযোগ
| বৈশিষ্ট্য | শ্রেণি | সমান্তরাল |
|---|---|---|
| সাজানোর ধরন | একটির পর একটি | সবার দুই মাথা একই দুই বিন্দুতে |
| প্রবাহের পথ | একটিই | একাধিক |
| প্রবাহ | সব রোধে সমান $I$ | ভাগ হয়: $I=I_1+I_2$ |
| বিভব পার্থক্য | ভাগ হয়: $V=V_1+V_2$ | সব রোধে সমান $V$ |
| তুল্য রোধ | $R=R_1+R_2+\cdots+R_n$ | $\dfrac1R=\dfrac1{R_1}+\dfrac1{R_2}+\cdots+\dfrac1{R_n}$ |
| তুল্য রোধের মান | সবচেয়ে বড় রোধের চেয়ে বড় | সবচেয়ে ছোট রোধের চেয়ে ছোট |
| একটি শাখা বা অংশ কেটে গেলে | পুরো বর্তনী বন্ধ | বাকি শাখা চলতে থাকে |
| নতুন রোধ যোগ করলে মোট প্রবাহ | কমে | বাড়ে |
| ব্যবহার | ফিউজ, সুইচ, অ্যামিটার | বাসার লাইট, ফ্যান; ভোল্টমিটার |
:::

::: fig চিত্র: একটি বাতি কেটে গেলে কী হয়
<svg viewBox="0 0 520 215" width="500">
<line x1="260" y1="8" x2="260" y2="215" class="dash sG"/>
<text x="130" y="22" class="bn b tB" text-anchor="middle">শ্রেণি</text>
<text x="390" y="22" class="bn b tC" text-anchor="middle">সমান্তরাল</text>
<line x1="35" y1="70" x2="35" y2="113" class=""/>
<line x1="18" y1="113" x2="52" y2="113" class="thick"/>
<line x1="26" y1="123" x2="44" y2="123" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="35" y1="123" x2="35" y2="165" class=""/>
<line x1="35" y1="165" x2="235" y2="165" class=""/>
<line x1="235" y1="70" x2="235" y2="165" class=""/>
<line x1="35" y1="70" x2="67" y2="70" class=""/>
<circle cx="80" cy="70" r="13" class="fillGray sG"/>
<line x1="71" y1="61" x2="89" y2="79" class="sG"/>
<line x1="71" y1="79" x2="89" y2="61" class="sG"/>
<line x1="93" y1="70" x2="122" y2="70" class=""/>
<circle cx="135" cy="70" r="13" class="fillGray sG"/>
<line x1="126" y1="61" x2="144" y2="79" class="sG"/>
<line x1="126" y1="79" x2="144" y2="61" class="sG"/>
<line x1="119" y1="86" x2="151" y2="54" class="sR thick"/>
<line x1="148" y1="70" x2="177" y2="70" class=""/>
<circle cx="190" cy="70" r="13" class="fillGray sG"/>
<line x1="181" y1="61" x2="199" y2="79" class="sG"/>
<line x1="181" y1="79" x2="199" y2="61" class="sG"/>
<line x1="203" y1="70" x2="235" y2="70" class=""/>
<text x="135" y="112" class="bn small tR" text-anchor="middle">মাঝেরটি কাটা</text>
<text x="135" y="198" class="bn tR" text-anchor="middle">একটি নষ্ট, সব নিভে যায়</text>
<line x1="295" y1="70" x2="295" y2="113" class=""/>
<line x1="278" y1="113" x2="312" y2="113" class="thick"/>
<line x1="286" y1="123" x2="304" y2="123" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="295" y1="123" x2="295" y2="165" class=""/>
<line x1="295" y1="70" x2="480" y2="70" class=""/>
<line x1="295" y1="165" x2="480" y2="165" class=""/>
<line x1="350" y1="70" x2="350" y2="105" class=""/>
<line x1="350" y1="131" x2="350" y2="165" class=""/>
<circle cx="350" cy="118" r="13" class="fillY sN"/>
<line x1="341" y1="109" x2="359" y2="127" class=""/>
<line x1="341" y1="127" x2="359" y2="109" class=""/>
<line x1="415" y1="70" x2="415" y2="105" class=""/>
<line x1="415" y1="131" x2="415" y2="165" class=""/>
<circle cx="415" cy="118" r="13" class="fillGray sG"/>
<line x1="406" y1="109" x2="424" y2="127" class="sG"/>
<line x1="406" y1="127" x2="424" y2="109" class="sG"/>
<line x1="399" y1="134" x2="431" y2="102" class="sR thick"/>
<line x1="480" y1="70" x2="480" y2="105" class=""/>
<line x1="480" y1="131" x2="480" y2="165" class=""/>
<circle cx="480" cy="118" r="13" class="fillY sN"/>
<line x1="471" y1="109" x2="489" y2="127" class=""/>
<line x1="471" y1="127" x2="489" y2="109" class=""/>
<text x="390" y="198" class="bn tC" text-anchor="middle">একটি নষ্ট, বাকিরা জ্বলে</text>
<line x1="364.7" y1="107.7" x2="370.5" y2="103.7" class="sB"/>
<line x1="368" y1="118" x2="375" y2="118" class="sB"/>
<line x1="364.7" y1="128.3" x2="370.5" y2="132.3" class="sB"/>
<line x1="335.3" y1="128.3" x2="329.5" y2="132.3" class="sB"/>
<line x1="332" y1="118" x2="325" y2="118" class="sB"/>
<line x1="335.3" y1="107.7" x2="329.5" y2="103.7" class="sB"/>
<line x1="494.7" y1="107.7" x2="500.5" y2="103.7" class="sB"/>
<line x1="498" y1="118" x2="505" y2="118" class="sB"/>
<line x1="494.7" y1="128.3" x2="500.5" y2="132.3" class="sB"/>
<line x1="465.3" y1="128.3" x2="459.5" y2="132.3" class="sB"/>
<line x1="462" y1="118" x2="455" y2="118" class="sB"/>
<line x1="465.3" y1="107.7" x2="459.5" y2="103.7" class="sB"/>
</svg>
:::

::: tip মনে রাখার সংকেত
**"শ্রেণিতে স্রোত সমান, সমান্তরালে ভোল্ট সমান।"** যেটি সমান থাকে সেটি দিয়েই হিসাব শুরু করো, অন্যটি যোগ হবে।
:::
