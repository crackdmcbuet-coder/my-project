## অনুশীলনী ৩.২

::: tip এই অনুশীলনীতে যা যা লাগবে
- **সদৃশতা (উপপাদ্য ৬):** দুই ত্রিভুজের দুই জোড়া কোণ সমান হলেই ত্রিভুজ দুটি সদৃশ, তাই অনুরূপ বাহুগুলো সমানুপাতিক।
- **উপপাদ্য ৮:** একটি কোণ সমান এবং সেই কোণ সংলগ্ন বাহুগুলো সমানুপাতিক হলে ত্রিভুজ দুটি সদৃশ।
- **উপপাদ্য ৯:** সদৃশ ত্রিভুজের ক্ষেত্রফলের অনুপাত $=$ অনুরূপ বাহুর বর্গের অনুপাত।
- **বৃত্ত:** একই চাপের উপর বৃত্তস্থ কোণগুলো সমান; অর্ধবৃত্তস্থ কোণ $90^\circ$; বৃত্তস্থ চতুর্ভুজের বিপরীত কোণের যোগফল $180^\circ$।
- **অ্যাপোলোনিয়াস:** $\triangle ABC$ এর মধ্যমা $AD$ হলে $AB^2+AC^2=2(AD^2+BD^2)$। ভরকেন্দ্র প্রতিটি মধ্যমাকে $2:1$ অনুপাতে ভাগ করে।
- **কৌশল:** $x\cdot y=z\cdot w$ প্রমাণ করতে হলে $\dfrac{x}{z}=\dfrac{w}{y}$ লিখে দেখো, কোন দুটি ত্রিভুজ সদৃশ হওয়া দরকার।
:::

::: q ১
$ABC$ ত্রিভুজের পরিবৃত্তস্থ যেকোনো বিন্দু $P$ থেকে $BC$ ও $CA$ এর উপর $PD$ ও $PE$ লম্ব অঙ্কন করা হয়েছে। যদি $ED$ রেখাংশ $AB$ কে $O$ বিন্দুতে ছেদ করে, তবে প্রমাণ করো যে, $PO$ রেখা $AB$ এর উপর লম্ব, অর্থাৎ $PO\perp AB$।
:::
::: sol
::: fig চিত্র: $P$ থেকে লম্ব $PD$, $PE$ এবং $ED$ ও $AB$ এর ছেদবিন্দু $O$ (একই রঙের দাগ দেওয়া কোণগুলো সমান)
<svg viewBox="0 0 310 315" width="330" class="anim">
<circle cx="155.0" cy="175.0" r="125.0" class="thin"/>
<polygon points="176.7,51.9 37.5,217.8 275.7,207.4" class="fillA"/>
<line x1="176.7" y1="51.9" x2="153.3" y2="15.2" class="dash"/>
<line x1="78.0" y1="76.5" x2="84.1" y2="215.7" pathLength="1" class="draw s1 aux"/>
<path d="M 83.7 206.7 L 92.7 206.3 L 93.1 215.3" class="thin s1"/>
<line x1="78.0" y1="76.5" x2="159.4" y2="24.7" pathLength="1" class="draw s2 aux"/>
<path d="M 151.8 29.5 L 156.6 37.1 L 164.2 32.3" class="thin s2"/>
<line x1="159.4" y1="24.7" x2="84.1" y2="215.7" pathLength="1" class="draw s3 thick hl"/>
<line x1="78.0" y1="76.5" x2="176.7" y2="51.9" pathLength="1" class="draw s4 thin"/>
<line x1="78.0" y1="76.5" x2="275.7" y2="207.4" pathLength="1" class="draw s4 thin"/>
<path d="M 142.5 35.4 A 20 20 0 0 0 152.0 43.3" class="arc s5"/>
<path d="M 250.7 190.8 A 30 30 0 0 0 245.8 208.7" class="arc s5"/>
<path d="M 157.3 56.7 A 20 20 0 0 0 163.9 67.2" class="arc s6"/>
<line x1="78.0" y1="76.5" x2="123.8" y2="114.9" pathLength="1" class="draw s7 thick sC"/>
<path d="M 117.7 109.8 L 112.6 115.9 L 118.7 121.0" class="thin s8"/>
<circle cx="176.7" cy="51.9" r="2.5" class="dot"/>
<text x="190.7" y="52.9" class="lbl" text-anchor="middle">A</text>
<circle cx="37.5" cy="217.8" r="2.5" class="dot"/>
<text x="24.5" y="226.8" class="lbl" text-anchor="middle">B</text>
<circle cx="275.7" cy="207.4" r="2.5" class="dot"/>
<text x="288.7" y="216.4" class="lbl" text-anchor="middle">C</text>
<circle cx="78.0" cy="76.5" r="2.5" class="dot"/>
<text x="69.0" y="71.5" class="lbl" text-anchor="middle">P</text>
<circle cx="84.1" cy="215.7" r="2.5" class="dot s1"/>
<text x="84.1" y="235.7" class="lbl s1" text-anchor="middle">D</text>
<circle cx="159.4" cy="24.7" r="2.5" class="dot s2"/>
<text x="169.4" y="20.7" class="lbl s2" text-anchor="middle">E</text>
<circle cx="123.8" cy="114.9" r="2.5" class="dot s3"/>
<text x="134.8" y="136.9" class="lbl s3" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $P$ বিন্দুটি $\triangle ABC$ এর পরিবৃত্তের উপর অবস্থিত। $PD\perp BC$ এবং $PE\perp CA$ (চিত্রে $E$ আছে $CA$ এর বর্ধিতাংশের উপর)। $ED$ রেখাংশ $AB$ কে $O$ বিন্দুতে ছেদ করে। প্রমাণ করতে হবে যে, $PO\perp AB$।

**অঙ্কন:** $P,A$; $P,C$ এবং $P,O$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PEC=\angle PDC=90^\circ$ | $PE\perp CA$, $PD\perp BC$ |
| ২. $\angle PEC+\angle PDC=180^\circ$, তাই $P,E,C,D$ সমবৃত্ত | চতুর্ভুজ $PECD$ এর বিপরীত কোণ দুটি পরস্পর সম্পূরক |
| ৩. $\angle PED=\angle PCD$ | ঐ বৃত্তে একই চাপ $PD$ এর উপর বৃত্তস্থ কোণ |
| ৪. $\angle PCB=\angle PAB$ | $\triangle ABC$ এর পরিবৃত্তে একই চাপ $PB$ এর উপর বৃত্তস্থ কোণ |
| ৫. $\therefore \angle PEO=\angle PAO$ | ধাপ ৩ ও ৪; $O$ আছে $ED$ ও $AB$ উভয়ের উপর, আর $D$ আছে $CB$ এর উপর |
| ৬. $\therefore P,E,A,O$ সমবৃত্ত | $PO$ রেখাংশ তার একই পাশের দুই বিন্দু $E$ ও $A$ তে সমান কোণ উৎপন্ন করে |
| ৭. $\angle PEA+\angle POA=180^\circ$ | বৃত্তস্থ চতুর্ভুজ $PEAO$ এর বিপরীত কোণ |
| ৮. $\angle PEA=90^\circ$ | $PE\perp CA$ |
| ৯. $\therefore \angle POA=180^\circ-90^\circ=90^\circ$ | ধাপ ৭ ও ৮ |

অর্থাৎ $PO\perp AB$। **(প্রমাণিত)**

::: tip অন্য অবস্থানে
$D$ যদি $CB$ এর বর্ধিতাংশে আর $E$ যদি $CA$ বাহুর উপরে পড়ে, তবে উপরের প্রমাণে $A$ ও $B$ এবং $E$ ও $D$ এর ভূমিকা অদলবদল করলেই একই ফল পাওয়া যায়। $ED$ রেখাংশ $AB$ বাহুকে $A$ ও $B$ এর মাঝের কোনো বিন্দুতে ছেদ করলে এই দুই অবস্থান ছাড়া আর কিছু হতে পারে না। $D,O,E$ বিন্দু তিনটি যে রেখায় থাকে, তাকে $P$ বিন্দুর **সিমসন রেখা** বলে।
:::
:::

::: q ২
$\triangle ABC$ এর $\angle C$ সমকোণ। $C$ থেকে অতিভুজের উপর অঙ্কিত লম্ব $CD$ হলে, প্রমাণ করো যে, $CD^2=AD\cdot BD$।
:::
::: sol
::: fig চিত্র: সমকোণী $\triangle ABC$ এ অতিভুজ $AB$ এর উপর লম্ব $CD$
<svg viewBox="0 0 310 173" width="330" class="anim">
<polygon points="25.0,145.0 285.0,145.0 100.1,27.2" class="fillA"/>
<path d="M 95.2 34.8 L 102.8 39.6 L 107.7 32.0" class="thin"/>
<line x1="100.1" y1="27.2" x2="100.1" y2="145.0" pathLength="1" class="draw s1 aux"/>
<path d="M 100.1 136.0 L 109.1 136.0 L 109.1 145.0" class="thin s1"/>
<path d="M 87.2 47.4 A 24 24 0 0 0 100.1 51.2" class="arc s2"/>
<path d="M 256.3 126.7 A 34 34 0 0 0 251.0 145.0" class="arc s2"/>
<circle cx="25.0" cy="145.0" r="2.5" class="dot"/>
<text x="13.0" y="156.0" class="lbl" text-anchor="middle">A</text>
<circle cx="285.0" cy="145.0" r="2.5" class="dot"/>
<text x="297.0" y="156.0" class="lbl" text-anchor="middle">B</text>
<circle cx="100.1" cy="27.2" r="2.5" class="dot"/>
<text x="100.1" y="19.2" class="lbl" text-anchor="middle">C</text>
<circle cx="100.1" cy="145.0" r="2.5" class="dot s1"/>
<text x="100.1" y="165.0" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $\angle ACB=90^\circ$ এবং অতিভুজ $AB$ এর উপর $CD$ লম্ব। প্রমাণ করতে হবে যে, $CD^2=AD\cdot BD$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACD+\angle BCD=90^\circ$ | $\angle ACB=90^\circ$ |
| ২. $\angle CBD+\angle BCD=90^\circ$ | $\triangle BCD$ এ $\angle BDC=90^\circ$ |
| ৩. $\therefore \angle ACD=\angle CBD$ | ধাপ ১ ও ২ থেকে $\angle BCD$ বাদ দিয়ে |
| ৪. $\angle ADC=\angle CDB=90^\circ$ | $CD\perp AB$ |
| ৫. $\therefore \triangle ACD$ ও $\triangle CBD$ সদৃশ | দুই জোড়া কোণ সমান (ধাপ ৩ ও ৪) |
| ৬. $\therefore \dfrac{AD}{CD}=\dfrac{CD}{BD}$ | সদৃশ ত্রিভুজের অনুরূপ বাহুগুলো সমানুপাতিক |
| ৭. $\therefore CD^2=AD\cdot BD$ | আড়গুণন করে **(প্রমাণিত)** |
:::

::: q ৩
$\triangle ABC$ এর শীর্ষত্রয় থেকে বিপরীত বাহুগুলোর উপর লম্ব $AD$, $BE$ ও $CF$ রেখাত্রয় $O$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $AO\cdot OD=BO\cdot OE=CO\cdot OF$।

[সংকেত: $\triangle BOF$ এবং $\triangle COE$ সদৃশ। $\therefore BO:CO=OF:OE$।]
:::
::: sol
::: fig চিত্র: $\triangle ABC$ এর লম্ববিন্দু $O$
<svg viewBox="0 0 310 243" width="330" class="anim">
<polygon points="125.0,25.0 30.0,215.0 280.0,215.0" class="fillA"/>
<line x1="125.0" y1="25.0" x2="125.0" y2="215.0" pathLength="1" class="draw s1 aux"/>
<path d="M 125.0 206.0 L 134.0 206.0 L 134.0 215.0" class="thin s1"/>
<line x1="30.0" y1="215.0" x2="180.1" y2="92.5" pathLength="1" class="draw s2 aux"/>
<path d="M 173.1 98.2 L 178.8 105.2 L 185.8 99.5" class="thin s2"/>
<line x1="280.0" y1="215.0" x2="80.0" y2="115.0" pathLength="1" class="draw s3 aux"/>
<path d="M 88.0 119.0 L 84.0 127.1 L 76.0 123.0" class="thin s3"/>
<path d="M 111.8 148.2 A 17 17 0 0 1 109.8 129.9" class="arc s4"/>
<path d="M 140.2 145.1 A 17 17 0 0 0 138.2 126.8" class="arc s4"/>
<path d="M 125.0 113.5 A 24 24 0 0 0 103.5 126.8" class="thin sC s5"/>
<path d="M 146.5 148.2 A 24 24 0 0 1 125.0 161.5" class="thin sC s5"/>
<circle cx="125.0" cy="25.0" r="2.5" class="dot"/>
<text x="125.0" y="17.0" class="lbl" text-anchor="middle">A</text>
<circle cx="30.0" cy="215.0" r="2.5" class="dot"/>
<text x="18.0" y="226.0" class="lbl" text-anchor="middle">B</text>
<circle cx="280.0" cy="215.0" r="2.5" class="dot"/>
<text x="292.0" y="226.0" class="lbl" text-anchor="middle">C</text>
<circle cx="125.0" cy="215.0" r="2.5" class="dot s1"/>
<text x="125.0" y="235.0" class="lbl s1" text-anchor="middle">D</text>
<circle cx="180.1" cy="92.5" r="2.5" class="dot s2"/>
<text x="193.1" y="92.5" class="lbl s2" text-anchor="middle">E</text>
<circle cx="80.0" cy="115.0" r="2.5" class="dot s3"/>
<text x="67.0" y="115.0" class="lbl s3" text-anchor="middle">F</text>
<circle cx="125.0" cy="137.5" r="2.5" class="dot s3"/>
<text x="98.0" y="144.5" class="lbl s3" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AD\perp BC$, $BE\perp CA$ এবং $CF\perp AB$। লম্ব তিনটি $O$ বিন্দুতে ছেদ করে। প্রমাণ করতে হবে যে, $AO\cdot OD=BO\cdot OE=CO\cdot OF$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BOF$ ও $\triangle COE$ এ $\angle BFO=\angle CEO=90^\circ$ | $CF\perp AB$, $BE\perp CA$ |
| ২. $\angle BOF=\angle COE$ | বিপ্রতীপ কোণ |
| ৩. $\therefore \triangle BOF$ ও $\triangle COE$ সদৃশ | দুই জোড়া কোণ সমান |
| ৪. $\dfrac{BO}{CO}=\dfrac{OF}{OE}$, অর্থাৎ $BO\cdot OE=CO\cdot OF$ $\cdots(1)$ | অনুরূপ বাহুগুলো সমানুপাতিক |
| ৫. $\triangle AOF$ ও $\triangle COD$ এ $\angle AFO=\angle CDO=90^\circ$ | $CF\perp AB$, $AD\perp BC$ |
| ৬. $\angle AOF=\angle COD$ | বিপ্রতীপ কোণ |
| ৭. $\therefore \triangle AOF$ ও $\triangle COD$ সদৃশ | দুই জোড়া কোণ সমান |
| ৮. $\dfrac{AO}{CO}=\dfrac{OF}{OD}$, অর্থাৎ $AO\cdot OD=CO\cdot OF$ $\cdots(2)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

(1) ও (2) থেকে পাই, $AO\cdot OD=BO\cdot OE=CO\cdot OF$। **(প্রমাণিত)**

::: tip স্থূলকোণী ত্রিভুজ হলে
তখন $O$ ত্রিভুজের বাইরে পড়ে, আর ধাপ ২ ও ৬ এর কোণ জোড়া বিপ্রতীপ না হয়ে একই (সাধারণ) কোণ হতে পারে। কোণ দুটি তবু সমান, তাই প্রমাণ একই থাকে। আর ত্রিভুজটি সমকোণী হলে $O$ সমকোণের শীর্ষেই পড়ে; তখন তিনটি গুণফলই $0$, তাই সম্পর্কটি সত্য।
:::
:::

::: q ৪
$AB$ ব্যাসের উপর অঙ্কিত অর্ধবৃত্তের দুটি জ্যা $AC$ ও $BD$ পরস্পর $P$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $AB^2=AC\cdot AP+BD\cdot BP$।
:::
::: sol
::: fig চিত্র: $AB$ ব্যাসের অর্ধবৃত্তে জ্যা $AC$ ও $BD$; $PE\perp AB$
<svg viewBox="0 0 336 193" width="350" class="anim">
<path d="M 28.0 165.0 A 140 140 0 0 1 308.0 165.0 Z" class="fillA"/>
<line x1="28.0" y1="165.0" x2="254.2" y2="54.7" pathLength="1" class="draw s1"/>
<line x1="308.0" y1="165.0" x2="115.6" y2="35.2" pathLength="1" class="draw s1"/>
<line x1="190.5" y1="85.7" x2="190.5" y2="165.0" pathLength="1" class="draw s2 aux"/>
<path d="M 190.5 156.0 L 199.5 156.0 L 199.5 165.0" class="thin s2"/>
<line x1="308.0" y1="165.0" x2="254.2" y2="54.7" class="s3 dash aux"/>
<line x1="28.0" y1="165.0" x2="115.6" y2="35.2" class="s3 dash aux"/>
<path d="M 246.1 58.6 L 250.0 66.7 L 258.1 62.8" class="thin s4"/>
<path d="M 110.5 42.7 L 118.0 47.7 L 123.0 40.2" class="thin s4"/>
<path d="M 58.0 165.0 A 30 30 0 0 0 55.0 151.8" class="arc s5"/>
<path d="M 278.0 165.0 A 30 30 0 0 1 283.1 148.2" class="thin sC s6"/>
<circle cx="28.0" cy="165.0" r="2.5" class="dot"/>
<text x="16.0" y="176.0" class="lbl" text-anchor="middle">A</text>
<circle cx="308.0" cy="165.0" r="2.5" class="dot"/>
<text x="320.0" y="176.0" class="lbl" text-anchor="middle">B</text>
<circle cx="254.2" cy="54.7" r="2.5" class="dot s1"/>
<text x="265.2" y="51.7" class="lbl s1" text-anchor="middle">C</text>
<circle cx="115.6" cy="35.2" r="2.5" class="dot s1"/>
<text x="111.6" y="27.2" class="lbl s1" text-anchor="middle">D</text>
<circle cx="190.5" cy="85.7" r="2.5" class="dot s1"/>
<text x="190.5" y="76.7" class="lbl s1" text-anchor="middle">P</text>
<circle cx="190.5" cy="165.0" r="2.5" class="dot s2"/>
<text x="190.5" y="185.0" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB$ ব্যাসবিশিষ্ট অর্ধবৃত্তে $AC$ ও $BD$ জ্যা দুটি $P$ বিন্দুতে ছেদ করে। প্রমাণ করতে হবে যে, $AB^2=AC\cdot AP+BD\cdot BP$।

**অঙ্কন:** $P$ থেকে $AB$ এর উপর $PE$ লম্ব আঁকি। $B,C$ এবং $A,D$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACB=90^\circ$, $\angle ADB=90^\circ$ | অর্ধবৃত্তস্থ কোণ এক সমকোণ |
| ২. $\triangle APE$ ও $\triangle ABC$ এ $\angle AEP=\angle ACB=90^\circ$ এবং $\angle PAE=\angle BAC$ | $PE\perp AB$; একই কোণ |
| ৩. $\therefore \triangle APE$ ও $\triangle ABC$ সদৃশ | দুই জোড়া কোণ সমান |
| ৪. $\dfrac{AP}{AB}=\dfrac{AE}{AC}$, অর্থাৎ $AC\cdot AP=AB\cdot AE$ $\cdots(1)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

<div style="break-after:avoid">

একইভাবে $B$ বিন্দুর দিকের ত্রিভুজ দুটি নিই।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $\triangle BPE$ ও $\triangle BAD$ এ $\angle BEP=\angle BDA=90^\circ$ এবং $\angle PBE=\angle ABD$ | $PE\perp AB$, ধাপ ১; একই কোণ |
| ৬. $\therefore \triangle BPE$ ও $\triangle BAD$ সদৃশ | দুই জোড়া কোণ সমান |
| ৭. $\dfrac{BP}{BA}=\dfrac{BE}{BD}$, অর্থাৎ $BD\cdot BP=AB\cdot BE$ $\cdots(2)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

এখন (1) ও (2) যোগ করে পাই,
$$\begin{aligned}
AC\cdot AP+BD\cdot BP &= AB\cdot AE+AB\cdot BE \\
&= AB\,(AE+BE) \\
&= AB\cdot AB \qquad [\because AE+BE=AB] \\
&= AB^2
\end{aligned}$$
$\therefore AB^2=AC\cdot AP+BD\cdot BP$ **(প্রমাণিত)**
:::
