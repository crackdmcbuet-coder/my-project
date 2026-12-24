### বহুপদীকে বহুপদী দ্বারা গুণ (পাঠ্যবই ৪.৫)

::: concept আগে সংখ্যায় দেখি: $13\times12$
$13=10+3$ আর $12=10+2$। একটি আয়তের এক ধার $13$, অন্য ধার $12$ ভাবো। দুই ধার এভাবে ভেঙে আয়তটিকে চার ঘরে ভাগ করলে মোট ক্ষেত্রফল পাই
$$10\times10+3\times10+10\times2+3\times2=100+30+20+6=156$$
খাতায় $13\times12$ করলেও $156$ আসে। গুণ্যের **প্রতিটি** অংশ গুণকের **প্রতিটি** অংশের সাথে একবার করে গুণ হয়েছে; তাই ছোট গুণ $2\times2=4$টি।
:::

::: fig চিত্র: $(a+b)(c+d)$ — চারটি তীর মানে চারটি ছোট গুণ
<svg viewBox="0 0 440 230" width="410" class="anim">
<text x="100" y="105" class="lbl big" text-anchor="middle">a</text>
<text x="140" y="105" class="num big" text-anchor="middle">+</text>
<text x="180" y="105" class="lbl big" text-anchor="middle">b</text>
<text x="220" y="105" class="num big" text-anchor="middle">×</text>
<text x="260" y="105" class="lbl big" text-anchor="middle">c</text>
<text x="300" y="105" class="num big" text-anchor="middle">+</text>
<text x="340" y="105" class="lbl big" text-anchor="middle">d</text>
<text x="82" y="105" class="num big" text-anchor="middle">(</text>
<text x="198" y="105" class="num big" text-anchor="middle">)</text>
<text x="242" y="105" class="num big" text-anchor="middle">(</text>
<text x="358" y="105" class="num big" text-anchor="middle">)</text>
<path d="M 100 82 Q 180 24 260 78" class="sA arrow s1"/>
<path d="M 180 82 Q 215 56 249 86" class="sB arrow s2"/>
<path d="M 100 116 Q 220 200 342 120" class="sC arrow s3"/>
<path d="M 180 116 Q 254 156 330 112" class="sD arrow s4"/>
<text x="80" y="212" class="lbl tA b s1" text-anchor="middle">ac</text>
<text x="125" y="212" class="num s2" text-anchor="middle">+</text>
<text x="170" y="212" class="lbl tB b s2" text-anchor="middle">bc</text>
<text x="215" y="212" class="num s3" text-anchor="middle">+</text>
<text x="260" y="212" class="lbl tC b s3" text-anchor="middle">ad</text>
<text x="305" y="212" class="num s4" text-anchor="middle">+</text>
<text x="350" y="212" class="lbl tD b s4" text-anchor="middle">bd</text>
</svg>
:::

::: formula বহুপদী × বহুপদী
$$(a+b)(c+d)=(a+b)c+(a+b)d=ac+bc+ad+bd$$
- গুণ্যের প্রত্যেক পদকে গুণকের প্রত্যেক পদ দিয়ে আলাদা আলাদা গুণ করতে হয়।
- সদৃশ পদ নিচে নিচে সাজিয়ে, চিহ্নযুক্ত রাশির নিয়মে যোগ করতে হয়।
- বিসদৃশ পদ আলাদা কলামে থাকে এবং গুণফলে আলাদাভাবেই বসে।
:::

**কেন সত্য?** $(a+b)$ কে একটি প্যাকেট ভাবো। বণ্টনবিধি অনুসারে প্যাকেটটি একবার $c$ দিয়ে, একবার $d$ দিয়ে গুণ হলো। এরপর প্রতিটি প্যাকেট খুলে আবার বণ্টনবিধি লাগালেই চারটি পদ।

::: steps নিচে নিচে গুণের নিয়ম
1. **প্রথম সারি:** গুণকের প্রথম পদ দিয়ে গুণ্যের সব পদকে গুণ করে লেখো।
2. **দ্বিতীয় সারি:** গুণকের দ্বিতীয় পদ দিয়ে আবার গুণ্যের সব পদকে গুণ করো। সদৃশ পদ যেন একই কলামে পড়ে। গুণকে তৃতীয় পদ থাকলে তৃতীয় সারি হবে।
3. **যোগ:** কলাম ধরে বীজগণিতীয় যোগ করো। যোগফলই নির্ণেয় গুণফল।
:::

::: example উদাহরণ ৮
$3x+2y$ কে $x+y$ দ্বারা গুণ করো।

::: sol
$$\def\arraystretch{1.4}\begin{array}{rrr|l}
3x & {}+2y & & \text{গুণ্য} \\
x & {}+y & & \text{গুণক} \\ \hline
3x^2 & {}+2xy & & x\text{ দ্বারা গুণ} \\
 & {}+3xy & {}+2y^2 & y\text{ দ্বারা গুণ} \\ \hline
3x^2 & {}+5xy & {}+2y^2 & \text{যোগ করে}
\end{array}$$

$2xy$ ও $3xy$ সদৃশ, তাই একই কলামে রেখে যোগ করেছি।

**উত্তর:** $3x^2+5xy+2y^2$

**ঘরের ছক দিয়ে মিলিয়ে দেখা:** একটি আয়তের এক ধার $3x+2y$, অন্য ধার $x+y$। চার ঘরের ক্ষেত্রফলের যোগফলই পুরো আয়তের ক্ষেত্রফল।

::: fig চিত্র: $(3x+2y)(x+y)$ এর ঘরের ছক
<svg viewBox="0 0 420 220" width="380" class="anim">
<rect x="65" y="45" width="210" height="70" class="fillA sA s2"/>
<rect x="275" y="45" width="100" height="70" class="fillB sB s3"/>
<rect x="65" y="115" width="210" height="50" class="fillB sB s4"/>
<rect x="275" y="115" width="100" height="50" class="fillC sC s5"/>
<text x="170" y="33" class="lbl s1" text-anchor="middle">3x</text>
<text x="325" y="33" class="lbl s1" text-anchor="middle">2y</text>
<text x="47" y="85" class="lbl s1" text-anchor="middle">x</text>
<text x="47" y="145" class="lbl s1" text-anchor="middle">y</text>
<text x="170" y="85" class="lbl s2" text-anchor="middle">3x²</text>
<text x="325" y="85" class="lbl s3" text-anchor="middle">2xy</text>
<text x="170" y="145" class="lbl s4" text-anchor="middle">3xy</text>
<text x="325" y="145" class="lbl s5" text-anchor="middle">2y²</text>
<text x="220" y="200" class="lbl b s6" text-anchor="middle">3x² + (2xy + 3xy) + 2y² = 3x² + 5xy + 2y²</text>
</svg>
:::

কমলা ঘর দুটি সদৃশ পদ: $2xy+3xy=5xy$।
:::
:::

::: tip উত্তর যাচাইয়ের সহজ উপায়
চলকের জায়গায় ছোট সংখ্যা বসাও। উদাহরণ ৮-এ $x=1,\ y=2$ নিলে
গুণ্য $\times$ গুণক $=(3+4)(1+2)=21$, আর গুণফল $3+10+8=21$। মিলেছে। না মিললে নিশ্চিত কোথাও ভুল আছে; মিললে ঠিক হওয়ার সম্ভাবনা খুব বেশি।
:::

::: example উদাহরণ ৯
$a^2-2ab+b^2$ কে $a-b$ দ্বারা গুণ করো।

::: sol
গুণকের দ্বিতীয় পদ $-b$; চিহ্নসহ গুণ করব। যেমন $(-2ab)\times(-b)=+2ab^2$।

$$\def\arraystretch{1.4}\begin{array}{rrrr|l}
a^2 & {}-2ab & {}+b^2 & & \text{গুণ্য} \\
a & {}-b & & & \text{গুণক} \\ \hline
a^3 & {}-2a^2b & {}+ab^2 & & a\text{ দ্বারা গুণ} \\
 & {}-a^2b & {}+2ab^2 & {}-b^3 & -b\text{ দ্বারা গুণ} \\ \hline
a^3 & {}-3a^2b & {}+3ab^2 & {}-b^3 & \text{যোগ করে}
\end{array}$$

কলামের যোগ: $-2a^2b-a^2b=-3a^2b$ এবং $ab^2+2ab^2=3ab^2$।

**উত্তর:** $a^3-3a^2b+3ab^2-b^3$
:::
:::

::: example উদাহরণ ১০
$2x^2+3x-4$ কে $3x^2-4x-5$ দ্বারা গুণ করো।

::: sol
গুণকে তিনটি পদ, তাই গুণের সারিও তিনটি। প্রতি নতুন সারি এক কলাম ডানে সরে শুরু হয়।

$$\def\arraystretch{1.4}\begin{array}{rrrrr|l}
2x^2 & {}+3x & {}-4 & & & \text{গুণ্য} \\
3x^2 & {}-4x & {}-5 & & & \text{গুণক} \\ \hline
6x^4 & {}+9x^3 & {}-12x^2 & & & 3x^2\text{ দ্বারা গুণ} \\
 & {}-8x^3 & {}-12x^2 & {}+16x & & -4x\text{ দ্বারা গুণ} \\
 & & {}-10x^2 & {}-15x & {}+20 & -5\text{ দ্বারা গুণ} \\ \hline
6x^4 & {}+x^3 & {}-34x^2 & {}+x & {}+20 & \text{যোগ করে}
\end{array}$$

কলাম ধরে যোগ:

- $x^3$: $9-8=1$
- $x^2$: $-12-12-10=-34$
- $x$: $16-15=1$

**উত্তর:** $6x^4+x^3-34x^2+x+20$

**যাচাই:** $x=1$ হলে $(2+3-4)(3-4-5)=1\times(-6)=-6$; আর $6+1-34+1+20=-6$। মিলেছে।
:::
:::

::: compare দুই রকম গুণের তুলনা
| বিষয় | বহুপদী × একপদী | বহুপদী × বহুপদী |
|---|---|---|
| গুণের সারি | $1$টি | গুণকের যত পদ, তত সারি |
| ছোট গুণের সংখ্যা | গুণ্যের পদসংখ্যা | গুণ্যের পদসংখ্যা $\times$ গুণকের পদসংখ্যা |
| শেষে সদৃশ পদ যোগ | সাধারণত লাগে না | প্রায়ই লাগে |
| উদাহরণ | $(a+b)m=am+bm$ | $(a+b)(c+d)=ac+bc+ad+bd$ |
:::

::: warn
- **শুধু প্রথমে-প্রথমে, শেষে-শেষে গুণ:** $(x+7)(x+9)\neq x^2+63$। মাঝের $7x$ ও $9x$ বাদ পড়ে গেছে।
- **গুণকের চিহ্ন ফেলে দেওয়া:** $a-b$ দিয়ে গুণের দ্বিতীয় সারি $-b$ দিয়ে হবে, $b$ দিয়ে নয়।
- **কলাম গুলিয়ে ফেলা:** $x^3$ এর নিচে $x^2$ লিখলে ভুল পদ যোগ হয়ে যায়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫৫)
১ম রাশিকে ২য় রাশি দ্বারা গুণ করো:

(ক) $x+7,\ x+9$

(খ) $a^2-ab+b^2,\ 3a+4b$

(গ) $x^2-x+1,\ 1+x+x^2$

::: sol
**(ক)**
$$\def\arraystretch{1.4}\begin{array}{rrr|l}
x & {}+7 & & \text{গুণ্য} \\
x & {}+9 & & \text{গুণক} \\ \hline
x^2 & {}+7x & & x\text{ দ্বারা গুণ} \\
 & {}+9x & {}+63 & 9\text{ দ্বারা গুণ} \\ \hline
x^2 & {}+16x & {}+63 & \text{যোগ করে}
\end{array}$$
**উত্তর:** $x^2+16x+63$

<div style="break-after:avoid">

**(খ)**

</div>

$$\def\arraystretch{1.4}\begin{array}{rrrr|l}
a^2 & {}-ab & {}+b^2 & & \text{গুণ্য} \\
3a & {}+4b & & & \text{গুণক} \\ \hline
3a^3 & {}-3a^2b & {}+3ab^2 & & 3a\text{ দ্বারা গুণ} \\
 & {}+4a^2b & {}-4ab^2 & {}+4b^3 & 4b\text{ দ্বারা গুণ} \\ \hline
3a^3 & {}+a^2b & {}-ab^2 & {}+4b^3 & \text{যোগ করে}
\end{array}$$
**উত্তর:** $3a^3+a^2b-ab^2+4b^3$

**(গ)** গুণককে আগে বড় ঘাত থেকে ছোট ঘাতে সাজাই: $1+x+x^2=x^2+x+1$।
$$\def\arraystretch{1.4}\begin{array}{rrrrr|l}
x^2 & {}-x & {}+1 & & & \text{গুণ্য} \\
x^2 & {}+x & {}+1 & & & \text{গুণক} \\ \hline
x^4 & {}-x^3 & {}+x^2 & & & x^2\text{ দ্বারা গুণ} \\
 & {}+x^3 & {}-x^2 & {}+x & & x\text{ দ্বারা গুণ} \\
 & & {}+x^2 & {}-x & {}+1 & 1\text{ দ্বারা গুণ} \\ \hline
x^4 & {}+0 & {}+x^2 & {}+0 & {}+1 & \text{যোগ করে}
\end{array}$$
$x^3$ ও $x$ এর কলাম কেটে গিয়ে $0$ হলো।

**উত্তর:** $x^4+x^2+1$
:::
:::

### একসাথে বিয়োগ, গুণ ও ভাগ: সৃজনশীল ধাঁচ

নিচের প্রশ্নের (গ) অংশে লম্বা ভাগ করতে হয় না। গুণ আর ভাগ একে অন্যের উল্টো: $5\times3=15$ জানা থাকলে $15\div5=3$ সঙ্গে সঙ্গে বলা যায়। একইভাবে $A\times B=C$ জানা থাকলে $C\div A=B$ (যখন $A\neq0$)।

::: example উদাহরণ ১০ (১)
$A=x^2-xy+y^2$, $B=x^2+xy+y^2$ এবং $C=x^4+x^2y^2+y^4$।

(ক) $A-B=$ কত?

(খ) $A$ ও $B$ এর গুণফল নির্ণয় করো।

(গ) দেখাও যে, $(C\div A)/B=1$

::: sol
**(ক)** বিয়োগের সময় $B$ এর প্রতিটি পদের চিহ্ন বদলায়।
$$\begin{aligned}
A-B &= (x^2-xy+y^2)-(x^2+xy+y^2) \\
&= x^2-xy+y^2-x^2-xy-y^2 \\
&= -2xy
\end{aligned}$$
**উত্তর:** $-2xy$

<div style="break-after:avoid">

**(খ)**

</div>

$$\def\arraystretch{1.4}\begin{array}{rrrrr|l}
x^2 & {}-xy & {}+y^2 & & & A \\
x^2 & {}+xy & {}+y^2 & & & B \\ \hline
x^4 & {}-x^3y & {}+x^2y^2 & & & x^2\text{ দ্বারা গুণ} \\
 & {}+x^3y & {}-x^2y^2 & {}+xy^3 & & xy\text{ দ্বারা গুণ} \\
 & & {}+x^2y^2 & {}-xy^3 & {}+y^4 & y^2\text{ দ্বারা গুণ} \\ \hline
x^4 & {}+0 & {}+x^2y^2 & {}+0 & {}+y^4 & \text{যোগ করে}
\end{array}$$
**উত্তর:** $A\times B=x^4+x^2y^2+y^4$

**(গ)** (খ) থেকে দেখি, $A\times B=x^4+x^2y^2+y^4=C$। এখানে $A\neq0,\ B\neq0$ ধরা হয়েছে, কারণ $0$ দিয়ে ভাগ করা যায় না।
$$\begin{aligned}
\text{বামপক্ষ} &= (C\div A)/B \\[4pt]
&= \frac{C}{A}\times\frac{1}{B} \\[6pt]
&= \frac{A\times B}{A}\times\frac{1}{B} \qquad [\,C=A\times B\,] \\[6pt]
&= B\times\frac{1}{B} \\[6pt]
&= 1 = \text{ডানপক্ষ}
\end{aligned}$$
**(দেখানো হলো)**
:::
:::

::: tip
পাঠ্যবই (খ) অংশটি বর্গের সূত্র দিয়ে করেছে; সেই সূত্র পরের অধ্যায়ে (অধ্যায় ৫) শিখবে। সূত্র ছাড়া সরাসরি গুণ করলেও উত্তর একই। এ ধরনের প্রশ্নে (গ) শুরু করার আগে সবসময় দেখো, (খ)-এর ফলটি কাজে লাগে কি না।
:::
