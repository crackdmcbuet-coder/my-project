## ৫.৩ প্যাসকেলের সূত্র ও বাতাসের চাপ

এই অংশে দুটি প্রশ্নের উত্তর খুঁজব। আবদ্ধ তরলের এক জায়গায় চাপ দিলে অন্য জায়গায় কী হয়? আর আমাদের চারপাশের বাতাস কতটা চাপ দেয়, সেটা মাপা যায় কীভাবে? (পাঠ্যবইয়ের ৫.৩.৩, ৫.৪, ৫.৪.১ ও ৫.৪.২ অনুচ্ছেদ, পৃষ্ঠা ১৪০-১৪৭।)

### প্যাসকেলের সূত্র (বইয়ের ৫.৩.৩)

::: concept টুথপেস্টের টিউব দিয়ে ভাবো
মুখ আটকানো একটা টুথপেস্টের টিউবের এক কোণে আঙুল দিয়ে চাপ দাও। শুধু ওই কোণ নয়, পুরো টিউবটাই টান টান হয়ে ওঠে। তুমি চাপ দিয়েছ এক জায়গায়, কিন্তু ভেতরের পেস্ট সেই চাপ সবখানে পৌঁছে দিয়েছে। আবদ্ধ তরল ও গ্যাস ঠিক এই কাজটাই করে।
:::

**চাপ কেন ছড়িয়ে পড়ে?** ধরো, ছড়াল না। তাহলে তরলের এক অংশে চাপ বেশি, অন্য অংশে কম। মাঝখানে একটা প্রস্থচ্ছেদ কল্পনা করলে তার এক পাশের বল অন্য পাশের বলের চেয়ে বেশি হবে। তরল তো প্রবাহিত হতে পারে, তাই সে কম চাপের দিকে সরতে থাকবে। এই সরা থামবে তখনই, যখন সবখানে বাড়তি চাপটুকু সমান হয়ে যাবে।

::: fig চিত্র: চাপ অসমান হলে তরল সরে গিয়ে চাপ সমান করে ফেলে
<svg viewBox="0 0 520 222" width="500" class="anim">
<rect x="20" y="50" width="210" height="90" rx="8" class="fillA sA s1"/>
<text x="125" y="28" class="bn b s1" text-anchor="middle">চাপ অসমান: তরল সরে</text>
<line x1="125" y1="50" x2="125" y2="140" class="dash s2"/>
<rect x="22" y="52" width="102" height="86" rx="6" class="fillB nostroke s1"/>
<line x1="42" y1="95" x2="112" y2="95" class="arrow hl s2"/>
<line x1="165" y1="95" x2="135" y2="95" class="arrow hl s2"/>
<text x="72" y="75" class="bn s2" text-anchor="middle">চাপ বেশি</text>
<text x="180" y="75" class="bn s2" text-anchor="middle">চাপ কম</text>
<line x1="95" y1="160" x2="160" y2="160" class="arrow thick sA s3"/>
<text x="125" y="184" class="bn tA s3" text-anchor="middle">এদিকে তরল বয়ে যায়</text>
<rect x="290" y="50" width="210" height="90" rx="8" class="fillA sA s4"/>
<text x="395" y="28" class="bn b s4" text-anchor="middle">চাপ সমান: তরল স্থির</text>
<line x1="395" y1="50" x2="395" y2="140" class="dash s5"/>
<line x1="335" y1="95" x2="385" y2="95" class="arrow hl s5"/>
<line x1="455" y1="95" x2="405" y2="95" class="arrow hl s5"/>
<text x="342" y="75" class="bn s5" text-anchor="middle">চাপ P</text>
<text x="450" y="75" class="bn s5" text-anchor="middle">চাপ P</text>
<text x="395" y="184" class="bn tC s6" text-anchor="middle">দুই পাশের বল সমান</text>
<line x1="238" y1="95" x2="280" y2="95" class="arrow thick s4"/>
<text x="260" y="212" class="bn small" text-anchor="middle">মাঝের ড্যাশ দাগ: কল্পিত প্রস্থচ্ছেদ</text>
</svg>
:::

::: formula প্যাসকেলের সূত্র (Pascal's law)
আবদ্ধ পাত্রে রাখা তরল বা বায়বীয় পদার্থের উপর বাইরে থেকে চাপ দিলে সেই চাপ সমানভাবে সব দিকে সঞ্চালিত হয় এবং পাত্রের সংলগ্ন গায়ে **লম্বভাবে** কাজ করে।
:::

সূত্রটিতে মনে রাখার শব্দ চারটি:

::: cards সূত্রের চারটি মূল কথা
- **আবদ্ধ পাত্র**
  খোলা জায়গায় চাপ দিলে তরল সরে যায়, চাপ ধরে রাখা যায় না।
- **তরল বা বায়বীয়**
  দুটোই প্রবাহী, তাই দুটোর জন্যই সূত্রটি সত্যি।
- **সমানভাবে**
  সঞ্চালনের সময় চাপ কমে না, বাড়েও না।
- **লম্বভাবে**
  পাত্রের গা যেদিকেই বাঁকানো থাকুক, বল কাজ করে গায়ের সাথে $90^\circ$ কোণে।
:::

::: fig চিত্র: আবদ্ধ পাত্রে চাপ সব দিকে সমান এবং গায়ের সাথে লম্ব
<svg viewBox="0 0 530 285" width="500" class="anim">
<path d="M232 60 V112.1 A80 80 0 1 0 268 112.1 V60" class="fillA sA"/>
<rect x="233" y="46" width="34" height="16" class="fillGray"/>
<line x1="250" y1="46" x2="250" y2="24" class="thick"/>
<line x1="216" y1="10" x2="216" y2="44" class="arrow thick hl s1"/>
<text x="206" y="30" class="bn tB s1" text-anchor="end">বাইরের বল F</text>
<text x="250" y="196" class="bn b s2" text-anchor="middle">চাপ P</text>
<line x1="274.0" y1="148.4" x2="289.0" y2="122.5" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="291.6" y1="166.0" x2="317.5" y2="151.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="298.0" y1="190.0" x2="328.0" y2="190.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="291.6" y1="214.0" x2="317.5" y2="229.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="274.0" y1="231.6" x2="289.0" y2="257.5" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="250.0" y1="238.0" x2="250.0" y2="268.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="226.0" y1="231.6" x2="211.0" y2="257.5" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="208.4" y1="214.0" x2="182.5" y2="229.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="202.0" y1="190.0" x2="172.0" y2="190.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="208.4" y1="166.0" x2="182.5" y2="151.0" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="226.0" y1="148.4" x2="211.0" y2="122.5" class="arrow sR s3" style="stroke:#d6336c;stroke-width:2"/>
<line x1="267" y1="54" x2="350" y2="54" class="lead s1"/>
<text x="355" y="59" class="bn s1" text-anchor="start">পিস্টন</text>
<line x1="256" y1="95" x2="350" y2="95" class="lead s2"/>
<text x="355" y="100" class="bn s2" text-anchor="start">আবদ্ধ তরল</text>
<line x1="306.5685424949238" y1="246.5685424949238" x2="355" y2="248" class="lead s3"/>
<text x="360" y="246" class="bn s3" text-anchor="start">পাত্রের গা: চাপের বল</text>
<text x="360" y="266" class="bn s3" text-anchor="start">সবখানে গায়ের সাথে লম্ব</text>
<text x="80" y="185" class="bn s3" text-anchor="middle">সব তীর সমান লম্বা,</text>
<text x="80" y="205" class="bn s3" text-anchor="middle">কারণ চাপ সমান</text>
</svg>
:::

::: warn চাপ আর বল গুলিয়ে ফেলো না
প্যাসকেলের সূত্রে সমানভাবে সঞ্চালিত হয় **চাপ**, **বল** নয়। একই চাপ বেশি ক্ষেত্রফলে পড়লে মোট বল বেশি হয়। পুরো যন্ত্রটা এই পার্থক্যের উপরই দাঁড়িয়ে আছে।
:::

### সূত্রের ব্যবহার: অল্প বলে বেশি বল

একটা সরু আর একটা চওড়া সিলিন্ডার নল দিয়ে যুক্ত, ভেতরে তরল। দুটির মুখে দুটি পিস্টন (চিত্র ৫.০৫)। ছোট পিস্টনে তুমি ঠেলছ, বড় পিস্টন উপরে উঠছে।

::: fig চিত্র ৫.০৫: ছোট পিস্টনে $F_1$ দিলে একই চাপ $P$ বড় পিস্টনে পৌঁছে বড় বল $F_2$ তৈরি করে (ছবিতে $A_2=4A_1$, তাই $l_1=4l_2$)
<svg viewBox="0 0 540 332" width="520" class="anim">
<rect x="130" y="220" width="40" height="70" class="fillA nostroke"><animate attributeName="y" values="140;220;220;140" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/><animate attributeName="height" values="150;70;70;150" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/></rect>
<rect x="260" y="120" width="160" height="170" class="fillA nostroke"><animate attributeName="y" values="140;120;120;140" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/><animate attributeName="height" values="150;170;170;150" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/></rect>
<rect x="168" y="264" width="94" height="20" class="fillA nostroke"/>
<path d="M130 90 V290 H170 V284 H260 V290 H420 V80" class=""/>
<path d="M170 90 V264 H260 V80" class=""/>
<g><animateTransform attributeName="transform" type="translate" values="0 -80;0 0;0 0;0 -80" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/><rect x="131" y="200" width="38" height="20" class="fillGray"/><rect x="146" y="120" width="8" height="80" class="fillGray"/></g>
<g><animateTransform attributeName="transform" type="translate" values="0 20;0 0;0 0;0 20" keyTimes="0;0.45;0.75;1" dur="6s" repeatCount="indefinite"/><rect x="261" y="100" width="158" height="20" class="fillGray"/><rect x="332" y="70" width="16" height="30" class="fillGray"/></g>
<line x1="98" y1="140" x2="130" y2="140" class="dash thin"/>
<line x1="98" y1="220" x2="130" y2="220" class="dash thin"/>
<line x1="110" y1="143" x2="110" y2="217" class="arrow2 sC s4"/>
<text x="94" y="185" class="lbl tC s4" text-anchor="end">l₁</text>
<line x1="420" y1="140" x2="452" y2="140" class="dash thin"/>
<line x1="420" y1="120" x2="452" y2="120" class="dash thin"/>
<line x1="440" y1="120" x2="440" y2="140" class="sC thick s4"/>
<text x="462" y="136" class="lbl tC s4" text-anchor="start">l₂</text>
<line x1="150" y1="62" x2="150" y2="98" class="arrow thick hl s1"/>
<text x="150" y="50" class="lbl tB s1" text-anchor="middle">F₁</text>
<line x1="340" y1="62" x2="340" y2="8" class="arrow thick hl s3"/>
<text x="358" y="26" class="lbl tB s3" text-anchor="start">F₂</text>
<line x1="100" y1="60" x2="136" y2="206" class="lead"/>
<text x="8" y="38" class="bn" text-anchor="start">ছোট পিস্টন,</text>
<text x="8" y="56" class="bn" text-anchor="start">ক্ষেত্রফল A₁</text>
<line x1="400" y1="108" x2="450" y2="76" class="lead"/>
<text x="438" y="52" class="bn" text-anchor="start">বড় পিস্টন,</text>
<text x="438" y="70" class="bn" text-anchor="start">ক্ষেত্রফল A₂</text>
<path d="M150 236 V274 H205" class="arrow sR s2" style="stroke:#d6336c;stroke-width:2"/>
<path d="M212 274 H300 V135" class="arrow sR s2" style="stroke:#d6336c;stroke-width:2"/>
<text x="352" y="210" class="bn s2" text-anchor="middle">একই চাপ P</text>
<text x="352" y="230" class="bn s2" text-anchor="middle">সবখানে</text>
<line x1="215" y1="284" x2="215" y2="306" class="lead"/>
<text x="215" y="322" class="bn" text-anchor="middle">সংযোগকারী নল</text>
</svg>
:::

::: steps যন্ত্রটি কীভাবে কাজ করে
1. **বল প্রয়োগ:** ছোট পিস্টনে নিচের দিকে $F_1$ বল দেওয়া হলো।
2. **চাপ তৈরি:** তরলে চাপ তৈরি হলো $P=\dfrac{F_1}{A_1}$।
3. **চাপের সঞ্চালন:** প্যাসকেলের সূত্র অনুযায়ী একই $P$ নল হয়ে বড় সিলিন্ডারে পৌঁছাল।
4. **বড় বল:** বড় পিস্টনের ক্ষেত্রফল $A_2$ বেশি, তাই তার উপর বল $F_2=PA_2$ অনেক বেশি।
:::

::: formula বলবৃদ্ধিকরণ নীতি
$$P=\frac{F_1}{A_1}\qquad\qquad F_2=PA_2=F_1\left(\frac{A_2}{A_1}\right)$$

বড় পিস্টনের ক্ষেত্রফল যত গুণ বেশি, বলও তত গুণ বেশি।
:::

| প্রতীক | অর্থ | একক (SI) |
|---|:---|---|
| $F_1$ | ছোট পিস্টনে প্রয়োগ করা বল | $\mathrm{N}$ |
| $A_1$ | ছোট পিস্টনের প্রস্থচ্ছেদের ক্ষেত্রফল | $\mathrm{m^2}$ |
| $P$ | তরলে সঞ্চালিত চাপ | $\mathrm{N/m^2}$ বা $\mathrm{Pa}$ |
| $F_2$ | বড় পিস্টনে পাওয়া বল | $\mathrm{N}$ |
| $A_2$ | বড় পিস্টনের প্রস্থচ্ছেদের ক্ষেত্রফল | $\mathrm{m^2}$ |

যেমন $\dfrac{A_2}{A_1}=100$ হলে $F_2=100F_1$। অর্থাৎ $10\,\mathrm{N}$ বল দিয়ে $1000\,\mathrm{N}$ বল পাওয়া যায়। বড় বড় কলকারখানায় আর বিমান নিয়ন্ত্রণে এই পদ্ধতি ব্যবহার করা হয়।

::: warn বল বাড়ে, শক্তি বাড়ে না
এটি **বলবৃদ্ধিকরণ নীতি**, শক্তিবৃদ্ধির নয়। ছোট পিস্টনে যতটুকু শক্তি দেওয়া হয়, বড় পিস্টনে ঠিক ততটুকুই ফেরত আসে। বল যত গুণ বাড়ে, সরণ তত গুণ কমে।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ১৪১-১৪২)
দেখাও যে বল বৃদ্ধি করা হলেও যে পরিমাণ শক্তি প্রয়োগ করা হয়, ঠিক সেই পরিমাণ শক্তিই ফিরে পাওয়া যায়।

::: sol
**ধরি:** ছোট পিস্টনে $F_1$ বল দেওয়ায় সেটি $l_1$ দূরত্ব গেছে, আর বড় পিস্টন $F_2$ বলে $l_2$ দূরত্ব উঠেছে।

**ধাপ ১: ছোট পিস্টনে কাজ**
$$W_1=F_1l_1$$

**ধাপ ২: বড় পিস্টনের বল** (প্যাসকেলের সূত্র থেকে)
$$F_2=F_1\left(\frac{A_2}{A_1}\right)$$

**ধাপ ৩: দুই পিস্টনের সরণের সম্পর্ক।** ছোট পিস্টন $l_1A_1$ আয়তনের তরল সরায়। সেই তরলই বড় পিস্টনের নিচে ঢুকে তাকে $l_2$ দূরত্ব তোলে। কাজেই
$$l_1A_1=l_2A_2\qquad\therefore\; l_2=l_1\left(\frac{A_1}{A_2}\right)$$

::: fig চিত্র: সরে যাওয়া তরলের আয়তন দুই পাশে সমান
<svg viewBox="0 0 530 226" width="490" class="anim">
<text x="110" y="24" class="bn b" text-anchor="middle">ছোট পিস্টন যত তরল সরায়</text>
<text x="385" y="24" class="bn b" text-anchor="middle">বড় পিস্টনের নিচে যত তরল ঢোকে</text>
<rect x="90" y="45" width="40" height="120" class="fillA sA s1"/>
<text x="110" y="186" class="lbl s1" text-anchor="middle">A₁</text>
<line x1="72" y1="46" x2="72" y2="164" class="arrow2 sC s1"/>
<text x="60" y="110" class="lbl tC s1" text-anchor="end">l₁</text>
<text x="220" y="112" class="num big b s2" text-anchor="middle">=</text>
<rect x="305" y="75" width="160" height="30" class="fillA sA s2"/>
<text x="385" y="126" class="lbl s2" text-anchor="middle">A₂</text>
<line x1="287" y1="76" x2="287" y2="104" class="arrow2 sC s2"/>
<text x="275" y="95" class="lbl tC s2" text-anchor="end">l₂</text>
<text x="110" y="212" class="bn s1" text-anchor="middle">সরু কিন্তু লম্বা</text>
<text x="385" y="152" class="bn s2" text-anchor="middle">চওড়া কিন্তু খাটো</text>
<rect x="255" y="175" width="260" height="40" rx="8" class="fillC sC s3"/>
<text x="385" y="200" class="bn tC s3" text-anchor="middle">আয়তন সমান: l₁A₁ = l₂A₂</text>
</svg>
:::

**ধাপ ৪: বড় পিস্টনে কাজ**
$$\begin{aligned}
W_2 &= F_2l_2\\
&= F_1\left(\frac{A_2}{A_1}\right)\times l_1\left(\frac{A_1}{A_2}\right)\\
&= F_1l_1\\
&= W_1
\end{aligned}$$

**উত্তর:** $W_2=W_1$, অর্থাৎ বড় পিস্টনের কাজ ছোট পিস্টনের কাজের সমান; শক্তি বাড়ে না। **(দেখানো হলো)**
:::
:::

::: compare ছোট পিস্টন বনাম বড় পিস্টন
| বিষয় | ছোট পিস্টন | বড় পিস্টন |
|---|---|---|
| ক্ষেত্রফল | কম ($A_1$) | বেশি ($A_2$) |
| তরলের সঞ্চালিত চাপ | $P$ | একই $P$ |
| বল | কম ($F_1$) | বেশি ($F_2$) |
| সরণ | বেশি ($l_1$) | কম ($l_2$) |
| সরে যাওয়া তরলের আয়তন | $l_1A_1$ | সমান, $l_2A_2$ |
| কাজ | $F_1l_1$ | সমান, $F_2l_2$ |
:::

::: example বাড়তি উদাহরণ ১: গাড়ি তোলার যন্ত্র
একটি যন্ত্রের ছোট পিস্টনের ক্ষেত্রফল $10\,\mathrm{cm^2}$ ও বড় পিস্টনের $500\,\mathrm{cm^2}$। ছোট পিস্টনে $200\,\mathrm{N}$ বল দিলে (ক) বড় পিস্টনে কত বল পাওয়া যাবে? (খ) ছোট পিস্টন $50\,\mathrm{cm}$ নামলে বড়টি কতটুকু উঠবে? (গ) দুই পিস্টনের কাজ তুলনা করো।

::: sol
**দেওয়া আছে:** $A_1=10\,\mathrm{cm^2}$, $A_2=500\,\mathrm{cm^2}$, $F_1=200\,\mathrm{N}$, $l_1=50\,\mathrm{cm}=0.5\,\mathrm{m}$

**নির্ণেয়:** $F_2$, $l_2$ এবং $W_1$, $W_2$

**সূত্র:** $F_2=F_1\left(\dfrac{A_2}{A_1}\right)$, $\;l_2=l_1\left(\dfrac{A_1}{A_2}\right)$, $\;W=Fl$

**(ক)**
$$F_2=200\,\mathrm{N}\times\frac{500}{10}=10{,}000\,\mathrm{N}$$

**(খ)**
$$l_2=0.5\,\mathrm{m}\times\frac{10}{500}=0.01\,\mathrm{m}=1\,\mathrm{cm}$$

**(গ)**
$$\begin{aligned}
W_1&=200\,\mathrm{N}\times0.5\,\mathrm{m}=100\,\mathrm{J}\\
W_2&=10{,}000\,\mathrm{N}\times0.01\,\mathrm{m}=100\,\mathrm{J}
\end{aligned}$$

**উত্তর:** (ক) $10{,}000\,\mathrm{N}$; (খ) $1\,\mathrm{cm}$; (গ) দুটি কাজই $100\,\mathrm{J}$, সমান।
:::
:::

::: example বাড়তি উদাহরণ ২: ব্যাস দেওয়া থাকলে
দুটি গোল পিস্টনের ব্যাস $2\,\mathrm{cm}$ ও $20\,\mathrm{cm}$। বড় পিস্টনে $12{,}000\,\mathrm{N}$ ওজনের গাড়ি তুলতে ছোট পিস্টনে কত বল লাগবে?

::: sol
**দেওয়া আছে:** $d_1=2\,\mathrm{cm}$, $d_2=20\,\mathrm{cm}$, $F_2=12{,}000\,\mathrm{N}$

**নির্ণেয়:** $F_1$

**সূত্র:** $F_2=F_1\left(\dfrac{A_2}{A_1}\right)$; গোল পিস্টনে $A=\dfrac{\pi d^2}{4}$, তাই $\dfrac{A_2}{A_1}=\left(\dfrac{d_2}{d_1}\right)^2$

$$\begin{aligned}
\frac{A_2}{A_1}&=\left(\frac{20}{2}\right)^2=100\\
F_1&=\frac{F_2}{100}=\frac{12{,}000\,\mathrm{N}}{100}=120\,\mathrm{N}
\end{aligned}$$

**উত্তর:** $120\,\mathrm{N}$।
:::
:::

::: tip ব্যাস না ক্ষেত্রফল, আগে দেখে নাও
প্রশ্নে ব্যাস বা ব্যাসার্ধ দেওয়া থাকলে অনুপাতটির **বর্গ** করতে হবে। ব্যাস $10$ গুণ মানে বল $100$ গুণ, $10$ গুণ নয়।
:::
