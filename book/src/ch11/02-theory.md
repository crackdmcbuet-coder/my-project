## ১১.২ অনুপাতের রূপান্তর

একটি সমানুপাত $a:b=c:d$ জানা থাকলে তা থেকে আরও অনেক সত্য সমানুপাত বানানো যায়। এই বানানোর নিয়মগুলোকেই বলে **অনুপাতের রূপান্তর**। এই অনুচ্ছেদে অনুপাতের সব রাশি **ধনাত্মক সংখ্যা**, তাই কোনো রাশিই শূন্য নয় এবং রাশিগুলো দিয়ে নিশ্চিন্তে ভাগ করা যায়।

::: cards ছয়টি নিয়মে আসলে কী করা হয়
- **১. ব্যস্তকরণ**
  দুটি ভগ্নাংশকেই উল্টে দাও।
- **২. একান্তরকরণ**
  মাঝের দুটি রাশি $b$ ও $c$ জায়গা বদলায়।
- **৩. যোজন**
  উভয়পক্ষে $1$ যোগ করো।
- **৪. বিয়োজন**
  উভয়পক্ষ থেকে $1$ বিয়োগ করো।
- **৫. যোজন-বিয়োজন**
  যোজনের ফলকে বিয়োজনের ফল দিয়ে ভাগ করো।
- **৬. সমান অনুপাতের যোগ**
  লবের যোগফল ও হরের যোগফল দিয়ে নতুন ভগ্নাংশ লেখো।
:::

### ব্যস্তকরণ ও একান্তরকরণ

::: concept একই তথ্য, অন্যভাবে বলা
$2$টি কলমের দাম $20$ টাকা, $6$টির দাম $60$ টাকা। তাহলে $2:6=20:60$।

- উল্টে বললে $6:2=60:20$; এটিই **ব্যস্তকরণ**।
- মাঝের দুটি সংখ্যা অদলবদল করলে $2:20=6:60$; এটিই **একান্তরকরণ**। দুই পাশেই অনুপাতের মান $\dfrac{1}{10}$।

দুই ক্ষেত্রেই আড়গুণন করলে একই সমতা মেলে: $2\times60=6\times20=120$।
:::

::: formula নিয়ম ১: ব্যস্তকরণ (Invertendo)
$$a:b=c:d \ \text{ হলে, }\ b:a=d:c$$
:::

**প্রমাণ:** দেওয়া আছে, $\dfrac ab=\dfrac cd$।

$$\begin{aligned}
ad &= bc && [\text{উভয়পক্ষকে } bd \text{ দ্বারা গুণ করে}]\\[5pt]
\frac{ad}{ac} &= \frac{bc}{ac} && [\text{উভয়পক্ষকে } ac \text{ দ্বারা ভাগ করে; } a\neq0,\ c\neq0]\\[5pt]
\frac dc &= \frac ba
\end{aligned}$$

অর্থাৎ $b:a=d:c$। **(প্রমাণিত)**

::: formula নিয়ম ২: একান্তরকরণ (Alternendo)
$$a:b=c:d \ \text{ হলে, }\ a:c=b:d$$
:::

**প্রমাণ:** দেওয়া আছে, $\dfrac ab=\dfrac cd$।

$$\begin{aligned}
ad &= bc && [\text{উভয়পক্ষকে } bd \text{ দ্বারা গুণ করে}]\\[5pt]
\frac{ad}{cd} &= \frac{bc}{cd} && [\text{উভয়পক্ষকে } cd \text{ দ্বারা ভাগ করে; } c\neq0,\ d\neq0]\\[5pt]
\frac ac &= \frac bd
\end{aligned}$$

অর্থাৎ $a:c=b:d$। **(প্রমাণিত)**

::: tip রূপান্তর ঠিক হলো কি না, এক নজরে যাচাই
নতুন সমানুপাতে আড়গুণন করো। যদি আবার $ad=bc$ পাও, রূপান্তর ঠিক আছে। যেমন $a:c=b:d$ থেকে $ad=bc$ আসে, তাই ঠিক; কিন্তু $a:d=b:c$ থেকে $ac=bd$ আসে, তাই ভুল।
:::

::: example অতিরিক্ত উদাহরণ: ব্যস্তকরণ ও একান্তরকরণ
(ক) $\dfrac6x=\dfrac9{12}$ হলে $x$ এর মান কত?

(খ) $\dfrac{x}{y}=\dfrac57$ হলে দেখাও যে, $\dfrac x5=\dfrac y7$।

::: sol
**(ক)** $x$ হরে আছে, তাই আগে ব্যস্তকরণ করি:

$$\begin{aligned}
\frac x6 &= \frac{12}9\\[5pt]
x &= \frac{12\times6}{9}=8
\end{aligned}$$

**উত্তর:** $x=8$

**(খ)** $\dfrac xy=\dfrac57$ এ $a=x,\ b=y,\ c=5,\ d=7$। একান্তরকরণ করে, অর্থাৎ $y$ ও $5$ এর স্থান বদলে পাই, $\dfrac x5=\dfrac y7$। **(দেখানো হলো)**
:::
:::

### যোজন ও বিয়োজন

::: concept এক অংশের বদলে পুরোটাকে তুলনা
একটি শরবতে সিরাপ $2$ কাপ ও পানি $3$ কাপ; আরেকটিতে সিরাপ $4$ কাপ ও পানি $6$ কাপ। সিরাপ : পানি দুটিতেই $\dfrac23$, তাই স্বাদ একই।

এবার **মোট শরবত : পানি** দেখো। প্রথমটিতে $\dfrac{2+3}{3}=\dfrac53$, দ্বিতীয়টিতে $\dfrac{4+6}{6}=\dfrac{10}6=\dfrac53$। এরাও সমান!

কারণ দুই ক্ষেত্রেই আগের অনুপাতের সাথে ঠিক $1$ যোগ হয়েছে: $\dfrac23+1=\dfrac53$।
:::

::: fig চিত্র: $2:3=4:6$ হলে মোট : পানি-ও সমান, $5:3=10:6$
<svg viewBox="0 0 440 226" width="420" class="anim">
<rect x="90" y="40" width="56" height="34" class="fillB sB s1"/>
<rect x="146" y="40" width="84" height="34" class="fillA sA s1"/>
<text x="118" y="62" class="num s1" text-anchor="middle">a = 2</text>
<text x="188" y="62" class="num s1" text-anchor="middle">b = 3</text>
<text x="78" y="62" class="bn s1" text-anchor="end">১ম শরবত</text>
<rect x="90" y="140" width="112" height="34" class="fillB sB s2"/>
<rect x="202" y="140" width="168" height="34" class="fillA sA s2"/>
<text x="146" y="162" class="num s2" text-anchor="middle">c = 4</text>
<text x="286" y="162" class="num s2" text-anchor="middle">d = 6</text>
<text x="78" y="162" class="bn s2" text-anchor="end">২য় শরবত</text>
<path d="M90 82 v8 h140 v-8" class="thin s3"/>
<text x="160" y="107" class="num s3" text-anchor="middle">a + b = 5</text>
<path d="M90 182 v8 h280 v-8" class="thin s4"/>
<text x="230" y="208" class="num s4" text-anchor="middle">c + d = 10</text>
<rect x="250" y="12" width="14" height="14" class="fillB sB"/>
<text x="270" y="24" class="bn">সিরাপ</text>
<rect x="330" y="12" width="14" height="14" class="fillA sA"/>
<text x="350" y="24" class="bn">পানি</text>
</svg>
:::

::: formula নিয়ম ৩: যোজন (Componendo)
$$a:b=c:d \ \text{ হলে, }\ \frac{a+b}{b}=\frac{c+d}{d}$$
:::

**প্রমাণ:** দেওয়া আছে, $\dfrac ab=\dfrac cd$।

$$\begin{aligned}
\frac ab+1 &= \frac cd+1 && [\text{উভয়পক্ষে } 1 \text{ যোগ করে}]\\[5pt]
\frac{a+b}{b} &= \frac{c+d}{d} && \textbf{(প্রমাণিত)}
\end{aligned}$$

::: formula নিয়ম ৪: বিয়োজন (Dividendo)
$$a:b=c:d \ \text{ হলে, }\ \frac{a-b}{b}=\frac{c-d}{d}$$
:::

**প্রমাণ:** দেওয়া আছে, $\dfrac ab=\dfrac cd$।

$$\begin{aligned}
\frac ab-1 &= \frac cd-1 && [\text{উভয়পক্ষ থেকে } 1 \text{ বিয়োগ করে}]\\[5pt]
\frac{a-b}{b} &= \frac{c-d}{d} && \textbf{(প্রমাণিত)}
\end{aligned}$$

::: example অতিরিক্ত উদাহরণ: যোগফল বা বিয়োগফল জানা থাকলে
(ক) একটি শ্রেণিতে ছাত্র : ছাত্রী $=4:5$ এবং মোট শিক্ষার্থী $72$ জন। ছাত্রী কত জন?

(খ) দুটি সংখ্যার অনুপাত $7:4$ এবং তাদের বিয়োগফল $15$। সংখ্যা দুটি কত?

::: sol
**(ক)** ছাত্র $a$ জন ও ছাত্রী $b$ জন হলে $\dfrac ab=\dfrac45$ এবং $a+b=72$।

$$\begin{aligned}
\frac{a+b}{b} &= \frac{4+5}{5} && [\text{যোজন করে}]\\[5pt]
\frac{72}{b} &= \frac95\\[5pt]
b &= \frac{72\times5}{9}=40
\end{aligned}$$

**উত্তর:** ছাত্রী $40$ জন (ছাত্র $32$ জন; $32:40=4:5$)।

**(খ)** সংখ্যা দুটি $a$ ও $b$ হলে $\dfrac ab=\dfrac74$ এবং $a-b=15$।

$$\begin{aligned}
\frac{a-b}{b} &= \frac{7-4}{4} && [\text{বিয়োজন করে}]\\[5pt]
\frac{15}{b} &= \frac34\\[5pt]
b &= \frac{15\times4}{3}=20
\end{aligned}$$

$\therefore a=20+15=35$।

**উত্তর:** $35$ ও $20$
:::
:::

### যোজন-বিয়োজন

যোজন ও বিয়োজন দুটিতেই নিচে একই হর থাকে। তাই একটিকে অন্যটি দিয়ে ভাগ করলে হর কেটে যায়, থাকে কেবল যোগফল ও বিয়োগফলের অনুপাত।

::: formula নিয়ম ৫: যোজন-বিয়োজন (Componendo-Dividendo)
$$a:b=c:d \ \text{ হলে, }\ \frac{a+b}{a-b}=\frac{c+d}{c-d}\qquad [a\neq b,\ c\neq d]$$
:::

**প্রমাণ:** দেওয়া আছে, $\dfrac ab=\dfrac cd$।

যোজন করে পাই,
$$\frac{a+b}{b}=\frac{c+d}{d}\quad\cdots(1)$$

বিয়োজন করে পাই, $\dfrac{a-b}{b}=\dfrac{c-d}{d}$। একে ব্যস্তকরণ করে,
$$\frac{b}{a-b}=\frac{d}{c-d}\quad\cdots(2)$$

$(1)$ ও $(2)$ এর বামপক্ষে বামপক্ষ এবং ডানপক্ষে ডানপক্ষ গুণ করে,
$$\begin{aligned}
\frac{a+b}{b}\times\frac{b}{a-b} &= \frac{c+d}{d}\times\frac{d}{c-d}\\[5pt]
\frac{a+b}{a-b} &= \frac{c+d}{c-d} && \textbf{(প্রমাণিত)}
\end{aligned}$$

শর্তটি কেন লাগে? $a=b$ হলে $a-b=0$, আর শূন্য দিয়ে ভাগ করা যায় না। $\dfrac ab=\dfrac cd$ বলে $a\neq b$ হলে $c\neq d$ আপনা থেকেই হয়। আর $a<b$ হলে $a-b$ ঋণাত্মক হয়, তবু ব্যস্তকরণ চলে; কারণ উল্টাতে হলে রাশিটি শূন্য না হলেই যথেষ্ট।

::: steps সমীকরণে যোজন-বিয়োজন কখন ও কীভাবে
1. **চেনো:** এক পক্ষ $\dfrac{P+Q}{P-Q}$ আকারের কি না দেখো, অর্থাৎ লব ও হরে একই দুটি পদ, শুধু মাঝের চিহ্ন আলাদা।
2. **অন্য পক্ষকে ভগ্নাংশ করো:** ডানপক্ষ $5$ হলে লেখো $\dfrac51$।
3. **প্রয়োগ করো:** দুই পক্ষেই $\dfrac{\text{লব}+\text{হর}}{\text{লব}-\text{হর}}$ লেখো।
4. **সরল করো:** বামপক্ষ হয় $\dfrac{2P}{2Q}=\dfrac PQ$; যোগ-বিয়োগের জটিলতা শেষ।
:::

::: example অতিরিক্ত উদাহরণ: সমীকরণে যোজন-বিয়োজন
সমাধান করো: $\dfrac{3x+4}{3x-4}=5$

::: sol
$$\begin{aligned}
\frac{3x+4}{3x-4} &= \frac51\\[5pt]
\frac{(3x+4)+(3x-4)}{(3x+4)-(3x-4)} &= \frac{5+1}{5-1} && [\text{যোজন-বিয়োজন করে}]\\[5pt]
\frac{6x}{8} &= \frac64\\[5pt]
x &= \frac{6\times8}{4\times6}=2
\end{aligned}$$

**যাচাই:** $x=2$ হলে বামপক্ষ $=\dfrac{6+4}{6-4}=\dfrac{10}{2}=5$।

**উত্তর:** $x=2$
:::
:::

::: example অতিরিক্ত উদাহরণ: আগে সাজানো, পরে যোজন-বিয়োজন
$\dfrac ab=\dfrac cd$ হলে প্রমাণ করো যে, $\dfrac{2a+3b}{2a-3b}=\dfrac{2c+3d}{2c-3d}$, যেখানে $2a\neq3b$।

::: sol
লক্ষ্যে $2a$ ও $3b$ আছে, তাই আগে $\dfrac{2a}{3b}$ তৈরি করি।

$$\begin{aligned}
\frac ab &= \frac cd\\[5pt]
\frac{2a}{3b} &= \frac{2c}{3d} && [\text{উভয়পক্ষকে } \tfrac23 \text{ দ্বারা গুণ করে}]\\[5pt]
\frac{2a+3b}{2a-3b} &= \frac{2c+3d}{2c-3d} && [\text{যোজন-বিয়োজন করে}]
\end{aligned}$$

**(প্রমাণিত)**
:::
:::

::: warn যেখানে ভুল হয়
- **ক্রম গুলিয়ে ফেলা:** বামপক্ষে লব $-$ হর লিখলে ডানপক্ষেও লব $-$ হর লিখতে হবে। এক পাশে $a-b$ আর অন্য পাশে $d-c$ লিখলে চিহ্ন ভুল হয়।
- **শুধু এক পক্ষে প্রয়োগ:** $\dfrac{3x+4}{3x-4}=5$ থেকে $\dfrac{6x}{8}=5$ লেখা ভুল। ডানপক্ষেও $\dfrac{5+1}{5-1}$ করতে হবে।
:::

### সমান অনুপাতের যোগ ও $k$-পদ্ধতি

::: concept একই ঢালে উপরে ওঠা
একটি সিঁড়িপথে $3$ মিটার এগোলে $2$ মিটার ওঠা যায়। একই ঢালে আরও $6$ মিটার এগোলে ওঠা যায় আরও $4$ মিটার। মোটের উপর $9$ মিটার এগিয়ে ওঠা হলো $6$ মিটার। প্রতি ধাপে ঢাল $\dfrac23=\dfrac46$, আর পুরো পথের ঢালও $\dfrac{2+4}{3+6}=\dfrac69=\dfrac23$। ঢাল না বদলালে জোড়া দিলেও তা একই থাকে।
:::

::: fig চিত্র: একই ঢালের দুটি অংশ জোড়া দিলে মোট ঢালও একই, $\dfrac23=\dfrac46=\dfrac{2+4}{3+6}$
<svg viewBox="0 0 400 280" width="370" class="anim">
<polygon points="50,220 140,220 140,160" class="fillA s1"/>
<polygon points="140,160 320,160 320,40" class="fillB s2"/>
<line x1="140" y1="220" x2="320" y2="220" class="dash aux s3"/>
<line x1="320" y1="220" x2="320" y2="160" class="dash aux s3"/>
<line x1="50" y1="220" x2="320" y2="40" pathLength="1" class="draw thick hl s4"/>
<text x="114" y="213" class="num s1" text-anchor="middle">b = 3</text>
<text x="148" y="196" class="num s1">a = 2</text>
<text x="240" y="152" class="num s2" text-anchor="middle">d = 6</text>
<text x="328" y="104" class="num s2">c = 4</text>
<path d="M50 230 v8 h270 v-8" class="thin s3"/>
<text x="185" y="258" class="num tA s3" text-anchor="middle">b + d = 9</text>
<text x="328" y="194" class="num s3">2</text>
</svg>
:::

::: formula নিয়ম ৬: সমান অনুপাতের যোগের নিয়ম
$$\frac ab=\frac cd=\frac ef=\frac gh \ \text{ হলে, প্রত্যেকটি অনুপাত }=\frac{a+c+e+g}{b+d+f+h}$$
:::

**প্রমাণ:** মনে করো, প্রত্যেকটি অনুপাতের সাধারণ মান $k$:
$$\frac ab=\frac cd=\frac ef=\frac gh=k$$

$\therefore a=bk,\quad c=dk,\quad e=fk,\quad g=hk$

$$\begin{aligned}
\frac{a+c+e+g}{b+d+f+h} &= \frac{bk+dk+fk+hk}{b+d+f+h}\\[5pt]
&= \frac{k(b+d+f+h)}{b+d+f+h}\\[5pt]
&= k
\end{aligned}$$

$k$ হলো প্রদত্ত প্রতিটি অনুপাতের মান। $\therefore \dfrac ab=\dfrac cd=\dfrac ef=\dfrac gh=\dfrac{a+c+e+g}{b+d+f+h}$ **(প্রমাণিত)**

নিয়মটি চারটি অনুপাতে সীমাবদ্ধ নয়; দুটি, তিনটি বা আরও বেশি সমান অনুপাতেও একই প্রমাণ চলে।

::: steps $k$-পদ্ধতি: সমানুপাতের প্রমাণে সবচেয়ে কাজের কৌশল
1. **$k$ ধরো:** সমান অনুপাতগুলোর প্রত্যেকটিকে $k$ এর সমান লেখো।
2. **লব সরাও:** প্রতিটি লবকে হর ও $k$ দিয়ে লেখো: $a=bk,\ c=dk$।
3. **বসাও:** যে রাশির মান বা প্রমাণ চাই, তাতে এই মানগুলো বসাও।
4. **কাটো:** সাধারণ উৎপাদক কেটে দাও। প্রমাণের প্রশ্নে বামপক্ষ ও ডানপক্ষ আলাদা করে সরল করে মিলিয়ে দেখাও।
:::

::: example অতিরিক্ত উদাহরণ: যোগের নিয়ম ও $k$-পদ্ধতি
$\dfrac x2=\dfrac y3=\dfrac z5$ হলে,

(ক) $x+y+z=60$ শর্তে $x,\ y,\ z$ এর মান নির্ণয় করো।

(খ) $\dfrac{x^2+y^2}{z^2-xy}$ এর মান নির্ণয় করো।

::: sol
**(ক)** সমান অনুপাতের যোগের নিয়মে,
$$\frac x2=\frac y3=\frac z5=\frac{x+y+z}{2+3+5}=\frac{60}{10}=6$$

$\therefore x=2\times6=12,\quad y=3\times6=18,\quad z=5\times6=30$

**উত্তর:** $x=12,\ y=18,\ z=30$

**(খ)** ধরি $\dfrac x2=\dfrac y3=\dfrac z5=k$। তাহলে $x=2k,\ y=3k,\ z=5k$, যেখানে $k\neq0$।

$$\begin{aligned}
\frac{x^2+y^2}{z^2-xy} &= \frac{(2k)^2+(3k)^2}{(5k)^2-(2k)(3k)}\\[5pt]
&= \frac{4k^2+9k^2}{25k^2-6k^2}\\[5pt]
&= \frac{13k^2}{19k^2}=\frac{13}{19}
\end{aligned}$$

**উত্তর:** $\dfrac{13}{19}$
:::
:::

::: warn এটি ভগ্নাংশের যোগ নয়
ভগ্নাংশের যোগফল $\dfrac ab+\dfrac cd$ আর $\dfrac{a+c}{b+d}$ এক জিনিস নয়। যেমন $\dfrac23+\dfrac46=\dfrac43$, কিন্তু $\dfrac{2+4}{3+6}=\dfrac23$।

আবার অনুপাতগুলো **সমান না হলে** নিয়মটি খাটেই না: $\dfrac12\neq\dfrac23$, আর $\dfrac{1+2}{2+3}=\dfrac35$ এদের কোনোটির সমান নয়।
:::

### এক ছকে ছয় নিয়ম, সংখ্যা দিয়ে যাচাই

::: compare $a:b=c:d$ থেকে কী পাওয়া যায় (যাচাই: $2:3=4:6$)
| নিয়ম | ফল | বামপক্ষ | ডানপক্ষ |
|---|---|---|---|
| ব্যস্তকরণ | $\dfrac ba=\dfrac dc$ | $\dfrac32$ | $\dfrac64=\dfrac32$ |
| একান্তরকরণ | $\dfrac ac=\dfrac bd$ | $\dfrac24=\dfrac12$ | $\dfrac36=\dfrac12$ |
| যোজন | $\dfrac{a+b}b=\dfrac{c+d}d$ | $\dfrac{2+3}3=\dfrac53$ | $\dfrac{4+6}6=\dfrac53$ |
| বিয়োজন | $\dfrac{a-b}b=\dfrac{c-d}d$ | $\dfrac{2-3}3=-\dfrac13$ | $\dfrac{4-6}6=-\dfrac13$ |
| যোজন-বিয়োজন | $\dfrac{a+b}{a-b}=\dfrac{c+d}{c-d}$ | $\dfrac{5}{-1}=-5$ | $\dfrac{10}{-2}=-5$ |
| সমান অনুপাতের যোগ | $\dfrac ab=\dfrac cd=\dfrac{a+c}{b+d}$ | $\dfrac23$ | $\dfrac{2+4}{3+6}=\dfrac23$ |
:::

এখানে $a<b$ বলে বিয়োজনের ফল ঋণাত্মক হয়েছে। তাতে অসুবিধা নেই, কারণ দুই পক্ষ একই সাথে ঋণাত্মক হয়।

### পাঠ্যবইয়ের কাজ

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২০৯) — ক
মাতা ও কন্যার বর্তমান বয়সের সমষ্টি $s$ বছর। $t$ বছর পূর্বে তাদের বয়সের অনুপাত ছিল $r:p$। $x$ বছর পরে তাদের বয়সের অনুপাত কত হবে?

::: sol
অনুপাতটি $t$ বছর আগের, তাই হিসাব শুরু করি সেই সময় থেকে। ধরি, $t$ বছর পূর্বে মাতার বয়স ছিল $rk$ বছর ও কন্যার বয়স $pk$ বছর।

তাহলে বর্তমান বয়স: মাতা $(rk+t)$ বছর, কন্যা $(pk+t)$ বছর।

শর্তমতে,
$$\begin{aligned}
(rk+t)+(pk+t) &= s\\[5pt]
k(r+p) &= s-2t\\[5pt]
k &= \frac{s-2t}{r+p}
\end{aligned}$$

$x$ বছর পরে মাতার বয়স
$$\begin{aligned}
rk+t+x &= \frac{r(s-2t)}{r+p}+(t+x)\\[5pt]
&= \frac{r(s-2t)+(t+x)(r+p)}{r+p}
\end{aligned}$$

একইভাবে $x$ বছর পরে কন্যার বয়স
$$pk+t+x=\frac{p(s-2t)+(t+x)(r+p)}{r+p}$$

অনুপাত নিলে উভয়ের হর $(r+p)$ কেটে যায়।

**উত্তর:** $x$ বছর পরে মাতা ও কন্যার বয়সের অনুপাত
$$\{r(s-2t)+(t+x)(r+p)\}:\{p(s-2t)+(t+x)(r+p)\}$$

**সংখ্যা দিয়ে যাচাই:** মাতা $35$ ও কন্যা $15$ বছর হলে $s=50$; $5$ বছর আগে অনুপাত $30:10=3:1$, তাই $t=5,\ r=3,\ p=1$। $x=10$ বসালে সূত্র দেয় $(3\cdot40+15\cdot4):(1\cdot40+15\cdot4)=180:100=9:5$। সরাসরি $45:25=9:5$; মিলে গেল।
:::
:::

::: tip বয়সের অঙ্কে মনে রাখো
সময়ের সাথে দুজনের বয়সেই **সমান বছর** যোগ হয়, তাই বয়সের অনুপাত বদলে যায়। দুজনের বয়সের সমষ্টি $t$ বছর আগে ছিল $s-2t$ ($s-t$ নয়)।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২০৯) — খ
একটি ল্যাম্পপোস্ট থেকে $p$ মিটার দূরে দাঁড়ানো $r$ মিটার উচ্চতার এক ব্যক্তির ছায়ার দৈর্ঘ্য $s$ মিটার। ল্যাম্পপোস্টের উচ্চতা $p,\ r$ ও $s$ এর মাধ্যমে নির্ণয় করো।

::: sol
::: fig চিত্র: ল্যাম্পপোস্ট $AB$, ব্যক্তি $CD$ ও তাঁর ছায়া $DE$
<svg viewBox="0 0 360 260" width="340" class="anim">
<line x1="30" y1="200" x2="335" y2="200" class="thin"/>
<line x1="60" y1="200" x2="60" y2="50" pathLength="1" class="draw thick s1"/>
<line x1="220" y1="200" x2="220" y2="150" pathLength="1" class="draw thick sB s2"/>
<line x1="60" y1="50" x2="300" y2="200" class="dash hl s3"/>
<line x1="220" y1="200" x2="300" y2="200" pathLength="1" class="draw thick sA s4"/>
<path d="M60 188 h12 v12" class="thin s1"/>
<path d="M220 190 h10 v10" class="thin s2"/>
<path d="M 278 200 A 22 22 0 0 1 281.3 188.3" class="arc s4"/>
<circle cx="60" cy="50" r="4" class="dot s1"/>
<text x="60" y="38" class="lbl s1" text-anchor="middle">A</text>
<text x="48" y="216" class="lbl s1" text-anchor="middle">B</text>
<text x="226" y="142" class="lbl s2">C</text>
<text x="220" y="217" class="lbl s2" text-anchor="middle">D</text>
<text x="308" y="217" class="lbl s4" text-anchor="middle">E</text>
<text x="48" y="130" class="lbl s1" text-anchor="end">h</text>
<text x="208" y="184" class="lbl s2" text-anchor="end">r</text>
<path d="M60 224 v8 h158 v-8" class="thin s5"/>
<text x="139" y="249" class="lbl s5" text-anchor="middle">p</text>
<path d="M222 224 v8 h78 v-8" class="thin s5"/>
<text x="261" y="249" class="lbl s5" text-anchor="middle">s</text>
</svg>
:::

ধরি, ল্যাম্পপোস্টের উচ্চতা $AB=h$ মিটার। ব্যক্তির উচ্চতা $CD=r$, ল্যাম্পপোস্ট থেকে দূরত্ব $BD=p$ এবং ছায়া $DE=s$ মিটার। তাহলে $BE=BD+DE=p+s$।

ল্যাম্পপোস্ট ও ব্যক্তি উভয়েই ভূমির উপর লম্ব। আলোকরশ্মি $A$ থেকে $C$ ছুঁয়ে $E$ বিন্দুতে পড়ে।

$\triangle ABE$ ও $\triangle CDE$-এ,

- $\angle ABE=\angle CDE=90^\circ$
- $\angle AEB=\angle CED$ [একই কোণ]

$\therefore$ ত্রিভুজ দুটি সদৃশকোণী, তাই সদৃশ; এদের অনুরূপ বাহুগুলো সমানুপাতিক।

$$\begin{aligned}
\frac{AB}{CD} &= \frac{BE}{DE}\\[5pt]
\frac hr &= \frac{p+s}{s}\\[5pt]
h &= \frac{r(p+s)}{s}
\end{aligned}$$

**উত্তর:** ল্যাম্পপোস্টের উচ্চতা $\dfrac{r(p+s)}{s}$ মিটার।
:::
:::

::: warn ছায়ার অঙ্কে বড় ত্রিভুজের ভূমি
বড় ত্রিভুজের ভূমি শুধু $p$ নয়, $p+s$; কারণ আলোকরশ্মি মাটিতে পড়ে ছায়ার শেষ মাথায়।
:::
