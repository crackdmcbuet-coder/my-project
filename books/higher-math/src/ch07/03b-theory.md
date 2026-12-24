### ধারায় চলক থাকলে: সমষ্টি কখন থাকবে

::: concept $x$ বদলালে অনুপাত বদলায়
$\dfrac{1}{2x+1}+\dfrac{1}{(2x+1)^2}+\dfrac{1}{(2x+1)^3}+\ldots$ আসলে একটি ধারা নয়, ধারার একটি পরিবার। $x=1$ বসালে $\dfrac13+\dfrac19+\dfrac1{27}+\ldots$ — পদগুলো দ্রুত ছোট হয়, সমষ্টি আছে। $x=-\dfrac14$ বসালে $2x+1=\dfrac12$, ধারাটি $2+4+8+\ldots$ — পদ বাড়তেই থাকে, সমষ্টি নেই। তাই প্রশ্ন ওঠে: $x$-এর ঠিক কোন কোন মানে সমষ্টি থাকবে? উত্তর দেয় একটিই শর্ত, $|r|<1$।
:::

::: steps চলকযুক্ত গুণোত্তর ধারার সমষ্টি বের করার ধাপ
1. **$a$ ও $r$ লেখো:** দ্বিতীয় পদকে প্রথম পদ দিয়ে ভাগ করে $r$ পাও; $r$-এ $x$ থাকবে।
2. **শর্ত বসাও:** $|r|<1$ লেখো।
3. **অসমতা সমাধান করো:** $x$-এর সীমা বের করো; হর ধনাত্মক না ঋণাত্মক, খেয়াল রাখো।
4. **সমষ্টি লেখো:** $S_\infty=\dfrac{a}{1-r}$ সরল করো এবং শর্তসহ উত্তর দাও।
:::

::: tip কৌশল: $\left|\dfrac1t\right|<1$ মানে $|t|>1$
$t\neq0$ হলে $|t|$ ধনাত্মক। তাই $\dfrac{1}{|t|}<1$-এর উভয় পক্ষকে $|t|$ দিয়ে গুণ করলে চিহ্ন বদলায় না:
$$\left|\frac1t\right|<1 \iff |t|>1 \iff t<-1 \ \text{ অথবা }\ t>1$$
অনুপাত $\dfrac{1}{t}$ আকারের হলে হরটিকে $t$ ধরে সরাসরি এই ফল ব্যবহার করে উত্তর মেলাতে পারো।
:::

::: fig চিত্র: $|t|>1$ — সংখ্যারেখায় $-1$-এর বামে অথবা $1$-এর ডানে (ফাঁকা বৃত্ত: প্রান্তবিন্দু বাদ)
<svg viewBox="0 0 490 98" width="470" class="anim">
<rect x="24" y="42" width="149.3" height="20" class="fillC s2" style="stroke:none"/>
<rect x="306.7" y="42" width="149.3" height="20" class="fillC s3" style="stroke:none"/>
<line x1="14" y1="62" x2="466" y2="62" class="axis arrow2"/>
<line x1="40.0" y1="58" x2="40.0" y2="66" class="thin"/><text x="40.0" y="86" class="num" text-anchor="middle">−3</text>
<line x1="106.7" y1="58" x2="106.7" y2="66" class="thin"/><text x="106.7" y="86" class="num" text-anchor="middle">−2</text>
<line x1="240.0" y1="58" x2="240.0" y2="66" class="thin"/><text x="240.0" y="86" class="num" text-anchor="middle">0</text>
<line x1="373.3" y1="58" x2="373.3" y2="66" class="thin"/><text x="373.3" y="86" class="num" text-anchor="middle">2</text>
<line x1="440.0" y1="58" x2="440.0" y2="66" class="thin"/><text x="440.0" y="86" class="num" text-anchor="middle">3</text>
<line x1="173.3" y1="62" x2="24" y2="62" pathLength="1" class="thick sC draw s2"/>
<line x1="306.7" y1="62" x2="456" y2="62" pathLength="1" class="thick sC draw s3"/>
<circle cx="173.3" cy="62" r="5" class="fillW s1"/><text x="173.3" y="86" class="num b s1" text-anchor="middle">−1</text>
<circle cx="306.7" cy="62" r="5" class="fillW s1"/><text x="306.7" y="86" class="num b s1" text-anchor="middle">1</text>
<text x="100.0" y="32" class="bn tC s2" text-anchor="middle">t &lt; −1</text>
<text x="380.0" y="32" class="bn tC s3" text-anchor="middle">t &gt; 1</text>
<text x="240.0" y="32" class="bn tB s1" text-anchor="middle">বাদ</text>
<text x="474" y="67" class="lbl">t</text>
</svg>
:::

::: example উদাহরণ ৪
$\dfrac{1}{2x+1}+\dfrac{1}{(2x+1)^2}+\dfrac{1}{(2x+1)^3}+\ldots$ একটি অনন্ত গুণোত্তর ধারা।

(ক) $x=1$ হলে ধারাটির সাধারণ অনুপাত নির্ণয় করো।

(খ) $x=\dfrac32$ হলে ধারাটির পঞ্চম পদ এবং প্রথম $10$ পদের সমষ্টি নির্ণয় করো।

(গ) $x$-এর উপর কী শর্ত আরোপ করলে ধারাটির অসীমতক সমষ্টি থাকবে? সেই সমষ্টি নির্ণয় করো।

::: sol
**(ক)** $x=1$ হলে $2x+1=2\cdot1+1=3$। ধারাটি $\dfrac13+\dfrac1{3^2}+\dfrac1{3^3}+\ldots$
$$r=\frac{\text{দ্বিতীয় পদ}}{\text{প্রথম পদ}}=\frac{1}{3^2}\div\frac13=\frac{1}{9}\times3=\frac13$$

**(খ)** $x=\dfrac32$ হলে $2x+1=2\cdot\dfrac32+1=4$। ধারাটি $\dfrac14+\dfrac1{4^2}+\dfrac1{4^3}+\ldots$

এখানে $a=\dfrac14$ এবং $r=\dfrac1{4^2}\div\dfrac14=\dfrac14<1$।

$n$তম পদ $ar^{n-1}$, তাই
$$\text{পঞ্চম পদ}=ar^{5-1}=\frac14\cdot\left(\frac14\right)^4=\frac1{4^5}=\frac{1}{1024}$$

$r<1$ বলে $S_n=\dfrac{a(1-r^n)}{1-r}$; এখানে $n=10$।
$$\begin{aligned}
S_{10} &= \frac{\dfrac14\left\{1-\left(\dfrac14\right)^{10}\right\}}{1-\dfrac14}
= \frac{\dfrac14\left(1-\dfrac1{4^{10}}\right)}{\dfrac34} \\
&= \frac14\times\frac43\left(1-\frac1{4^{10}}\right)
= \frac13\left(1-\frac{1}{4^{10}}\right)
\end{aligned}$$

**(গ)** প্রথম পদ $a=\dfrac{1}{2x+1}$ এবং
$$r=\frac{1}{(2x+1)^2}\div\frac{1}{2x+1}=\frac{1}{(2x+1)^2}\times(2x+1)=\frac{1}{2x+1}$$

অসীমতক সমষ্টি থাকবে যদি $|r|<1$, অর্থাৎ $\left|\dfrac{1}{2x+1}\right|<1$ হয়।

$\dfrac{1}{2x+1}$ কখনো $0$ নয়; তাই এটি হয় ধনাত্মক, নয় ঋণাত্মক। কোনো সংখ্যা ও তার গুণাত্মক বিপরীতের চিহ্ন একই, কাজেই $2x+1$-এর চিহ্নও একই হবে।

**ক্ষেত্র ১: $2x+1>0$।** তখন $\left|\dfrac{1}{2x+1}\right|=\dfrac{1}{2x+1}$। শর্তটি হয়
$$\begin{aligned}
\frac{1}{2x+1} &< 1 \\
1 &< 2x+1 \qquad [\text{ধনাত্মক } 2x+1 \text{ দিয়ে গুণ; চিহ্ন একই}] \\
0 &< 2x \\
x &> 0
\end{aligned}$$
$x>0$ হলে $2x+1>0$ আপনা থেকেই সত্য।

**ক্ষেত্র ২: $2x+1<0$।** তখন $\left|\dfrac{1}{2x+1}\right|=-\dfrac{1}{2x+1}$। শর্তটি হয়
$$\begin{aligned}
-\frac{1}{2x+1} &< 1 \\
-1 &> 2x+1 \qquad [\text{ঋণাত্মক } 2x+1 \text{ দিয়ে গুণ; চিহ্ন উল্টে যায়}] \\
-2 &> 2x \\
x &< -1
\end{aligned}$$
$x<-1$ হলে $2x+1<0$ আপনা থেকেই সত্য।

$\therefore$ নির্ণেয় শর্ত: $x<-1$ অথবা $x>0$।

এই শর্তে, লব ও হরকে $(2x+1)$ দিয়ে গুণ করে,
$$S_\infty=\frac{a}{1-r}=\frac{\dfrac{1}{2x+1}}{1-\dfrac{1}{2x+1}}=\frac{1}{(2x+1)-1}=\frac{1}{2x}$$

**উত্তর:** (ক) $\dfrac13$  (খ) পঞ্চম পদ $\dfrac1{4^5}$, সমষ্টি $\dfrac13\left(1-\dfrac1{4^{10}}\right)$  (গ) শর্ত $x<-1$ অথবা $x>0$; $S_\infty=\dfrac{1}{2x}$
:::
:::

::: fig চিত্র: উদাহরণ ৪(গ)-এর সমাধান অঞ্চল
<svg viewBox="0 0 490 98" width="470" class="anim">
<rect x="24" y="42" width="176.0" height="20" class="fillC s2" style="stroke:none"/>
<rect x="280.0" y="42" width="176.0" height="20" class="fillC s3" style="stroke:none"/>
<line x1="14" y1="62" x2="466" y2="62" class="axis arrow2"/>
<line x1="40.0" y1="58" x2="40.0" y2="66" class="thin"/><text x="40.0" y="86" class="num" text-anchor="middle">−3</text>
<line x1="120.0" y1="58" x2="120.0" y2="66" class="thin"/><text x="120.0" y="86" class="num" text-anchor="middle">−2</text>
<line x1="360.0" y1="58" x2="360.0" y2="66" class="thin"/><text x="360.0" y="86" class="num" text-anchor="middle">1</text>
<line x1="440.0" y1="58" x2="440.0" y2="66" class="thin"/><text x="440.0" y="86" class="num" text-anchor="middle">2</text>
<line x1="200.0" y1="62" x2="24" y2="62" pathLength="1" class="thick sC draw s2"/>
<line x1="280.0" y1="62" x2="456" y2="62" pathLength="1" class="thick sC draw s3"/>
<circle cx="200.0" cy="62" r="5" class="fillW s1"/><text x="200.0" y="86" class="num b s1" text-anchor="middle">−1</text>
<circle cx="280.0" cy="62" r="5" class="fillW s1"/><text x="280.0" y="86" class="num b s1" text-anchor="middle">0</text>
<text x="112.0" y="32" class="bn tC s2" text-anchor="middle">x &lt; −1</text>
<text x="368.0" y="32" class="bn tC s3" text-anchor="middle">x &gt; 0</text>
<text x="240.0" y="32" class="bn tB s1" text-anchor="middle">বাদ</text>
<text x="474" y="67" class="lbl">x</text>
</svg>
:::

**কৌশল দিয়ে মিলিয়ে দেখো:** $t=2x+1$ ধরলে $|t|>1$, অর্থাৎ $2x+1>1$ অথবা $2x+1<-1$; সরল করলে $x>0$ অথবা $x<-1$ — একই উত্তর।

**সমষ্টি মিলিয়ে দেখো:** $x=1$ হলে ধারাটি $\dfrac13+\dfrac19+\ldots$, যার সমষ্টি $\dfrac{1/3}{1-1/3}=\dfrac12$; আর $\dfrac{1}{2x}=\dfrac12$ ✓। $x=-2$ হলে $a=r=-\dfrac13$, সমষ্টি $\dfrac{-1/3}{1+1/3}=-\dfrac14$; আর $\dfrac1{2x}=-\dfrac14$ ✓।

নিচের লেখচিত্রে অনুপাত $r=\dfrac{1}{2x+1}$ আঁকা আছে। সবুজ ফিতাটি হলো $-1<r<1$। বক্ররেখা যেখানে ফিতার ভেতরে, শুধু সেখানকার $x$-এর জন্যই সমষ্টি আছে।

::: fig চিত্র: $r=\dfrac{1}{2x+1}$ সবুজ ফিতার ভেতরে থাকে ঠিক তখনই, যখন $x<-1$ অথবা $x>0$
<svg viewBox="0 0 480 290" width="440" class="anim">
<rect x="36" y="100" width="376" height="80" class="fillC s2" style="stroke:none"/>
<line x1="40" y1="20" x2="40" y2="260" class="grid"/>
<line x1="110" y1="20" x2="110" y2="260" class="grid"/>
<line x1="180" y1="20" x2="180" y2="260" class="grid"/>
<line x1="320" y1="20" x2="320" y2="260" class="grid"/>
<line x1="390" y1="20" x2="390" y2="260" class="grid"/>
<line x1="36" y1="220" x2="412" y2="220" class="grid"/>
<line x1="36" y1="60" x2="412" y2="60" class="grid"/>
<line x1="30" y1="140" x2="424" y2="140" class="axis arrow"/>
<line x1="250" y1="266" x2="250" y2="12" class="axis arrow"/>
<line x1="36" y1="100" x2="412" y2="100" class="dash sC s2"/>
<line x1="36" y1="180" x2="412" y2="180" class="dash sC s2"/>
<text x="418" y="104" class="num tC s2">r = 1</text>
<text x="418" y="184" class="num tC s2">r = −1</text>
<line x1="215" y1="20" x2="215" y2="260" class="dash thin s1"/>
<polyline points="226.7,20.0 227.1,24.7 227.6,29.2 228.2,33.6 228.7,37.8 229.3,41.8 229.8,45.6 230.4,49.3 231.1,52.9 231.7,56.3 232.4,59.6 233.1,62.8 233.9,65.8 234.6,68.7 235.4,71.5 236.3,74.2 237.1,76.8 238.0,79.3 239.0,81.6 240.0,83.9 241.0,86.1 242.1,88.2 243.2,90.3 244.3,92.2 245.5,94.1 246.8,95.9 248.0,97.6 249.4,99.3 250.8,100.9 252.3,102.4 253.8,103.9 255.4,105.3 257.0,106.7 258.7,108.0 260.5,109.3 262.4,110.5 264.3,111.6 266.3,112.7 268.4,113.8 270.6,114.8 272.9,115.8 275.3,116.8 277.7,117.7 280.3,118.6 283.0,119.4 285.7,120.2 288.6,121.0 291.6,121.7 294.8,122.4 298.0,123.1 301.4,123.8 304.9,124.4 308.6,125.0 312.4,125.6 316.4,126.2 320.6,126.7 324.9,127.3 329.4,127.8 334.0,128.2 338.9,128.7 344.0,129.1 349.2,129.6 354.7,130.0 360.4,130.4 366.4,130.8 372.6,131.1 379.0,131.5 385.7,131.8 392.7,132.1 399.9,132.4 407.5,132.7" pathLength="1" class="thick sA draw s3"/>
<polyline points="40.0,148.0 46.6,148.3 53.0,148.6 59.2,149.0 65.1,149.3 70.8,149.7 76.3,150.1 81.5,150.5 86.6,150.9 91.5,151.3 96.1,151.8 100.7,152.2 105.0,152.7 109.2,153.2 113.2,153.8 117.0,154.3 120.8,154.9 124.3,155.4 127.8,156.1 131.1,156.7 134.3,157.3 137.3,158.0 140.3,158.7 143.1,159.5 145.8,160.2 148.5,161.0 151.0,161.9 153.4,162.7 155.8,163.6 158.0,164.6 160.2,165.5 162.3,166.5 164.3,167.6 166.2,168.7 168.0,169.8 169.8,171.0 171.5,172.2 173.2,173.5 174.8,174.8 176.3,176.2 177.8,177.6 179.2,179.1 180.5,180.6 181.8,182.2 183.1,183.9 184.3,185.6 185.5,187.4 186.6,189.3 187.7,191.2 188.7,193.3 189.7,195.4 190.7,197.5 191.6,199.8 192.5,202.2 193.3,204.6 194.2,207.2 194.9,209.8 195.7,212.6 196.4,215.4 197.1,218.4 197.8,221.5 198.5,224.7 199.1,228.1 199.7,231.5 200.3,235.1 200.8,238.9 201.4,242.8 201.9,246.9 202.4,251.1 202.9,255.4 203.3,260.0" pathLength="1" class="thick sA draw s4"/>
<line x1="250" y1="140" x2="408" y2="140" pathLength="1" class="thick sB draw s5"/>
<line x1="180" y1="140" x2="36" y2="140" pathLength="1" class="thick sB draw s5"/>
<line x1="180" y1="180" x2="180" y2="140" class="dash thin s5"/>
<circle cx="250" cy="100" r="4.5" class="fillW s5"/>
<circle cx="180" cy="180" r="4.5" class="fillW s5"/>
<circle cx="250" cy="140" r="4.5" class="fillW s5"/>
<circle cx="180" cy="140" r="4.5" class="fillW s5"/>
<text x="330" y="160" class="num tB b s5" text-anchor="middle">x &gt; 0</text>
<text x="108" y="130" class="num tB b s5" text-anchor="middle">x &lt; −1</text>
<text x="258" y="156" class="num">0</text>
<text x="174" y="133" class="num" text-anchor="end">−1</text>
<text x="430" y="145" class="lbl">x</text>
<text x="262" y="20" class="lbl">r</text>
<text x="215" y="280" class="num s1" text-anchor="middle">x = −1/2</text>
<text x="268" y="62" class="num tA s3">r = 1/(2x+1)</text>
</svg>
:::

::: compare দুই ক্ষেত্রে কী বদলায়
| | $2x+1>0$ | $2x+1<0$ |
|---|---|---|
| $\left\lvert\dfrac{1}{2x+1}\right\rvert$ | $\dfrac{1}{2x+1}$ | $-\dfrac{1}{2x+1}$ |
| $2x+1$ দিয়ে গুণ করলে চিহ্ন | একই থাকে | উল্টে যায় |
| প্রাপ্ত শর্ত | $x>0$ | $x<-1$ |
:::

::: warn
- $\dfrac{1}{2x+1}<1$ থেকে সরাসরি $1<2x+1$ লিখে থেমে গেলে $x<-1$ অংশটি হারিয়ে যায়। চলকযুক্ত রাশি দিয়ে গুণ করার আগে তার চিহ্ন ধরে নাও।
- $-1\leq x\leq0$ হলে সমষ্টি নেই। $x=0$ হলে ধারাটি $1+1+1+\ldots$, $x=-1$ হলে $-1+1-1+\ldots$, আর $x=-\dfrac12$ হলে হর $0$ — ধারাটিই অর্থহীন।
- শুধু $S_\infty=\dfrac1{2x}$ লিখলে উত্তর অসম্পূর্ণ; শর্তটিও লিখতে হবে।
- "$x<-1$ অথবা $x>0$"-কে $0<x<-1$ লেখা যায় না — এমন কোনো সংখ্যাই নেই।
:::

### চলক হরে, না লবে?

চলক হরে থাকলে সমাধান অঞ্চল সাধারণত দুই দিকে ছড়ানো হয়; লবে থাকলে মাঝের একটি ব্যবধি পাওয়া যায়। দুই ধরনেরই একটি করে উদাহরণ দেখো।

::: example অতিরিক্ত উদাহরণ ২
$x$-এর উপর কী শর্ত থাকলে নিচের ধারা দুটির অসীমতক সমষ্টি থাকবে? সমষ্টিও নির্ণয় করো।

(ক) $\dfrac{1}{3x-2}+\dfrac{1}{(3x-2)^2}+\dfrac{1}{(3x-2)^3}+\ldots$

(খ) $1+\dfrac{x-1}{2}+\dfrac{(x-1)^2}{4}+\dfrac{(x-1)^3}{8}+\ldots$

::: sol
**(ক)** $a=\dfrac{1}{3x-2}$, $r=\dfrac{1}{3x-2}$। শর্ত $\left|\dfrac{1}{3x-2}\right|<1$, অর্থাৎ $|3x-2|>1$।

- $3x-2>1$ হলে $3x>3$, বা $x>1$
- $3x-2<-1$ হলে $3x<1$, বা $x<\dfrac13$

$$S_\infty=\frac{\dfrac{1}{3x-2}}{1-\dfrac{1}{3x-2}}=\frac{1}{(3x-2)-1}=\frac{1}{3x-3}=\frac{1}{3(x-1)}$$

**(খ)** $a=1$, $r=\dfrac{x-1}{2}$। শর্ত $\left|\dfrac{x-1}{2}\right|<1$, অর্থাৎ
$$\begin{aligned}
-1 &< \frac{x-1}{2} < 1 \\
-2 &< x-1 < 2 \qquad [2 \text{ দিয়ে গুণ}] \\
-1 &< x < 3 \qquad [1 \text{ যোগ}]
\end{aligned}$$
$$S_\infty=\frac{1}{1-\dfrac{x-1}{2}}=\frac{2}{2-(x-1)}=\frac{2}{3-x}$$

($x=1$ হলে প্রথম পদের পরের সব পদ $0$; সমষ্টি $1$, আর সূত্রেও $\dfrac{2}{3-1}=1$।)

**উত্তর:** (ক) $x<\dfrac13$ অথবা $x>1$; $S_\infty=\dfrac{1}{3(x-1)}$  (খ) $-1<x<3$; $S_\infty=\dfrac{2}{3-x}$
:::
:::

::: fig চিত্র: অতিরিক্ত উদাহরণ ২(খ)-এর সমাধান অঞ্চল — চলক লবে, তাই মাঝের ব্যবধি
<svg viewBox="0 0 490 98" width="470" class="anim">
<rect x="140.0" y="42" width="200.0" height="20" class="fillC s2" style="stroke:none"/>
<line x1="14" y1="62" x2="466" y2="62" class="axis arrow2"/>
<line x1="40.0" y1="58" x2="40.0" y2="66" class="thin"/><text x="40.0" y="86" class="num" text-anchor="middle">−3</text>
<line x1="90.0" y1="58" x2="90.0" y2="66" class="thin"/><text x="90.0" y="86" class="num" text-anchor="middle">−2</text>
<line x1="190.0" y1="58" x2="190.0" y2="66" class="thin"/><text x="190.0" y="86" class="num" text-anchor="middle">0</text>
<line x1="240.0" y1="58" x2="240.0" y2="66" class="thin"/><text x="240.0" y="86" class="num" text-anchor="middle">1</text>
<line x1="290.0" y1="58" x2="290.0" y2="66" class="thin"/><text x="290.0" y="86" class="num" text-anchor="middle">2</text>
<line x1="390.0" y1="58" x2="390.0" y2="66" class="thin"/><text x="390.0" y="86" class="num" text-anchor="middle">4</text>
<line x1="440.0" y1="58" x2="440.0" y2="66" class="thin"/><text x="440.0" y="86" class="num" text-anchor="middle">5</text>
<line x1="140.0" y1="62" x2="340.0" y2="62" pathLength="1" class="thick sC draw s2"/>
<circle cx="140.0" cy="62" r="5" class="fillW s1"/><text x="140.0" y="86" class="num b s1" text-anchor="middle">−1</text>
<circle cx="340.0" cy="62" r="5" class="fillW s1"/><text x="340.0" y="86" class="num b s1" text-anchor="middle">3</text>
<text x="240.0" y="32" class="bn tC s2" text-anchor="middle">−1 &lt; x &lt; 3</text>
<text x="80.0" y="32" class="bn tB s1" text-anchor="middle">বাদ</text>
<text x="400.0" y="32" class="bn tB s1" text-anchor="middle">বাদ</text>
<text x="474" y="67" class="lbl">x</text>
</svg>
:::

### সূত্রগুলো একবার ঝালিয়ে নাও

অনুশীলনীতে যাওয়ার আগে দেখে নাও কোন প্রশ্নে কোন সূত্র লাগবে।

| কী চাওয়া হয়েছে | সূত্র | শর্ত |
|:---|---|---|
| গুণোত্তর ধারার $n$তম পদ | $ar^{n-1}$ | $n\in\mathbb N$ |
| প্রথম $n$ পদের সমষ্টি | $S_n=\dfrac{a(1-r^n)}{1-r}$ | $r\neq1$ ($r<1$ হলে সুবিধাজনক) |
| প্রথম $n$ পদের সমষ্টি | $S_n=\dfrac{a(r^n-1)}{r-1}$ | $r\neq1$ ($r>1$ হলে সুবিধাজনক) |
| অসীমতক সমষ্টি | $S_\infty=\dfrac{a}{1-r}$ | $\lvert r\rvert<1$ |
| আবৃত্ত দশমিকের অনুপাত | $r=\dfrac{1}{10^k}$ | আবৃত্ত অংশে $k$টি অঙ্ক |
| অনুপাত $\dfrac1t$ হলে সমষ্টির শর্ত | $\lvert t\rvert>1$ | $t\neq0$ |
