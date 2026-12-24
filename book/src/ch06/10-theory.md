## ৬.৮ উপপাদ্যের প্রয়োগ: উদাহরণ

এতক্ষণ উপপাদ্যগুলো একটি একটি করে শিখেছ। এবার একই সমস্যায় কয়েকটি উপপাদ্য মিলিয়ে নতুন কিছু প্রমাণ করবে। উপপাদ্য কাজে লাগিয়ে এমন প্রমাণের সমস্যাকে **অনুশীলনমূলক প্রমাণ** বা রাইডার (rider) বলা হয়।

### কোন লক্ষ্যে কোন উপপাদ্য

::: concept হাতুড়ি না স্ক্রু-ড্রাইভার?
মিস্ত্রি আগে কাজটা দেখেন, তারপর যন্ত্র বাছেন। জ্যামিতিতেও আগে দেখো **কী প্রমাণ করতে হবে**। দুটি বাহু সমান দেখাতে হলে এক রকম উপপাদ্য লাগে, "বৃহত্তর" বা "ক্ষুদ্রতর" দেখাতে হলে আরেক রকম।
:::

::: compare প্রশ্নের শেষ লাইন দেখে উপপাদ্য বাছাই
| যা প্রমাণ করতে হবে | প্রথমে যা ভাববে | উপপাদ্য |
|:---|:---|:---|
| দুটি বাহু বা কোণ সমান | বাহু ও কোণগুলো ধারণ করে এমন দুটি সর্বসম ত্রিভুজ | ৫, ৮, ৯, ১০ |
| একই ত্রিভুজের দুটি কোণ বা বাহু সমান | সমদ্বিবাহু ত্রিভুজ | ৬, ৭ |
| কোণের মাপ বা কোণের যোগফল | তিন কোণের সমষ্টি, বহিঃস্থ কোণ | ৪, অনুসিদ্ধান্ত ২ ও ৪ |
| একটি বাহু বা কোণ আরেকটির চেয়ে বড় | বৃহত্তর বাহুর বিপরীতে বৃহত্তর কোণ ও এর উল্টোটি; বহিঃস্থ কোণ | ১১, ১২, অনুসিদ্ধান্ত ৩ |
| বাহুর **যোগফল** বড়, বা **অন্তর** ছোট | দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়, অন্তর ছোট | ১৩, অনুসিদ্ধান্ত ৫ |
| সমান্তরাল, বা অর্ধেক দৈর্ঘ্য | দুই বাহুর মধ্যবিন্দুর সংযোজক | ১৪ |
| বাহুর বর্গের সম্পর্ক | সমকোণী ত্রিভুজ | ১৫ |
:::

::: formula অসমতা নিয়ে তিনটি নিয়ম
এই নিয়মগুলো উদাহরণ ২ ও তার পরের অসমতার প্রমাণে লাগবে।

- **যোগ করা যায়:** $a>b$ এবং $c>d$ হলে $a+c>b+d$।
- **একই রাশি বাদ দেওয়া যায়:** $a+k>b+k$ হলে $a>b$।
- **ধনাত্মক সংখ্যা দিয়ে ভাগ করা যায়:** $2a>2b$ হলে $a>b$।
:::

::: warn দুটি অসমতা বিয়োগ কোরো না
$a>b$ এবং $c>d$ থেকে $a-c>b-d$ লেখা যায় না। যেমন $5>4$ এবং $4>1$, কিন্তু $5-4=1$ আর $4-1=3$; $1>3$ মিথ্যা।
:::

### সমদ্বিবাহু ত্রিভুজের বাহু বাড়িয়ে

::: example উদাহরণ ১
$\triangle ABC$-এ $AB=AC$। $BA$-কে $D$ পর্যন্ত এমনভাবে বর্ধিত করা হলো যেন $AD=AC$ হয়। $C$, $D$ যোগ করা হলো।

(ক) তথ্য অনুযায়ী চিত্র আঁকো।

(খ) প্রমাণ করো যে, $BC+CD>2AC$।

(গ) প্রমাণ করো যে, $\angle BCD=$ এক সমকোণ।

::: sol
**(ক)** $BC$ ভূমির ওপর সমদ্বিবাহু $\triangle ABC$ আঁকি। $BA$ রেখাংশকে $A$-এর দিকে বাড়িয়ে $AC$-এর সমান করে $AD$ কেটে নিই। শেষে $C$, $D$ যোগ করি।

::: fig চিত্র: উদাহরণ ১; সমান বাহুগুলোতে একই দাগ
<svg viewBox="0 0 260 270" width="230" class="anim">
<line x1="50" y1="240" x2="200" y2="240" pathLength="1" class="draw s1"/>
<line x1="50" y1="240" x2="125" y2="140" pathLength="1" class="draw s2"/>
<line x1="125" y1="140" x2="200" y2="240" pathLength="1" class="draw s2"/>
<line x1="83.5" y1="187" x2="91.5" y2="193" class="s2"/>
<line x1="158.5" y1="193" x2="166.5" y2="187" class="s2"/>
<text x="111" y="138" class="lbl s2" text-anchor="middle">A</text>
<text x="38" y="252" class="lbl s1" text-anchor="middle">B</text>
<text x="213" y="252" class="lbl s1" text-anchor="middle">C</text>
<line x1="125" y1="140" x2="200" y2="40" pathLength="1" class="draw aux s3"/>
<line x1="166.5" y1="93" x2="158.5" y2="87" class="s3"/>
<text x="212" y="36" class="lbl s3" text-anchor="middle">D</text>
<line x1="200" y1="240" x2="200" y2="40" pathLength="1" class="draw hl s4"/>
</svg>
:::

**(খ)** **বিশেষ নির্বচন:** $AB=AC$, $AD=AC$ এবং $B$, $A$, $D$ একই সরলরেখায়। প্রমাণ করতে হবে, $BC+CD>2AC$।

**ভাবনা:** $BC$ ও $CD$ হলো $\triangle BCD$-এর দুটি বাহু। তৃতীয় বাহু $BD$-কে $AC$ দিয়ে লিখতে পারলেই কাজ শেষ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BCD$-এ $BC+CD>BD$ | ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় (উপপাদ্য ১৩) |
| ২. $BD=AB+AD$ | $A$ বিন্দু $BD$-এর ওপর |
| ৩. $AB+AD=AC+AC=2AC$ | $AB=AC$ (দেওয়া আছে), $AD=AC$ (অঙ্কন) |
| ৪. $\therefore BC+CD>2AC$ | ধাপ ১, ২ ও ৩ থেকে **(প্রমাণিত)** |

**(গ)** **বিশেষ নির্বচন:** একই চিত্রে প্রমাণ করতে হবে, $\angle BCD=$ এক সমকোণ।

**ভাবনা:** চিত্রে দুটি সমদ্বিবাহু ত্রিভুজ আছে: $\triangle ABC$ ও $\triangle ACD$। প্রতিটির ভূমি সংলগ্ন কোণ দুটি সমান। ছবিতে এগুলো $x$ ও $y$।

::: fig চিত্র: $\angle BCD$ ঠিক $x$ ও $y$ দিয়ে গড়া
<svg viewBox="0 0 260 270" width="230" class="anim">
<path d="M 50 240 L 66.8 217.6 A 28 28 0 0 1 78 240 Z" class="fillC sC s1"/>
<text x="85.8" y="227.1" class="lbl tC s1" text-anchor="middle">x</text>
<path d="M 200 240 L 172 240 A 28 28 0 0 1 183.2 217.6 Z" class="fillC sC s1"/>
<text x="164.2" y="227.1" class="lbl tC s1" text-anchor="middle">x</text>
<path d="M 200 40 L 200 82 A 42 42 0 0 1 174.8 73.6 Z" class="fillB sB s2"/>
<text x="182.9" y="96.2" class="lbl tB s2" text-anchor="middle">y</text>
<path d="M 200 240 L 174.8 206.4 A 42 42 0 0 1 200 198 Z" class="fillB sB s2"/>
<text x="182.9" y="193.8" class="lbl tB s2" text-anchor="middle">y</text>
<line x1="50" y1="240" x2="200" y2="240" class=""/>
<line x1="50" y1="240" x2="200" y2="40" class=""/>
<line x1="125" y1="140" x2="200" y2="240" class=""/>
<line x1="200" y1="240" x2="200" y2="40" class=""/>
<line x1="83.5" y1="187" x2="91.5" y2="193" class=""/>
<line x1="158.5" y1="193" x2="166.5" y2="187" class=""/>
<line x1="166.5" y1="93" x2="158.5" y2="87" class=""/>
<text x="111" y="138" class="lbl" text-anchor="middle">A</text>
<text x="38" y="252" class="lbl" text-anchor="middle">B</text>
<text x="213" y="252" class="lbl" text-anchor="middle">C</text>
<text x="212" y="36" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACB=\angle ABC=\angle DBC$ | $AB=AC$ (উপপাদ্য ৬); $A$ বিন্দু $BD$-এর ওপর |
| ২. $\angle ACD=\angle ADC=\angle BDC$ | $AD=AC$ (উপপাদ্য ৬); $A$ বিন্দু $BD$-এর ওপর |
| ৩. $\angle DBC+\angle BDC=\angle ACB+\angle ACD$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\angle ACB+\angle ACD=\angle BCD$ | $CA$ রশ্মি $\angle BCD$-কে দুই ভাগ করেছে |
| ৫. $\angle DBC+\angle BDC+\angle BCD=$ দুই সমকোণ | $\triangle BCD$-এর তিন কোণের সমষ্টি (উপপাদ্য ৪) |
| ৬. $\angle BCD+\angle BCD=$ দুই সমকোণ | ধাপ ৩ ও ৪-এর মান ধাপ ৫-এ বসিয়ে |
| ৭. $2\angle BCD=$ দুই সমকোণ | যোগ করে |
| ৮. $\therefore \angle BCD=$ এক সমকোণ | উভয়পক্ষকে $2$ দিয়ে ভাগ করে **(প্রমাণিত)** |
:::
:::

::: tip সংখ্যা বসিয়ে মিলিয়ে দেখো
$AB=AC=5$ ও $BC=6$ ধরো। তাহলে $BD=5+5=10$। (গ) থেকে $\angle BCD=90^\circ$, তাই পিথাগোরাসের উপপাদ্যে $CD=\sqrt{10^2-6^2}=8$।

এখন $BC+CD=6+8=14$ এবং $2AC=10$; সত্যিই $14>10$। এটি প্রমাণ নয়, ভুল ধরার উপায়।
:::

::: warn ছবি দেখে $90^\circ$ ধরে নিও না
চিত্রে $\angle BCD$ সমকোণের মতোই দেখায়। তবু (খ) বা (গ) অংশের প্রমাণে "চিত্র থেকে সমকোণ" লেখা যাবে না। শুধু দেওয়া তথ্য, অঙ্কন ও জানা উপপাদ্য ব্যবহার করবে।
:::

### মধ্যমা ও বাহুর অসমতা

::: example উদাহরণ ২
$PQR$ একটি ত্রিভুজ। এর তিনটি মধ্যমা $PA$, $QB$ ও $RC$ পরস্পর $O$ বিন্দুতে ছেদ করেছে।

(ক) তথ্য অনুযায়ী চিত্র আঁকো।

(খ) প্রমাণ করো যে, $PQ+PR>QO+RO$।

(গ) প্রমাণ করো যে, $PA+QB+RC<PQ+QR+PR$।

::: sol
**(ক)** $\triangle PQR$ এঁকে $QR$, $PR$ ও $PQ$ বাহুর মধ্যবিন্দু যথাক্রমে $A$, $B$ ও $C$ চিহ্নিত করি। $P,A$; $Q,B$ এবং $R,C$ যোগ করি। রেখাংশ তিনটি $O$ বিন্দুতে মিলেছে।

::: fig চিত্র: উদাহরণ ২; $A$, $B$, $C$ যথাক্রমে $QR$, $PR$, $PQ$-এর মধ্যবিন্দু
<svg viewBox="0 0 340 240" width="300" class="anim">
<polygon points="130,40 40,210 300,210" class="fillA"/>
<text x="130" y="30" class="lbl" text-anchor="middle">P</text>
<text x="28" y="222" class="lbl" text-anchor="middle">Q</text>
<text x="312" y="222" class="lbl" text-anchor="middle">R</text>
<circle cx="170" cy="210" r="2.5" class="dot s1"/>
<line x1="105" y1="215" x2="105" y2="205" class="s1"/>
<line x1="235" y1="215" x2="235" y2="205" class="s1"/>
<text x="170" y="229" class="lbl s1" text-anchor="middle">A</text>
<circle cx="215" cy="125" r="2.5" class="dot s1"/>
<line x1="167.2" y1="84.3" x2="174.3" y2="77.2" class="s1"/>
<line x1="170.7" y1="87.8" x2="177.8" y2="80.7" class="s1"/>
<line x1="252.2" y1="169.3" x2="259.3" y2="162.2" class="s1"/>
<line x1="255.7" y1="172.8" x2="262.8" y2="165.7" class="s1"/>
<text x="227" y="119" class="lbl s1" text-anchor="middle">B</text>
<circle cx="85" cy="125" r="2.5" class="dot s1"/>
<line x1="105.4" y1="75.7" x2="114.3" y2="80.4" class="s1"/>
<line x1="103.1" y1="80.2" x2="111.9" y2="84.8" class="s1"/>
<line x1="100.7" y1="84.6" x2="109.6" y2="89.3" class="s1"/>
<line x1="60.4" y1="160.7" x2="69.3" y2="165.4" class="s1"/>
<line x1="58.1" y1="165.2" x2="66.9" y2="169.8" class="s1"/>
<line x1="55.7" y1="169.6" x2="64.6" y2="174.3" class="s1"/>
<text x="71" y="123" class="lbl s1" text-anchor="middle">C</text>
<line x1="130" y1="40" x2="170" y2="210" pathLength="1" class="draw aux s2"/>
<line x1="40" y1="210" x2="215" y2="125" pathLength="1" class="draw aux s3"/>
<line x1="300" y1="210" x2="85" y2="125" pathLength="1" class="draw aux s4"/>
<circle cx="156.7" cy="153.3" r="2.5" class="dot s5"/>
<text x="169.7" y="144.3" class="lbl s5" text-anchor="middle">O</text>
</svg>
:::

**(খ)** **বিশেষ নির্বচন:** $\triangle PQR$-এর মধ্যমা $QB$ ও $RC$ পরস্পর $O$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে, $PQ+PR>QO+RO$।

**ভাবনা:** $QO$ আছে $QB$-এর ভেতরে, তাই $QB$ যে ত্রিভুজের বাহু সেখান থেকে শুরু করি। তারপর $RO$ যে ত্রিভুজের বাহু সেটি নিই।

::: fig চিত্র: প্রথমে $\triangle PQB$ (নীল), তারপর $\triangle BOR$ (কমলা)
<svg viewBox="0 0 340 240" width="300" class="anim">
<polygon points="130,40 40,210 300,210" class=""/>
<polygon points="130,40 40,210 215,125" class="fillA s1"/>
<polygon points="215,125 156.7,153.3 300,210" class="fillB s2"/>
<line x1="40" y1="210" x2="215" y2="125" class=""/>
<line x1="300" y1="210" x2="85" y2="125" class="thin"/>
<line x1="130" y1="40" x2="170" y2="210" class="thin"/>
<text x="170" y="229" class="lbl" text-anchor="middle">A</text>
<text x="227" y="119" class="lbl" text-anchor="middle">B</text>
<text x="71" y="123" class="lbl" text-anchor="middle">C</text>
<circle cx="156.7" cy="153.3" r="2.5" class="dot"/>
<text x="147.7" y="173.3" class="lbl" text-anchor="middle">O</text>
<text x="130" y="30" class="lbl" text-anchor="middle">P</text>
<text x="28" y="222" class="lbl" text-anchor="middle">Q</text>
<text x="312" y="222" class="lbl" text-anchor="middle">R</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle PQB$-এ $PQ+PB>QB$ | উপপাদ্য ১৩ |
| ২. $\triangle BOR$-এ $BR+BO>RO$ | উপপাদ্য ১৩ |
| ৩. $PQ+PB+BR+BO>QB+RO$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $PQ+PR+BO>QO+BO+RO$ | $PB+BR=PR$ এবং $QB=QO+BO$ |
| ৫. $\therefore PQ+PR>QO+RO$ | উভয়পক্ষ থেকে $BO$ বাদ দিয়ে **(প্রমাণিত)** |

**(গ)** **বিশেষ নির্বচন:** $PA$, $QB$, $RC$ হলো $\triangle PQR$-এর তিনটি মধ্যমা। প্রমাণ করতে হবে, $PA+QB+RC<PQ+QR+PR$।

**ভাবনা:** আগে একটি মধ্যমার জন্য দেখাই $PQ+PR>2PA$। এখানে $PQ$, $PR$ ও $2PA$ কোনো একটি ত্রিভুজের তিন বাহু নয়। তাই $PA$-কে দ্বিগুণ করে তেমন একটি ত্রিভুজ বানিয়ে নিই।

**অঙ্কন:** $PA$-কে $D$ পর্যন্ত বর্ধিত করি যেন $AD=PA$ হয়। $Q$, $D$ যোগ করি।

::: fig চিত্র: $PA$-কে সমান দৈর্ঘ্যে বাড়িয়ে $D$; রঙিন ত্রিভুজ দুটি সর্বসম
<svg viewBox="0 0 300 330" width="250" class="anim">
<polygon points="120,40 45,170 255,170" class=""/>
<polygon points="120,40 150,170 255,170" class="fillA s4"/>
<polygon points="45,170 150,170 180,300" class="fillB s4"/>
<line x1="120" y1="40" x2="150" y2="170" class=""/>
<text x="120" y="30" class="lbl" text-anchor="middle">P</text>
<text x="33" y="176" class="lbl" text-anchor="middle">Q</text>
<text x="267" y="176" class="lbl" text-anchor="middle">R</text>
<text x="167" y="188" class="lbl" text-anchor="middle">A</text>
<line x1="150" y1="170" x2="180" y2="300" pathLength="1" class="draw aux s1"/>
<line x1="129.6" y1="103.7" x2="139.3" y2="101.4" class="s1"/>
<line x1="130.7" y1="108.6" x2="140.4" y2="106.3" class="s1"/>
<line x1="159.6" y1="233.7" x2="169.3" y2="231.4" class="s1"/>
<line x1="160.7" y1="238.6" x2="170.4" y2="236.3" class="s1"/>
<text x="184" y="318" class="lbl s1" text-anchor="middle">D</text>
<line x1="45" y1="170" x2="180" y2="300" pathLength="1" class="draw aux s2"/>
<line x1="97.5" y1="175" x2="97.5" y2="165" class="s3"/>
<line x1="202.5" y1="175" x2="202.5" y2="165" class="s3"/>
<path d="M 150 170 L 146 152.5 A 18 18 0 0 1 168 170 Z" class="arc s3"/>
<path d="M 150 170 L 132 170 A 18 18 0 0 0 154 187.5 Z" class="arc s3"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle QAD$ ও $\triangle RAP$-এ $QA=RA$ | $PA$ মধ্যমা, তাই $A$ হলো $QR$-এর মধ্যবিন্দু |
| ২. $AD=AP$ | অঙ্কন |
| ৩. অন্তর্ভুক্ত $\angle QAD=$ অন্তর্ভুক্ত $\angle RAP$ | বিপ্রতীপ কোণ (উপপাদ্য ২) |
| ৪. $\therefore \triangle QAD\cong\triangle RAP$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |
| ৫. $\therefore QD=PR$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

এবার $\triangle PQD$-এ উপপাদ্য ১৩ লাগাই।

| ধাপ | যথার্থতা |
|:---|:---|
| ৬. $\triangle PQD$-এ $PQ+QD>PD$ | উপপাদ্য ১৩ |
| ৭. $\therefore PQ+PR>2PA$ | $QD=PR$ এবং $PD=PA+AD=2PA$ |

বাকি দুটি মধ্যমাকেও একইভাবে দ্বিগুণ করলে পাই:

| মধ্যমা | যে শীর্ষ থেকে | সেই শীর্ষের দুই বাহু | অসমতা |
|---|---|---|---|
| $PA$ | $P$ | $PQ,\ PR$ | $PQ+PR>2PA$ |
| $QB$ | $Q$ | $PQ,\ QR$ | $PQ+QR>2QB$ |
| $RC$ | $R$ | $PR,\ QR$ | $PR+QR>2RC$ |

তিনটি অসমতা যোগ করি। বামপক্ষে প্রতিটি বাহু ঠিক দুইবার আসে:

$$\begin{aligned}
2PQ+2QR+2PR &> 2PA+2QB+2RC \\
PQ+QR+PR &> PA+QB+RC \qquad [2 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

$\therefore PA+QB+RC<PQ+QR+PR$ **(প্রমাণিত)**
:::
:::

::: tip মধ্যমা দেখলে দ্বিগুণ করো
প্রশ্নে মধ্যমা এবং $2PA$-জাতীয় রাশি থাকলে মধ্যমাকে সমান দৈর্ঘ্যে বাড়াও। মধ্যবিন্দুতে সমান বাহু আর বিপ্রতীপ কোণ আগে থেকেই তৈরি থাকে, তাই বাহু-কোণ-বাহু সর্বসমতা সহজে মেলে।
:::

::: tip সমবাহু ত্রিভুজে যাচাই
প্রতি বাহু $2$ হলে মধ্যমা ভূমির ওপর লম্ব, তাই প্রতিটি মধ্যমা $\sqrt{2^2-1^2}=\sqrt3\approx1.73$। তিন মধ্যমার সমষ্টি $3\sqrt3\approx5.20$, পরিসীমা $6$; $5.20<6$ ঠিক আছে।
:::

::: warn উদাহরণ ২-এ যেখানে ভুল হয়
- (খ)-এর ধাপ ৪-এ $QB$-কে $QO+BO$ না ভাঙলে $BO$ বাদ দেওয়া যায় না।
- (গ)-এ "একইভাবে" লিখলেও বাকি দুটি অসমতা স্পষ্ট করে লেখো। কোন মধ্যমার সঙ্গে কোন দুই বাহু, তা না লিখলে প্রমাণ অসম্পূর্ণ থাকে।
:::

### নতুন সমস্যা ধরার পদ্ধতি

::: steps জ্যামিতির প্রমাণ লেখার ছয় ধাপ
1. **চিত্র আঁকো:** প্রশ্ন পড়তে পড়তে বড় করে আঁকো। বিশেষ আকারের (সমবাহু, সমকোণী) ত্রিভুজ এঁকো না, যদি তা বলা না থাকে।
2. **তথ্য চিহ্নিত করো:** সমান বাহুতে একই দাগ, সমান কোণে একই চাপ, সমকোণে ছোট বর্গ দাও।
3. **বিশেষ নির্বচন লেখো:** চিত্রের অক্ষর দিয়ে কী দেওয়া আছে আর কী প্রমাণ করতে হবে, আলাদা করে লেখো।
4. **উল্টো দিক থেকে ভাবো:** শেষ লাইনটি পেতে ঠিক আগের লাইনে কী লাগবে? এভাবে দেওয়া তথ্য পর্যন্ত পিছিয়ে এসো।
5. **দরকারে অঙ্কন করো:** জানা উপপাদ্য বসানোর মতো ত্রিভুজ না থাকলে বাহু বাড়াও, বিন্দু যোগ করো বা সমান্তরাল টানো।
6. **প্রমাণ সাজাও:** প্রতিটি ধাপের পাশে কারণ লেখো, শেষে (প্রমাণিত) লেখো।
:::

::: cards যে অঙ্কনগুলো বারবার কাজে লাগে
- **বাহু বাড়িয়ে সমান করা**
  $BA$ বাড়িয়ে $AD=AC$; দুই বাহুর যোগফল এক রেখায় আসে (উদাহরণ ১)।
- **মধ্যমা দ্বিগুণ করা**
  $PA$ বাড়িয়ে $AD=PA$; সর্বসম ত্রিভুজ পাওয়া যায় (উদাহরণ ২)।
- **বড় বাহু থেকে ছোটটি কাটা**
  বাহুর পার্থক্য একটি রেখাংশ হয়ে যায়।
- **সমান্তরাল টানা**
  একান্তর ও অনুরূপ কোণ সমান পাওয়া যায়।
:::

পদ্ধতিটি দুটি নতুন সমস্যায় প্রয়োগ করে দেখি: একটি অসমতার, একটি সমতার।

::: example অতিরিক্ত উদাহরণ: অসমতার প্রমাণ
$O$ বিন্দু $\triangle ABC$-এর অভ্যন্তরে অবস্থিত। প্রমাণ করো যে, $OA+OB+OC>\dfrac12(AB+BC+CA)$।

::: sol
::: fig চিত্র: $\triangle ABC$-এর অভ্যন্তরে $O$ বিন্দু
<svg viewBox="0 0 320 240" width="270" class="anim">
<polygon points="130,40 40,210 280,210" class=""/>
<polygon points="150,145 130,40 40,210" class="fillA s2"/>
<polygon points="150,145 40,210 280,210" class="fillB s3"/>
<polygon points="150,145 280,210 130,40" class="fillC s4"/>
<line x1="150" y1="145" x2="130" y2="40" pathLength="1" class="draw aux s1"/>
<line x1="150" y1="145" x2="40" y2="210" pathLength="1" class="draw aux s1"/>
<line x1="150" y1="145" x2="280" y2="210" pathLength="1" class="draw aux s1"/>
<circle cx="150" cy="145" r="2.5" class="dot"/>
<text x="163" y="138" class="lbl" text-anchor="middle">O</text>
<text x="130" y="30" class="lbl" text-anchor="middle">A</text>
<text x="28" y="222" class="lbl" text-anchor="middle">B</text>
<text x="292" y="222" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এর অভ্যন্তরে $O$ যেকোনো একটি বিন্দু। প্রমাণ করতে হবে, $OA+OB+OC>\dfrac12(AB+BC+CA)$।

**অঙ্কন:** $O,A$; $O,B$ এবং $O,C$ যোগ করি।

**ভাবনা:** লক্ষ্যে যোগফল ও "বৃহত্তর" আছে, তাই উপপাদ্য ১৩। $\dfrac12$ থাকায় বোঝা যায়, শেষে $2$ দিয়ে ভাগ হবে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OAB$-এ $OA+OB>AB$ | উপপাদ্য ১৩ |
| ২. $\triangle OBC$-এ $OB+OC>BC$ | উপপাদ্য ১৩ |
| ৩. $\triangle OCA$-এ $OC+OA>CA$ | উপপাদ্য ১৩ |
| ৪. $2(OA+OB+OC)>AB+BC+CA$ | ধাপ ১, ২ ও ৩ যোগ করে |
| ৫. $\therefore OA+OB+OC>\dfrac12(AB+BC+CA)$ | উভয়পক্ষকে $2$ দিয়ে ভাগ করে **(প্রমাণিত)** |
:::
:::

::: example অতিরিক্ত উদাহরণ: সমতার প্রমাণ
$\triangle ABC$-এ $AB=AC$। $AB$ ও $AC$ বাহুর ওপর যথাক্রমে $D$ ও $E$ এমন দুটি বিন্দু যেন $BD=CE$। প্রমাণ করো যে, $BE=CD$।

::: sol
::: fig চিত্র: $AB=AC$ এবং $BD=CE$
<svg viewBox="0 0 300 240" width="250" class="anim">
<polygon points="150,40 60,210 240,210" class="fillA"/>
<circle cx="96" cy="142" r="2.5" class="dot s1"/>
<circle cx="204" cy="142" r="2.5" class="dot s1"/>
<line x1="82.4" y1="178.3" x2="73.6" y2="173.7" class="s1"/>
<line x1="226.4" y1="173.7" x2="217.6" y2="178.3" class="s1"/>
<text x="82" y="144" class="lbl s1" text-anchor="middle">D</text>
<text x="218" y="144" class="lbl s1" text-anchor="middle">E</text>
<line x1="60" y1="210" x2="204" y2="142" pathLength="1" class="draw aux s2"/>
<line x1="240" y1="210" x2="96" y2="142" pathLength="1" class="draw hl s3"/>
<text x="150" y="30" class="lbl" text-anchor="middle">A</text>
<text x="48" y="222" class="lbl" text-anchor="middle">B</text>
<text x="252" y="222" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=AC$; $D$ ও $E$ যথাক্রমে $AB$ ও $AC$-এর ওপর এবং $BD=CE$। প্রমাণ করতে হবে, $BE=CD$।

**ভাবনা:** $BE$ ও $CD$ সমান দেখাতে এমন দুটি ত্রিভুজ চাই যার একটির বাহু $BE$, অন্যটির $CD$। $\triangle BCE$ ও $\triangle CBD$ নিলে $BC$ সাধারণ বাহু হয়।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACB=\angle ABC$, অর্থাৎ $\angle BCE=\angle CBD$ | $AB=AC$ (উপপাদ্য ৬); $E$ ও $D$ যথাক্রমে $AC$ ও $AB$-এর ওপর |
| ২. $\triangle BCE$ ও $\triangle CBD$-এ $CE=BD$ | দেওয়া আছে |
| ৩. $BC=CB$ | সাধারণ বাহু |
| ৪. অন্তর্ভুক্ত $\angle BCE=$ অন্তর্ভুক্ত $\angle CBD$ | ধাপ ১ থেকে |
| ৫. $\therefore \triangle BCE\cong\triangle CBD$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |
| ৬. $\therefore BE=CD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু **(প্রমাণিত)** |
:::
:::

::: warn সর্বসমতা লেখার সময় অক্ষরের ক্রম ঠিক রাখো
$\triangle BCE\cong\triangle CBD$ মানে $B\leftrightarrow C$, $C\leftrightarrow B$, $E\leftrightarrow D$। ক্রম এলোমেলো হলে অনুরূপ বাহু ভুল পড়া হয়। আর যে কোণটি ব্যবহার করছ, সেটি দুই বাহুর **অন্তর্ভুক্ত** কি না দেখে নাও।
:::
