## ৪.৭ বীজগণিতীয় রাশির গ.সা.গু. এবং ল.সা.গু.

::: easy সংখ্যার গ.সা.গু. ও ল.সা.গু. থেকে শুরু
ধরো তোমার কাছে $১২$টি কলম ও $১৮$টি খাতা আছে। সবচেয়ে বেশি কতজন বন্ধুকে সমান ভাগে দুটোই দেওয়া যাবে? উত্তর $৬$ জন — এটাই $১২$ ও <span class="nb" style="white-space:nowrap">$১৮$-এর</span> **গ.সা.গু.** (যে সবচেয়ে বড় সংখ্যা দিয়ে দুটোই ভাগ যায়)।

আবার একটি ঘণ্টা $১২$ মিনিট পরপর আর আরেকটি $১৮$ মিনিট পরপর বাজে। একসাথে বাজার পর আবার কত মিনিট পরে একসাথে বাজবে? উত্তর $৩৬$ মিনিট — এটাই $১২$ ও <span class="nb" style="white-space:nowrap">$১৮$-এর</span> **ল.সা.গু.** (যে সবচেয়ে ছোট সংখ্যাকে দুটো দিয়েই ভাগ করা যায়)।

মৌলিক উৎপাদকে ভাঙলে ব্যাপারটা পরিষ্কার হয়:

$$১২ = ২^{২} \times ৩ \qquad ১৮ = ২ \times ৩^{২}$$

- গ.সা.গু. $= ২ \times ৩ = ৬$ — যে উৎপাদকগুলো **দুটোতেই আছে**, তাদের **সবচেয়ে ছোট ঘাত**।
- ল.সা.গু. $= ২^{২} \times ৩^{২} = ৩৬$ — **যত রকম উৎপাদক আছে** সবগুলোর **সবচেয়ে বড় ঘাত**।

বীজগণিতীয় রাশিতেও হুবহু একই নিয়ম। শুধু <span class="nb" style="white-space:nowrap">$২, ৩$-এর</span> মতো মৌলিক সংখ্যার পাশাপাশি <span class="nb" style="white-space:nowrap">$a$,</span> <span class="nb" style="white-space:nowrap">$b$,</span> <span class="nb" style="white-space:nowrap">$x$,</span> <span class="nb" style="white-space:nowrap">$(x+y)$,</span> $(x-২)$ — এ ধরনের রাশিগুলো উৎপাদকের কাজ করে।
:::

সপ্তম শ্রেণিতে তোমরা সাংখ্যিক সহগসহ অনূর্ধ্ব তিনটি বীজগণিতীয় রাশির গ.সা.গু. ও ল.সা.গু. শিখেছ। এখানে তা ঝালিয়ে নিয়ে এমন রাশির গ.সা.গু. ও ল.সা.গু. বের করব যেগুলোকে আগে উৎপাদকে ভাঙতে হয়।

::: def সাধারণ গুণনীয়ক
যে রাশি দুই বা তার বেশি রাশির প্রত্যেকটির গুণনীয়ক (উৎপাদক), তাকে ওই রাশিগুলোর **সাধারণ গুণনীয়ক** (Common factor) বলে।

- <span class="nb" style="white-space:nowrap">$x^{২}y$,</span> <span class="nb" style="white-space:nowrap">$xy$,</span> <span class="nb" style="white-space:nowrap">$xy^{২}$,</span> $৫x$ রাশিগুলোর প্রত্যেকটিতে $x$ আছে, তাই এদের সাধারণ গুণনীয়ক <span class="nb" style="white-space:nowrap">$x$।</span>
- <span class="nb" style="white-space:nowrap">$(a^{২} - b^{২}) = (a+b)(a-b)$,</span> $(a+b)^{২}$ এবং $(a^{৩} + b^{৩}) = (a+b)(a^{২} - ab + b^{২})$ — তিনটিতেই $(a+b)$ আছে, তাই এদের সাধারণ গুণনীয়ক <span class="nb" style="white-space:nowrap">$(a+b)$।</span>
:::

### ৪.৭.১ গরিষ্ঠ সাধারণ গুণনীয়ক (গ.সা.গু.)

::: def গ.সা.গু.
দুই বা তার বেশি রাশির মধ্যে যতগুলো মৌলিক সাধারণ গুণনীয়ক আছে, তাদের সবগুলোর গুণফলকে ওই রাশিগুলোর **গরিষ্ঠ সাধারণ গুণনীয়ক** (Highest Common Factor) বা সংক্ষেপে **গ.সা.গু.** (H.C.F.) বলে।
:::

সহজ কথায়, গ.সা.গু. হলো সেই সবচেয়ে "বড়" রাশি যা দিয়ে প্রদত্ত প্রতিটি রাশিকে নিঃশেষে ভাগ করা যায়।

- <span class="nb" style="white-space:nowrap">$a^{৩}b^{২}c^{৩}$,</span> $a^{৫}b^{৩}c^{৪}$ ও <span class="nb" style="white-space:nowrap">$a^{৪}b^{৩}c^{২}$-এর</span> গ.সা.গু. <span class="nb" style="white-space:nowrap">$a^{৩}b^{২}c^{২}$।</span> কারণ <span class="nb" style="white-space:nowrap">$a$-এর</span> ঘাতগুলোর <span class="nb" style="white-space:nowrap">($৩, ৫, ৪$)</span> মধ্যে সবচেয়ে ছোট <span class="nb" style="white-space:nowrap">$৩$;</span> <span class="nb" style="white-space:nowrap">$b$-এর</span> <span class="nb" style="white-space:nowrap">($২, ৩, ৩$)</span> মধ্যে <span class="nb" style="white-space:nowrap">$২$;</span> <span class="nb" style="white-space:nowrap">$c$-এর</span> <span class="nb" style="white-space:nowrap">($৩, ৪, ২$)</span> মধ্যে <span class="nb" style="white-space:nowrap">$২$।</span>
- <span class="nb" style="white-space:nowrap">$(x+y)^{২}$,</span> $(x+y)^{৩}$ ও <span class="nb" style="white-space:nowrap">$(x^{২} - y^{২}) = (x+y)(x-y)$-এর</span> গ.সা.গু. <span class="nb" style="white-space:nowrap">$(x+y)$।</span> কারণ $(x+y)$ তিনটিতেই আছে এবং এর সবচেয়ে ছোট ঘাত <span class="nb" style="white-space:nowrap">$১$;</span> আর $(x-y)$ শুধু একটিতে আছে, তাই সাধারণ নয়।

::: rule গ.সা.গু. নির্ণয়ের নিয়ম
- **ধাপ ১:** সাংখ্যিক সহগগুলোর গ.সা.গু. পাটিগণিতের নিয়মে বের করো।
- **ধাপ ২:** প্রতিটি রাশিকে উৎপাদকে বিশ্লেষণ করো (যতদূর ভাঙা যায়)।
- **ধাপ ৩:** যে উৎপাদকগুলো **সব রাশিতে** আছে সেগুলো বেছে নাও; প্রতিটির **সবচেয়ে ছোট ঘাত** নাও।
- **ধাপ ৪:** ধাপ ১-এর সংখ্যা ও ধাপ ৩-এর উৎপাদকগুলো গুণ করো — এটাই গ.সা.গু.।

কোনো উৎপাদক একটি রাশিতেও অনুপস্থিত থাকলে সেটি গ.সা.গু.-তে আসবে না। কোনো সাধারণ উৎপাদকই না থাকলে গ.সা.গু. <span class="nb" style="white-space:nowrap">$= ১$।</span>
:::

::: example উদাহরণ ১
<span class="nb" style="white-space:nowrap">$৯a^{৩}b^{২}c^{২}$,</span> $১২a^{২}bc$ ও $১৫ab^{৩}c^{৩}$ এর গ.সা.গু. নির্ণয় করো।

::: sol
সংখ্যা ও প্রতিটি অক্ষর আলাদা করে দেখি।

| উৎপাদক | ১ম রাশিতে | ২য় রাশিতে | ৩য় রাশিতে | গ.সা.গু.-তে (সবচেয়ে ছোট) |
|---|---|---|---|---|
| সংখ্যা | $৯$ | $১২$ | $১৫$ | $৩$ |
| $a$ | $a^{৩}$ | $a^{২}$ | $a$ | $a$ |
| $b$ | $b^{২}$ | $b$ | $b^{৩}$ | $b$ |
| $c$ | $c^{২}$ | $c$ | $c^{৩}$ | $c$ |

<span class="nb" style="white-space:nowrap">$৯ = ৩ \times ৩$,</span> <span class="nb" style="white-space:nowrap">$১২ = ২ \times ২ \times ৩$,</span> <span class="nb" style="white-space:nowrap">$১৫ = ৩ \times ৫$;</span> তাই <span class="nb" style="white-space:nowrap">$৯, ১২, ১৫$-এর</span> গ.সা.গু. <span class="nb" style="white-space:nowrap">$৩$।</span>

$\therefore$ নির্ণেয় গ.সা.গু. $= ৩ \times a \times b \times c = ৩abc$

**উত্তর:** $৩abc$
:::
:::

::: example উদাহরণ ২
<span class="nb" style="white-space:nowrap">$x^{৩} - ২x^{২}$,</span> $x^{২} - ৪$ ও $xy - ২y$ এর গ.সা.গু. নির্ণয় করো।

::: sol
রাশিগুলো যোগ-বিয়োগ আকারে আছে, তাই আগে প্রতিটিকে উৎপাদকে ভাঙি।

$$\begin{aligned}
\text{প্রথম রাশি} &= x^{৩} - ২x^{২} = x^{২}(x-২) \\
\text{দ্বিতীয় রাশি} &= x^{২} - ৪ = x^{২} - ২^{২} = (x+২)(x-২) \\
\text{তৃতীয় রাশি} &= xy - ২y = y(x-২)
\end{aligned}$$

তিনটি রাশিতেই আছে শুধু <span class="nb" style="white-space:nowrap">$(x-২)$,</span> এবং সব জায়গায় এর ঘাত <span class="nb" style="white-space:nowrap">$১$।</span> <span class="nb" style="white-space:nowrap">$x^{২}$,</span> $(x+২)$ ও $y$ — প্রতিটি মাত্র একটি করে রাশিতে আছে, তাই এরা সাধারণ নয়।

**উত্তর:** গ.সা.গু. $= (x-২)$
:::
:::

::: example উদাহরণ ৩
<span class="nb" style="white-space:nowrap">$x^{২}y(x^{৩} - y^{৩})$,</span> $x^{২}y^{২}(x^{৪} + x^{২}y^{২} + y^{৪})$ ও $(x^{৩}y^{২} + x^{২}y^{৩} + xy^{৪})$ এর গ.সা.গু. নির্ণয় করো।

::: sol
**প্রথম রাশি:** <span class="nb" style="white-space:nowrap">$x^{৩} - y^{৩}$-এ</span> ঘনের বিয়োগফলের সূত্র লাগাই।

$$x^{২}y(x^{৩} - y^{৩}) = x^{২}y(x-y)(x^{২} + xy + y^{২})$$

**দ্বিতীয় রাশি:** <span class="nb" style="white-space:nowrap">$x^{৪} + x^{২}y^{২} + y^{৪}$-এ</span> মাঝের পদ $২x^{২}y^{২}$ হলে এটি $(x^{২}+y^{২})^{২}$ হতো। তাই <span class="nb" style="white-space:nowrap">$x^{২}y^{২}$-কে</span> $২x^{২}y^{২} - x^{২}y^{২}$ লিখি; তখন দুই বর্গের অন্তর পাওয়া যায়।

$$\begin{aligned}
x^{৪} + x^{২}y^{২} + y^{৪} &= (x^{২})^{২} + ২x^{২}y^{২} + (y^{২})^{২} - x^{২}y^{২} \\
&= (x^{২} + y^{২})^{২} - (xy)^{২} \\
&= (x^{২} + y^{২} + xy)(x^{২} + y^{২} - xy) \\
&= (x^{২} + xy + y^{২})(x^{২} - xy + y^{২})
\end{aligned}$$

সুতরাং দ্বিতীয় রাশি $= x^{২}y^{২}(x^{২} + xy + y^{২})(x^{২} - xy + y^{২})$

**তৃতীয় রাশি:** তিন পদেই $xy^{২}$ সাধারণ।

$$x^{৩}y^{২} + x^{২}y^{৩} + xy^{৪} = xy^{২}(x^{২} + xy + y^{২})$$

এবার সাধারণ উৎপাদকগুলো মিলাই:

| উৎপাদক | ১ম রাশিতে | ২য় রাশিতে | ৩য় রাশিতে | সবচেয়ে ছোট |
|---|---|---|---|---|
| $x$ | $x^{২}$ | $x^{২}$ | $x$ | $x$ |
| $y$ | $y$ | $y^{২}$ | $y^{২}$ | $y$ |
| $(x^{২}+xy+y^{২})$ | আছে | আছে | আছে | $(x^{২}+xy+y^{২})$ |

$(x-y)$ শুধু প্রথম রাশিতে আর $(x^{২} - xy + y^{২})$ শুধু দ্বিতীয় রাশিতে আছে; এরা সাধারণ নয়, তাই বাদ।

**উত্তর:** গ.সা.গু. $= xy(x^{২} + xy + y^{২})$
:::
:::

::: tip $x^{৪} + x^{২}y^{২} + y^{৪}$ মনে রাখো
$$x^{৪} + x^{২}y^{২} + y^{৪} = (x^{২} + xy + y^{২})(x^{২} - xy + y^{২})$$

গ.সা.গু. ও ল.সা.গু.-র অঙ্কে এটি প্রায়ই লাগে। একই কৌশলে <span class="nb" style="white-space:nowrap">$a^{৪} + a^{২} + ১ = (a^{২} + a + ১)(a^{২} - a + ১)$।</span>
:::

::: work কাজ (পৃষ্ঠা ৭০)
গ.সা.গু. নির্ণয় করো:

১। <span class="nb" style="white-space:nowrap">$১৫a^{৩}b^{২}c^{৪}$,</span> $২৫a^{২}b^{৪}c^{৩}$ এবং $২০a^{৪}b^{৩}c^{২}$

২। <span class="nb" style="white-space:nowrap">$(x+২)^{২}$,</span> $(x^{২} + ২x)$ এবং $(x^{২} + ৫x + ৬)$

৩। <span class="nb" style="white-space:nowrap">$৬a^{২} + ৩ab$,</span> $২a^{৩} + ৫a^{২} - ১২a$ এবং $a^{৪} - ৮a$

::: sol ১-এর সমাধান
<span class="nb" style="white-space:nowrap">$১৫ = ৩ \times ৫$,</span> <span class="nb" style="white-space:nowrap">$২৫ = ৫ \times ৫$,</span> <span class="nb" style="white-space:nowrap">$২০ = ২ \times ২ \times ৫$;</span> তাই <span class="nb" style="white-space:nowrap">$১৫, ২৫, ২০$-এর</span> গ.সা.গু. <span class="nb" style="white-space:nowrap">$৫$।</span>

<span class="nb" style="white-space:nowrap">$a^{৩}, a^{২}, a^{৪}$-এর</span> মধ্যে সবচেয়ে ছোট ঘাত <span class="nb" style="white-space:nowrap">$a^{২}$;</span> <span class="nb" style="white-space:nowrap">$b^{২}, b^{৪}, b^{৩}$-এর</span> মধ্যে <span class="nb" style="white-space:nowrap">$b^{২}$;</span> <span class="nb" style="white-space:nowrap">$c^{৪}, c^{৩}, c^{২}$-এর</span> মধ্যে <span class="nb" style="white-space:nowrap">$c^{২}$।</span>

**উত্তর:** গ.সা.গু. $= ৫a^{২}b^{২}c^{২}$
:::

::: sol ২-এর সমাধান
$$\begin{aligned}
\text{প্রথম রাশি} &= (x+২)^{২} = (x+২)(x+২) \\
\text{দ্বিতীয় রাশি} &= x^{২} + ২x = x(x+২) \\
\text{তৃতীয় রাশি} &= x^{২} + ৫x + ৬ = x^{২} + ২x + ৩x + ৬ = (x+২)(x+৩)
\end{aligned}$$

তিনটিতেই $(x+২)$ আছে; সবচেয়ে ছোট ঘাত <span class="nb" style="white-space:nowrap">$১$।</span>

**উত্তর:** গ.সা.গু. $= (x+২)$
:::

::: sol ৩-এর সমাধান
প্রথম রাশি: $৬a^{২} + ৩ab = ৩a(২a + b)$

দ্বিতীয় রাশি: আগে $a$ সাধারণ নিই, তারপর <span class="nb" style="white-space:nowrap">$২a^{২} + ৫a - ১২$-এ</span> মধ্যপদ বিভাজন <span class="nb" style="white-space:nowrap">($২ \times (-১২) = -২৪$;</span> <span class="nb" style="white-space:nowrap">$৮ + (-৩) = ৫$)।</span>

$$\begin{aligned}
২a^{৩} + ৫a^{২} - ১২a &= a(২a^{২} + ৫a - ১২) \\
&= a(২a^{২} + ৮a - ৩a - ১২) \\
&= a\{২a(a+৪) - ৩(a+৪)\} \\
&= a(a+৪)(২a-৩)
\end{aligned}$$

তৃতীয় রাশি: $a$ সাধারণ নিলে ভেতরে <span class="nb" style="white-space:nowrap">$a^{৩} - ৮ = a^{৩} - ২^{৩}$।</span>

$$a^{৪} - ৮a = a(a^{৩} - ৮) = a(a-২)(a^{২} + ২a + ৪)$$

সাংখ্যিক সহগ <span class="nb" style="white-space:nowrap">$৩, ১, ১$-এর</span> গ.সা.গু. <span class="nb" style="white-space:nowrap">$১$।</span> তিনটি রাশিতেই সাধারণ উৎপাদক শুধু <span class="nb" style="white-space:nowrap">$a$।</span>

**উত্তর:** গ.সা.গু. $= a$
:::
:::

### ৪.৭.২ লঘিষ্ঠ সাধারণ গুণিতক (ল.সা.গু.)

::: def সাধারণ গুণিতক
কোনো একটি রাশি অপর দুই বা তার বেশি রাশি দিয়ে নিঃশেষে বিভাজ্য হলে, ভাজ্যকে ওই ভাজকগুলোর **সাধারণ গুণিতক** (Common Multiple) বলে।

- $a^{২}b^{২}c$ রাশিটিকে <span class="nb" style="white-space:nowrap">$a$,</span> <span class="nb" style="white-space:nowrap">$b$,</span> <span class="nb" style="white-space:nowrap">$c$,</span> <span class="nb" style="white-space:nowrap">$ab$,</span> <span class="nb" style="white-space:nowrap">$bc$,</span> <span class="nb" style="white-space:nowrap">$ca$,</span> <span class="nb" style="white-space:nowrap">$a^{২}b$,</span> <span class="nb" style="white-space:nowrap">$ab^{২}$,</span> <span class="nb" style="white-space:nowrap">$a^{২}c$,</span> $b^{২}c$ — প্রতিটি দিয়ে ভাগ করা যায়। তাই $a^{২}b^{২}c$ এদের সবার সাধারণ গুণিতক।
- $(a+b)^{২}(a-b)$ রাশিটি <span class="nb" style="white-space:nowrap">$(a+b)$,</span> $(a+b)^{২}$ ও $(a^{২} - b^{২})$ — তিনটিরই সাধারণ গুণিতক।
:::

::: def ল.সা.গু.
দুই বা তার বেশি রাশির সম্ভাব্য সকল উৎপাদকের সর্বোচ্চ ঘাতের গুণফলকে রাশিগুলোর **লঘিষ্ঠ সাধারণ গুণিতক** (Least Common Multiple) বা সংক্ষেপে **ল.সা.গু.** (L.C.M.) বলে।
:::

সহজ কথায়, ল.সা.গু. হলো সেই সবচেয়ে "ছোট" রাশি যাকে প্রদত্ত প্রতিটি রাশি দিয়ে নিঃশেষে ভাগ করা যায়।

- <span class="nb" style="white-space:nowrap">$x^{২}yz$,</span> $xy^{২}$ ও <span class="nb" style="white-space:nowrap">$xyz$-এর</span> ল.সা.গু. <span class="nb" style="white-space:nowrap">$x^{২}y^{২}z$।</span> কারণ <span class="nb" style="white-space:nowrap">$x$-এর</span> সবচেয়ে বড় ঘাত <span class="nb" style="white-space:nowrap">$২$,</span> <span class="nb" style="white-space:nowrap">$y$-এর</span> <span class="nb" style="white-space:nowrap">$২$,</span> <span class="nb" style="white-space:nowrap">$z$-এর</span> <span class="nb" style="white-space:nowrap">$১$।</span>
- <span class="nb" style="white-space:nowrap">$(x+y)$,</span> $(x+y)^{২}$ ও <span class="nb" style="white-space:nowrap">$(x^{২} - y^{২}) = (x+y)(x-y)$-এর</span> ল.সা.গু. <span class="nb" style="white-space:nowrap">$(x+y)^{২}(x-y)$।</span>

::: rule ল.সা.গু. নির্ণয়ের নিয়ম
- **ধাপ ১:** সাংখ্যিক সহগগুলোর ল.সা.গু. পাটিগণিতের নিয়মে বের করো।
- **ধাপ ২:** প্রতিটি রাশিকে উৎপাদকে বিশ্লেষণ করো।
- **ধাপ ৩:** রাশিগুলোতে **যত রকম** উৎপাদক আছে সবগুলো নাও (একটি রাশিতে থাকলেও নিতে হবে); প্রতিটির **সবচেয়ে বড় ঘাত** নাও।
- **ধাপ ৪:** ধাপ ১-এর সংখ্যা ও ধাপ ৩-এর উৎপাদকগুলো গুণ করো — এটাই ল.সা.গু.।
:::

::: example উদাহরণ ৪
<span class="nb" style="white-space:nowrap">$৪a^{২}bc$,</span> $৮ab^{২}c$ ও $৬a^{২}b^{২}c$ এর ল.সা.গু. নির্ণয় করো।

::: sol
| উৎপাদক | ১ম রাশিতে | ২য় রাশিতে | ৩য় রাশিতে | ল.সা.গু.-তে (সবচেয়ে বড়) |
|---|---|---|---|---|
| সংখ্যা | $৪$ | $৮$ | $৬$ | $২৪$ |
| $a$ | $a^{২}$ | $a$ | $a^{২}$ | $a^{২}$ |
| $b$ | $b$ | $b^{২}$ | $b^{২}$ | $b^{২}$ |
| $c$ | $c$ | $c$ | $c$ | $c$ |

<span class="nb" style="white-space:nowrap">$৪ = ২^{২}$,</span> <span class="nb" style="white-space:nowrap">$৮ = ২^{৩}$,</span> <span class="nb" style="white-space:nowrap">$৬ = ২ \times ৩$;</span> তাই <span class="nb" style="white-space:nowrap">$৪, ৮, ৬$-এর</span> ল.সা.গু. <span class="nb" style="white-space:nowrap">$= ২^{৩} \times ৩ = ২৪$।</span>

**উত্তর:** ল.সা.গু. $= ২৪a^{২}b^{২}c$
:::
:::

::: example উদাহরণ ৫
<span class="nb" style="white-space:nowrap">$x^{৩} + x^{২}y$,</span> <span class="nb" style="white-space:nowrap">$x^{২}y + xy^{২}$,</span> $x^{৩} + y^{৩}$ এবং $(x+y)^{৩}$ এর ল.সা.গু. নির্ণয় করো।

::: sol
প্রতিটি রাশিকে উৎপাদকে ভাঙি।

$$\begin{aligned}
\text{প্রথম রাশি} &= x^{৩} + x^{২}y = x^{২}(x+y) \\
\text{দ্বিতীয় রাশি} &= x^{২}y + xy^{২} = xy(x+y) \\
\text{তৃতীয় রাশি} &= x^{৩} + y^{৩} = (x+y)(x^{২} - xy + y^{২}) \\
\text{চতুর্থ রাশি} &= (x+y)^{৩} = (x+y)(x+y)(x+y)
\end{aligned}$$

যত রকম উৎপাদক আছে তাদের সবচেয়ে বড় ঘাত: <span class="nb" style="white-space:nowrap">$x$-এর</span> $x^{২}$ (প্রথম রাশিতে), <span class="nb" style="white-space:nowrap">$y$-এর</span> <span class="nb" style="white-space:nowrap">$y$,</span> <span class="nb" style="white-space:nowrap">$(x+y)$-এর</span> $(x+y)^{৩}$ (চতুর্থ রাশিতে), আর <span class="nb" style="white-space:nowrap">$(x^{২} - xy + y^{২})$।</span>

$$\text{ল.সা.গু.} = x^{২}y(x+y)^{৩}(x^{২} - xy + y^{২})$$

একটি <span class="nb" style="white-space:nowrap">$(x+y)$-কে</span> <span class="nb" style="white-space:nowrap">$(x^{২} - xy + y^{২})$-এর</span> সাথে গুণ করে $x^{৩} + y^{৩}$ লিখলে উত্তরটি এভাবেও লেখা যায়: <span class="nb" style="white-space:nowrap">$x^{২}y(x+y)^{২}(x^{৩} + y^{৩})$।</span>

**উত্তর:** $x^{২}y(x+y)^{৩}(x^{২} - xy + y^{২})$ বা $x^{২}y(x+y)^{২}(x^{৩} + y^{৩})$
:::
:::

::: example উদাহরণ ৬
<span class="nb" style="white-space:nowrap">$৪(x^{২} + ax)^{২}$,</span> $৬(x^{৩} - a^{২}x)$ ও $১৪x^{৩}(x^{৩} - a^{৩})$ এর ল.সা.গু. নির্ণয় করো।

::: sol
**প্রথম রাশি:** <span class="nb" style="white-space:nowrap">$x^{২} + ax = x(x+a)$,</span> তাই এর বর্গ <span class="nb" style="white-space:nowrap">$x^{২}(x+a)^{২}$।</span>

$$৪(x^{২} + ax)^{২} = ৪\{x(x+a)\}^{২} = ২ \times ২ \times x^{২}(x+a)^{২}$$

**দ্বিতীয় রাশি:** $x$ সাধারণ নিয়ে দুই বর্গের অন্তর।

$$৬(x^{৩} - a^{২}x) = ৬x(x^{২} - a^{২}) = ২ \times ৩ \times x(x+a)(x-a)$$

**তৃতীয় রাশি:** ঘনের বিয়োগফলের সূত্র।

$$১৪x^{৩}(x^{৩} - a^{৩}) = ২ \times ৭ \times x^{৩}(x-a)(x^{২} + ax + a^{২})$$

সবচেয়ে বড় ঘাতগুলো নিই: সংখ্যার জন্য <span class="nb" style="white-space:nowrap">$২^{২} \times ৩ \times ৭ = ৮৪$;</span> <span class="nb" style="white-space:nowrap">$x$-এর</span> <span class="nb" style="white-space:nowrap">$x^{৩}$;</span> <span class="nb" style="white-space:nowrap">$(x+a)$-এর</span> <span class="nb" style="white-space:nowrap">$(x+a)^{২}$;</span> <span class="nb" style="white-space:nowrap">$(x-a)$;</span> <span class="nb" style="white-space:nowrap">$(x^{২} + ax + a^{২})$।</span>

$$\begin{aligned}
\text{ল.সা.গু.} &= ২ \times ২ \times ৩ \times ৭ \times x^{৩}(x+a)^{২}(x-a)(x^{২} + ax + a^{২}) \\
&= ৮৪x^{৩}(x+a)^{২}(x^{৩} - a^{৩})
\end{aligned}$$

শেষ ধাপে $(x-a)(x^{২} + ax + a^{২}) = x^{৩} - a^{৩}$ লেখা হয়েছে।

**উত্তর:** $৮৪x^{৩}(x+a)^{২}(x^{৩} - a^{৩})$
:::
:::

::: work কাজ (পৃষ্ঠা ৭১)
ল.সা.গু. নির্ণয় করো:

১। <span class="nb" style="white-space:nowrap">$৫x^{৩}y$,</span> <span class="nb" style="white-space:nowrap">$১০x^{২}y$,</span> $২০x^{৪}y^{২}$

২। <span class="nb" style="white-space:nowrap">$x^{২} - y^{২}$,</span> <span class="nb" style="white-space:nowrap">$২(x+y)$,</span> $২x^{২}y + ২xy^{২}$

৩। <span class="nb" style="white-space:nowrap">$a^{৩} - ১$,</span> <span class="nb" style="white-space:nowrap">$a^{৩} + ১$,</span> $a^{৪} + a^{২} + ১$

::: sol ১-এর সমাধান
<span class="nb" style="white-space:nowrap">$৫, ১০, ২০$-এর</span> ল.সা.গু. <span class="nb" style="white-space:nowrap">$২০$।</span> <span class="nb" style="white-space:nowrap">$x^{৩}, x^{২}, x^{৪}$-এর</span> মধ্যে সবচেয়ে বড় ঘাত <span class="nb" style="white-space:nowrap">$x^{৪}$;</span> <span class="nb" style="white-space:nowrap">$y, y, y^{২}$-এর</span> মধ্যে <span class="nb" style="white-space:nowrap">$y^{২}$।</span>

**উত্তর:** ল.সা.গু. $= ২০x^{৪}y^{২}$
:::

::: sol ২-এর সমাধান
$$\begin{aligned}
\text{প্রথম রাশি} &= x^{২} - y^{২} = (x+y)(x-y) \\
\text{দ্বিতীয় রাশি} &= ২(x+y) \\
\text{তৃতীয় রাশি} &= ২x^{২}y + ২xy^{২} = ২xy(x+y)
\end{aligned}$$

সাংখ্যিক সহগ <span class="nb" style="white-space:nowrap">$১, ২, ২$-এর</span> ল.সা.গু. <span class="nb" style="white-space:nowrap">$২$।</span> উৎপাদকগুলো: <span class="nb" style="white-space:nowrap">$x$,</span> <span class="nb" style="white-space:nowrap">$y$,</span> <span class="nb" style="white-space:nowrap">$(x+y)$,</span> $(x-y)$ — প্রতিটির সবচেয়ে বড় ঘাত <span class="nb" style="white-space:nowrap">$১$।</span>

**উত্তর:** ল.সা.গু. $= ২xy(x+y)(x-y)$
:::

::: sol ৩-এর সমাধান
$$\begin{aligned}
\text{প্রথম রাশি} &= a^{৩} - ১ = (a-১)(a^{২} + a + ১) \\
\text{দ্বিতীয় রাশি} &= a^{৩} + ১ = (a+১)(a^{২} - a + ১)
\end{aligned}$$

তৃতীয় রাশিতে <span class="nb" style="white-space:nowrap">$a^{২}$-কে</span> $২a^{২} - a^{২}$ লিখে দুই বর্গের অন্তর বানাই:

$$\begin{aligned}
a^{৪} + a^{২} + ১ &= (a^{২})^{২} + ২a^{২} + ১ - a^{২} \\
&= (a^{২} + ১)^{২} - a^{২} \\
&= (a^{২} + ১ + a)(a^{২} + ১ - a) \\
&= (a^{২} + a + ১)(a^{২} - a + ১)
\end{aligned}$$

যত রকম উৎপাদক আছে: <span class="nb" style="white-space:nowrap">$(a-১)$,</span> <span class="nb" style="white-space:nowrap">$(a+১)$,</span> <span class="nb" style="white-space:nowrap">$(a^{২} + a + ১)$,</span> $(a^{২} - a + ১)$ — প্রতিটির সবচেয়ে বড় ঘাত <span class="nb" style="white-space:nowrap">$১$।</span>

$$\begin{aligned}
\text{ল.সা.গু.} &= (a-১)(a^{২} + a + ১)(a+১)(a^{২} - a + ১) \\
&= (a^{৩} - ১)(a^{৩} + ১) \\
&= a^{৬} - ১
\end{aligned}$$

**উত্তর:** ল.সা.গু. $= (a+১)(a-১)(a^{২} + a + ১)(a^{২} - a + ১)$ বা $(a^{৩} - ১)(a^{৩} + ১)$
:::
:::

### গ.সা.গু. ও ল.সা.গু. পাশাপাশি

| | গ.সা.গু. | ল.সা.গু. |
|---|---|---|
| সাংখ্যিক সহগ | সহগগুলোর গ.সা.গু. | সহগগুলোর ল.সা.গু. |
| কোন উৎপাদক নেব | যেগুলো **সব** রাশিতে আছে | **যেকোনো** রাশিতে থাকলেই |
| কোন ঘাত নেব | সবচেয়ে **ছোট** | সবচেয়ে **বড়** |
| ফলাফল | প্রতিটি রাশিকে ভাগ করে | প্রতিটি রাশি দিয়ে ভাগ যায় |

**একই তিনটি রাশি দিয়ে দুটোই:** <span class="nb" style="white-space:nowrap">$x^{২} - ৪ = (x+২)(x-২)$,</span> $x^{২} + ৪x + ৪ = (x+২)^{২}$ ও <span class="nb" style="white-space:nowrap">$x^{২} + ২x = x(x+২)$।</span>

- গ.সা.গু.: তিনটিতেই আছে শুধু <span class="nb" style="white-space:nowrap">$(x+২)$,</span> সবচেয়ে ছোট ঘাত <span class="nb" style="white-space:nowrap">$১$।</span> তাই গ.সা.গু. <span class="nb" style="white-space:nowrap">$= (x+২)$।</span>
- ল.সা.গু.: যত রকম উৎপাদক — <span class="nb" style="white-space:nowrap">$x$,</span> <span class="nb" style="white-space:nowrap">$(x+২)$,</span> <span class="nb" style="white-space:nowrap">$(x-২)$;</span> <span class="nb" style="white-space:nowrap">$(x+২)$-এর</span> সবচেয়ে বড় ঘাত <span class="nb" style="white-space:nowrap">$২$।</span> তাই <span class="nb" style="white-space:nowrap">ল.সা.গু. $= x(x+২)^{২}(x-২)$।</span>

::: warn যে ভুলগুলো বেশি হয়
- রাশিকে উৎপাদকে না ভেঙেই গ.সা.গু. বা ল.সা.গু. লিখে ফেলা। $x^{২} - ৯$ ও $x^{২} - ৩x$ দেখে মনে হয় কিছুই সাধারণ নেই, অথচ ভাঙলে দুটিতেই $(x-৩)$ পাওয়া যায়।
- গ.সা.গু.-তে বড় ঘাত আর ল.সা.গু.-তে ছোট ঘাত নিয়ে ফেলা। মনে রাখো: **গ**.সা.গু. → সবার মধ্যে যা আছে তার ছোটটি; **ল**.সা.গু. → যা যা আছে সবার বড়টি।
- অর্ধেক ভেঙে থেমে যাওয়া। <span class="nb" style="white-space:nowrap">$x^{৩} - ৮$-কে</span> $(x-২)(x^{২} + ২x + ৪)$ পর্যন্ত না ভাঙলে $(x-২)$ যে সাধারণ তা ধরা পড়ে না।
- সাংখ্যিক সহগ ভুলে যাওয়া। $১৮(x+y)^{৩}$ ও <span class="nb" style="white-space:nowrap">$২৪(x+y)^{২}$-এর</span> গ.সা.গু. $(x+y)^{২}$ নয়, <span class="nb" style="white-space:nowrap">$৬(x+y)^{২}$।</span>
:::

::: tip যাচাইয়ের দুটি উপায়
- গ.সা.গু. দিয়ে প্রতিটি রাশিকে ভাগ করে দেখো — নিঃশেষে ভাগ গেলে ঠিক আছে। ল.সা.গু.-কে প্রতিটি রাশি দিয়ে ভাগ করে দেখো — নিঃশেষে ভাগ গেলে ঠিক আছে।
- **দুটি** রাশির বেলায়: রাশি দুটির গুণফল $=$ গ.সা.গু. $\times$ ল.সা.গু.। যেমন <span class="nb" style="white-space:nowrap">$১২ \times ১৮ = ২১৬ = ৬ \times ৩৬$।</span> (তিনটি রাশির বেলায় এই নিয়ম খাটে না।)
:::
