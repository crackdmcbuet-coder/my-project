## ৮.২ বৃত্তচাপ, বৃত্তস্থ কোণ ও কেন্দ্রস্থ কোণ

### বৃত্তচাপ (Arc)

::: concept চুড়ি ভাঙলে যা হয়
একটি কাচের চুড়ি দুই জায়গায় ভাঙলে দুটি বাঁকা টুকরো পাওয়া যায়। চুড়িটি যদি বৃত্ত হয়, তবে প্রতিটি টুকরো একটি **চাপ**, আর ভাঙার জায়গা দুটি চাপের দুই প্রান্ত। টুকরো দুটি সাধারণত অসমান হয়: একটি ছোট, একটি বড়।
:::

::: formula চাপ ও তার নাম
- বৃত্তের ওপর যেকোনো দুই বিন্দুর মধ্যবর্তী পরিধির অংশকে **চাপ** বলে।
- দুই অংশ অসমান হলে ছোটটি **উপচাপ**, বড়টি **অধিচাপ**। দুই অংশ সমান হলে প্রতিটি **অর্ধবৃত্ত**।
- যে দুই বিন্দুতে চাপ শুরু ও শেষ, তারা চাপের **প্রান্তবিন্দু**; চাপের বাকি সব বিন্দু তার **অন্তঃস্থ বিন্দু**।
:::

::: fig চিত্র: $A$ ও $B$ বিন্দু বৃত্তটিকে $ARB$ (অধিচাপ) ও $ASB$ (উপচাপ) — এই দুই চাপে ভাগ করেছে
<svg viewBox="0 0 340 250" width="310" class="anim">
<path d="M 242.1 175.5 A 88 88 0 1 0 97.9 175.5" pathLength="1" class="draw s2 thick sA"/>
<path d="M 97.9 175.5 A 88 88 0 0 0 242.1 175.5" pathLength="1" class="draw s3 thick sB"/>
<circle cx="97.9" cy="175.5" r="2.8" class="dot s1"/>
<circle cx="242.1" cy="175.5" r="2.8" class="dot s1"/>
<text x="85.6" y="189.1" class="lbl s1" text-anchor="middle">A</text>
<text x="254.4" y="189.1" class="lbl s1" text-anchor="middle">B</text>
<circle cx="154.7" cy="38.3" r="2.8" class="dot s2"/>
<circle cx="170" cy="213" r="2.8" class="dot s3"/>
<text x="152.1" y="28.6" class="lbl s2" text-anchor="middle">R</text>
<text x="170" y="233" class="lbl s3" text-anchor="middle">S</text>
<text x="170" y="100" class="bn tA s2" text-anchor="middle">অধিচাপ ARB</text>
<text x="170" y="195" class="bn tB s3" text-anchor="middle">উপচাপ ASB</text>
</svg>
:::

শুধু "$AB$ চাপ" বললে কোন টুকরোটি বোঝানো হচ্ছে তা স্পষ্ট হয় না, কারণ দুটি টুকরোরই প্রান্তবিন্দু $A$ ও $B$। তাই চাপের ভেতরের একটি তৃতীয় বিন্দু মাঝখানে লিখে নাম দেওয়া হয়: চিত্রে $ARB$ চাপ মানে $R$ বিন্দু দিয়ে যাওয়া চাপটি। কেবল $AB$ লেখা থাকলে সাধারণত উপচাপটিই ধরা হয়।

লক্ষ করো, দুই চাপের সাধারণ বিন্দু মাত্র দুটি: $A$ ও $B$। এভাবে যে দুই চাপ মিলে পুরো বৃত্ত হয়, তাদের একটিকে অপরটির **অনুবন্ধী চাপ** বলে।

### কোণ কর্তৃক খণ্ডিত চাপ

::: concept টর্চের আলো
কোণের শীর্ষে একটি টর্চ রাখো, যার আলো ঠিক কোণের দুই বাহুর মাঝখানে ছড়ায়। বৃত্তের যে টুকরোটি আলোকিত হয়, কোণটি বৃত্ত থেকে সেই চাপটিই কেটে নেয়, অর্থাৎ **খণ্ডিত** বা ছিন্ন করে।
:::

::: formula কোণ কখন একটি চাপ খণ্ডিত করে
তিনটি শর্তই একসঙ্গে পূরণ হতে হবে:

- **শর্ত ১:** চাপের দুটি প্রান্তবিন্দুই কোণের বাহুর ওপর থাকবে;
- **শর্ত ২:** কোণের প্রত্যেক বাহুতে চাপের অন্তত একটি প্রান্তবিন্দু থাকবে;
- **শর্ত ৩:** চাপের প্রতিটি অন্তঃস্থ বিন্দু কোণের অভ্যন্তরে থাকবে।
:::

::: fig চিত্র: প্রথম দুটি কোণ $APB$ চাপ খণ্ডিত করে; তৃতীয় চিত্রের $ARB$ চাপ শর্ত ৩ মানে না
<svg viewBox="0 0 570 235" width="540" class="anim">
<circle cx="95" cy="95" r="68" pathLength="1" class="draw s1"/>
<line x1="95" y1="95" x2="42.9" y2="138.7" pathLength="1" class="draw s1"/>
<line x1="95" y1="95" x2="147.1" y2="138.7" pathLength="1" class="draw s1"/>
<path d="M 82.7 105.3 A 16 16 0 0 0 107.3 105.3" pathLength="1" class="draw s1 arc"/>
<circle cx="95" cy="95" r="2.8" class="dot s1"/>
<text x="33" y="152.1" class="lbl s1" text-anchor="middle">A</text>
<text x="157" y="152.1" class="lbl s1" text-anchor="middle">B</text>
<text x="95" y="86" class="lbl s1" text-anchor="middle">O</text>
<path d="M 42.9 138.7 A 68 68 0 0 0 147.1 138.7" pathLength="1" class="draw s2 thick sB"/>
<text x="95" y="183" class="lbl s2" text-anchor="middle">P</text>
<text x="95" y="205" class="bn b s2" text-anchor="middle">শীর্ষ কেন্দ্রে</text>
<text x="95" y="225" class="bn small s2" text-anchor="middle">APB চাপ খণ্ডিত</text>
<circle cx="285" cy="95" r="68" pathLength="1" class="draw s3"/>
<line x1="273.2" y1="28" x2="232.9" y2="138.7" pathLength="1" class="draw s3"/>
<line x1="273.2" y1="28" x2="337.1" y2="138.7" pathLength="1" class="draw s3"/>
<path d="M 267.7 43.1 A 16 16 0 0 0 281.2 41.9" pathLength="1" class="draw s3 arc"/>
<circle cx="273.2" cy="28" r="2.8" class="dot s3"/>
<text x="223" y="152.1" class="lbl s3" text-anchor="middle">A</text>
<text x="347" y="152.1" class="lbl s3" text-anchor="middle">B</text>
<text x="270.9" y="20.2" class="lbl s3" text-anchor="middle">C</text>
<path d="M 232.9 138.7 A 68 68 0 0 0 337.1 138.7" pathLength="1" class="draw s4 thick sB"/>
<text x="285" y="183" class="lbl s4" text-anchor="middle">P</text>
<text x="285" y="205" class="bn b s4" text-anchor="middle">শীর্ষ বৃত্তের ওপর</text>
<text x="285" y="225" class="bn small s4" text-anchor="middle">APB চাপ খণ্ডিত</text>
<circle cx="475" cy="95" r="68" pathLength="1" class="draw s5"/>
<line x1="475" y1="95" x2="422.9" y2="138.7" pathLength="1" class="draw s5"/>
<line x1="475" y1="95" x2="527.1" y2="138.7" pathLength="1" class="draw s5"/>
<path d="M 462.7 105.3 A 16 16 0 0 0 487.3 105.3" pathLength="1" class="draw s5 arc"/>
<circle cx="475" cy="95" r="2.8" class="dot s5"/>
<text x="413" y="152.1" class="lbl s5" text-anchor="middle">A</text>
<text x="537" y="152.1" class="lbl s5" text-anchor="middle">B</text>
<text x="475" y="86" class="lbl s5" text-anchor="middle">O</text>
<path d="M 527.1 138.7 A 68 68 0 1 0 422.9 138.7" pathLength="1" class="draw s6 thick sA"/>
<circle cx="509" cy="36.1" r="2.8" class="dot s6"/>
<text x="515.5" y="29.9" class="lbl s6" text-anchor="middle">R</text>
<text x="475" y="205" class="bn b s6" text-anchor="middle">ARB চাপ খণ্ডিত নয়</text>
<text x="475" y="225" class="bn small s6" text-anchor="middle">R কোণের বাইরে</text>
</svg>
:::

### বৃত্তস্থ কোণ (Inscribed angle)

::: formula বৃত্তস্থ কোণ
দুটি জ্যা বৃত্তের ওপরের কোনো বিন্দুতে মিলিত হলে তাদের মধ্যবর্তী কোণকে **বৃত্তস্থ কোণ** বা **বৃত্তে অন্তর্লিখিত কোণ** বলে।

অর্থাৎ শীর্ষবিন্দু থাকবে বৃত্তের ওপরে, আর দুই বাহু হবে দুটি জ্যা বরাবর।
:::

একটি বৃত্তস্থ কোণের সঙ্গে দুটি চাপ জড়িয়ে থাকে। নিচের চিত্রে $\angle ACB$ দেখো:

::: fig চিত্র: $\angle ACB$ কোণটি $APB$ চাপের ওপর দণ্ডায়মান এবং $ACB$ চাপে অন্তর্লিখিত
<svg viewBox="0 0 350 250" width="310" class="anim">
<path d="M 237.4 181.6 A 88 88 0 1 0 102.6 181.6" pathLength="1" class="draw s3 thick sA"/>
<path d="M 102.6 181.6 A 88 88 0 0 0 237.4 181.6" pathLength="1" class="draw s2 thick sB"/>
<line x1="207.2" y1="45.2" x2="102.6" y2="181.6" pathLength="1" class="draw s1"/>
<line x1="207.2" y1="45.2" x2="237.4" y2="181.6" pathLength="1" class="draw s1"/>
<path d="M 192.6 64.3 A 24 24 0 0 0 212.4 68.7" pathLength="1" class="draw s1 arc"/>
<circle cx="102.6" cy="181.6" r="2.8" class="dot s1"/>
<circle cx="237.4" cy="181.6" r="2.8" class="dot s1"/>
<circle cx="207.2" cy="45.2" r="2.8" class="dot s1"/>
<text x="91.1" y="196.2" class="lbl s1" text-anchor="middle">A</text>
<text x="248.9" y="196.2" class="lbl s1" text-anchor="middle">B</text>
<text x="213.5" y="36.7" class="lbl s1" text-anchor="middle">C</text>
<circle cx="170" cy="213" r="2.8" class="dot s2"/>
<text x="170" y="233" class="lbl s2" text-anchor="middle">P</text>
<text x="8" y="65" class="bn tA s3" text-anchor="start">এই চাপে</text>
<text x="8" y="81" class="bn tA s3" text-anchor="start">অন্তর্লিখিত</text>
<text x="232" y="224" class="bn tB s2" text-anchor="start">এই চাপের ওপর</text>
<text x="232" y="240" class="bn tB s2" text-anchor="start">দণ্ডায়মান</text>
</svg>
:::

::: compare "দণ্ডায়মান" বনাম "অন্তর্লিখিত"
| প্রশ্ন | চাপের ওপর দণ্ডায়মান | চাপে অন্তর্লিখিত |
|---|---|---|
| কোন চাপ? | কোণ যে চাপ খণ্ডিত করে | খণ্ডিত চাপের অনুবন্ধী চাপ |
| শীর্ষবিন্দু | চাপটির বাইরে | চাপটির অন্তঃস্থ বিন্দু |
| চিত্রে $\angle ACB$ | $APB$ চাপের ওপর | $ACB$ চাপে |
:::

::: formula কথা দুটির সঠিক অর্থ (মন্তব্য)
- **কোনো চাপে অন্তর্লিখিত কোণ:** শীর্ষবিন্দু ওই চাপের একটি অন্তঃস্থ বিন্দু এবং দুই বাহু চাপটির দুই প্রান্তবিন্দু দিয়ে যায়।
- **কোনো চাপে দণ্ডায়মান বৃত্তস্থ কোণ:** ওই চাপের *অনুবন্ধী* চাপে অন্তর্লিখিত কোণ।
:::

::: tip মনে রাখার উপায়
কোণ যে চাপে **বসে** আছে (শীর্ষ যেখানে), তাতে সে অন্তর্লিখিত; যে চাপের দিকে **তাকিয়ে** আছে, তার ওপর সে দণ্ডায়মান।
:::

বৃত্তস্থ কোণ যে চাপ খণ্ডিত করে তা তিন রকমের হতে পারে। চিত্রে প্রতিটি ক্ষেত্রে কোণটি কেমন হয় তা-ও লেখা আছে; কেন এমন হয়, তা একটু পরেই উপপাদ্য দিয়ে প্রমাণ করব।

::: fig চিত্র: খণ্ডিত চাপ উপচাপ, অর্ধবৃত্ত বা অধিচাপ — তিন ক্ষেত্রে $\angle ACB$
<svg viewBox="0 0 570 225" width="540" class="anim">
<circle cx="95" cy="95" r="68" pathLength="1" class="draw s1"/>
<path d="M 42.9 138.7 A 68 68 0 0 0 147.1 138.7" pathLength="1" class="draw s2 thick sB"/>
<line x1="95" y1="27" x2="42.9" y2="138.7" pathLength="1" class="draw s1"/>
<line x1="95" y1="27" x2="147.1" y2="138.7" pathLength="1" class="draw s1"/>
<path d="M 88.2 41.5 A 16 16 0 0 0 101.8 41.5" pathLength="1" class="draw s1 arc"/>
<circle cx="95" cy="95" r="2.8" class="dot s1"/>
<text x="95" y="113" class="lbl s1" text-anchor="middle">O</text>
<text x="33" y="152.1" class="lbl s1" text-anchor="middle">A</text>
<text x="157" y="152.1" class="lbl s1" text-anchor="middle">B</text>
<text x="95" y="19" class="lbl s1" text-anchor="middle">C</text>
<text x="95" y="195" class="bn b s2" text-anchor="middle">উপচাপের ওপর</text>
<text x="95" y="215" class="bn tB s2" text-anchor="middle">সূক্ষ্মকোণ</text>
<circle cx="285" cy="95" r="68" pathLength="1" class="draw s3"/>
<path d="M 217 95 A 68 68 0 0 0 353 95" pathLength="1" class="draw s4 thick sB"/>
<line x1="313.7" y1="33.4" x2="217" y2="95" pathLength="1" class="draw s3"/>
<line x1="313.7" y1="33.4" x2="353" y2="95" pathLength="1" class="draw s3"/>
<path d="M 304.5 39.3 L 310.4 48.6 L 319.6 42.6" class="thin s3"/>
<line x1="217" y1="95" x2="353" y2="95" class="s3 dash thin"/>
<circle cx="285" cy="95" r="2.8" class="dot s3"/>
<text x="289" y="113" class="lbl s3" text-anchor="middle">O</text>
<text x="204" y="100" class="lbl s3" text-anchor="middle">A</text>
<text x="366" y="100" class="lbl s3" text-anchor="middle">B</text>
<text x="319.2" y="26.6" class="lbl s3" text-anchor="middle">C</text>
<text x="285" y="195" class="bn b s4" text-anchor="middle">অর্ধবৃত্তের ওপর</text>
<text x="285" y="215" class="bn tB s4" text-anchor="middle">সমকোণ</text>
<circle cx="475" cy="95" r="68" pathLength="1" class="draw s5"/>
<path d="M 419.3 56 A 68 68 0 1 0 530.7 56" pathLength="1" class="draw s6 thick sB"/>
<line x1="486.8" y1="28" x2="419.3" y2="56" pathLength="1" class="draw s5"/>
<line x1="486.8" y1="28" x2="530.7" y2="56" pathLength="1" class="draw s5"/>
<path d="M 472 34.2 A 16 16 0 0 0 500.3 36.6" pathLength="1" class="draw s5 arc"/>
<circle cx="475" cy="95" r="2.8" class="dot s5"/>
<text x="475" y="113" class="lbl s5" text-anchor="middle">O</text>
<text x="408.6" y="53.5" class="lbl s5" text-anchor="middle">A</text>
<text x="541.4" y="53.5" class="lbl s5" text-anchor="middle">B</text>
<text x="489.1" y="20.2" class="lbl s5" text-anchor="middle">C</text>
<text x="475" y="195" class="bn b s6" text-anchor="middle">অধিচাপের ওপর</text>
<text x="475" y="215" class="bn tB s6" text-anchor="middle">স্থূলকোণ</text>
</svg>
:::

::: example উদাহরণ (অতিরিক্ত) — কোন কোণ কোন চাপে
চিত্রে $A$, $B$, $C$, $D$ বৃত্তের ওপর পরপর চারটি বিন্দু। (ক) $\angle ABC$, (খ) $\angle BAD$, (গ) $\angle ACD$ কোন চাপের ওপর দণ্ডায়মান এবং কোন চাপে অন্তর্লিখিত?

::: fig চিত্র: বৃত্তের ওপর চারটি বিন্দু
<svg viewBox="0 0 320 260" width="250">
<circle cx="160" cy="130" r="95"/>
<line x1="87.2" y1="68.9" x2="82.2" y2="184.5"/>
<line x1="82.2" y1="184.5" x2="242.3" y2="177.5"/>
<line x1="242.3" y1="177.5" x2="221.1" y2="57.2"/>
<line x1="221.1" y1="57.2" x2="87.2" y2="68.9"/>
<line x1="87.2" y1="68.9" x2="242.3" y2="177.5"/>
<circle cx="87.2" cy="68.9" r="2.8" class="dot"/>
<circle cx="82.2" cy="184.5" r="2.8" class="dot"/>
<circle cx="242.3" cy="177.5" r="2.8" class="dot"/>
<circle cx="221.1" cy="57.2" r="2.8" class="dot"/>
<text x="75.7" y="64.3" class="lbl" text-anchor="middle">A</text>
<text x="69.9" y="198.1" class="lbl" text-anchor="middle">B</text>
<text x="255.3" y="190" class="lbl" text-anchor="middle">C</text>
<text x="230.7" y="50.7" class="lbl" text-anchor="middle">D</text>
</svg>
:::

::: sol
প্রথমে শীর্ষবিন্দু দেখো। শীর্ষ যে চাপে আছে তাতে কোণটি অন্তর্লিখিত, বিপরীত চাপটির ওপর দণ্ডায়মান।

| কোণ | শীর্ষ | প্রান্তবিন্দু | দণ্ডায়মান | অন্তর্লিখিত |
|---|---|---|---|---|
| (ক) $\angle ABC$ | $B$ | $A,\ C$ | $ADC$ চাপের ওপর | $ABC$ চাপে |
| (খ) $\angle BAD$ | $A$ | $B,\ D$ | $BCD$ চাপের ওপর | $BAD$ চাপে |
| (গ) $\angle ACD$ | $C$ | $A,\ D$ | $AD$ উপচাপের ওপর | $ACD$ চাপে |
:::
:::

### কেন্দ্রস্থ কোণ (Central angle)

::: concept পিৎজার টুকরো
গোল পিৎজা কেন্দ্র থেকে কাটলে প্রতিটি টুকরোর সরু মাথায় যে কোণ হয়, সেটি কেন্দ্রস্থ কোণ; আর টুকরোর বাইরের বাঁকা ধারটি সেই কোণের খণ্ডিত চাপ।
:::

::: formula কেন্দ্রস্থ কোণ
কোনো কোণের শীর্ষবিন্দু বৃত্তের কেন্দ্রে থাকলে তাকে ওই বৃত্তের **কেন্দ্রস্থ কোণ** বলে। কোণটি যে চাপ খণ্ডিত করে, সেই চাপের ওপর সে **দণ্ডায়মান**।

- প্রত্যেক কেন্দ্রস্থ কোণ ($180^\circ$ এর ছোট) একটি **উপচাপ** খণ্ডিত করে।
- উপচাপের ওপর দণ্ডায়মান কেন্দ্রস্থ কোণ মানে: শীর্ষ কেন্দ্রে, আর বাহু দুটি ওই উপচাপের দুই প্রান্তবিন্দু দিয়ে যায়।
- অর্ধবৃত্তের ক্ষেত্রে দুই বাহু একই সরলরেখায় পড়ে; তখন কেন্দ্রস্থ কোণ **সরলকোণ** ($180^\circ$) এবং বৃত্তস্থ কোণ **সমকোণ** ($90^\circ$)।
:::

::: fig চিত্র: বামে $\angle AOB$ উপচাপ $APB$ এর ওপর দণ্ডায়মান; ডানে অর্ধবৃত্তে $\angle BOC$ সরলকোণ ও $\angle BAC$ সমকোণ
<svg viewBox="0 0 500 235" width="470" class="anim">
<circle cx="120" cy="105" r="78" pathLength="1" class="draw s1"/>
<line x1="120" y1="105" x2="60.2" y2="155.1" pathLength="1" class="draw s2"/>
<line x1="120" y1="105" x2="179.8" y2="155.1" pathLength="1" class="draw s2"/>
<path d="M 106.2 116.6 A 18 18 0 0 0 133.8 116.6" pathLength="1" class="draw s2 arc"/>
<path d="M 60.2 155.1 A 78 78 0 0 0 179.8 155.1" pathLength="1" class="draw s3 thick sB"/>
<circle cx="120" cy="105" r="2.8" class="dot s1"/>
<text x="120" y="93" class="lbl s1" text-anchor="middle">O</text>
<text x="48.8" y="169.8" class="lbl s2" text-anchor="middle">A</text>
<text x="191.2" y="169.8" class="lbl s2" text-anchor="middle">B</text>
<text x="120" y="203" class="lbl s3" text-anchor="middle">P</text>
<text x="120" y="225" class="bn s3" text-anchor="middle">উপচাপের ওপর</text>
<circle cx="375" cy="105" r="78" pathLength="1" class="draw s4"/>
<line x1="297" y1="105" x2="453" y2="105" pathLength="1" class="draw s5"/>
<path d="M 359 105 A 16 16 0 0 0 391 105" pathLength="1" class="draw s5 arc"/>
<path d="M 297 105 A 78 78 0 0 0 453 105" pathLength="1" class="draw s6 thick sB"/>
<line x1="395.2" y1="29.7" x2="297" y2="105" pathLength="1" class="draw s6"/>
<line x1="395.2" y1="29.7" x2="453" y2="105" pathLength="1" class="draw s6"/>
<path d="M 386.5 36.4 L 393.2 45.1 L 401.9 38.4" class="thin s6"/>
<circle cx="375" cy="105" r="2.8" class="dot s4"/>
<text x="375" y="93" class="lbl s4" text-anchor="middle">O</text>
<text x="399.1" y="20.2" class="lbl s6" text-anchor="middle">A</text>
<text x="282" y="110" class="lbl s5" text-anchor="middle">B</text>
<text x="468" y="110" class="lbl s5" text-anchor="middle">C</text>
<text x="375" y="145" class="num s5" text-anchor="middle">180°</text>
<text x="375" y="225" class="bn s6" text-anchor="middle">অর্ধবৃত্তের ওপর</text>
</svg>
:::

::: compare বৃত্তস্থ কোণ বনাম কেন্দ্রস্থ কোণ
| বৈশিষ্ট্য | বৃত্তস্থ কোণ | কেন্দ্রস্থ কোণ |
|---|---|---|
| শীর্ষবিন্দু | বৃত্তের ওপর | বৃত্তের কেন্দ্রে |
| বাহু | দুটি জ্যা | দুটি ব্যাসার্ধ |
| খণ্ডিত চাপ | উপচাপ, অর্ধবৃত্ত বা অধিচাপ | উপচাপ |
| একই চাপে কয়টি | অসংখ্য | একটি |
:::

::: tip অধিচাপের কেন্দ্রস্থ কোণ
কেন্দ্রে $\angle AOB=100^\circ$ হলে $O$ বিন্দুর চারপাশের বাকি অংশ $360^\circ-100^\circ=260^\circ$। $180^\circ$ এর বড় কিন্তু $360^\circ$ এর ছোট এমন কোণকে **প্রবৃদ্ধ কোণ** বলে। অধিচাপের কথা এলে কেন্দ্রে এই প্রবৃদ্ধ কোণটিই ধরতে হয়।
:::
