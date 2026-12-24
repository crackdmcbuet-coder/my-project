## ১২.২ সমাধানের পদ্ধতি: প্রতিস্থাপন ও অপনয়ন

আগের অংশে দেখেছ, সব সমীকরণজোটের একটিমাত্র সমাধান থাকে না। এখন থেকে আমরা শুধু সেই জোটগুলোর সমাধান বের করব, যেগুলো **সমঞ্জস্য ও পরস্পর অনির্ভরশীল**। এদের সমাধান আছে এবং সেটি **অনন্য** (একটিমাত্র)।

::: formula কোন জোটের সমাধান বের করব
$a_1x+b_1y=c_1$ ও $a_2x+b_2y=c_2$ জোটে যদি
$$\frac{a_1}{a_2}\neq\frac{b_1}{b_2}$$
(অর্থাৎ $a_1b_2\neq a_2b_1$) হয়, তবে জোটটির ঠিক একটি সমাধান $(x,y)$ আছে। এই সমাধানে $x$ ও $y$ এর মান **দুটি সমীকরণকেই** সিদ্ধ করে।
:::

সমাধান বের করার চারটি পদ্ধতি আছে। প্রথম দুটি তুমি অষ্টম শ্রেণিতে শিখেছ, তাই এই অংশে সেগুলো ঝালিয়ে নেব। বাকি দুটি পরের অংশগুলোতে আসবে।

::: tree সমাধানের চারটি পদ্ধতি
- **সরল সহসমীকরণের সমাধান**
  - **হিসাব করে**
    - **১. প্রতিস্থাপন** — একটি চলকের বদলে তার সমান রাশি বসানো
    - **২. অপনয়ন** — যোগ বা বিয়োগ করে একটি চলক সরানো
    - **৩. আড়গুণন** — সহগ ও ধ্রুবক থেকে সূত্রে মান বের করা
  - **ছবি এঁকে**
    - **৪. লৈখিক** — দুটি লেখের ছেদবিন্দু পড়া
:::

::: concept মূল কৌশল একটাই: দুই অজানা থেকে এক অজানা
একটি সমীকরণে দুটি অজানা থাকলে নির্দিষ্ট মান পাওয়া যায় না, কিন্তু একটি অজানা থাকলে সহজেই পাওয়া যায়। প্রতিস্থাপন ও অপনয়ন দুটি পদ্ধতিই আগে **একটি চলক সরিয়ে** এক চলকের সমীকরণ বানায়। পার্থক্য শুধু চলকটি কীভাবে সরানো হয়, সেখানে।
:::

### প্রতিস্থাপন পদ্ধতি (Substitution method)

::: concept সমান জিনিসের বদলে সমান জিনিস
$2$টি কলম ও $1$টি খাতার মোট দাম $40$ টাকা। খাতার দাম একটি কলমের দামের চেয়ে $10$ টাকা বেশি।

তাহলে "একটি খাতা"র জায়গায় "একটি কলম ও $10$ টাকা" ভাবা যায়। ফলে $3$টি কলমের দাম ও $10$ টাকা মিলে $40$ টাকা। অর্থাৎ $3$টি কলম $30$ টাকা, একটি কলম $10$ টাকা, আর খাতা $10+10=20$ টাকা। খাতার বদলে তার সমান কিছু বসানোটাই **প্রতিস্থাপন**।
:::

::: formula প্রতিস্থাপন পদ্ধতি
সুবিধাজনক একটি সমীকরণ থেকে একটি চলককে অপরটির মাধ্যমে প্রকাশ করে, সেই রাশিটি **অন্য সমীকরণে** বসালে এক চলকের সমীকরণ পাওয়া যায়। সেটি সমাধান করে একটি চলকের মান, আর সেই মান বসিয়ে অপর চলকের মান পাওয়া যায়।
:::

::: steps প্রতিস্থাপনের ধাপ
1. **প্রকাশ করো:** একটি সমীকরণ থেকে $y$ কে $x$ এর মাধ্যমে (বা $x$ কে $y$ এর মাধ্যমে) লেখো। এটি সমীকরণ $(3)$।
2. **বসাও:** রাশিটি বন্ধনীসহ অন্য সমীকরণে বসাও।
3. **সমাধান করো:** এক চলকের সমীকরণ থেকে চলকটির মান বের করো।
4. **ফিরে বসাও:** মানটি প্রদত্ত যেকোনো সমীকরণে বসানো যায়, তবে $(3)$ এ বসালে সবচেয়ে সহজ।
5. **যাচাই করো:** $(x,y)$ দুটি মূল সমীকরণেই বসিয়ে মিলিয়ে নাও।
:::

::: example উদাহরণ ২
প্রতিস্থাপন পদ্ধতিতে সমাধান করো: $2x+y=8,\quad 3x-2y=5$

::: sol
প্রদত্ত সমীকরণদ্বয়
$$\begin{aligned}
2x+y&=8 \quad\cdots(1)\\
3x-2y&=5 \quad\cdots(2)
\end{aligned}$$

$(1)$ এ $y$ এর সহগ $1$, তাই সেখান থেকে $y$ প্রকাশ করলে ভগ্নাংশ আসে না:
$$y=8-2x \quad\cdots(3)$$

$(2)$ এ $y$ এর বদলে $(8-2x)$ বসিয়ে পাই,
$$\begin{aligned}
3x-2(8-2x)&=5\\
\text{বা, } 3x-16+4x&=5\\
\text{বা, } 7x&=5+16\\
\text{বা, } 7x&=21\\
\therefore\ x&=3
\end{aligned}$$

$x=3$ মানটি $(3)$ এ বসিয়ে পাই,
$$y=8-2\times 3=8-6=2$$

**যাচাই:** $(1)$ এ $2\times3+2=8$; $(2)$ এ $3\times3-2\times2=9-4=5$। দুটিই মিলেছে।

**উত্তর:** $(x,y)=(3,2)$
:::
:::

::: fig চিত্র: $y$ এর জায়গায় $8-2x$ বসানো (ওয়েব সংস্করণে ধাপে ধাপে দেখা যায়)
<svg viewBox="0 0 480 270" width="460" class="anim">
<rect x="20" y="20" width="150" height="38" rx="6" class="fillA sA"/>
<text x="95" y="45" class="lbl" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>x + y = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">8</tspan></text>
<text x="10" y="14" class="num small">(1)</text>
<line x1="174" y1="39" x2="286" y2="39" class="arrow s1"/>
<text x="230" y="30" class="bn small s1" text-anchor="middle">y প্রকাশ করি</text>
<rect x="292" y="20" width="160" height="38" rx="6" class="fillB sB s1"/>
<text x="372" y="45" class="lbl tB b s1" text-anchor="middle">y = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">8</tspan> − <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>x</text>
<text x="456" y="14" class="num small s1" text-anchor="middle">(3)</text>
<rect x="20" y="104" width="150" height="38" rx="6" class="fillA sA s2"/>
<text x="95" y="129" class="lbl s2" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">3</tspan>x − <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>y = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">5</tspan></text>
<text x="10" y="98" class="num small s2">(2)</text>
<path d="M372 60 V98" class="arrow hl s3"/>
<text x="362" y="85" class="bn small s3" text-anchor="end">y এর বদলে বসাই</text>
<line x1="174" y1="123" x2="286" y2="123" class="arrow s3"/>
<rect x="292" y="104" width="160" height="38" rx="6" class="fillB sB s3"/>
<text x="372" y="129" class="lbl s3" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">3</tspan>x − <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>(<tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">8</tspan> − <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>x) = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">5</tspan></text>
<path d="M372 144 V180" class="arrow s4"/>
<rect x="292" y="186" width="160" height="38" rx="6" class="fillC sC s4"/>
<text x="372" y="211" class="lbl s4" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">7</tspan>x = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">21</tspan>,  x = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">3</tspan></text>
<line x1="288" y1="205" x2="176" y2="205" class="arrow s5"/>
<text x="232" y="196" class="bn small s5" text-anchor="middle">(3) এ বসাই</text>
<rect x="20" y="186" width="150" height="38" rx="6" class="fillC sC s5"/>
<text x="95" y="211" class="lbl s5" text-anchor="middle">y = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">8</tspan> − <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">6</tspan> = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan></text>
<text x="236" y="256" class="bn b tC s6" text-anchor="middle">সমাধান (x, y) = (3, 2)</text>
</svg>
:::

::: warn
- $-2(8-2x)$ খুলতে গিয়ে $-16-4x$ লেখা খুব সাধারণ ভুল। সঠিক হলো $-16+4x$। রাশি বসানোর সময় **সব সময় বন্ধনী** দাও।
- $(1)$ থেকে পাওয়া $y=8-2x$ আবার $(1)$ এই বসালে $8=8$ আসে, কোনো মান পাওয়া যায় না। রাশিটি **অন্য** সমীকরণে বসাতে হবে।
:::

কোনো চলকের সহগই $1$ বা $-1$ না হলে প্রকাশ করার সময় সাধারণত ভগ্নাংশ আসে। তখন হর দিয়ে গুণ করে ভগ্নাংশ সরিয়ে নিতে হয়।

::: example অতিরিক্ত উদাহরণ: ভগ্নাংশ এলে কী করবে
প্রতিস্থাপন পদ্ধতিতে সমাধান করো: $3x-5y=1,\quad 2x+3y=26$

::: sol
$$\begin{aligned}
3x-5y&=1 \quad\cdots(1)\\
2x+3y&=26 \quad\cdots(2)
\end{aligned}$$

$(1)$ থেকে পাই, $3x=5y+1$
$$\therefore\ x=\frac{5y+1}{3} \quad\cdots(3)$$

$(2)$ এ $x$ এর এই মান বসিয়ে পাই,
$$\begin{aligned}
2\cdot\frac{5y+1}{3}+3y&=26\\
\text{বা, } 2(5y+1)+9y&=78 \qquad [\text{উভয়পক্ষকে } 3 \text{ দিয়ে গুণ করে}]\\
\text{বা, } 10y+2+9y&=78\\
\text{বা, } 19y&=76\\
\therefore\ y&=4
\end{aligned}$$

$(3)$ এ $y=4$ বসিয়ে পাই,
$$x=\frac{5\times4+1}{3}=\frac{21}{3}=7$$

**যাচাই:** $3\times7-5\times4=21-20=1$; $2\times7+3\times4=14+12=26$।

**উত্তর:** $(x,y)=(7,4)$
:::
:::

### অপনয়ন পদ্ধতি (Elimination method)

::: concept দুটি রসিদের পার্থক্য
প্রথম রসিদ: $3$টি কলম ও $1$টি রাবার $35$ টাকা। দ্বিতীয় রসিদ: $2$টি কলম ও $1$টি রাবার $25$ টাকা।

দুটি রসিদেই রাবার একটি করে। তাই প্রথমটি থেকে দ্বিতীয়টি বিয়োগ করলে রাবার কেটে যায়, থাকে $1$টি কলম $=10$ টাকা। এরপর রাবার $=25-2\times10=5$ টাকা। এভাবে একটি অজানাকে কেটে বাদ দেওয়াটাই **অপনয়ন**।
:::

::: formula অপনয়ন পদ্ধতি
প্রয়োজনমতো একটি বা উভয় সমীকরণকে এমন সংখ্যা দিয়ে গুণ করতে হয়, যেন কোনো একটি চলকের সহগের **পরমমান** দুই সমীকরণে সমান হয়। এরপর
- সহগ দুটির চিহ্ন **বিপরীত** হলে সমীকরণ দুটি **যোগ**,
- চিহ্ন **একই** হলে একটি থেকে অপরটি **বিয়োগ**

করলে ওই চলকটি অপনীত (অপসারিত) হয়। অবশিষ্ট চলকের মান বের করে প্রদত্ত যেকোনো সমীকরণে বসালে অপরটির মান পাওয়া যায়।
:::

**কেন যোগ-বিয়োগ করা যায়?** $A=B$ এবং $C=D$ হলে সমান রাশির সাথে সমান রাশি যোগ বা বিয়োগ করা হচ্ছে, তাই
$$A+C=B+D \qquad\text{এবং}\qquad A-C=B-D$$
একইভাবে উভয়পক্ষকে শূন্য ছাড়া একই সংখ্যা দিয়ে গুণ করলেও সমীকরণের সমাধান বদলায় না।

::: steps অপনয়নের ধাপ
1. **চলক বাছো:** যে চলকের সহগ সহজে সমান করা যায়, সেটি সরানোর জন্য ঠিক করো।
2. **সহগ সমান করো:** উপযুক্ত সংখ্যা দিয়ে সমীকরণের **উভয়পক্ষ** গুণ করো।
3. **যোগ বা বিয়োগ করো:** বিপরীত চিহ্ন হলে যোগ, একই চিহ্ন হলে বিয়োগ।
4. **সমাধান করো:** যে চলকটি রইল তার মান বের করো।
5. **বসাও ও যাচাই করো:** মানটি সহজ সমীকরণটিতে বসিয়ে অপর চলক বের করো, তারপর দুটি সমীকরণেই মিলিয়ে দেখো।
:::

::: example উদাহরণ ৩
অপনয়ন পদ্ধতিতে সমাধান করো: $2x+y=8,\quad 3x-2y=5$

*(দ্রষ্টব্য: ইচ্ছা করেই উদাহরণ ২ এর জোটটি নেওয়া হয়েছে, যাতে দুই পদ্ধতির পার্থক্য পাশাপাশি দেখা যায়।)*

::: sol
$$\begin{aligned}
2x+y&=8 \quad\cdots(1)\\
3x-2y&=5 \quad\cdots(2)
\end{aligned}$$

$y$ এর সহগ $1$ ও $-2$। $(1)$ কে $2$ দিয়ে গুণ করলেই পরমমান সমান হবে:
$$4x+2y=16 \quad\cdots(3)$$

এখন সহগ $-2$ ও $+2$, চিহ্ন বিপরীত। তাই $(2)$ ও $(3)$ যোগ করে পাই,
$$\begin{aligned}
(3x-2y)+(4x+2y)&=5+16\\
\text{বা, } 7x&=21\\
\therefore\ x&=3
\end{aligned}$$

$x=3$ মানটি $(1)$ এ বসিয়ে পাই,
$$\begin{aligned}
2\times3+y&=8\\
\text{বা, } y&=8-6\\
\therefore\ y&=2
\end{aligned}$$

**উত্তর:** $(x,y)=(3,2)$, যা উদাহরণ ২ এর সমাধানের সাথে মিলে গেছে।
:::
:::

::: fig চিত্র: যোগ করলে $-2y$ ও $+2y$ কেটে যায়
<svg viewBox="0 0 420 220" width="400" class="anim">
<rect x="150" y="14" width="80" height="92" rx="8" class="fillB sB s3"/>
<text x="20" y="46" class="num small s1">(2)</text>
<text x="110" y="46" class="lbl big s1" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">3</tspan>x</text>
<text x="190" y="46" class="lbl big s1" text-anchor="middle">− <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>y</text>
<text x="270" y="46" class="num big s1" text-anchor="middle">=</text>
<text x="330" y="46" class="num big s1" text-anchor="middle">5</text>
<text x="20" y="90" class="num small s2">(1) × 2</text>
<text x="110" y="90" class="lbl big s2" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">4</tspan>x</text>
<text x="190" y="90" class="lbl big s2" text-anchor="middle">+ <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">2</tspan>y</text>
<text x="270" y="90" class="num big s2" text-anchor="middle">=</text>
<text x="330" y="90" class="num big s2" text-anchor="middle">16</text>
<line x1="164" y1="52" x2="216" y2="28" class="hl thin s4"/>
<line x1="164" y1="96" x2="216" y2="72" class="hl thin s4"/>
<line x1="20" y1="118" x2="370" y2="118" class="s5"/>
<text x="20" y="150" class="bn small s5">যোগ করে</text>
<text x="110" y="150" class="lbl big s5" text-anchor="middle"><tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">7</tspan>x</text>
<text x="190" y="150" class="num big tB s5" text-anchor="middle">0</text>
<text x="270" y="150" class="num big s5" text-anchor="middle">=</text>
<text x="330" y="150" class="num big s5" text-anchor="middle">21</text>
<rect x="130" y="172" width="160" height="36" rx="6" class="fillC sC s6"/>
<text x="210" y="196" class="lbl big s6" text-anchor="middle">x = <tspan font-family="KaTeX_Main, Times New Roman, serif" font-style="normal">3</tspan></text>
</svg>
:::

উদাহরণ ৩ এ একটি সমীকরণ গুণ করলেই চলেছে। অনেক সময় দুটিকেই গুণ করতে হয়, আর চিহ্ন একই হলে বিয়োগ করতে হয়।

::: example অতিরিক্ত উদাহরণ: দুটি সমীকরণই গুণ করে বিয়োগ
অপনয়ন পদ্ধতিতে সমাধান করো: $3x+4y=13,\quad 5x+6y=19$

::: sol
$$\begin{aligned}
3x+4y&=13 \quad\cdots(1)\\
5x+6y&=19 \quad\cdots(2)
\end{aligned}$$

$y$ এর সহগ $4$ ও $6$ এর লসাগু $12$। তাই $(1)$ কে $3$ দিয়ে এবং $(2)$ কে $2$ দিয়ে গুণ করি:
$$\begin{aligned}
9x+12y&=39 \quad\cdots(3)\\
10x+12y&=38 \quad\cdots(4)
\end{aligned}$$

$y$ এর সহগ সমান ও চিহ্ন একই। তাই $(4)$ থেকে $(3)$ বিয়োগ করে পাই,
$$\begin{aligned}
(10x+12y)-(9x+12y)&=38-39\\
\therefore\ x&=-1
\end{aligned}$$

$x=-1$ মানটি $(1)$ এ বসিয়ে পাই,
$$\begin{aligned}
3\times(-1)+4y&=13\\
\text{বা, } 4y&=13+3\\
\text{বা, } 4y&=16\\
\therefore\ y&=4
\end{aligned}$$

**যাচাই:** $3\times(-1)+4\times4=-3+16=13$; $5\times(-1)+6\times4=-5+24=19$।

**উত্তর:** $(x,y)=(-1,4)$
:::
:::

::: tip গুণের সংখ্যা দ্রুত বের করো
যে চলক সরাবে, তার দুই সহগের **লসাগু** নাও। প্রতিটি সমীকরণকে (লসাগু $\div$ ওই সহগের পরমমান) দিয়ে গুণ করো। যেমন সহগ $4$ ও $6$ হলে লসাগু $12$, গুণক $12\div4=3$ ও $12\div6=2$।
:::

::: warn
- গুণ করার সময় **ডানপক্ষও** গুণ করতে হবে। $2x+y=8$ কে $2$ দিয়ে গুণ করলে $4x+2y=16$ হয়, $4x+2y=8$ নয়।
- বিয়োগের সময় দ্বিতীয় সমীকরণের **প্রতিটি পদের** চিহ্ন বদলায়, শুধু প্রথম পদের নয়।
- একটি চলকের মান পেয়েই থেমে যেয়ো না। সমাধান হলো জোড়া $(x,y)$, তাই দুটি মানই চাই।
:::

### কোন পদ্ধতি কখন

::: compare প্রতিস্থাপন বনাম অপনয়ন
| বৈশিষ্ট্য | প্রতিস্থাপন | অপনয়ন |
|---|---|---|
| চলক সরানোর উপায় | সমান রাশি বসিয়ে | সমীকরণ দুটি যোগ বা বিয়োগ করে |
| প্রথম কাজ | একটি চলক প্রকাশ করা | একটি চলকের সহগের পরমমান সমান করা |
| $2x+y=8,\ 3x-2y=5$ এ মূল ধাপ | $3x-2(8-2x)=5$ | $(3x-2y)+(4x+2y)=5+16$ |
| এক চলকের সমীকরণ | $7x=21$ | $7x=21$ |
| সুবিধাজনক যখন | কোনো চলকের সহগ $1$ বা $-1$ | সহগগুলো $1$ বা $-1$ নয় |
| সতর্ক থাকবে | বন্ধনী ও ভগ্নাংশে | ডানপক্ষ গুণে ও বিয়োগের চিহ্নে |
| সমাধান | $(3,2)$ | $(3,2)$ |
:::

::: tip পরীক্ষার জন্য
প্রশ্নে পদ্ধতির নাম বলা থাকলে সেই পদ্ধতিতেই করো। নাম বলা না থাকলে সহগ দেখে সহজটি বেছে নাও। সঠিকভাবে করলে দুই পদ্ধতিতে একই উত্তর আসে, কারণ জোটটির সমাধান একটিই।
:::
