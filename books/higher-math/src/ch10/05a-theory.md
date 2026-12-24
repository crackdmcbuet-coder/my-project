## ১০.৪ ফ্যাক্টোরিয়াল, nCr ও সাধারণ পদ

$\dbinom{7}{4}=\dfrac{7\cdot6\cdot5\cdot4}{1\cdot2\cdot3\cdot4}$ লিখতে পারো। কিন্তু $n$ আর $r$ বড় হলে এই লম্বা গুণফল লেখা বিরক্তিকর। এই অংশে আমরা গুণফলগুলোকে ছোট একটি চিহ্ন দিয়ে লিখব, তারপর পুরো বিস্তৃতি না করেই যেকোনো একটি পদ সরাসরি বের করার কৌশল শিখব।

### ফ্যাক্টোরিয়াল ($n!$)

::: concept তিনটি বই, কয়ভাবে সাজানো যায়?
তাকে পাশাপাশি তিনটি জায়গা, হাতে তিনটি আলাদা বই ক, খ, গ।

- প্রথম জায়গায় যেকোনো বই রাখা যায়: $3$ উপায়।
- দ্বিতীয় জায়গার জন্য বাকি থাকে দুটি বই: $2$ উপায়।
- শেষ জায়গায় একটিই বই বাকি: $1$ উপায়।

মোট উপায় $3\cdot2\cdot1=6$। একটি সংখ্যা থেকে শুরু করে $1$ পর্যন্ত এক এক করে কমিয়ে গুণ করা — এই গুণফলটিরই ছোট নাম **ফ্যাক্টোরিয়াল**।
:::

::: fig চিত্র: তিনটি বই সাজানোর $3!=3\cdot2\cdot1=6$টি উপায়
<svg viewBox="0 0 520 290" width="460" class="anim">
<text x="140" y="16" class="bn small b s1" text-anchor="middle">১ম জায়গা</text><text x="140" y="34" class="bn small s1" text-anchor="middle"><tspan class="num">3</tspan> উপায়</text>
<text x="260" y="16" class="bn small b s2" text-anchor="middle">২য় জায়গা</text><text x="260" y="34" class="bn small s2" text-anchor="middle"><tspan class="num">2</tspan> উপায়</text>
<text x="380" y="16" class="bn small b s3" text-anchor="middle">৩য় জায়গা</text><text x="380" y="34" class="bn small s3" text-anchor="middle"><tspan class="num">1</tspan> উপায়</text>
<circle cx="30" cy="162" r="4" class="dot"/>
<line x1="34" y1="162" x2="125" y2="82" pathLength="1" class="draw thin s1"/><rect x="125" y="68.0" width="30" height="28" rx="4" class="fillA sA s1"/><text x="140" y="87.0" class="bn s1" text-anchor="middle">ক</text>
<line x1="155" y1="82" x2="245" y2="62" pathLength="1" class="draw thin s2"/><rect x="245" y="48" width="30" height="28" rx="4" class="fillB sB s2"/><text x="260" y="67" class="bn s2" text-anchor="middle">খ</text>
<line x1="275" y1="62" x2="365" y2="62" pathLength="1" class="draw thin s3"/><rect x="365" y="48" width="30" height="28" rx="4" class="fillC sC s3"/><text x="380" y="67" class="bn s3" text-anchor="middle">গ</text>
<text x="440" y="67" class="bn b s4">ক খ গ</text>
<line x1="155" y1="82" x2="245" y2="102" pathLength="1" class="draw thin s2"/><rect x="245" y="88" width="30" height="28" rx="4" class="fillC sC s2"/><text x="260" y="107" class="bn s2" text-anchor="middle">গ</text>
<line x1="275" y1="102" x2="365" y2="102" pathLength="1" class="draw thin s3"/><rect x="365" y="88" width="30" height="28" rx="4" class="fillB sB s3"/><text x="380" y="107" class="bn s3" text-anchor="middle">খ</text>
<text x="440" y="107" class="bn b s4">ক গ খ</text>
<line x1="34" y1="162" x2="125" y2="162" pathLength="1" class="draw thin s1"/><rect x="125" y="148.0" width="30" height="28" rx="4" class="fillB sB s1"/><text x="140" y="167.0" class="bn s1" text-anchor="middle">খ</text>
<line x1="155" y1="162" x2="245" y2="142" pathLength="1" class="draw thin s2"/><rect x="245" y="128" width="30" height="28" rx="4" class="fillA sA s2"/><text x="260" y="147" class="bn s2" text-anchor="middle">ক</text>
<line x1="275" y1="142" x2="365" y2="142" pathLength="1" class="draw thin s3"/><rect x="365" y="128" width="30" height="28" rx="4" class="fillC sC s3"/><text x="380" y="147" class="bn s3" text-anchor="middle">গ</text>
<text x="440" y="147" class="bn b s4">খ ক গ</text>
<line x1="155" y1="162" x2="245" y2="182" pathLength="1" class="draw thin s2"/><rect x="245" y="168" width="30" height="28" rx="4" class="fillC sC s2"/><text x="260" y="187" class="bn s2" text-anchor="middle">গ</text>
<line x1="275" y1="182" x2="365" y2="182" pathLength="1" class="draw thin s3"/><rect x="365" y="168" width="30" height="28" rx="4" class="fillA sA s3"/><text x="380" y="187" class="bn s3" text-anchor="middle">ক</text>
<text x="440" y="187" class="bn b s4">খ গ ক</text>
<line x1="34" y1="162" x2="125" y2="242" pathLength="1" class="draw thin s1"/><rect x="125" y="228.0" width="30" height="28" rx="4" class="fillC sC s1"/><text x="140" y="247.0" class="bn s1" text-anchor="middle">গ</text>
<line x1="155" y1="242" x2="245" y2="222" pathLength="1" class="draw thin s2"/><rect x="245" y="208" width="30" height="28" rx="4" class="fillA sA s2"/><text x="260" y="227" class="bn s2" text-anchor="middle">ক</text>
<line x1="275" y1="222" x2="365" y2="222" pathLength="1" class="draw thin s3"/><rect x="365" y="208" width="30" height="28" rx="4" class="fillB sB s3"/><text x="380" y="227" class="bn s3" text-anchor="middle">খ</text>
<text x="440" y="227" class="bn b s4">গ ক খ</text>
<line x1="155" y1="242" x2="245" y2="262" pathLength="1" class="draw thin s2"/><rect x="245" y="248" width="30" height="28" rx="4" class="fillB sB s2"/><text x="260" y="267" class="bn s2" text-anchor="middle">খ</text>
<line x1="275" y1="262" x2="365" y2="262" pathLength="1" class="draw thin s3"/><rect x="365" y="248" width="30" height="28" rx="4" class="fillA sA s3"/><text x="380" y="267" class="bn s3" text-anchor="middle">ক</text>
<text x="440" y="267" class="bn b s4">গ খ ক</text>
</svg>
:::

ছোট সংখ্যাগুলোর জন্য লিখে দেখো:

| ফ্যাক্টোরিয়াল | গুণফল | মান |
|---|---|---|
| $1!$ | $1$ | $1$ |
| $2!$ | $2\cdot1$ | $2$ |
| $3!$ | $3\cdot2\cdot1$ | $6$ |
| $4!$ | $4\cdot3\cdot2\cdot1$ | $24$ |
| $5!$ | $5\cdot4\cdot3\cdot2\cdot1$ | $120$ |
| $6!$ | $6\cdot5\cdot4\cdot3\cdot2\cdot1$ | $720$ |

গুণনীয়কগুলোকে প্রথম সংখ্যাটির সাহায্যেও লেখা যায়:

$$4!=4\cdot(4-1)\cdot(4-2)\cdot(4-3), \qquad 5!=5\cdot(5-1)\cdot(5-2)\cdot(5-3)\cdot(5-4)$$

$4$ বা $5$ এর জায়গায় $n$ বসালেই সাধারণ সংজ্ঞাটি পাওয়া যায়।

::: formula ফ্যাক্টোরিয়াল (Factorial)
$n$ ধনাত্মক পূর্ণসংখ্যা হলে
$$n!=n(n-1)(n-2)(n-3)\cdots3\cdot2\cdot1$$
$n!$ কে পড়া হয় **ফ্যাক্টোরিয়াল $n$**। যেমন, $3!$ হলো ফ্যাক্টোরিয়াল তিন, $4!$ হলো ফ্যাক্টোরিয়াল চার।
:::

::: tip পুরোটা না ভেঙে মাঝপথে থামো
$n!$ এর ভেতরে ছোট ফ্যাক্টোরিয়ালগুলো লুকিয়ে থাকে:
$$n!=n\cdot(n-1)!=n(n-1)\cdot(n-2)!$$
তাই ভাগের সময় কাটাকাটি সহজ: $\dfrac{10!}{8!}=\dfrac{10\cdot9\cdot8!}{8!}=90$।
:::

::: warn
ফ্যাক্টোরিয়ালকে ভেঙে যোগ বা ভাগ করা যায় না। $3!+2!=6+2=8$, কিন্তু $5!=120$। একইভাবে $\dfrac{6!}{3!}=120$, যা $2!$ এর সমান নয়।
:::

### দ্বিপদী সহগ থেকে ${}^{n}C_{r}$

আগে শেখা নিয়মে $\dbinom{5}{3}$ এর লবে $5$ থেকে শুরু করে তিনটি উৎপাদক, হরে $1$ থেকে $3$ পর্যন্ত গুণফল। লবটি "অসম্পূর্ণ $5!$": শেষের $2\cdot1$ নেই। লব ও হরকে $2\cdot1$ দিয়ে গুণ করলেই লব পূর্ণ হয়ে যায়, মান বদলায় না।

$$\begin{aligned}
\binom{5}{3} &= \frac{5\cdot4\cdot3}{1\cdot2\cdot3} = \frac{5\cdot4\cdot3\cdot2\cdot1}{(1\cdot2\cdot3)\cdot(2\cdot1)} \\[2pt]
&= \frac{5!}{3!\times2!} = \frac{5!}{3!\times(5-3)!}
\end{aligned}$$

$\dbinom{7}{4}$ এর বেলায় লবে $3\cdot2\cdot1$ কম আছে:

$$\begin{aligned}
\binom{7}{4} &= \frac{7\cdot6\cdot5\cdot4}{1\cdot2\cdot3\cdot4} = \frac{7\cdot6\cdot5\cdot4\cdot3\cdot2\cdot1}{(1\cdot2\cdot3\cdot4)\cdot(3\cdot2\cdot1)} \\[2pt]
&= \frac{7!}{4!\times3!} = \frac{7!}{4!\times(7-4)!}
\end{aligned}$$

সাধারণভাবেও একই কৌশল। লব ও হরকে $(n-r)!$ দিয়ে গুণ করো:

$$\begin{aligned}
\binom{n}{r} &= \frac{n(n-1)(n-2)\cdots(n-r+1)}{r!} \\[2pt]
&= \frac{n(n-1)\cdots(n-r+1)\times(n-r)!}{r!\times(n-r)!} = \frac{n!}{r!\,(n-r)!}
\end{aligned}$$

ডান পাশের এই রাশিটির প্রতীক ${}^{n}C_{r}$। ($r=0$ বা $r=n$ হলে সূত্রে $0!$ আসে; তার মান $1$ ধরলে সূত্রটি সেখানেও ঠিক থাকে। কারণটি একটু পরেই দেখবে।)

::: formula ${}^{n}C_{r}$ এর সূত্র
$n$ ধনাত্মক পূর্ণসংখ্যা এবং $r=0,1,2,\ldots,n$ হলে
$$\binom{n}{r}={}^{n}C_{r}=\frac{n!}{r!\,(n-r)!}$$
$\dbinom{n}{r}$ ও ${}^{n}C_{r}$ একই মানের দুটি লেখার ধরন। অর্থাৎ
$$\binom{n}{1}={}^{n}C_{1},\quad \binom{n}{2}={}^{n}C_{2},\quad \binom{n}{3}={}^{n}C_{3},\ \ldots,\ \binom{n}{n}={}^{n}C_{n}$$
:::

::: concept ${}^{n}C_{r}$ আসলে কী গোনে?
$n$টি আলাদা জিনিস থেকে $r$টি **বেছে নেওয়ার** উপায় ${}^{n}C_{r}$টি। চার বন্ধু ক, খ, গ, ঘ থেকে দুজন বাছতে পারো ছয়ভাবে: কখ, কগ, কঘ, খগ, খঘ, গঘ। সূত্রেও ${}^{4}C_{2}=\dfrac{4!}{2!\,2!}=6$।

১০.২ ও ১০.৩ এ বন্ধনী বাছার হিসাবটিও ঠিক এটিই ছিল: $n$টি বন্ধনীর মধ্যে কোন $r$টি থেকে $y$ নেবে, তা বাছা যায় ${}^{n}C_{r}$ ভাবে। তাই $x^{n-r}y^r$ এর সহগ ${}^{n}C_{r}$।
:::

### $0!$ এর মান $1$ কেন

সংজ্ঞা অনুযায়ী $n!$ মানে $n$ থেকে $1$ পর্যন্ত গুণ, যা দিয়ে $0!$ বোঝা যায় না। অথচ $r=n$ বসালে সূত্রে $0!$ এসে পড়ে:

$${}^{n}C_{n}=\frac{n!}{n!\,(n-n)!}=\frac{n!}{n!\,0!}=\frac{1}{0!}$$

এদিকে আমরা জানি, বিস্তৃতির শেষ সহগ $\dbinom{n}{n}={}^{n}C_{n}=1$। দুটি মান মেলাতে হলে

$$1=\frac{1}{0!} \quad\Rightarrow\quad 0!=1$$

একটি ধারা দেখেও এটি স্বাভাবিক লাগে: $4!=24$ কে $4$ দিয়ে ভাগ করলে $3!=6$, তাকে $3$ দিয়ে ভাগ করলে $2!=2$, তাকে $2$ দিয়ে ভাগ করলে $1!=1$, আর তাকে $1$ দিয়ে ভাগ করলে $0!=1$।

::: formula মনে রাখো
$$n!=n(n-1)(n-2)\cdots3\cdot2\cdot1, \qquad 0!=1$$
$$\binom{n}{r}={}^{n}C_{r}=\frac{n!}{r!\,(n-r)!}$$
$$\binom{n}{0}={}^{n}C_{0}=1, \qquad \binom{n}{n}={}^{n}C_{n}=1$$
:::

::: example বাড়তি উদাহরণ: ${}^{n}C_{r}$ এর মান ও অজানা $n$
**(ক)** ${}^{8}C_{3}$ এর মান নির্ণয় করো।  **(খ)** ${}^{n}C_{2}=21$ হলে $n$ এর মান কত?

::: sol
**(ক)** বড় ফ্যাক্টোরিয়ালকে হরের বড় ফ্যাক্টোরিয়াল পর্যন্ত ভেঙে থামো।
$${}^{8}C_{3}=\frac{8!}{3!\,(8-3)!}=\frac{8\cdot7\cdot6\cdot5!}{3!\cdot5!}=\frac{8\cdot7\cdot6}{6}=56$$

**(খ)**
$$\begin{aligned}
\frac{n!}{2!\,(n-2)!} &= 21 \\
\frac{n(n-1)\,(n-2)!}{2\,(n-2)!} &= 21 \\
n(n-1) &= 42 \\
n^2-n-42 &= 0 \\
(n-7)(n+6) &= 0
\end{aligned}$$
$n$ ধনাত্মক পূর্ণসংখ্যা, তাই $n=-6$ গ্রহণযোগ্য নয়। $\therefore n=7$।

**উত্তর:** (ক) $56$; (খ) $n=7$
:::
:::

### সহগগুলো দুই দিক থেকে একই

$n$টি জিনিস থেকে $r$টি বেছে নেওয়া মানে বাকি $n-r$টি ফেলে রাখা। তাই $r$টি বাছার উপায় আর $n-r$টি বাছার উপায় সমান। সূত্র থেকেও দেখো:

$${}^{n}C_{n-r}=\frac{n!}{(n-r)!\,\{n-(n-r)\}!}=\frac{n!}{(n-r)!\,r!}={}^{n}C_{r}$$

::: formula প্রতিসমতা
$${}^{n}C_{r}={}^{n}C_{n-r} \qquad (r=0,1,2,\ldots,n)$$
বিস্তৃতির শুরু থেকে গোনা পদ আর শেষ থেকে গোনা একই নম্বর পদের দ্বিপদী সহগ সমান।
:::

::: fig চিত্র: ${}^{6}C_{0}$ থেকে ${}^{6}C_{6}$; একই রঙের জোড়া সমান, মাঝেরটি সবচেয়ে বড়
<svg viewBox="0 0 480 262" width="430" class="anim">
<line x1="25" y1="160" x2="455" y2="160" class="axis"/>
<rect x="42" y="154" width="36" height="6" class="fillA sA s1"/><text x="60" y="147" class="num b tA s1" text-anchor="middle">1</text>
<text x="60" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">0</tspan></text>
<rect x="102" y="124" width="36" height="36" class="fillB sB s2"/><text x="120" y="117" class="num b tB s2" text-anchor="middle">6</text>
<text x="120" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">1</tspan></text>
<rect x="162" y="70" width="36" height="90" class="fillC sC s3"/><text x="180" y="63" class="num b tC s3" text-anchor="middle">15</text>
<text x="180" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">2</tspan></text>
<rect x="222" y="40" width="36" height="120" class="fillD sD s4"/><text x="240" y="33" class="num b tD s4" text-anchor="middle">20</text>
<text x="240" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">3</tspan></text>
<rect x="282" y="70" width="36" height="90" class="fillC sC s3"/><text x="300" y="63" class="num b tC s3" text-anchor="middle">15</text>
<text x="300" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">4</tspan></text>
<rect x="342" y="124" width="36" height="36" class="fillB sB s2"/><text x="360" y="117" class="num b tB s2" text-anchor="middle">6</text>
<text x="360" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">5</tspan></text>
<rect x="402" y="154" width="36" height="6" class="fillA sA s1"/><text x="420" y="147" class="num b tA s1" text-anchor="middle">1</text>
<text x="420" y="180" class="num" text-anchor="middle"><tspan font-size="10" dy="-6">6</tspan><tspan dy="6">C</tspan><tspan font-size="10" dy="4">6</tspan></text>
<path d="M60 190 V250 H420 V190" pathLength="1" class="draw sA s1"/>
<path d="M120 190 V228 H360 V190" pathLength="1" class="draw sB s2"/>
<path d="M180 190 V206 H300 V190" pathLength="1" class="draw sC s3"/>
</svg>
:::

::: steps হাতে-কলমে ${}^{n}C_{r}$ এর মান বের করার ধাপ
1. **ছোটটি নাও:** $r$ ও $n-r$ এর মধ্যে যেটি ছোট, সেটি দিয়ে লেখো। যেমন, ${}^{20}C_{18}={}^{20}C_{2}$।
2. **লব লেখো:** $n$ থেকে শুরু করে এক এক করে কমিয়ে ততগুলো উৎপাদক। এখানে দুটি: $20\cdot19$।
3. **হর লেখো:** ওই ছোট সংখ্যাটির ফ্যাক্টোরিয়াল। এখানে $2!=2$।
4. **কাটাকাটি করো:** $\dfrac{20\cdot19}{2}=190$। উত্তর সব সময় পূর্ণসংখ্যা হবে; ভগ্নাংশ এলে হিসাবে ভুল আছে।
:::

::: example বাড়তি উদাহরণ: দুটি সহগ সমান হলে $n$
${}^{n}C_{4}={}^{n}C_{6}$ হলে $n$ এর মান নির্ণয় করো।

::: sol
সূত্র বসিয়ে দুই পক্ষ থেকে $n!$ বাদ দিই, তারপর আড়গুণন করি। খেয়াল করো, $(n-4)!=(n-4)(n-5)\cdot(n-6)!$।
$$\begin{aligned}
\frac{n!}{4!\,(n-4)!} &= \frac{n!}{6!\,(n-6)!} \\
\frac{6!}{4!} &= \frac{(n-4)!}{(n-6)!} \\
6\cdot5 &= (n-4)(n-5) \\
n^2-9n+20 &= 30 \\
n^2-9n-10 &= 0 \\
(n-10)(n+1) &= 0
\end{aligned}$$
${}^{n}C_{6}$ থাকতে হলে $n\geq6$ হতে হবে, তাই $n=10$।

**সহজ পথ:** ${}^{n}C_{4}={}^{n}C_{n-4}$। $4\neq6$ বলে $n-4=6$, অর্থাৎ $n=4+6=10$।

**উত্তর:** $n=10$
:::
:::

### ${}^{n}C_{r}$ দিয়ে দ্বিপদী উপপাদ্য

উপপাদ্যটি আগেরটিই, শুধু $\dbinom{n}{r}$ এর বদলে ${}^{n}C_{r}$ লেখা হচ্ছে। প্রতিটি সহগ ভেঙে লিখলে হরে $2!$, $3!$ আসে:

$${}^{n}C_{1}=n, \qquad {}^{n}C_{2}=\frac{n(n-1)}{2!}, \qquad {}^{n}C_{3}=\frac{n(n-1)(n-2)}{3!}$$

::: formula $(1+y)^n$ এর বিস্তৃতি ($n$ ধনাত্মক পূর্ণসংখ্যা)
$$(1+y)^n=1+{}^{n}C_{1}y+{}^{n}C_{2}y^2+{}^{n}C_{3}y^3+\cdots+{}^{n}C_{r}y^r+\cdots+{}^{n}C_{n}y^n$$
$$(1+y)^n=1+ny+\frac{n(n-1)}{2!}y^2+\frac{n(n-1)(n-2)}{3!}y^3+\cdots+y^n$$
$2!=1\cdot2$ ও $3!=1\cdot2\cdot3$ বলে একে এভাবেও লেখা হয়:
$$(1+y)^n=1+ny+\frac{n(n-1)}{1\cdot2}y^2+\frac{n(n-1)(n-2)}{1\cdot2\cdot3}y^3+\cdots+y^n$$
:::

::: formula $(x+y)^n$ এর বিস্তৃতি ($n$ ধনাত্মক পূর্ণসংখ্যা)
$$\begin{aligned}
(x+y)^n = x^n &+ {}^{n}C_{1}x^{n-1}y+{}^{n}C_{2}x^{n-2}y^2+{}^{n}C_{3}x^{n-3}y^3+\cdots \\
&+{}^{n}C_{r}x^{n-r}y^r+\cdots+{}^{n}C_{n}y^n
\end{aligned}$$
$$\begin{aligned}
(x+y)^n = x^n &+ nx^{n-1}y+\frac{n(n-1)}{2!}x^{n-2}y^2 \\
&+\frac{n(n-1)(n-2)}{3!}x^{n-3}y^3+\cdots+y^n
\end{aligned}$$
হরে $2!$ ও $3!$ এর জায়গায় $1\cdot2$ ও $1\cdot2\cdot3$ লিখলে:
$$\begin{aligned}
(x+y)^n = x^n &+ nx^{n-1}y+\frac{n(n-1)}{1\cdot2}x^{n-2}y^2 \\
&+\frac{n(n-1)(n-2)}{1\cdot2\cdot3}x^{n-3}y^3+\cdots+y^n
\end{aligned}$$
:::

::: example উদাহরণ ৮
$\left(x-\dfrac{1}{x^2}\right)^5$ কে বিস্তৃত করো।

::: sol
এখানে প্রথম পদ $x$, দ্বিতীয় পদ $-\dfrac{1}{x^2}$ (চিহ্নসহ) এবং $n=5$। মোট পদ হবে $5+1=6$টি। সূত্রে বসাই:

$$\begin{aligned}
\left(x-\frac{1}{x^2}\right)^5 = x^5 &+ {}^{5}C_{1}x^4\left(-\frac{1}{x^2}\right)+{}^{5}C_{2}x^3\left(-\frac{1}{x^2}\right)^2 \\
&+{}^{5}C_{3}x^2\left(-\frac{1}{x^2}\right)^3+{}^{5}C_{4}x\left(-\frac{1}{x^2}\right)^4+{}^{5}C_{5}\left(-\frac{1}{x^2}\right)^5
\end{aligned}$$

সহগগুলো: ${}^{5}C_{1}={}^{5}C_{4}=5$, ${}^{5}C_{2}={}^{5}C_{3}=\dfrac{5\cdot4}{2!}=10$, ${}^{5}C_{5}=1$। ঋণাত্মক পদের বিজোড় ঘাত ঋণাত্মক, জোড় ঘাত ধনাত্মক। তাই

$$\begin{aligned}
&= x^5-5x^4\cdot\frac{1}{x^2}+10x^3\cdot\frac{1}{x^4}-10x^2\cdot\frac{1}{x^6}+5x\cdot\frac{1}{x^8}-\frac{1}{x^{10}} \\
&= x^5-5x^2+\frac{10}{x}-\frac{10}{x^4}+\frac{5}{x^7}-\frac{1}{x^{10}}
\end{aligned}$$

**যাচাই:** $x=1$ বসালে বামপক্ষ $(1-1)^5=0$, ডানপক্ষ $1-5+10-10+5-1=0$।

**উত্তর:** $x^5-5x^2+\dfrac{10}{x}-\dfrac{10}{x^4}+\dfrac{5}{x^7}-\dfrac{1}{x^{10}}$
:::
:::

::: example উদাহরণ ৯
$\left(2x^2-\dfrac{1}{x^2}\right)^8$ এর বিস্তৃতির প্রথম চারটি পদ নির্ণয় করো।

::: sol
প্রথম পদ $2x^2$, দ্বিতীয় পদ $-\dfrac{1}{x^2}$, $n=8$।

$$\begin{aligned}
\left(2x^2-\frac{1}{x^2}\right)^8 = (2x^2)^8 &+ {}^{8}C_{1}(2x^2)^7\left(-\frac{1}{x^2}\right)+{}^{8}C_{2}(2x^2)^6\left(-\frac{1}{x^2}\right)^2 \\
&+{}^{8}C_{3}(2x^2)^5\left(-\frac{1}{x^2}\right)^3+\cdots
\end{aligned}$$

${}^{8}C_{1}=8$, ${}^{8}C_{2}=\dfrac{8\cdot7}{2!}=28$, ${}^{8}C_{3}=\dfrac{8\cdot7\cdot6}{3!}=56$। এবার $2$ ও $x$ এর ঘাত আলাদা করি:

$$\begin{aligned}
&= 2^8x^{16}-8\cdot2^7x^{14}\cdot\frac{1}{x^2}+28\cdot2^6x^{12}\cdot\frac{1}{x^4}-56\cdot2^5x^{10}\cdot\frac{1}{x^6}+\cdots \\
&= 256x^{16}-8\cdot128x^{12}+28\cdot64x^{8}-56\cdot32x^{4}+\cdots \\
&= 256x^{16}-1024x^{12}+1792x^8-1792x^4+\cdots
\end{aligned}$$

**উত্তর:** $256x^{16}-1024x^{12}+1792x^8-1792x^4+\cdots$
:::
:::

::: warn বন্ধনী ছাড়া লিখো না
$(2x^2)^7=2^7x^{14}$, কিন্তু অনেকে লেখে $2x^{14}$। সহগ $2$ এরও ঘাত হবে। তেমনি $\left(-\dfrac{1}{x^2}\right)^3=-\dfrac{1}{x^6}$; বিয়োগ চিহ্নটি দ্বিতীয় পদের অংশ, তাকে ফেলে রাখলে পদের চিহ্ন ভুল হবে।
:::
