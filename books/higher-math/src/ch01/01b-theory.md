### উপসেট (Subset)

::: concept পুরোটাই ভেতরে তো?
তোমার স্কুলের দশম শ্রেণির সব শিক্ষার্থীই স্কুলের শিক্ষার্থী। তাই দশম শ্রেণির সেটটি পুরো স্কুলের সেটের উপসেট। $A$ সেটের **একজনও** যদি $B$ এর বাইরে থাকে, তাহলে $A$ আর $B$ এর উপসেট থাকে না।
:::

::: formula উপসেট
$A$ ও $B$ দুটি সেট। $A$ কে $B$ এর **উপসেট** বলা হয় যদি ও কেবল যদি $A$ এর **প্রত্যেক** উপাদান $B$ এরও উপাদান হয়।
$$A\subseteq B \iff \left(x\in A \Rightarrow x\in B\right)$$
$A$ যদি $B$ এর উপসেট না হয়, লিখি $A\nsubseteq B$। এর অর্থ, $A$ তে **অন্তত একটি** উপাদান আছে যা $B$ তে নেই।
:::

$B=\{2,3,5,7\}$ নিয়ে দুটি ঘটনা পাশাপাশি দেখো:

- $A=\{2,3\}$ হলে $2\in B$ এবং $3\in B$। সবাই ভেতরে, তাই $A\subseteq B$।
- $A=\{1,3\}$ হলে $3\in B$, কিন্তু $1\notin B$। একজন বাইরে, তাই $A\nsubseteq B$।

::: fig চিত্র: বাঁয়ে $\{2,3\}\subseteq\{2,3,5,7\}$, ডানে $\{1,3\}\nsubseteq\{2,3,5,7\}$
<svg viewBox="0 0 500 235" width="460" class="anim">
<circle cx="110" cy="110" r="85" class="fillA sA s1"/>
<circle cx="95" cy="115" r="42" class="fillC sC s2"/>
<text x="180" y="38" class="lbl tA s1">B</text>
<text x="160" y="85" class="num s1" text-anchor="middle">5</text>
<text x="155" y="165" class="num s1" text-anchor="middle">7</text>
<text x="95" y="96" class="lbl tC s2" text-anchor="middle">A</text>
<text x="80" y="130" class="num s2" text-anchor="middle">2</text>
<text x="112" y="130" class="num s2" text-anchor="middle">3</text>
<text x="110" y="222" class="bn tC s2" text-anchor="middle">A পুরোটাই B এর ভেতরে</text>
<circle cx="400" cy="110" r="80" class="fillA sA s3"/>
<circle cx="295" cy="115" r="55" class="fillB sB s4"/>
<circle cx="400" cy="110" r="80" class="sA s4"/>
<text x="466" y="40" class="lbl tA s3">B</text>
<text x="400" y="80" class="num s3" text-anchor="middle">2</text>
<text x="435" y="122" class="num s3" text-anchor="middle">5</text>
<text x="395" y="160" class="num s3" text-anchor="middle">7</text>
<text x="244" y="66" class="lbl tB s4" text-anchor="middle">A</text>
<text x="335" y="120" class="num s4" text-anchor="middle">3</text>
<text x="278" y="120" class="num b tB s4" text-anchor="middle">1</text>
<text x="350" y="222" class="bn tB s4" text-anchor="middle">1 উপাদানটি B এর বাইরে</text>
</svg>
:::

::: steps $A\subseteq B$ কি না যাচাই করার ধাপ
1. **শুরু করো $A$ থেকে:** $A$ এর যেকোনো একটি উপাদান $x$ নাও।
2. **শর্ত মেলাও:** দেখাও $x$ উপাদানটি $B$ এর শর্তও মানে, অর্থাৎ $x\in B$।
3. **সিদ্ধান্ত:** $A$ এর **প্রত্যেক** $x$ এর জন্য $x\in B$ হলে $A\subseteq B$। আর $A$ এর **অন্তত একটি** উপাদান $B$ এর বাইরে থাকলে $A\nsubseteq B$; ঐ একটি উপাদান দেখালেই যথেষ্ট।
:::

::: warn
$\in$ আর $\subseteq$ এক জিনিস নয়। $\in$ বসে **উপাদান ও সেটের** মাঝে, $\subseteq$ বসে **দুটি সেটের** মাঝে। $A=\{2,3\}$ হলে $2\in A$ সঠিক, $\{2\}\subseteq A$ সঠিক; কিন্তু $2\subseteq A$ বা $\{2\}\in A$ ভুল।
:::

::: example উদাহরণ ১
$A=\{x : x$ ধনাত্মক পূর্ণসংখ্যা$\}$, $B=\{0\}$ এবং $X=\{x : x$ পূর্ণসংখ্যা$\}$ হলে $A$, $B$ ও $X$ এর মধ্যে সম্পর্ক কী?

::: sol
তালিকা করে লিখি: $A=\{1,2,3,\ldots\}$, $B=\{0\}$, $X=\{\ldots,-2,-1,0,1,2,\ldots\}$।

- প্রত্যেক ধনাত্মক পূর্ণসংখ্যাই পূর্ণসংখ্যা। $\therefore A\subseteq X$
- $B$ এর একমাত্র উপাদান $0$, আর $0$ পূর্ণসংখ্যা। $\therefore B\subseteq X$
- $0\in B$ কিন্তু $0$ ধনাত্মক নয়, তাই $0\notin A$। $\therefore B\nsubseteq A$
- উল্টো দিকেও, $1\in A$ কিন্তু $1\notin B$। $\therefore A\nsubseteq B$

::: fig চিত্র: $X$ এর ভেতরে $A$ ও $B$ আলাদা দুটি উপসেট
<svg viewBox="0 0 440 200" width="400" class="anim">
<rect x="20" y="20" width="400" height="160" pathLength="1" class="draw s1"/>
<ellipse cx="308" cy="108" rx="92" ry="48" class="fillA sA s2"/>
<circle cx="176" cy="108" r="28" class="fillB sB s3"/>
<text x="34" y="44" class="lbl s1">X</text>
<text x="86" y="113" class="num s1" text-anchor="middle">−1, −2, −3, …</text>
<text x="308" y="50" class="lbl tA s2" text-anchor="middle">A</text>
<text x="308" y="113" class="num s2" text-anchor="middle">1, 2, 3, …</text>
<text x="176" y="70" class="lbl tB s3" text-anchor="middle">B</text>
<text x="176" y="113" class="num s3" text-anchor="middle">0</text>
</svg>
:::

**উত্তর:** $A\subseteq X$, $B\subseteq X$, $B\nsubseteq A$ (এবং $A\nsubseteq B$)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩)
$X=\{x : x$ পূর্ণসংখ্যা$\}$।

(ক) $X$ কে সার্বিক সেট ধরে $X$ এর তিনটি উপসেট বর্ণনা করো।

(খ) $X$ এর দুটি উপসেট বর্ণনা করো যাদের কোনোটিই অপরটির উপসেট নয়।

::: sol
এই কাজের সঠিক উত্তর অনেক। নিচে একটি করে দেওয়া হলো।

**(ক)** তিনটি উপসেট:

- $N=\{x : x\in X$ এবং $x>0\}=\{1,2,3,\ldots\}$ — স্বাভাবিক সংখ্যার সেট।
- $M=\{x : x\in X$ এবং $x<0\}=\{-1,-2,-3,\ldots\}$ — ঋণাত্মক পূর্ণসংখ্যার সেট।
- $K=\{x : x\in X$ এবং $x^2\le 4\}=\{-2,-1,0,1,2\}$।

প্রতিটির সব উপাদানই পূর্ণসংখ্যা, তাই $N\subseteq X$, $M\subseteq X$, $K\subseteq X$।

**(খ)** ধরি,

$E=\{x : x$ জোড় পূর্ণসংখ্যা$\}=\{\ldots,-4,-2,0,2,4,\ldots\}$

$T=\{x : x,\ 3$ এর গুণিতক পূর্ণসংখ্যা$\}=\{\ldots,-6,-3,0,3,6,\ldots\}$

- $2\in E$, কিন্তু $2$ সংখ্যাটি $3$ এর গুণিতক নয়, তাই $2\notin T$। $\therefore E\nsubseteq T$
- $3\in T$, কিন্তু $3$ জোড় নয়, তাই $3\notin E$। $\therefore T\nsubseteq E$

দুটিই $X$ এর উপসেট, অথচ কোনোটিই অপরটির উপসেট নয়।

::: fig চিত্র: $E$ ও $T$ — প্রত্যেকেরই নিজস্ব উপাদান আছে
<svg viewBox="0 0 420 235" width="370" class="anim">
<rect x="20" y="15" width="380" height="205" pathLength="1" class="draw s1"/>
<circle cx="150" cy="115" r="85" class="fillA sA s2"/>
<circle cx="270" cy="115" r="85" class="fillB sB s3"/>
<circle cx="150" cy="115" r="85" class="sA s2"/>
<text x="34" y="38" class="lbl s1">X</text>
<text x="76" y="52" class="lbl tA s2" text-anchor="middle">E</text>
<text x="346" y="52" class="lbl tB s3" text-anchor="middle">T</text>
<text x="105" y="95" class="num b tA s2" text-anchor="middle">2</text>
<text x="135" y="125" class="num s2" text-anchor="middle">4</text>
<text x="105" y="155" class="num s2" text-anchor="middle">−2</text>
<text x="210" y="90" class="num s3" text-anchor="middle">0</text>
<text x="210" y="122" class="num s3" text-anchor="middle">6</text>
<text x="210" y="154" class="num s3" text-anchor="middle">−6</text>
<text x="312" y="95" class="num b tB s3" text-anchor="middle">3</text>
<text x="285" y="125" class="num s3" text-anchor="middle">9</text>
<text x="315" y="155" class="num s3" text-anchor="middle">−3</text>
<text x="50" y="208" class="num s4" text-anchor="middle">1</text>
<text x="210" y="208" class="num s4" text-anchor="middle">5</text>
<text x="375" y="208" class="num s4" text-anchor="middle">7</text>
</svg>
:::
:::
:::

### ফাঁকা সেট (Empty Set)

একটি খালি বাক্সও বাক্স; শুধু ভেতরে কিছু নেই। তেমনি যে শর্ত কেউই মানে না, সেই শর্তের সেটও একটি সেট — তার উপাদান সংখ্যা শূন্য।

::: formula ফাঁকা সেট
যে সেটে কোনো উপাদান নেই তাকে **ফাঁকা সেট** বলে। একে $\varnothing$ অথবা $\{\ \}$ লিখে প্রকাশ করা হয়।
:::

::: example উদাহরণ ২
দেখাও যে, $\{x : x$ বাস্তব সংখ্যা এবং $x^2<0\}$ একটি ফাঁকা সেট।

::: sol
যেকোনো বাস্তব সংখ্যা $x$ এর তিনটি অবস্থাই হতে পারে:

- $x>0$ হলে $x^2=x\cdot x>0$ (ধনাত্মক $\times$ ধনাত্মক)।
- $x=0$ হলে $x^2=0$।
- $x<0$ হলে $x^2=x\cdot x>0$ (ঋণাত্মক $\times$ ঋণাত্মক)।

সব ক্ষেত্রেই $x^2\ge 0$। তাই $x^2<0$ মানে এমন কোনো বাস্তব সংখ্যা নেই, সেটটিতে কোনো উপাদান নেই।

::: fig চিত্র: $y=x^2$ এর লেখ কখনো $x$-অক্ষের নিচে নামে না
<svg viewBox="0 0 340 245" width="320" class="anim">
<rect x="20" y="190" width="290" height="42" class="fillB s4" style="stroke:none"/>
<line x1="15" y1="190" x2="318" y2="190" class="axis arrow s1"/>
<line x1="160" y1="236" x2="160" y2="12" class="axis arrow s1"/>
<path d="M 40 28 Q 160 352 280 28" pathLength="1" class="draw thick sA s3"/>
<circle cx="80" cy="118" r="3" class="dot s2"/>
<circle cx="120" cy="172" r="3" class="dot s2"/>
<circle cx="160" cy="190" r="3" class="dot s2"/>
<circle cx="200" cy="172" r="3" class="dot s2"/>
<circle cx="240" cy="118" r="3" class="dot s2"/>
<text x="254" y="122" class="num s2">(2, 4)</text>
<text x="68" y="122" class="num s2" text-anchor="end">(−2, 4)</text>
<text x="326" y="194" class="lbl s1">x</text>
<text x="172" y="18" class="lbl s1">y</text>
<text x="146" y="206" class="lbl s1" text-anchor="middle">O</text>
<text x="292" y="38" class="lbl tA s3">y = x²</text>
<text x="236" y="218" class="bn small tB s4" text-anchor="middle">y &lt; 0: লেখ এখানে নেই</text>
</svg>
:::

**উত্তর:** সেটটি $\varnothing$। (দেখানো হলো)
:::
:::

::: example উদাহরণ ৩
$F=\{x : x$, $2014$ সাল পর্যন্ত ফুটবলের বিশ্বকাপ বিজয়ী আফ্রিকার দেশ$\}$ সেটটি কেমন?

::: sol
$2014$ সাল পর্যন্ত বিশ্বকাপ জিতেছে মোট আটটি দেশ: উরুগুয়ে, ব্রাজিল, আর্জেন্টিনা (দক্ষিণ আমেরিকা) এবং ইতালি, জার্মানি, ইংল্যান্ড, ফ্রান্স, স্পেন (ইউরোপ)। এদের একটিও আফ্রিকার নয়। তাই $F$ এর শর্ত কোনো দেশই মানে না।

**উত্তর:** $F=\varnothing$, অর্থাৎ $F$ একটি ফাঁকা সেট।
:::
:::

::: compare $\varnothing$, $\{0\}$ ও $\{\varnothing\}$ — তিনটি আলাদা সেট
| বৈশিষ্ট্য | $\varnothing$ | $\{0\}$ | $\{\varnothing\}$ |
|---|---|---|---|
| ভেতরে কী আছে | কিছুই নেই | $0$ সংখ্যাটি | ফাঁকা সেটটি নিজে |
| উপাদান সংখ্যা | $0$ | $1$ | $1$ |
| বাক্সের ছবি | খালি বাক্স | «0» লেখা কাগজসহ বাক্স | ভেতরে আরেকটি খালি বাক্স |
:::

### সেট সমতা (Equality of Sets)

::: concept নাম আলাদা, সদস্য একই
স্কুলের «দাবা দল» আর «গণিত ক্লাব» এ যদি হুবহু একই পাঁচজন থাকে, তবে সেট হিসেবে দুটি একই। কে আগে বসল বা কার নাম খাতায় দুবার উঠল, তাতে কিছু যায় আসে না; কে কে **আছে** সেটাই আসল।
:::

::: formula সেট সমতা
$A$ ও $B$ সেটের উপাদানগুলো একই হলে $A$ ও $B$ একই সেট; লিখি $A=B$।
$$A=B \iff A\subseteq B \ \text{ এবং }\ B\subseteq A$$
একই উপাদান বার বার লেখা থাকলেও তা **একবার** থাকার সমান। উপাদান লেখার ক্রম বদলালেও সেট বদলায় না।
:::

**কেন সত্য?** $A\subseteq B$ বলে, $A$ এর কেউ $B$ এর বাইরে নেই। $B\subseteq A$ বলে, $B$ এর কেউ $A$ এর বাইরে নেই। দুটি একসাথে সত্য হলে দুই সেটের উপাদান হুবহু এক। উল্টোভাবে, $A=B$ হলে প্রত্যেকের সব উপাদান অপরটিতে আছে, তাই দুই দিকের উপসেট সম্পর্কই সত্য।

যেমন $A=\{1,2,3,4\}$ এবং $B=\{1,2,2,3,4,4,4\}$ হলে $A=B$।

::: fig চিত্র: পুনরাবৃত্তি বাদ দিলে $\{1,2,2,3,4,4,4\}$ আসলে $\{1,2,3,4\}$
<svg viewBox="0 0 550 190" width="480" class="anim">
<rect x="22" y="24" width="36" height="32" rx="6" class="fillA sA s1"/>
<rect x="82" y="24" width="36" height="32" rx="6" class="fillB sB s1"/>
<rect x="142" y="24" width="36" height="32" rx="6" class="fillB sB s1"/>
<rect x="202" y="24" width="36" height="32" rx="6" class="fillC sC s1"/>
<rect x="262" y="24" width="36" height="32" rx="6" class="fillD sD s1"/>
<rect x="322" y="24" width="36" height="32" rx="6" class="fillD sD s1"/>
<rect x="382" y="24" width="36" height="32" rx="6" class="fillD sD s1"/>
<text x="40" y="45" class="num s1" text-anchor="middle">1</text>
<text x="100" y="45" class="num s1" text-anchor="middle">2</text>
<text x="160" y="45" class="num s1" text-anchor="middle">2</text>
<text x="220" y="45" class="num s1" text-anchor="middle">3</text>
<text x="280" y="45" class="num s1" text-anchor="middle">4</text>
<text x="340" y="45" class="num s1" text-anchor="middle">4</text>
<text x="400" y="45" class="num s1" text-anchor="middle">4</text>
<line x1="40" y1="60" x2="40" y2="130" class="arrow thin s2"/>
<line x1="100" y1="60" x2="124" y2="130" class="arrow thin s3"/>
<line x1="160" y1="60" x2="136" y2="130" class="arrow thin s3"/>
<line x1="220" y1="60" x2="220" y2="130" class="arrow thin s4"/>
<line x1="280" y1="60" x2="330" y2="130" class="arrow thin s5"/>
<line x1="340" y1="60" x2="340" y2="130" class="arrow thin s5"/>
<line x1="400" y1="60" x2="350" y2="130" class="arrow thin s5"/>
<rect x="22" y="136" width="36" height="32" rx="6" class="fillA sA s2"/>
<rect x="112" y="136" width="36" height="32" rx="6" class="fillB sB s3"/>
<rect x="202" y="136" width="36" height="32" rx="6" class="fillC sC s4"/>
<rect x="322" y="136" width="36" height="32" rx="6" class="fillD sD s5"/>
<text x="40" y="157" class="num s2" text-anchor="middle">1</text>
<text x="130" y="157" class="num s3" text-anchor="middle">2</text>
<text x="220" y="157" class="num s4" text-anchor="middle">3</text>
<text x="340" y="157" class="num s5" text-anchor="middle">4</text>
<text x="436" y="45" class="bn s1">B: লেখা ৭ বার</text>
<text x="436" y="157" class="bn s5">A: উপাদান ৪টি</text>
</svg>
:::

::: tip
পরীক্ষায় «প্রমাণ করো $A=B$» এলে কাজ দুই ভাগে ভাগ করো: (১) ধরো $x\in A$, দেখাও $x\in B$; (২) ধরো $x\in B$, দেখাও $x\in A$। ১.৩ অংশে সেটের প্রায় সব সূত্র এভাবেই প্রমাণ হবে।
:::

::: example বাড়তি উদাহরণ ৫ (দুই দিক দেখিয়ে সমতা প্রমাণ)
$T=\{x : x$ ধনাত্মক পূর্ণসংখ্যা এবং $x^2<20\}$ এবং $P=\{x : x$ ধনাত্মক পূর্ণসংখ্যা এবং $\sqrt x\le 2\}$ হলে প্রমাণ করো যে, $T=P$।

::: sol
**প্রথম দিক, $T\subseteq P$:** ধরি $x\in T$। তাহলে $x$ ধনাত্মক পূর্ণসংখ্যা এবং $x^2<20$।

$x\ge 5$ হলে $x^2\ge 25$ হতো, যা $x^2<20$ এর বিরোধী। তাই $x\le 4$, ফলে $\sqrt x\le\sqrt 4=2$।

$\therefore x\in P$, অর্থাৎ $T\subseteq P$।

**দ্বিতীয় দিক, $P\subseteq T$:** ধরি $x\in P$। তাহলে $x$ ধনাত্মক পূর্ণসংখ্যা এবং $\sqrt x\le 2$।

বর্গ করে $x\le 4$, ফলে $x^2\le 16<20$।

$\therefore x\in T$, অর্থাৎ $P\subseteq T$।

দুই দিক মিলিয়ে $T=P$। (প্রমাণিত)

মিলিয়ে দেখো: আগেই তালিকা করে দুটিই $\{1,2,3,4\}$ পেয়েছিলাম।
:::
:::

### প্রকৃত উপসেট (Proper Subset)

::: concept «ভেতরে, কিন্তু সমান নয়»
পুরো পিৎজাও পিৎজার একটি «অংশ» বলা যায়, কিন্তু সত্যিকারের টুকরো মানে কিছু না কিছু বাকি থাকবে। তেমনি $A$ যদি $B$ এর ভেতরে থাকে এবং $B$ তে বাড়তি অন্তত একটি উপাদান থাকে, তবেই $A$ হলো $B$ এর প্রকৃত উপসেট।
:::

::: formula প্রকৃত উপসেট
$A$ কে $B$ এর **প্রকৃত উপসেট** বলা হয় যদি ও কেবল যদি $A\subseteq B$ এবং $A\ne B$ হয়। লিখি $A\subset B$।
$$A\subset B \iff A\subseteq B \ \text{ এবং }\ A\neq B$$
অর্থাৎ $A$ এর প্রত্যেক উপাদান $B$ তে আছে, আর $B$ তে **অন্তত একটি** উপাদান আছে যা $A$ তে নেই।
:::

::: fig চিত্র: $\{1,2\}\subset\{1,2,3\}$ — বাড়তি উপাদানটি $3$
<svg viewBox="0 0 360 200" width="320" class="anim">
<ellipse cx="160" cy="102" rx="135" ry="78" class="fillA sA s1"/>
<circle cx="115" cy="105" r="50" class="fillC sC s2"/>
<text x="285" y="40" class="lbl tA s1">B</text>
<text x="115" y="80" class="lbl tC s2" text-anchor="middle">A</text>
<text x="96" y="118" class="num s2" text-anchor="middle">1</text>
<text x="134" y="118" class="num s2" text-anchor="middle">2</text>
<circle cx="222" cy="98" r="15" class="hl s3"/>
<text x="222" y="103" class="num b tB s3" text-anchor="middle">3</text>
<text x="222" y="136" class="bn small tB s3" text-anchor="middle">A তে নেই</text>
</svg>
:::

::: compare $\subseteq$, $=$ ও $\subset$ এর পার্থক্য
| $B=\{1,2,3\}$ এর সাথে | $A\subseteq B$ | $A=B$ | $A\subset B$ |
|---|---|---|---|
| $A=\{1,2\}$ | হ্যাঁ | না | হ্যাঁ |
| $A=\{3,1,2\}$ | হ্যাঁ | হ্যাঁ | না |
| $A=\{1,4\}$ | না | না | না |
:::

::: formula দুটি সর্বদা সত্য তথ্য
যেকোনো সেট $A$ এর জন্য

(ক) $A\subseteq A$ — প্রত্যেক সেট নিজের উপসেট;

(খ) $\varnothing\subseteq A$ — ফাঁকা সেট প্রত্যেক সেটের উপসেট।
:::

**(ক) এর কারণ:** $x\in A \Rightarrow x\in A$ কথাটি সব সময় সত্য। এটিই $A\subseteq A$ হওয়ার শর্ত।

**(খ) এর কারণ:** উল্টোটা ধরে নিয়ে দেখি কী হয়।

::: steps $\varnothing\subseteq A$ কেন (বিরোধ দেখিয়ে প্রমাণ)
1. **উল্টোটা ধরো:** মনে করি $\varnothing\nsubseteq A$।
2. **ফল কী হয়:** তাহলে $\varnothing$ তে এমন একটি উপাদান $x$ থাকতে হবে যা $A$ তে নেই।
3. **বিরোধ:** কিন্তু $\varnothing$ তে কোনো উপাদানই নেই, তাই এমন $x$ থাকা অসম্ভব।
4. **সিদ্ধান্ত:** ধরে নেওয়া কথাটি ভুল; অতএব $\varnothing\subseteq A$।
:::

::: warn ফাঁকা সেট কি «যেকোনো» সেটের প্রকৃত উপসেট?
পাঠ্যবইয়ে (পৃষ্ঠা ৩) বলা আছে, $\varnothing$ যেকোনো সেটের প্রকৃত উপসেট। কথাটি **ফাঁকা নয় এমন** যেকোনো সেটের জন্য সত্য: $A\ne\varnothing$ হলে $\varnothing\subset A$। কিন্তু $A=\varnothing$ হলে দুই সেট সমান হয়ে যায়, আর প্রকৃত উপসেটের শর্তে সমান হওয়া চলে না। তাই $\varnothing\subseteq\varnothing$ সত্য, কিন্তু $\varnothing$ নিজের প্রকৃত উপসেট নয়।
:::

::: example বাড়তি উদাহরণ ৬ (প্রকৃত উপসেট খুঁজে বের করা)
$B=\{1,2,3\}$ এর সব প্রকৃত উপসেট লেখো।

::: sol
উপাদান সংখ্যা ধরে সাজিয়ে লিখলে কোনোটি বাদ পড়ে না:

- $0$টি উপাদান: $\varnothing$
- $1$টি উপাদান: $\{1\},\ \{2\},\ \{3\}$
- $2$টি উপাদান: $\{1,2\},\ \{1,3\},\ \{2,3\}$
- $3$টি উপাদান: $\{1,2,3\}$ — এটি $B$ নিজেই, তাই প্রকৃত উপসেট নয়।

**উত্তর:** $\varnothing,\{1\},\{2\},\{3\},\{1,2\},\{1,3\},\{2,3\}$ — মোট $7$টি।
:::
:::
