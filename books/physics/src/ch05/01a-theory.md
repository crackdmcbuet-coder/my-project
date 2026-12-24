::: goals
- বল ও ক্ষেত্রফল বদলালে চাপ কীভাবে বদলায়, তা ব্যাখ্যা ও হিসাব করতে পারবে।
- ঘনত্ব কী এবং দৈনন্দিন জীবনে তা কোথায় কাজে লাগে, বলতে পারবে।
- স্থির তরলের ভেতরে কোনো বিন্দুর চাপ নির্ণয় করতে পারবে।
- তরলে ডোবানো বস্তুর উপর ঊর্ধ্বমুখী চাপ এবং বস্তু কেন ভাসে বা ডোবে, আর্কিমিডিসের সূত্র দিয়ে ব্যাখ্যা করতে পারবে।
- প্যাসকেলের সূত্র ও তার ব্যবহার ব্যাখ্যা করতে পারবে।
- বায়ুমণ্ডলের চাপ মাপার উপায় এবং উচ্চতা ও আবহাওয়ার সাথে তার সম্পর্ক বিশ্লেষণ করতে পারবে।
- পীড়ন, বিকৃতি ও হুকের সূত্র ব্যাখ্যা করতে পারবে।
- আণবিক গতিতত্ত্ব ও পদার্থের প্লাজমা অবস্থা ব্যাখ্যা করতে পারবে।
:::

## ৫.১ চাপ ও ঘনত্ব

এভারেস্টের চূড়ায় উঠতে গিয়ে নিশাত মজুমদারকে অক্সিজেন সিলিন্ডার ব্যবহার করতে হয়েছিল। আবার পুকুরে ডুব দিলে মনে হয় পানি চারদিক থেকে চেপে ধরছে। একদিকে বাতাস, অন্যদিকে পানি, দুই গল্পেরই মূল কথা **চাপ**। এই অধ্যায়ে দেখবে কঠিন, তরল ও বায়বীয় পদার্থ কীভাবে চাপ দেয়, আর বল পড়লে পদার্থ নিজে কেমন আচরণ করে।

::: tree এক নজরে পুরো অধ্যায়
- **পদার্থের অবস্থা ও চাপ**
  - **চাপ**
    - **মূল ধারণা** — $P=\dfrac{F}{A}$
    - **তরলের চাপ** — গভীরতার সাথে বাড়ে; প্লবতা
    - **প্যাসকেলের সূত্র** — আবদ্ধ তরল বা গ্যাসে চাপ সব দিকে সমানভাবে সঞ্চালিত হয়
    - **বাতাসের চাপ** — উচ্চতা ও আবহাওয়া
  - **ঘনত্ব**
    - **সংজ্ঞা** — $\rho=\dfrac{m}{V}$
    - **ব্যবহার** — পরিচলন, বেলুন, ফানুস
  - **পদার্থের ধর্ম**
    - **স্থিতিস্থাপকতা** — পীড়ন, বিকৃতি, হুকের সূত্র
    - **অবস্থা** — কঠিন, তরল, বায়বীয় ও প্লাজমা
:::

::: fig চিত্র: তিন অবস্থার পরিচিতি; তরল ও বায়বীয় মিলে প্রবাহী
<svg viewBox="0 0 570 204" width="520" class="anim">
<text x="100" y="22" class="bn b tB s1" text-anchor="middle">কঠিন</text>
<rect x="75" y="70" width="60" height="60" rx="3" class="fillB sB s1"/>
<path d="M50 38 V130 H150 V38" class="thick s1"/>
<text x="100" y="152" class="bn small s1" text-anchor="middle">নিজের আকার আছে</text>
<text x="280" y="22" class="bn b tA s2" text-anchor="middle">তরল</text>
<rect x="231" y="80" width="98" height="49" class="fillBlue nostroke s2" style="opacity:.45"/>
<line x1="231" y1="80" x2="329" y2="80" class="sA s2"/>
<path d="M230 38 V130 H330 V38" class="thick s2"/>
<text x="280" y="152" class="bn small s2" text-anchor="middle">পাত্রের আকার নেয়</text>
<text x="460" y="22" class="bn b tD s3" text-anchor="middle">বায়বীয়</text>
<circle cx="425" cy="50" r="4" class="fillD sD s3"/>
<circle cx="450" cy="68" r="4" class="fillD sD s3"/>
<circle cx="478" cy="46" r="4" class="fillD sD s3"/>
<circle cx="498" cy="72" r="4" class="fillD sD s3"/>
<circle cx="432" cy="92" r="4" class="fillD sD s3"/>
<circle cx="462" cy="100" r="4" class="fillD sD s3"/>
<circle cx="492" cy="110" r="4" class="fillD sD s3"/>
<circle cx="440" cy="118" r="4" class="fillD sD s3"/>
<circle cx="476" cy="82" r="4" class="fillD sD s3"/>
<circle cx="500" cy="48" r="4" class="fillD sD s3"/>
<path d="M410 38 V130 H510 V38" class="thick s3"/>
<line x1="406" y1="38" x2="514" y2="38" class="thick s3"/>
<text x="460" y="152" class="bn small s3" text-anchor="middle">পুরো পাত্রে ছড়ায়</text>
<path d="M210 162 v8 H550 v-8" class="sG s4"/>
<text x="380" y="192" class="bn b tC s4" text-anchor="middle">দুটোই প্রবাহিত হতে পারে, তাই এরা প্রবাহী</text>
</svg>
:::

::: cards শুরুতেই চারটি শব্দ চিনে নাও
- **প্রবাহী (fluid)**
  যা প্রবাহিত হতে পারে। তরল ও বায়বীয় দুটোই প্রবাহী।
- **চাপ (pressure)**
  বল কতটুকু জায়গায় ছড়িয়ে পড়ল, তার হিসাব।
- **স্থিতিস্থাপকতা (elasticity)**
  পদার্থের একটি বিশেষ ধর্ম: বল সরালে আগের অবস্থায় ফিরতে চাওয়া।
- **প্লাজমা (plasma)**
  কঠিন, তরল ও বায়বীয়ের বাইরে পদার্থের চতুর্থ অবস্থা।
:::

### চাপ (Pressure)

::: concept একই ধাক্কা, ভিন্ন অনুভূতি
হাতের তালুতে একটা কলমের পেছন দিক দিয়ে চাপ দাও, তারপর একই জোরে কলমের সরু মুখটা দিয়ে। দ্বিতীয়বার বেশি লাগে। তোমার বল বদলায়নি, বদলেছে শুধু **কতটুকু জায়গায়** বলটা পড়ছে। অল্প জায়গায় জড়ো হলে বলের প্রভাব তীব্র হয়, ছড়িয়ে গেলে হালকা হয়। এই তীব্রতার মাপই চাপ।
:::

::: formula চাপের সংজ্ঞা ও সূত্র
একক ক্ষেত্রফলের উপর লম্বভাবে যে বল প্রয়োগ করা হয়, তাকে **চাপ** বলে।

$$P=\frac{F}{A}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $P$ | চাপ | $\mathrm{N/m^2}$ বা $\mathrm{Pa}$ (প্যাসকেল) |
| $F$ | প্রয়োগ করা বল | $\mathrm{N}$ (নিউটন) |
| $A$ | যে ক্ষেত্রফলের উপর বল পড়ছে | $\mathrm{m^2}$ |

সূত্রটি ঘুরিয়ে লিখলে $F=PA$ এবং $A=\dfrac{F}{P}$; অঙ্কে তিনটি রূপই লাগে।

::: fig চিত্র: $1\,\mathrm{m^2}$ জায়গায় লম্বভাবে $1\,\mathrm{N}$ বল ছড়িয়ে পড়লে চাপ $1\,\mathrm{Pa}$
<svg viewBox="0 0 510 152" width="440">
<polygon points="70,120 230,120 290,70 130,70" class="fillA sA"/>
<text x="150" y="140" class="num" text-anchor="middle">1 m</text>
<text x="272" y="104" class="num" text-anchor="start">1 m</text>
<line x1="180" y1="18" x2="180" y2="92" class="arrow hl thick"/>
<text x="192" y="38" class="bn small tB" text-anchor="start">মোট বল 1 N</text>
<text x="180" y="112" class="num b tA" text-anchor="middle">1 m²</text>
<rect x="340" y="48" width="150" height="62" rx="8" class="fillD sD"/>
<text x="415" y="74" class="bn b tD" text-anchor="middle">চাপ</text>
<text x="415" y="97" class="num" text-anchor="middle">1 N/m² = 1 Pa</text>
</svg>
:::

::: formula 1 প্যাসকেল (1 Pa)
$1\,\mathrm{m^2}$ ক্ষেত্রফলের উপর $1\,\mathrm{N}$ বল প্রয়োগ করলে যে চাপ হয়, তা-ই $1\,\mathrm{Pa}$।

$$1\,\mathrm{Pa}=1\,\frac{\mathrm{N}}{\mathrm{m^2}}$$
:::

::: steps চাপের মাত্রা বের করা
1. **বলের মাত্রা:** $F=ma$, তাই $[F]=MLT^{-2}$।
2. **ক্ষেত্রফলের মাত্রা:** $[A]=L^2$।
3. **ভাগ করো:** $[P]=\dfrac{MLT^{-2}}{L^2}=ML^{-1}T^{-2}$।
:::

### একই বল, ভিন্ন ক্ষেত্রফল

ধরো একটা বড় পাথরকে তুমি তিনভাবে ঠেললে, প্রতিবার সমান বল $F$ দিয়ে।

::: fig চিত্র ৫.০১ অবলম্বনে: একই বল $F$, তিন রকম স্পর্শক্ষেত্র (লাল দাগ); বেগুনি বার চাপের তুলনা দেখায়
<svg viewBox="0 0 570 238" width="520" class="anim">
<text x="98" y="20" class="bn b s1" text-anchor="middle">এক হাত</text>
<ellipse cx="58" cy="110" rx="42" ry="52" class="fillN sN s1"/>
<line x1="8" y1="162" x2="184" y2="162" class="s1"/>
<line x1="160" y1="130" x2="180" y2="159" class="s1" style="stroke:#c8742c;stroke-width:8"/>
<line x1="160" y1="130" x2="158" y2="159" class="s1" style="stroke:#c8742c;stroke-width:8"/>
<line x1="138" y1="102" x2="160" y2="130" class="s1" style="stroke:#4c9a4c;stroke-width:13"/>
<line x1="136" y1="102" x2="103.719" y2="104" class="s1" style="stroke:#d9a066;stroke-width:6"/>
<circle cx="130" cy="83" r="10" class="s1" style="fill:#d9a066;stroke:#7a5230"/>
<polyline points="98.9,98.0 99.1,99.5 99.4,101.0 99.6,102.5 99.7,104.0 99.8,105.5 99.9,107.0 100.0,108.5 100.0,110.0" class="s2" style="stroke:#e5484d;stroke-width:4"/>
<line x1="90" y1="106" x2="34" y2="106" class="arrow hl thick s1"/>
<text x="62" y="96" class="lbl b tB s1" text-anchor="middle">F</text>
<text x="12" y="186" class="bn small s2" text-anchor="start">ক্ষেত্রফল</text>
<text x="70" y="186" class="lbl tR s2" text-anchor="start">A</text>
<text x="12" y="208" class="bn small s2" text-anchor="start">চাপ</text>
<text x="70" y="208" class="lbl tD s2" text-anchor="start">P</text>
<rect x="12" y="216" width="120" height="12" rx="2" class="fillD sD s2"/>
<text x="284" y="20" class="bn b s3" text-anchor="middle">দুই হাত</text>
<ellipse cx="244" cy="110" rx="42" ry="52" class="fillN sN s3"/>
<line x1="194" y1="162" x2="370" y2="162" class="s3"/>
<line x1="346" y1="130" x2="366" y2="159" class="s3" style="stroke:#c8742c;stroke-width:8"/>
<line x1="346" y1="130" x2="344" y2="159" class="s3" style="stroke:#c8742c;stroke-width:8"/>
<line x1="324" y1="102" x2="346" y2="130" class="s3" style="stroke:#4c9a4c;stroke-width:13"/>
<line x1="322" y1="102" x2="288.866" y2="98" class="s3" style="stroke:#d9a066;stroke-width:6"/>
<line x1="322" y1="102" x2="289.93" y2="113" class="s3" style="stroke:#d9a066;stroke-width:6"/>
<circle cx="316" cy="83" r="10" class="s3" style="fill:#d9a066;stroke:#7a5230"/>
<polyline points="283.4,92.0 283.8,93.5 284.2,95.0 284.6,96.5 284.9,98.0 285.1,99.5 285.4,101.0 285.6,102.5 285.7,104.0" class="s4" style="stroke:#e5484d;stroke-width:4"/>
<polyline points="285.9,107.0 286.0,108.5 286.0,110.0 286.0,111.5 285.9,113.0 285.8,114.5 285.7,116.0 285.6,117.5 285.4,119.0" class="s4" style="stroke:#e5484d;stroke-width:4"/>
<line x1="276" y1="106" x2="220" y2="106" class="arrow hl thick s3"/>
<text x="248" y="96" class="lbl b tB s3" text-anchor="middle">F</text>
<text x="198" y="186" class="bn small s4" text-anchor="start">ক্ষেত্রফল</text>
<text x="256" y="186" class="lbl tR s4" text-anchor="start">2A</text>
<text x="198" y="208" class="bn small s4" text-anchor="start">চাপ</text>
<text x="256" y="208" class="lbl tD s4" text-anchor="start">P/2</text>
<rect x="198" y="216" width="60" height="12" rx="2" class="fillD sD s4"/>
<text x="470" y="20" class="bn b s5" text-anchor="middle">সারা শরীর</text>
<ellipse cx="430" cy="110" rx="42" ry="52" class="fillN sN s5"/>
<line x1="380" y1="162" x2="556" y2="162" class="s5"/>
<line x1="480" y1="130" x2="504" y2="159" class="s5" style="stroke:#c8742c;stroke-width:8"/>
<line x1="480" y1="130" x2="486" y2="159" class="s5" style="stroke:#c8742c;stroke-width:8"/>
<line x1="479" y1="100" x2="480" y2="130" class="s5" style="stroke:#4c9a4c;stroke-width:13"/>
<line x1="481" y1="100" x2="468" y2="70" class="s5" style="stroke:#d9a066;stroke-width:6"/>
<circle cx="481" cy="80" r="10" class="s5" style="fill:#d9a066;stroke:#7a5230"/>
<polyline points="452.4,66.0 461.1,75.0 466.4,84.0 469.7,93.0 471.5,102.0 472.0,111.0 471.2,120.0 469.1,129.0 465.4,138.0" class="s6" style="stroke:#e5484d;stroke-width:4"/>
<line x1="462" y1="106" x2="406" y2="106" class="arrow hl thick s5"/>
<text x="434" y="96" class="lbl b tB s5" text-anchor="middle">F</text>
<text x="384" y="186" class="bn small tR s6" text-anchor="start">ক্ষেত্রফল আরও বড়</text>
<text x="384" y="208" class="bn small tD s6" text-anchor="start">চাপ আরও কম</text>
<rect x="384" y="216" width="22" height="12" rx="2" class="fillD sD s6"/>
</svg>
:::

| কীভাবে ঠেলছ | বল | ক্ষেত্রফল | চাপ |
|---|---|---|---|
| এক হাতের তালু দিয়ে | $F$ | $A$ | $P=\dfrac{F}{A}$ |
| দুই হাতের তালু দিয়ে | $F$ | $2A$ | $\dfrac{F}{2A}=\dfrac{P}{2}$ (অর্ধেক) |
| সারা শরীর দিয়ে | $F$ | আরও বড় | আরও কম |

::: fig চিত্র: বল $60\,\mathrm{N}$ স্থির রেখে ক্ষেত্রফল বাড়ালে চাপ কীভাবে কমে
<svg viewBox="0 0 500 276" width="440" class="anim">
<line x1="130" y1="230" x2="130" y2="30" class="grid"/>
<line x1="190" y1="230" x2="190" y2="30" class="grid"/>
<line x1="250" y1="230" x2="250" y2="30" class="grid"/>
<line x1="310" y1="230" x2="310" y2="30" class="grid"/>
<line x1="370" y1="230" x2="370" y2="30" class="grid"/>
<line x1="430" y1="230" x2="430" y2="30" class="grid"/>
<line x1="70" y1="200" x2="460" y2="200" class="grid"/>
<line x1="70" y1="170" x2="460" y2="170" class="grid"/>
<line x1="70" y1="140" x2="460" y2="140" class="grid"/>
<line x1="70" y1="110" x2="460" y2="110" class="grid"/>
<line x1="70" y1="80" x2="460" y2="80" class="grid"/>
<line x1="70" y1="50" x2="460" y2="50" class="grid"/>
<line x1="70" y1="230" x2="480" y2="230" class="axis arrow"/>
<line x1="70" y1="230" x2="70" y2="20" class="axis arrow"/>
<text x="130" y="247" class="num small" text-anchor="middle">0.1</text>
<text x="190" y="247" class="num small" text-anchor="middle">0.2</text>
<text x="250" y="247" class="num small" text-anchor="middle">0.3</text>
<text x="310" y="247" class="num small" text-anchor="middle">0.4</text>
<text x="370" y="247" class="num small" text-anchor="middle">0.5</text>
<text x="430" y="247" class="num small" text-anchor="middle">0.6</text>
<text x="62" y="204" class="num small" text-anchor="end">100</text>
<text x="62" y="174" class="num small" text-anchor="end">200</text>
<text x="62" y="144" class="num small" text-anchor="end">300</text>
<text x="62" y="114" class="num small" text-anchor="end">400</text>
<text x="62" y="84" class="num small" text-anchor="end">500</text>
<text x="62" y="54" class="num small" text-anchor="end">600</text>
<text x="280" y="268" class="bn small" text-anchor="middle">ক্ষেত্রফল A (m²)</text>
<text x="80" y="18" class="bn small" text-anchor="start">চাপ P (Pa)</text>
<circle cx="130" cy="50" r="4" class="fillRed nostroke s1"/>
<circle cx="190" cy="140" r="4" class="fillRed nostroke s2"/>
<circle cx="250" cy="170" r="4" class="fillRed nostroke s3"/>
<circle cx="310" cy="185" r="4" class="fillRed nostroke s4"/>
<circle cx="370" cy="194" r="4" class="fillRed nostroke s5"/>
<circle cx="430" cy="200" r="4" class="fillRed nostroke s6"/>
<polyline points="127.0,40.5 130.3,50.9 133.6,60.2 136.9,68.6 140.2,76.2 143.5,83.1 146.8,89.4 150.1,95.2 153.4,100.5 156.7,105.4 160.0,110.0 163.3,114.2 166.6,118.2 169.9,121.9 173.2,125.3 176.5,128.6 179.8,131.6 183.1,134.5 186.4,137.2 189.7,139.8 193.0,142.2 196.3,144.5 199.6,146.7 202.9,148.7 206.2,150.7 209.5,152.6 212.8,154.4 216.1,156.1 219.4,157.7 222.7,159.3 226.0,160.8 229.3,162.2 232.6,163.6 235.9,164.9 239.2,166.2 242.5,167.4 245.8,168.6 249.1,169.7 252.4,170.8 255.7,171.8 259.0,172.9 262.3,173.8 265.6,174.8 268.9,175.7 272.2,176.6 275.5,177.4 278.8,178.3 282.1,179.1 285.4,179.9 288.7,180.6 292.0,181.4 295.3,182.1 298.6,182.8 301.9,183.4 305.2,184.1 308.5,184.7 311.8,185.3 315.1,185.9 318.4,186.5 321.7,187.1 325.0,187.6 328.3,188.2 331.6,188.7 334.9,189.2 338.2,189.7 341.5,190.2 344.8,190.7 348.1,191.2 351.4,191.6 354.7,192.1 358.0,192.5 361.3,192.9 364.6,193.3 367.9,193.7 371.2,194.1 374.5,194.5 377.8,194.9 381.1,195.3 384.4,195.6 387.7,196.0 391.0,196.4 394.3,196.7 397.6,197.0 400.9,197.4 404.2,197.7 407.5,198.0 410.8,198.3 414.1,198.6 417.4,198.9 420.7,199.2 424.0,199.5 427.3,199.8 430.6,200.0 433.9,200.3 437.2,200.6 440.5,200.9 443.8,201.1 447.1,201.4 450.4,201.6 453.7,201.9" pathLength="1" class="draw s7 sD"/>
<text x="204" y="134" class="bn small tR s7" text-anchor="start">ক্ষেত্রফল দ্বিগুণ হলে চাপ অর্ধেক</text>
</svg>
:::

::: cards চাপ বদলানোর নিয়ম
- **বল বাড়াও**
  ক্ষেত্রফল একই থাকলে বল দ্বিগুণ হলে চাপও দ্বিগুণ।
- **ক্ষেত্রফল বাড়াও**
  বল একই থাকলে ক্ষেত্রফল দ্বিগুণ হলে চাপ অর্ধেক।
- **ক্ষেত্রফল কমাও**
  বল একই থাকলে ক্ষেত্রফল অর্ধেক হলে চাপ দ্বিগুণ।
:::

### চাপ স্কেলার, ভেক্টর নয়

বলের দিক আছে, তাই মনে হতে পারে চাপেরও দিক থাকবে। আসলে চাপ একটি **স্কেলার রাশি**। তাহলে বলের দিকটা আসে কোথা থেকে? আসে **ক্ষেত্রফল** থেকে! ক্ষেত্রফলকে ভেক্টর ধরে সম্পর্কটি ঠিকভাবে লেখা হয় এভাবে:

::: formula বল, চাপ ও ক্ষেত্রফলের ভেক্টর রূপ
$$\vec{F}=P\vec{A}$$

- $\vec{A}$-এর **মান** = তলটির ক্ষেত্রফলের পরিমাণ
- $\vec{A}$-এর **দিক** = তলের উপর **বাইরের দিকে লম্ব**
- $P$ স্কেলার, তার কোনো দিক নেই
:::

::: fig চিত্র: ক্ষেত্রফল ভেক্টরের দিক: তলের উপর বাইরের দিকে লম্ব
<svg viewBox="0 0 520 212" width="460" class="anim">
<text x="120" y="20" class="bn b tA" text-anchor="middle">সমতল</text>
<polygon points="40,150 160,150 210,110 90,110" class="fillA sA"/>
<line x1="125" y1="130" x2="125" y2="50" class="arrow hl thick s1"/>
<text x="136" y="62" class="lbl b tB s1" text-anchor="start">A</text>
<path d="M125 118 h12 v12" class="thin s1"/>
<text x="125" y="176" class="bn small s1" text-anchor="middle">তলের উপর লম্ব</text>
<text x="390" y="20" class="bn b tC" text-anchor="middle">বক্রতল</text>
<circle cx="390" cy="105" r="45" class="fillC sC"/>
<line x1="435" y1="105" x2="462" y2="105" class="arrow hl s2"/>
<line x1="421.82" y1="136.82" x2="440.912" y2="155.912" class="arrow hl s2"/>
<line x1="390" y1="150" x2="390" y2="177" class="arrow hl s2"/>
<line x1="358.18" y1="136.82" x2="339.088" y2="155.912" class="arrow hl s2"/>
<line x1="345" y1="105" x2="318" y2="105" class="arrow hl s2"/>
<line x1="358.18" y1="73.1802" x2="339.088" y2="54.0883" class="arrow hl s2"/>
<line x1="390" y1="60" x2="390" y2="33" class="arrow hl s2"/>
<line x1="421.82" y1="73.1802" x2="440.912" y2="54.0883" class="arrow hl s2"/>
<text x="390" y="110" class="bn small" text-anchor="middle">ভেতর</text>
<text x="390" y="200" class="bn small s2" text-anchor="middle">সব জায়গায় বাইরের দিকে লম্ব</text>
</svg>
:::

তরল বা বায়বীয় পদার্থের বেলায় এই কথাটা খুব কাজের। প্রবাহীর ভেতরে কোনো এক জায়গায় চাপ **দিকের উপর নির্ভর করে না**: উপর, নিচ, পাশ সব দিক থেকেই সমান। বিস্তারিত দেখবে তরলের চাপের অংশে।

::: fig চিত্র: একই জায়গায় তরল সব দিক থেকে সমান চাপ দেয়; চাপের নিজের কোনো দিক নেই
<svg viewBox="0 0 480 215" width="400" class="anim">
<rect x="131" y="50" width="198" height="149" class="fillBlue nostroke" style="opacity:.3"/>
<path d="M130 25 V200 H330 V25" class="thick"/>
<line x1="131" y1="50" x2="329" y2="50" class="sA"/>
<circle cx="230" cy="125" r="14" class="fillB sB"/>
<line x1="284" y1="125" x2="249" y2="125" class="arrow sA s1"/>
<line x1="268.184" y1="163.184" x2="243.435" y2="138.435" class="arrow sA s1"/>
<line x1="230" y1="179" x2="230" y2="144" class="arrow sA s1"/>
<line x1="191.816" y1="163.184" x2="216.565" y2="138.435" class="arrow sA s1"/>
<line x1="176" y1="125" x2="211" y2="125" class="arrow sA s1"/>
<line x1="191.816" y1="86.8162" x2="216.565" y2="111.565" class="arrow sA s1"/>
<line x1="230" y1="71" x2="230" y2="106" class="arrow sA s1"/>
<line x1="268.184" y1="86.8162" x2="243.435" y2="111.565" class="arrow sA s1"/>
<line x1="100" y1="90" x2="150" y2="90" class="lead"/>
<text x="96" y="94" class="bn" text-anchor="end">তরল</text>
<line x1="243" y1="120" x2="360" y2="71" class="lead"/>
<text x="365" y="68" class="bn" text-anchor="start">ছোট একটি</text>
<text x="365" y="86" class="bn" text-anchor="start">বস্তু</text>
</svg>
:::

::: compare বল বনাম চাপ
| বিষয় | বল | চাপ |
|---|---|---|
| কী বোঝায় | ধাক্কা বা টানের মোট পরিমাণ | একক ক্ষেত্রফলে লম্বভাবে পড়া বল |
| রাশির ধরন | ভেক্টর | স্কেলার |
| সূত্র | $F=ma$ | $P=\dfrac{F}{A}$ |
| একক | $\mathrm{N}$ | $\mathrm{N/m^2}$ বা $\mathrm{Pa}$ |
| মাত্রা | $MLT^{-2}$ | $ML^{-1}T^{-2}$ |
| ক্ষেত্রফলের প্রভাব | সংজ্ঞায় ক্ষেত্রফল নেই | একই বলে ক্ষেত্রফল কমলে চাপ বাড়ে |
:::

### শোয়া আর দাঁড়ানো: চাপের হিসাব

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৩০)
তোমার ভর $50\,\mathrm{kg}$, শরীরের পিঠের দিকের ক্ষেত্রফল $0.5\,\mathrm{m^2}$ এবং দুই পায়ের তলার ক্ষেত্রফল $0.03\,\mathrm{m^2}$। চিত হয়ে শুয়ে থাকলে ও দাঁড়িয়ে থাকলে মেঝেতে কত চাপ দেবে?

::: sol
**দেওয়া আছে:** ভর $m=50\,\mathrm{kg}$, $g=9.8\,\mathrm{m\,s^{-2}}$, শোয়া অবস্থায় $A_1=0.5\,\mathrm{m^2}$, দাঁড়ানো অবস্থায় $A_2=0.03\,\mathrm{m^2}$

**নির্ণেয়:** চাপ $P_1$ ও $P_2$

**সূত্র:** $F=mg$ এবং $P=\dfrac{F}{A}$

মেঝের উপর বল হলো শরীরের ওজন:
$$F=50\times 9.8\,\mathrm{N}=490\,\mathrm{N}$$

শুয়ে থাকলে:
$$P_1=\frac{490\,\mathrm{N}}{0.5\,\mathrm{m^2}}=980\,\mathrm{N/m^2}$$

দাঁড়িয়ে থাকলে:
$$P_2=\frac{490\,\mathrm{N}}{0.03\,\mathrm{m^2}}=16{,}333\,\mathrm{N/m^2}$$

**উত্তর:** শুয়ে থাকলে $980\,\mathrm{N/m^2}$ এবং দাঁড়িয়ে থাকলে $16{,}333\,\mathrm{N/m^2}$।
:::
:::

::: fig চিত্র: ওজন একই, কিন্তু দাঁড়ালে চাপ প্রায় $17$ গুণ (নিচের বার দুটি চাপের অনুপাতে আঁকা)
<svg viewBox="0 0 560 228" width="520" class="anim">
<text x="140" y="20" class="bn b tC s1" text-anchor="middle">চিত হয়ে শুয়ে</text>
<line x1="20" y1="130" x2="265" y2="130" class="thick"/>
<line x1="75" y1="120" x2="150" y2="120" class="s1" style="stroke:#4c9a4c;stroke-width:17"/>
<line x1="150" y1="122" x2="232" y2="122" class="s1" style="stroke:#c8742c;stroke-width:13"/>
<line x1="85" y1="113" x2="140" y2="115" class="s1" style="stroke:#d9a066;stroke-width:6"/>
<circle cx="50" cy="118" r="11" class="s1" style="fill:#d9a066;stroke:#7a5230"/>
<line x1="42" y1="133" x2="238" y2="133" class="s2" style="stroke:#e5484d;stroke-width:4"/>
<line x1="140" y1="45" x2="140" y2="104" class="arrow hl thick s1"/>
<text x="150" y="62" class="num tB s1" text-anchor="start">490 N</text>
<text x="140" y="154" class="bn small tR s2" text-anchor="middle">ক্ষেত্রফল 0.5 m²</text>
<text x="420" y="20" class="bn b tB s3" text-anchor="middle">দাঁড়িয়ে</text>
<line x1="320" y1="130" x2="540" y2="130" class="thick"/>
<line x1="420" y1="62" x2="420" y2="90" class="s3" style="stroke:#4c9a4c;stroke-width:17"/>
<line x1="416" y1="92" x2="412" y2="122" class="s3" style="stroke:#c8742c;stroke-width:8"/>
<line x1="424" y1="92" x2="428" y2="122" class="s3" style="stroke:#c8742c;stroke-width:8"/>
<line x1="411" y1="64" x2="404" y2="90" class="s3" style="stroke:#d9a066;stroke-width:5"/>
<line x1="429" y1="64" x2="436" y2="90" class="s3" style="stroke:#d9a066;stroke-width:5"/>
<circle cx="420" cy="42" r="10" class="s3" style="fill:#d9a066;stroke:#7a5230"/>
<line x1="407" y1="133" x2="417" y2="133" class="s4" style="stroke:#e5484d;stroke-width:4"/>
<line x1="424" y1="133" x2="434" y2="133" class="s4" style="stroke:#e5484d;stroke-width:4"/>
<line x1="470" y1="45" x2="470" y2="104" class="arrow hl thick s3"/>
<text x="480" y="62" class="num tB s3" text-anchor="start">490 N</text>
<text x="420" y="154" class="bn small tR s4" text-anchor="middle">ক্ষেত্রফল 0.03 m²</text>
<text x="20" y="188" class="bn small s5" text-anchor="start">শুয়ে</text>
<rect x="90" y="177" width="18" height="14" rx="2" class="fillD sD s5"/>
<text x="116" y="189" class="num s5" text-anchor="start">980 N/m²</text>
<text x="20" y="214" class="bn small s6" text-anchor="start">দাঁড়িয়ে</text>
<rect x="90" y="203" width="300" height="14" rx="2" class="fillD sD s6"/>
<text x="398" y="215" class="num s6" text-anchor="start">16,333 N/m²</text>
</svg>
:::

::: tip চোরাবালিতে পড়লে শুয়ে পড়ো কেন?
শুয়ে পড়লে একই ওজন অনেক বেশি জায়গায় ছড়িয়ে যায়, চাপ অনেক কমে যায়। তাই শরীর সহজে বালিতে ডুবে যায় না। দাঁড়িয়ে থাকলে ছোট্ট দুই পায়ের তলায় চাপ বেশি, তাই দ্রুত দেবে যাওয়ার ভয়।
:::

::: example বাড়তি উদাহরণ ১
$10\,\mathrm{kg}$ ভরের একটি ইটের মাপ $30\,\mathrm{cm}\times20\,\mathrm{cm}\times10\,\mathrm{cm}$। সবচেয়ে বড় তলে ও সবচেয়ে ছোট তলে রাখলে মেঝেতে চাপ কত হবে?

::: fig চিত্র: একই ইট চওড়া তলে ও সরু তলে
<svg viewBox="0 0 520 204" width="420">
<line x1="30" y1="150" x2="250" y2="150" class="thick"/>
<rect x="70" y="110" width="120" height="40" rx="2" class="fillR sR"/>
<text x="130" y="135" class="num" text-anchor="middle">98 N</text>
<text x="130" y="172" class="bn small" text-anchor="middle">তলা 30 cm × 20 cm</text>
<text x="130" y="192" class="bn b tC" text-anchor="middle">চাপ 1633 Pa</text>
<line x1="300" y1="150" x2="500" y2="150" class="thick"/>
<rect x="380" y="30" width="40" height="120" rx="2" class="fillR sR"/>
<text x="400" y="95" class="num" text-anchor="middle">98 N</text>
<text x="400" y="172" class="bn small" text-anchor="middle">তলা 20 cm × 10 cm</text>
<text x="400" y="192" class="bn b tR" text-anchor="middle">চাপ 4900 Pa</text>
</svg>
:::

::: sol
**দেওয়া আছে:** $m=10\,\mathrm{kg}$, বড় তল $A_1=0.30\times0.20=0.06\,\mathrm{m^2}$, ছোট তল $A_2=0.20\times0.10=0.02\,\mathrm{m^2}$

**নির্ণেয়:** চাপ $P_1$ ও $P_2$

**সূত্র:** $P=\dfrac{mg}{A}$

ওজন $F=10\times9.8=98\,\mathrm{N}$

$$\begin{aligned}
P_1&=\frac{98\,\mathrm{N}}{0.06\,\mathrm{m^2}}\approx 1633\,\mathrm{Pa}\\[6pt]
P_2&=\frac{98\,\mathrm{N}}{0.02\,\mathrm{m^2}}=4900\,\mathrm{Pa}
\end{aligned}$$

**উত্তর:** বড় তলে প্রায় $1633\,\mathrm{Pa}$, ছোট তলে $4900\,\mathrm{Pa}$। ক্ষেত্রফল তিন ভাগের এক ভাগ, তাই চাপ তিন গুণ।
:::
:::
