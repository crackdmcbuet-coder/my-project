::: goals
- যোগফল ও বিয়োগফলের বর্গের সূত্র বলতে, প্রমাণ করতে ও কাজে লাগাতে পারবে।
- সূত্র ও অনুসিদ্ধান্ত ব্যবহার করে বীজগণিতীয় রাশির মান বের করতে পারবে।
- সূত্রের সাহায্যে রাশিকে উৎপাদকে বিশ্লেষণ করতে পারবে।
- গুণনীয়ক ও গুণিতক কী, তা উদাহরণ দিয়ে বোঝাতে পারবে।
- সর্বোচ্চ তিনটি বীজগণিতীয় রাশির (সাংখ্যিক সহগসহ) গ.সা.গু. ও ল.সা.গু. বের করতে পারবে।
:::

## ৫.১ বর্গের সূত্র: যোগফল ও বিয়োগফলের বর্গ

$105\times105$ কত? খাতায় গুণ করলে সময় লাগে। কিন্তু একটি ছোট সূত্র জানলে মনে মনেই বলা যায়: $11025$। এই অধ্যায়ে এমন চারটি সূত্র শিখবে, তারপর সেগুলো দিয়ে মান নির্ণয়, উৎপাদক, গ.সা.গু. ও ল.সা.গু. করবে। আগে পুরো পথটা এক নজরে দেখে নাও।

::: tree এক নজরে পুরো অধ্যায়
- **বীজগণিতীয় সূত্র ও প্রয়োগ**
  - **বর্গের সূত্র**
    - **যোগফল** — $(a+b)^2$
    - **বিয়োগফল** — $(a-b)^2$
    - **অনুসিদ্ধান্ত** — মান নির্ণয়, তিন পদের বর্গ
  - **গুণফলের সূত্র**
    - **বর্গের অন্তর** — $(a+b)(a-b)$
    - **দুই দ্বিপদী** — $(x+a)(x+b)$
  - **উৎপাদক**
    - **বণ্টনবিধি** — সাধারণ অংশ বের করা
    - **সূত্র দিয়ে** — সূত্র উল্টো দিকে চালানো
  - **গুণনীয়ক ও গুণিতক**
    - **গ.সা.গু.** — সবচেয়ে বড় সাধারণ গুণনীয়ক
    - **ল.সা.গু.** — সবচেয়ে ছোট সাধারণ গুণিতক
:::

### বীজগণিতীয় সূত্র কী

::: concept সূত্র মানে সব সংখ্যার জন্য একটাই নিয়ম
বর্গাকার ঘরের বাহু $3$ মিটার হলে ক্ষেত্রফল $3\times3=9$ বর্গমিটার; বাহু $5$ মিটার হলে $5\times5=25$ বর্গমিটার। প্রতিটি ঘরের জন্য আলাদা নিয়ম মনে রাখতে হয় না। বাহুকে $a$ ধরে এক লাইনে লেখা যায়: ক্ষেত্রফল $=a^2$। এখানে $a$-এর জায়গায় যেকোনো মাপ বসাও, নিয়মটি খাটবে।
:::

::: formula বীজগণিতীয় সূত্র
বীজগণিতের প্রতীক (অক্ষর, সংখ্যা ও চিহ্ন) দিয়ে লেখা যেকোনো সাধারণ নিয়ম বা সিদ্ধান্তকে **বীজগণিতীয় সূত্র**, সংক্ষেপে **সূত্র** বলে। কোনো সূত্র থেকে সহজে যে নতুন ফল পাওয়া যায়, তাকে **অনুসিদ্ধান্ত** বলে।
:::

### সূত্র ১: যোগফলের বর্গ

::: concept আগে ছোট সংখ্যা দিয়ে দেখি
$(3+2)^2=5^2=25$। অথচ $3^2+2^2=9+4=13$। বাকি $12$ গেল কোথায়? $5\times5$ ঘরের ছকটি $3$ ও $2$-এ ভাগ করলেই উত্তর মেলে: $3\times2=6$ ঘরের টুকরো আছে **দুটি**। তাই
$$(3+2)^2=3^2+2\times3\times2+2^2=9+12+4=25$$

::: fig চিত্র: $5\times5$ ছকে $(3+2)^2=9+6+6+4$
<svg viewBox="0 0 330 240" width="310" class="anim">
<rect x="60" y="30" width="36" height="36" class="fillA thin s1"/>
<rect x="96" y="30" width="36" height="36" class="fillA thin s1"/>
<rect x="132" y="30" width="36" height="36" class="fillA thin s1"/>
<rect x="60" y="66" width="36" height="36" class="fillA thin s1"/>
<rect x="96" y="66" width="36" height="36" class="fillA thin s1"/>
<rect x="132" y="66" width="36" height="36" class="fillA thin s1"/>
<rect x="60" y="102" width="36" height="36" class="fillA thin s1"/>
<rect x="96" y="102" width="36" height="36" class="fillA thin s1"/>
<rect x="132" y="102" width="36" height="36" class="fillA thin s1"/>
<rect x="168" y="30" width="36" height="36" class="fillB thin s2"/>
<rect x="204" y="30" width="36" height="36" class="fillB thin s2"/>
<rect x="168" y="66" width="36" height="36" class="fillB thin s2"/>
<rect x="204" y="66" width="36" height="36" class="fillB thin s2"/>
<rect x="168" y="102" width="36" height="36" class="fillB thin s2"/>
<rect x="204" y="102" width="36" height="36" class="fillB thin s2"/>
<rect x="60" y="138" width="36" height="36" class="fillB thin s2"/>
<rect x="96" y="138" width="36" height="36" class="fillB thin s2"/>
<rect x="132" y="138" width="36" height="36" class="fillB thin s2"/>
<rect x="60" y="174" width="36" height="36" class="fillB thin s2"/>
<rect x="96" y="174" width="36" height="36" class="fillB thin s2"/>
<rect x="132" y="174" width="36" height="36" class="fillB thin s2"/>
<rect x="168" y="138" width="36" height="36" class="fillC thin s3"/>
<rect x="204" y="138" width="36" height="36" class="fillC thin s3"/>
<rect x="168" y="174" width="36" height="36" class="fillC thin s3"/>
<rect x="204" y="174" width="36" height="36" class="fillC thin s3"/>
<rect x="60" y="30" width="180" height="180" class="thick"/>
<line x1="168" y1="30" x2="168" y2="210" class="thick"/><line x1="60" y1="138" x2="240" y2="138" class="thick"/>
<text x="114" y="22" class="num" text-anchor="middle">3</text>
<text x="204" y="22" class="num" text-anchor="middle">2</text>
<text x="46" y="89" class="num" text-anchor="middle">3</text>
<text x="46" y="179" class="num" text-anchor="middle">2</text>
<text x="255" y="60" class="num tA s1">3×3 = 9</text>
<text x="255" y="100" class="num tB s2">3×2 = 6</text>
<text x="255" y="125" class="num tB s2">2×3 = 6</text>
<text x="255" y="165" class="num tC s3">2×2 = 4</text>
<text x="255" y="200" class="bn b s4">মোট 25</text>
</svg>
:::
:::

::: formula সূত্র ১
$$(a+b)^2=a^2+2ab+b^2$$
**কথায়:** দুটি রাশির যোগফলের বর্গ $=$ ১ম রাশির বর্গ $+\;2\times$ ১ম রাশি $\times$ ২য় রাশি $+$ ২য় রাশির বর্গ।
:::

**প্রমাণ (গুণ করে):** কোনো রাশির বর্গ মানে রাশিটিকে সেই রাশি দিয়েই গুণ।
$$\begin{aligned}
(a+b)^2 &= (a+b)(a+b) \\
&= a(a+b)+b(a+b) \\
&= a^2+ab+ba+b^2 \\
&= a^2+ab+ab+b^2 \\
&= a^2+2ab+b^2
\end{aligned}$$
দ্বিতীয় লাইনে প্রথম রাশির প্রতিটি পদ দিয়ে দ্বিতীয় রাশিকে গুণ করা হয়েছে। চতুর্থ লাইনে $ba=ab$, কারণ $2\times3$ আর $3\times2$ সমান। **(প্রমাণিত)**

### সূত্র ১-এর জ্যামিতিক ব্যাখ্যা

ধরো, $ABCD$ একটি বর্গক্ষেত্র, যার প্রতিটি বাহু $a+b$। প্রতিটি বাহুকে $a$ ও $b$ অংশে ভাগ করে আড়াআড়ি ও লম্বালম্বি দুটি রেখা টানলে চারটি অংশ $P$, $Q$, $R$, $S$ পাওয়া যায়।

::: fig চিত্র: বর্গক্ষেত্র $ABCD$ ও তার চার অংশ $P, Q, R, S$ (ওয়েব সংস্করণে ধাপে ধাপে)
<svg viewBox="0 0 330 270" width="320" class="anim">
<rect x="65" y="35" width="120" height="120" class="fillA thin s4"/>
<rect x="185" y="35" width="80" height="120" class="fillB thin s5"/>
<rect x="65" y="155" width="120" height="80" class="fillB thin s6"/>
<rect x="185" y="155" width="80" height="80" class="fillC thin s7"/>
<rect x="65" y="35" width="200" height="200" pathLength="1" class="draw s1"/>
<line x1="185" y1="35" x2="185" y2="235" pathLength="1" class="draw s2"/>
<line x1="65" y1="155" x2="265" y2="155" pathLength="1" class="draw s3"/>
<text x="52" y="28" class="lbl s1" text-anchor="middle">A</text>
<text x="52" y="252" class="lbl s1" text-anchor="middle">B</text>
<text x="278" y="252" class="lbl s1" text-anchor="middle">C</text>
<text x="278" y="28" class="lbl s1" text-anchor="middle">D</text>
<text x="125" y="26" class="lbl s2" text-anchor="middle">a</text>
<text x="225" y="26" class="lbl s2" text-anchor="middle">b</text>
<text x="125" y="253" class="lbl s2" text-anchor="middle">a</text>
<text x="225" y="253" class="lbl s2" text-anchor="middle">b</text>
<text x="50" y="99" class="lbl s3" text-anchor="middle">a</text>
<text x="50" y="199" class="lbl s3" text-anchor="middle">b</text>
<text x="280" y="99" class="lbl s3" text-anchor="middle">a</text>
<text x="280" y="199" class="lbl s3" text-anchor="middle">b</text>
<text x="125" y="88" class="lbl s4" text-anchor="middle">P</text>
<text x="125" y="112" class="num tA b s4" text-anchor="middle">a²</text>
<text x="225" y="88" class="lbl s5" text-anchor="middle">Q</text>
<text x="225" y="112" class="num tB b s5" text-anchor="middle">ab</text>
<text x="125" y="190" class="lbl s6" text-anchor="middle">R</text>
<text x="125" y="214" class="num tB b s6" text-anchor="middle">ab</text>
<text x="225" y="190" class="lbl s7" text-anchor="middle">S</text>
<text x="225" y="214" class="num tC b s7" text-anchor="middle">b²</text>
</svg>
:::

| অংশ | আকৃতি | দৈর্ঘ্য $\times$ প্রস্থ | ক্ষেত্রফল |
|---|---|---|---|
| $P$ | বর্গক্ষেত্র | $a\times a$ | $a^2$ |
| $Q$ | আয়তক্ষেত্র | $a\times b$ | $ab$ |
| $R$ | আয়তক্ষেত্র | $a\times b$ | $ab$ |
| $S$ | বর্গক্ষেত্র | $b\times b$ | $b^2$ |

পুরো বর্গক্ষেত্রের ক্ষেত্রফল $=(\text{বাহু})^2=(a+b)^2$। আবার সেটি চার অংশের ক্ষেত্রফলের যোগফলও।
$$\begin{aligned}
\therefore (a+b)^2 &= P+Q+R+S \text{ এর ক্ষেত্রফল} \\
&= a^2+ab+ab+b^2 \\
&= a^2+2ab+b^2
\end{aligned}$$

::: warn মাঝের পদটি হারিয়ে ফেলো না
$(a+b)^2$ আর $a^2+b^2$ এক নয়। ছবিতে $a^2+b^2$ মানে শুধু $P$ ও $S$; তাতে $Q$ ও $R$ বাদ পড়ে যায়। যেমন $(3+2)^2=25$, কিন্তু $3^2+2^2=13$।
:::

### সূত্র ১-এর ব্যবহার

::: steps দ্বিপদী রাশির বর্গ করার ধাপ
1. **রাশি দুটি চেনো:** কোনটি $a$ (১ম রাশি), কোনটি $b$ (২য় রাশি) ঠিক করো।
2. **বন্ধনী দিয়ে বসাও:** সূত্রে $a$ ও $b$-এর জায়গায় পুরো রাশি বন্ধনীসহ লেখো।
3. **বর্গ করো:** সহগ ও অক্ষর দুটোরই বর্গ করো, যেমন $(3x)^2=9x^2$।
4. **মাঝের পদ গুণ করো:** $2\times$ ১ম রাশি $\times$ ২য় রাশি।
:::

::: example উদাহরণ ১
$(m+n)$ এর বর্গ নির্ণয় করো।

::: sol
এখানে ১ম রাশি $m$, ২য় রাশি $n$।
$$\begin{aligned}
(m+n)^2 &= (m)^2+2\times m\times n+(n)^2 \\
&= m^2+2mn+n^2
\end{aligned}$$
**উত্তর:** $m^2+2mn+n^2$
:::
:::

::: example উদাহরণ ২
$(3x+4)$ এর বর্গ নির্ণয় করো।

::: sol
এখানে ১ম রাশি $3x$, ২য় রাশি $4$।
$$\begin{aligned}
(3x+4)^2 &= (3x)^2+2\times 3x\times 4+(4)^2 \\
&= 9x^2+24x+16
\end{aligned}$$
**যাচাই:** $x=1$ বসালে বামপক্ষ $=7^2=49$, ডানপক্ষ $=9+24+16=49$। মিলে গেছে।

**উত্তর:** $9x^2+24x+16$
:::
:::

::: example উদাহরণ ৩
$(2x+3y)$ এর বর্গ নির্ণয় করো।

::: sol
এখানে ১ম রাশি $2x$, ২য় রাশি $3y$।
$$\begin{aligned}
(2x+3y)^2 &= (2x)^2+2\times 2x\times 3y+(3y)^2 \\
&= 4x^2+12xy+9y^2
\end{aligned}$$
**উত্তর:** $4x^2+12xy+9y^2$
:::
:::

::: warn সহগের বর্গ করতে ভুলো না
$(3x)^2=3x\times3x=9x^2$; এটি $3x^2$ নয়। বন্ধনী না দিলে এই ভুলটি বেশি হয়।
:::

::: example উদাহরণ ৪
বর্গের সূত্র ব্যবহার করে $105$ এর বর্গ নির্ণয় করো।

::: sol
$105$-কে এমন দুই ভাগ করি, যাদের বর্গ করা সহজ: $105=100+5$।
$$\begin{aligned}
(105)^2 &= (100+5)^2 \\
&= (100)^2+2\times100\times5+(5)^2 \\
&= 10000+1000+25 \\
&= 11025
\end{aligned}$$
**উত্তর:** $11025$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৭১)
সূত্রের সাহায্যে বর্গ নির্ণয় করো: (১) $x+2y$  (২) $3a+5b$  (৩) $5+2a$  (৪) $15$  (৫) $103$

::: sol
সবগুলোতে সূত্র ১ ব্যবহার করি।

**(১)** $x+2y$ এর বর্গ
$$\begin{aligned}
(x+2y)^2 &= (x)^2+2\times x\times 2y+(2y)^2 \\
&= x^2+4xy+4y^2
\end{aligned}$$
**(২)** $3a+5b$ এর বর্গ
$$\begin{aligned}
(3a+5b)^2 &= (3a)^2+2\times 3a\times 5b+(5b)^2 \\
&= 9a^2+30ab+25b^2
\end{aligned}$$
**(৩)** $5+2a$ এর বর্গ
$$\begin{aligned}
(5+2a)^2 &= (5)^2+2\times 5\times 2a+(2a)^2 \\
&= 25+20a+4a^2
\end{aligned}$$
**(৪)** $15$ এর বর্গ
$$\begin{aligned}
(15)^2 &= (10+5)^2 \\
&= (10)^2+2\times10\times5+(5)^2 \\
&= 100+100+25 \\
&= 225
\end{aligned}$$
**(৫)** $103$ এর বর্গ
$$\begin{aligned}
(103)^2 &= (100+3)^2 \\
&= (100)^2+2\times100\times3+(3)^2 \\
&= 10000+600+9 \\
&= 10609
\end{aligned}$$
**উত্তর:** (১) $x^2+4xy+4y^2$; (২) $9a^2+30ab+25b^2$; (৩) $25+20a+4a^2$; (৪) $225$; (৫) $10609$
:::
:::

### অনুসিদ্ধান্ত ১: যোগফল থেকে বর্গের সমষ্টি

::: concept পুরো বর্গ থেকে দুই টুকরো তুলে নাও
আগের ছবিতে পুরো বর্গক্ষেত্র $(a+b)^2$। সেখান থেকে $Q$ ও $R$ (প্রতিটি $ab$) সরিয়ে নিলে পড়ে থাকে $P$ ও $S$, অর্থাৎ $a^2+b^2$।

::: fig চিত্র: $(a+b)^2$ থেকে $2ab$ সরালে থাকে $a^2+b^2$
<svg viewBox="0 0 440 180" width="420" class="anim">
<rect x="20" y="20" width="84" height="84" class="fillA s1"/>
<rect x="104" y="20" width="56" height="84" class="fillB s1"/>
<rect x="20" y="104" width="84" height="56" class="fillB s1"/>
<rect x="104" y="104" width="56" height="56" class="fillC s1"/>
<text x="62" y="67" class="num tA b s1" text-anchor="middle">a²</text>
<text x="132" y="67" class="num tB b s1" text-anchor="middle">ab</text>
<text x="62" y="137" class="num tB b s1" text-anchor="middle">ab</text>
<text x="132" y="137" class="num tC b s1" text-anchor="middle">b²</text>
<line x1="180" y1="90" x2="260" y2="90" class="arrow s2"/>
<text x="218" y="80" class="num tB b s2" text-anchor="middle">− 2ab</text>
<rect x="364" y="20" width="56" height="84" class="dash thin s3"/>
<rect x="280" y="104" width="84" height="56" class="dash thin s3"/>
<rect x="280" y="20" width="84" height="84" class="fillA s3"/>
<rect x="364" y="104" width="56" height="56" class="fillC s3"/>
<text x="322" y="67" class="num tA b s3" text-anchor="middle">a²</text>
<text x="392" y="137" class="num tC b s3" text-anchor="middle">b²</text>
</svg>
:::
:::

::: formula অনুসিদ্ধান্ত ১
$$a^2+b^2=(a+b)^2-2ab$$
:::

**প্রমাণ:** সূত্র ১ থেকে শুরু করে উভয়পক্ষ থেকে $2ab$ বিয়োগ করি।
$$\begin{aligned}
(a+b)^2 &= a^2+2ab+b^2 \\
(a+b)^2-2ab &= a^2+2ab+b^2-2ab \\
(a+b)^2-2ab &= a^2+b^2
\end{aligned}$$
$\therefore a^2+b^2=(a+b)^2-2ab$ **(প্রমাণিত)**

**সংখ্যায় মিলিয়ে দেখো:** $a=3$, $b=2$ হলে $a^2+b^2=9+4=13$, আবার $(a+b)^2-2ab=25-12=13$।

::: tip কখন কাজে লাগে
$a$ ও $b$ আলাদা করে জানা নেই, কিন্তু $a+b$ ও $ab$ জানা আছে — তখন এই অনুসিদ্ধান্ত দিয়ে সরাসরি $a^2+b^2$ পাওয়া যায়।
:::
