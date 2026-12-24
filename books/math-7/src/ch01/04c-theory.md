### পূর্ণবর্গ ভগ্নাংশ

::: concept ভগ্নাংশের বর্গ মানে কী?
ছোট একটি ভগ্নাংশ নিই:

$$\frac23\times\frac23=\frac49$$

গুণফলের লব হলো $2^2=4$, হর হলো $3^2=9$। অর্থাৎ ভগ্নাংশকে বর্গ করলে লবও বর্গ হয়, হরও বর্গ হয়। তাই $\dfrac49$ একটি **পূর্ণবর্গ ভগ্নাংশ**, আর তার বর্গমূল $\dfrac23$।
:::

::: fig চিত্র: বড় বর্গের ক্ষেত্রফল $1$; সমান $9$ ঘরের $4$টি রঙিন, তাই ক্ষেত্রফল $\dfrac49$ আর বাহু $\dfrac23$
<svg viewBox="0 0 280 234" width="235" class="anim">
<rect x="50" y="24" width="180" height="180" class="fillW"/>
<rect x="50" y="84" width="120" height="120" class="fillC s2"/>
<line x1="110" y1="24" x2="110" y2="204" pathLength="1" class="draw s1 thin"/>
<line x1="50" y1="84" x2="230" y2="84" pathLength="1" class="draw s1 thin"/>
<line x1="170" y1="24" x2="170" y2="204" pathLength="1" class="draw s1 thin"/>
<line x1="50" y1="144" x2="230" y2="144" pathLength="1" class="draw s1 thin"/>
<rect x="50" y="24" width="180" height="180"/>
<text x="80" y="119" class="num small s2" text-anchor="middle">1/9</text>
<text x="80" y="179" class="num small s2" text-anchor="middle">1/9</text>
<text x="140" y="119" class="num small s2" text-anchor="middle">1/9</text>
<text x="140" y="179" class="num small s2" text-anchor="middle">1/9</text>
<rect x="50" y="84" width="120" height="120" pathLength="1" class="draw s2 sC thick"/>
<text x="110" y="224" class="num b tC s3" text-anchor="middle">2/3</text>
<text x="42" y="149" class="num b tC s3" text-anchor="end">2/3</text>
<text x="140" y="16" class="num" text-anchor="middle">1</text>
<text x="242" y="119" class="num" text-anchor="start">1</text>
</svg>
:::

::: formula পূর্ণবর্গ ভগ্নাংশ
যে ভগ্নাংশের লব ও হর দুটিই পূর্ণবর্গ সংখ্যা, অথবা **লঘিষ্ঠ আকারে** আনলে দুটিই পূর্ণবর্গ সংখ্যা হয়, তাকে **পূর্ণবর্গ ভগ্নাংশ** বলে।
:::

যেমন $\dfrac{50}{32}$ দেখো। $50$ বা $32$ কোনোটিই পূর্ণবর্গ নয়। কিন্তু লব ও হরকে $2$ দিয়ে ভাগ করলে

$$\frac{50}{32}=\frac{50\div 2}{32\div 2}=\frac{25}{16}$$

$25=5^2$ এবং $16=4^2$। তাই $\dfrac{50}{32}$ একটি পূর্ণবর্গ ভগ্নাংশ।

::: warn আগে লঘিষ্ঠ, পরে সিদ্ধান্ত
$\dfrac{50}{32}$-এর লব-হর দেখেই "পূর্ণবর্গ নয়" বলে দিয়ো না। আগে কাটাকাটি করে লঘিষ্ঠ আকারে আনো, তারপর লব ও হর পরীক্ষা করো।
:::

### ভগ্নাংশের বর্গমূল

::: formula ভগ্নাংশের বর্গমূলের নিয়ম
লবের বর্গমূলকে হরের বর্গমূল দিয়ে ভাগ করলেই ভগ্নাংশের বর্গমূল পাওয়া যায়।

$$\text{ভগ্নাংশের বর্গমূল}=\frac{\sqrt{\text{লব}}}{\sqrt{\text{হর}}}\qquad\text{অর্থাৎ}\qquad \sqrt{\frac{a^2}{b^2}}=\frac{a}{b}$$

এখানে $a$ ও $b$ স্বাভাবিক সংখ্যা।

**কেন?** $\dfrac ab\times\dfrac ab=\dfrac{a\times a}{b\times b}=\dfrac{a^2}{b^2}$, তাই $\dfrac{a^2}{b^2}$-এর বর্গমূল $\dfrac ab$।
:::

::: steps ভগ্নাংশের বর্গমূল বের করার ধাপ
1. **অপ্রকৃত করো:** মিশ্র ভগ্নাংশ থাকলে তাকে অপ্রকৃত ভগ্নাংশে বদলাও।
2. **লঘিষ্ঠ করো:** লব ও হরে সাধারণ গুণনীয়ক থাকলে কেটে দাও।
3. **হর দেখো:** হর পূর্ণবর্গ না হলে লব ও হরকে একই সংখ্যা দিয়ে গুণ করে হরকে পূর্ণবর্গ বানাও।
4. **আলাদা বর্গমূল:** লব ও হরের বর্গমূল আলাদা করে বের করো।
5. **শেষ রূপ:** ভাগ করো। দরকার হলে মিশ্র ভগ্নাংশে বা আসন্ন দশমিক মানে লেখো।
:::

::: example উদাহরণ ৫
$\dfrac{64}{81}$-এর বর্গমূল নির্ণয় করো।

::: sol
লব $64=8\times 8$, তাই $\sqrt{64}=8$।

হর $81=9\times 9$, তাই $\sqrt{81}=9$।

$$\therefore \sqrt{\frac{64}{81}}=\frac{\sqrt{64}}{\sqrt{81}}=\frac89$$

**যাচাই:** $\dfrac89\times\dfrac89=\dfrac{64}{81}$

**উত্তর:** $\dfrac89$
:::
:::

::: example নিজে তৈরি উদাহরণ: আগে লঘিষ্ঠ আকার
$\dfrac{50}{32}$-এর বর্গমূল নির্ণয় করো।

::: sol
$$\begin{aligned}
\sqrt{\frac{50}{32}} &= \sqrt{\frac{25}{16}} && \text{[লব ও হরকে 2 দিয়ে ভাগ করে]} \\
&= \frac{\sqrt{25}}{\sqrt{16}} \\
&= \frac54 = 1\frac14
\end{aligned}$$

**উত্তর:** $1\dfrac14$
:::
:::

::: example উদাহরণ ৬
$52\dfrac{9}{16}$-এর বর্গমূল নির্ণয় করো।

::: sol
**মিশ্র থেকে অপ্রকৃত:** $52\dfrac{9}{16}=\dfrac{52\times 16+9}{16}=\dfrac{832+9}{16}=\dfrac{841}{16}$

**লবের বর্গমূল:** $841=\overline{8}\;\;\overline{41}$। $2^2=4$, বাকি $4$; $41$ নামালে $441$; আর $49\times 9=441$। তাই $\sqrt{841}=29$।

**হরের বর্গমূল:** $\sqrt{16}=4$

$$\therefore \sqrt{52\frac{9}{16}}=\sqrt{\frac{841}{16}}=\frac{29}{4}=7\frac14$$

**যাচাই:** $7^2=49$ আর $8^2=64$; $52\dfrac{9}{16}$ এদের মাঝে, তাই উত্তর $7$ ও $8$-এর মাঝে হওয়াই ঠিক।

**উত্তর:** $7\dfrac14$
:::
:::

::: warn মিশ্র ভগ্নাংশের দুই অংশের আলাদা বর্গমূল নয়
$4\dfrac{9}{16}$-এর বর্গমূল $2\dfrac34$ **নয়**। দেখো, $2\dfrac34=\dfrac{11}{4}$, আর

$$\left(\frac{11}{4}\right)^2=\frac{121}{16}=7\frac{9}{16}\neq 4\frac{9}{16}$$

তাই সব সময় আগে অপ্রকৃত ভগ্নাংশ বানাও।
:::

### হর পূর্ণবর্গ না হলে

::: concept হরটা আগে সুন্দর করে নাও
$\dfrac{38}{15}$-এর হর $15$ পূর্ণবর্গ নয়। সরাসরি করলে $\sqrt{38}$ আর $\sqrt{15}$ দুটিই লম্বা দশমিক, তারপর আবার লম্বা দশমিক দিয়ে ভাগ! কিন্তু লব ও হরকে একই সংখ্যা দিয়ে গুণ করলে ভগ্নাংশের মান বদলায় না। তাই $15$ দিয়ে গুণ করে হর করি $15\times 15=225$। এখন হরের বর্গমূল সোজা $15$, আর ভাগও সহজ।
:::

::: formula হরকে পূর্ণবর্গ করার নিয়ম
হর পূর্ণবর্গ সংখ্যা না হলে লব ও হর **দুটিকেই** হরের সমান সংখ্যা দিয়ে গুণ করো।

$$\sqrt{\frac{a}{b}}=\sqrt{\frac{a\times b}{b\times b}}=\frac{\sqrt{a\times b}}{b}$$

এখানে $a$ ও $b$ স্বাভাবিক সংখ্যা।
:::

::: example উদাহরণ ৭
$2\dfrac{8}{15}$-এর বর্গমূল তিন দশমিক স্থান পর্যন্ত নির্ণয় করো।

::: sol
$$\begin{aligned}
\sqrt{2\frac{8}{15}} &= \sqrt{\frac{38}{15}} && \text{[}2\times 15+8=38\text{]} \\
&= \sqrt{\frac{38\times 15}{15\times 15}} && \text{[হরকে পূর্ণবর্গ করতে]} \\
&= \sqrt{\frac{570}{225}} = \frac{\sqrt{570}}{15}
\end{aligned}$$

এখন $\sqrt{570}$ চাই। চার দশমিক স্থান পর্যন্ত বের করি: $\overline{5}\;\;\overline{70}\,.\,\overline{00}\;\;\overline{00}\;\;\overline{00}\;\;\overline{00}$

- $2^2=4$, তাই প্রথম অঙ্ক $2$, বাকি $1$। $70$ নামালে $170$; $43\times 3=129$। অঙ্ক $3$, বাকি $41$।
- অখণ্ড অংশ শেষ, বিন্দু বসাও। $00$ নামালে $4100$; $468\times 8=3744$। অঙ্ক $8$, বাকি $356$।
- $00$ নামালে $35600$; $4767\times 7=33369$। অঙ্ক $7$, বাকি $2231$।
- $00$ নামালে $223100$; $47744\times 4=190976$। অঙ্ক $4$, বাকি $32124$।
- $00$ নামালে $3212400$; $477486\times 6=2864916$। অঙ্ক $6$, বাকি $347484$।

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{570}$
<svg viewBox="0 0 417 366" width="417" class="anim">
<text x="113" y="34" class="num" text-anchor="middle">5</text>
<line x1="107" y1="17" x2="119" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="137" y="34" class="num" text-anchor="middle">7</text>
<text x="151" y="34" class="num" text-anchor="middle">0</text>
<line x1="131" y1="17" x2="157" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="175" y="34" class="num" text-anchor="middle">0</text>
<text x="189" y="34" class="num" text-anchor="middle">0</text>
<line x1="169" y1="17" x2="195" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="213" y="34" class="num" text-anchor="middle">0</text>
<text x="227" y="34" class="num" text-anchor="middle">0</text>
<line x1="207" y1="17" x2="233" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="251" y="34" class="num" text-anchor="middle">0</text>
<text x="265" y="34" class="num" text-anchor="middle">0</text>
<line x1="245" y1="17" x2="271" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="289" y="34" class="num" text-anchor="middle">0</text>
<text x="303" y="34" class="num" text-anchor="middle">0</text>
<line x1="283" y1="17" x2="309" y2="17" pathLength="1" class="draw s1 sA"/>
<circle cx="163" cy="32" r="1.8" class="dot"/>
<line x1="317" y1="14" x2="317" y2="65" pathLength="1" class="draw s1"/>
<text x="335" y="34" class="num b tB s2" text-anchor="middle">2</text>
<text x="113" y="59" class="num s3" text-anchor="middle">4</text>
<line x1="100" y1="67" x2="317" y2="67" pathLength="1" class="draw s4"/>
<text x="151" y="87" class="num s4" text-anchor="middle">0</text>
<text x="137" y="87" class="num s4" text-anchor="middle">7</text>
<text x="113" y="87" class="num s4" text-anchor="middle">1</text>
<line x1="100" y1="67" x2="100" y2="120" pathLength="1" class="draw s5"/>
<text x="92" y="87" class="num tA s5" text-anchor="end">43</text>
<text x="346" y="34" class="num b tB s5" text-anchor="middle">3</text>
<text x="151" y="112" class="num s6" text-anchor="middle">9</text>
<text x="137" y="112" class="num s6" text-anchor="middle">2</text>
<text x="113" y="112" class="num s6" text-anchor="middle">1</text>
<line x1="100" y1="120" x2="317" y2="120" pathLength="1" class="draw s7"/>
<text x="189" y="140" class="num s7" text-anchor="middle">0</text>
<text x="175" y="140" class="num s7" text-anchor="middle">0</text>
<text x="151" y="140" class="num s7" text-anchor="middle">1</text>
<text x="137" y="140" class="num s7" text-anchor="middle">4</text>
<circle cx="353" cy="32" r="1.8" class="dot s7"/>
<line x1="124" y1="120" x2="124" y2="173" pathLength="1" class="draw s8"/>
<text x="116" y="140" class="num tA s8" text-anchor="end">468</text>
<text x="363" y="34" class="num b tB s8" text-anchor="middle">8</text>
<text x="189" y="165" class="num s9" text-anchor="middle">4</text>
<text x="175" y="165" class="num s9" text-anchor="middle">4</text>
<text x="151" y="165" class="num s9" text-anchor="middle">7</text>
<text x="137" y="165" class="num s9" text-anchor="middle">3</text>
<line x1="124" y1="173" x2="317" y2="173" pathLength="1" class="draw s10"/>
<text x="227" y="193" class="num s10" text-anchor="middle">0</text>
<text x="213" y="193" class="num s10" text-anchor="middle">0</text>
<text x="189" y="193" class="num s10" text-anchor="middle">6</text>
<text x="175" y="193" class="num s10" text-anchor="middle">5</text>
<text x="151" y="193" class="num s10" text-anchor="middle">3</text>
<line x1="138" y1="173" x2="138" y2="226" pathLength="1" class="draw s11"/>
<text x="130" y="193" class="num tA s11" text-anchor="end">4767</text>
<text x="374" y="34" class="num b tB s11" text-anchor="middle">7</text>
<text x="227" y="218" class="num s12" text-anchor="middle">9</text>
<text x="213" y="218" class="num s12" text-anchor="middle">6</text>
<text x="189" y="218" class="num s12" text-anchor="middle">3</text>
<text x="175" y="218" class="num s12" text-anchor="middle">3</text>
<text x="151" y="218" class="num s12" text-anchor="middle">3</text>
<line x1="138" y1="226" x2="317" y2="226" pathLength="1" class="draw s13"/>
<text x="265" y="246" class="num s13" text-anchor="middle">0</text>
<text x="251" y="246" class="num s13" text-anchor="middle">0</text>
<text x="227" y="246" class="num s13" text-anchor="middle">1</text>
<text x="213" y="246" class="num s13" text-anchor="middle">3</text>
<text x="189" y="246" class="num s13" text-anchor="middle">2</text>
<text x="175" y="246" class="num s13" text-anchor="middle">2</text>
<line x1="162" y1="226" x2="162" y2="279" pathLength="1" class="draw s14"/>
<text x="154" y="246" class="num tA s14" text-anchor="end">47744</text>
<text x="385" y="34" class="num b tB s14" text-anchor="middle">4</text>
<text x="265" y="271" class="num s15" text-anchor="middle">6</text>
<text x="251" y="271" class="num s15" text-anchor="middle">7</text>
<text x="227" y="271" class="num s15" text-anchor="middle">9</text>
<text x="213" y="271" class="num s15" text-anchor="middle">0</text>
<text x="189" y="271" class="num s15" text-anchor="middle">9</text>
<text x="175" y="271" class="num s15" text-anchor="middle">1</text>
<line x1="162" y1="279" x2="317" y2="279" pathLength="1" class="draw s16"/>
<text x="303" y="299" class="num s16" text-anchor="middle">0</text>
<text x="289" y="299" class="num s16" text-anchor="middle">0</text>
<text x="265" y="299" class="num s16" text-anchor="middle">4</text>
<text x="251" y="299" class="num s16" text-anchor="middle">2</text>
<text x="227" y="299" class="num s16" text-anchor="middle">1</text>
<text x="213" y="299" class="num s16" text-anchor="middle">2</text>
<text x="189" y="299" class="num s16" text-anchor="middle">3</text>
<line x1="176" y1="279" x2="176" y2="332" pathLength="1" class="draw s17"/>
<text x="168" y="299" class="num tA s17" text-anchor="end">477486</text>
<text x="396" y="34" class="num b tB s17" text-anchor="middle">6</text>
<text x="303" y="324" class="num s18" text-anchor="middle">6</text>
<text x="289" y="324" class="num s18" text-anchor="middle">1</text>
<text x="265" y="324" class="num s18" text-anchor="middle">9</text>
<text x="251" y="324" class="num s18" text-anchor="middle">4</text>
<text x="227" y="324" class="num s18" text-anchor="middle">6</text>
<text x="213" y="324" class="num s18" text-anchor="middle">8</text>
<text x="189" y="324" class="num s18" text-anchor="middle">2</text>
<line x1="176" y1="332" x2="317" y2="332" pathLength="1" class="draw s19"/>
<text x="303" y="352" class="num s19" text-anchor="middle">4</text>
<text x="289" y="352" class="num s19" text-anchor="middle">8</text>
<text x="265" y="352" class="num s19" text-anchor="middle">4</text>
<text x="251" y="352" class="num s19" text-anchor="middle">7</text>
<text x="227" y="352" class="num s19" text-anchor="middle">4</text>
<text x="213" y="352" class="num s19" text-anchor="middle">3</text>
</svg>
:::

পরের অঙ্কটি $7$ (কারণ $4774927\times 7=33424489$, যা $34748400$-এর চেয়ে ছোট, আর $4774928\times 8=38199424$ বড়)। তাই চার দশমিক স্থান পর্যন্ত আসন্ন মান $\sqrt{570}\approx 23.8747$।

$$\therefore \sqrt{2\frac{8}{15}}\approx\frac{23.8747}{15}=1.5916\ldots$$

দশমিকের পরে চতুর্থ অঙ্ক $6$, তাই তৃতীয় অঙ্ক $1$-এর সাথে $1$ যোগ হবে।

**উত্তর:** $1.592$ (প্রায়)
:::
:::

::: tip কখনো ছোট গুণেই কাজ হয়
হর $12$ হলে $12$ দিয়ে গুণ না করে $3$ দিয়ে গুণ করলেই চলে, কারণ $12\times 3=36=6^2$। যেমন

$$\sqrt{\frac{7}{12}}=\sqrt{\frac{7\times 3}{12\times 3}}=\sqrt{\frac{21}{36}}=\frac{\sqrt{21}}{6}$$

হরকে মৌলিক গুণনীয়কে ভেঙে দেখো, কোন গুণনীয়কটি জোড়া পায়নি। $12=2\times 2\times 3$-এ $3$ একা, তাই $3$ দিয়ে গুণ।
:::

::: warn শুধু হরকে গুণ করলে চলবে না
হরকে $15$ দিয়ে গুণ করলে লবকেও $15$ দিয়ে গুণ করতে হবে। শুধু হরে গুণ করলে ভগ্নাংশটিই বদলে যায়: $\dfrac{38}{15}\neq\dfrac{38}{225}$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১১)
১। $27\dfrac{46}{49}$-এর বর্গমূল নির্ণয় করো।

২। $1\dfrac45$-এর বর্গমূল দুই দশমিক স্থান পর্যন্ত নির্ণয় করো।

::: sol
**(১)** $27\dfrac{46}{49}=\dfrac{27\times 49+46}{49}=\dfrac{1323+46}{49}=\dfrac{1369}{49}$

$1369=\overline{13}\;\;\overline{69}$। $3^2=9$, বাকি $4$; $69$ নামালে $469$; আর $67\times 7=469$। তাই $\sqrt{1369}=37$। আবার $\sqrt{49}=7$।

$$\therefore \sqrt{27\frac{46}{49}}=\sqrt{\frac{1369}{49}}=\frac{37}{7}=5\frac27$$

**উত্তর:** $5\dfrac27$

**(২)** হর $5$ পূর্ণবর্গ নয়, তাই লব ও হরকে $5$ দিয়ে গুণ করি।

$$\sqrt{1\frac45}=\sqrt{\frac95}=\sqrt{\frac{9\times 5}{5\times 5}}=\sqrt{\frac{45}{25}}=\frac{\sqrt{45}}{5}$$

এখন $\sqrt{45}$ তিন দশমিক স্থান পর্যন্ত বের করি: $\overline{45}\,.\,\overline{00}\;\;\overline{00}\;\;\overline{00}$

::: fig চিত্র: ভাগের সাহায্যে $\sqrt{45}$
<svg viewBox="0 0 319 207" width="319" class="anim">
<text x="99" y="34" class="num" text-anchor="middle">4</text>
<text x="113" y="34" class="num" text-anchor="middle">5</text>
<line x1="93" y1="17" x2="119" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="137" y="34" class="num" text-anchor="middle">0</text>
<text x="151" y="34" class="num" text-anchor="middle">0</text>
<line x1="131" y1="17" x2="157" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="175" y="34" class="num" text-anchor="middle">0</text>
<text x="189" y="34" class="num" text-anchor="middle">0</text>
<line x1="169" y1="17" x2="195" y2="17" pathLength="1" class="draw s1 sA"/>
<text x="213" y="34" class="num" text-anchor="middle">0</text>
<text x="227" y="34" class="num" text-anchor="middle">0</text>
<line x1="207" y1="17" x2="233" y2="17" pathLength="1" class="draw s1 sA"/>
<circle cx="125" cy="32" r="1.8" class="dot"/>
<line x1="241" y1="14" x2="241" y2="65" pathLength="1" class="draw s1"/>
<text x="259" y="34" class="num b tB s2" text-anchor="middle">6</text>
<text x="113" y="59" class="num s3" text-anchor="middle">6</text>
<text x="99" y="59" class="num s3" text-anchor="middle">3</text>
<line x1="86" y1="67" x2="241" y2="67" pathLength="1" class="draw s4"/>
<text x="151" y="87" class="num s4" text-anchor="middle">0</text>
<text x="137" y="87" class="num s4" text-anchor="middle">0</text>
<text x="113" y="87" class="num s4" text-anchor="middle">9</text>
<circle cx="266" cy="32" r="1.8" class="dot s4"/>
<line x1="100" y1="67" x2="100" y2="120" pathLength="1" class="draw s5"/>
<text x="92" y="87" class="num tA s5" text-anchor="end">127</text>
<text x="276" y="34" class="num b tB s5" text-anchor="middle">7</text>
<text x="151" y="112" class="num s6" text-anchor="middle">9</text>
<text x="137" y="112" class="num s6" text-anchor="middle">8</text>
<text x="113" y="112" class="num s6" text-anchor="middle">8</text>
<line x1="100" y1="120" x2="241" y2="120" pathLength="1" class="draw s7"/>
<text x="227" y="140" class="num s7" text-anchor="middle">0</text>
<text x="213" y="140" class="num s7" text-anchor="middle">0</text>
<text x="189" y="140" class="num s7" text-anchor="middle">0</text>
<text x="175" y="140" class="num s7" text-anchor="middle">0</text>
<text x="151" y="140" class="num s7" text-anchor="middle">1</text>
<text x="137" y="140" class="num s7" text-anchor="middle">1</text>
<text x="287" y="34" class="num b tB s7" text-anchor="middle">0</text>
<line x1="124" y1="120" x2="124" y2="173" pathLength="1" class="draw s8"/>
<text x="116" y="140" class="num tA s8" text-anchor="end">13408</text>
<text x="298" y="34" class="num b tB s8" text-anchor="middle">8</text>
<text x="227" y="165" class="num s9" text-anchor="middle">4</text>
<text x="213" y="165" class="num s9" text-anchor="middle">6</text>
<text x="189" y="165" class="num s9" text-anchor="middle">2</text>
<text x="175" y="165" class="num s9" text-anchor="middle">7</text>
<text x="151" y="165" class="num s9" text-anchor="middle">0</text>
<text x="137" y="165" class="num s9" text-anchor="middle">1</text>
<line x1="124" y1="173" x2="241" y2="173" pathLength="1" class="draw s10"/>
<text x="227" y="193" class="num s10" text-anchor="middle">6</text>
<text x="213" y="193" class="num s10" text-anchor="middle">3</text>
<text x="189" y="193" class="num s10" text-anchor="middle">7</text>
<text x="175" y="193" class="num s10" text-anchor="middle">2</text>
</svg>
:::

- $6^2=36$, বাকি $9$। বিন্দু বসাও। $00$ নামালে $900$; $127\times 7=889$, বাকি $11$।
- $00$ নামালে $1100$। $67$-এর দ্বিগুণ $134$, কিন্তু $1341\times 1=1341>1100$। তাই অঙ্ক $0$।
- আবার $00$ নামালে $110000$। $670$-এর দ্বিগুণ $1340$; $13408\times 8=107264$, বাকি $2736$।

সুতরাং $\sqrt{45}=6.708\ldots$ এবং

$$\sqrt{1\frac45}\approx\frac{6.708}{5}=1.3416$$

দশমিকের পরে তৃতীয় অঙ্ক $1$, তাই দ্বিতীয় অঙ্কের সাথে কিছু যোগ হবে না।

**উত্তর:** $1.34$ (প্রায়)

**অন্যভাবে যাচাই:** $1\dfrac45=1.8$। সরাসরি $1\,.\,\overline{80}\;\;\overline{00}\;\;\overline{00}$-এর বর্গমূল করলে আসে $1.341\ldots$, অর্থাৎ একই উত্তর $1.34$।
:::
:::

::: compare দশমিক ও সাধারণ ভগ্নাংশ: এক নজরে তুলনা
| বিষয় | দশমিক ভগ্নাংশ | সাধারণ ভগ্নাংশ |
|---|---|---|
| প্রথম কাজ | বিন্দু থেকে দুই দিকে জোড়া বানানো | অপ্রকৃত ও লঘিষ্ঠ আকার করা |
| মূল কাজ | ভাগের নিয়মে বর্গমূল | লব ও হরের আলাদা বর্গমূল |
| সমস্যা হলে | ডানে জোড়া শূন্য বসানো | গুণ করে হরকে পূর্ণবর্গ করা |
| উদাহরণ | $\sqrt{0.002916}=0.054$ | $\sqrt{\dfrac{64}{81}}=\dfrac89$ |
:::
