### তিন পদের বর্গ

::: concept দুটিকে এক প্যাকেটে ভরো
তিনটি পদ $a$, $b$, $c$ দেখে ঘাবড়ানোর কিছু নেই। দুটি পদকে একটি প্যাকেটে ভরে তাকে **একটি** পদ মনে করো। তখন $(a+b+c)$ হয়ে যায় $\{(a+b)+c\}$, অর্থাৎ মাত্র দুই পদ! এবার চেনা সূত্র $(a+b)^2$ খাটবে।

সংখ্যায় দেখো: $(2+3+4)^2=9^2=81$। আবার $(5+4)^2=25+40+16=81$, যেখানে $5=2+3$ হলো প্যাকেট।
:::

::: example উদাহরণ ১১
$(a+b+c)$ এর বর্গ নির্ণয় করো।

::: sol
**প্রথম পদ্ধতি:** ধরি, $a+b=p$

$$\begin{aligned}
(a+b+c)^2 &= \{(a+b)+c\}^2 \\
&= (p+c)^2 \\
&= p^2+2pc+c^2 \\
&= (a+b)^2+2(a+b)c+c^2 \quad [p \text{ এর মান বসিয়ে}] \\
&= a^2+2ab+b^2+2ac+2bc+c^2 \\
&= a^2+b^2+c^2+2ab+2bc+2ca
\end{aligned}$$

**বিকল্প সমাধান:** $p$ না ধরে $(a+b)$ কেই প্রথম পদ মনে করি।

$$\begin{aligned}
(a+b+c)^2 &= \{(a+b)+c\}^2 \\
&= (a+b)^2+2\times(a+b)\times c+c^2 \\
&= a^2+2ab+b^2+2ac+2bc+c^2 \\
&= a^2+b^2+c^2+2ab+2bc+2ca
\end{aligned}$$

**উত্তর:** $a^2+b^2+c^2+2ab+2bc+2ca$
:::
:::

::: formula তিন পদের বর্গ
$$(a+b+c)^2=a^2+b^2+c^2+2ab+2bc+2ca$$
কথায়: তিনটি পদের আলাদা আলাদা বর্গ, তার সাথে প্রতি জোড়া পদের গুণফলের দ্বিগুণ।
:::

::: fig চিত্র: $(a+b+c)$ বাহুর বর্গে তিনটি বর্গ আর দুটি করে $ab$, $bc$, $ca$
<svg viewBox="0 0 340 290" width="320" class="anim">
<rect x="60" y="40" width="110" height="110" class="fillA s1"/>
<text x="115" y="100" class="lbl s1" text-anchor="middle">a²</text>
<rect x="170" y="150" width="70" height="70" class="fillA s1"/>
<text x="205" y="190" class="lbl s1" text-anchor="middle">b²</text>
<rect x="240" y="220" width="50" height="50" class="fillA s1"/>
<text x="265" y="250" class="lbl s1" text-anchor="middle">c²</text>
<rect x="170" y="40" width="70" height="110" class="fillB s2"/>
<text x="205" y="100" class="lbl s2" text-anchor="middle">ab</text>
<rect x="60" y="150" width="110" height="70" class="fillB s2"/>
<text x="115" y="190" class="lbl s2" text-anchor="middle">ab</text>
<rect x="240" y="150" width="50" height="70" class="fillC s3"/>
<text x="265" y="190" class="lbl s3" text-anchor="middle">bc</text>
<rect x="170" y="220" width="70" height="50" class="fillC s3"/>
<text x="205" y="250" class="lbl s3" text-anchor="middle">bc</text>
<rect x="240" y="40" width="50" height="110" class="fillD s4"/>
<text x="265" y="100" class="lbl s4" text-anchor="middle">ca</text>
<rect x="60" y="220" width="110" height="50" class="fillD s4"/>
<text x="115" y="250" class="lbl s4" text-anchor="middle">ca</text>
<text x="115" y="30" class="lbl" text-anchor="middle">a</text>
<text x="205" y="30" class="lbl" text-anchor="middle">b</text>
<text x="265" y="30" class="lbl" text-anchor="middle">c</text>
<text x="46" y="100" class="lbl" text-anchor="middle">a</text>
<text x="46" y="190" class="lbl" text-anchor="middle">b</text>
<text x="46" y="250" class="lbl" text-anchor="middle">c</text>
</svg>
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭৪)
১। $b+c=m$ ধরে $(a+b+c)$ এর বর্গ নির্ণয় করো।

২। $a+c=n$ ধরে $(a+b+c)$ এর বর্গ নির্ণয় করো।

::: sol
**১।** ধরি, $b+c=m$

$$\begin{aligned}
(a+b+c)^2 &= \{a+(b+c)\}^2 \\
&= (a+m)^2 \\
&= a^2+2am+m^2 \\
&= a^2+2a(b+c)+(b+c)^2 \quad [m \text{ এর মান বসিয়ে}] \\
&= a^2+2ab+2ac+b^2+2bc+c^2 \\
&= a^2+b^2+c^2+2ab+2bc+2ca
\end{aligned}$$

**২।** ধরি, $a+c=n$

$$\begin{aligned}
(a+b+c)^2 &= \{(a+c)+b\}^2 \\
&= (n+b)^2 \\
&= n^2+2nb+b^2 \\
&= (a+c)^2+2(a+c)b+b^2 \quad [n \text{ এর মান বসিয়ে}] \\
&= a^2+2ac+c^2+2ab+2bc+b^2 \\
&= a^2+b^2+c^2+2ab+2bc+2ca
\end{aligned}$$

**উত্তর:** দুই ক্ষেত্রেই $a^2+b^2+c^2+2ab+2bc+2ca$। যে দুটি পদকেই প্যাকেটে ভরো, উত্তর একই থাকে।
:::
:::

### তিন পদের কোনোটির আগে বিয়োগ থাকলে

::: example উদাহরণ ১২
$(x+y-z)$ এর বর্গ নির্ণয় করো।

::: sol
ধরি, $x+y=m$

$$\begin{aligned}
(x+y-z)^2 &= \{(x+y)-z\}^2 \\
&= (m-z)^2 \\
&= m^2-2mz+z^2 \\
&= (x+y)^2-2(x+y)z+z^2 \quad [m \text{ এর মান বসিয়ে}] \\
&= x^2+2xy+y^2-2xz-2yz+z^2 \\
&= x^2+y^2+z^2+2xy-2xz-2yz
\end{aligned}$$

**উত্তর:** $x^2+y^2+z^2+2xy-2xz-2yz$
:::
:::

::: example উদাহরণ ১৩
$(3x-2y+5z)$ এর বর্গ নির্ণয় করো।

::: sol
$(3x-2y)$ কে প্রথম পদ আর $5z$ কে দ্বিতীয় পদ ধরি।

$$\begin{aligned}
(3x-2y+5z)^2 &= \{(3x-2y)+5z\}^2 \\
&= (3x-2y)^2+2\times(3x-2y)\times5z+(5z)^2 \\
&= (3x)^2-2\times3x\times2y+(2y)^2+10z(3x-2y)+25z^2 \\
&= 9x^2-12xy+4y^2+30xz-20yz+25z^2 \\
&= 9x^2+4y^2+25z^2-12xy+30xz-20yz
\end{aligned}$$

**উত্তর:** $9x^2+4y^2+25z^2-12xy+30xz-20yz$
:::
:::

::: tip উত্তরের চিহ্ন মেলানোর উপায়
- তিনটি বর্গ পদ সব সময় $+$।
- জোড়া পদের দুটির চিহ্ন **একই** হলে গুণফলের পদ $+$, **ভিন্ন** হলে $-$।

$(3x-2y+5z)$ এ $3x$ ও $5z$ এর চিহ্ন একই, তাই $+30xz$; কিন্তু $-2y$ এর সাথে বাকি দুটির চিহ্ন ভিন্ন, তাই $-12xy$ ও $-20yz$।

আরেকটি যাচাই: $x=y=z=1$ বসাও। $(3-2+5)^2=36$ এবং $9+4+25-12+30-20=36$। মিলে গেছে।
:::

### সূত্র উল্টো দিক থেকে: সরল করা

::: concept লম্বা রাশির ভেতরে চেনা ছাঁচ
এত দিন $(a-b)^2$ ভেঙে $a^2-2ab+b^2$ লিখেছি। উল্টোটাও করা যায়: $a^2-2ab+b^2$ ছাঁচ দেখলে তাকে গুটিয়ে $(a-b)^2$ লেখা যায়। এতে লম্বা গুণ করতে হয় না।

সংখ্যায় দেখো: $17^2-2\times17\times7+7^2=(17-7)^2=10^2=100$।
:::

::: steps ছাঁচ চিনে সরল করার ধাপ
1. **দুই মাথা দেখো:** প্রথম ও শেষ পদ কি দুটি রাশির বর্গ? রাশি দুটিকে $a$ ও $b$ ধরো।
2. **মাঝের পদ মেলাও:** মাঝে কি ঠিক $2ab$ আছে? তার চিহ্ন $+$ না $-$?
3. **গুটিয়ে ফেলো:** মাঝে $+$ হলে $(a+b)^2$, $-$ হলে $(a-b)^2$।
4. **মান বসাও:** $a$, $b$ এর জায়গায় বন্ধনীসহ আসল রাশি বসিয়ে সরল করো।
:::

::: example উদাহরণ ১৪
সরল করো: $(2x+3y)^2-2(2x+3y)(2x-5y)+(2x-5y)^2$

::: sol
ধরি, $2x+3y=a$ এবং $2x-5y=b$

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= a^2-2ab+b^2 \\
&= (a-b)^2 \\
&= \{(2x+3y)-(2x-5y)\}^2 \quad [a \text{ ও } b \text{ এর মান বসিয়ে}] \\
&= (2x+3y-2x+5y)^2 \\
&= (8y)^2 \\
&= 64y^2
\end{aligned}$$

**উত্তর:** $64y^2$
:::
:::

::: warn
$b$ এর মান বসানোর সময় বন্ধনী দিতে ভুলো না। $2x+3y-2x-5y$ লিখলে $-2y$ আসে, যা ভুল। ঠিক হলো $-(2x-5y)=-2x+5y$।
:::

::: example উদাহরণ ১৫
$x=7$ এবং $y=6$ হলে $16x^2-40xy+25y^2$ এর মান নির্ণয় করো।

::: sol
আগে রাশিটিকে পূর্ণবর্গে গুটিয়ে নিই, তারপর মান বসাই।

$$\begin{aligned}
16x^2-40xy+25y^2 &= (4x)^2-2\times4x\times5y+(5y)^2 \\
&= (4x-5y)^2 \\
&= (4\times7-5\times6)^2 \quad [x \text{ ও } y \text{ এর মান বসিয়ে}] \\
&= (28-30)^2 \\
&= (-2)^2 \\
&= (-2)\times(-2) \\
&= 4
\end{aligned}$$

**উত্তর:** $4$
:::
:::

::: tip কেন আগে গুটিয়ে নেব?
সরাসরি মান বসালে হিসাব হয় $784-1680+900=4$। উত্তর একই, কিন্তু বড় বড় গুণ করতে হয় বলে ভুলের ভয় বেশি।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭৫)
১। $(3x-2y-z)$ এর বর্গ নির্ণয় করো।

২। সরল করো: $(5a-7b)^2+2(5a-7b)(9b-4a)+(9b-4a)^2$

৩। $x=3$ হলে $9x^2-24x+16$ এর মান কত?

::: sol
**১।** $(3x-2y)$ কে প্রথম পদ আর $z$ কে দ্বিতীয় পদ ধরি।

$$\begin{aligned}
(3x-2y-z)^2 &= \{(3x-2y)-z\}^2 \\
&= (3x-2y)^2-2\times(3x-2y)\times z+z^2 \\
&= (3x)^2-2\times3x\times2y+(2y)^2-2z(3x-2y)+z^2 \\
&= 9x^2-12xy+4y^2-6xz+4yz+z^2 \\
&= 9x^2+4y^2+z^2-12xy+4yz-6xz
\end{aligned}$$

**উত্তর:** $9x^2+4y^2+z^2-12xy+4yz-6xz$

**২।** ধরি, $5a-7b=x$ এবং $9b-4a=y$

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= x^2+2xy+y^2 \\
&= (x+y)^2 \\
&= \{(5a-7b)+(9b-4a)\}^2 \quad [x \text{ ও } y \text{ এর মান বসিয়ে}] \\
&= (5a-7b+9b-4a)^2 \\
&= (a+2b)^2 \\
&= a^2+2\times a\times2b+(2b)^2 \\
&= a^2+4ab+4b^2
\end{aligned}$$

**উত্তর:** $a^2+4ab+4b^2$, অর্থাৎ $(a+2b)^2$

**৩।**

$$\begin{aligned}
9x^2-24x+16 &= (3x)^2-2\times3x\times4+(4)^2 \\
&= (3x-4)^2 \\
&= (3\times3-4)^2 \quad [x \text{ এর মান বসিয়ে}] \\
&= (9-4)^2 \\
&= (5)^2 \\
&= 25
\end{aligned}$$

**উত্তর:** $25$
:::
:::
