### সেটের অন্তর (Difference of Sets)

::: concept নিজেরটা থেকে অন্যেরটা বাদ
তোমার কাছে $1$ থেকে $5$ নম্বর কার্ড আছে: $A=\{1,2,3,4,5\}$। খেলার নিয়মে $B=\{3,5\}$ নম্বরের কার্ড জমা দিতে হবে। জমা দেওয়ার পর হাতে থাকে $\{1,2,4\}$। এটিই $A$ বাদ $B$।
:::

::: formula সেটের অন্তর
$A$-এর যে উপাদানগুলো $B$-তে নেই, তাদের সেটকে $A$ ও $B$-এর অন্তর বলে। লেখা হয় $A\setminus B$ বা $A-B$, পড়া হয়: $A$ বাদ $B$।
$$A\setminus B=\{x : x\in A,\ x\notin B\}$$
:::

উপরের কার্ডের হিসাবটি লেখা যায় $A-B=\{1,2,3,4,5\}-\{3,5\}=\{1,2,4\}$।

::: fig চিত্র: বামে $A=\{1,2,3,4,5\}$, $B=\{3,5\}$ এর অন্তর; ডানে আংশিক মিল আছে এমন দুই সেটের অন্তর। কমলা অংশ $A-B$
<svg viewBox="0 0 430 202" width="410" class="anim">
<path fill-rule="evenodd" d="M 40 95 a 80 80 0 1 0 160 0 a 80 80 0 1 0 -160 0 Z M 112 105 a 36 36 0 1 0 72 0 a 36 36 0 1 0 -72 0 Z" class="fillB s4"/>
<circle cx="120" cy="95" r="80" pathLength="1" class="draw s1"/>
<circle cx="148" cy="105" r="36" pathLength="1" class="draw s2"/>
<text x="48" y="34" class="lbl s1" text-anchor="middle">A</text>
<text x="148" y="87" class="lbl s2" text-anchor="middle">B</text>
<text x="136" y="115" class="num s3" text-anchor="middle">3</text>
<text x="161" y="115" class="num s3" text-anchor="middle">5</text>
<text x="92" y="62" class="num s3" text-anchor="middle">1</text>
<text x="74" y="104" class="num s3" text-anchor="middle">2</text>
<text x="98" y="146" class="num s3" text-anchor="middle">4</text>
<text x="120" y="193" class="lbl s4" text-anchor="middle">A − B</text>
<path d="M 332 54.01 A 52 52 0 1 0 332 135.99 A 52 52 0 0 1 332 54.01 Z" class="fillB s6"/>
<circle cx="300" cy="95" r="52" pathLength="1" class="draw s5"/>
<circle cx="364" cy="95" r="52" pathLength="1" class="draw s5"/>
<text x="254" y="48" class="lbl s5" text-anchor="middle">A</text>
<text x="410" y="48" class="lbl s5" text-anchor="middle">B</text>
<text x="332" y="193" class="lbl s6" text-anchor="middle">A − B</text>
</svg>
:::

::: example উদাহরণ ৬
$P=\{x : x,\ 12 \text{ এর গুণনীয়কসমূহ}\}$ এবং $Q=\{x : x,\ 3 \text{ এর গুণিতক এবং } x\leq 12\}$ হলে $P-Q$ নির্ণয় করো।

::: sol
**ধাপ ১: তালিকা পদ্ধতিতে লিখি।** $12=1\times12=2\times6=3\times4$, তাই $12$-এর গুণনীয়ক $1,2,3,4,6,12$।
$$P=\{1,2,3,4,6,12\}$$
$12$ পর্যন্ত $3$-এর (ধনাত্মক) গুণিতক $3,6,9,12$।
$$Q=\{3,6,9,12\}$$
**ধাপ ২: $P$ থেকে $Q$-এর উপাদান বাদ দিই।** $P$-এর $3,6,12$ সংখ্যা তিনটি $Q$-তেও আছে, এগুলো কাটা যাবে। $Q$-এর $9$ তো $P$-তে নেই-ই, তাই $9$ নিয়ে কিছু করার নেই।
$$\begin{aligned}
P-Q &= \{1,2,3,4,6,12\}-\{3,6,9,12\} \\
&= \{1,2,4\}
\end{aligned}$$
**উত্তর:** $\{1,2,4\}$
:::
:::

::: warn ক্রম উল্টালে উত্তর বদলায়
সাধারণত $A-B\neq B-A$। উদাহরণ ৬-এ $P-Q=\{1,2,4\}$, কিন্তু $Q-P=\{9\}$। সব সময় **প্রথম** সেট থেকে শুরু করো; দ্বিতীয় সেটের বাড়তি উপাদান উত্তরে আসবে না।
:::

### সার্বিক সেট (Universal Set)

::: concept আলোচনার সীমানা
"যারা আজ আসেনি তাদের নাম লেখো" বললে প্রথমেই প্রশ্ন আসে, কাদের মধ্যে? শ্রেণির মধ্যে, নাকি পুরো স্কুলের মধ্যে? আগে থেকে ঠিক করা এই পুরো সীমানাটিই **সার্বিক সেট**।
:::

::: formula সার্বিক সেট
আলোচনার সব সেট যে নির্দিষ্ট সেটের উপসেট, তাকে ঐ উপসেটগুলোর সাপেক্ষে সার্বিক সেট বলে। একে সাধারণত $U$ দিয়ে লেখা হয়, তবে অন্য প্রতীকও চলে।
:::

- $A=\{x,y\}$, $B=\{x,y,z\}$ হলে $A\subseteq B$। তাই $A$-এর সাপেক্ষে $B$ সার্বিক সেট।
- সব জোড় স্বাভাবিক সংখ্যার সেট $C=\{2,4,6,\ldots\}$ এবং $N=\{1,2,3,4,5,6,\ldots\}$ হলে $C\subseteq N$। তাই $C$-এর সাপেক্ষে সার্বিক সেট $N$।

সার্বিক সেট প্রসঙ্গের উপর নির্ভর করে। প্রশ্নে $U$ যা দেওয়া থাকবে, সেটিই ধরবে।

### পূরক সেট (Complement of a Set)

::: concept যারা বাদ পড়ল
শ্রেণির সব শিক্ষার্থী $U$, আজ যারা উপস্থিত তারা $A$। তাহলে অনুপস্থিতরা হলো $U$-এর ভেতরে কিন্তু $A$-এর বাইরে। উপস্থিত আর অনুপস্থিত মিলে পুরো শ্রেণি *পূর্ণ* হয়, তাই নাম **পূরক**।
:::

::: formula পূরক সেট
$U$ সার্বিক সেট এবং $A\subseteq U$ হলে $U$-এর যে উপাদানগুলো $A$-তে নেই, তাদের সেট $A$-এর পূরক সেট। লেখা হয় $A^c$ বা $A'$, পড়া হয়: $A$ এর পূরক (Complement of Set $A$)।
$$A^c=U\setminus A=\{x : x\in U,\ x\notin A\}$$
**কোনো সেটের প্রেক্ষিতে পূরক:** $P$-এর যেসব উপাদান $Q$-তে নেই, তাদের সেটকে $P$-এর প্রেক্ষিতে $Q$-এর পূরক বলে: $Q^c=P\setminus Q$।
:::

::: fig চিত্র: আয়তটি $U$, বৃত্তটি $A$; বৃত্তের বাইরের রঙিন অংশ $A^c$
<svg viewBox="0 0 320 190" width="300" class="anim">
<path fill-rule="evenodd" d="M 10 10 h 300 v 170 h -300 Z M 157 95 a 58 58 0 1 0 116 0 a 58 58 0 1 0 -116 0 Z" class="fillB s3"/>
<rect x="10" y="10" width="300" height="170" pathLength="1" class="draw s1"/>
<circle cx="215" cy="95" r="58" pathLength="1" class="draw s2"/>
<text x="294" y="32" class="lbl s1" text-anchor="middle">U</text>
<text x="215" y="100" class="lbl s2" text-anchor="middle">A</text>
<text x="80" y="100" class="lbl s3" text-anchor="middle">A<tspan dy="-7" class="small">c</tspan></text>
</svg>
:::

::: example উদাহরণ ৭
$U=\{1,2,3,4,5,6,7\}$, $A=\{2,4,6,7\}$ এবং $B=\{1,3,5\}$ হলে $A^c$ ও $B^c$ নির্ণয় করো।

::: sol
$U$ থেকে $A$-এর উপাদান $2,4,6,7$ বাদ দিই:
$$\begin{aligned}
A^c=U\setminus A &= \{1,2,3,4,5,6,7\}\setminus\{2,4,6,7\} \\
&= \{1,3,5\}
\end{aligned}$$
$U$ থেকে $B$-এর উপাদান $1,3,5$ বাদ দিই:
$$\begin{aligned}
B^c=U\setminus B &= \{1,2,3,4,5,6,7\}\setminus\{1,3,5\} \\
&= \{2,4,6,7\}
\end{aligned}$$
**উত্তর:** $A^c=\{1,3,5\}$ এবং $B^c=\{2,4,6,7\}$

লক্ষ করো, এখানে $A^c=B$ এবং $B^c=A$: সেট দুটি একে অপরের পূরক।
:::
:::

::: tip পূরক যাচাই
$U$ সসীম হলে $A$ ও $A^c$-এর উপাদান সংখ্যা যোগ করলে $U$-এর উপাদান সংখ্যা হতে হবে, আর দুটিতে কোনো মিল থাকবে না। উদাহরণ ৭-এ $4+3=7$, ঠিক আছে। পূরকের পূরক নিলে আবার মূল সেট ফেরে: $(A^c)^c=A$।
:::

### সংযোগ সেট (Union of Sets)

::: concept দুই তালিকা এক করা
তুমি বাজার থেকে আনবে $\{$চাল, ডাল, তেল$\}$, মা বললেন $\{$ডাল, চিনি$\}$। দুজনের তালিকা মিলিয়ে একটি তালিকা করলে হয় $\{$চাল, ডাল, তেল, চিনি$\}$। "ডাল" দুই তালিকায় থাকলেও একবারই লেখো।
:::

::: formula সংযোগ সেট
দুই বা তার বেশি সেটের **সব** উপাদান নিয়ে গঠিত সেট তাদের সংযোগ সেট। $A$ ও $B$-এর সংযোগ $A\cup B$, পড়া হয়: $A$ সংযোগ $B$ ($A$ Union $B$)।
$$A\cup B=\{x : x\in A \text{ অথবা } x\in B\}$$
এখানে "অথবা" মানে **অন্তত একটিতে**; দুটিতেই থাকলেও চলবে।
:::

::: example উদাহরণ ৮
$C=\{3,4,5\}$ এবং $D=\{4,6,8\}$ হলে $C\cup D$ নির্ণয় করো।

::: sol
$C$-এর সব উপাদান $3,4,5$ লিখি। এরপর $D$ থেকে যেগুলো এখনও লেখা হয়নি, অর্থাৎ $6,8$, যোগ করি। $4$ আগেই এসেছে, তাই আর লিখব না।
$$C\cup D=\{3,4,5\}\cup\{4,6,8\}=\{3,4,5,6,8\}$$

::: fig চিত্র: $C\cup D$; দুই বৃত্তের পুরো এলাকা রঙিন
<svg viewBox="0 0 300 192" width="300" class="anim">
<path d="M 150 40.77 A 65 65 0 1 0 150 143.23 A 65 65 0 1 0 150 40.77 Z" class="fillA s5"/>
<circle cx="110" cy="92" r="65" pathLength="1" class="draw s1"/>
<circle cx="190" cy="92" r="65" pathLength="1" class="draw s2"/>
<text x="48" y="36" class="lbl s1" text-anchor="middle">C</text>
<text x="252" y="36" class="lbl s2" text-anchor="middle">D</text>
<text x="150" y="97" class="num s3" text-anchor="middle">4</text>
<text x="86" y="74" class="num s4" text-anchor="middle">3</text>
<text x="86" y="122" class="num s4" text-anchor="middle">5</text>
<text x="214" y="74" class="num s4" text-anchor="middle">6</text>
<text x="214" y="122" class="num s4" text-anchor="middle">8</text>
<text x="150" y="184" class="lbl s5" text-anchor="middle">C ∪ D</text>
</svg>
:::

**উত্তর:** $\{3,4,5,6,8\}$
:::
:::

### ছেদ সেট (Intersection of Sets)

::: concept যা দুজনেরই আছে
আগের বাজারের তালিকা দুটিতে মিল কোথায়? শুধু "ডাল"-এ। দুই সেটের এই **সাধারণ** অংশই ছেদ সেট।
:::

::: formula ছেদ সেট
দুই বা তার বেশি সেটের **সাধারণ** উপাদান নিয়ে গঠিত সেট তাদের ছেদ সেট। $A$ ও $B$-এর ছেদ $A\cap B$, পড়া হয়: $A$ ছেদ $B$ ($A$ intersection $B$)।
$$A\cap B=\{x : x\in A \text{ এবং } x\in B\}$$
তিনটি সেটের ক্ষেত্রে $A\cap B\cap C$-তে থাকে কেবল সেই উপাদান, যা **তিনটি সেটেই** আছে।
:::

::: fig চিত্র: রঙিন অংশ বামে $A\cap B$, ডানে $A\cap B\cap C$
<svg viewBox="0 0 490 240" width="410" class="anim">
<path d="M 121 82 A 60 60 0 0 1 121 178 A 60 60 0 0 1 121 82 Z" class="fillC s3"/>
<circle cx="85" cy="130" r="60" pathLength="1" class="draw s1"/>
<circle cx="157" cy="130" r="60" pathLength="1" class="draw s2"/>
<text x="58" y="135" class="lbl s1" text-anchor="middle">A</text>
<text x="184" y="135" class="lbl s2" text-anchor="middle">B</text>
<text x="121" y="232" class="lbl s3" text-anchor="middle">A ∩ B</text>
<path d="M 370 105.28 A 60 60 0 0 1 388.73 137.72 A 60 60 0 0 1 351.27 137.72 A 60 60 0 0 1 370 105.28 Z" class="fillC s7"/>
<circle cx="330" cy="150" r="60" pathLength="1" class="draw s4"/>
<circle cx="410" cy="150" r="60" pathLength="1" class="draw s5"/>
<circle cx="370" cy="80.72" r="60" pathLength="1" class="draw s6"/>
<text x="304" y="170" class="lbl s4" text-anchor="middle">A</text>
<text x="436" y="170" class="lbl s5" text-anchor="middle">B</text>
<text x="370" y="62" class="lbl s6" text-anchor="middle">C</text>
<text x="370" y="232" class="lbl s7" text-anchor="middle">A ∩ B ∩ C</text>
</svg>
:::

::: example উদাহরণ ৯
$P=\{x\in N : 2<x\leq 6\}$ এবং $Q=\{x\in N : x \text{ জোড় সংখ্যা এবং } x\leq 8\}$ হলে $P\cap Q$ নির্ণয় করো।

::: sol
**ধাপ ১:** $2<x\leq6$ শর্তে $2$ নেই কিন্তু $6$ আছে। তাই $P=\{3,4,5,6\}$।

**ধাপ ২:** $8$ পর্যন্ত জোড় স্বাভাবিক সংখ্যা $2,4,6,8$। তাই $Q=\{2,4,6,8\}$।

**ধাপ ৩:** দুটিতেই আছে $4$ ও $6$।
$$P\cap Q=\{3,4,5,6\}\cap\{2,4,6,8\}=\{4,6\}$$

::: fig চিত্র: $P\cap Q$; মাঝের সাধারণ অংশ রঙিন
<svg viewBox="0 0 300 192" width="260" class="anim">
<path d="M 150 40.77 A 65 65 0 0 1 150 143.23 A 65 65 0 0 1 150 40.77 Z" class="fillC s5"/>
<circle cx="110" cy="92" r="65" pathLength="1" class="draw s1"/>
<circle cx="190" cy="92" r="65" pathLength="1" class="draw s2"/>
<text x="48" y="36" class="lbl s1" text-anchor="middle">P</text>
<text x="252" y="36" class="lbl s2" text-anchor="middle">Q</text>
<text x="150" y="80" class="num s3" text-anchor="middle">4</text>
<text x="150" y="118" class="num s3" text-anchor="middle">6</text>
<text x="86" y="74" class="num s4" text-anchor="middle">3</text>
<text x="86" y="122" class="num s4" text-anchor="middle">5</text>
<text x="214" y="74" class="num s4" text-anchor="middle">2</text>
<text x="214" y="122" class="num s4" text-anchor="middle">8</text>
<text x="150" y="184" class="lbl s5" text-anchor="middle">P ∩ Q</text>
</svg>
:::

**উত্তর:** $\{4,6\}$
:::
:::

::: example অতিরিক্ত উদাহরণ: তিনটি সেটের ছেদ
$A$, $B$ ও $C$ যথাক্রমে $12$, $18$ ও $20$-এর সব গুণনীয়কের সেট। $A\cap B\cap C$ নির্ণয় করো।

::: sol
$$\begin{aligned}
A&=\{1,2,3,4,6,12\} \\
B&=\{1,2,3,6,9,18\} \\
C&=\{1,2,4,5,10,20\}
\end{aligned}$$
প্রথমে দুটির ছেদ, তারপর ফলের সাথে তৃতীয়টির ছেদ নিই।
$$\begin{aligned}
A\cap B &= \{1,2,3,6\} \\
(A\cap B)\cap C &= \{1,2,3,6\}\cap\{1,2,4,5,10,20\}=\{1,2\}
\end{aligned}$$
**উত্তর:** $A\cap B\cap C=\{1,2\}$
:::
:::

### নিশ্ছেদ সেট (Disjoint Set)

::: formula নিশ্ছেদ সেট
দুটি সেটের কোনো সাধারণ উপাদান না থাকলে তারা **পরস্পর নিশ্ছেদ**। অর্থাৎ
$$A\cap B=\varnothing \text{ হলে } A \text{ ও } B \text{ পরস্পর নিশ্ছেদ সেট।}$$
:::

যেমন $A=\{1,2,3\}$ ও $B=\{4,5\}$। $A$-এর $1,2,3$-এর কোনোটিই $B$-তে নেই, তাই $A\cap B=\varnothing$ এবং সেট দুটি পরস্পর নিশ্ছেদ। ভেনচিত্রে এদের বৃত্ত দুটি আলাদা থাকে, একটি অপরটিকে ছেদ করে না।

::: warn ফাঁকা ছেদ লেখার নিয়ম
সাধারণ উপাদান না থাকলে লেখো $A\cap B=\varnothing$ অথবা $A\cap B=\{\ \}$। $\{\varnothing\}$ বা $\{0\}$ লিখলে ভুল হবে, কারণ এ দুটি ফাঁকা নয়; প্রতিটিতে একটি করে উপাদান আছে।
:::

### চার প্রক্রিয়া এক নজরে

::: fig চিত্র: চার সেট প্রক্রিয়ার ভেনচিত্র; প্রতিটিতে রঙিন অংশই উত্তর
<svg viewBox="0 0 540 392" width="430" class="anim">
<g class="s1">
<path d="M 133 44.77 A 50 50 0 1 0 133 123.23 A 50 50 0 1 0 133 44.77 Z" class="fillA"/>
</g>
<rect x="10" y="8" width="250" height="150" class="thin"/>
<text x="246" y="26" class="lbl" text-anchor="middle">U</text>
<circle cx="102" cy="84" r="50" class="thin"/>
<circle cx="164" cy="84" r="50" class="thin"/>
<text x="78" y="89" class="lbl" text-anchor="middle">A</text>
<text x="188" y="89" class="lbl" text-anchor="middle">B</text>
<text x="128" y="182" class="bn b s1" text-anchor="end">সংযোগ:</text>
<text x="138" y="182" class="lbl s1" text-anchor="start">A ∪ B</text>
<g class="s2">
<path d="M 403 44.77 A 50 50 0 0 1 403 123.23 A 50 50 0 0 1 403 44.77 Z" class="fillC"/>
</g>
<rect x="280" y="8" width="250" height="150" class="thin"/>
<text x="516" y="26" class="lbl" text-anchor="middle">U</text>
<circle cx="372" cy="84" r="50" class="thin"/>
<circle cx="434" cy="84" r="50" class="thin"/>
<text x="348" y="89" class="lbl" text-anchor="middle">A</text>
<text x="458" y="89" class="lbl" text-anchor="middle">B</text>
<text x="398" y="182" class="bn b s2" text-anchor="end">ছেদ:</text>
<text x="408" y="182" class="lbl s2" text-anchor="start">A ∩ B</text>
<g class="s3">
<path d="M 133 244.77 A 50 50 0 1 0 133 323.23 A 50 50 0 0 1 133 244.77 Z" class="fillD"/>
</g>
<rect x="10" y="208" width="250" height="150" class="thin"/>
<text x="246" y="226" class="lbl" text-anchor="middle">U</text>
<circle cx="102" cy="284" r="50" class="thin"/>
<circle cx="164" cy="284" r="50" class="thin"/>
<text x="78" y="289" class="lbl" text-anchor="middle">A</text>
<text x="188" y="289" class="lbl" text-anchor="middle">B</text>
<text x="128" y="382" class="bn b s3" text-anchor="end">অন্তর:</text>
<text x="138" y="382" class="lbl s3" text-anchor="start">A − B</text>
<g class="s4">
<path fill-rule="evenodd" d="M 280 208 h 250 v 150 h -250 Z M 355 284 a 50 50 0 1 0 100 0 a 50 50 0 1 0 -100 0 Z" class="fillB"/>
</g>
<rect x="280" y="208" width="250" height="150" class="thin"/>
<text x="516" y="226" class="lbl" text-anchor="middle">U</text>
<circle cx="405" cy="284" r="50" class="thin"/>
<text x="405" y="289" class="lbl" text-anchor="middle">A</text>
<text x="398" y="382" class="bn b s4" text-anchor="end">পূরক:</text>
<text x="408" y="382" class="lbl s4" text-anchor="start">A<tspan dy="-6" class="small">c</tspan></text>
</svg>
:::

::: compare সংযোগ, ছেদ, অন্তর ও পূরক
| প্রক্রিয়া | চিহ্ন | $x$ কখন থাকবে | মনে রাখার শব্দ |
|---|---|---|---|
| সংযোগ | $A\cup B$ | $x\in A$ অথবা $x\in B$ | সব |
| ছেদ | $A\cap B$ | $x\in A$ এবং $x\in B$ | মিল |
| অন্তর | $A\setminus B$ | $x\in A$ কিন্তু $x\notin B$ | শুধু প্রথমটির |
| পূরক | $A^c$ | $x\in U$ কিন্তু $x\notin A$ | বাইরের সব |
:::

::: steps সেট প্রক্রিয়ার অঙ্ক করার ধাপ
1. **তালিকা করো:** সেট গঠন পদ্ধতিতে দেওয়া সব সেট আগে তালিকা পদ্ধতিতে লেখো। $<$ আর $\leq$ খেয়াল করো।
2. **বন্ধনীর ভেতর আগে:** $(A\cup B)^c$ এর মতো রাশিতে আগে বন্ধনীর কাজ, পরে বাইরের কাজ।
3. **পূরক থাকলে $U$ দেখো:** $A^c$ বের করতে সব সময় $U$ থেকে বাদ দাও।
4. **মিলিয়ে দেখো:** ভেনচিত্রে সাধারণ উপাদান আগে মাঝখানে বসাও, তারপর বাকিগুলো। কোনো উপাদান দুবার বা বাদ পড়ল কি না দেখো।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৭)
$U=\{1,3,5,9,7,11\}$, $E=\{1,5,9\}$ এবং $F=\{3,7,11\}$ হলে $E^c\cup F^c$ এবং $E^c\cap F^c$ নির্ণয় করো।

::: sol
**ধাপ ১: পূরক দুটি বের করি।**
$$\begin{aligned}
E^c=U\setminus E &= \{1,3,5,9,7,11\}\setminus\{1,5,9\}=\{3,7,11\} \\
F^c=U\setminus F &= \{1,3,5,9,7,11\}\setminus\{3,7,11\}=\{1,5,9\}
\end{aligned}$$
**ধাপ ২: সংযোগ।**
$$E^c\cup F^c=\{3,7,11\}\cup\{1,5,9\}=\{1,3,5,7,9,11\}=U$$
**ধাপ ৩: ছেদ।** $\{3,7,11\}$ ও $\{1,5,9\}$-এর কোনো সাধারণ উপাদান নেই।
$$E^c\cap F^c=\{3,7,11\}\cap\{1,5,9\}=\varnothing$$

::: fig চিত্র: $E$ ও $F$ নিশ্ছেদ এবং দুটি মিলেই পুরো $U$; $E$-এর বাইরে আছে কেবল $F$-এর উপাদান
<svg viewBox="0 0 340 170" width="320" class="anim">
<rect x="10" y="10" width="320" height="150" pathLength="1" class="draw s1"/>
<circle cx="95" cy="88" r="58" class="fillA s2"/>
<circle cx="245" cy="88" r="58" class="fillB s3"/>
<text x="316" y="30" class="lbl s1" text-anchor="middle">U</text>
<text x="38" y="38" class="lbl s2" text-anchor="middle">E</text>
<text x="188" y="38" class="lbl s3" text-anchor="middle">F</text>
<text x="95" y="66" class="num s2" text-anchor="middle">1</text>
<text x="72" y="112" class="num s2" text-anchor="middle">5</text>
<text x="118" y="112" class="num s2" text-anchor="middle">9</text>
<text x="245" y="66" class="num s3" text-anchor="middle">3</text>
<text x="222" y="112" class="num s3" text-anchor="middle">7</text>
<text x="268" y="112" class="num s3" text-anchor="middle">11</text>
</svg>
:::

**উত্তর:** $E^c\cup F^c=\{1,3,5,7,9,11\}$ এবং $E^c\cap F^c=\varnothing$
:::
:::
