### উপপাদ্য ৩৬: একই ভূমির উপর ত্রিভুজ

::: concept শীর্ষবিন্দু সরালে কী হয়?
দুটি সমান্তরাল রেললাইন ভাবো। নিচের লাইনে ত্রিভুজের ভূমি $BC$ আটকানো, আর শীর্ষবিন্দুটি উপরের লাইন ধরে হাঁটছে। ত্রিভুজটি হেলে যায়, লম্বাটে হয়, কিন্তু লাইন দুটির দূরত্ব বদলায় না বলে **উচ্চতা একই থাকে**। ভূমি এক, উচ্চতা এক, তাই $\dfrac12\times$ ভূমি $\times$ উচ্চতাও এক।
:::

::: fig চিত্র: শীর্ষ $P$, $Q$ বা $R$ যেখানেই থাকুক, ক্ষেত্রফল একই (ওয়েব সংস্করণে শীর্ষবিন্দু চলমান)
<svg viewBox="0 0 380 210" width="350">
<line x1="30" y1="50" x2="355" y2="50" class="aux"/>
<line x1="30" y1="160" x2="355" y2="160" class="aux"/>
<polygon points="80,50 100,160 220,160" class="fillA sA"><animate attributeName="points" values="80,50 100,160 220,160;320,50 100,160 220,160;80,50 100,160 220,160" dur="8s" repeatCount="indefinite"/></polygon>
<polygon points="190,50 100,160 220,160" class="sB"/>
<polygon points="320,50 100,160 220,160" class="sC"/>
<line x1="345" y1="56" x2="345" y2="154" class="thin arrow2"/>
<text x="80" y="40" class="lbl tA" text-anchor="middle">P</text>
<text x="190" y="40" class="lbl tB" text-anchor="middle">Q</text>
<text x="320" y="40" class="lbl tC" text-anchor="middle">R</text>
<text x="100" y="178" class="lbl" text-anchor="middle">B</text>
<text x="220" y="178" class="lbl" text-anchor="middle">C</text>
<text x="336" y="110" class="lbl" text-anchor="end">h</text>
</svg>
:::

::: formula উপপাদ্য ৩৬
একই ভূমির উপর এবং একই সমান্তরাল রেখাযুগলের মধ্যে আঁকা সব ত্রিভুজক্ষেত্রের ক্ষেত্রফল সমান।
:::

::: fig চিত্র: উপপাদ্য ৩৬
<svg viewBox="0 0 370 220" width="350" class="anim">
<line x1="35" y1="50" x2="340" y2="50"/>
<polygon points="110,50 60,170 250,170" class="fillA s1"/>
<polygon points="310,50 60,170 250,170" class="fillB s2"/>
<polygon points="110,50 60,170 250,170" class="s1"/>
<line x1="60" y1="170" x2="60" y2="50" pathLength="1" class="draw s3 aux"/>
<line x1="250" y1="170" x2="250" y2="50" pathLength="1" class="draw s4 aux"/>
<path d="M60 158 h12 v12" class="thin s3"/>
<path d="M60 62 h12 v-12" class="thin s3"/>
<path d="M250 158 h-12 v12" class="thin s4"/>
<path d="M250 62 h-12 v-12" class="thin s4"/>
<text x="60" y="40" class="lbl s3" text-anchor="middle">E</text>
<text x="110" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="250" y="40" class="lbl s4" text-anchor="middle">F</text>
<text x="310" y="40" class="lbl s2" text-anchor="middle">D</text>
<text x="52" y="188" class="lbl" text-anchor="middle">B</text>
<text x="258" y="188" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DBC$ একই ভূমি $BC$ এর উপর এবং একই সমান্তরাল রেখাযুগল $BC$ ও $AD$ এর মধ্যে অবস্থিত। প্রমাণ করতে হবে যে, $\triangle ABC$ এর ক্ষেত্রফল $=\triangle DBC$ এর ক্ষেত্রফল।

**অঙ্কন:** $BC$ এর $B$ ও $C$ বিন্দুতে যথাক্রমে $BE$ ও $CF$ লম্ব আঁকি। $BE$, $DA$ এর বর্ধিতাংশকে $E$ বিন্দুতে এবং $CF$, $AD$ রেখাকে $F$ বিন্দুতে ছেদ করে। ফলে $EBCF$ একটি আয়তক্ষেত্র।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $EBCF$ আয়তক্ষেত্র, তাই $BE=CF$ | $EF\parallel BC$ এবং $BE$, $CF$ উভয়ই $BC$ এর উপর লম্ব |
| ২. $\triangle ABC$ এর ভূমি $BC$ ও উচ্চতা $BE$ | $A$ ও $E$ একই রেখা $AD$ এর উপর, আর $AD\parallel BC$; তাই $BC$ থেকে দুটির দূরত্ব সমান |
| ৩. $\triangle ABC=\dfrac12\times BC\times BE$ | ত্রিভুজের ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা |
| ৪. $\triangle DBC$ এর ভূমি $BC$ ও উচ্চতা $CF$ | $D$ ও $F$ একই রেখা $AD$ এর উপর |
| ৫. $\triangle DBC=\dfrac12\times BC\times CF$, অর্থাৎ $\triangle DBC=\dfrac12\times BC\times BE$ | ধাপ ১ থেকে $CF=BE$ |
| ৬. $\triangle ABC$ এর ক্ষেত্রফল $=\triangle DBC$ এর ক্ষেত্রফল | ধাপ ৩ ও ৫ তুলনা করে **(প্রমাণিত)** |

::: warn স্থূলকোণী ত্রিভুজের উচ্চতা
উচ্চতা মানে শীর্ষ থেকে **ভূমির রেখা** পর্যন্ত লম্ব দূরত্ব, হেলানো বাহুর দৈর্ঘ্য নয়। চিত্রে $D$ থেকে লম্ব টানলে তা $BC$ এর বাইরে, বর্ধিতাংশে পড়ে; তবু উচ্চতা $CF$ এর সমানই থাকে। $DC$-কে উচ্চতা ধরা ভুল।
:::

::: tip ভূমি একই না হয়ে সমান হলেও চলে
প্রমাণে শুধু ভূমির দৈর্ঘ্য ও উচ্চতা লেগেছে। তাই একই সমান্তরাল রেখাযুগলের মধ্যে দুটি ত্রিভুজের **ভূমি সমান** হলেও ক্ষেত্রফল সমান। যেমন $\triangle ABC$-এর $BC$ বাহুর মধ্যবিন্দু $E$ হলে $\triangle ABE$ ও $\triangle AEC$ এর ভূমি সমান, উচ্চতাও একই। সম্পাদ্য ১৩-তে এটি কাজে লাগবে।
:::

::: example উদাহরণ ৪
$AD\parallel BC$ এবং $AC$ ও $BD$ পরস্পরকে $O$ বিন্দুতে ছেদ করে। $BC=10$ সেমি এবং $AD$ ও $BC$ এর মধ্যবর্তী লম্ব দূরত্ব $6$ সেমি।

(ক) $\triangle ABC$ ও $\triangle DBC$ এর ক্ষেত্রফল নির্ণয় করো।

(খ) প্রমাণ করো যে, $\triangle AOB=\triangle DOC$।

::: sol
::: fig চিত্র: $AD\parallel BC$
<svg viewBox="0 0 320 210" width="290" class="anim">
<polygon points="100,50 210,50 270,170 50,170"/>
<polygon points="100,50 50,170 156.7,90" class="fillA s3"/>
<polygon points="210,50 270,170 156.7,90" class="fillB s3"/>
<line x1="100" y1="50" x2="270" y2="170" pathLength="1" class="draw s1"/>
<line x1="210" y1="50" x2="50" y2="170" pathLength="1" class="draw s2"/>
<text x="94" y="40" class="lbl" text-anchor="middle">A</text>
<text x="216" y="40" class="lbl" text-anchor="middle">D</text>
<text x="42" y="188" class="lbl" text-anchor="middle">B</text>
<text x="278" y="188" class="lbl" text-anchor="middle">C</text>
<text x="157" y="113" class="lbl s2" text-anchor="middle">O</text>
<text x="160" y="190" class="num" text-anchor="middle">10</text>
</svg>
:::

**(ক)** দুটি ত্রিভুজেরই ভূমি $BC=10$ সেমি, উচ্চতা $6$ সেমি।

$\triangle ABC=\triangle DBC=\dfrac12\times10\times6=30$ বর্গ সেমি।

**(খ)** $\triangle ABC=\triangle DBC$ [উপপাদ্য ৩৬: একই ভূমি $BC$, $AD\parallel BC$]

উভয় পক্ষ থেকে সাধারণ অংশ $\triangle OBC$ বাদ দিই:
$$\begin{aligned}
\triangle ABC-\triangle OBC &= \triangle DBC-\triangle OBC \\
\therefore\ \triangle AOB &= \triangle DOC
\end{aligned}$$
**(প্রমাণিত)**

**উত্তর:** (ক) প্রত্যেকটির ক্ষেত্রফল $30$ বর্গ সেমি
:::
:::

::: tip সাধারণ অংশ যোগ-বিয়োগ
সমান দুটি ক্ষেত্র থেকে একই অংশ বাদ দিলে বা একই অংশ যোগ করলে ফলও সমান। ক্ষেত্রফলের অনেক প্রমাণ এই এক কৌশলেই শেষ হয়।
:::

### অনুসিদ্ধান্ত ১: উপপাদ্য ৩৬ এর উল্টো দিক

উপপাদ্য ৩৬ বলে: সমান্তরাল হলে ক্ষেত্রফল সমান। এবার উল্টো প্রশ্ন: ক্ষেত্রফল সমান জানলে কি রেখা দুটি সমান্তরাল বলা যায়? যায়, যদি ত্রিভুজগুলো ভূমির **একই পাশে** থাকে।

::: formula অনুসিদ্ধান্ত ১
একই ভূমির একই পাশে অবস্থিত ত্রিভুজক্ষেত্রগুলোর ক্ষেত্রফল সমান হলে, তারা একই সমান্তরাল রেখাযুগলের মধ্যে থাকে।
:::

পাঠ্যবইয়ে এর প্রমাণ দেওয়া নেই; যুক্তিটি ছোট, তাই দেখে নাও।

::: fig চিত্র: অনুসিদ্ধান্ত ১
<svg viewBox="0 12 330 190" width="270" class="anim">
<line x1="40" y1="170" x2="295" y2="170"/>
<polygon points="110,60 60,170 210,170" class="fillA s1"/>
<polygon points="250,60 60,170 210,170" class="fillB s2"/>
<polygon points="110,60 60,170 210,170" class="s1"/>
<line x1="110" y1="60" x2="110" y2="170" class="dash aux s3"/>
<line x1="250" y1="60" x2="250" y2="170" class="dash aux s3"/>
<path d="M110 158 h12 v12" class="thin s3"/>
<path d="M250 158 h12 v12" class="thin s3"/>
<line x1="110" y1="60" x2="250" y2="60" pathLength="1" class="draw s4 hl"/>
<text x="106" y="48" class="lbl s1" text-anchor="middle">A</text>
<text x="254" y="48" class="lbl s2" text-anchor="middle">D</text>
<text x="56" y="188" class="lbl" text-anchor="middle">B</text>
<text x="210" y="188" class="lbl" text-anchor="middle">C</text>
<text x="110" y="188" class="lbl s3" text-anchor="middle">P</text>
<text x="250" y="188" class="lbl s3" text-anchor="middle">Q</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DBC$ একই ভূমি $BC$ এর একই পাশে এবং তাদের ক্ষেত্রফল সমান। প্রমাণ করতে হবে, $AD\parallel BC$।

**অঙ্কন:** $A$ ও $D$ থেকে $BC$ বা তার বর্ধিতাংশের উপর যথাক্রমে $AP$ ও $DQ$ লম্ব আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac12\times BC\times AP=\dfrac12\times BC\times DQ$ | ত্রিভুজ দুটির ক্ষেত্রফল সমান |
| ২. $AP=DQ$ | উভয় পক্ষকে $\dfrac12\times BC$ দিয়ে ভাগ করে |
| ৩. $AP\parallel DQ$ | উভয়ই $BC$ রেখার উপর লম্ব |
| ৪. $APQD$ একটি সামান্তরিক | $A,D$ রেখার একই পাশে এবং বিপরীত বাহু $AP$, $DQ$ সমান ও সমান্তরাল |
| ৫. $AD\parallel PQ$, অর্থাৎ $AD\parallel BC$ | সামান্তরিকের বিপরীত বাহু সমান্তরাল **(প্রমাণিত)** |

::: warn "একই পাশে" শর্তটি বাদ দিয়ো না
$A$ যদি $BC$ এর উপরে আর $D$ নিচে থাকে, তবে ক্ষেত্রফল সমান হলেও $AD$ রেখা $BC$-কে ছেদ করে। তখন $AD\parallel BC$ হয় না।
:::

::: example উদাহরণ ৫
$\triangle ABC$ ও $\triangle DBC$ একই ভূমি $BC=8$ সেমি এর একই পাশে। প্রত্যেকটির ক্ষেত্রফল $24$ বর্গ সেমি। দেখাও যে $AD\parallel BC$ এবং $AD$ ও $BC$ এর লম্ব দূরত্ব নির্ণয় করো।

::: sol
ত্রিভুজ দুটি একই ভূমির একই পাশে এবং ক্ষেত্রফল সমান। অতএব অনুসিদ্ধান্ত ১ অনুযায়ী $AD\parallel BC$। **(দেখানো হলো)**

লম্ব দূরত্ব $h$ সেমি হলে, এটিই ত্রিভুজ দুটির উচ্চতা:
$$\begin{aligned}
\frac12\times8\times h &= 24 \\
4h &= 24 \\
h &= 6
\end{aligned}$$
**উত্তর:** $6$ সেমি
:::
:::

### অনুসিদ্ধান্ত ২: ত্রিভুজ সামান্তরিকের অর্ধেক

::: concept কর্ণ বরাবর কাটো
কাগজের একটি সামান্তরিক কর্ণ বরাবর কাটলে হুবহু একই রকম দুটি ত্রিভুজ পাও। তাই প্রতিটি ত্রিভুজ সামান্তরিকের ঠিক অর্ধেক। আর উপপাদ্য ৩৬ বলছে, শীর্ষ সমান্তরাল রেখা ধরে সরালেও ত্রিভুজটির ক্ষেত্রফল ওই অর্ধেকই থাকে।
:::

::: formula অনুসিদ্ধান্ত ২
একটি ত্রিভুজ ও একটি সামান্তরিক একই ভূমির উপর এবং একই সমান্তরাল রেখাযুগলের মধ্যে থাকলে,
$$\text{ত্রিভুজের ক্ষেত্রফল}=\frac12\times\text{সামান্তরিকের ক্ষেত্রফল}$$
:::

::: fig চিত্র: অনুসিদ্ধান্ত ২
<svg viewBox="0 0 340 220" width="320" class="anim">
<line x1="50" y1="50" x2="320" y2="50" class="thin"/>
<polygon points="90,50 270,50 230,170 50,170" class="fillA s1"/>
<line x1="90" y1="50" x2="230" y2="170" pathLength="1" class="draw s2 hl"/>
<polygon points="200,50 50,170 230,170" class="fillC s3"/>
<line x1="90" y1="50" x2="230" y2="170" class="hl s3"/>
<text x="90" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="270" y="40" class="lbl s1" text-anchor="middle">D</text>
<text x="200" y="40" class="lbl s3" text-anchor="middle">P</text>
<text x="42" y="188" class="lbl s1" text-anchor="middle">B</text>
<text x="238" y="188" class="lbl s1" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** সামান্তরিক $ABCD$ ও $\triangle PBC$ একই ভূমি $BC$ এর উপর এবং একই সমান্তরাল রেখাযুগল $BC$ ও $AD$ এর মধ্যে অবস্থিত ($P$, $AD$ রেখার যেকোনো বিন্দু)। প্রমাণ করতে হবে, $\triangle PBC=\dfrac12$ সামান্তরিক $ABCD$।

**অঙ্কন:** কর্ণ $AC$ আঁকি।

**প্রমাণ:** পাঠ্যবইয়ে শুধু ইঙ্গিত (ধাপ ১–৩) আছে; ধাপ ৪–৫ যোগ করে যুক্তিটি সম্পূর্ণ করা হলো।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$ ও $\triangle ADC$-এ $AB=DC$, $BC=AD$, $AC$ সাধারণ বাহু | সামান্তরিকের বিপরীত বাহু সমান |
| ২. $\triangle ABC\cong\triangle ADC$, তাই ক্ষেত্রফলও সমান | বাহু-বাহু-বাহু সর্বসমতা |
| ৩. $\triangle ABC=\dfrac12$ সামান্তরিক $ABCD$ | $\triangle ABC+\triangle ADC$ = সামান্তরিক $ABCD$ |
| ৪. $\triangle PBC=\triangle ABC$ | উপপাদ্য ৩৬: একই ভূমি $BC$, একই সমান্তরাল যুগল |
| ৫. $\triangle PBC=\dfrac12$ সামান্তরিক $ABCD$ | ধাপ ৩ ও ৪ থেকে **(প্রমাণিত)** |

::: tip সামান্তরিকের সূত্রও পেয়ে গেলে
সামান্তরিক $=2\triangle ABC=2\times\dfrac12\times BC\times h=BC\times h$। অর্থাৎ **সামান্তরিকের ক্ষেত্রফল = ভূমি × উচ্চতা**।
:::

::: example উদাহরণ ৬
সামান্তরিক $ABCD$ এর ক্ষেত্রফল $56$ বর্গ সেমি এবং $BC=8$ সেমি। $P$, $AD$ বাহুর উপর যেকোনো বিন্দু।

(ক) $\triangle PBC$ এর ক্ষেত্রফল কত?  (খ) $AD$ ও $BC$ এর লম্ব দূরত্ব কত?  (গ) $\triangle ABP+\triangle PCD$ কত?

::: sol
**(ক)** অনুসিদ্ধান্ত ২ অনুযায়ী $\triangle PBC=\dfrac12\times56=28$ বর্গ সেমি।

**(খ)** সামান্তরিকের ক্ষেত্রফল = ভূমি × উচ্চতা, তাই $8\times h=56$, $\therefore h=7$ সেমি।

**(গ)** সামান্তরিক থেকে $\triangle PBC$ বাদ দিলে বাকি দুটি ত্রিভুজ থাকে:

$\triangle ABP+\triangle PCD=56-28=28$ বর্গ সেমি।

**উত্তর:** (ক) $28$ বর্গ সেমি, (খ) $7$ সেমি, (গ) $28$ বর্গ সেমি
:::
:::

### উপপাদ্য ৩৭: একই ভূমির উপর সামান্তরিক

::: concept তাসের গাদা হেলিয়ে দাও
টেবিলে এক গাদা তাস সোজা করে রাখো; পাশ থেকে দেখতে আয়তক্ষেত্র। এবার গাদাটি একপাশে হেলিয়ে দাও; পাশ থেকে সামান্তরিক দেখাবে। তাস কমেনি, বাড়েওনি; নিচের তাসটি (ভূমি) আর গাদার উচ্চতাও একই। তাই পাশের ক্ষেত্রফলও একই।
:::

::: fig চিত্র: $\triangle AHD$ কেটে $\triangle BGC$ এর জায়গায় বসালে সামান্তরিক $ABCD$ আয়তক্ষেত্র $HGCD$ হয়ে যায়
<svg viewBox="0 0 320 200" width="310" class="anim">
<polygon points="60,150 210,150 250,50 100,50" class="fillA"/>
<line x1="100" y1="50" x2="100" y2="150" class="dash aux s1"/>
<path d="M100 138 h12 v12" class="thin s1"/>
<polygon points="60,150 100,150 100,50" class="fillB s2"/>
<polygon points="210,150 250,150 250,50" class="fillC s4"/>
<polygon points="60,150 100,150 100,50" class="fillB sB s3"><animateTransform attributeName="transform" type="translate" values="0 0;0 0;150 0;150 0;0 0" dur="7s" repeatCount="indefinite"/></polygon>
<line x1="120" y1="105" x2="190" y2="105" class="hl arrow s3"/>
<text x="52" y="168" class="lbl" text-anchor="middle">A</text>
<text x="100" y="168" class="lbl s1" text-anchor="middle">H</text>
<text x="210" y="168" class="lbl" text-anchor="middle">B</text>
<text x="256" y="168" class="lbl s4" text-anchor="middle">G</text>
<text x="96" y="40" class="lbl" text-anchor="middle">D</text>
<text x="254" y="40" class="lbl" text-anchor="middle">C</text>
</svg>
:::

::: formula উপপাদ্য ৩৭
একই ভূমির উপর এবং একই সমান্তরাল রেখাযুগলের মধ্যে অবস্থিত সব সামান্তরিকক্ষেত্রের ক্ষেত্রফল সমান।
:::

::: fig চিত্র: উপপাদ্য ৩৭
<svg viewBox="0 0 360 240" width="350" class="anim">
<line x1="35" y1="60" x2="315" y2="60"/>
<line x1="70" y1="190" x2="335" y2="190"/>
<polygon points="90,190 250,190 290,60 130,60" class="fillA s1"/>
<polygon points="90,190 250,190 215,60 55,60" class="fillB s2"/>
<polygon points="90,190 250,190 290,60 130,60" class="s1"/>
<line x1="90" y1="190" x2="290" y2="60" pathLength="1" class="draw s3 sA"/>
<line x1="90" y1="190" x2="215" y2="60" pathLength="1" class="draw s3 sB"/>
<line x1="290" y1="60" x2="290" y2="190" class="dash aux s4"/>
<line x1="215" y1="60" x2="215" y2="190" class="dash aux s4"/>
<path d="M290 178 h-12 v12" class="thin s4"/>
<path d="M215 178 h-12 v12" class="thin s4"/>
<text x="55" y="48" class="lbl s2" text-anchor="middle">F</text>
<text x="130" y="48" class="lbl s1" text-anchor="middle">D</text>
<text x="215" y="48" class="lbl s2" text-anchor="middle">E</text>
<text x="290" y="48" class="lbl s1" text-anchor="middle">C</text>
<text x="88" y="210" class="lbl" text-anchor="middle">A</text>
<text x="215" y="210" class="lbl s4" text-anchor="middle">K</text>
<text x="250" y="210" class="lbl" text-anchor="middle">B</text>
<text x="290" y="210" class="lbl s4" text-anchor="middle">L</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $ABCD$ ও $ABEF$ সামান্তরিকক্ষেত্র দুটি একই ভূমি $AB$ এর উপর এবং একই সমান্তরাল রেখাযুগল $AB$ ও $FC$ এর মধ্যে অবস্থিত। প্রমাণ করতে হবে যে, সামান্তরিক $ABCD$ এর ক্ষেত্রফল = সামান্তরিক $ABEF$ এর ক্ষেত্রফল।

**অঙ্কন:** $A,C$ ও $A,E$ যোগ করি। $E$ থেকে $AB$ এর উপর $EK$ লম্ব এবং $C$ থেকে $AB$ এর বর্ধিতাংশের উপর $CL$ লম্ব আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC=\dfrac12\times AB\times CL$ | ভূমি $AB$, উচ্চতা $CL$ |
| ২. $\triangle ABE=\dfrac12\times AB\times EK$ | ভূমি $AB$, উচ্চতা $EK$ |
| ৩. $CL=EK$ | $AL\parallel FC$; সমান্তরাল রেখার মধ্যবর্তী লম্ব দূরত্ব সর্বত্র সমান |
| ৪. $\triangle ABC=\triangle ABE$ | ধাপ ১, ২ ও ৩ থেকে |
| ৫. $\triangle ABC=\dfrac12$ সামান্তরিক $ABCD$ এবং $\triangle ABE=\dfrac12$ সামান্তরিক $ABEF$ | $AC$ ও $AE$ যথাক্রমে সামান্তরিক দুটির কর্ণ; কর্ণ সামান্তরিককে সমান দুই ভাগ করে |
| ৬. $\dfrac12$ সামান্তরিক $ABCD=\dfrac12$ সামান্তরিক $ABEF$ | ধাপ ৪ ও ৫ থেকে |
| ৭. সামান্তরিক $ABCD$ এর ক্ষেত্রফল = সামান্তরিক $ABEF$ এর ক্ষেত্রফল | উভয় পক্ষকে $2$ দিয়ে গুণ করে **(প্রমাণিত)** |

::: tip আয়তও সামান্তরিক
আয়তক্ষেত্র একধরনের সামান্তরিক। তাই একই ভূমি ও একই সমান্তরাল রেখাযুগলের মধ্যে আঁকা আয়তক্ষেত্র ও হেলানো সামান্তরিকের ক্ষেত্রফলও সমান। অধ্যায়ের শুরুর দুই ভাইয়ের জমির উত্তর এখানেই: ভূমি ও উচ্চতা সমান হলে জমির পরিমাণও সমান।
:::

::: example উদাহরণ ৭
সামান্তরিক $ABCD$ ও $ABEF$ একই ভূমি $AB=12$ সেমি এর উপর এবং একই সমান্তরাল রেখাযুগলের মধ্যে অবস্থিত। রেখা দুটির লম্ব দূরত্ব $5$ সেমি এবং $AD=8$ সেমি।

(ক) সামান্তরিক $ABEF$ এর ক্ষেত্রফল কত?  (খ) $AD$ ও $BC$ এর লম্ব দূরত্ব কত?

::: sol
**(ক)** সামান্তরিক $ABCD=AB\times$ উচ্চতা $=12\times5=60$ বর্গ সেমি।

উপপাদ্য ৩৭ অনুযায়ী সামান্তরিক $ABEF$ = সামান্তরিক $ABCD=60$ বর্গ সেমি।

**(খ)** এবার $AD$-কে ভূমি ধরো। ধরি, $AD$ ও $BC$ এর লম্ব দূরত্ব $d$ সেমি। ক্ষেত্রফল একই, তাই
$$\begin{aligned}
AD\times d &= 60 \\
8d &= 60 \\
d &= 7.5
\end{aligned}$$
**উত্তর:** (ক) $60$ বর্গ সেমি, (খ) $7.5$ সেমি
:::
:::

::: warn ক্ষেত্রফল সমান মানে পরিসীমা সমান নয়
একই ভূমি ও উচ্চতা রেখে আয়তক্ষেত্রকে যত হেলাবে, হেলানো বাহু তত লম্বা হবে, তাই পরিসীমা বাড়বে। কিন্তু ক্ষেত্রফল একই থাকবে।
:::

### চারটি ফল পাশাপাশি

::: compare কোনটি কখন ব্যবহার করবে
| ফল | কী জানা থাকে | কী পাও |
|---|---|---|
| উপপাদ্য ৩৬ | দুটি ত্রিভুজ, একই ভূমি, একই সমান্তরাল যুগল | ক্ষেত্রফল সমান |
| অনুসিদ্ধান্ত ১ | দুটি ত্রিভুজ, একই ভূমি, একই পাশ, ক্ষেত্রফল সমান | শীর্ষ দুটির সংযোগ রেখা $\parallel$ ভূমি |
| অনুসিদ্ধান্ত ২ | ত্রিভুজ ও সামান্তরিক, একই ভূমি, একই সমান্তরাল যুগল | ত্রিভুজ = সামান্তরিকের অর্ধেক |
| উপপাদ্য ৩৭ | দুটি সামান্তরিক, একই ভূমি, একই সমান্তরাল যুগল | ক্ষেত্রফল সমান |
:::

::: steps "ক্ষেত্রফল সমান" প্রমাণের কৌশল
1. **সাধারণ ভূমি খোঁজো:** দুটি ক্ষেত্রের কোন বাহুটি একই (বা সমান)?
2. **সমান্তরাল রেখা খোঁজো:** শীর্ষবিন্দুগুলো কি ভূমির সমান্তরাল কোনো রেখায় আছে?
3. **ফল প্রয়োগ করো:** ত্রিভুজ–ত্রিভুজ হলে উপপাদ্য ৩৬, সামান্তরিক–সামান্তরিক হলে উপপাদ্য ৩৭, মিশ্র হলে অনুসিদ্ধান্ত ২।
4. **সাধারণ অংশ সামলাও:** দরকার হলে দুই পক্ষে একই ক্ষেত্র যোগ বা বিয়োগ করো।
:::
