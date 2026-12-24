### সূত্র ৩: দুটি বর্গের অন্তর

::: concept কেটে জোড়া লাগিয়ে দেখা
$a$ বাহুর বর্গক্ষেত্রের এক কোণ থেকে $b$ বাহুর বর্গ কেটে নাও। বাকি থাকে $a^2-b^2$। নিচের সরু টুকরোটি কেটে ঘুরিয়ে উপরের টুকরোর ডানে বসালে একটি আয়ত হয়, যার দৈর্ঘ্য $a+b$ ও প্রস্থ $a-b$।
:::

::: fig চিত্র: $a^2-b^2=(a+b)(a-b)$
<svg viewBox="0 0 520 230" width="490" class="anim">
<rect x="45" y="40" width="150" height="90" class="fillA"/>
<rect x="45" y="130" width="90" height="60" class="fillB s2"/>
<rect x="135" y="130" width="60" height="60" class="dash s1"/>
<text x="165" y="165" class="lbl s1" text-anchor="middle">b²</text>
<text x="120" y="29" class="lbl" text-anchor="middle">a</text>
<text x="24" y="90" class="lbl" text-anchor="middle">a−b</text>
<text x="32" y="165" class="lbl s1" text-anchor="middle">b</text>
<text x="90" y="208" class="lbl s2" text-anchor="middle">a−b</text>
<text x="165" y="208" class="lbl s1" text-anchor="middle">b</text>
<line x1="206" y1="115" x2="238" y2="115" class="arrow s3"/>
<rect x="290" y="70" width="150" height="90" class="fillA s4"/>
<rect x="440" y="70" width="60" height="90" class="fillB s5"/>
<text x="365" y="59" class="lbl s4" text-anchor="middle">a</text>
<text x="470" y="59" class="lbl s5" text-anchor="middle">b</text>
<text x="270" y="120" class="lbl s4" text-anchor="middle">a−b</text>
<text x="395" y="184" class="lbl s6" text-anchor="middle">(a+b)(a−b)</text>
</svg>
:::

::: formula সূত্র ৩
$$a^2-b^2=(a+b)(a-b)$$
কথায়: দুটি রাশির বর্গের বিয়োগফল $=$ রাশি দুটির যোগফল $\times$ রাশি দুটির বিয়োগফল।
:::

গুণ করলেই মিলে যায়: $(a+b)(a-b)=a^2-ab+ab-b^2=a^2-b^2$।

::: example অতিরিক্ত উদাহরণ: সূত্র ৩
সূত্রের সাহায্যে $52\times48$ নির্ণয় করো।

::: sol
$$\begin{aligned}
52\times48 &= (50+2)(50-2) \\
&= 50^2-2^2 \\
&= 2500-4=2496
\end{aligned}$$
**উত্তর:** $2496$
:::
:::

### সূত্র ৪: $(x+a)(x+b)$

::: concept আয়তকে চার ভাগে দেখা
দৈর্ঘ্য $x+a$ ও প্রস্থ $x+b$ হলে আয়তটির চার টুকরো $x^2$, $ax$, $bx$ ও $ab$। মাঝের দুটি মিলে $(a+b)x$।
:::

::: fig চিত্র: $(x+a)(x+b)=x^2+(a+b)x+ab$
<svg viewBox="0 0 310 230" width="290" class="anim">
<rect x="50" y="40" width="120" height="120" class="fillA s1"/>
<rect x="170" y="40" width="80" height="120" class="fillB s2"/>
<rect x="50" y="160" width="120" height="50" class="fillB s3"/>
<rect x="170" y="160" width="80" height="50" class="fillC s4"/>
<text x="110" y="105" class="lbl s1" text-anchor="middle">x²</text>
<text x="210" y="105" class="lbl s2" text-anchor="middle">ax</text>
<text x="110" y="190" class="lbl s3" text-anchor="middle">bx</text>
<text x="210" y="190" class="lbl s4" text-anchor="middle">ab</text>
<text x="110" y="29" class="lbl s1" text-anchor="middle">x</text>
<text x="210" y="29" class="lbl s2" text-anchor="middle">a</text>
<text x="35" y="105" class="lbl s1" text-anchor="middle">x</text>
<text x="35" y="190" class="lbl s3" text-anchor="middle">b</text>
</svg>
:::

::: formula সূত্র ৪
$$(x+a)(x+b)=x^2+(a+b)x+ab$$
কথায়: $x^2+(a \text{ ও } b \text{ এর বীজগাণিতিক যোগফল})\,x+(a \text{ ও } b \text{ এর গুণফল})$।
:::

**কেন সত্য:** $(x+a)(x+b)=x^2+bx+ax+ab=x^2+(a+b)x+ab$। "বীজগাণিতিক যোগফল" মানে চিহ্নসহ যোগ।

::: example অতিরিক্ত উদাহরণ: সূত্র ৪
$(x+7)(x-3)$ নির্ণয় করো।

::: sol
এখানে $a=7$, $b=-3$।
$$\begin{aligned}
(x+7)(x-3) &= x^2+\{7+(-3)\}x+7\times(-3) \\
&= x^2+4x-21
\end{aligned}$$
**উত্তর:** $x^2+4x-21$
:::
:::

### সূত্র ৫: তিন পদের বর্গ

তিন পদের জন্য আলাদা কৌশল লাগে না। $(a+b)$ কে একটি পদ আর $c$ কে আরেকটি পদ ভেবে সূত্র ১ লাগাও।
$$\begin{aligned}
(a+b+c)^2 &= \{(a+b)+c\}^2 \\
&= (a+b)^2+2(a+b)c+c^2 \\
&= a^2+2ab+b^2+2ac+2bc+c^2 \\
&= a^2+b^2+c^2+2ab+2bc+2ac
\end{aligned}$$

::: fig চিত্র: $(a+b+c)^2$ এর নয় টুকরো: তিনটি বর্গ ও তিন জোড়া আয়ত
<svg viewBox="0 0 300 280" width="280" class="anim">
<rect x="50" y="40" width="100" height="100" class="fillA s1"/>
<rect x="150" y="140" width="70" height="70" class="fillA s1"/>
<rect x="220" y="210" width="45" height="45" class="fillA s1"/>
<rect x="150" y="40" width="70" height="100" class="fillB s2"/>
<rect x="50" y="140" width="100" height="70" class="fillB s2"/>
<rect x="220" y="140" width="45" height="70" class="fillC s3"/>
<rect x="150" y="210" width="70" height="45" class="fillC s3"/>
<rect x="220" y="40" width="45" height="100" class="fillD s4"/>
<rect x="50" y="210" width="100" height="45" class="fillD s4"/>
<text x="100" y="95" class="lbl s1" text-anchor="middle">a²</text>
<text x="185" y="180" class="lbl s1" text-anchor="middle">b²</text>
<text x="242" y="238" class="lbl s1" text-anchor="middle">c²</text>
<text x="185" y="95" class="lbl s2" text-anchor="middle">ab</text>
<text x="100" y="180" class="lbl s2" text-anchor="middle">ab</text>
<text x="242" y="180" class="lbl s3" text-anchor="middle">bc</text>
<text x="185" y="238" class="lbl s3" text-anchor="middle">bc</text>
<text x="242" y="95" class="lbl s4" text-anchor="middle">ac</text>
<text x="100" y="238" class="lbl s4" text-anchor="middle">ac</text>
<text x="100" y="29" class="lbl" text-anchor="middle">a</text>
<text x="185" y="29" class="lbl" text-anchor="middle">b</text>
<text x="242" y="29" class="lbl" text-anchor="middle">c</text>
<text x="35" y="95" class="lbl" text-anchor="middle">a</text>
<text x="35" y="180" class="lbl" text-anchor="middle">b</text>
<text x="35" y="238" class="lbl" text-anchor="middle">c</text>
</svg>
:::

::: formula সূত্র ৫, অনুসিদ্ধান্ত ৭ ও ৮
**সূত্র ৫:** $(a+b+c)^2=a^2+b^2+c^2+2ab+2bc+2ac$

**অনুসিদ্ধান্ত ৭:** $a^2+b^2+c^2=(a+b+c)^2-2(ab+bc+ac)$

**অনুসিদ্ধান্ত ৮:** $2(ab+bc+ac)=(a+b+c)^2-(a^2+b^2+c^2)$
:::

সূত্র ৫ এর শেষ তিন পদ $2(ab+bc+ac)$; এটি পক্ষান্তর করলে অনুসিদ্ধান্ত ৭, আর $a^2+b^2+c^2$ পক্ষান্তর করলে অনুসিদ্ধান্ত ৮।

#### বিয়োগ চিহ্ন থাকলে

যে পদের আগে বিয়োগ আছে, তাকে $(-b)$ বা $(-c)$ ধরে সূত্র ৫-এ বসাও।

**(ক)** $c$ ঋণাত্মক:
$$\begin{aligned}
(a+b-c)^2 &= \{a+b+(-c)\}^2 \\
&= a^2+b^2+(-c)^2+2ab+2b(-c)+2a(-c) \\
&= a^2+b^2+c^2+2ab-2bc-2ac
\end{aligned}$$

**(খ)** $b$ ঋণাত্মক:
$$\begin{aligned}
(a-b+c)^2 &= \{a+(-b)+c\}^2 \\
&= a^2+(-b)^2+c^2+2a(-b)+2(-b)c+2ac \\
&= a^2+b^2+c^2-2ab-2bc+2ac
\end{aligned}$$

**(গ)** $b$ ও $c$ দুটিই ঋণাত্মক:
$$\begin{aligned}
(a-b-c)^2 &= \{a+(-b)+(-c)\}^2 \\
&= a^2+(-b)^2+(-c)^2+2a(-b)+2(-b)(-c)+2a(-c) \\
&= a^2+b^2+c^2-2ab+2bc-2ac
\end{aligned}$$

::: tip চিহ্ন মনে রাখার সহজ উপায়
বর্গ পদ তিনটি সব সময় ধনাত্মক। জোড়া পদের দুটির চিহ্ন একই হলে $+$, আলাদা হলে $-$। তাই $(a-b-c)^2$-এ $2bc$ ধনাত্মক।
:::

::: example উদাহরণ ৪
$a+b+c+d$ এর বর্গ নির্ণয় করো।

::: sol
দুটি করে পদ জোড়া বেঁধে সূত্র ১ লাগাই।
$$\begin{aligned}
&(a+b+c+d)^2 \\
&= \{(a+b)+(c+d)\}^2 \\
&= (a+b)^2+2(a+b)(c+d)+(c+d)^2 \\
&= a^2+2ab+b^2+2(ac+ad+bc+bd)+c^2+2cd+d^2 \\
&= a^2+b^2+c^2+d^2+2ab+2ac+2ad+2bc+2bd+2cd
\end{aligned}$$
চারটি বর্গ আর সম্ভাব্য ছয় জোড়ার প্রতিটির দ্বিগুণ, এভাবে মিলিয়ে নাও কোনো পদ বাদ পড়ল কি না।

**উত্তর:** $a^2+b^2+c^2+d^2+2ab+2ac+2ad+2bc+2bd+2cd$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৪৬)
সূত্রের সাহায্যে বর্গ নির্ণয় করো: (ক) $3xy+2ax$  (খ) $4x-3y$  (গ) $x-5y+2z$

::: sol
**(ক)** সূত্র ১ প্রয়োগ করে,
$$\begin{aligned}
(3xy+2ax)^2 &= (3xy)^2+2\cdot3xy\cdot2ax+(2ax)^2 \\
&= 9x^2y^2+12ax^2y+4a^2x^2
\end{aligned}$$

**(খ)** সূত্র ২ প্রয়োগ করে,
$$\begin{aligned}
(4x-3y)^2 &= (4x)^2-2\cdot4x\cdot3y+(3y)^2 \\
&= 16x^2-24xy+9y^2
\end{aligned}$$

**(গ)** সূত্র ৫-এ $a=x$, $b=-5y$, $c=2z$ বসিয়ে,
$$\begin{aligned}
&(x-5y+2z)^2 \\
&= x^2+(-5y)^2+(2z)^2+2\cdot x(-5y)+2(-5y)(2z)+2\cdot x\cdot2z \\
&= x^2+25y^2+4z^2-10xy-20yz+4xz
\end{aligned}$$

**উত্তর:** (ক) $9x^2y^2+12ax^2y+4a^2x^2$; (খ) $16x^2-24xy+9y^2$; (গ) $x^2+25y^2+4z^2-10xy-20yz+4xz$
:::
:::

### সূত্রের প্রয়োগ

::: steps সূত্র দিয়ে সমাধানের ধাপ
1. **চেনো:** রাশিটি কোন সূত্রের কোন পাশের মতো দেখতে, খুঁজে বের করো।
2. **ধরো:** বড় অংশগুলোকে $a$, $b$ ধরে নাও, যাতে সূত্রটি স্পষ্ট হয়।
3. **বসাও:** সূত্র প্রয়োগ করে $a$, $b$ এর আসল মান বা দেওয়া মান বসাও।
4. **মেলাও:** সরল করো; সম্ভব হলে ছোট সংখ্যা বসিয়ে যাচাই করো।
:::

::: example উদাহরণ ৫
সরল করো: $(5x+7y+3z)^2+2(7x-7y-3z)(5x+7y+3z)+(7x-7y-3z)^2$

::: sol
ধরি, $5x+7y+3z=a$ এবং $7x-7y-3z=b$।
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= a^2+2ba+b^2 \\
&= a^2+2ab+b^2=(a+b)^2 \\
&= \{(5x+7y+3z)+(7x-7y-3z)\}^2 \\
&= (5x+7y+3z+7x-7y-3z)^2 \\
&= (12x)^2=144x^2
\end{aligned}$$
**উত্তর:** $144x^2$
:::
:::

::: example উদাহরণ ৭
$a^4+a^2b^2+b^4=3$ এবং $a^2+ab+b^2=3$ হলে, $a^2+b^2$ এর মান কত?

::: sol
প্রথম রাশিতে $a^2b^2$ যোগ ও বিয়োগ করলে পূর্ণবর্গ তৈরি হয়।
$$\begin{aligned}
a^4+a^2b^2+b^4 &= (a^2)^2+2a^2b^2+(b^2)^2-a^2b^2 \\
&= (a^2+b^2)^2-(ab)^2 \\
&= (a^2+b^2+ab)(a^2+b^2-ab) \quad [\text{সূত্র ৩}] \\
&= (a^2+ab+b^2)(a^2-ab+b^2)
\end{aligned}$$
দেওয়া মান বসিয়ে,
$$\begin{aligned}
3 &= 3(a^2-ab+b^2) \\
\therefore a^2-ab+b^2 &= 1
\end{aligned}$$
এখন $a^2+ab+b^2=3$ এবং $a^2-ab+b^2=1$ যোগ করে,
$$\begin{aligned}
2(a^2+b^2) &= 4 \\
\therefore a^2+b^2 &= 2
\end{aligned}$$
**উত্তর:** $2$
:::
:::

::: example উদাহরণ ৮
প্রমাণ করো যে, $(a+b)^4-(a-b)^4=8ab(a^2+b^2)$।

::: sol
চতুর্থ ঘাতকে বর্গের বর্গ ধরে সূত্র ৩ লাগাই।
$$\begin{aligned}
\text{বামপক্ষ} &= \{(a+b)^2\}^2-\{(a-b)^2\}^2 \\
&= \{(a+b)^2+(a-b)^2\}\{(a+b)^2-(a-b)^2\} \\
&= 2(a^2+b^2)\times4ab \quad [\text{অনুসিদ্ধান্ত ৫ ও ৬}] \\
&= 8ab(a^2+b^2)=\text{ডানপক্ষ}
\end{aligned}$$
$\therefore (a+b)^4-(a-b)^4=8ab(a^2+b^2)$ **(প্রমাণিত)**
:::
:::

::: example উদাহরণ ৯
$a+b+c=15$ এবং $a^2+b^2+c^2=83$ হলে, $ab+bc+ac$ এর মান কত?

::: sol
**প্রথম পদ্ধতি** (অনুসিদ্ধান্ত ৮):
$$\begin{aligned}
2(ab+bc+ac) &= (a+b+c)^2-(a^2+b^2+c^2) \\
&= 15^2-83 \\
&= 225-83=142 \\
\therefore ab+bc+ac &= \frac{142}{2}=71
\end{aligned}$$

**বিকল্প পদ্ধতি** (সরাসরি সূত্র ৫):
$$\begin{aligned}
(a+b+c)^2 &= (a^2+b^2+c^2)+2(ab+bc+ac) \\
\text{বা, } 15^2 &= 83+2(ab+bc+ac) \\
\text{বা, } 225-83 &= 2(ab+bc+ac) \\
\text{বা, } 2(ab+bc+ac) &= 142 \\
\therefore ab+bc+ac &= 71
\end{aligned}$$
**উত্তর:** $71$
:::
:::

::: example উদাহরণ ১০
$a+b+c=2$ এবং $ab+bc+ac=1$ হলে, $(a+b)^2+(b+c)^2+(c+a)^2$ এর মান কত?

::: sol
$$\begin{aligned}
&(a+b)^2+(b+c)^2+(c+a)^2 \\
&= a^2+2ab+b^2+b^2+2bc+c^2+c^2+2ca+a^2 \\
&= (a^2+b^2+c^2+2ab+2bc+2ca)+(a^2+b^2+c^2) \\
&= (a+b+c)^2+(a+b+c)^2-2(ab+bc+ca) \\
&= 2^2+2^2-2\times1 \\
&= 4+4-2=6
\end{aligned}$$
তৃতীয় লাইনের প্রথম বন্ধনীতে সূত্র ৫ আর দ্বিতীয় বন্ধনীতে অনুসিদ্ধান্ত ৭ ব্যবহার করা হয়েছে।

**উত্তর:** $6$
:::
:::

::: example উদাহরণ ১১
$(2x+3y)(4x-5y)$ কে দুটি বর্গের বিয়োগফলরূপে প্রকাশ করো।

::: sol
ধরি, $2x+3y=a$ এবং $4x-5y=b$। তাহলে
$$\begin{aligned}
a+b &= 2x+3y+4x-5y=6x-2y \\
a-b &= 2x+3y-(4x-5y)=2x+3y-4x+5y=8y-2x
\end{aligned}$$
অনুসিদ্ধান্ত ৬ থেকে,
$$\begin{aligned}
ab &= \left(\frac{a+b}{2}\right)^2-\left(\frac{a-b}{2}\right)^2 \\
&= \left(\frac{6x-2y}{2}\right)^2-\left(\frac{8y-2x}{2}\right)^2 \\
&= \left\{\frac{2(3x-y)}{2}\right\}^2-\left\{\frac{2(4y-x)}{2}\right\}^2 \\
&= (3x-y)^2-(4y-x)^2
\end{aligned}$$
**উত্তর:** $(3x-y)^2-(4y-x)^2$
:::
:::

::: warn বন্ধনী খোলার সময় চিহ্ন
$a-b$ বের করতে $-(4x-5y)=-4x+5y$ হয়, $-4x-5y$ নয়। $b$ কে সব সময় বন্ধনীসহ বসাও।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৪৮)
(ক) সরল করো: $(4x+3y)^2+2(4x+3y)(4x-3y)+(4x-3y)^2$

(খ) $x+y+z=12$ এবং $x^2+y^2+z^2=50$ হলে, $(x-y)^2+(y-z)^2+(z-x)^2$ এর মান নির্ণয় করো।

::: sol
**(ক)** ধরি, $4x+3y=a$ এবং $4x-3y=b$।
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= a^2+2ab+b^2=(a+b)^2 \\
&= \{(4x+3y)+(4x-3y)\}^2 \\
&= (8x)^2=64x^2
\end{aligned}$$

**(খ)** প্রথমে অনুসিদ্ধান্ত ৮ থেকে,
$$\begin{aligned}
2(xy+yz+zx) &= (x+y+z)^2-(x^2+y^2+z^2) \\
&= 12^2-50 \\
&= 144-50=94
\end{aligned}$$
এখন,
$$\begin{aligned}
&(x-y)^2+(y-z)^2+(z-x)^2 \\
&= x^2-2xy+y^2+y^2-2yz+z^2+z^2-2zx+x^2 \\
&= 2(x^2+y^2+z^2)-2(xy+yz+zx) \\
&= 2\times50-94 \\
&= 100-94=6
\end{aligned}$$
যাচাই: $x=3$, $y=4$, $z=5$ নিলে যোগফল $12$, বর্গের যোগফল $9+16+25=50$, আর চাওয়া মান $1+1+4=6$।

**উত্তর:** (ক) $64x^2$; (খ) $6$
:::
:::
