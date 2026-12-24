### বন্ধনীর আগে সংখ্যা থাকলে

::: concept দুই প্যাকেট খাবার
একটি প্যাকেটে আছে $3$টি বিস্কুট ও $1$টি কেক। এমন $2$টি প্যাকেটে থাকবে $6$টি বিস্কুট ও $2$টি কেক। শুধু বিস্কুট দ্বিগুণ হয় না, কেকও দ্বিগুণ হয়।

<div style="break-inside:avoid">

বন্ধনী ঠিক এই প্যাকেটের মতো। একটি বিস্কুটের দাম $x$ টাকা ও একটি কেকের দাম $y$ টাকা হলে
$$2(3x+y)=(3x+y)+(3x+y)=6x+2y$$

</div>

:::

::: formula বন্ধনীর প্রতিটি পদে গুণ
$$m(a+b)=ma+mb \qquad m(a-b)=ma-mb$$
$$-m(a+b)=-ma-mb \qquad {-m}(a-b)=-ma+mb$$

- বন্ধনীর আগের সংখ্যা দিয়ে ভেতরের **প্রতিটি** পদের সহগকে গুণ করতে হয়।
- আগে $+$ থাকলে ভেতরের চিহ্ন একই থাকে; আগে $-$ থাকলে প্রতিটি পদের চিহ্ন বদলায়।
:::

কেন $-3(a-b)=-3a+3b$? কারণ $3(a-b)=3a-3b$, আর এটি বিয়োগ করা মানে দুটি পদেরই চিহ্ন বদলানো।

::: fig চিত্র: $-3(3a-b+9c)=-9a+3b-27c$; বাইরের $-3$ ভেতরের প্রতিটি পদে যায়
<svg viewBox="0 0 380 190" width="360" class="anim">
<text x="50" y="92" class="num b tB big" text-anchor="middle">−3</text>
<text x="84" y="92" class="num big" text-anchor="middle">(</text>
<text x="130" y="92" class="num big" text-anchor="middle">3a</text>
<text x="220" y="92" class="num big" text-anchor="middle">−b</text>
<text x="310" y="92" class="num big" text-anchor="middle">+9c</text>
<text x="350" y="92" class="num big" text-anchor="middle">)</text>
<path d="M50 70 Q90 42 128 70" class="sA arrow s1"/>
<path d="M50 70 Q135 14 218 70" class="sB arrow s2"/>
<path d="M50 70 Q180 -14 308 70" class="sC arrow s3"/>
<line x1="130" y1="102" x2="130" y2="130" class="sA arrow s1"/>
<line x1="220" y1="102" x2="220" y2="130" class="sB arrow s2"/>
<line x1="310" y1="102" x2="310" y2="130" class="sC arrow s3"/>
<rect x="95" y="134" width="70" height="36" rx="6" class="fillA sA s1"/>
<rect x="185" y="134" width="70" height="36" rx="6" class="fillB sB s2"/>
<rect x="275" y="134" width="70" height="36" rx="6" class="fillC sC s3"/>
<text x="130" y="158" class="num b s1" text-anchor="middle">−9a</text>
<text x="220" y="158" class="num b s2" text-anchor="middle">+3b</text>
<text x="310" y="158" class="num b s3" text-anchor="middle">−27c</text>
</svg>
:::

::: example বাড়তি উদাহরণ: বন্ধনী খুলে সরল
$2(3x-y)-3(x-2y)$ সরল করো।

::: sol
$$\begin{aligned}
2(3x-y)-3(x-2y) &= 6x-2y-3x+6y && [\text{বন্ধনী খুলে}] \\
&= 6x-3x-2y+6y && [\text{সদৃশ পদ পাশাপাশি}] \\
&= 3x+4y
\end{aligned}$$

**উত্তর:** $3x+4y$
:::
:::

::: example উদাহরণ ১৮
$p$, $q$, $r$ তিনটি বীজগণিতীয় রাশি, যেখানে $p=7a+5b+6c$, $q=3a-b+9c$ এবং $r=-3c+6b+4a$।

(ক) $a=1$, $b=2$, $c=3$ হলে $q$ এর মান নির্ণয় করো।

(খ) $2p-3q+5r$ এর মান নির্ণয় করো।

(গ) প্রমাণ করো যে, রাশি তিনটির যোগফল প্রথম রাশির দ্বিগুণের সমান।

::: sol

<div style="break-inside:avoid">

**(ক)** অক্ষরের জায়গায় মান বসাই। $3a$ মানে $3\times a$, আর $9c$ মানে $9\times c$।

$$\begin{aligned}
q &= 3a-b+9c \\
&= 3\times1-2+9\times3 \\
&= 3-2+27 \\
&= 28
\end{aligned}$$

</div>

**উত্তর:** $28$

<div style="break-inside:avoid">

**(খ)** প্রতিটি রাশি বন্ধনীতে বসিয়ে আলাদা করে গুণ করি:

$$\begin{aligned}
2p &= 2(7a+5b+6c)=14a+10b+12c \\
-3q &= -3(3a-b+9c)=-9a+3b-27c \\
5r &= 5(-3c+6b+4a)=-15c+30b+20a
\end{aligned}$$

</div>

<div style="break-inside:avoid">

এবার তিনটি একসঙ্গে করে সদৃশ পদ পাশাপাশি আনি:

$$\begin{aligned}
&2p-3q+5r \\
&= 14a+10b+12c-9a+3b-27c-15c+30b+20a \\
&= (14a-9a+20a)+(10b+3b+30b)+(12c-27c-15c) \\
&= 25a+43b-30c
\end{aligned}$$

</div>

**উত্তর:** $25a+43b-30c$

<div style="break-inside:avoid">

**(গ)** $r$ এর পদগুলো $a$, $b$, $c$ ক্রমে সাজালে $r=4a+6b-3c$। সদৃশ পদ নিচে নিচে লিখে যোগ করি:

$$\begin{array}{rrr}
7a & +5b & +6c \\
3a & -b & +9c \\
4a & +6b & -3c \\ \hline
14a & +10b & +12c
\end{array}$$

</div>

$$\begin{aligned}
\therefore\ p+q+r &= 14a+10b+12c \\
&= 2\times7a+2\times5b+2\times6c \\
&= 2(7a+5b+6c) \\
&= 2p
\end{aligned}$$

অর্থাৎ রাশি তিনটির যোগফল প্রথম রাশির দ্বিগুণের সমান। **(প্রমাণিত)**
:::
:::

::: warn রাশি বসানোর সময় বন্ধনী দিতে ভুলো না
$-3q$ লিখতে গিয়ে $-3\times3a-b+9c$ লিখলে $-3$ শুধু প্রথম পদে গুণ হয়। সঠিক হলো $-3(3a-b+9c)$।
:::

### পাঠ্যবইয়ের কাজ

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ৯১)
বিয়োগ করো:

(i) $8a-4b+6c$ থেকে $-4b+3a-4c$

(ii) $2x^3-4x^2+3x+1$ থেকে $x^3-4x^2+3x-2$

(iii) $x^2+3xy^2+3x^2y+y^2$ থেকে $-2x^2+4x^2y-3xy^2+2y^2$

::: sol

<div style="break-inside:avoid">

**(i)** বিয়োজ্যকে $a$, $b$, $c$ ক্রমে সাজালে $3a-4b-4c$। চিহ্ন বদলে পাই $-3a+4b+4c$।

$$\begin{array}{rrr}
8a & -4b & +6c \\
-3a & +4b & +4c \\ \hline
5a & +0 & +10c
\end{array}$$

</div>

**উত্তর:** $5a+10c$

<div style="break-inside:avoid">

**(ii)** চিহ্ন বদলে বিয়োজ্য হয় $-x^3+4x^2-3x+2$।

$$\begin{array}{rrrr}
2x^3 & -4x^2 & +3x & +1 \\
-x^3 & +4x^2 & -3x & +2 \\ \hline
x^3 & +0 & +0 & +3
\end{array}$$

</div>

**উত্তর:** $x^3+3$

<div style="break-inside:avoid">

**(iii)** চিহ্ন বদলে বিয়োজ্য হয় $2x^2-4x^2y+3xy^2-2y^2$। প্রথম রাশির ক্রমে ($x^2$, $xy^2$, $x^2y$, $y^2$) সাজিয়ে লিখি:

$$\begin{array}{rrrr}
x^2 & +3xy^2 & +3x^2y & +y^2 \\
2x^2 & +3xy^2 & -4x^2y & -2y^2 \\ \hline
3x^2 & +6xy^2 & -x^2y & -y^2
\end{array}$$

</div>

**উত্তর:** $3x^2+6xy^2-x^2y-y^2$
:::
:::

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ৯১)
যোগ ও বিয়োগ চিহ্ন ব্যবহার করে সদৃশ ও বিসদৃশ পদের তিনটি বীজগণিতীয় রাশি তৈরি করো এবং তাদের একটি থেকে আরেকটি বিয়োগ করো।

::: sol

<div style="break-inside:avoid">

নিজের পছন্দমতো রাশি নিতে পারো। একটি নমুনা:

$$A=6x+2y-5,\qquad B=2x-3y+z,\qquad C=-x+4y+3$$

</div>

এখানে $6x$, $2x$, $-x$ সদৃশ পদ; $2y$, $-3y$, $4y$ সদৃশ পদ; আর $6x$, $2y$, $z$ পরস্পর বিসদৃশ।

<div style="break-inside:avoid">

**$A$ থেকে $B$ বিয়োগ:** $B$-এর চিহ্ন বদলে পাই $-2x+3y-z$।

$$\begin{array}{rrrr}
6x & +2y &  & -5 \\
-2x & +3y & -z &  \\ \hline
4x & +5y & -z & -5
\end{array}$$

</div>

**উত্তর:** নমুনা রাশিতে $A-B=4x+5y-z-5$
:::
:::
