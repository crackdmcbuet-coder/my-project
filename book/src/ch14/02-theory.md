## ১৪.২ কোণের সমদ্বিখণ্ডক ও বাহুর অনুপাত (উপপাদ্য ৩০, ৩১)

ত্রিভুজের কোনো শীর্ষ থেকে বিপরীত বাহুতে একটি রেখাংশ টানলে বাহুটি দুই ভাগ হয়। রেখাংশটি যদি শীর্ষকোণকে ঠিক সমান দুই ভাগ করে, তাহলে ওই দুই ভাগের অনুপাত আগেই বলে দেওয়া যায়। আগের অনুচ্ছেদের উপপাদ্য ২৮ দিয়েই তা প্রমাণ করা যাবে।

### সমদ্বিখণ্ডক বিপরীত বাহুকে কোন অনুপাতে ভাগ করে?

::: concept ছোট সংখ্যা দিয়ে বোঝা
$\triangle ABC$-এ $AB=6$ সেমি, $AC=4$ সেমি, $BC=5$ সেমি। $\angle A$-এর সমদ্বিখণ্ডক $BC$-কে $D$ বিন্দুতে ছেদ করেছে। $D$ কি $BC$-এর মাঝখানে? না, $D$ থাকে **ছোট বাহু** $AC$-এর দিকে সরে। কতটা সরে, তা বাহু দুটিই ঠিক করে:

$$BD:DC = AB:AC = 6:4 = 3:2$$

তাই $5$ সেমি বাহুটি ভাগ হয় $3$ সেমি ও $2$ সেমিতে। আর $AB=AC$ হলে অনুপাত $1:1$, তখন $D$ ঠিক মধ্যবিন্দু।
:::

::: fig চিত্র: $6:4$ অনুপাতের দুই বাহু বিপরীত বাহুকে $3:2$ অনুপাতে ভাগ করে
<svg viewBox="0 0 300 240" width="300" class="anim">
<polygon points="220.0,46.3 40.0,205.0 160.0,205.0" class="fillA"/>
<polygon points="220.0,46.3 160.0,205.0 240.0,205.0" class="fillB"/>
<line x1="220.0" y1="46.3" x2="160.0" y2="205.0" pathLength="1" class="draw s1 thick hl"/>
<path d="M 200.5 63.5 A 26 26 0 0 0 210.8 70.6" class="arc s1"/>
<path d="M 208.7 76.2 A 32 32 0 0 0 224.0 78.0" class="arc s1"/>
<text x="160.0" y="224.0" class="lbl s1" text-anchor="middle">D</text>
<text x="100.0" y="224.0" class="num s4" text-anchor="middle">3</text>
<text x="200.0" y="224.0" class="num s4" text-anchor="middle">2</text>
<line x1="160.0" y1="205.0" x2="107.5" y2="145.5" class="dash aux s2"/>
<line x1="160.0" y1="205.0" x2="238.8" y2="195.1" class="dash aux s2"/>
<path d="M 113.5 152.2 L 106.7 158.2 L 100.8 151.4" class="thin s2"/>
<path d="M 229.8 196.2 L 228.7 187.3 L 237.6 186.1" class="thin s2"/>
<text x="99.5" y="137.5" class="lbl s2" text-anchor="middle">M</text>
<text x="252.8" y="192.1" class="lbl s2" text-anchor="middle">N</text>
<line x1="137.5" y1="171.9" x2="130.0" y2="178.5" class="thin s3"/>
<line x1="200.0" y1="205.0" x2="198.8" y2="195.1" class="thin s3"/>
<text x="220.0" y="36.3" class="lbl" text-anchor="middle">A</text>
<text x="28.0" y="214.0" class="lbl" text-anchor="middle">B</text>
<text x="253.0" y="218.0" class="lbl" text-anchor="middle">C</text>
<text x="122.0" y="108.3" class="num" text-anchor="middle">6</text>
<text x="243.0" y="104.3" class="num" text-anchor="middle">4</text>
</svg>
:::

**কেন এমন হয়?** ক্ষেত্রফল দিয়ে সহজেই দেখা যায়। $D$ থেকে $AB$ ও $AC$-এর উপর লম্ব $DM$ ও $DN$ টানো। $\triangle AMD$ ও $\triangle AND$ সমকোণী, এদের $\angle MAD=\angle NAD$ এবং অতিভুজ $AD$ সাধারণ; তাই ত্রিভুজ দুটি সর্বসম এবং $DM=DN$। এখন $\triangle ABD$ ও $\triangle ACD$-এর ক্ষেত্রফলের অনুপাত দুইভাবে লেখো:

- ভূমি $AB$ ও $AC$ ধরলে উচ্চতা $DM=DN$ সমান, তাই অনুপাত $=AB:AC$।
- ভূমি $BD$ ও $DC$ ধরলে $A$ থেকে উচ্চতা একই, তাই অনুপাত $=BD:DC$।

একই অনুপাতের দুই রূপ, কাজেই $BD:DC=AB:AC$। পাঠ্যবইয়ে অবশ্য সমান্তরাল রেখা এঁকে প্রমাণ করা হয়েছে; পরীক্ষায় সেই প্রমাণটিই লেখো।

### সমদ্বিখণ্ডক থেকে অনুপাত: উপপাদ্য ৩০

::: formula উপপাদ্য ৩০
ত্রিভুজের কোনো কোণের **অন্তর্সমদ্বিখণ্ডক** বিপরীত বাহুকে ওই কোণের সংলগ্ন দুই বাহুর অনুপাতে **অন্তর্বিভক্ত** করে।

$$\angle BAD=\angle CAD \ \Rightarrow\ BD:DC=BA:AC$$
:::

::: tip প্রমাণের মূল বুদ্ধি
আমরা চাই $BD:DC=BA:AC$, কিন্তু $BA$ ও $AC$ এক সরলরেখায় নেই, তাই উপপাদ্য ২৮ সরাসরি খাটে না। $CE\parallel DA$ আঁকলে $AC$-এর সমান $AE$ পাওয়া যায় $BA$-এর বর্ধিতাংশের উপর। তখন $BA$ ও $AE$ একই রেখায়, আর উপপাদ্য ২৮ খাটে।
:::

::: fig চিত্র: উপপাদ্য ৩০ — $CE\parallel DA$ এঁকে $AC$-এর সমান $AE$ পাওয়া যায়
<svg viewBox="0 0 300 290" width="265" class="anim">
<polygon points="164.5,151.7 40.0,260.0 240.0,260.0" class="fillA"/>
<text x="154.5" y="143.7" class="lbl" text-anchor="middle">A</text>
<text x="27.0" y="268.0" class="lbl" text-anchor="middle">B</text>
<text x="252.0" y="270.0" class="lbl" text-anchor="middle">C</text>
<line x1="164.5" y1="151.7" x2="151.1" y2="260.0" pathLength="1" class="draw s1 hl"/>
<text x="151.1" y="279.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 146.4 167.5 A 24 24 0 0 0 161.6 175.5" class="arc s2"/>
<path d="M 160.8 181.5 A 30 30 0 0 0 181.7 176.3" class="arc s2"/>
<line x1="240.0" y1="260.0" x2="264.1" y2="65.1" pathLength="1" class="draw s3 aux"/>
<line x1="164.5" y1="151.7" x2="264.1" y2="65.1" class="dash aux s4"/>
<text x="276.1" y="63.1" class="lbl s4" text-anchor="middle">E</text>
<path d="M 244.5 82.2 A 26 26 0 0 0 260.9 90.9" class="arc s5"/>
<path d="M 224.0 237.0 A 28 28 0 0 1 243.4 232.2" class="arc s6"/>
<line x1="196.7" y1="206.7" x2="204.9" y2="201.0" class="thin s7"/>
<line x1="199.6" y1="210.8" x2="207.8" y2="205.1" class="thin s7"/>
<line x1="215.7" y1="113.8" x2="209.1" y2="106.3" class="thin s7"/>
<line x1="219.5" y1="110.5" x2="212.9" y2="103.0" class="thin s7"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AD$ রেখাংশ অন্তঃস্থ $\angle A$-কে সমদ্বিখণ্ডিত করে $BC$ বাহুকে $D$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে যে, $BD:DC=BA:AC$।

**অঙ্কন:** $C$ বিন্দু দিয়ে $DA$-এর সমান্তরাল $CE$ আঁকি, যা $BA$-এর বর্ধিতাংশকে $E$ বিন্দুতে ছেদ করে।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AEC=\angle BAD$ | অনুরূপ কোণ ($DA\parallel CE$, ছেদক $BE$) |
| $\quad$ আবার $\angle ACE=\angle CAD$ | একান্তর কোণ ($DA\parallel CE$, ছেদক $AC$) |
| ২. কিন্তু $\angle BAD=\angle CAD$ | দেওয়া আছে ($AD$ সমদ্বিখণ্ডক) |
| $\quad\therefore \angle AEC=\angle ACE$ | ধাপ ১-এর কোণ দুটি $\angle BAD$ ও $\angle CAD$-এর সমান |
| $\quad\therefore AC=AE$ | সমান কোণের বিপরীত বাহু সমান (অধ্যায় ৬, উপপাদ্য ৮) |
| ৩. $\triangle BCE$-এ $\dfrac{BD}{DC}=\dfrac{BA}{AE}$ | উপপাদ্য ২৮ ($DA\parallel CE$) |
| ৪. কিন্তু $AE=AC$; $\therefore \dfrac{BD}{DC}=\dfrac{BA}{AC}$ | ধাপ ২ থেকে |

অর্থাৎ $BD:DC=BA:AC$। **(প্রমাণিত)**

::: warn ধাপ ৩-এর কারণটি ঠিক লেখো
পাঠ্যবইয়ে ধাপ ৩-এর পাশে কারণ হিসেবে "ধাপ ২" ছাপা আছে। আসল কারণ **উপপাদ্য ২৮**: $\triangle BCE$-এর $CE$ বাহুর সমান্তরাল $DA$ রেখা অন্য দুই বাহু $BC$ ও $BE$-কে সমান অনুপাতে ভাগ করে। ধাপ ২-এর $AE=AC$ লাগে ধাপ ৪-এ।
:::

### অংশ দুটির দৈর্ঘ্য বের করা

$BC=a$, $CA=b$, $AB=c$ ধরো। উপপাদ্য ৩০ থেকে $BD:DC=c:b$, অর্থাৎ মোট $(b+c)$ ভাগের $c$ ভাগ $BD$ এবং $b$ ভাগ $DC$।

::: formula সমদ্বিখণ্ডকের দুই অংশ
$$BD=\frac{ac}{b+c}\qquad DC=\frac{ab}{b+c}$$
যেখানে $AD$ হলো $\angle A$-এর অন্তর্সমদ্বিখণ্ডক, $BC=a$, $CA=b$, $AB=c$।
:::

::: cards কোন শীর্ষের সমদ্বিখণ্ডক, কোন অনুপাত
- **$\angle A$-এর সমদ্বিখণ্ডক $AD$**
  $D$ আছে $BC$-এর উপর; $BD:DC=AB:AC$
- **$\angle B$-এর সমদ্বিখণ্ডক $BE$**
  $E$ আছে $CA$-এর উপর; $CE:EA=BC:BA$
- **$\angle C$-এর সমদ্বিখণ্ডক $CF$**
  $F$ আছে $AB$-এর উপর; $AF:FB=CA:CB$
:::

::: tip
অনুপাত লেখার সময় প্রতিটি অংশকে তার **পাশের** বাহুর সাথে মেলাও। $BD$ অংশে $B$ আছে, তাই তার সঙ্গী $AB$; $DC$ অংশে $C$ আছে, তাই তার সঙ্গী $AC$।
:::

::: example বিপরীত বাহুর অংশ নির্ণয়
$\triangle ABC$-এ $AB=8$ সেমি, $AC=6$ সেমি, $BC=7$ সেমি। $\angle A$-এর সমদ্বিখণ্ডক $BC$-কে $D$ বিন্দুতে ছেদ করে। $BD$ ও $DC$ নির্ণয় করো।

::: sol
উপপাদ্য ৩০ অনুসারে,
$$BD:DC=AB:AC=8:6=4:3$$
অনুপাতের রাশি দুটির যোগফল $4+3=7$।
$$\begin{aligned}
BD &= 7\times\frac{4}{7}=4 \\[6pt]
DC &= 7\times\frac{3}{7}=3
\end{aligned}$$
যাচাই: $4+3=7=BC$।

**উত্তর:** $BD=4$ সেমি, $DC=3$ সেমি।
:::
:::

::: example অজানা রাশি নির্ণয়
$\triangle ABC$-এ $AD$, $\angle A$-এর সমদ্বিখণ্ডক এবং $D$ বিন্দু $BC$-এর উপর অবস্থিত। $AB=15$, $AC=10$, $BD=x+2$, $DC=x-1$ হলে $x$ এবং $BC$ নির্ণয় করো।

::: sol
উপপাদ্য ৩০ অনুসারে $\dfrac{BD}{DC}=\dfrac{AB}{AC}$।
$$\begin{aligned}
\frac{x+2}{x-1} &= \frac{15}{10}=\frac32 \\
2(x+2) &= 3(x-1) \qquad \text{[আড়গুণন]}\\
2x+4 &= 3x-3 \\
x &= 7
\end{aligned}$$
তাহলে $BD=7+2=9$, $DC=7-1=6$ এবং $BC=9+6=15$।

যাচাই: $9:6=3:2=15:10$।

**উত্তর:** $x=7$, $BC=15$ একক।
:::
:::

::: example পরিসীমা থেকে বাহু নির্ণয়
$\triangle ABC$-এর $\angle A$-এর সমদ্বিখণ্ডক $BC$-কে $D$ বিন্দুতে ছেদ করে। $BD=4$ সেমি, $DC=6$ সেমি এবং ত্রিভুজের পরিসীমা $30$ সেমি। $AB$ ও $AC$ নির্ণয় করো।

::: sol
$BC=BD+DC=4+6=10$ সেমি, তাই $AB+AC=30-10=20$ সেমি।

উপপাদ্য ৩০ অনুসারে $AB:AC=BD:DC=4:6=2:3$।
$$\begin{aligned}
AB &= 20\times\frac{2}{5}=8 \\[6pt]
AC &= 20\times\frac{3}{5}=12
\end{aligned}$$
**উত্তর:** $AB=8$ সেমি, $AC=12$ সেমি।
:::
:::

::: warn সমদ্বিখণ্ডক আর মধ্যমা এক নয়
কোণের সমদ্বিখণ্ডক কোণকে সমান দুই ভাগ করে, আর মধ্যমা বিপরীত **বাহুকে** সমান দুই ভাগ করে। $AD$ সমদ্বিখণ্ডক হলেই $BD=DC$ লেখা ভুল; এটি সত্য হয় কেবল $AB=AC$ হলে।
:::

### অনুপাত থেকে সমদ্বিখণ্ডক: উপপাদ্য ৩১ (উপপাদ্য ৩০-এর বিপরীত)

এবার উল্টো প্রশ্ন: $D$ বিন্দুটি যদি $BC$-কে $BA:AC$ অনুপাতে ভাগ করে, তাহলে $AD$ কি $\angle A$-এর সমদ্বিখণ্ডক হবেই? হ্যাঁ। এর ফলে কোণ না মেপে, শুধু দৈর্ঘ্য মেপেই সমদ্বিখণ্ডক চেনা যায়।

::: formula উপপাদ্য ৩১
ত্রিভুজের কোনো বাহু অপর দুই বাহুর অনুপাতে **অন্তর্বিভক্ত** হলে, বিভাগ বিন্দু ও বিপরীত শীর্ষের সংযোজক রেখাংশ ওই শীর্ষকোণকে সমদ্বিখণ্ডিত করে।

$$BD:DC=BA:AC \ \Rightarrow\ \angle BAD=\angle CAD$$
:::

::: fig চিত্র: উপপাদ্য ৩১ — একই অঙ্কন, যুক্তি চলে উল্টো দিকে
<svg viewBox="0 0 300 290" width="265" class="anim">
<polygon points="164.5,151.7 40.0,260.0 240.0,260.0" class="fillA"/>
<text x="154.5" y="143.7" class="lbl" text-anchor="middle">A</text>
<text x="27.0" y="268.0" class="lbl" text-anchor="middle">B</text>
<text x="252.0" y="270.0" class="lbl" text-anchor="middle">C</text>
<line x1="164.5" y1="151.7" x2="151.1" y2="260.0" pathLength="1" class="draw s1 hl"/>
<text x="151.1" y="279.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="240.0" y1="260.0" x2="264.1" y2="65.1" pathLength="1" class="draw s2 aux"/>
<line x1="164.5" y1="151.7" x2="264.1" y2="65.1" class="dash aux s3"/>
<text x="276.1" y="63.1" class="lbl s3" text-anchor="middle">E</text>
<line x1="196.7" y1="206.7" x2="204.9" y2="201.0" class="thin s4"/>
<line x1="199.6" y1="210.8" x2="207.8" y2="205.1" class="thin s4"/>
<line x1="215.7" y1="113.8" x2="209.1" y2="106.3" class="thin s4"/>
<line x1="219.5" y1="110.5" x2="212.9" y2="103.0" class="thin s4"/>
<path d="M 244.5 82.2 A 26 26 0 0 0 260.9 90.9" class="arc s5"/>
<path d="M 224.0 237.0 A 28 28 0 0 1 243.4 232.2" class="arc s5"/>
<path d="M 146.4 167.5 A 24 24 0 0 0 161.6 175.5" class="arc s6"/>
<path d="M 160.8 181.5 A 30 30 0 0 0 181.7 176.3" class="arc s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এর $A$ বিন্দু থেকে আঁকা $AD$ রেখাংশ $BC$ বাহুকে $D$ বিন্দুতে এমনভাবে অন্তর্বিভক্ত করেছে যে, $BD:DC=BA:AC$। প্রমাণ করতে হবে যে, $AD$ রেখাংশ $\angle BAC$-এর সমদ্বিখণ্ডক, অর্থাৎ $\angle BAD=\angle CAD$।

**অঙ্কন:** $C$ বিন্দু দিয়ে $DA$-এর সমান্তরাল $CE$ আঁকি, যা $BA$-এর বর্ধিতাংশকে $E$ বিন্দুতে ছেদ করে।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BCE$-এ $DA\parallel CE$ | অঙ্কন |
| $\quad\therefore BA:AE=BD:DC$ | উপপাদ্য ২৮ |
| ২. কিন্তু $BD:DC=BA:AC$ | দেওয়া আছে |
| $\quad\therefore BA:AE=BA:AC$ | ধাপ ১ ও ধাপ ২ থেকে |
| $\quad\therefore AE=AC$ | অনুপাত দুটির পূর্ব রাশি একই |
| $\quad$ অতএব $\angle ACE=\angle AEC$ | সমদ্বিবাহু ত্রিভুজের ভূমিসংলগ্ন কোণ দুটি সমান |
| ৩. কিন্তু $\angle AEC=\angle BAD$ | অনুরূপ কোণ ($DA\parallel CE$, ছেদক $BE$) |
| $\quad$ এবং $\angle ACE=\angle CAD$ | একান্তর কোণ ($DA\parallel CE$, ছেদক $AC$) |
| $\quad\therefore \angle BAD=\angle CAD$ | ধাপ ২ থেকে $\angle AEC=\angle ACE$ |

অর্থাৎ $AD$ রেখাংশ $\angle BAC$-এর সমদ্বিখণ্ডক। **(প্রমাণিত)**

::: compare উপপাদ্য ৩০ বনাম উপপাদ্য ৩১
| বিষয় | উপপাদ্য ৩০ | উপপাদ্য ৩১ (বিপরীত) |
|---|---|---|
| দেওয়া আছে | $\angle BAD=\angle CAD$ | $BD:DC=BA:AC$ |
| প্রমাণ করতে হবে | $BD:DC=BA:AC$ | $\angle BAD=\angle CAD$ |
| অঙ্কন | $CE\parallel DA$ | $CE\parallel DA$ |
| মূল ধাপ | কোণ সমান, তাই $AC=AE$ | অনুপাত সমান, তাই $AE=AC$ |
| উপপাদ্য ২৮ লাগে | শেষের দিকে (ধাপ ৩) | একেবারে শুরুতে (ধাপ ১) |
| কখন ব্যবহার করবে | দৈর্ঘ্য বা অনুপাত বের করতে | রেখাটি সমদ্বিখণ্ডক কি না দেখাতে |
:::

::: steps $AD$ সমদ্বিখণ্ডক কি না যাচাই করার ধাপ
1. **অংশের অনুপাত:** $BD:DC$ বের করে লঘিষ্ঠ করো।
2. **বাহুর অনুপাত:** একই ক্রমে $BA:AC$ বের করে লঘিষ্ঠ করো।
3. **তুলনা:** অনুপাত দুটি সমান হলে উপপাদ্য ৩১ অনুসারে $AD$ সমদ্বিখণ্ডক।
4. **সমান না হলে:** $AD$ সমদ্বিখণ্ডক নয়; কারণ সমদ্বিখণ্ডক হলে উপপাদ্য ৩০ অনুসারে অনুপাত দুটি সমান হতো।
:::

::: example সমদ্বিখণ্ডক কি না যাচাই
$\triangle ABC$-এ $AB=10$ সেমি, $AC=6$ সেমি, $BC=8$ সেমি। $BC$-এর উপর $D$ ও $P$ দুটি বিন্দু, যেখানে $BD=5$ সেমি এবং $BP=4$ সেমি। $AD$ ও $AP$-এর কোনটি $\angle BAC$-এর সমদ্বিখণ্ডক?

::: sol
বাহুর অনুপাত $BA:AC=10:6=5:3$।

**$AD$ রেখাংশ:** $DC=8-5=3$ সেমি, তাই $BD:DC=5:3=BA:AC$। উপপাদ্য ৩১ অনুসারে $AD$, $\angle BAC$-এর সমদ্বিখণ্ডক।

**$AP$ রেখাংশ:** $PC=8-4=4$ সেমি, তাই $BP:PC=4:4=1:1\neq 5:3$। $AP$ সমদ্বিখণ্ডক হলে উপপাদ্য ৩০ অনুসারে অনুপাতটি $5:3$ হতো; তাই $AP$ সমদ্বিখণ্ডক নয় (এটি মধ্যমা)।

**উত্তর:** $AD$ সমদ্বিখণ্ডক, $AP$ নয়।
:::
:::

::: warn অনুপাতের ক্রম উল্টে ফেলো না
উপরের উদাহরণে $BD=3$, $DC=5$ হলে $BD:DC=3:5$, কিন্তু $BA:AC=5:3$। সংখ্যা দুটি একই হলেও ক্রম আলাদা, তাই তখন $AD$ সমদ্বিখণ্ডক হতো না।
:::

### প্রমাণে উপপাদ্য দুটির ব্যবহার

::: example সমদ্বিখণ্ডক বিপরীত বাহুর মধ্যবিন্দু দিয়ে গেলে
প্রমাণ করো যে, ত্রিভুজের কোনো কোণের অন্তর্সমদ্বিখণ্ডক বিপরীত বাহুকে সমদ্বিখণ্ডিত করলে ত্রিভুজটি সমদ্বিবাহু।

::: sol
**বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle A$-এর সমদ্বিখণ্ডক $AD$, $BC$-কে $D$ বিন্দুতে ছেদ করে এবং $BD=DC$। প্রমাণ করতে হবে যে, $AB=AC$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{BD}{DC}=\dfrac{AB}{AC}$ | $AD$, $\angle A$-এর সমদ্বিখণ্ডক (উপপাদ্য ৩০) |
| ২. $\dfrac{BD}{DC}=1$ | $BD=DC$ দেওয়া আছে |
| ৩. $\therefore \dfrac{AB}{AC}=1$, অর্থাৎ $AB=AC$ | ধাপ ১ ও ধাপ ২ থেকে |

সুতরাং $\triangle ABC$ সমদ্বিবাহু। **(প্রমাণিত)**
:::
:::

::: example উপপাদ্য ৩০ ও উপপাদ্য ২৯ একসাথে
$\triangle ABC$-এর $AD$ একটি মধ্যমা। $\angle ADB$ ও $\angle ADC$-এর সমদ্বিখণ্ডক $AB$ ও $AC$-কে যথাক্রমে $E$ ও $F$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $EF\parallel BC$।

::: sol
::: fig চিত্র: মধ্যমা $AD$-এর দুই পাশের কোণের সমদ্বিখণ্ডক $DE$ ও $DF$
<svg viewBox="0 0 320 240" width="265" class="anim">
<polygon points="130.0,40.0 40.0,205.0 280.0,205.0" class="fillA"/>
<line x1="130.0" y1="40.0" x2="160.0" y2="205.0" pathLength="1" class="draw s1 "/>
<text x="160.0" y="224.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="100.0" y1="210.0" x2="100.0" y2="200.0" class="thin s1"/>
<line x1="220.0" y1="210.0" x2="220.0" y2="200.0" class="thin s1"/>
<line x1="160.0" y1="205.0" x2="77.5" y2="136.2" pathLength="1" class="draw s2 hl"/>
<line x1="160.0" y1="205.0" x2="217.4" y2="136.2" pathLength="1" class="draw s3 hl"/>
<path d="M 134.0 205.0 A 26 26 0 0 1 140.0 188.3" class="arc s2"/>
<path d="M 140.0 188.3 A 26 26 0 0 1 155.3 179.4" class="arc s2"/>
<path d="M 154.1 172.5 A 33 33 0 0 1 181.1 179.7" class="arc s3"/>
<path d="M 153.2 167.6 A 38 38 0 0 1 184.3 175.8" class="arc s3"/>
<path d="M 181.1 179.7 A 33 33 0 0 1 193.0 205.0" class="arc s3"/>
<path d="M 184.3 175.8 A 38 38 0 0 1 198.0 205.0" class="arc s3"/>
<text x="65.5" y="138.2" class="lbl s2" text-anchor="middle">E</text>
<text x="230.4" y="138.2" class="lbl s3" text-anchor="middle">F</text>
<line x1="77.5" y1="136.2" x2="217.4" y2="136.2" class="dash aux s4"/>
<text x="130.0" y="30.0" class="lbl" text-anchor="middle">A</text>
<text x="28.0" y="214.0" class="lbl" text-anchor="middle">B</text>
<text x="292.0" y="214.0" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $BD=DC$; $DE$ ও $DF$ যথাক্রমে $\angle ADB$ ও $\angle ADC$-এর সমদ্বিখণ্ডক। প্রমাণ করতে হবে যে, $EF\parallel BC$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADB$-এ $\dfrac{AE}{EB}=\dfrac{DA}{DB}$ | $DE$, $\angle ADB$-এর সমদ্বিখণ্ডক (উপপাদ্য ৩০) |
| ২. $\triangle ADC$-এ $\dfrac{AF}{FC}=\dfrac{DA}{DC}$ | $DF$, $\angle ADC$-এর সমদ্বিখণ্ডক (উপপাদ্য ৩০) |
| ৩. $\dfrac{DA}{DB}=\dfrac{DA}{DC}$ | $AD$ মধ্যমা, তাই $DB=DC$ |
| ৪. $\therefore \dfrac{AE}{EB}=\dfrac{AF}{FC}$ | ধাপ ১, ২ ও ৩ থেকে |
| ৫. $\therefore EF\parallel BC$ **(প্রমাণিত)** | $EF$ রেখা $AB$ ও $AC$-কে সমান অনুপাতে ভাগ করেছে (উপপাদ্য ২৯) |
:::
:::

