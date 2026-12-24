## ১০.৩ দ্বিপদী উপপাদ্যের সাধারণ আকার

এতক্ষণ দ্বিপদীর প্রথম পদটি ছিল $1$, অর্থাৎ $(1+y)^n$। কিন্তু $(3+2x)^5$ বা $\left(2-\dfrac x2\right)^7$ এর প্রথম পদ $1$ নয়। এবার এমন সূত্র বের করব, যা যেকোনো দুই পদের রাশি $(x+y)^n$ এর জন্য খাটে। এখানে $n$ ধনাত্মক পূর্ণসংখ্যা।

### $(x+y)^n$ এর বিস্তৃতি কেমন দেখতে

::: concept প্রতিটি বন্ধনী থেকে একটি করে অক্ষর তোলা
$(x+y)^3=(x+y)(x+y)(x+y)$। গুণ করার সময় তিনটি বন্ধনীর প্রতিটি থেকে একটি করে অক্ষর তুলতে হয়: হয় $x$, নয় $y$। তিনটি অক্ষর তোলা হয় বলে প্রতিটি গুণফলে মোট অক্ষর $3$টি: $x^3$, $x^2y$, $xy^2$ বা $y^3$।

$x^2y$ পেতে হলে ঠিক একটি বন্ধনী থেকে $y$ তুলতে হবে। সেই বন্ধনীটি $3$ভাবে বাছা যায়, তাই $x^2y$ আসে $3$ বার, অর্থাৎ সহগ $\dbinom31=3$। একইভাবে $xy^2$ এর সহগ $\dbinom32=3$। তাই
$$(x+y)^3=x^3+3x^2y+3xy^2+y^3$$
:::

::: fig চিত্র: $(x+y)^3$ এ $x^2y$ পাওয়ার তিনটি উপায়
<svg viewBox="0 0 440 196" width="420" class="anim">
<text x="110" y="20" class="bn small" text-anchor="middle">১ম বন্ধনী</text>
<text x="180" y="20" class="bn small" text-anchor="middle">২য় বন্ধনী</text>
<text x="250" y="20" class="bn small" text-anchor="middle">৩য় বন্ধনী</text>
<rect x="88" y="34" width="44" height="34" rx="6" class="fillB sB s1"/>
<text x="110" y="56" class="lbl s1" text-anchor="middle">y</text>
<text x="145" y="56" class="num s1" text-anchor="middle">×</text>
<rect x="158" y="34" width="44" height="34" rx="6" class="fillA sA s1"/>
<text x="180" y="56" class="lbl s1" text-anchor="middle">x</text>
<text x="215" y="56" class="num s1" text-anchor="middle">×</text>
<rect x="228" y="34" width="44" height="34" rx="6" class="fillA sA s1"/>
<text x="250" y="56" class="lbl s1" text-anchor="middle">x</text>
<line x1="282" y1="51" x2="318" y2="51" class="arrow s1"/>
<text x="330" y="56" class="lbl s1"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">2</tspan><tspan dy="6">y</tspan></text>
<rect x="88" y="84" width="44" height="34" rx="6" class="fillA sA s2"/>
<text x="110" y="106" class="lbl s2" text-anchor="middle">x</text>
<text x="145" y="106" class="num s2" text-anchor="middle">×</text>
<rect x="158" y="84" width="44" height="34" rx="6" class="fillB sB s2"/>
<text x="180" y="106" class="lbl s2" text-anchor="middle">y</text>
<text x="215" y="106" class="num s2" text-anchor="middle">×</text>
<rect x="228" y="84" width="44" height="34" rx="6" class="fillA sA s2"/>
<text x="250" y="106" class="lbl s2" text-anchor="middle">x</text>
<line x1="282" y1="101" x2="318" y2="101" class="arrow s2"/>
<text x="330" y="106" class="lbl s2"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">2</tspan><tspan dy="6">y</tspan></text>
<rect x="88" y="134" width="44" height="34" rx="6" class="fillA sA s3"/>
<text x="110" y="156" class="lbl s3" text-anchor="middle">x</text>
<text x="145" y="156" class="num s3" text-anchor="middle">×</text>
<rect x="158" y="134" width="44" height="34" rx="6" class="fillA sA s3"/>
<text x="180" y="156" class="lbl s3" text-anchor="middle">x</text>
<text x="215" y="156" class="num s3" text-anchor="middle">×</text>
<rect x="228" y="134" width="44" height="34" rx="6" class="fillB sB s3"/>
<text x="250" y="156" class="lbl s3" text-anchor="middle">y</text>
<line x1="282" y1="151" x2="318" y2="151" class="arrow s3"/>
<text x="330" y="156" class="lbl s3"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">2</tspan><tspan dy="6">y</tspan></text>
<path d="M364 38 h8 v126 h-8" class="thin s4"/>
<text x="382" y="106" class="lbl b tB s4"><tspan class="num" font-style="normal">3</tspan><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">2</tspan><tspan dy="6">y</tspan></text>
</svg>
:::

তাহলে $(1+y)^n$ এর সহগগুলোই $(x+y)^n$ এ থাকে, শুধু প্রতি পদে $x$ এর উপযুক্ত ঘাত যোগ হয়। নিচে $(1+y)^n$ এর জানা সূত্র থেকে এটি প্রমাণ করা হলো।

### সূত্রটি কীভাবে এলো

কৌশলটি হলো $x$ কে বাইরে এনে বন্ধনীর প্রথম পদটিকে $1$ বানানো।

::: steps $(1+y)^n$ থেকে $(x+y)^n$
1. **$x$ সাধারণ নাও:** $x+y=x\left(1+\dfrac yx\right)$, যেখানে $x\neq0$।
2. **ঘাত ভাগ করে দাও:** $(x+y)^n=x^n\left(1+\dfrac yx\right)^n$।
3. **জানা সূত্র বসাও:** $(1+y)^n$ এর সূত্রে $y$ এর জায়গায় $\dfrac yx$ লেখো।
4. **ভেতরে গুণ করো:** $x^n$ দিয়ে প্রতিটি পদকে গুণ করে সরল করো।
:::

আমরা জানি,
$$(1+y)^n=1+\binom n1y+\binom n2y^2+\binom n3y^3+\cdots+\binom nry^r+\cdots+\binom nny^n$$

$y$ এর স্থলে $\dfrac yx$ বসিয়ে এবং $\dbinom nn=1$ ব্যবহার করে পাই,
$$\begin{aligned}
(x+y)^n&=x^n\left(1+\frac yx\right)^n\\
&=x^n\left[1+\binom n1\frac yx+\binom n2\frac{y^2}{x^2}+\binom n3\frac{y^3}{x^3}+\cdots+\frac{y^n}{x^n}\right]\\
&=x^n+\binom n1\left(x^n\cdot\frac yx\right)+\binom n2\left(x^n\cdot\frac{y^2}{x^2}\right)+\binom n3\left(x^n\cdot\frac{y^3}{x^3}\right)+\cdots+x^n\cdot\frac{y^n}{x^n}\\
&=x^n+\binom n1x^{n-1}y+\binom n2x^{n-2}y^2+\binom n3x^{n-3}y^3+\cdots+y^n
\end{aligned}$$

শেষ ধাপে সূচকের নিয়ম কাজ করেছে: $x^n\cdot\dfrac1x=x^{n-1}$, $x^n\cdot\dfrac1{x^2}=x^{n-2}$ ইত্যাদি। আর $x=0$ হলে দুই পক্ষই $y^n$, তাই সূত্রটি তখনও সত্য।

::: formula দ্বিপদী উপপাদ্যের সাধারণ আকার
$n$ ধনাত্মক পূর্ণসংখ্যা হলে,
$$(x+y)^n=x^n+\binom n1x^{n-1}y+\binom n2x^{n-2}y^2+\binom n3x^{n-3}y^3+\cdots+y^n$$
$(x+y)^n$ এর এই বিস্তৃতিকেই **দ্বিপদী উপপাদ্য** বলে।
:::

$x=1$ বসালে $x$ এর সব ঘাত $1$ হয়ে যায় এবং আগের $(1+y)^n$ এর সূত্রটিই ফিরে আসে।

### বিস্তৃতির ভেতরের নিয়মগুলো

$(x+y)^5$ এর ছয়টি পদকে পাশাপাশি সাজালে নিয়মগুলো চোখে পড়ে। প্রতি স্তম্ভে মোট $5$টি ঘর। ডানে যেতে যেতে একটি করে $x$ কমে, আর তার জায়গায় একটি $y$ আসে।

::: fig চিত্র: $(x+y)^5$ এর প্রতি পদে $x$ ও $y$ এর ঘাতের যোগফল $5$
<svg viewBox="0 0 480 262" width="460" class="anim">
<text x="84" y="28" class="bn small" text-anchor="end">সহগ</text>
<text x="84" y="184" class="bn small" text-anchor="end">পদের অক্ষর</text>
<text x="84" y="214" class="bn small tA" text-anchor="end">x এর ঘাত</text>
<text x="84" y="240" class="bn small tB" text-anchor="end">y এর ঘাত</text>
<text x="122" y="28" class="num b s1" text-anchor="middle">1</text>
<rect x="102" y="40" width="40" height="22" rx="4" class="fillA sA s1"/>
<text x="122" y="55" class="lbl small s1" text-anchor="middle">x</text>
<rect x="102" y="64" width="40" height="22" rx="4" class="fillA sA s1"/>
<text x="122" y="79" class="lbl small s1" text-anchor="middle">x</text>
<rect x="102" y="88" width="40" height="22" rx="4" class="fillA sA s1"/>
<text x="122" y="103" class="lbl small s1" text-anchor="middle">x</text>
<rect x="102" y="112" width="40" height="22" rx="4" class="fillA sA s1"/>
<text x="122" y="127" class="lbl small s1" text-anchor="middle">x</text>
<rect x="102" y="136" width="40" height="22" rx="4" class="fillA sA s1"/>
<text x="122" y="151" class="lbl small s1" text-anchor="middle">x</text>
<text x="122" y="184" class="lbl s1" text-anchor="middle"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">5</tspan></text>
<text x="122" y="214" class="num b tA s1" text-anchor="middle">5</text>
<text x="122" y="240" class="num b tB s1" text-anchor="middle">0</text>
<text x="186" y="28" class="num b s2" text-anchor="middle">5</text>
<rect x="166" y="40" width="40" height="22" rx="4" class="fillB sB s2"/>
<text x="186" y="55" class="lbl small s2" text-anchor="middle">y</text>
<rect x="166" y="64" width="40" height="22" rx="4" class="fillA sA s2"/>
<text x="186" y="79" class="lbl small s2" text-anchor="middle">x</text>
<rect x="166" y="88" width="40" height="22" rx="4" class="fillA sA s2"/>
<text x="186" y="103" class="lbl small s2" text-anchor="middle">x</text>
<rect x="166" y="112" width="40" height="22" rx="4" class="fillA sA s2"/>
<text x="186" y="127" class="lbl small s2" text-anchor="middle">x</text>
<rect x="166" y="136" width="40" height="22" rx="4" class="fillA sA s2"/>
<text x="186" y="151" class="lbl small s2" text-anchor="middle">x</text>
<text x="186" y="184" class="lbl s2" text-anchor="middle"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">4</tspan><tspan dy="6">y</tspan></text>
<text x="186" y="214" class="num b tA s2" text-anchor="middle">4</text>
<text x="186" y="240" class="num b tB s2" text-anchor="middle">1</text>
<text x="250" y="28" class="num b s3" text-anchor="middle">10</text>
<rect x="230" y="40" width="40" height="22" rx="4" class="fillB sB s3"/>
<text x="250" y="55" class="lbl small s3" text-anchor="middle">y</text>
<rect x="230" y="64" width="40" height="22" rx="4" class="fillB sB s3"/>
<text x="250" y="79" class="lbl small s3" text-anchor="middle">y</text>
<rect x="230" y="88" width="40" height="22" rx="4" class="fillA sA s3"/>
<text x="250" y="103" class="lbl small s3" text-anchor="middle">x</text>
<rect x="230" y="112" width="40" height="22" rx="4" class="fillA sA s3"/>
<text x="250" y="127" class="lbl small s3" text-anchor="middle">x</text>
<rect x="230" y="136" width="40" height="22" rx="4" class="fillA sA s3"/>
<text x="250" y="151" class="lbl small s3" text-anchor="middle">x</text>
<text x="250" y="184" class="lbl s3" text-anchor="middle"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">3</tspan><tspan dy="6">y</tspan><tspan dy="-6" font-size="75%">2</tspan></text>
<text x="250" y="214" class="num b tA s3" text-anchor="middle">3</text>
<text x="250" y="240" class="num b tB s3" text-anchor="middle">2</text>
<text x="314" y="28" class="num b s4" text-anchor="middle">10</text>
<rect x="294" y="40" width="40" height="22" rx="4" class="fillB sB s4"/>
<text x="314" y="55" class="lbl small s4" text-anchor="middle">y</text>
<rect x="294" y="64" width="40" height="22" rx="4" class="fillB sB s4"/>
<text x="314" y="79" class="lbl small s4" text-anchor="middle">y</text>
<rect x="294" y="88" width="40" height="22" rx="4" class="fillB sB s4"/>
<text x="314" y="103" class="lbl small s4" text-anchor="middle">y</text>
<rect x="294" y="112" width="40" height="22" rx="4" class="fillA sA s4"/>
<text x="314" y="127" class="lbl small s4" text-anchor="middle">x</text>
<rect x="294" y="136" width="40" height="22" rx="4" class="fillA sA s4"/>
<text x="314" y="151" class="lbl small s4" text-anchor="middle">x</text>
<text x="314" y="184" class="lbl s4" text-anchor="middle"><tspan dy="0">x</tspan><tspan dy="-6" font-size="75%">2</tspan><tspan dy="6">y</tspan><tspan dy="-6" font-size="75%">3</tspan></text>
<text x="314" y="214" class="num b tA s4" text-anchor="middle">2</text>
<text x="314" y="240" class="num b tB s4" text-anchor="middle">3</text>
<text x="378" y="28" class="num b s5" text-anchor="middle">5</text>
<rect x="358" y="40" width="40" height="22" rx="4" class="fillB sB s5"/>
<text x="378" y="55" class="lbl small s5" text-anchor="middle">y</text>
<rect x="358" y="64" width="40" height="22" rx="4" class="fillB sB s5"/>
<text x="378" y="79" class="lbl small s5" text-anchor="middle">y</text>
<rect x="358" y="88" width="40" height="22" rx="4" class="fillB sB s5"/>
<text x="378" y="103" class="lbl small s5" text-anchor="middle">y</text>
<rect x="358" y="112" width="40" height="22" rx="4" class="fillB sB s5"/>
<text x="378" y="127" class="lbl small s5" text-anchor="middle">y</text>
<rect x="358" y="136" width="40" height="22" rx="4" class="fillA sA s5"/>
<text x="378" y="151" class="lbl small s5" text-anchor="middle">x</text>
<text x="378" y="184" class="lbl s5" text-anchor="middle"><tspan dy="0">x</tspan><tspan dy="0">y</tspan><tspan dy="-6" font-size="75%">4</tspan></text>
<text x="378" y="214" class="num b tA s5" text-anchor="middle">1</text>
<text x="378" y="240" class="num b tB s5" text-anchor="middle">4</text>
<text x="442" y="28" class="num b s6" text-anchor="middle">1</text>
<rect x="422" y="40" width="40" height="22" rx="4" class="fillB sB s6"/>
<text x="442" y="55" class="lbl small s6" text-anchor="middle">y</text>
<rect x="422" y="64" width="40" height="22" rx="4" class="fillB sB s6"/>
<text x="442" y="79" class="lbl small s6" text-anchor="middle">y</text>
<rect x="422" y="88" width="40" height="22" rx="4" class="fillB sB s6"/>
<text x="442" y="103" class="lbl small s6" text-anchor="middle">y</text>
<rect x="422" y="112" width="40" height="22" rx="4" class="fillB sB s6"/>
<text x="442" y="127" class="lbl small s6" text-anchor="middle">y</text>
<rect x="422" y="136" width="40" height="22" rx="4" class="fillB sB s6"/>
<text x="442" y="151" class="lbl small s6" text-anchor="middle">y</text>
<text x="442" y="184" class="lbl s6" text-anchor="middle"><tspan dy="0">y</tspan><tspan dy="-6" font-size="75%">5</tspan></text>
<text x="442" y="214" class="num b tA s6" text-anchor="middle">0</text>
<text x="442" y="240" class="num b tB s6" text-anchor="middle">5</text>
</svg>
:::

::: cards $(x+y)^n$ এর বিস্তৃতির বৈশিষ্ট্য
- **পদসংখ্যা**
  মোট $n+1$টি পদ, দ্বিপদীর ঘাতের চেয়ে একটি বেশি।
- **$x$ এর ঘাত**
  প্রথম পদে $n$, প্রতি পদে $1$ করে কমে শেষ পদে $0$।
- **$y$ এর ঘাত**
  প্রথম পদে $0$, প্রতি পদে $1$ করে বেড়ে শেষ পদে $n$।
- **ঘাতের যোগফল**
  যেকোনো পদে $x$ ও $y$ এর ঘাতের যোগফল $n$।
:::

আর সহগগুলো হুবহু $(1+y)^n$ এর সহগ: দুই প্রান্তে $1$, এবং বাঁ দিক বা ডান দিক যেদিক থেকেই পড়ো, একই।

::: tip লেখার পর তিনটি যাচাই
১. পদ $n+1$টি হয়েছে তো?

২. প্রতি পদে দুই ঘাতের যোগফল $n$ তো?

৩. $x=y=1$ বসালে সহগগুলোর যোগফল $2^n$ হয় তো? যেমন $n=5$ এ $1+5+10+10+5+1=32=2^5$।
:::

### সূত্রের ব্যবহার: পুরো বিস্তৃতি

::: example উদাহরণ ৫
$(x+y)^5$ কে বিস্তৃত করো এবং তা থেকে $(3+2x)^5$ এর বিস্তৃতি নির্ণয় করো।

::: sol
দ্বিপদী উপপাদ্যে $n=5$ বসাই:
$$(x+y)^5=x^5+\binom51x^4y+\binom52x^3y^2+\binom53x^2y^3+\binom54xy^4+y^5$$

সহগগুলো:
$$\begin{aligned}
\binom51&=5, &\binom52&=\frac{5\cdot4}{1\cdot2}=10\\
\binom53&=\frac{5\cdot4\cdot3}{1\cdot2\cdot3}=10, &\binom54&=\frac{5\cdot4\cdot3\cdot2}{1\cdot2\cdot3\cdot4}=5
\end{aligned}$$

$$\therefore\ (x+y)^5=x^5+5x^4y+10x^3y^2+10x^2y^3+5xy^4+y^5$$

এখন $x$ এর জায়গায় $3$ এবং $y$ এর জায়গায় $2x$ বসাই:
$$\begin{aligned}
(3+2x)^5&=3^5+5\cdot3^4(2x)+10\cdot3^3(2x)^2+10\cdot3^2(2x)^3+5\cdot3(2x)^4+(2x)^5\\
&=243+5\cdot81\cdot2x+10\cdot27\cdot4x^2+10\cdot9\cdot8x^3+15\cdot16x^4+32x^5\\
&=243+810x+1080x^2+720x^3+240x^4+32x^5
\end{aligned}$$

**যাচাই:** $x=1$ বসালে বামপক্ষ $5^5=3125$; ডানপক্ষ $243+810+1080+720+240+32=3125$।

**উত্তর:** $(x+y)^5=x^5+5x^4y+10x^3y^2+10x^2y^3+5xy^4+y^5$ এবং

$(3+2x)^5=243+810x+1080x^2+720x^3+240x^4+32x^5$
:::
:::

::: warn $(2x)^3$ মানে $2x^3$ নয়
বসানোর সময় পুরো পদটি বন্ধনীতে রাখো। $(2x)^3=2^3x^3=8x^3$; ঘাত শুধু $x$ এর ওপর নয়, $2$ এর ওপরও পড়ে। আবার উদাহরণ ৫ এ সূত্রের $x$ আর $(3+2x)$ এর $x$ এক জিনিস নয়: সূত্রের $x$ হলো প্রথম পদ ($3$), সূত্রের $y$ হলো দ্বিতীয় পদ ($2x$)।
:::

মাঝে বিয়োগ চিহ্ন থাকলে চিহ্নসহ দ্বিতীয় পদটিকে $y$ ধরতে হয়।

::: example বাড়তি উদাহরণ: বিয়োগ চিহ্ন
$(2x-3y)^4$ এর বিস্তৃতি নির্ণয় করো।

::: sol
$(2x-3y)^4=\{2x+(-3y)\}^4$; অর্থাৎ প্রথম পদ $2x$, দ্বিতীয় পদ $-3y$ এবং $n=4$। সহগগুলো $1,4,6,4,1$।
$$\begin{aligned}
(2x-3y)^4&=(2x)^4+4(2x)^3(-3y)+6(2x)^2(-3y)^2+4(2x)(-3y)^3+(-3y)^4\\
&=16x^4+4\cdot8x^3\cdot(-3y)+6\cdot4x^2\cdot9y^2+4\cdot2x\cdot(-27y^3)+81y^4\\
&=16x^4-96x^3y+216x^2y^2-216xy^3+81y^4
\end{aligned}$$

**যাচাই:** $x=y=1$ হলে বামপক্ষ $(-1)^4=1$; ডানপক্ষ $16-96+216-216+81=1$।

**উত্তর:** $16x^4-96x^3y+216x^2y^2-216xy^3+81y^4$
:::
:::

::: tip চিহ্নের নিয়ম
দ্বিতীয় পদ ঋণাত্মক হলে (আর প্রথম পদ ধনাত্মক) চিহ্ন পালা করে বদলায়: $+,-,+,-,\ldots$। কারণ ঋণাত্মক সংখ্যার জোড় ঘাত ধনাত্মক, বিজোড় ঘাত ঋণাত্মক।
:::

### ঊর্ধ্বক্রম ও অধঃক্রম

প্রশ্নে প্রায়ই বলা থাকে “$x$ এর ঘাতের ঊর্ধ্বক্রম অনুসারে” বা “অধঃক্রম অনুসারে”। এটি পদগুলো সাজানোর দিক ঠিক করে। পুরো বিস্তৃতি চাইলে শুধু ক্রম বদলায়, কিন্তু “প্রথম চার পদ” চাইলে উত্তরই আলাদা হয়ে যায়।

::: compare ঊর্ধ্বক্রম বনাম অধঃক্রম
| বৈশিষ্ট্য | ঊর্ধ্বক্রম | অধঃক্রম |
|---|---|---|
| $x$ এর ঘাত | পদে পদে বাড়ে | পদে পদে কমে |
| কোন পদ আগে লিখব | যেটিতে $x$ এর ঘাত ছোট | যেটিতে $x$ এর ঘাত বড় |
| যেভাবে লিখব | $(2+x)^4$ | $(x+2)^4$ |
| বিস্তৃতি | $16+32x+24x^2+8x^3+x^4$ | $x^4+8x^3+24x^2+32x+16$ |
| প্রথম দুই পদ | $16+32x$ | $x^4+8x^3$ |
:::

মনে রেখো, ধ্রুবকে $x$ এর ঘাত $0$, আর $\dfrac1x$, $\dfrac1{x^2}$ এ $x$ এর ঘাত যথাক্রমে $-1$, $-2$। তাই $x+\dfrac1{x^2}$ এ $x$ কে আগে লিখলেই অধঃক্রম পাওয়া যায়।

### $x$ মুক্ত পদ

::: concept যে পদে $x$ নেই
বিস্তৃতির কোনো পদে $x$ পুরোপুরি কাটাকাটি হয়ে গেলে শুধু একটি সংখ্যা পড়ে থাকে। যেমন $6\cdot x^2\cdot\dfrac1{x^2}=6$। $x$ এর মান যা-ই বদলাক ($x\neq0$), এই পদ বদলায় না। যে পদে $x$ এর ঘাত $0$, সেটিই **$x$ মুক্ত পদ** (ধ্রুবক পদ), কারণ $x^0=1$।
:::

::: example উদাহরণ ৬
$\left(x+\dfrac1{x^2}\right)^6$ কে $x$ এর ঘাতের অধঃক্রম অনুসারে চতুর্থ পদ পর্যন্ত বিস্তৃত করো এবং $x$ মুক্ত পদটি শনাক্ত করো।

::: sol
প্রথম পদ $x$, দ্বিতীয় পদ $\dfrac1{x^2}$ এবং $n=6$। দ্বিপদী উপপাদ্য অনুসারে,
$$\begin{aligned}
\left(x+\frac1{x^2}\right)^6&=x^6+\binom61x^5\left(\frac1{x^2}\right)+\binom62x^4\left(\frac1{x^2}\right)^2+\binom63x^3\left(\frac1{x^2}\right)^3+\cdots\\
&=x^6+6\cdot\frac{x^5}{x^2}+\frac{6\cdot5}{1\cdot2}\cdot\frac{x^4}{x^4}+\frac{6\cdot5\cdot4}{1\cdot2\cdot3}\cdot\frac{x^3}{x^6}+\cdots\\
&=x^6+6x^3+15+\frac{20}{x^3}+\cdots
\end{aligned}$$

তৃতীয় পদে $\dfrac{x^4}{x^4}=1$, তাই সেখানে $x$ নেই। $x$ এর ঘাত প্রতি ধাপে $3$ করে কমছে বলে আর কোনো পদে ঘাত $0$ হবে না।

**উত্তর:** $x^6+6x^3+15+\dfrac{20}{x^3}+\cdots$ এবং $x$ মুক্ত পদ $15$
:::
:::

::: fig চিত্র: প্রতি পদে $x$ এর ঘাত $3$ করে কমে, তৃতীয় পদে $0$ হয়
<svg viewBox="0 0 460 170" width="440" class="anim">
<rect x="22" y="70" width="80" height="46" rx="8" class="fillA sA s1"/>
<text x="62" y="98" class="lbl b s1" text-anchor="middle">x<tspan dy="-6" font-size="75%">6</tspan></text>
<text x="62" y="136" class="bn small s1" text-anchor="middle">১ম পদ</text>
<text x="62" y="157" class="bn small  s1" text-anchor="middle">ঘাত 6</text>
<path d="M68 64 Q118 22 166 62" class="arc arrow s2"/>
<text x="118" y="32" class="num tB s2" text-anchor="middle">−3</text>
<rect x="134" y="70" width="80" height="46" rx="8" class="fillA sA s3"/>
<text x="174" y="98" class="lbl b s3" text-anchor="middle"><tspan class="num" font-style="normal">6</tspan>x<tspan dy="-6" font-size="75%">3</tspan></text>
<text x="174" y="136" class="bn small s3" text-anchor="middle">২য় পদ</text>
<text x="174" y="157" class="bn small  s3" text-anchor="middle">ঘাত 3</text>
<path d="M180 64 Q230 22 278 62" class="arc arrow s4"/>
<text x="230" y="32" class="num tB s4" text-anchor="middle">−3</text>
<rect x="246" y="70" width="80" height="46" rx="8" class="fillB sB s5"/>
<text x="286" y="98" class="lbl b s5" text-anchor="middle"><tspan class="num" font-style="normal">15</tspan></text>
<text x="286" y="136" class="bn small s5" text-anchor="middle">৩য় পদ</text>
<text x="286" y="157" class="bn small tB b s5" text-anchor="middle">ঘাত 0</text>
<path d="M292 64 Q342 22 390 62" class="arc arrow s6"/>
<text x="342" y="32" class="num tB s6" text-anchor="middle">−3</text>
<rect x="358" y="70" width="80" height="46" rx="8" class="fillA sA s7"/>
<text x="398" y="98" class="lbl b s7" text-anchor="middle"><tspan class="num" font-style="normal">20</tspan>x<tspan dy="-6" font-size="75%">−3</tspan></text>
<text x="398" y="136" class="bn small s7" text-anchor="middle">৪র্থ পদ</text>
<text x="398" y="157" class="bn small  s7" text-anchor="middle">ঘাত −3</text>
<text x="286" y="14" class="bn small tB b s5" text-anchor="middle">x মুক্ত পদ</text>
</svg>
:::

::: steps ঘাত গুনে $x$ মুক্ত পদ খোঁজা
1. **প্রথম পদের ঘাত:** বিস্তৃতির প্রথম পদে $x$ এর ঘাত কত দেখো।
2. **প্রতি ধাপের পরিবর্তন:** এক পদ থেকে পরের পদে ঘাত কত কমে, তা বের করো। উদাহরণ ৬ এ প্রতি ধাপে একটি $x$ কমে (ঘাত $1$ কমে) এবং একটি $\dfrac1{x^2}$ বাড়ে (ঘাত আরও $2$ কমে); মোট $1+2=3$ কমে।
3. **শূন্যে পৌঁছাও:** ধাপে ধাপে ঘাত কমাও। ঠিক $0$ এলে সেই পদটিই $x$ মুক্ত।
4. **মান লেখো:** ওই পদের সহগ হিসাব করো।
:::

::: example বাড়তি উদাহরণ: $x$ মুক্ত পদ
(ক) $\left(x^3+\dfrac1x\right)^4$ এর $x$ মুক্ত পদ কত?

(খ) $\left(x+\dfrac1{x^2}\right)^5$ এর বিস্তৃতিতে কি $x$ মুক্ত পদ আছে?

::: sol
**(ক)** প্রথম পদ $(x^3)^4=x^{12}$। প্রতি ধাপে ঘাত কমে $3+1=4$। তাই ঘাতগুলো $12,8,4,0,-4$ এবং চতুর্থ পদটি $x$ মুক্ত।
$$\text{চতুর্থ পদ}=\binom43x^3\left(\frac1x\right)^3=4\cdot\frac{x^3}{x^3}=4$$

**(খ)** প্রথম পদ $x^5$ এবং প্রতি ধাপে ঘাত কমে $3$। ঘাতগুলো $5,2,-1,-4,-7,-10$। এর মধ্যে $0$ নেই, তাই $x$ মুক্ত পদও নেই।

**উত্তর:** (ক) $4$; (খ) নেই
:::
:::

::: warn “$x$ মুক্ত পদ” আর “প্রথম পদ” এক নয়
$(2+x)^4$ এর মতো রাশিতে $x$ মুক্ত পদটি প্রথমে থাকে, কিন্তু $\left(x+\dfrac1{x^2}\right)^6$ এ থাকে মাঝখানে। প্রতিবার $x$ এর ঘাত মিলিয়ে দেখো।
:::
