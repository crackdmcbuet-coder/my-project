## ১.৪ সমতুল সেট, সান্ত ও অনন্ত সেট

দুটি সেটের “আকার” সমান কি না, তা কি না গুনেও বলা যায়? যায় — উপাদানগুলো জোড়ায় জোড়ায় মিলিয়ে। এই একটি ধারণা থেকেই সমতুল সেট, সান্ত-অনন্ত সেট এবং $n(A\cup B)$ এর সূত্র বেরিয়ে আসে।

### এক-এক মিল (One-One Correspondence)

::: concept না গুনে সমান বোঝা
ক্লাসে প্রতি চেয়ারে ঠিক একজন বসেছে, কেউ দাঁড়িয়ে নেই, কোনো চেয়ারও খালি নেই। তাহলে একবারও না গুনে তুমি বলতে পারো, ছাত্র আর চেয়ারের সংখ্যা সমান। প্রতি ছাত্রের একটিই চেয়ার, প্রতি চেয়ারের একজনই ছাত্র — এটাই **এক-এক মিল**।

একইভাবে ধরো $a,b,c$ তিনজন লোক এবং তাদের বয়স যথাক্রমে $30,40,50$ বছর। লোকের সেট $A=\{a,b,c\}$ আর বয়সের সেট $B=\{30,40,50\}$। প্রত্যেক লোকের একটিই বয়স, আবার এখানে প্রতিটি বয়স একজনেরই। তাই $A$ ও $B$ এর মধ্যে এক-এক মিল আছে।
:::

::: fig চিত্র: লোক ও তাদের বয়সের এক-এক মিল
<svg viewBox="0 0 360 128" width="360" class="anim">
<ellipse cx="95" cy="64" rx="46" ry="56" class="fillA sA"/>
<ellipse cx="265" cy="64" rx="46" ry="56" class="fillC sC"/>
<text x="33" y="69" class="lbl tA" text-anchor="middle">A</text>
<text x="327" y="69" class="lbl tC" text-anchor="middle">B</text>
<text x="95" y="43" class="lbl" text-anchor="middle">a</text>
<text x="265" y="43" class="num" text-anchor="middle">30</text>
<line x1="115" y1="38" x2="245" y2="38" class="arrow2 s1"/>
<text x="95" y="69" class="lbl" text-anchor="middle">b</text>
<text x="265" y="69" class="num" text-anchor="middle">40</text>
<line x1="115" y1="64" x2="245" y2="64" class="arrow2 s2"/>
<text x="95" y="95" class="lbl" text-anchor="middle">c</text>
<text x="265" y="95" class="num" text-anchor="middle">50</text>
<line x1="115" y1="90" x2="245" y2="90" class="arrow2 s3"/>
</svg>
:::

::: formula সংজ্ঞা ১: এক-এক মিল
$A$ সেটের **প্রতিটি** উপাদানের সাথে $B$ সেটের **একটি ও কেবল একটি** উপাদানের এবং $B$ সেটের **প্রতিটি** উপাদানের সাথে $A$ সেটের **একটি ও কেবল একটি** উপাদানের মিল করা গেলে, ঐ মিলকে $A$ ও $B$ এর মধ্যে **এক-এক মিল** বলে।

- সেট দুটির মিল লেখা হয়: $A\leftrightarrow B$
- $A$ এর সদস্য $x$ এর সাথে $B$ এর সদস্য $y$ এর মিল লেখা হয়: $x\leftrightarrow y$
:::

উপরের উদাহরণে $a\leftrightarrow 30,\ b\leftrightarrow 40,\ c\leftrightarrow 50$। শর্তটি **দুই দিক থেকেই** খাটতে হবে। এক দিক ভাঙলেই মিলটি আর এক-এক থাকে না:

::: fig চিত্র: দুটি মিল, যেগুলো এক-এক নয়
<svg viewBox="0 0 500 162" width="500" class="anim">
<ellipse cx="45" cy="70" rx="30" ry="56" class="fillA sA"/>
<ellipse cx="175" cy="70" rx="30" ry="56" class="fillC sC"/>
<text x="41" y="43" class="lbl" text-anchor="middle">a</text>
<text x="41" y="75" class="lbl" text-anchor="middle">b</text>
<text x="41" y="107" class="lbl" text-anchor="middle">c</text>
<text x="179" y="59" class="num" text-anchor="middle">1</text>
<text x="179" y="91" class="num" text-anchor="middle">2</text>
<line x1="55" y1="38" x2="165" y2="54" class="arrow2 s1"/>
<line x1="55" y1="70" x2="165" y2="86" class="arrow2 s2"/>
<line x1="55" y1="102" x2="165" y2="86" class="arrow2 s3"/>
<circle cx="179" cy="86" r="13" class="hl s4"/>
<text x="110" y="150" class="bn s4" text-anchor="middle">2 এর সঙ্গী দুজন: b ও c</text>
<ellipse cx="315" cy="70" rx="30" ry="56" class="fillA sA"/>
<ellipse cx="445" cy="70" rx="30" ry="56" class="fillC sC"/>
<text x="311" y="59" class="lbl" text-anchor="middle">a</text>
<text x="311" y="91" class="lbl" text-anchor="middle">b</text>
<text x="449" y="43" class="num" text-anchor="middle">1</text>
<text x="449" y="75" class="num" text-anchor="middle">2</text>
<text x="449" y="107" class="num" text-anchor="middle">3</text>
<line x1="325" y1="54" x2="435" y2="38" class="arrow2 s5"/>
<line x1="325" y1="86" x2="435" y2="70" class="arrow2 s6"/>
<circle cx="449" cy="102" r="13" class="hl s7"/>
<text x="380" y="150" class="bn s7" text-anchor="middle">3 এর কোনো সঙ্গী নেই</text>
</svg>
:::

### সমতুল সেট (Equivalent Set)

::: formula সংজ্ঞা ২: সমতুল সেট
$A$ ও $B$ সেটের মধ্যে অন্তত একটি এক-এক মিল $A\leftrightarrow B$ দেখানো গেলে সেট দুটিকে **সমতুল** বলে। লেখা হয় $A\sim B$।

যেকোনো সেট $A,B,C$ এর জন্য:

- (ক) $A\sim A$
- (খ) $A\sim B$ হলে $B\sim A$
- (গ) $A\sim B$ এবং $B\sim C$ হলে $A\sim C$
:::

::: fig চিত্র: $A=\{1,2,3\}$ ও $B=\{a,b,c\}$ সমতুল, কারণ $1\leftrightarrow a,\ 2\leftrightarrow b,\ 3\leftrightarrow c$
<svg viewBox="0 0 360 128" width="360" class="anim">
<ellipse cx="95" cy="64" rx="46" ry="56" class="fillA sA"/>
<ellipse cx="265" cy="64" rx="46" ry="56" class="fillC sC"/>
<text x="33" y="69" class="lbl tA" text-anchor="middle">A</text>
<text x="327" y="69" class="lbl tC" text-anchor="middle">B</text>
<text x="95" y="43" class="num" text-anchor="middle">1</text>
<text x="265" y="43" class="lbl" text-anchor="middle">a</text>
<line x1="115" y1="38" x2="245" y2="38" class="arrow2 s1"/>
<text x="95" y="69" class="num" text-anchor="middle">2</text>
<text x="265" y="69" class="lbl" text-anchor="middle">b</text>
<line x1="115" y1="64" x2="245" y2="64" class="arrow2 s2"/>
<text x="95" y="95" class="num" text-anchor="middle">3</text>
<text x="265" y="95" class="lbl" text-anchor="middle">c</text>
<line x1="115" y1="90" x2="245" y2="90" class="arrow2 s3"/>
</svg>
:::

ধর্ম (খ) কেন সত্য? এক-এক মিলের তীর দুই মুখো। $x\leftrightarrow y$ কে উল্টো দিক থেকে $y\leftrightarrow x$ পড়লেই $B$ থেকে $A$ তে এক-এক মিল পাওয়া যায়। (ক) ও (গ) একটু পরেই প্রতিজ্ঞা ৪ ও ৫ হিসেবে প্রমাণ করা হয়েছে।

::: compare সমান সেট বনাম সমতুল সেট
| বৈশিষ্ট্য | সমান সেট $A=B$ | সমতুল সেট $A\sim B$ |
|---|---|---|
| কী মিলতে হয় | উপাদানগুলো হুবহু এক | শুধু এক-এক মিল থাকলেই চলে |
| উদাহরণ | $\{1,2,3\}=\{3,1,2\}$ | $\{1,2,3\}\sim\{a,b,c\}$ |
| সম্পর্ক | সমান হলে অবশ্যই সমতুল | সমতুল হলেও সমান না হতে পারে |
:::

::: steps দুটি সেট সমতুল দেখানোর উপায়
1. **কয়েকটি জোড়া লেখো:** প্রথম উপাদানের সাথে প্রথম, দ্বিতীয়র সাথে দ্বিতীয় — এভাবে সাজাও।
2. **নিয়ম ধরো:** $k$-তম উপাদানটি $k$ দিয়ে প্রকাশ করো, যেমন $k\leftrightarrow 2k-1$।
3. **দুই দিক যাচাই করো:** ভিন্ন $k$ এর জন্য ভিন্ন সঙ্গী আসে, আর অন্য সেটের কোনো উপাদান বাদ পড়ে না।
4. **সিদ্ধান্ত লেখো:** এক-এক মিল আছে, সুতরাং $A\sim B$।
:::

::: example উদাহরণ ১৩
$n$ একটি স্বাভাবিক সংখ্যা। দেখাও যে, $A=\{1,2,3,\ldots,n\}$ এবং $B=\{1,3,5,\ldots,2n-1\}$ সমতুল।

::: sol
$B$ এর উপাদানগুলো পরপর বিজোড় সংখ্যা: $1=2\cdot1-1,\ 3=2\cdot2-1,\ 5=2\cdot3-1,\ldots$। অর্থাৎ $B$ এর $k$-তম উপাদান $2k-1$। তাই $A$ এর $k$ এর সাথে $B$ এর $2k-1$ মেলাই।

::: fig চিত্র: $k\leftrightarrow 2k-1$ নিয়মে $A\leftrightarrow B$
<svg viewBox="0 0 360 180" width="360" class="anim">
<ellipse cx="95" cy="90" rx="46" ry="82" class="fillA sA"/>
<ellipse cx="265" cy="90" rx="46" ry="82" class="fillC sC"/>
<text x="33" y="95" class="lbl tA" text-anchor="middle">A</text>
<text x="327" y="95" class="lbl tC" text-anchor="middle">B</text>
<text x="95" y="43" class="num" text-anchor="middle">1</text>
<text x="265" y="43" class="num" text-anchor="middle">1</text>
<line x1="115" y1="38" x2="245" y2="38" class="arrow2 s1"/>
<text x="95" y="69" class="num" text-anchor="middle">2</text>
<text x="265" y="69" class="num" text-anchor="middle">3</text>
<line x1="115" y1="64" x2="245" y2="64" class="arrow2 s2"/>
<text x="95" y="95" class="num" text-anchor="middle">3</text>
<text x="265" y="95" class="num" text-anchor="middle">5</text>
<line x1="115" y1="90" x2="245" y2="90" class="arrow2 s3"/>
<text x="95" y="121" class="num" text-anchor="middle">⋯</text>
<text x="265" y="121" class="num" text-anchor="middle">⋯</text>
<line x1="115" y1="116" x2="245" y2="116" class="arrow2 s4"/>
<text x="95" y="147" class="lbl" text-anchor="middle">n</text>
<text x="265" y="147" class="lbl" text-anchor="middle">2n−1</text>
<line x1="115" y1="142" x2="239" y2="142" class="arrow2 s5"/>
</svg>
:::

**যাচাই:**

- $A$ এর প্রতিটি $k$ এর জন্য $2k-1$ একটিই সংখ্যা এবং তা $B$ তে আছে।
- দুটি ভিন্ন $k$ এর সঙ্গী এক হতে পারে না, কারণ $2k-1=2m-1$ হলে $k=m$।
- $B$ এর প্রতিটি উপাদান $2k-1$ আকারের ($1\le k\le n$), তাই কেউ বাদ পড়ে না।

$\therefore$ $A\leftrightarrow B:\ k\leftrightarrow 2k-1,\ k\in A$ একটি এক-এক মিল। সুতরাং $A\sim B$। **(দেখানো হলো)**
:::
:::

::: example উদাহরণ ১৪
দেখাও যে, স্বাভাবিক সংখ্যার সেট $N$ এবং জোড় সংখ্যার সেট $A=\{2,4,6,\ldots,2n,\ldots\}$ সমতুল।

::: sol
প্রতিটি স্বাভাবিক সংখ্যা $n$ এর সাথে তার দ্বিগুণ $2n$ মেলাই।

::: fig চিত্র: $n\leftrightarrow 2n$ নিয়মে $N\leftrightarrow A$
<svg viewBox="0 0 360 206" width="360" class="anim">
<ellipse cx="95" cy="103" rx="46" ry="95" class="fillA sA"/>
<ellipse cx="265" cy="103" rx="46" ry="95" class="fillC sC"/>
<text x="33" y="108" class="lbl tA" text-anchor="middle">N</text>
<text x="327" y="108" class="lbl tC" text-anchor="middle">A</text>
<text x="95" y="43" class="num" text-anchor="middle">1</text>
<text x="265" y="43" class="num" text-anchor="middle">2</text>
<line x1="115" y1="38" x2="245" y2="38" class="arrow2 s1"/>
<text x="95" y="69" class="num" text-anchor="middle">2</text>
<text x="265" y="69" class="num" text-anchor="middle">4</text>
<line x1="115" y1="64" x2="245" y2="64" class="arrow2 s2"/>
<text x="95" y="95" class="num" text-anchor="middle">3</text>
<text x="265" y="95" class="num" text-anchor="middle">6</text>
<line x1="115" y1="90" x2="245" y2="90" class="arrow2 s3"/>
<text x="95" y="121" class="num" text-anchor="middle">⋯</text>
<text x="265" y="121" class="num" text-anchor="middle">⋯</text>
<line x1="115" y1="116" x2="245" y2="116" class="arrow2 s4"/>
<text x="95" y="147" class="lbl" text-anchor="middle">n</text>
<text x="265" y="147" class="lbl" text-anchor="middle">2n</text>
<line x1="115" y1="142" x2="245" y2="142" class="arrow2 s5"/>
<text x="95" y="173" class="num" text-anchor="middle">⋯</text>
<text x="265" y="173" class="num" text-anchor="middle">⋯</text>
<line x1="115" y1="168" x2="245" y2="168" class="arrow2 s6"/>
</svg>
:::

**যাচাই:**

- প্রতিটি $n\in N$ এর জন্য $2n$ একটিই জোড় সংখ্যা, তাই $2n\in A$।
- $2n=2m$ হলে $n=m$; অর্থাৎ ভিন্ন সংখ্যার সঙ্গী ভিন্ন।
- যেকোনো জোড় সংখ্যা $y\in A$ এর সঙ্গী $\dfrac{y}{2}\in N$; কেউ বাদ পড়ে না।

$\therefore$ $N\leftrightarrow A:\ n\leftrightarrow 2n,\ n\in N$ একটি এক-এক মিল। সুতরাং $N\sim A$। **(দেখানো হলো)**
:::
:::

::: warn “অর্ধেক” ভেবে ভুল কোরো না
জোড় সংখ্যাগুলো $N$ এর একটি অংশ মাত্র, তাই মনে হতে পারে সেটটি $N$ এর “অর্ধেক”, সমতুল হবে না। কিন্তু যে সেটের সদস্যের শেষ নেই, সেখানে এই ধারণা খাটে না। একটি এক-এক মিল পাওয়া গেছে, সেটাই সমতুল হওয়ার জন্য যথেষ্ট।
:::

**ফাঁকা সেট:** $\varnothing$ তে মেলানোর মতো কোনো উপাদানই নেই। তাই একে নিজের সমতুল **ধরে নেওয়া হয়**: $\varnothing\sim\varnothing$।

### প্রতিজ্ঞা ৪ ও ৫

::: formula প্রতিজ্ঞা ৪
প্রত্যেক সেট নিজের সমতুল: $A\sim A$।
:::

::: fig চিত্র: প্রত্যেকে নিজের সাথেই মেলে, $x\leftrightarrow x$
<svg viewBox="0 0 360 128" width="360" class="anim">
<ellipse cx="95" cy="64" rx="46" ry="56" class="fillA sA"/>
<ellipse cx="265" cy="64" rx="46" ry="56" class="fillC sC"/>
<text x="33" y="69" class="lbl tA" text-anchor="middle">A</text>
<text x="327" y="69" class="lbl tC" text-anchor="middle">A</text>
<text x="95" y="43" class="lbl" text-anchor="middle">a</text>
<text x="265" y="43" class="lbl" text-anchor="middle">a</text>
<line x1="115" y1="38" x2="245" y2="38" class="arrow2 s1"/>
<text x="95" y="69" class="lbl" text-anchor="middle">b</text>
<text x="265" y="69" class="lbl" text-anchor="middle">b</text>
<line x1="115" y1="64" x2="245" y2="64" class="arrow2 s2"/>
<text x="95" y="95" class="lbl" text-anchor="middle">c</text>
<text x="265" y="95" class="lbl" text-anchor="middle">c</text>
<line x1="115" y1="90" x2="245" y2="90" class="arrow2 s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $A$ যেকোনো সেট। প্রমাণ করতে হবে, $A\sim A$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $A=\varnothing$ হলে $A\sim A$ | $\varnothing\sim\varnothing$ ধরা হয় |
| ২. $A\neq\varnothing$ হলে প্রতিটি $x\in A$ কে $x$ এর সাথেই মেলাই: $A\leftrightarrow A:\ x\leftrightarrow x$ | এমন মিল সবসময় সম্ভব |
| ৩. মিলটি এক-এক | প্রত্যেকের সঙ্গী সে নিজে; তাই সঙ্গী একটিই এবং কেউ বাদ পড়ে না |
| ৪. $\therefore A\sim A$ | সংজ্ঞা ২ **(প্রমাণিত)** |

::: formula প্রতিজ্ঞা ৫
$A\sim B$ এবং $B\sim C$ হলে $A\sim C$।
:::

::: concept মাঝের জনকে ধরে মেলানো
প্রতি ছাত্রের একটি চেয়ার, আবার প্রতি চেয়ারের একটি টেবিল। তাহলে চেয়ারের মাধ্যমে প্রতি ছাত্রের একটি টেবিলও ঠিক হয়ে যায়। $B$ এখানে সেই মাঝের চেয়ার।
:::

::: fig চিত্র: $x\leftrightarrow y$ ও $y\leftrightarrow z$ জুড়ে $x\leftrightarrow z$
<svg viewBox="0 0 460 214" width="460" class="anim">
<ellipse cx="70" cy="88" rx="38" ry="58" class="fillA sA"/>
<text x="70" y="22" class="lbl b" text-anchor="middle">A</text>
<ellipse cx="230" cy="88" rx="38" ry="58" class="fillB sB"/>
<text x="230" y="22" class="lbl b" text-anchor="middle">B</text>
<ellipse cx="390" cy="88" rx="38" ry="58" class="fillC sC"/>
<text x="390" y="22" class="lbl b" text-anchor="middle">C</text>
<text x="70" y="61" class="num" text-anchor="middle">•</text>
<text x="230" y="61" class="num" text-anchor="middle">•</text>
<text x="390" y="61" class="num" text-anchor="middle">•</text>
<line x1="88" y1="56" x2="212" y2="56" class="arrow2 sA s1"/>
<line x1="248" y1="56" x2="372" y2="56" class="arrow2 sC s2"/>
<text x="70" y="93" class="lbl b" text-anchor="middle">x</text>
<text x="230" y="93" class="lbl b" text-anchor="middle">y</text>
<text x="390" y="93" class="lbl b" text-anchor="middle">z</text>
<line x1="88" y1="88" x2="212" y2="88" class="arrow2 sA s1"/>
<line x1="248" y1="88" x2="372" y2="88" class="arrow2 sC s2"/>
<text x="70" y="125" class="num" text-anchor="middle">•</text>
<text x="230" y="125" class="num" text-anchor="middle">•</text>
<text x="390" y="125" class="num" text-anchor="middle">•</text>
<line x1="88" y1="120" x2="212" y2="120" class="arrow2 sA s1"/>
<line x1="248" y1="120" x2="372" y2="120" class="arrow2 sC s2"/>
<path d="M70 150 C 90 196, 370 196, 390 150" class="hl arrow2 s3"/>
<text x="230" y="206" class="lbl tB s3" text-anchor="middle">x ↔ z</text>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $A\sim B$ ও $B\sim C$। প্রমাণ করতে হবে, $A\sim C$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. প্রতিটি $x\in A$ এর জন্য $B$ তে একটি অনন্য $y$ আছে, $x\leftrightarrow y$ | $A\sim B$ |
| ২. ঐ $y$ এর জন্য $C$ তে একটি অনন্য $z$ আছে, $y\leftrightarrow z$ | $B\sim C$ |
| ৩. তাই $x$ এর সাথে $z$ মেলালে প্রতিটি $x\in A$ একটি অনন্য $z\in C$ পায় | ধাপ ১ ও ২ |
| ৪. উল্টো দিকে, প্রতিটি $z\in C$ একটি অনন্য $y\in B$ এবং সেই $y$ একটি অনন্য $x\in A$ পায় | এক-এক মিল দুই দিকেই খাটে |
| ৫. $\therefore x\leftrightarrow z$ একটি এক-এক মিল, অর্থাৎ $A\sim C$ | সংজ্ঞা ১ ও ২ **(প্রমাণিত)** |

::: tip প্রতিজ্ঞা ৫ এর ব্যবহার
উদাহরণ ১৪ থেকে $N\sim\{2,4,6,\ldots\}$। আবার $n\leftrightarrow 2n-1$ থেকে $N\sim\{1,3,5,\ldots\}$। তাই সরাসরি মিল না খুঁজেও বলা যায় $\{2,4,6,\ldots\}\sim\{1,3,5,\ldots\}$ — মাঝের সেটটি $N$।
:::

### ব্যবধি (Interval)

::: concept সংখ্যারেখার একটি টুকরো
$1$ থেকে $4$ পর্যন্ত **সব বাস্তব সংখ্যা** তালিকা করে লেখা অসম্ভব, কারণ মাঝে $1.5,\ \sqrt2,\ \pi$ সহ অসংখ্য সংখ্যা। সংখ্যারেখায় এরা মিলে একটি অখণ্ড টুকরো — একেই **ব্যবধি** বলে। শুধু বলে দিতে হয় দুই প্রান্ত কোথায় এবং প্রান্ত দুটি সেটের ভেতরে আছে কি না।
:::

::: formula চার রকম ব্যবধি
$a,b$ বাস্তব সংখ্যা এবং $a<b$ হলে:

| নাম | প্রতীক | অর্থ | $a$ আছে? | $b$ আছে? |
|:---|---|---|---|---|
| খোলা ব্যবধি (open interval) | $(a,b)$ | $\{x\in R: a<x<b\}$ | না | না |
| বদ্ধ ব্যবধি (closed interval) | $[a,b]$ | $\{x\in R: a\le x\le b\}$ | হ্যাঁ | হ্যাঁ |
| খোলা-বদ্ধ ব্যবধি | $(a,b]$ | $\{x\in R: a<x\le b\}$ | না | হ্যাঁ |
| বদ্ধ-খোলা ব্যবধি | $[a,b)$ | $\{x\in R: a\le x<b\}$ | হ্যাঁ | না |
:::

::: fig চিত্র: ফাঁপা বৃত্ত = প্রান্তটি নেই, ভরাট বৃত্ত = প্রান্তটি আছে
<svg viewBox="0 0 480 204" width="480" class="anim">
<text x="10" y="35" class="bn" text-anchor="start">খোলা</text>
<line x1="110" y1="30" x2="400" y2="30" class="thin arrow2"/>
<line x1="185" y1="30" x2="325" y2="30" pathLength="1" class="draw thick sA s1"/>
<circle cx="185" cy="30" r="5" class="fillW s1"/>
<circle cx="325" cy="30" r="5" class="fillW s1"/>
<text x="185" y="52" class="lbl" text-anchor="middle">a</text>
<text x="325" y="52" class="lbl" text-anchor="middle">b</text>
<text x="445" y="35" class="lbl tA s1" text-anchor="middle">(a, b)</text>
<text x="10" y="83" class="bn" text-anchor="start">বদ্ধ</text>
<line x1="110" y1="78" x2="400" y2="78" class="thin arrow2"/>
<line x1="185" y1="78" x2="325" y2="78" pathLength="1" class="draw thick sA s2"/>
<circle cx="185" cy="78" r="5" class="dot s2"/>
<circle cx="325" cy="78" r="5" class="dot s2"/>
<text x="185" y="100" class="lbl" text-anchor="middle">a</text>
<text x="325" y="100" class="lbl" text-anchor="middle">b</text>
<text x="445" y="83" class="lbl tA s2" text-anchor="middle">[a, b]</text>
<text x="10" y="131" class="bn" text-anchor="start">খোলা-বদ্ধ</text>
<line x1="110" y1="126" x2="400" y2="126" class="thin arrow2"/>
<line x1="185" y1="126" x2="325" y2="126" pathLength="1" class="draw thick sA s3"/>
<circle cx="185" cy="126" r="5" class="fillW s3"/>
<circle cx="325" cy="126" r="5" class="dot s3"/>
<text x="185" y="148" class="lbl" text-anchor="middle">a</text>
<text x="325" y="148" class="lbl" text-anchor="middle">b</text>
<text x="445" y="131" class="lbl tA s3" text-anchor="middle">(a, b]</text>
<text x="10" y="179" class="bn" text-anchor="start">বদ্ধ-খোলা</text>
<line x1="110" y1="174" x2="400" y2="174" class="thin arrow2"/>
<line x1="185" y1="174" x2="325" y2="174" pathLength="1" class="draw thick sA s4"/>
<circle cx="185" cy="174" r="5" class="dot s4"/>
<circle cx="325" cy="174" r="5" class="fillW s4"/>
<text x="185" y="196" class="lbl" text-anchor="middle">a</text>
<text x="325" y="196" class="lbl" text-anchor="middle">b</text>
<text x="445" y="179" class="lbl tA s4" text-anchor="middle">[a, b)</text>
</svg>
:::

::: tip মনে রাখার উপায়
তৃতীয় বন্ধনী $[\ ]$ প্রান্তকে “আঁকড়ে ধরে” — প্রান্ত আছে, চিহ্নে সমান থাকে ($\le$)। প্রথম বন্ধনী $(\ )$ প্রান্তকে “ছেড়ে দেয়” — প্রান্ত নেই, চিহ্ন শুধু $<$।
:::

::: warn তিনটি আলাদা জিনিস
- $\{1,4\}$ — মাত্র দুটি উপাদানের সেট।
- $[1,4]$ — $1$ থেকে $4$ পর্যন্ত **সব** বাস্তব সংখ্যা।
- $(1,4)$ — কখনো খোলা ব্যবধি, কখনো ক্রমজোড়; কোনটি, তা প্রসঙ্গ দেখে বুঝতে হয়।
:::

::: example বাড়তি উদাহরণ: ব্যবধির সংযোগ, ছেদ ও অন্তর
$A=[-1,3]$ ও $B=(1,5)$ হলে $A\cup B$, $A\cap B$, $A\setminus B$ ও $B\setminus A$ ব্যবধি আকারে লেখো।

::: sol
::: fig চিত্র: একই স্কেলে $A$, $B$, $A\cup B$ ও $A\cap B$
<svg viewBox="0 0 536 202" width="536" class="anim">
<line x1="110" y1="14" x2="110" y2="176" class="grid"/>
<line x1="160" y1="14" x2="160" y2="176" class="grid"/>
<line x1="210" y1="14" x2="210" y2="176" class="grid"/>
<line x1="260" y1="14" x2="260" y2="176" class="grid"/>
<line x1="310" y1="14" x2="310" y2="176" class="grid"/>
<line x1="360" y1="14" x2="360" y2="176" class="grid"/>
<line x1="410" y1="14" x2="410" y2="176" class="grid"/>
<line x1="460" y1="14" x2="460" y2="176" class="grid"/>
<line x1="510" y1="14" x2="510" y2="176" class="grid"/>
<text x="60" y="35" class="lbl s1" text-anchor="middle">A</text>
<line x1="160" y1="30" x2="360" y2="30" pathLength="1" class="draw thick sA s1"/>
<circle cx="160" cy="30" r="5" class="dot s1"/>
<circle cx="360" cy="30" r="5" class="dot s1"/>
<text x="60" y="75" class="lbl s2" text-anchor="middle">B</text>
<line x1="260" y1="70" x2="460" y2="70" pathLength="1" class="draw thick sC s2"/>
<circle cx="260" cy="70" r="5" class="fillW s2"/>
<circle cx="460" cy="70" r="5" class="fillW s2"/>
<text x="60" y="115" class="lbl s3" text-anchor="middle">A ∪ B</text>
<line x1="160" y1="110" x2="460" y2="110" pathLength="1" class="draw thick sD s3"/>
<circle cx="160" cy="110" r="5" class="dot s3"/>
<circle cx="460" cy="110" r="5" class="fillW s3"/>
<text x="60" y="155" class="lbl s4" text-anchor="middle">A ∩ B</text>
<line x1="260" y1="150" x2="360" y2="150" pathLength="1" class="draw thick sB s4"/>
<circle cx="260" cy="150" r="5" class="fillW s4"/>
<circle cx="360" cy="150" r="5" class="dot s4"/>
<line x1="98" y1="176" x2="526" y2="176" class="axis arrow2"/>
<text x="110" y="194" class="num" text-anchor="middle">−2</text>
<text x="160" y="194" class="num" text-anchor="middle">−1</text>
<text x="210" y="194" class="num" text-anchor="middle">0</text>
<text x="260" y="194" class="num" text-anchor="middle">1</text>
<text x="310" y="194" class="num" text-anchor="middle">2</text>
<text x="360" y="194" class="num" text-anchor="middle">3</text>
<text x="410" y="194" class="num" text-anchor="middle">4</text>
<text x="460" y="194" class="num" text-anchor="middle">5</text>
<text x="510" y="194" class="num" text-anchor="middle">6</text>
</svg>
:::

- $A\cup B$: অন্তত একটিতে আছে, $-1\le x<5$। তাই $A\cup B=[-1,5)$।
- $A\cap B$: দুটিতেই আছে, $x>1$ এবং $x\le3$। তাই $A\cap B=(1,3]$।
- $A\setminus B$: $A$ তে আছে, $B$ তে নেই। $1\notin B$, তাই $1$ থেকে যায়। $A\setminus B=[-1,1]$।
- $B\setminus A$: $B$ তে আছে, $A$ তে নেই। $3\in A$, তাই $3$ বাদ যায়। $B\setminus A=(3,5)$।

**উত্তর:** $A\cup B=[-1,5)$, $A\cap B=(1,3]$, $A\setminus B=[-1,1]$, $B\setminus A=(3,5)$
:::
:::
