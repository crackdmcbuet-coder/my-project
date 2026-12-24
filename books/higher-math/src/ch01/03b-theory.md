### সেটের সমতা কীভাবে প্রমাণ করতে হয়

::: concept যাচাই আর প্রমাণ এক জিনিস নয়
দু-একটি নির্দিষ্ট সেট নিয়ে মিলিয়ে দেখা হলো **যাচাই**: তাতে বোঝা যায় সূত্রটি ওই সেটগুলোর জন্য খাটে। **প্রমাণ** করতে হয় এমনভাবে, যাতে যুক্তি *যেকোনো* সেটের জন্য চলে। তাই প্রমাণে সংখ্যার বদলে একটি যেকোনো উপাদান $x$ নেওয়া হয়।

$P=Q$ দেখাতে দুটি কথা দেখালেই চলে: $P$-এর প্রত্যেকে $Q$-তে আছে, আর $Q$-এর প্রত্যেকে $P$-তে আছে।
:::

::: steps $P=Q$ প্রমাণের ধাপ
1. **যেকোনো উপাদান ধরো:** লেখো “মনে করি, $x\in P$”।
2. **সংজ্ঞা দিয়ে ভাঙো:** $\cup$ থাকলে “অথবা”, $\cap$ থাকলে “এবং”, পূরক থাকলে “$\notin$” লেখো।
3. **নতুন করে জোড়ো:** একই সংজ্ঞা উল্টো দিকে ব্যবহার করে $x\in Q$-তে পৌঁছাও।
4. **প্রথম সিদ্ধান্ত:** $\therefore P\subseteq Q$।
5. **উল্টো পথে যাও:** “আবার মনে করি, $x\in Q$” ধরে $x\in P$ দেখাও, $\therefore Q\subseteq P$।
6. **শেষ কথা:** $P\subseteq Q$ এবং $Q\subseteq P$, সুতরাং $P=Q$।
:::

::: compare ভাঙা ও জোড়ার অভিধান
| যা লেখা আছে | তার মানে |
|:---|:---|
| $x\in A\cup B$ | $x\in A$ অথবা $x\in B$ |
| $x\in A\cap B$ | $x\in A$ এবং $x\in B$ |
| $x\notin A\cup B$ | $x\notin A$ **এবং** $x\notin B$ |
| $x\notin A\cap B$ | $x\notin A$ **অথবা** $x\notin B$ |
| $x\in A'$ | $x\notin A$ (যেখানে $x\in U$) |
| $x\in A\setminus B$ | $x\in A$ এবং $x\notin B$ |
| $(x,y)\in A\times B$ | $x\in A$ এবং $y\in B$ |
:::

নিয়মটি বণ্টনবিধির উপর খাটিয়ে দেখি। পাঠ্যবইয়ে এটি কেবল যাচাই করতে বলা হয়েছে; এখানে পুরো প্রমাণ রইল।

::: example বাড়তি উদাহরণ: বণ্টনবিধির প্রমাণ
প্রমাণ করো যে, $A\cap(B\cup C)=(A\cap B)\cup(A\cap C)$।

::: sol
মনে করি, $x\in A\cap(B\cup C)$। তাহলে,
$$\begin{aligned}
&x\in A\text{ এবং }x\in B\cup C\\
\Rightarrow\ &x\in A\text{ এবং }(x\in B\text{ অথবা }x\in C)\\
\Rightarrow\ &(x\in A\text{ এবং }x\in B)\text{ অথবা }(x\in A\text{ এবং }x\in C)\\
\Rightarrow\ &x\in A\cap B\text{ অথবা }x\in A\cap C\\
\Rightarrow\ &x\in(A\cap B)\cup(A\cap C)
\end{aligned}$$
$\therefore A\cap(B\cup C)\subseteq(A\cap B)\cup(A\cap C)$

আবার মনে করি, $x\in(A\cap B)\cup(A\cap C)$। তাহলে $x\in A\cap B$ অথবা $x\in A\cap C$।

- $x\in A\cap B$ হলে $x\in A$ এবং $x\in B$; তাই $x\in A$ এবং $x\in B\cup C$।
- $x\in A\cap C$ হলে $x\in A$ এবং $x\in C$; তাই $x\in A$ এবং $x\in B\cup C$।

দুই ক্ষেত্রেই $x\in A\cap(B\cup C)$। $\therefore(A\cap B)\cup(A\cap C)\subseteq A\cap(B\cup C)$

সুতরাং $A\cap(B\cup C)=(A\cap B)\cup(A\cap C)$ (প্রমাণিত)
:::
:::

### প্রতিজ্ঞা ১: ডি মরগ্যানের সূত্র

::: concept “না” ভেতরে ঢুকলে কী হয়
“আমি চা **অথবা** কফি খাই” — কথাটা ঠিক না হলে তার মানে আমি চা খাই না **এবং** কফি খাই না। অর্থাৎ “অথবা”-কে অস্বীকার করলে “এবং” আসে।

আবার, “আমি চা **এবং** কফি দুটোই খাই” — কথাটা ঠিক না হলে তার মানে আমি চা খাই না **অথবা** কফি খাই না, অন্তত একটি বাদ। অর্থাৎ “এবং”-কে অস্বীকার করলে “অথবা” আসে।
:::

::: formula প্রতিজ্ঞা ১ (ডি মরগ্যানের সূত্র)
সার্বিক সেট $U$-এর যেকোনো উপসেট $A$ ও $B$-এর জন্য

$$\text{(ক) } (A\cup B)'=A'\cap B' \qquad\qquad \text{(খ) } (A\cap B)'=A'\cup B'$$
:::

::: fig চিত্র: (ক) $(A\cup B)'$ এবং $A'\cap B'$ — প্রথম ও শেষ ছবির সবুজ অংশ একই
<svg viewBox="0 0 560 128" width="560" class="anim">
<rect x="3" y="4" width="134" height="98" class="fillW s1"/>
<path d="M3 4h134v98h-134zM70.0 37.3A30 30 0 1 0 70.0 86.7A30 30 0 1 0 70.0 37.3z" fill-rule="evenodd" class="fillC nostroke s1"/>
<rect x="3" y="4" width="134" height="98" class="thin s1"/>
<circle cx="53" cy="62" r="30" class="s1"/>
<circle cx="87" cy="62" r="30" class="s1"/>
<text x="17" y="95" class="lbl s1" text-anchor="middle">A</text>
<text x="124" y="95" class="lbl s1" text-anchor="middle">B</text>
<text x="127" y="21" class="lbl s1" text-anchor="middle">U</text>
<text x="70" y="121" class="num b tC s1" text-anchor="middle">(A ∪ B)'</text>
<rect x="143" y="4" width="134" height="98" class="fillW s2"/>
<path d="M143 4h134v98h-134zM210.0 37.3A30 30 0 1 0 210.0 86.7A30 30 0 0 0 210.0 37.3z" fill-rule="evenodd" class="fillA nostroke s2"/>
<rect x="143" y="4" width="134" height="98" class="thin s2"/>
<circle cx="193" cy="62" r="30" class="s2"/>
<circle cx="227" cy="62" r="30" class="s2"/>
<text x="157" y="95" class="lbl s2" text-anchor="middle">A</text>
<text x="264" y="95" class="lbl s2" text-anchor="middle">B</text>
<text x="267" y="21" class="lbl s2" text-anchor="middle">U</text>
<text x="210" y="121" class="num b s2" text-anchor="middle">A'</text>
<rect x="283" y="4" width="134" height="98" class="fillW s3"/>
<path d="M283 4h134v98h-134zM350.0 37.3A30 30 0 0 0 350.0 86.7A30 30 0 1 0 350.0 37.3z" fill-rule="evenodd" class="fillB nostroke s3"/>
<rect x="283" y="4" width="134" height="98" class="thin s3"/>
<circle cx="333" cy="62" r="30" class="s3"/>
<circle cx="367" cy="62" r="30" class="s3"/>
<text x="297" y="95" class="lbl s3" text-anchor="middle">A</text>
<text x="404" y="95" class="lbl s3" text-anchor="middle">B</text>
<text x="407" y="21" class="lbl s3" text-anchor="middle">U</text>
<text x="350" y="121" class="num b s3" text-anchor="middle">B'</text>
<rect x="423" y="4" width="134" height="98" class="fillW s4"/>
<path d="M423 4h134v98h-134zM490.0 37.3A30 30 0 1 0 490.0 86.7A30 30 0 1 0 490.0 37.3z" fill-rule="evenodd" class="fillC nostroke s4"/>
<rect x="423" y="4" width="134" height="98" class="thin s4"/>
<circle cx="473" cy="62" r="30" class="s4"/>
<circle cx="507" cy="62" r="30" class="s4"/>
<text x="437" y="95" class="lbl s4" text-anchor="middle">A</text>
<text x="544" y="95" class="lbl s4" text-anchor="middle">B</text>
<text x="547" y="21" class="lbl s4" text-anchor="middle">U</text>
<text x="490" y="121" class="num b tC s4" text-anchor="middle">A' ∩ B'</text>
</svg>
:::

::: fig চিত্র: (খ) $(A\cap B)'$ এবং $A'\cup B'$ — কেবল মাঝের সাধারণ অংশটুকু বাদ
<svg viewBox="0 0 560 128" width="560" class="anim">
<rect x="3" y="4" width="134" height="98" class="fillW s1"/>
<path d="M3 4h134v98h-134zM70.0 86.7A30 30 0 0 0 70.0 37.3A30 30 0 0 0 70.0 86.7z" fill-rule="evenodd" class="fillC nostroke s1"/>
<rect x="3" y="4" width="134" height="98" class="thin s1"/>
<circle cx="53" cy="62" r="30" class="s1"/>
<circle cx="87" cy="62" r="30" class="s1"/>
<text x="17" y="95" class="lbl s1" text-anchor="middle">A</text>
<text x="124" y="95" class="lbl s1" text-anchor="middle">B</text>
<text x="127" y="21" class="lbl s1" text-anchor="middle">U</text>
<text x="70" y="121" class="num b tC s1" text-anchor="middle">(A ∩ B)'</text>
<rect x="143" y="4" width="134" height="98" class="fillW s2"/>
<path d="M143 4h134v98h-134zM210.0 37.3A30 30 0 1 0 210.0 86.7A30 30 0 0 0 210.0 37.3z" fill-rule="evenodd" class="fillA nostroke s2"/>
<rect x="143" y="4" width="134" height="98" class="thin s2"/>
<circle cx="193" cy="62" r="30" class="s2"/>
<circle cx="227" cy="62" r="30" class="s2"/>
<text x="157" y="95" class="lbl s2" text-anchor="middle">A</text>
<text x="264" y="95" class="lbl s2" text-anchor="middle">B</text>
<text x="267" y="21" class="lbl s2" text-anchor="middle">U</text>
<text x="210" y="121" class="num b s2" text-anchor="middle">A'</text>
<rect x="283" y="4" width="134" height="98" class="fillW s3"/>
<path d="M283 4h134v98h-134zM350.0 37.3A30 30 0 0 0 350.0 86.7A30 30 0 1 0 350.0 37.3z" fill-rule="evenodd" class="fillB nostroke s3"/>
<rect x="283" y="4" width="134" height="98" class="thin s3"/>
<circle cx="333" cy="62" r="30" class="s3"/>
<circle cx="367" cy="62" r="30" class="s3"/>
<text x="297" y="95" class="lbl s3" text-anchor="middle">A</text>
<text x="404" y="95" class="lbl s3" text-anchor="middle">B</text>
<text x="407" y="21" class="lbl s3" text-anchor="middle">U</text>
<text x="350" y="121" class="num b s3" text-anchor="middle">B'</text>
<rect x="423" y="4" width="134" height="98" class="fillW s4"/>
<path d="M423 4h134v98h-134zM490.0 86.7A30 30 0 0 0 490.0 37.3A30 30 0 0 0 490.0 86.7z" fill-rule="evenodd" class="fillC nostroke s4"/>
<rect x="423" y="4" width="134" height="98" class="thin s4"/>
<circle cx="473" cy="62" r="30" class="s4"/>
<circle cx="507" cy="62" r="30" class="s4"/>
<text x="437" y="95" class="lbl s4" text-anchor="middle">A</text>
<text x="544" y="95" class="lbl s4" text-anchor="middle">B</text>
<text x="547" y="21" class="lbl s4" text-anchor="middle">U</text>
<text x="490" y="121" class="num b tC s4" text-anchor="middle">A' ∪ B'</text>
</svg>
:::

#### (ক) এর প্রমাণ: $(A\cup B)'=A'\cap B'$

| ধাপ | যথার্থতা |
|:---|:---|
| ১. মনে করি, $x\in(A\cup B)'$ | $x$ যেকোনো উপাদান |
| ২. $x\notin A\cup B$ | পূরক সেটের সংজ্ঞা |
| ৩. $x\notin A$ এবং $x\notin B$ | কোনো একটিতে থাকলেই $x$ সংযোগে চলে আসত |
| ৪. $x\in A'$ এবং $x\in B'$ | পূরক সেটের সংজ্ঞা |
| ৫. $x\in A'\cap B'$; $\ \therefore (A\cup B)'\subseteq A'\cap B'$ | ছেদ ও উপসেটের সংজ্ঞা |
| ৬. আবার মনে করি, $x\in A'\cap B'$ | উল্টো দিক |
| ৭. $x\in A'$ এবং $x\in B'$, অর্থাৎ $x\notin A$ এবং $x\notin B$ | ছেদ ও পূরকের সংজ্ঞা |
| ৮. $x\notin A\cup B$, অর্থাৎ $x\in(A\cup B)'$ | কোনোটিতেই নেই, তাই সংযোগেও নেই |
| ৯. $\therefore A'\cap B'\subseteq(A\cup B)'$ | উপসেটের সংজ্ঞা |
| ১০. সুতরাং $(A\cup B)'=A'\cap B'$ | ধাপ ৫ ও ৯ থেকে **(প্রমাণিত)** |

#### (খ) এর প্রমাণ: $(A\cap B)'=A'\cup B'$ (পাঠ্যবইয়ে নিজে করতে বলা হয়েছে)

| ধাপ | যথার্থতা |
|:---|:---|
| ১. মনে করি, $x\in(A\cap B)'$ | $x$ যেকোনো উপাদান |
| ২. $x\notin A\cap B$ | পূরক সেটের সংজ্ঞা |
| ৩. $x\notin A$ অথবা $x\notin B$ | দুটিতেই থাকলে $x$ ছেদে চলে আসত, তাই অন্তত একটিতে নেই |
| ৪. $x\in A'$ অথবা $x\in B'$ | পূরক সেটের সংজ্ঞা |
| ৫. $x\in A'\cup B'$; $\ \therefore (A\cap B)'\subseteq A'\cup B'$ | সংযোগ ও উপসেটের সংজ্ঞা |
| ৬. আবার মনে করি, $x\in A'\cup B'$ | উল্টো দিক |
| ৭. $x\in A'$ অথবা $x\in B'$, অর্থাৎ $x\notin A$ অথবা $x\notin B$ | সংযোগ ও পূরকের সংজ্ঞা |
| ৮. $x\notin A\cap B$, অর্থাৎ $x\in(A\cap B)'$ | ছেদে থাকতে হলে দুটিতেই থাকতে হয় |
| ৯. $\therefore A'\cup B'\subseteq(A\cap B)'$ | উপসেটের সংজ্ঞা |
| ১০. সুতরাং $(A\cap B)'=A'\cup B'$ | ধাপ ৫ ও ৯ থেকে **(প্রমাণিত)** |

::: warn
$(A\cup B)'=A'\cup B'$ লেখা সবচেয়ে প্রচলিত ভুল। পূরক ভেতরে নিলে চিহ্নটিও উল্টাতে হবে: $\cup\to\cap$ এবং $\cap\to\cup$।
:::

::: example বাড়তি উদাহরণ: ডি মরগ্যানের সূত্র যাচাই
$U=\{1,2,3,4,5,6,7,8\}$, $A=\{1,2,3,4\}$, $B=\{3,4,5,6\}$ হলে ডি মরগ্যানের সূত্র দুটি যাচাই করো।

::: sol
$A'=U\setminus A=\{5,6,7,8\}$ এবং $B'=U\setminus B=\{1,2,7,8\}$।

**(ক)** $A\cup B=\{1,2,3,4,5,6\}$, তাই $(A\cup B)'=\{7,8\}$।

আবার $A'\cap B'=\{5,6,7,8\}\cap\{1,2,7,8\}=\{7,8\}$।  $\therefore(A\cup B)'=A'\cap B'$

**(খ)** $A\cap B=\{3,4\}$, তাই $(A\cap B)'=\{1,2,5,6,7,8\}$।

আবার $A'\cup B'=\{5,6,7,8\}\cup\{1,2,7,8\}=\{1,2,5,6,7,8\}$।  $\therefore(A\cap B)'=A'\cup B'$ (যাচাই করা হলো)
:::
:::

### প্রতিজ্ঞা ২: অন্তরকে ছেদ দিয়ে লেখা

::: concept বাদ দেওয়া মানে বাইরের অংশ নেওয়া
“ক্লাসের যারা ফুটবল খেলে, তাদের থেকে ক্রিকেট খেলোয়াড়দের বাদ দাও” — আর “যারা ফুটবল খেলে এবং ক্রিকেট খেলে না, তাদের নাও” — একই দল। প্রথম বাক্যটি $A\setminus B$, দ্বিতীয়টি $A\cap B'$।
:::

::: formula প্রতিজ্ঞা ২
সার্বিক সেট $U$-এর যেকোনো উপসেট $A$ ও $B$-এর জন্য $\ A\setminus B=A\cap B'$
:::

::: fig চিত্র: $A$ (নীল) ও $B'$ (কমলা)-এর সাধারণ অংশই $A\setminus B$ (সবুজ)
<svg viewBox="0 0 560 128" width="560" class="anim">
<rect x="3" y="4" width="134" height="98" class="fillW s1"/>
<path d="M70.0 86.7A30 30 0 1 1 70.0 37.3A30 30 0 0 0 70.0 86.7z" fill-rule="evenodd" class="fillC nostroke s1"/>
<rect x="3" y="4" width="134" height="98" class="thin s1"/>
<circle cx="53" cy="62" r="30" class="s1"/>
<circle cx="87" cy="62" r="30" class="s1"/>
<text x="17" y="95" class="lbl s1" text-anchor="middle">A</text>
<text x="124" y="95" class="lbl s1" text-anchor="middle">B</text>
<text x="127" y="21" class="lbl s1" text-anchor="middle">U</text>
<text x="70" y="121" class="num b tC s1" text-anchor="middle">A \ B</text>
<rect x="143" y="4" width="134" height="98" class="fillW s2"/>
<path d="M210.0 86.7A30 30 0 1 1 210.0 37.3A30 30 0 0 1 210.0 86.7z" fill-rule="evenodd" class="fillA nostroke s2"/>
<rect x="143" y="4" width="134" height="98" class="thin s2"/>
<circle cx="193" cy="62" r="30" class="s2"/>
<circle cx="227" cy="62" r="30" class="s2"/>
<text x="157" y="95" class="lbl s2" text-anchor="middle">A</text>
<text x="264" y="95" class="lbl s2" text-anchor="middle">B</text>
<text x="267" y="21" class="lbl s2" text-anchor="middle">U</text>
<text x="210" y="121" class="num b s2" text-anchor="middle">A</text>
<rect x="283" y="4" width="134" height="98" class="fillW s3"/>
<path d="M283 4h134v98h-134zM350.0 37.3A30 30 0 0 0 350.0 86.7A30 30 0 1 0 350.0 37.3z" fill-rule="evenodd" class="fillB nostroke s3"/>
<rect x="283" y="4" width="134" height="98" class="thin s3"/>
<circle cx="333" cy="62" r="30" class="s3"/>
<circle cx="367" cy="62" r="30" class="s3"/>
<text x="297" y="95" class="lbl s3" text-anchor="middle">A</text>
<text x="404" y="95" class="lbl s3" text-anchor="middle">B</text>
<text x="407" y="21" class="lbl s3" text-anchor="middle">U</text>
<text x="350" y="121" class="num b s3" text-anchor="middle">B'</text>
<rect x="423" y="4" width="134" height="98" class="fillW s4"/>
<path d="M490.0 86.7A30 30 0 1 1 490.0 37.3A30 30 0 0 0 490.0 86.7z" fill-rule="evenodd" class="fillC nostroke s4"/>
<rect x="423" y="4" width="134" height="98" class="thin s4"/>
<circle cx="473" cy="62" r="30" class="s4"/>
<circle cx="507" cy="62" r="30" class="s4"/>
<text x="437" y="95" class="lbl s4" text-anchor="middle">A</text>
<text x="544" y="95" class="lbl s4" text-anchor="middle">B</text>
<text x="547" y="21" class="lbl s4" text-anchor="middle">U</text>
<text x="490" y="121" class="num b tC s4" text-anchor="middle">A ∩ B'</text>
</svg>
:::

#### প্রমাণ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. মনে করি, $x\in A\setminus B$ | $x$ যেকোনো উপাদান |
| ২. $x\in A$ এবং $x\notin B$ | অন্তর সেটের সংজ্ঞা |
| ৩. $x\in A$ এবং $x\in B'$ | পূরক সেটের সংজ্ঞা |
| ৪. $x\in A\cap B'$; $\ \therefore A\setminus B\subseteq A\cap B'$ | ছেদ ও উপসেটের সংজ্ঞা |
| ৫. আবার মনে করি, $x\in A\cap B'$ | উল্টো দিক |
| ৬. $x\in A$ এবং $x\in B'$, অর্থাৎ $x\in A$ এবং $x\notin B$ | ছেদ ও পূরকের সংজ্ঞা |
| ৭. $x\in A\setminus B$; $\ \therefore A\cap B'\subseteq A\setminus B$ | অন্তর ও উপসেটের সংজ্ঞা |
| ৮. সুতরাং $A\setminus B=A\cap B'$ | ধাপ ৪ ও ৭ থেকে **(প্রমাণিত)** |

::: tip
প্রশ্নে $\setminus$ চিহ্ন দেখলে প্রথমেই তাকে $\cap$ ও পূরকে বদলে নাও। তখন বণ্টনবিধি, সংযোগবিধি, ডি মরগ্যান — সব সূত্র ব্যবহার করা যায়, উপাদান ধরে লম্বা প্রমাণ লাগে না।
:::

::: example বাড়তি উদাহরণ: সূত্র দিয়ে প্রমাণ
প্রমাণ করো যে, $(A\setminus B)\setminus C=A\setminus(B\cup C)$।

::: sol
$$\begin{aligned}
(A\setminus B)\setminus C&=(A\cap B')\setminus C &&[\text{প্রতিজ্ঞা ২}]\\
&=(A\cap B')\cap C' &&[\text{প্রতিজ্ঞা ২}]\\
&=A\cap(B'\cap C') &&[\text{সংযোগবিধি}]\\
&=A\cap(B\cup C)' &&[\text{ডি মরগ্যান}]\\
&=A\setminus(B\cup C) &&[\text{প্রতিজ্ঞা ২}]
\end{aligned}$$
$\therefore(A\setminus B)\setminus C=A\setminus(B\cup C)$ (প্রমাণিত)
:::
:::

### প্রতিজ্ঞা ৩: কার্তেসীয় গুণজের বণ্টন

::: concept জোড়া বানানোর নিয়ম
$A$ = দুটি শার্ট, $B$ = শনিবারে পাওয়া যায় এমন প্যান্ট, $C$ = রবিবারে পাওয়া যায় এমন প্যান্ট। দুই দিনেই পাওয়া যায় এমন প্যান্টের সাথে শার্ট মেলালে যেসব জোড়া হয়, সেগুলো ঠিক সেই জোড়া যা দুই দিনেই বানানো যায়। জোড়ার প্রথম অংশ (শার্ট) সব সময় $A$ থেকে আসে, তাই শর্ত চলে কেবল দ্বিতীয় অংশের উপর।
:::

::: formula প্রতিজ্ঞা ৩
যেকোনো সেট $A,B,C$-এর জন্য
$$\begin{aligned}
&\text{(ক) } A\times(B\cap C)=(A\times B)\cap(A\times C)\\
&\text{(খ) } A\times(B\cup C)=(A\times B)\cup(A\times C)
\end{aligned}$$
:::

::: fig চিত্র: $A=\{1,2\}$, $B=\{3,4\}$, $C=\{4,5\}$; নীল বলয় $A\times B$, কমলা বলয় $A\times C$
<svg viewBox="0 0 400 238" width="420" class="anim">
<line x1="95" y1="214" x2="95" y2="14" class="grid"/>
<line x1="146" y1="214" x2="146" y2="14" class="grid"/>
<line x1="197" y1="214" x2="197" y2="14" class="grid"/>
<line x1="44" y1="180" x2="210" y2="180" class="grid"/>
<line x1="44" y1="146" x2="210" y2="146" class="grid"/>
<line x1="44" y1="112" x2="210" y2="112" class="grid"/>
<line x1="44" y1="78" x2="210" y2="78" class="grid"/>
<line x1="44" y1="44" x2="210" y2="44" class="grid"/>
<line x1="44" y1="214" x2="214" y2="214" class="axis arrow"/>
<line x1="44" y1="214" x2="44" y2="10" class="axis arrow"/>
<text x="222" y="219" class="lbl" text-anchor="start">x</text>
<text x="30" y="16" class="lbl" text-anchor="middle">y</text>
<text x="95" y="232" class="num" text-anchor="middle">1</text>
<text x="146" y="232" class="num" text-anchor="middle">2</text>
<text x="32" y="185" class="num" text-anchor="middle">1</text>
<text x="32" y="151" class="num" text-anchor="middle">2</text>
<text x="32" y="117" class="num" text-anchor="middle">3</text>
<text x="32" y="83" class="num" text-anchor="middle">4</text>
<text x="32" y="49" class="num" text-anchor="middle">5</text>
<text x="34" y="230" class="lbl" text-anchor="middle">O</text>
<circle cx="95" cy="112" r="3.5" class="dot s1"/>
<circle cx="95" cy="78" r="3.5" class="dot s1"/>
<circle cx="95" cy="44" r="3.5" class="dot s1"/>
<circle cx="146" cy="112" r="3.5" class="dot s1"/>
<circle cx="146" cy="78" r="3.5" class="dot s1"/>
<circle cx="146" cy="44" r="3.5" class="dot s1"/>
<circle cx="95" cy="112" r="8" class="sA thick s2"/>
<circle cx="95" cy="78" r="8" class="sA thick s2"/>
<circle cx="146" cy="112" r="8" class="sA thick s2"/>
<circle cx="146" cy="78" r="8" class="sA thick s2"/>
<circle cx="95" cy="78" r="13" class="sB thick s3"/>
<circle cx="95" cy="44" r="13" class="sB thick s3"/>
<circle cx="146" cy="78" r="13" class="sB thick s3"/>
<circle cx="146" cy="44" r="13" class="sB thick s3"/>
<circle cx="262" cy="50" r="8" class="sA thick s2"/>
<text x="284" y="55" class="num tA s2" text-anchor="start">A × B</text>
<circle cx="262" cy="90" r="13" class="sB thick s3"/>
<text x="284" y="95" class="num tB s3" text-anchor="start">A × C</text>
<circle cx="262" cy="134" r="8" class="sA thick s4"/>
<circle cx="262" cy="134" r="13" class="sB thick s4"/>
<circle cx="262" cy="134" r="3.5" class="dot s4"/>
<text x="284" y="132" class="bn s4" text-anchor="start">দুই বলয়ই আছে</text>
<text x="284" y="150" class="num tC b s4" text-anchor="start">A × (B ∩ C)</text>
<text x="250" y="184" class="bn s5" text-anchor="start">অন্তত একটি বলয় আছে</text>
<text x="284" y="203" class="num tC b s5" text-anchor="start">A × (B ∪ C)</text>
</svg>
:::

ছবিতে $B\cap C=\{4\}$, তাই $A\times(B\cap C)=\{(1,4),(2,4)\}$। ঠিক এই দুটি বিন্দুতেই দুই রঙের বলয় আছে। আর $A\times(B\cup C)$-এর ছয়টি বিন্দুর প্রতিটিতে অন্তত একটি বলয় আছে।

**(ক) এর প্রমাণ:** মনে করি, $(x,y)\in A\times(B\cap C)$। তাহলে,
$$\begin{aligned}
&x\in A\text{ এবং }y\in B\cap C\\
\Rightarrow\ &x\in A\text{ এবং }y\in B\text{ এবং }y\in C\\
\Rightarrow\ &(x\in A\text{ এবং }y\in B)\text{ এবং }(x\in A\text{ এবং }y\in C)\\
\Rightarrow\ &(x,y)\in A\times B\text{ এবং }(x,y)\in A\times C\\
\Rightarrow\ &(x,y)\in(A\times B)\cap(A\times C)
\end{aligned}$$
$\therefore A\times(B\cap C)\subseteq(A\times B)\cap(A\times C)$

আবার মনে করি, $(x,y)\in(A\times B)\cap(A\times C)$। তাহলে,
$$\begin{aligned}
&(x,y)\in A\times B\text{ এবং }(x,y)\in A\times C\\
\Rightarrow\ &(x\in A\text{ এবং }y\in B)\text{ এবং }(x\in A\text{ এবং }y\in C)\\
\Rightarrow\ &x\in A\text{ এবং }(y\in B\text{ এবং }y\in C)\\
\Rightarrow\ &x\in A\text{ এবং }y\in B\cap C\\
\Rightarrow\ &(x,y)\in A\times(B\cap C)
\end{aligned}$$
$\therefore(A\times B)\cap(A\times C)\subseteq A\times(B\cap C)$

সুতরাং $A\times(B\cap C)=(A\times B)\cap(A\times C)$ (প্রমাণিত)

**(খ) এর প্রমাণ** (পাঠ্যবইয়ে নিজে করতে বলা হয়েছে)**:** মনে করি, $(x,y)\in A\times(B\cup C)$। তাহলে,
$$\begin{aligned}
&x\in A\text{ এবং }y\in B\cup C\\
\Rightarrow\ &x\in A\text{ এবং }(y\in B\text{ অথবা }y\in C)\\
\Rightarrow\ &(x\in A\text{ এবং }y\in B)\text{ অথবা }(x\in A\text{ এবং }y\in C)\\
\Rightarrow\ &(x,y)\in A\times B\text{ অথবা }(x,y)\in A\times C\\
\Rightarrow\ &(x,y)\in(A\times B)\cup(A\times C)
\end{aligned}$$
$\therefore A\times(B\cup C)\subseteq(A\times B)\cup(A\times C)$

আবার মনে করি, $(x,y)\in(A\times B)\cup(A\times C)$। তাহলে,
$$\begin{aligned}
&(x,y)\in A\times B\text{ অথবা }(x,y)\in A\times C\\
\Rightarrow\ &(x\in A\text{ এবং }y\in B)\text{ অথবা }(x\in A\text{ এবং }y\in C)\\
\Rightarrow\ &x\in A\text{ এবং }(y\in B\text{ অথবা }y\in C)\\
\Rightarrow\ &x\in A\text{ এবং }y\in B\cup C\\
\Rightarrow\ &(x,y)\in A\times(B\cup C)
\end{aligned}$$
$\therefore(A\times B)\cup(A\times C)\subseteq A\times(B\cup C)$

সুতরাং $A\times(B\cup C)=(A\times B)\cup(A\times C)$ (প্রমাণিত)

::: warn
কার্তেসীয় গুণজের প্রমাণে $x$ নয়, একটি **ক্রমজোড়** $(x,y)$ ধরে শুরু করতে হয়, কারণ $A\times B$-এর উপাদানগুলো ক্রমজোড়।
:::
