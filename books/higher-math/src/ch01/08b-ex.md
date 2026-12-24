::: q ২১
দেওয়া আছে, $A=\{x: 2<x\leq 5,\ x\in\mathbb{R}\}$ এবং $B=\{x: 1\leq x<3,\ x\in\mathbb{R}\}$। নিম্নের সেটগুলো সেট গঠন পদ্ধতিতে প্রকাশ করো:

(ক) $A\cap B$  (খ) $A'\cap B'$  (গ) $A'\cup B$
:::
::: sol
প্রশ্নে সার্বিক সেট আলাদা করে বলা নেই; $x\in\mathbb{R}$ বলে এখানে $U=\mathbb{R}$ ধরা হলো।

::: fig চিত্র: সংখ্যারেখায় সেটগুলো (ভরাট বিন্দু = প্রান্তবিন্দু আছে, ফাঁকা বিন্দু = নেই)
<svg viewBox="0 0 456 212" width="456" class="anim">
<line x1="176" y1="14" x2="176" y2="180" class="grid"/>
<line x1="220" y1="14" x2="220" y2="180" class="grid"/>
<line x1="264" y1="14" x2="264" y2="180" class="grid"/>
<line x1="352" y1="14" x2="352" y2="180" class="grid"/>
<line x1="88" y1="180" x2="440" y2="180" class="axis arrow2"/>
<line x1="132" y1="176" x2="132" y2="184" class="thin"/>
<text x="132" y="200" class="num" text-anchor="middle">0</text>
<line x1="176" y1="176" x2="176" y2="184" class="thin"/>
<text x="176" y="200" class="num" text-anchor="middle">1</text>
<line x1="220" y1="176" x2="220" y2="184" class="thin"/>
<text x="220" y="200" class="num" text-anchor="middle">2</text>
<line x1="264" y1="176" x2="264" y2="184" class="thin"/>
<text x="264" y="200" class="num" text-anchor="middle">3</text>
<line x1="308" y1="176" x2="308" y2="184" class="thin"/>
<text x="308" y="200" class="num" text-anchor="middle">4</text>
<line x1="352" y1="176" x2="352" y2="184" class="thin"/>
<text x="352" y="200" class="num" text-anchor="middle">5</text>
<line x1="396" y1="176" x2="396" y2="184" class="thin"/>
<text x="396" y="200" class="num" text-anchor="middle">6</text>
<text x="74" y="31" class="lbl tA s1" text-anchor="end">A</text>
<line x1="220" y1="26" x2="352" y2="26" class="thick sA s1"/>
<circle cx="220" cy="26" r="4" class="fillW sA s1"/>
<circle cx="352" cy="26" r="4" class="dot sA s1"/>
<text x="74" y="61" class="lbl tB s2" text-anchor="end">B</text>
<line x1="176" y1="56" x2="264" y2="56" class="thick sB s2"/>
<circle cx="176" cy="56" r="4" class="dot sB s2"/>
<circle cx="264" cy="56" r="4" class="fillW sB s2"/>
<text x="74" y="91" class="lbl tC s3" text-anchor="end">A ∩ B</text>
<line x1="220" y1="86" x2="264" y2="86" class="thick sC s3"/>
<circle cx="220" cy="86" r="4" class="fillW sC s3"/>
<circle cx="264" cy="86" r="4" class="fillW sC s3"/>
<text x="74" y="121" class="lbl tD s4" text-anchor="end">A′ ∩ B′</text>
<line x1="176" y1="116" x2="88" y2="116" class="thick arrow sD s4"/>
<circle cx="176" cy="116" r="4" class="fillW sD s4"/>
<line x1="352" y1="116" x2="440" y2="116" class="thick arrow sD s4"/>
<circle cx="352" cy="116" r="4" class="fillW sD s4"/>
<text x="74" y="151" class="lbl tC s5" text-anchor="end">A′ ∪ B</text>
<line x1="264" y1="146" x2="88" y2="146" class="thick arrow sC s5"/>
<circle cx="264" cy="146" r="4" class="fillW sC s5"/>
<line x1="352" y1="146" x2="440" y2="146" class="thick arrow sC s5"/>
<circle cx="352" cy="146" r="4" class="fillW sC s5"/>
</svg>
:::

**(ক)** $x\in A\cap B$ হলে $x\in A$ এবং $x\in B$, অর্থাৎ $2<x\leq 5$ এবং $1\leq x<3$ একসাথে সত্য হতে হবে।

বামপ্রান্তে $x>2$ ও $x\geq 1$ দুটিই মানতে হলে $x>2$; ডানপ্রান্তে $x\leq 5$ ও $x<3$ দুটিই মানতে হলে $x<3$।

$$\therefore A\cap B=\{x: 2<x<3,\ x\in\mathbb{R}\}$$

**(খ)** প্রথমে পূরক সেট দুটি বের করি।

$$\begin{aligned}
A' &= \{x: x\leq 2 \text{ অথবা } x>5,\ x\in\mathbb{R}\} \\
B' &= \{x: x<1 \text{ অথবা } x\geq 3,\ x\in\mathbb{R}\}
\end{aligned}$$

$x\in A'\cap B'$ হলে দুটি শর্তই মানতে হবে। $A'$ এর দুটি অংশ আলাদাভাবে দেখি।

- $x\leq 2$ অংশে $B'$ এর $x<1$ শর্ত মেলে, তাই পাই $x<1$। ($x\leq 2$ হলে $x\geq 3$ অসম্ভব।)
- $x>5$ অংশে $B'$ এর $x\geq 3$ শর্ত আপনা থেকেই মেলে, তাই পাই $x>5$।

$$\therefore A'\cap B'=\{x: x<1 \text{ অথবা } x>5,\ x\in\mathbb{R}\}$$

**যাচাই:** ডি মরগ্যানের সূত্রে $A'\cap B'=(A\cup B)'$। এখানে $A\cup B=\{x: 1\leq x\leq 5\}$, যার পূরক $x<1$ অথবা $x>5$; ফল মিলে গেল।

**(গ)** $x\in A'\cup B$ হলে $x\in A'$ অথবা $x\in B$, অর্থাৎ $x\leq 2$ অথবা $x>5$ অথবা $1\leq x<3$।

$x\leq 2$ ও $1\leq x<3$ অংশ দুটি জোড়া লেগে হয় $x<3$।

$$\therefore A'\cup B=\{x: x<3 \text{ অথবা } x>5,\ x\in\mathbb{R}\}$$

**উত্তর:**

(ক) $\{x: 2<x<3,\ x\in\mathbb{R}\}$

(খ) $\{x: x<1 \text{ অথবা } x>5,\ x\in\mathbb{R}\}$

(গ) $\{x: x<3 \text{ অথবা } x>5,\ x\in\mathbb{R}\}$
:::

::: q ২২
দেওয়া আছে $U=\{x: x<10,\ x\in\mathbb{R}\}$, $A=\{x: 1<x\leq 4\}$ এবং $B=\{x: 3\leq x<6\}$। নিচের সেটগুলো সেট গঠন পদ্ধতিতে প্রকাশ করো:

(ক) $A\cap B$  (খ) $A'\cap B$  (গ) $A\cap B'$  (ঘ) $A'\cap B'$
:::
::: sol
এখানে সার্বিক সেট $U$ তে কেবল $10$ এর ছোট বাস্তব সংখ্যা আছে। তাই পূরক সেট নেওয়ার সময় $x<10$ শর্তটি মনে রাখতে হবে।

$$\begin{aligned}
A' &= U\setminus A=\{x: x\leq 1 \text{ অথবা } 4<x<10,\ x\in\mathbb{R}\} \\
B' &= U\setminus B=\{x: x<3 \text{ অথবা } 6\leq x<10,\ x\in\mathbb{R}\}
\end{aligned}$$

::: fig চিত্র: সংখ্যারেখায় সেটগুলো (ভরাট বিন্দু = প্রান্তবিন্দু আছে, ফাঁকা বিন্দু = নেই)
<svg viewBox="0 0 536 272" width="520" class="anim">
<line x1="160" y1="14" x2="160" y2="240" class="grid"/>
<line x1="232" y1="14" x2="232" y2="240" class="grid"/>
<line x1="268" y1="14" x2="268" y2="240" class="grid"/>
<line x1="340" y1="14" x2="340" y2="240" class="grid"/>
<line x1="484" y1="14" x2="484" y2="240" class="grid"/>
<line x1="88" y1="240" x2="520" y2="240" class="axis arrow2"/>
<line x1="124" y1="236" x2="124" y2="244" class="thin"/>
<text x="124" y="260" class="num" text-anchor="middle">0</text>
<line x1="160" y1="236" x2="160" y2="244" class="thin"/>
<text x="160" y="260" class="num" text-anchor="middle">1</text>
<line x1="196" y1="236" x2="196" y2="244" class="thin"/>
<text x="196" y="260" class="num" text-anchor="middle">2</text>
<line x1="232" y1="236" x2="232" y2="244" class="thin"/>
<text x="232" y="260" class="num" text-anchor="middle">3</text>
<line x1="268" y1="236" x2="268" y2="244" class="thin"/>
<text x="268" y="260" class="num" text-anchor="middle">4</text>
<line x1="304" y1="236" x2="304" y2="244" class="thin"/>
<text x="304" y="260" class="num" text-anchor="middle">5</text>
<line x1="340" y1="236" x2="340" y2="244" class="thin"/>
<text x="340" y="260" class="num" text-anchor="middle">6</text>
<line x1="376" y1="236" x2="376" y2="244" class="thin"/>
<text x="376" y="260" class="num" text-anchor="middle">7</text>
<line x1="412" y1="236" x2="412" y2="244" class="thin"/>
<text x="412" y="260" class="num" text-anchor="middle">8</text>
<line x1="448" y1="236" x2="448" y2="244" class="thin"/>
<text x="448" y="260" class="num" text-anchor="middle">9</text>
<line x1="484" y1="236" x2="484" y2="244" class="thin"/>
<text x="484" y="260" class="num" text-anchor="middle">10</text>
<text x="74" y="31" class="lbl tA s1" text-anchor="end">U</text>
<line x1="484" y1="26" x2="88" y2="26" class="thick arrow sA s1"/>
<circle cx="484" cy="26" r="4" class="fillW sA s1"/>
<text x="74" y="61" class="lbl tA s2" text-anchor="end">A</text>
<line x1="160" y1="56" x2="268" y2="56" class="thick sA s2"/>
<circle cx="160" cy="56" r="4" class="fillW sA s2"/>
<circle cx="268" cy="56" r="4" class="dot sA s2"/>
<text x="74" y="91" class="lbl tB s3" text-anchor="end">B</text>
<line x1="232" y1="86" x2="340" y2="86" class="thick sB s3"/>
<circle cx="232" cy="86" r="4" class="dot sB s3"/>
<circle cx="340" cy="86" r="4" class="fillW sB s3"/>
<text x="74" y="121" class="lbl tC s4" text-anchor="end">A ∩ B</text>
<line x1="232" y1="116" x2="268" y2="116" class="thick sC s4"/>
<circle cx="232" cy="116" r="4" class="dot sC s4"/>
<circle cx="268" cy="116" r="4" class="dot sC s4"/>
<text x="74" y="151" class="lbl tD s5" text-anchor="end">A′ ∩ B</text>
<line x1="268" y1="146" x2="340" y2="146" class="thick sD s5"/>
<circle cx="268" cy="146" r="4" class="fillW sD s5"/>
<circle cx="340" cy="146" r="4" class="fillW sD s5"/>
<text x="74" y="181" class="lbl tC s6" text-anchor="end">A ∩ B′</text>
<line x1="160" y1="176" x2="232" y2="176" class="thick sC s6"/>
<circle cx="160" cy="176" r="4" class="fillW sC s6"/>
<circle cx="232" cy="176" r="4" class="fillW sC s6"/>
<text x="74" y="211" class="lbl tD s7" text-anchor="end">A′ ∩ B′</text>
<line x1="160" y1="206" x2="88" y2="206" class="thick arrow sD s7"/>
<circle cx="160" cy="206" r="4" class="dot sD s7"/>
<line x1="340" y1="206" x2="484" y2="206" class="thick sD s7"/>
<circle cx="340" cy="206" r="4" class="dot sD s7"/>
<circle cx="484" cy="206" r="4" class="fillW sD s7"/>
</svg>
:::

**(ক)** $1<x\leq 4$ এবং $3\leq x<6$ একসাথে সত্য হলে $x\geq 3$ এবং $x\leq 4$।

$$\therefore A\cap B=\{x: 3\leq x\leq 4,\ x\in\mathbb{R}\}$$

**(খ)** $B$ এর যেসব $x$ এর জন্য $x\in A'$, সেগুলো নিই। $3\leq x<6$ এর মধ্যে $x\leq 1$ হতে পারে না, তাই $4<x<10$ হতে হবে। দুটি শর্ত মিলে $4<x<6$।

$$\therefore A'\cap B=\{x: 4<x<6,\ x\in\mathbb{R}\}$$

**(গ)** $A$ এর যেসব $x$ এর জন্য $x\in B'$, সেগুলো নিই। $1<x\leq 4$ এর মধ্যে $6\leq x<10$ হতে পারে না, তাই $x<3$ হতে হবে। দুটি শর্ত মিলে $1<x<3$।

$$\therefore A\cap B'=\{x: 1<x<3,\ x\in\mathbb{R}\}$$

**(ঘ)** $x\in A'$ এবং $x\in B'$ দুটিই সত্য হতে হবে।

- $x\leq 1$ অংশে $x<3$ শর্তটি আপনা থেকেই সত্য, তাই পাই $x\leq 1$।
- $4<x<10$ অংশে $B'$ এর $6\leq x<10$ শর্ত মেলে, তাই পাই $6\leq x<10$।

$$\therefore A'\cap B'=\{x: x\leq 1 \text{ অথবা } 6\leq x<10,\ x\in\mathbb{R}\}$$

**যাচাই:** $A\cup B=\{x: 1<x<6\}$। ডি মরগ্যানের সূত্রে $A'\cap B'=(A\cup B)'=U\setminus(A\cup B)$, অর্থাৎ $x\leq 1$ অথবা $6\leq x<10$; ফল মিলে গেল।

::: warn
(ঘ) এর উত্তরে "$x\geq 6$" লিখলে ভুল হবে। $U$ তে $10$ বা তার বড় কোনো সংখ্যা নেই, তাই লিখতে হবে $6\leq x<10$।
:::

**উত্তর:**

(ক) $\{x: 3\leq x\leq 4,\ x\in\mathbb{R}\}$

(খ) $\{x: 4<x<6,\ x\in\mathbb{R}\}$

(গ) $\{x: 1<x<3,\ x\in\mathbb{R}\}$

(ঘ) $\{x: x\leq 1 \text{ অথবা } 6\leq x<10,\ x\in\mathbb{R}\}$
:::

::: q ২৩
নিম্নে প্রতিক্ষেত্রে $A$ ও $B$ সেট দেওয়া আছে, $A\cup B$ নির্ণয় করো এবং যাচাই করো যে $A\subset(A\cup B)$ এবং $B\subset(A\cup B)$।

(ক) $A=\{-2,-1,0,1,2\}$ এবং $B=\{-3,0,3\}$

(খ) $A=\{x: x\in\mathbb{N},\ x<10 \text{ এবং } x,\ 2 \text{ এর গুণিতক}\}$ এবং $B=\{x: x\in\mathbb{N},\ x<10 \text{ এবং } x,\ 3 \text{ এর গুণিতক}\}$
:::
::: sol
$X\subset Y$ (প্রকৃত উপসেট) যাচাই করতে দুটি জিনিস দেখাতে হয়: $X$ এর প্রতিটি উপাদান $Y$ তে আছে, এবং $Y$ তে অন্তত একটি উপাদান আছে যা $X$ এ নেই।

**(ক)**

$$\begin{aligned}
A\cup B &= \{-2,-1,0,1,2\}\cup\{-3,0,3\} \\
&= \{-3,-2,-1,0,1,2,3\}
\end{aligned}$$

::: fig চিত্র: (ক) — রঙিন অংশ $A\cup B$
<svg viewBox="0 0 284 178" width="250" class="anim">
<circle cx="100" cy="92" r="72" class="fillC s5"/>
<circle cx="184" cy="92" r="72" class="fillC s5"/>
<circle cx="100" cy="92" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="184" cy="92" r="72" pathLength="1" class="draw sB s2"/>
<text x="32" y="34" class="lbl tA s1" text-anchor="middle">A</text>
<text x="252" y="34" class="lbl tB s2" text-anchor="middle">B</text>
<text x="50" y="80" class="num s3" text-anchor="middle">−2</text>
<text x="82" y="65" class="num s3" text-anchor="middle">−1</text>
<text x="54" y="117" class="num s3" text-anchor="middle">1</text>
<text x="84" y="131" class="num s3" text-anchor="middle">2</text>
<text x="142" y="97" class="num s4" text-anchor="middle">0</text>
<text x="212" y="77" class="num s3" text-anchor="middle">−3</text>
<text x="212" y="117" class="num s3" text-anchor="middle">3</text>
</svg>
:::

**যাচাই:**

- $A$ এর উপাদান $-2,-1,0,1,2$ প্রতিটিই $A\cup B$ তে আছে। আবার $3\in A\cup B$ কিন্তু $3\notin A$। $\therefore A\subset(A\cup B)$
- $B$ এর উপাদান $-3,0,3$ প্রতিটিই $A\cup B$ তে আছে। আবার $1\in A\cup B$ কিন্তু $1\notin B$। $\therefore B\subset(A\cup B)$

**(খ)** প্রথমে সেট দুটিকে তালিকা পদ্ধতিতে লিখি।

$10$ এর ছোট স্বাভাবিক সংখ্যার মধ্যে $2$ এর গুণিতক $2,4,6,8$ এবং $3$ এর গুণিতক $3,6,9$।

$$A=\{2,4,6,8\},\qquad B=\{3,6,9\}$$

$$\begin{aligned}
A\cup B &= \{2,4,6,8\}\cup\{3,6,9\} \\
&= \{2,3,4,6,8,9\}
\end{aligned}$$

::: fig চিত্র: (খ) — রঙিন অংশ $A\cup B$
<svg viewBox="0 0 284 178" width="250" class="anim">
<circle cx="100" cy="92" r="72" class="fillC s5"/>
<circle cx="184" cy="92" r="72" class="fillC s5"/>
<circle cx="100" cy="92" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="184" cy="92" r="72" pathLength="1" class="draw sB s2"/>
<text x="32" y="34" class="lbl tA s1" text-anchor="middle">A</text>
<text x="252" y="34" class="lbl tB s2" text-anchor="middle">B</text>
<text x="64" y="67" class="num s3" text-anchor="middle">2</text>
<text x="52" y="101" class="num s3" text-anchor="middle">4</text>
<text x="76" y="127" class="num s3" text-anchor="middle">8</text>
<text x="142" y="97" class="num s4" text-anchor="middle">6</text>
<text x="212" y="77" class="num s3" text-anchor="middle">3</text>
<text x="212" y="117" class="num s3" text-anchor="middle">9</text>
</svg>
:::

**যাচাই:**

- $A$ এর উপাদান $2,4,6,8$ প্রতিটিই $A\cup B$ তে আছে। আবার $3\in A\cup B$ কিন্তু $3\notin A$। $\therefore A\subset(A\cup B)$
- $B$ এর উপাদান $3,6,9$ প্রতিটিই $A\cup B$ তে আছে। আবার $2\in A\cup B$ কিন্তু $2\notin B$। $\therefore B\subset(A\cup B)$

**উত্তর:** (ক) $A\cup B=\{-3,-2,-1,0,1,2,3\}$  (খ) $A\cup B=\{2,3,4,6,8,9\}$; উভয় ক্ষেত্রে সম্পর্ক দুটি যাচাই করা হলো।
:::

::: q ২৪
নিম্নের প্রতিক্ষেত্রে $A\cap B$ নির্ণয় করো এবং যাচাই করো যে, $(A\cap B)\subset A$ এবং $(A\cap B)\subset B$।

(ক) $A=\{0,1,2,3\}$, $B=\{-1,0,2\}$

(খ) $A=\{a,b,c,d\}$, $B=\{b,x,c,y\}$
:::
::: sol
$A\cap B$ তে থাকবে কেবল সেই উপাদানগুলো, যেগুলো $A$ ও $B$ দুটিতেই আছে।

**(ক)**

$$A\cap B=\{0,1,2,3\}\cap\{-1,0,2\}=\{0,2\}$$

::: fig চিত্র: (ক) — রঙিন অংশ $A\cap B$
<svg viewBox="0 0 284 178" width="250" class="anim">
<path d="M 142 33.5 A 72 72 0 0 1 142 150.5 A 72 72 0 0 1 142 33.5 Z" class="fillC s5"/>
<circle cx="100" cy="92" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="184" cy="92" r="72" pathLength="1" class="draw sB s2"/>
<text x="32" y="34" class="lbl tA s1" text-anchor="middle">A</text>
<text x="252" y="34" class="lbl tB s2" text-anchor="middle">B</text>
<text x="66" y="77" class="num s3" text-anchor="middle">1</text>
<text x="66" y="117" class="num s3" text-anchor="middle">3</text>
<text x="142" y="77" class="num s4" text-anchor="middle">0</text>
<text x="142" y="117" class="num s4" text-anchor="middle">2</text>
<text x="214" y="97" class="num s3" text-anchor="middle">−1</text>
</svg>
:::

**যাচাই:**

- $A\cap B$ এর উপাদান $0$ ও $2$ উভয়ই $A$ তে আছে। আবার $1\in A$ কিন্তু $1\notin A\cap B$। $\therefore (A\cap B)\subset A$
- $0$ ও $2$ উভয়ই $B$ তে আছে। আবার $-1\in B$ কিন্তু $-1\notin A\cap B$। $\therefore (A\cap B)\subset B$

**(খ)**

$$A\cap B=\{a,b,c,d\}\cap\{b,x,c,y\}=\{b,c\}$$

::: fig চিত্র: (খ) — রঙিন অংশ $A\cap B$
<svg viewBox="0 0 284 178" width="250" class="anim">
<path d="M 142 33.5 A 72 72 0 0 1 142 150.5 A 72 72 0 0 1 142 33.5 Z" class="fillC s5"/>
<circle cx="100" cy="92" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="184" cy="92" r="72" pathLength="1" class="draw sB s2"/>
<text x="32" y="34" class="lbl tA s1" text-anchor="middle">A</text>
<text x="252" y="34" class="lbl tB s2" text-anchor="middle">B</text>
<text x="66" y="77" class="lbl s3" text-anchor="middle">a</text>
<text x="66" y="117" class="lbl s3" text-anchor="middle">d</text>
<text x="142" y="77" class="lbl s4" text-anchor="middle">b</text>
<text x="142" y="117" class="lbl s4" text-anchor="middle">c</text>
<text x="214" y="77" class="lbl s3" text-anchor="middle">x</text>
<text x="214" y="117" class="lbl s3" text-anchor="middle">y</text>
</svg>
:::

**যাচাই:**

- $A\cap B$ এর উপাদান $b$ ও $c$ উভয়ই $A$ তে আছে। আবার $a\in A$ কিন্তু $a\notin A\cap B$। $\therefore (A\cap B)\subset A$
- $b$ ও $c$ উভয়ই $B$ তে আছে। আবার $x\in B$ কিন্তু $x\notin A\cap B$। $\therefore (A\cap B)\subset B$

**উত্তর:** (ক) $A\cap B=\{0,2\}$  (খ) $A\cap B=\{b,c\}$; উভয় ক্ষেত্রে সম্পর্ক দুটি যাচাই করা হলো।
:::
