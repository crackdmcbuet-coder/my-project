## ৯.১ সমকোণী ত্রিভুজ

::: easy এই অধ্যায়ে কী শিখবে
একটি সমকোণী ত্রিভুজের **যেকোনো দুই বাহু জানা থাকলে তৃতীয় বাহুটি স্কেল দিয়ে না মেপেই হিসাব করে বের করা যায়।** যে নিয়মে এটা করা যায় তার নাম **পিথাগোরাসের উপপাদ্য**।

পিথাগোরাস ছিলেন খ্রিষ্টপূর্ব ষষ্ঠ শতাব্দীর একজন গ্রিক দার্শনিক। তাঁর জন্মের অনেক আগে মিশর ও ব্যাবিলনের মানুষও জমি মাপা আর দালান বানানোর কাজে এই নিয়ম ব্যবহার করত। তবে নিয়মটি পিথাগোরাসের নামেই পরিচিত।

এই অধ্যায়ে তিনটি কাজ শিখবে:

- পিথাগোরাসের উপপাদ্য কী বলে এবং কেন তা সত্য (প্রমাণ),
- তিন বাহুর দৈর্ঘ্য দেখে ত্রিভুজটি সমকোণী কি না তা বলা (বিপরীত উপপাদ্য),
- উপপাদ্যটি দিয়ে অজানা দৈর্ঘ্য বের করা ও জ্যামিতির প্রমাণ করা।
:::

### সমকোণী ত্রিভুজ ও তার তিন বাহুর নাম

::: def সমকোণী ত্রিভুজ
যে ত্রিভুজের একটি কোণ সমকোণ (অর্থাৎ $৯০^{\circ}$), তাকে **সমকোণী ত্রিভুজ** বলে।

- **অতিভুজ:** সমকোণের ঠিক বিপরীত দিকের বাহু।
- **ভূমি** ও **উন্নতি** (লম্ব): যে দুইটি বাহু মিলে সমকোণ তৈরি করেছে।
:::

<svg viewBox="0 0 250 200" width="250" data-caption="চিত্র: ABC সমকোণী ত্রিভুজ, ∠ACB সমকোণ">
<polygon points="60,160 162,160 60,24" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="60,151 69,151 69,160" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="51" y="19.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="51" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="171" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="111" y="177.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="47" y="96.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="121.4" y="88.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="111" y="191.8" font-size="11" text-anchor="middle" fill="#64748b">(ভূমি)</text>
<text x="22" y="95.8" font-size="11" text-anchor="middle" fill="#64748b">(উন্নতি)</text>
<text x="153" y="87.8" font-size="11" text-anchor="middle" fill="#64748b">(অতিভুজ)</text>
</svg>

চিত্রে $ABC$ একটি সমকোণী ত্রিভুজ, যার $\angle ACB$ কোণটি সমকোণ (কোনায় ছোট বর্গ-চিহ্নটি সমকোণ বোঝায়)। সমকোণটি $C$ বিন্দুতে, তাই তার বিপরীত বাহু $AB$ হলো **অতিভুজ**। বাকি দুই বাহু $BC$ ও $AC$ হলো ভূমি ও উন্নতি।

লেখার সুবিধার জন্য বাহুগুলোর দৈর্ঘ্যকে ছোট হাতের অক্ষর দিয়ে লেখা হয়। নিয়মটা সহজ: **যে শীর্ষের বিপরীতে বাহু, সেই শীর্ষের ছোট হাতের অক্ষর।**

| বাহু | কোন শীর্ষের বিপরীতে | দৈর্ঘ্যের নাম |
|---|---|---|
| $BC$ | $A$ | $a$ |
| $CA$ | $B$ | $b$ |
| $AB$ (অতিভুজ) | $C$ | $c$ |

::: tip অতিভুজ চেনার দুইটি উপায়
১. আগে সমকোণটি খুঁজে বের করো। তার ঠিক উল্টো দিকের বাহুটিই অতিভুজ। অতিভুজ কখনো সমকোণকে ছোঁয় না।

২. অতিভুজ সব সময় ত্রিভুজের **সবচেয়ে বড় বাহু**। কারণ ত্রিভুজের তিন কোণের সমষ্টি $১৮০^{\circ}$; একটি কোণ $৯০^{\circ}$ হলে বাকি দুইটির যোগফল $৯০^{\circ}$, অর্থাৎ প্রতিটি $৯০^{\circ}$-এর ছোট। তাই সমকোণই বৃহত্তম কোণ, আর বৃহত্তম কোণের বিপরীত বাহু বৃহত্তম।
:::

::: warn নিচের বাহু মানেই ভূমি নয়
ত্রিভুজটি ঘুরিয়ে আঁকা থাকলে অতিভুজ নিচে শুয়ে থাকতে পারে। তাই "নিচেরটা ভূমি, খাড়াটা উন্নতি, হেলানোটা অতিভুজ" — এভাবে মুখস্থ কোরো না। সব সময় **সমকোণ কোথায়** সেটা আগে দেখো।
:::

### হাতে-কলমে যাচাই

::: work কাজ ১ (পৃষ্ঠা ১৪১)
একটি সমকোণ আঁকো এবং এর বাহু দুইটির উপর যথাক্রমে ৩ সেমি ও ৪ সেমি দূরত্বে দুইটি বিন্দু চিহ্নিত করো। বিন্দু দুইটি যোগ করে একটি সমকোণী ত্রিভুজ আঁকো। ত্রিভুজটির অতিভুজের দৈর্ঘ্য পরিমাপ করো। দৈর্ঘ্য ৫ সেমি হয়েছে কি?

::: sol
**যেভাবে করবে:**

১. খাতায় একটি রেখাংশ $CX$ আঁকো। চাঁদা বা সেট-স্কয়ার দিয়ে $C$ বিন্দুতে $CX$-এর ওপর একটি লম্ব $CY$ আঁকো। তাহলে $\angle XCY = ৯০^{\circ}$।

২. $CX$ থেকে $CB = ৩$ সেমি এবং $CY$ থেকে $CA = ৪$ সেমি কেটে নাও।

৩. $A$ ও $B$ যোগ করো। $ABC$ একটি সমকোণী ত্রিভুজ হলো, যার অতিভুজ $AB$।

৪. স্কেল দিয়ে $AB$ মাপো।

**যা পাবে:** $AB = ৫$ সেমি (যত্ন করে আঁকলে ঠিক ৫ সেমি-ই আসবে)।

**লক্ষ করো:**

$$৩^{২} + ৪^{২} = ৯ + ১৬ = ২৫ = ৫^{২}$$

অর্থাৎ ছোট দুই বাহুর দৈর্ঘ্যের বর্গের যোগফল অতিভুজের দৈর্ঘ্যের বর্গের সমান।

**উত্তর:** হ্যাঁ, অতিভুজের দৈর্ঘ্য ৫ সেমি হয়েছে।
:::
:::

### "বাহুর ওপর অঙ্কিত বর্গক্ষেত্র" মানে কী

উপপাদ্যে বারবার "বাহুর ওপর অঙ্কিত বর্গক্ষেত্র" কথাটি আসবে। এর মানে হলো ওই বাহুটিকে একটি বাহু ধরে আঁকা বর্গক্ষেত্র। বাহুর দৈর্ঘ্য $a$ হলে সেই বর্গক্ষেত্রের ক্ষেত্রফল $a \times a = a^{২}$। তাই "$AB$ বাহুর ওপর অঙ্কিত বর্গক্ষেত্র" আর "$AB^{২}$" একই কথা।

নিচের চিত্রে ৩, ৪ ও ৫ একক বাহুর সমকোণী ত্রিভুজের তিন বাহুর ওপর তিনটি বর্গক্ষেত্র আঁকা হয়েছে এবং প্রতিটিকে ১ একক মাপের ছোট ঘরে ভাগ করা হয়েছে।

<svg viewBox="0 0 272 286" width="272" data-caption="চিত্র: ৩, ৪, ৫ বাহুর সমকোণী ত্রিভুজের তিন বাহুর ওপর বর্গ — ৯ ঘর + ১৬ ঘর = ২৫ ঘর">
<polygon points="86,176 174,176 174,264 86,264" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="86,176 86,110 20,110 20,176" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="86,110 174,176 240,88 152,22" fill="#fee2e2" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="108" y1="176" x2="108" y2="264" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="86" y1="198" x2="174" y2="198" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="130" y1="176" x2="130" y2="264" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="86" y1="220" x2="174" y2="220" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="152" y1="176" x2="152" y2="264" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="86" y1="242" x2="174" y2="242" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="64" y1="176" x2="64" y2="110" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="20" y1="154" x2="86" y2="154" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="42" y1="176" x2="42" y2="110" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="20" y1="132" x2="86" y2="132" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="103.6" y1="123.2" x2="169.6" y2="35.2" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="99.2" y1="92.4" x2="187.2" y2="158.4" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="121.2" y1="136.4" x2="187.2" y2="48.4" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="112.4" y1="74.8" x2="200.4" y2="140.8" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="138.8" y1="149.6" x2="204.8" y2="61.6" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="125.6" y1="57.2" x2="213.6" y2="123.2" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="156.4" y1="162.8" x2="222.4" y2="74.8" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<line x1="138.8" y1="39.6" x2="226.8" y2="105.6" stroke="#64748b" stroke-width="0.6" stroke-linecap="round"/>
<polygon points="86,176 174,176 86,110" fill="#ffffff" stroke="#1e293b" stroke-width="1.8" stroke-linejoin="round"/>
<polyline points="86,169 93,169 93,176" fill="none" stroke="#1e293b" stroke-width="1"/>
<rect x="98" y="210" width="64" height="20" rx="3" fill="#ffffff" opacity="0.92"/>
<text x="130" y="224.2" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="bold">৪×৪ = ১৬</text>
<rect x="25" y="133" width="56" height="20" rx="3" fill="#ffffff" opacity="0.92"/>
<text x="53" y="147.2" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="bold">৩×৩ = ৯</text>
<rect x="131" y="89" width="64" height="20" rx="3" fill="#ffffff" opacity="0.92"/>
<text x="163" y="103.2" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="bold">৫×৫ = ২৫</text>
</svg>

ঘরগুলো গুনে দেখো: ছোট দুই বর্গে আছে $৯ + ১৬ = ২৫$টি ঘর, আর অতিভুজের ওপরের বর্গেও ঠিক $২৫$টি ঘর। ছোট দুইটি বর্গের জায়গা মিলে বড় বর্গটির জায়গার সমান।

এটা শুধু ৩, ৪, ৫-এর বেলায় নয় — **যেকোনো** সমকোণী ত্রিভুজের বেলায় সত্য। $a$, $b$, $c$ বাহুর সমকোণী ত্রিভুজে ($c$ অতিভুজ) সব সময় $c^{২} = a^{২} + b^{২}$ হয়। এটাই পিথাগোরাসের উপপাদ্যের মূল কথা।

## ৯.২ পিথাগোরাসের উপপাদ্য

::: theorem পিথাগোরাসের উপপাদ্য
একটি সমকোণী ত্রিভুজের অতিভুজের ওপর অঙ্কিত বর্গক্ষেত্র অপর দুই বাহুর ওপর অঙ্কিত বর্গক্ষেত্রদ্বয়ের সমষ্টির সমান।
:::

::: formula পিথাগোরাসের সূত্র
অতিভুজ $c$ এবং অপর দুই বাহু $a$ ও $b$ হলে,

$$\text{অতিভুজ}^{২} = \text{ভূমি}^{২} + \text{উন্নতি}^{২} \qquad \text{অর্থাৎ} \qquad c^{২} = a^{২} + b^{২}$$
:::

একই সূত্রকে তিনভাবে সাজিয়ে তিন রকম প্রশ্নের উত্তর পাওয়া যায়:

| কী জানা আছে | কী বের করবে | সূত্র |
|---|---|---|
| সমকোণ-সংলগ্ন দুই বাহু $a$, $b$ | অতিভুজ $c$ | $c = \sqrt{a^{২} + b^{২}}$ |
| অতিভুজ $c$ ও এক বাহু $b$ | অপর বাহু $a$ | $a = \sqrt{c^{২} - b^{২}}$ |
| অতিভুজ $c$ ও এক বাহু $a$ | অপর বাহু $b$ | $b = \sqrt{c^{২} - a^{২}}$ |

::: tip কখন যোগ, কখন বিয়োগ
অতিভুজ সবচেয়ে বড় বাহু। তাই **অতিভুজ বের করতে বর্গ দুইটি যোগ** করো, আর **ছোট কোনো বাহু বের করতে অতিভুজের বর্গ থেকে বিয়োগ** করো। শেষে বর্গমূল নিতে ভুলো না।
:::

উপপাদ্যটি নানাভাবে প্রমাণ করা যায়। পাঠ্যবইয়ে তিনটি প্রমাণ দেওয়া আছে, সঙ্গে একটি "কাজ"-এ আরও একটি প্রমাণ করতে বলা হয়েছে। নিচে চারটিই ধাপে ধাপে দেখানো হলো।

### প্রমাণ ১: দুইটি সমকোণী ত্রিভুজের সাহায্যে

**বিশেষ নির্বচন:** মনে করি, $ABC$ সমকোণী ত্রিভুজের $\angle B = ৯০^{\circ}$, অতিভুজ $AC = b$, $AB = c$ ও $BC = a$।
প্রমাণ করতে হবে যে, $AC^{২} = AB^{২} + BC^{২}$, অর্থাৎ $b^{২} = c^{২} + a^{২}$।

<svg viewBox="0 0 330 205" width="330" data-caption="চিত্র: দুইটি সমকোণী ত্রিভুজ জুড়ে তৈরি ABDE ট্রাপিজিয়াম">
<polygon points="32,26 32,178 146,178" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="146,178 298,178 298,64" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="32,26 146,178 298,64" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="32,169 41,169 41,178" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="289,178 289,169 298,169" fill="none" stroke="#1e293b" stroke-width="1"/>
<path d="M156.4,170.2 A13,13 0 0 0 138.2,167.6" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="23" y="21.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="23" y="191.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="146" y="196.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="307" y="191.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="307" y="59.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<text x="19" y="106.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="89" y="195.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="222" y="195.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="311" y="125.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="97.8" y="100" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="215.4" y="116.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
</svg>

**অঙ্কন:** $BC$-কে $D$ পর্যন্ত বর্ধিত করি, যেন $CD = AB = c$ হয়। $D$ বিন্দুতে বর্ধিত $BC$-এর ওপর $DE$ লম্ব আঁকি, যেন $DE = BC = a$ হয়। $C, E$ ও $A, E$ যোগ করি।

**প্রমাণ:**

<table style="break-inside:auto;width:calc(100% - 2px)"><thead><tr><th style="width:57%">ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) $\triangle ABC$ ও $\triangle CDE$-এ $AB = CD = c$, $BC = DE = a$ এবং অন্তর্ভুক্ত $\angle ABC =$ অন্তর্ভুক্ত $\angle CDE$</td><td style="text-align:left">[অঙ্কন অনুসারে; কোণ দুইটির প্রত্যেকে সমকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">সুতরাং $\triangle ABC \cong \triangle CDE$</td><td style="text-align:left">[বাহু-কোণ-বাহু উপপাদ্য]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore AC = CE = b$ এবং $\angle BAC = \angle ECD$</td><td style="text-align:left">[সর্বসম ত্রিভুজের অনুরূপ বাহু ও অনুরূপ কোণ সমান]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) $AB \perp BD$ এবং $ED \perp BD$, তাই $AB \parallel ED$। সুতরাং $ABDE$ একটি ট্রাপিজিয়াম।</td><td style="text-align:left">[একই সরলরেখার ওপর দুইটি লম্ব পরস্পর সমান্তরাল]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) $\angle ACB + \angle BAC =$ এক সমকোণ</td><td style="text-align:left">[$\triangle ABC$-এ $\angle B = ৯০^{\circ}$, তাই অপর দুই কোণের সমষ্টি $৯০^{\circ}$]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \angle ACB + \angle ECD =$ এক সমকোণ</td><td style="text-align:left">[$\because \angle BAC = \angle ECD$]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">আবার, $\angle ACB + \angle ACE + \angle ECD =$ দুই সমকোণ</td><td style="text-align:left">[$BCD$ একটি সরলরেখা; $C$ বিন্দুতে সরলকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \angle ACE =$ এক সমকোণ, অর্থাৎ $\triangle ACE$ সমকোণী ত্রিভুজ</td><td style="text-align:left">[দুই সমকোণ থেকে এক সমকোণ বাদ দিয়ে]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৪) $ABDE$ ট্রাপিজিয়ামক্ষেত্রের ক্ষেত্রফল $=$ $\triangle$ক্ষেত্র $ABC$ $+$ $\triangle$ক্ষেত্র $CDE$ $+$ $\triangle$ক্ষেত্র $ACE$</td><td style="text-align:left">[পুরো ক্ষেত্র তার তিনটি অংশের যোগফল]</td></tr>
</tbody></table>

এখন (৪) নম্বর ধাপে ক্ষেত্রফলগুলোর মান বসাই। ট্রাপিজিয়ামের সমান্তরাল বাহু $AB = c$ ও $DE = a$, এবং তাদের মধ্যবর্তী দূরত্ব $BD = BC + CD = a + c$। আর $\triangle ACE$-এর সমকোণ-সংলগ্ন দুই বাহুই $b$।

$$\begin{aligned}
\dfrac{১}{২} \times BD \times (AB + DE) &= \dfrac{১}{২}ac + \dfrac{১}{২}ac + \dfrac{১}{২}b^{২} \\
\text{বা, } \dfrac{১}{২}(a + c)(c + a) &= \dfrac{১}{২}\left(২ac + b^{২}\right) \\
\text{বা, } (a + c)^{২} &= ২ac + b^{২} \qquad [\text{উভয় পক্ষকে ২ দ্বারা গুণ করে}] \\
\text{বা, } a^{২} + ২ac + c^{২} &= ২ac + b^{২} \\
\therefore\ b^{২} &= c^{২} + a^{২} \qquad \text{(প্রমাণিত)}
\end{aligned}$$

::: formula প্রমাণে ব্যবহৃত দুইটি ক্ষেত্রফলের সূত্র
$$\text{ট্রাপিজিয়ামক্ষেত্রের ক্ষেত্রফল} = \dfrac{১}{২} \times \text{সমান্তরাল বাহুদ্বয়ের যোগফল} \times \text{তাদের মধ্যবর্তী দূরত্ব}$$

$$\text{সমকোণী ত্রিভুজক্ষেত্রের ক্ষেত্রফল} = \dfrac{১}{২} \times \text{সমকোণ-সংলগ্ন দুই বাহুর গুণফল}$$
:::

::: easy প্রমাণ ১ আসলে কী বলছে
বুদ্ধিটা হলো: **একই জায়গার ক্ষেত্রফল দুইভাবে হিসাব করা।**

- প্রদত্ত ত্রিভুজের হুবহু আরেকটি নকল ($\triangle CDE$) পাশে এমনভাবে বসানো হলো যে একটি ট্রাপিজিয়াম তৈরি হয়।
- **প্রথম হিসাব:** ট্রাপিজিয়ামের সূত্র দিয়ে পুরো ক্ষেত্রফল $= \dfrac{১}{২}(a + c)^{২}$।
- **দ্বিতীয় হিসাব:** তিনটি ত্রিভুজের ক্ষেত্রফল আলাদা করে যোগ $= \dfrac{১}{২}ac + \dfrac{১}{২}ac + \dfrac{১}{২}b^{২}$।
- জায়গা তো একটাই, তাই দুই হিসাব সমান। সমান লিখে সরল করলে $২ac$ দুই পাশ থেকে কেটে যায়, থাকে $b^{২} = c^{২} + a^{২}$।

মাঝের $\triangle ACE$ যে সমকোণী, সেটা দেখানো জরুরি — নইলে তার ক্ষেত্রফল $\dfrac{১}{২}b^{২}$ লেখা যেত না। সেজন্যই (৩) নম্বর ধাপ।
:::
