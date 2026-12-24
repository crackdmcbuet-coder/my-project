### সমষ্টি ও অন্তরকে রেখাংশ বানানোর কৌশল

পরের দুটি সম্পাদ্যে দুই বাহুর আলাদা দৈর্ঘ্য দেওয়া নেই; আছে শুধু তাদের সমষ্টি বা অন্তর। এমন তথ্য সরাসরি আঁকা যায় না, তাই আগে তাকে **একটি রেখাংশে** বদলে নিতে হয়।

::: concept ভাঁজ-করা দড়ির ছবি
$C$ থেকে $A$ হয়ে $B$ পর্যন্ত একটি দড়ি টানা আছে। $AC$ অংশটি $A$ বিন্দুতে ঘুরিয়ে $BA$-এর বরাবর বাইরে সোজা করে দিলে পুরো দড়ির দৈর্ঘ্য হয় $CA+AB$ — এটিই **সমষ্টি**। আবার $AC$ অংশটিকে $AB$-এর উপর ভাঁজ করে ফেললে $AB$-এর যেটুকু খালি থাকে, সেটিই **অন্তর** $AB-AC$।

দুই ক্ষেত্রেই ঘোরানোর ফলে একটি সমদ্বিবাহু ত্রিভুজ জন্মায়, আর তার সমান কোণ দুটি শিরঃকোণ $x$ থেকে জানা যায়।
:::

::: fig চিত্র: বাঁয়ে সমষ্টি, ডানে অন্তর
<svg viewBox="0 0 607 179" width="560" class="anim">
<polygon points="116.6,123.1 254.6,123.1 164.9,39.5" class="fillA"/>
<line x1="20.0" y1="123.1" x2="116.6" y2="123.1" class="s1 dash aux"/>
<line x1="20.0" y1="123.1" x2="164.9" y2="39.5" class="s1 dash aux"/>
<path d="M 164.9 39.5 A 96.6 96.6 0 0 0 20.0 123.1" pathLength="1" class="draw s1 arc"/>
<line x1="136.4" y1="78.8" x2="145.1" y2="83.8" class="s1"/>
<line x1="68.3" y1="118.1" x2="68.3" y2="128.1" class="s1"/>
<path d="M 44.0 123.1 A 24.0 24.0 0 0 0 40.8 111.1" pathLength="1" class="draw s2 hl"/>
<path d="M 144.1 51.5 A 24.0 24.0 0 0 0 152.9 60.3" pathLength="1" class="draw s2 hl"/>
<path d="M 132.6 123.1 A 16.0 16.0 0 0 0 124.6 109.3" class="arc"/>
<text x="141.7" y="113.6" class="lbl" text-anchor="middle">x</text>
<text x="82.9" y="111.8" class="num s2" text-anchor="middle">x/2</text>
<text x="121.1" y="88.3" class="num s2" text-anchor="middle">x/2</text>
<text x="116.6" y="142.1" class="lbl" text-anchor="middle">A</text>
<text x="263.6" y="138.1" class="lbl" text-anchor="middle">B</text>
<text x="168.9" y="32.5" class="lbl" text-anchor="middle">C</text>
<text x="12.0" y="138.1" class="lbl s1" text-anchor="middle">D</text>
<text x="135.0" y="166.1" class="bn" text-anchor="middle">সমষ্টি: DB = DA + AB = CA + AB</text>
<polygon points="585.8,123.1 392.6,123.1 506.0,28.0" class="fillA"/>
<line x1="461.6" y1="123.1" x2="506.0" y2="28.0" class="s3 dash aux"/>
<path d="M 506.0 28.0 A 124.2 124.2 0 0 0 461.6 123.1" pathLength="1" class="draw s3 arc"/>
<line x1="542.1" y1="78.8" x2="549.7" y2="72.4" class="s3"/>
<line x1="523.7" y1="118.1" x2="523.7" y2="128.1" class="s3"/>
<line x1="392.6" y1="123.1" x2="461.6" y2="123.1" pathLength="1" class="draw s3 hl thick"/>
<path d="M 478.6 123.1 A 17.0 17.0 0 0 0 468.8 107.7" pathLength="1" class="draw s4 hl"/>
<path d="M 498.8 43.4 A 17.0 17.0 0 0 0 516.9 41.0" pathLength="1" class="draw s4 hl"/>
<path d="M 574.2 109.4 A 18.0 18.0 0 0 0 567.8 123.1" class="arc"/>
<text x="558.6" y="115.5" class="lbl" text-anchor="middle">x</text>
<text x="383.6" y="138.1" class="lbl" text-anchor="middle">B</text>
<text x="594.8" y="138.1" class="lbl" text-anchor="middle">A</text>
<text x="506.0" y="21.0" class="lbl" text-anchor="middle">C</text>
<text x="461.6" y="142.1" class="lbl s3" text-anchor="middle">P</text>
<text x="427.1" y="117.1" class="lbl tB s3" text-anchor="middle">d</text>
<text x="489.2" y="166.1" class="bn" text-anchor="middle">অন্তর: BP = AB − AP = AB − AC</text>
</svg>
:::

::: compare দুই কৌশলের তুলনা
| বিষয় | সমষ্টি $s$ (সম্পাদ্য ২) | অন্তর $d$ (সম্পাদ্য ৩) |
|---|---|---|
| নতুন বিন্দু | $BA$-এর বর্ধিতাংশে $D$, $AD=AC$ | $AB$-এর ভিতরে $P$, $AP=AC$ |
| পাওয়া রেখাংশ | $DB=s$ | $BP=d$ |
| সমদ্বিবাহু ত্রিভুজ | $\triangle ACD$ | $\triangle APC$ |
| সমান কোণ দুটির প্রতিটি | $\dfrac12\angle x$ | $\dfrac12(180^\circ-\angle x)$ |
| কারণ | $\angle x$ হলো $\triangle ACD$-এর বহিঃস্থ কোণ | $\angle x$ হলো $\triangle APC$-এর শিরঃকোণ |
:::

### সম্পাদ্য ২: ভূমি, শিরঃকোণ ও অপর দুই বাহুর সমষ্টি দেওয়া

::: formula সম্পাদ্য ২
ত্রিভুজের ভূমি, শিরঃকোণ ও অপর দুই বাহুর সমষ্টি দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।
:::

::: fig চিত্র: সম্পাদ্য ২ — দুটি ত্রিভুজ $ABC$ ও $A'BC'$ পাওয়া যায়
<svg viewBox="0 0 427 359" width="390" class="anim">
<polygon points="254.1,294.0 357.2,294.0 368.1,96.5" class="s7 fillB"/>
<polygon points="129.1,294.0 357.2,294.0 180.7,204.7" class="s6 fillA"/>
<line x1="26.0" y1="16.0" x2="357.2" y2="16.0"/>
<line x1="26.0" y1="11.0" x2="26.0" y2="21.0"/>
<line x1="357.2" y1="11.0" x2="357.2" y2="21.0"/>
<text x="12.0" y="21.0" class="lbl" text-anchor="middle">s</text>
<line x1="159.4" y1="41.3" x2="357.2" y2="41.3"/>
<line x1="159.4" y1="36.3" x2="159.4" y2="46.3"/>
<line x1="357.2" y1="36.3" x2="357.2" y2="46.3"/>
<text x="145.4" y="46.3" class="lbl" text-anchor="middle">a</text>
<line x1="44.4" y1="117.2" x2="122.6" y2="117.2"/>
<line x1="44.4" y1="117.2" x2="83.5" y2="49.5"/>
<path d="M 78.8 119.6 A 34.5 34.5 0 0 0 59.5 86.2" pathLength="1" class="draw s2 arc"/>
<path d="M 103.3 92.8 A 34.5 34.5 0 0 0 87.9 83.9" pathLength="1" class="draw s2 arc"/>
<path d="M 95.0 96.2 A 34.5 34.5 0 0 0 95.0 78.4" pathLength="1" class="draw s2 arc"/>
<line x1="44.4" y1="117.2" x2="116.1" y2="75.8" pathLength="1" class="draw s2 aux"/>
<text x="30.4" y="122.2" class="lbl" text-anchor="middle">x</text>
<line x1="26.0" y1="294.0" x2="404.9" y2="294.0" pathLength="1" class="draw s1"/>
<text x="17.0" y="308.0" class="lbl s1" text-anchor="middle">D</text>
<text x="414.9" y="301.0" class="lbl s1" text-anchor="middle">E</text>
<path d="M 357.1 303.0 A 331.2 331.2 0 0 0 357.1 285.0" pathLength="1" class="draw s1 arc"/>
<text x="359.2" y="316.0" class="lbl s1" text-anchor="middle">B</text>
<line x1="26.0" y1="328.5" x2="357.2" y2="328.5" class="s1 thin arrow2"/>
<text x="191.6" y="345.5" class="lbl s1" text-anchor="middle">s</text>
<path d="M 58.0 294.0 A 32.0 32.0 0 0 0 51.2 274.3" pathLength="1" class="draw s3 arc"/>
<path d="M 60.7 277.6 A 16.6 16.6 0 0 0 47.5 281.2" pathLength="1" class="draw s3 arc"/>
<line x1="26.0" y1="294.0" x2="403.9" y2="75.8" pathLength="1" class="draw s3 aux"/>
<text x="413.9" y="77.8" class="lbl s3" text-anchor="middle">F</text>
<text x="76.4" y="286.6" class="num s3" text-anchor="middle">x/2</text>
<path d="M 388.7 98.7 A 197.8 197.8 0 0 0 172.3 223.6" pathLength="1" class="draw s4 arc"/>
<circle cx="180.7" cy="204.7" r="2.5" class="dot s4"/>
<circle cx="368.1" cy="96.5" r="2.5" class="dot s4"/>
<text x="172.7" y="198.7" class="lbl s4" text-anchor="middle">C</text>
<text x="370.1" y="87.5" class="lbl s4" text-anchor="middle">C′</text>
<line x1="357.2" y1="294.0" x2="180.7" y2="204.7" pathLength="1" class="draw s5 thick"/>
<line x1="357.2" y1="294.0" x2="368.1" y2="96.5" pathLength="1" class="draw s5 thick hl"/>
<text x="238.4" y="224.8" class="lbl s5" text-anchor="middle">a</text>
<text x="376.6" y="200.3" class="lbl s5" text-anchor="middle">a</text>
<path d="M 159.9 216.7 A 24.0 24.0 0 0 0 171.7 226.9" pathLength="1" class="draw s6 arc"/>
<path d="M 162.7 228.8 A 12.4 12.4 0 0 0 172.1 219.4" pathLength="1" class="draw s6 arc"/>
<line x1="180.7" y1="204.7" x2="129.1" y2="294.0" pathLength="1" class="draw s6 thick"/>
<circle cx="129.1" cy="294.0" r="2.5" class="dot s6"/>
<text x="129.1" y="313.0" class="lbl s6" text-anchor="middle">A</text>
<path d="M 347.3 108.5 A 24.0 24.0 0 0 0 359.1 118.8" pathLength="1" class="draw s7 arc"/>
<path d="M 350.0 120.6 A 12.4 12.4 0 0 0 359.4 111.2" pathLength="1" class="draw s7 arc"/>
<line x1="368.1" y1="96.5" x2="254.1" y2="294.0" pathLength="1" class="draw s7 thick hl"/>
<circle cx="254.1" cy="294.0" r="2.5" class="dot s7"/>
<text x="254.1" y="313.0" class="lbl s7" text-anchor="middle">A′</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করো, একটি ত্রিভুজের ভূমি $a$, শিরঃকোণ $\angle x$ এবং অপর দুই বাহুর সমষ্টি $s$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রেখা $DE$ থেকে $DB=s$ কেটে নাও।
2. $\angle x$-কে সমদ্বিখণ্ডিত করো। $D$ বিন্দুতে $\angle BDF=\dfrac12\angle x$ আঁকো।
3. $B$-কে কেন্দ্র করে $a$ ব্যাসার্ধ নিয়ে একটি বৃত্তচাপ আঁকো; চাপটি $DF$-কে $C$ ও $C'$ বিন্দুতে ছেদ করে। $B,C$ এবং $B,C'$ যোগ করো।
4. $C$ বিন্দুতে $\angle DCA=\angle BDF$ এবং $C'$ বিন্দুতে $\angle DC'A'=\angle BDF$ আঁকো। $CA$ ও $C'A'$ রেখা $BD$-কে যথাক্রমে $A$ ও $A'$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$ ও $\triangle A'BC'$ — দুটিই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:** প্রথমে $\triangle ABC$ নাও।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | $B$ কেন্দ্রিক চাপের ব্যাসার্ধ $a$ |
| ২. $\angle ADC=\angle ACD=\dfrac12\angle x$ | অঙ্কন অনুসারে |
| ৩. $\therefore AC=AD$ | $\triangle ACD$-এ সমান কোণের বিপরীত বাহু সমান |
| ৪. $CA+AB=DA+AB=DB=s$ | ধাপ ৩ থেকে; সমষ্টির শর্ত মিলল |
| ৫. $\angle BAC=\angle ADC+\angle ACD$ | $\angle BAC$ হলো $\triangle ACD$-এর বহিঃস্থ কোণ |
| ৬. $\therefore \angle BAC=\dfrac12\angle x+\dfrac12\angle x=\angle x$ | ধাপ ২ থেকে; শিরঃকোণের শর্ত মিলল |
| ৭. $\therefore \triangle ABC$ একটি উদ্দিষ্ট ত্রিভুজ | তিনটি শর্তই পূরণ হয়েছে |

এবার একই যুক্তিতে $\triangle A'BC'$:

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC'=a$ | একই চাপের ব্যাসার্ধ |
| ২. $\angle A'DC'=\angle A'C'D=\dfrac12\angle x$, তাই $A'C'=A'D$ | অঙ্কন অনুসারে; সমান কোণের বিপরীত বাহু সমান |
| ৩. $C'A'+A'B=DA'+A'B=DB=s$ | ধাপ ২ থেকে |
| ৪. $\angle BA'C'=\angle A'DC'+\angle A'C'D=\angle x$ | $\triangle A'C'D$-এর বহিঃস্থ কোণ |
| ৫. $\therefore \triangle A'BC'$ অপর উদ্দিষ্ট ত্রিভুজ | তিনটি শর্তই পূরণ হয়েছে **(প্রমাণিত)** |

::: tip দুটি ত্রিভুজ কি সত্যিই আলাদা?
অবস্থানে আলাদা, কিন্তু মাপে একই: $AC=A'B$ এবং $AB=A'C'$ — বাহু দুটি শুধু জায়গা বদল করে।

**কারণ:** $BC=BC'$ বলে $\angle BCC'=\angle BC'C$; একে $\theta$ ধরো।

- $\triangle ABC$-এ $\angle ACB=\angle DCB-\angle DCA=(180^\circ-\theta)-\dfrac12\angle x$
- $\triangle DBC'$-এ $\angle DBC'=180^\circ-\theta-\dfrac12\angle x$, অর্থাৎ $\angle A'BC'=\angle ACB$

আবার $\angle BA'C'=\angle BAC=\angle x$ এবং $BC'=BC$। তাই কোণ-কোণ-বাহু অনুসারে $\triangle ABC\cong\triangle A'C'B$।
:::

$B$ থেকে $DF$-এর লম্ব দূরত্ব $s\sin\dfrac{x}{2}$। ভূমি $a$-এর চেয়ে ছোট না বড়, তার উপরেই নির্ভর করে চাপটি $DF$-কে কাটবে কি না।

::: cards সম্পাদ্য ২: কখন কয়টি ছেদবিন্দু
- **$a<s\sin\frac{x}{2}$**
  চাপ $DF$ পর্যন্ত পৌঁছায় না — অঙ্কন অসম্ভব।
- **$a=s\sin\frac{x}{2}$**
  চাপ $DF$-কে এক বিন্দুতে ছোঁয় — একটি সমদ্বিবাহু ত্রিভুজ।
- **$s\sin\frac{x}{2}<a<s$**
  দুটি ছেদবিন্দু $C$, $C'$ — দুই অবস্থানে সর্বসম দুটি ত্রিভুজ।
- **$a\geq s$**
  অঙ্কন অসম্ভব; ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় হতেই হবে।
:::

::: warn
$D$ বিন্দুতে পুরো $\angle x$ নয়, তার **অর্ধেক** আঁকতে হয়। পুরো $\angle x$ আঁকলে শিরঃকোণ হয়ে যাবে $2\angle x$।
:::

::: example সম্পাদ্য ২-এর প্রয়োগ
একটি ত্রিভুজের ভূমি $3.5$ সেমি, শিরঃকোণ $60^\circ$ এবং অপর দুই বাহুর সমষ্টি $6.5$ সেমি। ত্রিভুজটি আঁকো। বাহু দুটির দৈর্ঘ্য হিসাব করে মিলিয়ে দেখো।

::: sol
<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. $DE$ রেখা থেকে $DB=6.5$ সেমি কাটো।
2. $60^\circ$ কোণকে সমদ্বিখণ্ডিত করে $D$ বিন্দুতে $\angle BDF=30^\circ$ আঁকো।
3. $B$ কেন্দ্রে $3.5$ সেমি ব্যাসার্ধের চাপ $DF$-কে $C$ ও $C'$ বিন্দুতে ছেদ করে।
4. $\angle DCA=30^\circ$ ও $\angle DC'A'=30^\circ$ এঁকে $BD$-এর উপর $A$ ও $A'$ পাও। $\triangle ABC$ ও $\triangle A'BC'$ উদ্দিষ্ট ত্রিভুজ।

::: fig চিত্র: ভূমি $3.5$ সেমি, শিরঃকোণ $60^\circ$, সমষ্টি $6.5$ সেমি (একক: সেমি)
<svg viewBox="0 0 412 332" width="345" class="anim">
<polygon points="232.0,266.3 352.0,266.3 328.0,100.0" class="s7 fillB"/>
<polygon points="160.0,266.3 352.0,266.3 220.0,162.4" class="s6 fillA"/>
<line x1="40.0" y1="16.0" x2="352.0" y2="16.0"/>
<line x1="40.0" y1="11.0" x2="40.0" y2="21.0"/>
<line x1="352.0" y1="11.0" x2="352.0" y2="21.0"/>
<text x="20.0" y="21.0" class="num" text-anchor="middle">6.5</text>
<line x1="184.0" y1="42.4" x2="352.0" y2="42.4"/>
<line x1="184.0" y1="37.4" x2="184.0" y2="47.4"/>
<line x1="352.0" y1="37.4" x2="352.0" y2="47.4"/>
<text x="164.0" y="47.4" class="num" text-anchor="middle">3.5</text>
<line x1="59.2" y1="121.6" x2="140.8" y2="121.6"/>
<line x1="59.2" y1="121.6" x2="100.0" y2="50.9"/>
<path d="M 95.1 124.1 A 36.0 36.0 0 0 0 75.0 89.2" pathLength="1" class="draw s2 arc"/>
<path d="M 120.4 95.8 A 36.0 36.0 0 0 0 104.9 86.9" pathLength="1" class="draw s2 arc"/>
<path d="M 112.1 99.3 A 36.0 36.0 0 0 0 112.1 81.5" pathLength="1" class="draw s2 arc"/>
<line x1="59.2" y1="121.6" x2="134.0" y2="78.4" pathLength="1" class="draw s2 aux"/>
<text x="39.2" y="126.6" class="num" text-anchor="middle">60°</text>
<line x1="40.0" y1="266.3" x2="390.4" y2="266.3" pathLength="1" class="draw s1"/>
<text x="31.0" y="280.3" class="lbl s1" text-anchor="middle">D</text>
<text x="400.4" y="273.3" class="lbl s1" text-anchor="middle">E</text>
<path d="M 351.9 275.3 A 312.0 312.0 0 0 0 351.9 257.3" pathLength="1" class="draw s1 arc"/>
<text x="354.0" y="288.3" class="lbl s1" text-anchor="middle">B</text>
<line x1="40.0" y1="302.3" x2="352.0" y2="302.3" class="s1 thin arrow2"/>
<text x="196.0" y="319.3" class="num s1" text-anchor="middle">6.5</text>
<path d="M 72.0 266.3 A 32.0 32.0 0 0 0 65.2 246.6" pathLength="1" class="draw s3 arc"/>
<path d="M 74.7 249.9 A 16.6 16.6 0 0 0 61.5 253.4" pathLength="1" class="draw s3 arc"/>
<line x1="40.0" y1="266.3" x2="365.4" y2="78.4" pathLength="1" class="draw s3 aux"/>
<text x="375.4" y="80.4" class="lbl s3" text-anchor="middle">F</text>
<text x="90.4" y="258.9" class="num s3" text-anchor="middle">30°</text>
<path d="M 345.5 98.4 A 168.0 168.0 0 0 0 209.9 176.7" pathLength="1" class="draw s4 arc"/>
<circle cx="220.0" cy="162.4" r="2.5" class="dot s4"/>
<circle cx="328.0" cy="100.0" r="2.5" class="dot s4"/>
<text x="212.0" y="156.4" class="lbl s4" text-anchor="middle">C</text>
<text x="330.0" y="91.0" class="lbl s4" text-anchor="middle">C′</text>
<line x1="352.0" y1="266.3" x2="220.0" y2="162.4" pathLength="1" class="draw s5 thick"/>
<line x1="352.0" y1="266.3" x2="328.0" y2="100.0" pathLength="1" class="draw s5 thick hl"/>
<text x="265.6" y="186.4" class="num s5" text-anchor="middle">3.5</text>
<text x="354.0" y="188.1" class="num s5" text-anchor="middle">3.5</text>
<path d="M 199.2 174.4 A 24.0 24.0 0 0 0 211.0 184.6" pathLength="1" class="draw s6 arc"/>
<path d="M 202.0 186.5 A 12.4 12.4 0 0 0 211.3 177.1" pathLength="1" class="draw s6 arc"/>
<line x1="220.0" y1="162.4" x2="160.0" y2="266.3" pathLength="1" class="draw s6 thick"/>
<circle cx="160.0" cy="266.3" r="2.5" class="dot s6"/>
<text x="160.0" y="285.3" class="lbl s6" text-anchor="middle">A</text>
<path d="M 307.2 112.0 A 24.0 24.0 0 0 0 319.0 122.3" pathLength="1" class="draw s7 arc"/>
<path d="M 310.0 124.1 A 12.4 12.4 0 0 0 319.3 114.7" pathLength="1" class="draw s7 arc"/>
<line x1="328.0" y1="100.0" x2="232.0" y2="266.3" pathLength="1" class="draw s7 thick hl"/>
<circle cx="232.0" cy="266.3" r="2.5" class="dot s7"/>
<text x="232.0" y="285.3" class="lbl s7" text-anchor="middle">A′</text>
</svg>
:::

**যাচাই:** $AB=c$, $AC=b$ ধরো। তাহলে $b+c=6.5$। সূক্ষ্মকোণের ক্ষেত্রে পিথাগোরাসের উপপাদ্যের বিস্তৃতি (কোসাইন সূত্র) থেকে,

$$\begin{aligned}
BC^2 &= b^2+c^2-2bc\cos60^\circ \\
(3.5)^2 &= b^2+c^2-bc \\
12.25 &= (b+c)^2-3bc \\
12.25 &= 42.25-3bc \\
\therefore bc &= 10
\end{aligned}$$

$b+c=6.5$ ও $bc=10$ হলে $b$, $c$ হলো $t^2-6.5t+10=0$ সমীকরণের মূল। বামপক্ষ $(t-4)(t-2.5)$, তাই মূল দুটি $4$ ও $2.5$।

সুতরাং এক ত্রিভুজে $AB=4$, $AC=2.5$ এবং অন্যটিতে $A'B=2.5$, $A'C'=4$ (সেমি)। মাপ একই, কেবল অবস্থান বদলেছে।

**উত্তর:** ত্রিভুজটি আঁকা হলো; অপর বাহু দুটি $4$ সেমি ও $2.5$ সেমি।
:::
:::
