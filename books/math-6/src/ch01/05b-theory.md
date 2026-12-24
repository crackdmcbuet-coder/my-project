### লঘিষ্ঠ সাধারণ গুণিতক — ল.সা.গু. (পাঠ্যবই ১.৯)

::: concept তিন ব্যাঙের লাফ
তিনটি ব্যাঙ $0$ থেকে লাফ দিচ্ছে। প্রথমটি প্রতি লাফে $4$ ঘর, দ্বিতীয়টি $6$ ঘর, তৃতীয়টি $8$ ঘর যায়। কোন ঘরে প্রথমবার তিনজনেরই পা পড়বে?

- $4$-এর গুণিতক: $4, 8, 12, 16, 20, \mathbf{24}, 28, 32, 36, 40, 44, \mathbf{48}, \ldots$
- $6$-এর গুণিতক: $6, 12, 18, \mathbf{24}, 30, 36, 42, \mathbf{48}, 54, \ldots$
- $8$-এর গুণিতক: $8, 16, \mathbf{24}, 32, 40, \mathbf{48}, 56, \ldots$

তিন তালিকাতেই আছে $24, 48, \ldots$। এরা সাধারণ গুণিতক। সবচেয়ে ছোটটি $24$; তাই প্রথম দেখা $24$ নম্বর ঘরে।
:::

::: fig চিত্র: $4$, $6$ ও $8$ ঘরের লাফ — প্রথমবার সবাই মেলে $24$-এ
<svg viewBox="0 0 496 232" width="500" class="anim">
<rect x="422" y="38" width="28" height="164" rx="8" class="fillB sB s14"/>
<line x1="52" y1="52" x2="454" y2="52" class="thin"/>
<text x="52" y="70" class="num" text-anchor="middle">0</text>
<text x="38" y="57" class="num b tA" text-anchor="end">4</text>
<path d="M52 52 Q84 0 116 52" pathLength="1" class="draw sA s1"/>
<text x="116" y="70" class="num s1" text-anchor="middle">4</text>
<path d="M116 52 Q148 0 180 52" pathLength="1" class="draw sA s2"/>
<text x="180" y="70" class="num s2" text-anchor="middle">8</text>
<path d="M180 52 Q212 0 244 52" pathLength="1" class="draw sA s3"/>
<text x="244" y="70" class="num s3" text-anchor="middle">12</text>
<path d="M244 52 Q276 0 308 52" pathLength="1" class="draw sA s4"/>
<text x="308" y="70" class="num s4" text-anchor="middle">16</text>
<path d="M308 52 Q340 0 372 52" pathLength="1" class="draw sA s5"/>
<text x="372" y="70" class="num s5" text-anchor="middle">20</text>
<path d="M372 52 Q404 0 436 52" pathLength="1" class="draw sA s6"/>
<text x="436" y="70" class="num s6 b" text-anchor="middle">24</text>
<circle cx="52" cy="52" r="2.5" class="dot"/>
<circle cx="116" cy="52" r="2.5" class="dot"/>
<circle cx="180" cy="52" r="2.5" class="dot"/>
<circle cx="244" cy="52" r="2.5" class="dot"/>
<circle cx="308" cy="52" r="2.5" class="dot"/>
<circle cx="372" cy="52" r="2.5" class="dot"/>
<circle cx="436" cy="52" r="2.5" class="dot"/>
<line x1="52" y1="114" x2="454" y2="114" class="thin"/>
<text x="52" y="132" class="num" text-anchor="middle">0</text>
<text x="38" y="119" class="num b tB" text-anchor="end">6</text>
<path d="M52 114 Q100 62 148 114" pathLength="1" class="draw sB s7"/>
<text x="148" y="132" class="num s7" text-anchor="middle">6</text>
<path d="M148 114 Q196 62 244 114" pathLength="1" class="draw sB s8"/>
<text x="244" y="132" class="num s8" text-anchor="middle">12</text>
<path d="M244 114 Q292 62 340 114" pathLength="1" class="draw sB s9"/>
<text x="340" y="132" class="num s9" text-anchor="middle">18</text>
<path d="M340 114 Q388 62 436 114" pathLength="1" class="draw sB s10"/>
<text x="436" y="132" class="num s10 b" text-anchor="middle">24</text>
<circle cx="52" cy="114" r="2.5" class="dot"/>
<circle cx="148" cy="114" r="2.5" class="dot"/>
<circle cx="244" cy="114" r="2.5" class="dot"/>
<circle cx="340" cy="114" r="2.5" class="dot"/>
<circle cx="436" cy="114" r="2.5" class="dot"/>
<line x1="52" y1="176" x2="454" y2="176" class="thin"/>
<text x="52" y="194" class="num" text-anchor="middle">0</text>
<text x="38" y="181" class="num b tC" text-anchor="end">8</text>
<path d="M52 176 Q116 124 180 176" pathLength="1" class="draw sC s11"/>
<text x="180" y="194" class="num s11" text-anchor="middle">8</text>
<path d="M180 176 Q244 124 308 176" pathLength="1" class="draw sC s12"/>
<text x="308" y="194" class="num s12" text-anchor="middle">16</text>
<path d="M308 176 Q372 124 436 176" pathLength="1" class="draw sC s13"/>
<text x="436" y="194" class="num s13 b" text-anchor="middle">24</text>
<circle cx="52" cy="176" r="2.5" class="dot"/>
<circle cx="180" cy="176" r="2.5" class="dot"/>
<circle cx="308" cy="176" r="2.5" class="dot"/>
<circle cx="436" cy="176" r="2.5" class="dot"/>
<text x="436" y="222" class="bn tB s14" text-anchor="middle">প্রথম মিল: 24</text>
</svg>
:::

::: formula ল.সা.গু.-এর সংজ্ঞা
যে সংখ্যা দুই বা ততোধিক সংখ্যার প্রত্যেকটির গুণিতক, তা তাদের **সাধারণ গুণিতক**।

সাধারণ গুণিতকগুলোর মধ্যে যেটি **সবচেয়ে ছোট**, সেটিই ঐ সংখ্যাগুলোর **লঘিষ্ঠ সাধারণ গুণিতক**, সংক্ষেপে **ল.সা.গু.**।
:::

::: tip বাকি সাধারণ গুণিতকগুলো
ল.সা.গু.-কে $1, 2, 3, \ldots$ দিয়ে গুণ করলেই সব সাধারণ গুণিতক পাওয়া যায়। যেমন $4, 6, 8$-এর সাধারণ গুণিতক $24, 48, 72, \ldots$ ইত্যাদি। এদের শেষ নেই, তাই "সবচেয়ে বড় সাধারণ গুণিতক" বলে কিছু নেই।
:::

#### মৌলিক গুণনীয়ক থেকে ল.সা.গু.

$$4 = 2\times2 \qquad 6 = 2\times3 \qquad 8 = 2\times2\times2$$

ল.সা.গু.-কে $8$ দিয়ে ভাগ যেতে হলে তার মধ্যে তিনটি $2$ লাগবে। $6$ দিয়ে ভাগ যেতে হলে একটি $3$-ও লাগবে। $4$-এর দুটি $2$ তো ঐ তিনটির মধ্যেই আছে। তাই যথেষ্ট হলো $2\times2\times2\times3 = 24$; এর কমে হবে না।

::: formula মৌলিক গুণনীয়কের নিয়ম
সংখ্যাগুলোতে যত রকম মৌলিক গুণনীয়ক আছে, তাদের **প্রত্যেকটিকে** কোনো একটি সংখ্যায় **সর্বোচ্চ যত বার** আছে তত বার নিয়ে গুণ করলে ল.সা.গু. পাওয়া যায়।
:::

::: compare মৌলিক গুণনীয়ক থেকে: কী নেব, কত বার নেব
| প্রশ্ন | গ.সা.গু. | ল.সা.গু. |
|---|---|---|
| কোন মৌলিক গুণনীয়ক | যেগুলো **সব** সংখ্যায় আছে | যেগুলো **অন্তত একটি** সংখ্যায় আছে |
| কত বার | সবচেয়ে **কম** যত বার আছে | সবচেয়ে **বেশি** যত বার আছে |
| $12=2\times2\times3$ ও $30=2\times3\times5$ | $2\times3=6$ | $2\times2\times3\times5=60$ |
:::

### ইউক্লিডীয় প্রক্রিয়ায় ল.সা.গু.

কয়েকটি সংখ্যাকে আলাদা আলাদা না ভেঙে *একসঙ্গে* ভাঙার সহজ উপায় এটি।

<div style="break-inside:avoid">

::: steps ইউক্লিডীয় প্রক্রিয়ার ৫ ধাপ
1. **সাজাও:** সংখ্যাগুলো কমা দিয়ে এক সারিতে লেখো; বামে ও নিচে রেখা টানো।
2. **ভাগ করো:** এমন একটি **মৌলিক** সংখ্যা দিয়ে ভাগ করো, যা দিয়ে **কমপক্ষে দুটি** সংখ্যা ভাগ যায়। ভাগফল নিচে লেখো; যেটি ভাগ যায় না, সেটি হুবহু নামিয়ে আনো।
3. **আবার করো:** নিচের সারি নিয়ে একই কাজ করো।
4. **থামো:** নিচের সারির কোনো দুটি সংখ্যারই যখন $1$ ছাড়া সাধারণ গুণনীয়ক নেই (পরস্পর সহমৌলিক), তখন থামো।
5. **গুণ করো:** বামের সব ভাজক ও সবার নিচের সারির সব সংখ্যা গুণ করো — এটিই ল.সা.গু.।
:::

</div>

::: example উদাহরণ ৪
$12$, $18$, $20$ ও $105$-এর ল.সা.গু. নির্ণয় করো।

::: sol
::: fig চিত্র: $12$, $18$, $20$, $105$-এর ল.সা.গু. — ঘর দুটির সব সংখ্যা গুণ করতে হবে
<svg viewBox="0 0 372 142" width="390.6" class="anim">
<rect x="16" y="6" width="24" height="104" rx="5" class="fillA sA s10"/>
<rect x="46" y="113" width="204" height="21" rx="5" class="fillB sB s9"/>
<text x="71" y="24" class="num s1" text-anchor="middle">12,</text>
<text x="121" y="24" class="num s1" text-anchor="middle">18,</text>
<text x="171" y="24" class="num s1" text-anchor="middle">20,</text>
<text x="221" y="24" class="num s1" text-anchor="middle">105</text>
<text x="28" y="24" class="num b tA s2" text-anchor="middle">2</text>
<line x1="44" y1="7" x2="44" y2="32" pathLength="1" class="draw s2"/>
<line x1="44" y1="32" x2="252" y2="32" pathLength="1" class="draw s2"/>
<text x="71" y="50" class="num s3" text-anchor="middle">6,</text>
<text x="121" y="50" class="num s3" text-anchor="middle">9,</text>
<text x="171" y="50" class="num s3" text-anchor="middle">10,</text>
<text x="221" y="50" class="num s3" text-anchor="middle">105</text>
<text x="28" y="50" class="num b tA s4" text-anchor="middle">2</text>
<line x1="44" y1="33" x2="44" y2="58" pathLength="1" class="draw s4"/>
<line x1="44" y1="58" x2="252" y2="58" pathLength="1" class="draw s4"/>
<text x="71" y="76" class="num s5" text-anchor="middle">3,</text>
<text x="121" y="76" class="num s5" text-anchor="middle">9,</text>
<text x="171" y="76" class="num s5" text-anchor="middle">5,</text>
<text x="221" y="76" class="num s5" text-anchor="middle">105</text>
<text x="28" y="76" class="num b tA s6" text-anchor="middle">3</text>
<line x1="44" y1="59" x2="44" y2="84" pathLength="1" class="draw s6"/>
<line x1="44" y1="84" x2="252" y2="84" pathLength="1" class="draw s6"/>
<text x="71" y="102" class="num s7" text-anchor="middle">1,</text>
<text x="121" y="102" class="num s7" text-anchor="middle">3,</text>
<text x="171" y="102" class="num s7" text-anchor="middle">5,</text>
<text x="221" y="102" class="num s7" text-anchor="middle">35</text>
<text x="28" y="102" class="num b tA s8" text-anchor="middle">5</text>
<line x1="44" y1="85" x2="44" y2="110" pathLength="1" class="draw s8"/>
<line x1="44" y1="110" x2="252" y2="110" pathLength="1" class="draw s8"/>
<text x="71" y="128" class="num b tB s9" text-anchor="middle">1,</text>
<text x="121" y="128" class="num b tB s9" text-anchor="middle">3,</text>
<text x="171" y="128" class="num b tB s9" text-anchor="middle">1,</text>
<text x="221" y="128" class="num b tB s9" text-anchor="middle">7</text>
<text x="262" y="50" class="bn tA s10" text-anchor="start">নীল: ভাজক</text>
<text x="262" y="128" class="bn tB s9" text-anchor="start">কমলা: শেষ সারি</text>
</svg>
:::

- **$2$ দিয়ে:** $12, 18, 20$ ভাগ যায়; $105$ নেমে আসে
- **আবার $2$ দিয়ে:** $6$ ও $10$ ভাগ যায়; $9$ ও $105$ নেমে আসে
- **$3$ দিয়ে:** $3, 9, 105$ ভাগ যায়; $5$ নেমে আসে
- **$5$ দিয়ে:** $5$ ও $35$ ভাগ যায়; $1$ ও $3$ নেমে আসে

<div style="break-inside:avoid">

শেষ সারি $1, 3, 1, 7$ — কোনো দুটির মধ্যে মিল নেই, তাই থামলাম।

$$\begin{aligned}
\text{ল.সা.গু.} &= 2\times2\times3\times5\times1\times3\times1\times7\\
&= 60\times21\\
&= 1260
\end{aligned}$$

</div>

যাচাই: $1260\div12=105$, $1260\div18=70$, $1260\div20=63$, $1260\div105=12$ — সবই নিঃশেষে।

**উত্তর:** $1260$
:::
:::

::: warn যৌগিক সংখ্যা দিয়ে ভাগ কোরো না
$12, 18, 20$-কে প্রথমেই $6$ দিয়ে ভাগ করলে পাবে $2, 3, 20$; তারপর $2$ দিয়ে $1, 3, 10$। গুণফল $6\times2\times3\times10=360$। কিন্তু ঠিক ল.সা.গু. $180$। $20$-এর মধ্যেও একটি $2$ ছিল, $6$ দিয়ে ভাগ করায় সেটি বাদ পড়েনি বলে বাড়তি এক বার গোনা হয়েছে। সব সময় $2, 3, 5, 7, \ldots$ এই মৌলিক সংখ্যা দিয়ে ভাগ করো।
:::

### গ.সা.গু. ও ল.সা.গু.-এর সম্পর্ক (পাঠ্যবই ১.১০)

<div style="break-inside:avoid">

$10$ ও $30$ নিয়ে দেখি।

$$10 = 2\times5 \qquad\qquad 30 = 2\times3\times5$$

</div>

<div style="break-inside:avoid">

গ.সা.গু. $= 2\times5 = 10$ এবং ল.সা.গু. $= 2\times3\times5 = 30$।

$$\begin{aligned}
\text{সংখ্যা দুটির গুণফল} &= 10\times30 = 300\\
\text{গ.সা.গু.}\times\text{ল.সা.গু.} &= 10\times30 = 300
\end{aligned}$$

</div>

<div style="break-inside:avoid">

এখানে ছোট সংখ্যাটি বড়টিকে ভাগ করে, তাই মিলটা সহজেই চোখে পড়ে। $12$ ও $30$-এর বেলায়ও কি মেলে? গ.সা.গু. $6$, ল.সা.গু. $60$। $6\times60=360$ এবং $12\times30=360$। মিলেছে!

::: fig চিত্র: $12$ ও $30$-এর মৌলিক গুণনীয়ক
<svg viewBox="0 0 390 204" width="380" class="anim">
<ellipse cx="135" cy="100" rx="105" ry="68" class="fillA sA s1"/>
<ellipse cx="255" cy="100" rx="105" ry="68" class="fillC sC s2"/>
<path d="M195 44.20 A105 68 0 0 1 195 155.80 A105 68 0 0 1 195 44.20 Z" class="fillB sB s3"/>
<text x="100" y="22" class="bn tA s1" text-anchor="middle">12 = 2 × 2 × 3</text>
<text x="290" y="22" class="bn tC s2" text-anchor="middle">30 = 2 × 3 × 5</text>
<text x="85" y="105" class="num s1" text-anchor="middle">2</text>
<text x="305" y="105" class="num s2" text-anchor="middle">5</text>
<text x="195" y="85" class="num b s3" text-anchor="middle">2</text>
<text x="195" y="120" class="num b s3" text-anchor="middle">3</text>
<line x1="195" y1="142" x2="195" y2="178" pathLength="1" class="draw thin sB s4"/>
<text x="195" y="194" class="bn tB s4" text-anchor="middle">মাঝেরটুকু গ.সা.গু. = 6; পুরো ছবি ল.সা.গু. = 60</text>
</svg>
:::

</div>

**কেন মেলে?** ছবিতে দেখো, মাঝের অংশটি ($2$ ও $3$) দুই সংখ্যাতেই আছে। $12\times30$ গুণ করলে মাঝের অংশ **দুই বার** আসে, দুই পাশের অংশ এক বার করে। আবার ল.সা.গু.-তে পুরো ছবিটি এক বার আছে, আর গ.সা.গু.-তে মাঝের অংশ আরও এক বার। দুটি গুণ করলেও মাঝের অংশ দুই বার, পাশের অংশ এক বার। তাই গুণফল সমান।

::: formula সম্পর্ক (শুধু দুটি সংখ্যার জন্য)
$$\text{দুটি সংখ্যার গুণফল} = \text{গ.সা.গু.}\times\text{ল.সা.গু.}$$

<div style="break-inside:avoid">

এখান থেকে, একটি সংখ্যা জানা থাকলে

$$\text{অপর সংখ্যা} = \frac{\text{গ.সা.গু.}\times\text{ল.সা.গু.}}{\text{একটি সংখ্যা}}$$

</div>

:::

::: example অতিরিক্ত উদাহরণ: অপর সংখ্যা বের করা
দুটি সংখ্যার গ.সা.গু. $8$ ও ল.সা.গু. $120$। একটি সংখ্যা $24$ হলে অপরটি কত?

::: sol
সংখ্যা দুটির গুণফল $= 8\times120 = 960$

অপর সংখ্যা $= 960\div24 = 40$

যাচাই: $24=2\times2\times2\times3$ ও $40=2\times2\times2\times5$; গ.সা.গু. $2\times2\times2=8$, ল.সা.গু. $2\times2\times2\times3\times5=120$।

**উত্তর:** $40$
:::
:::

::: warn তিনটি সংখ্যায় এই সূত্র খাটে না
$4, 6, 8$-এর গুণফল $192$। কিন্তু গ.সা.গু. $2$ ও ল.সা.গু. $24$, এদের গুণফল $48$। তাই সূত্রটি শুধু **দুটি** সংখ্যার বেলায় ব্যবহার করো।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৪)
দুই অঙ্কবিশিষ্ট দুটি বা তিনটি সংখ্যার গ.সা.গু. অথবা ল.সা.গু. দ্রুত নির্ণয়ের কুইজ প্রতিযোগিতা করো।

::: sol

<div style="break-inside:avoid">

**যেভাবে খেলবে:** দুই দলে ভাগ হও। এক দল দুই অঙ্কের দুটি বা তিনটি সংখ্যা বলবে, অন্য দল $30$ সেকেন্ডে গ.সা.গু. বা ল.সা.গু. বলবে। ঠিক হলে $1$ নম্বর। নিচের নমুনা দিয়ে শুরু করতে পারো।

| সংখ্যাগুলো | গ.সা.গু. | ল.সা.গু. | দ্রুত ভাবার উপায় |
|:---:|:---:|:---:|:---|
| $12, 18$ | $6$ | $36$ | $6\times2$ ও $6\times3$ |
| $15, 25$ | $5$ | $75$ | $5\times3$ ও $5\times5$ |
| $14, 15$ | $1$ | $210$ | সহমৌলিক, তাই ল.সা.গু. = গুণফল |
| $16, 48$ | $16$ | $48$ | $48$ নিজেই $16$-এর গুণিতক |
| $24, 36$ | $12$ | $72$ | $12\times2$ ও $12\times3$ |
| $10, 15, 20$ | $5$ | $60$ | $5\times2,\ 5\times3,\ 5\times4$ |
| $12, 16, 24$ | $4$ | $48$ | $48$-ই $24$-এর প্রথম গুণিতক যা $16$ দিয়ে ভাগ যায় |
| $11, 22, 33$ | $11$ | $66$ | $11\times1,\ 11\times2,\ 11\times3$ |

</div>

প্রথম সারিটি দেখো: $12=6\times2$, $18=6\times3$, আর $2$ ও $3$ সহমৌলিক। তাই গ.সা.গু. $6$ এবং ল.সা.গু. $6\times2\times3=36$।
:::
:::

::: tip মুখে মুখে করার তিন কৌশল
- **একটি অন্যটিকে ভাগ করলে:** ছোটটি গ.সা.গু., বড়টি ল.সা.গু.।
- **সংখ্যা দুটি সহমৌলিক হলে:** গ.সা.গু. $1$, ল.সা.গু. তাদের গুণফল।
- **ল.সা.গু. দ্রুত চাইলে:** বড় সংখ্যাটির গুণিতক একে একে বলো; যেটি প্রথম অন্যগুলো দিয়েও ভাগ যায়, সেটিই উত্তর।
:::
