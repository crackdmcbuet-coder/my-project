### একই ভিত্তির ঘাত গুণ করা

প্রথমে সূত্র ছাড়া, শুধু ভেঙে লিখে গুণ করি।

::: example উদাহরণ ৮
ভেঙে লিখে সরল করো: (i) $a\times a^2$ &emsp;(ii) $a^3\times a^2$ &emsp;(iii) $a^4\times a^3$

::: sol

<div style="break-inside:avoid">

**(i)** $a^2$ তে $a$ আছে $2$টি, বাইরে $1$টি; মোট $3$টি।
$$a\times a^2=a\times(a\times a)=a^3$$

</div>

<div style="break-inside:avoid">

**(ii)** প্রথমটিতে $3$টি, দ্বিতীয়টিতে $2$টি; মোট $5$টি।
$$\begin{aligned}
a^3\times a^2 &= (a\times a\times a)\times(a\times a) \\
&= a\times a\times a\times a\times a \\
&= a^5
\end{aligned}$$

</div>

<div style="break-inside:avoid">

**(iii)** প্রথমটিতে $4$টি, দ্বিতীয়টিতে $3$টি; মোট $7$টি।
$$\begin{aligned}
a^4\times a^3 &= (a\times a\times a\times a)\times(a\times a\times a) \\
&= a\times a\times a\times a\times a\times a\times a \\
&= a^7
\end{aligned}$$

</div>

**উত্তর:** (i) $a^3$ &emsp;(ii) $a^5$ &emsp;(iii) $a^7$
:::
:::

<div style="break-inside:avoid">

এবার সূচকগুলোর দিকে তাকাও:

| গুণ | ফল | সূচকের সম্পর্ক |
|---|---|---|
| $a^1\times a^2$ | $a^3$ | $1+2=3$ |
| $a^3\times a^2$ | $a^5$ | $3+2=5$ |
| $a^4\times a^3$ | $a^7$ | $4+3=7$ |

</div>

প্রতিবারই সূচক দুটির **যোগফল** পাওয়া যাচ্ছে।

::: fig চিত্র: $3$টি $a$ আর $2$টি $a$ মিলে $5$টি $a$
<svg viewBox="0 0 400 190" width="380" class="anim">
<rect x="60" y="40" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="78" y="61" class="lbl s1" text-anchor="middle">a</text>
<rect x="104" y="40" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="122" y="61" class="lbl s1" text-anchor="middle">a</text>
<rect x="148" y="40" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="166" y="61" class="lbl s1" text-anchor="middle">a</text>
<rect x="244" y="40" width="36" height="32" rx="5" class="fillB sB s2"/>
<text x="262" y="61" class="lbl s2" text-anchor="middle">a</text>
<rect x="288" y="40" width="36" height="32" rx="5" class="fillB sB s2"/>
<text x="306" y="61" class="lbl s2" text-anchor="middle">a</text>
<text x="122" y="28" class="lbl tA s1" text-anchor="middle">a<tspan dy="-8" font-size="11">3</tspan></text>
<text x="284" y="28" class="lbl tB s2" text-anchor="middle">a<tspan dy="-8" font-size="11">2</tspan></text>
<text x="216" y="62" class="num big s2" text-anchor="middle">×</text>
<line x1="122" y1="80" x2="150" y2="110" class="sA arrow s3"/>
<line x1="284" y1="80" x2="256" y2="110" class="sB arrow s3"/>
<rect x="92" y="116" width="36" height="32" rx="5" class="fillA sA s3"/>
<text x="110" y="137" class="lbl s3" text-anchor="middle">a</text>
<rect x="136" y="116" width="36" height="32" rx="5" class="fillA sA s3"/>
<text x="154" y="137" class="lbl s3" text-anchor="middle">a</text>
<rect x="180" y="116" width="36" height="32" rx="5" class="fillA sA s3"/>
<text x="198" y="137" class="lbl s3" text-anchor="middle">a</text>
<rect x="224" y="116" width="36" height="32" rx="5" class="fillB sB s3"/>
<text x="242" y="137" class="lbl s3" text-anchor="middle">a</text>
<rect x="268" y="116" width="36" height="32" rx="5" class="fillB sB s3"/>
<text x="286" y="137" class="lbl s3" text-anchor="middle">a</text>
<text x="200" y="176" class="lbl s4" text-anchor="middle">a<tspan dy="-8" font-size="11">3+2</tspan><tspan dy="8"> = a</tspan><tspan dy="-8" font-size="11">5</tspan></text>
</svg>
:::

::: formula সূচকের গুণনবিধি
$$a^m\times a^n=a^{m+n}\qquad (m \text{ ও } n \text{ পূর্ণসংখ্যা})$$
অর্থাৎ ভিত্তি **একই** হলে গুণের সময় ভিত্তি একটিই থাকে, সূচকগুলো যোগ হয়। ($m$ বা $n$ শূন্য বা ঋণাত্মক হলে $a\neq0$ হতে হবে।)

**কেন সত্যি?** $m$ ও $n$ স্বাভাবিক সংখ্যা ধরে ভাবো। $a^m$ এ $a$ আছে $m$টি, $a^n$ এ আছে $n$টি। গুণ করলে সব $a$ এক সারিতে আসে; মোট $a$ হয় $(m+n)$টি।
:::

::: example উদাহরণ ৯
গুণ করো: (i) $a^4\times a^5$ &emsp;(ii) $x^3\times x^8$ &emsp;(iii) $x^5\times x^9$

::: sol
প্রতিটিতে ভিত্তি একই, তাই $a^m\times a^n=a^{m+n}$ সূত্রে সূচক যোগ করি।

**(i)** $a^4\times a^5=a^{4+5}=a^9$

**(ii)** $x^3\times x^8=x^{3+8}=x^{11}$

**(iii)** $x^5\times x^9=x^{5+9}=x^{14}$

**উত্তর:** (i) $a^9$ &emsp;(ii) $x^{11}$ &emsp;(iii) $x^{14}$
:::
:::

::: tip তিন বা তার বেশি ঘাত থাকলে
সব সূচক একবারে যোগ করো: $y^2\times y\times y^4=y^{2+1+4}=y^7$। মাঝের $y$ এর লুকানো সূচক $1$ যোগ করতে ভুলো না।
:::

::: tip সূচক ঋণাত্মক হলেও নিয়ম একই

<div style="break-inside:avoid">

গুণনবিধিতে $m$ ও $n$ পূর্ণসংখ্যা, তাই ঋণাত্মক পূর্ণসংখ্যাও হতে পারে (তখন $a\neq0$)। তখনও সূচক শুধু যোগ করবে, তবে চিহ্নসহ:
$$a^5\times a^{-2}=a^{5+(-2)}=a^{5-2}=a^3$$

</div>

বিপরীত দুটি সংখ্যার যোগফল $0$, যেমন $4+(-4)=0$। তাই যোগ করে সূচক $0$-ও আসতে পারে।
:::

::: warn তিনটি প্রচলিত ভুল
- $a^3\times a^2=a^{6}$ — **ভুল**। সূচক গুণ হয় না, যোগ হয়: $a^5$।
- $a^3+a^2=a^5$ — **ভুল**। বিধিটি শুধু **গুণের**। $a=2$ হলে $a^3+a^2=8+4=12$, অথচ $a^5=32$।
- $a^3\times b^2=(ab)^5$ — **ভুল**। ভিত্তি আলাদা হলে সূচক যোগ হয় না; লিখবে $a^3b^2$।
:::

### সংখ্যা ও কয়েকটি অক্ষর একসাথে থাকলে

গুণের ক্রম বদলালে গুণফল বদলায় না। তাই একই রকম জিনিস পাশাপাশি এনে গুণ করা যায়।

::: steps সরল করার চার ধাপ
1. **সাজাও:** সংখ্যা এক দিকে, একই অক্ষরগুলো পাশাপাশি আনো।
2. **সংখ্যা গুণ করো:** সহগগুলো সাধারণ নিয়মে গুণ হবে।
3. **সূচক যোগ করো:** প্রতিটি অক্ষরের জন্য আলাদা করে।
4. **একসাথে লেখো:** আগে সংখ্যা, তারপর অক্ষরগুলো $a, b, c$ ক্রমে।
:::

::: example উদাহরণ ১০
সরল করো:

(i) $2a\times3b^2\times4c\times6a^2\times5b^3$

(ii) $a\times a\times a\times b\times c\times b\times c\times a\times c\times b$

::: sol

<div style="break-inside:avoid">

**(i)** সংখ্যা, $a$, $b$ ও $c$ আলাদা করে সাজাই।
$$\begin{aligned}
&2a\times3b^2\times4c\times6a^2\times5b^3 \\
&= (2\times3\times4\times6\times5)\times(a\times a^2)\times(b^2\times b^3)\times c \\
&= 720\times a^{1+2}\times b^{2+3}\times c \\
&= 720a^3b^5c
\end{aligned}$$

</div>

সংখ্যার গুণ: $2\times3=6$, $6\times4=24$, $24\times6=144$, $144\times5=720$।

<div style="break-inside:avoid">

**(ii)** এখানে সংখ্যা নেই, শুধু গুনতে হবে কোন অক্ষর কত বার আছে: $a$ আছে $4$ বার, $b$ আছে $3$ বার, $c$ আছে $3$ বার।
$$\begin{aligned}
&a\times a\times a\times b\times c\times b\times c\times a\times c\times b \\
&= (a\times a\times a\times a)\times(b\times b\times b)\times(c\times c\times c) \\
&= a^4b^3c^3
\end{aligned}$$

</div>

**উত্তর:** (i) $720a^3b^5c$ &emsp;(ii) $a^4b^3c^3$
:::
:::

::: warn সংখ্যা গুণ, সূচক যোগ
$2a^3\times3a^2$ এ সহগ $2$ ও $3$ **গুণ** হয়ে $6$, আর সূচক $3$ ও $2$ **যোগ** হয়ে $5$। ফল $6a^5$; $5a^5$ বা $6a^6$ নয়।
:::

### অক্ষরের মান বসিয়ে রাশির মান

অক্ষরের মান দেওয়া থাকলে অক্ষরের জায়গায় সংখ্যাটি বসাও। তখন সব ঘাতই সাধারণ সংখ্যা হয়ে যায়।

::: steps মান বের করার ধাপ
1. **বসাও:** প্রতিটি অক্ষরের জায়গায় তার মান লেখো; লুকানো গুণ চিহ্নও লেখো।
2. **ঘাত ভাঙো:** যেমন $3^2=3\times3=9$।
3. **গুণ করো:** যোগ-বিয়োগের আগে সব গুণ শেষ করো।
4. **যোগ-বিয়োগ করো:** বাম থেকে ডানে।
:::

::: example উদাহরণ ১১
$a=1$, $b=2$, $c=3$ হলে মান নির্ণয় করো: (i) $a^2+b^2+c^2$ &emsp;(ii) $a^2+2ab-c$

::: sol

<div style="break-inside:avoid">

**(i)**
$$\begin{aligned}
a^2+b^2+c^2 &= 1^2+2^2+3^2 \\
&= 1\times1+2\times2+3\times3 \\
&= 1+4+9 \\
&= 14
\end{aligned}$$

</div>

<div style="break-inside:avoid">

**(ii)** $2ab$ মানে $2\times a\times b$।
$$\begin{aligned}
a^2+2ab-c &= 1^2+2\times1\times2-3 \\
&= 1+4-3 \\
&= 5-3 \\
&= 2
\end{aligned}$$

</div>

**উত্তর:** (i) $14$ &emsp;(ii) $2$
:::
:::

::: warn $2a^3$ এ সূচকটি কার?
সূচক শুধু তার ঠিক বাঁয়ের ভিত্তির জন্য। $2a^3$ মানে $2\times a\times a\times a$; এখানে $2$ এর ঘন হয় না। $a=2$ হলে $2a^3=2\times8=16$। আগে $2\times2=4$ করে $4^3=64$ লিখলে ভুল হবে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৮৬)
**১।** সরল করো: (i) $a\times a^3$ &emsp;(ii) $a^3\times a^5$ &emsp;(iii) $a^9\times a^6$

**২।** $a=2$ হলে, $2a^3\times3a^2$ এর মান নির্ণয় করো।

**৩।** $x$ কে $m$ বার গুণ করে ঘাত, সূচক ও ভিত্তি লেখো ($m$ স্বাভাবিক সংখ্যা)।

(পাঠ্যবইয়ে ১ নম্বরের শেষ অংশটিতেও ভুলে (ii) ছাপা হয়েছে; সেটি (iii) হবে।)

::: sol
**১।** ভিত্তি একই, তাই সূচক যোগ করি।

(i) $a\times a^3=a^1\times a^3=a^{1+3}=a^4$

(ii) $a^3\times a^5=a^{3+5}=a^8$

(iii) $a^9\times a^6=a^{9+6}=a^{15}$

**উত্তর:** (i) $a^4$ &emsp;(ii) $a^8$ &emsp;(iii) $a^{15}$

<div style="break-inside:avoid">

**২।** আগে সরল করি, তারপর $a=2$ বসাই।
$$\begin{aligned}
2a^3\times3a^2 &= (2\times3)\times(a^3\times a^2) \\
&= 6a^{3+2} \\
&= 6a^5 \\
&= 6\times2^5 \\
&= 6\times(2\times2\times2\times2\times2) \\
&= 6\times32 \\
&= 192
\end{aligned}$$

</div>

**যাচাই:** সরাসরি মান বসালে $2a^3=2\times8=16$ এবং $3a^2=3\times4=12$; $16\times12=192$। মিলে গেল।

**উত্তর:** $192$

<div style="break-inside:avoid">

**৩।** $m$টি $x$ একসাথে গুণ করলে পাই
$$\underbrace{x\times x\times x\times\cdots\times x}_{m\text{ বার } x}=x^m$$

</div>

**উত্তর:** ঘাত $x^m$ ($x$ এর $m$ তম ঘাত), সূচক $m$, ভিত্তি $x$।
:::
:::
