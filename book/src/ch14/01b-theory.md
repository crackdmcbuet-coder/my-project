### উপপাদ্য ২৮: সমান্তরাল রেখা বাহুকে সমান অনুপাতে ভাগ করে

::: concept মইয়ের ধাপের মতো
ত্রিভুজের মাথা থেকে নিচে নামতে নামতে ভূমির সমান্তরাল একটি দাগ টানো। বাম বাহুর ঠিক অর্ধেক পথে দাগটি কাটলে ডান বাহুরও ঠিক অর্ধেক পথে কাটবে। বাম পাশে $\dfrac23$ পথে কাটলে ডান পাশেও $\dfrac23$ পথে। দুই বাহুর দৈর্ঘ্য আলাদা হলেও **অনুপাত** একই থাকে।
:::

::: formula উপপাদ্য ২৮
ত্রিভুজের যেকোনো বাহুর সমান্তরাল সরলরেখা ত্রিভুজটির অপর দুই বাহুকে, অথবা তাদের বর্ধিতাংশকে, সমান অনুপাতে বিভক্ত করে।
$$DE\parallel BC \;\Rightarrow\; AD:DB=AE:EC$$
:::

প্রমাণে $\dfrac{\triangle ADE}{\triangle BDE}$ লেখা মানে ত্রিভুজ দুটির **ক্ষেত্রফলের** অনুপাত। প্রমাণের আগে একটি পুরোনো তথ্য মনে করো: একই ভূমির ওপর এবং একই সমান্তরাল রেখাযুগলের মধ্যে অবস্থিত ত্রিভুজগুলোর ক্ষেত্রফল সমান। কারণ শীর্ষ সমান্তরাল রেখা বরাবর সরলে উচ্চতা বদলায় না।

::: fig চিত্র: শীর্ষ $P$ থেকে $Q$ তে সরলেও $\triangle PMN=\triangle QMN$ (ভূমি ও উচ্চতা একই)
<svg viewBox="0 0 400 176" width="340">
<line x1="20" y1="30" x2="380" y2="30" class="aux"/>
<line x1="20" y1="150" x2="380" y2="150" class="aux"/>
<polygon points="70,30 130,150 270,150" class="fillB"/>
<polygon points="330,30 130,150 270,150" class="fillA">
<animate attributeName="points" dur="6s" repeatCount="indefinite" values="330,30 130,150 270,150;70,30 130,150 270,150;330,30 130,150 270,150"/>
</polygon>
<line x1="70" y1="30" x2="270" y2="150" class=""/>
<line x1="330" y1="30" x2="130" y2="150" class=""/>
<line x1="70" y1="30" x2="130" y2="150" class=""/>
<text x="70" y="20" class="lbl" text-anchor="middle">P</text>
<text x="330" y="20" class="lbl" text-anchor="middle">Q</text>
<text x="120" y="166" class="lbl" text-anchor="middle">M</text>
<text x="280" y="166" class="lbl" text-anchor="middle">N</text>
</svg>
:::

::: fig চিত্র: উপপাদ্য ২৮। কমলা $DE\parallel BC$; নীল রেখা দুটি অঙ্কন
<svg viewBox="0 0 560 248" width="520" class="anim">
<polygon points="140,30 40,210 240,210" class="s1"/>
<line x1="80" y1="138" x2="200" y2="138" pathLength="1" class="draw hl thick s2"/>
<line x1="40" y1="210" x2="200" y2="138" pathLength="1" class="draw aux s3"/>
<line x1="240" y1="210" x2="80" y2="138" pathLength="1" class="draw aux s3"/>
<text x="140" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="67" y="140" class="lbl s2" text-anchor="middle">D</text>
<text x="213" y="140" class="lbl s2" text-anchor="middle">E</text>
<text x="28" y="218" class="lbl s1" text-anchor="middle">B</text>
<text x="252" y="218" class="lbl s1" text-anchor="middle">C</text>
<path d="M106 133 l7 5 l-7 5" class="thin s2"/>
<path d="M106 205 l7 5 l-7 5" class="thin s2"/>
<text x="140" y="238" class="bn" text-anchor="middle">চিত্র ১</text>
<polygon points="420,30 360,138 480,138" class="s1"/>
<line x1="360" y1="138" x2="320" y2="210" pathLength="1" class="draw s2"/>
<line x1="480" y1="138" x2="520" y2="210" pathLength="1" class="draw s2"/>
<line x1="320" y1="210" x2="520" y2="210" pathLength="1" class="draw hl thick s2"/>
<line x1="360" y1="138" x2="520" y2="210" pathLength="1" class="draw aux s3"/>
<line x1="480" y1="138" x2="320" y2="210" pathLength="1" class="draw aux s3"/>
<text x="420" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="347" y="140" class="lbl s1" text-anchor="middle">B</text>
<text x="493" y="140" class="lbl s1" text-anchor="middle">C</text>
<text x="308" y="218" class="lbl s2" text-anchor="middle">D</text>
<text x="532" y="218" class="lbl s2" text-anchor="middle">E</text>
<path d="M386 133 l7 5 l-7 5" class="thin s2"/>
<path d="M386 205 l7 5 l-7 5" class="thin s2"/>
<text x="420" y="238" class="bn" text-anchor="middle">চিত্র ২</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এর $BC$ বাহুর সমান্তরাল $DE$ রেখাংশ $AB$ ও $AC$ বাহুকে (চিত্র ১), অথবা তাদের বর্ধিতাংশকে (চিত্র ২), যথাক্রমে $D$ ও $E$ বিন্দুতে ছেদ করে। প্রমাণ করতে হবে যে, $AD:DB=AE:EC$।

**অঙ্কন:** $B,E$ এবং $C,D$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADE$ ও $\triangle BDE$ এর উচ্চতা একই,<br>$\therefore \dfrac{\triangle ADE}{\triangle BDE}=\dfrac{AD}{DB}$ | শীর্ষ $E$ সাধারণ, ভূমি $AD$ ও $DB$ একই রেখায়;<br>একই উচ্চতায় ক্ষেত্রফল ভূমির সমানুপাতিক |
| ২. $\triangle ADE$ ও $\triangle DEC$ এর উচ্চতা একই,<br>$\therefore \dfrac{\triangle ADE}{\triangle DEC}=\dfrac{AE}{EC}$ | শীর্ষ $D$ সাধারণ, ভূমি $AE$ ও $EC$ একই রেখায়; একই কারণ |
| ৩. $\triangle BDE=\triangle DEC$,<br>$\therefore \dfrac{\triangle ADE}{\triangle BDE}=\dfrac{\triangle ADE}{\triangle DEC}$ | একই ভূমি $DE$ এবং একই সমান্তরাল<br>রেখাযুগল $DE$ ও $BC$ এর মধ্যে অবস্থিত |
| ৪. $\therefore \dfrac{AD}{DB}=\dfrac{AE}{EC}$, অর্থাৎ $AD:DB=AE:EC$ | ধাপ ১, ২ ও ৩ থেকে **(প্রমাণিত)** |

::: fig চিত্র: প্রমাণের তিন ধাপ: কোন দুটি ত্রিভুজের তুলনা হচ্ছে
<svg viewBox="0 0 556 214" width="540" class="anim">
<polygon points="92,28 22,158 162,158" class="thin"/>
<polygon points="92,28 50,106 134,106" class="fillA s1"/>
<polygon points="22,158 50,106 134,106" class="fillB s1"/>
<line x1="50" y1="106" x2="134" y2="106" class=""/>
<text x="92" y="18" class="lbl" text-anchor="middle">A</text>
<text x="39" y="108" class="lbl" text-anchor="middle">D</text>
<text x="145" y="108" class="lbl" text-anchor="middle">E</text>
<text x="12" y="166" class="lbl" text-anchor="middle">B</text>
<text x="172" y="166" class="lbl" text-anchor="middle">C</text>
<text x="92" y="184" class="bn small s1" text-anchor="middle">শীর্ষ E, ভূমি AB রেখায়</text>
<text x="92" y="204" class="num b s1" text-anchor="middle">AD : DB</text>
<polygon points="277,28 207,158 347,158" class="thin"/>
<polygon points="277,28 235,106 319,106" class="fillA s2"/>
<polygon points="347,158 235,106 319,106" class="fillC s2"/>
<line x1="235" y1="106" x2="319" y2="106" class=""/>
<text x="277" y="18" class="lbl" text-anchor="middle">A</text>
<text x="224" y="108" class="lbl" text-anchor="middle">D</text>
<text x="330" y="108" class="lbl" text-anchor="middle">E</text>
<text x="197" y="166" class="lbl" text-anchor="middle">B</text>
<text x="357" y="166" class="lbl" text-anchor="middle">C</text>
<text x="277" y="184" class="bn small s2" text-anchor="middle">শীর্ষ D, ভূমি AC রেখায়</text>
<text x="277" y="204" class="num b s2" text-anchor="middle">AE : EC</text>
<polygon points="462,28 392,158 532,158" class="thin"/>
<polygon points="392,158 420,106 504,106" class="fillB s3"/>
<polygon points="532,158 420,106 504,106" class="fillC s3"/>
<line x1="392" y1="158" x2="504" y2="106" pathLength="1" class="draw s3"/>
<line x1="420" y1="106" x2="504" y2="106" class=""/>
<text x="462" y="18" class="lbl" text-anchor="middle">A</text>
<text x="409" y="108" class="lbl" text-anchor="middle">D</text>
<text x="515" y="108" class="lbl" text-anchor="middle">E</text>
<text x="382" y="166" class="lbl" text-anchor="middle">B</text>
<text x="542" y="166" class="lbl" text-anchor="middle">C</text>
<text x="462" y="184" class="bn small s3" text-anchor="middle">একই ভূমি DE</text>
<text x="462" y="204" class="num b s3" text-anchor="middle">△BDE = △DEC</text>
</svg>
:::

::: warn
$\dfrac{AD}{DB}=\dfrac{DE}{BC}$ লেখা **ভুল**। $DE$ ও $BC$ এর অনুপাত $\dfrac{AD}{AB}$ এর সমান, $\dfrac{AD}{DB}$ এর নয় (কারণটি সদৃশ ত্রিভুজ অংশে পাবে)। উপপাদ্য ২৮ কেবল দুই বাহুর **খণ্ডিত অংশের** কথা বলে।
:::

### উপপাদ্য ২৮ এর দুটি অনুসিদ্ধান্ত

::: formula অনুসিদ্ধান্ত ১
$\triangle ABC$ এর $BC$ বাহুর সমান্তরাল কোনো রেখা $AB$ ও $AC$ কে যথাক্রমে $D$ ও $E$ বিন্দুতে ছেদ করলে
$$\frac{AB}{AD}=\frac{AC}{AE} \qquad\text{এবং}\qquad \frac{AB}{BD}=\frac{AC}{CE}$$
:::

**কেন সত্য:** উপপাদ্য ২৮ থেকে $\dfrac{AD}{DB}=\dfrac{AE}{EC}$। $D$ ও $E$ বাহুর ওপর থাকলে $AD+DB=AB$ এবং $AE+EC=AC$।

যোজন করে,
$$\frac{AD+DB}{DB}=\frac{AE+EC}{EC} \;\Rightarrow\; \frac{AB}{BD}=\frac{AC}{CE}$$

আবার আগে ব্যস্তকরণ, পরে যোজন করে,
$$\frac{DB}{AD}=\frac{EC}{AE} \;\Rightarrow\; \frac{DB+AD}{AD}=\frac{EC+AE}{AE} \;\Rightarrow\; \frac{AB}{AD}=\frac{AC}{AE}$$

$D$ ও $E$ বর্ধিত বাহুতে (চিত্র ২) থাকলে $AB=AD-DB$ এবং $AC=AE-EC$। তখন যোজনের বদলে বিয়োজন করে,
$$\frac{AD-DB}{DB}=\frac{AE-EC}{EC} \;\Rightarrow\; \frac{AB}{BD}=\frac{AC}{CE}$$

আবার $\dfrac{DB}{AD}=\dfrac{EC}{AE}$ এর দুই পক্ষকে $1$ থেকে বিয়োগ করে,
$$\frac{AD-DB}{AD}=\frac{AE-EC}{AE} \;\Rightarrow\; \frac{AB}{AD}=\frac{AC}{AE}$$

::: formula অনুসিদ্ধান্ত ২
ত্রিভুজের এক বাহুর মধ্যবিন্দু দিয়ে আরেক বাহুর সমান্তরাল রেখা আঁকলে তা তৃতীয় বাহুকে সমদ্বিখণ্ডিত করে।
:::

::: fig চিত্র: $AD=DB$ ও $DE\parallel BC$ হলে $AE=EC$
<svg viewBox="0 0 300 200" width="270" class="anim">
<polygon points="120,30 40,180 260,180" class="s1"/>
<line x1="95.6" y1="65.1" x2="104.4" y2="69.9" class="s2"/>
<line x1="55.6" y1="140.1" x2="64.4" y2="144.9" class="s2"/>
<line x1="80" y1="105" x2="190" y2="105" pathLength="1" class="draw hl s3"/>
<path d="M131 100 l7 5 l-7 5" class="thin s3"/>
<path d="M131 175 l7 5 l-7 5" class="thin s3"/>
<line x1="149.6" y1="69.1" x2="156.9" y2="62.3" class="s4"/>
<line x1="153.1" y1="72.7" x2="160.4" y2="65.9" class="s4"/>
<line x1="219.6" y1="144.1" x2="226.9" y2="137.3" class="s4"/>
<line x1="223.1" y1="147.7" x2="230.4" y2="140.9" class="s4"/>
<text x="120" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="190" class="lbl s1" text-anchor="middle">B</text>
<text x="272" y="190" class="lbl s1" text-anchor="middle">C</text>
<text x="66" y="107" class="lbl s2" text-anchor="middle">D</text>
<text x="203" y="103" class="lbl s3" text-anchor="middle">E</text>
</svg>
:::

**কেন সত্য:** $D$, $AB$ এর মধ্যবিন্দু এবং $DE\parallel BC$ হলে $AD=DB$। তাহলে $\dfrac{AE}{EC}=\dfrac{AD}{DB}=1$, অর্থাৎ $AE=EC$।

::: steps উপপাদ্য ২৮ দিয়ে অজানা দৈর্ঘ্য বের করার ধাপ
1. **সমান্তরাল রেখা চেনো:** কোন রেখাটি কোন বাহুর সমান্তরাল, দেখো। অন্য দুই বাহুতেই অনুপাত বসবে।
2. **ধরন ঠিক করো:** দেওয়া আছে «অংশ ও অংশ», নাকি «পুরো ও অংশ»? প্রথমটিতে উপপাদ্য ২৮, দ্বিতীয়টিতে অনুসিদ্ধান্ত ১।
3. **একই ক্রমে লেখো:** বাম পক্ষে $\dfrac{AD}{DB}$ লিখলে ডান পক্ষে $\dfrac{AE}{EC}$; বাম পক্ষে $\dfrac{AB}{AD}$ লিখলে ডান পক্ষে $\dfrac{AC}{AE}$।
4. **আড়গুণন করো:** সমীকরণ সমাধান করে মান বসিয়ে মিলিয়ে নাও।
:::

::: example বাহুর অংশ নির্ণয়
$\triangle ABC$-এ $DE\parallel BC$; $D$ ও $E$ যথাক্রমে $AB$ ও $AC$ এর ওপর।

(ক) $AD=4$ সেমি, $DB=6$ সেমি, $AE=5$ সেমি হলে $EC$ কত?

(খ) $AB=12$ সেমি, $AD=8$ সেমি, $AC=15$ সেমি হলে $AE$ কত?

(গ) $AD=x$, $DB=x-2$, $AE=x+2$, $EC=x-1$ হলে $x$ কত?

::: sol
**(ক)** উপপাদ্য ২৮ অনুসারে,
$$\begin{aligned}
\frac{AD}{DB}&=\frac{AE}{EC} \\[5pt]
\frac46&=\frac5{EC} \\[5pt]
4\times EC&=30 \\
EC&=7.5
\end{aligned}$$

**(খ)** এখানে পুরো বাহু দেওয়া, তাই অনুসিদ্ধান্ত ১ অনুসারে,
$$\begin{aligned}
\frac{AB}{AD}&=\frac{AC}{AE} \\[5pt]
\frac{12}{8}&=\frac{15}{AE} \\[5pt]
12\times AE&=120 \\
AE&=10
\end{aligned}$$

**(গ)** উপপাদ্য ২৮ অনুসারে,
$$\begin{aligned}
\frac{x}{x-2}&=\frac{x+2}{x-1} \\[5pt]
x(x-1)&=(x+2)(x-2) \\
x^2-x&=x^2-4 \\
x&=4
\end{aligned}$$
যাচাই: $AD:DB=4:2=2:1$ এবং $AE:EC=6:3=2:1$

**উত্তর:** (ক) $7.5$ সেমি; (খ) $10$ সেমি; (গ) $x=4$
:::
:::

::: example বর্ধিত বাহুর ক্ষেত্রে
$\triangle ABC$-এ $AB=6$ সেমি, $AC=9$ সেমি। $AB$ কে $D$ পর্যন্ত বাড়ানো হলো যেন $BD=4$ সেমি। $D$ দিয়ে $BC$ এর সমান্তরাল রেখা বর্ধিত $AC$ কে $E$ বিন্দুতে ছেদ করে। $CE$ কত?

::: sol
এটি চিত্র ২ এর অবস্থা। $AD=AB+BD=6+4=10$ সেমি।

ধরি, $CE=y$ সেমি; তাহলে $AE=AC+CE=9+y$।
$$\begin{aligned}
\frac{AD}{DB}&=\frac{AE}{EC} \qquad \text{[উপপাদ্য ২৮]} \\[5pt]
\frac{10}{4}&=\frac{9+y}{y} \\[5pt]
10y&=36+4y \\
6y&=36 \\
y&=6
\end{aligned}$$
যাচাই: $AD:DB=10:4=5:2$ এবং $AE:EC=15:6=5:2$

**উত্তর:** $CE=6$ সেমি
:::
:::

::: warn বর্ধিত বাহুতে সাবধান
চিত্র ২-এ $AD$ মানে $A$ থেকে $D$ পর্যন্ত **পুরো** দৈর্ঘ্য, শুধু বাড়তি অংশ নয়। ওপরের উদাহরণে তাই $AD:DB=10:4$, $6:4$ নয়।
:::

### উপপাদ্য ২৯: উপপাদ্য ২৮ এর বিপরীত

উপপাদ্য ২৮ এর **বিপরীত প্রতিজ্ঞাও সত্য**: সেখানে রেখা সমান্তরাল হলে অনুপাত সমান, এখানে অনুপাত সমান হলে রেখা সমান্তরাল।

::: formula উপপাদ্য ২৯
কোনো সরলরেখা একটি ত্রিভুজের দুই বাহুকে, অথবা তাদের বর্ধিতাংশকে, সমান অনুপাতে বিভক্ত করলে রেখাটি ত্রিভুজের তৃতীয় বাহুর সমান্তরাল।
$$AD:DB=AE:EC \;\Rightarrow\; DE\parallel BC$$
:::

::: fig চিত্র: উপপাদ্য ২৯। $AD:DB=AE:EC$ হলে $DE\parallel BC$
<svg viewBox="0 0 560 248" width="520" class="anim">
<polygon points="140,30 40,210 240,210" class="s1"/>
<line x1="80" y1="138" x2="200" y2="138" pathLength="1" class="draw hl thick s2"/>
<line x1="40" y1="210" x2="200" y2="138" pathLength="1" class="draw aux s3"/>
<line x1="240" y1="210" x2="80" y2="138" pathLength="1" class="draw aux s3"/>
<text x="140" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="67" y="140" class="lbl s2" text-anchor="middle">D</text>
<text x="213" y="140" class="lbl s2" text-anchor="middle">E</text>
<text x="28" y="218" class="lbl s1" text-anchor="middle">B</text>
<text x="252" y="218" class="lbl s1" text-anchor="middle">C</text>
<path d="M106 133 l7 5 l-7 5" class="thin s4"/>
<path d="M106 205 l7 5 l-7 5" class="thin s4"/>
<text x="140" y="238" class="bn" text-anchor="middle">চিত্র ১</text>
<polygon points="420,30 360,138 480,138" class="s1"/>
<line x1="360" y1="138" x2="320" y2="210" pathLength="1" class="draw s2"/>
<line x1="480" y1="138" x2="520" y2="210" pathLength="1" class="draw s2"/>
<line x1="320" y1="210" x2="520" y2="210" pathLength="1" class="draw hl thick s2"/>
<line x1="360" y1="138" x2="520" y2="210" pathLength="1" class="draw aux s3"/>
<line x1="480" y1="138" x2="320" y2="210" pathLength="1" class="draw aux s3"/>
<text x="420" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="347" y="140" class="lbl s1" text-anchor="middle">B</text>
<text x="493" y="140" class="lbl s1" text-anchor="middle">C</text>
<text x="308" y="218" class="lbl s2" text-anchor="middle">D</text>
<text x="532" y="218" class="lbl s2" text-anchor="middle">E</text>
<path d="M386 133 l7 5 l-7 5" class="thin s4"/>
<path d="M386 205 l7 5 l-7 5" class="thin s4"/>
<text x="420" y="238" class="bn" text-anchor="middle">চিত্র ২</text>
</svg>
:::

**বিশেষ নির্বচন:** $DE$ রেখাংশ $\triangle ABC$ এর $AB$ ও $AC$ বাহুকে (চিত্র ১), অথবা তাদের বর্ধিতাংশকে (চিত্র ২), সমান অনুপাতে বিভক্ত করে; অর্থাৎ $AD:DB=AE:EC$। প্রমাণ করতে হবে যে, $DE\parallel BC$।

**অঙ্কন:** $B,E$ এবং $C,D$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{\triangle ADE}{\triangle BDE}=\dfrac{AD}{DB}$ এবং $\dfrac{\triangle ADE}{\triangle DEC}=\dfrac{AE}{EC}$ | প্রতি জোড়া ত্রিভুজের উচ্চতা একই |
| ২. কিন্তু $\dfrac{AD}{DB}=\dfrac{AE}{EC}$ | দেওয়া আছে |
| ৩. $\therefore \dfrac{\triangle ADE}{\triangle BDE}=\dfrac{\triangle ADE}{\triangle DEC}$, অতএব $\triangle BDE=\triangle DEC$ | ধাপ ১ ও ২ থেকে; লব একই, তাই হরও সমান |
| ৪. $\triangle BDE$ ও $\triangle DEC$ একই ভূমি $DE$ এর একই পাশে<br>অবস্থিত এবং ক্ষেত্রফলে সমান, তাই এরা একই<br>সমান্তরাল রেখাযুগলের মধ্যে অবস্থিত।<br>$\therefore DE\parallel BC$ | ভূমি ও ক্ষেত্রফল সমান, তাই উচ্চতা সমান;<br>অর্থাৎ $B$ ও $C$ রেখা $DE$ থেকে সমান দূরে **(প্রমাণিত)** |

::: compare উপপাদ্য ২৮ বনাম উপপাদ্য ২৯
| বিষয় | উপপাদ্য ২৮ | উপপাদ্য ২৯ |
|---|---|---|
| দেওয়া থাকে | $DE\parallel BC$ | $AD:DB=AE:EC$ |
| প্রমাণ হয় | $AD:DB=AE:EC$ | $DE\parallel BC$ |
| $\triangle BDE=\triangle DEC$ পাই | সমান্তরাল রেখা থেকে | সমান অনুপাত থেকে |
| কাজে লাগে | অজানা দৈর্ঘ্য বের করতে | রেখা সমান্তরাল কি না যাচাই করতে |
:::

::: example রেখাটি কি সমান্তরাল?
$\triangle ABC$ এর $AB$ ও $AC$ বাহুর ওপর যথাক্রমে $D$ ও $E$ দুটি বিন্দু। নিচের কোন ক্ষেত্রে $DE\parallel BC$?

(ক) $AB=12$ সেমি, $AD=4.5$ সেমি, $AC=16$ সেমি, $AE=6$ সেমি

(খ) $AB=10$ সেমি, $AD=6$ সেমি, $AC=9$ সেমি, $AE=5$ সেমি

::: sol
**(ক)** $DB=12-4.5=7.5$ সেমি, $EC=16-6=10$ সেমি।
$$\frac{AD}{DB}=\frac{4.5}{7.5}=\frac35, \qquad \frac{AE}{EC}=\frac6{10}=\frac35$$
অনুপাত দুটি সমান, তাই উপপাদ্য ২৯ অনুসারে $DE\parallel BC$।

**(খ)** $DB=10-6=4$ সেমি, $EC=9-5=4$ সেমি।
$$\frac{AD}{DB}=\frac64=\frac32, \qquad \frac{AE}{EC}=\frac54$$
অনুপাত দুটি সমান নয়। $DE\parallel BC$ হলে উপপাদ্য ২৮ অনুসারে অনুপাত সমান হতো। তাই $DE$ ও $BC$ সমান্তরাল নয়।

**উত্তর:** (ক) সমান্তরাল; (খ) সমান্তরাল নয়
:::
:::

::: warn
উপপাদ্য ২৯ ব্যবহারের সময় $D$ ও $E$ **দুটিই** বাহুর ওপর, অথবা **দুটিই** একই দিকের বর্ধিতাংশে থাকতে হবে। আর (খ) এর মতো $DB=EC$ হলেই রেখা সমান্তরাল হয় না; দেখতে হবে **অনুপাত**, দৈর্ঘ্য নয়।
:::
