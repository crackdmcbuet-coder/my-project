### সদৃশ ত্রিভুজের ক্ষেত্রফলের অনুপাত

::: concept বাহু $2$ গুণ হলে ক্ষেত্রফল $4$ গুণ
ছোট ত্রিভুজের ভূমি $1$ একক, বড় ত্রিভুজের $2$ একক, আকৃতি এক। বড় ত্রিভুজের বাহুগুলোর মধ্যবিন্দু যোগ করলে দেখা যায়, তার ভিতরে ছোট ত্রিভুজটি ঠিক $4$ বার ধরে। হিসাবেও তাই: ভূমি $2$ গুণ, উচ্চতাও $2$ গুণ, ফলে ক্ষেত্রফল $2\times2=4$ গুণ।
:::

::: fig চিত্র: বাহুর অনুপাত $1:2$, ক্ষেত্রফলের অনুপাত $1:4$ (নিচের সংখ্যা ভূমির দৈর্ঘ্য, ভিতরের সংখ্যা টুকরোর ক্রমিক নম্বর)
<svg viewBox="0 0 410 220" width="380" class="anim">
<polygon points="70,100 30,180 130,180" class="fillA"/>
<polygon points="260,20 220,100 320,100" class="fillA s2"/>
<polygon points="220,100 180,180 280,180" class="fillA s3"/>
<polygon points="320,100 280,180 380,180" class="fillA s4"/>
<polygon points="220,100 320,100 280,180" class="fillB s5"/>
<polygon points="260,20 180,180 380,180"/>
<text x="80" y="199" class="num" text-anchor="middle">1</text>
<text x="280" y="206" class="num" text-anchor="middle">2</text>
<text x="77" y="160" class="num" text-anchor="middle">1</text>
<text x="267" y="80" class="num s2" text-anchor="middle">1</text>
<text x="227" y="160" class="num s3" text-anchor="middle">2</text>
<text x="327" y="160" class="num s4" text-anchor="middle">3</text>
<text x="273" y="126" class="num s5" text-anchor="middle">4</text>
</svg>
:::

| বাহুর অনুপাত (ছোট : বড়) | $1:2$ | $1:3$ | $2:3$ | $1:10$ |
|---|---|---|---|---|
| **ক্ষেত্রফলের অনুপাত** | $1:4$ | $1:9$ | $4:9$ | $1:100$ |

::: formula উপপাদ্য ৩৫ (সদৃশ ত্রিভুজের ক্ষেত্রফল)
দুইটি সদৃশ ত্রিভুজের ক্ষেত্রফলের অনুপাত তাদের যেকোনো দুই অনুরূপ বাহুর উপর আঁকা বর্গক্ষেত্রের ক্ষেত্রফলের অনুপাতের সমান।

$$\frac{\triangle ABC}{\triangle DEF}=\frac{BC^2}{EF^2}=\frac{AB^2}{DE^2}=\frac{AC^2}{DF^2}$$

এখানে ভগ্নাংশের $\triangle ABC$ মানে $\triangle ABC$-এর **ক্ষেত্রফল**। শর্ত: ত্রিভুজ দুইটি সদৃশ এবং বাহু দুইটি অনুরূপ হতে হবে।
:::

::: fig চিত্র: $BC:EF=3:2$ হলে ত্রিভুজ দুইটির অনুপাত $9:4$, বাহুর উপর বর্গ দুইটির অনুপাতও $9:4$
<svg viewBox="0 0 420 265" width="400" class="anim">
<polygon points="78,22 30,130 150,130" class="fillA"/>
<line x1="62" y1="58" x2="102" y2="58" class="thin s1"/>
<line x1="46" y1="94" x2="70" y2="130" class="thin s1"/>
<line x1="126" y1="94" x2="110" y2="130" class="thin s1"/>
<line x1="46" y1="94" x2="126" y2="94" class="thin s1"/>
<line x1="62" y1="58" x2="110" y2="130" class="thin s1"/>
<line x1="102" y1="58" x2="70" y2="130" class="thin s1"/>
<rect x="30" y="130" width="120" height="120" class="fillB"/>
<line x1="70" y1="130" x2="70" y2="250" class="thin s2"/>
<line x1="30" y1="170" x2="150" y2="170" class="thin s2"/>
<line x1="110" y1="130" x2="110" y2="250" class="thin s2"/>
<line x1="30" y1="210" x2="150" y2="210" class="thin s2"/>
<text x="78" y="14" class="lbl" text-anchor="middle">A</text>
<text x="18" y="134" class="lbl" text-anchor="middle">B</text>
<text x="162" y="134" class="lbl" text-anchor="middle">C</text>
<polygon points="282,58 250,130 330,130" class="fillA"/>
<line x1="266" y1="94" x2="306" y2="94" class="thin s1"/>
<line x1="266" y1="94" x2="290" y2="130" class="thin s1"/>
<line x1="306" y1="94" x2="290" y2="130" class="thin s1"/>
<rect x="250" y="130" width="80" height="80" class="fillB"/>
<line x1="290" y1="130" x2="290" y2="210" class="thin s2"/>
<line x1="250" y1="170" x2="330" y2="170" class="thin s2"/>
<text x="282" y="50" class="lbl" text-anchor="middle">D</text>
<text x="238" y="134" class="lbl" text-anchor="middle">E</text>
<text x="342" y="134" class="lbl" text-anchor="middle">F</text>
<text x="145" y="60" class="bn tA s1" text-anchor="start">৯টি ত্রিভুজ</text>
<text x="172" y="195" class="bn tB s2" text-anchor="start">৯টি ঘর</text>
<text x="325" y="88" class="bn tA s1" text-anchor="start">৪টি ত্রিভুজ</text>
<text x="342" y="175" class="bn tB s2" text-anchor="start">৪টি ঘর</text>
</svg>
:::

এবার সাধারণ প্রমাণ। মূল ভাবনা: ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা, আর সদৃশ ত্রিভুজে উচ্চতার অনুপাতও বাহুর অনুপাতের সমান।

::: fig চিত্র: উপপাদ্য ৩৫ — $AG\perp BC$, $DH\perp EF$; $AG=h$, $DH=p$
<svg viewBox="0 0 490 230" width="460" class="anim">
<polygon points="110,50 35,200 110,200" class="fillB s4"/>
<polygon points="357,104 309,200 357,200" class="fillB s4"/>
<polygon points="110,50 35,200 260,200"/>
<polygon points="357,104 309,200 453,200"/>
<line x1="110" y1="50" x2="110" y2="200" pathLength="1" class="draw s1 aux"/>
<line x1="357" y1="104" x2="357" y2="200" pathLength="1" class="draw s1 aux"/>
<path d="M 110 189 h11 v11" class="thin s2"/>
<path d="M 357 189 h11 v11" class="thin s2"/>
<path d="M 43 183.9 A 18 18 0 0 1 53 200" class="arc s3"/>
<path d="M 317 183.9 A 18 18 0 0 1 327 200" class="arc s3"/>
<text x="110" y="38" class="lbl" text-anchor="middle">A</text>
<text x="23" y="212" class="lbl" text-anchor="middle">B</text>
<text x="272" y="212" class="lbl" text-anchor="middle">C</text>
<text x="110" y="217" class="lbl s1" text-anchor="middle">G</text>
<text x="122" y="140" class="lbl tA s1" text-anchor="start">h</text>
<text x="357" y="93" class="lbl" text-anchor="middle">D</text>
<text x="298" y="212" class="lbl" text-anchor="middle">E</text>
<text x="465" y="212" class="lbl" text-anchor="middle">F</text>
<text x="357" y="217" class="lbl s1" text-anchor="middle">H</text>
<text x="365" y="158" class="lbl tA s1" text-anchor="start">p</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DEF$ সদৃশ এবং $BC$ ও $EF$ এদের অনুরূপ বাহু। প্রমাণ করতে হবে যে, $\triangle ABC:\triangle DEF=BC^2:EF^2$।

**অঙ্কন:** $A$ থেকে $BC$-এর উপর $AG$ এবং $D$ থেকে $EF$-এর উপর $DH$ লম্ব আঁকি। ধরি, $AG=h$ ও $DH=p$।

**প্রমাণ:**

**ধাপ ১ (ক্ষেত্রফল লিখি):** $\triangle ABC=\dfrac12\times BC\times h$ এবং $\triangle DEF=\dfrac12\times EF\times p$

$$\therefore\ \frac{\triangle ABC}{\triangle DEF}=\frac{\frac12\times BC\times h}{\frac12\times EF\times p}=\frac hp\times\frac{BC}{EF} \qquad\cdots(1)$$

**ধাপ ২ (উচ্চতার অনুপাতকে বাহুর অনুপাতে বদলাই):**

| ধাপ | যথার্থতা |
|:---|:---|
| ক. $\triangle ABG$ ও $\triangle DEH$-এ $\angle B=\angle E$ | $\triangle ABC$ ও $\triangle DEF$ সদৃশ |
| খ. $\angle AGB=\angle DHE$ | প্রত্যেকে এক সমকোণ (অঙ্কন) |
| গ. $\therefore\ \angle BAG=\angle EDH$ | ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণ |
| ঘ. $\therefore\ \triangle ABG$ ও $\triangle DEH$ সদৃশকোণী, তাই সদৃশ | উপপাদ্য ৩২ |
| ঙ. $\therefore\ \dfrac hp=\dfrac{AG}{DH}=\dfrac{AB}{DE}$ | ধাপ ঘ-এর ত্রিভুজ দুইটির অনুরূপ বাহু |
| চ. আবার $\dfrac{AB}{DE}=\dfrac{BC}{EF}$ | $\triangle ABC$ ও $\triangle DEF$ সদৃশ |
| ছ. $\therefore\ \dfrac hp=\dfrac{BC}{EF}$ | ধাপ ঙ ও চ |

**ধাপ ৩ (মান বসাই):** (1) থেকে

$$\frac{\triangle ABC}{\triangle DEF}=\frac hp\times\frac{BC}{EF}=\frac{BC}{EF}\times\frac{BC}{EF}=\frac{BC^2}{EF^2}$$

$\therefore\ \triangle ABC:\triangle DEF=BC^2:EF^2$ **(প্রমাণিত)**

::: warn পাঠ্যবইয়ের ছাপা নিয়ে সতর্কতা (পৃষ্ঠা ২৭৫)
প্রমাণের ধাপ ২-এ কোণ মেলানো হয়েছে $\triangle ABG$ ও $\triangle DEH$-এর, কিন্তু পরের লাইনে সদৃশকোণী হিসেবে ছাপা আছে $\triangle ABC$ ও $\triangle DEF$। সেখানে হবে $\triangle ABG$ ও $\triangle DEH$ (উপরের ধাপ ঘ)। পরীক্ষার খাতায় ঠিক নাম দুইটিই লিখবে।
:::

::: tip লম্বের পাদবিন্দু $BC$-এর বাইরে পড়লে
$\angle B$ স্থূলকোণ হলে $G$ পড়বে $CB$-এর বর্ধিতাংশে। তখন $\angle ABG=180^\circ-\angle B$ এবং $\angle DEH=180^\circ-\angle E$, তাই এরা তখনও সমান এবং প্রমাণ একই থাকে। $\angle B$ সমকোণ হলে $G$ ও $B$ একই বিন্দু; তখন $h=AB$, $p=DE$, অর্থাৎ $\dfrac hp=\dfrac{AB}{DE}$ সরাসরি পাওয়া যায়।
:::

::: compare সদৃশ ত্রিভুজে অনুরূপ বাহুর অনুপাত $k$ হলে
| রাশি | অনুপাত | $k=\dfrac32$ হলে |
|---|---|---|
| অনুরূপ বাহু | $k$ | $3:2$ |
| অনুরূপ উচ্চতা | $k$ | $3:2$ |
| পরিসীমা | $k$ | $3:2$ |
| অনুরূপ কোণ | সমান | $1:1$ |
| **ক্ষেত্রফল** | $k^2$ | $9:4$ |
:::

পরিসীমার অনুপাত কেন $k$: $AB=k\,DE$, $BC=k\,EF$, $AC=k\,DF$, তাই $AB+BC+AC=k(DE+EF+DF)$।

::: warn ক্ষেত্রফলের অনুপাত আর বাহুর অনুপাত এক নয়
বাহুর অনুপাত $2:3$ দেখে ক্ষেত্রফলের অনুপাতও $2:3$ লেখা সবচেয়ে সাধারণ ভুল; ঠিক উত্তর $2^2:3^2=4:9$। উল্টো দিকেও সাবধান: ক্ষেত্রফলের অনুপাত $4:9$ হলে বাহুর অনুপাত পেতে **বর্গমূল** নিতে হবে, $\sqrt4:\sqrt9=2:3$।
:::

::: steps ক্ষেত্রফলের অঙ্ক করার ধাপ
1. **সদৃশ কি না দেখাও:** উপপাদ্য ৩২, ৩৩ বা ৩৪-এর কোনো শর্ত মেলাও।
2. **অনুরূপ বাহু বাছো:** সমান কোণের বিপরীত বাহু দুইটিই অনুরূপ।
3. **বর্গের অনুপাত লেখো:** ক্ষেত্রফলের অনুপাত $=$ (বাহুর অনুপাত)$^2$।
4. **অজানা বের করো:** ক্ষেত্রফল চাইলে বর্গ, বাহু চাইলে বর্গমূল।
:::

::: example উদাহরণ গ — বাহু থেকে ক্ষেত্রফল
$\triangle ABC$ ও $\triangle DEF$ সদৃশ। অনুরূপ বাহু $BC=6$ সেমি ও $EF=9$ সেমি। $\triangle ABC$-এর ক্ষেত্রফল $20$ বর্গ সেমি হলে $\triangle DEF$-এর ক্ষেত্রফল কত?

::: sol
$$\begin{aligned}
\frac{\triangle ABC}{\triangle DEF} &= \frac{BC^2}{EF^2} && [\text{উপপাদ্য ৩৫}] \\
\frac{20}{\triangle DEF} &= \frac{6^2}{9^2}=\frac{36}{81}=\frac49 \\
4\times\triangle DEF &= 20\times9 \\
\triangle DEF &= 45
\end{aligned}$$

**উত্তর:** $45$ বর্গ সেমি
:::
:::

::: example উদাহরণ ঘ — ক্ষেত্রফল থেকে বাহু
দুইটি সদৃশ ত্রিভুজের ক্ষেত্রফল $32$ বর্গ সেমি ও $50$ বর্গ সেমি। ছোট ত্রিভুজের একটি বাহু $12$ সেমি হলে বড় ত্রিভুজের অনুরূপ বাহুটি কত?

::: sol
ধরি, বড় ত্রিভুজের অনুরূপ বাহু $x$ সেমি। উপপাদ্য ৩৫ অনুসারে

$$\begin{aligned}
\frac{12^2}{x^2} &= \frac{32}{50}=\frac{16}{25} \\
\frac{12}{x} &= \frac45 && [\text{দৈর্ঘ্য ধনাত্মক, তাই ধনাত্মক বর্গমূল}] \\
4x &= 60 \\
x &= 15
\end{aligned}$$

**উত্তর:** $15$ সেমি
:::
:::

::: example উদাহরণ ঙ — সমান্তরাল রেখায় বিভক্ত ত্রিভুজ
$\triangle ABC$-এর $BC$ বাহুর সমান্তরাল $DE$ রেখা $AB$ ও $AC$-কে যথাক্রমে $D$ ও $E$ বিন্দুতে ছেদ করে এবং $AD:DB=2:3$। $\triangle ABC$-এর ক্ষেত্রফল $75$ বর্গ সেমি হলে $\triangle ADE$ ও চতুর্ভুজ $DBCE$-এর ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: $DE\parallel BC$, $AD:DB=2:3$
<svg viewBox="0 0 280 225" width="270" class="anim">
<polygon points="78,93 166,93 250,195 30,195" class="fillB s3"/>
<polygon points="110,25 78,93 166,93" class="fillA s2"/>
<polygon points="110,25 30,195 250,195"/>
<line x1="78" y1="93" x2="166" y2="93" pathLength="1" class="draw s1 aux"/>
<text x="110" y="15" class="lbl" text-anchor="middle">A</text>
<text x="18" y="207" class="lbl" text-anchor="middle">B</text>
<text x="262" y="207" class="lbl" text-anchor="middle">C</text>
<text x="66" y="97" class="lbl s1" text-anchor="middle">D</text>
<text x="178" y="97" class="lbl s1" text-anchor="middle">E</text>
<text x="84" y="62" class="num" text-anchor="end">2</text>
<text x="47" y="148" class="num" text-anchor="end">3</text>
</svg>
:::

$DE\parallel BC$ বলে $\angle ADE=\angle ABC$ ও $\angle AED=\angle ACB$ (অনুরূপ কোণ), এবং $\angle A$ সাধারণ। তাই $\triangle ADE$ ও $\triangle ABC$ সদৃশ।

অনুরূপ বাহু $AD$ ও $AB$ (বাহু $DB$ নয়)। $AD:DB=2:3$ হলে $AD:AB=2:(2+3)=2:5$

$$\begin{aligned}
\frac{\triangle ADE}{\triangle ABC} &= \frac{AD^2}{AB^2}=\frac{2^2}{5^2}=\frac{4}{25} \\
\triangle ADE &= \frac{4}{25}\times75=12
\end{aligned}$$

$\therefore$ চতুর্ভুজ $DBCE=75-12=63$

**উত্তর:** $\triangle ADE=12$ বর্গ সেমি, চতুর্ভুজ $DBCE=63$ বর্গ সেমি
:::
:::

::: example উদাহরণ চ — নকশা থেকে জমির ক্ষেত্রফল
একটি ত্রিভুজাকার জমির নকশায় $1$ সেমি মানে বাস্তবে $20$ মিটার। নকশায় ত্রিভুজটির ক্ষেত্রফল $7.5$ বর্গ সেমি হলে জমির ক্ষেত্রফল কত?

::: sol
নকশার ত্রিভুজ ও জমি সদৃশ। নকশার $1$ সেমি বাহুর অনুরূপ দৈর্ঘ্য $20$ মিটার, তাই নকশার $1$ বর্গ সেমি মানে জমির $20^2=400$ বর্গ মিটার ($20$ নয়)।

$$\text{জমির ক্ষেত্রফল}=7.5\times400=3000$$

**উত্তর:** $3000$ বর্গ মিটার
:::
:::

### সদৃশতার চার উপপাদ্য এক ছবিতে

::: fig চিত্র: উপপাদ্য ৩২–৩৫: উপরে শর্ত, নিচে সিদ্ধান্ত
<svg viewBox="0 0 570 380" width="540" class="anim">
<rect x="5" y="5" width="275" height="180" rx="8" class="fillW sA s1"/>
<text x="142" y="27" class="bn b tA s1" text-anchor="middle">উপপাদ্য ৩২</text>
<text x="142" y="48" class="bn small s1" text-anchor="middle">তিন জোড়া কোণ সমান</text>
<polygon points="68.2,83.4 27,127 147,127" class="fillA s1"/>
<path d="M 35.2 118.3 A 12 12 0 0 1 39 127" class="arc s1"/>
<path d="M 60 92.1 A 12 12 0 0 0 78.7 89.2" class="arc s1"/>
<path d="M 62.1 90 A 9 9 0 0 0 76.1 87.8" class="arc s1"/>
<path d="M 129.5 117.3 A 20 20 0 0 0 127 127" class="arc s1"/>
<path d="M 132.1 118.8 A 17 17 0 0 0 130 127" class="arc s1"/>
<path d="M 134.8 120.2 A 14 14 0 0 0 133 127" class="arc s1"/>
<polygon points="205.6,105.2 185,127 245,127" class="fillA s1"/>
<path d="M 191.2 120.5 A 9 9 0 0 1 194 127" class="arc s1"/>
<path d="M 199.4 111.7 A 9 9 0 0 0 213.5 109.6" class="arc s1"/>
<path d="M 201.5 109.6 A 6 6 0 0 0 210.9 108.1" class="arc s1"/>
<path d="M 230.1 118.8 A 17 17 0 0 0 228 127" class="arc s1"/>
<path d="M 232.8 120.2 A 14 14 0 0 0 231 127" class="arc s1"/>
<path d="M 235.4 121.7 A 11 11 0 0 0 234 127" class="arc s1"/>
<rect x="13" y="151" width="259" height="27" rx="6" class="fillA s1"/>
<text x="142" y="169" class="bn small b s1" text-anchor="middle">⇒ অনুরূপ বাহু সমানুপাতিক</text>
<rect x="290" y="5" width="275" height="180" rx="8" class="fillW sB s2"/>
<text x="427" y="27" class="bn b tB s2" text-anchor="middle">উপপাদ্য ৩৩</text>
<text x="427" y="48" class="bn small s2" text-anchor="middle">তিন জোড়া বাহু সমানুপাতিক</text>
<polygon points="353.2,83.4 312,127 432,127" class="fillB s2"/>
<text x="324.6" y="105.2" class="num small s2" text-anchor="middle">4</text>
<text x="372" y="142" class="num small s2" text-anchor="middle">8</text>
<text x="401.6" y="103.2" class="num small s2" text-anchor="middle">6</text>
<polygon points="490.6,105.2 470,127 530,127" class="fillB s2"/>
<text x="472.3" y="116.1" class="num small s2" text-anchor="middle">2</text>
<text x="500" y="142" class="num small s2" text-anchor="middle">4</text>
<text x="519.3" y="114.1" class="num small s2" text-anchor="middle">3</text>
<rect x="298" y="151" width="259" height="27" rx="6" class="fillB s2"/>
<text x="427" y="169" class="bn small b s2" text-anchor="middle">⇒ অনুরূপ কোণ সমান</text>
<rect x="5" y="195" width="275" height="180" rx="8" class="fillW sC s3"/>
<text x="142" y="217" class="bn b tC s3" text-anchor="middle">উপপাদ্য ৩৪</text>
<text x="142" y="238" class="bn small s3" text-anchor="middle">এক কোণ সমান, সংলগ্ন বাহু সমানুপাতিক</text>
<polygon points="68.2,273.4 27,317 147,317" class="fillC s3"/>
<text x="39.6" y="295.2" class="num small s3" text-anchor="middle">4</text>
<text x="87" y="332" class="num small s3" text-anchor="middle">8</text>
<path d="M 35.2 308.3 A 12 12 0 0 1 39 317" class="arc s3"/>
<polygon points="205.6,295.2 185,317 245,317" class="fillC s3"/>
<text x="187.3" y="306.1" class="num small s3" text-anchor="middle">2</text>
<text x="215" y="332" class="num small s3" text-anchor="middle">4</text>
<path d="M 191.2 310.5 A 9 9 0 0 1 194 317" class="arc s3"/>
<rect x="13" y="341" width="259" height="27" rx="6" class="fillC s3"/>
<text x="142" y="359" class="bn small b s3" text-anchor="middle">⇒ ত্রিভুজ দুইটি সদৃশ</text>
<rect x="290" y="195" width="275" height="180" rx="8" class="fillW sD s4"/>
<text x="427" y="217" class="bn b tD s4" text-anchor="middle">উপপাদ্য ৩৫</text>
<text x="427" y="238" class="bn small s4" text-anchor="middle">ত্রিভুজ দুইটি সদৃশ</text>
<polygon points="353.2,273.4 312,317 432,317" class="fillD s4"/>
<text x="365.8" y="311" class="num small s4" text-anchor="middle">4S</text>
<text x="372" y="332" class="num small s4" text-anchor="middle">2</text>
<polygon points="490.6,295.2 470,317 530,317" class="fillD s4"/>
<text x="496.9" y="313" class="num small s4" text-anchor="middle">S</text>
<text x="500" y="332" class="num small s4" text-anchor="middle">1</text>
<rect x="298" y="341" width="259" height="27" rx="6" class="fillD s4"/>
<text x="427" y="359" class="bn small b s4" text-anchor="middle">⇒ ক্ষেত্রফলের অনুপাত = বাহুর অনুপাতের বর্গ</text>
</svg>
:::

::: compare কোন উপপাদ্য কখন লাগাবে
| উপপাদ্য | যা জানা আছে | যা পাওয়া যায় |
|---|---|---|
| ৩২ (কোণ-কোণ-কোণ) | তিন জোড়া কোণ সমান (দুই জোড়া দেখালেই তৃতীয়টি আপনা-আপনি সমান) | অনুরূপ বাহু সমানুপাতিক |
| ৩৩ (বাহু-বাহু-বাহু) | $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ | অনুরূপ বাহুর বিপরীত কোণ সমান |
| ৩৪ (বাহু-কোণ-বাহু) | $\angle A=\angle D$ ও $\dfrac{AB}{DE}=\dfrac{AC}{DF}$ | ত্রিভুজ দুইটি সদৃশ |
| ৩৫ (ক্ষেত্রফল) | ত্রিভুজ দুইটি সদৃশ | $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{BC^2}{EF^2}$ |
:::

::: tip মনে রাখো
উপপাদ্য ৩২, ৩৩ ও ৩৪ দিয়ে সদৃশতা **প্রমাণ করা** হয়; উপপাদ্য ৩৫ সদৃশতা প্রমাণ হওয়ার **পরে** কাজে লাগে।
:::
