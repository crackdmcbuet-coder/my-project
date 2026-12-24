::: q ৯
প্রমাণ করো যে, ত্রিভুজের একটি বাহু বর্ধিত করলে যে বহিঃস্থ কোণ উৎপন্ন হয়, তা বিপরীত অন্তঃস্থ কোণদ্বয়ের সমষ্টির সমান।
:::
::: sol
::: fig চিত্র: বহিঃস্থ $\angle ACD$ দুই ভাগ হয়েছে; $CE\parallel BA$
<svg viewBox="0 0 360 215" width="340" class="anim">
<polygon points="100,40 40,180 210,180" class="fillA"/>
<line x1="210" y1="180" x2="330" y2="180" class="arrow s1"/>
<text x="330" y="202" class="lbl s1" text-anchor="middle">D</text>
<text x="100" y="32" class="lbl" text-anchor="middle">A</text>
<text x="30" y="200" class="lbl" text-anchor="middle">B</text>
<text x="210" y="202" class="lbl" text-anchor="middle">C</text>
<line x1="210" y1="180" x2="258" y2="68" pathLength="1" class="aux draw s2"/>
<text x="264" y="61" class="lbl s2" text-anchor="middle">E</text>
<path d="M 91.3 60.2 A 22 22 0 0 0 113.6 57.3" pathLength="1" class="arc draw s3"/>
<path d="M 193.9 159.6 A 26 26 0 0 1 220.2 156.1" pathLength="1" class="arc draw s3"/>
<text x="104" y="79" class="num tB s3" text-anchor="middle">1</text>
<text x="213" y="147" class="num tB s3" text-anchor="middle">1</text>
<path d="M 50.2 156.1 A 26 26 0 0 1 66 180" pathLength="1" class="arc sD draw s4"/>
<path d="M 221.8 152.4 A 30 30 0 0 1 240 180" pathLength="1" class="arc sD draw s4"/>
<text x="75" y="170" class="num tD s4" text-anchor="middle">2</text>
<text x="249" y="167" class="num tD s4" text-anchor="middle">2</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এর $BC$ বাহুকে $D$ পর্যন্ত বর্ধিত করায় বহিঃস্থ $\angle ACD$ উৎপন্ন হয়েছে। এর বিপরীত অন্তঃস্থ কোণ দুটি $\angle BAC$ ও $\angle ABC$। প্রমাণ করতে হবে যে, $\angle ACD=\angle BAC+\angle ABC$।

**অঙ্কন:** $C$ বিন্দু দিয়ে $BA$ রেখার সমান্তরাল $CE$ রশ্মি আঁকি, যেন $E$ ও $A$ বিন্দু $BD$-এর একই পাশে থাকে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAC=\angle ACE$ (চিত্রে $1$ চিহ্নিত) | $BA\parallel CE$, $AC$ ছেদক; একান্তর কোণ সমান |
| ২. $\angle ABC=\angle ECD$ (চিত্রে $2$ চিহ্নিত) | $BA\parallel CE$, $BD$ ছেদক; অনুরূপ কোণ সমান |
| ৩. $\angle BAC+\angle ABC=\angle ACE+\angle ECD$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\angle ACE+\angle ECD=\angle ACD$ | $CE$ রশ্মি $\angle ACD$-এর ভেতরে |
| ৫. $\therefore\angle ACD=\angle BAC+\angle ABC$ | ধাপ ৩ ও ৪ থেকে **(প্রমাণিত)** |

::: tip মিলিয়ে দেখার আরেক পথ
$\angle ACD+\angle ACB=180^\circ$ (রৈখিক যুগল) এবং $\angle BAC+\angle ABC+\angle ACB=180^\circ$ (উপপাদ্য ৪)। দুটির ডানপক্ষ সমান; উভয় বামপক্ষ থেকে $\angle ACB$ বাদ দিলে একই ফল পাওয়া যায়।
:::
:::

::: q ১০
প্রমাণ করো যে, ত্রিভুজের যেকোনো দুই বাহুর অন্তর তার তৃতীয় বাহু অপেক্ষা ক্ষুদ্রতর।
:::
::: sol
::: fig চিত্র: $AD=AC$ কেটে নিলে $AB-AC=BD$ (কমলা অংশ)
<svg viewBox="0 0 330 215" width="310" class="anim">
<polygon points="215,40 45,180 245,180" class="fillA"/>
<text x="215" y="32" class="lbl" text-anchor="middle">A</text>
<text x="35" y="198" class="lbl" text-anchor="middle">B</text>
<text x="255" y="198" class="lbl" text-anchor="middle">C</text>
<circle cx="104.5" cy="131" r="2.5" class="dot s1"/>
<text x="95.5" y="125" class="lbl s1" text-anchor="middle">D</text>
<line x1="162.9" y1="89.4" x2="156.6" y2="81.7" class="s1"/>
<line x1="234.9" y1="109" x2="225.1" y2="111" class="s1"/>
<line x1="45" y1="180" x2="104.5" y2="131" pathLength="1" class="hl thick draw s2"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $ABC$ একটি ত্রিভুজ। প্রমাণ করতে হবে যে, এর যেকোনো দুই বাহুর অন্তর তৃতীয় বাহু অপেক্ষা ক্ষুদ্রতর। ধরি, বাহু দুটি $AB$ ও $AC$ এবং $AB>AC$। তাহলে দেখাতে হবে, $AB-AC<BC$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AC+BC>AB$ | ত্রিভুজের যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বৃহত্তর (উপপাদ্য ১৩) |
| ২. $AC+BC-AC>AB-AC$ | উভয়পক্ষ থেকে $AC$ বিয়োগ করে |
| ৩. $BC>AB-AC$ | সরল করে |
| ৪. $\therefore AB-AC<BC$ | ধাপ ৩ ঘুরিয়ে লিখে |

**অন্য জোড়া বাহুর ক্ষেত্রে:** যে দুই বাহুই নাও, বড়টি থেকে ছোটটি বিয়োগ করলে একই যুক্তি খাটে, কারণ উপপাদ্য ১৩ যেকোনো দুই বাহুর জন্য সত্য। যেমন $BC>AC$ হলে $AC+AB>BC$ থেকে $BC-AC<AB$; আবার $AB>BC$ হলে $BC+AC>AB$ থেকে $AB-BC<AC$।

**বাহু দুটি সমান হলে:** অন্তর $0$, আর তৃতীয় বাহুর দৈর্ঘ্য $0$ অপেক্ষা বড়; তাই উক্তিটি তখনও সত্য।

$\therefore$ ত্রিভুজের যেকোনো দুই বাহুর অন্তর তার তৃতীয় বাহু অপেক্ষা ক্ষুদ্রতর। **(প্রমাণিত)**
:::

::: q ১১
চিত্রে, $ABC$ ত্রিভুজের $\angle B=$ এক সমকোণ এবং $D$, অতিভুজ $AC$-এর মধ্যবিন্দু। প্রমাণ করো যে, $BD=\dfrac{1}{2}AC$।

::: fig চিত্র: প্রশ্নের চিত্র
<svg viewBox="0 0 220 190" width="190">
<line x1="35" y1="20" x2="35" y2="160"/>
<line x1="35" y1="160" x2="185" y2="160"/>
<line x1="35" y1="20" x2="185" y2="160"/>
<line x1="35" y1="160" x2="110" y2="90"/>
<path d="M35 150 L45 150 L45 160" class="thin"/>
<text x="25" y="17" class="lbl" text-anchor="middle">A</text>
<text x="25" y="175" class="lbl" text-anchor="middle">B</text>
<text x="196" y="175" class="lbl" text-anchor="middle">C</text>
<text x="120" y="85" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::
::: sol
**কৌশল:** $BD$-কে দ্বিগুণ করে $BE$ বানাই, তারপর দেখাই $BE=AC$।

::: fig চিত্র: $BD$-কে $E$ পর্যন্ত বর্ধিত করা হয়েছে, $DE=BD$
<svg viewBox="0 0 240 200" width="250" class="anim">
<polygon points="40,30 40,170 190,170" class="fillA"/>
<path d="M40 160 L50 160 L50 170" class="thin"/>
<line x1="40" y1="170" x2="115" y2="100" pathLength="1" class="draw s1"/>
<circle cx="115" cy="100" r="2.5" class="dot s1"/>
<line x1="80.9" y1="61.3" x2="74.1" y2="68.7" class="s1"/>
<line x1="155.9" y1="131.3" x2="149.1" y2="138.7" class="s1"/>
<line x1="115" y1="100" x2="190" y2="30" pathLength="1" class="aux draw s2"/>
<line x1="72.6" y1="132.7" x2="79.4" y2="140" class="s2"/>
<line x1="75.6" y1="130" x2="82.4" y2="137.3" class="s2"/>
<line x1="147.6" y1="62.7" x2="154.4" y2="70" class="s2"/>
<line x1="150.6" y1="60" x2="157.4" y2="67.3" class="s2"/>
<line x1="190" y1="170" x2="190" y2="30" pathLength="1" class="aux draw s3"/>
<path d="M 40 54 A 24 24 0 0 0 57.5 46.4" pathLength="1" class="arc draw s4"/>
<path d="M 190 146 A 24 24 0 0 0 172.5 153.6" pathLength="1" class="arc draw s4"/>
<path d="M180 170 L180 160 L190 160" class="thin s5"/>
<text x="30" y="27" class="lbl" text-anchor="middle">A</text>
<text x="30" y="185" class="lbl" text-anchor="middle">B</text>
<text x="201" y="185" class="lbl" text-anchor="middle">C</text>
<text x="115" y="88" class="lbl s1" text-anchor="middle">D</text>
<text x="200" y="27" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $\triangle ABC$-এ $\angle ABC=$ এক সমকোণ এবং $AD=DC$। প্রমাণ করতে হবে যে, $BD=\dfrac12AC$।

**অঙ্কন:** $BD$-কে $E$ পর্যন্ত বর্ধিত করি যেন $DE=BD$ হয়। $C$, $E$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle CED$-এ $AD=CD$, $BD=ED$ | $D$, $AC$-এর মধ্যবিন্দু; অঙ্কন অনুসারে |
| ২. অন্তর্ভুক্ত $\angle ADB=$ অন্তর্ভুক্ত $\angle CDE$ | বিপ্রতীপ কোণ সমান |
| ৩. $\therefore\triangle ABD\cong\triangle CED$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৪. $\therefore AB=CE$ এবং $\angle BAD=\angle ECD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু ও কোণ |
| ৫. $\therefore AB\parallel CE$ | $AC$ ছেদকের একান্তর $\angle BAC=\angle ECA$ |
| ৬. $\angle ABC+\angle BCE=$ দুই সমকোণ | $AB\parallel CE$, $BC$ ছেদকের একই পাশের অন্তঃস্থ কোণ |
| ৭. $\therefore\angle BCE=$ এক সমকোণ | $\angle ABC=$ এক সমকোণ |

এবার $\triangle ABC$ ও $\triangle ECB$ তুলনা করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ৮. $\triangle ABC$ ও $\triangle ECB$-এ $AB=EC$, $BC=CB$, $\angle ABC=\angle ECB$ | ধাপ ৪; সাধারণ বাহু; উভয়ই সমকোণ |
| ৯. $\therefore\triangle ABC\cong\triangle ECB$, তাই $AC=EB$ | বাহু-কোণ-বাহু উপপাদ্য |
| ১০. $BD=\dfrac12BE$ | অঙ্কন অনুসারে $BD=DE$ |
| ১১. $\therefore BD=\dfrac12AC$ | ধাপ ৯ ও ১০ থেকে **(প্রমাণিত)** |

::: tip মধ্যবিন্দু থেকে তিন শীর্ষ সমদূরে
$AD=DC=\dfrac12AC$, তাই $AD=BD=CD$। অর্থাৎ সমকোণী ত্রিভুজের অতিভুজের মধ্যবিন্দু তিনটি শীর্ষ থেকেই সমান দূরে।
:::
:::

::: q ১২
$\triangle ABC$-এ $AB>AC$ এবং $\angle A$-এর সমদ্বিখণ্ডক $AD$, $BC$ বাহুকে $D$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $\angle ADB$ স্থূলকোণ।
:::
::: sol
::: fig চিত্র: $AB>AC$, $\angle 1=\angle 2$; $\angle ADB$ স্থূলকোণ
<svg viewBox="0 0 320 210" width="310" class="anim">
<polygon points="210,40 45,175 265,175" class="fillA"/>
<line x1="210" y1="40" x2="175.7" y2="175" pathLength="1" class="aux draw s1"/>
<path d="M 188.3 57.7 A 28 28 0 0 0 203.1 67.1" pathLength="1" class="arc draw s2"/>
<path d="M 201.9 72 A 33 33 0 0 0 222.5 70.6" pathLength="1" class="arc draw s2"/>
<text x="188" y="82" class="num tB s2" text-anchor="middle">1</text>
<text x="221" y="91" class="num tB s2" text-anchor="middle">2</text>
<path d="M 180.1 157.6 A 18 18 0 0 0 157.7 175" pathLength="1" class="arc sD draw s3"/>
<text x="210" y="32" class="lbl" text-anchor="middle">A</text>
<text x="35" y="193" class="lbl" text-anchor="middle">B</text>
<text x="275" y="193" class="lbl" text-anchor="middle">C</text>
<text x="175.7" y="197" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $\triangle ABC$-এ $AB>AC$ এবং $AD$, $\angle BAC$-এর সমদ্বিখণ্ডক; অর্থাৎ $\angle BAD=\angle CAD$ (চিত্রে $\angle 1=\angle 2$)। প্রমাণ করতে হবে যে, $\angle ADB$ স্থূলকোণ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACB>\angle ABC$ | $AB>AC$; বৃহত্তর বাহুর বিপরীত কোণ বৃহত্তর (উপপাদ্য ১১) |
| ২. $\angle ADB=\angle ACD+\angle CAD$ | $\triangle ADC$-এর বহিঃস্থ কোণ (অনুসিদ্ধান্ত ২) |
| ৩. $\angle ADC=\angle ABD+\angle BAD$ | $\triangle ABD$-এর বহিঃস্থ কোণ (অনুসিদ্ধান্ত ২) |
| ৪. $\angle ACD+\angle CAD>\angle ABD+\angle BAD$ | ধাপ ১-এর দুই পক্ষে সমান কোণ $\angle CAD=\angle BAD$ যোগ করে |
| ৫. $\therefore\angle ADB>\angle ADC$ | ধাপ ২, ৩ ও ৪ থেকে |
| ৬. $\angle ADB+\angle ADC=$ দুই সমকোণ | $BC$ রেখার $D$ বিন্দুতে $AD$ মিলিত হয়েছে (উপপাদ্য ১) |
| ৭. $\therefore\angle ADB>$ এক সমকোণ | দুই সমকোণ দুটি অসমান ভাগে ভাগ হলে বড় ভাগটি এক সমকোণের বেশি |
| ৮. $\angle ADB<$ দুই সমকোণ | $\angle ADC>0$ এবং ধাপ ৬ |

ধাপ ৭ ও ৮ থেকে, $\angle ADB$ এক সমকোণ অপেক্ষা বড় ও দুই সমকোণ অপেক্ষা ছোট।

$\therefore\angle ADB$ স্থূলকোণ। **(প্রমাণিত)**
:::

::: q ১৩
প্রমাণ করো যে, কোনো রেখাংশের লম্বসমদ্বিখণ্ডকের উপরিস্থিত যেকোনো বিন্দু উক্ত রেখাংশের প্রান্ত বিন্দুদ্বয় হতে সমদূরবর্তী।
:::
::: sol
::: fig চিত্র: $PQ$, $AB$-এর লম্বসমদ্বিখণ্ডক; $C$ তার ওপর যেকোনো বিন্দু
<svg viewBox="0 0 300 250" width="280" class="anim">
<line x1="50" y1="190" x2="250" y2="190" pathLength="1" class="draw s1"/>
<line x1="150" y1="235" x2="150" y2="35" pathLength="1" class="aux draw s2"/>
<path d="M160 190 L160 180 L150 180" class="thin s2"/>
<line x1="100" y1="185" x2="100" y2="195" class="s2"/>
<line x1="200" y1="185" x2="200" y2="195" class="s2"/>
<circle cx="150" cy="80" r="2.5" class="dot s3"/>
<line x1="150" y1="80" x2="50" y2="190" pathLength="1" class="hl draw s4"/>
<line x1="150" y1="80" x2="250" y2="190" pathLength="1" class="hl draw s4"/>
<text x="41" y="207" class="lbl s1" text-anchor="middle">A</text>
<text x="259" y="207" class="lbl s1" text-anchor="middle">B</text>
<text x="139" y="209" class="lbl s2" text-anchor="middle">M</text>
<text x="164" y="79" class="lbl s3" text-anchor="middle">C</text>
<text x="162" y="38" class="lbl s2" text-anchor="middle">P</text>
<text x="162" y="238" class="lbl s2" text-anchor="middle">Q</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $PQ$ রেখা $AB$ রেখাংশের লম্বসমদ্বিখণ্ডক এবং তা $AB$-কে $M$ বিন্দুতে ছেদ করে। অর্থাৎ $AM=BM$ এবং $PQ\perp AB$। $C$, $PQ$-এর ওপর যেকোনো একটি বিন্দু। প্রমাণ করতে হবে যে, $CA=CB$।

**অঙ্কন:** $C,A$ এবং $C,B$ যোগ করি।

**প্রমাণ:** প্রথমে ধরি, $C$ ও $M$ ভিন্ন বিন্দু।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACM$ ও $\triangle BCM$-এ $AM=BM$ | $M$, $AB$-এর মধ্যবিন্দু |
| ২. $CM=CM$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle AMC=$ অন্তর্ভুক্ত $\angle BMC$ | $PQ\perp AB$, তাই উভয়ই এক সমকোণ |
| ৪. $\therefore\triangle ACM\cong\triangle BCM$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore CA=CB$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

আর $C$ যদি $M$ বিন্দুতেই থাকে, তবে $CA=MA=MB=CB$; তখনও উক্তিটি সত্য।

$\therefore$ লম্বসমদ্বিখণ্ডকের উপরিস্থিত যেকোনো বিন্দু রেখাংশের প্রান্ত বিন্দুদ্বয় হতে সমদূরবর্তী। **(প্রমাণিত)**
:::
