::: q ৮
দেখাও যে, $A(2,-3)$, $B(3,-1)$, $C(2,0)$, $D(-1,1)$ এবং $E(-2,-1)$ শীর্ষবিশিষ্ট বহুভুজের ক্ষেত্রফল $11$ বর্গ একক।
:::

::: sol
::: fig চিত্র: পঞ্চভুজ $ABCDE$ (ভাঙা রেখায় তিনটি ত্রিভুজে ভাগ)
<svg viewBox="0 0 404 284" width="404" class="anim">
<line x1="22" y1="262" x2="22" y2="22" class="grid"/>
<line x1="62" y1="262" x2="62" y2="22" class="grid"/>
<line x1="102" y1="262" x2="102" y2="22" class="grid"/>
<line x1="142" y1="262" x2="142" y2="22" class="grid"/>
<line x1="182" y1="262" x2="182" y2="22" class="grid"/>
<line x1="222" y1="262" x2="222" y2="22" class="grid"/>
<line x1="262" y1="262" x2="262" y2="22" class="grid"/>
<line x1="302" y1="262" x2="302" y2="22" class="grid"/>
<line x1="342" y1="262" x2="342" y2="22" class="grid"/>
<line x1="382" y1="262" x2="382" y2="22" class="grid"/>
<line x1="22" y1="262" x2="382" y2="262" class="grid"/>
<line x1="22" y1="222" x2="382" y2="222" class="grid"/>
<line x1="22" y1="182" x2="382" y2="182" class="grid"/>
<line x1="22" y1="142" x2="382" y2="142" class="grid"/>
<line x1="22" y1="102" x2="382" y2="102" class="grid"/>
<line x1="22" y1="62" x2="382" y2="62" class="grid"/>
<line x1="22" y1="22" x2="382" y2="22" class="grid"/>
<polygon points="262,222 302,142 262,102" class="fillA nostroke s11"/>
<polygon points="262,222 262,102 142,62" class="fillB nostroke s12"/>
<polygon points="262,222 142,62 102,142" class="fillC nostroke s13"/>
<line x1="14" y1="102" x2="390" y2="102" class="axis arrow2"/>
<line x1="182" y1="270" x2="182" y2="14" class="axis arrow2"/>
<text x="394" y="94" class="lbl" text-anchor="middle">X</text>
<text x="195" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="187" y="116" class="lbl small" text-anchor="start">O</text>
<line x1="262" y1="222" x2="262" y2="102" class="dash aux s12"/>
<line x1="262" y1="222" x2="142" y2="62" class="dash aux s13"/>
<line x1="262" y1="222" x2="302" y2="142" pathLength="1" class="draw s6 sA"/>
<line x1="302" y1="142" x2="262" y2="102" pathLength="1" class="draw s7 sA"/>
<line x1="262" y1="102" x2="142" y2="62" pathLength="1" class="draw s8 sA"/>
<line x1="142" y1="62" x2="102" y2="142" pathLength="1" class="draw s9 sA"/>
<line x1="102" y1="142" x2="262" y2="222" pathLength="1" class="draw s10 sA"/>
<circle cx="262" cy="222" r="3" class="dot s1"/>
<text x="262" y="241" class="num b s1" text-anchor="middle">A(2, −3)</text>
<circle cx="302" cy="142" r="3" class="dot s2"/>
<text x="312" y="147" class="num b s2" text-anchor="start">B(3, −1)</text>
<circle cx="262" cy="102" r="3" class="dot s3"/>
<text x="270" y="93" class="num b s3" text-anchor="start">C(2, 0)</text>
<circle cx="142" cy="62" r="3" class="dot s4"/>
<text x="142" y="51" class="num b s4" text-anchor="middle">D(−1, 1)</text>
<circle cx="102" cy="142" r="3" class="dot s5"/>
<text x="96" y="158" class="num b s5" text-anchor="end">E(−2, −1)</text>
</svg>
:::

চিত্রে $A, B, C, D, E$ শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে আছে। তাই পঞ্চভুজের ক্ষেত্রফলের সূত্র (পদ্ধতি ২) থেকে,

$$\begin{aligned}
&\text{পঞ্চভুজক্ষেত্র } ABCDE \text{ এর ক্ষেত্রফল} \\
&= \frac12\begin{vmatrix}2&3&2&-1&-2&2\\-3&-1&0&1&-1&-3\end{vmatrix} \\
&= \frac12\{(-2+0+2+1+6)-(-9-2+0-2-2)\} \\
&= \frac12\{7-(-15)\} \\
&= \frac12\times22=11 \text{ বর্গ একক}
\end{aligned}$$

**যাচাই (তিনটি ত্রিভুজে ভাগ করে):**

$$\begin{aligned}
\triangle ABC &= \frac12\begin{vmatrix}2&3&2&2\\-3&-1&0&-3\end{vmatrix}=\frac12\{(-2+0-6)-(-9-2+0)\}=\frac32 \\[4pt]
\triangle ACD &= \frac12\begin{vmatrix}2&2&-1&2\\-3&0&1&-3\end{vmatrix}=\frac12\{(0+2+3)-(-6+0+2)\}=\frac92 \\[4pt]
\triangle ADE &= \frac12\begin{vmatrix}2&-1&-2&2\\-3&1&-1&-3\end{vmatrix}=\frac12\{(2+1+6)-(3-2-2)\}=5
\end{aligned}$$

যোগফল $=\dfrac32+\dfrac92+5=11$ বর্গ একক, একই ফল।

$\therefore$ বহুভুজটির ক্ষেত্রফল $11$ বর্গ একক। **(দেখানো হলো)**
:::

::: q ৯
একটি চতুর্ভুজের চারটি শীর্ষ $A(3,4)$, $B(-4,2)$, $C(6,-1)$ এবং $D(p,3)$ এবং শীর্ষসমূহ ঘড়ির কাঁটার বিপরীত দিকে আবর্তিত। $ABCD$ চতুর্ভুজের ক্ষেত্রফল ত্রিভুজ $ABC$ এর ক্ষেত্রফলের দ্বিগুণ হলে $p$ এর মান নির্ণয় করো।
:::

::: sol
শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে থাকায় সরাসরি পদ্ধতি ২ এর সূত্র বসানো যায়।

**ধাপ ১: $\triangle ABC$ এর ক্ষেত্রফল**

$$\begin{aligned}
\triangle ABC &= \frac12\begin{vmatrix}3&-4&6&3\\4&2&-1&4\end{vmatrix} \\
&= \frac12\{(6+4+24)-(-16+12-3)\} \\
&= \frac12\{34-(-7)\}=\frac{41}{2}\text{ বর্গ একক}
\end{aligned}$$

**ধাপ ২: চতুর্ভুজ $ABCD$ এর ক্ষেত্রফল**

$$\begin{aligned}
ABCD &= \frac12\begin{vmatrix}3&-4&6&p&3\\4&2&-1&3&4\end{vmatrix} \\
&= \frac12\{(6+4+18+4p)-(-16+12-p+9)\} \\
&= \frac12\{(28+4p)-(5-p)\} \\
&= \frac12(5p+23)\text{ বর্গ একক}
\end{aligned}$$

**ধাপ ৩: শর্ত প্রয়োগ**

প্রশ্নমতে, চতুর্ভুজ $ABCD$ এর ক্ষেত্রফল $=2\times\triangle ABC$ এর ক্ষেত্রফল

$$\begin{aligned}
\frac12(5p+23) &= 2\times\frac{41}{2} \\
\text{বা, } 5p+23 &= 82 \\
\text{বা, } 5p &= 59 \\
\therefore p &= \frac{59}{5}
\end{aligned}$$

::: fig চিত্র: $p=\dfrac{59}{5}$ হলে চতুর্ভুজ $ABCD$; কর্ণ $AC$ একে সমান ক্ষেত্রফলের দুটি ত্রিভুজে ভাগ করে
<svg viewBox="0 0 484 242" width="470" class="anim">
<line x1="22" y1="220" x2="22" y2="22" class="grid"/>
<line x1="44" y1="220" x2="44" y2="22" class="grid"/>
<line x1="66" y1="220" x2="66" y2="22" class="grid"/>
<line x1="88" y1="220" x2="88" y2="22" class="grid"/>
<line x1="110" y1="220" x2="110" y2="22" class="grid"/>
<line x1="132" y1="220" x2="132" y2="22" class="grid"/>
<line x1="154" y1="220" x2="154" y2="22" class="grid"/>
<line x1="176" y1="220" x2="176" y2="22" class="grid"/>
<line x1="198" y1="220" x2="198" y2="22" class="grid"/>
<line x1="220" y1="220" x2="220" y2="22" class="grid"/>
<line x1="242" y1="220" x2="242" y2="22" class="grid"/>
<line x1="264" y1="220" x2="264" y2="22" class="grid"/>
<line x1="286" y1="220" x2="286" y2="22" class="grid"/>
<line x1="308" y1="220" x2="308" y2="22" class="grid"/>
<line x1="330" y1="220" x2="330" y2="22" class="grid"/>
<line x1="352" y1="220" x2="352" y2="22" class="grid"/>
<line x1="374" y1="220" x2="374" y2="22" class="grid"/>
<line x1="396" y1="220" x2="396" y2="22" class="grid"/>
<line x1="418" y1="220" x2="418" y2="22" class="grid"/>
<line x1="440" y1="220" x2="440" y2="22" class="grid"/>
<line x1="462" y1="220" x2="462" y2="22" class="grid"/>
<line x1="22" y1="220" x2="462" y2="220" class="grid"/>
<line x1="22" y1="198" x2="462" y2="198" class="grid"/>
<line x1="22" y1="176" x2="462" y2="176" class="grid"/>
<line x1="22" y1="154" x2="462" y2="154" class="grid"/>
<line x1="22" y1="132" x2="462" y2="132" class="grid"/>
<line x1="22" y1="110" x2="462" y2="110" class="grid"/>
<line x1="22" y1="88" x2="462" y2="88" class="grid"/>
<line x1="22" y1="66" x2="462" y2="66" class="grid"/>
<line x1="22" y1="44" x2="462" y2="44" class="grid"/>
<line x1="22" y1="22" x2="462" y2="22" class="grid"/>
<polygon points="220,66 66,110 286,176" class="fillA nostroke s9"/>
<polygon points="220,66 286,176 413.6,88" class="fillB nostroke s10"/>
<line x1="14" y1="154" x2="470" y2="154" class="axis arrow2"/>
<line x1="154" y1="228" x2="154" y2="14" class="axis arrow2"/>
<text x="474" y="146" class="lbl" text-anchor="middle">X</text>
<text x="167" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="149" y="168" class="lbl small" text-anchor="end">O</text>
<line x1="220" y1="66" x2="286" y2="176" class="dash aux s9"/>
<line x1="220" y1="66" x2="66" y2="110" pathLength="1" class="draw s5 sA"/>
<line x1="66" y1="110" x2="286" y2="176" pathLength="1" class="draw s6 sA"/>
<line x1="286" y1="176" x2="413.6" y2="88" pathLength="1" class="draw s7 sA"/>
<line x1="413.6" y1="88" x2="220" y2="66" pathLength="1" class="draw s8 sA"/>
<circle cx="220" cy="66" r="3" class="dot s1"/>
<text x="220" y="56" class="num b s1" text-anchor="middle">A(3, 4)</text>
<circle cx="66" cy="110" r="3" class="dot s2"/>
<text x="50" y="100" class="num b s2" text-anchor="middle">B(−4, 2)</text>
<circle cx="286" cy="176" r="3" class="dot s3"/>
<text x="290" y="194" class="num b s3" text-anchor="middle">C(6, −1)</text>
<circle cx="413.6" cy="88" r="3" class="dot s4"/>
<text x="413.6" y="78" class="num b s4" text-anchor="middle">D(59/5, 3)</text>
</svg>
:::

**যাচাই:** $p=\dfrac{59}{5}$ হলে $ABCD=\dfrac12\left(5\times\dfrac{59}{5}+23\right)=\dfrac12\times82=41$ বর্গ একক, যা $\dfrac{41}{2}$ এর ঠিক দ্বিগুণ। চিত্রেও শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে আছে।

**উত্তর:** $p=\dfrac{59}{5}=11.8$
:::
