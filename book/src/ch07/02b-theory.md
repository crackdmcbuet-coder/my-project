### সম্পাদ্য ২: ভূমি, ভূমি সংলগ্ন একটি সূক্ষ্মকোণ ও অপর দুই বাহুর অন্তর

::: concept বড় বাহু থেকে ছোট বাহু কেটে নেওয়া
দুটি কাঠির দৈর্ঘ্যের পার্থক্য জানতে আমরা এক মাথা মিলিয়ে পাশাপাশি রাখি; যেটুকু বেরিয়ে থাকে, সেটুকুই অন্তর। ত্রিভুজেও তা-ই করো: $A$ মাথাটি মিলিয়ে ছোট বাহু $AC$-কে ঘুরিয়ে বড় বাহু $AB$-এর ওপর শোয়াও। $C$ গিয়ে পড়ে $D$-তে, আর $B$-এর দিকে বেরিয়ে থাকে $BD=AB-AC=d$।

অঙ্কনের সময় উল্টো দিক থেকে এগোই: আগে $BD=d$ বসাই, তারপর এমন $A$ খুঁজি যেন $AD=AC$ হয়।
:::

::: fig চিত্র: $AC$ ঘুরে $AD$-এর ওপর পড়ে; বাকি থাকে $BD=d$
<svg viewBox="0 0 209 217" width="270">
<polygon points="153.8,31.0 28.5,191.4 181.5,191.4" class="fillC"/>
<line x1="53.6" y1="159.3" x2="181.5" y2="191.4" class="dash thin"/>
<path d="M 53.6 159.3 A 162.8 162.8 0 0 0 181.5 191.4" class="arc dash"/>
<line x1="28.5" y1="191.4" x2="53.6" y2="159.3" class="thick sD"/>
<line x1="153.8" y1="31.0" x2="181.5" y2="191.4" class="hl thick"><animateTransform attributeName="transform" type="rotate" values="0 153.8 31.0;47.8 153.8 31.0;47.8 153.8 31.0;0 153.8 31.0" keyTimes="0;0.4;0.6;1" dur="5s" repeatCount="indefinite"/></line>
<circle cx="153.8" cy="31.0" r="2.5" class="dot"/>
<text x="153.8" y="21.5" class="lbl" text-anchor="middle">A</text>
<circle cx="28.5" cy="191.4" r="2.5" class="dot"/>
<text x="17.0" y="204.0" class="lbl" text-anchor="middle">B</text>
<circle cx="181.5" cy="191.4" r="2.5" class="dot"/>
<text x="192.2" y="204.9" class="lbl" text-anchor="middle">C</text>
<circle cx="53.6" cy="159.3" r="2.5" class="dot"/>
<text x="41.5" y="156.8" class="lbl" text-anchor="middle">D</text>
<text x="30.0" y="171.3" class="lbl tD" text-anchor="middle">d</text>
</svg>
:::

::: formula সম্পাদ্য ২
ত্রিভুজের ভূমি $a$, ভূমি সংলগ্ন একটি সূক্ষ্মকোণ $\angle x$ এবং অপর দুই বাহুর অন্তর $d$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

**আঁকার শর্ত:** $\angle x$ সূক্ষ্মকোণ এবং $d<a$ (ত্রিভুজের দুই বাহুর অন্তর তৃতীয় বাহু অপেক্ষা ক্ষুদ্রতর)। এখানে $AB$-কে বড় বাহু ধরা হয় ($AB-AC=d$); তার জন্য $d$ আরও একটু ছোট হতে হয়, নিচের সতর্কতা দেখো।
:::

::: fig চিত্র: সম্পাদ্য ২ (কোণ নকল করে)। ডানে প্রদত্ত উপাত্ত; সেগুলো ছোট স্কেলে দেখানো
<svg viewBox="0 0 443 254" width="430" class="anim">
<polygon points="175.9,34.2 28.5,223.0 208.5,223.0" class="fillC s8"/>
<line x1="28.5" y1="223.0" x2="252.5" y2="223.0" class="thin arrow s1"/>
<text x="252.5" y="240.5" class="lbl s1" text-anchor="middle">F</text>
<text x="17.0" y="235.5" class="lbl s1" text-anchor="middle">B</text>
<circle cx="28.5" cy="223.0" r="2.5" class="dot s1"/>
<path d="M 208.3 230.0 A 180.0 180.0 0 0 0 208.3 216.0" pathLength="1" class="draw s2 arc"/>
<text x="214.8" y="241.1" class="lbl s2" text-anchor="middle">C</text>
<text x="136.5" y="240.5" class="lbl s2" text-anchor="middle">a</text>
<circle cx="208.5" cy="223.0" r="2.5" class="dot s2"/>
<line x1="28.5" y1="223.0" x2="195.6" y2="9.0" class="thin arrow s3"/>
<text x="205.9" y="21.5" class="lbl s3" text-anchor="middle">E</text>
<path d="M 45.5 223.0 A 17.0 17.0 0 0 0 38.9 209.6" pathLength="1" class="draw s3 arc"/>
<text x="52.6" y="217.7" class="lbl s3" text-anchor="middle">x</text>
<path d="M 63.2 189.8 A 48.0 48.0 0 0 0 52.2 181.3" pathLength="1" class="draw s4 arc"/>
<circle cx="58.0" cy="185.2" r="2.5" class="dot s4"/>
<text x="44.8" y="182.6" class="lbl s4" text-anchor="middle">D</text>
<line x1="208.5" y1="223.0" x2="58.0" y2="185.2" pathLength="1" class="draw s5 aux"/>
<path d="M 81.3 191.0 A 24.0 24.0 0 0 0 72.8 166.2" pathLength="1" class="draw s6 arc"/>
<path d="M 204.4 199.3 A 24.0 24.0 0 0 0 185.2 217.1" pathLength="1" class="draw s7 arc"/>
<path d="M 207.9 204.2 A 26.2 26.2 0 0 0 199.8 195.4" pathLength="1" class="draw s7 arc"/>
<line x1="208.5" y1="223.0" x2="171.9" y2="10.6" class="aux arrow s7"/>
<circle cx="175.9" cy="34.2" r="2.5" class="dot s7"/>
<text x="159.9" y="38.7" class="lbl s7" text-anchor="middle">A</text>
<line x1="58.0" y1="185.2" x2="175.9" y2="34.2" pathLength="1" class="draw s8 hl thick"/>
<line x1="28.5" y1="223.0" x2="208.5" y2="223.0" pathLength="1" class="draw s8 thick"/>
<line x1="175.9" y1="34.2" x2="208.5" y2="223.0" pathLength="1" class="draw s8 hl thick"/>
<line x1="28.5" y1="223.0" x2="58.0" y2="185.2" pathLength="1" class="draw s9 thick sD"/>
<line x1="197.1" y1="127.7" x2="187.3" y2="129.4" class="hl s9"/>
<line x1="120.9" y1="112.8" x2="113.0" y2="106.6" class="hl s9"/>
<line x1="300.5" y1="34.2" x2="435.5" y2="34.2" class="thick"/>
<text x="289.5" y="38.7" class="lbl" text-anchor="middle">a</text>
<line x1="300.5" y1="38.2" x2="300.5" y2="30.2" class="thin"/>
<line x1="435.5" y1="38.2" x2="435.5" y2="30.2" class="thin"/>
<line x1="300.5" y1="58.2" x2="336.5" y2="58.2" class="thick"/>
<text x="289.5" y="62.7" class="lbl" text-anchor="middle">d</text>
<line x1="300.5" y1="62.2" x2="300.5" y2="54.2" class="thin"/>
<line x1="336.5" y1="62.2" x2="336.5" y2="54.2" class="thin"/>
<line x1="300.5" y1="127.2" x2="357.7" y2="127.2" class=""/>
<line x1="300.5" y1="127.2" x2="332.5" y2="86.2" class=""/>
<path d="M 316.5 127.2 A 16.0 16.0 0 0 0 310.3 114.6" class="arc"/>
<text x="323.8" y="120.3" class="lbl" text-anchor="middle">x</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, কোনো ত্রিভুজের ভূমি $a$, ভূমি সংলগ্ন সূক্ষ্মকোণ $\angle x$ এবং অপর দুই বাহুর অন্তর $d$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: steps অঙ্কনের বিবরণ
1. **ভূমি ও কোণ:** যেকোনো রশ্মি $BF$ থেকে $BC=a$ কেটে নিই। $B$ বিন্দুতে $\angle CBE=\angle x$ আঁকি।
2. **অন্তর বসানো:** $BE$ রশ্মি থেকে $BD=d$ কেটে নিই।
3. **কোণ নকল:** $C, D$ যোগ করি। $DC$ রেখাংশের যে পাশে $E$ আছে, সেই পাশে $C$ বিন্দুতে $\angle DCA=\angle EDC$ আঁকি।
4. **শীর্ষবিন্দু:** $CA$ রশ্মি $BE$ রশ্মিকে $A$ বিন্দুতে ছেদ করে। তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACD$-এ $\angle ACD=\angle ADC$ | অঙ্কন অনুসারে $\angle DCA=\angle EDC$ |
| ২. $\therefore AD=AC$ | সমান কোণের বিপরীত বাহু সমান |
| ৩. $AB-AC=AB-AD=BD=d$ | ধাপ ২ এবং অঙ্কন অনুসারে $BD=d$ |
| ৪. $BC=a$ এবং $\angle ABC=\angle x$ | অঙ্কন অনুসারে |
| ৫. $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | তিনটি শর্তই পূরণ হয়েছে **(প্রমাণিত)** |

::: warn কোন কোণটি নকল করবে?
সম্পাদ্য ১-এ নকল করা হয় $\angle BDC$, কারণ $A$ থাকে $B$ ও $D$-এর মাঝখানে। সম্পাদ্য ২-এ নকল করতে হয় $\angle EDC$, কারণ $A$ থাকে $D$-এর **বাইরের দিকে**, $E$-এর পাশে। দুই ক্ষেত্রেই লক্ষ্য $\triangle ACD$-এর $D$ কোণটি $C$-তে বসানো।
:::

::: warn $d$ বেশি বড় হলে রশ্মি দুটি মেলে না
$d<a$ অবশ্যই লাগবে। কিন্তু এই পদ্ধতিতে $AB$ হয় বড় বাহু, আর তার জন্য আরেকটু শর্ত আছে: $\angle EDC$-কে সূক্ষ্মকোণ হতে হবে। $C$ থেকে $BE$-এর ওপর লম্ব $CM$ টানলে এর মানে $BD<BM$, অর্থাৎ $d<a\cos x$ ($\cos$ শিখবে নবম অধ্যায়ে; আপাতত $d<BM$ মনে রাখলেই চলে)।

যেমন $a=5$ সেমি, $\angle x=60^\circ$ হলে $a\cos60^\circ=2.5$ সেমি; তাই $d$ হতে হবে $2.5$ সেমির কম। $d$-এর মান $2.5$ সেমি বা তার বেশি (কিন্তু $5$ সেমির কম) হলে $AB$ বড় বাহু হতে পারে না; তখন কেবল $AC$-কে বড় বাহু ধরে নিচের কাজ (ক)-এর পদ্ধতিতে ত্রিভুজ আঁকা যায়।
:::

::: example উদাহরণ (অতিরিক্ত): মাপ দিয়ে সম্পাদ্য ২
একটি ত্রিভুজের ভূমি $a=5$ সেমি, ভূমি সংলগ্ন কোণ $60^\circ$ এবং অপর দুই বাহুর অন্তর $d=1$ সেমি (কোণ সংলগ্ন বাহুটি বড়)। ত্রিভুজটি আঁকো এবং অপর দুই বাহুর দৈর্ঘ্য যাচাই করো।

::: sol
**শর্ত যাচাই:** $60^\circ$ সূক্ষ্মকোণ, $d=1<5=a$ এবং $a\cos60^\circ=2.5>1$; তাই আঁকা সম্ভব।

::: fig চিত্র: $BC=5$ সেমি, $\angle B=60^\circ$, $BD=1$ সেমি
<svg viewBox="-20 0 276 300" width="291" class="anim">
<polygon points="167.2,34.1 31.2,269.6 201.2,269.6" class="fillC s8"/>
<line x1="31.2" y1="269.6" x2="238.6" y2="269.6" class="thin arrow s1"/>
<text x="238.6" y="287.1" class="lbl s1" text-anchor="middle">F</text>
<text x="19.7" y="282.1" class="lbl s1" text-anchor="middle">B</text>
<circle cx="31.2" cy="269.6" r="2.5" class="dot s1"/>
<path d="M 201.1 276.6 A 170.0 170.0 0 0 0 201.1 262.6" pathLength="1" class="draw s2 arc"/>
<text x="207.5" y="287.7" class="lbl s2" text-anchor="middle">C</text>
<text x="133.2" y="287.1" class="num s2" text-anchor="middle">5 সেমি</text>
<circle cx="201.2" cy="269.6" r="2.5" class="dot s2"/>
<line x1="31.2" y1="269.6" x2="180.8" y2="10.5" class="thin arrow s3"/>
<text x="192.1" y="21.5" class="lbl s3" text-anchor="middle">E</text>
<path d="M 48.2 269.6 A 17.0 17.0 0 0 0 39.7 254.9" pathLength="1" class="draw s3 arc"/>
<text x="60.0" y="260.1" class="num s3" text-anchor="middle">60°</text>
<path d="M 53.9 244.3 A 34.0 34.0 0 0 0 41.8 237.3" pathLength="1" class="draw s4 arc"/>
<circle cx="48.2" cy="240.2" r="2.5" class="dot s4"/>
<text x="35.0" y="237.6" class="lbl s4" text-anchor="middle">D</text>
<line x1="201.2" y1="269.6" x2="48.2" y2="240.2" pathLength="1" class="draw s5 aux"/>
<path d="M 71.8 244.7 A 24.0 24.0 0 0 0 60.2 219.4" pathLength="1" class="draw s6 arc"/>
<path d="M 197.8 245.9 A 24.0 24.0 0 0 0 177.6 265.1" pathLength="1" class="draw s7 arc"/>
<path d="M 201.4 250.6 A 27.8 27.8 0 0 0 193.2 242.0" pathLength="1" class="draw s7 arc"/>
<line x1="201.2" y1="269.6" x2="164.3" y2="13.9" class="aux arrow s7"/>
<circle cx="167.2" cy="34.1" r="2.5" class="dot s7"/>
<text x="151.2" y="38.6" class="lbl s7" text-anchor="middle">A</text>
<line x1="48.2" y1="240.2" x2="167.2" y2="34.1" pathLength="1" class="draw s8 hl thick"/>
<line x1="31.2" y1="269.6" x2="201.2" y2="269.6" pathLength="1" class="draw s8 thick"/>
<line x1="167.2" y1="34.1" x2="201.2" y2="269.6" pathLength="1" class="draw s8 hl thick"/>
<line x1="31.2" y1="269.6" x2="48.2" y2="240.2" pathLength="1" class="draw s9 thick sD"/>
<line x1="189.1" y1="151.1" x2="179.2" y2="152.5" class="hl s9"/>
<line x1="112.0" y1="139.6" x2="103.4" y2="134.6" class="hl s9"/>
<text x="85.2" y="128.6" class="num s9" text-anchor="middle">7 সেমি</text>
<text x="212.2" y="156.3" class="num s9" text-anchor="middle">7 সেমি</text>
<text x="30.0" y="256.9" class="num s9" text-anchor="end">1 সেমি</text>
</svg>
:::

**অঙ্কন:**

১. রশ্মি $BF$ থেকে $BC=5$ সেমি কেটে নিই। $B$ বিন্দুতে $\angle CBE=60^\circ$ আঁকি।

২. $BE$ থেকে $BD=1$ সেমি কেটে নিই এবং $C, D$ যোগ করি।

৩. $C$ বিন্দুতে, $DC$-এর যে পাশে $E$ আছে সেই পাশে, $\angle DCA=\angle EDC$ আঁকি। $CA$ রশ্মি $BE$-কে $A$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ। মাপলে $AB=8$ সেমি, $AC=7$ সেমি পাবে।

**হিসাব দিয়ে যাচাই:** ধরি $AB=c$ সেমি, তাহলে $AC=(c-1)$ সেমি। $A$ থেকে $BC$-এর ওপর লম্ব $AH$ টানলে $BH=\dfrac c2$, $AH^2=\dfrac{3c^2}{4}$ এবং $HC=5-\dfrac c2$ (দূরত্ব হিসেবে $\left\lvert 5-\dfrac c2\right\rvert$, বর্গ করলে একই)।

$$\begin{aligned}
(c-1)^2 &= \frac{3c^2}{4}+\left(5-\frac c2\right)^2 \\
c^2-2c+1 &= \frac{3c^2}{4}+25-5c+\frac{c^2}{4} \\
c^2-2c+1 &= c^2+25-5c \\
3c &= 24 \\
c &= 8
\end{aligned}$$

$\therefore AB=8$ সেমি, $AC=8-1=7$ সেমি এবং $AB-AC=1$ সেমি।

**উত্তর:** ত্রিভুজটি আঁকা হলো; $AB=8$ সেমি, $AC=7$ সেমি।
:::
:::

### পাঠ্যবইয়ের কাজ

::: task কাজ (ক) (পাঠ্যবই পৃষ্ঠা ১৪০)
প্রদত্ত কোণ সূক্ষ্মকোণ না হলে সম্পাদ্য ২-এর পদ্ধতিতে অঙ্কন সম্ভব নয়। কেন? এ ক্ষেত্রে ত্রিভুজটি আঁকার একটি উপায় বের করো।

::: sol
**কেন সম্ভব নয়:** ধরি $\angle x$ সমকোণ বা স্থূলকোণ, অর্থাৎ $\angle x\geq90^\circ$। আগের মতো $BE$ রশ্মিতে $BD=d$ নিই।

::: fig চিত্র: $\angle x$ স্থূলকোণ হলে $D$ ও $C$-এর দুই কোণই স্থূল, রশ্মি দুটি দূরে সরে যায়
<svg viewBox="0 0 304 192" width="310" class="anim">
<line x1="58.7" y1="161.1" x2="248.7" y2="161.1" class="thin arrow s1"/>
<line x1="58.7" y1="161.1" x2="8.0" y2="21.8" class="thin arrow s1"/>
<path d="M 74.7 161.1 A 16.0 16.0 0 0 0 53.2 146.0" pathLength="1" class="draw s1 arc"/>
<text x="73.0" y="145.1" class="lbl s1" text-anchor="middle">x</text>
<text x="47.2" y="173.6" class="lbl s1" text-anchor="middle">B</text>
<text x="215.8" y="179.6" class="lbl s1" text-anchor="middle">C</text>
<text x="21.2" y="21.5" class="lbl s1" text-anchor="middle">E</text>
<text x="248.7" y="178.6" class="lbl s1" text-anchor="middle">F</text>
<path d="M 49.8 116.3 A 45.6 45.6 0 0 0 36.7 121.1" pathLength="1" class="draw s2 arc"/>
<circle cx="43.1" cy="118.2" r="2.5" class="dot s2"/>
<text x="28.3" y="125.3" class="lbl s2" text-anchor="middle">D</text>
<text x="38.7" y="148.6" class="lbl s2" text-anchor="middle">d</text>
<line x1="43.1" y1="118.2" x2="210.7" y2="161.1" pathLength="1" class="draw s3 aux"/>
<path d="M 66.3 124.1 A 24.0 24.0 0 0 0 34.9 95.6" pathLength="1" class="draw s4 arc"/>
<path d="M 228.7 145.2 A 24.0 24.0 0 0 0 187.4 155.1" pathLength="1" class="draw s5 arc"/>
<line x1="210.7" y1="161.1" x2="296.3" y2="85.8" class="aux arrow s5"/>
<circle cx="58.7" cy="161.1" r="2.5" class="dot s1"/>
<circle cx="210.7" cy="161.1" r="2.5" class="dot s1"/>
<text x="77.0" y="88.8" class="bn small tB s4" text-anchor="middle">স্থূলকোণ</text>
<text x="209.2" y="123.6" class="bn small tB s5" text-anchor="middle">স্থূলকোণ</text>
<text x="146.1" y="47.8" class="bn b tB s6" text-anchor="middle">রশ্মি দুটি মেলে না</text>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle EDC=\angle DBC+\angle BCD=\angle x+\angle BCD$ | $\triangle BCD$-এর বহিঃস্থ কোণ = বিপরীত অন্তঃস্থ দুই কোণের সমষ্টি |
| ২. $\therefore \angle EDC>90^\circ$ | $\angle x\geq90^\circ$ এবং $\angle BCD>0^\circ$ |
| ৩. $C$-তে $\angle DCA=\angle EDC$ আঁকলে $\angle DCA+\angle EDC>180^\circ$ | দুটি স্থূলকোণের সমষ্টি |
| ৪. $\therefore CA$ ও $BE$ রশ্মি ছেদ করে না, $A$ পাওয়া যায় না | ত্রিভুজের দুই কোণের সমষ্টি $180^\circ$-এর কম হতে হয় |

আসল কারণটি সহজ: $\angle B$ সমকোণ বা স্থূলকোণ হলে সেটিই ত্রিভুজের বৃহত্তম কোণ, তাই তার বিপরীত বাহু $AC$ বৃহত্তম। তখন $AC>AB$; অন্তর $d$ হবে $AC-AB$, কখনোই $AB-AC$ নয়।

**উপায়:** এবার $AC-AB=d$ চাই। তাই $AB$ থেকে $d$ *কাটা* নয়, $AB$-এর সাথে $d$ *জোড়া* দিতে হবে। $D$ বিন্দুটি নিই $EB$-এর **বর্ধিতাংশে**, $B$-এর অপর পাশে। তাহলে $AD=AB+d$, আর $AD=AC$ হলেই কাজ শেষ।

::: fig চিত্র: $\angle x$ স্থূলকোণ; $BD=d$ বসানো হয়েছে $EB$-এর বর্ধিতাংশে
<svg viewBox="0 0 388 288" width="400" class="anim">
<polygon points="30.9,48.5 77.1,175.4 221.1,175.4" class="fillA s8"/>
<line x1="77.1" y1="175.4" x2="257.1" y2="175.4" class="thin arrow s1"/>
<text x="257.1" y="192.9" class="lbl s1" text-anchor="middle">F</text>
<path d="M 220.9 182.4 A 144.0 144.0 0 0 0 220.9 168.4" pathLength="1" class="draw s1 arc"/>
<circle cx="77.1" cy="175.4" r="2.5" class="dot s1"/>
<circle cx="221.1" cy="175.4" r="2.5" class="dot s1"/>
<text x="61.6" y="184.0" class="lbl s1" text-anchor="middle">B</text>
<text x="228.6" y="192.9" class="lbl s1" text-anchor="middle">C</text>
<text x="163.5" y="167.9" class="lbl s1" text-anchor="middle">a</text>
<line x1="77.1" y1="175.4" x2="21.1" y2="21.4" class="thin arrow s2"/>
<text x="33.3" y="21.5" class="lbl s2" text-anchor="middle">E</text>
<path d="M 93.1 175.4 A 16.0 16.0 0 0 0 71.6 160.3" pathLength="1" class="draw s2 arc"/>
<text x="93.2" y="160.7" class="lbl s2" text-anchor="middle">x</text>
<line x1="77.1" y1="175.4" x2="115.3" y2="280.2" class="dash aux s3"/>
<path d="M 102.5 265.5 A 93.6 93.6 0 0 0 115.6 260.7" pathLength="1" class="draw s4 arc"/>
<circle cx="109.1" cy="263.3" r="2.5" class="dot s4"/>
<text x="94.1" y="273.3" class="lbl s4" text-anchor="middle">D</text>
<text x="80.9" y="228.3" class="lbl s4" text-anchor="middle">d</text>
<line x1="109.1" y1="263.3" x2="221.1" y2="175.4" pathLength="1" class="draw s5 aux"/>
<path d="M 128.0 248.5 A 24.0 24.0 0 0 0 100.9 240.8" pathLength="1" class="draw s6 arc"/>
<path d="M 201.1 162.1 A 24.0 24.0 0 0 0 202.2 190.2" pathLength="1" class="draw s7 arc"/>
<path d="M 207.1 162.5 A 28.2 28.2 0 0 0 195.2 162.9" pathLength="1" class="draw s7 arc"/>
<line x1="221.1" y1="175.4" x2="10.0" y2="34.5" class="aux arrow s7"/>
<circle cx="30.9" cy="48.5" r="2.5" class="dot s7"/>
<text x="17.0" y="62.8" class="lbl s7" text-anchor="middle">A</text>
<line x1="77.1" y1="175.4" x2="221.1" y2="175.4" pathLength="1" class="draw s8 thick"/>
<line x1="30.9" y1="48.5" x2="221.1" y2="175.4" pathLength="1" class="draw s8 hl thick"/>
<line x1="109.1" y1="263.3" x2="30.9" y2="48.5" pathLength="1" class="draw s9 hl thick"/>
<line x1="128.8" y1="107.8" x2="123.2" y2="116.1" class="hl s9"/>
<line x1="74.7" y1="154.2" x2="65.3" y2="157.6" class="hl s9"/>
<line x1="293.1" y1="48.5" x2="379.5" y2="48.5" class="thick"/>
<text x="282.1" y="53.0" class="lbl" text-anchor="middle">a</text>
<line x1="293.1" y1="52.5" x2="293.1" y2="44.5" class="thin"/>
<line x1="379.5" y1="52.5" x2="379.5" y2="44.5" class="thin"/>
<line x1="293.1" y1="72.5" x2="349.3" y2="72.5" class="thick"/>
<text x="282.1" y="77.0" class="lbl" text-anchor="middle">d</text>
<line x1="293.1" y1="76.5" x2="293.1" y2="68.5" class="thin"/>
<line x1="349.3" y1="76.5" x2="349.3" y2="68.5" class="thin"/>
<line x1="310.9" y1="149.4" x2="368.1" y2="149.4" class=""/>
<line x1="310.9" y1="149.4" x2="293.1" y2="100.5" class=""/>
<path d="M 326.9 149.4 A 16.0 16.0 0 0 0 305.4 134.3" class="arc"/>
<text x="324.7" y="134.2" class="lbl" text-anchor="middle">x</text>
</svg>
:::

::: steps অঙ্কনের বিবরণ
1. **ভূমি ও কোণ:** রশ্মি $BF$ থেকে $BC=a$ কেটে নিই। $B$ বিন্দুতে $\angle CBE=\angle x$ আঁকি।
2. **উল্টো দিকে $d$:** $EB$-কে $B$-এর দিকে বর্ধিত করে বর্ধিতাংশ থেকে $BD=d$ কেটে নিই।
3. **কোণ নকল:** $C, D$ যোগ করি। $DC$-এর যে পাশে $B$ আছে, সেই পাশে $C$ বিন্দুতে $\angle DCA=\angle BDC$ আঁকি।
4. **শীর্ষবিন্দু:** $CA$ রশ্মি $BE$ রশ্মিকে $A$ বিন্দুতে ছেদ করে। তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACD$-এ $\angle ACD=\angle ADC$ | অঙ্কন অনুসারে |
| ২. $\therefore AC=AD$ | সমান কোণের বিপরীত বাহু সমান |
| ৩. $AC-AB=AD-AB=BD=d$ | $B$ বিন্দু $A$ ও $D$-এর মাঝখানে |
| ৪. $BC=a$ এবং $\angle ABC=\angle x$ | অঙ্কন অনুসারে |
| ৫. $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | **(প্রমাণিত)** |

**কখন সম্ভব:** $d<a$ হতে হবে। $\angle x$ সমকোণ হলে এটুকুই যথেষ্ট। $\angle x$ স্থূলকোণ হলে $\angle BDC$-কেও সূক্ষ্মকোণ হতে হবে; অর্থাৎ $C$ থেকে $EB$-এর বর্ধিতাংশের ওপর লম্ব $CM$ টানলে $d>BM$ হওয়া চাই।

**মিলিয়ে দেখার মতো মাপ:** $\angle x=90^\circ$, $a=4$ সেমি, $d=2$ সেমি নিলে $AB=3$ সেমি, $AC=5$ সেমি পাবে। $\angle x=120^\circ$, $a=5$ সেমি, $d=4$ সেমি নিলে $AB=3$ সেমি, $AC=7$ সেমি পাবে।
:::
:::

::: task কাজ (খ) (পাঠ্যবই পৃষ্ঠা ১৪০)
ত্রিভুজের ভূমি, ভূমি সংলগ্ন একটি সূক্ষ্মকোণ ও অপর দুই বাহুর অন্তর দেওয়া আছে। বিকল্প পদ্ধতিতে ত্রিভুজটি আঁকো।

::: sol
**বিশেষ নির্বচন:** মনে করি, ভূমি $a$, ভূমি সংলগ্ন সূক্ষ্মকোণ $\angle x$ এবং অপর দুই বাহুর অন্তর $d$ দেওয়া আছে। কোণ নকল না করে $CD$-এর লম্বদ্বিখণ্ডক দিয়ে ত্রিভুজটি আঁকব।

::: fig চিত্র: সম্পাদ্য ২-এর বিকল্প পদ্ধতি ($CD$-এর লম্বদ্বিখণ্ডক $PQ$)
<svg viewBox="0 0 443 292" width="430" class="anim">
<polygon points="175.9,34.2 28.5,223.0 208.5,223.0" class="fillC s8"/>
<line x1="28.5" y1="223.0" x2="252.5" y2="223.0" class="thin arrow s1"/>
<text x="252.5" y="240.5" class="lbl s1" text-anchor="middle">F</text>
<text x="17.0" y="235.5" class="lbl s1" text-anchor="middle">B</text>
<circle cx="28.5" cy="223.0" r="2.5" class="dot s1"/>
<path d="M 208.3 230.0 A 180.0 180.0 0 0 0 208.3 216.0" pathLength="1" class="draw s2 arc"/>
<text x="214.8" y="241.1" class="lbl s2" text-anchor="middle">C</text>
<text x="136.5" y="240.5" class="lbl s2" text-anchor="middle">a</text>
<circle cx="208.5" cy="223.0" r="2.5" class="dot s2"/>
<line x1="28.5" y1="223.0" x2="195.6" y2="9.0" class="thin arrow s3"/>
<text x="205.9" y="21.5" class="lbl s3" text-anchor="middle">E</text>
<path d="M 45.5 223.0 A 17.0 17.0 0 0 0 38.9 209.6" pathLength="1" class="draw s3 arc"/>
<text x="52.6" y="217.7" class="lbl s3" text-anchor="middle">x</text>
<path d="M 63.2 189.8 A 48.0 48.0 0 0 0 52.2 181.3" pathLength="1" class="draw s4 arc"/>
<circle cx="58.0" cy="185.2" r="2.5" class="dot s4"/>
<text x="44.8" y="182.6" class="lbl s4" text-anchor="middle">D</text>
<line x1="208.5" y1="223.0" x2="58.0" y2="185.2" pathLength="1" class="draw s5 aux"/>
<path d="M 152.3 150.3 A 100.6 100.6 0 0 0 144.6 134.1" pathLength="1" class="draw s6 arc"/>
<path d="M 110.2 271.1 A 100.6 100.6 0 0 0 124.6 260.5" pathLength="1" class="draw s6 arc"/>
<path d="M 156.3 137.0 A 100.6 100.6 0 0 0 141.8 147.6" pathLength="1" class="draw s6 arc"/>
<path d="M 114.1 257.8 A 100.6 100.6 0 0 0 121.9 274.1" pathLength="1" class="draw s6 arc"/>
<line x1="182.3" y1="9.0" x2="113.3" y2="283.6" pathLength="1" class="draw s7 aux"/>
<line x1="135.4" y1="195.3" x2="144.2" y2="197.5" class="thin s7"/>
<line x1="144.2" y1="197.5" x2="142.0" y2="206.3" class="thin s7"/>
<text x="166.3" y="150.9" class="lbl s7" text-anchor="middle">P</text>
<text x="99.2" y="266.0" class="lbl s7" text-anchor="middle">Q</text>
<text x="119.5" y="218.5" class="lbl s7" text-anchor="middle">R</text>
<circle cx="133.2" cy="204.1" r="2.5" class="dot s7"/>
<circle cx="175.9" cy="34.2" r="2.5" class="dot s7"/>
<text x="159.9" y="38.7" class="lbl s7" text-anchor="middle">A</text>
<line x1="96.8" y1="200.1" x2="99.3" y2="190.4" class=" s7"/>
<line x1="92.0" y1="198.8" x2="94.4" y2="189.1" class=" s7"/>
<line x1="172.1" y1="219.0" x2="174.5" y2="209.3" class=" s7"/>
<line x1="167.2" y1="217.8" x2="169.7" y2="208.1" class=" s7"/>
<line x1="58.0" y1="185.2" x2="175.9" y2="34.2" pathLength="1" class="draw s8 hl thick"/>
<line x1="28.5" y1="223.0" x2="208.5" y2="223.0" pathLength="1" class="draw s8 thick"/>
<line x1="175.9" y1="34.2" x2="208.5" y2="223.0" pathLength="1" class="draw s8 hl thick"/>
<line x1="28.5" y1="223.0" x2="58.0" y2="185.2" pathLength="1" class="draw s9 thick sD"/>
<line x1="197.1" y1="127.7" x2="187.3" y2="129.4" class="hl s9"/>
<line x1="120.9" y1="112.8" x2="113.0" y2="106.6" class="hl s9"/>
<line x1="300.5" y1="34.2" x2="435.5" y2="34.2" class="thick"/>
<text x="289.5" y="38.7" class="lbl" text-anchor="middle">a</text>
<line x1="300.5" y1="38.2" x2="300.5" y2="30.2" class="thin"/>
<line x1="435.5" y1="38.2" x2="435.5" y2="30.2" class="thin"/>
<line x1="300.5" y1="58.2" x2="336.5" y2="58.2" class="thick"/>
<text x="289.5" y="62.7" class="lbl" text-anchor="middle">d</text>
<line x1="300.5" y1="62.2" x2="300.5" y2="54.2" class="thin"/>
<line x1="336.5" y1="62.2" x2="336.5" y2="54.2" class="thin"/>
<line x1="300.5" y1="127.2" x2="357.7" y2="127.2" class=""/>
<line x1="300.5" y1="127.2" x2="332.5" y2="86.2" class=""/>
<path d="M 316.5 127.2 A 16.0 16.0 0 0 0 310.3 114.6" class="arc"/>
<text x="323.8" y="120.3" class="lbl" text-anchor="middle">x</text>
</svg>
:::

::: steps অঙ্কনের বিবরণ (বিকল্প)
1. **ভূমি ও কোণ:** রশ্মি $BF$ থেকে $BC=a$ কেটে নিই। $B$ বিন্দুতে $\angle CBE=\angle x$ আঁকি।
2. **অন্তর বসানো:** $BE$ রশ্মি থেকে $BD=d$ কেটে নিই এবং $C, D$ যোগ করি।
3. **লম্বদ্বিখণ্ডক:** $CD$-এর অর্ধেকের বেশি ব্যাসার্ধ নিয়ে $C$ ও $D$ কেন্দ্র থেকে দুই পাশে চাপ এঁকে লম্বদ্বিখণ্ডক $PQ$ আঁকি। $PQ$, $CD$-কে $R$ বিন্দুতে ছেদ করে।
4. **শীর্ষবিন্দু:** $PQ$-কে বর্ধিত করলে $BE$ রশ্মিকে $A$ বিন্দুতে ছেদ করে। $A, C$ যোগ করি। তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACR$ ও $\triangle ADR$-এ $CR=DR$ | $R$, $CD$-এর মধ্যবিন্দু |
| ২. $AR=AR$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle ARC=$ অন্তর্ভুক্ত $\angle ARD$ | $PQ\perp CD$, তাই প্রত্যেকে সমকোণ |
| ৪. $\therefore \triangle ACR\cong\triangle ADR$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore AC=AD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |
| ৬. $AB-AC=AB-AD=BD=d$ | ধাপ ৫ ও অঙ্কন অনুসারে |
| ৭. $BC=a$, $\angle ABC=\angle x$; $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | অঙ্কন অনুসারে **(প্রমাণিত)** |
:::
:::

### সমষ্টি না অন্তর: পাশাপাশি তুলনা

::: compare সম্পাদ্য ১ বনাম সম্পাদ্য ২
| বৈশিষ্ট্য | সম্পাদ্য ১ (সমষ্টি) | সম্পাদ্য ২ (অন্তর) |
|---|---|---|
| দেওয়া আছে | $a,\ \angle x,\ s$ | $a,\ \angle x,\ d$ |
| $\angle x$ | যেকোনো কোণ ($180^\circ$-এর ছোট) | সূক্ষ্মকোণ |
| আবশ্যিক শর্ত | $s>a$ | $d<a$; $AB$ বড় হলে $d<a\cos x$ |
| $D$ বসাও | $BD=s$ | $BD=d$ |
| বিন্দুর ক্রম | $B, A, D$ | $B, D, A$ |
| $C$-তে নকল করো | $\angle BDC$ | $\angle EDC$ |
| মূল যুক্তি | $BA+AC=BA+AD=BD$ | $AB-AC=AB-AD=BD$ |
| বিকল্প | $CD$-এর লম্বদ্বিখণ্ডক | $CD$-এর লম্বদ্বিখণ্ডক |
:::

::: tree প্রশ্ন দেখে পদ্ধতি বাছাই
- **ভূমি ও একটি সংলগ্ন কোণ দেওয়া**
  - **সমষ্টি $s$ দেওয়া** — $BD=s$ নাও, $\angle x$ যেমনই হোক
  - **অন্তর $d$ দেওয়া**
    - **$AB$ বড়** — $\angle x$ সূক্ষ্ম; $D$ নাও $BE$ রশ্মিতে
    - **$AC$ বড়** — $\angle x$ সমকোণ বা স্থূল হলে সবসময়, সূক্ষ্ম হলেও হতে পারে; $D$ নাও $EB$-এর বর্ধিতাংশে
:::

::: tip পরীক্ষায় দ্রুত মনে রাখার উপায়
সব ক্ষেত্রেই ক্রম এক: **ভূমি → কোণ → $D$ → $CD$ যোগ → $AC=AD$ বানাও**। শেষ ধাপটি দুইভাবে করা যায়: $C$-তে কোণ নকল, অথবা $CD$-এর লম্বদ্বিখণ্ডক। অঙ্কনের দাগ (চাপগুলো) মুছবে না এবং প্রদত্ত $a$, $s$ বা $d$, $\angle x$ আলাদা করে এঁকে দেখাবে।
:::
