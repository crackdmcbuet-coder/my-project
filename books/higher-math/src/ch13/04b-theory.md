::: example বাড়তি উদাহরণ: ষড়ভুজাকার ভূমি
$4$ সেমি বাহুবিশিষ্ট সুষম ষড়ভুজের উপর অবস্থিত একটি সুষম পিরামিডের উচ্চতা $6$ সেমি। এর সমগ্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
সুষম ষড়ভুজের কেন্দ্র থেকে কৌণিক বিন্দুগুলো যোগ করলে $4$ সেমি বাহুর $6$ টি সমবাহু ত্রিভুজ হয়। সমবাহু ত্রিভুজের উচ্চতাই $OM=r$।

::: fig চিত্র: কেন্দ্র $O$ থেকে ভূমিকে ছয়টি সমবাহু ত্রিভুজে ভাগ করা যায়
<svg viewBox="0 54 300 188" width="290" class="anim">
<polygon points="225.3,180.7 178.5,156.3 103.2,160.6 74.7,189.3 121.5,213.7 196.8,209.4" class="fillC thin s1" style="stroke:none"/>
<line x1="225.3" y1="180.7" x2="178.5" y2="156.3" class="dash thin s1"/>
<line x1="178.5" y1="156.3" x2="103.2" y2="160.6" class="dash thin s1"/>
<line x1="103.2" y1="160.6" x2="74.7" y2="189.3" class="dash thin s1"/>
<line x1="74.7" y1="189.3" x2="121.5" y2="213.7" pathLength="1" class="draw s1"/>
<line x1="121.5" y1="213.7" x2="196.8" y2="209.4" pathLength="1" class="draw s1"/>
<line x1="225.3" y1="180.7" x2="196.8" y2="209.4" pathLength="1" class="draw s1"/>
<line x1="178.5" y1="156.3" x2="150" y2="80.9" class="dash thin s2"/>
<line x1="225.3" y1="180.7" x2="150" y2="80.9" pathLength="1" class="draw s2"/>
<line x1="103.2" y1="160.6" x2="150" y2="80.9" class="dash thin s2"/>
<line x1="74.7" y1="189.3" x2="150" y2="80.9" pathLength="1" class="draw s2"/>
<line x1="121.5" y1="213.7" x2="150" y2="80.9" pathLength="1" class="draw s2"/>
<line x1="196.8" y1="209.4" x2="150" y2="80.9" pathLength="1" class="draw s2"/>
<line x1="150" y1="185" x2="121.5" y2="213.7" class="dash thin s3"/>
<line x1="150" y1="185" x2="196.8" y2="209.4" class="dash thin s3"/>
<line x1="150" y1="80.9" x2="150" y2="185" class="dash aux s4"/>
<line x1="150" y1="185" x2="159.2" y2="211.5" class="aux s4"/>
<line x1="150" y1="80.9" x2="159.2" y2="211.5" pathLength="1" class="hl draw s5"/>
<circle cx="150" cy="185" r="2.5" class="dot s3"/>
<text x="150" y="71.9" class="lbl s2" text-anchor="middle">P</text>
<text x="138" y="190" class="lbl s3" text-anchor="middle">O</text>
<text x="157.2" y="229.5" class="lbl s4" text-anchor="middle">M</text>
<text x="146" y="172" class="num tA s4" text-anchor="end">6</text>
<text x="221" y="207" class="num s1" text-anchor="middle">4</text>
</svg>
:::

$$r=OM=\frac{\sqrt3}{2}\times4=2\sqrt3 \text{ সেমি}$$

$$\begin{aligned}
l &= \sqrt{h^2+r^2}=\sqrt{6^2+(2\sqrt3)^2} \\
&= \sqrt{36+12}=\sqrt{48}=4\sqrt3 \text{ সেমি}
\end{aligned}$$

$$\text{ভূমির ক্ষেত্রফল}=6\times\frac{\sqrt3}{4}\times4^2=24\sqrt3 \text{ বর্গ সেমি}$$

$$\begin{aligned}
\text{সমগ্রতল} &= 24\sqrt3+\frac12\times(6\times4)\times4\sqrt3 \\
&= 24\sqrt3+48\sqrt3 \\
&= 72\sqrt3\approx124.71 \text{ বর্গ সেমি}
\end{aligned}$$

$$\begin{aligned}
\text{আয়তন} &= \frac13\times24\sqrt3\times6 \\
&= 48\sqrt3\approx83.14 \text{ ঘন সেমি}
\end{aligned}$$

**উত্তর:** সমগ্রতল $72\sqrt3\approx124.71$ বর্গ সেমি, আয়তন $48\sqrt3\approx83.14$ ঘন সেমি।
:::
:::

::: example বাড়তি উদাহরণ: ভূমি বর্গ নয়, আয়ত
একটি পিরামিডের ভূমি $18$ সেমি $\times$ $10$ সেমি আয়তক্ষেত্র। শীর্ষ $P$ আয়তের কর্ণদ্বয়ের ছেদবিন্দু $O$-এর ঠিক উপরে, উচ্চতা $12$ সেমি। সমগ্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
ভূমি আয়ত, তাই চারটি পার্শ্বতল সর্বসম নয়; বিপরীত পার্শ্বতল দুটি করে সর্বসম। দুই জোড়ার হেলানো উচ্চতা আলাদা করে বের করতে হবে।

::: fig চিত্র: আয়তাকার ভূমিতে দুই রকম হেলানো উচ্চতা $PM$ ও $PN$
<svg viewBox="0 53 340 208" width="330" class="anim">
<polygon points="63.9,186.7 208.6,236.1 276.1,203.3 131.4,153.9" class="fillA thin s1" style="stroke:none"/>
<line x1="63.9" y1="186.7" x2="208.6" y2="236.1" pathLength="1" class="draw s1"/>
<line x1="208.6" y1="236.1" x2="276.1" y2="203.3" pathLength="1" class="draw s1"/>
<line x1="276.1" y1="203.3" x2="131.4" y2="153.9" class="dash thin s1"/>
<line x1="63.9" y1="186.7" x2="131.4" y2="153.9" class="dash thin s1"/>
<line x1="208.6" y1="236.1" x2="170" y2="79.9" pathLength="1" class="draw s2"/>
<line x1="63.9" y1="186.7" x2="170" y2="79.9" pathLength="1" class="draw s2"/>
<line x1="276.1" y1="203.3" x2="170" y2="79.9" pathLength="1" class="draw s2"/>
<line x1="131.4" y1="153.9" x2="170" y2="79.9" class="dash thin s2"/>
<line x1="170" y1="79.9" x2="170" y2="195" class="dash aux s3"/>
<line x1="170" y1="195" x2="136.3" y2="211.4" class="dash aux s4"/>
<line x1="170" y1="195" x2="242.4" y2="219.7" class="dash aux s5"/>
<line x1="170" y1="79.9" x2="136.3" y2="211.4" pathLength="1" class="hl draw s4"/>
<line x1="170" y1="79.9" x2="242.4" y2="219.7" pathLength="1" class="hl draw s5"/>
<circle cx="170" cy="195" r="2.5" class="dot s3"/>
<text x="170" y="70.9" class="lbl s2" text-anchor="middle">P</text>
<text x="159" y="192" class="lbl s3" text-anchor="middle">O</text>
<text x="132.3" y="229.4" class="lbl s4" text-anchor="middle">M</text>
<text x="255.4" y="227.7" class="lbl s5" text-anchor="middle">N</text>
<text x="175" y="192" class="num tA s3" text-anchor="start">12</text>
<text x="128" y="190" class="num tB s4" text-anchor="middle">13</text>
<text x="230.7" y="172.4" class="num tB s5" text-anchor="middle">15</text>
<text x="94.1" y="219" class="num s1" text-anchor="middle">18</text>
<text x="234.1" y="242.5" class="num s1" text-anchor="middle">10</text>
</svg>
:::

- $18$ সেমি বাহুটি $O$ থেকে $10\div2=5$ সেমি দূরে, তাই $PM=\sqrt{12^2+5^2}=13$ সেমি।
- $10$ সেমি বাহুটি $O$ থেকে $18\div2=9$ সেমি দূরে, তাই $PN=\sqrt{12^2+9^2}=\sqrt{225}=15$ সেমি।

$$\begin{aligned}
\text{পার্শ্বতলগুলো} &= 2\times\frac12\times18\times13+2\times\frac12\times10\times15 \\
&= 234+150=384 \text{ বর্গ সেমি}
\end{aligned}$$

$$\text{সমগ্রতল}=18\times10+384=564 \text{ বর্গ সেমি}$$

$$\text{আয়তন}=\frac13\times180\times12=720 \text{ ঘন সেমি}$$

**উত্তর:** সমগ্রতল $564$ বর্গ সেমি, আয়তন $720$ ঘন সেমি।
:::
:::

::: warn $\frac12\times$ পরিসীমা $\times l$ সব জায়গায় চলে না
এই সংক্ষিপ্ত সূত্রে সব পার্শ্বতলের হেলানো উচ্চতা $l$ সমান হতে হবে — সুষম পিরামিডে যেমন হয়। তা না হলে উপরের উদাহরণের মতো প্রতিটি ত্রিভুজের ক্ষেত্রফল আলাদা করে যোগ করো। আয়তনের সূত্রে এমন কোনো শর্ত নেই।
:::

### সুষম চতুস্তলক (Regular tetrahedron)

::: concept চারটি সমান ত্রিভুজের পিরামিড
চারটি একই মাপের সমবাহু ত্রিভুজ জোড়া দিলে সবচেয়ে কম তলের যে ঘনবস্তু হয়, সেটিই সুষম চতুস্তলক। যেকোনো তলের উপর বসালে একই রকম দেখায়, কারণ চারটি তলই সর্বসম।
:::

::: formula সুষম চতুস্তলক
**চারটি সমবাহু ত্রিভুজ** দ্বারা বেষ্টিত ঘনবস্তুকে **সুষম চতুস্তলক** বলে। এটি ত্রিভুজাকার ভূমির একটি পিরামিড।

- ধার: ভূমিতে $3$ টি + শীর্ষ থেকে $3$ টি $=6$ টি, সবগুলো সমান (এখানে ভূমির বাহুগুলোকেও ধার হিসেবে গোনা হয়)।
- কৌণিক বিন্দু: $4$ টি; তল: $4$ টি।
- শীর্ষ থেকে ভূমির উপর অঙ্কিত লম্ব ভূমির **ভরকেন্দ্রে** পড়ে।
:::

::: fig চিত্র: সুষম চতুস্তলক $ABCD$; লম্ব $AG$ ভূমির মধ্যমাগুলোর ছেদবিন্দু $G$-তে পড়েছে
<svg viewBox="0 32 300 222" width="238" class="anim">
<polygon points="126.3,223.7 244.3,174 79.4,157.3" class="fillA thin s1" style="stroke:none"/>
<line x1="126.3" y1="223.7" x2="244.3" y2="174" pathLength="1" class="draw s1"/>
<line x1="244.3" y1="174" x2="79.4" y2="157.3" class="dash thin s1"/>
<line x1="126.3" y1="223.7" x2="79.4" y2="157.3" pathLength="1" class="draw s1"/>
<line x1="244.3" y1="174" x2="150" y2="58.2" pathLength="1" class="draw s2"/>
<line x1="126.3" y1="223.7" x2="150" y2="58.2" pathLength="1" class="draw s2"/>
<line x1="79.4" y1="157.3" x2="150" y2="58.2" pathLength="1" class="draw s2"/>
<line x1="126.3" y1="223.7" x2="161.9" y2="165.6" class="dash thin s3"/>
<line x1="244.3" y1="174" x2="102.8" y2="190.5" class="dash thin s3"/>
<line x1="79.4" y1="157.3" x2="185.3" y2="198.9" class="dash thin s3"/>
<line x1="150" y1="58.2" x2="150" y2="185" pathLength="1" class="aux draw s4"/>
<path d="M150 176 L158.9 175 L158.9 184" class="thin s4"/>
<circle cx="150" cy="185" r="2.5" class="dot s3"/>
<text x="150" y="49.2" class="lbl s2" text-anchor="middle">A</text>
<text x="126.3" y="241.7" class="lbl s1" text-anchor="middle">B</text>
<text x="257.3" y="178" class="lbl s1" text-anchor="middle">C</text>
<text x="66.4" y="161.3" class="lbl s1" text-anchor="middle">D</text>
<text x="158" y="205" class="lbl s3" text-anchor="middle">G</text>
<text x="157" y="130" class="lbl tA s4" text-anchor="start">h</text>
</svg>
:::

**লম্ব কেন ভরকেন্দ্রেই পড়ে**

**বিশেষ নির্বচন:** $ABCD$ একটি সুষম চতুস্তলক এবং $AG$ রেখা $BCD$ তলের উপর লম্ব। প্রমাণ করতে হবে, $G$ হলো $\triangle BCD$-এর ভরকেন্দ্র।

**অঙ্কন:** $G,B$; $G,C$ এবং $G,D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AG\perp GB$, $AG\perp GC$, $AG\perp GD$ | $AG$ ভূমিতলের উপর লম্ব, তাই ঐ তলে $G$ দিয়ে যাওয়া সব রেখার উপর লম্ব |
| ২. সমকোণী $\triangle AGB$, $\triangle AGC$, $\triangle AGD$-এ অতিভুজ $AB=AC=AD$ | সুষম চতুস্তলকের সব ধার সমান |
| ৩. $AG$ তিনটি ত্রিভুজেরই সাধারণ বাহু | — |
| ৪. $\triangle AGB\cong\triangle AGC\cong\triangle AGD$ | সমকোণী ত্রিভুজের অতিভুজ-বাহু সর্বসমতা |
| ৫. $GB=GC=GD$, অর্থাৎ $G$ হলো $\triangle BCD$-এর পরিকেন্দ্র | অনুরূপ বাহু সমান |
| ৬. $G$ হলো $\triangle BCD$-এর ভরকেন্দ্র | সমবাহু ত্রিভুজের পরিকেন্দ্র ও ভরকেন্দ্র একই বিন্দু **(প্রমাণিত)** |

এই ফল ব্যবহার করলে ধার $a$ জানলেই সুষম চতুস্তলকের সব মাপ পাওয়া যায়। ভূমির মধ্যমা $\dfrac{\sqrt3}{2}a$, আর ভরকেন্দ্র মধ্যমাকে $2:1$ অনুপাতে ভাগ করে:

$$GB=\frac23\times\frac{\sqrt3}{2}a=\frac{a}{\sqrt3}$$

$$\begin{aligned}
h^2 &= AB^2-GB^2 = a^2-\frac{a^2}{3}=\frac{2a^2}{3} \\
\therefore\ h &= \sqrt{\frac23}\,a
\end{aligned}$$

$$\text{সমগ্রতল}=4\times\frac{\sqrt3}{4}a^2=\sqrt3\,a^2$$

$$\text{আয়তন}=\frac13\times\frac{\sqrt3}{4}a^2\times\sqrt{\frac23}\,a=\frac{\sqrt2}{12}a^3=\frac{a^3}{6\sqrt2}$$

::: example বাড়তি উদাহরণ: সুষম চতুস্তলক
একটি সুষম চতুস্তলকের প্রতিটি ধার $6$ সেমি। এর উচ্চতা, সমগ্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
$$\begin{aligned}
\text{ভূমির কৌণিক বিন্দু থেকে ভরকেন্দ্রের দূরত্ব} &= \frac{6}{\sqrt3}=2\sqrt3 \text{ সেমি} \\
\text{উচ্চতা } h &= \sqrt{6^2-(2\sqrt3)^2}=\sqrt{36-12} \\
&= \sqrt{24}=2\sqrt6\approx4.90 \text{ সেমি}
\end{aligned}$$

প্রতিটি তলের ক্ষেত্রফল $=\dfrac{\sqrt3}{4}\times6^2=9\sqrt3$ বর্গ সেমি।

$$\text{সমগ্রতল}=4\times9\sqrt3=36\sqrt3\approx62.35 \text{ বর্গ সেমি}$$

$$\begin{aligned}
\text{আয়তন} &= \frac13\times9\sqrt3\times2\sqrt6=6\sqrt{18} \\
&= 18\sqrt2\approx25.46 \text{ ঘন সেমি}
\end{aligned}$$

যাচাই: $\dfrac{a^3}{6\sqrt2}=\dfrac{216}{6\sqrt2}=\dfrac{36}{\sqrt2}=18\sqrt2$।

**উত্তর:** উচ্চতা $2\sqrt6\approx4.90$ সেমি, সমগ্রতল $36\sqrt3\approx62.35$ বর্গ সেমি, আয়তন $18\sqrt2\approx25.46$ ঘন সেমি।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৯৬)
(ক) একটি করে সুষম ও একটি করে বিষম (১) প্রিজম ও (২) পিরামিড আঁকো।

(খ) যেক্ষেত্রে সম্ভব, আঁকা ঘনবস্তুটির সমগ্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
**(ক)** ভূমি সুষম বহুভুজ হলে প্রিজম সুষম, না হলে বিষম। পিরামিড সুষম হতে হলে ভূমি সুষম এবং পার্শ্বতলগুলো সর্বসম — দুটিই লাগবে। মাপগুলো নমুনা হিসেবে নেওয়া (সেমি এককে); তুমি নিজের পছন্দমতো মাপ নিতে পারো।

::: fig চিত্র: বাঁয়ে সমবাহু ত্রিভুজাকার ভূমির খাড়া প্রিজম, ডানে সমকোণী ট্রাপিজিয়াম ভূমির খাড়া প্রিজম
<svg viewBox="0 42 440 222" width="430" class="anim">
<polygon points="98.2,216.1 144.1,202.9 87.7,195.9" class="fillA thin s1" style="stroke:none"/>
<line x1="98.2" y1="216.1" x2="144.1" y2="202.9" pathLength="1" class="draw s1"/>
<line x1="144.1" y1="202.9" x2="87.7" y2="195.9" class="dash thin s1"/>
<line x1="98.2" y1="216.1" x2="87.7" y2="195.9" pathLength="1" class="draw s1"/>
<line x1="98.2" y1="75.2" x2="144.1" y2="62" pathLength="1" class="draw s3"/>
<line x1="144.1" y1="62" x2="87.7" y2="55" pathLength="1" class="draw s3"/>
<line x1="98.2" y1="75.2" x2="87.7" y2="55" pathLength="1" class="draw s3"/>
<line x1="144.1" y1="202.9" x2="144.1" y2="62" pathLength="1" class="draw s2"/>
<line x1="98.2" y1="216.1" x2="98.2" y2="75.2" pathLength="1" class="draw s2"/>
<line x1="87.7" y1="195.9" x2="87.7" y2="55" pathLength="1" class="draw s2"/>
<text x="129.1" y="223.5" class="num s1" text-anchor="middle">4</text>
<text x="84.9" y="220" class="num s1" text-anchor="middle">4</text>
<text x="152.1" y="132.9" class="num s2" text-anchor="start">10</text>
<text x="110" y="254" class="bn" text-anchor="middle">(১) সুষম প্রিজম</text>
<polygon points="263.4,207.6 376.1,221.7 354.4,197.1 283.9,188.3" class="fillB thin s4" style="stroke:none"/>
<line x1="263.4" y1="207.6" x2="376.1" y2="221.7" pathLength="1" class="draw s4"/>
<line x1="376.1" y1="221.7" x2="354.4" y2="197.1" class="dash thin s4"/>
<line x1="354.4" y1="197.1" x2="283.9" y2="188.3" class="dash thin s4"/>
<line x1="263.4" y1="207.6" x2="283.9" y2="188.3" class="dash thin s4"/>
<line x1="263.4" y1="66.7" x2="376.1" y2="80.7" pathLength="1" class="draw s6"/>
<line x1="376.1" y1="80.7" x2="354.4" y2="56.2" pathLength="1" class="draw s6"/>
<line x1="354.4" y1="56.2" x2="283.9" y2="47.4" pathLength="1" class="draw s6"/>
<line x1="263.4" y1="66.7" x2="283.9" y2="47.4" pathLength="1" class="draw s6"/>
<line x1="376.1" y1="221.7" x2="376.1" y2="80.7" pathLength="1" class="draw s5"/>
<line x1="263.4" y1="207.6" x2="263.4" y2="66.7" pathLength="1" class="draw s5"/>
<line x1="354.4" y1="197.1" x2="354.4" y2="56.2" class="dash thin s5"/>
<line x1="283.9" y1="188.3" x2="283.9" y2="47.4" class="dash thin s5"/>
<text x="319.7" y="232.6" class="num s4" text-anchor="middle">8</text>
<text x="352.2" y="217.4" class="num s4" text-anchor="middle">5</text>
<text x="319.1" y="186.7" class="num s4" text-anchor="middle">5</text>
<text x="288.6" y="207" class="num s4" text-anchor="middle">4</text>
<text x="251.4" y="137.1" class="num s5" text-anchor="middle">10</text>
<text x="330" y="254" class="bn" text-anchor="middle">(১) বিষম প্রিজম</text>
</svg>
:::

::: fig চিত্র: বাঁয়ে বর্গাকার ভূমির সুষম পিরামিড, ডানে আয়তাকার ভূমির বিষম পিরামিড ($PA$ ভূমির উপর লম্ব)
<svg viewBox="0 29 470 255" width="450" class="anim">
<polygon points="28.9,199.3 134.8,220.4 191.1,180.7 85.2,159.6" class="fillA thin s1" style="stroke:none"/>
<line x1="28.9" y1="199.3" x2="134.8" y2="220.4" pathLength="1" class="draw s1"/>
<line x1="134.8" y1="220.4" x2="191.1" y2="180.7" pathLength="1" class="draw s1"/>
<line x1="191.1" y1="180.7" x2="85.2" y2="159.6" class="dash thin s1"/>
<line x1="28.9" y1="199.3" x2="85.2" y2="159.6" class="dash thin s1"/>
<line x1="134.8" y1="220.4" x2="110" y2="115.8" pathLength="1" class="draw s2"/>
<line x1="28.9" y1="199.3" x2="110" y2="115.8" pathLength="1" class="draw s2"/>
<line x1="191.1" y1="180.7" x2="110" y2="115.8" pathLength="1" class="draw s2"/>
<line x1="85.2" y1="159.6" x2="110" y2="115.8" class="dash thin s2"/>
<line x1="110" y1="115.8" x2="110" y2="190" class="dash aux s3"/>
<circle cx="110" cy="190" r="2.5" class="dot s3"/>
<text x="105" y="176" class="num tA s3" text-anchor="end">4</text>
<text x="75.8" y="228.8" class="num s1" text-anchor="middle">6</text>
<text x="175" y="212.6" class="num s1" text-anchor="middle">6</text>
<text x="110" y="106.8" class="bn small s2" text-anchor="middle">শীর্ষ</text>
<text x="118" y="274" class="bn" text-anchor="middle">(২) সুষম পিরামিড</text>
<polygon points="300,200 406.9,217.8 433.3,195.6 326.4,177.8" class="fillB thin s4" style="stroke:none"/>
<line x1="300" y1="200" x2="406.9" y2="217.8" pathLength="1" class="draw s4"/>
<line x1="406.9" y1="217.8" x2="433.3" y2="195.6" pathLength="1" class="draw s4"/>
<line x1="433.3" y1="195.6" x2="326.4" y2="177.8" class="dash thin s4"/>
<line x1="300" y1="200" x2="326.4" y2="177.8" class="dash thin s4"/>
<line x1="406.9" y1="217.8" x2="300" y2="55.4" pathLength="1" class="draw s5"/>
<line x1="300" y1="200" x2="300" y2="55.4" pathLength="1" class="draw s5"/>
<line x1="433.3" y1="195.6" x2="300" y2="55.4" pathLength="1" class="draw s5"/>
<line x1="326.4" y1="177.8" x2="300" y2="55.4" class="dash thin s5"/>
<text x="300" y="46.4" class="lbl s5" text-anchor="middle">P</text>
<text x="287" y="131.7" class="num s5" text-anchor="middle">12</text>
<text x="349.4" y="227.9" class="num s4" text-anchor="middle">9</text>
<text x="432.1" y="216.7" class="num s4" text-anchor="middle">5</text>
<path d="M300 191 L308.9 192.5 L308.9 201.5" class="thin s5"/>
<text x="287" y="208" class="lbl s4" text-anchor="middle">A</text>
<text x="410.9" y="235.8" class="lbl s4" text-anchor="middle">B</text>
<text x="446.3" y="198.6" class="lbl s4" text-anchor="middle">C</text>
<text x="339.4" y="173.8" class="lbl s4" text-anchor="middle">D</text>
<text x="360" y="274" class="bn" text-anchor="middle">(২) বিষম পিরামিড</text>
</svg>
:::

**(খ)** **সুষম প্রিজম:** ভূমির বাহু $4$, উচ্চতা $10$।

$$\begin{aligned}
\text{ভূমির ক্ষেত্রফল} &= \frac{\sqrt3}{4}\times4^2=4\sqrt3 \text{ বর্গ সেমি} \\
\text{সমগ্রতল} &= 2\times4\sqrt3+(3\times4)\times10 \\
&= 8\sqrt3+120\approx133.86 \text{ বর্গ সেমি} \\
\text{আয়তন} &= 4\sqrt3\times10=40\sqrt3\approx69.28 \text{ ঘন সেমি}
\end{aligned}$$

**বিষম প্রিজম:** ভূমি ট্রাপিজিয়াম, সমান্তরাল বাহু $8$ ও $5$, তাদের লম্ব দূরত্ব $4$। তির্যক বাহু $=\sqrt{(8-5)^2+4^2}=5$। উচ্চতা $10$।

$$\begin{aligned}
\text{ভূমির ক্ষেত্রফল} &= \frac12\times(8+5)\times4=26 \text{ বর্গ সেমি} \\
\text{সমগ্রতল} &= 2\times26+(8+5+5+4)\times10 \\
&= 52+220=272 \text{ বর্গ সেমি} \\
\text{আয়তন} &= 26\times10=260 \text{ ঘন সেমি}
\end{aligned}$$

**সুষম পিরামিড:** ভূমির বাহু $6$, উচ্চতা $4$; তাই $r=3$ এবং $l=\sqrt{4^2+3^2}=5$।

$$\begin{aligned}
\text{সমগ্রতল} &= 6^2+\frac12\times(4\times6)\times5 \\
&= 36+60=96 \text{ বর্গ সেমি} \\
\text{আয়তন} &= \frac13\times36\times4=48 \text{ ঘন সেমি}
\end{aligned}$$

**বিষম পিরামিড:** ভূমি $AB=9$, $BC=5$ আয়ত; $PA=12$ ভূমির উপর লম্ব।

$PA\perp AB$ এবং $PA\perp AD$, তাই $PB=\sqrt{12^2+9^2}=15$ এবং $PD=\sqrt{12^2+5^2}=13$।

$AC$ যোগ করলে $AC^2=9^2+5^2=106$, আর $PA\perp AC$ হওয়ায় $PC^2=12^2+106=250$। এখন

$$PB^2+BC^2=225+25=250=PC^2,\qquad PD^2+DC^2=169+81=250=PC^2$$

তাই পিথাগোরাসের বিপরীত উপপাদ্য অনুসারে $\angle PBC$ ও $\angle PDC$ সমকোণ। অতএব চারটি পার্শ্বতলই সমকোণী ত্রিভুজ:

| পার্শ্বতল | সমকোণ সংলগ্ন বাহু | ক্ষেত্রফল (বর্গ সেমি) |
|---|---|---|
| $PAB$ | $9,\ 12$ | $\dfrac12\times9\times12=54$ |
| $PAD$ | $5,\ 12$ | $\dfrac12\times5\times12=30$ |
| $PBC$ | $5,\ 15$ | $\dfrac12\times5\times15=37.5$ |
| $PDC$ | $9,\ 13$ | $\dfrac12\times9\times13=58.5$ |

$$\begin{aligned}
\text{সমগ্রতল} &= 9\times5+(54+30+37.5+58.5) \\
&= 45+180=225 \text{ বর্গ সেমি} \\
\text{আয়তন} &= \frac13\times45\times12=180 \text{ ঘন সেমি}
\end{aligned}$$

**উত্তর:** সুষম প্রিজম $133.86$ বর্গ সেমি ও $69.28$ ঘন সেমি (প্রায়); বিষম প্রিজম $272$ বর্গ সেমি ও $260$ ঘন সেমি; সুষম পিরামিড $96$ বর্গ সেমি ও $48$ ঘন সেমি; বিষম পিরামিড $225$ বর্গ সেমি ও $180$ ঘন সেমি।
:::
:::

::: tip "যেক্ষেত্রে সম্ভব" কথাটির মানে
ভূমির ক্ষেত্রফল ও উচ্চতা জানা থাকলেই আয়তন পাওয়া যায়। কিন্তু বিষম ঘনবস্তুর সমগ্রতল বের করতে প্রতিটি পার্শ্বতলের মাপ আলাদা করে জানতে হয়; সেই মাপ না থাকলে সমগ্রতল নির্ণয় করা যায় না।
:::
