### দ্বিঘাত ফাংশন

::: concept ছুড়ে দেওয়া বলের পথ
বল তির্যকভাবে উপরে ছুড়লে সেটি ওঠে, এক জায়গায় সবচেয়ে উঁচুতে পৌঁছায়, তারপর একই রকম বাঁকে নামে। ওঠা ও নামার পথ দুটি যেন আয়নার প্রতিচ্ছবি। দ্বিঘাত ফাংশনের লেখচিত্রও এমন: একটি মোড়ের বিন্দু, আর তার দুই পাশ হুবহু মিলে যায়।
:::

::: formula দ্বিঘাত ফাংশন (Quadratic Function)
$$y=ax^2+bx+c \qquad (a,\ b,\ c \text{ বাস্তব সংখ্যা},\ a\ne 0)$$
$a=0$ হলে $x^2$ পদ থাকে না, ফাংশনটি তখন আর দ্বিঘাত নয়।
:::

::: example $y=x^2-4x-1$ এর লেখচিত্র (পাঠ্যবই পৃষ্ঠা ৩১-৩২)
$a=1$, $b=-4$, $c=-1$ নিলে $y=x^2-4x-1$। এর লেখচিত্র আঁকো।

::: sol
**ধাপ ১ (তালিকা):**

| $x$ | $x^2-4x-1$ | $y$ | বিন্দু |
|---|---|---|---|
| $-1$ | $1+4-1$ | $4$ | $(-1,4)$ |
| $0$ | $0-0-1$ | $-1$ | $(0,-1)$ |
| $1$ | $1-4-1$ | $-4$ | $(1,-4)$ |
| $2$ | $4-8-1$ | $-5$ | $(2,-5)$ |
| $3$ | $9-12-1$ | $-4$ | $(3,-4)$ |
| $4$ | $16-16-1$ | $-1$ | $(4,-1)$ |
| $5$ | $25-20-1$ | $4$ | $(5,4)$ |

**ধাপ ২ (বিন্দু ও বক্ররেখা):** প্রতি ঘর $=1$ একক ধরে সাতটি বিন্দু বসিয়ে মসৃণ বক্ররেখায় যোগ করি।

**কী দেখা গেল:** $y$ এর মান $4,-1,-4$ হয়ে $-5$ পর্যন্ত নামে, তারপর $-4,-1,4$ হয়ে ঠিক উল্টো ক্রমে ওঠে। তাই $x=2$ রেখাটি বক্ররেখাকে সমান দুই ভাগ করে, আর ক্ষুদ্রতম মান $-5$।
:::
:::

::: fig চিত্র: $y=x^2-4x-1$; ভাঁজরেখা $x=2$, সর্বনিম্ন বিন্দু $(2,-5)$
<svg viewBox="-6 -4 326 376" width="350" class="anim">
<path d="M22 22V346 M49 22V346 M76 22V346 M103 22V346 M130 22V346 M157 22V346 M184 22V346 M211 22V346 M238 22V346 M265 22V346 M292 22V346 M22 346H292 M22 319H292 M22 292H292 M22 265H292 M22 238H292 M22 211H292 M22 184H292 M22 157H292 M22 130H292 M22 103H292 M22 76H292 M22 49H292 M22 22H292" class="grid"/>
<rect x="18" y="69" width="51" height="16" class="fillW nostroke"/>
<rect x="45" y="204" width="51" height="16" class="fillW nostroke"/>
<rect x="48" y="285" width="51" height="16" class="fillW nostroke"/>
<rect x="164" y="324" width="51" height="16" class="fillW nostroke"/>
<rect x="192" y="285" width="51" height="16" class="fillW nostroke"/>
<rect x="218" y="215" width="51" height="16" class="fillW nostroke"/>
<rect x="245" y="69" width="44" height="16" class="fillW nostroke"/>
<rect x="162" y="37" width="37" height="16" class="fillW nostroke"/>
<line x1="16" y1="184" x2="300" y2="184" class="axis arrow2 s1"/>
<line x1="103" y1="352" x2="103" y2="14" class="axis arrow2 s1"/>
<text x="308" y="189" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="189" class="lbl s1" text-anchor="middle">X′</text>
<text x="115" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="117" y="358" class="lbl s1" text-anchor="middle">Y′</text>
<text x="114" y="199" class="lbl s1" text-anchor="middle">O</text>
<line x1="49" y1="181" x2="49" y2="187" class="axis s1"/>
<text x="49" y="199" class="num small s1" text-anchor="middle">−2</text>
<line x1="265" y1="181" x2="265" y2="187" class="axis s1"/>
<text x="265" y="199" class="num small s1" text-anchor="middle">6</text>
<line x1="100" y1="130" x2="106" y2="130" class="axis s1"/>
<text x="97" y="134" class="num small s1" text-anchor="end">2</text>
<line x1="100" y1="76" x2="106" y2="76" class="axis s1"/>
<text x="97" y="80" class="num small s1" text-anchor="end">4</text>
<circle cx="76" cy="76" r="3.2" class="dot s2"/>
<text x="68" y="81" class="num s2" text-anchor="end">(−1, 4)</text>
<circle cx="103" cy="211" r="3.2" class="dot s3"/>
<text x="95" y="216" class="num s3" text-anchor="end">(0, −1)</text>
<circle cx="130" cy="292" r="3.2" class="dot s4"/>
<text x="98" y="297" class="num s4" text-anchor="end">(1, −4)</text>
<circle cx="157" cy="319" r="3.2" class="dot s5"/>
<text x="165" y="336" class="num s5" text-anchor="start">(2, −5)</text>
<circle cx="184" cy="292" r="3.2" class="dot s6"/>
<text x="193" y="297" class="num s6" text-anchor="start">(3, −4)</text>
<circle cx="211" cy="211" r="3.2" class="dot s7"/>
<text x="219" y="227" class="num s7" text-anchor="start">(4, −1)</text>
<circle cx="238" cy="76" r="3.2" class="dot s8"/>
<text x="246" y="81" class="num s8" text-anchor="start">(5, 4)</text>
<path d="M68.4 28.5 Q157 609.5 245.6 28.5" pathLength="1" class="draw s9 sA thick"/>
<line x1="157" y1="343.3" x2="157" y2="30.1" class="dash hl s10"/>
<text x="163" y="49" class="num tB s10" text-anchor="start">x = 2</text>
</svg>
:::

::: cards দ্বিঘাত ফাংশনের লেখচিত্রের তিনটি বৈশিষ্ট্য
- **(ক) আকৃতি পরাবৃত্ত**
  $a>0$ হলে মুখ উপরে খোলা, $a<0$ হলে মুখ নিচে খোলা।
- **(খ) প্রতিসম**
  $y$ অক্ষের সমান্তরাল একটি রেখার সাপেক্ষে দুই পাশ সমান; $b=0$ হলে রেখাটি $y$ অক্ষ নিজেই।
- **(গ) একটি বিন্দুতে চরম মান**
  $a>0$ হলে সেখানে ক্ষুদ্রতম মান, $a<0$ হলে বৃহত্তম মান।
:::

**বৈশিষ্ট্যগুলো কেন সত্য?** পূর্ণবর্গ বানালেই বোঝা যায়:

$$\begin{aligned}
x^2-4x-1 &= (x^2-4x+4)-4-1 \\
&= (x-2)^2-5
\end{aligned}$$

$(x-2)^2$ কখনো ঋণাত্মক নয়, আর $x=2$ হলে শূন্য। তাই $y$ এর ক্ষুদ্রতম মান $-5$, $x=2$ বিন্দুতে। আবার $x=2+h$ ও $x=2-h$ দুটিতেই $(x-2)^2=h^2$, তাই $y$ সমান; এজন্যই ছবিটি $x=2$ রেখার দুই পাশে একরকম। সাধারণ ক্ষেত্রে একই কাজ করলে পাই:

::: formula ভাঁজরেখা ও মোড়ের বিন্দু
$$ax^2+bx+c=a\left(x+\frac{b}{2a}\right)^2+c-\frac{b^2}{4a}$$
প্রতিসাম্য রেখা $x=-\dfrac{b}{2a}$; এই $x$ এ ফাংশনের ক্ষুদ্রতম মান ($a>0$) বা বৃহত্তম মান ($a<0$) পাওয়া যায়।
:::

::: tip তালিকার মান বাছাই
আগে $x=-\dfrac{b}{2a}$ বের করো, তারপর তার দুই পাশে সমান দূরত্বে $x$ নাও। $y=x^2-4x-1$ এ $-\dfrac{-4}{2\cdot 1}=2$, তাই $-1$ থেকে $5$। দুই পাশের $y$ জোড়ায় জোড়ায় না মিললে হিসাবে ভুল আছে।
:::

::: warn বাঁকা রেখা রুলারে নয়
পাশাপাশি বিন্দুগুলো রুলার দিয়ে জুড়লে ভাঙা রেখা হয়, পরাবৃত্ত হয় না। মোড়ের কাছে গোলাকার রেখে খালি হাতে একটানে আঁকো।
:::

::: example বাড়তি উদাহরণ ৩ (নিচে খোলা পরাবৃত্ত)
$y=-x^2+2x+3$ এর লেখচিত্র এঁকে প্রতিসাম্য রেখা ও বৃহত্তম মান লেখো।

::: sol
$a=-1$, $b=2$, তাই প্রতিসাম্য রেখা $x=-\dfrac{2}{2(-1)}=1$। এর দুই পাশে মান নিই:

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ | $4$ |
|---|---|---|---|---|---|---|---|
| $y$ | $-5$ | $0$ | $3$ | $4$ | $3$ | $0$ | $-5$ |

$a<0$, তাই মুখ নিচের দিকে খোলা। আবার
$$-x^2+2x+3=4-(x-1)^2\le 4$$

**উত্তর:** প্রতিসাম্য রেখা $x=1$; বৃহত্তম মান $4$, যা $(1,4)$ বিন্দুতে পাওয়া যায়।

::: fig চিত্র: $y=-x^2+2x+3$
<svg viewBox="-6 -4 326 349" width="290" class="anim">
<path d="M22 22V319 M49 22V319 M76 22V319 M103 22V319 M130 22V319 M157 22V319 M184 22V319 M211 22V319 M238 22V319 M265 22V319 M292 22V319 M22 319H292 M22 292H292 M22 265H292 M22 238H292 M22 211H292 M22 184H292 M22 157H292 M22 130H292 M22 103H292 M22 76H292 M22 49H292 M22 22H292" class="grid"/>
<rect x="11" y="285" width="58" height="16" class="fillW nostroke"/>
<rect x="46" y="139" width="51" height="16" class="fillW nostroke"/>
<rect x="79" y="61" width="44" height="16" class="fillW nostroke"/>
<rect x="166" y="31" width="44" height="16" class="fillW nostroke"/>
<rect x="191" y="64" width="44" height="16" class="fillW nostroke"/>
<rect x="218" y="139" width="44" height="16" class="fillW nostroke"/>
<rect x="245" y="285" width="51" height="16" class="fillW nostroke"/>
<rect x="162" y="231" width="37" height="16" class="fillW nostroke"/>
<line x1="16" y1="157" x2="300" y2="157" class="axis arrow2 s1"/>
<line x1="130" y1="325" x2="130" y2="14" class="axis arrow2 s1"/>
<text x="308" y="162" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="162" class="lbl s1" text-anchor="middle">X′</text>
<text x="142" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="144" y="331" class="lbl s1" text-anchor="middle">Y′</text>
<text x="121" y="172" class="lbl s1" text-anchor="middle">O</text>
<line x1="49" y1="154" x2="49" y2="160" class="axis s1"/>
<text x="49" y="172" class="num small s1" text-anchor="middle">−3</text>
<line x1="184" y1="154" x2="184" y2="160" class="axis s1"/>
<text x="184" y="172" class="num small s1" text-anchor="middle">2</text>
<line x1="265" y1="154" x2="265" y2="160" class="axis s1"/>
<text x="265" y="172" class="num small s1" text-anchor="middle">5</text>
<line x1="127" y1="211" x2="133" y2="211" class="axis s1"/>
<text x="124" y="215" class="num small s1" text-anchor="end">−2</text>
<line x1="127" y1="265" x2="133" y2="265" class="axis s1"/>
<text x="124" y="269" class="num small s1" text-anchor="end">−4</text>
<circle cx="76" cy="292" r="3.2" class="dot s2"/>
<text x="68" y="297" class="num s2" text-anchor="end">(−2, −5)</text>
<circle cx="103" cy="157" r="3.2" class="dot s3"/>
<text x="96" y="151" class="num s3" text-anchor="end">(−1, 0)</text>
<circle cx="130" cy="76" r="3.2" class="dot s4"/>
<text x="122" y="73" class="num s4" text-anchor="end">(0, 3)</text>
<circle cx="157" cy="49" r="3.2" class="dot s5"/>
<text x="167" y="43" class="num s5" text-anchor="start">(1, 4)</text>
<circle cx="184" cy="76" r="3.2" class="dot s6"/>
<text x="192" y="76" class="num s6" text-anchor="start">(2, 3)</text>
<circle cx="211" cy="157" r="3.2" class="dot s7"/>
<text x="219" y="151" class="num s7" text-anchor="start">(3, 0)</text>
<circle cx="238" cy="292" r="3.2" class="dot s8"/>
<text x="246" y="297" class="num s8" text-anchor="start">(4, −5)</text>
<path d="M72.5 313.5 Q157 -215.5 241.5 313.5" pathLength="1" class="draw s9 sB thick"/>
<line x1="157" y1="316.3" x2="157" y2="24.7" class="dash aux s10"/>
<text x="163" y="243" class="num tA s10" text-anchor="start">x = 1</text>
</svg>
:::
:::
:::

### বৃত্তের লেখচিত্র

::: concept খুঁটিতে বাঁধা গরু
$r$ মিটার দড়িতে খুঁটির সাথে বাঁধা গরু দড়ি টানটান রেখে ঘুরলে বৃত্ত তৈরি হয়, কারণ খুঁটি থেকে তার দূরত্ব সবসময় $r$। বৃত্তের সমীকরণ এই কথাটিই লেখে: "$(x,y)$ থেকে কেন্দ্রের দূরত্ব $r$।"
:::

::: formula বৃত্তের সমীকরণ
$p$, $q$, $r$ ধ্রুবক এবং $r\ne 0$ হলে $R$ এ
$$S=\{(x,y):(x-p)^2+(y-q)^2=r^2\}$$
অন্বয়ের লেখচিত্র একটি বৃত্ত, যার **কেন্দ্র** $(p,q)$ ও **ব্যাসার্ধ** $r$ (দৈর্ঘ্য বলে $r>0$ ধরা হয়)।

কেন্দ্র মূলবিন্দু হলে সমীকরণটি $x^2+y^2=r^2$।
:::

::: fig চিত্র: সমকোণী ত্রিভুজ থেকে বৃত্তের সমীকরণ
<svg viewBox="-6 -4 392 364" width="340" class="anim">
<path d="M22 14V334 M62 14V334 M102 14V334 M142 14V334 M182 14V334 M222 14V334 M262 14V334 M302 14V334 M342 14V334 M22 334H358 M22 294H358 M22 254H358 M22 214H358 M22 174H358 M22 134H358 M22 94H358 M22 54H358 M22 14H358" class="grid"/>
<line x1="16" y1="294" x2="366" y2="294" class="axis arrow2 s1"/>
<line x1="62" y1="340" x2="62" y2="14" class="axis arrow2 s1"/>
<text x="374" y="299" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="299" class="lbl s1" text-anchor="middle">X′</text>
<text x="74" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="76" y="346" class="lbl s1" text-anchor="middle">Y′</text>
<text x="53" y="309" class="lbl s1" text-anchor="middle">O</text>
<circle cx="202" cy="154" r="3.2" class="dot s2"/>
<text x="194" y="170" class="lbl s2" text-anchor="end">C(p, q)</text>
<circle cx="202" cy="154" r="120" pathLength="1" class="draw s4 sA thick"/>
<line x1="202" y1="154" x2="274" y2="58" pathLength="1" class="draw hl s3 thick"/>
<circle cx="274" cy="58" r="3.2" class="dot s3"/>
<text x="282" y="52" class="lbl s3" text-anchor="start">P(x, y)</text>
<text x="232" y="99" class="lbl tB s3" text-anchor="end">r</text>
<line x1="202" y1="154" x2="274" y2="154" pathLength="1" class="draw aux s5"/>
<line x1="274" y1="154" x2="274" y2="58" pathLength="1" class="draw aux s6"/>
<path d="M265 154 v-9 h9" class="thin s6"/>
<text x="238" y="170" class="lbl tA s5" text-anchor="middle">x − p</text>
<text x="270" y="133" class="lbl tA s6" text-anchor="end">y − q</text>
</svg>
:::

**কেন?** ছবির সমকোণী ত্রিভুজের দুই বাহুর দৈর্ঘ্য $\lvert x-p\rvert$ ও $\lvert y-q\rvert$, অতিভুজ $CP=r$। পিথাগোরাসের উপপাদ্য অনুযায়ী $(x-p)^2+(y-q)^2=r^2$।

::: compare বিন্দু বসিয়ে আঁকা, না কম্পাসে?
| বিষয় | বিন্দু বসিয়ে | কম্পাস দিয়ে |
|---|---|---|
| কখন | যেকোনো অন্বয়, যার সমাধান অসীমসংখ্যক | লেখচিত্র বৃত্ত হলে |
| কী লাগে | যথেষ্ট সংখ্যক বিন্দু, যাতে আকৃতি স্পষ্ট হয় | শুধু কেন্দ্র ও ব্যাসার্ধ |
| সুবিধা | সব ক্ষেত্রে চলে | দ্রুত, সহজ ও সুন্দর |
:::

::: warn চিহ্ন ও বর্গ
- $(x-2)^2+(y+1)^2=9$ এর কেন্দ্র $(2,-1)$, $(-2,1)$ নয়; কারণ $y+1=y-(-1)$।
- ডান পাশে থাকে $r^2$। তাই ব্যাসার্ধ $9$ নয়, $\sqrt9=3$।
- দুই অক্ষে একই একক নাও, নইলে তালিকার বিন্দুগুলো চ্যাপ্টা আকৃতি দেবে।
:::

::: example উদাহরণ ৩৫
$S=\{(x,y): x^2+y^2=16\}$ এর লেখচিত্র আঁকো।

::: sol
$$\begin{aligned}
x^2+y^2 &= 16 \\
(x-0)^2+(y-0)^2 &= 4^2
\end{aligned}$$
$(x-p)^2+(y-q)^2=r^2$ এর সাথে তুলনা করে $p=0$, $q=0$, $r=4$। তাই $S$ এর লেখচিত্র একটি বৃত্ত, কেন্দ্র $(0,0)$ ও ব্যাসার্ধ $4$।

**আঁকা:** প্রতি ঘর $=1$ একক ধরে কম্পাসের কাঁটা $O$ তে বসাই, $4$ ঘর ফাঁক করে বৃত্ত আঁকি।

**যাচাই:** $(4,0)$, $(-4,0)$, $(0,4)$, $(0,-4)$ প্রতিটিতে $x^2+y^2=16$, তাই চারটিই বৃত্তের উপর থাকবে।

::: fig চিত্র: $x^2+y^2=16$, কেন্দ্র $(0,0)$, ব্যাসার্ধ $4$
<svg viewBox="-6 -4 344 340" width="330" class="anim">
<path d="M22 22V310 M46 22V310 M70 22V310 M94 22V310 M118 22V310 M142 22V310 M166 22V310 M190 22V310 M214 22V310 M238 22V310 M262 22V310 M286 22V310 M310 22V310 M22 310H310 M22 286H310 M22 262H310 M22 238H310 M22 214H310 M22 190H310 M22 166H310 M22 142H310 M22 118H310 M22 94H310 M22 70H310 M22 46H310 M22 22H310" class="grid"/>
<rect x="267" y="147" width="44" height="16" class="fillW nostroke"/>
<rect x="172" y="51" width="44" height="16" class="fillW nostroke"/>
<rect x="76" y="147" width="51" height="16" class="fillW nostroke"/>
<rect x="172" y="267" width="51" height="16" class="fillW nostroke"/>
<rect x="230.6" y="69.2" width="37" height="16" class="fillW nostroke"/>
<line x1="16" y1="166" x2="318" y2="166" class="axis arrow2 s1"/>
<line x1="166" y1="316" x2="166" y2="14" class="axis arrow2 s1"/>
<text x="326" y="171" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="171" class="lbl s1" text-anchor="middle">X′</text>
<text x="178" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="180" y="322" class="lbl s1" text-anchor="middle">Y′</text>
<text x="156" y="181" class="lbl s1" text-anchor="middle">O</text>
<line x1="46" y1="163" x2="46" y2="169" class="axis s1"/>
<text x="46" y="181" class="num small s1" text-anchor="middle">−5</text>
<line x1="118" y1="163" x2="118" y2="169" class="axis s1"/>
<text x="118" y="181" class="num small s1" text-anchor="middle">−2</text>
<line x1="214" y1="163" x2="214" y2="169" class="axis s1"/>
<text x="214" y="181" class="num small s1" text-anchor="middle">2</text>
<line x1="286" y1="163" x2="286" y2="169" class="axis s1"/>
<text x="286" y="181" class="num small s1" text-anchor="middle">5</text>
<line x1="163" y1="214" x2="169" y2="214" class="axis s1"/>
<text x="160" y="218" class="num small s1" text-anchor="end">−2</text>
<line x1="163" y1="118" x2="169" y2="118" class="axis s1"/>
<text x="160" y="122" class="num small s1" text-anchor="end">2</text>
<circle cx="166" cy="166" r="3.2" class="dot s2"/>
<circle cx="166" cy="166" r="96" pathLength="1" class="draw s4 sA thick"/>
<g class="s3"><g><line x1="166" y1="166" x2="223.6" y2="89.2" class="hl"/><circle cx="223.6" cy="89.2" r="3.2" class="dot"/><animateTransform attributeName="transform" type="rotate" from="0 166 166" to="-360 166 166" dur="9s" repeatCount="indefinite"/></g></g>
<circle cx="262" cy="166" r="3.2" class="dot s5"/>
<text x="268" y="159" class="num s5" text-anchor="start">(4, 0)</text>
<circle cx="166" cy="70" r="3.2" class="dot s5"/>
<text x="173" y="63" class="num s5" text-anchor="start">(0, 4)</text>
<circle cx="70" cy="166" r="3.2" class="dot s5"/>
<text x="77" y="159" class="num s5" text-anchor="start">(−4, 0)</text>
<circle cx="166" cy="262" r="3.2" class="dot s5"/>
<text x="173" y="279" class="num s5" text-anchor="start">(0, −4)</text>
<text x="231.6" y="81.2" class="num tB s4" text-anchor="start">r = 4</text>
</svg>
:::
:::
:::

**বৃত্ত কি ফাংশন?** না। $x^2+y^2=16$ এ $x=0$ বসালে $y^2=16$, অর্থাৎ $y=4$ বা $y=-4$; একই $x$ এর দুটি $y$। তবে $y$ কে আলাদা করলে $y=\pm\sqrt{16-x^2}$। উপরের অর্ধেক $y=\sqrt{16-x^2}$ এবং নিচের অর্ধেক $y=-\sqrt{16-x^2}$ আলাদাভাবে একেকটি ফাংশন, দুটিরই ডোমেন $-4\le x\le 4$।

::: example বাড়তি উদাহরণ ৪ (কেন্দ্র মূলবিন্দুতে নয়)
$x^2+y^2-4x+2y-4=0$ অন্বয়ের লেখচিত্র আঁকো।

::: sol
$x$ ও $y$ এর পদ আলাদা করে পূর্ণবর্গ বানাই:
$$\begin{aligned}
x^2-4x+y^2+2y &= 4 \\
(x^2-4x+4)+(y^2+2y+1) &= 4+4+1 \\
(x-2)^2+(y+1)^2 &= 9 \\
(x-2)^2+\{y-(-1)\}^2 &= 3^2
\end{aligned}$$
কেন্দ্র $(2,-1)$, ব্যাসার্ধ $3$। কেন্দ্র বসিয়ে কম্পাসে $3$ ঘর নিয়ে বৃত্ত আঁকি।

**যাচাই:** $(5,-1)$ বসালে $25+1-20-2-4=0$, ঠিক আছে।

::: fig চিত্র: $(x-2)^2+(y+1)^2=9$
<svg viewBox="-6 -4 326 322" width="320" class="anim">
<path d="M22 22V292 M49 22V292 M76 22V292 M103 22V292 M130 22V292 M157 22V292 M184 22V292 M211 22V292 M238 22V292 M265 22V292 M292 22V292 M22 292H292 M22 265H292 M22 238H292 M22 211H292 M22 184H292 M22 157H292 M22 130H292 M22 103H292 M22 76H292 M22 49H292 M22 22H292" class="grid"/>
<rect x="125.5" y="162" width="51" height="16" class="fillW nostroke"/>
<rect x="193" y="161" width="9" height="16" class="fillW nostroke"/>
<rect x="244" y="150" width="51" height="16" class="fillW nostroke"/>
<rect x="163" y="58" width="44" height="16" class="fillW nostroke"/>
<rect x="13" y="150" width="58" height="16" class="fillW nostroke"/>
<rect x="163" y="243" width="51" height="16" class="fillW nostroke"/>
<line x1="16" y1="130" x2="300" y2="130" class="axis arrow2 s1"/>
<line x1="103" y1="298" x2="103" y2="14" class="axis arrow2 s1"/>
<text x="308" y="135" class="lbl s1" text-anchor="middle">X</text>
<text x="7" y="135" class="lbl s1" text-anchor="middle">X′</text>
<text x="115" y="15" class="lbl s1" text-anchor="middle">Y</text>
<text x="117" y="304" class="lbl s1" text-anchor="middle">Y′</text>
<text x="113" y="145" class="lbl s1" text-anchor="middle">O</text>
<line x1="49" y1="127" x2="49" y2="133" class="axis s1"/>
<text x="49" y="145" class="num small s1" text-anchor="middle">−2</text>
<line x1="157" y1="127" x2="157" y2="133" class="axis s1"/>
<text x="157" y="145" class="num small s1" text-anchor="middle">2</text>
<line x1="211" y1="127" x2="211" y2="133" class="axis s1"/>
<text x="211" y="145" class="num small s1" text-anchor="middle">4</text>
<line x1="265" y1="127" x2="265" y2="133" class="axis s1"/>
<text x="265" y="145" class="num small s1" text-anchor="middle">6</text>
<line x1="100" y1="265" x2="106" y2="265" class="axis s1"/>
<text x="97" y="269" class="num small s1" text-anchor="end">−5</text>
<line x1="100" y1="49" x2="106" y2="49" class="axis s1"/>
<text x="97" y="53" class="num small s1" text-anchor="end">3</text>
<circle cx="157" cy="157" r="3.2" class="dot s2"/>
<text x="151" y="174" class="num s2" text-anchor="middle">(2, −1)</text>
<line x1="157" y1="157" x2="238" y2="157" pathLength="1" class="draw hl s3"/>
<text x="197.5" y="173" class="num tB s3" text-anchor="middle">3</text>
<circle cx="157" cy="157" r="81" pathLength="1" class="draw s4 sA thick"/>
<circle cx="238" cy="157" r="3.2" class="dot s5"/>
<text x="245" y="162" class="num s5" text-anchor="start">(5, −1)</text>
<circle cx="157" cy="76" r="3.2" class="dot s5"/>
<text x="164" y="70" class="num s5" text-anchor="start">(2, 2)</text>
<circle cx="76" cy="157" r="3.2" class="dot s5"/>
<text x="70" y="162" class="num s5" text-anchor="end">(−1, −1)</text>
<circle cx="157" cy="238" r="3.2" class="dot s5"/>
<text x="164" y="255" class="num s5" text-anchor="start">(2, −4)</text>
</svg>
:::
:::
:::

::: compare তিন রকম লেখচিত্র পাশাপাশি
| বৈশিষ্ট্য | $y=3x+2$ | $y=x^2-4x-1$ | $x^2+y^2=16$ |
|---|---|---|---|
| আকৃতি | সরলরেখা | পরাবৃত্ত | বৃত্ত |
| আঁকার উপায় | $2$-$3$টি বিন্দু, রুলার | মোড়ের দুই পাশে বিন্দু, মসৃণ রেখা | কেন্দ্র ও ব্যাসার্ধ, কম্পাস |
| ডোমেন | $R$ | $R$ | $-4\le x\le 4$ |
| রেঞ্জ | $R$ | $y\ge -5$ | $-4\le y\le 4$ |
| ফাংশন? | হ্যাঁ | হ্যাঁ | না |
| এক-এক? | হ্যাঁ | না, $f(0)=f(4)$ | ফাংশনই নয় |
:::
