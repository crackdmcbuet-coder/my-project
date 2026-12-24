::: q ১১
$\triangle ABC$ ও $\triangle DEF$ এর $\angle A=\angle D$। প্রমাণ করো যে, $\triangle ABC:\triangle DEF=AB\cdot AC:DE\cdot DF$।
:::
::: sol
::: fig চিত্র: $\angle A=\angle D$, $BM\perp AC$, $EN\perp DF$
<svg viewBox="0 0 420 195" width="400" class="anim">
<polygon points="30,160 109.5,32.8 109.5,160" class="fillA s4"/>
<polygon points="255,160 310.6,71 310.6,160" class="fillA s4"/>
<polygon points="30,160 109.5,32.8 200,160" pathLength="1" class="draw s1"/>
<polygon points="255,160 310.6,71 390,160" pathLength="1" class="draw s1"/>
<path d="M 41.7 141.3 A 22 22 0 0 1 52 160" class="arc s2"/>
<path d="M 266.7 141.3 A 22 22 0 0 1 277 160" class="arc s2"/>
<line x1="109.5" y1="32.8" x2="109.5" y2="160" pathLength="1" class="draw aux s3"/>
<line x1="310.6" y1="71" x2="310.6" y2="160" pathLength="1" class="draw aux s3"/>
<path d="M 109.5 150 L 119.5 150 L 119.5 160" class="thin s3"/>
<path d="M 310.6 150 L 320.6 150 L 320.6 160" class="thin s3"/>
<text x="22" y="179" class="lbl s1" text-anchor="middle">A</text>
<text x="109.5" y="25.8" class="lbl s1" text-anchor="middle">B</text>
<text x="208" y="179" class="lbl s1" text-anchor="middle">C</text>
<text x="109.5" y="181" class="lbl s3" text-anchor="middle">M</text>
<text x="247" y="179" class="lbl s1" text-anchor="middle">D</text>
<text x="310.6" y="64" class="lbl s1" text-anchor="middle">E</text>
<text x="398" y="179" class="lbl s1" text-anchor="middle">F</text>
<text x="310.6" y="181" class="lbl s3" text-anchor="middle">N</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\angle A=\angle D$। প্রমাণ করতে হবে যে, $\triangle ABC:\triangle DEF=AB\cdot AC:DE\cdot DF$।

**অঙ্কন:** $B$ থেকে $AC$ এর উপর $BM$ লম্ব এবং $E$ থেকে $DF$ এর উপর $EN$ লম্ব আঁকি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABM$ ও $\triangle DEN$-এ $\angle BAM=\angle EDN$ | দেওয়া আছে, $\angle A=\angle D$ |
| ২. $\angle AMB=\angle DNE$ | অঙ্কন অনুসারে প্রত্যেকে এক সমকোণ |
| ৩. $\therefore \triangle ABM$ ও $\triangle DEN$ সদৃশকোণী | দুইটি কোণ সমান, তাই তৃতীয় কোণও সমান |
| ৪. $\dfrac{BM}{EN}=\dfrac{AB}{DE}$ | উপপাদ্য ৩২ |

এখন ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা সূত্রে, $AC$ ও $DF$ কে ভূমি ধরে

$$\begin{aligned}
\frac{\triangle ABC}{\triangle DEF} &= \frac{\frac12\times AC\times BM}{\frac12\times DF\times EN} \\[4pt]
&= \frac{AC}{DF}\times\frac{BM}{EN} \\[4pt]
&= \frac{AC}{DF}\times\frac{AB}{DE} \qquad [\text{ধাপ ৪ থেকে}] \\[4pt]
&= \frac{AB\cdot AC}{DE\cdot DF}
\end{aligned}$$

$\therefore \triangle ABC:\triangle DEF=AB\cdot AC:DE\cdot DF$ **(প্রমাণিত)**

::: tip
$\angle A$ ও $\angle D$ স্থূলকোণ হলে লম্ব দুইটি $CA$ ও $FD$ এর বর্ধিতাংশে পড়বে। তখন $\angle BAM=180^\circ-\angle A=180^\circ-\angle D=\angle EDN$, তাই প্রমাণ একই থাকে। আর কোণ দুইটি সমকোণ হলে $BM=AB$ ও $EN=DE$, ফলে ধাপ ৪ সরাসরি সত্য।
:::
:::

::: q ১২
চিত্রে $ABC$ এবং $DEF$ দুইটি সদৃশ ত্রিভুজ।

::: fig চিত্র: সদৃশ ত্রিভুজ $ABC$ ও $DEF$
<svg viewBox="0 0 410 175" width="390">
<polygon points="130,35 30,140 195,140" class="fillA"/>
<polygon points="330,56 250,140 382,140" class="fillB"/>
<line x1="130" y1="35" x2="130" y2="140" class=""/>
<line x1="330" y1="56" x2="330" y2="140" class=""/>
<path d="M 130 130 L 120 130 L 120 140" class="thin"/>
<path d="M 330 130 L 320 130 L 320 140" class="thin"/>
<text x="130" y="28" class="lbl" text-anchor="middle">A</text>
<text x="24" y="159" class="lbl" text-anchor="middle">B</text>
<text x="201" y="159" class="lbl" text-anchor="middle">C</text>
<text x="130" y="161" class="lbl" text-anchor="middle">M</text>
<text x="330" y="49" class="lbl" text-anchor="middle">D</text>
<text x="244" y="159" class="lbl" text-anchor="middle">E</text>
<text x="388" y="159" class="lbl" text-anchor="middle">F</text>
<text x="330" y="161" class="lbl" text-anchor="middle">N</text>
</svg>
:::

(ক) ত্রিভুজ দুইটির অনুরূপ বাহু ও অনুরূপ কোণগুলোর নাম লেখো।

(খ) প্রমাণ করো যে, $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}=\dfrac{BC^2}{EF^2}$

(গ) যদি $BC=3$ সে.মি., $EF=8$ সে.মি., $\angle B=60^\circ$, $\dfrac{BC}{AB}=\dfrac32$ এবং $\triangle ABC$ এর ক্ষেত্রফল $3$ বর্গ সে.মি. হয়, তবে $\triangle DEF$ অঙ্কন করো এবং এর ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
**(ক)** $\triangle ABC$ ও $\triangle DEF$ সদৃশ; $A$, $B$, $C$ শীর্ষের অনুরূপ শীর্ষ যথাক্রমে $D$, $E$, $F$।

| অনুরূপ কোণ (পরস্পর সমান) | অনুরূপ বাহু (সমানুপাতিক) |
|---|---|
| $\angle A$ ও $\angle D$ | $BC$ ও $EF$ |
| $\angle B$ ও $\angle E$ | $AC$ ও $DF$ |
| $\angle C$ ও $\angle F$ | $AB$ ও $DE$ |

**(খ)** **বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$ সদৃশ; $AM\perp BC$ এবং $DN\perp EF$। প্রমাণ করতে হবে যে, $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}=\dfrac{BC^2}{EF^2}$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{\frac12\times BC\times AM}{\frac12\times EF\times DN}=\dfrac{BC}{EF}\times\dfrac{AM}{DN}$ | ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা |
| ২. $\triangle ABM$ ও $\triangle DEN$-এ $\angle B=\angle E$,<br>$\angle AMB=\angle DNE$ | সদৃশ ত্রিভুজের অনুরূপ কোণ;<br>প্রত্যেকে এক সমকোণ |
| ৩. $\therefore \triangle ABM$ ও $\triangle DEN$ সদৃশকোণী এবং $\dfrac{AM}{DN}=\dfrac{AB}{DE}$ | অবশিষ্ট কোণও সমান; উপপাদ্য ৩২ |
| ৪. $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ | $\triangle ABC$ ও $\triangle DEF$ সদৃশ |
| ৫. $\dfrac{AM}{DN}=\dfrac{BC}{EF}$ | ধাপ ৩ ও ৪ থেকে |
| ৬. $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{BC}{EF}\times\dfrac{BC}{EF}=\dfrac{BC^2}{EF^2}$ | ধাপ ১ ও ৫ থেকে |
| ৭. $\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}=\dfrac{BC^2}{EF^2}$ | ধাপ ৪ এর অনুপাতগুলোকে বর্গ করে |

$\therefore \dfrac{\triangle ABC}{\triangle DEF}=\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}=\dfrac{BC^2}{EF^2}$ **(প্রমাণিত)**

**(গ)** **প্রয়োজনীয় মাপ:** $\triangle ABC$ ও $\triangle DEF$ সদৃশ, তাই $\angle E=\angle B=60^\circ$ এবং

$$\begin{aligned}
\frac{AB}{DE}&=\frac{BC}{EF} \\
\Rightarrow \frac{EF}{DE}&=\frac{BC}{AB}=\frac32 \\
\Rightarrow DE&=\frac23\times EF=\frac23\times 8=\frac{16}{3}\approx 5.33\text{ সে.মি.}
\end{aligned}$$

অর্থাৎ $EF$ কে $2:1$ অনুপাতে ভাগ করলে বড় অংশটিই হবে $DE$ এর সমান। তাই স্কেলে $5.33$ আন্দাজ না করেও $DE$ নিখুঁতভাবে পাওয়া যায়।

<div style="break-after:avoid">

**অঙ্কনের বিবরণ:**

</div>

1. $EF=8$ সে.মি. রেখাংশ নিই।
2. $E$ বিন্দুতে $EF$ এর নিচের দিকে যেকোনো সূক্ষ্মকোণ $\angle FEY$ আঁকি। $EY$ রশ্মি থেকে পরপর তিনটি সমান অংশ $ER=RS=ST$ কেটে নিই।
3. $T,F$ যোগ করি। $S$ বিন্দু দিয়ে $TF$ এর সমান্তরাল $SP$ আঁকি (চিত্রে $\angle ESP=\angle ETF$ এঁকে); $SP$ রেখা $EF$ কে $P$ বিন্দুতে ছেদ করে।
4. $E$ বিন্দুতে $EF$ এর উপরের দিকে $\angle FEX=60^\circ$ আঁকি।
5. $E$ কে কেন্দ্র করে $EP$ এর সমান ব্যাসার্ধ নিয়ে বৃত্তচাপ আঁকি; তা $EX$ কে $D$ বিন্দুতে ছেদ করে।
6. $D,F$ যোগ করি। তাহলে $\triangle DEF$ ই উদ্দিষ্ট ত্রিভুজ।

::: fig চিত্র: $\triangle DEF$ অঙ্কন; $EF=8$ সে.মি., $\angle E=60^\circ$, $DE=EP=\dfrac23EF$
<svg viewBox="0 0 400 360" width="400" class="anim">
<polygon points="146.7,40.2 40,225 360,225" class="fillB s8"/>
<line x1="40" y1="225" x2="360" y2="225" pathLength="1" class="draw s1"/>
<line x1="40" y1="225" x2="277.3" y2="340.7" pathLength="1" class="draw aux s2"/>
<path d="M 106.1 266.3 A 78 78 0 0 0 113.3 251.7" pathLength="1" class="arc draw s3"/>
<path d="M 176.3 300.5 A 78 78 0 0 0 183.4 285.9" pathLength="1" class="arc draw s3"/>
<path d="M 246.4 334.7 A 78 78 0 0 0 253.5 320.1" pathLength="1" class="arc draw s3"/>
<line x1="250.3" y1="327.6" x2="360" y2="225" pathLength="1" class="draw aux s4"/>
<line x1="180.2" y1="293.4" x2="253.3" y2="225" pathLength="1" class="draw aux s5"/>
<path d="M 262 316.6 A 16 16 0 0 0 235.9 320.6" class="arc s5"/>
<path d="M 191.9 282.5 A 16 16 0 0 0 165.8 286.4" class="arc s5"/>
<circle cx="253.3" cy="225" r="2.5" class="dot s5"/>
<path d="M 95.7 230.9 A 56 56 0 0 0 61 173.1" pathLength="1" class="arc draw s6"/>
<path d="M 78.7 171.7 A 56 56 0 0 0 58.5 183.4" pathLength="1" class="arc draw s6"/>
<line x1="40" y1="225" x2="160.7" y2="16" pathLength="1" class="draw aux s6"/>
<path d="M 252.8 239.9 A 213.3 213.3 0 0 0 136.9 34.9" pathLength="1" class="arc draw s7"/>
<circle cx="146.7" cy="40.2" r="2.5" class="dot s7"/>
<line x1="40" y1="225" x2="146.7" y2="40.2" pathLength="1" class="draw thick s8"/>
<line x1="146.7" y1="40.2" x2="360" y2="225" pathLength="1" class="draw thick s8"/>
<line x1="40" y1="225" x2="360" y2="225" pathLength="1" class="draw thick s8"/>
<text x="26" y="230" class="lbl s1" text-anchor="middle">E</text>
<text x="374" y="230" class="lbl s1" text-anchor="middle">F</text>
<text x="287.3" y="351.7" class="lbl s2" text-anchor="middle">Y</text>
<text x="106.1" y="281.2" class="lbl s3" text-anchor="middle">R</text>
<text x="176.2" y="315.4" class="lbl s3" text-anchor="middle">S</text>
<text x="246.3" y="349.6" class="lbl s3" text-anchor="middle">T</text>
<text x="265.3" y="218" class="lbl s5" text-anchor="middle">P</text>
<text x="172.7" y="21" class="lbl s6" text-anchor="middle">X</text>
<text x="122" y="204" class="num s6" text-anchor="middle">60°</text>
<text x="128.7" y="49.2" class="lbl s7" text-anchor="middle">D</text>
<text x="160.8" y="244" class="bn s1" text-anchor="middle">8 সে.মি.</text>
</svg>
:::

**প্রমাণ:** $\triangle ETF$-এ $SP\parallel TF$, তাই $EP:PF=ES:ST=2:1$ (উপপাদ্য ২৮)। অতএব $DE=EP=\dfrac23EF$, অর্থাৎ $\dfrac{EF}{DE}=\dfrac32=\dfrac{BC}{AB}$। একান্তরকরণ ও ব্যস্তকরণ করে $\dfrac{AB}{DE}=\dfrac{BC}{EF}$।

আবার $\angle E=60^\circ=\angle B$। সমান কোণ সংলগ্ন বাহুগুলো সমানুপাতিক বলে $\triangle ABC$ ও $\triangle DEF$ সদৃশ (উপপাদ্য ৩৪)। **(প্রমাণিত)**

**ক্ষেত্রফল নির্ণয়:** (খ) থেকে

$$\begin{aligned}
\frac{\triangle ABC}{\triangle DEF}&=\frac{BC^2}{EF^2} \\[4pt]
\Rightarrow \frac{3}{\triangle DEF}&=\frac{3^2}{8^2}=\frac{9}{64} \\[4pt]
\Rightarrow \triangle DEF&=\frac{3\times 64}{9}=\frac{64}{3}=21\frac13
\end{aligned}$$

**উত্তর:** $\triangle DEF$ এর ক্ষেত্রফল $\dfrac{64}{3}$ বর্গ সে.মি. বা প্রায় $21.33$ বর্গ সে.মি.।

::: warn প্রশ্নের তথ্যে সামান্য অসংগতি
$BC=3$, $AB=2$ সে.মি. ও $\angle B=60^\circ$ হলে $\triangle ABC$ এর প্রকৃত ক্ষেত্রফল $\dfrac12\times3\times2\times\sin60^\circ\approx2.6$ বর্গ সে.মি., $3$ নয়। তাই আঁকা ত্রিভুজটি মেপে ক্ষেত্রফল পাবে প্রায় $18.5$ বর্গ সে.মি.। প্রশ্নে ক্ষেত্রফল $3$ দেওয়া আছে বলে পরীক্ষায় উত্তর হবে $\dfrac{64}{3}$ বর্গ সে.মি.।
:::
:::
