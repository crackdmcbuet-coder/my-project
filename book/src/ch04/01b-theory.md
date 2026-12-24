#### সূত্র ৩ (গুণফলের ঘাত)

::: concept বন্ধনীর ভেতরের প্রত্যেকে ঘাত পায়
$(5\times2)^3$ মানে $(5\times2)$-কে তিনবার গুণ। গুণে সংখ্যাগুলোর জায়গা বদলানো যায়, তাই সব $5$ একদিকে ও সব $2$ আরেকদিকে সাজিয়ে নাও:

$$\begin{aligned}
(5\times2)^3 &= (5\times2)\times(5\times2)\times(5\times2) \\
&= (5\times5\times5)\times(2\times2\times2) \\
&= 5^3\times2^3
\end{aligned}$$

মিলিয়ে দেখো: বামপক্ষ $10^3=1000$, ডানপক্ষ $125\times8=1000$।
:::

একই যুক্তি যেকোনো $a$, $b$ ও স্বাভাবিক সংখ্যা $n$-এর জন্য চলে:

$$\begin{aligned}
(ab)^n &= \underbrace{ab\times ab\times\cdots\times ab}_{n\ \text{সংখ্যক}\ ab} \\
&= \underbrace{(a\times a\times\cdots\times a)}_{n\ \text{সংখ্যক}}\times\underbrace{(b\times b\times\cdots\times b)}_{n\ \text{সংখ্যক}} \\
&= a^n\times b^n
\end{aligned}$$

::: formula সূত্র ৩ (গুণফলের ঘাত)
$$(ab)^n=a^n\times b^n$$

গুণফলের ঘাত = আলাদা আলাদা ঘাতের গুণফল। যেমন $(2x)^3=2^3\times x^3=8x^3$। উল্টো দিকেও কাজে লাগে: $2^4\times5^4=(2\times5)^4=10^4$।
:::

#### সূত্র ৪ (ভাগফলের ঘাত)

ভগ্নাংশের বেলায়ও তা-ই ঘটে। ভগ্নাংশ গুণ করতে লবে লব ও হরে হর গুণ হয়, তাই

$$\left(\frac52\right)^3=\frac52\times\frac52\times\frac52=\frac{5\times5\times5}{2\times2\times2}=\frac{5^3}{2^3}$$

সাধারণভাবে ($b\neq0$):

$$\begin{aligned}
\left(\frac ab\right)^n &= \underbrace{\frac ab\times\frac ab\times\cdots\times\frac ab}_{n\ \text{সংখ্যক}\ \frac ab} \\[5pt]
&= \frac{a\times a\times\cdots\times a\ \ (n\ \text{সংখ্যক})}{b\times b\times\cdots\times b\ \ (n\ \text{সংখ্যক})} \\[5pt]
&= \frac{a^n}{b^n}
\end{aligned}$$

::: formula সূত্র ৪ (ভাগফলের ঘাত)
$$\left(\frac ab\right)^n=\frac{a^n}{b^n},\qquad (b\neq0)$$

ভগ্নাংশের ঘাত নিলে লব ও হর দুটোই সেই ঘাত পায়। যেমন $\left(\dfrac34\right)^2=\dfrac{3^2}{4^2}=\dfrac{9}{16}$।
:::

#### সূত্র ৫ (ঘাতের ঘাত)

::: concept দলের ভেতর দল
$(a^2)^3$ মানে $a^2$-কে তিনবার গুণ: $a^2\times a^2\times a^2$। প্রতিটি দলে $2$টি $a$, এমন $3$টি দল; মোট $2\times3=6$টি $a$। তাই $(a^2)^3=a^6$।
:::

::: fig চিত্র: $(a^2)^3=a^2\times a^2\times a^2=a^{2+2+2}=a^{2\times3}=a^6$
<svg viewBox="0 0 400 170" width="380" class="anim">
<rect x="40" y="26" width="90" height="46" rx="8" class="fillD sD s1"/>
<circle cx="67" cy="49" r="14" class="fillW sD s1"/>
<circle cx="103" cy="49" r="14" class="fillW sD s1"/>
<text x="67" y="54" class="lbl s1" text-anchor="middle">a</text>
<text x="103" y="54" class="lbl s1" text-anchor="middle">a</text>
<text x="140" y="55" class="num big s2" text-anchor="middle">×</text>
<rect x="150" y="26" width="90" height="46" rx="8" class="fillD sD s2"/>
<circle cx="177" cy="49" r="14" class="fillW sD s2"/>
<circle cx="213" cy="49" r="14" class="fillW sD s2"/>
<text x="177" y="54" class="lbl s2" text-anchor="middle">a</text>
<text x="213" y="54" class="lbl s2" text-anchor="middle">a</text>
<text x="250" y="55" class="num big s3" text-anchor="middle">×</text>
<rect x="260" y="26" width="90" height="46" rx="8" class="fillD sD s3"/>
<circle cx="287" cy="49" r="14" class="fillW sD s3"/>
<circle cx="323" cy="49" r="14" class="fillW sD s3"/>
<text x="287" y="54" class="lbl s3" text-anchor="middle">a</text>
<text x="323" y="54" class="lbl s3" text-anchor="middle">a</text>
<text x="85" y="94" class="num tD s1" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">2</tspan></text>
<text x="195" y="94" class="num tD s2" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">2</tspan></text>
<text x="305" y="94" class="num tD s3" text-anchor="middle"><tspan class="lbl">a</tspan><tspan dy="-7" class="small">2</tspan></text>
<path d="M40 104 q0 8 8 8 h139 q8 0 8 8 q0 -8 8 -8 h139 q8 0 8 -8" pathLength="1" class="draw hl s4"/>
<text x="195" y="140" class="bn tB s4" text-anchor="middle">3 টি দল, প্রতি দলে 2 টি a</text>
<text x="195" y="162" class="bn b tB s5" text-anchor="middle">মোট 2 × 3 = 6 টি a</text>
</svg>
:::

সাধারণভাবে, $n$ সংখ্যক $a^m$ গুণ করলে সূত্র ১ অনুযায়ী সূচকে $n$ সংখ্যক $m$ যোগ হয়:

$$\begin{aligned}
(a^m)^n &= \underbrace{a^m\times a^m\times\cdots\times a^m}_{n\ \text{সংখ্যক}\ a^m} \\
&= a^{m+m+\cdots+m} \qquad [\text{সূচকে } n \text{ সংখ্যক } m\text{-এর যোগফল}] \\
&= a^{m\times n}=a^{mn}
\end{aligned}$$

::: formula সূত্র ৫ (ঘাতের ঘাত)
$$(a^m)^n=a^{mn}$$

ঘাতের উপর আবার ঘাত থাকলে সূচক দুটি **গুণ** হয়। যেমন $(2^3)^4=2^{3\times4}=2^{12}$। যেহেতু $mn=nm$, তাই $(a^m)^n=(a^n)^m$।
:::

::: compare পাঁচ সূত্র এক পাতায়
| সূত্র | রূপ | কথায় | উদাহরণ |
|---|---|---|---|
| ১ (গুণ) | $a^m\times a^n=a^{m+n}$ | একই ভিত্তির গুণে সূচক যোগ | $2^3\times2^4=2^7$ |
| ২ (ভাগ) | $\dfrac{a^m}{a^n}=a^{m-n}$ বা $\dfrac{1}{a^{n-m}}$ | একই ভিত্তির ভাগে সূচক বিয়োগ ($a\neq0$) | $\dfrac{3^5}{3^2}=3^3$ |
| ৩ (গুণফলের ঘাত) | $(ab)^n=a^nb^n$ | প্রতিটি উৎপাদক ঘাত পায় | $(2x)^3=8x^3$ |
| ৪ (ভাগফলের ঘাত) | $\left(\dfrac ab\right)^n=\dfrac{a^n}{b^n}$ | লব ও হর দুটোই ঘাত পায় ($b\neq0$) | $\left(\dfrac23\right)^2=\dfrac49$ |
| ৫ (ঘাতের ঘাত) | $(a^m)^n=a^{mn}$ | সূচকে সূচকে গুণ | $(2^3)^2=2^6$ |
:::

::: warn
- সূত্র ১ ও সূত্র ৫ গুলিয়ে ফেলো না: $a^3\times a^2=a^{3+2}=a^5$ (যোগ), কিন্তু $(a^3)^2=a^{3\times2}=a^6$ (গুণ)।
- সূত্র ৩ ও ৪ শুধু **গুণ ও ভাগের** উপর খাটে, যোগ-বিয়োগের উপর নয়: $(2+3)^2=25$, অথচ $2^2+3^2=13$। অর্থাৎ সাধারণভাবে ($n>1$ হলে) $(a+b)^n$ আর $a^n+b^n$ সমান নয়।
- $(2x)^3$-এ $2$-ও ঘাত পায়: $(2x)^3=8x^3$, $2x^3$ নয়।
- $(2^3)^2=2^6=64$, কিন্তু $2^{3^2}=2^9=512$। বন্ধনী না থাকলে আগে উপরের সূচকের মান বের করতে হয়।
:::

::: example বাড়তি উদাহরণ: পাঁচ সূত্রের সরাসরি প্রয়োগ
সরল করো: (ক) $x^4\times x^7$ &emsp; (খ)&nbsp;$\dfrac{y^9}{y^4}$ &emsp; (গ)&nbsp;$\dfrac{(2x^2y)^3\times x^4}{(xy)^2}$, যেখানে $x\neq0,\ y\neq0$

::: sol
**(ক)** ভিত্তি একই, গুণ হচ্ছে — সূত্র ১: $x^4\times x^7=x^{4+7}=x^{11}$

**(খ)** ভিত্তি একই, ভাগ হচ্ছে, লবের সূচক বড় — সূত্র ২: $\dfrac{y^9}{y^4}=y^{9-4}=y^5$

**(গ)** আগে বন্ধনী খোলো (সূত্র ৩ ও ৫), তারপর একই ভিত্তি একত্র করো (সূত্র ১ ও ২)।

$$\begin{aligned}
\frac{(2x^2y)^3\times x^4}{(xy)^2} &= \frac{2^3\times(x^2)^3\times y^3\times x^4}{x^2\times y^2} \\[5pt]
&= \frac{8\times x^6\times y^3\times x^4}{x^2y^2} \\[5pt]
&= \frac{8\,x^{6+4}\,y^3}{x^2y^2} \\
&= 8\,x^{10-2}\,y^{3-2} \\
&= 8x^8y
\end{aligned}$$

**উত্তর:** (ক) $x^{11}$ &emsp; (খ)&nbsp;$y^5$ &emsp; (গ)&nbsp;$8x^8y$
:::
:::

### শূন্য ও ঋণাত্মক সূচক (Zero and Negative Indices)

"$a$-কে শূন্যবার গুণ" বা "$a$-কে $-3$ বার গুণ" — কথাগুলোর সরাসরি কোনো অর্থ হয় না। তাই $a^0$ ও $a^{-n}$-এর মান **সংজ্ঞা দিয়ে ঠিক করে নিতে হয়**, আর সংজ্ঞাটি এমনভাবে বেছে নেওয়া হয় যাতে উপরের সূত্রগুলো শুধু স্বাভাবিক সংখ্যায় আটকে না থেকে সব পূর্ণসংখ্যার সূচকেই খাটে।

::: concept ধাপে ধাপে নামলে কী পাওয়া যায়
$2^3=8,\ 2^2=4,\ 2^1=2$ — সূচক $1$ কমলে মান প্রতিবার $2$ দিয়ে ভাগ হচ্ছে। একই নিয়মে আরও নামলে পরের ধাপগুলো হওয়া উচিত

$$2^0=2\div2=1,\qquad 2^{-1}=1\div2=\frac12,\qquad 2^{-2}=\frac12\div2=\frac14=\frac{1}{2^2}$$

অর্থাৎ শূন্য সূচকে মান $1$, আর ঋণাত্মক সূচকে পাওয়া যায় ধনাত্মক সূচকের **বিপরীত ভগ্নাংশ**।
:::

::: fig চিত্র: সূচক $1$ করে কমলে মান প্রতিবার $2$ দিয়ে ভাগ হয় — এই ধারা ধরে রাখতেই $2^0=1$ এবং $2^{-n}=\dfrac{1}{2^n}$
<svg viewBox="0 0 540 150" width="520" class="anim">
<rect x="12" y="48" width="68" height="74" rx="6" class="fillA sA s1"/>
<text x="46" y="72" class="num big tA s1" text-anchor="middle">2<tspan dy="-7" class="small">3</tspan></text>
<text x="46" y="106" class="num big b s1" text-anchor="middle">8</text>
<path d="M56 44 Q90 20 124 44" class="arc arrow s2"/>
<text x="90" y="22" class="num small tB s2" text-anchor="middle">÷ 2</text>
<rect x="100" y="48" width="68" height="74" rx="6" class="fillA sA s2"/>
<text x="134" y="72" class="num big tA s2" text-anchor="middle">2<tspan dy="-7" class="small">2</tspan></text>
<text x="134" y="106" class="num big b s2" text-anchor="middle">4</text>
<path d="M144 44 Q178 20 212 44" class="arc arrow s3"/>
<text x="178" y="22" class="num small tB s3" text-anchor="middle">÷ 2</text>
<rect x="188" y="48" width="68" height="74" rx="6" class="fillA sA s3"/>
<text x="222" y="72" class="num big tA s3" text-anchor="middle">2<tspan dy="-7" class="small">1</tspan></text>
<text x="222" y="106" class="num big b s3" text-anchor="middle">2</text>
<path d="M232 44 Q266 20 300 44" class="arc arrow s4"/>
<text x="266" y="22" class="num small tB s4" text-anchor="middle">÷ 2</text>
<rect x="276" y="48" width="68" height="74" rx="6" class="fillB sB s4"/>
<text x="310" y="72" class="num big tB s4" text-anchor="middle">2<tspan dy="-7" class="small">0</tspan></text>
<text x="310" y="106" class="num big b s4" text-anchor="middle">1</text>
<path d="M320 44 Q354 20 388 44" class="arc arrow s5"/>
<text x="354" y="22" class="num small tB s5" text-anchor="middle">÷ 2</text>
<rect x="364" y="48" width="68" height="74" rx="6" class="fillC sC s5"/>
<text x="398" y="72" class="num big tC s5" text-anchor="middle">2<tspan dy="-7" class="small">−1</tspan></text>
<text x="398" y="98" class="num b s5" text-anchor="middle">1</text>
<line x1="389" y1="102" x2="407" y2="102" class="s5"/>
<text x="398" y="116" class="num b s5" text-anchor="middle">2</text>
<path d="M408 44 Q442 20 476 44" class="arc arrow s6"/>
<text x="442" y="22" class="num small tB s6" text-anchor="middle">÷ 2</text>
<rect x="452" y="48" width="68" height="74" rx="6" class="fillC sC s6"/>
<text x="486" y="72" class="num big tC s6" text-anchor="middle">2<tspan dy="-7" class="small">−2</tspan></text>
<text x="486" y="98" class="num b s6" text-anchor="middle">1</text>
<line x1="477" y1="102" x2="495" y2="102" class="s6"/>
<text x="486" y="116" class="num b s6" text-anchor="middle">4</text>
<text x="266" y="142" class="bn small" text-anchor="middle">বাঁ থেকে ডানে: সূচক প্রতি ধাপে 1 কমছে</text>
</svg>
:::

এবার একই কথা যেকোনো ভিত্তি $a\neq0$-এর জন্য, সূত্র ২ দিয়ে।

**শূন্য সূচক।** সূত্র ২-এ $m=n$ বসালে $\dfrac{a^n}{a^n}=a^{n-n}=a^0$। অন্যদিকে লব ও হর হুবহু এক, তাই

$$\frac{a^n}{a^n}=\frac{a\times a\times\cdots\times a\ \ (n\ \text{সংখ্যক})}{a\times a\times\cdots\times a\ \ (n\ \text{সংখ্যক})}=1$$

একই রাশির দুটি মান হতে পারে না; সুতরাং $a^0=1$ ধরতেই হবে।

**ঋণাত্মক সূচক।** এবার চাই, $\dfrac{a^m}{a^n}=a^{m-n}$ রূপটি $m<n$ হলেও খাটুক। $a^0=1$ মেনে নিয়ে তাতে $m=0$ বসালে

$$\frac{1}{a^n}=\frac{a^0}{a^n}=a^{0-n}=a^{-n}$$

::: formula সংজ্ঞা ১ (শূন্য সূচক) ও সংজ্ঞা ২ (ঋণাত্মক সূচক)
$$a^0=1,\qquad (a\neq0)$$

$$a^{-n}=\frac{1}{a^n},\qquad (a\neq0,\ n\in\mathbb{N})$$

যেমন $7^0=1$, $(-5)^0=1$, $\left(\dfrac23\right)^0=1$; $\ 2^{-3}=\dfrac{1}{2^3}=\dfrac18$, $\ 10^{-2}=\dfrac{1}{10^2}=\dfrac{1}{100}$।
:::

::: formula সংজ্ঞা দুটির ফল
এই দুই সংজ্ঞার ফলে সূচকের সূত্রগুলো $m$ ও $n$-এর **সকল পূর্ণসাংখ্যিক মানের** জন্য (ধনাত্মক, শূন্য, ঋণাত্মক) খাটে (ভিত্তি অশূন্য হলে), এবং সূত্র ২-এর দুই ভাগ মিলে একটিই রূপ হয়:

$$\frac{a^m}{a^n}=a^{m-n}\qquad (a\neq0)$$
:::

কেন একটিই রূপ যথেষ্ট? $n>m$ হলে আগের সূত্র বলে $\dfrac{a^m}{a^n}=\dfrac{1}{a^{n-m}}$, আর সংজ্ঞা ২ অনুযায়ী $\dfrac{1}{a^{n-m}}=a^{-(n-m)}=a^{m-n}$ — একই কথা। যেমন

$$\frac{a^3}{a^5}=a^{3-5}=a^{-2}=\frac{1}{a^2}$$

::: tip
- **রেখা পার হলে সূচকের চিহ্ন বদলায়:** $\dfrac{1}{a^{-n}}=a^n$, কারণ $\dfrac{1}{a^{-n}}=1\div\dfrac{1}{a^n}=a^n$। তাই লবের $a^{-n}$ হরে গেলে $a^n$ হয়, হরের $a^{-n}$ লবে এলে $a^n$ হয়।
- **ভগ্নাংশের ঋণাত্মক ঘাতে ভগ্নাংশ উল্টে যায়:** $\left(\dfrac ab\right)^{-n}=\dfrac{1}{\left(\frac ab\right)^n}=\dfrac{b^n}{a^n}=\left(\dfrac ba\right)^n$, যেখানে $a\neq0,\ b\neq0$। যেমন $\left(\dfrac25\right)^{-3}=\left(\dfrac52\right)^3=\dfrac{125}{8}$।
:::

::: warn
- ঋণাত্মক সূচক মানে ঋণাত্মক সংখ্যা নয়: $2^{-3}=\dfrac18$; এটি $-8$ নয়, $-6$-ও নয়।
- $a^0=1$, শূন্য নয়। $5^0=0$ লেখা খুব প্রচলিত ভুল।
- $(-5)^0=1$, কিন্তু $-5^0=-(5^0)=-1$। বন্ধনী আছে কি না দেখে নাও।
- শর্ত $a\neq0$ ভুলো না: $0^0$ এবং $0^{-n}$ সংজ্ঞায়িত নয় (শূন্য দিয়ে ভাগ করা যায় না)।
- $2a^{-1}=\dfrac2a$; সূচক $-1$ শুধু $a$-এর। আর $(2a)^{-1}=\dfrac{1}{2a}$।
:::
