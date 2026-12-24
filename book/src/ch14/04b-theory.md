### উপপাদ্য ৩৩

উপপাদ্য ৩২-এর বিপরীত প্রতিজ্ঞাটিও সত্য: বাহু সমানুপাতিক হলে কোণ সমান হয়। বর্গ-রম্বসের উদাহরণে দেখেছ, চতুর্ভুজে এটি খাটে না; এটি ত্রিভুজের নিজস্ব ধর্ম।

::: formula উপপাদ্য ৩৩
দুটি ত্রিভুজের বাহুগুলো সমানুপাতিক হলে অনুরূপ বাহুর বিপরীত কোণগুলো পরস্পর সমান।
:::

**মূল ভাবনা:** এবার কোণ জানা নেই, তাই $\triangle APQ$ ও $\triangle DEF$-কে বাহু-কোণ-বাহু দিয়ে শুরুতেই সর্বসম বলা যায় না। আগে দেখাই $PQ \parallel BC$, সেখান থেকে $PQ=EF$, তারপর বাহু-বাহু-বাহু।

::: fig চিত্র: উপপাদ্য ৩৩ — $AP=DE$, $AQ=DF$; প্রমাণে পাওয়া যায় $PQ=EF$
<svg viewBox="0 0 580 235" width="520" class="anim">
<polygon points="130,34 40,206 310,206" pathLength="1" class="draw s1"/>
<text x="130" y="24" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="222" class="lbl s1" text-anchor="middle">B</text>
<text x="322" y="222" class="lbl s1" text-anchor="middle">C</text>
<polygon points="430,80 371.5,191.8 547,191.8" pathLength="1" class="draw s2"/>
<text x="430" y="70" class="lbl s2" text-anchor="middle">D</text>
<text x="360" y="208" class="lbl s2" text-anchor="middle">E</text>
<text x="559" y="208" class="lbl s2" text-anchor="middle">F</text>
<circle cx="71.5" cy="145.8" r="2.5" class="dot s3"/>
<circle cx="247" cy="145.8" r="2.5" class="dot s4"/>
<text x="58" y="146" class="lbl s3" text-anchor="middle">P</text>
<text x="261" y="146" class="lbl s4" text-anchor="middle">Q</text>
<path d="M95.5 87.1 L106.1 92.7 M395.5 133.1 L406.1 138.7" class="s3"/>
<path d="M182.5 92.5 L190.8 83.8 M186.2 96.0 L194.5 87.3 M482.5 138.5 L490.8 129.8 M486.2 142.0 L494.5 133.3" class="s4"/>
<line x1="71.5" y1="145.8" x2="247" y2="145.8" pathLength="1" class="aux draw s5"/>
<path d="M 48.3 190.1 A 18 18 0 0 1 58.0 206.0" class="thin sA s6"/>
<path d="M 79.8 129.9 A 18 18 0 0 1 89.5 145.8" class="thin sA s6"/>
<path d="M 297.0 193.6 A 18 18 0 0 0 292.0 206.0" class="thin sC s6"/>
<path d="M 234.0 133.4 A 18 18 0 0 0 229.0 145.8" class="thin sC s6"/>
<path d="M154.2 151.8 V139.8 M159.2 151.8 V139.8 M164.2 151.8 V139.8 M454.2 197.8 V185.8 M459.2 197.8 V185.8 M464.2 197.8 V185.8" class="hl s7"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$। প্রমাণ করতে হবে, $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$।

**অঙ্কন:** অনুরূপ বাহুর প্রতিটি জোড়া অসমান ধরি। $AB$ বাহুতে $P$ এবং $AC$ বাহুতে $Q$ বিন্দু নিই, যেন $AP=DE$ এবং $AQ=DF$ হয়। $P, Q$ যোগ করি।

**প্রমাণ:** প্রথমে দেখাই $\triangle ABC$ ও $\triangle APQ$ সদৃশকোণী।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{AB}{DE}=\dfrac{AC}{DF}$, সুতরাং $\dfrac{AB}{AP}=\dfrac{AC}{AQ}$ | কল্পনা; $AP=DE$, $AQ=DF$ |
| ২. $\therefore PQ \parallel BC$ | উপপাদ্য ২৯ |
| ৩. $\angle ABC=\angle APQ$ এবং $\angle ACB=\angle AQP$ | $AB$ ও $AC$ ছেদকের অনুরূপ কোণ |
| ৪. $\therefore \triangle ABC$ ও $\triangle APQ$ সদৃশকোণী | $\angle A$ সাধারণ কোণ |

এবার দেখাই $PQ=EF$, আর সেখান থেকে সর্বসমতা।

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $\therefore \dfrac{AB}{AP}=\dfrac{BC}{PQ}$, অর্থাৎ $\dfrac{AB}{DE}=\dfrac{BC}{PQ}$ | উপপাদ্য ৩২; $AP=DE$ |
| ৬. কিন্তু $\dfrac{AB}{DE}=\dfrac{BC}{EF}$ | কল্পনা |
| ৭. $\therefore \dfrac{BC}{EF}=\dfrac{BC}{PQ}$, অর্থাৎ $EF=PQ$ | ধাপ ৫ ও ৬ |
| ৮. $\therefore \triangle APQ \cong \triangle DEF$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৯. $\angle PAQ=\angle EDF$, $\angle APQ=\angle DEF$, $\angle AQP=\angle DFE$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ১০. $\therefore \angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$ | ধাপ ৩ ও ৯ — **(প্রমাণিত)** |

অনুরূপ বাহু সমান হলে (অনুপাত $1$) সরাসরি বাহু-বাহু-বাহু উপপাদ্যেই ত্রিভুজ দুটি সর্বসম, তাই কোণগুলোও সমান।

::: example উদাহরণ (নিজস্ব): বাহু থেকে কোণ
$\triangle ABC$-এ $AB=3$, $BC=5$, $CA=7$ সেমি এবং $\angle B=120^\circ$। $\triangle DEF$-এ $DE=4.5$, $EF=7.5$, $FD=10.5$ সেমি। $\triangle DEF$-এর কোন কোণ $120^\circ$?

::: sol
ছোট থেকে বড় ক্রমে বাহু মিলিয়ে অনুপাত নিই:

$$\frac{AB}{DE}=\frac{3}{4.5}=\frac23,\qquad \frac{BC}{EF}=\frac{5}{7.5}=\frac23,\qquad \frac{CA}{FD}=\frac{7}{10.5}=\frac23$$

তিনটি অনুপাত সমান, তাই উপপাদ্য ৩৩ অনুসারে অনুরূপ বাহুর বিপরীত কোণ সমান। $\angle B$-এর বিপরীত বাহু $CA$; তার অনুরূপ $FD$; আর $FD$-এর বিপরীত কোণ $\angle E$।

**উত্তর:** $\angle E=\angle B=120^\circ$।
:::
:::

::: tip
দুই ত্রিভুজের শুধু বাহু দেওয়া থাকলে আগে বাহুগুলো ছোট থেকে বড় ক্রমে সাজাও, তারপর একই স্থানের বাহুর অনুপাত নাও। **তিনটি** অনুপাতই সমান হতে হবে; দুটি মিললেই হবে না।
:::

### দুই উপপাদ্য একসঙ্গে

::: compare উপপাদ্য ৩২ বনাম উপপাদ্য ৩৩
| বিষয় | উপপাদ্য ৩২ | উপপাদ্য ৩৩ |
|---|---|---|
| দেওয়া থাকে | তিন জোড়া কোণ সমান | তিন জোড়া বাহু সমানুপাতিক |
| প্রমাণিত হয় | বাহু সমানুপাতিক | কোণ সমান |
| $PQ \parallel BC$ আসে | অনুরূপ কোণ সমান বলে | উপপাদ্য ২৯ থেকে |
| সর্বসমতার শর্ত | বাহু-কোণ-বাহু | বাহু-বাহু-বাহু |
| কাজে লাগে | অজানা বাহু বের করতে | অজানা কোণ বের করতে |
:::

::: tree দুটি ত্রিভুজ সদৃশ কি না চেনার উপায়
- **ত্রিভুজের সদৃশতা**
  - **কোণ দিয়ে** — দুই জোড়া কোণ সমান হলেই যথেষ্ট (উপপাদ্য ৩২)
  - **তিন বাহু দিয়ে** — $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ (উপপাদ্য ৩৩)
  - **দুই বাহু ও মাঝের কোণ দিয়ে** — $\angle A=\angle D$ এবং $\dfrac{AB}{DE}=\dfrac{AC}{DF}$ (উপপাদ্য ৩৪, পরের অংশে)
:::
