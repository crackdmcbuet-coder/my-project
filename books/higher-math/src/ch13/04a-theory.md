## ১৩.৪ পিরামিড ও সমবৃত্তভূমিক কোণক

প্রিজমের দুই প্রান্তে দুটি সমান ভূমি থাকে। এবার এমন ঘনবস্তু দেখব যার এক প্রান্তে ভূমি, আর অন্য প্রান্ত সরু হতে হতে **একটি বিন্দুতে** মিলে যায়। ভূমি বহুভুজ হলে সেটি পিরামিড, ভূমি বৃত্ত হলে কোণক।

::: compare এই অংশের দুই ঘনবস্তু এক নজরে
| বৈশিষ্ট্য | পিরামিড | সমবৃত্তভূমিক কোণক |
|---|---|---|
| ভূমি | বহুভুজ | বৃত্ত |
| পাশের তল | কয়েকটি ত্রিভুজ (সমতল) | একটি মাত্র বক্রতল |
| শীর্ষবিন্দু | একটি | একটি |
| হেলানো উচ্চতা | সুষম হলে $l=\sqrt{h^2+r^2}$, $r$ = ভূমির অন্তর্বৃত্তের ব্যাসার্ধ | $l=\sqrt{h^2+r^2}$, $r$ = ভূমির ব্যাসার্ধ |
| পাশের তলের ক্ষেত্রফল | $\dfrac12\times$ পরিসীমা $\times l$ (পার্শ্বতলগুলো সর্বসম হলে) | $\dfrac12\times$ পরিধি $\times l=\pi rl$ |
| আয়তন | $\dfrac13\times$ ভূমির ক্ষেত্রফল $\times h$ | $\dfrac13\pi r^2h$ |
:::

### পিরামিড (Pyramid)

::: concept তাঁবুর মতো ঘনবস্তু
মাটিতে একটি বহুভুজ আঁকো। তার ঠিক উপরে শূন্যে একটি বিন্দু ধরো। এবার বহুভুজের প্রতিটি কোণা থেকে ঐ বিন্দু পর্যন্ত টানটান দড়ি বাঁধো। পাশাপাশি দুই দড়ি আর মাটির একটি বাহু মিলে একটি করে **ত্রিভুজ** হয়। ত্রিভুজগুলো কাপড় দিয়ে ঢেকে দিলে যে তাঁবু হয়, তার আকৃতিই পিরামিড।
:::

::: formula পিরামিডের সংজ্ঞা
কোনো বহুভুজের উপর অবস্থিত যে ঘনবস্তুর একটি শীর্ষবিন্দু আছে এবং যার প্রত্যেকটি পার্শ্বতল ত্রিভুজাকার, তাকে **পিরামিড** বলে। বহুভুজটি তার **ভূমি**।

- ভূমি যেকোনো বহুভুজ হতে পারে, পার্শ্বতলগুলোও যেকোনো ধরনের ত্রিভুজ হতে পারে।
- ভূমির বাহু $n$ টি হলে পার্শ্বতলও $n$ টি।
:::

::: fig চিত্র: তিন রকম ভূমির উপর তিনটি পিরামিড (ভাঙা রেখা = পেছনের আড়াল হওয়া ধার)
<svg viewBox="0 22 540 222" width="520" class="anim">
<polygon points="29.3,193 113.3,205.8 150.7,177 66.7,164.2" class="fillA s1 thin" style="stroke:none"/>
<line x1="29.3" y1="193" x2="113.3" y2="205.8" pathLength="1" class="draw s1"/>
<line x1="113.3" y1="205.8" x2="150.7" y2="177" pathLength="1" class="draw s1"/>
<line x1="150.7" y1="177" x2="66.7" y2="164.2" class="dash thin s1"/>
<line x1="29.3" y1="193" x2="66.7" y2="164.2" class="dash thin s1"/>
<line x1="113.3" y1="205.8" x2="90" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="29.3" y1="193" x2="90" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="150.7" y1="177" x2="90" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="66.7" y1="164.2" x2="90" y2="48.7" class="dash thin s3"/>
<circle cx="90" cy="48.7" r="2.5" class="dot s2"/>
<text x="90" y="232" class="bn s1" text-anchor="middle">বর্গাকার ভূমি</text>
<text x="90" y="39.7" class="bn tB s2" text-anchor="middle">শীর্ষ</text>
<text x="90" y="192" class="bn small tA s1" text-anchor="middle">ভূমি</text>
<polygon points="328.2,190 301.8,167.6 231.4,169.3 214.4,192.7 274.2,205.5" class="fillB s1 thin" style="stroke:none"/>
<line x1="328.2" y1="190" x2="301.8" y2="167.6" class="dash thin s1"/>
<line x1="301.8" y1="167.6" x2="231.4" y2="169.3" class="dash thin s1"/>
<line x1="231.4" y1="169.3" x2="214.4" y2="192.7" class="dash thin s1"/>
<line x1="214.4" y1="192.7" x2="274.2" y2="205.5" pathLength="1" class="draw s1"/>
<line x1="328.2" y1="190" x2="274.2" y2="205.5" pathLength="1" class="draw s1"/>
<line x1="301.8" y1="167.6" x2="270" y2="48.7" class="dash thin s3"/>
<line x1="328.2" y1="190" x2="270" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="231.4" y1="169.3" x2="270" y2="48.7" class="dash thin s3"/>
<line x1="214.4" y1="192.7" x2="270" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="274.2" y1="205.5" x2="270" y2="48.7" pathLength="1" class="draw s3"/>
<circle cx="270" cy="48.7" r="2.5" class="dot s2"/>
<text x="270" y="232" class="bn s1" text-anchor="middle">পঞ্চভুজাকার ভূমি</text>
<text x="270" y="39.7" class="bn tB s2" text-anchor="middle">শীর্ষ</text>
<text x="247" y="190" class="bn small tA s1" text-anchor="middle">ভূমি</text>
<polygon points="507.7,190.7 493.2,170.7 435.5,165.1 392.3,179.3 406.8,199.3 464.5,204.9" class="fillC s1 thin" style="stroke:none"/>
<line x1="507.7" y1="190.7" x2="493.2" y2="170.7" class="dash thin s1"/>
<line x1="493.2" y1="170.7" x2="435.5" y2="165.1" class="dash thin s1"/>
<line x1="435.5" y1="165.1" x2="392.3" y2="179.3" class="dash thin s1"/>
<line x1="392.3" y1="179.3" x2="406.8" y2="199.3" pathLength="1" class="draw s1"/>
<line x1="406.8" y1="199.3" x2="464.5" y2="204.9" pathLength="1" class="draw s1"/>
<line x1="507.7" y1="190.7" x2="464.5" y2="204.9" pathLength="1" class="draw s1"/>
<line x1="493.2" y1="170.7" x2="450" y2="48.7" class="dash thin s3"/>
<line x1="507.7" y1="190.7" x2="450" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="435.5" y1="165.1" x2="450" y2="48.7" class="dash thin s3"/>
<line x1="392.3" y1="179.3" x2="450" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="406.8" y1="199.3" x2="450" y2="48.7" pathLength="1" class="draw s3"/>
<line x1="464.5" y1="204.9" x2="450" y2="48.7" pathLength="1" class="draw s3"/>
<circle cx="450" cy="48.7" r="2.5" class="dot s2"/>
<text x="450" y="232" class="bn s1" text-anchor="middle">ষড়ভুজাকার ভূমি</text>
<text x="450" y="39.7" class="bn tB s2" text-anchor="middle">শীর্ষ</text>
<text x="436" y="190" class="bn small tA s1" text-anchor="middle">ভূমি</text>
</svg>
:::

#### পিরামিডের বিভিন্ন অংশ

::: fig চিত্র: বর্গাকার ভূমির সুষম পিরামিড $PABCD$; $O$ ভূমির কেন্দ্র, $M$ হলো $AB$ বাহুর মধ্যবিন্দু
<svg viewBox="0 20 560 254" width="540" class="anim">
<polygon points="68.6,216.6 201,243 271.4,193.4 139,167" class="fillA thin s1" style="stroke:none"/>
<line x1="68.6" y1="216.6" x2="201" y2="243" pathLength="1" class="draw s1"/>
<line x1="201" y1="243" x2="271.4" y2="193.4" pathLength="1" class="draw s1"/>
<line x1="271.4" y1="193.4" x2="139" y2="167" class="dash thin s1"/>
<line x1="68.6" y1="216.6" x2="139" y2="167" class="dash thin s1"/>
<line x1="201" y1="243" x2="170" y2="47.4" pathLength="1" class="draw s2"/>
<line x1="68.6" y1="216.6" x2="170" y2="47.4" pathLength="1" class="draw s2"/>
<line x1="271.4" y1="193.4" x2="170" y2="47.4" pathLength="1" class="draw s2"/>
<line x1="139" y1="167" x2="170" y2="47.4" class="dash thin s2"/>
<polygon points="170,47.4 170,205 134.8,229.8" class="fillB thin s5" style="stroke:none"/>
<line x1="170" y1="47.4" x2="170" y2="205" class="dash aux s3"/>
<line x1="170" y1="205" x2="134.8" y2="229.8" pathLength="1" class="aux draw s4"/>
<line x1="170" y1="47.4" x2="134.8" y2="229.8" pathLength="1" class="hl draw s5"/>
<path d="M170 196 L162.6 201.2 L162.6 210.2" class="thin s4"/>
<circle cx="170" cy="205" r="2.5" class="dot s3"/>
<circle cx="134.8" cy="229.8" r="2.5" class="dot s4"/>
<circle cx="170" cy="47.4" r="2.5" class="dot s2"/>
<text x="170" y="37.4" class="bn s2" text-anchor="middle">P (শীর্ষ)</text>
<text x="182" y="201" class="lbl s3" text-anchor="middle">O</text>
<text x="132.8" y="247.8" class="lbl s4" text-anchor="middle">M</text>
<text x="175" y="165" class="lbl tA s3" text-anchor="start">h</text>
<text x="161.4" y="229.4" class="lbl tA s4" text-anchor="middle">r</text>
<text x="158" y="171.4" class="lbl tB s5" text-anchor="middle">l</text>
<text x="55.6" y="222.6" class="lbl s1" text-anchor="middle">A</text>
<text x="207" y="261" class="lbl s1" text-anchor="middle">B</text>
<text x="284.4" y="195.4" class="lbl s1" text-anchor="middle">C</text>
<text x="125" y="168" class="lbl s1" text-anchor="middle">D</text>
<text x="322" y="60" class="bn tA s3" text-anchor="start">h = PO : উচ্চতা</text>
<text x="322" y="88" class="bn tA s4" text-anchor="start">r = OM : ভূমির অন্তর্বৃত্তের ব্যাসার্ধ</text>
<text x="322" y="116" class="bn tB s5" text-anchor="start">l = PM : হেলানো উচ্চতা</text>
<text x="322" y="144" class="bn s2" text-anchor="start">PA, PB, PC, PD : ধার</text>
</svg>
:::

::: cards অংশগুলোর নাম
- **শীর্ষবিন্দু**
  যে বিন্দুতে সব পার্শ্বতল মিলেছে — চিত্রে $P$।
- **ধার**
  শীর্ষবিন্দু ও ভূমির কোনো কৌণিক বিন্দুর সংযোজক রেখা — $PA, PB, PC, PD$।
- **উচ্চতা $h$**
  শীর্ষ থেকে ভূমির উপর লম্বের দৈর্ঘ্য — $PO$।
- **হেলানো উচ্চতা $l$**
  পার্শ্বতলের ত্রিভুজের উচ্চতা, অর্থাৎ শীর্ষ থেকে ভূমির বাহুর উপর লম্ব — $PM$।
:::

::: formula সুষম পিরামিড
ভূমি **সুষম বহুভুজ** এবং পার্শ্বতলগুলো **সর্বসম ত্রিভুজ** হলে পিরামিডটিকে **সুষম পিরামিড** বলে। এর শীর্ষ থাকে ভূমির কেন্দ্রের ঠিক উপরে।

আলাদা কিছু বলা না থাকলে "পিরামিড" বলতে সাধারণত **বর্গাকার ভূমির উপর চারটি সর্বসম ত্রিভুজে ঘেরা** ঘনবস্তুকেই বোঝায় — মিসরের বিখ্যাত পিরামিডগুলো যেমন।
:::

::: warn ধার, উচ্চতা, হেলানো উচ্চতা — তিনটি আলাদা দৈর্ঘ্য
চিত্রে $PO$, $PM$ ও $PA$ তিনটিই শীর্ষ থেকে নেমেছে, কিন্তু $PO<PM<PA$। আয়তনে লাগে $PO=h$, পার্শ্বতলের ক্ষেত্রফলে লাগে $PM=l$। ধার $PA$-কে কখনোই হেলানো উচ্চতা ধরো না।
:::

### পিরামিডের সমগ্রতল ও আয়তন

::: concept খুলে মেলে ধরলেই সমগ্রতল
কাগজের পিরামিডের ধারগুলো কেটে মেলে দিলে পাওয়া যায় মাঝখানে ভূমি আর তার চারদিকে ত্রিভুজগুলো। এদের মোট ক্ষেত্রফলই পিরামিডের সমগ্রতলের ক্ষেত্রফল। সুষম পিরামিডে সব ত্রিভুজের উচ্চতা একই $l$।
:::

::: fig চিত্র: বর্গাকার ভূমির পিরামিডের জাল (net) — ভাঁজ করলে পিরামিড
<svg viewBox="0 34 540 276" width="452" class="anim">
<polygon points="145,130 215,130 215,200 145,200" class="fillA thick s1"/>
<polygon points="145,130 215,130 180,39" class="fillB s2"/>
<polygon points="215,130 215,200 306,165" class="fillB s3"/>
<polygon points="215,200 145,200 180,291" class="fillB s4"/>
<polygon points="145,200 145,130 54,165" class="fillB s5"/>
<line x1="180" y1="130" x2="180" y2="39" class="dash hl s6"/>
<line x1="215" y1="165" x2="306" y2="165" class="dash hl s6"/>
<line x1="180" y1="200" x2="180" y2="291" class="dash hl s6"/>
<line x1="145" y1="165" x2="54" y2="165" class="dash hl s6"/>
<path d="M180 122 L188 122 L188 130" class="thin s6"/>
<text x="180" y="170" class="bn tA s1" text-anchor="middle">ভূমি</text>
<text x="180" y="193" class="lbl s1" text-anchor="middle">a</text>
<text x="173" y="102" class="lbl tB s6" text-anchor="end">l</text>
<text x="241" y="160" class="lbl tB s6" text-anchor="middle">l</text>
<line x1="325" y1="165" x2="362" y2="165" class="aux arrow s7"/>
<polygon points="407.7,210.4 469.5,222.7 502.3,199.6 440.5,187.3" class="fillA thin s8" style="stroke:none"/>
<line x1="407.7" y1="210.4" x2="469.5" y2="222.7" pathLength="1" class="draw s8"/>
<line x1="469.5" y1="222.7" x2="502.3" y2="199.6" pathLength="1" class="draw s8"/>
<line x1="502.3" y1="199.6" x2="440.5" y2="187.3" class="dash thin s8"/>
<line x1="407.7" y1="210.4" x2="440.5" y2="187.3" class="dash thin s8"/>
<line x1="469.5" y1="222.7" x2="455" y2="127.1" pathLength="1" class="draw s8"/>
<line x1="407.7" y1="210.4" x2="455" y2="127.1" pathLength="1" class="draw s8"/>
<line x1="502.3" y1="199.6" x2="455" y2="127.1" pathLength="1" class="draw s8"/>
<line x1="440.5" y1="187.3" x2="455" y2="127.1" class="dash thin s8"/>
<line x1="455" y1="127.1" x2="438.6" y2="216.6" class="dash hl s8"/>
<text x="456" y="191.5" class="lbl tB s8" text-anchor="middle">l</text>
<text x="434.6" y="233.6" class="lbl s8" text-anchor="middle">a</text>
<text x="344" y="155" class="bn tA s7" text-anchor="middle">ভাঁজ</text>
</svg>
:::

::: formula পিরামিডের সূত্র
**(ক) সমগ্রতলের ক্ষেত্রফল** = ভূমির ক্ষেত্রফল + পার্শ্বতলগুলোর ক্ষেত্রফল

পার্শ্বতলগুলো **সর্বসম ত্রিভুজ হলে**

$$\text{সমগ্রতল}=\text{ভূমির ক্ষেত্রফল}+\frac12\,(\text{ভূমির পরিধি}\times\text{হেলানো উচ্চতা})$$

উচ্চতা $h$ এবং ভূমির অন্তর্বৃত্তের ব্যাসার্ধ $r$ হলে হেলানো উচ্চতা $l=\sqrt{h^2+r^2}$ (শর্ত: শীর্ষ থেকে লম্ব ভূমির অন্তর্বৃত্তের কেন্দ্রে পড়বে; সুষম পিরামিডে সব সময় তা-ই হয়)

**(খ) আয়তন** $=\dfrac13\times$ ভূমির ক্ষেত্রফল $\times$ উচ্চতা
:::

(এখানে ভূমির *পরিধি* মানে বহুভুজটির পরিসীমা।)

**সমগ্রতলের সূত্র কেন সত্য:** সুষম পিরামিডের ভূমির বাহু $n$ টি, প্রতিটি $a$ হলে প্রতিটি পার্শ্বতলের ক্ষেত্রফল $\dfrac12 al$। অতএব

$$\begin{aligned}
\text{পার্শ্বতলগুলোর ক্ষেত্রফল} &= n\times\frac12 al \\
&= \frac12\times(na)\times l \\
&= \frac12\times\text{পরিসীমা}\times l
\end{aligned}$$

**হেলানো উচ্চতার সূত্র কেন সত্য:** উপরের সুষম পিরামিডে $PA=PB$ ও $OA=OB$, আর $M$ হলো $AB$-এর মধ্যবিন্দু; তাই $PM\perp AB$ ও $OM\perp AB$। অর্থাৎ $PM=l$ এবং $OM=r$। আবার $PO$ ভূমিতলের উপর লম্ব, তাই ভূমির রেখা $OM$-এর উপরও লম্ব। সমকোণী $\triangle POM$-এ $PO=h$, $OM=r$ এবং অতিভুজ $PM=l$। পিথাগোরাসের উপপাদ্য থেকে $l^2=h^2+r^2$।

**আয়তনে $\dfrac13$ কোথা থেকে আসে:** একটি বিশেষ পিরামিড দিয়ে মিলিয়ে দেখা যায়। $2h$ বাহুর একটি ঘনকের কেন্দ্রকে আটটি কৌণিক বিন্দুর সাথে যোগ করো।

::: fig চিত্র: একটি ঘনক ভেঙে ছয়টি সর্বসম পিরামিড; নিচেরটি রঙিন
<svg viewBox="0 54 560 196" width="520" class="anim">
<polygon points="58.9,208.5 164.8,227.8 221.1,191.5 115.2,172.2" class="fillB thin s3" style="stroke:none"/>
<polygon points="140,143.6 58.9,208.5 164.8,227.8" class="fillB thin s3" style="stroke:none"/>
<polygon points="140,143.6 164.8,227.8 221.1,191.5" class="fillB thin s3" style="stroke:none"/>
<line x1="58.9" y1="208.5" x2="164.8" y2="227.8" pathLength="1" class="draw s1"/>
<line x1="164.8" y1="227.8" x2="221.1" y2="191.5" pathLength="1" class="draw s1"/>
<line x1="221.1" y1="191.5" x2="115.2" y2="172.2" class="dash thin s1"/>
<line x1="58.9" y1="208.5" x2="115.2" y2="172.2" class="dash thin s1"/>
<line x1="58.9" y1="95.7" x2="164.8" y2="115" pathLength="1" class="draw s1"/>
<line x1="164.8" y1="115" x2="221.1" y2="78.8" pathLength="1" class="draw s1"/>
<line x1="221.1" y1="78.8" x2="115.2" y2="59.5" pathLength="1" class="draw s1"/>
<line x1="58.9" y1="95.7" x2="115.2" y2="59.5" pathLength="1" class="draw s1"/>
<line x1="164.8" y1="227.8" x2="164.8" y2="115" pathLength="1" class="draw s1"/>
<line x1="58.9" y1="208.5" x2="58.9" y2="95.7" pathLength="1" class="draw s1"/>
<line x1="221.1" y1="191.5" x2="221.1" y2="78.8" pathLength="1" class="draw s1"/>
<line x1="115.2" y1="172.2" x2="115.2" y2="59.5" class="dash thin s1"/>
<line x1="140" y1="143.6" x2="58.9" y2="95.7" class="dash thin s2"/>
<line x1="140" y1="143.6" x2="164.8" y2="115" class="dash thin s2"/>
<line x1="140" y1="143.6" x2="221.1" y2="78.8" class="dash thin s2"/>
<line x1="140" y1="143.6" x2="115.2" y2="59.5" class="dash thin s2"/>
<line x1="140" y1="143.6" x2="115.2" y2="172.2" class="dash thin s2"/>
<line x1="140" y1="143.6" x2="58.9" y2="208.5" class="hl s3"/>
<line x1="140" y1="143.6" x2="164.8" y2="227.8" class="hl s3"/>
<line x1="140" y1="143.6" x2="221.1" y2="191.5" class="hl s3"/>
<circle cx="140" cy="143.6" r="2.5" class="dot s2"/>
<text x="153" y="148.5" class="lbl s2" text-anchor="middle">O</text>
<text x="105.8" y="237.1" class="lbl s1" text-anchor="middle">2h</text>
<text x="43.9" y="157.1" class="lbl s1" text-anchor="middle">2h</text>
<text x="262" y="96" class="bn s2" text-anchor="start">কেন্দ্র O থেকে 8টি কৌণিক বিন্দু যোগ করলে</text>
<text x="262" y="120" class="bn s2" text-anchor="start">6টি সর্বসম পিরামিড পাওয়া যায়</text>
<text x="262" y="152" class="bn tB s3" text-anchor="start">প্রতিটির ভূমি (2h)², উচ্চতা h</text>
</svg>
:::

ছয়টি পিরামিড সর্বসম, আর একসাথে তারা পুরো ঘনক। তাই একটির আয়তন

$$\begin{aligned}
V &= \frac16\times(2h)^3 = \frac{8h^3}{6} \\
&= \frac13\times 4h^2\times h \\
&= \frac13\times(2h)^2\times h
\end{aligned}$$

অর্থাৎ $\dfrac13\times$ ভূমির ক্ষেত্রফল $\times$ উচ্চতা। এটি কেবল এই বিশেষ আকারের জন্য যাচাই; সব পিরামিডের জন্যও একই সূত্র খাটে, তার সাধারণ প্রমাণ উচ্চতর শ্রেণির বিষয়।

::: steps সুষম পিরামিডের অঙ্ক করার ধাপ
1. **$r$ বের করো:** ভূমির কেন্দ্র থেকে বাহুর লম্ব দূরত্ব। বর্গের বাহু $a$ হলে $r=\dfrac a2$।
2. **$l$ বের করো:** $l=\sqrt{h^2+r^2}$।
3. **ভূমি মাপো:** ভূমির ক্ষেত্রফল ও পরিসীমা লেখো।
4. **সূত্রে বসাও:** সমগ্রতলে $l$, আয়তনে $h$।
:::

::: tip $r$ মনে রাখার তালিকা
সুষম ভূমির বাহু $a$ হলে কেন্দ্র থেকে বাহুর লম্ব দূরত্ব $r$:

| ভূমি | $r$ | ভূমির ক্ষেত্রফল |
|---|---|---|
| সমবাহু ত্রিভুজ | $\dfrac{a}{2\sqrt3}$ | $\dfrac{\sqrt3}{4}a^2$ |
| বর্গ | $\dfrac a2$ | $a^2$ |
| সুষম ষড়ভুজ | $\dfrac{\sqrt3}{2}a$ | $\dfrac{3\sqrt3}{2}a^2$ |
:::

::: example উদাহরণ ৩
একটি পিরামিডের ভূমি $10$ সেমি বাহুবিশিষ্ট বর্গ এবং উচ্চতা $12$ সেমি। এর সমগ্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
পিরামিডটি সুষম ধরা হয়েছে, অর্থাৎ শীর্ষ $P$ ভূমির কেন্দ্র $O$-এর ঠিক উপরে। $O$ থেকে যেকোনো বাহুর লম্ব দূরত্ব $r=\dfrac{10}{2}=5$ সেমি, আর $h=12$ সেমি।

::: fig চিত্র: পিরামিড এবং তার ভেতরের সমকোণী $\triangle POM$
<svg viewBox="0 48 400 204" width="380" class="anim">
<polygon points="65.6,208.5 162.7,227.9 214.4,191.5 117.3,172.1" class="fillA thin s1" style="stroke:none"/>
<line x1="65.6" y1="208.5" x2="162.7" y2="227.9" pathLength="1" class="draw s1"/>
<line x1="162.7" y1="227.9" x2="214.4" y2="191.5" pathLength="1" class="draw s1"/>
<line x1="214.4" y1="191.5" x2="117.3" y2="172.1" class="dash thin s1"/>
<line x1="65.6" y1="208.5" x2="117.3" y2="172.1" class="dash thin s1"/>
<line x1="162.7" y1="227.9" x2="140" y2="77.6" pathLength="1" class="draw s2"/>
<line x1="65.6" y1="208.5" x2="140" y2="77.6" pathLength="1" class="draw s2"/>
<line x1="214.4" y1="191.5" x2="140" y2="77.6" pathLength="1" class="draw s2"/>
<line x1="117.3" y1="172.1" x2="140" y2="77.6" class="dash thin s2"/>
<polygon points="140,77.6 140,200 114.2,218.2" class="fillB thin s4" style="stroke:none"/>
<line x1="140" y1="77.6" x2="140" y2="200" class="dash aux s3"/>
<line x1="140" y1="200" x2="114.2" y2="218.2" class="aux s3"/>
<line x1="140" y1="77.6" x2="114.2" y2="218.2" pathLength="1" class="hl draw s4"/>
<path d="M140 191 L132.6 196.2 L132.6 205.2" class="thin s3"/>
<text x="140" y="68.6" class="lbl s2" text-anchor="middle">P</text>
<text x="152" y="197" class="lbl s3" text-anchor="middle">O</text>
<text x="110.2" y="236.2" class="lbl s3" text-anchor="middle">M</text>
<text x="203.6" y="221.7" class="num s1" text-anchor="middle">10</text>
<polygon points="300,205 355,205 300,73" class="fillB s5"/>
<path d="M300 195 h10 v10" class="thin s5"/>
<text x="294" y="145" class="num tA s5" text-anchor="end">12</text>
<text x="327" y="223" class="num tA s5" text-anchor="middle">5</text>
<text x="336" y="137" class="num tB s6" text-anchor="start">13</text>
<text x="300" y="65" class="lbl s5" text-anchor="middle">P</text>
<text x="290" y="219" class="lbl s5" text-anchor="middle">O</text>
<text x="366" y="215" class="lbl s5" text-anchor="middle">M</text>
</svg>
:::

$$\begin{aligned}
\text{হেলানো উচ্চতা } l &= \sqrt{h^2+r^2} = \sqrt{12^2+5^2} \\
&= \sqrt{169} = 13 \text{ সেমি}
\end{aligned}$$

ভূমির ক্ষেত্রফল $=10\times10=100$ বর্গ সেমি এবং পরিসীমা $=4\times10=40$ সেমি।

$$\begin{aligned}
\text{সমগ্রতল} &= 100+\frac12\times40\times13 \\
&= 100+260 = 360 \text{ বর্গ সেমি}
\end{aligned}$$

$$\begin{aligned}
\text{আয়তন} &= \frac13\times100\times12 \\
&= 400 \text{ ঘন সেমি}
\end{aligned}$$

**উত্তর:** সমগ্রতলের ক্ষেত্রফল $360$ বর্গ সেমি, আয়তন $400$ ঘন সেমি।
:::
:::
