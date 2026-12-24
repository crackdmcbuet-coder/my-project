::: q ৬
চিত্রে, $AB$ এবং $CD$ পরস্পর সমান ও সমান্তরাল এবং $AC$ ও $BD$ কর্ণ দুটি $O$ বিন্দুতে ছেদ করেছে। প্রমাণ করো যে, $AD=BC$।

::: fig চিত্র: প্রশ্ন ৬
<svg viewBox="0 0 330 185" width="270">
<polygon points="50,160 280,160 280,35 50,35"/>
<line x1="50" y1="160" x2="280" y2="35"/>
<line x1="280" y1="160" x2="50" y2="35"/>
<text x="38" y="31" class="lbl" text-anchor="middle">D</text>
<text x="292" y="31" class="lbl" text-anchor="middle">C</text>
<text x="38" y="172" class="lbl" text-anchor="middle">A</text>
<text x="292" y="172" class="lbl" text-anchor="middle">B</text>
<text x="165" y="118.5" class="lbl" text-anchor="middle">O</text>
</svg>
:::
:::
::: sol
::: fig চিত্র: $\triangle ABC$ ও $\triangle CDA$
<svg viewBox="0 0 330 185" width="300" class="anim">
<polygon points="50,160 280,160 280,35" class="fillA s3"/>
<polygon points="50,160 50,35 280,35" class="fillB s3"/>
<polygon points="50,160 280,160 280,35 50,35"/>
<line x1="280" y1="160" x2="50" y2="35" class="thin"/>
<line x1="50" y1="160" x2="280" y2="35" pathLength="1" class="draw s1 hl"/>
<path d="M165 154 L165 166" class="s1"/>
<path d="M165 29 L165 41" class="s1"/>
<path d="M84 160 A34 34 0 0 0 79.9 143.8" class="arc s2"/>
<path d="M246 35 A34 34 0 0 0 250.1 51.2" class="arc s2"/>
<path d="M274 99.8 L286 99.8 M274 95.2 L286 95.2" class="s4"/>
<path d="M44 99.8 L56 99.8 M44 95.2 L56 95.2" class="s4"/>
<text x="38" y="31" class="lbl" text-anchor="middle">D</text>
<text x="292" y="31" class="lbl" text-anchor="middle">C</text>
<text x="38" y="172" class="lbl" text-anchor="middle">A</text>
<text x="292" y="172" class="lbl" text-anchor="middle">B</text>
<text x="165" y="118.5" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB=CD$ এবং $AB\parallel CD$। $AC$ ও $BD$ কর্ণ দুটি $O$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে যে, $AD=BC$।

**প্রমাণ:** $BC$ আছে $\triangle ABC$ তে, $AD$ আছে $\triangle CDA$ তে। ত্রিভুজ দুটি নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=CD$ | দেওয়া আছে |
| ২. $AC=CA$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle BAC$ = অন্তর্ভুক্ত $\angle DCA$ | $AB\parallel CD$ ও $AC$ ছেদক; একান্তর কোণ সমান |
| ৪. $\therefore \triangle ABC\cong\triangle CDA$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore BC=AD$, অর্থাৎ $AD=BC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

**(প্রমাণিত)**

::: warn
চিত্রটি আয়তের মতো দেখালেও প্রশ্নে কোনো কোণ $90^\circ$ বলা নেই। তাই প্রমাণে "সমকোণ" ব্যবহার করা যাবে না; শুধু যা দেওয়া আছে তা-ই ব্যবহার করো।
:::
:::

::: q ৭
প্রমাণ করো যে, সমদ্বিবাহু ত্রিভুজের ভূমির প্রান্তবিন্দুদ্বয় থেকে বিপরীত বাহুর উপর অঙ্কিত লম্বদ্বয় পরস্পর সমান।
:::
::: sol
::: fig চিত্র: $BE\perp AC$ এবং $CF\perp AB$
<svg viewBox="0 0 320 225" width="300" class="anim">
<polygon points="160,30 60,200 260,200"/>
<line x1="60" y1="200" x2="208.6" y2="112.6" pathLength="1" class="draw s1 sA"/>
<line x1="260" y1="200" x2="111.4" y2="112.6" pathLength="1" class="draw s1 sB"/>
<path d="M199.1 118.2 L204.7 127.7 L214.2 122.1" class="thin s1"/>
<path d="M120.9 118.2 L115.3 127.7 L105.8 122.1" class="thin s1"/>
<path d="M145.2 67 L134.8 61" class="s2"/>
<path d="M185.2 61 L174.8 67" class="s2"/>
<path d="M151.9 43.8 A16 16 0 0 0 168.1 43.8" class="arc s3"/>
<path d="M107 165.4 L113.1 175.7 M110.9 163.1 L117 173.4" class="s4"/>
<path d="M206.9 175.7 L213 165.4 M203 173.4 L209.1 163.1" class="s4"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
<text x="47" y="208" class="lbl" text-anchor="middle">B</text>
<text x="273" y="208" class="lbl" text-anchor="middle">C</text>
<text x="222.6" y="112.6" class="lbl s1" text-anchor="middle">E</text>
<text x="97.4" y="112.6" class="lbl s1" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ এ $AB=AC$ এবং ভূমি $BC$। $B$ থেকে $AC$ এর উপর লম্ব $BE$ এবং $C$ থেকে $AB$ এর উপর লম্ব $CF$। প্রমাণ করতে হবে যে, $BE=CF$।

**প্রমাণ:** $\triangle ABE$ ও $\triangle ACF$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AEB=\angle AFC$ | প্রত্যেকে এক সমকোণ, কারণ $BE\perp AC$ ও $CF\perp AB$ |
| ২. $\angle BAE=\angle CAF$ | একই কোণ $\angle A$ (সাধারণ কোণ) |
| ৩. $AB=AC$ | দেওয়া আছে; দুটিই সমকোণের বিপরীত বাহু, তাই অনুরূপ |
| ৪. $\therefore \triangle ABE\cong\triangle ACF$ | দুটি কোণ ও একটি অনুরূপ বাহু সমান (উপপাদ্য ৪-এর অনুসিদ্ধান্ত) |
| ৫. $\therefore BE=CF$ | সর্বসম ত্রিভুজের অনুরূপ বাহু (সমান $\angle A$ এর বিপরীত বাহু) |

**(প্রমাণিত)**

::: tip $\angle A$ সূক্ষ্মকোণ না হলে?
- $\angle A$ স্থূলকোণ হলে লম্ব দুটি $CA$ ও $BA$ এর বর্ধিতাংশে পড়ে। তখন ধাপ ২-এ $\angle BAE$ ও $\angle CAF$ বিপ্রতীপ কোণ, তাই সমান। বাকি প্রমাণ একই।
- $\angle A$ সমকোণ হলে লম্ব দুটি হলো $BA$ ও $CA$ নিজেরাই, আর এরা তো সমানই।
:::
:::

::: q ৮
প্রমাণ করো যে, কোনো ত্রিভুজের ভূমির প্রান্তবিন্দুদ্বয় থেকে বিপরীত বাহুর উপর অঙ্কিত লম্বদ্বয় যদি সমান হয়, তবে ত্রিভুজটি সমদ্বিবাহু।
:::
::: sol
এটি প্রশ্ন ৭-এর উল্টো কথা: সেখানে বাহু সমান থেকে লম্ব সমান পেয়েছি, এবার লম্ব সমান থেকে বাহু সমান দেখাব।

::: fig চিত্র: লম্ব $BE$ = লম্ব $CF$
<svg viewBox="0 0 320 225" width="300" class="anim">
<polygon points="160,30 60,200 260,200"/>
<line x1="60" y1="200" x2="208.6" y2="112.6" pathLength="1" class="draw s1 sA"/>
<line x1="260" y1="200" x2="111.4" y2="112.6" pathLength="1" class="draw s1 sB"/>
<path d="M199.1 118.2 L204.7 127.7 L214.2 122.1" class="thin s1"/>
<path d="M120.9 118.2 L115.3 127.7 L105.8 122.1" class="thin s1"/>
<path d="M107 165.4 L113.1 175.7 M110.9 163.1 L117 173.4" class="s2"/>
<path d="M206.9 175.7 L213 165.4 M203 173.4 L209.1 163.1" class="s2"/>
<path d="M151.9 43.8 A16 16 0 0 0 168.1 43.8" class="arc s3"/>
<path d="M145.2 67 L134.8 61" class="s4"/>
<path d="M185.2 61 L174.8 67" class="s4"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
<text x="47" y="208" class="lbl" text-anchor="middle">B</text>
<text x="273" y="208" class="lbl" text-anchor="middle">C</text>
<text x="222.6" y="112.6" class="lbl s1" text-anchor="middle">E</text>
<text x="97.4" y="112.6" class="lbl s1" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ এর ভূমি $BC$। $BE\perp AC$, $CF\perp AB$ এবং $BE=CF$। প্রমাণ করতে হবে যে, $AB=AC$।

**প্রমাণ:** $\triangle ABE$ ও $\triangle ACF$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AEB=\angle AFC$ | প্রত্যেকে এক সমকোণ, কারণ $BE\perp AC$ ও $CF\perp AB$ |
| ২. $\angle BAE=\angle CAF$ | একই কোণ $\angle A$ (সাধারণ কোণ) |
| ৩. $BE=CF$ | দেওয়া আছে; দুটিই সমান $\angle A$ এর বিপরীত বাহু, তাই অনুরূপ |
| ৪. $\therefore \triangle ABE\cong\triangle ACF$ | দুটি কোণ ও একটি অনুরূপ বাহু সমান (উপপাদ্য ৪-এর অনুসিদ্ধান্ত) |
| ৫. $\therefore AB=AC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু (সমকোণের বিপরীত বাহু) |

অতএব $\triangle ABC$ সমদ্বিবাহু। **(প্রমাণিত)**

($\angle A$ স্থূলকোণ হলে ধাপ ২-এর কোণ দুটি বিপ্রতীপ, তাই সমান। $\angle A$ সমকোণ হলে $BE$ ও $CF$ হলো $BA$ ও $CA$ নিজেরাই, তাই $AB=AC$ সরাসরি পাওয়া যায়।)

::: tip অন্যভাবে: অতিভুজ-বাহু উপপাদ্য দিয়ে
সমকোণী $\triangle BCF$ ও $\triangle CBE$ এ অতিভুজ $BC$ সাধারণ এবং $CF=BE$। তাই অতিভুজ-বাহু উপপাদ্যে (উপপাদ্য ৫) ত্রিভুজ দুটি সর্বসম, ফলে $\angle ABC=\angle ACB$। এবার $\angle A$ এর সমদ্বিখণ্ডক $AD$ আঁকলে $\triangle ABD$ ও $\triangle ACD$ এ দুটি কোণ সমান ও $AD$ সাধারণ বাহু। তাই এরাও সর্বসম এবং $AB=AC$।
:::
:::

::: q ৯
$ABCD$ চতুর্ভুজের $AB=AD$ এবং $\angle B=\angle D=$ এক সমকোণ। প্রমাণ করো যে, $\triangle ABC\cong\triangle ADC$।
:::
::: sol
::: fig চিত্র: $AB=AD$, $\angle B=\angle D=$ এক সমকোণ
<svg viewBox="0 0 330 265" width="300" class="anim">
<polygon points="40,130 100,236.8 290,130" class="fillA s3"/>
<polygon points="40,130 100,23.2 290,130" class="fillB s3"/>
<polygon points="40,130 100,236.8 290,130 100,23.2"/>
<line x1="40" y1="130" x2="290" y2="130" pathLength="1" class="draw s2 hl"/>
<path d="M94.6 227.2 L104.2 221.8 L109.6 231.4" class="thin s1"/>
<path d="M94.6 32.8 L104.2 38.2 L109.6 28.6" class="thin s1"/>
<path d="M75.2 180.4 L64.8 186.3" class="s1"/>
<path d="M64.8 73.7 L75.2 79.6" class="s1"/>
<text x="26" y="135" class="lbl" text-anchor="middle">A</text>
<text x="304" y="135" class="lbl" text-anchor="middle">C</text>
<text x="96" y="255.8" class="lbl" text-anchor="middle">B</text>
<text x="96" y="15.2" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজে $AB=AD$ এবং $\angle ABC=\angle ADC=$ এক সমকোণ। প্রমাণ করতে হবে যে, $\triangle ABC\cong\triangle ADC$।

**অঙ্কন:** $A,C$ যোগ করি।

**প্রমাণ:** $\triangle ABC$ ও $\triangle ADC$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC=\angle ADC=$ এক সমকোণ, তাই দুটিই সমকোণী ত্রিভুজ | দেওয়া আছে |
| ২. অতিভুজ $AC$ = অতিভুজ $AC$ | $AC$ দুই ত্রিভুজেরই সমকোণের বিপরীত বাহু (সাধারণ অতিভুজ) |
| ৩. $AB=AD$ | দেওয়া আছে |
| ৪. $\therefore \triangle ABC\cong\triangle ADC$ | অতিভুজ-বাহু উপপাদ্য (উপপাদ্য ৫) |

**(প্রমাণিত)**

::: warn
এখানে বাহু-কোণ-বাহু উপপাদ্য খাটে না। $AB$ ও $AC$ এর অন্তর্ভুক্ত কোণ $\angle BAC$, কিন্তু আমাদের জানা কোণটি $\angle B$, যা অন্তর্ভুক্ত নয়। তাই সমকোণী ত্রিভুজের বিশেষ উপপাদ্যটি লাগে।
:::
:::
