### বিন্দুর লম্ব অভিক্ষেপ

::: concept দুপুরের ছায়া
সূর্য ঠিক মাথার উপরে, আলো নামছে খাড়া নিচের দিকে। সমতল মাটির উপরে উড়ন্ত একটি পাখির ছায়া পড়বে ঠিক তার নিচের বিন্দুতে। মাটিকে একটি সরলরেখা আর পাখিকে একটি বিন্দু ভাবলে, ঐ ছায়াবিন্দুটিই পাখির **লম্ব অভিক্ষেপ**।
:::

::: formula বিন্দুর লম্ব অভিক্ষেপ (Orthogonal Projection of a Point)
কোনো বিন্দু $P$ থেকে নির্দিষ্ট সরলরেখা $XY$ এর উপর লম্ব $PP'$ আঁকলে, লম্বের পাদবিন্দু $P'$-ই হলো $XY$ রেখার উপর $P$ বিন্দুর লম্ব অভিক্ষেপ।

বিন্দুর লম্ব অভিক্ষেপ সব সময় **একটি বিন্দু**।
:::

::: fig চিত্র: $P$ রেখার উপরের দিকে, $Q$ নিচের দিকে, $R$ রেখাতেই; তিনটিরই অভিক্ষেপ $XY$ রেখায়
<svg viewBox="0 0 380 230" width="308" class="anim">
<line x1="30" y1="130" x2="350" y2="130" pathLength="1" class="draw s1"/>
<text x="18" y="135" class="lbl s1" text-anchor="middle">X</text>
<text x="363" y="135" class="lbl s1" text-anchor="middle">Y</text>
<circle cx="90" cy="40" r="2.5" class="dot s2"/>
<text x="90" y="30" class="lbl s2" text-anchor="middle">P</text>
<line x1="90" y1="40" x2="90" y2="130" pathLength="1" class="draw s3 aux"/>
<path d="M90 120 h10 v10" class="thin s3"/>
<circle cx="90" cy="130" r="2.5" class="dot s4"/>
<text x="90" y="150" class="lbl tB s4" text-anchor="middle">P′</text>
<circle cx="190" cy="200" r="2.5" class="dot s5"/>
<text x="190" y="219" class="lbl s5" text-anchor="middle">Q</text>
<line x1="190" y1="200" x2="190" y2="130" pathLength="1" class="draw s6 aux"/>
<path d="M190 140 h10 v-10" class="thin s6"/>
<circle cx="190" cy="130" r="2.5" class="dot s7"/>
<text x="190" y="119" class="lbl tB s7" text-anchor="middle">Q′</text>
<circle cx="290" cy="130" r="2.5" class="dot s8"/>
<text x="290" y="119" class="lbl s8" text-anchor="middle">R = <tspan class="tB">R′</tspan></text>
</svg>
:::

বিন্দুটি আগে থেকেই $XY$ রেখায় থাকলে (যেমন $R$) তার অভিক্ষেপ সে নিজেই।

### রেখাংশের লম্ব অভিক্ষেপ

রেখাংশের ছায়া পেতে সব বিন্দুর ছায়া খোঁজার দরকার নেই; দুই প্রান্তের ছায়া পেলেই যথেষ্ট, মাঝের বিন্দুগুলোর ছায়া তাদের মাঝেই পড়ে।

::: formula রেখাংশের লম্ব অভিক্ষেপ (Orthogonal Projection of a Line)
$AB$ রেখাংশের প্রান্তবিন্দু $A$ ও $B$ থেকে $XY$ রেখার উপর লম্ব $AA'$ ও $BB'$ আঁকলে, পাদবিন্দু দুটির সংযোজক রেখাংশ $A'B'$-ই হলো $XY$ রেখার উপর $AB$ এর লম্ব অভিক্ষেপ।
:::

::: fig চিত্র: $A'B'$ হলো $XY$ এর উপর $AB$ এর লম্ব অভিক্ষেপ; $AC\parallel XY$
<svg viewBox="0 0 360 230" width="340" class="anim">
<line x1="30" y1="185" x2="330" y2="185" pathLength="1" class="draw s1"/>
<text x="18" y="190" class="lbl s1" text-anchor="middle">X</text>
<text x="343" y="190" class="lbl s1" text-anchor="middle">Y</text>
<line x1="90" y1="110" x2="250" y2="40" pathLength="1" class="draw s2 thick"/>
<text x="77" y="110" class="lbl s2" text-anchor="middle">A</text>
<text x="262" y="38" class="lbl s2" text-anchor="middle">B</text>
<line x1="90" y1="110" x2="90" y2="185" pathLength="1" class="draw s3 aux"/>
<path d="M90 175 h10 v10" class="thin s3"/>
<text x="90" y="206" class="lbl s3" text-anchor="middle">A′</text>
<line x1="250" y1="40" x2="250" y2="185" pathLength="1" class="draw s4 aux"/>
<path d="M250 175 h-10 v10" class="thin s4"/>
<text x="250" y="206" class="lbl s4" text-anchor="middle">B′</text>
<line x1="90" y1="185" x2="250" y2="185" pathLength="1" class="draw s5 hl thick"/>
<text x="170" y="206" class="bn tB s5" text-anchor="middle">অভিক্ষেপ</text>
<line x1="90" y1="110" x2="250" y2="110" class="dash s6"/>
<path d="M240 110 v-10 h10" class="thin s6"/>
<text x="263" y="115" class="lbl s6" text-anchor="middle">C</text>
</svg>
:::

<div style="break-inside:avoid">

::: steps রেখাংশের অভিক্ষেপ আঁকার ধাপ
1. **রেখা চিনে নাও:** কোন রেখার *উপর* অভিক্ষেপ চাওয়া হয়েছে? সেটিই $XY$; দরকার হলে রেখাটি বাড়িয়ে নাও।
2. **দুটি লম্ব আঁকো:** রেখাংশের দুই প্রান্ত থেকে $XY$ এর উপর লম্ব টানো।
3. **পাদবিন্দু জোড়া দাও:** দুই পাদবিন্দুর মাঝের অংশটুকুই অভিক্ষেপ।
:::

</div>

#### অভিক্ষেপের দৈর্ঘ্য

উপরের চিত্রে $A$ থেকে $BB'$ এর উপর $AC$ লম্ব। $AA'B'C$ একটি আয়ত, তাই $AC=A'B'$ এবং $CB'=AA'$। আর $\triangle ABC$-এ $\angle ACB=90^\circ$, অতএব $AB^2=AC^2+BC^2$। এখানে $BC$ হলো দুই লম্বের **বিয়োগফল**, $BB'-AA'$। আর $A$ ও $B$ রেখার দুই পাশে থাকলে লম্ব দুটি উল্টো দিকে যায়, তাই তখন $BC$ এর জায়গায় বসে লম্ব দুটির **যোগফল** (নিচের উদাহরণের (খ) চিত্র দেখো)। এখান থেকেই দৈর্ঘ্যের সূত্র মেলে।

::: formula অভিক্ষেপের দৈর্ঘ্য
$A$ ও $B$ বিন্দু $XY$ রেখার **একই পাশে** থাকলে
$$A'B'^2=AB^2-(BB'-AA')^2$$
$A$ ও $B$ রেখাটির **বিপরীত পাশে** থাকলে
$$A'B'^2=AB^2-(BB'+AA')^2$$
:::

দুই ক্ষেত্রেই $AB^2$ থেকে একটি অঋণাত্মক সংখ্যা বাদ যাচ্ছে। তাই অভিক্ষেপ কখনো মূল রেখাংশের চেয়ে বড় হয় না: $0\leq A'B'\leq AB$।

::: fig চিত্র: একই দণ্ড $AB$ খাড়া হয়ে $AB_1$ অবস্থানে গেলে অভিক্ষেপ $A'B'$ থেকে কমে $A'B_1'$ হয় (ওয়েব সংস্করণে দণ্ডটি ঘোরে)
<svg viewBox="0 0 320 256" width="300">
<line x1="30" y1="220" x2="290" y2="220"/>
<text x="18" y="225" class="lbl" text-anchor="middle">X</text>
<text x="302" y="225" class="lbl" text-anchor="middle">Y</text>
<path d="M240 190 A170 170 0 0 0 70 20" class="arc"/>
<line x1="70" y1="190" x2="141.8" y2="35.9" class="thin"/>
<line x1="141.8" y1="35.9" x2="141.8" y2="220" class="dash aux"/>
<text x="150" y="30" class="lbl">B₁</text>
<text x="142" y="241" class="lbl" text-anchor="middle">B₁′</text>
<line x1="70" y1="190" x2="70" y2="220" class="dash aux"/>
<line x1="209.3" y1="92.5" x2="209.3" y2="220" class="dash aux"><animate attributeName="x1" values="240;234.2;217.2;190.2;155;114;70;114;155;190.2;217.2;234.2;240" dur="10s" repeatCount="indefinite"/><animate attributeName="x2" values="240;234.2;217.2;190.2;155;114;70;114;155;190.2;217.2;234.2;240" dur="10s" repeatCount="indefinite"/><animate attributeName="y1" values="190;146;105;69.8;42.8;25.8;20;25.8;42.8;69.8;105;146;190" dur="10s" repeatCount="indefinite"/></line>
<line x1="70" y1="220" x2="209.3" y2="220" class="hl thick"><animate attributeName="x2" values="240;234.2;217.2;190.2;155;114;70;114;155;190.2;217.2;234.2;240" dur="10s" repeatCount="indefinite"/></line>
<line x1="70" y1="190" x2="209.3" y2="92.5" class="thick"><animate attributeName="x2" values="240;234.2;217.2;190.2;155;114;70;114;155;190.2;217.2;234.2;240" dur="10s" repeatCount="indefinite"/><animate attributeName="y2" values="190;146;105;69.8;42.8;25.8;20;25.8;42.8;69.8;105;146;190" dur="10s" repeatCount="indefinite"/></line>
<text x="57" y="192" class="lbl" text-anchor="middle">A</text>
<text x="70" y="241" class="lbl" text-anchor="middle">A′</text>
<text x="217.3" y="88.5" class="lbl">B<animate attributeName="x" values="248;242.2;225.2;198.2;163;122;78;122;163;198.2;225.2;242.2;248" dur="10s" repeatCount="indefinite"/><animate attributeName="y" values="186;142;101;65.8;38.8;21.8;16;21.8;38.8;65.8;101;142;186" dur="10s" repeatCount="indefinite"/></text>
<circle cx="141.8" cy="220" r="2.5" class="dot"/>
<text x="209.3" y="241" class="lbl tB" text-anchor="middle">B′<animate attributeName="opacity" values="0;0" dur="10s" repeatCount="indefinite"/></text>
</svg>
:::

#### রেখাংশের অবস্থান অনুযায়ী অভিক্ষেপ

::: fig চিত্র: চার অবস্থানে $AB$ রেখাংশের অভিক্ষেপ (কমলা)
<svg viewBox="0 0 560 210" width="540" class="anim">
<line x1="10" y1="140" x2="125" y2="140"/>
<line x1="150" y1="140" x2="265" y2="140"/>
<line x1="290" y1="140" x2="405" y2="140"/>
<line x1="430" y1="140" x2="550" y2="140"/>
<line x1="25" y1="70" x2="105" y2="70" class="thick s1"/>
<line x1="25" y1="70" x2="25" y2="140" class="dash aux s1"/>
<line x1="105" y1="70" x2="105" y2="140" class="dash aux s1"/>
<line x1="25" y1="140" x2="105" y2="140" class="hl thick s2"/>
<text x="25" y="60" class="lbl s1" text-anchor="middle">A</text>
<text x="105" y="60" class="lbl s1" text-anchor="middle">B</text>
<text x="25" y="160" class="lbl s2" text-anchor="middle">A′</text>
<text x="105" y="160" class="lbl s2" text-anchor="middle">B′</text>
<text x="67" y="190" class="bn s2" text-anchor="middle">সমান্তরাল</text>
<line x1="172" y1="100" x2="236" y2="52" class="thick s3"/>
<line x1="172" y1="100" x2="172" y2="140" class="dash aux s3"/>
<line x1="236" y1="52" x2="236" y2="140" class="dash aux s3"/>
<line x1="172" y1="140" x2="236" y2="140" class="hl thick s4"/>
<text x="166" y="92" class="lbl s3" text-anchor="middle">A</text>
<text x="243" y="44" class="lbl s3" text-anchor="middle">B</text>
<text x="172" y="160" class="lbl s4" text-anchor="middle">A′</text>
<text x="236" y="160" class="lbl s4" text-anchor="middle">B′</text>
<text x="207" y="190" class="bn s4" text-anchor="middle">হেলানো</text>
<line x1="347" y1="120" x2="347" y2="40" class="thick s5"/>
<line x1="347" y1="120" x2="347" y2="140" class="dash aux s5"/>
<circle cx="347" cy="140" r="3.5" class="fillB sB s6"/>
<text x="334" y="122" class="lbl s5" text-anchor="middle">A</text>
<text x="334" y="46" class="lbl s5" text-anchor="middle">B</text>
<text x="347" y="160" class="lbl s6" text-anchor="middle">A′ = B′</text>
<text x="347" y="190" class="bn s6" text-anchor="middle">লম্ব</text>
<line x1="452" y1="140" x2="516" y2="92" class="thick s7"/>
<line x1="516" y1="92" x2="516" y2="140" class="dash aux s7"/>
<line x1="452" y1="140" x2="516" y2="140" class="hl thick s8"/>
<text x="523" y="84" class="lbl s7" text-anchor="middle">B</text>
<text x="452" y="160" class="lbl s8" text-anchor="middle">A = A′</text>
<text x="516" y="160" class="lbl s8" text-anchor="middle">B′</text>
<text x="490" y="190" class="bn s8" text-anchor="middle">এক প্রান্ত রেখায়</text>
</svg>
:::

::: compare অভিক্ষেপের দৈর্ঘ্য এক নজরে
| $AB$ এর অবস্থান | অভিক্ষেপ | কারণ |
|---|---|---|
| $AB\parallel XY$ | $A'B'=AB$ | $AA'B'B$ একটি আয়ত; বিপরীত বাহু সমান |
| হেলানো | $0<A'B'<AB$ | $AB$ অতিভুজ, $A'B'$ সমকোণসংলগ্ন বাহুর সমান |
| $AB\perp XY$ | একটি বিন্দু, দৈর্ঘ্য $0$ | $A$ ও $B$ থেকে লম্বের পাদবিন্দু একই |
| $A$ বিন্দু $XY$ রেখায় | $AB'$ | $A$ এর অভিক্ষেপ $A$ নিজেই |
:::

::: formula দ্রষ্টব্য: মনে রাখার তিনটি তথ্য (পাঠ্যবই পৃষ্ঠা ৬৫)
১. কোনো বিন্দু থেকে রেখার উপর আঁকা লম্বের **পাদবিন্দুই** ঐ বিন্দুর লম্ব অভিক্ষেপ।

২. রেখার উপর **লম্ব** রেখাংশের অভিক্ষেপ একটি বিন্দু; তার দৈর্ঘ্য শূন্য।

৩. রেখার **সমান্তরাল** রেখাংশের অভিক্ষেপের দৈর্ঘ্য ঐ রেখাংশের দৈর্ঘ্যের সমান।
:::

::: warn
- $PP'$ লম্বটি অভিক্ষেপ নয়; অভিক্ষেপ শুধু পাদবিন্দু $P'$। একইভাবে $AA'$ বা $BB'$ নয়, $A'B'$-ই $AB$ এর অভিক্ষেপ।
- "অভিক্ষেপ" কথাটি একা অসম্পূর্ণ। কোন রেখার *উপর*, তা বলতেই হবে; রেখা বদলালে অভিক্ষেপও বদলায়।
:::

::: example লম্ব দুটি জানা থাকলে অভিক্ষেপ
$AB=13$ সেমি। $XY$ রেখার উপর $AB$ এর লম্ব অভিক্ষেপের দৈর্ঘ্য কত, যদি

(ক) $A$, $B$ একই পাশে এবং $AA'=4$ সেমি, $BB'=9$ সেমি হয়?

(খ) $A$, $B$ বিপরীত পাশে এবং $AA'=2$ সেমি, $BB'=3$ সেমি হয়?

::: sol
::: fig চিত্র: বামে (ক) একই পাশে, ডানে (খ) বিপরীত পাশে
<svg viewBox="0 0 440 210" width="420" class="anim">
<line x1="15" y1="150" x2="195" y2="150"/>
<line x1="235" y1="110" x2="425" y2="110"/>
<line x1="35" y1="102" x2="179" y2="42" class="thick s1"/>
<line x1="35" y1="102" x2="35" y2="150" class="aux s1"/>
<line x1="179" y1="42" x2="179" y2="150" class="aux s1"/>
<line x1="35" y1="102" x2="179" y2="102" class="dash s2"/>
<path d="M170 102 v-9 h9" class="thin s2"/>
<line x1="35" y1="150" x2="179" y2="150" class="hl thick s3"/>
<text x="28" y="94" class="lbl s1" text-anchor="middle">A</text>
<text x="188" y="36" class="lbl s1" text-anchor="middle">B</text>
<text x="35" y="170" class="lbl s1" text-anchor="middle">A′</text>
<text x="179" y="170" class="lbl s1" text-anchor="middle">B′</text>
<text x="190" y="107" class="lbl s2" text-anchor="middle">C</text>
<text x="100" y="64" class="num s1" text-anchor="middle">13</text>
<text x="25" y="131" class="num s1" text-anchor="middle">4</text>
<text x="170" y="76" class="num s2" text-anchor="end">5</text>
<text x="107" y="170" class="num tB s3" text-anchor="middle">12</text>
<line x1="260" y1="86" x2="404" y2="146" class="thick s4"/>
<line x1="260" y1="86" x2="260" y2="110" class="aux s4"/>
<line x1="404" y1="146" x2="404" y2="110" class="aux s4"/>
<line x1="260" y1="110" x2="260" y2="146" class="dash s5"/>
<line x1="260" y1="146" x2="404" y2="146" class="dash s5"/>
<path d="M260 137 h9 v9" class="thin s5"/>
<line x1="260" y1="110" x2="404" y2="110" class="hl thick s6"/>
<text x="260" y="76" class="lbl s4" text-anchor="middle">A</text>
<text x="412" y="162" class="lbl s4" text-anchor="middle">B</text>
<text x="246" y="126" class="lbl s4" text-anchor="middle">A′</text>
<text x="408" y="101" class="lbl s4" text-anchor="middle">B′</text>
<text x="252" y="162" class="lbl s5" text-anchor="middle">C</text>
<text x="250" y="101" class="num s4" text-anchor="middle">2</text>
<text x="414" y="133" class="num s4" text-anchor="middle">3</text>
<text x="332" y="164" class="num tB s6" text-anchor="middle">12</text>
</svg>
:::

**(ক)** $A$ থেকে $BB'$ এর উপর লম্ব $AC$ আঁকি। তখন $AC=A'B'$ এবং $BC=BB'-AA'=9-4=5$ সেমি।
$$\begin{aligned}
A'B'^2 &= AC^2 = AB^2-BC^2 \\
&= 13^2-5^2 = 169-25 = 144 \\
\therefore\ A'B' &= 12
\end{aligned}$$

**(খ)** $B$ থেকে বর্ধিত $AA'$ এর উপর লম্ব $BC$ আঁকি। তখন $BC=A'B'$ এবং $AC=AA'+A'C=AA'+BB'=2+3=5$ সেমি।
$$\begin{aligned}
A'B'^2 &= BC^2 = AB^2-AC^2 \\
&= 13^2-5^2 = 144 \\
\therefore\ A'B' &= 12
\end{aligned}$$

**উত্তর:** (ক) $12$ সেমি (খ) $12$ সেমি
:::
:::

::: example অক্ষের উপর অভিক্ষেপ
$A(1,2)$ ও $B(5,5)$ হলে $x$-অক্ষ ও $y$-অক্ষের উপর $AB$ এর লম্ব অভিক্ষেপের দৈর্ঘ্য বের করো এবং তা থেকে $AB$ নির্ণয় করো।

::: sol
$x$-অক্ষের উপর লম্ব টানলে ভুজ একই থাকে, কোটি হয় $0$। তাই $A\to(1,0)$, $B\to(5,0)$ এবং অভিক্ষেপের দৈর্ঘ্য $5-1=4$ একক।

$y$-অক্ষের উপর লম্ব টানলে কোটি একই থাকে, ভুজ হয় $0$। তাই $A\to(0,2)$, $B\to(0,5)$ এবং অভিক্ষেপের দৈর্ঘ্য $5-2=3$ একক।

$C(5,2)$ নিলে $\triangle ABC$-এ $\angle C=90^\circ$, $AC=4$ ও $BC=3$। সুতরাং
$$AB=\sqrt{4^2+3^2}=\sqrt{25}=5$$

**উত্তর:** অভিক্ষেপ $4$ একক ও $3$ একক; $AB=5$ একক
:::
:::

::: tip
$AB$ ও $XY$ এর মাঝের সূক্ষ্মকোণ $\theta$ হলে, চিত্রের $\triangle ABC$ থেকে $\cos\theta=\dfrac{AC}{AB}=\dfrac{A'B'}{AB}$, অর্থাৎ $A'B'=AB\cos\theta$। যেমন $AB=10$ সেমি ও $\theta=60^\circ$ হলে অভিক্ষেপ $10\times\dfrac12=5$ সেমি। $\theta=0^\circ$ বসালে দ্রষ্টব্য ৩ আর $\theta=90^\circ$ বসালে দ্রষ্টব্য ২ পাওয়া যায়।
:::

### ত্রিভুজের এক বাহুর উপর আরেক বাহুর অভিক্ষেপ

পরের অংশের সব উপপাদ্যে অভিক্ষেপ আসবে এই চেহারায়। $\triangle ABC$-এ $BC$ রেখার উপর $AC$ এর অভিক্ষেপ চাই। $C$ বিন্দু $BC$ রেখাতেই আছে, তাই তার অভিক্ষেপ $C$ নিজেই। বাকি শুধু $A$: সেখান থেকে $BC$ রেখার উপর লম্ব $AD$ আঁকলেই অভিক্ষেপ হলো $CD$।

::: fig চিত্র: $CD$ হলো $BC$ রেখার উপর $AC$ এর অভিক্ষেপ; বামে $\angle C$ সূক্ষ্মকোণ, ডানে স্থূলকোণ
<svg viewBox="0 0 430 220" width="410" class="anim">
<polygon points="80,60 30,180 170,180" class="s1"/>
<line x1="80" y1="60" x2="80" y2="180" pathLength="1" class="draw s2 aux"/>
<path d="M80 170 h10 v10" class="thin s2"/>
<line x1="80" y1="180" x2="170" y2="180" pathLength="1" class="draw s3 hl thick"/>
<text x="80" y="50" class="lbl s1" text-anchor="middle">A</text>
<text x="22" y="198" class="lbl s1" text-anchor="middle">B</text>
<text x="178" y="198" class="lbl s1" text-anchor="middle">C</text>
<text x="80" y="200" class="lbl s2" text-anchor="middle">D</text>
<polygon points="380,60 230,180 315,180" class="s4"/>
<line x1="315" y1="180" x2="400" y2="180" class="dash s5"/>
<line x1="380" y1="60" x2="380" y2="180" pathLength="1" class="draw s5 aux"/>
<path d="M370 180 v-10 h10" class="thin s5"/>
<line x1="315" y1="180" x2="380" y2="180" pathLength="1" class="draw s6 hl thick"/>
<text x="380" y="50" class="lbl s4" text-anchor="middle">A</text>
<text x="222" y="198" class="lbl s4" text-anchor="middle">B</text>
<text x="313" y="200" class="lbl s4" text-anchor="middle">C</text>
<text x="380" y="200" class="lbl s5" text-anchor="middle">D</text>
</svg>
:::

::: cards $\angle C$ বদলালে $CD$ কোথায় পড়ে?
- **$\angle C$ সূক্ষ্মকোণ**
  $D$ পড়ে $C$ থেকে $B$ এর দিকে।
- **$\angle C$ সমকোণ**
  $AC\perp BC$, তাই $D$ ও $C$ একই বিন্দু; $CD=0$।
- **$\angle C$ স্থূলকোণ**
  $D$ পড়ে $BC$ এর বর্ধিত অংশে, $C$ এর ওপারে।
:::

::: example ত্রিভুজে অভিক্ষেপ মাপা
$\triangle ABC$-এ $AB=13$, $BC=14$, $CA=15$ সেমি এবং $AD\perp BC$; $D$ বিন্দু $BC$ বাহুর উপর এবং $AD=12$ সেমি। $BC$ এর উপর $AB$ ও $AC$ এর লম্ব অভিক্ষেপ নির্ণয় করো।

::: sol
$BC$ এর উপর $AB$ এর অভিক্ষেপ $BD$ এবং $AC$ এর অভিক্ষেপ $CD$।

সমকোণী $\triangle ABD$ থেকে
$$BD=\sqrt{AB^2-AD^2}=\sqrt{169-144}=\sqrt{25}=5$$
সমকোণী $\triangle ACD$ থেকে
$$CD=\sqrt{AC^2-AD^2}=\sqrt{225-144}=\sqrt{81}=9$$
যাচাই: $BD+CD=5+9=14=BC$।

**উত্তর:** $AB$ এর অভিক্ষেপ $5$ সেমি, $AC$ এর অভিক্ষেপ $9$ সেমি
:::
:::
