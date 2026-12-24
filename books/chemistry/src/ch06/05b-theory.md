### লিমিটিং বিক্রিয়ক (Limiting Reactant)

বিক্রিয়ায় যে পদার্থগুলো অংশ নেয় তারা **বিক্রিয়ক**, যেগুলো নতুন তৈরি হয় তারা **উৎপাদ**। বাস্তবে বিক্রিয়কগুলো সব সময় ঠিক মাপমতো মেশানো হয় না। তখন একটি আগে ফুরিয়ে যায়, অন্যটি পড়ে থাকে।

::: concept স্যান্ডউইচ বানানোর হিসাব
$2$ টুকরো পাউরুটি + $1$টি ডিম = $1$টি স্যান্ডউইচ। তোমার আছে $6$ টুকরো পাউরুটি ও $5$টি ডিম। কয়টি স্যান্ডউইচ হবে? পাউরুটি দিয়ে $3$টি হওয়ার পর আর এগোনো যাবে না, $2$টি ডিম পড়ে থাকবে। কতগুলো স্যান্ডউইচ হবে তা ঠিক করে দিল পাউরুটি, কারণ সেটি আগে শেষ হয়েছে।
:::

::: fig চিত্র: লিমিটিং বিক্রিয়কের দৈনন্দিন উপমা
<svg viewBox="0 0 520 176" width="520" class="anim">
<rect x="5" y="5" width="290" height="100" rx="8" class="fillGray " />
<text x="20" y="126" class="bn b small " text-anchor="start">আছে: 6 টুকরো পাউরুটি, 5টি ডিম</text>
<path d="M20 48 V30 Q15 18 29 18 H45 Q59 18 54 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<path d="M64 48 V30 Q59 18 73 18 H89 Q103 18 98 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<path d="M108 48 V30 Q103 18 117 18 H133 Q147 18 142 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<path d="M152 48 V30 Q147 18 161 18 H177 Q191 18 186 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<path d="M196 48 V30 Q191 18 205 18 H221 Q235 18 230 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<path d="M240 48 V30 Q235 18 249 18 H265 Q279 18 274 30 V48 Z" style="fill:#f0c98b;stroke:#a86f2a"/>
<ellipse cx="42" cy="78" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="42" cy="78" r="7" class="fillGold"/>
<ellipse cx="90" cy="78" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="90" cy="78" r="7" class="fillGold"/>
<ellipse cx="138" cy="78" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="138" cy="78" r="7" class="fillGold"/>
<ellipse cx="186" cy="78" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="186" cy="78" r="7" class="fillGold"/>
<ellipse cx="234" cy="78" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="234" cy="78" r="7" class="fillGold"/>
<line x1="300" y1="55" x2="340" y2="55" class="arrow s1"/>
<rect x="350" y="5" width="165" height="62" rx="8" class="fillC sC s2" />
<g class="s2"><rect x="359" y="12" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/><rect x="357" y="23" width="46" height="7" rx="3" class="fillGold"/><rect x="359" y="30" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/></g>
<g class="s2"><rect x="412" y="12" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/><rect x="410" y="23" width="46" height="7" rx="3" class="fillGold"/><rect x="412" y="30" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/></g>
<g class="s2"><rect x="465" y="12" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/><rect x="463" y="23" width="46" height="7" rx="3" class="fillGold"/><rect x="465" y="30" width="42" height="11" rx="5" style="fill:#f0c98b;stroke:#a86f2a"/></g>
<text x="432" y="60" class="bn small b s2" text-anchor="middle">3টি স্যান্ডউইচ</text>
<rect x="350" y="74" width="165" height="40" rx="8" class="fillY sN s3" />
<g class="s3"><ellipse cx="376" cy="94" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="376" cy="94" r="7" class="fillGold"/><ellipse cx="418" cy="94" rx="18" ry="14" style="fill:#fffdf5;stroke:#a9a08a"/><circle cx="418" cy="94" r="7" class="fillGold"/></g>
<text x="443" y="99" class="bn small s3" text-anchor="start">2টি বাড়তি</text>
<rect x="5" y="140" width="510" height="30" rx="8" class="fillR sR s4" />
<text x="260" y="160" class="bn b small s4" text-anchor="middle">আগে শেষ হলো পাউরুটি — পাউরুটিই এখানে "লিমিটিং"</text>
</svg>
:::

::: formula লিমিটিং বিক্রিয়ক
একাধিক বিক্রিয়কের মধ্যে যেটির পরিমাণ স্টয়কিওমিতি অনুযায়ী প্রয়োজনীয় পরিমাণের চেয়ে **কম** থাকে, তাকে **লিমিটিং বিক্রিয়ক** বলে। বিক্রিয়ায় এটিই আগে সম্পূর্ণ শেষ হয়ে যায়।
:::

::: cards লিমিটিং বিক্রিয়ক থেকে যা যা হিসাব করা হয়
- **কতটুকু বিক্রিয়া করবে**
  অন্য বিক্রিয়কটির কতটুকু খরচ হবে।
- **কতটুকু অবশিষ্ট থাকবে**
  নেওয়া পরিমাণ − খরচ হওয়া পরিমাণ।
- **কতটুকু উৎপাদ হবে**
  উৎপাদের হিসাব সব সময় লিমিটিং বিক্রিয়ক দিয়ে।
:::

::: fig চিত্র ৬.০২: এখানে ম্যাগনেসিয়াম ধাতু লিমিটিং বিক্রিয়ক
<svg viewBox="0 0 530 266" width="520" class="anim">
<rect x="5" y="28" width="215" height="190" rx="2" class="fillW " />
<text x="112" y="18" class="bn b " text-anchor="middle">বিক্রিয়ার আগে</text>
<line x1="30.0" y1="55.0" x2="60.0" y2="55.0"/><circle cx="30.0" cy="55.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="30.0" y="59.0" class="num small" text-anchor="middle">O</text><circle cx="60.0" cy="55.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="60.0" y="59.0" class="num small" text-anchor="middle">O</text>
<circle cx="110.0" cy="60.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="110.0" y="64.0" class="num small" text-anchor="middle">Mg</text>
<line x1="168.0" y1="57.0" x2="168.0" y2="87.0"/><circle cx="168.0" cy="57.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="168.0" y="61.0" class="num small" text-anchor="middle">O</text><circle cx="168.0" cy="87.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="168.0" y="91.0" class="num small" text-anchor="middle">O</text>
<circle cx="45.0" cy="110.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="45.0" y="114.0" class="num small" text-anchor="middle">Mg</text>
<line x1="94.4" y1="132.6" x2="115.6" y2="111.4"/><circle cx="94.4" cy="132.6" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="94.4" y="136.6" class="num small" text-anchor="middle">O</text><circle cx="115.6" cy="111.4" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="115.6" y="115.4" class="num small" text-anchor="middle">O</text>
<circle cx="185.0" cy="130.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="185.0" y="134.0" class="num small" text-anchor="middle">Mg</text>
<line x1="39.4" y1="167.4" x2="60.6" y2="188.6"/><circle cx="39.4" cy="167.4" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="39.4" y="171.4" class="num small" text-anchor="middle">O</text><circle cx="60.6" cy="188.6" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="60.6" y="192.6" class="num small" text-anchor="middle">O</text>
<circle cx="135.0" cy="185.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="135.0" y="189.0" class="num small" text-anchor="middle">Mg</text>
<g class="s1"><path d="M232 112 h36 v-12 l24 22 l-24 22 v-12 h-36 z" class="fillBlue"/></g>
<rect x="305" y="28" width="210" height="190" rx="2" class="fillW s2" />
<text x="410" y="18" class="bn b s2" text-anchor="middle">বিক্রিয়ার পরে</text>
<g class="s3"><line x1="345.0" y1="48.0" x2="345.0" y2="82.0"/><circle cx="345.0" cy="48.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="345.0" y="52.0" class="num small" text-anchor="middle">Mg</text><circle cx="345.0" cy="82.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="345.0" y="86.0" class="num small" text-anchor="middle">O</text></g>
<g class="s3"><line x1="408.0" y1="60.0" x2="442.0" y2="60.0"/><circle cx="408.0" cy="60.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="408.0" y="64.0" class="num small" text-anchor="middle">Mg</text><circle cx="442.0" cy="60.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="442.0" y="64.0" class="num small" text-anchor="middle">O</text></g>
<g class="s4"><line x1="333.0" y1="165.0" x2="367.0" y2="165.0"/><circle cx="333.0" cy="165.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="333.0" y="169.0" class="num small" text-anchor="middle">Mg</text><circle cx="367.0" cy="165.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="367.0" y="169.0" class="num small" text-anchor="middle">O</text></g>
<g class="s4"><line x1="413.0" y1="192.0" x2="437.0" y2="168.0"/><circle cx="413.0" cy="192.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="413.0" y="196.0" class="num small" text-anchor="middle">Mg</text><circle cx="437.0" cy="168.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="437.0" y="172.0" class="num small" text-anchor="middle">O</text></g>
<g class="s5"><line x1="488.0" y1="60.0" x2="488.0" y2="90.0"/><circle cx="488.0" cy="60.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="488.0" y="64.0" class="num small" text-anchor="middle">O</text><circle cx="488.0" cy="90.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="488.0" y="94.0" class="num small" text-anchor="middle">O</text><line x1="400.0" y1="118.0" x2="430.0" y2="118.0"/><circle cx="400.0" cy="118.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="400.0" y="122.0" class="num small" text-anchor="middle">O</text><circle cx="430.0" cy="118.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="430.0" y="122.0" class="num small" text-anchor="middle">O</text></g>
<ellipse cx="488" cy="75" rx="19" ry="33" class="dash hl s6"/><ellipse cx="415" cy="118" rx="33" ry="19" class="dash hl s6"/>
<text x="484" y="150" class="bn b tB small s6" text-anchor="middle">উদ্বৃত্ত</text>
<text x="484" y="166" class="bn b tB small s6" text-anchor="middle">2টি O₂</text>
<circle cx="24.0" cy="244.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="24.0" y="248.0" class="num small" text-anchor="middle">Mg</text>
<text x="46" y="249" class="bn small " text-anchor="start">ম্যাগনেসিয়াম পরমাণু</text>
<line x1="193.0" y1="244.0" x2="223.0" y2="244.0"/><circle cx="193.0" cy="244.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="193.0" y="248.0" class="num small" text-anchor="middle">O</text><circle cx="223.0" cy="244.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="223.0" y="248.0" class="num small" text-anchor="middle">O</text>
<text x="240" y="249" class="bn small " text-anchor="start">অক্সিজেন অণু</text>
<line x1="334.0" y1="244.0" x2="368.0" y2="244.0"/><circle cx="334.0" cy="244.0" r="15" style="fill:#f7a8c4;stroke:#b5487a"/><text x="334.0" y="248.0" class="num small" text-anchor="middle">Mg</text><circle cx="368.0" cy="244.0" r="11" style="fill:#a9def0;stroke:#2f7f9c"/><text x="368.0" y="248.0" class="num small" text-anchor="middle">O</text>
<text x="386" y="249" class="bn small " text-anchor="start">ম্যাগনেসিয়াম অক্সাইড অণু</text>
</svg>
:::

::: compare লিমিটিং বিক্রিয়ক বনাম উদ্বৃত্ত বিক্রিয়ক
| বৈশিষ্ট্য | লিমিটিং বিক্রিয়ক | উদ্বৃত্ত বিক্রিয়ক |
|---|---|---|
| পরিমাণ | প্রয়োজনের চেয়ে কম | প্রয়োজনের চেয়ে বেশি |
| বিক্রিয়া শেষে | কিছুই থাকে না | কিছুটা পড়ে থাকে |
| উৎপাদের পরিমাণ | এটিই ঠিক করে | ঠিক করে না |
| আরও যোগ করলে | উৎপাদ বাড়ে | উৎপাদ বাড়ে না |
| উৎপাদের হিসাবে | ব্যবহার করা হয় | ব্যবহার করা হয় না |
| চিত্র ৬.০২ এ | $\mathrm{Mg}$ | $\mathrm{O_2}$ |
:::

::: steps লিমিটিং বিক্রিয়ক চেনার ধাপ
1. **সমীকরণ:** সমতাযুক্ত সমীকরণ লিখে বিক্রিয়কগুলোর নিচে অনুপাত (কণা, মোল বা ভর) বসাও।
2. **দরকার কত:** প্রথম বিক্রিয়কের পুরোটার জন্য দ্বিতীয়টি কত লাগবে, ঐকিক নিয়মে বের করো।
3. **তুলনা:** দ্বিতীয়টি দরকারের চেয়ে কম থাকলে **দ্বিতীয়টি** লিমিটিং, বেশি থাকলে **প্রথমটি** লিমিটিং। ঠিক সমান হলে দুটিই একসাথে শেষ হয়, কোনোটি উদ্বৃত্ত থাকে না।
4. **বাকি হিসাব:** লিমিটিং বিক্রিয়ক ধরে উৎপাদ ও অবশিষ্ট বের করো।
:::

### পাঠ্যবইয়ের উদাহরণ: লিমিটিং বিক্রিয়ক

::: example উদাহরণ: সমস্যা ১ (পাঠ্যবই পৃষ্ঠা ১৩৩)
$4$টি ম্যাগনেসিয়াম পরমাণুর সাথে $4$টি অক্সিজেন অণু মেশানো হলো। কোনটি লিমিটিং বিক্রিয়ক? যদি $70$টি $\mathrm{Mg}$ পরমাণুর সাথে $30$টি $\mathrm{O_2}$ অণু মেশানো হতো, তবে কোনটি লিমিটিং হতো?

::: sol
$$\underset{2\times6.023\times10^{23}\text{টি}}{\mathrm{2Mg}} + \underset{6.023\times10^{23}\text{টি}}{\mathrm{O_2}} \longrightarrow \underset{2\times6.023\times10^{23}\text{টি}}{\mathrm{2MgO}}$$

অর্থাৎ প্রতি $2$টি $\mathrm{Mg}$ পরমাণুর জন্য $1$টি $\mathrm{O_2}$ অণু লাগে।

**প্রথম ক্ষেত্র:** $4$টি $\mathrm{Mg}$ এর জন্য দরকার $\dfrac{4}{2}=2$টি $\mathrm{O_2}$। আছে $4$টি, তাই উদ্বৃত্ত $4-2=2$টি $\mathrm{O_2}$। $\mathrm{Mg}$ পুরোটা শেষ হয়ে যায়।

**উত্তর:** $\mathrm{Mg}$ লিমিটিং বিক্রিয়ক।

**দ্বিতীয় ক্ষেত্র:** $70$টি $\mathrm{Mg}$ এর জন্য দরকার $\dfrac{70}{2}=35$টি $\mathrm{O_2}$। আছে মাত্র $30$টি, অর্থাৎ কম।

::: fig চিত্র: $70$টি $\mathrm{Mg}$ পরমাণুর জন্য $\mathrm{O_2}$ অণু কত দরকার, কত আছে
<svg viewBox="0 0 500 80" width="440" class="anim">
<rect x="150" y="10" width="280" height="24" rx="3" class="fillB sB s1" /><text x="438" y="27" class="bn b small s1" text-anchor="start">35টি</text><text x="142" y="27" class="bn small s1" text-anchor="end">O₂ দরকার</text>
<rect x="150" y="44" width="240" height="24" rx="3" class="fillBlue s2" /><text x="398" y="61" class="bn b small s2" text-anchor="start">30টি</text><text x="142" y="61" class="bn small s2" text-anchor="end">O₂ আছে</text>
<line x1="430" y1="6" x2="430" y2="74" class="dash hl s3"/>
<text x="438" y="61" class="bn small tB b s3" text-anchor="start">5টি কম</text>
</svg>
:::

**উত্তর:** $\mathrm{O_2}$ লিমিটিং বিক্রিয়ক।
:::
:::

$30$টি $\mathrm{O_2}$ অণু $60$টি $\mathrm{Mg}$ পরমাণুর সাথে বিক্রিয়া করবে, তাই দ্বিতীয় ক্ষেত্রে $70-60=10$টি $\mathrm{Mg}$ পরমাণু উদ্বৃত্ত থাকবে।

::: example উদাহরণ: সমস্যা ২ (পাঠ্যবই পৃষ্ঠা ১৩৪)
$5$ গ্রাম হাইড্রোজেন গ্যাসের সাথে $75$ গ্রাম ক্লোরিন গ্যাস মেশানো হলো। কোনটি লিমিটিং বিক্রিয়ক? বিক্রিয়া শেষে কোন বিক্রিয়ক কতটুকু উদ্বৃত্ত থাকবে?

::: sol
**দেওয়া আছে:** $\mathrm{H_2}$ $=5\,\mathrm{g}$, $\mathrm{Cl_2}$ $=75\,\mathrm{g}$; পারমাণবিক ভর $\mathrm{H}$ $=1$, $\mathrm{Cl}$ $=35.5$।

$$\underset{2\,\mathrm{g}}{\mathrm{H_2}} + \underset{2\times35.5=71\,\mathrm{g}}{\mathrm{Cl_2}} \longrightarrow \underset{2\times36.5=73\,\mathrm{g}}{\mathrm{2HCl}}$$

$2\,\mathrm{g}$ $\mathrm{H_2}$ এর জন্য দরকার $71\,\mathrm{g}$ $\mathrm{Cl_2}$

$5\,\mathrm{g}$ $\mathrm{H_2}$ এর জন্য দরকার $\dfrac{71\times5}{2}=177.5\,\mathrm{g}$ $\mathrm{Cl_2}$

কিন্তু আছে $75\,\mathrm{g}$, যা $177.5\,\mathrm{g}$ এর চেয়ে কম।

**উত্তর:** $\mathrm{Cl_2}$ লিমিটিং বিক্রিয়ক; $\mathrm{H_2}$ উদ্বৃত্ত থাকবে। কতটুকু থাকবে, তা ঠিক পরের "নিজে করো" অংশে বের করা হলো ($2.89\,\mathrm{g}$)।
:::
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ১৩৪)
উপরের উদাহরণে কতটুকু $\mathrm{H_2}$ অবশিষ্ট থাকবে?

::: sol
লিমিটিং বিক্রিয়ক $\mathrm{Cl_2}$, তাই হিসাব শুরু হবে $75\,\mathrm{g}$ $\mathrm{Cl_2}$ থেকে।

$71\,\mathrm{g}$ $\mathrm{Cl_2}$ বিক্রিয়া করে $2\,\mathrm{g}$ $\mathrm{H_2}$ এর সাথে

$75\,\mathrm{g}$ $\mathrm{Cl_2}$ বিক্রিয়া করে $\dfrac{2\times75}{71}=2.11\,\mathrm{g}$ $\mathrm{H_2}$ এর সাথে

$$\text{অবশিষ্ট } \mathrm{H_2} = 5-2.11 = 2.89\,\mathrm{g}$$

মোলে লিখলে $\dfrac{2.89}{2}\approx1.44$ মোল।

**উত্তর:** $2.89$ গ্রাম (প্রায় $1.44$ মোল) $\mathrm{H_2}$ অবশিষ্ট থাকবে।
:::
:::

::: fig চিত্র: $5\,\mathrm{g}$ $\mathrm{H_2}$ ও $75\,\mathrm{g}$ $\mathrm{Cl_2}$ — কতটুকু বিক্রিয়া করে, কতটুকু থাকে (দুটি বারের স্কেল আলাদা)
<svg viewBox="0 0 430 202" width="430" class="anim">
<text x="98" y="62" class="num b big " text-anchor="end">H₂</text>
<rect x="110" y="36" width="126.8" height="44" rx="2" class="fillC sC s3" />
<rect x="236.8" y="36" width="173.2" height="44" rx="2" class="fillGray s4" />
<text x="173.38028169014086" y="55" class="bn small b s3" text-anchor="middle">বিক্রিয়া করে</text>
<text x="173.38028169014086" y="73" class="num b s3" text-anchor="middle">2.11 g</text>
<text x="323.38028169014086" y="55" class="bn small b s4" text-anchor="middle">অবশিষ্ট</text>
<text x="323.38028169014086" y="73" class="num b s4" text-anchor="middle">2.89 g</text>
<line x1="110" y1="26" x2="410" y2="26" class="arrow2"/>
<text x="260.0" y="17" class="bn small " text-anchor="middle">মিশ্রণে আছে 5 g</text>
<text x="98" y="142" class="num b big " text-anchor="end">Cl₂</text>
<rect x="110" y="116" width="300" height="44" rx="2" class="fillW dash s1" />
<rect x="110" y="116" width="126.8" height="44" rx="2" class="fillC sC s2" />
<text x="173.38028169014086" y="135" class="bn small b s2" text-anchor="middle">আছে (সবটুকু শেষ)</text>
<text x="173.38028169014086" y="153" class="num b s2" text-anchor="middle">75 g</text>
<text x="323.38028169014086" y="135" class="bn small b s2" text-anchor="middle">ঘাটতি</text>
<text x="323.38028169014086" y="153" class="num b s2" text-anchor="middle">102.5 g</text>
<line x1="110" y1="172" x2="410" y2="172" class="arrow2 s1"/>
<text x="260.0" y="192" class="bn small s1" text-anchor="middle">5 g H₂ এর জন্য দরকার 177.5 g</text>
<line x1="236.8" y1="82" x2="236.8" y2="114" class="dash hl s3"/>
<text x="244.7605633802817" y="102" class="bn small tB s3" text-anchor="start">Cl₂ শেষ, বিক্রিয়া বন্ধ</text>
</svg>
:::

::: warn "যার ভর কম সে-ই লিমিটিং" — ভুল ধারণা
এখানে $\mathrm{H_2}$ মাত্র $5\,\mathrm{g}$, $\mathrm{Cl_2}$ $75\,\mathrm{g}$; তবু লিমিটিং হলো $\mathrm{Cl_2}$। তুলনা করতে হবে **আছে কত** আর **দরকার কত**, দুটি বিক্রিয়কের ভর নয়। একইভাবে চিত্র ৬.০২ এ দুটি বিক্রিয়কের কণা সমান ($4$টি করে), তবু একটি আগে শেষ হয়।
:::

::: example বাড়তি উদাহরণ ১: উৎপাদ ও অবশিষ্ট একসাথে
$6$ গ্রাম কার্বনকে $20$ গ্রাম অক্সিজেনে পোড়ানো হলো। লিমিটিং বিক্রিয়ক কোনটি? কত গ্রাম $\mathrm{CO_2}$ হবে এবং কী অবশিষ্ট থাকবে?

::: sol
$$\underset{12\,\mathrm{g}}{\mathrm{C(s)}} + \underset{32\,\mathrm{g}}{\mathrm{O_2(g)}} \longrightarrow \underset{44\,\mathrm{g}}{\mathrm{CO_2(g)}}$$

$6\,\mathrm{g}$ $\mathrm{C}$ এর জন্য দরকার $\dfrac{32\times6}{12}=16\,\mathrm{g}$ $\mathrm{O_2}$। আছে $20\,\mathrm{g}$, অর্থাৎ বেশি; তাই $\mathrm{C}$ লিমিটিং।

উৎপন্ন $\mathrm{CO_2}$ $=\dfrac{44\times6}{12}=22\,\mathrm{g}$

অবশিষ্ট $\mathrm{O_2}$ $=20-16=4\,\mathrm{g}$

**যাচাই:** আগে $6+20=26\,\mathrm{g}$, পরে $22+4=26\,\mathrm{g}$।

**উত্তর:** $\mathrm{C}$ লিমিটিং; $22\,\mathrm{g}$ $\mathrm{CO_2}$ হয়, $4\,\mathrm{g}$ $\mathrm{O_2}$ অবশিষ্ট থাকে।
:::
:::

::: example বাড়তি উদাহরণ ২: মোলে তুলনা
$4$ গ্রাম $\mathrm{H_2}$ ও $24$ গ্রাম $\mathrm{O_2}$ থেকে সর্বোচ্চ কত গ্রাম পানি হতে পারে?

::: sol
$$\mathrm{2H_2(g) + O_2(g) \longrightarrow 2H_2O(l)}$$

$\mathrm{H_2}$ $=\dfrac{4}{2}=2$ মোল, $\mathrm{O_2}$ $=\dfrac{24}{32}=0.75$ মোল।

$2$ মোল $\mathrm{H_2}$ এর জন্য দরকার $1$ মোল $\mathrm{O_2}$, আছে $0.75$ মোল। তাই $\mathrm{O_2}$ লিমিটিং।

$1$ মোল $\mathrm{O_2}$ থেকে হয় $2$ মোল পানি, অতএব $0.75$ মোল থেকে হয় $1.5$ মোল পানি $=1.5\times18=27\,\mathrm{g}$।

**উত্তর:** $27$ গ্রাম পানি।
:::
:::

::: tip দ্রুত চেনার কৌশল
প্রতিটি বিক্রিয়কের **মোল সংখ্যাকে তার সহগ দিয়ে ভাগ** করো। যার ভাগফল ছোট, সেটিই লিমিটিং। বাড়তি উদাহরণ ২ এ $\mathrm{H_2}$: $\dfrac22=1$, $\mathrm{O_2}$: $\dfrac{0.75}{1}=0.75$; তাই $\mathrm{O_2}$ লিমিটিং।
:::
