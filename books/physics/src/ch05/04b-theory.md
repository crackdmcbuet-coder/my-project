### (i) তার টানলে: ইয়াংস মডুলাস (Young's Modulus)

হুকের সূত্রের ধ্রুবকটি বাস্তবে কেমন, তা দুটি ঘটনায় দেখা যাক: তার টানা আর গ্যাস চাপা।

::: tree স্থিতিস্থাপক গুণাঙ্ক: এই অধ্যায়ের দুটি রূপ
- **স্থিতিস্থাপক গুণাঙ্ক** — পীড়ন ÷ বিকৃতি
  - **ইয়াংস মডুলাস $Y$** — দৈর্ঘ্য বদলালে
    - **উদাহরণ** — ঝোলানো তার
  - **বাল্ক মডুলাস $B$** — আয়তন বদলালে
    - **উদাহরণ** — সিলিন্ডারে আবদ্ধ গ্যাস
:::

::: fig চিত্র ৫.১১ (নতুন করে আঁকা): ভার ঝোলালে তার লম্বা হয়, ভেতরে টেনশন $T$ তৈরি হয় (বৃদ্ধি অনেক বড় করে দেখানো)
<svg viewBox="0 0 540 330" width="520" class="anim">
<g class="s1">
<line x1="110" y1="30" x2="205" y2="30" class="thick"/>
<line x1="113" y1="30" x2="120" y2="22" class="thin"/>
<line x1="123" y1="30" x2="130" y2="22" class="thin"/>
<line x1="133" y1="30" x2="140" y2="22" class="thin"/>
<line x1="143" y1="30" x2="150" y2="22" class="thin"/>
<line x1="153" y1="30" x2="160" y2="22" class="thin"/>
<line x1="163" y1="30" x2="170" y2="22" class="thin"/>
<line x1="173" y1="30" x2="180" y2="22" class="thin"/>
<line x1="183" y1="30" x2="190" y2="22" class="thin"/>
<line x1="193" y1="30" x2="200" y2="22" class="thin"/>
<rect x="150" y="30" width="14" height="170" rx="0" class="fillN sN"/>
<text x="157" y="226" class="bn b" text-anchor="middle">ভারহীন</text>
</g>
<g class="s2">
<line x1="84" y1="200" x2="146" y2="200" class="thin"/>
<line x1="100" y1="30" x2="100" y2="200" class="arrow2 sA"/>
<line x1="84" y1="30" x2="108" y2="30" class="thin"/>
<text x="88" y="120" class="lbl" text-anchor="end">L<tspan dy="4" font-size="10">0</tspan><tspan dy="-4"></tspan></text>
</g>
<g class="s3">
<line x1="164" y1="130" x2="186" y2="130" class="lead"/>
<text x="191" y="135" class="bn small" text-anchor="start">প্রস্থচ্ছেদ A</text>
</g>
<g class="s4">
<line x1="300" y1="30" x2="390" y2="30" class="thick"/>
<line x1="303" y1="30" x2="310" y2="22" class="thin"/>
<line x1="313" y1="30" x2="320" y2="22" class="thin"/>
<line x1="323" y1="30" x2="330" y2="22" class="thin"/>
<line x1="333" y1="30" x2="340" y2="22" class="thin"/>
<line x1="343" y1="30" x2="350" y2="22" class="thin"/>
<line x1="353" y1="30" x2="360" y2="22" class="thin"/>
<line x1="363" y1="30" x2="370" y2="22" class="thin"/>
<line x1="373" y1="30" x2="380" y2="22" class="thin"/>
<line x1="383" y1="30" x2="390" y2="22" class="thin"/>
<rect x="338" y="30" width="14" height="200" rx="0" class="fillN sN"/>
<path d="M329 230 H361 L371 264 H319 Z" class="fillBlue"/>
<text style="fill:#fff" x="345" y="253" class="bn small" text-anchor="middle">ভর</text>
</g>
<g class="s5">
<line x1="345" y1="266" x2="345" y2="304" class="arrow thick sR"/>
<text x="357" y="298" class="bn" text-anchor="start">W (ওজন)</text>
</g>
<g class="s6">
<line x1="316" y1="150" x2="316" y2="96" class="arrow thick sC"/>
<text x="306" y="92" class="lbl b tC" text-anchor="end">T</text>
</g>
<g class="s7">
<line x1="170" y1="200" x2="395" y2="200" class="dash thin"/>
<rect x="338" y="200" width="14" height="30" rx="0" class="fillRed"/>
<line x1="352" y1="230" x2="478" y2="230" class="thin"/>
<line x1="384" y1="201" x2="384" y2="229" class="arrow2 thin sB"/>
<text x="392" y="220" class="lbl tB" text-anchor="start">L − L<tspan dy="4" font-size="10">0</tspan><tspan dy="-4"></tspan></text>
</g>
<g class="s8">
<line x1="464" y1="30" x2="464" y2="230" class="arrow2 sA"/>
<line x1="452" y1="30" x2="476" y2="30" class="thin"/>
<text x="474" y="130" class="lbl" text-anchor="start">L</text>
</g>
</svg>
:::

| চিহ্ন | কী বোঝায় |
|:---|:---|
| $L_0$ | ভার ঝোলানোর আগে তারের দৈর্ঘ্য |
| $L$ | ভার ঝোলানোর পরে তারের দৈর্ঘ্য |
| $L-L_0$ | দৈর্ঘ্য বৃদ্ধি (লাল অংশ) |
| $A$ | তারের প্রস্থচ্ছেদের ক্ষেত্রফল |
| $W$ | ঝোলানো ভরের ওজন, নিচের দিকে |
| $T$ | তারের ভেতরের পাল্টা বল বা **টেনশন (tension)**, উপরের দিকে |

ঝোলানো ভরটি স্থির থাকলে উপরের টান আর নিচের ওজন সমান, অর্থাৎ $T = W$ (তারের নিজের ওজন নগণ্য ধরে)।

::: steps সূত্রটি কীভাবে আসে
1. **পীড়ন লেখো:** প্রত্যয়নী বল এখানে $T$, তাই পীড়ন $=\dfrac{T}{A}$।
2. **বিকৃতি লেখো:** দৈর্ঘ্য $L_0$ থেকে $L$ হয়েছে, তাই বিকৃতি $=\dfrac{L-L_0}{L_0}$।
3. **হুকের সূত্র বসাও:** $\dfrac{T}{A}\propto\dfrac{L-L_0}{L_0}$
4. **ধ্রুবক আনো:** সমানুপাতের ধ্রুবককে $Y$ লিখলে $\dfrac{T}{A}=Y\left(\dfrac{L-L_0}{L_0}\right)$।
:::

::: formula ইয়াংস মডুলাস
স্থিতিস্থাপক সীমার ভেতরে দৈর্ঘ্য বরাবর পীড়ন ও বিকৃতির অনুপাত একটি ধ্রুবক; এর নাম **ইয়াংস মডুলাস**।
$$\frac{T}{A} = Y\left(\frac{L-L_0}{L_0}\right) \qquad\Rightarrow\qquad Y = \frac{T\,L_0}{A\,(L-L_0)}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $Y$ | ইয়াংস মডুলাস | $\mathrm{N\,m^{-2}}$ |
| $T$ | টেনশন | $\mathrm{N}$ |
| $A$ | প্রস্থচ্ছেদের ক্ষেত্রফল | $\mathrm{m^2}$ |
| $L_0,\ L$ | আদি ও পরিবর্তিত দৈর্ঘ্য | $\mathrm{m}$ |

বিকৃতির একক নেই, তাই $Y$-এর একক পীড়নের এককের সমান।
:::

#### টেবিল ৫.০২: কার ইয়াংস মডুলাস কত

| পদার্থ | $Y$ (G-Pa) | পদার্থ | $Y$ (G-Pa) |
|---|---|---|---|
| রাবার | $0.01$–$0.1$ | অ্যালুমিনিয়াম | $69$ |
| হাড় | $9$ | তামা | $117$ |
| কাঠ | $10$ | লোহা | $200$ |
| কাচ | $50$–$90$ | হীরা | $1220$ |

এখানে G মানে গিগা: $1\,\mathrm{G\text{-}Pa} = 10^9\,\mathrm{Pa} = 10^9\,\mathrm{N\,m^{-2}}$। যেমন লোহার $Y = 200\times10^9 = 2\times10^{11}\,\mathrm{N\,m^{-2}}$।

::: fig চিত্র: টেবিল ৫.০২-এর ইয়াংস মডুলাস, G-Pa এককে (প্রতি ঘরে মান $10$ গুণ বাড়ে)
<svg viewBox="0 0 540 326" width="520" class="anim">
<line x1="130" y1="24" x2="130" y2="284" class="grid"/>
<text x="130" y="302" class="num" text-anchor="middle">0.01</text>
<line x1="198" y1="24" x2="198" y2="284" class="grid"/>
<text x="198" y="302" class="num" text-anchor="middle">0.1</text>
<line x1="266" y1="24" x2="266" y2="284" class="grid"/>
<text x="266" y="302" class="num" text-anchor="middle">1</text>
<line x1="334" y1="24" x2="334" y2="284" class="grid"/>
<text x="334" y="302" class="num" text-anchor="middle">10</text>
<line x1="402" y1="24" x2="402" y2="284" class="grid"/>
<text x="402" y="302" class="num" text-anchor="middle">100</text>
<line x1="470" y1="24" x2="470" y2="284" class="grid"/>
<text x="470" y="302" class="num" text-anchor="middle">1000</text>
<g class="s1">
<text x="122" y="46" class="bn" text-anchor="end">রাবার</text>
<rect x="130" y="30" width="68" height="22" rx="3" class="fillRed"/>
<text x="206.0" y="46" class="num b" text-anchor="start">0.01–0.1</text>
</g>
<g class="s2">
<text x="122" y="78" class="bn" text-anchor="end">হাড়</text>
<rect x="130" y="62" width="200.9" height="22" rx="3" class="fillGold"/>
<text x="338.9" y="78" class="num b" text-anchor="start">9</text>
</g>
<g class="s3">
<text x="122" y="110" class="bn" text-anchor="end">কাঠ</text>
<rect x="130" y="94" width="204.0" height="22" rx="3" class="fillN"/>
<text x="342.0" y="110" class="num b" text-anchor="start">10</text>
</g>
<g class="s4">
<text x="122" y="142" class="bn" text-anchor="end">কাচ</text>
<rect x="130" y="126" width="251.5" height="22" rx="3" class="fillA"/>
<rect x="381.5" y="126" width="17.4" height="22" class="fillA dash"/>
<text x="406.9" y="142" class="num b" text-anchor="start">50–90</text>
</g>
<g class="s5">
<text x="122" y="174" class="bn" text-anchor="end">অ্যালুমিনিয়াম</text>
<rect x="130" y="158" width="261.0" height="22" rx="3" class="fillGray"/>
<text x="399.0" y="174" class="num b" text-anchor="start">69</text>
</g>
<g class="s6">
<text x="122" y="206" class="bn" text-anchor="end">তামা</text>
<rect x="130" y="190" width="276.6" height="22" rx="3" class="fillB"/>
<text x="414.6" y="206" class="num b" text-anchor="start">117</text>
</g>
<g class="s7">
<text x="122" y="238" class="bn" text-anchor="end">লোহা</text>
<rect x="130" y="222" width="292.5" height="22" rx="3" class="fillBlue"/>
<text x="430.5" y="238" class="num b" text-anchor="start">200</text>
</g>
<g class="s8">
<text x="122" y="270" class="bn" text-anchor="end">হীরা</text>
<rect x="130" y="254" width="345.9" height="22" rx="3" class="fillGreen"/>
<text x="483.9" y="270" class="num b" text-anchor="start">1220</text>
</g>
<text x="300" y="321" class="bn small b" text-anchor="middle">ইয়াংস মডুলাস (G-Pa)</text>
</svg>
:::

::: tip ছোট থেকে বড় মনে রাখার ছড়া
"**রা**তে **হা**টে **কা**ঠ-**কা**চ, **অ**ল্প **তা**মা, **লো**হা, **হী**রা"

রাবার → হাড় → কাঠ → কাচ → অ্যালুমিনিয়াম → তামা → লোহা → হীরা। কাচের মান $50$ থেকে $90$ পর্যন্ত হয় বলে অ্যালুমিনিয়ামের $69$ আসলে তার মাঝখানে পড়ে।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৪৯)
ইয়াংস মডুলাসের মান বেশি হলে পদার্থের দৈর্ঘ্যের পরিবর্তন কেমন হয়?

::: sol
**সূত্র:** $\dfrac{T}{A} = Y\left(\dfrac{L-L_0}{L_0}\right)$

দুই পাশকে $Y$ দিয়ে ভাগ করলে দৈর্ঘ্যের আপেক্ষিক পরিবর্তন পাওয়া যায়:
$$\frac{L-L_0}{L_0} = \frac{1}{Y}\left(\frac{T}{A}\right)$$
$\dfrac{T}{A}$ অর্থাৎ পীড়ন সমান রাখলে ডান পাশে বদলায় শুধু $\dfrac1Y$। $Y$ বড় হলে $\dfrac1Y$ ছোট হয়।

**উত্তর:** একই পীড়নে $Y$ যত বেশি, দৈর্ঘ্যের পরিবর্তন তত কম।
:::
:::

::: fig চিত্র: একই $L_0$, একই $A$, একই ভার; $Y$ যত বড়, লাল অংশ (বৃদ্ধি) তত ছোট (বৃদ্ধি বহুগুণ বড় করে আঁকা)
<svg viewBox="0 0 520 300" width="520" class="anim">
<line x1="60" y1="28" x2="470" y2="28" class="thick"/>
<line x1="63" y1="28" x2="70" y2="20" class="thin"/>
<line x1="73" y1="28" x2="80" y2="20" class="thin"/>
<line x1="83" y1="28" x2="90" y2="20" class="thin"/>
<line x1="93" y1="28" x2="100" y2="20" class="thin"/>
<line x1="103" y1="28" x2="110" y2="20" class="thin"/>
<line x1="113" y1="28" x2="120" y2="20" class="thin"/>
<line x1="123" y1="28" x2="130" y2="20" class="thin"/>
<line x1="133" y1="28" x2="140" y2="20" class="thin"/>
<line x1="143" y1="28" x2="150" y2="20" class="thin"/>
<line x1="153" y1="28" x2="160" y2="20" class="thin"/>
<line x1="163" y1="28" x2="170" y2="20" class="thin"/>
<line x1="173" y1="28" x2="180" y2="20" class="thin"/>
<line x1="183" y1="28" x2="190" y2="20" class="thin"/>
<line x1="193" y1="28" x2="200" y2="20" class="thin"/>
<line x1="203" y1="28" x2="210" y2="20" class="thin"/>
<line x1="213" y1="28" x2="220" y2="20" class="thin"/>
<line x1="223" y1="28" x2="230" y2="20" class="thin"/>
<line x1="233" y1="28" x2="240" y2="20" class="thin"/>
<line x1="243" y1="28" x2="250" y2="20" class="thin"/>
<line x1="253" y1="28" x2="260" y2="20" class="thin"/>
<line x1="263" y1="28" x2="270" y2="20" class="thin"/>
<line x1="273" y1="28" x2="280" y2="20" class="thin"/>
<line x1="283" y1="28" x2="290" y2="20" class="thin"/>
<line x1="293" y1="28" x2="300" y2="20" class="thin"/>
<line x1="303" y1="28" x2="310" y2="20" class="thin"/>
<line x1="313" y1="28" x2="320" y2="20" class="thin"/>
<line x1="323" y1="28" x2="330" y2="20" class="thin"/>
<line x1="333" y1="28" x2="340" y2="20" class="thin"/>
<line x1="343" y1="28" x2="350" y2="20" class="thin"/>
<line x1="353" y1="28" x2="360" y2="20" class="thin"/>
<line x1="363" y1="28" x2="370" y2="20" class="thin"/>
<line x1="373" y1="28" x2="380" y2="20" class="thin"/>
<line x1="383" y1="28" x2="390" y2="20" class="thin"/>
<line x1="393" y1="28" x2="400" y2="20" class="thin"/>
<line x1="403" y1="28" x2="410" y2="20" class="thin"/>
<line x1="413" y1="28" x2="420" y2="20" class="thin"/>
<line x1="423" y1="28" x2="430" y2="20" class="thin"/>
<line x1="433" y1="28" x2="440" y2="20" class="thin"/>
<line x1="443" y1="28" x2="450" y2="20" class="thin"/>
<line x1="453" y1="28" x2="460" y2="20" class="thin"/>
<line x1="463" y1="28" x2="470" y2="20" class="thin"/>
<line x1="50" y1="170" x2="480" y2="170" class="dash thin"/>
<text x="44" y="174" class="lbl" text-anchor="end">L<tspan dy="4" font-size="10">0</tspan><tspan dy="-4"></tspan></text>
<g class="s1">
<rect x="115" y="28" width="10" height="142" rx="0" class="fillGray"/>
<rect x="115" y="170" width="10" height="40.6" rx="0" class="fillRed"/>
<path d="M104 210.6 H136 L146 244.6 H94 Z" class="fillBlue"/>
<text x="120" y="268" class="bn b" text-anchor="middle">অ্যালুমিনিয়াম</text>
<text x="120" y="288" class="num small" text-anchor="middle">Y = 69 G-Pa</text>
</g>
<g class="s2">
<rect x="260" y="28" width="10" height="142" rx="0" class="fillB"/>
<rect x="260" y="170" width="10" height="23.9" rx="0" class="fillRed"/>
<path d="M249 193.9 H281 L291 227.9 H239 Z" class="fillBlue"/>
<text x="265" y="268" class="bn b" text-anchor="middle">তামা</text>
<text x="265" y="288" class="num small" text-anchor="middle">Y = 117 G-Pa</text>
</g>
<g class="s3">
<rect x="405" y="28" width="10" height="142" rx="0" class="fillA"/>
<rect x="405" y="170" width="10" height="14.0" rx="0" class="fillRed"/>
<path d="M394 184.0 H426 L436 218.0 H384 Z" class="fillBlue"/>
<text x="410" y="268" class="bn b" text-anchor="middle">লোহা</text>
<text x="410" y="288" class="num small" text-anchor="middle">Y = 200 G-Pa</text>
</g>
</svg>
:::

একই কথা লেখচিত্রেও ধরা পড়ে। পীড়ন সমান রেখে নিচে নামলে দেখবে, লোহার বিকৃতি কম আর অ্যালুমিনিয়ামের বেশি।

::: fig চিত্র: পীড়ন-বিকৃতি রেখার ঢালই $Y$; খাড়া রেখা মানে বেশি $Y$
<svg viewBox="0 0 420 270" width="420" class="anim">
<line x1="60" y1="220" x2="370" y2="220" class="axis"/>
<line x1="60" y1="220" x2="60" y2="20" class="axis"/>
<text x="352" y="240" class="bn" text-anchor="middle">বিকৃতি</text>
<text x="52" y="30" class="bn" text-anchor="end">পীড়ন</text>
<line x1="60" y1="220" x2="130" y2="40" pathLength="1" class="draw s1 thick sA"/>
<g class="s1">
<text x="136" y="38" class="bn small tA" text-anchor="start">লোহা (200 G-Pa)</text>
</g>
<line x1="60" y1="220" x2="260" y2="42.6" pathLength="1" class="draw s2 thick sB"/>
<g class="s2">
<text x="258" y="70" class="bn small tB" text-anchor="start">অ্যালুমিনিয়াম (69 G-Pa)</text>
</g>
<g class="s3">
<line x1="60" y1="100" x2="195.3" y2="100" class="dash"/>
<text x="204" y="120" class="bn small" text-anchor="start">একই পীড়ন</text>
</g>
<g class="s4">
<line x1="106.7" y1="100" x2="106.7" y2="220" class="dash sA"/>
<line x1="195.3" y1="100" x2="195.3" y2="220" class="dash sB"/>
<text x="107" y="240" class="bn small tA" text-anchor="middle">কম</text>
<text x="195" y="240" class="bn small tB" text-anchor="middle">বেশি</text>
</g>
</svg>
:::

::: warn রাবার না লোহা: কে বেশি স্থিতিস্থাপক?
রোজকার কথায় মনে হয় রাবার, কারণ সেটা সহজে লম্বা হয়। পদার্থবিজ্ঞানে তুলনা হয় $Y$ দিয়ে: একই বিকৃতি ঘটাতে যার বেশি পীড়ন লাগে, সে বেশি স্থিতিস্থাপক। লোহার $Y$ ($200$ G-Pa) রাবারের $Y$-এর ($0.01$–$0.1$ G-Pa) অন্তত $2000$ গুণ, তাই লোহাই বেশি স্থিতিস্থাপক।
:::

::: example বাড়তি উদাহরণ ২: লোহার তার কতটুকু বাড়বে?
$2\,\mathrm{m}$ লম্বা ও $1\,\mathrm{mm^2}$ প্রস্থচ্ছেদের একটি লোহার তারে $10\,\mathrm{kg}$ ভর ঝোলানো হলো। তারটির দৈর্ঘ্য কতটুকু বাড়বে? ($Y = 200$ G-Pa, $g = 9.8\,\mathrm{m\,s^{-2}}$)

::: sol
**দেওয়া আছে:** $L_0 = 2\,\mathrm{m}$, $A = 1\,\mathrm{mm^2} = 1\times10^{-6}\,\mathrm{m^2}$, $m = 10\,\mathrm{kg}$, $Y = 2\times10^{11}\,\mathrm{N\,m^{-2}}$

**নির্ণেয়:** $L-L_0$

**সূত্র:** $\dfrac{T}{A} = Y\left(\dfrac{L-L_0}{L_0}\right)$

**হিসাব:**
$$\begin{aligned}
T &= mg = 10\times9.8 = 98\,\mathrm{N} \\[6pt]
\frac{T}{A} &= \frac{98}{1\times10^{-6}} = 9.8\times10^{7}\,\mathrm{N\,m^{-2}} \\[6pt]
\frac{L-L_0}{L_0} &= \frac{1}{Y}\left(\frac{T}{A}\right) = \frac{9.8\times10^{7}}{2\times10^{11}} = 4.9\times10^{-4} \\[6pt]
L-L_0 &= 4.9\times10^{-4}\times 2\,\mathrm{m} = 9.8\times10^{-4}\,\mathrm{m}
\end{aligned}$$
**উত্তর:** তারটির দৈর্ঘ্য $9.8\times10^{-4}\,\mathrm{m}$ বা প্রায় $1\,\mathrm{mm}$ বাড়বে।
:::
:::

::: example বাড়তি উদাহরণ ৩: তারটি কোন ধাতুর?
$2\,\mathrm{m}$ লম্বা একটি তারের প্রস্থচ্ছেদ $2\times10^{-6}\,\mathrm{m^2}$। $117\,\mathrm{N}$ ওজন ঝোলালে দৈর্ঘ্য হয় $2.001\,\mathrm{m}$। তারটির ইয়াংস মডুলাস বের করে টেবিল ৫.০২ থেকে ধাতুটি চেনো।

::: sol
**দেওয়া আছে:** $L_0 = 2\,\mathrm{m}$, $L = 2.001\,\mathrm{m}$, $A = 2\times10^{-6}\,\mathrm{m^2}$, $T = W = 117\,\mathrm{N}$

**নির্ণেয়:** $Y$

**সূত্র:** $Y = \dfrac{T/A}{(L-L_0)/L_0}$

**হিসাব:**
$$\begin{aligned}
\frac{T}{A} &= \frac{117}{2\times10^{-6}} = 5.85\times10^{7}\,\mathrm{N\,m^{-2}} \\[6pt]
\frac{L-L_0}{L_0} &= \frac{0.001}{2} = 5\times10^{-4} \\[6pt]
Y &= \frac{5.85\times10^{7}}{5\times10^{-4}} = 1.17\times10^{11}\,\mathrm{N\,m^{-2}}
\end{aligned}$$
**উত্তর:** $Y = 1.17\times10^{11}\,\mathrm{N\,m^{-2}} = 117$ G-Pa, অর্থাৎ তারটি তামার।
:::
:::
