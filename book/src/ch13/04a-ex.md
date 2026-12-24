::: q ১৩
কোনো সমান্তর ধারার $12$ তম পদ $77$ হলে, এর প্রথম $23$টি পদের সমষ্টি কত?
:::
::: sol
ধরি, ধারাটির প্রথম পদ $a$ এবং সাধারণ অন্তর $d$।

আমরা জানি, $n$ তম পদ $=a+(n-1)d$

$$\therefore\ 12 \text{ তম পদ} = a+11d = 77 \quad\ldots(1)$$

আবার, $S_n=\dfrac{n}{2}\{2a+(n-1)d\}$ সূত্রে $n=23$ বসিয়ে পাই,

$$\begin{aligned}
S_{23} &= \frac{23}{2}\{2a+(23-1)d\} \\[5pt]
&= \frac{23}{2}(2a+22d) \\[5pt]
&= \frac{23}{2}\times 2(a+11d) \\
&= 23(a+11d) \\
&= 23\times 77 \qquad [(1) \text{ হতে}] \\
&= 1771
\end{aligned}$$

**উত্তর:** $1771$

::: fig চিত্র: $23$টি পদের ঠিক মাঝেরটি $12$ তম পদ; দুই পাশের পদগুলো জোড়ায় জোড়ায় মেলে
<svg viewBox="0 0 460 190" width="440" class="anim">
<rect x="19" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="40" y="121" class="num s1" text-anchor="middle">?</text>
<text x="40" y="150" class="bn small s1" text-anchor="middle">১ম</text>
<rect x="82" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="103" y="121" class="num s1" text-anchor="middle">?</text>
<text x="103" y="150" class="bn small s1" text-anchor="middle">২য়</text>
<rect x="145" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="166" y="121" class="num s1" text-anchor="middle">?</text>
<text x="166" y="150" class="bn small s1" text-anchor="middle">১১ তম</text>
<rect x="209" y="100" width="42" height="32" rx="6" class="fillB sB s1"/>
<text x="230" y="121" class="num s1" text-anchor="middle">77</text>
<text x="230" y="150" class="bn small s1" text-anchor="middle">১২ তম</text>
<rect x="273" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="294" y="121" class="num s1" text-anchor="middle">?</text>
<text x="294" y="150" class="bn small s1" text-anchor="middle">১৩ তম</text>
<rect x="336" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="357" y="121" class="num s1" text-anchor="middle">?</text>
<text x="357" y="150" class="bn small s1" text-anchor="middle">২২ তম</text>
<rect x="399" y="100" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="420" y="121" class="num s1" text-anchor="middle">?</text>
<text x="420" y="150" class="bn small s1" text-anchor="middle">২৩ তম</text>
<text x="134.5" y="120" class="num s1" text-anchor="middle">…</text>
<text x="325.5" y="120" class="num s1" text-anchor="middle">…</text>
<path d="M 166 97 V 78 H 294 V 97" pathLength="1" class="draw s2 hl"/>
<text x="230" y="73" class="num s2" text-anchor="middle">2 × 77 = 154</text>
<path d="M 103 97 V 52 H 357 V 97" pathLength="1" class="draw s3 hl"/>
<text x="230" y="47" class="num s3" text-anchor="middle">2 × 77 = 154</text>
<path d="M 40 97 V 26 H 420 V 97" pathLength="1" class="draw s4 hl"/>
<text x="230" y="21" class="num s4" text-anchor="middle">2 × 77 = 154</text>
<text x="230" y="178" class="bn tB s5" text-anchor="middle">মাঝের পদের দুই পাশে 11টি জোড়া, প্রতি জোড়ার যোগফল 154</text>
</svg>
:::

ছবি থেকে মিলিয়ে নাও: $11\times154+77=1694+77=1771$।

::: tip মাঝের পদ জানলেই সমষ্টি
পদসংখ্যা বিজোড় হলে $a$ ও $d$ আলাদা করে বের করতে হয় না: সমষ্টি $=$ পদসংখ্যা $\times$ মাঝের পদ। $(2k-1)$টি পদের মাঝের পদ হলো $k$ তম পদ।
:::
:::

::: q ১৪
একটি সমান্তর ধারার $16$ তম পদ $-20$ হলে, এর প্রথম $31$টি পদের সমষ্টি কত?
:::
::: sol
ধরি, ধারাটির প্রথম পদ $a$ এবং সাধারণ অন্তর $d$।

$$\therefore\ 16 \text{ তম পদ} = a+(16-1)d = a+15d = -20 \quad\ldots(1)$$

প্রথম $31$টি পদের সমষ্টি,

$$\begin{aligned}
S_{31} &= \frac{31}{2}\{2a+(31-1)d\} \\[5pt]
&= \frac{31}{2}(2a+30d) \\
&= 31(a+15d) \\
&= 31\times(-20) \qquad [(1) \text{ হতে}] \\
&= -620
\end{aligned}$$

**উত্তর:** $-620$
:::

::: q ১৫
$9+7+5+\cdots$ ধারাটির প্রথম $n$ সংখ্যক পদের যোগফল $-144$ হলে, $n$ এর মান নির্ণয় করো।
:::
::: sol
এখানে প্রথম পদ $a=9$; $7-9=-2$ এবং $5-7=-2$। অর্থাৎ এটি একটি সমান্তর ধারা, যার সাধারণ অন্তর $d=-2$।

প্রথম $n$ সংখ্যক পদের সমষ্টি,

$$\begin{aligned}
S_n &= \frac{n}{2}\{2a+(n-1)d\} \\[5pt]
&= \frac{n}{2}\{2\times9+(n-1)(-2)\} \\[5pt]
&= \frac{n}{2}(18-2n+2) \\[5pt]
&= \frac{n}{2}(20-2n) \\
&= n(10-n) \\
&= 10n-n^2
\end{aligned}$$

প্রশ্নমতে,

$$\begin{aligned}
& 10n-n^2=-144 \\
\text{বা, }\ & n^2-10n-144=0 \\
\text{বা, }\ & n^2-18n+8n-144=0 \\
\text{বা, }\ & n(n-18)+8(n-18)=0 \\
\text{বা, }\ & (n-18)(n+8)=0
\end{aligned}$$

$\therefore\ n=18$ অথবা $n=-8$

কিন্তু পদসংখ্যা ঋণাত্মক হতে পারে না, তাই $n=-8$ গ্রহণযোগ্য নয়।

**যাচাই:** $S_{18}=18\times(10-18)=18\times(-8)=-144$ ✓

**উত্তর:** $n=18$
:::

::: q ১৬
$2+4+6+8+\cdots$ ধারাটির প্রথম $n$ সংখ্যক পদের সমষ্টি $2550$ হলে, $n$ এর মান নির্ণয় করো।
:::
::: sol
এখানে প্রথম পদ $a=2$ এবং সাধারণ অন্তর $d=4-2=2$; ধারাটি সমান্তর।

$$\begin{aligned}
S_n &= \frac{n}{2}\{2\times2+(n-1)\times2\} \\[5pt]
&= \frac{n}{2}(4+2n-2) \\[5pt]
&= \frac{n}{2}(2n+2) \\
&= n(n+1)
\end{aligned}$$

প্রশ্নমতে,

$$\begin{aligned}
& n(n+1)=2550 \\
\text{বা, }\ & n^2+n-2550=0 \\
\text{বা, }\ & n^2+51n-50n-2550=0 \\
\text{বা, }\ & n(n+51)-50(n+51)=0 \\
\text{বা, }\ & (n+51)(n-50)=0
\end{aligned}$$

$\therefore\ n=50$ অথবা $n=-51$

পদসংখ্যা ঋণাত্মক হতে পারে না, তাই $n=-51$ গ্রহণযোগ্য নয়।

**যাচাই:** $50\times51=2550$ ✓

**উত্তর:** $n=50$
:::

::: q ১৭
কোনো ধারার প্রথম $n$ সংখ্যক পদের সমষ্টি $n(n+1)$ হলে, ধারাটি নির্ণয় করো।
:::
::: sol
দেওয়া আছে, $S_n=n(n+1)$। এতে $n=1,2,3,4$ বসিয়ে পাই,

| সমষ্টি | পদ বের করা |
|:---|:---|
| $S_1=1\times2=2$ | ১ম পদ $=S_1=2$ |
| $S_2=2\times3=6$ | ২য় পদ $=S_2-S_1=6-2=4$ |
| $S_3=3\times4=12$ | ৩য় পদ $=S_3-S_2=12-6=6$ |
| $S_4=4\times5=20$ | ৪র্থ পদ $=S_4-S_3=20-12=8$ |

সাধারণভাবে, $n>1$ হলে

$$\begin{aligned}
n \text{ তম পদ} &= S_n-S_{n-1} \\
&= n(n+1)-(n-1)n \\
&= n(n+1-n+1) \\
&= 2n
\end{aligned}$$

$n=1$ বসালেও $2n=2$, যা প্রথম পদের সমান। তাই সব পদের জন্যই $n$ তম পদ $=2n$।

**উত্তর:** ধারাটি $2+4+6+8+\cdots$

::: warn
$n=1,2,3$ বসিয়ে পাওয়া $2, 6, 12$ ধারার পদ নয়, এগুলো প্রথম $1$, $2$ ও $3$টি পদের **সমষ্টি**। পদ পেতে পরপর দুই সমষ্টির বিয়োগফল নিতে হয়।
:::
:::

::: q ১৮
কোনো ধারার প্রথম $n$ সংখ্যক পদের সমষ্টি $n(n+1)$। ধারাটির $10$টি পদের সমষ্টি কত?
:::
::: sol
দেওয়া আছে, প্রথম $n$ সংখ্যক পদের সমষ্টি $S_n=n(n+1)$

$n=10$ বসিয়ে পাই,

$$S_{10}=10(10+1)=10\times11=110$$

**উত্তর:** $110$
:::

::: q ১৯
একটি সমান্তর ধারার প্রথম $12$ পদের সমষ্টি $144$ এবং প্রথম $20$ পদের সমষ্টি $560$ হলে, এর প্রথম $6$ পদের সমষ্টি নির্ণয় করো।
:::
::: sol
ধরি, ধারাটির প্রথম পদ $a$ এবং সাধারণ অন্তর $d$। আমরা জানি, $S_n=\dfrac{n}{2}\{2a+(n-1)d\}$।

**প্রথম শর্ত থেকে:**

$$\begin{aligned}
& \frac{12}{2}\{2a+(12-1)d\}=144 \\
\text{বা, }\ & 6(2a+11d)=144 \\
\text{বা, }\ & 2a+11d=24 \quad\ldots(1)
\end{aligned}$$

**দ্বিতীয় শর্ত থেকে:**

$$\begin{aligned}
& \frac{20}{2}\{2a+(20-1)d\}=560 \\
\text{বা, }\ & 10(2a+19d)=560 \\
\text{বা, }\ & 2a+19d=56 \quad\ldots(2)
\end{aligned}$$

$(2)$ থেকে $(1)$ বিয়োগ করে পাই,

$$8d=32 \qquad \therefore\ d=4$$

$d$ এর মান $(1)$ এ বসিয়ে,

$$\begin{aligned}
& 2a+11\times4=24 \\
\text{বা, }\ & 2a=24-44=-20 \\
\therefore\ & a=-10
\end{aligned}$$

এখন প্রথম $6$ পদের সমষ্টি,

$$\begin{aligned}
S_6 &= \frac{6}{2}\{2\times(-10)+(6-1)\times4\} \\
&= 3(-20+20) \\
&= 0
\end{aligned}$$

**যাচাই:** প্রথম ছয়টি পদ $-10,-6,-2,2,6,10$; এদের যোগফল $0$ ✓

**উত্তর:** $0$
:::

::: q ২০
কোনো সমান্তর ধারার প্রথম $m$ পদের সমষ্টি $n$ এবং প্রথম $n$ পদের সমষ্টি $m$ হলে, এর প্রথম $(m+n)$ পদের সমষ্টি নির্ণয় করো।
:::
::: sol
ধরি, প্রথম পদ $a$ এবং সাধারণ অন্তর $d$। এখানে $m\neq n$।

প্রথম $m$ পদের সমষ্টি $n$, অর্থাৎ

$$\begin{aligned}
& \frac{m}{2}\{2a+(m-1)d\}=n \\
\text{বা, }\ & 2am+(m^2-m)d=2n \quad\ldots(1)
\end{aligned}$$

প্রথম $n$ পদের সমষ্টি $m$, অর্থাৎ

$$\begin{aligned}
& \frac{n}{2}\{2a+(n-1)d\}=m \\
\text{বা, }\ & 2an+(n^2-n)d=2m \quad\ldots(2)
\end{aligned}$$

$(1)$ থেকে $(2)$ বিয়োগ করে পাই,

$$\begin{aligned}
& 2a(m-n)+\{(m^2-n^2)-(m-n)\}d=2n-2m \\
\text{বা, }\ & 2a(m-n)+(m-n)(m+n-1)d=-2(m-n) \\
\text{বা, }\ & 2a+(m+n-1)d=-2 \quad\ldots(3) \qquad [(m-n)\neq0 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

এখন প্রথম $(m+n)$ পদের সমষ্টি,

$$\begin{aligned}
S_{m+n} &= \frac{m+n}{2}\{2a+(m+n-1)d\} \\[5pt]
&= \frac{m+n}{2}\times(-2) \qquad [(3) \text{ হতে}] \\
&= -(m+n)
\end{aligned}$$

**উত্তর:** $-(m+n)$

::: tip
$a$ ও $d$ আলাদা করে বের করার দরকার নেই। $S_{m+n}$ এর সূত্রে যে রাশিটি লাগে, $2a+(m+n-1)d$, বিয়োগ করলেই সেটি পুরোপুরি পাওয়া যায়।
:::
:::

