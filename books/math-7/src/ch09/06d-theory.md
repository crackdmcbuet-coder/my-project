### সম্পাদ্য ৬: সমকোণী ত্রিভুজের অতিভুজ ও আরেকটি বাহু

::: concept দেয়ালে হেলানো মই
দেয়াল মাটির সাথে সমকোণে দাঁড়ানো। মইয়ের গোড়া দেয়াল থেকে কত দূরে (বাহু $b$) আর মইটি কত লম্বা (অতিভুজ $a$) জানলে মইয়ের মাথা দেয়ালের কোথায় ঠেকবে, তা ঠিক হয়ে যায়। সমকোণটি আগে থেকেই জানা, তাই আর মাত্র **দুটি** মাপ লাগে।
:::

::: formula সম্পাদ্য ৬
কোনো সমকোণী ত্রিভুজের অতিভুজ $a$ ও অপর একটি বাহু $b$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

**শর্ত:** $a>b$, কারণ অতিভুজই সমকোণী ত্রিভুজের বৃহত্তম বাহু।
:::

::: fig চিত্র: সম্পাদ্য ৬ — বাঁয়ে প্রদত্ত বাহু, ডানে অঙ্কন
<svg viewBox="0 0 440 190" width="440" class="anim">
<line x1="26.0" y1="22.0" x2="172.2" y2="22.0" class="thick"/>
<text x="14.0" y="25.0" class="lbl" text-anchor="middle">a</text>
<line x1="26.0" y1="42.0" x2="117.8" y2="42.0" class="thick"/>
<text x="14.0" y="45.0" class="lbl" text-anchor="middle">b</text>
<polygon points="265.0,46.2 265.0,160.0 356.8,160.0" class="fillA s9" stroke="none"/>
<line x1="219.1" y1="160.0" x2="265.0" y2="160.0" class="dash s3"/>
<line x1="265.0" y1="160.0" x2="394.2" y2="160.0" class="arrow s1"/>
<text x="265.0" y="179.0" class="lbl s1" text-anchor="middle">B</text>
<text x="402.2" y="178.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 355.7 174.4 A 91.8 91.8 0 0 0 355.7 145.6" pathLength="1" class="arc draw s2"/>
<text x="365.8" y="178.0" class="lbl s2" text-anchor="middle">C</text>
<text x="314.9" y="180.0" class="lbl s2" text-anchor="middle">b</text>
<path d="M 235.1 153.6 A 30.6 30.6 0 0 0 235.1 166.4" pathLength="1" class="arc draw s3"/>
<path d="M 294.9 166.4 A 30.6 30.6 0 0 0 294.9 153.6" pathLength="1" class="arc draw s3"/>
<path d="M 275.2 119.1 A 57.8 57.8 0 0 0 253.2 105.3" pathLength="1" class="arc draw s4"/>
<path d="M 276.8 105.3 A 57.8 57.8 0 0 0 254.8 119.1" pathLength="1" class="arc draw s5"/>
<line x1="265.0" y1="160.0" x2="265.0" y2="19.0" pathLength="1" class="s6 draw"/>
<text x="277.0" y="25.0" class="lbl s6" text-anchor="middle">E</text>
<path d="M274.5 160.0 L274.5 150.5 L265.0 150.5" class="thin s6"/>
<path d="M 283.9 33.3 A 146.2 146.2 0 0 0 248.3 62.0" pathLength="1" class="arc draw s7"/>
<circle cx="265.0" cy="46.2" r="2.5" class="dot s7"/>
<text x="251.0" y="48.2" class="lbl s7" text-anchor="middle">A</text>
<line x1="356.8" y1="160.0" x2="265.0" y2="46.2" pathLength="1" class="hl s8 draw"/>
<text x="322.6" y="97.7" class="lbl s8" text-anchor="middle">a</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $BD$ থেকে $b$ এর সমান করে $BC$ নিই।
2. $BC$ রেখার $B$ বিন্দুতে $BE$ লম্ব আঁকি। (এজন্য $DB$ কে $B$ এর বাইরে একটু বাড়িয়ে নিই।)
3. $C$ কে কেন্দ্র করে $a$ এর সমান ব্যাসার্ধে চাপ আঁকি, যেন তা $BE$ কে $A$ বিন্দুতে ছেদ করে। $A,C$ যোগ করি। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=b$ | অঙ্কন অনুসারে |
| ২. $\angle ABC=$ এক সমকোণ | $BE\perp BC$ এবং $A$ বিন্দুটি $BE$ এর উপর |
| ৩. $AC=a$, এবং $AC$-ই অতিভুজ | $C$ কেন্দ্রিক চাপের ব্যাসার্ধ $a$; $AC$ সমকোণের বিপরীত বাহু |
| ৪. $\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ | ধাপ ১, ২ ও ৩ **(প্রমাণিত)** |

::: warn
অতিভুজের মাপ কখনো লম্ব $BE$ বরাবর কাটবে না। অতিভুজ সমকোণের **বিপরীতে** থাকে, তাই চাপটি আঁকতে হয় $C$ থেকে, $B$ থেকে নয়।
:::

::: example উদাহরণ ১৮ — অতিভুজ $5$ সেমি, এক বাহু $3$ সেমি
একটি সমকোণী ত্রিভুজের অতিভুজ $5$ সেমি ও অপর একটি বাহু $3$ সেমি। ত্রিভুজটি আঁকো।

::: sol
1. রশ্মি $BD$ থেকে $BC=3$ সেমি কাটি।
2. $B$ বিন্দুতে $BE\perp BC$ আঁকি।
3. $C$ কে কেন্দ্র করে $5$ সেমি ব্যাসার্ধে চাপ আঁকি; এটি $BE$ কে $A$ বিন্দুতে কাটে। $A,C$ যোগ করি। $\triangle ABC$-ই নির্ণেয় ত্রিভুজ।

::: fig চিত্র: $AC=5$ সেমি, $BC=3$ সেমি, $\angle B=90^\circ$
<svg viewBox="0 0 240 225" width="240" class="anim">
<polygon points="75.0,59.0 75.0,195.0 177.0,195.0" class="fillA s9" stroke="none"/>
<line x1="29.1" y1="195.0" x2="75.0" y2="195.0" class="dash s3"/>
<line x1="75.0" y1="195.0" x2="214.4" y2="195.0" class="arrow s1"/>
<text x="75.0" y="214.0" class="lbl s1" text-anchor="middle">B</text>
<text x="222.4" y="213.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 175.7 211.0 A 102.0 102.0 0 0 0 175.7 179.0" pathLength="1" class="arc draw s2"/>
<text x="186.0" y="213.0" class="lbl s2" text-anchor="middle">C</text>
<text x="130.0" y="215.0" class="num s2" text-anchor="middle">3 সেমি</text>
<path d="M 45.1 188.6 A 30.6 30.6 0 0 0 45.1 201.4" pathLength="1" class="arc draw s3"/>
<path d="M 104.9 201.4 A 30.6 30.6 0 0 0 104.9 188.6" pathLength="1" class="arc draw s3"/>
<path d="M 85.2 154.1 A 57.8 57.8 0 0 0 63.2 140.3" pathLength="1" class="arc draw s4"/>
<path d="M 86.8 140.3 A 57.8 57.8 0 0 0 64.8 154.1" pathLength="1" class="arc draw s5"/>
<line x1="75.0" y1="195.0" x2="75.0" y2="31.8" pathLength="1" class="s6 draw"/>
<text x="87.0" y="37.8" class="lbl s6" text-anchor="middle">E</text>
<path d="M84.5 195.0 L84.5 185.5 L75.0 185.5" class="thin s6"/>
<path d="M 97.5 44.7 A 170.0 170.0 0 0 0 55.0 76.6" pathLength="1" class="arc draw s7"/>
<circle cx="75.0" cy="59.0" r="2.5" class="dot s7"/>
<text x="61.0" y="61.0" class="lbl s7" text-anchor="middle">A</text>
<line x1="177.0" y1="195.0" x2="75.0" y2="59.0" pathLength="1" class="hl s8 draw"/>
<text x="148.4" y="114.2" class="num s8" text-anchor="middle">5 সেমি</text>
<text x="47.0" y="131.0" class="num s9" text-anchor="middle">4 সেমি</text>
</svg>
:::

**মিলিয়ে দেখো:** $AB$ মাপলে $4$ সেমি পাওয়ার কথা।
:::
:::

#### অতিভুজের সাথে একটি সূক্ষ্মকোণ দেওয়া থাকলে

সমকোণী ত্রিভুজের সূক্ষ্মকোণ দুটি পরস্পর পূরক। তাই একটি জানলে অন্যটি $=90^\circ-$ জানা কোণ। তখন অতিভুজের সংলগ্ন **দুটি** কোণই জানা হয়ে যায়, আর সম্পাদ্য ৩ এর মতো আঁকা যায়।

::: example উদাহরণ ১৯ — অতিভুজ $6$ সেমি, একটি সূক্ষ্মকোণ $35^\circ$
একটি সমকোণী ত্রিভুজের অতিভুজ $6$ সেমি ও একটি সূক্ষ্মকোণ $35^\circ$। ত্রিভুজটি আঁকো।

::: sol
অপর সূক্ষ্মকোণ $=90^\circ-35^\circ=55^\circ$।

::: fig চিত্র: অতিভুজ $AC=6$ সেমি, $\angle A=35^\circ$, $\angle C=55^\circ$
<svg viewBox="0 0 290 180" width="290" class="anim">
<polygon points="160.9,54.2 24.0,150.0 228.0,150.0" class="fillA s9" stroke="none"/>
<line x1="24.0" y1="150.0" x2="262.0" y2="150.0" class="arrow s1"/>
<text x="14.0" y="162.0" class="lbl s1" text-anchor="middle">A</text>
<text x="270.0" y="168.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 226.9 171.3 A 204.0 204.0 0 0 0 226.9 128.7" pathLength="1" class="arc draw s2"/>
<text x="237.0" y="168.0" class="lbl s2" text-anchor="middle">C</text>
<text x="126.0" y="169.0" class="num s2" text-anchor="middle">6 সেমি</text>
<path d="M 47.7 152.1 A 23.8 23.8 0 0 0 41.1 133.5" pathLength="1" class="arc draw s3"/>
<path d="M 46.7 135.7 A 14.3 14.3 0 0 0 40.5 137.7" pathLength="1" class="arc draw s4"/>
<text x="66.2" y="140.7" class="num s4" text-anchor="middle">35°</text>
<line x1="24.0" y1="150.0" x2="180.4" y2="40.5" pathLength="1" class="hl s5 draw"/>
<text x="190.4" y="42.5" class="lbl s5" text-anchor="middle">E</text>
<path d="M 217.6 128.6 A 23.8 23.8 0 0 0 204.3 152.1" pathLength="1" class="arc draw s6"/>
<path d="M 218.5 133.3 A 22.0 22.0 0 0 0 209.7 128.7" pathLength="1" class="arc draw s7"/>
<text x="193.3" y="135.9" class="num s7" text-anchor="middle">55°</text>
<line x1="228.0" y1="150.0" x2="147.2" y2="34.7" pathLength="1" class="hl s8 draw"/>
<text x="137.2" y="36.7" class="lbl s8" text-anchor="middle">F</text>
<circle cx="160.9" cy="54.2" r="2.5" class="dot s9"/>
<text x="160.9" y="39.2" class="lbl s9" text-anchor="middle">B</text>
<path d="M153.1 59.6 L158.5 67.4 L166.3 61.9" class="thin s10"/>
</svg>
:::

1. রশ্মি $AD$ থেকে অতিভুজ $AC=6$ সেমি কাটি।
2. $AC$ এর একই পাশে $A$ বিন্দুতে $\angle CAE=35^\circ$ এবং $C$ বিন্দুতে $\angle ACF=55^\circ$ আঁকি।
3. $AE$ ও $CF$ এর ছেদবিন্দু $B$। $\triangle ABC$-ই নির্ণেয় ত্রিভুজ।

**যাচাই:** $\angle B=180^\circ-(35^\circ+55^\circ)=90^\circ$, অর্থাৎ ত্রিভুজটি সত্যিই সমকোণী এবং $AC$ তার অতিভুজ।
:::
:::

### ছয়টি সম্পাদ্য পাশাপাশি

::: compare কোন উপাত্তে কোন সম্পাদ্য
| সম্পাদ্য | কী দেওয়া আছে | $A$ বিন্দু (সম্পাদ্য ৫-এ $C$) পাই কীভাবে | শর্ত |
|:---|:---|:---|:---|
| ১ | তিন বাহু | দুটি চাপের ছেদে | ছোট দুই বাহুর যোগফল $>$ বড় বাহু |
| ২ | দুই বাহু ও অন্তর্ভুক্ত কোণ | কোণের বাহু থেকে $b$ কেটে | কোণ $<180^\circ$ |
| ৩ | এক বাহু ও সংলগ্ন দুই কোণ | দুটি রশ্মির ছেদে | দুই কোণের যোগফল $<180^\circ$ |
| ৪ | দুই কোণ ও একটির বিপরীত বাহু | সমান্তরাল রেখা এঁকে, দুটি রশ্মির ছেদে | দুই কোণের যোগফল $<180^\circ$ |
| ৫ | দুই বাহু ও একটির বিপরীত কোণ | চাপ ও রশ্মির ছেদে | $0$, $1$ বা $2$টি ত্রিভুজ হতে পারে |
| ৬ | অতিভুজ ও এক বাহু | লম্ব ও চাপের ছেদে | অতিভুজ $>$ বাহু |
:::
