## ৭.২ ত্রিভুজ সংক্রান্ত সম্পাদ্য ১ ও ২

ছয়টি মৌলিক অঙ্কনে ত্রিভুজের বাহু বা কোণ সরাসরি দেওয়া থাকে। কিন্তু অনেক সময় বাহু দুটি আলাদা করে না দিয়ে তাদের **সমষ্টি** বা **অন্তর** দেওয়া হয়। তখন সরাসরি শীর্ষবিন্দু পাওয়া যায় না; আগে একটি সহায়ক বিন্দু $D$ বসিয়ে একটি *সমদ্বিবাহু ত্রিভুজ* বানাতে হয়। এই অংশের দুটি সম্পাদ্যই এই এক বুদ্ধিতে চলে।

::: cards দুই সম্পাদ্যে কী দেওয়া থাকে
- **সম্পাদ্য ১: সমষ্টি**
  ভূমি $a$, ভূমি সংলগ্ন $\angle x$ এবং $AB+AC=s$
- **সম্পাদ্য ২: অন্তর**
  ভূমি $a$, ভূমি সংলগ্ন সূক্ষ্মকোণ $\angle x$ এবং $AB-AC=d$
- **দুটিরই চাবিকাঠি**
  এমন $D$ নাও, যেন $AD=AC$ হয়; তাহলে $\triangle ACD$ সমদ্বিবাহু
:::

### সম্পাদ্য ১: ভূমি, ভূমি সংলগ্ন একটি কোণ ও অপর দুই বাহুর সমষ্টি

::: concept সুতা ভাঁজ করার বুদ্ধি
$s$ দৈর্ঘ্যের একটি সুতার এক প্রান্ত $B$-তে আটকে $\angle x$ কোণে টানটান করে ধরো; অন্য প্রান্ত হলো $D$। এবার সুতার মাঝের কোনো বিন্দু $A$-তে চেপে ধরে বাকি অংশ $AD$ ঘুরিয়ে নামাও, যেন $D$ প্রান্তটি ঠিক $C$-তে পড়ে। সুতার দৈর্ঘ্য বদলায়নি, তাই $BA+AC=BA+AD=s$।

প্রশ্ন শুধু একটাই: $A$ কোথায়? এমন জায়গায়, যেখান থেকে $C$ ও $D$ সমান দূরে, অর্থাৎ $AC=AD$।
:::

::: fig চিত্র: $AD$ অংশটি $A$-কে কেন্দ্র করে ঘুরে $AC$ হয়; $BD=s$ সুতাটি ভাঁজ হয়ে ত্রিভুজের দুই বাহু
<svg viewBox="0 0 212 232" width="300">
<polygon points="113.9,107.9 28.5,202.8 165.3,202.8" class="fillA"/>
<line x1="113.9" y1="107.9" x2="186.1" y2="27.7" class="dash aux"/>
<line x1="165.3" y1="202.8" x2="186.1" y2="27.7" class="dash thin"/>
<path d="M 165.3 202.8 A 107.9 107.9 0 0 0 186.1 27.7" class="arc dash"/>
<line x1="113.9" y1="107.9" x2="186.1" y2="27.7" class="hl thick"><animateTransform attributeName="transform" type="rotate" values="0 113.9 107.9;109.6 113.9 107.9;109.6 113.9 107.9;0 113.9 107.9" keyTimes="0;0.4;0.6;1" dur="5s" repeatCount="indefinite"/></line>
<circle cx="113.9" cy="107.9" r="2.5" class="dot"/>
<text x="103.2" y="103.4" class="lbl" text-anchor="middle">A</text>
<circle cx="28.5" cy="202.8" r="2.5" class="dot"/>
<text x="17.0" y="215.3" class="lbl" text-anchor="middle">B</text>
<circle cx="165.3" cy="202.8" r="2.5" class="dot"/>
<text x="172.3" y="219.4" class="lbl" text-anchor="middle">C</text>
<circle cx="186.1" cy="27.7" r="2.5" class="dot"/>
<text x="195.1" y="21.5" class="lbl" text-anchor="middle">D</text>
<text x="82.0" y="97.0" class="lbl tB" text-anchor="middle">s</text>
</svg>
:::

::: formula সম্পাদ্য ১
ত্রিভুজের ভূমি $a$, ভূমি সংলগ্ন একটি কোণ $\angle x$ এবং অপর দুই বাহুর সমষ্টি $s$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

**আঁকার শর্ত:** $s>a$ (ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বৃহত্তর)।
:::

::: fig চিত্র: সম্পাদ্য ১ (কোণ নকল করে)। ডানে প্রদত্ত উপাত্ত; সেগুলো ছোট স্কেলে দেখানো
<svg viewBox="0 0 437 264" width="430" class="anim">
<polygon points="118.4,133.9 28.5,233.8 172.5,233.8" class="fillA s9"/>
<line x1="28.5" y1="233.8" x2="216.5" y2="233.8" class="thin arrow s1"/>
<text x="216.5" y="251.3" class="lbl s1" text-anchor="middle">E</text>
<text x="17.0" y="246.3" class="lbl s1" text-anchor="middle">B</text>
<circle cx="28.5" cy="233.8" r="2.5" class="dot s1"/>
<path d="M 172.3 240.8 A 144.0 144.0 0 0 0 172.3 226.8" pathLength="1" class="draw s2 arc"/>
<text x="178.8" y="251.9" class="lbl s2" text-anchor="middle">C</text>
<text x="100.5" y="251.3" class="lbl s2" text-anchor="middle">a</text>
<circle cx="172.5" cy="233.8" r="2.5" class="dot s2"/>
<line x1="28.5" y1="233.8" x2="215.8" y2="25.7" class="thin arrow s3"/>
<text x="206.2" y="21.5" class="lbl s3" text-anchor="middle">F</text>
<path d="M 48.5 233.8 A 20.0 20.0 0 0 0 41.9 218.9" pathLength="1" class="draw s3 arc"/>
<text x="55.9" y="226.1" class="lbl s3" text-anchor="middle">x</text>
<path d="M 199.5 54.2 A 248.0 248.0 0 0 0 189.1 44.9" pathLength="1" class="draw s4 arc"/>
<circle cx="194.4" cy="49.5" r="2.5" class="dot s4"/>
<text x="209.1" y="57.1" class="lbl s4" text-anchor="middle">D</text>
<line x1="172.5" y1="233.8" x2="194.4" y2="49.5" pathLength="1" class="draw s5 aux"/>
<path d="M 178.4 67.3 A 24.0 24.0 0 0 0 191.6 73.3" pathLength="1" class="draw s6 arc"/>
<path d="M 175.3 209.9 A 24.0 24.0 0 0 0 161.0 212.7" pathLength="1" class="draw s7 arc"/>
<path d="M 161.2 206.7 A 14.5 14.5 0 0 0 163.3 218.2" pathLength="1" class="draw s7 arc"/>
<line x1="172.5" y1="233.8" x2="104.1" y2="107.5" class="aux arrow s8"/>
<text x="87.6" y="115.9" class="lbl s8" text-anchor="middle">G</text>
<circle cx="118.4" cy="133.9" r="2.5" class="dot s8"/>
<text x="101.4" y="137.8" class="lbl s8" text-anchor="middle">A</text>
<line x1="118.4" y1="133.9" x2="28.5" y2="233.8" pathLength="1" class="draw s9 thick"/>
<line x1="28.5" y1="233.8" x2="172.5" y2="233.8" pathLength="1" class="draw s9 thick"/>
<line x1="118.4" y1="133.9" x2="172.5" y2="233.8" pathLength="1" class="draw s9 hl thick"/>
<line x1="118.4" y1="133.9" x2="194.4" y2="49.5" pathLength="1" class="draw s10 hl thick"/>
<line x1="149.8" y1="181.5" x2="141.0" y2="186.2" class="hl s10"/>
<line x1="152.7" y1="88.3" x2="160.1" y2="95.0" class="hl s10"/>
<line x1="292.5" y1="49.5" x2="371.7" y2="49.5" class="thick"/>
<text x="281.5" y="54.0" class="lbl" text-anchor="middle">a</text>
<line x1="292.5" y1="53.5" x2="292.5" y2="45.5" class="thin"/>
<line x1="371.7" y1="53.5" x2="371.7" y2="45.5" class="thin"/>
<line x1="292.5" y1="73.5" x2="428.9" y2="73.5" class="thick"/>
<text x="281.5" y="78.0" class="lbl" text-anchor="middle">s</text>
<line x1="292.5" y1="77.5" x2="292.5" y2="69.5" class="thin"/>
<line x1="428.9" y1="77.5" x2="428.9" y2="69.5" class="thin"/>
<line x1="292.5" y1="140.1" x2="349.7" y2="140.1" class=""/>
<line x1="292.5" y1="140.1" x2="327.3" y2="101.5" class=""/>
<path d="M 308.5 140.1 A 16.0 16.0 0 0 0 303.2 128.2" class="arc"/>
<text x="316.2" y="134.0" class="lbl" text-anchor="middle">x</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, কোনো ত্রিভুজের ভূমি $a$, ভূমি সংলগ্ন একটি কোণ $\angle x$ এবং অপর দুই বাহুর সমষ্টি $s$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: steps অঙ্কনের বিবরণ
1. **ভূমি ও কোণ:** যেকোনো রশ্মি $BE$ থেকে $BC=a$ কেটে নিই। $B$ বিন্দুতে $\angle CBF=\angle x$ আঁকি।
2. **সমষ্টি বসানো:** $BF$ রশ্মি থেকে $BD=s$ কেটে নিই।
3. **কোণ নকল:** $C, D$ যোগ করি। $DC$ রেখাংশের যে পাশে $B$ আছে, সেই পাশে $C$ বিন্দুতে $\angle DCG=\angle BDC$ আঁকি।
4. **শীর্ষবিন্দু:** $CG$ রশ্মি $BD$-কে $A$ বিন্দুতে ছেদ করে। তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACD$-এ $\angle ACD=\angle ADC$ | অঙ্কন অনুসারে $\angle DCG=\angle BDC$ |
| ২. $\therefore AC=AD$ | ত্রিভুজের সমান কোণের বিপরীত বাহু সমান |
| ৩. $BA+AC=BA+AD=BD=s$ | ধাপ ২ এবং অঙ্কন অনুসারে $BD=s$ |
| ৪. $BC=a$ এবং $\angle ABC=\angle x$ | অঙ্কন অনুসারে |
| ৫. $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | তিনটি শর্তই পূরণ হয়েছে **(প্রমাণিত)** |

::: tip কম্পাস দিয়ে $\angle BDC$ নকল করার নিয়ম
$D$-কে কেন্দ্র করে একটি চাপ আঁকো, যা $DB$ ও $DC$-কে ছেদ করে। **একই ব্যাসার্ধে** $C$-কে কেন্দ্র করে আরেকটি চাপ আঁকো, যা $CD$-কে ছেদ করে। এবার প্রথম চাপের দুই ছেদবিন্দুর দূরত্ব কম্পাসে মেপে দ্বিতীয় চাপের ওপর $CD$ থেকে কেটে নাও। কাটা বিন্দু দিয়ে $C$ থেকে রশ্মি টানলেই $CG$।
:::

::: warn $s\leq a$ হলে ত্রিভুজ হয় না
- $s>a$ হলে $\triangle BCD$-এ $BD>BC$, তাই $\angle BCD>\angle BDC$। ফলে $CG$ রশ্মি $\angle BCD$-এর ভেতরে থাকে এবং $B$ ও $D$-এর মাঝখানে $A$ পাওয়া যায়।
- $s=a$ হলে $\angle BCD=\angle BDC$; $CG$ গিয়ে $B$-তেই পড়ে, ত্রিভুজ তৈরি হয় না।
- $s<a$ হলে $CG$ রশ্মি $BD$ রেখাংশকে ছেদই করে না।

তাই আঁকার আগে $s>a$ মিলিয়ে নাও। আরেকটি ভুল: $\angle DCG$-কে $DC$-এর উল্টো পাশে আঁকা। কোণটি $B$ যে পাশে, সেই পাশেই হবে।
:::

### সম্পাদ্য ১-এর বিকল্প পদ্ধতি: লম্বদ্বিখণ্ডক

::: concept কেন লম্বদ্বিখণ্ডক কাজ করে
আমাদের দরকার $BD$-এর ওপর এমন বিন্দু $A$, যা $C$ ও $D$ থেকে সমান দূরে। $CD$-এর লম্বদ্বিখণ্ডকের (একে লম্ব সমদ্বিখণ্ডকও বলে) *প্রতিটি* বিন্দুই $C$ ও $D$ থেকে সমদূরবর্তী। তাই লম্বদ্বিখণ্ডক যেখানে $BD$-কে কাটে, সেটিই $A$। কোণ নকল করতে হয় না।
:::

::: fig চিত্র: সম্পাদ্য ১-এর বিকল্প পদ্ধতি ($CD$-এর লম্বদ্বিখণ্ডক $PQ$)
<svg viewBox="0 0 469 264" width="430" class="anim">
<polygon points="118.4,133.9 28.5,233.8 172.5,233.8" class="fillA s8"/>
<line x1="28.5" y1="233.8" x2="216.5" y2="233.8" class="thin arrow s1"/>
<text x="216.5" y="251.3" class="lbl s1" text-anchor="middle">E</text>
<text x="17.0" y="246.3" class="lbl s1" text-anchor="middle">B</text>
<circle cx="28.5" cy="233.8" r="2.5" class="dot s1"/>
<path d="M 172.3 240.8 A 144.0 144.0 0 0 0 172.3 226.8" pathLength="1" class="draw s2 arc"/>
<text x="178.8" y="251.9" class="lbl s2" text-anchor="middle">C</text>
<text x="100.5" y="251.3" class="lbl s2" text-anchor="middle">a</text>
<circle cx="172.5" cy="233.8" r="2.5" class="dot s2"/>
<line x1="28.5" y1="233.8" x2="215.8" y2="25.7" class="thin arrow s3"/>
<text x="206.2" y="21.5" class="lbl s3" text-anchor="middle">F</text>
<path d="M 48.5 233.8 A 20.0 20.0 0 0 0 41.9 218.9" pathLength="1" class="draw s3 arc"/>
<text x="55.9" y="226.1" class="lbl s3" text-anchor="middle">x</text>
<path d="M 199.5 54.2 A 248.0 248.0 0 0 0 189.1 44.9" pathLength="1" class="draw s4 arc"/>
<circle cx="194.4" cy="49.5" r="2.5" class="dot s4"/>
<text x="209.1" y="57.1" class="lbl s4" text-anchor="middle">D</text>
<line x1="172.5" y1="233.8" x2="194.4" y2="49.5" pathLength="1" class="draw s5 aux"/>
<path d="M 97.3 125.1 A 132.1 132.1 0 0 0 83.3 136.4" pathLength="1" class="draw s6 arc"/>
<path d="M 282.1 160.0 A 132.1 132.1 0 0 0 271.0 145.8" pathLength="1" class="draw s6 arc"/>
<path d="M 84.8 123.2 A 132.1 132.1 0 0 0 95.9 137.4" pathLength="1" class="draw s6 arc"/>
<path d="M 269.6 158.1 A 132.1 132.1 0 0 0 283.6 146.9" pathLength="1" class="draw s6 arc"/>
<line x1="76.2" y1="128.9" x2="290.7" y2="154.4" pathLength="1" class="draw s7 aux"/>
<line x1="174.5" y1="140.6" x2="175.6" y2="131.6" class="thin s7"/>
<line x1="175.6" y1="131.6" x2="184.5" y2="132.7" class="thin s7"/>
<text x="83.8" y="150.8" class="lbl s7" text-anchor="middle">P</text>
<text x="280.7" y="173.8" class="lbl s7" text-anchor="middle">Q</text>
<text x="190.5" y="162.7" class="lbl s7" text-anchor="middle">R</text>
<circle cx="183.4" cy="141.6" r="2.5" class="dot s7"/>
<circle cx="118.4" cy="133.9" r="2.5" class="dot s7"/>
<text x="110.4" y="123.4" class="lbl s7" text-anchor="middle">A</text>
<line x1="183.7" y1="97.4" x2="193.6" y2="98.6" class=" s7"/>
<line x1="184.3" y1="92.5" x2="194.2" y2="93.7" class=" s7"/>
<line x1="172.7" y1="189.6" x2="182.6" y2="190.8" class=" s7"/>
<line x1="173.3" y1="184.6" x2="183.2" y2="185.8" class=" s7"/>
<line x1="118.4" y1="133.9" x2="28.5" y2="233.8" pathLength="1" class="draw s8 thick"/>
<line x1="28.5" y1="233.8" x2="172.5" y2="233.8" pathLength="1" class="draw s8 thick"/>
<line x1="118.4" y1="133.9" x2="172.5" y2="233.8" pathLength="1" class="draw s8 hl thick"/>
<line x1="118.4" y1="133.9" x2="194.4" y2="49.5" pathLength="1" class="draw s9 hl thick"/>
<line x1="149.8" y1="181.5" x2="141.0" y2="186.2" class="hl s9"/>
<line x1="152.7" y1="88.3" x2="160.1" y2="95.0" class="hl s9"/>
<line x1="324.5" y1="49.5" x2="403.7" y2="49.5" class="thick"/>
<text x="313.5" y="54.0" class="lbl" text-anchor="middle">a</text>
<line x1="324.5" y1="53.5" x2="324.5" y2="45.5" class="thin"/>
<line x1="403.7" y1="53.5" x2="403.7" y2="45.5" class="thin"/>
<line x1="324.5" y1="73.5" x2="460.9" y2="73.5" class="thick"/>
<text x="313.5" y="78.0" class="lbl" text-anchor="middle">s</text>
<line x1="324.5" y1="77.5" x2="324.5" y2="69.5" class="thin"/>
<line x1="460.9" y1="77.5" x2="460.9" y2="69.5" class="thin"/>
<line x1="324.5" y1="140.1" x2="381.7" y2="140.1" class=""/>
<line x1="324.5" y1="140.1" x2="359.3" y2="101.5" class=""/>
<path d="M 340.5 140.1 A 16.0 16.0 0 0 0 335.2 128.2" class="arc"/>
<text x="348.2" y="134.0" class="lbl" text-anchor="middle">x</text>
</svg>
:::

::: steps অঙ্কনের বিবরণ (বিকল্প)
1. **ভূমি ও কোণ:** রশ্মি $BE$ থেকে $BC=a$ কেটে নিই এবং $B$ বিন্দুতে $\angle CBF=\angle x$ আঁকি।
2. **সমষ্টি বসানো:** $BF$ রশ্মি থেকে $BD=s$ কেটে নিই।
3. **লম্বদ্বিখণ্ডক:** $C, D$ যোগ করি। $CD$-এর অর্ধেকের বেশি ব্যাসার্ধ নিয়ে $C$ ও $D$ কেন্দ্র থেকে দুই পাশে চাপ এঁকে $CD$-এর লম্বদ্বিখণ্ডক $PQ$ আঁকি।
4. **শীর্ষবিন্দু:** $PQ$ রেখা $BD$-কে $A$ এবং $CD$-কে $R$ বিন্দুতে ছেদ করে। $A, C$ যোগ করি। তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACR$ ও $\triangle ADR$-এ $CR=DR$ | $PQ$, $CD$-কে $R$ বিন্দুতে সমদ্বিখণ্ডিত করে |
| ২. $AR=AR$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle ARC=$ অন্তর্ভুক্ত $\angle ARD$ | $PQ\perp CD$, তাই প্রত্যেকে সমকোণ |
| ৪. $\therefore \triangle ACR\cong\triangle ADR$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore AC=AD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |
| ৬. $BA+AC=BA+AD=BD=s$ | ধাপ ৫ ও অঙ্কন অনুসারে |
| ৭. $BC=a$, $\angle ABC=\angle x$; $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | অঙ্কন অনুসারে **(প্রমাণিত)** |

::: example উদাহরণ (অতিরিক্ত): মাপ দিয়ে সম্পাদ্য ১
একটি ত্রিভুজের ভূমি $a=4$ সেমি, ভূমি সংলগ্ন একটি কোণ $60^\circ$ এবং অপর দুই বাহুর সমষ্টি $s=6$ সেমি। ত্রিভুজটি আঁকো এবং অপর দুই বাহুর দৈর্ঘ্য যাচাই করো।

::: sol
**শর্ত যাচাই:** $s=6>4=a$, তাই ত্রিভুজটি আঁকা সম্ভব।

::: fig চিত্র: $BC=4$ সেমি, $\angle B=60^\circ$, $BD=6$ সেমি
<svg viewBox="0 0 253 290" width="300" class="anim">
<polygon points="81.6,172.5 31.6,259.1 191.6,259.1" class="fillA s9"/>
<line x1="31.6" y1="259.1" x2="235.6" y2="259.1" class="thin arrow s1"/>
<text x="235.6" y="276.6" class="lbl s1" text-anchor="middle">E</text>
<text x="20.1" y="271.6" class="lbl s1" text-anchor="middle">B</text>
<circle cx="31.6" cy="259.1" r="2.5" class="dot s1"/>
<path d="M 191.4 266.1 A 160.0 160.0 0 0 0 191.4 252.1" pathLength="1" class="draw s2 arc"/>
<text x="197.9" y="277.2" class="lbl s2" text-anchor="middle">C</text>
<text x="111.6" y="276.6" class="num s2" text-anchor="middle">4 সেমি</text>
<circle cx="191.6" cy="259.1" r="2.5" class="dot s2"/>
<line x1="31.6" y1="259.1" x2="167.6" y2="23.5" class="thin arrow s3"/>
<text x="156.3" y="21.5" class="lbl s3" text-anchor="middle">F</text>
<path d="M 51.6 259.1 A 20.0 20.0 0 0 0 41.6 241.7" pathLength="1" class="draw s3 arc"/>
<text x="62.8" y="245.6" class="num s3" text-anchor="middle">60°</text>
<path d="M 157.6 54.8 A 240.0 240.0 0 0 0 145.5 47.8" pathLength="1" class="draw s4 arc"/>
<circle cx="151.6" cy="51.2" r="2.5" class="dot s4"/>
<text x="166.3" y="58.8" class="lbl s4" text-anchor="middle">D</text>
<line x1="191.6" y1="259.1" x2="151.6" y2="51.2" pathLength="1" class="draw s5 aux"/>
<path d="M 139.6 72.0 A 24.0 24.0 0 0 0 156.1 74.8" pathLength="1" class="draw s6 arc"/>
<path d="M 187.0 235.5 A 24.0 24.0 0 0 0 172.7 244.2" pathLength="1" class="draw s7 arc"/>
<path d="M 170.6 238.6 A 16.8 16.8 0 0 0 176.7 248.7" pathLength="1" class="draw s7 arc"/>
<line x1="191.6" y1="259.1" x2="58.0" y2="153.9" class="aux arrow s8"/>
<text x="44.4" y="168.6" class="lbl s8" text-anchor="middle">G</text>
<circle cx="81.6" cy="172.5" r="2.5" class="dot s8"/>
<text x="64.6" y="176.4" class="lbl s8" text-anchor="middle">A</text>
<line x1="81.6" y1="172.5" x2="31.6" y2="259.1" pathLength="1" class="draw s9 thick"/>
<line x1="31.6" y1="259.1" x2="191.6" y2="259.1" pathLength="1" class="draw s9 thick"/>
<line x1="81.6" y1="172.5" x2="191.6" y2="259.1" pathLength="1" class="draw s9 hl thick"/>
<line x1="81.6" y1="172.5" x2="151.6" y2="51.2" pathLength="1" class="draw s10 hl thick"/>
<line x1="139.7" y1="211.8" x2="133.5" y2="219.7" class="hl s10"/>
<line x1="112.2" y1="109.3" x2="120.9" y2="114.3" class="hl s10"/>
<text x="28.0" y="203.8" class="num s10" text-anchor="middle">2.5 সেমি</text>
<text x="107.0" y="233.5" class="num s10" text-anchor="middle">3.5 সেমি</text>
</svg>
:::

**অঙ্কন:**

১. রশ্মি $BE$ থেকে $BC=4$ সেমি কেটে নিই। $B$ বিন্দুতে কম্পাস দিয়ে $\angle CBF=60^\circ$ আঁকি।

২. $BF$ থেকে $BD=6$ সেমি কেটে নিই এবং $C, D$ যোগ করি।

৩. $C$ বিন্দুতে, $DC$-এর যে পাশে $B$ আছে সেই পাশে, $\angle DCG=\angle BDC$ আঁকি। $CG$ রশ্মি $BD$-কে $A$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ। মেপে দেখলে $AB=2.5$ সেমি, $AC=3.5$ সেমি পাবে।

**হিসাব দিয়ে যাচাই** ($\cos60^\circ=\dfrac12$ ব্যবহার করে; ত্রিকোণমিতিক অনুপাত আছে নবম অধ্যায়ে)**:** ধরি $AB=c$ সেমি, তাহলে $AC=(6-c)$ সেমি। $A$ থেকে $BC$-এর ওপর লম্ব $AH$ টানলে

$$BH=c\cos60^\circ=\frac c2,\qquad AH^2=c^2-\frac{c^2}{4}=\frac{3c^2}{4},\qquad HC=4-\frac c2$$

সমকোণী $\triangle AHC$-এ পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
(6-c)^2 &= \frac{3c^2}{4}+\left(4-\frac c2\right)^2 \\
36-12c+c^2 &= \frac{3c^2}{4}+16-4c+\frac{c^2}{4} \\
36-12c+c^2 &= c^2+16-4c \\
8c &= 20 \\
c &= 2.5
\end{aligned}$$

$\therefore AB=2.5$ সেমি, $AC=6-2.5=3.5$ সেমি এবং $AB+AC=6$ সেমি।

**উত্তর:** ত্রিভুজটি আঁকা হলো; $AB=2.5$ সেমি, $AC=3.5$ সেমি।
:::
:::
