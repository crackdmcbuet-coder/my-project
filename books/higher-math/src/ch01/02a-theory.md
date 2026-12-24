## ১.২ সেট প্রক্রিয়া, শক্তি সেট ও ভেনচিত্র

সংখ্যাকে যেমন যোগ-বিয়োগ করে নতুন সংখ্যা পাও, তেমনি সেটের উপর কিছু প্রক্রিয়া চালিয়ে নতুন সেট পাওয়া যায়। এই অংশের সব প্রক্রিয়া এক নজরে দেখে নাও, তারপর একটি একটি করে শেখো।

::: cards এই অংশের প্রক্রিয়াগুলো
- **অন্তর $A\setminus B$**
  $A$-তে আছে, কিন্তু $B$-তে নেই।
- **পূরক $A'$**
  সার্বিক সেটে আছে, কিন্তু $A$-তে নেই।
- **শক্তি সেট $P(A)$**
  $A$-এর সব উপসেট একসাথে।
- **সংযোগ $A\cup B$**
  অন্তত একটিতে আছে।
- **ছেদ $A\cap B$**
  দুটিতেই আছে।
- **কার্তেসীয় গুণজ $A\times B$**
  $A$ থেকে একটি, $B$ থেকে একটি নিয়ে সব ক্রমজোড়।
:::

### সেটের অন্তর (Difference of Sets)

::: concept বাজারের ফর্দ থেকে বাদ দেওয়া
বাজারের ফর্দে আছে চাল, ডাল, তেল ও লবণ। রান্নাঘরে আগে থেকেই আছে তেল, লবণ ও চিনি। তাহলে কিনতে হবে শুধু চাল ও ডাল। ফর্দ থেকে সেই জিনিসগুলোই কাটা গেল যেগুলো রান্নাঘরে আছে। চিনি ফর্দেই ছিল না, তাই চিনি নিয়ে ভাবতে হয়নি। এটাই সেটের অন্তর।
:::

::: formula সেটের অন্তর
$$A\setminus B=\{x : x\in A \text{ এবং } x\notin B\}$$
একে পড়া হয় «$A$ বাদ $B$»। $A$-এর যে উপাদানগুলো $B$-তেও আছে, সেগুলো $A$ থেকে সরালে $A\setminus B$ পাওয়া যায়।

সবসময় $A\setminus B\subseteq A$।
:::

শেষ কথাটি কেন সত্য? $x\in A\setminus B$ হলে সংজ্ঞা অনুযায়ী $x\in A$। অর্থাৎ $A\setminus B$-এর প্রত্যেক উপাদান $A$-তে আছে, তাই $A\setminus B\subseteq A$।

::: example উদাহরণ ৪
$A=\{0,1,2,3,4,5,6,7,8,9\}$ এবং $B=\{0,2,4,6,8,10\}$ হলে $A\setminus B$ নির্ণয় করো। $B\setminus A$ কি একই সেট?

::: sol
$A$-এর উপাদানগুলোর মধ্যে $0,2,4,6,8$ সেট $B$-তেও আছে। এগুলো $A$ থেকে বাদ দিলে থাকে $1,3,5,7,9$।
$$A\setminus B=\{1,3,5,7,9\}$$

$B\setminus A$ পেতে $B$ থেকে শুরু করতে হবে। $B$-এর উপাদানগুলোর মধ্যে শুধু $10$ সেট $A$-তে নেই।
$$B\setminus A=\{10\}$$

**উত্তর:** $A\setminus B=\{1,3,5,7,9\}$; $B\setminus A=\{10\}$, তাই দুটি একই সেট নয়।

::: fig চিত্র: উদাহরণ ৪ — রঙিন অংশটি $A\setminus B$
<svg viewBox="0 0 380 210" width="360" class="anim">
<path d="M190 52.55 A70 70 0 1 0 190 167.45 A70 70 0 0 1 190 52.55 Z" class="fillA nostroke s4"/>
<circle cx="150" cy="110" r="70" pathLength="1" class="draw s1 sA"/>
<circle cx="230" cy="110" r="70" pathLength="1" class="draw s2 sB"/>
<text x="100" y="34" class="lbl tA s1" text-anchor="middle">A</text>
<text x="280" y="34" class="lbl tB s2" text-anchor="middle">B</text>
<text x="190" y="84" class="num s3" text-anchor="middle">0</text>
<text x="178" y="108" class="num s3" text-anchor="middle">2</text>
<text x="202" y="108" class="num s3" text-anchor="middle">4</text>
<text x="178" y="134" class="num s3" text-anchor="middle">6</text>
<text x="202" y="134" class="num s3" text-anchor="middle">8</text>
<text x="112" y="84" class="num s4" text-anchor="middle">1</text>
<text x="136" y="84" class="num s4" text-anchor="middle">3</text>
<text x="98" y="114" class="num s4" text-anchor="middle">5</text>
<text x="124" y="114" class="num s4" text-anchor="middle">7</text>
<text x="118" y="144" class="num s4" text-anchor="middle">9</text>
<text x="268" y="114" class="num s5" text-anchor="middle">10</text>
<text x="60" y="202" class="lbl tA s4" text-anchor="middle">A ∖ B</text>
<line x1="70" y1="186" x2="102" y2="152" class="lead s4"/>
</svg>
:::
:::
:::

::: warn
- $A\setminus B$ আর $B\setminus A$ সাধারণত আলাদা। কোন সেট **থেকে** বাদ যাচ্ছে, সেটি আগে দেখো।
- $B$-এর যে উপাদান $A$-তে নেই (এখানে $10$), তা $A\setminus B$-তে লেখা যাবে না।
:::

### পূরক সেট (Complementary Set)

::: concept হাজিরা খাতা
শ্রেণির সব শিক্ষার্থীর সেট $U$, আর আজ যারা উপস্থিত তাদের সেট $A$। তাহলে যারা অনুপস্থিত তারাই $A$-এর পূরক সেট। «অনুপস্থিত কারা» বলতে গেলে আগে পুরো শ্রেণির তালিকাটি জানতে হয়। তাই সার্বিক সেট ছাড়া পূরক সেটের কোনো অর্থ নেই।
:::

::: formula পূরক সেট
$U$ সার্বিক সেট এবং $A\subseteq U$ হলে
$$A'=A^c=U\setminus A=\{x : x\in U \text{ এবং } x\notin A\}$$
:::

::: example উদাহরণ ৫
সার্বিক সেট $U$ সকল পূর্ণসংখ্যার সেট এবং $A$ সকল ঋণাত্মক পূর্ণসংখ্যার সেট হলে $A'$ নির্ণয় করো।

::: sol
$$U=\{\ldots,-3,-2,-1,0,1,2,3,\ldots\},\qquad A=\{\ldots,-3,-2,-1\}$$
$U$ থেকে ঋণাত্মক পূর্ণসংখ্যাগুলো বাদ দিলে থাকে $0$ এবং ধনাত্মক পূর্ণসংখ্যাগুলো।

**উত্তর:** $A'=\{0,1,2,3,\ldots\}$
:::
:::

::: warn
«ঋণাত্মক নয়» মানেই «ধনাত্মক» নয়। $0$ ঋণাত্মকও নয়, ধনাত্মকও নয়। তাই উদাহরণ ৫-এর $A'$-এ $0$ অবশ্যই থাকবে।
:::

::: tip
সার্বিক সেট বদলালে পূরক সেটও বদলায়। $A=\{1,2\}$ ধরো। $U=\{1,2,3\}$ হলে $A'=\{3\}$, কিন্তু $U=\{1,2,3,4\}$ হলে $A'=\{3,4\}$।
:::

### শক্তি সেট (Power Set)

::: concept চটপটির সাথে কী কী নেবে?
দোকানে বাড়তি দেওয়া যায় ডিম আর টক। তুমি কত রকমভাবে চাইতে পারো? কিছুই না, শুধু ডিম, শুধু টক, অথবা দুটিই — মোট $4$ রকম। প্রতিটি পছন্দই $\{\text{ডিম},\text{টক}\}$ সেটের একটি উপসেট। এই সব পছন্দের পুরো তালিকাটিই শক্তি সেট।
:::

::: formula শক্তি সেট
$A$ সেটের **সকল উপসেট** নিয়ে গঠিত সেটকে $A$-এর শক্তি সেট বলে। একে $P(A)$ লেখা হয়।

$\varnothing\subseteq A$ এবং $A\subseteq A$ সবসময় সত্য। তাই $\varnothing$ ও $A$ দুটিই $P(A)$-এর উপাদান।
:::

| সেট $A$ | শক্তি সেট $P(A)$ | $A$-এর উপাদান | $P(A)$-এর উপাদান |
|---|---|---|---|
| $\varnothing$ | $\{\varnothing\}$ | $0$ | $1=2^0$ |
| $\{a\}$ | $\{\varnothing,\{a\}\}$ | $1$ | $2=2^1$ |
| $\{a,b\}$ | $\{\varnothing,\{a\},\{b\},\{a,b\}\}$ | $2$ | $4=2^2$ |
| $\{a,b,c\}$ | $\{\varnothing,\{a\},\{b\},\{c\},\{a,b\},\{a,c\},\{b,c\},\{a,b,c\}\}$ | $3$ | $8=2^3$ |

::: formula উপসেটের সংখ্যা
$A$ সেটের উপাদান সংখ্যা $n$ হলে $P(A)$-এর উপাদান সংখ্যা, অর্থাৎ $A$-এর উপসেটের সংখ্যা, $2^n$।
:::

**কেন $2^n$?** একটি উপসেট বানাতে প্রত্যেক উপাদানের জন্য দুটি সিদ্ধান্তের একটি নিতে হয়: «নেব» অথবা «নেব না»। $n$টি উপাদানের জন্য মোট উপায় $\underbrace{2\times2\times\cdots\times2}_{n\text{ টি}}=2^n$। নিচের ছবিতে $\{a,b,c\}$ সেটের ক্ষেত্রে তিনবার সিদ্ধান্ত নিয়ে $2^3=8$টি উপসেট পাওয়া গেছে।

::: fig চিত্র: $\{a,b,c\}$ থেকে তিনটি সিদ্ধান্তে $8$টি উপসেট
<svg viewBox="0 0 500 300" width="480" class="anim">
<text x="90" y="18" class="bn b tA s1" text-anchor="middle">a নেব?</text>
<text x="210" y="18" class="bn b tB s2" text-anchor="middle">b নেব?</text>
<text x="330" y="18" class="bn b tC s3" text-anchor="middle">c নেব?</text>
<line x1="34" y1="168" x2="146" y2="104" pathLength="1" class="draw s1 sA"/>
<text x="90" y="127" class="bn small s1" text-anchor="middle">হ্যাঁ</text>
<line x1="34" y1="168" x2="146" y2="232" pathLength="1" class="draw s1 sG"/>
<text x="90" y="217" class="bn small s1" text-anchor="middle">না</text>
<line x1="154" y1="104" x2="266" y2="72" pathLength="1" class="draw s2 sB"/>
<text x="210" y="79" class="bn small s2" text-anchor="middle">হ্যাঁ</text>
<line x1="154" y1="104" x2="266" y2="136" pathLength="1" class="draw s2 sG"/>
<text x="210" y="137" class="bn small s2" text-anchor="middle">না</text>
<line x1="154" y1="232" x2="266" y2="200" pathLength="1" class="draw s2 sB"/>
<text x="210" y="207" class="bn small s2" text-anchor="middle">হ্যাঁ</text>
<line x1="154" y1="232" x2="266" y2="264" pathLength="1" class="draw s2 sG"/>
<text x="210" y="265" class="bn small s2" text-anchor="middle">না</text>
<line x1="274" y1="72" x2="386" y2="56" pathLength="1" class="draw s3 sC"/>
<text x="330" y="55" class="bn small s3" text-anchor="middle">হ্যাঁ</text>
<line x1="274" y1="72" x2="386" y2="88" pathLength="1" class="draw s3 sG"/>
<text x="330" y="97" class="bn small s3" text-anchor="middle">না</text>
<line x1="274" y1="136" x2="386" y2="120" pathLength="1" class="draw s3 sC"/>
<text x="330" y="119" class="bn small s3" text-anchor="middle">হ্যাঁ</text>
<line x1="274" y1="136" x2="386" y2="152" pathLength="1" class="draw s3 sG"/>
<text x="330" y="161" class="bn small s3" text-anchor="middle">না</text>
<line x1="274" y1="200" x2="386" y2="184" pathLength="1" class="draw s3 sC"/>
<text x="330" y="183" class="bn small s3" text-anchor="middle">হ্যাঁ</text>
<line x1="274" y1="200" x2="386" y2="216" pathLength="1" class="draw s3 sG"/>
<text x="330" y="225" class="bn small s3" text-anchor="middle">না</text>
<line x1="274" y1="264" x2="386" y2="248" pathLength="1" class="draw s3 sC"/>
<text x="330" y="247" class="bn small s3" text-anchor="middle">হ্যাঁ</text>
<line x1="274" y1="264" x2="386" y2="280" pathLength="1" class="draw s3 sG"/>
<text x="330" y="289" class="bn small s3" text-anchor="middle">না</text>
<circle cx="30" cy="168" r="3" class="dot s1"/>
<circle cx="150" cy="104" r="3" class="dot s1"/>
<circle cx="150" cy="232" r="3" class="dot s1"/>
<circle cx="270" cy="72" r="3" class="dot s2"/>
<circle cx="270" cy="136" r="3" class="dot s2"/>
<circle cx="270" cy="200" r="3" class="dot s2"/>
<circle cx="270" cy="264" r="3" class="dot s2"/>
<circle cx="390" cy="56" r="3" class="dot s3"/>
<circle cx="390" cy="88" r="3" class="dot s3"/>
<circle cx="390" cy="120" r="3" class="dot s3"/>
<circle cx="390" cy="152" r="3" class="dot s3"/>
<circle cx="390" cy="184" r="3" class="dot s3"/>
<circle cx="390" cy="216" r="3" class="dot s3"/>
<circle cx="390" cy="248" r="3" class="dot s3"/>
<circle cx="390" cy="280" r="3" class="dot s3"/>
<rect x="402" y="44" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="61" class="num s4" text-anchor="middle">{a, b, c}</text>
<rect x="402" y="76" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="93" class="num s4" text-anchor="middle">{a, b}</text>
<rect x="402" y="108" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="125" class="num s4" text-anchor="middle">{a, c}</text>
<rect x="402" y="140" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="157" class="num s4" text-anchor="middle">{a}</text>
<rect x="402" y="172" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="189" class="num s4" text-anchor="middle">{b, c}</text>
<rect x="402" y="204" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="221" class="num s4" text-anchor="middle">{b}</text>
<rect x="402" y="236" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="253" class="num s4" text-anchor="middle">{c}</text>
<rect x="402" y="268" width="86" height="24" rx="6" class="fillA sA s4"/>
<text x="445" y="285" class="num s4" text-anchor="middle">∅</text>
</svg>
:::

::: steps কোনো উপসেট বাদ না দিয়ে $P(A)$ লেখার নিয়ম
1. **শূন্য উপাদান:** প্রথমেই $\varnothing$ লেখো।
2. **এক উপাদান:** প্রতিটি উপাদান নিয়ে একটি করে সেট লেখো।
3. **দুই, তিন, … উপাদান:** বর্ণক্রম বা ছোট থেকে বড় ক্রম ধরে সাজিয়ে লেখো, যেন কোনোটি বাদ না পড়ে।
4. **পুরো সেট:** শেষে $A$ নিজে।
5. **গুনে মেলাও:** মোট সংখ্যা $2^n$ হলো কি না দেখো।
:::

::: warn শক্তি সেটে $\in$ আর $\subseteq$ গুলিয়ে ফেলো না
$P(A)$-এর উপাদানগুলো নিজেরাই **সেট**। $A=\{a,b\}$ হলে
- $\{a\}\in P(A)$ সত্য, কিন্তু $a\in P(A)$ সত্য নয়।
- $\varnothing$ আর $\{\varnothing\}$ এক নয়। প্রথমটিতে কোনো উপাদান নেই, দ্বিতীয়টিতে একটি উপাদান আছে, সেটি $\varnothing$। তাই $P(\varnothing)=\{\varnothing\}$ ফাঁকা সেট নয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৪)
(ক) $U=\{1,2,3,4,5,6,7,8,9,10\}$ হলে তালিকা পদ্ধতিতে লেখো:

(১) $A=\{x : x\in U,\ 5x>37\}$ $\qquad$ (২) $B=\{x : x\in U,\ x+5<12\}$

(৩) $C=\{x : x\in U,\ 6<2x<17\}$ $\qquad$ (৪) $D=\{x : x\in U,\ x^2<37\}$

(খ) $U=\{x : x\in \mathbb{Z}^+,\ 1\leq x\leq 20\}$ হলে তালিকা পদ্ধতিতে লেখো:

(১) $A=\{x : x,\ 2 \text{ এর গুণিতক}\}$ $\qquad$ (২) $B=\{x : x,\ 5 \text{ এর গুণিতক}\}$ $\qquad$ (৩) $C=\{x : x,\ 10 \text{ এর গুণিতক}\}$

এই তথ্য থেকে $C\subset A$, $B\subset A$, $C\subset B$ এর কোনটি সত্য, কোনটি মিথ্যা বলো।

(গ) $A=\{a,b,c,d,e\}$ হলে $P(A)$ নির্ণয় করো।

::: sol
**(ক)** প্রথমে শর্তটি থেকে $x$-এর সীমা বের করো, তারপর $U$ থেকে মানানসই সংখ্যাগুলো বেছে নাও।

(১) $5x>37 \Rightarrow x>\dfrac{37}{5}=7.4$। $U$-তে $7.4$ এর চেয়ে বড় সংখ্যা $8,9,10$। $\therefore A=\{8,9,10\}$

(২) $x+5<12 \Rightarrow x<7$। $\therefore B=\{1,2,3,4,5,6\}$

(৩) $6<2x<17 \Rightarrow 3<x<8.5$। $3$ নিজে থাকবে না। $\therefore C=\{4,5,6,7,8\}$

(৪) $6^2=36<37$ কিন্তু $7^2=49>37$। তাই $x$-এর সবচেয়ে বড় মান $6$। $\therefore D=\{1,2,3,4,5,6\}$

লক্ষ করো, শর্ত আলাদা হলেও $B=D$, কারণ উপাদানগুলো একই।

**(খ)** $U=\{1,2,3,\ldots,20\}$

(১) $A=\{2,4,6,8,10,12,14,16,18,20\}$

(২) $B=\{5,10,15,20\}$

(৩) $C=\{10,20\}$

| উক্তি | সত্য/মিথ্যা | কারণ |
|:---|:---|:---|
| $C\subset A$ | সত্য | $10$ ও $20$ দুটিই $A$-তে আছে এবং $C\neq A$ |
| $B\subset A$ | মিথ্যা | $5\in B$ কিন্তু $5\notin A$ ($15$-ও নেই) |
| $C\subset B$ | সত্য | $10$ ও $20$ দুটিই $B$-তে আছে এবং $C\neq B$ |

**(গ)** $A$-এর উপাদান $5$টি, তাই উপসেট হবে $2^5=32$টি। উপাদান সংখ্যা ধরে সাজিয়ে লিখি:

| উপাদান সংখ্যা | উপসেট | কয়টি |
|---|:---|---|
| $0$ | $\varnothing$ | $1$ |
| $1$ | $\{a\},\{b\},\{c\},\{d\},\{e\}$ | $5$ |
| $2$ | $\{a,b\},\{a,c\},\{a,d\},\{a,e\},\{b,c\},$ $\{b,d\},\{b,e\},\{c,d\},\{c,e\},\{d,e\}$ | $10$ |
| $3$ | $\{a,b,c\},\{a,b,d\},\{a,b,e\},\{a,c,d\},\{a,c,e\},$ $\{a,d,e\},\{b,c,d\},\{b,c,e\},\{b,d,e\},\{c,d,e\}$ | $10$ |
| $4$ | $\{a,b,c,d\},\{a,b,c,e\},\{a,b,d,e\},$ $\{a,c,d,e\},\{b,c,d,e\}$ | $5$ |
| $5$ | $\{a,b,c,d,e\}$ | $1$ |

মোট $1+5+10+10+5+1=32$টি, হিসাব মিলেছে।

**উত্তর:** উপরের $32$টি উপসেটকে উপাদান হিসেবে নিয়ে গঠিত সেটই $P(A)$; অর্থাৎ
$$\begin{aligned}
P(A)=\{&\varnothing,\{a\},\{b\},\{c\},\{d\},\{e\},\{a,b\},\{a,c\},\{a,d\},\{a,e\},\\
&\{b,c\},\{b,d\},\{b,e\},\{c,d\},\{c,e\},\{d,e\},\\
&\{a,b,c\},\{a,b,d\},\{a,b,e\},\{a,c,d\},\{a,c,e\},\\
&\{a,d,e\},\{b,c,d\},\{b,c,e\},\{b,d,e\},\{c,d,e\},\\
&\{a,b,c,d\},\{a,b,c,e\},\{a,b,d,e\},\{a,c,d,e\},\\
&\{b,c,d,e\},\{a,b,c,d,e\}\}
\end{aligned}$$
:::
:::

#### সংযোগ ও ছেদের সাথে শক্তি সেট

পরের সমস্যা দুটিতে $\cup$ ও $\cap$ লাগবে। আগের শ্রেণি থেকে মনে করো: $\cup$ মানে দুই সেটের সব উপাদান একসাথে, $\cap$ মানে শুধু সাধারণ উপাদান। একটু পরেই এদের সংজ্ঞা বিস্তারিত আসছে।

::: example উদাহরণ ৬
$A=\{a,b\}$ এবং $B=\{b,c\}$ হলে দেখাও যে, $P(A)\cup P(B)\subseteq P(A\cup B)$।

::: sol
**ধাপ ১: বামপক্ষ।**
$$\begin{aligned}
P(A)&=\{\varnothing,\{a\},\{b\},\{a,b\}\}\\
P(B)&=\{\varnothing,\{b\},\{c\},\{b,c\}\}\\
\therefore P(A)\cup P(B)&=\{\varnothing,\{a\},\{b\},\{c\},\{a,b\},\{b,c\}\}
\end{aligned}$$
$\varnothing$ ও $\{b\}$ দুটি সেটেই আছে, তবু একবার করেই লেখা হলো।

**ধাপ ২: ডানপক্ষ।** $A\cup B=\{a,b,c\}$। তাই
$$P(A\cup B)=\{\varnothing,\{a\},\{b\},\{c\},\{a,b\},\{a,c\},\{b,c\},\{a,b,c\}\}$$

**ধাপ ৩: তুলনা।** $P(A)\cup P(B)$-এর $6$টি উপাদানের প্রত্যেকটি $P(A\cup B)$-তে আছে।

$\therefore P(A)\cup P(B)\subseteq P(A\cup B)$ **(দেখানো হলো)**
:::
:::

::: tip
উদাহরণ ৬-এ $P(A\cup B)$-তে বাড়তি আছে $\{a,c\}$ ও $\{a,b,c\}$। এই দুটি উপসেটে $A$-এর নিজস্ব উপাদান $a$ আর $B$-এর নিজস্ব উপাদান $c$ একসাথে আছে। তাই এরা একা $A$-এরও উপসেট নয়, একা $B$-এরও নয়। এমন «মিশ্র» উপসেটই $P(A)\cup P(B)$ থেকে বাদ পড়ে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫)
(ক) $A=\{1,2,3\}$, $B=\{1,2\}$, $C=\{2,3\}$ এবং $D=\{1,3\}$ হলে দেখাও যে, $P(A)=\{A,B,C,D,\{1\},\{2\},\{3\},\varnothing\}$।

(খ) $A=\{1,2\}$ এবং $B=\{2,5\}$ হলে দেখাও যে,

(১) $P(A)\cap P(B)=P(A\cap B)$ $\qquad$ (২) $P(A)\cup P(B)\neq P(A\cup B)$

::: sol
**(ক)** $A=\{1,2,3\}$ এর উপসেটগুলো উপাদান সংখ্যা ধরে সাজাই:

- তিন উপাদানের: $\{1,2,3\}=A$
- দুই উপাদানের: $\{1,2\}=B$, $\{2,3\}=C$, $\{1,3\}=D$
- এক উপাদানের: $\{1\},\{2\},\{3\}$
- শূন্য উপাদানের: $\varnothing$

মোট $1+3+3+1=8=2^3$টি, অর্থাৎ কোনো উপসেট বাদ পড়েনি।

$\therefore P(A)=\{A,B,C,D,\{1\},\{2\},\{3\},\varnothing\}$ **(দেখানো হলো)**

**(খ)**
$$P(A)=\{\varnothing,\{1\},\{2\},\{1,2\}\},\qquad P(B)=\{\varnothing,\{2\},\{5\},\{2,5\}\}$$

**(১)** দুটি শক্তি সেটে সাধারণ উপাদান $\varnothing$ ও $\{2\}$।
$$P(A)\cap P(B)=\{\varnothing,\{2\}\}$$
আবার, $A\cap B=\{2\}$, তাই $P(A\cap B)=\{\varnothing,\{2\}\}$।

$\therefore P(A)\cap P(B)=P(A\cap B)$ **(দেখানো হলো)**

**(২)**
$$P(A)\cup P(B)=\{\varnothing,\{1\},\{2\},\{5\},\{1,2\},\{2,5\}\}$$
আবার, $A\cup B=\{1,2,5\}$, তাই
$$P(A\cup B)=\{\varnothing,\{1\},\{2\},\{5\},\{1,2\},\{1,5\},\{2,5\},\{1,2,5\}\}$$
$\{1,5\}\in P(A\cup B)$ কিন্তু $\{1,5\}\notin P(A)\cup P(B)$।

$\therefore P(A)\cup P(B)\neq P(A\cup B)$ **(দেখানো হলো)**
:::
:::

::: tip
দুটি সেট **সমান নয়** দেখাতে এমন একটি উপাদান দেখানোই যথেষ্ট, যা একটিতে আছে কিন্তু অন্যটিতে নেই। **সমান** দেখাতে হলে সব উপাদান মেলাতে হয়।
:::
