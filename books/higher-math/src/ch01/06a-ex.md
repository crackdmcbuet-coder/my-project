## অনুশীলনী ১.১

::: tip এই অনুশীলনীতে যা যা লাগবে
- **মৌলিক প্রক্রিয়া:** $A\cup B$ (অন্তত একটিতে আছে), $A\cap B$ (দুটিতেই আছে), $A\setminus B$ ($A$ তে আছে, $B$ তে নেই), $A'=U\setminus A$।
- **উপসেটের সংখ্যা:** $n(A)=m$ হলে $A$ এর উপসেট $2^m$টি, অর্থাৎ $n(P(A))=2^m$।
- **ডি মরগ্যানের সূত্র:** $(A\cup B)'=A'\cap B'$, $(A\cap B)'=A'\cup B'$; আর $A\setminus B=A\cap B'$।
- **সমতা প্রমাণ:** $A\subseteq B$ এবং $B\subseteq A$ দেখাতে পারলেই $A=B$।
- **উপাদান গণনা:** $n(A\cup B)=n(A)+n(B)-n(A\cap B)$; নিশ্ছেদ হলে $n(A\cup B)=n(A)+n(B)$।
- **ব্যবধি:** $(a,b)$ মানে $a<x<b$, আর $[a,b]$ মানে $a\le x\le b$।
:::

::: q ১
(i) কোনো সেটের সদস্য সংখ্যা $2n$ হলে, এর উপসেটের সংখ্যা হবে $4^n$।

(ii) সকল মূলদ সংখ্যার সেট $Q=\left\{\dfrac{p}{q} : p,q\in Z\right\}$।

(iii) $a,b\in R;\ (a,b)=\{x : x\in R \text{ এবং } a<x<b\}$।

উপরের উক্তিগুলোর আলোকে নিচের কোনটি সঠিক?

(ক) $i$ ও $ii$  (খ) $ii$ ও $iii$  (গ) $i$ ও $iii$  (ঘ) $i, ii$ ও $iii$
:::
::: sol
- **(i) সত্য।** $m$টি সদস্যের সেটের উপসেট $2^m$টি। এখানে $m=2n$, তাই উপসেট $2^{2n}=(2^2)^n=4^n$টি।
- **(ii) মিথ্যা।** এখানে $q\neq 0$ শর্তটি নেই। $0\in Z$, তাই এভাবে লিখলে $q=0$ ও নেওয়া যায়, অথচ $\dfrac{p}{0}$ সংজ্ঞায়িত নয়। সঠিক রূপ: $Q=\left\{\dfrac{p}{q} : p,q\in Z,\ q\neq 0\right\}$।
- **(iii) সত্য।** এটিই খোলা ব্যবধির সংজ্ঞা; প্রান্তবিন্দু $a$ ও $b$ এতে থাকে না।

সুতরাং (i) ও (iii) সঠিক।

**উত্তর:** (গ)
:::

::: q ২
প্রত্যেক $n\in N$ এর জন্য $A_n=\{n,2n,3n,\cdots\}$।

$A_1\cap A_2$ এর সমান নিচের কোনটি?

(ক) $A_1$  (খ) $A_2$  (গ) $A_3$  (ঘ) $A_4$
:::
::: sol
$A_n$ হলো $n$ এর সকল ধনাত্মক গুণিতকের সেট। তাই

$$A_1=\{1,2,3,4,\cdots\}=N,\qquad A_2=\{2,4,6,8,\cdots\}$$

$A_2$ এর প্রতিটি উপাদানই $A_1$ এ আছে, অর্থাৎ $A_2\subseteq A_1$। তাই দুটির সাধারণ উপাদানগুলো নিয়ে $A_2$-ই পাওয়া যায়:

$$A_1\cap A_2=\{2,4,6,8,\cdots\}=A_2$$

**উত্তর:** (খ)
:::

::: q ৩
প্রত্যেক $n\in N$ এর জন্য $A_n=\{n,2n,3n,\cdots\}$।

নিচের কোনটি $A_3\cap A_6$ এর সমান?

(ক) $A_2$  (খ) $A_3$  (গ) $A_4$  (ঘ) $A_6$
:::
::: sol
$$A_3=\{3,6,9,12,15,18,\cdots\},\qquad A_6=\{6,12,18,\cdots\}$$

$6$ এর প্রতিটি গুণিতক $6k=3\cdot 2k$, অর্থাৎ $3$ এরও গুণিতক। তাই $A_6\subseteq A_3$ এবং

$$A_3\cap A_6=\{6,12,18,\cdots\}=A_6$$

**উত্তর:** (ঘ)
:::

::: q ৪
প্রত্যেক $n\in N$ এর জন্য $A_n=\{n,2n,3n,\cdots\}$।

$A_2\cap A_3$ এর পরিবর্তে নিচের কোনটি লেখা যায়?

(ক) $A_3$  (খ) $A_4$  (গ) $A_5$  (ঘ) $A_6$
:::
::: sol
::: fig চিত্র: $1$ থেকে $12$ পর্যন্ত সংখ্যায় $A_2$, $A_3$ ও তাদের ছেদ
<svg viewBox="0 0 526 134" width="470" class="anim">
<text x="78" y="27" class="lbl tA s1" text-anchor="end">A<tspan dy="4" font-size="70%" font-family="KaTeX_Main" font-style="normal">2</tspan></text>
<rect x="92" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="126" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="141.0" y="27" class="num b s1" text-anchor="middle">2</text>
<rect x="160" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="194" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="209.0" y="27" class="num b s1" text-anchor="middle">4</text>
<rect x="228" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="262" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="277.0" y="27" class="num b s1" text-anchor="middle">6</text>
<rect x="296" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="330" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="345.0" y="27" class="num b s1" text-anchor="middle">8</text>
<rect x="364" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="398" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="413.0" y="27" class="num b s1" text-anchor="middle">10</text>
<rect x="432" y="8" width="30" height="28" rx="5" class="thin s1"/>
<rect x="466" y="8" width="30" height="28" rx="5" class="fillA sA s1"/>
<text x="481.0" y="27" class="num b s1" text-anchor="middle">12</text>
<text x="508" y="27" class="num s1" text-anchor="middle">…</text>
<text x="78" y="69" class="lbl tB s2" text-anchor="end">A<tspan dy="4" font-size="70%" font-family="KaTeX_Main" font-style="normal">3</tspan></text>
<rect x="92" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="126" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="160" y="50" width="30" height="28" rx="5" class="fillB sB s2"/>
<text x="175.0" y="69" class="num b s2" text-anchor="middle">3</text>
<rect x="194" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="228" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="262" y="50" width="30" height="28" rx="5" class="fillB sB s2"/>
<text x="277.0" y="69" class="num b s2" text-anchor="middle">6</text>
<rect x="296" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="330" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="364" y="50" width="30" height="28" rx="5" class="fillB sB s2"/>
<text x="379.0" y="69" class="num b s2" text-anchor="middle">9</text>
<rect x="398" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="432" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="466" y="50" width="30" height="28" rx="5" class="fillB sB s2"/>
<text x="481.0" y="69" class="num b s2" text-anchor="middle">12</text>
<text x="508" y="69" class="num s2" text-anchor="middle">…</text>
<text x="78" y="111" class="lbl tC s3" text-anchor="end">A<tspan dy="4" font-size="70%" font-family="KaTeX_Main" font-style="normal">2</tspan><tspan dy="-4"> ∩ </tspan>A<tspan dy="4" font-size="70%" font-family="KaTeX_Main" font-style="normal">3</tspan></text>
<rect x="92" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="126" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="160" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="194" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="228" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="262" y="92" width="30" height="28" rx="5" class="fillC sC s3"/>
<text x="277.0" y="111" class="num b s3" text-anchor="middle">6</text>
<rect x="296" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="330" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="364" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="398" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="432" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="466" y="92" width="30" height="28" rx="5" class="fillC sC s3"/>
<text x="481.0" y="111" class="num b s3" text-anchor="middle">12</text>
<text x="508" y="111" class="num s3" text-anchor="middle">…</text>
</svg>
:::

$$A_2=\{2,4,6,8,10,12,\cdots\},\qquad A_3=\{3,6,9,12,\cdots\}$$

$A_2\cap A_3$ এর উপাদানগুলো $2$ ও $3$ উভয়ের গুণিতক, অর্থাৎ $2$ ও $3$ এর লসাগু $6$ এর গুণিতক। সুতরাং

$$A_2\cap A_3=\{6,12,18,\cdots\}=A_6$$

**উত্তর:** (ঘ)
:::

::: tip ২–৪ নং প্রশ্নের সাধারণ নিয়ম
$A_m\cap A_n=A_k$, যেখানে $k$ হলো $m$ ও $n$ এর লসাগু। যেমন লসাগু$(1,2)=2$, লসাগু$(3,6)=6$, লসাগু$(2,3)=6$।
:::

::: q ৫
দেওয়া আছে $U=\{x : 1\le x\le 20,\ x\in Z\}$, $A=\{x : x \text{ বিজোড় সংখ্যা}\}$ এবং $B=\{x : x \text{ মৌলিক সংখ্যা}\}$। নিচের সেটগুলো তালিকা পদ্ধতিতে লিপিবদ্ধ করো:

(ক) $A$

(খ) $B$

(গ) $C=\{x : x\in A \text{ এবং } x\in B\}$

(ঘ) $D=\{x : x\in A \text{ অথবা } x\in B\}$
:::
::: sol
এখানে $U=\{1,2,3,\cdots,20\}$। $A$ ও $B$ দুটিই $U$ এর উপসেট, তাই শুধু $1$ থেকে $20$ পর্যন্ত সংখ্যাগুলোই দেখতে হবে।

**(ক)** $1$ থেকে $20$ পর্যন্ত বিজোড় সংখ্যাগুলো নিয়ে

$$A=\{1,3,5,7,9,11,13,15,17,19\}$$

**(খ)** $1$ থেকে $20$ পর্যন্ত মৌলিক সংখ্যাগুলো নিয়ে

$$B=\{2,3,5,7,11,13,17,19\}$$

**(গ)** “এবং” মানে সংখ্যাটি দুটি সেটেই থাকবে, অর্থাৎ $C=A\cap B$। যেসব সংখ্যা একই সাথে বিজোড় ও মৌলিক:

$$C=\{3,5,7,11,13,17,19\}$$

**(ঘ)** “অথবা” মানে সংখ্যাটি অন্তত একটি সেটে থাকবে, অর্থাৎ $D=A\cup B$। $A$ এর সব উপাদানের সাথে $B$ এর বাকি উপাদান $2$ যোগ করলে:

$$D=\{1,2,3,5,7,9,11,13,15,17,19\}$$

::: fig চিত্র: মাঝের সবুজ অংশ $C=A\cap B$; দুটি বৃত্তের ভেতরের সবটুকু মিলে $D=A\cup B$
<svg viewBox="0 0 404 270" width="390" class="anim">
<rect x="20" y="12" width="360" height="248"/>
<text x="392" y="26" class="lbl" text-anchor="middle">U</text>
<path d="M 200 42.7 A 95 95 0 0 1 200 207.3 A 95 95 0 0 1 200 42.7 Z" class="fillC s3" stroke="none"/>
<circle cx="152.5" cy="125" r="95" pathLength="1" class="draw sA s1"/>
<circle cx="247.5" cy="125" r="95" pathLength="1" class="draw sB s2"/>
<text x="76" y="50" class="lbl tA s1" text-anchor="middle">A</text>
<text x="324" y="50" class="lbl tB s2" text-anchor="middle">B</text>
<text x="200" y="80" class="num s3" text-anchor="middle">3</text>
<text x="186" y="106" class="num s3" text-anchor="middle">5</text>
<text x="214" y="106" class="num s3" text-anchor="middle">7</text>
<text x="183" y="133" class="num s3" text-anchor="middle">11</text>
<text x="217" y="133" class="num s3" text-anchor="middle">13</text>
<text x="185" y="160" class="num s3" text-anchor="middle">17</text>
<text x="215" y="160" class="num s3" text-anchor="middle">19</text>
<text x="108" y="100" class="num s4" text-anchor="middle">1</text>
<text x="92" y="130" class="num s4" text-anchor="middle">9</text>
<text x="112" y="160" class="num s4" text-anchor="middle">15</text>
<text x="300" y="130" class="num s5" text-anchor="middle">2</text>
<text x="56" y="248" class="num s6" text-anchor="middle">4</text>
<text x="92" y="248" class="num s6" text-anchor="middle">6</text>
<text x="128" y="248" class="num s6" text-anchor="middle">8</text>
<text x="164" y="248" class="num s6" text-anchor="middle">10</text>
<text x="200" y="248" class="num s6" text-anchor="middle">12</text>
<text x="236" y="248" class="num s6" text-anchor="middle">14</text>
<text x="272" y="248" class="num s6" text-anchor="middle">16</text>
<text x="308" y="248" class="num s6" text-anchor="middle">18</text>
<text x="344" y="248" class="num s6" text-anchor="middle">20</text>
</svg>
:::

**মিলিয়ে দেখা:** $n(A)+n(B)-n(A\cap B)=10+8-7=11=n(D)$।

**উত্তর:** (ক) $A=\{1,3,5,7,9,11,13,15,17,19\}$; (খ) $B=\{2,3,5,7,11,13,17,19\}$; (গ) $C=\{3,5,7,11,13,17,19\}$; (ঘ) $D=\{1,2,3,5,7,9,11,13,15,17,19\}$
:::

::: warn
$1$ মৌলিক সংখ্যা নয় (এর উৎপাদক একটিই), আর $2$ একমাত্র জোড় মৌলিক সংখ্যা। তাই $1\notin B$, কিন্তু $2\in B$। $9$ ও $15$ বিজোড় হলেও মৌলিক নয়।
:::
