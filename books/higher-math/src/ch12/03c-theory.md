### ভেক্টরের নিয়মগুলো একসাথে

$\underline{u},\underline{v},\underline{w}$ যেকোনো ভেক্টর এবং $m,n$ যেকোনো স্কেলার।

| নং | নিয়ম | নাম বা অর্থ |
|---|:---|:---|
| ১ | $\underline{u}+\underline{v}=\underline{v}+\underline{u}$ | যোগের বিনিময়বিধি |
| ২ | $(\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$ | যোগের সংযোগবিধি |
| ৩ | $\underline{u}+\underline{0}=\underline{0}+\underline{u}=\underline{u}$ | শূন্য ভেক্টর যোগে বদল হয় না |
| ৪ | $\underline{u}+(-\underline{u})=(-\underline{u})+\underline{u}=\underline{0}$ | বিপরীত ভেক্টরের যোগফল শূন্য |
| ৫ | $\underline{u}+\underline{v}=\underline{u}+\underline{w}$ হলে $\underline{v}=\underline{w}$ | যোগের বর্জনবিধি |
| ৬ | $m(n\underline{u})=n(m\underline{u})=(mn)\underline{u}$ | গুণিতকের গুণিতক |
| ৭ | $0\underline{u}=\underline{0}$ | শূন্য দিয়ে গুণ |
| ৮ | $1\underline{u}=\underline{u}$ | $1$ দিয়ে গুণ |
| ৯ | $(-1)\underline{u}=-\underline{u}$ | $-1$ দিয়ে গুণে দিক উল্টায় |
| ১০ | $(m+n)\underline{u}=m\underline{u}+n\underline{u}$ | বণ্টন সূত্র ১ |
| ১১ | $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$ | বণ্টন সূত্র ২ |

(পাঠ্যবইয়ের তালিকায় প্রথম দশটি আছে। সম্পূর্ণতার জন্য সূত্র ২ এখানে ১১ নম্বরে যোগ করা হলো।)

::: tip
এই নিয়মগুলোর জন্য ভেক্টরের যোগ, বিয়োগ ও স্কেলার গুণের রাশি বীজগণিতের রাশির মতোই সরল করা যায়: $\underline{a}$ এর সাথে $\underline{a}$, $\underline{b}$ এর সাথে $\underline{b}$ মিলাও। পক্ষান্তরও চলে।
:::

::: example বাড়তি উদাহরণ ত: সরলীকরণ ও অজানা ভেক্টর
(ক) সরল করো: $3(2\underline{a}-\underline{b})+2(\underline{b}-4\underline{a})$

(খ) $2(\underline{x}-\underline{a})=3(\underline{b}-\underline{x})$ হলে $\underline{x}$ কে $\underline{a}$ ও $\underline{b}$ এর মাধ্যমে প্রকাশ করো।

::: sol
**(ক)**
$$\begin{aligned}
3(2\underline{a}-\underline{b})+2(\underline{b}-4\underline{a}) &= 6\underline{a}-3\underline{b}+2\underline{b}-8\underline{a} &&[\text{নিয়ম ৬, ১১}] \\
&= (6-8)\underline{a}+(-3+2)\underline{b} &&[\text{নিয়ম ১, ২, ১০}] \\
&= -2\underline{a}-\underline{b}
\end{aligned}$$

**(খ)** বন্ধনী খুলে পাই, $2\underline{x}-2\underline{a}=3\underline{b}-3\underline{x}$।
$$\begin{aligned}
2\underline{x}+3\underline{x} &= 2\underline{a}+3\underline{b} &&[\text{উভয়পক্ষে } 2\underline{a}+3\underline{x} \text{ যোগ করে}] \\
5\underline{x} &= 2\underline{a}+3\underline{b} \\
\underline{x} &= \frac15(2\underline{a}+3\underline{b}) &&[\text{উভয়পক্ষকে } \tfrac15 \text{ দিয়ে গুণ করে}]
\end{aligned}$$

**উত্তর:** (ক) $-2\underline{a}-\underline{b}$; (খ) $\underline{x}=\dfrac25\underline{a}+\dfrac35\underline{b}$
:::
:::

::: warn
ভেক্টরকে ভেক্টর দিয়ে **ভাগ করা যায় না**। $5\underline{x}=2\underline{a}+3\underline{b}$ এর দুই পক্ষকে $\dfrac15$ (একটি সংখ্যা) দিয়ে গুণ করা যায়, কিন্তু $\dfrac{\underline{b}}{\underline{a}}$ এর কোনো অর্থ নেই।
:::

### অবস্থান ভেক্টর

::: concept কোথায় আছি? আগে বলো কোথা থেকে মাপছি
বন্ধুকে বললে, "বাজারটা $2$ কিমি পূর্বে।" কথাটার অর্থ হয় তখনই, যখন সে জানে কোথা থেকে মাপা হয়েছে। সেই নির্দিষ্ট বিন্দুটি হলো **মূলবিন্দু** $O$। আর $O$ থেকে কোনো বিন্দু পর্যন্ত আঁকা তীরটি ওই বিন্দুর ঠিকানা, অর্থাৎ **অবস্থান ভেক্টর**।
:::

::: formula অবস্থান ভেক্টর
সমতলে একটি নির্দিষ্ট বিন্দু $O$ নিলে ওই সমতলের যেকোনো বিন্দু $P$ এর অবস্থান $\overrightarrow{OP}$ দিয়ে নির্দিষ্ট হয়। $\overrightarrow{OP}$ কে $O$ বিন্দুর সাপেক্ষে $P$ বিন্দুর **অবস্থান ভেক্টর** এবং $O$ কে **ভেক্টর মূলবিন্দু (origin)** বলে।
:::

::: fig চিত্র: $O$ সাপেক্ষে $P$ এর অবস্থান ভেক্টর $\overrightarrow{OP}=\underline{p}$
<svg viewBox="0 0 340 125" width="340" class="anim">
<circle cx="50" cy="90" r="3" class="dot "/>
<line x1="50" y1="90" x2="230" y2="40" class="arrow thick sA s2"/>
<circle cx="230" cy="40" r="3" class="dot s1"/>
<text x="36" y="96" class="lbl" text-anchor="middle">O</text>
<text x="246" y="42" class="lbl s1" text-anchor="middle">P</text>
<text x="134" y="55" class="lbl tA s2" text-anchor="middle"><tspan text-decoration="underline">p</tspan></text>
<text x="50" y="116" class="bn small" text-anchor="middle">মূলবিন্দু</text>
<text x="272" y="66" class="bn small s1" text-anchor="middle">যার অবস্থান জানতে চাই</text>
</svg>
:::

$P$ এর অবস্থান ভেক্টরকে সাধারণত ছোট হাতের একই অক্ষরে লেখা হয়: $\overrightarrow{OP}=\underline{p}$, $\overrightarrow{OA}=\underline{a}$, $\overrightarrow{OB}=\underline{b}$ ইত্যাদি। $O$ এর নিজের অবস্থান ভেক্টর $\overrightarrow{OO}=\underline{0}$।

::: formula দুই বিন্দুর সংযোজক ভেক্টর
$O$ বিন্দুর সাপেক্ষে $A$ ও $B$ এর অবস্থান ভেক্টর $\underline{a}$ ও $\underline{b}$ হলে
$$\overrightarrow{AB}=\underline{b}-\underline{a}$$
কথায়: **প্রান্তবিন্দুর অবস্থান ভেক্টর − আদিবিন্দুর অবস্থান ভেক্টর**।
:::

::: fig চিত্র: $\overrightarrow{OA}=\underline{a}$, $\overrightarrow{OB}=\underline{b}$ হলে $\overrightarrow{AB}=\underline{b}-\underline{a}$
<svg viewBox="0 0 270 200" width="270" class="anim">
<circle cx="40" cy="170" r="3" class="dot "/>
<circle cx="230" cy="170" r="3" class="dot s1"/>
<circle cx="170" cy="40" r="3" class="dot s1"/>
<text x="27" y="176" class="lbl" text-anchor="middle">O</text>
<text x="244" y="176" class="lbl s1" text-anchor="middle">A</text>
<text x="170" y="28" class="lbl s1" text-anchor="middle">B</text>
<line x1="40" y1="170" x2="230" y2="170" class="arrow thick sA s2"/>
<text x="135" y="190" class="lbl tA s2" text-anchor="middle"><tspan text-decoration="underline">a</tspan></text>
<line x1="40" y1="170" x2="170" y2="40" class="arrow thick sB s3"/>
<text x="94" y="98" class="lbl tB s3" text-anchor="end"><tspan text-decoration="underline">b</tspan></text>
<line x1="230" y1="170" x2="170" y2="40" class="arrow thick sC s4"/>
<text x="210" y="104" class="lbl tC s4" text-anchor="start"><tspan text-decoration="underline">b</tspan><tspan class="num" font-style="normal"> − </tspan><tspan text-decoration="underline">a</tspan></text>
</svg>
:::

**প্রমাণ:** $\triangle OAB$ এ ত্রিভুজবিধি অনুযায়ী
$$\begin{aligned}
\overrightarrow{OA}+\overrightarrow{AB} &= \overrightarrow{OB} \\
\underline{a}+\overrightarrow{AB} &= \underline{b} \\
\therefore\ \overrightarrow{AB} &= \underline{b}-\underline{a} &&[\text{উভয়পক্ষে } -\underline{a} \text{ যোগ করে}]
\end{aligned}$$

::: warn
$\overrightarrow{AB}=\underline{a}-\underline{b}$ লেখা খুব প্রচলিত ভুল। মনে রাখো **"শেষ − শুরু"**। $\underline{a}-\underline{b}$ আসলে $\overrightarrow{BA}$।
:::

::: example বাড়তি উদাহরণ থ: অবস্থান ভেক্টর থেকে অন্য ভেক্টর
$A,B,C$ এর অবস্থান ভেক্টর $\underline{a},\underline{b},\underline{c}$। (ক) $\overrightarrow{BC}$ ও $\overrightarrow{CA}$ নির্ণয় করো এবং $\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}=\underline{0}$ যাচাই করো। (খ) $P$ এমন বিন্দু যে $\overrightarrow{AP}=2\,\overrightarrow{AB}$। $P$ এর অবস্থান ভেক্টর $\underline{p}$ নির্ণয় করো।

::: sol
**(ক)** "শেষ − শুরু" নিয়মে $\overrightarrow{BC}=\underline{c}-\underline{b}$ এবং $\overrightarrow{CA}=\underline{a}-\underline{c}$।
$$\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}=(\underline{b}-\underline{a})+(\underline{c}-\underline{b})+(\underline{a}-\underline{c})=\underline{0}$$

**(খ)**
$$\begin{aligned}
\overrightarrow{AP} &= 2\,\overrightarrow{AB} \\
\underline{p}-\underline{a} &= 2(\underline{b}-\underline{a})=2\underline{b}-2\underline{a} \\
\underline{p} &= 2\underline{b}-2\underline{a}+\underline{a}=2\underline{b}-\underline{a}
\end{aligned}$$

**উত্তর:** (ক) $\overrightarrow{BC}=\underline{c}-\underline{b},\ \overrightarrow{CA}=\underline{a}-\underline{c}$; (খ) $\underline{p}=2\underline{b}-\underline{a}$
:::
:::

::: example বাড়তি উদাহরণ দ: অবস্থান ভেক্টর দিয়ে সমরেখতা
$A,B,C$ বিন্দুর অবস্থান ভেক্টর যথাক্রমে $\underline{a}+2\underline{b}$, $3\underline{a}+\underline{b}$ ও $7\underline{a}-\underline{b}$। দেখাও যে, $A,B,C$ সমরেখ।

::: sol
$$\begin{aligned}
\overrightarrow{AB} &= (3\underline{a}+\underline{b})-(\underline{a}+2\underline{b})=2\underline{a}-\underline{b} \\
\overrightarrow{AC} &= (7\underline{a}-\underline{b})-(\underline{a}+2\underline{b})=6\underline{a}-3\underline{b}=3(2\underline{a}-\underline{b}) \\
\therefore\ \overrightarrow{AC} &= 3\,\overrightarrow{AB}
\end{aligned}$$

$\overrightarrow{AC}$, $\overrightarrow{AB}$ এর স্কেলার গুণিতক এবং $A$ দুটিরই সাধারণ বিন্দু। সুতরাং $A,B,C$ সমরেখ। **(দেখানো হলো)**
:::
:::

### মূলবিন্দু বদলালে কী হয়?

মূলবিন্দু অন্য জায়গায় নিলে একই বিন্দুর অবস্থান ভেক্টর বদলে যেতে পারে। তাই একটি সমস্যায় সব বিন্দুর অবস্থান ভেক্টর **একই মূলবিন্দুর** সাপেক্ষে নিতে হয়।

::: fig চিত্র: একই $A,B$ এর অবস্থান ভেক্টর $O$ থেকে (নীল) ও $O'$ থেকে (কমলা) আলাদা, কিন্তু $\overrightarrow{AB}$ একই
<svg viewBox="0 0 350 200" width="350" class="anim">
<circle cx="110" cy="55" r="3" class="dot "/>
<circle cx="230" cy="40" r="3" class="dot "/>
<line x1="110" y1="55" x2="230" y2="40" class="arrow thick sC s1"/>
<circle cx="40" cy="180" r="3" class="dot s2"/>
<line x1="40" y1="180" x2="110" y2="55" class="arrow thick sA s2"/>
<line x1="40" y1="180" x2="230" y2="40" class="arrow thick sA s2"/>
<circle cx="310" cy="170" r="3" class="dot s3"/>
<line x1="310" y1="170" x2="110" y2="55" class="arrow thick sB s3"/>
<line x1="310" y1="170" x2="230" y2="40" class="arrow thick sB s3"/>
<text x="98" y="50" class="lbl" text-anchor="middle">A</text>
<text x="242" y="38" class="lbl" text-anchor="middle">B</text>
<text x="28" y="190" class="lbl s2" text-anchor="middle">O</text>
<text x="326" y="180" class="lbl s3" text-anchor="middle">O′</text>
<text x="66" y="112" class="lbl tA s2" text-anchor="end"><tspan text-decoration="underline">a</tspan></text>
<text x="118" y="148" class="lbl tA s2" text-anchor="start"><tspan text-decoration="underline">b</tspan></text>
<text x="170" y="34" class="lbl tC s1" text-anchor="middle"><tspan text-decoration="underline">b</tspan><tspan class="num" font-style="normal"> − </tspan><tspan text-decoration="underline">a</tspan></text>
</svg>
:::

তবে দুই বিন্দুর সংযোজক ভেক্টর মূলবিন্দুর উপর নির্ভর করে না। নতুন মূলবিন্দু $O'$ হলে $\overrightarrow{O'A}=\overrightarrow{O'O}+\underline{a}$ এবং $\overrightarrow{O'B}=\overrightarrow{O'O}+\underline{b}$। বিয়োগ করলে $\overrightarrow{O'O}$ কেটে যায়:
$$\overrightarrow{O'B}-\overrightarrow{O'A}=\underline{b}-\underline{a}=\overrightarrow{AB}$$

::: compare মূলবিন্দু $O$ থেকে $O'$ এ সরালে
| ভেক্টর | $O$ সাপেক্ষে | $O'$ সাপেক্ষে | বদলায়? |
|---|---|---|---|
| $A$ এর অবস্থান ভেক্টর | $\underline{a}$ | $\overrightarrow{O'O}+\underline{a}$ | হ্যাঁ |
| $B$ এর অবস্থান ভেক্টর | $\underline{b}$ | $\overrightarrow{O'O}+\underline{b}$ | হ্যাঁ |
| $\overrightarrow{AB}$ | $\underline{b}-\underline{a}$ | $\underline{b}-\underline{a}$ | না |
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৮১)
তোমার খাতায় একটি বিন্দুকে মূলবিন্দু $O$ ধরে বিভিন্ন অবস্থানে আরও পাঁচটি বিন্দু নিয়ে $O$ বিন্দুর সাপেক্ষে এগুলোর অবস্থান ভেক্টর চিহ্নিত করো।

::: sol
এখানে একটি নমুনা দেখানো হলো। তুমি বিন্দুগুলো নিজের পছন্দমতো জায়গায় নিতে পারো।

1. ছক কাগজে (প্রতি ঘর $1$ সেমি) মাঝখানে $O$ বিন্দু নিই।
2. বিভিন্ন দিকে $A,B,C,D,E$ পাঁচটি বিন্দু নিই।
3. প্রতি ক্ষেত্রে $O$ থেকে বিন্দুটি পর্যন্ত রেখাংশ টেনে **বিন্দুর দিকে** তীরচিহ্ন দিই।

::: fig চিত্র: $O$ সাপেক্ষে পাঁচটি বিন্দুর অবস্থান ভেক্টর
<svg viewBox="0 0 330 280" width="330" class="anim">
<line x1="15" y1="25" x2="15" y2="265" class="grid"/>
<line x1="45" y1="25" x2="45" y2="265" class="grid"/>
<line x1="75" y1="25" x2="75" y2="265" class="grid"/>
<line x1="105" y1="25" x2="105" y2="265" class="grid"/>
<line x1="135" y1="25" x2="135" y2="265" class="grid"/>
<line x1="165" y1="25" x2="165" y2="265" class="grid"/>
<line x1="195" y1="25" x2="195" y2="265" class="grid"/>
<line x1="225" y1="25" x2="225" y2="265" class="grid"/>
<line x1="255" y1="25" x2="255" y2="265" class="grid"/>
<line x1="285" y1="25" x2="285" y2="265" class="grid"/>
<line x1="315" y1="25" x2="315" y2="265" class="grid"/>
<line x1="15" y1="25" x2="315" y2="25" class="grid"/>
<line x1="15" y1="55" x2="315" y2="55" class="grid"/>
<line x1="15" y1="85" x2="315" y2="85" class="grid"/>
<line x1="15" y1="115" x2="315" y2="115" class="grid"/>
<line x1="15" y1="145" x2="315" y2="145" class="grid"/>
<line x1="15" y1="175" x2="315" y2="175" class="grid"/>
<line x1="15" y1="205" x2="315" y2="205" class="grid"/>
<line x1="15" y1="235" x2="315" y2="235" class="grid"/>
<line x1="15" y1="265" x2="315" y2="265" class="grid"/>
<circle cx="285" cy="55" r="3" class="dot s1"/>
<line x1="165" y1="145" x2="285" y2="55" class="arrow thick sA s1"/>
<text x="297" y="51" class="lbl s1" text-anchor="middle">A</text>
<text x="217" y="90" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">a</tspan></text>
<circle cx="75" cy="25" r="3" class="dot s2"/>
<line x1="165" y1="145" x2="75" y2="25" class="arrow thick sB s2"/>
<text x="63" y="29" class="lbl s2" text-anchor="middle">B</text>
<text x="108" y="89" class="lbl tB s2" text-anchor="middle"><tspan text-decoration="underline">b</tspan></text>
<circle cx="45" cy="145" r="3" class="dot s3"/>
<line x1="165" y1="145" x2="45" y2="145" class="arrow thick sC s3"/>
<text x="33" y="150" class="lbl s3" text-anchor="middle">C</text>
<text x="105" y="136" class="lbl tC s3" text-anchor="middle"><tspan text-decoration="underline">c</tspan></text>
<circle cx="165" cy="235" r="3" class="dot s4"/>
<line x1="165" y1="145" x2="165" y2="235" class="arrow thick sD s4"/>
<text x="165" y="255" class="lbl s4" text-anchor="middle">D</text>
<text x="153" y="194" class="lbl tD s4" text-anchor="middle"><tspan text-decoration="underline">d</tspan></text>
<circle cx="285" cy="205" r="3" class="dot s5"/>
<line x1="165" y1="145" x2="285" y2="205" class="arrow thick sA s5"/>
<text x="297" y="213" class="lbl s5" text-anchor="middle">E</text>
<text x="231" y="167" class="lbl tA s5" text-anchor="middle"><tspan text-decoration="underline">e</tspan></text>
<circle cx="165" cy="145" r="3" class="dot "/>
<text x="178" y="167" class="lbl" text-anchor="middle">O</text>
</svg>
:::

| বিন্দু | $O$ থেকে অবস্থান | অবস্থান ভেক্টর | দৈর্ঘ্য (সেমি) |
|---|---|---|---|
| $A$ | $4$ ঘর ডানে, $3$ ঘর উপরে | $\overrightarrow{OA}=\underline{a}$ | $\sqrt{4^2+3^2}=5$ |
| $B$ | $3$ ঘর বামে, $4$ ঘর উপরে | $\overrightarrow{OB}=\underline{b}$ | $\sqrt{3^2+4^2}=5$ |
| $C$ | $4$ ঘর বামে | $\overrightarrow{OC}=\underline{c}$ | $4$ |
| $D$ | $3$ ঘর নিচে | $\overrightarrow{OD}=\underline{d}$ | $3$ |
| $E$ | $4$ ঘর ডানে, $2$ ঘর নিচে | $\overrightarrow{OE}=\underline{e}$ | $\sqrt{4^2+2^2}\approx4.5$ |

লক্ষ করো, $\underline{a}$ ও $\underline{b}$ এর দৈর্ঘ্য সমান কিন্তু দিক আলাদা, তাই $\underline{a}\neq\underline{b}$।
:::
:::
