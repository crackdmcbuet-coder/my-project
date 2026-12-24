### সংজ্ঞা থেকে সরাসরি মান

৮.৪ এর (খ) অংশে প্রমিত অবস্থানে $\theta$ কোণের প্রান্তিক রশ্মির ওপর $P(x,y)$ ও $OP=r>0$ নিয়ে ছয়টি অনুপাতের সংজ্ঞা দেওয়া হয়েছে, আর দেখানো হয়েছে যে মানগুলো $P$ এর অবস্থানের ওপর নির্ভর করে না। (পাঠ্যবই এখানে সেই সংজ্ঞাই আরেকবার লেখে, রশ্মিটির নাম দেয় $OZ$।) এই অংশের বাকি সব ফল ওই এক সংজ্ঞা থেকেই আসবে। আগে একটি উদাহরণে চিহ্নসহ হিসাবটি ঝালিয়ে নাও।

::: example অতিরিক্ত উদাহরণ: বিন্দু থেকে ছয়টি অনুপাত
প্রমিত অবস্থানে $\theta$ কোণের প্রান্তিক রশ্মির ওপর একটি বিন্দু $P(-8,-15)$। $\theta$ এর সব ত্রিকোণমিতিক অনুপাত নির্ণয় করো।

::: sol
::: fig চিত্র: $P(-8,-15)$ তৃতীয় চতুর্ভাগে
<svg viewBox="0 0 275 218" width="265" class="anim">
<line x1="75" y1="60" x2="255" y2="60" class="axis arrow"/>
<line x1="185" y1="210" x2="185" y2="15" class="axis arrow"/>
<text x="267" y="65" class="lbl" text-anchor="middle">X</text>
<text x="197" y="23" class="lbl" text-anchor="middle">Y</text>
<text x="197" y="77" class="lbl" text-anchor="middle">O</text>
<line x1="185" y1="60" x2="112" y2="197" class="arrow sA s1"/>
<circle cx="121" cy="180" r="3" class="dot s1"/>
<text x="112" y="182" class="num s1" text-anchor="end">P(−8, −15)</text>
<path d="M 205 60 A 20 20 0 1 0 175.6 77.7" pathLength="1" class="arc draw s3"/>
<text x="210" y="42" class="lbl s3" text-anchor="middle">θ</text>
<line x1="121" y1="180" x2="121" y2="60" class="dash hl s2"/>
<path d="M 130 60 v 9 h -9" class="thin s2"/>
<text x="114" y="122" class="num tB s2" text-anchor="end">15</text>
<text x="153" y="53" class="num tB s2" text-anchor="middle">8</text>
<text x="152" y="148" class="num tA s3" text-anchor="start">17</text>
<text x="119" y="53" class="lbl s2" text-anchor="middle">M</text>
</svg>
:::

এখানে $x=-8,\ y=-15$। প্রথমে $r$ বের করি:

$$r=\sqrt{(-8)^2+(-15)^2}=\sqrt{64+225}=\sqrt{289}=17$$

সংজ্ঞায় মান বসিয়ে,

$$\begin{aligned}
\sin\theta&=\frac yr=-\frac{15}{17} & \operatorname{cosec}\theta&=\frac ry=-\frac{17}{15}\\[9pt]
\cos\theta&=\frac xr=-\frac{8}{17} & \sec\theta&=\frac rx=-\frac{17}{8}\\[9pt]
\tan\theta&=\frac yx=\frac{-15}{-8}=\frac{15}{8} & \cot\theta&=\frac xy=\frac{-8}{-15}=\frac{8}{15}
\end{aligned}$$

**যাচাই:** $P$ তৃতীয় চতুর্ভাগে, সেখানে শুধু $\tan$ ও $\cot$ ধনাত্মক — মিলে গেছে।

**উত্তর:** $\sin\theta=-\dfrac{15}{17},\ \cos\theta=-\dfrac8{17},\ \tan\theta=\dfrac{15}8,\ \cot\theta=\dfrac8{15},\ \sec\theta=-\dfrac{17}8,\ \operatorname{cosec}\theta=-\dfrac{17}{15}$
:::
:::

### $0^\circ$ ও $90^\circ$ কোণের অনুপাত

::: fig চিত্র: $0^\circ$ তে রশ্মি $OX$ বরাবর, $90^\circ$ তে $OY$ বরাবর
<svg viewBox="0 0 470 205" width="460" class="anim">
<line x1="30" y1="170" x2="195" y2="170" class="axis arrow"/>
<line x1="55" y1="192" x2="55" y2="30" class="axis arrow"/>
<text x="207" y="175" class="lbl" text-anchor="middle">X</text>
<text x="67" y="38" class="lbl" text-anchor="middle">Y</text>
<text x="44" y="186" class="lbl" text-anchor="middle">O</text>
<line x1="55" y1="170" x2="165" y2="170" class="hl thick s1"/>
<circle cx="145" cy="170" r="3" class="dot s1"/>
<text x="145" y="156" class="num s1" text-anchor="middle">P(x, 0)</text>
<text x="100" y="190" class="lbl tB s1" text-anchor="middle">r = x</text>
<text x="125" y="60" class="num b tA s1" text-anchor="middle">θ = 0°</text>
<line x1="290" y1="170" x2="440" y2="170" class="axis arrow"/>
<line x1="315" y1="192" x2="315" y2="30" class="axis arrow"/>
<text x="452" y="175" class="lbl" text-anchor="middle">X</text>
<text x="327" y="38" class="lbl" text-anchor="middle">Y</text>
<text x="304" y="186" class="lbl" text-anchor="middle">O</text>
<line x1="315" y1="170" x2="315" y2="60" class="hl thick s2"/>
<circle cx="315" cy="80" r="3" class="dot s2"/>
<text x="326" y="84" class="num s2" text-anchor="start">P(0, y)</text>
<text x="306" y="125" class="lbl tB s2" text-anchor="end">r = y</text>
<path d="M 345 170 A 30 30 0 0 0 315 140" pathLength="1" class="arc draw s2"/>
<text x="385" y="140" class="num b tA s2" text-anchor="middle">θ = 90°</text>
</svg>
:::

**$\theta=0^\circ$:** রশ্মি $OX$ এর ওপর, তাই $P(x,0)$ এবং $r=OP=x$।

$$\sin0^\circ=\frac yr=\frac0r=0,\qquad \cos0^\circ=\frac xr=\frac xx=1$$

**$\theta=90^\circ$:** রশ্মি $OY$ এর ওপর, তাই $P(0,y)$ এবং $r=OP=y$।

$$\sin90^\circ=\frac yr=\frac yy=1,\qquad \cos90^\circ=\frac xr=\frac0r=0$$

::: example অতিরিক্ত উদাহরণ: অক্ষের ওপরের আরেকটি কোণ
সংজ্ঞা ব্যবহার করে $180^\circ$ কোণের ছয়টি অনুপাত নির্ণয় করো।

::: sol
$180^\circ$ কোণের প্রান্তিক রশ্মি $OX'$ বরাবর। মান $P$ এর অবস্থানের ওপর নির্ভর করে না, তাই সুবিধার জন্য $P(-1,0)$ নিই। তখন $x=-1,\ y=0,\ r=1$।

$$\begin{aligned}
\sin180^\circ&=\frac01=0\\[9pt]
\cos180^\circ&=\frac{-1}{1}=-1\\[9pt]
\tan180^\circ&=\frac{0}{-1}=0\\[9pt]
\sec180^\circ&=\frac{1}{-1}=-1
\end{aligned}$$

$\operatorname{cosec}180^\circ$ ও $\cot180^\circ$ এ হর $y=0$, তাই এ দুটি সংজ্ঞায়িত নয়।

**উত্তর:** $\sin180^\circ=0,\ \cos180^\circ=-1,\ \tan180^\circ=0,\ \sec180^\circ=-1$; $\operatorname{cosec}180^\circ$ ও $\cot180^\circ$ অসংজ্ঞায়িত
:::
:::

### অনুপাতের পাঁচটি ধর্ম

সংজ্ঞা থেকেই নিচের ধর্মগুলো আসে, এবং এগুলো **যেকোনো** $\theta$ কোণের জন্য সত্য।

::: formula ধর্ম ১
$$\sin^2\theta+\cos^2\theta=1$$
:::

এটি ৮.৪ এর অভেদ (i); সেখানে $x^2+y^2=r^2$ থেকে প্রমাণ করা হয়েছে। $x$ বা $y$ ঋণাত্মক হলেও বর্গ ঋণাত্মক হয় না, তাই ধর্মটি সব চতুর্ভাগেই খাটে।

::: formula ধর্ম ২
$$\tan\theta=\frac{\sin\theta}{\cos\theta},\quad \cot\theta=\frac{\cos\theta}{\sin\theta},\quad \sec\theta=\frac1{\cos\theta},\quad \operatorname{cosec}\theta=\frac1{\sin\theta}$$
যেখানে অনুপাতগুলো সংজ্ঞায়িত, অর্থাৎ হর শূন্য নয়।
:::

**কেন সত্য:** $x\neq0$ হলে

$$\frac{\sin\theta}{\cos\theta}=\frac{y/r}{x/r}=\frac yx=\tan\theta,\qquad \frac1{\cos\theta}=\frac{1}{x/r}=\frac rx=\sec\theta$$

একইভাবে $y\neq0$ হলে

$$\frac{\cos\theta}{\sin\theta}=\frac{x/r}{y/r}=\frac xy=\cot\theta,\qquad \frac1{\sin\theta}=\frac{1}{y/r}=\frac ry=\operatorname{cosec}\theta$$

::: example অতিরিক্ত উদাহরণ: দুটি জানলেই বাকি চারটি
$\sin\theta=-\dfrac{5}{13}$ এবং $\cos\theta=\dfrac{12}{13}$ হলে বাকি অনুপাতগুলো ও $\theta$ এর চতুর্ভাগ নির্ণয় করো।

::: sol
প্রথমে দেখি মান দুটি একসঙ্গে সম্ভব কি না: $\dfrac{25}{169}+\dfrac{144}{169}=\dfrac{169}{169}=1$, অর্থাৎ ধর্ম ১ মানে।

$$\begin{aligned}
\tan\theta&=\frac{\sin\theta}{\cos\theta}=-\frac5{13}\times\frac{13}{12}=-\frac5{12}\\[9pt]
\cot\theta&=\frac{\cos\theta}{\sin\theta}=\frac{12}{13}\times\left(-\frac{13}{5}\right)=-\frac{12}5\\[9pt]
\sec\theta&=\frac1{\cos\theta}=\frac{13}{12}\\[9pt]
\operatorname{cosec}\theta&=\frac1{\sin\theta}=-\frac{13}5
\end{aligned}$$

$\cos\theta>0$ মানে $x>0$ এবং $\sin\theta<0$ মানে $y<0$; তাই $\theta$ ৪র্থ চতুর্ভাগে।

**উত্তর:** $\tan\theta=-\dfrac5{12},\ \cot\theta=-\dfrac{12}5,\ \sec\theta=\dfrac{13}{12},\ \operatorname{cosec}\theta=-\dfrac{13}5$; ৪র্থ চতুর্ভাগ
:::
:::

::: formula ধর্ম ৩
$P(x,y)$ এর স্থানাঙ্কের চিহ্ন দেখেই অনুপাতের চিহ্ন জানা যায়:

| চতুর্ভাগ | I | II | III | IV |
|---|---|---|---|---|
| $(x,y)$ এর চিহ্ন | $(+,+)$ | $(-,+)$ | $(-,-)$ | $(+,-)$ |
| ধনাত্মক অনুপাত | সকল অনুপাত | $\sin,\ \operatorname{cosec}$ | $\tan,\ \cot$ | $\cos,\ \sec$ |
:::

এটি এই অংশের শুরুতে পাওয়া চিহ্নের নিয়মই; সংজ্ঞাগুলো $x,y,r$ দিয়ে লেখা বলে নিয়মটি যেকোনো কোণে খাটে।

::: formula ধর্ম ৪
$$\lvert\sin\theta\rvert\leq1,\qquad \lvert\cos\theta\rvert\leq1$$
অর্থাৎ $-1\leq\sin\theta\leq1$ এবং $-1\leq\cos\theta\leq1$।
:::

**প্রমাণ:** আমরা জানি, $\sin^2\theta+\cos^2\theta=1$। বাস্তব সংখ্যার বর্গ ঋণাত্মক হয় না, তাই $\cos^2\theta\geq0$ এবং $\sin^2\theta\geq0$।

$$\begin{aligned}
\sin^2\theta&=1-\cos^2\theta\leq1 &&\Rightarrow\ \lvert\sin\theta\rvert\leq1\\
\cos^2\theta&=1-\sin^2\theta\leq1 &&\Rightarrow\ \lvert\cos\theta\rvert\leq1\qquad\textbf{(প্রমাণিত)}
\end{aligned}$$

::: fig চিত্র: $P$ ঘুরলেও $\lvert x\rvert$ ও $\lvert y\rvert$ কখনো $r$ এর বেশি হয় না
<svg viewBox="0 0 560 295" width="500" class="anim">
<line x1="25" y1="150" x2="295" y2="150" class="axis arrow"/>
<line x1="160" y1="280" x2="160" y2="15" class="axis arrow"/>
<text x="307" y="155" class="lbl" text-anchor="middle">X</text>
<text x="172" y="23" class="lbl" text-anchor="middle">Y</text>
<text x="149" y="166" class="lbl" text-anchor="middle">O</text>
<circle cx="160" cy="150" r="105" class="thin"/>
<line x1="160" y1="150" x2="220.2" y2="64" class="sA thick"><animate attributeName="x2" dur="9s" repeatCount="indefinite" values="220.2;204.4;187.2;169.2;150.8;132.8;115.6;99.8;85.8;74;64.8;58.6;55.4;55.4;58.6;64.8;74;85.8;99.8;115.6;132.8;150.8;169.2;187.2;204.4;220.2;234.2;246;255.2;261.4;264.6;264.6;261.4;255.2;246;234.2;220.2"/><animate attributeName="y2" dur="9s" repeatCount="indefinite" values="64;54.8;48.6;45.4;45.4;48.6;54.8;64;75.8;89.8;105.6;122.8;140.8;159.2;177.2;194.4;210.2;224.2;236;245.2;251.4;254.6;254.6;251.4;245.2;236;224.2;210.2;194.4;177.2;159.2;140.8;122.8;105.6;89.8;75.8;64"/></line>
<line x1="220.2" y1="150" x2="220.2" y2="64" class="hl thick"><animate attributeName="x1" dur="9s" repeatCount="indefinite" values="220.2;204.4;187.2;169.2;150.8;132.8;115.6;99.8;85.8;74;64.8;58.6;55.4;55.4;58.6;64.8;74;85.8;99.8;115.6;132.8;150.8;169.2;187.2;204.4;220.2;234.2;246;255.2;261.4;264.6;264.6;261.4;255.2;246;234.2;220.2"/><animate attributeName="x2" dur="9s" repeatCount="indefinite" values="220.2;204.4;187.2;169.2;150.8;132.8;115.6;99.8;85.8;74;64.8;58.6;55.4;55.4;58.6;64.8;74;85.8;99.8;115.6;132.8;150.8;169.2;187.2;204.4;220.2;234.2;246;255.2;261.4;264.6;264.6;261.4;255.2;246;234.2;220.2"/><animate attributeName="y2" dur="9s" repeatCount="indefinite" values="64;54.8;48.6;45.4;45.4;48.6;54.8;64;75.8;89.8;105.6;122.8;140.8;159.2;177.2;194.4;210.2;224.2;236;245.2;251.4;254.6;254.6;251.4;245.2;236;224.2;210.2;194.4;177.2;159.2;140.8;122.8;105.6;89.8;75.8;64"/></line>
<line x1="160" y1="150" x2="220.2" y2="150" class="sC thick"><animate attributeName="x2" dur="9s" repeatCount="indefinite" values="220.2;204.4;187.2;169.2;150.8;132.8;115.6;99.8;85.8;74;64.8;58.6;55.4;55.4;58.6;64.8;74;85.8;99.8;115.6;132.8;150.8;169.2;187.2;204.4;220.2;234.2;246;255.2;261.4;264.6;264.6;261.4;255.2;246;234.2;220.2"/></line>
<circle cx="220.2" cy="64" r="4" class="dot"><animate attributeName="cx" dur="9s" repeatCount="indefinite" values="220.2;204.4;187.2;169.2;150.8;132.8;115.6;99.8;85.8;74;64.8;58.6;55.4;55.4;58.6;64.8;74;85.8;99.8;115.6;132.8;150.8;169.2;187.2;204.4;220.2;234.2;246;255.2;261.4;264.6;264.6;261.4;255.2;246;234.2;220.2"/><animate attributeName="cy" dur="9s" repeatCount="indefinite" values="64;54.8;48.6;45.4;45.4;48.6;54.8;64;75.8;89.8;105.6;122.8;140.8;159.2;177.2;194.4;210.2;224.2;236;245.2;251.4;254.6;254.6;251.4;245.2;236;224.2;210.2;194.4;177.2;159.2;140.8;122.8;105.6;89.8;75.8;64"/></circle>
<text x="234.2" y="58" class="lbl" text-anchor="middle">P<animate attributeName="x" dur="9s" repeatCount="indefinite" values="228.8;210.7;191.1;170.5;149.5;128.9;109.3;91.2;75.1;61.7;51.2;44.1;40.5;40.5;44.1;51.2;61.7;75.1;91.2;109.3;128.9;149.5;170.5;191.1;210.7;228.8;244.9;258.3;268.8;275.9;279.5;279.5;275.9;268.8;258.3;244.9;228.8"/><animate attributeName="y" dur="9s" repeatCount="indefinite" values="56.7;46.2;39.1;35.5;35.5;39.1;46.2;56.7;70.1;86.2;104.3;123.9;144.5;165.5;186.1;205.7;223.8;239.9;253.3;263.8;270.9;274.5;274.5;270.9;263.8;253.3;239.9;223.8;205.7;186.1;165.5;144.5;123.9;104.3;86.2;70.1;56.7"/></text>
<text x="270" y="167" class="num small" text-anchor="start">(r, 0)</text>
<text x="50" y="167" class="num small" text-anchor="end">(−r, 0)</text>
<text x="167" y="39" class="num small" text-anchor="start">(0, r)</text>
<text x="167" y="271" class="num small" text-anchor="start">(0, −r)</text>
<line x1="345" y1="85" x2="375" y2="85" class="sA thick"/>
<text x="383" y="90" class="bn" text-anchor="start">ব্যাসার্ধ OP = r</text>
<line x1="345" y1="115" x2="375" y2="115" class="hl thick"/>
<text x="383" y="120" class="bn" text-anchor="start">উল্লম্ব দৈর্ঘ্য |y| ≤ r</text>
<line x1="345" y1="145" x2="375" y2="145" class="sC thick"/>
<text x="383" y="150" class="bn" text-anchor="start">আনুভূমিক দৈর্ঘ্য |x| ≤ r</text>
</svg>
:::

::: example অতিরিক্ত উদাহরণ: মানটি কি সম্ভব?
কারণসহ বলো, কোনটি সম্ভব: (ক) $\sin\theta=\dfrac32$  (খ) $\sec\theta=\dfrac12$  (গ) $\tan\theta=5$  (ঘ) $\sin\theta=\dfrac12$ ও $\cos\theta=\dfrac12$ একসঙ্গে

::: sol
**(ক)** সম্ভব নয়; $\dfrac32>1$, অথচ $\lvert\sin\theta\rvert\leq1$।

**(খ)** সম্ভব নয়; $\sec\theta=\dfrac12$ হলে $\cos\theta=\dfrac1{\sec\theta}=2>1$ হতো।

**(গ)** সম্ভব; যেমন $P(1,5)$ নিলে $\tan\theta=\dfrac51=5$। $\tan\theta=\dfrac yx$ তে $r$ নেই, তাই এর মানে এমন কোনো সীমা নেই।

**(ঘ)** সম্ভব নয়; $\left(\dfrac12\right)^2+\left(\dfrac12\right)^2=\dfrac12\neq1$, যা ধর্ম ১ এর বিরোধী।

**উত্তর:** শুধু (গ) সম্ভব।
:::
:::

::: warn
ধর্ম ৪ শুধু $\sin$ ও $\cos$ এর জন্য। $\sec\theta$ ও $\operatorname{cosec}\theta$ তে ঘটে উল্টোটা: যেখানে সংজ্ঞায়িত, সেখানে $\lvert\sec\theta\rvert\geq1$ ও $\lvert \operatorname{cosec}\theta\rvert\geq1$, কারণ এরা $\cos\theta$ ও $\sin\theta$ এর গুণাত্মক বিপরীত।
:::

### ধর্ম ৫: আদর্শ কোণের মান

$0^\circ$ ও $90^\circ$ এর মান পেয়েছ। $30^\circ,45^\circ,60^\circ$ এর মান দুটি চেনা ত্রিভুজ থেকেই আসে।

::: fig চিত্র: সমদ্বিবাহু সমকোণী ত্রিভুজ থেকে $45^\circ$; সমবাহু ত্রিভুজের অর্ধেক থেকে $30^\circ$ ও $60^\circ$
<svg viewBox="0 0 410 200" width="400" class="anim">
<polygon points="30,170 140,170 140,60" class="fillA sA s1"/>
<path d="M 131 170 v -9 h 9" class="thin s1"/>
<path d="M 58 170 A 28 28 0 0 0 49.8 150.2" pathLength="1" class="arc draw s2"/>
<text x="75" y="163" class="num s2" text-anchor="middle">45°</text>
<path d="M 123 77 A 24 24 0 0 0 140 84" pathLength="1" class="arc draw s2"/>
<text x="127" y="102" class="num s2" text-anchor="middle">45°</text>
<text x="85" y="188" class="lbl s1" text-anchor="middle">a</text>
<text x="152" y="120" class="lbl s1" text-anchor="middle">a</text>
<text x="72" y="108" class="num tB s3" text-anchor="middle">√2 a</text>
<polygon points="230,170 380,170 305,40.1" class="fillC sC s4"/>
<line x1="305" y1="40.1" x2="305" y2="170" class="dash hl s5"/>
<path d="M 314 170 v -9 h -9" class="thin s5"/>
<path d="M 254 170 A 24 24 0 0 0 242 149.2" pathLength="1" class="arc draw s6"/>
<text x="266" y="156" class="num s6" text-anchor="middle">60°</text>
<path d="M 285 74.7 A 40 40 0 0 0 305 80.1" pathLength="1" class="arc draw s6"/>
<text x="291" y="97.1" class="num s6" text-anchor="middle">30°</text>
<text x="267" y="188" class="lbl s5" text-anchor="middle">a</text>
<text x="342" y="188" class="lbl s5" text-anchor="middle">a</text>
<text x="256" y="100.1" class="num s4" text-anchor="middle">2a</text>
<text x="356" y="100.1" class="num s4" text-anchor="middle">2a</text>
<text x="312" y="132" class="num tB s7" text-anchor="start">√3 a</text>
<text x="305" y="31.1" class="lbl s4" text-anchor="middle">P</text>
<text x="218" y="176" class="lbl s4" text-anchor="middle">O</text>
<text x="392" y="176" class="lbl s4" text-anchor="middle">R</text>
<text x="305" y="188" class="lbl s5" text-anchor="middle">M</text>
</svg>
:::

**$45^\circ$:** সমকোণসংলগ্ন দুই বাহু $a$ হলে অতিভুজ $\sqrt{a^2+a^2}=\sqrt2\,a$।

$$\sin45^\circ=\frac{a}{\sqrt2\,a}=\frac1{\sqrt2},\qquad \cos45^\circ=\frac{a}{\sqrt2\,a}=\frac1{\sqrt2},\qquad \tan45^\circ=\frac aa=1$$

**$60^\circ$ ও $30^\circ$:** $2a$ বাহুর সমবাহু $\triangle POR$ এ $PM\perp OR$ টানলে $OM=a$, $\angle POM=60^\circ$, $\angle OPM=30^\circ$ এবং $PM=\sqrt{(2a)^2-a^2}=\sqrt3\,a$।

$$\begin{aligned}
\sin60^\circ&=\frac{\sqrt3\,a}{2a}=\frac{\sqrt3}2 & \cos60^\circ&=\frac{a}{2a}=\frac12 & \tan60^\circ&=\frac{\sqrt3\,a}{a}=\sqrt3\\[9pt]
\sin30^\circ&=\frac{a}{2a}=\frac12 & \cos30^\circ&=\frac{\sqrt3\,a}{2a}=\frac{\sqrt3}2 & \tan30^\circ&=\frac{a}{\sqrt3\,a}=\frac1{\sqrt3}
\end{aligned}$$

::: formula আদর্শ কোণের মান
| $\theta$ | $0^\circ$ | $\dfrac\pi6=30^\circ$ | $\dfrac\pi4=45^\circ$ | $\dfrac\pi3=60^\circ$ | $\dfrac\pi2=90^\circ$ |
|---|---|---|---|---|---|
| $\sin\theta$ | $0$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $\dfrac{\sqrt3}2$ | $1$ |
| $\cos\theta$ | $1$ | $\dfrac{\sqrt3}2$ | $\dfrac1{\sqrt2}$ | $\dfrac12$ | $0$ |
| $\tan\theta$ | $0$ | $\dfrac1{\sqrt3}$ | $1$ | $\sqrt3$ | অসংজ্ঞায়িত |
:::

::: tip ছকটি নিজে বানিয়ে নাও
$\sin$ এর সারি: $0,1,2,3,4$ কে $4$ দিয়ে ভাগ করে বর্গমূল নাও —
$$\sqrt{\tfrac04}=0,\quad \sqrt{\tfrac14}=\tfrac12,\quad \sqrt{\tfrac24}=\tfrac1{\sqrt2},\quad \sqrt{\tfrac34}=\tfrac{\sqrt3}2,\quad \sqrt{\tfrac44}=1$$
$\cos$ এর সারি হলো $\sin$ এর সারি উল্টো দিক থেকে। আর $\tan$ পাবে $\sin$ কে $\cos$ দিয়ে ভাগ করে। $\cot,\sec,\operatorname{cosec}$ দরকার হলে ধর্ম ২ থেকে উল্টে নাও।
:::

::: example অতিরিক্ত উদাহরণ: ছক ব্যবহার
মান নির্ণয় করো: $2\sin\dfrac\pi6+\tan^2\dfrac\pi3-2\cos^2\dfrac\pi4+\sec\dfrac\pi3$

::: sol
ছক থেকে $\sin\dfrac\pi6=\dfrac12,\ \tan\dfrac\pi3=\sqrt3,\ \cos\dfrac\pi4=\dfrac1{\sqrt2}$ এবং $\sec\dfrac\pi3=\dfrac1{\cos\frac\pi3}=2$।

$$\begin{aligned}
\text{প্রদত্ত রাশি}&=2\cdot\frac12+\left(\sqrt3\right)^2-2\left(\frac1{\sqrt2}\right)^2+2\\[9pt]
&=1+3-2\cdot\frac12+2\\[6pt]
&=1+3-1+2\\
&=5
\end{aligned}$$

**উত্তর:** $5$
:::
:::

::: warn
$\tan^2\theta$ মানে $(\tan\theta)^2$, $\tan(\theta^2)$ নয়। আর $\sin(30^\circ+60^\circ)\neq\sin30^\circ+\sin60^\circ$: বামপক্ষ $\sin90^\circ=1$, কিন্তু ডানপক্ষ $\dfrac12+\dfrac{\sqrt3}2\approx1.37$।
:::
