### সান্ত ও অনন্ত সেট (Finite and Infinite Sets)

::: concept গণনা মানে আসলে কী?
$A=\{15,16,17,18,19,20,21,22\}$ এর সদস্য গোনার সময় তুমি একেকটির দিকে আঙুল তুলে বলো “এক, দুই, তিন, …, আট”। অর্থাৎ প্রতিটি সদস্যের গায়ে $1,2,3,\ldots$ এর একটি করে নম্বর বসাও। তাই **গণনা হলো $\{1,2,\ldots,m\}$ সেটের সাথে এক-এক মিল করা**; শেষ নম্বরটিই সদস্য সংখ্যা। এখানে শেষ নম্বর $8$।
:::

::: fig চিত্র: $\{1,2,\ldots,8\}$ এর সাথে মিলিয়ে $A$ সেট গণনা
<svg viewBox="0 0 360 234" width="360" class="anim">
<ellipse cx="95" cy="117" rx="46" ry="109" class="fillA sA"/>
<ellipse cx="265" cy="117" rx="46" ry="109" class="fillC sC"/>
<text x="33" y="122" class="lbl tA" text-anchor="middle">A</text>
<text x="327" y="122" class="lbl tC" text-anchor="middle">B</text>
<text x="95" y="41.5" class="num" text-anchor="middle">15</text>
<text x="265" y="41.5" class="num" text-anchor="middle">1</text>
<line x1="115" y1="36.5" x2="245" y2="36.5" class="arrow2 s1"/>
<text x="95" y="64.5" class="num" text-anchor="middle">16</text>
<text x="265" y="64.5" class="num" text-anchor="middle">2</text>
<line x1="115" y1="59.5" x2="245" y2="59.5" class="arrow2 s2"/>
<text x="95" y="87.5" class="num" text-anchor="middle">17</text>
<text x="265" y="87.5" class="num" text-anchor="middle">3</text>
<line x1="115" y1="82.5" x2="245" y2="82.5" class="arrow2 s3"/>
<text x="95" y="110.5" class="num" text-anchor="middle">18</text>
<text x="265" y="110.5" class="num" text-anchor="middle">4</text>
<line x1="115" y1="105.5" x2="245" y2="105.5" class="arrow2 s4"/>
<text x="95" y="133.5" class="num" text-anchor="middle">19</text>
<text x="265" y="133.5" class="num" text-anchor="middle">5</text>
<line x1="115" y1="128.5" x2="245" y2="128.5" class="arrow2 s5"/>
<text x="95" y="156.5" class="num" text-anchor="middle">20</text>
<text x="265" y="156.5" class="num" text-anchor="middle">6</text>
<line x1="115" y1="151.5" x2="245" y2="151.5" class="arrow2 s6"/>
<text x="95" y="179.5" class="num" text-anchor="middle">21</text>
<text x="265" y="179.5" class="num" text-anchor="middle">7</text>
<line x1="115" y1="174.5" x2="245" y2="174.5" class="arrow2 s7"/>
<text x="95" y="202.5" class="num" text-anchor="middle">22</text>
<text x="265" y="202.5" class="num" text-anchor="middle">8</text>
<line x1="115" y1="197.5" x2="245" y2="197.5" class="arrow2 s8"/>
</svg>
:::

::: formula সংজ্ঞা ৩: সান্ত ও অনন্ত সেট
গণনা করে যে সেটের সদস্য সংখ্যা নির্ধারণ করা যায় তাকে **সান্ত সেট** বলে। যে সেট সান্ত নয় তাকে **অনন্ত সেট** বলে।

- (ক) ফাঁকা সেট $\varnothing$ সান্ত; এর সদস্য সংখ্যা $0$।
- (খ) $m\in N$ এবং $A\sim J_m=\{1,2,3,\ldots,m\}$ হলে $A$ সান্ত এবং এর সদস্য সংখ্যা $m$।
- (গ) $A$ সান্ত হলে তার সদস্য সংখ্যাকে $n(A)$ লেখা হয়।
:::

$J_m$ হলো আমাদের গোনার “মাপকাঠি”। যেমন $J_1=\{1\}$, $J_2=\{1,2\}$, $J_3=\{1,2,3\}$।

::: cards মনে রাখার তিনটি কথা (দ্রষ্টব্য)
- **(ক) $n(J_m)=m$**
  $J_1,J_2,J_3,\ldots$ প্রত্যেকে $N$ এর সান্ত উপসেট; $J_m\sim J_m$, তাই $n(J_1)=1$, $n(J_2)=2$, $n(J_3)=3$।
- **(খ) $n(A)$ শুধু সান্ত সেটের**
  $n(A)$ লেখা থাকলেই ধরে নেবে $A$ সান্ত। অনন্ত সেটের নির্দিষ্ট সদস্য সংখ্যা নেই।
- **(গ) সমতুল হলে সংখ্যা সমান**
  $A\sim B$ এবং একটি সান্ত হলে অন্যটিও সান্ত, আর $n(A)=n(B)$।
:::

(গ) কেন সত্য? $A$ সান্ত ও অশূন্য হলে $A\sim J_m$। $B\sim A$ এবং $A\sim J_m$, তাই প্রতিজ্ঞা ৫ থেকে $B\sim J_m$। ফলে $n(B)=m=n(A)$। আর $A=\varnothing$ হলে $B$ তেও কোনো সদস্য থাকতে পারে না, তাই $n(B)=0=n(A)$।

::: tree সেটের শ্রেণিবিন্যাস: সদস্য গুনে শেষ করা যায় কি?
- **সেট**
  - **সান্ত সেট** — গুনে শেষ করা যায়
    - **ফাঁকা সেট** — $n(\varnothing)=0$
    - **অশূন্য সান্ত সেট** — $A\sim J_m$, $n(A)=m$
  - **অনন্ত সেট** — গোনা কখনো শেষ হয় না
    - **তালিকার শেষ নেই** — $N$, $\{2,4,6,\ldots\}$
    - **ব্যবধি** — $(a,b)$, $[a,b]$ ইত্যাদি
:::

::: example বাড়তি উদাহরণ: এক-এক মিল দিয়ে গণনা
$A=\{4,7,10,\ldots,100\}$ সান্ত কি না দেখাও এবং $n(A)$ নির্ণয় করো।

::: sol
পরপর দুটি উপাদানের পার্থক্য $3$। তাই $k$-তম উপাদান $=4+3(k-1)=3k+1$।

শেষ উপাদানের জন্য
$$\begin{aligned}
3k+1 &= 100\\
3k &= 99\\
k &= 33
\end{aligned}$$
$k=1,2,\ldots,33$ বসালে $A$ এর প্রতিটি উপাদান পাওয়া যায়, আর $3k+1=3m+1$ হলে $k=m$, তাই ভিন্ন $k$ এর সঙ্গী ভিন্ন। সুতরাং $J_{33}\leftrightarrow A:\ k\leftrightarrow 3k+1$ একটি এক-এক মিল, অর্থাৎ $A\sim J_{33}$।

**উত্তর:** $A$ সান্ত সেট এবং $n(A)=33$
:::
:::

::: example বাড়তি উদাহরণ: সান্ত না অনন্ত?
কোনটি সান্ত, কোনটি অনন্ত? সান্ত হলে সদস্য সংখ্যা লেখো।

(ক) $\{x\in N: x^2<50\}$  (খ) $\{x\in R: 1<x<2\}$  (গ) $\{x\in Z: 1<x<2\}$  (ঘ) $\{5,10,15,\ldots\}$

::: sol
- (ক) $7^2=49<50$ কিন্তু $8^2=64>50$। সেটটি $\{1,2,3,4,5,6,7\}$ — **সান্ত**, সদস্য সংখ্যা $7$।
- (খ) এটি ব্যবধি $(1,2)$; $1$ ও $2$ এর মাঝে অসংখ্য বাস্তব সংখ্যা — **অনন্ত**।
- (গ) $1$ ও $2$ এর মাঝে কোনো পূর্ণসংখ্যা নেই, সেটটি $\varnothing$ — **সান্ত**, সদস্য সংখ্যা $0$।
- (ঘ) $5$ এর গুণিতকের শেষ নেই — **অনন্ত**।
:::
:::

::: warn দৈর্ঘ্য ছোট মানেই সান্ত নয়
$(1,2)$ ব্যবধির দৈর্ঘ্য মাত্র $1$, তবু এতে অসংখ্য সদস্য। “সীমিত জায়গা” আর “সীমিত সদস্য” এক কথা নয়। আবার $\{1,2,3,\ldots,1000000\}$ বিশাল হলেও সান্ত।
:::

### প্রতিজ্ঞা ৬ ও ৭: সান্ত আর অনন্তের আসল পার্থক্য

::: formula প্রতিজ্ঞা ৬
$A$ সান্ত সেট এবং $B$, $A$ এর **প্রকৃত উপসেট** হলে, $B$ ও সান্ত এবং $n(B)<n(A)$।
:::

ঝুড়ি থেকে অন্তত একটি আম সরালে আম কমবেই। যেমন $A=\{1,2,3,4,5\}$ ও $B=\{2,4\}$ হলে $B\subset A$ এবং $n(B)=2<5=n(A)$। ফলে সান্ত সেট কখনো নিজের কোনো প্রকৃত উপসেটের সমতুল হতে পারে না; হলে $n(B)=n(A)$ হতো।

::: formula প্রতিজ্ঞা ৭
$A$ অনন্ত সেট হবে **যদি ও কেবল যদি** $A$ তার কোনো একটি প্রকৃত উপসেটের সমতুল হয়।
:::

“যদি ও কেবল যদি” মানে কথাটি দুই দিকেই খাটে: অনন্ত হলে এমন প্রকৃত উপসেট পাওয়া যাবে, আবার এমন উপসেট পাওয়া গেলেই সেটটি অনন্ত। (পাঠ্যবইয়ে প্রতিজ্ঞা ৬ ও ৭ প্রমাণ ছাড়া দেওয়া আছে; তোমাকে ব্যবহার জানতে হবে।)

::: compare সান্ত বনাম অনন্ত সেট
| বৈশিষ্ট্য | সান্ত সেট | অনন্ত সেট |
|---|---|---|
| গণনা | শেষ হয় | শেষ হয় না |
| $n(A)$ | নির্দিষ্ট সংখ্যা | লেখা যায় না |
| নিজের কোনো প্রকৃত উপসেটের সমতুল? | কখনোই নয় | হ্যাঁ, অন্তত একটির |
| উদাহরণ | $\{15,16,\ldots,22\}$ | $N$ |
:::

::: example বাড়তি উদাহরণ: $N$ অনন্ত সেট
প্রতিজ্ঞা ৭ ব্যবহার করে দেখাও যে, স্বাভাবিক সংখ্যার সেট $N$ একটি অনন্ত সেট।

::: sol
ধরি $A=\{2,4,6,\ldots\}$।

- $A$ এর প্রতিটি সদস্য $N$ এ আছে, কিন্তু $1\in N$ হলেও $1\notin A$। তাই $A$, $N$ এর প্রকৃত উপসেট।
- উদাহরণ ১৪ এ দেখেছি, $n\leftrightarrow 2n$ নিয়মে $N\sim A$।

অর্থাৎ $N$ তার একটি প্রকৃত উপসেটের সমতুল। প্রতিজ্ঞা ৭ অনুসারে $N$ অনন্ত সেট। **(দেখানো হলো)**
:::
:::

::: steps কোনো সেট অনন্ত দেখানোর ধাপ
1. **একটি প্রকৃত উপসেট নাও:** যেমন প্রথম সদস্যটি বাদ দাও।
2. **মিলের নিয়ম লেখো:** সেট ও উপসেটের মধ্যে $x\leftrightarrow\ldots$ আকারে।
3. **এক-এক যাচাই করো:** ভিন্নের সঙ্গী ভিন্ন, কেউ বাদ নেই।
4. **প্রতিজ্ঞা ৭ প্রয়োগ করো:** সেটটি অনন্ত।
:::

### সান্ত সেটের উপাদান সংখ্যা

::: concept আলাদা দুই ঝুড়ির ফল
এক ঝুড়িতে $5$টি আম, অন্যটিতে $4$টি লিচু। একসাথে গুনতে প্রথমে আমগুলোকে $1$ থেকে $5$ নম্বর দাও, তারপর থেমে না গিয়ে লিচুগুলোকে $6,7,8,9$ নম্বর দাও। মোট $5+4=9$। কোনো ফল দুই ঝুড়িতে নেই বলেই সরাসরি যোগ করা গেল।
:::

ধরো $n(A)=p>0$, $n(B)=q>0$ এবং $A\cap B=\varnothing$। প্রথমে $A$ এর সদস্যদের $1,2,\ldots,p$ নম্বর দাও। $B$ এর যে সদস্যের নিজস্ব নম্বর $k$, তাকে নতুন নম্বর দাও $p+k$; তাহলে $B$ পায় $p+1,p+2,\ldots,p+q$।

::: fig চিত্র: $A\cup B$ এর সদস্যদের $1$ থেকে $p+q$ পর্যন্ত নম্বর দেওয়া
<svg viewBox="0 0 526 216" width="520" class="anim">
<ellipse cx="132" cy="48" rx="116" ry="22" class="fillA sA"/>
<text x="132" y="18" class="lbl b" text-anchor="middle">A</text>
<circle cx="40" cy="48" r="3" class="dot"/>
<line x1="40" y1="58" x2="40" y2="96" class="arrow2 s1"/>
<text x="40" y="115" class="num s1" text-anchor="middle">1</text>
<line x1="40" y1="122" x2="40" y2="160" class="arrow2 s3"/>
<text x="40" y="180" class="num small b s3" text-anchor="middle">1</text>
<circle cx="86" cy="48" r="3" class="dot"/>
<line x1="86" y1="58" x2="86" y2="96" class="arrow2 s1"/>
<text x="86" y="115" class="num s1" text-anchor="middle">2</text>
<line x1="86" y1="122" x2="86" y2="160" class="arrow2 s3"/>
<text x="86" y="180" class="num small b s3" text-anchor="middle">2</text>
<circle cx="132" cy="48" r="3" class="dot"/>
<line x1="132" y1="58" x2="132" y2="96" class="arrow2 s1"/>
<text x="132" y="115" class="num s1" text-anchor="middle">3</text>
<line x1="132" y1="122" x2="132" y2="160" class="arrow2 s3"/>
<text x="132" y="180" class="num small b s3" text-anchor="middle">3</text>
<text x="178" y="53" class="num" text-anchor="middle">⋯</text>
<line x1="178" y1="58" x2="178" y2="96" class="arrow2 s1"/>
<text x="178" y="115" class="num s1" text-anchor="middle">⋯</text>
<line x1="178" y1="122" x2="178" y2="160" class="arrow2 s3"/>
<text x="178" y="180" class="num small b s3" text-anchor="middle">⋯</text>
<circle cx="224" cy="48" r="3" class="dot"/>
<line x1="224" y1="58" x2="224" y2="96" class="arrow2 s1"/>
<text x="224" y="115" class="lbl s1" text-anchor="middle">p</text>
<line x1="224" y1="122" x2="224" y2="160" class="arrow2 s3"/>
<text x="224" y="180" class="lbl small b s3" text-anchor="middle">p</text>
<ellipse cx="392" cy="48" rx="116" ry="22" class="fillC sC"/>
<text x="392" y="18" class="lbl b" text-anchor="middle">B</text>
<circle cx="300" cy="48" r="3" class="dot"/>
<line x1="300" y1="58" x2="300" y2="96" class="arrow2 s2"/>
<text x="300" y="115" class="num s2" text-anchor="middle">1</text>
<line x1="300" y1="122" x2="300" y2="160" class="arrow2 s4"/>
<text x="300" y="180" class="lbl small b s4" text-anchor="middle">p+1</text>
<circle cx="346" cy="48" r="3" class="dot"/>
<line x1="346" y1="58" x2="346" y2="96" class="arrow2 s2"/>
<text x="346" y="115" class="num s2" text-anchor="middle">2</text>
<line x1="346" y1="122" x2="346" y2="160" class="arrow2 s4"/>
<text x="346" y="180" class="lbl small b s4" text-anchor="middle">p+2</text>
<circle cx="392" cy="48" r="3" class="dot"/>
<line x1="392" y1="58" x2="392" y2="96" class="arrow2 s2"/>
<text x="392" y="115" class="num s2" text-anchor="middle">3</text>
<line x1="392" y1="122" x2="392" y2="160" class="arrow2 s4"/>
<text x="392" y="180" class="lbl small b s4" text-anchor="middle">p+3</text>
<text x="438" y="53" class="num" text-anchor="middle">⋯</text>
<line x1="438" y1="58" x2="438" y2="96" class="arrow2 s2"/>
<text x="438" y="115" class="num s2" text-anchor="middle">⋯</text>
<line x1="438" y1="122" x2="438" y2="160" class="arrow2 s4"/>
<text x="438" y="180" class="num small b s4" text-anchor="middle">⋯</text>
<circle cx="484" cy="48" r="3" class="dot"/>
<line x1="484" y1="58" x2="484" y2="96" class="arrow2 s2"/>
<text x="484" y="115" class="lbl s2" text-anchor="middle">q</text>
<line x1="484" y1="122" x2="484" y2="160" class="arrow2 s4"/>
<text x="484" y="180" class="lbl small b s4" text-anchor="middle">p+q</text>
<rect x="18" y="164" width="490" height="24" rx="8" class="hl s5"/>
<text x="263" y="208" class="lbl tB s5" text-anchor="middle">J<tspan class="small" dy="4">p+q</tspan><tspan dy="-4"> = {1, 2, …, p+q}</tspan></text>
</svg>
:::

$1$ থেকে $p+q$ প্রতিটি নম্বর ঠিক একবার ব্যবহৃত হলো। তাই $A\cup B\sim J_{p+q}$, অর্থাৎ $n(A\cup B)=p+q=n(A)+n(B)$।

::: formula প্রতিজ্ঞা ৮
$A$ ও $B$ **পরস্পর নিশ্ছেদ সান্ত** সেট হলে
$$n(A\cup B)=n(A)+n(B)$$
$A,B,C,D$ পরস্পর নিশ্ছেদ (যেকোনো দুটির ছেদ $\varnothing$) সান্ত সেট হলে
$$n(A\cup B\cup C)=n(A)+n(B)+n(C)$$
$$n(A\cup B\cup C\cup D)=n(A)+n(B)+n(C)+n(D)$$
:::

তিন সেটের সূত্রটি দুই সেটের সূত্র থেকেই আসে। $(A\cup B)\cap C=(A\cap C)\cup(B\cap C)=\varnothing$, অর্থাৎ $A\cup B$ ও $C$ নিশ্ছেদ। তাই
$$\begin{aligned}
n(A\cup B\cup C) &= n(A\cup B)+n(C)\\
&= n(A)+n(B)+n(C)
\end{aligned}$$
একইভাবে $D$ যোগ করলে চার সেটের সূত্র পাওয়া যায়।

::: example বাড়তি উদাহরণ: নিশ্ছেদ সেটের যোগ
$A=\{1,3,5,7\}$, $B=\{2,4,6\}$, $C=\{10,20\}$ হলে $n(A\cup B\cup C)$ নির্ণয় করো।

::: sol
$A\cap B=\varnothing$, $B\cap C=\varnothing$, $A\cap C=\varnothing$; সেট তিনটি পরস্পর নিশ্ছেদ। তাই
$$n(A\cup B\cup C)=n(A)+n(B)+n(C)=4+3+2=9$$
**মিলিয়ে দেখি:** $A\cup B\cup C=\{1,2,3,4,5,6,7,10,20\}$, সদস্য $9$টি।

**উত্তর:** $9$
:::
:::

### প্রতিজ্ঞা ৯: যেকোনো দুটি সান্ত সেট

::: concept দুবার গোনা থেকে সাবধান
$A=\{1,2,3,4\}$ ও $B=\{3,4,5\}$। $n(A)+n(B)=4+3=7$, অথচ $A\cup B=\{1,2,3,4,5\}$ এর সদস্য $5$টি। বাড়তি $2$ এলো কোথা থেকে? $3$ ও $4$ দুই সেটেই আছে, তাই এরা দুবার গোনা হয়েছে। একবার বাদ দিলেই ঠিক: $4+3-2=5$।
:::

::: formula প্রতিজ্ঞা ৯
যেকোনো **সান্ত** সেট $A$ ও $B$ এর জন্য
$$n(A\cup B)=n(A)+n(B)-n(A\cap B)$$
:::

::: fig চিত্র: $A\cup B$ এর তিনটি নিশ্ছেদ টুকরো
<svg viewBox="0 0 346 222" width="340" class="anim">
<rect x="20" y="20" width="300" height="190"/>
<text x="334" y="34" class="lbl" text-anchor="middle">U</text>
<path d="M170,60.55 A70 70 0 1 0 170,175.45 A70 70 0 0 1 170,60.55 Z" class="fillA s1"/>
<path d="M170,60.55 A70 70 0 0 1 170,175.45 A70 70 0 0 1 170,60.55 Z" class="fillB s2"/>
<path d="M170,60.55 A70 70 0 1 1 170,175.45 A70 70 0 0 0 170,60.55 Z" class="fillC s3"/>
<text x="74" y="54" class="lbl b" text-anchor="middle">A</text>
<text x="266" y="54" class="lbl b" text-anchor="middle">B</text>
<text x="100" y="123" class="lbl s1" text-anchor="middle">A \ B</text>
<text x="170" y="123" class="lbl s2" text-anchor="middle">A ∩ B</text>
<text x="240" y="123" class="lbl s3" text-anchor="middle">B \ A</text>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ সান্ত সেট। প্রমাণ করতে হবে, $n(A\cup B)=n(A)+n(B)-n(A\cap B)$।

**প্রমাণ:** ভেনচিত্রে $A\setminus B$, $A\cap B$ ও $B\setminus A$ টুকরো তিনটি পরস্পর নিশ্ছেদ: কোনো উপাদান একই সাথে “শুধু $A$ তে”, “দুটিতেই” ও “শুধু $B$ তে” — এর একটির বেশি জায়গায় থাকতে পারে না। $A$ ও $B$ সান্ত, তাই এদের উপসেট এই টুকরোগুলোও সান্ত। ফলে প্রতিজ্ঞা ৮ ব্যবহার করা যায়।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $A=(A\setminus B)\cup(A\cap B)$ | $A$ এর সদস্য হয় $B$ তে নেই, নয়তো $B$ তেও আছে |
| ২. $B=(B\setminus A)\cup(A\cap B)$ | একই যুক্তি |
| ৩. $A\cup B=(A\setminus B)\cup(A\cap B)\cup(B\setminus A)$ | ধাপ ১ ও ২ |
| ৪. $n(A)=n(A\setminus B)+n(A\cap B)$ | ধাপ ১ ও প্রতিজ্ঞা ৮ |
| ৫. $n(B)=n(B\setminus A)+n(A\cap B)$ | ধাপ ২ ও প্রতিজ্ঞা ৮ |
| ৬. $n(A\cup B)=n(A\setminus B)+n(A\cap B)+n(B\setminus A)$ | ধাপ ৩ ও প্রতিজ্ঞা ৮ |
| ৭. $n(A\setminus B)=n(A)-n(A\cap B)$ এবং $n(B\setminus A)=n(B)-n(A\cap B)$ | ধাপ ৪ ও ৫ থেকে পক্ষান্তর |

ধাপ ৭ এর মান ধাপ ৬ এ বসিয়ে,
$$\begin{aligned}
n(A\cup B) &= \{n(A)-n(A\cap B)\}+n(A\cap B)+\{n(B)-n(A\cap B)\}\\
&= n(A)+n(B)-n(A\cap B)
\end{aligned}$$
**(প্রমাণিত)**

::: tip এক সূত্র, চার কাজ
- $n(A\cap B)=n(A)+n(B)-n(A\cup B)$
- শুধু $A$ তে আছে: $n(A\setminus B)=n(A)-n(A\cap B)$
- শুধু $B$ তে আছে: $n(B\setminus A)=n(B)-n(A\cap B)$
- $A\cap B=\varnothing$ হলে $n(A\cap B)=0$; তখন প্রতিজ্ঞা ৯ থেকেই প্রতিজ্ঞা ৮ পাওয়া যায়।
:::

::: example বাড়তি উদাহরণ: সংযোগের সদস্য সংখ্যা
$1$ থেকে $30$ পর্যন্ত কতগুলো সংখ্যা $2$ অথবা $3$ দ্বারা বিভাজ্য?

::: sol
ধরি $A$ = $2$ এর গুণিতকগুলোর সেট, $B$ = $3$ এর গুণিতকগুলোর সেট ($1$ থেকে $30$ এর মধ্যে)।

- $A=\{2,4,\ldots,30\}$, $n(A)=30\div2=15$
- $B=\{3,6,\ldots,30\}$, $n(B)=30\div3=10$
- $A\cap B$ = $6$ এর গুণিতক $=\{6,12,18,24,30\}$, $n(A\cap B)=5$

$$n(A\cup B)=15+10-5=20$$
**উত্তর:** $20$টি
:::
:::

::: example বাড়তি উদাহরণ: ছেদ ও “শুধু” অংশ
$n(A)=12$, $n(B)=9$ এবং $n(A\cup B)=16$ হলে $n(A\cap B)$, $n(A\setminus B)$ ও $n(B\setminus A)$ নির্ণয় করো।

::: sol
$$\begin{aligned}
n(A\cap B) &= n(A)+n(B)-n(A\cup B)\\
&= 12+9-16=5\\
n(A\setminus B) &= 12-5=7\\
n(B\setminus A) &= 9-5=4
\end{aligned}$$
**মিলিয়ে দেখি:** $7+5+4=16=n(A\cup B)$, ঠিক আছে।

**উত্তর:** $5$, $7$ ও $4$
:::
:::
