## ১.৪ আবৃত্ত দশমিক ভগ্নাংশকে সাধারণ ভগ্নাংশে পরিবর্তন

ভগ্নাংশ থেকে আবৃত্ত দশমিক পেতে ভাগ করতে হয়। এবার উল্টো পথ: $0.\dot3$ দেওয়া থাকলে $\dfrac13$ কীভাবে ফিরে পাবে? অসুবিধা একটাই, দশমিকের পরের অঙ্কগুলো কখনো শেষ হয় না। তাই এমন কৌশল চাই, যাতে ওই অসীম অংশটি পুরোপুরি বাদ যায়।

### মূল কৌশল: গুণ করো, তারপর বিয়োগ করো

::: concept অসীম লেজ কেটে ফেলা
আবৃত্ত দশমিকের দশমিক বিন্দুর পরের অংশকে একটি অসীম *লেজ* ভাবো। $x=0.3333\ldots$ হলে $10x=3.3333\ldots$। দুটি সংখ্যার পূর্ণ অংশ আলাদা, কিন্তু লেজ হুবহু এক: দুটিতেই $.3333\ldots$।

সমান জিনিস থেকে সমান জিনিস বিয়োগ করলে থাকে $0$। তাই $10x$ থেকে $x$ বিয়োগ করলে লেজ মিলিয়ে যায়, থাকে শুধু একটি পূর্ণসংখ্যা।
:::

::: fig চিত্র: $10x-x$ করলে সমান লেজ দুটি কেটে যায় ($x=0.\dot3$)
<svg viewBox="0 0 430 190" width="410" class="anim">
<rect x="190" y="16" width="196" height="80" rx="8" class="fillC sC s3"/>
<text x="112" y="46" class="num big s1" text-anchor="end">10<tspan font-style="italic" font-family="KaTeX_Math">x</tspan></text>
<text x="130" y="46" class="num big s1" text-anchor="middle">=</text>
<text x="160" y="46" class="num big b tB s1" text-anchor="middle">3</text>
<text x="178" y="46" class="num big s1" text-anchor="middle">.</text>
<text x="208" y="46" class="num big tC s1" text-anchor="middle">3</text>
<text x="238" y="46" class="num big tC s1" text-anchor="middle">3</text>
<text x="268" y="46" class="num big tC s1" text-anchor="middle">3</text>
<text x="298" y="46" class="num big tC s1" text-anchor="middle">3</text>
<text x="328" y="46" class="num big tC s1" text-anchor="middle">3</text>
<text x="370" y="46" class="num big tC s1" text-anchor="middle">…</text>
<text x="112" y="82" class="num big s2" text-anchor="end"><tspan font-style="italic" font-family="KaTeX_Math">x</tspan></text>
<text x="130" y="82" class="num big s2" text-anchor="middle">=</text>
<text x="160" y="82" class="num big b tB s2" text-anchor="middle">0</text>
<text x="178" y="82" class="num big s2" text-anchor="middle">.</text>
<text x="208" y="82" class="num big tC s2" text-anchor="middle">3</text>
<text x="238" y="82" class="num big tC s2" text-anchor="middle">3</text>
<text x="268" y="82" class="num big tC s2" text-anchor="middle">3</text>
<text x="298" y="82" class="num big tC s2" text-anchor="middle">3</text>
<text x="328" y="82" class="num big tC s2" text-anchor="middle">3</text>
<text x="370" y="82" class="num big tC s2" text-anchor="middle">…</text>
<text x="60" y="82" class="num s2" text-anchor="middle">(−)</text>
<line x1="200" y1="86" x2="216" y2="28" pathLength="1" class="hl thin s4"/>
<line x1="230" y1="86" x2="246" y2="28" pathLength="1" class="hl thin s4"/>
<line x1="260" y1="86" x2="276" y2="28" pathLength="1" class="hl thin s4"/>
<line x1="290" y1="86" x2="306" y2="28" pathLength="1" class="hl thin s4"/>
<line x1="320" y1="86" x2="336" y2="28" pathLength="1" class="hl thin s4"/>
<line x1="50" y1="108" x2="390" y2="108" pathLength="1" class="s5"/>
<text x="112" y="134" class="num big s5" text-anchor="end">9<tspan font-style="italic" font-family="KaTeX_Math">x</tspan></text>
<text x="130" y="134" class="num big s5" text-anchor="middle">=</text>
<text x="160" y="134" class="num big b tB s5" text-anchor="middle">3</text>
<text x="178" y="134" class="num big s5" text-anchor="middle">.</text>
<text x="208" y="134" class="num big  s5" text-anchor="middle">0</text>
<text x="238" y="134" class="num big  s5" text-anchor="middle">0</text>
<text x="268" y="134" class="num big  s5" text-anchor="middle">0</text>
<text x="298" y="134" class="num big  s5" text-anchor="middle">0</text>
<text x="328" y="134" class="num big  s5" text-anchor="middle">0</text>
<text x="370" y="134" class="num big  s5" text-anchor="middle">…</text>
<text x="215" y="170" class="bn tC b s6" text-anchor="middle">একই লেজ কেটে গেল — পড়ে থাকল পূর্ণসংখ্যা 3</text>
</svg>
:::

ছবি থেকে $9x=3$, অর্থাৎ $x=\dfrac39=\dfrac13$। সব আবৃত্ত দশমিকে একই কাজ চলে; শুধু ঠিক করতে হয় কোন দুটি গুণফল নিলে লেজ মিলবে।

::: steps গুণ-বিয়োগ পদ্ধতির ধাপ
1. **প্রথম গুণ:** দশমিক বিন্দুর পরে মোট যতগুলো অঙ্ক (অনাবৃত্ত ও আবৃত্ত মিলিয়ে, আবৃত্ত অংশ একবার ধরে), $1$ এর ডানে ততগুলো $0$ বসিয়ে গুণ করো।
2. **দ্বিতীয় গুণ:** দশমিক বিন্দুর পরে যতগুলো *অনাবৃত্ত* অঙ্ক, $1$ এর ডানে ততগুলো $0$ বসিয়ে গুণ করো। অনাবৃত্ত অঙ্ক না থাকলে গুণক $1$।
3. **বিয়োগ:** প্রথম গুণফল থেকে দ্বিতীয় গুণফল বিয়োগ করো। লেজ কেটে গিয়ে ডানপক্ষে পূর্ণসংখ্যা থাকবে।
4. **ভাগ ও লঘিষ্ঠকরণ:** দুই গুণকের বিয়োগফল দিয়ে ভাগ করো, তারপর ভগ্নাংশটি লঘিষ্ঠ করো।
:::

::: example উদাহরণ ৪
$0.\dot3$, $0.\dot2\dot4$ এবং $42.34\dot7\dot8$ কে সাধারণ ভগ্নাংশে প্রকাশ করো।

::: sol
**প্রথম সংখ্যা:** ধরি, $x=0.\dot3$। বিন্দুর পরে অঙ্ক $1$টি, অনাবৃত্ত অঙ্ক নেই। তাই গুণক $10$ ও $1$।

$$\begin{array}{rcr}
10x &=& 3.3333\ldots \\
x &=& 0.3333\ldots \\ \hline
9x &=& 3\phantom{.3333\ldots}
\end{array}$$

$$\therefore x=\frac39=\frac13$$

**দ্বিতীয় সংখ্যা:** ধরি, $x=0.\dot2\dot4$। বিন্দুর পরে অঙ্ক $2$টি, অনাবৃত্ত অঙ্ক নেই। তাই গুণক $100$ ও $1$।

$$\begin{array}{rcr}
100x &=& 24.242424\ldots \\
x &=& 0.242424\ldots \\ \hline
99x &=& 24\phantom{.242424\ldots}
\end{array}$$

$$\therefore x=\frac{24}{99}=\frac{8}{33} \qquad (\text{লব ও হরকে } 3 \text{ দিয়ে ভাগ করে})$$

**তৃতীয় সংখ্যা:** ধরি, $x=42.34\dot7\dot8$। বিন্দুর পরে মোট অঙ্ক $4$টি $(3,4,7,8)$, তাই প্রথম গুণক $10000$। এর মধ্যে অনাবৃত্ত $2$টি $(3,4)$, তাই দ্বিতীয় গুণক $100$।

$$\begin{array}{rcr}
10000x &=& 423478.787878\ldots \\
100x &=& 4234.787878\ldots \\ \hline
9900x &=& 419244\phantom{.787878\ldots}
\end{array}$$

$$\begin{aligned}
\therefore x &= \frac{419244}{9900} \\[5pt]
&= \frac{34937}{825} && (\text{লব ও হরকে } 12 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= 42\frac{287}{825} && (34937 = 825\times 42+287)
\end{aligned}$$

**উত্তর:** $0.\dot3=\dfrac13$, $\;0.\dot2\dot4=\dfrac{8}{33}$, $\;42.34\dot7\dot8=42\dfrac{287}{825}$
:::
:::

### উদাহরণ থেকে কী শিখলাম

তিনটি হিসাব পাশাপাশি রাখলে একটি ছক চোখে পড়ে।

| সংখ্যা | প্রথম গুণক | দ্বিতীয় গুণক | গুণকের বিয়োগফল (হর) | ডানপক্ষের পূর্ণসংখ্যা (লব) |
|---|---|---|---|---|
| $0.\dot3$ | $10$ | $1$ | $9$ | $3-0=3$ |
| $0.\dot2\dot4$ | $100$ | $1$ | $99$ | $24-0=24$ |
| $42.34\dot7\dot8$ | $10000$ | $100$ | $9900$ | $423478-4234=419244$ |

- **লবের ছক:** দশমিক বিন্দু ও পৌনঃপুনিক বিন্দু তুলে দিলে যে সংখ্যা হয় $(423478)$, তা থেকে অনাবৃত্ত অংশের সংখ্যা $(4234)$ বিয়োগ হয়েছে।
- **হরের ছক:** যতগুলো আবৃত্ত অঙ্ক ততগুলো $9$; তার ডানে বিন্দুর পরে যতগুলো অনাবৃত্ত অঙ্ক ততগুলো $0$।

::: concept সব আবৃত্ত দশমিকই মূলদ
যেকোনো আবৃত্ত দশমিকে দুটি উপযুক্ত গুণফল নিয়ে লেজ কাটা যায়। তাই লব ও হর সব সময় পূর্ণসংখ্যা হয় এবং হর শূন্য হয় না। অর্থাৎ **প্রতিটি আবৃত্ত দশমিক ভগ্নাংশকে সাধারণ ভগ্নাংশে পরিণত করা যায়, আর তাই সকল আবৃত্ত দশমিক ভগ্নাংশ মূলদ সংখ্যা।**
:::

::: example উদাহরণ ৫
$5.23\dot45\dot7$ কে সাধারণ ভগ্নাংশে প্রকাশ করো।

::: sol
ধরি, $x=5.23\dot45\dot7=5.23457457457\ldots$

বিন্দুর পরে মোট অঙ্ক $5$টি, তাই প্রথম গুণক $100000$। অনাবৃত্ত অঙ্ক $2$টি $(2,3)$, তাই দ্বিতীয় গুণক $100$।

::: fig চিত্র: দশমিক বিন্দু কোথায় সরালে দুটি গুণফলের লেজ একই হয়
<svg viewBox="0 0 520 262" width="480" class="anim">
<rect x="154" y="88" width="96" height="34" rx="5" class="fillA sA"/>
<rect x="256" y="88" width="96" height="34" rx="5" class="fillA sA"/>
<rect x="358" y="88" width="96" height="34" rx="5" class="fillA sA"/>
<text x="60" y="112" class="num big" text-anchor="middle">5</text>
<text x="80" y="112" class="num big b" text-anchor="middle">.</text>
<text x="100" y="112" class="num big" text-anchor="middle">2</text>
<text x="134" y="112" class="num big" text-anchor="middle">3</text>
<text x="168" y="112" class="num big" text-anchor="middle">4</text>
<text x="202" y="112" class="num big" text-anchor="middle">5</text>
<text x="236" y="112" class="num big" text-anchor="middle">7</text>
<text x="270" y="112" class="num big" text-anchor="middle">4</text>
<text x="304" y="112" class="num big" text-anchor="middle">5</text>
<text x="338" y="112" class="num big" text-anchor="middle">7</text>
<text x="372" y="112" class="num big" text-anchor="middle">4</text>
<text x="406" y="112" class="num big" text-anchor="middle">5</text>
<text x="440" y="112" class="num big" text-anchor="middle">7</text>
<text x="474" y="112" class="num big" text-anchor="middle">…</text>
<path d="M 80 86 C 100 30 223.0 30 253.0 84" class="hl arrow s1"/>
<text x="166.5" y="34" class="bn tB b s1" text-anchor="middle">5 ঘর ডানে</text>
<path d="M 80 120 C 88 156 139.0 156 151.0 126" class="aux arrow s3"/>
<text x="113.5" y="166" class="bn tA b s3" text-anchor="middle">2 ঘর ডানে</text>
<rect x="20" y="184" width="480" height="30" rx="5" class="fillB sB s2"/>
<text x="150" y="205" class="num big s2" text-anchor="end">100000<tspan font-style="italic" font-family="KaTeX_Math">x</tspan></text>
<text x="166" y="205" class="num big s2" text-anchor="middle">=</text>
<text x="256" y="205" class="num big b tB s2" text-anchor="end">523457</text>
<text x="257" y="205" class="num big s2" text-anchor="start">.457457…</text>
<text x="488" y="205" class="bn small s2" text-anchor="end">প্রথম আবর্তনের ঠিক শেষে</text>
<rect x="20" y="222" width="480" height="30" rx="5" class="fillA sA s4"/>
<text x="150" y="243" class="num big s4" text-anchor="end">100<tspan font-style="italic" font-family="KaTeX_Math">x</tspan></text>
<text x="166" y="243" class="num big s4" text-anchor="middle">=</text>
<text x="256" y="243" class="num big b tA s4" text-anchor="end">523</text>
<text x="257" y="243" class="num big s4" text-anchor="start">.457457…</text>
<text x="488" y="243" class="bn small s4" text-anchor="end">প্রথম আবর্তনের ঠিক আগে</text>
</svg>
:::

$$\begin{array}{rcr}
100000x &=& 523457.457457\ldots \\
100x &=& 523.457457\ldots \\ \hline
99900x &=& 522934\phantom{.457457\ldots}
\end{array}$$

$$\begin{aligned}
\therefore x &= \frac{522934}{99900} \\[5pt]
&= \frac{261467}{49950} && (\text{লব ও হরকে } 2 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= 5\frac{11717}{49950} && (261467 = 49950\times 5+11717)
\end{aligned}$$

**উত্তর:** $5\dfrac{11717}{49950}$

এখানে হর এসেছে $100000-100=99900$ থেকে। (পাঠ্যবইয়ের ব্যাখ্যায় $100000-1000$ ছাপা আছে; সেটি মুদ্রণপ্রমাদ, কারণ $100000-1000=99000$।)
:::
:::

::: warn দ্বিতীয় গুণক ভুল নিলে লেজ কাটে না
$x=5.23\dot45\dot7$ এ $100000x$ থেকে $x$ বিয়োগ করলে $523457.457\ldots-5.234\ldots$ হয়। লেজ দুটি আলাদা, তাই বিয়োগফল পূর্ণসংখ্যা হয় না। দ্বিতীয় গুণক এমন হবে, যেন বিন্দুটি **আবৃত্ত অংশের ঠিক আগে** এসে বসে।
:::

### সরাসরি নিয়ম

প্রতিবার গুণ-বিয়োগ না লিখে ওপরের ছকটিকেই নিয়ম হিসেবে ব্যবহার করা যায়।

::: formula আবৃত্ত দশমিক ভগ্নাংশকে সাধারণ ভগ্নাংশে রূপান্তরের নিয়ম
**লব** $=$ (দশমিক বিন্দু ও পৌনঃপুনিক বিন্দু বাদ দিয়ে পাওয়া পূর্ণসংখ্যা) $-$ (অনাবৃত্ত অংশ দ্বারা গঠিত পূর্ণসংখ্যা)

**হর** $=$ আবৃত্ত অংশে যতগুলো অঙ্ক ততগুলো $9$, তার ডানে দশমিক বিন্দুর পরে যতগুলো অনাবৃত্ত অঙ্ক ততগুলো $0$

যেমন, $42.34\dot7\dot8=\dfrac{423478-4234}{9900}$। *অনাবৃত্ত অংশ* বলতে এখানে বিন্দুর বামের অঙ্কসহ আবৃত্ত অংশের আগের সব অঙ্ক বোঝায়।
:::

::: fig চিত্র: $42.34\dot7\dot8$ এর কোন অঙ্ক থেকে লব ও হরের কোন অংশ আসে
<svg viewBox="0 0 520 262" width="480" class="anim">
<rect x="133" y="84" width="34" height="40" rx="5" class="fillGray sG"/>
<text x="150" y="111" class="num big b" text-anchor="middle">4</text>
<rect x="173" y="84" width="34" height="40" rx="5" class="fillGray sG"/>
<text x="190" y="111" class="num big b" text-anchor="middle">2</text>
<rect x="233" y="84" width="34" height="40" rx="5" class="fillB sB"/>
<text x="250" y="111" class="num big b" text-anchor="middle">3</text>
<rect x="273" y="84" width="34" height="40" rx="5" class="fillB sB"/>
<text x="290" y="111" class="num big b" text-anchor="middle">4</text>
<rect x="313" y="84" width="34" height="40" rx="5" class="fillA sA"/>
<text x="330" y="111" class="num big b" text-anchor="middle">7</text>
<rect x="353" y="84" width="34" height="40" rx="5" class="fillA sA"/>
<text x="370" y="111" class="num big b" text-anchor="middle">8</text>
<circle cx="220" cy="118" r="3" class="dot"/>
<circle cx="330" cy="91" r="2.5" class="dot"/>
<circle cx="370" cy="91" r="2.5" class="dot"/>
<path d="M 133 76 V 68 H 307 V 76" pathLength="1" class="draw hl s2"/>
<text x="220" y="61" class="bn tB b s2" text-anchor="middle">অনাবৃত্ত অংশ → 4234</text>
<path d="M 127 42 V 34 H 393 V 42" pathLength="1" class="draw s1"/>
<text x="260" y="26" class="bn b s1" text-anchor="middle">বিন্দু বাদ দিয়ে পুরো সংখ্যা → 423478</text>
<path d="M 233 132 V 140 H 307 V 132" pathLength="1" class="draw hl s4"/>
<text x="306" y="158" class="bn tB b s4" text-anchor="end">2 টি অঙ্ক → 00</text>
<path d="M 313 132 V 140 H 387 V 132" pathLength="1" class="draw aux s3"/>
<text x="316" y="158" class="bn tA b s3" text-anchor="start">2 টি অঙ্ক → 99</text>
<rect x="60" y="176" width="400" height="34" rx="5" class="fillW s5"/>
<text x="150" y="199" class="bn b s5" text-anchor="middle">লব</text>
<text x="290" y="199" class="num big s5" text-anchor="middle">423478 − 4234 = 419244</text>
<rect x="60" y="218" width="400" height="34" rx="5" class="fillW s6"/>
<text x="150" y="241" class="bn b s6" text-anchor="middle">হর</text>
<text x="290" y="241" class="num big b s6" text-anchor="middle"><tspan fill="#0f4c75">99</tspan><tspan fill="#c2410c">00</tspan></text>
</svg>
:::

**নিয়মটি কেন সত্য:** ধরি, $x$ এর দশমিক বিন্দুর পরে অনাবৃত্ত অঙ্ক $n$টি ও আবৃত্ত অঙ্ক $r$টি। বিন্দু বাদ দিয়ে পুরো সংখ্যাটি $A$, অনাবৃত্ত অংশের সংখ্যাটি $B$ এবং সমান লেজটি $t$ হলে

$$\begin{aligned}
10^{\,n+r}\,x &= A+t \\
10^{\,n}\,x &= B+t
\end{aligned}$$

প্রথমটি থেকে দ্বিতীয়টি বিয়োগ করে,

$$\begin{aligned}
\left(10^{\,n+r}-10^{\,n}\right)x &= A-B \\[5pt]
\therefore x &= \frac{A-B}{10^{\,n}\left(10^{\,r}-1\right)}
\end{aligned}$$

$10^{\,r}-1$ হলো $r$টি $9$ দিয়ে লেখা সংখ্যা, আর $10^{\,n}$ দিয়ে গুণ করলে তার ডানে $n$টি $0$ বসে। এটিই নিয়মের হর।

::: steps নিয়ম প্রয়োগের ধাপ ($45.2\dot34\dot6$ দিয়ে দেখানো)
1. **অঙ্ক গোনো:** আবৃত্ত অঙ্ক $3,4,6$ অর্থাৎ $3$টি; বিন্দুর পরে অনাবৃত্ত অঙ্ক $2$ অর্থাৎ $1$টি।
2. **হর লেখো:** $3$টি $9$, তারপর $1$টি $0$; হর $9990$।
3. **লব লেখো:** পুরো সংখ্যা $452346$, অনাবৃত্ত অংশ $452$; লব $452346-452$।
4. **লঘিষ্ঠ করো:** লব ও হরের সাধারণ উৎপাদক দিয়ে ভাগ করো; দরকার হলে মিশ্র ভগ্নাংশে লেখো।
:::

::: example উদাহরণ ৬
$45.2\dot34\dot6$ কে সাধারণ ভগ্নাংশে প্রকাশ করো।

::: sol
আবৃত্ত অঙ্ক $3$টি, বিন্দুর পরে অনাবৃত্ত অঙ্ক $1$টি; তাই হর $9990$।

$$\begin{aligned}
45.2\dot34\dot6 &= \frac{452346-452}{9990} \\[5pt]
&= \frac{451894}{9990} \\[5pt]
&= \frac{225947}{4995} && (\text{লব ও হরকে } 2 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= 45\frac{1172}{4995} && (225947=4995\times 45+1172)
\end{aligned}$$

**উত্তর:** $45\dfrac{1172}{4995}$
:::
:::

::: example উদাহরণ ৭
$32.\dot56\dot7$ কে সাধারণ ভগ্নাংশে প্রকাশ করো।

::: sol
আবৃত্ত অঙ্ক $3$টি। বিন্দুর পরে কোনো অনাবৃত্ত অঙ্ক নেই, তাই হরে কোনো $0$ বসবে না। অনাবৃত্ত অংশ শুধু $32$।

$$\begin{aligned}
32.\dot56\dot7 &= \frac{32567-32}{999} \\[5pt]
&= \frac{32535}{999} \\[5pt]
&= \frac{3615}{111} && (\text{লব ও হরকে } 9 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= \frac{1205}{37} && (\text{লব ও হরকে } 3 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= 32\frac{21}{37} && (1205=37\times 32+21)
\end{aligned}$$

**উত্তর:** $32\dfrac{21}{37}$
:::
:::

::: compare বিশুদ্ধ ও মিশ্র পৌনঃপুনিকে হর কেমন হয়
| বিষয় | বিশুদ্ধ পৌনঃপুনিক | মিশ্র পৌনঃপুনিক |
|---|---|---|
| বিন্দুর পরে অনাবৃত্ত অঙ্ক | নেই | এক বা একাধিক |
| হরের চেহারা | শুধু $9$ | আগে $9$, পরে $0$ |
| বিয়োগ করতে হয় | পূর্ণ অংশ | পূর্ণ অংশসহ আবৃত্তের আগের সব অঙ্ক |
| উদাহরণ | $32.\dot56\dot7=\dfrac{32567-32}{999}$ | $45.2\dot34\dot6=\dfrac{452346-452}{9990}$ |
:::

::: tip পূর্ণ অংশ আলাদা রেখে ছোট হিসাব
মিশ্র ভগ্নাংশে উত্তর চাইলে পূর্ণ অংশ সরিয়ে রেখে শুধু দশমিক অংশে নিয়ম প্রয়োগ করো। সংখ্যা ছোট থাকে:

$$45.2\dot34\dot6 = 45+\frac{2346-2}{9990} = 45+\frac{2344}{9990} = 45\frac{1172}{4995}$$
:::

::: tip লঘিষ্ঠ করতে কোন মৌলিক সংখ্যা দেখবে
$9=3^2$, $\;99=3^2\times 11$, $\;999=3^3\times 37$, আর $10=2\times5$। তাই একটি আবৃত্ত অঙ্ক থাকলে $3$; দুটি থাকলে $3$ ও $11$; তিনটি থাকলে $3$ ও $37$ দিয়ে লব বিভাজ্য কি না দেখো। হরে $0$ থাকলে $2$ ও $5$ দিয়েও দেখবে। একই সংখ্যা দিয়ে একাধিকবারও ভাগ যেতে পারে, তাই প্রতিবার ভাগের পর আবার দেখো। লব ও হর দুটিই ভাগ যায় এমন মৌলিক সংখ্যা আর না থাকলে ভগ্নাংশটি লঘিষ্ঠ।
:::

::: warn তিনটি প্রচলিত ভুল
- **অনাবৃত্ত অংশ বিয়োগ না করা:** $0.1\dot6=\dfrac{16-1}{90}=\dfrac{15}{90}=\dfrac16$; $\dfrac{16}{90}$ লিখলে ভুল।
- **বিন্দুর বামের অঙ্ক গুনে $0$ বসানো:** $45.2\dot34\dot6$ এ অনাবৃত্ত অংশ $452$ হলেও বিন্দুর পরে অনাবৃত্ত অঙ্ক শুধু $2$। তাই হরে $0$ বসবে $1$টি, $3$টি নয়।
- **বিন্দু বসার জায়গা খেয়াল না করা:** $0.\dot2\dot7=\dfrac{27}{99}=\dfrac{3}{11}$, কিন্তু $0.2\dot7=\dfrac{27-2}{90}=\dfrac{25}{90}=\dfrac{5}{18}$।
:::

::: concept $0.\dot9$ আসলে কত?
নিয়ম বলছে $0.\dot9=\dfrac{9-0}{9}=1$। অবাক লাগলেও এটি ঠিক: $\dfrac13=0.\dot3$ এর দুই পক্ষকে $3$ দিয়ে গুণ করলে বামে $1$, ডানে $0.999\ldots$ হয়। অর্থাৎ $0.\dot9$ সংখ্যাটি $1$ এর "একটু কম" নয়, $1$-ই; একই সংখ্যার দুই রকম লেখা।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১০)
$0.\dot4\dot1$, $3.04\dot62\dot3$, $0.0\dot1\dot2$ এবং $3.31\dot2\dot4$ কে সাধারণ ভগ্নাংশে রূপান্তর করো।

::: sol
**প্রথম সংখ্যা:** আবৃত্ত অঙ্ক $2$টি, বিন্দুর পরে অনাবৃত্ত অঙ্ক নেই; হর $99$।

$$0.\dot4\dot1=\frac{41-0}{99}=\frac{41}{99}$$

**দ্বিতীয় সংখ্যা:** আবৃত্ত অঙ্ক $3$টি, বিন্দুর পরে অনাবৃত্ত অঙ্ক $2$টি $(0,4)$; হর $99900$।

$$\begin{aligned}
3.04\dot62\dot3 &= \frac{304623-304}{99900} \\[5pt]
&= \frac{304319}{99900} \\[5pt]
&= 3\frac{4619}{99900} && (304319=99900\times 3+4619)
\end{aligned}$$

**তৃতীয় সংখ্যা:** আবৃত্ত অঙ্ক $2$টি, বিন্দুর পরে অনাবৃত্ত অঙ্ক $1$টি $(0)$; হর $990$। বিন্দু বাদ দিলে $0012$ অর্থাৎ $12$, অনাবৃত্ত অংশ $00$ অর্থাৎ $0$।

$$\begin{aligned}
0.0\dot1\dot2 &= \frac{12-0}{990} \\[5pt]
&= \frac{12}{990} \\[5pt]
&= \frac{2}{165} && (\text{লব ও হরকে } 6 \text{ দিয়ে ভাগ করে})
\end{aligned}$$

**চতুর্থ সংখ্যা:** আবৃত্ত অঙ্ক $2$টি $(2,4)$, বিন্দুর পরে অনাবৃত্ত অঙ্কও $2$টি $(3,1)$; হর $9900$।

$$\begin{aligned}
3.31\dot2\dot4 &= \frac{33124-331}{9900} \\[5pt]
&= \frac{32793}{9900} \\[5pt]
&= \frac{10931}{3300} && (\text{লব ও হরকে } 3 \text{ দিয়ে ভাগ করে}) \\[5pt]
&= 3\frac{1031}{3300} && (10931=3300\times 3+1031)
\end{aligned}$$

**উত্তর:** যথাক্রমে $\dfrac{41}{99}$, $\;3\dfrac{4619}{99900}$, $\;\dfrac{2}{165}$, $\;3\dfrac{1031}{3300}$
:::
:::

::: tip উত্তর মিলিয়ে দেখার উপায়
পাওয়া ভগ্নাংশের লবকে হর দিয়ে ভাগ করে প্রথম কয়েকটি অঙ্ক দেখো। যেমন $2\div165=0.01212\ldots$, যা $0.0\dot1\dot2$ এর সঙ্গে মেলে।
:::
