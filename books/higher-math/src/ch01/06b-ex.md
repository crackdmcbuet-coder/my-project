::: q ৬
ভেনচিত্রে $A$ ও $B$ সেটের উপাদানগুলোর সংখ্যা দেখানো হয়েছে। যদি $n(A)=n(B)$ হয়, তবে নির্ণয় করো:

(ক) $x$ এর মান  (খ) $n(A\cup B)$  (গ) $n(B\setminus A)$

::: fig চিত্র: $A$ ও $B$ সেটের বিভিন্ন অংশের উপাদান সংখ্যা
<svg viewBox="0 0 306 212" width="290">
<rect x="8" y="10" width="274" height="192"/>
<text x="295" y="24" class="lbl" text-anchor="middle">U</text>
<circle cx="105" cy="108" r="80"/>
<circle cx="185" cy="108" r="80"/>
<text x="36" y="46" class="lbl" text-anchor="middle">A</text>
<text x="254" y="46" class="lbl" text-anchor="middle">B</text>
<text x="65" y="113" class="lbl" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">3</tspan>x</text>
<text x="145" y="113" class="lbl" text-anchor="middle">x</text>
<text x="226" y="113" class="lbl" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">2</tspan>x<tspan font-family="KaTeX_Main" font-style="normal"> + 8</tspan></text>
</svg>
:::
:::
::: sol
চিত্র থেকে পাই, $n(A\setminus B)=3x$, $n(A\cap B)=x$ এবং $n(B\setminus A)=2x+8$।

**(ক)** পুরো $A$ বৃত্তে দুটি অংশ আছে: $A\setminus B$ ও $A\cap B$। $B$ বৃত্তেও তেমনি দুটি অংশ। তাই

$$\begin{aligned}
n(A)&=3x+x=4x\\
n(B)&=x+(2x+8)=3x+8
\end{aligned}$$

শর্তমতে $n(A)=n(B)$, সুতরাং

$$\begin{aligned}
4x&=3x+8\\
4x-3x&=8\\
\therefore x&=8
\end{aligned}$$

**(খ)** $A\setminus B$, $A\cap B$ ও $B\setminus A$ পরস্পর নিশ্ছেদ এবং এদের সংযোগ $A\cup B$। তাই

$$\begin{aligned}
n(A\cup B)&=3x+x+(2x+8)\\
&=6x+8\\
&=6\times 8+8\\
&=56
\end{aligned}$$

**(গ)** $B\setminus A$ হলো $B$ বৃত্তের সেই অংশ, যা $A$-এর বাইরে:

$$\begin{aligned}
n(B\setminus A)&=2x+8\\
&=2\times 8+8\\
&=24
\end{aligned}$$

::: fig চিত্র: $x=8$ বসানোর পর প্রতিটি অংশের উপাদান সংখ্যা
<svg viewBox="0 0 306 212" width="290" class="anim">
<rect x="8" y="10" width="274" height="192"/>
<text x="295" y="24" class="lbl" text-anchor="middle">U</text>
<path d="M 145 38.7 A 80 80 0 0 1 145 177.3 A 80 80 0 0 1 145 38.7 Z" class="fillC s3" stroke="none"/>
<circle cx="105" cy="108" r="80" pathLength="1" class="draw s1"/>
<circle cx="185" cy="108" r="80" pathLength="1" class="draw s2"/>
<text x="36" y="46" class="lbl s1" text-anchor="middle">A</text>
<text x="254" y="46" class="lbl s2" text-anchor="middle">B</text>
<text x="65" y="113" class="num b s4" text-anchor="middle">24</text>
<text x="145" y="113" class="num b s3" text-anchor="middle">8</text>
<text x="226" y="113" class="num b s5" text-anchor="middle">24</text>
</svg>
:::

**মিলিয়ে দেখা:** $n(A)=24+8=32$ এবং $n(B)=8+24=32$, দুটি সমান। আবার $n(A)+n(B)-n(A\cap B)=32+32-8=56$।

**উত্তর:** (ক) $x=8$; (খ) $n(A\cup B)=56$; (গ) $n(B\setminus A)=24$
:::

::: q ৭
যদি $U=\{x : x \text{ ধনাত্মক পূর্ণসংখ্যা}\}$, $A=\{x : x\ge 5\}\subset U$ এবং $B=\{x : 5x<12\}\subset U$, তবে $n(A\cap B)$ এবং $n(A'\cup B)$ এর মান নির্ণয় করো।
:::
::: sol
আগে সেটগুলো তালিকা পদ্ধতিতে লিখি।

$$U=\{1,2,3,4,5,6,\cdots\},\qquad A=\{5,6,7,8,\cdots\}$$

$B$-এর জন্য $5x<12$, বা $x<\dfrac{12}{5}$, অর্থাৎ $x<2.4$। $x$ ধনাত্মক পূর্ণসংখ্যা, তাই

$$B=\{1,2\}$$

::: fig চিত্র: $U$-এর প্রথম কয়েকটি উপাদানে $A$, $B$, $A'$ ও $A'\cup B$
<svg viewBox="0 0 424 218" width="420" class="anim">
<text x="78" y="27" class="lbl tD s1" text-anchor="end">U</text>
<rect x="92" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="107.0" y="27" class="num b s1" text-anchor="middle">1</text>
<rect x="126" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="141.0" y="27" class="num b s1" text-anchor="middle">2</text>
<rect x="160" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="175.0" y="27" class="num b s1" text-anchor="middle">3</text>
<rect x="194" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="209.0" y="27" class="num b s1" text-anchor="middle">4</text>
<rect x="228" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="243.0" y="27" class="num b s1" text-anchor="middle">5</text>
<rect x="262" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="277.0" y="27" class="num b s1" text-anchor="middle">6</text>
<rect x="296" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="311.0" y="27" class="num b s1" text-anchor="middle">7</text>
<rect x="330" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="345.0" y="27" class="num b s1" text-anchor="middle">8</text>
<rect x="364" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="379.0" y="27" class="num b s1" text-anchor="middle">9</text>
<text x="406" y="27" class="num s1" text-anchor="middle">…</text>
<text x="78" y="69" class="lbl tA s2" text-anchor="end">A</text>
<rect x="92" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="126" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="160" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="194" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="228" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="243.0" y="69" class="num b s2" text-anchor="middle">5</text>
<rect x="262" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="277.0" y="69" class="num b s2" text-anchor="middle">6</text>
<rect x="296" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="311.0" y="69" class="num b s2" text-anchor="middle">7</text>
<rect x="330" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="345.0" y="69" class="num b s2" text-anchor="middle">8</text>
<rect x="364" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="379.0" y="69" class="num b s2" text-anchor="middle">9</text>
<text x="406" y="69" class="num s2" text-anchor="middle">…</text>
<text x="78" y="111" class="lbl tB s3" text-anchor="end">B</text>
<rect x="92" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="107.0" y="111" class="num b s3" text-anchor="middle">1</text>
<rect x="126" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="141.0" y="111" class="num b s3" text-anchor="middle">2</text>
<rect x="160" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="194" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="228" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="262" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="296" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="330" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="364" y="92" width="30" height="28" rx="5" class="thin s3"/>
<text x="406" y="111" class="num s3" text-anchor="middle">…</text>
<text x="78" y="153" class="lbl tD s4" text-anchor="end">A′</text>
<rect x="92" y="134" width="30" height="28" rx="5" class="fillD sD s4"/>
<text x="107.0" y="153" class="num b s4" text-anchor="middle">1</text>
<rect x="126" y="134" width="30" height="28" rx="5" class="fillD sD s4"/>
<text x="141.0" y="153" class="num b s4" text-anchor="middle">2</text>
<rect x="160" y="134" width="30" height="28" rx="5" class="fillD sD s4"/>
<text x="175.0" y="153" class="num b s4" text-anchor="middle">3</text>
<rect x="194" y="134" width="30" height="28" rx="5" class="fillD sD s4"/>
<text x="209.0" y="153" class="num b s4" text-anchor="middle">4</text>
<rect x="228" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="262" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="296" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="330" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="364" y="134" width="30" height="28" rx="5" class="thin s4"/>
<text x="406" y="153" class="num s4" text-anchor="middle">…</text>
<text x="78" y="195" class="lbl tC s5" text-anchor="end">A′ ∪ B</text>
<rect x="92" y="176" width="30" height="28" rx="5" class="fillC sC s5"/>
<text x="107.0" y="195" class="num b s5" text-anchor="middle">1</text>
<rect x="126" y="176" width="30" height="28" rx="5" class="fillC sC s5"/>
<text x="141.0" y="195" class="num b s5" text-anchor="middle">2</text>
<rect x="160" y="176" width="30" height="28" rx="5" class="fillC sC s5"/>
<text x="175.0" y="195" class="num b s5" text-anchor="middle">3</text>
<rect x="194" y="176" width="30" height="28" rx="5" class="fillC sC s5"/>
<text x="209.0" y="195" class="num b s5" text-anchor="middle">4</text>
<rect x="228" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="262" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="296" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="330" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="364" y="176" width="30" height="28" rx="5" class="thin s5"/>
<text x="406" y="195" class="num s5" text-anchor="middle">…</text>
</svg>
:::

**$n(A\cap B)$ নির্ণয়:** $A$-এর সব উপাদান $5$ বা তার বড়, আর $B$-এর উপাদান শুধু $1$ ও $2$। কোনো সাধারণ উপাদান নেই।

$$A\cap B=\varnothing \quad\therefore\ n(A\cap B)=0$$

**$n(A'\cup B)$ নির্ণয়:**

$$\begin{aligned}
A'&=U\setminus A=\{1,2,3,4\}\\
A'\cup B&=\{1,2,3,4\}\cup\{1,2\}=\{1,2,3,4\}
\end{aligned}$$

$$\therefore\ n(A'\cup B)=4$$

**উত্তর:** $n(A\cap B)=0$ এবং $n(A'\cup B)=4$
:::

::: q ৮
যদি $U=\{x : x \text{ জোড় পূর্ণসংখ্যা}\}$, $A=\{x : 3x\ge 25\}\subset U$ এবং $B=\{x : 5x<12\}\subset U$ হয়, তাহলে $n(A\cap B)$ এবং $n(A'\cap B')$ এর মান নির্ণয় করো।
:::
::: sol
$U$ সব জোড় পূর্ণসংখ্যার সেট, তাই এতে $0$ ও ঋণাত্মক জোড় সংখ্যাও আছে:

$$U=\{\cdots,-4,-2,0,2,4,6,\cdots\}$$

**$A$ নির্ণয়:** $3x\ge 25$, বা $x\ge\dfrac{25}{3}=8\dfrac13$। $8\dfrac13$-এর চেয়ে বড় প্রথম জোড় সংখ্যা $10$, তাই

$$A=\{10,12,14,\cdots\}$$

**$B$ নির্ণয়:** $5x<12$, বা $x<\dfrac{12}{5}=2.4$। $2.4$-এর চেয়ে ছোট সবচেয়ে বড় জোড় সংখ্যা $2$, তাই

$$B=\{\cdots,-4,-2,0,2\}$$

::: fig চিত্র: $U$-এর কয়েকটি উপাদানে $A$, $B$, $A'$, $B'$ ও $A'\cap B'$
<svg viewBox="0 0 476 260" width="450" class="anim">
<text x="76" y="27" class="lbl tD s1" text-anchor="end">U</text>
<rect x="110" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="125.0" y="27" class="num b s1" text-anchor="middle">−4</text>
<rect x="144" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="159.0" y="27" class="num b s1" text-anchor="middle">−2</text>
<rect x="178" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="193.0" y="27" class="num b s1" text-anchor="middle">0</text>
<rect x="212" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="227.0" y="27" class="num b s1" text-anchor="middle">2</text>
<rect x="246" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="261.0" y="27" class="num b s1" text-anchor="middle">4</text>
<rect x="280" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="295.0" y="27" class="num b s1" text-anchor="middle">6</text>
<rect x="314" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="329.0" y="27" class="num b s1" text-anchor="middle">8</text>
<rect x="348" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="363.0" y="27" class="num b s1" text-anchor="middle">10</text>
<rect x="382" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="397.0" y="27" class="num b s1" text-anchor="middle">12</text>
<rect x="416" y="8" width="30" height="28" rx="5" class="fillW sD s1"/>
<text x="431.0" y="27" class="num b s1" text-anchor="middle">14</text>
<text x="458" y="27" class="num s1" text-anchor="middle">…</text>
<text x="97" y="27" class="num s1" text-anchor="middle">…</text>
<text x="76" y="69" class="lbl tA s2" text-anchor="end">A</text>
<rect x="110" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="144" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="178" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="212" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="246" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="280" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="314" y="50" width="30" height="28" rx="5" class="thin s2"/>
<rect x="348" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="363.0" y="69" class="num b s2" text-anchor="middle">10</text>
<rect x="382" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="397.0" y="69" class="num b s2" text-anchor="middle">12</text>
<rect x="416" y="50" width="30" height="28" rx="5" class="fillA sA s2"/>
<text x="431.0" y="69" class="num b s2" text-anchor="middle">14</text>
<text x="458" y="69" class="num s2" text-anchor="middle">…</text>
<text x="97" y="69" class="num s2" text-anchor="middle">…</text>
<text x="76" y="111" class="lbl tB s3" text-anchor="end">B</text>
<rect x="110" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="125.0" y="111" class="num b s3" text-anchor="middle">−4</text>
<rect x="144" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="159.0" y="111" class="num b s3" text-anchor="middle">−2</text>
<rect x="178" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="193.0" y="111" class="num b s3" text-anchor="middle">0</text>
<rect x="212" y="92" width="30" height="28" rx="5" class="fillB sB s3"/>
<text x="227.0" y="111" class="num b s3" text-anchor="middle">2</text>
<rect x="246" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="280" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="314" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="348" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="382" y="92" width="30" height="28" rx="5" class="thin s3"/>
<rect x="416" y="92" width="30" height="28" rx="5" class="thin s3"/>
<text x="458" y="111" class="num s3" text-anchor="middle">…</text>
<text x="97" y="111" class="num s3" text-anchor="middle">…</text>
<text x="76" y="153" class="lbl tA s4" text-anchor="end">A′</text>
<rect x="110" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="125.0" y="153" class="num b s4" text-anchor="middle">−4</text>
<rect x="144" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="159.0" y="153" class="num b s4" text-anchor="middle">−2</text>
<rect x="178" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="193.0" y="153" class="num b s4" text-anchor="middle">0</text>
<rect x="212" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="227.0" y="153" class="num b s4" text-anchor="middle">2</text>
<rect x="246" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="261.0" y="153" class="num b s4" text-anchor="middle">4</text>
<rect x="280" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="295.0" y="153" class="num b s4" text-anchor="middle">6</text>
<rect x="314" y="134" width="30" height="28" rx="5" class="fillA sA s4"/>
<text x="329.0" y="153" class="num b s4" text-anchor="middle">8</text>
<rect x="348" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="382" y="134" width="30" height="28" rx="5" class="thin s4"/>
<rect x="416" y="134" width="30" height="28" rx="5" class="thin s4"/>
<text x="458" y="153" class="num s4" text-anchor="middle">…</text>
<text x="97" y="153" class="num s4" text-anchor="middle">…</text>
<text x="76" y="195" class="lbl tB s5" text-anchor="end">B′</text>
<rect x="110" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="144" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="178" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="212" y="176" width="30" height="28" rx="5" class="thin s5"/>
<rect x="246" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="261.0" y="195" class="num b s5" text-anchor="middle">4</text>
<rect x="280" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="295.0" y="195" class="num b s5" text-anchor="middle">6</text>
<rect x="314" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="329.0" y="195" class="num b s5" text-anchor="middle">8</text>
<rect x="348" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="363.0" y="195" class="num b s5" text-anchor="middle">10</text>
<rect x="382" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="397.0" y="195" class="num b s5" text-anchor="middle">12</text>
<rect x="416" y="176" width="30" height="28" rx="5" class="fillB sB s5"/>
<text x="431.0" y="195" class="num b s5" text-anchor="middle">14</text>
<text x="458" y="195" class="num s5" text-anchor="middle">…</text>
<text x="97" y="195" class="num s5" text-anchor="middle">…</text>
<text x="76" y="237" class="lbl tC s6" text-anchor="end">A′ ∩ B′</text>
<rect x="110" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="144" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="178" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="212" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="246" y="218" width="30" height="28" rx="5" class="fillC sC s6"/>
<text x="261.0" y="237" class="num b s6" text-anchor="middle">4</text>
<rect x="280" y="218" width="30" height="28" rx="5" class="fillC sC s6"/>
<text x="295.0" y="237" class="num b s6" text-anchor="middle">6</text>
<rect x="314" y="218" width="30" height="28" rx="5" class="fillC sC s6"/>
<text x="329.0" y="237" class="num b s6" text-anchor="middle">8</text>
<rect x="348" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="382" y="218" width="30" height="28" rx="5" class="thin s6"/>
<rect x="416" y="218" width="30" height="28" rx="5" class="thin s6"/>
<text x="458" y="237" class="num s6" text-anchor="middle">…</text>
<text x="97" y="237" class="num s6" text-anchor="middle">…</text>
</svg>
:::

**$n(A\cap B)$ নির্ণয়:** $A$-এর সবচেয়ে ছোট উপাদান $10$, আর $B$-এর সবচেয়ে বড় উপাদান $2$। তাই কোনো সাধারণ উপাদান নেই।

$$A\cap B=\varnothing \quad\therefore\ n(A\cap B)=0$$

**$n(A'\cap B')$ নির্ণয়:**

$$\begin{aligned}
A'&=U\setminus A=\{\cdots,-2,0,2,4,6,8\}\\
B'&=U\setminus B=\{4,6,8,10,\cdots\}\\
A'\cap B'&=\{4,6,8\}
\end{aligned}$$

$$\therefore\ n(A'\cap B')=3$$

**মিলিয়ে দেখা:** ডি মরগ্যানের সূত্রে $A'\cap B'=(A\cup B)'$। $A\cup B=\{\cdots,-2,0,2\}\cup\{10,12,\cdots\}$; $U$-এর যে উপাদানগুলো এতে নেই, সেগুলো $4,6,8$, অর্থাৎ $3$টি।

**উত্তর:** $n(A\cap B)=0$ এবং $n(A'\cap B')=3$
:::

::: warn
$A$, $B$, $A'$ বা $B'$ অনন্ত সেট হলেও তাদের ছেদ সান্ত হতে পারে, যেমন এখানে $A'\cap B'$। তাই আগে ছেদ বা সংযোগের তালিকা লেখো, তারপর উপাদান গোনো।
:::
