### ছক ব্যবহার করে মান নির্ণয়

::: steps মান নির্ণয়ের ধাপ
1. **মান বসাও:** প্রতিটি অনুপাতের জায়গায় ছকের মান বন্ধনীসহ লেখো।
2. **বর্গ করো:** আগে মান, পরে বর্গ; যেমন $\sin^2 45^\circ=\left(\dfrac1{\sqrt2}\right)^2=\dfrac12$।
3. **সরল করো:** লব ও হর আলাদা করে সরল করে তারপর ভাগ করো।
:::

::: example উদাহরণ ১৩
মান নির্ণয় করো:

(ক) $\dfrac{1-\sin^245^\circ}{1+\sin^245^\circ}+\tan^245^\circ$

(খ) $\cot90^\circ\cdot\tan0^\circ\cdot\sec30^\circ\cdot\operatorname{cosec}60^\circ$

(গ) $\sin60^\circ\cdot\cos30^\circ+\cos60^\circ\cdot\sin30^\circ$

(ঘ) $\dfrac{1-\tan^260^\circ}{1+\tan^260^\circ}+\sin^260^\circ$

::: sol
**(ক)** $\sin45^\circ=\dfrac1{\sqrt2}$ বলে $\sin^245^\circ=\dfrac12$; আর $\tan45^\circ=1$।
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{1-\frac12}{1+\frac12}+(1)^2 \\
&= \frac{\;\frac12\;}{\frac32}+1 \\
&= \frac12\times\frac23+1 \\
&= \frac13+1=\frac43
\end{aligned}$$

**(খ)** $\cot90^\circ=0$, $\tan0^\circ=0$, $\sec30^\circ=\dfrac2{\sqrt3}$, $\operatorname{cosec}60^\circ=\dfrac2{\sqrt3}$।
$$\text{প্রদত্ত রাশি}=0\cdot0\cdot\frac2{\sqrt3}\cdot\frac2{\sqrt3}=0$$

**(গ)** $\sin60^\circ=\cos30^\circ=\dfrac{\sqrt3}2$ এবং $\cos60^\circ=\sin30^\circ=\dfrac12$।
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{\sqrt3}2\cdot\frac{\sqrt3}2+\frac12\cdot\frac12 \\
&= \frac34+\frac14 \\
&= 1
\end{aligned}$$

**(ঘ)** $\tan60^\circ=\sqrt3$ বলে $\tan^260^\circ=3$; $\sin60^\circ=\dfrac{\sqrt3}2$ বলে $\sin^260^\circ=\dfrac34$।
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{1-3}{1+3}+\frac34 \\
&= \frac{-2}{4}+\frac34 \\
&= \frac{-2+3}{4}=\frac14
\end{aligned}$$

**উত্তর:** (ক) $\dfrac43$; (খ) $0$; (গ) $1$; (ঘ) $\dfrac14$
:::
:::

::: tip
গুণফলের কোনো একটি উৎপাদক $0$ হলে (এবং বাকিগুলো সংজ্ঞায়িত হলে) পুরো গুণফলই $0$ — যেমন উদাহরণ ১৩ (খ)। বাকি মান বসানোর আগেই খেয়াল করো কোথাও $\sin0^\circ$, $\tan0^\circ$, $\cos90^\circ$ বা $\cot90^\circ$ আছে কি না।
:::

### উল্টো দিকে চলা: মান থেকে কোণ

::: concept একটি মান, একটিই কোণ
$0^\circ$ থেকে $90^\circ$-এর মধ্যে $\sin\theta$ শুধু বাড়ে, $\cos\theta$ শুধু কমে। তাই এই সীমার মধ্যে একই মান দুটি ভিন্ন কোণে আসতে পারে না। যেমন $\sin X=\dfrac{\sqrt3}2=\sin60^\circ$ হলে $X=60^\circ$-ই হবে। একই যুক্তি $\tan$, $\cot$, $\sec$, $\operatorname{cosec}$-এর জন্যও খাটে।
:::

::: steps মান থেকে কোণ বের করার ধাপ
1. **অনুপাত একা করো:** সমীকরণটিকে $\sin X=$ সংখ্যা (বা $\cos X=$, $\tan X=$ …) আকারে আনো।
2. **ছক মেলাও:** সংখ্যাটি ছকের কোন কোণের মান, তা দেখে ডানপাশে একই অনুপাত লেখো, যেমন $\sin X=\sin60^\circ$।
3. **কোণ সমান করো:** $X$-এর জায়গায় $2\theta$, $A+B$ বা $\theta+15^\circ$ যা-ই থাকুক, পুরোটাকে ঐ কোণের সমান লেখো।
4. **শর্ত যাচাই করো:** পাওয়া কোণ সূক্ষ্মকোণ কি না, দেওয়া শর্ত মেনে চলে কি না দেখো।
:::

::: example অতিরিক্ত উদাহরণ: এক কোণের সমীকরণ
$\sqrt3\tan(\theta+15^\circ)=1$ এবং $\theta$ সূক্ষ্মকোণ হলে $\theta$ এর মান কত?

::: sol
$$\begin{aligned}
&\sqrt3\tan(\theta+15^\circ)=1 \\
\text{বা, }\ &\tan(\theta+15^\circ)=\frac1{\sqrt3} \\
\text{বা, }\ &\tan(\theta+15^\circ)=\tan30^\circ \\
\text{বা, }\ &\theta+15^\circ=30^\circ \\
\therefore\ &\theta=15^\circ
\end{aligned}$$
**উত্তর:** $\theta=15^\circ$
:::
:::

::: example উদাহরণ ১৪ (ক): দুটি কোণ, দুটি সমীকরণ
$\sqrt2\cos(A-B)=1$, $2\sin(A+B)=\sqrt3$ এবং $A$, $B$ সূক্ষ্মকোণ হলে $A$ ও $B$ এর মান নির্ণয় করো।

::: sol
**প্রথম সমীকরণ থেকে:**
$$\begin{aligned}
&\cos(A-B)=\frac1{\sqrt2}=\cos45^\circ \\
\therefore\ &A-B=45^\circ \quad\cdots(1)
\end{aligned}$$

**দ্বিতীয় সমীকরণ থেকে:**
$$\begin{aligned}
&\sin(A+B)=\frac{\sqrt3}2=\sin60^\circ \\
\therefore\ &A+B=60^\circ \quad\cdots(2)
\end{aligned}$$

**$(1)$ ও $(2)$ যোগ করে:** $2A=105^\circ$, $\therefore A=\dfrac{105^\circ}2=52\dfrac12^\circ$

**$(2)$ থেকে $(1)$ বিয়োগ করে:** $2B=15^\circ$, $\therefore B=\dfrac{15^\circ}2=7\dfrac12^\circ$

**যাচাই:** $A-B=52.5^\circ-7.5^\circ=45^\circ$ এবং $A+B=52.5^\circ+7.5^\circ=60^\circ$; দুটি কোণই সূক্ষ্মকোণ।

**উত্তর:** $A=52\dfrac12^\circ$, $B=7\dfrac12^\circ$
:::
:::

::: warn
- $\cos(A-B)$-কে $\cos A-\cos B$ আর $\sin(A+B)$-কে $\sin A+\sin B$ লেখা যাবে না। $(A-B)$ ও $(A+B)$-কে আস্ত একটি কোণ হিসেবে ধরো।
- এই অধ্যায়ে অনুপাতগুলো শুধু $0^\circ$ থেকে $90^\circ$ কোণের জন্য জানা। তাই $A-B$ ও $A+B$-কেও এই সীমার মধ্যে ধরা হয় (অর্থাৎ $A>B$ এবং $A+B<90^\circ$), আর তখন উত্তর একটিই। $90^\circ$-এর বড় কোণের অনুপাত উচ্চতর গণিতে শিখবে; সেগুলো ধরলে আরও সমাধান পাওয়া যায়।
:::

### যোজন-বিয়োজন দিয়ে কোণ নির্ণয়

::: formula যোজন-বিয়োজন
অনুপাত দুটি সমান, অর্থাৎ $a:b=c:d$ হলে,
$$\frac{a+b}{a-b}=\frac{c+d}{c-d}\qquad (a\neq b,\ c\neq d)$$
সমীকরণের এক পাশ $\dfrac{x-y}{x+y}$ আকারের হলে এটি খুব কাজের: যোগ করলে $y$ কাটে, বিয়োগ করলে $x$ কাটে।
:::

::: example উদাহরণ ১৪ (খ)
$\dfrac{\cos A-\sin A}{\cos A+\sin A}=\dfrac{1-\sqrt3}{1+\sqrt3}$ হলে, $A$ এর মান নির্ণয় করো।

::: sol
এখানে $A$-কে সূক্ষ্মকোণ ধরা হয়েছে (প্রশ্নে আলাদা করে বলা নেই)। যোজন-বিয়োজন করে পাই,
$$\frac{(\cos A-\sin A)+(\cos A+\sin A)}{(\cos A-\sin A)-(\cos A+\sin A)}=\frac{(1-\sqrt3)+(1+\sqrt3)}{(1-\sqrt3)-(1+\sqrt3)}$$
$$\begin{aligned}
\text{বা, }\ &\frac{2\cos A}{-2\sin A}=\frac{2}{-2\sqrt3} \\
\text{বা, }\ &\frac{\cos A}{\sin A}=\frac1{\sqrt3} \\
\text{বা, }\ &\cot A=\cot60^\circ \\
\therefore\ &A=60^\circ
\end{aligned}$$
**উত্তর:** $A=60^\circ$

**অন্যভাবে:** বামপক্ষের লব ও হরকে $\cos A$ দিয়ে ভাগ করলে সমীকরণটি হয় $\dfrac{1-\tan A}{1+\tan A}=\dfrac{1-\sqrt3}{1+\sqrt3}$। দুই পাশের গঠন হুবহু এক। আড়গুণন করে সরল করলেও $\tan A=\sqrt3$ আসে, অর্থাৎ $A=60^\circ$।
:::
:::

### কোণ দেওয়া থাকলে সম্পর্ক প্রমাণ

কোণের মান দেওয়া থাকলে দুই পক্ষের মান আলাদা করে বের করো; দুটি সমান হলেই প্রমাণ শেষ।

::: example উদাহরণ ১৪ (গ)
$A=45^\circ$ হলে প্রমাণ করো যে, $\cos2A=\dfrac{1-\tan^2A}{1+\tan^2A}$।

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \cos2A \\
&= \cos(2\times45^\circ) \\
&= \cos90^\circ=0
\end{aligned}$$
$$\begin{aligned}
\text{ডানপক্ষ} &= \frac{1-\tan^245^\circ}{1+\tan^245^\circ} \\
&= \frac{1-(1)^2}{1+(1)^2} \\
&= \frac02=0
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**
:::
:::

::: warn
$\cos2A$ আর $2\cos A$ এক নয়। এখানে $\cos2A=\cos90^\circ=0$, কিন্তু $2\cos A=2\cdot\dfrac1{\sqrt2}=\sqrt2$। আগে কোণকে $2$ দিয়ে গুণ করো, তারপর $\cos$ নাও। আরও লক্ষ করো, $\dfrac02=0$ সংজ্ঞায়িত; অসংজ্ঞায়িত হতো হরে $0$ থাকলে।
:::

### দ্বিঘাত ত্রিকোণমিতিক সমীকরণ

সমীকরণে $\cos^2\theta$ আর $\sin\theta$ একসঙ্গে থাকলে $\sin^2\theta+\cos^2\theta=1$ দিয়ে সবটাকে **একটিমাত্র অনুপাতে** আনো। তারপর এটি সাধারণ উৎপাদকে বিশ্লেষণের অঙ্ক।

::: steps $\sin$ ও $\cos$ মেশানো সমীকরণ সমাধান
1. **এক অনুপাতে আনো:** যে অনুপাতটি কেবল বর্গ আকারে আছে, সেটিকে অন্যটিতে বদলাও, যেমন এখানে $\cos^2\theta=1-\sin^2\theta$।
2. **উৎপাদক করো:** সব পদ এক পাশে এনে গুণফল $=0$ আকারে লেখো।
3. **প্রতিটি উৎপাদক শূন্য ধরো:** ছক দেখে প্রতিটির কোণ বের করো।
4. **শর্ত মেলাও:** শর্ত না মানলে সেই কোণ কারণ লিখে বাদ দাও।
:::

::: example উদাহরণ ১৪ (ঘ)
সমাধান করো: $2\cos^2\theta+3\sin\theta-3=0$, যেখানে $\theta$ সূক্ষ্মকোণ।

::: sol
$$\begin{aligned}
&2\cos^2\theta+3\sin\theta-3=0 \\
\text{বা, }\ &2(1-\sin^2\theta)+3\sin\theta-3=0 \\
\text{বা, }\ &2(1-\sin^2\theta)-3(1-\sin\theta)=0 \\
\text{বা, }\ &2(1+\sin\theta)(1-\sin\theta)-3(1-\sin\theta)=0 \\
\text{বা, }\ &(1-\sin\theta)\{2(1+\sin\theta)-3\}=0 \\
\text{বা, }\ &(1-\sin\theta)(2\sin\theta-1)=0
\end{aligned}$$

**হয়** $1-\sin\theta=0$, তাহলে $\sin\theta=1=\sin90^\circ$, অর্থাৎ $\theta=90^\circ$। কিন্তু $90^\circ$ সূক্ষ্মকোণ নয়, তাই এটি গ্রহণযোগ্য নয়।

**অথবা** $2\sin\theta-1=0$, তাহলে $\sin\theta=\dfrac12=\sin30^\circ$, অর্থাৎ $\theta=30^\circ$।

**যাচাই:** $2\cos^230^\circ+3\sin30^\circ-3=2\cdot\dfrac34+\dfrac32-3=0$

**উত্তর:** $\theta=30^\circ$
:::
:::

::: warn
দুই পক্ষকে শুরুতেই $(1-\sin\theta)$ দিয়ে ভাগ করে ফেলো না; $\sin\theta=1$ হলে সেটি $0$ দিয়ে ভাগ করা হয় এবং একটি সমাধান হারিয়ে যায়। উৎপাদক করো, দুটি মানই বের করো, তারপর শর্ত দেখে বাদ দাও। প্রশ্নে $0^\circ\le\theta\le90^\circ$ লেখা থাকলে $30^\circ$ ও $90^\circ$ দুটিই উত্তর হতো।
:::
