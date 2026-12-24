## ৪.৪ উৎপাদকে বিশ্লেষণ

::: easy উৎপাদক মানে কী?
তুমি জানো, <span class="nb" style="white-space:nowrap">$১২ = ৩ \times ৪$।</span> এখানে $৩$ আর $৪$ গুণ করে $১২$ পাওয়া গেছে, তাই $৩$ ও $৪$ হলো <span class="nb" style="white-space:nowrap">$১২$-এর</span> **উৎপাদক** (গুণনীয়ক)। সংখ্যাকে এভাবে ভেঙে গুণফল আকারে লেখাই হলো উৎপাদকে বিশ্লেষণ।

বীজগণিতেও একই কাজ করা যায়। যেমন $x^{২} + ২x$ রাশিটির দুটি পদেই $x$ আছে। $x$ কে বাইরে আনলে পাই <span class="nb" style="white-space:nowrap">$x(x+২)$।</span> অর্থাৎ $x$ আর $(x+২)$ গুণ করলে $x^{২} + ২x$ হয়। তাই $x$ ও $(x+২)$ হলো <span class="nb" style="white-space:nowrap">$x^{২}+২x$-এর</span> উৎপাদক।

এক কথায়: **গুণ করা** মানে বন্ধনী খুলে ফেলা, আর **উৎপাদকে বিশ্লেষণ** মানে উল্টো পথে হেঁটে আবার বন্ধনীতে ফেরত যাওয়া।

এটা শিখে লাভ কী? পরের অংশে গ.সা.গু. ও ল.সা.গু. বের করতে, পরের অধ্যায়ে বীজগণিতীয় ভগ্নাংশ কাটাকাটি করতে এবং ওপরের শ্রেণিতে সমীকরণ সমাধান করতে প্রতিবার আগে রাশিকে উৎপাদকে ভাঙতে হয়।
:::

::: def উৎপাদক
কোনো বীজগণিতীয় রাশি যদি দুই বা তার বেশি রাশির গুণফল হয়, তবে ওই রাশিগুলোর প্রত্যেকটিকে প্রথম রাশির **উৎপাদক** বা **গুণনীয়ক** (Factor) বলে।

যেমন <span class="nb" style="white-space:nowrap">$a^{২} - b^{২} = (a+b)(a-b)$;</span> এখানে $(a+b)$ ও $(a-b)$ হলো <span class="nb" style="white-space:nowrap">$a^{২}-b^{২}$-এর</span> উৎপাদক।
:::

::: def উৎপাদকে বিশ্লেষণ
কোনো বীজগণিতীয় রাশিকে সম্ভাব্য দুই বা তার বেশি রাশির গুণফল আকারে প্রকাশ করাকে **উৎপাদকে বিশ্লেষণ** বলে।

যেমন $x^{২} + ২x = x(x+২)$ [এখানে $x$ ও $(x+২)$ উৎপাদক]।
:::

::: tip সবার আগে: সাধারণ উৎপাদক খোঁজো
যেকোনো রাশি হাতে পেলে প্রথমেই দেখো, সব পদে কোনো সংখ্যা বা অক্ষর সাধারণ আছে কি না। থাকলে সেটা আগে বন্ধনীর বাইরে আনো। যেমন

$$৬ab^{২} - ২৪a = ৬a(b^{২} - ৪)$$

এতে ভেতরের রাশি ছোট হয়ে যায় এবং কোন সূত্র লাগবে তা সহজে চোখে পড়ে।
:::

পাঠ্যবইয়ে উৎপাদক বের করার ছয়টি নিয়ম দেওয়া আছে। একটি একটি করে দেখি।

### (ক) সুবিধামতো সাজিয়ে (জোড়া বেঁধে)

চারটি পদ থাকলে পদগুলোকে দুই জোড়ায় ভাগ করো। প্রতি জোড়া থেকে সাধারণ উৎপাদক বের করলে যদি দুই জোড়ার বন্ধনীর ভেতরে **একই রাশি** পাওয়া যায়, তাহলে ওই বন্ধনীটাই আবার সাধারণ উৎপাদক হয়ে বেরিয়ে আসে।

$px - qy + qx - py$ রাশিটি দেখো। যেভাবে লেখা আছে সেভাবে পাশাপাশি দুই পদে মিল নেই। তাই <span class="nb" style="white-space:nowrap">$x$-ওয়ালা</span> পদ দুটি পাশাপাশি আর <span class="nb" style="white-space:nowrap">$y$-ওয়ালা</span> পদ দুটি পাশাপাশি সাজাই:

$$\begin{aligned}
px - qy + qx - py &= px + qx - py - qy \\
&= x(p+q) - y(p+q) \\
&= (p+q)(x-y)
\end{aligned}$$

অন্যভাবেও সাজানো যায় — এবার <span class="nb" style="white-space:nowrap">$p$-ওয়ালা</span> পদ দুটি একসাথে, <span class="nb" style="white-space:nowrap">$q$-ওয়ালা</span> পদ দুটি একসাথে:

$$\begin{aligned}
px - qy + qx - py &= px - py + qx - qy \\
&= p(x-y) + q(x-y) \\
&= (x-y)(p+q)
\end{aligned}$$

দুইভাবেই একই উত্তর। কোনটা আগে লিখলে তাতে কিছু আসে যায় না, কারণ <span class="nb" style="white-space:nowrap">$(p+q)(x-y) = (x-y)(p+q)$।</span>

::: warn জোড়া বাঁধার সময় চিহ্ন
বিয়োগ চিহ্নসহ সাধারণ উৎপাদক বের করলে বন্ধনীর ভেতরের চিহ্ন বদলে যায়। যেমন <span class="nb" style="white-space:nowrap">$-py - qy = -y(p+q)$,</span> কিন্তু $-y(p-q)$ নয়। বন্ধনী খুলে মিলিয়ে নিলেই ভুল ধরা পড়বে।
:::

### (খ) পূর্ণ বর্গ আকারে প্রকাশ করে

তিনটি পদের মধ্যে যদি দুটি পদ পূর্ণ বর্গ হয় আর তৃতীয় পদটি ওই দুই রাশির গুণফলের দ্বিগুণ হয়, তবে রাশিটি $(a+b)^{২}$ বা $(a-b)^{২}$ আকারের।

$x^{২} + ৪xy + ৪y^{২}$ রাশিতে <span class="nb" style="white-space:nowrap">$x^{২} = (x)^{২}$,</span> $৪y^{২} = (২y)^{২}$ এবং মাঝের পদ <span class="nb" style="white-space:nowrap">$৪xy = ২ \times x \times ২y$।</span> তাই

$$\begin{aligned}
x^{২} + ৪xy + ৪y^{২} &= (x)^{২} + ২ \times x \times ২y + (২y)^{২} \\
&= (x+২y)^{২} \\
&= (x+২y)(x+২y)
\end{aligned}$$

### (গ) দুইটি বর্গের অন্তর বানিয়ে $a^{২} - b^{২}$ সূত্র প্রয়োগ করে

$a^{২} - b^{২} = (a+b)(a-b)$ সূত্রটি উৎপাদকে বিশ্লেষণে সবচেয়ে বেশি কাজে লাগে। রাশিটি সরাসরি "বর্গ বিয়োগ বর্গ" আকারে না থাকলে একটু সাজিয়ে সেই আকারে আনতে হয়।

$a^{২} + ২ab - ২b - ১$ রাশিতে $a^{২} + ২ab$ দেখে মনে হয়, সাথে একটা $b^{২}$ থাকলে $(a+b)^{২}$ হয়ে যেত। তাই $b^{২}$ একবার যোগ করি, আবার একবার বিয়োগ করি। যোগ-বিয়োগ মিলে শূন্য, তাই রাশির মান বদলায় না।

$$\begin{aligned}
a^{২} + ২ab - ২b - ১ &= a^{২} + ২ab + b^{২} - b^{২} - ২b - ১ \\
&= (a^{২} + ২ab + b^{২}) - (b^{২} + ২b + ১) \\
&= (a+b)^{২} - (b+১)^{২} \\
&= (a+b+b+১)(a+b-b-১) \\
&= (a+২b+১)(a-১)
\end{aligned}$$

**বিকল্প নিয়ম (জোড়া বেঁধে):** $a^{২}$ ও $-১$ একসাথে নিলে $a^{২}-১$ হয়, যা নিজেই দুই বর্গের অন্তর।

$$\begin{aligned}
a^{২} + ২ab - ২b - ১ &= (a^{২} - ১) + (২ab - ২b) \\
&= (a+১)(a-১) + ২b(a-১) \\
&= (a-১)(a+১+২b) \\
&= (a-১)(a+২b+১)
\end{aligned}$$

::: warn $a^{২} + b^{২}$ কিন্তু ভাঙে না
$a^{২} - b^{২} = (a+b)(a-b)$ ঠিক আছে, কিন্তু <span class="nb" style="white-space:nowrap">$a^{২} + b^{২}$-কে</span> এভাবে দুটি উৎপাদকে ভাঙা যায় না। $x^{২} + ৯$ কে $(x+৩)(x+৩)$ লেখা ভুল, কারণ <span class="nb" style="white-space:nowrap">$(x+৩)(x+৩) = x^{২} + ৬x + ৯$।</span>
:::

### (ঘ) $x^{২} + (a+b)x + ab = (x+a)(x+b)$ সূত্র ব্যবহার করে

রাশিটি $x^{২} + \text{কিছু} \times x + \text{একটি সংখ্যা}$ আকারের হলে এমন দুটি সংখ্যা খুঁজতে হয় যাদের যোগফল মাঝের সহগ আর গুণফল শেষের সংখ্যা।

$x^{২} + ৭x + ১০$ রাশিতে $২ + ৫ = ৭$ এবং <span class="nb" style="white-space:nowrap">$২ \times ৫ = ১০$।</span> তাই

$$\begin{aligned}
x^{২} + ৭x + ১০ &= x^{২} + (২+৫)x + ২ \times ৫ \\
&= (x+২)(x+৫)
\end{aligned}$$

এই নিয়মটি নিয়ে ৪.৫ ও ৪.৬ অনুচ্ছেদে বিস্তারিত আলোচনা আছে।

### (ঙ) একটি রাশিকে ঘন আকারে প্রকাশ করে

চারটি পদের মধ্যে প্রথম ও শেষ পদ পূর্ণ ঘন হলে $(a+b)^{৩} = a^{৩} + ৩a^{২}b + ৩ab^{২} + b^{৩}$ সূত্রের সাথে মিলিয়ে দেখো।

$৮x^{৩} + ৩৬x^{২} + ৫৪x + ২৭$ রাশিতে $৮x^{৩} = (২x)^{৩}$ এবং <span class="nb" style="white-space:nowrap">$২৭ = ৩^{৩}$।</span> তাহলে <span class="nb" style="white-space:nowrap">$a = ২x$,</span> $b = ৩$ ধরে মাঝের পদ দুটি মেলে কি না দেখি: $৩a^{২}b = ৩ \times (২x)^{২} \times ৩ = ৩৬x^{২}$ এবং <span class="nb" style="white-space:nowrap">$৩ab^{২} = ৩ \times ২x \times ৩^{২} = ৫৪x$।</span> মিলে গেছে। তাই

$$\begin{aligned}
৮x^{৩} + ৩৬x^{২} + ৫৪x + ২৭ &= (২x)^{৩} + ৩ \times (২x)^{২} \times ৩ + ৩ \times ২x \times ৩^{২} + ৩^{৩} \\
&= (২x+৩)^{৩} \\
&= (২x+৩)(২x+৩)(২x+৩)
\end{aligned}$$

### (চ) $a^{৩} + b^{৩}$ ও $a^{৩} - b^{৩}$ সূত্র ব্যবহার করে

::: formula ঘনের যোগফল ও বিয়োগফল
$$a^{৩} + b^{৩} = (a+b)(a^{২} - ab + b^{২})$$

$$a^{৩} - b^{৩} = (a-b)(a^{২} + ab + b^{২})$$
:::

দুটি পদ, দুটিই পূর্ণ ঘন — তখন এই সূত্র।

$$\begin{aligned}
৮x^{৩} + ১২৫ &= (২x)^{৩} + ৫^{৩} \\
&= (২x+৫)\{(২x)^{২} - ২x \times ৫ + ৫^{২}\} \\
&= (২x+৫)(৪x^{২} - ১০x + ২৫)
\end{aligned}$$

$$\begin{aligned}
২৭x^{৩} - ৮ &= (৩x)^{৩} - ২^{৩} \\
&= (৩x-২)\{(৩x)^{২} + ৩x \times ২ + ২^{২}\} \\
&= (৩x-২)(৯x^{২} + ৬x + ৪)
\end{aligned}$$

::: tip চিহ্ন মনে রাখার কৌশল
ছোট বন্ধনীর চিহ্ন প্রশ্নের চিহ্নের **মতো**, বড় বন্ধনীর মাঝের পদের চিহ্ন তার **উল্টো**, আর শেষ পদ সবসময় **যোগ**।

- $a^{৩} + b^{৩} = (a \mathbin{+} b)(a^{২} \mathbin{-} ab + b^{২})$
- $a^{৩} - b^{৩} = (a \mathbin{-} b)(a^{২} \mathbin{+} ab + b^{২})$

আর খেয়াল রাখো: বড় বন্ধনীর মাঝের পদ <span class="nb" style="white-space:nowrap">$ab$,</span> কিন্তু $২ab$ নয়।
:::

::: example উদাহরণ ১
$২৭x^{৪} + ৮xy^{৩}$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
দুটি পদেই $x$ আছে, তাই আগে $x$ সাধারণ নিই। তারপর বন্ধনীর ভেতরে $২৭x^{৩} = (৩x)^{৩}$ ও <span class="nb" style="white-space:nowrap">$৮y^{৩} = (২y)^{৩}$,</span> অর্থাৎ দুটি ঘনের যোগফল।

$$\begin{aligned}
২৭x^{৪} + ৮xy^{৩} &= x(২৭x^{৩} + ৮y^{৩}) \\
&= x\{(৩x)^{৩} + (২y)^{৩}\} \\
&= x(৩x+২y)\{(৩x)^{২} - ৩x \times ২y + (২y)^{২}\} \\
&= x(৩x+২y)(৯x^{২} - ৬xy + ৪y^{২})
\end{aligned}$$

**উত্তর:** $x(৩x+২y)(৯x^{২} - ৬xy + ৪y^{২})$
:::
:::

::: example উদাহরণ ২
$২৪x^{৩} - ৮১y^{৩}$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
$২৪$ ও $৮১$ দুটিই $৩$ দিয়ে ভাগ যায়, তাই $৩$ সাধারণ নিই। তখন ভেতরে $৮x^{৩} = (২x)^{৩}$ ও <span class="nb" style="white-space:nowrap">$২৭y^{৩} = (৩y)^{৩}$,</span> অর্থাৎ দুটি ঘনের বিয়োগফল।

$$\begin{aligned}
২৪x^{৩} - ৮১y^{৩} &= ৩(৮x^{৩} - ২৭y^{৩}) \\
&= ৩\{(২x)^{৩} - (৩y)^{৩}\} \\
&= ৩(২x-৩y)\{(২x)^{২} + ২x \times ৩y + (৩y)^{২}\} \\
&= ৩(২x-৩y)(৪x^{২} + ৬xy + ৯y^{২})
\end{aligned}$$

**উত্তর:** $৩(২x-৩y)(৪x^{২} + ৬xy + ৯y^{২})$
:::
:::

::: work কাজ (পৃষ্ঠা ৬৩)
উৎপাদকে বিশ্লেষণ করো: <span style="white-space:nowrap">১। $৪x^{২} - y^{২}$</span> &emsp; <span style="white-space:nowrap">২। $৬ab^{২} - ২৪a$</span> &emsp; <span style="white-space:nowrap">৩। $x^{২} + ২px + p^{২} - ৪$</span> &emsp; <span style="white-space:nowrap">৪। $x^{৩} + ২৭y^{৩}$</span> &emsp; <span style="white-space:nowrap">৫। $২৭a^{৩} - ৮$</span>

::: sol ১-এর সমাধান
<span class="nb" style="white-space:nowrap">$৪x^{২} = (২x)^{২}$,</span> তাই এটি দুই বর্গের অন্তর।

$$\begin{aligned}
৪x^{২} - y^{২} &= (২x)^{২} - y^{২} \\
&= (২x+y)(২x-y)
\end{aligned}$$
:::

::: sol ২-এর সমাধান
আগে সাধারণ উৎপাদক $৬a$ বাইরে আনি, তারপর <span class="nb" style="white-space:nowrap">$b^{২} - ৪ = b^{২} - ২^{২}$।</span>

$$\begin{aligned}
৬ab^{২} - ২৪a &= ৬a(b^{২} - ৪) \\
&= ৬a(b^{২} - ২^{২}) \\
&= ৬a(b+২)(b-২)
\end{aligned}$$
:::

::: sol ৩-এর সমাধান
প্রথম তিনটি পদ মিলে $(x+p)^{২}$ হয়। তারপর দুই বর্গের অন্তর।

$$\begin{aligned}
x^{২} + ২px + p^{২} - ৪ &= (x+p)^{২} - ২^{২} \\
&= (x+p+২)(x+p-২)
\end{aligned}$$
:::

::: sol ৪-এর সমাধান
<span class="nb" style="white-space:nowrap">$২৭y^{৩} = (৩y)^{৩}$,</span> তাই দুটি ঘনের যোগফল।

$$\begin{aligned}
x^{৩} + ২৭y^{৩} &= x^{৩} + (৩y)^{৩} \\
&= (x+৩y)\{x^{২} - x \times ৩y + (৩y)^{২}\} \\
&= (x+৩y)(x^{২} - ৩xy + ৯y^{২})
\end{aligned}$$
:::

::: sol ৫-এর সমাধান
$২৭a^{৩} = (৩a)^{৩}$ ও <span class="nb" style="white-space:nowrap">$৮ = ২^{৩}$,</span> তাই দুটি ঘনের বিয়োগফল।

$$\begin{aligned}
২৭a^{৩} - ৮ &= (৩a)^{৩} - ২^{৩} \\
&= (৩a-২)\{(৩a)^{২} + ৩a \times ২ + ২^{২}\} \\
&= (৩a-২)(৯a^{২} + ৬a + ৪)
\end{aligned}$$
:::
:::

### কোন রাশিতে কোন নিয়ম? — সিদ্ধান্ত নেওয়ার সহজ ছক

নতুন কোনো রাশি দেখে ঘাবড়ে যাওয়ার কিছু নেই। নিচের ধাপগুলো ক্রমানুসারে ভাবলে প্রায় সব রাশির পথ পেয়ে যাবে।

::: rule উৎপাদকে বিশ্লেষণের ধাপ
**ধাপ ১ — সাধারণ উৎপাদক:** সব পদে সাধারণ কোনো সংখ্যা বা অক্ষর থাকলে আগে সেটা বাইরে আনো।

**ধাপ ২ — পদ গোনো:** বন্ধনীর ভেতরে কয়টি পদ আছে তা দেখে নিচের সারণি থেকে নিয়ম বেছে নাও।

**ধাপ ৩ — আবার দেখো:** যে উৎপাদকগুলো পেলে সেগুলো আরও ভাঙা যায় কি না দেখো। যতক্ষণ ভাঙা যায় ততক্ষণ ভাঙো।

**ধাপ ৪ — যাচাই:** উৎপাদকগুলো গুণ করে দেখো আগের রাশিটি ফিরে আসে কি না।
:::

| পদ | রাশিটি দেখতে কেমন → কোন নিয়ম | নমুনা |
|---|---|---|
| ২টি | বর্গ $-$ বর্গ → $a^{২}-b^{২}$ সূত্র | <span style="white-space:nowrap">$৪x^{২} - y^{২} = (২x+y)(২x-y)$</span> |
| ২টি | ঘন $+$ ঘন → $a^{৩}+b^{৩}$ সূত্র | <span style="white-space:nowrap">$a^{৩}+৮ = (a+২)(a^{২}-২a+৪)$</span> |
| ২টি | ঘন $-$ ঘন → $a^{৩}-b^{৩}$ সূত্র | <span style="white-space:nowrap">$২৭a^{৩}-৮ = (৩a-২)(৯a^{২}+৬a+৪)$</span> |
| ৩টি | দুই পদ পূর্ণ বর্গ, মাঝের পদ দ্বিগুণ গুণফল → <span style="white-space:nowrap">$(a \pm b)^{২}$</span> | <span style="white-space:nowrap">$x^{২}+৪xy+৪y^{২}=(x+২y)^{২}$</span> |
| ৩টি | $x^{২}+px+q$ → মধ্যপদ বিভাজন (যোগফল <span class="nb" style="white-space:nowrap">$p$,</span> গুণফল <span class="nb" style="white-space:nowrap">$q$)</span> | <span style="white-space:nowrap">$x^{২}+৭x+১০=(x+২)(x+৫)$</span> |
| ৩টি | $ax^{২}+bx+c$ → মধ্যপদ বিভাজন (যোগফল <span class="nb" style="white-space:nowrap">$b$,</span> গুণফল <span class="nb" style="white-space:nowrap">$ac$)</span> | <span style="white-space:nowrap">$২x^{২}+৯x+১০=(x+২)(২x+৫)$</span> |
| ৪টি | দুই জোড়ায় মিল পাওয়া যায় → জোড়া বেঁধে সাধারণ উৎপাদক | <span style="white-space:nowrap">$px+qx-py-qy=(p+q)(x-y)$</span> |
| ৪টি | তিন পদ মিলে পূর্ণ বর্গ, একটি আলাদা বর্গ → বর্গ $-$ বর্গ | <span style="white-space:nowrap">$x^{২}+২x+১-y^{২}=(x+১+y)(x+১-y)$</span> |
| ৪টি | প্রথম ও শেষ পদ পূর্ণ ঘন → $(a \pm b)^{৩}$ | <span style="white-space:nowrap">$x^{৩}+৩x^{২}+৩x+১=(x+১)^{৩}$</span> |

::: warn মাঝপথে থেমো না
$x^{৪} - ১ = (x^{২}+১)(x^{২}-১)$ লিখে থেমে গেলে উত্তর অসম্পূর্ণ, কারণ $x^{২} - ১$ আবার ভাঙে: <span class="nb" style="white-space:nowrap">$(x+১)(x-১)$।</span> পূর্ণ উত্তর <span class="nb" style="white-space:nowrap">$(x^{২}+১)(x+১)(x-১)$।</span> প্রতিটি উৎপাদক আর ভাঙা যায় না — এমন অবস্থায় পৌঁছে তবেই থামবে।
:::

## ৪.৫ x² + px + q আকারের রাশির উৎপাদক

::: easy আয়তের ছবি দিয়ে বোঝা
ধরো একটি আয়তাকার বাগানের ক্ষেত্রফল $x^{২} + ৭x + ১২$ বর্গমিটার। বাগানটির দৈর্ঘ্য ও প্রস্থ কত? এই প্রশ্নের উত্তর খোঁজাই হলো উৎপাদকে বিশ্লেষণ, কারণ দৈর্ঘ্য $\times$ প্রস্থ $=$ ক্ষেত্রফল।

নিচের ছবিতে দেখো: বাহু দুটি $(x+৪)$ ও $(x+৩)$ হলে ভেতরের চারটি টুকরার ক্ষেত্রফল <span class="nb" style="white-space:nowrap">$x^{২}$,</span> <span class="nb" style="white-space:nowrap">$৪x$,</span> $৩x$ ও <span class="nb" style="white-space:nowrap">$১২$।</span> সব যোগ করলে <span class="nb" style="white-space:nowrap">$x^{২} + ৭x + ১২$।</span> মাঝের $৭x$ এসেছে $৪x + ৩x$ থেকে, আর $১২$ এসেছে $৪ \times ৩$ থেকে।
:::

<svg viewBox="0 0 300 232" width="290" data-caption="চিত্র: (x + ৪) ও (x + ৩) বাহুর আয়তের ক্ষেত্রফল = x² + ৪x + ৩x + ১২">
<rect x="70" y="40" width="110" height="110" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5"/>
<rect x="180" y="40" width="80" height="110" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5"/>
<rect x="70" y="150" width="110" height="60" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5"/>
<rect x="180" y="150" width="80" height="60" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5"/>
<text x="121" y="30" font-size="14" font-style="italic">x</text>
<text x="216" y="30" font-size="14">৪</text>
<text x="50" y="100" font-size="14" font-style="italic">x</text>
<text x="50" y="185" font-size="14">৩</text>
<text x="117" y="100" font-size="14" font-style="italic">x<tspan dx="2" dy="-6" font-size="10" font-style="normal">২</tspan></text>
<text x="211" y="100" font-size="14">৪<tspan font-style="italic">x</tspan></text>
<text x="116" y="185" font-size="14">৩<tspan font-style="italic">x</tspan></text>
<text x="211" y="185" font-size="14">১২</text>
</svg>

আমরা জানি, <span class="nb" style="white-space:nowrap">$(x+a)(x+b) = x^{২} + (a+b)x + ab$।</span> এর সাথে $x^{২} + px + q$ মিলিয়ে দেখলে

$$p = a + b \qquad \text{এবং} \qquad q = ab$$

অর্থাৎ $x^{২} + px + q$ কে উৎপাদকে ভাঙতে হলে এমন দুটি সংখ্যা $a$ ও $b$ খুঁজতে হবে যাদের **যোগফল $p$** (মাঝের পদের সহগ) এবং **গুণফল $q$** (শেষের ধ্রুবক পদ)। তারপর মাঝের পদ $px$ কে $ax + bx$ আকারে ভেঙে জোড়া বাঁধতে হয়। এই পদ্ধতির নাম **মধ্যপদ বিভাজন** (Middle term breakup)।

::: rule মধ্যপদ বিভাজনের ধাপ ($x^{২} + px + q$)
- শেষ পদ <span class="nb" style="white-space:nowrap">$q$-এর</span> সব উৎপাদক-জোড়া লিখে ফেলো।
- যে জোড়ার যোগফল (চিহ্নসহ) মাঝের সহগ <span class="nb" style="white-space:nowrap">$p$-এর</span> সমান, সেটি বেছে নাও।
- মাঝের পদটিকে ওই দুই সংখ্যা দিয়ে দুই ভাগে ভাঙো।
- প্রথম দুই পদ ও শেষ দুই পদ থেকে সাধারণ উৎপাদক নাও; একই বন্ধনী পেলে সেটি আবার সাধারণ নাও।
:::

**নমুনা:** <span class="nb" style="white-space:nowrap">$x^{২} + ৭x + ১২$।</span> এখানে <span class="nb" style="white-space:nowrap">$১২$-এর</span> উৎপাদক-জোড়া: <span class="nb" style="white-space:nowrap">$১, ১২$;</span> <span class="nb" style="white-space:nowrap">$২, ৬$;</span> <span class="nb" style="white-space:nowrap">$৩, ৪$।</span> এদের মধ্যে $৩ + ৪ = ৭$ এবং <span class="nb" style="white-space:nowrap">$৩ \times ৪ = ১২$।</span> তাই

$$\begin{aligned}
x^{২} + ৭x + ১২ &= x^{২} + ৩x + ৪x + ১২ \\
&= x(x+৩) + ৪(x+৩) \\
&= (x+৩)(x+৪)
\end{aligned}$$

#### সংখ্যা দুটির চিহ্ন কী হবে?

পাঠ্যবইয়ের "মন্তব্য" অংশটি আসলে চিহ্ন ঠিক করার নিয়ম। সহজ করে সারণিতে দেখো <span class="nb" style="white-space:nowrap">($p$</span> ও $q$ ধনাত্মক ধরে):

| রাশির আকার | চিহ্ন দেখে সিদ্ধান্ত | নমুনা |
|---|---|---|
| <span style="white-space:nowrap">$x^{২} + px + q$</span> | গুণফল <span class="nb" style="white-space:nowrap">$+$,</span> যোগফল $+$ → দুটিই ধনাত্মক | <span style="white-space:nowrap"><span class="nb" style="white-space:nowrap">$x^{২}+৫x+৬$:</span> সংখ্যা $২$ ও $৩$</span> |
| <span style="white-space:nowrap">$x^{২} - px + q$</span> | গুণফল <span class="nb" style="white-space:nowrap">$+$,</span> যোগফল $-$ → দুটিই ঋণাত্মক | <span style="white-space:nowrap"><span class="nb" style="white-space:nowrap">$x^{২}-১৫x+৫৪$:</span> সংখ্যা $-৬$ ও $-৯$</span> |
| <span style="white-space:nowrap">$x^{২} + px - q$</span> | গুণফল <span class="nb" style="white-space:nowrap">$-$,</span> যোগফল $+$ → বিপরীত চিহ্ন; বড়টি ধনাত্মক | <span style="white-space:nowrap"><span class="nb" style="white-space:nowrap">$x^{২}+২x-১৫$:</span> সংখ্যা $৫$ ও $-৩$</span> |
| <span style="white-space:nowrap">$x^{২} - px - q$</span> | গুণফল <span class="nb" style="white-space:nowrap">$-$,</span> যোগফল $-$ → বিপরীত চিহ্ন; বড়টি ঋণাত্মক | <span style="white-space:nowrap"><span class="nb" style="white-space:nowrap">$x^{২}-৩x-২৮$:</span> সংখ্যা $-৭$ ও $৪$</span> |

এখানে "বড়টি" মানে চিহ্ন বাদ দিলে যে সংখ্যাটি বড়, অর্থাৎ যার **পরম মান** বড়। যেমন $-৭$ ও <span class="nb" style="white-space:nowrap">$৪$-এর</span> মধ্যে চিহ্ন বাদ দিলে $৭$ বড়, তাই এখানে "বড়টি" হলো <span class="nb" style="white-space:nowrap">$-৭$।</span> এই বইয়ের সমাধানগুলোতে "বড়টি ধনাত্মক" বা "বড়টি ঋণাত্মক" বললে এই অর্থেই বুঝবে।

::: tip দুই লাইনে মনে রাখো
- শেষ পদ **যোগ** হলে সংখ্যা দুটি **একই চিহ্নের** — মাঝের পদের চিহ্ন যা, দুটোরই তা। তখন দুই সংখ্যার **যোগ** করে মাঝের সহগ মেলাও।
- শেষ পদ **বিয়োগ** হলে সংখ্যা দুটি **বিপরীত চিহ্নের** — বড় সংখ্যাটি পায় মাঝের পদের চিহ্ন। তখন দুই সংখ্যার **বিয়োগ** করে মাঝের সহগ মেলাও।
:::

::: example উদাহরণ ৩
$x^{২} + ৫x + ৬$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
এমন দুটি সংখ্যা চাই যাদের যোগফল $৫$ ও গুণফল <span class="nb" style="white-space:nowrap">$৬$।</span> গুণফল ও যোগফল দুটিই ধনাত্মক, তাই সংখ্যা দুটিই ধনাত্মক।

<span class="nb" style="white-space:nowrap">$৬$-এর</span> উৎপাদক-জোড়া: $১, ৬$ ও <span class="nb" style="white-space:nowrap">$২, ৩$।</span> এদের মধ্যে $২ + ৩ = ৫$ এবং <span class="nb" style="white-space:nowrap">$২ \times ৩ = ৬$।</span>

$$\begin{aligned}
x^{২} + ৫x + ৬ &= x^{২} + ২x + ৩x + ৬ \\
&= x(x+২) + ৩(x+২) \\
&= (x+২)(x+৩)
\end{aligned}$$

**উত্তর:** $(x+২)(x+৩)$
:::
:::

::: example উদাহরণ ৪
$x^{২} - ১৫x + ৫৪$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
যোগফল $-১৫$ ও গুণফল $৫৪$ চাই। গুণফল ধনাত্মক কিন্তু যোগফল ঋণাত্মক, তাই সংখ্যা দুটিই ঋণাত্মক।

<span class="nb" style="white-space:nowrap">$৫৪$-এর</span> সম্ভাব্য জোড়া: <span class="nb" style="white-space:nowrap">$-১, -৫৪$;</span> <span class="nb" style="white-space:nowrap">$-২, -২৭$;</span> <span class="nb" style="white-space:nowrap">$-৩, -১৮$;</span> <span class="nb" style="white-space:nowrap">$-৬, -৯$।</span> এদের মধ্যে <span style="white-space:nowrap">$(-৬) + (-৯) = -১৫$</span> এবং <span class="nb" style="white-space:nowrap">$(-৬) \times (-৯) = ৫৪$।</span>

$$\begin{aligned}
x^{২} - ১৫x + ৫৪ &= x^{২} - ৬x - ৯x + ৫৪ \\
&= x(x-৬) - ৯(x-৬) \\
&= (x-৬)(x-৯)
\end{aligned}$$

**উত্তর:** $(x-৬)(x-৯)$
:::
:::

::: example উদাহরণ ৫
$x^{২} + ২x - ১৫$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
যোগফল $২$ ও গুণফল $-১৫$ চাই। গুণফল ঋণাত্মক, তাই সংখ্যা দুটি বিপরীত চিহ্নের। যোগফল ধনাত্মক, তাই বড় সংখ্যাটি ধনাত্মক।

<span class="nb" style="white-space:nowrap">$-১৫$-এর</span> সম্ভাব্য জোড়া: $-১, ১৫$ ও <span class="nb" style="white-space:nowrap">$-৩, ৫$।</span> এদের মধ্যে <span class="nb" style="white-space:nowrap">$(-৩) + ৫ = ২$।</span>

$$\begin{aligned}
x^{২} + ২x - ১৫ &= x^{২} + ৫x - ৩x - ১৫ \\
&= x(x+৫) - ৩(x+৫) \\
&= (x+৫)(x-৩)
\end{aligned}$$

**উত্তর:** $(x+৫)(x-৩)$
:::
:::

::: example উদাহরণ ৬
$x^{২} - ৩x - ২৮$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
যোগফল $-৩$ ও গুণফল $-২৮$ চাই। গুণফল ঋণাত্মক, তাই সংখ্যা দুটি বিপরীত চিহ্নের। যোগফলও ঋণাত্মক, তাই বড় সংখ্যাটি ঋণাত্মক।

<span class="nb" style="white-space:nowrap">$-২৮$-এর</span> সম্ভাব্য জোড়া: <span class="nb" style="white-space:nowrap">$১, -২৮$;</span> <span class="nb" style="white-space:nowrap">$২, -১৪$;</span> <span class="nb" style="white-space:nowrap">$৪, -৭$।</span> এদের মধ্যে <span class="nb" style="white-space:nowrap">$৪ + (-৭) = -৩$।</span>

$$\begin{aligned}
x^{২} - ৩x - ২৮ &= x^{২} - ৭x + ৪x - ২৮ \\
&= x(x-৭) + ৪(x-৭) \\
&= (x-৭)(x+৪)
\end{aligned}$$

**উত্তর:** $(x-৭)(x+৪)$
:::
:::

::: work কাজ (পৃষ্ঠা ৬৫)
উৎপাদকে বিশ্লেষণ করো: <span style="white-space:nowrap">১। $x^{২} - ১৮x + ৭২$</span> &emsp; <span style="white-space:nowrap">২। $x^{২} - ৯x - ৩৬$</span> &emsp; <span style="white-space:nowrap">৩। $x^{২} - ২৩x + ১৩২$</span>

::: sol ১-এর সমাধান
যোগফল <span class="nb" style="white-space:nowrap">$-১৮$,</span> গুণফল <span class="nb" style="white-space:nowrap">$৭২$;</span> তাই দুটিই ঋণাত্মক। $(-৬) + (-১২) = -১৮$ এবং <span class="nb" style="white-space:nowrap">$(-৬) \times (-১২) = ৭২$।</span>

$$\begin{aligned}
x^{২} - ১৮x + ৭২ &= x^{২} - ৬x - ১২x + ৭২ \\
&= x(x-৬) - ১২(x-৬) \\
&= (x-৬)(x-১২)
\end{aligned}$$
:::

::: sol ২-এর সমাধান
যোগফল <span class="nb" style="white-space:nowrap">$-৯$,</span> গুণফল <span class="nb" style="white-space:nowrap">$-৩৬$;</span> তাই বিপরীত চিহ্নের, বড়টি ঋণাত্মক। $(-১২) + ৩ = -৯$ এবং <span class="nb" style="white-space:nowrap">$(-১২) \times ৩ = -৩৬$।</span>

$$\begin{aligned}
x^{২} - ৯x - ৩৬ &= x^{২} - ১২x + ৩x - ৩৬ \\
&= x(x-১২) + ৩(x-১২) \\
&= (x-১২)(x+৩)
\end{aligned}$$
:::

::: sol ৩-এর সমাধান
যোগফল <span class="nb" style="white-space:nowrap">$-২৩$,</span> গুণফল <span class="nb" style="white-space:nowrap">$১৩২$;</span> তাই দুটিই ঋণাত্মক। $১৩২ = ১১ \times ১২$ এবং <span class="nb" style="white-space:nowrap">$১১ + ১২ = ২৩$।</span>

$$\begin{aligned}
x^{২} - ২৩x + ১৩২ &= x^{২} - ১১x - ১২x + ১৩২ \\
&= x(x-১১) - ১২(x-১১) \\
&= (x-১১)(x-১২)
\end{aligned}$$
:::
:::

::: tip বড় সংখ্যার জোড়া খোঁজার কৌশল
শেষ পদটি বড় হলে (যেমন <span class="nb" style="white-space:nowrap">$৬৫০$)</span> তাকে মৌলিক উৎপাদকে ভাঙো: <span class="nb" style="white-space:nowrap">$৬৫০ = ২ \times ৫ \times ৫ \times ১৩$।</span> এবার এগুলোকে দুই দলে ভাগ করে দেখো: <span class="nb" style="white-space:nowrap">$২৫ \times ২৬$,</span> <span class="nb" style="white-space:nowrap">$১০ \times ৬৫$,</span> $১৩ \times ৫০$ …। যে জোড়ার যোগফল বা বিয়োগফল মাঝের সহগের সমান হয় সেটিই নাও।
:::

## ৪.৬ ax² + bx + c আকারের রাশির উৎপাদক

এবার <span class="nb" style="white-space:nowrap">$x^{২}$-এর</span> সহগ $১$ নয়, অন্য কোনো সংখ্যা। যেমন <span class="nb" style="white-space:nowrap">$২x^{২} + ১১x + ১৫$।</span> এখানেও মধ্যপদ বিভাজন চলে, শুধু একটি জিনিস বদলায়।

::: easy কেন $a \times c$ নিতে হয়?
ধরি <span class="nb" style="white-space:nowrap">$ax^{২} + bx + c = (rx+p)(sx+q)$।</span> ডান পাশ গুণ করলে পাই

$$(rx+p)(sx+q) = rsx^{২} + (rq + sp)x + pq$$

দুই পাশ মিলিয়ে: <span class="nb" style="white-space:nowrap">$a = rs$,</span> <span class="nb" style="white-space:nowrap">$b = rq + sp$,</span> <span class="nb" style="white-space:nowrap">$c = pq$।</span>

এখন খেয়াল করো, মাঝের সহগ $b$ হলো $rq$ ও $sp$ এই দুই সংখ্যার যোগফল। আর এই দুই সংখ্যার গুণফল <span class="nb" style="white-space:nowrap">$rq \times sp = rs \times pq = a \times c$।</span>

অর্থাৎ মাঝের পদকে যে দুই ভাগে ভাঙব, তাদের **যোগফল $b$** আর **গুণফল $a \times c$** হতে হবে। <span class="nb" style="white-space:nowrap">($a = ১$</span> হলে <span class="nb" style="white-space:nowrap">$a \times c = c$,</span> তখন এটি আগের অনুচ্ছেদের নিয়মই।)
:::

::: rule মধ্যপদ বিভাজনের ধাপ ($ax^{২} + bx + c$)
- <span class="nb" style="white-space:nowrap">$x^{২}$-এর</span> সহগ $a$ ও ধ্রুবক পদ $c$ গুণ করো (চিহ্নসহ)।
- <span class="nb" style="white-space:nowrap">$a \times c$-কে</span> এমন দুটি সংখ্যার গুণফল আকারে লেখো যাদের যোগফল <span class="nb" style="white-space:nowrap">$b$।</span>
- মাঝের পদটিকে ওই দুই সংখ্যা দিয়ে ভাঙো।
- জোড়া বেঁধে সাধারণ উৎপাদক নাও।

চিহ্ন ঠিক করার নিয়ম আগের মতোই — শুধু <span class="nb" style="white-space:nowrap">$p$-এর</span> জায়গায় $b$ আর <span class="nb" style="white-space:nowrap">$q$-এর</span> জায়গায় $a \times c$ ভাববে।
:::

**নমুনা:** <span class="nb" style="white-space:nowrap">$২x^{২} + ১১x + ১৫$।</span> এখানে <span class="nb" style="white-space:nowrap">$২ \times ১৫ = ৩০$।</span> <span class="nb" style="white-space:nowrap">$৩০$-এর</span> জোড়া: <span class="nb" style="white-space:nowrap">$১, ৩০$;</span> <span class="nb" style="white-space:nowrap">$২, ১৫$;</span> <span class="nb" style="white-space:nowrap">$৩, ১০$;</span> <span class="nb" style="white-space:nowrap">$৫, ৬$।</span> এদের মধ্যে <span class="nb" style="white-space:nowrap">$৫ + ৬ = ১১$।</span>

$$\begin{aligned}
২x^{২} + ১১x + ১৫ &= ২x^{২} + ৫x + ৬x + ১৫ \\
&= x(২x+৫) + ৩(২x+৫) \\
&= (২x+৫)(x+৩)
\end{aligned}$$

::: example উদাহরণ ৭
$২x^{২} + ৯x + ১০$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
<span class="nb" style="white-space:nowrap">$x^{২}$-এর</span> সহগ ও ধ্রুবক পদের গুণফল <span class="nb" style="white-space:nowrap">$২ \times ১০ = ২০$।</span> এখন $৪ \times ৫ = ২০$ এবং <span class="nb" style="white-space:nowrap">$৪ + ৫ = ৯$।</span>

$$\begin{aligned}
২x^{২} + ৯x + ১০ &= ২x^{২} + ৪x + ৫x + ১০ \\
&= ২x(x+২) + ৫(x+২) \\
&= (x+২)(২x+৫)
\end{aligned}$$

**উত্তর:** $(x+২)(২x+৫)$
:::
:::

::: example উদাহরণ ৮
$৩x^{২} + x - ১০$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
<span class="nb" style="white-space:nowrap">$৩ \times (-১০) = -৩০$।</span> গুণফল ঋণাত্মক, তাই সংখ্যা দুটি বিপরীত চিহ্নের; যোগফল <span class="nb" style="white-space:nowrap">$+১$,</span> তাই বড়টি ধনাত্মক। $(-৫) \times ৬ = -৩০$ এবং <span class="nb" style="white-space:nowrap">$(-৫) + ৬ = ১$।</span>

$$\begin{aligned}
৩x^{২} + x - ১০ &= ৩x^{২} + ৬x - ৫x - ১০ \\
&= ৩x(x+২) - ৫(x+২) \\
&= (x+২)(৩x-৫)
\end{aligned}$$

**উত্তর:** $(x+২)(৩x-৫)$
:::
:::

::: example উদাহরণ ৯
$৪x^{২} - ২৩x + ৩৩$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
<span class="nb" style="white-space:nowrap">$৪ \times ৩৩ = ১৩২$।</span> গুণফল ধনাত্মক, যোগফল $-২৩$ ঋণাত্মক; তাই দুটিই ঋণাত্মক। <span style="white-space:nowrap">$(-১১) \times (-১২) = ১৩২$</span> এবং <span class="nb" style="white-space:nowrap">$(-১১) + (-১২) = -২৩$।</span>

$$\begin{aligned}
৪x^{২} - ২৩x + ৩৩ &= ৪x^{২} - ১১x - ১২x + ৩৩ \\
&= x(৪x-১১) - ৩(৪x-১১) \\
&= (৪x-১১)(x-৩)
\end{aligned}$$

**উত্তর:** $(৪x-১১)(x-৩)$
:::
:::

::: example উদাহরণ ১০
$৯x^{২} - ৯x - ৪$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
<span class="nb" style="white-space:nowrap">$৯ \times (-৪) = -৩৬$।</span> গুণফল ঋণাত্মক, তাই বিপরীত চিহ্ন; যোগফল <span class="nb" style="white-space:nowrap">$-৯$,</span> তাই বড়টি ঋণাত্মক। <span style="white-space:nowrap">$৩ \times (-১২) = -৩৬$</span> এবং <span class="nb" style="white-space:nowrap">$৩ + (-১২) = -৯$।</span>

$$\begin{aligned}
৯x^{২} - ৯x - ৪ &= ৯x^{২} + ৩x - ১২x - ৪ \\
&= ৩x(৩x+১) - ৪(৩x+১) \\
&= (৩x+১)(৩x-৪)
\end{aligned}$$

**উত্তর:** $(৩x+১)(৩x-৪)$
:::
:::

::: work কাজ (পৃষ্ঠা ৬৭)
উৎপাদকে বিশ্লেষণ করো: <span style="white-space:nowrap">১। $৮x^{২} + ১৮x + ৯$</span> &emsp; <span style="white-space:nowrap">২। $২৭x^{২} + ১৫x + ২$</span> &emsp; <span style="white-space:nowrap">৩। $২a^{২} - ৬a - ২০$</span>

::: sol ১-এর সমাধান
<span class="nb" style="white-space:nowrap">$৮ \times ৯ = ৭২$।</span> এখন $৬ \times ১২ = ৭২$ এবং <span class="nb" style="white-space:nowrap">$৬ + ১২ = ১৮$।</span>

$$\begin{aligned}
৮x^{২} + ১৮x + ৯ &= ৮x^{২} + ৬x + ১২x + ৯ \\
&= ২x(৪x+৩) + ৩(৪x+৩) \\
&= (৪x+৩)(২x+৩)
\end{aligned}$$
:::

::: sol ২-এর সমাধান
<span class="nb" style="white-space:nowrap">$২৭ \times ২ = ৫৪$।</span> এখন $৬ \times ৯ = ৫৪$ এবং <span class="nb" style="white-space:nowrap">$৬ + ৯ = ১৫$।</span>

$$\begin{aligned}
২৭x^{২} + ১৫x + ২ &= ২৭x^{২} + ৯x + ৬x + ২ \\
&= ৯x(৩x+১) + ২(৩x+১) \\
&= (৩x+১)(৯x+২)
\end{aligned}$$
:::

::: sol ৩-এর সমাধান
তিনটি পদই $২$ দিয়ে ভাগ যায়, তাই আগে $২$ সাধারণ নিই। তারপর <span class="nb" style="white-space:nowrap">$a^{২} - ৩a - ১০$-এ</span> যোগফল <span class="nb" style="white-space:nowrap">$-৩$,</span> গুণফল <span class="nb" style="white-space:nowrap">$-১০$:</span> সংখ্যা দুটি $-৫$ ও <span class="nb" style="white-space:nowrap">$২$।</span>

$$\begin{aligned}
২a^{২} - ৬a - ২০ &= ২(a^{২} - ৩a - ১০) \\
&= ২(a^{২} - ৫a + ২a - ১০) \\
&= ২\{a(a-৫) + ২(a-৫)\} \\
&= ২(a-৫)(a+২)
\end{aligned}$$
:::
:::

::: warn যে ভুলগুলো বেশি হয়
- $ax^{২}+bx+c$ আকারে $a \times c$ না নিয়ে শুধু <span class="nb" style="white-space:nowrap">$c$-এর</span> উৎপাদক খোঁজা। <span class="nb" style="white-space:nowrap">$২x^{২}+৯x+১০$-এ</span> <span class="nb" style="white-space:nowrap">$১০$-এর</span> জোড়া নয়, <span class="nb" style="white-space:nowrap">$২০$-এর</span> জোড়া খুঁজতে হবে।
- $a \times c$ বের করার সময় চিহ্ন ভুলে যাওয়া। <span class="nb" style="white-space:nowrap">$৩x^{২} + x - ১০$-এ</span> গুণফল <span class="nb" style="white-space:nowrap">$-৩০$,</span> কিন্তু $৩০$ নয়।
- মাঝের পদ ভাঙার পর দ্বিতীয় জোড়া থেকে বিয়োগ চিহ্নসহ সাধারণ নিলে ভেতরের চিহ্ন না বদলানো। <span class="nb" style="white-space:nowrap">$-৫x - ১০ = -৫(x+২)$।</span>
- দুই জোড়ার বন্ধনী না মিললে বুঝবে কোথাও ভুল হয়েছে — সংখ্যা-জোড়া বা চিহ্ন আবার দেখো।
:::

::: tip নিজে নিজে যাচাই
উত্তরের বন্ধনী দুটি গুণ করে দেখো। যেমন <span class="nb" style="white-space:nowrap">$(x+২)(৩x-৫) = ৩x^{২} - ৫x + ৬x - ১০ = ৩x^{২} + x - ১০$।</span> প্রশ্নের রাশি ফিরে এলে উত্তর নিশ্চিত সঠিক।
:::
