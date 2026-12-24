## অনুশীলনী ১১.২

::: tip এই অনুশীলনীতে যা যা লাগবে
- **দূরত্ব সূত্র:** $A(x_1,y_1)$ ও $B(x_2,y_2)$ হলে $AB=\sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$
- **পদ্ধতি ১ (বাহু থেকে):** $s=\dfrac{a+b+c}{2}$ হলে ক্ষেত্রফল $=\sqrt{s(s-a)(s-b)(s-c)}$
- **পদ্ধতি ২ (শীর্ষ থেকে):** শীর্ষগুলো **ঘড়ির কাঁটার বিপরীত দিকে** নিয়ে ক্ষেত্রফল $=\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}$, অর্থাৎ $\dfrac12(x_1y_2+x_2y_3+x_3y_1-x_2y_1-x_3y_2-x_1y_3)$
- **চতুর্ভুজ চেনা:** বিপরীত বাহু সমান হলে সামান্তরিক; সামান্তরিকের একটি কোণ সমকোণ হলে আয়তক্ষেত্র।
:::

::: q ১
$A(-2,0)$, $B(5,0)$ এবং $C(1,4)$ যথাক্রমে $\triangle ABC$ এর শীর্ষবিন্দু।

(ক) $AB$, $BC$, $CA$ বাহুর দৈর্ঘ্য এবং $\triangle ABC$ এর পরিসীমা নির্ণয় করো।

(খ) ত্রিভুজটির ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: $\triangle ABC$ (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="0 0 390 260" width="360" class="anim">
<line x1="26" y1="234" x2="26" y2="26" class="grid"/>
<line x1="52" y1="234" x2="52" y2="26" class="grid"/>
<line x1="78" y1="234" x2="78" y2="26" class="grid"/>
<line x1="104" y1="234" x2="104" y2="26" class="grid"/>
<line x1="130" y1="234" x2="130" y2="26" class="grid"/>
<line x1="156" y1="234" x2="156" y2="26" class="grid"/>
<line x1="182" y1="234" x2="182" y2="26" class="grid"/>
<line x1="208" y1="234" x2="208" y2="26" class="grid"/>
<line x1="234" y1="234" x2="234" y2="26" class="grid"/>
<line x1="260" y1="234" x2="260" y2="26" class="grid"/>
<line x1="286" y1="234" x2="286" y2="26" class="grid"/>
<line x1="312" y1="234" x2="312" y2="26" class="grid"/>
<line x1="338" y1="234" x2="338" y2="26" class="grid"/>
<line x1="364" y1="234" x2="364" y2="26" class="grid"/>
<line x1="26" y1="234" x2="364" y2="234" class="grid"/>
<line x1="26" y1="208" x2="364" y2="208" class="grid"/>
<line x1="26" y1="182" x2="364" y2="182" class="grid"/>
<line x1="26" y1="156" x2="364" y2="156" class="grid"/>
<line x1="26" y1="130" x2="364" y2="130" class="grid"/>
<line x1="26" y1="104" x2="364" y2="104" class="grid"/>
<line x1="26" y1="78" x2="364" y2="78" class="grid"/>
<line x1="26" y1="52" x2="364" y2="52" class="grid"/>
<line x1="26" y1="26" x2="364" y2="26" class="grid"/>
<polygon points="104,182 286,182 182,78" class="fillA s5 nostroke"/>
<line x1="16" y1="182" x2="374" y2="182" class="axis arrow2"/>
<line x1="156" y1="244" x2="156" y2="16" class="axis arrow2"/>
<text x="382" y="187" class="lbl" text-anchor="middle">X</text>
<text x="8" y="187" class="lbl" text-anchor="middle">X′</text>
<text x="169" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="170" y="252" class="lbl" text-anchor="middle">Y′</text>
<text x="151" y="196" class="lbl" text-anchor="end">O</text>
<line x1="104" y1="182" x2="286" y2="182" pathLength="1" class="draw thick sA s2"/>
<line x1="286" y1="182" x2="182" y2="78" pathLength="1" class="draw thick sB s3"/>
<line x1="182" y1="78" x2="104" y2="182" pathLength="1" class="draw thick sC s4"/>
<circle cx="104" cy="182" r="3.2" class="dot s1"/>
<text x="98" y="173" class="num b s1" text-anchor="end">A(−2, 0)</text>
<circle cx="286" cy="182" r="3.2" class="dot s1"/>
<text x="294" y="173" class="num b s1" text-anchor="start">B(5, 0)</text>
<circle cx="182" cy="78" r="3.2" class="dot s1"/>
<text x="190" y="70" class="num b s1" text-anchor="start">C(1, 4)</text>
<text x="195.0" y="201.5" class="num tA s2" text-anchor="middle">7</text>
<text x="245.7" y="124.8" class="num tB s3" text-anchor="start">4√2</text>
<text x="133.9" y="124.8" class="num tC s4" text-anchor="end">5</text>
</svg>
:::

**(ক)** দূরত্ব সূত্র থেকে পাই,

$$\begin{aligned}
AB &= \sqrt{(5+2)^2+(0-0)^2}=\sqrt{7^2}=7 \\
BC &= \sqrt{(1-5)^2+(4-0)^2}=\sqrt{16+16}=\sqrt{32}=4\sqrt2 \\
CA &= \sqrt{(-2-1)^2+(0-4)^2}=\sqrt{9+16}=\sqrt{25}=5
\end{aligned}$$

$$\begin{aligned}
\therefore \text{পরিসীমা} &= AB+BC+CA \\
&= 7+4\sqrt2+5 \\
&= 12+4\sqrt2 \approx 17.657
\end{aligned}$$

**উত্তর:** $AB=7$ একক, $BC=4\sqrt2$ একক, $CA=5$ একক; পরিসীমা $12+4\sqrt2$ একক ($\approx 17.657$ একক)।

**(খ)** ধরি, $a=BC=4\sqrt2$, $b=CA=5$, $c=AB=7$। অর্ধপরিসীমা

$$s=\frac{12+4\sqrt2}{2}=6+2\sqrt2$$

$$\begin{aligned}
s-a &= 6+2\sqrt2-4\sqrt2=6-2\sqrt2 \\
s-b &= 6+2\sqrt2-5=2\sqrt2+1 \\
s-c &= 6+2\sqrt2-7=2\sqrt2-1
\end{aligned}$$

$$\begin{aligned}
\therefore \text{ক্ষেত্রফল} &= \sqrt{s(s-a)(s-b)(s-c)} \\
&= \sqrt{(6+2\sqrt2)(6-2\sqrt2)(2\sqrt2+1)(2\sqrt2-1)} \\
&= \sqrt{(36-8)(8-1)} \\
&= \sqrt{28\times7}=\sqrt{196}=14
\end{aligned}$$

**যাচাই:** $AB$ বাহু $x$ অক্ষের উপর, তাই ভূমি $AB=7$ এবং উচ্চতা $=C$ এর কোটি $=4$। ক্ষেত্রফল $=\dfrac12\times7\times4=14$, মিলে গেছে।

**উত্তর:** $14$ বর্গ একক।
:::

::: q ২
নিচের প্রতিক্ষেত্রে $ABC$ ত্রিভুজের ক্ষেত্রফল নির্ণয় করো।

(ক) $A(2,3)$, $B(5,6)$ এবং $C(-1,4)$

(খ) $A(5,2)$, $B(1,6)$ এবং $C(-2,-3)$
:::
::: sol
শীর্ষের স্থানাঙ্ক দেওয়া আছে, তাই পদ্ধতি ২ সবচেয়ে সহজ। আগে বিন্দুগুলো বসিয়ে দেখে নাও, ক্রমটি ঘড়ির কাঁটার বিপরীত দিকে কি না।

**(ক)**

::: fig চিত্র: ২ (ক) এর $\triangle ABC$; $A\to B\to C$ ঘড়ির কাঁটার বিপরীত দিকে
<svg viewBox="0 0 388 268" width="340" class="anim">
<line x1="26" y1="242" x2="26" y2="26" class="grid"/>
<line x1="50" y1="242" x2="50" y2="26" class="grid"/>
<line x1="74" y1="242" x2="74" y2="26" class="grid"/>
<line x1="98" y1="242" x2="98" y2="26" class="grid"/>
<line x1="122" y1="242" x2="122" y2="26" class="grid"/>
<line x1="146" y1="242" x2="146" y2="26" class="grid"/>
<line x1="170" y1="242" x2="170" y2="26" class="grid"/>
<line x1="194" y1="242" x2="194" y2="26" class="grid"/>
<line x1="218" y1="242" x2="218" y2="26" class="grid"/>
<line x1="242" y1="242" x2="242" y2="26" class="grid"/>
<line x1="266" y1="242" x2="266" y2="26" class="grid"/>
<line x1="290" y1="242" x2="290" y2="26" class="grid"/>
<line x1="314" y1="242" x2="314" y2="26" class="grid"/>
<line x1="338" y1="242" x2="338" y2="26" class="grid"/>
<line x1="362" y1="242" x2="362" y2="26" class="grid"/>
<line x1="26" y1="242" x2="362" y2="242" class="grid"/>
<line x1="26" y1="218" x2="362" y2="218" class="grid"/>
<line x1="26" y1="194" x2="362" y2="194" class="grid"/>
<line x1="26" y1="170" x2="362" y2="170" class="grid"/>
<line x1="26" y1="146" x2="362" y2="146" class="grid"/>
<line x1="26" y1="122" x2="362" y2="122" class="grid"/>
<line x1="26" y1="98" x2="362" y2="98" class="grid"/>
<line x1="26" y1="74" x2="362" y2="74" class="grid"/>
<line x1="26" y1="50" x2="362" y2="50" class="grid"/>
<line x1="26" y1="26" x2="362" y2="26" class="grid"/>
<polygon points="194,146 266,74 122,122" class="fillA s5 nostroke"/>
<line x1="16" y1="218" x2="372" y2="218" class="axis arrow2"/>
<line x1="146" y1="252" x2="146" y2="16" class="axis arrow2"/>
<text x="380" y="223" class="lbl" text-anchor="middle">X</text>
<text x="8" y="223" class="lbl" text-anchor="middle">X′</text>
<text x="159" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="160" y="260" class="lbl" text-anchor="middle">Y′</text>
<text x="141" y="232" class="lbl" text-anchor="end">O</text>
<line x1="194" y1="146" x2="266" y2="74" pathLength="1" class="draw thick sA s2"/>
<line x1="266" y1="74" x2="122" y2="122" pathLength="1" class="draw thick sB s3"/>
<line x1="122" y1="122" x2="194" y2="146" pathLength="1" class="draw thick sC s4"/>
<circle cx="194" cy="146" r="3.2" class="dot s1"/>
<text x="202" y="160" class="num b s1" text-anchor="start">A(2, 3)</text>
<circle cx="266" cy="74" r="3.2" class="dot s2"/>
<text x="274" y="67" class="num b s2" text-anchor="start">B(5, 6)</text>
<circle cx="122" cy="122" r="3.2" class="dot s3"/>
<text x="114" y="115" class="num b s3" text-anchor="end">C(−1, 4)</text>
</svg>
:::

চিত্রে $A,B,C$ ঘড়ির কাঁটার বিপরীত দিকে আছে।

$$\begin{aligned}
\triangle ABC \text{ এর ক্ষেত্রফল} &= \frac12\begin{vmatrix}2&5&-1&2\\3&6&4&3\end{vmatrix} \\
&= \frac12\{(2\cdot6+5\cdot4+(-1)\cdot3) \\
&\qquad -(5\cdot3+(-1)\cdot6+2\cdot4)\} \\
&= \frac12\{(12+20-3)-(15-6+8)\} \\
&= \frac12(29-17)=\frac12\times12=6
\end{aligned}$$

**উত্তর:** $6$ বর্গ একক।

**(খ)**

::: fig চিত্র: ২ (খ) এর $\triangle ABC$; $A\to B\to C$ ঘড়ির কাঁটার বিপরীত দিকে
<svg viewBox="0 0 360 316" width="320" class="anim">
<line x1="26" y1="290" x2="26" y2="26" class="grid"/>
<line x1="48" y1="290" x2="48" y2="26" class="grid"/>
<line x1="70" y1="290" x2="70" y2="26" class="grid"/>
<line x1="92" y1="290" x2="92" y2="26" class="grid"/>
<line x1="114" y1="290" x2="114" y2="26" class="grid"/>
<line x1="136" y1="290" x2="136" y2="26" class="grid"/>
<line x1="158" y1="290" x2="158" y2="26" class="grid"/>
<line x1="180" y1="290" x2="180" y2="26" class="grid"/>
<line x1="202" y1="290" x2="202" y2="26" class="grid"/>
<line x1="224" y1="290" x2="224" y2="26" class="grid"/>
<line x1="246" y1="290" x2="246" y2="26" class="grid"/>
<line x1="268" y1="290" x2="268" y2="26" class="grid"/>
<line x1="290" y1="290" x2="290" y2="26" class="grid"/>
<line x1="312" y1="290" x2="312" y2="26" class="grid"/>
<line x1="334" y1="290" x2="334" y2="26" class="grid"/>
<line x1="26" y1="290" x2="334" y2="290" class="grid"/>
<line x1="26" y1="268" x2="334" y2="268" class="grid"/>
<line x1="26" y1="246" x2="334" y2="246" class="grid"/>
<line x1="26" y1="224" x2="334" y2="224" class="grid"/>
<line x1="26" y1="202" x2="334" y2="202" class="grid"/>
<line x1="26" y1="180" x2="334" y2="180" class="grid"/>
<line x1="26" y1="158" x2="334" y2="158" class="grid"/>
<line x1="26" y1="136" x2="334" y2="136" class="grid"/>
<line x1="26" y1="114" x2="334" y2="114" class="grid"/>
<line x1="26" y1="92" x2="334" y2="92" class="grid"/>
<line x1="26" y1="70" x2="334" y2="70" class="grid"/>
<line x1="26" y1="48" x2="334" y2="48" class="grid"/>
<line x1="26" y1="26" x2="334" y2="26" class="grid"/>
<polygon points="246,158 158,70 92,268" class="fillA s5 nostroke"/>
<line x1="16" y1="202" x2="344" y2="202" class="axis arrow2"/>
<line x1="136" y1="300" x2="136" y2="16" class="axis arrow2"/>
<text x="352" y="207" class="lbl" text-anchor="middle">X</text>
<text x="8" y="207" class="lbl" text-anchor="middle">X′</text>
<text x="149" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="150" y="308" class="lbl" text-anchor="middle">Y′</text>
<text x="131" y="216" class="lbl" text-anchor="end">O</text>
<line x1="246" y1="158" x2="158" y2="70" pathLength="1" class="draw thick sA s2"/>
<line x1="158" y1="70" x2="92" y2="268" pathLength="1" class="draw thick sB s3"/>
<line x1="92" y1="268" x2="246" y2="158" pathLength="1" class="draw thick sC s4"/>
<circle cx="246" cy="158" r="3.2" class="dot s1"/>
<text x="254" y="152" class="num b s1" text-anchor="start">A(5, 2)</text>
<circle cx="158" cy="70" r="3.2" class="dot s2"/>
<text x="166" y="62" class="num b s2" text-anchor="start">B(1, 6)</text>
<circle cx="92" cy="268" r="3.2" class="dot s3"/>
<text x="84" y="273" class="num b s3" text-anchor="end">C(−2, −3)</text>
</svg>
:::

এখানেও $A,B,C$ ঘড়ির কাঁটার বিপরীত দিকে আছে।

$$\begin{aligned}
\triangle ABC \text{ এর ক্ষেত্রফল} &= \frac12\begin{vmatrix}5&1&-2&5\\2&6&-3&2\end{vmatrix} \\
&= \frac12\{(5\cdot6+1\cdot(-3)+(-2)\cdot2) \\
&\qquad -(1\cdot2+(-2)\cdot6+5\cdot(-3))\} \\
&= \frac12\{(30-3-4)-(2-12-15)\} \\
&= \frac12(23+25)=\frac12\times48=24
\end{aligned}$$

**উত্তর:** $24$ বর্গ একক।
:::

::: q ৩
দেখাও যে, $A(1,1)$, $B(4,4)$, $C(4,8)$ এবং $D(1,5)$ বিন্দুগুলো একটি সামান্তরিকের শীর্ষবিন্দু। $AC$ ও $BD$ কর্ণের দৈর্ঘ্য নির্ণয় করো। সামান্তরিকটির ক্ষেত্রফল ত্রিভুজের মাধ্যমে তিন দশমিক স্থান পর্যন্ত নির্ণয় করো।
:::
::: sol
::: fig চিত্র: সামান্তরিক $ABCD$ ও তার দুই কর্ণ
<svg viewBox="0 0 332 332" width="320" class="anim">
<line x1="26" y1="306" x2="26" y2="26" class="grid"/>
<line x1="54" y1="306" x2="54" y2="26" class="grid"/>
<line x1="82" y1="306" x2="82" y2="26" class="grid"/>
<line x1="110" y1="306" x2="110" y2="26" class="grid"/>
<line x1="138" y1="306" x2="138" y2="26" class="grid"/>
<line x1="166" y1="306" x2="166" y2="26" class="grid"/>
<line x1="194" y1="306" x2="194" y2="26" class="grid"/>
<line x1="222" y1="306" x2="222" y2="26" class="grid"/>
<line x1="250" y1="306" x2="250" y2="26" class="grid"/>
<line x1="278" y1="306" x2="278" y2="26" class="grid"/>
<line x1="306" y1="306" x2="306" y2="26" class="grid"/>
<line x1="26" y1="306" x2="306" y2="306" class="grid"/>
<line x1="26" y1="278" x2="306" y2="278" class="grid"/>
<line x1="26" y1="250" x2="306" y2="250" class="grid"/>
<line x1="26" y1="222" x2="306" y2="222" class="grid"/>
<line x1="26" y1="194" x2="306" y2="194" class="grid"/>
<line x1="26" y1="166" x2="306" y2="166" class="grid"/>
<line x1="26" y1="138" x2="306" y2="138" class="grid"/>
<line x1="26" y1="110" x2="306" y2="110" class="grid"/>
<line x1="26" y1="82" x2="306" y2="82" class="grid"/>
<line x1="26" y1="54" x2="306" y2="54" class="grid"/>
<line x1="26" y1="26" x2="306" y2="26" class="grid"/>
<polygon points="110,250 194,166 110,138" class="fillA s6 nostroke"/>
<polygon points="194,166 194,54 110,138" class="fillC s6 nostroke"/>
<line x1="16" y1="278" x2="316" y2="278" class="axis arrow2"/>
<line x1="82" y1="316" x2="82" y2="16" class="axis arrow2"/>
<text x="324" y="283" class="lbl" text-anchor="middle">X</text>
<text x="8" y="283" class="lbl" text-anchor="middle">X′</text>
<text x="95" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="96" y="324" class="lbl" text-anchor="middle">Y′</text>
<text x="77" y="292" class="lbl" text-anchor="end">O</text>
<line x1="110" y1="250" x2="194" y2="166" pathLength="1" class="draw thick sA s2"/>
<line x1="110" y1="138" x2="194" y2="54" pathLength="1" class="draw thick sA s2"/>
<line x1="194" y1="166" x2="194" y2="54" pathLength="1" class="draw thick sB s3"/>
<line x1="110" y1="250" x2="110" y2="138" pathLength="1" class="draw thick sB s3"/>
<line x1="110" y1="250" x2="194" y2="54" class="dash sC s4"/>
<line x1="194" y1="166" x2="110" y2="138" class="dash sD s5"/>
<circle cx="110" cy="250" r="3.2" class="dot s1"/>
<text x="118" y="264" class="num b s1" text-anchor="start">A(1, 1)</text>
<circle cx="194" cy="166" r="3.2" class="dot s1"/>
<text x="202" y="178" class="num b s1" text-anchor="start">B(4, 4)</text>
<circle cx="194" cy="54" r="3.2" class="dot s1"/>
<text x="202" y="48" class="num b s1" text-anchor="start">C(4, 8)</text>
<circle cx="110" cy="138" r="3.2" class="dot s1"/>
<text x="103" y="130" class="num b s1" text-anchor="end">D(1, 5)</text>
<text x="159.0" y="216.4" class="num tA s2" text-anchor="start">3√2</text>
<text x="201.0" y="110" class="num tB s3" text-anchor="start">4</text>
<text x="103.0" y="198.2" class="num tB s3" text-anchor="end">4</text>
</svg>
:::

**সামান্তরিক দেখানো:** $ABCD$ চতুর্ভুজের চার বাহুর দৈর্ঘ্য

$$\begin{aligned}
AB &= \sqrt{(4-1)^2+(4-1)^2}=\sqrt{9+9}=\sqrt{18}=3\sqrt2 \\
BC &= \sqrt{(4-4)^2+(8-4)^2}=\sqrt{0+16}=4 \\
CD &= \sqrt{(1-4)^2+(5-8)^2}=\sqrt{9+9}=\sqrt{18}=3\sqrt2 \\
DA &= \sqrt{(1-1)^2+(1-5)^2}=\sqrt{0+16}=4
\end{aligned}$$

$\therefore AB=CD$ এবং $BC=DA$, অর্থাৎ চতুর্ভুজটির বিপরীত বাহুগুলো পরস্পর সমান।

$\therefore ABCD$ একটি সামান্তরিক। **(দেখানো হলো)**

**কর্ণের দৈর্ঘ্য:**

$$\begin{aligned}
AC &= \sqrt{(4-1)^2+(8-1)^2}=\sqrt{9+49}=\sqrt{58}\approx 7.616 \\
BD &= \sqrt{(1-4)^2+(5-4)^2}=\sqrt{9+1}=\sqrt{10}\approx 3.162
\end{aligned}$$

**ক্ষেত্রফল:** কর্ণ $BD$ সামান্তরিকটিকে দুইটি সর্বসম ত্রিভুজে ভাগ করে। তাই সামান্তরিকের ক্ষেত্রফল $=2\times\triangle ABD$ এর ক্ষেত্রফল।

$\triangle ABD$-এ $AB=3\sqrt2\approx4.2426$, $DA=4$, $BD=\sqrt{10}\approx3.1623$। অর্ধপরিসীমা

$$s\approx\frac{4.2426+4+3.1623}{2}=\frac{11.4049}{2}=5.70245$$

$$\begin{aligned}
s-AB &\approx 5.70245-4.2426=1.45985 \\
s-DA &\approx 5.70245-4=1.70245 \\
s-BD &\approx 5.70245-3.1623=2.54015
\end{aligned}$$

$$\begin{aligned}
\triangle ABD &= \sqrt{s(s-AB)(s-DA)(s-BD)} \\
&\approx \sqrt{5.70245\times1.45985\times1.70245\times2.54015} \\
&\approx \sqrt{36.000}=6.000
\end{aligned}$$

$\therefore$ সামান্তরিকের ক্ষেত্রফল $\approx2\times6.000=12.000$ বর্গ একক।

**যাচাই (পদ্ধতি ২):** $A,B,C,D$ ঘড়ির কাঁটার বিপরীত দিকে আছে, তাই

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\begin{vmatrix}1&4&4&1&1\\1&4&8&5&1\end{vmatrix} \\
&= \frac12\{(4+32+20+1)-(4+16+8+5)\} \\
&= \frac12(57-33)=12
\end{aligned}$$

অর্থাৎ ক্ষেত্রফল ঠিক $12$; দশমিকের আসন্ন হিসাবও একই মান দিয়েছে।

**উত্তর:** $AC=\sqrt{58}$ একক ($\approx7.616$), $BD=\sqrt{10}$ একক ($\approx3.162$); ক্ষেত্রফল $12.000$ বর্গ একক।
:::
