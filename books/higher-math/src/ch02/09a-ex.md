::: q ৫
সরল করো:

(ক) $\dfrac{(a+b)^2-ab}{(b-c)(a-c)}+\dfrac{(b+c)^2-bc}{(c-a)(b-a)}+\dfrac{(c+a)^2-ca}{(a-b)(c-b)}$

(খ) $\dfrac{a}{(a-b)(a-c)(x-a)}+\dfrac{b}{(b-c)(b-a)(x-b)}+\dfrac{c}{(c-a)(c-b)(x-c)}$

(গ) $\dfrac{1}{(1+x)}+\dfrac{2}{(1+x^2)}+\dfrac{4}{(1+x^4)}+\dfrac{8}{(1+x^8)}+\dfrac{16}{(x^{16}-1)}$
:::
::: sol
::: tip হরগুলোকে চক্রক্রমে সাজাও
(ক) ও (খ)-তে আগে সব হর $(a-b),\ (b-c),\ (c-a)$ দিয়ে লেখো। একটি উৎপাদক উল্টালে একটি ঋণচিহ্ন আসে: $a-c=-(c-a)$, $b-a=-(a-b)$, $c-b=-(b-c)$।
:::

**(ক)** প্রথমে লবগুলো সরল করি:

$$(a+b)^2-ab=a^2+2ab+b^2-ab=a^2+ab+b^2$$

একইভাবে $(b+c)^2-bc=b^2+bc+c^2$ এবং $(c+a)^2-ca=c^2+ca+a^2$।

প্রতিটি হরে একটি করে উৎপাদক উল্টে পাই,

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= -\frac{a^2+ab+b^2}{(b-c)(c-a)}-\frac{b^2+bc+c^2}{(c-a)(a-b)}-\frac{c^2+ca+a^2}{(a-b)(b-c)}
\end{aligned}$$

সাধারণ হর $(a-b)(b-c)(c-a)$ নিলে লব হয়

$$-\left\{(a-b)(a^2+ab+b^2)+(b-c)(b^2+bc+c^2)+(c-a)(c^2+ca+a^2)\right\}$$

এখন $(p-q)(p^2+pq+q^2)=p^3-q^3$ সূত্র ব্যবহার করে,

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{-\left\{(a^3-b^3)+(b^3-c^3)+(c^3-a^3)\right\}}{(a-b)(b-c)(c-a)} \\
&= \frac{0}{(a-b)(b-c)(c-a)} \\
&= 0
\end{aligned}$$

**উত্তর:** $0$

**(খ)** হরগুলোকে চক্রক্রমে সাজিয়ে,

$$\begin{aligned}
&\text{প্রদত্ত রাশি} \\
&= -\frac{a}{(a-b)(c-a)(x-a)}-\frac{b}{(b-c)(a-b)(x-b)}-\frac{c}{(c-a)(b-c)(x-c)} \\
&= \frac{-N}{(a-b)(b-c)(c-a)(x-a)(x-b)(x-c)} \quad\cdots\cdots (1)
\end{aligned}$$

যেখানে

$$\begin{aligned}
N ={}& a(b-c)(x-b)(x-c)+b(c-a)(x-c)(x-a) \\
&+c(a-b)(x-a)(x-b)
\end{aligned}$$

$(x-b)(x-c)=x^2-(b+c)x+bc$ এবং অনুরূপ দুটি গুণফল বসিয়ে $N$-কে $x$ এর ঘাত অনুযায়ী সাজাই:

- $x^2$ এর সহগ: $a(b-c)+b(c-a)+c(a-b)=ab-ca+bc-ab+ca-bc=0$
- ধ্রুবপদ: $abc(b-c)+abc(c-a)+abc(a-b)=abc(b-c+c-a+a-b)=0$
- $x$ এর সহগ: $-\left\{a(b-c)(b+c)+b(c-a)(c+a)+c(a-b)(a+b)\right\}$

$x$ এর সহগের ভেতরের রাশিটিকে $a$ এর ঘাত অনুযায়ী সাজিয়ে উৎপাদকে বিশ্লেষণ করি:

$$\begin{aligned}
&a(b^2-c^2)+b(c^2-a^2)+c(a^2-b^2) \\
&= -a^2b+a^2c+ab^2-ac^2+bc^2-b^2c \\
&= -a^2(b-c)+a(b^2-c^2)-bc(b-c) \\
&= (b-c)\left\{-a^2+a(b+c)-bc\right\} \\
&= (b-c)\left\{-a^2+ab+ca-bc\right\} \\
&= (b-c)\left\{-a(a-b)+c(a-b)\right\} \\
&= (b-c)(a-b)(c-a)
\end{aligned}$$

$\therefore N=-x(a-b)(b-c)(c-a)$, অর্থাৎ $-N=x(a-b)(b-c)(c-a)$।

(1) এ বসিয়ে,

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{x(a-b)(b-c)(c-a)}{(a-b)(b-c)(c-a)(x-a)(x-b)(x-c)} \\
&= \frac{x}{(x-a)(x-b)(x-c)}
\end{aligned}$$

**উত্তর:** $\dfrac{x}{(x-a)(x-b)(x-c)}$

**(গ)** সব ভগ্নাংশ একসাথে যোগ না করে ডান দিক থেকে দুটি করে যোগ করি। $x^{16}-1=(x^8+1)(x^8-1)$, তাই শেষ দুটি পদের যোগফল

$$\begin{aligned}
\frac{8}{1+x^8}+\frac{16}{x^{16}-1} &= \frac{8}{x^8+1}+\frac{16}{(x^8+1)(x^8-1)} \\
&= \frac{8(x^8-1)+16}{(x^8+1)(x^8-1)} \\
&= \frac{8(x^8+1)}{(x^8+1)(x^8-1)} \\
&= \frac{8}{x^8-1}
\end{aligned}$$

এর সাথে তৃতীয় পদ যোগ করি:

$$\begin{aligned}
\frac{4}{1+x^4}+\frac{8}{x^8-1} &= \frac{4(x^4-1)+8}{(x^4+1)(x^4-1)} \\
&= \frac{4(x^4+1)}{(x^4+1)(x^4-1)}=\frac{4}{x^4-1}
\end{aligned}$$

এর সাথে দ্বিতীয় পদ যোগ করি:

$$\begin{aligned}
\frac{2}{1+x^2}+\frac{4}{x^4-1} &= \frac{2(x^2-1)+4}{(x^2+1)(x^2-1)} \\
&= \frac{2(x^2+1)}{(x^2+1)(x^2-1)}=\frac{2}{x^2-1}
\end{aligned}$$

সবশেষে প্রথম পদ যোগ করি:

$$\begin{aligned}
\frac{1}{1+x}+\frac{2}{x^2-1} &= \frac{(x-1)+2}{(x+1)(x-1)} \\
&= \frac{x+1}{(x+1)(x-1)}=\frac{1}{x-1}
\end{aligned}$$

::: fig চিত্র: ডান দিক থেকে ধাপে ধাপে যোগ — প্রতি ধাপের ফল পরের ধাপে ব্যবহৃত হয়
<svg viewBox="0 0 500 262" width="460" class="anim">
<rect x="20" y="14" width="120" height="34" rx="6" class="fillA sA s1"/>
<text x="80" y="36" class="num s1" text-anchor="middle">8/(1+x⁸)</text>
<text x="160" y="37" class="num s1" text-anchor="middle">+</text>
<rect x="180" y="14" width="120" height="34" rx="6" class="fillB sB s1"/>
<text x="240" y="36" class="num s1" text-anchor="middle">16/(x¹⁶−1)</text>
<text x="320" y="37" class="num s2" text-anchor="middle">=</text>
<rect x="340" y="14" width="120" height="34" rx="6" class="fillB sB s2"/>
<text x="400" y="36" class="num s2" text-anchor="middle">8/(x⁸−1)</text>
<line x1="350" y1="50" x2="292" y2="76" class="sB arrow s3"/>
<rect x="20" y="80" width="120" height="34" rx="6" class="fillA sA s3"/>
<text x="80" y="102" class="num s3" text-anchor="middle">4/(1+x⁴)</text>
<text x="160" y="103" class="num s3" text-anchor="middle">+</text>
<rect x="180" y="80" width="120" height="34" rx="6" class="fillB sB s3"/>
<text x="240" y="102" class="num s3" text-anchor="middle">8/(x⁸−1)</text>
<text x="320" y="103" class="num s4" text-anchor="middle">=</text>
<rect x="340" y="80" width="120" height="34" rx="6" class="fillB sB s4"/>
<text x="400" y="102" class="num s4" text-anchor="middle">4/(x⁴−1)</text>
<line x1="350" y1="116" x2="292" y2="142" class="sB arrow s5"/>
<rect x="20" y="146" width="120" height="34" rx="6" class="fillA sA s5"/>
<text x="80" y="168" class="num s5" text-anchor="middle">2/(1+x²)</text>
<text x="160" y="169" class="num s5" text-anchor="middle">+</text>
<rect x="180" y="146" width="120" height="34" rx="6" class="fillB sB s5"/>
<text x="240" y="168" class="num s5" text-anchor="middle">4/(x⁴−1)</text>
<text x="320" y="169" class="num s6" text-anchor="middle">=</text>
<rect x="340" y="146" width="120" height="34" rx="6" class="fillB sB s6"/>
<text x="400" y="168" class="num s6" text-anchor="middle">2/(x²−1)</text>
<line x1="350" y1="182" x2="292" y2="208" class="sB arrow s7"/>
<rect x="20" y="212" width="120" height="34" rx="6" class="fillA sA s7"/>
<text x="80" y="234" class="num s7" text-anchor="middle">1/(1+x)</text>
<text x="160" y="235" class="num s7" text-anchor="middle">+</text>
<rect x="180" y="212" width="120" height="34" rx="6" class="fillB sB s7"/>
<text x="240" y="234" class="num s7" text-anchor="middle">2/(x²−1)</text>
<text x="320" y="235" class="num s8" text-anchor="middle">=</text>
<rect x="340" y="212" width="120" height="34" rx="6" class="fillC sC s8"/>
<text x="400" y="234" class="num b s8" text-anchor="middle">1/(x−1)</text>
</svg>
:::

**যাচাই:** $x=0$ বসালে প্রদত্ত রাশি $=1+2+4+8-16=-1$ এবং $\dfrac{1}{0-1}=-1$; মিলে গেছে।

**উত্তর:** $\dfrac{1}{x-1}$
:::

::: q ৬
আংশিক ভগ্নাংশে প্রকাশ করো:

(ক) $\dfrac{5x+4}{x(x+2)}$

(খ) $\dfrac{x+2}{x^2-7x+12}$

(গ) $\dfrac{x^2-9x-6}{x(x-2)(x+3)}$

(ঘ) $\dfrac{x^2-4x-7}{(x+1)(x^2+4)}$

(ঙ) $\dfrac{x^2}{(2x+1)(x+3)^2}$
:::
::: sol
পাঁচটি ভগ্নাংশেই লবের ঘাত হরের ঘাতের চেয়ে ছোট, অর্থাৎ সবগুলো প্রকৃত ভগ্নাংশ। তাই ভাগ করার দরকার নেই; হরের উৎপাদক দেখে সরাসরি আকার ধরা যায়।

::: compare হরের উৎপাদক দেখে আকার বাছাই
| হরের উৎপাদক | যে আংশিক ভগ্নাংশ ধরতে হবে | কোথায় লাগবে |
|---|---|---|
| একঘাত, একবার: $(px+q)$ | $\dfrac{A}{px+q}$ | (ক), (খ), (গ); (ঘ)-এর $(x+1)$, (ঙ)-এর $(2x+1)$ |
| দ্বিঘাত, বাস্তব উৎপাদক নেই: $(x^2+4)$ | $\dfrac{Bx+C}{x^2+4}$ | (ঘ) |
| একঘাত, দুবার: $(x+3)^2$ | $\dfrac{B}{x+3}+\dfrac{C}{(x+3)^2}$ | (ঙ) |
:::

**(ক)** ধরি,

$$\frac{5x+4}{x(x+2)}\equiv\frac{A}{x}+\frac{B}{x+2} \quad\cdots\cdots (1)$$

সমীকরণ (1) এর উভয়পক্ষকে $x(x+2)$ দ্বারা গুণ করে পাই,

$$5x+4\equiv A(x+2)+Bx \quad\cdots\cdots (2)$$

সমীকরণ (2) এর উভয়পক্ষে $x=0$ বসিয়ে, $4=2A$ বা, $A=2$

$x=-2$ বসিয়ে, $-10+4=-2B$ বা, $-6=-2B$ বা, $B=3$

$A$ ও $B$ এর মান (1) এ বসিয়ে,

$$\frac{5x+4}{x(x+2)}\equiv\frac{2}{x}+\frac{3}{x+2}$$

**যাচাই:** $2(x+2)+3x=5x+4$; মিলে গেছে।

**উত্তর:** $\dfrac{2}{x}+\dfrac{3}{x+2}$

**(খ)** আগে হরকে উৎপাদকে বিশ্লেষণ করি:

$$x^2-7x+12=x^2-3x-4x+12=x(x-3)-4(x-3)=(x-3)(x-4)$$

ধরি,

$$\frac{x+2}{(x-3)(x-4)}\equiv\frac{A}{x-3}+\frac{B}{x-4} \quad\cdots\cdots (1)$$

সমীকরণ (1) এর উভয়পক্ষকে $(x-3)(x-4)$ দ্বারা গুণ করে পাই,

$$x+2\equiv A(x-4)+B(x-3) \quad\cdots\cdots (2)$$

সমীকরণ (2) এ $x=3$ বসিয়ে, $5=A(3-4)$ বা, $A=-5$

$x=4$ বসিয়ে, $6=B(4-3)$ বা, $B=6$

$A$ ও $B$ এর মান (1) এ বসিয়ে,

$$\frac{x+2}{x^2-7x+12}\equiv\frac{6}{x-4}-\frac{5}{x-3}$$

**যাচাই:** $6(x-3)-5(x-4)=6x-18-5x+20=x+2$; মিলে গেছে।

**উত্তর:** $\dfrac{6}{x-4}-\dfrac{5}{x-3}$

**(গ)** ধরি,

$$\frac{x^2-9x-6}{x(x-2)(x+3)}\equiv\frac{A}{x}+\frac{B}{x-2}+\frac{C}{x+3} \quad\cdots\cdots (1)$$

সমীকরণ (1) এর উভয়পক্ষকে $x(x-2)(x+3)$ দ্বারা গুণ করে পাই,

$$x^2-9x-6\equiv A(x-2)(x+3)+Bx(x+3)+Cx(x-2) \quad\cdots\cdots (2)$$

সমীকরণ (2) এ পর্যায়ক্রমে $x=0,\ 2,\ -3$ বসাই:

- $x=0$: $-6=A(-2)(3)$ বা, $-6=-6A$ বা, $A=1$
- $x=2$: $4-18-6=B\cdot2\cdot5$ বা, $-20=10B$ বা, $B=-2$
- $x=-3$: $9+27-6=C(-3)(-5)$ বা, $30=15C$ বা, $C=2$

$A,\ B,\ C$ এর মান (1) এ বসিয়ে,

$$\frac{x^2-9x-6}{x(x-2)(x+3)}\equiv\frac{1}{x}-\frac{2}{x-2}+\frac{2}{x+3}$$

<div style="break-after:avoid">

**যাচাই:**

</div>

$$\begin{aligned}
&(x-2)(x+3)-2x(x+3)+2x(x-2) \\
&= x^2+x-6-2x^2-6x+2x^2-4x \\
&= x^2-9x-6
\end{aligned}$$

**উত্তর:** $\dfrac{1}{x}-\dfrac{2}{x-2}+\dfrac{2}{x+3}$

**(ঘ)** $x^2+4$ কে বাস্তব সহগের একঘাত উৎপাদকে ভাঙা যায় না, তাই এর ওপরে $Bx+C$ ধরতে হবে। ধরি,

$$\frac{x^2-4x-7}{(x+1)(x^2+4)}\equiv\frac{A}{x+1}+\frac{Bx+C}{x^2+4} \quad\cdots\cdots (1)$$

সমীকরণ (1) এর উভয়পক্ষকে $(x+1)(x^2+4)$ দ্বারা গুণ করে পাই,

$$x^2-4x-7\equiv A(x^2+4)+(Bx+C)(x+1) \quad\cdots\cdots (2)$$

সমীকরণ (2) এ $x=-1$ বসিয়ে, $1+4-7=A(1+4)$ বা, $-2=5A$ বা, $A=-\dfrac25$

(2) এর ডানপক্ষ বিস্তার করলে হয় $(A+B)x^2+(B+C)x+(4A+C)$।

উভয়পক্ষে $x^2$ এর সহগ সমীকৃত করে, $A+B=1$

$$\therefore B=1-A=1+\frac25=\frac75$$

$x$ এর সহগ সমীকৃত করে, $B+C=-4$

$$\therefore C=-4-B=-4-\frac75=-\frac{27}{5}$$

$A,\ B,\ C$ এর মান (1) এ বসিয়ে,

$$\begin{aligned}
\frac{x^2-4x-7}{(x+1)(x^2+4)} &\equiv \frac{-\frac25}{x+1}+\frac{\frac75x-\frac{27}{5}}{x^2+4} \\
&\equiv -\frac{2}{5(x+1)}+\frac{7x-27}{5(x^2+4)}
\end{aligned}$$

**যাচাই:** ধ্রুবপদ $4A+C=-\dfrac85-\dfrac{27}5=-\dfrac{35}5=-7$; বামপক্ষের ধ্রুবপদের সাথে মিলে গেছে।

**উত্তর:** $\dfrac{7x-27}{5(x^2+4)}-\dfrac{2}{5(x+1)}$

**(ঙ)** হরে $(x+3)$ দুবার আছে, তাই $(x+3)$ ও $(x+3)^2$ দুটির জন্যই আলাদা পদ ধরতে হবে। ধরি,

$$\frac{x^2}{(2x+1)(x+3)^2}\equiv\frac{A}{2x+1}+\frac{B}{x+3}+\frac{C}{(x+3)^2} \quad\cdots\cdots (1)$$

সমীকরণ (1) এর উভয়পক্ষকে $(2x+1)(x+3)^2$ দ্বারা গুণ করে পাই,

$$x^2\equiv A(x+3)^2+B(2x+1)(x+3)+C(2x+1) \quad\cdots\cdots (2)$$

সমীকরণ (2) এ $x=-3$ বসিয়ে, $9=C(-6+1)$ বা, $9=-5C$ বা, $C=-\dfrac95$

(2) এ $x=-\dfrac12$ বসিয়ে,

$$\frac14=A\left(-\frac12+3\right)^2 \quad\text{বা,}\quad \frac14=\frac{25}{4}A \quad\text{বা,}\quad A=\frac1{25}$$

সমীকরণ (2) এর উভয়পক্ষে $x^2$ এর সহগ সমীকৃত করে, $1=A+2B$

$$\therefore B=\frac{1-A}{2}=\frac12\left(1-\frac1{25}\right)=\frac12\times\frac{24}{25}=\frac{12}{25}$$

$A,\ B,\ C$ এর মান (1) এ বসিয়ে,

$$\frac{x^2}{(2x+1)(x+3)^2}\equiv\frac{1}{25(2x+1)}+\frac{12}{25(x+3)}-\frac{9}{5(x+3)^2}$$

**যাচাই:** (2) এর ধ্রুবপদ $9A+3B+C=\dfrac{9}{25}+\dfrac{36}{25}-\dfrac{45}{25}=0$; বামপক্ষেও ধ্রুবপদ $0$।

**উত্তর:** $\dfrac{1}{25(2x+1)}+\dfrac{12}{25(x+3)}-\dfrac{9}{5(x+3)^2}$
:::

