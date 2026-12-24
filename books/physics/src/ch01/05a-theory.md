## ১.৫ পরিমাপের ত্রুটি ও নির্ভুলতা

যন্ত্র দিয়ে মাপতে শিখেছ। এবার প্রশ্ন হলো, মাপটি কতটা বিশ্বাস করা যায়? এই অংশে শিখবে মাপের সাথে তার সম্ভাব্য ত্রুটি কীভাবে লিখতে হয় এবং সেই ত্রুটি কত বড়, তা কীভাবে হিসাব করতে হয়। *(পাঠ্যবইয়ে এই অংশটি §১.৭, পৃষ্ঠা ২৬–২৮।)*

### ত্রুটি কেন স্বাভাবিক

::: concept ত্রুটি মানেই গাফিলতি নয়
মুদি দোকানের দাঁড়িপাল্লায় চাল মাপা যায়, কিন্তু সোনার আংটি মাপা যায় না। দোকানদার যত যত্নই নিন, তাঁর পাল্লা খুব সামান্য ভরের পার্থক্য ধরতেই পারে না। সব যন্ত্রেরই এমন একটি সীমা আছে। তাই সবচেয়ে সাবধানী মানুষটির মাপেও কিছুটা ত্রুটি (error) থেকে যায়।
:::

মাপে ত্রুটি আসতে পারে দুইভাবে। একটি এড়ানো যায়, অন্যটি শুধু কমানো যায়।

::: compare অবহেলার ভুল বনাম যন্ত্রের সীমার ত্রুটি
| বিষয় | অবহেলার কারণে ভুল | যন্ত্রের সীমার কারণে ত্রুটি |
|---|---|---|
| উৎস | যে মাপছে তার অসাবধানতা | যন্ত্রের দাগ কত সূক্ষ্ম, তার সীমা |
| উদাহরণ | $7$ এর দাগ দেখে $8$ লেখা | mm স্কেলে $1\,\mathrm{mm}$ এর ছোট অংশ ঠিকমতো পড়তে না পারা |
| এড়ানো যায় কি? | যায়, সতর্ক হলেই | পুরোপুরি যায় না |
| কমানোর উপায় | মনোযোগ, আবার মেপে দেখা | আরও সূক্ষ্ম দাগের যন্ত্র ব্যবহার |
| ফলাফলে কী করবে | ভুল পাঠ বাদ দিয়ে আবার মাপবে | $\pm$ দিয়ে ফলাফলের সাথে জানাবে |
:::

তাই পরীক্ষার ফলাফল লেখার সময় সেটি **কতটুকু নির্ভুল**, তা-ও জানিয়ে দিতে হয়। এতে ফলাফলের বিশ্বাসযোগ্যতা বাড়ে, কারণ যে পড়ছে সে বুঝতে পারে প্রকৃত মান কতটা এদিক-ওদিক হতে পারে।

### অনিশ্চয়তাসহ মান লেখা

ধরো, তোমার স্কেলে শুধু $1\,\mathrm{cm}$ পরপর দাগ। বস্তুর প্রান্ত $4$ দাগের কাছাকাছি পড়ল, ঠিক দাগের উপরে নয়। এই স্কেলে তুমি পূর্ণ সংখ্যার cm-ই পড়তে পারো, তাই লিখবে $4\,\mathrm{cm}$। কিন্তু প্রান্তটি $3.5$ থেকে $4.5$ এর মধ্যে যেখানেই থাকুক, সবচেয়ে কাছের দাগ $4$-ই হতো। এই সন্দেহটুকুই **অনিশ্চয়তা**।

::: fig চিত্র: 1 cm দাগের স্কেলে 4 এর কাছাকাছি দৈর্ঘ্য; ছায়া দেওয়া অংশে প্রান্তটি যেকোনো জায়গায় থাকতে পারে
<svg viewBox="0 0 520 210" width="520" class="anim">
<rect x="40" y="100" width="440" height="50" class="fillY sG" rx="3"/>
<line x1="50" y1="100" x2="50" y2="124" class=""/>
<text x="50" y="142" class="num" text-anchor="middle">0</text>
<line x1="120" y1="100" x2="120" y2="124" class=""/>
<text x="120" y="142" class="num" text-anchor="middle">1</text>
<line x1="190" y1="100" x2="190" y2="124" class=""/>
<text x="190" y="142" class="num" text-anchor="middle">2</text>
<line x1="260" y1="100" x2="260" y2="124" class=""/>
<text x="260" y="142" class="num" text-anchor="middle">3</text>
<line x1="330" y1="100" x2="330" y2="124" class=""/>
<text x="330" y="142" class="num" text-anchor="middle">4</text>
<line x1="400" y1="100" x2="400" y2="124" class=""/>
<text x="400" y="142" class="num" text-anchor="middle">5</text>
<line x1="470" y1="100" x2="470" y2="124" class=""/>
<text x="470" y="142" class="num" text-anchor="middle">6</text>
<text x="435" y="142" class="num" text-anchor="middle">cm</text>
<rect x="50" y="62" width="294" height="30" class="fillB sB" rx="3"/>
<text x="169" y="83" class="bn" text-anchor="middle">বস্তু</text>
<rect x="295" y="44" width="70" height="106" class="fillRed nostroke s1" style="fill-opacity:.28"/>
<line x1="295" y1="44" x2="295" y2="150" class="hl dash s1"/>
<line x1="365" y1="44" x2="365" y2="150" class="hl dash s1"/>
<text x="295" y="34" class="num s1" text-anchor="middle">3.5 cm</text>
<text x="365" y="34" class="num s1" text-anchor="middle">4.5 cm</text>
<line x1="330" y1="150" x2="330" y2="182" class="thin s2"/>
<line x1="330" y1="170" x2="295" y2="170" class="arrow s2"/>
<line x1="330" y1="170" x2="365" y2="170" class="arrow s2"/>
<text x="289" y="175" class="bn s2" text-anchor="end">0.5 cm কম</text>
<text x="371" y="175" class="bn s2" text-anchor="start">0.5 cm বেশি</text>
<text x="330" y="200" class="bn b s2" text-anchor="middle">মাপা মান 4.0 cm</text>
</svg>
:::

::: formula অনিশ্চয়তাসহ মান লেখার নিয়ম
$$\text{ফলাফল} = \text{মাপা মান} \pm \text{অনিশ্চয়তা}$$
উপরের বস্তুর দৈর্ঘ্য $(4.0 \pm 0.5)\,\mathrm{cm}$, অর্থাৎ $3.5\,\mathrm{cm}$ থেকে $4.5\,\mathrm{cm}$ এর ভেতর যেকোনো মান।

স্কেলের বেলায় অনিশ্চয়তা ধরা হয় ক্ষুদ্রতম এক ঘরের **অর্ধেক**।
:::

::: example উদাহরণ ১ (পাঠ্যবই পৃষ্ঠা ২৬, চিত্র ১.১২)
mm দাগ দেওয়া স্কেলের পাশে একটি বস্তু রাখা আছে। বস্তুটির দৈর্ঘ্য কত?

::: fig চিত্র ১.১২ অবলম্বনে: বস্তুর দৈর্ঘ্য 7 mm এর কাছাকাছি
<svg viewBox="0 0 520 204" width="520" class="anim">
<path d="M46 92 H486.8 l-8 16 l10 14 l-9 16 l7 18 H46 Z" class="fillA sA"/>
<line x1="46" y1="92" x2="46" y2="110" class=""/>
<line x1="84" y1="92" x2="84" y2="110" class=""/>
<line x1="122" y1="92" x2="122" y2="110" class=""/>
<line x1="160" y1="92" x2="160" y2="110" class=""/>
<line x1="198" y1="92" x2="198" y2="110" class=""/>
<line x1="236" y1="92" x2="236" y2="120" class=""/>
<line x1="274" y1="92" x2="274" y2="110" class=""/>
<line x1="312" y1="92" x2="312" y2="110" class=""/>
<line x1="350" y1="92" x2="350" y2="110" class=""/>
<line x1="388" y1="92" x2="388" y2="110" class=""/>
<line x1="426" y1="92" x2="426" y2="126" class=""/>
<line x1="464" y1="92" x2="464" y2="110" class=""/>
<text x="56" y="148" class="num big" text-anchor="middle">0</text>
<text x="426" y="146" class="num big" text-anchor="middle">1</text>
<text x="236" y="146" class="num" text-anchor="middle">cm</text>
<rect x="46" y="54" width="258.4" height="30" class="fillY sG" rx="3"/>
<text x="160" y="74" class="bn" text-anchor="middle">বস্তু</text>
<rect x="293" y="38" width="38" height="118" class="fillRed nostroke s1" style="fill-opacity:.28"/>
<line x1="293" y1="38" x2="293" y2="156" class="hl dash s1"/>
<line x1="331" y1="38" x2="331" y2="156" class="hl dash s1"/>
<text x="291" y="28" class="num s1" text-anchor="end">6.5 mm</text>
<text x="333" y="28" class="num s1" text-anchor="start">7.5 mm</text>
<line x1="312" y1="178" x2="312" y2="114" class="arrow s2"/>
<text x="312" y="194" class="bn b s2" text-anchor="middle">সবচেয়ে কাছের দাগ: 7 mm</text>
</svg>
:::

::: sol
**দেওয়া আছে:** স্কেলের ক্ষুদ্রতম ঘর $=1\,\mathrm{mm}$; বস্তুর প্রান্তের সবচেয়ে কাছের দাগ $=7\,\mathrm{mm}$

**নির্ণেয়:** অনিশ্চয়তাসহ দৈর্ঘ্য

**হিসাব:** অনিশ্চয়তা $=\dfrac{1\,\mathrm{mm}}{2}=0.5\,\mathrm{mm}$

$$\begin{aligned}
\text{সবচেয়ে কম} &= 7-0.5 = 6.5\,\mathrm{mm}\\
\text{সবচেয়ে বেশি} &= 7+0.5 = 7.5\,\mathrm{mm}
\end{aligned}$$

**উত্তর:** দৈর্ঘ্য $7\pm0.5\,\mathrm{mm}$, অর্থাৎ $6.5\,\mathrm{mm}$ থেকে $7.5\,\mathrm{mm}$ এর ভেতর যেকোনো মান।
:::
:::

| স্কেলের ক্ষুদ্রতম ঘর | অনিশ্চয়তা | একটি পাঠ যেমন লিখবে |
|---|---|---|
| $1\,\mathrm{cm}$ | $\pm 0.5\,\mathrm{cm}$ | $(4.0\pm0.5)\,\mathrm{cm}$ |
| $1\,\mathrm{mm}$ | $\pm 0.5\,\mathrm{mm}$ | $(7.0\pm0.5)\,\mathrm{mm}$ |

::: warn
$\pm 0.5\,\mathrm{cm}$ মানে এই নয় যে মাপে ঠিক $0.5\,\mathrm{cm}$ ভুল হয়েছে। এর মানে, ভুল **সর্বোচ্চ** $0.5\,\mathrm{cm}$ হতে পারে; প্রকৃত ভুল এর চেয়ে কমও হতে পারে।
:::

স্কেলের দাগ যত সূক্ষ্ম, অনিশ্চয়তার পরিসর তত সরু। নিচে একই বস্তু দুটি স্কেলে মাপা হয়েছে।

::: fig চিত্র: সূক্ষ্ম দাগের স্কেলে অনিশ্চয়তার পরিসর দশ ভাগের এক ভাগ হয়ে যায়
<svg viewBox="0 0 490 226" width="490" class="anim">
<rect x="50" y="104" width="336" height="26" class="fillY sG" rx="3"/>
<text x="194" y="122" class="bn" text-anchor="middle">একই বস্তু</text>
<rect x="40" y="48" width="420" height="48" class="fillA sA" rx="3"/>
<line x1="50" y1="96" x2="50" y2="76" class=""/>
<text x="50" y="70" class="num" text-anchor="middle">0</text>
<line x1="130" y1="96" x2="130" y2="76" class=""/>
<text x="130" y="70" class="num" text-anchor="middle">1</text>
<line x1="210" y1="96" x2="210" y2="76" class=""/>
<text x="210" y="70" class="num" text-anchor="middle">2</text>
<line x1="290" y1="96" x2="290" y2="76" class=""/>
<text x="290" y="70" class="num" text-anchor="middle">3</text>
<line x1="370" y1="96" x2="370" y2="76" class=""/>
<text x="370" y="70" class="num" text-anchor="middle">4</text>
<line x1="450" y1="96" x2="450" y2="76" class=""/>
<text x="450" y="70" class="num" text-anchor="middle">5</text>
<rect x="330" y="48" width="80" height="48" class="fillRed nostroke s1" style="fill-opacity:.3"/>
<text x="40" y="24" class="bn b tA" text-anchor="start">cm দাগের স্কেল</text>
<text x="460" y="24" class="num b s1" text-anchor="end">(4.0 ± 0.5) cm</text>
<line x1="370" y1="32" x2="370" y2="58" class="lead s1"/>
<rect x="40" y="138" width="420" height="52" class="fillC sC" rx="3"/>
<line x1="50" y1="138" x2="50" y2="160" class="thin"/>
<line x1="58" y1="138" x2="58" y2="148" class="thin"/>
<line x1="66" y1="138" x2="66" y2="148" class="thin"/>
<line x1="74" y1="138" x2="74" y2="148" class="thin"/>
<line x1="82" y1="138" x2="82" y2="148" class="thin"/>
<line x1="90" y1="138" x2="90" y2="154" class="thin"/>
<line x1="98" y1="138" x2="98" y2="148" class="thin"/>
<line x1="106" y1="138" x2="106" y2="148" class="thin"/>
<line x1="114" y1="138" x2="114" y2="148" class="thin"/>
<line x1="122" y1="138" x2="122" y2="148" class="thin"/>
<line x1="130" y1="138" x2="130" y2="160" class="thin"/>
<line x1="138" y1="138" x2="138" y2="148" class="thin"/>
<line x1="146" y1="138" x2="146" y2="148" class="thin"/>
<line x1="154" y1="138" x2="154" y2="148" class="thin"/>
<line x1="162" y1="138" x2="162" y2="148" class="thin"/>
<line x1="170" y1="138" x2="170" y2="154" class="thin"/>
<line x1="178" y1="138" x2="178" y2="148" class="thin"/>
<line x1="186" y1="138" x2="186" y2="148" class="thin"/>
<line x1="194" y1="138" x2="194" y2="148" class="thin"/>
<line x1="202" y1="138" x2="202" y2="148" class="thin"/>
<line x1="210" y1="138" x2="210" y2="160" class="thin"/>
<line x1="218" y1="138" x2="218" y2="148" class="thin"/>
<line x1="226" y1="138" x2="226" y2="148" class="thin"/>
<line x1="234" y1="138" x2="234" y2="148" class="thin"/>
<line x1="242" y1="138" x2="242" y2="148" class="thin"/>
<line x1="250" y1="138" x2="250" y2="154" class="thin"/>
<line x1="258" y1="138" x2="258" y2="148" class="thin"/>
<line x1="266" y1="138" x2="266" y2="148" class="thin"/>
<line x1="274" y1="138" x2="274" y2="148" class="thin"/>
<line x1="282" y1="138" x2="282" y2="148" class="thin"/>
<line x1="290" y1="138" x2="290" y2="160" class="thin"/>
<line x1="298" y1="138" x2="298" y2="148" class="thin"/>
<line x1="306" y1="138" x2="306" y2="148" class="thin"/>
<line x1="314" y1="138" x2="314" y2="148" class="thin"/>
<line x1="322" y1="138" x2="322" y2="148" class="thin"/>
<line x1="330" y1="138" x2="330" y2="154" class="thin"/>
<line x1="338" y1="138" x2="338" y2="148" class="thin"/>
<line x1="346" y1="138" x2="346" y2="148" class="thin"/>
<line x1="354" y1="138" x2="354" y2="148" class="thin"/>
<line x1="362" y1="138" x2="362" y2="148" class="thin"/>
<line x1="370" y1="138" x2="370" y2="160" class="thin"/>
<line x1="378" y1="138" x2="378" y2="148" class="thin"/>
<line x1="386" y1="138" x2="386" y2="148" class="thin"/>
<line x1="394" y1="138" x2="394" y2="148" class="thin"/>
<line x1="402" y1="138" x2="402" y2="148" class="thin"/>
<line x1="410" y1="138" x2="410" y2="154" class="thin"/>
<line x1="418" y1="138" x2="418" y2="148" class="thin"/>
<line x1="426" y1="138" x2="426" y2="148" class="thin"/>
<line x1="434" y1="138" x2="434" y2="148" class="thin"/>
<line x1="442" y1="138" x2="442" y2="148" class="thin"/>
<line x1="450" y1="138" x2="450" y2="160" class="thin"/>
<text x="50" y="178" class="num" text-anchor="middle">0</text>
<text x="130" y="178" class="num" text-anchor="middle">1</text>
<text x="210" y="178" class="num" text-anchor="middle">2</text>
<text x="290" y="178" class="num" text-anchor="middle">3</text>
<text x="370" y="178" class="num" text-anchor="middle">4</text>
<text x="450" y="178" class="num" text-anchor="middle">5</text>
<rect x="382" y="138" width="8" height="52" class="fillRed nostroke s2" style="fill-opacity:.6"/>
<line x1="386" y1="200" x2="386" y2="180" class="lead s2"/>
<text x="40" y="214" class="bn b tC" text-anchor="start">mm দাগের স্কেল</text>
<text x="460" y="214" class="num b s2" text-anchor="end">(4.20 ± 0.05) cm</text>
</svg>
:::

### চূড়ান্ত ত্রুটি (Absolute Error)

::: formula চূড়ান্ত ত্রুটির সংজ্ঞা
প্রকৃত মান আর মাপা মানের পার্থক্যের পরিমাণকে **চূড়ান্ত ত্রুটি** বলে।

মাপার সময় প্রকৃত মান জানা থাকে না, তাই **সবচেয়ে বেশি যতটা ত্রুটি হওয়া সম্ভব**, সেটিকেই চূড়ান্ত ত্রুটি ধরা হয়। উদাহরণ ১-এ
$$\text{চূড়ান্ত ত্রুটি} = \lvert \pm 0.5\,\mathrm{mm}\rvert = 0.5\,\mathrm{mm}$$
:::

দুই পাশের খাড়া দাগ $\lvert\ \rvert$ মানে **পরম মান**: চিহ্ন বাদ দিয়ে শুধু পরিমাণটুকু। তাই চূড়ান্ত ত্রুটি কখনো ঋণাত্মক হয় না। এর একক মাপা রাশির এককই।

### আপেক্ষিক ত্রুটি (Relative Error)

::: concept একই ভুল, আলাদা গুরুত্ব
$10$ টাকার কলম কিনতে গিয়ে $5$ টাকা বেশি দিলে মন খারাপ হয়। $10{,}000$ টাকার ফোনে $5$ টাকার হেরফের কেউ খেয়ালই করে না। ভুল একই, কিন্তু মোট দামের তুলনায় তার গুরুত্ব আলাদা। ত্রুটিকেও এভাবে মাপা মানের সাথে তুলনা করে দেখতে হয়।
:::

ধরো দুটি মাপেই ত্রুটি $\pm0.5\,\mathrm{mm}$। জিনিসটি $1\,\mathrm{mm}$ লম্বা হলে ত্রুটি তার অর্ধেক, মানে মাপটি প্রায় কাজেই লাগে না। জিনিসটি $1\,\mathrm{m}$ লম্বা হলে সেই একই ত্রুটি নগণ্য।

::: fig চিত্র: একই ±0.5 mm ত্রুটি, কিন্তু 1 mm ও 1 m দৈর্ঘ্যে তার গুরুত্ব আলাদা (দুই সারির স্কেল এক নয়)
<svg viewBox="0 0 520 254" width="520" class="anim">
<text x="20" y="24" class="bn b tA" text-anchor="start">দৈর্ঘ্য 1 mm (অনেক বড় করে দেখানো)</text>
<rect x="40" y="58" width="200" height="30" class="fillA sA"/>
<rect x="140" y="50" width="200" height="46" class="fillRed nostroke s1" style="fill-opacity:.3"/>
<line x1="240" y1="50" x2="240" y2="96" class="thick"/>
<line x1="240" y1="110" x2="140" y2="110" class="arrow s1"/>
<line x1="240" y1="110" x2="340" y2="110" class="arrow s1"/>
<text x="190" y="128" class="num s1" text-anchor="middle">0.5 mm</text>
<text x="290" y="128" class="num s1" text-anchor="middle">0.5 mm</text>
<rect x="372" y="48" width="134" height="50" class="fillR sR s2" rx="8"/>
<text x="439" y="68" class="bn s2" text-anchor="middle">আপেক্ষিক ত্রুটি</text>
<text x="439" y="88" class="num b s2" text-anchor="middle">50%</text>
<text x="20" y="164" class="bn b tC" text-anchor="start">দৈর্ঘ্য 1 m (অনেক ছোট করে দেখানো)</text>
<rect x="40" y="184" width="300" height="30" class="fillC sC"/>
<line x1="340" y1="176" x2="340" y2="222" class="hl s3"/>
<text x="330" y="242" class="bn s3" text-anchor="end">0.5 mm এখানে এক চুলের মতো সরু</text>
<rect x="372" y="174" width="134" height="50" class="fillC sC s4" rx="8"/>
<text x="439" y="194" class="bn s4" text-anchor="middle">আপেক্ষিক ত্রুটি</text>
<text x="439" y="214" class="num b s4" text-anchor="middle">0.05%</text>
</svg>
:::

$$\frac{0.5\,\mathrm{mm}}{1\,\mathrm{mm}}\times100\% = 50\% \qquad\qquad \frac{0.5\,\mathrm{mm}}{1000\,\mathrm{mm}}\times100\% = 0.05\%$$

::: formula আপেক্ষিক ত্রুটির সূত্র
$$\text{আপেক্ষিক ত্রুটি} = \frac{\text{চূড়ান্ত ত্রুটি}}{\text{পরিমাপ করা মান}}$$
$$\text{শতকরা হিসাবে} = \frac{\text{চূড়ান্ত ত্রুটি}}{\text{পরিমাপ করা মান}}\times 100\%$$
:::

| রাশি | অর্থ | একক (দৈর্ঘ্যের ক্ষেত্রে) |
|---|---|---|
| চূড়ান্ত ত্রুটি | সবচেয়ে বেশি সম্ভাব্য পার্থক্য | $\mathrm{m}$ (বা $\mathrm{cm}$, $\mathrm{mm}$) |
| পরিমাপ করা মান | যন্ত্রে পাওয়া পাঠ | $\mathrm{m}$ (বা $\mathrm{cm}$, $\mathrm{mm}$) |
| আপেক্ষিক ত্রুটি | দুটির অনুপাত | **একক নেই** |

**উদাহরণ ১-এর আপেক্ষিক ত্রুটি (পাঠ্যবই পৃষ্ঠা ২৭):**

$$\begin{aligned}
\text{আপেক্ষিক ত্রুটি} &= \frac{0.5\,\mathrm{mm}}{7\,\mathrm{mm}} \approx 0.071\\
\text{শতকরা হিসাবে} &= 0.071\times100\% = 7.1\%
\end{aligned}$$

::: compare চূড়ান্ত ত্রুটি বনাম আপেক্ষিক ত্রুটি
| বিষয় | চূড়ান্ত ত্রুটি | আপেক্ষিক ত্রুটি |
|---|---|---|
| ইংরেজি নাম | Absolute error | Relative error |
| কী বোঝায় | মান সর্বোচ্চ কতটা এদিক-ওদিক হতে পারে | মাপা মানের তুলনায় ত্রুটি কত বড় |
| কীভাবে পাবে | মাপা মান ও প্রান্তিক মানের বড় পার্থক্য | চূড়ান্ত ত্রুটি ÷ মাপা মান |
| একক | রাশিটির একক | একক নেই |
| শতকরায় প্রকাশ | করা হয় না | করা হয় |
| দুটি মাপের তুলনা | একা যথেষ্ট নয় | সরাসরি তুলনা করা যায় |
| উদাহরণ ১-এ মান | $0.5\,\mathrm{mm}$ | $0.071$ বা $7.1\%$ |
:::

::: warn
ভাগ করার আগে উপর-নিচের একক এক করে নাও। $0.5\,\mathrm{mm}$ কে $1\,\mathrm{m}$ দিয়ে ভাগ করতে হলে আগে $1\,\mathrm{m}=1000\,\mathrm{mm}$ করতে হবে।
:::

::: example বাড়তি উদাহরণ ১: দুই স্কেলে একই বাক্স
একটি পেনসিল বাক্সের দৈর্ঘ্য cm দাগের রুলারে পাওয়া গেল $20\,\mathrm{cm}$, mm দাগের স্কেলেও $20.0\,\mathrm{cm}$। কোন মাপে আপেক্ষিক ত্রুটি কত?

::: sol
**দেওয়া আছে:** মাপা মান $=20\,\mathrm{cm}$; চূড়ান্ত ত্রুটি cm রুলারে $0.5\,\mathrm{cm}$, mm স্কেলে $0.5\,\mathrm{mm}=0.05\,\mathrm{cm}$

**সূত্র:** আপেক্ষিক ত্রুটি $=\dfrac{\text{চূড়ান্ত ত্রুটি}}{\text{মাপা মান}}\times100\%$

$$\begin{aligned}
\text{cm রুলার: }\ \frac{0.5}{20}\times100\% &= 2.5\%\\
\text{mm স্কেল: }\ \frac{0.05}{20}\times100\% &= 0.25\%
\end{aligned}$$

**উত্তর:** cm রুলারে $2.5\%$, mm স্কেলে $0.25\%$। mm স্কেলের মাপ বেশি নির্ভুল।
:::
:::
