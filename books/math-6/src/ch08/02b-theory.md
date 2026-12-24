### মধ্যক (Median)

::: concept গড় কখন ভুল ছবি দেয়
$5$ জন ছাত্রের নম্বর $40, 40, 50, 90, 100$। গড় বের করি:

$$\frac{40+40+50+90+100}{5}=\frac{320}{5}=64$$

কিন্তু $64$ এর কাছাকাছি কেউ পায়নি! তিন জন পেয়েছে $50$ বা তার কম, আর দুই জন $90$ বা তার বেশি। দুটি বড় নম্বর গড়কে উপরে টেনে তুলেছে।

এমন সময় মাঝের জনকে দেখা ভালো। সাজানো নম্বরে ঠিক মাঝখানে আছে $50$। এটিই **মধ্যক**।
:::

::: fig চিত্র: $40, 40, 50, 90, 100$ এর গড় ও মধ্যক
<svg viewBox="0 0 470 135" width="470" class="anim">
<line x1="22" y1="100" x2="448" y2="100"/>
<line x1="40.0" y1="96" x2="40.0" y2="104"/>
<text x="40.0" y="120" class="num" text-anchor="middle">40</text>
<line x1="105.0" y1="96" x2="105.0" y2="104"/>
<text x="105.0" y="120" class="num" text-anchor="middle">50</text>
<line x1="170.0" y1="96" x2="170.0" y2="104"/>
<text x="170.0" y="120" class="num" text-anchor="middle">60</text>
<line x1="235.0" y1="96" x2="235.0" y2="104"/>
<text x="235.0" y="120" class="num" text-anchor="middle">70</text>
<line x1="300.0" y1="96" x2="300.0" y2="104"/>
<text x="300.0" y="120" class="num" text-anchor="middle">80</text>
<line x1="365.0" y1="96" x2="365.0" y2="104"/>
<text x="365.0" y="120" class="num" text-anchor="middle">90</text>
<line x1="430.0" y1="96" x2="430.0" y2="104"/>
<text x="430.0" y="120" class="num" text-anchor="middle">100</text>
<circle cx="40.0" cy="87" r="7" class="fillA sA s1"/>
<circle cx="40.0" cy="70" r="7" class="fillA sA s1"/>
<circle cx="105.0" cy="87" r="7" class="fillC sC s1"/>
<circle cx="365.0" cy="87" r="7" class="fillA sA s1"/>
<circle cx="430.0" cy="87" r="7" class="fillA sA s1"/>
<line x1="105.0" y1="42" x2="105.0" y2="76" class="sC arrow s2"/>
<text x="105.0" y="32" class="bn b tC s2" text-anchor="middle">মধ্যক 50</text>
<line x1="196.0" y1="42" x2="196.0" y2="97" class="hl arrow s3"/>
<text x="200.0" y="32" class="bn b tB s3" text-anchor="middle">গড় 64</text>
<text x="208.0" y="72" class="bn small tB s3" text-anchor="start">কাছে কোনো নম্বর নেই</text>
</svg>
:::

::: formula মধ্যকের সংজ্ঞা
উপাত্তগুলোকে মানের ক্রমানুসারে (ঊর্ধ্বক্রম বা অধঃক্রম) সাজালে যে মান উপাত্তগুলোকে **সমান দুই ভাগে** ভাগ করে, তাকে মধ্যক বলে।
:::

#### উপাত্তের সংখ্যা বিজোড় হলে

$10, 9, 12, 6, 15, 7, 8, 14, 13$ সংখ্যাগুলোর মধ্যক খুঁজি। আগে ছোট থেকে বড় সাজাই। তারপর দুই মাথা থেকে একটি করে কাটতে থাকি। শেষে যেটি একা টিকে থাকে, সেটিই মধ্যক।

::: fig চিত্র: $9$টি উপাত্তের মধ্যক — দুই দিক থেকে জোড়ায় জোড়ায় কাটা
<svg viewBox="0 0 418 144" width="418" class="anim">
<rect x="20" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="41.0" y="60" class="num b s1" text-anchor="middle">6</text>
<text x="41.0" y="26" class="bn small s1" text-anchor="middle">১ম</text>
<line x1="27" y1="66" x2="55" y2="42" pathLength="1" class="hl draw s2"/>
<rect x="62" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="83.0" y="60" class="num b s1" text-anchor="middle">7</text>
<text x="83.0" y="26" class="bn small s1" text-anchor="middle">২য়</text>
<line x1="69" y1="66" x2="97" y2="42" pathLength="1" class="hl draw s3"/>
<rect x="104" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="125.0" y="60" class="num b s1" text-anchor="middle">8</text>
<text x="125.0" y="26" class="bn small s1" text-anchor="middle">৩য়</text>
<line x1="111" y1="66" x2="139" y2="42" pathLength="1" class="hl draw s4"/>
<rect x="146" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="167.0" y="60" class="num b s1" text-anchor="middle">9</text>
<text x="167.0" y="26" class="bn small s1" text-anchor="middle">৪র্থ</text>
<line x1="153" y1="66" x2="181" y2="42" pathLength="1" class="hl draw s5"/>
<rect x="188" y="36" width="42" height="36" class="fillA sA s1"/>
<rect x="188" y="36" width="42" height="36" class="fillB sB thick s6"/>
<text x="209.0" y="60" class="num b s1" text-anchor="middle">10</text>
<text x="209.0" y="26" class="bn small s1" text-anchor="middle">৫ম</text>
<rect x="230" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="251.0" y="60" class="num b s1" text-anchor="middle">12</text>
<text x="251.0" y="26" class="bn small s1" text-anchor="middle">৬ষ্ঠ</text>
<line x1="237" y1="66" x2="265" y2="42" pathLength="1" class="hl draw s5"/>
<rect x="272" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="293.0" y="60" class="num b s1" text-anchor="middle">13</text>
<text x="293.0" y="26" class="bn small s1" text-anchor="middle">৭ম</text>
<line x1="279" y1="66" x2="307" y2="42" pathLength="1" class="hl draw s4"/>
<rect x="314" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="335.0" y="60" class="num b s1" text-anchor="middle">14</text>
<text x="335.0" y="26" class="bn small s1" text-anchor="middle">৮ম</text>
<line x1="321" y1="66" x2="349" y2="42" pathLength="1" class="hl draw s3"/>
<rect x="356" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="377.0" y="60" class="num b s1" text-anchor="middle">15</text>
<text x="377.0" y="26" class="bn small s1" text-anchor="middle">৯ম</text>
<line x1="363" y1="66" x2="391" y2="42" pathLength="1" class="hl draw s2"/>
<path d="M 24 82 v 7 H 184 v -7" class="aux s6"/>
<text x="104.0" y="107" class="bn tA s6" text-anchor="middle">বামে 4টি</text>
<path d="M 234 82 v 7 H 394 v -7" class="aux s6"/>
<text x="314.0" y="107" class="bn tA s6" text-anchor="middle">ডানে 4টি</text>
<line x1="209.0" y1="116" x2="209.0" y2="76" class="hl arrow s6"/>
<text x="209.0" y="132" class="bn b tB s6" text-anchor="middle">মধ্যক 10</text>
</svg>
:::

**প্রতিবার কি কাটতে হবে?** না, মাঝের পদ কততম তা হিসাব করা যায়। মাঝের সংখ্যাটি সরালে $9-1=8$টি থাকে, অর্থাৎ দুই পাশে $4$টি করে। বাঁ পাশের $4$টির ঠিক পরেরটিই মাঝের পদ, তাই সেটি ৫ম। আবার $\dfrac{9+1}{2}=5$; একই ফল।

::: formula বিজোড় সংখ্যক উপাত্তের মধ্যক
উপাত্তের সংখ্যা $n$ যদি **বিজোড়** হয়, তবে ক্রমানুসারে সাজানোর পর

$$\text{মধ্যক} = \frac{n+1}{2}\ \text{তম পদ}$$
:::

::: warn স্থান আর মান এক নয়
সূত্রের $(n+1)\div 2$ বলে দেয় মধ্যক **কততম** পদ, মধ্যকের মান বলে না। উপরের উপাত্তে $(9+1)\div 2=5$, কিন্তু মধ্যক $5$ নয়। মধ্যক হলো সাজানো তালিকার **৫ম পদ**, অর্থাৎ $10$। (পাঠ্যবইয়ের সাধারণ সূত্রটিতে "তম পদ" কথাটি ছাপা হয়নি; তুমি অবশ্যই লিখবে।)
:::

::: example বিজোড় সংখ্যক উপাত্ত
$10, 9, 12, 6, 15, 7, 8, 14, 13$ এর মধ্যক নির্ণয় করো।

::: sol
মানের ঊর্ধ্বক্রমে সাজিয়ে পাই, $6, 7, 8, 9, 10, 12, 13, 14, 15$

উপাত্তের সংখ্যা $n=9$, যা বিজোড়।

$$\begin{aligned}
\text{মধ্যক} &= \frac{9+1}{2}\ \text{তম পদ} \\
&= \text{৫ম পদ} \\
&= 10
\end{aligned}$$

**উত্তর:** $10$
:::
:::

#### উপাত্তের সংখ্যা জোড় হলে

এবার $6, 4, 7, 8, 5, 12, 10, 11, 14, 15$। এখানে $10$টি সংখ্যা। সাজিয়ে দুই মাথা থেকে কাটলে শেষে একটি নয়, **দুটি** সংখ্যা টিকে থাকে: $8$ ও $10$। দুটিই সমান দাবিদার, তাই তাদের গড় নিই।

::: fig চিত্র: $10$টি উপাত্তের মধ্যক — মাঝে দুটি পদ থাকে
<svg viewBox="0 0 460 144" width="460" class="anim">
<rect x="20" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="41.0" y="60" class="num b s1" text-anchor="middle">4</text>
<text x="41.0" y="26" class="bn small s1" text-anchor="middle">১ম</text>
<line x1="27" y1="66" x2="55" y2="42" pathLength="1" class="hl draw s2"/>
<rect x="62" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="83.0" y="60" class="num b s1" text-anchor="middle">5</text>
<text x="83.0" y="26" class="bn small s1" text-anchor="middle">২য়</text>
<line x1="69" y1="66" x2="97" y2="42" pathLength="1" class="hl draw s3"/>
<rect x="104" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="125.0" y="60" class="num b s1" text-anchor="middle">6</text>
<text x="125.0" y="26" class="bn small s1" text-anchor="middle">৩য়</text>
<line x1="111" y1="66" x2="139" y2="42" pathLength="1" class="hl draw s4"/>
<rect x="146" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="167.0" y="60" class="num b s1" text-anchor="middle">7</text>
<text x="167.0" y="26" class="bn small s1" text-anchor="middle">৪র্থ</text>
<line x1="153" y1="66" x2="181" y2="42" pathLength="1" class="hl draw s5"/>
<rect x="188" y="36" width="42" height="36" class="fillA sA s1"/>
<rect x="188" y="36" width="42" height="36" class="fillB sB thick s6"/>
<text x="209.0" y="60" class="num b s1" text-anchor="middle">8</text>
<text x="209.0" y="26" class="bn small s1" text-anchor="middle">৫ম</text>
<rect x="230" y="36" width="42" height="36" class="fillA sA s1"/>
<rect x="230" y="36" width="42" height="36" class="fillB sB thick s6"/>
<text x="251.0" y="60" class="num b s1" text-anchor="middle">10</text>
<text x="251.0" y="26" class="bn small s1" text-anchor="middle">৬ষ্ঠ</text>
<rect x="272" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="293.0" y="60" class="num b s1" text-anchor="middle">11</text>
<text x="293.0" y="26" class="bn small s1" text-anchor="middle">৭ম</text>
<line x1="279" y1="66" x2="307" y2="42" pathLength="1" class="hl draw s5"/>
<rect x="314" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="335.0" y="60" class="num b s1" text-anchor="middle">12</text>
<text x="335.0" y="26" class="bn small s1" text-anchor="middle">৮ম</text>
<line x1="321" y1="66" x2="349" y2="42" pathLength="1" class="hl draw s4"/>
<rect x="356" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="377.0" y="60" class="num b s1" text-anchor="middle">14</text>
<text x="377.0" y="26" class="bn small s1" text-anchor="middle">৯ম</text>
<line x1="363" y1="66" x2="391" y2="42" pathLength="1" class="hl draw s3"/>
<rect x="398" y="36" width="42" height="36" class="fillA sA s1"/>
<text x="419.0" y="60" class="num b s1" text-anchor="middle">15</text>
<text x="419.0" y="26" class="bn small s1" text-anchor="middle">১০ম</text>
<line x1="405" y1="66" x2="433" y2="42" pathLength="1" class="hl draw s2"/>
<path d="M 24 82 v 7 H 184 v -7" class="aux s6"/>
<text x="104.0" y="107" class="bn tA s6" text-anchor="middle">বামে 4টি</text>
<path d="M 276 82 v 7 H 436 v -7" class="aux s6"/>
<text x="356.0" y="107" class="bn tA s6" text-anchor="middle">ডানে 4টি</text>
<path d="M 209.0 77 L 230.0 116 L 251.0 77" class="hl s7"/>
<text x="230.0" y="134" class="bn b tB s7" text-anchor="middle">মধ্যক = 8 ও 10 এর গড় = 9</text>
</svg>
:::

::: formula জোড় সংখ্যক উপাত্তের মধ্যক
উপাত্তের সংখ্যা $n$ যদি **জোড়** হয়, তবে ক্রমানুসারে সাজানোর পর

$$\text{মধ্যক} = \frac{\text{মাঝের দুটি পদের যোগফল}}{2}$$

মাঝের পদ দুটি হলো $\dfrac{n}{2}$ তম পদ ও তার ঠিক পরের পদ।
:::

::: example জোড় সংখ্যক উপাত্ত
$6, 4, 7, 8, 5, 12, 10, 11, 14, 15$ এর মধ্যক নির্ণয় করো।

::: sol
মানের ঊর্ধ্বক্রমে সাজিয়ে পাই, $4, 5, 6, 7, 8, 10, 11, 12, 14, 15$

উপাত্তের সংখ্যা $n=10$, যা জোড়। $\dfrac{10}{2}=5$, তাই মাঝের পদ দুটি ৫ম ও ৬ষ্ঠ পদ, অর্থাৎ $8$ ও $10$।

$$\begin{aligned}
\text{মধ্যক} &= \frac{8+10}{2} \\
&= \frac{18}{2} \\
&= 9
\end{aligned}$$

**উত্তর:** $9$
:::
:::

$9$ সংখ্যাটি উপাত্তে নেই, তবু এটি তালিকাকে সমান দুই ভাগ করে: $5$টি সংখ্যা $9$ এর ছোট, $5$টি বড়।

::: steps মধ্যক বের করার ধাপ
1. **সাজাও:** উপাত্তগুলো ছোট থেকে বড় (বা বড় থেকে ছোট) লেখো।
2. **গোনো:** কয়টি উপাত্ত ($n$)? সাজানোর পর কোনোটি বাদ পড়ল কি না, এখানেই ধরা পড়বে।
3. **বিজোড় না জোড় দেখো:** বিজোড় হলে মাঝে একটি পদ, জোড় হলে মাঝে দুটি পদ।
4. **মধ্যক লেখো:** বিজোড় হলে $\dfrac{n+1}{2}$ তম পদ; জোড় হলে মাঝের দুই পদের গড়।
:::

::: warn
**না সাজিয়ে মাঝেরটি নেওয়া যাবে না।** $10, 9, 12, 6, 15, 7, 8, 14, 13$ তালিকায় মাঝখানে লেখা আছে $15$, অথচ সেটি সবচেয়ে বড় সংখ্যা! সাজালে তবেই আসল মধ্যক $10$ পাওয়া যায়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৪২)
১. $11$ জনের দল গঠন করে সদস্যদের বাংলায় প্রাপ্ত নম্বরের মধ্যক নির্ণয় করো।

২. $12$ জনের দল গঠন করে সদস্যদের উচ্চতা মেপে মধ্যক নির্ণয় করো।

::: sol
দুটিই দলীয় কাজ। নিচের উপাত্তগুলো **নমুনা**; তোমার দলের উপাত্ত দিয়ে একই ধাপে করবে।

**১.** নমুনা নম্বর: $72, 65, 80, 58, 91, 77, 69, 84, 62, 75, 88$

ঊর্ধ্বক্রমে সাজিয়ে পাই, $58, 62, 65, 69, 72, 75, 77, 80, 84, 88, 91$

এখানে $n=11$, বিজোড়।

$$\begin{aligned}
\text{মধ্যক} &= \frac{11+1}{2}\ \text{তম পদ} \\
&= \text{৬ষ্ঠ পদ} \\
&= 75
\end{aligned}$$

**উত্তর:** নমুনা উপাত্তে মধ্যক $75$

**২.** নমুনা উচ্চতা (সেমি): $140, 152, 138, 145, 149, 143, 136, 150, 147, 141, 155, 144$

ঊর্ধ্বক্রমে সাজিয়ে পাই, $136, 138, 140, 141, 143, 144, 145, 147, 149, 150, 152, 155$

এখানে $n=12$, জোড়। $\dfrac{12}{2}=6$, তাই মাঝের পদ দুটি ৬ষ্ঠ ও ৭ম পদ, অর্থাৎ $144$ ও $145$।

$$\begin{aligned}
\text{মধ্যক} &= \frac{144+145}{2} \\
&= \frac{289}{2} \\
&= 144.5
\end{aligned}$$

**উত্তর:** নমুনা উপাত্তে মধ্যক $144.5$ সেমি
:::
:::
