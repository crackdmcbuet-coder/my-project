### উড়োজাহাজ ও বিল্ডিং: একই চিত্রে দুই কোণ

::: fig চিত্র: উড়োজাহাজ থেকে বিল্ডিংয়ের ছাদের কোনার অবনতি কোণ; ভূমির বিন্দু থেকে একই কোনার উন্নতি কোণ
<svg viewBox="0 0 430 290" width="390" class="anim">
<ellipse cx="108" cy="42" rx="38" ry="8" class="fillA sA"/>
<polygon points="74,38 62,20 74,20 90,35" class="fillA sA"/>
<polygon points="102,36 90,16 100,16 122,36" class="fillA sA"/>
<text x="160" y="36" class="bn">উড়োজাহাজ</text>
<rect x="230" y="150" width="110" height="100" class="fillB sB"/>
<rect x="246" y="166" width="16" height="18" class="thin fillW"/>
<rect x="276" y="166" width="16" height="18" class="thin fillW"/>
<rect x="306" y="166" width="16" height="18" class="thin fillW"/>
<rect x="246" y="204" width="16" height="18" class="thin fillW"/>
<rect x="276" y="204" width="16" height="18" class="thin fillW"/>
<rect x="306" y="204" width="16" height="18" class="thin fillW"/>
<text x="350" y="205" class="bn">বিল্ডিং</text>
<line x1="40" y1="250" x2="400" y2="250" class="thick"/>
<text x="180" y="272" class="bn" text-anchor="middle">ভূমি</text>
<line x1="110" y1="50" x2="290" y2="50" class="dash s1"/>
<line x1="110" y1="50" x2="230" y2="150" pathLength="1" class="aux draw s2"/>
<path d="M 142.3 76.9 A 42 42 0 0 0 152 50" pathLength="1" class="aux thin draw s3"/>
<text x="162" y="74" class="bn tA s3">অবনতি কোণ</text>
<line x1="90" y1="250" x2="230" y2="150" pathLength="1" class="hl draw s4"/>
<path d="M 132 250 A 42 42 0 0 0 124.2 225.6" pathLength="1" class="arc draw s5"/>
<text x="140" y="240" class="bn tB s5">উন্নতি কোণ</text>
<circle cx="110" cy="50" r="2.5" class="dot"/>
<circle cx="90" cy="250" r="2.5" class="dot"/>
<circle cx="230" cy="150" r="2.5" class="dot"/>
</svg>
:::

- উড়োজাহাজ থেকে ছাদের কোনা **নিচে**। তাই উড়োজাহাজ দিয়ে যাওয়া ভূমির সমান্তরাল রেখা (ড্যাশ দেওয়া) ও দৃষ্টিরেখার মাঝের কোণটি **অবনতি কোণ**।
- ভূমির বিন্দুটি থেকে ঐ কোনা **উপরে**। তাই ভূমি ও দৃষ্টিরেখার মাঝের কোণটি **উন্নতি কোণ**।

এখানে দৃষ্টিরেখা দুটি আলাদা, তাই কোণ দুটি সমান হতেই হবে এমন নয়। কোণ দুটি সমান হয় তখন, যখন **একই দৃষ্টিরেখার** দুই প্রান্ত থেকে মাপা হয়।

::: concept তুমি আমাকে যত নিচে দেখো, আমি তোমাকে তত উপরে দেখি
ছাদে দাঁড়িয়ে তুমি মাঠের বন্ধুর দিকে তাকালে, বন্ধুও তোমার দিকে তাকাল। দুজনের দৃষ্টি একই রেখা বরাবর। ছাদ থেকে টানা ভূমির সমান্তরাল রেখা আর মাটি পরস্পর সমান্তরাল। তাই দৃষ্টিরেখাটি এই রেখা ও মাটি, দুটির সাথে সমান কোণ করে।
:::

::: formula অবনতি কোণ = উন্নতি কোণ
$A$ থেকে ভূমির $C$ বিন্দুর অবনতি কোণ, $C$ থেকে $A$ বিন্দুর উন্নতি কোণের সমান:
$$\angle EAC=\angle ACB$$
যেখানে $AE$ ভূমির সমান্তরাল এবং $E$ ও $C$, $AB$ এর একই পাশে।
:::

::: fig চিত্র: $AE\parallel CB$ এবং $AC$ ছেদক; $\angle EAC$ ও $\angle ACB$ একান্তর কোণ
<svg viewBox="0 0 370 270" width="340" class="anim">
<line x1="45" y1="220" x2="335" y2="220" class="thick"/>
<line x1="300" y1="220" x2="300" y2="50" class="thick"/>
<path d="M288 220 v-12 h12" class="thin"/>
<text x="300" y="38" class="lbl" text-anchor="middle">A</text>
<text x="300" y="240" class="lbl" text-anchor="middle">B</text>
<text x="70" y="240" class="lbl" text-anchor="middle">C</text>
<text x="185" y="242" class="bn" text-anchor="middle">ভূমি</text>
<line x1="300" y1="50" x2="60" y2="50" pathLength="1" class="aux draw s1"/>
<text x="48" y="55" class="lbl s1" text-anchor="middle">E</text>
<line x1="300" y1="50" x2="70" y2="220" pathLength="1" class="hl draw s2"/>
<path d="M 250 50 A 50 50 0 0 0 259.8 79.7" pathLength="1" class="arc draw s3"/>
<text x="238" y="72" class="lbl tB s3" text-anchor="middle">θ</text>
<text x="222" y="78" class="bn tB s3" text-anchor="end">অবনতি কোণ</text>
<path d="M 120 220 A 50 50 0 0 0 110.2 190.3" pathLength="1" class="arc draw s4"/>
<text x="132" y="206" class="lbl tB s4" text-anchor="middle">θ</text>
<text x="146" y="208" class="bn tB s4">উন্নতি কোণ</text>
</svg>
:::

**কেন সত্য:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AE\parallel CB$ | $AE$ কে ভূমির সমান্তরাল করে আঁকা হয়েছে |
| ২. $AC$ রেখা $AE$ ও $CB$ উভয়কে ছেদ করে | $AC$ দৃষ্টিরেখা, অর্থাৎ ছেদক |
| ৩. $\therefore \angle EAC=\angle ACB$ | সমান্তরাল রেখার একান্তর কোণ সমান |

::: steps অবনতি কোণ দেওয়া থাকলে যা করবে
1. **সমান্তরাল আঁকো:** উপরের বিন্দু $A$ দিয়ে ভূমির সমান্তরাল রেখা $AE$ টানো।
2. **কোণ বসাও:** $AE$ ও দৃষ্টিরেখা $AC$ এর মাঝে দেওয়া অবনতি কোণ লেখো।
3. **নিচে নামাও:** একান্তর কোণ বলে একই মান $\angle ACB$ তে বসাও।
4. **ত্রিভুজে কাজ করো:** এখন কোণটি সমকোণী $\triangle ABC$ এর ভেতরে, অনুপাত প্রয়োগ করা যাবে।
:::

::: warn
অবনতি কোণ $\angle EAC$ থাকে $\triangle ABC$ এর **বাইরে**। অনেকে মানটি ভুল করে ত্রিভুজের উপরের কোণ $\angle CAB$ তে বসায়। আসলে $\angle CAB=90^\circ-\angle EAC$; দুটি সমান হয় শুধু $45^\circ$ হলে।
:::

::: example অতিরিক্ত উদাহরণ: দেওয়ালের সাথে কোণ থেকে অবনতি কোণ
একটি দালানের ছাদের কিনার $A$, ঠিক নিচে ভূমিতে $B$। $A$ থেকে রাস্তার একটি গাড়ি $C$ এর দিকে দৃষ্টিরেখা দেওয়াল $AB$ এর সাথে $55^\circ$ কোণ করে। $A$ থেকে গাড়িটির অবনতি কোণ এবং গাড়ি থেকে $A$ এর উন্নতি কোণ কত?

::: sol
::: fig চিত্র: $\angle CAB=55^\circ$, $AE\parallel CB$
<svg viewBox="0 0 370 263" width="320" class="anim">
<line x1="35" y1="218" x2="335" y2="218" class="thick"/>
<line x1="300" y1="218" x2="300" y2="50" class="thick"/>
<path d="M288 218 v-12 h12" class="thin"/>
<line x1="300" y1="50" x2="60" y2="218"/>
<text x="300" y="38" class="lbl" text-anchor="middle">A</text>
<text x="300" y="238" class="lbl" text-anchor="middle">B</text>
<text x="60" y="238" class="lbl" text-anchor="middle">C</text>
<path d="M 272.1 69.5 A 34 34 0 0 0 300 84" pathLength="1" class="aux thin"/>
<text x="274" y="102" class="num tA" text-anchor="middle">55°</text>
<line x1="300" y1="50" x2="60" y2="50" class="dash s1"/>
<text x="48" y="55" class="lbl s1" text-anchor="middle">E</text>
<path d="M 240 50 A 60 60 0 0 0 250.9 84.4" pathLength="1" class="arc draw s2"/>
<text x="222" y="74" class="num tB s2" text-anchor="middle">35°</text>
<path d="M 110 218 A 50 50 0 0 0 101 189.4" pathLength="1" class="arc draw s3"/>
<text x="126" y="206" class="num tB s3" text-anchor="middle">35°</text>
</svg>
:::

$A$ দিয়ে ভূমির সমান্তরাল $AE$ আঁকি। দেওয়াল $AB$ ভূমির উপর লম্ব, তাই $AE$ এর উপরও লম্ব। অর্থাৎ $\angle EAB=90^\circ$।

$$\begin{aligned}
\text{অবনতি কোণ } \angle EAC &= \angle EAB-\angle CAB \\
&= 90^\circ-55^\circ \\
&= 35^\circ
\end{aligned}$$

$AE\parallel CB$ বলে উন্নতি কোণ $\angle ACB=\angle EAC=35^\circ$ [একান্তর কোণ]।

**যাচাই:** $\triangle ABC$-এ $55^\circ+90^\circ+35^\circ=180^\circ$।

**উত্তর:** অবনতি কোণ $35^\circ$, উন্নতি কোণ $35^\circ$।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৮)
চিত্রটি চিহ্নিত করো এবং ভূ-রেখা, ঊর্ধ্বরেখা, উল্লম্বতল, উন্নতি কোণ ও অবনতি কোণ নির্দেশ করো।

::: fig প্রশ্নের চিত্র
<svg viewBox="0 0 230 190" width="170">
<line x1="180" y1="15" x2="180" y2="150"/>
<line x1="60" y1="85" x2="180" y2="85"/>
<line x1="180" y1="85" x2="115" y2="150"/>
<line x1="115" y1="150" x2="180" y2="150"/>
<path d="M169 150 v-11 h11" class="thin"/>
<text x="147" y="177" class="bn" text-anchor="middle">←ভূমি→</text>
</svg>
:::

::: sol
খাড়া রেখাটির মাথা $A$, ভূমির সাথে মিলনবিন্দু $C$; ভূমির অপর বিন্দু $D$; ভূমির সমান্তরাল রেখাটি $BE$, যা $AC$ এর উপরের $B$ বিন্দুতে মিলেছে।

::: fig চিত্র: চিহ্নিত করার পর
<svg viewBox="0 0 450 305" width="400" class="anim">
<polygon points="330,120 330,250 200,250" class="fillA s5"/>
<line x1="200" y1="250" x2="330" y2="250" pathLength="1" class="aux thick draw s1"/>
<text x="188" y="256" class="lbl s1" text-anchor="middle">D</text>
<text x="343" y="258" class="lbl s1" text-anchor="middle">C</text>
<text x="265" y="272" class="bn tA s1" text-anchor="middle">ভূ-রেখা DC</text>
<text x="265" y="294" class="bn" text-anchor="middle">←ভূমি→</text>
<line x1="330" y1="250" x2="330" y2="30" pathLength="1" class="hl thick draw s2"/>
<path d="M318 250 v-12 h12" class="thin s2"/>
<text x="330" y="20" class="lbl s2" text-anchor="middle">A</text>
<text x="343" y="125" class="lbl s2" text-anchor="middle">B</text>
<text x="342" y="75" class="bn tB s2">ঊর্ধ্বরেখা AC</text>
<line x1="330" y1="120" x2="100" y2="120" pathLength="1" class="sD draw s3"/>
<text x="88" y="125" class="lbl s3" text-anchor="middle">E</text>
<text x="205" y="108" class="bn tD s3" text-anchor="middle">BE, ভূ-রেখার সমান্তরাল</text>
<line x1="330" y1="120" x2="200" y2="250" pathLength="1" class="draw s4"/>
<text x="295" y="210" class="bn tA s5" text-anchor="middle">উল্লম্বতল</text>
<path d="M 290 120 A 40 40 0 0 0 301.7 148.3" pathLength="1" class="arc draw s6"/>
<text x="282" y="145" class="bn tB s6" text-anchor="end">অবনতি কোণ</text>
<path d="M 234 250 A 34 34 0 0 0 224 226" pathLength="1" class="arc draw s7"/>
<text x="239" y="243" class="bn tB s7">উন্নতি কোণ</text>
</svg>
:::

| যা চাওয়া হয়েছে | চিত্রে | কারণ |
|:---|:---|:---|
| ভূ-রেখা | $DC$ | ভূমিতলে অবস্থিত |
| ঊর্ধ্বরেখা | $AC$ | ভূমির উপর লম্ব, $\angle BCD=90^\circ$ |
| উল্লম্বতল | $BCD$ তল | পরস্পরচ্ছেদী $DC$ ও $AC$ দিয়ে নির্দিষ্ট |
| উন্নতি কোণ | $\angle BDC$ | $D$ থেকে $B$ উপরে, কোণটি $DC$ এর সাথে |
| অবনতি কোণ | $\angle EBD$ | $B$ থেকে $D$ নিচে, কোণটি $BE$ এর সাথে |

$BE\parallel DC$ বলে $\angle EBD=\angle BDC$ [একান্তর কোণ]।

(পাঠ্যবইয়ের চিত্রে কোনো অক্ষর নেই; তুমি অন্য অক্ষরও ব্যবহার করতে পারো।)
:::
:::

### বিশেষ দ্রষ্টব্য: মোটামুটি সঠিক চিত্র আঁকার কৌশল

এ অধ্যায়ের প্রতিটি সমস্যায় আগে চিত্র আঁকতে হয়। মাপ নিখুঁত না হলেও চলে, কিন্তু কোণ অনুযায়ী ভূমি ও লম্বের কোনটি বড়, তা ঠিক থাকা চাই।

::: fig চিত্র: কোণ বাড়লে ভূমির তুলনায় লম্ব বড় হয়
<svg viewBox="0 0 530 230" width="490" class="anim">
<polygon points="20,175 160,175 160,94.2" pathLength="1" class="fillA draw s1"/>
<path d="M150 175 v-10 h10" class="thin s1"/>
<path d="M 46 175 A 26 26 0 0 0 42.5 162" pathLength="1" class="arc draw s2"/>
<text x="65" y="170.4" class="num tB s2" text-anchor="middle">30°</text>
<text x="166" y="139.6" class="bn s2">লম্ব</text>
<text x="90" y="193" class="bn s2" text-anchor="middle">ভূমি</text>
<text x="90" y="218" class="bn b tA s2" text-anchor="middle">ভূমি &gt; লম্ব</text>
<polygon points="228,175 328,175 328,75" pathLength="1" class="fillC draw s3"/>
<path d="M318 175 v-10 h10" class="thin s3"/>
<path d="M 254 175 A 26 26 0 0 0 246.4 156.6" pathLength="1" class="arc draw s4"/>
<text x="266.8" y="163.9" class="num tB s4" text-anchor="middle">45°</text>
<text x="334" y="130" class="bn s4">লম্ব</text>
<text x="278" y="193" class="bn s4" text-anchor="middle">ভূমি</text>
<text x="278" y="218" class="bn b tA s4" text-anchor="middle">ভূমি = লম্ব</text>
<polygon points="400,175 475,175 475,45.1" pathLength="1" class="fillB draw s5"/>
<path d="M465 175 v-10 h10" class="thin s5"/>
<path d="M 426 175 A 26 26 0 0 0 413 152.5" pathLength="1" class="arc draw s6"/>
<text x="436.4" y="159" class="num tB s6" text-anchor="middle">60°</text>
<text x="481" y="115" class="bn s6">লম্ব</text>
<text x="437.5" y="193" class="bn s6" text-anchor="middle">ভূমি</text>
<text x="437.5" y="218" class="bn b tA s6" text-anchor="middle">ভূমি &lt; লম্ব</text>
</svg>
:::

::: formula চিত্র আঁকার নিয়ম
ভূমির সাথে অতিভুজের কোণ

- $30^\circ$ হলে ভূমি $>$ লম্ব
- $45^\circ$ হলে ভূমি $=$ লম্ব
- $60^\circ$ হলে ভূমি $<$ লম্ব
:::

**কেন এমন হয়:** $\tan\theta=\dfrac{\text{লম্ব}}{\text{ভূমি}}$, অর্থাৎ লম্ব $=$ ভূমি $\times\tan\theta$। ভূমি $10$ একক ধরলে—

| কোণ | $\tan\theta$ | লম্ব $=10\tan\theta$ | তুলনা |
|---|---|---|---|
| $30^\circ$ | $\dfrac{1}{\sqrt3}\approx0.577$ | $\approx5.77$ | ভূমি $>$ লম্ব |
| $45^\circ$ | $1$ | $10$ | ভূমি $=$ লম্ব |
| $60^\circ$ | $\sqrt3\approx1.732$ | $\approx17.32$ | ভূমি $<$ লম্ব |

::: steps কথার সমস্যা থেকে চিত্র
1. **ভূমি টানো:** একটি শোয়ানো রেখা আঁকো, এটি ভূ-রেখা।
2. **খাড়া বস্তু বসাও:** গাছ, টাওয়ার বা দেওয়াল ভূমির উপর লম্ব করে আঁকো এবং সমকোণ চিহ্ন দাও।
3. **দৃষ্টিরেখা টানো:** পর্যবেক্ষণ বিন্দু থেকে শীর্ষ পর্যন্ত যোগ করো। $30^\circ, 45^\circ, 60^\circ$ অনুযায়ী ভূমি ও লম্বের কোনটি বড় হবে, তা ঠিক রাখো।
4. **কোণ চিহ্নিত করো:** উন্নতি কোণ ভূমিতে বসাও। অবনতি কোণ হলে আগে উপরে সমান্তরাল রেখা আঁকো।
5. **মাপ লেখো:** জানা মান বসাও, অজানাটি $h$ বা $x$ ধরো।
:::

::: example অতিরিক্ত উদাহরণ: চিত্রের নিয়ম দিয়ে ভুল উত্তর ধরা
একটি খুঁটির পাদদেশ থেকে $15$ মিটার দূরের ভূতলস্থ বিন্দুতে খুঁটির শীর্ষের উন্নতি কোণ $60^\circ$। রিমি খুঁটির উচ্চতা পেল $\dfrac{15}{\sqrt3}\approx8.66$ মিটার, আর তপু পেল $15\sqrt3\approx25.98$ মিটার। কার উত্তর সঠিক?

::: sol
এখানে ভূমি $=15$ মিটার, লম্ব $=$ খুঁটির উচ্চতা। কোণ $60^\circ$, তাই ভূমি $<$ লম্ব হতে হবে; অর্থাৎ উচ্চতা $15$ মিটারের বেশি। রিমির $8.66$ মিটার তাই চিত্র দেখেই বাদ যায়।

তপুর উত্তর যাচাই করি। উচ্চতা $h$ মিটার হলে
$$\begin{aligned}
\tan60^\circ &= \frac{h}{15} \\
\sqrt3 &= \frac{h}{15} \\
h &= 15\sqrt3\approx25.98
\end{aligned}$$

**উত্তর:** তপুর উত্তর সঠিক, উচ্চতা $15\sqrt3\approx25.98$ মিটার।
:::
:::

::: example অতিরিক্ত উদাহরণ: দুই বাহু দেখে উন্নতি কোণ
একটি গাছের উচ্চতা ও তার পাদদেশ থেকে একটি ভূতলস্থ বিন্দুর দূরত্ব দেওয়া আছে। বিন্দুটিতে গাছের শীর্ষের উন্নতি কোণ কত? (ক) উচ্চতা $12$ মি., দূরত্ব $12$ মি. (খ) উচ্চতা $12$ মি., দূরত্ব $12\sqrt3$ মি.

::: sol
উন্নতি কোণ $\theta$ হলে $\tan\theta=\dfrac{\text{উচ্চতা}}{\text{দূরত্ব}}$।

**(ক)** ভূমি $=$ লম্ব, তাই কোণটি $45^\circ$ হওয়ার কথা। যাচাই: $\tan\theta=\dfrac{12}{12}=1=\tan45^\circ$, সুতরাং $\theta=45^\circ$।

**(খ)** $12\sqrt3>12$, অর্থাৎ ভূমি $>$ লম্ব, তাই কোণটি $45^\circ$ এর ছোট। $\tan\theta=\dfrac{12}{12\sqrt3}=\dfrac{1}{\sqrt3}=\tan30^\circ$, সুতরাং $\theta=30^\circ$।

**উত্তর:** (ক) $45^\circ$; (খ) $30^\circ$।
:::
:::

### হাতে-কলমে উন্নতি কোণ মাপা

চাঁদা, সুতা আর একটি ছোট ভার (যেমন নাট) দিয়ে নিজেই কোণ মাপার যন্ত্র বানানো যায়।

::: steps চাঁদা দিয়ে উচ্চতা মাপা
1. **যন্ত্র বানাও:** চাঁদার কেন্দ্রে সুতা বেঁধে নিচে ভার ঝোলাও। সুতাটি সবসময় ঊর্ধ্বরেখা দেখাবে।
2. **তাকাও:** চাঁদার সোজা ধার বরাবর গাছের মাথা দেখো; বন্ধু সুতার পাঠ নিক।
3. **কোণ বের করো:** সুতা $90^\circ$ দাগ থেকে যত ডিগ্রি সরেছে, সেটিই উন্নতি কোণ। পাঠ $60^\circ$ হলে $\theta=90^\circ-60^\circ=30^\circ$; চাঁদার অন্য স্কেলে ঐ একই পাঠ $120^\circ$, তখন $\theta=120^\circ-90^\circ=30^\circ$।
4. **দূরত্ব মাপো:** তোমার পা থেকে গাছের গোড়া পর্যন্ত ফিতা দিয়ে মাপো।
5. **হিসাব করো:** উচ্চতা $=$ দূরত্ব $\times\tan\theta\,+$ মাটি থেকে তোমার চোখের উচ্চতা।
:::

::: fig চিত্র: চাঁদার সোজা ধার চূড়ার দিকে; সুতা ও $90^\circ$ দাগের মাঝের কোণই উন্নতি কোণ $\theta$
<svg viewBox="0 0 450 260" width="350" class="anim">
<path d="M 110.7 135 A 80 80 0 0 0 249.3 55 Z" class="fillA sA"/>
<line x1="110.7" y1="135" x2="327.2" y2="10" class="hl s1"/>
<text x="333.2" y="18" class="bn tB s1">চূড়ার দিকে</text>
<text x="102.7" y="147" class="bn s1" text-anchor="end">চোখ</text>
<line x1="180" y1="95" x2="220" y2="164.3" class="dash"/>
<text x="231" y="182.4" class="num" text-anchor="middle">90°</text>
<line x1="180" y1="95" x2="180" y2="215" class="thick s2"/>
<circle cx="180" cy="222" r="8" class="fillB sB s2"/>
<text x="170" y="210" class="bn s2" text-anchor="end">ওলন সুতা</text>
<line x1="180" y1="95" x2="330" y2="95" class="dash s3"/>
<text x="336" y="100" class="bn s3">ভূমির সমান্তরাল</text>
<path d="M 276 95 A 96 96 0 0 0 263.1 47" pathLength="1" class="arc draw s4"/>
<text x="288" y="75" class="lbl tB s4" text-anchor="middle">θ</text>
<path d="M 180 141 A 46 46 0 0 0 203 134.8" pathLength="1" class="arc draw s4"/>
<text x="196" y="156" class="lbl tB s4" text-anchor="middle">θ</text>
</svg>
:::

**কেন সুতার সরণই উন্নতি কোণ:** চাঁদার $90^\circ$ দাগ দৃষ্টিরেখার উপর লম্ব, আর সুতা ভূমির সমান্তরাল রেখার উপর লম্ব। দৃষ্টিরেখা সমান্তরাল রেখা থেকে $\theta$ কোণ ঘুরলে তার লম্বটিও সুতা থেকে ঠিক $\theta$ কোণ ঘোরে।

::: tip
যেখানে দাঁড়ালে উন্নতি কোণ ঠিক $45^\circ$ হয়, সেখান থেকে মাপলে $\tan$ এর মান লাগে না। গাছের গোড়া $10$ মিটার দূরে আর চোখের উচ্চতা $1.5$ মিটার হলে গাছের উচ্চতা $10+1.5=11.5$ মিটার।
:::

::: warn
সূর্যের দিকে সরাসরি তাকিয়ে কখনো কোণ মাপবে না, চোখের স্থায়ী ক্ষতি হতে পারে। সূর্যের উন্নতি কোণ খুঁটি ও তার ছায়ার দৈর্ঘ্য মেপে বের করা যায়।
:::
