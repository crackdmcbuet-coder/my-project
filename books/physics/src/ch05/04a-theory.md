## ৫.৪ স্থিতিস্থাপকতা: পীড়ন, বিকৃতি ও হুকের সূত্র

রাবার ব্যান্ড টেনে ছেড়ে দিলে সেটা চট করে ছোট হয়ে যায়। কিন্তু লোহার তার খুব বেশি বাঁকালে আর সোজা হয় না। কোন বস্তু কতটা বদলায়, কখন ফিরে আসে আর কখন আসে না, এই অংশে সেটাই মাপতে শিখবে। (পাঠ্যবইয়ে এটি **৫.৫ স্থিতিস্থাপকতা** অনুচ্ছেদ, পৃষ্ঠা ১৪৭-১৫০।)

### স্থিতিস্থাপকতা (Elasticity)

::: concept স্প্রিং যেন "আমাকে ছাড়ো" বলছে
একটা স্প্রিং দুই হাতে টেনে ধরো। তোমার হাত টের পাবে, স্প্রিংটাও উল্টো দিকে টানছে। তুমি যত টানবে, উল্টো টানও তত বাড়বে। হাত ছেড়ে দিলেই ওই উল্টো টান স্প্রিংকে আগের দৈর্ঘ্যে ফিরিয়ে নেয়।
:::

::: fig চিত্র: টানলে বিকৃতি, ভেতরে প্রত্যয়নী বল, ছাড়লে আগের দৈর্ঘ্য
<svg viewBox="0 0 540 262" width="520" class="anim">
<g class="s1">
<rect x="6" y="8" width="130" height="64" rx="8" class="fillA sA"/>
<text x="71" y="35" class="bn b" text-anchor="middle">১. স্বাভাবিক</text>
<text x="71" y="56" class="bn small" text-anchor="middle">বল নেই</text>
<line x1="160" y1="14" x2="160" y2="66" class="thick"/>
<line x1="160" y1="16" x2="152" y2="23" class="thin"/>
<line x1="160" y1="25" x2="152" y2="32" class="thin"/>
<line x1="160" y1="34" x2="152" y2="41" class="thin"/>
<line x1="160" y1="43" x2="152" y2="50" class="thin"/>
<line x1="160" y1="52" x2="152" y2="59" class="thin"/>
<line x1="160" y1="61" x2="152" y2="68" class="thin"/>
<path d="M160.0 40.0 L170.0 40.0 L173.1 29.0 L179.2 51.0 L185.3 29.0 L191.4 51.0 L197.5 29.0 L203.6 51.0 L209.7 29.0 L215.8 51.0 L221.9 29.0 L228.1 51.0 L234.2 29.0 L240.3 51.0 L246.4 29.0 L252.5 51.0 L258.6 29.0 L264.7 51.0 L270.8 29.0 L276.9 51.0 L280.0 40.0 L290.0 40.0" class="sA"/>
<circle cx="297" cy="40" r="7" class="fillGold"/>
</g>
<g class="s2">
<line x1="304" y1="20" x2="304" y2="236" class="dash thin"/>
<rect x="6" y="92" width="130" height="64" rx="8" class="fillB sB"/>
<text x="71" y="119" class="bn b" text-anchor="middle">২. টানা হলো</text>
<text x="71" y="140" class="bn small" text-anchor="middle">দৈর্ঘ্য বেড়েছে</text>
<line x1="160" y1="98" x2="160" y2="150" class="thick"/>
<line x1="160" y1="100" x2="152" y2="107" class="thin"/>
<line x1="160" y1="109" x2="152" y2="116" class="thin"/>
<line x1="160" y1="118" x2="152" y2="125" class="thin"/>
<line x1="160" y1="127" x2="152" y2="134" class="thin"/>
<line x1="160" y1="136" x2="152" y2="143" class="thin"/>
<line x1="160" y1="145" x2="152" y2="152" class="thin"/>
<path d="M160.0 124.0 L170.0 124.0 L175.6 113.0 L186.7 135.0 L197.8 113.0 L208.9 135.0 L220.0 113.0 L231.1 135.0 L242.2 113.0 L253.3 135.0 L264.4 113.0 L275.6 135.0 L286.7 113.0 L297.8 135.0 L308.9 113.0 L320.0 135.0 L331.1 113.0 L342.2 135.0 L353.3 113.0 L364.4 135.0 L370.0 124.0 L380.0 124.0" class="sA"/>
<circle cx="387" cy="124" r="7" class="fillGold"/>
</g>
<g class="s3">
<line x1="398" y1="124" x2="446" y2="124" class="arrow thick sB"/>
<text x="452" y="129" class="bn tB" text-anchor="start">প্রযুক্ত বল</text>
</g>
<g class="s4">
<line x1="374" y1="154" x2="326" y2="154" class="arrow thick sC"/>
<text x="382" y="160" class="bn tC" text-anchor="start">প্রত্যয়নী বল</text>
</g>
<g class="s5">
<rect x="6" y="182" width="130" height="64" rx="8" class="fillC sC"/>
<text x="71" y="209" class="bn b" text-anchor="middle">৩. ছেড়ে দিলে</text>
<text x="71" y="230" class="bn small" text-anchor="middle">আগের দৈর্ঘ্য</text>
<line x1="160" y1="188" x2="160" y2="240" class="thick"/>
<line x1="160" y1="190" x2="152" y2="197" class="thin"/>
<line x1="160" y1="199" x2="152" y2="206" class="thin"/>
<line x1="160" y1="208" x2="152" y2="215" class="thin"/>
<line x1="160" y1="217" x2="152" y2="224" class="thin"/>
<line x1="160" y1="226" x2="152" y2="233" class="thin"/>
<line x1="160" y1="235" x2="152" y2="242" class="thin"/>
<path d="M160.0 214.0 L170.0 214.0 L173.1 203.0 L179.2 225.0 L185.3 203.0 L191.4 225.0 L197.5 203.0 L203.6 225.0 L209.7 203.0 L215.8 225.0 L221.9 203.0 L228.1 225.0 L234.2 203.0 L240.3 225.0 L246.4 203.0 L252.5 225.0 L258.6 203.0 L264.7 225.0 L270.8 203.0 L276.9 225.0 L280.0 214.0 L290.0 214.0" class="sA"/>
<circle cx="297" cy="214" r="7" class="fillGold"/>
<text x="326" y="219" class="bn small" text-anchor="start">বিকৃতি শেষ: এটাই স্থিতিস্থাপকতা</text>
</g>
</svg>
:::

ছবির ঘটনাগুলোর নাম জেনে নাও।

::: cards চারটি মূল শব্দ
- **বিকৃতি ঘটা**
  বল প্রয়োগে বস্তুর আকার, আকৃতি বা দৈর্ঘ্য বদলে যাওয়া। এখানে শব্দটির কোনো খারাপ অর্থ নেই।
- **প্রত্যয়নী বল**
  বিকৃতির কারণে বস্তুর ভেতরে তৈরি হওয়া পাল্টা বল (restoring force), যা বস্তুকে আগের অবস্থায় ফেরাতে চায়।
- **স্থিতিস্থাপকতা**
  বল সরালে বস্তুর আগের অবস্থায় ফিরে যাওয়ার ধর্ম।
- **স্থিতিস্থাপক সীমা**
  যে সীমা পর্যন্ত বল দিলে বস্তু পুরোপুরি ফিরতে পারে।
:::

::: formula স্থিতিস্থাপকতা ও স্থিতিস্থাপক সীমা
**স্থিতিস্থাপকতা (elasticity):** বল প্রয়োগে বস্তুতে বিকৃতি ঘটে; বল সরিয়ে নিলে যে ধর্মের জন্য বিকৃতি দূর হয়ে বস্তু আগের অবস্থায় ফিরে যায়, তাকে স্থিতিস্থাপকতা বলে।

**স্থিতিস্থাপক সীমা (elastic limit):** বল প্রয়োগের যে সীমা পেরিয়ে গেলে বস্তু আর আগের অবস্থায় ফিরতে পারে না, তাকে স্থিতিস্থাপক সীমা বলে। এই সীমা ছাড়ালে বস্তুতে **স্থায়ী বিকৃতি** ঘটতে পারে।
:::

একটা রড দিয়ে সীমার ব্যাপারটা সহজে দেখা যায়।

::: fig চিত্র: একই রড, দুই রকম ফল — অল্প বাঁকালে সোজা হয়, বেশি বাঁকালে বাঁকাই থাকে
<svg viewBox="0 0 540 206" width="520" class="anim">
<g class="s1">
<rect x="6" y="6" width="528" height="92" rx="8" class="fillC sC"/>
<text x="85" y="84" class="bn small" text-anchor="middle">সোজা রড</text>
<path d="M30 58 Q85 58 140 58" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
</g>
<g class="s2">
<line x1="152" y1="52" x2="186" y2="52" class="arrow"/>
<path d="M210 58 Q265 42 320 58" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
<text x="265" y="84" class="bn small" text-anchor="middle">অল্প বাঁকানো</text>
</g>
<g class="s3">
<line x1="332" y1="52" x2="366" y2="52" class="arrow"/>
<path d="M390 58 Q445 58 500 58" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
<text x="445" y="84" class="bn small b tC" text-anchor="middle">ছাড়লে আবার সোজা</text>
</g>
<g class="s4">
<rect x="6" y="106" width="528" height="92" rx="8" class="fillR sR"/>
<text x="85" y="184" class="bn small" text-anchor="middle">সোজা রড</text>
<path d="M30 158 Q85 158 140 158" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
</g>
<g class="s5">
<line x1="152" y1="152" x2="186" y2="152" class="arrow"/>
<path d="M210 158 Q265 78 320 158" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
<text x="265" y="184" class="bn small" text-anchor="middle">অনেক বেশি বাঁকানো</text>
</g>
<g class="s6">
<line x1="332" y1="152" x2="366" y2="152" class="arrow"/>
<path d="M390 158 Q445 102 500 158" style="fill:none;stroke:#8a6a3a;stroke-width:7;stroke-linecap:round"/>
<text x="445" y="184" class="bn small b tB" text-anchor="middle">ছাড়লেও বাঁকা</text>
</g>
</svg>
:::

::: compare সীমার ভেতরে বনাম সীমার বাইরে
| বিষয় | স্থিতিস্থাপক সীমার ভেতরে | স্থিতিস্থাপক সীমার বাইরে |
|---|---|---|
| প্রযুক্ত বল | তুলনামূলক কম | অতিরিক্ত বেশি |
| বল সরালে | পুরো আগের অবস্থায় ফেরে | পুরোপুরি ফেরে না |
| বিকৃতির ধরন | সাময়িক | স্থায়ী বিকৃতি থেকে যায় |
| হুকের সূত্র | খাটে | খাটে না |
| রডের উদাহরণ | অল্প বাঁকিয়ে ছাড়লে সোজা হয় | বেশি বাঁকালে বাঁকাই থাকে |
:::

### বিকৃতি (Strain)

::: concept বৃদ্ধি নয়, বৃদ্ধির অনুপাত
$10$ সেমি রাবার $1$ সেমি বাড়া আর $50$ সেমি রাবার $1$ সেমি বাড়া এক কথা নয়। প্রথমটি নিজের দৈর্ঘ্যের দশ ভাগের এক ভাগ বেড়েছে, দ্বিতীয়টি মাত্র পঞ্চাশ ভাগের এক ভাগ। তাই দেখতে হয়, *নিজের আদি দৈর্ঘ্যের তুলনায়* কতটুকু বদলাল।
:::

::: fig চিত্র: বৃদ্ধি সমান ($1$ সেমি), কিন্তু আপেক্ষিক পরিবর্তন সমান নয়
<svg viewBox="0 0 520 212" width="520" class="anim">
<g class="s1">
<rect x="20" y="40" width="70" height="24" rx="0" class="fillA sA"/>
<line x1="20" y1="28" x2="90" y2="28" class="arrow2 thin"/>
<text x="55" y="20" class="num" text-anchor="middle">10 cm</text>
</g>
<g class="s2">
<rect x="90" y="40" width="7" height="24" rx="0" class="fillRed"/>
<line x1="102" y1="52" x2="150" y2="52" class="lead"/>
<text x="156" y="57" class="bn tB" text-anchor="start">বৃদ্ধি 1 cm; বিকৃতি = 1/10 = 0.1</text>
</g>
<g class="s3">
<rect x="20" y="128" width="350" height="24" rx="0" class="fillA sA"/>
<line x1="20" y1="116" x2="370" y2="116" class="arrow2 thin"/>
<text x="195" y="108" class="num" text-anchor="middle">50 cm</text>
</g>
<g class="s4">
<rect x="370" y="128" width="7" height="24" rx="0" class="fillRed"/>
<line x1="373" y1="154" x2="373" y2="176" class="lead"/>
<text x="373" y="194" class="bn tB" text-anchor="middle">বৃদ্ধি 1 cm; বিকৃতি = 1/50 = 0.02</text>
</g>
</svg>
:::

::: formula বিকৃতি (strain)
বাইরে থেকে বল দিলে বস্তুর আকার বা দৈর্ঘ্যের যে **আপেক্ষিক পরিবর্তন** হয়, তাকে বিকৃতি বলে।
$$\text{বিকৃতি} = \frac{\text{দৈর্ঘ্যের পরিবর্তন}}{\text{আদি দৈর্ঘ্য}} = \frac{L-L_0}{L_0}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $L_0$ | আদি দৈর্ঘ্য (বল দেওয়ার আগে) | $\mathrm{m}$ |
| $L$ | বল দেওয়ার পরের দৈর্ঘ্য | $\mathrm{m}$ |
| $\dfrac{L-L_0}{L_0}$ | বিকৃতি | একক নেই |
:::

::: tip বিকৃতির একক নেই কেন?
লব ও হর দুটোই দৈর্ঘ্য। মিটারকে মিটার দিয়ে ভাগ করলে একক কেটে যায়, থাকে শুধু একটি সংখ্যা। তবে ভাগ করার আগে দুটো দৈর্ঘ্যকে **একই এককে** নিতে হবে।
:::

::: example বাড়তি উদাহরণ ১: বিকৃতি বের করা
$2\,\mathrm{m}$ লম্বা একটি তারে ভার ঝোলালে দৈর্ঘ্য হয় $2.001\,\mathrm{m}$। বিকৃতি কত?

::: sol
**দেওয়া আছে:** $L_0 = 2\,\mathrm{m}$, $L = 2.001\,\mathrm{m}$

**নির্ণেয়:** বিকৃতি

**সূত্র ও হিসাব:**
$$\begin{aligned}
\text{বিকৃতি} &= \frac{L-L_0}{L_0} \\[6pt]
&= \frac{2.001\,\mathrm{m}-2\,\mathrm{m}}{2\,\mathrm{m}} \\[6pt]
&= \frac{0.001}{2} = 5\times10^{-4}
\end{aligned}$$
**উত্তর:** $5\times10^{-4}$ (একক নেই)
:::
:::

### পীড়ন (Stress)

::: concept একই ভার, কার কষ্ট বেশি?
একটা ভারী ব্যাগ একটা চিকন সুতায় ঝোলাও, তারপর মোটা দড়িতে। ব্যাগের ওজন একই, কিন্তু চিকন সুতার প্রতিটি অংশকে অনেক বেশি টান সামলাতে হয়। তাই মোট বলের বদলে **একক ক্ষেত্রফলে** কতটা বল পড়ছে, সেটা দেখা দরকার।
:::

::: fig চিত্র: ভার সমান হলেও চিকন তারে পীড়ন বেশি
<svg viewBox="0 0 520 262" width="520" class="anim">
<g class="s1">
<line x1="110" y1="26" x2="190" y2="26" class="thick"/>
<line x1="113" y1="26" x2="120" y2="18" class="thin"/>
<line x1="123" y1="26" x2="130" y2="18" class="thin"/>
<line x1="133" y1="26" x2="140" y2="18" class="thin"/>
<line x1="143" y1="26" x2="150" y2="18" class="thin"/>
<line x1="153" y1="26" x2="160" y2="18" class="thin"/>
<line x1="163" y1="26" x2="170" y2="18" class="thin"/>
<line x1="173" y1="26" x2="180" y2="18" class="thin"/>
<line x1="183" y1="26" x2="190" y2="18" class="thin"/>
<rect x="147" y="26" width="6" height="130" rx="0" class="fillN sN"/>
<line x1="330" y1="26" x2="410" y2="26" class="thick"/>
<line x1="333" y1="26" x2="340" y2="18" class="thin"/>
<line x1="343" y1="26" x2="350" y2="18" class="thin"/>
<line x1="353" y1="26" x2="360" y2="18" class="thin"/>
<line x1="363" y1="26" x2="370" y2="18" class="thin"/>
<line x1="373" y1="26" x2="380" y2="18" class="thin"/>
<line x1="383" y1="26" x2="390" y2="18" class="thin"/>
<line x1="393" y1="26" x2="400" y2="18" class="thin"/>
<line x1="403" y1="26" x2="410" y2="18" class="thin"/>
<rect x="364" y="26" width="12" height="130" rx="0" class="fillN sN"/>
</g>
<g class="s2">
<path d="M134 156 H166 L176 190 H124 Z" class="fillBlue"/>
<line x1="150" y1="192" x2="150" y2="222" class="arrow thick sR"/>
<text x="162" y="216" class="lbl" text-anchor="start">W</text>
<path d="M354 156 H386 L396 190 H344 Z" class="fillBlue"/>
<line x1="370" y1="192" x2="370" y2="222" class="arrow thick sR"/>
<text x="382" y="216" class="lbl" text-anchor="start">W</text>
</g>
<g class="s3">
<line x1="147" y1="80" x2="108" y2="80" class="lead"/>
<text x="102" y="85" class="bn" text-anchor="end">প্রস্থচ্ছেদ A</text>
<line x1="376" y1="80" x2="410" y2="80" class="lead"/>
<text x="416" y="85" class="bn" text-anchor="start">প্রস্থচ্ছেদ 2A</text>
</g>
<g class="s4">
<text x="150" y="250" class="bn b tB" text-anchor="middle">পীড়ন = W/A (বেশি)</text>
<text x="370" y="250" class="bn b tC" text-anchor="middle">পীড়ন = W/(2A) (অর্ধেক)</text>
</g>
</svg>
:::

::: formula পীড়ন (stress)
বিকৃতির কারণে পদার্থের ভেতরে **একক ক্ষেত্রফলে** যে (প্রত্যয়নী) বল তৈরি হয়, তাকে পীড়ন বলে।
$$\text{পীড়ন} = \frac{F}{A}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $F$ | বিকৃতির ফলে তৈরি প্রত্যয়নী বল | $\mathrm{N}$ |
| $A$ | বস্তুর প্রস্থচ্ছেদের ক্ষেত্রফল | $\mathrm{m^2}$ |
| $\dfrac{F}{A}$ | পীড়ন | $\mathrm{N\,m^{-2}}$ বা $\mathrm{Pa}$ (প্যাসকেল) |
:::

পীড়নের রূপ চাপের মতোই: বল ভাগ ক্ষেত্রফল। তাই এককও এক, প্যাসকেল।

::: compare পীড়ন বনাম বিকৃতি
| বিষয় | পীড়ন | বিকৃতি |
|---|---|---|
| কী বোঝায় | একক ক্ষেত্রফলে তৈরি প্রত্যয়নী বল | আকার বা দৈর্ঘ্যের আপেক্ষিক পরিবর্তন |
| সূত্র | $\dfrac{F}{A}$ | $\dfrac{L-L_0}{L_0}$ |
| একক | $\mathrm{N\,m^{-2}}$ বা $\mathrm{Pa}$ | নেই |
| মাত্রা | $\mathrm{ML^{-1}T^{-2}}$ | মাত্রাহীন |
| কিসের উপর নির্ভর | বল ও প্রস্থচ্ছেদ | দৈর্ঘ্যের পরিবর্তন ও আদি দৈর্ঘ্য |
| সম্পর্ক | স্থিতিস্থাপক সীমায় বিকৃতির সমানুপাতিক | স্থিতিস্থাপক সীমায় পীড়নের সমানুপাতিক |
:::

::: warn পীড়ন আর চাপ কি একই?
একক এক হলেও ধারণা আলাদা। **চাপ** হলো বাইরে থেকে একক ক্ষেত্রফলে লম্বভাবে দেওয়া বল; **পীড়ন** হলো বিকৃতির কারণে বস্তুর *ভেতরে* একক ক্ষেত্রফলে তৈরি হওয়া প্রত্যয়নী বল।
:::

### হুকের সূত্র (Hooke's Law)

পীড়ন আর বিকৃতি চেনা হয়ে গেলে হুকের সূত্র এক লাইনের কথা: একটাকে দ্বিগুণ করলে অন্যটাও দ্বিগুণ হয়, যতক্ষণ সীমা পার না হচ্ছ।

::: formula হুকের সূত্র
স্থিতিস্থাপক সীমার ভেতরে পীড়ন ও বিকৃতি পরস্পরের সমানুপাতিক।
$$\text{পীড়ন} \propto \text{বিকৃতি}$$
$$\text{পীড়ন} = \text{ধ্রুবক} \times \text{বিকৃতি}$$
এই ধ্রুবকের নাম **স্থিতিস্থাপক গুণাঙ্ক**। প্রত্যেক পদার্থের জন্য এর নিজস্ব মান আছে।
$$\text{স্থিতিস্থাপক গুণাঙ্ক} = \frac{\text{পীড়ন}}{\text{বিকৃতি}} \qquad \text{একক: } \mathrm{N\,m^{-2}} \text{ বা } \mathrm{Pa}$$
:::

::: fig চিত্র: পীড়ন-বিকৃতি লেখচিত্র (গুণগত; মাপ অনুযায়ী নয়)
<svg viewBox="0 0 520 304" width="520" class="anim">
<rect x="70" y="24" width="160" height="226" class="fillC nostroke"/>
<rect x="230" y="24" width="220" height="226" class="fillR nostroke"/>
<text x="150" y="40" class="bn small b tC" text-anchor="middle">সীমার ভেতরে</text>
<text x="330" y="40" class="bn small b tB" text-anchor="middle">সীমার বাইরে</text>
<line x1="70" y1="250" x2="478" y2="250" class="axis"/>
<line x1="70" y1="250" x2="70" y2="18" class="axis"/>
<text x="470" y="272" class="bn" text-anchor="start">বিকৃতি</text>
<text x="60" y="30" class="bn" text-anchor="end">পীড়ন</text>
<text x="60" y="264" class="num" text-anchor="end">0</text>
<line x1="70" y1="250" x2="230" y2="110" pathLength="1" class="draw s1 thick sA"/>
<g class="s2">
<text x="128" y="236" class="bn small" text-anchor="start">হুকের সূত্র খাটে</text>
</g>
<g class="s3">
<circle cx="230" cy="110" r="4.5" class="fillRed"/>
<text x="78" y="88" class="bn small b" text-anchor="start">স্থিতিস্থাপক সীমা</text>
<line x1="142" y1="86" x2="226" y2="108" class="lead"/>
</g>
<path d="M230 110 C262 82 320 62 420 56" pathLength="1" class="draw s4 thick sB"/>
<g class="s5">
<line x1="420" y1="56" x2="198.3" y2="250" class="dash sD arrow"/>
<text x="338" y="168" class="bn small tD" text-anchor="start">বল সরানো হলো</text>
</g>
<g class="s6">
<line x1="70" y1="262" x2="198" y2="262" class="arrow2 sR"/>
<text x="134" y="284" class="bn b tB" text-anchor="middle">স্থায়ী বিকৃতি</text>
</g>
</svg>
:::

::: steps লেখচিত্রটি পড়ার ধাপ
1. **সরলরেখা অংশ:** মূলবিন্দু থেকে রেখা সোজা উঠেছে, অর্থাৎ পীড়ন ও বিকৃতি সমানুপাতিক। হুকের সূত্র এখানে খাটে।
2. **লাল বিন্দু:** এটি স্থিতিস্থাপক সীমা। এর আগ পর্যন্ত বল সরালে বস্তু পুরো ফিরে আসে।
3. **বাঁকা অংশ:** সীমা পেরোলে রেখা আর সোজা থাকে না; পীড়ন অল্প বাড়লেই বিকৃতি অনেক বাড়ে।
4. **বল সরানো:** সীমার বাইরে গিয়ে বল সরালে বিকৃতি শূন্যে ফেরে না। যেটুকু থেকে যায়, সেটাই স্থায়ী বিকৃতি।
:::

::: warn হুকের সূত্র লিখতে গিয়ে যা বাদ পড়ে
"স্থিতিস্থাপক সীমার ভেতরে" কথাটি না লিখলে সূত্রটি অসম্পূর্ণ থাকে। শর্তটি সব সময় লিখবে।
:::
