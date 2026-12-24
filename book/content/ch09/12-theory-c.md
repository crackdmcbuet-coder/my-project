## ৯.৩ পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য

::: easy "বিপরীত উপপাদ্য" মানে কী
কোনো উপপাদ্যের শর্ত আর সিদ্ধান্ত জায়গা বদল করলে তার বিপরীত উপপাদ্য পাওয়া যায়।

- **পিথাগোরাসের উপপাদ্য:** ত্রিভুজটি সমকোণী **হলে** $c^{২} = a^{২} + b^{২}$ হয়।
- **বিপরীত উপপাদ্য:** $c^{২} = a^{২} + b^{২}$ **হলে** ত্রিভুজটি সমকোণী হয়।

উল্টো কথা সব সময় আপনা-আপনি সত্য হয় না। যেমন "বৃষ্টি হলে মাঠ ভেজে" সত্য, কিন্তু "মাঠ ভেজা মানেই বৃষ্টি হয়েছে" সব সময় সত্য নয় (কেউ পানি ঢালতেও পারে)। তাই বিপরীত উপপাদ্যকে আলাদা করে প্রমাণ করতে হয়। সুখের কথা, পিথাগোরাসের বেলায় উল্টো কথাটিও সত্য।

**কাজে লাগে কোথায়?** তিন বাহুর মাপ জানা থাকলে চাঁদা দিয়ে কোণ না মেপেই বলে দেওয়া যায় ত্রিভুজটি সমকোণী কি না।
:::

::: theorem পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য
যদি কোনো ত্রিভুজের একটি বাহুর ওপর অঙ্কিত বর্গক্ষেত্র অপর দুই বাহুর ওপর অঙ্কিত বর্গক্ষেত্রদ্বয়ের সমষ্টির সমান হয়, তবে শেষোক্ত বাহুদ্বয়ের অন্তর্ভুক্ত কোণটি সমকোণ হবে।
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এর $AB^{২} = AC^{২} + BC^{২}$।
প্রমাণ করতে হবে যে, $\angle C =$ এক সমকোণ।

<svg viewBox="0 0 380 190" width="380" data-caption="চিত্র: বামে প্রদত্ত △ABC; ডানে তুলনার জন্য আঁকা সমকোণী △DEF">
<polygon points="36,160 156,160 36,24" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="224,160 344,160 224,24" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="233,160 233,151 224,151" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="27" y="19.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="27" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="165" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="215" y="19.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="215" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">F</text>
<text x="353" y="173.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<line x1="96" y1="155" x2="96" y2="165" stroke="#1e293b" stroke-width="1.1"/>
<line x1="284" y1="155" x2="284" y2="165" stroke="#1e293b" stroke-width="1.1"/>
<line x1="41" y1="90" x2="31" y2="90" stroke="#1e293b" stroke-width="1.1"/>
<line x1="41" y1="94" x2="31" y2="94" stroke="#1e293b" stroke-width="1.1"/>
<line x1="229" y1="90" x2="219" y2="90" stroke="#1e293b" stroke-width="1.1"/>
<line x1="229" y1="94" x2="219" y2="94" stroke="#1e293b" stroke-width="1.1"/>
<text x="52" y="152.6" font-size="13" text-anchor="middle" fill="#b91c1c" font-weight="bold">?</text>
</svg>

**অঙ্কন:** এমন একটি ত্রিভুজ $DEF$ আঁকি, যেন $\angle F$ এক সমকোণ, $EF = BC$ এবং $DF = AC$ হয়।

**প্রমাণ:**

<table style="break-inside:auto;width:calc(100% - 2px)"><thead><tr><th style="width:57%">ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) $DE^{২} = EF^{২} + DF^{২}$</td><td style="text-align:left">[কারণ $\triangle DEF$-এ $\angle F$ এক সমকোণ; পিথাগোরাসের উপপাদ্য]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$= BC^{২} + AC^{২}$</td><td style="text-align:left">[$EF = BC$ ও $DF = AC$, অঙ্কন অনুসারে]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$= AB^{২}$</td><td style="text-align:left">[কল্পনা, অর্থাৎ প্রশ্নে দেওয়া শর্ত]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore DE = AB$</td><td style="text-align:left">[দৈর্ঘ্য ধনাত্মক, তাই বর্গ সমান হলে দৈর্ঘ্যও সমান]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) এখন $\triangle ABC$ ও $\triangle DEF$-এ $BC = EF$, $AC = DF$ এবং $AB = DE$</td><td style="text-align:left">[অঙ্কন ও ধাপ (১)]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \triangle ABC \cong \triangle DEF$</td><td style="text-align:left">[বাহু-বাহু-বাহু সর্বসমতা]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \angle C = \angle F$</td><td style="text-align:left">[সর্বসম ত্রিভুজের অনুরূপ কোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \angle C =$ এক সমকোণ। (প্রমাণিত)</td><td style="text-align:left">[$\because \angle F$ এক সমকোণ]</td></tr>
</tbody></table>

::: easy প্রমাণটি আসলে কী বলছে
$\triangle ABC$-এর $C$ কোণটি সমকোণ কি না আমরা জানি না (চিত্রে তাই "?" চিহ্ন)। তাই পাশে ইচ্ছা করে একটি **নিশ্চিত সমকোণী** ত্রিভুজ $DEF$ বানানো হলো, যার সমকোণ-সংলগ্ন দুই বাহু $\triangle ABC$-এর দুই ছোট বাহুর সমান।

- $\triangle DEF$ সমকোণী, তাই পিথাগোরাসের উপপাদ্য খাটে: $DE^{২} = BC^{২} + AC^{২}$।
- প্রশ্নে বলা আছে $AB^{২}$-ও ঠিক এই একই যোগফলের সমান। তাই $DE = AB$।
- এখন দুই ত্রিভুজের তিন বাহুই সমান সমান, কাজেই ত্রিভুজ দুইটি হুবহু এক (সর্বসম)। তাহলে $\angle C$-ও $\angle F$-এর মতো সমকোণ।
:::

### তিন বাহু দেখে সমকোণী ত্রিভুজ চেনা

::: rule তিন বাহু দেওয়া থাকলে যাচাইয়ের ধাপ
১. তিন বাহুর মধ্যে **সবচেয়ে বড়** বাহুটি বেছে নাও (সমকোণী হলে এটিই অতিভুজ হবে)।

২. বড় বাহুটির বর্গ বের করো।

৩. বাকি দুই বাহুর বর্গ বের করে যোগ করো।

৪. দুই ফল **সমান হলে** ত্রিভুজটি সমকোণী, এবং সমকোণটি থাকবে বড় বাহুর বিপরীতে (ছোট দুই বাহুর মাঝখানে)। **সমান না হলে** ত্রিভুজটি সমকোণী নয়।
:::

::: example বাড়তি উদাহরণ ১
নিচের কোন ত্রিভুজটি সমকোণী? (ক) বাহু ৭ সেমি, ২৪ সেমি, ২৫ সেমি (খ) বাহু ৬ সেমি, ৭ সেমি, ৯ সেমি

::: sol
**(ক)** সবচেয়ে বড় বাহু ২৫ সেমি।

$$২৫^{২} = ৬২৫ \qquad \text{এবং} \qquad ৭^{২} + ২৪^{২} = ৪৯ + ৫৭৬ = ৬২৫$$

দুই ফল সমান, তাই ত্রিভুজটি **সমকোণী**। সমকোণটি ২৫ সেমি বাহুর বিপরীতে।

**(খ)** সবচেয়ে বড় বাহু ৯ সেমি।

$$৯^{২} = ৮১ \qquad \text{এবং} \qquad ৬^{২} + ৭^{২} = ৩৬ + ৪৯ = ৮৫$$

$৮১ \neq ৮৫$, তাই ত্রিভুজটি **সমকোণী নয়**।

**উত্তর:** (ক) সমকোণী, (খ) সমকোণী নয়।
:::
:::

::: warn সব সময় বড় বাহুটিকে একা রাখো
৫, ১৩, ১২ বাহু দেখে কেউ কেউ লেখে "$৫^{২} + ১৩^{২} = ১৯৪ \neq ১২^{২}$, তাই সমকোণী নয়" — এটা ভুল পরীক্ষা। সবচেয়ে বড় বাহু ১৩-কে একা রাখতে হবে: $৫^{২} + ১২^{২} = ২৫ + ১৪৪ = ১৬৯ = ১৩^{২}$। ত্রিভুজটি সমকোণী।
:::

## বাড়তি পাঠ: পিথাগোরাসীয় ত্রয়ী ও বাস্তব সমস্যায় ব্যবহার

এই অংশটি পাঠ্যবইয়ের মূল পাঠে নেই। অনুশীলনী ও পরীক্ষার প্রশ্ন সহজে সমাধান করতে কাজে লাগবে বলে বাড়তি হিসেবে দেওয়া হলো।

### পিথাগোরাসীয় ত্রয়ী

::: def পিথাগোরাসীয় ত্রয়ী
তিনটি স্বাভাবিক সংখ্যা $a$, $b$, $c$ যদি $a^{২} + b^{২} = c^{২}$ শর্ত মানে, তবে $(a, b, c)$-কে পিথাগোরাসীয় ত্রয়ী বলে। এ রকম তিনটি সংখ্যাকে বাহুর দৈর্ঘ্য ধরে ত্রিভুজ আঁকলে তা সব সময় সমকোণী হয়।
:::

বহুল ব্যবহৃত কয়েকটি ত্রয়ী (শেষের সংখ্যাটি অতিভুজ):

| ত্রয়ী | যাচাই | ত্রয়ী | যাচাই |
|---|---|---|---|
| $(৩, ৪, ৫)$ | $৯ + ১৬ = ২৫$ | $(৭, ২৪, ২৫)$ | $৪৯ + ৫৭৬ = ৬২৫$ |
| $(৫, ১২, ১৩)$ | $২৫ + ১৪৪ = ১৬৯$ | $(২০, ২১, ২৯)$ | $৪০০ + ৪৪১ = ৮৪১$ |
| $(৮, ১৫, ১৭)$ | $৬৪ + ২২৫ = ২৮৯$ | $(৯, ৪০, ৪১)$ | $৮১ + ১৬০০ = ১৬৮১$ |

::: tip ত্রয়ীর গুণিতকও ত্রয়ী
কোনো ত্রয়ীর তিনটি সংখ্যাকেই একই সংখ্যা দিয়ে গুণ করলে আবার একটি ত্রয়ী পাওয়া যায়। যেমন $(৩, ৪, ৫)$ থেকে:

$$(৬, ৮, ১০), \quad (৯, ১২, ১৫), \quad (১২, ১৬, ২০), \quad (১৫, ২০, ২৫), \quad (৩০, ৪০, ৫০)$$

আর $(৫, ১২, ১৩)$ থেকে $(১০, ২৪, ২৬)$।

**লাভ কী?** ত্রয়ীগুলো চেনা থাকলে অনেক হিসাব মুখে মুখে হয়ে যায়। যেমন সমকোণ-সংলগ্ন বাহু ৩০ ও ৪০ দেখলেই বলা যায় অতিভুজ ৫০; অতিভুজ ১৩ ও এক বাহু ৫ দেখলেই বলা যায় অপর বাহু ১২।
:::

### বাস্তব সমস্যায় পিথাগোরাসের উপপাদ্য

পাঠ্যবইয়ের এই অধ্যায়ে আলাদা করে সমাধান-করা কোনো উদাহরণ নেই। তাই অনুশীলনীতে যাওয়ার আগে নিচের বাড়তি উদাহরণগুলো দেখে নাও।

::: rule সমস্যা সমাধানের ধাপ
১. প্রশ্ন পড়ে একটি ছবি আঁকো এবং জানা মাপগুলো বসাও।

২. ছবিতে **সমকোণটি কোথায়** তা খুঁজে বের করো (দেয়াল ও মাটি, খুঁটি ও মাটি, আয়তের দুই সন্নিহিত বাহু — এরা পরস্পর লম্ব)। সমকোণের বিপরীত বাহুই অতিভুজ।

৩. $\text{অতিভুজ}^{২} = \text{ভূমি}^{২} + \text{উন্নতি}^{২}$ সূত্রে মান বসাও।

৪. অজানা বাহুর বর্গ বের করে বর্গমূল নাও।

৫. উত্তরের সাথে একক লেখো।
:::

::: example বাড়তি উদাহরণ ২ (মই)
১৩ মিটার লম্বা একটি মই একটি খাড়া দেয়ালে হেলান দিয়ে রাখা আছে। মইয়ের গোড়া দেয়াল থেকে ৫ মিটার দূরে। মইয়ের মাথা মাটি থেকে কত উঁচুতে দেয়াল স্পর্শ করেছে?

<svg viewBox="0 0 260 232" width="213" data-caption="চিত্র: দেয়ালে হেলান দেওয়া মই">
<rect x="54.4" y="28.5" width="15.6" height="175.5" fill="#e2e8f0" stroke="#1e293b" stroke-width="1"/>
<line x1="24.5" y1="204" x2="200" y2="204" stroke="#1e293b" stroke-width="1.5" stroke-linecap="round"/>
<polygon points="70,204 135,204 70,48" fill="#fef3c7" stroke="#1e293b" stroke-width="1" stroke-linejoin="round"/>
<line x1="135" y1="204" x2="70" y2="48" stroke="#b45309" stroke-width="3" stroke-linecap="round"/>
<polyline points="78,204 78,196 70,196" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="102.5" y="221.2" font-size="12" text-anchor="middle" fill="#1e293b">৫ মিটার</text>
<text x="148.7" y="111" font-size="12" text-anchor="middle" fill="#1e293b">১৩ মিটার (মই)</text>
<text x="30" y="130.2" font-size="12" text-anchor="middle" fill="#1e293b" font-style="italic">h = ?</text>
<text x="62.2" y="22.4" font-size="11" text-anchor="middle" fill="#64748b">দেয়াল</text>
</svg>

::: sol
দেয়াল মাটির ওপর খাড়া, তাই দেয়াল ও মাটির মাঝের কোণ সমকোণ। মই হলো অতিভুজ। মনে করি, নির্ণেয় উচ্চতা $h$ মিটার।

পিথাগোরাসের উপপাদ্য অনুসারে,

$$\begin{aligned}
h^{২} + ৫^{২} &= ১৩^{২} \\
\text{বা, } h^{২} &= ১৬৯ - ২৫ = ১৪৪ \\
\therefore\ h &= \sqrt{১৪৪} = ১২
\end{aligned}$$

**উত্তর:** ১২ মিটার।
:::
:::

::: example বাড়তি উদাহরণ ৩ (মাঠের কর্ণ)
একটি আয়তাকার মাঠের দৈর্ঘ্য ৪০ মিটার ও প্রস্থ ৩০ মিটার। মাঠের এক কোনা থেকে কোনাকুনি বিপরীত কোনায় যেতে কত মিটার হাঁটতে হবে? কিনারা ঘুরে না গিয়ে কোনাকুনি গেলে কত মিটার পথ বাঁচে?

<svg viewBox="0 0 325 205" width="242" data-caption="চিত্র: আয়তাকার মাঠ ABCD ও তার কর্ণ AC">
<polygon points="45,180 253,180 253,24 45,24" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="45" y1="180" x2="253" y2="24" stroke="#1e293b" stroke-width="1.5" stroke-linecap="round" stroke-dasharray="5 3"/>
<polyline points="244,180 244,171 253,171" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="36" y="193.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="262" y="193.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="262" y="19.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="36" y="19.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="149" y="197.2" font-size="12" text-anchor="middle" fill="#1e293b">৪০ মিটার</text>
<text x="283" y="106.2" font-size="12" text-anchor="middle" fill="#1e293b">৩০ মিটার</text>
<text x="142.4" y="97.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">?</text>
</svg>

::: sol
আয়তের প্রতিটি কোণ সমকোণ, তাই $\triangle ABC$-এ $\angle B = ৯০^{\circ}$ এবং কর্ণ $AC$ হলো অতিভুজ।

$$\begin{aligned}
AC^{২} &= AB^{২} + BC^{২} \\
&= ৪০^{২} + ৩০^{২} \\
&= ১৬০০ + ৯০০ = ২৫০০ \\
\therefore\ AC &= \sqrt{২৫০০} = ৫০
\end{aligned}$$

কিনারা ঘুরে গেলে পথ $= AB + BC = ৪০ + ৩০ = ৭০$ মিটার। তাই পথ বাঁচে $৭০ - ৫০ = ২০$ মিটার।

**উত্তর:** কোনাকুনি পথ ৫০ মিটার; পথ বাঁচে ২০ মিটার।
:::
:::

::: example বাড়তি উদাহরণ ৪ (দুই খুঁটি)
সমতল মাটিতে ১২ মিটার দূরত্বে দুইটি খাড়া খুঁটি আছে। খুঁটি দুইটির উচ্চতা যথাক্রমে ৬ মিটার ও ১১ মিটার। এদের মাথা দুইটির দূরত্ব কত?

<svg viewBox="0 0 300 200" width="255" data-caption="চিত্র: দুইটি খুঁটির মাথার দূরত্ব">
<line x1="21" y1="170" x2="255" y2="170" stroke="#1e293b" stroke-width="1.5" stroke-linecap="round"/>
<polygon points="60,92 216,92 216,27" fill="#fef3c7" stroke="#1e293b" stroke-width="1" stroke-linejoin="round"/>
<line x1="60" y1="170" x2="60" y2="92" stroke="#b45309" stroke-width="3" stroke-linecap="round"/>
<line x1="216" y1="170" x2="216" y2="27" stroke="#b45309" stroke-width="3" stroke-linecap="round"/>
<line x1="60" y1="92" x2="216" y2="92" stroke="#1e293b" stroke-width="1.2" stroke-linecap="round" stroke-dasharray="5 3"/>
<line x1="60" y1="92" x2="216" y2="27" stroke="#1e293b" stroke-width="1.5" stroke-linecap="round"/>
<polyline points="208,92 208,84 216,84" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="60" y="187.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="216" y="187.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="225" y="22.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="51" y="87.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="229" y="96.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<text x="38" y="135.2" font-size="12" text-anchor="middle" fill="#1e293b">৬ মি</text>
<text x="240" y="135.2" font-size="12" text-anchor="middle" fill="#1e293b">৬ মি</text>
<text x="240" y="63.7" font-size="12" text-anchor="middle" fill="#1e293b">৫ মি</text>
<text x="138" y="108.2" font-size="12" text-anchor="middle" fill="#1e293b">১২ মি</text>
<text x="133.8" y="53.9" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">?</text>
</svg>

::: sol
মনে করি, $AD = ৬$ মিটার ও $BC = ১১$ মিটার খুঁটি দুইটি এবং $AB = ১২$ মিটার। ছোট খুঁটির মাথা $D$ থেকে $BC$-এর ওপর $DE$ লম্ব আঁকি।

তাহলে $ABED$ একটি আয়ত। সুতরাং $DE = AB = ১২$ মিটার এবং $BE = AD = ৬$ মিটার।

$$CE = BC - BE = ১১ - ৬ = ৫ \text{ মিটার}$$

এখন সমকোণী $\triangle DEC$-এ $\angle E = ৯০^{\circ}$, অতিভুজ $DC$।

$$\begin{aligned}
DC^{২} &= DE^{২} + CE^{২} \\
&= ১২^{২} + ৫^{২} = ১৪৪ + ২৫ = ১৬৯ \\
\therefore\ DC &= \sqrt{১৬৯} = ১৩
\end{aligned}$$

**উত্তর:** ১৩ মিটার।
:::
:::

::: warn যে ভুলগুলো বেশি হয়
- **বর্গমূল আলাদা করে ভেঙে ফেলা:** $\sqrt{a^{২} + b^{২}}$ আর $a + b$ এক নয়। যেমন $\sqrt{৩^{২} + ৪^{২}} = \sqrt{২৫} = ৫$, কিন্তু $৩ + ৪ = ৭$।
- **বর্গ করতে ভুলে যাওয়া:** সূত্রে বাহুগুলো নয়, বাহুর **বর্গগুলো** যোগ হয়।
- **ভুল বাহুকে অতিভুজ ধরা:** অতিভুজ সব সময় সমকোণের বিপরীতে। ছোট বাহু বের করার সময় যোগ নয়, বিয়োগ হবে।
- **সমকোণী নয় এমন ত্রিভুজে সূত্র খাটানো:** পিথাগোরাসের উপপাদ্য শুধু সমকোণী ত্রিভুজের জন্য।
- **একক মিশিয়ে ফেলা:** এক বাহু সেন্টিমিটারে আর অন্যটি মিটারে থাকলে আগে একই এককে আনো।
:::
