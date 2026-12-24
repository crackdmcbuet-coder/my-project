### গতির সমীকরণ: কোন প্রতীক কী বোঝায়

সরলরেখায় সমত্বরণে চলা বস্তুর গতির পুরো গল্প মাত্র পাঁচটি রাশি দিয়ে বলা যায়।

::: cards গতির পাঁচ রাশি
- **$u$ : আদি বেগ**
  হিসাবের সময়টুকুর শুরুতে বেগ। “স্থির অবস্থা থেকে” মানে $u=0$।
- **$v$ : শেষ বেগ**
  ঐ সময়টুকুর শেষে বেগ। “থেমে গেল” মানে $v=0$।
- **$a$ : ত্বরণ**
  বেগ বদলের হার। সামনে চলা বস্তুর মন্দন হলে ঋণাত্মক।
- **$t$ : সময়**
  যতটুকু সময় ধরে হিসাব করছি।
- **$s$ : অতিক্রান্ত দূরত্ব**
  ঐ সময়ে বস্তুকণা যতটা পথ গেছে।
:::

গতি একটিই সরলরেখা বরাবর, তাই দিক মাত্র দুটি: সামনে অথবা পেছনে। এই দুই দিক বোঝাতে আলাদা ভেক্টর লাগে না, $+$ ও $-$ চিহ্নই যথেষ্ট। **সময় $t$ কখনো ঋণাত্মক নয়**, বাকি চারটি রাশি ধনাত্মক বা ঋণাত্মক হতে পারে।

::: fig চিত্র: $u=+6\,\mathrm{m/s}$, $a=-2\,\mathrm{m/s^2}$: বল এগিয়ে থামে, তারপর ফিরে আসে
<svg viewBox="0 0 560 220" width="500" class="anim">
<line x1="30" y1="150" x2="530" y2="150" class="axis arrow"/>
<line x1="60" y1="146" x2="60" y2="154" class=""/>
<line x1="104" y1="146" x2="104" y2="154" class=""/>
<line x1="148" y1="146" x2="148" y2="154" class=""/>
<line x1="192" y1="146" x2="192" y2="154" class=""/>
<line x1="236" y1="146" x2="236" y2="154" class=""/>
<line x1="280" y1="146" x2="280" y2="154" class=""/>
<line x1="324" y1="146" x2="324" y2="154" class=""/>
<line x1="368" y1="146" x2="368" y2="154" class=""/>
<line x1="412" y1="146" x2="412" y2="154" class=""/>
<line x1="456" y1="146" x2="456" y2="154" class=""/>
<line x1="500" y1="146" x2="500" y2="154" class=""/>
<text x="60" y="172" class="num small" text-anchor="middle">0</text>
<text x="104" y="172" class="num small" text-anchor="middle">1</text>
<text x="148" y="172" class="num small" text-anchor="middle">2</text>
<text x="192" y="172" class="num small" text-anchor="middle">3</text>
<text x="236" y="172" class="num small" text-anchor="middle">4</text>
<text x="280" y="172" class="num small" text-anchor="middle">5</text>
<text x="324" y="172" class="num small" text-anchor="middle">6</text>
<text x="368" y="172" class="num small" text-anchor="middle">7</text>
<text x="412" y="172" class="num small" text-anchor="middle">8</text>
<text x="456" y="172" class="num small" text-anchor="middle">9</text>
<text x="500" y="172" class="num small" text-anchor="middle">10</text>
<text x="500" y="194" class="bn small" text-anchor="end">অবস্থান (m), ডান দিক ধনাত্মক</text>
<circle cx="60" cy="138" r="9" class="fillBlue s1"/>
<line x1="60" y1="118" x2="132" y2="118" class="arrow hl thick s1"/>
<text x="60" y="104" class="num small s1" text-anchor="start">t = 0, u = +6</text>
<line x1="74" y1="138" x2="442" y2="138" class="arrow dash sA s2"/>
<circle cx="456" cy="138" r="9" class="fillGold s2"/>
<text x="456" y="104" class="num small s2" text-anchor="middle">t = 3 s, v = 0</text>
<line x1="456" y1="64" x2="293" y2="64" class="arrow dash sR s3"/>
<line x1="456" y1="88" x2="456" y2="64" class="dash sR s3"/>
<circle cx="280" cy="64" r="9" class="fillRed s3"/>
<line x1="280" y1="42" x2="232" y2="42" class="arrow hl thick s3"/>
<line x1="280" y1="74" x2="280" y2="146" class="dash thin s3"/>
<text x="286" y="34" class="num small s3" text-anchor="start">t = 5 s, v = −4, s = +5 m</text>
<line x1="520" y1="20" x2="480" y2="20" class="arrow sD s4"/>
<text x="474" y="25" class="num small tD s4" text-anchor="end">a = −2</text>
</svg>
:::

ধরো, বলটি একটি ঢালু পথে উপরের দিকে গড়িয়ে দেওয়া হয়েছে (ছবিতে পথটি সমতল করে আঁকা, উপরের দিক = ডান দিক)। বেগ কমতে কমতে $3\,\mathrm{s}$-এ শূন্য হলো, তারপর বলটি উল্টো দিকে ফিরল। তাই $5\,\mathrm{s}$ পরে বেগ $-4\,\mathrm{m/s}$; বিয়োগ চিহ্ন বলছে, বলটি এখন পেছন দিকে যাচ্ছে।

খেয়াল করো, পুরো সময় $a=-2\,\mathrm{m/s^2}$ একই আছে। যাওয়ার সময় বেগ ধনাত্মক, তাই ঋণাত্মক $a$ বেগের মান কমিয়েছে (মন্দন)। ফেরার সময় বেগও ঋণাত্মক, অর্থাৎ $a$ আর বেগ একই দিকে; তাই তখন বেগের মান বাড়ছে।

::: warn দিক উল্টে গেলে $s$
বস্তু সব সময় একই দিকে চললে $s$-ই অতিক্রান্ত দূরত্ব। কিন্তু মাঝপথে ফিরে এলে সমীকরণের $s$ বোঝায় শুরুর জায়গা থেকে শেষ অবস্থানের ব্যবধান। উপরের বলটি মোট $9+4=13\,\mathrm{m}$ পথ গেছে, অথচ $s=5\,\mathrm{m}$।
:::

### দূরত্ব বের করা: ত্বরণ না থাকলে ও থাকলে

**ত্বরণ না থাকলে** ($a=0$) বেগ বদলায় না, তাই $v=u$ এবং

$$s=vt$$

**ত্বরণ থাকলে** $s=vt$ লেখা যায় না, কারণ কোন মুহূর্তের $v$ বসাবে? বেগ তো প্রতি মুহূর্তে নতুন। একই মাপের সময়-টুকরোতেও দূরত্ব সমান হয় না।

::: fig চিত্র: স্থির থেকে $2\,\mathrm{m/s^2}$ সমত্বরণে চলা বস্তুর অবস্থান, প্রতি সেকেন্ডে একবার
<svg viewBox="0 0 560 178" width="500" class="anim">
<line x1="20" y1="100" x2="545" y2="100" class="thick"/>
<circle cx="45" cy="90" r="9" class="fillGold s1"/>
<text x="45" y="122" class="num small s1" text-anchor="middle">0 s</text>
<circle cx="73" cy="90" r="9" class="fillGold s2"/>
<text x="73" y="122" class="num small s2" text-anchor="middle">1 s</text>
<line x1="45" y1="146" x2="73" y2="146" class="arrow2 sB s2"/>
<text x="59.0" y="166" class="num small tB s2" text-anchor="middle">1 m</text>
<circle cx="157" cy="90" r="9" class="fillGold s3"/>
<text x="157" y="122" class="num small s3" text-anchor="middle">2 s</text>
<line x1="73" y1="146" x2="157" y2="146" class="arrow2 sB s3"/>
<text x="115.0" y="166" class="num small tB s3" text-anchor="middle">3 m</text>
<circle cx="297" cy="90" r="9" class="fillGold s4"/>
<text x="297" y="122" class="num small s4" text-anchor="middle">3 s</text>
<line x1="157" y1="146" x2="297" y2="146" class="arrow2 sB s4"/>
<text x="227.0" y="166" class="num small tB s4" text-anchor="middle">5 m</text>
<circle cx="493" cy="90" r="9" class="fillGold s5"/>
<text x="493" y="122" class="num small s5" text-anchor="middle">4 s</text>
<line x1="297" y1="146" x2="493" y2="146" class="arrow2 sB s5"/>
<text x="395.0" y="166" class="num small tB s5" text-anchor="middle">7 m</text>
<text x="290" y="40" class="bn" text-anchor="middle">প্রতি ধাপে সময় সমান (1 s), কিন্তু দূরত্ব ক্রমেই বেশি</text>
</svg>
:::

মোট দূরত্ব পেতে হলে সময়কে অসংখ্য অতি ক্ষুদ্র ভাগে ভেঙে প্রতিটির দূরত্ব যোগ করতে হয়। এই ধরনের যোগের জন্য গণিতের যে শাখা, তার নাম **ক্যালকুলাস (calculus)**। তবে ত্বরণ সুষম হলে ক্যালকুলাস ছাড়াই কাজ চলে; লাগে কেবল **গড় বেগ**।

### প্রতিপাদন: $s=ut+\frac12at^2$

::: concept গড় দিয়ে কাজ সারা
পরীক্ষায় তোমার নম্বর যদি সমান ধাপে বাড়ে, যেমন $60, 70, 80$, তবে গড় হলো মাঝেরটি, $70$। প্রথম ও শেষটির গড়ও $70$। সমত্বরণে বেগও সমান ধাপে বাড়ে। তাই গড় বেগ ঠিক মাঝামাঝি সময়ের বেগের সমান, আর তা শুরু ও শেষের বেগের গড়।
:::

::: fig চিত্র: মাঝামাঝি সময়ের বেগই গড় বেগ $V$ (পাঠ্যবইয়ের চিত্র ২.০৮ অবলম্বনে)
<svg viewBox="0 0 525 282" width="460" class="anim">
<line x1="70" y1="250" x2="485" y2="250" class="axis arrow"/>
<line x1="70" y1="250" x2="70" y2="25" class="axis arrow"/>
<text x="40" y="32" class="bn" text-anchor="middle">বেগ</text>
<text x="470" y="274" class="bn" text-anchor="middle">সময়</text>
<line x1="90" y1="217" x2="425" y2="65" pathLength="1" class="draw thick sC s1"/>
<line x1="150" y1="250" x2="150" y2="190" class="dash sA s2"/>
<line x1="150" y1="190" x2="70" y2="190" class="dash sA s2"/>
<circle cx="150" cy="190" r="4" class="dot s2"/>
<text x="150" y="268" class="num s2" text-anchor="middle">0</text>
<text x="56" y="195" class="lbl tA s2" text-anchor="middle">u</text>
<line x1="370" y1="250" x2="370" y2="90" class="dash sD s3"/>
<line x1="370" y1="90" x2="70" y2="90" class="dash sD s3"/>
<circle cx="370" cy="90" r="4" class="dot s3"/>
<text x="370" y="268" class="num s3" text-anchor="middle">t</text>
<text x="56" y="95" class="lbl tD s3" text-anchor="middle">v</text>
<line x1="260" y1="250" x2="260" y2="140" class="dash sB s4"/>
<line x1="260" y1="140" x2="70" y2="140" class="dash sB s4"/>
<circle cx="260" cy="140" r="4" class="dot s4"/>
<text x="260" y="268" class="num s4" text-anchor="middle">t/2</text>
<text x="56" y="145" class="lbl tB s4" text-anchor="middle">V</text>
<line x1="110" y1="188" x2="110" y2="142" class="arrow2 thin s5"/>
<line x1="110" y1="138" x2="110" y2="92" class="arrow2 thin s5"/>
<text x="118" y="170" class="bn small s5" text-anchor="start">সমান</text>
<text x="118" y="120" class="bn small s5" text-anchor="start">সমান</text>
<rect x="385" y="170" width="125" height="44" rx="8" class="fillY sB s6"/>
<text x="447" y="198" class="num b s6" text-anchor="middle">V = (u + v)/2</text>
</svg>
:::

(পাঠ্যবইয়ের ছবিতে সময় অক্ষের শেষ দাগটিতে “1” ছাপা আছে; ওটি আসলে $t$।)

**ধাপ ১: গড় বেগ $V$।**

$$\begin{aligned}
V&=\frac{u+v}{2}\\
&=\frac{u+(u+at)}{2}\qquad [\because v=u+at]\\
&=\frac{2u+at}{2}\\
&=u+\frac12at
\end{aligned}$$

**ধাপ ২: দূরত্ব = গড় বেগ × সময়।**

$$\begin{aligned}
s&=Vt\\
&=\left(u+\frac12at\right)t\\
&=ut+\frac12at^2
\end{aligned}$$

::: formula গতির দূরত্বের সমীকরণ
$$s=ut+\frac12at^2\qquad\text{এবং}\qquad s=\frac{u+v}{2}\,t$$

- $ut$: ত্বরণ না থাকলে যতটা যেত
- $\frac12at^2$: ত্বরণের জন্য বাড়তি যতটা গেল
- স্থির থেকে শুরু করলে ($u=0$): $s=\frac12at^2$
:::

::: warn তিনটি প্রচলিত ভুল
- বর্গ শুধু $t$-এর: $\frac12at^2$, কখনো $\frac12(at)^2$ নয়।
- $s=\dfrac{u+v}{2}\,t$ শুধু সমত্বরণে খাটে।
- $V$ (গড় বেগ) আর $v$ (শেষ বেগ) আলাদা রাশি।
:::

### প্রতিপাদন: $v^2=u^2+2as$

আগের সমীকরণগুলোর সবকটিতে সময় $t$ আছে। কখনো কখনো সময় জানা থাকে না, চাওয়াও হয় না। তখন $t$ ছাড়া একটি সমীকরণ দরকার।

$$\begin{aligned}
v&=u+at\\
v^2&=(u+at)^2 && [\text{উভয় পক্ষ বর্গ করে}]\\
&=u^2+2uat+a^2t^2\\
&=u^2+2a\left(ut+\frac12at^2\right) && [2a \text{ সাধারণ নিয়ে}]\\
&=u^2+2as && \left[\because s=ut+\tfrac12at^2\right]
\end{aligned}$$

::: formula সময়বিহীন সমীকরণ
$$v^2=u^2+2as$$
স্থির থেকে শুরু করলে $v^2=2as$; থেমে গেলে $0=u^2+2as$।
:::

দেখতে সাদামাটা হলেও এই সমীকরণের ভেতরে পদার্থবিজ্ঞানের একটি চমৎকার কথা লুকিয়ে আছে; চতুর্থ অধ্যায়ে তার দেখা পাবে।

::: fig চিত্র: একটি সংজ্ঞা থেকে কীভাবে সব সমীকরণ আসে
<svg viewBox="0 0 580 250" width="520" class="anim">
<rect x="10" y="15" width="150" height="54" rx="8" class="fillGray s1"/><text x="85.0" y="38" class="num b s1" text-anchor="middle">a = (v − u)/t</text><text x="85.0" y="58" class="bn small s1" text-anchor="middle">ত্বরণের সংজ্ঞা</text>
<line x1="162" y1="42" x2="208" y2="42" class="arrow s2"/>
<rect x="212" y="15" width="150" height="54" rx="8" class="fillA sA s2"/><text x="287.0" y="38" class="num b s2" text-anchor="middle">v = u + at</text><text x="287.0" y="58" class="bn small s2" text-anchor="middle">প্রথম সমীকরণ</text>
<rect x="10" y="105" width="150" height="54" rx="8" class="fillGray s3"/><text x="85.0" y="128" class="num b s3" text-anchor="middle">V = (u + v)/2</text><text x="85.0" y="148" class="bn small s3" text-anchor="middle">গড় বেগ</text>
<line x1="162" y1="132" x2="208" y2="132" class="arrow s4"/>
<rect x="212" y="105" width="150" height="54" rx="8" class="fillC sC s4"/><text x="287.0" y="128" class="num b s4" text-anchor="middle">s = ut + ½at²</text><text x="287.0" y="148" class="bn small s4" text-anchor="middle">s = Vt থেকে</text>
<line x1="287" y1="71" x2="287" y2="102" class="arrow s4"/>
<rect x="418" y="60" width="150" height="54" rx="8" class="fillB sB s5"/><text x="493.0" y="83" class="num b s5" text-anchor="middle">v² = u² + 2as</text><text x="493.0" y="103" class="bn small s5" text-anchor="middle">t সরিয়ে দিলে</text>
<line x1="364" y1="42" x2="414" y2="74" class="arrow s5"/>
<line x1="364" y1="132" x2="414" y2="100" class="arrow s5"/>
<rect x="212" y="190" width="150" height="54" rx="8" class="fillD sD s6"/><text x="287.0" y="213" class="num b s6" text-anchor="middle">s = vt</text><text x="287.0" y="233" class="bn small s6" text-anchor="middle">a = 0 হলে</text>
<line x1="287" y1="161" x2="287" y2="187" class="arrow s6"/>
</svg>
:::

### কোন সমীকরণ কখন

পাঁচটি রাশির মধ্যে যেকোনো তিনটি জানলে বাকি দুটি বের করা যায়। নিচের প্রথম চারটি সমীকরণের প্রতিটিতে চারটি করে রাশি আছে, একটি নেই। **যে রাশিটি দেওয়াও নেই, চাওয়াও হয়নি, সেটি যে সমীকরণে নেই সেটিই বেছে নাও।**

| সমীকরণ | কোনটি নেই | কখন ব্যবহার করবে |
|:---:|:---:|:---|
| $v=u+at$ | $s$ | দূরত্বের কথা নেই |
| $s=ut+\frac12at^2$ | $v$ | শেষ বেগের কথা নেই |
| $v^2=u^2+2as$ | $t$ | সময়ের কথা নেই |
| $s=\dfrac{u+v}{2}\,t$ | $a$ | ত্বরণের কথা নেই |
| $s=vt$ | — | সমবেগ, $a=0$ |

::: steps গতির অঙ্ক কষার নিয়ম
1. **তালিকা করো:** $u, v, a, t, s$-এর কোনগুলো দেওয়া আছে, কোনটি চাওয়া হয়েছে লেখো।
2. **লুকানো তথ্য খোঁজো:** “স্থির থেকে” হলে $u=0$, “থেমে গেল” হলে $v=0$, “সমবেগ” হলে $a=0$।
3. **একক মেলাও:** দূরত্ব $\mathrm{m}$, সময় $\mathrm{s}$, বেগ $\mathrm{m/s}$-এ নাও।
4. **সমীকরণ বাছো:** যে রাশির উল্লেখ নেই, সেটি যে সমীকরণে নেই সেটি নাও।
5. **মান বসাও ও যাচাই করো:** চিহ্ন ও একক ঠিক আছে কি না দেখো।
:::

::: tip দ্রুত একক বদল
$\mathrm{km/hour}$ থেকে $\mathrm{m/s}$: $\dfrac{1000}{3600}=\dfrac{5}{18}$ দিয়ে গুণ করো। যেমন $36\,\mathrm{km/hour}=36\times\dfrac{5}{18}=10\,\mathrm{m/s}$।
:::

