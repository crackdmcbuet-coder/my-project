## ৬.৭ ত্রিভুজের বাহু ও কোণের সম্পর্ক

আগের অংশে দেখেছ, দুটি বাহু *সমান* হলে তাদের বিপরীত কোণ দুটিও সমান। কিন্তু বাহু দুটি *অসমান* হলে কোন কোণটি বড়? যেকোনো তিনটি কাঠি জুড়লেই কি ত্রিভুজ হয়? এই অংশে এসব প্রশ্নের উত্তর আছে।

::: tree এই অংশের পাঁচ উপপাদ্য এক ছবিতে
- **ত্রিভুজের বাহু ও কোণ**
  - **বাহু বনাম কোণ**
    - **উপপাদ্য ১১** — বড় বাহুর বিপরীত কোণ বড়
    - **উপপাদ্য ১২** — বড় কোণের বিপরীত বাহু বড়
  - **বাহু বনাম বাহু**
    - **উপপাদ্য ১৩** — দুই বাহুর সমষ্টি $>$ তৃতীয় বাহু
    - **অনুসিদ্ধান্ত ৫** — দুই বাহুর অন্তর $<$ তৃতীয় বাহু
  - **বিশেষ ক্ষেত্র**
    - **উপপাদ্য ১৪** — দুই মধ্যবিন্দুর সংযোজক রেখাংশ
    - **উপপাদ্য ১৫** — পিথাগোরাসের উপপাদ্য
:::

পাঠ্যবইয়ের ১২৮ পৃষ্ঠার ভূমিকা-বাক্যে "উপপাদ্য ১২ ও উপপাদ্য ১৩" ছাপা আছে। এটি মুদ্রণপ্রমাদ; বাহু ও কোণের সম্পর্কের উপপাদ্য দুটির নম্বর আসলে **১১ ও ১২**।

### বড় বাহুর বিপরীত কোণ বড়

::: concept সবচেয়ে চওড়া কোণের সামনে সবচেয়ে লম্বা বাহু
একটি কোণের দুই বাহু যত ফাঁক হয়, তাদের দুই প্রান্তের দূরত্ব তত বাড়ে। তাই ত্রিভুজে লম্বা বাহুটি থাকে চওড়া কোণের সামনে। নিচের ত্রিভুজের বাহু $4$, $5$, $6$ একক। মেপে দেখলে তাদের বিপরীত কোণ প্রায় $41^\circ$, $56^\circ$, $83^\circ$: বাহু যে ক্রমে বড় হয়েছে, কোণও সেই ক্রমে বড় হয়েছে।
:::

::: fig চিত্র: বড় বাহুর সামনে বড় কোণ — বাহু ও তার বিপরীত কোণ একই রঙে
<svg viewBox="0 0 330 230" width="300" class="anim">
<line x1="40" y1="190" x2="292" y2="190" pathLength="1" class="draw thick sB s1"/>
<line x1="134.5" y1="51.1" x2="292" y2="190" pathLength="1" class="draw thick sA s2"/>
<line x1="134.5" y1="51.1" x2="40" y2="190" pathLength="1" class="draw thick sC s3"/>
<text x="134.5" y="41.1" class="lbl" text-anchor="middle">A</text>
<text x="26" y="204" class="lbl" text-anchor="middle">B</text>
<text x="306" y="204" class="lbl" text-anchor="middle">C</text>
<text x="166" y="212" class="num tB s1" text-anchor="middle">6</text>
<text x="227.2" y="114.5" class="num tA s2" text-anchor="middle">5</text>
<text x="73.2" y="118.5" class="num tC s3" text-anchor="middle">4</text>
<path d="M121 70.9 A24 24 0 0 0 152.5 67" class="sB s4"/>
<text x="139.5" y="94.8" class="num tB s4" text-anchor="middle">83°</text>
<path d="M66 190 A26 26 0 0 0 54.6 168.5" class="sA s5"/>
<text x="80.7" y="172.5" class="num tA s5" text-anchor="middle">56°</text>
<path d="M269.5 170.2 A30 30 0 0 0 262 190" class="sC s6"/>
<text x="243.4" y="175.6" class="num tC s6" text-anchor="middle">41°</text>
</svg>
:::

::: formula উপপাদ্য ১১
কোনো ত্রিভুজের একটি বাহু অপর একটি বাহুর চেয়ে বড় হলে, বড় বাহুর বিপরীত কোণ ছোট বাহুর বিপরীত কোণের চেয়ে বড়।

$$\triangle ABC\text{-এ } AC>AB \;\Rightarrow\; \angle ABC>\angle ACB$$
:::

পাঠ্যবইয়ে শুধু বর্ণনাটি আছে। প্রমাণের বুদ্ধি হলো: বড় বাহু থেকে ছোট বাহুর সমান অংশ কেটে একটি সমদ্বিবাহু ত্রিভুজ বানানো।

::: fig চিত্র: $AC$ থেকে $AB$-র সমান $AD$ কেটে নেওয়া হলো
<svg viewBox="0 0 360 230" width="320" class="anim">
<polygon points="110,50 40,200 320,200" pathLength="1" class="draw s1"/>
<text x="110" y="38" class="lbl s1" text-anchor="middle">A</text>
<text x="27" y="214" class="lbl s1" text-anchor="middle">B</text>
<text x="333" y="214" class="lbl s1" text-anchor="middle">C</text>
<circle cx="244.7" cy="146.2" r="2.5" class="dot s2"/>
<text x="256.7" y="138.2" class="lbl s2" text-anchor="middle">D</text>
<line x1="70.5" y1="122.9" x2="79.5" y2="127.1" class="s2"/>
<line x1="174.4" y1="102.2" x2="180.3" y2="94" class="s2"/>
<line x1="40" y1="200" x2="244.7" y2="146.2" pathLength="1" class="draw aux s3"/>
<path d="M69 192.4 A30 30 0 0 0 52.7 172.8" class="arc s4"/>
<text x="74.5" y="175.2" class="num tB s4" text-anchor="middle">1</text>
<path d="M228.4 134.6 A20 20 0 0 0 225.4 151.3" class="arc s4"/>
<text x="212.2" y="144.3" class="num tB s4" text-anchor="middle">2</text>
<path d="M292.3 180.2 A34 34 0 0 0 286 200" class="sD s5"/>
<text x="272.4" y="188.7" class="num tD s5" text-anchor="middle">3</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $AC>AB$। প্রমাণ করতে হবে যে, $\angle ABC>\angle ACB$।

**অঙ্কন:** $AC$ থেকে $AB$-র সমান করে $AD$ অংশ কাটি। $AC>AB$ বলে $D$ বিন্দু $A$ ও $C$-এর মাঝে পড়ে। $B,D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$-এ $AB=AD$, তাই $\angle ABD=\angle ADB$ (চিত্রে $\angle 1=\angle 2$) | সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ৬) |
| ২. $\triangle BDC$-এ বহিঃস্থ $\angle ADB>$ অন্তঃস্থ বিপরীত $\angle DCB$ (চিত্রে $\angle 2>\angle 3$) | বহিঃস্থ কোণ প্রতিটি অন্তঃস্থ বিপরীত কোণের চেয়ে বড় (অনুসিদ্ধান্ত ৩) |
| ৩. $\therefore \angle ABD>\angle ACB$ | ধাপ ১ ও ২; $\angle DCB$ ও $\angle ACB$ একই কোণ |
| ৪. $\angle ABC>\angle ABD$ | $D$ বিন্দু $AC$-র ওপর, তাই $\angle ABD$ হলো $\angle ABC$-এর অংশ |
| ৫. $\therefore \angle ABC>\angle ACB$ | ধাপ ৩ ও ৪ **(প্রমাণিত)** |

::: tip কোন কোণ কোন বাহুর বিপরীত?
বাহুর নামে যে অক্ষরটি *নেই*, সেই শীর্ষের কোণটিই বিপরীত কোণ। যেমন $\triangle ABC$-এ $AC$-র বিপরীত কোণ $\angle B$, আর $AB$-র বিপরীত কোণ $\angle C$।
:::

::: example নিজস্ব উদাহরণ: বাহু থেকে কোণের ক্রম
$\triangle PQR$-এ $PQ=5$ সেমি, $QR=7$ সেমি ও $PR=9$ সেমি। কোণ তিনটিকে বড় থেকে ছোট ক্রমে সাজাও।

::: sol
আগে প্রতিটি বাহুর বিপরীত কোণ চিনে নিই:

| বাহু | দৈর্ঘ্য | বিপরীত কোণ |
|---|---|---|
| $PR$ | $9$ সেমি | $\angle Q$ |
| $QR$ | $7$ সেমি | $\angle P$ |
| $PQ$ | $5$ সেমি | $\angle R$ |

$PR>QR>PQ$, তাই উপপাদ্য ১১ অনুযায়ী বিপরীত কোণগুলোও একই ক্রমে থাকবে।

**উত্তর:** $\angle Q>\angle P>\angle R$
:::
:::

### বড় কোণের বিপরীত বাহু বড়

এবার উল্টো দিক থেকে দেখি। কোণ জানা থাকলে বাহুর ছোট-বড় বলা যায়।

::: formula উপপাদ্য ১২
কোনো ত্রিভুজের একটি কোণ অপর একটি কোণের চেয়ে বড় হলে, বড় কোণের বিপরীত বাহু ছোট কোণের বিপরীত বাহুর চেয়ে বড়।

$$\triangle ABC\text{-এ } \angle ABC>\angle ACB \;\Rightarrow\; AC>AB$$
:::

::: steps প্রমাণের কৌশল: বাকি সব সম্ভাবনা বাতিল করা
1. **সম্ভাবনা লেখো:** $AC$ ও $AB$-র মধ্যে ঠিক একটি সত্য: $AC>AB$, $AC=AB$ অথবা $AC<AB$।
2. **সমান হওয়া বাতিল:** $AC=AB$ ধরলে দেওয়া শর্তের সাথে বিরোধ হয়।
3. **ছোট হওয়া বাতিল:** $AC<AB$ ধরলেও দেওয়া শর্তের সাথে বিরোধ হয়।
4. **সিদ্ধান্ত:** বাকি থাকে একটিই, $AC>AB$।
:::

::: fig চিত্র: $\angle ABC>\angle ACB$
<svg viewBox="0 0 360 210" width="280">
<polygon points="110,40 50,180 310,180" class="fillA"/>
<text x="110" y="28" class="lbl" text-anchor="middle">A</text>
<text x="36" y="194" class="lbl" text-anchor="middle">B</text>
<text x="324" y="194" class="lbl" text-anchor="middle">C</text>
<path d="M76 180 A26 26 0 0 0 60.2 156.1" class="arc"/>
<path d="M277.2 157.1 A40 40 0 0 0 270 180" class="sD"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $\angle ABC>\angle ACB$। প্রমাণ করতে হবে যে, $AC>AB$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AC>AB$ না হলে (i) $AC=AB$ অথবা (ii) $AC<AB$ হবে | এ ছাড়া আর কোনো সম্ভাবনা নেই |
| ২. (i) $AC=AB$ হলে $\angle ABC=\angle ACB$ | সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ৬) |
| ৩. কিন্তু এটি অসম্ভব, তাই $AC\neq AB$ | দেওয়া আছে $\angle ABC>\angle ACB$ |
| ৪. (ii) $AC<AB$ হলে $\angle ABC<\angle ACB$ | ছোট বাহুর বিপরীত কোণ ছোট (উপপাদ্য ১১) |
| ৫. এটিও অসম্ভব, তাই $AC$ বাহু $AB$-র চেয়ে ছোট নয় | দেওয়া আছে $\angle ABC>\angle ACB$ |
| ৬. $\therefore AC>AB$ | ধাপ ৩ ও ৫ থেকে (i), (ii) দুটিই বাতিল **(প্রমাণিত)** |

::: compare উপপাদ্য ১১ ও ১২: একই কথার দুই দিক
| বৈশিষ্ট্য | উপপাদ্য ১১ | উপপাদ্য ১২ |
|---|---|---|
| যা দেওয়া থাকে | $AC>AB$ (বাহু) | $\angle B>\angle C$ (কোণ) |
| যা পাওয়া যায় | $\angle B>\angle C$ (কোণ) | $AC>AB$ (বাহু) |
| প্রমাণের ধরন | $AD=AB$ কেটে সরাসরি প্রমাণ | বিরোধ দেখিয়ে পরোক্ষ প্রমাণ |
| ব্যবহার | বাহু জেনে কোণ সাজানো | কোণ জেনে বাহু সাজানো |
:::

::: example নিজস্ব উদাহরণ: কোণ থেকে বাহুর ক্রম
$\triangle ABC$-এ $\angle A=50^\circ$ ও $\angle B=60^\circ$। সবচেয়ে বড় ও সবচেয়ে ছোট বাহু কোনটি?

::: sol
ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$, তাই
$$\angle C=180^\circ-(50^\circ+60^\circ)=70^\circ$$
অতএব $\angle C>\angle B>\angle A$। এদের বিপরীত বাহু যথাক্রমে $AB$, $AC$, $BC$। উপপাদ্য ১২ অনুযায়ী $AB>AC>BC$।

**উত্তর:** সবচেয়ে বড় বাহু $AB$, সবচেয়ে ছোট বাহু $BC$।
:::
:::

::: example নিজস্ব উদাহরণ: অতিভুজই বৃহত্তম বাহু
$\triangle ABC$-এ $\angle B=90^\circ$। প্রমাণ করো যে, অতিভুজ $AC$ অপর দুই বাহুর প্রত্যেকটির চেয়ে বড়।

::: sol
$\angle B=90^\circ$ বলে $\angle A+\angle C=90^\circ$। তাই $\angle A$ ও $\angle C$ প্রত্যেকে $90^\circ$-এর চেয়ে ছোট।

- $\angle B>\angle C$, তাই উপপাদ্য ১২ থেকে $AC>AB$
- $\angle B>\angle A$, তাই উপপাদ্য ১২ থেকে $AC>BC$

**(প্রমাণিত)**
:::
:::

::: warn
উপপাদ্য ১১ ও ১২ *একই ত্রিভুজের* দুটি বাহু ও দুটি কোণের তুলনা করে। দুটি আলাদা ত্রিভুজের মধ্যে এটি খাটে না: ছোট একটি সমবাহু ত্রিভুজ ও বড় একটি সমবাহু ত্রিভুজের বাহু অসমান, অথচ সব কোণই $60^\circ$।
:::

### দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়

::: concept সোজা পথই সবচেয়ে ছোট
মাঠের এক কোণ $B$ থেকে আরেক কোণ $C$-তে যাবে। সোজা গেলে পথ $BC$। আর $A$ ঘুরে গেলে পথ $AB+AC$। ঘুরপথ সব সময় বেশি লম্বা, অর্থাৎ $AB+AC>BC$।
:::

$2$, $3$ ও $6$ একক লম্বা তিনটি কাঠি দিয়ে কি ত্রিভুজ হয়? $6$ এককের কাঠিটি ভূমি ধরে তার দুই প্রান্তে বাকি দুটি বসাও। $2+3=5$, যা $6$-এর চেয়ে ছোট; তাই কাঠি দুটির মাথা পরস্পরের নাগাল পায় না।

::: fig চিত্র: ভূমি $6$ হলে $2$ ও $3$ ব্যাসার্ধের চাপ দুটি মেলে না, কিন্তু $3$ ও $4$ ব্যাসার্ধের চাপ দুটি মেলে
<svg viewBox="0 0 440 210" width="430" class="anim">
<line x1="20" y1="150" x2="188" y2="150" pathLength="1" class="draw thick s1"/>
<path d="M74.1 164.5 A56 56 0 0 0 24.9 94.2" pathLength="1" class="draw sA s2"/>
<path d="M106.9 171.7 A84 84 0 0 1 180.7 66.3" pathLength="1" class="draw sC s3"/>
<text x="160" y="170" class="num s1" text-anchor="middle">6</text>
<text x="48" y="143" class="num tA s2" text-anchor="middle">2</text>
<text x="146" y="143" class="num tC s3" text-anchor="middle">3</text>
<circle cx="20" cy="150" r="2.5" class="dot"/>
<circle cx="188" cy="150" r="2.5" class="dot"/>
<text x="104" y="198" class="bn tB b s4" text-anchor="middle">2, 3, 6: ফাঁক থেকে যায়</text>
<line x1="250" y1="150" x2="418" y2="150" pathLength="1" class="draw thick s5"/>
<path d="M332.7 135.4 A84 84 0 0 0 257.3 66.3" pathLength="1" class="draw sA s6"/>
<path d="M307.7 130.6 A112 112 0 0 1 370.7 48.5" pathLength="1" class="draw sC s7"/>
<line x1="250" y1="150" x2="317.7" y2="100.2" pathLength="1" class="draw s8"/>
<line x1="418" y1="150" x2="317.7" y2="100.2" pathLength="1" class="draw s8"/>
<circle cx="250" cy="150" r="2.5" class="dot"/>
<circle cx="418" cy="150" r="2.5" class="dot"/>
<circle cx="317.7" cy="100.2" r="2.5" class="dot s8"/>
<text x="334" y="170" class="num s5" text-anchor="middle">6</text>
<text x="272" y="118" class="num tA s8" text-anchor="middle">3</text>
<text x="372" y="112" class="num tC s8" text-anchor="middle">4</text>
<text x="334" y="198" class="bn tC b s8" text-anchor="middle">3, 4, 6: ত্রিভুজ হয়</text>
</svg>
:::

::: formula উপপাদ্য ১৩
ত্রিভুজের যেকোনো দুই বাহুর দৈর্ঘ্যের সমষ্টি তৃতীয় বাহুর দৈর্ঘ্যের চেয়ে বড়। অর্থাৎ $\triangle ABC$-এ

$$AB+AC>BC,\qquad AB+BC>AC,\qquad BC+AC>AB$$
:::

পাঠ্যবইয়ে বর্ণনা ও চিত্র আছে, প্রমাণ নেই। সেই চিত্র ধরেই প্রমাণটি করি। বুদ্ধি হলো: $AB$ ও $AC$-কে এক সরলরেখায় পাশাপাশি বসিয়ে একটিমাত্র রেখাংশ $BD$ বানানো।

::: fig চিত্র: $BA$-কে $D$ পর্যন্ত বাড়ানো হলো, যেন $AD=AC$
<svg viewBox="0 0 300 235" width="300" class="anim">
<polygon points="150,120 30,210 230,210" pathLength="1" class="draw s1"/>
<text x="142" y="108" class="lbl s1" text-anchor="middle">A</text>
<text x="18" y="222" class="lbl s1" text-anchor="middle">B</text>
<text x="242" y="222" class="lbl s1" text-anchor="middle">C</text>
<line x1="150" y1="120" x2="246.3" y2="47.8" pathLength="1" class="draw aux s2"/>
<text x="258.3" y="45.8" class="lbl s2" text-anchor="middle">D</text>
<line x1="199.2" y1="89.4" x2="193.2" y2="81.4" class="s2"/>
<line x1="203.2" y1="86.4" x2="197.2" y2="78.4" class="s2"/>
<line x1="184.6" y1="166.5" x2="192.1" y2="159.8" class="s2"/>
<line x1="187.9" y1="170.2" x2="195.4" y2="163.5" class="s2"/>
<line x1="230" y1="210" x2="246.3" y2="47.8" pathLength="1" class="draw aux s3"/>
<path d="M243.9 71.6 A24 24 0 0 1 227.1 62.2" class="arc s4"/>
<text x="228.6" y="83.1" class="num tB s4" text-anchor="middle">1</text>
<path d="M232.4 186.1 A24 24 0 0 0 214.1 192.1" class="arc s4"/>
<text x="218.6" y="178.8" class="num tB s4" text-anchor="middle">2</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $BC$ বৃহত্তম বাহু। প্রমাণ করতে হবে যে, $AB+AC>BC$।

**অঙ্কন:** $BA$-কে $D$ পর্যন্ত বাড়াই, যেন $AD=AC$ হয়। $C,D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACD$-এ $AD=AC$, তাই $\angle ACD=\angle ADC$ (চিত্রে $\angle 2=\angle 1$) | সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ৬) |
| ২. $\angle BCD>\angle ACD$ | $A$ বিন্দু $BD$-র ওপর, তাই $\angle ACD$ হলো $\angle BCD$-এর অংশ |
| ৩. $\therefore \angle BCD>\angle ADC$, অর্থাৎ $\angle BCD>\angle BDC$ | ধাপ ১ ও ২; $\angle ADC$ ও $\angle BDC$ একই কোণ |
| ৪. $\triangle BCD$-এ $BD>BC$ | বড় কোণের বিপরীত বাহু বড় (উপপাদ্য ১২) |
| ৫. $BD=AB+AD=AB+AC$ | অঙ্কন অনুসারে $AD=AC$ |
| ৬. $\therefore AB+AC>BC$ | ধাপ ৪ ও ৫ **(প্রমাণিত)** |

**বাকি দুটি অসমতা:** $BC$ বৃহত্তম বাহু হলে $BC\ge AC$ এবং $BC\ge AB$। তাই $AB+BC>AC$ ও $AC+BC>AB$ এমনিতেই সত্য, কারণ বাঁ পাশে $BC$-র সাথে আরও একটি ধনাত্মক দৈর্ঘ্য যোগ হয়েছে। এ জন্যই বৃহত্তম বাহুটি নিয়ে প্রমাণ করলে যথেষ্ট।

::: tip এক যোগেই পরীক্ষা
তিনটি দৈর্ঘ্য দিয়ে ত্রিভুজ হয় কি না দেখতে তিনবার যোগ করার দরকার নেই। **ছোট দুটির সমষ্টি** সবচেয়ে বড়টির চেয়ে বেশি হলেই ত্রিভুজ সম্ভব।
:::

::: example নিজস্ব উদাহরণ: তিনটি দৈর্ঘ্যে ত্রিভুজ হয় কি?
নিচের কোন দৈর্ঘ্যগুলো একটি ত্রিভুজের তিন বাহু হতে পারে? (ক) $2,3,6$  (খ) $2,3,5$  (গ) $3,4,6$

::: sol
::: cards ছোট দুটির যোগফল বনাম সবচেয়ে বড়টি
- **(ক) $2,3,6$**
  $2+3=5<6$; মাথা দুটি মেলে না। ত্রিভুজ **হয় না**।
- **(খ) $2,3,5$**
  $2+3=5$, ঠিক সমান; কাঠি দুটি ভূমির ওপর শুয়ে পড়ে। ত্রিভুজ **হয় না**।
- **(গ) $3,4,6$**
  $3+4=7>6$; মাথা দুটি মেলে। ত্রিভুজ **হয়**।
:::

**উত্তর:** কেবল (গ)
:::
:::

::: warn
সমষ্টি তৃতীয় বাহুর *সমান* হলেও ত্রিভুজ হয় না। শর্তটি "বড় বা সমান" নয়, শুধু "বড়"।
:::

::: example নিজস্ব উদাহরণ: অসমতা প্রমাণে উপপাদ্য ১৩
$\triangle ABC$-এর $BC$ বাহুর ওপর $D$ যেকোনো একটি বিন্দু ($B$ ও $C$ ছাড়া)। প্রমাণ করো যে, $AB+BC+CA>2AD$।

::: sol
$AD$ রেখাংশটি $\triangle ABC$-কে দুটি ত্রিভুজে ভাগ করে। দুটিতেই উপপাদ্য ১৩ লাগাই।

- $\triangle ABD$-এ $AB+BD>AD$
- $\triangle ACD$-এ $CA+DC>AD$

দুটি অসমতা যোগ করে পাই
$$\begin{aligned}
AB+BD+DC+CA &> AD+AD \\
AB+BC+CA &> 2AD \qquad [\because BD+DC=BC]
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

### দুই বাহুর অন্তর তৃতীয় বাহুর চেয়ে ছোট

::: formula অনুসিদ্ধান্ত ৫
ত্রিভুজের যেকোনো দুই বাহুর দৈর্ঘ্যের অন্তর তৃতীয় বাহুর দৈর্ঘ্যের চেয়ে ছোট। যেমন $\triangle ABC$-এ
$$AB-AC<BC$$
:::

**প্রমাণ:** এটি উপপাদ্য ১৩ থেকে এক লাইনেই আসে।
$$\begin{aligned}
AC+BC &> AB && [\text{উপপাদ্য ১৩}] \\
BC &> AB-AC && [\text{উভয় পক্ষ থেকে } AC \text{ বিয়োগ করে}] \\
\therefore\ AB-AC &< BC
\end{aligned}$$
একইভাবে $AB+BC>AC$ থেকে $AC-AB<BC$। তাই $AB$ ও $AC$-র মধ্যে যেটিই বড় হোক, তাদের অন্তর $BC$-র চেয়ে ছোট। বাকি দুই জোড়া বাহুর জন্যও একই যুক্তি খাটে। **(প্রমাণিত)**

::: formula তৃতীয় বাহুর সীমা
উপপাদ্য ১৩ ও অনুসিদ্ধান্ত ৫ একসাথে লিখলে: দুই বাহু $a$ ও $b$ (যেখানে $a\ge b$) হলে তৃতীয় বাহু $x$-এর জন্য
$$a-b<x<a+b$$
:::

::: example নিজস্ব উদাহরণ: তৃতীয় বাহুর সম্ভাব্য দৈর্ঘ্য
একটি ত্রিভুজের দুই বাহু $5$ সেমি ও $8$ সেমি। তৃতীয় বাহু $x$ সেমি কোন সীমার মধ্যে থাকবে? $x$ পূর্ণসংখ্যা হলে কয়টি মান সম্ভব?

::: sol
$$8-5<x<8+5 \quad\text{বা,}\quad 3<x<13$$

::: fig চিত্র: দুই বাহু $5$ ও $8$ হলে তৃতীয় বাহু $x$ কেবল রঙিন অংশে থাকতে পারে ($3$ ও $13$ বাদ)
<svg viewBox="0 0 430 110" width="420" class="anim">
<line x1="30" y1="60" x2="414" y2="60" class="arrow"/>
<line x1="30" y1="56" x2="30" y2="64" class="thin"/>
<line x1="54" y1="56" x2="54" y2="64" class="thin"/>
<line x1="78" y1="56" x2="78" y2="64" class="thin"/>
<line x1="102" y1="56" x2="102" y2="64" class="thin"/>
<line x1="126" y1="56" x2="126" y2="64" class="thin"/>
<line x1="150" y1="56" x2="150" y2="64" class="thin"/>
<line x1="174" y1="56" x2="174" y2="64" class="thin"/>
<line x1="198" y1="56" x2="198" y2="64" class="thin"/>
<line x1="222" y1="56" x2="222" y2="64" class="thin"/>
<line x1="246" y1="56" x2="246" y2="64" class="thin"/>
<line x1="270" y1="56" x2="270" y2="64" class="thin"/>
<line x1="294" y1="56" x2="294" y2="64" class="thin"/>
<line x1="318" y1="56" x2="318" y2="64" class="thin"/>
<line x1="342" y1="56" x2="342" y2="64" class="thin"/>
<line x1="366" y1="56" x2="366" y2="64" class="thin"/>
<line x1="390" y1="56" x2="390" y2="64" class="thin"/>
<text x="30" y="82" class="num" text-anchor="middle">0</text>
<text x="54" y="82" class="num" text-anchor="middle">1</text>
<text x="78" y="82" class="num" text-anchor="middle">2</text>
<text x="102" y="82" class="num tB b" text-anchor="middle">3</text>
<text x="126" y="82" class="num" text-anchor="middle">4</text>
<text x="150" y="82" class="num" text-anchor="middle">5</text>
<text x="174" y="82" class="num" text-anchor="middle">6</text>
<text x="198" y="82" class="num" text-anchor="middle">7</text>
<text x="222" y="82" class="num" text-anchor="middle">8</text>
<text x="246" y="82" class="num" text-anchor="middle">9</text>
<text x="270" y="82" class="num" text-anchor="middle">10</text>
<text x="294" y="82" class="num" text-anchor="middle">11</text>
<text x="318" y="82" class="num" text-anchor="middle">12</text>
<text x="342" y="82" class="num tB b" text-anchor="middle">13</text>
<text x="366" y="82" class="num" text-anchor="middle">14</text>
<text x="390" y="82" class="num" text-anchor="middle">15</text>
<line x1="107" y1="60" x2="337" y2="60" pathLength="1" class="draw thick hl s1"/>
<circle cx="102" cy="60" r="5" class="fillW sB s2"/>
<circle cx="342" cy="60" r="5" class="fillW sB s2"/>
<text x="102" y="38" class="num tB s2" text-anchor="middle">8 − 5</text>
<text x="342" y="38" class="num tB s2" text-anchor="middle">8 + 5</text>
<text x="222" y="38" class="bn s3" text-anchor="middle">x এখানে</text>
<text x="222" y="104" class="bn small" text-anchor="middle">দৈর্ঘ্য (সেমি)</text>
</svg>
:::

$3$ ও $13$ নিজেরা বাদ, তাই পূর্ণসংখ্যা মানগুলো $4,5,6,7,8,9,10,11,12$।

**উত্তর:** $3<x<13$; পূর্ণসংখ্যা মান $9$টি।
:::
:::
