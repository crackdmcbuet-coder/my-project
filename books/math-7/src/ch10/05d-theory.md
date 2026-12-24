### একটি সৃজনশীল উদাহরণ

::: example উদাহরণ ১ (পাঠ্যবই পৃষ্ঠা ১৫৮)
সমবাহু $\triangle ABC$ এর $AD$, $BE$ ও $CF$ তিনটি মধ্যমা।

(ক) একটি সমকোণী সমদ্বিবাহু ত্রিভুজ আঁকো।

(খ) দেখাও যে, $\angle A=\angle B=\angle C$।

(গ) প্রমাণ করো যে, $AD=BE=CF$।

::: sol
**(ক)** সমকোণের দুই বাহু সমান নিলেই ত্রিভুজটি সমকোণী সমদ্বিবাহু হয়। (এই অংশের $\triangle ABC$ আলাদা একটি ত্রিভুজ; প্রশ্নের সমবাহু $\triangle ABC$ নয়।)

::: fig চিত্র: $\angle B=90^\circ$ ও $AB=BC$ নিয়ে $\triangle ABC$ অঙ্কন
<svg viewBox="0 0 260 220" width="205" class="anim">
<polygon points="60.0,50.0 60.0,180.0 190.0,180.0" class="fillA s7"/>
<line x1="60.0" y1="180.0" x2="235.0" y2="180.0" class="arrow s1"/>
<text x="47.0" y="192.0" class="lbl s1" text-anchor="middle">B</text>
<text x="246.0" y="185.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 109.7 185.2 A 50.0 50.0 0 0 0 25.3 144.0" pathLength="1" class="arc draw s2"/>
<path d="M 92.9 133.0 A 50.0 50.0 0 0 0 77.9 141.7" pathLength="1" class="arc draw s3"/>
<path d="M 35.8 128.0 A 50.0 50.0 0 0 0 35.8 145.4" pathLength="1" class="arc draw s3"/>
<text x="117.0" y="195.0" class="lbl s2" text-anchor="middle">P</text>
<text x="98.0" y="133.7" class="lbl s3" text-anchor="middle">Q</text>
<text x="23.0" y="134.7" class="lbl s3" text-anchor="middle">R</text>
<path d="M 67.9 89.7 A 50.0 50.0 0 0 0 52.9 98.4" pathLength="1" class="arc draw s4"/>
<path d="M 67.1 98.4 A 50.0 50.0 0 0 0 52.1 89.7" pathLength="1" class="arc draw s4"/>
<text x="77.0" y="97.4" class="lbl s4" text-anchor="middle">T</text>
<line x1="60.0" y1="180.0" x2="60.0" y2="18.0" class="arrow s5"/>
<text x="48.0" y="20.0" class="lbl s5" text-anchor="middle">E</text>
<path d="M71.0 180.0 L71.0 169.0 L60.0 169.0" class="thin s5"/>
<path d="M 189.5 191.3 A 130.0 130.0 0 0 0 189.5 168.7" pathLength="1" class="arc draw s6"/>
<path d="M 71.3 50.5 A 130.0 130.0 0 0 0 48.7 50.5" pathLength="1" class="arc draw s6"/>
<text x="203.0" y="199.0" class="lbl s6" text-anchor="middle">C</text>
<text x="36.0" y="56.0" class="lbl s6" text-anchor="middle">A</text>
<line x1="60.0" y1="50.0" x2="190.0" y2="180.0" pathLength="1" class="hl draw s7"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. একটি রশ্মি $BD$ নিই। $B$ কে কেন্দ্র করে যেকোনো ব্যাসার্ধে একটি বড় চাপ আঁকি; এটি $BD$ কে $P$ বিন্দুতে কাটে।
2. একই ব্যাসার্ধে $P$ কে কেন্দ্র করে চাপটিকে $Q$ বিন্দুতে, তারপর $Q$ কে কেন্দ্র করে $R$ বিন্দুতে কাটি। এতে $\angle PBQ=60^\circ$ ও $\angle QBR=60^\circ$ হয়।
3. $Q$ ও $R$ কে কেন্দ্র করে সমান ব্যাসার্ধে দুটি চাপ আঁকি; এরা $T$ বিন্দুতে ছেদ করে। $B$ থেকে $T$ এর মধ্য দিয়ে $BE$ রশ্মি আঁকি। এটি $\angle QBR$ কে সমান দুই ভাগ করে।
4. $BD$ থেকে $BC$ এবং $BE$ থেকে $BA$ অংশ কাটি, যেন $BC=BA$ হয়।
5. $A,C$ যোগ করি। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**কেন ঠিক:** $\angle PBT=60^\circ+\dfrac{60^\circ}{2}=90^\circ$, তাই $\angle ABC=90^\circ$; আর অঙ্কন অনুসারে $AB=BC$।

**(খ)**

::: fig চিত্র: সমবাহু $\triangle ABC$ ও তার তিনটি মধ্যমা
<svg viewBox="0 0 260 220" width="205" class="anim">
<polygon points="130.0,37.8 45.0,185.0 215.0,185.0" class="fillA"/>
<text x="130.0" y="29.8" class="lbl" text-anchor="middle">A</text>
<text x="33.7" y="196.5" class="lbl" text-anchor="middle">B</text>
<text x="226.3" y="196.5" class="lbl" text-anchor="middle">C</text>
<line x1="130.0" y1="37.8" x2="130.0" y2="185.0" pathLength="1" class="hl draw s1"/>
<text x="130.0" y="203.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="45.0" y1="185.0" x2="172.5" y2="111.4" pathLength="1" class="aux draw s2"/>
<text x="185.5" y="111.4" class="lbl s2" text-anchor="middle">E</text>
<line x1="215.0" y1="185.0" x2="87.5" y2="111.4" pathLength="1" class="aux draw s3"/>
<text x="74.5" y="111.4" class="lbl s3" text-anchor="middle">F</text>
<line x1="87.5" y1="190.0" x2="87.5" y2="180.0" class="s1"/>
<line x1="172.5" y1="190.0" x2="172.5" y2="180.0" class="s1"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=BC=CA$; $AD$, $BE$, $CF$ মধ্যমা। দেখাতে হবে, $\angle A=\angle B=\angle C$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle ACD$-এ $AB=AC$ | $\triangle ABC$ সমবাহু |
| ২. $BD=CD$ | $AD$ মধ্যমা, $D$ মধ্যবিন্দু |
| ৩. $AD=AD$ | সাধারণ বাহু |
| ৪. $\therefore\triangle ABD\cong\triangle ACD$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৫. $\therefore\angle ABD=\angle ACD$, অর্থাৎ $\angle B=\angle C$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৬. একইভাবে $\triangle ACF\cong\triangle BCF$, তাই $\angle A=\angle B$ | $CA=CB$, $AF=BF$, $CF$ সাধারণ বাহু |
| ৭. $\therefore\angle A=\angle B=\angle C$ | ধাপ ৫ ও ৬ থেকে **(দেখানো হলো)** |

::: fig চিত্র: $\triangle BFC$ ও $\triangle CEB$ তুলনা করে $CF=BE$ পাওয়া যায়
<svg viewBox="0 0 260 220" width="195" class="anim">
<polygon points="130.0,37.8 45.0,185.0 215.0,185.0" class="fillA"/>
<text x="130.0" y="29.8" class="lbl" text-anchor="middle">A</text>
<text x="33.7" y="196.5" class="lbl" text-anchor="middle">B</text>
<text x="226.3" y="196.5" class="lbl" text-anchor="middle">C</text>
<line x1="130.0" y1="37.8" x2="130.0" y2="185.0" pathLength="1" class="aux draw s1"/>
<text x="130.0" y="203.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="45.0" y1="185.0" x2="172.5" y2="111.4" pathLength="1" class="hl draw s2"/>
<text x="185.5" y="111.4" class="lbl s2" text-anchor="middle">E</text>
<line x1="215.0" y1="185.0" x2="87.5" y2="111.4" pathLength="1" class="hl draw s3"/>
<text x="74.5" y="111.4" class="lbl s3" text-anchor="middle">F</text>
<line x1="69.6" y1="152.4" x2="60.9" y2="147.4" class="s4"/>
<line x1="71.6" y1="149.0" x2="62.9" y2="144.0" class="s4"/>
<line x1="188.4" y1="149.0" x2="197.1" y2="144.0" class="s4"/>
<line x1="190.4" y1="152.4" x2="199.1" y2="147.4" class="s4"/>
<path d="M 58.0 185.0 A 13.0 13.0 0 0 0 51.5 173.7" class="arc s5"/>
<path d="M 208.5 173.7 A 13.0 13.0 0 0 0 202.0 185.0" class="arc s5"/>
</svg>
:::

**(গ)** **বিশেষ নির্বচন:** সমবাহু $\triangle ABC$ এর $AD$, $BE$, $CF$ তিনটি মধ্যমা। প্রমাণ করতে হবে, $AD=BE=CF$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$, তাই $\dfrac12AB=\dfrac12AC$ | $\triangle ABC$ সমবাহু |
| ২. $\therefore BF=CE$ | $F$, $E$ যথাক্রমে $AB$, $AC$ এর মধ্যবিন্দু |
| ৩. $\triangle BFC$ ও $\triangle CEB$-এ $BF=CE$ | ধাপ ২ |
| ৪. $BC=CB$ | সাধারণ বাহু |
| ৫. অন্তর্ভুক্ত $\angle FBC$ = অন্তর্ভুক্ত $\angle ECB$ | (খ) থেকে $\angle B=\angle C$ |
| ৬. $\therefore\triangle BFC\cong\triangle CEB$, তাই $CF=BE$ | বাহু-কোণ-বাহু উপপাদ্য |

এবার একইভাবে $AD=BE$ দেখাই।

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $\triangle ABD$ ও $\triangle BAE$-এ $BD=AE$ | সমান বাহু $BC$ ও $AC$ এর অর্ধেক |
| ৮. $AB=BA$ এবং $\angle ABD=\angle BAE$ | সাধারণ বাহু; (খ) থেকে $\angle B=\angle A$ |
| ৯. $\therefore\triangle ABD\cong\triangle BAE$, তাই $AD=BE$ | বাহু-কোণ-বাহু উপপাদ্য |
| ১০. $\therefore AD=BE=CF$ | ধাপ ৬ ও ৯ থেকে **(প্রমাণিত)** |
:::
:::

::: tip মধ্যমা সমান দেখানোর কৌশল
যে দুটি মধ্যমা সমান দেখাতে হবে, প্রতিটিকে একটি করে ত্রিভুজের বাহু বানাও, যেখানে ত্রিভুজ দুটির একটি **সাধারণ বাহু** আছে। উপরে $BE$ ও $CF$ এর জন্য সেই সাধারণ বাহু $BC$।
:::
