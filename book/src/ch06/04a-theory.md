## ৬.৩ রেখা, রশ্মি, রেখাংশ ও কোণ

### রেখা, রেখাংশ ও রশ্মি

::: concept টর্চের আলো আর টানটান সুতা
দুই হাতে ধরা একটি টানটান সুতার দুই মাথাই নির্দিষ্ট — এটি **রেখাংশের** ছবি। টর্চ জ্বাললে আলো টর্চ থেকে শুরু হয়ে এক দিকে চলতেই থাকে — এটি **রশ্মির** ছবি। আর যে সোজা পথের কোনো দিকেই শেষ নেই, সেটি **রেখা**।
:::

::: fig চিত্র: রেখাংশ $AB$, রশ্মি $AB$ ও রেখা $AB$
<svg viewBox="0 0 370 170" width="360" class="anim">
<text x="20" y="40" class="bn b s1" text-anchor="start">রেখাংশ</text>
<line x1="150" y1="35" x2="290" y2="35" pathLength="1" class="draw thick s1"/>
<circle cx="150" cy="35" r="2.8" class="dot s1"/>
<circle cx="290" cy="35" r="2.8" class="dot s1"/>
<text x="150" y="58" class="lbl s1" text-anchor="middle">A</text>
<text x="290" y="58" class="lbl s1" text-anchor="middle">B</text>
<text x="20" y="90" class="bn b s2" text-anchor="start">রশ্মি</text>
<line x1="150" y1="85" x2="345" y2="85" class="arrow s2"/>
<circle cx="150" cy="85" r="2.8" class="dot s2"/>
<circle cx="290" cy="85" r="2.8" class="dot s2"/>
<text x="150" y="108" class="lbl s2" text-anchor="middle">A</text>
<text x="290" y="108" class="lbl s2" text-anchor="middle">B</text>
<text x="20" y="140" class="bn b s3" text-anchor="start">রেখা</text>
<line x1="105" y1="135" x2="345" y2="135" class="arrow2 s3"/>
<circle cx="150" cy="135" r="2.8" class="dot s3"/>
<circle cx="290" cy="135" r="2.8" class="dot s3"/>
<text x="150" y="158" class="lbl s3" text-anchor="middle">A</text>
<text x="290" y="158" class="lbl s3" text-anchor="middle">B</text>
</svg>
:::

**দুই বিন্দুর মাঝে থাকা মানে কী?** ধরো, একই সোজা রাস্তায় তোমার বাড়ি $A$, স্কুল $B$, আর দোকান $C$। বাড়ি থেকে দোকান $300$ মিটার, দোকান থেকে স্কুল $500$ মিটার, আর বাড়ি থেকে স্কুল ঠিক $800$ মিটার হলে দোকানটি পথের মাঝেই পড়ে, কারণ $300+500=800$। এই হিসাবটিই সংজ্ঞার মূল কথা।

::: formula অন্তর্বর্তী বিন্দু ও সমরেখ বিন্দু
- **অন্তর্বর্তী বিন্দু:** $A$, $C$, $B$ একই সরলরেখার তিনটি ভিন্ন ভিন্ন বিন্দু এবং $AC+CB=AB$ হলে $C$ বিন্দুটি $A$ ও $B$-এর অন্তর্বর্তী।
- **সমরেখ বিন্দু:** যেসব বিন্দু একই সরলরেখার ওপর থাকে, তারা সমরেখ। ওপরের $A$, $C$, $B$ সমরেখ।
:::

::: formula রেখাংশ ও রশ্মি (Line Segment, Ray)
- **রেখাংশ $AB$:** $A$, $B$ এবং এদের অন্তর্বর্তী সব বিন্দুর সেট।
- **রেখাংশের অন্তঃস্থ বিন্দু:** $A$ ও $B$-এর অন্তর্বর্তী প্রতিটি বিন্দু। প্রান্তবিন্দু $A$ ও $B$ নিজেরা অন্তঃস্থ বিন্দু নয়।
- **রশ্মি:** সরলরেখার একটি বিন্দু $C$ এবং $C$ থেকে ঐ রেখা বরাবর কোনো এক দিকে অসীম পর্যন্ত সব বিন্দুর সেট। $C$ হলো রশ্মিটির প্রান্তবিন্দু।
:::

::: fig চিত্র: ওপরে $AC+CB=AB$; নিচে $C$ বিন্দু $AB$ রেখাকে $CA$ ও $CB$ রশ্মিতে ভাগ করেছে
<svg viewBox="0 0 360 170" width="350" class="anim">
<line x1="60" y1="40" x2="300" y2="40" pathLength="1" class="draw s1"/>
<circle cx="60" cy="40" r="2.8" class="dot s1"/>
<circle cx="300" cy="40" r="2.8" class="dot s1"/>
<circle cx="160" cy="40" r="2.8" class="dot s2"/>
<text x="60" y="63" class="lbl s1" text-anchor="middle">A</text>
<text x="300" y="63" class="lbl s1" text-anchor="middle">B</text>
<text x="160" y="63" class="lbl s2" text-anchor="middle">C</text>
<text x="110" y="29" class="lbl tA s3" text-anchor="middle">AC</text>
<text x="230" y="29" class="lbl tB s3" text-anchor="middle">CB</text>
<line x1="160" y1="125" x2="20" y2="125" class="arrow sA s4"/>
<line x1="160" y1="125" x2="340" y2="125" class="arrow sB s5"/>
<circle cx="60" cy="125" r="2.8" class="dot s4"/>
<circle cx="300" cy="125" r="2.8" class="dot s5"/>
<circle cx="160" cy="125" r="2.8" class="dot s4"/>
<text x="60" y="148" class="lbl s4" text-anchor="middle">A</text>
<text x="160" y="148" class="lbl s4" text-anchor="middle">C</text>
<text x="300" y="148" class="lbl s5" text-anchor="middle">B</text>
<text x="100" y="111" class="bn tA small s4" text-anchor="middle">CA রশ্মি</text>
<text x="240" y="111" class="bn tB small s5" text-anchor="middle">CB রশ্মি</text>
</svg>
:::

$AB$ রেখার ওপর $A$ ও $B$-এর মাঝে $C$ নিলে রেখাটি দুই দিকে দুটি রশ্মিতে ভাগ হয়: $CA$ ও $CB$। দুটিরই প্রান্তবিন্দু $C$, কিন্তু দিক উল্টো। এমন রশ্মি দুটিকে **পরস্পর বিপরীত রশ্মি** বলে।

::: compare রেখা, রশ্মি ও রেখাংশের তুলনা
| বৈশিষ্ট্য | রেখা | রশ্মি | রেখাংশ |
|---|---|---|---|
| প্রান্তবিন্দু | নেই | $1$টি | $2$টি |
| বিস্তার | দুই দিকে অসীম | এক দিকে অসীম | সসীম |
| দৈর্ঘ্য মাপা যায়? | না | না | হ্যাঁ |
| নাম লেখার ক্রম | $AB$ বা $BA$ একই | প্রান্তবিন্দু আগে | $AB$ বা $BA$ একই |
:::

::: warn রশ্মির নামে ক্রম গুরুত্বপূর্ণ
$CA$ রশ্মি শুরু হয় $C$ থেকে, আর $AC$ রশ্মি শুরু হয় $A$ থেকে — দুটি আলাদা রশ্মি। তবে $AC$ ও $CA$ রেখাংশ একই।
:::

::: example অতিরিক্ত উদাহরণ: কোন বিন্দুটি মাঝে?
(ক) $C$ বিন্দুটি $A$ ও $B$-এর অন্তর্বর্তী; $AB=12$ সেমি, $AC=5$ সেমি। $CB$ কত?

(খ) $P$, $Q$, $R$ সমরেখ এবং $PQ=5$ সেমি, $QR=3$ সেমি, $PR=8$ সেমি। কোন বিন্দুটি অন্য দুটির অন্তর্বর্তী?

(গ) $XY=4$ সেমি, $YZ=5$ সেমি, $XZ=7$ সেমি হলে $X$, $Y$, $Z$ কি সমরেখ হতে পারে?

::: sol
**(ক)** $C$ অন্তর্বর্তী, তাই $AC+CB=AB$।

$$\begin{aligned}
5+CB &= 12 \\
CB &= 12-5 = 7
\end{aligned}$$

**(খ)** $PQ+QR=5+3=8=PR$। যোগফলের দুই অংশেই $Q$ আছে, তাই $Q$ বিন্দুটি $P$ ও $R$-এর অন্তর্বর্তী।

**(গ)** তিনটি ভিন্ন সমরেখ বিন্দুর একটি অবশ্যই অন্য দুটির মাঝে থাকবে। তখন ছোট দুটি দূরত্বের যোগফল বড়টির সমান হতে হবে। এখানে $4+5=9\neq 7$, তাই বিন্দু তিনটি সমরেখ নয়।

**উত্তর:** (ক) $7$ সেমি; (খ) $Q$; (গ) না
:::
:::

::: example অতিরিক্ত উদাহরণ: রেখাংশ ও রশ্মি গোনা
একটি সরলরেখার ওপর পরপর চারটি বিন্দু $A$, $B$, $C$, $D$। এদের দিয়ে কয়টি রেখাংশ পাওয়া যায়? এই বিন্দুগুলো প্রান্তবিন্দু হলে ঐ রেখায় মোট কয়টি রশ্মি হয়?

::: sol
**রেখাংশ:** যেকোনো দুটি বিন্দু নিলেই একটি রেখাংশ হয় — $AB$, $AC$, $AD$, $BC$, $BD$, $CD$; মোট $6$টি।

**রশ্মি:** প্রতিটি বিন্দু থেকে রেখা বরাবর দুই দিকে দুটি রশ্মি হয়। তাই মোট $4\times 2=8$টি।

**উত্তর:** রেখাংশ $6$টি, রশ্মি $8$টি
:::
:::

### কোণ ও তার অংশ

::: concept ঘড়ির দুই কাঁটা
ঘড়ির কেন্দ্র থেকে দুটি কাঁটা দুই দিকে গেছে। কাঁটা দুটিকে রশ্মি ভাবলে কেন্দ্রে তাদের মধ্যে যে ফাঁক বা ঘোরার পরিমাণ, সেটিই কোণ। কাঁটা লম্বা করলেও ফাঁকের মাপ বদলায় না।
:::

::: formula কোণ (Angle)
একই সমতলে দুটি রশ্মির প্রান্তবিন্দু একই হলে কোণ উৎপন্ন হয়।

- রশ্মি দুটি কোণের **বাহু**।
- সাধারণ প্রান্তবিন্দুটি কোণের **শীর্ষবিন্দু**।
- $OP$ ও $OQ$ রশ্মি $O$ বিন্দুতে যে কোণ তৈরি করে, তার নাম $\angle POQ$ (বা $\angle QOP$)। শীর্ষবিন্দুর অক্ষর সব সময় **মাঝে** বসে।
:::

::: fig চিত্র: $\angle POQ$ — শীর্ষবিন্দু $O$, বাহু $OP$ ও $OQ$; $R$ অভ্যন্তরে, $S$ বহির্ভাগে
<svg viewBox="0 0 340 235" width="320" class="anim">
<path d="M 60 170 L 265 170 A 205 205 0 0 0 197.2 17.7 Z" class="fillA s4" style="stroke:none"/>
<line x1="60" y1="170" x2="300" y2="170" class="arrow s1"/>
<line x1="60" y1="170" x2="193.8" y2="21.4" class="arrow s2"/>
<path d="M 94 170 A 34 34 0 0 0 82.8 144.7" pathLength="1" class="arc draw s3"/>
<circle cx="60" cy="170" r="2.8" class="dot "/>
<text x="46" y="189" class="lbl" text-anchor="middle">O</text>
<circle cx="230" cy="170" r="2.8" class="dot s1"/>
<text x="230" y="193" class="lbl s1" text-anchor="middle">Q</text>
<circle cx="160.4" cy="58.5" r="2.8" class="dot s2"/>
<text x="148.4" y="55.5" class="lbl s2" text-anchor="middle">P</text>
<circle cx="169.6" cy="121.2" r="2.8" class="dot s4"/>
<text x="182.6" y="126.2" class="lbl s4" text-anchor="middle">R</text>
<text x="205" y="145" class="bn tA s4" text-anchor="middle">অভ্যন্তর</text>
<circle cx="150" cy="212" r="2.8" class="dot s5"/>
<text x="163" y="217" class="lbl s5" text-anchor="middle">S</text>
<text x="215" y="217" class="bn tB s5" text-anchor="middle">বহির্ভাগ</text>
</svg>
:::

::: formula কোণের অভ্যন্তর ও বহির্ভাগ
- **অভ্যন্তর:** যেসব বিন্দু $OP$-এর যে পাশে $Q$ আছে সেই পাশে, **এবং** $OQ$-এর যে পাশে $P$ আছে সেই পাশে থাকে, তাদের সেট হলো $\angle POQ$-এর অভ্যন্তর।
- **বহির্ভাগ:** যেসব বিন্দু অভ্যন্তরেও নেই, কোনো বাহুর ওপরেও নেই, তাদের সেট হলো $\angle POQ$-এর বহির্ভাগ।
:::

চিত্রে $R$ বিন্দুটি দুটি শর্তই মানে, তাই অভ্যন্তরে। $S$ বিন্দুটি $OQ$-এর উল্টো পাশে, অর্থাৎ একটি শর্ত ভাঙে, তাই বহির্ভাগে। $P$, $O$, $Q$ কোণের ওপরেই আছে — অভ্যন্তরেও নয়, বহির্ভাগেও নয়।

::: warn
$\angle POQ$-কে $\angle OPQ$ লিখলে শীর্ষবিন্দু হয়ে যায় $P$ — সেটি সম্পূর্ণ আলাদা কোণ।
:::

### মাপ অনুযায়ী কোণের প্রকার

একটি রশ্মিকে স্থির রেখে আরেকটিকে শীর্ষবিন্দুর চারদিকে ঘোরাও। ঘোরা যত বাড়ে, কোণও তত বড় হয় এবং একের পর এক নতুন নাম পায়।

::: fig চিত্র: ঘোরার পরিমাণ অনুযায়ী কোণের নাম (ওয়েব সংস্করণে কমলা রশ্মিটি ঘোরে)
<svg viewBox="0 0 380 275" width="360">
<path d="M 190 150 L 275 150 A 85 85 0 0 0 190 65 Z" class="fillA" style="stroke:none"/>
<path d="M 190 150 L 190 65 A 85 85 0 0 0 105 150 Z" class="fillB" style="stroke:none"/>
<path d="M 190 150 L 105 150 A 85 85 0 0 0 275 150 Z" class="fillC" style="stroke:none"/>
<line x1="190" y1="150" x2="320" y2="150" class="arrow"/>
<line x1="190" y1="150" x2="190" y2="42" class="dash thin"/>
<line x1="190" y1="150" x2="82" y2="150" class="dash thin"/>
<line x1="190" y1="150" x2="262" y2="64.2" class="arrow hl thick"><animateTransform attributeName="transform" type="rotate" from="50 190 150" to="-310 190 150" dur="14s" repeatCount="indefinite"/></line>
<circle cx="190" cy="150" r="2.8" class="dot "/>
<text x="190" y="33" class="num" text-anchor="middle">90°</text>
<text x="62" y="155" class="num" text-anchor="middle">180°</text>
<text x="345" y="147" class="num" text-anchor="middle">0°</text>
<text x="345" y="165" class="num" text-anchor="middle">360°</text>
<text x="292" y="67" class="bn tA" text-anchor="start">সূক্ষ্মকোণ</text>
<text x="100" y="67" class="bn tB" text-anchor="end">স্থূলকোণ</text>
<text x="190" y="205" class="bn tC" text-anchor="middle">প্রবৃদ্ধ কোণ</text>
<text x="190" y="17" class="bn small" text-anchor="middle">সমকোণ</text>
<text x="36" y="175" class="bn small" text-anchor="middle">সরল কোণ</text>
</svg>
:::

::: cards মাপ দেখে নাম
- **সূক্ষ্মকোণ**
  $0^\circ$ থেকে বড়, $90^\circ$ থেকে ছোট
- **সমকোণ**
  ঠিক $90^\circ$
- **স্থূলকোণ**
  $90^\circ$ থেকে বড়, $180^\circ$ থেকে ছোট
- **সরল কোণ**
  ঠিক $180^\circ$
- **প্রবৃদ্ধ কোণ**
  $180^\circ$ থেকে বড়, $360^\circ$ থেকে ছোট
:::

#### সরল কোণ (Straight angle)

::: formula সরল কোণ
দুটি **পরস্পর বিপরীত রশ্মি** তাদের সাধারণ প্রান্তবিন্দুতে যে কোণ তৈরি করে, তা সরল কোণ।

$$\text{সরল কোণ} = 2 \text{ সমকোণ} = 180^\circ$$
:::

::: fig চিত্র: সরল কোণ $\angle BAC=180^\circ$
<svg viewBox="0 0 340 105" width="320" class="anim">
<line x1="170" y1="70" x2="320" y2="70" class="arrow s1"/>
<line x1="170" y1="70" x2="20" y2="70" class="arrow s2"/>
<path d="M 200 70 A 30 30 0 0 0 140 70" pathLength="1" class="arc draw s3"/>
<circle cx="170" cy="70" r="2.8" class="dot "/>
<circle cx="280" cy="70" r="2.8" class="dot s1"/>
<circle cx="60" cy="70" r="2.8" class="dot s2"/>
<text x="170" y="93" class="lbl" text-anchor="middle">A</text>
<text x="280" y="93" class="lbl s1" text-anchor="middle">B</text>
<text x="60" y="93" class="lbl s2" text-anchor="middle">C</text>
<text x="170" y="31" class="num s3" text-anchor="middle">180°</text>
</svg>
:::

$A$ থেকে $AB$ রশ্মি এক দিকে, $AC$ রশ্মি ঠিক উল্টো দিকে। তাই $\angle BAC$ সরল কোণ। দেখতে একটি সোজা রেখার মতো হলেও $A$-কে শীর্ষবিন্দু ধরলে এটি একটি কোণ।

#### সন্নিহিত কোণ (Adjacent angle)

::: concept পাশাপাশি দুটি ঘর
পাশাপাশি দুটি ঘরের মাঝে একটিই দেয়াল, আর ঘর দুটি সেই দেয়ালের দুই পাশে। সন্নিহিত কোণও তেমন: মাঝের সাধারণ রশ্মিটি হলো দেয়াল।
:::

::: formula সন্নিহিত কোণের তিনটি শর্ত
সমতলে দুটি কোণ সন্নিহিত হবে যদি —

1. তাদের **শীর্ষবিন্দু একই** হয়;
2. তাদের একটি **সাধারণ রশ্মি** থাকে;
3. কোণ দুটি সাধারণ রশ্মির **বিপরীত পাশে** থাকে।
:::

::: fig চিত্র: বাঁয়ে $\angle BAC$ ও $\angle CAD$ সন্নিহিত; ডানে $\angle CAD$ ও $\angle BAD$ সন্নিহিত নয়
<svg viewBox="0 0 460 205" width="450" class="anim">
<line x1="80" y1="150" x2="200" y2="150" class="arrow s1"/>
<line x1="80" y1="150" x2="157" y2="51.5" class="arrow s1 hl"/>
<line x1="80" y1="150" x2="35" y2="38.7" class="arrow s1"/>
<circle cx="80" cy="150" r="2.8" class="dot "/>
<text x="77" y="173" class="lbl" text-anchor="middle">A</text>
<text x="192" y="173" class="lbl s1" text-anchor="middle">D</text>
<text x="166.2" y="44.7" class="lbl s1" text-anchor="middle">C</text>
<text x="29.4" y="29.8" class="lbl s1" text-anchor="middle">B</text>
<path d="M 108 150 A 28 28 0 0 0 97.2 127.9" pathLength="1" class="arc draw s2 sA"/>
<path d="M 102.2 121.6 A 36 36 0 0 0 66.5 116.6" pathLength="1" class="arc draw s3"/>
<text x="110" y="197" class="bn b tC s3" text-anchor="middle">সন্নিহিত</text>
<line x1="310" y1="150" x2="430" y2="150" class="arrow s1"/>
<line x1="310" y1="150" x2="387" y2="51.5" class="arrow s1"/>
<line x1="310" y1="150" x2="265" y2="38.7" class="arrow s1"/>
<circle cx="310" cy="150" r="2.8" class="dot "/>
<text x="307" y="173" class="lbl" text-anchor="middle">A</text>
<text x="422" y="173" class="lbl s1" text-anchor="middle">D</text>
<text x="396.2" y="44.7" class="lbl s1" text-anchor="middle">C</text>
<text x="259.4" y="29.8" class="lbl s1" text-anchor="middle">B</text>
<path d="M 338 150 A 28 28 0 0 0 327.2 127.9" pathLength="1" class="arc draw s4 sA"/>
<path d="M 354 150 A 44 44 0 0 0 293.5 109.2" pathLength="1" class="arc draw s5"/>
<text x="340" y="197" class="bn b tB s5" text-anchor="middle">সন্নিহিত নয়</text>
</svg>
:::

বাঁয়ের চিত্রে $\angle BAC$ ও $\angle CAD$-এর শীর্ষবিন্দু $A$, সাধারণ রশ্মি $AC$, আর কোণ দুটি $AC$-এর দুই পাশে — তাই সন্নিহিত। ডানের চিত্রে $\angle CAD$ ও $\angle BAD$-এর শীর্ষবিন্দু $A$ ও সাধারণ রশ্মি $AD$ আছে, কিন্তু দুটিই $AD$-এর **একই পাশে** — তাই সন্নিহিত নয়।

#### সমকোণ ও লম্ব (Right angle)

::: concept কাগজ ভাঁজ করে সমকোণ
কাগজে একটি সরলরেখা আঁকো। এবার এমনভাবে ভাঁজ করো যেন রেখাটির এক অংশ অন্য অংশের ওপর ঠিক মিলে যায়। ভাঁজের দাগ রেখাটির সঙ্গে দুই পাশে দুটি সমান কোণ তৈরি করবে। এদের প্রতিটিই সমকোণ।
:::

::: formula সমকোণ ও লম্ব
একই রেখার ওপর অবস্থিত দুটি সন্নিহিত কোণ **পরস্পর সমান** হলে প্রত্যেকটি এক সমকোণ বা $90^\circ$। সমকোণের বাহু দুটি পরস্পরের ওপর **লম্ব**।
:::

::: fig চিত্র: $\angle BAC=\angle DAC=90^\circ$, তাই $AC\perp BD$
<svg viewBox="0 0 320 170" width="290" class="anim">
<line x1="20" y1="140" x2="300" y2="140" class="arrow2 s1"/>
<line x1="160" y1="140" x2="160" y2="20" class="arrow s2"/>
<path d="M 173 140 L 173 127 L 160 127" class="thin s3"/>
<path d="M 160 127 L 147 127 L 147 140" class="thin s3"/>
<circle cx="160" cy="140" r="2.8" class="dot s1"/>
<circle cx="55" cy="140" r="2.8" class="dot s1"/>
<circle cx="265" cy="140" r="2.8" class="dot s1"/>
<circle cx="160" cy="45" r="2.8" class="dot s2"/>
<text x="55" y="163" class="lbl s1" text-anchor="middle">B</text>
<text x="160" y="163" class="lbl s1" text-anchor="middle">A</text>
<text x="265" y="163" class="lbl s1" text-anchor="middle">D</text>
<text x="145" y="50" class="lbl s2" text-anchor="middle">C</text>
<text x="122" y="117" class="num s3" text-anchor="middle">90°</text>
<text x="198" y="117" class="num s3" text-anchor="middle">90°</text>
</svg>
:::

**কেন $90^\circ$?** $\angle BAD$ সরল কোণ, তাই $\angle BAC+\angle DAC=180^\circ$। কোণ দুটি সমান হলে প্রত্যেকটি $\dfrac{180^\circ}{2}=90^\circ$। তখন লেখা হয় $AC\perp BD$।

#### সূক্ষ্মকোণ ও স্থূলকোণ (Acute angle and obtuse angle)

::: formula সূক্ষ্মকোণ ও স্থূলকোণ
- **সূক্ষ্মকোণ:** এক সমকোণ থেকে ছোট কোণ ($0^\circ<\theta<90^\circ$)।
- **স্থূলকোণ:** এক সমকোণ থেকে বড় কিন্তু দুই সমকোণ থেকে ছোট কোণ ($90^\circ<\theta<180^\circ$)।
:::

::: fig চিত্র: $\angle AOC$ সূক্ষ্মকোণ, $\angle AOB$ সমকোণ, $\angle AOD$ স্থূলকোণ
<svg viewBox="0 0 330 190" width="310" class="anim">
<line x1="140" y1="160" x2="300" y2="160" class="arrow s1"/>
<line x1="140" y1="160" x2="140" y2="25" class="arrow s2"/>
<path d="M 153 160 L 153 147 L 140 147" class="thin s2"/>
<line x1="140" y1="160" x2="223.1" y2="53.6" class="arrow s3 sA"/>
<path d="M 174 160 A 34 34 0 0 0 160.9 133.2" pathLength="1" class="arc draw s3 sA"/>
<line x1="140" y1="160" x2="68.3" y2="57.6" class="arrow s4 hl"/>
<path d="M 194 160 A 54 54 0 0 0 109 115.8" pathLength="1" class="arc draw s4"/>
<circle cx="140" cy="160" r="2.8" class="dot "/>
<text x="140" y="183" class="lbl" text-anchor="middle">O</text>
<text x="285" y="183" class="lbl s1" text-anchor="middle">A</text>
<text x="140" y="19" class="lbl s2" text-anchor="middle">B</text>
<text x="232.3" y="46.8" class="lbl s3" text-anchor="middle">C</text>
<text x="59.1" y="49.5" class="lbl s4" text-anchor="middle">D</text>
<text x="222" y="117" class="bn small tA s3" text-anchor="start">সূক্ষ্মকোণ</text>
<text x="92" y="123" class="bn small tB s4" text-anchor="end">স্থূলকোণ</text>
</svg>
:::

$OB$ হলো $90^\circ$-এর সীমারেখা। $OC$ রশ্মি $OA$ ও $OB$-এর মাঝে, তাই $\angle AOC$ সূক্ষ্মকোণ। $OD$ রশ্মি $OB$ পেরিয়ে গেছে, তাই $\angle AOD$ স্থূলকোণ।

#### প্রবৃদ্ধ কোণ (Reflex angle)

::: formula প্রবৃদ্ধ কোণ
দুই সমকোণ থেকে বড় কিন্তু চার সমকোণ থেকে ছোট কোণ ($180^\circ<\theta<360^\circ$)।
:::

::: fig চিত্র: বড় চাপটি প্রবৃদ্ধ $\angle AOC$; ছোট চাপটি বাকি দিকের কোণ
<svg viewBox="0 0 330 195" width="300" class="anim">
<line x1="170" y1="95" x2="310" y2="95" class="arrow s1"/>
<line x1="170" y1="95" x2="67.6" y2="166.7" class="arrow s2"/>
<path d="M 220 95 A 50 50 0 1 0 129 123.7" pathLength="1" class="arc draw s3"/>
<path d="M 148.7 109.9 A 26 26 0 0 0 196 95" class="thin dash s4"/>
<circle cx="170" cy="95" r="2.8" class="dot "/>
<text x="176" y="86" class="lbl" text-anchor="start">O</text>
<text x="290" y="118" class="lbl s1" text-anchor="middle">A</text>
<text x="98" y="171" class="lbl s2" text-anchor="middle">C</text>
<text x="170" y="33" class="num tB s3" text-anchor="middle">215°</text>
<text x="192" y="147" class="num s4" text-anchor="middle">145°</text>
</svg>
:::

একই দুটি রশ্মি দুইভাবে ফাঁক তৈরি করে: ছোট দিকের কোণ ও বড় দিকের কোণ। পুরো এক পাক $360^\circ$, তাই

$$\text{প্রবৃদ্ধ কোণ} = 360^\circ - \text{ছোট দিকের কোণ}$$

::: warn
শুধু $\angle AOC$ লিখলে সাধারণত ছোট দিকের কোণটি বোঝায়। প্রবৃদ্ধ কোণ বোঝাতে চাইলে চিত্রে বড় চাপটি এঁকে দেখাও বা “প্রবৃদ্ধ $\angle AOC$” লেখো।
:::

::: example অতিরিক্ত উদাহরণ: কোণ চেনা
(ক) $35^\circ$, $90^\circ$, $128^\circ$, $180^\circ$, $250^\circ$ — কোনটি কোন প্রকার কোণ?

(খ) $\angle AOC=145^\circ$ হলে প্রবৃদ্ধ $\angle AOC$ কত?

::: sol
**(ক)**

| কোণ | তুলনা | প্রকার |
|---|---|---|
| $35^\circ$ | $35^\circ<90^\circ$ | সূক্ষ্মকোণ |
| $90^\circ$ | ঠিক এক সমকোণ | সমকোণ |
| $128^\circ$ | $90^\circ<128^\circ<180^\circ$ | স্থূলকোণ |
| $180^\circ$ | ঠিক দুই সমকোণ | সরল কোণ |
| $250^\circ$ | $180^\circ<250^\circ<360^\circ$ | প্রবৃদ্ধ কোণ |

**(খ)** প্রবৃদ্ধ $\angle AOC=360^\circ-145^\circ=215^\circ$।

**উত্তর:** (ক) সারণিতে দেখানো হয়েছে; (খ) $215^\circ$
:::
:::
