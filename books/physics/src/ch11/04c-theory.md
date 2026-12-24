### মিশ্র সংযোগ: ধাপে ধাপে সরল করা

বর্তনীতে শ্রেণি ও সমান্তরাল দুটোই মিশে থাকলে একবারে সূত্র বসানো যায় না। ছোট ছোট অংশকে একটি একটি করে তুল্য রোধে বদলে ফেলতে হয়।

::: steps মিশ্র বর্তনী সমাধানের নিয়ম
1. **একই বিভবের বিন্দু চেনো:** শুধু তার দিয়ে যুক্ত সব বিন্দুর বিভব সমান।
2. **ভেতরের দলটি ধরো:** যে রোধগুলো স্পষ্টভাবে শ্রেণিতে (মাঝখানে শাখা নেই) বা সমান্তরালে (দুই মাথাই মেলানো), সেখান থেকে শুরু করো।
3. **তুল্য রোধ বসাও:** দলটির জায়গায় একটি রোধ বসিয়ে বর্তনী নতুন করে আঁকো।
4. **আবার করো:** একটিমাত্র রোধ না থাকা পর্যন্ত ২ ও ৩ নম্বর ধাপ চালাও। তারপর $I=\dfrac VR$।
5. **উল্টো পথে ফেরো:** মোট $I$ থেকে শাখার প্রবাহ ও বিন্দুর বিভব বের করো।
:::

::: example বাড়তি উদাহরণ ৫: সমান্তরাল জোড়ার সাথে শ্রেণিতে রোধ
$4\,\Omega$ রোধের সাথে শ্রেণিতে আছে $6\,\Omega$ ও $12\,\Omega$-এর একটি সমান্তরাল জোড়া। ব্যাটারি $12\,\mathrm{V}$। তুল্য রোধ, মোট প্রবাহ এবং $6\,\Omega$ ও $12\,\Omega$ রোধের প্রবাহ কত?

::: fig চিত্র: ধাপে ধাপে একটি রোধে নিয়ে আসা
<svg viewBox="0 0 530 370" width="500" class="anim">
<g class="s1">
<text x="150" y="20" class="bn b tA" text-anchor="middle">১. আসল বর্তনী</text>
<line x1="65" y1="65" x2="65" y2="110" class="sR"/>
<line x1="48" y1="110" x2="82" y2="110" class="thick"/>
<line x1="56" y1="120" x2="74" y2="120" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="65" y1="120" x2="65" y2="165" class="sA"/>
<text x="43" y="120" class="num" text-anchor="end">12 V</text>
<line x1="65" y1="65" x2="94" y2="65" class="sR"/>
<path d="M94 65 L97.5 57 L104.5 73 L111.5 57 L118.5 73 L125.5 57 L132.5 73 L136 65" class="sN thick"/>
<line x1="136" y1="65" x2="165" y2="65" class="sD"/>
<line x1="165" y1="65" x2="235" y2="65" class="sD"/>
<line x1="65" y1="165" x2="235" y2="165" class="sA"/>
<line x1="165" y1="65" x2="165" y2="94" class="sD"/>
<path d="M165 94 L173 97.5 L157 104.5 L173 111.5 L157 118.5 L173 125.5 L157 132.5 L165 136" class="sN thick"/>
<line x1="165" y1="136" x2="165" y2="165" class="sA"/>
<line x1="235" y1="65" x2="235" y2="94" class="sD"/>
<path d="M235 94 L243 97.5 L227 104.5 L243 111.5 L227 118.5 L243 125.5 L227 132.5 L235 136" class="sN thick"/>
<line x1="235" y1="136" x2="235" y2="165" class="sA"/>
<text x="115" y="50" class="num" text-anchor="middle">4 Ω</text>
<text x="178" y="120" class="num" text-anchor="start">6 Ω</text>
<text x="248" y="120" class="num" text-anchor="start">12 Ω</text>
<circle cx="165" cy="65" r="3" class="dot"/>
<circle cx="165" cy="165" r="3" class="dot"/>
</g>
<g class="s2">
<polygon points="284,109 304,109 304,101 320,115 304,129 304,121 284,121" class="fillC sC"/>
<text x="440" y="20" class="bn b tA" text-anchor="middle">২. সমান্তরাল জোড়া → 4 Ω</text>
<line x1="380" y1="65" x2="380" y2="110" class="sR"/>
<line x1="363" y1="110" x2="397" y2="110" class="thick"/>
<line x1="371" y1="120" x2="389" y2="120" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="380" y1="120" x2="380" y2="165" class="sA"/>
<text x="358" y="120" class="num" text-anchor="end">12 V</text>
<line x1="380" y1="65" x2="406.5" y2="65" class="sR"/>
<path d="M406.5 65 L410 57 L417 73 L424 57 L431 73 L438 57 L445 73 L448.5 65" class="sN thick"/>
<line x1="448.5" y1="65" x2="475" y2="65" class="sD"/>
<line x1="380" y1="165" x2="475" y2="165" class="sA"/>
<line x1="475" y1="65" x2="475" y2="94" class="sD"/>
<path d="M475 94 L483 97.5 L467 104.5 L483 111.5 L467 118.5 L483 125.5 L467 132.5 L475 136" class="sN thick"/>
<line x1="475" y1="136" x2="475" y2="165" class="sA"/>
<text x="427.5" y="50" class="num" text-anchor="middle">4 Ω</text>
<text x="488" y="120" class="num b tC" text-anchor="start">4 Ω</text>
</g>
<g class="s3">
<text x="150" y="215" class="bn b tA" text-anchor="middle">৩. শ্রেণির যোগ → 8 Ω</text>
<line x1="65" y1="245" x2="65" y2="285" class="sR"/>
<line x1="48" y1="285" x2="82" y2="285" class="thick"/>
<line x1="56" y1="295" x2="74" y2="295" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="65" y1="295" x2="65" y2="335" class="sA"/>
<text x="43" y="295" class="num" text-anchor="end">12 V</text>
<line x1="65" y1="245" x2="165" y2="245" class="sR"/>
<line x1="65" y1="335" x2="165" y2="335" class="sA"/>
<line x1="165" y1="245" x2="165" y2="269" class="sR"/>
<path d="M165 269 L173 272.5 L157 279.5 L173 286.5 L157 293.5 L173 300.5 L157 307.5 L165 311" class="sN thick"/>
<line x1="165" y1="311" x2="165" y2="335" class="sA"/>
<text x="178" y="295" class="num b tC" text-anchor="start">8 Ω</text>
</g>
<g class="s4">
<polygon points="240,284 264,284 264,276 280,290 264,304 264,296 240,296" class="fillC sC"/>
<rect x="300" y="245" width="210" height="90" rx="9" class="fillC sC"/>
<text x="405" y="281" class="num" text-anchor="middle">I = 12 V / 8 Ω</text>
<text x="405" y="313" class="num big tC b" text-anchor="middle">= 1.5 A</text>
</g>
</svg>
:::

::: sol
**দেওয়া আছে:** $R_1=4\,\Omega$ (শ্রেণিতে), $R_2=6\,\Omega$ ও $R_3=12\,\Omega$ (সমান্তরালে), $V=12\,\mathrm{V}$

**নির্ণেয়:** $R$, $I$, $I_2$, $I_3$

**ধাপ ১: সমান্তরাল জোড়া**
$$R_{23}=\frac{R_2R_3}{R_2+R_3}=\frac{6\times12}{6+12}\,\Omega=\frac{72}{18}\,\Omega=4\,\Omega$$

**ধাপ ২: শ্রেণির যোগ ও মোট প্রবাহ**
$$\begin{aligned}
R &= R_1+R_{23}=4\,\Omega+4\,\Omega=8\,\Omega \\
I &= \frac VR=\frac{12\,\mathrm{V}}{8\,\Omega}=1.5\,\mathrm{A}
\end{aligned}$$

**ধাপ ৩: উল্টো পথে শাখার প্রবাহ**
$$\begin{aligned}
V_{23} &= I\,R_{23}=1.5\,\mathrm{A}\times4\,\Omega=6\,\mathrm{V} \\
I_2 &= \frac{6\,\mathrm{V}}{6\,\Omega}=1\,\mathrm{A} \\
I_3 &= \frac{6\,\mathrm{V}}{12\,\Omega}=0.5\,\mathrm{A}
\end{aligned}$$

**যাচাই:** $1+0.5=1.5\,\mathrm{A}$, মোট প্রবাহের সমান।

**উত্তর:** $R=8\,\Omega$, $I=1.5\,\mathrm{A}$; শাখার প্রবাহ $1\,\mathrm{A}$ ও $0.5\,\mathrm{A}$
:::
:::

::: example বাড়তি উদাহরণ ৬: সমান্তরাল শাখার ভেতরে শ্রেণি
একটি শাখায় $2\,\Omega$ ও $4\,\Omega$ শ্রেণিতে, তার সমান্তরালে অন্য শাখায় $3\,\Omega$। ব্যাটারি $6\,\mathrm{V}$। তুল্য রোধ ও মোট প্রবাহ কত?

::: fig চিত্র: দুই শাখার একটিতে দুটি রোধ শ্রেণিতে
<svg viewBox="0 0 430 230" width="390">
<line x1="80" y1="40" x2="80" y2="110" class="sR"/>
<line x1="63" y1="110" x2="97" y2="110" class="thick"/>
<line x1="71" y1="120" x2="89" y2="120" style="stroke-width:4;stroke-linecap:butt"/>
<line x1="80" y1="120" x2="80" y2="190" class="sA"/>
<text x="56" y="120" class="num" text-anchor="end">6 V</text>
<line x1="80" y1="40" x2="320" y2="40" class="sR"/>
<line x1="80" y1="190" x2="320" y2="190" class="sA"/>
<line x1="210" y1="40" x2="210" y2="56" class="sR"/>
<path d="M210 56 L218 59.5 L202 66.5 L218 73.5 L202 80.5 L218 87.5 L202 94.5 L210 98" class="sN thick"/>
<line x1="210" y1="98" x2="210" y2="132" class="sD"/>
<path d="M210 132 L218 135.5 L202 142.5 L218 149.5 L202 156.5 L218 163.5 L202 170.5 L210 174" class="sN thick"/>
<line x1="210" y1="174" x2="210" y2="190" class="sA"/>
<line x1="320" y1="40" x2="320" y2="94" class="sR"/>
<path d="M320 94 L328 97.5 L312 104.5 L328 111.5 L312 118.5 L328 125.5 L312 132.5 L320 136" class="sN thick"/>
<line x1="320" y1="136" x2="320" y2="190" class="sA"/>
<text x="225" y="82" class="num" text-anchor="start">2 Ω</text>
<text x="225" y="158" class="num" text-anchor="start">4 Ω</text>
<text x="335" y="120" class="num" text-anchor="start">3 Ω</text>
<circle cx="210" cy="40" r="3" class="dot"/>
<circle cx="210" cy="190" r="3" class="dot"/>
<line x1="80" y1="190" x2="80" y2="203" class="sA"/>
<line x1="67" y1="203" x2="93" y2="203" class="sA"/>
<line x1="72" y1="208" x2="88" y2="208" class="sA"/>
<line x1="76.5" y1="213" x2="83.5" y2="213" class="sA"/>
<line x1="190" y1="90" x2="190" y2="140" class="sC thick arrow"/>
<text x="180" y="120" class="num tC" text-anchor="end">1 A</text>
<line x1="300" y1="90" x2="300" y2="140" class="sD thick arrow"/>
<text x="290" y="120" class="num tD" text-anchor="end">2 A</text>
<line x1="110" y1="27" x2="160" y2="27" class="sB thick arrow"/>
<text x="135" y="20" class="num tB" text-anchor="middle">3 A</text>
</svg>
:::

::: sol
**দেওয়া আছে:** প্রথম শাখা $2\,\Omega$ ও $4\,\Omega$, দ্বিতীয় শাখা $3\,\Omega$, $V=6\,\mathrm{V}$

**নির্ণেয়:** $R$ ও $I$

এখানে আগে শ্রেণি, পরে সমান্তরাল।
$$\begin{aligned}
R' &= 2\,\Omega+4\,\Omega=6\,\Omega \\
R &= \frac{6\times3}{6+3}\,\Omega=\frac{18}{9}\,\Omega=2\,\Omega \\
I &= \frac{6\,\mathrm{V}}{2\,\Omega}=3\,\mathrm{A}
\end{aligned}$$

**যাচাই:** শাখার প্রবাহ $\dfrac{6\,\mathrm{V}}{6\,\Omega}=1\,\mathrm{A}$ ও $\dfrac{6\,\mathrm{V}}{3\,\Omega}=2\,\mathrm{A}$; যোগফল $3\,\mathrm{A}$।

**উত্তর:** $R=2\,\Omega$, $I=3\,\mathrm{A}$
:::
:::

::: example বাড়তি উদাহরণ ৭: তিনটি $6\,\Omega$ রোধ দিয়ে কত রকম মান?
তিনটি $6\,\Omega$ রোধের সবগুলো ব্যবহার করে কত কত মানের তুল্য রোধ বানানো যায়?

::: fig চিত্র: তিনটি $6\,\Omega$ রোধের চার রকম সাজ
<svg viewBox="0 0 530 306" width="500">
<rect x="10" y="4" width="250" height="142" rx="9" class="fillW sG"/>
<text x="135" y="24" class="bn b tA" text-anchor="middle">তিনটিই শ্রেণিতে</text>
<line x1="22" y1="66" x2="46" y2="66" class=""/>
<path d="M46 66 L49.5 58 L56.5 74 L63.5 58 L70.5 74 L77.5 58 L84.5 74 L88 66" class="sN thick"/>
<line x1="88" y1="66" x2="114" y2="66" class=""/>
<path d="M114 66 L117.5 58 L124.5 74 L131.5 58 L138.5 74 L145.5 58 L152.5 74 L156 66" class="sN thick"/>
<line x1="156" y1="66" x2="182" y2="66" class=""/>
<path d="M182 66 L185.5 58 L192.5 74 L199.5 58 L206.5 74 L213.5 58 L220.5 74 L224 66" class="sN thick"/>
<line x1="224" y1="66" x2="248" y2="66" class=""/>
<rect x="70" y="117" width="130" height="22" rx="7" class="fillC sC"/>
<text x="135" y="133" class="num tC" text-anchor="middle">R = 18 Ω</text>
<rect x="270" y="4" width="250" height="142" rx="9" class="fillW sG"/>
<text x="395" y="24" class="bn b tA" text-anchor="middle">তিনটিই সমান্তরালে</text>
<line x1="340" y1="42" x2="340" y2="90" class=""/>
<line x1="450" y1="42" x2="450" y2="90" class=""/>
<line x1="340" y1="42" x2="374" y2="42" class=""/>
<path d="M374 42 L377.5 34 L384.5 50 L391.5 34 L398.5 50 L405.5 34 L412.5 50 L416 42" class="sN thick"/>
<line x1="416" y1="42" x2="450" y2="42" class=""/>
<line x1="340" y1="66" x2="374" y2="66" class=""/>
<path d="M374 66 L377.5 58 L384.5 74 L391.5 58 L398.5 74 L405.5 58 L412.5 74 L416 66" class="sN thick"/>
<line x1="416" y1="66" x2="450" y2="66" class=""/>
<line x1="340" y1="90" x2="374" y2="90" class=""/>
<path d="M374 90 L377.5 82 L384.5 98 L391.5 82 L398.5 98 L405.5 82 L412.5 98 L416 90" class="sN thick"/>
<line x1="416" y1="90" x2="450" y2="90" class=""/>
<line x1="300" y1="66" x2="340" y2="66" class=""/>
<line x1="450" y1="66" x2="490" y2="66" class=""/>
<rect x="330" y="117" width="130" height="22" rx="7" class="fillC sC"/>
<text x="395" y="133" class="num tC" text-anchor="middle">R = 2 Ω</text>
<rect x="10" y="160" width="250" height="142" rx="9" class="fillW sG"/>
<text x="135" y="180" class="bn b tA" text-anchor="middle">একটি + দুটি সমান্তরাল</text>
<line x1="22" y1="222" x2="42" y2="222" class=""/>
<path d="M42 222 L45.5 214 L52.5 230 L59.5 214 L66.5 230 L73.5 214 L80.5 230 L84 222" class="sN thick"/>
<line x1="84" y1="222" x2="112" y2="222" class=""/>
<line x1="112" y1="204" x2="112" y2="240" class=""/>
<line x1="218" y1="204" x2="218" y2="240" class=""/>
<line x1="112" y1="204" x2="144" y2="204" class=""/>
<path d="M144 204 L147.5 196 L154.5 212 L161.5 196 L168.5 212 L175.5 196 L182.5 212 L186 204" class="sN thick"/>
<line x1="186" y1="204" x2="218" y2="204" class=""/>
<line x1="112" y1="240" x2="144" y2="240" class=""/>
<path d="M144 240 L147.5 232 L154.5 248 L161.5 232 L168.5 248 L175.5 232 L182.5 248 L186 240" class="sN thick"/>
<line x1="186" y1="240" x2="218" y2="240" class=""/>
<line x1="218" y1="222" x2="248" y2="222" class=""/>
<rect x="70" y="273" width="130" height="22" rx="7" class="fillC sC"/>
<text x="135" y="289" class="num tC" text-anchor="middle">R = 9 Ω</text>
<rect x="270" y="160" width="250" height="142" rx="9" class="fillW sG"/>
<text x="395" y="180" class="bn b tA" text-anchor="middle">দুটি শ্রেণি, পাশে একটি</text>
<line x1="285" y1="222" x2="310" y2="222" class=""/>
<line x1="310" y1="204" x2="310" y2="240" class=""/>
<line x1="480" y1="204" x2="480" y2="240" class=""/>
<line x1="480" y1="222" x2="505" y2="222" class=""/>
<line x1="310" y1="204" x2="335" y2="204" class=""/>
<path d="M335 204 L338.5 196 L345.5 212 L352.5 196 L359.5 212 L366.5 196 L373.5 212 L377 204" class="sN thick"/>
<line x1="377" y1="204" x2="413" y2="204" class=""/>
<path d="M413 204 L416.5 196 L423.5 212 L430.5 196 L437.5 212 L444.5 196 L451.5 212 L455 204" class="sN thick"/>
<line x1="455" y1="204" x2="480" y2="204" class=""/>
<line x1="310" y1="240" x2="374" y2="240" class=""/>
<path d="M374 240 L377.5 232 L384.5 248 L391.5 232 L398.5 248 L405.5 232 L412.5 248 L416 240" class="sN thick"/>
<line x1="416" y1="240" x2="480" y2="240" class=""/>
<rect x="330" y="273" width="130" height="22" rx="7" class="fillC sC"/>
<text x="395" y="289" class="num tC" text-anchor="middle">R = 4 Ω</text>
</svg>
:::

::: sol
$$\begin{aligned}
\text{তিনটি শ্রেণিতে:}\quad R &= 6+6+6=18\,\Omega \\
\text{তিনটি সমান্তরালে:}\quad R &= \frac63=2\,\Omega \\
\text{একটি + দুটি সমান্তরাল:}\quad R &= 6+\frac62=9\,\Omega \\
\text{দুটি শ্রেণি, পাশে একটি:}\quad R &= \frac{12\times6}{12+6}=4\,\Omega
\end{aligned}$$

**উত্তর:** চার রকম: $18\,\Omega$, $9\,\Omega$, $4\,\Omega$ ও $2\,\Omega$
:::
:::
