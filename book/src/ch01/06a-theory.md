## ১.৬ আবৃত্ত দশমিক ভগ্নাংশের যোগ ও বিয়োগ

সসীম দশমিক যোগ করা সহজ: দশমিক বিন্দু বরাবর সাজিয়ে সবচেয়ে ডানের অঙ্ক থেকে শুরু করলেই হলো। কিন্তু আবৃত্ত দশমিকের তো কোনো শেষ অঙ্ক নেই। তাহলে যোগ শুরু হবে কোথা থেকে? উত্তর: সদৃশ করে একটি আবৃত্ত অংশ পর্যন্ত যোগ বা বিয়োগ করো, তারপর ডান দিকের অদৃশ্য অঙ্কগুলোর জন্য ছোট একটি *সংশোধন* করো।

### হাতের সংখ্যাটি আসে কোথা থেকে

::: concept ছোট উদাহরণে বোঝা: $0.\dot7+0.\dot5$
শুধু এক ঘর পর্যন্ত যোগ করলে পাই $0.7+0.5=1.2$। কিন্তু আসলে সংখ্যা দুটি $0.777\ldots$ ও $0.555\ldots$; ডানে একই ঘর বারবার আছে। প্রতিটি ঘরে $7+5=12$, অর্থাৎ $2$ বসে আর হাতে থাকে $1$। সেই $1$ বাঁ পাশের ঘরে যায়। তাই *প্রতিটি* ঘর তার ডান পাশের ঘর থেকে $1$ পায় এবং $2$ না হয়ে $3$ হয়।

ফলে $0.\dot7+0.\dot5=1.333\ldots=1.\dot3$। ভগ্নাংশেও মেলে: $\dfrac79+\dfrac59=\dfrac{12}{9}=\dfrac43=1.\dot3$।
:::

::: fig চিত্র: প্রতিটি ঘর ডান পাশের ঘর থেকে হাতের $1$ পায়, তাই যোগফল $1.\dot3$
<svg viewBox="0 -12 400 200" width="400" class="anim">
<text x="60" y="62" class="num big s1" text-anchor="middle">0.</text>
<text x="60" y="92" class="num big s1" text-anchor="middle">0.</text>
<text x="60" y="174" class="num big b tA s4" text-anchor="middle">1.</text>
<rect x="111" y="34" width="48" height="70" rx="6" class="fillA sA thin s1"/>
<text x="135" y="62" class="num big s1" text-anchor="middle">7</text>
<text x="135" y="92" class="num big s1" text-anchor="middle">5</text>
<text x="135" y="132" class="num s2" text-anchor="middle">7+5=12</text>
<path d="M 121 30 C 113 10 82 10 74 30" class="hl arrow s3"/>
<text x="97.5" y="11" class="num tB b s3" text-anchor="middle">1</text>
<text x="135" y="174" class="num big b tA s4" text-anchor="middle">3</text>
<rect x="186" y="34" width="48" height="70" rx="6" class="fillA sA thin s1"/>
<text x="210" y="62" class="num big s1" text-anchor="middle">7</text>
<text x="210" y="92" class="num big s1" text-anchor="middle">5</text>
<text x="210" y="132" class="num s2" text-anchor="middle">7+5=12</text>
<path d="M 196 30 C 188 10 157 10 149 30" class="hl arrow s3"/>
<text x="172.5" y="11" class="num tB b s3" text-anchor="middle">1</text>
<text x="210" y="174" class="num big b tA s4" text-anchor="middle">3</text>
<rect x="261" y="34" width="48" height="70" rx="6" class="fillA sA thin s1"/>
<text x="285" y="62" class="num big s1" text-anchor="middle">7</text>
<text x="285" y="92" class="num big s1" text-anchor="middle">5</text>
<text x="285" y="132" class="num s2" text-anchor="middle">7+5=12</text>
<path d="M 271 30 C 263 10 232 10 224 30" class="hl arrow s3"/>
<text x="247.5" y="11" class="num tB b s3" text-anchor="middle">1</text>
<text x="285" y="174" class="num big b tA s4" text-anchor="middle">3</text>
<path d="M 352 34 C 340 10 312 10 299 30" class="hl arrow s3"/>
<text x="326" y="11" class="num tB b s3" text-anchor="middle">1</text>
<text x="352" y="62" class="num big s1" text-anchor="middle">…</text>
<text x="352" y="92" class="num big s1" text-anchor="middle">…</text>
<text x="352" y="174" class="num big s4" text-anchor="middle">…</text>
<line x1="30" y1="146" x2="372" y2="146" pathLength="1" class="draw s2"/>
<text x="20" y="92" class="num big s1" text-anchor="middle">+</text>
</svg>
:::

এক ঘর পর্যন্ত যোগে পাওয়া $1.2$-এর ডানের অঙ্কে ওই হাতের $1$ যোগ করলেই ঠিক উত্তর $1.\dot3$ পাওয়া যায়। আবৃত্ত অংশে একাধিক অঙ্ক থাকলেও একই ঘটনা ঘটে, শুধু একটি ঘরের বদলে তখন পুরো একটি আবৃত্ত অংশ ধরে ভাবতে হয়।

### যোগ ও বিয়োগের নিয়ম

::: steps আবৃত্ত দশমিকের যোগ বা বিয়োগ
1. **সদৃশ করো:** সব সংখ্যার অনাবৃত্ত অঙ্কের সংখ্যা সমান এবং আবৃত্ত অঙ্কের সংখ্যা সমান করো।
2. **সাধারণ নিয়মে করো:** পৌনঃপুনিক বিন্দুর কথা না ভেবে সসীম দশমিকের মতো যোগ বা বিয়োগ করো।
3. **হাতের সংখ্যা দেখো:** আবৃত্ত অংশের *সবচেয়ে বাঁয়ের* ঘরে যোগের পর হাতে কত থাকল, বা বিয়োগের সময় $1$ ধার নিতে হলো কি না, লক্ষ করো।
4. **সংশোধন করো:** যোগে ওই হাতের সংখ্যা *সবচেয়ে ডানের* অঙ্কে যোগ করো; বিয়োগে ধার লাগলে সবচেয়ে ডানের অঙ্ক থেকে $1$ বিয়োগ করো।
5. **বিন্দু বসাও:** আবৃত্ত অংশের প্রথম ও শেষ অঙ্কের উপর পৌনঃপুনিক বিন্দু দাও।
:::

::: formula যোগ ও বিয়োগের সংশোধন
সদৃশ করার পর সাধারণ নিয়মে পাওয়া ফলটি প্রকৃত ফল না-ও হতে পারে।

- **যোগ:** আবৃত্ত অংশের সর্ববামের ঘরে যোগের পর হাতে যা থাকে, তা প্রাপ্ত যোগফলের সর্বডানের অঙ্কের সাথে যোগ করলে প্রকৃত যোগফল পাওয়া যায়।
- **বিয়োগ:** আবৃত্ত অংশের সর্ববামের ঘরে ধার নিতে হলে, প্রাপ্ত বিয়োগফলের সর্বডানের অঙ্ক থেকে $1$ বিয়োগ করলে প্রকৃত বিয়োগফল পাওয়া যায়।
- হাতে কিছু না থাকলে বা ধার না লাগলে প্রাপ্ত ফলই প্রকৃত ফল।
:::

**নিয়মটি কেন সত্য?** ধরো, আবৃত্ত অংশে $n$টি অঙ্ক। আবৃত্ত অংশগুলো যোগ করে পাওয়া গেল $10^n c+r$; এখানে $c$ হলো হাতের সংখ্যা আর $r$ হলো বসানো $n$টি অঙ্ক। আবৃত্ত অংশের হর $10^n-1$ (অর্থাৎ $n$টি $9$)। অতএব

$$\frac{10^n c+r}{10^n-1}=\frac{(10^n-1)c+(r+c)}{10^n-1}=c+\frac{r+c}{10^n-1}$$

অর্থাৎ $c$ চলে যায় বাঁয়ের ঘরে, আবার আবৃত্ত অংশেও $r$-এর সাথে $c$ যোগ হয়। বিয়োগে $1$ ধার নিলে আবৃত্ত অংশের বিয়োগফল $r-10^n$; তখন

$$\frac{r-10^n}{10^n-1}=\frac{-(10^n-1)+(r-1)}{10^n-1}=-1+\frac{r-1}{10^n-1}$$

তাই বাঁয়ের ঘর থেকে $1$ কমে, আবার আবৃত্ত অংশের ডানের অঙ্ক থেকেও $1$ কমে।

::: compare যোগ ও বিয়োগ পাশাপাশি
| বিষয় | যোগ | বিয়োগ |
|---|---|---|
| কোন ঘর দেখব | আবৃত্ত অংশের সর্ববামের ঘর | আবৃত্ত অংশের সর্ববামের ঘর |
| কী দেখব | হাতে কত থাকল | $1$ ধার লাগল কি না |
| কোথায় সংশোধন | সর্বডানের অঙ্কে | সর্বডানের অঙ্কে |
| সংশোধন কত | $+$ হাতের সংখ্যা ($1, 2, \ldots$) | $-1$ |
| ছোট উদাহরণ | $0.\dot7+0.\dot5=1.\dot3$ | $5.\dot2-1.\dot7=3.\dot4$ |
:::

### ফলে কয়টি অঙ্ক থাকবে

::: formula ফলের অনাবৃত্ত ও আবৃত্ত অঙ্কের সংখ্যা
আবৃত্ত দশমিকের যোগফল বা বিয়োগফলও আবৃত্ত দশমিক আকারে লেখা যায়।

- **অনাবৃত্ত অঙ্কের সংখ্যা** = সংখ্যাগুলোর অনাবৃত্ত অঙ্কের সংখ্যার মধ্যে সবচেয়ে বড়টি। সসীম দশমিক থাকলে তার দশমিক বিন্দুর পরের সব অঙ্ক অনাবৃত্ত হিসেবে গুনতে হবে।
- **আবৃত্ত অঙ্কের সংখ্যা** = আবৃত্ত অঙ্কের সংখ্যাগুলোর ল.সা.গু.।
:::

যেমন $8.9\dot47\dot8$, $2.346$ ও $4.\dot7\dot1$ সংখ্যা তিনটির জন্য:

| সংখ্যা | অনাবৃত্ত অঙ্ক | আবৃত্ত অঙ্ক |
|---|---|---|
| $8.9\dot47\dot8$ | $1$ | $3$ |
| $2.346$ | $3$ | নেই |
| $4.\dot7\dot1$ | $0$ | $2$ |
| **যোগফলে** | সবচেয়ে বড় $=3$ | $3$ ও $2$ এর ল.সা.গু. $=6$ |

::: tip ফল আরও ছোট হতে পারে
উপরের সংখ্যাগুলো হিসাব সাজানোর জন্য। হিসাব শেষে আবৃত্ত অংশে যদি একই অংশ বারবার থাকে, তবে একবার লিখলেই চলে: $0.\dot57657\dot6=0.\dot57\dot6$। কখনো ফল সসীমও হয়, যেমন $0.\dot3+0.\dot6=\dfrac13+\dfrac23=1$ (হিসাবে $0.\dot9$ আসে, যার মানও $1$)।
:::

### বিকল্প পথ: সাধারণ ভগ্নাংশ দিয়ে

সংখ্যাগুলোকে সাধারণ ভগ্নাংশ বানিয়ে যোগ-বিয়োগ করে আবার দশমিকে ফেরা যায়। পদ্ধতিটি সঠিক, তবে হর বড় হলে সময় বেশি লাগে। ছোট সংখ্যায় বা উত্তর মিলিয়ে দেখতে এটি কাজের।

::: example নিজস্ব উদাহরণ: দুই পথে একই উত্তর
$5.\dot2$ থেকে $1.\dot7$ বিয়োগ করো।

::: sol
**প্রথম পথ (সরাসরি):** দুটিই সদৃশ। $5.2-1.7=3.5$। এখানে $2$ থেকে $7$ বিয়োগ করতে $1$ ধার লেগেছে, তাই ডানের অঙ্ক থেকে $1$ বিয়োগ: $3.5-0.1=3.4$। বিন্দু বসিয়ে পাই $3.\dot4$।

**দ্বিতীয় পথ (ভগ্নাংশ):**
$$\begin{aligned}
5.\dot2-1.\dot7 &= \frac{52-5}{9}-\frac{17-1}{9} \\
&= \frac{47}{9}-\frac{16}{9} \\
&= \frac{31}{9} = 3.\dot4
\end{aligned}$$
**উত্তর:** $3.\dot4$
:::
:::

### যোগের উদাহরণ

::: example উদাহরণ ১০
$3.\dot8\dot9$, $2.1\dot7\dot8$ ও $5.89\dot79\dot8$ যোগ করো।

::: sol
**ধাপ ১ (সদৃশ করা):** অনাবৃত্ত অঙ্ক যথাক্রমে $0, 1, 2$টি; সবচেয়ে বড় $2$। আবৃত্ত অঙ্ক $2, 2, 3$টি; ল.সা.গু. $6$। তাই প্রতিটিতে $2$টি অনাবৃত্ত ও $6$টি আবৃত্ত অঙ্ক রাখব।

**ধাপ ২ (যোগ ও সংশোধন):**
$$\begin{array}{lcr}
3.\dot8\dot9 & = & 3.89\dot89898\dot9 \\[2pt]
2.1\dot7\dot8 & = & 2.17\dot87878\dot7 \\[2pt]
5.89\dot79\dot8 & = & 5.89\dot79879\dot8 \\[2pt] \hline
\rule{0pt}{1.25em} & & 11.97576574 \\
 & & +\,2 \\ \hline
\rule{0pt}{1.25em} & & 11.97\dot57657\dot6
\end{array}$$

**হাতের $2$ কেন:** আবৃত্ত অংশের সর্ববামের ঘরে অঙ্কগুলো $8, 8, 7$, আর আগের ঘর থেকে হাতে এসেছে $2$। মোট $8+8+7+2=25$; $5$ বসে, হাতে থাকে $2$। এই $2$-ই সর্বডানের অঙ্ক $4$-এর সাথে যোগ হয়ে $6$ হলো।

**ধাপ ৩ (ছোট করে লেখা):** $576576$ মানে $576$ দুবার। তাই কেবল $576$-কে আবৃত্ত অংশ ধরলেও মান বদলায় না।

**উত্তর:** $11.97\dot57657\dot6$ বা $11.97\dot57\dot6$
:::
:::

#### খাড়া দাগ দিয়ে যাচাই

হাতের $2$ সত্যিই কোথা থেকে আসে, দেখতে চাইলে আবৃত্ত অংশের পরে আরও দুটি করে অঙ্ক লিখে একটি খাড়া দাগ দিয়ে আলাদা করো।

$$\begin{array}{lcr|l}
3.\dot8\dot9 & = & 3.89\dot89898\dot9 & 89 \\[2pt]
2.1\dot7\dot8 & = & 2.17\dot87878\dot7 & 87 \\[2pt]
5.89\dot79\dot8 & = & 5.89\dot79879\dot8 & 79 \\[2pt] \hline
\rule{0pt}{1.25em} & & 11.97\dot57657\dot6 & 55
\end{array}$$

দাগের ডানে $89+87+79=255$; $55$ বসে আর হাতের $2$ দাগ পেরিয়ে বাঁয়ে চলে আসে। দাগের ঠিক ডানের ঘরে যে অঙ্কগুলো ($8, 8, 7$), আবৃত্ত অংশের প্রথম ঘরেও ঠিক সেগুলোই আছে, কারণ আবৃত্ত অংশ সেখান থেকে নতুন করে শুরু হয়। তাই আবৃত্ত অংশের প্রথম ঘরের হাতের সংখ্যা দেখলেই চলে; দুইভাবে যোগফল একই।

::: fig চিত্র: কমলা ঘর দুটির অঙ্ক একই; দাগের ডান থেকে হাতের $2$ বাঁয়ে আসে
<svg viewBox="0 0 362 214" width="452" class="anim">
<rect x="141" y="52" width="130" height="86" rx="5" class="fillA nostroke s1"/>
<rect x="283" y="52" width="42" height="86" rx="5" class="fillB nostroke s2"/>
<text x="73" y="72" class="num big s1" text-anchor="middle">3</text>
<text x="90" y="72" class="num big s1" text-anchor="middle">.</text>
<text x="107" y="72" class="num big s1" text-anchor="middle">8</text>
<text x="129" y="72" class="num big s1" text-anchor="middle">9</text>
<text x="151" y="72" class="num big s1" text-anchor="middle">8</text>
<text x="173" y="72" class="num big s1" text-anchor="middle">9</text>
<text x="195" y="72" class="num big s1" text-anchor="middle">8</text>
<text x="217" y="72" class="num big s1" text-anchor="middle">9</text>
<text x="239" y="72" class="num big s1" text-anchor="middle">8</text>
<text x="261" y="72" class="num big s1" text-anchor="middle">9</text>
<text x="293" y="72" class="num big tB s2" text-anchor="middle">8</text>
<text x="315" y="72" class="num big tB s2" text-anchor="middle">9</text>
<text x="73" y="100" class="num big s1" text-anchor="middle">2</text>
<text x="90" y="100" class="num big s1" text-anchor="middle">.</text>
<text x="107" y="100" class="num big s1" text-anchor="middle">1</text>
<text x="129" y="100" class="num big s1" text-anchor="middle">7</text>
<text x="151" y="100" class="num big s1" text-anchor="middle">8</text>
<text x="173" y="100" class="num big s1" text-anchor="middle">7</text>
<text x="195" y="100" class="num big s1" text-anchor="middle">8</text>
<text x="217" y="100" class="num big s1" text-anchor="middle">7</text>
<text x="239" y="100" class="num big s1" text-anchor="middle">8</text>
<text x="261" y="100" class="num big s1" text-anchor="middle">7</text>
<text x="293" y="100" class="num big tB s2" text-anchor="middle">8</text>
<text x="315" y="100" class="num big tB s2" text-anchor="middle">7</text>
<text x="73" y="128" class="num big s1" text-anchor="middle">5</text>
<text x="90" y="128" class="num big s1" text-anchor="middle">.</text>
<text x="107" y="128" class="num big s1" text-anchor="middle">8</text>
<text x="129" y="128" class="num big s1" text-anchor="middle">9</text>
<text x="151" y="128" class="num big s1" text-anchor="middle">7</text>
<text x="173" y="128" class="num big s1" text-anchor="middle">9</text>
<text x="195" y="128" class="num big s1" text-anchor="middle">8</text>
<text x="217" y="128" class="num big s1" text-anchor="middle">7</text>
<text x="239" y="128" class="num big s1" text-anchor="middle">9</text>
<text x="261" y="128" class="num big s1" text-anchor="middle">8</text>
<text x="293" y="128" class="num big tB s2" text-anchor="middle">7</text>
<text x="315" y="128" class="num big tB s2" text-anchor="middle">9</text>
<text x="34" y="128" class="num big s1" text-anchor="middle">+</text>
<line x1="277" y1="50" x2="277" y2="178" pathLength="1" class="draw s2 hl"/>
<rect x="142" y="54" width="18" height="82" rx="4" class="sB thin s3"/>
<rect x="284" y="54" width="18" height="82" rx="4" class="sB thin s3"/>
<line x1="26" y1="144" x2="330" y2="144" pathLength="1" class="draw s1"/>
<text x="293" y="168" class="num big tB s4" text-anchor="middle">5</text>
<text x="315" y="168" class="num big tB s4" text-anchor="middle">5</text>
<path d="M 293 48 C 293 26 261 26 261 47" class="hl arrow s5"/>
<text x="277" y="22" class="bn tB b s5" text-anchor="middle">হাতের 2</text>
<text x="51" y="168" class="num big b s6" text-anchor="middle">1</text>
<text x="73" y="168" class="num big b s6" text-anchor="middle">1</text>
<text x="90" y="168" class="num big b s6" text-anchor="middle">.</text>
<text x="107" y="168" class="num big b s6" text-anchor="middle">9</text>
<text x="129" y="168" class="num big b s6" text-anchor="middle">7</text>
<text x="151" y="168" class="num big b s6" text-anchor="middle">5</text>
<text x="173" y="168" class="num big b s6" text-anchor="middle">7</text>
<text x="195" y="168" class="num big b s6" text-anchor="middle">6</text>
<text x="217" y="168" class="num big b s6" text-anchor="middle">5</text>
<text x="239" y="168" class="num big b s6" text-anchor="middle">7</text>
<text x="261" y="168" class="num big b s6" text-anchor="middle">6</text>
<path d="M 143 180 v 7 H 269 v -7" class="aux thin s6"/>
<text x="206" y="205" class="bn tA s6" text-anchor="middle">আবৃত্ত অংশ 576576</text>
</svg>
:::

::: example উদাহরণ ১১
$8.9\dot47\dot8$, $2.346$ ও $4.\dot7\dot1$ যোগ করো।

::: sol
**ধাপ ১ (সদৃশ করা):** সসীম দশমিক $2.346$-এ দশমিক বিন্দুর পরের $3$টি অঙ্কই অনাবৃত্ত, তাই সবার অনাবৃত্ত অঙ্ক হবে $3$টি। আবৃত্ত অঙ্ক হবে $3$ ও $2$ এর ল.সা.গু. $6$টি। $2.346$-এর ডানে ছয়টি $0$ বসাই।

**ধাপ ২ (যোগ ও সংশোধন):**
$$\begin{array}{lcr}
8.9\dot47\dot8 & = & 8.947\dot84784\dot7 \\[2pt]
2.346 & = & 2.346\dot00000\dot0 \\[2pt]
4.\dot7\dot1 & = & 4.717\dot17171\dot7 \\[2pt] \hline
\rule{0pt}{1.25em} & & 16.011019564 \\
 & & +\,1 \\ \hline
\rule{0pt}{1.25em} & & 16.011\dot01956\dot5
\end{array}$$

আবৃত্ত অংশের সর্ববামের ঘরে $8+0+1$ এবং আগের ঘরের হাতের $1$ মিলে $10$। $0$ বসে, হাতে $1$; তাই সর্বডানের অঙ্ক $4$ হলো $5$।

**উত্তর:** $16.011\dot01956\dot5$
:::
:::

::: warn হাতের সংখ্যা যোগ করতে ভুলে যাওয়া
উদাহরণ ১১-তে $16.011\dot01956\dot4$ লিখে থেমে গেলে উত্তর ভুল। সদৃশ করে যোগ করার পর প্রতিবার নিজেকে জিজ্ঞেস করো: *আবৃত্ত অংশের প্রথম ঘরে হাতে কত ছিল?*

- হাতের সংখ্যা সব সময় $1$ নয়; তিন বা তার বেশি সংখ্যা যোগ করলে $2$-ও হতে পারে (উদাহরণ ১০)।
- *অনাবৃত্ত* অংশের কোনো ঘরের হাতের সংখ্যা নয়, *আবৃত্ত* অংশের সর্ববামের ঘরের হাতের সংখ্যা নিতে হবে। অনাবৃত্ত অঙ্ক না থাকলে দশমিক বিন্দুর ঠিক ডানের ঘরটিই সেই ঘর, যেমন $0.\dot7+0.\dot5$।
:::

::: tip বিরল একটি অবস্থা
হাতের সংখ্যা যোগ করতে গিয়ে আবৃত্ত অংশের বাঁ দিক থেকে আবার $1$ হাতে এলে সেই $1$-ও ডানে যোগ করতে হয়। যেমন $0.\dot6+0.\dot6+0.\dot7$: প্রথমে $1.9$, হাতে $1$; যোগ করলে $2.0$, আবার হাতে $1$; তাই $2.1$, অর্থাৎ $2.\dot1$। মিলিয়ে দেখো: $\dfrac{6+6+7}{9}=\dfrac{19}{9}=2.\dot1$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩)
যোগ করো: (ক) $2.0\dot9\dot7$ ও $5.12\dot76\dot8$ (খ) $1.34\dot5$, $0.31\dot57\dot6$ ও $8.056\dot7\dot8$

::: sol
**(ক)** অনাবৃত্ত অঙ্ক $1$ ও $2$টি; বড়টি $2$। আবৃত্ত অঙ্ক $2$ ও $3$টি; ল.সা.গু. $6$। $2.0\dot9\dot7=2.09797979\ldots$, তাই দুই ঘর পরে আবৃত্ত অংশ $797979$।
$$\begin{array}{lcr}
2.0\dot9\dot7 & = & 2.09\dot79797\dot9 \\[2pt]
5.12\dot76\dot8 & = & 5.12\dot76876\dot8 \\[2pt] \hline
\rule{0pt}{1.25em} & & 7.22566747 \\
 & & +\,1 \\ \hline
\rule{0pt}{1.25em} & & 7.22\dot56674\dot8
\end{array}$$
আবৃত্ত অংশের সর্ববামের ঘরে $7+7$ এবং আগের ঘরের হাতের $1$ মিলে $15$; হাতে $1$, তাই ডানের অঙ্কে $1$ যোগ হলো।

**উত্তর:** $7.22\dot56674\dot8$

**(খ)** অনাবৃত্ত অঙ্ক $2, 2, 3$টি; সবচেয়ে বড় $3$। আবৃত্ত অঙ্ক $1, 3, 2$টি; ল.সা.গু. $6$। $0.31\dot57\dot6=0.31576576\ldots$, তাই তিন ঘর পরে আবৃত্ত অংশ $765765$।
$$\begin{array}{lcr}
1.34\dot5 & = & 1.345\dot55555\dot5 \\[2pt]
0.31\dot57\dot6 & = & 0.315\dot76576\dot5 \\[2pt]
8.056\dot7\dot8 & = & 8.056\dot78787\dot8 \\[2pt] \hline
\rule{0pt}{1.25em} & & 9.718109198 \\
 & & +\,2 \\ \hline
\rule{0pt}{1.25em} & & 9.718\dot10920\dot0
\end{array}$$
আবৃত্ত অংশের সর্ববামের ঘরে $5+7+7$ এবং আগের ঘরের হাতের $2$ মিলে $21$; $1$ বসে, হাতে $2$। এই $2$ যোগ করলে শেষ অঙ্ক $8$ হয় $10$, তাই $109198+2=109200$।

**উত্তর:** $9.718\dot10920\dot0$
:::
:::
