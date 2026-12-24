## ৭.২ সমীকরণের বিধিসমূহ

প্রতিবার স্বতঃসিদ্ধ ধরে সব ধাপ না লিখে কাজ ছোট করার জন্য আছে চারটি **বিধি**। প্রথম তিনটি বিধি আসলে এই স্বতঃসিদ্ধগুলোরই সংক্ষিপ্ত রূপ; আর চতুর্থটি বলে, সমান দুই পক্ষ জায়গা বদলালেও সমানই থাকে।

::: cards সমীকরণের চার বিধি এক নজরে
- **(১) পক্ষান্তরবিধি**
  চিহ্ন বদলে পদ অন্য পক্ষে যায়: $x-5=3$ থেকে $x=3+5$
- **(২) বর্জনবিধি**
  দুই পক্ষের একই জিনিস বাদ যায়: $2x+3=a+3$ থেকে $2x=a$
- **(৩) আড়গুণনবিধি**
  ভগ্নাংশ দূর হয়: $\dfrac x2=\dfrac53$ থেকে $3x=10$
- **(৪) প্রতিসাম্যবিধি**
  দুই পক্ষ পুরোপুরি জায়গা বদলায়: $7=x$ থেকে $x=7$
:::

### (১) পক্ষান্তরবিধি

::: concept দাঁড়িপাল্লার ছবি
দাঁড়িপাল্লার এক পাশে একটি বাক্স ($x$) আর $3$টি মার্বেল, অন্য পাশে $9$টি মার্বেল; পাল্লা সমান। শুধু বাক্সের ওজন জানতে চাইলে বাম পাশের $3$টি মার্বেল সরাতে হবে। কিন্তু শুধু এক পাশ থেকে সরালে পাল্লা হেলে যাবে। তাই **দুই পাশ থেকেই** $3$টি করে সরাও। বামে থাকে $x$, ডানে থাকে $9-3=6$।

খেয়াল করো: বাম পাশের "$+3$" আর নেই, অথচ ডান পাশে এসেছে "$-3$"। মনে হয় যেন $3$ চিহ্ন বদলে ওপাশে চলে গেছে।
:::

::: fig চিত্র: $x+3=9$; দুই পাশ থেকে $3$টি করে মার্বেল সরালে $x=6$
<svg viewBox="0 0 420 236" width="380" class="anim">
<line x1="100" y1="40" x2="320" y2="40" class="thick"/>
<line x1="210" y1="40" x2="210" y2="182" class="thick"/>
<line x1="170" y1="182" x2="250" y2="182" class="thick"/>
<circle cx="210" cy="40" r="4" class="dot"/>
<path d="M100 40 L30 150 M100 40 L170 150 M320 40 L250 150 M320 40 L390 150" class="thin"/>
<line x1="26" y1="150" x2="174" y2="150" class="thick"/>
<line x1="246" y1="150" x2="394" y2="150" class="thick"/>
<rect x="56" y="120" width="30" height="29" rx="3" class="fillA sA s1"/>
<text x="71" y="139" class="lbl s1" text-anchor="middle">x</text>
<circle cx="101" cy="141" r="8" class="fillB sB s1"/>
<circle cx="119" cy="141" r="8" class="fillB sB s1"/>
<circle cx="137" cy="141" r="8" class="fillB sB s1"/>
<circle cx="284" cy="141" r="8" class="fillC sC s2"/>
<circle cx="302" cy="141" r="8" class="fillC sC s2"/>
<circle cx="320" cy="141" r="8" class="fillC sC s2"/>
<circle cx="338" cy="141" r="8" class="fillC sC s2"/>
<circle cx="356" cy="141" r="8" class="fillC sC s2"/>
<circle cx="293" cy="125" r="8" class="fillC sC s2"/>
<circle cx="311" cy="125" r="8" class="fillB sB s2"/>
<circle cx="329" cy="125" r="8" class="fillB sB s2"/>
<circle cx="347" cy="125" r="8" class="fillB sB s2"/>
<path d="M95 147 l12 -12 M113 147 l12 -12 M131 147 l12 -12" class="s3"/>
<path d="M305 131 l12 -12 M323 131 l12 -12 M341 131 l12 -12" class="s3"/>
<text x="100" y="172" class="num s1" text-anchor="middle">x + 3</text>
<text x="320" y="172" class="num s2" text-anchor="middle">9</text>
<text x="100" y="198" class="num tB s3" text-anchor="middle">− 3</text>
<text x="320" y="198" class="num tB s3" text-anchor="middle">− 3</text>
<text x="100" y="226" class="lbl b tA s4" text-anchor="middle">x</text>
<text x="210" y="226" class="num b s4" text-anchor="middle">=</text>
<text x="320" y="226" class="num b tC s4" text-anchor="middle">6</text>
</svg>
:::

এবার দুটি সমীকরণে দেখি, স্বতঃসিদ্ধ দিয়ে লম্বা পথে আর পক্ষান্তর করে ছোট পথে একই ফল আসে।

::: compare লম্বা পথ আর ছোট পথ
| সমীকরণ | স্বতঃসিদ্ধ দিয়ে | সরাসরি পক্ষান্তর | কী ঘটল |
|---|---|---|---|
| **১:** $x-5=3$ | $x-5+5=3+5$ (উভয়পক্ষে $5$ যোগ) | $x=3+5$ | $-5$ ডানে গিয়ে $+5$ |
| **২:** $4x=3x+7$ | $4x-3x=3x+7-3x$ (উভয়পক্ষ থেকে $3x$ বিয়োগ) | $4x-3x=7$ | $+3x$ বামে গিয়ে $-3x$ |
:::

প্রথমটি থেকে $x=8$, দ্বিতীয়টি থেকে $x=7$।

::: fig চিত্র: পক্ষান্তরে পদটি "$=$" পার হয় আর চিহ্ন উল্টে যায়
<svg viewBox="0 0 460 190" width="430" class="anim">
<rect x="20" y="20" width="32" height="34" rx="6" class="fillA sA"/>
<text x="36" y="42" class="lbl" text-anchor="middle">x</text>
<rect x="58" y="20" width="42" height="34" rx="6" class="fillB sB"/>
<text x="79" y="42" class="num b tB" text-anchor="middle">− 5</text>
<text x="117" y="42" class="num b" text-anchor="middle">=</text>
<rect x="134" y="20" width="32" height="34" rx="6" class="fillA sA"/>
<text x="150" y="42" class="num" text-anchor="middle">3</text>
<path d="M79 56 C 84 92, 134 84, 142 122" class="hl arrow s1"/>
<rect x="20" y="126" width="32" height="34" rx="6" class="fillA sA s2"/>
<text x="36" y="148" class="lbl s2" text-anchor="middle">x</text>
<text x="68" y="148" class="num b s2" text-anchor="middle">=</text>
<rect x="84" y="126" width="32" height="34" rx="6" class="fillA sA s2"/>
<text x="100" y="148" class="num s2" text-anchor="middle">3</text>
<rect x="122" y="126" width="42" height="34" rx="6" class="fillB sB s2"/>
<text x="143" y="148" class="num b tB s2" text-anchor="middle">+ 5</text>
<line x1="226" y1="14" x2="226" y2="172" class="thin dash"/>
<rect x="270" y="20" width="42" height="34" rx="6" class="fillA sA"/>
<text x="291" y="42" class="num" text-anchor="middle">4x</text>
<text x="329" y="42" class="num b" text-anchor="middle">=</text>
<rect x="346" y="20" width="42" height="34" rx="6" class="fillB sB"/>
<text x="367" y="42" class="num b tB" text-anchor="middle">3x</text>
<rect x="394" y="20" width="42" height="34" rx="6" class="fillA sA"/>
<text x="415" y="42" class="num" text-anchor="middle">+ 7</text>
<path d="M367 56 C 364 90, 348 86, 344 122" class="hl arrow s3"/>
<rect x="270" y="126" width="42" height="34" rx="6" class="fillA sA s4"/>
<text x="291" y="148" class="num s4" text-anchor="middle">4x</text>
<rect x="318" y="126" width="50" height="34" rx="6" class="fillB sB s4"/>
<text x="343" y="148" class="num b tB s4" text-anchor="middle">− 3x</text>
<text x="385" y="148" class="num b s4" text-anchor="middle">=</text>
<rect x="402" y="126" width="34" height="34" rx="6" class="fillA sA s4"/>
<text x="419" y="148" class="num s4" text-anchor="middle">7</text>
</svg>
:::

::: formula পক্ষান্তরবিধি
সমীকরণের যেকোনো পদকে তার **চিহ্ন বদলে** সরাসরি এক পক্ষ থেকে অন্য পক্ষে নেওয়া যায়।

- $+$ চিহ্নের পদ ওপাশে গিয়ে হয় $-$
- $-$ চিহ্নের পদ ওপাশে গিয়ে হয় $+$
:::

::: warn চিহ্ন বদলায় শুধু পক্ষ বদলালে
- $x+3=9$ থেকে $x=9+3$ লেখা ভুল; $3$ পক্ষ বদলেছে, তাই হবে $x=9-3$।
- যে পদ নিজের পক্ষেই থাকে, তার চিহ্ন একই থাকে। $4x=3x+7$ থেকে $4x-3x=7$; এখানে $7$ নড়েনি, তাই $-7$ হবে না।
- $2x=6$-এ $2$ হলো $x$-এর **গুণক**, আলাদা পদ নয়। তাই $x=6-2$ ভুল; উভয়পক্ষকে $2$ দিয়ে ভাগ করে $x=3$ পাবে।
:::

::: example উদাহরণ ১
সমাধান করো: $x+3=9$

::: sol
$$\begin{aligned}
& x+3=9 \\
\text{বা, }\ & x=9-3 &&\text{[পক্ষান্তর করে]} \\
\text{বা, }\ & x=6
\end{aligned}$$

**বিকল্প নিয়ম** (পক্ষান্তর না করে স্বতঃসিদ্ধ দিয়ে):

$$\begin{aligned}
& x+3=9 \\
\text{বা, }\ & x+3-3=9-3 &&\text{[উভয়পক্ষ থেকে 3 বিয়োগ করে]} \\
\text{বা, }\ & x=6
\end{aligned}$$

**উত্তর:** $x=6$
:::
:::

### (২) বর্জনবিধি

বর্জন মানে বাদ দেওয়া। দুই পক্ষে হুবহু একই জিনিস থাকলে দুই পক্ষ থেকেই তা বাদ দেওয়া যায়। যোগ-বিয়োগের পদ আর গুণের উৎপাদক, এই দুই ক্ষেত্রের জন্য বিধিটির দুটি রূপ।

#### (a) যোগের (বা বিয়োগের) বর্জনবিধি

::: concept সমান জিনিস সমানভাবে বাদ
মিতু ও রাজুর কাছে সমান টাকা আছে। দুজনেই $3$ টাকা করে খরচ করল। বাকি টাকাও নিশ্চয়ই সমান। একইভাবে $2x+3$ আর $a+3$ সমান হলে, দুটি থেকেই $3$ বাদ দিলে $2x$ আর $a$ সমান থাকবে।
:::

::: compare একই পদ দুই পক্ষে
| সমীকরণ | স্বতঃসিদ্ধ দিয়ে | সরাসরি বর্জন | কী বাদ গেল |
|---|---|---|---|
| **১:** $2x+3=a+3$ | $2x+3-3=a+3-3$ | $2x=a$ | $+3$ |
| **২:** $7x-5=2a-5$ | $7x-5+5=2a-5+5$ | $7x=2a$ | $-5$ |
:::

::: formula যোগের (বা বিয়োগের) বর্জনবিধি
সমীকরণের উভয়পক্ষে **একই চিহ্নযুক্ত একই (সদৃশ) পদ** থাকলে দুই পক্ষ থেকেই তা সরাসরি বাদ দেওয়া যায়।

$$x+c=y+c \ \text{ হলে, }\ x=y \qquad\quad x-c=y-c \ \text{ হলে, }\ x=y$$
:::

::: warn চিহ্ন মিলিয়ে দেখো
$2x+3=a-3$ সমীকরণে দুই পক্ষের $3$ কাটা যাবে না, কারণ চিহ্ন আলাদা ($+3$ ও $-3$)। এখানে পক্ষান্তর করতে হবে: $2x=a-3-3=a-6$।
:::

::: example বাড়তি উদাহরণ (যোগের বর্জন)
সমাধান করো: $3x+8=15+8$

::: sol
$$\begin{aligned}
& 3x+8=15+8 \\
\text{বা, }\ & 3x=15 &&\text{[উভয়পক্ষ থেকে 8 বর্জন করে]} \\[6pt]
\text{বা, }\ & \frac{3x}{3}=\frac{15}{3} &&\text{[উভয়পক্ষকে 3 দ্বারা ভাগ করে]} \\[6pt]
\text{বা, }\ & x=5
\end{aligned}$$
**উত্তর:** $x=5$
:::
:::

#### (b) গুণের বর্জনবিধি

::: concept চার প্যাকেট থেকে এক প্যাকেট
বাম পাশে একই রকম $4$টি প্যাকেট, ডান পাশেও একই রকম $4$টি প্যাকেট, আর দুই পাশের মোট সমান। তাহলে বাম পাশের **একটি** প্যাকেট ডান পাশের **একটি** প্যাকেটের সমান। $4(2x+1)=4(x-2)$ থেকে $2x+1=x-2$ পাওয়ার যুক্তি এটাই।
:::

::: fig চিত্র: $4$ প্যাকেট $=4$ প্যাকেট হলে $1$ প্যাকেট $=1$ প্যাকেট
<svg viewBox="0 0 420 200" width="390" class="anim">
<rect x="20" y="14" width="74" height="34" rx="6" class="fillA sA s1"/>
<rect x="100" y="14" width="74" height="34" rx="6" class="fillA sA s1"/>
<rect x="20" y="54" width="74" height="34" rx="6" class="fillA sA s1"/>
<rect x="100" y="54" width="74" height="34" rx="6" class="fillA sA s1"/>
<text x="57" y="36" class="num s1" text-anchor="middle">2x + 1</text>
<text x="137" y="36" class="num s1" text-anchor="middle">2x + 1</text>
<text x="57" y="76" class="num s1" text-anchor="middle">2x + 1</text>
<text x="137" y="76" class="num s1" text-anchor="middle">2x + 1</text>
<text x="210" y="56" class="num b big" text-anchor="middle">=</text>
<rect x="246" y="14" width="74" height="34" rx="6" class="fillC sC s2"/>
<rect x="326" y="14" width="74" height="34" rx="6" class="fillC sC s2"/>
<rect x="246" y="54" width="74" height="34" rx="6" class="fillC sC s2"/>
<rect x="326" y="54" width="74" height="34" rx="6" class="fillC sC s2"/>
<text x="283" y="36" class="num s2" text-anchor="middle">x − 2</text>
<text x="363" y="36" class="num s2" text-anchor="middle">x − 2</text>
<text x="283" y="76" class="num s2" text-anchor="middle">x − 2</text>
<text x="363" y="76" class="num s2" text-anchor="middle">x − 2</text>
<line x1="97" y1="94" x2="97" y2="138" class="hl arrow s3"/>
<line x1="323" y1="94" x2="323" y2="138" class="hl arrow s3"/>
<text x="108" y="121" class="num tB s3">÷ 4</text>
<text x="334" y="121" class="num tB s3">÷ 4</text>
<rect x="60" y="144" width="74" height="34" rx="6" class="fillA sA s4"/>
<text x="97" y="166" class="num b s4" text-anchor="middle">2x + 1</text>
<text x="210" y="167" class="num b big s4" text-anchor="middle">=</text>
<rect x="286" y="144" width="74" height="34" rx="6" class="fillC sC s4"/>
<text x="323" y="166" class="num b s4" text-anchor="middle">x − 2</text>
</svg>
:::

স্বতঃসিদ্ধ (৪) দিয়ে লিখলে ধাপটি হলো $\dfrac{4(2x+1)}{4}=\dfrac{4(x-2)}{4}$, অর্থাৎ $2x+1=x-2$।

::: formula গুণের বর্জনবিধি
সমীকরণের উভয়পক্ষ থেকে **অশূন্য** সাধারণ উৎপাদক সরাসরি বাদ দেওয়া যায়।

$$c\times x=c\times y \ \text{ এবং }\ c\neq 0 \ \text{ হলে, }\ x=y$$
:::

::: warn দুটি শর্ত ভুলো না
- **উৎপাদকটি শূন্য হলে চলবে না।** $0\times5=0\times9$ সত্যি, কারণ দুই পক্ষই $0$। কিন্তু $0$ বাদ দিলে $5=9$ হয়ে যায়, যা অসম্ভব।
- **উৎপাদকটি পুরো পক্ষের হতে হবে।** $4x+1=4(x-2)$ থেকে $4$ বাদ দেওয়া যাবে না, কারণ বামপক্ষে $4$ শুধু $x$-এর সাথে গুণ, $1$-এর সাথে নয়।
:::

::: example বাড়তি উদাহরণ (গুণের বর্জন)
সমাধান করো: $4(2x+1)=4(x-2)$

::: sol
$$\begin{aligned}
& 4(2x+1)=4(x-2) \\
\text{বা, }\ & 2x+1=x-2 &&\text{[সাধারণ উৎপাদক 4 বর্জন করে]} \\
\text{বা, }\ & 2x-x=-2-1 &&\text{[পক্ষান্তর করে]} \\
\text{বা, }\ & x=-3
\end{aligned}$$
**যাচাই:** বামপক্ষ $=4(-6+1)=-20$, ডানপক্ষ $=4(-3-2)=-20$।

**উত্তর:** $x=-3$
:::
:::

::: example উদাহরণ ২
সমাধান করো ও শুদ্ধি পরীক্ষা করো: $4y-5=2y-1$

::: sol
$y$-যুক্ত পদ বামপক্ষে আর শুধু সংখ্যা ডানপক্ষে আনব।

$$\begin{aligned}
& 4y-5=2y-1 \\
\text{বা, }\ & 4y-2y=-1+5 &&\text{[পক্ষান্তর করে]} \\
\text{বা, }\ & 2y=4 \\
\text{বা, }\ & 2\times y=2\times2 \\
\text{বা, }\ & y=2 &&\text{[সাধারণ উৎপাদক 2 বর্জন করে]}
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** মূল সমীকরণে $y=2$ বসাই।

- বামপক্ষ $=4\times2-5=8-5=3$
- ডানপক্ষ $=2\times2-1=4-1=3$

বামপক্ষ $=$ ডানপক্ষ, তাই সমাধান শুদ্ধ।

**উত্তর:** $y=2$
:::
:::

::: tip শুদ্ধি পরীক্ষা করবে যেভাবে
মান বসাবে সবসময় **প্রশ্নের মূল সমীকরণে**, মাঝের কোনো ধাপে নয়। মাঝের ধাপেই ভুল হয়ে থাকলে সেখানে বসিয়ে ভুল ধরা পড়বে না।
:::
