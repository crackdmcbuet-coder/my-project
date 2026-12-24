::: q ৫
চিত্রে, $AD=AE$, $BD=CE$ এবং $\angle AEC=\angle ADB$। প্রমাণ করো যে, $AB=AC$।

::: fig চিত্র: $AD=AE$, $BD=CE$, $\angle AEC=\angle ADB$
<svg viewBox="0 0 230 252" width="170">
<line x1="35" y1="125" x2="194.3" y2="21.5"/>
<line x1="35" y1="125" x2="194.3" y2="228.5"/>
<line x1="106.7" y1="78.4" x2="194.3" y2="228.5"/>
<line x1="106.7" y1="171.6" x2="194.3" y2="21.5"/>
<text x="22" y="130" class="lbl" text-anchor="middle">A</text>
<text x="204.3" y="18.5" class="lbl" text-anchor="middle">E</text>
<text x="204.3" y="241.5" class="lbl" text-anchor="middle">D</text>
<text x="100.7" y="69.4" class="lbl" text-anchor="middle">B</text>
<text x="100.7" y="191.6" class="lbl" text-anchor="middle">C</text>
</svg>
:::
:::
::: sol
*ভাবনা:* চিত্রে দুটি ত্রিভুজ একটির উপর আরেকটি এসে পড়েছে। আলাদা করে আঁকলে মিলগুলো সহজে চোখে পড়ে।

::: fig চিত্র: ত্রিভুজ দুটি আলাদা করে আঁকা — $\triangle AEC$ (বাঁয়ে) ও $\triangle ADB$ (ডানে)
<svg viewBox="0 0 460 252" width="370" class="anim">
<polygon points="35,125 194.3,21.5 106.7,171.6" class="fillA"/>
<polygon points="265,125 424.3,228.5 336.7,78.4" class="fillB"/>
<text x="22" y="130" class="lbl" text-anchor="middle">A</text>
<text x="204.3" y="18.5" class="lbl" text-anchor="middle">E</text>
<text x="102.7" y="191.6" class="lbl" text-anchor="middle">C</text>
<text x="252" y="130" class="lbl" text-anchor="middle">A</text>
<text x="434.3" y="241.5" class="lbl" text-anchor="middle">D</text>
<text x="332.7" y="69.4" class="lbl" text-anchor="middle">B</text>
<line x1="117.9" y1="78.3" x2="111.4" y2="68.2" class="thin s1"/>
<line x1="341.4" y1="181.8" x2="347.9" y2="171.7" class="thin s1"/>
<line x1="150.1" y1="109.2" x2="139.7" y2="103.2" class="thin s2"/>
<line x1="152.6" y1="104.9" x2="142.2" y2="98.9" class="thin s2"/>
<line x1="369.7" y1="146.8" x2="380.1" y2="140.8" class="thin s2"/>
<line x1="372.2" y1="151.1" x2="382.6" y2="145.1" class="thin s2"/>
<path d="M 167.5 38.9 A 32 32 0 0 0 178.2 49.2" class="arc s3"/>
<path d="M 397.5 211.1 A 32 32 0 0 1 408.2 200.8" class="arc s3"/>
<line x1="35" y1="125" x2="106.7" y2="171.6" pathLength="1" class="draw s4 hl thick"/>
<line x1="265" y1="125" x2="336.7" y2="78.4" pathLength="1" class="draw s4 hl thick"/>
</svg>
:::

**বিশেষ নির্বচন:** দেওয়া আছে, $AD=AE$, $BD=CE$ এবং $\angle AEC=\angle ADB$। প্রমাণ করতে হবে যে, $AB=AC$।

**প্রমাণ:** $\triangle ADB$ ও $\triangle AEC$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AD=AE$ | দেওয়া আছে |
| ২. $BD=CE$ | দেওয়া আছে |
| ৩. অন্তর্ভুক্ত $\angle ADB$ = অন্তর্ভুক্ত $\angle AEC$ | দেওয়া আছে |
| ৪. $\therefore \triangle ADB \cong \triangle AEC$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore AB=AC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু সমান |

**(প্রমাণিত)**
:::

::: q ৬
চিত্রে, $\triangle ABC$ এবং $\triangle DBC$ দুটি সমদ্বিবাহু ত্রিভুজ। প্রমাণ করো যে, $\triangle ABD \cong \triangle ACD$।

::: fig চিত্র: একই ভূমি $BC$ এর উপর $\triangle ABC$ ও $\triangle DBC$
<svg viewBox="0 0 320 190" width="270">
<polygon points="160,30 35,165 285,165"/>
<line x1="160" y1="30" x2="160" y2="112"/>
<line x1="160" y1="112" x2="35" y2="165"/>
<line x1="160" y1="112" x2="285" y2="165"/>
<text x="160" y="21" class="lbl" text-anchor="middle">A</text>
<text x="23" y="176" class="lbl" text-anchor="middle">B</text>
<text x="297" y="176" class="lbl" text-anchor="middle">C</text>
<text x="160" y="135" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::
::: sol
*ভাবনা:* $AB=AC$ আর $DB=DC$ জানা আছে। বাহু-কোণ-বাহু লাগাতে হলে এই বাহুগুলোর মাঝের কোণ, অর্থাৎ $\angle ABD$ ও $\angle ACD$ সমান দেখাতে হবে।

::: fig চিত্র: $\triangle ABD$ ও $\triangle ACD$ এর সমান অংশগুলো
<svg viewBox="0 0 320 190" width="300" class="anim">
<polygon points="160,30 35,165 160,112" class="fillA"/>
<polygon points="160,30 285,165 160,112" class="fillB"/>
<line x1="35" y1="165" x2="285" y2="165"/>
<text x="160" y="21" class="lbl" text-anchor="middle">A</text>
<text x="23" y="176" class="lbl" text-anchor="middle">B</text>
<text x="297" y="176" class="lbl" text-anchor="middle">C</text>
<text x="160" y="135" class="lbl" text-anchor="middle">D</text>
<line x1="93.1" y1="93.4" x2="101.9" y2="101.6" class="thin s1"/>
<line x1="218.1" y1="101.6" x2="226.9" y2="93.4" class="thin s1"/>
<line x1="97.5" y1="132" x2="102.1" y2="143" class="thin s2"/>
<line x1="92.9" y1="134" x2="97.5" y2="145" class="thin s2"/>
<line x1="217.9" y1="143" x2="222.5" y2="132" class="thin s2"/>
<line x1="222.5" y1="145" x2="227.1" y2="134" class="thin s2"/>
<path d="M 58.1 140.1 A 34 34 0 0 1 66.3 151.7" class="arc s3"/>
<path d="M 261.9 140.1 A 34 34 0 0 0 253.7 151.7" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DBC$ একই ভূমি $BC$ এর উপর দুটি সমদ্বিবাহু ত্রিভুজ। চিত্র অনুসারে $AB=AC$ এবং $DB=DC$। প্রমাণ করতে হবে যে, $\triangle ABD \cong \triangle ACD$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC=\angle ACB$ | $\triangle ABC$-এ $AB=AC$ (উপপাদ্য ২) |
| ২. $\angle DBC=\angle DCB$ | $\triangle DBC$-এ $DB=DC$ (উপপাদ্য ২) |
| ৩. $\angle ABC-\angle DBC=\angle ACB-\angle DCB$ | সমান কোণ থেকে সমান কোণ বিয়োগ |
| ৪. $\therefore \angle ABD=\angle ACD$ | $D$ বিন্দু $\triangle ABC$ এর ভেতরে |

এখন $\triangle ABD$ ও $\triangle ACD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $AB=AC$ | $\triangle ABC$ সমদ্বিবাহু |
| ৬. $DB=DC$ | $\triangle DBC$ সমদ্বিবাহু |
| ৭. অন্তর্ভুক্ত $\angle ABD$ = অন্তর্ভুক্ত $\angle ACD$ | ধাপ ৪ |
| ৮. $\therefore \triangle ABD \cong \triangle ACD$ | বাহু-কোণ-বাহু উপপাদ্য |

**(প্রমাণিত)**
:::

::: q ৭
প্রমাণ করো যে, সমদ্বিবাহু ত্রিভুজের ভূমির প্রান্তবিন্দু থেকে বিপরীত বাহুদ্বয়ের উপর অঙ্কিত মধ্যমাদ্বয় সমান।
:::
::: sol
*মনে করো:* শীর্ষ থেকে বিপরীত বাহুর **মধ্যবিন্দু** পর্যন্ত রেখাংশই মধ্যমা।

::: fig চিত্র: ভূমির প্রান্তবিন্দু থেকে দুটি মধ্যমা $BE$ ও $CF$
<svg viewBox="0 0 300 230" width="270" class="anim">
<polygon points="150,30 50,200 250,200" class="fillA"/>
<text x="150" y="21" class="lbl" text-anchor="middle">A</text>
<text x="40" y="217" class="lbl" text-anchor="middle">B</text>
<text x="260" y="217" class="lbl" text-anchor="middle">C</text>
<line x1="119.8" y1="69.5" x2="130.2" y2="75.5" class="thin s1"/>
<line x1="69.8" y1="154.5" x2="80.2" y2="160.5" class="thin s1"/>
<line x1="169.8" y1="75.5" x2="180.2" y2="69.5" class="thin s1"/>
<line x1="219.8" y1="160.5" x2="230.2" y2="154.5" class="thin s1"/>
<text x="86" y="118" class="lbl s1" text-anchor="middle">F</text>
<text x="214" y="118" class="lbl s1" text-anchor="middle">E</text>
<line x1="50" y1="200" x2="200" y2="115" pathLength="1" class="draw s2 aux thick"/>
<line x1="250" y1="200" x2="100" y2="115" pathLength="1" class="draw s3 hl thick"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $AB=AC$ এবং ভূমি $BC$। $AC$ এর মধ্যবিন্দু $E$ এবং $AB$ এর মধ্যবিন্দু $F$; তাহলে $BE$ ও $CF$ দুটি মধ্যমা। প্রমাণ করতে হবে যে, $BE=CF$।

::: fig চিত্র: $\triangle ABE$ ও $\triangle ACF$ আলাদা করে আঁকা
<svg viewBox="0 0 450 230" width="390" class="anim">
<polygon points="150,30 50,200 200,115" class="fillA"/>
<polygon points="320,30 420,200 270,115" class="fillB"/>
<text x="150" y="21" class="lbl" text-anchor="middle">A</text>
<text x="40" y="217" class="lbl" text-anchor="middle">B</text>
<text x="214" y="122" class="lbl" text-anchor="middle">E</text>
<text x="320" y="21" class="lbl" text-anchor="middle">A</text>
<text x="430" y="217" class="lbl" text-anchor="middle">C</text>
<text x="256" y="122" class="lbl" text-anchor="middle">F</text>
<line x1="96.1" y1="109.8" x2="106.4" y2="115.9" class="thin s1"/>
<line x1="93.6" y1="114.1" x2="103.9" y2="120.2" class="thin s1"/>
<line x1="363.6" y1="115.9" x2="373.9" y2="109.8" class="thin s1"/>
<line x1="366.1" y1="120.2" x2="376.4" y2="114.1" class="thin s1"/>
<line x1="169.8" y1="75.5" x2="180.2" y2="69.5" class="thin s2"/>
<line x1="289.8" y1="69.5" x2="300.2" y2="75.5" class="thin s2"/>
<path d="M 139.9 47.2 A 20 20 0 0 0 160.1 47.2" class="arc s3"/>
<path d="M 330.1 47.2 A 20 20 0 0 1 309.9 47.2" class="arc s3"/>
<line x1="50" y1="200" x2="200" y2="115" pathLength="1" class="draw s4 aux thick"/>
<line x1="420" y1="200" x2="270" y2="115" pathLength="1" class="draw s4 hl thick"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AE=\dfrac12 AC$ এবং $AF=\dfrac12 AB$ | $E$ ও $F$ মধ্যবিন্দু |
| ২. $\therefore AE=AF$ | $AB=AC$; সমান বাহুর অর্ধেকও সমান |

এখন $\triangle ABE$ ও $\triangle ACF$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ৩. $AB=AC$ | দেওয়া আছে |
| ৪. $AE=AF$ | ধাপ ২ |
| ৫. অন্তর্ভুক্ত $\angle BAE$ = অন্তর্ভুক্ত $\angle CAF$ | দুটিই আসলে $\angle BAC$ (সাধারণ কোণ) |
| ৬. $\therefore \triangle ABE \cong \triangle ACF$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৭. $\therefore BE=CF$ | সর্বসম ত্রিভুজের অনুরূপ বাহু সমান |

**(প্রমাণিত)**
:::

::: q ৮
প্রমাণ করো যে, সমবাহু ত্রিভুজের কোণগুলো পরস্পর সমান।
:::
::: sol
*ভাবনা:* সমবাহু ত্রিভুজে যেকোনো দুটি বাহু সমান। তাই উপপাদ্য ২ দুবার ব্যবহার করলেই হবে।

::: fig চিত্র: সমবাহু ত্রিভুজ $ABC$
<svg viewBox="0 0 300 235" width="240" class="anim">
<polygon points="150,30 50,203.2 250,203.2" class="fillA"/>
<text x="150" y="21" class="lbl" text-anchor="middle">A</text>
<text x="40" y="220.2" class="lbl" text-anchor="middle">B</text>
<text x="260" y="220.2" class="lbl" text-anchor="middle">C</text>
<line x1="94.8" y1="113.6" x2="105.2" y2="119.6" class="thin s1"/>
<line x1="194.8" y1="119.6" x2="205.2" y2="113.6" class="thin s1"/>
<line x1="150" y1="209.2" x2="150" y2="197.2" class="thin s1"/>
<path d="M 61 184.2 A 22 22 0 0 1 72 203.2" class="arc s2"/>
<path d="M 239 184.2 A 22 22 0 0 0 228 203.2" class="arc s2"/>
<path d="M 139 49.1 A 22 22 0 0 0 161 49.1" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ সমবাহু, অর্থাৎ $AB=BC=CA$। প্রমাণ করতে হবে যে, $\angle A=\angle B=\angle C$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$, $\therefore \angle C=\angle B$ | $AB$ এর বিপরীত কোণ $\angle C$, $AC$ এর বিপরীত কোণ $\angle B$ (উপপাদ্য ২) |
| ২. $AB=BC$, $\therefore \angle C=\angle A$ | $AB$ এর বিপরীত কোণ $\angle C$, $BC$ এর বিপরীত কোণ $\angle A$ (উপপাদ্য ২) |
| ৩. $\therefore \angle A=\angle B=\angle C$ | ধাপ ১ ও ২: $\angle A$ ও $\angle B$ দুটিই $\angle C$ এর সমান |

**(প্রমাণিত)**

::: tip
ত্রিভুজের তিন কোণের যোগফল $180^\circ$। তাই সমবাহু ত্রিভুজের প্রতিটি কোণ $180^\circ\div 3=60^\circ$।
:::
:::
