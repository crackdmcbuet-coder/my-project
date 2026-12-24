### আয়নার প্রতিফলন ও প্রতিসাম্য রেখা

::: concept আয়নায় অর্ধেক, চোখে পুরোটা
কাগজে শুধু ডান অর্ধেক A আঁকো এবং কাটা কিনারায় একটি আয়না খাড়া করে ধরো। আয়নার ভেতরে বাঁ অর্ধেকটি দেখা যাবে, আর চোখে পড়বে একটি পুরো A। অর্থাৎ A-এর এক অর্ধেক অন্য অর্ধেকের আয়নার ছবি।
:::

::: fig চিত্র: A বর্ণের অর্ধেক ও আয়নায় তার প্রতিচ্ছবি মিলে পুরো A
<svg viewBox="0 0 370 220" width="330" class="anim">
<path d="M 170.0 34.0 L 192.0 34.0 L 245.0 184.0 L 212.0 184.0 L 200.0 146.0 L 170.0 146.0 L 170.0 116.0 L 189.0 116.0 L 170.0 76.0 Z" class="fillA"/>
<path d="M 170.0 34.0 L 148.0 34.0 L 95.0 184.0 L 128.0 184.0 L 140.0 146.0 L 170.0 146.0 L 170.0 116.0 L 151.0 116.0 L 170.0 76.0 Z" class="fillB s3"/>
<line x1="170.0" y1="8.0" x2="170.0" y2="212.0" pathLength="1" class="draw s1 thick hl"/>
<text x="178.0" y="18.0" class="bn tB s1" text-anchor="start">আয়না</text>
<text x="275.0" y="110.0" class="bn tA" text-anchor="start">আসল অর্ধেক</text>
<text x="70.0" y="110.0" class="bn tB s3" text-anchor="end">প্রতিচ্ছবি</text>
<line x1="148.0" y1="34.0" x2="192.0" y2="34.0" class="dash thin s2"/>
<line x1="95.0" y1="184.0" x2="245.0" y2="184.0" class="dash thin s2"/>
<circle cx="148.0" cy="34.0" r="2.5" class="dot s3"/>
<circle cx="192.0" cy="34.0" r="2.5" class="dot"/>
<circle cx="95.0" cy="184.0" r="2.5" class="dot s3"/>
<circle cx="245.0" cy="184.0" r="2.5" class="dot"/>
</svg>
:::

::: formula প্রতিফলন প্রতিসমতা (Reflection symmetry)
কোনো চিত্রের প্রতিসাম্য রেখা থাকে **যদি এবং কেবল যদি** ওই রেখায় আয়না ধরলে চিত্রের এক অর্ধেকের প্রতিচ্ছবি বাকি অর্ধেকের সাথে মিলে যায়। তাই প্রতিসাম্য রেখা খুঁজতে একটি কাল্পনিক আয়নার অবস্থান ভাবা হয়, আর রেখা প্রতিসমতার আরেক নাম **প্রতিফলন প্রতিসমতা**।
:::

#### একটি বিন্দুর প্রতিচ্ছবি কোথায় পড়ে?

আয়নার যত সামনে দাঁড়াও, তোমার ছবি আয়নার ঠিক তত পেছনে দেখা যায়, আর ছবিটা থাকে সোজাসুজি বিপরীতে। জ্যামিতিতেও নিয়মটি একই।

::: formula বিন্দুর প্রতিচ্ছবির নিয়ম
$l$ রেখার সাপেক্ষে $P$ বিন্দুর প্রতিচ্ছবি $P'$ হলে $l$ রেখাটি $PP'$ রেখাংশের **লম্বদ্বিখণ্ডক**। অর্থাৎ $PP'\perp l$ এবং $PM=P'M$, যেখানে $M$ হলো $PP'$ ও $l$-এর ছেদবিন্দু।

$P$ বিন্দুটি $l$-এর ওপরেই থাকলে তার প্রতিচ্ছবি সে নিজেই।
:::

::: fig চিত্র: $l$ রেখার সাপেক্ষে $P$ বিন্দুর প্রতিচ্ছবি $P'$ বের করার ধাপ
<svg viewBox="0 0 340 225" width="310" class="anim">
<line x1="117.5" y1="205.9" x2="222.5" y2="24.1" class="thick hl"/>
<text x="234.5" y="32.1" class="lbl" text-anchor="middle">l</text>
<circle cx="75.0" cy="75.0" r="3.0" class="dot"/>
<text x="63.0" y="71.0" class="lbl" text-anchor="middle">P</text>
<line x1="75.0" y1="75.0" x2="163.6" y2="126.1" pathLength="1" class="draw aux s1"/>
<path d="M 155.8 121.6 L 160.3 113.8 L 168.1 118.3" class="thin s1"/>
<text x="169.6" y="156.1" class="lbl s1" text-anchor="middle">M</text>
<line x1="163.6" y1="126.1" x2="252.1" y2="177.3" pathLength="1" class="draw aux s2"/>
<line x1="115.1" y1="103.9" x2="120.1" y2="95.2" class="thin s3"/>
<line x1="118.5" y1="105.9" x2="123.5" y2="97.2" class="thin s3"/>
<line x1="203.6" y1="155.0" x2="208.6" y2="146.4" class="thin s3"/>
<line x1="207.1" y1="157.0" x2="212.1" y2="148.4" class="thin s3"/>
<circle cx="252.1" cy="177.3" r="3.0" class="dot s3"/>
<text x="268.1" y="187.3" class="lbl s3" text-anchor="middle">P′</text>
</svg>
:::

::: steps প্রতিচ্ছবি বিন্দু আঁকার ধাপ
1. **লম্ব টানো:** $P$ থেকে $l$ রেখার ওপর $PM$ লম্ব আঁকো।
2. **বাড়াও:** $PM$-কে $l$-এর অন্য পাশে বর্ধিত করো।
3. **সমান করে কাটো:** বর্ধিত অংশ থেকে $MP'=PM$ কেটে নাও। $P'$-ই প্রতিচ্ছবি।
:::

::: warn হেলানো রেখায় সতর্ক থাকো
রেখা কোনাকুনি হলে অনেকে ফোঁটাটি অনুভূমিক বা খাড়াভাবে অন্য পাশে বসিয়ে দেয়। প্রতিচ্ছবি বসবে **রেখাটির সাথে লম্ব** দিকে, খাতার কিনারার সাথে মিলিয়ে নয়।
:::

::: example সমদ্বিবাহু ত্রিভুজের প্রতিসাম্য রেখা
$\triangle ABC$-এ $AB=AC$ এবং $D$, $BC$-এর মধ্যবিন্দু। দেখাও যে, $AD$ ত্রিভুজটির একটি প্রতিসাম্য রেখা।

::: sol
::: fig চিত্র: সমদ্বিবাহু $\triangle ABC$-এর প্রতিসাম্য রেখা $AD$
<svg viewBox="0 0 260 205" width="240" class="anim">
<polygon points="130.0,20.0 45.0,180.0 215.0,180.0" class="fillA"/>
<line x1="130.0" y1="20.0" x2="130.0" y2="180.0" pathLength="1" class="draw thick hl s1"/>
<line x1="83.1" y1="97.7" x2="91.9" y2="102.3" class="thin"/>
<line x1="168.1" y1="102.3" x2="176.9" y2="97.7" class="thin"/>
<line x1="85.5" y1="185.0" x2="85.5" y2="175.0" class="thin s2"/>
<line x1="89.5" y1="185.0" x2="89.5" y2="175.0" class="thin s2"/>
<line x1="170.5" y1="185.0" x2="170.5" y2="175.0" class="thin s2"/>
<line x1="174.5" y1="185.0" x2="174.5" y2="175.0" class="thin s2"/>
<path d="M 130.0 170.0 L 140.0 170.0 L 140.0 180.0" class="thin s3"/>
<text x="130.0" y="13.0" class="lbl" text-anchor="middle">A</text>
<text x="33.0" y="192.0" class="lbl" text-anchor="middle">B</text>
<text x="227.0" y="192.0" class="lbl" text-anchor="middle">C</text>
<text x="130.0" y="198.0" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=AC$ এবং $BD=CD$। দেখাতে হবে, $AD$ রেখার সাপেক্ষে $B$-এর প্রতিচ্ছবি $C$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle ACD$-এ $AB=AC$, $BD=CD$, $AD=AD$ | দেওয়া আছে; $AD$ সাধারণ বাহু |
| ২. $\triangle ABD\cong\triangle ACD$ | বাহু-বাহু-বাহু সর্বসমতা |
| ৩. $\angle ADB=\angle ADC$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৪. $\angle ADB=\angle ADC=90^\circ$ | কোণ দুটি রৈখিক যুগল, যোগফল $180^\circ$ |
| ৫. $AD$, $BC$-এর লম্বদ্বিখণ্ডক, তাই $B$-এর প্রতিচ্ছবি $C$ | ধাপ ৪ এবং $BD=CD$ |
| ৬. $A$ ও $D$-এর প্রতিচ্ছবি তারা নিজেরাই | বিন্দু দুটি $AD$ রেখার ওপর |

সুতরাং ভাঁজ করলে $\triangle ABD$ ঠিক $\triangle ACD$-এর ওপর পড়ে; $AD$ একটি প্রতিসাম্য রেখা। **(দেখানো হলো)**
:::
:::

::: example অর্ধেক চিত্র সম্পূর্ণ করা
ছক কাগজে একটি খাড়া আয়না-রেখার বাঁ পাশে $PQRST$ অর্ধেক চিত্র আঁকা আছে ($P$ ও $T$ রেখার ওপর)। $Q$ রেখা থেকে $4$ ঘর এবং $R$ ও $S$ রেখা থেকে $2$ ঘর বাঁয়ে। $Q$ ও $R$ আছে $P$-এর $4$ ঘর নিচের সারিতে, আর $S$ ও $T$ আছে আরও $3$ ঘর নিচের সারিতে। চিত্রটি সম্পূর্ণ করো। $QQ'$ কত ঘর?

::: sol
::: fig চিত্র: ছক কাগজে অর্ধেক চিত্র সম্পূর্ণ করা
<svg viewBox="0 0 264 216" width="270" class="anim">
<line x1="22.0" y1="200.0" x2="22.0" y2="10.8" class="grid"/>
<line x1="44.0" y1="200.0" x2="44.0" y2="10.8" class="grid"/>
<line x1="66.0" y1="200.0" x2="66.0" y2="10.8" class="grid"/>
<line x1="88.0" y1="200.0" x2="88.0" y2="10.8" class="grid"/>
<line x1="110.0" y1="200.0" x2="110.0" y2="10.8" class="grid"/>
<line x1="132.0" y1="200.0" x2="132.0" y2="10.8" class="grid"/>
<line x1="154.0" y1="200.0" x2="154.0" y2="10.8" class="grid"/>
<line x1="176.0" y1="200.0" x2="176.0" y2="10.8" class="grid"/>
<line x1="198.0" y1="200.0" x2="198.0" y2="10.8" class="grid"/>
<line x1="220.0" y1="200.0" x2="220.0" y2="10.8" class="grid"/>
<line x1="242.0" y1="200.0" x2="242.0" y2="10.8" class="grid"/>
<line x1="22.0" y1="200.0" x2="242.0" y2="200.0" class="grid"/>
<line x1="22.0" y1="178.0" x2="242.0" y2="178.0" class="grid"/>
<line x1="22.0" y1="156.0" x2="242.0" y2="156.0" class="grid"/>
<line x1="22.0" y1="134.0" x2="242.0" y2="134.0" class="grid"/>
<line x1="22.0" y1="112.0" x2="242.0" y2="112.0" class="grid"/>
<line x1="22.0" y1="90.0" x2="242.0" y2="90.0" class="grid"/>
<line x1="22.0" y1="68.0" x2="242.0" y2="68.0" class="grid"/>
<line x1="22.0" y1="46.0" x2="242.0" y2="46.0" class="grid"/>
<line x1="22.0" y1="24.0" x2="242.0" y2="24.0" class="grid"/>
<polygon points="132.0,24.0 44.0,112.0 88.0,112.0 88.0,178.0 132.0,178.0" class="fillA"/>
<line x1="44.0" y1="112.0" x2="220.0" y2="112.0" class="dash thin s1"/>
<line x1="88.0" y1="178.0" x2="176.0" y2="178.0" class="dash thin s2"/>
<polygon points="132.0,24.0 220.0,112.0 176.0,112.0 176.0,178.0 132.0,178.0" class="fillB s3"/>
<line x1="132.0" y1="204.4" x2="132.0" y2="8.6" class="thick hl"/>
<circle cx="220.0" cy="112.0" r="3.0" class="dot s1"/>
<circle cx="176.0" cy="112.0" r="3.0" class="dot s2"/>
<circle cx="176.0" cy="178.0" r="3.0" class="dot s2"/>
<text x="122.0" y="20.0" class="lbl" text-anchor="middle">P</text>
<text x="36.0" y="104.0" class="lbl" text-anchor="middle">Q</text>
<text x="98.0" y="128.0" class="lbl" text-anchor="middle">R</text>
<text x="78.0" y="191.0" class="lbl" text-anchor="middle">S</text>
<text x="123.0" y="193.0" class="lbl" text-anchor="middle">T</text>
<text x="230.0" y="104.0" class="lbl s1" text-anchor="middle">Q′</text>
<text x="163.0" y="129.0" class="lbl s2" text-anchor="middle">R′</text>
<text x="189.0" y="191.0" class="lbl s2" text-anchor="middle">S′</text>
</svg>
:::

আয়না-রেখা খাড়া, তাই প্রতিটি বিন্দু একই সারিতে থেকে ডান পাশে সমান দূরে যাবে।

| বিন্দু | রেখার বাঁয়ে দূরত্ব | প্রতিচ্ছবি | রেখার ডানে দূরত্ব |
|---|---|---|---|
| $P$ | $0$ | $P$ নিজেই | $0$ |
| $Q$ | $4$ ঘর | $Q'$ | $4$ ঘর |
| $R$ | $2$ ঘর | $R'$ | $2$ ঘর |
| $S$ | $2$ ঘর | $S'$ | $2$ ঘর |
| $T$ | $0$ | $T$ নিজেই | $0$ |

এবার $P, Q', R', S', T$ একই ক্রমে যোগ করলে একটি ওপরমুখী তির পাওয়া যায়।

**উত্তর:** সম্পূর্ণ চিত্রটি একটি তির; $QQ'=4+4=8$ ঘর।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৮০)
**(ক)** পাঁচটি চিত্রে প্রতিসাম্য রেখা দেওয়া আছে; অন্য ফোঁটাটি দেখাও।

**(খ)** প্রতিসাম্য রেখার সংখ্যা নির্ণয় করো: (১) সমদ্বিবাহু ত্রিভুজ (২) বিষমবাহু ত্রিভুজ (৩) বর্গক্ষেত্র (৪) রম্বস (৫) সুষম ষড়ভুজ (৬) পঞ্চভুজ (৭) বৃত্ত

::: sol
**(ক)** প্রতিটি ফোঁটা থেকে দেওয়া রেখার ওপর লম্ব টেনে অন্য পাশে সমান দূরে ফোঁটা বসাই।

::: fig চিত্র: কালো ফোঁটা দেওয়া ছিল, কমলা ফোঁটা তার প্রতিচ্ছবি
<svg viewBox="0 0 610 150" width="540" class="anim">
<rect x="20" y="25" width="90" height="90" class="fillA"/>
<line x1="20.0" y1="25.0" x2="110.0" y2="115.0" class="hl"/>
<circle cx="28.0" cy="49.0" r="4.0" class="dot"/>
<line x1="28.0" y1="49.0" x2="44.0" y2="33.0" class="dash thin s1"/>
<circle cx="44.0" cy="33.0" r="4.0" class="fillB sB s1"/>
<rect x="135" y="28" width="96" height="84" class="fillA"/>
<line x1="135.0" y1="70.0" x2="231.0" y2="70.0" class="hl"/>
<circle cx="212.0" cy="102.0" r="4.0" class="dot"/>
<line x1="212.0" y1="102.0" x2="212.0" y2="38.0" class="dash thin s2"/>
<circle cx="212.0" cy="38.0" r="4.0" class="fillB sB s2"/>
<polygon points="310.0,22.0 252.0,112.0 368.0,112.0" class="fillA"/>
<line x1="310.0" y1="22.0" x2="310.0" y2="112.0" class="hl"/>
<circle cx="300.0" cy="54.0" r="4.0" class="dot"/>
<line x1="300.0" y1="54.0" x2="320.0" y2="54.0" class="dash thin s3"/>
<circle cx="320.0" cy="54.0" r="4.0" class="fillB sB s3"/>
<circle cx="432.0" cy="70.0" r="46.0" class="fillA"/>
<line x1="389.5" y1="87.6" x2="474.5" y2="52.4" class="hl"/>
<circle cx="457.0" cy="47.0" r="4.0" class="dot"/>
<line x1="457.0" y1="47.0" x2="465.9" y2="68.5" class="dash thin s4"/>
<circle cx="465.9" cy="68.5" r="4.0" class="fillB sB s4"/>
<circle cx="547.0" cy="70.0" r="46.0" class="fillA"/>
<line x1="501.5" y1="29.4" x2="592.5" y2="110.6" class="hl"/>
<circle cx="545.0" cy="46.0" r="4.0" class="dot"/>
<line x1="545.0" y1="46.0" x2="522.9" y2="70.7" class="dash thin s5"/>
<circle cx="522.9" cy="70.7" r="4.0" class="fillB sB s5"/>
<circle cx="545.0" cy="93.0" r="4.0" class="dot"/>
<line x1="545.0" y1="93.0" x2="569.6" y2="65.4" class="dash thin s5"/>
<circle cx="569.6" cy="65.4" r="4.0" class="fillB sB s5"/>
<text x="65.0" y="140.0" class="bn" text-anchor="middle">(১)</text>
<text x="183.0" y="140.0" class="bn" text-anchor="middle">(২)</text>
<text x="310.0" y="140.0" class="bn" text-anchor="middle">(৩)</text>
<text x="432.0" y="140.0" class="bn" text-anchor="middle">(৪)</text>
<text x="547.0" y="140.0" class="bn" text-anchor="middle">(৫)</text>
</svg>
:::

- **(১) বর্গ, রেখা কর্ণ বরাবর:** ফোঁটাটি বাঁ বাহুর গা ঘেঁষে, ওপরের দিকে। প্রতিচ্ছবি পড়ে ওপরের বাহুর গা ঘেঁষে, বাঁ কোনার কাছে। (বইয়ের ছাপা ছবিটি সামান্য চওড়া দেখায়; কর্ণ প্রতিসাম্য রেখা হতে হলে চিত্রটি বর্গ হতেই হবে, তাই বর্গ ধরা হলো।)
- **(২) আয়তক্ষেত্র, রেখা শোয়ানো:** ফোঁটাটি নিচে ডান দিকে। প্রতিচ্ছবি ঠিক তার সোজা ওপরে, ওপরের অর্ধেকে।
- **(৩) ত্রিভুজ, রেখা শীর্ষ থেকে লম্ব:** ফোঁটাটি রেখার বাঁয়ে। প্রতিচ্ছবি একই উচ্চতায়, রেখার ডানে সমান দূরে।
- **(৪) বৃত্ত, রেখা হেলানো ব্যাস:** ফোঁটাটি ব্যাসের ওপরে। প্রতিচ্ছবি ব্যাসের নিচে, ব্যাসের সাথে লম্ব দিকে সমান দূরে।
- **(৫) বৃত্ত, দুটি ফোঁটা দেওয়া:** ফোঁটা দুটির যোগরেখা হেলানো রেখাটির ওপর লম্ব নয়, তাই এরা একে অপরের প্রতিচ্ছবি **নয়**। প্রতিটির আলাদা প্রতিচ্ছবি আঁকতে হবে: ওপরেরটির ছবি পড়ে বাঁ দিকে, নিচেরটির ছবি ডান দিকে। এভাবে মোট $4$টি ফোঁটা হয়।

**(খ)** প্রতিটি চিত্রে সম্ভাব্য সব ভাঁজ-রেখা আঁকি।

::: fig চিত্র: সাতটি চিত্রের প্রতিসাম্য রেখা
<svg viewBox="0 0 540 368" width="500" class="anim">
<polygon points="70.0,25.0 36.0,115.0 104.0,115.0" class="fillA"/>
<line x1="70.0" y1="10.0" x2="70.0" y2="130.0" pathLength="1" class="draw hl s1"/>
<text x="70.0" y="150.0" class="bn b" text-anchor="middle">সমদ্বিবাহু ত্রিভুজ</text>
<text x="70.0" y="168.0" class="bn tB s1" text-anchor="middle">1টি</text>
<polygon points="185.0,30.0 155.0,115.0 253.0,115.0" class="fillA"/>
<text x="205.0" y="150.0" class="bn b" text-anchor="middle">বিষমবাহু ত্রিভুজ</text>
<text x="205.0" y="168.0" class="bn tB s2" text-anchor="middle">0টি (নেই)</text>
<polygon points="381.0,31.0 381.0,113.0 299.0,113.0 299.0,31.0" class="fillA"/>
<line x1="390.2" y1="21.8" x2="289.8" y2="122.2" pathLength="1" class="draw s3 hl"/>
<line x1="394.0" y1="72.0" x2="286.0" y2="72.0" pathLength="1" class="draw s3 hl"/>
<line x1="390.2" y1="122.2" x2="289.8" y2="21.8" pathLength="1" class="draw s3 hl"/>
<line x1="340.0" y1="126.0" x2="340.0" y2="18.0" pathLength="1" class="draw s3 hl"/>
<text x="340.0" y="150.0" class="bn b" text-anchor="middle">বর্গক্ষেত্র</text>
<text x="340.0" y="168.0" class="bn tB s3" text-anchor="middle">4টি</text>
<polygon points="470.0,20.0 504.0,72.0 470.0,124.0 436.0,72.0" class="fillA"/>
<line x1="470.0" y1="6.0" x2="470.0" y2="136.0" pathLength="1" class="draw hl s4"/>
<line x1="422.0" y1="72.0" x2="518.0" y2="72.0" pathLength="1" class="draw hl s4"/>
<text x="470.0" y="150.0" class="bn b" text-anchor="middle">রম্বস</text>
<text x="470.0" y="168.0" class="bn tB s4" text-anchor="middle">2টি</text>
<polygon points="120.0,205.0 163.3,230.0 163.3,280.0 120.0,305.0 76.7,280.0 76.7,230.0" class="fillA"/>
<line x1="120.0" y1="191.0" x2="120.0" y2="319.0" pathLength="1" class="draw s5 hl"/>
<line x1="148.7" y1="205.4" x2="91.3" y2="304.6" pathLength="1" class="draw s5 hl"/>
<line x1="175.4" y1="223.0" x2="64.6" y2="287.0" pathLength="1" class="draw s5 hl"/>
<line x1="177.3" y1="255.0" x2="62.7" y2="255.0" pathLength="1" class="draw s5 hl"/>
<line x1="175.4" y1="287.0" x2="64.6" y2="223.0" pathLength="1" class="draw s5 hl"/>
<line x1="148.7" y1="304.6" x2="91.3" y2="205.4" pathLength="1" class="draw s5 hl"/>
<text x="120.0" y="342.0" class="bn b" text-anchor="middle">সুষম ষড়ভুজ</text>
<text x="120.0" y="360.0" class="bn tB s5" text-anchor="middle">6টি</text>
<polygon points="270.0,208.0 317.6,242.5 299.4,298.5 240.6,298.5 222.4,242.5" class="fillA"/>
<line x1="270.0" y1="194.0" x2="270.0" y2="312.5" pathLength="1" class="draw s6 hl"/>
<line x1="302.0" y1="213.9" x2="232.4" y2="309.8" pathLength="1" class="draw s6 hl"/>
<line x1="330.9" y1="238.2" x2="218.2" y2="274.8" pathLength="1" class="draw s6 hl"/>
<line x1="321.8" y1="274.8" x2="209.1" y2="238.2" pathLength="1" class="draw s6 hl"/>
<line x1="307.6" y1="309.8" x2="238.0" y2="213.9" pathLength="1" class="draw s6 hl"/>
<text x="270.0" y="342.0" class="bn b" text-anchor="middle">সুষম পঞ্চভুজ</text>
<text x="270.0" y="360.0" class="bn tB s6" text-anchor="middle">5টি</text>
<circle cx="420.0" cy="255.0" r="48.0" class="fillA"/>
<line x1="358.0" y1="255.0" x2="482.0" y2="255.0" pathLength="1" class="draw hl s7"/>
<line x1="360.1" y1="239.0" x2="479.9" y2="271.0" pathLength="1" class="draw hl s7"/>
<line x1="366.3" y1="224.0" x2="473.7" y2="286.0" pathLength="1" class="draw hl s7"/>
<line x1="376.2" y1="211.2" x2="463.8" y2="298.8" pathLength="1" class="draw hl s7"/>
<line x1="389.0" y1="201.3" x2="451.0" y2="308.7" pathLength="1" class="draw hl s7"/>
<line x1="404.0" y1="195.1" x2="436.0" y2="314.9" pathLength="1" class="draw hl s7"/>
<line x1="420.0" y1="193.0" x2="420.0" y2="317.0" pathLength="1" class="draw hl s7"/>
<line x1="436.0" y1="195.1" x2="404.0" y2="314.9" pathLength="1" class="draw hl s7"/>
<line x1="451.0" y1="201.3" x2="389.0" y2="308.7" pathLength="1" class="draw hl s7"/>
<line x1="463.8" y1="211.2" x2="376.2" y2="298.8" pathLength="1" class="draw hl s7"/>
<line x1="473.7" y1="224.0" x2="366.3" y2="286.0" pathLength="1" class="draw hl s7"/>
<line x1="479.9" y1="239.0" x2="360.1" y2="271.0" pathLength="1" class="draw hl s7"/>
<text x="420.0" y="342.0" class="bn b" text-anchor="middle">বৃত্ত</text>
<text x="420.0" y="360.0" class="bn tB s7" text-anchor="middle">অসংখ্য</text>
</svg>
:::

| চিত্র | সংখ্যা | রেখাগুলো কী |
|:---|:---:|:---|
| (১) সমদ্বিবাহু ত্রিভুজ | $1$ | শীর্ষ থেকে ভূমির মধ্যবিন্দু |
| (২) বিষমবাহু ত্রিভুজ | $0$ | কোনো দুই বাহু সমান নয়, তাই ভাঁজে মেলে না |
| (৩) বর্গক্ষেত্র | $4$ | $2$টি কর্ণ ও বিপরীত বাহুর মধ্যবিন্দুগামী $2$টি |
| (৪) রম্বস | $2$ | $2$টি কর্ণ |
| (৫) সুষম ষড়ভুজ | $6$ | $3$টি শীর্ষ–শীর্ষ ও $3$টি মধ্যবিন্দু–মধ্যবিন্দু |
| (৬) পঞ্চভুজ (সুষম) | $5$ | শীর্ষ ও বিপরীত বাহুর মধ্যবিন্দু |
| (৭) বৃত্ত | অসংখ্য | কেন্দ্রগামী প্রতিটি রেখা |

(১)-এ ত্রিভুজটি সমবাহু নয় এবং (৪)-এ রম্বসটি বর্গ নয় ধরা হয়েছে। (৬)-এ বইয়ে শুধু "পঞ্চভুজ" লেখা; সংখ্যাটি $5$ হয় পঞ্চভুজটি **সুষম** হলে। সুষম না হলে রেখা একটিও না থাকতে পারে, বড়জোর একটি থাকে।

**উত্তর:** (১) $1$, (২) $0$, (৩) $4$, (৪) $2$, (৫) $6$, (৬) $5$ (সুষম হলে), (৭) অসংখ্য।
:::
:::

::: compare চতুর্ভুজের প্রতিসাম্য রেখা মনে রাখো
| চতুর্ভুজ | কর্ণ কি প্রতিসাম্য রেখা? | বিপরীত বাহুর মধ্যবিন্দুগামী রেখা? | মোট |
|---|---|---|---|
| বর্গ | হ্যাঁ, $2$টি | হ্যাঁ, $2$টি | $4$ |
| আয়ত (বর্গ নয়) | না | হ্যাঁ, $2$টি | $2$ |
| রম্বস (বর্গ নয়) | হ্যাঁ, $2$টি | না | $2$ |
| সামান্তরিক (আয়ত বা রম্বস নয়) | না | না | $0$ |
:::
