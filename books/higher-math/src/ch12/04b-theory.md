### ভেক্টর দিয়ে জ্যামিতি প্রমাণের সাধারণ পদ্ধতি

::: steps যেকোনো প্রমাণের চার ধাপ
1. **নাম দাও:** চিত্র আঁকো, তীর বসাও এবং কয়েকটি মূল ভেক্টর বেছে নাও (যেমন $\overrightarrow{AB}=\underline{a}$), অথবা একটি মূলবিন্দু নিয়ে শীর্ষগুলোর অবস্থান ভেক্টর ধরো।
2. **প্রকাশ করো:** যে রেখাংশ নিয়ে প্রমাণ, তাকে ত্রিভুজবিধি বা "শেষ বিন্দু − শুরুর বিন্দু" নিয়মে ঐ মূল ভেক্টরগুলোর মাধ্যমে লেখো। মধ্যবিন্দু থাকলে $\dfrac12$ বসাও।
3. **সরল করো:** দেওয়া শর্ত (সমান বাহু, সমান্তরাল বাহু) বসিয়ে যোগ-বিয়োগ করো, যতক্ষণ না $\overrightarrow{PQ}=m\overrightarrow{RS}$ ধরনের একটি সম্পর্ক পাও।
4. **ফল পড়ো:** $m$ থেকে একসঙ্গে সমান্তরালতা ও দৈর্ঘ্যের অনুপাত লেখো।
:::

::: compare ভেক্টর সমীকরণ থেকে জ্যামিতির ফল পড়া (ভেক্টরগুলো অশূন্য)
| যা পেলে | দৈর্ঘ্য | দিক ও অবস্থান |
|---|---|---|
| $\overrightarrow{PQ}=\overrightarrow{RS}$ | $PQ=RS$ | সমান্তরাল বা একই রেখায়, দিক একই |
| $\overrightarrow{PQ}=m\overrightarrow{RS}$ | $PQ=\lvert m\rvert\,RS$ | সমান্তরাল বা একই রেখায়; $m<0$ হলে দিক বিপরীত |
| $\overrightarrow{PQ}=m\overrightarrow{PR}$ | $PQ=\lvert m\rvert\,PR$ | $P$, $Q$, $R$ সমরেখ |
:::

::: tip ফল লেখার সময়
- $\overrightarrow{PQ}=\overrightarrow{SR}$ একাই বলে দেয় $PQ$ ও $SR$ **সমান এবং সমান্তরাল**। $P$, $Q$, $R$, $S$ সমরেখ না হলে $PQRS$ সামান্তরিক — দ্বিতীয় জোড়া বাহু আলাদা করে প্রমাণ করতে হয় না।
- $\overrightarrow{PQ}=m\overrightarrow{RS}$ পেলে "সমান্তরাল" লেখার আগে এক লাইনে জানাও যে রেখা দুটি **একই রেখা নয়**।
:::

::: warn সাধারণ ভুল
- **অক্ষরের ক্রম:** $PQRS$ সামান্তরিকের শর্ত $\overrightarrow{PQ}=\overrightarrow{SR}$, $\overrightarrow{PQ}=\overrightarrow{RS}$ **নয়**। চারপাশে ঘুরলে $PQ$ ও $RS$ এর তীর বিপরীতমুখী হয়।
- **শুধু দৈর্ঘ্য থেকে ভেক্টর সমান লেখা:** $AB=CD$ হলেই $\overrightarrow{AB}=\overrightarrow{CD}$ হয় না; দিকও মিলতে হবে।
- **যোগের দৈর্ঘ্য:** $\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{AC}$ থেকে $AB+BC=AC$ লেখা যাবে না। ত্রিভুজের দুই বাহুর যোগফল তৃতীয় বাহুর চেয়ে বড়।
- **$0$ আর $\underline{0}$ গুলিয়ে ফেলা:** ভেক্টরের যোগফল শূন্য হলে $\underline{0}$ লেখো, সংখ্যা $0$ নয়।
:::

### তিনটি জ্যামিতিক উপপাদ্যের ভেক্টর প্রমাণ

::: example উদাহরণ ৩ (ত্রিভুজের মধ্যবিন্দু উপপাদ্য)
ভেক্টরের সাহায্যে প্রমাণ করো যে, ত্রিভুজের যেকোনো দুই বাহুর মধ্যবিন্দুদ্বয়ের সংযোজক রেখাংশ তৃতীয় বাহুর সমান্তরাল ও তার অর্ধেক।

::: sol
**বিশেষ নির্বচন:** $\triangle ABC$ এর $AB$ ও $AC$ বাহুর মধ্যবিন্দু যথাক্রমে $D$ ও $E$। $D$, $E$ যোগ করা হলো। প্রমাণ করতে হবে, $DE\parallel BC$ এবং $DE=\dfrac12BC$।

::: fig চিত্র: $D$ ও $E$ যথাক্রমে $AB$ ও $AC$ এর মধ্যবিন্দু
<svg viewBox="0 0 370 240" width="340" class="anim">
<line x1="150" y1="40" x2="50" y2="210" pathLength="1" class="draw s1 "/>
<line x1="150" y1="40" x2="320" y2="210" pathLength="1" class="draw s1 "/>
<line x1="128" y1="77.4" x2="122" y2="87.6" class="arrow s2"/>
<line x1="187.4" y1="77.4" x2="197.6" y2="87.6" class="arrow s2"/>
<line x1="76" y1="165.8" x2="70" y2="176" class="arrow s2"/>
<line x1="275.8" y1="165.8" x2="286" y2="176" class="arrow s2"/>
<line x1="50" y1="210" x2="320" y2="210" pathLength="1" class="draw s3 aux arrow thick"/>
<circle cx="100" cy="125" r="2.8" class="dot s4"/>
<circle cx="235" cy="125" r="2.8" class="dot s4"/>
<line x1="100" y1="125" x2="235" y2="125" pathLength="1" class="draw s5 hl arrow thick"/>
<text x="150" y="28" class="lbl s1" text-anchor="middle">A</text>
<text x="36" y="222" class="lbl s1" text-anchor="middle">B</text>
<text x="334" y="222" class="lbl s1" text-anchor="middle">C</text>
<text x="84" y="122" class="lbl s4" text-anchor="middle">D</text>
<text x="251" y="122" class="lbl s4" text-anchor="middle">E</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{AB}=2\overrightarrow{AD}$ এবং $\overrightarrow{AC}=2\overrightarrow{AE}$ | $D$, $E$ মধ্যবিন্দু |
| ২. $\overrightarrow{DE}=\overrightarrow{AE}-\overrightarrow{AD}$ | $\triangle ADE$ তে বিয়োগের ত্রিভুজবিধি |
| ৩. $\overrightarrow{BC}=\overrightarrow{AC}-\overrightarrow{AB}$ | $\triangle ABC$ তে বিয়োগের ত্রিভুজবিধি |
| ৪. $\overrightarrow{BC}=2(\overrightarrow{AE}-\overrightarrow{AD})$ | ধাপ ৩ এ ধাপ ১ বসিয়ে $2$ সাধারণ নিয়ে |
| ৫. $\overrightarrow{BC}=2\overrightarrow{DE}$, অর্থাৎ $\overrightarrow{DE}=\dfrac12\overrightarrow{BC}$ | ধাপ ২ থেকে |
| ৬. $\lvert\overrightarrow{DE}\rvert=\dfrac12\lvert\overrightarrow{BC}\rvert$, অর্থাৎ $DE=\dfrac12BC$ | উভয় পক্ষের দৈর্ঘ্য নিয়ে |
| ৭. $DE$ ও $BC$ একই রেখা অথবা সমান্তরাল | ধাপ ৫: একটি অন্যটির স্কেলার গুণিতক |
| ৮. $DE$ ও $BC$ একই রেখা নয় | $AB$ ও $BC$ রেখা শুধু $B$ তে মেলে; $D$ বিন্দু $AB$ এর উপর কিন্তু $B$ নয়, তাই $D$, $BC$ রেখার উপর নেই |
| ৯. $\therefore DE\parallel BC$ এবং $DE=\dfrac12BC$ | ধাপ ৬, ৭, ৮ **(প্রমাণিত)** |
:::
:::

::: tip অবস্থান ভেক্টরে একই প্রমাণ
$A$, $B$, $C$ এর অবস্থান ভেক্টর $\underline{a}$, $\underline{b}$, $\underline{c}$ ধরলে মধ্যবিন্দুর সূত্র থেকে সরাসরি
$$\overrightarrow{DE}=\frac{\underline{a}+\underline{c}}{2}-\frac{\underline{a}+\underline{b}}{2}=\frac{\underline{c}-\underline{b}}{2}=\frac12\overrightarrow{BC}$$
:::

::: example উদাহরণ ৪ (সামান্তরিকের কর্ণ)
ভেক্টর পদ্ধতিতে প্রমাণ করো যে, সামান্তরিকের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে।

::: fig চিত্র: $\overrightarrow{AO}=\underline{a}$, $\overrightarrow{BO}=\underline{b}$, $\overrightarrow{OC}=\underline{c}$, $\overrightarrow{OD}=\underline{d}$
<svg viewBox="0 0 370 226" width="350" class="anim">
<line x1="60" y1="200" x2="240" y2="200" pathLength="1" class="draw s1 "/>
<line x1="130" y1="60" x2="310" y2="60" pathLength="1" class="draw s1 "/>
<line x1="60" y1="200" x2="130" y2="60" pathLength="1" class="draw s2 aux arrow thick"/>
<line x1="240" y1="200" x2="310" y2="60" pathLength="1" class="draw s2 aux arrow thick"/>
<line x1="60" y1="200" x2="185" y2="130" pathLength="1" class="draw s3 arrow hl"/>
<line x1="185" y1="130" x2="130" y2="60" pathLength="1" class="draw s3 arrow sC"/>
<line x1="240" y1="200" x2="185" y2="130" pathLength="1" class="draw s4 arrow sC"/>
<line x1="185" y1="130" x2="310" y2="60" pathLength="1" class="draw s4 arrow hl"/>
<text x="186" y="117" class="lbl s3" text-anchor="middle">O</text>
<text x="130" y="182" class="lbl tB s3" text-anchor="middle"><tspan class="lbl" text-decoration="underline">a</tspan></text>
<text x="150" y="108" class="lbl tC s3" text-anchor="middle"><tspan class="lbl" text-decoration="underline">d</tspan></text>
<text x="202" y="180" class="lbl tC s4" text-anchor="middle"><tspan class="lbl" text-decoration="underline">b</tspan></text>
<text x="238" y="84" class="lbl tB s4" text-anchor="middle"><tspan class="lbl" text-decoration="underline">c</tspan></text>
<text x="46" y="212" class="lbl" text-anchor="middle">A</text>
<text x="254" y="212" class="lbl" text-anchor="middle">B</text>
<text x="324" y="56" class="lbl" text-anchor="middle">C</text>
<text x="116" y="56" class="lbl" text-anchor="middle">D</text>
</svg>
:::

::: sol
**বিশেষ নির্বচন:** $ABCD$ সামান্তরিকের কর্ণ $AC$ ও $BD$ পরস্পরকে $O$ বিন্দুতে ছেদ করেছে। ধরি $\overrightarrow{AO}=\underline{a}$, $\overrightarrow{BO}=\underline{b}$, $\overrightarrow{OC}=\underline{c}$, $\overrightarrow{OD}=\underline{d}$। প্রমাণ করতে হবে, $AO=OC$ এবং $BO=OD$, অর্থাৎ $\lvert\underline{a}\rvert=\lvert\underline{c}\rvert$ ও $\lvert\underline{b}\rvert=\lvert\underline{d}\rvert$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{AD}=\overrightarrow{AO}+\overrightarrow{OD}=\underline{a}+\underline{d}$ | $\triangle AOD$ তে ত্রিভুজবিধি |
| ২. $\overrightarrow{BC}=\overrightarrow{BO}+\overrightarrow{OC}=\underline{b}+\underline{c}$ | $\triangle BOC$ তে ত্রিভুজবিধি |
| ৩. $\overrightarrow{AD}=\overrightarrow{BC}$ | সামান্তরিকের বিপরীত বাহু সমান ও সমান্তরাল |
| ৪. $\underline{a}+\underline{d}=\underline{b}+\underline{c}$ | ধাপ ১, ২, ৩ |
| ৫. $\underline{a}-\underline{c}=\underline{b}-\underline{d}$ | উভয় পক্ষে $-\underline{c}-\underline{d}$ যোগ করে |

এবার দেখাব, ধাপ ৫ এর দুই পাশই শূন্য ভেক্টর।

| ধাপ | যথার্থতা |
|:---|:---|
| ৬. $\underline{a}-\underline{c}$ অশূন্য হলে তার ধারক $AC$ | $\underline{a}$, $\underline{c}$ উভয়ের ধারক $AC$ |
| ৭. $\underline{b}-\underline{d}$ অশূন্য হলে তার ধারক $BD$ | $\underline{b}$, $\underline{d}$ উভয়ের ধারক $BD$ |
| ৮. ধাপ ৫ এর দুই পাশ অশূন্য হতে পারে না | সমান অশূন্য ভেক্টরের ধারক একই বা সমান্তরাল হয়, কিন্তু $AC$ ও $BD$ পরস্পরকে ছেদ করে |
| ৯. $\underline{a}-\underline{c}=\underline{0}$ এবং $\underline{b}-\underline{d}=\underline{0}$ | ধাপ ৫ ও ৮ |
| ১০. $\underline{a}=\underline{c}$ এবং $\underline{b}=\underline{d}$ | ধাপ ৯ |
| ১১. $AO=OC$ এবং $BO=OD$ | সমান ভেক্টরের দৈর্ঘ্য সমান |

$\therefore$ সামান্তরিকের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে। **(প্রমাণিত)**
:::
:::

::: concept ধাপ ৮ এর যুক্তিটা সহজ করে
পূর্ব-পশ্চিম রাস্তায় হেঁটে যে সরণ পাও, উত্তর-দক্ষিণ রাস্তায় হেঁটে সেই একই সরণ পেতে পারো কি? পারো, শুধু তখনই যখন দুই ক্ষেত্রেই তুমি একটুও সরোনি। অসমান্তরাল দুই রেখার উপরের দুটি ভেক্টর সমান হওয়ার একমাত্র উপায়, দুটিই শূন্য ভেক্টর।

প্রতীকে: $\underline{a}$ ও $\underline{b}$ অশূন্য এবং অসমান্তরাল হলে $m\underline{a}=n\underline{b}$ থেকে পাওয়া যায় $m=0$ এবং $n=0$।
:::

::: example উদাহরণ ৫ (চতুর্ভুজের বাহুর মধ্যবিন্দু)
ভেক্টর পদ্ধতিতে প্রমাণ করো যে, কোনো চতুর্ভুজের সন্নিহিত বাহুগুলোর মধ্যবিন্দুর সংযোজক রেখাংশগুলো একটি সামান্তরিক উৎপন্ন করে।

::: sol
**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজের $AB$, $BC$, $CD$, $DA$ বাহুর মধ্যবিন্দু যথাক্রমে $P$, $Q$, $R$, $S$। প্রমাণ করতে হবে, $PQRS$ একটি সামান্তরিক।

ধরি $\overrightarrow{AB}=\underline{a}$, $\overrightarrow{BC}=\underline{b}$, $\overrightarrow{CD}=\underline{c}$, $\overrightarrow{DA}=\underline{d}$।

**অঙ্কন:** $A$, $C$ যোগ করি।

::: fig চিত্র: $ABCD$ যেকোনো চতুর্ভুজ; $P$, $Q$, $R$, $S$ বাহুগুলোর মধ্যবিন্দু
<svg viewBox="0 0 370 262" width="350" class="anim">
<line x1="40" y1="200" x2="250" y2="232" pathLength="1" class="draw s1 "/>
<line x1="250" y1="232" x2="330" y2="90" pathLength="1" class="draw s1 "/>
<line x1="330" y1="90" x2="120" y2="36" pathLength="1" class="draw s1 "/>
<line x1="120" y1="36" x2="40" y2="200" pathLength="1" class="draw s1 "/>
<line x1="90.4" y1="207.7" x2="103" y2="209.6" class="arrow s1"/>
<line x1="269.2" y1="197.9" x2="274" y2="189.4" class="arrow s1"/>
<line x1="279.6" y1="77" x2="267" y2="73.8" class="arrow s1"/>
<line x1="100.8" y1="75.4" x2="96" y2="85.2" class="arrow s1"/>
<circle cx="145" cy="216" r="2.8" class="dot s2"/>
<circle cx="290" cy="161" r="2.8" class="dot s2"/>
<circle cx="225" cy="63" r="2.8" class="dot s2"/>
<circle cx="80" cy="118" r="2.8" class="dot s2"/>
<line x1="40" y1="200" x2="330" y2="90" class="dash aux s3"/>
<line x1="145" y1="216" x2="290" y2="161" pathLength="1" class="draw s4 hl arrow thick"/>
<line x1="80" y1="118" x2="225" y2="63" pathLength="1" class="draw s5 hl arrow thick"/>
<line x1="290" y1="161" x2="225" y2="63" pathLength="1" class="draw s6 sC"/>
<line x1="145" y1="216" x2="80" y2="118" pathLength="1" class="draw s6 sC"/>
<text x="27" y="208" class="lbl s1" text-anchor="middle">A</text>
<text x="256" y="250" class="lbl s1" text-anchor="middle">B</text>
<text x="344" y="92" class="lbl s1" text-anchor="middle">C</text>
<text x="112" y="28" class="lbl s1" text-anchor="middle">D</text>
<text x="145" y="236" class="lbl s2" text-anchor="middle">P</text>
<text x="304" y="169" class="lbl s2" text-anchor="middle">Q</text>
<text x="229" y="52" class="lbl s2" text-anchor="middle">R</text>
<text x="66" y="120" class="lbl s2" text-anchor="middle">S</text>
<text x="82" y="226" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">a</tspan></text>
<text x="280" y="212" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">b</tspan></text>
<text x="282" y="64" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">c</tspan></text>
<text x="80" y="76" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">d</tspan></text>
</svg>
:::

**প্রমাণ:** $P$ ও $Q$ মধ্যবিন্দু বলে $\overrightarrow{PB}=\dfrac12\underline{a}$ এবং $\overrightarrow{BQ}=\dfrac12\underline{b}$।
$$\overrightarrow{PQ}=\overrightarrow{PB}+\overrightarrow{BQ}=\frac12\underline{a}+\frac12\underline{b}=\frac12(\underline{a}+\underline{b}) \qquad\cdots\cdots(1)$$
একইভাবে $\overrightarrow{RD}=\dfrac12\underline{c}$ এবং $\overrightarrow{DS}=\dfrac12\underline{d}$ বলে
$$\overrightarrow{RS}=\overrightarrow{RD}+\overrightarrow{DS}=\frac12(\underline{c}+\underline{d}) \qquad\cdots\cdots(2)$$
চারটি বাহু একই ক্রমে ঘুরলে শুরুর বিন্দু $A$ তেই ফেরা হয়। ত্রিভুজবিধি থেকে
$$\begin{aligned}
(\underline{a}+\underline{b})+(\underline{c}+\underline{d}) &= (\overrightarrow{AB}+\overrightarrow{BC})+(\overrightarrow{CD}+\overrightarrow{DA}) \\
&= \overrightarrow{AC}+\overrightarrow{CA} \\
&= \overrightarrow{AC}-\overrightarrow{AC}=\underline{0}
\end{aligned}$$
$$\therefore\ \underline{a}+\underline{b}=-(\underline{c}+\underline{d}) \qquad\cdots\cdots(3)$$
(1), (2) ও (3) থেকে
$$\begin{aligned}
\overrightarrow{PQ} &= \frac12(\underline{a}+\underline{b})=-\frac12(\underline{c}+\underline{d})=-\overrightarrow{RS}=\overrightarrow{SR}
\end{aligned}$$
$\therefore PQ$ ও $SR$ সমান ও সমান্তরাল।

একইভাবে $\overrightarrow{QR}=\dfrac12(\underline{b}+\underline{c})$ এবং $\overrightarrow{SP}=\dfrac12(\underline{d}+\underline{a})$। চারটির যোগফল $\underline{0}$ বলে $\underline{b}+\underline{c}=-(\underline{d}+\underline{a})$, তাই $\overrightarrow{QR}=-\overrightarrow{SP}=\overrightarrow{PS}$। অর্থাৎ $QR$ ও $PS$ সমান ও সমান্তরাল। $\therefore PQRS$ একটি সামান্তরিক। **(প্রমাণিত)**
:::
:::

::: tip কর্ণ দিয়ে মনে রাখো
$\underline{a}+\underline{b}=\overrightarrow{AC}$, তাই $\overrightarrow{PQ}=\overrightarrow{SR}=\dfrac12\overrightarrow{AC}$; একইভাবে $\overrightarrow{QR}=\overrightarrow{PS}=\dfrac12\overrightarrow{BD}$। অর্থাৎ ভেতরের সামান্তরিকের বাহুগুলো মূল চতুর্ভুজের কর্ণের সমান্তরাল ও অর্ধেক। কর্ণদ্বয়ের দিক ভিন্ন বলে $PQ$ ও $QR$ এক রেখায় পড়ে না, তাই $PQRS$ সত্যিই একটি চতুর্ভুজ।
:::
