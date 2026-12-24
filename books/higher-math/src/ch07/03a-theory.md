## ৭.৩ পৌনঃপুনিক দশমিকের ভগ্নাংশে রূপান্তর ও চলকযুক্ত গুণোত্তর ধারা

$|r|<1$ হলে অসীম গুণোত্তর ধারার সমষ্টি $S_\infty=\dfrac{a}{1-r}$ — এই একটি সূত্রের দুটি বড় ব্যবহার এখন দেখবে। প্রথমত, যে দশমিকের অঙ্ক কখনো শেষ হয় না, তাকে ঠিকঠাক ভগ্নাংশে লেখা। দ্বিতীয়ত, ধারার ভেতরে $x$ থাকলে $x$-এর কোন কোন মানে সমষ্টি পাওয়া যাবে, তা বের করা।

### পৌনঃপুনিক দশমিক আসলে একটি অসীম গুণোত্তর ধারা

::: concept আবৃত্ত অংশটিকে টুকরো টুকরো করে দেখো
$0.\dot1\dot2=0.121212\ldots$ সংখ্যাটিতে $12$ বারবার ফিরে আসে। প্রতিটি $12$-কে আলাদা করে তুলে নিলে পাওয়া যায়
$$0.12+0.0012+0.000012+\cdots$$
প্রতিবার $12$ দুই ঘর করে ডানে সরে যাচ্ছে, অর্থাৎ আগের পদের $\dfrac{1}{100}$ গুণ হচ্ছে। তাই এটি একটি গুণোত্তর ধারা, যার $r=0.01$। পদ অসীমসংখ্যক, কিন্তু $|r|<1$ বলে সমষ্টি একটি নির্দিষ্ট সংখ্যা — আর সেটিই আমাদের ভগ্নাংশ।
:::

::: fig চিত্র: $0.\dot1\dot2$ ভেঙে অসীম গুণোত্তর ধারার পদ বের করা
<svg viewBox="0 0 520 206" width="500" class="anim">
<text x="118" y="40" class="num b" text-anchor="middle">0</text>
<text x="164" y="40" class="num b" text-anchor="middle">.</text>
<rect x="191" y="18" width="38" height="32" rx="6" class="fillA sA"/>
<text x="210" y="40" class="num b" text-anchor="middle">1</text>
<rect x="237" y="18" width="38" height="32" rx="6" class="fillA sA"/>
<text x="256" y="40" class="num b" text-anchor="middle">2</text>
<rect x="283" y="18" width="38" height="32" rx="6" class="fillB sB"/>
<text x="302" y="40" class="num b" text-anchor="middle">1</text>
<rect x="329" y="18" width="38" height="32" rx="6" class="fillB sB"/>
<text x="348" y="40" class="num b" text-anchor="middle">2</text>
<rect x="375" y="18" width="38" height="32" rx="6" class="fillC sC"/>
<text x="394" y="40" class="num b" text-anchor="middle">1</text>
<rect x="421" y="18" width="38" height="32" rx="6" class="fillC sC"/>
<text x="440" y="40" class="num b" text-anchor="middle">2</text>
<text x="474" y="40" class="num" text-anchor="middle">…</text>
<text x="12" y="94" class="bn tA s1">১ম পদ</text>
<text x="118" y="94" class="num  s1" text-anchor="middle">0</text>
<text x="164" y="94" class="num s1" text-anchor="middle">.</text>
<rect x="191" y="72" width="38" height="32" rx="6" class="fillA sA s1"/>
<text x="210" y="94" class="num tA b s1" text-anchor="middle">1</text>
<rect x="237" y="72" width="38" height="32" rx="6" class="fillA sA s1"/>
<text x="256" y="94" class="num tA b s1" text-anchor="middle">2</text>
<text x="12" y="140" class="bn tB s2">২য় পদ</text>
<text x="118" y="140" class="num  s2" text-anchor="middle">0</text>
<text x="164" y="140" class="num s2" text-anchor="middle">.</text>
<text x="210" y="140" class="num  s2" text-anchor="middle">0</text>
<text x="256" y="140" class="num  s2" text-anchor="middle">0</text>
<rect x="283" y="118" width="38" height="32" rx="6" class="fillB sB s2"/>
<text x="302" y="140" class="num tB b s2" text-anchor="middle">1</text>
<rect x="329" y="118" width="38" height="32" rx="6" class="fillB sB s2"/>
<text x="348" y="140" class="num tB b s2" text-anchor="middle">2</text>
<text x="12" y="186" class="bn tC s3">৩য় পদ</text>
<text x="118" y="186" class="num  s3" text-anchor="middle">0</text>
<text x="164" y="186" class="num s3" text-anchor="middle">.</text>
<text x="210" y="186" class="num  s3" text-anchor="middle">0</text>
<text x="256" y="186" class="num  s3" text-anchor="middle">0</text>
<text x="302" y="186" class="num  s3" text-anchor="middle">0</text>
<text x="348" y="186" class="num  s3" text-anchor="middle">0</text>
<rect x="375" y="164" width="38" height="32" rx="6" class="fillC sC s3"/>
<text x="394" y="186" class="num tC b s3" text-anchor="middle">1</text>
<rect x="421" y="164" width="38" height="32" rx="6" class="fillC sC s3"/>
<text x="440" y="186" class="num tC b s3" text-anchor="middle">2</text>
<path d="M282 88 h46 v24" class="hl arrow s2"/>
<text x="336" y="92" class="num tB s2">× 0.01</text>
<path d="M374 134 h46 v24" class="hl arrow s3"/>
<text x="428" y="138" class="num tB s3">× 0.01</text>
</svg>
:::

::: formula পৌনঃপুনিক দশমিক থেকে ভগ্নাংশ
প্রথম আবৃত্ত টুকরোর স্থানীয় মান $a$ এবং আবৃত্ত অংশে $k$টি অঙ্ক থাকলে $r=\dfrac{1}{10^k}$, আর

$$\text{আবৃত্ত অংশের মান}=S_\infty=\frac{a}{1-r}$$

$k\geq 1$ বলে সব সময় $0<r<1$; তাই সমষ্টি সব সময়ই থাকে।
:::

$r$ কত হবে তা ঠিক করে দেয় শুধু আবৃত্ত অংশের *অঙ্কসংখ্যা* — অঙ্কগুলো কী, তাতে কিছু যায় আসে না।

::: cards আবৃত্ত অঙ্কের সংখ্যা দেখে $r$
- **একটি অঙ্ক আবৃত্ত**
  $r=0.1$, তাই $1-r=0.9$। যেমন $0.\dot5$
- **দুটি অঙ্ক আবৃত্ত**
  $r=0.01$, তাই $1-r=0.99$। যেমন $0.\dot1\dot2$
- **তিনটি অঙ্ক আবৃত্ত**
  $r=0.001$, তাই $1-r=0.999$। যেমন $1.\dot23\dot1$
:::

::: steps পৌনঃপুনিক দশমিককে ভগ্নাংশে বদলানোর ধাপ
1. **খুলে লেখো:** আবৃত্ত অংশ অন্তত তিনবার লিখে দশমিকটি প্রসারিত করো।
2. **ভাগ করো:** যা আবৃত্ত নয় (পূর্ণ অংশ ও অনাবৃত্ত দশমিক অঙ্ক), তা আলাদা রাখো।
3. **ধারা লেখো:** বাকি অংশকে অসীম গুণোত্তর ধারা হিসেবে লিখে $a$ ও $r$ চিহ্নিত করো।
4. **সূত্র বসাও:** ধারার সমষ্টি $\dfrac{a}{1-r}$ বের করো।
5. **জোড়া দাও:** আলাদা রাখা অংশ যোগ করে লঘিষ্ঠ আকারে লেখো।
:::

::: example উদাহরণ ৩
সাধারণ ভগ্নাংশে রূপান্তর করো: (ক) $0.\dot5$  (খ) $0.\dot1\dot2$  (গ) $1.\dot23\dot1$

::: sol
**(ক)** $0.\dot5=0.555\ldots=0.5+0.05+0.005+\cdots$

এখানে $a=0.5$ এবং $r=\dfrac{0.05}{0.5}=0.1$, আর $|r|<1$।
$$0.\dot5=\frac{a}{1-r}=\frac{0.5}{1-0.1}=\frac{0.5}{0.9}=\frac59$$

**(খ)** $0.\dot1\dot2=0.121212\ldots=0.12+0.0012+0.000012+\cdots$

এখানে $a=0.12$ এবং $r=\dfrac{0.0012}{0.12}=0.01$, আর $|r|<1$।
$$0.\dot1\dot2=\frac{0.12}{1-0.01}=\frac{0.12}{0.99}=\frac{12}{99}=\frac{4}{33}$$

**(গ)** পূর্ণ অংশ $1$ আবৃত্ত নয়, তাই সেটি আলাদা থাকবে।
$$1.\dot23\dot1=1.231231231\ldots=1+(0.231+0.000231+0.000000231+\cdots)$$

বন্ধনীর ভেতরের ধারায় $a=0.231$ এবং $r=\dfrac{0.000231}{0.231}=0.001$, আর $|r|<1$।
$$\begin{aligned}
1.\dot23\dot1 &= 1+\frac{0.231}{1-0.001} = 1+\frac{0.231}{0.999} \\
&= 1+\frac{231}{999} = 1+\frac{77}{333} \\
&= \frac{333+77}{333} = \frac{410}{333}
\end{aligned}$$

**উত্তর:** (ক) $\dfrac59$  (খ) $\dfrac{4}{33}$  (গ) $\dfrac{410}{333}$
:::
:::

::: tip উত্তর মেলানোর সহজ উপায়
পূর্ণ অংশ $0$ এবং দশমিক বিন্দুর ঠিক পর থেকেই আবৃত্তি শুরু হলে (লঘিষ্ঠ করার আগে) লব হয় আবৃত্ত সংখ্যাটি, আর হর হয় যত অঙ্ক আবৃত্ত ততগুলো $9$। কারণ আবৃত্ত সংখ্যাটি $B$ এবং তার অঙ্ক $k$টি হলে
$$\frac{a}{1-r}=\frac{\dfrac{B}{10^k}}{1-\dfrac{1}{10^k}}=\frac{B}{10^k-1}$$
আর $10^k-1$ মানে $9,\ 99,\ 999,\ldots$। যেমন $0.\dot1\dot2=\dfrac{12}{99}$। পূর্ণ অংশ থাকলে সেটি পরে যোগ হবে: $1.\dot23\dot1=1+\dfrac{231}{999}$। প্রশ্নে ধারার সাহায্যে করতে বললে অবশ্যই ধারা, $a$ ও $r$ দেখাবে; এই নিয়মে শুধু উত্তর মিলিয়ে নেবে।
:::

### দশমিক বিন্দুর পরে অনাবৃত্ত অঙ্ক থাকলে

::: concept আগে থামো, তারপর ধারা শুরু করো
$0.1\dot6=0.1666\ldots$ সংখ্যায় $1$ একবারই এসেছে, শুধু $6$ ঘুরে ঘুরে আসছে। তাই $0.1$-কে আলাদা করে রাখো। ধারা শুরু হবে প্রথম আবৃত্ত অঙ্কের *স্থানীয় মান* থেকে: $0.06+0.006+0.0006+\cdots$। এখানে $a=0.06$, $0.6$ নয়।
:::

::: example অতিরিক্ত উদাহরণ ১
অসীম গুণোত্তর ধারার সাহায্যে সাধারণ ভগ্নাংশে প্রকাশ করো: (ক) $0.1\dot6$  (খ) $2.4\dot1\dot8$

::: sol
**(ক)** $0.1\dot6=0.1666\ldots=0.1+(0.06+0.006+0.0006+\cdots)$

বন্ধনীর ধারায় $a=0.06$, $r=\dfrac{0.006}{0.06}=0.1$।
$$\begin{aligned}
0.1\dot6 &= 0.1+\frac{0.06}{1-0.1} = \frac{1}{10}+\frac{0.06}{0.9} \\
&= \frac{1}{10}+\frac{6}{90} = \frac{9+6}{90} \\
&= \frac{15}{90} = \frac16
\end{aligned}$$

**(খ)** $2.4\dot1\dot8=2.4181818\ldots=2.4+(0.018+0.00018+0.0000018+\cdots)$

বন্ধনীর ধারায় $a=0.018$, $r=\dfrac{0.00018}{0.018}=0.01$।
$$\begin{aligned}
2.4\dot1\dot8 &= 2.4+\frac{0.018}{1-0.01} = \frac{24}{10}+\frac{0.018}{0.99} \\
&= \frac{12}{5}+\frac{18}{990} = \frac{12}{5}+\frac{1}{55} \\
&= \frac{132+1}{55} = \frac{133}{55}
\end{aligned}$$

**যাচাই:** $1\div6=0.1666\ldots$ এবং $133\div55=2.41818\ldots$ ✓

**উত্তর:** (ক) $\dfrac16$  (খ) $\dfrac{133}{55}$
:::
:::

::: compare অনাবৃত্ত অংশ আলাদা করা
| সংখ্যা | আলাদা রাখবে | $a$ | $r$ | ভগ্নাংশ |
|---|---|---|---|---|
| $0.\dot5$ | কিছু নেই | $0.5$ | $0.1$ | $\dfrac59$ |
| $0.1\dot6$ | $0.1$ | $0.06$ | $0.1$ | $\dfrac16$ |
| $1.\dot23\dot1$ | $1$ | $0.231$ | $0.001$ | $\dfrac{410}{333}$ |
| $2.4\dot1\dot8$ | $2.4$ | $0.018$ | $0.01$ | $\dfrac{133}{55}$ |
:::

::: warn
- $1.\dot23\dot1$-এ ফোঁটা আছে $2$ ও শেষের $1$-এর উপর; মানে *মাঝের $3$-সহ* পুরো $231$ আবৃত্ত। শুধু ফোঁটা দেওয়া অঙ্ক দুটি আবৃত্ত — এমন ভাবা ভুল।
- $r$ ঠিক হয় আবৃত্ত অঙ্কের সংখ্যা দিয়ে, দশমিকের পরের মোট অঙ্কসংখ্যা দিয়ে নয়। $2.4\dot1\dot8$-এ দশমিকের পর তিনটি অঙ্ক, কিন্তু আবৃত্ত দুটি; তাই $r=0.01$।
- শেষে আলাদা রাখা অংশটি যোগ করতে ভুলো না।
:::
