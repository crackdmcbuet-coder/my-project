## ২.৬ মূলদ ভগ্নাংশ

দুটি পূর্ণসংখ্যাকে লব ও হরে বসালে যেমন মূলদ সংখ্যা হয়, তেমনি দুটি বহুপদীকে লব ও হরে বসালে হয় *মূলদ ভগ্নাংশ*। এই অংশে শিখবে কয়েকটি মূলদ ভগ্নাংশের যোগফলকে কীভাবে ছোট, সরল রূপে আনতে হয়। আগের দুই অংশের চক্রক্রমিক উৎপাদকগুলো এখানে সরাসরি কাজে লাগবে।

### মূলদ ভগ্নাংশ কী

::: concept সংখ্যার ভগ্নাংশ থেকে রাশির ভগ্নাংশ
পূর্ণসংখ্যা $3$ ও $7$ দিয়ে তৈরি $\dfrac{3}{7}$ একটি মূলদ সংখ্যা, কারণ এর হর শূন্য নয়। এবার পূর্ণসংখ্যার জায়গায় বহুপদী বসাও: $\dfrac{x+1}{x-4}$। এটিই মূলদ ভগ্নাংশ। $x=11$ বসালে মান হয় $\dfrac{12}{7}$; কিন্তু $x=4$ বসানো যাবে না, কারণ তখন হর $0$।
:::

::: formula মূলদ ভগ্নাংশ (Rational Fraction)
লব ও হর দুটিই বহুপদী হলে ভগ্নাংশটিকে **মূলদ ভগ্নাংশ** বলে:
$$\frac{P}{Q},\qquad P \text{ ও } Q \text{ বহুপদী},\quad Q\neq 0$$
যেমন, $\dfrac{x}{(x-a)(x-b)}$ এবং $\dfrac{a^2+a+1}{(a-b)(a-c)}$ মূলদ ভগ্নাংশ। প্রথমটির মান আছে যখন $x\neq a,\ x\neq b$; দ্বিতীয়টির মান আছে যখন $a\neq b,\ a\neq c$।
:::

::: compare মূলদ ভগ্নাংশ চেনা
| রাশি | মূলদ ভগ্নাংশ? | কারণ |
|---|---|---|
| $\dfrac{x^2-1}{x+3}$ | হ্যাঁ | লব ও হর দুটিই বহুপদী |
| $\dfrac{5}{x^2+1}$ | হ্যাঁ | ধ্রুবক $5$-ও (শূন্য মাত্রার) বহুপদী |
| $\dfrac{\sqrt{x}+1}{x-2}$ | না | $\sqrt{x}$ থাকায় লব বহুপদী নয় |
:::

পাটিগণিতের ভগ্নাংশের সব নিয়মই এখানে চলে: লব-হরের সাধারণ উৎপাদক কাটা যায়, আর যোগ-বিয়োগ করতে হলে হর সমান করে নিতে হয়।

::: example অতিরিক্ত উদাহরণ: একটি ভগ্নাংশকে লঘিষ্ঠ আকারে আনা
সরল করো: $\dfrac{x^2-5x+6}{x^2-4}$

::: sol
আগে লব ও হরকে উৎপাদকে ভাঙি।
$$\begin{aligned}
\frac{x^2-5x+6}{x^2-4} &= \frac{(x-2)(x-3)}{(x-2)(x+2)} \\
&= \frac{x-3}{x+2} \qquad [x\neq 2,\ x\neq -2]
\end{aligned}$$
**উত্তর:** $\dfrac{x-3}{x+2}$
:::
:::

::: warn
কাটা যায় কেবল **উৎপাদক**, পদ নয়। $\dfrac{x-3}{x+2}$ থেকে $x$ কেটে $\dfrac{-3}{2}$ লেখা ভুল, কারণ এখানে $x$ লব বা হরের উৎপাদক নয়, একটি পদ মাত্র।
:::

::: cards যোগফল সরল করার তিনটি কৌশল
- **চক্রক্রমিক হর**
  হরে $(a-b)(a-c)$ জাতীয় গুণফল: চিহ্ন ঠিক করে সাধারণ হর নাও (উদাহরণ ১৯, ২১)।
- **বর্গের অন্তর**
  লব ও হরে $A^2-B^2$ আকার: আগে প্রতিটি ভগ্নাংশ আলাদাভাবে ছোট করো (উদাহরণ ২০)।
- **ধাপে ধাপে যোগ**
  হরগুলো $x^2+a^2$, $x^4+a^4$ এভাবে বাড়ে: এক প্রান্ত থেকে দুটি করে যোগ করো (উদাহরণ ২২)।
:::

### চক্রক্রমিক হর: চিহ্ন ঠিক করা

::: concept হর তিনটি আসলে একই পরিবারের
$(a-b)(a-c)$, $(b-c)(b-a)$, $(c-a)(c-b)$ — দেখতে ছয়টি আলাদা উৎপাদক, কিন্তু আসলে মাত্র তিনটি। কারণ $5-3$ আর $3-5$ যেমন শুধু চিহ্নে আলাদা, তেমনি $a-c=-(c-a)$। সবগুলোকে $a\to b\to c\to a$ চক্রের দিকে লিখলে কেবল $(a-b)$, $(b-c)$, $(c-a)$ থাকে।
:::

::: fig চিত্র: চক্রের দিকে গেলে $a-b,\ b-c,\ c-a$; উল্টো দিকে গেলে সামনে ঋণ চিহ্ন আসে
<svg viewBox="0 0 400 235" width="380" class="anim">
<path d="M 223.4 43.5 A 80 80 0 0 1 278.5 135.3" class="thick arrow sA s2"/>
<path d="M 254.6 178.5 A 80 80 0 0 1 147.5 180.4" class="thick arrow sB s3"/>
<path d="M 122.1 138.0 A 80 80 0 0 1 174.0 44.4" class="thick arrow sC s4"/>
<circle cx="200.0" cy="40.0" r="17" class="fillA sA s1"/>
<text x="200.0" y="45.0" class="lbl b s1" text-anchor="middle">a</text>
<circle cx="269.3" cy="160.0" r="17" class="fillB sB s2"/>
<text x="269.3" y="165.0" class="lbl b s2" text-anchor="middle">b</text>
<circle cx="130.7" cy="160.0" r="17" class="fillC sC s3"/>
<text x="130.7" y="165.0" class="lbl b s3" text-anchor="middle">c</text>
<text x="284" y="82" class="lbl s2">a − b</text>
<text x="200" y="222" class="lbl s3" text-anchor="middle">b − c</text>
<text x="116" y="82" class="lbl s4" text-anchor="end">c − a</text>
<line x1="190.0" y1="57.3" x2="142.7" y2="139.2" class="dash hl arrow s5"/>
<text x="177" y="118" class="lbl tB s5">a − c</text>
<text x="177" y="138" class="lbl tB s5">= −(c − a)</text>
</svg>
:::

::: formula চক্রক্রমিক হরের চিহ্ন বদল
$$\begin{aligned}
(a-b)(a-c) &= -(a-b)(c-a) \\
(b-c)(b-a) &= -(b-c)(a-b) \\
(c-a)(c-b) &= -(c-a)(b-c)
\end{aligned}$$
এখানে $a,b,c$ পরস্পর অসমান। তিনটি হরের সাধারণ গুণিতক $(a-b)(b-c)(c-a)$।
:::

প্রতিটি হরে সাধারণ হরের একটি করে উৎপাদক কম আছে। প্রথমটিতে নেই $(b-c)$, দ্বিতীয়টিতে $(c-a)$, তৃতীয়টিতে $(a-b)$। যে হরে যেটি নেই, তার লবকে সেটি দিয়ে গুণ করতে হয়। তাই লব তিনটি $A, B, C$ হলে

$$\begin{aligned}
&\frac{A}{(a-b)(a-c)}+\frac{B}{(b-c)(b-a)}+\frac{C}{(c-a)(c-b)} \\[4pt]
&\qquad = \frac{A(b-c)+B(c-a)+C(a-b)}{-(a-b)(b-c)(c-a)} \qquad\cdots\cdots(1)
\end{aligned}$$

::: steps চক্রক্রমিক হরের যোগফল সরল করার ধাপ
1. **চিহ্ন ঠিক করো:** প্রতিটি হরে উৎপাদকগুলোকে $(a-b), (b-c), (c-a)$ রূপে লেখো; যতবার উল্টাও ততবার ঋণ চিহ্ন।
2. **সাধারণ হর নাও:** $(a-b)(b-c)(c-a)$; ধাপ ১-এর ঋণ চিহ্ন যেন হারিয়ে না যায়।
3. **লব গুণ করো:** যে হরে যে উৎপাদকটি নেই, সেটি দিয়ে তার লবকে গুণ করো।
4. **লব ভাঙো:** একই ধরনের পদ একত্র করে চক্রক্রমিক অভেদ বসাও।
5. **কাটো:** লব ও হরের সাধারণ উৎপাদক বাদ দাও।
:::

### লবে যে অভেদগুলো বারবার লাগে

::: formula পাঁচটি দরকারি অভেদ
$$\begin{aligned}
&(b-c)+(c-a)+(a-b) = 0 &&\cdots(\text{i}) \\
&a(b-c)+b(c-a)+c(a-b) = 0 &&\cdots(\text{ii}) \\
&a^2(b-c)+b^2(c-a)+c^2(a-b) = -(a-b)(b-c)(c-a) &&\cdots(\text{iii}) \\
&bc(b-c)+ca(c-a)+ab(a-b) = -(a-b)(b-c)(c-a) &&\cdots(\text{iv}) \\
&a^3(b-c)+b^3(c-a)+c^3(a-b) \\
&\qquad = -(a-b)(b-c)(c-a)(a+b+c) &&\cdots(\text{v})
\end{aligned}$$
:::

**কেন সত্য?** (i)-এ পদগুলো সরাসরি কেটে যায়। (ii)-এর বামপক্ষ $= ab-ca+bc-ab+ca-bc=0$। (iii)-এর জন্য $a$ এর ঘাত অনুযায়ী সাজাও:

$$\begin{aligned}
&a^2(b-c)+b^2(c-a)+c^2(a-b) \\
&= a^2(b-c)+b^2c-ab^2+ac^2-bc^2 \\
&= a^2(b-c)-a(b^2-c^2)+bc(b-c) \\
&= a^2(b-c)-a(b+c)(b-c)+bc(b-c) \\
&= (b-c)\{a^2-a(b+c)+bc\} \\
&= (b-c)(a-b)(a-c) \\
&= -(a-b)(b-c)(c-a)
\end{aligned}$$

এবার (iv)-এর বামপক্ষ বিস্তার করলে (iii)-এর বামপক্ষের পদগুলোই পাওয়া যায়, তাই মানও একই। (iv) ও (v) পাঠ্যবইয়ের উদাহরণ ১৫ ও ১৬-তে প্রমাণ করা আছে (এই বইয়ের ২.৪ অংশ দেখো)।

::: tip ফল মিলিয়ে দেখার ছক

<div style="break-after:avoid">

(1)-এর হরেও ঋণ চিহ্ন, অভেদগুলোর ডানপক্ষেও ঋণ চিহ্ন; তাই দুটি কেটে যায়। লব দেখেই যোগফল অনুমান করা যায়:

</div>

| লব $A$ (বাকি দুটি চক্রক্রমে) | $1$ | $a$ | $a^2$ | $bc$ | $a^3$ |
|---|---|---|---|---|---|
| যোগফল | $0$ | $0$ | $1$ | $1$ | $a+b+c$ |

পরীক্ষায় পুরো কাজ দেখাতে হবে; ছকটি শুধু উত্তর যাচাইয়ের জন্য।
:::

::: example উদাহরণ ১৯
সরল করো: $\dfrac{a}{(a-b)(a-c)}+\dfrac{b}{(b-c)(b-a)}+\dfrac{c}{(c-a)(c-b)}$

::: sol
প্রতিটি হরে একটি করে উৎপাদক উল্টে চক্রের দিকে আনি, ফলে প্রতিটি পদের সামনে ঋণ চিহ্ন আসে।
$$\begin{aligned}
&\text{প্রদত্ত রাশি} \\
&= -\frac{a}{(a-b)(c-a)}-\frac{b}{(b-c)(a-b)}-\frac{c}{(c-a)(b-c)} \\[4pt]
&= \frac{a(b-c)+b(c-a)+c(a-b)}{-(a-b)(b-c)(c-a)} \\[4pt]
&= \frac{ab-ca+bc-ab+ca-bc}{-(a-b)(b-c)(c-a)} \\[4pt]
&= \frac{0}{-(a-b)(b-c)(c-a)} = 0
\end{aligned}$$

**যাচাই:** $a=2,\ b=1,\ c=0$ বসালে $\dfrac{2}{1\cdot 2}+\dfrac{1}{1\cdot(-1)}+\dfrac{0}{(-2)(-1)} = 1-1+0=0$।

**উত্তর:** $0$
:::
:::

::: warn
- দুটি উৎপাদক একসঙ্গে উল্টালে চিহ্ন বদলায় না: $(b-a)(c-b)=(a-b)(b-c)$। একটি উল্টালে তবেই ঋণ চিহ্ন আসে।
- লব $0$ হলে যোগফল $0$, কিন্তু হর $0$ হতে পারে না। তাই $a,b,c$ পরস্পর অসমান — এই শর্ত সব সময় ধরা থাকে।
:::

পরের উদাহরণে হরগুলো আগে থেকেই চক্রের দিকে সাজানো, তাই বাড়তি ঋণ চিহ্ন আসবে না। কিন্তু লব আগে বিস্তার করে $a^2$, $2a$ ও ধ্রুবকের দলে ভাগ করতে হবে।

::: example উদাহরণ ২১
সরল করো: $\dfrac{(ax+1)^2}{(x-y)(z-x)}+\dfrac{(ay+1)^2}{(x-y)(y-z)}+\dfrac{(az+1)^2}{(y-z)(z-x)}$

::: sol
সাধারণ হর $(x-y)(y-z)(z-x)$। প্রথম হরে $(y-z)$, দ্বিতীয়টিতে $(z-x)$, তৃতীয়টিতে $(x-y)$ নেই। তাই
$$\text{প্রদত্ত রাশি}=\frac{(ax+1)^2(y-z)+(ay+1)^2(z-x)+(az+1)^2(x-y)}{(x-y)(y-z)(z-x)}$$

এখন লবটি সরল করি:
$$\begin{aligned}
\text{লব} &= (a^2x^2+2ax+1)(y-z)+(a^2y^2+2ay+1)(z-x) \\
&\quad +(a^2z^2+2az+1)(x-y) \\[4pt]
&= a^2\{x^2(y-z)+y^2(z-x)+z^2(x-y)\} \\
&\quad +2a\{x(y-z)+y(z-x)+z(x-y)\} \\
&\quad +\{(y-z)+(z-x)+(x-y)\}
\end{aligned}$$

অভেদ (iii), (ii) ও (i)-এ $a,b,c$ এর জায়গায় $x,y,z$ বসালে তিনটি বন্ধনীর মান যথাক্রমে $-(x-y)(y-z)(z-x)$, $0$ ও $0$। সুতরাং
$$\begin{aligned}
\text{লব} &= -a^2(x-y)(y-z)(z-x)+2a\cdot 0+0 \\
&= -a^2(x-y)(y-z)(z-x)
\end{aligned}$$
$$\therefore\ \text{প্রদত্ত রাশি}=\frac{-a^2(x-y)(y-z)(z-x)}{(x-y)(y-z)(z-x)}=-a^2$$
**উত্তর:** $-a^2$
:::
:::

### বর্গের অন্তর: আগে কাটো, পরে যোগ করো

তিনটি ভিন্ন হর দেখেই সাধারণ হর নিতে যেয়ো না। লব ও হরে $A^2-B^2=(A+B)(A-B)$ খাটালে প্রতিটি ভগ্নাংশ ছোট হয়ে একই হরে চলে আসে।

::: example উদাহরণ ২০
সরল করো: $\dfrac{a^2-(b-c)^2}{(a+c)^2-b^2}+\dfrac{b^2-(c-a)^2}{(a+b)^2-c^2}+\dfrac{c^2-(a-b)^2}{(b+c)^2-a^2}$

::: sol
প্রতিটি ভগ্নাংশ আলাদা করে সরল করি।
$$\begin{aligned}
\text{প্রথম ভগ্নাংশ} &= \frac{\{a+(b-c)\}\{a-(b-c)\}}{\{(a+c)+b\}\{(a+c)-b\}} \\[4pt]
&= \frac{(a+b-c)(a-b+c)}{(a+b+c)(a-b+c)} = \frac{a+b-c}{a+b+c}
\end{aligned}$$
$$\begin{aligned}
\text{দ্বিতীয় ভগ্নাংশ} &= \frac{\{b+(c-a)\}\{b-(c-a)\}}{\{(a+b)+c\}\{(a+b)-c\}} \\[4pt]
&= \frac{(b+c-a)(a+b-c)}{(a+b+c)(a+b-c)} = \frac{b+c-a}{a+b+c}
\end{aligned}$$
$$\begin{aligned}
\text{তৃতীয় ভগ্নাংশ} &= \frac{\{c+(a-b)\}\{c-(a-b)\}}{\{(b+c)+a\}\{(b+c)-a\}} \\[4pt]
&= \frac{(c+a-b)(b+c-a)}{(a+b+c)(b+c-a)} = \frac{c+a-b}{a+b+c}
\end{aligned}$$

এখন তিনটির হর একই:
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{(a+b-c)+(b+c-a)+(c+a-b)}{a+b+c} \\[4pt]
&= \frac{a+b+c}{a+b+c} = 1
\end{aligned}$$
(এখানে কোনো হর শূন্য নয়, অর্থাৎ $a+b+c$, $a+b-c$, $b+c-a$, $c+a-b$ কোনোটিই $0$ নয়।)

**উত্তর:** $1$
:::
:::

::: warn
$a^2-(b-c)^2$ ভাঙার সময় ভেতরের বন্ধনী রেখে লেখো: $a-(b-c)=a-b+c$। বন্ধনী বাদ দিয়ে $a-b-c$ লেখা এই ধরনের অঙ্কের সবচেয়ে প্রচলিত ভুল।
:::

### ডান দিক থেকে ধাপে ধাপে যোগ

::: concept কেন ডান দিক থেকে?
$(P+Q)(P-Q)=P^2-Q^2$, তাই $P+Q$ আর $P^2-Q^2$ হরের দুটি ভগ্নাংশ যোগ করা সহজ: সাধারণ হর $P^2-Q^2$ নিজেই। উদাহরণ ২২-এ একমাত্র শেষ হরটি বিয়োগের আকারে, $a^8-x^8=(a^4+x^4)(a^4-x^4)$, আর তার আগের হরটি ঠিক $x^4+a^4$। তাই শেষ দুটি থেকে শুরু করলে প্রতিবার একটি উৎপাদক কেটে যায় এবং পরের ধাপের জন্য আবার বিয়োগের হর তৈরি হয়।
:::

::: formula ধাপে ধাপে যোগের মূল সূত্র
$$\frac{1}{P+Q}+\frac{2Q}{P^2-Q^2}=\frac{(P-Q)+2Q}{(P+Q)(P-Q)}=\frac{P+Q}{(P+Q)(P-Q)}=\frac{1}{P-Q}$$
যেখানে $P\neq Q$ এবং $P\neq -Q$। উদাহরণ ২২-এর প্রতিটি ধাপ এই সূত্রেরই রূপ: ধাপ ১-এ $P=a^4,\ Q=x^4$ (দুই পাশে $4x^3$ গুণ), ধাপ ২-এ $P=a^2,\ Q=x^2$ (দুই পাশে $2x$ গুণ), ধাপ ৩-এ $P=a,\ Q=x$।
:::

::: fig চিত্র: চারটি ভগ্নাংশ ডান দিক থেকে জোড়া লেগে শেষে একটি হয়
<svg viewBox="0 0 560 330" width="530" class="anim">
<rect x="20" y="10" width="100" height="54" rx="6" class="fillA sA"/>
<text x="70" y="31" class="num" text-anchor="middle">1</text>
<line x1="36" y1="38" x2="104" y2="38" class="thin"/>
<text x="70" y="55" class="num" text-anchor="middle">x + a</text>
<rect x="160" y="10" width="100" height="54" rx="6" class="fillA sA"/>
<text x="210" y="31" class="num" text-anchor="middle">2x</text>
<line x1="176" y1="38" x2="244" y2="38" class="thin"/>
<text x="210" y="55" class="num" text-anchor="middle">x² + a²</text>
<rect x="300" y="10" width="100" height="54" rx="6" class="fillA sA"/>
<text x="350" y="31" class="num" text-anchor="middle">4x³</text>
<line x1="316" y1="38" x2="384" y2="38" class="thin"/>
<text x="350" y="55" class="num" text-anchor="middle">x⁴ + a⁴</text>
<rect x="440" y="10" width="100" height="54" rx="6" class="fillB sB"/>
<text x="490" y="31" class="num" text-anchor="middle">8x⁷</text>
<line x1="456" y1="38" x2="524" y2="38" class="thin"/>
<text x="490" y="55" class="num" text-anchor="middle">a⁸ − x⁸</text>
<text x="140" y="42" class="num b" text-anchor="middle">+</text>
<text x="280" y="42" class="num b" text-anchor="middle">+</text>
<text x="420" y="42" class="num b" text-anchor="middle">+</text>
<line x1="350" y1="64" x2="404" y2="94" class="arrow s1"/>
<line x1="490" y1="64" x2="436" y2="94" class="arrow s1"/>
<rect x="370" y="96" width="100" height="54" rx="6" class="fillB sB s2"/>
<text x="420" y="117" class="num s2" text-anchor="middle">4x³</text>
<line x1="386" y1="124" x2="454" y2="124" class="thin s2"/>
<text x="420" y="141" class="num s2" text-anchor="middle">a⁴ − x⁴</text>
<line x1="210" y1="64" x2="295" y2="180" class="arrow s3"/>
<line x1="420" y1="150" x2="335" y2="180" class="arrow s3"/>
<rect x="265" y="182" width="100" height="54" rx="6" class="fillB sB s4"/>
<text x="315" y="203" class="num s4" text-anchor="middle">2x</text>
<line x1="281" y1="210" x2="349" y2="210" class="thin s4"/>
<text x="315" y="227" class="num s4" text-anchor="middle">a² − x²</text>
<line x1="70" y1="64" x2="175" y2="266" class="arrow s5"/>
<line x1="315" y1="236" x2="220" y2="266" class="arrow s5"/>
<rect x="146" y="268" width="100" height="54" rx="6" class="fillC sC s6"/>
<text x="196" y="289" class="num s6" text-anchor="middle">1</text>
<line x1="162" y1="296" x2="230" y2="296" class="thin s6"/>
<text x="196" y="313" class="num s6" text-anchor="middle">a − x</text>
<text x="530" y="128" class="bn s2" text-anchor="end">ধাপ ১</text>
<text x="425" y="214" class="bn s4" text-anchor="end">ধাপ ২</text>
<text x="306" y="300" class="bn s6" text-anchor="end">ধাপ ৩</text>
</svg>
:::

::: example উদাহরণ ২২
সরল করো: $\dfrac{1}{x+a}+\dfrac{2x}{x^2+a^2}+\dfrac{4x^3}{x^4+a^4}+\dfrac{8x^7}{a^8-x^8}$

::: sol

<div style="break-after:avoid">

**ধাপ ১: তৃতীয় ও চতুর্থ পদের যোগফল**

</div>

$$\begin{aligned}
\frac{4x^3}{x^4+a^4}+\frac{8x^7}{a^8-x^8}
&= \frac{4x^3}{a^4+x^4}+\frac{8x^7}{(a^4+x^4)(a^4-x^4)} \\[4pt]
&= \frac{4x^3(a^4-x^4)+8x^7}{(a^4+x^4)(a^4-x^4)} \\[4pt]
&= \frac{4x^3(a^4-x^4+2x^4)}{(a^4+x^4)(a^4-x^4)} \\[4pt]
&= \frac{4x^3(a^4+x^4)}{(a^4+x^4)(a^4-x^4)} = \frac{4x^3}{a^4-x^4}
\end{aligned}$$

<div style="break-after:avoid">

**ধাপ ২: এর সঙ্গে দ্বিতীয় পদ যোগ**

</div>

$$\begin{aligned}
\frac{2x}{x^2+a^2}+\frac{4x^3}{a^4-x^4}
&= \frac{2x(a^2-x^2)+4x^3}{(a^2+x^2)(a^2-x^2)} \\[4pt]
&= \frac{2x(a^2-x^2+2x^2)}{(a^2+x^2)(a^2-x^2)} \\[4pt]
&= \frac{2x(a^2+x^2)}{(a^2+x^2)(a^2-x^2)} = \frac{2x}{a^2-x^2}
\end{aligned}$$

<div style="break-after:avoid">

**ধাপ ৩: এর সঙ্গে প্রথম পদ যোগ**

</div>

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{1}{x+a}+\frac{2x}{a^2-x^2} \\[4pt]
&= \frac{(a-x)+2x}{(a+x)(a-x)} \\[4pt]
&= \frac{a+x}{(a+x)(a-x)} = \frac{1}{a-x}
\end{aligned}$$

**যাচাই:** $a=2,\ x=1$ বসালে $\dfrac13+\dfrac25+\dfrac4{17}+\dfrac8{255}=\dfrac{85+102+60+8}{255}=1$ এবং $\dfrac{1}{a-x}=1$।

**উত্তর:** $\dfrac{1}{a-x}$
:::
:::

::: tip
শেষ হরটি $x^8-a^8$ আকারে দেওয়া থাকলে আগে $\dfrac{8x^7}{x^8-a^8}=-\dfrac{8x^7}{a^8-x^8}$ লিখে চিহ্ন মিলিয়ে নাও। চিহ্ন না মিললে উৎপাদক কাটবে না।
:::

### পাঠ্যবইয়ের কাজ

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫৫)
সরল করো:

(ক) $\dfrac{b+c}{(a-b)(a-c)}+\dfrac{c+a}{(b-c)(b-a)}+\dfrac{a+b}{(c-a)(c-b)}$

(খ) $\dfrac{a^3-1}{(a-b)(a-c)}+\dfrac{b^3-1}{(b-c)(b-a)}+\dfrac{c^3-1}{(c-a)(c-b)}$

(গ) $\dfrac{bc(a+d)}{(a-b)(a-c)}+\dfrac{ca(b+d)}{(b-c)(b-a)}+\dfrac{ab(c+d)}{(c-a)(c-b)}$

(ঘ) $\dfrac{a^3+a^2+1}{(a-b)(a-c)}+\dfrac{b^3+b^2+1}{(b-c)(b-a)}+\dfrac{c^3+c^2+1}{(c-a)(c-b)}$

(ঙ) $\dfrac{a^2+bc}{(a-b)(a-c)}+\dfrac{b^2+ca}{(b-c)(b-a)}+\dfrac{c^2+ab}{(c-a)(c-b)}$

::: sol
পাঁচটিতেই হর এক। চিহ্ন ঠিক করে $(a-b)(a-c)=-(a-b)(c-a)$, $(b-c)(b-a)=-(b-c)(a-b)$, $(c-a)(c-b)=-(c-a)(b-c)$ লিখলে সাধারণ হর হয় $-(a-b)(b-c)(c-a)$। প্রথম, দ্বিতীয় ও তৃতীয় লবকে যথাক্রমে $(b-c)$, $(c-a)$, $(a-b)$ দিয়ে গুণ করতে হয়। নিচে (i)–(v) বলতে উপরের পাঁচটি অভেদ।

<div style="break-after:avoid">

**(ক)**

</div>

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{(b+c)(b-c)+(c+a)(c-a)+(a+b)(a-b)}{-(a-b)(b-c)(c-a)} \\[4pt]
&= \frac{b^2-c^2+c^2-a^2+a^2-b^2}{-(a-b)(b-c)(c-a)} \\[4pt]
&= \frac{0}{-(a-b)(b-c)(c-a)} = 0
\end{aligned}$$
**উত্তর:** $0$

<div style="break-after:avoid">

**(খ)**

</div>

$$\begin{aligned}
\text{লব} &= (a^3-1)(b-c)+(b^3-1)(c-a)+(c^3-1)(a-b) \\
&= \{a^3(b-c)+b^3(c-a)+c^3(a-b)\} \\
&\quad -\{(b-c)+(c-a)+(a-b)\} \\
&= -(a-b)(b-c)(c-a)(a+b+c)-0 \qquad [\text{(v) ও (i)}]
\end{aligned}$$
$$\therefore\ \text{প্রদত্ত রাশি}=\frac{-(a-b)(b-c)(c-a)(a+b+c)}{-(a-b)(b-c)(c-a)}=a+b+c$$
**উত্তর:** $a+b+c$

**(গ)** এখানে $bc(a+d)=abc+bcd$, $ca(b+d)=abc+cad$, $ab(c+d)=abc+abd$।
$$\begin{aligned}
\text{লব} &= (abc+bcd)(b-c)+(abc+cad)(c-a)+(abc+abd)(a-b) \\
&= abc\{(b-c)+(c-a)+(a-b)\} \\
&\quad +d\{bc(b-c)+ca(c-a)+ab(a-b)\} \\
&= abc\cdot 0-d(a-b)(b-c)(c-a) \qquad [\text{(i) ও (iv)}] \\
&= -d(a-b)(b-c)(c-a)
\end{aligned}$$
$$\therefore\ \text{প্রদত্ত রাশি}=\frac{-d(a-b)(b-c)(c-a)}{-(a-b)(b-c)(c-a)}=d$$
**উত্তর:** $d$

<div style="break-after:avoid">

**(ঘ)**

</div>

$$\begin{aligned}
\text{লব} &= (a^3+a^2+1)(b-c)+(b^3+b^2+1)(c-a) \\
&\quad +(c^3+c^2+1)(a-b) \\
&= \{a^3(b-c)+b^3(c-a)+c^3(a-b)\} \\
&\quad +\{a^2(b-c)+b^2(c-a)+c^2(a-b)\} \\
&\quad +\{(b-c)+(c-a)+(a-b)\} \\
&= -(a-b)(b-c)(c-a)(a+b+c) \\
&\quad -(a-b)(b-c)(c-a)+0 \qquad [\text{(v), (iii) ও (i)}] \\
&= -(a-b)(b-c)(c-a)(a+b+c+1)
\end{aligned}$$
$$\therefore\ \text{প্রদত্ত রাশি}=\frac{-(a-b)(b-c)(c-a)(a+b+c+1)}{-(a-b)(b-c)(c-a)}=a+b+c+1$$
**উত্তর:** $a+b+c+1$

<div style="break-after:avoid">

**(ঙ)**

</div>

$$\begin{aligned}
\text{লব} &= (a^2+bc)(b-c)+(b^2+ca)(c-a)+(c^2+ab)(a-b) \\
&= \{a^2(b-c)+b^2(c-a)+c^2(a-b)\} \\
&\quad +\{bc(b-c)+ca(c-a)+ab(a-b)\} \\
&= -(a-b)(b-c)(c-a)-(a-b)(b-c)(c-a) \qquad [\text{(iii) ও (iv)}] \\
&= -2(a-b)(b-c)(c-a)
\end{aligned}$$
$$\therefore\ \text{প্রদত্ত রাশি}=\frac{-2(a-b)(b-c)(c-a)}{-(a-b)(b-c)(c-a)}=2$$
**উত্তর:** $2$
:::
:::
