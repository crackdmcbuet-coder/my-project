## ৪.৩ ভাগের বিধি, চিহ্নের নিয়ম ও একপদী দ্বারা ভাগ

ভাগ হলো গুণের উল্টো কাজ। $3\times4=12$ জানা থাকলে $12\div4=3$ বলতে দেরি হয় না। বীজগণিতেও তা-ই: গুণের তিনটি নিয়ম (সহগ, চিহ্ন, সূচক) উল্টে নিলেই ভাগের নিয়ম পাওয়া যায়।

::: compare গুণ আর ভাগ পাশাপাশি
| কী নিয়ে কাজ | গুণের সময় | ভাগের সময় |
|---|---|---|
| সহগ | গুণ করি | ভাগ করি |
| একই ভিত্তির সূচক | যোগ করি: $a^3\times a^2=a^5$ | বিয়োগ করি: $a^5\div a^2=a^3$ |
| একই চিহ্ন | ফল $+$ | ফল $+$ |
| বিপরীত চিহ্ন | ফল $-$ | ফল $-$ |
:::

### ভাগের সূচকবিধি

::: concept কাটাকাটি করলেই সূচক কমে
$2^5\div2^2$ মানে $32\div4=8$, আর $8=2^3$। সূচকের দিকে তাকাও: $5-2=3$।

কারণটা সহজ। উপরে (লবে) পাঁচটি $2$ গুণ আকারে আছে, নিচে (হরে) দুটি। নিচের দুটির সঙ্গে উপরের দুটি কাটা যায়, উপরে থাকে তিনটি। $2$ এর জায়গায় $a$ থাকলেও একই ঘটনা ঘটে।
:::

::: fig চিত্র: $a^5\div a^2=a^3$ — লব ও হরের সাধারণ উৎপাদক কাটা
<svg viewBox="0 0 470 190" width="440" class="anim">
<rect x="20" y="30" width="36" height="36" rx="6" class="fillB sB s1"/>
<text x="38" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="64" y="53" class="num s1" text-anchor="middle">×</text>
<rect x="72" y="30" width="36" height="36" rx="6" class="fillB sB s1"/>
<text x="90" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="116" y="53" class="num s1" text-anchor="middle">×</text>
<rect x="124" y="30" width="36" height="36" rx="6" class="fillC sC s1"/>
<text x="142" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="168" y="53" class="num s1" text-anchor="middle">×</text>
<rect x="176" y="30" width="36" height="36" rx="6" class="fillC sC s1"/>
<text x="194" y="53" class="lbl s1" text-anchor="middle">a</text>
<text x="220" y="53" class="num s1" text-anchor="middle">×</text>
<rect x="228" y="30" width="36" height="36" rx="6" class="fillC sC s1"/>
<text x="246" y="53" class="lbl s1" text-anchor="middle">a</text>
<line x1="12" y1="82" x2="272" y2="82" class="thick s2"/>
<rect x="20" y="98" width="36" height="36" rx="6" class="fillB sB s2"/>
<text x="38" y="121" class="lbl s2" text-anchor="middle">a</text>
<text x="64" y="121" class="num s2" text-anchor="middle">×</text>
<line x1="23" y1="63" x2="53" y2="33" pathLength="1" class="draw hl thick s3"/>
<line x1="23" y1="131" x2="53" y2="101" pathLength="1" class="draw hl thick s3"/>
<rect x="72" y="98" width="36" height="36" rx="6" class="fillB sB s2"/>
<text x="90" y="121" class="lbl s2" text-anchor="middle">a</text>
<line x1="75" y1="63" x2="105" y2="33" pathLength="1" class="draw hl thick s4"/>
<line x1="75" y1="131" x2="105" y2="101" pathLength="1" class="draw hl thick s4"/>
<text x="64" y="160" class="bn tB s4" text-anchor="middle">২ জোড়া কাটা গেল</text>
<text x="202" y="18" class="bn tC s5" text-anchor="middle">৩টি রইল</text>
<text x="292" y="88" class="num big s5" text-anchor="middle">=</text>
<rect x="312" y="64" width="36" height="36" rx="6" class="fillC sC s5"/>
<text x="330" y="87" class="lbl s5" text-anchor="middle">a</text>
<text x="356" y="87" class="num s5" text-anchor="middle">×</text>
<rect x="364" y="64" width="36" height="36" rx="6" class="fillC sC s5"/>
<text x="382" y="87" class="lbl s5" text-anchor="middle">a</text>
<text x="408" y="87" class="num s5" text-anchor="middle">×</text>
<rect x="416" y="64" width="36" height="36" rx="6" class="fillC sC s5"/>
<text x="434" y="87" class="lbl s5" text-anchor="middle">a</text>
<text x="382" y="130" class="num tC s6" text-anchor="middle">5 − 2 = 3</text>
</svg>
:::

$$\begin{aligned}
a^5\div a^2 &= \frac{a^5}{a^2} \\[6pt]
&= \frac{a\times a\times a\times a\times a}{a\times a} \\[6pt]
&= a\times a\times a \\
&= a^3 = a^{5-2}
\end{aligned}$$

::: formula ভাগের সূচকবিধি
$$a^m\div a^n=\frac{a^m}{a^n}=a^{m-n}$$
এখানে $m$ ও $n$ স্বাভাবিক সংখ্যা, $m>n$ এবং $a\neq0$।
:::

**$a\neq0$ শর্ত কেন?** $a=0$ হলে হর $a^n$ শূন্য হয়ে যায়, আর শূন্য দিয়ে ভাগ করা যায় না। এ অধ্যায়ে যা দিয়েই ভাগ করি, ধরে নিই তা শূন্য নয়।

::: example উদাহরণ (সূচকবিধির ব্যবহার)
সরল করো: (ক) $x^9\div x^4$  (খ) $5^6\div5^4$  (গ) $y^7\div y$

::: sol
**(ক)** $x^9\div x^4=x^{9-4}=x^5$

**(খ)** $5^6\div5^4=5^{6-4}=5^2=25$

**(গ)** শুধু $y$ মানে $y^1$। তাই $y^7\div y=y^{7-1}=y^6$

**উত্তর:** (ক) $x^5$  (খ) $25$  (গ) $y^6$
:::
:::

::: warn
- সূচক বিয়োগ হয়, **ভাগ হয় না**: $a^6\div a^2=a^4$, কিন্তু $a^3$ নয়।
- ভিত্তি আলাদা হলে সূচক বিয়োগ করা যায় না: $\dfrac{a^5}{b^2}$ যেমন আছে তেমনই থাকবে।
- ভিত্তি নিজে কাটা যায় না: $5^6\div5^4=5^2$, এটি $1^2$ নয়।
:::

### সূচক শূন্য হলে

::: concept সিঁড়ি বেয়ে নামা
$2^4=16$ থেকে শুরু করে প্রতি ধাপে $2$ দিয়ে ভাগ করো। প্রতিবার সূচক $1$ করে কমে। $2^1=2$ এর পরের ধাপে সূচক হয় $0$, আর মান হয় $2\div2=1$। তাই $2^0=1$।
:::

::: fig চিত্র: প্রতি ধাপে $2$ দিয়ে ভাগ — সূচক $1$ কমে, শেষে $2^0=1$
<svg viewBox="0 0 480 230" width="450" class="anim">
<rect x="14" y="40" width="84" height="36" rx="6" class="fillA sA s1"/>
<text x="56" y="63" class="num  s1" text-anchor="middle">2⁴ = 16</text>
<path d="M98 52 H148 V67" class="arrow aux s2"/>
<text x="126" y="44" class="num tA s2" text-anchor="middle">÷ 2</text>
<rect x="106" y="70" width="84" height="36" rx="6" class="fillA sA s2"/>
<text x="148" y="93" class="num  s2" text-anchor="middle">2³ = 8</text>
<path d="M190 82 H240 V97" class="arrow aux s3"/>
<text x="218" y="74" class="num tA s3" text-anchor="middle">÷ 2</text>
<rect x="198" y="100" width="84" height="36" rx="6" class="fillA sA s3"/>
<text x="240" y="123" class="num  s3" text-anchor="middle">2² = 4</text>
<path d="M282 112 H332 V127" class="arrow aux s4"/>
<text x="310" y="104" class="num tA s4" text-anchor="middle">÷ 2</text>
<rect x="290" y="130" width="84" height="36" rx="6" class="fillA sA s4"/>
<text x="332" y="153" class="num  s4" text-anchor="middle">2¹ = 2</text>
<path d="M374 142 H424 V157" class="arrow aux s5"/>
<text x="402" y="134" class="num tA s5" text-anchor="middle">÷ 2</text>
<rect x="382" y="160" width="84" height="36" rx="6" class="fillB sB s5"/>
<text x="424" y="183" class="num b tB s5" text-anchor="middle">2⁰ = 1</text>
</svg>
:::

যেকোনো $a$ (শূন্য বাদে) নিয়ে একই কথা বলা যায়। $a^m\div a^m$ কে দুইভাবে হিসাব করি:

- সূচকবিধি দিয়ে: $\dfrac{a^m}{a^m}=a^{m-m}=a^0$
- কোনো রাশিকে সেই রাশি দিয়েই ভাগ করলে হয় $1$: $\dfrac{a^m}{a^m}=1$

দুটি একই ভাগের ফল, তাই তারা সমান। উপরের সূচকবিধিতে শর্ত ছিল $m>n$; $a^0=1$ ধরলে $m=n$ হলেও বিধিটি খাটে।

::: formula অনুসিদ্ধান্ত: শূন্য সূচক
$$a^0=1,\qquad a\neq0$$
:::

যেমন $7^0=1$, $(-3)^0=1$, আর $x\neq0$ হলে $x^0=1$।

::: warn
$a^0$ এর মান $0$ নয়, $1$। আবার $5x^0$ এ সূচক $0$ আছে শুধু $x$ এর উপর, তাই $x\neq0$ হলে $5x^0=5\times1=5$।
:::

::: tip সূচক ঋণাত্মক হলেও একই নিয়ম
সিঁড়িতে $2^0=1$ থেকে আরও নামলে পাই $2^{-1}=\dfrac12$, $2^{-2}=\dfrac14=\dfrac1{2^2}$। অর্থাৎ $a^{-n}=\dfrac1{a^n}$ $(a\neq0)$। সূচক ঋণাত্মক হলেও ভাগের সময় সূচক বিয়োগ আর গুণের সময় সূচক যোগ করলেই চলে:

$$a^3\div a^{-2}=a^{3-(-2)}=a^{3+2}=a^5$$

মিলিয়ে দেখো: $a^3\div\dfrac1{a^2}=a^3\times a^2=a^5$। গুণে: $a^6\times a^{-4}=a^{6+(-4)}=a^2$।

বইয়ে এটি আলাদা করে শেখানো হয়নি, কিন্তু অনুশীলনী ৪.৩ এর ৮ ও ৯ নম্বর প্রশ্নে লাগবে।
:::

### চিহ্নযুক্ত রাশির ভাগ

::: concept গুণ উল্টে চিহ্ন বের করা
$-12\div3$ কত? ভাবো, $3$ কে কত দিয়ে গুণ করলে $-12$ হয়? $3\times(-4)=-12$, তাই $-12\div3=-4$।

আর $-12\div(-3)$? $(-3)\times4=-12$, তাই ভাগফল $+4$।
:::

$-12$ এর জায়গায় $-ab$ বসাই। আগেই জেনেছি $a\times(-b)=(-a)\times b=-ab$। তাই লবকে সুবিধামতো দুইভাবে ভেঙে হরের সঙ্গে কাটা যায় ($a\neq0,\ b\neq0$):

| ভাগ | লব ভেঙে লিখি | ভাগফল | চিহ্ন |
|---|---|---|---|
| $-ab\div a$ | $\dfrac{a\times(-b)}{a}$ | $-b$ | বিপরীত, তাই $-$ |
| $-ab\div b$ | $\dfrac{(-a)\times b}{b}$ | $-a$ | বিপরীত, তাই $-$ |
| $-ab\div(-a)$ | $\dfrac{(-a)\times b}{-a}$ | $b$ | একই, তাই $+$ |
| $-ab\div(-b)$ | $\dfrac{a\times(-b)}{-b}$ | $a$ | একই, তাই $+$ |

::: formula ভাগে চিহ্নের নিয়ম
- একই চিহ্নযুক্ত দুটি রাশির ভাগফল ধনাত্মক $(+)$।
- বিপরীত চিহ্নযুক্ত দুটি রাশির ভাগফল ঋণাত্মক $(-)$।
:::

::: cards $\pm1$ দিয়ে চার অবস্থা
- **ধন ÷ ধন**
  $\dfrac{+1}{+1}=+1$
- **ঋণ ÷ ঋণ**
  $\dfrac{-1}{-1}=+1$
- **ঋণ ÷ ধন**
  $\dfrac{-1}{+1}=-1$
- **ধন ÷ ঋণ**
  $\dfrac{+1}{-1}=-1$
:::

::: warn
দুটি ঋণাত্মক দেখলেই উত্তর ধনাত্মক — কথাটি **গুণ ও ভাগের** জন্য, যোগের জন্য নয়। $-12\div(-3)=4$, কিন্তু $-12+(-3)=-15$।
:::

### একপদীকে একপদী দ্বারা ভাগ

একপদী রাশিতে থাকে একটি সাংখ্যিক সহগ আর কয়েকটি অক্ষর। ভাগের সময় প্রত্যেককে আলাদা ভাগ করি: সংখ্যাকে সংখ্যা দিয়ে, $a$ কে $a$ দিয়ে, $b$ কে $b$ দিয়ে। তারপর ফলগুলো পাশাপাশি গুণ আকারে লিখি।

::: steps একপদী ÷ একপদী
1. **ভগ্নাংশ লেখো:** যাকে ভাগ করছ (ভাজ্য) সে লবে, যা দিয়ে ভাগ করছ (ভাজক) সে হরে।
2. **চিহ্ন ঠিক করো:** একই চিহ্নে $+$, বিপরীত চিহ্নে $-$।
3. **সহগ ভাগ করো:** সাধারণ পাটিগণিতের নিয়মে।
4. **সূচক বিয়োগ করো:** প্রতিটি অক্ষরে উপরের সূচক থেকে নিচের সূচক বাদ দাও।
5. **একসঙ্গে লেখো:** সূচক $0$ হলে সেই অক্ষর $1$ হয়ে যায়, লিখতে হয় না।
:::

::: example উদাহরণ ১১
$10a^5b^7$ কে $5a^2b^3$ দ্বারা ভাগ করো।

::: sol
$$\begin{aligned}
\frac{10a^5b^7}{5a^2b^3} &= \frac{10}{5}\times\frac{a^5}{a^2}\times\frac{b^7}{b^3} \\[6pt]
&= 2\times a^{5-2}\times b^{7-3} \\
&= 2a^3b^4
\end{aligned}$$

**যাচাই:** $5a^2b^3\times2a^3b^4=10a^5b^7$, মিলে গেছে।

**উত্তর:** $2a^3b^4$
:::
:::

::: example উদাহরণ ১২
$40x^8y^{10}z^5$ কে $-8x^4y^2z^4$ দ্বারা ভাগ করো।

::: sol
লব ধনাত্মক, হর ঋণাত্মক — চিহ্ন বিপরীত, তাই ভাগফল ঋণাত্মক।

$$\begin{aligned}
\frac{40x^8y^{10}z^5}{-8x^4y^2z^4} &= \frac{40}{-8}\times\frac{x^8}{x^4}\times\frac{y^{10}}{y^2}\times\frac{z^5}{z^4} \\[6pt]
&= -5\times x^{8-4}\times y^{10-2}\times z^{5-4} \\
&= -5x^4y^8z
\end{aligned}$$

**উত্তর:** $-5x^4y^8z$
:::
:::

::: example উদাহরণ ১৩
$-45x^{13}y^9z^4$ কে $-5x^6y^3z^2$ দ্বারা ভাগ করো।

::: sol
দুটিই ঋণাত্মক, তাই ভাগফল ধনাত্মক।

$$\begin{aligned}
\frac{-45x^{13}y^9z^4}{-5x^6y^3z^2} &= \frac{-45}{-5}\times\frac{x^{13}}{x^6}\times\frac{y^9}{y^3}\times\frac{z^4}{z^2} \\[6pt]
&= 9\times x^{13-6}\times y^{9-3}\times z^{4-2} \\
&= 9x^7y^6z^2
\end{aligned}$$

**উত্তর:** $9x^7y^6z^2$
:::
:::

::: tip উত্তর নিজেই যাচাই করো
ভাগফলকে ভাজক দিয়ে গুণ করো। গুণফল ভাজ্যের সমান হলে উত্তর ঠিক।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫৯)
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো:

(ক) $12a^3b^5c,\ 3ab^2$  (খ) $-28p^3q^2r^5,\ 7p^2qr^3$

(গ) $35x^5y^7,\ -5x^5y^2$  (ঘ) $-40x^{10}y^5z^9,\ -8x^6y^2z^5$

::: sol
**(ক)** হরে $c$ নেই, তাই লবের $c$ যেমন আছে তেমনই থাকে।

$$\begin{aligned}
\frac{12a^3b^5c}{3ab^2} &= \frac{12}{3}\times\frac{a^3}{a}\times\frac{b^5}{b^2}\times c \\[6pt]
&= 4\times a^{3-1}\times b^{5-2}\times c \\
&= 4a^2b^3c
\end{aligned}$$

**(খ)** চিহ্ন বিপরীত, ভাগফল ঋণাত্মক।

$$\begin{aligned}
\frac{-28p^3q^2r^5}{7p^2qr^3} &= \frac{-28}{7}\times\frac{p^3}{p^2}\times\frac{q^2}{q}\times\frac{r^5}{r^3} \\[6pt]
&= -4\times p^{3-2}\times q^{2-1}\times r^{5-3} \\
&= -4pqr^2
\end{aligned}$$

**(গ)** চিহ্ন বিপরীত, ভাগফল ঋণাত্মক। $x$ এর সূচক উপরে-নিচে সমান, তাই $x^0=1$।

$$\begin{aligned}
\frac{35x^5y^7}{-5x^5y^2} &= \frac{35}{-5}\times\frac{x^5}{x^5}\times\frac{y^7}{y^2} \\[6pt]
&= -7\times x^{5-5}\times y^{7-2} \\
&= -7\times x^0\times y^5 \\
&= -7\times1\times y^5 = -7y^5
\end{aligned}$$

**(ঘ)** দুটিই ঋণাত্মক, ভাগফল ধনাত্মক।

$$\begin{aligned}
\frac{-40x^{10}y^5z^9}{-8x^6y^2z^5} &= \frac{-40}{-8}\times\frac{x^{10}}{x^6}\times\frac{y^5}{y^2}\times\frac{z^9}{z^5} \\[6pt]
&= 5\times x^{10-6}\times y^{5-2}\times z^{9-5} \\
&= 5x^4y^3z^4
\end{aligned}$$

**উত্তর:** (ক) $4a^2b^3c$  (খ) $-4pqr^2$  (গ) $-7y^5$  (ঘ) $5x^4y^3z^4$
:::
:::
