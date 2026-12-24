## অনুশীলনী ১৭

::: tip শুরু করার আগে
- **লেখচিত্র:** গণসংখ্যা বহুভুজে $x$-অক্ষে শ্রেণি মধ্যমান, অজিভ রেখায় $x$-অক্ষে শ্রেণির উচ্চসীমা।
- **গড় (সংক্ষিপ্ত পদ্ধতি):** $\overline{x}=a+\dfrac{\sum f_iu_i}{n}\times h$, যেখানে $u_i=\dfrac{x_i-a}{h}$।
- **মধ্যক (শ্রেণিবিন্যস্ত):** $L+\left(\dfrac n2-F_c\right)\times\dfrac{h}{f_m}$।
:::

::: q ১
উপাত্তসমূহ সারণিভুক্ত করা হলে প্রতি শ্রেণিতে যতগুলো উপাত্ত অন্তর্ভুক্ত হয় তার নির্দেশক নিচের কোনটি?

(ক) শ্রেণি সীমা  (খ) শ্রেণির মধ্যবিন্দু  (গ) শ্রেণি সংখ্যা  (ঘ) শ্রেণির গণসংখ্যা
:::
::: sol
একটি শ্রেণিতে কতগুলো উপাত্ত পড়েছে, তা গুনে যে সংখ্যা পাওয়া যায় সেটিই ঐ শ্রেণির **গণসংখ্যা**। শ্রেণি সীমা বলে শ্রেণির শুরু ও শেষ, মধ্যবিন্দু বলে মাঝের মান, আর শ্রেণি সংখ্যা বলে মোট কয়টি শ্রেণি আছে।

**উত্তর:** (ঘ) শ্রেণির গণসংখ্যা
:::

::: q ২
নিচের সারণিতে—

| তাপমাত্রা | $6^\circ-8^\circ$ | $8^\circ-10^\circ$ | $10^\circ-12^\circ$ |
|---|---|---|---|
| গণসংখ্যা | $5$ | $9$ | $4$ |

($i$) শ্রেণিব্যাপ্তি $3$

($ii$) মধ্যক শ্রেণি $8^\circ-10^\circ$

($iii$) তাপমাত্রা অবিচ্ছিন্ন চলক

নিচের কোনটি সঠিক?

(ক) $i$ ও $ii$  (খ) $i$ ও $iii$  (গ) $ii$ ও $iii$  (ঘ) $i$, $ii$ ও $iii$
:::
::: sol
- **($i$) ভুল।** এক শ্রেণির শেষ সীমা থেকেই পরের শ্রেণি শুরু ($8^\circ$, $10^\circ$), অর্থাৎ শ্রেণিগুলো অবিচ্ছিন্ন। তাই শ্রেণিব্যাপ্তি $=8-6=2$, $3$ নয়।
- **($ii$) সঠিক।** $n=5+9+4=18$, তাই $\dfrac n2=9$। ক্রমযোজিত গণসংখ্যা $5,\ 14,\ 18$। $9$ তম পদটি $5$-এর পরে ও $14$-এর মধ্যে, অর্থাৎ $8^\circ-10^\circ$ শ্রেণিতে।
- **($iii$) সঠিক।** তাপমাত্রা যেকোনো বাস্তব মান (যেমন $8.3^\circ$) নিতে পারে, তাই এটি অবিচ্ছিন্ন চলক।

**উত্তর:** (গ) $ii$ ও $iii$
:::

::: warn
শ্রেণি $6-8,\ 9-11$ এভাবে লেখা থাকলে ব্যাপ্তি $(8-6)+1=3$; কিন্তু $6-8,\ 8-10$ এভাবে থাকলে ব্যাপ্তি $8-6=2$। আগে দেখো পাশাপাশি দুই শ্রেণির সীমা মিলে গেছে কি না।
:::

::: q ৩
উপাত্তের ক্ষেত্রে প্রচুরক—

($i$) কেন্দ্রীয় প্রবণতার পরিমাপ

($ii$) সবচেয়ে বেশি বার উপস্থাপিত মান

($iii$) সবক্ষেত্রে অনন্য নাও হতে পারে

নিচের কোনটি সঠিক?

(ক) $i$ ও $ii$  (খ) $i$ ও $iii$  (গ) $ii$ ও $iii$  (ঘ) $i$, $ii$ ও $iii$
:::
::: sol
- **($i$) সঠিক।** কেন্দ্রীয় প্রবণতার পরিমাপ তিনটি: গাণিতিক গড়, মধ্যক ও প্রচুরক।
- **($ii$) সঠিক।** যে মান সবচেয়ে বেশি বার থাকে সেটিই প্রচুরক — এটিই এর সংজ্ঞা।
- **($iii$) সঠিক।** যেমন $2,2,3,5,5$ উপাত্তে $2$ ও $5$ দুটিই দুবার করে আছে, তাই প্রচুরক দুটি।

**উত্তর:** (ঘ) $i$, $ii$ ও $iii$
:::

::: q ৪
সারণিভুক্ত শ্রেণিবিন্যস্ত উপাত্তের সংখ্যা $n$, মধ্যক শ্রেণির নিম্নসীমা $L$, মধ্যক শ্রেণির পূর্ববর্তী শ্রেণির ক্রমযোজিত গণসংখ্যা $F_c$, মধ্যক শ্রেণির গণসংখ্যা $F_m$ এবং শ্রেণিব্যাপ্তি $h$; এই তথ্যের আলোকে নিচের কোনটি মধ্যক নির্ণয়ের সূত্র?

(ক) $L+\left(\dfrac n2-F_c\right)\times\dfrac{h}{F_m}$  (খ) $L+\left(\dfrac n2-F_m\right)\times\dfrac{h}{F_m}$

(গ) $L-\left(\dfrac n2-F_c\right)\times\dfrac{h}{F_m}$  (ঘ) $L-\left(\dfrac n2-F_m\right)\times\dfrac{h}{F_m}$
:::
::: sol
মধ্যক হলো $\dfrac n2$ তম পদের মান। মধ্যক শ্রেণির আগে পর্যন্ত $F_c$টি পদ শেষ হয়েছে, তাই শ্রেণির ভেতরে আরও $\left(\dfrac n2-F_c\right)$টি পদ এগোতে হবে। শ্রেণির $F_m$টি পদ $h$ জুড়ে ছড়ানো, তাই প্রতি পদে এগোনো $\dfrac{h}{F_m}$। নিম্নসীমা $L$ থেকে **সামনে** যাচ্ছি বলে চিহ্ন যোগ।

$$\text{মধ্যক}=L+\left(\frac n2-F_c\right)\times\frac{h}{F_m}$$

**উত্তর:** (ক)
:::

::: q ৫
১০ম শ্রেণির $50$ জন শিক্ষার্থীর গণিত বিষয়ে প্রাপ্ত নম্বরের গণসংখ্যা নিবেশন সারণি দেওয়া হলো। প্রদত্ত উপাত্তের গণসংখ্যা বহুভুজ ও অজিভ রেখা আঁকো।

| শ্রেণিব্যাপ্তি | $31-40$ | $41-50$ | $51-60$ | $61-70$ | $71-80$ | $81-90$ | $91-100$ |
|---|---|---|---|---|---|---|---|
| গণসংখ্যা | $6$ | $8$ | $10$ | $12$ | $5$ | $7$ | $2$ |
:::
::: sol
দুটি লেখচিত্রের জন্য যা যা লাগে, তা এক সারণিতে সাজাই। প্রথম শ্রেণির মধ্যমান $=\dfrac{31+40}{2}=35.5$; এরপর প্রতিবার $10$ করে বাড়ে।

| শ্রেণিব্যাপ্তি | শ্রেণি মধ্যমান | শ্রেণির উচ্চসীমা | গণসংখ্যা | ক্রমযোজিত গণসংখ্যা |
|---|---|---|---|---|
| $31-40$ | $35.5$ | $40$ | $6$ | $6$ |
| $41-50$ | $45.5$ | $50$ | $8$ | $6+8=14$ |
| $51-60$ | $55.5$ | $60$ | $10$ | $14+10=24$ |
| $61-70$ | $65.5$ | $70$ | $12$ | $24+12=36$ |
| $71-80$ | $75.5$ | $80$ | $5$ | $36+5=41$ |
| $81-90$ | $85.5$ | $90$ | $7$ | $41+7=48$ |
| $91-100$ | $95.5$ | $100$ | $2$ | $48+2=50$ |

#### গণসংখ্যা বহুভুজ

1. $x$-অক্ষে শ্রেণি মধ্যমান বসাই (প্রতি ঘর $=10$ একক; $0$ থেকে $25.5$ পর্যন্ত অংশ বোঝাতে ছেদ চিহ্ন) এবং $y$-অক্ষে গণসংখ্যা বসাই (প্রতি ঘর $=2$ একক)।
2. $(35.5,6),\ (45.5,8),\ (55.5,10),\ (65.5,12),\ (75.5,5),\ (85.5,7),\ (95.5,2)$ বিন্দুগুলো চিহ্নিত করি।
3. প্রথম শ্রেণির আগের শ্রেণির মধ্যমান $35.5-10=25.5$ এবং শেষ শ্রেণির পরের শ্রেণির মধ্যমান $95.5+10=105.5$; এ দুই শ্রেণির গণসংখ্যা $0$। তাই $(25.5,0)$ ও $(105.5,0)$ বিন্দু দুটিও নিই।
4. বিন্দুগুলো পরপর রেখাংশ দিয়ে যোগ করলেই গণসংখ্যা বহুভুজ।

::: fig চিত্র: $50$ জন শিক্ষার্থীর নম্বরের গণসংখ্যা বহুভুজ
<svg viewBox="0 0 510 325" width="510" class="anim">
<line x1="115" y1="275" x2="115" y2="42" class="grid"/>
<line x1="156" y1="275" x2="156" y2="42" class="grid"/>
<line x1="197" y1="275" x2="197" y2="42" class="grid"/>
<line x1="238" y1="275" x2="238" y2="42" class="grid"/>
<line x1="279" y1="275" x2="279" y2="42" class="grid"/>
<line x1="320" y1="275" x2="320" y2="42" class="grid"/>
<line x1="361" y1="275" x2="361" y2="42" class="grid"/>
<line x1="402" y1="275" x2="402" y2="42" class="grid"/>
<line x1="443" y1="275" x2="443" y2="42" class="grid"/>
<line x1="62" y1="242" x2="466" y2="242" class="grid"/>
<line x1="62" y1="209" x2="466" y2="209" class="grid"/>
<line x1="62" y1="176" x2="466" y2="176" class="grid"/>
<line x1="62" y1="143" x2="466" y2="143" class="grid"/>
<line x1="62" y1="110" x2="466" y2="110" class="grid"/>
<line x1="62" y1="77" x2="466" y2="77" class="grid"/>
<line x1="62" y1="44" x2="466" y2="44" class="grid"/>
<line x1="62" y1="275" x2="85" y2="275" class="s1"/>
<line x1="91" y1="275" x2="480" y2="275" class="axis arrow s1"/>
<line x1="81" y1="282" x2="89" y2="268" class="s1"/>
<line x1="87" y1="282" x2="95" y2="268" class="s1"/>
<line x1="62" y1="275" x2="62" y2="28" class="axis arrow s1"/>
<text x="115" y="293" class="num small s1" text-anchor="middle">25.5</text>
<text x="156" y="293" class="num small s1" text-anchor="middle">35.5</text>
<text x="197" y="293" class="num small s1" text-anchor="middle">45.5</text>
<text x="238" y="293" class="num small s1" text-anchor="middle">55.5</text>
<text x="279" y="293" class="num small s1" text-anchor="middle">65.5</text>
<text x="320" y="293" class="num small s1" text-anchor="middle">75.5</text>
<text x="361" y="293" class="num small s1" text-anchor="middle">85.5</text>
<text x="402" y="293" class="num small s1" text-anchor="middle">95.5</text>
<text x="443" y="293" class="num small s1" text-anchor="middle">105.5</text>
<text x="54" y="279" class="num small s1" text-anchor="end">0</text>
<text x="54" y="246" class="num small s1" text-anchor="end">2</text>
<text x="54" y="213" class="num small s1" text-anchor="end">4</text>
<text x="54" y="180" class="num small s1" text-anchor="end">6</text>
<text x="54" y="147" class="num small s1" text-anchor="end">8</text>
<text x="54" y="114" class="num small s1" text-anchor="end">10</text>
<text x="54" y="81" class="num small s1" text-anchor="end">12</text>
<text x="54" y="48" class="num small s1" text-anchor="end">14</text>
<text x="488" y="280" class="lbl s1">X</text><text x="62" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="271" y="315" class="bn s1" text-anchor="middle">শ্রেণি মধ্যমান (প্রাপ্ত নম্বর)</text>
<text x="76" y="21" class="bn s1">গণসংখ্যা</text>
<polygon points="115,275 156,176 197,143 238,110 279,77 320,192.5 361,159.5 402,242 443,275" class="fillA s11" stroke="none"/>
<circle cx="115" cy="275" r="3.2" class="dot s9"/>
<circle cx="156" cy="176" r="3.2" class="dot s3"/>
<circle cx="197" cy="143" r="3.2" class="dot s4"/>
<circle cx="238" cy="110" r="3.2" class="dot s5"/>
<circle cx="279" cy="77" r="3.2" class="dot s6"/>
<circle cx="320" cy="192.5" r="3.2" class="dot s7"/>
<circle cx="361" cy="159.5" r="3.2" class="dot s8"/>
<circle cx="402" cy="242" r="3.2" class="dot s9"/>
<circle cx="443" cy="275" r="3.2" class="dot s9"/>
<text x="148" y="170" class="num b tB s3" text-anchor="end">6</text>
<text x="189" y="137" class="num b tB s4" text-anchor="end">8</text>
<text x="230" y="104" class="num b tB s5" text-anchor="end">10</text>
<text x="279" y="68" class="num b tB s6" text-anchor="middle">12</text>
<text x="320" y="212.5" class="num b tB s7" text-anchor="middle">5</text>
<text x="367" y="151.5" class="num b tB s8" text-anchor="start">7</text>
<text x="411" y="238" class="num b tB s9" text-anchor="start">2</text>
<polyline points="115,275 156,176 197,143 238,110 279,77 320,192.5 361,159.5 402,242 443,275" pathLength="1" class="draw s10 hl"/>
</svg>
:::

#### অজিভ রেখা

1. $x$-অক্ষে শ্রেণির উচ্চসীমা বসাই (প্রতি ঘর $=10$ একক; $0$ থেকে $30$ পর্যন্ত অংশ বোঝাতে ছেদ চিহ্ন) এবং $y$-অক্ষে ক্রমযোজিত গণসংখ্যা বসাই (প্রতি ঘর $=10$ একক)।
2. প্রথম শ্রেণির আগের শ্রেণি $21-30$-এর উচ্চসীমা $30$ এবং সেখানে ক্রমযোজিত গণসংখ্যা $0$। তাই $(30,0)$ বিন্দু থেকে শুরু করে $(40,6),\ (50,14),\ (60,24),\ (70,36),\ (80,41),\ (90,48),\ (100,50)$ বিন্দুগুলো চিহ্নিত করি।
3. বিন্দুগুলো পরপর যোগ করলেই অজিভ রেখা।

::: fig চিত্র: $50$ জন শিক্ষার্থীর নম্বরের অজিভ রেখা
<svg viewBox="0 0 510 340" width="510" class="anim">
<line x1="115" y1="290" x2="115" y2="36" class="grid"/>
<line x1="161" y1="290" x2="161" y2="36" class="grid"/>
<line x1="207" y1="290" x2="207" y2="36" class="grid"/>
<line x1="253" y1="290" x2="253" y2="36" class="grid"/>
<line x1="299" y1="290" x2="299" y2="36" class="grid"/>
<line x1="345" y1="290" x2="345" y2="36" class="grid"/>
<line x1="391" y1="290" x2="391" y2="36" class="grid"/>
<line x1="437" y1="290" x2="437" y2="36" class="grid"/>
<line x1="62" y1="241" x2="466" y2="241" class="grid"/>
<line x1="62" y1="192" x2="466" y2="192" class="grid"/>
<line x1="62" y1="143" x2="466" y2="143" class="grid"/>
<line x1="62" y1="94" x2="466" y2="94" class="grid"/>
<line x1="62" y1="45" x2="466" y2="45" class="grid"/>
<line x1="62" y1="290" x2="85" y2="290" class="s1"/>
<line x1="91" y1="290" x2="480" y2="290" class="axis arrow s1"/>
<line x1="81" y1="297" x2="89" y2="283" class="s1"/>
<line x1="87" y1="297" x2="95" y2="283" class="s1"/>
<line x1="62" y1="290" x2="62" y2="22" class="axis arrow s1"/>
<text x="115" y="308" class="num small s1" text-anchor="middle">30</text>
<text x="161" y="308" class="num small s1" text-anchor="middle">40</text>
<text x="207" y="308" class="num small s1" text-anchor="middle">50</text>
<text x="253" y="308" class="num small s1" text-anchor="middle">60</text>
<text x="299" y="308" class="num small s1" text-anchor="middle">70</text>
<text x="345" y="308" class="num small s1" text-anchor="middle">80</text>
<text x="391" y="308" class="num small s1" text-anchor="middle">90</text>
<text x="437" y="308" class="num small s1" text-anchor="middle">100</text>
<text x="54" y="294" class="num small s1" text-anchor="end">0</text>
<text x="54" y="245" class="num small s1" text-anchor="end">10</text>
<text x="54" y="196" class="num small s1" text-anchor="end">20</text>
<text x="54" y="147" class="num small s1" text-anchor="end">30</text>
<text x="54" y="98" class="num small s1" text-anchor="end">40</text>
<text x="54" y="49" class="num small s1" text-anchor="end">50</text>
<text x="488" y="295" class="lbl s1">X</text><text x="62" y="14" class="lbl s1" text-anchor="middle">Y</text>
<text x="271" y="330" class="bn s1" text-anchor="middle">শ্রেণির উচ্চসীমা (প্রাপ্ত নম্বর)</text>
<text x="76" y="15" class="bn s1">ক্রমযোজিত গণসংখ্যা</text>
<circle cx="115" cy="290" r="3.2" class="dot s2"/>
<circle cx="161" cy="260.6" r="3.2" class="dot s3"/>
<text x="170" y="276.6" class="num b tB s3">6</text>
<circle cx="207" cy="221.4" r="3.2" class="dot s4"/>
<text x="216" y="237.4" class="num b tB s4">14</text>
<circle cx="253" cy="172.4" r="3.2" class="dot s5"/>
<text x="262" y="188.4" class="num b tB s5">24</text>
<circle cx="299" cy="113.6" r="3.2" class="dot s6"/>
<text x="308" y="129.6" class="num b tB s6">36</text>
<circle cx="345" cy="89.1" r="3.2" class="dot s7"/>
<text x="354" y="105.1" class="num b tB s7">41</text>
<circle cx="391" cy="54.8" r="3.2" class="dot s8"/>
<text x="400" y="70.8" class="num b tB s8">48</text>
<circle cx="437" cy="45" r="3.2" class="dot s9"/>
<text x="446" y="61" class="num b tB s9">50</text>
<polyline points="115,290 161,260.6 207,221.4 253,172.4 299,113.6 345,89.1 391,54.8 437,45" pathLength="1" class="draw s10 hl"/>
</svg>
:::

**উত্তর:** উপরের চিত্র দুটিই নির্ণেয় গণসংখ্যা বহুভুজ ও অজিভ রেখা।
:::

::: tip মিলিয়ে নাও
অজিভ রেখা কখনো নিচে নামে না, আর তার শেষ বিন্দুর উচ্চতা সব সময় মোট গণসংখ্যার সমান (এখানে $50$)। এর ব্যতিক্রম হলে যোগে ভুল আছে।
:::
