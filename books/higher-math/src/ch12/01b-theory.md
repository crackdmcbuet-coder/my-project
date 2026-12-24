### সমান ভেক্টর

::: concept একই নির্দেশ, আলাদা জায়গা
মাঠের দুই জায়গায় দাঁড়ানো দুজনকে বলা হলো, "পূর্ব দিকে সোজা $5$ মি যাও।" দুজনের শুরু ও শেষের জায়গা আলাদা, কিন্তু সরণ একই: পূর্ব দিকে $5$ মি। তাই ভেক্টর দুটি সমান। অর্থাৎ ভেক্টর **কোথায় আঁকা** সেটি জরুরি নয়; জরুরি শুধু **দৈর্ঘ্য ও দিক**।
:::

::: formula সংজ্ঞা: সমান ভেক্টর
$\underline{u}$ ও $\underline{v}$ সমান ($\underline{u}=\underline{v}$) হবে যদি নিচের **তিনটি শর্তই** খাটে:

- **(ক) দৈর্ঘ্য সমান:** $\lvert\underline{u}\rvert=\lvert\underline{v}\rvert$
- **(খ) ধারক মেলে:** $\underline{u}$ ও $\underline{v}$-এর ধারক একই সরলরেখা অথবা পরস্পর সমান্তরাল
- **(গ) দিক এক:** $\underline{u}$ ও $\underline{v}$-এর দিক একই মুখী
:::

::: fig চিত্র: $\overrightarrow{AB}=\underline{u}$ ও $\overrightarrow{CD}=\underline{v}$ সমান; বাঁয়ে ধারক একই, ডানে ধারক সমান্তরাল
<svg viewBox="0 0 530 155" width="510" class="anim">
<line x1="8" y1="80" x2="292" y2="80" class="dash aux s3"/>
<line x1="30" y1="80" x2="120" y2="80" pathLength="1" class="thick arrow draw s1"/>
<text x="30" y="100" class="lbl s1" text-anchor="middle">A</text>
<text x="120" y="100" class="lbl s1" text-anchor="middle">B</text>
<text x="75" y="68" class="lbl b s1" text-anchor="middle" text-decoration="underline">u</text>
<line x1="170" y1="80" x2="260" y2="80" pathLength="1" class="hl thick arrow draw s2"/>
<text x="170" y="100" class="lbl s2" text-anchor="middle">C</text>
<text x="260" y="100" class="lbl s2" text-anchor="middle">D</text>
<text x="215" y="68" class="lbl b s2" text-anchor="middle" text-decoration="underline">v</text>
<text x="150" y="140" class="bn tA s3" text-anchor="middle">একই ধারক</text>
<line x1="345" y1="45" x2="522" y2="45" class="dash aux s6"/>
<line x1="345" y1="100" x2="522" y2="100" class="dash aux s6"/>
<line x1="380" y1="100" x2="470" y2="100" pathLength="1" class="thick arrow draw s4"/>
<text x="380" y="120" class="lbl s4" text-anchor="middle">A</text>
<text x="470" y="120" class="lbl s4" text-anchor="middle">B</text>
<text x="425" y="88" class="lbl b s4" text-anchor="middle" text-decoration="underline">u</text>
<line x1="380" y1="45" x2="470" y2="45" pathLength="1" class="hl thick arrow draw s5"/>
<text x="380" y="65" class="lbl s5" text-anchor="middle">C</text>
<text x="470" y="65" class="lbl s5" text-anchor="middle">D</text>
<text x="425" y="33" class="lbl b s5" text-anchor="middle" text-decoration="underline">v</text>
<text x="433" y="146" class="bn tA s6" text-anchor="middle">সমান্তরাল ধারক</text>
</svg>
:::

::: formula সমান্তরাল ভেক্টর
$\underline{u}$ ও $\underline{v}$-এর **ধারক একই বা সমান্তরাল** হলে ভেক্টর দুটিকে **সমান্তরাল ভেক্টর** বলে। এখানে দৈর্ঘ্য সমান হওয়ার বা দিক এক হওয়ার শর্ত নেই।
:::

::: formula সমতার তিনটি নিয়ম
- **(ক)** $\underline{u}=\underline{u}$
- **(খ)** $\underline{u}=\underline{v}$ হলে $\underline{v}=\underline{u}$
- **(গ)** $\underline{u}=\underline{v}$ এবং $\underline{v}=\underline{w}$ হলে $\underline{u}=\underline{w}$
:::

**কেন খাটে?** সংজ্ঞার তিন শর্ত (দৈর্ঘ্য, ধারক, দিক) মিলিয়ে দেখলেই হয়। (ক) প্রতিটি ভেক্টরের দৈর্ঘ্য, ধারক ও দিক তার নিজের সাথে মেলে। (খ) "$\underline{u}$-এর সাথে $\underline{v}$ মেলে" আর "$\underline{v}$-এর সাথে $\underline{u}$ মেলে" একই কথা। (গ) $\lvert\underline{u}\rvert=\lvert\underline{v}\rvert=\lvert\underline{w}\rvert$; $\underline{u}$ ও $\underline{w}$ দুটির ধারকই $\underline{v}$-এর ধারকের সাথে অভিন্ন বা সমান্তরাল, তাই তারা নিজেরাও অভিন্ন বা সমান্তরাল; আর দুটির দিকই $\underline{v}$-এর দিক।

### যেকোনো বিন্দু থেকে সমান ভেক্টর আঁকা

পাঠ্যবইয়ের **দ্রষ্টব্য**-টি পুরো অধ্যায়ে কাজে লাগে: একটি ভেক্টর $\underline{u}$ ও যেকোনো বিন্দু $P$ দেওয়া থাকলে $P$ থেকে $\underline{u}$-এর সমান একটি ভেক্টর আঁকা যায়। অর্থাৎ ভেক্টরকে তার দৈর্ঘ্য ও দিক ঠিক রেখে ইচ্ছেমতো জায়গায় সরিয়ে নেওয়া যায়।

::: steps $P$ থেকে $\overrightarrow{PQ}=\underline{u}$ আঁকা
1. **সমান্তরাল রেখা:** $P$ দিয়ে $\underline{u}$-এর ধারকের সমান্তরাল একটি সরলরেখা টানো। ($P$ ধারকের উপরেই থাকলে ধারকটিই সেই রেখা।)
2. **দিক বাছাই:** রেখাটির উপর $P$ থেকে $\underline{u}$ যেদিকে, সেদিকে যাও।
3. **দৈর্ঘ্য কাটা:** ঐ দিকে $PQ=\lvert\underline{u}\rvert$ অংশ কেটে নাও এবং $Q$-তে তীরের মাথা দাও।
:::

::: fig চিত্র: $P$ বিন্দু থেকে $\underline{u}$-এর সমান ভেক্টর $\overrightarrow{PQ}$ আঁকা
<svg viewBox="0 0 400 220" width="380" class="anim">
<line x1="26" y1="120" x2="218" y2="40" class="dash thin"/>
<line x1="50" y1="110" x2="170" y2="60" class="thick arrow"/>
<circle cx="50" cy="110" r="3" class="dot"/>
<text x="50" y="131" class="lbl" text-anchor="middle">A</text>
<text x="174" y="80" class="lbl" text-anchor="middle">B</text>
<text x="103" y="75" class="lbl b" text-anchor="middle" text-decoration="underline">u</text>
<circle cx="190" cy="170" r="3" class="dot s1"/>
<text x="190" y="191" class="lbl s1" text-anchor="middle">P</text>
<line x1="142" y1="190" x2="370" y2="95" pathLength="1" class="aux draw s2"/>
<path d="M 302.6 105 A 130 130 0 0 1 317.4 146.4" pathLength="1" class="arc draw s3"/>
<line x1="190" y1="170" x2="310" y2="120" pathLength="1" class="hl thick arrow draw s4"/>
<text x="326" y="136" class="lbl s4" text-anchor="middle">Q</text>
<text x="243" y="135" class="lbl b s4" text-anchor="middle" text-decoration="underline">u</text>
</svg>
:::

**কেন $\overrightarrow{PQ}=\underline{u}$?** অঙ্কন অনুসারে (ক) $PQ=\lvert\underline{u}\rvert$, (খ) $PQ$ রেখা $\underline{u}$-এর ধারকের সমান্তরাল বা তার সাথে অভিন্ন, (গ) দিক একই। সমতার তিনটি শর্তই পূরণ হলো। $P$ দিয়ে এমন রেখা একটিই, আর তার উপর ঐ দিকে ঐ দূরত্বে বিন্দুও একটিই; তাই $Q$ বিন্দুটি নির্দিষ্ট।

### বিপরীত ভেক্টর

::: concept একই পথে উল্টো যাত্রা
স্কুলে যেতে $3$ কিমি দক্ষিণে গেলে, ফিরতে $3$ কিমি উত্তরে। পথের দৈর্ঘ্য এক, রেখাও এক, শুধু দিক উল্টো। এমন দুটি সরণ পরস্পরের বিপরীত ভেক্টর।
:::

::: formula সংজ্ঞা: বিপরীত ভেক্টর
$\underline{v}$-কে $\underline{u}$-এর **বিপরীত ভেক্টর** বলা হয় যদি

- **(ক) দৈর্ঘ্য সমান:** $\lvert\underline{v}\rvert=\lvert\underline{u}\rvert$
- **(খ) ধারক মেলে:** $\underline{v}$ ও $\underline{u}$-এর ধারক একই সরলরেখা অথবা পরস্পর সমান্তরাল
- **(গ) দিক উল্টো:** $\underline{v}$-এর দিক $\underline{u}$-এর দিকের বিপরীত

$\underline{u}$-এর বিপরীত ভেক্টরকে লেখা হয় $-\underline{u}$। বিশেষ করে,
$$\underline{u}=\overrightarrow{AB}\ \text{ হলে }\ {-\underline{u}}=\overrightarrow{BA}$$
:::

::: fig চিত্র: বাঁয়ে $\underline{v}=\overrightarrow{CD}$ হলো $\underline{u}=\overrightarrow{AB}$-এর বিপরীত; ডানে একই রেখাংশ $AB$-এর দুই দিক (বোঝার সুবিধায় উপরে-নিচে আলাদা করে আঁকা)
<svg viewBox="0 0 530 170" width="510" class="anim">
<line x1="40" y1="120" x2="160" y2="70" pathLength="1" class="thick arrow draw s1"/>
<text x="40" y="141" class="lbl s1" text-anchor="middle">A</text>
<text x="160" y="58" class="lbl s1" text-anchor="middle">B</text>
<text x="93" y="86" class="lbl b s1" text-anchor="middle" text-decoration="underline">u</text>
<line x1="280" y1="70" x2="160" y2="120" pathLength="1" class="hl thick arrow draw s2"/>
<text x="286" y="58" class="lbl s2" text-anchor="middle">C</text>
<text x="156" y="141" class="lbl s2" text-anchor="middle">D</text>
<text x="236" y="112" class="lbl b s2" text-anchor="middle" text-decoration="underline">v</text>
<line x1="380" y1="65" x2="490" y2="65" pathLength="1" class="thick arrow draw s3"/>
<text x="366" y="70" class="lbl s3" text-anchor="middle">A</text>
<text x="504" y="70" class="lbl s3" text-anchor="middle">B</text>
<text x="435" y="52" class="lbl b s3" text-anchor="middle" text-decoration="underline">u</text>
<line x1="490" y1="120" x2="380" y2="120" pathLength="1" class="hl thick arrow draw s4"/>
<text x="366" y="125" class="lbl s4" text-anchor="middle">A</text>
<text x="504" y="125" class="lbl s4" text-anchor="middle">B</text>
<text x="428" y="107" class="num b s4" text-anchor="middle">−</text>
<text x="439" y="107" class="lbl b s4" text-anchor="middle" text-decoration="underline">u</text>
</svg>
:::

**দুটি জরুরি কথা:**

- **সম্পর্কটি পারস্পরিক।** $\underline{v}$ যদি $\underline{u}$-এর বিপরীত হয়, তবে $\underline{u}$-ও $\underline{v}$-এর বিপরীত; কারণ "দৈর্ঘ্য সমান, ধারক মেলে, দিক উল্টো" কথাটি দুদিক থেকেই এক।
- **বিপরীত ভেক্টর একটিই।** $\underline{v}$ ও $\underline{w}$ দুটিই $\underline{u}$-এর বিপরীত হলে $\underline{v}=\underline{w}$। কারণ দুটিরই দৈর্ঘ্য $\lvert\underline{u}\rvert$, দুটিরই ধারক $\underline{u}$-এর ধারকের সাথে অভিন্ন বা সমান্তরাল, আর দুটিরই দিক $\underline{u}$-এর উল্টো, অর্থাৎ নিজেদের মধ্যে একই মুখী। তাই $-\underline{u}$ লিখলে একটি নির্দিষ্ট ভেক্টরই বোঝায়।

::: tree সমান্তরাল ভেক্টরের ভেতরে কে কোথায়
- **সমান্তরাল ভেক্টর** — ধারক একই বা সমান্তরাল
  - **একই দিক**
    - **সমান ভেক্টর** — দৈর্ঘ্যও সমান: $\underline{v}=\underline{u}$
    - **শুধু সমান্তরাল** — দৈর্ঘ্য অসমান
  - **উল্টো দিক**
    - **বিপরীত ভেক্টর** — দৈর্ঘ্য সমান: $\underline{v}=-\underline{u}$
    - **শুধু সমান্তরাল** — দৈর্ঘ্য অসমান
:::

::: warn দৈর্ঘ্য সমান মানেই ভেক্টর সমান নয়
$\lvert\underline{u}\rvert=\lvert\underline{v}\rvert$ থেকে $\underline{u}=\underline{v}$ লেখা যায় না; দিক মিলিয়ে দেখতে হবে। আবার "বিপরীত ভেক্টর" বলতে শুধু উল্টো দিক বোঝায় না, দৈর্ঘ্যও সমান হতে হবে। $-\underline{u}$ মানে ঋণাত্মক দৈর্ঘ্যও নয়: $\lvert-\underline{u}\rvert=\lvert\underline{u}\rvert$।
:::

::: example বাড়তি উদাহরণ গ: ছক দেখে সমান ও বিপরীত ভেক্টর চেনা
ছকের $\underline{b}$, $\underline{c}$, $\underline{d}$, $\underline{e}$-এর মধ্যে কোনটি $\underline{a}$-এর সমান, কোনটি বিপরীত, কোনটি শুধু সমান্তরাল, আর কোনটি কোনোটিই নয়?

::: fig চিত্র: ছক কাগজে পাঁচটি ভেক্টর
<svg viewBox="0 0 360 216" width="400" class="anim">
<line x1="12" y1="12" x2="12" y2="204" class="grid"/>
<line x1="36" y1="12" x2="36" y2="204" class="grid"/>
<line x1="60" y1="12" x2="60" y2="204" class="grid"/>
<line x1="84" y1="12" x2="84" y2="204" class="grid"/>
<line x1="108" y1="12" x2="108" y2="204" class="grid"/>
<line x1="132" y1="12" x2="132" y2="204" class="grid"/>
<line x1="156" y1="12" x2="156" y2="204" class="grid"/>
<line x1="180" y1="12" x2="180" y2="204" class="grid"/>
<line x1="204" y1="12" x2="204" y2="204" class="grid"/>
<line x1="228" y1="12" x2="228" y2="204" class="grid"/>
<line x1="252" y1="12" x2="252" y2="204" class="grid"/>
<line x1="276" y1="12" x2="276" y2="204" class="grid"/>
<line x1="300" y1="12" x2="300" y2="204" class="grid"/>
<line x1="324" y1="12" x2="324" y2="204" class="grid"/>
<line x1="348" y1="12" x2="348" y2="204" class="grid"/>
<line x1="12" y1="12" x2="348" y2="12" class="grid"/>
<line x1="12" y1="36" x2="348" y2="36" class="grid"/>
<line x1="12" y1="60" x2="348" y2="60" class="grid"/>
<line x1="12" y1="84" x2="348" y2="84" class="grid"/>
<line x1="12" y1="108" x2="348" y2="108" class="grid"/>
<line x1="12" y1="132" x2="348" y2="132" class="grid"/>
<line x1="12" y1="156" x2="348" y2="156" class="grid"/>
<line x1="12" y1="180" x2="348" y2="180" class="grid"/>
<line x1="12" y1="204" x2="348" y2="204" class="grid"/>
<line x1="36" y1="84" x2="108" y2="36" class="thick arrow s1"/>
<circle cx="36" cy="84" r="2.5" class="dot s1"/>
<text x="62" y="54" class="lbl b s1" text-anchor="middle" text-decoration="underline">a</text>
<line x1="156" y1="84" x2="228" y2="36" class="thick sA arrow s2"/>
<circle cx="156" cy="84" r="2.5" class="dot s2"/>
<text x="182" y="54" class="lbl b s2" text-anchor="middle" text-decoration="underline">b</text>
<line x1="324" y1="36" x2="252" y2="84" class="thick sB arrow s3"/>
<circle cx="324" cy="36" r="2.5" class="dot s3"/>
<text x="278" y="54" class="lbl b s3" text-anchor="middle" text-decoration="underline">c</text>
<line x1="36" y1="132" x2="108" y2="180" class="thick sD arrow s4"/>
<circle cx="36" cy="132" r="2.5" class="dot s4"/>
<text x="84" y="150" class="lbl b s4" text-anchor="middle" text-decoration="underline">d</text>
<line x1="156" y1="204" x2="300" y2="108" class="thick sC arrow s5"/>
<circle cx="156" cy="204" r="2.5" class="dot s5"/>
<text x="218" y="150" class="lbl b s5" text-anchor="middle" text-decoration="underline">e</text>
</svg>
:::

::: sol
প্রতিটি তীরের আদিবিন্দু থেকে অন্তবিন্দুতে যেতে কত ঘর ডানে/বাঁয়ে ও কত ঘর উপরে/নিচে যেতে হয়, গুনে নিই। এই দুই সংখ্যাকে সমকোণী ত্রিভুজের দুই বাহু ধরলে পিথাগোরাসের সূত্রে দৈর্ঘ্য পাওয়া যায়।

| ভেক্টর | চলন | দৈর্ঘ্য (ঘর) | $\underline{a}$-এর তুলনায় |
|---|:---|---|:---|
| $\underline{a}$ | $3$ ডানে, $2$ উপরে | $\sqrt{9+4}=\sqrt{13}$ | — |
| $\underline{b}$ | $3$ ডানে, $2$ উপরে | $\sqrt{13}$ | দৈর্ঘ্য ও দিক এক: **সমান** |
| $\underline{c}$ | $3$ বাঁয়ে, $2$ নিচে | $\sqrt{13}$ | ধারক সমান্তরাল, দিক উল্টো: **বিপরীত** |
| $\underline{d}$ | $3$ ডানে, $2$ নিচে | $\sqrt{13}$ | ধারক সমান্তরাল নয়: **কোনোটিই নয়** |
| $\underline{e}$ | $6$ ডানে, $4$ উপরে | $\sqrt{36+16}=2\sqrt{13}$ | দিক এক, দৈর্ঘ্য দ্বিগুণ: **শুধু সমান্তরাল** |

**উত্তর:** $\underline{b}=\underline{a}$; $\underline{c}=-\underline{a}$; $\underline{e}$ শুধু $\underline{a}$-এর সমান্তরাল; $\underline{d}$ কোনোটিই নয় (দৈর্ঘ্য সমান হলেও)।
:::
:::

::: example বাড়তি উদাহরণ ঘ: সামান্তরিকের বাহু ও কর্ণে সমান ভেক্টর
$ABCD$ সামান্তরিকের কর্ণ দুটি $O$ বিন্দুতে ছেদ করে। (ক) $\overrightarrow{AB}$, $\overrightarrow{AD}$ ও $\overrightarrow{AO}$-এর প্রতিটির সমান একটি করে ভেক্টর লেখো। (খ) $\overrightarrow{AB}=\underline{u}$ হলে $\overrightarrow{CD}$ কত? (গ) $\overrightarrow{AO}$ ও $\overrightarrow{BO}$ কি সমান্তরাল?

::: sol
::: fig চিত্র: একই রঙের তীরগুলো সমান ভেক্টর
<svg viewBox="0 0 340 225" width="330" class="anim">
<line x1="110" y1="50" x2="230" y2="170" class="dash thin s3"/>
<line x1="50" y1="170" x2="230" y2="170" class="sA thick arrow s1"/>
<line x1="110" y1="50" x2="290" y2="50" class="sA thick arrow s1"/>
<line x1="50" y1="170" x2="110" y2="50" class="sB thick arrow s2"/>
<line x1="230" y1="170" x2="290" y2="50" class="sB thick arrow s2"/>
<line x1="50" y1="170" x2="170" y2="110" class="sC thick arrow s3"/>
<line x1="170" y1="110" x2="290" y2="50" class="sC thick arrow s3"/>
<text x="38" y="184" class="lbl" text-anchor="middle">A</text>
<text x="240" y="188" class="lbl" text-anchor="middle">B</text>
<text x="302" y="44" class="lbl" text-anchor="middle">C</text>
<text x="98" y="44" class="lbl" text-anchor="middle">D</text>
<text x="170" y="136" class="lbl s3" text-anchor="middle">O</text>
<text x="140" y="192" class="lbl b s1" text-anchor="middle" text-decoration="underline">u</text>
</svg>
:::

**(ক)** সামান্তরিকের বিপরীত বাহু সমান ও সমান্তরাল, আর কর্ণ দুটি পরস্পরকে সমদ্বিখণ্ডিত করে।

- $AB=DC$, $AB\parallel DC$ এবং $A\to B$ ও $D\to C$ একই মুখী। $\therefore \overrightarrow{AB}=\overrightarrow{DC}$
- $AD=BC$, $AD\parallel BC$ এবং দিক একই মুখী। $\therefore \overrightarrow{AD}=\overrightarrow{BC}$
- $AO=OC$, দুটির ধারকই $AC$ রেখা এবং দিক একই মুখী। $\therefore \overrightarrow{AO}=\overrightarrow{OC}$

**(খ)** $\overrightarrow{DC}=\overrightarrow{AB}=\underline{u}$, আর $\overrightarrow{CD}$ হলো $\overrightarrow{DC}$-এর বিপরীত। $\therefore \overrightarrow{CD}=-\underline{u}$

**(গ)** না। এদের ধারক $AC$ ও $BD$ রেখা দুটি $O$ বিন্দুতে ছেদ করে, তাই তারা অভিন্নও নয়, সমান্তরালও নয়।

**উত্তর:** (ক) $\overrightarrow{AB}=\overrightarrow{DC}$, $\overrightarrow{AD}=\overrightarrow{BC}$, $\overrightarrow{AO}=\overrightarrow{OC}$; (খ) $\overrightarrow{CD}=-\underline{u}$; (গ) না।
:::
:::

::: tip অক্ষরের ক্রমই দিক
$ABCD$ সামান্তরিকে $\overrightarrow{AB}=\overrightarrow{DC}$, কিন্তু $\overrightarrow{AB}=\overrightarrow{CD}$ নয়, বরং $\overrightarrow{AB}=-\overrightarrow{CD}$। দুই অক্ষর উল্টে লিখলেই সামনে $-$ চিহ্ন আসে: $\overrightarrow{BA}=-\overrightarrow{AB}$। জ্যামিতিক প্রমাণে এই ছোট্ট কৌশলটি বারবার লাগবে।
:::
