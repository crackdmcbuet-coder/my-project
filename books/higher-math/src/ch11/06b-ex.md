::: q ৭
নিম্নোক্ত চতুর্ভুজসমূহের ক্ষেত্রফল নির্ণয় করো [পদ্ধতি ২ ব্যবহার করো]

(ক) $(0,0),\ (-2,4),\ (6,4),\ (4,1)$

(খ) $(1,4),\ (-4,3),\ (1,-2),\ (4,0)$

(গ) $(0,1),\ (-3,-3),\ (4,3),\ (5,1)$
:::

::: sol
**সূত্র (পদ্ধতি ২):** শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে নিলে

$$\text{চতুর্ভুজের ক্ষেত্রফল}=\frac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_1\\y_1&y_2&y_3&y_4&y_1\end{vmatrix}\text{ বর্গ একক}$$

$$=\frac12(x_1y_2+x_2y_3+x_3y_4+x_4y_1-x_2y_1-x_3y_2-x_4y_3-x_1y_4)\text{ বর্গ একক}$$

তাই আগে বিন্দুগুলো ছক কাগজে বসিয়ে ক্রম দেখে নেব।

**(ক)** ধরি, $A(0,0)$, $B(-2,4)$, $C(6,4)$, $D(4,1)$।

::: fig চিত্র: $(0,0),(-2,4),(6,4),(4,1)$ শীর্ষবিশিষ্ট চতুর্ভুজ $ABCD$
<svg viewBox="0 0 380 268" width="380" class="anim">
<line x1="22" y1="246" x2="22" y2="22" class="grid"/>
<line x1="50" y1="246" x2="50" y2="22" class="grid"/>
<line x1="78" y1="246" x2="78" y2="22" class="grid"/>
<line x1="106" y1="246" x2="106" y2="22" class="grid"/>
<line x1="134" y1="246" x2="134" y2="22" class="grid"/>
<line x1="162" y1="246" x2="162" y2="22" class="grid"/>
<line x1="190" y1="246" x2="190" y2="22" class="grid"/>
<line x1="218" y1="246" x2="218" y2="22" class="grid"/>
<line x1="246" y1="246" x2="246" y2="22" class="grid"/>
<line x1="274" y1="246" x2="274" y2="22" class="grid"/>
<line x1="302" y1="246" x2="302" y2="22" class="grid"/>
<line x1="330" y1="246" x2="330" y2="22" class="grid"/>
<line x1="358" y1="246" x2="358" y2="22" class="grid"/>
<line x1="22" y1="246" x2="358" y2="246" class="grid"/>
<line x1="22" y1="218" x2="358" y2="218" class="grid"/>
<line x1="22" y1="190" x2="358" y2="190" class="grid"/>
<line x1="22" y1="162" x2="358" y2="162" class="grid"/>
<line x1="22" y1="134" x2="358" y2="134" class="grid"/>
<line x1="22" y1="106" x2="358" y2="106" class="grid"/>
<line x1="22" y1="78" x2="358" y2="78" class="grid"/>
<line x1="22" y1="50" x2="358" y2="50" class="grid"/>
<line x1="22" y1="22" x2="358" y2="22" class="grid"/>
<polygon points="134,190 78,78 302,78 246,162" class="fillA nostroke s9"/>
<line x1="14" y1="190" x2="366" y2="190" class="axis arrow2"/>
<line x1="134" y1="254" x2="134" y2="14" class="axis arrow2"/>
<text x="370" y="182" class="lbl" text-anchor="middle">X</text>
<text x="147" y="16" class="lbl" text-anchor="middle">Y</text>
<line x1="134" y1="190" x2="78" y2="78" pathLength="1" class="draw s5 sA"/>
<line x1="78" y1="78" x2="302" y2="78" pathLength="1" class="draw s6 sA"/>
<line x1="302" y1="78" x2="246" y2="162" pathLength="1" class="draw s7 sA"/>
<line x1="246" y1="162" x2="134" y2="190" pathLength="1" class="draw s8 sA"/>
<circle cx="134" cy="190" r="3" class="dot s1"/>
<text x="142" y="207" class="num b s1" text-anchor="start">A(0, 0)</text>
<circle cx="78" cy="78" r="3" class="dot s2"/>
<text x="78" y="68" class="num b s2" text-anchor="middle">B(−2, 4)</text>
<circle cx="302" cy="78" r="3" class="dot s3"/>
<text x="302" y="68" class="num b s3" text-anchor="middle">C(6, 4)</text>
<circle cx="246" cy="162" r="3" class="dot s4"/>
<text x="255" y="172" class="num b s4" text-anchor="start">D(4, 1)</text>
</svg>
:::

চিত্রে $A\to B\to C\to D$ ক্রমটি ঘড়ির কাঁটার **দিকে**। বিপরীত দিকে নিতে ক্রমটি হবে $A(0,0),\ D(4,1),\ C(6,4),\ B(-2,4)$।

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\begin{vmatrix}0&4&6&-2&0\\0&1&4&4&0\end{vmatrix} \\
&= \frac12\{(0+16+24+0)-(0+6-8+0)\} \\
&= \frac12\{40-(-2)\} \\
&= \frac12\times42=21
\end{aligned}$$

$\therefore$ ক্ষেত্রফল $21$ বর্গ একক।

**(খ)** ধরি, $A(1,4)$, $B(-4,3)$, $C(1,-2)$, $D(4,0)$।

::: fig চিত্র: $(1,4),(-4,3),(1,-2),(4,0)$ শীর্ষবিশিষ্ট চতুর্ভুজ $ABCD$
<svg viewBox="0 0 382 304" width="382" class="anim">
<line x1="22" y1="282" x2="22" y2="22" class="grid"/>
<line x1="48" y1="282" x2="48" y2="22" class="grid"/>
<line x1="74" y1="282" x2="74" y2="22" class="grid"/>
<line x1="100" y1="282" x2="100" y2="22" class="grid"/>
<line x1="126" y1="282" x2="126" y2="22" class="grid"/>
<line x1="152" y1="282" x2="152" y2="22" class="grid"/>
<line x1="178" y1="282" x2="178" y2="22" class="grid"/>
<line x1="204" y1="282" x2="204" y2="22" class="grid"/>
<line x1="230" y1="282" x2="230" y2="22" class="grid"/>
<line x1="256" y1="282" x2="256" y2="22" class="grid"/>
<line x1="282" y1="282" x2="282" y2="22" class="grid"/>
<line x1="308" y1="282" x2="308" y2="22" class="grid"/>
<line x1="334" y1="282" x2="334" y2="22" class="grid"/>
<line x1="360" y1="282" x2="360" y2="22" class="grid"/>
<line x1="22" y1="282" x2="360" y2="282" class="grid"/>
<line x1="22" y1="256" x2="360" y2="256" class="grid"/>
<line x1="22" y1="230" x2="360" y2="230" class="grid"/>
<line x1="22" y1="204" x2="360" y2="204" class="grid"/>
<line x1="22" y1="178" x2="360" y2="178" class="grid"/>
<line x1="22" y1="152" x2="360" y2="152" class="grid"/>
<line x1="22" y1="126" x2="360" y2="126" class="grid"/>
<line x1="22" y1="100" x2="360" y2="100" class="grid"/>
<line x1="22" y1="74" x2="360" y2="74" class="grid"/>
<line x1="22" y1="48" x2="360" y2="48" class="grid"/>
<line x1="22" y1="22" x2="360" y2="22" class="grid"/>
<polygon points="204,74 74,100 204,230 282,178" class="fillB nostroke s9"/>
<line x1="14" y1="178" x2="368" y2="178" class="axis arrow2"/>
<line x1="178" y1="290" x2="178" y2="14" class="axis arrow2"/>
<text x="372" y="170" class="lbl" text-anchor="middle">X</text>
<text x="191" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="183" y="192" class="lbl small" text-anchor="start">O</text>
<line x1="204" y1="74" x2="74" y2="100" pathLength="1" class="draw s5 sA"/>
<line x1="74" y1="100" x2="204" y2="230" pathLength="1" class="draw s6 sA"/>
<line x1="204" y1="230" x2="282" y2="178" pathLength="1" class="draw s7 sA"/>
<line x1="282" y1="178" x2="204" y2="74" pathLength="1" class="draw s8 sA"/>
<circle cx="204" cy="74" r="3" class="dot s1"/>
<text x="212" y="66" class="num b s1" text-anchor="start">A(1, 4)</text>
<circle cx="74" cy="100" r="3" class="dot s2"/>
<text x="60" y="90" class="num b s2" text-anchor="middle">B(−4, 3)</text>
<circle cx="204" cy="230" r="3" class="dot s3"/>
<text x="210" y="248" class="num b s3" text-anchor="start">C(1, −2)</text>
<circle cx="282" cy="178" r="3" class="dot s4"/>
<text x="290" y="194" class="num b s4" text-anchor="start">D(4, 0)</text>
</svg>
:::

চিত্রে $A\to B\to C\to D$ ক্রমটি ঘড়ির কাঁটার বিপরীত দিকেই আছে।

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\begin{vmatrix}1&-4&1&4&1\\4&3&-2&0&4\end{vmatrix} \\
&= \frac12\{(3+8+0+16)-(-16+3-8+0)\} \\
&= \frac12\{27-(-21)\} \\
&= \frac12\times48=24
\end{aligned}$$

$\therefore$ ক্ষেত্রফল $24$ বর্গ একক।

**(গ)** ধরি, $A(0,1)$, $B(-3,-3)$, $C(4,3)$, $D(5,1)$।

::: fig চিত্র: ছাপা ক্রম $A\to B\to C\to D\to A$: $BC$ ও $DA$ পরস্পরকে ছেদ করে, তাই এটি চতুর্ভুজ নয়
<svg viewBox="0 0 382 278" width="382" class="anim">
<line x1="22" y1="256" x2="22" y2="22" class="grid"/>
<line x1="48" y1="256" x2="48" y2="22" class="grid"/>
<line x1="74" y1="256" x2="74" y2="22" class="grid"/>
<line x1="100" y1="256" x2="100" y2="22" class="grid"/>
<line x1="126" y1="256" x2="126" y2="22" class="grid"/>
<line x1="152" y1="256" x2="152" y2="22" class="grid"/>
<line x1="178" y1="256" x2="178" y2="22" class="grid"/>
<line x1="204" y1="256" x2="204" y2="22" class="grid"/>
<line x1="230" y1="256" x2="230" y2="22" class="grid"/>
<line x1="256" y1="256" x2="256" y2="22" class="grid"/>
<line x1="282" y1="256" x2="282" y2="22" class="grid"/>
<line x1="308" y1="256" x2="308" y2="22" class="grid"/>
<line x1="334" y1="256" x2="334" y2="22" class="grid"/>
<line x1="360" y1="256" x2="360" y2="22" class="grid"/>
<line x1="22" y1="256" x2="360" y2="256" class="grid"/>
<line x1="22" y1="230" x2="360" y2="230" class="grid"/>
<line x1="22" y1="204" x2="360" y2="204" class="grid"/>
<line x1="22" y1="178" x2="360" y2="178" class="grid"/>
<line x1="22" y1="152" x2="360" y2="152" class="grid"/>
<line x1="22" y1="126" x2="360" y2="126" class="grid"/>
<line x1="22" y1="100" x2="360" y2="100" class="grid"/>
<line x1="22" y1="74" x2="360" y2="74" class="grid"/>
<line x1="22" y1="48" x2="360" y2="48" class="grid"/>
<line x1="22" y1="22" x2="360" y2="22" class="grid"/>
<line x1="14" y1="152" x2="368" y2="152" class="axis arrow2"/>
<line x1="152" y1="264" x2="152" y2="14" class="axis arrow2"/>
<text x="372" y="144" class="lbl" text-anchor="middle">X</text>
<text x="165" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="147" y="166" class="lbl small" text-anchor="end">O</text>
<line x1="152" y1="126" x2="74" y2="230" pathLength="1" class="draw s5 sA"/>
<line x1="74" y1="230" x2="256" y2="74" pathLength="1" class="draw s6 sA"/>
<line x1="256" y1="74" x2="282" y2="126" pathLength="1" class="draw s7 sA"/>
<line x1="282" y1="126" x2="152" y2="126" pathLength="1" class="draw s8 sA"/>
<circle cx="152" cy="126" r="3" class="dot s1"/>
<text x="144" y="120" class="num b s1" text-anchor="end">A(0, 1)</text>
<circle cx="74" cy="230" r="3" class="dot s2"/>
<text x="74" y="248" class="num b s2" text-anchor="middle">B(−3, −3)</text>
<circle cx="256" cy="74" r="3" class="dot s3"/>
<text x="256" y="64" class="num b s3" text-anchor="middle">C(4, 3)</text>
<circle cx="282" cy="126" r="3" class="dot s4"/>
<text x="290" y="140" class="num b s4" text-anchor="start">D(5, 1)</text>
<circle cx="195.3" cy="126" r="8" class="hl s9"/>
</svg>
:::

ছাপা ক্রমে বিন্দুগুলো যোগ করলে $BC$ ও $DA$ বাহু পরস্পরকে ছেদ করে, তাই এই ক্রমে কোনো চতুর্ভুজ হয় না। এই ক্রমে সূত্র বসালে ফল আসে

$$\frac12\{(0-9+4+5)-(-3-12+15+0)\}=\frac12(0-0)=0,$$

যা চতুর্ভুজের ক্ষেত্রফল হতে পারে না। চারটি বিন্দুকে চারপাশ ঘুরে, ঘড়ির কাঁটার বিপরীত দিকে নিলে ক্রমটি হয় $A(0,1)$, $B(-3,-3)$, $D(5,1)$, $C(4,3)$।

::: fig চিত্র: সঠিক ক্রম $A\to B\to D\to C\to A$: চতুর্ভুজ $ABDC$
<svg viewBox="0 0 382 278" width="382" class="anim">
<line x1="22" y1="256" x2="22" y2="22" class="grid"/>
<line x1="48" y1="256" x2="48" y2="22" class="grid"/>
<line x1="74" y1="256" x2="74" y2="22" class="grid"/>
<line x1="100" y1="256" x2="100" y2="22" class="grid"/>
<line x1="126" y1="256" x2="126" y2="22" class="grid"/>
<line x1="152" y1="256" x2="152" y2="22" class="grid"/>
<line x1="178" y1="256" x2="178" y2="22" class="grid"/>
<line x1="204" y1="256" x2="204" y2="22" class="grid"/>
<line x1="230" y1="256" x2="230" y2="22" class="grid"/>
<line x1="256" y1="256" x2="256" y2="22" class="grid"/>
<line x1="282" y1="256" x2="282" y2="22" class="grid"/>
<line x1="308" y1="256" x2="308" y2="22" class="grid"/>
<line x1="334" y1="256" x2="334" y2="22" class="grid"/>
<line x1="360" y1="256" x2="360" y2="22" class="grid"/>
<line x1="22" y1="256" x2="360" y2="256" class="grid"/>
<line x1="22" y1="230" x2="360" y2="230" class="grid"/>
<line x1="22" y1="204" x2="360" y2="204" class="grid"/>
<line x1="22" y1="178" x2="360" y2="178" class="grid"/>
<line x1="22" y1="152" x2="360" y2="152" class="grid"/>
<line x1="22" y1="126" x2="360" y2="126" class="grid"/>
<line x1="22" y1="100" x2="360" y2="100" class="grid"/>
<line x1="22" y1="74" x2="360" y2="74" class="grid"/>
<line x1="22" y1="48" x2="360" y2="48" class="grid"/>
<line x1="22" y1="22" x2="360" y2="22" class="grid"/>
<polygon points="152,126 74,230 282,126 256,74" class="fillC nostroke s9"/>
<line x1="14" y1="152" x2="368" y2="152" class="axis arrow2"/>
<line x1="152" y1="264" x2="152" y2="14" class="axis arrow2"/>
<text x="372" y="144" class="lbl" text-anchor="middle">X</text>
<text x="165" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="147" y="166" class="lbl small" text-anchor="end">O</text>
<line x1="152" y1="126" x2="74" y2="230" pathLength="1" class="draw s5 sA"/>
<line x1="74" y1="230" x2="282" y2="126" pathLength="1" class="draw s6 sA"/>
<line x1="282" y1="126" x2="256" y2="74" pathLength="1" class="draw s7 sA"/>
<line x1="256" y1="74" x2="152" y2="126" pathLength="1" class="draw s8 sA"/>
<circle cx="152" cy="126" r="3" class="dot s1"/>
<text x="144" y="120" class="num b s1" text-anchor="end">A(0, 1)</text>
<circle cx="74" cy="230" r="3" class="dot s2"/>
<text x="74" y="248" class="num b s2" text-anchor="middle">B(−3, −3)</text>
<circle cx="256" cy="74" r="3" class="dot s3"/>
<text x="256" y="64" class="num b s3" text-anchor="middle">C(4, 3)</text>
<circle cx="282" cy="126" r="3" class="dot s4"/>
<text x="290" y="140" class="num b s4" text-anchor="start">D(5, 1)</text>
</svg>
:::

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\begin{vmatrix}0&-3&5&4&0\\1&-3&1&3&1\end{vmatrix} \\
&= \frac12\{(0-3+15+4)-(-3-15+4+0)\} \\
&= \frac12\{16-(-14)\} \\
&= \frac12\times30=15
\end{aligned}$$

$\therefore$ ক্ষেত্রফল $15$ বর্গ একক।

**উত্তর:** (ক) $21$ বর্গ একক; (খ) $24$ বর্গ একক; (গ) $15$ বর্গ একক (শীর্ষগুলো সঠিক ক্রমে নিয়ে)।
:::

::: warn আগে বিন্দু বসাও, পরে সূত্র
- ঘড়ির কাঁটার **দিকে** নিলে মান ঋণাত্মক আসে; যেমন (ক) তে ছাপা ক্রমে $-21$। ক্ষেত্রফল তার পরম মান, $21$।
- বিন্দুগুলো চারপাশ ঘুরে পরপর না নিলে (যেমন (গ) এর ছাপা ক্রম) মানটাই ভুল আসে; তখন পরম মান নিলেও ঠিক হয় না, ক্রম বদলাতে হয়।
:::
