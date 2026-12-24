## ৮.২ কোণ পরিমাপের একক: ডিগ্রি ও রেডিয়ান

দৈর্ঘ্য যেমন মিটারেও মাপা যায়, ফুটেও মাপা যায়, কোণও তেমনি একাধিক এককে মাপা যায়। এই অধ্যায়ে দুটি পদ্ধতি লাগবে।

::: tree কোণ মাপার দুই পদ্ধতি
- **কোণ পরিমাপ**
  - **ষাটমূলক পদ্ধতি** — Sexagesimal System; ডিগ্রি, মিনিট, সেকেন্ড
  - **বৃত্তীয় পদ্ধতি** — Circular System; রেডিয়ান
:::

### ষাটমূলক পদ্ধতি (Sexagesimal System)

::: concept ঘড়ির মতো ভাগ
$1$ ঘণ্টায় $60$ মিনিট, $1$ মিনিটে $60$ সেকেন্ড। কোণের বেলায়ও ডিগ্রির নিচের ভাগগুলো ঠিক এভাবেই $60$ করে, আর সেখান থেকেই নাম "ষাটমূলক"। শুরুর একক হলো **সমকোণ**: এক সমকোণকে সমান $90$ ভাগ করলে প্রতিটি ভাগ এক ডিগ্রি।
:::

::: fig চিত্র: সমকোণ থেকে সেকেন্ড — প্রতি ধাপে কত ভাগ
<svg viewBox="0 0 536 124" width="520" class="anim">
<rect x="10" y="40" width="96" height="62" rx="8" class="fillA sA s1"/>
<text x="58" y="65" class="bn b tA s1" text-anchor="middle">1 সমকোণ</text>
<text x="58" y="90" class="num s1" text-anchor="middle">= 90°</text>
<line x1="110" y1="71" x2="146" y2="71" class="arrow s2"/>
<text x="127" y="58" class="num small s2" text-anchor="middle">÷90</text>
<rect x="150" y="40" width="96" height="62" rx="8" class="fillB sB s3"/>
<text x="198" y="65" class="bn b tB s3" text-anchor="middle">1 ডিগ্রি</text>
<text x="198" y="90" class="num s3" text-anchor="middle">1° = 60&#39;</text>
<line x1="250" y1="71" x2="286" y2="71" class="arrow s4"/>
<text x="267" y="58" class="num small s4" text-anchor="middle">÷60</text>
<rect x="290" y="40" width="96" height="62" rx="8" class="fillC s5"/>
<text x="338" y="65" class="bn b tC s5" text-anchor="middle">1 মিনিট</text>
<text x="338" y="90" class="num s5" text-anchor="middle">1&#39; = 60&#39;&#39;</text>
<line x1="390" y1="71" x2="426" y2="71" class="arrow s6"/>
<text x="407" y="58" class="num small s6" text-anchor="middle">÷60</text>
<rect x="430" y="40" width="96" height="62" rx="8" class="fillD sD s7"/>
<text x="478" y="65" class="bn b tD s7" text-anchor="middle">1 সেকেন্ড</text>
<text x="478" y="90" class="num s7" text-anchor="middle">1&#39;&#39;</text>
</svg>
:::

::: formula ষাটমূলক পদ্ধতির এককগুলো
$$1 \text{ সমকোণ} = 90^\circ \text{ (ডিগ্রি)}, \qquad 1^\circ = 60' \text{ (মিনিট)}, \qquad 1' = 60'' \text{ (সেকেন্ড)}$$

তাই $1^\circ = 60\times 60 = 3600''$।
:::

ছোটো এককে যেতে **গুণ**, বড়ো এককে যেতে **ভাগ** করতে হয়।

::: example বাড়তি উদাহরণ ১
(ক) $23^\circ30'36''$ কে শুধু ডিগ্রিতে লেখো। (খ) $40.255^\circ$ কে ডিগ্রি-মিনিট-সেকেন্ডে লেখো।

::: sol
**(ক)** মিনিটকে $60$ দিয়ে, সেকেন্ডকে $3600$ দিয়ে ভাগ করি:

$$\begin{aligned}
23^\circ30'36'' &= \left(23+\frac{30}{60}+\frac{36}{3600}\right)^\circ \\[6pt]
&= (23+0.5+0.01)^\circ \\
&= 23.51^\circ
\end{aligned}$$

**(খ)** পূর্ণ ডিগ্রি $40^\circ$ আলাদা রেখে ভগ্নাংশটুকু বারবার $60$ দিয়ে গুণ করি:

$$\begin{aligned}
0.255^\circ &= 0.255\times 60' = 15.3' \\
0.3' &= 0.3\times 60'' = 18''
\end{aligned}$$

$\therefore 40.255^\circ = 40^\circ15'18''$

**উত্তর:** (ক) $23.51^\circ$; (খ) $40^\circ15'18''$
:::
:::

::: warn
$23^\circ30'$ মানে $23.30^\circ$ নয়। $30'$ হলো আধা ডিগ্রি, তাই $23^\circ30' = 23.5^\circ$।
:::

### রেডিয়ান ও বৃত্তীয় পদ্ধতি (Circular System)

::: concept সুতা দিয়ে কোণ মাপা
একটি গোল থালার কেন্দ্র থেকে কিনারা পর্যন্ত মেপে সমান একটি সুতা কাটো। এবার সুতাটি থালার **কিনারা বরাবর বাঁকিয়ে** বসাও। সুতার দুই মাথা কেন্দ্রের সাথে যোগ করলে কেন্দ্রে যে কোণ তৈরি হয়, সেটিই এক রেডিয়ান। এখানে $90$ বা $60$-এর মতো বাইরে থেকে ঠিক করা কোনো সংখ্যা নেই; বৃত্ত নিজের ব্যাসার্ধ দিয়েই কোণ মাপছে।
:::

::: formula রেডিয়ান (Radian)
কোনো বৃত্তের **ব্যাসার্ধের সমান দৈর্ঘ্যের চাপ** ঐ বৃত্তের **কেন্দ্রে** যে কোণ তৈরি করে, তাকে **এক রেডিয়ান** বলে। একে $1^c$ লেখা হয়।

যে পদ্ধতিতে $1$ রেডিয়ানকে একক ধরে কোণ মাপা হয়, তা-ই **বৃত্তীয় পদ্ধতি**।
:::

::: fig চিত্র: ব্যাসার্ধ $OP=r$ এর সমান লম্বা চাপ $PQ$ কেন্দ্রে $1$ রেডিয়ান কোণ তৈরি করে
<svg viewBox="0 0 340 250" width="300" class="anim">
<circle cx="170" cy="135" r="95"/>
<circle cx="170" cy="135" r="2.5" class="dot"/>
<text x="156" y="141" class="lbl" text-anchor="middle">O</text>
<line x1="170" y1="135" x2="265" y2="135" pathLength="1" class="thick sA draw s1"/>
<circle cx="265" cy="135" r="2.5" class="dot s1"/>
<text x="279" y="141" class="lbl s1" text-anchor="middle">P</text>
<text x="220" y="154" class="lbl tA s1" text-anchor="middle">r</text>
<path d="M 265 135 A 95 95 0 0 0 221.3 55.1" pathLength="1" class="hl thick draw s2"/>
<circle cx="221.3" cy="55.1" r="2.5" class="dot s2"/>
<text x="223.3" y="42.6" class="lbl s2" text-anchor="middle">Q</text>
<text x="267.1" y="88.4" class="lbl tB s2" text-anchor="middle">r</text>
<line x1="170" y1="135" x2="221.3" y2="55.1" pathLength="1" class="draw s3"/>
<path d="M 196 135 A 26 26 0 0 0 184 113.1" pathLength="1" class="arc draw s4"/>
<text x="207.1" y="120.3" class="num s4" text-anchor="middle">1ᶜ</text>
<text x="61" y="140" class="lbl" text-anchor="middle">R</text>
</svg>
:::

চিত্রে $PQR$ বৃত্তের কেন্দ্র $O$, ব্যাসার্ধ $OP=r$ এবং চাপ $PQ=r$। তাই $\angle POQ = 1$ রেডিয়ান।

::: warn
চাপ $PQ=r$, কিন্তু জ্যা $PQ=r$ নয়। **জ্যা** $PQ=r$ হলে $\triangle OPQ$ সমবাহু হতো আর কোণটি হতো ঠিক $60^\circ$। চাপটি বাঁকা, তাই একই দৈর্ঘ্যে সে একটু কম দূর পৌঁছায়: $1$ রেডিয়ান $\approx 57.3^\circ$।
:::

থালা বড়ো হলে কি রেডিয়ানও বড়ো হয়ে যাবে? না হওয়ারই কথা, কারণ ব্যাসার্ধ যত গুণ বাড়ে, সুতাও তত গুণ লম্বা হয়।

::: fig চিত্র: বৃত্ত ছোটো হোক বা বড়ো, ব্যাসার্ধ-সমান চাপের কেন্দ্রস্থ কোণ একই
<svg viewBox="0 0 450 230" width="420" class="anim">
<circle cx="95" cy="120" r="50"/>
<circle cx="95" cy="120" r="2.5" class="dot"/>
<line x1="95" y1="120" x2="145" y2="120" pathLength="1" class="sA thick draw s1"/>
<path d="M 145 120 A 50 50 0 0 0 122 77.9" pathLength="1" class="hl thick draw s2"/>
<line x1="95" y1="120" x2="122" y2="77.9" pathLength="1" class="draw s3"/>
<path d="M 115 120 A 20 20 0 0 0 105.8 103.2" pathLength="1" class="arc draw s3"/>
<text x="120" y="138" class="bn small tA s1" text-anchor="middle">2 সেমি</text>
<text x="125" y="109" class="num small s3" text-anchor="middle">1ᶜ</text>
<text x="146.2" y="96.8" class="bn small tB s2" text-anchor="start">2 সেমি</text>
<circle cx="300" cy="120" r="90"/>
<circle cx="300" cy="120" r="2.5" class="dot"/>
<line x1="300" y1="120" x2="390" y2="120" pathLength="1" class="sA thick draw s4"/>
<path d="M 390 120 A 90 90 0 0 0 348.6 44.3" pathLength="1" class="hl thick draw s5"/>
<line x1="300" y1="120" x2="348.6" y2="44.3" pathLength="1" class="draw s6"/>
<path d="M 320 120 A 20 20 0 0 0 310.8 103.2" pathLength="1" class="arc draw s6"/>
<text x="345" y="138" class="bn small tA s4" text-anchor="middle">3.6 সেমি</text>
<text x="330" y="109" class="num small s6" text-anchor="middle">1ᶜ</text>
<text x="386.5" y="78" class="bn small tB s5" text-anchor="start">3.6 সেমি</text>
</svg>
:::

ছবি দেখে বোঝা আর প্রমাণ করা এক নয়। প্রমাণটি নিচের পথে এগোয়।

::: steps ডিগ্রি-রেডিয়ান সম্পর্কে পৌঁছানোর পথ
1. **প্রতিজ্ঞা ১:** সব বৃত্তে পরিধি : ব্যাস একই; এই ধ্রুবকই $\pi$, তাই পরিধি $=2\pi r$।
2. **প্রতিজ্ঞা ২:** কেন্দ্রস্থ কোণ চাপের সমানুপাতিক।
3. **প্রতিজ্ঞা ৩:** এই দুটি মিলিয়ে $1$ রেডিয়ান $=\dfrac{2}{\pi}$ সমকোণ, অর্থাৎ ধ্রুব কোণ।
4. **প্রতিজ্ঞা ৪:** চাপ, ব্যাসার্ধ ও কোণের সূত্র $s=r\theta$।
5. **প্রতিজ্ঞা ৫:** $1^\circ=\left(\dfrac{\pi}{180}\right)^c$ এবং $1^c=\left(\dfrac{180}{\pi}\right)^\circ$।
:::

### প্রতিজ্ঞা ১: পরিধি ও ব্যাসের অনুপাত

::: concept বৃত্তকে বহুভুজ দিয়ে ধরা
বাঁকা পরিধি সরাসরি মাপা কঠিন, কিন্তু সোজা বাহুর বহুভুজ সহজ। বৃত্তের ভেতরে সুষম বহুভুজ এঁকে বাহুর সংখ্যা বাড়াতে থাকলে বহুভুজের পরিসীমা পরিধির কাছে চলে আসে।
:::

::: fig চিত্র: বাহু যত বাড়ে, সুষম বহুভুজ তত বৃত্তের গায়ে মিশে যায়
<svg viewBox="0 0 500 206" width="500" class="anim">
<circle cx="85" cy="85" r="65" class="thin"/>
<polygon points="85,20 28.7,52.5 28.7,117.5 85,150 141.3,117.5 141.3,52.5" pathLength="1" class="hl draw s1"/>
<circle cx="85" cy="85" r="2.5" class="dot"/>
<text x="85" y="175" class="num s1" text-anchor="middle">n = 6</text>
<text x="85" y="196" class="bn small tB s1" text-anchor="middle">পরিসীমা ÷ ব্যাস ≈ 3.0000</text>
<circle cx="250" cy="85" r="65" class="thin"/>
<polygon points="250,20 217.5,28.7 193.7,52.5 185,85 193.7,117.5 217.5,141.3 250,150 282.5,141.3 306.3,117.5 315,85 306.3,52.5 282.5,28.7" pathLength="1" class="hl draw s2"/>
<circle cx="250" cy="85" r="2.5" class="dot"/>
<text x="250" y="175" class="num s2" text-anchor="middle">n = 12</text>
<text x="250" y="196" class="bn small tB s2" text-anchor="middle">পরিসীমা ÷ ব্যাস ≈ 3.1058</text>
<circle cx="415" cy="85" r="65" class="thin"/>
<polygon points="415,20 398.2,22.2 382.5,28.7 369,39 358.7,52.5 352.2,68.2 350,85 352.2,101.8 358.7,117.5 369,131 382.5,141.3 398.2,147.8 415,150 431.8,147.8 447.5,141.3 461,131 471.3,117.5 477.8,101.8 480,85 477.8,68.2 471.3,52.5 461,39 447.5,28.7 431.8,22.2" pathLength="1" class="hl draw s3"/>
<circle cx="415" cy="85" r="2.5" class="dot"/>
<text x="415" y="175" class="num s3" text-anchor="middle">n = 24</text>
<text x="415" y="196" class="bn small tB s3" text-anchor="middle">পরিসীমা ÷ ব্যাস ≈ 3.1326</text>
</svg>
:::

অনুপাতটি $3$, $3.1058$, $3.1326, \ldots$ হয়ে ধীরে ধীরে $\pi$-এর দিকে এগোচ্ছে; $n=96$ হলে তা প্রায় $3.1410$।

::: formula প্রতিজ্ঞা ১
যেকোনো দুটি বৃত্তে নিজ নিজ পরিধি ও ব্যাসের অনুপাত সমান।
:::

::: fig চিত্র: সমকেন্দ্রিক দুই বৃত্তে অন্তর্লিখিত সুষম বহুভুজ $ABCD\ldots$ ও $abcd\ldots$ (অংশবিশেষ)
<svg viewBox="0 0 330 320" width="320" class="anim">
<circle cx="165" cy="160" r="130"/>
<circle cx="165" cy="160" r="84"/>
<circle cx="165" cy="160" r="2.5" class="dot"/>
<text x="151" y="166" class="lbl" text-anchor="middle">O</text>
<polygon points="165,160 277.6,225 295,160" stroke="none" class="fillA s4"/>
<polygon points="165,160 237.7,202 249,160" stroke="none" class="fillB s5"/>
<line x1="165" y1="160" x2="277.6" y2="225" pathLength="1" class="thin draw s1"/>
<line x1="165" y1="160" x2="295" y2="160" pathLength="1" class="thin draw s1"/>
<line x1="165" y1="160" x2="277.6" y2="95" pathLength="1" class="thin draw s1"/>
<line x1="165" y1="160" x2="230" y2="47.4" pathLength="1" class="thin draw s1"/>
<line x1="165" y1="160" x2="165" y2="30" pathLength="1" class="aux draw s1"/>
<circle cx="277.6" cy="225" r="2.5" class="dot s1"/>
<circle cx="237.7" cy="202" r="2.5" class="dot s1"/>
<text x="290.6" y="237.5" class="lbl s1" text-anchor="middle">A</text>
<text x="231.3" y="190.4" class="lbl s1" text-anchor="middle">a</text>
<circle cx="295" cy="160" r="2.5" class="dot s1"/>
<circle cx="249" cy="160" r="2.5" class="dot s1"/>
<text x="310" y="165" class="lbl s1" text-anchor="middle">B</text>
<text x="235.1" y="153.9" class="lbl s1" text-anchor="middle">b</text>
<circle cx="277.6" cy="95" r="2.5" class="dot s1"/>
<circle cx="237.7" cy="118" r="2.5" class="dot s1"/>
<text x="290.6" y="92.5" class="lbl s1" text-anchor="middle">C</text>
<text x="220.2" y="120.3" class="lbl s1" text-anchor="middle">c</text>
<circle cx="230" cy="47.4" r="2.5" class="dot s1"/>
<circle cx="207" cy="87.3" r="2.5" class="dot s1"/>
<text x="237.5" y="39.4" class="lbl s1" text-anchor="middle">D</text>
<text x="190.4" y="98.7" class="lbl s1" text-anchor="middle">d</text>
<line x1="277.6" y1="225" x2="295" y2="160" pathLength="1" class="sA thick draw s2"/>
<line x1="295" y1="160" x2="277.6" y2="95" pathLength="1" class="sA thick draw s2"/>
<line x1="277.6" y1="95" x2="230" y2="47.4" pathLength="1" class="sA thick draw s2"/>
<line x1="230" y1="47.4" x2="165" y2="30" pathLength="1" class="sA thick draw s2"/>
<line x1="237.7" y1="202" x2="249" y2="160" pathLength="1" class="hl thick draw s3"/>
<line x1="249" y1="160" x2="237.7" y2="118" pathLength="1" class="hl thick draw s3"/>
<line x1="237.7" y1="118" x2="207" y2="87.3" pathLength="1" class="hl thick draw s3"/>
<line x1="207" y1="87.3" x2="165" y2="76" pathLength="1" class="hl thick draw s3"/>
<text x="153" y="55" class="lbl tA s1" text-anchor="middle">R</text>
<text x="153" y="115" class="lbl tB s1" text-anchor="middle">r</text>
</svg>
:::

**বিশেষ নির্বচন:** ধরি, বৃত্ত দুটি সমকেন্দ্রিক এবং উভয়ের কেন্দ্র $O$ (আলাদা জায়গায় থাকলেও একটিকে সরিয়ে কেন্দ্র মিলিয়ে নেওয়া যায়; তাতে পরিধি বা ব্যাস বদলায় না)। বড়ো বৃত্তের পরিধি $P$, ব্যাসার্ধ $R$; ছোটো বৃত্তের পরিধি $p$, ব্যাসার্ধ $r$। প্রমাণ করতে হবে, $\dfrac{P}{2R}=\dfrac{p}{2r}$।

**অঙ্কন:** বড়ো বৃত্তকে সমান $n$ ভাগে ভাগ করে ভাগবিন্দু $A, B, C, D, \ldots$ কে $O$-এর সাথে যোগ করি। এই ব্যাসার্ধগুলো ছোটো বৃত্তকেও $a, b, c, d, \ldots$ বিন্দুতে সমান $n$ ভাগে ভাগ করে। পাশাপাশি ভাগবিন্দুগুলো যোগ করলে দুই বৃত্তে $n$ বাহুর দুটি সুষম বহুভুজ $ABCD\ldots$ ও $abcd\ldots$ পাওয়া যায়। (বহুভুজ পেতে $n\geq 3$ লাগে।)

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OAB$ ও $\triangle Oab$-এ $\angle AOB=\angle aOb$ | একই কোণ (সাধারণ কোণ) |
| ২. $\angle OAB=\angle OBA=\angle Oab=\angle Oba$ | $OA=OB$, $Oa=Ob$, আর শীর্ষকোণ সমান বলে ভূমিসংলগ্ন কোণগুলোও সমান |
| ৩. $\triangle OAB\sim\triangle Oab$ | কোণগুলো পরস্পর সমান |
| ৪. $\dfrac{AB}{ab}=\dfrac{OA}{Oa}=\dfrac{R}{r}$ | সদৃশ ত্রিভুজের অনুরূপ বাহু সমানুপাতিক |
| ৫. $\dfrac{BC}{bc}=\dfrac{R}{r},\ \dfrac{CD}{cd}=\dfrac{R}{r},\ \ldots$ | একইভাবে, পরের ত্রিভুজ-জোড়াগুলো থেকে |
| ৬. $\dfrac{AB+BC+CD+\cdots}{ab+bc+cd+\cdots}=\dfrac{nR}{nr}=\dfrac{2R}{2r}$ | সমান অনুপাতের লবের যোগফল : হরের যোগফল একই অনুপাত |
| ৭. $n\to\infty$ হলে $AB+BC+\cdots\to P$ এবং $ab+bc+\cdots\to p$ | বাহুগুলো অত্যন্ত ছোটো হয়ে চাপের সাথে মিশে যায় |
| ৮. $\dfrac{P}{p}=\dfrac{2R}{2r}$ | ধাপ ৬ ও ৭ |
| ৯. $\therefore \dfrac{P}{2R}=\dfrac{p}{2r}$ | আড়গুণন করে সাজিয়ে; **(প্রমাণিত)** |

::: tip ধাপ ৬ কেন সত্য
$AB=\dfrac{R}{r}\,ab,\ BC=\dfrac{R}{r}\,bc,\ \ldots$ যোগ করলে $AB+BC+\cdots=\dfrac{R}{r}(ab+bc+\cdots)$। তাই যোগফল দুটির অনুপাতও $\dfrac{R}{r}$।
:::

### ধ্রুবক $\pi$ এবং পরিধির সূত্র

::: formula মন্তব্য: $\pi$ কী
সব বৃত্তে পরিধি ও ব্যাসের অনুপাত একই ধ্রুব সংখ্যা। এই সংখ্যার নাম $\pi$ (গ্রিক বর্ণ পাই):

$$\pi=\frac{\text{পরিধি}}{\text{ব্যাস}}=3.1415926535897932\ldots$$

$\pi$ অমূলদ, তাই এর দশমিক রূপ কখনো শেষ হয় না এবং কোনো অঙ্কগুচ্ছ একটানা ঘুরেও আসে না।
:::

::: tip মন্তব্য: "প্রায়" লিখতে ভুলো না
অন্য কিছু বলা না থাকলে চার দশমিক স্থান পর্যন্ত আসন্ন মান $\pi=3.1416$ নেবে। মানটি আসন্ন, কাজেই উত্তরও আসন্ন; তাই উত্তরের পাশে **(প্রায়)** লিখতেই হবে। উত্তর $\pi$ রেখেই দিলে (যেমন $\dfrac{\pi}{6}$) সেটি সঠিক মান, "প্রায়" লাগে না।
:::

::: formula অনুসিদ্ধান্ত ২
বৃত্তের ব্যাসার্ধ $r$ হলে, পরিধি $=2\pi r$।
:::

**প্রমাণ:** প্রতিজ্ঞা ১ থেকে $\dfrac{\text{পরিধি}}{\text{ব্যাস}}=\pi$। ব্যাস $=2r$, তাই

$$\text{পরিধি}=\pi\times\text{ব্যাস}=\pi\times 2r=2\pi r \qquad \text{(প্রমাণিত)}$$

::: example বাড়তি উদাহরণ ২
(ক) একটি বৃত্তের ব্যাসার্ধ $5$ সেমি। পরিধি কত? (খ) একটি বৃত্তের পরিধি $62.832$ সেমি হলে ব্যাসার্ধ কত?

::: sol
**(ক)** পরিধি $=2\pi r=2\times 3.1416\times 5=31.416$ সেমি (প্রায়)।

**(খ)** $2\pi r=62.832$, তাই

$$r=\frac{62.832}{2\times 3.1416}=\frac{62.832}{6.2832}=10$$

**উত্তর:** (ক) $31.416$ সেমি (প্রায়); (খ) $10$ সেমি (প্রায়)
:::
:::

### প্রতিজ্ঞা ২: কেন্দ্রস্থ কোণ চাপের সমানুপাতিক

::: concept পিৎজার টুকরো
একটি পিৎজা সমান টুকরো করে কাটা হয়েছে। এক টুকরোর কিনারা $s$, কোণ $\alpha$। পাশাপাশি দুই টুকরো নিলে কিনারা $2s$, কোণ $2\alpha$; তিন টুকরোয় $3s$ ও $3\alpha$। কিনারা যত গুণ, কোণও তত গুণ।
:::

::: formula প্রতিজ্ঞা ২
বৃত্তের কোনো চাপের উপর দণ্ডায়মান কেন্দ্রস্থ কোণ ঐ চাপের সমানুপাতিক। $O$ কেন্দ্রের বৃত্তে $BP$ চাপের উপর কেন্দ্রস্থ কোণ $\angle POB$ হলে

$$\angle POB \propto \text{চাপ } BP$$

কাজেই **একই বৃত্তের** যেকোনো দুটি চাপের জন্য, কোণ দুটির অনুপাত $=$ চাপ দুটির অনুপাত।
:::

::: fig চিত্র: চাপ $2$ গুণ, $3$ গুণ হলে কেন্দ্রস্থ কোণও $2$ গুণ, $3$ গুণ
<svg viewBox="0 0 330 250" width="300" class="anim">
<path d="M 165 130 L 260 130 A 95 95 0 0 0 242.8 75.5 Z" stroke="none" class="fillA s1"/>
<path d="M 165 130 L 242.8 75.5 A 95 95 0 0 0 197.5 40.7 Z" stroke="none" class="fillB s3"/>
<path d="M 165 130 L 197.5 40.7 A 95 95 0 0 0 140.4 38.2 Z" stroke="none" class="fillC s4"/>
<circle cx="165" cy="130" r="95"/>
<circle cx="165" cy="130" r="2.5" class="dot"/>
<text x="152" y="145" class="lbl" text-anchor="middle">O</text>
<line x1="165" y1="130" x2="260" y2="130" pathLength="1" class="draw s1"/>
<line x1="165" y1="130" x2="242.8" y2="75.5" pathLength="1" class="draw s1"/>
<line x1="165" y1="130" x2="197.5" y2="40.7" pathLength="1" class="draw s3"/>
<line x1="165" y1="130" x2="140.4" y2="38.2" pathLength="1" class="draw s4"/>
<path d="M 260 130 A 95 95 0 0 0 242.8 75.5" pathLength="1" class="sA thick draw s2"/>
<text x="270.2" y="102.8" class="lbl s2" text-anchor="middle">s</text>
<text x="210.9" y="121" class="lbl s2" text-anchor="middle">α</text>
<path d="M 242.8 75.5 A 95 95 0 0 0 197.5 40.7" pathLength="1" class="sB thick draw s3"/>
<text x="232.7" y="48.3" class="lbl s3" text-anchor="middle">s</text>
<text x="194.6" y="97.2" class="lbl s3" text-anchor="middle">α</text>
<path d="M 197.5 40.7 A 95 95 0 0 0 140.4 38.2" pathLength="1" class="sC thick draw s4"/>
<text x="170.8" y="25.2" class="lbl s4" text-anchor="middle">s</text>
<text x="167.5" y="87.1" class="lbl s4" text-anchor="middle">α</text>
<text x="275" y="135" class="lbl s1" text-anchor="middle">B</text>
<text x="255.1" y="71.9" class="lbl s1" text-anchor="middle">P</text>
<text x="69.7" y="80" class="lbl" text-anchor="middle">A</text>
<text x="94.3" y="219.3" class="lbl" text-anchor="middle">C</text>
</svg>
:::

পাঠ্যবইয়ে এই প্রতিজ্ঞার প্রমাণ দেওয়া হয়নি; পরের প্রতিজ্ঞাগুলোতে একে ব্যবহার করা হয়।

::: example বাড়তি উদাহরণ ৩
একটি বৃত্তে $4$ সেমি চাপ কেন্দ্রে $30^\circ$ কোণ তৈরি করে। একই বৃত্তে $10$ সেমি চাপ কেন্দ্রে কত কোণ তৈরি করবে?

::: sol
ধরি, নির্ণেয় কোণ $x^\circ$। প্রতিজ্ঞা ২ অনুসারে

$$\begin{aligned}
\frac{x}{30} &= \frac{10}{4} \\[9pt]
x &= 30\times\frac{10}{4} = 75
\end{aligned}$$

**উত্তর:** $75^\circ$
:::
:::
