### শক্তির অপচয় ও অনন্তকাল চলার মেশিন

**শক্তি থাকলেই তা কাজে লাগানো যায় না।** পৃথিবীর সমুদ্রে বিশাল পরিমাণ তাপশক্তি আছে, অথচ আমরা তা ব্যবহার করতে পারি না। (ঘূর্ণিঝড়ে মাঝে মাঝে সেই শক্তিই লোকালয় ধ্বংস করে।)

**রূপান্তরের "কর" দিতেই হয়।** শক্তিকে এক রূপ থেকে অন্য রূপে নিলে প্রতিবার কিছুটা অপচয় হয়, মূলত তাপ হিসেবে। সেই তাপ ব্যবহার করার জন্য আর ফেরত পাওয়া যায় না।

::: formula রূপান্তরে শক্তির হিসাব
$$\text{দেওয়া শক্তি} = \text{কাজে লাগা শক্তি} + \text{অপচয় (মূলত তাপ)}$$
এই অপচয় প্রযুক্তির দুর্বলতা নয়, **পদার্থবিজ্ঞানের নিয়ম**। যন্ত্র ভালো হলে অপচয় কমে, কিন্তু শূন্য হয় না।
:::

::: warn "অপচয়" মানে "ধ্বংস" নয়
নিত্যতার সূত্র বলে মোট শক্তি একই থাকে; আর রূপান্তরের সময় তার একটি অংশ এমন তাপ হয়ে যায়, যা আর *কাজে লাগে না*। দুটি কথায় কোনো বিরোধ নেই।
:::

**অনন্তকাল চলার মেশিন (perpetual machine)।** অনেকেই এমন যন্ত্রের কথা ভাবে: মোটর জেনারেটরকে ঘোরাবে, জেনারেটর বিদ্যুৎ দেবে, সেই বিদ্যুতেই মোটর চলবে, বাইরের শক্তি আর লাগবে না। এটি কখনোই কাজ করবে না।

::: fig চিত্র: মোটর জেনারেটরকে ঘোরায়, জেনারেটর মোটরকে বিদ্যুৎ দেয় — এই যন্ত্র কেন চলতেই থাকে না
<svg viewBox="0 0 500 240" width="430" class="anim">
<rect x="50" y="100" width="120" height="70" rx="12" class="fillA sA s1"/>
<text x="110" y="141" class="bn b s1" text-anchor="middle">মোটর</text>
<rect x="330" y="100" width="120" height="70" rx="12" class="fillY sN s2"/>
<text x="390" y="141" class="bn b s2" text-anchor="middle">জেনারেটর</text>
<line x1="174" y1="118" x2="324" y2="118" class="arrow sA thick s2"/>
<text x="250" y="108" class="bn small s2" text-anchor="middle">যান্ত্রিক শক্তি (ঘোরায়)</text>
<line x1="326" y1="154" x2="176" y2="154" class="arrow sN thick s3"/>
<text x="250" y="176" class="bn small s3" text-anchor="middle">তৈরি হওয়া বিদ্যুৎ</text>
<path d="M90 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<path d="M110 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<path d="M130 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<path d="M370 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<path d="M390 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<path d="M410 92 q-8 -8 0 -16 q8 -8 0 -16 v-6" class="sR arrow s4"/>
<text x="110" y="38" class="bn tR s4" text-anchor="middle">তাপে অপচয়</text>
<text x="390" y="38" class="bn tR s4" text-anchor="middle">তাপে অপচয়</text>
<rect x="130" y="198" width="240" height="32" rx="8" class="fillR sR s5"/>
<text x="250" y="219" class="bn small s5" text-anchor="middle">প্রতি পাকে শক্তি কমে, শেষে থেমে যায়</text>
</svg>
:::

::: example বাড়তি উদাহরণ ৩
উপরের যন্ত্রে শুরুতে $1000\,\mathrm{J}$ তড়িৎশক্তি দেওয়া হলো। মোটর ও জেনারেটর প্রতিটিতে রূপান্তরের সময় $20\%$ শক্তি তাপে অপচয় হয়। এক পাক (মোটর + জেনারেটর) শেষে এবং তিন পাক শেষে কত শক্তি থাকবে?

::: sol
**দেওয়া আছে:** শুরুর শক্তি $E_0 = 1000\,\mathrm{J}$; প্রতি রূপান্তরের পর থাকে $100\% - 20\% = 80\%$, অর্থাৎ $0.8$ গুণ।

এক পাকে দুটি রূপান্তর:
$$\begin{aligned}
\text{মোটরের পর} &= 1000\times 0.8 = 800\,\mathrm{J} \\
\text{জেনারেটরের পর} &= 800\times 0.8 = 640\,\mathrm{J}
\end{aligned}$$

তাপে গেল $1000-640 = 360\,\mathrm{J}$; মোট তখনও $640+360 = 1000\,\mathrm{J}$।

তিন পাকে ছয়টি রূপান্তর:
$$1000\times (0.8)^6 = 262.144 \approx 262\,\mathrm{J}$$

**উত্তর:** এক পাক শেষে $640\,\mathrm{J}$, তিন পাক শেষে প্রায় $262\,\mathrm{J}$। শক্তি কমতেই থাকে, তাই যন্ত্র থেমে যায়।
:::
:::

::: fig চিত্র: প্রতি রূপান্তরে $20\%$ তাপে গেলে $1000\,\mathrm{J}$ কীভাবে ফুরায়
<svg viewBox="0 0 500 262" width="420" class="anim">
<line x1="60" y1="215" x2="480" y2="215" class="axis"/>
<line x1="60" y1="215" x2="60" y2="25" class="axis arrow"/>
<text x="66" y="22" class="bn small" text-anchor="start">অবশিষ্ট শক্তি (J)</text>
<rect x="80" y="55" width="36" height="160" rx="0" class="fillR nostroke s1"/>
<rect x="80" y="55" width="36" height="160" rx="0" class="fillBlue nostroke s1"/>
<text x="98" y="50" class="num s1" text-anchor="middle">1000</text>
<text x="98" y="233" class="bn s1" text-anchor="middle">০</text>
<rect x="136" y="55" width="36" height="160" rx="0" class="fillR nostroke s2"/>
<rect x="136" y="87" width="36" height="128" rx="0" class="fillBlue nostroke s2"/>
<text x="154" y="82" class="num s2" text-anchor="middle">800</text>
<text x="154" y="233" class="bn s2" text-anchor="middle">১</text>
<rect x="192" y="55" width="36" height="160" rx="0" class="fillR nostroke s3"/>
<rect x="192" y="112.6" width="36" height="102.4" rx="0" class="fillBlue nostroke s3"/>
<text x="210" y="107.6" class="num s3" text-anchor="middle">640</text>
<text x="210" y="233" class="bn s3" text-anchor="middle">২</text>
<rect x="248" y="55" width="36" height="160" rx="0" class="fillR nostroke s4"/>
<rect x="248" y="133.08" width="36" height="81.92" rx="0" class="fillBlue nostroke s4"/>
<text x="266" y="128.08" class="num s4" text-anchor="middle">512</text>
<text x="266" y="233" class="bn s4" text-anchor="middle">৩</text>
<rect x="304" y="55" width="36" height="160" rx="0" class="fillR nostroke s5"/>
<rect x="304" y="149.464" width="36" height="65.536" rx="0" class="fillBlue nostroke s5"/>
<text x="322" y="144.464" class="num s5" text-anchor="middle">410</text>
<text x="322" y="233" class="bn s5" text-anchor="middle">৪</text>
<rect x="360" y="55" width="36" height="160" rx="0" class="fillR nostroke s6"/>
<rect x="360" y="162.571" width="36" height="52.4288" rx="0" class="fillBlue nostroke s6"/>
<text x="378" y="157.571" class="num s6" text-anchor="middle">328</text>
<text x="378" y="233" class="bn s6" text-anchor="middle">৫</text>
<rect x="416" y="55" width="36" height="160" rx="0" class="fillR nostroke s7"/>
<rect x="416" y="173.057" width="36" height="41.943" rx="0" class="fillBlue nostroke s7"/>
<text x="434" y="168.057" class="num s7" text-anchor="middle">262</text>
<text x="434" y="233" class="bn s7" text-anchor="middle">৬</text>
<text x="270" y="254" class="bn small" text-anchor="middle">কতবার রূপান্তর হলো (গোলাপি অংশ = তাপে হারানো)</text>
</svg>
:::

### এক নজরে সব রূপান্তর

::: fig চিত্র: শক্তির রূপান্তরের মানচিত্র — তীরের গায়ে লেখা আছে কোন যন্ত্র বা ঘটনায় রূপান্তরটি হয়
<svg viewBox="0 0 660 470" width="560" class="anim">
<rect x="275" y="220" width="110" height="40" rx="10" class="fillY sN s1"/><text x="330" y="245" class="bn b s1" text-anchor="middle">তড়িৎশক্তি</text>
<rect x="275" y="25" width="110" height="40" rx="10" class="fillR sR s2"/><text x="330" y="50" class="bn b s2" text-anchor="middle">তাপশক্তি</text>
<rect x="515" y="220" width="110" height="40" rx="10" class="fillA sA s2"/><text x="570" y="245" class="bn b s2" text-anchor="middle">যান্ত্রিক শক্তি</text>
<rect x="35" y="220" width="110" height="40" rx="10" class="fillC sC s2"/><text x="90" y="245" class="bn b s2" text-anchor="middle">রাসায়নিক শক্তি</text>
<rect x="275" y="415" width="110" height="40" rx="10" class="fillB sB s2"/><text x="330" y="440" class="bn b s2" text-anchor="middle">আলোক শক্তি</text>
<rect x="35" y="25" width="110" height="40" rx="10" class="fillGray sG s2"/><text x="90" y="50" class="bn b s2" text-anchor="middle">ভর</text>
<rect x="515" y="415" width="110" height="40" rx="10" class="fillD sD s2"/><text x="570" y="440" class="bn b s2" text-anchor="middle">শব্দশক্তি</text>
<line x1="388" y1="232" x2="511" y2="232" class="arrow sA s3"/>
<text x="450" y="224" class="bn s3" text-anchor="middle">মোটর, পাখা</text>
<line x1="512" y1="249" x2="389" y2="249" class="arrow sN s3"/>
<text x="450" y="266" class="bn s3" text-anchor="middle">জেনারেটর</text>
<line x1="148" y1="232" x2="271" y2="232" class="arrow sN s4"/>
<text x="210" y="224" class="bn s4" text-anchor="middle">ব্যাটারি</text>
<line x1="272" y1="249" x2="149" y2="249" class="arrow sC s4"/>
<text x="210" y="266" class="bn s4" text-anchor="middle">চার্জ দেওয়া</text>
<line x1="320" y1="217" x2="320" y2="69" class="arrow sR s5"/>
<text x="312" y="170" class="bn s5" text-anchor="end">হিটার,</text>
<text x="312" y="186" class="bn s5" text-anchor="end">ইস্ত্রি</text>
<line x1="341" y1="68" x2="341" y2="216" class="arrow sN s5"/>
<text x="349" y="178" class="bn s5" text-anchor="start">থার্মোকাপল</text>
<line x1="320" y1="263" x2="320" y2="411" class="arrow sB s6"/>
<text x="312" y="340" class="bn s6" text-anchor="end">এলইডি</text>
<line x1="341" y1="412" x2="341" y2="264" class="arrow sN s6"/>
<text x="349" y="345" class="bn s6" text-anchor="start">সোলার সেল</text>
<line x1="388" y1="262" x2="528" y2="411" class="arrow sD s7"/>
<rect x="435" y="331" width="54" height="20" rx="4" class="fillW nostroke s7"/><text x="462" y="345" class="bn s7" text-anchor="middle">স্পিকার</text>
<line x1="388" y1="50" x2="574" y2="216" class="arrow sA s8"/>
<rect x="473" y="140" width="54" height="20" rx="4" class="fillW nostroke s8"/><text x="500" y="154" class="bn s8" text-anchor="middle">ইঞ্জিন</text>
<line x1="548" y1="217" x2="376" y2="68" class="arrow sR s8"/>
<rect x="413" y="108" width="37" height="18" rx="4" class="fillW nostroke s8"/><text x="432" y="121" class="bn s8" text-anchor="middle">ঘর্ষণ</text>
<line x1="110" y1="217" x2="280" y2="69" class="arrow sR s9"/>
<rect x="146.5" y="137" width="87" height="20" rx="4" class="fillW nostroke s9"/><text x="190" y="151" class="bn s9" text-anchor="middle">গ্যাসের চুলা</text>
<line x1="280" y1="411" x2="112" y2="264" class="arrow sC s10"/>
<rect x="132" y="324" width="120" height="20" rx="4" class="fillW nostroke s10"/><text x="192" y="338" class="bn s10" text-anchor="middle">ফটোগ্রাফির ফিল্ম</text>
<line x1="148" y1="45" x2="271" y2="45" class="arrow sR s11"/>
<text x="210" y="36" class="bn s11" text-anchor="middle">রি-অ্যাক্টর</text>
</svg>
:::

| যন্ত্র বা ঘটনা | কোন শক্তি থেকে | কোন শক্তিতে |
|:---|:---|:---|
| বৈদ্যুতিক পাখা, মোটর | তড়িৎ (→ চৌম্বক) | যান্ত্রিক |
| ইস্ত্রি, হিটার | তড়িৎ | তাপ |
| বাল্ব, টিউবলাইট, এলইডি | তড়িৎ | আলো |
| স্পিকার | তড়িৎ | শব্দ |
| ব্যাটারি চার্জ দেওয়া | তড়িৎ | রাসায়নিক |
| ব্যাটারি ব্যবহার করা | রাসায়নিক | তড়িৎ |
| রান্নার গ্যাস | রাসায়নিক | তাপ |
| মোমবাতি | রাসায়নিক (→ তাপ) | আলো |
| পেট্রল, ডিজেল ইঞ্জিন | রাসায়নিক (→ তাপ) | যান্ত্রিক |
| জীবন্ত প্রাণীর শরীর | রাসায়নিক (খাদ্য) | যান্ত্রিক বা বিদ্যুৎ |

তাপ, যান্ত্রিক, আলোক শক্তি ও ভরের রূপান্তরসহ বাকিগুলো:

| যন্ত্র বা ঘটনা | কোন শক্তি থেকে | কোন শক্তিতে |
|:---|:---|:---|
| বাল্বের গরম ফিলামেন্ট | তাপ | আলো |
| থার্মোকাপল | তাপ | বিদ্যুৎ |
| জেনারেটর | যান্ত্রিক | বিদ্যুৎ |
| ঘর্ষণ | যান্ত্রিক | তাপ |
| মাইক্রোওয়েভ ওভেন | বিদ্যুৎ চৌম্বকীয় তরঙ্গ | তাপ |
| সোলার সেল | আলো | বিদ্যুৎ |
| ফটোগ্রাফির ফিল্ম | আলো | রাসায়নিক |
| নিউক্লিয়ার বোমা | ভর | তাপ, আলো ও শব্দ |
| নিউক্লিয়ার বিদ্যুৎকেন্দ্র | ভর (→ তাপ → যান্ত্রিক) | বিদ্যুৎ |

### নিজেকে যাচাই করো

::: q ক্যু ১
শক্তির নিত্যতার সূত্রটি লেখো।
:::
::: sol
শক্তির সৃষ্টি বা ধ্বংস নেই; শক্তি শুধু এক রূপ থেকে অন্য রূপে পরিবর্তিত হয়, মোট পরিমাণ একই থাকে।
:::

::: q ক্যু ২
উপর থেকে পড়া পাথর মাটিতে থেমে গেলে তার শক্তি কোথায় যায়?
:::
::: sol
মাটি ছোঁয়ার ঠিক আগে পাথরের পুরো শক্তিই গতিশক্তি। আঘাতের সময় সেটি শব্দ ও তাপশক্তিতে রূপান্তরিত হয়ে চারপাশে ছড়িয়ে পড়ে। তাই শক্তি ধ্বংস হয় না, রূপ বদলায়।
:::

::: q ক্যু ৩
পেন্ডুলাম মাঝখানে পৌঁছে থেমে যায় না কেন?
:::
::: sol
মাঝখানে তার বেগ ও গতিশক্তি সবচেয়ে বেশি। তাই সে অন্যপাশে উঠতে থাকে, যতক্ষণ না পুরো গতিশক্তি বিভব শক্তিতে বদলে বেগ শূন্য হয়।
:::

::: q ক্যু ৪
বাসাবাড়িতে অন্য শক্তির বদলে সবার আগে তড়িৎশক্তি সরবরাহ করা হয় কেন?
:::
::: sol
তড়িৎশক্তিকে সবচেয়ে সহজে তাপ, আলো, শব্দ, যান্ত্রিক ইত্যাদি শক্তিতে রূপান্তর করা যায় এবং এক জায়গা থেকে অন্য জায়গায় সবচেয়ে সহজে পাঠানো যায়।
:::

::: q ক্যু ৫
মোটর দিয়ে জেনারেটর ঘুরিয়ে সেই বিদ্যুতে মোটরটিকেই অনন্তকাল চালানো যায় না কেন?
:::
::: sol
মোটরে তড়িৎ → যান্ত্রিক এবং জেনারেটরে যান্ত্রিক → তড়িৎ, দুই রূপান্তরেই কিছু শক্তি তাপে অপচয় হয়। তাই প্রতি পাকে মোটর আগের চেয়ে কম শক্তি ফেরত পায় এবং শেষে থেমে যায়। এই অপচয় পদার্থবিজ্ঞানের নিয়ম, একে শূন্য করা যায় না।
:::

::: q MCQ ১
দুলন্ত পেন্ডুলামের কোন অবস্থানে গতিশক্তি সর্বোচ্চ?

(ক) বাম প্রান্তে  (খ) ডান প্রান্তে  (গ) মাঝখানে  (ঘ) সব অবস্থানে সমান
:::
::: sol
মাঝখানে উচ্চতা সবচেয়ে কম, তাই বিভব শক্তি সর্বনিম্ন এবং বেগ ও গতিশক্তি সর্বোচ্চ। দুই প্রান্তে বেগ শূন্য।

**উত্তর:** (গ)
:::

::: q MCQ ২
কোনটিতে তাপশক্তি সরাসরি বিদ্যুৎশক্তিতে রূপান্তরিত হয়?

(ক) জেনারেটর  (খ) থার্মোকাপল  (গ) সোলার সেল  (ঘ) ব্যাটারি
:::
::: sol
থার্মোকাপলে দুই ভিন্ন ধাতুর সংযোগস্থলে তাপ দিলে বিদ্যুৎ পাওয়া যায়। জেনারেটর নেয় যান্ত্রিক শক্তি, সোলার সেল আলো, ব্যাটারি রাসায়নিক শক্তি।

**উত্তর:** (খ)
:::

::: q MCQ ৩
মোবাইল ফোনের ব্যাটারি চার্জ দেওয়ার সময় কোন রূপান্তর ঘটে?

(ক) রাসায়নিক → তড়িৎ

(খ) তড়িৎ → যান্ত্রিক

(গ) তাপ → রাসায়নিক

(ঘ) তড়িৎ → রাসায়নিক
:::
::: sol
চার্জের সময় তড়িৎশক্তি ব্যাটারিতে রাসায়নিক শক্তি হিসেবে জমা হয়। (ক) ঘটে ব্যাটারি *ব্যবহারের* সময়।

**উত্তর:** (ঘ)
:::

::: q MCQ ৪
$2\,\mathrm{kg}$ ভরের একটি বস্তু $20\,\mathrm{m}$ উঁচু থেকে ছেড়ে দেওয়া হলো। $g = 9.8\,\mathrm{m\,s^{-2}}$ হলে $5\,\mathrm{m}$ উচ্চতায় এর গতিশক্তি কত?

(ক) $98\,\mathrm{J}$  (খ) $196\,\mathrm{J}$  (গ) $294\,\mathrm{J}$  (ঘ) $392\,\mathrm{J}$
:::
::: sol
মোট শক্তি $2\times 9.8\times 20 = 392\,\mathrm{J}$; $5\,\mathrm{m}$ উচ্চতায় বিভব শক্তি $2\times 9.8\times 5 = 98\,\mathrm{J}$। তাই $T = 392 - 98 = 294\,\mathrm{J}$।

**উত্তর:** (গ)
:::

::: q MCQ ৫
নিউক্লিয়ার বিদ্যুৎকেন্দ্রে শক্তি রূপান্তরের সঠিক ক্রম কোনটি?

(ক) ভর → তাপ → যান্ত্রিক → বিদ্যুৎ

(খ) ভর → বিদ্যুৎ → তাপ → যান্ত্রিক

(গ) তাপ → ভর → যান্ত্রিক → বিদ্যুৎ

(ঘ) ভর → যান্ত্রিক → তাপ → বিদ্যুৎ
:::
::: sol
রি-অ্যাক্টরে ভর থেকে তাপ, সেই তাপের বাষ্পে টারবাইনের ঘূর্ণন, আর তা থেকে জেনারেটরে বিদ্যুৎ।

**উত্তর:** (ক)
:::

::: q MCQ ৬
শক্তির রূপান্তরের ক্ষেত্রে—

i. কিছু শক্তি তাপ হিসেবে অপচয় হয়

ii. মোট শক্তির পরিমাণ একই থাকে

iii. প্রযুক্তি উন্নত হলে অপচয় শূন্য করা যাবে

নিচের কোনটি সঠিক?

(ক) i ও ii  (খ) i ও iii  (গ) ii ও iii  (ঘ) i, ii ও iii
:::
::: sol
i সঠিক: প্রতি রূপান্তরে কিছুটা অপচয় হয়। ii সঠিক: এটিই নিত্যতার সূত্র। iii ভুল: অপচয় প্রযুক্তির সীমাবদ্ধতা নয়, পদার্থবিজ্ঞানের নিয়ম।

**উত্তর:** (ক)
:::
