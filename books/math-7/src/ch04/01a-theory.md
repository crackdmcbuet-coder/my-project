::: goals
- গুণের বিনিময়, সংযোগ, সূচক ও বণ্টনবিধি বুঝবে এবং কাজে লাগাতে পারবে।
- ধনাত্মক ও ঋণাত্মক রাশির গুণ ও ভাগের চিহ্ন ঠিকভাবে বসাতে পারবে।
- একপদী ও বহুপদী রাশি গুণ করতে পারবে।
- একপদী ও বহুপদী রাশি ভাগ করতে পারবে।
- বন্ধনী তুলে রাশি সরল করতে পারবে, আবার দরকারমতো বন্ধনী বসাতেও পারবে।
- বন্ধনী ব্যবহার করে যোগ, বিয়োগ, গুণ ও ভাগের দৈনন্দিন সমস্যা সমাধান করতে পারবে।
:::

## ৪.১ গুণের বিধি, চিহ্নের নিয়ম ও একপদী রাশির গুণ

একটি খাতার দাম $x$ টাকা হলে $5$টি খাতার দাম $5x$ টাকা — এটুকু বলতে গিয়েই তুমি বীজগণিতীয় রাশির গুণ করে ফেললে! ষষ্ঠ শ্রেণিতে বীজগণিতীয় রাশির যোগ-বিয়োগ শিখেছ। এবার গুণ ও ভাগের পালা। বিয়োগ যেমন যোগের উল্টো কাজ, ভাগও তেমনি গুণের উল্টো কাজ; তাই গুণ ভালো করে শিখলে ভাগ সহজ হয়ে যায়।

::: tree পুরো অধ্যায় এক ছবিতে
- **গুণ ও ভাগ**
  - **১. গুণ** — $a^m\times a^n=a^{m+n}$
    - **একপদী × একপদী** — $2x\times 3x=6x^2$
    - **বহুপদীর গুণ** — $2(a+b)=2a+2b$
  - **২. ভাগ** — গুণের উল্টো কাজ
    - **একপদী দিয়ে ভাগ** — $6x^2\div 2x=3x$
    - **বহুপদী দিয়ে ভাগ** — ধাপে ধাপে লম্বা ভাগ
  - **৩. বন্ধনী** — কোন কাজ আগে
    - **বন্ধনী তোলা** — $a-(b-c)=a-b+c$
    - **বন্ধনী বসানো** — $a-b+c=a-(b-c)$
:::

এই অংশে শিখবে গুণের চারটি বিধি, তারপর চিহ্নের নিয়ম, আর শেষে দুটোকে মিলিয়ে একপদী রাশির গুণ।

### গুণের বিনিময়বিধি

::: concept সারি ঘুরিয়ে দাও, সংখ্যা একই
$3$টি সারিতে $2$টি করে মার্বেল সাজালে মোট $6$টি। সাজানো মার্বেলগুলো পাশ থেকে দেখলে মনে হবে $2$টি সারিতে $3$টি করে মার্বেল। মার্বেল কিন্তু সেই $6$টিই। তাই $2\times 3=3\times 2$।
:::

::: fig চিত্র: $2\times 3$ ও $3\times 2$ একই সংখ্যা
<svg viewBox="0 0 380 180" width="370" class="anim">
<rect x="50" y="22" width="80" height="28" rx="6" class="fillA sA s1"/>
<circle cx="72" cy="36" r="7" class="fillW sA s1"/>
<circle cx="108" cy="36" r="7" class="fillW sA s1"/>
<rect x="50" y="56" width="80" height="28" rx="6" class="fillA sA s2"/>
<circle cx="72" cy="70" r="7" class="fillW sA s2"/>
<circle cx="108" cy="70" r="7" class="fillW sA s2"/>
<rect x="50" y="90" width="80" height="28" rx="6" class="fillA sA s3"/>
<circle cx="72" cy="104" r="7" class="fillW sA s3"/>
<circle cx="108" cy="104" r="7" class="fillW sA s3"/>
<text x="90" y="146" class="bn s3" text-anchor="middle">3টি সারি, প্রতিটিতে 2</text>
<text x="90" y="168" class="num b tA s3" text-anchor="middle">2 × 3 = 6</text>
<line x1="152" y1="70" x2="208" y2="70" class="arrow s4"/>
<text x="180" y="60" class="bn s4" text-anchor="middle">ঘোরাও</text>
<rect x="230" y="39" width="116" height="28" rx="6" class="fillB sB s5"/>
<circle cx="252" cy="53" r="7" class="fillW sB s5"/>
<circle cx="288" cy="53" r="7" class="fillW sB s5"/>
<circle cx="324" cy="53" r="7" class="fillW sB s5"/>
<rect x="230" y="73" width="116" height="28" rx="6" class="fillB sB s6"/>
<circle cx="252" cy="87" r="7" class="fillW sB s6"/>
<circle cx="288" cy="87" r="7" class="fillW sB s6"/>
<circle cx="324" cy="87" r="7" class="fillW sB s6"/>
<text x="288" y="146" class="bn s6" text-anchor="middle">2টি সারি, প্রতিটিতে 3</text>
<text x="288" y="168" class="num b tB s6" text-anchor="middle">3 × 2 = 6</text>
</svg>
:::

::: formula গুণের বিনিময়বিধি
$a,b$ যেকোনো দুটি বীজগণিতীয় রাশি হলে
$$a\times b=b\times a$$
অর্থাৎ গুণ্য ও গুণক জায়গা বদল করলেও গুণফল বদলায় না।
:::

যাকে গুণ করা হয় সে **গুণ্য**, যা দিয়ে গুণ করা হয় সে **গুণক**। $2\times 3$-এ গুণ্য $2$, গুণক $3$।

### গুণের সংযোগবিধি

::: concept চকলেট গোনার দুই উপায়
$2$টি বাক্স, প্রতি বাক্সে $3$টি প্যাকেট, প্রতি প্যাকেটে $4$টি চকলেট। মোট কত চকলেট? তুমি আগে মোট প্যাকেট গুনতে পারো, আবার আগে এক বাক্সের চকলেটও গুনতে পারো। দুইভাবেই উত্তর এক।
:::

::: fig চিত্র: একই $24$টি চকলেট দুইভাবে গোনা
<svg viewBox="0 0 460 176" width="450" class="anim">
<rect x="20" y="30" width="200" height="86" rx="8" class="fillA sA s1"/>
<text x="120" y="22" class="bn tA s1" text-anchor="middle">বাক্স ১</text>
<rect x="30" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="47" cy="62" r="6" class="fillW s3"/>
<circle cx="69" cy="62" r="6" class="fillW s3"/>
<circle cx="47" cy="84" r="6" class="fillW s3"/>
<circle cx="69" cy="84" r="6" class="fillW s3"/>
<rect x="92" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="109" cy="62" r="6" class="fillW s3"/>
<circle cx="131" cy="62" r="6" class="fillW s3"/>
<circle cx="109" cy="84" r="6" class="fillW s3"/>
<circle cx="131" cy="84" r="6" class="fillW s3"/>
<rect x="154" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="171" cy="62" r="6" class="fillW s3"/>
<circle cx="193" cy="62" r="6" class="fillW s3"/>
<circle cx="171" cy="84" r="6" class="fillW s3"/>
<circle cx="193" cy="84" r="6" class="fillW s3"/>
<rect x="240" y="30" width="200" height="86" rx="8" class="fillA sA s1"/>
<text x="340" y="22" class="bn tA s1" text-anchor="middle">বাক্স ২</text>
<rect x="250" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="267" cy="62" r="6" class="fillW s3"/>
<circle cx="289" cy="62" r="6" class="fillW s3"/>
<circle cx="267" cy="84" r="6" class="fillW s3"/>
<circle cx="289" cy="84" r="6" class="fillW s3"/>
<rect x="312" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="329" cy="62" r="6" class="fillW s3"/>
<circle cx="351" cy="62" r="6" class="fillW s3"/>
<circle cx="329" cy="84" r="6" class="fillW s3"/>
<circle cx="351" cy="84" r="6" class="fillW s3"/>
<rect x="374" y="46" width="56" height="54" rx="6" class="fillB sB s2"/>
<circle cx="391" cy="62" r="6" class="fillW s3"/>
<circle cx="413" cy="62" r="6" class="fillW s3"/>
<circle cx="391" cy="84" r="6" class="fillW s3"/>
<circle cx="413" cy="84" r="6" class="fillW s3"/>
<text x="230" y="140" class="bn tB s4" text-anchor="middle">আগে প্যাকেট গুনলে: (2 × 3) × 4 = 6 × 4 = 24</text>
<text x="230" y="164" class="bn tA s5" text-anchor="middle">আগে এক বাক্সের চকলেট গুনলে: 2 × (3 × 4) = 2 × 12 = 24</text>
</svg>
:::

::: formula গুণের সংযোগবিধি
$a,b,c$ যেকোনো তিনটি বীজগণিতীয় রাশি হলে
$$(a\times b)\times c=a\times(b\times c)$$
অর্থাৎ তিনটি রাশির গুণে প্রথম দুটিকে আগে গুণ করলেও যা, শেষের দুটিকে আগে গুণ করলেও তা-ই।
:::

::: example নিজে দেখি: দুই বিধি একসাথে
সহজ উপায়ে গুণ করো: (ক) $25\times 17\times 4$  (খ) $2x\times 3y$

::: sol
**(ক)** $25$ ও $4$ পাশাপাশি আনলে গুণটি মুখে মুখেই হয়।
$$\begin{aligned}
25\times 17\times 4 &= 25\times 4\times 17 && [\text{বিনিময়বিধি}] \\
&= (25\times 4)\times 17 && [\text{সংযোগবিধি}] \\
&= 100\times 17 = 1700
\end{aligned}$$

**(খ)** সংখ্যাগুলো একদিকে, প্রতীকগুলো অন্যদিকে আনো।
$$\begin{aligned}
2x\times 3y &= 2\times x\times 3\times y \\
&= (2\times 3)\times(x\times y) \\
&= 6xy
\end{aligned}$$
**উত্তর:** (ক) $1700$  (খ) $6xy$
:::
:::

::: tip
(খ)-এর কৌশলটি মনে রাখো: **সংখ্যার সাথে সংখ্যা, প্রতীকের সাথে প্রতীক**। একপদী রাশির সব গুণ এভাবেই হয়।
:::

### গুণের সূচকবিধি

একই রাশি বারবার গুণ হলে ছোট করে লেখা যায়: $a\times a=a^2$, $a\times a\times a=a^3$, $a\times a\times a\times a=a^4$। এখানে $a$ হলো **ভিত্তি**, আর উপরের ছোট সংখ্যাটি **সূচক**। সূচক বলে দেয়, কতটি $a$ গুণ আকারে আছে।

::: concept শুধু $a$ গুনে যাও
$a^2$-এ $2$টি $a$ আছে, $a^4$-এ আছে $4$টি $a$। দুটিকে গুণ করলে সব $a$ এক সারিতে এসে দাঁড়ায়। মোট $2+4=6$টি $a$, তাই গুণফল $a^6$।
:::

::: fig চিত্র: $a^2\times a^4=a^{2+4}=a^6$
<svg viewBox="0 0 300 158" width="340" class="anim">
<rect x="40" y="34" width="26" height="26" rx="4" class="fillA sA s1"/>
<text x="53" y="52" class="lbl s1" text-anchor="middle">a</text>
<rect x="70" y="34" width="26" height="26" rx="4" class="fillA sA s1"/>
<text x="83" y="52" class="lbl s1" text-anchor="middle">a</text>
<text x="68" y="24" class="bn tA s1" text-anchor="middle">a<tspan dy="-6" style="font-size:11px">2</tspan><tspan dy="6">: 2টি a</tspan></text>
<text x="120" y="53" class="num big s2" text-anchor="middle">×</text>
<rect x="142" y="34" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="155" y="52" class="lbl s2" text-anchor="middle">a</text>
<rect x="172" y="34" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="185" y="52" class="lbl s2" text-anchor="middle">a</text>
<rect x="202" y="34" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="215" y="52" class="lbl s2" text-anchor="middle">a</text>
<rect x="232" y="34" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="245" y="52" class="lbl s2" text-anchor="middle">a</text>
<text x="200" y="24" class="bn tB s2" text-anchor="middle">a<tspan dy="-6" style="font-size:11px">4</tspan><tspan dy="6">: 4টি a</tspan></text>
<line x1="150" y1="68" x2="150" y2="92" class="arrow s3"/>
<rect x="62" y="98" width="26" height="26" rx="4" class="fillA sA s3"/>
<text x="75" y="116" class="lbl s3" text-anchor="middle">a</text>
<rect x="92" y="98" width="26" height="26" rx="4" class="fillA sA s3"/>
<text x="105" y="116" class="lbl s3" text-anchor="middle">a</text>
<rect x="122" y="98" width="26" height="26" rx="4" class="fillB sB s4"/>
<text x="135" y="116" class="lbl s4" text-anchor="middle">a</text>
<rect x="152" y="98" width="26" height="26" rx="4" class="fillB sB s4"/>
<text x="165" y="116" class="lbl s4" text-anchor="middle">a</text>
<rect x="182" y="98" width="26" height="26" rx="4" class="fillB sB s4"/>
<text x="195" y="116" class="lbl s4" text-anchor="middle">a</text>
<rect x="212" y="98" width="26" height="26" rx="4" class="fillB sB s4"/>
<text x="225" y="116" class="lbl s4" text-anchor="middle">a</text>
<text x="150" y="146" class="bn b s5" text-anchor="middle">মোট 2 + 4 = 6টি a, অর্থাৎ a<tspan dy="-6" style="font-size:11px">6</tspan></text>
</svg>
:::

::: formula গুণের সূচকবিধি
$$a^m\times a^n=a^{m+n}\qquad\text{(}m,n\text{ যেকোনো পূর্ণসংখ্যা)}$$
**ভিত্তি একই** হলে গুণের সময় সূচক যোগ হয়। (সূচক $0$ বা ঋণাত্মক হলে $a\neq 0$ হতে হবে।)
:::

**কেন সত্য?** $m$ ও $n$ ধনাত্মক পূর্ণসংখ্যা ধরে $a$-গুলো গুনে দেখো। এই অধ্যায়ের গুণের অঙ্কগুলোতে সূচক এমনই থাকবে।
$$\begin{aligned}
a^m\times a^n &= \underbrace{(a\times a\times\cdots\times a)}_{m\text{ টি}}\times\underbrace{(a\times a\times\cdots\times a)}_{n\text{ টি}} \\
&= \underbrace{a\times a\times\cdots\times a}_{(m+n)\text{ টি}} = a^{m+n}
\end{aligned}$$

#### সূচকের উপর সূচক

$(a^3)^2$ মানে $a^3$-কে $2$ বার নিয়ে গুণ: $a^3\times a^3$। প্রতি সারিতে $3$টি $a$, সারি $2$টি; মোট $3\times 2=6$টি $a$।

::: fig চিত্র: $(a^3)^2=a^{3\times 2}=a^6$
<svg viewBox="0 0 280 122" width="310" class="anim">
<rect x="40" y="18" width="26" height="26" rx="4" class="fillA sA s1"/>
<text x="53" y="36" class="lbl s1" text-anchor="middle">a</text>
<rect x="70" y="18" width="26" height="26" rx="4" class="fillA sA s1"/>
<text x="83" y="36" class="lbl s1" text-anchor="middle">a</text>
<rect x="100" y="18" width="26" height="26" rx="4" class="fillA sA s1"/>
<text x="113" y="36" class="lbl s1" text-anchor="middle">a</text>
<text x="142" y="36" class="lbl s1" text-anchor="start">a<tspan dy="-6" style="font-size:13px">3</tspan></text>
<rect x="40" y="54" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="53" y="72" class="lbl s2" text-anchor="middle">a</text>
<rect x="70" y="54" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="83" y="72" class="lbl s2" text-anchor="middle">a</text>
<rect x="100" y="54" width="26" height="26" rx="4" class="fillB sB s2"/>
<text x="113" y="72" class="lbl s2" text-anchor="middle">a</text>
<text x="142" y="72" class="lbl s2" text-anchor="start">a<tspan dy="-6" style="font-size:13px">3</tspan></text>
<path d="M172 18 h8 v62 h-8" class="s3"/>
<text x="192" y="53" class="bn s3" text-anchor="start">2 সারি</text>
<text x="140" y="110" class="bn b s4" text-anchor="middle">3 × 2 = 6টি a, অর্থাৎ a<tspan dy="-6" style="font-size:11px">6</tspan></text>
</svg>
:::

::: formula সূচকের সূচক
$$(a^m)^n=a^{mn}$$
সূচকের উপর আবার সূচক থাকলে সূচক দুটি গুণ হয়।
:::

::: example নিজে দেখি: সূচকবিধির ব্যবহার
মান নির্ণয় বা সরল করো: (ক) $2^3\times 2^4$  (খ) $x^3\times x^5$  (গ) $y\times y^2\times y^5$  (ঘ) $(x^4)^3$

::: sol
**(ক)** $2^3\times 2^4=2^{3+4}=2^7=128$। মিলিয়ে দেখো: $8\times 16=128$।

**(খ)** $x^3\times x^5=x^{3+5}=x^8$

**(গ)** $y$ মানে $y^1$। তাই $y\times y^2\times y^5=y^{1+2+5}=y^8$

**(ঘ)** $(x^4)^3=x^{4\times 3}=x^{12}$

**উত্তর:** (ক) $128$  (খ) $x^8$  (গ) $y^8$  (ঘ) $x^{12}$
:::
:::

::: warn সূচকের চারটি ফাঁদ
- $a^2\times a^4\neq a^8$। গুণে সূচক **যোগ** হয়: $a^6$।
- $a\times a^3\neq a^3$। খালি $a$-এর সূচক $1$, তাই গুণফল $a^4$।
- $a^2\times b^3$-কে এক ভিত্তিতে আনা যায় না, কারণ ভিত্তি আলাদা। লিখবে $a^2b^3$।
- $a^2+a^3\neq a^5$। সূচকবিধি **গুণের** জন্য, যোগের জন্য নয়। $a=2$ বসাও: $4+8=12$, কিন্তু $2^5=32$।
:::

### গুণের বণ্টনবিধি

::: concept দুই বন্ধুর জন্য টিফিন
একটি টিফিন প্যাকেটে আছে $1$টি শিঙাড়া ($a$ টাকা) ও $1$টি কলা ($b$ টাকা)। এক প্যাকেটের দাম $(a+b)$ টাকা। $2$টি প্যাকেট মানে $2$টি শিঙাড়া আর $2$টি কলা, দাম $2a+2b$ টাকা। বাইরের $2$ বন্ধনীর ভিতরের **সবার** কাছে ভাগ হয়ে যায়; তাই নাম *বণ্টন*।
:::

**যোগ দিয়ে দেখি।** কোনো কিছুর $2$ গুণ মানে সেটি দুইবার যোগ, যেমন $2x=x+x$।
$$\begin{aligned}
2(a+b) &= (a+b)+(a+b) \\
&= (a+a)+(b+b) \\
&= 2a+2b
\end{aligned}$$

**ছবি দিয়ে দেখি।** $ABCD$ আয়তক্ষেত্রের প্রস্থ $AB=2$। $EF$ রেখা একে দুই টুকরো করেছে; নিচের বাহুতে $BE=a$, $EC=b$।

::: fig চিত্র: আয়তক্ষেত্র $ABCD$-এর ক্ষেত্রফলে বণ্টনবিধি
<svg viewBox="0 0 340 168" width="350" class="anim">
<rect x="50" y="34" width="150" height="70" class="fillA sA s1"/>
<rect x="200" y="34" width="90" height="70" class="fillB sB s2"/>
<text x="42" y="28" class="lbl s1" text-anchor="middle">A</text>
<text x="200" y="26" class="lbl s1" text-anchor="middle">F</text>
<text x="298" y="28" class="lbl s2" text-anchor="middle">D</text>
<text x="42" y="120" class="lbl s1" text-anchor="middle">B</text>
<text x="200" y="122" class="lbl s1" text-anchor="middle">E</text>
<text x="298" y="120" class="lbl s2" text-anchor="middle">C</text>
<text x="38" y="74" class="num s1" text-anchor="middle">2</text>
<text x="302" y="74" class="num s2" text-anchor="middle">2</text>
<text x="125" y="122" class="lbl tA s1" text-anchor="middle">a</text>
<text x="245" y="122" class="lbl tB s2" text-anchor="middle">b</text>
<text x="125" y="74" class="num b tA s3" text-anchor="middle">2a</text>
<text x="245" y="74" class="num b tB s4" text-anchor="middle">2b</text>
<line x1="50" y1="138" x2="290" y2="138" class="arrow2 s5"/>
<text x="170" y="158" class="bn s5" text-anchor="middle">পুরো দৈর্ঘ্য BC = a + b</text>
</svg>
:::

| কীভাবে মাপছি | দৈর্ঘ্য × প্রস্থ | ক্ষেত্রফল |
|---|---|---|
| টুকরো $ABEF$ | $BE\times AB=a\times 2$ | $2a$ |
| টুকরো $ECDF$ | $EC\times CD=b\times 2$ | $2b$ |
| পুরো $ABCD$ | $BC\times AB=(a+b)\times 2$ | $2(a+b)$ |

দুই টুকরো জোড়া দিলেই পুরো আয়তক্ষেত্র। $\therefore\ 2(a+b)=2a+2b$

::: formula গুণের বণ্টনবিধি
$$m(a+b+c+\cdots)=ma+mb+mc+\cdots$$
বন্ধনীর ভিতরে যত পদই থাকুক, বাইরের $m$ দিয়ে **প্রতিটি পদকে** গুণ করতে হয়।
:::

::: example নিজে দেখি: বণ্টনবিধির ব্যবহার
(ক) $7\times 102$ মুখে মুখে গুণ করো।  (খ) $5(x+2y+3)$ থেকে বন্ধনী তুলে দাও।

::: sol
**(ক)** $7\times 102=7(100+2)=700+14=714$

**(খ)** $5$ দিয়ে তিনটি পদকেই গুণ করো।
$$\begin{aligned}
5(x+2y+3) &= 5\times x+5\times 2y+5\times 3 \\
&= 5x+10y+15
\end{aligned}$$
**উত্তর:** (ক) $714$  (খ) $5x+10y+15$
:::
:::

::: warn
$2(a+b)\neq 2a+b$। শুধু প্রথম পদে গুণ করে থেমে যেও না। $a=3$, $b=4$ বসাও: $2(3+4)=14$, কিন্তু $2\times 3+4=10$।
:::

::: cards চার বিধি পাশাপাশি
- **বিনিময়বিধি**
  $a\times b=b\times a$ — জায়গা বদলানো যায়।
- **সংযোগবিধি**
  $(a\times b)\times c=a\times(b\times c)$ — জোড়া বদলানো যায়।
- **সূচকবিধি**
  $a^m\times a^n=a^{m+n}$ — একই ভিত্তিতে সূচক যোগ।
- **বণ্টনবিধি**
  $m(a+b)=ma+mb$ — সবাই গুণের ভাগ পায়।
:::
