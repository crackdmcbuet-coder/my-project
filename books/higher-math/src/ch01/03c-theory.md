### সেট প্রক্রিয়াসংক্রান্ত আরও কতিপয় প্রতিজ্ঞা

::: formula উপসেট নিয়ে সাতটি প্রতিজ্ঞা
| ক্রম | প্রতিজ্ঞা |
|:---|:---|
| (ক) | যেকোনো সেট $A$-এর জন্য $A\subseteq A$ |
| (খ) | যেকোনো সেট $A$-এর জন্য $\varnothing\subseteq A$ |
| (গ) | $A=B$ হবে যদি ও কেবল যদি $A\subseteq B$ এবং $B\subseteq A$ হয় |
| (ঘ) | $A\subseteq\varnothing$ হলে $A=\varnothing$ |
| (ঙ) | $A\subseteq B$ এবং $B\subseteq C$ হলে $A\subseteq C$ |
| (চ) | $A\cap B\subseteq A$ এবং $A\cap B\subseteq B$ |
| (ছ) | $A\subseteq A\cup B$ এবং $B\subseteq A\cup B$ |
:::

পাঠ্যবইয়ে কেবল (ঘ) ও (ছ) প্রমাণ করা আছে। এখানে সাতটিরই প্রমাণ দেওয়া হলো।

**(ক) $A\subseteq A$:** মনে করি, $x\in A$। তাহলে $x\in A$ অবশ্যই সত্য। অর্থাৎ $A$-এর প্রত্যেক উপাদান $A$-তে আছে। $\therefore A\subseteq A$ (প্রমাণিত)

**(খ) $\varnothing\subseteq A$:** ধরি, কথাটি মিথ্যা, অর্থাৎ $\varnothing\nsubseteq A$। তাহলে $\varnothing$-এ এমন অন্তত একটি উপাদান $x$ থাকতে হবে, যা $A$-তে নেই। কিন্তু $\varnothing$-এ কোনো উপাদানই নেই, তাই এমন $x$ পাওয়া অসম্ভব। অতএব ধরে নেওয়া কথাটি ভুল। $\therefore\varnothing\subseteq A$ (প্রমাণিত)

**(গ) $A=B$ হবে যদি ও কেবল যদি $A\subseteq B$ এবং $B\subseteq A$:**

- *প্রথম দিক:* ধরি $A=B$। তাহলে দুই সেটের উপাদান হুবহু এক। তাই $x\in A$ হলে $x\in B$, এবং $x\in B$ হলে $x\in A$। $\therefore A\subseteq B$ এবং $B\subseteq A$।
- *উল্টো দিক:* ধরি $A\subseteq B$ এবং $B\subseteq A$। প্রথমটি থেকে $A$-এর সব উপাদান $B$-তে আছে, দ্বিতীয়টি থেকে $B$-এর সব উপাদান $A$-তে আছে। তাই এমন কোনো উপাদান নেই যা কেবল একটিতে আছে। $\therefore A=B$ (প্রমাণিত)

**(ঘ) $A\subseteq\varnothing$ হলে $A=\varnothing$:** দেওয়া আছে $A\subseteq\varnothing$, আর (খ) থেকে $\varnothing\subseteq A$। এখন (গ) অনুসারে $A=\varnothing$ (প্রমাণিত)

**(ঙ) $A\subseteq B$ এবং $B\subseteq C$ হলে $A\subseteq C$:**
$$\begin{aligned}
x\in A&\Rightarrow x\in B &&[\because A\subseteq B]\\
&\Rightarrow x\in C &&[\because B\subseteq C]
\end{aligned}$$
$A$-এর যেকোনো উপাদান $C$-তে আছে। $\therefore A\subseteq C$ (প্রমাণিত)

::: fig চিত্র: ছোট বৃত্ত মাঝারির ভেতরে, মাঝারি বড়র ভেতরে; তাই ছোটটি বড়র ভেতরে
<svg viewBox="0 0 210 140" width="230" class="anim">
<rect x="4" y="4" width="202" height="130" class="fillW"/>
<path d="M164.0 70.0A56 56 0 0 1 52.0 70.0A56 56 0 0 1 164.0 70.0z" fill-rule="evenodd" class="fillB nostroke s3"/>
<path d="M131.0 70.0A35 35 0 0 1 61.0 70.0A35 35 0 0 1 131.0 70.0z" fill-rule="evenodd" class="fillA nostroke s2"/>
<path d="M106.0 70.0A18 18 0 0 1 70.0 70.0A18 18 0 0 1 106.0 70.0z" fill-rule="evenodd" class="fillC nostroke s1"/>
<rect x="4" y="4" width="202" height="130" class="thin"/>
<circle cx="88" cy="70" r="18" class="s1"/>
<circle cx="96" cy="70" r="35" class="s2"/>
<circle cx="108" cy="70" r="56" class="s3"/>
<text x="88" y="76" class="lbl s1" text-anchor="middle">A</text>
<text x="117" y="76" class="lbl s2" text-anchor="middle">B</text>
<text x="149" y="76" class="lbl s3" text-anchor="middle">C</text>
<text x="194" y="22" class="lbl" text-anchor="middle">U</text>
</svg>
:::

**(চ) $A\cap B\subseteq A$ এবং $A\cap B\subseteq B$:** মনে করি, $x\in A\cap B$। তাহলে $x\in A$ এবং $x\in B$। প্রথম কথাটি থেকে $A\cap B\subseteq A$, দ্বিতীয়টি থেকে $A\cap B\subseteq B$ (প্রমাণিত)

**(ছ) $A\subseteq A\cup B$ এবং $B\subseteq A\cup B$:** মনে করি, $x\in A$। তাহলে “$x\in A$ অথবা $x\in B$” কথাটি সত্য, কারণ প্রথম অংশটিই সত্য। তাই $x\in A\cup B$। $\therefore A\subseteq A\cup B$। একইভাবে $x\in B$ হলে $x\in A\cup B$। $\therefore B\subseteq A\cup B$ (প্রমাণিত)

::: tip
(চ) ও (ছ) একসাথে মনে রাখো: $A\cap B\subseteq A\subseteq A\cup B$। ছেদ নিলে সেট ছোট হয় (বা একই থাকে), সংযোগ নিলে বড় হয় (বা একই থাকে)।
:::

### পাঠ্যবইয়ের কাজ: পৃষ্ঠা ১০

::: warn চিহ্ন নিয়ে একটি জরুরি কথা
এই কাজে পাঠ্যবই $\subset$ চিহ্ন ছেপেছে। একে “প্রকৃত উপসেট” ধরলে কয়েকটি উক্তি সব সময় খাটে না। যেমন $A=B=\{1\}$ হলে $A\cap B=A$ সত্য, কিন্তু $A$ তখন $B$-এর প্রকৃত উপসেট নয়। তাই নিচের কাজে $\subset$ মানে **উপসেট** ধরা হয়েছে, অর্থাৎ $\subseteq$, যেখানে দুই সেট সমানও হতে পারে।
:::

::: task কাজ (ক) (পাঠ্যবই পৃষ্ঠা ১০)
দেখাও যে, $A\cap(B\cap C)=(A\cap B)\cap(A\cap C)$।

::: sol
ডানপক্ষ থেকে শুরু করি।
$$\begin{aligned}
(A\cap B)\cap(A\cap C)&=(B\cap A)\cap(A\cap C) &&[\text{বিনিময়বিধি}]\\
&=B\cap(A\cap A)\cap C &&[\text{সংযোগবিধি}]\\
&=B\cap A\cap C &&[\because A\cap A=A]\\
&=A\cap B\cap C &&[\text{বিনিময়বিধি}]\\
&=A\cap(B\cap C) &&[\text{সংযোগবিধি}]
\end{aligned}$$
$\therefore A\cap(B\cap C)=(A\cap B)\cap(A\cap C)$ (দেখানো হলো)
:::
:::

::: task কাজ (খ) (পাঠ্যবই পৃষ্ঠা ১০)
দেখাও যে, $A\subset B$ হবে যদি এবং কেবল যদি নিচের যেকোনো একটি শর্ত খাটে:

(১) $A\cap B=A$ &emsp; (২) $A\cup B=B$ &emsp; (৩) $B'\subset A'$ &emsp; (৪) $A\cap B'=\varnothing$ &emsp; (৫) $B\cup A'=U$

::: sol
“যদি এবং কেবল যদি” থাকলে প্রত্যেক শর্তের জন্য দুই দিকই দেখাতে হয়: $A\subseteq B$ থেকে শর্তটি, আবার শর্তটি থেকে $A\subseteq B$।

::: fig চিত্র: $A\subseteq B$ হলে $B'$ (কমলা) পুরোটাই $A'$ (নীল)-এর ভেতরে পড়ে
<svg viewBox="0 0 560 158" width="560" class="anim">
<rect x="3" y="4" width="180" height="126" class="fillW s1"/>
<path d="M115.0 76.0A22 22 0 0 1 71.0 76.0A22 22 0 0 1 115.0 76.0z" fill-rule="evenodd" class="fillC nostroke s1"/>
<rect x="3" y="4" width="180" height="126" class="thin s1"/>
<circle cx="93" cy="76" r="22" class="s1"/>
<circle cx="99" cy="72" r="46" class="s1"/>
<text x="93" y="82" class="lbl s1" text-anchor="middle">A</text>
<text x="153" y="44" class="lbl s1" text-anchor="middle">B</text>
<text x="171" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="93" y="149" class="num b s1" text-anchor="middle">A ⊆ B</text>
<rect x="190" y="4" width="180" height="126" class="fillW s2"/>
<path d="M190 4h180v126h-180zM240.0 72.0A46 46 0 0 0 332.0 72.0A46 46 0 0 0 240.0 72.0z" fill-rule="evenodd" class="fillB nostroke s2"/>
<rect x="190" y="4" width="180" height="126" class="thin s2"/>
<circle cx="280" cy="76" r="22" class="s2"/>
<circle cx="286" cy="72" r="46" class="s2"/>
<text x="280" y="82" class="lbl s2" text-anchor="middle">A</text>
<text x="340" y="44" class="lbl s2" text-anchor="middle">B</text>
<text x="358" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="280" y="149" class="num b s2" text-anchor="middle">B'</text>
<rect x="377" y="4" width="180" height="126" class="fillW s3"/>
<path d="M377 4h180v126h-180zM445.0 76.0A22 22 0 0 0 489.0 76.0A22 22 0 0 0 445.0 76.0z" fill-rule="evenodd" class="fillA nostroke s3"/>
<rect x="377" y="4" width="180" height="126" class="thin s3"/>
<circle cx="467" cy="76" r="22" class="s3"/>
<circle cx="473" cy="72" r="46" class="s3"/>
<text x="467" y="82" class="lbl s3" text-anchor="middle">A</text>
<text x="527" y="44" class="lbl s3" text-anchor="middle">B</text>
<text x="545" y="22" class="lbl s3" text-anchor="middle">U</text>
<text x="467" y="149" class="num b s3" text-anchor="middle">A'</text>
</svg>
:::

**(১) $A\subseteq B\iff A\cap B=A$**

- *প্রথম দিক:* ধরি $A\subseteq B$। $x\in A$ হলে $x\in B$-ও সত্য, তাই $x\in A\cap B$। $\therefore A\subseteq A\cap B$। আবার সব সময় $A\cap B\subseteq A$। $\therefore A\cap B=A$।
- *উল্টো দিক:* ধরি $A\cap B=A$। $x\in A$ হলে $x\in A\cap B$, তাই $x\in B$। $\therefore A\subseteq B$।

**(২) $A\subseteq B\iff A\cup B=B$**

- *প্রথম দিক:* ধরি $A\subseteq B$। $x\in A\cup B$ হলে $x\in A$ অথবা $x\in B$। $x\in A$ হলেও $x\in B$, কারণ $A\subseteq B$। তাই দুই ক্ষেত্রেই $x\in B$। $\therefore A\cup B\subseteq B$। আবার সব সময় $B\subseteq A\cup B$। $\therefore A\cup B=B$।
- *উল্টো দিক:* ধরি $A\cup B=B$। $x\in A$ হলে $x\in A\cup B$, অর্থাৎ $x\in B$। $\therefore A\subseteq B$।

**(৩) $A\subseteq B\iff B'\subseteq A'$**

- *প্রথম দিক:* ধরি $A\subseteq B$ এবং $x\in B'$, অর্থাৎ $x\notin B$। $x\in A$ হলে $x\in B$ হতো, যা সম্ভব নয়। তাই $x\notin A$, অর্থাৎ $x\in A'$। $\therefore B'\subseteq A'$।
- *উল্টো দিক:* ধরি $B'\subseteq A'$ এবং $x\in A$। $x\notin B$ হলে $x\in B'$, ফলে $x\in A'$, অর্থাৎ $x\notin A$ হতো — এটি $x\in A$-এর বিরোধী। তাই $x\in B$। $\therefore A\subseteq B$।

**(৪) $A\subseteq B\iff A\cap B'=\varnothing$**

- *প্রথম দিক:* ধরি $A\subseteq B$। $A\cap B'$-এ কোনো $x$ থাকলে $x\in A$ এবং $x\notin B$ হতো। কিন্তু $x\in A$ হলে $x\in B$। এই বিরোধ থেকে বোঝা যায়, এমন কোনো $x$ নেই। $\therefore A\cap B'=\varnothing$।
- *উল্টো দিক:* ধরি $A\cap B'=\varnothing$ এবং $x\in A$। $x\notin B$ হলে $x\in A\cap B'$ হতো, কিন্তু $A\cap B'$ ফাঁকা। তাই $x\in B$। $\therefore A\subseteq B$।

**(৫) $A\subseteq B\iff B\cup A'=U$**

- *প্রথম দিক:* ধরি $A\subseteq B$ এবং $x\in U$। হয় $x\in A$, নয়তো $x\in A'$। $x\in A$ হলে $x\in B$। তাই দুই ক্ষেত্রেই $x\in B\cup A'$। $\therefore U\subseteq B\cup A'$। আবার $B\cup A'\subseteq U$, কারণ সব সেটই $U$-এর উপসেট। $\therefore B\cup A'=U$।
- *উল্টো দিক:* ধরি $B\cup A'=U$ এবং $x\in A$। তাহলে $x\in U=B\cup A'$, অর্থাৎ $x\in B$ অথবা $x\in A'$। কিন্তু $x\in A$ বলে $x\notin A'$। তাই $x\in B$। $\therefore A\subseteq B$।

সুতরাং পাঁচটি শর্তের প্রতিটিই $A\subset B$-এর সমতুল্য। (দেখানো হলো)
:::
:::

::: cards $A\subseteq B$ কথাটির পাঁচটি ছদ্মবেশ
- **$A\cap B=A$**
  সাধারণ অংশ পুরো $A$
- **$A\cup B=B$**
  $A$ যোগ করেও $B$ বদলায় না
- **$B'\subseteq A'$**
  $B$-এর বাইরে মানে $A$-এরও বাইরে
- **$A\cap B'=\varnothing$**
  $A$-এর কেউ $B$-এর বাইরে নেই
- **$B\cup A'=U$**
  সবাই হয় $B$-তে, নয় $A$-এর বাইরে
:::

::: task কাজ (গ) (পাঠ্যবই পৃষ্ঠা ১০)
দেখাও যে,

(১) $A\setminus B\subset A\cup B$

(২) $A'\setminus B'=B\setminus A$

(৩) $A\setminus B\subset A$

(৪) $A\subset B$ হলে, $A\cup(B\setminus A)=B$

(৫) $A\cap B=\varnothing$ হলে, $A\subset B'$ এবং $A\cap B'=A$ এবং $A\cup B'=B'$

::: sol
**(১)** মনে করি, $x\in A\setminus B$। তাহলে $x\in A$ এবং $x\notin B$। $x\in A$ বলে $x\in A\cup B$। $\therefore A\setminus B\subset A\cup B$ (দেখানো হলো)

**(২)** আগে দেখে নিই, $(B')'=B$: $x\in(B')'$ মানে $x\notin B'$, আর তার মানে $x\in B$। এখন,
$$\begin{aligned}
A'\setminus B'&=A'\cap(B')' &&[\text{প্রতিজ্ঞা ২}]\\
&=A'\cap B &&[\because (B')'=B]\\
&=B\cap A' &&[\text{বিনিময়বিধি}]\\
&=B\setminus A &&[\text{প্রতিজ্ঞা ২}]
\end{aligned}$$

(দেখানো হলো)

**(৩)** মনে করি, $x\in A\setminus B$। তাহলে $x\in A$ এবং $x\notin B$; বিশেষ করে $x\in A$। $\therefore A\setminus B\subset A$ (দেখানো হলো)

**(৪)** দেওয়া আছে, $A\subset B$। তাই কাজ (খ)-এর (২) থেকে $A\cup B=B$। এখন,
$$\begin{aligned}
A\cup(B\setminus A)&=A\cup(B\cap A') &&[\text{প্রতিজ্ঞা ২}]\\
&=(A\cup B)\cap(A\cup A') &&[\text{বণ্টনবিধি}]\\
&=(A\cup B)\cap U &&[\because A\cup A'=U]\\
&=A\cup B &&[\because X\cap U=X]\\
&=B &&[\because A\subset B]
\end{aligned}$$

(দেখানো হলো)

**(৫)** দেওয়া আছে, $A\cap B=\varnothing$।

::: fig চিত্র: $A$ ও $B$ নিশ্ছেদ হলে পুরো $A$ (নীল) পড়ে $B'$-এর ভেতরে (নীল ও সবুজ মিলে $B'$)
<svg viewBox="0 0 400 152" width="440" class="anim">
<rect x="4" y="4" width="180" height="120" class="fillW s1"/>
<path d="M88.0 76.0A32 32 0 0 1 24.0 76.0A32 32 0 0 1 88.0 76.0z" fill-rule="evenodd" class="fillA nostroke s1"/>
<path d="M164.0 76.0A32 32 0 0 1 100.0 76.0A32 32 0 0 1 164.0 76.0z" fill-rule="evenodd" class="fillB nostroke s1"/>
<rect x="4" y="4" width="180" height="120" class="thin s1"/>
<circle cx="56" cy="76" r="32" class="s1"/>
<circle cx="132" cy="76" r="32" class="s1"/>
<text x="56" y="82" class="lbl s1" text-anchor="middle">A</text>
<text x="132" y="82" class="lbl s1" text-anchor="middle">B</text>
<text x="172" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="94" y="143" class="num b s1" text-anchor="middle">A ∩ B = ∅</text>
<rect x="214" y="4" width="180" height="120" class="fillW s2"/>
<path d="M214 4h180v120h-180zM234.0 76.0A32 32 0 0 0 298.0 76.0A32 32 0 0 0 234.0 76.0zM310.0 76.0A32 32 0 0 0 374.0 76.0A32 32 0 0 0 310.0 76.0z" fill-rule="evenodd" class="fillC nostroke s2"/>
<path d="M298.0 76.0A32 32 0 0 1 234.0 76.0A32 32 0 0 1 298.0 76.0z" fill-rule="evenodd" class="fillA nostroke s2"/>
<rect x="214" y="4" width="180" height="120" class="thin s2"/>
<circle cx="266" cy="76" r="32" class="s2"/>
<circle cx="342" cy="76" r="32" class="s2"/>
<text x="266" y="82" class="lbl s2" text-anchor="middle">A</text>
<text x="342" y="82" class="lbl s2" text-anchor="middle">B</text>
<text x="382" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="304" y="143" class="num b s2" text-anchor="middle">A ⊆ B'</text>
</svg>
:::

*$A\subset B'$:* মনে করি, $x\in A$। $x\in B$-ও সত্য হলে $x\in A\cap B$ হতো, কিন্তু $A\cap B$ ফাঁকা। তাই $x\notin B$, অর্থাৎ $x\in B'$। $\therefore A\subset B'$।

*$A\cap B'=A$:* কাজ (খ)-এর (১)-এ $B$-এর জায়গায় $B'$ বসাই। $A\subset B'$ বলে $A\cap B'=A$।

*$A\cup B'=B'$:* কাজ (খ)-এর (২)-এ $B$-এর জায়গায় $B'$ বসাই। $A\subset B'$ বলে $A\cup B'=B'$। (দেখানো হলো)
:::
:::

::: task কাজ (ঘ) (পাঠ্যবই পৃষ্ঠা ১০)
দেখাও যে,

(১) $(A\cap B)'=A'\cup B'$

(২) $(A\cup B\cup C)'=A'\cap B'\cap C'$

(৩) $(A\cap B\cap C)'=A'\cup B'\cup C'$

::: sol
**(১)** উপাদান ধরে এর প্রমাণ প্রতিজ্ঞা ১ (খ)-তে দেওয়া হয়েছে। এখানে প্রতিজ্ঞা ১ (ক) ব্যবহার করে আরেকটি ছোট প্রমাণ দেখো। (ক)-তে $A$ ও $B$-এর জায়গায় $A'$ ও $B'$ বসিয়ে পাই,
$$\begin{aligned}
(A'\cup B')'&=(A')'\cap(B')' &&[\text{প্রতিজ্ঞা ১ (ক)}]\\
&=A\cap B &&[\because (A')'=A,\ (B')'=B]
\end{aligned}$$
দুই পাশের পূরক নিলে, $\big((A'\cup B')'\big)'=(A\cap B)'$, অর্থাৎ $A'\cup B'=(A\cap B)'$। (দেখানো হলো)

**(২)** $A\cup B$-কে একটি সেট ধরে ডি মরগ্যানের সূত্র দুবার লাগাই।
$$\begin{aligned}
(A\cup B\cup C)'&=\big((A\cup B)\cup C\big)' &&[\text{সংযোগবিধি}]\\
&=(A\cup B)'\cap C' &&[\text{প্রতিজ্ঞা ১ (ক)}]\\
&=(A'\cap B')\cap C' &&[\text{প্রতিজ্ঞা ১ (ক)}]\\
&=A'\cap B'\cap C'
\end{aligned}$$

(দেখানো হলো)

**(৩)** একইভাবে $A\cap B$-কে একটি সেট ধরি।
$$\begin{aligned}
(A\cap B\cap C)'&=\big((A\cap B)\cap C\big)' &&[\text{সংযোগবিধি}]\\
&=(A\cap B)'\cup C' &&[\text{প্রতিজ্ঞা ১ (খ)}]\\
&=(A'\cup B')\cup C' &&[\text{প্রতিজ্ঞা ১ (খ)}]\\
&=A'\cup B'\cup C'
\end{aligned}$$

(দেখানো হলো)

::: fig চিত্র: বামে (২) — তিনটিরই বাইরের অংশ; ডানে (৩) — মাঝের সাধারণ অংশটুকু ছাড়া সব
<svg viewBox="0 0 400 190" width="440" class="anim">
<rect x="4" y="4" width="180" height="156" class="fillW s1"/>
<path d="M4 4h180v156h-180zM54.1 72.2A40 40 0 1 0 94.0 141.4A40 40 0 1 0 133.9 72.2A40 40 0 1 0 54.1 72.2z" fill-rule="evenodd" class="fillA nostroke s1"/>
<rect x="4" y="4" width="180" height="156" class="thin s1"/>
<circle cx="72" cy="108" r="40" class="s1"/>
<circle cx="116" cy="108" r="40" class="s1"/>
<circle cx="94" cy="70" r="40" class="s1"/>
<text x="31" y="146" class="lbl s1" text-anchor="middle">A</text>
<text x="157" y="146" class="lbl s1" text-anchor="middle">B</text>
<text x="50" y="40" class="lbl s1" text-anchor="middle">C</text>
<text x="171" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="94" y="179" class="num b s1" text-anchor="middle">(A ∪ B ∪ C)'</text>
<rect x="214" y="4" width="180" height="156" class="fillW s2"/>
<path d="M214 4h180v156h-180zM321.9 105.8A40 40 0 0 0 304.0 74.6A40 40 0 0 0 286.1 105.8A40 40 0 0 0 321.9 105.8z" fill-rule="evenodd" class="fillB nostroke s2"/>
<rect x="214" y="4" width="180" height="156" class="thin s2"/>
<circle cx="282" cy="108" r="40" class="s2"/>
<circle cx="326" cy="108" r="40" class="s2"/>
<circle cx="304" cy="70" r="40" class="s2"/>
<text x="241" y="146" class="lbl s2" text-anchor="middle">A</text>
<text x="367" y="146" class="lbl s2" text-anchor="middle">B</text>
<text x="260" y="40" class="lbl s2" text-anchor="middle">C</text>
<text x="381" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="304" y="179" class="num b s2" text-anchor="middle">(A ∩ B ∩ C)'</text>
</svg>
:::
:::
:::

::: tip
সেটের সংখ্যা যত বাড়ুক, ডি মরগ্যানের নিয়ম একই থাকে: প্রতিটি সেটের উপর আলাদা করে পূরক বসাও আর সব চিহ্ন উল্টে দাও।
:::
