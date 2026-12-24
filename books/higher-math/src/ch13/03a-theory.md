## ১৩.৩ ঘনবস্তু, আয়তাকার ঘনবস্তু, ঘনক ও প্রিজম

বিন্দু, রেখা ও সমতল চেনা হয়েছে। এবার কয়েকটি তল মিলে জায়গা ঘিরে ফেললে যে বস্তু তৈরি হয়, তার তলের ক্ষেত্রফল ও আয়তন মাপা শিখব।

### ঘনবস্তু (solid)

::: concept ঘনবস্তু মানে জায়গা দখল করা
টেবিলে একটি বই রাখলে ঠিক ওই জায়গায় আর কিছু রাখা যায় না, কারণ বইটি কিছুটা **স্থান (space)** দখল করে আছে। ইট, বাক্স, বল, এমনকি একটি ভাঙা পাথরও একইভাবে স্থান দখল করে। এরা সবাই ঘনবস্তু।
:::

::: formula ঘনবস্তু, পৃষ্ঠতল ও ধার
- **ঘনবস্তু (solid):** সমতল বা বক্রতল দিয়ে ঘেরা যে বস্তু শূন্যের কিছুটা স্থান দখল করে থাকে।
- **পৃষ্ঠতল (surface):** যে তলগুলো ঘনবস্তুকে ঘিরে রাখে।
- **ধার (edge):** দুটি পৃষ্ঠতল (সমতল) যে রেখায় পরস্পরকে ছেদ করে।
:::

**কমপক্ষে কয়টি তল লাগে?** সমতলে দুটি সরলরেখা কোনো জায়গা ঘিরতে পারে না, কমপক্ষে তিনটি লাগে। তেমনি তিনটি সমতল দিয়ে জায়গা ঘিরতে গেলে একদিক খোলা থেকে যায়। চতুর্থ সমতলটি সেই মুখ বন্ধ করে। তাই জগতে কোনো স্থান ঘিরতে **অন্তত চারটি সমতল** দরকার।

::: fig চিত্র: তিনটি রেখা সমতলের জায়গা ঘেরে, চারটি সমতল জগতের স্থান ঘেরে
<svg viewBox="0 0 460 214" width="430" class="anim">
<polygon points="40,160 170,160 95,50" class="fillA s4"/>
<line x1="22" y1="160" x2="188" y2="160" pathLength="1" class="draw s1"/>
<line x1="180.1" y1="174.9" x2="84.9" y2="35.1" pathLength="1" class="draw s2"/>
<line x1="103" y1="33.9" x2="32" y2="176.1" pathLength="1" class="draw s3"/>
<text x="105" y="204" class="bn s4" text-anchor="middle">সমতলে: কমপক্ষে ৩টি রেখা</text>
<polygon points="345,30 270,140 365,172" class="fillA s5"/>
<polygon points="345,30 365,172 425,115" class="fillB s6"/>
<line x1="270" y1="140" x2="425" y2="115" class="dash thin s7"/>
<text x="345" y="204" class="bn s8" text-anchor="middle">জগতে: কমপক্ষে ৪টি সমতল</text>
</svg>
:::

বক্রতল হলে একটিই যথেষ্ট। ক্রিকেট বল মাত্র একটি বক্রতল দিয়ে ঘেরা।

| ঘনবস্তু | পৃষ্ঠতল | ধার |
|---|---|---|
| বাক্স বা ইট | $6$টি সমতল | $12$টি |
| চারটি ত্রিভুজে ঘেরা ঘনবস্তু | $4$টি সমতল | $6$টি |
| ক্রিকেট বল | $1$টি বক্রতল | নেই |

::: compare সুষম ও বিষম ঘনবস্তু
| বৈশিষ্ট্য | সুষম ঘনবস্তু | বিষম ঘনবস্তু |
|:---|:---|:---|
| আকৃতি | নির্দিষ্ট জ্যামিতিক আকৃতি আছে | নির্দিষ্ট আকৃতি নেই |
| উদাহরণ | বই, আস্ত ইট, বাক্স, গোলাকার বল | পাথর বা কাঠের খণ্ড, ইটের টুকরা, কয়লা, শুকনা এঁটেল মাটির ঢেলা |
| আয়তন নির্ণয় | কয়েকটি মাপ নিয়ে সূত্রে বসালেই হয় | সরাসরি সূত্র নেই; যেমন, পানিতে ডুবিয়ে সরে যাওয়া পানির আয়তন মাপা যায় |
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৯২)
ক) একটি সুষম ও একটি বিষম ঘনবস্তুর নাম লেখো।

খ) উল্লিখিত ঘনবস্তুগুলোর কয়েকটি ব্যবহার লেখো।

::: sol নমুনা উত্তর
**(ক)** সুষম ঘনবস্তু: একটি আস্ত ইট। বিষম ঘনবস্তু: একটি ভাঙা পাথরের খণ্ড।

**(খ)** ব্যবহার:

- **ইট:** দেয়াল ও দালান তৈরি, রাস্তা বাঁধানো, ভারী কিছু ঠেস দেওয়া। সব ইটের আকৃতি সমান বলে গাঁথুনি সমান হয়।
- **পাথরের খণ্ড:** ঢালাইয়ের কংক্রিট, রেললাইনের নিচের স্তর, নদীর পাড় রক্ষা। আকৃতি এলোমেলো বলে খণ্ডগুলো একে অপরের খাঁজে আটকে থাকে।

(তুমি নিজের দেখা অন্য বস্তুও লিখতে পারো।)
:::
:::

### সুষম ঘনবস্তুর আয়তন ও তলের ক্ষেত্রফল

**তলের ক্ষেত্রফল** বলে বস্তুটি মুড়তে কতটা কাগজ লাগবে; একক *বর্গ একক*। **আয়তন** বলে বস্তুটি কতটা স্থান দখল করে; একক *ঘন একক*।

### ১. আয়তিক ঘন বা আয়তাকার ঘনবস্তু (Rectangular Parallelopiped)

::: concept হেলানো বাক্স থেকে সোজা বাক্স
একগাদা কার্ড সোজা করে সাজালে তা একটি বাক্সের মতো। গাদাটি একদিকে ঠেলে হেলিয়ে দিলে পাশের আয়তগুলো সামান্তরিক হয়ে যায়, কিন্তু মুখোমুখি তলগুলো সমান্তরালই থাকে। হেলানো বাক্সটি *সামান্তরিক ঘনবস্তু*; সব তল আয়ত হলে তা *আয়তাকার ঘনবস্তু*; সব তল বর্গ হলে *ঘনক*।
:::

::: formula তিনটি সংজ্ঞা
- **সামান্তরিক ঘনবস্তু:** তিন জোড়া সমান্তরাল সমতল দ্বারা আবদ্ধ ঘনবস্তু। এর ছয়টি তলের প্রতিটি সামান্তরিক, বিপরীত তলগুলো সর্বসম, আর ধার $12$টি।
- **আয়তাকার ঘনবস্তু:** যে সামান্তরিক ঘনবস্তুর পৃষ্ঠতলগুলো আয়তক্ষেত্র।
- **ঘনক (Cube):** যে আয়তাকার ঘনবস্তুর পৃষ্ঠতলগুলো বর্গক্ষেত্র।
:::

::: fig চিত্র: শর্ত যত বাড়ে, আকৃতি তত বিশেষ হয়
<svg viewBox="0 0 530 196" width="500">
<polygon points="24,135 104,135 122,73 42,73" class="fillA"/>
<line x1="58" y1="109" x2="138" y2="109" class="dash thin"/>
<line x1="24" y1="135" x2="58" y2="109" class="dash thin"/>
<line x1="138" y1="109" x2="156" y2="47"/>
<line x1="104" y1="135" x2="138" y2="109"/>
<line x1="156" y1="47" x2="76" y2="47"/>
<line x1="122" y1="73" x2="156" y2="47"/>
<line x1="76" y1="47" x2="58" y2="109" class="dash thin"/>
<line x1="42" y1="73" x2="76" y2="47"/>
<polygon points="210,135 306,135 306,77 210,77" class="fillB"/>
<line x1="244" y1="109" x2="340" y2="109" class="dash thin"/>
<line x1="210" y1="135" x2="244" y2="109" class="dash thin"/>
<line x1="340" y1="109" x2="340" y2="51"/>
<line x1="306" y1="135" x2="340" y2="109"/>
<line x1="340" y1="51" x2="244" y2="51"/>
<line x1="306" y1="77" x2="340" y2="51"/>
<line x1="244" y1="51" x2="244" y2="109" class="dash thin"/>
<line x1="210" y1="77" x2="244" y2="51"/>
<polygon points="400,135 466,135 466,69 400,69" class="fillC"/>
<line x1="430" y1="107" x2="496" y2="107" class="dash thin"/>
<line x1="400" y1="135" x2="430" y2="107" class="dash thin"/>
<line x1="496" y1="107" x2="496" y2="41"/>
<line x1="466" y1="135" x2="496" y2="107"/>
<line x1="496" y1="41" x2="430" y2="41"/>
<line x1="466" y1="69" x2="496" y2="41"/>
<line x1="430" y1="41" x2="430" y2="107" class="dash thin"/>
<line x1="400" y1="69" x2="430" y2="41"/>
<text x="85" y="166" class="bn" text-anchor="middle">সামান্তরিক ঘনবস্তু</text>
<text x="273" y="166" class="bn" text-anchor="middle">আয়তাকার ঘনবস্তু</text>
<text x="447" y="166" class="bn" text-anchor="middle">ঘনক</text>
<text x="85" y="186" class="bn small" text-anchor="middle">ছয়টি সামান্তরিক</text>
<text x="273" y="186" class="bn small" text-anchor="middle">ছয়টি আয়তক্ষেত্র</text>
<text x="447" y="186" class="bn small" text-anchor="middle">ছয়টি বর্গক্ষেত্র</text>
<line x1="168" y1="100" x2="196" y2="100" class="arrow sB"/>
<line x1="354" y1="100" x2="384" y2="100" class="arrow sB"/>
</svg>
:::

::: fig চিত্র: আয়তাকার ঘনবস্তু $ABCD\text{-}A'B'C'D'$; $AB=a$, $AD=b$, $AA'=c$ এবং কর্ণ $BD'$
<svg viewBox="0 0 360 232" width="350" class="anim">
<polygon points="60,200 260,200 124,148" class="fillB nostroke s5"/>
<line x1="60" y1="200" x2="260" y2="200" pathLength="1" class="draw s1"/>
<line x1="260" y1="200" x2="324" y2="148" pathLength="1" class="draw s1"/>
<line x1="60" y1="200" x2="124" y2="148" class="dash s1"/>
<line x1="124" y1="148" x2="324" y2="148" class="dash s1"/>
<line x1="60" y1="200" x2="60" y2="100" pathLength="1" class="draw s2"/>
<line x1="260" y1="200" x2="260" y2="100" pathLength="1" class="draw s2"/>
<line x1="324" y1="148" x2="324" y2="48" pathLength="1" class="draw s2"/>
<line x1="124" y1="148" x2="124" y2="48" class="dash s2"/>
<line x1="60" y1="100" x2="260" y2="100" pathLength="1" class="draw s3"/>
<line x1="260" y1="100" x2="324" y2="48" pathLength="1" class="draw s3"/>
<line x1="324" y1="48" x2="124" y2="48" pathLength="1" class="draw s3"/>
<line x1="124" y1="48" x2="60" y2="100" pathLength="1" class="draw s3"/>
<line x1="260" y1="200" x2="124" y2="148" class="dash aux s5"/>
<line x1="260" y1="200" x2="124" y2="48" pathLength="1" class="draw hl thick s6"/>
<path d="M133.3 151.6 L133.3 141.6 L124 138" class="thin s5"/>
<text x="48" y="208" class="lbl s1" text-anchor="middle">A</text>
<text x="272" y="212" class="lbl s1" text-anchor="middle">B</text>
<text x="337" y="153" class="lbl s1" text-anchor="middle">C</text>
<text x="112" y="145" class="lbl s1" text-anchor="middle">D</text>
<text x="46" y="103" class="lbl s3" text-anchor="middle">A′</text>
<text x="248" y="114" class="lbl s3" text-anchor="middle">B′</text>
<text x="338" y="48" class="lbl s3" text-anchor="middle">C′</text>
<text x="114" y="42" class="lbl s3" text-anchor="middle">D′</text>
<text x="160" y="220" class="lbl tB s4" text-anchor="middle">a</text>
<text x="298" y="188" class="lbl tB s4" text-anchor="middle">b</text>
<text x="337" y="102" class="lbl tB s4" text-anchor="middle">c</text>
</svg>
:::

::: cards চিত্রের ৬টি তল ও ১২টি ধার
- **তল: নিচ ও উপর**
  $ABCD$ ও $A'B'C'D'$
- **তল: সামনে ও পেছন**
  $ABB'A'$ ও $DCC'D'$
- **তল: বাম ও ডান**
  $ADD'A'$ ও $BCC'B'$
- **৪টি ধার, দৈর্ঘ্য $a$**
  $AB$, $CD$, $A'B'$, $C'D'$
- **৪টি ধার, দৈর্ঘ্য $b$**
  $AD$, $BC$, $A'D'$, $B'C'$
- **৪টি ধার, দৈর্ঘ্য $c$**
  $AA'$, $BB'$, $CC'$, $DD'$
:::

ঘনবস্তুটির **কর্ণ** হলো এমন দুটি শীর্ষের সংযোজক রেখাংশ, যারা একই তলে নেই। চিত্রে $BD'$ একটি কর্ণ। এমন কর্ণ মোট চারটি: $BD',\ AC',\ CA',\ DB'$। আয়তাকার ঘনবস্তুতে চারটিরই দৈর্ঘ্য সমান।

::: formula আয়তাকার ঘনবস্তুর তিনটি সূত্র
দৈর্ঘ্য $AB=a$, প্রস্থ $AD=b$ ও উচ্চতা $AA'=c$ একক হলে,

- **ক) সমগ্র তলের ক্ষেত্রফল** $= 2(ab+bc+ca)$ বর্গ একক
- **খ) আয়তন** $= abc$ ঘন একক
- **গ) কর্ণ** $= \sqrt{a^2+b^2+c^2}$ একক
:::

#### ক) সমগ্র তলের সূত্রটি কেন সত্য

বাক্সটির ভাঁজ খুলে মেঝেতে বিছিয়ে দাও। ছয়টি আয়ত পাওয়া যায়, যারা তিনটি সমান জোড়ায় ভাগ হয়।

::: fig চিত্র: আয়তাকার ঘনবস্তুর ভাঁজ খোলা রূপ; একই রঙের দুটি তল সমান
<svg viewBox="0 0 440 304" width="400" class="anim">
<rect x="80" y="74" width="120" height="78" class="fillA s1"/>
<text x="140" y="111" class="lbl s1" text-anchor="middle">ab</text>
<text x="140" y="128" class="bn small s1" text-anchor="middle">নিচ</text>
<rect x="80" y="212" width="120" height="78" class="fillA s1"/>
<text x="140" y="249" class="lbl s1" text-anchor="middle">ab</text>
<text x="140" y="266" class="bn small s1" text-anchor="middle">উপর</text>
<rect x="80" y="14" width="120" height="60" class="fillB s2"/>
<text x="140" y="42" class="lbl s2" text-anchor="middle">ca</text>
<text x="140" y="59" class="bn small s2" text-anchor="middle">পেছন</text>
<rect x="80" y="152" width="120" height="60" class="fillB s2"/>
<text x="140" y="180" class="lbl s2" text-anchor="middle">ca</text>
<text x="140" y="197" class="bn small s2" text-anchor="middle">সামনে</text>
<rect x="20" y="74" width="60" height="78" class="fillC s3"/>
<text x="50" y="111" class="lbl s3" text-anchor="middle">bc</text>
<text x="50" y="128" class="bn small s3" text-anchor="middle">বাম</text>
<rect x="200" y="74" width="60" height="78" class="fillC s3"/>
<text x="230" y="111" class="lbl s3" text-anchor="middle">bc</text>
<text x="230" y="128" class="bn small s3" text-anchor="middle">ডান</text>
<rect x="320" y="70" width="100" height="32" rx="6" class="fillA sA s1"/>
<text x="370" y="91" class="num s1" text-anchor="middle">2 × ab</text>
<rect x="320" y="116" width="100" height="32" rx="6" class="fillC sC s3"/>
<text x="370" y="137" class="num s3" text-anchor="middle">2 × bc</text>
<rect x="320" y="162" width="100" height="32" rx="6" class="fillB sB s2"/>
<text x="370" y="183" class="num s2" text-anchor="middle">2 × ca</text>
<text x="370" y="232" class="bn b s4" text-anchor="middle">মোট 2(ab+bc+ca)</text>
</svg>
:::

$$\begin{aligned}
\text{সমগ্র তল} &= 2\,(ABCD + ABB'A' + ADD'A') \\
&= 2\,(AB\cdot AD + AB\cdot AA' + AD\cdot AA') \\
&= 2\,(ab+ac+bc) \\
&= 2\,(ab+bc+ca) \text{ বর্গ একক}
\end{aligned}$$

#### খ) আয়তনের সূত্রটি কেন সত্য

$a=4$, $b=3$, $c=2$ ধরে বাক্সটি একক ঘনক দিয়ে ভরো। নিচের স্তরে বসে $4\times3=12$টি ঘনক, স্তর আছে $2$টি। তাই মোট $4\times3\times2=24$টি, অর্থাৎ আয়তন $24$ ঘন একক।

::: fig চিত্র: একক ঘনক গুনে আয়তন, $4\times3\times2=24$
<svg viewBox="0 0 440 200" width="410" class="anim">
<polygon points="50,170 84,170 84,136 50,136" class="fillA s1"/>
<polygon points="84,170 118,170 118,136 84,136" class="fillA s1"/>
<polygon points="118,170 152,170 152,136 118,136" class="fillA s1"/>
<polygon points="152,170 186,170 186,136 152,136" class="fillA s1"/>
<polygon points="186,170 203,156 203,122 186,136" class="fillA s1"/>
<polygon points="50,136 84,136 101,122 67,122" class="fillA s1"/>
<polygon points="84,136 118,136 135,122 101,122" class="fillA s1"/>
<polygon points="118,136 152,136 169,122 135,122" class="fillA s1"/>
<polygon points="152,136 186,136 203,122 169,122" class="fillA s1"/>
<polygon points="203,156 220,142 220,108 203,122" class="fillA s1"/>
<polygon points="67,122 101,122 118,108 84,108" class="fillA s1"/>
<polygon points="101,122 135,122 152,108 118,108" class="fillA s1"/>
<polygon points="135,122 169,122 186,108 152,108" class="fillA s1"/>
<polygon points="169,122 203,122 220,108 186,108" class="fillA s1"/>
<polygon points="220,142 237,128 237,94 220,108" class="fillA s1"/>
<polygon points="84,108 118,108 135,94 101,94" class="fillA s1"/>
<polygon points="118,108 152,108 169,94 135,94" class="fillA s1"/>
<polygon points="152,108 186,108 203,94 169,94" class="fillA s1"/>
<polygon points="186,108 220,108 237,94 203,94" class="fillA s1"/>
<polygon points="50,136 84,136 84,102 50,102" class="fillB s3"/>
<polygon points="84,136 118,136 118,102 84,102" class="fillB s3"/>
<polygon points="118,136 152,136 152,102 118,102" class="fillB s3"/>
<polygon points="152,136 186,136 186,102 152,102" class="fillB s3"/>
<polygon points="186,136 203,122 203,88 186,102" class="fillB s3"/>
<polygon points="50,102 84,102 101,88 67,88" class="fillB s3"/>
<polygon points="84,102 118,102 135,88 101,88" class="fillB s3"/>
<polygon points="118,102 152,102 169,88 135,88" class="fillB s3"/>
<polygon points="152,102 186,102 203,88 169,88" class="fillB s3"/>
<polygon points="203,122 220,108 220,74 203,88" class="fillB s3"/>
<polygon points="67,88 101,88 118,74 84,74" class="fillB s3"/>
<polygon points="101,88 135,88 152,74 118,74" class="fillB s3"/>
<polygon points="135,88 169,88 186,74 152,74" class="fillB s3"/>
<polygon points="169,88 203,88 220,74 186,74" class="fillB s3"/>
<polygon points="220,108 237,94 237,60 220,74" class="fillB s3"/>
<polygon points="84,74 118,74 135,60 101,60" class="fillB s3"/>
<polygon points="118,74 152,74 169,60 135,60" class="fillB s3"/>
<polygon points="152,74 186,74 203,60 169,60" class="fillB s3"/>
<polygon points="186,74 220,74 237,60 203,60" class="fillB s3"/>
<text x="118" y="188" class="num s1" text-anchor="middle">a = 4</text>
<text x="230" y="163" class="num s1" text-anchor="start">b = 3</text>
<text x="42" y="141" class="num s3" text-anchor="end">c = 2</text>
<text x="262" y="122" class="bn tA s2" text-anchor="start">নিচের স্তর: 4 × 3 = 12টি</text>
<text x="262" y="76" class="bn tB s4" text-anchor="start">উপরের স্তর: আরও 12টি</text>
</svg>
:::

একই নিয়মে, এক স্তরে $ab$ এবং $c$টি স্তরে $abc$। মাপগুলো ভগ্নাংশ বা দশমিক হলেও সূত্রটি একই থাকে:

$$\text{আয়তন} = AB\times AD\times AA' = abc \text{ ঘন একক}$$

#### গ) কর্ণের সূত্রটি কেন সত্য

পিথাগোরাসের উপপাদ্য **দুবার** ব্যবহার করতে হয়: প্রথমে মেঝের কর্ণ $BD$, তারপর ঘনবস্তুর কর্ণ $BD'$।

::: fig চিত্র: কর্ণ $BD'$ বের করতে দুটি সমকোণী ত্রিভুজ
<svg viewBox="0 0 470 220" width="440" class="anim">
<polygon points="50,170 170,170 50,80" class="fillB s1"/>
<path d="M61 170 L61 159 L50 159" class="thin s1"/>
<text x="38" y="184" class="lbl s1" text-anchor="middle">A</text>
<text x="180" y="184" class="lbl s1" text-anchor="middle">B</text>
<text x="42" y="72" class="lbl s1" text-anchor="middle">D</text>
<text x="110" y="188" class="lbl s1" text-anchor="middle">a</text>
<text x="36" y="130" class="lbl s1" text-anchor="middle">b</text>
<text x="84" y="68" class="num tB s2" text-anchor="start">BD² = a² + b²</text>
<polygon points="280,170 430,170 280,80" class="fillA s3"/>
<path d="M291 170 L291 159 L280 159" class="thin s3"/>
<line x1="430" y1="170" x2="280" y2="80" class="hl thick s4"/>
<text x="268" y="184" class="lbl s3" text-anchor="middle">D</text>
<text x="440" y="184" class="lbl s3" text-anchor="middle">B</text>
<text x="272" y="70" class="lbl s3" text-anchor="middle">D′</text>
<text x="355" y="188" class="lbl s3" text-anchor="middle">BD</text>
<text x="264" y="130" class="lbl s3" text-anchor="middle">c</text>
<text x="318" y="68" class="num tA s4" text-anchor="start">BD′² = BD² + c²</text>
<text x="110" y="212" class="bn small s1" text-anchor="middle">ধাপ ১: তলার ত্রিভুজ</text>
<text x="355" y="212" class="bn small s3" text-anchor="middle">ধাপ ২: খাড়া ত্রিভুজ</text>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BD^2=AB^2+AD^2=a^2+b^2$ | $ABCD$ আয়ত, তাই $\angle BAD=90^\circ$ |
| ২. $DD'\perp DA$ এবং $DD'\perp DC$ | $ADD'A'$ ও $DCC'D'$ আয়ত |
| ৩. $DD'\perp$ তল $ABCD$, তাই $DD'\perp BD$ | তলের দুটি পরস্পরছেদী রেখার উপর লম্ব রেখা ঐ তলের উপর লম্ব |
| ৪. $BD'^2=BD^2+DD'^2$ | $\triangle BDD'$-এ $\angle BDD'=90^\circ$ |
| ৫. $BD'^2=a^2+b^2+c^2$ | ধাপ ১ এবং $DD'=AA'=c$ |

$$\therefore\ BD'=\sqrt{a^2+b^2+c^2}\ \text{একক}$$

::: warn একক মিলিয়ে নাও
দৈর্ঘ্য মিটারে আর উচ্চতা সেন্টিমিটারে দেওয়া থাকলে আগে সব মাপ একই এককে আনো। উত্তরের একক তিনটি আলাদা: কর্ণ **একক**, তলের ক্ষেত্রফল **বর্গ একক**, আয়তন **ঘন একক**। আর খোলা বাক্সে উপরের তল নেই, তখন সমগ্র তল থেকে একটি $ab$ বাদ যাবে।
:::

::: tip কর্ণ ও সমগ্র তলের সম্পর্ক
কর্ণ $d$ এবং সমগ্র তল $S$ হলে $(a+b+c)^2=(a^2+b^2+c^2)+2(ab+bc+ca)$, অর্থাৎ
$$(a+b+c)^2=d^2+S$$
উত্তর মিলিয়ে দেখতে এবং $a+b+c$ জানা থাকলে $d$ বা $S$ বের করতে এটি খুব কাজে লাগে।
:::

::: example অতিরিক্ত উদাহরণ: তিন মাপ দেওয়া থাকলে
একটি আয়তাকার ঘনবস্তুর দৈর্ঘ্য $12$ সেমি, প্রস্থ $4$ সেমি ও উচ্চতা $3$ সেমি। সমগ্র তলের ক্ষেত্রফল, আয়তন ও কর্ণ নির্ণয় করো।

::: sol
এখানে $a=12$, $b=4$, $c=3$।

$$\begin{aligned}
\text{সমগ্র তল} &= 2(ab+bc+ca) = 2(12\cdot4+4\cdot3+3\cdot12) \\
&= 2(48+12+36) = 192 \text{ বর্গ সেমি} \\[4pt]
\text{আয়তন} &= abc = 12\times4\times3 = 144 \text{ ঘন সেমি} \\[4pt]
\text{কর্ণ} &= \sqrt{12^2+4^2+3^2} = \sqrt{169} = 13 \text{ সেমি}
\end{aligned}$$

**যাচাই:** $(12+4+3)^2=361$ এবং $d^2+S=169+192=361$, মিলে গেছে।

**উত্তর:** সমগ্র তল $192$ বর্গ সেমি, আয়তন $144$ ঘন সেমি, কর্ণ $13$ সেমি।
:::
:::

::: example অতিরিক্ত উদাহরণ: মাপগুলোর যোগফল ও কর্ণ দেওয়া থাকলে
একটি আয়তাকার ঘনবস্তুর সকল ধারের দৈর্ঘ্যের সমষ্টি $60$ সেমি এবং কর্ণ $9$ সেমি। এর সমগ্র তলের ক্ষেত্রফল কত?

::: sol
$a$, $b$, $c$ দৈর্ঘ্যের ধার প্রতিটি $4$টি করে, তাই

$$4(a+b+c)=60 \quad\Rightarrow\quad a+b+c=15$$

কর্ণ থেকে, $a^2+b^2+c^2=9^2=81$।

$$\begin{aligned}
2(ab+bc+ca) &= (a+b+c)^2-(a^2+b^2+c^2) \\
&= 15^2-81 \\
&= 225-81 = 144
\end{aligned}$$

**উত্তর:** $144$ বর্গ সেমি।
:::
:::
