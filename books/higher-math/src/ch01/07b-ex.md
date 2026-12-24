::: q ১৪
প্রমাণ করো যে, $n(A)=p$, $n(B)=q$ এবং $A\cap B=\varnothing$ হলে, $n(A\cup B)=p+q$।
:::
::: sol
কোনো সেট $J_m=\{1,2,3,\cdots,m\}$ এর সমতুল হলে তার উপাদান সংখ্যা $m$। তাই দেখাব যে, $A\cup B\sim J_{p+q}$।

**ধাপ ১ — উপাদানগুলো সাজাই।** প্রথমে ধরি $p>0$, $q>0$। যেহেতু $n(A)=p$ এবং $n(B)=q$, মনে করি,

$$A=\{a_1,a_2,a_3,\cdots,a_p\},\qquad B=\{b_1,b_2,b_3,\cdots,b_q\}$$

এখানে $a_1,a_2,\cdots,a_p$ পরস্পর ভিন্ন এবং $b_1,b_2,\cdots,b_q$ পরস্পর ভিন্ন।

**ধাপ ২ — মিল স্থাপন করি।** $A$ এর উপাদানের সঙ্গে $1$ থেকে $p$ এবং $B$ এর উপাদানের সঙ্গে তার পরের $q$টি সংখ্যা মিলাই:

$$a_i\leftrightarrow i\ \ (i=1,2,\cdots,p),\qquad b_j\leftrightarrow p+j\ \ (j=1,2,\cdots,q)$$

::: fig চিত্র: $A\cup B$ এর উপাদানের সঙ্গে $1$ থেকে $p+q$ পর্যন্ত সংখ্যার এক-এক মিল
<svg viewBox="0 0 490 195" width="460" class="anim">
<ellipse cx="120" cy="50" rx="108" ry="24" class="fillA sA"/>
<ellipse cx="370" cy="50" rx="108" ry="24" class="fillB sB"/>
<text x="120" y="18" class="lbl" text-anchor="middle">A</text>
<text x="370" y="18" class="lbl" text-anchor="middle">B</text>
<text x="40" y="54" class="lbl" text-anchor="middle">a<tspan dy="4" font-size="9">1</tspan></text>
<line x1="40" y1="78" x2="40" y2="122" class="arrow2 thin s1"/>
<text x="40" y="142" class="num s1" text-anchor="middle">1</text>
<text x="80" y="54" class="lbl" text-anchor="middle">a<tspan dy="4" font-size="9">2</tspan></text>
<line x1="80" y1="78" x2="80" y2="122" class="arrow2 thin s1"/>
<text x="80" y="142" class="num s1" text-anchor="middle">2</text>
<text x="120" y="54" class="lbl" text-anchor="middle">a<tspan dy="4" font-size="9">3</tspan></text>
<line x1="120" y1="78" x2="120" y2="122" class="arrow2 thin s1"/>
<text x="120" y="142" class="num s1" text-anchor="middle">3</text>
<text x="160" y="54" class="lbl" text-anchor="middle">⋯</text>
<line x1="160" y1="78" x2="160" y2="122" class="arrow2 thin s1"/>
<text x="160" y="142" class="num s1" text-anchor="middle">⋯</text>
<text x="200" y="54" class="lbl" text-anchor="middle">a<tspan dy="4" font-size="9">p</tspan></text>
<line x1="200" y1="78" x2="200" y2="122" class="arrow2 thin s1"/>
<text x="200" y="142" class="num s1" text-anchor="middle">p</text>
<text x="290" y="54" class="lbl" text-anchor="middle">b<tspan dy="4" font-size="9">1</tspan></text>
<line x1="290" y1="78" x2="290" y2="122" class="arrow2 thin s2"/>
<text x="290" y="142" class="num s2" text-anchor="middle">p+1</text>
<text x="330" y="54" class="lbl" text-anchor="middle">b<tspan dy="4" font-size="9">2</tspan></text>
<line x1="330" y1="78" x2="330" y2="122" class="arrow2 thin s2"/>
<text x="330" y="142" class="num s2" text-anchor="middle">p+2</text>
<text x="370" y="54" class="lbl" text-anchor="middle">b<tspan dy="4" font-size="9">3</tspan></text>
<line x1="370" y1="78" x2="370" y2="122" class="arrow2 thin s2"/>
<text x="370" y="142" class="num s2" text-anchor="middle">p+3</text>
<text x="410" y="54" class="lbl" text-anchor="middle">⋯</text>
<line x1="410" y1="78" x2="410" y2="122" class="arrow2 thin s2"/>
<text x="410" y="142" class="num s2" text-anchor="middle">⋯</text>
<text x="450" y="54" class="lbl" text-anchor="middle">b<tspan dy="4" font-size="9">q</tspan></text>
<line x1="450" y1="78" x2="450" y2="122" class="arrow2 thin s2"/>
<text x="450" y="142" class="num s2" text-anchor="middle">p+q</text>
<path d="M20 152 v10 h450 v-10" class="aux s3"/>
<text x="245" y="182" class="bn s3" text-anchor="middle">মোট p + q টি সংখ্যা</text>
</svg>
:::

**ধাপ ৩ — মিলটি এক-এক।**

- $A\cap B=\varnothing$ বলে কোনো $a_i$ কোনো $b_j$ এর সমান নয়। তাই $A\cup B$ এর প্রত্যেক উপাদান ঠিক একবার এসেছে এবং ঠিক একটি সংখ্যার সঙ্গে মিলেছে।
- $A$ এর উপাদান পেয়েছে $1,2,\cdots,p$ এবং $B$ এর উপাদান পেয়েছে $p+1,p+2,\cdots,p+q$। তাই কোনো সংখ্যা দুবার ব্যবহৃত হয়নি, আবার $J_{p+q}$ এর কোনো সংখ্যা বাদও পড়েনি।

$\therefore A\cup B\sim J_{p+q}$, অর্থাৎ $n(A\cup B)=p+q$।

**ধাপ ৪ — ফাঁকা সেটের ক্ষেত্র।** $p=0$ হলে $A=\varnothing$; তখন $A\cup B=B$, তাই $n(A\cup B)=q=p+q$ হয়। একইভাবে $q=0$ হলে $n(A\cup B)=p=p+q$ হয়।

অতএব সব ক্ষেত্রেই $n(A\cup B)=p+q$। (প্রমাণিত)
:::

::: q ১৫
প্রমাণ করো যে, $A,B,C$ সান্ত সেট হলে,

$$\begin{aligned}
n(A\cup B\cup C)={}&n(A)+n(B)+n(C)-n(A\cap B) \\
&-n(B\cap C)-n(C\cap A)+n(A\cap B\cap C)
\end{aligned}$$
:::
::: sol
**যা ব্যবহার করব (প্রতিজ্ঞা ৯):** যেকোনো সান্ত সেট $X$ ও $Y$ এর জন্য

$$n(X\cup Y)=n(X)+n(Y)-n(X\cap Y)$$

$A,B,C$ সান্ত বলে নিচের সব সংযোগ ও ছেদ সেটও সান্ত, তাই সূত্রটি প্রতিবার প্রয়োগ করা যায়।

**ধাপ ১।** সংযোগবিধি অনুযায়ী $A\cup B\cup C=(A\cup B)\cup C$। সূত্রে $X=A\cup B$, $Y=C$ বসিয়ে,

$$n(A\cup B\cup C)=n(A\cup B)+n(C)-n\big((A\cup B)\cap C\big)\quad\cdots(1)$$

**ধাপ ২।** সূত্রে $X=A$, $Y=B$ বসিয়ে,

$$n(A\cup B)=n(A)+n(B)-n(A\cap B)\quad\cdots(2)$$

**ধাপ ৩।** বণ্টনবিধি অনুযায়ী $(A\cup B)\cap C=(A\cap C)\cup(B\cap C)$। এবার $X=A\cap C$, $Y=B\cap C$ বসিয়ে,

$$\begin{aligned}
n\big((A\cup B)\cap C\big) &= n\big((A\cap C)\cup(B\cap C)\big) \\
&= n(A\cap C)+n(B\cap C)-n\big((A\cap C)\cap(B\cap C)\big)
\end{aligned}$$

কিন্তু $(A\cap C)\cap(B\cap C)=A\cap B\cap C$, কারণ দুই পাশেই থাকে ঠিক সেই উপাদানগুলো যারা $A,B,C$ তিনটিতেই আছে। আবার $A\cap C=C\cap A$। সুতরাং

$$n\big((A\cup B)\cap C\big)=n(C\cap A)+n(B\cap C)-n(A\cap B\cap C)\quad\cdots(3)$$

**ধাপ ৪।** (1) এ (2) ও (3) এর মান বসিয়ে,

$$\begin{aligned}
n(A\cup B\cup C) ={}& \{n(A)+n(B)-n(A\cap B)\}+n(C) \\
&-\{n(C\cap A)+n(B\cap C)-n(A\cap B\cap C)\} \\
={}& n(A)+n(B)+n(C)-n(A\cap B) \\
&-n(B\cap C)-n(C\cap A)+n(A\cap B\cap C)
\end{aligned}$$

সুতরাং প্রদত্ত সূত্রটি সত্য। (প্রমাণিত)

**ভেনচিত্রে মিলিয়ে দেখো:** সূত্রের ডানপক্ষে $A\cup B\cup C$ এর প্রতিটি উপাদান ঠিক একবার গোনা হয়।

::: fig চিত্র: তিনটি সেটের সাতটি অংশ
<svg viewBox="0 0 380 280" width="340" class="anim">
<rect x="20" y="15" width="340" height="250" class="thin"/>
<text x="348" y="34" class="lbl" text-anchor="middle">U</text>
<circle cx="150" cy="105" r="72" class="fillA sA s1" fill-opacity="0.5"/>
<circle cx="230" cy="105" r="72" class="fillB sB s2" fill-opacity="0.5"/>
<circle cx="190" cy="174" r="72" class="fillC sC s3" fill-opacity="0.5"/>
<text x="82" y="52" class="lbl s1" text-anchor="middle">A</text>
<text x="298" y="52" class="lbl s2" text-anchor="middle">B</text>
<text x="262" y="232" class="lbl s3" text-anchor="middle">C</text>
<text x="118" y="97" class="bn b s4" text-anchor="middle">১</text>
<text x="262" y="97" class="bn b s4" text-anchor="middle">২</text>
<text x="190" y="227" class="bn b s4" text-anchor="middle">৩</text>
<text x="190" y="84" class="bn b s4" text-anchor="middle">৪</text>
<text x="233" y="153" class="bn b s4" text-anchor="middle">৫</text>
<text x="147" y="153" class="bn b s4" text-anchor="middle">৬</text>
<text x="190" y="135" class="bn b s4" text-anchor="middle">৭</text>
</svg>
:::

| উপাদানটি যেখানে আছে | অংশ | একক সেটে যোগ | জোড়া ছেদে বিয়োগ | তিন ছেদে যোগ | মোট গণনা |
|:---|---|---|---|---|---|
| ঠিক একটি সেটে | ১–৩ | $1$ | $0$ | $0$ | $1$ |
| ঠিক দুটি সেটে | ৪–৬ | $2$ | $1$ | $0$ | ${2-1=1}$ |
| তিনটি সেটেই | ৭ | $3$ | $3$ | $1$ | ${3-3+1=1}$ |
:::

::: q ১৬
$A=\{a,b,x\}$ এবং $B=\{c,y\}$ সার্বিক সেট $U=\{a,b,c,x,y,z\}$ এর উপসেট হলে,

(ক) যাচাই করো যে, $(i)$ $A\subset B'$  $(ii)$ $A\cup B'=B'$  $(iii)$ $A'\cap B=B$

(খ) নির্ণয় করো $(A\cap B)\cup(A\cap B')$
:::
::: sol
::: fig চিত্র: $A$ ও $B$ নিশ্ছেদ সেট; $z$ কোনোটিতেই নেই
<svg viewBox="0 0 380 205" width="340" class="anim">
<rect x="20" y="20" width="340" height="170" class="thin"/>
<text x="348" y="40" class="lbl" text-anchor="middle">U</text>
<circle cx="115" cy="105" r="58" class="fillA sA s1"/>
<text x="115" y="38" class="lbl s1" text-anchor="middle">A</text>
<text x="95" y="95" class="lbl s1" text-anchor="middle">a</text>
<text x="135" y="95" class="lbl s1" text-anchor="middle">b</text>
<text x="115" y="130" class="lbl s1" text-anchor="middle">x</text>
<circle cx="255" cy="105" r="58" class="fillB sB s2"/>
<text x="255" y="38" class="lbl s2" text-anchor="middle">B</text>
<text x="238" y="110" class="lbl s2" text-anchor="middle">c</text>
<text x="272" y="110" class="lbl s2" text-anchor="middle">y</text>
<text x="338" y="172" class="lbl s3" text-anchor="middle">z</text>
</svg>
:::

আগে পূরক সেট দুটি বের করি।

$$\begin{aligned}
A' &= U\setminus A=\{a,b,c,x,y,z\}\setminus\{a,b,x\}=\{c,y,z\} \\
B' &= U\setminus B=\{a,b,c,x,y,z\}\setminus\{c,y\}=\{a,b,x,z\}
\end{aligned}$$

**(ক)**

$(i)$ $A=\{a,b,x\}$ এর তিনটি উপাদান $a,b,x$ সবই $B'=\{a,b,x,z\}$ তে আছে। আবার $z\in B'$ কিন্তু $z\notin A$।

$\therefore A\subset B'$ (যাচাই করা হলো)

$(ii)$ $A\cup B'=\{a,b,x\}\cup\{a,b,x,z\}=\{a,b,x,z\}=B'$

$\therefore A\cup B'=B'$ (যাচাই করা হলো)

$(iii)$ $A'\cap B=\{c,y,z\}\cap\{c,y\}=\{c,y\}=B$

$\therefore A'\cap B=B$ (যাচাই করা হলো)

**(খ)**

$$\begin{aligned}
A\cap B &= \{a,b,x\}\cap\{c,y\}=\varnothing \\
A\cap B' &= \{a,b,x\}\cap\{a,b,x,z\}=\{a,b,x\}
\end{aligned}$$

$$\therefore(A\cap B)\cup(A\cap B')=\varnothing\cup\{a,b,x\}=\{a,b,x\}=A$$

**যাচাই:** বণ্টনবিধি অনুযায়ী $(A\cap B)\cup(A\cap B')=A\cap(B\cup B')=A\cap U=A$, যা একই ফল।

**উত্তর:** (খ) $\{a,b,x\}$, অর্থাৎ $A$।
:::
