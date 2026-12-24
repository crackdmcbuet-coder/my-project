::: goals
- দ্বিপদী রাশি চিনতে এবং দ্বিপদী বিস্তৃতি কী তা বর্ণনা করতে পারবে।
- প্যাসকেলের ত্রিভুজ বানাতে, বর্ণনা করতে ও ব্যবহার করতে পারবে।
- স্বাভাবিক সংখ্যার ঘাতের জন্য $(1+y)^n$ ও $(x+y)^n$ এর বিস্তৃতি লিখতে পারবে।
- $n!$ ও ${}^nC_r$ এর মান নির্ণয় করতে পারবে।
- দ্বিপদী বিস্তৃতি ব্যবহার করে গাণিতিক সমস্যা সমাধান করতে পারবে।
:::

## ১০.১ দ্বিপদী রাশি ও প্যাসকেলের ত্রিভুজ

$(1+y)^2$ আর $(1+y)^3$ এর সূত্র তোমার জানা। কিন্তু $(1+y)^8$ চাইলে? একটির পর একটি গুণ করে যাওয়া যায়, তবে তাতে সময় লাগে, ভুলও হয় সহজে। এই অধ্যায়ে এমন একটি পথ শিখবে, যাতে লম্বা গুণ ছাড়াই পুরো বিস্তৃতি লিখে ফেলা যায়। শুরু হবে সংখ্যার একটি ত্রিভুজ দিয়ে, শেষ হবে একটি সাধারণ সূত্রে।

::: steps এক নজরে পুরো অধ্যায়
1. **প্যাসকেলের ত্রিভুজ (১০.১):** উপরের সারির দুটি করে সংখ্যা যোগ করে $(1+y)^n$ এর সহগ বের করবে।
2. **সহগের চিহ্ন $\dbinom{n}{r}$ (১০.২):** আগের সারি না জেনেও যেকোনো সহগ সরাসরি বের করবে।
3. **$(1+y)^n$ এর সূত্র (১০.২):** $(1+y)^n=\dbinom n0+\dbinom n1y+\dbinom n2y^2+\cdots+\dbinom nny^n$
4. **$(x+y)^n$ এর সূত্র (১০.৩):** $1$ এর জায়গায় যেকোনো পদ $x$ বসলেও চলবে, এমন সাধারণ রূপ পাবে।
5. **$n!$, ${}^nC_r$ ও সাধারণ পদ (১০.৪):** সহগ লিখবে ফ্যাক্টোরিয়াল দিয়ে, আর পুরো বিস্তৃতি না লিখেই দরকারি পদটি বের করবে।
:::

::: tip ঘাতের সীমা
এই অধ্যায়ে ঘাত $n$ সবসময় **অঋণাত্মক পূর্ণসংখ্যা**: $0, 1, 2, 3, \ldots$। ঋণাত্মক বা ভগ্নাংশ ঘাত এখানে নেই (পাঠ্যবইয়ের ভূমিকার শেষ বাক্যে “ঋণাত্মক পূর্ণসংখ্যা” কথাটি আছে, কিন্তু এই অধ্যায়ের সূত্রগুলো সেই ঘাতের জন্য নয়)। পাঠ্যবই জানিয়েছে, এই স্তরে সাধারণত $n\leq 8$ রাখা হবে; তবে নিয়মটি আরও বড় $n$-এও একইভাবে খাটে।
:::

### দ্বিপদী রাশি

::: concept নামের মধ্যেই অর্থ
“দ্বি” মানে দুই, “পদী” মানে পদওয়ালা। একটি রাশিতে $+$ বা $-$ চিহ্ন দিয়ে আলাদা করা **ঠিক দুটি পদ** থাকলে সেটি দ্বিপদী। পদ দুটি দেখতে জটিল হলেও ক্ষতি নেই; গুনতে হবে শুধু কয়টি পদ।
:::

::: formula দ্বিপদী রাশি (Binomials)
দুটি পদ নিয়ে গঠিত বীজগণিতীয় রাশিকে **দ্বিপদী রাশি** বলে। যেমন:
$$a+b,\qquad x-y,\qquad 1+x,\qquad 1-x^2,\qquad a^2-b^2$$
:::

::: cards পদ গুনে রাশি চেনো
- **একপদী**
  $3xy,\ \ 5a^2$ — একটি পদ
- **দ্বিপদী**
  $1+y,\ \ a^2-b^2$ — দুটি পদ
- **ত্রিপদী**
  $a+b+c,\ \ 1+2y+y^2$ — তিনটি পদ
:::

::: example বাড়তি উদাহরণ: দ্বিপদী চেনা
নিচের কোনগুলো দ্বিপদী রাশি?

(ক) $2x-3y$  (খ) $2x+3x$  (গ) $1+x+x^2$  (ঘ) $1-x^2$

::: sol
- (ক) পদ দুটি $2x$ ও $-3y$; এরা সদৃশ নয়, তাই যোগ হয়ে এক পদ হয় না। **দ্বিপদী।**
- (খ) $2x+3x=5x$; সদৃশ পদ মিলে একটি পদ হয়। দ্বিপদী নয়।
- (গ) পদ তিনটি: $1,\ x,\ x^2$। দ্বিপদী নয়।
- (ঘ) পদ দুটি $1$ ও $-x^2$। **দ্বিপদী।**

**উত্তর:** (ক) ও (ঘ)
:::
:::

### বারবার গুণ করে $(1+y)^n$

সবচেয়ে সরল দ্বিপদী $(1+y)$ দিয়ে শুরু করি। একে নিজের সাথে বারবার গুণ করলে পাওয়া যায় $(1+y)^2,\ (1+y)^3,\ (1+y)^4,\ldots$। গুণ করে যোগফল আকারে লেখা এই রূপটিই $(1+y)^n$ এর **দ্বিপদী বিস্তৃতি** (Binomial Expansion)।

::: fig চিত্র: বাহু $1+y$ হলে বর্গের ক্ষেত্রফল $(1+y)^2=1+2y+y^2$
<svg viewBox="0 0 290 250" width="260" class="anim">
<rect x="70" y="40" width="120" height="120" rx="0" class="fillA sA s1"/>
<text x="130" y="106" class="num b s1" text-anchor="middle">1</text>
<rect x="190" y="40" width="70" height="120" rx="0" class="fillB sB s2"/>
<text x="225" y="106" class="lbl s2" text-anchor="middle">y</text>
<rect x="70" y="160" width="120" height="70" rx="0" class="fillB sB s3"/>
<text x="130" y="201" class="lbl s3" text-anchor="middle">y</text>
<rect x="190" y="160" width="70" height="70" rx="0" class="fillC sC s4"/>
<text x="225" y="201" class="lbl s4" text-anchor="middle">y²</text>
<text x="130" y="28" class="num" text-anchor="middle">1</text>
<text x="225" y="28" class="lbl" text-anchor="middle">y</text>
<text x="54" y="106" class="num" text-anchor="middle">1</text>
<text x="54" y="201" class="lbl" text-anchor="middle">y</text>
</svg>
:::

$$\begin{aligned}
(1+y)^2 &= (1+y)(1+y) \\
&= 1+y+y+y^2 \\
&= 1+2y+y^2
\end{aligned}$$

পরের ঘাতের জন্য আগেরটিকে আরেকবার $(1+y)$ দিয়ে গুণ করো:

$$\begin{aligned}
(1+y)^3 &= (1+y)(1+y)^2 \\
&= (1+y)(1+2y+y^2) \\
&= 1\cdot(1+2y+y^2)+y\cdot(1+2y+y^2) \\
&= 1+2y+y^2+y+2y^2+y^3 \\
&= 1+3y+3y^2+y^3
\end{aligned}$$

::: example বাড়তি উদাহরণ: সরাসরি গুণ করে $(1+y)^4$
$(1+y)^3$ এর বিস্তৃতি ব্যবহার করে $(1+y)^4$ নির্ণয় করো।

::: sol
$$\begin{aligned}
(1+y)^4 &= (1+y)(1+y)^3 \\
&= (1+y)(1+3y+3y^2+y^3) \\
&= (1+3y+3y^2+y^3)+(y+3y^2+3y^3+y^4) \\
&= 1+(3+1)y+(3+3)y^2+(1+3)y^3+y^4 \\
&= 1+4y+6y^2+4y^3+y^4
\end{aligned}$$
**যাচাই:** $y=1$ বসালে বামপক্ষ $2^4=16$, ডানপক্ষ $1+4+6+4+1=16$।

**উত্তর:** $1+4y+6y^2+4y^3+y^4$
:::
:::

ঘাত যত বাড়ে, গুণও তত লম্বা হয়। এভাবে $(1+y)^{10}$ পর্যন্ত যেতে $9$ বার গুণ করতে হয়, আর তাতে পদে-পদে ছোট গুণ লাগে মোট $4+6+8+\cdots+20=108$টি। তাই আমরা ফলগুলোর মধ্যে একটি নকশা খুঁজব।

### বিস্তৃতির দুটি নকশা

| $n$ | $(1+y)^n$ | বিস্তৃতি | পদসংখ্যা |
|:---:|:---:|:---:|:---:|
| $0$ | $(1+y)^0$ | $1$ | $1$ |
| $1$ | $(1+y)^1$ | $1+y$ | $2$ |
| $2$ | $(1+y)^2$ | $1+2y+y^2$ | $3$ |
| $3$ | $(1+y)^3$ | $1+3y+3y^2+y^3$ | $4$ |
| $4$ | $(1+y)^4$ | $1+4y+6y^2+4y^3+y^4$ | $5$ |
| $5$ | $(1+y)^5$ | $1+5y+10y^2+10y^3+5y^4+y^5$ | $6$ |

প্রথম সারিতে $(1+y)^0=1$, কারণ শূন্য নয় এমন যেকোনো রাশির ঘাত $0$ হলে মান $1$ (এখানে $1+y\neq0$)।

::: formula $(1+y)^n$ এর বিস্তৃতির দুটি সিদ্ধান্ত
**(ক)** বিস্তৃতিতে পদ আছে $(n+1)$টি, অর্থাৎ ঘাতের চেয়ে একটি বেশি।

**(খ)** বাম থেকে ডানে $y$ এর ঘাত $0$ থেকে শুরু হয়ে প্রতি পদে $1$ করে বাড়ে: $0, 1, 2, 3, \ldots, n$।
:::

দ্বিতীয়টি থেকেই প্রথমটি আসে: $0$ থেকে $n$ পর্যন্ত পূর্ণসংখ্যা $(n+1)$টি, আর প্রতিটি ঘাতের জন্য পদ একটি।

::: example বাড়তি উদাহরণ: বিস্তৃতি না করেই তথ্য বের করা
$(1+y)^{12}$ এর বিস্তৃতিতে (ক) কয়টি পদ আছে? (খ) শেষ পদে $y$ এর ঘাত কত? (গ) বাম দিক থেকে পঞ্চম পদে $y$ এর ঘাত কত?

::: sol
এখানে $n=12$।

**(ক)** পদসংখ্যা $=n+1=12+1=13$

**(খ)** শেষ পদে $y$ এর ঘাত $=n=12$

**(গ)** প্রথম পদে ঘাত $0$, দ্বিতীয়তে $1$, তৃতীয়তে $2$, চতুর্থতে $3$; তাই পঞ্চম পদে ঘাত $4$।

**উত্তর:** (ক) $13$টি  (খ) $12$  (গ) $4$
:::
:::

::: warn
- $n\geq2$ হলে $(1+y)^n$ আর $1+y^n$ এক রাশি নয়। $n=3,\ y=1$ বসাও: $(1+1)^3=8$, কিন্তু $1+1^3=2$। মাঝের পদগুলো বাদ দেওয়া যাবে না।
- $n=5$ দেখে পাঁচটি পদ লিখে থেমে যেও না; পদ হবে $5+1=6$টি।
- $r$তম পদে $y$ এর ঘাত $r$ নয়, $r-1$; কারণ গোনা শুরু $y^0$ থেকে।
:::

### দ্বিপদী সহগ

$(1+y)^n$ এর বিস্তৃতিতে $y$ এর ঘাতগুলো আগে থেকেই জানা: $0, 1, 2, \ldots, n$। তাহলে খুঁজতে হবে শুধু সামনের সংখ্যাগুলো।

::: formula দ্বিপদী সহগ (coefficient)
$(1+y)^n$ এর বিস্তৃতিতে $y$ এর বিভিন্ন ঘাতের সহগগুলোকে **দ্বিপদী সহগ** বলে। শুরুর $1$-ও একটি সহগ, কারণ $1=1\cdot y^0$।
:::

::: fig চিত্র: $(1+y)^5$ এর প্রতিটি পদের সহগ ও $y$ এর ঘাত
<svg viewBox="0 0 500 132" width="460" class="anim">
<rect x="104" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="130" y="75" class="num" text-anchor="middle">1</text>
<text x="130" y="34" class="num b tB s1" text-anchor="middle">1</text>
<text x="130" y="116" class="num b tA s2" text-anchor="middle">0</text>
<text x="163" y="75" class="num" text-anchor="middle">+</text>
<rect x="170" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="196" y="75" class="num" text-anchor="middle">5y</text>
<text x="196" y="34" class="num b tB s1" text-anchor="middle">5</text>
<text x="196" y="116" class="num b tA s2" text-anchor="middle">1</text>
<text x="229" y="75" class="num" text-anchor="middle">+</text>
<rect x="236" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="262" y="75" class="num" text-anchor="middle">10y²</text>
<text x="262" y="34" class="num b tB s1" text-anchor="middle">10</text>
<text x="262" y="116" class="num b tA s2" text-anchor="middle">2</text>
<text x="295" y="75" class="num" text-anchor="middle">+</text>
<rect x="302" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="328" y="75" class="num" text-anchor="middle">10y³</text>
<text x="328" y="34" class="num b tB s1" text-anchor="middle">10</text>
<text x="328" y="116" class="num b tA s2" text-anchor="middle">3</text>
<text x="361" y="75" class="num" text-anchor="middle">+</text>
<rect x="368" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="394" y="75" class="num" text-anchor="middle">5y⁴</text>
<text x="394" y="34" class="num b tB s1" text-anchor="middle">5</text>
<text x="394" y="116" class="num b tA s2" text-anchor="middle">4</text>
<text x="427" y="75" class="num" text-anchor="middle">+</text>
<rect x="434" y="52" width="52" height="34" rx="6" class="fillW"/>
<text x="460" y="75" class="num" text-anchor="middle">y⁵</text>
<text x="460" y="34" class="num b tB s1" text-anchor="middle">1</text>
<text x="460" y="116" class="num b tA s2" text-anchor="middle">5</text>
<text x="92" y="34" class="bn tB s1" text-anchor="end">সহগ</text>
<text x="92" y="75" class="bn" text-anchor="end">পদ</text>
<text x="92" y="116" class="bn tA s2" text-anchor="end">y এর ঘাত</text>
</svg>
:::

শেষ পদ $y^5$ এর সামনে কিছু লেখা নেই, তবু তার সহগ $1$, কারণ $y^5=1\cdot y^5$। তাই $n=5$ এর জন্য সহগগুলো হলো $1, 5, 10, 10, 5, 1$; মোট $6$টি, ঠিক পদসংখ্যার সমান।

### প্যাসকেলের ত্রিভুজ

এবার চলক বাদ দিয়ে $n=0$ থেকে $n=5$ পর্যন্ত শুধু সহগগুলো সারি সারি সাজাও। একটি ত্রিভুজ তৈরি হয়।

::: fig চিত্র: প্যাসকেলের ত্রিভুজ ($n=0$ থেকে $n=5$)
<svg viewBox="0 0 438 250" width="328" class="anim">
<text x="12" y="30" class="num small s1" text-anchor="start">n = 0</text>
<rect x="235" y="12" width="38" height="26" rx="13" class="fillB sB s1"/>
<text x="254" y="30" class="num s1" text-anchor="middle">1</text>
<text x="12" y="70" class="num small s2" text-anchor="start">n = 1</text>
<rect x="206" y="52" width="38" height="26" rx="13" class="fillB sB s2"/>
<text x="225" y="70" class="num s2" text-anchor="middle">1</text>
<rect x="264" y="52" width="38" height="26" rx="13" class="fillB sB s2"/>
<text x="283" y="70" class="num s2" text-anchor="middle">1</text>
<text x="12" y="110" class="num small s3" text-anchor="start">n = 2</text>
<rect x="177" y="92" width="38" height="26" rx="13" class="fillB sB s3"/>
<text x="196" y="110" class="num s3" text-anchor="middle">1</text>
<rect x="235" y="92" width="38" height="26" rx="13" class="fillA sA s3"/>
<text x="254" y="110" class="num s3" text-anchor="middle">2</text>
<rect x="293" y="92" width="38" height="26" rx="13" class="fillB sB s3"/>
<text x="312" y="110" class="num s3" text-anchor="middle">1</text>
<text x="12" y="150" class="num small s4" text-anchor="start">n = 3</text>
<rect x="148" y="132" width="38" height="26" rx="13" class="fillB sB s4"/>
<text x="167" y="150" class="num s4" text-anchor="middle">1</text>
<rect x="206" y="132" width="38" height="26" rx="13" class="fillA sA s4"/>
<text x="225" y="150" class="num s4" text-anchor="middle">3</text>
<rect x="264" y="132" width="38" height="26" rx="13" class="fillA sA s4"/>
<text x="283" y="150" class="num s4" text-anchor="middle">3</text>
<rect x="322" y="132" width="38" height="26" rx="13" class="fillB sB s4"/>
<text x="341" y="150" class="num s4" text-anchor="middle">1</text>
<text x="12" y="190" class="num small s5" text-anchor="start">n = 4</text>
<rect x="119" y="172" width="38" height="26" rx="13" class="fillB sB s5"/>
<text x="138" y="190" class="num s5" text-anchor="middle">1</text>
<rect x="177" y="172" width="38" height="26" rx="13" class="fillA sA s5"/>
<text x="196" y="190" class="num s5" text-anchor="middle">4</text>
<rect x="235" y="172" width="38" height="26" rx="13" class="fillA sA s5"/>
<text x="254" y="190" class="num s5" text-anchor="middle">6</text>
<rect x="293" y="172" width="38" height="26" rx="13" class="fillA sA s5"/>
<text x="312" y="190" class="num s5" text-anchor="middle">4</text>
<rect x="351" y="172" width="38" height="26" rx="13" class="fillB sB s5"/>
<text x="370" y="190" class="num s5" text-anchor="middle">1</text>
<text x="12" y="230" class="num small s6" text-anchor="start">n = 5</text>
<rect x="90" y="212" width="38" height="26" rx="13" class="fillB sB s6"/>
<text x="109" y="230" class="num s6" text-anchor="middle">1</text>
<rect x="148" y="212" width="38" height="26" rx="13" class="fillA sA s6"/>
<text x="167" y="230" class="num s6" text-anchor="middle">5</text>
<rect x="206" y="212" width="38" height="26" rx="13" class="fillA sA s6"/>
<text x="225" y="230" class="num s6" text-anchor="middle">10</text>
<rect x="264" y="212" width="38" height="26" rx="13" class="fillA sA s6"/>
<text x="283" y="230" class="num s6" text-anchor="middle">10</text>
<rect x="322" y="212" width="38" height="26" rx="13" class="fillA sA s6"/>
<text x="341" y="230" class="num s6" text-anchor="middle">5</text>
<rect x="380" y="212" width="38" height="26" rx="13" class="fillB sB s6"/>
<text x="399" y="230" class="num s6" text-anchor="middle">1</text>
</svg>
:::

ফরাসি গণিতবিদ ব্লেইজ প্যাসকেল (Blaise Pascal) দ্বিপদী সহগ বের করতে এই কৌশল ব্যবহার করেন। তাঁর নামেই এর নাম **প্যাসকেলের ত্রিভুজ** (Pascal's triangle)।

::: warn সারির নম্বর শুরু $0$ থেকে
সবার উপরের একটি মাত্র $1$ হলো $n=0$ এর সারি। তাই $1\ \ 5\ \ 10\ \ 10\ \ 5\ \ 1$ উপর থেকে ষষ্ঠ সারি হলেও সেটি $n=5$ এর। সহজে চেনার উপায়: $n\geq1$ হলে সারির **দ্বিতীয় সংখ্যাটিই** $n$।
:::
