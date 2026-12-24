## ১৩.২ সমান্তর ধারা: সাধারণ পদ ও সমষ্টি

### সমান্তর ধারা (Arithmetic Series)

::: concept সমান ধাপের সিঁড়ি
সিঁড়ির প্রতিটি ধাপ যদি একই উচ্চতার হয়, তবে যেকোনো ধাপ থেকে পরের ধাপে উঠতে সমান উচ্চতা পেরোতে হয়। সমান্তর ধারার পদগুলোও ঠিক এভাবে সমান ব্যবধানে এগোয়। যেমন $1+3+5+7+9+11$ ধারায় প্রতিবার $2$ যোগ করলেই পরের পদ পাওয়া যায়।
:::

::: fig চিত্র: $1+3+5+7+9+11$ ধারার পদগুলো সংখ্যারেখায় সমান লাফে এগোয়
<svg viewBox="0 0 470 158" width="440" class="anim">
<line x1="20" y1="100" x2="450" y2="100" class="axis arrow"/>
<line x1="30" y1="96" x2="30" y2="104" class="thin"/>
<line x1="64" y1="96" x2="64" y2="104" class="thin"/>
<line x1="98" y1="96" x2="98" y2="104" class="thin"/>
<line x1="132" y1="96" x2="132" y2="104" class="thin"/>
<line x1="166" y1="96" x2="166" y2="104" class="thin"/>
<line x1="200" y1="96" x2="200" y2="104" class="thin"/>
<line x1="234" y1="96" x2="234" y2="104" class="thin"/>
<line x1="268" y1="96" x2="268" y2="104" class="thin"/>
<line x1="302" y1="96" x2="302" y2="104" class="thin"/>
<line x1="336" y1="96" x2="336" y2="104" class="thin"/>
<line x1="370" y1="96" x2="370" y2="104" class="thin"/>
<line x1="404" y1="96" x2="404" y2="104" class="thin"/>
<line x1="438" y1="96" x2="438" y2="104" class="thin"/>
<circle cx="64" cy="100" r="4" class="dot s1"/>
<text x="64" y="124" class="num b s1" text-anchor="middle">1</text>
<path d="M 64 92 A 34 34 0 0 1 132 92" pathLength="1" class="arc draw s2"/>
<text x="98" y="50" class="num tB s2" text-anchor="middle">+2</text>
<circle cx="132" cy="100" r="4" class="dot s3"/>
<text x="132" y="124" class="num b s3" text-anchor="middle">3</text>
<path d="M 132 92 A 34 34 0 0 1 200 92" pathLength="1" class="arc draw s4"/>
<text x="166" y="50" class="num tB s4" text-anchor="middle">+2</text>
<circle cx="200" cy="100" r="4" class="dot s5"/>
<text x="200" y="124" class="num b s5" text-anchor="middle">5</text>
<path d="M 200 92 A 34 34 0 0 1 268 92" pathLength="1" class="arc draw s6"/>
<text x="234" y="50" class="num tB s6" text-anchor="middle">+2</text>
<circle cx="268" cy="100" r="4" class="dot s7"/>
<text x="268" y="124" class="num b s7" text-anchor="middle">7</text>
<path d="M 268 92 A 34 34 0 0 1 336 92" pathLength="1" class="arc draw s8"/>
<text x="302" y="50" class="num tB s8" text-anchor="middle">+2</text>
<circle cx="336" cy="100" r="4" class="dot s9"/>
<text x="336" y="124" class="num b s9" text-anchor="middle">9</text>
<path d="M 336 92 A 34 34 0 0 1 404 92" pathLength="1" class="arc draw s10"/>
<text x="370" y="50" class="num tB s10" text-anchor="middle">+2</text>
<circle cx="404" cy="100" r="4" class="dot s11"/>
<text x="404" y="124" class="num b s11" text-anchor="middle">11</text>
<text x="64" y="146" class="bn small tA s1" text-anchor="middle">প্রথম পদ</text>
<text x="404" y="146" class="bn small tA s11" text-anchor="middle">শেষ পদ</text>
<text x="234" y="24" class="bn tB s11" text-anchor="middle">প্রতি লাফ সমান, d = 2</text>
</svg>
:::

::: formula সমান্তর ধারা ও সাধারণ অন্তর
কোনো ধারার **যেকোনো** পাশাপাশি দুইটি পদের পার্থক্য সবসময় সমান হলে ধারাটিকে **সমান্তর ধারা** বলে। এই সমান পার্থক্যই **সাধারণ অন্তর** (common difference):

$$\text{সাধারণ অন্তর} = \text{যেকোনো পদ} - \text{তার ঠিক আগের পদ}$$

সাধারণত প্রথম পদকে $a$ এবং সাধারণ অন্তরকে $d$ দিয়ে প্রকাশ করা হয়। তখন ধারাটি

$$a+(a+d)+(a+2d)+(a+3d)+\cdots$$
:::

::: example উদাহরণ ১
$1+3+5+7+9+11$ ধারাটি সমান্তর কি না যাচাই করো।

::: sol
প্রতিটি পদ থেকে তার আগের পদ বিয়োগ করি।

$$\begin{aligned}
\text{দ্বিতীয় পদ}-\text{প্রথম পদ} &= 3-1=2 \\
\text{তৃতীয় পদ}-\text{দ্বিতীয় পদ} &= 5-3=2 \\
\text{চতুর্থ পদ}-\text{তৃতীয় পদ} &= 7-5=2 \\
\text{পঞ্চম পদ}-\text{চতুর্থ পদ} &= 9-7=2 \\
\text{ষষ্ঠ পদ}-\text{পঞ্চম পদ} &= 11-9=2
\end{aligned}$$

সব কটি বিয়োগফল সমান।

**উত্তর:** ধারাটি একটি সমান্তর ধারা, যার প্রথম পদ $a=1$ এবং সাধারণ অন্তর $d=2$।
:::
:::

::: cards সাধারণ অন্তরের চিহ্ন দেখে ধারার চেহারা
- **$d>0$: পদ বাড়ে**
  $1+4+7+10+\cdots$; এখানে $d=4-1=3$
- **$d<0$: পদ কমে**
  $20+17+14+11+\cdots$; এখানে $d=17-20=-3$
- **$d=0$: সব পদ সমান**
  $5+5+5+5+\cdots$; এখানে $d=5-5=0$
:::

::: warn
- সাধারণ অন্তর বের করতে সবসময় **পরের পদ থেকে আগের পদ** বিয়োগ করো। $20+17+14+\cdots$ ধারায় $d=-3$, $3$ নয়।
- শুধু প্রথম দুই পদের পার্থক্য দেখে ধারাটিকে সমান্তর বলা যায় না। $1+3+9+27$ ধারায় $3-1=2$, কিন্তু $9-3=6$; তাই এটি সমান্তর নয়।
:::

### সসীম ও অসীম ধারা

::: compare পদসংখ্যা অনুসারে দুই রকম ধারা
| বৈশিষ্ট্য | সসীম বা সান্ত ধারা (Finite Series) | অসীম বা অনন্ত ধারা (Infinite Series) |
|---|---|---|
| পদসংখ্যা | নির্দিষ্ট | নির্দিষ্ট নয়, পদ চলতেই থাকে |
| শেষ পদ | আছে | নেই |
| লেখার ধরন | শেষ পদে গিয়ে থামে | শেষে $+\cdots$ থাকে |
| উদাহরণ | $1+3+5+7+9+11$ | $1+4+7+10+\cdots$ |
:::

$1+2+3+\cdots+99$ ধারার মাঝখানে $\cdots$ আছে, কিন্তু শেষ পদ $99$ দেওয়া আছে। তাই এটি সসীম ধারা।

### সমান্তর ধারার সাধারণ পদ নির্ণয়

::: concept কতবার $d$ যোগ হয়েছে, গুনে দেখো
প্রথম পদে পৌঁছাতে কোনো $d$ যোগ করতে হয় না। দ্বিতীয় পদে যেতে $1$ বার, তৃতীয় পদে যেতে $2$ বার, চতুর্থ পদে যেতে $3$ বার $d$ যোগ হয়। অর্থাৎ পদের ক্রমিক সংখ্যা যত, $d$ যোগ হয় তার চেয়ে **একবার কম**।
:::

::: fig চিত্র: $n$ তম পদে একটি $a$ এবং $(n-1)$টি $d$ থাকে
<svg viewBox="0 0 510 238" width="470" class="anim">
<line x1="20" y1="210" x2="470" y2="210" class="axis"/>
<rect x="30" y="166" width="46" height="44" class="fillA sA s1"/>
<text x="53" y="193" class="lbl s1" text-anchor="middle">a</text>
<text x="53" y="228" class="bn small s1" text-anchor="middle">১ম পদ</text>
<text x="53" y="157" class="lbl s1" text-anchor="middle">a</text>
<rect x="106" y="166" width="46" height="44" class="fillA sA s2"/>
<text x="129" y="193" class="lbl s2" text-anchor="middle">a</text>
<rect x="106" y="142" width="46" height="24" class="fillB sB s2"/>
<text x="129" y="159" class="lbl s2" text-anchor="middle">d</text>
<text x="129" y="228" class="bn small s2" text-anchor="middle">২য় পদ</text>
<text x="129" y="133" class="lbl s2" text-anchor="middle">a+d</text>
<rect x="182" y="166" width="46" height="44" class="fillA sA s3"/>
<text x="205" y="193" class="lbl s3" text-anchor="middle">a</text>
<rect x="182" y="142" width="46" height="24" class="fillB sB s3"/>
<text x="205" y="159" class="lbl s3" text-anchor="middle">d</text>
<rect x="182" y="118" width="46" height="24" class="fillB sB s3"/>
<text x="205" y="135" class="lbl s3" text-anchor="middle">d</text>
<text x="205" y="228" class="bn small s3" text-anchor="middle">৩য় পদ</text>
<text x="205" y="109" class="lbl s3" text-anchor="middle">a+<tspan class="num">2</tspan>d</text>
<rect x="258" y="166" width="46" height="44" class="fillA sA s4"/>
<text x="281" y="193" class="lbl s4" text-anchor="middle">a</text>
<rect x="258" y="142" width="46" height="24" class="fillB sB s4"/>
<text x="281" y="159" class="lbl s4" text-anchor="middle">d</text>
<rect x="258" y="118" width="46" height="24" class="fillB sB s4"/>
<text x="281" y="135" class="lbl s4" text-anchor="middle">d</text>
<rect x="258" y="94" width="46" height="24" class="fillB sB s4"/>
<text x="281" y="111" class="lbl s4" text-anchor="middle">d</text>
<text x="281" y="228" class="bn small s4" text-anchor="middle">৪র্থ পদ</text>
<text x="281" y="85" class="lbl s4" text-anchor="middle">a+<tspan class="num">3</tspan>d</text>
<text x="342" y="190" class="num big s5" text-anchor="middle">…</text>
<rect x="368" y="166" width="46" height="44" class="fillA sA s6"/>
<text x="391" y="193" class="lbl s6" text-anchor="middle">a</text>
<rect x="368" y="142" width="46" height="24" class="fillB sB s6"/>
<text x="391" y="159" class="lbl s6" text-anchor="middle">d</text>
<rect x="368" y="118" width="46" height="24" class="fillB sB s6"/>
<text x="391" y="135" class="lbl s6" text-anchor="middle">d</text>
<text x="391" y="112" class="num big s6" text-anchor="middle">⋮</text>
<rect x="368" y="70" width="46" height="24" class="fillB sB s6"/>
<text x="391" y="87" class="lbl s6" text-anchor="middle">d</text>
<rect x="368" y="46" width="46" height="24" class="fillB sB s6"/>
<text x="391" y="63" class="lbl s6" text-anchor="middle">d</text>
<text x="391" y="228" class="bn small s6" text-anchor="middle">n তম পদ</text>
<text x="391" y="37" class="lbl s6" text-anchor="middle">a+(n−<tspan class="num">1</tspan>)d</text>
<line x1="426" y1="48" x2="426" y2="164" class="arrow2 sB s7"/>
<text x="434" y="111.0" class="bn tB s7" text-anchor="start">(n−1)টি d</text>
</svg>
:::

প্রথম পদ $a$ ও সাধারণ অন্তর $d$ হলে,

$$\begin{aligned}
\text{প্রথম পদ} &= a = a+(1-1)d \\
\text{দ্বিতীয় পদ} &= a+d = a+(2-1)d \\
\text{তৃতীয় পদ} &= a+2d = a+(3-1)d \\
\text{চতুর্থ পদ} &= a+3d = a+(4-1)d
\end{aligned}$$

প্রতি ক্ষেত্রে $d$-এর সহগ পদের ক্রমিক সংখ্যার চেয়ে $1$ কম। তাই $n$ তম পদেও একই ধরন থাকবে।

::: formula সমান্তর ধারার সাধারণ পদ
প্রথম পদ $a$ এবং সাধারণ অন্তর $d$ হলে

$$n \text{ তম পদ} = a+(n-1)d$$

এই $n$ তম পদকেই ধারাটির **সাধারণ পদ** বলে। এখানে $n=1,2,3,4,\ldots$ বসালে একে একে প্রতিটি পদ পাওয়া যায়।
:::

**একটি প্রয়োগ:** $a=3$ ও $d=2$ হলে $n$ তম পদ $=3+(n-1)\times 2=3+2n-2=2n+1$। এবার $n=1,2,3,4$ বসালে পদগুলো $3,5,7,9$; ধারাটি $3+5+7+9+\cdots$।

::: tip সাধারণ পদ দেখেই $d$ চেনা
$a+(n-1)d=dn+(a-d)$, তাই সরল করা সাধারণ পদে $n$-এর সহগই $d$। যেমন $n$ তম পদ $2n+1$ হলে $d=2$, আর $n=1$ বসিয়ে $a=3$।
:::

::: warn
$n$ তম পদ $a+nd$ নয়, $a+(n-1)d$। দ্রুত যাচাই: সূত্রে $n=1$ বসালে যেন $a$-ই আসে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৫১)
একটি সমান্তর ধারার প্রথম পদ $5$ এবং সাধারণ অন্তর $7$। ধারাটির প্রথম ছয়টি পদ, $22$ তম পদ, $r$ তম পদ এবং $(2p+1)$ তম পদ নির্ণয় করো।

::: sol
এখানে $a=5$, $d=7$ এবং $n$ তম পদ $=a+(n-1)d$।

**প্রথম ছয়টি পদ:** প্রথম পদ $5$; এরপর প্রতিবার $7$ যোগ করি।

$$5,\quad 5+7=12,\quad 12+7=19,\quad 19+7=26,\quad 26+7=33,\quad 33+7=40$$

**$22$ তম পদ:**
$$\begin{aligned}
5+(22-1)\times 7 &= 5+21\times 7 \\
&= 5+147 \\
&= 152
\end{aligned}$$

**$r$ তম পদ:** $n=r$ বসিয়ে
$$\begin{aligned}
5+(r-1)\times 7 &= 5+7r-7 \\
&= 7r-2
\end{aligned}$$

**$(2p+1)$ তম পদ:** $n=2p+1$ বসিয়ে
$$\begin{aligned}
5+(2p+1-1)\times 7 &= 5+2p\times 7 \\
&= 14p+5
\end{aligned}$$

**যাচাই:** $7r-2$-এ $r=6$ বসালে $40$, যা ষষ্ঠ পদের সমান।

**উত্তর:** প্রথম ছয়টি পদ $5,12,19,26,33,40$; $22$ তম পদ $152$; $r$ তম পদ $7r-2$; $(2p+1)$ তম পদ $14p+5$।
:::
:::

::: steps কোনো সংখ্যা ধারার কততম পদ, তা বের করার ধাপ
1. **$a$ ও $d$ লেখো:** পার্থক্যগুলো সমান কি না দেখে নাও।
2. **সমীকরণ গড়ো:** $a+(n-1)d=$ দেওয়া সংখ্যা।
3. **$n$ বের করো:** সমীকরণটি সমাধান করো।
4. **যাচাই করো:** $n$ অবশ্যই ধনাত্মক পূর্ণসংখ্যা হবে; না হলে সংখ্যাটি ধারার পদ নয়।
:::

::: example উদাহরণ ২
$5+8+11+14+\cdots$ ধারাটির কোন পদ $383$?

::: sol
প্রথম পদ $a=5$ এবং $8-5=11-8=14-11=3$। সুতরাং এটি সমান্তর ধারা, যার $d=3$।

ধরি, $n$ তম পদ $=383$।

$$\begin{aligned}
a+(n-1)d &= 383 \\
\text{বা, } 5+(n-1)\times 3 &= 383 \\
\text{বা, } 5+3n-3 &= 383 \\
\text{বা, } 3n+2 &= 383 \\
\text{বা, } 3n &= 381 \\
\therefore n &= 127
\end{aligned}$$

**যাচাই:** $5+126\times 3=5+378=383$।

**উত্তর:** ধারাটির $127$ তম পদ $383$।
:::
:::

::: example অতিরিক্ত উদাহরণ ৪: সংখ্যাটি কি আদৌ ধারার পদ?
$5+8+11+14+\cdots$ ধারাটির কোনো পদ কি $201$ হতে পারে?

::: sol
এখানে $n$ তম পদ $=5+(n-1)\times 3=3n+2$। যদি $3n+2=201$ হয়, তবে $3n=199$, অর্থাৎ $n=\dfrac{199}{3}=66\dfrac13$।

পদের ক্রমিক সংখ্যা ভগ্নাংশ হতে পারে না।

**উত্তর:** না, $201$ এই ধারার কোনো পদ নয়।
:::
:::

::: example অতিরিক্ত উদাহরণ ৫: দুইটি পদ থেকে ধারা গঠন
একটি সমান্তর ধারার $5$ তম পদ $19$ এবং $12$ তম পদ $47$। ধারাটি নির্ণয় করো।

::: sol
প্রথম পদ $a$ ও সাধারণ অন্তর $d$ হলে,

$$\begin{aligned}
a+4d &= 19 \quad\ldots (1) \\
a+11d &= 47 \quad\ldots (2)
\end{aligned}$$

$(2)$ থেকে $(1)$ বিয়োগ করে $7d=28$, অর্থাৎ $d=4$।

$(1)$-এ $d=4$ বসিয়ে $a=19-16=3$।

**উত্তর:** ধারাটি $3+7+11+15+\cdots$
:::
:::
