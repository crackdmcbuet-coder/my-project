::: q ৬
$A, B, C$ তিনটি বিন্দুর স্থানাঙ্ক যথাক্রমে $A(a,a+1)$, $B(-6,-3)$ এবং $C(5,-1)$। $AB$ এর দৈর্ঘ্য $AC$ এর দৈর্ঘ্যের দ্বিগুণ হলে $a$ এর সম্ভাব্য মান এবং $ABC$ ত্রিভুজটির বৈশিষ্ট্য বর্ণনা করো।
:::

::: sol
**ধাপ ১: $AB^2$ ও $AC^2$ নির্ণয়**

দূরত্বের সূত্র $\sqrt{(x_1-x_2)^2+(y_1-y_2)^2}$ থেকে,

$$\begin{aligned}
AB^2 &= \{a-(-6)\}^2+\{(a+1)-(-3)\}^2 \\
&= (a+6)^2+(a+4)^2 \\
&= a^2+12a+36+a^2+8a+16 \\
&= 2a^2+20a+52
\end{aligned}$$

$$\begin{aligned}
AC^2 &= (a-5)^2+\{(a+1)-(-1)\}^2 \\
&= (a-5)^2+(a+2)^2 \\
&= a^2-10a+25+a^2+4a+4 \\
&= 2a^2-6a+29
\end{aligned}$$

**ধাপ ২: শর্ত থেকে $a$ এর মান**

প্রশ্নমতে, $AB=2AC$; উভয়পক্ষ বর্গ করলে $AB^2=4AC^2$।

$$\begin{aligned}
2a^2+20a+52 &= 4(2a^2-6a+29) \\
\text{বা, } 2a^2+20a+52 &= 8a^2-24a+116 \\
\text{বা, } 6a^2-44a+64 &= 0 \\
\text{বা, } 3a^2-22a+32 &= 0 \\
\text{বা, } 3a^2-6a-16a+32 &= 0 \\
\text{বা, } 3a(a-2)-16(a-2) &= 0 \\
\text{বা, } (a-2)(3a-16) &= 0
\end{aligned}$$

$\therefore a=2$ অথবা $a=\dfrac{16}{3}$

$BC$ বাহু $a$ এর ওপর নির্ভর করে না:

$$BC^2=(-6-5)^2+\{-3-(-1)\}^2=121+4=125$$

**ধাপ ৩: $a=2$ হলে ত্রিভুজটির বৈশিষ্ট্য**

তখন $A(2,3)$ এবং

$$\begin{aligned}
AB^2 &= (2+6)^2+(2+4)^2=64+36=100, & AB&=10 \\
AC^2 &= (2-5)^2+(2+2)^2=9+16=25, & AC&=5
\end{aligned}$$

$AB=10$, $AC=5$, $BC=\sqrt{125}=5\sqrt5$ একক; তিনটি বাহুই অসমান, তাই ত্রিভুজটি বিষমবাহু।

আবার, $AB^2+AC^2=100+25=125=BC^2$

$\therefore$ পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুসারে $\angle BAC=90^\circ$, অর্থাৎ ত্রিভুজটি **সমকোণী** এবং এর অতিভুজ $BC$।

ক্ষেত্রফল $=\dfrac12\times AB\times AC=\dfrac12\times10\times5=25$ বর্গ একক।

::: fig চিত্র: $a=2$ হলে $\triangle ABC$ সমকোণী, $\angle A=90^\circ$
<svg viewBox="0 0 428 260" width="428" class="anim">
<line x1="22" y1="238" x2="22" y2="22" class="grid"/>
<line x1="46" y1="238" x2="46" y2="22" class="grid"/>
<line x1="70" y1="238" x2="70" y2="22" class="grid"/>
<line x1="94" y1="238" x2="94" y2="22" class="grid"/>
<line x1="118" y1="238" x2="118" y2="22" class="grid"/>
<line x1="142" y1="238" x2="142" y2="22" class="grid"/>
<line x1="166" y1="238" x2="166" y2="22" class="grid"/>
<line x1="190" y1="238" x2="190" y2="22" class="grid"/>
<line x1="214" y1="238" x2="214" y2="22" class="grid"/>
<line x1="238" y1="238" x2="238" y2="22" class="grid"/>
<line x1="262" y1="238" x2="262" y2="22" class="grid"/>
<line x1="286" y1="238" x2="286" y2="22" class="grid"/>
<line x1="310" y1="238" x2="310" y2="22" class="grid"/>
<line x1="334" y1="238" x2="334" y2="22" class="grid"/>
<line x1="358" y1="238" x2="358" y2="22" class="grid"/>
<line x1="382" y1="238" x2="382" y2="22" class="grid"/>
<line x1="406" y1="238" x2="406" y2="22" class="grid"/>
<line x1="22" y1="238" x2="406" y2="238" class="grid"/>
<line x1="22" y1="214" x2="406" y2="214" class="grid"/>
<line x1="22" y1="190" x2="406" y2="190" class="grid"/>
<line x1="22" y1="166" x2="406" y2="166" class="grid"/>
<line x1="22" y1="142" x2="406" y2="142" class="grid"/>
<line x1="22" y1="118" x2="406" y2="118" class="grid"/>
<line x1="22" y1="94" x2="406" y2="94" class="grid"/>
<line x1="22" y1="70" x2="406" y2="70" class="grid"/>
<line x1="22" y1="46" x2="406" y2="46" class="grid"/>
<line x1="22" y1="22" x2="406" y2="22" class="grid"/>
<polygon points="262,70 70,214 334,166" class="fillA nostroke s7"/>
<line x1="14" y1="142" x2="414" y2="142" class="axis arrow2"/>
<line x1="214" y1="246" x2="214" y2="14" class="axis arrow2"/>
<text x="418" y="134" class="lbl" text-anchor="middle">X</text>
<text x="227" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="209" y="156" class="lbl small" text-anchor="end">O</text>
<line x1="262" y1="70" x2="70" y2="214" pathLength="1" class="draw s4 sA"/>
<line x1="70" y1="214" x2="334" y2="166" pathLength="1" class="draw s5 sA"/>
<line x1="334" y1="166" x2="262" y2="70" pathLength="1" class="draw s6 sA"/>
<circle cx="262" cy="70" r="3" class="dot s1"/>
<text x="262" y="60" class="num b s1" text-anchor="middle">A(2, 3)</text>
<circle cx="70" cy="214" r="3" class="dot s2"/>
<text x="70" y="232" class="num b s2" text-anchor="middle">B(−6, −3)</text>
<circle cx="334" cy="166" r="3" class="dot s3"/>
<text x="342" y="182" class="num b s3" text-anchor="start">C(5, −1)</text>
<path d="M252.4 77.2 L259.6 86.8 L269.2 79.6" class="hl s7"/>
</svg>
:::

**ধাপ ৪: $a=\dfrac{16}{3}$ হলে ত্রিভুজটির বৈশিষ্ট্য**

তখন $a+1=\dfrac{19}{3}$, অর্থাৎ $A\left(\dfrac{16}{3},\dfrac{19}{3}\right)$ এবং

$$\begin{aligned}
AB^2 &= \left(\frac{16}{3}+6\right)^2+\left(\frac{16}{3}+4\right)^2 \\
&= \left(\frac{34}{3}\right)^2+\left(\frac{28}{3}\right)^2=\frac{1156+784}{9}=\frac{1940}{9} \\[4pt]
AC^2 &= \left(\frac{16}{3}-5\right)^2+\left(\frac{16}{3}+2\right)^2 \\
&= \left(\frac{1}{3}\right)^2+\left(\frac{22}{3}\right)^2=\frac{1+484}{9}=\frac{485}{9}
\end{aligned}$$

$\therefore AB=\dfrac{2\sqrt{485}}{3}\approx14.68$, $AC=\dfrac{\sqrt{485}}{3}\approx7.34$, $BC=5\sqrt5\approx11.18$ একক।

তিনটি বাহুই অসমান, তাই এবারও ত্রিভুজটি বিষমবাহু। বৃহত্তম বাহু $AB$, আর

$$BC^2+AC^2=125+\frac{485}{9}=\frac{1610}{9}<\frac{1940}{9}=AB^2$$

$\therefore AB$ এর বিপরীত কোণ $\angle ACB$ স্থূলকোণ, অর্থাৎ ত্রিভুজটি **স্থূলকোণী**।

::: fig চিত্র: $a=\dfrac{16}{3}$ হলে $\triangle ABC$ স্থূলকোণী, $\angle C>90^\circ$
<svg viewBox="0 0 452 332" width="452" class="anim">
<line x1="22" y1="310" x2="22" y2="22" class="grid"/>
<line x1="46" y1="310" x2="46" y2="22" class="grid"/>
<line x1="70" y1="310" x2="70" y2="22" class="grid"/>
<line x1="94" y1="310" x2="94" y2="22" class="grid"/>
<line x1="118" y1="310" x2="118" y2="22" class="grid"/>
<line x1="142" y1="310" x2="142" y2="22" class="grid"/>
<line x1="166" y1="310" x2="166" y2="22" class="grid"/>
<line x1="190" y1="310" x2="190" y2="22" class="grid"/>
<line x1="214" y1="310" x2="214" y2="22" class="grid"/>
<line x1="238" y1="310" x2="238" y2="22" class="grid"/>
<line x1="262" y1="310" x2="262" y2="22" class="grid"/>
<line x1="286" y1="310" x2="286" y2="22" class="grid"/>
<line x1="310" y1="310" x2="310" y2="22" class="grid"/>
<line x1="334" y1="310" x2="334" y2="22" class="grid"/>
<line x1="358" y1="310" x2="358" y2="22" class="grid"/>
<line x1="382" y1="310" x2="382" y2="22" class="grid"/>
<line x1="406" y1="310" x2="406" y2="22" class="grid"/>
<line x1="430" y1="310" x2="430" y2="22" class="grid"/>
<line x1="22" y1="310" x2="430" y2="310" class="grid"/>
<line x1="22" y1="286" x2="430" y2="286" class="grid"/>
<line x1="22" y1="262" x2="430" y2="262" class="grid"/>
<line x1="22" y1="238" x2="430" y2="238" class="grid"/>
<line x1="22" y1="214" x2="430" y2="214" class="grid"/>
<line x1="22" y1="190" x2="430" y2="190" class="grid"/>
<line x1="22" y1="166" x2="430" y2="166" class="grid"/>
<line x1="22" y1="142" x2="430" y2="142" class="grid"/>
<line x1="22" y1="118" x2="430" y2="118" class="grid"/>
<line x1="22" y1="94" x2="430" y2="94" class="grid"/>
<line x1="22" y1="70" x2="430" y2="70" class="grid"/>
<line x1="22" y1="46" x2="430" y2="46" class="grid"/>
<line x1="22" y1="22" x2="430" y2="22" class="grid"/>
<polygon points="342.0,62.0 70,286 334,238" class="fillB nostroke s7"/>
<line x1="14" y1="214" x2="438" y2="214" class="axis arrow2"/>
<line x1="214" y1="318" x2="214" y2="14" class="axis arrow2"/>
<text x="442" y="206" class="lbl" text-anchor="middle">X</text>
<text x="227" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="209" y="228" class="lbl small" text-anchor="end">O</text>
<line x1="342.0" y1="62.0" x2="70" y2="286" pathLength="1" class="draw s4 sA"/>
<line x1="70" y1="286" x2="334" y2="238" pathLength="1" class="draw s5 sA"/>
<line x1="334" y1="238" x2="342.0" y2="62.0" pathLength="1" class="draw s6 sA"/>
<circle cx="342.0" cy="62.0" r="3" class="dot s1"/>
<text x="342.0" y="52.0" class="num b s1" text-anchor="middle">A(16/3, 19/3)</text>
<circle cx="70" cy="286" r="3" class="dot s2"/>
<text x="70" y="304" class="num b s2" text-anchor="middle">B(−6, −3)</text>
<circle cx="334" cy="238" r="3" class="dot s3"/>
<text x="342" y="254" class="num b s3" text-anchor="start">C(5, −1)</text>
<path d="M314.3 241.6 A20 20 0 0 1 334.9 218.0" class="arc s7"/>
</svg>
:::

**উত্তর:** $a=2$ অথবা $a=\dfrac{16}{3}$। $a=2$ হলে $\triangle ABC$ সমকোণী বিষমবাহু ($\angle A=90^\circ$); $a=\dfrac{16}{3}$ হলে $\triangle ABC$ স্থূলকোণী বিষমবাহু ($\angle C$ স্থূলকোণ)।
:::
