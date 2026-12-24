::: goals
- বীজগণিতীয় ভগ্নাংশ কী, তার লব ও হর কোনটি এবং হর কেন $0$ হতে পারে না — তা বুঝিয়ে বলতে পারবে।
- একটি ভগ্নাংশের যত খুশি সমতুল ভগ্নাংশ লিখতে পারবে।
- লব ও হরকে উৎপাদকে ভেঙে ভগ্নাংশকে লঘিষ্ঠ আকারে আনতে পারবে।
- আলাদা হরের কয়েকটি ভগ্নাংশকে সাধারণ হরবিশিষ্ট করতে পারবে।
- বীজগণিতীয় ভগ্নাংশ যোগ ও বিয়োগ করতে পারবে।
- যোগ-বিয়োগ মেশানো রাশিকে সরল করে সবচেয়ে ছোট রূপে লিখতে পারবে।
:::

## ৬.১ ভগ্নাংশ, সমতুল ভগ্নাংশ ও লঘুকরণ

তুমি আগে থেকেই $\dfrac12$, $\dfrac34$ এর মতো ভগ্নাংশ চেনো। এই অধ্যায়ে সংখ্যার জায়গায় $a$, $b$, $x$ বসবে, কিন্তু নিয়ম বদলাবে না। তাই কোথাও আটকে গেলে অক্ষরের জায়গায় ছোট সংখ্যা ভেবে দেখো, পথ পেয়ে যাবে।

::: tree এক ছবিতে পুরো অধ্যায়
- **বীজগণিতীয় ভগ্নাংশ**
  - **চেনা** — লব, হর, হর $\neq 0$
    - **সমতুল ভগ্নাংশ** — $\dfrac ab=\dfrac{ac}{bc}$
  - **রূপ বদলানো** — মান একই থাকে
    - **লঘুকরণ** — সাধারণ উৎপাদক দিয়ে ভাগ
    - **সাধারণ হর করা** — দরকারি রাশি দিয়ে গুণ
  - **হিসাব করা** — আগে হর সমান, পরে হিসাব
    - **যোগ ও বিয়োগ** — লবের সাথে লব
    - **সরলীকরণ** — শেষে লঘিষ্ঠ আকার
:::

### ভগ্নাংশ: লব ও হর

::: concept আপেল ভাগ করে ভগ্নাংশ বোঝা
একটি আপেল সমান $2$ ভাগে কেটে তার $1$ ভাগ ভাইকে দিলে সে পায় আপেলটির $\dfrac12$ অংশ। নিচের সংখ্যা বলে **মোট কয়টি সমান ভাগ** হলো, আর উপরের সংখ্যা বলে তার **কয়টি ভাগ নেওয়া** হলো।
:::

::: fig চিত্র: একটি আপেল সমান দুই ভাগ করলে প্রতি ভাগ $\dfrac12$ অংশ
<svg viewBox="0 0 460 190" width="420" class="anim">
<path d="M80 62 C62 48 36 58 36 90 C36 120 60 140 80 130 C100 140 124 120 124 90 C124 58 98 48 80 62 Z" class="fillB sB"/>
<path d="M80 62 Q80 46 88 36" class="thick"/>
<path d="M85 44 Q100 26 116 36 Q102 52 85 44 Z" class="fillC sC"/>
<text x="80" y="172" class="bn" text-anchor="middle">সম্পূর্ণ আপেল</text>
<line x1="146" y1="92" x2="200" y2="92" class="arrow s1"/>
<text x="173" y="80" class="bn small s1" text-anchor="middle">সমান ২ ভাগ</text>
<path d="M264 62 C246 48 220 58 220 90 C220 120 244 140 264 130 Z" class="fillB sB s2"/>
<path d="M264 62 Q264 46 272 36" class="thick s2"/>
<path d="M269 44 Q284 26 300 36 Q286 52 269 44 Z" class="fillC sC s2"/>
<text x="285" y="88" class="num tB b s3" text-anchor="middle">1</text>
<line x1="276" y1="94" x2="294" y2="94" class="s3"/>
<text x="285" y="111" class="num tB b s3" text-anchor="middle">2</text>
<path d="M350 62 C368 48 394 58 394 90 C394 120 370 140 350 130 Z" class="fillB sB s2"/>
<text x="415" y="88" class="num tB b s3" text-anchor="middle">1</text>
<line x1="406" y1="94" x2="424" y2="94" class="s3"/>
<text x="415" y="111" class="num tB b s3" text-anchor="middle">2</text>
<text x="322" y="172" class="bn s3" text-anchor="middle">প্রতি ভাগ অর্ধেক</text>
</svg>
:::

একইভাবে একটি বৃত্তকে সমান $4$ ভাগ করে $3$ ভাগ রং করলে রং করা অংশ হয় $\dfrac34$।

::: fig চিত্র: বৃত্তের $4$ ভাগের $3$ ভাগ রং করা, অর্থাৎ $\dfrac34$ অংশ
<svg viewBox="0 0 420 180" width="390" class="anim">
<circle cx="100" cy="90" r="70"/>
<path d="M100 90 L100 20 A70 70 0 0 0 30 90 Z" class="fillA s2"/>
<path d="M100 90 L170 90 A70 70 0 0 0 100 20 Z" class="fillA s3"/>
<path d="M100 90 L30 90 A70 70 0 0 0 100 160 Z" class="fillA s4"/>
<line x1="30" y1="90" x2="170" y2="90" pathLength="1" class="draw s1"/>
<line x1="100" y1="20" x2="100" y2="160" pathLength="1" class="draw s1"/>
<text x="70" y="68" class="num s2" text-anchor="middle">1</text>
<text x="130" y="68" class="num s3" text-anchor="middle">2</text>
<text x="70" y="124" class="num s4" text-anchor="middle">3</text>
<text x="238" y="78" class="num big b tA s5" text-anchor="middle">3</text>
<line x1="222" y1="90" x2="254" y2="90" class="thick s5"/>
<text x="238" y="116" class="num big b tB s5" text-anchor="middle">4</text>
<text x="268" y="76" class="bn tA s5">লব: রং করা ভাগ</text>
<text x="268" y="116" class="bn tB s5">হর: মোট সমান ভাগ</text>
</svg>
:::

$\dfrac12$ ও $\dfrac34$ হলো **পাটিগণিতীয় ভগ্নাংশ** — এদের লব যথাক্রমে $1$ ও $3$, হর যথাক্রমে $2$ ও $4$; সবই সংখ্যা।

### বীজগণিতীয় ভগ্নাংশ

::: concept সংখ্যার জায়গায় অক্ষর
$5$টি চকলেট $4$ জনকে সমান ভাগ করে দিলে প্রত্যেকে পায় $\dfrac54$টি। চকলেট কয়টি তা জানা না থাকলে ধরো $a$টি; তখন প্রত্যেকে পায় $\dfrac a4$টি। মানুষের সংখ্যাও জানা না থাকলে ধরো $b$ জন; তখন প্রত্যেকে পায় $\dfrac ab$টি। অক্ষর এলেও কাজটি সেই একই — ভাগ।
:::

::: formula বীজগণিতীয় ভগ্নাংশ
যে ভগ্নাংশের শুধু লব, বা শুধু হর, বা লব ও হর দুটোই বীজগণিতীয় প্রতীক বা রাশি দিয়ে লেখা, তাকে **বীজগণিতীয় ভগ্নাংশ** বলে।
$$\frac{\text{লব}}{\text{হর}}, \qquad \text{হর} \neq 0$$
:::

::: cards অক্ষর কোথায় আছে?
- **শুধু লবে**
  $\dfrac a4$ — হর একটি সংখ্যা।
- **শুধু হরে**
  $\dfrac5b$ — লব একটি সংখ্যা।
- **লব ও হর দুটোতেই**
  $\dfrac ab,\ \dfrac{a}{5x},\ \dfrac{2a}{a+b}$
- **একাধিক পদের রাশি**
  $\dfrac{x}{x+1},\ \dfrac{2x+1}{x-3}$
:::

::: warn হর কখনো $0$ হতে পারে না
$0$ জনের মধ্যে চকলেট ভাগ করা যায় না; $0$ দিয়ে ভাগ অর্থহীন। তাই যে মানে হর $0$ হয়ে যায়, অক্ষরের সেই মান বাদ দিতে হয়।

| ভগ্নাংশ | হর | শর্ত |
|---|---|---|
| $\dfrac a4$ | $4$ | আলাদা শর্ত লাগে না |
| $\dfrac5b$ ও $\dfrac ab$ | $b$ | $b\neq0$ |
| $\dfrac{a}{5x}$ | $5x$ | $x\neq0$ |
| $\dfrac{2a}{a+b}$ | $a+b$ | $a+b\neq0$ |
| $\dfrac{x}{x+1}$ | $x+1$ | $x\neq-1$ |
| $\dfrac{2x+1}{x-3}$ | $x-3$ | $x\neq3$ |

এই অধ্যায়ের সব অঙ্কে ধরে নেওয়া হয়, কোনো হর $0$ নয়।
:::

::: example নিজে দেখো: লব, হর ও মান
$\dfrac{2x+1}{x-3}$ ভগ্নাংশের লব ও হর কত? $x=5$ হলে ভগ্নাংশটির মান কত?

::: sol
লব $=2x+1$ এবং হর $=x-3$।

$x=5$ বসালে,
$$\begin{aligned}
\frac{2x+1}{x-3} &= \frac{2\times5+1}{5-3} \\
&= \frac{11}{2}
\end{aligned}$$
**উত্তর:** লব $2x+1$, হর $x-3$; মান $\dfrac{11}{2}$
:::
:::

### সমতুল ভগ্নাংশ

::: concept একই পরিমাণ, আলাদা লেখা
দুটি সমান বর্গাকার কেক নাও। প্রথমটি সমান $2$ ভাগ করে $1$ ভাগ নিলে, আর দ্বিতীয়টি সমান $4$ ভাগ করে $2$ ভাগ নিলে। দুবারই তুমি ঠিক সমান কেক পেলে। টুকরোর সংখ্যা দ্বিগুণ হয়েছে, কিন্তু প্রতিটি টুকরো অর্ধেক হয়ে গেছে।
:::

::: fig চিত্র: দুটি সমান বর্গে রং করা অংশ সমান, তাই $\dfrac12=\dfrac24$
<svg viewBox="0 0 400 210" width="370" class="anim">
<rect x="40" y="20" width="120" height="60" class="fillA s1"/>
<rect x="40" y="20" width="120" height="120"/>
<line x1="40" y1="80" x2="160" y2="80"/>
<rect x="240" y="20" width="120" height="60" class="fillA s2"/>
<rect x="240" y="20" width="120" height="120"/>
<line x1="240" y1="80" x2="360" y2="80"/>
<line x1="300" y1="20" x2="300" y2="140" pathLength="1" class="draw hl s3"/>
<text x="100" y="168" class="num b s1" text-anchor="middle">1</text>
<line x1="88" y1="175" x2="112" y2="175" class="s1"/>
<text x="100" y="193" class="num b s1" text-anchor="middle">2</text>
<text x="200" y="182" class="num big b s4" text-anchor="middle">=</text>
<text x="300" y="168" class="num b s4" text-anchor="middle">2</text>
<line x1="288" y1="175" x2="312" y2="175" class="s4"/>
<text x="300" y="193" class="num b s4" text-anchor="middle">4</text>
</svg>
:::

লব ও হরকে একই সংখ্যা দিয়ে গুণ করেও এটি পাওয়া যায়:
$$\frac12=\frac{1\times2}{2\times2}=\frac24, \qquad \frac12=\frac{1\times3}{2\times3}=\frac36, \qquad \frac12=\frac{1\times5}{2\times5}=\frac5{10}$$

::: fig চিত্র: একই দৈর্ঘ্যের ফিতায় $\dfrac12=\dfrac24=\dfrac36=\dfrac5{10}$ — রং করা অংশ সবখানে সমান
<svg viewBox="0 0 440 190" width="410" class="anim">
<rect x="20" y="12" width="180" height="28" class="fillA s1"/>
<rect x="20" y="12" width="360" height="28" class="s1"/>
<line x1="200" y1="12" x2="200" y2="40" class="s1"/>
<text x="410" y="22" class="num b s1" text-anchor="middle">1</text>
<line x1="399" y1="26" x2="421" y2="26" class="s1"/>
<text x="410" y="41" class="num b s1" text-anchor="middle">2</text>
<rect x="20" y="56" width="180" height="28" class="fillA s2"/>
<rect x="20" y="56" width="360" height="28" class="s2"/>
<line x1="110" y1="56" x2="110" y2="84" class="s2"/>
<line x1="200" y1="56" x2="200" y2="84" class="s2"/>
<line x1="290" y1="56" x2="290" y2="84" class="s2"/>
<text x="410" y="66" class="num b s2" text-anchor="middle">2</text>
<line x1="399" y1="70" x2="421" y2="70" class="s2"/>
<text x="410" y="85" class="num b s2" text-anchor="middle">4</text>
<rect x="20" y="100" width="180" height="28" class="fillA s3"/>
<rect x="20" y="100" width="360" height="28" class="s3"/>
<line x1="80" y1="100" x2="80" y2="128" class="s3"/>
<line x1="140" y1="100" x2="140" y2="128" class="s3"/>
<line x1="200" y1="100" x2="200" y2="128" class="s3"/>
<line x1="260" y1="100" x2="260" y2="128" class="s3"/>
<line x1="320" y1="100" x2="320" y2="128" class="s3"/>
<text x="410" y="110" class="num b s3" text-anchor="middle">3</text>
<line x1="399" y1="114" x2="421" y2="114" class="s3"/>
<text x="410" y="129" class="num b s3" text-anchor="middle">6</text>
<rect x="20" y="144" width="180" height="28" class="fillA s4"/>
<rect x="20" y="144" width="360" height="28" class="s4"/>
<line x1="56" y1="144" x2="56" y2="172" class="s4"/>
<line x1="92" y1="144" x2="92" y2="172" class="s4"/>
<line x1="128" y1="144" x2="128" y2="172" class="s4"/>
<line x1="164" y1="144" x2="164" y2="172" class="s4"/>
<line x1="200" y1="144" x2="200" y2="172" class="s4"/>
<line x1="236" y1="144" x2="236" y2="172" class="s4"/>
<line x1="272" y1="144" x2="272" y2="172" class="s4"/>
<line x1="308" y1="144" x2="308" y2="172" class="s4"/>
<line x1="344" y1="144" x2="344" y2="172" class="s4"/>
<text x="410" y="154" class="num b s4" text-anchor="middle">5</text>
<line x1="399" y1="158" x2="421" y2="158" class="s4"/>
<text x="410" y="173" class="num b s4" text-anchor="middle">10</text>
<line x1="200" y1="4" x2="200" y2="182" class="dash hl s5"/>
</svg>
:::

::: formula সমতুল ভগ্নাংশের নিয়ম
যেসব ভগ্নাংশ দেখতে আলাদা কিন্তু মান সমান, তারা পরস্পর **সমতুল**। $b\neq0$ ও $c\neq0$ হলে,
$$\frac ab=\frac{a\times c}{b\times c}=\frac{ac}{bc} \qquad\text{এবং}\qquad \frac{ac}{bc}=\frac{ac\div c}{bc\div c}=\frac ab$$
অর্থাৎ লব ও হর দুটোকেই **$0$ ছাড়া একই রাশি** দিয়ে গুণ বা ভাগ করলে ভগ্নাংশের মান বদলায় না।
:::

**কেন এমন হয়?** $c\neq0$ হলে $\dfrac cc=1$, আর কোনো কিছুকে $1$ দিয়ে গুণ করলে তা একই থাকে। তাই
$$\frac ab=\frac ab\times1=\frac ab\times\frac cc=\frac{ac}{bc}$$

::: warn গুণ-ভাগ চলে, যোগ-বিয়োগ চলে না
লব ও হরে একই সংখ্যা **যোগ** করলে মান বদলে যায়। যেমন $\dfrac12$ এর লব ও হরে $1$ যোগ করলে হয় $\dfrac23$, যা $\dfrac12$ এর সমান নয়।

আবার $c=0$ নেওয়াও চলে না, কারণ তখন হর $0$ হয়ে যায়।
:::

::: example নিজে দেখো: হর মিলিয়ে সমতুল ভগ্নাংশ
$\dfrac{3a}{2b}=\dfrac{?}{8b^2}$ — খালি ঘরে কত বসবে?

::: sol
$2b$ থেকে $8b^2$ পেতে কত দিয়ে গুণ করতে হয়, আগে তা বের করি: $8b^2\div2b=4b$।

তাই লব ও হর দুটোকেই $4b$ দিয়ে গুণ করি:
$$\frac{3a}{2b}=\frac{3a\times4b}{2b\times4b}=\frac{12ab}{8b^2}$$
**উত্তর:** $12ab$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯০)
$\dfrac25$ এবং $\dfrac ax$ এর প্রতিটির তিনটি করে সমতুল ভগ্নাংশ লেখো।

::: sol
**$\dfrac25$ এর ক্ষেত্রে:** লব ও হরকে $2$, $3$ ও $4$ দিয়ে গুণ করি।
$$\frac{2\times2}{5\times2}=\frac4{10}, \qquad \frac{2\times3}{5\times3}=\frac6{15}, \qquad \frac{2\times4}{5\times4}=\frac8{20}$$

**$\dfrac ax$ এর ক্ষেত্রে:** লব ও হরকে $2$, $a$ ও $x$ দিয়ে গুণ করি ($a\neq0$, $x\neq0$)।
$$\frac{a\times2}{x\times2}=\frac{2a}{2x}, \qquad \frac{a\times a}{x\times a}=\frac{a^2}{ax}, \qquad \frac{a\times x}{x\times x}=\frac{ax}{x^2}$$

**উত্তর:** $\dfrac25$ এর সমতুল $\dfrac4{10},\ \dfrac6{15},\ \dfrac8{20}$; এবং $\dfrac ax$ এর সমতুল $\dfrac{2a}{2x},\ \dfrac{a^2}{ax},\ \dfrac{ax}{x^2}$।

(অন্য রাশি দিয়ে গুণ করলে অন্য উত্তর আসবে, সেগুলোও ঠিক। যেমন $\dfrac{10}{25}$ বা $\dfrac{ab}{bx}$, যেখানে $b\neq0$।)
:::
:::

