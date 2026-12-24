### চতুর্ভুজক্ষেত্রের ক্ষেত্রফল: দুই ত্রিভুজে ভাগ

::: concept চার বাহু জানলেই চলে না কেন?
সমান চারটি কাঠির মাথা জুড়ে একটি বর্গাকার কাঠামো বানাও। পাশ থেকে চাপ দিলে সেটি হেলে পড়ে: বাহু চারটি একই থাকে, কিন্তু ভেতরের জায়গা কমে যায়। তাই শুধু চার বাহু দিয়ে ক্ষেত্রফল নির্দিষ্ট হয় না।

কোনাকুনি আরেকটি কাঠি, অর্থাৎ **একটি কর্ণ**, লাগিয়ে দিলে কাঠামো আর নড়ে না। কর্ণটি চতুর্ভুজকে দুইটি ত্রিভুজে ভাগ করে, আর ত্রিভুজের ক্ষেত্রফল তো তুমি জানোই।
:::

::: formula চতুর্ভুজ থেকে দুই ত্রিভুজ
$ABCD$ চতুর্ভুজকে $AC$ কর্ণ দুই ত্রিভুজে ভাগ করলে
$$ABCD\text{ এর ক্ষেত্রফল}=\triangle ABC+\triangle ACD$$
প্রতিটি ত্রিভুজের জন্য **আলাদা** $s$ বের করতে হবে।

সামান্তরিক, আয়তক্ষেত্র, রম্বস ও বর্গক্ষেত্রে কর্ণ দুইটি **সর্বসম** ত্রিভুজ তৈরি করে। তাই সেখানে $ABCD=2\times\triangle ABC$।
:::

::: steps যেকোনো চতুর্ভুজের ক্ষেত্রফল (পদ্ধতি ১)
1. **ছবি আঁকো:** ঘুরে আসার ক্রমে $A$, $B$, $C$, $D$ বসাও।
2. **একটি কর্ণ নাও:** যে কর্ণটি পুরোপুরি চতুর্ভুজের **ভেতরে** থাকে।
3. **পাঁচটি দৈর্ঘ্য:** চার বাহু ও ওই কর্ণ।
4. **দুইবার সূত্র:** প্রতিটি ত্রিভুজের নিজস্ব $s$ দিয়ে ক্ষেত্রফল।
5. **যোগ করো:** দুই ক্ষেত্রফলের সমষ্টিই উত্তর।
:::

::: warn কর্ণটি ভেতরে আছে তো?
চতুর্ভুজের কোনো কোণ ভেতরের দিকে ঢোকানো (প্রবৃদ্ধ কোণ) হলে একটি কর্ণ বাইরে পড়ে। সেই কর্ণ নিয়ে দুই ত্রিভুজ যোগ করলে উত্তর বেশি আসে। তখন অন্য কর্ণটি নাও, যেমন নিচের ডান পাশের চতুর্ভুজে $BD$।

::: fig চিত্র: সাধারণ চতুর্ভুজে $AC$ ভেতরে; ডান পাশেরটিতে $AC$ বাইরে, $BD$ ভেতরে
<svg viewBox="0 0 460 210" width="450" class="anim">
<polygon points="30,130 120,176 190,110 100,34" class="fillC"/>
<line x1="30" y1="130" x2="190" y2="110" pathLength="1" class="draw s1 aux thick"/>
<text x="18" y="136" class="lbl" text-anchor="middle">A</text>
<text x="122" y="194" class="lbl" text-anchor="middle">B</text>
<text x="203" y="113" class="lbl" text-anchor="middle">C</text>
<text x="100" y="26" class="lbl" text-anchor="middle">D</text>
<text x="106" y="110" class="bn tA s1" text-anchor="middle">ভেতরে</text>
<polygon points="270,60 350,176 430,60 350,110" class="fillC"/>
<line x1="270" y1="60" x2="430" y2="60" class="dash hl s2"/>
<line x1="350" y1="176" x2="350" y2="110" pathLength="1" class="draw s3 aux thick"/>
<text x="258" y="60" class="lbl" text-anchor="middle">A</text>
<text x="350" y="194" class="lbl" text-anchor="middle">B</text>
<text x="442" y="60" class="lbl" text-anchor="middle">C</text>
<text x="350" y="100" class="lbl" text-anchor="middle">D</text>
<text x="350" y="50" class="bn tB s2" text-anchor="middle">AC বাইরে</text>
<text x="386" y="156" class="bn tA s3" text-anchor="start">BD ভেতরে</text>
</svg>
:::
:::

::: example উদাহরণ ৯
একটি চতুর্ভুজের শীর্ষ চারটি যথাক্রমে $A(1,0)$, $B(0,1)$, $C(-1,0)$ ও $D(0,-1)$। চতুর্ভুজটি আঁকো এবং যেকোনো দুই বাহু ও কর্ণের দৈর্ঘ্য নির্ণয় করে তার ক্ষেত্রফল নির্ণয় করো।

::: sol
**বাহু ও কর্ণ:**
$$\begin{aligned}
c&=AB=\sqrt{(1-0)^2+(0-1)^2}=\sqrt{1+1}=\sqrt2\text{ একক} \\
a&=BC=\sqrt{\{0-(-1)\}^2+(1-0)^2}=\sqrt{1+1}=\sqrt2\text{ একক} \\
CD&=\sqrt{(-1-0)^2+\{0-(-1)\}^2}=\sqrt2\text{ একক} \\
DA&=\sqrt{(0-1)^2+(-1-0)^2}=\sqrt2\text{ একক} \\
b&=AC=\sqrt{\{1-(-1)\}^2+(0-0)^2}=\sqrt4=2\text{ একক}
\end{aligned}$$

::: fig চিত্র: চতুর্ভুজ $ABCD$
<svg viewBox="0 0 340 348" width="350" class="anim">
<path d="M26 26V314M98 26V314M170 26V314M242 26V314M314 26V314M26 314H314M26 242H314M26 170H314M26 98H314M26 26H314" class="grid"/>
<line x1="18" y1="170" x2="322" y2="170" class="axis arrow2"/>
<line x1="170" y1="322" x2="170" y2="18" class="axis arrow2"/>
<text x="332" y="175" class="lbl" text-anchor="middle">X</text>
<text x="8" y="175" class="lbl" text-anchor="middle">X′</text>
<text x="170" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="170" y="337" class="lbl" text-anchor="middle">Y′</text>
<polygon points="242,170 170,98 98,170" class="fillA nostroke s3"/>
<polygon points="242,170 98,170 170,242" class="fillB nostroke s4"/>
<line x1="242" y1="170" x2="170" y2="98" pathLength="1" class="draw s2 thick sA"/>
<line x1="170" y1="98" x2="98" y2="170" pathLength="1" class="draw s2 thick sA"/>
<line x1="98" y1="170" x2="170" y2="242" pathLength="1" class="draw s2 thick sA"/>
<line x1="170" y1="242" x2="242" y2="170" pathLength="1" class="draw s2 thick sA"/>
<line x1="242" y1="170" x2="98" y2="170" pathLength="1" class="draw s3 thick hl"/>
<path d="M178.5 106.5L170 115L161.5 106.5" class="thin s5"/>
<text x="164" y="187" class="lbl" text-anchor="end">O</text>
<circle cx="242" cy="170" r="3.2" class="dot s1"/>
<text x="248" y="161" class="num b s1" text-anchor="start">A(1, 0)</text>
<circle cx="170" cy="98" r="3.2" class="dot s1"/>
<text x="179" y="90" class="num b s1" text-anchor="start">B(0, 1)</text>
<circle cx="98" cy="170" r="3.2" class="dot s1"/>
<text x="92" y="161" class="num b s1" text-anchor="end">C(−1, 0)</text>
<circle cx="170" cy="242" r="3.2" class="dot s1"/>
<text x="179" y="259" class="num b s1" text-anchor="start">D(0, −1)</text>
<text x="214" y="130" class="num b tA s2" text-anchor="start">√2</text>
<text x="126" y="130" class="num b tA s2" text-anchor="end">√2</text>
<text x="126" y="218" class="num b tA s2" text-anchor="end">√2</text>
<text x="214" y="218" class="num b tA s2" text-anchor="start">√2</text>
<text x="198.8" y="164" class="num b tB s3" text-anchor="middle">AC = 2</text>
</svg>
:::

**আকৃতি:** $AB=BC=CD=DA$, তাই চতুর্ভুজটি রম্বস বা বর্গ। আবার
$$AB^2+BC^2=2+2=4=AC^2$$
তাই $\angle ABC$ সমকোণ, এবং $ABCD$ একটি বর্গক্ষেত্র। কর্ণ $AC$ একে দুই সমান ত্রিভুজে ভাগ করে।

**$\triangle ABC$ এর ক্ষেত্রফল:** $2s=\sqrt2+2+\sqrt2=2+2\sqrt2$, তাই $s=1+\sqrt2$ একক।

$s-a=1$, $s-b=1+\sqrt2-2=\sqrt2-1$, $s-c=1$
$$\begin{aligned}
\triangle ABC&=\sqrt{(\sqrt2+1)\cdot1\cdot(\sqrt2-1)\cdot1} \\
&=\sqrt{(\sqrt2)^2-1^2}=\sqrt{2-1}=1\text{ বর্গ একক}
\end{aligned}$$

$\therefore ABCD$ এর ক্ষেত্রফল $=2\times1=2$ বর্গ একক।

**উত্তর:** $2$ বর্গ একক
:::
:::

::: cards মন্তব্য: কোন চতুর্ভুজে কোন পথ
- **বর্গক্ষেত্র**
  (বাহু)$^2$। উদাহরণ ৯ এ $(\sqrt2)^2=2$।
- **আয়তক্ষেত্র**
  দৈর্ঘ্য $\times$ প্রস্থ।
- **যেকোনো চতুর্ভুজ**
  উপরের সহজ সূত্র দুটি খাটে না। দুই ত্রিভুজে ভাগ করো।
:::

::: example উদাহরণ ১০
$A(-1,1)$, $B(2,-1)$, $C(3,3)$ ও $D(1,6)$ দিয়ে গঠিত চতুর্ভুজটি আঁকো। এর প্রতিটি বাহু ও একটি কর্ণের দৈর্ঘ্য এবং চতুর্ভুজটির ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: $AC$ কর্ণ দিয়ে $ABCD$ কে দুই ত্রিভুজে ভাগ
<svg viewBox="0 0 382 390" width="400" class="anim">
<path d="M26 26V356M56 26V356M86 26V356M116 26V356M146 26V356M176 26V356M206 26V356M236 26V356M266 26V356M296 26V356M326 26V356M356 26V356M26 356H356M26 326H356M26 296H356M26 266H356M26 236H356M26 206H356M26 176H356M26 146H356M26 116H356M26 86H356M26 56H356M26 26H356" class="grid"/>
<line x1="18" y1="266" x2="364" y2="266" class="axis arrow2"/>
<line x1="146" y1="364" x2="146" y2="18" class="axis arrow2"/>
<text x="374" y="271" class="lbl" text-anchor="middle">X</text>
<text x="8" y="271" class="lbl" text-anchor="middle">X′</text>
<text x="146" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="146" y="379" class="lbl" text-anchor="middle">Y′</text>
<text x="56" y="279" class="num small" text-anchor="middle">−3</text>
<text x="86" y="279" class="num small" text-anchor="middle">−2</text>
<text x="296" y="279" class="num small" text-anchor="middle">5</text>
<text x="326" y="279" class="num small" text-anchor="middle">6</text>
<text x="141" y="330" class="num small" text-anchor="end">−2</text>
<text x="141" y="120" class="num small" text-anchor="end">5</text>
<text x="141" y="90" class="num small" text-anchor="end">6</text>
<text x="141" y="280" class="lbl" text-anchor="end">O</text>
<polygon points="116,236 206,296 236,176" class="fillA nostroke s4"/>
<polygon points="116,236 236,176 176,86" class="fillB nostroke s5"/>
<line x1="116" y1="236" x2="206" y2="296" pathLength="1" class="draw s2 thick"/>
<line x1="206" y1="296" x2="236" y2="176" pathLength="1" class="draw s2 thick"/>
<line x1="236" y1="176" x2="176" y2="86" pathLength="1" class="draw s2 thick"/>
<line x1="176" y1="86" x2="116" y2="236" pathLength="1" class="draw s2 thick"/>
<line x1="116" y1="236" x2="236" y2="176" pathLength="1" class="draw s3 thick hl"/>
<circle cx="116" cy="236" r="3.2" class="dot s1"/>
<text x="109" y="228" class="num b s1" text-anchor="end">A(−1, 1)</text>
<circle cx="206" cy="296" r="3.2" class="dot s1"/>
<text x="212" y="316" class="num b s1" text-anchor="middle">B(2, −1)</text>
<circle cx="236" cy="176" r="3.2" class="dot s1"/>
<text x="245" y="178" class="num b s1" text-anchor="start">C(3, 3)</text>
<circle cx="176" cy="86" r="3.2" class="dot s1"/>
<text x="186" y="76" class="num b s1" text-anchor="middle">D(1, 6)</text>
<text x="180" y="295.1" class="lbl b s2" text-anchor="end">a</text>
<text x="229" y="242" class="lbl b s2" text-anchor="start">b</text>
<text x="214" y="129" class="lbl b s2" text-anchor="start">d</text>
<text x="138" y="159" class="lbl b s2" text-anchor="end">e</text>
<text x="174" y="199" class="lbl b tB s3" text-anchor="middle">c</text>
<text x="191" y="244" class="num big b tA s4" text-anchor="middle">7</text>
<text x="182" y="152" class="num big b tB s5" text-anchor="middle">8</text>
</svg>
:::

**বাহু ও কর্ণ:** (চিত্রের মতো নাম দিয়ে)
$$\begin{aligned}
a&=AB=\sqrt{3^2+(-2)^2}=\sqrt{13}\approx3.6056\text{ একক} \\
b&=BC=\sqrt{1^2+4^2}=\sqrt{17}\approx4.1231\text{ একক} \\
d&=CD=\sqrt{(-2)^2+3^2}=\sqrt{13}\approx3.6056\text{ একক} \\
e&=DA=\sqrt{(-2)^2+(-5)^2}=\sqrt{29}\approx5.3852\text{ একক} \\
c&=AC=\sqrt{4^2+2^2}=\sqrt{20}\approx4.4721\text{ একক}
\end{aligned}$$

**$\triangle ABC$ এ:** $2s=a+b+c\approx12.2008$, তাই $s\approx6.1004$ একক।
$$\begin{aligned}
\triangle ABC&=\sqrt{s(s-a)(s-b)(s-c)} \\
&\approx\sqrt{6.1004\times2.4948\times1.9773\times1.6283} \\
&\approx\sqrt{49.00}=7\text{ বর্গ একক}
\end{aligned}$$

**$\triangle ACD$ এ:** $2s=c+d+e\approx4.47214+3.60555+5.38516=13.46285$, তাই $s\approx6.7314$ একক।
$$\begin{aligned}
\triangle ACD&=\sqrt{s(s-c)(s-d)(s-e)} \\
&\approx\sqrt{6.7314\times2.2593\times3.1258\times1.3462} \\
&\approx\sqrt{64.00}=8\text{ বর্গ একক}
\end{aligned}$$

$\therefore ABCD$ এর ক্ষেত্রফল $\approx7+8=15$ বর্গ একক।

**উত্তর:** $AB=\sqrt{13}$, $BC=\sqrt{17}$, $CD=\sqrt{13}$, $DA=\sqrt{29}$, $AC=\sqrt{20}$ একক; ক্ষেত্রফল $15$ বর্গ একক (প্রায়)।

(পাঠ্যবইয়ে $s\approx6.7315$ ধরে $7.9983$ এবং মোট $14.998\approx15$ এসেছে। পার্থক্যটুকু শুধু দশমিক আসন্ন করার কারণে।)
:::
:::

**মন্তব্য:** চতুর্ভুজটি বর্গ, আয়ত, সামান্তরিক বা রম্বস কোনোটিই নয়। এমন এলোমেলো আকারের জমির ক্ষেত্রফল বের করতেই এই পদ্ধতি সবচেয়ে কাজে লাগে।

::: tip দশমিক ছাড়াই ঠিক মান
সূত্রের প্রমাণের ধাপ ৪ এ $a$, $b$, $c$ এর জায়গা বদলে লেখা যায়
$$16\times(\text{ক্ষেত্রফল})^2=\{(a+b)^2-c^2\}\{c^2-(a-b)^2\}$$
বাহুগুলো আলাদা আলাদা বর্গমূল হলে এটি খুব সুবিধার। উদাহরণ ১০ এর $\triangle ABC$ এ $a^2=13$, $b^2=17$, $c^2=20$, $2ab=2\sqrt{221}$:
$$\begin{aligned}
16\times(\text{ক্ষেত্রফল})^2&=(30+2\sqrt{221}-20)(20-30+2\sqrt{221}) \\
&=(2\sqrt{221})^2-10^2=884-100=784 \\
\therefore\ \text{ক্ষেত্রফল}&=\frac{\sqrt{784}}{4}=\frac{28}{4}=7
\end{aligned}$$
$\triangle ACD$ এ বর্গ তিনটি $20$, $13$, $29$। একইভাবে $(2\sqrt{260})^2-4^2=1040-16=1024$, তাই ক্ষেত্রফল $\dfrac{32}{4}=8$।

অর্থাৎ চতুর্ভুজটির ক্ষেত্রফল “প্রায়” নয়, **ঠিক $15$** বর্গ একক।
:::

::: warn আসন্ন মান নিয়ে সাবধান
- বাহুর মান অন্তত চার দশমিক স্থান পর্যন্ত নাও। শুরুতেই $3.6$, $4.1$ ধরলে শেষ উত্তর সরে যায়।
- দুই ত্রিভুজের $s$ আলাদা। প্রথম ত্রিভুজের $s$ দ্বিতীয়টিতে বসিয়ো না।
:::

::: example উদাহরণ ১১
চারটি বিন্দু যথাক্রমে $A(2,-3)$, $B(3,0)$, $C(0,1)$ ও $D(-1,-2)$।

(ক) দেখাও যে, $ABCD$ একটি রম্বস।

(খ) $AC$ ও $BD$ এর দৈর্ঘ্য নির্ণয় করো এবং $ABCD$ বর্গ কি না যাচাই করো।

(গ) ত্রিভুজক্ষেত্রের মাধ্যমে চতুর্ভুজটির ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: চতুর্ভুজ $ABCD$ ও তার দুই কর্ণ
<svg viewBox="0 0 392 332" width="390" class="anim">
<path d="M26 26V298M60 26V298M94 26V298M128 26V298M162 26V298M196 26V298M230 26V298M264 26V298M298 26V298M332 26V298M366 26V298M26 298H366M26 264H366M26 230H366M26 196H366M26 162H366M26 128H366M26 94H366M26 60H366M26 26H366" class="grid"/>
<line x1="18" y1="128" x2="374" y2="128" class="axis arrow2"/>
<line x1="162" y1="306" x2="162" y2="18" class="axis arrow2"/>
<text x="384" y="133" class="lbl" text-anchor="middle">X</text>
<text x="8" y="133" class="lbl" text-anchor="middle">X′</text>
<text x="162" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="162" y="321" class="lbl" text-anchor="middle">Y′</text>
<text x="60" y="141" class="num small" text-anchor="middle">−3</text>
<text x="94" y="141" class="num small" text-anchor="middle">−2</text>
<text x="298" y="141" class="num small" text-anchor="middle">4</text>
<text x="332" y="141" class="num small" text-anchor="middle">5</text>
<text x="157" y="234" class="num small" text-anchor="end">−3</text>
<text x="157" y="200" class="num small" text-anchor="end">−2</text>
<polygon points="230,230 264,128 162,94" class="fillA nostroke s4"/>
<polygon points="230,230 162,94 128,196" class="fillB nostroke s4"/>
<line x1="230" y1="230" x2="264" y2="128" pathLength="1" class="draw s2 thick sA"/>
<line x1="264" y1="128" x2="162" y2="94" pathLength="1" class="draw s2 thick sA"/>
<line x1="162" y1="94" x2="128" y2="196" pathLength="1" class="draw s2 thick sA"/>
<line x1="128" y1="196" x2="230" y2="230" pathLength="1" class="draw s2 thick sA"/>
<line x1="230" y1="230" x2="162" y2="94" pathLength="1" class="draw s3 thick hl"/>
<line x1="264" y1="128" x2="128" y2="196" class="dash sD s3"/>
<path d="M260.5 138.4L250.1 135L253.6 124.5" class="thin s5"/>
<circle cx="230" cy="230" r="3.2" class="dot s1"/>
<text x="236" y="250" class="num b s1" text-anchor="middle">A(2, −3)</text>
<circle cx="264" cy="128" r="3.2" class="dot s1"/>
<text x="273" y="120" class="num b s1" text-anchor="start">B(3, 0)</text>
<circle cx="162" cy="94" r="3.2" class="dot s1"/>
<text x="170" y="84" class="num b s1" text-anchor="start">C(0, 1)</text>
<circle cx="128" cy="196" r="3.2" class="dot s1"/>
<text x="119" y="200" class="num b s1" text-anchor="end">D(−1, −2)</text>
<text x="165" y="142" class="lbl" text-anchor="start">O</text>
<text x="255" y="185" class="lbl b tA s2" text-anchor="start">a</text>
<text x="217" y="104" class="lbl b tA s2" text-anchor="middle">b</text>
<text x="136" y="149" class="lbl b tA s2" text-anchor="end">c</text>
<text x="176" y="230" class="lbl b tA s2" text-anchor="middle">d</text>
<text x="221" y="198" class="lbl b tB s3" text-anchor="start">e</text>
<text x="169.4" y="170.3" class="lbl b tD s3" text-anchor="middle">f</text>
</svg>
:::

ধরি, $AB=a$, $BC=b$, $CD=c$, $DA=d$ এবং কর্ণ $AC=e$, $BD=f$।

**(ক)**
$$\begin{aligned}
a&=\sqrt{(3-2)^2+\{0-(-3)\}^2}=\sqrt{1+9}=\sqrt{10}\text{ একক} \\
b&=\sqrt{(0-3)^2+(1-0)^2}=\sqrt{9+1}=\sqrt{10}\text{ একক} \\
c&=\sqrt{(-1-0)^2+(-2-1)^2}=\sqrt{1+9}=\sqrt{10}\text{ একক} \\
d&=\sqrt{\{2-(-1)\}^2+\{-3-(-2)\}^2}=\sqrt{9+1}=\sqrt{10}\text{ একক}
\end{aligned}$$
$a=b=c=d$, অর্থাৎ চার বাহুই সমান। সুতরাং $ABCD$ একটি রম্বস। **(দেখানো হলো)**

**(খ)**
$$\begin{aligned}
e&=AC=\sqrt{(0-2)^2+\{1-(-3)\}^2}=\sqrt{4+16}=\sqrt{20}=2\sqrt5\text{ একক} \\
f&=BD=\sqrt{(-1-3)^2+(-2-0)^2}=\sqrt{16+4}=\sqrt{20}=2\sqrt5\text{ একক}
\end{aligned}$$
কর্ণ দুটি সমান। আবার
$$AB^2+BC^2=10+10=20=AC^2$$
পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুযায়ী $\angle ABC$ সমকোণ। যে রম্বসের একটি কোণ সমকোণ, তা বর্গ। সুতরাং $ABCD$ একটি **বর্গ**।

**(গ)** $AC$ কর্ণ বর্গটিকে দুই সর্বসম ত্রিভুজে ভাগ করে, তাই $ABCD=2\times\triangle ABC$।

$\triangle ABC$ এ
$$s=\frac12(a+b+e)=\frac12\left(\sqrt{10}+\sqrt{10}+2\sqrt5\right)=\sqrt{10}+\sqrt5\text{ একক}$$
$s-a=\sqrt5$, $s-b=\sqrt5$, $s-e=\sqrt{10}+\sqrt5-2\sqrt5=\sqrt{10}-\sqrt5$
$$\begin{aligned}
\triangle ABC&=\sqrt{s(s-a)(s-b)(s-e)} \\
&=\sqrt{(\sqrt{10}+\sqrt5)\cdot\sqrt5\cdot\sqrt5\cdot(\sqrt{10}-\sqrt5)} \\
&=\sqrt{5\{(\sqrt{10})^2-(\sqrt5)^2\}} \\
&=\sqrt{5\times5}=5\text{ বর্গ একক}
\end{aligned}$$
$\therefore ABCD$ এর ক্ষেত্রফল $=2\times5=10$ বর্গ একক।

**উত্তর:** (খ) $AC=BD=2\sqrt5$ একক, $ABCD$ একটি বর্গ; (গ) $10$ বর্গ একক।
:::
:::

::: tip মন্তব্য: সহজ পথে যাচাই
বর্গ প্রমাণ হয়ে গেলে ক্ষেত্রফল $=(\text{বাহু})^2=(\sqrt{10})^2=10$ বর্গ একক। তবে প্রশ্নে “ত্রিভুজক্ষেত্রের মাধ্যমে” বলা থাকলে পুরো ত্রিভুজের হিসাব দেখাও, আর এই পথে শুধু উত্তর মিলিয়ে নাও।
:::

::: warn চার বাহু সমান মানেই বর্গ নয়
চার বাহু সমান হলে প্রমাণ হয় **রম্বস**। বর্গ বলতে হলে একটি কোণ সমকোণ, অথবা কর্ণ দুটি সমান, এটুকু আলাদা করে দেখাতে হবে।
:::

### জমি মাপায় ব্যবহার

::: example বাস্তব উদাহরণ: চারকোনা জমি
একটি চারকোনা জমির ধারগুলো ফিতা দিয়ে মেপে পাওয়া গেল $AB=13$ মিটার, $BC=14$ মিটার, $CD=20$ মিটার ও $DA=25$ মিটার। কোনাকুনি $AC=15$ মিটার। জমিটির ক্ষেত্রফল কত?

::: sol
::: fig চিত্র: মাপসহ জমি $ABCD$
<svg viewBox="0 86 350 160" width="340" class="anim">
<polygon points="85,112 40,220 166,220" class="fillA nostroke s3"/>
<polygon points="85,112 166,220 310,112" class="fillB nostroke s4"/>
<polygon points="85,112 40,220 166,220 310,112" pathLength="1" class="thick draw s1"/>
<line x1="85" y1="112" x2="166" y2="220" class="dash hl s2"/>
<circle cx="85" cy="112" r="3" class="dot"/><text x="81" y="103" class="lbl" text-anchor="middle">A</text>
<circle cx="40" cy="220" r="3" class="dot"/><text x="28" y="228" class="lbl" text-anchor="middle">B</text>
<circle cx="166" cy="220" r="3" class="dot"/><text x="170" y="239" class="lbl" text-anchor="middle">C</text>
<circle cx="310" cy="112" r="3" class="dot"/><text x="323" y="116" class="lbl" text-anchor="middle">D</text>
<text x="54.5" y="166" class="num" text-anchor="end">13 মি</text>
<text x="103" y="238" class="num" text-anchor="middle">14 মি</text>
<text x="244" y="182" class="num" text-anchor="start">20 মি</text>
<text x="201.5" y="103" class="num" text-anchor="middle">25 মি</text>
<text x="134.5" y="170" class="num tB s2" text-anchor="start">15 মি</text>
</svg>
:::

কোণার স্থানাঙ্ক জানা নেই, কিন্তু পাঁচটি দৈর্ঘ্য জানা। তাই পদ্ধতি ১ সরাসরি খাটে।

**$\triangle ABC$ এ:** $s=\dfrac{13+14+15}{2}=21$ মিটার
$$\sqrt{21(21-13)(21-14)(21-15)}=\sqrt{21\times8\times7\times6}=\sqrt{7056}=84\text{ বর্গ মিটার}$$

**$\triangle ACD$ এ:** $s=\dfrac{15+20+25}{2}=30$ মিটার
$$\sqrt{30(30-15)(30-20)(30-25)}=\sqrt{30\times15\times10\times5}=\sqrt{22500}=150\text{ বর্গ মিটার}$$

মোট ক্ষেত্রফল $=84+150=234$ বর্গ মিটার।

**উত্তর:** $234$ বর্গ মিটার
:::
:::

জমির কোণার স্থানাঙ্ক না জেনেও ক্ষেত্রফল পাওয়া গেল, এটিই পদ্ধতি ১ এর আসল শক্তি। আর স্থানাঙ্ক জানা থাকলে বর্গমূলের এত হিসাব না করেও চলে। সেই পথ দেখবে পরের অংশে, পদ্ধতি ২ এ।
