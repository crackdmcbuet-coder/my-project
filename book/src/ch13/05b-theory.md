### প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার ঘনের সমষ্টি

ঘনের সমষ্টি কয়েকটি ছোট ক্ষেত্রে হিসাব করে দেখো:

| $n$ | $1^3+2^3+\cdots+n^3$ | $1+2+\cdots+n$ | $(1+2+\cdots+n)^2$ |
|---|---|---|---|
| $1$ | $1$ | $1$ | $1$ |
| $2$ | $1+8=9$ | $3$ | $9$ |
| $3$ | $9+27=36$ | $6$ | $36$ |
| $4$ | $36+64=100$ | $10$ | $100$ |

প্রতিবারই ঘনের সমষ্টি একটি পূর্ণবর্গ সংখ্যা, আর সেটি সাধারণ সমষ্টির বর্গ। এটি যে সব $n$ এর জন্যই সত্য, তা এবার প্রমাণ করি।

::: formula ঘনের সমষ্টির সূত্র
$n$ যেকোনো স্বাভাবিক সংখ্যা হলে,
$$1^3+2^3+3^3+\cdots+n^3=\left\{\frac{n(n+1)}{2}\right\}^2$$
:::

#### প্রমাণ

ধরি, $S_n=1^3+2^3+3^3+\cdots+n^3$। এবারের অভেদ:

$$\begin{aligned}
(r+1)^2-(r-1)^2 &= (r^2+2r+1)-(r^2-2r+1) \\
&= 4r
\end{aligned}$$

ডানপক্ষে $r^3$ দরকার, তাই উভয়পক্ষকে $r^2$ দ্বারা গুণ করি:

$$(r+1)^2r^2-r^2(r-1)^2=4r^3$$

$r=1,2,3,\ldots,n$ পর্যায়ক্রমে বসিয়ে পাই,

$$\begin{aligned}
2^2\cdot1^2-1^2\cdot0^2 &= 4\cdot1^3 \\
3^2\cdot2^2-2^2\cdot1^2 &= 4\cdot2^3 \\
4^2\cdot3^2-3^2\cdot2^2 &= 4\cdot3^3 \\
&\ \,\vdots \\
(n+1)^2n^2-n^2(n-1)^2 &= 4n^3
\end{aligned}$$

প্রতি সারির প্রথম পদ পরের সারির দ্বিতীয় পদের সাথে কাটা যায়: $2^2\cdot1^2$ এর সাথে $2^2\cdot1^2$, $3^2\cdot2^2$ এর সাথে $3^2\cdot2^2$, এভাবে। যোগ করলে থাকে,

$$\begin{aligned}
(n+1)^2n^2-1^2\cdot0^2 &= 4(1^3+2^3+3^3+\cdots+n^3) \\
\text{বা, } (n+1)^2n^2 &= 4S_n \\
\text{বা, } S_n &= \frac{n^2(n+1)^2}{4} \\[5pt]
\therefore\ S_n &= \left\{\frac{n(n+1)}{2}\right\}^2
\end{aligned}$$

**(প্রমাণিত)**

::: tip
$r^2$ দিয়ে গুণ করা কেন? গুণ করার পর প্রতিটি সারি হয় $\{r(r+1)\}^2-\{(r-1)r\}^2$, অর্থাৎ পরপর দুটি মানের বিয়োগফল। গুণ না করলে ডানপক্ষে $r^3$ আসত না।
:::

::: formula বিশেষ দ্রষ্টব্য: ঘনের সমষ্টি = সমষ্টির বর্গ
$1+2+3+\cdots+n=\dfrac{n(n+1)}{2}$ বলে ঘনের সূত্রটি এভাবেও লেখা যায়:
$$1^3+2^3+3^3+\cdots+n^3=(1+2+3+\cdots+n)^2$$
:::

ছবিতে দেখো। $1+2+3+4=10$ বাহুর একটি বর্গকে L-আকৃতির স্তরে ভাগ করা হয়েছে। প্রতিটি স্তরে ঘরের সংখ্যা ঠিক একটি ঘন।

$r$ তম স্তরের বাইরের বাহু $\dfrac{r(r+1)}{2}$ এবং ভিতরের বাহু $\dfrac{(r-1)r}{2}$। তাই স্তরটিতে ঘর আছে

$$\frac{r^2(r+1)^2}{4}-\frac{r^2(r-1)^2}{4}=\frac{r^2\cdot4r}{4}=r^3 \text{ টি}$$

::: fig চিত্র: $1^3+2^3+3^3+4^3=(1+2+3+4)^2$
<svg viewBox="0 0 500 300" width="480" class="anim">
<path d="M184 40H280V280H40V184H184Z" class="fillD sD s7"/>
<path d="M64 184V280M184 64H280M88 184V280M184 88H280M112 184V280M184 112H280M136 184V280M184 136H280M160 184V280M184 160H280M184 184V280M184 184H280M208 40V280M40 208H280M232 40V280M40 232H280M256 40V280M40 256H280" class="thin sD s7" opacity="0.45"/>
<path d="M112 40H184V184H40V112H112Z" class="fillC sC s5"/>
<path d="M64 112V184M112 64H184M88 112V184M112 88H184M112 112V184M112 112H184M136 40V184M40 136H184M160 40V184M40 160H184" class="thin sC s5" opacity="0.45"/>
<path d="M64 40H112V112H40V64H64Z" class="fillB sB s3"/>
<path d="M64 64V112M64 64H112M88 40V112M40 88H112" class="thin sB s3" opacity="0.45"/>
<path d="M40 40H64V64H40V40H40Z" class="fillA sA s1"/>
<text x="52.0" y="57.0" class="num b tA s1" text-anchor="middle">1³</text>
<text x="52.0" y="32" class="num s1" text-anchor="middle">1</text><text x="28" y="57.0" class="num s1" text-anchor="middle">1</text>
<rect x="312" y="44" width="176" height="34" rx="6" class="fillA sA s2"/><text x="400" y="66" class="num s2" text-anchor="middle">1² = 1 = 1³</text>
<rect x="73.0" y="76.0" width="30" height="24" rx="5" class="fillW sB s3"/>
<text x="88.0" y="93.0" class="num b tB s3" text-anchor="middle">2³</text>
<text x="88.0" y="32" class="num s3" text-anchor="middle">2</text><text x="28" y="93.0" class="num s3" text-anchor="middle">2</text>
<rect x="312" y="86" width="176" height="34" rx="6" class="fillB sB s4"/><text x="400" y="108" class="num s4" text-anchor="middle">3² − 1² = 8 = 2³</text>
<rect x="133.0" y="136.0" width="30" height="24" rx="5" class="fillW sC s5"/>
<text x="148.0" y="153.0" class="num b tC s5" text-anchor="middle">3³</text>
<text x="148.0" y="32" class="num s5" text-anchor="middle">3</text><text x="28" y="153.0" class="num s5" text-anchor="middle">3</text>
<rect x="312" y="128" width="176" height="34" rx="6" class="fillC sC s6"/><text x="400" y="150" class="num s6" text-anchor="middle">6² − 3² = 27 = 3³</text>
<rect x="217.0" y="220.0" width="30" height="24" rx="5" class="fillW sD s7"/>
<text x="232.0" y="237.0" class="num b tD s7" text-anchor="middle">4³</text>
<text x="232.0" y="32" class="num s7" text-anchor="middle">4</text><text x="28" y="237.0" class="num s7" text-anchor="middle">4</text>
<rect x="312" y="170" width="176" height="34" rx="6" class="fillD sD s8"/><text x="400" y="192" class="num s8" text-anchor="middle">10² − 6² = 64 = 4³</text>
<text x="400" y="238" class="num b s9" text-anchor="middle">1³+2³+3³+4³ = 100</text><text x="400" y="262" class="num b s9" text-anchor="middle">(1+2+3+4)² = 10² = 100</text>
<rect x="40" y="40" width="240" height="240" class="thick s9"/></svg>
:::


::: example অতিরিক্ত উদাহরণ ৯: ঘনের সমষ্টি
(ক) $1^3+2^3+3^3+\cdots+15^3$ এবং (খ) $6^3+7^3+8^3+\cdots+15^3$ এর মান নির্ণয় করো।

::: sol
**(ক)** এখানে $n=15$।

$$\begin{aligned}
S_{15} &= \left\{\frac{15(15+1)}{2}\right\}^2 \\[5pt]
&= \left(\frac{15\times16}{2}\right)^2 \\[5pt]
&= 120^2 \\
&= 14400
\end{aligned}$$

**(খ)** ধারাটি $6^3$ থেকে শুরু, তাই প্রথম $5$টি পদ বাদ দিই।

$$\begin{aligned}
6^3+7^3+\cdots+15^3 &= S_{15}-S_5 \\
&= 120^2-\left(\frac{5\times6}{2}\right)^2 \\[5pt]
&= 14400-15^2 \\
&= 14400-225 \\
&= 14175
\end{aligned}$$

**উত্তর:** (ক) $14400$; (খ) $14175$
:::
:::

::: example অতিরিক্ত উদাহরণ ১০: সমষ্টি জানা, পদসংখ্যা অজানা
$1^3+2^3+3^3+\cdots+n^3=2025$ হলে, $n$ এর মান এবং $1+2+3+\cdots+n$ এর মান নির্ণয় করো।

::: sol
সূত্র অনুসারে,

$$\begin{aligned}
\left\{\frac{n(n+1)}{2}\right\}^2 &= 2025=45^2 \\[5pt]
\text{বা, } \frac{n(n+1)}{2} &= 45 && [n>0 \text{ বলে ধনাত্মক মান}] \\[5pt]
\text{বা, } n^2+n &= 90 \\
\text{বা, } n^2+n-90 &= 0 \\
\text{বা, } n^2+10n-9n-90 &= 0 \\
\text{বা, } n(n+10)-9(n+10) &= 0 \\
\text{বা, } (n+10)(n-9) &= 0
\end{aligned}$$

$\therefore n=9$ অথবা $n=-10$। পদসংখ্যা ঋণাত্মক হতে পারে না, তাই $n=9$।

আর $1+2+3+\cdots+n=\dfrac{n(n+1)}{2}=45$।

**উত্তর:** $n=9$ এবং সমষ্টি $45$
:::
:::

### তিনটি সূত্র একসাথে

::: formula প্রয়োজনীয় সূত্র
১. $\;1+2+3+\cdots+n=\dfrac{n(n+1)}{2}$

২. $\;1^2+2^2+3^2+\cdots+n^2=\dfrac{n(n+1)(2n+1)}{6}$

৩. $\;1^3+2^3+3^3+\cdots+n^3=\left\{\dfrac{n(n+1)}{2}\right\}^2$
:::

::: warn
- $1^2+2^2+\cdots+n^2$ আর $(1+2+\cdots+n)^2$ এক নয়। $n=3$ হলে প্রথমটি $14$, দ্বিতীয়টি $36$। সমষ্টির বর্গ পাওয়া যায় **ঘনের** ধারা থেকে, বর্গের ধারা থেকে নয়।
- সূত্রে $n$ হলো **পদসংখ্যা**। $2^2+4^2+\cdots+20^2$ ধারায় শেষ সংখ্যা $20$, কিন্তু পদসংখ্যা $10$।
:::

::: compare তিন ধারার তুলনা
| বৈশিষ্ট্য | সাধারণ | বর্গ | ঘন |
|---|---|---|---|
| $r$ তম পদ | $r$ | $r^2$ | $r^3$ |
| কাটাকাটির অভেদ | ${r^2-(r-1)^2}={2r-1}$ | ${r^3-(r-1)^3}={3r^2-3r+1}$ | ${r^2(r+1)^2-r^2(r-1)^2}={4r^3}$ |
| $n=3$ হলে | $\dfrac{3\cdot4}{2}=6$ | $\dfrac{3\cdot4\cdot7}{6}=14$ | $6^2=36$ |
| $n=10$ হলে | $55$ | $385$ | $3025$ |
:::

সাধারণ সমষ্টির সূত্রটি আগে ধারাটি উল্টো করে যোগ করে পাওয়া গেছে; ছকের প্রথম অভেদটি দিয়েও একই ফল আসে: $n^2=2S_n-n$, তাই $S_n=\dfrac{n(n+1)}{2}$।

::: tip
বর্গের সমষ্টিকে সাধারণ সমষ্টি দিয়ে ভাগ করলে সহজ একটি ফল আসে:
$$\frac{1^2+2^2+\cdots+n^2}{1+2+\cdots+n}=\frac{n(n+1)(2n+1)}{6}\times\frac{2}{n(n+1)}=\frac{2n+1}{3}$$
যেমন $n=10$ হলে ভাগফল $\dfrac{21}{3}=7$; মিলিয়ে দেখো, $385\div55=7$।
:::

::: steps অন্য ধারাকে এই তিন সূত্রে আনার উপায়
1. **$r$ তম পদ লেখো:** যেমন জোড় সংখ্যার জন্য $2r$, বিজোড় সংখ্যার জন্য $2r-1$।
2. **বিস্তার করো:** পদটিকে $r^2$, $r$ ও ধ্রুবকের যোগফল বা বিয়োগফল হিসেবে সাজাও।
3. **আলাদা করে যোগ করো:** প্রতিটি অংশে উপযুক্ত সূত্র বসাও; ধ্রুবক $c$ এর $n$ বার যোগফল $cn$।
4. **সরল করে যাচাই করো:** $n=1$ ও $n=2$ বসিয়ে সরাসরি যোগের সাথে মেলাও।
:::

::: example অতিরিক্ত উদাহরণ ১১: $r$ তম পদ ভেঙে সমষ্টি
$1\cdot2+2\cdot3+3\cdot4+\cdots+n(n+1)$ ধারাটির সমষ্টি নির্ণয় করো।

::: sol
ধারাটির $r$ তম পদ $=r(r+1)=r^2+r$। তাই প্রতিটি পদকে বর্গ ও সাধারণ অংশে ভাগ করি।

$$\begin{aligned}
\text{সমষ্টি} &= (1^2+2^2+\cdots+n^2)+(1+2+\cdots+n) \\
&= \frac{n(n+1)(2n+1)}{6}+\frac{n(n+1)}{2} \\[5pt]
&= \frac{n(n+1)}{6}\{(2n+1)+3\} \\[5pt]
&= \frac{n(n+1)(2n+4)}{6} \\[5pt]
&= \frac{2n(n+1)(n+2)}{6} \\[5pt]
&= \frac{n(n+1)(n+2)}{3}
\end{aligned}$$

**যাচাই:** $n=3$ হলে সরাসরি $2+6+12=20$; সূত্রে $\dfrac{3\cdot4\cdot5}{3}=20$।

**উত্তর:** $\dfrac{n(n+1)(n+2)}{3}$
:::
:::

### পাঠ্যবইয়ের কাজ

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৫৯)
(ক) প্রথম $n$ সংখ্যক স্বাভাবিক জোড় সংখ্যার সমষ্টি নির্ণয় করো।

(খ) প্রথম $n$ সংখ্যক স্বাভাবিক বিজোড় সংখ্যার বর্গের সমষ্টি নির্ণয় করো।

::: sol
**(ক)** জোড় সংখ্যাগুলো $2,4,6,\ldots$; $r$ তম জোড় সংখ্যা $2r$, তাই $n$ তমটি $2n$।

$$\begin{aligned}
2+4+6+\cdots+2n &= 2(1+2+3+\cdots+n) \\
&= 2\times\frac{n(n+1)}{2} \\[5pt]
&= n(n+1)
\end{aligned}$$

**যাচাই:** $n=4$ হলে $2+4+6+8=20$ এবং $4\times5=20$।

**উত্তর:** $n(n+1)$

**(খ)** $r$ তম বিজোড় সংখ্যা $2r-1$, তাই ধারাটি $1^2+3^2+5^2+\cdots+(2n-1)^2$। এর $r$ তম পদ

$$(2r-1)^2=4r^2-4r+1$$

$r=1,2,3,\ldots,n$ বসিয়ে যোগ করে পাই,

$$\begin{aligned}
\text{সমষ্টি} &= 4(1^2+2^2+\cdots+n^2)-4(1+2+\cdots+n)+n \\
&= 4\cdot\frac{n(n+1)(2n+1)}{6}-4\cdot\frac{n(n+1)}{2}+n \\[5pt]
&= \frac{2n(n+1)(2n+1)}{3}-2n(n+1)+n
\end{aligned}$$

সাধারণ হর $3$ নিয়ে $n$ সাধারণ উৎপাদক হিসেবে বের করি:

$$\begin{aligned}
\text{সমষ্টি} &= \frac{n\{2(n+1)(2n+1)-6(n+1)+3\}}{3} \\[5pt]
&= \frac{n(4n^2+6n+2-6n-6+3)}{3} \\[5pt]
&= \frac{n(4n^2-1)}{3} \\[5pt]
&= \frac{n(2n-1)(2n+1)}{3}
\end{aligned}$$

**যাচাই:** $n=3$ হলে $1+9+25=35$ এবং $\dfrac{3\cdot5\cdot7}{3}=35$।

**উত্তর:** $\dfrac{n(2n-1)(2n+1)}{3}$ অর্থাৎ $\dfrac{n(4n^2-1)}{3}$
:::
:::

**(খ) এর বিকল্প পথ:** প্রথম $2n$টি স্বাভাবিক সংখ্যার বর্গ থেকে জোড়গুলোর বর্গ বাদ দিলেই বিজোড়গুলোর বর্গ থাকে।

::: fig চিত্র: সব বর্গ থেকে জোড়ের বর্গ বাদ ($n=3$)
<svg viewBox="0 0 520 226" width="500" class="anim">
<text x="20" y="22" class="bn small">প্রথম 2n = 6টি বর্গ</text>
<rect x="20" y="32" width="44" height="32" rx="5" class="fillA sA s1"/><text x="42" y="53" class="num b tA s1" text-anchor="middle">1²</text>
<rect x="72" y="32" width="44" height="32" rx="5" class="fillB sB s1"/><text x="94" y="53" class="num b tB s1" text-anchor="middle">2²</text>
<rect x="124" y="32" width="44" height="32" rx="5" class="fillA sA s1"/><text x="146" y="53" class="num b tA s1" text-anchor="middle">3²</text>
<rect x="176" y="32" width="44" height="32" rx="5" class="fillB sB s1"/><text x="198" y="53" class="num b tB s1" text-anchor="middle">4²</text>
<rect x="228" y="32" width="44" height="32" rx="5" class="fillA sA s1"/><text x="250" y="53" class="num b tA s1" text-anchor="middle">5²</text>
<rect x="280" y="32" width="44" height="32" rx="5" class="fillB sB s1"/><text x="302" y="53" class="num b tB s1" text-anchor="middle">6²</text>
<text x="342" y="53" class="num s1">= 6·7·13/6 = 91</text>
<rect x="20" y="100" width="44" height="32" rx="5" class="fillB sB s2"/><text x="42" y="121" class="num b tB s2" text-anchor="middle">2²</text>
<rect x="72" y="100" width="44" height="32" rx="5" class="fillB sB s2"/><text x="94" y="121" class="num b tB s2" text-anchor="middle">4²</text>
<rect x="124" y="100" width="44" height="32" rx="5" class="fillB sB s2"/><text x="146" y="121" class="num b tB s2" text-anchor="middle">6²</text>
<text x="20" y="90" class="bn small tB s2">জোড়গুলো</text>
<text x="342" y="121" class="num tB s3">= 4(1²+2²+3²) = 56</text>
<text x="20" y="162" class="bn small tA s4">বিজোড়গুলো</text>
<rect x="20" y="172" width="44" height="32" rx="5" class="fillA sA s4"/><text x="42" y="193" class="num b tA s4" text-anchor="middle">1²</text>
<rect x="72" y="172" width="44" height="32" rx="5" class="fillA sA s4"/><text x="94" y="193" class="num b tA s4" text-anchor="middle">3²</text>
<rect x="124" y="172" width="44" height="32" rx="5" class="fillA sA s4"/><text x="146" y="193" class="num b tA s4" text-anchor="middle">5²</text>
<text x="342" y="193" class="num b tA s5">= 91 − 56 = 35</text></svg>
:::

জোড়গুলোর বর্গের সমষ্টি $2^2+4^2+\cdots+(2n)^2=4(1^2+2^2+\cdots+n^2)$। আর প্রথম $2n$টি বর্গের জন্য সূত্রে $n$ এর জায়গায় $2n$ বসাই। ফল আগের মতোই আসে:

$$\begin{aligned}
\text{সমষ্টি} &= \frac{2n(2n+1)(4n+1)}{6}-\frac{4n(n+1)(2n+1)}{6} \\[5pt]
&= \frac{2n(2n+1)}{6}\{(4n+1)-2(n+1)\} \\[5pt]
&= \frac{2n(2n+1)(2n-1)}{6} \\[5pt]
&= \frac{n(2n+1)(2n-1)}{3}
\end{aligned}$$
