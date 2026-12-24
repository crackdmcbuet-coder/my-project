### সমন্বিত উদাহরণ

এবার অধ্যায়ের কয়েকটি ধারণা একসাথে লাগে, এমন তিনটি সমস্যা দেখো। প্রথমটি ফাংশনের মান নিয়ে, পরের দুটি সৃজনশীল প্রশ্নের ধাঁচে।

::: concept $f(\text{যেকোনো রাশি})$ মানে কী
$f(y)$-কে একটি যন্ত্র ভাবো, যার সূত্রে $y$ হলো একটি খালি ঘর। $f\left(\dfrac1y\right)$ চাইলে সূত্রের **প্রতিটি** $y$-এর জায়গায় $\dfrac1y$ বসবে; $f(1-y)$ চাইলে প্রতিটি $y$-এর জায়গায় বন্ধনীসহ $(1-y)$ বসবে।
:::

::: example উদাহরণ ২৩
$f(y)=\dfrac{y^3-3y^2+1}{y(1-y)}$ হলে দেখাও যে, $f\left(\dfrac1y\right)=f(1-y)$।

::: sol
এখানে $y\neq 0$ এবং $y\neq 1$; নইলে হর $0$ হয়ে যায়।

**প্রথম অংশ:** $f(y)$-এর সূত্রে $y$-এর জায়গায় $\dfrac1y$ বসাই।
$$f\left(\frac1y\right)=\frac{\left(\dfrac1y\right)^3-3\left(\dfrac1y\right)^2+1}{\dfrac1y\left(1-\dfrac1y\right)}$$

লব ও হর আলাদাভাবে সরল করি।
$$\begin{aligned}
\text{লব} &= \frac{1}{y^3}-\frac{3}{y^2}+1 = \frac{1-3y+y^3}{y^3} \\[4pt]
\text{হর} &= \frac1y\cdot\frac{y-1}{y} = \frac{y-1}{y^2}
\end{aligned}$$

$$\begin{aligned}
\therefore f\left(\frac1y\right) &= \frac{1-3y+y^3}{y^3}\div\frac{y-1}{y^2} \\[4pt]
&= \frac{1-3y+y^3}{y^3}\times\frac{y^2}{y-1} \\[4pt]
&= \frac{1-3y+y^3}{y(y-1)} \qquad\cdots\cdots(1)
\end{aligned}$$

**দ্বিতীয় অংশ:** এবার $y$-এর জায়গায় $(1-y)$ বসাই।
$$\begin{aligned}
f(1-y) &= \frac{(1-y)^3-3(1-y)^2+1}{(1-y)\{1-(1-y)\}} \\[4pt]
&= \frac{(1-3y+3y^2-y^3)-3(1-2y+y^2)+1}{(1-y)(1-1+y)} \\[4pt]
&= \frac{1-3y+3y^2-y^3-3+6y-3y^2+1}{y(1-y)} \\[4pt]
&= \frac{-1+3y-y^3}{y(1-y)} \\[4pt]
&= \frac{-(1-3y+y^3)}{-y(y-1)} \\[4pt]
&= \frac{1-3y+y^3}{y(y-1)} \qquad\cdots\cdots(2)
\end{aligned}$$

$(1)$ ও $(2)$ থেকে পাই, $f\left(\dfrac1y\right)=f(1-y)$ **(দেখানো হলো)**
:::
:::

::: tip সংখ্যা বসিয়ে মিলিয়ে নাও
খসড়ায় $y=2$ ধরো। $f\left(\dfrac12\right)=\dfrac{\frac18-\frac34+1}{\frac12\cdot\frac12}=\dfrac{3/8}{1/4}=\dfrac32$ এবং $f(1-2)=f(-1)=\dfrac{-1-3+1}{(-1)(2)}=\dfrac32$। মিলেছে। তবে এটি শুধু যাচাই, প্রমাণ নয়; খাতায় সাধারণ $y$ নিয়েই দেখাতে হবে।
:::

::: warn
$-3(1-y)^2$ ভাঙার সময় $-3$ দিয়ে তিনটি পদকেই গুণ করতে হবে: $-3+6y-3y^2$। $-3+2y-y^2$ লেখা ভুল।
:::

::: steps সেটের "দেখাও যে, বামপক্ষ = ডানপক্ষ" প্রশ্নের কৌশল
1. **তালিকায় আনো:** গঠন পদ্ধতিতে দেওয়া সব সেট তালিকা পদ্ধতিতে লেখো।
2. **ভেতর থেকে শুরু করো:** আগে বন্ধনীর ভেতরের সেটগুলো বের করো।
3. **দুই পক্ষ আলাদা করো:** বামপক্ষের ফল $(1)$, ডানপক্ষের ফল $(2)$ নাম দাও।
4. **তুলনা করো:** দুই ফলের উপাদান একই হলে সেট দুটি সমান।
:::

::: example উদাহরণ ২৪
সার্বিক সেট $U=\{x : x\in N$ এবং $x\leq 6\}$, $A=\{x : x$ মৌলিক সংখ্যা এবং $x\leq 5\}$, $B=\{x : x$ জোড় সংখ্যা এবং $x\leq 6\}$ এবং $C=A\setminus B$।

(ক) $A^c$ নির্ণয় করো।

(খ) দেখাও যে, $A\cup B=(A\setminus B)\cup(B\setminus A)\cup(A\cap B)$।

(গ) দেখাও যে, $(A\cap C)\times B=(A\times B)\cap(C\times B)$।

::: sol
**(ক)** $U$-তে আছে $6$ পর্যন্ত স্বাভাবিক সংখ্যা, আর $A$-তে $5$ পর্যন্ত মৌলিক সংখ্যা। $1$ মৌলিক নয়।
$$U=\{1,2,3,4,5,6\},\qquad A=\{2,3,5\}$$
$$\begin{aligned}
\therefore A^c &= U\setminus A \\
&= \{1,2,3,4,5,6\}\setminus\{2,3,5\} \\
&= \{1,4,6\}
\end{aligned}$$
**উত্তর:** $A^c=\{1,4,6\}$

**(খ)** $U$ সার্বিক সেট বলে $B$-এর উপাদানগুলো $U$ থেকেই আসবে। তাই $B=\{2,4,6\}$।

বামপক্ষ:
$$A\cup B=\{2,3,5\}\cup\{2,4,6\}=\{2,3,4,5,6\}\qquad\cdots\cdots(1)$$

ডানপক্ষের তিনটি অংশ:
$$\begin{aligned}
A\setminus B &= \{2,3,5\}\setminus\{2,4,6\}=\{3,5\} \\
B\setminus A &= \{2,4,6\}\setminus\{2,3,5\}=\{4,6\} \\
A\cap B &= \{2,3,5\}\cap\{2,4,6\}=\{2\}
\end{aligned}$$

$$\begin{aligned}
\therefore (A\setminus B)\cup(B\setminus A)\cup(A\cap B) &= \{3,5\}\cup\{4,6\}\cup\{2\} \\
&= \{2,3,4,5,6\}\qquad\cdots\cdots(2)
\end{aligned}$$

$(1)$ ও $(2)$ থেকে পাই, $A\cup B=(A\setminus B)\cup(B\setminus A)\cup(A\cap B)$ **(দেখানো হলো)**

::: fig চিত্র: $A\cup B$ তিনটি আলাদা অংশে ভাগ হয় — শুধু $A$, শুধু $B$ এবং উভয়ই
<svg viewBox="0 0 380 240" width="350" class="anim">
<rect x="10" y="10" width="360" height="220" rx="6" class="s1"/>
<text x="28" y="32" class="lbl s1" text-anchor="middle">U</text>
<path d="M190 56.6 A75 75 0 1 0 190 183.4 A75 75 0 0 1 190 56.6Z" class="fillA s4"/>
<path d="M190 56.6 A75 75 0 1 1 190 183.4 A75 75 0 0 0 190 56.6Z" class="fillB s5"/>
<path d="M190 56.6 A75 75 0 0 1 190 183.4 A75 75 0 0 1 190 56.6Z" class="fillC s6"/>
<circle cx="150" cy="120" r="75" pathLength="1" class="draw s2"/>
<circle cx="230" cy="120" r="75" pathLength="1" class="draw s3"/>
<text x="92" y="56" class="lbl s2" text-anchor="middle">A</text>
<text x="288" y="56" class="lbl s3" text-anchor="middle">B</text>
<text x="115" y="108" class="num s4" text-anchor="middle">3</text>
<text x="115" y="143" class="num s4" text-anchor="middle">5</text>
<text x="265" y="108" class="num s5" text-anchor="middle">4</text>
<text x="265" y="143" class="num s5" text-anchor="middle">6</text>
<text x="190" y="125" class="num s6" text-anchor="middle">2</text>
<text x="345" y="215" class="num s7" text-anchor="middle">1</text>
<text x="100" y="214" class="lbl tA s4" text-anchor="middle">A \ B</text>
<text x="280" y="214" class="lbl tB s5" text-anchor="middle">B \ A</text>
<text x="190" y="214" class="lbl tC s6" text-anchor="middle">A ∩ B</text>
</svg>
:::

**(গ)** (খ) থেকে পাই, $C=A\setminus B=\{3,5\}$।

বামপক্ষ:
$$\begin{aligned}
A\cap C &= \{2,3,5\}\cap\{3,5\}=\{3,5\} \\
\therefore (A\cap C)\times B &= \{3,5\}\times\{2,4,6\} \\
&= \{(3,2),(3,4),(3,6),(5,2),(5,4),(5,6)\}\quad\cdots\cdots(3)
\end{aligned}$$

ডানপক্ষ:
$$\begin{aligned}
A\times B &= \{2,3,5\}\times\{2,4,6\} \\
&= \{(2,2),(2,4),(2,6),(3,2),(3,4),(3,6), \\
&\qquad (5,2),(5,4),(5,6)\} \\
C\times B &= \{3,5\}\times\{2,4,6\} \\
&= \{(3,2),(3,4),(3,6),(5,2),(5,4),(5,6)\}
\end{aligned}$$

$A\times B$ ও $C\times B$ উভয়টিতে আছে এমন ক্রমজোড়গুলো নিই।
$$(A\times B)\cap(C\times B)=\{(3,2),(3,4),(3,6),(5,2),(5,4),(5,6)\}\quad\cdots\cdots(4)$$

$(3)$ ও $(4)$ থেকে পাই, $(A\cap C)\times B=(A\times B)\cap(C\times B)$ **(দেখানো হলো)**
:::
:::

::: concept সম্পর্ক দুটি কেন সব সেটের জন্যই সত্য
- **(খ)-এর সম্পর্ক:** $A\cup B$-এর যেকোনো উপাদান হয় শুধু $A$-তে, নয় শুধু $B$-তে, নয়তো দুটিতেই আছে। চতুর্থ কোনো সুযোগ নেই।
- **(গ)-এর সম্পর্ক:** $(x,y)\in(A\cap C)\times B$ হলে $x\in A$, $x\in C$ এবং $y\in B$। একেই ভাগ করে লেখা যায়: $(x,y)\in A\times B$ এবং $(x,y)\in C\times B$। উল্টো দিক থেকেও একই কথা খাটে।
:::

::: tip গুণজের উপাদান গুনে যাচাই
$A$-তে $3$টি ও $B$-তে $3$টি উপাদান, তাই $A\times B$-তে $3\times3=9$টি ক্রমজোড় থাকবে। $C\times B$-তে $2\times3=6$টি। সংখ্যা না মিললে বুঝবে কোনো জোড় বাদ পড়েছে বা দুবার লেখা হয়েছে।
:::

::: example উদাহরণ ২৫
$A=\{4,5,6,7\}$, $B=\{0,1,2,3\}$ এবং $R=\{(x,y) : x\in A,\ y\in A$ এবং $y=x+1\}$।

(ক) দেখাও যে, $A$ ও $B$ সেট দুটি পরস্পর নিশ্ছেদ।

(খ) $P(B)$ নির্ণয় করে দেখাও যে, $P(B)$-এর উপাদান সংখ্যা $2^n$-কে সমর্থন করে, যেখানে $n$ হলো $B$-এর উপাদান সংখ্যা।

(গ) $R$ অন্বয়টিকে তালিকা পদ্ধতিতে প্রকাশ করে তার ডোমেন নির্ণয় করো।

::: sol
**(ক)** দুটি সেটের কোনো সাধারণ উপাদান না থাকলে তারা নিশ্ছেদ। এখানে
$$A\cap B=\{4,5,6,7\}\cap\{0,1,2,3\}=\varnothing$$
$\therefore A$ ও $B$ পরস্পর নিশ্ছেদ সেট। **(দেখানো হলো)**

**(খ)** $B=\{0,1,2,3\}$-এর সব উপসেট উপাদান সংখ্যা অনুসারে সাজাই, যাতে কোনোটি বাদ না পড়ে।

| উপাদান সংখ্যা | উপসেট | কয়টি |
|---|:---|---|
| $0$ | $\varnothing$ | $1$ |
| $1$ | $\{0\},\ \{1\},\ \{2\},\ \{3\}$ | $4$ |
| $2$ | $\{0,1\},\ \{0,2\},\ \{0,3\},\ \{1,2\},\ \{1,3\},\ \{2,3\}$ | $6$ |
| $3$ | $\{0,1,2\},\ \{0,1,3\},\ \{0,2,3\},\ \{1,2,3\}$ | $4$ |
| $4$ | $\{0,1,2,3\}$ | $1$ |
| | **মোট** | $16$ |

$$\begin{aligned}
\therefore P(B)=\{&\varnothing,\{0\},\{1\},\{2\},\{3\},\{0,1\},\{0,2\},\{0,3\}, \\
&\{1,2\},\{1,3\},\{2,3\},\{0,1,2\},\{0,1,3\}, \\
&\{0,2,3\},\{1,2,3\},\{0,1,2,3\}\}
\end{aligned}$$

$B$-এর উপাদান সংখ্যা $n=4$ এবং $2^n=2^4=16$। আবার $P(B)$-তে গুনে পাওয়া গেছে $16$টি উপাদান।

$\therefore P(B)$-এর উপাদান সংখ্যা $2^n$-কে সমর্থন করে। **(দেখানো হলো)**

(পাঠ্যবইয়ে এই তালিকার একটি উপসেট $\{0.3\}$ ছাপা হয়েছে; সেটি মুদ্রণপ্রমাদ, হবে $\{0,3\}$।)

**(গ)** $R$-এর শর্ত $y=x+1$। প্রতিটি $x\in A$-এর জন্য $y$ বের করি।

| $x$ | $4$ | $5$ | $6$ | $7$ |
|---|---|---|---|---|
| $y=x+1$ | $5$ | $6$ | $7$ | $8$ |
| $y\in A$? | হ্যাঁ | হ্যাঁ | হ্যাঁ | না |

$8\notin A$, তাই $(7,8)\notin R$।
$$\therefore R=\{(4,5),(5,6),(6,7)\}$$

ক্রমজোড়গুলোর প্রথম উপাদান নিয়ে ডোমেন: ডোম $R=\{4,5,6\}$।

::: fig চিত্র: $R$ অন্বয়ের তীরচিত্র; $7$ থেকে কোনো তীর বের হয় না
<svg viewBox="0 0 360 240" width="320" class="anim">
<ellipse cx="85" cy="130" rx="48" ry="98" class="fillA s1"/>
<ellipse cx="275" cy="130" rx="48" ry="98" class="fillB s1"/>
<text x="85" y="22" class="lbl s1" text-anchor="middle">A</text>
<text x="275" y="22" class="lbl s1" text-anchor="middle">A</text>
<text x="85" y="70" class="num s1" text-anchor="middle">4</text>
<text x="275" y="70" class="num s1" text-anchor="middle">4</text>
<text x="85" y="113" class="num s1" text-anchor="middle">5</text>
<text x="275" y="113" class="num s1" text-anchor="middle">5</text>
<text x="85" y="156" class="num s1" text-anchor="middle">6</text>
<text x="275" y="156" class="num s1" text-anchor="middle">6</text>
<text x="85" y="199" class="num s1" text-anchor="middle">7</text>
<text x="275" y="199" class="num s1" text-anchor="middle">7</text>
<line x1="100" y1="65" x2="260" y2="108" class="aux arrow s2"/>
<line x1="100" y1="108" x2="260" y2="151" class="aux arrow s3"/>
<line x1="100" y1="151" x2="260" y2="194" class="aux arrow s4"/>
<path d="M98 194 H168" class="dash hl s5"/>
<text x="174" y="199" class="num s5" text-anchor="start">8 ∉<tspan class="lbl"> A</tspan></text>
<text x="180" y="48" class="num s2" text-anchor="middle"><tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan> + 1</text>
</svg>
:::

**উত্তর:** $R=\{(4,5),(5,6),(6,7)\}$; ডোম $R=\{4,5,6\}$
:::
:::

::: warn শর্তের সেটটি খেয়াল করো
শর্তে $y\in A$ আছে, $y\in B$ নয়। তাই $R$ নির্ণয়ে $B$ সেটটি লাগে না; $y$ খুঁজবে $A$-তেই।
:::
