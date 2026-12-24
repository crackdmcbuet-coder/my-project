## অনুশীলনী ১১.১

::: tip এই অনুশীলনীতে যা যা লাগবে
- **দূরত্বের সূত্র:** $P(x_1,y_1)$ ও $Q(x_2,y_2)$ হলে $PQ=\sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$ একক।
- **মূলবিন্দু থেকে দূরত্ব:** $(0,0)$ থেকে $(x,y)$ এর দূরত্ব $\sqrt{x^2+y^2}$ একক।
- **অক্ষ থেকে দূরত্ব:** $y$ অক্ষ থেকে $(x,y)$ বিন্দুর দূরত্ব $\lvert x\rvert$ একক।
- **ত্রিভুজ হওয়ার শর্ত:** যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়। সমান হলে বিন্দু তিনটি একই সরলরেখায় থাকে।
- **সমকোণ চেনা:** ত্রিভুজের দুই বাহুর বর্গের সমষ্টি তৃতীয় বাহুর বর্গের সমান হলে তৃতীয় বাহুর বিপরীত কোণটি সমকোণ (পিথাগোরাসের উপপাদ্যের বিপরীত)।
- **চতুর্ভুজ চেনা:** বিপরীত বাহু দুই জোড়া সমান হলে সামান্তরিক; তার একটি কোণ সমকোণ হলে (বা কর্ণদ্বয় সমান হলে) আয়তক্ষেত্র।
:::

::: q ১
প্রতিক্ষেত্রে প্রদত্ত বিন্দুসমূহের মধ্যবর্তী দূরত্ব নির্ণয় করো।

(ক) $(2,3)$ ও $(4,6)$

(খ) $(-3,7)$ ও $(-7,3)$

(গ) $(a,b)$ ও $(b,a)$

(ঘ) $(0,0)$ ও $(\sin\theta,\cos\theta)$

(ঙ) $\left(-\dfrac32,-1\right)$ ও $\left(\dfrac12,2\right)$
:::
::: sol
প্রতিটিতে দূরত্বের সূত্র $\sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$ ব্যবহার করি।

**(ক)**

$$\begin{aligned}
\text{দূরত্ব} &= \sqrt{(4-2)^2+(6-3)^2} \\
&= \sqrt{2^2+3^2} \\
&= \sqrt{4+9}=\sqrt{13}
\end{aligned}$$

**উত্তর:** $\sqrt{13}$ একক

::: fig চিত্র: (ক) $(2,3)$ ও $(4,6)$ — অতিভুজটিই নির্ণেয় দূরত্ব
<svg viewBox="0 0 234 248" width="205" class="anim">
<path d="M36 26V218M60 26V218M84 26V218M108 26V218M132 26V218M156 26V218M180 26V218M204 26V218M36 218H204M36 194H204M36 170H204M36 146H204M36 122H204M36 98H204M36 74H204M36 50H204M36 26H204" class="grid"/>
<line x1="28" y1="194" x2="212" y2="194" class="axis arrow2"/>
<line x1="60" y1="226" x2="60" y2="18" class="axis arrow2"/>
<text x="217" y="198" class="lbl">X</text><text x="25" y="198" class="lbl" text-anchor="end">X′</text>
<text x="60" y="13" class="lbl" text-anchor="middle">Y</text><text x="60" y="239" class="lbl" text-anchor="middle">Y′</text>
<text x="56" y="207" class="lbl small" text-anchor="end">O</text>
<line x1="108" y1="122" x2="156" y2="122" pathLength="1" class="draw aux s2"/>
<line x1="156" y1="122" x2="156" y2="50" pathLength="1" class="draw aux s3"/>
<line x1="108" y1="122" x2="156" y2="50" pathLength="1" class="draw hl thick s4"/>
<circle cx="108" cy="122" r="3" class="dot s1"/>
<text x="101" y="126" class="num b s1" text-anchor="end">P(2, 3)</text>
<circle cx="156" cy="50" r="3" class="dot s1"/>
<text x="164" y="45" class="num b s1" text-anchor="start">Q(4, 6)</text>
<circle cx="156" cy="122" r="3" class="dot s2"/>
<text x="164" y="127" class="num b s2" text-anchor="start">R</text>
<text x="132" y="138" class="num tA s2" text-anchor="middle">2</text><text x="165" y="90" class="num tA s3" text-anchor="start">3</text><text x="124" y="83" class="num b tB s4" text-anchor="end">√13</text>
<path d="M147 122v-9h9" class="thin s3"/>
</svg>
:::

**(খ)**
$$\begin{aligned}
\text{দূরত্ব} &= \sqrt{\{-7-(-3)\}^2+(3-7)^2} \\
&= \sqrt{(-4)^2+(-4)^2} \\
&= \sqrt{16+16}=\sqrt{32}=4\sqrt2
\end{aligned}$$
**উত্তর:** $4\sqrt2$ একক

**(গ)**
$$\begin{aligned}
\text{দূরত্ব} &= \sqrt{(b-a)^2+(a-b)^2} \\
&= \sqrt{(a-b)^2+(a-b)^2} \qquad [\because (b-a)^2=(a-b)^2] \\
&= \sqrt{2(a-b)^2} \\
&= \sqrt2\,\lvert a-b\rvert
\end{aligned}$$
দূরত্ব ঋণাত্মক হয় না, তাই পরম মান চিহ্ন রাখতে হয়। $a>b$ হলে দূরত্ব $\sqrt2(a-b)$, আর $a<b$ হলে $\sqrt2(b-a)$।

**উত্তর:** $\sqrt2\,\lvert a-b\rvert$ একক

**(ঘ)**
$$\begin{aligned}
\text{দূরত্ব} &= \sqrt{(\sin\theta-0)^2+(\cos\theta-0)^2} \\
&= \sqrt{\sin^2\theta+\cos^2\theta} \\
&= \sqrt1=1 \qquad [\because \sin^2\theta+\cos^2\theta=1]
\end{aligned}$$
**উত্তর:** $1$ একক

**(ঙ)**
$$\begin{aligned}
\text{দূরত্ব} &= \sqrt{\left\{\frac12-\left(-\frac32\right)\right\}^2+\{2-(-1)\}^2} \\
&= \sqrt{\left(\frac12+\frac32\right)^2+(2+1)^2} \\
&= \sqrt{2^2+3^2}=\sqrt{13}
\end{aligned}$$
**উত্তর:** $\sqrt{13}$ একক
:::

::: warn
ঋণাত্মক সংখ্যা বিয়োগের সময় বন্ধনী দাও: $-7-(-3)=-7+3=-4$। বন্ধনী ছাড়া $-7-3=-10$ লিখে ফেলা খুব সাধারণ ভুল।
:::

::: q ২
একটি ত্রিভুজের শীর্ষত্রয় যথাক্রমে $A(2,-4)$, $B(-4,4)$ ও $C(3,3)$। ত্রিভুজটি অঙ্কন করো এবং দেখাও যে, এটি একটি সমদ্বিবাহু ত্রিভুজ।
:::
::: sol
ছক কাগজে প্রতি বর্গঘরের বাহুকে $1$ একক ধরে $xy$ সমতলে $A$, $B$, $C$ বিন্দু তিনটি বসিয়ে যোগ করলে $\triangle ABC$ পাওয়া যায়।

::: fig চিত্র: $\triangle ABC$, যার $BC=CA$
<svg viewBox="0 0 306 296" width="290" class="anim">
<path d="M36 26V266M56 26V266M76 26V266M96 26V266M116 26V266M136 26V266M156 26V266M176 26V266M196 26V266M216 26V266M236 26V266M256 26V266M276 26V266M36 266H276M36 246H276M36 226H276M36 206H276M36 186H276M36 166H276M36 146H276M36 126H276M36 106H276M36 86H276M36 66H276M36 46H276M36 26H276" class="grid"/>
<polygon points="196,226 76,66 216,86" class="fillA s7" style="stroke:none"/>
<line x1="28" y1="146" x2="284" y2="146" class="axis arrow2"/>
<line x1="156" y1="274" x2="156" y2="18" class="axis arrow2"/>
<text x="289" y="150" class="lbl">X</text><text x="25" y="150" class="lbl" text-anchor="end">X′</text>
<text x="156" y="13" class="lbl" text-anchor="middle">Y</text><text x="156" y="287" class="lbl" text-anchor="middle">Y′</text>
<text x="160" y="159" class="lbl small" text-anchor="start">O</text>
<line x1="196" y1="226" x2="76" y2="66" pathLength="1" class="draw  s4"/>
<line x1="76" y1="66" x2="216" y2="86" pathLength="1" class="draw hl s5"/>
<line x1="216" y1="86" x2="196" y2="226" pathLength="1" class="draw hl s6"/>
<circle cx="196" cy="226" r="3" class="dot s1"/>
<text x="204" y="238" class="num b s1" text-anchor="start">A(2, −4)</text>
<circle cx="76" cy="66" r="3" class="dot s2"/>
<text x="76" y="57" class="num b s2" text-anchor="middle">B(−4, 4)</text>
<circle cx="216" cy="86" r="3" class="dot s3"/>
<text x="223" y="79" class="num b s3" text-anchor="start">C(3, 3)</text>
<text x="127" y="163" class="num b s4" text-anchor="end">10</text><text x="184" y="72.4" class="num b tB s5" text-anchor="middle">5√2</text><text x="214" y="166" class="num b tB s6" text-anchor="start">5√2</text>
</svg>
:::

দূরত্বের সূত্র থেকে বাহু তিনটির দৈর্ঘ্য:
$$\begin{aligned}
AB &= \sqrt{(-4-2)^2+\{4-(-4)\}^2} \\
&= \sqrt{(-6)^2+8^2}=\sqrt{36+64}=\sqrt{100}=10
\end{aligned}$$
$$\begin{aligned}
BC &= \sqrt{\{3-(-4)\}^2+(3-4)^2} \\
&= \sqrt{7^2+(-1)^2}=\sqrt{49+1}=\sqrt{50}=5\sqrt2
\end{aligned}$$
$$\begin{aligned}
CA &= \sqrt{(2-3)^2+(-4-3)^2} \\
&= \sqrt{(-1)^2+(-7)^2}=\sqrt{1+49}=\sqrt{50}=5\sqrt2
\end{aligned}$$
এখানে $BC+CA=10\sqrt2>10=AB$, তাই বিন্দু তিনটি সত্যিই একটি ত্রিভুজ গঠন করে।

আবার $BC=CA=5\sqrt2$ একক, অর্থাৎ ত্রিভুজটির দুই বাহু সমান।

$\therefore \triangle ABC$ একটি সমদ্বিবাহু ত্রিভুজ। **(দেখানো হলো)**
:::

::: q ৩
$A(2,5)$, $B(-1,1)$ ও $C(2,1)$ একটি ত্রিভুজের শীর্ষত্রয়। ত্রিভুজটি অঙ্কন করো এবং দেখাও যে এটি একটি সমকোণী ত্রিভুজ।
:::
::: sol
ছক কাগজে প্রতি বর্গঘরের বাহুকে $1$ একক ধরে $xy$ সমতলে বিন্দু তিনটি বসিয়ে যোগ করে $\triangle ABC$ আঁকা হলো।

::: fig চিত্র: সমকোণী ত্রিভুজ $ABC$, $\angle C$ সমকোণ
<svg viewBox="0 0 258 248" width="270" class="anim">
<path d="M36 26V218M60 26V218M84 26V218M108 26V218M132 26V218M156 26V218M180 26V218M204 26V218M228 26V218M36 218H228M36 194H228M36 170H228M36 146H228M36 122H228M36 98H228M36 74H228M36 50H228M36 26H228" class="grid"/>
<polygon points="156,50 84,146 156,146" class="fillA s7" style="stroke:none"/>
<line x1="28" y1="170" x2="236" y2="170" class="axis arrow2"/>
<line x1="108" y1="226" x2="108" y2="18" class="axis arrow2"/>
<text x="241" y="174" class="lbl">X</text><text x="25" y="174" class="lbl" text-anchor="end">X′</text>
<text x="108" y="13" class="lbl" text-anchor="middle">Y</text><text x="108" y="239" class="lbl" text-anchor="middle">Y′</text>
<text x="104" y="183" class="lbl small" text-anchor="end">O</text>
<line x1="156" y1="50" x2="84" y2="146" pathLength="1" class="draw hl s4"/>
<line x1="84" y1="146" x2="156" y2="146" pathLength="1" class="draw  s5"/>
<line x1="156" y1="146" x2="156" y2="50" pathLength="1" class="draw  s6"/>
<circle cx="156" cy="50" r="3" class="dot s1"/>
<text x="164" y="46" class="num b s1" text-anchor="start">A(2, 5)</text>
<circle cx="84" cy="146" r="3" class="dot s2"/>
<text x="92" y="162" class="num b s2" text-anchor="end">B(−1, 1)</text>
<circle cx="156" cy="146" r="3" class="dot s3"/>
<text x="164" y="160" class="num b s3" text-anchor="start">C(2, 1)</text>
<text x="124" y="76.92" class="num b tB s4" text-anchor="end">5</text><text x="132" y="162" class="num b s5" text-anchor="middle">3</text><text x="165" y="102" class="num b s6" text-anchor="start">4</text>
<path d="M147 146v-9h9" class="thin s7"/>
</svg>
:::

বাহু তিনটির দৈর্ঘ্য:
$$\begin{aligned}
AB &= \sqrt{(-1-2)^2+(1-5)^2} \\
&= \sqrt{(-3)^2+(-4)^2}=\sqrt{9+16}=\sqrt{25}=5
\end{aligned}$$
$$BC=\sqrt{\{2-(-1)\}^2+(1-1)^2}=\sqrt{3^2+0^2}=3$$
$$CA=\sqrt{(2-2)^2+(5-1)^2}=\sqrt{0^2+4^2}=4$$
সবচেয়ে বড় বাহু $AB$। এর বর্গের সাথে অন্য দুই বাহুর বর্গের সমষ্টি মেলাই:
$$BC^2+CA^2=3^2+4^2=9+16=25=5^2=AB^2$$
পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুসারে $\angle ACB$ সমকোণ এবং $AB$ অতিভুজ।

$\therefore \triangle ABC$ একটি সমকোণী ত্রিভুজ। **(দেখানো হলো)**
:::

::: q ৪
$A(1,2)$, $B(-3,5)$ ও $C(5,-1)$ বিন্দুত্রয় দ্বারা ত্রিভুজ গঠন করা যায় কিনা যাচাই করো।
:::
::: sol
ত্রিভুজ হতে হলে যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় হতে হবে। তাই আগে তিনটি দূরত্ব বের করি।
$$\begin{aligned}
AB &= \sqrt{(-3-1)^2+(5-2)^2} \\
&= \sqrt{(-4)^2+3^2}=\sqrt{16+9}=\sqrt{25}=5
\end{aligned}$$
$$\begin{aligned}
BC &= \sqrt{\{5-(-3)\}^2+(-1-5)^2} \\
&= \sqrt{8^2+(-6)^2}=\sqrt{64+36}=\sqrt{100}=10
\end{aligned}$$
$$\begin{aligned}
AC &= \sqrt{(5-1)^2+(-1-2)^2} \\
&= \sqrt{4^2+(-3)^2}=\sqrt{16+9}=\sqrt{25}=5
\end{aligned}$$
এখন,
$$AB+AC=5+5=10=BC$$
দুটি দূরত্বের সমষ্টি তৃতীয়টির *সমান*, বড় নয়। অর্থাৎ $A$ বিন্দুটি $BC$ রেখাংশের উপরেই আছে; বিন্দু তিনটি একই সরলরেখায় অবস্থিত (সমরেখ)। বিন্দু তিনটি বসালেও তা দেখা যায়।

::: fig চিত্র: $B, A, C$ একই সরলরেখায়
<svg viewBox="0 0 306 256" width="290" class="anim">
<path d="M36 26V226M56 26V226M76 26V226M96 26V226M116 26V226M136 26V226M156 26V226M176 26V226M196 26V226M216 26V226M236 26V226M256 26V226M276 26V226M36 226H276M36 206H276M36 186H276M36 166H276M36 146H276M36 126H276M36 106H276M36 86H276M36 66H276M36 46H276M36 26H276" class="grid"/>
<line x1="28" y1="166" x2="284" y2="166" class="axis arrow2"/>
<line x1="136" y1="234" x2="136" y2="18" class="axis arrow2"/>
<text x="289" y="170" class="lbl">X</text><text x="25" y="170" class="lbl" text-anchor="end">X′</text>
<text x="136" y="13" class="lbl" text-anchor="middle">Y</text><text x="136" y="247" class="lbl" text-anchor="middle">Y′</text>
<text x="132" y="179" class="lbl small" text-anchor="end">O</text>
<line x1="76" y1="66" x2="156" y2="126" pathLength="1" class="draw hl s4"/>
<line x1="156" y1="126" x2="236" y2="186" pathLength="1" class="draw aux s5"/>
<circle cx="156" cy="126" r="3" class="dot s1"/>
<text x="163" y="120" class="num b s1" text-anchor="start">A(1, 2)</text>
<circle cx="76" cy="66" r="3" class="dot s2"/>
<text x="68" y="60" class="num b s2" text-anchor="middle">B(−3, 5)</text>
<circle cx="236" cy="186" r="3" class="dot s3"/>
<text x="238" y="203" class="num b s3" text-anchor="middle">C(5, −1)</text>
<text x="110" y="109" class="num b tB s4" text-anchor="end">5</text><text x="203" y="151" class="num b tA s5" text-anchor="start">5</text>
</svg>
:::

**উত্তর:** বিন্দু তিনটি সমরেখ, তাই এদের দ্বারা ত্রিভুজ গঠন করা যায় না।
:::
