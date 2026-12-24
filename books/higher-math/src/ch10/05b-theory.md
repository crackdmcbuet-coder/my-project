### সাধারণ পদ: এক সূত্রে সব পদ

::: concept পুরো বিস্তৃতি ছাড়াই একটি পদ
$(x+y)^{20}$ এর বিস্তৃতিতে $21$টি পদ। দরকার শুধু সপ্তম পদটি, তার জন্য সব লিখতে হবে কেন? প্রতিটি পদ একই ছাঁচে তৈরি: একটি সহগ, $x$ এর ঘাত, $y$ এর ঘাত। ছাঁচে $r$ এর মান বদলালেই পরপর পদগুলো বেরিয়ে আসে। এই ছাঁচটির নাম **সাধারণ পদ**।
:::

::: fig চিত্র: $(x+y)^5$ এর প্রতিটি পদ ও তার $r$; পদের নম্বর সব সময় $r$ এর চেয়ে $1$ বেশি
<svg viewBox="0 0 560 172" width="520" class="anim">
<text x="62" y="22" class="num s1" text-anchor="middle">r = 0</text>
<line x1="62" y1="30" x2="62" y2="54" class="arrow thin s1"/>
<rect x="23" y="58" width="78" height="66" rx="6" class="fillA sA s1"/>
<text x="62" y="80" class="num b s1" text-anchor="middle">T<tspan font-size="10" dy="4">1</tspan></text>
<text x="62" y="110" class="num s1" text-anchor="middle">x<tspan font-size="10" dy="-6">5</tspan><tspan dy="6" font-size="2">&#8203;</tspan></text>
<text x="150" y="22" class="num s2" text-anchor="middle">r = 1</text>
<line x1="150" y1="30" x2="150" y2="54" class="arrow thin s2"/>
<rect x="111" y="58" width="78" height="66" rx="6" class="fillA sA s2"/>
<text x="150" y="80" class="num b s2" text-anchor="middle">T<tspan font-size="10" dy="4">2</tspan></text>
<text x="150" y="110" class="num s2" text-anchor="middle">5x<tspan font-size="10" dy="-6">4</tspan><tspan dy="6" font-size="2">&#8203;</tspan>y</text>
<text x="238" y="22" class="num s3" text-anchor="middle">r = 2</text>
<line x1="238" y1="30" x2="238" y2="54" class="arrow thin s3"/>
<rect x="199" y="58" width="78" height="66" rx="6" class="fillA sA s3"/>
<text x="238" y="80" class="num b s3" text-anchor="middle">T<tspan font-size="10" dy="4">3</tspan></text>
<text x="238" y="110" class="num s3" text-anchor="middle">10x<tspan font-size="10" dy="-6">3</tspan><tspan dy="6" font-size="2">&#8203;</tspan>y<tspan font-size="10" dy="-6">2</tspan><tspan dy="6" font-size="2">&#8203;</tspan></text>
<text x="326" y="22" class="num s4" text-anchor="middle">r = 3</text>
<line x1="326" y1="30" x2="326" y2="54" class="arrow thin s4"/>
<rect x="287" y="58" width="78" height="66" rx="6" class="fillB sB s4"/>
<text x="326" y="80" class="num b s4" text-anchor="middle">T<tspan font-size="10" dy="4">4</tspan></text>
<text x="326" y="110" class="num s4" text-anchor="middle">10x<tspan font-size="10" dy="-6">2</tspan><tspan dy="6" font-size="2">&#8203;</tspan>y<tspan font-size="10" dy="-6">3</tspan><tspan dy="6" font-size="2">&#8203;</tspan></text>
<text x="414" y="22" class="num s5" text-anchor="middle">r = 4</text>
<line x1="414" y1="30" x2="414" y2="54" class="arrow thin s5"/>
<rect x="375" y="58" width="78" height="66" rx="6" class="fillA sA s5"/>
<text x="414" y="80" class="num b s5" text-anchor="middle">T<tspan font-size="10" dy="4">5</tspan></text>
<text x="414" y="110" class="num s5" text-anchor="middle">5xy<tspan font-size="10" dy="-6">4</tspan><tspan dy="6" font-size="2">&#8203;</tspan></text>
<text x="502" y="22" class="num s6" text-anchor="middle">r = 5</text>
<line x1="502" y1="30" x2="502" y2="54" class="arrow thin s6"/>
<rect x="463" y="58" width="78" height="66" rx="6" class="fillA sA s6"/>
<text x="502" y="80" class="num b s6" text-anchor="middle">T<tspan font-size="10" dy="4">6</tspan></text>
<text x="502" y="110" class="num s6" text-anchor="middle">y<tspan font-size="10" dy="-6">5</tspan><tspan dy="6" font-size="2">&#8203;</tspan></text>
<text x="326" y="150" class="bn small tB s7" text-anchor="middle">r = 3 বসালে চতুর্থ পদ</text>
</svg>
:::

::: formula সাধারণ পদ বা $(r+1)$ তম পদ
$n$ ধনাত্মক পূর্ণসংখ্যা এবং $r=0,1,2,\ldots,n$ হলে

- $(1+y)^n$ এর বিস্তৃতিতে $\quad T_{r+1}=\dbinom{n}{r}y^r={}^{n}C_{r}\,y^r$
- $(x+y)^n$ এর বিস্তৃতিতে $\quad T_{r+1}=\dbinom{n}{r}x^{n-r}y^r={}^{n}C_{r}\,x^{n-r}y^r$

এখানে $\dbinom{n}{r}$ বা ${}^{n}C_{r}$ হলো **দ্বিপদী সহগ**।
:::

$r$ গোনা শুরু হয় $0$ থেকে, কিন্তু পদ গোনা শুরু হয় $1$ থেকে। তাই $r=0$ দেয় $T_1$, $r=1$ দেয় $T_2$। পঞ্চম পদ চাইলে $r+1=5$, অর্থাৎ $r=4$।

দুই পদের মাঝে বিয়োগ থাকলে $y$ এর জায়গায় $-y$ বসবে। তাই $(x-y)^n$ এর বিস্তৃতিতে

$$T_{r+1}={}^{n}C_{r}\,x^{n-r}(-y)^r=(-1)^r\,{}^{n}C_{r}\,x^{n-r}y^r$$

::: warn "দ্বিপদী সহগ" আর "$x^k$ এর সহগ" এক জিনিস নয়
$(1+2x)^5$ এর তৃতীয় পদ ${}^{5}C_{2}(2x)^2=40x^2$। এখানে দ্বিপদী সহগ ${}^{5}C_{2}=10$, কিন্তু $x^2$ এর সহগ $40$। $x$ এর সঙ্গে যত সংখ্যা গুণ আকারে আছে, সব মিলিয়ে $x^k$ এর সহগ।
:::

::: steps $T_{r+1}$ দিয়ে নির্দিষ্ট পদ, সহগ বা অজানা ধ্রুবক বের করার ধাপ
1. **মেলাও:** রাশিটিকে $(x+y)^n$ এর সঙ্গে মিলিয়ে প্রথম পদ, দ্বিতীয় পদ (চিহ্নসহ) ও $n$ লেখো।
2. **$T_{r+1}$ লেখো:** ${}^{n}C_{r}\,(\text{প্রথম})^{n-r}(\text{দ্বিতীয়})^{r}$।
3. **গুছিয়ে নাও:** সব সংখ্যা একদিকে, চলকের সব ঘাত এক জায়গায় আনো।
4. **$r$ বের করো:** পদের নম্বর দেওয়া থাকলে নম্বর থেকে $1$ বাদ দাও; ঘাত দেওয়া থাকলে চলকের ঘাতকে সেই ঘাতের সমান ধরো ($x$ মুক্ত পদ হলে $0$)।
5. **$r$ যাচাই করো:** $r$ অবশ্যই $0$ থেকে $n$ পর্যন্ত কোনো পূর্ণসংখ্যা হবে। না হলে ওই ঘাতের পদ নেই, সহগ $0$।
6. **বসাও:** $r$ বসিয়ে পদ বা সহগ পাও। সহগের মান দেওয়া থাকলে সমীকরণ করে অজানা ধ্রুবক বের করো।
:::

::: example বাড়তি উদাহরণ: নির্দিষ্ট নম্বরের পদ
$\left(x+\dfrac{2}{x}\right)^6$ এর বিস্তৃতির পঞ্চম পদ নির্ণয় করো।

::: sol
পঞ্চম পদের জন্য $r+1=5$, অর্থাৎ $r=4$।

$$\begin{aligned}
T_5 &= {}^{6}C_{4}\,x^{6-4}\left(\frac{2}{x}\right)^4 \\
&= 15\cdot x^2\cdot\frac{16}{x^4} \\
&= \frac{240}{x^2}
\end{aligned}$$

**উত্তর:** $\dfrac{240}{x^2}$
:::
:::

### নির্দিষ্ট ঘাতের সহগ ও $x$ মুক্ত পদ

বিস্তৃতির এক পদ থেকে পরের পদে গেলে $x$ এর ঘাত সমান হারে বদলায়। কোন $r$ এর জন্য ঘাতটি আমাদের চাওয়া মানে পৌঁছায়, সেটা বের করাই কাজ। $x$ মুক্ত পদের (একে $x$ বর্জিত পদও বলে) বেলায় চাওয়া ঘাত $0$। ১০.৩ এ ঘাত গুনে গুনে এই পদ খুঁজেছিলে; এবার $T_{r+1}$ দিয়ে এক ধাপে পাবে।

::: example বাড়তি উদাহরণ: $x$ মুক্ত পদ
$\left(x^2+\dfrac{1}{x}\right)^9$ এর বিস্তৃতিতে $x$ মুক্ত পদটি নির্ণয় করো।

::: sol
$$\begin{aligned}
T_{r+1} &= {}^{9}C_{r}\,(x^2)^{9-r}\left(\frac{1}{x}\right)^r \\
&= {}^{9}C_{r}\,x^{18-2r}\cdot x^{-r} \\
&= {}^{9}C_{r}\,x^{18-3r}
\end{aligned}$$

$x$ মুক্ত হতে হলে $18-3r=0$, অর্থাৎ $r=6$। এটি $0$ থেকে $9$ এর মধ্যে পূর্ণসংখ্যা, তাই পদটি আছে এবং তা $(6+1)$ তম বা সপ্তম পদ।

$$T_7={}^{9}C_{6}={}^{9}C_{3}=\frac{9\cdot8\cdot7}{3!}=84$$

**উত্তর:** $x$ মুক্ত পদ $84$ (সপ্তম পদ)
:::
:::

::: fig চিত্র: $\left(x^2+\frac1x\right)^9$ এ $r$ এক বাড়লে $x$ এর ঘাত $3$ কমে; $r=6$ এ ঘাত $0$
<svg viewBox="0 0 580 130" width="530" class="anim">
<text x="8" y="41" class="lbl">r</text>
<text x="8" y="90" class="bn small">x এর ঘাত</text>
<text x="92" y="41" class="num s1" text-anchor="middle">0</text>
<rect x="72" y="68" width="40" height="34" rx="5" class="fillA sA s1"/><text x="92" y="90" class="num s1" text-anchor="middle">18</text>
<path d="M96 64 Q117 44 138 63" class="arrow thin s2"/>
<text x="142" y="41" class="num s2" text-anchor="middle">1</text>
<rect x="122" y="68" width="40" height="34" rx="5" class="fillA sA s2"/><text x="142" y="90" class="num s2" text-anchor="middle">15</text>
<path d="M146 64 Q167 44 188 63" class="arrow thin s3"/>
<text x="192" y="41" class="num s3" text-anchor="middle">2</text>
<rect x="172" y="68" width="40" height="34" rx="5" class="fillA sA s3"/><text x="192" y="90" class="num s3" text-anchor="middle">12</text>
<path d="M196 64 Q217 44 238 63" class="arrow thin s4"/>
<text x="242" y="41" class="num s4" text-anchor="middle">3</text>
<rect x="222" y="68" width="40" height="34" rx="5" class="fillA sA s4"/><text x="242" y="90" class="num s4" text-anchor="middle">9</text>
<path d="M246 64 Q267 44 288 63" class="arrow thin s5"/>
<text x="292" y="41" class="num s5" text-anchor="middle">4</text>
<rect x="272" y="68" width="40" height="34" rx="5" class="fillA sA s5"/><text x="292" y="90" class="num s5" text-anchor="middle">6</text>
<path d="M296 64 Q317 44 338 63" class="arrow thin s6"/>
<text x="342" y="41" class="num s6" text-anchor="middle">5</text>
<rect x="322" y="68" width="40" height="34" rx="5" class="fillA sA s6"/><text x="342" y="90" class="num s6" text-anchor="middle">3</text>
<path d="M346 64 Q367 44 388 63" class="arrow thin s7"/>
<text x="392" y="41" class="num s7" text-anchor="middle">6</text>
<rect x="372" y="68" width="40" height="34" rx="5" class="fillB sB s7"/><text x="392" y="90" class="num b s7" text-anchor="middle">0</text>
<path d="M396 64 Q417 44 438 63" class="arrow thin s8"/>
<text x="442" y="41" class="num s8" text-anchor="middle">7</text>
<rect x="422" y="68" width="40" height="34" rx="5" class="fillA sA s8"/><text x="442" y="90" class="num s8" text-anchor="middle">−3</text>
<path d="M446 64 Q467 44 488 63" class="arrow thin s9"/>
<text x="492" y="41" class="num s9" text-anchor="middle">8</text>
<rect x="472" y="68" width="40" height="34" rx="5" class="fillA sA s9"/><text x="492" y="90" class="num s9" text-anchor="middle">−6</text>
<path d="M496 64 Q517 44 538 63" class="arrow thin s10"/>
<text x="542" y="41" class="num s10" text-anchor="middle">9</text>
<rect x="522" y="68" width="40" height="34" rx="5" class="fillA sA s10"/><text x="542" y="90" class="num s10" text-anchor="middle">−9</text>
<text x="392" y="122" class="bn small b tB s11" text-anchor="middle">x মুক্ত পদ</text>
</svg>
:::

::: example বাড়তি উদাহরণ: নির্দিষ্ট ঘাতের সহগ
$\left(x^2-\dfrac{2}{x}\right)^7$ এর বিস্তৃতিতে (ক) $x^5$ এর সহগ ও (খ) $x^4$ এর সহগ নির্ণয় করো।

::: sol
$$\begin{aligned}
T_{r+1} &= {}^{7}C_{r}\,(x^2)^{7-r}\left(-\frac{2}{x}\right)^r \\
&= {}^{7}C_{r}\,(-2)^r\,x^{14-2r}\cdot x^{-r} \\
&= {}^{7}C_{r}\,(-2)^r\,x^{14-3r}
\end{aligned}$$

**(ক)** $14-3r=5$ থেকে $r=3$। তাই $x^5$ এর সহগ
$${}^{7}C_{3}\,(-2)^3=35\times(-8)=-280$$

**(খ)** $14-3r=4$ থেকে $r=\dfrac{10}{3}$, যা পূর্ণসংখ্যা নয়। তাই এই বিস্তৃতিতে $x^4$ যুক্ত কোনো পদ নেই, অর্থাৎ সহগ $0$।

**উত্তর:** (ক) $-280$; (খ) $0$
:::
:::

::: example বাড়তি উদাহরণ: দুটি রাশির গুণফলে সহগ
$(1+x)(1+2x)^5$ এর বিস্তৃতিতে $x^2$ এর সহগ নির্ণয় করো।

::: sol
$(1+2x)^5$ এর $x^2$ পর্যন্ত পদগুলোই যথেষ্ট, কারণ $x^3$ বা তার বেশি ঘাতের পদ $x^2$ দিতে পারে না।
$$(1+2x)^5=1+{}^{5}C_{1}(2x)+{}^{5}C_{2}(2x)^2+\cdots=1+10x+40x^2+\cdots$$
$(1+x)$ দিয়ে গুণ করলে $x^2$ আসে দুই পথে:

- $1\times40x^2=40x^2$
- $x\times10x=10x^2$

মোট সহগ $40+10=50$।

**উত্তর:** $50$
:::
:::

### মধ্যপদ

$(x+y)^n$ এর বিস্তৃতিতে পদ $n+1$টি। পদের সংখ্যা বিজোড় হলে ঠিক মাঝখানে একটি পদ থাকে, জোড় হলে মাঝখানে পাশাপাশি দুটি পদ থাকে। মাঝের পদকে **মধ্যপদ** বলে।

::: fig চিত্র: $n=6$ হলে মধ্যপদ একটি, $n=5$ হলে মধ্যপদ দুটি
<svg viewBox="0 0 520 214" width="470" class="anim">
<text x="14" y="60" class="num b">n = 6</text>
<rect x="80" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="105" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">1</tspan></text>
<rect x="140" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="165" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">2</tspan></text>
<rect x="200" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="225" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">3</tspan></text>
<rect x="260" y="38" width="50" height="34" rx="5" class="fillB sB s2"/><text x="285" y="59" class="num b s2" text-anchor="middle">T<tspan font-size="10" dy="4">4</tspan></text>
<rect x="320" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="345" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">5</tspan></text>
<rect x="380" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="405" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">6</tspan></text>
<rect x="440" y="38" width="50" height="34" rx="5" class="fillA sA s1"/><text x="465" y="59" class="num s1" text-anchor="middle">T<tspan font-size="10" dy="4">7</tspan></text>
<text x="285.0" y="28" class="bn small b tB s3" text-anchor="middle">মধ্যপদ</text>
<line x1="80" y1="82" x2="250" y2="82" class="aux s3"/><text x="165.0" y="99" class="bn small tA s3" text-anchor="middle"><tspan class="num">3</tspan>টি পদ</text>
<line x1="320" y1="82" x2="490" y2="82" class="aux s3"/><text x="405.0" y="99" class="bn small tA s3" text-anchor="middle"><tspan class="num">3</tspan>টি পদ</text>
<text x="14" y="166" class="num b">n = 5</text>
<rect x="110" y="144" width="50" height="34" rx="5" class="fillA sA s4"/><text x="135" y="165" class="num s4" text-anchor="middle">T<tspan font-size="10" dy="4">1</tspan></text>
<rect x="170" y="144" width="50" height="34" rx="5" class="fillA sA s4"/><text x="195" y="165" class="num s4" text-anchor="middle">T<tspan font-size="10" dy="4">2</tspan></text>
<rect x="230" y="144" width="50" height="34" rx="5" class="fillB sB s5"/><text x="255" y="165" class="num b s5" text-anchor="middle">T<tspan font-size="10" dy="4">3</tspan></text>
<rect x="290" y="144" width="50" height="34" rx="5" class="fillB sB s5"/><text x="315" y="165" class="num b s5" text-anchor="middle">T<tspan font-size="10" dy="4">4</tspan></text>
<rect x="350" y="144" width="50" height="34" rx="5" class="fillA sA s4"/><text x="375" y="165" class="num s4" text-anchor="middle">T<tspan font-size="10" dy="4">5</tspan></text>
<rect x="410" y="144" width="50" height="34" rx="5" class="fillA sA s4"/><text x="435" y="165" class="num s4" text-anchor="middle">T<tspan font-size="10" dy="4">6</tspan></text>
<text x="285.0" y="134" class="bn small b tB s6" text-anchor="middle">দুটি মধ্যপদ</text>
<line x1="110" y1="188" x2="220" y2="188" class="aux s6"/><text x="165.0" y="205" class="bn small tA s6" text-anchor="middle"><tspan class="num">2</tspan>টি পদ</text>
<line x1="350" y1="188" x2="460" y2="188" class="aux s6"/><text x="405.0" y="205" class="bn small tA s6" text-anchor="middle"><tspan class="num">2</tspan>টি পদ</text>
</svg>
:::

::: compare কোনটি মধ্যপদ?
| বিষয় | $n$ জোড় | $n$ বিজোড় |
|---|---|---|
| পদসংখ্যা $n+1$ | বিজোড় | জোড় |
| মধ্যপদ কয়টি | একটি | দুটি |
| কত তম পদ | $\left(\dfrac n2+1\right)$ তম | $\dfrac{n+1}{2}$ তম ও $\left(\dfrac{n+1}{2}+1\right)$ তম |
| $r$ এর মান | $\dfrac n2$ | $\dfrac{n-1}{2}$ ও $\dfrac{n+1}{2}$ |
| উদাহরণ | $n=10$ হলে $T_6$ | $n=9$ হলে $T_5$ ও $T_6$ |
:::

::: example বাড়তি উদাহরণ: মধ্যপদ নির্ণয়
মধ্যপদ নির্ণয় করো: (ক) $\left(x+\dfrac{2}{x}\right)^6$  (খ) $\left(2x+\dfrac{1}{x}\right)^7$

::: sol
**(ক)** $n=6$ জোড়, তাই মধ্যপদ একটি: $\left(\dfrac62+1\right)$ বা চতুর্থ পদ, $r=3$।
$$T_4={}^{6}C_{3}\,x^{3}\left(\frac{2}{x}\right)^3=20\cdot x^3\cdot\frac{8}{x^3}=160$$

**(খ)** $n=7$ বিজোড়, পদ $8$টি, তাই মধ্যপদ দুটি: চতুর্থ ($r=3$) ও পঞ্চম ($r=4$)।
$$\begin{aligned}
T_4 &= {}^{7}C_{3}\,(2x)^{4}\left(\frac1x\right)^3=35\cdot16x^4\cdot\frac{1}{x^3}=560x \\
T_5 &= {}^{7}C_{4}\,(2x)^{3}\left(\frac1x\right)^4=35\cdot8x^3\cdot\frac{1}{x^4}=\frac{280}{x}
\end{aligned}$$

**উত্তর:** (ক) $160$; (খ) $560x$ ও $\dfrac{280}{x}$
:::
:::

### অজানা ধ্রুবক ও অজানা ঘাত

কোনো পদের সহগ বলা থাকলে $T_{r+1}$ থেকে একটি সমীকরণ দাঁড়ায়। সেটি সমাধান করলেই অজানা মান মেলে।

::: example উদাহরণ ১০
$\left(k-\dfrac{x}{3}\right)^7$ এর বিস্তৃতিতে $k^3$ এর সহগ $560$।

**(ক)** $k=1$ হলে, চতুর্থ পদ পর্যন্ত বিস্তৃত করো।

**(খ)** $x$ এর মান নির্ণয় করো।

**(গ)** রাশিটির বিস্তৃতিতে $x^3$ এর সহগ $x^5$ এর সহগের $15$ গুণ হলে $k$ এর মান নির্ণয় করো।

::: sol
**(ক)** $k=1$ হলে রাশিটি $\left(1-\dfrac{x}{3}\right)^7$। $(1+y)^n$ এর সূত্রে $y=-\dfrac{x}{3}$, $n=7$ বসাই:

$$\begin{aligned}
\left(1-\frac{x}{3}\right)^7 &= 1+{}^{7}C_{1}\left(-\frac{x}{3}\right)+{}^{7}C_{2}\left(-\frac{x}{3}\right)^2+{}^{7}C_{3}\left(-\frac{x}{3}\right)^3+\cdots \\
&= 1-7\cdot\frac{x}{3}+21\cdot\frac{x^2}{9}-35\cdot\frac{x^3}{27}+\cdots \\
&= 1-\frac{7x}{3}+\frac{7x^2}{3}-\frac{35x^3}{27}+\cdots
\end{aligned}$$

**(খ)** সাধারণ পদ
$$T_{r+1}={}^{7}C_{r}\,k^{7-r}\left(-\frac{x}{3}\right)^r$$
$k^3$ এর জন্য $7-r=3$, অর্থাৎ $r=4$। তখন
$$T_5={}^{7}C_{4}\,k^3\left(-\frac{x}{3}\right)^4=35\cdot k^3\cdot\frac{x^4}{81}=\frac{35x^4}{81}\,k^3$$
শর্তমতে,
$$\begin{aligned}
\frac{35x^4}{81} &= 560 \\
x^4 &= \frac{560\times81}{35}=16\times81=1296 \\
x^2 &= 36 \qquad (x \text{ বাস্তব বলে } x^2=-36 \text{ সম্ভব নয়}) \\
x &= \pm6
\end{aligned}$$

**(গ)** একই সাধারণ পদে এবার $x$ এর ঘাত দেখি। $T_{r+1}$ এ $x$ এর ঘাত $r$।

$x^3$ এর জন্য $r=3$, সহগ
$${}^{7}C_{3}\,k^4\left(-\frac13\right)^3=-\frac{35k^4}{27}$$
$x^5$ এর জন্য $r=5$, সহগ
$${}^{7}C_{5}\,k^2\left(-\frac13\right)^5=-\frac{21k^2}{243}=-\frac{7k^2}{81}$$
$k=0$ হলে রাশিটিতে $k$ থাকেই না, শুধু $\left(-\dfrac x3\right)^7$ পড়ে থাকে; তখন সেটি আর দ্বিপদী নয়। তাই $k\neq0$ এবং $k^2$ দিয়ে ভাগ করা যায়। শর্তমতে,
$$\begin{aligned}
-\frac{35k^4}{27} &= 15\times\left(-\frac{7k^2}{81}\right) \\
\frac{k^4}{k^2} &= \frac{15\times7\times27}{81\times35} \qquad (k\neq0) \\
k^2 &= 1 \\
k &= \pm1
\end{aligned}$$

**উত্তর:** (ক) $1-\dfrac{7x}{3}+\dfrac{7x^2}{3}-\dfrac{35x^3}{27}+\cdots$; (খ) $x=\pm6$; (গ) $k=\pm1$

(পাঠ্যবইয়ে শুধু ধনাত্মক মান $x=6$ ও $k=1$ দেওয়া আছে। ঋণাত্মক মান দুটিও শর্ত পূরণ করে, কারণ সমীকরণে $x$ ও $k$ এর কেবল জোড় ঘাত আছে।)
:::
:::

::: warn জোড় ঘাতের সমীকরণে দুটি মূল
$x^4=1296$ বা $k^2=1$ থেকে বাস্তব মান দুটি করে আসে। "ধনাত্মক মান চাই" বলা না থাকলে $\pm$ দুটিই লেখো। কিন্তু $x^3=8$ এর মতো বিজোড় ঘাতে বাস্তব মান একটিই: $x=2$।
:::

::: example বাড়তি উদাহরণ: অজানা ঘাত $n$
**(ক)** $(1+2x)^n$ এর বিস্তৃতিতে $x^2$ এর সহগ $60$ হলে $n$ কত?

**(খ)** $(3+x)^n$ এর বিস্তৃতিতে তৃতীয় ও চতুর্থ পদের সহগ সমান হলে $n$ কত?

::: sol
**(ক)** $x^2$ আছে $T_3$ তে: $T_3={}^{n}C_{2}(2x)^2=4\cdot\dfrac{n(n-1)}{2}x^2=2n(n-1)x^2$। শর্তমতে,
$$\begin{aligned}
2n(n-1) &= 60 \\
n^2-n-30 &= 0 \\
(n-6)(n+5) &= 0
\end{aligned}$$
$n$ ধনাত্মক, তাই $n=6$।

**(খ)** $T_3={}^{n}C_{2}\,3^{n-2}x^2$ এবং $T_4={}^{n}C_{3}\,3^{n-3}x^3$। সহগ দুটি সমান:
$$\begin{aligned}
\frac{n(n-1)}{2!}\cdot3^{n-2} &= \frac{n(n-1)(n-2)}{3!}\cdot3^{n-3} \\
\frac{3}{2} &= \frac{n-2}{6} \qquad (\text{উভয়পক্ষকে } n(n-1)3^{n-3} \text{ দিয়ে ভাগ}) \\
n-2 &= 9 \\
n &= 11
\end{aligned}$$
চতুর্থ পদ থাকতে হলে $n\geq3$, তাই $n(n-1)\neq0$ এবং ভাগ করা বৈধ।

**উত্তর:** (ক) $n=6$; (খ) $n=11$
:::
:::

::: tip পাশাপাশি দুটি সহগের অনুপাত
$$\frac{{}^{n}C_{r+1}}{{}^{n}C_{r}}=\frac{n!}{(r+1)!\,(n-r-1)!}\times\frac{r!\,(n-r)!}{n!}=\frac{n-r}{r+1} \qquad (0\leq r<n)$$
পরপর পদের সহগ নিয়ে প্রশ্ন এলে পুরো ফ্যাক্টোরিয়াল না ভেঙে এই অনুপাত ব্যবহার করো। যেমন, ${}^{7}C_{3}=35$ জানলে ${}^{7}C_{4}=35\times\dfrac{7-3}{3+1}=35$।
:::

::: cards প্রশ্ন দেখে $r$ চেনো
- **$m$ তম পদ চাই**
  $r=m-1$ বসাও।
- **$x^k$ এর সহগ চাই**
  $T_{r+1}$ এ $x$ এর ঘাত $=k$ ধরে $r$ বের করো।
- **$x$ মুক্ত পদ চাই**
  $x$ এর ঘাত $=0$ ধরে $r$ বের করো।
- **মধ্যপদ চাই**
  $n$ জোড় হলে $r=\dfrac n2$; বিজোড় হলে $r=\dfrac{n-1}{2}$ ও $\dfrac{n+1}{2}$
- **ধ্রুবক বা $n$ চাই**
  সহগটি লিখে প্রদত্ত মান বা শর্তের সমান ধরো।
:::
