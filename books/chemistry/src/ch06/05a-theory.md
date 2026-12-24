## ৬.৫ স্টয়কিওমিতি, লিমিটিং বিক্রিয়ক ও উৎপাদের শতকরা পরিমাণ

সমতাযুক্ত সমীকরণ লিখতে শিখেছ। এবার সেই সমীকরণকে কাজে লাগানোর পালা: কতটুকু বিক্রিয়ক নিলে কতটুকু উৎপাদ পাবে, কোন বিক্রিয়ক আগে ফুরাবে, আর বাস্তবে হিসাবের চেয়ে কম পেলে তা শতকরায় কীভাবে লিখবে।

### মোল এবং রাসায়নিক সমীকরণ: স্টয়কিওমিতি

::: concept সমীকরণ হলো রান্নার রেসিপি
রেসিপিতে লেখা থাকে "২ কাপ চাল, ১ কাপ ডাল"। ৬ কাপ চাল নিলে ডাল লাগবে ৩ কাপ; অনুপাত বদলায় না। সমতাযুক্ত সমীকরণও এমন একটি রেসিপি। $\mathrm{2Mg + O_2 \longrightarrow 2MgO}$ বলছে, ২ ভাগ $\mathrm{Mg}$ এর জন্য ১ ভাগ $\mathrm{O_2}$ চাই। তবে এই "ভাগ" মাপা হয় **মোলে**, গ্রামে নয়।
:::

::: formula স্টয়কিওমিতি (Stoichiometry)
রসায়নের যে শাখায় বিক্রিয়কের পরিমাণ থেকে উৎপাদের পরিমাণ, আবার উৎপাদের পরিমাণ থেকে বিক্রিয়কের পরিমাণ হিসাব করা হয়, তাকে **স্টয়কিওমিতি** বলে।

কোনো বিক্রিয়ার সমতাযুক্ত সমীকরণ থেকে মোল, কণার সংখ্যা ও ভরের যেসব তথ্য লেখা যায়, সেগুলোই **ঐ বিক্রিয়ার স্টয়কিওমিতি**।
:::

ম্যাগনেসিয়াম ও অক্সিজেনের বিক্রিয়ার নিচে তিন সারি তথ্য লেখা যায়। পারমাণবিক ভর $\mathrm{Mg}$ = $24$, $\mathrm{O}$ = $16$।

::: fig চিত্র: একটি সমীকরণ, তিন রকম তথ্য — মোল, কণার সংখ্যা ও ভর
<svg viewBox="0 0 545 274" width="520" class="anim">
<text x="150" y="28" class="num b big " text-anchor="middle">2Mg(s)</text>
<text x="225" y="28" class="num b big " text-anchor="middle">+</text>
<text x="300" y="28" class="num b big " text-anchor="middle">O₂(g)</text>
<line x1="348" y1="23" x2="392" y2="23" class="arrow "/>
<text x="465" y="28" class="num b big " text-anchor="middle">2MgO(s)</text>
<rect x="4" y="46" width="80" height="50" rx="8" class="fillY sN s1" />
<text x="44" y="76" class="bn b small s1" text-anchor="middle">মোল</text>
<rect x="91.0" y="46" width="118" height="50" rx="8" class="fillR sR s1" />
<text x="150" y="67" class="bn b small s1" text-anchor="middle">2 মোল</text>
<text x="150" y="87" class="bn small s1" text-anchor="middle">Mg পরমাণু</text>
<rect x="241.0" y="46" width="118" height="50" rx="8" class="fillA sA s1" />
<text x="300" y="67" class="bn b small s1" text-anchor="middle">1 মোল</text>
<text x="300" y="87" class="bn small s1" text-anchor="middle">O₂ অণু</text>
<rect x="396.0" y="46" width="138" height="50" rx="8" class="fillC sC s1" />
<text x="465" y="67" class="bn b small s1" text-anchor="middle">2 মোল</text>
<text x="465" y="87" class="bn small s1" text-anchor="middle">MgO অণু</text>
<rect x="4" y="108" width="80" height="50" rx="8" class="fillY sN s2" />
<text x="44" y="138" class="bn b small s2" text-anchor="middle">কণার সংখ্যা</text>
<rect x="91.0" y="108" width="118" height="50" rx="8" class="fillR sR s2" />
<text x="150" y="129" class="bn b small s2" text-anchor="middle">2×6.023×10²³</text>
<text x="150" y="149" class="bn small s2" text-anchor="middle">টি Mg পরমাণু</text>
<rect x="241.0" y="108" width="118" height="50" rx="8" class="fillA sA s2" />
<text x="300" y="129" class="bn b small s2" text-anchor="middle">6.023×10²³</text>
<text x="300" y="149" class="bn small s2" text-anchor="middle">টি O₂ অণু</text>
<rect x="396.0" y="108" width="138" height="50" rx="8" class="fillC sC s2" />
<text x="465" y="129" class="bn b small s2" text-anchor="middle">2×6.023×10²³</text>
<text x="465" y="149" class="bn small s2" text-anchor="middle">টি MgO অণু</text>
<rect x="4" y="170" width="80" height="50" rx="8" class="fillY sN s3" />
<text x="44" y="200" class="bn b small s3" text-anchor="middle">ভর</text>
<rect x="91.0" y="170" width="118" height="50" rx="8" class="fillR sR s3" />
<text x="150" y="191" class="bn b small s3" text-anchor="middle">2×24 = 48 g</text>
<text x="150" y="211" class="bn small s3" text-anchor="middle">Mg</text>
<rect x="241.0" y="170" width="118" height="50" rx="8" class="fillA sA s3" />
<text x="300" y="191" class="bn b small s3" text-anchor="middle">1×32 = 32 g</text>
<text x="300" y="211" class="bn small s3" text-anchor="middle">O₂</text>
<rect x="396.0" y="170" width="138" height="50" rx="8" class="fillC sC s3" />
<text x="465" y="191" class="bn b small s3" text-anchor="middle">2×40 = 80 g</text>
<text x="465" y="211" class="bn small s3" text-anchor="middle">MgO</text>
<rect x="92" y="238" width="448" height="30" rx="8" class="fillGold nostroke s4" />
<text x="316" y="258" class="bn b small s4" text-anchor="middle">48 g + 32 g = 80 g — ভরের কোনো ঘাটতি নেই</text>
</svg>
:::

| সমীকরণ থেকে যা পড়ি | $\mathrm{2Mg(s)}$ | $\mathrm{O_2(g)}$ | $\mathrm{2MgO(s)}$ |
|---|---|---|---|
| মোল | $2$ মোল | $1$ মোল | $2$ মোল |
| কণা | $2\times6.023\times10^{23}$ | $6.023\times10^{23}$ | $2\times6.023\times10^{23}$ |
| ভর | $2\times24=48\,\mathrm{g}$ | $1\times32=32\,\mathrm{g}$ | $2\times40=80\,\mathrm{g}$ |

::: warn মোলের অনুপাত আর ভরের অনুপাত এক নয়
$\mathrm{Mg}$ ও $\mathrm{O_2}$ এর মোল অনুপাত $2:1$, কিন্তু ভরের অনুপাত $48:32=3:2$। তাই "$2\,\mathrm{g}$ $\mathrm{Mg}$ এর জন্য $1\,\mathrm{g}$ $\mathrm{O_2}$" লেখা ভুল। আবার মোল সংখ্যা দুই পাশে সমান না-ও হতে পারে (এখানে $3$ মোল থেকে $2$ মোল), কিন্তু মোট ভর সব সময় সমান: $48+32=80$।
:::

### গ্যাস থাকলে আয়তনেও হিসাব চলে

::: formula গ্যাসীয় বিক্রিয়ক ও উৎপাদ
প্রমাণ অবস্থায় যেকোনো গ্যাসের $1$ মোলের আয়তন $22.4$ লিটার। তাই গ্যাসের ক্ষেত্রে সমীকরণের নিচে মোলের বদলে আয়তনও লেখা যায়:

$$\text{গ্যাসের আয়তন} = \text{মোল সংখ্যা}\times 22.4\ \text{লিটার}$$
:::

::: fig চিত্র: $\mathrm{N_2(g) + 3H_2(g) \longrightarrow 2NH_3(g)}$ বিক্রিয়ায় আয়তনের অনুপাত (প্রমাণ অবস্থা)
<svg viewBox="0 0 460 142" width="440" class="anim">
<rect x="20" y="40" width="46" height="46" rx="4" class="fillD sD s1" /><text x="43" y="68" class="num small s1" text-anchor="middle">22.4 L</text>
<text x="92" y="68" class="num b big s2" text-anchor="middle">+</text>
<rect x="115" y="40" width="46" height="46" rx="4" class="fillGray s2" /><text x="138" y="68" class="num small s2" text-anchor="middle">22.4 L</text>
<rect x="165" y="40" width="46" height="46" rx="4" class="fillGray s2" /><text x="188" y="68" class="num small s2" text-anchor="middle">22.4 L</text>
<rect x="215" y="40" width="46" height="46" rx="4" class="fillGray s2" /><text x="238" y="68" class="num small s2" text-anchor="middle">22.4 L</text>
<line x1="275" y1="63" x2="335" y2="63" class="arrow s3"/>
<rect x="350" y="40" width="46" height="46" rx="4" class="fillC sC s4" /><text x="373" y="68" class="num small s4" text-anchor="middle">22.4 L</text>
<rect x="400" y="40" width="46" height="46" rx="4" class="fillC sC s4" /><text x="423" y="68" class="num small s4" text-anchor="middle">22.4 L</text>
<text x="43" y="24" class="bn b small s1" text-anchor="middle">1 মোল N₂</text>
<text x="188" y="24" class="bn b small s2" text-anchor="middle">3 মোল H₂</text>
<text x="398" y="24" class="bn b small s4" text-anchor="middle">2 মোল NH₃</text>
<text x="43" y="108" class="num s1" text-anchor="middle">22.4 L</text>
<text x="188" y="108" class="num s2" text-anchor="middle">67.2 L</text>
<text x="398" y="108" class="num s4" text-anchor="middle">44.8 L</text>
<text x="43" y="132" class="bn tD s5" text-anchor="middle">1 ভাগ</text>
<text x="188" y="132" class="bn tB s5" text-anchor="middle">3 ভাগ</text>
<text x="398" y="132" class="bn tC s5" text-anchor="middle">2 ভাগ</text>
</svg>
:::

একই তাপমাত্রা ও চাপে গ্যাসগুলোর **আয়তনের অনুপাত = মোল অনুপাত** ($1:3:2$)। কঠিন বা তরল পদার্থে $22.4$ লিটার বসানো যাবে না।

### হিসাবের চার ধাপ

::: fig চিত্র: স্টয়কিওমিতি হিসাবের ধাপ — $5\,\mathrm{g}$ $\mathrm{Mg}$ এর জন্য কত গ্রাম $\mathrm{O_2}$?
<svg viewBox="0 0 500 260" width="460" class="anim">
<rect x="50" y="8" width="400" height="46" rx="8" class="fillA sA s1" />
<circle cx="74" cy="31" r="14" class="fillW s1"/>
<text x="74" y="36" class="bn b s1" text-anchor="middle">১</text>
<text x="100" y="37" class="bn b s1" text-anchor="start">সমতাযুক্ত সমীকরণ</text>
<text x="438" y="37" class="bn small s1" text-anchor="end">2Mg + O₂ → 2MgO</text>
<line x1="250" y1="55" x2="250" y2="72" class="arrow s2"/>
<rect x="50" y="74" width="400" height="46" rx="8" class="fillB sB s3" />
<circle cx="74" cy="97" r="14" class="fillW s3"/>
<text x="74" y="102" class="bn b s3" text-anchor="middle">২</text>
<text x="100" y="103" class="bn b s3" text-anchor="start">মোল অনুপাত</text>
<text x="438" y="103" class="bn small s3" text-anchor="end">2 মোল : 1 মোল : 2 মোল</text>
<line x1="250" y1="121" x2="250" y2="138" class="arrow s4"/>
<rect x="50" y="140" width="400" height="46" rx="8" class="fillC sC s5" />
<circle cx="74" cy="163" r="14" class="fillW s5"/>
<text x="74" y="168" class="bn b s5" text-anchor="middle">৩</text>
<text x="100" y="169" class="bn b s5" text-anchor="start">ভর বা আয়তনে বদল</text>
<text x="438" y="169" class="bn small s5" text-anchor="end">48 g : 32 g : 80 g</text>
<line x1="250" y1="187" x2="250" y2="204" class="arrow s6"/>
<rect x="50" y="206" width="400" height="46" rx="8" class="fillD sD s7" />
<circle cx="74" cy="229" r="14" class="fillW s7"/>
<text x="74" y="234" class="bn b s7" text-anchor="middle">৪</text>
<text x="100" y="235" class="bn b s7" text-anchor="start">ঐকিক নিয়ম</text>
<text x="438" y="235" class="bn small s7" text-anchor="end">5 g Mg → 32×5/48 = 3.33 g O₂</text>
</svg>
:::

::: steps যেকোনো স্টয়কিওমিতি সমস্যার সমাধান
1. **সমীকরণ লেখো:** বিক্রিয়ার সমীকরণ লিখে সমতা করো। সমতা ভুল হলে পরের সব হিসাব ভুল।
2. **মোল বসাও:** প্রশ্নে যে দুটি পদার্থের কথা আছে, তাদের নিচে সহগ অনুযায়ী মোল লেখো।
3. **প্রশ্নের এককে নাও:** ভর চাইলে মোল × আণবিক ভর, গ্যাসের আয়তন চাইলে মোল × $22.4$ লিটার, কণা চাইলে মোল × $6.023\times10^{23}$।
4. **ঐকিক নিয়ম:** যা **দেওয়া আছে** তা বাম পাশে, যা **বের করতে হবে** তা ডান পাশে রেখে হিসাব করো।
:::

### পাঠ্যবইয়ের উদাহরণ

::: example উদাহরণ: সমস্যা ১ (পাঠ্যবই পৃষ্ঠা ১৩১)
$5$ গ্রাম ম্যাগনেসিয়াম সম্পূর্ণরূপে ম্যাগনেসিয়াম অক্সাইডে পরিণত হতে কত গ্রাম অক্সিজেনের সাথে বিক্রিয়া করে?

::: sol
**দেওয়া আছে:** $\mathrm{Mg}$ এর ভর $=5\,\mathrm{g}$। **নির্ণেয়:** $\mathrm{O_2}$ এর ভর।

$$\underset{48\,\mathrm{g}}{\mathrm{2Mg(s)}} + \underset{32\,\mathrm{g}}{\mathrm{O_2(g)}} \longrightarrow \underset{80\,\mathrm{g}}{\mathrm{2MgO(s)}}$$

$48\,\mathrm{g}$ $\mathrm{Mg}$ বিক্রিয়া করে $32\,\mathrm{g}$ $\mathrm{O_2}$ এর সাথে

$1\,\mathrm{g}$ $\mathrm{Mg}$ বিক্রিয়া করে $\dfrac{32}{48}\,\mathrm{g}$ $\mathrm{O_2}$ এর সাথে

$5\,\mathrm{g}$ $\mathrm{Mg}$ বিক্রিয়া করে $\dfrac{32\times5}{48} = 3.33\,\mathrm{g}$ $\mathrm{O_2}$ এর সাথে

**উত্তর:** $3.33$ গ্রাম অক্সিজেন।
:::
:::

::: example উদাহরণ: সমস্যা ২ (পাঠ্যবই পৃষ্ঠা ১৩১)
প্রয়োজনমতো অক্সিজেন দিলে $2$ গ্রাম ম্যাগনেসিয়াম থেকে কত গ্রাম ম্যাগনেসিয়াম অক্সাইড উৎপন্ন হয়?

::: sol
**দেওয়া আছে:** $\mathrm{Mg}$ এর ভর $=2\,\mathrm{g}$। **নির্ণেয়:** $\mathrm{MgO}$ এর ভর।

$$\mathrm{2Mg(s) + O_2(g) \longrightarrow 2MgO(s)}$$

$48\,\mathrm{g}$ $\mathrm{Mg}$ থেকে উৎপন্ন হয় $80\,\mathrm{g}$ $\mathrm{MgO}$

$1\,\mathrm{g}$ $\mathrm{Mg}$ থেকে উৎপন্ন হয় $\dfrac{80}{48}\,\mathrm{g}$ $\mathrm{MgO}$

$2\,\mathrm{g}$ $\mathrm{Mg}$ থেকে উৎপন্ন হয় $\dfrac{80\times2}{48}=3.33\,\mathrm{g}$ $\mathrm{MgO}$

**উত্তর:** $3.33$ গ্রাম $\mathrm{MgO}$।
:::
:::

::: example উদাহরণ: সমস্যা ৩ (পাঠ্যবই পৃষ্ঠা ১৩১)
প্রয়োজনমতো ম্যাগনেসিয়াম থাকলে $10$ গ্রাম ম্যাগনেসিয়াম অক্সাইড তৈরি করতে কত গ্রাম অক্সিজেন লাগে?

::: sol
**দেওয়া আছে:** $\mathrm{MgO}$ এর ভর $=10\,\mathrm{g}$। **নির্ণেয়:** $\mathrm{O_2}$ এর ভর। এবার উৎপাদ থেকে বিক্রিয়কে ফিরছি।

$$\mathrm{2Mg(s) + O_2(g) \longrightarrow 2MgO(s)}$$

$80\,\mathrm{g}$ $\mathrm{MgO}$ উৎপন্ন হয় $32\,\mathrm{g}$ $\mathrm{O_2}$ থেকে

$1\,\mathrm{g}$ $\mathrm{MgO}$ উৎপন্ন হয় $\dfrac{32}{80}\,\mathrm{g}$ $\mathrm{O_2}$ থেকে

$10\,\mathrm{g}$ $\mathrm{MgO}$ উৎপন্ন হয় $\dfrac{32\times10}{80}=4\,\mathrm{g}$ $\mathrm{O_2}$ থেকে

**উত্তর:** $4$ গ্রাম অক্সিজেন।
:::
:::

::: example উদাহরণ: সমস্যা ৪ (পাঠ্যবই পৃষ্ঠা ১৩২)
$5$টি $\mathrm{N_2}$ অণু থেকে কতটি $\mathrm{NH_3}$ অণু উৎপন্ন হবে?

::: sol
$$\underset{6.023\times10^{23}\text{টি}}{\mathrm{N_2(g)}} + \underset{3\times6.023\times10^{23}\text{টি}}{\mathrm{3H_2(g)}} \longrightarrow \underset{2\times6.023\times10^{23}\text{টি}}{\mathrm{2NH_3(g)}}$$

$6.023\times10^{23}$টি $\mathrm{N_2}$ অণু থেকে উৎপন্ন হয় $2\times6.023\times10^{23}$টি $\mathrm{NH_3}$ অণু

$1$টি $\mathrm{N_2}$ অণু থেকে উৎপন্ন হয় $\dfrac{2\times6.023\times10^{23}}{6.023\times10^{23}}=2$টি $\mathrm{NH_3}$ অণু

$5$টি $\mathrm{N_2}$ অণু থেকে উৎপন্ন হয় $2\times5=10$টি $\mathrm{NH_3}$ অণু

**উত্তর:** $10$টি $\mathrm{NH_3}$ অণু।
:::

::: fig চিত্র: $1$টি $\mathrm{N_2}$ ও $3$টি $\mathrm{H_2}$ অণু থেকে $2$টি $\mathrm{NH_3}$ অণু
<svg viewBox="0 0 520 200" width="520" class="anim">
<rect x="5" y="10" width="110" height="130" rx="8" class="fillD sD s1" />
<g class="s1"><line x1="44.0" y1="75.0" x2="76.0" y2="75.0"/><circle cx="44.0" cy="75.0" r="14" style="fill:#b9b4ee;stroke:#5a4fb0"/><text x="44.0" y="79.0" class="num small" text-anchor="middle">N</text><circle cx="76.0" cy="75.0" r="14" style="fill:#b9b4ee;stroke:#5a4fb0"/><text x="76.0" y="79.0" class="num small" text-anchor="middle">N</text></g>
<text x="133" y="80" class="num b big s2" text-anchor="middle">+</text>
<rect x="150" y="10" width="120" height="130" rx="8" class="fillGray s2" />
<g class="s2"><line x1="198.5" y1="40.0" x2="221.5" y2="40.0"/><circle cx="198.5" cy="40.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="198.5" y="44.0" class="num small" text-anchor="middle">H</text><circle cx="221.5" cy="40.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="221.5" y="44.0" class="num small" text-anchor="middle">H</text></g>
<g class="s2"><line x1="198.5" y1="75.0" x2="221.5" y2="75.0"/><circle cx="198.5" cy="75.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="198.5" y="79.0" class="num small" text-anchor="middle">H</text><circle cx="221.5" cy="75.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="221.5" y="79.0" class="num small" text-anchor="middle">H</text></g>
<g class="s2"><line x1="198.5" y1="110.0" x2="221.5" y2="110.0"/><circle cx="198.5" cy="110.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="198.5" y="114.0" class="num small" text-anchor="middle">H</text><circle cx="221.5" cy="110.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="221.5" y="114.0" class="num small" text-anchor="middle">H</text></g>
<line x1="280" y1="75" x2="345" y2="75" class="arrow s3"/>
<rect x="355" y="10" width="160" height="130" rx="8" class="fillC sC s4" />
<g class="s4"><line x1="397" y1="68" x2="397.0" y2="93.0"/><circle cx="397.0" cy="93.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="397.0" y="97.0" class="num small" text-anchor="middle">H</text><line x1="397" y1="68" x2="375.3" y2="55.5"/><circle cx="375.3" cy="55.5" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="375.3" y="59.5" class="num small" text-anchor="middle">H</text><line x1="397" y1="68" x2="418.7" y2="55.5"/><circle cx="418.7" cy="55.5" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="418.7" y="59.5" class="num small" text-anchor="middle">H</text><circle cx="397.0" cy="68.0" r="14" style="fill:#b9b4ee;stroke:#5a4fb0"/><text x="397.0" y="72.0" class="num small" text-anchor="middle">N</text><line x1="472" y1="68" x2="472.0" y2="93.0"/><circle cx="472.0" cy="93.0" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="472.0" y="97.0" class="num small" text-anchor="middle">H</text><line x1="472" y1="68" x2="450.3" y2="55.5"/><circle cx="450.3" cy="55.5" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="450.3" y="59.5" class="num small" text-anchor="middle">H</text><line x1="472" y1="68" x2="493.7" y2="55.5"/><circle cx="493.7" cy="55.5" r="9" style="fill:#ffffff;stroke:#7d8792"/><text x="493.7" y="59.5" class="num small" text-anchor="middle">H</text><circle cx="472.0" cy="68.0" r="14" style="fill:#b9b4ee;stroke:#5a4fb0"/><text x="472.0" y="72.0" class="num small" text-anchor="middle">N</text></g>
<text x="60" y="162" class="bn b s1" text-anchor="middle">1টি N₂ অণু</text>
<text x="210" y="162" class="bn b s2" text-anchor="middle">3টি H₂ অণু</text>
<text x="435" y="162" class="bn b s4" text-anchor="middle">2টি NH₃ অণু</text>
<text x="260" y="190" class="bn small s5" text-anchor="middle">পরমাণু গুনে মিলাও: বাম পাশে N 2টি, H 6টি; ডান পাশেও N 2টি, H 6টি</text>
</svg>
:::
:::

::: tip কণার হিসাবে শর্টকাট
অ্যাভোগেড্রো সংখ্যা লব ও হরে কাটাকাটি হয়ে যায়। তাই কণার প্রশ্নে সমীকরণের **সহগের অনুপাত** দিয়েই সরাসরি উত্তর মেলে: $1:2 = 5:10$।
:::

### নিজে করো: সমাধান

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ১৩২) — প্রথম কাজ
$6$ মোল পানি উৎপন্ন করতে কত মোল $\mathrm{O_2}$ প্রয়োজন?

::: sol
$$\mathrm{2H_2(g) + O_2(g) \longrightarrow 2H_2O(l)}$$

$2$ মোল $\mathrm{H_2O}$ উৎপন্ন করতে লাগে $1$ মোল $\mathrm{O_2}$

$6$ মোল $\mathrm{H_2O}$ উৎপন্ন করতে লাগে $\dfrac{1\times6}{2}=3$ মোল $\mathrm{O_2}$

**উত্তর:** $3$ মোল $\mathrm{O_2}$।
:::
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ১৩২) — দ্বিতীয় কাজ
প্রমাণ তাপমাত্রা ও চাপে $4$ লিটার $\mathrm{N_2}$ থেকে কত লিটার $\mathrm{NH_3}$ পাওয়া যাবে? (সব পদার্থ গ্যাসীয়)

::: sol
$$\mathrm{N_2(g) + 3H_2(g) \longrightarrow 2NH_3(g)}$$

$1$ মোল $\mathrm{N_2}$ $=22.4$ লিটার এবং $2$ মোল $\mathrm{NH_3}$ $=2\times22.4=44.8$ লিটার।

$22.4$ লিটার $\mathrm{N_2}$ থেকে পাওয়া যায় $44.8$ লিটার $\mathrm{NH_3}$

$4$ লিটার $\mathrm{N_2}$ থেকে পাওয়া যায় $\dfrac{44.8\times4}{22.4}=8$ লিটার $\mathrm{NH_3}$

**উত্তর:** $8$ লিটার $\mathrm{NH_3}$।
:::
:::

::: example বাড়তি উদাহরণ: ভর থেকে গ্যাসের আয়তন
$10$ গ্রাম $\mathrm{CaCO_3}$ কে তাপ দিলে প্রমাণ অবস্থায় কত লিটার $\mathrm{CO_2}$ পাওয়া যাবে?

::: sol
**দেওয়া আছে:** $\mathrm{CaCO_3}$ এর ভর $=10\,\mathrm{g}$; আণবিক ভর $=40+12+16\times3=100$।

$$\mathrm{CaCO_3(s)} \xrightarrow{\Delta} \mathrm{CaO(s) + CO_2(g)}$$

$1$ মোল বা $100\,\mathrm{g}$ $\mathrm{CaCO_3}$ থেকে পাওয়া যায় $1$ মোল বা $22.4\,\mathrm{L}$ $\mathrm{CO_2}$

$10\,\mathrm{g}$ $\mathrm{CaCO_3}$ থেকে পাওয়া যায় $\dfrac{22.4\times10}{100}=2.24\,\mathrm{L}$ $\mathrm{CO_2}$

**উত্তর:** $2.24$ লিটার $\mathrm{CO_2}$।
:::
:::
