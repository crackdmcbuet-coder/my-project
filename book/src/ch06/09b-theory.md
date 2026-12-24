### দুই বাহুর মধ্যবিন্দুর সংযোজক রেখাংশ

::: concept অর্ধেক পথে গেলে অর্ধেক চওড়া
ইংরেজি A অক্ষরের মতো দুই-পাওয়ালা একটি ভাঁজ-মই ভাবো: $A$ থেকে $B$ ও $C$-র দিকে দুটি পা ছড়িয়ে গেছে, আর দুই পায়ের ঠিক মাঝখানে একটি আড়কাঠি $DE$ লাগানো। নিচে পা দুটির ফাঁক $12$ একক হলে, অর্ধেক পথে ফাঁক হবে $6$ একক। আড়কাঠিটি মাটির সমান্তরালও থাকবে।
:::

::: formula উপপাদ্য ১৪
ত্রিভুজের যেকোনো দুই বাহুর মধ্যবিন্দুর সংযোজক রেখাংশ তৃতীয় বাহুর সমান্তরাল এবং দৈর্ঘ্যে তার অর্ধেক।

$\triangle ABC$-এ $D$ ও $E$ যথাক্রমে $AB$ ও $AC$-র মধ্যবিন্দু হলে
$$DE\parallel BC \quad\text{এবং}\quad DE=\frac12 BC$$
:::

::: fig চিত্র: $DE$-কে $F$ পর্যন্ত বাড়ানো হলো, যেন $EF=DE$
<svg viewBox="0 0 350 245" width="330" class="anim">
<polygon points="150,35 50,215 260,215" pathLength="1" class="draw s1"/>
<text x="150" y="23" class="lbl s1" text-anchor="middle">A</text>
<text x="37" y="229" class="lbl s1" text-anchor="middle">B</text>
<text x="266" y="232" class="lbl s1" text-anchor="middle">C</text>
<circle cx="100" cy="125" r="2.5" class="dot s2"/>
<circle cx="205" cy="125" r="2.5" class="dot s2"/>
<text x="86" y="122" class="lbl s2" text-anchor="middle">D</text>
<text x="213" y="115" class="lbl s2" text-anchor="middle">E</text>
<line x1="100" y1="125" x2="205" y2="125" pathLength="1" class="draw thick hl s2"/>
<line x1="120.6" y1="77.6" x2="129.4" y2="82.4" class="s2"/>
<line x1="70.6" y1="167.6" x2="79.4" y2="172.4" class="s2"/>
<line x1="171.9" y1="80.5" x2="180.5" y2="75.3" class="s2"/>
<line x1="174.5" y1="84.7" x2="183.1" y2="79.5" class="s2"/>
<line x1="226.9" y1="170.5" x2="235.5" y2="165.3" class="s2"/>
<line x1="229.5" y1="174.7" x2="238.1" y2="169.5" class="s2"/>
<line x1="205" y1="125" x2="310" y2="125" pathLength="1" class="draw aux s3"/>
<text x="323" y="122" class="lbl s3" text-anchor="middle">F</text>
<line x1="147.5" y1="130" x2="147.5" y2="120" class="s3"/>
<line x1="152.5" y1="130" x2="152.5" y2="120" class="s3"/>
<line x1="157.5" y1="130" x2="157.5" y2="120" class="s3"/>
<line x1="252.5" y1="130" x2="252.5" y2="120" class="s3"/>
<line x1="257.5" y1="130" x2="257.5" y2="120" class="s3"/>
<line x1="262.5" y1="130" x2="262.5" y2="120" class="s3"/>
<line x1="260" y1="215" x2="310" y2="125" pathLength="1" class="draw aux s4"/>
<path d="M196.7 111.3 A16 16 0 0 0 189 125" class="arc s5"/>
<path d="M213.3 138.7 A16 16 0 0 0 221 125" class="arc s5"/>
<path d="M120 125 A20 20 0 0 0 109.7 107.5" class="sD s6"/>
<path d="M290 125 A20 20 0 0 0 300.3 142.5" class="sD s6"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $D$ ও $E$ যথাক্রমে $AB$ ও $AC$ বাহুর মধ্যবিন্দু। প্রমাণ করতে হবে যে, $DE\parallel BC$ এবং $DE=\dfrac12BC$।

**অঙ্কন:** $D,E$ যোগ করে $F$ পর্যন্ত বাড়াই, যেন $EF=DE$ হয়। $C,F$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADE$ ও $\triangle CFE$-এ $AE=CE$ | $E$ হলো $AC$-র মধ্যবিন্দু |
| ২. $DE=FE$ | অঙ্কন অনুসারে |
| ৩. অন্তর্ভুক্ত $\angle AED=$ অন্তর্ভুক্ত $\angle CEF$ | বিপ্রতীপ কোণ |
| ৪. $\therefore \triangle ADE\cong\triangle CFE$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |
| ৫. $\therefore AD=CF$ এবং $\angle ADE=\angle CFE$ | সর্বসম ত্রিভুজের অনুরূপ বাহু ও অনুরূপ কোণ |
| ৬. $\therefore AD\parallel CF$, অর্থাৎ $BD\parallel CF$ | $DF$ ছেদকের জন্য একান্তর কোণ দুটি সমান; $D$ বিন্দু $AB$-র ওপর |

এবার দেখাই যে $BDFC$ একটি সামান্তরিক।

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $BD=AD=CF$ | $D$ হলো $AB$-র মধ্যবিন্দু, এবং ধাপ ৫ |
| ৮. $\therefore BDFC$ একটি সামান্তরিক | এক জোড়া বিপরীত বাহু $BD$ ও $CF$ সমান ও সমান্তরাল |
| ৯. $\therefore DF\parallel BC$, অর্থাৎ $DE\parallel BC$ | সামান্তরিকের বিপরীত বাহু সমান্তরাল |
| ১০. $DF=BC$ | সামান্তরিকের বিপরীত বাহু সমান |
| ১১. $DE+EF=BC$, বা $2DE=BC$ | $EF=DE$ |
| ১২. $\therefore DE\parallel BC$ এবং $DE=\dfrac12BC$ | ধাপ ৯ ও ১১ **(প্রমাণিত)** |

পাঠ্যবইয়ে দ্বিতীয় ত্রিভুজটি $\triangle CEF$ নামে লেখা। এখানে শীর্ষবিন্দু মিলিয়ে ($A\to C$, $D\to F$, $E\to E$) $\triangle CFE$ লেখা হলো, যাতে কোন বাহু কোন বাহুর সমান তা নাম দেখেই বোঝা যায়।

::: steps প্রমাণটি মনে রাখার পথ
1. **দ্বিগুণ করো:** $DE$-কে সমান দূরত্বে বাড়িয়ে $DF=2DE$ বানাও।
2. **সর্বসমতা:** $E$-র দুই পাশের ত্রিভুজ দুটি সর্বসম।
3. **সামান্তরিক:** $BD$ ও $CF$ সমান ও সমান্তরাল, তাই $BDFC$ সামান্তরিক।
4. **ফল পড়ো:** $DF$ ও $BC$ সমান ও সমান্তরাল; $DE$ তার অর্ধেক।
:::

::: example অতিরিক্ত উদাহরণ: সরাসরি প্রয়োগ
$\triangle ABC$-এ $D$ ও $E$ যথাক্রমে $AB$ ও $AC$-র মধ্যবিন্দু। $BC=12$ সেমি ও $\angle ABC=65^\circ$ হলে $DE$ ও $\angle ADE$ নির্ণয় করো।

::: sol
উপপাদ্য ১৪ থেকে
$$DE=\frac12BC=\frac12\times12=6\ \text{সেমি}$$
আবার $DE\parallel BC$ এবং $AB$ তাদের ছেদক। তাই $\angle ADE$ ও $\angle ABC$ অনুরূপ কোণ, এবং
$$\angle ADE=\angle ABC=65^\circ$$

**উত্তর:** $DE=6$ সেমি, $\angle ADE=65^\circ$
:::
:::

::: example অতিরিক্ত উদাহরণ: অজানা রাশি নির্ণয়
$D$ ও $E$ যথাক্রমে $\triangle ABC$-এর $AB$ ও $AC$ বাহুর মধ্যবিন্দু। $DE=(x+3)$ সেমি ও $BC=(3x+1)$ সেমি হলে $BC$ কত?

::: sol
$$\begin{aligned}
BC &= 2\,DE && [\text{উপপাদ্য ১৪}] \\
3x+1 &= 2(x+3) \\
3x+1 &= 2x+6 \\
x &= 5
\end{aligned}$$
$\therefore BC=3\times5+1=16$ সেমি। মিলিয়ে দেখি: $DE=5+3=8$ সেমি, যা $16$-এর অর্ধেক।

**উত্তর:** $16$ সেমি
:::
:::

::: example অতিরিক্ত উদাহরণ: তিন মধ্যবিন্দুর ত্রিভুজ
$\triangle ABC$-এ $AB=8$ সেমি, $BC=12$ সেমি, $CA=10$ সেমি। $D,E,F$ যথাক্রমে $AB$, $AC$, $BC$-র মধ্যবিন্দু। $\triangle DEF$-এর পরিসীমা নির্ণয় করো।

::: sol
::: fig চিত্র: তিন বাহুর মধ্যবিন্দু যোগ করে পাওয়া ছোট ত্রিভুজ $DEF$
<svg viewBox="0 0 320 230" width="280" class="anim">
<polygon points="130,30 30,200 290,200" pathLength="1" class="draw s1"/>
<polygon points="80,115 210,115 160,200" class="fillB s2"/>
<text x="130" y="19" class="lbl" text-anchor="middle">A</text>
<text x="17" y="214" class="lbl" text-anchor="middle">B</text>
<text x="303" y="214" class="lbl" text-anchor="middle">C</text>
<text x="67" y="115" class="lbl s2" text-anchor="middle">D</text>
<text x="223" y="113" class="lbl s2" text-anchor="middle">E</text>
<text x="160" y="219" class="lbl s2" text-anchor="middle">F</text>
</svg>
:::

তিনবার উপপাদ্য ১৪ লাগাই; প্রতিবার দেখি, কোন বাহুটি বাকি থাকে।
$$\begin{aligned}
DE &= \tfrac12BC = 6\ \text{সেমি} \\
EF &= \tfrac12AB = 4\ \text{সেমি} \\
DF &= \tfrac12CA = 5\ \text{সেমি}
\end{aligned}$$
$\therefore$ পরিসীমা $=6+4+5=15$ সেমি, যা $\triangle ABC$-এর পরিসীমা $30$ সেমির অর্ধেক।

**উত্তর:** $15$ সেমি
:::
:::

::: warn
$DE=\dfrac12BC$ লেখার আগে দেখে নাও, $D$ ও $E$ *দুটিই* মধ্যবিন্দু কি না। শুধু একটি মধ্যবিন্দু হলে এই উপপাদ্য লাগানো যাবে না।
:::

### পিথাগোরাসের উপপাদ্য

::: concept বর্গের ঘর গুনে দেখা
সমকোণের দুই বাহু $3$ ও $4$ একক এবং অতিভুজ $5$ একক, এমন একটি ত্রিভুজের তিন বাহুর ওপর তিনটি বর্গ আঁকো। ছোট দুই বর্গে ঘর আছে $9$টি ও $16$টি, মোট $25$টি। বড় বর্গেও ঠিক $25$টি ঘর।
:::

::: fig চিত্র: $3$-$4$-$5$ ত্রিভুজ; ছোট দুই বর্গে $9+16$টি ঘর, বড় বর্গে $25$টি ঘর
<svg viewBox="0 0 300 300" width="300" class="anim">
<polygon points="110,113 110,185 38,185 38,113" class="fillC s2"/>
<line x1="110" y1="137" x2="38" y2="137" class="thin sC s2"/>
<line x1="110" y1="161" x2="38" y2="161" class="thin sC s2"/>
<line x1="86" y1="113" x2="86" y2="185" class="thin sC s2"/>
<line x1="62" y1="113" x2="62" y2="185" class="thin sC s2"/>
<polygon points="110,185 206,185 206,281 110,281" class="fillA s3"/>
<line x1="134" y1="185" x2="134" y2="281" class="thin sA s3"/>
<line x1="158" y1="185" x2="158" y2="281" class="thin sA s3"/>
<line x1="182" y1="185" x2="182" y2="281" class="thin sA s3"/>
<line x1="110" y1="209" x2="206" y2="209" class="thin sA s3"/>
<line x1="110" y1="233" x2="206" y2="233" class="thin sA s3"/>
<line x1="110" y1="257" x2="206" y2="257" class="thin sA s3"/>
<polygon points="110,113 206,185 278,89 182,17" class="fillB s4"/>
<line x1="129.2" y1="127.4" x2="201.2" y2="31.4" class="thin sB s4"/>
<line x1="148.4" y1="141.8" x2="220.4" y2="45.8" class="thin sB s4"/>
<line x1="167.6" y1="156.2" x2="239.6" y2="60.2" class="thin sB s4"/>
<line x1="186.8" y1="170.6" x2="258.8" y2="74.6" class="thin sB s4"/>
<line x1="124.4" y1="93.8" x2="220.4" y2="165.8" class="thin sB s4"/>
<line x1="138.8" y1="74.6" x2="234.8" y2="146.6" class="thin sB s4"/>
<line x1="153.2" y1="55.4" x2="249.2" y2="127.4" class="thin sB s4"/>
<line x1="167.6" y1="36.2" x2="263.6" y2="108.2" class="thin sB s4"/>
<polygon points="110,113 110,185 206,185" class="fillW thick s1"/>
<path d="M110 175 L120 175 L120 185" class="thin s1"/>
<text x="100" y="106" class="lbl s1" text-anchor="middle">A</text>
<text x="98" y="199" class="lbl s1" text-anchor="middle">B</text>
<text x="220" y="195" class="lbl s1" text-anchor="middle">C</text>
<text x="29" y="153" class="num b s2" text-anchor="middle">9</text>
<text x="158" y="296" class="num b s3" text-anchor="middle">16</text>
<text x="246" y="42" class="num b s4" text-anchor="middle">25</text>
</svg>
:::

::: formula উপপাদ্য ১৫: পিথাগোরাসের উপপাদ্য (Pythagorean Theorem)
সমকোণী ত্রিভুজের অতিভুজের ওপর আঁকা বর্গক্ষেত্রের ক্ষেত্রফল অপর দুই বাহুর ওপর আঁকা বর্গক্ষেত্র দুটির ক্ষেত্রফলের সমষ্টির সমান।

$\triangle ABC$-এ $\angle ABC$ সমকোণ ও $AC$ অতিভুজ হলে
$$AC^2=AB^2+BC^2$$
:::

পাঠ্যবইয়ের এই অংশে উপপাদ্যটির শুধু বর্ণনা ও চিত্র আছে। কেন এটি সত্য, তা ক্ষেত্রফল দিয়ে সহজে দেখা যায়।

::: fig চিত্র: $a+c$ বাহুর বর্গের ভেতর চারটি একই সমকোণী ত্রিভুজ
<svg viewBox="0 0 290 265" width="270" class="anim">
<polygon points="40,30 240,30 240,230 40,230" pathLength="1" class="draw s1"/>
<polygon points="40,30 115,30 40,155" class="fillA s2"/>
<polygon points="240,30 240,105 115,30" class="fillA s3"/>
<polygon points="240,230 165,230 240,105" class="fillA s4"/>
<polygon points="40,230 40,155 165,230" class="fillA s5"/>
<polygon points="115,30 240,105 165,230 40,155" class="fillB sB s6"/>
<text x="140" y="136" class="lbl big tB s6" text-anchor="middle">b²</text>
<text x="77.5" y="22" class="lbl s2" text-anchor="middle">c</text>
<text x="177.5" y="22" class="lbl s3" text-anchor="middle">a</text>
<text x="253" y="67.5" class="lbl s3" text-anchor="middle">c</text>
<text x="253" y="167.5" class="lbl s4" text-anchor="middle">a</text>
<text x="202.5" y="247" class="lbl s4" text-anchor="middle">c</text>
<text x="102.5" y="247" class="lbl s5" text-anchor="middle">a</text>
<text x="27" y="192.5" class="lbl s5" text-anchor="middle">c</text>
<text x="27" y="92.5" class="lbl s2" text-anchor="middle">a</text>
<path d="M50 30 L50 40 L40 40" class="thin s2"/>
<path d="M240 40 L230 40 L230 30" class="thin s3"/>
<path d="M230 230 L230 220 L240 220" class="thin s4"/>
<path d="M40 220 L50 220 L50 230" class="thin s5"/>
<path d="M123.6 35.1 L118.4 43.7 L109.9 38.6" class="thin s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle B=90^\circ$; ধরি $BC=a$, $AC=b$, $AB=c$। প্রমাণ করতে হবে যে, $b^2=c^2+a^2$।

**অঙ্কন:** $a+c$ বাহুবিশিষ্ট একটি বর্গ আঁকি। চিত্রের মতো তার চার কোণে $\triangle ABC$-এর সর্বসম চারটি ত্রিভুজ বসাই।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. মাঝের চতুর্ভুজের প্রতিটি বাহু $b$ | প্রতিটি বাহু একটি সমকোণী ত্রিভুজের অতিভুজ |
| ২. এর প্রতিটি কোণ $=180^\circ-(\angle A+\angle C)$ $=180^\circ-90^\circ=90^\circ$ | বড় বর্গের বাহুর ওপর তিনটি কোণ মিলে এক সরল কোণ; দুই পাশের দুটি $\angle A$ ও $\angle C$-এর সমান, আর $\angle A+\angle C=90^\circ$ |
| ৩. $\therefore$ মাঝের চতুর্ভুজটি বর্গ, ক্ষেত্রফল $b^2$ | ধাপ ১ ও ২ |
| ৪. $(a+c)^2=4\times\dfrac12ac+b^2$ | বড় বর্গ $=$ চারটি ত্রিভুজ $+$ মাঝের বর্গ |
| ৫. $a^2+2ac+c^2=2ac+b^2$ | বর্গের সূত্র |
| ৬. $\therefore b^2=c^2+a^2$, অর্থাৎ $AC^2=AB^2+BC^2$ | উভয় পক্ষ থেকে $2ac$ বিয়োগ করে **(প্রমাণিত)** |

::: cards যেটি অজানা, সেটির সূত্র
- **অতিভুজ অজানা**
  $AC=\sqrt{AB^2+BC^2}$; দুই বর্গ **যোগ** করো।
- **লম্ব $AB$ অজানা**
  $AB=\sqrt{AC^2-BC^2}$; অতিভুজের বর্গ থেকে **বিয়োগ** করো।
- **ভূমি $BC$ অজানা**
  $BC=\sqrt{AC^2-AB^2}$; এখানেও **বিয়োগ**।
:::

::: example অতিরিক্ত উদাহরণ: অতিভুজ নির্ণয়
$\triangle ABC$-এ $\angle B=90^\circ$, $AB=3$ সেমি ও $BC=4$ সেমি। $AC$ নির্ণয় করো।

::: sol
$$\begin{aligned}
AC^2 &= AB^2+BC^2 \\
&= 3^2+4^2 \\
&= 9+16 = 25 \\
\therefore\ AC &= \sqrt{25}=5
\end{aligned}$$
উপপাদ্য ১৩ দিয়েও মিলিয়ে নাও: $3+4=7>5$, তাই ত্রিভুজটি সম্ভব।

**উত্তর:** $5$ সেমি
:::
:::

::: example অতিরিক্ত উদাহরণ: দেয়ালে হেলানো মই
$10$ মিটার লম্বা একটি মইয়ের গোড়া খাড়া দেয়াল থেকে $6$ মিটার দূরে। মইটির মাথা দেয়ালের কত উঁচুতে ঠেকেছে?

::: sol
::: fig চিত্র: দেয়াল $AB$, মই $AC$
<svg viewBox="0 0 250 250" width="200">
<line x1="60" y1="30" x2="60" y2="220" class="thick"/>
<line x1="30" y1="220" x2="230" y2="220" class=""/>
<line x1="60" y1="60" x2="180" y2="220" class="thick hl"/>
<path d="M60 208 L72 208 L72 220" class="thin"/>
<text x="46" y="64" class="lbl" text-anchor="middle">A</text>
<text x="46" y="238" class="lbl" text-anchor="middle">B</text>
<text x="186" y="238" class="lbl" text-anchor="middle">C</text>
<text x="132" y="134" class="bn" text-anchor="start">10 মি</text>
<text x="120" y="240" class="bn" text-anchor="middle">6 মি</text>
<text x="44" y="146" class="num b tB" text-anchor="middle">?</text>
</svg>
:::

দেয়াল মাটির ওপর লম্ব, তাই $\angle B=90^\circ$ এবং মই $AC$ হলো অতিভুজ।
$$\begin{aligned}
AB^2 &= AC^2-BC^2 \\
&= 10^2-6^2 \\
&= 100-36 = 64 \\
\therefore\ AB &= \sqrt{64}=8
\end{aligned}$$

**উত্তর:** $8$ মিটার উঁচুতে
:::
:::

::: tip চেনা তিনটি সংখ্যা
$(3,4,5)$, $(5,12,13)$ ও $(8,15,17)$ মনে রাখো। এদের গুণিতকও চলে: $(3,4,5)$-কে $2$ দিয়ে গুণ করলে $(6,8,10)$, যা ওপরের মইয়ের অঙ্কে এসেছে।
:::

::: warn
- $AC^2=AB^2+BC^2$ থেকে $AC=AB+BC$ লেখা **ভুল**। $3$-$4$-$5$ ত্রিভুজে $3+4=7$, কিন্তু অতিভুজ $5$।
- সূত্রটি কেবল সমকোণী ত্রিভুজে খাটে, আর একা থাকে সব সময় *অতিভুজের* বর্গ, অর্থাৎ সমকোণের বিপরীত বাহুর বর্গ।
:::
