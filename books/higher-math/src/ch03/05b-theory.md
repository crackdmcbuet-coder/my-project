### লম্ববিন্দু ও পরিকেন্দ্রের দূরত্বের সম্পর্ক

::: formula শীর্ষ থেকে লম্ববিন্দুর দূরত্ব
লম্ববিন্দু থেকে কোনো শীর্ষের দূরত্ব, পরিকেন্দ্র থেকে ঐ শীর্ষের **বিপরীত বাহুর** লম্ব দূরত্বের দ্বিগুণ। $BC$ এর মধ্যবিন্দু $P$ হলে $SP\perp BC$ এবং

$$OA=2\,SP$$
:::

পাঠ্যবইয়ে তথ্যটি প্রমাণ ছাড়া বলা আছে। প্রমাণটি ছোট, দেখে রাখলে মনে থাকবে।

::: fig চিত্র: $BK$ ব্যাস টানলে $AOCK$ একটি সামান্তরিক হয়
<svg viewBox="0 0 380 350" width="380" class="anim">
<circle cx="186.0" cy="181.6" r="148.8" class="thin"/>
<polygon points="236.4,41.6 236.4,142.4 326.0,232.0 326.0,131.2" class="fillB s5"/>
<polygon points="236.4,41.6 46.0,232.0 326.0,232.0"/>
<text x="238.4" y="32.6" class="lbl" text-anchor="middle">A</text>
<text x="32.0" y="243.0" class="lbl" text-anchor="middle">B</text>
<text x="340.0" y="245.0" class="lbl" text-anchor="middle">C</text>
<line x1="236.4" y1="41.6" x2="236.4" y2="232.0" pathLength="1" class="aux draw s1"/>
<path d="M245.4 232.0 L245.4 223.0 L236.4 223.0" class="thin s1"/>
<text x="236.4" y="252.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="326.0" y1="232.0" x2="186.0" y2="92.0" pathLength="1" class="aux draw s2"/>
<path d="M179.6 98.4 L186.0 104.7 L192.4 98.4" class="thin s2"/>
<text x="175.0" y="89.0" class="lbl s2" text-anchor="middle">F</text>
<circle cx="236.4" cy="142.4" r="3" class="dot s2"/>
<text x="223.4" y="143.4" class="lbl s2" text-anchor="middle">O</text>
<circle cx="186.0" cy="181.6" r="3" class="dot"/>
<text x="182.0" y="172.6" class="lbl" text-anchor="middle">S</text>
<line x1="186.0" y1="181.6" x2="186.0" y2="232.0" pathLength="1" class="hl thick draw s3"/>
<path d="M177.0 232.0 L177.0 223.0 L186.0 223.0" class="thin s3"/>
<text x="186.0" y="252.0" class="lbl s3" text-anchor="middle">P</text>
<line x1="46.0" y1="232.0" x2="326.0" y2="131.2" class="dash s4"/>
<circle cx="326.0" cy="131.2" r="3" class="dot s4"/>
<text x="340.0" y="134.2" class="lbl s4" text-anchor="middle">K</text>
<line x1="326.0" y1="131.2" x2="326.0" y2="232.0" pathLength="1" class="hl draw s5"/>
<line x1="326.0" y1="131.2" x2="236.4" y2="41.6" pathLength="1" class="hl draw s5"/>
<path d="M317.0 232.0 L317.0 223.0 L326.0 223.0" class="thin s5"/>
<path d="M230.0 48.0 L236.4 54.3 L242.8 48.0" class="thin s5"/>
<line x1="236.4" y1="41.6" x2="236.4" y2="142.4" pathLength="1" class="hl thick draw s6"/>
</svg>
:::

**অঙ্কন:** $B$, $S$ যোগ করে বাড়িয়ে দিই; তা পরিবৃত্তকে $K$ বিন্দুতে ছেদ করে। তাহলে $BK$ ব্যাস। $K,A$ ও $K,C$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $S$ হলো $BK$ এর, $P$ হলো $BC$ এর মধ্যবিন্দু; $\therefore KC=2\,SP$ | $\triangle BKC$-এ দুই বাহুর মধ্যবিন্দুর সংযোজক তৃতীয় বাহুর অর্ধেক |
| ২. $KC\perp BC$ এবং $KA\perp AB$ | অর্ধবৃত্তস্থ কোণ $\angle BCK$ ও $\angle BAK$ সমকোণ |
| ৩. $AO\parallel KC$ | $AO$ ও $KC$ উভয়ই $BC$ এর উপর লম্ব |
| ৪. $CO\parallel KA$ | $CO$ ও $KA$ উভয়ই $AB$ এর উপর লম্ব |
| ৫. $\therefore AOCK$ সামান্তরিক, তাই $OA=KC$ | বিপরীত বাহু সমান্তরাল |
| ৬. $\therefore OA=2\,SP$ | ধাপ ১ ও ৫ থেকে **(প্রমাণিত)** |

একইভাবে $OB$ ও $OC$ যথাক্রমে $S$ থেকে $CA$ ও $AB$ এর লম্ব দূরত্বের দ্বিগুণ। ($\angle A$ বা $\angle C$ সমকোণ হলে সামান্তরিকটি তৈরি হয় না, তবে সম্পর্কটি তখনও খাটে: $\angle A=90^\circ$ হলে $O$ ও $A$ একই বিন্দু, $S$ ও $P$ একই বিন্দু, তাই $OA=0=2\,SP$; $\angle C=90^\circ$ হলে $O$ ও $C$ একই বিন্দু এবং $S$, $P$ যথাক্রমে $AB$, $BC$ এর মধ্যবিন্দু, তাই $OA=CA=2\,SP$।)

::: warn
$OA$ এর জোড়া হলো $BC$ থেকে $S$ এর দূরত্ব, কারণ $A$ এর বিপরীত বাহু $BC$। $A$ শীর্ষের সঙ্গে $AB$ বা $AC$ থেকে $S$ এর দূরত্ব মেলালে ভুল হবে।
:::

### উপপাদ্য ১০: তিন কেন্দ্র এক রেখায়

::: formula উপপাদ্য ১০
ত্রিভুজের পরিকেন্দ্র, ভরকেন্দ্র ও লম্ববিন্দু **সমরেখ**।
:::

<div style="break-inside:avoid">

::: steps প্রমাণের পরিকল্পনা
1. **রেখা টানো:** $O$ ও $S$ যোগ করো; তা মধ্যমা $AP$ কে $G$ বিন্দুতে কাটে।
2. **সদৃশ ত্রিভুজ খোঁজো:** $AD\parallel SP$ থেকে $\triangle AGO$ ও $\triangle PGS$ সদৃশকোণী।
3. **অনুপাত বের করো:** $OA=2SP$ বসিয়ে $AG:GP=2:1$।
4. **সিদ্ধান্ত:** মধ্যমাকে শীর্ষের দিক থেকে $2:1$ এ ভাগ করে কেবল ভরকেন্দ্র, তাই $G$ ই ভরকেন্দ্র।
:::

</div>

::: fig চিত্র: উপপাদ্য ১০ — $\triangle AGO$ ও $\triangle PGS$ সদৃশকোণী
<svg viewBox="0 0 400 372" width="400" class="anim">
<circle cx="198.0" cy="196.0" r="159.4" class="thin"/>
<polygon points="252.0,46.0 48.0,250.0 348.0,250.0"/>
<text x="254.0" y="37.0" class="lbl" text-anchor="middle">A</text>
<text x="34.0" y="261.0" class="lbl" text-anchor="middle">B</text>
<text x="362.0" y="263.0" class="lbl" text-anchor="middle">C</text>
<polygon points="252.0,46.0 216.0,182.0 252.0,154.0" class="fillA s6"/>
<polygon points="198.0,250.0 216.0,182.0 198.0,196.0" class="fillB s6"/>
<line x1="252.0" y1="46.0" x2="252.0" y2="250.0" pathLength="1" class="aux draw s1"/>
<path d="M261.0 250.0 L261.0 241.0 L252.0 241.0" class="thin s1"/>
<text x="252.0" y="270.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="48.0" y1="250.0" x2="293.6" y2="134.4" pathLength="1" class="aux draw s1"/>
<path d="M289.8 126.3 L281.6 130.1 L285.5 138.3" class="thin s1"/>
<text x="307.6" y="135.4" class="lbl s1" text-anchor="middle">E</text>
<circle cx="252.0" cy="154.0" r="3" class="dot s1"/>
<text x="266.0" y="167.0" class="lbl s1" text-anchor="middle">O</text>
<circle cx="198.0" cy="196.0" r="3" class="dot s2"/>
<text x="184.0" y="201.0" class="lbl s2" text-anchor="middle">S</text>
<line x1="198.0" y1="196.0" x2="198.0" y2="250.0" pathLength="1" class="aux draw s2"/>
<path d="M189.0 250.0 L189.0 241.0 L198.0 241.0" class="thin s2"/>
<text x="198.0" y="270.0" class="lbl s2" text-anchor="middle">P</text>
<line x1="252.0" y1="46.0" x2="198.0" y2="250.0" pathLength="1" class="draw s3"/>
<line x1="198.0" y1="196.0" x2="252.0" y2="154.0" pathLength="1" class="hl thick draw s4"/>
<circle cx="216.0" cy="182.0" r="3" class="dot s5"/>
<text x="229.0" y="198.0" class="lbl s5" text-anchor="middle">G</text>
<path d="M241.8 84.7 A40 40 0 0 0 252.0 86.0" class="arc s6"/>
<path d="M204.7 224.9 A26 26 0 0 0 198.0 224.0" class="arc s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এর লম্ববিন্দু $O$, পরিকেন্দ্র $S$ এবং $AP$ একটি মধ্যমা। $O$ ও $S$ এর সংযোজক রেখা $AP$ কে $G$ বিন্দুতে ছেদ করে। $S$, $P$ যোগ করা হলো; তাহলে $SP\perp BC$। প্রমাণ করতে হবে, $S$, ভরকেন্দ্র ও $O$ সমরেখ। $G$ বিন্দুটি $SO$ রেখার উপরেই আছে, তাই $G$ যে $\triangle ABC$ এর ভরকেন্দ্র, এটুকু দেখানোই যথেষ্ট।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA=2\,SP$ | লম্ববিন্দু থেকে শীর্ষের দূরত্ব পরিকেন্দ্র থেকে বিপরীত বাহুর দূরত্বের দ্বিগুণ |
| ২. $AD\parallel SP$ | $AD$ ও $SP$ উভয়ই $BC$ এর উপর লম্ব |
| ৩. $\angle PAD=\angle APS$, অর্থাৎ $\angle OAG=\angle SPG$ | $AD\parallel SP$ এবং $AP$ ছেদক; একান্তর কোণ |
| ৪. $\angle AGO=\angle PGS$ | বিপ্রতীপ কোণ |
| ৫. $\angle AOG=\angle PSG$ | ত্রিভুজের অবশিষ্ট কোণ |
| ৬. $\triangle AGO$ ও $\triangle PGS$ সদৃশকোণী | ধাপ ৩, ৪, ৫ |
| ৭. $\dfrac{AG}{GP}=\dfrac{OA}{SP}=\dfrac{2\,SP}{SP}=\dfrac21$ | সদৃশকোণী ত্রিভুজের অনুরূপ বাহু সমানুপাতিক; ধাপ ১ |
| ৮. $G$ বিন্দু মধ্যমা $AP$ কে $2:1$ অনুপাতে ভাগ করে, তাই $G$ ভরকেন্দ্র | ভরকেন্দ্রের ধর্ম |
| ৯. $\therefore S$, $G$, $O$ সমরেখ | $G$ আছে $SO$ এর উপর **(প্রমাণিত)** |

::: tip
ধাপ ৬ থেকে আরেকটি অনুপাতও পাওয়া যায়: $\dfrac{OG}{GS}=\dfrac{OA}{SP}=2$। অর্থাৎ **$OG=2\,GS$**; ভরকেন্দ্র পরিকেন্দ্রের বেশি কাছে থাকে।
:::

::: warn
$AB=AC$ বা $\angle A=90^\circ$ হলে $A$, $O$, $S$, $P$ একই রেখায় পড়ে ($\angle A=90^\circ$ হলে $O$ ও $A$ একই বিন্দু, $S$ ও $P$ একই বিন্দু), তাই $\triangle AGO$ ও $\triangle PGS$ তৈরিই হয় না। তখন আলাদা প্রমাণ লাগে না: $S$, $G$, $O$ তিনটিই $AP$ রেখার উপর, তাই সমরেখ। সমবাহু ত্রিভুজে তিনটি একই বিন্দু।
:::

::: example উদাহরণ: তিন বাহু থেকে $SP$, $R$ ও $OA$
$\triangle ABC$-এ $AB=13$ সেমি, $BC=14$ সেমি, $CA=15$ সেমি। $S$ পরিকেন্দ্র, $O$ লম্ববিন্দু, $P$ হলো $BC$ এর মধ্যবিন্দু এবং $AD\perp BC$। $AD$, $SP$, পরিব্যাসার্ধ $R$ ও $OA$ নির্ণয় করো।

::: sol
::: fig চিত্র: $13, 14, 15$ সেমি বাহুর ত্রিভুজ
<svg viewBox="0 0 350 300" width="350" class="anim">
<polygon points="135.0,27.0 40.0,255.0 306.0,255.0" class="fillA"/>
<text x="135.0" y="18.0" class="lbl" text-anchor="middle">A</text>
<text x="26.0" y="266.0" class="lbl" text-anchor="middle">B</text>
<text x="320.0" y="266.0" class="lbl" text-anchor="middle">C</text>
<line x1="135.0" y1="27.0" x2="135.0" y2="255.0" pathLength="1" class="aux draw s1"/>
<path d="M126.0 255.0 L126.0 246.0 L135.0 246.0" class="thin s1"/>
<text x="135.0" y="275.0" class="lbl s1" text-anchor="middle">D</text>
<circle cx="135.0" cy="183.8" r="3" class="dot s1"/>
<text x="122.0" y="188.8" class="lbl s1" text-anchor="middle">O</text>
<line x1="173.0" y1="176.6" x2="173.0" y2="255.0" pathLength="1" class="hl draw s2"/>
<path d="M182.0 255.0 L182.0 246.0 L173.0 246.0" class="thin s2"/>
<text x="173.0" y="275.0" class="lbl s2" text-anchor="middle">P</text>
<circle cx="173.0" cy="176.6" r="3" class="dot s2"/>
<text x="186.0" y="178.6" class="lbl s2" text-anchor="middle">S</text>
<line x1="173.0" y1="176.6" x2="135.0" y2="27.0" class="dash s3"/>
<line x1="173.0" y1="176.6" x2="40.0" y2="255.0" class="dash s3"/>
<text x="164.0" y="98.8" class="lbl s3" text-anchor="middle">R</text>
<text x="71.5" y="142.0" class="num" text-anchor="middle">13</text>
<text x="234.5" y="138.0" class="num" text-anchor="middle">15</text>
<text x="233.0" y="278.0" class="num" text-anchor="middle">14</text>
</svg>
:::

**ধাপ ১ ($BD$ ও $AD$):** $CA^2=225<169+196=AB^2+BC^2$, তাই $\angle B$ সূক্ষ্মকোণ। উপপাদ্য ৪ অনুযায়ী

$$\begin{aligned}
CA^2&=AB^2+BC^2-2\cdot BC\cdot BD\\
225&=169+196-28\,BD\\
28\,BD&=140\\
BD&=5
\end{aligned}$$

$\therefore AD=\sqrt{13^2-5^2}=\sqrt{144}=12$ সেমি।

**ধাপ ২ ($SP$):** $BP=\dfrac{14}{2}=7$, তাই $PD=7-5=2$। ধরো, $SP=y$।

সমকোণী $\triangle SPB$ থেকে $SB^2=7^2+y^2$।

$S$ থেকে $AD$ এর উপর লম্ব টানলে তার দৈর্ঘ্য $PD=2$, আর $AD$ বরাবর $A$ পর্যন্ত বাকি অংশ $12-y$। তাই $SA^2=2^2+(12-y)^2$।

$$\begin{aligned}
49+y^2&=4+(12-y)^2 &&[SB=SA]\\
49+y^2&=4+144-24y+y^2\\
24y&=99\\
y&=\frac{33}{8}=4.125
\end{aligned}$$

**ধাপ ৩ ($R$ ও $OA$):**

$$\begin{aligned}
R^2&=49+\left(\frac{33}{8}\right)^2=\frac{3136+1089}{64}=\frac{4225}{64}\\
R&=\frac{65}{8}=8.125\\
OA&=2\,SP=2\times4.125=8.25
\end{aligned}$$

**যাচাই:** $OD=12-8.25=3.75$। আবার সমকোণী $\triangle OBD$ ও $\triangle CAD$-এ $\angle OBD=\angle CAD$ (দুটিই $\angle C$ এর পূরক কোণ, কারণ $BO\perp CA$ ও $AD\perp BC$)। ত্রিভুজ দুটি সদৃশ বলে $\dfrac{OD}{DC}=\dfrac{BD}{AD}$, তাই $OD=\dfrac{BD\cdot DC}{AD}=\dfrac{5\times9}{12}=3.75$; মিলে গেল।

**উত্তর:** $AD=12$ সেমি, $SP=4.125$ সেমি, $R=8.125$ সেমি, $OA=8.25$ সেমি
:::
:::

::: example উদাহরণ: সমকোণী ত্রিভুজের তিন কেন্দ্র
$\triangle ABC$-এ $\angle B=90^\circ$, $AB=6$ সেমি, $BC=8$ সেমি। পরিকেন্দ্র, ভরকেন্দ্র ও লম্ববিন্দু কোথায় দেখাও এবং $SG$ ও $GO$ নির্ণয় করো।

::: sol
::: fig চিত্র: সমকোণী ত্রিভুজে $O$ ও $B$ একই বিন্দু
<svg viewBox="0 0 330 250" width="330" class="anim">
<polygon points="45.0,36.0 45.0,210.0 277.0,210.0" class="fillA"/>
<path d="M45.0 201.0 L54.0 201.0 L54.0 210.0" class="thin"/>
<text x="35.0" y="31.0" class="lbl" text-anchor="middle">A</text>
<text x="41.0" y="233.0" class="lbl" text-anchor="middle">B = O</text>
<text x="291.0" y="221.0" class="lbl" text-anchor="middle">C</text>
<line x1="45.0" y1="210.0" x2="161.0" y2="123.0" pathLength="1" class="hl draw s1"/>
<circle cx="161.0" cy="123.0" r="3" class="dot s1"/>
<text x="173.0" y="119.0" class="lbl s1" text-anchor="middle">S</text>
<line x1="45.0" y1="36.0" x2="161.0" y2="210.0" pathLength="1" class="aux draw s2"/>
<text x="161.0" y="230.0" class="lbl s2" text-anchor="middle">P</text>
<circle cx="122.3" cy="152.0" r="3" class="dot s2"/>
<text x="138.3" y="160.0" class="lbl s2" text-anchor="middle">G</text>
<circle cx="45.0" cy="210.0" r="3" class="dot"/>
<text x="32.0" y="128.0" class="num" text-anchor="middle">6</text>
<text x="219.0" y="230.0" class="num" text-anchor="middle">8</text>
</svg>
:::

- **লম্ববিন্দু:** $AB\perp BC$, তাই $A$ থেকে $BC$ এর উপর লম্ব হলো $AB$ এবং $C$ থেকে $AB$ এর উপর লম্ব হলো $CB$। এরা $B$ তে মেলে। $\therefore O$ ও $B$ একই বিন্দু।
- **পরিকেন্দ্র:** $\angle B$ সমকোণ, তাই $AC$ পরিবৃত্তের ব্যাস। $\therefore S$ হলো $AC$ এর মধ্যবিন্দু।
- **ভরকেন্দ্র:** $S$ যেহেতু $AC$ এর মধ্যবিন্দু, $BS$ একটি মধ্যমা। তাই $G$ আছে $BS$ এর উপর, আর $BG:GS=2:1$।

$$\begin{aligned}
AC&=\sqrt{6^2+8^2}=10\\
BS&=SA=SC=\frac{10}{2}=5\\
SG&=\frac13\times5=\frac53,\qquad GO=\frac23\times5=\frac{10}{3}
\end{aligned}$$

এখানে $S$, $G$, $O$ সমরেখ এবং $OG=2\,GS$, ঠিক যেমন উপপাদ্য ১০ থেকে পাওয়ার কথা।

**উত্তর:** $SG=\dfrac53$ সেমি, $GO=\dfrac{10}{3}$ সেমি
:::
:::

### নববিন্দুবৃত্ত

::: concept নয়টি বিন্দু, একটি বৃত্ত
তিনটি বিন্দু (একই রেখায় না হলে) দিয়ে সব সময় একটি বৃত্ত আঁকা যায়। কিন্তু চতুর্থ আরেকটি বিন্দু সেই বৃত্তে পড়বে, এমন কোনো নিশ্চয়তা নেই। অথচ যেকোনো ত্রিভুজ থেকে নিয়ম মেনে পাওয়া নয়টি বিন্দু একই বৃত্তে পড়ে!
:::

::: formula নববিন্দুবৃত্ত (Nine Point Circle)
**ক)** যেকোনো ত্রিভুজের নিচের নয়টি বিন্দু একই বৃত্তের উপর থাকে; এই বৃত্তকে **নববিন্দুবৃত্ত** বলে।

- তিন বাহুর মধ্যবিন্দু: $P$, $Q$, $R$
- শীর্ষ থেকে বিপরীত বাহুর উপর তিন লম্বের পাদবিন্দু: $D$, $E$, $F$
- শীর্ষ ও লম্ববিন্দুর সংযোজক রেখাংশ $OA$, $OB$, $OC$ এর মধ্যবিন্দু: $U$, $V$, $W$

**খ)** নববিন্দুবৃত্তের কেন্দ্র $N$ হলো লম্ববিন্দু $O$ ও পরিকেন্দ্র $S$ এর সংযোজক রেখাংশের মধ্যবিন্দু।

**গ)** নববিন্দুবৃত্তের ব্যাসার্ধ পরিব্যাসার্ধের অর্ধেক, অর্থাৎ $\dfrac{R}{2}$ (এখানে $R$ পরিব্যাসার্ধ)।
:::

::: fig চিত্র: নববিন্দুবৃত্ত — নীল: বাহুর মধ্যবিন্দু, কমলা: লম্বের পাদবিন্দু, সবুজ: $OA, OB, OC$ এর মধ্যবিন্দু
<svg viewBox="0 0 440 370" width="440" class="anim">
<polygon points="331.2,40.8 36.0,336.0 396.0,336.0"/>
<text x="331.2" y="31.8" class="lbl" text-anchor="middle">A</text>
<text x="22.0" y="347.0" class="lbl" text-anchor="middle">B</text>
<text x="410.0" y="347.0" class="lbl" text-anchor="middle">C</text>
<circle cx="216.0" cy="336.0" r="4" class="fillA sA s1"/>
<text x="216.0" y="357.0" class="lbl tA s1" text-anchor="middle">P</text>
<circle cx="363.6" cy="188.4" r="4" class="fillA sA s1"/>
<text x="378.6" y="193.4" class="lbl tA s1" text-anchor="middle">Q</text>
<circle cx="183.6" cy="188.4" r="4" class="fillA sA s1"/>
<text x="171.6" y="184.4" class="lbl tA s1" text-anchor="middle">R</text>
<line x1="331.2" y1="40.8" x2="331.2" y2="336.0" pathLength="1" class="aux thin draw s2"/>
<path d="M339.2 336.0 L339.2 328.0 L331.2 328.0" class="thin s2"/>
<circle cx="331.2" cy="336.0" r="4" class="fillB sB s3"/>
<text x="331.2" y="357.0" class="lbl tB s3" text-anchor="middle">D</text>
<line x1="36.0" y1="336.0" x2="379.5" y2="260.6" pathLength="1" class="aux thin draw s2"/>
<path d="M377.7 252.8 L369.9 254.5 L371.6 262.3" class="thin s2"/>
<circle cx="379.5" cy="260.6" r="4" class="fillB sB s3"/>
<text x="393.5" y="261.6" class="lbl tB s3" text-anchor="middle">E</text>
<line x1="396.0" y1="336.0" x2="216.0" y2="156.0" pathLength="1" class="aux thin draw s2"/>
<path d="M210.3 161.7 L216.0 167.3 L221.7 161.7" class="thin s2"/>
<circle cx="216.0" cy="156.0" r="4" class="fillB sB s3"/>
<text x="204.0" y="152.0" class="lbl tB s3" text-anchor="middle">F</text>
<circle cx="331.2" cy="271.2" r="3" class="dot s3"/>
<text x="322.2" y="292.2" class="lbl s3" text-anchor="middle">O</text>
<circle cx="331.2" cy="156.0" r="4" class="fillC sC s4"/>
<text x="344.2" y="155.0" class="lbl tC s4" text-anchor="middle">U</text>
<circle cx="183.6" cy="303.6" r="4" class="fillC sC s4"/>
<text x="197.6" y="321.6" class="lbl tC s4" text-anchor="middle">V</text>
<circle cx="363.6" cy="303.6" r="4" class="fillC sC s4"/>
<text x="362.0" y="327.0" class="lbl tC s4" text-anchor="middle">W</text>
<circle cx="216.0" cy="220.8" r="3" class="dot s5"/>
<text x="208.0" y="214.8" class="lbl s5" text-anchor="middle">S</text>
<line x1="216.0" y1="220.8" x2="331.2" y2="271.2" class="dash s5"/>
<circle cx="273.6" cy="246.0" r="3" class="dot s6"/>
<text x="277.6" y="238.0" class="lbl s6" text-anchor="middle">N</text>
<circle cx="273.6" cy="246.0" r="106.9" pathLength="1" class="hl draw s7"/>
</svg>
:::

<div style="break-inside:avoid">

::: steps নববিন্দুবৃত্ত আঁকার ধাপ
1. **লম্ববিন্দু:** যেকোনো দুটি শীর্ষ থেকে লম্ব এঁকে $O$ বের করো।
2. **পরিকেন্দ্র:** যেকোনো দুই বাহুর লম্বদ্বিখণ্ডক এঁকে $S$ বের করো।
3. **কেন্দ্র:** $OS$ এর মধ্যবিন্দু $N$ নাও।
4. **বৃত্ত:** $N$ কে কেন্দ্র করে $NP$ ব্যাসার্ধ নিয়ে বৃত্ত আঁকো ($P$ একটি বাহুর মধ্যবিন্দু)। বাকি আটটি বিন্দু দিয়ে বৃত্তটি যাচ্ছে কি না মিলিয়ে নাও।
:::

</div>

#### কেন সত্য? (পাঠ্যবইয়ের বাইরে, বোঝার জন্য)

::: fig চিত্র: $OUSP$ সামান্তরিকের কর্ণ দুটি $N$ বিন্দুতে সমদ্বিখণ্ডিত
<svg viewBox="0 0 420 400" width="420" class="anim">
<circle cx="201.0" cy="182.2" r="172.2" class="thin"/>
<polygon points="293.8,37.2 56.0,275.0 346.0,275.0"/>
<text x="303.8" y="30.2" class="lbl" text-anchor="middle">A</text>
<text x="42.0" y="286.0" class="lbl" text-anchor="middle">B</text>
<text x="362.0" y="286.0" class="lbl" text-anchor="middle">C</text>
<line x1="293.8" y1="37.2" x2="293.8" y2="275.0" pathLength="1" class="aux draw s1"/>
<path d="M302.8 275.0 L302.8 266.0 L293.8 266.0" class="thin s1"/>
<text x="293.8" y="296.0" class="lbl s1" text-anchor="middle">D</text>
<circle cx="293.8" cy="222.8" r="3" class="dot s1"/>
<text x="306.8" y="229.8" class="lbl s1" text-anchor="middle">O</text>
<circle cx="293.8" cy="130.0" r="3" class="dot s2"/>
<text x="304.0" y="127.0" class="lbl s2" text-anchor="middle">U</text>
<circle cx="201.0" cy="182.2" r="3" class="dot s1"/>
<text x="187.0" y="187.2" class="lbl s1" text-anchor="middle">S</text>
<line x1="201.0" y1="182.2" x2="201.0" y2="275.0" pathLength="1" class="aux draw s1"/>
<text x="201.0" y="296.0" class="lbl s1" text-anchor="middle">P</text>
<path d="M192.0 275.0 L192.0 266.0 L201.0 266.0" class="thin s1"/>
<polygon points="293.8,222.8 293.8,130.0 201.0,182.2 201.0,275.0" class="fillB s3"/>
<line x1="201.0" y1="182.2" x2="293.8" y2="222.8" pathLength="1" class="hl draw s4"/>
<line x1="293.8" y1="130.0" x2="201.0" y2="275.0" pathLength="1" class="hl draw s4"/>
<circle cx="247.4" cy="202.5" r="3" class="dot s4"/>
<text x="243.4" y="189.5" class="lbl s4" text-anchor="middle">N</text>
<line x1="201.0" y1="182.2" x2="293.8" y2="37.2" pathLength="1" class="sC draw s5"/>
<circle cx="247.4" cy="202.5" r="86.1" pathLength="1" class="sD draw s6"/>
</svg>
:::

<div style="break-after:avoid">

$OA$ এর মধ্যবিন্দু $U$ এবং $OS$ এর মধ্যবিন্দু $N$।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OU=\dfrac12OA=SP$ এবং $OU\parallel SP$ | $OA=2\,SP$; উভয়ই $BC$ এর উপর লম্ব |
| ২. $OUSP$ সামান্তরিক, তাই $N$ কর্ণ $UP$ এরও মধ্যবিন্দু; $NU=NP$ | এক জোড়া বিপরীত বাহু সমান ও সমান্তরাল; কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে |
| ৩. $NU=\dfrac12SA=\dfrac R2$ | $\triangle OSA$-এ $N$, $U$ দুই বাহুর মধ্যবিন্দু |
| ৪. $ND=NU=NP=\dfrac R2$ | $\angle UDP=90^\circ$, তাই $D$ আছে $UP$ ব্যাসের বৃত্তে, যার কেন্দ্র $N$ |

অর্থাৎ $P$, $D$, $U$ তিনটিই $N$ থেকে $\dfrac R2$ দূরে। $B$ ও $C$ শীর্ষ নিয়ে একই কাজ করলে $Q,E,V$ ও $R,F,W$ বিন্দুগুলোও একই $N$ থেকে একই $\dfrac R2$ দূরে পাওয়া যায়। তাই নয়টি বিন্দুই এক বৃত্তে। ($AB=AC$ বা $\angle A=90^\circ$ হলে $O,U,S,P$ এক রেখায় পড়ে, সামান্তরিক হয় না; ফলাফল তখনও একই থাকে।)

::: tip
$SG:GO=1:2$ এবং $SN=NO$ মিলিয়ে চারটি বিন্দুর ছবি একবারে মনে রাখো: $SO$ কে $6$ ভাগ করলে $S$ থেকে $G$ আছে $2$ ভাগ দূরে, $N$ আছে $3$ ভাগ দূরে।
:::

::: fig চিত্র: $SO$ রেখাংশে চার বিন্দুর ক্রম, $SG:GN:NO=2:1:3$
<svg viewBox="0 0 480 120" width="440">
<line x1="30.0" y1="60.0" x2="450.0" y2="60.0" class="thick"/>
<circle cx="30.0" cy="60.0" r="5" class="dot"/>
<text x="30.0" y="45.0" class="lbl tA" text-anchor="middle">S</text>
<text x="30.0" y="113.0" class="bn" text-anchor="middle">পরিকেন্দ্র</text>
<circle cx="170.0" cy="60.0" r="5" class="dot"/>
<text x="170.0" y="45.0" class="lbl tC" text-anchor="middle">G</text>
<text x="156.0" y="113.0" class="bn" text-anchor="middle">ভরকেন্দ্র</text>
<circle cx="240.0" cy="60.0" r="5" class="dot"/>
<text x="240.0" y="45.0" class="lbl tD" text-anchor="middle">N</text>
<text x="274.0" y="113.0" class="bn" text-anchor="middle">নববিন্দু-কেন্দ্র</text>
<circle cx="450.0" cy="60.0" r="5" class="dot"/>
<text x="450.0" y="45.0" class="lbl tB" text-anchor="middle">O</text>
<text x="450.0" y="113.0" class="bn" text-anchor="middle">লম্ববিন্দু</text>
<text x="100.0" y="83.0" class="num" text-anchor="middle">2</text>
<text x="205.0" y="83.0" class="num" text-anchor="middle">1</text>
<text x="345.0" y="83.0" class="num" text-anchor="middle">3</text>
</svg>
:::

::: warn
- নববিন্দুবৃত্ত ও পরিবৃত্ত আলাদা। পরিবৃত্ত যায় তিন **শীর্ষ** দিয়ে, কেন্দ্র $S$, ব্যাসার্ধ $R$; নববিন্দুবৃত্তের কেন্দ্র $N$, ব্যাসার্ধ $\dfrac R2$।
- বিশেষ ত্রিভুজে কয়েকটি বিন্দু মিশে যেতে পারে। যেমন $AB=AC$ হলে $D$ ও $P$ একই বিন্দু। তখন আলাদা বিন্দু নয়টির কম হয়, কিন্তু সূত্র ঠিকই থাকে।
:::

::: example উদাহরণ: নববিন্দুবৃত্তের কেন্দ্র ও ব্যাসার্ধ
একটি ত্রিভুজের পরিব্যাসার্ধ $10$ সেমি এবং পরিকেন্দ্র থেকে লম্ববিন্দুর দূরত্ব $SO=12$ সেমি। নির্ণয় করো: (ক) নববিন্দুবৃত্তের ব্যাসার্ধ, (খ) $SN$, (গ) $SG$ ও $GN$।

::: sol
**(ক)** ব্যাসার্ধ $=\dfrac R2=\dfrac{10}{2}=5$ সেমি।

**(খ)** $N$ হলো $SO$ এর মধ্যবিন্দু, তাই $SN=\dfrac{12}{2}=6$ সেমি।

**(গ)** $OG=2\,GS$, তাই $SG=\dfrac13\,SO=\dfrac{12}{3}=4$ সেমি এবং $GN=SN-SG=6-4=2$ সেমি।

**উত্তর:** (ক) $5$ সেমি; (খ) $6$ সেমি; (গ) $SG=4$ সেমি, $GN=2$ সেমি
:::
:::

::: example উদাহরণ: সমকোণী ত্রিভুজের নববিন্দুবৃত্ত
সমকোণী ত্রিভুজের সমকোণ সংলগ্ন বাহু $6$ সেমি ও $8$ সেমি। এর নববিন্দুবৃত্তের ব্যাসার্ধ ও ক্ষেত্রফল নির্ণয় করো।

::: sol
অতিভুজ $=\sqrt{6^2+8^2}=10$ সেমি। সমকোণী ত্রিভুজে অতিভুজই পরিবৃত্তের ব্যাস, তাই $R=5$ সেমি।

$$\begin{aligned}
\text{নববিন্দুবৃত্তের ব্যাসার্ধ}&=\frac R2=2.5\text{ সেমি}\\
\text{ক্ষেত্রফল}&=\pi(2.5)^2=6.25\pi\approx19.63\text{ বর্গ সেমি}
\end{aligned}$$

**উত্তর:** ব্যাসার্ধ $2.5$ সেমি, ক্ষেত্রফল $6.25\pi\approx19.63$ বর্গ সেমি
:::
:::
