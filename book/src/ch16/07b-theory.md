### ৩. বৃত্তক্ষেত্র ও বৃত্তকলার ক্ষেত্রফল

::: compare বৃত্ত, বৃত্তক্ষেত্র, বৃত্তকলা: কোনটি কী?
| বিষয় | বৃত্ত | বৃত্তক্ষেত্র | বৃত্তকলা |
|---|---|---|---|
| কী বোঝায় | শুধু বাঁকা রেখাটি | বৃত্ত দিয়ে ঘেরা এলাকা | একটি চাপ ও তার দুই প্রান্তের ব্যাসার্ধে ঘেরা এলাকা |
| সীমারেখা | — | বৃত্তটি নিজে | দুটি ব্যাসার্ধ ও একটি চাপ |
| চেনা জিনিস | চুড়ি | রুটি | রুটি বা পিৎজার ফালি |
| কী মাপি | পরিধি $2\pi r$ | ক্ষেত্রফল $\pi r^2$ | ক্ষেত্রফল $\dfrac{\theta}{360}\times\pi r^2$ |
:::

::: warn "বৃত্তাংশ" শব্দটি দেখলে সাবধান
পাঠ্যবইয়ে "বৃত্তাংশের দৈর্ঘ্য" বলতে **চাপের দৈর্ঘ্য** আর "বৃত্তাংশের ক্ষেত্রফল" বলতে **বৃত্তকলার ক্ষেত্রফল** বোঝানো হয়েছে। তাই প্রশ্নে দেখো *দৈর্ঘ্য* চেয়েছে, না *ক্ষেত্রফল*; সেই অনুযায়ী সূত্র বেছে নাও।
:::

::: formula বৃত্তের ক্ষেত্রফল
ব্যাসার্ধ $r$ হলে বৃত্তক্ষেত্রের ক্ষেত্রফল $=\pi r^2$ বর্গ একক।
:::

**কেন $\pi r^2$?** বৃত্তটিকে সরু সরু সমান ফালিতে কেটে একটি সোজা, একটি উল্টো করে পাশাপাশি সাজাও। প্রায় আয়তাকার একটি ক্ষেত্র তৈরি হয়। তার উচ্চতা $r$, আর লম্বা দিকে থাকে পরিধির অর্ধেক, অর্থাৎ $\pi r$। ফালি যত সরু করবে, ক্ষেত্রটি তত নিখুঁত আয়ত হবে। তাই ক্ষেত্রফল $\pi r\times r=\pi r^2$।

::: fig চিত্র: ফালি সাজিয়ে বৃত্ত থেকে প্রায়-আয়ত
<svg viewBox="0 0 500 215" width="480" class="anim">
<path d="M90 100 L160.0 100.0 A70 70 0 0 0 150.6 65.0 Z" class="fillA"/>
<path d="M90 100 L150.6 65.0 A70 70 0 0 0 125.0 39.4 Z" class="fillA"/>
<path d="M90 100 L125.0 39.4 A70 70 0 0 0 90.0 30.0 Z" class="fillA"/>
<path d="M90 100 L90.0 30.0 A70 70 0 0 0 55.0 39.4 Z" class="fillA"/>
<path d="M90 100 L55.0 39.4 A70 70 0 0 0 29.4 65.0 Z" class="fillA"/>
<path d="M90 100 L29.4 65.0 A70 70 0 0 0 20.0 100.0 Z" class="fillA"/>
<path d="M90 100 L20.0 100.0 A70 70 0 0 0 29.4 135.0 Z" class="fillB"/>
<path d="M90 100 L29.4 135.0 A70 70 0 0 0 55.0 160.6 Z" class="fillB"/>
<path d="M90 100 L55.0 160.6 A70 70 0 0 0 90.0 170.0 Z" class="fillB"/>
<path d="M90 100 L90.0 170.0 A70 70 0 0 0 125.0 160.6 Z" class="fillB"/>
<path d="M90 100 L125.0 160.6 A70 70 0 0 0 150.6 135.0 Z" class="fillB"/>
<path d="M90 100 L150.6 135.0 A70 70 0 0 0 160.0 100.0 Z" class="fillB"/>
<text x="90" y="192" class="bn" text-anchor="middle">১২টি সমান ফালি</text>
<line x1="172" y1="100" x2="204" y2="100" class="arrow s1"/>
<path d="M232.0 66.0 L213.9 133.6 A70 70 0 0 0 250.1 133.6 Z" class="fillA s2"/>
<path d="M250.1 133.6 L232.0 66.0 A70 70 0 0 1 268.2 66.0 Z" class="fillB s2"/>
<path d="M268.2 66.0 L250.1 133.6 A70 70 0 0 0 286.4 133.6 Z" class="fillA s3"/>
<path d="M286.4 133.6 L268.2 66.0 A70 70 0 0 1 304.5 66.0 Z" class="fillB s3"/>
<path d="M304.5 66.0 L286.4 133.6 A70 70 0 0 0 322.6 133.6 Z" class="fillA s4"/>
<path d="M322.6 133.6 L304.5 66.0 A70 70 0 0 1 340.7 66.0 Z" class="fillB s4"/>
<path d="M340.7 66.0 L322.6 133.6 A70 70 0 0 0 358.8 133.6 Z" class="fillA s5"/>
<path d="M358.8 133.6 L340.7 66.0 A70 70 0 0 1 376.9 66.0 Z" class="fillB s5"/>
<path d="M376.9 66.0 L358.8 133.6 A70 70 0 0 0 395.1 133.6 Z" class="fillA s6"/>
<path d="M395.1 133.6 L376.9 66.0 A70 70 0 0 1 413.2 66.0 Z" class="fillB s6"/>
<path d="M413.2 66.0 L395.1 133.6 A70 70 0 0 0 431.3 133.6 Z" class="fillA s7"/>
<path d="M431.3 133.6 L413.2 66.0 A70 70 0 0 1 449.4 66.0 Z" class="fillB s7"/>
<line x1="213.9" y1="151.6" x2="431.3" y2="151.6" class="arrow2 aux s8"/>
<text x="322.6" y="169.6" class="num tA s8" text-anchor="middle">πr</text>
<text x="322.6" y="189.6" class="bn s8" text-anchor="middle">(পরিধির অর্ধেক)</text>
<line x1="459.4" y1="66" x2="459.4" y2="133.6" class="arrow2 hl s8"/>
<text x="471.4" y="104.8" class="lbl tB s8">r</text>
</svg>
:::

::: example উদাহরণ ২৫ — বৃত্তের সমান ক্ষেত্রফলের বর্গ
একটি বৃত্তের ব্যাসার্ধ $14$ সেমি। একটি বর্গের ক্ষেত্রফল ওই বৃত্তের ক্ষেত্রফলের সমান। বর্গটির বাহুর দৈর্ঘ্য নির্ণয় করো।

::: sol
::: fig চিত্র: আকার আলাদা, ক্ষেত্রফল সমান
<svg viewBox="0 0 300 120" width="290">
<circle cx="65" cy="58" r="42" class="fillA"/>
<line x1="65" y1="58" x2="107" y2="58" class="hl"/>
<circle cx="65" cy="58" r="2.5" class="dot"/>
<text x="86" y="52" class="num" text-anchor="middle">14</text>
<text x="146" y="64" class="num big" text-anchor="middle">=</text>
<rect x="185" y="20.8" width="74.4" height="74.4" class="fillB"/>
<text x="222" y="112" class="lbl" text-anchor="middle">a</text>
</svg>
:::

বর্গের বাহু $a$ সেমি হলে প্রশ্নমতে,

$$\begin{aligned}
a^2 &= \pi r^2 \\
a &= \sqrt{\pi}\,r \qquad [\text{দৈর্ঘ্য ধনাত্মক}] \\
&= \sqrt{3.1416}\times 14 \\
&\approx 1.77246\times 14 \approx 24.81
\end{aligned}$$
**উত্তর:** $24.81$ সেমি (প্রায়)
:::
:::

#### বৃত্তকলার ক্ষেত্রফলের সূত্র

একই বৃত্তে চাপ দ্বিগুণ হলে ফালিও দ্বিগুণ হয়। তাই ধরে নেওয়া হয়: **একই বৃত্তের দুটি বৃত্তকলার ক্ষেত্রফল তাদের চাপ দুটির সমানুপাতিক।** চাপ আবার কেন্দ্রস্থ কোণের সমানুপাতিক; কাজেই বৃত্তকলার ক্ষেত্রফলও কেন্দ্রস্থ কোণের সমানুপাতিক।

::: fig চিত্র: বৃত্তকলা $AOB$-কে এক-চতুর্থাংশ বৃত্ত $AOC$-এর সাথে তুলনা
<svg viewBox="0 0 260 230" width="250" class="anim">
<circle cx="120" cy="120" r="85" pathLength="1" class="draw s1"/>
<path d="M120 120 L205 120 A85 85 0 0 0 120 35 Z" class="fillA s3"/>
<path d="M120 120 L205 120 A85 85 0 0 0 174.6 54.9 Z" class="fillB s5"/>
<line x1="120" y1="120" x2="205" y2="120" pathLength="1" class="draw s2"/>
<line x1="120" y1="120" x2="120" y2="35" pathLength="1" class="draw s2 aux"/>
<line x1="120" y1="120" x2="174.6" y2="54.9" pathLength="1" class="draw s4"/>
<path d="M120 108 h12 v12" class="thin s3"/>
<path d="M150 120 A30 30 0 0 0 139.3 97" pathLength="1" class="arc draw s5"/>
<circle cx="120" cy="120" r="2.5" class="dot s1"/>
<text x="110" y="136" class="lbl s1" text-anchor="middle">O</text>
<text x="218" y="125" class="lbl s2" text-anchor="middle">A</text>
<text x="120" y="26" class="lbl s2" text-anchor="middle">C</text>
<text x="184" y="47" class="lbl s4" text-anchor="middle">B</text>
<text x="210" y="82" class="lbl s4" text-anchor="middle">P</text>
<text x="109" y="82" class="lbl s2" text-anchor="middle">r</text>
<text x="160" y="108" class="lbl s5" text-anchor="middle">θ</text>
</svg>
:::

$r$ ব্যাসার্ধের বৃত্তে $APB$ চাপের উপর বৃত্তকলা $AOB$, যার কোণ $\theta^\circ$। $OA$-এর উপর $OC$ লম্ব টানি; তাহলে $\angle AOC=90^\circ$ এবং বৃত্তকলা $AOC$ বৃত্তের ঠিক $\dfrac14$ অংশ।

$$\begin{aligned}
\frac{\text{বৃত্তকলা }AOB\text{-এর ক্ষেত্রফল}}{\text{বৃত্তকলা }AOC\text{-এর ক্ষেত্রফল}} &= \frac{\theta}{90} \\[4pt]
\text{বৃত্তকলা }AOB\text{-এর ক্ষেত্রফল} &= \frac{\theta}{90}\times\frac14\pi r^2 \\
&= \frac{\theta}{360}\times\pi r^2
\end{aligned}$$

::: formula বৃত্তকলার ক্ষেত্রফল
ব্যাসার্ধ $r$ ও কেন্দ্রস্থ কোণ $\theta^\circ$ হলে
$$\text{বৃত্তকলার ক্ষেত্রফল}=\frac{\theta}{360}\times\pi r^2$$
বিশেষ ক্ষেত্র: অর্ধবৃত্ত ($\theta=180$) $=\dfrac12\pi r^2$, এক-চতুর্থাংশ বৃত্ত ($\theta=90$) $=\dfrac14\pi r^2$।
:::

::: tip চাপ জানা থাকলে এক লাইনে ক্ষেত্রফল
$\dfrac{\theta}{360}\times\pi r^2=\dfrac12\times r\times\dfrac{\pi r\theta}{180}=\dfrac12\,rs$। অর্থাৎ বৃত্তকলার ক্ষেত্রফল $=\dfrac12\times$ ব্যাসার্ধ $\times$ চাপ। ত্রিভুজের $\dfrac12\times$ ভূমি $\times$ উচ্চতার মতোই দেখতে, তাই মনে রাখা সহজ; উত্তর যাচাইয়েও কাজে লাগে।
:::

::: example উদাহরণ ১৯ — চাপের দৈর্ঘ্য ও বৃত্তকলার ক্ষেত্রফল
একটি বৃত্তের ব্যাসার্ধ $8$ সেমি এবং একটি চাপ কেন্দ্রে $56^\circ$ কোণ উৎপন্ন করে। চাপের দৈর্ঘ্য ও বৃত্তকলার ক্ষেত্রফল নির্ণয় করো।

::: sol
এখানে ব্যাসার্ধ $r=8$ সেমি এবং কেন্দ্রস্থ কোণ $\theta=56^\circ$।

::: fig চিত্র: $r=8$ সেমি, $\theta=56^\circ$
<svg viewBox="0 0 250 220" width="230" class="anim">
<circle cx="120" cy="115" r="85"/>
<path d="M120 115 L205 115 A85 85 0 0 0 167.5 44.5 Z" class="fillB s1"/>
<path d="M148 115 A28 28 0 0 0 135.7 91.8" pathLength="1" class="arc draw s2"/>
<path d="M205 115 A85 85 0 0 0 167.5 44.5" pathLength="1" class="hl thick draw s3"/>
<circle cx="120" cy="115" r="2.5" class="dot"/>
<text x="162" y="101" class="num s2" text-anchor="middle">56°</text>
<text x="165" y="131" class="num s1" text-anchor="middle">8 সেমি</text>
<text x="210" y="72" class="lbl tB s3" text-anchor="middle">s</text>
</svg>
:::

চাপের দৈর্ঘ্য:
$$s=\frac{\pi r\theta}{180}=\frac{3.1416\times 8\times 56}{180}\approx 7.82$$
বৃত্তকলার ক্ষেত্রফল:
$$\frac{\theta}{360}\times\pi r^2=\frac{56}{360}\times 3.1416\times 8^2\approx 31.28$$
**যাচাই:** $\dfrac12 rs=\dfrac12\times 8\times 7.82=31.28$, মিলে গেছে।

**উত্তর:** চাপের দৈর্ঘ্য $7.82$ সেমি (প্রায়), বৃত্তকলার ক্ষেত্রফল $31.28$ বর্গ সেমি (প্রায়)
:::
:::

::: example বাড়তি উদাহরণ — ক্ষেত্রফল থেকে কোণ
$15$ সেমি ব্যাসার্ধের একটি বৃত্তে একটি বৃত্তকলার ক্ষেত্রফল $78.54$ বর্গ সেমি। এর কেন্দ্রস্থ কোণ কত?

::: sol
$$\begin{aligned}
\frac{\theta}{360}\times\pi r^2 &= 78.54 \\
\theta &= \frac{360\times 78.54}{3.1416\times 15^2} \\
&= \frac{28274.4}{706.86} = 40
\end{aligned}$$
**উত্তর:** $40^\circ$ (প্রায়)
:::
:::

### ৪. বৃত্তাকার বলয় বা রাস্তার ক্ষেত্রফল

গোল মাঠ ঘিরে সমান চওড়া রাস্তা থাকলে রাস্তাটির আকৃতি চুড়ির মতো, যাকে **বলয়** বলা যায়। বড় বৃত্ত (রাস্তাসহ মাঠ) থেকে ছোট বৃত্ত (শুধু মাঠ) বাদ দিলেই রাস্তা পাওয়া যায়।

::: formula বলয়ের ক্ষেত্রফল
বাইরের ব্যাসার্ধ $R$ ও ভেতরের ব্যাসার্ধ $r$ হলে
$$\pi R^2-\pi r^2=\pi(R^2-r^2)=\pi(R+r)(R-r)$$
রাস্তার প্রস্থ $w$ হলে: রাস্তা মাঠের **বাইরে** থাকলে মাঠের ব্যাসার্ধ $r$ এবং $R=r+w$; রাস্তা মাঠের **ভেতরে** থাকলে মাঠের ব্যাসার্ধ $R$ এবং $r=R-w$।
:::

::: example উদাহরণ ২১ — মাঠ ঘিরে রাস্তা
একটি বৃত্তাকার মাঠের ব্যাস $124$ মিটার। মাঠের সীমানা ঘেঁষে (বাইরে) $6$ মিটার চওড়া একটি রাস্তা আছে। রাস্তার ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: মাঠ ও তার চারপাশের রাস্তা (রাস্তার প্রস্থ বোঝার সুবিধায় একটু বড় করে আঁকা)
<svg viewBox="0 0 270 220" width="260" class="anim">
<circle cx="110" cy="110" r="95" class="fillB s2"/>
<circle cx="110" cy="110" r="78" class="fillW"/>
<circle cx="110" cy="110" r="2.5" class="dot"/>
<line x1="110" y1="110" x2="188" y2="110" pathLength="1" class="draw s1 aux"/>
<line x1="188" y1="110" x2="205" y2="110" pathLength="1" class="draw s3 hl thick"/>
<text x="149" y="103" class="num tA s1" text-anchor="middle">62 মি</text>
<text x="212" y="115" class="num tB s3">6 মি</text>
<text x="110" y="150" class="bn" text-anchor="middle">মাঠ</text>
</svg>
:::

মাঠের ব্যাসার্ধ $r=\dfrac{124}{2}=62$ মিটার, রাস্তাসহ ব্যাসার্ধ $R=62+6=68$ মিটার।

$$\begin{aligned}
\text{রাস্তার ক্ষেত্রফল} &= \pi(R^2-r^2) \\
&= 3.1416\times(68^2-62^2) \\
&= 3.1416\times(4624-3844) \\
&= 3.1416\times 780 = 2450.448
\end{aligned}$$
**উত্তর:** $2450.45$ বর্গমিটার (প্রায়)

(পাঠ্যবইয়ে তৃতীয় দশমিক অঙ্কটি ছেঁটে $2450.44$ বর্গমিটার লেখা আছে; নিয়মমতো গোল করলে $2450.45$।)
:::
:::

::: warn
$\pi(R^2-r^2)$-এর জায়গায় $\pi(R-r)^2$ লেখা মারাত্মক ভুল। উপরের অঙ্কে তাতে আসত $3.1416\times 6^2\approx 113.1$, যা আসল মানের ধারেকাছেও নয়। সহজে হিসাব করতে $(R+r)(R-r)=130\times 6=780$ ব্যবহার করো।
:::

### ৫. বৃত্তের অংশ জোড়া দেওয়া ক্ষেত্র

::: steps মিশ্র ক্ষেত্রের ক্ষেত্রফল বের করার ধাপ
1. **ভাগ করো:** চিত্রটিকে চেনা টুকরোয় ভাঙো (আয়ত, ত্রিভুজ, অর্ধবৃত্ত, বৃত্তকলা)।
2. **ব্যাসার্ধ খোঁজো:** অর্ধবৃত্তের ব্যাস বা বৃত্তকলার ব্যাসার্ধ কোন বাহুর সমান, তা দেখো।
3. **আলাদা মাপো:** প্রতিটি টুকরোর সূত্র বসাও।
4. **যোগ বা বিয়োগ করো:** টুকরো জোড়া থাকলে যোগ, কেটে নেওয়া থাকলে বিয়োগ।
:::

::: example উদাহরণ ২৬ — বর্গ ও অর্ধবৃত্ত
চিত্রে $ABCD$ একটি বর্গক্ষেত্র, যার প্রতি বাহু $22$ মিটার এবং $AED$ একটি অর্ধবৃত্ত। সম্পূর্ণ ক্ষেত্রটির ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: বর্গ $ABCD$-এর উপরে অর্ধবৃত্ত $AED$
<svg viewBox="0 0 272 250" width="240" class="anim">
<rect x="70" y="90" width="132" height="132" class="fillA s1"/>
<path d="M70 90 A66 66 0 0 1 202 90 Z" class="fillB s2"/>
<path d="M190 222 v-12 h12" class="thin s1"/>
<circle cx="136" cy="90" r="2.5" class="dot s3"/>
<line x1="136" y1="90" x2="136" y2="24" class="dash hl s3"/>
<text x="144" y="62" class="num tB s3">11</text>
<text x="136" y="108" class="num s1" text-anchor="middle">22 মিটার</text>
<text x="58" y="94" class="lbl s1" text-anchor="middle">A</text>
<text x="214" y="94" class="lbl s1" text-anchor="middle">D</text>
<text x="58" y="234" class="lbl s1" text-anchor="middle">B</text>
<text x="214" y="234" class="lbl s1" text-anchor="middle">C</text>
<text x="136" y="16" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

বর্গের ক্ষেত্রফল $=22^2=484$ বর্গমিটার।

অর্ধবৃত্তের ব্যাস $AD=22$ মিটার, তাই ব্যাসার্ধ $r=11$ মিটার।

$$\text{অর্ধবৃত্তের ক্ষেত্রফল}=\frac12\pi r^2=\frac12\times 3.1416\times 11^2\approx 190.07$$
$\therefore$ মোট ক্ষেত্রফল $=484+190.07=674.07$ বর্গমিটার।

**উত্তর:** $674.07$ বর্গমিটার (প্রায়)
:::
:::

::: example উদাহরণ ২৭ — আয়ত ও বৃত্তকলা
চিত্রে $ABCD$ একটি আয়তক্ষেত্র, যার দৈর্ঘ্য $12$ মিটার ও প্রস্থ $10$ মিটার এবং $DAE$ একটি বৃত্তকলা (কেন্দ্র $A$, কোণ $30^\circ$)। $DE$ চাপের দৈর্ঘ্য ও সম্পূর্ণ ক্ষেত্রের ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: আয়ত $ABCD$ ও বৃত্তকলা $DAE$
<svg viewBox="0 0 310 300" width="260" class="anim">
<rect x="70" y="130" width="168" height="140" class="fillA s1"/>
<path d="M70 130 L238 130 A168 168 0 0 0 215.5 46 Z" class="fillB s2"/>
<path d="M238 130 A168 168 0 0 0 215.5 46" pathLength="1" class="hl thick draw s4"/>
<path d="M226 270 v-12 h12" class="thin s1"/>
<path d="M110 130 A40 40 0 0 0 104.6 110" pathLength="1" class="arc draw s3"/>
<text x="130" y="121" class="num s3" text-anchor="middle">30°</text>
<text x="154" y="148" class="num s1" text-anchor="middle">12 মিটার</text>
<text x="246" y="205" class="num s1">10 মিটার</text>
<text x="58" y="134" class="lbl s1" text-anchor="middle">A</text>
<text x="250" y="136" class="lbl s1" text-anchor="middle">D</text>
<text x="58" y="282" class="lbl s1" text-anchor="middle">B</text>
<text x="250" y="282" class="lbl s1" text-anchor="middle">C</text>
<text x="222" y="38" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

বৃত্তকলার ব্যাসার্ধ $r=AD=12$ মিটার, $\theta=30$।

$$DE\text{ চাপ}=\frac{\pi r\theta}{180}=\frac{3.1416\times 12\times 30}{180}\approx 6.28$$
$$\text{বৃত্তকলার ক্ষেত্রফল}=\frac{30}{360}\times 3.1416\times 12^2\approx 37.70$$
আয়তের ক্ষেত্রফল $=12\times 10=120$ বর্গমিটার।

$\therefore$ মোট ক্ষেত্রফল $=120+37.70=157.70$ বর্গমিটার।

**উত্তর:** চাপ $DE=6.28$ মিটার (প্রায়), মোট ক্ষেত্রফল $157.7$ বর্গমিটার (প্রায়)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩১৭)
চিত্রের গাঢ় চিহ্নিত ক্ষেত্রটির ক্ষেত্রফল নির্ণয় করো। (একটি সমকোণী ত্রিভুজের ভূমি $15$ সেমি, অতিভুজ $20$ সেমি; অতিভুজের উপর একটি অর্ধবৃত্ত আঁকা।)

::: sol
গাঢ় চিহ্নিত ক্ষেত্র $=$ সমকোণী ত্রিভুজ $+$ অতিভুজের উপর অর্ধবৃত্ত। দুটি অংশ আলাদা করে মাপি।

::: fig চিত্র: সমকোণী ত্রিভুজ $ABC$ ও অতিভুজ $AC$-এর উপর অর্ধবৃত্ত
<svg viewBox="70 70 215 185" width="260" class="anim">
<polygon points="110,114.2 110,220 230,220" class="fillA s1"/>
<path d="M110 114.2 A80 80 0 0 1 230 220 Z" class="fillB s2"/>
<path d="M110 208 h12 v12" class="thin s1"/>
<circle cx="170" cy="167.1" r="2.5" class="dot s3"/>
<text x="170" y="237" class="num s1" text-anchor="middle">15 সেমি</text>
<text x="180" y="150" class="num s1" text-anchor="middle">20 সেমি</text>
<text x="98" y="114" class="lbl s1" text-anchor="middle">A</text>
<text x="98" y="232" class="lbl s1" text-anchor="middle">B</text>
<text x="242" y="232" class="lbl s1" text-anchor="middle">C</text>
<text x="164" y="182" class="lbl s3" text-anchor="middle">O</text>
</svg>
:::

**ত্রিভুজ অংশ:** $\angle B=90^\circ$, $BC=15$ সেমি, $AC=20$ সেমি। পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
AB &= \sqrt{AC^2-BC^2}=\sqrt{400-225} \\
&= \sqrt{175}\approx 13.2288
\end{aligned}$$
$$\triangle ABC=\frac12\times 15\times 13.2288\approx 99.22\text{ বর্গ সেমি}$$

**অর্ধবৃত্ত অংশ:** ব্যাস $AC=20$ সেমি, তাই ব্যাসার্ধ $10$ সেমি।

$$\frac12\pi r^2=\frac12\times 3.1416\times 10^2=157.08\text{ বর্গ সেমি}$$

$\therefore$ গাঢ় চিহ্নিত ক্ষেত্রের ক্ষেত্রফল $=99.22+157.08=256.30$ বর্গ সেমি।

**উত্তর:** $256.30$ বর্গ সেমি (প্রায়)
:::
:::

::: compare কী দেওয়া আছে দেখে সূত্র বাছাই
| দেওয়া আছে | চাওয়া হয়েছে | যা লিখবে |
|---|---|---|
| পরিধি $c$ | ব্যাসার্ধ | $r=\dfrac{c}{2\pi}$ |
| $r,\ \theta$ | চাপ | $s=\dfrac{\pi r\theta}{180}$ |
| $r,\ s$ | কোণ | $\theta=\dfrac{180\,s}{\pi r}$ |
| $r,\ \theta$ | বৃত্তকলার ক্ষেত্রফল | $\dfrac{\theta}{360}\times\pi r^2$ |
| $r$, বৃত্তকলার ক্ষেত্রফল $A$ | কোণ | $\theta=\dfrac{360A}{\pi r^2}$ |
| চাকার $r$, পথ $d$ | পাক সংখ্যা | $n=\dfrac{d}{2\pi r}$ |
| $r$ ও রাস্তার প্রস্থ | রাস্তার ক্ষেত্রফল | $\pi(R^2-r^2)$ |
:::
