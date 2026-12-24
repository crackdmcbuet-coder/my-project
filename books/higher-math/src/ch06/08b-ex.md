::: q ৮
একটি আয়তাকার ঘরে এক বর্গ মিটার ক্ষেত্রফলের $7$ টি টেবিল বসানো যায়। ঘরের পরিসীমা $16$ মিটার। তার দৈর্ঘ্য ও প্রস্থ কত হতে পারে?
:::
::: sol
মনে করি, ঘরের দৈর্ঘ্য $x$ মিটার এবং প্রস্থ $y$ মিটার, যেখানে $x\geq y>0$।

**ধাপ ১ — পরিসীমা:** $2(x+y)=16$, তাই $x+y=8$ বা, $y=8-x$।

$x\geq y$ থেকে $x\geq 8-x$, অর্থাৎ $x\geq 4$।

**ধাপ ২ — ক্ষেত্রফল:** $7$ টি টেবিলের মোট ক্ষেত্রফল $7\times1=7$ বর্গ মিটার। টেবিলগুলো ঘরে বসাতে হলে ঘরের ক্ষেত্রফল অন্তত $7$ বর্গ মিটার হতে হবে:

$$\begin{aligned}
xy &\geq 7 \\
x(8-x) &\geq 7 \\
8x-x^2-7 &\geq 0 \\
x^2-8x+7 &\leq 0 &&[-1 \text{ দ্বারা গুণ করায় দিক উল্টে গেছে}] \\
(x-1)(x-7) &\leq 0
\end{aligned}$$

$x\geq4$ বলে $x-1$ ধনাত্মক। তাই গুণফল $\leq0$ হতে হলে $x-7\leq0$, অর্থাৎ $x\leq7$।

$$\therefore\ 4\leq x\leq 7 \quad\text{এবং}\quad y=8-x \text{ বলে } 1\leq y\leq 4$$

**ধাপ ৩ — প্রতিটি মান কি সম্ভব?** হ্যাঁ, টেবিলের আকার উপযুক্ত হলে। প্রতিটি টেবিল $y$ মিটার লম্বা ও $\dfrac1y$ মিটার চওড়া হলে তার ক্ষেত্রফল $1$ বর্গ মিটার। এমন $7$ টি টেবিল পাশাপাশি রাখতে দৈর্ঘ্য বরাবর $\dfrac7y$ মিটার লাগে, আর $xy\geq7$ বলে $\dfrac7y\leq x$।

দৈর্ঘ্য ও প্রস্থ পূর্ণসংখ্যায় (মিটারে) হলে চারটি সম্ভাবনা:

| দৈর্ঘ্য (মিটার) | $7$ | $6$ | $5$ | $4$ |
|---|---|---|---|---|
| প্রস্থ (মিটার) | $1$ | $2$ | $3$ | $4$ |
| ক্ষেত্রফল (বর্গ মিটার) | $7$ | $12$ | $15$ | $16$ |

::: fig চিত্র: চারটি ঘরের প্রতিটিতে $1$ মি $\times$ $1$ মি মাপের $7$ টি টেবিল (রঙিন) বসানো যায়
<svg viewBox="0 0 570 150" width="540" class="anim">
<rect x="20" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="42" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="64" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="86" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="108" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="130" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="152" y="90" width="22" height="22" class="fillB sB thin s1"/>
<rect x="20" y="90" width="154" height="22" class="thick s1"/>
<text x="97" y="134" class="num s1" text-anchor="middle">7 × 1</text>
<rect x="190" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="212" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="234" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="256" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="278" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="300" y="68" width="22" height="22" class="fillB sB thin s2"/>
<rect x="190" y="90" width="22" height="22" class="fillB sB thin s2"/>
<rect x="190" y="68" width="132" height="44" class="thick s2"/>
<text x="256" y="134" class="num s2" text-anchor="middle">6 × 2</text>
<rect x="338" y="46" width="22" height="22" class="fillB sB thin s3"/>
<rect x="360" y="46" width="22" height="22" class="fillB sB thin s3"/>
<rect x="382" y="46" width="22" height="22" class="fillB sB thin s3"/>
<rect x="404" y="46" width="22" height="22" class="fillB sB thin s3"/>
<rect x="426" y="46" width="22" height="22" class="fillB sB thin s3"/>
<rect x="338" y="68" width="22" height="22" class="fillB sB thin s3"/>
<rect x="360" y="68" width="22" height="22" class="fillB sB thin s3"/>
<rect x="338" y="46" width="110" height="66" class="thick s3"/>
<text x="393" y="134" class="num s3" text-anchor="middle">5 × 3</text>
<rect x="464" y="24" width="22" height="22" class="fillB sB thin s4"/>
<rect x="486" y="24" width="22" height="22" class="fillB sB thin s4"/>
<rect x="508" y="24" width="22" height="22" class="fillB sB thin s4"/>
<rect x="530" y="24" width="22" height="22" class="fillB sB thin s4"/>
<rect x="464" y="46" width="22" height="22" class="fillB sB thin s4"/>
<rect x="486" y="46" width="22" height="22" class="fillB sB thin s4"/>
<rect x="508" y="46" width="22" height="22" class="fillB sB thin s4"/>
<rect x="464" y="24" width="88" height="88" class="thick s4"/>
<text x="508" y="134" class="num s4" text-anchor="middle">4 × 4</text>
</svg>
:::

**উত্তর:** দৈর্ঘ্য $x$ মিটার হলে প্রস্থ $(8-x)$ মিটার, যেখানে $4\leq x\leq7$; অর্থাৎ দৈর্ঘ্য $4$ থেকে $7$ মিটার এবং প্রস্থ $1$ থেকে $4$ মিটার। টেবিলে মেঝে পুরোপুরি ভরে গেলে (ক্ষেত্রফল ঠিক $7$ বর্গ মিটার) দৈর্ঘ্য $7$ মিটার ও প্রস্থ $1$ মিটার।
:::

::: warn
টেবিলের আকার প্রশ্নে বলা নেই, শুধু ক্ষেত্রফল বলা আছে। টেবিলগুলো $1$ মি $\times$ $1$ মি বর্গাকার হলে এবং দেয়ালের সমান্তরালে বসালে শুধু ক্ষেত্রফল দেখা যথেষ্ট নয়। যেমন $6.5$ মি $\times$ $1.5$ মি ঘরের ক্ষেত্রফল $9.75$ বর্গ মিটার, তবু এক সারিতে $6$ টির বেশি টেবিল বসে না। তখন সম্ভাব্য দৈর্ঘ্য $4\leq x\leq6$ অথবা $x=7$।
:::

::: q ৯
এমন কোনো ত্রিভুজ আছে কি যার কোনো শীর্ষ থেকে অঙ্কিত উচ্চতাই $1$ সেমি এর বেশি নয় কিন্তু ক্ষেত্রফল $100$ বর্গ সেমি?
:::
::: sol
**ধারণা:** ত্রিভুজের ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা। উচ্চতা খুব ছোটো হলেও ভূমি যথেষ্ট বড়ো নিলে ক্ষেত্রফল $100$ হতে পারে।

**ধাপ ১ — বাহু কত বড়ো হতে হবে:** কোনো বাহু $a$ সেমি এবং তার উপর অঙ্কিত উচ্চতা $h$ সেমি হলে

$$\frac12 ah=100 \quad\Rightarrow\quad h=\frac{200}{a}$$

$h\leq1$ হতে হলে $\dfrac{200}{a}\leq1$, অর্থাৎ $a\geq200$। তাই ক্ষেত্রফল $100$ বর্গ সেমি রেখে **তিনটি বাহুই অন্তত $200$ সেমি** হলে তিনটি উচ্চতার কোনোটিই $1$ সেমি-র বেশি হবে না।

**ধাপ ২ — একটি উদাহরণ:** সমদ্বিবাহু $\triangle ABC$ নিই, যার ভূমি $BC=400$ সেমি এবং ভূমির মধ্যবিন্দু $D$ তে লম্ব $AD=0.5$ সেমি।

::: fig চিত্র: চ্যাপ্টা ত্রিভুজ $ABC$ ও তার তিনটি উচ্চতা $AD, BF, CE$ (স্কেল অনুযায়ী নয়)
<svg viewBox="0 -14 400 194" width="380" class="anim">
<polygon points="200,60 40,130 360,130" class="fillA"/>
<line x1="200" y1="60" x2="200" y2="130" pathLength="1" class="draw aux s1"/>
<path d="M200 120 h10 v10" class="thin s1"/>
<line x1="200" y1="60" x2="308.6" y2="12.5" class="dash thin s2"/>
<line x1="200" y1="60" x2="91.4" y2="12.5" class="dash thin s2"/>
<line x1="360" y1="130" x2="308.6" y2="12.5" pathLength="1" class="draw hl s3"/>
<line x1="40" y1="130" x2="91.4" y2="12.5" pathLength="1" class="draw hl s3"/>
<path d="M300.3 16.1 L304.0 24.3 L312.2 20.7" class="thin s3"/>
<path d="M99.7 16.1 L96.0 24.3 L87.8 20.7" class="thin s3"/>
<text x="200" y="46" class="lbl" text-anchor="middle">A</text>
<text x="28" y="142" class="lbl" text-anchor="middle">B</text>
<text x="372" y="142" class="lbl" text-anchor="middle">C</text>
<text x="200" y="147" class="lbl s1" text-anchor="middle">D</text>
<text x="316.6" y="6.5" class="lbl s3">E</text>
<text x="83.4" y="6.5" class="lbl s3" text-anchor="end">F</text>
<text x="194" y="108" class="num small s1" text-anchor="end">0.5 সেমি</text>
<text x="200" y="168" class="num" text-anchor="middle">BC = 400 সেমি</text>
</svg>
:::

**ক্ষেত্রফল** $=\dfrac12\times400\times0.5=100$ বর্গ সেমি।

**ধাপ ৩ — তিনটি উচ্চতা:**

- $A$ থেকে উচ্চতা $AD=0.5$ সেমি, যা $1$ সেমি-র কম।
- $BD=DC=200$ সেমি। পিথাগোরাসের উপপাদ্য থেকে $AB=AC=\sqrt{200^2+(0.5)^2}=\sqrt{40000.25}$ সেমি, যা $200$ সেমি-র বেশি।
- তাই $B$ ও $C$ থেকে উচ্চতা $BF=CE=\dfrac{200}{\sqrt{40000.25}}$ সেমি, যা $1$ সেমি-র কম।

অর্থাৎ তিনটি উচ্চতাই $1$ সেমি-র কম, অথচ ক্ষেত্রফল $100$ বর্গ সেমি।

**উত্তর:** হ্যাঁ, আছে। যেমন ভূমি $400$ সেমি ও উচ্চতা $0.5$ সেমি বিশিষ্ট সমদ্বিবাহু ত্রিভুজ।
:::

::: q ১০
সতেজ ও সজীব জমজ ভাই। তাদের দৌড়ানোর বেগ সমান এবং হাঁটার বেগও সমান। একদিন স্কুলে যেতে সতেজ অর্ধেক পথ হাঁটল আর বাকি অর্ধেক দৌড়াল। কিন্তু সজীব অর্ধেক সময় হাঁটল আর বাকি অর্ধেক সময় দৌড়াল। স্কুলে যেতে কি তাদের সমান সময় লাগবে?
:::
::: sol
**সহজ যুক্তি:** দৌড়ানোর বেগ হাঁটার বেগের চেয়ে বেশি। তাই সজীব সমান সময় হেঁটে ও দৌড়ে দৌড়ানোর সময়েই বেশি পথ যায়; অর্থাৎ সে অর্ধেকের বেশি পথ দৌড়ায়। সতেজ দৌড়ায় ঠিক অর্ধেক পথ। যে বেশি পথ দৌড়ায় তার সময় কম লাগে। এবার বীজগণিত দিয়ে দেখাই।

মনে করি, স্কুলের দূরত্ব $d$, হাঁটার বেগ $u$ এবং দৌড়ানোর বেগ $v$, যেখানে $v>u>0$।

**সতেজের সময় $T_1$:** সে $\dfrac d2$ পথ হাঁটে ও $\dfrac d2$ পথ দৌড়ায়।

$$T_1=\frac{d}{2u}+\frac{d}{2v}=\frac{d(u+v)}{2uv}$$

**সজীবের সময় $T_2$:** সে $\dfrac{T_2}{2}$ সময় হাঁটে ও $\dfrac{T_2}{2}$ সময় দৌড়ায়।

$$\frac{T_2}{2}\,u+\frac{T_2}{2}\,v=d \quad\Rightarrow\quad T_2=\frac{2d}{u+v}$$

**তুলনা:**

$$\begin{aligned}
T_1-T_2 &= \frac{d(u+v)}{2uv}-\frac{2d}{u+v} \\
&= \frac{d\left\{(u+v)^2-4uv\right\}}{2uv(u+v)} \\
&= \frac{d(v-u)^2}{2uv(u+v)} &&[(u+v)^2-4uv=(v-u)^2]
\end{aligned}$$

$d,u,v$ ধনাত্মক এবং $v\neq u$ বলে $(v-u)^2>0$। তাই $T_1-T_2>0$, অর্থাৎ $T_1>T_2$।

**সংখ্যা দিয়ে যাচাই:** ধরি $d=6$ কিমি, $u=4$ কিমি/ঘণ্টা, $v=12$ কিমি/ঘণ্টা।

- সতেজ: $\dfrac34+\dfrac3{12}=1$ ঘণ্টা $=60$ মিনিট।

- সজীব: $\dfrac{2\times6}{4+12}=\dfrac34$ ঘণ্টা $=45$ মিনিট।

::: fig চিত্র: ওপরের উদাহরণে দূরত্ব-সময় লেখচিত্র; প্রথম $22.5$ মিনিট দুজনের লেখ একই, এরপর সজীব দৌড়ানো শুরু করে
<svg viewBox="0 0 540 285" width="500" class="anim">
<line x1="60" y1="230" x2="60" y2="50" class="grid"/>
<text x="60" y="247" class="num small" text-anchor="middle">0</text>
<line x1="165" y1="230" x2="165" y2="50" class="grid"/>
<text x="165" y="247" class="num small" text-anchor="middle">15</text>
<line x1="270" y1="230" x2="270" y2="50" class="grid"/>
<text x="270" y="247" class="num small" text-anchor="middle">30</text>
<line x1="375" y1="230" x2="375" y2="50" class="grid"/>
<text x="375" y="247" class="num small" text-anchor="middle">45</text>
<line x1="480" y1="230" x2="480" y2="50" class="grid"/>
<text x="480" y="247" class="num small" text-anchor="middle">60</text>
<line x1="60" y1="230" x2="480" y2="230" class="grid"/>
<text x="50" y="234" class="num small" text-anchor="end">0</text>
<line x1="60" y1="200" x2="480" y2="200" class="grid"/>
<text x="50" y="204" class="num small" text-anchor="end">1</text>
<line x1="60" y1="170" x2="480" y2="170" class="grid"/>
<text x="50" y="174" class="num small" text-anchor="end">2</text>
<line x1="60" y1="140" x2="480" y2="140" class="grid"/>
<text x="50" y="144" class="num small" text-anchor="end">3</text>
<line x1="60" y1="110" x2="480" y2="110" class="grid"/>
<text x="50" y="114" class="num small" text-anchor="end">4</text>
<line x1="60" y1="80" x2="480" y2="80" class="grid"/>
<text x="50" y="84" class="num small" text-anchor="end">5</text>
<line x1="60" y1="50" x2="480" y2="50" class="grid"/>
<text x="50" y="54" class="num small" text-anchor="end">6</text>
<line x1="60" y1="230" x2="510" y2="230" class="axis arrow"/>
<line x1="60" y1="230" x2="60" y2="28" class="axis arrow"/>
<text x="285" y="272" class="bn" text-anchor="middle">সময় (মিনিট)</text>
<text x="60" y="18" class="bn" text-anchor="middle">দূরত্ব (কিমি)</text>
<polyline points="60,230 375,140 480,50" pathLength="1" class="draw sA thick s1"/>
<polyline points="217.5,185 375,50" pathLength="1" class="draw sB thick s2"/>
<circle cx="375" cy="140" r="3" class="dot s1"/>
<circle cx="480" cy="50" r="3" class="dot s1"/>
<circle cx="217.5" cy="185" r="3" class="dot s2"/>
<circle cx="375" cy="50" r="3" class="dot s2"/>
<text x="452" y="130" class="bn b tA s1" text-anchor="start">সতেজ</text>
<text x="270" y="112" class="bn b tB s2" text-anchor="end">সজীব</text>
</svg>
:::

**উত্তর:** না, সমান সময় লাগবে না। সজীবের কম সময় লাগবে, অর্থাৎ সতেজের $\dfrac{d(v-u)^2}{2uv(u+v)}$ পরিমাণ সময় বেশি লাগবে। (হাঁটা ও দৌড়ানোর বেগ সমান হলেই কেবল সময় সমান হতো।)
:::
