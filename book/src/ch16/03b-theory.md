### সব সূত্র এক নজরে

::: compare পাঁচ চতুর্ভুজের সূত্র পাশাপাশি
| ক্ষেত্র | যা জানা দরকার | ক্ষেত্রফল | পরিসীমা | মনে রাখো |
|---|---|---|---|---|
| আয়ত | দৈর্ঘ্য $a$, প্রস্থ $b$ | $ab$ | $2(a+b)$ | কর্ণ $\sqrt{a^2+b^2}$ |
| বর্গ | বাহু $a$ | $a^2$ | $4a$ | কর্ণ $\sqrt2\,a$ |
| সামান্তরিক | ভূমি $b$, উচ্চতা $h$ | $bh$ | $2\times$ (সন্নিহিত বাহু দুটির যোগফল) | $h$ ভূমির উপর লম্ব |
| সামান্তরিক | কর্ণ $d$, তার উপর লম্ব $h$ | $dh$ | $2\times$ (সন্নিহিত বাহু দুটির যোগফল) | $h$ কর্ণের উপর লম্ব |
| রম্বস | কর্ণ $d_1$, $d_2$ | $\dfrac12d_1d_2$ | $4\times$ বাহু | কর্ণদ্বয় সমকোণে সমদ্বিখণ্ডিত |
| ট্রাপিজিয়াম | সমান্তরাল বাহু $a$, $b$; দূরত্ব $h$ | $\dfrac{h(a+b)}{2}$ | চার বাহুর যোগফল | $h$ সমান্তরাল বাহুর উপর লম্ব |
:::

::: cards জমি মাপার একক
- **$1$ হেক্টর**
  $100$ মিটার বাহুর একটি বর্গ: $100\times100=10000$ বর্গমিটার।
- **বর্গমিটার থেকে হেক্টর**
  $10000$ দিয়ে ভাগ করো। যেমন $25000$ বর্গমিটার $=2.5$ হেক্টর।
- **বর্গমিটার থেকে বর্গ সেমি**
  $1$ বর্গমিটার $=100\times100=10000$ বর্গ সেমি; $100$ নয়।
:::

::: steps চতুর্ভুজের অঙ্ক করার ধাপ
1. **চিত্র আঁকো:** যা যা দেওয়া আছে চিত্রে বসাও, সব মাপ একই এককে নাও।
2. **অজানা ধরো:** যে মাপ জানা নেই তাকে $x$ বা $h$ ধরো।
3. **সূত্র বাছো:** ক্ষেত্রটি কোন ধরনের এবং কী জানা আছে মিলিয়ে সূত্র লেখো।
4. **সমীকরণ সমাধান করো:** ঋণাত্মক দৈর্ঘ্য বাদ দাও।
5. **উত্তর লেখো:** দৈর্ঘ্যে মিটার বা সেমি, ক্ষেত্রফলে বর্গমিটার বা বর্গ সেমি।
:::

### পাঠ্যবইয়ের উদাহরণ, ধাপে ধাপে

::: example উদাহরণ ৮
একটি আয়তাকার ঘরের দৈর্ঘ্য প্রস্থের $\dfrac32$ গুণ। ঘরটির ক্ষেত্রফল $384$ বর্গমিটার হলে পরিসীমা ও কর্ণের দৈর্ঘ্য নির্ণয় করো।

::: sol
প্রস্থ $x$ মিটার ধরলে দৈর্ঘ্য $\dfrac32x$ মিটার।

$$\begin{aligned}
\frac32x\cdot x &= 384 \\
3x^2 &= 768 \\
x^2 &= 256 \\
x &= 16 \qquad [\text{দৈর্ঘ্য ঋণাত্মক হয় না}]
\end{aligned}$$

তাই প্রস্থ $16$ মিটার, দৈর্ঘ্য $\dfrac32\times16=24$ মিটার।

পরিসীমা $=2(24+16)=80$ মিটার।

কর্ণ $=\sqrt{24^2+16^2}=\sqrt{576+256}=\sqrt{832}\approx28.84$ মিটার।

**উত্তর:** পরিসীমা $80$ মিটার, কর্ণ $28.84$ মিটার (প্রায়)
:::
:::

::: tip
"দৈর্ঘ্য প্রস্থের $k$ গুণ" থাকলে সবসময় **প্রস্থকে** $x$ ধরো। তাহলে দৈর্ঘ্য $kx$ আর ক্ষেত্রফল $kx^2$, সমীকরণটি এক লাইনেই হয়ে যায়।
:::

::: example উদাহরণ ৯
একটি আয়তক্ষেত্রের ক্ষেত্রফল $2000$ বর্গমিটার। দৈর্ঘ্য $10$ মিটার কম হলে এটি একটি বর্গক্ষেত্র হতো। দৈর্ঘ্য ও প্রস্থ নির্ণয় করো।

::: sol
দৈর্ঘ্য $x$ মিটার, প্রস্থ $y$ মিটার ধরো।

ক্ষেত্রফল থেকে $xy=2000 \quad\cdots(1)$

বর্গ হতে হলে কমানো দৈর্ঘ্য আর প্রস্থ সমান, অর্থাৎ $y=x-10 \quad\cdots(2)$

::: fig চিত্র: ডান পাশের $10$ মিটার বাদ দিলে থাকে বর্গ
<svg viewBox="0 0 310 215" width="310" class="anim">
<rect x="30" y="35" width="152" height="152" class="fillA s2"/>
<rect x="182" y="35" width="38" height="152" class="fillB s3"/>
<rect x="30" y="35" width="190" height="152" class="s1"/>
<text x="125" y="24" class="lbl s1" text-anchor="middle">x</text>
<text x="235" y="115" class="lbl s1" text-anchor="middle">y</text>
<text x="106" y="115" class="lbl s2" text-anchor="middle">y × y</text>
<text x="201" y="115" class="num s3" text-anchor="middle">10</text>
<text x="106" y="206" class="num s2" text-anchor="middle"><tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan> − 10</text>
</svg>
:::

$(2)$ থেকে $y$-এর মান $(1)$-এ বসাও:

$$\begin{aligned}
x(x-10) &= 2000 \\
x^2-10x-2000 &= 0 \\
x^2-50x+40x-2000 &= 0 \\
x(x-50)+40(x-50) &= 0 \\
(x-50)(x+40) &= 0
\end{aligned}$$

$\therefore x=50$ অথবা $x=-40$। দৈর্ঘ্য ঋণাত্মক হতে পারে না, তাই $x=50$।

$(2)$ থেকে $y=50-10=40$।

যাচাই: $50\times40=2000$, এবং $50-10=40$।

**উত্তর:** দৈর্ঘ্য $50$ মিটার, প্রস্থ $40$ মিটার
:::
:::

::: example উদাহরণ ১০
একটি বর্গাকার মাঠের ভিতরে চারদিকে $4$ মিটার চওড়া একটি রাস্তা আছে। রাস্তার ক্ষেত্রফল $1$ হেক্টর হলে রাস্তা বাদে মাঠের ভিতরের ক্ষেত্রফল নির্ণয় করো।

::: sol
মাঠের বাহু $x$ মিটার ধরো। রাস্তা দুই পাশেই $4$ মিটার করে জায়গা নেয়। তাই ভিতরের বর্গের বাহু $x-2\times4=(x-8)$ মিটার।

::: fig চিত্র: বর্গাকার মাঠের ভিতরে চারদিকে রাস্তা (স্কেল অনুযায়ী নয়)
<svg viewBox="0 0 290 250" width="270" class="anim">
<rect x="40" y="35" width="200" height="200" class="fillB s1"/>
<rect x="66" y="61" width="148" height="148" class="fillW s2"/>
<text x="140" y="24" class="bn s1" text-anchor="middle"><tspan class="lbl">x</tspan> মিটার</text>
<line x1="140" y1="36" x2="140" y2="60" class="thin arrow2 s3"/>
<text x="147" y="52" class="bn s3" text-anchor="start">4 মিটার</text>
<line x1="67" y1="135" x2="213" y2="135" class="thin arrow2 s4"/>
<text x="140" y="127" class="bn s4" text-anchor="middle">(<tspan class="lbl">x</tspan> − 8) মিটার</text>
<line x1="41" y1="185" x2="65" y2="185" class="thin arrow2 s3"/>
<text x="53" y="177" class="num s3" text-anchor="middle">4</text>
<line x1="215" y1="185" x2="239" y2="185" class="thin arrow2 s3"/>
<text x="227" y="177" class="num s3" text-anchor="middle">4</text>
</svg>
:::

রাস্তার ক্ষেত্রফল $=$ বড় বর্গ $-$ ছোট বর্গ, আর $1$ হেক্টর $=10000$ বর্গমিটার।

$$\begin{aligned}
x^2-(x-8)^2 &= 10000 \\
x^2-(x^2-16x+64) &= 10000 \\
16x-64 &= 10000 \\
16x &= 10064 \\
x &= 629
\end{aligned}$$

ভিতরের বাহু $=629-8=621$ মিটার।

ভিতরের ক্ষেত্রফল $=621^2=385641$ বর্গমিটার $=\dfrac{385641}{10000}\approx38.56$ হেক্টর।

**উত্তর:** $385641$ বর্গমিটার বা $38.56$ হেক্টর (প্রায়)
:::
:::

::: warn
রাস্তার প্রস্থ একবার নয়, **দুবার** বাদ যায়: বাঁয়ে একবার, ডানে একবার। $(x-4)$ লেখা এ ধরনের অঙ্কের সবচেয়ে সাধারণ ভুল। আর রাস্তা মাঠের **বাইরে** হলে $2\times$ প্রস্থ যোগ করতে হয়, বাইরের বাহু হয় $x+2\times$ প্রস্থ।
:::

::: example উদাহরণ ১১
একটি সামান্তরিকক্ষেত্রের ক্ষেত্রফল $120$ বর্গ সেমি এবং একটি কর্ণ $24$ সেমি। বিপরীত কৌণিক বিন্দু থেকে ঐ কর্ণের উপর অঙ্কিত লম্বের দৈর্ঘ্য নির্ণয় করো।

::: sol
কর্ণ $d=24$ সেমি এবং লম্ব $h$ সেমি ধরো। কর্ণ ও তার উপর লম্ব জড়িত, তাই ক্ষেত্রফল $=dh$ সূত্রটি লাগবে।

::: fig চিত্র: কর্ণ $24$ সেমি, তার উপর লম্ব $h$
<svg viewBox="0 0 325 175" width="325">
<polygon points="30,90 294,90 118,35" class="fillB thin"/>
<polygon points="30,90 206,145 294,90 118,35" class="thick"/>
<line x1="30" y1="90" x2="294" y2="90" class="hl"/>
<line x1="118" y1="35" x2="118" y2="90" class="aux dash"/>
<path d="M127 90 l0 -9 l-9 -0" class="thin"/>
<text x="106" y="70" class="lbl" text-anchor="middle">h</text>
<text x="200" y="82" class="bn" text-anchor="middle">24 সেমি</text>
<text x="18" y="95" class="lbl" text-anchor="middle">A</text>
<text x="210" y="162" class="lbl" text-anchor="middle">B</text>
<text x="307" y="95" class="lbl" text-anchor="middle">C</text>
<text x="112" y="27" class="lbl" text-anchor="middle">D</text>
<text x="118" y="106" class="lbl" text-anchor="middle">E</text>
</svg>
:::

$$24h=120 \quad\Rightarrow\quad h=\frac{120}{24}=5$$

**উত্তর:** $5$ সেমি
:::
:::

::: example উদাহরণ ১২
একটি সামান্তরিকের বাহুর দৈর্ঘ্য $12$ মিটার ও $8$ মিটার এবং ক্ষুদ্রতম কর্ণটি $10$ মিটার। অপর কর্ণটির দৈর্ঘ্য নির্ণয় করো।

::: sol
**পরিকল্পনা:** তিন বাহু থেকে $\triangle ABD$-এর ক্ষেত্রফল $\rightarrow$ উচ্চতা $DF$ $\rightarrow$ $BE$ $\rightarrow$ সমকোণী $\triangle ACE$ থেকে $AC$।

::: fig চিত্র: $DF\perp AB$ এবং বর্ধিত $AB$-এর উপর $CE$ লম্ব
<svg viewBox="0 0 345 216" width="345" class="anim">
<polygon points="30,165 234,165 310.5,52.6 106.5,52.6" pathLength="1" class="draw s1"/>
<line x1="234" y1="165" x2="106.5" y2="52.6" pathLength="1" class="draw s2 hl"/>
<line x1="106.5" y1="52.6" x2="106.5" y2="165" class="aux dash s3"/>
<path d="M115.5 165 l0 -9 l-9 -0" class="thin s3"/>
<line x1="234" y1="165" x2="310.5" y2="165" class="dash s4"/>
<line x1="310.5" y1="52.6" x2="310.5" y2="165" class="aux dash s4"/>
<path d="M301.5 165 l0 -9 l9 -0" class="thin s4"/>
<line x1="30" y1="165" x2="310.5" y2="52.6" pathLength="1" class="draw s5 sC"/>
<text x="18" y="170" class="lbl" text-anchor="middle">A</text>
<text x="234" y="183" class="lbl" text-anchor="middle">B</text>
<text x="322.5" y="46" class="lbl" text-anchor="middle">C</text>
<text x="98.5" y="44" class="lbl" text-anchor="middle">D</text>
<text x="106.5" y="183" class="lbl s3" text-anchor="middle">F</text>
<text x="316.5" y="183" class="lbl s4" text-anchor="middle">E</text>
<line x1="30" y1="194" x2="234" y2="194" class="thin arrow2 s1"/>
<text x="132" y="209" class="num s1" text-anchor="middle">12</text>
<text x="56" y="105" class="num s1" text-anchor="middle">8</text>
<text x="145" y="76" class="num s2" text-anchor="middle">10</text>
</svg>
:::

$ABCD$ সামান্তরিকে $AB=12$, $AD=BC=8$, $BD=10$ মিটার। $DF\perp AB$ এবং $AB$-এর বর্ধিতাংশের উপর $CE\perp AE$ টানো। $CD\parallel AB$, তাই $CE=DF$।

**ধাপ ১: ক্ষেত্রফল।** $\triangle ABD$-এর অর্ধপরিসীমা $s=\dfrac{12+10+8}{2}=15$ মিটার।

$$\begin{aligned}
\triangle ABD &= \sqrt{15(15-12)(15-10)(15-8)} \\
&= \sqrt{15\times3\times5\times7}=\sqrt{1575}
\end{aligned}$$

**ধাপ ২: উচ্চতা।** $\dfrac12\cdot AB\cdot DF=\sqrt{1575}$, তাই

$$DF=\frac{\sqrt{1575}}{6}\approx6.61, \qquad DF^2=\frac{1575}{36}=43.75$$

**ধাপ ৩: $BE$।** সমকোণী $\triangle BCE$-এ

$$BE^2=BC^2-CE^2=64-43.75=20.25 \quad\Rightarrow\quad BE=4.5$$

**ধাপ ৪: কর্ণ $AC$।** $AE=AB+BE=12+4.5=16.5$ মিটার। সমকোণী $\triangle ACE$-এ

$$\begin{aligned}
AC^2 &= AE^2+CE^2 \\
&= 16.5^2+43.75 \\
&= 272.25+43.75=316 \\
AC &= \sqrt{316}\approx17.78
\end{aligned}$$

**উত্তর:** $17.78$ মিটার (প্রায়)

(পাঠ্যবইয়ে $17.77$ মিটার দেওয়া আছে; সেখানে মাঝের ধাপেই $DF\approx6.61$ আসন্ন মান বসানো হয়েছে, তাই শেষ অঙ্কে সামান্য তফাত।)
:::
:::

::: tip
**আসন্ন মান শেষে নাও।** উপরে $DF$-এর বদলে $DF^2=43.75$ রেখে দেওয়ায় হিসাব পুরো নিখুঁত থেকেছে।

**যাচাইয়ের সহজ উপায়:** সামান্তরিকের কর্ণ দুটির বর্গের যোগফল $=2\times$ (সন্নিহিত বাহু দুটির বর্গের যোগফল)। এখানে $2(12^2+8^2)=416$, আর $10^2+316=416$। মিলে গেল।
:::

::: example উদাহরণ ১৩
একটি রম্বসের একটি কর্ণ $10$ মিটার এবং ক্ষেত্রফল $120$ বর্গমিটার। অপর কর্ণ ও পরিসীমা নির্ণয় করো।

::: sol
::: fig চিত্র: অর্ধকর্ণ $12$ ও $5$ মিটার, তাই বাহু $13$ মিটার
<svg viewBox="0 0 325 170" width="325" class="anim">
<polygon points="30,85 162,85 162,30" class="fillB s3 thin"/>
<polygon points="30,85 162,140 294,85 162,30" pathLength="1" class="draw s1"/>
<line x1="30" y1="85" x2="294" y2="85" pathLength="1" class="draw s2 hl"/>
<line x1="162" y1="140" x2="162" y2="30" pathLength="1" class="draw s2 hl"/>
<path d="M171 85 l0 -9 l-9 -0" class="thin s3"/>
<text x="18" y="90" class="lbl" text-anchor="middle">A</text>
<text x="162" y="157" class="lbl" text-anchor="middle">B</text>
<text x="307" y="90" class="lbl" text-anchor="middle">C</text>
<text x="162" y="21" class="lbl" text-anchor="middle">D</text>
<text x="152" y="100" class="lbl s2" text-anchor="middle">O</text>
<text x="98" y="101" class="num s3" text-anchor="middle">12</text>
<text x="152" y="66" class="num s3" text-anchor="middle">5</text>
<text x="86" y="50" class="num s4" text-anchor="middle">13</text>
</svg>
:::

$BD=d_1=10$ মিটার এবং $AC=d_2$ মিটার ধরো।

$$\frac12\times10\times d_2=120 \quad\Rightarrow\quad 5d_2=120 \quad\Rightarrow\quad d_2=24$$

কর্ণদ্বয় $O$ বিন্দুতে পরস্পরকে সমকোণে সমদ্বিখণ্ডিত করে। তাই

$OD=\dfrac{10}{2}=5$ মিটার, $OA=\dfrac{24}{2}=12$ মিটার এবং $\angle AOD=90^\circ$।

$$AD=\sqrt{OA^2+OD^2}=\sqrt{12^2+5^2}=\sqrt{169}=13$$

পরিসীমা $=4\times13=52$ মিটার।

**উত্তর:** অপর কর্ণ $24$ মিটার, পরিসীমা $52$ মিটার
:::
:::

::: warn
বাহু বের করার সময় পুরো কর্ণ বসিও না। $\sqrt{24^2+10^2}=26$ রম্বসের বাহু নয়, বাহুর দ্বিগুণ। সমকোণী $\triangle AOD$-এর সমকোণ-সংলগ্ন বাহু দুটি হলো দুই **অর্ধকর্ণ**, আর রম্বসের বাহু $AD$ তার অতিভুজ।
:::

::: example উদাহরণ ১৪
একটি ট্রাপিজিয়ামের সমান্তরাল বাহু দুটির দৈর্ঘ্য $91$ সেমি ও $51$ সেমি এবং অপর বাহু দুটির দৈর্ঘ্য $37$ সেমি ও $13$ সেমি। ট্রাপিজিয়ামটির ক্ষেত্রফল নির্ণয় করো।

::: sol
সমান্তরাল বাহু দুটি জানা, শুধু $h$ জানা নেই। তাই $D$ ও $C$ থেকে $AB$-এর উপর $DE$ ও $CF$ লম্ব টানো।

::: fig চিত্র: দুই লম্ব $DE$ ও $CF$ ট্রাপিজিয়ামকে একটি আয়ত ও দুটি সমকোণী ত্রিভুজে ভাগ করে
<svg viewBox="0 0 390 125" width="460" class="anim">
<polygon points="22,80 41,80 41,34.4" class="fillB s3 thin"/>
<polygon points="234.8,80 367.8,80 234.8,34.4" class="fillB s3 thin"/>
<polygon points="41,80 234.8,80 234.8,34.4 41,34.4" class="fillA s3 thin"/>
<polygon points="22,80 367.8,80 234.8,34.4 41,34.4" pathLength="1" class="draw s1"/>
<line x1="41" y1="34.4" x2="41" y2="80" class="aux dash s2"/>
<line x1="234.8" y1="34.4" x2="234.8" y2="80" class="aux dash s2"/>
<path d="M48 80 l0 -7 l-7 -0" class="thin s2"/>
<path d="M241.8 80 l0 -7 l-7 -0" class="thin s2"/>
<text x="11" y="85" class="lbl" text-anchor="middle">A</text>
<text x="380" y="85" class="lbl" text-anchor="middle">B</text>
<text x="238.8" y="27" class="lbl" text-anchor="middle">C</text>
<text x="38" y="27" class="lbl" text-anchor="middle">D</text>
<text x="48" y="96" class="lbl s2" text-anchor="middle">E</text>
<text x="234.8" y="96" class="lbl s2" text-anchor="middle">F</text>
<text x="140" y="27" class="num s1" text-anchor="middle">51</text>
<text x="19" y="56" class="num s1" text-anchor="end">13</text>
<text x="310" y="50" class="num s1" text-anchor="middle">37</text>
<text x="53" y="62" class="lbl s2" text-anchor="middle">h</text>
<text x="224.8" y="62" class="lbl s2" text-anchor="middle">h</text>
<text x="31" y="96" class="lbl s4" text-anchor="middle">x</text>
<text x="305" y="96" class="num s4" text-anchor="middle">40 − <tspan class="lbl">x</tspan></text>
<text x="140" y="96" class="num s4" text-anchor="middle">51</text>
<line x1="22" y1="106" x2="367.8" y2="106" class="thin arrow2 s1"/>
<text x="195" y="120" class="num s1" text-anchor="middle">91</text>
</svg>
:::

$CDEF$ একটি আয়ত, তাই $EF=CD=51$ এবং $DE=CF=h$ সেমি। $AE=x$ ধরলে

$$BF=91-51-x=40-x$$

সমকোণী $\triangle ADE$ থেকে: $x^2+h^2=13^2=169 \quad\cdots(1)$

সমকোণী $\triangle BCF$ থেকে: $(40-x)^2+h^2=37^2=1369 \quad\cdots(2)$

$(2)$-কে ভেঙে $(1)$ বসাও:

$$\begin{aligned}
1600-80x+(x^2+h^2) &= 1369 \\
1600-80x+169 &= 1369 \\
80x &= 1769-1369=400 \\
x &= 5
\end{aligned}$$

$(1)$ থেকে $h^2=169-25=144$, অর্থাৎ $h=12$।

$$\text{ক্ষেত্রফল}=\frac12(91+51)\times12=71\times12=852$$

**উত্তর:** $852$ বর্গ সেমি
:::
:::

::: tip
মাঝের আয়তটি মনে মনে সরিয়ে দিলে দুই পাশের সমকোণী ত্রিভুজ জুড়ে একটিই ত্রিভুজ হয়, যার বাহু $13$, $37$ ও $91-51=40$ সেমি। এর অর্ধপরিসীমা $45$, ক্ষেত্রফল $\sqrt{45\times32\times8\times5}=240$। তাই $h=\dfrac{2\times240}{40}=12$। এই পথে $x$ ধরতেই হয় না।
:::
