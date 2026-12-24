::: q ১৭
এমন দুটি ক্ষুদ্রতম ক্রমিক সংখ্যা নির্ণয় করো যাদের বর্গের অন্তর একটি পূর্ণ বর্গসংখ্যা।
:::
::: sol
ক্রমিক সংখ্যা মানে পরপর দুটি সংখ্যা, যেমন $1$ ও $2$। এখানে সংখ্যা বলতে স্বাভাবিক সংখ্যা ধরছি, তাই $0$ বাদ। $1$ থেকে শুরু করে একে একে পরীক্ষা করি।

| ক্রমিক সংখ্যা | বর্গের অন্তর | পূর্ণবর্গ কি? |
|---|---|---|
| $1, 2$ | $2^2-1^2=4-1=3$ | না |
| $2, 3$ | $3^2-2^2=9-4=5$ | না |
| $3, 4$ | $4^2-3^2=16-9=7$ | না |
| $4, 5$ | $5^2-4^2=25-16=9=3^2$ | **হ্যাঁ** |

$4, 5$ এর আগের কোনো জোড়ায় অন্তরটি পূর্ণবর্গ হয়নি। তাই $4$ ও $5$-ই ক্ষুদ্রতম।

::: fig চিত্র: $4^2=16$টি নীল ফোঁটার গায়ে কমলা $9$টি ফোঁটা বসালে $5^2=25$ হয়
<svg viewBox="0 0 330 160" width="320" class="anim">
<circle cx="30" cy="25" r="8.6" class="fillA sA s1"/>
<circle cx="57" cy="25" r="8.6" class="fillA sA s1"/>
<circle cx="84" cy="25" r="8.6" class="fillA sA s1"/>
<circle cx="111" cy="25" r="8.6" class="fillA sA s1"/>
<circle cx="138" cy="25" r="8.6" class="fillB sB s2"/>
<circle cx="30" cy="52" r="8.6" class="fillA sA s1"/>
<circle cx="57" cy="52" r="8.6" class="fillA sA s1"/>
<circle cx="84" cy="52" r="8.6" class="fillA sA s1"/>
<circle cx="111" cy="52" r="8.6" class="fillA sA s1"/>
<circle cx="138" cy="52" r="8.6" class="fillB sB s2"/>
<circle cx="30" cy="79" r="8.6" class="fillA sA s1"/>
<circle cx="57" cy="79" r="8.6" class="fillA sA s1"/>
<circle cx="84" cy="79" r="8.6" class="fillA sA s1"/>
<circle cx="111" cy="79" r="8.6" class="fillA sA s1"/>
<circle cx="138" cy="79" r="8.6" class="fillB sB s2"/>
<circle cx="30" cy="106" r="8.6" class="fillA sA s1"/>
<circle cx="57" cy="106" r="8.6" class="fillA sA s1"/>
<circle cx="84" cy="106" r="8.6" class="fillA sA s1"/>
<circle cx="111" cy="106" r="8.6" class="fillA sA s1"/>
<circle cx="138" cy="106" r="8.6" class="fillB sB s2"/>
<circle cx="30" cy="133" r="8.6" class="fillB sB s2"/>
<circle cx="57" cy="133" r="8.6" class="fillB sB s2"/>
<circle cx="84" cy="133" r="8.6" class="fillB sB s2"/>
<circle cx="111" cy="133" r="8.6" class="fillB sB s2"/>
<circle cx="138" cy="133" r="8.6" class="fillB sB s2"/>
<text x="172" y="50" class="num tA s1">4 × 4 = 16</text>
<text x="172" y="84" class="num tB s2">4 + 5 = 9 = 3 × 3</text>
<text x="172" y="118" class="num b s3">16 + 9 = 25 = 5 × 5</text>
</svg>
:::

**উত্তর:** $4$ ও $5$
:::

::: tip
অন্তরগুলো দেখো: $3=1+2$, $5=2+3$, $7=3+4$, $9=4+5$। অর্থাৎ পরপর দুটি সংখ্যার বর্গের অন্তর সংখ্যা দুটির **যোগফলের** সমান। তাই যোগফল কখন পূর্ণবর্গ হয়, শুধু তা দেখলেই চলে।
:::

::: q ১৮
একটি সৈন্যদলকে $6, 7, 8$ সারিতে সাজানো যায়, কিন্তু বর্গাকারে সাজানো যায় না।

(ক) $8$ এর গুণনীয়কগুলো বের করো।

(খ) সৈন্য সংখ্যাকে কোন ক্ষুদ্রতম সংখ্যা দ্বারা গুণ করলে বর্গাকারে সাজানো যাবে তা নির্ণয় করো।

(গ) ঐ দলে কমপক্ষে কতজন সৈন্য যোগ দিলে সৈন্যদলকে বর্গাকারে সাজানো যাবে তা নির্ণয় করো।
:::
::: sol
**(ক)** যেসব সংখ্যা দিয়ে $8$-কে ভাগ করলে ভাগশেষ থাকে না, সেগুলোই $8$ এর গুণনীয়ক।
$$8=1\times8,\qquad 8=2\times4$$

**উত্তর:** $8$ এর গুণনীয়কগুলো $1, 2, 4, 8$।

**(খ)** সৈন্যদলকে $6$, $7$ ও $8$ সারিতে সাজানো যায়। তাই সৈন্য সংখ্যা $6$, $7$ ও $8$ দ্বারা বিভাজ্য। এমন ক্ষুদ্রতম সংখ্যা হলো এদের ল.সা.গু.। প্রশ্নে সৈন্য সংখ্যা আলাদা করে বলা নেই, তাই এই ক্ষুদ্রতম সংখ্যাটিই ধরব।

$$\begin{aligned}
6&=2\times3\\
7&=7\\
8&=2\times2\times2
\end{aligned}$$
$$\therefore \text{ল.সা.গু.}=2\times2\times2\times3\times7=168$$

$\therefore$ সৈন্য সংখ্যা $168$ জন।

এবার মৌলিক গুণনীয়কগুলো জোড়া করি।
$$168=(2\times2)\times2\times3\times7$$

$2$, $3$ ও $7$ জোড়াহীন। তাই $168$ পূর্ণবর্গ নয়। প্রত্যেকটির জোড়া পূর্ণ করতে গুণ করতে হবে
$$2\times3\times7=42$$

**যাচাই:** $168\times42=7056=84^2$।

**উত্তর:** ক্ষুদ্রতম সংখ্যাটি $42$।

**(গ)** (খ) থেকে পাই, সৈন্য সংখ্যা $168$ জন। ভাগের সাহায্যে এর বর্গমূল বের করি।

$$\begin{array}{r|rr|l}
 & \overline{1} & \overline{68} & 12 \\
 & 1 & & \\ \hline
22 & & 68 & \\
 & & 44 & \\ \hline
 & & 24 &
\end{array}$$

ভাগশেষ $24$ আছে, তাই $168$ সংখ্যাটি $12^2$ এর চেয়ে বড়। পরের পূর্ণবর্গটির বর্গমূল $12+1=13$।
$$13^2=169$$
$$169-168=1$$

::: fig চিত্র: $168$ জন সৈন্যে $13\times13$ বর্গের একটি ঘর খালি থাকে; আর $1$ জন এলে বর্গ পূর্ণ হয়
<svg viewBox="0 0 350 210" width="330" class="anim">
<circle cx="18" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="15" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="30" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="45" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="60" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="75" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="90" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="105" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="120" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="135" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="150" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="165" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="180" r="4.8" class="fillA sA s1"/>
<circle cx="18" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="33" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="48" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="63" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="78" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="93" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="108" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="123" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="138" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="153" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="168" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="183" cy="195" r="4.8" class="fillA sA s1"/>
<circle cx="198" cy="195" r="4.8" class="fillB sB s2"/>
<text x="222" y="80" class="num tA s1">168</text>
<text x="252" y="80" class="bn tA s1">জন আছে</text>
<text x="222" y="199" class="num tB s2">+ 1</text>
<text x="248" y="199" class="bn tB s2">জন নতুন</text>
</svg>
:::

**উত্তর:** কমপক্ষে $1$ জন সৈন্য যোগ দিলে বর্গাকারে সাজানো যাবে।
:::
