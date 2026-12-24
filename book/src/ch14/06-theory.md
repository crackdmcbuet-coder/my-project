## ১৪.৫ নির্দিষ্ট অনুপাতে রেখাংশের বিভক্তিকরণ (সম্পাদ্য ১২)

উপপাদ্য ২৮ বলে, ত্রিভুজের এক বাহুর সমান্তরাল রেখা অপর দুই বাহুকে সমান অনুপাতে ভাগ করে। এই একটি কথা কাজে লাগিয়েই স্কেলে হিসাব না করে যেকোনো রেখাংশকে ইচ্ছামতো অনুপাতে ভাগ করা যায়।

### অন্তর্বিভক্ত মানে কী

::: concept একটি কাঠি, পাঁচটি সমান ভাগ
একটি কাঠি $AB$-কে সমান $5$ ভাগে দাগ দাও। $A$ থেকে $3$ ভাগ পেরিয়ে যে দাগ, তার নাম দাও $X$। তাহলে $X$-এর এক পাশে $3$ ভাগ, অন্য পাশে $2$ ভাগ, অর্থাৎ $AX:XB=3:2$। $X$ বিন্দুটি $A$ ও $B$-এর **মাঝখানে কোথাও** আছে বলে বলা হয়, $AB$ রেখাংশ $X$ বিন্দুতে $3:2$ অনুপাতে **অন্তর্বিভক্ত** হয়েছে।

$A$ থেকে $2$ ভাগ পেরিয়ে দাগ দিলে অনুপাত হয় $2:3$, আর বিন্দুটিও বদলে যায়।
:::

::: fig চিত্র: একই রেখাংশ $AB$, উপরে $AX:XB=3:2$ এবং নিচে $AX:XB=2:3$
<svg viewBox="0 0 440 155" width="420" class="anim">
<line x1="40.0" y1="45.0" x2="340.0" y2="45.0" pathLength="1" class="s1 draw"/>
<line x1="40.0" y1="40.0" x2="40.0" y2="50.0" class="thin s1"/>
<line x1="100.0" y1="40.0" x2="100.0" y2="50.0" class="thin s1"/>
<line x1="160.0" y1="40.0" x2="160.0" y2="50.0" class="thin s1"/>
<line x1="220.0" y1="40.0" x2="220.0" y2="50.0" class="thin s1"/>
<line x1="280.0" y1="40.0" x2="280.0" y2="50.0" class="thin s1"/>
<line x1="340.0" y1="40.0" x2="340.0" y2="50.0" class="thin s1"/>
<line x1="40.0" y1="45.0" x2="220.0" y2="45.0" pathLength="1" class="draw thick sA s2"/>
<line x1="220.0" y1="45.0" x2="340.0" y2="45.0" pathLength="1" class="draw thick sB s2"/>
<circle cx="220.0" cy="45.0" r="2.5" class="dot s2"/>
<text x="40.0" y="67.0" class="lbl s1" text-anchor="middle">A</text>
<text x="340.0" y="67.0" class="lbl s1" text-anchor="middle">B</text>
<text x="220.0" y="67.0" class="lbl s2" text-anchor="middle">X</text>
<text x="130.0" y="33.0" class="bn tA s2" text-anchor="middle">3 ভাগ</text>
<text x="280.0" y="33.0" class="bn tB s2" text-anchor="middle">2 ভাগ</text>
<text x="400.0" y="50.0" class="num s2" text-anchor="middle">3 : 2</text>
<line x1="40.0" y1="120.0" x2="340.0" y2="120.0" pathLength="1" class="s3 draw"/>
<line x1="40.0" y1="115.0" x2="40.0" y2="125.0" class="thin s3"/>
<line x1="100.0" y1="115.0" x2="100.0" y2="125.0" class="thin s3"/>
<line x1="160.0" y1="115.0" x2="160.0" y2="125.0" class="thin s3"/>
<line x1="220.0" y1="115.0" x2="220.0" y2="125.0" class="thin s3"/>
<line x1="280.0" y1="115.0" x2="280.0" y2="125.0" class="thin s3"/>
<line x1="340.0" y1="115.0" x2="340.0" y2="125.0" class="thin s3"/>
<line x1="40.0" y1="120.0" x2="160.0" y2="120.0" pathLength="1" class="draw thick sA s4"/>
<line x1="160.0" y1="120.0" x2="340.0" y2="120.0" pathLength="1" class="draw thick sB s4"/>
<circle cx="160.0" cy="120.0" r="2.5" class="dot s4"/>
<text x="40.0" y="142.0" class="lbl s3" text-anchor="middle">A</text>
<text x="340.0" y="142.0" class="lbl s3" text-anchor="middle">B</text>
<text x="160.0" y="142.0" class="lbl s4" text-anchor="middle">X</text>
<text x="100.0" y="108.0" class="bn tA s4" text-anchor="middle">2 ভাগ</text>
<text x="250.0" y="108.0" class="bn tB s4" text-anchor="middle">3 ভাগ</text>
<text x="400.0" y="125.0" class="num s4" text-anchor="middle">2 : 3</text>
</svg>
:::

::: formula অন্তর্বিভক্তির সংজ্ঞা ও দৈর্ঘ্যের সূত্র
$A$ ও $B$ সমতলের দুইটি ভিন্ন বিন্দু এবং $m$ ও $n$ যেকোনো স্বাভাবিক সংখ্যা হলে, $A$ ও $B$-এর অন্তর্বর্তী **একটি এবং কেবল একটি** বিন্দু $X$ আছে যেন
$$AX:XB=m:n$$
তখন বলা হয়, $AB$ রেখাংশ $X$ বিন্দুতে $m:n$ অনুপাতে **অন্তর্বিভক্ত**। এ অবস্থায়
$$AX=\frac{m}{m+n}\times AB, \qquad XB=\frac{n}{m+n}\times AB$$
:::

**সূত্রটি কেন সত্য:** $AX:XB=m:n$ বলে ধরা যায় $AX=mk$ এবং $XB=nk$। $X$ বিন্দুটি $A$ ও $B$-এর মাঝে, তাই
$$\begin{aligned}
AB &= AX+XB = mk+nk=(m+n)k \\
\therefore\ k &= \frac{AB}{m+n} \\[3pt]
\therefore\ AX &= mk=\frac{m}{m+n}\times AB, \quad XB=nk=\frac{n}{m+n}\times AB
\end{aligned}$$
$AX$-এর দৈর্ঘ্য একটিই নির্দিষ্ট মান পায়। তাই $A$ থেকে $B$-এর দিকে ওই দূরত্বে বিন্দুও একটিই। এ কারণেই $X$ **অনন্য**।

::: cards বিন্দুটি কোন দিকে পড়বে
- **$m=n$**
  $AX=XB$, তাই $X$ হলো $AB$-এর মধ্যবিন্দু।
- **$m>n$**
  $AX>XB$, তাই $X$ থাকে $B$-এর কাছে।
- **$m<n$**
  $AX<XB$, তাই $X$ থাকে $A$-এর কাছে।
:::

::: example হিসাব করে দৈর্ঘ্য বের করা
(ক) $AB=12$ সেমি রেখাংশ $X$ বিন্দুতে $5:3$ অনুপাতে অন্তর্বিভক্ত। $AX$ ও $XB$ কত?

(খ) $AB$ রেখাংশ $X$ বিন্দুতে $3:5$ অনুপাতে অন্তর্বিভক্ত এবং $AX=4.5$ সেমি। $AB$ কত?

::: sol
**(ক)** $m=5$, $n=3$, তাই $m+n=8$।
$$\begin{aligned}
AX &= \frac58\times 12=7.5 \text{ সেমি} \\[3pt]
XB &= \frac38\times 12=4.5 \text{ সেমি}
\end{aligned}$$
যাচাই: $7.5+4.5=12$ এবং $7.5:4.5=5:3$।

**(খ)** $AX=\dfrac{3}{3+5}\times AB$, অর্থাৎ
$$\begin{aligned}
4.5 &= \frac38\times AB \\[3pt]
\therefore\ AB &= 4.5\times\frac83=12 \text{ সেমি}
\end{aligned}$$

**উত্তর:** (ক) $AX=7.5$ সেমি, $XB=4.5$ সেমি; (খ) $AB=12$ সেমি
:::
:::

::: warn
$AX:XB=3:2$ মানে $AX$ পুরো $AB$-এর $\dfrac32$ বা $\dfrac23$ নয়। পুরো রেখাংশে মোট ভাগ $3+2=5$টি, তাই $AX=\dfrac35\,AB$। অনুপাতের ক্রমও মেনে চলো: প্রথম সংখ্যাটি $A$ বিন্দুর দিকের অংশের।
:::

### সম্পাদ্য ১২: রেখাংশকে নির্দিষ্ট অনুপাতে অন্তর্বিভক্ত করা

::: concept মূল বুদ্ধি: ভাগটা অন্য রেখায় করো
$AB$-এর দৈর্ঘ্যকে $m+n$ দিয়ে ভাগ করলে অনেক সময় এমন দশমিক আসে, যা স্কেলে ঠিকমতো মাপা যায় না (যেমন $10\div 3=3.33\ldots$)। তাই $A$ থেকে আরেকটি রশ্মি টেনে **সেখানে** সহজ মাপে $m$ ও $n$ কেটে নাও। এরপর সমান্তরাল রেখা টেনে সেই অনুপাতটি $AB$-এর উপর নামিয়ে আনো।
:::

::: formula সম্পাদ্য ১২
কোনো রেখাংশকে একটি নির্দিষ্ট অনুপাতে অন্তর্বিভক্ত করতে হবে।
:::

::: steps এক নজরে অঙ্কনের ধাপ
1. **রশ্মি টানো:** $A$ বিন্দুতে যেকোনো কোণ করে $AX$ রশ্মি আঁকো।
2. **অনুপাত কাটো:** $AX$ থেকে পরপর $AE=m$ ও $EC=n$ কাটো।
3. **শেষ মাথা জোড়ো:** $C$ ও $B$ যোগ করো।
4. **সমান্তরাল টানো:** $E$ দিয়ে $CB$-এর সমান্তরাল রেখা আঁকো।
5. **বিন্দু পাও:** রেখাটি $AB$-কে যেখানে কাটে, সেটিই $D$।
:::

::: fig চিত্র: সম্পাদ্য ১২, $AB$ রেখাংশ $D$ বিন্দুতে $m:n$ অনুপাতে অন্তর্বিভক্ত
<svg viewBox="0 0 400 245" width="380" class="anim">
<line x1="40.0" y1="210.0" x2="365.0" y2="210.0" pathLength="1" class="draw s1"/>
<text x="30.0" y="226.0" class="lbl s1" text-anchor="middle">A</text>
<text x="344.0" y="230.0" class="lbl s1" text-anchor="middle">B</text>
<line x1="40.0" y1="210.0" x2="307.1" y2="43.1" class="arrow s2"/>
<text x="319.1" y="43.1" class="lbl s2" text-anchor="middle">X</text>
<circle cx="340.0" cy="210.0" r="2.5" class="dot s1"/>
<path d="M 173.7 141.9 A 150.0 150.0 0 0 0 159.8 119.7" pathLength="1" class="arc draw s3"/>
<path d="M 257.1 86.7 A 100.0 100.0 0 0 0 246.0 68.9" pathLength="1" class="arc draw s4"/>
<text x="161.2" y="118.5" class="lbl s3" text-anchor="middle">E</text>
<text x="246.0" y="65.5" class="lbl s4" text-anchor="middle">C</text>
<text x="94.6" y="161.3" class="lbl tA s3" text-anchor="middle">m</text>
<text x="200.6" y="95.0" class="lbl tB s4" text-anchor="middle">n</text>
<line x1="252.0" y1="77.5" x2="340.0" y2="210.0" pathLength="1" class="draw s5"/>
<path d="M 224.6 89.7 A 30.0 30.0 0 0 0 273.4 98.5" pathLength="1" class="arc draw s6"/>
<path d="M 139.8 142.7 A 30.0 30.0 0 0 0 188.6 151.5" pathLength="1" class="arc draw s7"/>
<path d="M 265.2 112.4 A 43.0 43.0 0 0 0 269.6 92.1" pathLength="1" class="arc draw s6"/>
<path d="M 180.4 165.4 A 43.0 43.0 0 0 0 184.8 145.1" pathLength="1" class="arc draw s8"/>
<line x1="167.2" y1="130.5" x2="220.0" y2="210.0" pathLength="1" class="draw hl s9"/>
<circle cx="220.0" cy="210.0" r="2.5" class="dot s9"/>
<text x="220.0" y="228.0" class="lbl s9" text-anchor="middle">D</text>
<line x1="40.0" y1="210.0" x2="220.0" y2="210.0" pathLength="1" class="draw thick sA s10"/>
<line x1="220.0" y1="210.0" x2="340.0" y2="210.0" pathLength="1" class="draw thick sB s10"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করো, $AB$ একটি রেখাংশ এবং $m:n$ একটি নির্দিষ্ট অনুপাত। $AB$ রেখাংশকে $m:n$ অনুপাতে অন্তর্বিভক্ত করতে হবে।

<div style="break-after:avoid">

**অঙ্কনের বিবরণ:**

</div>

1. $AB$ রেখাংশের $A$ বিন্দুতে যেকোনো কোণ $\angle BAX$ আঁকো।
2. সুবিধামতো একটি একক ধরে $AX$ রশ্মি থেকে $AE=m$ একক কেটে নাও। তারপর $EX$ থেকে $EC=n$ একক কাটো।
3. $B$, $C$ যোগ করো।
4. $C$-কে কেন্দ্র করে একটি বৃত্তচাপ আঁকো, যা $CA$ ও $CB$ উভয়কে ছেদ করে। একই ব্যাসার্ধ নিয়ে $E$-কে কেন্দ্র করে আরেকটি চাপ আঁকো।
5. প্রথম চাপটি যে দুই বিন্দুতে $CA$ ও $CB$-কে কেটেছে, কম্পাসে তাদের দূরত্ব নাও। দ্বিতীয় চাপ ও $EA$-এর ছেদবিন্দুকে কেন্দ্র করে ওই দূরত্বে দ্বিতীয় চাপটিকে কাটো, $B$ যে পাশে আছে সেই পাশে।
6. $E$ থেকে এই ছেদবিন্দু দিয়ে রেখা টানো। এতে $\angle AED=\angle ACB$ হয়, তাই $ED\parallel CB$। রেখাটি $AB$-কে $D$ বিন্দুতে ছেদ করে।

তাহলে $D$ বিন্দুতেই $AB$ রেখাংশ $m:n$ অনুপাতে অন্তর্বিভক্ত হলো।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AED=\angle ACB$ | অঙ্কন অনুসারে |
| ২. $\therefore ED\parallel CB$ | $AC$ ছেদকের অনুরূপ কোণ দুইটি সমান |
| ৩. $\triangle ABC$-এ $DE\parallel BC$ বলে $AD:DB=AE:EC$ | উপপাদ্য ২৮ |
| ৪. $AE=m$ একক, $EC=n$ একক, তাই $AE:EC=m:n$ | অঙ্কন অনুসারে |
| ৫. $\therefore AD:DB=m:n$ | ধাপ ৩ ও ৪ থেকে **(প্রমাণিত)** |

::: tip
- $\angle BAX$-এর মাপ বা এককের দৈর্ঘ্য যা-ই নাও, $D$ একই জায়গায় পড়বে। কোণটি $30^\circ$ থেকে $50^\circ$-এর মধ্যে রাখলে চিত্র পরিষ্কার হয়।
- $m:n=30:20$-এর মতো বড় সংখ্যা থাকলে আগে লঘিষ্ঠ করে $3:2$ বানাও।
- সেট-স্কোয়ার সরিয়েও $E$ দিয়ে সমান্তরাল রেখা টানা যায়। তবে পরীক্ষায় শুধু রুলার ও কম্পাস চাইলে কোণ অনুকরণের চাপগুলো দেখাবে।
:::

::: warn
- $B$ যোগ হবে **শেষ** বিন্দু $C$-এর সাথে, $E$-এর সাথে নয়। $E$ দিয়ে টানতে হয় সমান্তরাল রেখাটি।
- $n$ মাপবে $E$ থেকে, $A$ থেকে নয়। $AC=n$ নিলে অনুপাত ভুল হয়ে যায়।
:::

### বিকল্প পদ্ধতি

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৭৬)
বিকল্প পদ্ধতিতে কোনো রেখাংশকে নির্দিষ্ট অনুপাতে অন্তর্বিভক্ত করো।

::: sol
এবার এক রশ্মির বদলে $AB$-এর দুই প্রান্তে, **বিপরীত দুই পাশে**, দুইটি সমান্তরাল রশ্মি নেব। চিত্রে $m=3$, $n=2$ দেখানো হয়েছে।

::: fig চিত্র: বিপরীত দিকের সমান্তরাল রশ্মি দিয়ে $AB$-কে $m:n$ অনুপাতে ভাগ
<svg viewBox="0 0 380 250" width="360" class="anim">
<line x1="50.0" y1="130.0" x2="330.0" y2="130.0" pathLength="1" class="draw s1"/>
<text x="38.0" y="136.0" class="lbl s1" text-anchor="middle">A</text>
<text x="342.0" y="136.0" class="lbl s1" text-anchor="middle">B</text>
<line x1="50.0" y1="130.0" x2="184.1" y2="17.5" class="arrow s2"/>
<text x="196.1" y="19.5" class="lbl s2" text-anchor="middle">P</text>
<path d="M 74.0 130.0 A 24.0 24.0 0 0 0 68.4 114.6" pathLength="1" class="arc draw s2"/>
<line x1="330.0" y1="130.0" x2="226.6" y2="216.8" class="arrow s3"/>
<text x="216.6" y="224.8" class="lbl s3" text-anchor="middle">Q</text>
<path d="M 306.0 130.0 A 24.0 24.0 0 0 0 311.6 145.4" pathLength="1" class="arc draw s3"/>
<path d="M 82.9 111.0 A 38.0 38.0 0 0 0 74.4 100.9" pathLength="1" class="arc draw s4"/>
<path d="M 112.0 86.6 A 38.0 38.0 0 0 0 103.5 76.5" pathLength="1" class="arc draw s4"/>
<path d="M 141.1 62.1 A 38.0 38.0 0 0 0 132.6 52.0" pathLength="1" class="arc draw s4"/>
<path d="M 297.1 149.0 A 38.0 38.0 0 0 0 305.6 159.1" pathLength="1" class="arc draw s5"/>
<path d="M 268.0 173.4 A 38.0 38.0 0 0 0 276.5 183.5" pathLength="1" class="arc draw s5"/>
<line x1="50.0" y1="130.0" x2="137.3" y2="56.7" pathLength="1" class="draw thick sA s4"/>
<line x1="330.0" y1="130.0" x2="271.8" y2="178.9" pathLength="1" class="draw thick sB s5"/>
<text x="56.2" y="111.8" class="num small tA s4" text-anchor="middle">1</text>
<text x="85.3" y="87.4" class="num small tA s4" text-anchor="middle">2</text>
<text x="114.4" y="63.0" class="num small tA s4" text-anchor="middle">3</text>
<text x="323.8" y="156.2" class="num small tB s5" text-anchor="middle">1</text>
<text x="294.7" y="180.6" class="num small tB s5" text-anchor="middle">2</text>
<text x="131.3" y="43.7" class="lbl s4" text-anchor="middle">C</text>
<text x="279.8" y="197.9" class="lbl s5" text-anchor="middle">E</text>
<line x1="137.3" y1="56.7" x2="271.8" y2="178.9" pathLength="1" class="draw hl s6"/>
<circle cx="218.0" cy="130.0" r="2.5" class="dot s6"/>
<text x="228.0" y="121.0" class="lbl s6" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB$ রেখাংশকে $m:n$ অনুপাতে অন্তর্বিভক্ত করতে হবে।

<div style="break-after:avoid">

**অঙ্কনের বিবরণ:**

</div>

1. $AB$-এর $A$ বিন্দুতে যেকোনো সূক্ষ্মকোণ $\angle BAP$ আঁকো।
2. $AB$-এর যে পাশে $P$ আছে, তার বিপরীত পাশে $B$ বিন্দুতে $\angle ABQ=\angle BAP$ আঁকো।
3. কম্পাসে যেকোনো একটি দৈর্ঘ্য নাও। সেই দৈর্ঘ্যে $AP$ রশ্মিতে $A$ থেকে পরপর $m$টি সমান অংশ কাটো। শেষ দাগটি $C$।
4. কম্পাস না বদলে $BQ$ রশ্মিতে $B$ থেকে পরপর $n$টি সমান অংশ কাটো। শেষ দাগটি $E$।
5. $C$, $E$ যোগ করো। $C$ ও $E$ বিন্দু $AB$-এর বিপরীত দুই পাশে আছে, আর $AP\parallel BQ$ (একান্তর কোণ সমান)। তাই $CE$ রেখাংশ $AB$-কে তার ভেতরের কোনো বিন্দু $D$-তে ছেদ করে।

তাহলে $D$ বিন্দুতে $AB$ রেখাংশ $m:n$ অনুপাতে অন্তর্বিভক্ত হলো।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADC$ ও $\triangle BDE$-এ $\angle CAD=\angle EBD$ | অঙ্কন অনুসারে |
| ২. $\angle ADC=\angle BDE$ | বিপ্রতীপ কোণ |
| ৩. $\therefore \angle ACD=\angle BED$ | ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ |
| ৪. $\therefore \triangle ADC$ ও $\triangle BDE$ সদৃশকোণী, তাই $\dfrac{AD}{BD}=\dfrac{AC}{BE}$ | সদৃশকোণী ত্রিভুজের অনুরূপ বাহু সমানুপাতিক (উপপাদ্য ৩২) |
| ৫. $AC=m$ অংশ, $BE=n$ অংশ, তাই $\dfrac{AC}{BE}=\dfrac mn$ | অংশগুলো পরস্পর সমান |
| ৬. $\therefore AD:DB=m:n$ | ধাপ ৪ ও ৫ থেকে **(প্রমাণিত)** |
:::
:::

::: compare দুই পদ্ধতির তুলনা
| বিষয় | সম্পাদ্য ১২-এর পদ্ধতি | বিকল্প পদ্ধতি |
|---|---|---|
| রশ্মি | $A$ থেকে একটি | $A$ ও $B$ থেকে দুইটি, বিপরীত পাশে |
| মাপ কাটা | একই রশ্মিতে $m$, তারপর $n$ | $A$-এর রশ্মিতে $m$, $B$-এর রশ্মিতে $n$ |
| সমান কোণ আঁকা | $E$ বিন্দুতে, $\angle ACB$-এর সমান | $B$ বিন্দুতে, $\angle BAP$-এর সমান |
| প্রমাণের ভিত্তি | উপপাদ্য ২৮ | সদৃশকোণী ত্রিভুজ (উপপাদ্য ৩২) |
:::

### সংখ্যা দিয়ে প্রয়োগ

::: example উদাহরণ ১
$7$ সেমি দৈর্ঘ্যের একটি রেখাংশকে $3:2$ অনুপাতে অন্তর্বিভক্ত করো।

::: sol
::: fig চিত্র: $7$ সেমি রেখাংশ $AB$-কে $3:2$ অনুপাতে ভাগ
<svg viewBox="0 0 400 245" width="380" class="anim">
<line x1="40.0" y1="210.0" x2="365.0" y2="210.0" class="arrow s1"/>
<text x="375.0" y="215.0" class="lbl s1" text-anchor="middle">G</text>
<path d="M 319.9 217.8 A 280.0 280.0 0 0 0 319.9 202.2" pathLength="1" class="arc draw s1"/>
<text x="30.0" y="226.0" class="lbl s1" text-anchor="middle">A</text>
<text x="324.0" y="230.0" class="lbl s1" text-anchor="middle">B</text>
<line x1="40.0" y1="210.0" x2="250.3" y2="57.2" class="arrow s2"/>
<text x="262.3" y="57.2" class="lbl s2" text-anchor="middle">X</text>
<path d="M 142.9 148.2 A 120.0 120.0 0 0 0 130.6 131.3" pathLength="1" class="arc draw s3"/>
<path d="M 206.4 99.5 A 80.0 80.0 0 0 0 196.5 85.9" pathLength="1" class="arc draw s4"/>
<text x="131.1" y="127.5" class="lbl s3" text-anchor="middle">E</text>
<text x="195.8" y="80.4" class="lbl s4" text-anchor="middle">C</text>
<text x="79.5" y="165.7" class="num tA s3" text-anchor="end">3 সেমি</text>
<text x="160.4" y="107.0" class="num tB s4" text-anchor="end">2 সেমি</text>
<line x1="201.8" y1="92.4" x2="320.0" y2="210.0" pathLength="1" class="draw s5"/>
<path d="M 175.3 106.5 A 30.0 30.0 0 0 0 227.0 108.7" pathLength="1" class="arc draw s6"/>
<path d="M 110.6 153.5 A 30.0 30.0 0 0 0 162.3 155.7" pathLength="1" class="arc draw s7"/>
<path d="M 220.9 124.5 A 45.7 45.7 0 0 0 222.6 102.5" pathLength="1" class="arc draw s6"/>
<path d="M 156.1 171.5 A 45.7 45.7 0 0 0 157.9 149.5" pathLength="1" class="arc draw s8"/>
<line x1="137.1" y1="139.5" x2="208.0" y2="210.0" pathLength="1" class="draw hl s9"/>
<circle cx="208.0" cy="210.0" r="2.5" class="dot s9"/>
<text x="208.0" y="228.0" class="lbl s9" text-anchor="middle">D</text>
<text x="124.0" y="228.0" class="num tA s10" text-anchor="middle">4.2 সেমি</text>
<text x="264.0" y="228.0" class="num tB s10" text-anchor="middle">2.8 সেমি</text>
</svg>
:::

<div style="break-after:avoid">

**অঙ্কনের বিবরণ:**

</div>

1. যেকোনো রশ্মি $AG$ আঁকো। $AG$ থেকে $AB=7$ সেমি কেটে নাও।
2. $A$ বিন্দুতে যেকোনো কোণ $\angle BAX$ আঁকো।
3. $AX$ রশ্মি থেকে $AE=3$ সেমি এবং তারপর $EX$ থেকে $EC=2$ সেমি কাটো।
4. $B$, $C$ যোগ করো।
5. $E$ বিন্দুতে $\angle ACB$-এর সমান করে $\angle AED$ আঁকো। $ED$ রেখা $AB$-কে $D$ বিন্দুতে ছেদ করে।

তাহলে $AB$ রেখাংশ $D$ বিন্দুতে $3:2$ অনুপাতে অন্তর্বিভক্ত হলো।

**যুক্তি:** অনুরূপ কোণ $\angle AED=\angle ACB$, তাই $ED\parallel CB$। অতএব $AD:DB=AE:EC=3:2$।

**মেপে যাচাই:** দৈর্ঘ্যের সূত্র থেকে
$$\begin{aligned}
AD &= \frac{3}{3+2}\times 7=4.2 \text{ সেমি} \\[3pt]
DB &= \frac{2}{3+2}\times 7=2.8 \text{ সেমি}
\end{aligned}$$
$4.2+2.8=7$ এবং $4.2:2.8=3:2$। আঁকার পর স্কেলে মেপে এই মান দুটি পাও কি না দেখো।
:::
:::

### একই কৌশলে সদৃশ ত্রিভুজ আঁকা

::: concept ছোট করা মানে প্রতি বাহুকে একই গুণে কমানো
কোনো ছবিকে $60\%$ মাপে ছাপালে তার আকৃতি একই থাকে, শুধু প্রতিটি দৈর্ঘ্য $\dfrac{60}{100}=\dfrac35$ গুণ হয়। ত্রিভুজেও তাই। একটি বাহুকে সঠিকভাবে $\dfrac35$ গুণ করে নিয়ে তৃতীয় বাহুর সমান্তরাল রেখা টানলে বাকি দুই বাহু নিজে থেকেই $\dfrac35$ গুণ হয়ে যায়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৭৬)
একটি নির্দিষ্ট ত্রিভুজের সদৃশ একটি ত্রিভুজ আঁকো, যার বাহুগুলো মূল ত্রিভুজের বাহুগুলোর $\dfrac35$ গুণ।

::: sol
$BC'=\dfrac35\,BC$ চাই। অর্থাৎ $BC$-কে $C'$ বিন্দুতে $3:(5-3)=3:2$ অনুপাতে অন্তর্বিভক্ত করতে হবে।

::: fig চিত্র: $\triangle A'BC'$ এর প্রতিটি বাহু $\triangle ABC$ এর অনুরূপ বাহুর $\frac35$ গুণ
<svg viewBox="0 0 380 325" width="360" class="anim">
<polygon points="50.0,170.0 218.0,170.0 110.0,86.0" class="fillB s9"/>
<polygon points="150,30 50,170 330,170" pathLength="1" class="draw s1"/>
<text x="150.0" y="20.0" class="lbl s1" text-anchor="middle">A</text>
<text x="36.0" y="174.0" class="lbl s1" text-anchor="middle">B</text>
<text x="342.0" y="174.0" class="lbl s1" text-anchor="middle">C</text>
<line x1="50.0" y1="170.0" x2="257.8" y2="299.8" class="arrow s2"/>
<text x="269.8" y="307.8" class="lbl s2" text-anchor="middle">X</text>
<path d="M 79.7 196.8 A 40.0 40.0 0 0 0 87.1 185.0" pathLength="1" class="arc draw s3"/>
<text x="60.1" y="195.6" class="num small s3" text-anchor="middle">1</text>
<path d="M 113.6 218.0 A 40.0 40.0 0 0 0 121.0 206.2" pathLength="1" class="arc draw s3"/>
<text x="94.0" y="216.8" class="num small s3" text-anchor="middle">2</text>
<path d="M 147.6 239.2 A 40.0 40.0 0 0 0 154.9 227.4" pathLength="1" class="arc draw s3"/>
<text x="127.9" y="238.0" class="num small s3" text-anchor="middle">3</text>
<path d="M 181.5 260.4 A 40.0 40.0 0 0 0 188.9 248.6" pathLength="1" class="arc draw s3"/>
<text x="161.8" y="259.2" class="num small s3" text-anchor="middle">4</text>
<path d="M 215.4 281.6 A 40.0 40.0 0 0 0 222.8 269.8" pathLength="1" class="arc draw s3"/>
<text x="195.8" y="280.4" class="num small s3" text-anchor="middle">5</text>
<text x="141.8" y="264.6" class="lbl s3" text-anchor="middle">P</text>
<text x="213.6" y="298.0" class="lbl s3" text-anchor="middle">Q</text>
<line x1="219.6" y1="276.0" x2="330.0" y2="170.0" pathLength="1" class="draw s4"/>
<path d="M 237.4 263.1 A 22.0 22.0 0 0 0 199.5 267.0" pathLength="1" class="arc draw s5"/>
<path d="M 169.6 220.7 A 22.0 22.0 0 0 0 131.7 224.6" pathLength="1" class="arc draw s5"/>
<line x1="151.8" y1="233.6" x2="218.0" y2="170.0" pathLength="1" class="draw aux s6"/>
<circle cx="218.0" cy="170.0" r="2.5" class="dot s6"/>
<text x="228.0" y="187.0" class="lbl s6" text-anchor="middle">C′</text>
<path d="M 311.9 151.3 A 26.0 26.0 0 0 0 304.3 173.6" pathLength="1" class="arc draw s7"/>
<path d="M 199.9 151.3 A 26.0 26.0 0 0 0 192.3 173.6" pathLength="1" class="arc draw s7"/>
<line x1="218.0" y1="170.0" x2="110.0" y2="86.0" pathLength="1" class="draw hl s8"/>
<circle cx="110.0" cy="86.0" r="2.5" class="dot s8"/>
<text x="98.0" y="82.0" class="lbl s8" text-anchor="middle">A′</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABC$ একটি নির্দিষ্ট ত্রিভুজ। এর সদৃশ এমন একটি ত্রিভুজ আঁকতে হবে, যার প্রতিটি বাহু $\triangle ABC$-এর অনুরূপ বাহুর $\dfrac35$ গুণ।

<div style="break-after:avoid">

**অঙ্কনের বিবরণ:**

</div>

1. $BC$-এর যে পাশে $A$ আছে, তার বিপরীত পাশে যেকোনো সূক্ষ্মকোণ $\angle CBX$ আঁকো।
2. $BX$ রশ্মিতে $B$ থেকে পরপর সমান $5$টি অংশ কাটো। তৃতীয় দাগটি $P$ এবং পঞ্চম দাগটি $Q$।
3. $Q$, $C$ যোগ করো।
4. $P$ বিন্দুতে $\angle BQC$-এর সমান $\angle BPC'$ আঁকো, যেন $PC'\parallel QC$ হয় এবং $PC'$ রেখা $BC$-কে $C'$ বিন্দুতে ছেদ করে।
5. $C'$ বিন্দুতে $\angle BCA$-এর সমান $\angle BC'A'$ আঁকো, যেন $C'A'\parallel CA$ হয় এবং $C'A'$ রেখা $BA$-কে $A'$ বিন্দুতে ছেদ করে।

তাহলে $\triangle A'BC'$-ই উদ্দিষ্ট ত্রিভুজ।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BQC$-এ $PC'\parallel QC$, তাই $BC':C'C=BP:PQ=3:2$ | উপপাদ্য ২৮ |
| ২. $\therefore \dfrac{BC'}{BC}=\dfrac{3}{3+2}=\dfrac35$ | যোজন |
| ৩. $\triangle A'BC'$ ও $\triangle ABC$-এ $\angle B$ সাধারণ এবং $\angle BC'A'=\angle BCA$ | অঙ্কন অনুসারে |
| ৪. $\therefore \angle BA'C'=\angle BAC$, ত্রিভুজ দুইটি সদৃশকোণী, তাই সদৃশ | তিন কোণের সমষ্টি $180^\circ$ |
| ৫. $\therefore \dfrac{A'B}{AB}=\dfrac{A'C'}{AC}=\dfrac{BC'}{BC}=\dfrac35$ | অনুরূপ বাহু সমানুপাতিক (উপপাদ্য ৩২) |

অর্থাৎ $A'B=\dfrac35AB$, $BC'=\dfrac35BC$ এবং $A'C'=\dfrac35AC$। **(প্রমাণিত)**

**সংখ্যায় দেখো:** মূল ত্রিভুজের বাহু $5$, $6$ ও $7$ সেমি হলে নতুন ত্রিভুজের বাহু হবে $3$, $3.6$ ও $4.2$ সেমি।
:::
:::

::: tip
সদৃশ ত্রিভুজের বাহু মূলের $\dfrac pq$ গুণ করতে চাইলে রশ্মিতে $p$ ও $q$-এর মধ্যে **বড়** সংখ্যাটির সমান অংশ কাটো। হরের ($q$-তম) দাগটি $C$-এর সাথে যোগ করো, আর লবের ($p$-তম) দাগ দিয়ে সমান্তরাল টানো। $p>q$ হলে $BC$ ও $BA$-কে আগে বাড়িয়ে নিতে হবে।
:::
