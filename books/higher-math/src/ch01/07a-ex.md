::: q ৯
দেখাও যে,

(ক) $A\setminus A=\varnothing$  (খ) $A\setminus(A\setminus A)=A$
:::
::: sol
সেটের অন্তরের সংজ্ঞা: $A\setminus B=\{x: x\in A \text{ এবং } x\notin B\}$।

**(ক)** সংজ্ঞায় $B$ এর জায়গায় $A$ বসালে,

$$A\setminus A=\{x: x\in A \text{ এবং } x\notin A\}$$

কোনো উপাদান একই সঙ্গে $A$ তে আছে আবার $A$ তে নেই — এটা অসম্ভব। তাই শর্তটি পূরণ করে এমন কোনো $x$ নেই, অর্থাৎ সেটটি ফাঁকা।

$\therefore A\setminus A=\varnothing$ (দেখানো হলো)

**(খ)** (ক) থেকে $A\setminus A=\varnothing$। সুতরাং

$$\begin{aligned}
A\setminus(A\setminus A) &= A\setminus\varnothing \\
&= \{x: x\in A \text{ এবং } x\notin\varnothing\}
\end{aligned}$$

ফাঁকা সেটে কোনো উপাদান নেই, তাই $x\notin\varnothing$ শর্তটি সব $x$ এর জন্যই সত্য। ফলে শুধু $x\in A$ শর্তটিই থাকে।

$$\therefore A\setminus(A\setminus A)=\{x: x\in A\}=A$$

(দেখানো হলো)
:::

::: q ১০
দেখাও যে, $A\times(B\cup C)=(A\times B)\cup(A\times C)$।
:::
::: sol
দুটি সেট সমান দেখাতে হলে দেখাতে হবে, প্রত্যেকটি অপরটির উপসেট। কার্তেসীয় গুণজের সংজ্ঞা: $A\times B=\{(x,y): x\in A,\ y\in B\}$।

**প্রথম অংশ।** মনে করি, $(x,y)\in A\times(B\cup C)$। তাহলে,

- $x\in A$ এবং $y\in B\cup C$
- $\Rightarrow x\in A$ এবং ($y\in B$ অথবা $y\in C$)
- $\Rightarrow$ ($x\in A$ এবং $y\in B$) অথবা ($x\in A$ এবং $y\in C$)
- $\Rightarrow (x,y)\in A\times B$ অথবা $(x,y)\in A\times C$
- $\Rightarrow (x,y)\in(A\times B)\cup(A\times C)$

$\therefore A\times(B\cup C)\subseteq(A\times B)\cup(A\times C)$ $\quad\cdots$ (১)

**দ্বিতীয় অংশ।** আবার মনে করি, $(x,y)\in(A\times B)\cup(A\times C)$। তাহলে,

- $(x,y)\in A\times B$ অথবা $(x,y)\in A\times C$
- $\Rightarrow$ ($x\in A$ এবং $y\in B$) অথবা ($x\in A$ এবং $y\in C$)
- $\Rightarrow x\in A$ এবং ($y\in B$ অথবা $y\in C$)
- $\Rightarrow x\in A$ এবং $y\in B\cup C$
- $\Rightarrow (x,y)\in A\times(B\cup C)$

$\therefore(A\times B)\cup(A\times C)\subseteq A\times(B\cup C)$ $\quad\cdots$ (২)

(১) ও (২) থেকে, $A\times(B\cup C)=(A\times B)\cup(A\times C)$। (দেখানো হলো)

::: fig চিত্র: আয়তের ছবিতে — নীল $A\times B$ ও কমলা $A\times C$ মিলে পুরো আয়তটিই $A\times(B\cup C)$
<svg viewBox="0 0 400 255" width="380" class="anim">
<line x1="70" y1="225" x2="395" y2="225" class="axis arrow"/>
<line x1="70" y1="225" x2="70" y2="20" class="axis arrow"/>
<line x1="140" y1="225" x2="290" y2="225" class="thick sD"/>
<text x="215" y="245" class="lbl" text-anchor="middle">A</text>
<line x1="58" y1="195" x2="58" y2="110" class="thick sA s1"/>
<text x="44" y="157" class="lbl s1" text-anchor="middle">B</text>
<rect x="140" y="110" width="150" height="85" class="fillA sA s1"/>
<text x="302" y="175" class="lbl s1" text-anchor="start">A × B</text>
<line x1="30" y1="135" x2="30" y2="50" class="thick sB s2"/>
<text x="16" y="97" class="lbl s2" text-anchor="middle">C</text>
<rect x="140" y="50" width="150" height="85" class="fillB sB s2" fill-opacity="0.55"/>
<text x="302" y="82" class="lbl s2" text-anchor="start">A × C</text>
<rect x="140" y="50" width="150" height="145" class="thick s3"/>
<text x="215" y="38" class="lbl s3" text-anchor="middle">A × (B ∪ C)</text>
</svg>
:::
:::

::: q ১১
যদি $A\subset B$ এবং $C\subset D$ হয়, তবে দেখাও যে, $(A\times C)\subset(B\times D)$।
:::
::: sol
মনে করি, $(x,y)\in A\times C$ যেকোনো ক্রমজোড়। তাহলে,

- $x\in A$ এবং $y\in C$  [কার্তেসীয় গুণজের সংজ্ঞা]
- $\Rightarrow x\in B$ এবং $y\in D$  [$\because A\subset B$ এবং $C\subset D$]
- $\Rightarrow (x,y)\in B\times D$

অর্থাৎ $A\times C$ এর প্রত্যেক উপাদান $B\times D$ এরও উপাদান। সুতরাং $A\times C$ সেটটি $B\times D$ এর উপসেট।

**প্রকৃত উপসেট কেন:** $\subset$ চিহ্নকে প্রকৃত উপসেট অর্থে নিলে আরও দেখাতে হবে যে, $B\times D$ তে এমন উপাদান আছে যা $A\times C$ তে নেই।

- $A$, $B$ এর প্রকৃত উপসেট; তাই এমন $b\in B$ আছে যেন $b\notin A$।
- $C$, $D$ এর প্রকৃত উপসেট; তাই এমন $d\in D$ আছে যেন $d\notin C$।
- তাহলে $(b,d)\in B\times D$, কিন্তু $b\notin A$ বলে $(b,d)\notin A\times C$।

$\therefore(A\times C)\subset(B\times D)$ (দেখানো হলো)

::: fig চিত্র: ছোট আয়ত $A\times C$ পুরোপুরি বড় আয়ত $B\times D$ এর ভেতরে
<svg viewBox="0 0 360 255" width="340" class="anim">
<line x1="60" y1="215" x2="345" y2="215" class="axis arrow"/>
<line x1="60" y1="215" x2="60" y2="20" class="axis arrow"/>
<rect x="90" y="45" width="220" height="150" class="fillA sA s1"/>
<text x="296" y="64" class="lbl s1" text-anchor="end">B × D</text>
<rect x="120" y="95" width="120" height="75" class="fillB sB s2"/>
<text x="180" y="113" class="lbl s2" text-anchor="middle">A × C</text>
<line x1="90" y1="225" x2="310" y2="225" class="thick sA s1"/>
<text x="318" y="235" class="lbl s1" text-anchor="start">B</text>
<line x1="120" y1="236" x2="240" y2="236" class="thick sB s2"/>
<text x="250" y="248" class="lbl s2" text-anchor="start">A</text>
<line x1="46" y1="45" x2="46" y2="195" class="thick sA s1"/>
<text x="42" y="36" class="lbl s1" text-anchor="middle">D</text>
<line x1="34" y1="95" x2="34" y2="170" class="thick sB s2"/>
<text x="20" y="137" class="lbl s2" text-anchor="middle">C</text>
<line x1="165" y1="145" x2="165" y2="215" class="dash aux s3"/>
<line x1="60" y1="145" x2="165" y2="145" class="dash aux s3"/>
<circle cx="165" cy="145" r="3" class="dot s3"/>
<text x="172" y="140" class="lbl s3" text-anchor="start">(x, y)</text>
</svg>
:::
:::

::: q ১২
দেখাও যে, $A=\{1,2,3,\cdots,n\}$ এবং $B=\{1,2,2^2,\cdots,2^{n-1}\}$ সেট দুটি সমতুল।
:::
::: sol
দুটি সেটের মধ্যে একটি এক-এক মিল দেখাতে পারলেই সেট দুটি সমতুল। $B$ এর উপাদানগুলোকে $2$ এর ঘাত হিসেবে লিখি:

$$B=\{2^0,\,2^1,\,2^2,\,\cdots,\,2^{n-1}\}$$

$A$ এর উপাদান $k$ এর সঙ্গে $B$ এর উপাদান $2^{k-1}$ এর মিল করি:

$$A\leftrightarrow B:\ k\leftrightarrow 2^{k-1},\quad k\in A$$

::: fig চিত্র: $A$ ও $B$ এর মধ্যে এক-এক মিল
<svg viewBox="0 0 380 216" width="320" class="anim">
<ellipse cx="110" cy="108.0" rx="48" ry="96.0" class="fillA sA"/>
<ellipse cx="270" cy="108.0" rx="48" ry="96.0" class="fillB sB"/>
<text x="46" y="113.0" class="lbl" text-anchor="middle">A</text>
<text x="334" y="113.0" class="lbl" text-anchor="middle">B</text>
<text x="104" y="47" class="num s1" text-anchor="middle">1</text>
<line x1="124" y1="42" x2="246" y2="42" class="arrow2 thin s1"/>
<text x="272" y="47" class="num s1" text-anchor="middle">2<tspan dy="-5" font-size="9">0</tspan><tspan dy="5"> = 1</tspan></text>
<text x="104" y="73" class="num s2" text-anchor="middle">2</text>
<line x1="124" y1="68" x2="246" y2="68" class="arrow2 thin s2"/>
<text x="272" y="73" class="num s2" text-anchor="middle">2<tspan dy="-5" font-size="9">1</tspan><tspan dy="5"> = 2</tspan></text>
<text x="104" y="99" class="num s3" text-anchor="middle">3</text>
<line x1="124" y1="94" x2="246" y2="94" class="arrow2 thin s3"/>
<text x="272" y="99" class="num s3" text-anchor="middle">2<tspan dy="-5" font-size="9">2</tspan></text>
<text x="104" y="125" class="num s4" text-anchor="middle">4</text>
<line x1="124" y1="120" x2="246" y2="120" class="arrow2 thin s4"/>
<text x="272" y="125" class="num s4" text-anchor="middle">2<tspan dy="-5" font-size="9">3</tspan></text>
<text x="104" y="151" class="num s5" text-anchor="middle">⋯</text>
<line x1="124" y1="146" x2="246" y2="146" class="arrow2 thin s5"/>
<text x="272" y="151" class="num s5" text-anchor="middle">⋯</text>
<text x="104" y="177" class="num s6" text-anchor="middle">n</text>
<line x1="124" y1="172" x2="246" y2="172" class="arrow2 thin s6"/>
<text x="272" y="177" class="num s6" text-anchor="middle">2<tspan dy="-5" font-size="9">n−1</tspan></text>
</svg>
:::

**মিলটি এক-এক কেন:**

- $k=1,2,3,\cdots,n$ হলে $2^{k-1}$ এর মান হয় যথাক্রমে $2^0,2^1,2^2,\cdots,2^{n-1}$। তাই $A$ এর প্রত্যেক উপাদানের মিল $B$ তেই আছে এবং $B$ এর কোনো উপাদান বাদ পড়ে না।
- $A$ এর দুটি উপাদান $k$ ও $m$ এর মিল একই হলে $2^{k-1}=2^{m-1}$, অর্থাৎ $k-1=m-1$, বা $k=m$। তাই $A$ এর ভিন্ন ভিন্ন উপাদানের মিল $B$ এর ভিন্ন ভিন্ন উপাদান।

অতএব $A$ ও $B$ এর মধ্যে একটি এক-এক মিল স্থাপিত হয়েছে।

$\therefore A\sim B$, অর্থাৎ সেট দুটি সমতুল। (দেখানো হলো)
:::

::: q ১৩
দেখাও যে, স্বাভাবিক সংখ্যাসমূহের বর্গের সেট $\{1,4,9,16,25,36,\cdots\}$ একটি অনন্ত সেট।
:::
::: sol
মনে করি, $S=\{1,4,9,16,25,36,\cdots\}=\{n^2: n\in N\}$।

**যা ব্যবহার করব (প্রতিজ্ঞা ৭):** কোনো সেট তার একটি প্রকৃত উপসেটের সমতুল হলে সেটটি অনন্ত।

**ধাপ ১ — একটি প্রকৃত উপসেট নিই।** জোড় সংখ্যাগুলোর বর্গ নিয়ে গঠিত সেট

$$T=\{4,16,36,\cdots\}=\{(2n)^2: n\in N\}$$

$T$ এর প্রত্যেক উপাদান একটি স্বাভাবিক সংখ্যার বর্গ, তাই $T$ এর সব উপাদান $S$ এ আছে। কিন্তু $1\in S$ অথচ $1\notin T$। সুতরাং $T$, $S$ এর প্রকৃত উপসেট।

**ধাপ ২ — $S$ ও $T$ এর এক-এক মিল দেখাই।** মিলটি হলো

$$S\leftrightarrow T:\ n^2\leftrightarrow(2n)^2,\quad n\in N$$

| $S$ | $1$ | $4$ | $9$ | $16$ | $\cdots$ | $n^2$ | $\cdots$ |
|---|---|---|---|---|---|---|---|
| $T$ | $4$ | $16$ | $36$ | $64$ | $\cdots$ | $(2n)^2$ | $\cdots$ |

- প্রত্যেক $n\in N$ এর জন্য $S$ এ একটি উপাদান $n^2$ এবং $T$ তে একটি উপাদান $(2n)^2$ আছে; তাই কোনো সেটের কোনো উপাদান বাদ পড়ে না।
- $(2n)^2=(2m)^2$ হলে $4n^2=4m^2$, অর্থাৎ $n^2=m^2$। তাই $S$ এর ভিন্ন উপাদানের মিল $T$ এর ভিন্ন উপাদান।

$\therefore S\sim T$।

**সিদ্ধান্ত:** $S$ তার নিজের প্রকৃত উপসেট $T$ এর সমতুল। অতএব প্রতিজ্ঞা ৭ অনুযায়ী $S$ একটি অনন্ত সেট। (দেখানো হলো)

::: tip বিকল্প পদ্ধতি
$n\leftrightarrow n^2$ মিলটি $N$ ও $S$ এর মধ্যে একটি এক-এক মিল, কারণ স্বাভাবিক সংখ্যা $n$ ও $m$ এর জন্য $n^2=m^2$ হলে $n=m$। তাই $N\sim S$। সমতুল দুটি সেটের একটি সান্ত হলে অপরটিও সান্ত হয়। অতএব $S$ সান্ত হলে $N$ সেটটিও সান্ত হতো; কিন্তু $N$ অনন্ত সেট। সুতরাং $S$ অনন্ত সেট।
:::
:::
