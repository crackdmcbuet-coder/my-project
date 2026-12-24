### দুই বিন্দু, ছেদবিন্দু ও দূরত্ব একসঙ্গে

::: example উদাহরণ ২৪
$A(-1,3)$ ও $B(5,15)$ বিন্দুর সংযোগ রেখা $x$ ও $y$ অক্ষকে যথাক্রমে $P$ ও $Q$ বিন্দুতে ছেদ করে। $PQ$ রেখার সমীকরণ এবং $PQ$ এর দৈর্ঘ্য নির্ণয় করো।

::: sol
**ধাপ ১: $AB$ এর সমীকরণ**
$$\begin{aligned}
\frac{y-3}{x-(-1)}&=\frac{3-15}{-1-5}=\frac{-12}{-6}=2 \\
y-3&=2(x+1) \\
y&=2x+5 \qquad\cdots(1)
\end{aligned}$$

**ধাপ ২: $P$ ও $Q$**

- $y=0$ হলে $2x=-5$, $x=-\dfrac52$। $\therefore P\left(-\dfrac52,0\right)$
- $x=0$ হলে $y=5$। $\therefore Q(0,5)$

::: fig চিত্র: $A$, $B$, $P$, $Q$ একই রেখায় (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="0 0 341 409" width="310" class="anim">
<path d="M26 26V383M43 26V383M60 26V383M77 26V383M94 26V383M111 26V383M128 26V383M145 26V383M162 26V383M179 26V383M196 26V383M213 26V383M230 26V383M247 26V383M264 26V383M281 26V383M298 26V383M315 26V383M26 383H315M26 366H315M26 349H315M26 332H315M26 315H315M26 298H315M26 281H315M26 264H315M26 247H315M26 230H315M26 213H315M26 196H315M26 179H315M26 162H315M26 145H315M26 128H315M26 111H315M26 94H315M26 77H315M26 60H315M26 43H315M26 26H315" class="grid"/>
<line x1="18" y1="315" x2="323" y2="315" class="axis arrow2"/>
<line x1="179" y1="391" x2="179" y2="18" class="axis arrow2"/>
<text x="333" y="320" class="lbl" text-anchor="middle">X</text>
<text x="8" y="320" class="lbl" text-anchor="middle">X′</text>
<text x="179" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="179" y="403" class="lbl" text-anchor="middle">Y′</text>
<text x="213" y="328" class="num small" text-anchor="middle">2</text>
<text x="247" y="328" class="num small" text-anchor="middle">4</text>
<text x="281" y="328" class="num small" text-anchor="middle">6</text>
<text x="111" y="328" class="num small" text-anchor="middle">−4</text>
<text x="174" y="285" class="num small" text-anchor="end">2</text>
<text x="174" y="217" class="num small" text-anchor="end">6</text>
<text x="174" y="183" class="num small" text-anchor="end">8</text>
<text x="174" y="149" class="num small" text-anchor="end">10</text>
<text x="174" y="115" class="num small" text-anchor="end">12</text>
<text x="174" y="81" class="num small" text-anchor="end">14</text>
<text x="174" y="353" class="num small" text-anchor="end">−2</text>
<text x="195" y="329" class="lbl" text-anchor="end">O</text>
<circle cx="162" cy="264" r="3.2" class="dot s1"/>
<text x="155" y="262" class="num b s1" text-anchor="end">A(−1, 3)</text>
<circle cx="264" cy="60" r="3.2" class="dot s1"/>
<text x="256" y="58" class="num b s1" text-anchor="end">B(5, 15)</text>
<line x1="105.9" y1="376.2" x2="277.6" y2="32.8" pathLength="1" class="draw s2 hl"/>
<text x="244.1" y="129.8" class="num tB s2" text-anchor="start">y = 2x + 5</text>
<circle cx="136.5" cy="315" r="3.2" class="dot s3"/>
<text x="130.5" y="307" class="num b tA s3" text-anchor="end">P(−5/2, 0)</text>
<circle cx="179" cy="230" r="3.2" class="dot s3"/>
<text x="188" y="238" class="num b tA s3" text-anchor="start">Q(0, 5)</text>
<line x1="136.5" y1="315" x2="179" y2="230" pathLength="1" class="draw s4 thick sA"/>
</svg>
:::

**ধাপ ৩: $PQ$ এর সমীকরণ**
$$\begin{aligned}
\frac{y-0}{x+\frac52}&=\frac{0-5}{-\frac52-0}=2 \\
y&=2\left(x+\frac52\right) \\
y&=2x+5
\end{aligned}$$

**ধাপ ৪: $PQ$ এর দৈর্ঘ্য**
$$\begin{aligned}
PQ&=\sqrt{\left(-\frac52-0\right)^2+(0-5)^2} \\
&=\sqrt{\frac{25}4+25}=\sqrt{\frac{125}4} \\
&=\frac{5\sqrt5}2 \text{ একক}
\end{aligned}$$

**উত্তর:** সমীকরণ $y=2x+5$, দৈর্ঘ্য $\dfrac{5\sqrt5}2$ একক
:::
:::

::: tip ধাপ ৩ আসলে লাগে না
$P$ ও $Q$ তো $AB$ রেখারই দুটি বিন্দু। দুটি বিন্দু দিয়ে একটিমাত্র সরলরেখা যায়, তাই $AB$ ও $PQ$ একই রেখা, সমীকরণও একই। উপরের হিসাবটি সেটাই মিলিয়ে দেখাল।
:::

### দুটি রেখা একসঙ্গে

::: concept ছেদবিন্দু মানে সহসমীকরণের সমাধান
ছেদবিন্দু দুটি রেখারই উপরে থাকে, তাই সেটি **দুটি সমীকরণই** সিদ্ধ করে। অর্থাৎ সমীকরণ দুটি একসঙ্গে সমাধান করলেই ছেদবিন্দু পাওয়া যায়।
:::

::: example দুই রেখার ছেদবিন্দু
$y=x+1$ ও $y=-x+5$ রেখা দুটির ছেদবিন্দু নির্ণয় করো।

::: sol
ছেদবিন্দুতে দুটি $y$ সমান।
$$\begin{aligned}
x+1&=-x+5 \\
2x&=4 \\
x&=2
\end{aligned}$$
তাহলে $y=2+1=3$। দ্বিতীয় সমীকরণে $-2+5=3$, মিলেছে।

::: fig চিত্র: $y=x+1$ ও $y=-x+5$ এর ছেদবিন্দু $(2,3)$
<svg viewBox="0 0 340 276" width="340" class="anim">
<path d="M26 26V250M58 26V250M90 26V250M122 26V250M154 26V250M186 26V250M218 26V250M250 26V250M282 26V250M314 26V250M26 250H314M26 218H314M26 186H314M26 154H314M26 122H314M26 90H314M26 58H314M26 26H314" class="grid"/>
<line x1="18" y1="218" x2="322" y2="218" class="axis arrow2"/>
<line x1="90" y1="258" x2="90" y2="18" class="axis arrow2"/>
<text x="332" y="223" class="lbl" text-anchor="middle">X</text>
<text x="8" y="223" class="lbl" text-anchor="middle">X′</text>
<text x="90" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="90" y="270" class="lbl" text-anchor="middle">Y′</text>
<text x="122" y="231" class="num small" text-anchor="middle">1</text>
<text x="154" y="231" class="num small" text-anchor="middle">2</text>
<text x="186" y="231" class="num small" text-anchor="middle">3</text>
<text x="218" y="231" class="num small" text-anchor="middle">4</text>
<text x="250" y="231" class="num small" text-anchor="middle">5</text>
<text x="85" y="190" class="num small" text-anchor="end">1</text>
<text x="85" y="158" class="num small" text-anchor="end">2</text>
<text x="85" y="126" class="num small" text-anchor="end">3</text>
<text x="85" y="94" class="num small" text-anchor="end">4</text>
<text x="84" y="233" class="lbl" text-anchor="end">O</text>
<line x1="32.4" y1="243.6" x2="237.2" y2="38.8" pathLength="1" class="draw s1 sA"/>
<text x="242.2" y="46.8" class="num tA s1" text-anchor="start">y = x + 1</text>
<line x1="67.6" y1="35.6" x2="272.4" y2="240.4" pathLength="1" class="draw s2 hl"/>
<text x="244" y="196" class="num tB s2" text-anchor="start">y = −x + 5</text>
<line x1="154" y1="122" x2="154" y2="218" class="dash sG s3"/>
<line x1="154" y1="122" x2="90" y2="122" class="dash sG s3"/>
<circle cx="154" cy="122" r="3.2" class="dot s4"/>
<text x="165" y="127" class="num b s4" text-anchor="start">(2, 3)</text>
</svg>
:::

**উত্তর:** $(2,3)$
:::
:::

::: compare $y=m_1x+c_1$ ও $y=m_2x+c_2$ রেখা দুটির সম্পর্ক
| শর্ত | রেখা দুটি | সাধারণ বিন্দু |
|---|---|---|
| $m_1\neq m_2$ | পরস্পরকে ছেদ করে | একটি |
| $m_1=m_2,\ c_1\neq c_2$ | সমান্তরাল | নেই |
| $m_1=m_2,\ c_1=c_2$ | একই রেখা | অসংখ্য |
:::

### সৃজনশীল ধাঁচের উদাহরণ

::: example উদাহরণ ২৫
$A(3,4)$, $B(-4,2)$, $C(6,-1)$ ও $D(k,3)$ বিন্দু চারটি ঘড়ির কাঁটার বিপরীত দিকে আবর্তিত।

(ক) দেখাও যে, $A$ ও $B$ বিন্দুর সংযোগ রেখা $x$ অক্ষের সঙ্গে সূক্ষ্মকোণ উৎপন্ন করে।

(খ) $P(x,y)$ বিন্দুটি $A$ ও $B$ থেকে সমদূরবর্তী হলে দেখাও যে, $14x+4y=5$।

(গ) $ABCD$ চতুর্ভুজের ক্ষেত্রফল $\triangle ABC$ এর ক্ষেত্রফলের তিনগুণ হলে $k$ এর মান নির্ণয় করো।

::: sol
**(ক)** $AB$ রেখার ঢাল
$$m=\frac{2-4}{-4-3}=\frac{-2}{-7}=\frac27>0$$
রেখাটি $x$ অক্ষের ধনাত্মক দিকের সঙ্গে $\theta$ কোণ করলে $\tan\theta=\dfrac27>0$। তাই $\theta$ সূক্ষ্মকোণ। **(দেখানো হলো)**

**(খ)** সমদূরবর্তী বলে $PA=PB$, অতএব $PA^2=PB^2$।
$$\begin{aligned}
(x-3)^2+(y-4)^2&=(x+4)^2+(y-2)^2 \\
x^2-6x+9+y^2-8y+16&=x^2+8x+16+y^2-4y+4 \\
-6x-8y+25&=8x-4y+20 \\
-6x-8x-8y+4y&=20-25 \\
-14x-4y&=-5 \\
14x+4y&=5
\end{aligned}$$
**(দেখানো হলো)**

::: fig চিত্র: $14x+4y=5$ রেখার প্রতিটি বিন্দু $A$ ও $B$ থেকে সমান দূরে
<svg viewBox="0 0 371 313" width="350" class="anim">
<path d="M26 26V287M55 26V287M84 26V287M113 26V287M142 26V287M171 26V287M200 26V287M229 26V287M258 26V287M287 26V287M316 26V287M345 26V287M26 287H345M26 258H345M26 229H345M26 200H345M26 171H345M26 142H345M26 113H345M26 84H345M26 55H345M26 26H345" class="grid"/>
<line x1="18" y1="229" x2="353" y2="229" class="axis arrow2"/>
<line x1="200" y1="295" x2="200" y2="18" class="axis arrow2"/>
<text x="363" y="234" class="lbl" text-anchor="middle">X</text>
<text x="8" y="234" class="lbl" text-anchor="middle">X′</text>
<text x="200" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="200" y="307" class="lbl" text-anchor="middle">Y′</text>
<text x="258" y="242" class="num small" text-anchor="middle">2</text>
<text x="316" y="242" class="num small" text-anchor="middle">4</text>
<text x="142" y="242" class="num small" text-anchor="middle">−2</text>
<text x="84" y="242" class="num small" text-anchor="middle">−4</text>
<text x="195" y="117" class="num small" text-anchor="end">4</text>
<text x="195" y="59" class="num small" text-anchor="end">6</text>
<text x="194" y="244" class="lbl" text-anchor="end">O</text>
<line x1="84" y1="171" x2="287" y2="113" pathLength="1" class="draw s1 "/>
<circle cx="287" cy="113" r="3.2" class="dot s1"/>
<circle cx="84" cy="171" r="3.2" class="dot s1"/>
<text x="295" y="107" class="num b s1" text-anchor="start">A(3, 4)</text>
<text x="84" y="191" class="num b s1" text-anchor="middle">B(−4, 2)</text>
<line x1="224.4" y1="278.3" x2="154" y2="31.8" pathLength="1" class="draw s2 hl"/>
<text x="147.7" y="41.6" class="num tB s2" text-anchor="end">14x + 4y = 5</text>
<path d="M196.1 139L193.1 128.4L182.5 131.4" class="thin s2"/>
<circle cx="164.8" cy="69.5" r="3.2" class="dot s3"/>
<text x="154.8" y="71.5" class="lbl s3" text-anchor="end">P(x, y)</text>
<line x1="164.8" y1="69.5" x2="287" y2="113" class="dash sA s4"/>
<line x1="164.8" y1="69.5" x2="84" y2="171" class="dash sA s4"/>
</svg>
:::

**(গ)** বিন্দুগুলো ঘড়ির কাঁটার বিপরীত দিকে সাজানো, তাই সরাসরি স্থানাঙ্ক বসাই।
$$\begin{aligned}
\triangle ABC&=\frac12\begin{vmatrix}3&-4&6&3\\4&2&-1&4\end{vmatrix} \\
&=\frac12\{(6+4+24)-(-16+12-3)\} \\
&=\frac12(34+7)=\frac{41}2 \text{ বর্গ একক}
\end{aligned}$$
$$\begin{aligned}
ABCD&=\frac12\begin{vmatrix}3&-4&6&k&3\\4&2&-1&3&4\end{vmatrix} \\
&=\frac12\{(6+4+18+4k)-(-16+12-k+9)\} \\
&=\frac12\{(28+4k)-(5-k)\} \\
&=\frac12(23+5k) \text{ বর্গ একক}
\end{aligned}$$
শর্তমতে,
$$\begin{aligned}
\frac12(23+5k)&=3\times\frac{41}2 \\
23+5k&=123 \\
5k&=100 \\
k&=20
\end{aligned}$$

::: fig চিত্র: $k=20$ হলে চতুর্ভুজ $ABCD$
<svg viewBox="0 0 545 205" width="500" class="anim">
<path d="M26 26V179M43 26V179M60 26V179M77 26V179M94 26V179M111 26V179M128 26V179M145 26V179M162 26V179M179 26V179M196 26V179M213 26V179M230 26V179M247 26V179M264 26V179M281 26V179M298 26V179M315 26V179M332 26V179M349 26V179M366 26V179M383 26V179M400 26V179M417 26V179M434 26V179M451 26V179M468 26V179M485 26V179M502 26V179M519 26V179M26 179H519M26 162H519M26 145H519M26 128H519M26 111H519M26 94H519M26 77H519M26 60H519M26 43H519M26 26H519" class="grid"/>
<line x1="18" y1="128" x2="527" y2="128" class="axis arrow2"/>
<line x1="162" y1="187" x2="162" y2="18" class="axis arrow2"/>
<text x="537" y="133" class="lbl" text-anchor="middle">X</text>
<text x="8" y="133" class="lbl" text-anchor="middle">X′</text>
<text x="162" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="162" y="199" class="lbl" text-anchor="middle">Y′</text>
<text x="332" y="141" class="num small" text-anchor="middle">10</text>
<text x="417" y="141" class="num small" text-anchor="middle">15</text>
<text x="502" y="141" class="num small" text-anchor="middle">20</text>
<text x="157" y="166" class="num small" text-anchor="end">−2</text>
<text x="157" y="142" class="lbl" text-anchor="end">O</text>
<polygon points="213,60 94,94 264,145" class="fillA nostroke s2"/>
<polygon points="213,60 264,145 502,77" class="fillB nostroke s4"/>
<line x1="26" y1="128" x2="519" y2="128" class="axis"/>
<line x1="162" y1="179" x2="162" y2="26" class="axis"/>
<line x1="213" y1="60" x2="94" y2="94" pathLength="1" class="draw s2 "/>
<line x1="94" y1="94" x2="264" y2="145" pathLength="1" class="draw s2 "/>
<line x1="213" y1="60" x2="264" y2="145" class="dash sA s2"/>
<line x1="264" y1="145" x2="502" y2="77" pathLength="1" class="draw s4 hl"/>
<line x1="502" y1="77" x2="213" y2="60" pathLength="1" class="draw s4 hl"/>
<circle cx="213" cy="60" r="3.2" class="dot s1"/>
<text x="219" y="52" class="num b s1" text-anchor="start">A(3, 4)</text>
<circle cx="94" cy="94" r="3.2" class="dot s1"/>
<text x="86" y="99" class="num b s1" text-anchor="end">B(−4, 2)</text>
<circle cx="264" cy="145" r="3.2" class="dot s1"/>
<text x="268" y="164" class="num b s1" text-anchor="middle">C(6, −1)</text>
<circle cx="502" cy="77" r="3.2" class="dot s3"/>
<text x="496" y="65" class="num b s3" text-anchor="middle">D(20, 3)</text>
<text x="194.9" y="103.1" class="num tA s2" text-anchor="middle">41/2</text>
<text x="326.9" y="99" class="num tB s4" text-anchor="middle">41</text>
</svg>
:::

**যাচাই:** $k=20$ হলে $ABCD=\dfrac12(23+100)=\dfrac{123}2$, আর $3\times\dfrac{41}2=\dfrac{123}2$।

**উত্তর:** (গ) $k=20$
:::
:::

::: tip (খ) এর রেখাটি আসলে কী?
$A$ ও $B$ থেকে সমদূরবর্তী সব বিন্দু মিলে $AB$ এর **লম্বদ্বিখণ্ডক**। মিলিয়ে দেখো: $AB$ এর মধ্যবিন্দু $\left(-\dfrac12,3\right)$, আর $14\left(-\dfrac12\right)+4\cdot3=-7+12=5$।
:::

::: summary
- **দূরত্ব:** $P(x_1,y_1)$ ও $Q(x_2,y_2)$ হলে $PQ=\sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$; মূলবিন্দু থেকে $(x,y)$ এর দূরত্ব $\sqrt{x^2+y^2}$
- **ত্রিভুজের ক্ষেত্রফল (বাহু দিয়ে):** $\sqrt{s(s-a)(s-b)(s-c)}$, যেখানে $s=\dfrac{a+b+c}2$
- **ত্রিভুজের ক্ষেত্রফল (স্থানাঙ্ক দিয়ে):** $\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}$, শীর্ষগুলো ঘড়ির কাঁটার বিপরীত ক্রমে
- **চতুর্ভুজ ও বহুভুজ:** একই নিয়ম; শীর্ষগুলো ক্রমে লিখে শেষে প্রথমটি আবার লেখো
- **ঢাল:** $m=\dfrac{y_2-y_1}{x_2-x_1}=\tan\theta$, যেখানে $x_1\neq x_2$
- **ঢালের চিহ্ন:** $m>0$ হলে $\theta$ সূক্ষ্মকোণ, $m<0$ হলে স্থূলকোণ, $m=0$ হলে রেখা $x$ অক্ষের সমান্তরাল; খাড়া রেখার ঢাল নেই
- **সমান্তরাল:** খাড়া নয় এমন দুটি ভিন্ন রেখা সমান্তরাল হবে যদি তাদের ঢাল সমান হয়
- **সমরেখ:** $A$, $B$, $C$ সমরেখ হবে যদি $AB$ ও $BC$ এর ঢাল সমান হয়, অথবা $\triangle ABC$ এর ক্ষেত্রফল $0$ হয়
- **ঢাল-বিন্দু সূত্র:** $y-y_1=m(x-x_1)$
- **দুই বিন্দু সূত্র:** $\dfrac{y-y_1}{x-x_1}=\dfrac{y_1-y_2}{x_1-x_2}$, যেখানে $x_1\neq x_2$
- **ঢাল-ছেদক রূপ:** $y=mx+c$; $m$ ঢাল, $c$ হলো $y$ ছেদক; $c=0$ হলে রেখা মূলবিন্দুগামী
- **ছেদবিন্দু:** $x$ অক্ষে $y=0$ বসাও, $y$ অক্ষে $x=0$ বসাও
- **অক্ষের সমান্তরাল:** $x=a$ রেখা $y$ অক্ষের, $y=b$ রেখা $x$ অক্ষের সমান্তরাল
- **দুই অক্ষ:** $x$ অক্ষ $y=0$; $y$ অক্ষ $x=0$
:::
