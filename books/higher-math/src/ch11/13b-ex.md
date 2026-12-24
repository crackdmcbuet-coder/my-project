::: q ৬
$A(3,4)$, $B(-4,2)$, $C(6,-1)$ এবং $D(t,3)$ বিন্দু চারটি ঘড়ির কাঁটার বিপরীত দিকে আবর্তিত।

(ক) $(a,0)$, $(0,b)$ এবং $(1,1)$ বিন্দু তিনটি সমরেখ হলে দেখাও যে, $a+b=ab$

(খ) $ABCD$ চতুর্ভুজক্ষেত্রের ক্ষেত্রফল $\triangle ABC$ এর ক্ষেত্রফলের তিনগুণ হলে $t$ এর মান নির্ণয় করো।

(গ) $\triangle ABC$ এর যে অংশ চতুর্থ চতুর্ভাগে অবস্থান করে তার ক্ষেত্রফল নির্ণয় করো।
:::

::: sol
**(ক)** বিন্দু তিনটি সমরেখ হলে এদের দিয়ে গঠিত ত্রিভুজের ক্ষেত্রফল $0$।

$$\begin{aligned}
\frac12\begin{vmatrix}a&0&1&a\\0&b&1&0\end{vmatrix}&=0\\
\frac12\{(ab+0+0)-(0+b+a)\}&=0\\
ab-b-a&=0
\end{aligned}$$

$\therefore a+b=ab$ **(দেখানো হলো)**

**(খ)** বিন্দুগুলো ঘড়ির কাঁটার বিপরীত দিকে দেওয়া আছে, তাই এই ক্রমেই পদ্ধতি ২ ব্যবহার করি।

$$\begin{aligned}
\triangle ABC&=\frac12\begin{vmatrix}3&-4&6&3\\4&2&-1&4\end{vmatrix}\\
&=\frac12\{(6+4+24)-(-16+12-3)\}\\
&=\frac12(34+7)=\frac{41}2
\end{aligned}$$

$$\begin{aligned}
ABCD&=\frac12\begin{vmatrix}3&-4&6&t&3\\4&2&-1&3&4\end{vmatrix}\\
&=\frac12\{(6+4+18+4t)-(-16+12-t+9)\}\\
&=\frac12\{(28+4t)-(5-t)\}\\
&=\frac12(23+5t)
\end{aligned}$$

শর্তমতে,

$$\begin{aligned}
\frac12(23+5t)&=3\times\frac{41}2\\
23+5t&=123\\
5t&=100\\
t&=20
\end{aligned}$$

::: fig চিত্র: $t=20$ হলে $ABCD$ চতুর্ভুজক্ষেত্র
<svg viewBox="0 0 516 174" width="516" class="anim">
<path d="M24 150V24M42 150V24M60 150V24M78 150V24M96 150V24M114 150V24M132 150V24M150 150V24M168 150V24M186 150V24M204 150V24M222 150V24M240 150V24M258 150V24M276 150V24M294 150V24M312 150V24M330 150V24M348 150V24M366 150V24M384 150V24M402 150V24M420 150V24M438 150V24M456 150V24M474 150V24M492 150V24M24 150H492M24 132H492M24 114H492M24 96H492M24 78H492M24 60H492M24 42H492M24 24H492" class="grid"/>
<polygon points="168,42 222,132 474,60" class="fillC nostroke s6"/>
<polygon points="168,42 42,78 222,132" class="fillA nostroke s6"/>
<line x1="12" y1="114" x2="504" y2="114" class="axis arrow2"/>
<line x1="114" y1="162" x2="114" y2="12" class="axis arrow2"/>
<text x="504" y="105" class="lbl" text-anchor="middle">X</text>
<text x="127" y="15" class="lbl" text-anchor="middle">Y</text>
<line x1="168" y1="42" x2="42" y2="78" pathLength="1" class="draw s2 sA"/>
<line x1="42" y1="78" x2="222" y2="132" pathLength="1" class="draw s3 sA"/>
<line x1="222" y1="132" x2="474" y2="60" pathLength="1" class="draw s4 sA"/>
<line x1="474" y1="60" x2="168" y2="42" pathLength="1" class="draw s5 sA"/>
<line x1="168" y1="42" x2="222" y2="132" class="dash aux s6"/>
<circle cx="168" cy="42" r="3" class="dot s1"/>
<text x="172" y="33" class="num b s1" text-anchor="start">A(3, 4)</text>
<circle cx="42" cy="78" r="3" class="dot s1"/>
<text x="40" y="102" class="num b s1" text-anchor="middle">B(−4, 2)</text>
<circle cx="222" cy="132" r="3" class="dot s1"/>
<text x="228" y="148" class="num b s1" text-anchor="start">C(6, −1)</text>
<circle cx="474" cy="60" r="3" class="dot s1"/>
<text x="474" y="49" class="num b s1" text-anchor="middle">D(20, 3)</text>
</svg>
:::

**যাচাই:** $t=20$ হলে $ABCD=\dfrac12(23+100)=\dfrac{123}2=3\times\dfrac{41}2$।

**(গ)** চতুর্থ চতুর্ভাগে $x$ ধনাত্মক ও $y$ ঋণাত্মক। $\triangle ABC$ এর কেবল $C(6,-1)$ শীর্ষটি $x$ অক্ষের নিচে। ধরি, $x$ অক্ষ $BC$ কে $E$ ও $AC$ কে $F$ বিন্দুতে ছেদ করে।

::: fig চিত্র: $\triangle ABC$ এর চতুর্থ চতুর্ভাগের অংশ $\triangle ECF$
<svg viewBox="0 0 438 258" width="438" class="anim">
<path d="M24 234V24M54 234V24M84 234V24M114 234V24M144 234V24M174 234V24M204 234V24M234 234V24M264 234V24M294 234V24M324 234V24M354 234V24M384 234V24M414 234V24M24 234H414M24 204H414M24 174H414M24 144H414M24 114H414M24 84H414M24 54H414M24 24H414" class="grid"/>
<polygon points="264,54 54,114 354,204" class="fillA nostroke s5"/>
<polygon points="254,174 354,204 336,174" class="fillB nostroke s6"/>
<line x1="12" y1="174" x2="426" y2="174" class="axis arrow2"/>
<line x1="174" y1="246" x2="174" y2="12" class="axis arrow2"/>
<text x="426" y="165" class="lbl" text-anchor="middle">X</text>
<text x="187" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="24" y="188" class="num small" text-anchor="middle">−5</text>
<text x="54" y="188" class="num small" text-anchor="middle">−4</text>
<text x="84" y="188" class="num small" text-anchor="middle">−3</text>
<text x="114" y="188" class="num small" text-anchor="middle">−2</text>
<text x="144" y="188" class="num small" text-anchor="middle">−1</text>
<text x="204" y="188" class="num small" text-anchor="middle">1</text>
<text x="234" y="188" class="num small" text-anchor="middle">2</text>
<text x="264" y="188" class="num small" text-anchor="middle">3</text>
<text x="294" y="168" class="num small" text-anchor="middle">4</text>
<text x="324" y="188" class="num small" text-anchor="middle">5</text>
<text x="354" y="188" class="num small" text-anchor="middle">6</text>
<text x="384" y="188" class="num small" text-anchor="middle">7</text>
<text x="414" y="188" class="num small" text-anchor="middle">8</text>
<text x="169" y="238" class="num small" text-anchor="end">−2</text>
<text x="169" y="208" class="num small" text-anchor="end">−1</text>
<text x="179" y="146" class="num small" text-anchor="start">1</text>
<text x="169" y="118" class="num small" text-anchor="end">2</text>
<text x="179" y="91" class="num small" text-anchor="start">3</text>
<text x="169" y="58" class="num small" text-anchor="end">4</text>
<text x="169" y="28" class="num small" text-anchor="end">5</text>
<line x1="264" y1="54" x2="54" y2="114" pathLength="1" class="draw s2 sA"/>
<line x1="54" y1="114" x2="354" y2="204" pathLength="1" class="draw s3 sA"/>
<line x1="354" y1="204" x2="264" y2="54" pathLength="1" class="draw s4 sA"/>
<circle cx="264" cy="54" r="3" class="dot s1"/>
<text x="272" y="47" class="num b s1" text-anchor="start">A(3, 4)</text>
<circle cx="54" cy="114" r="3" class="dot s1"/>
<text x="50" y="99" class="num b s1" text-anchor="middle">B(−4, 2)</text>
<circle cx="354" cy="204" r="3" class="dot s1"/>
<text x="362" y="218" class="num b s1" text-anchor="start">C(6, −1)</text>
<circle cx="254" cy="174" r="3" class="dot s6"/>
<text x="256" y="166" class="lbl s6" text-anchor="start">E</text>
<circle cx="336" cy="174" r="3" class="dot s6"/>
<text x="343" y="166" class="lbl s6" text-anchor="start">F</text>
</svg>
:::

$BC$ রেখা: ঢাল $=\dfrac{-1-2}{6+4}=-\dfrac3{10}$, সমীকরণ $y-2=-\dfrac3{10}(x+4)$। $y=0$ বসিয়ে

$$\begin{aligned}
-2&=-\frac3{10}(x+4)\\
x+4&=\frac{20}3\\
x&=\frac83
\end{aligned}$$

$\therefore E\left(\dfrac83,0\right)$

$AC$ রেখা: ঢাল $=\dfrac{-1-4}{6-3}=-\dfrac53$, সমীকরণ $y-4=-\dfrac53(x-3)$। $y=0$ বসিয়ে

$$\begin{aligned}
-4&=-\frac53(x-3)\\
x-3&=\frac{12}5\\
x&=\frac{27}5
\end{aligned}$$

$\therefore F\left(\dfrac{27}5,0\right)$

$E$, $C$, $F$ তিনটি বিন্দুরই $x$ স্থানাঙ্ক ধনাত্মক। তাই $x$ অক্ষের নিচের পুরো অংশ $\triangle ECF$ চতুর্থ চতুর্ভাগেই পড়ে।

ভূমি $EF=\dfrac{27}5-\dfrac83=\dfrac{81-40}{15}=\dfrac{41}{15}$ একক, উচ্চতা ($x$ অক্ষ থেকে $C$ এর দূরত্ব) $=1$ একক।

$$\triangle ECF=\frac12\times\frac{41}{15}\times1=\frac{41}{30}\text{ বর্গ একক}$$

**উত্তর:** (ক) দেখানো হলো; (খ) $t=20$; (গ) $\dfrac{41}{30}$ বর্গ একক
:::

### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৭
(ক) মূলবিন্দু থেকে $(-5,5)$ ও $(5,k)$ বিন্দুদ্বয় সমদূরবর্তী হলে $k$ এর মান নির্ণয় করো।

(খ) $A(-a,0)$, $B(0,-a)$, $C(a,0)$ এবং $D(0,a)$ শীর্ষবিশিষ্ট চতুর্ভুজটির ক্ষেত্রফল কত?

(গ) $A(t,1)$, $B(2,4)$ এবং $C(1,t)$ তিনটি ভিন্ন বিন্দু সমরেখ হলে $t$ এর মান নির্ণয় করো।

(ঘ) একটি সরলরেখার সমীকরণ নির্ণয় করো যা $(2,-1)$ বিন্দু দিয়ে যায় এবং যার ঢাল $2$।
:::

::: sol
**(ক)** মূলবিন্দু $O(0,0)$ থেকে $(x,y)$ এর দূরত্ব $\sqrt{x^2+y^2}$। শর্তমতে,

$$\begin{aligned}
\sqrt{5^2+k^2}&=\sqrt{(-5)^2+5^2}\\
25+k^2&=50 \qquad\text{[বর্গ করে]}\\
k^2&=25\\
k&=\pm5
\end{aligned}$$

অর্থাৎ $(5,5)$ ও $(5,-5)$ দুটি বিন্দুই শর্ত মানে; মূলবিন্দু থেকে প্রতিটির দূরত্ব $5\sqrt2$ একক।

::: fig চিত্র: মূলবিন্দু থেকে $5\sqrt2$ একক দূরের বিন্দুগুলো একই বৃত্তে
<svg viewBox="0 0 320 320" width="300" class="anim">
<path d="M24 296V24M41 296V24M58 296V24M75 296V24M92 296V24M109 296V24M126 296V24M143 296V24M160 296V24M177 296V24M194 296V24M211 296V24M228 296V24M245 296V24M262 296V24M279 296V24M296 296V24M24 296H296M24 279H296M24 262H296M24 245H296M24 228H296M24 211H296M24 194H296M24 177H296M24 160H296M24 143H296M24 126H296M24 109H296M24 92H296M24 75H296M24 58H296M24 41H296M24 24H296" class="grid"/>
<line x1="12" y1="160" x2="308" y2="160" class="axis arrow2"/>
<line x1="160" y1="308" x2="160" y2="12" class="axis arrow2"/>
<text x="308" y="151" class="lbl" text-anchor="middle">X</text>
<text x="173" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="75" y="174" class="num small" text-anchor="middle">−5</text>
<text x="245" y="174" class="num small" text-anchor="middle">5</text>
<text x="155" y="249" class="num small" text-anchor="end">−5</text>
<text x="155" y="79" class="num small" text-anchor="end">5</text>
<circle cx="160" cy="160" r="120.2" pathLength="1" class="draw s3 arc"/>
<line x1="160" y1="160" x2="75" y2="75" class="aux dash s2"/>
<line x1="160" y1="160" x2="245" y2="75" class="aux dash s4"/>
<line x1="160" y1="160" x2="245" y2="245" class="aux dash s4"/>
<circle cx="75" cy="75" r="3" class="dot s1"/>
<text x="69" y="66" class="num s1" text-anchor="end">(−5, 5)</text>
<circle cx="245" cy="75" r="3" class="dot s4"/>
<text x="251" y="66" class="num s4" text-anchor="start">(5, 5)</text>
<circle cx="245" cy="245" r="3" class="dot s4"/>
<text x="251" y="263" class="num s4" text-anchor="start">(5, −5)</text>
<text x="151" y="175" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**(খ)** $A\to B\to C\to D$ ক্রমটি ঘড়ির কাঁটার বিপরীত দিকে।

::: fig চিত্র: $ABCD$ চতুর্ভুজ ($a$ ধনাত্মক ধরে আঁকা)
<svg viewBox="0 0 336 264" width="260" class="anim">
<polygon points="96,132 168,204 240,132 168,60" class="fillA nostroke s6"/>
<line x1="12" y1="132" x2="324" y2="132" class="axis arrow2"/>
<line x1="168" y1="252" x2="168" y2="12" class="axis arrow2"/>
<text x="324" y="123" class="lbl" text-anchor="middle">X</text>
<text x="181" y="15" class="lbl" text-anchor="middle">Y</text>
<line x1="96" y1="132" x2="168" y2="204" pathLength="1" class="draw s2 sA"/>
<line x1="168" y1="204" x2="240" y2="132" pathLength="1" class="draw s3 sA"/>
<line x1="240" y1="132" x2="168" y2="60" pathLength="1" class="draw s4 sA"/>
<line x1="168" y1="60" x2="96" y2="132" pathLength="1" class="draw s5 sA"/>
<circle cx="96" cy="132" r="3" class="dot s1"/>
<text x="92" y="122" class="num b s1" text-anchor="end">A(−a, 0)</text>
<circle cx="168" cy="204" r="3" class="dot s1"/>
<text x="176" y="220" class="num b s1" text-anchor="start">B(0, −a)</text>
<circle cx="240" cy="132" r="3" class="dot s1"/>
<text x="246" y="122" class="num b s1" text-anchor="start">C(a, 0)</text>
<circle cx="168" cy="60" r="3" class="dot s1"/>
<text x="176" y="52" class="num b s1" text-anchor="start">D(0, a)</text>
</svg>
:::

$$\begin{aligned}
ABCD&=\frac12\begin{vmatrix}-a&0&a&0&-a\\0&-a&0&a&0\end{vmatrix}\\
&=\frac12\{(a^2+0+a^2+0)-(0-a^2+0-a^2)\}\\
&=\frac12(2a^2+2a^2)=2a^2
\end{aligned}$$

$\therefore$ ক্ষেত্রফল $2a^2$ বর্গ একক।

**যাচাই:** প্রতিটি বাহু $\sqrt{a^2+a^2}$ একক এবং কর্ণ $AC=BD$, তাই এটি একটি বর্গ। এর ক্ষেত্রফল বাহুর বর্গ, অর্থাৎ $a^2+a^2=2a^2$ বর্গ একক।

**(গ)** $t=2$ হলে $A(2,1)$ ও $B(2,4)$ থাকে $x=2$ রেখায়, কিন্তু $C(1,2)$ সেখানে নেই; তাই $t\neq2$। বিন্দু তিনটি সমরেখ বলে $AB$ এর ঢাল $=BC$ এর ঢাল।

$$\begin{aligned}
\frac{4-1}{2-t}&=\frac{4-t}{2-1}\\
3&=(4-t)(2-t)\\
3&=8-6t+t^2\\
t^2-6t+5&=0\\
(t-1)(t-5)&=0
\end{aligned}$$

$\therefore t=1$ অথবা $t=5$

$t=1$ হলে $A$ ও $C$ দুটিই $(1,1)$ হয়ে যায়, কিন্তু বিন্দু তিনটি ভিন্ন। তাই $t=1$ গ্রহণযোগ্য নয়। অতএব $t=5$।

**যাচাই:** $A(5,1)$, $B(2,4)$, $C(1,5)$; $AB$ এর ঢাল $\dfrac{4-1}{2-5}=-1$ এবং $BC$ এর ঢাল $\dfrac{5-4}{1-2}=-1$, অর্থাৎ সমান।

::: fig চিত্র: $t=5$ হলে $A$, $B$, $C$ একই সরলরেখায়
<svg viewBox="0 0 272 272" width="250" class="anim">
<path d="M24 248V24M52 248V24M80 248V24M108 248V24M136 248V24M164 248V24M192 248V24M220 248V24M248 248V24M24 248H248M24 220H248M24 192H248M24 164H248M24 136H248M24 108H248M24 80H248M24 52H248M24 24H248" class="grid"/>
<line x1="12" y1="220" x2="260" y2="220" class="axis arrow2"/>
<line x1="52" y1="260" x2="52" y2="12" class="axis arrow2"/>
<text x="260" y="211" class="lbl" text-anchor="middle">X</text>
<text x="65" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="24" y="234" class="num small" text-anchor="middle">−1</text>
<text x="80" y="234" class="num small" text-anchor="middle">1</text>
<text x="108" y="234" class="num small" text-anchor="middle">2</text>
<text x="136" y="234" class="num small" text-anchor="middle">3</text>
<text x="164" y="234" class="num small" text-anchor="middle">4</text>
<text x="192" y="234" class="num small" text-anchor="middle">5</text>
<text x="220" y="234" class="num small" text-anchor="middle">6</text>
<text x="248" y="234" class="num small" text-anchor="middle">7</text>
<text x="47" y="252" class="num small" text-anchor="end">−1</text>
<text x="47" y="196" class="num small" text-anchor="end">1</text>
<text x="47" y="168" class="num small" text-anchor="end">2</text>
<text x="47" y="140" class="num small" text-anchor="end">3</text>
<text x="47" y="112" class="num small" text-anchor="end">4</text>
<text x="47" y="84" class="num small" text-anchor="end">5</text>
<text x="47" y="60" class="num small" text-anchor="end">6</text>
<text x="47" y="28" class="num small" text-anchor="end">7</text>
<line x1="38" y1="38" x2="234" y2="234" pathLength="1" class="draw s4 sA thick"/>
<circle cx="192" cy="192" r="3" class="dot s1"/>
<text x="200" y="186" class="num b s1" text-anchor="start">A(5, 1)</text>
<circle cx="108" cy="108" r="3" class="dot s2"/>
<text x="116" y="102" class="num b s2" text-anchor="start">B(2, 4)</text>
<circle cx="80" cy="80" r="3" class="dot s3"/>
<text x="88" y="74" class="num b s3" text-anchor="start">C(1, 5)</text>
</svg>
:::

::: warn
প্রশ্নে "তিনটি **ভিন্ন** বিন্দু" কথাটি থাকলে $t$ এর প্রতিটি মান বিন্দুগুলোতে বসিয়ে দেখো, দুটি বিন্দু মিলে যায় কি না।
:::

**(ঘ)** $(x_1,y_1)$ বিন্দুগামী $m$ ঢালের রেখার সমীকরণ $y-y_1=m(x-x_1)$। এখানে $(x_1,y_1)=(2,-1)$, $m=2$।

$$\begin{aligned}
y-(-1)&=2(x-2)\\
y+1&=2x-4\\
y&=2x-5
\end{aligned}$$

**যাচাই:** $x=2$ বসালে $y=4-5=-1$, অর্থাৎ রেখাটি $(2,-1)$ দিয়ে যায়।

::: fig চিত্র: $y=2x-5$; $1$ একক ডানে গেলে $2$ একক উপরে ওঠে
<svg viewBox="0 0 230 282" width="220" class="anim">
<path d="M24 258V24M50 258V24M76 258V24M102 258V24M128 258V24M154 258V24M180 258V24M206 258V24M24 258H206M24 232H206M24 206H206M24 180H206M24 154H206M24 128H206M24 102H206M24 76H206M24 50H206M24 24H206" class="grid"/>
<line x1="12" y1="102" x2="218" y2="102" class="axis arrow2"/>
<line x1="76" y1="270" x2="76" y2="12" class="axis arrow2"/>
<text x="218" y="93" class="lbl" text-anchor="middle">X</text>
<text x="89" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="24" y="116" class="num small" text-anchor="middle">−2</text>
<text x="50" y="116" class="num small" text-anchor="middle">−1</text>
<text x="102" y="116" class="num small" text-anchor="middle">1</text>
<text x="128" y="116" class="num small" text-anchor="middle">2</text>
<text x="158" y="116" class="num small" text-anchor="start">3</text>
<text x="180" y="116" class="num small" text-anchor="middle">4</text>
<text x="206" y="116" class="num small" text-anchor="middle">5</text>
<text x="71" y="262" class="num small" text-anchor="end">−6</text>
<text x="82" y="237" class="num small" text-anchor="start">−5</text>
<text x="71" y="210" class="num small" text-anchor="end">−4</text>
<text x="71" y="184" class="num small" text-anchor="end">−3</text>
<text x="71" y="158" class="num small" text-anchor="end">−2</text>
<text x="71" y="132" class="num small" text-anchor="end">−1</text>
<text x="71" y="80" class="num small" text-anchor="end">1</text>
<text x="71" y="54" class="num small" text-anchor="end">2</text>
<text x="71" y="28" class="num small" text-anchor="end">3</text>
<line x1="68.7" y1="246.6" x2="177.4" y2="29.2" pathLength="1" class="draw s4 sA thick"/>
<circle cx="128" cy="128" r="3" class="dot s1"/>
<text x="121" y="132" class="num small s1" text-anchor="end">(2, −1)</text>
<line x1="128" y1="128" x2="154" y2="128" pathLength="1" class="draw s2 hl"/>
<line x1="154" y1="128" x2="154" y2="76" pathLength="1" class="draw s3 hl"/>
<circle cx="154" cy="76" r="3" class="dot s3"/>
<text x="162" y="95" class="num tB s3" text-anchor="start">2</text>
<text x="141" y="143" class="num tB s2" text-anchor="middle">1</text>
</svg>
:::

**উত্তর:** (ক) $k=\pm5$; (খ) $2a^2$ বর্গ একক; (গ) $t=5$; (ঘ) $y=2x-5$
:::
