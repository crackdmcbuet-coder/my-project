### নিশ্ছেদ সেট (Disjoint Set)

::: concept একজনও মিল নেই
একই সময়ে দুই মাঠে দুটি খেলা চলছে। একজন খেলোয়াড় একসাথে দুই মাঠে থাকতে পারে না। তাই দুই মাঠের খেলোয়াড়দের সেটে কোনো সাধারণ উপাদান নেই। ভেনচিত্রে এমন দুটি সেটের বৃত্ত একটি আরেকটিকে স্পর্শও করে না।
:::

::: formula নিশ্ছেদ সেট
$A\cap B=\varnothing$ হলে $A$ ও $B$ কে নিশ্ছেদ সেট বলে।
:::

::: fig চিত্র: দুটি সেটের তিন রকম অবস্থান
<svg viewBox="0 0 540 160" width="520" class="anim">
<path d="M92.5 49.38 A38 38 0 0 1 92.5 110.62 A38 38 0 0 1 92.5 49.38 Z" class="fillC nostroke s1"/>
<circle cx="70" cy="80" r="38" class="s1"/>
<circle cx="115" cy="80" r="38" class="s1"/>
<text x="50" y="86" class="lbl s1" text-anchor="middle">A</text>
<text x="136" y="86" class="lbl s1" text-anchor="middle">B</text>
<text x="92" y="145" class="bn s1" text-anchor="middle">আংশিক মিল: A ∩ B ≠ ∅</text>
<circle cx="272" cy="80" r="48" class="s2"/>
<circle cx="285" cy="88" r="26" class="fillC s2"/>
<text x="242" y="68" class="lbl s2" text-anchor="middle">A</text>
<text x="285" y="94" class="lbl s2" text-anchor="middle">B</text>
<text x="272" y="145" class="lbl s2" text-anchor="middle">B ⊆ A</text>
<circle cx="408" cy="80" r="36" class="fillB s3"/>
<circle cx="492" cy="80" r="36" class="fillB s3"/>
<text x="408" y="86" class="lbl s3" text-anchor="middle">A</text>
<text x="492" y="86" class="lbl s3" text-anchor="middle">B</text>
<text x="450" y="145" class="bn s3" text-anchor="middle">নিশ্ছেদ: সাধারণ উপাদান নেই</text>
</svg>
:::

::: example উদাহরণ ৯
$A=\{x : x \text{ ধনাত্মক পূর্ণসংখ্যা}\}$ এবং $B=\{x : x \text{ ঋণাত্মক পূর্ণসংখ্যা}\}$। $A$ ও $B$ কি নিশ্ছেদ?

::: sol
$A=\{1,2,3,\ldots\}$ এর সব উপাদান $0$ এর চেয়ে বড়, আর $B=\{-1,-2,-3,\ldots\}$ এর সব উপাদান $0$ এর চেয়ে ছোট। কোনো সংখ্যা একই সাথে $0$ এর চেয়ে বড় ও ছোট হতে পারে না। তাই $A\cap B=\varnothing$।

**উত্তর:** হ্যাঁ, $A$ ও $B$ নিশ্ছেদ।
:::
:::

পরের দুটি উদাহরণে সেটের উপাদান বাস্তব সংখ্যা। এদের সব উপাদান তালিকা করে লেখা যায় না, তাই সংখ্যারেখায় এঁকে ভাবাই সহজ। ভরাট বিন্দু মানে সংখ্যাটি সেটে **আছে** ($\leq$), ফাঁপা বিন্দু মানে **নেই** ($<$)।

::: example উদাহরণ ১০
$A=\{x : x\in\mathbb{R} \text{ এবং } 0\leq x\leq 2\}$ এবং $B=\{x : x\in\mathbb{N} \text{ এবং } 0\leq x\leq 2\}$। $A\cup B$ ও $A\cap B$ নির্ণয় করো।

::: sol
$\mathbb{N}=\{1,2,3,\ldots\}$, এতে $0$ নেই। তাই $B=\{1,2\}$।

$A$-তে আছে $0$ থেকে $2$ পর্যন্ত **সব** বাস্তব সংখ্যা, যেমন $0,\ 0.5,\ 1,\ \sqrt2,\ 2$।

::: fig চিত্র: $A$ একটানা রেখাংশ, $B$ মাত্র দুটি বিন্দু
<svg viewBox="0 0 430 150" width="400" class="anim">
<line x1="15" y1="120" x2="425" y2="120" class="axis arrow2"/>
<line x1="40" y1="115" x2="40" y2="125" class="axis"/>
<text x="40" y="142" class="num" text-anchor="middle">−1</text>
<line x1="130" y1="115" x2="130" y2="125" class="axis"/>
<text x="130" y="142" class="num" text-anchor="middle">0</text>
<line x1="220" y1="115" x2="220" y2="125" class="axis"/>
<text x="220" y="142" class="num" text-anchor="middle">1</text>
<line x1="310" y1="115" x2="310" y2="125" class="axis"/>
<text x="310" y="142" class="num" text-anchor="middle">2</text>
<line x1="400" y1="115" x2="400" y2="125" class="axis"/>
<text x="400" y="142" class="num" text-anchor="middle">3</text>
<line x1="130" y1="40" x2="310" y2="40" pathLength="1" class="draw thick sA s1"/>
<circle cx="130" cy="40" r="5" class="fillBlue sA s1"/>
<circle cx="310" cy="40" r="5" class="fillBlue sA s1"/>
<text x="100" y="46" class="lbl tA s1" text-anchor="middle">A</text>
<circle cx="220" cy="80" r="5" class="fillRed sR s2"/>
<circle cx="310" cy="80" r="5" class="fillRed sR s2"/>
<text x="100" y="86" class="lbl tR s2" text-anchor="middle">B</text>
</svg>
:::

$1$ ও $2$ দুটিই $A$-তে আছে, তাই $B\subseteq A$। ফলে

- $B$ যোগ করলে $A$-তে নতুন কিছু আসে না: $A\cup B=A$
- সাধারণ উপাদান $B$-এর সবগুলোই: $A\cap B=B=\{1,2\}$

**উত্তর:** $A\cup B=A=\{x : x\in\mathbb{R} \text{ এবং } 0\leq x\leq 2\}$, $A\cap B=B=\{1,2\}$
:::
:::

::: example উদাহরণ ১১
$A=\{x : x\in\mathbb{R} \text{ এবং } 1\leq x\leq 2\}$ এবং $B=\{x : x\in\mathbb{R} \text{ এবং } 0<x<1\}$। $A\cup B$ ও $A\cap B$ নির্ণয় করো।

::: sol
::: fig চিত্র: $A$, $B$ ও $A\cup B$ সংখ্যারেখায়
<svg viewBox="0 0 430 180" width="400" class="anim">
<line x1="15" y1="150" x2="425" y2="150" class="axis arrow2"/>
<line x1="40" y1="145" x2="40" y2="155" class="axis"/>
<text x="40" y="172" class="num" text-anchor="middle">−1</text>
<line x1="130" y1="145" x2="130" y2="155" class="axis"/>
<text x="130" y="172" class="num" text-anchor="middle">0</text>
<line x1="220" y1="145" x2="220" y2="155" class="axis"/>
<text x="220" y="172" class="num" text-anchor="middle">1</text>
<line x1="310" y1="145" x2="310" y2="155" class="axis"/>
<text x="310" y="172" class="num" text-anchor="middle">2</text>
<line x1="400" y1="145" x2="400" y2="155" class="axis"/>
<text x="400" y="172" class="num" text-anchor="middle">3</text>
<line x1="220" y1="35" x2="310" y2="35" pathLength="1" class="draw thick sA s1"/>
<circle cx="220" cy="35" r="5" class="fillBlue sA s1"/>
<circle cx="310" cy="35" r="5" class="fillBlue sA s1"/>
<line x1="135" y1="70" x2="215" y2="70" pathLength="1" class="draw thick sR s2"/>
<circle cx="130" cy="70" r="5" class="fillW sR s2"/>
<circle cx="220" cy="70" r="5" class="fillW sR s2"/>
<line x1="135" y1="108" x2="310" y2="108" pathLength="1" class="draw thick sC s3"/>
<circle cx="130" cy="108" r="5" class="fillW sC s3"/>
<circle cx="310" cy="108" r="5" class="fillGreen sC s3"/>
<text x="100" y="41" class="lbl tA s1" text-anchor="middle">A</text>
<text x="100" y="76" class="lbl tR s2" text-anchor="middle">B</text>
<text x="88" y="114" class="lbl tC s3" text-anchor="middle">A ∪ B</text>
</svg>
:::

**সংযোগ:** $B$ ঢেকে রাখে $0$ ও $1$ এর মাঝের সব সংখ্যা, আর $A$ শুরু হয় ঠিক $1$ থেকে। তাই মাঝে কোনো ফাঁক থাকে না। $0$ কোনো সেটেই নেই, $2$ আছে $A$-তে।
$$A\cup B=\{x : x\in\mathbb{R} \text{ এবং } 0<x\leq 2\}$$

**ছেদ:** $x\in A$ হলে $x\geq 1$, আর $x\in B$ হলে $x<1$। দুটি শর্ত একসাথে সত্য হতে পারে না।
$$A\cap B=\varnothing$$

**উত্তর:** $A\cup B=\{x : x\in\mathbb{R} \text{ এবং } 0<x\leq 2\}$ এবং $A\cap B=\varnothing$, অর্থাৎ $A$ ও $B$ নিশ্ছেদ।
:::
:::

::: warn
- $x\in\mathbb{R}$ আর $x\in\mathbb{N}$ এর পার্থক্য খেয়াল করো। $\{x : x\in\mathbb{R},\ 0\leq x\leq 2\}$ লিখতে $\{0,1,2\}$ লিখলে ভুল, কারণ $0.5$, $\sqrt2$ এর মতো অসংখ্য সংখ্যাও এতে আছে।
- প্রান্তবিন্দুতে সাবধান। উদাহরণ ১১-এ $B$-এর শর্ত $0<x\leq 1$ হলে $A\cap B=\{1\}$ হতো, তখন সেট দুটি আর নিশ্ছেদ থাকত না।
:::

### কার্তেসীয় গুণজসেট (Cartesian Product Set)

::: concept জামা আর প্যান্টের জোড়া
তোমার $2$টি জামা ও $3$টি প্যান্ট আছে। একটি জামার সাথে একটি প্যান্ট মিলিয়ে পরলে মোট $2\times3=6$ রকম সাজ হয়। প্রতিটি সাজ একটি **ক্রমজোড়** (জামা, প্যান্ট)। সব ক্রমজোড়ের সেটই কার্তেসীয় গুণজ।
:::

::: formula কার্তেসীয় গুণজসেট
$$A\times B=\{(x,y) : x\in A \text{ এবং } y\in B\}$$
ক্রমজোড়ের **প্রথম** পদ আসে $A$ থেকে, **দ্বিতীয়** পদ আসে $B$ থেকে।
:::

$A$-তে $m$টি ও $B$-তে $n$টি উপাদান থাকলে $A$-এর প্রত্যেক উপাদানের সাথে $n$টি করে জোড়া হয়। তাই $A\times B$-তে মোট $m\times n$টি ক্রমজোড় থাকে।

::: example উদাহরণ ১২
$A=\{1,2\}$ এবং $B=\{a,b,c\}$ হলে $A\times B$ নির্ণয় করো।

::: sol
$A$-এর একটি করে উপাদান ধরে $B$-এর সব উপাদানের সাথে জোড়া বানাই:

| $A\times B$ | $a$ | $b$ | $c$ |
|---|---|---|---|
| $1$ | $(1,a)$ | $(1,b)$ | $(1,c)$ |
| $2$ | $(2,a)$ | $(2,b)$ | $(2,c)$ |

::: fig চিত্র: $A\times B$ এর প্রতিটি বিন্দু একটি ক্রমজোড়
<svg viewBox="0 0 300 220" width="290" class="anim">
<line x1="70" y1="40" x2="70" y2="190" class="grid"/>
<line x1="180" y1="40" x2="180" y2="190" class="grid"/>
<line x1="40" y1="150" x2="250" y2="150" class="grid"/>
<line x1="40" y1="105" x2="250" y2="105" class="grid"/>
<line x1="40" y1="60" x2="250" y2="60" class="grid"/>
<line x1="40" y1="190" x2="275" y2="190" class="axis arrow"/>
<line x1="40" y1="190" x2="40" y2="25" class="axis arrow"/>
<text x="288" y="196" class="lbl tA" text-anchor="middle">A</text>
<text x="40" y="16" class="lbl tB" text-anchor="middle">B</text>
<text x="70" y="210" class="num" text-anchor="middle">1</text>
<text x="180" y="210" class="num" text-anchor="middle">2</text>
<text x="24" y="155" class="lbl" text-anchor="middle">a</text>
<text x="24" y="110" class="lbl" text-anchor="middle">b</text>
<text x="24" y="65" class="lbl" text-anchor="middle">c</text>
<circle cx="70" cy="150" r="4" class="fillBlue sA s1"/>
<text x="80" y="144" class="num s1" text-anchor="start">(1, a)</text>
<circle cx="70" cy="105" r="4" class="fillBlue sA s2"/>
<text x="80" y="99" class="num s2" text-anchor="start">(1, b)</text>
<circle cx="70" cy="60" r="4" class="fillBlue sA s3"/>
<text x="80" y="54" class="num s3" text-anchor="start">(1, c)</text>
<circle cx="180" cy="150" r="4" class="fillRed sR s4"/>
<text x="190" y="144" class="num s4" text-anchor="start">(2, a)</text>
<circle cx="180" cy="105" r="4" class="fillRed sR s5"/>
<text x="190" y="99" class="num s5" text-anchor="start">(2, b)</text>
<circle cx="180" cy="60" r="4" class="fillRed sR s6"/>
<text x="190" y="54" class="num s6" text-anchor="start">(2, c)</text>
</svg>
:::

মোট $2\times3=6$টি ক্রমজোড় পাওয়ার কথা, পেয়েছিও $6$টি।

**উত্তর:** $A\times B=\{(1,a),(1,b),(1,c),(2,a),(2,b),(2,c)\}$
:::
:::

::: warn
- ক্রমজোড়ে ক্রম গুরুত্বপূর্ণ: $(1,a)\neq(a,1)$। তাই উদাহরণ ১২-এ $B\times A=\{(a,1),(a,2),(b,1),(b,2),(c,1),(c,2)\}$, যা $A\times B$ থেকে আলাদা।
- $(1,a)$ একটি ক্রমজোড়, আর $\{1,a\}$ একটি সেট। দ্বিতীয় বন্ধনীতে ক্রমের কোনো ভূমিকা নেই: $\{1,a\}=\{a,1\}$। তাই $A\times B$-এর উপাদান লিখতে প্রথম বন্ধনীই দেবে।
:::
