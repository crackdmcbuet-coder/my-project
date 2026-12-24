### মৌলিক গুণনীয়কের সাহায্যে বর্গমূল

::: concept জোড়া ভেঙে দুই দলে ভাগ
$36$-কে মৌলিক সংখ্যার গুণফলে ভাঙলে পাই $2\times2\times3\times3$। এবার প্রতিটি জোড়া থেকে একটি করে নিয়ে দুটি সমান দল বানাও:
$$36=(2\times3)\times(2\times3)=6\times6$$
দুই দলই $6$। তাই $6$-কে নিজের সাথে গুণ করলে $36$ হয়, অর্থাৎ $\sqrt{36}=6$। প্রতি জোড়া থেকে একটি করে নেওয়ার কারণ এটিই।
:::

মৌলিক সংখ্যা মানে $1$-এর চেয়ে বড় এমন সংখ্যা, যাকে কেবল $1$ আর সেই সংখ্যাটি দিয়েই নিঃশেষে ভাগ করা যায়: $2, 3, 5, 7, 11, 13, \ldots$। ভাঙার সময় ছোট মৌলিক সংখ্যা দিয়ে শুরু করলে সুবিধা।

::: steps মৌলিক গুণনীয়ক দিয়ে বর্গমূল: ৪টি ধাপ
1. **ভাঙো:** সংখ্যাটিকে মৌলিক গুণনীয়কে বিশ্লেষণ করো।
2. **জোড়া বাঁধো:** একই রকম দুটি করে গুণনীয়ক পাশাপাশি লিখে জোড়া বানাও।
3. **একটি করে নাও:** প্রতি জোড়ার বদলে একটি গুণনীয়ক নিয়ে গুণ আকারে লেখো।
4. **গুণ করো:** নেওয়া গুণনীয়কগুলোর গুণফলই বর্গমূল।
:::

::: example নিজে করে দেখি: $16$ ও $36$-এর বর্গমূল
মৌলিক গুণনীয়কের সাহায্যে $16$ ও $36$-এর বর্গমূল বের করো।

::: sol
**$16$-এর বর্গমূল:**

::: fig চিত্র: $16$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 130" width="150" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">2</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">16</text>
<text x="50" y="56" class="num b tB s2" text-anchor="end">2</text>
<path d="M60 40 V64 H126" class="s2"/>
<text x="96" y="56" class="num s2" text-anchor="middle">8</text>
<text x="50" y="86" class="num b tB s3" text-anchor="end">2</text>
<path d="M60 70 V94 H126" class="s3"/>
<text x="96" y="86" class="num s3" text-anchor="middle">4</text>
<text x="96" y="116" class="num b tB s4" text-anchor="middle">2</text>
</svg>
:::

$$\begin{aligned}
16&=2\times2\times2\times2\\
&=(2\times2)\times(2\times2)
\end{aligned}$$
প্রতি জোড়া থেকে একটি করে নিয়ে, $\sqrt{16}=2\times2=4$।

**$36$-এর বর্গমূল:**

::: fig চিত্র: $36$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 130" width="150" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">2</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">36</text>
<text x="50" y="56" class="num b tB s2" text-anchor="end">2</text>
<path d="M60 40 V64 H126" class="s2"/>
<text x="96" y="56" class="num s2" text-anchor="middle">18</text>
<text x="50" y="86" class="num b tB s3" text-anchor="end">3</text>
<path d="M60 70 V94 H126" class="s3"/>
<text x="96" y="86" class="num s3" text-anchor="middle">9</text>
<text x="96" y="116" class="num b tB s4" text-anchor="middle">3</text>
</svg>
:::

$$\begin{aligned}
36&=2\times2\times3\times3\\
&=(2\times2)\times(3\times3)
\end{aligned}$$
প্রতি জোড়া থেকে একটি করে নিয়ে, $\sqrt{36}=2\times3=6$।

::: fig চিত্র: $36$-এর প্রতি জোড়া থেকে একটি করে গুণনীয়ক
<svg viewBox="0 0 196 166" width="196" class="anim">
<rect x="14" y="26" width="76" height="40" rx="10" class="fillW sA dash s2"/>
<circle cx="34" cy="46" r="14" class="fillA sA s1"/>
<text x="34" y="51" class="num b s1" text-anchor="middle">2</text>
<circle cx="70" cy="46" r="14" class="fillA sA s1"/>
<text x="70" y="51" class="num b s1" text-anchor="middle">2</text>
<line x1="52" y1="70" x2="52" y2="98" class="arrow sA s3"/>
<circle cx="52" cy="116" r="14" class="fillA sA s3"/>
<text x="52" y="121" class="num b s3" text-anchor="middle">2</text>
<text x="96" y="121" class="num s3" text-anchor="middle">×</text>
<rect x="102" y="26" width="76" height="40" rx="10" class="fillW sB dash s2"/>
<circle cx="122" cy="46" r="14" class="fillB sB s1"/>
<text x="122" y="51" class="num b s1" text-anchor="middle">3</text>
<circle cx="158" cy="46" r="14" class="fillB sB s1"/>
<text x="158" y="51" class="num b s1" text-anchor="middle">3</text>
<line x1="140" y1="70" x2="140" y2="98" class="arrow sB s3"/>
<circle cx="140" cy="116" r="14" class="fillB sB s3"/>
<text x="140" y="121" class="num b s3" text-anchor="middle">3</text>
<text x="98.0" y="16" class="bn small s2" text-anchor="middle">জোড়া বাঁধো</text>
<text x="98.0" y="154" class="num b big tC s4" text-anchor="middle">= 6</text>
</svg>
:::

**উত্তর:** $\sqrt{16}=4$ এবং $\sqrt{36}=6$।
:::
:::

::: example উদাহরণ ১
মৌলিক গুণনীয়কের সাহায্যে $3136$-এর বর্গমূল নির্ণয় করো।

::: sol
**ধাপ ১ (ভাঙো):** $3136$ জোড় সংখ্যা, তাই $2$ দিয়ে ভাগ শুরু করি। $49$ পেলে আর $2$ দিয়ে ভাগ যায় না; তখন $7$ দিয়ে ভাগ করি।

::: fig চিত্র: $3136$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 250" width="150" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">2</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">3136</text>
<text x="50" y="56" class="num b tB s2" text-anchor="end">2</text>
<path d="M60 40 V64 H126" class="s2"/>
<text x="96" y="56" class="num s2" text-anchor="middle">1568</text>
<text x="50" y="86" class="num b tB s3" text-anchor="end">2</text>
<path d="M60 70 V94 H126" class="s3"/>
<text x="96" y="86" class="num s3" text-anchor="middle">784</text>
<text x="50" y="116" class="num b tB s4" text-anchor="end">2</text>
<path d="M60 100 V124 H126" class="s4"/>
<text x="96" y="116" class="num s4" text-anchor="middle">392</text>
<text x="50" y="146" class="num b tB s5" text-anchor="end">2</text>
<path d="M60 130 V154 H126" class="s5"/>
<text x="96" y="146" class="num s5" text-anchor="middle">196</text>
<text x="50" y="176" class="num b tB s6" text-anchor="end">2</text>
<path d="M60 160 V184 H126" class="s6"/>
<text x="96" y="176" class="num s6" text-anchor="middle">98</text>
<text x="50" y="206" class="num b tB s7" text-anchor="end">7</text>
<path d="M60 190 V214 H126" class="s7"/>
<text x="96" y="206" class="num s7" text-anchor="middle">49</text>
<text x="96" y="236" class="num b tB s8" text-anchor="middle">7</text>
</svg>
:::

$$3136=2\times2\times2\times2\times2\times2\times7\times7$$

**ধাপ ২ (জোড়া বাঁধো):**
$$3136=(2\times2)\times(2\times2)\times(2\times2)\times(7\times7)$$

**ধাপ ৩ ও ৪ (একটি করে নিয়ে গুণ করো):**

::: fig চিত্র: চার জোড়া থেকে চারটি গুণনীয়ক
<svg viewBox="0 0 372 166" width="372" class="anim">
<rect x="14" y="26" width="76" height="40" rx="10" class="fillW sA dash s2"/>
<circle cx="34" cy="46" r="14" class="fillA sA s1"/>
<text x="34" y="51" class="num b s1" text-anchor="middle">2</text>
<circle cx="70" cy="46" r="14" class="fillA sA s1"/>
<text x="70" y="51" class="num b s1" text-anchor="middle">2</text>
<line x1="52" y1="70" x2="52" y2="98" class="arrow sA s3"/>
<circle cx="52" cy="116" r="14" class="fillA sA s3"/>
<text x="52" y="121" class="num b s3" text-anchor="middle">2</text>
<text x="96" y="121" class="num s3" text-anchor="middle">×</text>
<rect x="102" y="26" width="76" height="40" rx="10" class="fillW sA dash s2"/>
<circle cx="122" cy="46" r="14" class="fillA sA s1"/>
<text x="122" y="51" class="num b s1" text-anchor="middle">2</text>
<circle cx="158" cy="46" r="14" class="fillA sA s1"/>
<text x="158" y="51" class="num b s1" text-anchor="middle">2</text>
<line x1="140" y1="70" x2="140" y2="98" class="arrow sA s3"/>
<circle cx="140" cy="116" r="14" class="fillA sA s3"/>
<text x="140" y="121" class="num b s3" text-anchor="middle">2</text>
<text x="184" y="121" class="num s3" text-anchor="middle">×</text>
<rect x="190" y="26" width="76" height="40" rx="10" class="fillW sA dash s2"/>
<circle cx="210" cy="46" r="14" class="fillA sA s1"/>
<text x="210" y="51" class="num b s1" text-anchor="middle">2</text>
<circle cx="246" cy="46" r="14" class="fillA sA s1"/>
<text x="246" y="51" class="num b s1" text-anchor="middle">2</text>
<line x1="228" y1="70" x2="228" y2="98" class="arrow sA s3"/>
<circle cx="228" cy="116" r="14" class="fillA sA s3"/>
<text x="228" y="121" class="num b s3" text-anchor="middle">2</text>
<text x="272" y="121" class="num s3" text-anchor="middle">×</text>
<rect x="278" y="26" width="76" height="40" rx="10" class="fillW sB dash s2"/>
<circle cx="298" cy="46" r="14" class="fillB sB s1"/>
<text x="298" y="51" class="num b s1" text-anchor="middle">7</text>
<circle cx="334" cy="46" r="14" class="fillB sB s1"/>
<text x="334" y="51" class="num b s1" text-anchor="middle">7</text>
<line x1="316" y1="70" x2="316" y2="98" class="arrow sB s3"/>
<circle cx="316" cy="116" r="14" class="fillB sB s3"/>
<text x="316" y="121" class="num b s3" text-anchor="middle">7</text>
<text x="186.0" y="16" class="bn small s2" text-anchor="middle">একই গুণনীয়ক জোড়ায় জোড়ায়</text>
<text x="186.0" y="154" class="num b big tC s4" text-anchor="middle">= 56</text>
</svg>
:::

$$\sqrt{3136}=2\times2\times2\times7=56$$

**যাচাই:** $56\times56=3136$।

**উত্তর:** $56$
:::
:::

::: example নিজে করে দেখি: জোড়া না মিললে
$72$ পূর্ণবর্গ সংখ্যা কি? মৌলিক গুণনীয়কের সাহায্যে দেখাও।

::: sol
::: fig চিত্র: $72$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 160" width="150" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">2</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">72</text>
<text x="50" y="56" class="num b tB s2" text-anchor="end">2</text>
<path d="M60 40 V64 H126" class="s2"/>
<text x="96" y="56" class="num s2" text-anchor="middle">36</text>
<text x="50" y="86" class="num b tB s3" text-anchor="end">2</text>
<path d="M60 70 V94 H126" class="s3"/>
<text x="96" y="86" class="num s3" text-anchor="middle">18</text>
<text x="50" y="116" class="num b tB s4" text-anchor="end">3</text>
<path d="M60 100 V124 H126" class="s4"/>
<text x="96" y="116" class="num s4" text-anchor="middle">9</text>
<text x="96" y="146" class="num b tB s5" text-anchor="middle">3</text>
</svg>
:::

$$72=(2\times2)\times2\times(3\times3)$$
একটি $2$ জোড়া ছাড়া রয়ে গেছে। তাই গুণনীয়কগুলোকে দুটি সমান দলে ভাগ করা যায় না।

**উত্তর:** $72$ পূর্ণবর্গ নয়।
:::
:::

::: tip
মৌলিক গুণনীয়কে ভাঙলে দুটি কাজ একসাথে হয়: সব গুণনীয়ক জোড়ায় মিললে সংখ্যাটি পূর্ণবর্গ এবং বর্গমূলও হাতে আসে; একটিও একা থাকলে সেটি পূর্ণবর্গ নয়।
:::

::: warn
$\sqrt{3136}$ বের করতে আটটি গুণনীয়কের সবগুলো গুণ করলে আবার $3136$-ই ফিরে আসে। প্রতি *জোড়া* থেকে মাত্র *একটি* নিতে হবে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫)
গুণনীয়কের সাহায্যে $1024$ এবং $1849$-এর বর্গমূল নির্ণয় করো।

::: sol
**$1024$-এর বর্গমূল:** সংখ্যাটিকে বারবার $2$ দিয়ে ভাগ করি।

::: fig চিত্র: $1024$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 310" width="115" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">2</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">1024</text>
<text x="50" y="56" class="num b tB s2" text-anchor="end">2</text>
<path d="M60 40 V64 H126" class="s2"/>
<text x="96" y="56" class="num s2" text-anchor="middle">512</text>
<text x="50" y="86" class="num b tB s3" text-anchor="end">2</text>
<path d="M60 70 V94 H126" class="s3"/>
<text x="96" y="86" class="num s3" text-anchor="middle">256</text>
<text x="50" y="116" class="num b tB s4" text-anchor="end">2</text>
<path d="M60 100 V124 H126" class="s4"/>
<text x="96" y="116" class="num s4" text-anchor="middle">128</text>
<text x="50" y="146" class="num b tB s5" text-anchor="end">2</text>
<path d="M60 130 V154 H126" class="s5"/>
<text x="96" y="146" class="num s5" text-anchor="middle">64</text>
<text x="50" y="176" class="num b tB s6" text-anchor="end">2</text>
<path d="M60 160 V184 H126" class="s6"/>
<text x="96" y="176" class="num s6" text-anchor="middle">32</text>
<text x="50" y="206" class="num b tB s7" text-anchor="end">2</text>
<path d="M60 190 V214 H126" class="s7"/>
<text x="96" y="206" class="num s7" text-anchor="middle">16</text>
<text x="50" y="236" class="num b tB s8" text-anchor="end">2</text>
<path d="M60 220 V244 H126" class="s8"/>
<text x="96" y="236" class="num s8" text-anchor="middle">8</text>
<text x="50" y="266" class="num b tB s9" text-anchor="end">2</text>
<path d="M60 250 V274 H126" class="s9"/>
<text x="96" y="266" class="num s9" text-anchor="middle">4</text>
<text x="96" y="296" class="num b tB s10" text-anchor="middle">2</text>
</svg>
:::

মোট দশটি $2$, অর্থাৎ পাঁচ জোড়া।
$$\begin{aligned}
1024&=(2\times2)\times(2\times2)\times(2\times2)\times(2\times2)\times(2\times2)\\
\sqrt{1024}&=2\times2\times2\times2\times2=32
\end{aligned}$$
**যাচাই:** $32\times32=1024$।

**$1849$-এর বর্গমূল:** $2, 3, 5, 7$ এমনকি $11, 13$ দিয়েও $1849$ নিঃশেষে ভাগ যায় না। তাই শেষ অঙ্কের নিয়ম কাজে লাগিয়ে গুণনীয়ক খুঁজি।

- $40^2=1600$ ও $50^2=2500$, তাই বর্গমূল $40$ ও $50$-এর মাঝে।
- $1849$-এর শেষে $9$, তাই বর্গমূলের শেষে $3$ বা $7$; অর্থাৎ $43$ বা $47$।
- $43$ দিয়ে ভাগ করে দেখি: $1849\div43=43$, নিঃশেষে ভাগ যায়। $43$ একটি মৌলিক সংখ্যা।

::: fig চিত্র: $1849$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 170 70" width="150" class="anim">
<text x="50" y="26" class="num b tB s1" text-anchor="end">43</text>
<path d="M60 10 V34 H126" class="s1"/>
<text x="96" y="26" class="num s1" text-anchor="middle">1849</text>
<text x="96" y="56" class="num b tB s2" text-anchor="middle">43</text>
</svg>
:::

$$\begin{aligned}
1849&=43\times43\\
\sqrt{1849}&=43
\end{aligned}$$

**উত্তর:** $\sqrt{1024}=32$ এবং $\sqrt{1849}=43$।
:::
:::

এই পদ্ধতি ছোট গুণনীয়ক থাকলে খুব সহজ। কিন্তু $1849$-এর মতো সংখ্যায় মৌলিক গুণনীয়ক খুঁজে পাওয়াই কঠিন। তখন কাজে লাগে ভাগ পদ্ধতি, যা পরের অংশে শিখবে।
