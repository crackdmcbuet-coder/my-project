### সৃজনশীল প্রশ্ন

::: q ৫
**দৃশ্যকল্প ১:** একটি আয়তক্ষেত্রের ক্ষেত্রফল $1200$ বর্গ সেমি। আয়তক্ষেত্রটির দৈর্ঘ্য $10$ সেমি হ্রাস করলে এটি একটি বর্গক্ষেত্র হয়।

**দৃশ্যকল্প ২:** বৃত্তে অন্তর্লিখিত একটি বর্গক্ষেত্রের বাহুর দৈর্ঘ্য $40$ সেমি।

(ক) একটি আয়তাকার ঘনবস্তুর দৈর্ঘ্য ও প্রস্থ যথাক্রমে $5$ সেমি ও $4$ সেমি এবং কর্ণের দৈর্ঘ্য $5\sqrt2$ সেমি হলে, এর উচ্চতা নির্ণয় করো।

(খ) আয়তক্ষেত্রটির পরিসীমা নির্ণয় করো।

(গ) দৃশ্যকল্প ২-এ উল্লেখিত বর্গটির বাহু বৃত্তটি থেকে যে চাপ ছিন্ন করে তার দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
**(ক)** ধরি, ঘনবস্তুটির উচ্চতা $h$ সেমি।

::: fig চিত্র: আয়তাকার ঘনবস্তু ও তার কর্ণ
<svg viewBox="0 0 355 220" width="290" class="anim">
<polygon points="60,190 230,190 230,88 60,88" class="fillA"/>
<polygon points="230,190 322,156 322,54 230,88" class="fillA"/>
<polygon points="60,88 230,88 322,54 152,54" class="fillA"/>
<line x1="60" y1="190" x2="152" y2="156" class="dash thin"/>
<line x1="152" y1="156" x2="322" y2="156" class="dash thin"/>
<line x1="152" y1="156" x2="152" y2="54" class="dash thin"/>
<line x1="60" y1="190" x2="322" y2="156" class="dash aux s1"/>
<line x1="60" y1="190" x2="322" y2="54" pathLength="1" class="draw s2 hl"/>
<text x="145" y="208" class="num" text-anchor="middle">5</text>
<text x="284" y="186" class="num" text-anchor="start">4</text>
<text x="332" y="110" class="lbl" text-anchor="start">h</text>
<text x="142" y="124" class="num tB s2" text-anchor="end">5√2</text>
</svg>
:::

আয়তাকার ঘনবস্তুর কর্ণ $=\sqrt{\text{দৈর্ঘ্য}^2+\text{প্রস্থ}^2+\text{উচ্চতা}^2}$। শর্তমতে,

$$\begin{aligned}
\sqrt{5^2+4^2+h^2} &= 5\sqrt2 \\
25+16+h^2 &= 50 && [\text{বর্গ করে}] \\
h^2 &= 50-41=9 \\
h &= 3 && [\text{উচ্চতা ধনাত্মক}]
\end{aligned}$$

**উত্তর:** উচ্চতা $3$ সেমি।

**(খ)** ধরি, আয়তক্ষেত্রটির দৈর্ঘ্য $x$ সেমি। দৈর্ঘ্য $10$ সেমি কমালে বর্গ হয়, অর্থাৎ কমানো দৈর্ঘ্য প্রস্থের সমান। তাই প্রস্থ $=(x-10)$ সেমি।

::: fig চিত্র: আয়ত থেকে $10$ সেমি চওড়া অংশ বাদ দিলে বর্গ
<svg viewBox="0 0 330 190" width="270" class="anim">
<polygon points="30,30 150,30 150,150 30,150" class="fillA"/>
<polygon points="150,30 190,30 190,150 150,150" class="fillB s1"/>
<text x="90" y="95" class="bn" text-anchor="middle">বর্গক্ষেত্র</text>
<text x="90" y="170" class="num" text-anchor="middle">x − 10</text>
<text x="170" y="170" class="num tB s1" text-anchor="middle">10</text>
<text x="110" y="20" class="bn" text-anchor="middle">দৈর্ঘ্য = x</text>
<text x="202" y="95" class="bn" text-anchor="start">প্রস্থ = x − 10</text>
</svg>
:::

শর্তমতে, ক্ষেত্রফল $1200$ বর্গ সেমি।

$$\begin{aligned}
x(x-10) &= 1200 \\
x^2-10x-1200 &= 0 \\
x^2-40x+30x-1200 &= 0 \\
x(x-40)+30(x-40) &= 0 \\
(x-40)(x+30) &= 0
\end{aligned}$$

$\therefore x=40$ অথবা $x=-30$। দৈর্ঘ্য ঋণাত্মক হতে পারে না, তাই $x=40$।

দৈর্ঘ্য $=40$ সেমি, প্রস্থ $=40-10=30$ সেমি (যাচাই: $40\times30=1200$)।

$$\text{পরিসীমা}=2(40+30)=2\times70=140 \text{ সেমি}$$

**উত্তর:** পরিসীমা $140$ সেমি।

**(গ)** ধরি, $O$ কেন্দ্র ও $r$ ব্যাসার্ধের বৃত্তে $ABCD$ বর্গটি অন্তর্লিখিত এবং $AB=40$ সেমি।

::: fig চিত্র: বৃত্তে অন্তর্লিখিত বর্গ; $AB$ বাহু চাপ $AB$ ছিন্ন করে
<svg viewBox="0 0 300 285" width="260" class="anim">
<circle cx="150" cy="140" r="110"/>
<polygon points="72.2,217.8 227.8,217.8 227.8,62.2 72.2,62.2" class="fillA"/>
<line x1="72.2" y1="217.8" x2="150" y2="140" pathLength="1" class="draw s1 aux"/>
<line x1="227.8" y1="217.8" x2="150" y2="140" pathLength="1" class="draw s1 aux"/>
<path d="M140.1 149.9 L150 159.8 L159.9 149.9" class="thin s2"/>
<path d="M72.2 217.8 A110 110 0 0 0 227.8 217.8" pathLength="1" class="draw s3 thick hl"/>
<circle cx="150" cy="140" r="2.5" class="dot"/>
<text x="150" y="128" class="lbl" text-anchor="middle">O</text>
<text x="62" y="230" class="lbl" text-anchor="middle">A</text>
<text x="238" y="230" class="lbl" text-anchor="middle">B</text>
<text x="238" y="58" class="lbl" text-anchor="middle">C</text>
<text x="62" y="58" class="lbl" text-anchor="middle">D</text>
<text x="150" y="212" class="num" text-anchor="middle">40 সেমি</text>
<text x="116" y="168" class="lbl tA s1" text-anchor="end">r</text>
<text x="184" y="168" class="lbl tA s1" text-anchor="start">r</text>
<text x="150" y="176" class="num s2" text-anchor="middle">90°</text>
<text x="150" y="268" class="bn tB s3" text-anchor="middle">চাপ AB</text>
</svg>
:::

*ব্যাসার্ধ নির্ণয়:* বর্গের প্রতিটি কোণ $90^\circ$, আর অর্ধবৃত্তস্থ কোণ সমকোণ, তাই বর্গের কর্ণ বৃত্তের ব্যাস।

$$\begin{aligned}
2r &= \sqrt2\times40 \\
r &= 20\sqrt2 \text{ সেমি}
\end{aligned}$$

*কেন্দ্রস্থ কোণ নির্ণয়:* বর্গের চারটি সমান বাহু (জ্যা) কেন্দ্রে সমান কোণ উৎপন্ন করে।

$$\angle AOB=\frac{360^\circ}{4}=90^\circ$$

*চাপের দৈর্ঘ্য:* $\theta=90^\circ$ হলে,

$$\begin{aligned}
s &= \frac{\theta}{360}\times2\pi r \\
&= \frac{90}{360}\times2\pi\times20\sqrt2 \\
&= 10\sqrt2\,\pi \\
&\approx 10\times1.41421\times3.1416 \\
&\approx 44.43 \text{ সেমি}
\end{aligned}$$

**উত্তর:** চাপের দৈর্ঘ্য $10\sqrt2\,\pi\approx44.43$ সেমি (প্রায়)।
:::

### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৬
(ক) একটি সুষম চতুর্ভুজের কেন্দ্র থেকে যেকোনো শীর্ষের দৈর্ঘ্য $4$ সেমি হলে, চতুর্ভুজটির ক্ষেত্রফল নির্ণয় করো।

(খ) কোনো সামান্তরিকের কর্ণের দৈর্ঘ্য $6$ সেমি এবং ক্ষেত্রফল $18$ বর্গ সেমি হলে, এর কর্ণের বিপরীত শীর্ষ থেকে কর্ণের উপর অঙ্কিত লম্বের দৈর্ঘ্য নির্ণয় করো।

(গ) একটি ঘনক আকৃতির বস্তুর পৃষ্ঠতলের ক্ষেত্রফল $2400$ বর্গ সেমি হলে, এর কর্ণের দৈর্ঘ্য কত?

(ঘ) একটি সমবৃত্তভূমিক সিলিন্ডারের বক্রপৃষ্ঠের ক্ষেত্রফল $4400$ বর্গ সেমি। এর উচ্চতা $30$ সেমি হলে সমগ্রতলের ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
**(ক)** সুষম চতুর্ভুজ মানে বর্গ। বর্গের কেন্দ্র $O$ হলো কর্ণদ্বয়ের ছেদবিন্দু, আর কর্ণদ্বয় পরস্পরকে সমকোণে সমদ্বিখণ্ডিত করে।

::: fig চিত্র: কেন্দ্র থেকে প্রতিটি শীর্ষের দূরত্ব $4$ সেমি
<svg viewBox="0 0 280 250" width="220" class="anim">
<polygon points="35,125 130,30 225,125 130,220" class="fillA"/>
<line x1="35" y1="125" x2="225" y2="125" pathLength="1" class="draw s1 aux"/>
<line x1="130" y1="30" x2="130" y2="220" pathLength="1" class="draw s1 aux"/>
<path d="M140 125 L140 115 L130 115" class="thin"/>
<text x="130" y="20" class="lbl" text-anchor="middle">A</text>
<text x="22" y="130" class="lbl" text-anchor="middle">B</text>
<text x="130" y="238" class="lbl" text-anchor="middle">C</text>
<text x="238" y="130" class="lbl" text-anchor="middle">D</text>
<text x="118" y="142" class="lbl" text-anchor="middle">O</text>
<text x="137" y="82" class="num s1" text-anchor="start">4</text>
<text x="178" y="142" class="num s1" text-anchor="middle">4</text>
<text x="82" y="117" class="num s1" text-anchor="middle">4</text>
<text x="137" y="182" class="num s1" text-anchor="start">4</text>
</svg>
:::

কর্ণ $d=2\times4=8$ সেমি। বর্গের বাহু $a$ হলে $d=\sqrt2\,a$, তাই

$$\begin{aligned}
a &= \frac{8}{\sqrt2}=4\sqrt2 \text{ সেমি} \\
\text{ক্ষেত্রফল} &= a^2=(4\sqrt2)^2=32 \text{ বর্গ সেমি}
\end{aligned}$$

**উত্তর:** $32$ বর্গ সেমি।

**(খ)** ধরি, $ABCD$ সামান্তরিকের কর্ণ $BD=6$ সেমি এবং $A$ ও $C$ থেকে $BD$-এর উপর লম্ব $AE=CF=h$ সেমি।

::: fig চিত্র: কর্ণ $BD$ সামান্তরিককে দুটি সমান ত্রিভুজে ভাগ করে
<svg viewBox="0 0 360 205" width="300" class="anim">
<polygon points="35,175 291.6,175 321.7,39.2 65.2,39.2" class="fillA"/>
<line x1="291.6" y1="175" x2="65.2" y2="39.2" pathLength="1" class="draw s1 hl"/>
<line x1="35" y1="175" x2="102.9" y2="61.8" pathLength="1" class="draw s2 aux"/>
<line x1="321.7" y1="39.2" x2="253.8" y2="152.4" pathLength="1" class="draw s2 aux"/>
<path d="M97.8 70.4 L106.3 75.5 L111.5 67" class="thin s2"/>
<path d="M259 143.8 L250.4 138.6 L245.3 147.2" class="thin s2"/>
<text x="23" y="185" class="lbl" text-anchor="middle">A</text>
<text x="299.6" y="191" class="lbl" text-anchor="middle">B</text>
<text x="333.7" y="39.2" class="lbl" text-anchor="middle">C</text>
<text x="55.2" y="33.2" class="lbl" text-anchor="middle">D</text>
<text x="112.9" y="55.8" class="lbl s2" text-anchor="middle">E</text>
<text x="243.8" y="168.4" class="lbl s2" text-anchor="middle">F</text>
<text x="184.4" y="99.1" class="num tB s1" text-anchor="start">6 সেমি</text>
<text x="85" y="138.4" class="lbl tA s2" text-anchor="middle">h</text>
<text x="279.8" y="87.8" class="lbl tA s2" text-anchor="middle">h</text>
</svg>
:::

কর্ণ সামান্তরিককে দুটি সর্বসম ত্রিভুজে ভাগ করে।

$$\begin{aligned}
\text{সামান্তরিকের ক্ষেত্রফল} &= 2\times\frac12\times BD\times h=6h \\
6h &= 18 \\
h &= 3
\end{aligned}$$

**উত্তর:** লম্বের দৈর্ঘ্য $3$ সেমি।

**(গ)** ধরি, ঘনকের ধার $a$ সেমি।

::: fig চিত্র: ঘনকের কর্ণ $=\sqrt3\,a$
<svg viewBox="0 0 280 245" width="220" class="anim">
<polygon points="50,215 180,215 180,85 50,85" class="fillA"/>
<polygon points="180,215 236,173 236,43 180,85" class="fillA"/>
<polygon points="50,85 180,85 236,43 106,43" class="fillA"/>
<line x1="50" y1="215" x2="106" y2="173" class="dash thin"/>
<line x1="106" y1="173" x2="236" y2="173" class="dash thin"/>
<line x1="106" y1="173" x2="106" y2="43" class="dash thin"/>
<line x1="50" y1="215" x2="236" y2="173" class="dash aux s1"/>
<line x1="50" y1="215" x2="236" y2="43" pathLength="1" class="draw s2 hl"/>
<text x="115" y="233" class="lbl" text-anchor="middle">a</text>
<text x="214" y="204" class="lbl" text-anchor="start">a</text>
<text x="244" y="112" class="lbl" text-anchor="start">a</text>
<text x="100" y="125" class="num tB s2" text-anchor="end">√3 a</text>
</svg>
:::

ঘনকের ছয়টি সমান বর্গাকার পৃষ্ঠ আছে, তাই

$$\begin{aligned}
6a^2 &= 2400 \\
a^2 &= 400 \\
a &= 20 \\
\text{কর্ণ} &= \sqrt3\,a=20\sqrt3\approx34.64 \text{ সেমি}
\end{aligned}$$

**উত্তর:** $20\sqrt3$ সেমি বা $34.64$ সেমি (প্রায়)।

**(ঘ)** ধরি, সিলিন্ডারের (বেলনের) ভূমির ব্যাসার্ধ $r$ সেমি; উচ্চতা $h=30$ সেমি।

::: fig চিত্র: সমবৃত্তভূমিক সিলিন্ডার
<svg viewBox="0 0 260 190" width="220">
<path d="M40 45 L40 135 A70 20 0 0 0 180 135 L180 45" class="fillA"/>
<ellipse cx="110" cy="45" rx="70" ry="20" class="fillB"/>
<path d="M40 135 A70 20 0 0 1 180 135" class="dash thin"/>
<line x1="110" y1="45" x2="180" y2="45" class="hl"/>
<circle cx="110" cy="45" r="2.5" class="dot"/>
<text x="145" y="40" class="lbl tB" text-anchor="middle">r</text>
<line x1="200" y1="45" x2="200" y2="135" class="arrow2 aux"/>
<text x="208" y="95" class="num" text-anchor="start">30 সেমি</text>
<text x="110" y="105" class="bn" text-anchor="middle">বক্রতল 4400</text>
</svg>
:::

বক্রপৃষ্ঠের ক্ষেত্রফল $2\pi rh=4400$, তাই

$$\begin{aligned}
r &= \frac{4400}{2\pi h} \\
&= \frac{4400}{2\times3.1416\times30} \\
&= \frac{4400}{188.496}\approx23.34267 \text{ সেমি}
\end{aligned}$$

সমগ্রতল $=$ বক্রতল $+$ দুই প্রান্তের দুটি বৃত্ত।

$$\begin{aligned}
2\pi r^2 &= 2\times3.1416\times(23.34267)^2 \\
&\approx 3423.59 \text{ বর্গ সেমি} \\
\text{সমগ্রতল} &= 2\pi rh+2\pi r^2 \\
&\approx 4400+3423.59 \\
&= 7823.59 \text{ বর্গ সেমি}
\end{aligned}$$

**উত্তর:** $7823.59$ বর্গ সেমি (প্রায়)।

::: tip
$r$-এর মান আগেভাগে বেশি গোল করলে (যেমন $23.3$) বর্গ করার সময় ভুল বেড়ে যায়। তাই মাঝের ধাপে অন্তত পাঁচ দশমিক স্থান রাখো।
:::
:::
