::: q ৪
দেখাও যে, $A(0,-1)$, $B(-2,3)$, $C(6,7)$ এবং $D(8,3)$ বিন্দুগুলো একটি আয়তক্ষেত্রের চারটি শীর্ষ। কর্ণদ্বয়ের দৈর্ঘ্য এবং আয়তক্ষেত্রটির ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: আয়তক্ষেত্র $ABCD$ ও তার দুই কর্ণ
<svg viewBox="0 0 460 340" width="400" class="anim">
<line x1="26" y1="314" x2="26" y2="26" class="grid"/>
<line x1="50" y1="314" x2="50" y2="26" class="grid"/>
<line x1="74" y1="314" x2="74" y2="26" class="grid"/>
<line x1="98" y1="314" x2="98" y2="26" class="grid"/>
<line x1="122" y1="314" x2="122" y2="26" class="grid"/>
<line x1="146" y1="314" x2="146" y2="26" class="grid"/>
<line x1="170" y1="314" x2="170" y2="26" class="grid"/>
<line x1="194" y1="314" x2="194" y2="26" class="grid"/>
<line x1="218" y1="314" x2="218" y2="26" class="grid"/>
<line x1="242" y1="314" x2="242" y2="26" class="grid"/>
<line x1="266" y1="314" x2="266" y2="26" class="grid"/>
<line x1="290" y1="314" x2="290" y2="26" class="grid"/>
<line x1="314" y1="314" x2="314" y2="26" class="grid"/>
<line x1="338" y1="314" x2="338" y2="26" class="grid"/>
<line x1="362" y1="314" x2="362" y2="26" class="grid"/>
<line x1="386" y1="314" x2="386" y2="26" class="grid"/>
<line x1="410" y1="314" x2="410" y2="26" class="grid"/>
<line x1="434" y1="314" x2="434" y2="26" class="grid"/>
<line x1="26" y1="314" x2="434" y2="314" class="grid"/>
<line x1="26" y1="290" x2="434" y2="290" class="grid"/>
<line x1="26" y1="266" x2="434" y2="266" class="grid"/>
<line x1="26" y1="242" x2="434" y2="242" class="grid"/>
<line x1="26" y1="218" x2="434" y2="218" class="grid"/>
<line x1="26" y1="194" x2="434" y2="194" class="grid"/>
<line x1="26" y1="170" x2="434" y2="170" class="grid"/>
<line x1="26" y1="146" x2="434" y2="146" class="grid"/>
<line x1="26" y1="122" x2="434" y2="122" class="grid"/>
<line x1="26" y1="98" x2="434" y2="98" class="grid"/>
<line x1="26" y1="74" x2="434" y2="74" class="grid"/>
<line x1="26" y1="50" x2="434" y2="50" class="grid"/>
<line x1="26" y1="26" x2="434" y2="26" class="grid"/>
<polygon points="146,266 98,170 290,74 338,170" class="fillA s6 nostroke"/>
<line x1="16" y1="242" x2="444" y2="242" class="axis arrow2"/>
<line x1="146" y1="324" x2="146" y2="16" class="axis arrow2"/>
<text x="452" y="247" class="lbl" text-anchor="middle">X</text>
<text x="8" y="247" class="lbl" text-anchor="middle">X′</text>
<text x="159" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="160" y="332" class="lbl" text-anchor="middle">Y′</text>
<text x="150" y="237" class="lbl" text-anchor="start">O</text>
<line x1="146" y1="266" x2="98" y2="170" pathLength="1" class="draw thick sA s2"/>
<line x1="290" y1="74" x2="338" y2="170" pathLength="1" class="draw thick sA s2"/>
<line x1="98" y1="170" x2="290" y2="74" pathLength="1" class="draw thick sB s3"/>
<line x1="338" y1="170" x2="146" y2="266" pathLength="1" class="draw thick sB s3"/>
<line x1="146" y1="266" x2="290" y2="74" class="dash sC s4"/>
<line x1="98" y1="170" x2="338" y2="170" class="dash sD s5"/>
<circle cx="146" cy="266" r="3.2" class="dot s1"/>
<text x="155" y="282" class="num b s1" text-anchor="start">A(0, −1)</text>
<circle cx="98" cy="170" r="3.2" class="dot s1"/>
<text x="91" y="163" class="num b s1" text-anchor="end">B(−2, 3)</text>
<circle cx="290" cy="74" r="3.2" class="dot s1"/>
<text x="296" y="66" class="num b s1" text-anchor="start">C(6, 7)</text>
<circle cx="338" cy="170" r="3.2" class="dot s1"/>
<text x="346" y="175" class="num b s1" text-anchor="start">D(8, 3)</text>
<text x="116.0" y="224.0" class="num tA s2" text-anchor="end">2√5</text>
<text x="186.8" y="113.6" class="num tB s3" text-anchor="middle">4√5</text>
<text x="249.2" y="231.2" class="num tB s3" text-anchor="start">4√5</text>
<path d="M103.4 180.7L114.1 175.4L108.7 164.6" class="thin s4"/>
</svg>
:::

**বাহুর দৈর্ঘ্য:**

$$\begin{aligned}
AB &= \sqrt{(-2-0)^2+(3+1)^2}=\sqrt{4+16}=\sqrt{20}=2\sqrt5 \\
BC &= \sqrt{(6+2)^2+(7-3)^2}=\sqrt{64+16}=\sqrt{80}=4\sqrt5 \\
CD &= \sqrt{(8-6)^2+(3-7)^2}=\sqrt{4+16}=\sqrt{20}=2\sqrt5 \\
DA &= \sqrt{(0-8)^2+(-1-3)^2}=\sqrt{64+16}=\sqrt{80}=4\sqrt5
\end{aligned}$$

$\therefore AB=CD$ এবং $BC=DA$। বিপরীত বাহুগুলো সমান, তাই $ABCD$ একটি সামান্তরিক।

**কর্ণের দৈর্ঘ্য:**

$$\begin{aligned}
AC &= \sqrt{(6-0)^2+(7+1)^2}=\sqrt{36+64}=\sqrt{100}=10 \\
BD &= \sqrt{(8+2)^2+(3-3)^2}=\sqrt{100}=10
\end{aligned}$$

**একটি কোণ সমকোণ:** $\triangle ABC$-এ

$$AB^2+BC^2=20+80=100=AC^2$$

পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুযায়ী $\angle ABC=90^\circ$। সামান্তরিকের একটি কোণ সমকোণ হলে সেটি আয়তক্ষেত্র।

$\therefore ABCD$ একটি আয়তক্ষেত্র। **(দেখানো হলো)**

**ক্ষেত্রফল:**

$$\begin{aligned}
\text{ক্ষেত্রফল} &= AB\times BC \\
&= 2\sqrt5\times4\sqrt5 \\
&= 8\times5=40
\end{aligned}$$

**উত্তর:** প্রতিটি কর্ণের দৈর্ঘ্য $10$ একক; ক্ষেত্রফল $40$ বর্গ একক।

::: warn পদ্ধতি ২ দিয়ে যাচাই করলে ক্রম খেয়াল রেখো
চিত্রে $A\to B\to C\to D$ ঘড়ির কাঁটার **দিকে** ঘোরে। তাই ক্রম নিতে হবে $A,D,C,B$:

$$\begin{aligned}
\frac12\begin{vmatrix}0&8&6&-2&0\\-1&3&7&3&-1\end{vmatrix}
&= \frac12\{(0+56+18+2)-(-8+18-14+0)\} \\
&= \frac12(76+4)=40
\end{aligned}$$

$A,B,C,D$ ক্রমে নিলে $-40$ আসত। ক্ষেত্রফল কখনো ঋণাত্মক হয় না।
:::
:::

::: q ৫
তিনটি বিন্দুর স্থানাঙ্ক $A(-2,1)$, $B(10,6)$ এবং $C(a,-6)$। $AB=BC$ হলে $a$ এর সম্ভাব্য মানসমূহ নির্ণয় করো। $a$ এর মানের সাহায্যে যে ত্রিভুজ গঠিত হয় এর ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
**$a$ এর মান:** দূরত্ব সূত্র থেকে

$$\begin{aligned}
AB^2 &= (10+2)^2+(6-1)^2=144+25=169 \\
BC^2 &= (a-10)^2+(-6-6)^2=(a-10)^2+144
\end{aligned}$$

$AB=BC$ বলে $AB^2=BC^2$। সুতরাং

$$\begin{aligned}
(a-10)^2+144 &= 169 \\
(a-10)^2 &= 25 \\
a-10 &= \pm5 \\
a &= 10+5 \ \text{ বা } \ 10-5
\end{aligned}$$

$\therefore a=15$ বা $a=5$। দুইটি মানের জন্য $C$ এর দুইটি অবস্থান, তাই ত্রিভুজও দুইটি।

::: fig চিত্র: $a=5$ হলে $\triangle ABC_1$, $a=15$ হলে $\triangle ABC_2$; দুই ক্ষেত্রেই $AB=BC=13$
<svg viewBox="0 0 532 372" width="480" class="anim">
<line x1="26" y1="346" x2="26" y2="26" class="grid"/>
<line x1="46" y1="346" x2="46" y2="26" class="grid"/>
<line x1="66" y1="346" x2="66" y2="26" class="grid"/>
<line x1="86" y1="346" x2="86" y2="26" class="grid"/>
<line x1="106" y1="346" x2="106" y2="26" class="grid"/>
<line x1="126" y1="346" x2="126" y2="26" class="grid"/>
<line x1="146" y1="346" x2="146" y2="26" class="grid"/>
<line x1="166" y1="346" x2="166" y2="26" class="grid"/>
<line x1="186" y1="346" x2="186" y2="26" class="grid"/>
<line x1="206" y1="346" x2="206" y2="26" class="grid"/>
<line x1="226" y1="346" x2="226" y2="26" class="grid"/>
<line x1="246" y1="346" x2="246" y2="26" class="grid"/>
<line x1="266" y1="346" x2="266" y2="26" class="grid"/>
<line x1="286" y1="346" x2="286" y2="26" class="grid"/>
<line x1="306" y1="346" x2="306" y2="26" class="grid"/>
<line x1="326" y1="346" x2="326" y2="26" class="grid"/>
<line x1="346" y1="346" x2="346" y2="26" class="grid"/>
<line x1="366" y1="346" x2="366" y2="26" class="grid"/>
<line x1="386" y1="346" x2="386" y2="26" class="grid"/>
<line x1="406" y1="346" x2="406" y2="26" class="grid"/>
<line x1="426" y1="346" x2="426" y2="26" class="grid"/>
<line x1="446" y1="346" x2="446" y2="26" class="grid"/>
<line x1="466" y1="346" x2="466" y2="26" class="grid"/>
<line x1="486" y1="346" x2="486" y2="26" class="grid"/>
<line x1="506" y1="346" x2="506" y2="26" class="grid"/>
<line x1="26" y1="346" x2="506" y2="346" class="grid"/>
<line x1="26" y1="326" x2="506" y2="326" class="grid"/>
<line x1="26" y1="306" x2="506" y2="306" class="grid"/>
<line x1="26" y1="286" x2="506" y2="286" class="grid"/>
<line x1="26" y1="266" x2="506" y2="266" class="grid"/>
<line x1="26" y1="246" x2="506" y2="246" class="grid"/>
<line x1="26" y1="226" x2="506" y2="226" class="grid"/>
<line x1="26" y1="206" x2="506" y2="206" class="grid"/>
<line x1="26" y1="186" x2="506" y2="186" class="grid"/>
<line x1="26" y1="166" x2="506" y2="166" class="grid"/>
<line x1="26" y1="146" x2="506" y2="146" class="grid"/>
<line x1="26" y1="126" x2="506" y2="126" class="grid"/>
<line x1="26" y1="106" x2="506" y2="106" class="grid"/>
<line x1="26" y1="86" x2="506" y2="86" class="grid"/>
<line x1="26" y1="66" x2="506" y2="66" class="grid"/>
<line x1="26" y1="46" x2="506" y2="46" class="grid"/>
<line x1="26" y1="26" x2="506" y2="26" class="grid"/>
<polygon points="86,166 326,66 426,306" class="fillB s6 nostroke"/>
<polygon points="86,166 326,66 226,306" class="fillA s4 nostroke"/>
<line x1="16" y1="186" x2="516" y2="186" class="axis arrow2"/>
<line x1="126" y1="356" x2="126" y2="16" class="axis arrow2"/>
<text x="524" y="191" class="lbl" text-anchor="middle">X</text>
<text x="8" y="191" class="lbl" text-anchor="middle">X′</text>
<text x="139" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="140" y="364" class="lbl" text-anchor="middle">Y′</text>
<text x="130" y="201" class="lbl" text-anchor="start">O</text>
<line x1="86" y1="166" x2="326" y2="66" pathLength="1" class="draw thick sD s2"/>
<line x1="326" y1="66" x2="226" y2="306" pathLength="1" class="draw thick sA s3"/>
<line x1="226" y1="306" x2="86" y2="166" pathLength="1" class="draw thick sA s4"/>
<line x1="326" y1="66" x2="426" y2="306" pathLength="1" class="draw thick sB s5"/>
<line x1="426" y1="306" x2="86" y2="166" pathLength="1" class="draw thick sB s6"/>
<circle cx="86" cy="166" r="3.2" class="dot s1"/>
<text x="80" y="158" class="num b s1" text-anchor="end">A(−2, 1)</text>
<circle cx="326" cy="66" r="3.2" class="dot s1"/>
<text x="334" y="58" class="num b s1" text-anchor="start">B(10, 6)</text>
<circle cx="226" cy="306" r="3.2" class="dot s3"/>
<text x="226" y="326" class="num b s3" text-anchor="middle">C₁(5, −6)</text>
<circle cx="426" cy="306" r="3.2" class="dot s5"/>
<text x="426" y="326" class="num b s5" text-anchor="middle">C₂(15, −6)</text>
<text x="198.0" y="104.0" class="num s2" text-anchor="end">13</text>
<text x="282.0" y="158.0" class="num tA s3" text-anchor="end">13</text>
<text x="384.0" y="171.0" class="num tB s5" text-anchor="start">13</text>
</svg>
:::

**ক্ষেত্রফল:** চিত্রে দুই ক্ষেত্রেই $A\to B\to C$ ঘড়ির কাঁটার **দিকে** ঘোরে। তাই ঘড়ির কাঁটার বিপরীত দিকে পেতে ক্রম নিই $A,C,B$।

**$a=5$ হলে** $C(5,-6)$:

$$\begin{aligned}
\triangle ABC &= \frac12\begin{vmatrix}-2&5&10&-2\\1&-6&6&1\end{vmatrix} \\
&= \frac12\{(12+30+10)-(5-60-12)\} \\
&= \frac12(52+67)=\frac{119}{2}=59.5
\end{aligned}$$

**$a=15$ হলে** $C(15,-6)$:

$$\begin{aligned}
\triangle ABC &= \frac12\begin{vmatrix}-2&15&10&-2\\1&-6&6&1\end{vmatrix} \\
&= \frac12\{(12+90+10)-(15-60-12)\} \\
&= \frac12(112+57)=\frac{169}{2}=84.5
\end{aligned}$$

**যাচাই:** $a=15$ হলে $AC^2=(15+2)^2+(-6-1)^2=289+49=338=169+169=AB^2+BC^2$। অর্থাৎ $\angle ABC=90^\circ$, আর ক্ষেত্রফল $=\dfrac12\times13\times13=84.5$।

$a=5$ হলে $AC^2=(5+2)^2+(-6-1)^2=98$, তাই $AC=7\sqrt2$। সমদ্বিবাহু ত্রিভুজটির উচ্চতা $=\sqrt{13^2-\left(\dfrac{7\sqrt2}{2}\right)^2}=\sqrt{\dfrac{289}{2}}=\dfrac{17}{\sqrt2}$ এবং ক্ষেত্রফল $=\dfrac12\times7\sqrt2\times\dfrac{17}{\sqrt2}=59.5$।

**উত্তর:** $a=5$ বা $15$; $a=5$ হলে ক্ষেত্রফল $59.5$ বর্গ একক, $a=15$ হলে ক্ষেত্রফল $84.5$ বর্গ একক।
:::
