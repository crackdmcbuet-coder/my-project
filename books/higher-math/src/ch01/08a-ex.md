::: q ১৭
কোনো শ্রেণির $30$ জন শিক্ষার্থীর মধ্যে $19$ জন অর্থনীতি, $17$ জন ভূগোল, $11$ জন পৌরনীতি, $12$ জন অর্থনীতি ও ভূগোল, $4$ জন পৌরনীতি ও ভূগোল, $7$ জন অর্থনীতি ও পৌরনীতি এবং $3$ জন তিনটি বিষয়ই নিয়েছে। কতজন শিক্ষার্থী তিনটি বিষয়ের কোনটিই নেয়নি?
:::
::: sol
ধরি, সকল শিক্ষার্থীর সেট $U$ এবং অর্থনীতি, ভূগোল ও পৌরনীতি নেওয়া শিক্ষার্থীদের সেট যথাক্রমে $E$, $G$ ও $P$।

**দেওয়া আছে:** $n(U)=30$, $n(E)=19$, $n(G)=17$, $n(P)=11$,

$n(E\cap G)=12$, $n(G\cap P)=4$, $n(E\cap P)=7$, $n(E\cap G\cap P)=3$।

**ধাপ ১ — অন্তত একটি বিষয় নিয়েছে কতজন:** তিনটি সেটের সংযোগের সূত্র থেকে,

$$\begin{aligned}
n(E\cup G\cup P) &= n(E)+n(G)+n(P)-n(E\cap G)-n(G\cap P) \\
&\quad -n(E\cap P)+n(E\cap G\cap P) \\
&= 19+17+11-12-4-7+3 \\
&= 47-23+3 \\
&= 27
\end{aligned}$$

**ধাপ ২ — কোনোটিই নেয়নি কতজন:** এরা $(E\cup G\cup P)'$ সেটের সদস্য।

$$\begin{aligned}
n\big((E\cup G\cup P)'\big) &= n(U)-n(E\cup G\cup P) \\
&= 30-27 = 3
\end{aligned}$$

**ভেনচিত্রে মিলিয়ে দেখো:** ঠিক মাঝের অংশ ($3$) থেকে শুরু করে বাইরের দিকে যাও।

::: fig চিত্র: $30$ জন শিক্ষার্থীর বিষয় নির্বাচন (রঙিন অংশ = কোনোটিই নেয়নি)
<svg viewBox="0 0 404 292" width="370" class="anim">
<rect x="14" y="14" width="362" height="266"/>
<rect x="14" y="14" width="362" height="266" class="fillB s9"/>
<circle cx="150" cy="190" r="72" class="fillW s1"/>
<circle cx="240" cy="190" r="72" class="fillW s2"/>
<circle cx="195" cy="115" r="72" class="fillW s3"/>
<text x="390" y="28" class="lbl" text-anchor="middle">U</text>
<text x="340" y="262" class="num b s9" text-anchor="middle">3</text>
<circle cx="150" cy="190" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="240" cy="190" r="72" pathLength="1" class="draw sB s2"/>
<circle cx="195" cy="115" r="72" pathLength="1" class="draw sC s3"/>
<text x="70" y="150" class="lbl tA s1" text-anchor="middle">E</text>
<text x="320" y="150" class="lbl tB s2" text-anchor="middle">G</text>
<text x="262" y="62" class="lbl tC s3" text-anchor="middle">P</text>
<text x="195" y="167" class="num s4" text-anchor="middle">3</text>
<text x="195" y="218" class="num s5" text-anchor="middle">9</text>
<text x="158" y="143" class="num s6" text-anchor="middle">4</text>
<text x="232" y="143" class="num s7" text-anchor="middle">1</text>
<text x="122" y="215" class="num s8" text-anchor="middle">3</text>
<text x="268" y="215" class="num s8" text-anchor="middle">4</text>
<text x="195" y="82" class="num s8" text-anchor="middle">3</text>
</svg>
:::

| অংশ | হিসাব | জন |
|:---|---|---|
| তিনটি বিষয়ই | দেওয়া আছে | $3$ |
| কেবল অর্থনীতি ও ভূগোল | $12-3$ | $9$ |
| কেবল অর্থনীতি ও পৌরনীতি | $7-3$ | $4$ |
| কেবল ভূগোল ও পৌরনীতি | $4-3$ | $1$ |
| শুধু অর্থনীতি | $19-(3+9+4)$ | $3$ |
| শুধু ভূগোল | $17-(3+9+1)$ | $4$ |
| শুধু পৌরনীতি | $11-(3+4+1)$ | $3$ |

মোট $3+9+4+1+3+4+3=27$ জন; বাকি থাকে $30-27=3$ জন।

::: warn
"$12$ জন অর্থনীতি ও ভূগোল" বললে তিনটি বিষয়ই নেওয়া $3$ জনও এই $12$ জনের মধ্যে আছে। তাই ভেনচিত্রে ওই অংশে $12$ নয়, $12-3=9$ বসবে।
:::

**উত্তর:** $3$ জন
:::

::: q ১৮
নিচের ভেনচিত্রে সংশ্লিষ্ট সেটের উপাদান সংখ্যা দেখানো হয়েছে, যেখানে সার্বিক সেট $U=A\cup B\cup C$।

::: fig চিত্র: প্রশ্নের ভেনচিত্র
<svg viewBox="0 0 404 204" width="370" class="anim">
<rect x="12" y="24" width="364" height="168"/>
<text x="390" y="40" class="lbl" text-anchor="middle">U</text>
<circle cx="94" cy="116" r="66" pathLength="1" class="draw sA s1"/>
<text x="38" y="58" class="lbl tA s1" text-anchor="middle">A</text>
<circle cx="194" cy="116" r="66" pathLength="1" class="draw sB s2"/>
<text x="194" y="40" class="lbl tB s2" text-anchor="middle">B</text>
<circle cx="294" cy="116" r="66" pathLength="1" class="draw sC s3"/>
<text x="350" y="58" class="lbl tC s3" text-anchor="middle">C</text>
<text x="94" y="121" class="num s4" text-anchor="middle">8</text>
<text x="144" y="121" class="num s4" text-anchor="middle"><tspan font-style="italic">x</tspan></text>
<text x="194" y="121" class="num s4" text-anchor="middle">6</text>
<text x="244" y="121" class="num s4" text-anchor="middle">4</text>
<text x="296" y="121" class="num s4" text-anchor="middle"><tspan font-style="italic">y</tspan></text>
</svg>
:::

(ক) যদি $n(A\cap B)=n(B\cap C)$ হয়, তবে $x$ এর মান নির্ণয় করো।

(খ) যদি $n(B\cap C')=n(A'\cap C)$ হয়, তবে $y$ এর মান নির্ণয় করো।

(গ) $n(U)$ এর মান নির্ণয় করো।
:::
::: sol
**(ক)** ভেনচিত্র থেকে, $n(A\cap B)=x$ এবং $n(B\cap C)=4$।

শর্তমতে $n(A\cap B)=n(B\cap C)$

$\therefore x=4$

**(খ)** $B\cap C'$ মানে $B$ তে আছে কিন্তু $C$ তে নেই। চিত্রে এর দুটি অংশ: $x$ ও $6$।

$$n(B\cap C')=x+6=4+6=10$$

$A'\cap C$ মানে $C$ তে আছে কিন্তু $A$ তে নেই। চিত্রে $A$ ও $C$ পরস্পরকে ছেদ করে না, তাই এটি পুরো $C$ সেট: অংশ দুটি $4$ ও $y$।

$$n(A'\cap C)=4+y$$

শর্তমতে,

$$\begin{aligned}
n(B\cap C') &= n(A'\cap C) \\
10 &= 4+y \\
y &= 10-4 = 6
\end{aligned}$$

**(গ)** $U=A\cup B\cup C$, তাই বৃত্তগুলোর বাইরে কোনো উপাদান নেই। পাঁচটি নিশ্ছেদ অংশ যোগ করলেই $n(U)$ পাওয়া যায়।

$$\begin{aligned}
n(U) &= 8+x+6+4+y \\
&= 8+4+6+4+6 \\
&= 28
\end{aligned}$$

::: fig চিত্র: $x=4,\ y=6$ বসানোর পর
<svg viewBox="0 0 404 204" width="370" class="anim">
<rect x="12" y="24" width="364" height="168"/>
<text x="390" y="40" class="lbl" text-anchor="middle">U</text>
<circle cx="94" cy="116" r="66" pathLength="1" class="draw sA s1"/>
<text x="38" y="58" class="lbl tA s1" text-anchor="middle">A</text>
<circle cx="194" cy="116" r="66" pathLength="1" class="draw sB s2"/>
<text x="194" y="40" class="lbl tB s2" text-anchor="middle">B</text>
<circle cx="294" cy="116" r="66" pathLength="1" class="draw sC s3"/>
<text x="350" y="58" class="lbl tC s3" text-anchor="middle">C</text>
<text x="94" y="121" class="num s4" text-anchor="middle">8</text>
<text x="144" y="121" class="num s4" text-anchor="middle">4</text>
<text x="194" y="121" class="num s4" text-anchor="middle">6</text>
<text x="244" y="121" class="num s4" text-anchor="middle">4</text>
<text x="296" y="121" class="num s4" text-anchor="middle">6</text>
</svg>
:::

**যাচাই:** $n(A)=12$, $n(B)=14$, $n(C)=10$; $n(A\cap B)=4$, $n(B\cap C)=4$ এবং $A\cap C=\varnothing$। সুতরাং $n(A\cup B\cup C)=12+14+10-4-4=28$।

**উত্তর:** (ক) $x=4$  (খ) $y=6$  (গ) $n(U)=28$
:::

::: q ১৯
নিচের ভেনচিত্রে $U=A\cup B\cup C$ এবং $n(U)=50$।

::: fig চিত্র: প্রশ্নের ভেনচিত্র
<svg viewBox="0 0 390 275" width="340" class="anim">
<circle cx="150" cy="190" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="240" cy="190" r="72" pathLength="1" class="draw sB s2"/>
<circle cx="195" cy="115" r="72" pathLength="1" class="draw sC s3"/>
<text x="80" y="250" class="lbl tA s1" text-anchor="middle">A</text>
<text x="312" y="250" class="lbl tB s2" text-anchor="middle">B</text>
<text x="270" y="72" class="lbl tC s3" text-anchor="middle">C</text>
<text x="195" y="167" class="num s4" text-anchor="middle">3</text>
<text x="195" y="218" class="num s5" text-anchor="middle"><tspan font-style="italic">x</tspan> + 1</text>
<text x="158" y="143" class="num s6" text-anchor="middle">2</text>
<text x="232" y="143" class="num s7" text-anchor="middle">0</text>
<text x="122" y="215" class="num s8" text-anchor="middle">2<tspan font-style="italic">x</tspan></text>
<text x="268" y="215" class="num s8" text-anchor="middle"><tspan font-style="italic">x</tspan> − 1</text>
<text x="195" y="82" class="num s8" text-anchor="middle"><tspan font-style="italic">x</tspan> + 5</text>
</svg>
:::

(ক) $x$ এর মান নির্ণয় করো।

(খ) $n(B\cap C')$ এবং $n(A'\cap B)$ এর মান নির্ণয় করো।

(গ) $n(A\cap B\cap C')$ এর মান নির্ণয় করো।
:::
::: sol
**(ক)** $U=A\cup B\cup C$, তাই ভেনচিত্রের সাতটি নিশ্ছেদ অংশের উপাদান সংখ্যার যোগফলই $n(U)$।

$$\begin{aligned}
2x+(x+1)+(x-1)+(x+5)+2+0+3 &= 50 \\
(2x+x+x+x)+(1-1+5+2+3) &= 50 \\
5x+10 &= 50 \\
5x &= 40 \\
x &= 8
\end{aligned}$$

::: fig চিত্র: $x=8$ বসিয়ে প্রতিটি অংশের উপাদান সংখ্যা
<svg viewBox="0 0 390 275" width="320" class="anim">
<circle cx="150" cy="190" r="72" pathLength="1" class="draw sA s1"/>
<circle cx="240" cy="190" r="72" pathLength="1" class="draw sB s2"/>
<circle cx="195" cy="115" r="72" pathLength="1" class="draw sC s3"/>
<text x="80" y="250" class="lbl tA s1" text-anchor="middle">A</text>
<text x="312" y="250" class="lbl tB s2" text-anchor="middle">B</text>
<text x="270" y="72" class="lbl tC s3" text-anchor="middle">C</text>
<text x="195" y="167" class="num s4" text-anchor="middle">3</text>
<text x="195" y="218" class="num s5" text-anchor="middle">9</text>
<text x="158" y="143" class="num s6" text-anchor="middle">2</text>
<text x="232" y="143" class="num s7" text-anchor="middle">0</text>
<text x="122" y="215" class="num s8" text-anchor="middle">16</text>
<text x="268" y="215" class="num s8" text-anchor="middle">7</text>
<text x="195" y="82" class="num s8" text-anchor="middle">13</text>
</svg>
:::

**যাচাই:** $16+9+7+13+2+0+3=50$, যা $n(U)$ এর সমান।

**(খ)** $B\cap C'$ মানে $B$ তে আছে কিন্তু $C$ তে নেই। চিত্রে অংশ দুটি: $x+1$ ও $x-1$।

$$\begin{aligned}
n(B\cap C') &= (x+1)+(x-1) \\
&= 2x = 2\times 8 = 16
\end{aligned}$$

$A'\cap B$ মানে $B$ তে আছে কিন্তু $A$ তে নেই। চিত্রে অংশ দুটি: $x-1$ ও $0$।

$$\begin{aligned}
n(A'\cap B) &= (x-1)+0 \\
&= 8-1 = 7
\end{aligned}$$

**(গ)** $A\cap B\cap C'$ মানে $A$ ও $B$ উভয়েই আছে কিন্তু $C$ তে নেই। চিত্রে এটি একটিই অংশ: $x+1$।

$$n(A\cap B\cap C')=x+1=8+1=9$$

::: tip
এ ধরনের প্রশ্নে প্রথমে $C'$ দেখলে $C$ বৃত্তের ভিতরের সব অংশ মনে মনে মুছে দাও; যা বাকি থাকে, তার মধ্যে বাকি শর্ত মেলাও।
:::

**উত্তর:** (ক) $x=8$  (খ) $n(B\cap C')=16$, $n(A'\cap B)=7$  (গ) $n(A\cap B\cap C')=9$
:::

::: q ২০
তিনটি সেট $A$, $B$ এবং $C$ এমনভাবে দেওয়া আছে যেন, $A\cap B=\varnothing$, $A\cap C=\varnothing$ এবং $C\subset B$। ভেনচিত্র অঙ্কন করে সেটগুলোর ব্যাখ্যা দাও।
:::
::: sol
::: fig চিত্র: $A$ ও $B$ নিশ্ছেদ, $C$ পুরোপুরি $B$ এর ভিতরে
<svg viewBox="0 0 386 210" width="350" class="anim">
<rect x="14" y="16" width="344" height="180"/>
<text x="372" y="32" class="lbl" text-anchor="middle">U</text>
<circle cx="95" cy="106" r="58" pathLength="1" class="draw fillA sA s1"/>
<text x="95" y="111" class="lbl tA s1" text-anchor="middle">A</text>
<circle cx="255" cy="106" r="78" pathLength="1" class="draw fillB sB s2"/>
<text x="255" y="54" class="lbl tB s2" text-anchor="middle">B</text>
<circle cx="255" cy="126" r="40" pathLength="1" class="draw fillC sC s3"/>
<text x="255" y="131" class="lbl tC s3" text-anchor="middle">C</text>
</svg>
:::

প্রতিটি শর্ত চিত্রে কী বোঝায় দেখো:

| শর্ত | অর্থ | চিত্রে |
|:---|:---|:---|
| $A\cap B=\varnothing$ | $A$ ও $B$ এর কোনো সাধারণ উপাদান নেই, অর্থাৎ এরা নিশ্ছেদ সেট | $A$ ও $B$ বৃত্ত আলাদা |
| $A\cap C=\varnothing$ | $A$ ও $C$ এর কোনো সাধারণ উপাদান নেই, অর্থাৎ এরাও নিশ্ছেদ সেট | $A$ ও $C$ বৃত্ত আলাদা |
| $C\subset B$ | $C$ এর প্রতিটি উপাদান $B$ তে আছে এবং $C\neq B$; $C$ হলো $B$ এর প্রকৃত উপসেট | $C$ বৃত্তটি $B$ বৃত্তের ভিতরে |

**চিত্র থেকে আরও যা বোঝা যায়:**

- $C\subset B$ বলে $B\cup C=B$ এবং $B\cap C=C$।
- $C\neq B$ বলে $B\setminus C\neq\varnothing$, অর্থাৎ $B$ তে এমন উপাদান আছে যা $C$ তে নেই।
- $A$ এর কোনো উপাদান $B$ বা $C$ তে নেই, তাই $A\subseteq B'$ এবং $A\subseteq C'$।
- $A\cap B\cap C=\varnothing$, অর্থাৎ তিনটি সেটের কোনো সাধারণ উপাদান নেই।

**উদাহরণ:** $A=\{1,2\}$, $B=\{3,4,5\}$, $C=\{3,4\}$ নিলে $A\cap B=\varnothing$, $A\cap C=\varnothing$ এবং $C\subset B$ — তিনটি শর্তই পূরণ হয়।

::: tip
$A\cap B=\varnothing$ এবং $C\subset B$ হলে $A\cap C=\varnothing$ আপনা থেকেই সত্য। কারণ $C$ এর সব উপাদান $B$ তে আছে, আর $B$ এর কোনো উপাদান $A$ তে নেই।
:::

**উত্তর:** ভেনচিত্রে $A$ ও $B$ দুটি আলাদা বৃত্ত এবং $C$ বৃত্তটি $B$ এর ভিতরে।
:::
