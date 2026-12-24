## ৫.২ বর্গের অনুসিদ্ধান্ত, মান নির্ণয় ও তিন পদের বর্গ

বর্গের দুটি সূত্র আমরা জেনেছি: $(a+b)^2=a^2+2ab+b^2$ এবং $(a-b)^2=a^2-2ab+b^2$। এদের থেকে পাওয়া প্রথম দুটি অনুসিদ্ধান্তও আমাদের জানা:

$$a^2+b^2=(a+b)^2-2ab \qquad\qquad a^2+b^2=(a-b)^2+2ab$$

এবার আরও চারটি অনুসিদ্ধান্ত দেখব। এগুলোর সাহায্যে $a$ আর $b$ আলাদা করে না জেনেও অনেক রাশির মান বের করা যায়।

### অনুসিদ্ধান্ত ৩ ও ৪: যোগের বর্গ আর বিয়োগের বর্গের সম্পর্ক

::: concept আগে ছোট সংখ্যায় দেখি
ধরো $a=5$, $b=2$। তাহলে

- $(a+b)^2=7^2=49$
- $(a-b)^2=3^2=9$
- $4ab=4\times5\times2=40$

খেয়াল করো, $9+40=49$ এবং $49-40=9$। অর্থাৎ বিয়োগফলের বর্গের সাথে $4ab$ যোগ করলে যোগফলের বর্গ মেলে, আর যোগফলের বর্গ থেকে $4ab$ বাদ দিলে বিয়োগফলের বর্গ মেলে। এটা কি সব সংখ্যার জন্য সত্য? ছবিটা দেখো।
:::

::: fig চিত্র: চারটি $ab$ টুকরো আর মাঝের $(a-b)^2$ মিলে বড় বর্গ $(a+b)^2$ (এখানে $a>b$)
<svg viewBox="0 0 330 270" width="320" class="anim">
<rect x="55" y="30" width="210" height="210" class="thick"/>
<rect x="55" y="30" width="150" height="60" class="fillA s1"/>
<text x="130" y="65" class="lbl s1" text-anchor="middle">ab</text>
<rect x="205" y="30" width="60" height="150" class="fillA s2"/>
<text x="235" y="110" class="lbl s2" text-anchor="middle">ab</text>
<rect x="115" y="180" width="150" height="60" class="fillA s3"/>
<text x="190" y="215" class="lbl s3" text-anchor="middle">ab</text>
<rect x="55" y="90" width="60" height="150" class="fillA s4"/>
<text x="85" y="170" class="lbl s4" text-anchor="middle">ab</text>
<rect x="115" y="90" width="90" height="90" class="fillB s5"/>
<text x="160" y="140" class="lbl s5" text-anchor="middle">(a − b)²</text>
<text x="130" y="21" class="lbl" text-anchor="middle">a</text>
<text x="235" y="21" class="lbl" text-anchor="middle">b</text>
<text x="279" y="110" class="lbl" text-anchor="middle">a</text>
<text x="279" y="215" class="lbl" text-anchor="middle">b</text>
<text x="190" y="258" class="lbl" text-anchor="middle">a</text>
<text x="85" y="258" class="lbl" text-anchor="middle">b</text>
<text x="41" y="65" class="lbl" text-anchor="middle">b</text>
<text x="41" y="170" class="lbl" text-anchor="middle">a</text>
</svg>
:::

বড় বর্গের প্রতি বাহু $a+b$, তাই ক্ষেত্রফল $(a+b)^2$। ভেতরে আছে চারটি আয়ত, প্রতিটির ক্ষেত্রফল $ab$। মাঝখানে যে বর্গটি থাকে, তার বাহু $a-b$। তাই $(a+b)^2=(a-b)^2+4ab$। ছবিটি $a>b$ ধরে আঁকা; নিচের বীজগণিতের প্রমাণ $a$, $b$ এর যেকোনো মানের জন্য খাটে।

::: formula অনুসিদ্ধান্ত ৩
$$(a+b)^2=(a-b)^2+4ab$$
:::

**প্রমাণ:** $+2ab$ আর $-2ab+4ab$ একই কথা। তাই

$$\begin{aligned}
(a+b)^2 &= a^2+2ab+b^2 \\
&= a^2-2ab+4ab+b^2 \\
&= (a^2-2ab+b^2)+4ab \\
&= (a-b)^2+4ab \quad \text{(প্রমাণিত)}
\end{aligned}$$

::: formula অনুসিদ্ধান্ত ৪
$$(a-b)^2=(a+b)^2-4ab$$
:::

**প্রমাণ:** এবার $-2ab$ কে লিখি $+2ab-4ab$।

$$\begin{aligned}
(a-b)^2 &= a^2-2ab+b^2 \\
&= a^2+2ab-4ab+b^2 \\
&= (a^2+2ab+b^2)-4ab \\
&= (a+b)^2-4ab \quad \text{(প্রমাণিত)}
\end{aligned}$$

::: tip কোনটায় যোগ, কোনটায় বিয়োগ?
$a$ ও $b$ দুটিই ধনাত্মক হলে $(a+b)^2$ বড়, $(a-b)^2$ ছোট। **ছোটটা থেকে বড়টা পেতে $4ab$ যোগ, বড়টা থেকে ছোটটা পেতে $4ab$ বিয়োগ।**
:::

### অনুসিদ্ধান্ত ৫ ও ৬: দুই বর্গের যোগ ও বিয়োগ

$(a+b)^2$ আর $(a-b)^2$ এর বিস্তার নিচে নিচে লিখলে দেখা যায়, শুধু মাঝের পদের চিহ্ন আলাদা। যোগ করলে মাঝের পদ কাটা যায়, বিয়োগ করলে দুই পাশের পদ কাটা যায়।

::: fig চিত্র: যোগ করলে $2ab$ কাটা যায়, বিয়োগ করলে $a^2$ ও $b^2$ কাটা যায়
<svg viewBox="0 0 470 236" width="380" class="anim">
<text x="118" y="39" class="lbl s1" text-anchor="end">(a + b)²</text>
<rect x="150" y="16" width="90" height="36" rx="6" class="fillA sA s1"/>
<rect x="255" y="16" width="90" height="36" rx="6" class="fillB sB s1"/>
<rect x="360" y="16" width="90" height="36" rx="6" class="fillC sC s1"/>
<text x="195" y="39" class="lbl s1" text-anchor="middle">a²</text>
<text x="300" y="39" class="lbl s1" text-anchor="middle">+ <tspan class="num" font-style="normal">2</tspan>ab</text>
<text x="405" y="39" class="lbl s1" text-anchor="middle">+ b²</text>
<text x="118" y="87" class="lbl s2" text-anchor="end">(a − b)²</text>
<rect x="150" y="64" width="90" height="36" rx="6" class="fillA sA s2"/>
<rect x="255" y="64" width="90" height="36" rx="6" class="fillB sB s2"/>
<rect x="360" y="64" width="90" height="36" rx="6" class="fillC sC s2"/>
<text x="195" y="87" class="lbl s2" text-anchor="middle">a²</text>
<text x="300" y="87" class="lbl s2" text-anchor="middle">− <tspan class="num" font-style="normal">2</tspan>ab</text>
<text x="405" y="87" class="lbl s2" text-anchor="middle">+ b²</text>
<line x1="20" y1="114" x2="450" y2="114" class="thick s3"/>
<text x="118" y="151" class="bn b tA s3" text-anchor="end">যোগ করলে</text>
<rect x="150" y="128" width="90" height="36" rx="6" class="fillA sA s3"/>
<rect x="255" y="128" width="90" height="36" rx="6" class="fillW dash s3"/>
<rect x="360" y="128" width="90" height="36" rx="6" class="fillC sC s3"/>
<text x="195" y="151" class="lbl s3" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan>a²</text>
<text x="300" y="151" class="num s3" text-anchor="middle">0</text>
<text x="405" y="151" class="lbl s3" text-anchor="middle">+ <tspan class="num" font-style="normal">2</tspan>b²</text>
<text x="118" y="207" class="bn b tB s4" text-anchor="end">বিয়োগ করলে</text>
<rect x="150" y="184" width="90" height="36" rx="6" class="fillW dash s4"/>
<rect x="255" y="184" width="90" height="36" rx="6" class="fillB sB s4"/>
<rect x="360" y="184" width="90" height="36" rx="6" class="fillW dash s4"/>
<text x="195" y="207" class="num s4" text-anchor="middle">0</text>
<text x="300" y="207" class="lbl s4" text-anchor="middle"><tspan class="num" font-style="normal">4</tspan>ab</text>
<text x="405" y="207" class="num s4" text-anchor="middle">0</text>
</svg>
:::

::: formula অনুসিদ্ধান্ত ৫
$$(a+b)^2+(a-b)^2=2(a^2+b^2)$$
:::

**প্রমাণ:**

$$\begin{aligned}
(a+b)^2+(a-b)^2 &= (a^2+2ab+b^2)+(a^2-2ab+b^2) \\
&= a^2+2ab+b^2+a^2-2ab+b^2 \\
&= 2a^2+2b^2 \\
&= 2(a^2+b^2) \quad \text{(প্রমাণিত)}
\end{aligned}$$

::: formula অনুসিদ্ধান্ত ৬
$$(a+b)^2-(a-b)^2=4ab$$
:::

**প্রমাণ:**

$$\begin{aligned}
(a+b)^2-(a-b)^2 &= (a^2+2ab+b^2)-(a^2-2ab+b^2) \\
&= a^2+2ab+b^2-a^2+2ab-b^2 \\
&= 4ab \quad \text{(প্রমাণিত)}
\end{aligned}$$

::: warn
বিয়োগের পর বন্ধনী তুললে ভেতরের **প্রতিটি** চিহ্ন বদলায়: $-(a^2-2ab+b^2)=-a^2+2ab-b^2$। শুধু প্রথম পদের চিহ্ন বদলে বাকিগুলো আগের মতো রাখলে উত্তর ভুল হবে।
:::

::: tip সংখ্যা দিয়ে যাচাই
$a=5$, $b=2$ নিলে $49+9=58$ এবং $2(5^2+2^2)=2\times29=58$। আবার $49-9=40=4\times5\times2$। সূত্র ভুলে গেলে এভাবে ছোট সংখ্যা বসিয়ে মিলিয়ে নাও।
:::

### কোন মান দেওয়া থাকলে কোন সূত্র?

::: cards ছয়টি অনুসিদ্ধান্ত এক সাথে
- **অনুসিদ্ধান্ত ১**
  ${a^2+b^2}$<br>$={(a+b)^2-2ab}$
- **অনুসিদ্ধান্ত ২**
  ${a^2+b^2}$<br>$={(a-b)^2+2ab}$
- **অনুসিদ্ধান্ত ৩**
  ${(a+b)^2}$<br>$={(a-b)^2+4ab}$
- **অনুসিদ্ধান্ত ৪**
  ${(a-b)^2}$<br>$={(a+b)^2-4ab}$
- **অনুসিদ্ধান্ত ৫**
  ${(a+b)^2+(a-b)^2}$<br>$={2(a^2+b^2)}$
- **অনুসিদ্ধান্ত ৬**
  ${(a+b)^2-(a-b)^2}$<br>$={4ab}$
:::

::: compare কী জানা আছে, কী চাই — সূত্র বেছে নাও
| জানা আছে | বের করতে হবে | যে সূত্র লাগবে |
|---|---|---|
| $a+b$ ও $ab$ | $a^2+b^2$ | $(a+b)^2-2ab$ (অনু. ১) |
| $a-b$ ও $ab$ | $a^2+b^2$ | $(a-b)^2+2ab$ (অনু. ২) |
| $a-b$ ও $ab$ | $(a+b)^2$ | $(a-b)^2+4ab$ (অনু. ৩) |
| $a+b$ ও $ab$ | $(a-b)^2$ | $(a+b)^2-4ab$ (অনু. ৪) |
| $a+b$ ও $a-b$ | $a^2+b^2$ | $\dfrac{(a+b)^2+(a-b)^2}{2}$ (অনু. ৫) |
| $a+b$ ও $a-b$ | $ab$ | $\dfrac{(a+b)^2-(a-b)^2}{4}$ (অনু. ৬) |
:::

::: steps মান নির্ণয়ের ধাপ
1. **জানা মান লেখো:** প্রশ্নে কোন কোন রাশির মান দেওয়া আছে?
2. **চাওয়া রাশি দেখো:** কোন রাশির মান বের করতে হবে?
3. **সূত্র বাছো:** যে সূত্রের এক পাশে চাওয়া রাশি, অন্য পাশে শুধু জানা রাশি, সেটি নাও।
4. **মান বসাও:** বন্ধনী দিয়ে মান বসাও, আগে বর্গ ও গুণ, পরে যোগ-বিয়োগ করো।
:::

::: example উদাহরণ ৮
$a+b=7$ এবং $ab=9$ হলে $a^2+b^2$ এর মান কত?

::: sol
জানা আছে $a+b$ ও $ab$, চাই $a^2+b^2$। তাই অনুসিদ্ধান্ত ১ লাগবে।

$$\begin{aligned}
a^2+b^2 &= (a+b)^2-2ab \\
&= (7)^2-2\times9 \\
&= 49-18 \\
&= 31
\end{aligned}$$

**উত্তর:** $31$
:::
:::

::: example উদাহরণ ৯
$a+b=5$ এবং $ab=6$ হলে $(a-b)^2$ এর মান কত?

::: sol
জানা আছে $a+b$ ও $ab$, চাই $(a-b)^2$। তাই অনুসিদ্ধান্ত ৪ লাগবে।

$$\begin{aligned}
(a-b)^2 &= (a+b)^2-4ab \\
&= (5)^2-4\times6 \\
&= 25-24 \\
&= 1
\end{aligned}$$

**যাচাই:** $3+2=5$ আর $3\times2=6$, তাই সংখ্যা দুটি $3$ ও $2$; $(3-2)^2=1$। মিলে গেছে।

**উত্তর:** $1$
:::
:::

::: example অতিরিক্ত উদাহরণ: অনুসিদ্ধান্ত ৩ এর ব্যবহার
$a-b=3$ এবং $ab=10$ হলে $(a+b)^2$ এর মান কত?

::: sol
$$\begin{aligned}
(a+b)^2 &= (a-b)^2+4ab \\
&= (3)^2+4\times10 \\
&= 9+40 \\
&= 49
\end{aligned}$$

**উত্তর:** $49$
:::
:::

::: example অতিরিক্ত উদাহরণ: অনুসিদ্ধান্ত ৫ ও ৬ এর ব্যবহার
$a+b=8$ এবং $a-b=2$ হলে (ক) $a^2+b^2$ ও (খ) $ab$ এর মান বের করো।

::: sol
**(ক)** অনুসিদ্ধান্ত ৫ থেকে,

$$\begin{aligned}
2(a^2+b^2) &= (a+b)^2+(a-b)^2 \\
&= (8)^2+(2)^2 \\
&= 64+4 \\
&= 68
\end{aligned}$$

$\therefore a^2+b^2=68\div2=34$

**(খ)** অনুসিদ্ধান্ত ৬ থেকে,

$$\begin{aligned}
4ab &= (a+b)^2-(a-b)^2 \\
&= (8)^2-(2)^2 \\
&= 64-4 \\
&= 60
\end{aligned}$$

$\therefore ab=60\div4=15$

**উত্তর:** (ক) $34$; (খ) $15$
:::
:::

### $p$ ও $\dfrac1p$ থাকলে

::: concept গুণফল নিজেই জানা
একটি সংখ্যা আর তার উল্টো ভগ্নাংশ গুণ করলে সব সময় $1$ হয়: $5\times\dfrac15=1$। তাই $p\times\dfrac1p=1$ (যেখানে $p\neq0$)। এ ধরনের প্রশ্নে $a=p$, $b=\dfrac1p$ ধরলে $ab=1$, আলাদা করে $ab$ এর মান দেওয়ার দরকার পড়ে না।
:::

::: example উদাহরণ ১০
$p-\dfrac1p=8$ হলে প্রমাণ করো যে, $p^2+\dfrac1{p^2}=66$।

::: sol
**প্রথম পদ্ধতি (অনুসিদ্ধান্ত ২ দিয়ে):** $a^2+b^2=(a-b)^2+2ab$ সূত্রে $a=p$, $b=\dfrac1p$ বসাই।

$$\begin{aligned}
p^2+\frac1{p^2} &= \left(p-\frac1p\right)^2+2\times p\times\frac1p \\
&= (8)^2+2 \\
&= 64+2 \\
&= 66 \quad \text{(প্রমাণিত)}
\end{aligned}$$

**বিকল্প পদ্ধতি (দুই পাশ বর্গ করে):** দেওয়া আছে, $p-\dfrac1p=8$

$$\begin{aligned}
&\therefore \left(p-\frac1p\right)^2=(8)^2 \\
&\text{বা, } p^2-2\times p\times\frac1p+\left(\frac1p\right)^2=64 \\
&\text{বা, } p^2-2+\frac1{p^2}=64 \\
&\text{বা, } p^2+\frac1{p^2}=64+2 \\
&\therefore p^2+\frac1{p^2}=66 \quad \text{(প্রমাণিত)}
\end{aligned}$$
:::
:::

::: warn
$p-\dfrac1p=8$ দেখে সরাসরি $p^2+\dfrac1{p^2}=64$ লেখা ভুল। বর্গ করলে মাঝের পদ $-2$ আসে, সেটি অন্য পাশে গিয়ে $+2$ হয়। আর যদি $p+\dfrac1p$ দেওয়া থাকে, তবে বর্গ থেকে $2$ **বিয়োগ** করতে হয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭৩)
১। $a+b=4$ এবং $ab=2$ হলে $(a-b)^2$ এর মান নির্ণয় করো।

২। $a-\dfrac1a=5$ হলে দেখাও যে, $a^2+\dfrac1{a^2}=27$।

::: sol
**১।** অনুসিদ্ধান্ত ৪ ব্যবহার করি।

$$\begin{aligned}
(a-b)^2 &= (a+b)^2-4ab \\
&= (4)^2-4\times2 \\
&= 16-8 \\
&= 8
\end{aligned}$$

**উত্তর:** $8$

**২।** $x^2+y^2=(x-y)^2+2xy$ সূত্রে $x=a$, $y=\dfrac1a$ বসাই।

$$\begin{aligned}
a^2+\frac1{a^2} &= \left(a-\frac1a\right)^2+2\times a\times\frac1a \\
&= (5)^2+2 \\
&= 25+2 \\
&= 27
\end{aligned}$$

**(দেখানো হলো)**
:::
:::
