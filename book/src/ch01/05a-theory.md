## ১.৫ সদৃশ ও অসদৃশ আবৃত্ত দশমিক ভগ্নাংশ

দশমিক সংখ্যা যোগ-বিয়োগের সময় আমরা দশমিক বিন্দুর নিচে দশমিক বিন্দু বসিয়ে অঙ্ক মিলিয়ে লিখি। আবৃত্ত দশমিকের বেলায় শুধু বিন্দু মেলালেই চলে না; আবৃত্ত অংশ কোথায় শুরু আর কোথায় শেষ, সেটাও মেলাতে হয়। এই মেলানোর কাজটিই এখানে শিখবে।

### সদৃশ ও অসদৃশ আবৃত্ত দশমিক চেনা

::: concept একই ছাঁচের সংখ্যা
আবৃত্ত দশমিকের দশমিক বিন্দুর ডান পাশকে দুটি ঘরে ভাগ করে ভাবো: আগে **অনাবৃত্ত** ঘর (যে অঙ্কগুলোর পুনরাবৃত্তি হয় না), তারপর **আবৃত্ত** ঘর (যে অঙ্কগুলো ঘুরে ঘুরে আসে)।

$9.45\dot3$ আর $125.89\dot7$ — দুটিতেই অনাবৃত্ত ঘরে $2$টি ও আবৃত্ত ঘরে $1$টি অঙ্ক। অঙ্কগুলো আলাদা, কিন্তু ছাঁচ এক। তাই এরা সদৃশ।
:::

::: formula সংজ্ঞা: সদৃশ ও অসদৃশ আবৃত্ত দশমিক ভগ্নাংশ
দুই বা ততোধিক আবৃত্ত দশমিক ভগ্নাংশ **সদৃশ**, যদি **দুটি শর্তই** পূরণ হয়:

- সবগুলোর **অনাবৃত্ত** অংশের অঙ্ক সংখ্যা সমান, এবং
- সবগুলোর **আবৃত্ত** অংশের অঙ্ক সংখ্যা সমান।

একটি শর্তও ভাঙলে এরা **অসদৃশ**।
:::

সংখ্যাগুলোর অঙ্ক গুনে দেখলেই সিদ্ধান্ত পাওয়া যায়:

| সংখ্যা জোড়া | অনাবৃত্ত অঙ্ক | আবৃত্ত অঙ্ক | সিদ্ধান্ত |
|---|---|---|---|
| $12.\dot4\dot5$ ও $6.\dot3\dot2$ | $0$ ও $0$ | $2$ ও $2$ | সদৃশ |
| $9.45\dot3$ ও $125.89\dot7$ | $2$ ও $2$ | $1$ ও $1$ | সদৃশ |
| $0.3\dot45\dot6$ ও $7.45\dot78\dot9$ | $1$ ও $2$ | $3$ ও $3$ | অসদৃশ (অনাবৃত্ত অংশ মেলেনি) |
| $6.43\dot5\dot7$ ও $2.89\dot34\dot5$ | $2$ ও $2$ | $2$ ও $3$ | অসদৃশ (আবৃত্ত অংশ মেলেনি) |

::: warn পূর্ণ অংশের অঙ্ক গুনবে না
গণনা শুরু হয় দশমিক বিন্দুর **পর** থেকে। $12.\dot4\dot5$-এর পূর্ণ অংশে দুই অঙ্ক আর $6.\dot3\dot2$-এর পূর্ণ অংশে এক অঙ্ক, তবু এরা সদৃশ। আবার $\dot34\dot5$-এ পৌনঃপুনিক বিন্দু দুটি হলেও আবৃত্ত অঙ্ক $3$টি, কারণ দুই বিন্দুর মাঝের অঙ্কও আবৃত্ত।
:::

### অসদৃশ আবৃত্ত দশমিককে সদৃশ করা

সদৃশ করতে হলে সংখ্যার চেহারা বদলাতে হবে, কিন্তু মান বদলানো যাবে না। সেটা কীভাবে সম্ভব?

::: concept পৌনঃপুনিক বিন্দু সরে, সংখ্যা বদলায় না
$6.45\dot3\dot7$ মানে $6.45373737\ldots$, যেখানে $37$ চলতেই থাকে। এই অসীম সারির কোন অঙ্ক থেকে আবৃত্ত অংশ ধরা হবে, আর একবারে কতটুকু খণ্ড ধরা হবে, তা আমরা সুবিধামতো বেছে নিতে পারি। দুইভাবে বদলানো যায়:

- **খণ্ড লম্বা করা:** $37$-এর বদলে $3737$-কে আবৃত্ত খণ্ড ধরা।
- **শুরু ডানে সরানো:** প্রথম $3$-কে অনাবৃত্ত অংশে দিয়ে $73$-কে আবৃত্ত খণ্ড ধরা।
:::

::: fig চিত্র: একই অঙ্কের সারি $6.45373737\ldots$, চার রকম লেখা (নীল = অনাবৃত্ত, কমলা = আবৃত্ত)
<svg viewBox="0 0 530 200" width="500" class="anim">
<text x="38" y="34" class="num b s1" text-anchor="end">6</text>
<circle cx="45" cy="33" r="1.8" class="dot s1"/>
<rect x="50" y="12" width="30" height="32" rx="4" class="fillA sA s1"/>
<text x="65" y="34" class="num s1" text-anchor="middle">4</text>
<rect x="83" y="12" width="30" height="32" rx="4" class="fillA sA s1"/>
<text x="98" y="34" class="num s1" text-anchor="middle">5</text>
<rect x="116" y="12" width="30" height="32" rx="4" class="fillB sB s1"/>
<text x="131" y="34" class="num s1" text-anchor="middle">3</text>
<circle cx="131" cy="17" r="2.2" class="dot s1"/>
<rect x="149" y="12" width="30" height="32" rx="4" class="fillB sB s1"/>
<text x="164" y="34" class="num s1" text-anchor="middle">7</text>
<circle cx="164" cy="17" r="2.2" class="dot s1"/>
<rect x="182" y="12" width="30" height="32" rx="4" class="fillW thin s1"/>
<text x="197" y="34" class="num s1" text-anchor="middle">3</text>
<rect x="215" y="12" width="30" height="32" rx="4" class="fillW thin s1"/>
<text x="230" y="34" class="num s1" text-anchor="middle">7</text>
<rect x="248" y="12" width="30" height="32" rx="4" class="fillW thin s1"/>
<text x="263" y="34" class="num s1" text-anchor="middle">3</text>
<rect x="281" y="12" width="30" height="32" rx="4" class="fillW thin s1"/>
<text x="296" y="34" class="num s1" text-anchor="middle">7</text>
<text x="318" y="34" class="num s1">…</text>
<text x="344" y="33" class="bn s1">২টি অনাবৃত্ত, ২টি আবৃত্ত</text>
<text x="38" y="80" class="num b s2" text-anchor="end">6</text>
<circle cx="45" cy="79" r="1.8" class="dot s2"/>
<rect x="50" y="58" width="30" height="32" rx="4" class="fillA sA s2"/>
<text x="65" y="80" class="num s2" text-anchor="middle">4</text>
<rect x="83" y="58" width="30" height="32" rx="4" class="fillA sA s2"/>
<text x="98" y="80" class="num s2" text-anchor="middle">5</text>
<rect x="116" y="58" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="131" y="80" class="num s2" text-anchor="middle">3</text>
<circle cx="131" cy="63" r="2.2" class="dot s2"/>
<rect x="149" y="58" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="164" y="80" class="num s2" text-anchor="middle">7</text>
<rect x="182" y="58" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="197" y="80" class="num s2" text-anchor="middle">3</text>
<rect x="215" y="58" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="230" y="80" class="num s2" text-anchor="middle">7</text>
<circle cx="230" cy="63" r="2.2" class="dot s2"/>
<rect x="248" y="58" width="30" height="32" rx="4" class="fillW thin s2"/>
<text x="263" y="80" class="num s2" text-anchor="middle">3</text>
<rect x="281" y="58" width="30" height="32" rx="4" class="fillW thin s2"/>
<text x="296" y="80" class="num s2" text-anchor="middle">7</text>
<text x="318" y="80" class="num s2">…</text>
<text x="344" y="79" class="bn s2">২টি অনাবৃত্ত, ৪টি আবৃত্ত</text>
<text x="38" y="126" class="num b s3" text-anchor="end">6</text>
<circle cx="45" cy="125" r="1.8" class="dot s3"/>
<rect x="50" y="104" width="30" height="32" rx="4" class="fillA sA s3"/>
<text x="65" y="126" class="num s3" text-anchor="middle">4</text>
<rect x="83" y="104" width="30" height="32" rx="4" class="fillA sA s3"/>
<text x="98" y="126" class="num s3" text-anchor="middle">5</text>
<rect x="116" y="104" width="30" height="32" rx="4" class="fillA sA s3"/>
<text x="131" y="126" class="num s3" text-anchor="middle">3</text>
<rect x="149" y="104" width="30" height="32" rx="4" class="fillB sB s3"/>
<text x="164" y="126" class="num s3" text-anchor="middle">7</text>
<circle cx="164" cy="109" r="2.2" class="dot s3"/>
<rect x="182" y="104" width="30" height="32" rx="4" class="fillB sB s3"/>
<text x="197" y="126" class="num s3" text-anchor="middle">3</text>
<circle cx="197" cy="109" r="2.2" class="dot s3"/>
<rect x="215" y="104" width="30" height="32" rx="4" class="fillW thin s3"/>
<text x="230" y="126" class="num s3" text-anchor="middle">7</text>
<rect x="248" y="104" width="30" height="32" rx="4" class="fillW thin s3"/>
<text x="263" y="126" class="num s3" text-anchor="middle">3</text>
<rect x="281" y="104" width="30" height="32" rx="4" class="fillW thin s3"/>
<text x="296" y="126" class="num s3" text-anchor="middle">7</text>
<text x="318" y="126" class="num s3">…</text>
<text x="344" y="125" class="bn s3">৩টি অনাবৃত্ত, ২টি আবৃত্ত</text>
<text x="38" y="172" class="num b s4" text-anchor="end">6</text>
<circle cx="45" cy="171" r="1.8" class="dot s4"/>
<rect x="50" y="150" width="30" height="32" rx="4" class="fillA sA s4"/>
<text x="65" y="172" class="num s4" text-anchor="middle">4</text>
<rect x="83" y="150" width="30" height="32" rx="4" class="fillA sA s4"/>
<text x="98" y="172" class="num s4" text-anchor="middle">5</text>
<rect x="116" y="150" width="30" height="32" rx="4" class="fillA sA s4"/>
<text x="131" y="172" class="num s4" text-anchor="middle">3</text>
<rect x="149" y="150" width="30" height="32" rx="4" class="fillA sA s4"/>
<text x="164" y="172" class="num s4" text-anchor="middle">7</text>
<rect x="182" y="150" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="197" y="172" class="num s4" text-anchor="middle">3</text>
<circle cx="197" cy="155" r="2.2" class="dot s4"/>
<rect x="215" y="150" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="230" y="172" class="num s4" text-anchor="middle">7</text>
<circle cx="230" cy="155" r="2.2" class="dot s4"/>
<rect x="248" y="150" width="30" height="32" rx="4" class="fillW thin s4"/>
<text x="263" y="172" class="num s4" text-anchor="middle">3</text>
<rect x="281" y="150" width="30" height="32" rx="4" class="fillW thin s4"/>
<text x="296" y="172" class="num s4" text-anchor="middle">7</text>
<text x="318" y="172" class="num s4">…</text>
<text x="344" y="171" class="bn s4">৪টি অনাবৃত্ত, ২টি আবৃত্ত</text>
</svg>
:::

::: formula মান অপরিবর্তিত থাকার নিয়ম
আবৃত্ত অংশের অঙ্কগুলো একই ক্রমে বারবার লিখলে, কিংবা আবৃত্ত অংশের শুরু ডানে সরিয়ে নিলে, দশমিক ভগ্নাংশের মান বদলায় না। যেমন,
$$6.45\dot3\dot7=6.45\dot373\dot7=6.453\dot7\dot3=6.4537\dot3\dot7$$
:::

**সাধারণ ভগ্নাংশে বদলে যাচাই:** আবৃত্ত দশমিককে ভগ্নাংশে নেওয়ার নিয়ম লাগিয়ে দেখি তিনটি রূপই এক সংখ্যা কি না।

$$\begin{aligned}
6.45\dot3\dot7 &= \frac{64537-645}{9900}=\frac{63892}{9900} \\[6pt]
6.45\dot373\dot7 &= \frac{6453737-645}{999900}=\frac{6453092}{999900}=\frac{63892\times101}{9900\times101}=\frac{63892}{9900} \\[6pt]
6.4537\dot3\dot7 &= \frac{6453737-64537}{990000}=\frac{6389200}{990000}=\frac{63892}{9900}
\end{aligned}$$

একইভাবে $6.453\dot7\dot3=\dfrac{645373-6453}{99000}=\dfrac{638920}{99000}=\dfrac{63892}{9900}$। অর্থাৎ চারটি রূপেরই মান সমান।

::: warn আবৃত্ত খণ্ড মাঝপথে কাটা যাবে না
আবৃত্ত অঙ্ক $2$টি হলে নতুন খণ্ড $2, 4, 6,\ldots$ অঙ্কের হতে পারে, $3$ অঙ্কের নয়।

$0.\dot3\dot4=0.343434\ldots$, কিন্তু $0.\dot34\dot3=0.343343\ldots$; চতুর্থ অঙ্ক থেকেই সংখ্যা দুটি আলাদা।
:::

### সদৃশ করার পদ্ধতি

::: steps অসদৃশ থেকে সদৃশ: তিন ধাপ
1. **গণনা করো:** প্রতিটি সংখ্যার অনাবৃত্ত অংশে কয়টি আর আবৃত্ত অংশে কয়টি অঙ্ক আছে, গুনে লেখো।
2. **অনাবৃত্ত অংশ সমান করো:** সবচেয়ে বেশি যে অঙ্ক সংখ্যা পেলে, প্রত্যেকটির অনাবৃত্ত অংশ তত অঙ্কের করো।
3. **আবৃত্ত অংশ সমান করো:** আবৃত্ত অঙ্ক সংখ্যাগুলোর ল.সা.গু. যত, প্রত্যেকটির আবৃত্ত অংশ তত অঙ্কের করো।
:::

**ল.সা.গু. কেন?** $1$ অঙ্কের খণ্ড যেকোনো দৈর্ঘ্যে, $2$ অঙ্কের খণ্ড $2,4,6,\ldots$ দৈর্ঘ্যে আর $3$ অঙ্কের খণ্ড $3,6,9,\ldots$ দৈর্ঘ্যে গিয়ে পুরো হয়। তিনটিই একসাথে পুরো হয় প্রথমবার $6$ অঙ্কে, আর $6$ হলো $1,2,3$-এর ল.সা.গু.।

::: fig চিত্র: $1$, $2$ ও $3$ অঙ্কের খণ্ড প্রথমবার একসাথে শেষ হয় $6$ অঙ্কে
<svg viewBox="0 0 460 174" width="430" class="anim">
<text x="116" y="33" class="bn s1" text-anchor="end">১ অঙ্কের খণ্ড</text>
<rect x="132" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="150" y="34" class="num s1" text-anchor="middle">6</text>
<rect x="172" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="190" y="34" class="num s1" text-anchor="middle">6</text>
<rect x="212" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="230" y="34" class="num s1" text-anchor="middle">6</text>
<rect x="252" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="270" y="34" class="num s1" text-anchor="middle">6</text>
<rect x="292" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="310" y="34" class="num s1" text-anchor="middle">6</text>
<rect x="332" y="12" width="36" height="32" rx="5" class="fillA sA s1"/>
<text x="350" y="34" class="num s1" text-anchor="middle">6</text>
<text x="384" y="33" class="bn s1">৬ বার</text>
<text x="116" y="79" class="bn s2" text-anchor="end">২ অঙ্কের খণ্ড</text>
<rect x="132" y="58" width="76" height="32" rx="5" class="fillB sB s2"/>
<text x="150" y="80" class="num s2" text-anchor="middle">4</text>
<text x="190" y="80" class="num s2" text-anchor="middle">5</text>
<rect x="212" y="58" width="76" height="32" rx="5" class="fillB sB s2"/>
<text x="230" y="80" class="num s2" text-anchor="middle">4</text>
<text x="270" y="80" class="num s2" text-anchor="middle">5</text>
<rect x="292" y="58" width="76" height="32" rx="5" class="fillB sB s2"/>
<text x="310" y="80" class="num s2" text-anchor="middle">4</text>
<text x="350" y="80" class="num s2" text-anchor="middle">5</text>
<text x="384" y="79" class="bn s2">৩ বার</text>
<text x="116" y="125" class="bn s3" text-anchor="end">৩ অঙ্কের খণ্ড</text>
<rect x="132" y="104" width="116" height="32" rx="5" class="fillC sC s3"/>
<text x="150" y="126" class="num s3" text-anchor="middle">4</text>
<text x="190" y="126" class="num s3" text-anchor="middle">2</text>
<text x="230" y="126" class="num s3" text-anchor="middle">3</text>
<rect x="252" y="104" width="116" height="32" rx="5" class="fillC sC s3"/>
<text x="270" y="126" class="num s3" text-anchor="middle">4</text>
<text x="310" y="126" class="num s3" text-anchor="middle">2</text>
<text x="350" y="126" class="num s3" text-anchor="middle">3</text>
<text x="384" y="125" class="bn s3">২ বার</text>
<line x1="370" y1="4" x2="370" y2="146" class="dash hl s4"/>
<text x="370" y="164" class="bn b s4" text-anchor="middle">৬ অঙ্কে সবগুলো একসাথে শেষ</text>
</svg>
:::

::: example ছোট উদাহরণ (দুটি সংখ্যা)
$4.1\dot6$ ও $2.\dot3\dot5$ কে সদৃশ আবৃত্ত দশমিক ভগ্নাংশে পরিণত করো।

::: sol
**ধাপ ১ (গণনা)।** অনাবৃত্ত অঙ্ক সংখ্যা যথাক্রমে $1$ ও $0$; আবৃত্ত অঙ্ক সংখ্যা যথাক্রমে $1$ ও $2$।

**ধাপ ২ (অনাবৃত্ত অংশ)।** $1$ ও $0$-এর মধ্যে বড় $1$, তাই দুটিতেই অনাবৃত্ত অঙ্ক হবে $1$টি।

**ধাপ ৩ (আবৃত্ত অংশ)।** $1$ ও $2$-এর ল.সা.গু. $2$, তাই দুটিতেই আবৃত্ত অঙ্ক হবে $2$টি। সংখ্যা দুটি লম্বা করে লিখে প্রথম $1$ অঙ্ককে অনাবৃত্ত ও পরের $2$ অঙ্ককে আবৃত্ত ধরি:

$$\begin{aligned}
4.1\dot6 &= 4.1666\ldots = 4.1\dot6\dot6 \\
2.\dot3\dot5 &= 2.3535\ldots = 2.3\dot5\dot3
\end{aligned}$$

**উত্তর:** $4.1\dot6\dot6$ ও $2.3\dot5\dot3$
:::
:::

::: tip লম্বা করে লেখো, তারপর পৌনঃপুনিক বিন্দু বসাও
কোন অঙ্ক কোথায় যাবে মনে মনে হিসাব না করে সংখ্যাটির দশমিক অঙ্কগুলো অন্তত (অনাবৃত্ত + আবৃত্ত) সংখ্যক ঘর পর্যন্ত লিখে ফেলো। তারপর অনাবৃত্ত ঘরগুলো গুনে বাদ দিয়ে ঠিক পরের অঙ্কে প্রথম পৌনঃপুনিক বিন্দু, আর আবৃত্ত অংশের শেষ অঙ্কে দ্বিতীয়টি দাও।
:::

::: example উদাহরণ ৮
$5.\dot6$, $7.3\dot4\dot5$ ও $10.78\dot42\dot3$ কে সদৃশ আবৃত্ত দশমিক ভগ্নাংশে পরিণত করো।

::: sol
আগে দুই অংশের অঙ্ক গুনি:

| সংখ্যা | অনাবৃত্ত অঙ্ক সংখ্যা | আবৃত্ত অঙ্ক সংখ্যা |
|---|---|---|
| $5.\dot6$ | $0$ | $1$ |
| $7.3\dot4\dot5$ | $1$ | $2$ |
| $10.78\dot42\dot3$ | $2$ | $3$ |
| **সদৃশ করতে চাই** | সবচেয়ে বেশি $=2$ | $1,2,3$-এর ল.সা.গু. $=6$ |

তাই প্রতিটিতে দশমিক বিন্দুর পরে $2+6=8$টি অঙ্ক লিখব; প্রথম $2$টি অনাবৃত্ত, পরের $6$টি আবৃত্ত।

::: fig চিত্র: উদাহরণ ৮-এর তিনটি সংখ্যা একই ছাঁচে
<svg viewBox="0 0 338 156" width="330" class="anim">
<text x="91.5" y="16" class="bn tA" text-anchor="middle">অনাবৃত্ত</text>
<text x="223.5" y="16" class="bn tB" text-anchor="middle">আবৃত্ত</text>
<text x="48" y="48" class="num b s1" text-anchor="end">5</text>
<circle cx="55" cy="47" r="1.8" class="dot s1"/>
<rect x="60" y="26" width="30" height="32" rx="4" class="fillA sA s1"/>
<text x="75" y="48" class="num s1" text-anchor="middle">6</text>
<rect x="93" y="26" width="30" height="32" rx="4" class="fillA sA s1"/>
<text x="108" y="48" class="num s1" text-anchor="middle">6</text>
<rect x="126" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="141" y="48" class="num s2" text-anchor="middle">6</text>
<circle cx="141" cy="31" r="2.2" class="dot s2"/>
<rect x="159" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="174" y="48" class="num s2" text-anchor="middle">6</text>
<rect x="192" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="207" y="48" class="num s2" text-anchor="middle">6</text>
<rect x="225" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="240" y="48" class="num s2" text-anchor="middle">6</text>
<rect x="258" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="273" y="48" class="num s2" text-anchor="middle">6</text>
<rect x="291" y="26" width="30" height="32" rx="4" class="fillB sB s2"/>
<text x="306" y="48" class="num s2" text-anchor="middle">6</text>
<circle cx="306" cy="31" r="2.2" class="dot s2"/>
<text x="48" y="90" class="num b s3" text-anchor="end">7</text>
<circle cx="55" cy="89" r="1.8" class="dot s3"/>
<rect x="60" y="68" width="30" height="32" rx="4" class="fillA sA s3"/>
<text x="75" y="90" class="num s3" text-anchor="middle">3</text>
<rect x="93" y="68" width="30" height="32" rx="4" class="fillA sA s3"/>
<text x="108" y="90" class="num s3" text-anchor="middle">4</text>
<rect x="126" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="141" y="90" class="num s4" text-anchor="middle">5</text>
<circle cx="141" cy="73" r="2.2" class="dot s4"/>
<rect x="159" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="174" y="90" class="num s4" text-anchor="middle">4</text>
<rect x="192" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="207" y="90" class="num s4" text-anchor="middle">5</text>
<rect x="225" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="240" y="90" class="num s4" text-anchor="middle">4</text>
<rect x="258" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="273" y="90" class="num s4" text-anchor="middle">5</text>
<rect x="291" y="68" width="30" height="32" rx="4" class="fillB sB s4"/>
<text x="306" y="90" class="num s4" text-anchor="middle">4</text>
<circle cx="306" cy="73" r="2.2" class="dot s4"/>
<text x="48" y="132" class="num b s5" text-anchor="end">10</text>
<circle cx="55" cy="131" r="1.8" class="dot s5"/>
<rect x="60" y="110" width="30" height="32" rx="4" class="fillA sA s5"/>
<text x="75" y="132" class="num s5" text-anchor="middle">7</text>
<rect x="93" y="110" width="30" height="32" rx="4" class="fillA sA s5"/>
<text x="108" y="132" class="num s5" text-anchor="middle">8</text>
<rect x="126" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="141" y="132" class="num s6" text-anchor="middle">4</text>
<circle cx="141" cy="115" r="2.2" class="dot s6"/>
<rect x="159" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="174" y="132" class="num s6" text-anchor="middle">2</text>
<rect x="192" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="207" y="132" class="num s6" text-anchor="middle">3</text>
<rect x="225" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="240" y="132" class="num s6" text-anchor="middle">4</text>
<rect x="258" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="273" y="132" class="num s6" text-anchor="middle">2</text>
<rect x="291" y="110" width="30" height="32" rx="4" class="fillB sB s6"/>
<text x="306" y="132" class="num s6" text-anchor="middle">3</text>
<circle cx="306" cy="115" r="2.2" class="dot s6"/>
<line x1="124.5" y1="6" x2="124.5" y2="150" class="dash hl"/>
</svg>
:::

$$\begin{aligned}
5.\dot6 &= 5.66\,666666\ldots = 5.66\dot66666\dot6 \\
7.3\dot4\dot5 &= 7.34\,545454\ldots = 7.34\dot54545\dot4 \\
10.78\dot42\dot3 &= 10.78\,423423\ldots = 10.78\dot42342\dot3
\end{aligned}$$

**উত্তর:** $5.66\dot66666\dot6$, $7.34\dot54545\dot4$ ও $10.78\dot42342\dot3$
:::
:::

লক্ষ করো, $7.3\dot4\dot5$-এর আবৃত্ত খণ্ড ছিল $45$; অনাবৃত্ত অংশে একটি $4$ চলে যাওয়ায় নতুন খণ্ড শুরু হয়েছে $5$ দিয়ে।
