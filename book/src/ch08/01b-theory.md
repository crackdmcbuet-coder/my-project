### উপপাদ্য ১৭: কেন্দ্র ও জ্যা-এর মধ্যবিন্দু

::: concept কাগজ ভাঁজ করে দেখো
গোল করে কাটা একটি কাগজে $AB$ জ্যা আঁকো। এমনভাবে ভাঁজ করো যেন $A$ গিয়ে $B$-এর ওপর পড়ে। ভাঁজের দাগটি $AB$-এর ঠিক মাঝখান দিয়ে যায়, $AB$-এর সঙ্গে সমকোণ করে, আর কেন্দ্র দিয়েও যায়। মধ্যবিন্দু, লম্ব ও কেন্দ্র: এই তিনটি একসঙ্গে থাকে। ব্যাস ভিন্ন জ্যা-এর বেলায় এর দুটি জানলে তৃতীয়টি পাওয়া যায়।
:::

::: formula উপপাদ্য ১৭
বৃত্তের কেন্দ্র এবং ব্যাস ভিন্ন কোনো জ্যা-এর মধ্যবিন্দুকে যে রেখাংশ যোগ করে, তা ওই জ্যা-এর ওপর **লম্ব**।
:::

::: fig চিত্র: $M$ মধ্যবিন্দু, দেখাতে হবে $OM\perp AB$
<svg viewBox="0 0 300 235" width="300" class="anim">
<polygon points="150.0,112.0 76.2,160.0 150.0,160.0" class="fillA s5"/>
<polygon points="150.0,112.0 223.8,160.0 150.0,160.0" class="fillB s5"/>
<circle cx="150.0" cy="112.0" r="88" pathLength="1" class="draw  s1"/>
<circle cx="150.0" cy="112.0" r="2.8" class="dot s1"/>
<text x="150.0" y="102.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="76.2" y1="160.0" x2="223.8" y2="160.0" pathLength="1" class="draw  s2"/>
<line x1="150.0" y1="112.0" x2="150.0" y2="160.0" pathLength="1" class="draw thick s3"/>
<circle cx="76.2" cy="160.0" r="2.8" class="dot s2"/>
<text x="64.5" y="172.6" class="lbl s2" text-anchor="middle">A</text>
<circle cx="223.8" cy="160.0" r="2.8" class="dot s2"/>
<text x="235.5" y="172.6" class="lbl s2" text-anchor="middle">B</text>
<circle cx="150.0" cy="160.0" r="2.8" class="dot s3"/>
<text x="150.0" y="178.0" class="lbl s3" text-anchor="middle">M</text>
<line x1="150.0" y1="112.0" x2="76.2" y2="160.0" pathLength="1" class="draw aux s4"/>
<line x1="150.0" y1="112.0" x2="223.8" y2="160.0" pathLength="1" class="draw aux s4"/>
<line x1="110.9" y1="165.0" x2="110.9" y2="155.0" class="hl s3"/>
<line x1="115.4" y1="165.0" x2="115.4" y2="155.0" class="hl s3"/>
<line x1="184.6" y1="165.0" x2="184.6" y2="155.0" class="hl s3"/>
<line x1="189.1" y1="165.0" x2="189.1" y2="155.0" class="hl s3"/>
<circle cx="180.1" cy="29.3" r="2.8" class="dot s1"/>
<text x="184.9" y="21.2" class="lbl s1" text-anchor="middle">C</text>
<path d="M160.0 160.0 L160.0 150.0 L150.0 150.0" class="thin s6"/>
<line x1="110.4" y1="131.8" x2="115.8" y2="140.2" class="hl s4"/>
<line x1="184.2" y1="140.2" x2="189.6" y2="131.8" class="hl s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তে $AB$ ব্যাস নয় এমন একটি জ্যা এবং $M$ তার মধ্যবিন্দু। $O, M$ যোগ করা হলো। প্রমাণ করতে হবে যে, $OM\perp AB$।

**অঙ্কন:** $O, A$ এবং $O, B$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OAM$ ও $\triangle OBM$-এ $AM=BM$ | $M$, $AB$-এর মধ্যবিন্দু |
| ২. $OA=OB$ | একই বৃত্তের ব্যাসার্ধ |
| ৩. $OM=OM$ | সাধারণ বাহু |
| ৪. $\therefore \triangle OAM\cong\triangle OBM$ | বাহু-বাহু-বাহু সর্বসমতা |
| ৫. $\therefore \angle OMA=\angle OMB$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৬. $\angle OMA+\angle OMB=180^\circ$ | $AB$ সরলরেখার $M$ বিন্দুতে রৈখিক যুগল কোণ |
| ৭. $\therefore \angle OMA=\angle OMB=90^\circ$ | ধাপ ৫ ও ৬ |
| ৮. অতএব, $OM\perp AB$ | **(প্রমাণিত)** |

::: tip "ব্যাস ভিন্ন" কথাটি কেন লাগে?
$AB$ ব্যাস হলে তার মধ্যবিন্দু $M$ আর কেন্দ্র $O$ একই বিন্দু হয়ে যায়। তখন $OM$ বলে কোনো রেখাংশই থাকে না, তাই লম্ব হওয়ার প্রশ্নও ওঠে না। পরীক্ষায় উপপাদ্যের বর্ণনায় এই শর্তটি অবশ্যই লিখবে।
:::

### অনুসিদ্ধান্ত ১: লম্বদ্বিখণ্ডক কেন্দ্রগামী

::: formula অনুসিদ্ধান্ত ১
বৃত্তের যেকোনো জ্যা-এর **লম্বদ্বিখণ্ডক কেন্দ্র দিয়ে যায়**।
:::

::: fig চিত্র: $AB$-এর লম্বদ্বিখণ্ডক $PQ$ কেন্দ্র $O$ দিয়ে যায়
<svg viewBox="0 0 300 250" width="300" class="anim">
<circle cx="150.0" cy="125.0" r="85" pathLength="1" class="draw  s1"/>
<line x1="68.3" y1="148.5" x2="197.5" y2="195.5" pathLength="1" class="draw  s2"/>
<circle cx="68.3" cy="148.5" r="2.8" class="dot s2"/>
<text x="54.9" y="157.3" class="lbl s2" text-anchor="middle">A</text>
<circle cx="197.5" cy="195.5" r="2.8" class="dot s2"/>
<text x="205.3" y="212.1" class="lbl s2" text-anchor="middle">B</text>
<circle cx="132.9" cy="172.0" r="2.8" class="dot s3"/>
<line x1="96.8" y1="164.2" x2="100.2" y2="154.8" class="hl s3"/>
<line x1="101.0" y1="165.7" x2="104.4" y2="156.3" class="hl s3"/>
<line x1="161.4" y1="187.7" x2="164.8" y2="178.3" class="hl s3"/>
<line x1="165.6" y1="189.2" x2="169.0" y2="179.8" class="hl s3"/>
<text x="117.9" y="185.0" class="lbl s3" text-anchor="middle">M</text>
<line x1="111.7" y1="230.2" x2="188.3" y2="19.8" pathLength="1" class="draw aux s4"/>
<path d="M142.3 175.4 L145.7 166.0 L136.3 162.6" class="thin s4"/>
<text x="98.7" y="232.2" class="lbl s4" text-anchor="middle">P</text>
<text x="201.3" y="27.8" class="lbl s4" text-anchor="middle">Q</text>
<circle cx="150.0" cy="125.0" r="2.8" class="dot s5"/>
<text x="159.0" y="135.0" class="lbl s5" text-anchor="start">O</text>
</svg>
:::

**প্রমাণ:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ একটি জ্যা এবং $M$ তার মধ্যবিন্দু।

- **$AB$ ব্যাস না হলে:** উপপাদ্য ১৭ অনুযায়ী $OM\perp AB$। কিন্তু $M$ বিন্দুতে $AB$-এর ওপর একটিমাত্র লম্ব আঁকা যায়। তাই $AB$-এর লম্বদ্বিখণ্ডক আর $OM$ রেখা একই, অর্থাৎ লম্বদ্বিখণ্ডকটি $O$ দিয়ে যায়।
- **$AB$ ব্যাস হলে:** মধ্যবিন্দু $M$ নিজেই কেন্দ্র $O$, তাই লম্বদ্বিখণ্ডক $O$ দিয়েই যায়। **(প্রমাণিত)**

::: tip হারানো কেন্দ্র খুঁজে বের করা
একটি চুড়ির কেন্দ্র জানা নেই? সমান্তরাল নয় এমন দুটি জ্যা এঁকে তাদের লম্বদ্বিখণ্ডক আঁকো। দুটিই কেন্দ্র দিয়ে যায়, তাই তাদের ছেদবিন্দুই কেন্দ্র। ৮.৫ অংশের সম্পাদ্য ৬ ঠিক এই বুদ্ধিতে চলে।
:::

### অনুসিদ্ধান্ত ২: সরলরেখা ও বৃত্তের ছেদবিন্দু

::: formula অনুসিদ্ধান্ত ২
কোনো সরলরেখা একটি বৃত্তকে **দুইয়ের অধিক বিন্দুতে** ছেদ করতে পারে না।
:::

::: fig চিত্র: $l$ রেখায় $OA=OB=r$; রেখার অন্য কোনো বিন্দু $C$ থেকে $O$-এর দূরত্ব $r$ নয়
<svg viewBox="0 0 360 225" width="360" class="anim">
<circle cx="140.0" cy="98.0" r="80" pathLength="1" class="draw  s1"/>
<circle cx="140.0" cy="98.0" r="2.8" class="dot s1"/>
<text x="140.0" y="88.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="25.0" y1="140.0" x2="335.0" y2="140.0" pathLength="1" class="draw  s2"/>
<text x="345.0" y="145.0" class="lbl s2" text-anchor="middle">l</text>
<circle cx="71.9" cy="140.0" r="2.8" class="dot s2"/>
<circle cx="208.1" cy="140.0" r="2.8" class="dot s2"/>
<text x="63.9" y="159.0" class="lbl s2" text-anchor="middle">A</text>
<text x="217.1" y="159.0" class="lbl s2" text-anchor="middle">B</text>
<line x1="140.0" y1="98.0" x2="71.9" y2="140.0" pathLength="1" class="draw aux s3"/>
<line x1="140.0" y1="98.0" x2="208.1" y2="140.0" pathLength="1" class="draw aux s3"/>
<line x1="140.0" y1="98.0" x2="140.0" y2="140.0" pathLength="1" class="draw thick s4"/>
<path d="M150.0 140.0 L150.0 130.0 L140.0 130.0" class="thin s4"/>
<text x="140.0" y="159.0" class="lbl s4" text-anchor="middle">M</text>
<circle cx="272.0" cy="140.0" r="2.8" class="dot s5"/>
<text x="272.0" y="159.0" class="lbl s5" text-anchor="middle">C</text>
<line x1="140.0" y1="98.0" x2="272.0" y2="140.0" class="dash hl s5"/>
<text x="232.0" y="107.0" class="num tB s5" text-anchor="start">OC ≠ r</text>
</svg>
:::

**প্রমাণ (অসম্ভবতা দেখিয়ে):** ধরি, $l$ সরলরেখা $O$ কেন্দ্রবিশিষ্ট বৃত্তকে তিনটি ভিন্ন বিন্দু $A$, $B$, $C$-তে ছেদ করে।

- **$O$, $l$-এর ওপর না থাকলে:** $AB$ ও $AC$ দুটিই ব্যাস ভিন্ন জ্যা। $AB$-এর মধ্যবিন্দু $M$ এবং $AC$-এর মধ্যবিন্দু $N$ হলে উপপাদ্য ১৭ থেকে $OM\perp l$ এবং $ON\perp l$। কিন্তু $O$ থেকে $l$-এর ওপর একটিমাত্র লম্ব আঁকা যায়, তাই $M$ ও $N$ একই বিন্দু। তাহলে
  $$AB=2AM=2AN=AC$$
  এবং $B$, $C$ দুটিই $A$ থেকে একই দিকে ($M$-এর দিকে)। সুতরাং $B$ ও $C$ একই বিন্দু, যা ধরে নেওয়া কথার বিরোধী।
- **$O$, $l$-এর ওপর থাকলে:** $l$ রেখায় $O$ থেকে $r$ দূরত্বে ঠিক দুটি বিন্দু আছে, $O$-এর দুই পাশে একটি করে। তাই তৃতীয় ছেদবিন্দু অসম্ভব।

অতএব, সরলরেখা বৃত্তকে দুইয়ের বেশি বিন্দুতে ছেদ করতে পারে না। **(প্রমাণিত)**

### উপপাদ্য ১৭-এর বিপরীত

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৫৪)
প্রমাণ করো যে, বৃত্তের কেন্দ্র থেকে ব্যাস ভিন্ন কোনো জ্যা-এর ওপর অঙ্কিত লম্ব ওই জ্যাকে সমদ্বিখণ্ডিত করে।

::: sol
**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ ব্যাস ভিন্ন একটি জ্যা এবং $OM\perp AB$। প্রমাণ করতে হবে যে, $AM=BM$।

**অঙ্কন:** $O, A$ এবং $O, B$ যোগ করি।

::: fig চিত্র: $OM\perp AB$, দেখাতে হবে $AM=BM$
<svg viewBox="0 0 300 235" width="300" class="anim">
<polygon points="150.0,112.0 76.2,160.0 150.0,160.0" class="fillA s5"/>
<polygon points="150.0,112.0 223.8,160.0 150.0,160.0" class="fillB s5"/>
<circle cx="150.0" cy="112.0" r="88" pathLength="1" class="draw  s1"/>
<circle cx="150.0" cy="112.0" r="2.8" class="dot s1"/>
<text x="150.0" y="102.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="76.2" y1="160.0" x2="223.8" y2="160.0" pathLength="1" class="draw  s2"/>
<line x1="150.0" y1="112.0" x2="150.0" y2="160.0" pathLength="1" class="draw thick s3"/>
<circle cx="76.2" cy="160.0" r="2.8" class="dot s2"/>
<text x="64.5" y="172.6" class="lbl s2" text-anchor="middle">A</text>
<circle cx="223.8" cy="160.0" r="2.8" class="dot s2"/>
<text x="235.5" y="172.6" class="lbl s2" text-anchor="middle">B</text>
<circle cx="150.0" cy="160.0" r="2.8" class="dot s3"/>
<text x="150.0" y="178.0" class="lbl s3" text-anchor="middle">M</text>
<line x1="150.0" y1="112.0" x2="76.2" y2="160.0" pathLength="1" class="draw aux s4"/>
<line x1="150.0" y1="112.0" x2="223.8" y2="160.0" pathLength="1" class="draw aux s4"/>
<path d="M160.0 160.0 L160.0 150.0 L150.0 150.0" class="thin s3"/>
<line x1="110.9" y1="165.0" x2="110.9" y2="155.0" class="hl s6"/>
<line x1="115.4" y1="165.0" x2="115.4" y2="155.0" class="hl s6"/>
<line x1="184.6" y1="165.0" x2="184.6" y2="155.0" class="hl s6"/>
<line x1="189.1" y1="165.0" x2="189.1" y2="155.0" class="hl s6"/>
<line x1="110.4" y1="131.8" x2="115.8" y2="140.2" class="hl s4"/>
<line x1="184.2" y1="140.2" x2="189.6" y2="131.8" class="hl s4"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OMA=\angle OMB=90^\circ$ | $OM\perp AB$ (দেওয়া আছে) |
| ২. $\triangle OAM$ ও $\triangle OBM$ সমকোণী ত্রিভুজে অতিভুজ $OA$ = অতিভুজ $OB$ | একই বৃত্তের ব্যাসার্ধ |
| ৩. $OM=OM$ | সাধারণ বাহু |
| ৪. $\therefore \triangle OAM\cong\triangle OBM$ | অতিভুজ-বাহু সর্বসমতা |
| ৫. $\therefore AM=BM$, অর্থাৎ $OM$, $AB$-কে সমদ্বিখণ্ডিত করে | অনুরূপ বাহু **(প্রমাণিত)** |
:::
:::

::: compare উপপাদ্য ১৭, তার বিপরীত ও অনুসিদ্ধান্ত ১
| | কী দেওয়া আছে | কী পাওয়া যায় | সর্বসমতা |
|---|---|---|---|
| উপপাদ্য ১৭ | $M$ মধ্যবিন্দু | $OM\perp AB$ | বাহু-বাহু-বাহু |
| বিপরীত উপপাদ্য | $OM\perp AB$ | $AM=BM$ | অতিভুজ-বাহু |
| অনুসিদ্ধান্ত ১ | মধ্যবিন্দুতে লম্ব | রেখাটি $O$ দিয়ে যায় | উপপাদ্য ১৭ থেকে |
:::

### জ্যা, ব্যাসার্ধ ও দূরত্বের হিসাব

কেন্দ্র থেকে জ্যা-এর ওপর আঁকা লম্বের দৈর্ঘ্যই **কেন্দ্র থেকে জ্যা-এর দূরত্ব**। লম্বটি জ্যাকে সমান দুই ভাগ করে, তাই একটি সমকোণী ত্রিভুজ তৈরি হয়। সেখানে পিথাগোরাসের উপপাদ্য খাটালেই বৃত্তের জ্যা-এর অধিকাংশ সংখ্যার অঙ্ক হয়ে যায়।

::: fig চিত্র: সমকোণী $\triangle OAM$; অতিভুজ $r$, দুই বাহু $d$ ও $\dfrac{AB}{2}$
<svg viewBox="0 0 300 225" width="300" class="anim">
<polygon points="150.0,105.0 78.0,159.0 150.0,159.0" class="fillA s4"/>
<circle cx="150.0" cy="105.0" r="90" pathLength="1" class="draw  s1"/>
<circle cx="150.0" cy="105.0" r="2.8" class="dot s1"/>
<text x="150.0" y="95.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="78.0" y1="159.0" x2="222.0" y2="159.0" pathLength="1" class="draw  s2"/>
<circle cx="78.0" cy="159.0" r="2.8" class="dot s2"/>
<circle cx="222.0" cy="159.0" r="2.8" class="dot s2"/>
<text x="66.8" y="172.4" class="lbl s2" text-anchor="middle">A</text>
<text x="233.2" y="172.4" class="lbl s2" text-anchor="middle">B</text>
<line x1="150.0" y1="105.0" x2="150.0" y2="159.0" pathLength="1" class="draw hl s3"/>
<path d="M160.0 159.0 L160.0 149.0 L150.0 149.0" class="thin s3"/>
<text x="150.0" y="177.0" class="lbl s3" text-anchor="middle">M</text>
<line x1="150.0" y1="105.0" x2="78.0" y2="159.0" pathLength="1" class="draw aux s4"/>
<text x="103.0" y="127.0" class="lbl tA s4" text-anchor="middle">r</text>
<text x="160.0" y="138.0" class="lbl tB s3" text-anchor="start">d</text>
</svg>
:::

::: formula ব্যাসার্ধ, দূরত্ব ও জ্যা-এর সম্পর্ক
ব্যাসার্ধ $r$, কেন্দ্র থেকে জ্যা-এর দূরত্ব $d$ হলে, সমকোণী $\triangle OAM$ থেকে

$$r^2=d^2+\left(\frac{AB}{2}\right)^2 \qquad\Rightarrow\qquad AB=2\sqrt{r^2-d^2}$$
:::

::: steps জ্যা-এর অঙ্ক করার ধাপ
1. **লম্ব টানো:** কেন্দ্র $O$ থেকে জ্যা-এর ওপর $OM$ লম্ব আঁকো।
2. **অর্ধেক করো:** $AM=\dfrac12 AB$ লেখো (উপপাদ্য ১৭-এর বিপরীত)।
3. **ব্যাসার্ধ যোগ করো:** $OA=r$ টেনে সমকোণী ত্রিভুজ বানাও, অতিভুজ $OA$।
4. **পিথাগোরাস খাটাও:** $r^2=d^2+AM^2$ থেকে অজানাটি বের করো।
:::

::: example উদাহরণ (নিজস্ব) ২: দূরত্ব, জ্যা ও ব্যাসার্ধ নির্ণয়
(ক) ব্যাসার্ধ $13$ সেমি, জ্যা $24$ সেমি; কেন্দ্র থেকে জ্যা-এর দূরত্ব কত?

(খ) ব্যাসার্ধ $10$ সেমি, কেন্দ্র থেকে জ্যা-এর দূরত্ব $6$ সেমি; জ্যা-এর দৈর্ঘ্য কত?

(গ) $16$ সেমি দীর্ঘ জ্যা কেন্দ্র থেকে $15$ সেমি দূরে; বৃত্তের ব্যাস কত?

::: sol
**(ক)** জ্যা-এর অর্ধেক $=\dfrac{24}{2}=12$ সেমি।
$$\begin{aligned}
d^2 &= r^2-12^2 = 13^2-12^2 \\
&= 169-144 = 25 \\
\therefore d &= 5
\end{aligned}$$
**(খ)** জ্যা-এর অর্ধেক $a$ সেমি হলে
$$\begin{aligned}
a^2 &= 10^2-6^2 = 100-36 = 64 \\
\therefore a &= 8
\end{aligned}$$
জ্যা-এর দৈর্ঘ্য $=2a=2\times 8=16$ সেমি।

**(গ)** জ্যা-এর অর্ধেক $=8$ সেমি।
$$\begin{aligned}
r^2 &= 15^2+8^2 = 225+64 = 289 \\
\therefore r &= 17
\end{aligned}$$
ব্যাস $=2r=2\times 17=34$ সেমি।

**উত্তর:** (ক) $5$ সেমি, (খ) $16$ সেমি, (গ) $34$ সেমি
:::
:::

::: warn
পিথাগোরাসে **পুরো জ্যা** বসিয়ে ফেলা সবচেয়ে সাধারণ ভুল। (ক)-তে $13^2-24^2$ লিখলে ঋণাত্মক সংখ্যা আসে, অর্থাৎ অর্ধেক করতে ভুলে গেছ। আর প্রশ্নে *ব্যাস* দেওয়া থাকলে আগে তাকে $2$ দিয়ে ভাগ করে ব্যাসার্ধ বের করো।
:::

::: example উদাহরণ (নিজস্ব) ৩: দুটি সমান্তরাল জ্যা
$13$ সেমি ব্যাসার্ধের বৃত্তে $24$ সেমি ও $10$ সেমি দীর্ঘ দুটি জ্যা পরস্পর সমান্তরাল। জ্যা দুটির মধ্যবর্তী দূরত্ব কত?

::: sol
::: fig চিত্র: বাঁয়ে জ্যা দুটি কেন্দ্রের বিপরীত পাশে, ডানে একই পাশে
<svg viewBox="0 0 460 235" width="440" class="anim">
<circle cx="115.0" cy="105.0" r="78" pathLength="1" class="draw  s1"/>
<line x1="43.0" y1="135.0" x2="187.0" y2="135.0" pathLength="1" class="draw  s2"/>
<line x1="85.0" y1="33.0" x2="145.0" y2="33.0" pathLength="1" class="draw  s2"/>
<text x="30.0" y="142.0" class="lbl s2" text-anchor="middle">A</text>
<text x="200.0" y="142.0" class="lbl s2" text-anchor="middle">B</text>
<text x="73.0" y="33.0" class="lbl s2" text-anchor="middle">C</text>
<text x="157.0" y="33.0" class="lbl s2" text-anchor="middle">D</text>
<line x1="115.0" y1="105.0" x2="115.0" y2="135.0" pathLength="1" class="draw hl s3"/>
<line x1="115.0" y1="105.0" x2="115.0" y2="33.0" pathLength="1" class="draw aux s3"/>
<circle cx="115.0" cy="105.0" r="2.8" class="dot s1"/>
<text x="103.0" y="103.0" class="lbl s1" text-anchor="middle">O</text>
<path d="M123.0 135.0 L123.0 127.0 L115.0 127.0" class="thin s3"/>
<path d="M123.0 33.0 L123.0 41.0 L115.0 41.0" class="thin s3"/>
<text x="105.0" y="152.0" class="lbl s3" text-anchor="middle">E</text>
<text x="115.0" y="20.0" class="lbl s3" text-anchor="middle">F</text>
<circle cx="345.0" cy="105.0" r="78" pathLength="1" class="draw  s4"/>
<line x1="273.0" y1="135.0" x2="417.0" y2="135.0" pathLength="1" class="draw  s5"/>
<line x1="315.0" y1="177.0" x2="375.0" y2="177.0" pathLength="1" class="draw  s5"/>
<text x="260.0" y="142.0" class="lbl s5" text-anchor="middle">A</text>
<text x="430.0" y="142.0" class="lbl s5" text-anchor="middle">B</text>
<text x="303.0" y="190.0" class="lbl s5" text-anchor="middle">C</text>
<text x="387.0" y="190.0" class="lbl s5" text-anchor="middle">D</text>
<line x1="345.0" y1="105.0" x2="345.0" y2="135.0" pathLength="1" class="draw hl s6"/>
<line x1="345.0" y1="135.0" x2="345.0" y2="177.0" pathLength="1" class="draw aux s6"/>
<circle cx="345.0" cy="105.0" r="2.8" class="dot s4"/>
<text x="333.0" y="103.0" class="lbl s4" text-anchor="middle">O</text>
<path d="M353.0 135.0 L353.0 127.0 L345.0 127.0" class="thin s6"/>
<path d="M353.0 177.0 L353.0 169.0 L345.0 169.0" class="thin s6"/>
<text x="335.0" y="131.0" class="lbl s6" text-anchor="middle">E</text>
<text x="345.0" y="200.0" class="lbl s6" text-anchor="middle">F</text>
<text x="115.0" y="226.0" class="bn s3" text-anchor="middle">5 + 12 = 17 সেমি</text>
<text x="345.0" y="226.0" class="bn s7" text-anchor="middle">12 − 5 = 7 সেমি</text>
</svg>
:::

$O$ থেকে $AB=24$ ও $CD=10$ জ্যা-এর ওপর যথাক্রমে $OE$ ও $OF$ লম্ব। তাহলে $AE=12$, $CF=5$।
$$\begin{aligned}
OE &= \sqrt{13^2-12^2}=\sqrt{25}=5 \\
OF &= \sqrt{13^2-5^2}=\sqrt{144}=12
\end{aligned}$$
$AB\parallel CD$ বলে $O$, $E$, $F$ একই সরলরেখায় থাকে। এখন দুটি অবস্থা সম্ভব:

- জ্যা দুটি কেন্দ্রের **বিপরীত পাশে** থাকলে দূরত্ব $=OE+OF=5+12=17$ সেমি।
- জ্যা দুটি কেন্দ্রের **একই পাশে** থাকলে দূরত্ব $=OF-OE=12-5=7$ সেমি।

**উত্তর:** $17$ সেমি অথবা $7$ সেমি
:::
:::
