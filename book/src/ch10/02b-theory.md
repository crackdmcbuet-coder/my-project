### দুই পর্যবেক্ষণ বিন্দুর অঙ্ক

::: concept গোড়া পর্যন্ত যাওয়া না গেলে
গোড়ার দূরত্ব জানা না থাকলে একটি কোণ দিয়ে উচ্চতা বেরোয় না, কারণ তখন $h$ ও $x$ দুটিই অজানা। উপায় হলো আরেকটি জায়গা থেকে কোণ মাপা। দুটি কোণ দুটি সমীকরণ দেয়, আর দুই জায়গার মাঝের দূরত্বটি মাটিতেই মাপা যায়।

কাছ থেকে উঁচু জিনিস দেখতে মাথা বেশি তুলতে হয়, দূর থেকে কম। তাই পিছিয়ে গেলে উন্নতি কোণ কমে, এগিয়ে গেলে বাড়ে।
:::

::: steps দুই বিন্দুর পদ্ধতি
1. **দুটি অজানা ধরো:** উচ্চতা $h$, আর কাছের বিন্দু থেকে গোড়ার দূরত্ব $x$।
2. **কাছের ত্রিভুজ:** বড় কোণের $\tan$ থেকে $x$-কে $h$ দিয়ে প্রকাশ করো।
3. **দূরের ত্রিভুজ:** ভূমি $x+$ (পিছিয়ে যাওয়া দূরত্ব) ধরে ছোট কোণের $\tan$ লেখো।
4. **$x$ সরাও:** প্রথম সমীকরণের $x$ দ্বিতীয়টিতে বসিয়ে $h$ বের করো।
:::

::: example উদাহরণ ৫
ভূতলের একটি স্থান থেকে একটি দালানের ছাদের একটি বিন্দুর উন্নতি কোণ $60^\circ$। সেখান থেকে $42$ মিটার পিছিয়ে গেলে ওই বিন্দুর উন্নতি কোণ হয় $45^\circ$। দালানের উচ্চতা কত?

::: sol
ধরি, দালানের উচ্চতা $AB=h$ মিটার এবং $BC=x$ মিটার। $\angle ACB=60^\circ$, $\angle ADB=45^\circ$, $CD=42$ মিটার। তাহলে $BD=(x+42)$ মিটার।

::: fig চিত্র: প্রথম স্থান $C$, পিছিয়ে দ্বিতীয় স্থান $D$; $CD=42$ মিটার
<svg viewBox="0 0 370 292" width="330" class="anim">
<rect x="250" y="50" width="40" height="200" class="fillA thin s1"/>
<line x1="25" y1="250" x2="320" y2="250" pathLength="1" class="draw thin s1"/>
<line x1="250" y1="250" x2="250" y2="50" pathLength="1" class="draw s1"/>
<text x="250" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="254" y="268" class="lbl s1" text-anchor="middle">B</text>
<line x1="134.5" y1="250" x2="250" y2="50" pathLength="1" class="draw aux s2"/>
<text x="134.5" y="268" class="lbl s2" text-anchor="middle">C</text>
<path d="M 162.5 250 A 28 28 0 0 0 148.5 225.8" class="arc s2"/>
<text x="174.4" y="232" class="num s2" text-anchor="middle">60°</text>
<path d="M 239 250 L 239 239 L 250 239" class="thin s2"/>
<text x="194" y="270" class="bn s2" text-anchor="middle"><tspan class="lbl">x</tspan></text>
<line x1="134.5" y1="250" x2="50" y2="250" pathLength="1" class="draw hl s3"/>
<text x="46" y="268" class="lbl s3" text-anchor="middle">D</text>
<text x="92" y="270" class="bn tB s3" text-anchor="middle">42 মিটার</text>
<line x1="50" y1="250" x2="250" y2="50" pathLength="1" class="draw hl s4"/>
<path d="M 82 250 A 32 32 0 0 0 72.6 227.4" class="arc s4"/>
<text x="98" y="235.1" class="num s4" text-anchor="middle">45°</text>
<text x="300" y="155" class="bn s5" text-anchor="start"><tspan class="lbl">h</tspan> মিটার</text>
<circle cx="250" cy="50" r="2.5" class="dot"/>
<circle cx="250" cy="250" r="2.5" class="dot"/>
<circle cx="134.5" cy="250" r="2.5" class="dot"/>
<circle cx="50" cy="250" r="2.5" class="dot"/>
</svg>
:::


সমকোণী $\triangle ABC$-এ,

$$\tan60^\circ=\frac{AB}{BC}\;\Rightarrow\;\sqrt3=\frac hx\;\Rightarrow\; x=\frac{h}{\sqrt3}\quad\ldots(1)$$

সমকোণী $\triangle ABD$-এ,

$$\tan45^\circ=\frac{AB}{BD}\;\Rightarrow\;1=\frac{h}{x+42}\;\Rightarrow\; h=x+42\quad\ldots(2)$$

সমীকরণ (1) থেকে $x$-এর মান (2)-এ বসিয়ে,

$$\begin{aligned}
h &= \frac{h}{\sqrt3}+42 \\
\sqrt3\,h &= h+42\sqrt3 \qquad[\text{উভয়পক্ষকে }\sqrt3\text{ দিয়ে গুণ করে}] \\
(\sqrt3-1)h &= 42\sqrt3 \\
h &= \frac{42\sqrt3}{\sqrt3-1}
\end{aligned}$$

হর মূলদ করতে লব ও হরকে $(\sqrt3+1)$ দিয়ে গুণ করি:

$$\begin{aligned}
h &= \frac{42\sqrt3(\sqrt3+1)}{(\sqrt3)^2-1^2} \\
&= \frac{42(3+\sqrt3)}{2} \\
&= 21(3+\sqrt3) \approx 99.373
\end{aligned}$$

**উত্তর:** দালানটির উচ্চতা $99.37$ মিটার (প্রায়)।
:::
:::

::: warn
- $42$ মিটার হলো $CD$, গোড়া থেকে দূরত্ব $BD$ নয়। দূরের ত্রিভুজের ভূমি $x+42$।
- $\sqrt3\approx1.73$ নিয়ে সরাসরি ভাগ করলে $h\approx99.53$ আসে, যা সঠিক মান $99.37$ থেকে সরে যায়। আগে হর মূলদ করো, তারপর $\sqrt3\approx1.73205$ বসাও।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২০২)
দুটি কিলোমিটার পোস্টের মাঝের কোনো স্থানের উপরে একটি বেলুন উড়ছে। বেলুন থেকে পোস্ট দুটির অবনতি কোণ যথাক্রমে $30^\circ$ ও $60^\circ$ হলে, বেলুনটির উচ্চতা মিটারে নির্ণয় করো।

::: sol
::: fig চিত্র: পোস্ট $P$ ও $Q$, বেলুন $A$; $PQ=1000$ মিটার
<svg viewBox="0 0 430 262" width="340" class="anim">
<line x1="40" y1="215" x2="374.9" y2="215" pathLength="1" class="draw s1"/>
<text x="32" y="234" class="lbl s1" text-anchor="middle">P</text>
<text x="380.9" y="234" class="lbl s1" text-anchor="middle">Q</text>
<text x="190" y="250" class="bn s1" text-anchor="middle">1000 মিটার</text>
<ellipse cx="291.1" cy="42" rx="21" ry="26" class="fillB sB s2"/>
<text x="318.1" y="62" class="lbl s2" text-anchor="middle">A</text>
<line x1="70" y1="70" x2="410" y2="70" class="dash aux s3"/>
<text x="60" y="75" class="lbl s3" text-anchor="middle">E</text>
<text x="420" y="75" class="lbl s3" text-anchor="middle">F</text>
<line x1="291.1" y1="70" x2="40" y2="215" pathLength="1" class="draw hl s4"/>
<line x1="291.1" y1="70" x2="374.9" y2="215" pathLength="1" class="draw aux s5"/>
<path d="M 235.1 70 A 56 56 0 0 0 242.6 98" class="arc s4"/>
<text x="219.7" y="94.2" class="num s4" text-anchor="middle">30°</text>
<path d="M 321.1 70 A 30 30 0 0 1 306.1 96" class="arc s5"/>
<text x="332.7" y="99" class="num s5" text-anchor="middle">60°</text>
<path d="M 88 215 A 48 48 0 0 0 81.6 191" class="arc s6"/>
<text x="103.8" y="202.9" class="num s6" text-anchor="middle">30°</text>
<path d="M 354.9 215 A 20 20 0 0 1 364.9 197.7" class="arc s6"/>
<text x="342.8" y="201.5" class="num s6" text-anchor="middle">60°</text>
<line x1="291.1" y1="70" x2="291.1" y2="215" pathLength="1" class="draw thick s6"/>
<path d="M 280.1 215 L 280.1 204 L 291.1 204" class="thin s6"/>
<text x="291.1" y="234" class="lbl s6" text-anchor="middle">B</text>
<text x="283.1" y="165" class="bn s6" text-anchor="end"><tspan class="lbl">h</tspan></text>
<circle cx="40" cy="215" r="2.5" class="dot"/>
<circle cx="374.9" cy="215" r="2.5" class="dot"/>
<circle cx="291.1" cy="70" r="2.5" class="dot"/>
<circle cx="291.1" cy="215" r="2.5" class="dot"/>
</svg>
:::

প্রশ্নে পোস্ট দুটির দূরত্ব আলাদা করে বলা নেই। পোস্ট দুটি পাশাপাশি ধরে নিলে তাদের দূরত্ব $1$ কিলোমিটার, অর্থাৎ $PQ=1000$ মিটার। ধরি, বেলুন $A$-এর উচ্চতা $AB=h$ মিটার; $B$ বিন্দু $P$ ও $Q$-এর মাঝে।

ভূমির সমান্তরাল রেখা $EF\parallel PQ$, তাই একান্তর কোণ থেকে $\angle APB=\angle EAP=30^\circ$ এবং $\angle AQB=\angle FAQ=60^\circ$।

$$\begin{aligned}
\triangle APB\text{-এ }\ \tan30^\circ=\frac{h}{PB} &\;\Rightarrow\; \frac{1}{\sqrt3}=\frac{h}{PB} \;\Rightarrow\; PB=\sqrt3\,h \\
\triangle AQB\text{-এ }\ \tan60^\circ=\frac{h}{QB} &\;\Rightarrow\; \sqrt3=\frac{h}{QB} \;\Rightarrow\; QB=\frac{h}{\sqrt3}
\end{aligned}$$

এবার $PB+QB=PQ$, তাই

$$\begin{aligned}
\sqrt3\,h+\frac{h}{\sqrt3} &= 1000 \\
3h+h &= 1000\sqrt3 \qquad[\text{উভয়পক্ষকে }\sqrt3\text{ দিয়ে গুণ করে}] \\
h &= \frac{1000\sqrt3}{4}=250\sqrt3 \approx 433.013
\end{aligned}$$

**উত্তর:** বেলুনটির উচ্চতা $433.01$ মিটার (প্রায়)।
:::
:::

::: compare দুই বিন্দু একই পাশে, নাকি দুই পাশে
| বিষয় | একই পাশে (উদাহরণ ৫) | দুই পাশে (বেলুনের কাজ) |
|---|---|---|
| জানা দূরত্ব | দুই ভূমির **বিয়োগফল** | দুই ভূমির **যোগফল** |
| সমীকরণ | $BD-BC=42$ | $PB+QB=1000$ |
| $h$ দিয়ে | $h-\dfrac{h}{\sqrt3}=42$ | $\sqrt3\,h+\dfrac{h}{\sqrt3}=1000$ |
:::

### ভাঙা খুঁটি বা গাছের অঙ্ক

::: concept ভাঙা অংশই অতিভুজ
খুঁটি ভেঙে মাথাটি মাটিতে ঠেকল, কিন্তু ভাঙা জায়গায় দুই অংশ লেগে রইল। তখন দণ্ডায়মান অংশ, মাটি ও ভাঙা অংশ মিলে একটি সমকোণী ত্রিভুজ হয়। ভাঙা অংশের দৈর্ঘ্য বদলায় না, তাই

$$\text{পুরো দৈর্ঘ্য}=\text{দণ্ডায়মান অংশ}+\text{ভাঙা অংশ (অতিভুজ)}$$
:::

::: example উদাহরণ ৬
একটি খুঁটি এমনভাবে ভেঙে গেল যে, তার অবিচ্ছিন্ন ভাঙা অংশ দণ্ডায়মান অংশের সাথে $30^\circ$ কোণ তৈরি করে খুঁটির গোড়া থেকে $10$ মিটার দূরে মাটি স্পর্শ করে। খুঁটির সম্পূর্ণ দৈর্ঘ্য কত?

::: sol
::: fig চিত্র: ভাঙার আগে $AC$, ভাঙার পরে $CD$; তাই $CD=AC$
<svg viewBox="0 0 340 355" width="280" class="anim">
<line x1="60" y1="320" x2="250" y2="320" pathLength="1" class="draw thin s1"/>
<line x1="200" y1="320" x2="200" y2="181.4" pathLength="1" class="draw thick s1"/>
<text x="206" y="340" class="lbl s1" text-anchor="middle">B</text>
<text x="212" y="186.4" class="lbl s1" text-anchor="middle">C</text>
<line x1="200" y1="181.4" x2="200" y2="21.4" class="dash s1"/>
<text x="212" y="27.4" class="lbl s1" text-anchor="middle">A</text>
<path d="M 200 21.4 A 160 160 0 0 0 120 320" class="thin dash sD s2"/>
<line x1="200" y1="181.4" x2="120" y2="320" pathLength="1" class="draw thick hl s3"/>
<text x="110" y="340" class="lbl s3" text-anchor="middle">D</text>
<text x="152" y="342" class="bn s3" text-anchor="middle">10 মিটার</text>
<path d="M 180 216.1 A 40 40 0 0 0 200 221.4" class="arc s4"/>
<text x="185" y="242.5" class="num s4" text-anchor="middle">30°</text>
<path d="M 189 320 L 189 309 L 200 309" class="thin s4"/>
<text x="210" y="262" class="bn tA s5" text-anchor="start"><tspan class="lbl">x</tspan> মিটার</text>
<text x="146" y="232" class="bn tB s5" text-anchor="end"><tspan class="lbl">h − x</tspan></text>
<line x1="285" y1="21.4" x2="285" y2="320" class="arrow2 thin s5"/>
<text x="293" y="176" class="bn s5" text-anchor="start"><tspan class="lbl">h</tspan></text>
<circle cx="200" cy="21.4" r="2.5" class="dot"/>
<circle cx="200" cy="320" r="2.5" class="dot"/>
<circle cx="200" cy="181.4" r="2.5" class="dot"/>
<circle cx="120" cy="320" r="2.5" class="dot"/>
</svg>
:::

ধরি, সম্পূর্ণ দৈর্ঘ্য $AB=h$ মিটার এবং খুঁটিটি $C$ বিন্দুতে $BC=x$ মিটার উচ্চতায় ভেঙেছে। ভাঙা অংশ $CD=AC=(h-x)$ মিটার, $BD=10$ মিটার, $\angle BCD=30^\circ$।

কোণটি $C$-তে, তাই এর লম্ব (বিপরীত বাহু) $BD$ এবং ভূমি (সন্নিহিত বাহু) $BC$।

**দণ্ডায়মান অংশ:**

$$\begin{aligned}
\tan30^\circ &= \frac{BD}{BC} \\
\frac{1}{\sqrt3} &= \frac{10}{x} \\
x &= 10\sqrt3
\end{aligned}$$

**ভাঙা অংশ:**

$$\begin{aligned}
\sin30^\circ &= \frac{BD}{CD} \\
\frac12 &= \frac{10}{h-x} \\
h-x &= 20
\end{aligned}$$

**সম্পূর্ণ দৈর্ঘ্য:**

$$h=20+x=20+10\sqrt3\approx37.321$$

**উত্তর:** খুঁটির সম্পূর্ণ দৈর্ঘ্য $37.32$ মিটার (প্রায়)।
:::
:::

প্রশ্নে কোণটি "দণ্ডায়মান অংশের সাথে" না হয়ে "ভূমির সাথে"ও হতে পারে। তখন কোণটি $C$ থেকে সরে $D$-তে চলে যায়, আর উত্তর একেবারে বদলে যায়।

::: example অতিরিক্ত উদাহরণ: কোণটি ভূমির সাথে
উদাহরণ ৬-এর খুঁটির ভাঙা অংশ যদি **ভূমির সাথে** $30^\circ$ কোণ করে গোড়া থেকে $10$ মিটার দূরে মাটি স্পর্শ করত, তাহলে সম্পূর্ণ দৈর্ঘ্য কত হতো?

::: sol
এবার $\angle BDC=30^\circ$। এই কোণের লম্ব $BC$, ভূমি $BD=10$ মিটার, অতিভুজ $CD$।

$$\begin{aligned}
\tan30^\circ=\frac{BC}{BD} &\;\Rightarrow\; BC=\frac{10}{\sqrt3} \\
\cos30^\circ=\frac{BD}{CD} &\;\Rightarrow\; CD=10\times\frac{2}{\sqrt3}=\frac{20}{\sqrt3}
\end{aligned}$$

$$\text{সম্পূর্ণ দৈর্ঘ্য}=\frac{10}{\sqrt3}+\frac{20}{\sqrt3}=\frac{30}{\sqrt3}=10\sqrt3\approx17.321$$

**উত্তর:** $17.32$ মিটার (প্রায়), যেখানে উদাহরণ ৬-এ ছিল $37.32$ মিটার।

::: fig চিত্র: একই $30^\circ$, একই $10$ মিটার, কিন্তু কোণের জায়গা আলাদা (একই স্কেলে আঁকা)
<svg viewBox="0 0 430 372" width="370" class="anim">
<line x1="27" y1="320" x2="175" y2="320" pathLength="1" class="draw thin s1"/>
<line x1="135" y1="320" x2="135" y2="181.4" pathLength="1" class="draw thick s1"/>
<line x1="135" y1="181.4" x2="135" y2="21.4" class="dash s1"/>
<line x1="135" y1="181.4" x2="55" y2="320" pathLength="1" class="draw thick hl s2"/>
<path d="M 125 320 L 125 310 L 135 310" class="thin s2"/>
<text x="147" y="27.4" class="lbl s1" text-anchor="middle">A</text>
<text x="147" y="186.4" class="lbl s1" text-anchor="middle">C</text>
<text x="143" y="338" class="lbl s1" text-anchor="middle">B</text>
<text x="49" y="338" class="lbl s2" text-anchor="middle">D</text>
<text x="97" y="338" class="bn small s2" text-anchor="middle">10 মিটার</text>
<path d="M 115 216.1 A 40 40 0 0 0 135 221.4" class="arc s2"/>
<text x="119" y="243.4" class="num s2" text-anchor="middle">30°</text>
<text x="101" y="363" class="bn tA s2" text-anchor="middle">দণ্ডায়মান অংশের সাথে</text>
<line x1="237" y1="320" x2="385" y2="320" pathLength="1" class="draw thin s3"/>
<line x1="345" y1="320" x2="345" y2="273.8" pathLength="1" class="draw thick s3"/>
<line x1="345" y1="273.8" x2="345" y2="181.4" class="dash s3"/>
<line x1="345" y1="273.8" x2="265" y2="320" pathLength="1" class="draw thick hl s4"/>
<path d="M 335 320 L 335 310 L 345 310" class="thin s4"/>
<text x="357" y="187.4" class="lbl s3" text-anchor="middle">A</text>
<text x="357" y="278.8" class="lbl s3" text-anchor="middle">C</text>
<text x="353" y="338" class="lbl s3" text-anchor="middle">B</text>
<text x="259" y="338" class="lbl s4" text-anchor="middle">D</text>
<text x="307" y="338" class="bn small s4" text-anchor="middle">10 মিটার</text>
<path d="M 291 320 A 26 26 0 0 0 287.5 307" class="arc s4"/>
<text x="308" y="314" class="num s4" text-anchor="middle">30°</text>
<text x="311" y="363" class="bn tB s4" text-anchor="middle">ভূমির সাথে</text>
</svg>
:::
:::
:::

::: compare কোণ কোথায়, তা দেখে সূত্র
| বিষয় | দণ্ডায়মান অংশের সাথে $\theta$ | ভূমির সাথে $\theta$ |
|---|---|---|
| কোণের শীর্ষ | ভাঙার বিন্দু $C$ | মাটির স্পর্শবিন্দু $D$ |
| $\theta$-এর বিপরীত বাহু | $BD$ (মাটির দূরত্ব) | $BC$ (দণ্ডায়মান অংশ) |
| দণ্ডায়মান অংশ $BC$ | $\tan\theta=\dfrac{BD}{BC}$ | $\tan\theta=\dfrac{BC}{BD}$ |
| ভাঙা অংশ $CD$ | $\sin\theta=\dfrac{BD}{CD}$ | $\cos\theta=\dfrac{BD}{CD}$ |
:::

::: tip
সম্পূর্ণ দৈর্ঘ্য দেওয়া থাকলে দণ্ডায়মান অংশ $x$ ধরলে ভাঙা অংশ হবে (সম্পূর্ণ দৈর্ঘ্য $-\;x$)। ত্রিভুজের বাহু দুটি তখন সরাসরি $x$ দিয়ে লেখা যায়, $\sin$ বা $\cos$-এর একটিমাত্র সমীকরণেই অঙ্ক শেষ।
:::
