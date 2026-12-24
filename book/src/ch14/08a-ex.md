::: q ৭
$ABCD$ সামান্তরিকের $A$ শীর্ষ দিয়ে অঙ্কিত একটি রেখাংশ $BC$ বাহুকে $M$ বিন্দুতে এবং $DC$ বাহুর বর্ধিতাংশকে $N$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $BM\times DN$ একটি ধ্রুবক।
:::
::: sol
::: fig চিত্র: $\triangle ABM$ ও $\triangle NDA$ সদৃশকোণী
<svg viewBox="0 0 410 225" width="390" class="anim">
<polygon points="50,190 190,190 210,130" class="fillA s4" style="stroke:none"/>
<polygon points="50,190 90,70 370,70" class="fillB s4" style="stroke:none"/>
<polygon points="50,190 190,190 230,70 90,70" pathLength="1" class="draw s1"/>
<line x1="50" y1="190" x2="370" y2="70" pathLength="1" class="draw hl s2"/>
<line x1="230" y1="70" x2="370" y2="70" class="aux dash s3"/>
<path d="M 84 190 A 34 34 0 0 0 81.8 178.1" class="arc s5"/>
<path d="M 338.2 81.9 A 34 34 0 0 1 336 70" class="arc s5"/>
<path d="M 176 190 A 14 14 0 0 1 194.4 176.7" class="arc s6"/>
<path d="M 172 190 A 18 18 0 0 1 195.7 172.9" class="arc s6"/>
<path d="M 85.6 83.3 A 14 14 0 0 0 104 70" class="arc s6"/>
<path d="M 84.3 87.1 A 18 18 0 0 0 108 70" class="arc s6"/>
<text x="38" y="203" class="lbl s1" text-anchor="middle">A</text>
<text x="198" y="209" class="lbl s1" text-anchor="middle">B</text>
<text x="232" y="61" class="lbl s1" text-anchor="middle">C</text>
<text x="86" y="61" class="lbl s1" text-anchor="middle">D</text>
<text x="226" y="143" class="lbl s2" text-anchor="middle">M</text>
<text x="382" y="69" class="lbl s3" text-anchor="middle">N</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ সামান্তরিকের $A$ শীর্ষ দিয়ে আঁকা রেখাংশ $BC$ বাহুকে $M$ বিন্দুতে এবং বর্ধিত $DC$ কে $N$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে যে, $BM\times DN$ একটি ধ্রুবক।

**ভাবনা:** $BM$ ও $DN$ যে দুই ত্রিভুজের বাহু, সেই $\triangle ABM$ ও $\triangle NDA$ সদৃশকোণী দেখালেই অনুপাত থেকে গুণফলটি পাওয়া যাবে।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABM$ ও $\triangle NDA$-এ<br>$\angle ABM=\angle NDA$ | সামান্তরিকের বিপরীত কোণ $\angle ABC=\angle ADC$;<br>$M$ আছে $BC$-তে, $N$ আছে বর্ধিত $DC$-তে |
| ২. $\angle BAM=\angle DNA$ | $AB\parallel DN$ এবং $AN$ ছেদক; একান্তর কোণ |
| ৩. $\angle AMB=\angle NAD$ | তিন কোণের সমষ্টি দুই সমকোণ, তাই অবশিষ্ট কোণও সমান |
| ৪. $\therefore \triangle ABM$ ও $\triangle NDA$ সদৃশকোণী | ধাপ ১, ২, ৩ |
| ৫. $\dfrac{BM}{DA}=\dfrac{AB}{ND}$ | উপপাদ্য ৩২: সদৃশকোণী ত্রিভুজের অনুরূপ বাহু সমানুপাতিক |
| ৬. $BM\times DN=AB\times AD$ | আড়গুণন |

$AB$ ও $AD$ প্রদত্ত সামান্তরিকের দুইটি সন্নিহিত বাহু, তাই এদের দৈর্ঘ্য নির্দিষ্ট। $A$ দিয়ে রেখাংশটি যেভাবেই আঁকা হোক, $M$ ও $N$ বদলাবে, কিন্তু $AB\times AD$ বদলাবে না।

$\therefore BM\times DN=AB\times AD$ একটি ধ্রুবক। **(প্রমাণিত)**
:::

::: q ৮
$ABC$ ও $DEF$ সদৃশকোণী ত্রিভুজদ্বয়ের উচ্চতা $AM$ ও $DN$। প্রমাণ করো যে, $AM:DN=AB:DE$।
:::
::: sol
::: fig চিত্র: $AM\perp BC$, $DN\perp EF$
<svg viewBox="0 0 410 185" width="390" class="anim">
<polygon points="100,35 30,150 100,150" class="fillA s4"/>
<polygon points="302.5,63.8 250,150 302.5,150" class="fillA s4"/>
<polygon points="100,35 30,150 200,150" pathLength="1" class="draw s1"/>
<polygon points="302.5,63.8 250,150 377.5,150" pathLength="1" class="draw s1"/>
<line x1="100" y1="35" x2="100" y2="150" pathLength="1" class="draw aux s2"/>
<line x1="302.5" y1="63.8" x2="302.5" y2="150" pathLength="1" class="draw aux s2"/>
<path d="M 100 140 L 110 140 L 110 150" class="thin s2"/>
<path d="M 302.5 140 L 312.5 140 L 312.5 150" class="thin s2"/>
<path d="M 40.4 132.9 A 20 20 0 0 1 50 150" class="arc s3"/>
<path d="M 260.4 132.9 A 20 20 0 0 1 270 150" class="arc s3"/>
<text x="100" y="28" class="lbl s1" text-anchor="middle">A</text>
<text x="24" y="169" class="lbl s1" text-anchor="middle">B</text>
<text x="206" y="169" class="lbl s1" text-anchor="middle">C</text>
<text x="302.5" y="56.8" class="lbl s1" text-anchor="middle">D</text>
<text x="244" y="169" class="lbl s1" text-anchor="middle">E</text>
<text x="383.5" y="169" class="lbl s1" text-anchor="middle">F</text>
<text x="100" y="171" class="lbl s2" text-anchor="middle">M</text>
<text x="302.5" y="171" class="lbl s2" text-anchor="middle">N</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$ সদৃশকোণী; $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$। $AM\perp BC$ এবং $DN\perp EF$। প্রমাণ করতে হবে যে, $AM:DN=AB:DE$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABM$ ও $\triangle DEN$-এ $\angle ABM=\angle DEN$ | দেওয়া আছে, $\angle B=\angle E$ |
| ২. $\angle AMB=\angle DNE$ | প্রত্যেকে এক সমকোণ, কারণ $AM\perp BC$, $DN\perp EF$ |
| ৩. $\angle BAM=\angle EDN$ | ত্রিভুজের অবশিষ্ট কোণ |
| ৪. $\therefore \triangle ABM$ ও $\triangle DEN$ সদৃশকোণী | ধাপ ১, ২, ৩ |
| ৫. $\dfrac{AM}{DN}=\dfrac{AB}{DE}$ | উপপাদ্য ৩২: অনুরূপ বাহু সমানুপাতিক |

$\therefore AM:DN=AB:DE$ **(প্রমাণিত)**

::: tip কোণ $B$ সূক্ষ্মকোণ না হলে?
$\angle B$ ও $\angle E$ স্থূলকোণ হলে $M$ ও $N$ পড়বে $CB$ ও $FE$ এর বর্ধিতাংশে। তখন $\angle ABM=180^\circ-\angle B=180^\circ-\angle E=\angle DEN$, তাই বাকি প্রমাণ একই থাকে। আর $\angle B=\angle E=90^\circ$ হলে $AM=AB$, $DN=DE$; ফলে সম্পর্কটি সরাসরি সত্য।
:::
:::

::: q ৯
পাশের চিত্রে $BC\parallel DE$।

(ক) প্রমাণ করো, $\triangle BOC$ ও $\triangle DOE$ সদৃশ।

(খ) প্রমাণ করো, $AD:BD=AE:CE$।

(গ) প্রমাণ করো, $BO:OE=CO:OD$।

::: fig চিত্র: $BC\parallel DE$
<svg viewBox="0 0 300 235" width="270">
<polygon points="150,30 40,210 260,210" class=""/>
<line x1="95" y1="120" x2="205" y2="120" class=""/>
<line x1="40" y1="210" x2="205" y2="120" class=""/>
<line x1="260" y1="210" x2="95" y2="120" class=""/>
<text x="150" y="23" class="lbl" text-anchor="middle">A</text>
<text x="28" y="223" class="lbl" text-anchor="middle">B</text>
<text x="272" y="223" class="lbl" text-anchor="middle">C</text>
<text x="81" y="123" class="lbl" text-anchor="middle">D</text>
<text x="219" y="123" class="lbl" text-anchor="middle">E</text>
<text x="150" y="175" class="lbl" text-anchor="middle">O</text>
</svg>
:::
:::
::: sol
**বিশেষ নির্বচন:** $\triangle ABC$ এর $AB$ ও $AC$ বাহুতে যথাক্রমে $D$ ও $E$ বিন্দু এবং $DE\parallel BC$। $BE$ ও $CD$ পরস্পরকে $O$ বিন্দুতে ছেদ করেছে।

::: fig চিত্র: একই চিহ্নের কোণগুলো পরস্পর সমান
<svg viewBox="0 0 300 235" width="300" class="anim">
<polygon points="150,150 40,210 260,210" class="fillA s2"/>
<polygon points="150,150 95,120 205,120" class="fillB s2"/>
<polygon points="150,30 40,210 260,210" class=""/>
<line x1="95" y1="120" x2="205" y2="120" class=""/>
<line x1="40" y1="210" x2="205" y2="120" class=""/>
<line x1="260" y1="210" x2="95" y2="120" class=""/>
<path d="M 74 210 A 34 34 0 0 0 69.8 193.7" class="arc s3"/>
<path d="M 179 120 A 26 26 0 0 0 182.2 132.5" class="arc s3"/>
<path d="M 226 210 A 34 34 0 0 1 230.2 193.7" class="arc s4"/>
<path d="M 222 210 A 38 38 0 0 1 226.6 191.8" class="arc s4"/>
<path d="M 121 120 A 26 26 0 0 1 117.8 132.5" class="arc s4"/>
<path d="M 125 120 A 30 30 0 0 1 121.3 134.4" class="arc s4"/>
<text x="150" y="23" class="lbl" text-anchor="middle">A</text>
<text x="28" y="223" class="lbl" text-anchor="middle">B</text>
<text x="272" y="223" class="lbl" text-anchor="middle">C</text>
<text x="81" y="123" class="lbl" text-anchor="middle">D</text>
<text x="219" y="123" class="lbl" text-anchor="middle">E</text>
<text x="150" y="175" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**(ক)** প্রমাণ করতে হবে, $\triangle BOC$ ও $\triangle DOE$ সদৃশ।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OBC=\angle OED$ | $BC\parallel DE$ এবং $BE$ ছেদক; একান্তর কোণ |
| ২. $\angle OCB=\angle ODE$ | $BC\parallel DE$ এবং $CD$ ছেদক; একান্তর কোণ |
| ৩. $\angle BOC=\angle EOD$ | বিপ্রতীপ কোণ |
| ৪. $\therefore \triangle BOC$ ও $\triangle DOE$ সদৃশকোণী, তাই সদৃশ | দুইটি ত্রিভুজ সদৃশকোণী হলে তারা সদৃশ |

**(প্রমাণিত)**

**(খ)** প্রমাণ করতে হবে, $AD:BD=AE:CE$। চিত্রে $B,E$ এবং $C,D$ যোগ করাই আছে, তাই উপপাদ্য ২৮ এর মতো ক্ষেত্রফলের অনুপাত ব্যবহার করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{\triangle ADE}{\triangle BDE}=\dfrac{AD}{BD}$ | $E$ থেকে $AB$ এর উপর লম্ব দুই ত্রিভুজেরই উচ্চতা;<br>একই উচ্চতায় ক্ষেত্রফল ভূমির সমানুপাতিক |
| ২. $\dfrac{\triangle ADE}{\triangle CDE}=\dfrac{AE}{CE}$ | $D$ থেকে $AC$ এর উপর লম্ব দুই ত্রিভুজেরই উচ্চতা |
| ৩. $\triangle BDE=\triangle CDE$ | একই ভূমি $DE$ এবং একই সমান্তরাল যুগল $DE$ ও $BC$ এর মধ্যে অবস্থিত |
| ৪. ধাপ ১ ও ২ এর<br>বামপক্ষ দুইটি সমান | লব একই ($\triangle ADE$) এবং হর দুইটি সমান (ধাপ ৩) |
| ৫. $\dfrac{AD}{BD}=\dfrac{AE}{CE}$ | ধাপ ১, ২ ও ৪ থেকে |

$\therefore AD:BD=AE:CE$ **(প্রমাণিত)**

**(গ)** প্রমাণ করতে হবে, $BO:OE=CO:OD$।

(ক) থেকে, $\triangle BOC$ ও $\triangle DOE$ সদৃশ। সমান কোণগুলো মিলিয়ে দেখো: $B$ এর অনুরূপ $E$, $C$ এর অনুরূপ $D$, আর $O$ দুই ত্রিভুজেই আছে। তাই $BO$ এর অনুরূপ বাহু $EO$ এবং $CO$ এর অনুরূপ বাহু $DO$।

সদৃশ ত্রিভুজের অনুরূপ বাহুগুলো সমানুপাতিক (উপপাদ্য ৩২) বলে

$$\frac{BO}{OE}=\frac{CO}{OD}$$

$\therefore BO:OE=CO:OD$ **(প্রমাণিত)**

::: warn অনুরূপ বাহু মেলাতে সাবধান
নামের ক্রম দেখে $BO$ এর সঙ্গে $DO$ মিলিয়ে ফেলো না। **সমান কোণের** বিপরীত বাহুই অনুরূপ বাহু: $\angle OCB=\angle ODE$, তাই এদের বিপরীত বাহু $BO$ ও $OE$ অনুরূপ।
:::
:::

::: q ১০
পাশের চিত্রে $BD\perp AC$ এবং $DQ=BQ=2AQ=\dfrac12QC$। প্রমাণ করো যে, $DA\perp DC$।

::: fig চিত্র: $BD\perp AC$
<svg viewBox="0 0 270 220" width="260">
<polygon points="30,110 72,194 240,110 72,26" class=""/>
<line x1="30" y1="110" x2="240" y2="110" class=""/>
<line x1="72" y1="194" x2="72" y2="26" class=""/>
<path d="M 72 100 L 82 100 L 82 110" class="thin"/>
<text x="18" y="115" class="lbl" text-anchor="middle">A</text>
<text x="72" y="213" class="lbl" text-anchor="middle">B</text>
<text x="252" y="115" class="lbl" text-anchor="middle">C</text>
<text x="72" y="17" class="lbl" text-anchor="middle">D</text>
<text x="90" y="95" class="lbl" text-anchor="middle">Q</text>
</svg>
:::
:::
::: sol
::: fig চিত্র: $AQ=x$ ধরলে $DQ=BQ=2x$, $QC=4x$
<svg viewBox="0 0 345 280" width="330" class="anim">
<polygon points="30,140 86,140 86,28" class="fillA s3"/>
<polygon points="86,28 86,140 310,140" class="fillB s3"/>
<polygon points="30,140 86,252 310,140 86,28" class=""/>
<line x1="30" y1="140" x2="310" y2="140" class=""/>
<line x1="86" y1="252" x2="86" y2="28" class=""/>
<path d="M 86 130 L 96 130 L 96 140" class="thin s1"/>
<path d="M 86 130 L 76 130 L 76 140" class="thin s1"/>
<path d="M 73.5 53 A 28 28 0 0 0 86 56" class="arc s4"/>
<path d="M 274.2 122.1 A 40 40 0 0 0 270 140" class="arc s4"/>
<text x="18" y="145" class="lbl" text-anchor="middle">A</text>
<text x="86" y="271" class="lbl" text-anchor="middle">B</text>
<text x="322" y="145" class="lbl" text-anchor="middle">C</text>
<text x="86" y="19" class="lbl" text-anchor="middle">D</text>
<text x="97" y="159" class="lbl" text-anchor="middle">Q</text>
<text x="58" y="159" class="lbl tA s2" text-anchor="middle">x</text>
<text x="198" y="159" class="num tA s2" text-anchor="middle">4<tspan class="lbl tA">x</tspan></text>
<text x="100" y="94.6" class="num tA s2" text-anchor="middle">2<tspan class="lbl tA">x</tspan></text>
<text x="100" y="206.6" class="num tA s2" text-anchor="middle">2<tspan class="lbl tA">x</tspan></text>
</svg>
:::

**বিশেষ নির্বচন:** $AC$ ও $BD$ পরস্পরকে $Q$ বিন্দুতে লম্বভাবে ছেদ করেছে এবং $DQ=BQ=2AQ=\dfrac12QC$। প্রমাণ করতে হবে যে, $DA\perp DC$, অর্থাৎ $\angle ADC=90^\circ$।

**প্রমাণ:** ধরি, $AQ=x$। তাহলে $DQ=2x$ এবং $\dfrac12QC=2x$ থেকে $QC=4x$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{AQ}{DQ}=\dfrac{x}{2x}=\dfrac12$ | $AQ=x$, $DQ=2x$ |
| ২. $\dfrac{DQ}{QC}=\dfrac{2x}{4x}=\dfrac12$, $\therefore \dfrac{AQ}{DQ}=\dfrac{DQ}{QC}$ | $DQ=2x$, $QC=4x$; দুইটি অনুপাতই $\dfrac12$ |
| ৩. $\angle AQD=\angle DQC=90^\circ$ | $BD\perp AC$ |
| ৪. $\therefore \triangle AQD$ ও $\triangle DQC$ সদৃশ | উপপাদ্য ৩৪: একটি কোণ সমান ও কোণসংলগ্ন বাহুগুলো সমানুপাতিক |
| ৫. $\angle ADQ=\angle DCQ$ | সদৃশ ত্রিভুজের অনুরূপ কোণ |
| ৬. $\angle DCQ+\angle QDC=90^\circ$ | $\triangle DQC$-এ $\angle DQC=90^\circ$ |
| ৭. $\therefore \angle ADQ+\angle QDC=90^\circ$ | ধাপ ৬-এ $\angle DCQ$ এর বদলে $\angle ADQ$ বসিয়ে (ধাপ ৫) |
| ৮. $\therefore \angle ADC=90^\circ$ | $Q$ আছে $AC$-এর উপর, তাই $\angle ADC=\angle ADQ+\angle QDC$ |

$\therefore DA\perp DC$ **(প্রমাণিত)**

::: tip বিকল্প পদ্ধতি: পিথাগোরাসের উপপাদ্য
সমকোণী $\triangle AQD$ ও $\triangle DQC$ থেকে

$$\begin{aligned}
AD^2 &= AQ^2+DQ^2 = x^2+4x^2=5x^2 \\
DC^2 &= DQ^2+QC^2 = 4x^2+16x^2=20x^2 \\
AD^2+DC^2 &= 25x^2
\end{aligned}$$

আবার $AC=AQ+QC=x+4x=5x$, তাই $AC^2=25x^2$।

$\therefore AD^2+DC^2=AC^2$। পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুসারে $\angle ADC=90^\circ$, অর্থাৎ $DA\perp DC$।
:::
:::
