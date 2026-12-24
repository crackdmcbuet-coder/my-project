::: goals
- সম্ভাবনা বলতে কী বোঝায় তা উদাহরণসহ ব্যাখ্যা করতে পারবে।
- চারপাশের ঘটনা দেখে বলতে পারবে কোনটি নিশ্চিত, কোনটি অসম্ভব আর কোনটি সম্ভাব্য ঘটনা।
- একই পরীক্ষা বারবার করলে (যেমন দুই বা তিনবার মুদ্রা নিক্ষেপ) কী কী ফলাফল হতে পারে তার পূর্ণ তালিকা লিখতে পারবে।
- একই পরীক্ষার পুনরাবৃত্তিতে কোনো ঘটনার সম্ভাবনা নির্ণয় করতে পারবে।
- যুক্তি, সংগৃহীত তথ্য ও Probability Tree — তিনভাবেই সম্ভাবনা বের করতে পারবে।
- বাস্তব জীবনের সহজ সম্ভাবনা-সমস্যার সমাধান করতে পারবে।
:::

## ১৪.১ সম্ভাবনার মৌলিক ধারণা ও যুক্তিভিত্তিক সম্ভাবনা

“আজ বৃষ্টি হতে পারে”, “ম্যাচটা আমরাই জিতব মনে হয়” — এমন কথা আমরা রোজ বলি। কথাগুলোর মিল এক জায়গায়: ফল কী হবে তা **আগে থেকে নিশ্চিত নয়**। যেখানে অনিশ্চয়তা আছে, সেখানেই সম্ভাবনার প্রশ্ন ওঠে; অনিশ্চয়তার মাত্রা অনুযায়ী আমরা সম্ভাবনাকে কম বা বেশি বলি। কিন্তু “বেশি সম্ভাবনা” বা “কম সম্ভাবনা” বললে ঠিক *কতটা* তা বোঝা যায় না। এই অধ্যায়ে আমরা সেই “কতটা”-কে একটি সংখ্যা দিয়ে মাপতে শিখব।

::: tree পুরো অধ্যায় এক ছবিতে
- **সম্ভাবনা নির্ণয়** — অনিশ্চয়তাকে $0$ থেকে $1$ এর মধ্যে একটি সংখ্যায় মাপা
  - **যুক্তিভিত্তিক (১৪.১)** — ফলাফলগুলো সমসম্ভাব্য হলে শুধু গুনে বের করা; যেমন ছক্কা, মুদ্রা, থলের বল
  - **তথ্যভিত্তিক (১৪.২)** — অতীতের তথ্য বা জরিপ থেকে হিসাব; যেমন বৃষ্টি, পত্রিকার পাঠক
  - **Probability Tree (১৪.৩)** — ধাপে ধাপে ডাল এঁকে সব ফলাফল সাজানো; যেমন মুদ্রা ও ছক্কা
:::

### সম্ভাবনার ভাষা: দরকারি শব্দগুলো

সূত্রে যাওয়ার আগে কয়েকটি শব্দের অর্থ পরিষ্কার করে নিই। প্রতিটির জন্য মুদ্রা আর ছক্কার উদাহরণই যথেষ্ট।

#### ১. দৈব পরীক্ষা (Random Experiment)

::: concept তালিকা জানা, ফল অজানা
টস করার আগে তুমি নিশ্চিত জানো — হয় হেড ($H$), নয় টেল ($T$) আসবে। কিন্তু *এবার* কোনটি আসবে তা কেউ বলতে পারে না। তালিকা জানা অথচ ফল অজানা, এটাই দৈব পরীক্ষার পরিচয়।
:::

::: formula দৈব পরীক্ষা
যে পরীক্ষায়

- সম্ভাব্য **সব ফলাফল আগে থেকে জানা**, কিন্তু
- কোনো একটি নির্দিষ্ট চেষ্টায় **কোন ফলাফলটি আসবে তা নিশ্চিত করে বলা যায় না**,

তাকে দৈব পরীক্ষা বলে। যেমন: মুদ্রা নিক্ষেপ, ছক্কা নিক্ষেপ।
:::

::: example নিজে যাচাই করি: কোনটি দৈব পরীক্ষা?
(ক) একটি ছক্কা নিক্ষেপ করা  (খ) $7$ ও $5$ যোগ করা  (গ) $1$ থেকে $10$ লেখা দশটি কার্ড থেকে না দেখে একটি তোলা

::: sol
**(ক)** সম্ভাব্য ফলাফল $1,2,3,4,5,6$ জানা, কিন্তু এবার কোনটি আসবে তা অজানা। তাই এটি দৈব পরীক্ষা।

**(খ)** ফল সব সময় $12$; কোনো অনিশ্চয়তা নেই। তাই এটি দৈব পরীক্ষা নয়।

**(গ)** দশটি সম্ভাব্য ফল জানা, কোন কার্ড উঠবে তা অজানা। তাই এটি দৈব পরীক্ষা।

**উত্তর:** (ক) ও (গ) দৈব পরীক্ষা, (খ) নয়।
:::
:::

#### ২. নমুনাক্ষেত্র (Sample Space) ও নমুনা বিন্দু (Sample Point)

::: formula নমুনাক্ষেত্র ও নমুনা বিন্দু
কোনো দৈব পরীক্ষার **সম্ভাব্য সকল ফলাফলের সেট**-কে নমুনাক্ষেত্র বলে; একে সাধারণত $S$ দিয়ে লেখা হয়। $S$ এর **প্রতিটি উপাদান** এক একটি নমুনা বিন্দু।

- একটি মুদ্রা একবার নিক্ষেপ: $S=\{H,T\}$, নমুনা বিন্দু $2$টি
- দুটি মুদ্রা একসাথে নিক্ষেপ: $S=\{HH,HT,TH,TT\}$, নমুনা বিন্দু $4$টি
:::

দুটি মুদ্রার ক্ষেত্রে প্রথম অক্ষরটি প্রথম মুদ্রার ফল, দ্বিতীয় অক্ষরটি দ্বিতীয় মুদ্রার ফল। ছকের মতো সাজালে কোনো ফল বাদ পড়ে না:

::: fig চিত্র: দুটি মুদ্রা একসাথে নিক্ষেপের নমুনাক্ষেত্র $S=\{HH,HT,TH,TT\}$
<svg viewBox="0 0 400 206" width="380" class="anim">
<text x="270" y="20" class="bn tB s2" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<text x="62" y="134" class="bn tA s1" text-anchor="middle">প্রথম মুদ্রা</text>
<circle cx="130" cy="96" r="17" class="fillA sA s1"/>
<text x="130" y="101" class="num b s1" text-anchor="middle">H</text>
<circle cx="210" cy="48" r="17" class="fillB sB s2"/>
<text x="210" y="53" class="num b s2" text-anchor="middle">H</text>
<circle cx="130" cy="162" r="17" class="fillA sA s1"/>
<text x="130" y="167" class="num b s1" text-anchor="middle">T</text>
<circle cx="330" cy="48" r="17" class="fillB sB s2"/>
<text x="330" y="53" class="num b s2" text-anchor="middle">T</text>
<rect x="158" y="72" width="104" height="48" rx="6" class="fillC sC s3"/>
<text x="210" y="102" class="num b big s3" text-anchor="middle">HH</text>
<rect x="278" y="72" width="104" height="48" rx="6" class="fillC sC s4"/>
<text x="330" y="102" class="num b big s4" text-anchor="middle">HT</text>
<rect x="158" y="138" width="104" height="48" rx="6" class="fillC sC s5"/>
<text x="210" y="168" class="num b big s5" text-anchor="middle">TH</text>
<rect x="278" y="138" width="104" height="48" rx="6" class="fillC sC s6"/>
<text x="330" y="168" class="num b big s6" text-anchor="middle">TT</text>
</svg>
:::

::: warn
$HT$ আর $TH$ এক নয়। একটি $5$ টাকার ও একটি $2$ টাকার মুদ্রা ভাবো: “$5$ টাকায় হেড, $2$ টাকায় টেল” আর “$5$ টাকায় টেল, $2$ টাকায় হেড” দুটি আলাদা ফল। তাই দুটি মুদ্রার নমুনা বিন্দু $3$টি নয়, $4$টি।
:::

#### ৩. ঘটনা (Event)

::: formula ঘটনা
কোনো পরীক্ষার **একটি ফলাফল** অথবা **কয়েকটি ফলাফলের সমাহার**-কে ঘটনা বলে। সেটের ভাষায়, ঘটনা হলো নমুনাক্ষেত্র $S$ এর একটি উপসেট।
:::

ছক্কা নিক্ষেপে “$3$ পাওয়া” একটি ঘটনা: $\{3\}$। “জোড় সংখ্যা পাওয়া”-ও একটি ঘটনা: $\{2,4,6\}$। ছক্কায় $2$, $4$ বা $6$ এর যেকোনো একটি উঠলেই বলব দ্বিতীয় ঘটনাটি ঘটেছে।

::: fig চিত্র: নমুনাক্ষেত্র $S$ এর ছয়টি নমুনা বিন্দু; রঙিন অংশ $A=\{2,4,6\}$ হলো “জোড় সংখ্যা পাওয়া” ঘটনা
<svg viewBox="0 0 400 200" width="340" class="anim">
<rect x="30" y="20" width="340" height="160" rx="8" class="fillW s1"/>
<text x="52" y="44" class="lbl s1" text-anchor="middle">S</text>
<ellipse cx="200" cy="130" rx="140" ry="36" class="fillA sA s3"/>
<circle cx="110" cy="65" r="3" class="dot s2"/>
<text x="123" y="70" class="num s2" text-anchor="middle">1</text>
<circle cx="200" cy="65" r="3" class="dot s2"/>
<text x="213" y="70" class="num s2" text-anchor="middle">3</text>
<circle cx="290" cy="65" r="3" class="dot s2"/>
<text x="303" y="70" class="num s2" text-anchor="middle">5</text>
<circle cx="110" cy="130" r="3" class="dot s2"/>
<text x="123" y="135" class="num s2" text-anchor="middle">2</text>
<circle cx="200" cy="130" r="3" class="dot s2"/>
<text x="213" y="135" class="num s2" text-anchor="middle">4</text>
<circle cx="290" cy="130" r="3" class="dot s2"/>
<text x="303" y="135" class="num s2" text-anchor="middle">6</text>
<text x="356" y="110" class="lbl tA s3" text-anchor="end">A</text>
</svg>
:::

#### ৪. অনুকূল ফলাফল (Favourable Outcomes)

::: formula অনুকূল ফলাফল
যেসব ফলাফল এলে একটি ঘটনা ঘটে, অর্থাৎ ফলাফলগুলো ঘটনাটির **পক্ষে** যায়, সেগুলোই ঐ ঘটনার অনুকূল ফলাফল।
:::

::: fig চিত্র: ছক্কায় বিজোড় সংখ্যা পাওয়ার অনুকূল ফলাফল $1,3,5$ — মোট $3$টি
<svg viewBox="0 0 494 114" width="460" class="anim">
<rect x="20" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="47" cy="47" r="4" class="dot s1"/>
<rect x="14" y="14" width="66" height="66" rx="10" class="hl thick s2"/>
<text x="47" y="102" class="bn tB small s2" text-anchor="middle">অনুকূল</text>
<rect x="100" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="113.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="140.5" cy="60.5" r="4" class="dot s1"/>
<rect x="180" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="193.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="207" cy="47" r="4" class="dot s1"/>
<circle cx="220.5" cy="60.5" r="4" class="dot s1"/>
<rect x="174" y="14" width="66" height="66" rx="10" class="hl thick s3"/>
<text x="207" y="102" class="bn tB small s3" text-anchor="middle">অনুকূল</text>
<rect x="260" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="273.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="273.5" cy="60.5" r="4" class="dot s1"/>
<circle cx="300.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="300.5" cy="60.5" r="4" class="dot s1"/>
<rect x="340" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="353.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="353.5" cy="60.5" r="4" class="dot s1"/>
<circle cx="380.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="380.5" cy="60.5" r="4" class="dot s1"/>
<circle cx="367" cy="47" r="4" class="dot s1"/>
<rect x="334" y="14" width="66" height="66" rx="10" class="hl thick s4"/>
<text x="367" y="102" class="bn tB small s4" text-anchor="middle">অনুকূল</text>
<rect x="420" y="20" width="54" height="54" rx="8" class="fillW s1"/>
<circle cx="433.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="433.5" cy="47" r="4" class="dot s1"/>
<circle cx="433.5" cy="60.5" r="4" class="dot s1"/>
<circle cx="460.5" cy="33.5" r="4" class="dot s1"/>
<circle cx="460.5" cy="47" r="4" class="dot s1"/>
<circle cx="460.5" cy="60.5" r="4" class="dot s1"/>
</svg>
:::

#### ৫. সমসম্ভাব্য ঘটনাবলি (Equally Likely Events)

::: concept সমান সুযোগ
ঠিকঠাক তৈরি একটি মুদ্রার কোনো পিঠের প্রতি “পক্ষপাত” নেই, তাই হেড আর টেলের সুযোগ সমান। এমন মুদ্রা বা ছক্কাকে **নিরপেক্ষ** বলে। কিন্তু মুদ্রার এক পিঠে মোম লাগিয়ে ভারী করলে দুই পিঠের সুযোগ আর সমান না-ও থাকতে পারে।
:::

::: formula সমসম্ভাব্য ঘটনাবলি
কোনো পরীক্ষার ঘটনাগুলো ঘটার **সম্ভাবনা সমান** হলে, অর্থাৎ কোনোটি অন্যটির চেয়ে কম বা বেশি সম্ভাব্য না হলে, ঘটনাগুলোকে সমসম্ভাব্য বলে। যেমন: নিরপেক্ষ মুদ্রায় হেড আসা ও টেল আসা।
:::

::: warn
“ফল দুটি, তাই সম্ভাবনা সমান” — এই যুক্তি ভুল। ছক্কায় “$6$ ওঠা” আর “$6$ না ওঠা” দুটিই ঘটনা, কিন্তু প্রথমটির অনুকূল ফল $1$টি আর দ্বিতীয়টির $5$টি। তাই এরা সমসম্ভাব্য নয়।
:::

#### ৬. পরস্পর বিচ্ছিন্ন ঘটনাবলি (Mutually Exclusive Events)

::: formula পরস্পর বিচ্ছিন্ন ঘটনাবলি
কোনো পরীক্ষায় **একটি ঘটনা ঘটলে যদি অন্যটি বা অন্যগুলো আর ঘটতে না পারে**, তবে ঘটনাগুলোকে পরস্পর বিচ্ছিন্ন বলে। এদের অনুকূল ফলাফলে কোনো মিল থাকে না।
:::

একটি মুদ্রা একবার নিক্ষেপ করলে হেড এলে টেল আসতে পারে না, আবার টেল এলে হেড আসতে পারে না। তাই “হেড আসা” ও “টেল আসা” পরস্পর বিচ্ছিন্ন। ছক্কায় দুটি তুলনা দেখো:

::: fig চিত্র: বামে $A=\{1,3,5\}$ ও $B=\{2,4,6\}$; ডানে $B=\{2,4,6\}$ ও $C=\{5,6\}$, এদের সাধারণ ফল $6$
<svg viewBox="0 0 550 212" width="540" class="anim">
<rect x="10" y="30" width="250" height="150" rx="8" class="fillW"/>
<rect x="290" y="30" width="250" height="150" rx="8" class="fillW"/>
<text x="26" y="50" class="lbl" text-anchor="middle">S</text>
<text x="306" y="50" class="lbl" text-anchor="middle">S</text>
<circle cx="80" cy="112" r="46" class="fillA sA s1"/>
<circle cx="190" cy="112" r="46" class="fillB sB s2"/>
<text x="80" y="56" class="lbl tA s1" text-anchor="middle">A</text>
<text x="190" y="56" class="lbl tB s2" text-anchor="middle">B</text>
<circle cx="74" cy="88" r="3" class="dot s1"/>
<text x="86" y="93" class="num s1" text-anchor="middle">1</text>
<circle cx="54" cy="118" r="3" class="dot s1"/>
<text x="66" y="123" class="num s1" text-anchor="middle">3</text>
<circle cx="88" cy="134" r="3" class="dot s1"/>
<text x="100" y="139" class="num s1" text-anchor="middle">5</text>
<circle cx="184" cy="88" r="3" class="dot s2"/>
<text x="196" y="93" class="num s2" text-anchor="middle">2</text>
<circle cx="164" cy="118" r="3" class="dot s2"/>
<text x="176" y="123" class="num s2" text-anchor="middle">4</text>
<circle cx="198" cy="134" r="3" class="dot s2"/>
<text x="210" y="139" class="num s2" text-anchor="middle">6</text>
<text x="135" y="202" class="bn s3" text-anchor="middle">একসাথে ঘটে না: বিচ্ছিন্ন</text>
<circle cx="388" cy="112" r="50" class="fillB sB s4"/>
<circle cx="446" cy="112" r="50" class="fillC sC s5" fill-opacity="0.5"/>
<circle cx="388" cy="112" r="50" class="sB s5"/>
<text x="376" y="54" class="lbl tB s4" text-anchor="middle">B</text>
<text x="458" y="54" class="lbl tC s5" text-anchor="middle">C</text>
<circle cx="362" cy="94" r="3" class="dot s4"/>
<text x="374" y="99" class="num s4" text-anchor="middle">2</text>
<circle cx="362" cy="132" r="3" class="dot s4"/>
<text x="374" y="137" class="num s4" text-anchor="middle">4</text>
<circle cx="412" cy="112" r="3" class="dot s5"/>
<text x="424" y="117" class="num s5" text-anchor="middle">6</text>
<circle cx="462" cy="112" r="3" class="dot s5"/>
<text x="474" y="117" class="num s5" text-anchor="middle">5</text>
<circle cx="506" cy="60" r="3" class="dot s4"/>
<text x="518" y="65" class="num s4" text-anchor="middle">1</text>
<circle cx="506" cy="164" r="3" class="dot s4"/>
<text x="518" y="169" class="num s4" text-anchor="middle">3</text>
<text x="415" y="202" class="bn s6" text-anchor="middle">6 উঠলে দুটিই ঘটে: বিচ্ছিন্ন নয়</text>
</svg>
:::

::: example নিজে যাচাই করি: বিচ্ছিন্ন কি না
একটি ছক্কা একবার নিক্ষেপ করা হলো। নিচের ঘটনাজোড়াগুলো পরস্পর বিচ্ছিন্ন কি না বলো।

(ক) “$3$ এর কম সংখ্যা” ও “$4$ এর বেশি সংখ্যা”  (খ) “মৌলিক সংখ্যা” ও “জোড় সংখ্যা”

::: sol
**(ক)** অনুকূল ফলাফল যথাক্রমে $\{1,2\}$ ও $\{5,6\}$। সাধারণ উপাদান নেই, তাই দুটি একসাথে ঘটতে পারে না।

**(খ)** অনুকূল ফলাফল যথাক্রমে $\{2,3,5\}$ ও $\{2,4,6\}$। $2$ দুটিতেই আছে; $2$ উঠলে দুটি ঘটনাই একসাথে ঘটে।

**উত্তর:** (ক) পরস্পর বিচ্ছিন্ন, (খ) পরস্পর বিচ্ছিন্ন নয়।
:::
:::

::: cards ঝালাই: এক ছক্কা নিক্ষেপেই সব শব্দ
- **দৈব পরীক্ষা**
  ছক্কাটি নিক্ষেপ করা।
- **নমুনাক্ষেত্র**
  $S=\{1,2,3,4,5,6\}$
- **নমুনা বিন্দু**
  $1,2,\ldots,6$ এর প্রতিটি।
- **ঘটনা**
  “বিজোড় সংখ্যা পাওয়া”।
- **অনুকূল ফলাফল**
  $1,3,5$ — মোট $3$টি।
- **সমসম্ভাব্য**
  নিরপেক্ষ ছক্কার ছয়টি ফল।
:::

::: compare সমসম্ভাব্য বনাম পরস্পর বিচ্ছিন্ন
| বৈশিষ্ট্য | সমসম্ভাব্য | পরস্পর বিচ্ছিন্ন |
|---|---|---|
| যে প্রশ্ন করবে | সুযোগ কি সমান? | একসাথে ঘটতে পারে কি? |
| শর্ত | সম্ভাবনা সমান | সাধারণ অনুকূল ফল নেই |
| নিরপেক্ষ মুদ্রার $H$ ও $T$ | হ্যাঁ | হ্যাঁ |
| ছক্কায় “$6$ ওঠা” ও “$6$ না ওঠা” | না | হ্যাঁ |
| ছক্কায় $\{2,4,6\}$ ও $\{2,3,5\}$ | হ্যাঁ | না |
:::

