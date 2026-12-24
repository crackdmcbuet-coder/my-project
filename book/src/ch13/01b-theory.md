### ধারা (Series)

::: concept তালিকা থেকে যোগফল
মাটির ব্যাংকে চার সপ্তাহে জমালে $1, 3, 5, 7$ টাকা। এটি শুধু *তালিকা* — একটি অনুক্রম। এখন মোট কত জমল ভাবতে গেলেই লিখতে হয় $1+3+5+7$। এই যোগ আকারে লেখা রূপটিই ধারা।
:::

::: fig চিত্র: একই পদ — কমা দিলে অনুক্রম, যোগ চিহ্ন দিলে ধারা
<svg viewBox="0 0 440 160" width="430" class="anim">
<text x="80" y="42" class="bn b tA s1" text-anchor="end">অনুক্রম</text>
<rect x="100" y="20" width="40" height="32" rx="6" class="fillA sA s1"/>
<text x="120" y="41" class="num s1" text-anchor="middle">1</text>
<text x="157" y="42" class="num b big tA s1" text-anchor="middle">,</text>
<rect x="175" y="20" width="40" height="32" rx="6" class="fillA sA s1"/>
<text x="195" y="41" class="num s1" text-anchor="middle">3</text>
<text x="232" y="42" class="num b big tA s1" text-anchor="middle">,</text>
<rect x="250" y="20" width="40" height="32" rx="6" class="fillA sA s1"/>
<text x="270" y="41" class="num s1" text-anchor="middle">5</text>
<text x="307" y="42" class="num b big tA s1" text-anchor="middle">,</text>
<rect x="325" y="20" width="40" height="32" rx="6" class="fillA sA s1"/>
<text x="345" y="41" class="num s1" text-anchor="middle">7</text>
<text x="382" y="42" class="num b big tA s1" text-anchor="middle">,</text>
<text x="415" y="41" class="num s1" text-anchor="middle">…</text>
<text x="80" y="132" class="bn b tB s3" text-anchor="end">ধারা</text>
<rect x="100" y="110" width="40" height="32" rx="6" class="fillB sB s3"/>
<text x="120" y="131" class="num s3" text-anchor="middle">1</text>
<text x="157" y="132" class="num b big tB s4" text-anchor="middle">+</text>
<rect x="175" y="110" width="40" height="32" rx="6" class="fillB sB s3"/>
<text x="195" y="131" class="num s3" text-anchor="middle">3</text>
<text x="232" y="132" class="num b big tB s4" text-anchor="middle">+</text>
<rect x="250" y="110" width="40" height="32" rx="6" class="fillB sB s3"/>
<text x="270" y="131" class="num s3" text-anchor="middle">5</text>
<text x="307" y="132" class="num b big tB s4" text-anchor="middle">+</text>
<rect x="325" y="110" width="40" height="32" rx="6" class="fillB sB s3"/>
<text x="345" y="131" class="num s3" text-anchor="middle">7</text>
<text x="382" y="132" class="num b big tB s4" text-anchor="middle">+</text>
<text x="415" y="131" class="num s3" text-anchor="middle">…</text>
<line x1="232" y1="60" x2="232" y2="102" class="arrow s2"/>
<text x="246" y="86" class="bn s2">কমার জায়গায় + বসাও</text>
</svg>
:::

::: formula ধারা (Series)
কোনো অনুক্রমের পদগুলো পরপর $+$ চিহ্ন দিয়ে যুক্ত করলে একটি **ধারা** পাওয়া যায়।

অনুক্রম $1,3,5,7,\ldots$ থেকে ধারা $1+3+5+7+\cdots$
:::

::: compare অনুক্রম বনাম ধারা
| বৈশিষ্ট্য | অনুক্রম | ধারা |
|---|---|---|
| কী | নিয়মে সাজানো রাশির তালিকা | সেই রাশিগুলোর যোগ আকারের রূপ |
| পদগুলোর মাঝে | কমা ( , ) | যোগ চিহ্ন ( $+$ ) |
| উদাহরণ | $2,4,6,8$ | $2+4+6+8$ |
| সমষ্টির প্রশ্ন | তালিকাতে যোগ করা হয় না | সমষ্টি বের করা যায়: $2+4+6+8=20$ |
:::

### ধারার চরিত্র: পরপর দুই পদের সম্পর্ক

একটি ধারা কেমন, তা বোঝা যায় পাশাপাশি দুটি পদ তুলনা করে। $1+3+5+7+\cdots$ ধারায় পরের পদ থেকে আগের পদ বিয়োগ করলে প্রতিবার $2$ আসে। আর $2+4+8+16+\cdots$ ধারায় পরের পদকে আগের পদ দিয়ে ভাগ করলে প্রতিবার $2$ আসে।

::: fig চিত্র: উপরে প্রতিবার একই সংখ্যা যোগ, নিচে প্রতিবার একই সংখ্যা দিয়ে গুণ
<svg viewBox="0 0 440 200" width="420" class="anim">
<rect x="29" y="54" width="42" height="32" rx="6" class="fillA sA s1"/>
<text x="50" y="75" class="num s1" text-anchor="middle">1</text>
<path d="M 55 50 Q 92.5 18 130 50" class="arrow sA s2"/>
<text x="92.5" y="28" class="num b tA s2" text-anchor="middle">+2</text>
<rect x="114" y="54" width="42" height="32" rx="6" class="fillA sA s2"/>
<text x="135" y="75" class="num s2" text-anchor="middle">3</text>
<path d="M 140 50 Q 177.5 18 215 50" class="arrow sA s3"/>
<text x="177.5" y="28" class="num b tA s3" text-anchor="middle">+2</text>
<rect x="199" y="54" width="42" height="32" rx="6" class="fillA sA s3"/>
<text x="220" y="75" class="num s3" text-anchor="middle">5</text>
<path d="M 225 50 Q 262.5 18 300 50" class="arrow sA s4"/>
<text x="262.5" y="28" class="num b tA s4" text-anchor="middle">+2</text>
<rect x="284" y="54" width="42" height="32" rx="6" class="fillA sA s4"/>
<text x="305" y="75" class="num s4" text-anchor="middle">7</text>
<path d="M 310 50 Q 347.5 18 385 50" class="arrow sA s5"/>
<text x="347.5" y="28" class="num b tA s5" text-anchor="middle">+2</text>
<rect x="369" y="54" width="42" height="32" rx="6" class="fillA sA s5"/>
<text x="390" y="75" class="num s5" text-anchor="middle">9</text>
<rect x="29" y="154" width="42" height="32" rx="6" class="fillC sC s6"/>
<text x="50" y="175" class="num s6" text-anchor="middle">2</text>
<path d="M 55 150 Q 92.5 118 130 150" class="arrow sC s7"/>
<text x="92.5" y="128" class="num b tC s7" text-anchor="middle">×2</text>
<rect x="114" y="154" width="42" height="32" rx="6" class="fillC sC s7"/>
<text x="135" y="175" class="num s7" text-anchor="middle">4</text>
<path d="M 140 150 Q 177.5 118 215 150" class="arrow sC s8"/>
<text x="177.5" y="128" class="num b tC s8" text-anchor="middle">×2</text>
<rect x="199" y="154" width="42" height="32" rx="6" class="fillC sC s8"/>
<text x="220" y="175" class="num s8" text-anchor="middle">8</text>
<path d="M 225 150 Q 262.5 118 300 150" class="arrow sC s9"/>
<text x="262.5" y="128" class="num b tC s9" text-anchor="middle">×2</text>
<rect x="284" y="154" width="42" height="32" rx="6" class="fillC sC s9"/>
<text x="305" y="175" class="num s9" text-anchor="middle">16</text>
<path d="M 310 150 Q 347.5 118 385 150" class="arrow sC s10"/>
<text x="347.5" y="128" class="num b tC s10" text-anchor="middle">×2</text>
<rect x="369" y="154" width="42" height="32" rx="6" class="fillC sC s10"/>
<text x="390" y="175" class="num s10" text-anchor="middle">32</text>
</svg>
:::

::: compare গুরুত্বপূর্ণ দুই রকম ধারা
| বৈশিষ্ট্য | সমান্তর ধারা | গুণোত্তর ধারা |
|---|---|---|
| কী সমান থাকে | পরপর দুই পদের **পার্থক্য** | পরপর দুই পদের **অনুপাত** |
| উদাহরণ | $1+3+5+7+\cdots$ | $2+4+8+16+\cdots$ |
| যাচাই | $3-1=5-3=7-5=2$ | $\dfrac42=\dfrac84=\dfrac{16}8=2$ |
:::

::: example অতিরিক্ত উদাহরণ ৩
নিচের অনুক্রমগুলো থেকে ধারা লেখো এবং প্রথম চারটি পদ দেখে বলো, পরপর দুই পদের পার্থক্য সমান, অনুপাত সমান, নাকি কোনোটিই নয়:

(ক) $5,\ 8,\ 11,\ 14,\ \ldots$ $\quad$ (খ) $3,\ 9,\ 27,\ 81,\ \ldots$ $\quad$ (গ) $1,\ 4,\ 9,\ 16,\ \ldots$

::: sol
**(ক)** ধারা: $5+8+11+14+\cdots$

পার্থক্য: $8-5=3,\ \ 11-8=3,\ \ 14-11=3$; সব সমান। তাই এটি সমান্তর ধারা।

**(খ)** ধারা: $3+9+27+81+\cdots$

পার্থক্য: $9-3=6,\ \ 27-9=18$; সমান নয়। অনুপাত: $\dfrac93=3,\ \ \dfrac{27}9=3,\ \ \dfrac{81}{27}=3$; সব সমান। তাই এটি গুণোত্তর ধারা।

**(গ)** ধারা: $1+4+9+16+\cdots$

পার্থক্য: $4-1=3,\ \ 9-4=5$; সমান নয়। অনুপাত: $\dfrac41=4,\ \ \dfrac94$; সমান নয়। তাই এটি সমান্তরও নয়, গুণোত্তরও নয়।

**উত্তর:** (ক) পার্থক্য সমান (সমান্তর); (খ) অনুপাত সমান (গুণোত্তর); (গ) কোনোটিই নয়
:::
:::

::: warn
সব ধারাই সমান্তর বা গুণোত্তর নয়। আবার শুধু প্রথম দুটি পদ দেখেও সিদ্ধান্ত নেওয়া যায় না: $2+4+\cdots$ এর পরের পদ $6$ হলে পার্থক্য সমান, $8$ হলে অনুপাত সমান। তাই অন্তত তিনটি পদ লাগে, আর যতগুলো পদ দেওয়া আছে তার **প্রতিটি পাশাপাশি জোড়া** মিলিয়ে দেখতে হয়: $2+4+6+9+\cdots$ ধারায় প্রথম তিন পদে পার্থক্য $2$, কিন্তু পরেরটিতে $3$; তাই এটি সমান্তর নয়।
:::
