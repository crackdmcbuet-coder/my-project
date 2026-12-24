## ৩.৪ নিউটনের দ্বিতীয় গতি সূত্র

প্রথম সূত্র থেকে জেনেছ, বল না থাকলে বেগ বদলায় না। তাহলে বল থাকলে বেগ *কতটুকু* বদলাবে? এই "কতটুকু"-র উত্তর দেয় দ্বিতীয় সূত্র। (পাঠ্যবইয়ে এটি অনুচ্ছেদ ৩.৬: বস্তুর গতির উপর বলের প্রভাব।)

### বল প্রয়োগ করলে কী কী ঘটে

::: fig চিত্র: বল প্রয়োগের তিন রকম প্রভাব (ওয়েব সংস্করণে একটির পর একটি দেখা যায়)
<svg viewBox="0 0 560 248" width="520" class="anim">
<rect x="5" y="5" width="176" height="238" rx="10" class="fillA sA"/>
<rect x="192" y="5" width="176" height="238" rx="10" class="fillB sB"/>
<rect x="379" y="5" width="176" height="238" rx="10" class="fillC sC"/>
<text x="93" y="30" class="bn b tA" text-anchor="middle">১. স্থির → গতিশীল</text>
<text x="280" y="30" class="bn b tB" text-anchor="middle">২. বেগ বাড়ে / কমে</text>
<text x="467" y="30" class="bn b tC" text-anchor="middle">৩. দিক বদলায়</text>
<line x1="15" y1="170" x2="171" y2="170" class=""/>
<line x1="202" y1="170" x2="358" y2="170" class=""/>
<path d="M28 62 L46 106 L34 148" style="stroke:#c98f62;stroke-width:11;fill:none;stroke-linejoin:round"/>
<path d="M27 146 L41 146 L56 160 Q58 168 50 168 L27 168 Z" class="fillBlue"/>
<circle cx="74" cy="156" r="14" class="fillW s1"/>
<polygon points="74,150 80,155 78,162 70,162 68,155" class="s1" style="fill:#333"/>
<line x1="74" y1="128" x2="118" y2="128" class="arrow thick sR s2"/>
<text x="128" y="133" class="lbl s2 tR" text-anchor="middle">F</text>
<circle cx="124" cy="156" r="14" class="fillW s3"/>
<polygon points="124,150 130,155 128,162 120,162 118,155" class="s3" style="fill:#333"/>
<line x1="140" y1="156" x2="174" y2="156" class="arrow thick sA s3"/>
<text x="156" y="146" class="lbl s3 tA" text-anchor="middle">v</text>
<text x="93" y="200" class="bn s3" text-anchor="middle">কিকের মুহূর্তের বলে</text>
<text x="93" y="222" class="bn s3" text-anchor="middle">স্থির ফুটবল ছোটে</text>
<circle cx="224" cy="86" r="9" class="fillN"/>
<line x1="225" y1="95" x2="221" y2="132" class="thick"/>
<line x1="224" y1="106" x2="250" y2="114" class="thick"/>
<line x1="221" y1="132" x2="211" y2="169" class="thick"/>
<line x1="221" y1="132" x2="236" y2="169" class="thick"/>
<line x1="250" y1="114" x2="270" y2="122" class="thick sN"/>
<rect x="268" y="112" width="66" height="32" rx="0" class="fillGold"/>
<circle cx="284" cy="157" r="12" class="fillW"/>
<circle cx="318" cy="157" r="12" class="fillW"/>
<circle cx="284" cy="157" r="2.5" class="dot"/>
<circle cx="318" cy="157" r="2.5" class="dot"/>
<line x1="262" y1="92" x2="306" y2="92" class="arrow thick sR s4"/>
<text x="317" y="97" class="lbl s4 tR" text-anchor="middle">F</text>
<line x1="204" y1="185" x2="226" y2="185" class="arrow thick sA s5"/>
<line x1="238" y1="185" x2="272" y2="185" class="arrow thick sA s6"/>
<line x1="284" y1="185" x2="332" y2="185" class="arrow thick sA s7"/>
<text x="345" y="190" class="lbl s7 tA" text-anchor="middle">v</text>
<text x="280" y="212" class="bn s7" text-anchor="middle">সামনে ঠেললে বেগ বাড়ে,</text>
<text x="280" y="232" class="bn s7" text-anchor="middle">উল্টো দিকে টানলে কমে</text>
<g transform="rotate(-21 438 142)"><rect x="431" y="112" width="14" height="66" rx="4" class="fillN sN"/><rect x="435" y="78" width="6" height="34" class="fillGray"/></g>
<line x1="543" y1="149" x2="464" y2="139" class="arrow thick sA s8"/>
<text x="536" y="167" class="lbl s8 tA" text-anchor="middle">u</text>
<circle cx="453" cy="137" r="8" class="fillRed s8"/>
<line x1="462" y1="133" x2="508" y2="115.5" class="arrow thick sR s9"/>
<text x="518" y="120" class="lbl s9 tR" text-anchor="middle">F</text>
<line x1="459" y1="127" x2="511" y2="71" class="arrow thick sC s10"/>
<text x="520" y="68" class="lbl s10 tC" text-anchor="middle">v</text>
<text x="467" y="212" class="bn s10" text-anchor="middle">ব্যাটের আঘাতে বলটি</text>
<text x="467" y="232" class="bn s10" text-anchor="middle">ভিন্ন দিকে চলে যায়</text>
</svg>
:::

| উদাহরণ | বল কতক্ষণ কাজ করে | কী বদলায় |
|:---|:---|:---|
| স্থির ফুটবলে কিক | শুধু পা ছুঁয়ে থাকার মুহূর্তটুকু | স্থির ফুটবল গতিশীল হয় |
| স্থির ঠেলাগাড়ি ঠেলা | বেশ কিছুক্ষণ | গতি পায়; ছেড়ে দিলেও কিছুক্ষণ গড়ায় |
| ব্যাট দিয়ে ক্রিকেট বলে আঘাত | খুব অল্প সময় | বেগের দিক বদলে যায় |

তিনটি ঘটনার মিল এক জায়গায়: প্রতিবারই বল **বেগের পরিবর্তন** ঘটিয়েছে। আর বেগের পরিবর্তনের হারই ত্বরণ (acceleration)। তাই এক কথায়, **বল প্রয়োগ করলে বস্তুর ত্বরণ হয়**।

::: warn বেগ থাকলেই বল আছে — এমন নয়
কিকের পরে ফুটবল পা ছেড়ে চলে গেলে পায়ের বল আর থাকে না, তবু ফুটবল ছুটতে থাকে। বল বেগকে *টিকিয়ে রাখে না*, বেগকে *বদলায়*। বেগ সমান থাকলে লব্ধি বল শূন্য।
:::

### দ্বিতীয় সূত্রের বিবৃতি

::: concept খালি ভ্যান আর বোঝাই ভ্যান
একই জোরে ঠেললে খালি ভ্যান চট করে গতি পায়, ইট-বোঝাই ভ্যান গতি পায় ধীরে। আবার একই ভ্যান দুজনে মিলে ঠেললে একজনের চেয়ে তাড়াতাড়ি গতি বাড়ে। অর্থাৎ বেগ কত দ্রুত বদলাবে তা ঠিক করে দুটি জিনিস: **বল কত** আর **ভর কত**। ভর ও বেগকে একসাথে ধরে রাখে ভরবেগ, তাই নিউটন সূত্রটি বলেছেন ভরবেগ দিয়ে।
:::

::: formula নিউটনের দ্বিতীয় সূত্র (Newton's Second Law of Motion)
বস্তুর **ভরবেগের পরিবর্তনের হার** তার উপর প্রযুক্ত বলের **সমানুপাতিক**, এবং বল যেদিকে প্রয়োগ করা হয় ভরবেগের পরিবর্তনও **সেদিকে** ঘটে।
:::

::: cards বিবৃতিটির তিনটি অংশ
- **"পরিবর্তনের হার"**
  ভরবেগ কতটা বদলাল শুধু তা নয়, প্রতি সেকেন্ডে কতটা বদলাল — সময় দিয়ে ভাগ করতে হবে।
- **"সমানুপাতিক"**
  বল দ্বিগুণ হলে ভরবেগ বদলানোর হারও দ্বিগুণ; বল অর্ধেক হলে হারও অর্ধেক।
- **"সেদিকে ঘটে"**
  বল ভেক্টর। পরিবর্তনটা হয় বলের দিকে, বস্তু আগে যেদিকেই চলুক।
:::

### সূত্র থেকে সমীকরণ: $F = ma$ প্রতিপাদন

ধরো, $m$ ভরের একটি বস্তুর আদি বেগ $u$। $F$ বল $t$ সময় ধরে কাজ করায় বেগ বদলে (বেড়ে বা কমে) হলো $v$। ভর $m$ অপরিবর্তিত।

::: fig চিত্র: $m$ ভরের ব্লকে $F$ বল $t$ সময় ধরে কাজ করলে বেগ $u$ থেকে বেড়ে $v$ হয়
<svg viewBox="0 0 540 186" width="500" class="anim">
<line x1="15" y1="130" x2="525" y2="130" class="thick"/>
<rect x="40" y="86" width="60" height="44" rx="0" class="fillGray dash"/>
<text x="70" y="114" class="lbl" text-anchor="middle">m</text>
<line x1="70" y1="70" x2="105" y2="70" class="arrow thick sA s1"/>
<text x="116" y="75" class="lbl tA s1" text-anchor="middle">u</text>
<line x1="100" y1="108" x2="150" y2="108" class="arrow thick sR s2"/>
<text x="162" y="113" class="lbl tR s2" text-anchor="middle">F</text>
<line x1="196" y1="108" x2="296" y2="108" class="dash arrow s3"/>
<text x="246" y="98" class="bn s3" text-anchor="middle">t সময় পরে</text>
<text x="246" y="34" class="bn b tC s5" text-anchor="middle">ত্বরণ a = (v − u) / t</text>
<line x1="216" y1="48" x2="276" y2="48" class="arrow thick sC s5"/>
<g><rect x="330" y="86" width="60" height="44" class="fillA sA"/><text x="360" y="114" class="lbl" text-anchor="middle">m</text><animateTransform attributeName="transform" type="translate" values="-290 0;-270 0;-247 0;-223 0;-197 0;-169 0;-139 0;-107 0;-73 0;-38 0;0 0" dur="4s" repeatCount="indefinite"/></g>
<line x1="360" y1="70" x2="430" y2="70" class="arrow thick sA s4"/>
<text x="441" y="75" class="lbl tA s4" text-anchor="middle">v</text>
<line x1="390" y1="108" x2="440" y2="108" class="arrow thick sR s4"/>
<text x="452" y="113" class="lbl tR s4" text-anchor="middle">F</text>
<text x="70" y="152" class="bn" text-anchor="middle">শুরুতে ভরবেগ</text>
<text x="70" y="174" class="lbl b" text-anchor="middle">mu</text>
<text x="360" y="152" class="bn s4" text-anchor="middle">শেষে ভরবেগ</text>
<text x="360" y="174" class="lbl b s4" text-anchor="middle">mv</text>
</svg>
:::

::: steps ধাপে ধাপে $F = ma$
1. **ভরবেগের পরিবর্তন:** শেষ ভরবেগ থেকে আদি ভরবেগ বিয়োগ করো: $m\vec{v} - m\vec{u}$।
2. **পরিবর্তনের হার:** সময় $t$ দিয়ে ভাগ করো: $\dfrac{m\vec{v}-m\vec{u}}{t}$।
3. **ত্বরণ চিনে নাও:** ভর বদলায়নি বলে $m$ বাইরে আসে, আর $\dfrac{\vec{v}-\vec{u}}{t}=\vec{a}$; তাই হারটি $m\vec{a}$।
4. **সূত্র বসাও:** দ্বিতীয় সূত্র বলে, এই হার বলের সমানুপাতিক: $ma \propto F$।
5. **সমীকরণ বানাও:** সমানুপাতিক ধ্রুব $k$ বসিয়ে $kma = F$।
6. **$k = 1$ ধরো:** তখন $F = ma$।
:::

পরীক্ষার খাতায় এভাবে সাজিয়ে লেখো:

$$\begin{aligned}
\text{ভরবেগের পরিবর্তনের হার} &= \frac{m\vec{v}-m\vec{u}}{t} \\
&= m\,\frac{(\vec{v}-\vec{u})}{t} \\
&= m\vec{a} \qquad \left[\because\ \vec{a}=\frac{\vec{v}-\vec{u}}{t}\right]
\end{aligned}$$

দ্বিতীয় সূত্র অনুসারে,

$$\begin{aligned}
ma &\propto F \\
kma &= F \qquad [k = \text{সমানুপাতিক ধ্রুব}] \\
\therefore\ F &= ma \qquad [k = 1 \text{ ধরে}]
\end{aligned}$$

::: concept $k$ কে $1$ ধরা যায় কেন?
প্রথম সূত্র বলের শুধু একটা *ধারণা* দিয়েছিল; বল কতটা, তা মাপার কোনো নিয়ম তখনও ঠিক হয়নি। দ্বিতীয় সূত্রেই প্রথমবার বল মাপা হচ্ছে, তাই মাপার এককটা কত বড় হবে তা আমরাই ঠিক করতে পারি। এমন মাপের একক নেওয়া হলো যাতে $k$ ঠিক $1$ হয়: $1\,\mathrm{kg}$ ভরে $1\,\mathrm{m/s^2}$ ত্বরণ ঘটায় যে বল, সেটাই এক একক বল।
:::

::: formula বলের সমীকরণ
$$F = ma \qquad\text{বা}\qquad F = \frac{mv-mu}{t}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $F$ | প্রযুক্ত (লব্ধি) বল | $\mathrm{N}$ |
| $m$ | বস্তুর ভর | $\mathrm{kg}$ |
| $a$ | ত্বরণ | $\mathrm{m/s^2}$ |
| $u$ | আদি বেগ | $\mathrm{m/s}$ |
| $v$ | $t$ সময় পরের বেগ | $\mathrm{m/s}$ |
| $t$ | বল প্রয়োগের সময় | $\mathrm{s}$ |
:::

### বলের একক ও মাত্রা

::: formula বলের একক ও মাত্রা
একক: নিউটন (newton), প্রতীক $\mathrm{N}$

$$1\,\mathrm{N} = 1\,\mathrm{kg}\times 1\,\mathrm{m/s^2} = 1\,\mathrm{kg\,m\,s^{-2}}$$

মাত্রা: $[F] = [m]\,[a] = \mathrm{M}\times\mathrm{LT^{-2}} = \mathrm{MLT^{-2}}$
:::

**$1\,\mathrm{N}$ বলের অর্থ:** যে পরিমাণ বল $1\,\mathrm{kg}$ ভরের বস্তুর উপর প্রয়োগ করলে তার ত্বরণ $1\,\mathrm{m/s^2}$ হয়, সেটি $1\,\mathrm{N}$।

::: fig চিত্র: $1\,\mathrm{N}$ বলের অর্থ — $1\,\mathrm{kg}$ ভরে $1\,\mathrm{m/s^2}$ ত্বরণ
<svg viewBox="0 0 540 178" width="500" class="anim">
<line x1="15" y1="120" x2="525" y2="120" class="thick"/>
<rect x="27" y="88" width="36" height="32" rx="0" class="fillGold s1"/>
<text x="45" y="109" class="num small s1" text-anchor="middle">1 kg</text>
<text x="45" y="140" class="num b s1" text-anchor="middle">0 s</text>
<rect x="67" y="88" width="36" height="32" rx="0" class="fillGold s2"/>
<text x="85" y="109" class="num small s2" text-anchor="middle">1 kg</text>
<text x="85" y="140" class="num b s2" text-anchor="middle">1 s</text>
<line x1="85" y1="72" x2="107" y2="72" class="arrow thick sA s2"/>
<text x="102" y="60" class="num tA s2" text-anchor="middle">1 m/s</text>
<rect x="187" y="88" width="36" height="32" rx="0" class="fillGold s3"/>
<text x="205" y="109" class="num small s3" text-anchor="middle">1 kg</text>
<text x="205" y="140" class="num b s3" text-anchor="middle">2 s</text>
<line x1="205" y1="72" x2="249" y2="72" class="arrow thick sA s3"/>
<text x="227" y="60" class="num tA s3" text-anchor="middle">2 m/s</text>
<line x1="223" y1="104" x2="273" y2="104" class="arrow thick sR s3"/>
<text x="280" y="109" class="num tR b s3" text-anchor="start">1 N</text>
<rect x="387" y="88" width="36" height="32" rx="0" class="fillGold s4"/>
<text x="405" y="109" class="num small s4" text-anchor="middle">1 kg</text>
<text x="405" y="140" class="num b s4" text-anchor="middle">3 s</text>
<line x1="405" y1="72" x2="471" y2="72" class="arrow thick sA s4"/>
<text x="438" y="60" class="num tA s4" text-anchor="middle">3 m/s</text>
<text x="45" y="72" class="num tA s1" text-anchor="middle">v = 0</text>
<line x1="423" y1="104" x2="473" y2="104" class="arrow thick sR s4"/>
<text x="480" y="109" class="num tR b s4" text-anchor="start">1 N</text>
<text x="270" y="166" class="bn" text-anchor="middle">মসৃণ (ঘর্ষণহীন) তলে 1 N বল কাজ করে চলেছে; প্রতি সেকেন্ডে বেগ বাড়ে 1 m/s</text>
<text x="270" y="28" class="bn b tC" text-anchor="middle">ত্বরণ a = 1 m/s²</text>
</svg>
:::

::: compare ভরবেগ বনাম বল
| বৈশিষ্ট্য | ভরবেগ | বল |
|---|---|---|
| কী বোঝায় | বস্তুর ভর ও বেগের গুণফল | ভরবেগ বদলানোর কারণ |
| সূত্র | $p = mv$ | $F = ma$ |
| একক | $\mathrm{kg\,m/s}$ | $\mathrm{N}$ বা $\mathrm{kg\,m/s^2}$ |
| মাত্রা | $\mathrm{MLT^{-1}}$ | $\mathrm{MLT^{-2}}$ |
| দিক | বেগের দিকে | ত্বরণের দিকে |
| সমবেগে চলা বস্তুতে | থাকে, মান স্থির | লব্ধি বল শূন্য |
:::

### বল, ভর ও ত্বরণের সম্পর্ক

$F = ma$ কে ঘুরিয়ে লিখলে $a = \dfrac{F}{m}$। এখান থেকে দুটি কথা পাওয়া যায়:

- ভর একই থাকলে ত্বরণ বলের **সমানুপাতিক**: $a \propto F$।
- বল একই থাকলে ত্বরণ ভরের **ব্যস্তানুপাতিক**: $a \propto \dfrac{1}{m}$।

::: fig চিত্র: ত্বরণ কীভাবে বল ও ভরের উপর নির্ভর করে (তীরের দৈর্ঘ্য মানের সমানুপাতিক)
<svg viewBox="0 0 540 324" width="500" class="anim">
<rect x="5" y="10" width="530" height="98" rx="8" class="fillW sA"/>
<text x="26" y="64" class="bn b" text-anchor="middle">(ক)</text>
<line x1="50" y1="100" x2="330" y2="100" class=""/>
<rect x="70" y="68" width="44" height="32" rx="0" class="fillGold s1"/>
<text x="92" y="89" class="num s1" text-anchor="middle">2 kg</text>
<line x1="114" y1="84" x2="164" y2="84" class="arrow thick sR s1"/>
<text x="174" y="89" class="num tR s1" text-anchor="start">F = 10 N</text>
<line x1="130" y1="48" x2="175" y2="48" class="arrow thick sC s2"/>
<text x="185" y="53" class="num tC s2" text-anchor="start">a = 5 m/s²</text>
<text x="432" y="46" class="bn s1" text-anchor="middle">তুলনার মূল অবস্থা</text>
<text x="432" y="72" class="bn b tA s2" text-anchor="middle">a = 10 ÷ 2 = 5</text>
<rect x="5" y="115" width="530" height="98" rx="8" class="fillW sB"/>
<text x="26" y="169" class="bn b" text-anchor="middle">(খ)</text>
<line x1="50" y1="205" x2="330" y2="205" class=""/>
<rect x="70" y="173" width="44" height="32" rx="0" class="fillGold s3"/>
<rect x="70" y="141" width="44" height="32" rx="0" class="fillGold s3"/>
<text x="92" y="194" class="num s3" text-anchor="middle">2 kg</text>
<text x="92" y="162" class="num s3" text-anchor="middle">2 kg</text>
<line x1="114" y1="189" x2="164" y2="189" class="arrow thick sR s3"/>
<text x="174" y="194" class="num tR s3" text-anchor="start">F = 10 N</text>
<line x1="130" y1="153" x2="152.5" y2="153" class="arrow thick sC s4"/>
<text x="162.5" y="158" class="num tC s4" text-anchor="start">a = 2.5 m/s²</text>
<text x="432" y="151" class="bn s3" text-anchor="middle">ভর দ্বিগুণ, বল একই</text>
<text x="432" y="177" class="bn b tB s4" text-anchor="middle">ত্বরণ অর্ধেক</text>
<rect x="5" y="220" width="530" height="98" rx="8" class="fillW sC"/>
<text x="26" y="274" class="bn b" text-anchor="middle">(গ)</text>
<line x1="50" y1="310" x2="330" y2="310" class=""/>
<rect x="70" y="278" width="44" height="32" rx="0" class="fillGold s5"/>
<text x="92" y="299" class="num s5" text-anchor="middle">2 kg</text>
<line x1="114" y1="294" x2="214" y2="294" class="arrow thick sR s5"/>
<text x="224" y="299" class="num tR s5" text-anchor="start">F = 20 N</text>
<line x1="130" y1="258" x2="220" y2="258" class="arrow thick sC s6"/>
<text x="230" y="263" class="num tC s6" text-anchor="start">a = 10 m/s²</text>
<text x="432" y="256" class="bn s5" text-anchor="middle">বল দ্বিগুণ, ভর একই</text>
<text x="432" y="282" class="bn b tC s6" text-anchor="middle">ত্বরণ দ্বিগুণ</text>
</svg>
:::

::: fig চিত্র: ভর স্থির থাকলে $a \propto F$ (বামে সরলরেখা), বল স্থির থাকলে $a \propto \dfrac1m$ (ডানে বক্ররেখা)
<svg viewBox="0 0 540 246" width="500" class="anim">
<text x="45" y="217" class="num small" text-anchor="middle">0</text>
<line x1="105" y1="200" x2="105" y2="50" class="grid"/>
<text x="105" y="217" class="num small" text-anchor="middle">4</text>
<line x1="165" y1="200" x2="165" y2="50" class="grid"/>
<text x="165" y="217" class="num small" text-anchor="middle">8</text>
<line x1="225" y1="200" x2="225" y2="50" class="grid"/>
<text x="225" y="217" class="num small" text-anchor="middle">12</text>
<line x1="45" y1="150" x2="225" y2="150" class="grid"/>
<text x="38" y="154" class="num small" text-anchor="end">2</text>
<line x1="45" y1="100" x2="225" y2="100" class="grid"/>
<text x="38" y="104" class="num small" text-anchor="end">4</text>
<line x1="45" y1="50" x2="225" y2="50" class="grid"/>
<text x="38" y="54" class="num small" text-anchor="end">6</text>
<line x1="45" y1="200" x2="241" y2="200" class="axis arrow"/>
<line x1="45" y1="200" x2="45" y2="34" class="axis arrow"/>
<text x="135" y="238" class="bn" text-anchor="middle">বল F (N)</text>
<text x="65" y="26" class="bn" text-anchor="middle">ত্বরণ a (m/s²)</text>
<line x1="45" y1="200" x2="225" y2="50" pathLength="1" class="draw thick sR s2"/>
<circle cx="105" cy="150" r="3.5" class="dot s1"/>
<circle cx="165" cy="100" r="3.5" class="dot s1"/>
<circle cx="225" cy="50" r="3.5" class="dot s1"/>
<text x="105" y="82" class="num b s1" text-anchor="middle">m = 2 kg</text>
<text x="325" y="217" class="num small" text-anchor="middle">0</text>
<line x1="385" y1="200" x2="385" y2="50" class="grid"/>
<text x="385" y="217" class="num small" text-anchor="middle">2</text>
<line x1="445" y1="200" x2="445" y2="50" class="grid"/>
<text x="445" y="217" class="num small" text-anchor="middle">4</text>
<line x1="505" y1="200" x2="505" y2="50" class="grid"/>
<text x="505" y="217" class="num small" text-anchor="middle">6</text>
<line x1="325" y1="150" x2="505" y2="150" class="grid"/>
<text x="318" y="154" class="num small" text-anchor="end">2</text>
<line x1="325" y1="100" x2="505" y2="100" class="grid"/>
<text x="318" y="104" class="num small" text-anchor="end">4</text>
<line x1="325" y1="50" x2="505" y2="50" class="grid"/>
<text x="318" y="54" class="num small" text-anchor="end">6</text>
<line x1="325" y1="200" x2="521" y2="200" class="axis arrow"/>
<line x1="325" y1="200" x2="325" y2="34" class="axis arrow"/>
<text x="415" y="238" class="bn" text-anchor="middle">ভর m (kg)</text>
<text x="345" y="26" class="bn" text-anchor="middle">ত্বরণ a (m/s²)</text>
<path d="M385.0 50.0 L388.0 57.1 L391.0 63.6 L394.0 69.6 L397.0 75.0 L400.0 80.0 L403.0 84.6 L406.0 88.9 L409.0 92.9 L412.0 96.6 L415.0 100.0 L418.0 103.2 L421.0 106.2 L424.0 109.1 L427.0 111.8 L430.0 114.3 L433.0 116.7 L436.0 118.9 L439.0 121.1 L442.0 123.1 L445.0 125.0 L448.0 126.8 L451.0 128.6 L454.0 130.2 L457.0 131.8 L460.0 133.3 L463.0 134.8 L466.0 136.2 L469.0 137.5 L472.0 138.8 L475.0 140.0 L478.0 141.2 L481.0 142.3 L484.0 143.4 L487.0 144.4 L490.0 145.5 L493.0 146.4 L496.0 147.4 L499.0 148.3 L502.0 149.2 L505.0 150.0" pathLength="1" class="draw thick sA s4"/>
<circle cx="385" cy="50" r="3.5" class="dot s3"/>
<circle cx="415" cy="100" r="3.5" class="dot s3"/>
<circle cx="445" cy="125" r="3.5" class="dot s3"/>
<circle cx="505" cy="150" r="3.5" class="dot s3"/>
<text x="455" y="82" class="num b s3" text-anchor="middle">F = 12 N</text>
</svg>
:::

::: tip কোনটা চাইছে, কোন রূপ নেবে
বল চাইলে $F = ma$ · ত্বরণ চাইলে $a = \dfrac{F}{m}$ · ভর চাইলে $m = \dfrac{F}{a}$। মনে রাখার ছন্দ: **"বল = ভর গুণ ত্বরণ, বাকি দুটি ভাগে স্মরণ।"**
:::

::: compare প্রথম সূত্র বনাম দ্বিতীয় সূত্র
| বৈশিষ্ট্য | প্রথম সূত্র | দ্বিতীয় সূত্র |
|---|---|---|
| কোন অবস্থার কথা | বল প্রয়োগ করা হয়নি | বল প্রয়োগ করা হয়েছে |
| কী বলে | স্থির থাকে, নয়তো সমবেগে চলে | ভরবেগ বলের দিকে বদলায় |
| বল সম্পর্কে কী দেয় | বলের ধারণা (গুণগত) | বলের পরিমাপ (পরিমাণগত) |
| ত্বরণ | শূন্য | $a = \dfrac{F}{m}$ |
| সমীকরণ | $v = u$ | $F = ma$ |
| সাথে যুক্ত ধারণা | জড়তা | ভরবেগের পরিবর্তনের হার |
:::
