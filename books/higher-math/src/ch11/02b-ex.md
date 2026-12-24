::: q ৫
দেখাও যে, $A(2,2)$, $B(-2,-2)$ এবং $C(-2\sqrt3,2\sqrt3)$ একটি সমবাহু ত্রিভুজের শীর্ষবিন্দু। এর পরিসীমা তিন দশমিক স্থান পর্যন্ত নির্ণয় করো।
:::
::: sol
::: fig চিত্র: সমবাহু ত্রিভুজ $ABC$
<svg viewBox="0 0 306 272" width="290" class="anim">
<path d="M36 26V242M60 26V242M84 26V242M108 26V242M132 26V242M156 26V242M180 26V242M204 26V242M228 26V242M252 26V242M276 26V242M36 242H276M36 218H276M36 194H276M36 170H276M36 146H276M36 122H276M36 98H276M36 74H276M36 50H276M36 26H276" class="grid"/>
<polygon points="228,98 132,194 96.86,62.86" class="fillC s7" style="stroke:none"/>
<line x1="28" y1="146" x2="284" y2="146" class="axis arrow2"/>
<line x1="180" y1="250" x2="180" y2="18" class="axis arrow2"/>
<text x="289" y="150" class="lbl">X</text><text x="25" y="150" class="lbl" text-anchor="end">X′</text>
<text x="180" y="13" class="lbl" text-anchor="middle">Y</text><text x="180" y="263" class="lbl" text-anchor="middle">Y′</text>
<text x="185" y="159" class="lbl small" text-anchor="start">O</text>
<line x1="228" y1="98" x2="132" y2="194" pathLength="1" class="draw  s4"/>
<line x1="132" y1="194" x2="96.86" y2="62.86" pathLength="1" class="draw  s5"/>
<line x1="96.86" y1="62.86" x2="228" y2="98" pathLength="1" class="draw  s6"/>
<circle cx="228" cy="98" r="3" class="dot s1"/>
<text x="236" y="94" class="num b s1" text-anchor="start">A(2, 2)</text>
<circle cx="132" cy="194" r="3" class="dot s2"/>
<text x="132" y="211" class="num b s2" text-anchor="middle">B(−2, −2)</text>
<circle cx="96.86" cy="62.86" r="3" class="dot s3"/>
<text x="96.86" y="52.86" class="num b s3" text-anchor="middle">C(−2√3, 2√3)</text>
<text x="212" y="131" class="num b s4" text-anchor="start">4√2</text><text x="107.43" y="134.43" class="num b s5" text-anchor="end">4√2</text><text x="204" y="81.52" class="num b s6" text-anchor="middle">4√2</text>
</svg>
:::

**বাহুর দৈর্ঘ্য:**
$$\begin{aligned}
AB &= \sqrt{(-2-2)^2+(-2-2)^2} \\
&= \sqrt{16+16}=\sqrt{32}=4\sqrt2
\end{aligned}$$
$$\begin{aligned}
BC &= \sqrt{\{-2\sqrt3-(-2)\}^2+\{2\sqrt3-(-2)\}^2} \\
&= \sqrt{(2-2\sqrt3)^2+(2\sqrt3+2)^2} \\
&= \sqrt{(4-8\sqrt3+12)+(12+8\sqrt3+4)} \\
&= \sqrt{32}=4\sqrt2
\end{aligned}$$
$$\begin{aligned}
CA &= \sqrt{\{2-(-2\sqrt3)\}^2+(2-2\sqrt3)^2} \\
&= \sqrt{(2+2\sqrt3)^2+(2-2\sqrt3)^2} \\
&= \sqrt{(4+8\sqrt3+12)+(4-8\sqrt3+12)} \\
&= \sqrt{32}=4\sqrt2
\end{aligned}$$
$\therefore AB=BC=CA=4\sqrt2$ একক।

তিনটি বাহুই সমান, তাই $A$, $B$, $C$ একটি সমবাহু ত্রিভুজের শীর্ষবিন্দু। **(দেখানো হলো)**

**পরিসীমা:**
$$\begin{aligned}
AB+BC+CA &= 3\times4\sqrt2 \\
&= 12\sqrt2 \\
&= 12\times1.4142135\ldots \\
&= 16.97056\ldots \approx 16.971
\end{aligned}$$
**উত্তর:** পরিসীমা $12\sqrt2\approx16.971$ একক
:::

::: tip
গুণ করার আগেই $\sqrt2$ কে তিন দশমিকে থামিয়ে দিলে $12\times1.414=16.968$ আসে, যা তৃতীয় দশমিকে ভুল। আসন্ন মান নেবে একদম শেষ ধাপে।
:::

::: q ৬
দেখাও যে, $A(-5,0)$, $B(5,0)$, $C(5,5)$ ও $D(-5,5)$ একটি আয়তক্ষেত্রের চারটি শীর্ষবিন্দু।
:::
::: sol
::: fig চিত্র: আয়তক্ষেত্র $ABCD$ ও কর্ণ $AC$
<svg viewBox="0 0 346 236" width="330" class="anim">
<path d="M36 26V206M56 26V206M76 26V206M96 26V206M116 26V206M136 26V206M156 26V206M176 26V206M196 26V206M216 26V206M236 26V206M256 26V206M276 26V206M296 26V206M316 26V206M36 206H316M36 186H316M36 166H316M36 146H316M36 126H316M36 106H316M36 86H316M36 66H316M36 46H316M36 26H316" class="grid"/>
<polygon points="76,166 276,166 276,66 76,66" class="fillA s6" style="stroke:none"/>
<line x1="28" y1="166" x2="324" y2="166" class="axis arrow2"/>
<line x1="176" y1="214" x2="176" y2="18" class="axis arrow2"/>
<text x="329" y="170" class="lbl">X</text><text x="25" y="170" class="lbl" text-anchor="end">X′</text>
<text x="176" y="13" class="lbl" text-anchor="middle">Y</text><text x="176" y="227" class="lbl" text-anchor="middle">Y′</text>
<text x="172" y="179" class="lbl small" text-anchor="end">O</text>
<line x1="76" y1="166" x2="276" y2="166" pathLength="1" class="draw thick s3"/>
<line x1="276" y1="166" x2="276" y2="66" pathLength="1" class="draw  s4"/>
<line x1="276" y1="66" x2="76" y2="66" pathLength="1" class="draw  s5"/>
<line x1="76" y1="66" x2="76" y2="166" pathLength="1" class="draw  s6"/>
<line x1="76" y1="166" x2="276" y2="66" class="dash hl s7"/>
<circle cx="76" cy="166" r="3" class="dot s1"/>
<text x="76" y="182" class="num b s1" text-anchor="middle">A(−5, 0)</text>
<circle cx="276" cy="166" r="3" class="dot s1"/>
<text x="276" y="182" class="num b s1" text-anchor="middle">B(5, 0)</text>
<circle cx="276" cy="66" r="3" class="dot s2"/>
<text x="276" y="58" class="num b s2" text-anchor="middle">C(5, 5)</text>
<circle cx="76" cy="66" r="3" class="dot s2"/>
<text x="76" y="58" class="num b s2" text-anchor="middle">D(−5, 5)</text>
<text x="224" y="182" class="num b s3" text-anchor="middle">10</text><text x="283" y="120" class="num b s4" text-anchor="start">5</text><text x="226" y="59" class="num b s5" text-anchor="middle">10</text><text x="69" y="120" class="num b s6" text-anchor="end">5</text><text x="212" y="90" class="num b tB s7" text-anchor="end">5√5</text>
<path d="M267 166v-9h9" class="thin s7"/>
</svg>
:::

**ধাপ ১ — বিপরীত বাহু সমান কি না:**
$$\begin{aligned}
AB &= \sqrt{\{5-(-5)\}^2+(0-0)^2}=\sqrt{10^2}=10 \\
CD &= \sqrt{(-5-5)^2+(5-5)^2}=\sqrt{(-10)^2}=10 \\
BC &= \sqrt{(5-5)^2+(5-0)^2}=\sqrt{5^2}=5 \\
DA &= \sqrt{\{-5-(-5)\}^2+(0-5)^2}=\sqrt{(-5)^2}=5
\end{aligned}$$
$\therefore AB=CD$ এবং $BC=DA$। বিপরীত বাহুগুলো সমান, তাই $ABCD$ একটি সামান্তরিক।

**ধাপ ২ — একটি কোণ সমকোণ কি না:**
$$\begin{aligned}
AC &= \sqrt{\{5-(-5)\}^2+(5-0)^2} \\
&= \sqrt{10^2+5^2}=\sqrt{125}=5\sqrt5
\end{aligned}$$
$$AB^2+BC^2=10^2+5^2=100+25=125=AC^2$$
পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুসারে $\triangle ABC$-এ $\angle ABC$ সমকোণ।

যে সামান্তরিকের একটি কোণ সমকোণ, সেটি আয়তক্ষেত্র।

$\therefore A,B,C,D$ একটি আয়তক্ষেত্রের চারটি শীর্ষবিন্দু। **(দেখানো হলো)**
:::

::: q ৭
$A(-2,-1)$, $B(5,4)$, $C(6,7)$ এবং $D(-1,2)$ দ্বারা গঠিত চতুর্ভুজটি সামান্তরিক না আয়তক্ষেত্র তা নির্ণয় করো।
:::
::: sol
::: fig চিত্র: সামান্তরিক $ABCD$; কর্ণ দুটি স্পষ্টতই অসমান
<svg viewBox="0 0 330 298" width="320" class="anim">
<path d="M36 26V268M58 26V268M80 26V268M102 26V268M124 26V268M146 26V268M168 26V268M190 26V268M212 26V268M234 26V268M256 26V268M278 26V268M300 26V268M36 268H300M36 246H300M36 224H300M36 202H300M36 180H300M36 158H300M36 136H300M36 114H300M36 92H300M36 70H300M36 48H300M36 26H300" class="grid"/>
<polygon points="80,224 234,114 256,48 102,158" class="fillA s8" style="stroke:none"/>
<line x1="28" y1="202" x2="308" y2="202" class="axis arrow2"/>
<line x1="124" y1="276" x2="124" y2="18" class="axis arrow2"/>
<text x="313" y="206" class="lbl">X</text><text x="25" y="206" class="lbl" text-anchor="end">X′</text>
<text x="124" y="13" class="lbl" text-anchor="middle">Y</text><text x="124" y="289" class="lbl" text-anchor="middle">Y′</text>
<text x="120" y="215" class="lbl small" text-anchor="end">O</text>
<line x1="80" y1="224" x2="234" y2="114" pathLength="1" class="draw  s5"/>
<line x1="234" y1="114" x2="256" y2="48" pathLength="1" class="draw  s6"/>
<line x1="256" y1="48" x2="102" y2="158" pathLength="1" class="draw  s7"/>
<line x1="102" y1="158" x2="80" y2="224" pathLength="1" class="draw  s8"/>
<line x1="80" y1="224" x2="256" y2="48" class="dash hl s9"/>
<line x1="234" y1="114" x2="102" y2="158" class="dash aux s10"/>
<circle cx="80" cy="224" r="3" class="dot s1"/>
<text x="80" y="241" class="num b s1" text-anchor="middle">A(−2, −1)</text>
<circle cx="234" cy="114" r="3" class="dot s2"/>
<text x="242" y="124" class="num b s2" text-anchor="start">B(5, 4)</text>
<circle cx="256" cy="48" r="3" class="dot s3"/>
<text x="250" y="40" class="num b s3" text-anchor="middle">C(6, 7)</text>
<circle cx="102" cy="158" r="3" class="dot s4"/>
<text x="95" y="154" class="num b s4" text-anchor="end">D(−1, 2)</text>
<text x="147" y="195" class="num b s5" text-anchor="start">√74</text><text x="252" y="86" class="num b s6" text-anchor="start">√10</text><text x="173" y="95" class="num b s7" text-anchor="end">√74</text><text x="87.4" y="179.8" class="num b s8" text-anchor="end">√10</text><text x="218.6" y="164.6" class="num b tB s9" text-anchor="start">AC = 8√2</text><text x="218.6" y="186.6" class="num b tA s10" text-anchor="start">BD = 2√10</text>
</svg>
:::

**ধাপ ১ — চার বাহু:**
$$\begin{aligned}
AB &= \sqrt{\{5-(-2)\}^2+\{4-(-1)\}^2}=\sqrt{7^2+5^2}=\sqrt{74} \\
CD &= \sqrt{(-1-6)^2+(2-7)^2}=\sqrt{49+25}=\sqrt{74} \\
BC &= \sqrt{(6-5)^2+(7-4)^2}=\sqrt{1^2+3^2}=\sqrt{10} \\
DA &= \sqrt{\{-2-(-1)\}^2+(-1-2)^2}=\sqrt{1+9}=\sqrt{10}
\end{aligned}$$
$\therefore AB=CD$ এবং $BC=DA$, অর্থাৎ $ABCD$-এর বিপরীত বাহুগুলো সমান। তাই এটি অন্তত একটি সামান্তরিক।

**ধাপ ২ — দুই কর্ণ:** সামান্তরিকটি আয়তক্ষেত্র হলে কর্ণ দুটি সমান হবে।
$$\begin{aligned}
AC &= \sqrt{\{6-(-2)\}^2+\{7-(-1)\}^2} \\
&= \sqrt{8^2+8^2}=\sqrt{128}=8\sqrt2
\end{aligned}$$
$$\begin{aligned}
BD &= \sqrt{(-1-5)^2+(2-4)^2} \\
&= \sqrt{36+4}=\sqrt{40}=2\sqrt{10}
\end{aligned}$$
$\therefore AC\neq BD$, তাই $ABCD$ আয়তক্ষেত্র নয়।

**যাচাই (সমকোণ দিয়ে):** $AB^2+BC^2=74+10=84$, কিন্তু $AC^2=128$। দুটি সমান নয়, কাজেই $\angle ABC$ সমকোণ নয়।

**উত্তর:** চতুর্ভুজটি সামান্তরিক, আয়তক্ষেত্র নয়।
:::

::: steps চার বিন্দু দেওয়া থাকলে চতুর্ভুজ চেনার ধাপ
1. **চার বাহু মাপো:** বিপরীত বাহু দুই জোড়া সমান হলে সামান্তরিক।
2. **দুই কর্ণ মাপো:** সামান্তরিকের কর্ণ দুটি সমান হলে আয়তক্ষেত্র, অসমান হলে আয়তক্ষেত্র নয়।
3. **সিদ্ধান্ত লেখো:** চার বাহু সমান হলে আরও এক ধাপ এগিয়ে বলো — কর্ণ সমান হলে বর্গক্ষেত্র, অসমান হলে রম্বস।
:::

::: q ৮
$A(10,5)$, $B(7,6)$, $C(-3,5)$ বিন্দুগুলোর মধ্যে কোনটি $P(3,-2)$ এর সবচেয়ে নিকটবর্তী ও কোনটি সবচেয়ে দূরবর্তী?
:::
::: sol
$P$ থেকে তিনটি বিন্দুর দূরত্ব বের করে তুলনা করি।
$$\begin{aligned}
PA &= \sqrt{(10-3)^2+\{5-(-2)\}^2} \\
&= \sqrt{7^2+7^2}=\sqrt{98}=7\sqrt2\approx9.899
\end{aligned}$$
$$\begin{aligned}
PB &= \sqrt{(7-3)^2+\{6-(-2)\}^2} \\
&= \sqrt{4^2+8^2}=\sqrt{80}=4\sqrt5\approx8.944
\end{aligned}$$
$$\begin{aligned}
PC &= \sqrt{(-3-3)^2+\{5-(-2)\}^2} \\
&= \sqrt{(-6)^2+7^2}=\sqrt{85}\approx9.220
\end{aligned}$$

::: fig চিত্র: $P$ থেকে তিনটি বিন্দুর দূরত্ব
<svg viewBox="0 0 372 254" width="380" class="anim">
<path d="M36 26V224M54 26V224M72 26V224M90 26V224M108 26V224M126 26V224M144 26V224M162 26V224M180 26V224M198 26V224M216 26V224M234 26V224M252 26V224M270 26V224M288 26V224M306 26V224M324 26V224M342 26V224M36 224H342M36 206H342M36 188H342M36 170H342M36 152H342M36 134H342M36 116H342M36 98H342M36 80H342M36 62H342M36 44H342M36 26H342" class="grid"/>
<line x1="28" y1="170" x2="350" y2="170" class="axis arrow2"/>
<line x1="126" y1="232" x2="126" y2="18" class="axis arrow2"/>
<text x="355" y="174" class="lbl">X</text><text x="25" y="174" class="lbl" text-anchor="end">X′</text>
<text x="126" y="13" class="lbl" text-anchor="middle">Y</text><text x="126" y="245" class="lbl" text-anchor="middle">Y′</text>
<text x="122" y="183" class="lbl small" text-anchor="end">O</text>
<line x1="180" y1="206" x2="306" y2="80" pathLength="1" class="draw hl s3"/>
<line x1="180" y1="206" x2="252" y2="62" pathLength="1" class="draw sC thick s4"/>
<line x1="180" y1="206" x2="72" y2="80" pathLength="1" class="draw aux s5"/>
<circle cx="180" cy="206" r="3" class="dot s1"/>
<text x="188" y="219" class="num b s1" text-anchor="start">P(3, −2)</text>
<circle cx="306" cy="80" r="3" class="dot s2"/>
<text x="310" y="95" class="num b s2" text-anchor="start">A(10, 5)</text>
<circle cx="252" cy="62" r="3" class="dot s2"/>
<text x="252" y="54" class="num b s2" text-anchor="middle">B(7, 6)</text>
<circle cx="72" cy="80" r="3" class="dot s2"/>
<text x="72" y="72" class="num b s2" text-anchor="middle">C(−3, 5)</text>
<text x="263.6" y="138.4" class="num b tB s3" text-anchor="start">7√2 ≈ 9.899</text><text x="226" y="98" class="num b tC s4" text-anchor="end">4√5 ≈ 8.944</text><text x="98.4" y="133.8" class="num b tA s5" text-anchor="end">√85 ≈ 9.220</text>
</svg>
:::

যেহেতু $80<85<98$, তাই $\sqrt{80}<\sqrt{85}<\sqrt{98}$, অর্থাৎ $PB<PC<PA$।

**উত্তর:** সবচেয়ে নিকটবর্তী বিন্দু $B(7,6)$ এবং সবচেয়ে দূরবর্তী বিন্দু $A(10,5)$।
:::

::: q ৯
$P(x,y)$ বিন্দু থেকে $y$ অক্ষের দূরত্ব এবং $Q(3,2)$ বিন্দুর দূরত্ব সমান। প্রমাণ করো যে, $y^2-4y-6x+13=0$।
:::
::: sol
$P(x,y)$ থেকে $y$ অক্ষের উপর $PM$ লম্ব আঁকি। $M$ বিন্দুটি $y$ অক্ষের উপর এবং $P$ এর সমান উচ্চতায়, তাই $M$ এর স্থানাঙ্ক $(0,y)$।

::: fig চিত্র: $PM=PQ$, এখানে $PM\perp y$-অক্ষ; শর্ত মানে এমন সব বিন্দু ড্যাশ রেখাটির উপর
<svg viewBox="0 0 282 272" width="290" class="anim">
<path d="M36 26V242M60 26V242M84 26V242M108 26V242M132 26V242M156 26V242M180 26V242M204 26V242M228 26V242M252 26V242M36 242H252M36 218H252M36 194H252M36 170H252M36 146H252M36 122H252M36 98H252M36 74H252M36 50H252M36 26H252" class="grid"/>
<line x1="28" y1="194" x2="260" y2="194" class="axis arrow2"/>
<line x1="84" y1="250" x2="84" y2="18" class="axis arrow2"/>
<text x="265" y="198" class="lbl">X</text><text x="25" y="198" class="lbl" text-anchor="end">X′</text>
<text x="84" y="13" class="lbl" text-anchor="middle">Y</text><text x="84" y="263" class="lbl" text-anchor="middle">Y′</text>
<polyline points="169.0,230.0 162.2,224.0 156.0,218.0 150.2,212.0 145.0,206.0 140.2,200.0 136.0,194.0 132.2,188.0 129.0,182.0 126.2,176.0 124.0,170.0 122.2,164.0 121.0,158.0 120.2,152.0 120.0,146.0 120.2,140.0 121.0,134.0 122.2,128.0 124.0,122.0 126.2,116.0 129.0,110.0 132.2,104.0 136.0,98.0 140.2,92.0 145.0,86.0 150.2,80.0 156.0,74.0 162.2,68.0 169.0,62.0 176.2,56.0 184.0,50.0 192.2,44.0 201.0,38.0" class="dash aux thin s6"/>
<text x="80" y="207" class="lbl small" text-anchor="end">O</text>
<line x1="184" y1="50" x2="84" y2="50" pathLength="1" class="draw hl s3"/>
<line x1="184" y1="50" x2="156" y2="146" pathLength="1" class="draw hl s4"/>
<circle cx="156" cy="146" r="3" class="dot s1"/>
<text x="164" y="151" class="num b s1" text-anchor="start">Q(3, 2)</text>
<circle cx="184" cy="50" r="3" class="dot s2"/>
<text x="193" y="56" class="num b s2" text-anchor="start">P(x, y)</text>
<circle cx="84" cy="50" r="3" class="dot s3"/>
<text x="78" y="43" class="num b s3" text-anchor="end">M(0, y)</text>
<text x="132" y="43" class="lbl tB s3" text-anchor="middle">PM</text><text x="177.4" y="106" class="lbl tB s4" text-anchor="start">PQ</text>
<path d="M84 59h9v-9" class="thin s3"/>
</svg>
:::

$P$ থেকে $y$ অক্ষের দূরত্ব,
$$PM=\sqrt{(x-0)^2+(y-y)^2}=\sqrt{x^2}$$
$P$ থেকে $Q(3,2)$ এর দূরত্ব,
$$PQ=\sqrt{(x-3)^2+(y-2)^2}$$
প্রশ্নমতে $PQ=PM$।
$$\begin{aligned}
&\sqrt{(x-3)^2+(y-2)^2}=\sqrt{x^2} \\
\Rightarrow\ & (x-3)^2+(y-2)^2=x^2 \qquad [\text{উভয়পক্ষকে বর্গ করে}] \\
\Rightarrow\ & x^2-6x+9+y^2-4y+4=x^2 \\
\Rightarrow\ & y^2-4y-6x+9+4=0 \qquad [\text{উভয়পক্ষ থেকে } x^2 \text{ বাদ দিয়ে}] \\
\Rightarrow\ & y^2-4y-6x+13=0
\end{aligned}$$
$\therefore y^2-4y-6x+13=0$ **(প্রমাণিত)**
:::
