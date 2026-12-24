## ৮.৫ বৃত্ত সম্পর্কীয় সম্পাদ্য

এতক্ষণ বৃত্তের উপপাদ্য প্রমাণ করেছ। এবার সেগুলো কাজে লাগিয়ে শুধু **রুলার ও কম্পাস** দিয়ে বৃত্ত-সম্পর্কিত ছয়টি অঙ্কন (Constructions related to Circles) শিখবে: সম্পাদ্য ৬ থেকে ১১।

::: tree ছয়টি সম্পাদ্যের মানচিত্র
- **বৃত্তের সম্পাদ্য**
  - **কেন্দ্র খোঁজা**
    - **সম্পাদ্য ৬** — বৃত্ত বা চাপের কেন্দ্র
  - **স্পর্শক আঁকা**
    - **সম্পাদ্য ৭** — বৃত্তের ওপরের বিন্দুতে
    - **সম্পাদ্য ৮** — বাইরের বিন্দু থেকে
  - **ত্রিভুজের বৃত্ত আঁকা**
    - **সম্পাদ্য ৯** — পরিবৃত্ত
    - **সম্পাদ্য ১০** — অন্তর্বৃত্ত
    - **সম্পাদ্য ১১** — বহির্বৃত্ত
:::

### শুরুর আগে: কম্পাসের তিনটি মূল কাজ

নিচের তিনটি কাজ তুমি আগেই শিখেছ। ছয়টি সম্পাদ্যই এগুলো জুড়ে জুড়ে তৈরি।

::: fig চিত্র: কম্পাসের তিনটি মূল কাজ
<svg viewBox="0 0 543 198" width="540" class="anim">
<line x1="30.0" y1="90.0" x2="150.0" y2="90.0" pathLength="1" class="draw s1"/>
<path d="M 95.3 47.4 A 78.0 78.0 0 0 0 83.9 33.6" pathLength="1" class="draw s2 arc"/>
<path d="M 96.1 33.6 A 78.0 78.0 0 0 0 84.7 47.4" pathLength="1" class="draw s2 arc"/>
<path d="M 83.9 146.4 A 78.0 78.0 0 0 0 95.3 132.6" pathLength="1" class="draw s2 arc"/>
<path d="M 84.7 132.6 A 78.0 78.0 0 0 0 96.1 146.4" pathLength="1" class="draw s2 arc"/>
<line x1="90.0" y1="28.2" x2="90.0" y2="151.8" pathLength="1" class="draw s3 aux"/>
<path d="M 100.0 90.0 L 100.0 80.0 L 90.0 80.0" class="thin s3"/>
<line x1="60.0" y1="85.0" x2="60.0" y2="95.0" class="hl s3"/>
<line x1="120.0" y1="85.0" x2="120.0" y2="95.0" class="hl s3"/>
<circle cx="30.0" cy="90.0" r="2.8" class="dot s1"/>
<text x="16.0" y="95.0" class="lbl s1" text-anchor="middle">A</text>
<circle cx="150.0" cy="90.0" r="2.8" class="dot s1"/>
<text x="164.0" y="95.0" class="lbl s1" text-anchor="middle">B</text>
<text x="90.0" y="187.0" class="bn s1" text-anchor="middle">(ক) লম্বদ্বিখণ্ডক</text>
<line x1="215.0" y1="125.0" x2="345.0" y2="125.0" pathLength="1" class="draw s4"/>
<line x1="215.0" y1="125.0" x2="278.6" y2="23.2" pathLength="1" class="draw s4"/>
<path d="M 266.5 132.2 A 52.0 52.0 0 0 0 236.2 77.5" pathLength="1" class="draw s5 arc"/>
<path d="M 290.3 90.0 A 42.0 42.0 0 0 0 277.6 84.3" pathLength="1" class="draw s5 arc"/>
<path d="M 282.6 93.5 A 42.0 42.0 0 0 0 284.5 79.7" pathLength="1" class="draw s5 arc"/>
<line x1="215.0" y1="125.0" x2="324.3" y2="64.4" pathLength="1" class="draw s6 aux"/>
<path d="M 241.0 125.0 A 26.0 26.0 0 0 0 237.7 112.4" pathLength="1" class="draw s6 arc"/>
<path d="M 241.2 110.5 A 30.0 30.0 0 0 0 230.9 99.6" pathLength="1" class="draw s6 arc"/>
<circle cx="215.0" cy="125.0" r="2.8" class="dot s4"/>
<text x="201.8" y="134.8" class="lbl s4" text-anchor="middle">B</text>
<text x="280.0" y="187.0" class="bn s4" text-anchor="middle">(খ) কোণের সমদ্বিখণ্ডক</text>
<line x1="395.0" y1="110.0" x2="535.0" y2="110.0" pathLength="1" class="draw s7"/>
<circle cx="465.0" cy="30.0" r="2.8" class="dot s7"/>
<text x="465.0" y="21.0" class="lbl s7" text-anchor="middle">O</text>
<path d="M 409.8 105.6 A 93.6 93.6 0 0 0 423.4 113.9" pathLength="1" class="draw s8 arc"/>
<path d="M 506.6 113.9 A 93.6 93.6 0 0 0 520.2 105.6" pathLength="1" class="draw s8 arc"/>
<path d="M 459.5 156.2 A 63.2 63.2 0 0 0 469.7 143.9" pathLength="1" class="draw s8 arc"/>
<path d="M 460.3 143.9 A 63.2 63.2 0 0 0 470.5 156.2" pathLength="1" class="draw s8 arc"/>
<line x1="465.0" y1="30.0" x2="465.0" y2="158.4" pathLength="1" class="draw s9 aux"/>
<path d="M 475.0 110.0 L 475.0 100.0 L 465.0 100.0" class="thin s9"/>
<circle cx="465.0" cy="110.0" r="2.8" class="dot s9"/>
<text x="477.6" y="124.9" class="lbl s9" text-anchor="middle">D</text>
<text x="465.0" y="187.0" class="bn s7" text-anchor="middle">(গ) বিন্দু থেকে লম্ব</text>
</svg>
:::

::: steps কোনটি কীভাবে আঁকবে
1. **(ক) লম্বদ্বিখণ্ডক:** $AB$-এর অর্ধেকের বেশি ব্যাসার্ধ নাও। $A$ ও $B$-কে কেন্দ্র করে দুই পাশে চাপ আঁকো। দুই ছেদবিন্দু যোগ করো।
2. **(খ) কোণের সমদ্বিখণ্ডক:** শীর্ষকে কেন্দ্র করে একটি চাপ এঁকে দুই বাহু কাটো। ওই দুই ছেদবিন্দু থেকে সমান ব্যাসার্ধে দুটি চাপ আঁকো। চাপ দুটির ছেদবিন্দু শীর্ষের সঙ্গে যোগ করো।
3. **(গ) বিন্দু থেকে লম্ব:** $O$-কে কেন্দ্র করে এমন চাপ আঁকো যা রেখাকে দুই বিন্দুতে কাটে। ওই দুই বিন্দু থেকে রেখার অপর পাশে সমান ব্যাসার্ধে চাপ আঁকো। তাদের ছেদবিন্দুর সঙ্গে $O$ যোগ করো।
:::

::: formula দুটি সমদূরত্বের নিয়ম (সব প্রমাণের চাবি)
- কোনো রেখাংশের **লম্বদ্বিখণ্ডকের** ওপরের প্রতিটি বিন্দু রেখাংশের **দুই প্রান্ত** থেকে সমদূরবর্তী।
- কোনো কোণের **সমদ্বিখণ্ডকের** ওপরের প্রতিটি বিন্দু কোণের **দুই বাহু** থেকে সমদূরবর্তী।
:::

**কেন সত্য?** প্রথমটিতে $M$, $AB$-এর মধ্যবিন্দু এবং $X$ লম্বদ্বিখণ্ডকের ওপর হলে $AM=BM$, $XM$ সাধারণ বাহু ও মাঝের কোণ সমকোণ। তাই $\triangle XAM\cong\triangle XBM$ (বাহু-কোণ-বাহু) এবং $XA=XB$। দ্বিতীয়টিতে $X$ থেকে দুই বাহুর ওপর লম্ব টানলে দুটি সমকোণী ত্রিভুজ হয়। তাদের অতিভুজ একই এবং একটি করে সূক্ষ্মকোণ সমান। তাই ত্রিভুজ দুটি সর্বসম এবং লম্ব দুটির দৈর্ঘ্য সমান।

### সম্পাদ্য ৬: বৃত্ত বা বৃত্তচাপের কেন্দ্র নির্ণয়

::: concept ভাঙা চুড়ির কেন্দ্র কোথায়?
একটি চুড়ি ভেঙে এক টুকরো হাতে আছে। পুরো চুড়ি কত বড় ছিল? কেন্দ্র থেকে চুড়ির সব বিন্দু সমান দূরে। তাই টুকরোর ওপরের $A$ ও $B$ থেকে সমদূরবর্তী বিন্দুগুলোর রেখায় (অর্থাৎ $AB$-এর লম্বদ্বিখণ্ডকে) কেন্দ্র আছে। $BC$-এর লম্বদ্বিখণ্ডকেও আছে। দুই রেখার ছেদবিন্দুই কেন্দ্র।
:::

::: formula সম্পাদ্য ৬
একটি বৃত্ত বা বৃত্তচাপ দেওয়া আছে, তার কেন্দ্র নির্ণয় করতে হবে।
:::

::: fig চিত্র: $AB$ ও $BC$ জ্যা-এর লম্বদ্বিখণ্ডক কেন্দ্র $O$-তে মেলে
<svg viewBox="0 0 274 303" width="273" class="anim">
<circle cx="119.3" cy="114.7" r="100.0" pathLength="1" class="draw s1"/>
<circle cx="28.7" cy="157.0" r="2.8" class="dot s2"/>
<text x="16.0" y="167.9" class="lbl s2" text-anchor="middle">A</text>
<circle cx="201.2" cy="172.1" r="2.8" class="dot s2"/>
<text x="212.7" y="185.1" class="lbl s2" text-anchor="middle">B</text>
<circle cx="169.3" cy="28.1" r="2.8" class="dot s2"/>
<text x="176.3" y="21.0" class="lbl s2" text-anchor="middle">C</text>
<line x1="28.7" y1="157.0" x2="201.2" y2="172.1" pathLength="1" class="draw s3"/>
<line x1="201.2" y1="172.1" x2="169.3" y2="28.1" pathLength="1" class="draw s3"/>
<path d="M 129.3 74.7 A 130.0 130.0 0 0 0 117.0 61.6" pathLength="1" class="draw s4 arc"/>
<path d="M 130.8 62.8 A 130.0 130.0 0 0 0 116.4 73.6" pathLength="1" class="draw s4 arc"/>
<path d="M 99.1 266.3 A 130.0 130.0 0 0 0 113.5 255.5" pathLength="1" class="draw s4 arc"/>
<path d="M 100.6 254.4 A 130.0 130.0 0 0 0 112.9 267.5" pathLength="1" class="draw s4 arc"/>
<path d="M 145.0 104.4 A 88.0 88.0 0 0 0 132.4 117.2" pathLength="1" class="draw s6 arc"/>
<path d="M 130.1 106.9 A 88.0 88.0 0 0 0 146.9 113.2" pathLength="1" class="draw s6 arc"/>
<path d="M 240.4 93.3 A 88.0 88.0 0 0 0 223.6 87.0" pathLength="1" class="draw s6 arc"/>
<path d="M 225.6 95.8 A 88.0 88.0 0 0 0 238.1 83.0" pathLength="1" class="draw s6 arc"/>
<line x1="105.3" y1="275.1" x2="124.7" y2="53.0" pathLength="1" class="draw s5 aux"/>
<text x="104.2" y="292.0" class="lbl s5" text-anchor="middle">E</text>
<text x="125.8" y="46.0" class="lbl s5" text-anchor="middle">F</text>
<line x1="80.3" y1="123.4" x2="245.8" y2="86.7" pathLength="1" class="draw s7 aux"/>
<text x="68.6" y="131.0" class="lbl s7" text-anchor="middle">G</text>
<text x="257.6" y="89.1" class="lbl s7" text-anchor="middle">H</text>
<path d="M 124.9 165.4 L 125.8 155.4 L 115.8 154.6" class="thin s5"/>
<path d="M 183.1 90.3 L 173.3 92.5 L 175.5 102.3" class="thin s7"/>
<line x1="72.3" y1="155.8" x2="71.4" y2="165.7" class="hl s5"/>
<line x1="158.5" y1="163.3" x2="157.7" y2="173.3" class="hl s5"/>
<line x1="188.8" y1="139.1" x2="198.6" y2="137.0" class="hl s7"/>
<line x1="187.9" y1="135.2" x2="197.7" y2="133.1" class="hl s7"/>
<line x1="172.8" y1="67.1" x2="182.6" y2="65.0" class="hl s7"/>
<line x1="172.0" y1="63.2" x2="181.7" y2="61.1" class="hl s7"/>
<circle cx="119.3" cy="114.7" r="2.8" class="dot s8"/>
<text x="108.2" y="109.7" class="lbl s8" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** একটি বৃত্ত বা বৃত্তচাপ দেওয়া আছে। এর কেন্দ্র নির্ণয় করতে হবে।

**অঙ্কনের বিবরণ:**

1. প্রদত্ত বৃত্ত বা চাপের ওপর তিনটি ভিন্ন বিন্দু $A$, $B$ ও $C$ নিই।
2. $A, B$ এবং $B, C$ যোগ করি। $AB$ ও $BC$ দুটি জ্যা।
3. $AB$-এর লম্বদ্বিখণ্ডক $EF$ আঁকি।
4. $BC$-এর লম্বদ্বিখণ্ডক $GH$ আঁকি।
5. $EF$ ও $GH$ পরস্পরকে $O$ বিন্দুতে ছেদ করে। তাহলে $O$-ই নির্ণেয় কেন্দ্র।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $EF$, $AB$ জ্যা-এর লম্বদ্বিখণ্ডক, তাই $EF$ কেন্দ্রগামী | অনুসিদ্ধান্ত ১: জ্যা-এর লম্বদ্বিখণ্ডক কেন্দ্রগামী |
| ২. $GH$, $BC$ জ্যা-এর লম্বদ্বিখণ্ডক, তাই $GH$-ও কেন্দ্রগামী | একই কারণ |
| ৩. কেন্দ্র $EF$ ও $GH$ উভয়ের ওপর আছে | ধাপ ১ ও ২ |
| ৪. $EF$ ও $GH$-এর একমাত্র সাধারণ বিন্দু $O$ | $A$, $B$, $C$ সমরেখ নয়, তাই $EF$ ও $GH$ সমান্তরাল নয়; দুটি ভিন্ন সরলরেখা একটির বেশি বিন্দুতে ছেদ করে না |
| ৫. $\therefore O$-ই বৃত্ত বা বৃত্তচাপটির কেন্দ্র | **(প্রমাণিত)** |

চাপ দেওয়া থাকলেও কাজ হুবহু এক। নিচের ছবিতে শুধু চাপটুকু জানা ছিল।

::: fig চিত্র: শুধু একটি চাপ থেকে কেন্দ্র; শেষে পুরো বৃত্তটিও আঁকা যায়
<svg viewBox="0 0 293 317" width="293" class="anim">
<path d="M 19.8 167.2 A 130.0 130.0 0 0 0 273.2 167.2" pathLength="1" class="draw s1 thick"/>
<circle cx="28.7" cy="192.9" r="2.8" class="dot s2"/>
<text x="16.0" y="203.9" class="lbl s2" text-anchor="middle">A</text>
<circle cx="128.4" cy="266.7" r="2.8" class="dot s2"/>
<text x="126.5" y="285.6" class="lbl s2" text-anchor="middle">B</text>
<circle cx="264.3" cy="192.9" r="2.8" class="dot s2"/>
<text x="277.0" y="203.9" class="lbl s2" text-anchor="middle">C</text>
<line x1="28.7" y1="192.9" x2="128.4" y2="266.7" pathLength="1" class="draw s3"/>
<line x1="128.4" y1="266.7" x2="264.3" y2="192.9" pathLength="1" class="draw s3"/>
<path d="M 113.7 192.1 A 85.0 85.0 0 0 0 111.6 174.3" pathLength="1" class="draw s4 arc"/>
<path d="M 122.0 182.0 A 85.0 85.0 0 0 0 104.4 185.2" pathLength="1" class="draw s4 arc"/>
<path d="M 35.1 277.7 A 85.0 85.0 0 0 0 52.7 274.5" pathLength="1" class="draw s4 arc"/>
<path d="M 43.4 267.6 A 85.0 85.0 0 0 0 45.5 285.4" pathLength="1" class="draw s4 arc"/>
<path d="M 177.9 185.7 A 95.0 95.0 0 0 0 161.8 177.8" pathLength="1" class="draw s6 arc"/>
<path d="M 171.6 172.5 A 95.0 95.0 0 0 0 169.4 190.3" pathLength="1" class="draw s6 arc"/>
<path d="M 221.2 287.2 A 95.0 95.0 0 0 0 223.4 269.4" pathLength="1" class="draw s6 arc"/>
<path d="M 214.8 274.0 A 95.0 95.0 0 0 0 231.0 281.9" pathLength="1" class="draw s6 arc"/>
<line x1="35.7" y1="287.8" x2="164.4" y2="113.9" pathLength="1" class="draw s5 aux"/>
<text x="28.5" y="302.5" class="lbl s5" text-anchor="middle">E</text>
<text x="171.5" y="109.2" class="lbl s5" text-anchor="middle">F</text>
<line x1="132.2" y1="111.6" x2="229.4" y2="290.6" pathLength="1" class="draw s7 aux"/>
<text x="126.5" y="106.1" class="lbl s7" text-anchor="middle">G</text>
<text x="235.1" y="306.2" class="lbl s7" text-anchor="middle">H</text>
<path d="M 86.6 235.8 L 92.5 227.7 L 84.5 221.8" class="thin s5"/>
<path d="M 205.2 225.1 L 200.4 216.3 L 191.6 221.0" class="thin s7"/>
<line x1="56.6" y1="207.4" x2="50.6" y2="215.4" class="hl s5"/>
<line x1="106.5" y1="244.3" x2="100.5" y2="252.3" class="hl s5"/>
<line x1="158.3" y1="244.8" x2="163.0" y2="253.6" class="hl s7"/>
<line x1="161.8" y1="242.9" x2="166.5" y2="251.7" class="hl s7"/>
<line x1="226.2" y1="207.9" x2="231.0" y2="216.7" class="hl s7"/>
<line x1="229.7" y1="206.0" x2="234.5" y2="214.8" class="hl s7"/>
<circle cx="146.5" cy="138.0" r="2.8" class="dot s8"/>
<text x="165.5" y="143.0" class="lbl s8" text-anchor="middle">O</text>
<path d="M 273.2 167.2 A 130.0 130.0 0 1 0 19.8 167.2" class="s9 dash"/>
</svg>
:::

::: tip ছবি নিখুঁত করার কৌশল
$A$, $B$, $C$ পরস্পর থেকে দূরে দূরে নাও। বিন্দুগুলো কাছাকাছি হলে লম্বদ্বিখণ্ডক দুটি প্রায় সমান্তরাল হয়ে যায়, আর ছেদবিন্দু ঠিক কোথায় তা বোঝা কঠিন হয়। শেষে কম্পাসের কাঁটা $O$-তে বসিয়ে দেখো, পেনসিল $A$, $B$, $C$ তিনটি দিয়েই যায় কি না।
:::

::: example নিজস্ব উদাহরণ: ভাঙা থালার ব্যাসার্ধ
একটি ভাঙা গোল থালার টুকরোয় $AB=16$ সেমি একটি জ্যা। $AB$-এর মধ্যবিন্দু $D$ থেকে চাপ পর্যন্ত লম্ব দূরত্ব $DC=4$ সেমি (ছোট চাপের দিকে)। থালাটির ব্যাসার্ধ কত ছিল?

::: sol
::: fig চিত্র: ভাঙা থালার চাপ $ACB$; $D$, $AB$ জ্যা-এর মধ্যবিন্দু
<svg viewBox="0 0 235 258" width="240" class="anim">
<path d="M 205.5 74.0 A 110.0 110.0 0 0 0 29.5 74.0" pathLength="1" class="draw s1 thick"/>
<path d="M 29.5 74.0 A 110.0 110.0 0 1 0 205.5 74.0" class="s4 dash"/>
<line x1="29.5" y1="74.0" x2="205.5" y2="74.0" pathLength="1" class="draw s1"/>
<line x1="117.5" y1="74.0" x2="117.5" y2="30.0" pathLength="1" class="draw s2 hl"/>
<line x1="117.5" y1="140.0" x2="117.5" y2="74.0" pathLength="1" class="draw s3 aux"/>
<line x1="117.5" y1="140.0" x2="29.5" y2="74.0" pathLength="1" class="draw s3 aux"/>
<path d="M 107.5 74.0 L 107.5 84.0 L 117.5 84.0" class="thin s3"/>
<circle cx="29.5" cy="74.0" r="2.8" class="dot s1"/>
<text x="17.4" y="72.0" class="lbl s1" text-anchor="middle">A</text>
<circle cx="205.5" cy="74.0" r="2.8" class="dot s1"/>
<text x="217.6" y="72.0" class="lbl s1" text-anchor="middle">B</text>
<circle cx="117.5" cy="30.0" r="2.8" class="dot s2"/>
<text x="117.5" y="21.0" class="lbl s2" text-anchor="middle">C</text>
<circle cx="117.5" cy="74.0" r="2.8" class="dot s2"/>
<text x="129.0" y="87.0" class="lbl s2" text-anchor="middle">D</text>
<circle cx="117.5" cy="140.0" r="2.8" class="dot s3"/>
<text x="124.5" y="157.1" class="lbl s3" text-anchor="middle">O</text>
<text x="127.5" y="57.0" class="num s2" text-anchor="middle">4</text>
<text x="73.5" y="69.0" class="num s2" text-anchor="middle">8</text>
<text x="63.7" y="118.9" class="lbl s3" text-anchor="middle">r</text>
<text x="141.5" y="112.0" class="num s3" text-anchor="middle">r − 4</text>
</svg>
:::

ধরি, কেন্দ্র $O$ এবং ব্যাসার্ধ $r$ সেমি। $CD$, $AB$-এর লম্বদ্বিখণ্ডক, তাই $CD$ বর্ধিত করলে $O$ দিয়ে যায়।

এখানে $AD=\dfrac{16}{2}=8$ সেমি এবং $OD=OC-DC=(r-4)$ সেমি।

সমকোণী $\triangle ODA$-এ পিথাগোরাসের উপপাদ্য থেকে,
$$\begin{aligned}
OA^2 &= OD^2+AD^2 \\
r^2 &= (r-4)^2+8^2 \\
r^2 &= r^2-8r+16+64 \\
8r &= 80 \\
r &= 10
\end{aligned}$$
**উত্তর:** ব্যাসার্ধ $10$ সেমি।
:::
:::

### বৃত্তের স্পর্শক অঙ্কন

::: concept কোথা থেকে কয়টি স্পর্শক?
একটি বিন্দু $P$ থেকে একটি বৃত্তের কয়টি স্পর্শক আঁকা যাবে, তা নির্ভর করে $P$ কোথায় আছে তার ওপর। ভেতরের বিন্দু দিয়ে যে রেখাই টানো, তা বৃত্তকে দুই বিন্দুতে কাটবেই; সেটি ছেদক, স্পর্শক নয়।
:::

::: fig চিত্র: $P$ বিন্দু ভেতরে, ওপরে ও বাইরে থাকলে স্পর্শকের সংখ্যা
<svg viewBox="0 0 547 177" width="500" class="anim">
<circle cx="71.8" cy="72.8" r="48.0" pathLength="1" class="draw s1"/>
<circle cx="71.8" cy="72.8" r="2.8" class="dot s1"/>
<circle cx="236.8" cy="72.8" r="48.0" pathLength="1" class="draw s4"/>
<circle cx="236.8" cy="72.8" r="2.8" class="dot s4"/>
<circle cx="401.8" cy="72.8" r="48.0" pathLength="1" class="draw s7"/>
<circle cx="401.8" cy="72.8" r="2.8" class="dot s7"/>
<line x1="8.0" y1="78.7" x2="124.5" y2="36.3" pathLength="1" class="draw s2 thin"/>
<line x1="39.9" y1="130.1" x2="61.5" y2="8.0" pathLength="1" class="draw s2 thin"/>
<line x1="116.0" y1="116.6" x2="21.0" y2="36.9" pathLength="1" class="draw s2 thin"/>
<circle cx="51.8" cy="62.8" r="2.8" class="dot s1"/>
<text x="39.6" y="82.3" class="lbl s1" text-anchor="middle">P</text>
<line x1="174.8" y1="120.8" x2="298.8" y2="120.8" pathLength="1" class="draw s5 hl"/>
<line x1="236.8" y1="72.8" x2="236.8" y2="120.8" pathLength="1" class="draw s5 aux"/>
<path d="M 246.8 120.8 L 246.8 110.8 L 236.8 110.8" class="thin s5"/>
<circle cx="236.8" cy="120.8" r="2.8" class="dot s4"/>
<text x="236.8" y="139.8" class="lbl s4" text-anchor="middle">P</text>
<line x1="516.8" y1="72.8" x2="388.6" y2="13.9" pathLength="1" class="draw s8 hl"/>
<line x1="401.8" y1="72.8" x2="421.8" y2="29.2" pathLength="1" class="draw s8 aux"/>
<path d="M 430.9 33.3 L 426.8 42.4 L 417.7 38.2" class="thin s8"/>
<line x1="516.8" y1="72.8" x2="388.6" y2="131.7" pathLength="1" class="draw s8 hl"/>
<line x1="401.8" y1="72.8" x2="421.8" y2="116.4" pathLength="1" class="draw s8 aux"/>
<path d="M 430.9 112.2 L 426.8 103.1 L 417.7 107.3" class="thin s8"/>
<circle cx="516.8" cy="72.8" r="2.8" class="dot s7"/>
<text x="530.8" y="77.8" class="lbl s7" text-anchor="middle">P</text>
<text x="71.8" y="165.8" class="bn s2" text-anchor="middle">স্পর্শক নেই</text>
<text x="236.8" y="165.8" class="bn s5" text-anchor="middle">একটি স্পর্শক</text>
<text x="426.8" y="165.8" class="bn s8" text-anchor="middle">দুইটি স্পর্শক</text>
</svg>
:::

::: compare বিন্দুর অবস্থান ও স্পর্শক ($r$ ব্যাসার্ধ, $O$ কেন্দ্র)
| $P$ কোথায় | শর্ত | স্পর্শকের সংখ্যা | কীভাবে আঁকবে |
|---|---|---|---|
| বৃত্তের ভেতরে | $OP<r$ | $0$ | আঁকা যায় না |
| বৃত্তের ওপরে | $OP=r$ | $1$ | $OP$-এর ওপর $P$ বিন্দুতে লম্ব (সম্পাদ্য ৭) |
| বৃত্তের বাইরে | $OP>r$ | $2$ | $OP$-কে ব্যাস ধরে বৃত্ত (সম্পাদ্য ৮) |
:::

### সম্পাদ্য ৭: বৃত্তের কোনো বিন্দুতে স্পর্শক

::: formula সম্পাদ্য ৭
বৃত্তের ওপরের কোনো বিন্দুতে একটি স্পর্শক আঁকতে হবে।
:::

::: fig চিত্র: $A$ বিন্দুতে $OA$-এর ওপর লম্ব $AP$-ই স্পর্শক
<svg viewBox="0 0 281 248" width="300" class="anim">
<circle cx="118.0" cy="93.0" r="85.0" pathLength="1" class="draw s1"/>
<circle cx="118.0" cy="93.0" r="2.8" class="dot s1"/>
<text x="118.0" y="84.0" class="lbl s1" text-anchor="middle">O</text>
<circle cx="118.0" cy="178.0" r="2.8" class="dot s1"/>
<text x="104.1" y="192.8" class="lbl s1" text-anchor="middle">A</text>
<line x1="118.0" y1="93.0" x2="118.0" y2="178.0" pathLength="1" class="draw s2 thick"/>
<line x1="118.0" y1="178.0" x2="118.0" y2="240.0" class="s2 dash aux"/>
<path d="M 126.9 143.1 A 36.0 36.0 0 0 0 109.1 143.1" pathLength="1" class="draw s3 arc"/>
<path d="M 109.1 212.9 A 36.0 36.0 0 0 0 126.9 212.9" pathLength="1" class="draw s3 arc"/>
<circle cx="118.0" cy="142.0" r="2.8" class="dot s3"/>
<text x="102.0" y="147.0" class="lbl s3" text-anchor="middle">K</text>
<circle cx="118.0" cy="214.0" r="2.8" class="dot s3"/>
<text x="102.0" y="219.0" class="lbl s3" text-anchor="middle">L</text>
<path d="M 162.7 184.9 A 62.0 62.0 0 0 0 173.2 170.3" pathLength="1" class="draw s4 arc"/>
<path d="M 173.2 185.7 A 62.0 62.0 0 0 0 162.7 171.1" pathLength="1" class="draw s4 arc"/>
<line x1="8.0" y1="178.0" x2="253.0" y2="178.0" pathLength="1" class="draw s5 hl"/>
<text x="265.0" y="183.0" class="lbl s5" text-anchor="middle">P</text>
<path d="M 128.0 178.0 L 128.0 168.0 L 118.0 168.0" class="thin s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তের ওপর $A$ একটি বিন্দু। $A$ বিন্দুতে বৃত্তটির স্পর্শক আঁকতে হবে।

**অঙ্কনের বিবরণ:**

1. $O, A$ যোগ করি এবং $OA$-কে $A$-এর বাইরের দিকে একটু বাড়াই।
2. $A$-কে কেন্দ্র করে যেকোনো ব্যাসার্ধে চাপ এঁকে $OA$ রেখায় দুই পাশে $K$ ও $L$ বিন্দু নিই; $AK=AL$।
3. $K$ ও $L$-কে কেন্দ্র করে $AK$-এর চেয়ে বড় একই ব্যাসার্ধে দুটি চাপ আঁকি। তারা এক বিন্দুতে ছেদ করে।
4. ওই ছেদবিন্দু ও $A$ দিয়ে $AP$ রেখা টানি। তাহলে $AP\perp OA$ এবং $AP$-ই নির্ণেয় স্পর্শক।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA$, $A$ বিন্দুগামী ব্যাসার্ধ | $A$ বৃত্তের ওপর অবস্থিত |
| ২. $AP\perp OA$ | অঙ্কন অনুসারে |
| ৩. $\therefore AP$, $A$ বিন্দুতে বৃত্তটির স্পর্শক | অনুসিদ্ধান্ত ১০: ব্যাসার্ধের প্রান্তবিন্দুতে তার ওপর লম্ব রেখা স্পর্শক **(প্রমাণিত)** |

::: tip বিশেষ দ্রষ্টব্য
$A$ বিন্দুতে $OA$-এর ওপর একটিমাত্র লম্ব টানা যায়। তাই বৃত্তের কোনো বিন্দুতে **একটিমাত্র** স্পর্শক আঁকা যায় (অনুসিদ্ধান্ত ৮)।
:::

::: warn
কেন্দ্র দেওয়া না থাকলে চোখের আন্দাজে $O$ বসাবে না। আগে সম্পাদ্য ৬ দিয়ে কেন্দ্র বের করো, তারপর $OA$ যোগ করো। আর রুলার বৃত্তের গায়ে "ছুঁইয়ে" টানা রেখা অঙ্কন হিসেবে গ্রহণযোগ্য নয়; লম্ব আঁকার চাপের দাগ থাকতে হবে।
:::

### সম্পাদ্য ৮: বহিঃস্থ বিন্দু থেকে স্পর্শক

::: concept স্পর্শবিন্দু খুঁজব কীভাবে?
বাইরের বিন্দু $P$ থেকে স্পর্শক আঁকতে গেলে স্পর্শবিন্দু $A$ আগে জানা থাকে না। তবে এটুকু জানি যে $\angle PAO=90^\circ$ হতে হবে। কোন কোন বিন্দু থেকে $PO$ রেখাংশকে সমকোণে দেখা যায়? অর্ধবৃত্তস্থ কোণ সমকোণ, তাই $PO$ ব্যাসের বৃত্তের ওপরের বিন্দুগুলো থেকে। কাজেই প্রদত্ত বৃত্ত আর $PO$ ব্যাসের বৃত্ত যেখানে মেলে, সেখানেই স্পর্শবিন্দু।
:::

::: formula সম্পাদ্য ৮
বৃত্তের বহিঃস্থ কোনো বিন্দু থেকে বৃত্তটির স্পর্শক আঁকতে হবে।
:::

::: fig চিত্র: $PO$ ব্যাসের বৃত্ত প্রদত্ত বৃত্তকে $A$ ও $B$-তে কাটে; $PA$, $PB$ স্পর্শক
<svg viewBox="0 0 298 246" width="380" class="anim">
<circle cx="220.0" cy="122.8" r="70.0" pathLength="1" class="draw s1"/>
<circle cx="220.0" cy="122.8" r="2.8" class="dot s1"/>
<text x="234.0" y="127.8" class="lbl s1" text-anchor="middle">O</text>
<circle cx="30.0" cy="122.8" r="2.8" class="dot s1"/>
<text x="16.0" y="127.8" class="lbl s1" text-anchor="middle">P</text>
<line x1="30.0" y1="122.8" x2="220.0" y2="122.8" pathLength="1" class="draw s2"/>
<path d="M 131.4 26.3 A 140.0 140.0 0 0 0 118.2 14.1" pathLength="1" class="draw s3 arc"/>
<path d="M 131.8 14.1 A 140.0 140.0 0 0 0 118.6 26.3" pathLength="1" class="draw s3 arc"/>
<path d="M 118.2 231.6 A 140.0 140.0 0 0 0 131.4 219.4" pathLength="1" class="draw s3 arc"/>
<path d="M 118.6 219.4 A 140.0 140.0 0 0 0 131.8 231.6" pathLength="1" class="draw s3 arc"/>
<line x1="125.0" y1="8.0" x2="125.0" y2="237.7" class="s3 dash aux"/>
<circle cx="125.0" cy="122.8" r="2.8" class="dot s3"/>
<text x="112.7" y="138.1" class="lbl s3" text-anchor="middle">M</text>
<circle cx="125.0" cy="122.8" r="95.0" pathLength="1" class="draw s4 aux"/>
<circle cx="194.2" cy="57.8" r="2.8" class="dot s4"/>
<text x="198.1" y="48.3" class="lbl s4" text-anchor="middle">A</text>
<circle cx="194.2" cy="187.9" r="2.8" class="dot s4"/>
<text x="198.1" y="207.4" class="lbl s4" text-anchor="middle">B</text>
<line x1="30.0" y1="122.8" x2="194.2" y2="57.8" pathLength="1" class="draw s5 hl"/>
<line x1="30.0" y1="122.8" x2="194.2" y2="187.9" pathLength="1" class="draw s5 hl"/>
<line x1="220.0" y1="122.8" x2="194.2" y2="57.8" class="s6 dash"/>
<line x1="220.0" y1="122.8" x2="194.2" y2="187.9" class="s6 dash"/>
<path d="M 184.9 61.4 L 188.6 70.7 L 197.9 67.1" class="thin s7"/>
<path d="M 184.9 184.2 L 188.6 174.9 L 197.9 178.6" class="thin s7"/>
</svg>
:::

**বিশেষ নির্বচন:** $P$, $O$ কেন্দ্রবিশিষ্ট বৃত্তের বাইরের একটি বিন্দু। $P$ থেকে ওই বৃত্তের স্পর্শক আঁকতে হবে।

**অঙ্কনের বিবরণ:**

1. $P, O$ যোগ করি। $PO$-এর লম্বদ্বিখণ্ডক এঁকে মধ্যবিন্দু $M$ বের করি।
2. $M$-কে কেন্দ্র করে $MO$-এর সমান ব্যাসার্ধে একটি বৃত্ত আঁকি। এটি প্রদত্ত বৃত্তকে $A$ ও $B$ বিন্দুতে ছেদ করে।
3. $A, P$ এবং $B, P$ যোগ করি। তাহলে $AP$ ও $BP$ উভয়েই নির্ণেয় স্পর্শক।

**প্রমাণ:** $A, O$ এবং $B, O$ যোগ করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $APB$ বৃত্তে $PO$ একটি ব্যাস | $M$ কেন্দ্র এবং $MP=MO$ |
| ২. $\therefore \angle PAO=90^\circ$ | অর্ধবৃত্তস্থ কোণ সমকোণ (উপপাদ্য ২২) |
| ৩. $\therefore AP\perp OA$ | ধাপ ২ |
| ৪. $\therefore AP$, $A$ বিন্দুতে $O$ কেন্দ্রিক বৃত্তের স্পর্শক | $OA$ ব্যাসার্ধ; অনুসিদ্ধান্ত ১০ |
| ৫. একইভাবে $\angle PBO=90^\circ$, তাই $BP$-ও স্পর্শক | **(প্রমাণিত)** |

::: tip বিশেষ দ্রষ্টব্য: দুইটি এবং কেবল দুইটি
$P$ থেকে আঁকা কোনো স্পর্শক $T$ বিন্দুতে স্পর্শ করলে $\angle PTO=90^\circ$। তাই $T$ অবশ্যই $PO$ ব্যাসের বৃত্তের ওপর থাকবে (অনুসিদ্ধান্ত ৪)। দুটি ভিন্ন বৃত্ত দুইটির বেশি বিন্দুতে ছেদ করে না, তাই $T$ হতে পারে শুধু $A$ বা $B$। অর্থাৎ বহিঃস্থ বিন্দু থেকে ঠিক **দুইটি** স্পর্শক আঁকা যায়, আর উপপাদ্য ২৬ থেকে $PA=PB$।
:::

::: warn
সহায়ক বৃত্তের কেন্দ্র $M$, $P$ নয়; ব্যাসার্ধ $MO$, পুরো $PO$ নয়। এই ভুল করলে $PA$, $PB$ বৃত্তকে স্পর্শ না করে কেটে ফেলে।
:::

::: example নিজস্ব উদাহরণ: স্পর্শকের সংখ্যা ও দৈর্ঘ্য
$O$ কেন্দ্রবিশিষ্ট বৃত্তের ব্যাসার্ধ $5$ সেমি। $P$, $Q$, $R$ বিন্দুর জন্য $OP=13$ সেমি, $OQ=5$ সেমি, $OR=3$ সেমি।

(ক) কোন বিন্দু থেকে কয়টি স্পর্শক আঁকা যাবে?

(খ) $P$ থেকে আঁকা স্পর্শক $PA$-এর দৈর্ঘ্য কত?

::: sol
**(ক)** $OP=13>5$, তাই $P$ বাইরে: **দুইটি** স্পর্শক। $OQ=5=r$, তাই $Q$ বৃত্তের ওপর: **একটি**। আর $OR=3<5$ বলে $R$ ভেতরে: **একটিও না**।

**(খ)** $A$ স্পর্শবিন্দু হলে $OA\perp PA$ (উপপাদ্য ২৫)। সমকোণী $\triangle PAO$-এ অতিভুজ $PO$।
$$\begin{aligned}
PA^2 &= PO^2-OA^2 \\
&= 13^2-5^2 \\
&= 169-25=144 \\
\therefore PA &= 12
\end{aligned}$$
**উত্তর:** (ক) $P$ থেকে $2$টি, $Q$ থেকে $1$টি, $R$ থেকে $0$টি; (খ) $12$ সেমি।
:::
:::

::: tip স্পর্শকের দৈর্ঘ্যের সূত্র
কেন্দ্র থেকে $d$ দূরত্বের বহিঃস্থ বিন্দু থেকে $r$ ব্যাসার্ধের বৃত্তে স্পর্শকের দৈর্ঘ্য $=\sqrt{d^2-r^2}$। অঙ্কনের পর মেপে এই মানের সঙ্গে মেলালে ছবি ঠিক হয়েছে কি না বোঝা যায়।
:::
