## ৫.২ একঘাত সমীকরণের সমাধান

সমীকরণ সমাধান করা মানে চলকের এমন মান বের করা, যা বসালে দুই পক্ষ সমান হয়। একঘাত সমীকরণ সমাধানে (Solving Linear Equations) কাজটির লক্ষ্য একটাই: চলককে এক পাশে একা করে ফেলা।

### সমাধানের চারটি নিয়ম

::: concept সমীকরণ একটি দাঁড়িপাল্লা
সমান চিহ্নের দুই পাশ যেন দাঁড়িপাল্লার দুই পাল্লা। পাল্লা সমান থাকা অবস্থায় দুই পাশে **একই** পরিবর্তন করলে পাল্লা সমানই থাকে; শুধু এক পাশে করলে হেলে যায়।

ধরো, এক পাল্লায় একটি বাক্স ($x$) ও $3$টি মার্বেল, অন্য পাল্লায় $8$টি মার্বেল। দুই পাশ থেকে $3$টি করে মার্বেল তুলে নিলে বোঝা যায়, বাক্সটির ওজন $5$টি মার্বেলের সমান।
:::

::: fig চিত্র: দাঁড়িপাল্লায় $x+3=8$ এর সমাধান
<svg viewBox="0 0 580 192" width="540" class="anim">
<polygon points="95,100 79,134 111,134" class="fillD sD s1"/>
<line x1="49" y1="100" x2="141" y2="100" class="thick s1"/>
<line x1="49" y1="100" x2="49" y2="88" class="s1"/>
<line x1="11" y1="88" x2="87" y2="88" class="thick s1"/>
<line x1="141" y1="100" x2="141" y2="88" class="s1"/>
<line x1="103" y1="88" x2="179" y2="88" class="thick s1"/>
<rect x="14" y="62" width="26" height="25" rx="3" class="fillA sA s1"/>
<text x="27" y="80" class="lbl s1" text-anchor="middle">x</text>
<circle cx="49.0" cy="80" r="6" class="fillB sB s1"/>
<circle cx="63.0" cy="80" r="6" class="fillB sB s1"/>
<circle cx="77.0" cy="80" r="6" class="fillB sB s1"/>
<circle cx="120" cy="80" r="6" class="fillB sB s1"/>
<circle cx="134" cy="80" r="6" class="fillB sB s1"/>
<circle cx="148" cy="80" r="6" class="fillB sB s1"/>
<circle cx="162" cy="80" r="6" class="fillB sB s1"/>
<circle cx="120" cy="66" r="6" class="fillB sB s1"/>
<circle cx="134" cy="66" r="6" class="fillB sB s1"/>
<circle cx="148" cy="66" r="6" class="fillB sB s1"/>
<circle cx="162" cy="66" r="6" class="fillB sB s1"/>
<text x="95" y="158" class="num b s1" text-anchor="middle">x + 3 = 8</text>
<text x="95" y="180" class="bn small s1" text-anchor="middle">শুরুতে দুই পাল্লা সমান</text>
<line x1="184" y1="118" x2="206" y2="118" class="aux arrow s2"/>
<polygon points="290,100 274,134 306,134" class="fillD sD s3"/>
<line x1="244" y1="100" x2="336" y2="100" class="thick s3"/>
<line x1="244" y1="100" x2="244" y2="88" class="s3"/>
<line x1="206" y1="88" x2="282" y2="88" class="thick s3"/>
<line x1="336" y1="100" x2="336" y2="88" class="s3"/>
<line x1="298" y1="88" x2="374" y2="88" class="thick s3"/>
<rect x="209" y="62" width="26" height="25" rx="3" class="fillA sA s3"/>
<text x="222" y="80" class="lbl s3" text-anchor="middle">x</text>
<circle cx="244.0" cy="80" r="6" class="fillW thin s3"/>
<line x1="238.0" y1="86" x2="250.0" y2="74" class="hl s4"/>
<circle cx="258.0" cy="80" r="6" class="fillW thin s3"/>
<line x1="252.0" y1="86" x2="264.0" y2="74" class="hl s4"/>
<circle cx="272.0" cy="80" r="6" class="fillW thin s3"/>
<line x1="266.0" y1="86" x2="278.0" y2="74" class="hl s4"/>
<circle cx="315" cy="80" r="6" class="fillB sB s3"/>
<circle cx="329" cy="80" r="6" class="fillB sB s3"/>
<circle cx="343" cy="80" r="6" class="fillB sB s3"/>
<circle cx="357" cy="80" r="6" class="fillB sB s3"/>
<circle cx="315" cy="66" r="6" class="fillB sB s3"/>
<circle cx="329" cy="66" r="6" class="fillW thin s3"/>
<line x1="323" y1="72" x2="335" y2="60" class="hl s4"/>
<circle cx="343" cy="66" r="6" class="fillW thin s3"/>
<line x1="337" y1="72" x2="349" y2="60" class="hl s4"/>
<circle cx="357" cy="66" r="6" class="fillW thin s3"/>
<line x1="351" y1="72" x2="363" y2="60" class="hl s4"/>
<text x="290" y="158" class="num b s3" text-anchor="middle">x + 3 − 3 = 8 − 3</text>
<text x="290" y="180" class="bn small s3" text-anchor="middle">দুই পাশ থেকেই 3টি বাদ</text>
<line x1="378" y1="118" x2="400" y2="118" class="aux arrow s5"/>
<polygon points="485,100 469,134 501,134" class="fillD sD s6"/>
<line x1="439" y1="100" x2="531" y2="100" class="thick s6"/>
<line x1="439" y1="100" x2="439" y2="88" class="s6"/>
<line x1="401" y1="88" x2="477" y2="88" class="thick s6"/>
<line x1="531" y1="100" x2="531" y2="88" class="s6"/>
<line x1="493" y1="88" x2="569" y2="88" class="thick s6"/>
<rect x="426" y="62" width="26" height="25" rx="3" class="fillA sA s6"/>
<text x="439" y="80" class="lbl s6" text-anchor="middle">x</text>
<circle cx="510" cy="80" r="6" class="fillB sB s6"/>
<circle cx="524" cy="80" r="6" class="fillB sB s6"/>
<circle cx="538" cy="80" r="6" class="fillB sB s6"/>
<circle cx="552" cy="80" r="6" class="fillB sB s6"/>
<circle cx="510" cy="66" r="6" class="fillB sB s6"/>
<text x="485" y="158" class="num b s6" text-anchor="middle">x = 5</text>
<text x="485" y="180" class="bn small s6" text-anchor="middle">পাল্লা এখনও সমান</text>
</svg>
:::

::: cards সমীকরণের দুই পক্ষে যা করা যায়
- **১. যোগ**
  উভয়পক্ষে একই সংখ্যা বা রাশি যোগ।
  $x-4=6$ হলে $x=6+4=10$
- **২. বিয়োগ**
  উভয়পক্ষ থেকে একই সংখ্যা বা রাশি বিয়োগ।
  $x+3=8$ হলে $x=8-3=5$
- **৩. গুণ**
  উভয়পক্ষকে একই **অশূন্য** সংখ্যা বা রাশি দিয়ে গুণ।
  $\dfrac{x}{2}=7$ হলে $x=7\times2=14$
- **৪. ভাগ**
  উভয়পক্ষকে একই **অশূন্য** সংখ্যা বা রাশি দিয়ে ভাগ।
  $5x=20$ হলে $x=\dfrac{20}{5}=4$
:::

::: formula চারটি নিয়ম প্রতীকের সাহায্যে
$x=a$ এবং $c\neq 0$ হলে,

$$\begin{aligned}
&(i)\ \ x+c=a+c &\qquad &(ii)\ \ x-c=a-c \\[4pt]
&(iii)\ \ xc=ac &\qquad &(iv)\ \ \frac{x}{c}=\frac{a}{c}
\end{aligned}$$

$c\neq0$ শর্তটি আসলে দরকার (iii) ও (iv)-এ; যোগ-বিয়োগে $c=0$ হলেও ক্ষতি নেই।
:::

::: warn শূন্য দিয়ে গুণ বা ভাগ নয়
- **ভাগ:** শূন্য দিয়ে ভাগের কোনো অর্থই নেই।
- **গুণ:** শূন্য দিয়ে গুণ করলে সব তথ্য মুছে যায়। $x=5$ এর দুই পক্ষকে $0$ দিয়ে গুণ করলে হয় $0=0$; এখান থেকে $x$ এর মান আর ফিরে পাওয়া যায় না।

তাই চলক আছে এমন রাশি (যেমন $x-2$) দিয়ে গুণ বা ভাগ করার আগে ধরে নিতে হয় যে রাশিটি শূন্য নয়।
:::

### পক্ষান্তর বিধি

প্রতিবার "উভয়পক্ষ থেকে বিয়োগ করি" না লিখে আমরা পদটিকে সরাসরি অন্য পাশে নিয়ে চিহ্ন পাল্টে দিই। একে বলে **পক্ষান্তর**। এটি নতুন কিছু নয়, ১ ও ২ নম্বর নিয়মেরই সংক্ষিপ্ত রূপ।

::: formula পক্ষান্তর বিধি
$a,\ b,\ c$ তিনটি রাশি হলে,

- $a=b+c$ হলে, $a-b=c$
- $a+c=b$ হলে, $a=b-c$

**কেন সত্য:** প্রথমটিতে উভয়পক্ষ থেকে $b$ বিয়োগ করলে ডানপক্ষে থাকে $b+c-b=c$। দ্বিতীয়টিতে উভয়পক্ষ থেকে $c$ বিয়োগ করলে বামপক্ষে থাকে $a+c-c=a$।
:::

::: fig চিত্র: সমান চিহ্ন পার হলে পদের চিহ্ন পাল্টে যায়
<svg viewBox="0 0 520 170" width="480" class="anim">
<rect x="5" y="5" width="245" height="160" rx="8" class="fillW sA s1"/>
<text x="50" y="68" class="big lbl s1" text-anchor="middle">x</text>
<text x="94" y="68" class="big num b tB s1" text-anchor="middle">+ 3</text>
<text x="136" y="68" class="big num s1" text-anchor="middle">=</text>
<text x="168" y="68" class="big num s1" text-anchor="middle">8</text>
<path d="M 94 48 C 110 14, 190 14, 208 112" class="aux arrow s2"/>
<text x="50" y="136" class="big lbl s3" text-anchor="middle">x</text>
<text x="136" y="136" class="big num s3" text-anchor="middle">=</text>
<text x="168" y="136" class="big num s3" text-anchor="middle">8</text>
<text x="208" y="136" class="big num b tC s3" text-anchor="middle">− 3</text>
<rect x="270" y="5" width="245" height="160" rx="8" class="fillW sA s5"/>
<text x="315" y="68" class="big lbl s5" text-anchor="middle">x</text>
<text x="359" y="68" class="big num b tB s5" text-anchor="middle">− 4</text>
<text x="401" y="68" class="big num s5" text-anchor="middle">=</text>
<text x="433" y="68" class="big num s5" text-anchor="middle">6</text>
<path d="M 359 48 C 375 14, 455 14, 473 112" class="aux arrow s6"/>
<text x="315" y="136" class="big lbl s7" text-anchor="middle">x</text>
<text x="401" y="136" class="big num s7" text-anchor="middle">=</text>
<text x="433" y="136" class="big num s7" text-anchor="middle">6</text>
<text x="473" y="136" class="big num b tC s7" text-anchor="middle">+ 4</text>
</svg>
:::

::: warn চিহ্ন পাল্টায় কোনটির?
- **যোগ-বিয়োগের পদ** পক্ষান্তর করলে চিহ্ন পাল্টায়: $x+3=8$ থেকে $x=8-3$।
- **গুণক** সরালে চিহ্ন পাল্টায় না, গুণ হয়ে যায় ভাগ: $-3x=12$ থেকে $x=\dfrac{12}{-3}=-4$। এখানে $x=\dfrac{12}{3}$ বা $x=12+3$ লেখা ভুল।
:::

### সমাধানের সাধারণ পথ

যেকোনো একঘাত সমীকরণকে শেষ পর্যন্ত $ax=b$ আকারে আনা হয়, যেখানে $a\neq0$। তখন উভয়পক্ষকে $a$ দিয়ে ভাগ করলেই $x=\dfrac{b}{a}$।

::: steps একঘাত সমীকরণ সমাধানের ধাপ
1. **ভগ্নাংশ ও বন্ধনী সরাও:** হরগুলোর ল.সা.গু. দিয়ে গুণ করো, বন্ধনী খুলে দাও।
2. **পদ আলাদা করো:** চলকের পদগুলো এক পাশে, ধ্রুবকগুলো অন্য পাশে পক্ষান্তর করো।
3. **সরল করো:** সমীকরণটিকে $ax=b$ আকারে আনো।
4. **ভাগ করো:** উভয়পক্ষকে $x$ এর সহগ $a$ দিয়ে ভাগ করো।
5. **যাচাই করো:** পাওয়া মান মূল সমীকরণে বসিয়ে দেখো দুই পক্ষ মেলে কি না।
:::

### ধ্রুবক হরযুক্ত সমীকরণ

ভগ্নাংশ দেখলেই সমীকরণটিকে কঠিন ভাবার কারণ নেই। **লবে চলকের ঘাত $1$ এবং হরগুলো ধ্রুবক** হলে সেটি একঘাত সমীকরণই। যেমন $\dfrac{5x}{7}$ মানে $\dfrac57\times x$, অর্থাৎ $x$ এর সহগ একটি ভগ্নাংশ মাত্র।

::: example উদাহরণ ১
সমাধান করো: $\dfrac{5x}{7}-\dfrac{4}{5}=\dfrac{x}{5}-\dfrac{2}{7}$

::: sol
$$\begin{aligned}
& \frac{5x}{7}-\frac{4}{5}=\frac{x}{5}-\frac{2}{7} \\[8pt]
\text{বা, } & \frac{5x}{7}-\frac{x}{5}=\frac{4}{5}-\frac{2}{7} && [\text{পক্ষান্তর করে}] \\[8pt]
\text{বা, } & \frac{25x-7x}{35}=\frac{28-10}{35} && [\text{7 ও 5 এর ল.সা.গু. 35}] \\[8pt]
\text{বা, } & \frac{18x}{35}=\frac{18}{35} \\[8pt]
\text{বা, } & 18x=18 && [\text{উভয়পক্ষকে 35 দিয়ে গুণ করে}] \\
\text{বা, } & x=1 && [\text{উভয়পক্ষকে 18 দিয়ে ভাগ করে}]
\end{aligned}$$

**যাচাই:** $x=1$ হলে বামপক্ষ $=\dfrac57-\dfrac45=\dfrac{25-28}{35}=-\dfrac{3}{35}$ এবং ডানপক্ষ $=\dfrac15-\dfrac27=\dfrac{7-10}{35}=-\dfrac{3}{35}$। দুই পক্ষ সমান।

**উত্তর:** $x=1$
:::
:::

::: tip শুরুতেই ল.সা.গু. দিয়ে গুণ
সব হরের ল.সা.গু. দিয়ে প্রথমেই **প্রতিটি পদকে** গুণ করলে ভগ্নাংশ এক ধাপেই উধাও হয়। উদাহরণ ১-এ $35$ দিয়ে গুণ করলে:
$$25x-28=7x-10 \ \Rightarrow\ 18x=18 \ \Rightarrow\ x=1$$
:::

### দ্বিঘাতের মতো দেখতে সমীকরণ

কিছু সমীকরণে গুণ করলে $y^2$ আসে, অথচ দুই পাশের $y^2$ কাটাকাটি হয়ে যায়। আবার কিছু সমীকরণে চলক থাকে হরে। নিয়ম মেনে সরল করলে প্রতি ধাপে পাওয়া যায় একটি **সমতুল সমীকরণ**, অর্থাৎ একই সমাধানের আরেকটি সমীকরণ। এভাবে এগুলোও শেষে $ax=b$ আকারের একঘাত সমীকরণ হতে পারে। তাই ঘাত ঠিক করবে **সরল করার পরে**, আগে নয়।

::: example উদাহরণ ২
সমাধান করো: $(y-1)(y+2)=(y+4)(y-2)$

::: sol
$$\begin{aligned}
& (y-1)(y+2)=(y+4)(y-2) \\
\text{বা, } & y^2+2y-y-2=y^2-2y+4y-8 && [\text{গুণ করে}] \\
\text{বা, } & y^2+y-2=y^2+2y-8 \\
\text{বা, } & y-2=2y-8 && [\text{উভয়পক্ষ থেকে } y^2 \text{ বিয়োগ করে}] \\
\text{বা, } & y-2y=-8+2 && [\text{পক্ষান্তর করে}] \\
\text{বা, } & -y=-6 \\
\text{বা, } & y=6 && [\text{উভয়পক্ষকে } -1 \text{ দিয়ে গুণ করে}]
\end{aligned}$$

**যাচাই:** $y=6$ হলে বামপক্ষ $=5\times8=40$, ডানপক্ষ $=10\times4=40$।

**উত্তর:** $y=6$
:::
:::

### সমাধান ও সমাধান সেট

প্রশ্নে কখনো চাওয়া হয় "সমাধান", কখনো "সমাধান সেট"। দুটির তথ্য এক, লেখার ধরন আলাদা।

::: compare সমাধান বনাম সমাধান সেট
| বিষয় | সমাধান (মূল) | সমাধান সেট |
|---|---|---|
| কী বোঝায় | চলকের যে মান সমীকরণকে সিদ্ধ করে | সেই সব মান নিয়ে গঠিত সেট |
| কীভাবে লেখে | $x=28$ | $S=\{28\}$ |
| কোনো সমাধান না থাকলে | "সমাধান নেই" | $S=\varnothing$ |
:::
