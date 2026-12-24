### দ্বিতীয় সূত্র প্রয়োগের নিয়ম

একটি ভরের ওজন দিয়ে অন্য একটি বস্তুকে টানা যায়: ভরটি ঝুলিয়ে দিলে তার উপর নিচের দিকে $Mg$ বল কাজ করে, আর সুতা ও কপিকল সেই টান পৌঁছে দেয় টেবিলের বস্তুতে। এ ধরনের সব সমস্যা একই কয়েকটি ধাপে সমাধান করা যায়।

::: steps যেকোনো সমস্যায় দ্বিতীয় সূত্র বসানোর ধাপ
1. **একটি বস্তু বেছে নাও:** প্রতিটি ভরের হিসাব আলাদা।
2. **বলগুলো আঁকো:** ঐ বস্তুর উপর যত বল কাজ করছে, সব তীর দিয়ে দেখাও (মুক্তবস্তু চিত্র)।
3. **একটি দিক ধরো:** অনুভূমিক ও উল্লম্ব দিকের জন্য আলাদা সমীকরণ হবে।
4. **সমীকরণ লেখো:** বাম পাশে চিহ্নসহ বলগুলোর যোগফল, ডান পাশে ভর $\times$ ত্বরণ।
5. **সমাধান করো:** সব বস্তুর সমীকরণ একসাথে সমাধান করে অজানা রাশি বের করো।
:::

বল ও ত্বরণ ভেক্টর, তাই মানের সাথে দিকও লিখতে হয়। দিক বোঝানো হয় চিহ্ন দিয়ে।

::: fig চিত্র: চিহ্নের প্রচলিত রীতি
<svg viewBox="0 0 420 210" width="380" class="anim">
<line x1="210" y1="105" x2="300" y2="105" class="sC thick arrow s1"/>
<line x1="210" y1="105" x2="210" y2="25" class="sC thick arrow s1"/>
<line x1="210" y1="105" x2="120" y2="105" class="sR thick arrow s2"/>
<line x1="210" y1="105" x2="210" y2="185" class="sR thick arrow s2"/>
<circle cx="210" cy="105" r="12" class="fillY"/>
<text x="308" y="110" class="bn tC s1" text-anchor="start">ডান: ধনাত্মক (+)</text>
<text x="222" y="34" class="bn tC s1" text-anchor="start">উপর: ধনাত্মক (+)</text>
<text x="112" y="110" class="bn tR s2" text-anchor="end">বাম: ঋণাত্মক (−)</text>
<text x="222" y="184" class="bn tR s2" text-anchor="start">নিচ: ঋণাত্মক (−)</text>
</svg>
:::

::: cards সুতার টান (tension) চেনার নিয়ম
- **এক সুতায় এক টান**
  একটি সুতার দুই প্রান্তে টান বলের মান একই, $T$।
- **টান সুতা বরাবর**
  সুতা যেদিকে টানটান, বলও সেই রেখায়।
- **টান বস্তু থেকে দূরে**
  সুতা শুধু টানতে পারে, ঠেলতে পারে না। তাই তীরটি বস্তু থেকে বাইরের দিকে।
- **এক সুতায় বাঁধা, এক ত্বরণ**
  সুতা লম্বা বা ছোট হয় না, তাই দুই বস্তুর ত্বরণের মান একই, $a$।
:::

### একটি কপিকল: ঝুলন্ত ভর টেবিলের বস্তুকে টানছে

::: fig চিত্র: $M$ ভরের ওজন টেবিলের $m$ ভরের উপর বল প্রয়োগ করছে (পাঠ্যবইয়ের চিত্র ৩.০৯ অবলম্বনে)
<svg viewBox="0 0 520 345" width="520" class="anim">
<rect x="40" y="165" width="290" height="26" rx="2" class="fillD sD"/>
<rect x="60" y="191" width="14" height="90" rx="0" class="fillD sD"/>
<rect x="280" y="191" width="14" height="90" rx="0" class="fillD sD"/>
<line x1="330" y1="172" x2="350" y2="135" class="thick sD"/>
<line x1="170" y1="117" x2="352" y2="117" class="thick"><animate attributeName="x1" values="170;192;192;170" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<line x1="368" y1="133" x2="368" y2="225" class="thick"><animate attributeName="y2" values="225;247;247;225" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<circle cx="352" cy="133" r="16" class="fillGold"/>
<circle cx="352" cy="133" r="3" class="dot"/>
<g class=""><animateTransform attributeName="transform" type="translate" values="0 0;22 0;22 0;0 0" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/><rect x="100" y="103" width="70" height="62" rx="3" class="fillY sN"/><text x="135" y="140" class="lbl" text-anchor="middle">m</text><line x1="170" y1="117" x2="198" y2="117" class="sB thick arrow s2"/><text x="186" y="107" class="lbl tB s2" text-anchor="middle">T</text><line x1="135" y1="103" x2="135" y2="55" class="sC thick arrow s4"/><text x="145" y="68" class="lbl tC s4" text-anchor="start">N</text><line x1="135" y1="165" x2="135" y2="213" class="sR thick arrow s4"/><text x="145" y="212" class="lbl tR s4" text-anchor="start">mg</text></g>
<g class=""><animateTransform attributeName="transform" type="translate" values="0 0;0 22;0 22;0 0" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/><polygon points="343,225 393,225 400,267 336,267" class="fillGray"/><text x="368" y="252" class="lbl" text-anchor="middle">M</text><line x1="368" y1="225" x2="368" y2="197" class="sB thick arrow s3"/><text x="380" y="210" class="lbl tB s3" text-anchor="start">T</text><line x1="368" y1="267" x2="368" y2="335" class="sR thick arrow s1"/><text x="380" y="322" class="lbl tR s1" text-anchor="start">Mg</text></g>
<line x1="225" y1="60" x2="280" y2="60" class="sA thick arrow s5"/>
<text x="252" y="50" class="lbl tA s5" text-anchor="middle">a</text>
<line x1="425" y1="225" x2="425" y2="280" class="sA thick arrow s5"/>
<text x="437" y="257" class="lbl tA s5" text-anchor="start">a</text>
<text x="415" y="92" class="bn" text-anchor="start">কপিকল</text>
<line x1="411" y1="90" x2="364" y2="124" class="lead"/>
<text x="415" y="152" class="bn small" text-anchor="start">একই সুতা, একই টান</text>
<line x1="411" y1="149" x2="370" y2="155" class="lead"/>
<text x="190" y="232" class="bn" text-anchor="start">টেবিল</text>
<line x1="210" y1="218" x2="222" y2="192" class="lead"/>
</svg>
:::

দুটি বস্তুকে আলাদা করে তাদের উপর কাজ করা বলগুলো আঁকো। টেবিলে ঘর্ষণ নেই এবং সুতা ও কপিকলের ভর নগণ্য ধরা হয়েছে।

::: fig চিত্র: $m$ ও $M$ এর আলাদা মুক্তবস্তু চিত্র
<svg viewBox="0 0 520 285" width="520" class="anim">
<rect x="8" y="8" width="246" height="268" rx="10" class="fillW sA"/>
<text x="131" y="32" class="bn b tA" text-anchor="middle">টেবিলের বস্তু m</text>
<rect x="95" y="95" width="60" height="50" rx="3" class="fillY sN"/>
<text x="125" y="126" class="lbl" text-anchor="middle">m</text>
<line x1="125" y1="95" x2="125" y2="50" class="sC thick arrow s1"/>
<text x="135" y="66" class="lbl tC s1" text-anchor="start">N</text>
<line x1="125" y1="145" x2="125" y2="190" class="sR thick arrow s1"/>
<text x="135" y="186" class="lbl tR s1" text-anchor="start">mg</text>
<line x1="155" y1="120" x2="181.4" y2="120" class="sB thick arrow s2"/>
<text x="190" y="126" class="lbl tB s2" text-anchor="start">T</text>
<line x1="28" y1="80" x2="78" y2="80" class="sA thick arrow s3"/>
<text x="52" y="70" class="lbl tA s3" text-anchor="middle">a</text>
<text x="131" y="226" class="bn s3" text-anchor="middle">অনুভূমিক: T = ma</text>
<text x="131" y="254" class="bn s1" text-anchor="middle">উল্লম্ব: N − mg = 0</text>
<rect x="266" y="8" width="246" height="268" rx="10" class="fillW sB"/>
<text x="389" y="32" class="bn b tB" text-anchor="middle">ঝুলন্ত বস্তু M</text>
<polygon points="364,105 414,105 421,147 357,147" class="fillGray"/>
<text x="389" y="132" class="lbl" text-anchor="middle">M</text>
<line x1="389" y1="105" x2="389" y2="78.6" class="sB thick arrow s4"/>
<text x="400" y="90" class="lbl tB s4" text-anchor="start">T</text>
<line x1="389" y1="147" x2="389" y2="211" class="sR thick arrow s4"/>
<text x="400" y="192" class="lbl tR s4" text-anchor="start">Mg</text>
<line x1="460" y1="100" x2="460" y2="150" class="sA thick arrow s5"/>
<text x="471" y="130" class="lbl tA s5" text-anchor="start">a</text>
<text x="389" y="240" class="bn s5" text-anchor="middle">উল্লম্ব: T − Mg = M(−a)</text>
</svg>
:::

| বল | কার উপর | দিক | চিহ্ন |
|---|---|---|---|
| সুতার টান $T$ | $m$ | ডান | $+$ |
| তলের প্রতিক্রিয়া $N$ | $m$ | উপর | $+$ |
| মাধ্যাকর্ষণ বল $mg$ | $m$ | নিচ | $-$ |
| সুতার টান $T$ | $M$ | উপর | $+$ |
| মাধ্যাকর্ষণ বল $Mg$ | $M$ | নিচ | $-$ |

::: formula প্রতিপাদন: $a=\dfrac{Mg}{M+m}$
**$m$ বস্তু, উল্লম্ব দিক:** $N$ ও $mg$ এর লব্ধি শূন্য, তাই এই দিকে ত্বরণ নেই।

$$N-mg=0 \quad\Rightarrow\quad N=mg$$

**$m$ বস্তু, অনুভূমিক দিক:** টান ডানে, ত্বরণও ডানে।

$$T=ma \qquad\cdots(1)$$

**$M$ বস্তু, উল্লম্ব দিক:** টান উপরে ($+$), ওজন নিচে ($-$), ত্বরণ নিচে ($-a$)।

$$T-Mg=M(-a) \qquad\cdots(2)$$

সমীকরণ (1) থেকে $T$ এর মান (2) এ বসিয়ে:

$$\begin{aligned}
ma-Mg &= -Ma \\
ma+Ma &= Mg \\
a(M+m) &= Mg \\
a &= \frac{Mg}{M+m}
\end{aligned}$$
:::

::: tip ফলটি মিলিয়ে দেখার সহজ উপায়
পুরো ব্যবস্থাকে একটি বস্তু ভাবো। চালাচ্ছে শুধু $Mg$, আর চলছে মোট $(M+m)$ ভর। তাই $a=\dfrac{\text{চালক বল}}{\text{মোট ভর}}=\dfrac{Mg}{M+m}$। হর সব সময় $M$ এর চেয়ে বড়, কাজেই $a$ সব সময় $g$ এর চেয়ে ছোট।
:::

::: warn টান $T$ কি $Mg$ এর সমান?
$M$ যখন ত্বরণ নিয়ে নামছে তখন নয়। $T-Mg=-Ma$ থেকে $T=M(g-a)$, অর্থাৎ $T<Mg$। টান আর ওজন সমান হলে লব্ধি শূন্য হতো, $M$ এর ত্বরণই থাকত না।
:::

::: example বাড়তি উদাহরণ: এক কপিকল
মসৃণ টেবিলের উপর $3\,\mathrm{kg}$ ভরের একটি বস্তু সুতা ও কপিকলের মাধ্যমে $2\,\mathrm{kg}$ ভরের একটি ঝুলন্ত বস্তুর সাথে বাঁধা। ত্বরণ ও সুতার টান কত?

::: sol
**দেওয়া আছে:** $m=3\,\mathrm{kg}$, $M=2\,\mathrm{kg}$, $g=9.8\,\mathrm{m/s^2}$

**নির্ণেয়:** $a$ ও $T$

**সূত্র:** $a=\dfrac{Mg}{M+m}$, $T=ma$

$$\begin{aligned}
a &= \frac{2\times9.8}{2+3} = 3.92\,\mathrm{m/s^2} \\
T &= 3\times3.92 = 11.76\,\mathrm{N}
\end{aligned}$$

**যাচাই:** $M(g-a)=2\times(9.8-3.92)=11.76\,\mathrm{N}$, মিলে গেল।

**উত্তর:** $a=3.92\,\mathrm{m/s^2}$, $T=11.76\,\mathrm{N}$
:::
:::

### দুটি কপিকল: দুই পাশ থেকে টান

::: example উদাহরণ: দুই পাশে দুটি ঝুলন্ত ভর (পাঠ্যবই পৃষ্ঠা ৮২-৮৩)
টেবিলের উপর $m$ ভরের একটি বস্তু। দুই প্রান্তের কপিকলের উপর দিয়ে দুটি সুতায় বাম পাশে $m_2=10\,\mathrm{kg}$ ও ডান পাশে $m_1=5\,\mathrm{kg}$ ভর ঝুলছে। $m$ এর উপর মোট বল এবং বস্তুগুলোর ত্বরণ বের করো।

::: fig চিত্র: একটি ভরকে দুই পাশ থেকে দুটি ওজন টানছে (পাঠ্যবইয়ের চিত্র ৩.১০ অবলম্বনে)
<svg viewBox="0 0 520 320" width="520" class="anim">
<rect x="140" y="130" width="240" height="28" rx="2" class="fillD sD"/>
<rect x="158" y="158" width="13" height="90" rx="0" class="fillD sD"/>
<rect x="349" y="158" width="13" height="90" rx="0" class="fillD sD"/>
<line x1="140" y1="136" x2="122" y2="98" class="thick sD"/>
<line x1="380" y1="136" x2="398" y2="98" class="thick sD"/>
<line x1="122" y1="83" x2="230" y2="83" class="thick"><animate attributeName="x2" values="230;214;214;230" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<line x1="290" y1="83" x2="398" y2="83" class="thick"><animate attributeName="x1" values="290;274;274;290" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<line x1="107" y1="98" x2="107" y2="205" class="thick"><animate attributeName="y2" values="205;221;221;205" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<line x1="413" y1="98" x2="413" y2="205" class="thick"><animate attributeName="y2" values="205;189;189;205" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/></line>
<circle cx="122" cy="98" r="15" class="fillGold"/>
<circle cx="122" cy="98" r="3" class="dot"/>
<circle cx="398" cy="98" r="15" class="fillGold"/>
<circle cx="398" cy="98" r="3" class="dot"/>
<g class=""><animateTransform attributeName="transform" type="translate" values="0 0;-16 0;-16 0;0 0" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/><rect x="230" y="70" width="60" height="60" rx="3" class="fillY sN"/><text x="260" y="106" class="lbl" text-anchor="middle">m</text><line x1="230" y1="83" x2="183" y2="83" class="sB thick arrow s2"/><text x="208" y="69" class="lbl tB s2" text-anchor="middle">T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text><line x1="290" y1="83" x2="325" y2="83" class="sD thick arrow s2"/><text x="304" y="69" class="lbl tD s2" text-anchor="middle">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text><line x1="260" y1="70" x2="260" y2="11" class="sC thick arrow s4"/><text x="270" y="26" class="lbl tC s4" text-anchor="start">N</text><line x1="260" y1="130" x2="260" y2="189" class="sR thick arrow s4"/><text x="270" y="186" class="lbl tR s4" text-anchor="start">mg</text></g>
<g class=""><animateTransform attributeName="transform" type="translate" values="0 0;0 16;0 16;0 0" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/><polygon points="78,205 136,205 143,251 71,251" class="fillGray"/><text x="107" y="224" class="lbl" text-anchor="middle">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text><text x="107" y="243" class="num small" text-anchor="middle">10 kg</text><line x1="107" y1="205" x2="107" y2="158" class="sB thick arrow s3"/><text x="97" y="178" class="lbl tB s3" text-anchor="end">T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text><line x1="107" y1="251" x2="107" y2="310" class="sR thick arrow s1"/><text x="117" y="300" class="lbl tR s1" text-anchor="start">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan>g</text></g>
<g class=""><animateTransform attributeName="transform" type="translate" values="0 0;0 -16;0 -16;0 0" keyTimes="0;0.6;0.85;1" dur="5s" repeatCount="indefinite"/><polygon points="391,205 435,205 442,247 384,247" class="fillGray"/><text x="413" y="223" class="lbl" text-anchor="middle">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text><text x="413" y="241" class="num small" text-anchor="middle">5 kg</text><line x1="413" y1="205" x2="413" y2="170" class="sD thick arrow s3"/><text x="423" y="184" class="lbl tD s3" text-anchor="start">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text><line x1="413" y1="247" x2="413" y2="277" class="sR thick arrow s1"/><text x="423" y="272" class="lbl tR s1" text-anchor="start">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan>g</text></g>
<line x1="205" y1="40" x2="155" y2="40" class="sA thick arrow s5"/>
<text x="180" y="30" class="lbl tA s5" text-anchor="middle">a</text>
<line x1="48" y1="205" x2="48" y2="250" class="sA thick arrow s5"/>
<text x="38" y="232" class="lbl tA s5" text-anchor="end">a</text>
<line x1="470" y1="250" x2="470" y2="205" class="sA thick arrow s5"/>
<text x="480" y="232" class="lbl tA s5" text-anchor="start">a</text>
</svg>
:::

::: sol
**দেওয়া আছে:** $m_1=5\,\mathrm{kg}$ (ডানে), $m_2=10\,\mathrm{kg}$ (বামে), মাঝের ভর $m$

**নির্ণেয়:** $m$ এর উপর মোট বল $T_1-T_2$ এবং ত্বরণ $a$

**কে কোন দিকে যাবে:** $m_2$ বেশি ভারী, তাই $m_2$ নামবে, $m$ বামে সরবে, $m_1$ উঠবে। সবাই সুতায় বাঁধা, তাই তিনটির ত্বরণের মান একই, $a$। সুতা দুটি আলাদা, তাই টানও দুটি: $m_1$ ও $m$ এর মাঝে $T_1$, $m_2$ ও $m$ এর মাঝে $T_2$।

::: fig চিত্র: তিনটি বস্তুর আলাদা মুক্তবস্তু চিত্র ও সমীকরণ
<svg viewBox="0 0 520 250" width="520" class="anim">
<rect x="6" y="8" width="162" height="234" rx="10" class="fillW sA"/>
<text x="87" y="30" class="bn b tA" text-anchor="middle">বামের ঝুলন্ত m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<polygon points="64,92 110,92 117,130 57,130" class="fillGray"/>
<text x="87" y="117" class="lbl" text-anchor="middle">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="87" y1="92" x2="87" y2="46" class="sB thick arrow s1"/>
<text x="96" y="62" class="lbl tB s1" text-anchor="start">T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="87" y1="130" x2="87" y2="188" class="sR thick arrow s1"/>
<text x="96" y="180" class="lbl tR s1" text-anchor="start">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan>g</text>
<line x1="145" y1="90" x2="145" y2="130" class="sA thick arrow s1"/>
<text x="140" y="82" class="lbl tA s1" text-anchor="middle">a</text>
<text x="87" y="224" class="num s2" text-anchor="middle">T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan> − 10g = −10a</text>
<rect x="179" y="8" width="162" height="234" rx="10" class="fillW sB"/>
<text x="260" y="30" class="bn b tB" text-anchor="middle">মাঝের m</text>
<rect x="233" y="86" width="54" height="46" rx="3" class="fillY sN"/>
<text x="260" y="115" class="lbl" text-anchor="middle">m</text>
<line x1="233" y1="109" x2="190" y2="109" class="sB thick arrow s3"/>
<text x="212" y="95" class="lbl tB s3" text-anchor="middle">T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="287" y1="109" x2="322" y2="109" class="sD thick arrow s3"/>
<text x="301" y="95" class="lbl tD s3" text-anchor="middle">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="282" y1="62" x2="238" y2="62" class="sA thick arrow s3"/>
<text x="260" y="54" class="lbl tA s3" text-anchor="middle">a</text>
<text x="260" y="170" class="bn small s3" text-anchor="middle">(N ও mg কাটাকাটি)</text>
<text x="260" y="224" class="num s4" text-anchor="middle">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan> − T<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan> = −ma</text>
<rect x="352" y="8" width="162" height="234" rx="10" class="fillW sD"/>
<text x="433" y="30" class="bn b tD" text-anchor="middle">ডানের ঝুলন্ত m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<polygon points="414,96 452,96 459,130 407,130" class="fillGray"/>
<text x="433" y="118" class="lbl" text-anchor="middle">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="433" y1="96" x2="433" y2="61" class="sD thick arrow s5"/>
<text x="442" y="72" class="lbl tD s5" text-anchor="start">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="433" y1="130" x2="433" y2="160" class="sR thick arrow s5"/>
<text x="442" y="158" class="lbl tR s5" text-anchor="start">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan>g</text>
<line x1="491" y1="130" x2="491" y2="90" class="sA thick arrow s5"/>
<text x="491" y="82" class="lbl tA s5" text-anchor="middle">a</text>
<text x="433" y="224" class="num s6" text-anchor="middle">T<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan> − 5g = 5a</text>
</svg>
:::

**সূত্র:** প্রতিটি বস্তুর জন্য বলের যোগফল $=$ ভর $\times$ ত্বরণ

$m_1$ এর জন্য (ত্বরণ উপরে, $+a$):

$$\begin{aligned}
T_1-m_1g &= m_1a \\
T_1-5g &= 5a \qquad\cdots(1)
\end{aligned}$$

$m$ এর জন্য (ত্বরণ বামে, $-a$):

$$T_1-T_2=m(-a) \qquad\cdots(2)$$

$m_2$ এর জন্য (ত্বরণ নিচে, $-a$):

$$\begin{aligned}
T_2-m_2g &= m_2(-a) \\
T_2-10g &= 10(-a) \qquad\cdots(3)
\end{aligned}$$

উল্লম্ব দিকে $m$ এর উপর $mg$ (নিচে) ও $N$ (উপরে) কাজ করে; লব্ধি শূন্য, তাই ঐ দিকে ত্বরণ নেই।

**$m$ এর উপর মোট বল:** (1) থেকে (3) বিয়োগ করে

$$\begin{aligned}
(T_1-5g)-(T_2-10g) &= 5a-(-10a) \\
T_1-T_2+5g &= 15a \\
T_1-T_2 &= 15a-5g
\end{aligned}$$

**ত্বরণ:** (2) থেকে $T_1-T_2=-ma$ বসিয়ে

$$\begin{aligned}
-ma &= 15a-5g \\
5g &= ma+15a \\
a &= \frac{5g}{m+15}
\end{aligned}$$

**উত্তর:** মোট বল $T_1-T_2=15a-5g$ এবং $a=\dfrac{5g}{m+15}$। মাঝের ভর $m$ জানা না থাকলে $a$ এর সংখ্যামান বের করা যায় না।
:::
:::

::: tip এক লাইনে যাচাই
চালক বল $=m_2g-m_1g=10g-5g=5g$, আর মোট ভর $=m+5+10=m+15$। তাই $a=\dfrac{5g}{m+15}$। পরীক্ষায় পুরো প্রতিপাদন লিখবে, এটি দিয়ে শুধু উত্তর মিলিয়ে নেবে।
:::

::: example বাড়তি উদাহরণ: মাঝের ভর জানা থাকলে
উপরের উদাহরণে $m=10\,\mathrm{kg}$ হলে $a$, $T_1$ ও $T_2$ কত?

::: sol
**দেওয়া আছে:** $m=10\,\mathrm{kg}$, $m_1=5\,\mathrm{kg}$, $m_2=10\,\mathrm{kg}$, $g=9.8\,\mathrm{m/s^2}$

**নির্ণেয়:** $a$, $T_1$, $T_2$

**সূত্র:** $a=\dfrac{5g}{m+15}$, $T_1=5g+5a$, $T_2=10g-10a$

$$\begin{aligned}
a &= \frac{5\times9.8}{10+15} = 1.96\,\mathrm{m/s^2} \\
T_1 &= 5\times9.8+5\times1.96 = 58.8\,\mathrm{N} \\
T_2 &= 10\times9.8-10\times1.96 = 78.4\,\mathrm{N}
\end{aligned}$$

**যাচাই:** $T_1-T_2=-19.6\,\mathrm{N}$ এবং $m(-a)=-10\times1.96=-19.6\,\mathrm{N}$, মিলে গেল। ঋণাত্মক চিহ্ন বলছে মোট বল বাম দিকে।

**উত্তর:** $a=1.96\,\mathrm{m/s^2}$, $T_1=58.8\,\mathrm{N}$, $T_2=78.4\,\mathrm{N}$
:::
:::

::: fig চিত্র: মাঝের ভর $m$ যত বাড়ে, $a=\dfrac{5g}{m+15}$ তত কমে
<svg viewBox="0 0 460 260" width="400" class="anim">
<line x1="70" y1="40" x2="70" y2="210" class="grid"/>
<text x="70" y="227" class="num small" text-anchor="middle">0</text>
<line x1="120" y1="40" x2="120" y2="210" class="grid"/>
<text x="120" y="227" class="num small" text-anchor="middle">5</text>
<line x1="170" y1="40" x2="170" y2="210" class="grid"/>
<text x="170" y="227" class="num small" text-anchor="middle">10</text>
<line x1="220" y1="40" x2="220" y2="210" class="grid"/>
<text x="220" y="227" class="num small" text-anchor="middle">15</text>
<line x1="270" y1="40" x2="270" y2="210" class="grid"/>
<text x="270" y="227" class="num small" text-anchor="middle">20</text>
<line x1="320" y1="40" x2="320" y2="210" class="grid"/>
<text x="320" y="227" class="num small" text-anchor="middle">25</text>
<line x1="370" y1="40" x2="370" y2="210" class="grid"/>
<text x="370" y="227" class="num small" text-anchor="middle">30</text>
<line x1="420" y1="40" x2="420" y2="210" class="grid"/>
<text x="420" y="227" class="num small" text-anchor="middle">35</text>
<line x1="70" y1="160" x2="420" y2="160" class="grid"/>
<text x="62" y="164" class="num small" text-anchor="end">1</text>
<line x1="70" y1="110" x2="420" y2="110" class="grid"/>
<text x="62" y="114" class="num small" text-anchor="end">2</text>
<line x1="70" y1="60" x2="420" y2="60" class="grid"/>
<text x="62" y="64" class="num small" text-anchor="end">3</text>
<line x1="70" y1="210" x2="436" y2="210" class="axis arrow"/>
<line x1="70" y1="210" x2="70" y2="28" class="axis arrow"/>
<text x="245" y="250" class="bn" text-anchor="middle">মাঝের বস্তুর ভর m (kg)</text>
<text x="42" y="125" class="bn" text-anchor="middle" transform="rotate(-90 42 125)">ত্বরণ a (m/s²)</text>
<polyline points="80,56.9 90,65.9 100,73.9 110,81.1 120,87.5 130,93.3 140,98.6 150,103.5 160,107.9 170,112.0 180,115.8 190,119.3 200,122.5 210,125.5 220,128.3 230,131.0 240,133.4 250,135.8 260,137.9 270,140.0 280,141.9 290,143.8 300,145.5 310,147.2 320,148.8 330,150.2 340,151.7 350,153.0 360,154.3 370,155.6 380,156.7 390,157.9 400,159.0 410,160.0 420,161.0" class="sA thick draw s1" pathLength="1"/>
<circle cx="120" cy="87.5" r="4" class="fillRed s2"/>
<text x="128" y="78.5" class="num tR s2" text-anchor="start">2.45</text>
<circle cx="170" cy="112" r="4" class="fillRed s3"/>
<text x="178" y="103" class="num tR s3" text-anchor="start">1.96</text>
<circle cx="270" cy="140" r="4" class="fillRed s4"/>
<text x="278" y="131" class="num tR s4" text-anchor="start">1.4</text>
</svg>
:::

::: compare এক কপিকল বনাম দুই কপিকল
| বৈশিষ্ট্য | এক কপিকল (চিত্র ৩.০৯) | দুই কপিকল (চিত্র ৩.১০) |
|---|---|---|
| ঝুলন্ত ভর | একটি, $M$ | দুটি, $m_1$ ও $m_2$ |
| সুতা ও টান | একটি সুতা, $T$ | দুটি সুতা, $T_1$ ও $T_2$ |
| সমীকরণ | দুটি | তিনটি |
| চালক বল | $Mg$ | $m_2g-m_1g$ |
| মোট ভর | $M+m$ | $m+m_1+m_2$ |
| ত্বরণ | $\dfrac{Mg}{M+m}$ | $\dfrac{5g}{m+15}$ |
:::
