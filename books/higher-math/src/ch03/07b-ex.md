::: q ৫
$ABC$ সমদ্বিবাহু ত্রিভুজের শীর্ষবিন্দু $A$ হতে ভূমি $BC$ এর উপর অঙ্কিত লম্ব $AD$ এবং ত্রিভুজের পরিব্যাসার্ধ $R$ হলে প্রমাণ করো যে, $AB^2=2R\cdot AD$।
:::
::: sol
::: fig চিত্র: সমদ্বিবাহু $\triangle ABC$, পরিকেন্দ্র $S$ ও ব্যাস $AE$
<svg viewBox="0 0 290 286" width="300" class="anim">
<polygon points="145.0,28.0 42.5,195.2 247.5,195.2" class="fillA"/>
<line x1="89.5" y1="109.0" x2="98.0" y2="114.2" class="thin"/>
<line x1="192.0" y1="114.2" x2="200.5" y2="109.0" class="thin"/>
<line x1="145.0" y1="28.0" x2="145.0" y2="195.2" pathLength="1" class="draw s1 aux"/>
<path d="M 145.0 186.2 L 154.0 186.2 L 154.0 195.2" class="thin s1"/>
<circle cx="145.0" cy="143.0" r="115.0" class="thin s2"/>
<line x1="145.0" y1="195.2" x2="145.0" y2="258.0" pathLength="1" class="draw s3 aux"/>
<line x1="42.5" y1="195.2" x2="145.0" y2="258.0" pathLength="1" class="draw s4 hl"/>
<path d="M 47.2 187.5 L 54.9 192.2 L 50.2 199.9" class="thin s5"/>
<path d="M 131.4 50.2 A 26 26 0 0 0 145.0 54.0" class="arc s6"/>
<circle cx="145.0" cy="28.0" r="2.5" class="dot"/>
<text x="145.0" y="20.0" class="lbl" text-anchor="middle">A</text>
<circle cx="42.5" cy="195.2" r="2.5" class="dot"/>
<text x="29.5" y="203.2" class="lbl" text-anchor="middle">B</text>
<circle cx="247.5" cy="195.2" r="2.5" class="dot"/>
<text x="260.5" y="203.2" class="lbl" text-anchor="middle">C</text>
<circle cx="145.0" cy="195.2" r="2.5" class="dot s1"/>
<text x="134.0" y="213.2" class="lbl s1" text-anchor="middle">D</text>
<circle cx="145.0" cy="143.0" r="2.5" class="dot s2"/>
<text x="157.0" y="148.0" class="lbl s2" text-anchor="middle">S</text>
<circle cx="145.0" cy="258.0" r="2.5" class="dot s3"/>
<text x="145.0" y="279.0" class="lbl s3" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AB=AC$, $AD\perp BC$ এবং পরিব্যাসার্ধ $R$। প্রমাণ করতে হবে যে, $AB^2=2R\cdot AD$।

**অঙ্কন:** $\triangle ABC$ এর পরিবৃত্ত আঁকি, যার কেন্দ্র $S$। $AD$ কে বর্ধিত করি; তা পরিবৃত্তকে $E$ বিন্দুতে ছেদ করে। $B,E$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BD=CD$, তাই $AD$ রেখা $BC$ এর লম্বদ্বিখণ্ডক | সমদ্বিবাহু ত্রিভুজের শীর্ষ থেকে ভূমির উপর লম্ব ভূমিকে সমদ্বিখণ্ডিত করে |
| ২. পরিকেন্দ্র $S$ আছে $AD$ রেখার উপর | পরিকেন্দ্র প্রত্যেক বাহুর লম্বদ্বিখণ্ডকের উপর থাকে |
| ৩. $\therefore AE$ পরিবৃত্তের ব্যাস, $AE=2R$ | $AE$ জ্যা কেন্দ্র $S$ দিয়ে যায় |
| ৪. $\angle ABE=90^\circ$ | অর্ধবৃত্তস্থ কোণ |

<div style="break-after:avoid">

এবার দুটি সদৃশ ত্রিভুজ নিই।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $\triangle ABD$ ও $\triangle AEB$ এ $\angle ADB=\angle ABE=90^\circ$ | $AD\perp BC$ এবং ধাপ ৪ |
| ৬. $\angle BAD=\angle EAB$ | একই কোণ |
| ৭. $\therefore \triangle ABD$ ও $\triangle AEB$ সদৃশ | দুই জোড়া কোণ সমান |
| ৮. $\dfrac{AB}{AE}=\dfrac{AD}{AB}$ | অনুরূপ বাহুগুলো সমানুপাতিক |
| ৯. $AB^2=AE\cdot AD=2R\cdot AD$ | আড়গুণন করে ও $AE=2R$ বসিয়ে **(প্রমাণিত)** |
:::

::: q ৬
$ABC$ ত্রিভুজের $\angle A$ এর সমদ্বিখণ্ডক $BC$ কে $D$ বিন্দুতে এবং $ABC$ পরিবৃত্তকে $E$ বিন্দুতে ছেদ করেছে। দেখাও যে, $AD^2=AB\cdot AC-BD\cdot DC$।
:::
::: sol
::: fig চিত্র: $\angle A$ এর সমদ্বিখণ্ডক $BC$ কে $D$ ও পরিবৃত্তকে $E$ বিন্দুতে ছেদ করেছে
<svg viewBox="0 0 290 286" width="300" class="anim">
<circle cx="145.0" cy="143.0" r="115.0" class="thin"/>
<polygon points="101.9,36.4 40.8,191.6 249.2,191.6" class="fillA"/>
<line x1="101.9" y1="36.4" x2="145.0" y2="258.0" pathLength="1" class="draw s1 aux"/>
<path d="M 93.1 58.7 A 24 24 0 0 0 106.5 59.9" class="arc s2"/>
<path d="M 107.5 64.8 A 29 29 0 0 0 121.9 57.4" class="arc s2"/>
<line x1="249.2" y1="191.6" x2="145.0" y2="258.0" pathLength="1" class="draw s3 hl"/>
<path d="M 49.6 169.3 A 24 24 0 0 1 64.8 191.6" class="thin sC s4"/>
<path d="M 140.4 234.4 A 24 24 0 0 1 165.2 245.1" class="thin sC s4"/>
<circle cx="101.9" cy="36.4" r="2.5" class="dot"/>
<text x="97.9" y="28.4" class="lbl" text-anchor="middle">A</text>
<circle cx="40.8" cy="191.6" r="2.5" class="dot"/>
<text x="27.8" y="199.6" class="lbl" text-anchor="middle">B</text>
<circle cx="249.2" cy="191.6" r="2.5" class="dot"/>
<text x="262.2" y="199.6" class="lbl" text-anchor="middle">C</text>
<circle cx="132.1" cy="191.6" r="2.5" class="dot s1"/>
<text x="120.1" y="209.6" class="lbl s1" text-anchor="middle">D</text>
<circle cx="145.0" cy="258.0" r="2.5" class="dot s1"/>
<text x="145.0" y="279.0" class="lbl s1" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $\angle BAE=\angle CAE$। $AE$ রেখা $BC$ কে $D$ বিন্দুতে এবং পরিবৃত্তকে $E$ বিন্দুতে ছেদ করে। দেখাতে হবে যে, $AD^2=AB\cdot AC-BD\cdot DC$।

**অঙ্কন:** $C,E$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle AEC$ এ $\angle BAD=\angle EAC$ | $AE$, $\angle A$ এর সমদ্বিখণ্ডক |
| ২. $\angle ABD=\angle AEC$ | একই চাপ $AC$ এর উপর বৃত্তস্থ কোণ |
| ৩. $\therefore \triangle ABD$ ও $\triangle AEC$ সদৃশ | দুই জোড়া কোণ সমান |
| ৪. $\dfrac{AB}{AE}=\dfrac{AD}{AC}$, অর্থাৎ $AB\cdot AC=AD\cdot AE$ $\cdots(1)$ | অনুরূপ বাহুগুলো সমানুপাতিক |
| ৫. $\triangle ABD$ ও $\triangle CED$ এ $\angle ABD=\angle CED$ | ধাপ ২ ($D$ আছে $AE$ এর উপর) |
| ৬. $\angle ADB=\angle CDE$ | বিপ্রতীপ কোণ |
| ৭. $\therefore \triangle ABD$ ও $\triangle CED$ সদৃশ | দুই জোড়া কোণ সমান |
| ৮. $\dfrac{AD}{DC}=\dfrac{BD}{DE}$, অর্থাৎ $AD\cdot DE=BD\cdot DC$ $\cdots(2)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

এখন (1) থেকে পাই,
$$\begin{aligned}
AB\cdot AC &= AD\cdot AE \\
&= AD\,(AD+DE) \qquad [\because AE=AD+DE] \\
&= AD^2+AD\cdot DE \\
&= AD^2+BD\cdot DC \qquad [(2)\text{ থেকে}]
\end{aligned}$$
$\therefore AD^2=AB\cdot AC-BD\cdot DC$ **(দেখানো হলো)**
:::

::: q ৭
$ABC$ ত্রিভুজের $AC$ ও $AB$ বাহুর উপর যথাক্রমে $BE$ ও $CF$ লম্ব। দেখাও যে, $\triangle ABC:\triangle AEF=AB^2:AE^2$।
:::
::: sol
::: fig চিত্র: $BE\perp AC$, $CF\perp AB$ এবং $\triangle AEF$
<svg viewBox="0 0 310 243" width="330" class="anim">
<polygon points="135.0,25.0 30.0,215.0 280.0,215.0" class="fillA"/>
<line x1="30.0" y1="215.0" x2="188.0" y2="94.4" pathLength="1" class="draw s1 aux"/>
<path d="M 180.8 99.9 L 186.3 107.0 L 193.4 101.6" class="thin s1"/>
<line x1="280.0" y1="215.0" x2="88.5" y2="109.2" pathLength="1" class="draw s2 aux"/>
<path d="M 96.4 113.5 L 92.0 121.4 L 84.1 117.0" class="thin s2"/>
<polygon points="135.0,25.0 188.0,94.4 88.5,109.2" class="fillB s3"/>
<line x1="188.0" y1="94.4" x2="88.5" y2="109.2" pathLength="1" class="draw s3 hl"/>
<path d="M 125.3 42.5 A 20 20 0 0 0 147.1 40.9" class="arc s4"/>
<circle cx="135.0" cy="25.0" r="2.5" class="dot"/>
<text x="135.0" y="17.0" class="lbl" text-anchor="middle">A</text>
<circle cx="30.0" cy="215.0" r="2.5" class="dot"/>
<text x="18.0" y="226.0" class="lbl" text-anchor="middle">B</text>
<circle cx="280.0" cy="215.0" r="2.5" class="dot"/>
<text x="292.0" y="226.0" class="lbl" text-anchor="middle">C</text>
<circle cx="188.0" cy="94.4" r="2.5" class="dot s1"/>
<text x="201.0" y="94.4" class="lbl s1" text-anchor="middle">E</text>
<circle cx="88.5" cy="109.2" r="2.5" class="dot s2"/>
<text x="75.5" y="109.2" class="lbl s2" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $BE\perp AC$ এবং $CF\perp AB$। $E,F$ যোগ করায় $\triangle AEF$ উৎপন্ন হয়েছে। দেখাতে হবে যে, $\triangle ABC:\triangle AEF=AB^2:AE^2$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABE$ ও $\triangle ACF$ এ $\angle AEB=\angle AFC=90^\circ$ | $BE\perp AC$, $CF\perp AB$ |
| ২. $\angle BAE=\angle CAF$ | একই কোণ $\angle A$ |
| ৩. $\therefore \triangle ABE$ ও $\triangle ACF$ সদৃশ | দুই জোড়া কোণ সমান |
| ৪. $\dfrac{AB}{AC}=\dfrac{AE}{AF}$ | অনুরূপ বাহুগুলো সমানুপাতিক |
| ৫. $\therefore \dfrac{AB}{AE}=\dfrac{AC}{AF}$ | একান্তরকরণ করে |
| ৬. $\triangle ABC$ ও $\triangle AEF$ এ $\angle BAC=\angle EAF$ | একই কোণ $\angle A$ |
| ৭. $\therefore \triangle ABC$ ও $\triangle AEF$ সদৃশ | উপপাদ্য ৮: ধাপ ৫ ও ৬ (কোণ সমান, সংলগ্ন বাহু সমানুপাতিক) |
| ৮. $\therefore \dfrac{\triangle ABC}{\triangle AEF}=\dfrac{AB^2}{AE^2}$ | উপপাদ্য ৯; $AB$ ও $AE$ অনুরূপ বাহু |

অর্থাৎ $\triangle ABC:\triangle AEF=AB^2:AE^2$। **(দেখানো হলো)**

::: warn অনুরূপ বাহু মেলাও সাবধানে
$\triangle ABC$ এর $B$ এর অনুরূপ শীর্ষ $E$, আর $C$ এর অনুরূপ শীর্ষ $F$। তাই $AB$ এর অনুরূপ বাহু $AE$, $AF$ নয় — যদিও ছবিতে $AF$ আছে $AB$ এর উপরেই।
:::

::: tip $\angle A$ স্থূলকোণ হলে
তখন $E$ ও $F$ পড়ে $CA$ ও $BA$ এর বর্ধিতাংশের উপর। ধাপ ২ ও ৬ এর কোণ জোড়া তখন একই কোণ নয়, বিপ্রতীপ কোণ; তাই তারা সমান, আর বাকি প্রমাণ একই থাকে। ($\angle A$ সমকোণ হলে $E$ ও $F$ দুটিই $A$ বিন্দুতে মিশে যায়, $\triangle AEF$ গঠিতই হয় না।)
:::
:::

::: q ৮
$\triangle PQR$ এ $PM$, $QN$ ও $RS$ মধ্যমাত্রয় $O$ বিন্দুতে ছেদ করেছে।

(ক) $O$ বিন্দুটির নাম কী? $O$ বিন্দু $PM$ কে কী অনুপাতে বিভক্ত করে?

(খ) $\triangle PQR$ হতে $PQ^2+PR^2=2(PM^2+QM^2)$ সম্পর্কটি প্রতিষ্ঠিত করো।

(গ) দেখাও যে, $\triangle PQR$ এর বাহু তিনটির বর্গের সমষ্টি $O$ বিন্দু হতে শীর্ষবিন্দু তিনটির দূরত্বের বর্গের সমষ্টির তিনগুণ।
:::
::: sol
<div style="break-after:avoid">

**(ক)**

</div>

::: fig চিত্র: $\triangle PQR$ এর তিন মধ্যমা ও তাদের ছেদবিন্দু $O$
<svg viewBox="0 0 316 238" width="330" class="anim">
<polygon points="208.0,25.0 28.0,210.0 288.0,210.0" class="fillA"/>
<line x1="93.0" y1="215.0" x2="93.0" y2="205.0" class="s1 thin"/>
<line x1="223.0" y1="215.0" x2="223.0" y2="205.0" class="s1 thin"/>
<line x1="208.0" y1="25.0" x2="158.0" y2="210.0" pathLength="1" class="draw s1 aux"/>
<line x1="222.6" y1="71.4" x2="231.8" y2="67.4" class="s2 thin"/>
<line x1="224.2" y1="75.1" x2="233.4" y2="71.1" class="s2 thin"/>
<line x1="262.6" y1="163.9" x2="271.8" y2="159.9" class="s2 thin"/>
<line x1="264.2" y1="167.6" x2="273.4" y2="163.6" class="s2 thin"/>
<line x1="28.0" y1="210.0" x2="248.0" y2="117.5" pathLength="1" class="draw s2 aux"/>
<line x1="162.2" y1="64.9" x2="169.4" y2="71.9" class="s3 thin"/>
<line x1="159.4" y1="67.8" x2="166.6" y2="74.7" class="s3 thin"/>
<line x1="156.6" y1="70.6" x2="163.8" y2="77.6" class="s3 thin"/>
<line x1="72.2" y1="157.4" x2="79.4" y2="164.4" class="s3 thin"/>
<line x1="69.4" y1="160.3" x2="76.6" y2="167.2" class="s3 thin"/>
<line x1="66.6" y1="163.1" x2="73.8" y2="170.1" class="s3 thin"/>
<line x1="288.0" y1="210.0" x2="118.0" y2="117.5" pathLength="1" class="draw s3 aux"/>
<circle cx="208.0" cy="25.0" r="2.5" class="dot"/>
<text x="208.0" y="17.0" class="lbl" text-anchor="middle">P</text>
<circle cx="28.0" cy="210.0" r="2.5" class="dot"/>
<text x="16.0" y="221.0" class="lbl" text-anchor="middle">Q</text>
<circle cx="288.0" cy="210.0" r="2.5" class="dot"/>
<text x="300.0" y="221.0" class="lbl" text-anchor="middle">R</text>
<circle cx="158.0" cy="210.0" r="2.5" class="dot s1"/>
<text x="158.0" y="230.0" class="lbl s1" text-anchor="middle">M</text>
<circle cx="248.0" cy="117.5" r="2.5" class="dot s2"/>
<text x="261.0" y="118.5" class="lbl s2" text-anchor="middle">N</text>
<circle cx="118.0" cy="117.5" r="2.5" class="dot s3"/>
<text x="105.0" y="115.5" class="lbl s3" text-anchor="middle">S</text>
<circle cx="174.7" cy="148.3" r="2.5" class="dot s4"/>
<text x="165.7" y="139.3" class="lbl s4" text-anchor="middle">O</text>
</svg>
:::

ত্রিভুজের মধ্যমা তিনটি যে বিন্দুতে ছেদ করে, তা ত্রিভুজটির ভরকেন্দ্র। তাই $O$ হলো $\triangle PQR$ এর **ভরকেন্দ্র**।

ভরকেন্দ্র প্রতিটি মধ্যমাকে শীর্ষের দিক থেকে $2:1$ অনুপাতে ভাগ করে। তাই $PO:OM=2:1$।

**উত্তর:** ভরকেন্দ্র; $2:1$ অনুপাতে।

<div style="break-after:avoid">

**(খ)**

</div>

::: fig চিত্র: মধ্যমা $PM$ এবং $QR$ এর উপর লম্ব $PD$
<svg viewBox="0 0 316 238" width="330" class="anim">
<polygon points="208.0,25.0 28.0,210.0 288.0,210.0" class="fillA"/>
<line x1="93.0" y1="215.0" x2="93.0" y2="205.0" class="s1 thin"/>
<line x1="223.0" y1="215.0" x2="223.0" y2="205.0" class="s1 thin"/>
<line x1="208.0" y1="25.0" x2="158.0" y2="210.0" pathLength="1" class="draw s1 aux"/>
<line x1="208.0" y1="25.0" x2="208.0" y2="210.0" class="s2 dash hl"/>
<path d="M 208.0 201.0 L 217.0 201.0 L 217.0 210.0" class="thin s2"/>
<path d="M 140.0 210.0 A 18 18 0 0 1 162.7 192.6" class="arc s3"/>
<path d="M 164.5 185.9 A 25 25 0 0 1 183.0 210.0" class="thin sC s4"/>
<circle cx="208.0" cy="25.0" r="2.5" class="dot"/>
<text x="208.0" y="17.0" class="lbl" text-anchor="middle">P</text>
<circle cx="28.0" cy="210.0" r="2.5" class="dot"/>
<text x="16.0" y="221.0" class="lbl" text-anchor="middle">Q</text>
<circle cx="288.0" cy="210.0" r="2.5" class="dot"/>
<text x="300.0" y="221.0" class="lbl" text-anchor="middle">R</text>
<circle cx="158.0" cy="210.0" r="2.5" class="dot s1"/>
<text x="158.0" y="230.0" class="lbl s1" text-anchor="middle">M</text>
<circle cx="208.0" cy="210.0" r="2.5" class="dot s2"/>
<text x="208.0" y="230.0" class="lbl s2" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle PQR$ এর মধ্যমা $PM$, অর্থাৎ $QM=RM$। প্রমাণ করতে হবে যে, $PQ^2+PR^2=2(PM^2+QM^2)$।

**অঙ্কন:** $P$ থেকে $QR$ এর উপর $PD$ লম্ব আঁকি। ধরি, $\angle PMQ$ স্থূলকোণ এবং $\angle PMR$ সূক্ষ্মকোণ।

**প্রমাণ:** $\triangle PQM$ এ $\angle PMQ$ স্থূলকোণ এবং $QM$ এর বর্ধিতাংশের উপর $PM$ এর লম্ব অভিক্ষেপ $MD$। স্থূলকোণের ক্ষেত্রে পিথাগোরাসের উপপাদ্যের বিস্তৃতি (উপপাদ্য ৩) থেকে,
$$PQ^2=PM^2+QM^2+2\cdot QM\cdot MD \qquad\cdots(1)$$
$\triangle PRM$ এ $\angle PMR$ সূক্ষ্মকোণ এবং $RM$ রেখার উপর $PM$ এর লম্ব অভিক্ষেপ $MD$। সূক্ষ্মকোণের ক্ষেত্রে বিস্তৃতি (উপপাদ্য ৪) থেকে,
$$PR^2=PM^2+RM^2-2\cdot RM\cdot MD$$
$RM=QM$ বসিয়ে পাই,
$$PR^2=PM^2+QM^2-2\cdot QM\cdot MD \qquad\cdots(2)$$
(1) ও (2) যোগ করলে $2\cdot QM\cdot MD$ পদ দুটি কাটাকাটি যায়:
$$\begin{aligned}
PQ^2+PR^2 &= 2PM^2+2QM^2 \\
&= 2(PM^2+QM^2)
\end{aligned}$$
$\angle PMQ$ সূক্ষ্মকোণ ও $\angle PMR$ স্থূলকোণ হলে $Q$ ও $R$ এর ভূমিকা অদলবদল করে একই ফল পাওয়া যায়। আর $PM\perp QR$ হলে পিথাগোরাসের উপপাদ্য থেকেই $PQ^2=PM^2+QM^2$ এবং $PR^2=PM^2+RM^2=PM^2+QM^2$; যোগ করলে একই সম্পর্ক।

$\therefore PQ^2+PR^2=2(PM^2+QM^2)$ **(প্রমাণিত)**

**(গ)** দেখাতে হবে যে, $PQ^2+QR^2+RP^2=3(PO^2+QO^2+RO^2)$।

**ধাপ ১ — মধ্যমাকে বাহু দিয়ে প্রকাশ:** (খ) এর সম্পর্কে $QM=\dfrac{1}{2}QR$ বসাই।
$$\begin{aligned}
PQ^2+PR^2 &= 2PM^2+2\cdot\frac{QR^2}{4} \\
&= 2PM^2+\frac{QR^2}{2} \\
\text{বা, } 2PQ^2+2PR^2 &= 4PM^2+QR^2 \\
\therefore 4PM^2 &= 2PQ^2+2PR^2-QR^2 \qquad\cdots(3)
\end{aligned}$$
একইভাবে $QN$ ও $RS$ মধ্যমার জন্য,
$$\begin{aligned}
4QN^2 &= 2PQ^2+2QR^2-PR^2 \qquad\cdots(4) \\
4RS^2 &= 2PR^2+2QR^2-PQ^2 \qquad\cdots(5)
\end{aligned}$$

**ধাপ ২ — যোগ:** (3), (4) ও (5) যোগ করি। ডানপক্ষে প্রতিটি বাহুর বর্গ $2+2-1=3$ বার আসে।
$$4(PM^2+QN^2+RS^2)=3(PQ^2+QR^2+RP^2) \qquad\cdots(6)$$

**ধাপ ৩ — ভরকেন্দ্রের ধর্ম:** $PO:OM=2:1$ বলে $PO=\dfrac{2}{3}PM$, অর্থাৎ $3PO=2PM$। বর্গ করে $9PO^2=4PM^2$। একইভাবে $9QO^2=4QN^2$ এবং $9RO^2=4RS^2$। এগুলো (6) এর বামপক্ষে বসিয়ে পাই,
$$\begin{aligned}
9(PO^2+QO^2+RO^2) &= 3(PQ^2+QR^2+RP^2) \\
\therefore PQ^2+QR^2+RP^2 &= 3(PO^2+QO^2+RO^2) \qquad [\,3\text{ দ্বারা ভাগ করে}]
\end{aligned}$$
অর্থাৎ বাহু তিনটির বর্গের সমষ্টি, $O$ থেকে শীর্ষবিন্দু তিনটির দূরত্বের বর্গের সমষ্টির তিনগুণ। **(দেখানো হলো)**
:::
