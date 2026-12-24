### সরাসরি $(1+y)^n$ এর বিস্তৃতি

প্রতিটি সহগের জায়গায় নতুন চিহ্ন বসালে বিস্তৃতিগুলো এভাবে লেখা যায়।

$$\begin{aligned}
(1+y)^4&=\binom{4}{0}y^0+\binom{4}{1}y^1+\binom{4}{2}y^2+\binom{4}{3}y^3+\binom{4}{4}y^4 \\
&=1+4y+6y^2+4y^3+y^4
\end{aligned}$$

$$\begin{aligned}
(1+y)^5&=\binom{5}{0}y^0+\binom{5}{1}y^1+\binom{5}{2}y^2+\binom{5}{3}y^3+\binom{5}{4}y^4+\binom{5}{5}y^5 \\
&=1+5y+10y^2+10y^3+5y^4+y^5
\end{aligned}$$

নিচের সংখ্যা $r$ আর $y$ এর ঘাত প্রতিটি পদে সমান। একই ধাঁচে যেকোনো $n$ এর জন্য লেখা যায়:

$$(1+y)^n=\binom{n}{0}y^0+\binom{n}{1}y^1+\binom{n}{2}y^2+\binom{n}{3}y^3+\cdots+\binom{n}{n}y^n$$

এবার $\dbinom{n}{0}=1$, $\dbinom{n}{1}=n$, $\dbinom{n}{n}=1$ এবং বাকিগুলোর মান বসালে মূল সূত্রটি পাওয়া যায়।

::: formula $(1+y)^n$ এর দ্বিপদী বিস্তৃতি
$$(1+y)^n=1+ny+\frac{n(n-1)}{1\cdot 2}y^2+\frac{n(n-1)(n-2)}{1\cdot 2\cdot 3}y^3+\cdots+y^n$$

$n$ একটি অঋণাত্মক পূর্ণসংখ্যা। বিস্তৃতিতে মোট পদ $(n+1)$টি।
:::

$y$ এর জায়গায় $3x$, $-3x$, $\dfrac{2}{x}$, $-\dfrac{x^2}{4}$, যা খুশি বসানো যায়। তাই $(1+\text{কিছু একটা})^n$ আকারের সব রাশি এই এক সূত্রেই বিস্তৃত হয়।

::: steps $(1+ax)^n$ বিস্তৃত করার ধাপ
1. **$n$ ও $y$ চেনো:** রাশিটিকে $(1+y)^n$ এর সাথে মেলাও। চিহ্নসহ পুরো দ্বিতীয় পদটিই $y$, যেমন $(1-3x)^5$ এ $y=-3x$।
2. **সহগ আনো:** প্যাসকেলের ত্রিভুজে ঘাত $n$ লেখা সারিটি থেকে, অথবা $\dbinom{n}{r}$ এর সূত্র থেকে।
3. **বন্ধনীসহ বসাও:** $y^r$ এর জায়গায় $(ax)^r$ লেখো, বন্ধনী বাদ দিয়ো না।
4. **ঘাত ভাঙো:** $(ax)^r=a^r x^r$। সংখ্যা ও চলক দুটির উপরেই ঘাত পড়বে।
5. **গুণ করে যাচাই করো:** সহগের সাথে $a^r$ গুণ করো। সব পদ লেখা হলে $x=1$ বসিয়ে দুই পাশ মেলাও।
:::

::: warn সবচেয়ে বেশি যে দুটি ভুল হয়
- **ঘাত শুধু $x$ এ দেওয়া:** $(3x)^2=9x^2$, কিন্তু অনেকে $3x^2$ লেখে। $(1+3x)^5$ এর তৃতীয় পদ $10(3x)^2=90x^2$; $30x^2$ লিখলে ভুল।
- **চিহ্ন হারানো:** $(-3x)^2=+9x^2$, কিন্তু $(-3x)^3=-27x^3$। জোড় ঘাতে চিহ্ন ধনাত্মক, বিজোড় ঘাতে ঋণাত্মক।
:::

### দুই নিয়মে বিস্তৃতির উদাহরণ

::: example উদাহরণ ১
$(1+3x)^5$ কে বিস্তৃত করো।

::: sol
এখানে $n=5$ এবং $y=3x$।

**প্রথম নিয়ম: প্যাসকেলের ত্রিভুজ**

::: fig চিত্র: প্যাসকেলের ত্রিভুজ, $n=5$ পর্যন্ত
<svg viewBox="0 0 400 182" width="290" class="anim">
<rect x="90.0" y="144" width="270" height="28" rx="6" class="fillB sB s6"/><text x="12" y="23.0" class="lbl s1" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 0</tspan></text>
<text x="225.0" y="23.0" class="num  s1" text-anchor="middle">1</text><text x="12" y="51.0" class="lbl s2" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 1</tspan></text>
<text x="202.0" y="51.0" class="num  s2" text-anchor="middle">1</text><text x="248.0" y="51.0" class="num  s2" text-anchor="middle">1</text>
<text x="12" y="79.0" class="lbl s3" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 2</tspan></text><text x="179.0" y="79.0" class="num  s3" text-anchor="middle">1</text>
<text x="225.0" y="79.0" class="num  s3" text-anchor="middle">2</text><text x="271.0" y="79.0" class="num  s3" text-anchor="middle">1</text>
<text x="12" y="107.0" class="lbl s4" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 3</tspan></text><text x="156.0" y="107.0" class="num  s4" text-anchor="middle">1</text>
<text x="202.0" y="107.0" class="num  s4" text-anchor="middle">3</text><text x="248.0" y="107.0" class="num  s4" text-anchor="middle">3</text>
<text x="294.0" y="107.0" class="num  s4" text-anchor="middle">1</text><text x="12" y="135.0" class="lbl s5" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 4</tspan></text>
<text x="133.0" y="135.0" class="num  s5" text-anchor="middle">1</text><text x="179.0" y="135.0" class="num  s5" text-anchor="middle">4</text>
<text x="225.0" y="135.0" class="num  s5" text-anchor="middle">6</text><text x="271.0" y="135.0" class="num  s5" text-anchor="middle">4</text>
<text x="317.0" y="135.0" class="num  s5" text-anchor="middle">1</text><text x="12" y="163.0" class="lbl s6" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 5</tspan></text>
<text x="110.0" y="163.0" class="num b s6" text-anchor="middle">1</text><text x="156.0" y="163.0" class="num b s6" text-anchor="middle">5</text>
<text x="202.0" y="163.0" class="num b s6" text-anchor="middle">10</text><text x="248.0" y="163.0" class="num b s6" text-anchor="middle">10</text>
<text x="294.0" y="163.0" class="num b s6" text-anchor="middle">5</text><text x="340.0" y="163.0" class="num b s6" text-anchor="middle">1</text>
</svg>
:::

শেষ সারি থেকে সহগ $1, 5, 10, 10, 5, 1$। তাহলে

$$\begin{aligned}
(1+3x)^5&=1+5(3x)+10(3x)^2+10(3x)^3+5(3x)^4+1(3x)^5 \\
&=1+5\cdot 3x+10\cdot 9x^2+10\cdot 27x^3+5\cdot 81x^4+243x^5 \\
&=1+15x+90x^2+270x^3+405x^4+243x^5
\end{aligned}$$

**দ্বিতীয় নিয়ম: সরাসরি সূত্র**

$$\begin{aligned}
(1+3x)^5&=\binom{5}{0}(3x)^0+\binom{5}{1}(3x)^1+\binom{5}{2}(3x)^2 \\
&\quad+\binom{5}{3}(3x)^3+\binom{5}{4}(3x)^4+\binom{5}{5}(3x)^5 \\
&=1+\frac{5}{1}(3x)+\frac{5\cdot 4}{1\cdot 2}(9x^2)+\frac{5\cdot 4\cdot 3}{1\cdot 2\cdot 3}(27x^3) \\
&\quad+\frac{5\cdot 4\cdot 3\cdot 2}{1\cdot 2\cdot 3\cdot 4}(81x^4)+1\cdot(243x^5) \\
&=1+15x+90x^2+270x^3+405x^4+243x^5
\end{aligned}$$

**যাচাই:** $x=1$ বসালে বামপক্ষ $4^5=1024$ এবং ডানপক্ষ $1+15+90+270+405+243=1024$।

**উত্তর:** $1+15x+90x^2+270x^3+405x^4+243x^5$
:::
:::

::: example উদাহরণ ২
$(1-3x)^5$ কে বিস্তৃত করো।

::: sol
$(1-3x)^5=\{1+(-3x)\}^5$, তাই $n=5$ এবং $y=-3x$।

**প্রথম নিয়ম: প্যাসকেলের ত্রিভুজ**

$n=5$ সারি আগের উদাহরণেরই: $1, 5, 10, 10, 5, 1$।

$$\begin{aligned}
(1-3x)^5&=1+5(-3x)+10(-3x)^2+10(-3x)^3+5(-3x)^4+1(-3x)^5 \\
&=1+5(-3x)+10(9x^2)+10(-27x^3)+5(81x^4)+(-243x^5) \\
&=1-15x+90x^2-270x^3+405x^4-243x^5
\end{aligned}$$

**দ্বিতীয় নিয়ম: সরাসরি সূত্র**

$$\begin{aligned}
(1-3x)^5&=\binom{5}{0}(-3x)^0+\binom{5}{1}(-3x)^1+\binom{5}{2}(-3x)^2 \\
&\quad+\binom{5}{3}(-3x)^3+\binom{5}{4}(-3x)^4+\binom{5}{5}(-3x)^5 \\
&=1+\frac{5}{1}(-3x)+\frac{5\cdot 4}{1\cdot 2}(9x^2)+\frac{5\cdot 4\cdot 3}{1\cdot 2\cdot 3}(-27x^3) \\
&\quad+\frac{5\cdot 4\cdot 3\cdot 2}{1\cdot 2\cdot 3\cdot 4}(81x^4)+1\cdot(-243x^5) \\
&=1-15x+90x^2-270x^3+405x^4-243x^5
\end{aligned}$$

**যাচাই:** $x=1$ বসালে বামপক্ষ $(-2)^5=-32$ এবং ডানপক্ষ $1-15+90-270+405-243=-32$।

**উত্তর:** $1-15x+90x^2-270x^3+405x^4-243x^5$
:::
:::

**মন্তব্য:** দুটি বিস্তৃতির সংখ্যাগুলো হুবহু এক, বদলেছে শুধু চিহ্ন। $(1+3x)^5$ এ সব চিহ্ন $+$, আর $(1-3x)^5$ এ চিহ্ন পালাক্রমে $+,-,+,-,\ldots$। তাই একটি জানা থাকলে অন্যটি সাথে সাথে লেখা যায়।

::: fig চিত্র: একটি বিস্তৃতি থেকে অন্যটি, এক ঘর পরপর চিহ্ন বদলায়
<svg viewBox="0 0 550 136" width="510" class="anim">
<text x="10" y="40" class="lbl" text-anchor="start"><tspan font-family="KaTeX_Main" font-style="normal">(1 + 3</tspan>x<tspan font-family="KaTeX_Main" font-style="normal">)</tspan>⁵</text><text x="10" y="110" class="lbl" text-anchor="start"><tspan font-family="KaTeX_Main" font-style="normal">(1 − 3</tspan>x<tspan font-family="KaTeX_Main" font-style="normal">)</tspan>⁵</text>
<rect x="97" y="18" width="66" height="34" rx="6" class="fillA sA"/><text x="130" y="40" class="num" text-anchor="middle">+ 1</text>
<line x1="130" y1="56" x2="130" y2="82" class="aux arrow s1"/><rect x="97" y="88" width="66" height="34" rx="6" class="fillA sA s1"/>
<text x="130" y="110" class="num s1" text-anchor="middle">+ 1</text><rect x="173" y="18" width="66" height="34" rx="6" class="fillA sA"/>
<text x="206" y="40" class="num" text-anchor="middle">+ 15<tspan font-style="italic">x</tspan></text><line x1="206" y1="56" x2="206" y2="82" class="hl arrow s2"/>
<rect x="173" y="88" width="66" height="34" rx="6" class="fillB sB s2"/><text x="206" y="110" class="num b tB s2" text-anchor="middle">− 15<tspan font-style="italic">x</tspan></text>
<rect x="249" y="18" width="66" height="34" rx="6" class="fillA sA"/><text x="282" y="40" class="num" text-anchor="middle">+ 90<tspan font-style="italic">x</tspan>²</text>
<line x1="282" y1="56" x2="282" y2="82" class="aux arrow s3"/><rect x="249" y="88" width="66" height="34" rx="6" class="fillA sA s3"/>
<text x="282" y="110" class="num s3" text-anchor="middle">+ 90<tspan font-style="italic">x</tspan>²</text><rect x="325" y="18" width="66" height="34" rx="6" class="fillA sA"/>
<text x="358" y="40" class="num" text-anchor="middle">+ 270<tspan font-style="italic">x</tspan>³</text><line x1="358" y1="56" x2="358" y2="82" class="hl arrow s4"/>
<rect x="325" y="88" width="66" height="34" rx="6" class="fillB sB s4"/><text x="358" y="110" class="num b tB s4" text-anchor="middle">− 270<tspan font-style="italic">x</tspan>³</text>
<rect x="401" y="18" width="66" height="34" rx="6" class="fillA sA"/><text x="434" y="40" class="num" text-anchor="middle">+ 405<tspan font-style="italic">x</tspan>⁴</text>
<line x1="434" y1="56" x2="434" y2="82" class="aux arrow s5"/><rect x="401" y="88" width="66" height="34" rx="6" class="fillA sA s5"/>
<text x="434" y="110" class="num s5" text-anchor="middle">+ 405<tspan font-style="italic">x</tspan>⁴</text><rect x="477" y="18" width="66" height="34" rx="6" class="fillA sA"/>
<text x="510" y="40" class="num" text-anchor="middle">+ 243<tspan font-style="italic">x</tspan>⁵</text><line x1="510" y1="56" x2="510" y2="82" class="hl arrow s6"/>
<rect x="477" y="88" width="66" height="34" rx="6" class="fillB sB s6"/><text x="510" y="110" class="num b tB s6" text-anchor="middle">− 243<tspan font-style="italic">x</tspan>⁵</text>
</svg>
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২২৮)
$(1+2x^2)^7$ এবং $(1-2x^2)^7$ কে বিস্তৃত করো।

::: sol
**প্রথমটি:** এখানে $n=7$, $y=2x^2$। সূত্র থেকে সহগগুলো বের করি।

$$\begin{aligned}
\binom{7}{0}&=1, \qquad \binom{7}{1}=7, \qquad \binom{7}{2}=\frac{7\cdot 6}{1\cdot 2}=21, \qquad \binom{7}{3}=\frac{7\cdot 6\cdot 5}{1\cdot 2\cdot 3}=35 \\[6pt]
\binom{7}{4}&=\frac{7\cdot 6\cdot 5\cdot 4}{1\cdot 2\cdot 3\cdot 4}=35, \qquad \binom{7}{5}=\frac{7\cdot 6\cdot 5\cdot 4\cdot 3}{1\cdot 2\cdot 3\cdot 4\cdot 5}=21 \\[6pt]
\binom{7}{6}&=\frac{7\cdot 6\cdot 5\cdot 4\cdot 3\cdot 2}{1\cdot 2\cdot 3\cdot 4\cdot 5\cdot 6}=7, \qquad \binom{7}{7}=1
\end{aligned}$$

ঘাত ভাঙার সময় $(2x^2)^r=2^r x^{2r}$।

$$\begin{aligned}
(1+2x^2)^7&=1+7(2x^2)+21(2x^2)^2+35(2x^2)^3+35(2x^2)^4 \\
&\quad+21(2x^2)^5+7(2x^2)^6+(2x^2)^7 \\
&=1+7\cdot 2x^2+21\cdot 4x^4+35\cdot 8x^6+35\cdot 16x^8 \\
&\quad+21\cdot 32x^{10}+7\cdot 64x^{12}+128x^{14} \\
&=1+14x^2+84x^4+280x^6+560x^8 \\
&\quad+672x^{10}+448x^{12}+128x^{14}
\end{aligned}$$

**দ্বিতীয়টি:** এবার $y=-2x^2$। বিজোড় ঘাতের পদগুলো ঋণাত্মক, জোড় ঘাতের পদগুলো ধনাত্মক।

$$\begin{aligned}
(1-2x^2)^7&=1+7(-2x^2)+21(-2x^2)^2+35(-2x^2)^3+35(-2x^2)^4 \\
&\quad+21(-2x^2)^5+7(-2x^2)^6+(-2x^2)^7 \\
&=1-14x^2+84x^4-280x^6+560x^8 \\
&\quad-672x^{10}+448x^{12}-128x^{14}
\end{aligned}$$

**যাচাই:** $x=1$ বসালে প্রথমটির দুই পাশ $3^7=2187$, দ্বিতীয়টির দুই পাশ $(-1)^7=-1$।

**উত্তর:**

$(1+2x^2)^7=1+14x^2+84x^4+280x^6+560x^8+672x^{10}+448x^{12}+128x^{14}$

$(1-2x^2)^7=1-14x^2+84x^4-280x^6+560x^8-672x^{10}+448x^{12}-128x^{14}$
:::
:::

### নির্দিষ্ট পদ পর্যন্ত বিস্তৃতি

সব পদ না চাইলে সূত্রের সুবিধা সবচেয়ে বেশি বোঝা যায়। প্রথম পাঁচ পদ মানে $r=0,1,2,3,4$।

::: example উদাহরণ ৩
$\left(1+\dfrac{2}{x}\right)^8$ কে পঞ্চম পদ পর্যন্ত বিস্তৃত করো।

::: sol
এখানে $n=8$ এবং $y=\dfrac{2}{x}$।

**সরাসরি সূত্র দিয়ে** (পঞ্চম পদ পর্যন্ত):

$$\begin{aligned}
\left(1+\frac{2}{x}\right)^8&=\binom{8}{0}\left(\frac{2}{x}\right)^0+\binom{8}{1}\left(\frac{2}{x}\right)^1+\binom{8}{2}\left(\frac{2}{x}\right)^2 \\
&\quad+\binom{8}{3}\left(\frac{2}{x}\right)^3+\binom{8}{4}\left(\frac{2}{x}\right)^4+\cdots
\end{aligned}$$

সহগগুলোর মান বসিয়ে পাই,

$$\begin{aligned}
\left(1+\frac{2}{x}\right)^8&=1+\frac{8}{1}\cdot\frac{2}{x}+\frac{8\cdot 7}{1\cdot 2}\cdot\frac{4}{x^2}+\frac{8\cdot 7\cdot 6}{1\cdot 2\cdot 3}\cdot\frac{8}{x^3} \\
&\quad+\frac{8\cdot 7\cdot 6\cdot 5}{1\cdot 2\cdot 3\cdot 4}\cdot\frac{16}{x^4}+\cdots \\
&=1+8\cdot\frac{2}{x}+28\cdot\frac{4}{x^2}+56\cdot\frac{8}{x^3}+70\cdot\frac{16}{x^4}+\cdots \\
&=1+\frac{16}{x}+\frac{112}{x^2}+\frac{448}{x^3}+\frac{1120}{x^4}+\cdots
\end{aligned}$$

**প্যাসকেলের ত্রিভুজ দিয়ে:** ত্রিভুজটি $n=8$ পর্যন্ত লিখি।

::: fig চিত্র: প্যাসকেলের ত্রিভুজ, $n=8$ পর্যন্ত
<svg viewBox="0 0 540 257" width="430" class="anim">
<rect x="91.0" y="220" width="408" height="27" rx="6" class="fillB sB s9"/><text x="12" y="22.5" class="lbl s1" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 0</tspan></text>
<text x="295.0" y="22.5" class="num  s1" text-anchor="middle">1</text><text x="12" y="49.5" class="lbl s2" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 1</tspan></text>
<text x="272.0" y="49.5" class="num  s2" text-anchor="middle">1</text><text x="318.0" y="49.5" class="num  s2" text-anchor="middle">1</text>
<text x="12" y="76.5" class="lbl s3" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 2</tspan></text><text x="249.0" y="76.5" class="num  s3" text-anchor="middle">1</text>
<text x="295.0" y="76.5" class="num  s3" text-anchor="middle">2</text><text x="341.0" y="76.5" class="num  s3" text-anchor="middle">1</text>
<text x="12" y="103.5" class="lbl s4" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 3</tspan></text><text x="226.0" y="103.5" class="num  s4" text-anchor="middle">1</text>
<text x="272.0" y="103.5" class="num  s4" text-anchor="middle">3</text><text x="318.0" y="103.5" class="num  s4" text-anchor="middle">3</text>
<text x="364.0" y="103.5" class="num  s4" text-anchor="middle">1</text><text x="12" y="130.5" class="lbl s5" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 4</tspan></text>
<text x="203.0" y="130.5" class="num  s5" text-anchor="middle">1</text><text x="249.0" y="130.5" class="num  s5" text-anchor="middle">4</text>
<text x="295.0" y="130.5" class="num  s5" text-anchor="middle">6</text><text x="341.0" y="130.5" class="num  s5" text-anchor="middle">4</text>
<text x="387.0" y="130.5" class="num  s5" text-anchor="middle">1</text><text x="12" y="157.5" class="lbl s6" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 5</tspan></text>
<text x="180.0" y="157.5" class="num  s6" text-anchor="middle">1</text><text x="226.0" y="157.5" class="num  s6" text-anchor="middle">5</text>
<text x="272.0" y="157.5" class="num  s6" text-anchor="middle">10</text><text x="318.0" y="157.5" class="num  s6" text-anchor="middle">10</text>
<text x="364.0" y="157.5" class="num  s6" text-anchor="middle">5</text><text x="410.0" y="157.5" class="num  s6" text-anchor="middle">1</text>
<text x="12" y="184.5" class="lbl s7" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 6</tspan></text><text x="157.0" y="184.5" class="num  s7" text-anchor="middle">1</text>
<text x="203.0" y="184.5" class="num  s7" text-anchor="middle">6</text><text x="249.0" y="184.5" class="num  s7" text-anchor="middle">15</text>
<text x="295.0" y="184.5" class="num  s7" text-anchor="middle">20</text><text x="341.0" y="184.5" class="num  s7" text-anchor="middle">15</text>
<text x="387.0" y="184.5" class="num  s7" text-anchor="middle">6</text><text x="433.0" y="184.5" class="num  s7" text-anchor="middle">1</text>
<text x="12" y="211.5" class="lbl s8" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 7</tspan></text><text x="134.0" y="211.5" class="num  s8" text-anchor="middle">1</text>
<text x="180.0" y="211.5" class="num  s8" text-anchor="middle">7</text><text x="226.0" y="211.5" class="num  s8" text-anchor="middle">21</text>
<text x="272.0" y="211.5" class="num  s8" text-anchor="middle">35</text><text x="318.0" y="211.5" class="num  s8" text-anchor="middle">35</text>
<text x="364.0" y="211.5" class="num  s8" text-anchor="middle">21</text><text x="410.0" y="211.5" class="num  s8" text-anchor="middle">7</text>
<text x="456.0" y="211.5" class="num  s8" text-anchor="middle">1</text><text x="12" y="238.5" class="lbl s9" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 8</tspan></text>
<text x="111.0" y="238.5" class="num b s9" text-anchor="middle">1</text><text x="157.0" y="238.5" class="num b s9" text-anchor="middle">8</text>
<text x="203.0" y="238.5" class="num b s9" text-anchor="middle">28</text><text x="249.0" y="238.5" class="num b s9" text-anchor="middle">56</text>
<text x="295.0" y="238.5" class="num b s9" text-anchor="middle">70</text><text x="341.0" y="238.5" class="num b s9" text-anchor="middle">56</text>
<text x="387.0" y="238.5" class="num b s9" text-anchor="middle">28</text><text x="433.0" y="238.5" class="num b s9" text-anchor="middle">8</text>
<text x="479.0" y="238.5" class="num b s9" text-anchor="middle">1</text>
</svg>
:::

শেষ সারির প্রথম পাঁচটি সংখ্যা $1, 8, 28, 56, 70$। তাই

$$\begin{aligned}
\left(1+\frac{2}{x}\right)^8&=1+8\left(\frac{2}{x}\right)+28\left(\frac{2}{x}\right)^2+56\left(\frac{2}{x}\right)^3+70\left(\frac{2}{x}\right)^4+\cdots \\
&=1+\frac{16}{x}+\frac{112}{x^2}+\frac{448}{x^3}+\frac{1120}{x^4}+\cdots
\end{aligned}$$

দুই নিয়মে একই ফল।

**উত্তর:** $1+\dfrac{16}{x}+\dfrac{112}{x^2}+\dfrac{448}{x^3}+\dfrac{1120}{x^4}$ (পঞ্চম পদ পর্যন্ত)
:::
:::

::: warn
পাঁচটি পদ লিখেই থেমে গেলে শেষে $+\cdots$ দাও। $n=8$ হলে মোট পদ $9$টি, তাই প্রথম পাঁচ পদের যোগফল পুরো রাশির সমান নয়।
:::

::: example বাড়তি উদাহরণ: শুধু একটি পদ
$(1-5x)^4$ এর বিস্তৃতির চতুর্থ পদ নির্ণয় করো।

::: sol
পুরো বিস্তৃতি লাগবে না। চতুর্থ পদ $T_4=T_{3+1}$, তাই $r=3$; আর $n=4$, $y=-5x$।

$$\begin{aligned}
T_{3+1}&=\binom{4}{3}(-5x)^3 \\
&=\frac{4\cdot 3\cdot 2}{1\cdot 2\cdot 3}\cdot(-125x^3) \\
&=4\cdot(-125x^3) \\
&=-500x^3
\end{aligned}$$

**উত্তর:** $-500x^3$
:::
:::

### নির্দিষ্ট ঘাতের সহগ

::: example উদাহরণ ৪
$\left(1-\dfrac{x^2}{4}\right)^8$ এর বিস্তৃতিতে $x^3$ ও $x^6$ এর সহগ নির্ণয় করো।

::: sol
এখানে $n=8$ এবং $y=-\dfrac{x^2}{4}$।

$$\begin{aligned}
\left(1-\frac{x^2}{4}\right)^8&=\binom{8}{0}\left(-\frac{x^2}{4}\right)^0+\binom{8}{1}\left(-\frac{x^2}{4}\right)^1+\binom{8}{2}\left(-\frac{x^2}{4}\right)^2 \\
&\quad+\binom{8}{3}\left(-\frac{x^2}{4}\right)^3+\binom{8}{4}\left(-\frac{x^2}{4}\right)^4+\cdots \\
&=1+8\left(-\frac{x^2}{4}\right)+\frac{8\cdot 7}{1\cdot 2}\left(\frac{x^4}{16}\right)+\frac{8\cdot 7\cdot 6}{1\cdot 2\cdot 3}\left(-\frac{x^6}{64}\right) \\
&\quad+\frac{8\cdot 7\cdot 6\cdot 5}{1\cdot 2\cdot 3\cdot 4}\left(\frac{x^8}{256}\right)-\cdots \\
&=1-\frac{8}{4}x^2+\frac{28}{16}x^4-\frac{56}{64}x^6+\frac{70}{256}x^8-\cdots \\
&=1-2x^2+\frac{7}{4}x^4-\frac{7}{8}x^6+\frac{35}{128}x^8-\cdots
\end{aligned}$$

বিস্তৃতিতে $x$ এর ঘাতগুলো $0, 2, 4, 6, 8, \ldots$, সবই জোড়। $x^3$ যুক্ত কোনো পদ নেই, তাই তার সহগ $0$।

**উত্তর:** $x^3$ এর সহগ $0$ এবং $x^6$ এর সহগ $-\dfrac{7}{8}$
:::
:::

::: tip পুরো বিস্তৃতি না লিখে $r$ খুঁজে নাও
উদাহরণ ৪ এ $T_{r+1}=\dbinom{8}{r}\left(-\dfrac{x^2}{4}\right)^r$, অর্থাৎ $x$ এর ঘাত $2r$।

- $x^6$ চাইলে $2r=6$, $r=3$। সহগ $\dbinom{8}{3}\left(-\dfrac{1}{4}\right)^3=56\times\left(-\dfrac{1}{64}\right)=-\dfrac{7}{8}$।
- $x^3$ চাইলে $2r=3$, $r=\dfrac{3}{2}$। কিন্তু $r$ পূর্ণসংখ্যা হতে হবে, তাই এমন পদ নেই এবং সহগ $0$।
:::

::: warn
$x^3$ না থাকলে "সহগ নেই" লিখে থেমে যেয়ো না। যে পদ অনুপস্থিত, তার সহগ $0$। আর সহগের সাথে চিহ্নও লিখতে হবে: $x^6$ এর সহগ $-\dfrac{7}{8}$, $\dfrac{7}{8}$ নয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২২৯)
প্যাসকেলের ত্রিভুজের সাহায্যে উদাহরণ ৪ এর ফলের সত্যতা যাচাই করো।

::: sol
উদাহরণ ৩ এর ত্রিভুজের $n=8$ সারি: $1, 8, 28, 56, 70, 56, 28, 8, 1$। প্রথম পাঁচটি সংখ্যা সহগ ধরে $y=-\dfrac{x^2}{4}$ বসাই।

$$\begin{aligned}
\left(1-\frac{x^2}{4}\right)^8&=1+8\left(-\frac{x^2}{4}\right)+28\left(-\frac{x^2}{4}\right)^2+56\left(-\frac{x^2}{4}\right)^3 \\
&\quad+70\left(-\frac{x^2}{4}\right)^4+\cdots \\
&=1-\frac{8x^2}{4}+\frac{28x^4}{16}-\frac{56x^6}{64}+\frac{70x^8}{256}-\cdots \\
&=1-2x^2+\frac{7}{4}x^4-\frac{7}{8}x^6+\frac{35}{128}x^8-\cdots
\end{aligned}$$

এখানেও $x^3$ এর কোনো পদ নেই, আর $x^6$ এর সহগ $-\dfrac{7}{8}$। সরাসরি সূত্রে পাওয়া ফলের সাথে মিলে গেল।

**উত্তর:** $x^3$ এর সহগ $0$ ও $x^6$ এর সহগ $-\dfrac{7}{8}$; উদাহরণ ৪ এর ফল সঠিক। (দেখানো হলো)
:::
:::

::: cards প্রশ্ন দেখে নিয়ম বাছো
- **সম্পূর্ণ বিস্তৃতি চাই**
  $n$ ছোট হলে ত্রিভুজের সারি, নইলে সূত্র। মোট $(n+1)$টি পদ লেখো।
- **প্রথম কয়েকটি পদ চাই**
  $r=0,1,2,\ldots$ বসিয়ে যত পদ দরকার তত লেখো, শেষে $+\cdots$ দাও।
- **নির্দিষ্ট পদ চাই**
  পদের নম্বর থেকে $1$ বাদ দিয়ে $r$ নাও, তারপর $\dbinom{n}{r}y^r$।
- **নির্দিষ্ট ঘাতের সহগ চাই**
  $y^r$ এ $x$ এর ঘাত মিলিয়ে $r$ বের করো। $r$ যদি $0$ থেকে $n$ এর মধ্যে পূর্ণসংখ্যা না হয়, তবে সহগ $0$।
:::
