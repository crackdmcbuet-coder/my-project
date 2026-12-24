## ২.২ ভেনচিত্র, উপসেট ও সেট প্রক্রিয়া

আগের অনুচ্ছেদে একটি একটি করে সেট চিনেছ। এবার দেখব দুই বা তার বেশি সেট পাশাপাশি রাখলে তাদের মধ্যে কী সম্পর্ক হয়, আর একাধিক সেট থেকে নতুন সেট কীভাবে তৈরি হয়।

### ভেনচিত্র (Venn-Diagram)

::: concept ছবিতে সেট
ভাবো, মেঝেতে চক দিয়ে দুটি গোল দাগ কাটা হলো। যারা ক্রিকেট খেলে তারা প্রথম দাগের ভেতরে, যারা ফুটবল খেলে তারা দ্বিতীয় দাগের ভেতরে দাঁড়াবে। যে দুটোই খেলে, তাকে দাঁড়াতে হবে এমন জায়গায় যা **দুই দাগেরই ভেতরে**। যে কোনোটিই খেলে না, সে থাকবে দুই দাগের বাইরে।

সেটকে এভাবে সমতলের আবদ্ধ চিত্র (আয়ত, বৃত্ত, ত্রিভুজ ইত্যাদি) দিয়ে দেখালে তাকে **ভেনচিত্র** বলে। পদ্ধতিটি জন ভেন (১৮৩৪–১৯২৩)-এর দেওয়া, তাঁর নামেই এর নাম।
:::

সাধারণত আয়ত দিয়ে বোঝানো হয় আলোচনার সব উপাদানের সেট (সার্বিক সেট $U$), আর তার ভেতরে বৃত্ত দিয়ে অন্য সেটগুলো। দুটি সেট পরস্পরের সাপেক্ষে কেমন থাকতে পারে, নিচের ছবিতে দেখো।

::: fig চিত্র: ভেনচিত্রে দুটি সেটের চার রকম অবস্থান
<svg viewBox="0 0 560 150" width="540" class="anim">
<rect x="5" y="8" width="130" height="110" class="thin"/>
<text x="123" y="24" class="lbl" text-anchor="middle">U</text>
<circle cx="67" cy="64" r="44" class="fillA s1"/>
<circle cx="77" cy="72" r="21" class="fillB s1"/>
<text x="45" y="48" class="lbl s1" text-anchor="middle">A</text>
<text x="77" y="77" class="lbl s1" text-anchor="middle">B</text>
<text x="70" y="140" class="bn s1" text-anchor="middle">B, A এর উপসেট</text>
<rect x="145" y="8" width="130" height="110" class="thin"/>
<text x="263" y="24" class="lbl" text-anchor="middle">U</text>
<circle cx="191" cy="66" r="32" class="fillA s2"/>
<circle cx="229" cy="66" r="32" class="fillB s2"/>
<path d="M 210 40.25 A 32 32 0 0 1 210 91.75 A 32 32 0 0 1 210 40.25 Z" class="fillC s2"/>
<circle cx="191" cy="66" r="32" class="s2"/>
<text x="179" y="71" class="lbl s2" text-anchor="middle">A</text>
<text x="241" y="71" class="lbl s2" text-anchor="middle">B</text>
<text x="210" y="140" class="bn s2" text-anchor="middle">আংশিক মিল</text>
<rect x="285" y="8" width="130" height="110" class="thin"/>
<text x="403" y="24" class="lbl" text-anchor="middle">U</text>
<circle cx="319" cy="68" r="26" class="fillA s3"/>
<circle cx="379" cy="68" r="26" class="fillB s3"/>
<text x="319" y="73" class="lbl s3" text-anchor="middle">A</text>
<text x="379" y="73" class="lbl s3" text-anchor="middle">B</text>
<text x="350" y="140" class="bn s3" text-anchor="middle">নিশ্ছেদ</text>
<rect x="425" y="8" width="130" height="110" class="thin"/>
<text x="543" y="24" class="lbl" text-anchor="middle">U</text>
<circle cx="487" cy="66" r="38" class="fillC s4"/>
<text x="487" y="71" class="lbl s4" text-anchor="middle">A = B</text>
<text x="490" y="140" class="bn s4" text-anchor="middle">সমান সেট</text>
</svg>
:::

### উপসেট (Subset)

::: concept বড় ঝুড়ি থেকে ছোট ঝুড়ি
তোমার ঝুড়িতে দুটি ফল আছে: $A=\{a,b\}$। বন্ধুকে কিছু ফল দেবে। কী কী ভাবে দিতে পারো?

- দুটোই দিলে: $\{a,b\}$
- একটি দিলে: $\{a\}$ অথবা $\{b\}$
- কিছুই না দিলে: $\varnothing$

$A$-এর উপাদান দিয়ে এই যে $4$টি সেট বানানো গেল, এর প্রতিটিই $A$-এর **উপসেট**। বাইরের কোনো ফল মেশালে সেটি আর উপসেট থাকে না।
:::

::: formula উপসেট
$B$ সেটের **প্রত্যেকটি** উপাদান $A$ সেটেও থাকলে $B$ কে $A$-এর উপসেট বলে। লেখা হয় $B\subseteq A$, পড়া হয়: $B$, $A$ এর উপসেট ($B$ is a subset of $A$)।

- প্রত্যেক সেট নিজের উপসেট: $A\subseteq A$
- ফাঁকা সেট যেকোনো সেটের উপসেট: $\varnothing\subseteq A$
:::

**$\varnothing$ কেন সব সেটের উপসেট?** $B\subseteq A$ মিথ্যা হতে হলে $B$-তে এমন একটি উপাদান থাকতে হবে যা $A$-তে নেই। $\varnothing$-এ কোনো উপাদানই নেই, তাই এমন উপাদান দেখানো অসম্ভব। সুতরাং $\varnothing\subseteq A$ সব সময় সত্য।

যেমন $P=\{1,2,3\}$, $Q=\{2,3\}$ ও $R=\{1,3\}$ হলে $Q$ ও $R$-এর সব উপাদান $P$-তে আছে। তাই $Q\subseteq P$, $R\subseteq P$, আবার $P\subseteq P$। কিন্তু $Q\not\subseteq R$, কারণ $2\in Q$ অথচ $2\notin R$।

::: warn $\in$ আর $\subseteq$ এক নয়
$\in$ বসে **উপাদান ও সেটের** মাঝে, $\subseteq$ বসে **সেট ও সেটের** মাঝে। $A=\{a,b\}$ হলে

- $a\in A$ সঠিক, $\{a\}\subseteq A$ সঠিক।
- $\{a\}\in A$ ভুল, $a\subseteq A$ ভুল।
:::

### প্রকৃত উপসেট (Proper Subset)

::: concept "পুরোটা" বাদে বাকি সব উপসেট
$\{a,b\}$ থেকে বানানো চারটি উপসেটের মধ্যে $\{a,b\}$ নিজে মূল সেটেরই সমান। বাকি তিনটি, অর্থাৎ $\{a\}$, $\{b\}$, $\varnothing$, মূল সেটের চেয়ে ছোট। এই ছোটগুলোই **প্রকৃত উপসেট**।
:::

::: formula প্রকৃত উপসেট
$B\subseteq A$ এবং $B$-এর উপাদান সংখ্যা $A$-এর উপাদান সংখ্যার চেয়ে **কম** হলে $B$ কে $A$-এর প্রকৃত উপসেট বলে। লেখা হয় $B\subset A$।

অন্যভাবে, $B\subset A$ মানে $B\subseteq A$ কিন্তু $B\neq A$ (অসীম সেটের বেলায় এভাবেই যাচাই করতে হয়)।
:::

$A=\{3,4,5,6\}$ ও $B=\{3,5\}$ নাও। $B$-এর দুটি উপাদানই $A$-তে আছে, আর $B$-তে উপাদান $2$টি, $A$-তে $4$টি। অতএব $B\subset A$। উপরের $Q=\{2,3\}$ ও $R=\{1,3\}$ দুটিও $P=\{1,2,3\}$-এর প্রকৃত উপসেট।

::: warn $\varnothing$ কি সব সেটের প্রকৃত উপসেট?
পাঠ্যবইয়ে বলা আছে, $\varnothing$ যেকোনো সেটের প্রকৃত উপসেট। কথাটি **অশূন্য** সেটের জন্য সত্য, অর্থাৎ সেটে অন্তত একটি উপাদান থাকতে হবে। $\varnothing$ নিজে $\varnothing$-এর উপসেট, কিন্তু প্রকৃত উপসেট নয়, কারণ দুটি সেট সমান।
:::

::: compare উপসেট বনাম প্রকৃত উপসেট
| বৈশিষ্ট্য | উপসেট | প্রকৃত উপসেট |
|---|---|---|
| চিহ্ন | $B\subseteq A$ | $B\subset A$ |
| শর্ত | $B$-এর সব উপাদান $A$-তে আছে | সব উপাদান $A$-তে আছে এবং $B\neq A$ |
| সেট নিজে কি পড়ে? | হ্যাঁ, $A\subseteq A$ | না |
| $\{x,y\}$-এর ক্ষেত্রে | $\{x,y\},\{x\},\{y\},\varnothing$ | $\{x\},\{y\},\varnothing$ |
| উপাদান $n$টি হলে সংখ্যা | $2^n$ | $2^n-1$ |
:::

::: example উদাহরণ ৫
$P=\{x,y,z\}$ সেটের সব উপসেট লেখো এবং তাদের মধ্য থেকে প্রকৃত উপসেট বেছে নাও।

::: sol
যাতে কোনোটি বাদ না পড়ে, উপাদান সংখ্যা ধরে সাজিয়ে লিখি।

| উপাদান সংখ্যা | উপসেট | কয়টি |
|---|---|---|
| $3$ | $\{x,y,z\}$ | $1$ |
| $2$ | $\{x,y\},\ \{x,z\},\ \{y,z\}$ | $3$ |
| $1$ | $\{x\},\ \{y\},\ \{z\}$ | $3$ |
| $0$ | $\varnothing$ | $1$ |

মোট উপসেট $1+3+3+1=8$টি।

এর মধ্যে শুধু $\{x,y,z\}$ মূল সেট $P$-এর সমান। একে বাদ দিলে থাকে $8-1=7$টি প্রকৃত উপসেট।

**উত্তর:** উপসেট: $\{x,y,z\}, \{x,y\}, \{x,z\}, \{y,z\}, \{x\}, \{y\}, \{z\}, \varnothing$।

প্রকৃত উপসেট: $\{x,y\}, \{x,z\}, \{y,z\}, \{x\}, \{y\}, \{z\}, \varnothing$।
:::
:::

::: formula উপসেটের সংখ্যা
কোনো সেটের উপাদান সংখ্যা $n$ হলে
$$\text{উপসেটের সংখ্যা}=2^n \qquad\qquad \text{প্রকৃত উপসেটের সংখ্যা}=2^n-1$$
:::

**কেন $2^n$?** উপসেট বানানোর সময় প্রতিটি উপাদানের জন্য ঠিক দুটি পথ: হয় **নেবে**, নয় **বাদ দেবে**। প্রতিটি নতুন উপাদানে পথের সংখ্যা দ্বিগুণ হয়। তাই $n$টি উপাদানে মোট পথ $\underbrace{2\times2\times\cdots\times2}_{n}=2^n$। এর মধ্যে একটি পথে সব উপাদানই নেওয়া হয়, সেটি মূল সেট নিজে; তাই প্রকৃত উপসেট $2^n-1$টি।

::: fig চিত্র: $\{x,y,z\}$-এর প্রতিটি উপাদানে দুটি পথ, তাই উপসেট $2\times2\times2=8$টি। কমলা ঘরটি সেট নিজে, বাকি $7$টি প্রকৃত উপসেট
<svg viewBox="0 0 590 232" width="540" class="anim">
<line x1="292" y1="22" x2="168" y2="82" pathLength="1" class="draw s1 sA"/>
<line x1="292" y1="22" x2="416" y2="82" pathLength="1" class="draw s1 sB"/>
<line x1="168" y1="82" x2="106" y2="142" pathLength="1" class="draw s2 sA"/>
<line x1="168" y1="82" x2="230" y2="142" pathLength="1" class="draw s2 sB"/>
<line x1="416" y1="82" x2="354" y2="142" pathLength="1" class="draw s2 sA"/>
<line x1="416" y1="82" x2="478" y2="142" pathLength="1" class="draw s2 sB"/>
<line x1="106" y1="142" x2="75" y2="193" pathLength="1" class="draw s3 sA"/>
<line x1="106" y1="142" x2="137" y2="193" pathLength="1" class="draw s3 sB"/>
<line x1="230" y1="142" x2="199" y2="193" pathLength="1" class="draw s3 sA"/>
<line x1="230" y1="142" x2="261" y2="193" pathLength="1" class="draw s3 sB"/>
<line x1="354" y1="142" x2="323" y2="193" pathLength="1" class="draw s3 sA"/>
<line x1="354" y1="142" x2="385" y2="193" pathLength="1" class="draw s3 sB"/>
<line x1="478" y1="142" x2="447" y2="193" pathLength="1" class="draw s3 sA"/>
<line x1="478" y1="142" x2="509" y2="193" pathLength="1" class="draw s3 sB"/>
<circle cx="292" cy="22" r="4" class="dot"/>
<circle cx="168" cy="82" r="4" class="dot s1"/>
<circle cx="416" cy="82" r="4" class="dot s1"/>
<circle cx="106" cy="142" r="4" class="dot s2"/>
<circle cx="230" cy="142" r="4" class="dot s2"/>
<circle cx="354" cy="142" r="4" class="dot s2"/>
<circle cx="478" cy="142" r="4" class="dot s2"/>
<text x="216" y="46" class="bn tA s1" text-anchor="end">নাও</text>
<text x="368" y="46" class="bn tB s1" text-anchor="start">বাদ দাও</text>
<text x="24" y="57" class="lbl s1" text-anchor="middle">x ?</text>
<text x="566" y="87" class="num b s1" text-anchor="middle">2</text>
<text x="24" y="117" class="lbl s2" text-anchor="middle">y ?</text>
<text x="566" y="147" class="num b s2" text-anchor="middle">4</text>
<text x="24" y="179" class="lbl s3" text-anchor="middle">z ?</text>
<text x="566" y="211" class="num b s3" text-anchor="middle">8</text>
<text x="562" y="58" class="bn small s1" text-anchor="middle">মোট পথ</text>
<rect x="47" y="193" width="56" height="26" rx="6" class="fillB sB s4"/>
<text x="75" y="210" class="num small s4" text-anchor="middle">{x, y, z}</text>
<rect x="109" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="137" y="210" class="num small s4" text-anchor="middle">{x, y}</text>
<rect x="171" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="199" y="210" class="num small s4" text-anchor="middle">{x, z}</text>
<rect x="233" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="261" y="210" class="num small s4" text-anchor="middle">{x}</text>
<rect x="295" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="323" y="210" class="num small s4" text-anchor="middle">{y, z}</text>
<rect x="357" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="385" y="210" class="num small s4" text-anchor="middle">{y}</text>
<rect x="419" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="447" y="210" class="num small s4" text-anchor="middle">{z}</text>
<rect x="481" y="193" width="56" height="26" rx="6" class="fillA sA s4"/>
<text x="509" y="210" class="num small s4" text-anchor="middle">∅</text>
</svg>
:::

::: example অতিরিক্ত উদাহরণ: উপসেটের সংখ্যা থেকে উপাদান সংখ্যা
(ক) $5$টি উপাদানের একটি সেটের উপসেট ও প্রকৃত উপসেট কয়টি? (খ) একটি সেটের প্রকৃত উপসেট $63$টি হলে সেটটির উপাদান সংখ্যা কত?

::: sol
**(ক)** $n=5$। উপসেট $2^5=32$টি এবং প্রকৃত উপসেট $32-1=31$টি।

**(খ)** ধরি, উপাদান সংখ্যা $n$। তাহলে
$$\begin{aligned}
2^n-1 &= 63 \\
2^n &= 64 = 2^6 \\
\therefore\ n &= 6
\end{aligned}$$
**উত্তর:** (ক) $32$টি ও $31$টি; (খ) $6$টি।
:::
:::

### সেটের সমতা

::: concept একই উপাদান মানেই একই সেট
একটি দলের তিন খেলোয়াড়ের নাম তুমি যে ক্রমেই লেখো, বা ভুলে কারও নাম দুবার লেখো, দলটি বদলায় না। সেটও তেমনই: শুধু দেখা হয় **কে কে আছে**, কে আগে বা কতবার লেখা হয়েছে তা নয়।
:::

::: formula সমান সেট
দুটি সেটের উপাদান হুবহু একই হলে সেট দুটি সমান, লেখা হয় $A=B$। প্রতীকের ভাষায়
$$A=B \text{ যদি এবং কেবল যদি } A\subseteq B \text{ এবং } B\subseteq A$$
**দ্রষ্টব্য:** উপাদানের ক্রম বদলালে বা কোনো উপাদান একাধিকবার লিখলে সেট বদলায় না।
:::

**দুই দিক কেন দেখতে হয়?** $A\subseteq B$ বলে, $A$-এর কোনো উপাদান $B$-এর বাইরে নেই। $B\subseteq A$ বলে, $B$-এর কোনো উপাদান $A$-এর বাইরে নেই। দুটি একসাথে সত্য হলে কোনো সেটেই বাড়তি উপাদান থাকে না, তাই সেট দুটি এক।

::: example অতিরিক্ত উদাহরণ: সমতা যাচাই
$A=\{3,5,7\}$, $B=\{5,3,3,7\}$ ও $C=\{7,7,3,5,5\}$ হলে দেখাও যে, $A=B=C$।

::: sol
- $A$-এর উপাদান $3,5,7$ প্রতিটিই $B$-তে আছে, তাই $A\subseteq B$।
- $B$-তে ভিন্ন উপাদান কেবল $3,5,7$, প্রতিটিই $A$-তে আছে, তাই $B\subseteq A$।

$\therefore A=B$।

একইভাবে $C$-তে ভিন্ন উপাদান কেবল $3,5,7$। তাই $A\subseteq C$ এবং $C\subseteq A$, অর্থাৎ $A=C$।

$\therefore A=B=C$ **(দেখানো হলো)**
:::
:::

::: warn নাম ও গোনার ভুল
- $\{7,7,3,5,5\}$-এর উপাদান সংখ্যা $5$ নয়, $3$। একই উপাদান একবারই গোনা হয়।
- পাঠ্যবইয়ে এই শিরোনামের পাশে ইংরেজিতে "Equivalent Set" ছাপা আছে। এখানে আলোচ্য বিষয় আসলে **সমান সেট (Equal Sets)**। সাধারণত equivalent বা সমতুল সেট বলতে শুধু উপাদান *সংখ্যা* সমান বোঝায়; যেমন $\{1,2\}$ ও $\{a,b\}$ সমতুল, কিন্তু সমান নয়।
:::
