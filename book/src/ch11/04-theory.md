## ১১.৪ সমানুপাতের প্রয়োগ: উদাহরণ ৭–১১

এই অংশের পাঁচটি উদাহরণে সূত্র নতুন নয়; নতুন হলো *কোন অবস্থায় কোন কৌশল* নিতে হবে, তা চেনা। আগে ছকটি দেখে নাও, তারপর উদাহরণগুলো পড়ো।

::: compare কোন অঙ্কে কোন কৌশল
| প্রশ্নে যা দেখছ | কৌশল | উদাহরণ |
|:---|:---|:---:|
| প্রমাণ করতে হবে $a,b,c$ ক্রমিক সমানুপাতী | সরল করে $b^2=ac$ পর্যন্ত পৌঁছাও | ৭ |
| সিদ্ধান্তে "অথবা" আছে | সব এক পাশে এনে গুণফল $=0$ বানাও | ৮ |
| তিনটি অনুপাত সমান, মান জানতে চায় | প্রতিটি $=k$ ধরে যোগ ও বিয়োগ করো | ৯ |
| $ax=by=cz$ | প্রতিটি $=k$ ধরে $x,y,z$ বের করো | ১০ |
| $a,b,c,d$ ক্রমিক সমানুপাতী | $c=dk,\ b=dk^2,\ a=dk^3$ বসাও | ১১ |
| $\dfrac{x+m}{x-m}$ আকারের রাশি | $\dfrac xm$ বের করে যোজন-বিয়োজন | ১১ |
:::

### ক্রমিক সমানুপাতী প্রমাণ করা

::: concept লক্ষ্য আগে ঠিক করো
$1,2,4$ সংখ্যা তিনটি ক্রমিক সমানুপাতী, কারণ $\dfrac12=\dfrac24$; আড়গুণন করলে $2^2=1\times4$। অর্থাৎ "ক্রমিক সমানুপাতী" কথাটি আর $b^2=ac$ সমীকরণটি একই কথা বলে। তাই প্রমাণের সময় চোখ রাখো $b^2=ac$-এর দিকে।
:::

::: formula ক্রমিক সমানুপাতী হওয়ার শর্ত
$a,b,c$ শূন্য না হলে
$$b^2=ac \iff \frac ab=\frac bc \iff a,b,c \text{ ক্রমিক সমানুপাতী}$$
কারণ $b^2=ac$-এর উভয়পক্ষকে $bc$ দ্বারা ভাগ করলেই $\dfrac bc=\dfrac ab$ পাওয়া যায়।
:::

::: example উদাহরণ ৭
$\dfrac{a^3+b^3}{a-b+c}=a(a+b)$ হলে, প্রমাণ করো যে, $a,b,c$ ক্রমিক সমানুপাতী।

::: sol
ডানপক্ষে $(a+b)$ আছে, আর $a^3+b^3$-এরও একটি উৎপাদক $(a+b)$। তাই প্রথমে উৎপাদকে ভাঙি।

দেওয়া আছে, $\dfrac{a^3+b^3}{a-b+c}=a(a+b)$

বা, $\dfrac{(a+b)(a^2-ab+b^2)}{a-b+c}=a(a+b)$

বা, $\dfrac{a^2-ab+b^2}{a-b+c}=a$ [উভয়পক্ষকে $(a+b)$ দ্বারা ভাগ করে, যেখানে $a+b\neq0$]

বা, $a^2-ab+b^2=a(a-b+c)$ [আড়গুণন করে]

বা, $a^2-ab+b^2=a^2-ab+ac$

বা, $b^2=ac$ [উভয়পক্ষ থেকে $a^2-ab$ বাদ দিয়ে]

বা, $\dfrac ab=\dfrac bc$ [উভয়পক্ষকে $bc$ দ্বারা ভাগ করে]

$\therefore a,b,c$ ক্রমিক সমানুপাতী। (প্রমাণিত)
:::
:::

::: tip সংখ্যা বসিয়ে যাচাই
$a=1,\ b=2,\ c=4$ নাও। বামপক্ষ $=\dfrac{1+8}{1-2+4}=\dfrac93=3$, ডানপক্ষ $=1(1+2)=3$। দুই পক্ষ মিলে গেছে। এতে প্রমাণ হয় না, তবে কোথাও ভুল হলে দ্রুত ধরা পড়ে।
:::

::: warn $(a+b)$ কাটার আগে
কোনো রাশি দিয়ে ভাগ করা যায় কেবল তখনই, যখন সেটি শূন্য নয়। $a+b=0$ হলে শর্তের দুই পক্ষই $0$ হয়ে যায়, তখন $b^2=ac$ পাওয়া যায় না। তাই ভাগের ধাপে $a+b\neq0$ কথাটি লিখে রাখো।
:::

### সিদ্ধান্তে "অথবা" থাকলে

::: concept গুণফল শূন্য মানে কী?
দুটি সংখ্যার গুণফল $0$ হলে তাদের অন্তত একটি $0$ হবেই। তাই "$c=a$ অথবা $a+b+c+d=0$" প্রমাণ করতে হলে এমন সমীকরণ চাই:
$$(a-c)(a+b+c+d)=0$$
:::

::: steps "অথবা" প্রমাণের ধাপ
1. **$1$ বিয়োগ করো:** দুই পক্ষ থেকে $1$ বিয়োগ করলে লবে $a-c$ আর $c-a$ আসে।
2. **এক পাশে আনো:** সব পদ বামে এনে ডানে $0$ রাখো।
3. **সাধারণ উৎপাদক নাও:** $(a-c)$ বাইরে আনো, ভিতরের ভগ্নাংশ দুটি যোগ করো।
4. **দুই সম্ভাবনা লেখো:** প্রতিটি উৎপাদককে আলাদা করে $0$ ধরো।
:::

::: example উদাহরণ ৮
যদি $\dfrac{a+b}{b+c}=\dfrac{c+d}{d+a}$ হয়, তবে প্রমাণ করো যে, $c=a$ অথবা $a+b+c+d=0$

::: sol
দেওয়া আছে, $\dfrac{a+b}{b+c}=\dfrac{c+d}{d+a}$

বা, $\dfrac{a+b}{b+c}-1=\dfrac{c+d}{d+a}-1$ [উভয়পক্ষ থেকে $1$ বিয়োগ করে]

বা, $\dfrac{a+b-b-c}{b+c}=\dfrac{c+d-d-a}{d+a}$

বা, $\dfrac{a-c}{b+c}=\dfrac{c-a}{d+a}$

বা, $\dfrac{a-c}{b+c}=-\dfrac{a-c}{d+a}$ [$\because c-a=-(a-c)$]

বা, $\dfrac{a-c}{b+c}+\dfrac{a-c}{d+a}=0$

বা, $(a-c)\left(\dfrac1{b+c}+\dfrac1{d+a}\right)=0$

বা, $(a-c)\cdot\dfrac{(d+a)+(b+c)}{(b+c)(d+a)}=0$

বা, $(a-c)(a+b+c+d)=0$ [উভয়পক্ষকে $(b+c)(d+a)$ দ্বারা গুণ করে]

$\therefore a-c=0$ অথবা $a+b+c+d=0$

অর্থাৎ, $c=a$ অথবা $a+b+c+d=0$ (প্রমাণিত)
:::
:::

::: cards দুই সম্ভাবনাই সত্যি ঘটে
- **$c=a$**
  $a=2,\ b=3,\ c=2,\ d=5$ হলে দুই অনুপাতই $\dfrac55=\dfrac77=1$
- **$a+b+c+d=0$**
  $a=1,\ b=2,\ c=3,\ d=-6$ হলে $\dfrac35=\dfrac{-3}{-5}$; এখানে $c\neq a$
:::

::: warn $(a-c)$ কেটে দিও না
দুই পাশেই $(a-c)$ দেখে কেটে দেওয়ার লোভ হয়। কিন্তু কাটলে $c=a$ সম্ভাবনাটি হারিয়ে যায়। চলক আছে এমন উৎপাদক না কেটে, এক পাশে এনে সাধারণ উৎপাদক হিসেবে বাইরে নাও।
:::

### তিনটি সমান অনুপাতের মান

::: concept সংখ্যা দিয়ে আগে দেখি
$x=3,\ y=-1,\ z=-2$ নিলে
$$\frac{3}{-3}=\frac{-1}{1}=\frac{-2}{2}=-1$$
আর $x=y=z=1$ নিলে প্রতিটি অনুপাত $\dfrac12$। প্রথম ক্ষেত্রে $x+y+z=0$, দ্বিতীয় ক্ষেত্রে নয়। যোগফলটি শূন্য কি না, তার উপরই মান নির্ভর করে।
:::

::: example উদাহরণ ৯
যদি $\dfrac{x}{y+z}=\dfrac{y}{z+x}=\dfrac{z}{x+y}$ এবং $x,y,z$ সকলে পরস্পর সমান না হয়, তবে প্রমাণ করো যে, প্রতিটি অনুপাতের মান $-1$ অথবা $\dfrac12$ এর সমান হবে।

::: sol
মনে করি, $\dfrac{x}{y+z}=\dfrac{y}{z+x}=\dfrac{z}{x+y}=k$

$\therefore x=k(y+z)\quad\ldots(1)$

$\phantom{\therefore}\ y=k(z+x)\quad\ldots(2)$

$\phantom{\therefore}\ z=k(x+y)\quad\ldots(3)$

সমীকরণ $(1),(2)$ ও $(3)$ যোগ করে পাই,
$$\begin{aligned}
x+y+z&=k(y+z+z+x+x+y)\\
&=2k(x+y+z)
\end{aligned}$$
বা, $(x+y+z)(1-2k)=0$

$\therefore x+y+z=0$ অথবা $1-2k=0$

**ক্ষেত্র ১: $x+y+z=0$ হলে** $y+z=-x$। হর $y+z\neq0$, তাই $x\neq0$ এবং
$$k=\frac{x}{y+z}=\frac{x}{-x}=-1$$

**ক্ষেত্র ২: $x+y+z\neq0$ হলে** উভয়পক্ষকে $(x+y+z)$ দ্বারা ভাগ করা যায়, তাই $1-2k=0$, অর্থাৎ $k=\dfrac12$

$\therefore$ প্রতিটি অনুপাতের মান $-1$ অথবা $\dfrac12$ (প্রমাণিত)
:::
:::

::: tip পাঠ্যবইয়ের পথ: বিয়োগ করেও $-1$ পাওয়া যায়
$(1)$ থেকে $(2)$ বিয়োগ করলে $x-y=k(y-x)$, অর্থাৎ $(x-y)(1+k)=0$। $x\neq y$ হলে $k=-1$। $x=y$ হলে $y,z$ অথবা $z,x$ জোড়া নাও; সকলে সমান নয় বলে অন্তত একটি জোড়া অসমান পাবেই।
:::

::: tree $k$-এর মান কোথা থেকে আসে
- **তিনটি অনুপাত $=k$**
  - **$x+y+z=0$** — হর $y+z=-x$
    - **$k=-1$**
  - **$x+y+z\neq0$** — যোগ করলে $1=2k$
    - **$k=1/2$**
:::

::: warn একটু গভীরে: কখন কোন মান?
উপরের টিপে পাওয়া $(x-y)(1+k)=0$ সমীকরণে $k=\dfrac12$ বসালে $x=y$, একইভাবে $y=z$; অর্থাৎ তখন $x=y=z$। তাই "সকলে সমান নয়" শর্তটি কঠোরভাবে মানলে মান শুধু $-1$ হয়, আর $\dfrac12$ আসে $x=y=z$ হলে। প্রশ্নের দাবি "$-1$ অথবা $\dfrac12$" এতে ভুল হয় না। পরীক্ষায় উপরের মতো দুটি ক্ষেত্রই দেখাও।
:::

### $ax=by=cz$ আকারের শর্ত

::: concept সমান ক্ষেত্রফলের আয়ত
তিনটি আয়তের প্রস্থ $a,b,c$ এবং উচ্চতা $x,y,z$। ক্ষেত্রফল সমান, অর্থাৎ $ax=by=cz=k$। প্রস্থ বাড়লে উচ্চতা কমে: $x=\dfrac ka,\ y=\dfrac kb,\ z=\dfrac kc$। তিনটি অজানা রাশিই এখন একটি $k$ দিয়ে লেখা গেল।
:::

::: fig চিত্র: সমান ক্ষেত্রফলের তিনটি আয়ত ($2\times6=3\times4=4\times3=12$)
<svg viewBox="0 25 400 145" width="380" class="anim">
<line x1="30" y1="140" x2="380" y2="140" class="thin"/>
<rect x="65" y="44" width="32" height="96" class="fillA sA s1"/>
<text x="81" y="96" class="num s1" text-anchor="middle">12</text>
<text x="81" y="160" class="num s1" text-anchor="middle"><tspan class="lbl">a</tspan> = 2</text>
<text x="56" y="96" class="num s1" text-anchor="end"><tspan class="lbl">x</tspan> = 6</text>
<rect x="180" y="76" width="48" height="64" class="fillB sB s2"/>
<text x="204" y="112" class="num s2" text-anchor="middle">12</text>
<text x="204" y="160" class="num s2" text-anchor="middle"><tspan class="lbl">b</tspan> = 3</text>
<text x="171" y="112" class="num s2" text-anchor="end"><tspan class="lbl">y</tspan> = 4</text>
<rect x="308" y="92" width="64" height="48" class="fillC sC s3"/>
<text x="340" y="120" class="num s3" text-anchor="middle">12</text>
<text x="340" y="160" class="num s3" text-anchor="middle"><tspan class="lbl">c</tspan> = 4</text>
<text x="299" y="120" class="num s3" text-anchor="end"><tspan class="lbl">z</tspan> = 3</text>
</svg>
:::

::: example উদাহরণ ১০
যদি $ax=by=cz$ হয়, তবে দেখাও যে, $\dfrac{x^2}{yz}+\dfrac{y^2}{zx}+\dfrac{z^2}{xy}=\dfrac{bc}{a^2}+\dfrac{ca}{b^2}+\dfrac{ab}{c^2}$

::: sol
মনে করি, $ax=by=cz=k$, যেখানে $k\neq0$

$\therefore x=\dfrac ka,\quad y=\dfrac kb,\quad z=\dfrac kc$

প্রথম পদটি আলাদা করে সরল করি:
$$\frac{x^2}{yz}=\frac{\dfrac{k^2}{a^2}}{\dfrac kb\cdot\dfrac kc}=\frac{k^2}{a^2}\times\frac{bc}{k^2}=\frac{bc}{a^2}$$

একইভাবে,
$$\frac{y^2}{zx}=\frac{k^2}{b^2}\times\frac{ca}{k^2}=\frac{ca}{b^2},\qquad \frac{z^2}{xy}=\frac{k^2}{c^2}\times\frac{ab}{k^2}=\frac{ab}{c^2}$$

এখন,
$$\begin{aligned}
\text{বামপক্ষ}&=\frac{x^2}{yz}+\frac{y^2}{zx}+\frac{z^2}{xy}\\
&=\frac{bc}{a^2}+\frac{ca}{b^2}+\frac{ab}{c^2}\\
&=\text{ডানপক্ষ}
\end{aligned}$$
(দেখানো হলো)
:::
:::

::: warn $x=ak$ লিখে ফেলো না
$ax=k$ থেকে $x=\dfrac ka$ হয়, $x=ak$ নয়। $x=ak$ হয় তখন, যখন শর্তটি $\dfrac xa=\dfrac yb=\dfrac zc=k$ আকারের।
:::

### চারটি রাশির ক্রমিক সমানুপাত: $k$-পদ্ধতি

::: concept একই গুণে বেড়ে চলা
$2,4,8,16$ ধারায় প্রতিটি সংখ্যা আগেরটির $2$ গুণ। শেষ রাশি $d=2$ আর গুণক $k=2$ জানলেই বাকি সব লেখা যায়। $a,b,c,d$ ক্রমিক সমানুপাতী হলে ঠিক এটাই ঘটে: $d$ থেকে শুরু করে প্রতি ধাপে $k$ দিয়ে গুণ।
:::

::: fig চিত্র: $d$ থেকে প্রতি ধাপে $k$ দিয়ে গুণ করে $c,b,a$ (এখানে $d=2,\ k=2$)
<svg viewBox="0 15 400 185" width="390" class="anim">
<line x1="20" y1="170" x2="380" y2="170" class="thin"/>
<rect x="40" y="154" width="50" height="16" class="fillA sA s1"/>
<text x="65" y="146" class="num s1" text-anchor="middle">2</text>
<text x="65" y="190" class="lbl s1" text-anchor="middle">d</text>
<line x1="94" y1="163" x2="126" y2="163" class="hl arrow s2"/>
<text x="110" y="152" class="lbl tB s2" text-anchor="middle">×k</text>
<rect x="130" y="138" width="50" height="32" class="fillB sB s3"/>
<text x="155" y="130" class="num s3" text-anchor="middle">4</text>
<text x="155" y="190" class="lbl s3" text-anchor="middle">c = dk</text>
<line x1="184" y1="163" x2="216" y2="163" class="hl arrow s4"/>
<text x="200" y="152" class="lbl tB s4" text-anchor="middle">×k</text>
<rect x="220" y="106" width="50" height="64" class="fillC sC s5"/>
<text x="245" y="98" class="num s5" text-anchor="middle">8</text>
<text x="245" y="190" class="lbl s5" text-anchor="middle">b = dk²</text>
<line x1="274" y1="163" x2="306" y2="163" class="hl arrow s6"/>
<text x="290" y="152" class="lbl tB s6" text-anchor="middle">×k</text>
<rect x="310" y="42" width="50" height="128" class="fillD sD s7"/>
<text x="335" y="34" class="num s7" text-anchor="middle">16</text>
<text x="335" y="190" class="lbl s7" text-anchor="middle">a = dk³</text>
</svg>
:::

::: formula চার রাশির $k$-পদ্ধতি
$a,b,c,d$ ক্রমিক সমানুপাতী হলে $\dfrac ab=\dfrac bc=\dfrac cd=k$ ধরলে
$$c=dk,\qquad b=dk^2,\qquad a=dk^3$$
**কেন:** $c=dk$; তাই $b=ck=dk\cdot k=dk^2$; তাই $a=bk=dk^2\cdot k=dk^3$।
:::

::: steps $k$-পদ্ধতিতে প্রমাণের ধাপ
1. **$k$ ধরো:** প্রতিটি অনুপাত $=k$ লেখো।
2. **ডান দিক থেকে শুরু করো:** আগে $c$, তারপর $b$, শেষে $a$ বের করো; সবই $d$ ও $k$ দিয়ে।
3. **বামপক্ষে বসাও:** সাধারণ উৎপাদক বাইরে এনে সরল করো।
4. **ডানপক্ষে বসাও:** একইভাবে সরল করো।
5. **মিলিয়ে দেখো:** দুই পক্ষের শেষ লাইন এক হলেই প্রমাণ শেষ।
:::

::: example উদাহরণ ১১
$a,b,c$ ও $d$ ক্রমিক সমানুপাতী এবং $x=\dfrac{10pq}{p+q}$

**(ক)** দেখাও যে, $\dfrac ac=\dfrac{a^2+b^2}{b^2+c^2}$

**(খ)** প্রমাণ করো যে, $(a^2+b^2+c^2)(b^2+c^2+d^2)=(ab+bc+cd)^2$

**(গ)** $\dfrac{x+5p}{x-5p}+\dfrac{x+5q}{x-5q}$ এর মান নির্ণয় করো, যেখানে $p\neq q$

::: sol
**(ক)** $a,b,c$ ক্রমিক সমানুপাতী, তাই $\dfrac ab=\dfrac bc$ বা, $b^2=ac$
$$\begin{aligned}
\text{ডানপক্ষ}&=\frac{a^2+b^2}{b^2+c^2}\\
&=\frac{a^2+ac}{ac+c^2} &&[\,b^2=ac \text{ বসিয়ে}]\\
&=\frac{a(a+c)}{c(a+c)}\\
&=\frac ac=\text{বামপক্ষ}
\end{aligned}$$
$\therefore \dfrac ac=\dfrac{a^2+b^2}{b^2+c^2}$ (দেখানো হলো)

**(খ)** $a,b,c,d$ ক্রমিক সমানুপাতী।

ধরি, $\dfrac ab=\dfrac bc=\dfrac cd=k$

$\therefore c=dk,\quad b=ck=dk^2,\quad a=bk=dk^3$
$$\begin{aligned}
\text{বামপক্ষ}&=(a^2+b^2+c^2)(b^2+c^2+d^2)\\
&=(d^2k^6+d^2k^4+d^2k^2)(d^2k^4+d^2k^2+d^2)\\
&=d^2k^2(k^4+k^2+1)\cdot d^2(k^4+k^2+1)\\
&=d^4k^2(k^4+k^2+1)^2
\end{aligned}$$
$$\begin{aligned}
\text{ডানপক্ষ}&=(ab+bc+cd)^2\\
&=(dk^3\cdot dk^2+dk^2\cdot dk+dk\cdot d)^2\\
&=(d^2k^5+d^2k^3+d^2k)^2\\
&=\{d^2k(k^4+k^2+1)\}^2\\
&=d^4k^2(k^4+k^2+1)^2
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ (প্রমাণিত)

**(গ)** দেওয়া আছে, $x=\dfrac{10pq}{p+q}$

উভয়পক্ষকে $5p$ দ্বারা ভাগ করে, $\dfrac{x}{5p}=\dfrac{2q}{p+q}$

বা, $\dfrac{x+5p}{x-5p}=\dfrac{2q+(p+q)}{2q-(p+q)}$ [যোজন-বিয়োজন করে]

বা, $\dfrac{x+5p}{x-5p}=\dfrac{p+3q}{q-p}\quad\ldots(1)$

আবার, উভয়পক্ষকে $5q$ দ্বারা ভাগ করে, $\dfrac{x}{5q}=\dfrac{2p}{p+q}$

বা, $\dfrac{x+5q}{x-5q}=\dfrac{2p+(p+q)}{2p-(p+q)}$ [যোজন-বিয়োজন করে]

বা, $\dfrac{x+5q}{x-5q}=\dfrac{3p+q}{p-q}\quad\ldots(2)$

$(1)$ ও $(2)$ যোগ করে পাই,
$$\begin{aligned}
\frac{x+5p}{x-5p}+\frac{x+5q}{x-5q}&=\frac{p+3q}{q-p}+\frac{3p+q}{p-q}\\
&=\frac{p+3q}{q-p}-\frac{3p+q}{q-p} &&[\because p-q=-(q-p)]\\
&=\frac{p+3q-3p-q}{q-p}\\
&=\frac{2q-2p}{q-p}\\
&=\frac{2(q-p)}{q-p}\\
&=2 &&[\because p\neq q]
\end{aligned}$$
**উত্তর:** $2$
:::
:::

::: tip সংখ্যা দিয়ে তিনটি অংশই যাচাই
- **(ক)** $a,b,c,d=16,8,4,2$ নিলে $\dfrac ac=4$ এবং $\dfrac{256+64}{64+16}=\dfrac{320}{80}=4$
- **(খ)** বামপক্ষ $=336\times84=28224$, ডানপক্ষ $=(128+32+8)^2=168^2=28224$
- **(গ)** $p=1,\ q=2$ নিলে $x=\dfrac{20}3$; রাশিটির মান $7+(-5)=2$
:::

::: warn (গ) অংশে যেখানে নম্বর কাটে
- দুই ভগ্নাংশের হর $q-p$ ও $p-q$ আলাদা। যোগ করার আগে একটির চিহ্ন বদলে হর সমান করে নাও।
- $p\neq q$ শর্তটি শেষ ধাপে লাগে: তাই $q-p\neq0$, আর লব-হর থেকে $(q-p)$ কাটা যায়। কথাটি পাশে লিখে দাও।
:::
