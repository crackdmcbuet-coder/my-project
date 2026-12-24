## ১১.৪ তুল্য রোধ: শ্রেণি ও সমান্তরাল সংযোগ

রেডিও, টেলিভিশন বা মোবাইল চার্জারের মতো যন্ত্রের বর্তনীতে একসাথে অনেকগুলো রোধ থাকে। প্রতিটির হিসাব আলাদা করে রাখা ঝামেলার। তাই আমরা একটি কৌশল নিই: পুরো দলটির জায়গায় এমন **একটি** রোধ কল্পনা করি, যেটি বসালে ব্যাটারি কোনো তফাতই টের পাবে না।

::: formula তুল্য রোধ (Equivalent Resistance)
কোনো বর্তনীতে লাগানো একাধিক রোধের বদলে যে একটিমাত্র রোধ বসালে বর্তনীর মোট বিদ্যুৎপ্রবাহ ও বিভব পার্থক্যের কোনো পরিবর্তন হয় না, তাকে ঐ রোধগুলোর **তুল্য রোধ** বলে।

$$R = \frac{V}{I}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $R$ | তুল্য রোধ | ও'ম ($\Omega$) |
| $V$ | পুরো সমাবেশের দুই প্রান্তের বিভব পার্থক্য | ভোল্ট ($\mathrm{V}$) |
| $I$ | ব্যাটারি থেকে বের হওয়া মোট প্রবাহ | অ্যাম্পিয়ার ($\mathrm{A}$) |
:::

::: concept রাস্তা আর গেট দিয়ে ভাবো
গাড়ি হলো চার্জ, আর গেট হলো রোধ। একটিই রাস্তায় পরপর দুটি গেট থাকলে প্রতিটি গাড়ি দুবার বাধা পায়, তাই চলাচল কমে যায়। কিন্তু গেট দুটি পাশাপাশি দুই রাস্তায় থাকলে গাড়ি ভাগ হয়ে যায়, একসাথে বেশি গাড়ি পার হয়। প্রথমটি **শ্রেণি সংযোগ**, দ্বিতীয়টি **সমান্তরাল সংযোগ**।
:::

::: fig চিত্র: পরপর গেট বনাম পাশাপাশি গেট
<svg viewBox="0 0 520 250" width="500">
<text x="125" y="22" class="bn b tB" text-anchor="middle">শ্রেণি: এক রাস্তা, পরপর গেট</text>
<text x="395" y="22" class="bn b tC" text-anchor="middle">সমান্তরাল: পাশাপাশি গেট</text>
<line x1="258" y1="8" x2="258" y2="240" class="dash sG"/>
<rect x="10" y="97" width="232" height="36" rx="4" class="fillGray nostroke"/>
<rect x="18" y="108" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="98" y="108" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="180" y="108" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="69" y="95" width="12" height="40" rx="3" class="fillRed sR"/>
<rect x="152" y="95" width="12" height="40" rx="3" class="fillRed sR"/>
<line x1="210" y1="115" x2="238" y2="115" class="sB thick arrow"/>
<text x="75" y="86" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="158" y="86" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="125" y="170" class="bn" text-anchor="middle">সব গাড়ি দুটি গেটই পেরোয়</text>
<text x="125" y="194" class="bn b tR" text-anchor="middle">বাধা বাড়ে</text>
<rect x="275" y="97" width="50" height="36" rx="4" class="fillGray nostroke"/>
<rect x="465" y="97" width="45" height="36" rx="4" class="fillGray nostroke"/>
<path d="M320 97 L345 57 H445 L470 97 V133 L445 173 H345 L320 133 Z" class="fillGray nostroke"/>
<rect x="352" y="95" width="86" height="40" rx="8" class="fillC sC thin"/>
<rect x="282" y="108" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="355" y="69" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="355" y="147" width="26" height="14" rx="4" class="fillBlue sA"/>
<rect x="394" y="56" width="12" height="40" rx="3" class="fillRed sR"/>
<rect x="394" y="134" width="12" height="40" rx="3" class="fillRed sR"/>
<line x1="410" y1="76" x2="438" y2="76" class="sB thick arrow"/>
<line x1="410" y1="154" x2="438" y2="154" class="sB thick arrow"/>
<line x1="478" y1="115" x2="506" y2="115" class="sB thick arrow"/>
<text x="400" y="48" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="400" y="192" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="395" y="218" class="bn" text-anchor="middle">গাড়ি দুই পথে ভাগ হয়</text>
<text x="395" y="241" class="bn b tC" text-anchor="middle">বাধা কমে</text>
</svg>
:::

::: tree রোধের সংযোগ
- **রোধের সংযোগ**
  - **শ্রেণি (Series)** — একটির পর একটি, প্রবাহের পথ একটাই
  - **সমান্তরাল (Parallel)** — সবগুলোর দুই মাথা একই দুই বিন্দুতে, পথ একাধিক
  - **মিশ্র** — একই বর্তনীতে শ্রেণি ও সমান্তরাল দুটোই
:::

### শ্রেণি সংযোগ (পাঠ্যবই ১১.২.৪)

::: formula শ্রেণি সংযোগ (Series Connection)
রোধগুলো একটির শেষ মাথার সাথে পরেরটির প্রথম মাথা এভাবে পরপর লাগানো থাকলে এবং সবগুলোর ভেতর দিয়ে **একই প্রবাহ** গেলে তাকে শ্রেণি সংযোগ বা শ্রেণি বর্তনী বলে।
:::

::: fig চিত্র ১১.১১: শ্রেণিতে দুটি রোধ; তারের রং বিভব বোঝায় (লাল $V$, বেগুনি $V_B$, নীল $0$)
<svg viewBox="0 0 430 262" width="410" class="anim">
<g class="s1">
<line x1="100" y1="60" x2="100" y2="130" class="sR"/>
<line x1="83" y1="130" x2="117" y2="130" class="thick"/>
<line x1="91" y1="140" x2="109" y2="140" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="100" y1="140" x2="100" y2="210" class="sA"/>
<text x="74" y="140" class="lbl" text-anchor="middle">V</text>
</g>
<g class="s2">
<line x1="100" y1="60" x2="189" y2="60" class="sR"/>
<path d="M189 60 L192.5 52 L199.5 68 L206.5 52 L213.5 68 L220.5 52 L227.5 68 L231 60" class="sN thick"/>
<line x1="231" y1="60" x2="320" y2="60" class="sD"/>
<text x="210" y="44" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s3">
<line x1="320" y1="60" x2="320" y2="114" class="sD"/>
<path d="M320 114 L328 117.5 L312 124.5 L328 131.5 L312 138.5 L328 145.5 L312 152.5 L320 156" class="sN thick"/>
<line x1="320" y1="156" x2="320" y2="210" class="sA"/>
<text x="336" y="140" class="num" text-anchor="start">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s4">
<line x1="100" y1="210" x2="320" y2="210" class="sA"/>
<line x1="210" y1="210" x2="210" y2="223" class="sA"/>
<line x1="197" y1="223" x2="223" y2="223" class="sA"/>
<line x1="202" y1="228" x2="218" y2="228" class="sA"/>
<line x1="206.5" y1="233" x2="213.5" y2="233" class="sA"/>
</g>
<g class="s5">
<text x="96" y="48" class="lbl" text-anchor="middle">A</text>
<rect x="40" y="49" width="36" height="22" rx="7" class="fillR sR"/>
<text x="58" y="65" class="num tR" text-anchor="middle">V</text>
<circle cx="100" cy="60" r="3" class="dot"/>
</g>
<g class="s6">
<text x="320" y="48" class="lbl" text-anchor="middle">B</text>
<rect x="338" y="49" width="40" height="22" rx="7" class="fillD sD"/>
<text x="358" y="65" class="num tD" text-anchor="middle">V<tspan dy="4" style="font-size:.72em">B</tspan><tspan dy="-4">&#8203;</tspan></text>
<circle cx="320" cy="60" r="3" class="dot"/>
</g>
<g class="s7">
<text x="322" y="232" class="lbl" text-anchor="middle">C</text>
<rect x="340" y="199" width="36" height="22" rx="7" class="fillA sA"/>
<text x="358" y="215" class="num tA" text-anchor="middle">0</text>
<circle cx="320" cy="210" r="3" class="dot"/>
</g>
<g class="s8">
<path d="M226.1 108.5 A30 30 0 0 1 226.1 161.5" class="sB thick arrow"/>
<text x="212" y="141" class="lbl tB" text-anchor="middle">I</text>
<circle cx="114.8" cy="60" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L205.2 0 L205.2 150 L-14.8 150 L-14.8 0 L0 0"/></circle>
<circle cx="238.1" cy="60" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L81.9 0 L81.9 150 L-138.1 150 L-138.1 0 L0 0"/></circle>
<circle cx="320" cy="101.5" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L0 108.5 L-220 108.5 L-220 -41.5 L0 -41.5 L0 0"/></circle>
<circle cx="305.2" cy="210" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L-205.2 0 L-205.2 -150 L14.8 -150 L14.8 0 L0 0"/></circle>
<circle cx="181.9" cy="210" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L-81.9 0 L-81.9 -150 L138.1 -150 L138.1 0 L0 0"/></circle>
<circle cx="100" cy="168.5" r="4" class="fillGold sB thin"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 L0 -108.5 L220 -108.5 L220 41.5 L0 41.5 L0 0"/></circle>
</g>
</svg>
:::

| বিন্দু বা অংশ | কী জানি | কেন |
|:---|---|:---|
| $C$ | বিভব $0$ | ভূমিসংলগ্ন |
| $A$ | বিভব $V$ | ব্যাটারির উচ্চ বিভবের প্রান্তের সাথে তার দিয়ে যুক্ত |
| $B$ | বিভব অজানা, ধরি $V_B$ | দুই রোধের মাঝখানে, মান $0$-এর চেয়ে বেশি, $V$-এর চেয়ে কম |
| $R_1$ ও $R_2$ | দুটিতেই প্রবাহ $I$ | পথ একটাই, চার্জ মাঝপথে জমেও না, হারায়ও না |

#### তুল্য রোধের প্রতিপাদন

আন্দাজে বলা যায় মোট রোধ $R_1+R_2$ হবে। এবার সেটি প্রমাণ করি।

::: steps প্রমাণের পরিকল্পনা
1. **অজানাটির নাম দাও:** $B$ বিন্দুর বিভব ধরো $V_B$।
2. **দুবার ও'মের সূত্র:** $R_1$ ও $R_2$ প্রতিটির জন্য $I$ লেখো।
3. **দুই $I$ সমান বসাও:** একই প্রবাহ, তাই দুটি রাশি সমান; এখান থেকে $V_B$ বের করো।
4. **$I$ বের করো:** $V_B$ বসিয়ে $I = V/R$-এর সাথে মিলিয়ে দেখো $R$ কত।
:::

$R_1$-এর দুই প্রান্তের বিভব পার্থক্য $V-V_B$, আর $R_2$-এর দুই প্রান্তের বিভব পার্থক্য $V_B-0$। ও'মের সূত্র থেকে

$$I = \frac{V-V_B}{R_1} \qquad\text{এবং}\qquad I = \frac{V_B-0}{R_2} = \frac{V_B}{R_2}$$

দুটি একই প্রবাহ, কাজেই

$$\begin{aligned}
\frac{V-V_B}{R_1} &= \frac{V_B}{R_2} \\
(V-V_B)R_2 &= V_B R_1 && \text{(আড়গুণন)} \\
VR_2 - V_BR_2 &= V_BR_1 \\
V_B(R_1+R_2) &= VR_2 \\
V_B &= \frac{R_2}{R_1+R_2}\,V
\end{aligned}$$

এই $V_B$ দ্বিতীয় সমীকরণে বসাই:

$$\begin{aligned}
I &= \frac{V_B}{R_2} = \frac{1}{R_2}\times\frac{R_2}{R_1+R_2}\,V \\
&= \frac{V}{R_1+R_2}
\end{aligned}$$

তুল্য রোধ $R$ হলে $I=\dfrac{V}{R}$। দুটি মিলিয়ে দেখলে

$$R = R_1+R_2$$

::: formula শ্রেণি সংযোগের সূত্র
$$R = R_1+R_2+R_3+\cdots+R_n$$

দুটি রোধের বেলায় প্রবাহ ও মাঝের বিন্দুর বিভব:
$$I=\frac{V}{R_1+R_2} \qquad V_B=\frac{R_2}{R_1+R_2}\,V$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $R_1, R_2, \ldots, R_n$ | আলাদা আলাদা রোধ | $\Omega$ |
| $R$ | তুল্য রোধ | $\Omega$ |
| $V$ | ব্যাটারির বিভব পার্থক্য | $\mathrm{V}$ |
| $V_B$ | $R_1$ ও $R_2$-এর সংযোগবিন্দুর বিভব ($C$-এর বিভব $0$ ধরে) | $\mathrm{V}$ |
| $I$ | বর্তনীর প্রবাহ | $\mathrm{A}$ |
:::

রোধ দুইয়ের বেশি হলেও একই যুক্তি চলে। প্রতিটি রোধে বিভব যতটুকু কমে তার যোগফলই ব্যাটারির $V$:

$$\begin{aligned}
V &= IR_1+IR_2+\cdots+IR_n \\
&= I(R_1+R_2+\cdots+R_n) \\
\therefore\ R=\frac{V}{I} &= R_1+R_2+\cdots+R_n
\end{aligned}$$

::: fig চিত্র ১১.১২: পর্যায়ক্রমে লাগানো $n$টি রোধ ⇒ একটি তুল্য রোধ $R$
<svg viewBox="0 0 530 190" width="520">
<line x1="40" y1="60" x2="40" y2="100" class="sR"/>
<line x1="23" y1="100" x2="57" y2="100" class="thick"/>
<line x1="31" y1="110" x2="49" y2="110" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="40" y1="110" x2="40" y2="150" class="sA"/>
<line x1="40" y1="60" x2="56" y2="60" class="sR"/>
<path d="M55 60 L58.5 52 L65.5 68 L72.5 52 L79.5 68 L86.5 52 L93.5 68 L97 60" class="sN thick"/>
<line x1="97" y1="60" x2="107" y2="60" class=""/>
<path d="M107 60 L110.5 52 L117.5 68 L124.5 52 L131.5 68 L138.5 52 L145.5 68 L149 60" class="sN thick"/>
<line x1="149" y1="60" x2="159" y2="60" class=""/>
<path d="M159 60 L162.5 52 L169.5 68 L176.5 52 L183.5 68 L190.5 52 L197.5 68 L201 60" class="sN thick"/>
<line x1="201" y1="60" x2="215" y2="60" class=""/>
<line x1="215" y1="60" x2="265" y2="60" class="dash"/>
<line x1="265" y1="60" x2="269" y2="60" class=""/>
<path d="M269 60 L272.5 52 L279.5 68 L286.5 52 L293.5 68 L300.5 52 L307.5 68 L311 60" class="sN thick"/>
<line x1="311" y1="60" x2="330" y2="60" class="sA"/>
<line x1="330" y1="60" x2="330" y2="150" class="sA"/>
<line x1="40" y1="150" x2="330" y2="150" class="sA"/>
<line x1="40" y1="150" x2="40" y2="163" class="sA"/>
<line x1="27" y1="163" x2="53" y2="163" class="sA"/>
<line x1="32" y1="168" x2="48" y2="168" class="sA"/>
<line x1="36.5" y1="173" x2="43.5" y2="173" class="sA"/>
<text x="76" y="44" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="128" y="44" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="180" y="44" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">3</tspan><tspan dy="-4">&#8203;</tspan></text>
<text x="290" y="44" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">n</tspan><tspan dy="-4">&#8203;</tspan></text>
<polygon points="345,99 375,99 375,91 391,105 375,119 375,111 345,111" class="fillC sC"/>
<line x1="420" y1="60" x2="420" y2="100" class="sR"/>
<line x1="403" y1="100" x2="437" y2="100" class="thick"/>
<line x1="411" y1="110" x2="429" y2="110" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="420" y1="110" x2="420" y2="150" class="sA"/>
<line x1="420" y1="60" x2="447" y2="60" class="sR"/>
<path d="M447 60 L450.5 52 L457.5 68 L464.5 52 L471.5 68 L478.5 52 L485.5 68 L489 60" class="sN thick"/>
<line x1="489" y1="60" x2="515" y2="60" class="sA"/>
<line x1="515" y1="60" x2="515" y2="150" class="sA"/>
<line x1="420" y1="150" x2="515" y2="150" class="sA"/>
<line x1="420" y1="150" x2="420" y2="163" class="sA"/>
<line x1="407" y1="163" x2="433" y2="163" class="sA"/>
<line x1="412" y1="168" x2="428" y2="168" class="sA"/>
<line x1="416.5" y1="173" x2="423.5" y2="173" class="sA"/>
<text x="468" y="44" class="lbl tC b" text-anchor="middle">R</text>
</svg>
:::

::: tip শ্রেণিতে মনে রাখো
- তুল্য রোধ সবচেয়ে **বড়** রোধটির চেয়েও বড়।
- একই মানের $n$টি রোধ $r$ শ্রেণিতে থাকলে $R=nr$।
- প্রবাহ সমান বলে $V_1:V_2=R_1:R_2$; যার রোধ বেশি, তার দুই প্রান্তে বিভব পার্থক্যও বেশি।
:::

::: example বাড়তি উদাহরণ ১: মাঝের বিন্দুর বিভব
চিত্র ১১.১১-এর বর্তনীতে $V=9\,\mathrm{V}$, $R_1=3\,\Omega$, $R_2=6\,\Omega$। তুল্য রোধ, প্রবাহ ও $B$ বিন্দুর বিভব কত?

::: sol
**দেওয়া আছে:** $V=9\,\mathrm{V}$, $R_1=3\,\Omega$, $R_2=6\,\Omega$; $C$ ভূমিসংলগ্ন

**নির্ণেয়:** $R$, $I$, $V_B$

**সূত্র:** $R=R_1+R_2$, $I=\dfrac{V}{R}$, $V_B=\dfrac{R_2}{R_1+R_2}V$

$$\begin{aligned}
R &= 3\,\Omega+6\,\Omega = 9\,\Omega \\
I &= \frac{9\,\mathrm{V}}{9\,\Omega} = 1\,\mathrm{A} \\
V_B &= \frac{6}{3+6}\times 9\,\mathrm{V} = 6\,\mathrm{V}
\end{aligned}$$

**যাচাই:** $R_1$-এ বিভব কমে $1\,\mathrm{A}\times3\,\Omega=3\,\mathrm{V}$, তাই $V_B=9-3=6\,\mathrm{V}$, মিলে গেছে।

**উত্তর:** $R=9\,\Omega$, $I=1\,\mathrm{A}$, $V_B=6\,\mathrm{V}$
:::
:::

::: fig চিত্র: উদাহরণ ১-এ বিভবের সিঁড়ি; তারে বিভব বদলায় না, শুধু রোধের ভেতরে কমে
<svg viewBox="0 0 460 260" width="430" class="anim">
<line x1="70" y1="156" x2="425" y2="156" class="grid"/>
<line x1="70" y1="102" x2="425" y2="102" class="grid"/>
<line x1="70" y1="48" x2="425" y2="48" class="grid"/>
<rect x="130" y="34" width="70" height="176" class="fillN nostroke" style="opacity:.55"/>
<rect x="260" y="34" width="100" height="176" class="fillN nostroke" style="opacity:.55"/>
<line x1="70" y1="210" x2="440" y2="210" class="axis arrow"/>
<line x1="70" y1="210" x2="70" y2="20" class="axis arrow"/>
<text x="60" y="215" class="num" text-anchor="end">0</text>
<text x="60" y="161" class="num" text-anchor="end">3</text>
<text x="60" y="107" class="num" text-anchor="end">6</text>
<text x="60" y="53" class="num" text-anchor="end">9</text>
<text x="20" y="14" class="bn small" text-anchor="start">বিভব (V)</text>
<text x="255" y="250" class="bn small" text-anchor="middle">ব্যাটারির + প্রান্ত থেকে বর্তনী বরাবর এগোনো</text>
<text x="165" y="230" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">1</tspan><tspan dy="-4">&#8203;</tspan> = 3 Ω</text>
<text x="310" y="230" class="num" text-anchor="middle">R<tspan dy="4" style="font-size:.72em">2</tspan><tspan dy="-4">&#8203;</tspan> = 6 Ω</text>
<line x1="70" y1="48" x2="130" y2="48" pathLength="1" class="draw s1 thick sR"/>
<line x1="130" y1="48" x2="200" y2="102" pathLength="1" class="draw s2 thick sB"/>
<line x1="200" y1="102" x2="260" y2="102" pathLength="1" class="draw s3 thick sD"/>
<line x1="260" y1="102" x2="360" y2="210" pathLength="1" class="draw s4 thick sB"/>
<line x1="360" y1="210" x2="420" y2="210" pathLength="1" class="draw s5 thick sA"/>
<g class="s1">
<text x="98" y="40" class="lbl" text-anchor="middle">A</text>
</g>
<g class="s2">
<text x="180" y="60" class="num tB" text-anchor="start">3 V</text>
</g>
<g class="s3">
<text x="230" y="94" class="lbl" text-anchor="middle">B</text>
</g>
<g class="s4">
<text x="322" y="148" class="num tB" text-anchor="start">6 V</text>
</g>
<g class="s5">
<text x="392" y="202" class="lbl" text-anchor="middle">C</text>
</g>
</svg>
:::

::: example বাড়তি উদাহরণ ২: শ্রেণিতে তিনটি রোধ
$2\,\Omega$, $4\,\Omega$ ও $6\,\Omega$ রোধ তিনটি $12\,\mathrm{V}$ ব্যাটারির সাথে শ্রেণিতে যুক্ত। তুল্য রোধ, প্রবাহ এবং প্রতিটি রোধের বিভব পার্থক্য বের করো।

::: fig চিত্র: শ্রেণিতে তিনটি রোধ
<svg viewBox="0 0 440 215" width="400">
<line x1="80" y1="60" x2="80" y2="110" class="sR"/>
<line x1="63" y1="110" x2="97" y2="110" class="thick"/>
<line x1="71" y1="120" x2="89" y2="120" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="80" y1="120" x2="80" y2="170" class="sA"/>
<text x="54" y="120" class="num" text-anchor="end">12 V</text>
<line x1="80" y1="60" x2="104" y2="60" class="sR"/>
<path d="M104 60 L107.5 52 L114.5 68 L121.5 52 L128.5 68 L135.5 52 L142.5 68 L146 60" class="sN thick"/>
<line x1="146" y1="60" x2="194" y2="60" class=""/>
<path d="M194 60 L197.5 52 L204.5 68 L211.5 52 L218.5 68 L225.5 52 L232.5 68 L236 60" class="sN thick"/>
<line x1="236" y1="60" x2="284" y2="60" class=""/>
<path d="M284 60 L287.5 52 L294.5 68 L301.5 52 L308.5 68 L315.5 52 L322.5 68 L326 60" class="sN thick"/>
<line x1="326" y1="60" x2="350" y2="60" class="sA"/>
<line x1="350" y1="60" x2="350" y2="170" class="sA"/>
<line x1="80" y1="170" x2="350" y2="170" class="sA"/>
<line x1="215" y1="170" x2="215" y2="183" class="sA"/>
<line x1="202" y1="183" x2="228" y2="183" class="sA"/>
<line x1="207" y1="188" x2="223" y2="188" class="sA"/>
<line x1="211.5" y1="193" x2="218.5" y2="193" class="sA"/>
<text x="125" y="44" class="num" text-anchor="middle">2 Ω</text>
<text x="215" y="44" class="num" text-anchor="middle">4 Ω</text>
<text x="305" y="44" class="num" text-anchor="middle">6 Ω</text>
<text x="125" y="88" class="num tB" text-anchor="middle">2 V</text>
<text x="215" y="88" class="num tB" text-anchor="middle">4 V</text>
<text x="305" y="88" class="num tB" text-anchor="middle">6 V</text>
<line x1="180" y1="140" x2="250" y2="140" class="sB thick arrow"/>
<text x="215" y="127" class="num tB" text-anchor="middle">I = 1 A</text>
</svg>
:::

::: sol
**দেওয়া আছে:** $R_1=2\,\Omega$, $R_2=4\,\Omega$, $R_3=6\,\Omega$, $V=12\,\mathrm{V}$

**নির্ণেয়:** $R$, $I$, $V_1$, $V_2$, $V_3$

**সূত্র:** $R=R_1+R_2+R_3$, $I=\dfrac{V}{R}$, প্রতিটি রোধে $V=IR$

$$\begin{aligned}
R &= 2\,\Omega+4\,\Omega+6\,\Omega = 12\,\Omega \\
I &= \frac{12\,\mathrm{V}}{12\,\Omega} = 1\,\mathrm{A} \\
V_1 &= 1\,\mathrm{A}\times 2\,\Omega = 2\,\mathrm{V} \\
V_2 &= 1\,\mathrm{A}\times 4\,\Omega = 4\,\mathrm{V} \\
V_3 &= 1\,\mathrm{A}\times 6\,\Omega = 6\,\mathrm{V}
\end{aligned}$$

**যাচাই:** $2+4+6=12\,\mathrm{V}$, ব্যাটারির সমান।

**উত্তর:** $R=12\,\Omega$, $I=1\,\mathrm{A}$; বিভব পার্থক্য যথাক্রমে $2\,\mathrm{V}$, $4\,\mathrm{V}$, $6\,\mathrm{V}$
:::
:::
