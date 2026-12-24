## অনুশীলনী ১০.১

::: tip এই অনুশীলনীতে যা যা লাগবে
- **বাহু-কোণ-বাহু (উপপাদ্য ১):** একটি ত্রিভুজের দুই বাহু ও তাদের **অন্তর্ভুক্ত কোণ** (বাহু দুটির মাঝের কোণ) যথাক্রমে অপর ত্রিভুজের দুই বাহু ও অন্তর্ভুক্ত কোণের সমান হলে ত্রিভুজ দুটি সর্বসম।
- **উপপাদ্য ২:** ত্রিভুজের দুটি বাহু সমান হলে তাদের বিপরীত কোণ দুটিও সমান।
- **সর্বসম হলে সব মেলে:** দুটি ত্রিভুজ সর্বসম প্রমাণ হয়ে গেলে তাদের বাকি অনুরূপ বাহু ও অনুরূপ কোণগুলোও সমান।
- **সাধারণ বাহু বা কোণ:** যে বাহু বা কোণ দুটি ত্রিভুজেই আছে, তা দুটিতেই সমান।
- **রৈখিক যুগল কোণ:** এক সরলরেখার উপর পাশাপাশি দুটি কোণের যোগফল $180^\circ$, অর্থাৎ দুই সমকোণ।
:::

::: q ১
চিত্রে, $CD$, $AB$ এর লম্ব সমদ্বিখণ্ডক। প্রমাণ করো যে, $\triangle ADC \cong \triangle BDC$।

::: fig চিত্র: $CD$, $AB$ এর লম্ব সমদ্বিখণ্ডক
<svg viewBox="0 0 300 190" width="250">
<polygon points="40,160 260,160 150,40"/>
<line x1="150" y1="40" x2="150" y2="160"/>
<line x1="95" y1="166" x2="95" y2="154" class="thin"/>
<line x1="205" y1="166" x2="205" y2="154" class="thin"/>
<path d="M150 148 h12 v12" class="thin"/>
<path d="M150 148 h-12 v12" class="thin"/>
<text x="28" y="173" class="lbl" text-anchor="middle">A</text>
<text x="272" y="173" class="lbl" text-anchor="middle">B</text>
<text x="150" y="31" class="lbl" text-anchor="middle">C</text>
<text x="150" y="181" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::
::: sol
*ভাবনা:* “লম্ব” থেকে পাই সমান কোণ, “সমদ্বিখণ্ডক” থেকে পাই সমান বাহু।

::: fig চিত্র: $\triangle ADC$ ও $\triangle BDC$ এর সমান অংশগুলো
<svg viewBox="0 0 300 190" width="270" class="anim">
<polygon points="40,160 150,160 150,40" class="fillA"/>
<polygon points="260,160 150,160 150,40" class="fillB"/>
<text x="28" y="173" class="lbl" text-anchor="middle">A</text>
<text x="272" y="173" class="lbl" text-anchor="middle">B</text>
<text x="150" y="31" class="lbl" text-anchor="middle">C</text>
<text x="150" y="181" class="lbl" text-anchor="middle">D</text>
<line x1="95" y1="166" x2="95" y2="154" class="thin s1"/>
<line x1="205" y1="166" x2="205" y2="154" class="thin s1"/>
<path d="M150 148 h12 v12" class="thin s2"/>
<path d="M150 148 h-12 v12" class="thin s2"/>
<line x1="150" y1="40" x2="150" y2="160" pathLength="1" class="draw s3 hl thick"/>
</svg>
:::

**বিশেষ নির্বচন:** $CD$, $AB$ কে $D$ বিন্দুতে সমকোণে সমদ্বিখণ্ডিত করেছে। অর্থাৎ $AD=BD$ এবং $CD\perp AB$। প্রমাণ করতে হবে যে, $\triangle ADC \cong \triangle BDC$।

**প্রমাণ:** $\triangle ADC$ ও $\triangle BDC$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AD=BD$ | $CD$, $AB$ কে সমদ্বিখণ্ডিত করে |
| ২. $CD$ সাধারণ বাহু | বাহুটি দুটি ত্রিভুজেই আছে |
| ৩. অন্তর্ভুক্ত $\angle ADC$ = অন্তর্ভুক্ত $\angle BDC$ | $CD\perp AB$, তাই প্রতিটি কোণ $90^\circ$ |
| ৪. $\therefore \triangle ADC \cong \triangle BDC$ | বাহু-কোণ-বাহু উপপাদ্য |

**(প্রমাণিত)**
:::

::: q ২
চিত্রে, $CD=CB$ এবং $\angle DCA=\angle BCA$। প্রমাণ করো যে, $AB=AD$।

::: fig চিত্র: $CD=CB$, $\angle DCA=\angle BCA$
<svg viewBox="0 0 280 200" width="250">
<polygon points="30,100 250,30 190,100 250,170"/>
<line x1="30" y1="100" x2="190" y2="100"/>
<line x1="222.9" y1="70.8" x2="213.8" y2="63" class="thin"/>
<line x1="226.2" y1="67" x2="217.1" y2="59.2" class="thin"/>
<line x1="213.8" y1="137" x2="222.9" y2="129.2" class="thin"/>
<line x1="217.1" y1="140.8" x2="226.2" y2="133" class="thin"/>
<path d="M 199.1 89.4 A 14 14 0 0 0 176 100" class="arc"/>
<path d="M 199.1 110.6 A 14 14 0 0 1 176 100" class="arc"/>
<text x="17" y="105" class="lbl" text-anchor="middle">A</text>
<text x="263" y="181" class="lbl" text-anchor="middle">B</text>
<text x="208" y="105" class="lbl" text-anchor="middle">C</text>
<text x="263" y="31" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::
::: sol
*ভাবনা:* $AB$ আছে $\triangle ACB$-এ, $AD$ আছে $\triangle ACD$-এ। ত্রিভুজ দুটি সর্বসম দেখাতে পারলেই বাহু দুটি সমান হবে।

::: fig চিত্র: $\triangle ACD$ ও $\triangle ACB$ মিলিয়ে দেখা
<svg viewBox="0 0 280 200" width="270" class="anim">
<polygon points="30,100 190,100 250,30" class="fillA"/>
<polygon points="30,100 190,100 250,170" class="fillB"/>
<text x="17" y="105" class="lbl" text-anchor="middle">A</text>
<text x="263" y="181" class="lbl" text-anchor="middle">B</text>
<text x="208" y="105" class="lbl" text-anchor="middle">C</text>
<text x="263" y="31" class="lbl" text-anchor="middle">D</text>
<line x1="222.9" y1="70.8" x2="213.8" y2="63" class="thin s1"/>
<line x1="226.2" y1="67" x2="217.1" y2="59.2" class="thin s1"/>
<line x1="213.8" y1="137" x2="222.9" y2="129.2" class="thin s1"/>
<line x1="217.1" y1="140.8" x2="226.2" y2="133" class="thin s1"/>
<path d="M 199.1 89.4 A 14 14 0 0 0 176 100" class="arc s2"/>
<path d="M 199.1 110.6 A 14 14 0 0 1 176 100" class="arc s2"/>
<line x1="30" y1="100" x2="190" y2="100" pathLength="1" class="draw s3 hl thick"/>
<line x1="30" y1="100" x2="250" y2="30" pathLength="1" class="draw s4 aux thick"/>
<line x1="30" y1="100" x2="250" y2="170" pathLength="1" class="draw s4 aux thick"/>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $CD=CB$ এবং $\angle DCA=\angle BCA$। প্রমাণ করতে হবে যে, $AB=AD$।

**প্রমাণ:** $\triangle ACB$ ও $\triangle ACD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $CB=CD$ | দেওয়া আছে |
| ২. $AC$ সাধারণ বাহু | বাহুটি দুটি ত্রিভুজেই আছে |
| ৩. অন্তর্ভুক্ত $\angle BCA$ = অন্তর্ভুক্ত $\angle DCA$ | দেওয়া আছে |
| ৪. $\therefore \triangle ACB \cong \triangle ACD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore AB=AD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু সমান |

**(প্রমাণিত)**
:::

::: q ৩
চিত্রে, $\angle BAC=\angle ACD$ এবং $AB=DC$। প্রমাণ করো যে, $AD=BC$, $\angle CAD=\angle ACB$ এবং $\angle ADC=\angle ABC$।

::: fig চিত্র: $\angle BAC=\angle ACD$ এবং $AB=DC$
<svg viewBox="0 0 310 185" width="260">
<polygon points="85,150 275,150 230,40 40,40"/>
<line x1="85" y1="150" x2="230" y2="40"/>
<text x="81" y="172" class="lbl" text-anchor="middle">A</text>
<text x="283" y="172" class="lbl" text-anchor="middle">B</text>
<text x="238" y="30" class="lbl" text-anchor="middle">C</text>
<text x="34" y="30" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::
::: sol
*ভাবনা:* কর্ণ $AC$ চিত্রটিকে দুটি ত্রিভুজে ভাগ করেছে। ত্রিভুজ দুটি সর্বসম প্রমাণ করলে তিনটি ফলই একসঙ্গে পাওয়া যাবে।

::: fig চিত্র: $\triangle ABC$ ও $\triangle CDA$ এর সমান অংশগুলো
<svg viewBox="0 0 310 185" width="280" class="anim">
<polygon points="85,150 275,150 230,40" class="fillA"/>
<polygon points="230,40 40,40 85,150" class="fillB"/>
<text x="81" y="172" class="lbl" text-anchor="middle">A</text>
<text x="283" y="172" class="lbl" text-anchor="middle">B</text>
<text x="238" y="30" class="lbl" text-anchor="middle">C</text>
<text x="34" y="30" class="lbl" text-anchor="middle">D</text>
<line x1="180" y1="156" x2="180" y2="144" class="thin s1"/>
<line x1="135" y1="46" x2="135" y2="34" class="thin s1"/>
<path d="M 111 150 A 26 26 0 0 0 105.7 134.3" class="arc s2"/>
<path d="M 204 40 A 26 26 0 0 0 209.3 55.7" class="arc s2"/>
<line x1="85" y1="150" x2="230" y2="40" pathLength="1" class="draw s3 hl thick"/>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $\angle BAC=\angle ACD$ এবং $AB=DC$। প্রমাণ করতে হবে যে, $AD=BC$, $\angle CAD=\angle ACB$ এবং $\angle ADC=\angle ABC$।

**প্রমাণ:** $\triangle ABC$ ও $\triangle CDA$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=CD$ | দেওয়া আছে |
| ২. $AC=CA$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle BAC$ = অন্তর্ভুক্ত $\angle DCA$ | দেওয়া আছে |
| ৪. $\therefore \triangle ABC \cong \triangle CDA$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore BC=DA$, অর্থাৎ $AD=BC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |
| ৬. $\angle ACB=\angle CAD$ | সমান বাহু $AB$ ও $CD$ এর বিপরীত অনুরূপ কোণ |
| ৭. $\angle ABC=\angle CDA$, অর্থাৎ $\angle ADC=\angle ABC$ | সাধারণ বাহু $AC$ এর বিপরীত অনুরূপ কোণ |

**(প্রমাণিত)**

::: warn শীর্ষের ক্রম খেয়াল করো
এখানে $A$ মেলে $C$ এর সঙ্গে, $B$ মেলে $D$ এর সঙ্গে, আর $C$ মেলে $A$ এর সঙ্গে। তাই লিখতে হবে $\triangle ABC\cong\triangle CDA$। $\triangle ABC\cong\triangle ADC$ লিখলে ভুল কোণ ও বাহু সমান হয়ে যাবে।
:::
:::

::: q ৪
প্রমাণ করো যে, সমদ্বিবাহু ত্রিভুজের সমান বাহু বাদে অপর বাহু উভয়দিকে বর্ধিত করলে উৎপন্ন বহিঃস্থ কোণ দুটি পরস্পর সমান।
:::
::: sol
*ভাবনা:* ভেতরের দুটি কোণ সমান। $180^\circ$ থেকে সমান কোণ বাদ দিলে যা থাকে, তা-ও সমান।

::: fig চিত্র: ভূমি $BC$ উভয়দিকে বর্ধিত
<svg viewBox="0 0 360 195" width="320" class="anim">
<polygon points="180,30 120,160 240,160" class="fillA"/>
<text x="180" y="21" class="lbl" text-anchor="middle">A</text>
<text x="120" y="182" class="lbl" text-anchor="middle">B</text>
<text x="240" y="182" class="lbl" text-anchor="middle">C</text>
<line x1="144.6" y1="92.5" x2="155.4" y2="97.5" class="thin"/>
<line x1="204.6" y1="97.5" x2="215.4" y2="92.5" class="thin"/>
<path d="M 150 160 A 30 30 0 0 0 132.6 132.8" class="arc s1"/>
<path d="M 210 160 A 30 30 0 0 1 227.4 132.8" class="arc s1"/>
<line x1="120" y1="160" x2="30" y2="160" pathLength="1" class="draw s2 aux"/>
<text x="26" y="182" class="lbl s2" text-anchor="middle">D</text>
<line x1="240" y1="160" x2="330" y2="160" pathLength="1" class="draw s2 aux"/>
<text x="334" y="182" class="lbl s2" text-anchor="middle">E</text>
<path d="M 104 160 A 16 16 0 0 1 126.7 145.5" class="arc s3"/>
<path d="M 100 160 A 20 20 0 0 1 128.4 141.8" class="arc s3"/>
<path d="M 256 160 A 16 16 0 0 0 233.3 145.5" class="arc s3"/>
<path d="M 260 160 A 20 20 0 0 0 231.6 141.8" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $AB=AC$। $BC$ বাহুকে $B$ এর দিকে $D$ পর্যন্ত এবং $C$ এর দিকে $E$ পর্যন্ত বর্ধিত করায় বহিঃস্থ $\angle ABD$ ও $\angle ACE$ উৎপন্ন হয়েছে। প্রমাণ করতে হবে যে, $\angle ABD=\angle ACE$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC=\angle ACB$ | $AB=AC$; সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ২) |
| ২. $\angle ABD+\angle ABC=180^\circ$ | $DBC$ সরলরেখা; রৈখিক যুগল কোণ |
| ৩. $\angle ACE+\angle ACB=180^\circ$ | $BCE$ সরলরেখা; রৈখিক যুগল কোণ |
| ৪. $\angle ABD+\angle ABC=\angle ACE+\angle ACB$ | ধাপ ২ ও ৩ থেকে, দুটিই $180^\circ$ |
| ৫. $\therefore \angle ABD=\angle ACE$ | উভয়পক্ষ থেকে সমান কোণ $\angle ABC$ ও $\angle ACB$ বাদ দিয়ে |

**(প্রমাণিত)**

*সংখ্যা দিয়ে মিলিয়ে দেখো:* ভূমি সংলগ্ন কোণ দুটি $65^\circ$ করে হলে বহিঃস্থ কোণ দুটিই $180^\circ-65^\circ=115^\circ$।
:::
