::: q ৫
$O$ কেন্দ্রবিশিষ্ট বৃত্তের ব্যাসার্ধ $2.5$ সে.মি., $AB=3$ সে.মি. এবং $BD$, $\angle ADC$-এর সমদ্বিখণ্ডক।

::: fig চিত্র: $D,O,B$ একই সরলরেখায়
<svg viewBox="0 0 320 280" width="290">
<circle cx="160" cy="140" r="110"/>
<line x1="115.7" y1="240.7" x2="244.3" y2="210.7"/>
<line x1="244.3" y1="210.7" x2="251.5" y2="78.9"/>
<line x1="251.5" y1="78.9" x2="75.7" y2="69.3"/>
<line x1="75.7" y1="69.3" x2="115.7" y2="240.7"/>
<line x1="75.7" y1="69.3" x2="244.3" y2="210.7"/>
<line x1="160" y1="140" x2="115.7" y2="240.7"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="110.1" y="258.5" class="lbl" text-anchor="middle">A</text>
<text x="255" y="224.7" class="lbl" text-anchor="middle">B</text>
<text x="263.1" y="76.1" class="lbl" text-anchor="middle">C</text>
<text x="65" y="65.3" class="lbl" text-anchor="middle">D</text>
<text x="170" y="134" class="lbl" text-anchor="middle">O</text>
</svg>
:::

(ক) $AD$-এর দৈর্ঘ্য নির্ণয় করো।

(খ) দেখাও যে, $\angle ADC+\angle ABC=180^\circ$।

(গ) প্রমাণ করো যে, $AB=BC$।
:::
::: sol
::: fig চিত্র: সমাধানের জন্য কোণ ও দৈর্ঘ্য চিহ্নিত (একক: সেমি)
<svg viewBox="0 0 320 280" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<line x1="115.7" y1="240.7" x2="244.3" y2="210.7"/>
<line x1="244.3" y1="210.7" x2="251.5" y2="78.9"/>
<line x1="251.5" y1="78.9" x2="75.7" y2="69.3"/>
<line x1="75.7" y1="69.3" x2="115.7" y2="240.7"/>
<line x1="75.7" y1="69.3" x2="244.3" y2="210.7"/>
<line x1="160" y1="140" x2="115.7" y2="240.7"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="110.1" y="258.5" class="lbl" text-anchor="middle">A</text>
<text x="255" y="224.7" class="lbl" text-anchor="middle">B</text>
<text x="263.1" y="76.1" class="lbl" text-anchor="middle">C</text>
<text x="65" y="65.3" class="lbl" text-anchor="middle">D</text>
<text x="165" y="163" class="lbl" text-anchor="middle">O</text>
<path d="M 125.5 238.4 L 123.2 228.7 L 113.4 231" class="thin s1"/>
<text x="176" y="214" class="num s1" text-anchor="middle">3</text>
<text x="216.1" y="170.4" class="num s1" text-anchor="middle">2.5</text>
<text x="131.9" y="99.6" class="num s1" text-anchor="middle">2.5</text>
<line x1="160" y1="140" x2="251.5" y2="78.9" pathLength="1" class="draw aux s2"/>
<path d="M 82.6 98.5 A 30 30 0 0 0 98.7 88.6" class="arc s3"/>
<path d="M 103.3 92.4 A 36 36 0 0 0 111.7 71.3" class="arc s3"/>
<path d="M 250.9 88.9 L 240.9 88.3 L 241.5 78.4" class="thin s3"/>
<line x1="178.7" y1="231.1" x2="176.4" y2="221.4" class="thin s4"/>
<line x1="183.6" y1="230" x2="181.3" y2="220.3" class="thin s4"/>
<line x1="252.7" y1="147.6" x2="242.7" y2="147" class="thin s4"/>
<line x1="253" y1="142.6" x2="243" y2="142" class="thin s4"/>
</svg>
:::

**(ক)** চিত্রে $BD$ জ্যা কেন্দ্র $O$ দিয়ে গেছে, তাই $BD$ বৃত্তের ব্যাস।

$$BD=2\times2.5=5\text{ সেমি}$$

$\angle BAD$ অর্ধবৃত্তস্থ কোণ, তাই $\angle BAD=90^\circ$ (উপপাদ্য ২২)। সমকোণী $\triangle ABD$-এ $BD$ অতিভুজ। পিথাগোরাসের উপপাদ্য অনুসারে,

$$\begin{aligned}
AD^2+AB^2 &= BD^2 \\
AD^2 &= 5^2-3^2 \\
&= 25-9 \\
&= 16 \\
\therefore AD &= \sqrt{16}=4
\end{aligned}$$

**উত্তর:** $AD=4$ সেমি।

**(খ)** $O,C$ যোগ করি ($O,A$ চিত্রে যোগ করা আছে)।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AOC=2\angle ADC$ | একই চাপ $ABC$-এর উপর কেন্দ্রস্থ ও বৃত্তস্থ কোণ (উপপাদ্য ২০) |
| ২. প্রবৃদ্ধ $\angle AOC=2\angle ABC$ | একই চাপ $ADC$-এর উপর কেন্দ্রস্থ ও বৃত্তস্থ কোণ (উপপাদ্য ২০) |
| ৩. $\angle AOC+$ প্রবৃদ্ধ $\angle AOC$ $=2(\angle ADC+\angle ABC)$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\angle AOC+$ প্রবৃদ্ধ $\angle AOC=360^\circ$ | $O$ বিন্দুর চারদিকের কোণের সমষ্টি চার সমকোণ |
| ৫. $2(\angle ADC+\angle ABC)=360^\circ$ | ধাপ ৩ ও ৪ |

$\therefore \angle ADC+\angle ABC=180^\circ$। **(দেখানো হলো)**

**(গ)** $BD$ ব্যাস বলে $\angle BAD$ ও $\angle BCD$ দুইটিই অর্ধবৃত্তস্থ কোণ।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAD=\angle BCD=90^\circ$ | অর্ধবৃত্তস্থ কোণ এক সমকোণ (উপপাদ্য ২২) |
| ২. $\angle ADB=\angle CDB$ | $BD$, $\angle ADC$-এর সমদ্বিখণ্ডক |
| ৩. $BD=BD$ | সাধারণ বাহু |
| ৪. $\triangle ABD\cong\triangle CBD$ | কোণ-কোণ-বাহু উপপাদ্য; ধাপ ১, ২ ও ৩ |
| ৫. $\therefore AB=BC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

**(প্রমাণিত)**
:::

::: q ৬
সমান সমান ভূমির ওপর অবস্থিত যেকোনো দুইটি ত্রিভুজের শিরঃকোণদ্বয় সম্পূরক হলে, প্রমাণ করো যে, এদের পরিবৃত্তদ্বয় সমান হবে।
:::
::: sol
**মূল ভাবনা:** দ্বিতীয় ত্রিভুজটির একটি হুবহু কপি প্রথম ত্রিভুজের ভূমির অপর পাশে বসালে একটি চতুর্ভুজ হয়, যার বিপরীত কোণ সম্পূরক। তখন দুই ত্রিভুজের পরিবৃত্ত একই বৃত্ত হয়ে যায়।

::: fig চিত্র: $BC=EF$ এবং $\triangle GBC\cong\triangle DEF$
<svg viewBox="0 0 545 260" width="500" class="anim">
<polygon points="160.9,33.4 53.1,187.4 216.9,187.4" class="fillA s1"/>
<text x="164.5" y="24.9" class="lbl s1" text-anchor="middle">A</text>
<text x="41.6" y="200.4" class="lbl s1" text-anchor="middle">B</text>
<text x="228.4" y="200.4" class="lbl s1" text-anchor="middle">C</text>
<polygon points="375.8,36 328.1,72.6 491.9,72.6" class="fillB s1"/>
<text x="371" y="27.9" class="lbl s1" text-anchor="middle">D</text>
<text x="316.6" y="69.6" class="lbl s1" text-anchor="middle">E</text>
<text x="503.4" y="69.6" class="lbl s1" text-anchor="middle">F</text>
<line x1="132.5" y1="192.4" x2="132.5" y2="182.4" class="thin s1"/>
<line x1="137.5" y1="192.4" x2="137.5" y2="182.4" class="thin s1"/>
<line x1="407.5" y1="77.6" x2="407.5" y2="67.6" class="thin s1"/>
<line x1="412.5" y1="77.6" x2="412.5" y2="67.6" class="thin s1"/>
<polygon points="100.8,224 53.1,187.4 216.9,187.4" class="fillB s2"/>
<line x1="132.5" y1="192.4" x2="132.5" y2="182.4" class="thin s2"/>
<line x1="137.5" y1="192.4" x2="137.5" y2="182.4" class="thin s2"/>
<text x="96" y="242.1" class="lbl s2" text-anchor="middle">G</text>
<path d="M 72.1 187.4 A 19 19 0 0 1 68.2 198.9" class="arc s2"/>
<path d="M 343.2 61.1 A 19 19 0 0 1 347.1 72.6" class="arc s2"/>
<line x1="73.9" y1="209.6" x2="80" y2="201.7" class="thin s2"/>
<line x1="355" y1="58.3" x2="348.9" y2="50.4" class="thin s2"/>
<circle cx="135" cy="130" r="100" class="aux s3"/>
<circle cx="410" cy="130" r="100" class="aux s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ ভূমি $BC=$ ভূমি $EF$ এবং শিরঃকোণ $\angle BAC+\angle EDF=180^\circ$। প্রমাণ করতে হবে যে, $\triangle ABC$ ও $\triangle DEF$-এর পরিবৃত্ত দুইটি সমান।

**অঙ্কন:** $BC$-এর যে পাশে $A$ আছে তার বিপরীত পাশে $\angle CBG=\angle DEF$ আঁকি এবং $BG=ED$ নিই। $G,C$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle GBC$ ও $\triangle DEF$-এ $BG=ED$, $BC=EF$, $\angle CBG=\angle DEF$ | অঙ্কন ও দেওয়া শর্ত |
| ২. $\triangle GBC\cong\triangle DEF$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৩. $\angle BGC=\angle EDF$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৪. $\angle BAC+\angle BGC=180^\circ$ | ধাপ ৩ এবং $\angle BAC+\angle EDF=180^\circ$ |
| ৫. $A,B,G,C$ সমবৃত্ত | $ABGC$ চতুর্ভুজের বিপরীত কোণ সম্পূরক; উপপাদ্য ২৪ |
| ৬. $\triangle ABC$ ও $\triangle GBC$-এর পরিবৃত্ত একই বৃত্ত | ধাপ ৫; ত্রিভুজের তিন শীর্ষ দিয়ে একটিমাত্র বৃত্ত যায় |
| ৭. $\triangle GBC$ ও $\triangle DEF$-এর পরিবৃত্ত সমান | ধাপ ২; সর্বসম ত্রিভুজের একটিকে অপরটির উপর বসালে শীর্ষগুলো মিলে যায়, তাই পরিবৃত্তও মিলে যায় |
| ৮. $\therefore \triangle ABC$ ও $\triangle DEF$-এর পরিবৃত্তদ্বয় সমান | ধাপ ৬ ও ৭ |

**(প্রমাণিত)**
:::

::: q ৭
প্রমাণ করো যে, বৃত্তস্থ চতুর্ভুজের যেকোনো কোণের সমদ্বিখণ্ডক ও তার বিপরীত কোণের বহির্দ্বিখণ্ডক বৃত্তের ওপর ছেদ করে।
:::
::: sol
::: fig চিত্র: $\angle A$-এর সমদ্বিখণ্ডক $AP$ এবং $\angle C$-এর বহির্দ্বিখণ্ডক $CP$
<svg viewBox="0 0 330 315" width="315" class="anim">
<circle cx="150" cy="130" r="105"/>
<line x1="51.3" y1="94.1" x2="54.8" y2="174.4" pathLength="1" class="draw s1"/>
<line x1="54.8" y1="174.4" x2="122.8" y2="231.4" pathLength="1" class="draw s1"/>
<line x1="122.8" y1="231.4" x2="234.9" y2="68.3" pathLength="1" class="draw s1"/>
<line x1="234.9" y1="68.3" x2="51.3" y2="94.1" pathLength="1" class="draw s1"/>
<text x="38.2" y="94.3" class="lbl s1" text-anchor="middle">A</text>
<text x="42.1" y="185.3" class="lbl s1" text-anchor="middle">B</text>
<text x="246.3" y="65.1" class="lbl s1" text-anchor="middle">D</text>
<text x="115.8" y="251.4" class="lbl s1" text-anchor="middle">C</text>
<line x1="51.3" y1="94.1" x2="203.3" y2="220.5" pathLength="1" class="draw s2 hl"/>
<path d="M 52.4 118.1 A 24 24 0 0 0 69.8 109.4" class="arc s2"/>
<path d="M 73.6 112.6 A 29 29 0 0 0 80.1 90.1" class="arc s2"/>
<circle cx="203.3" cy="220.5" r="2.5" class="dot s2"/>
<text x="210.3" y="240.5" class="lbl s2" text-anchor="middle">P</text>
<line x1="122.8" y1="231.4" x2="199.4" y2="295.7" pathLength="1" class="draw s3"/>
<text x="209.4" y="304.7" class="lbl s3" text-anchor="middle">E</text>
<line x1="83.2" y1="236.8" x2="262.7" y2="212.4" pathLength="1" class="draw s4 aux"/>
<path d="M 146.6 228.2 A 24 24 0 0 0 136.4 211.6" class="arc s5"/>
<path d="M 145 250.1 A 29 29 0 0 0 151.6 227.5" class="arc s5"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ একটি বৃত্তস্থ চতুর্ভুজ। $\angle BAD$-এর সমদ্বিখণ্ডক বৃত্তকে আবার $P$ বিন্দুতে ছেদ করে। প্রমাণ করতে হবে যে, $\angle BCD$-এর বহির্দ্বিখণ্ডকও $P$ বিন্দু দিয়ে যায়; অর্থাৎ দুই সমদ্বিখণ্ডক বৃত্তের উপরেই ছেদ করে।

**অঙ্কন:** $BC$ বাহুকে $E$ পর্যন্ত বর্ধিত করি। $C,P$ যোগ করি।

**প্রমাণ:** $AP$ রেখা $\angle BAD$-এর ভেতর দিয়ে যায়, তাই $P$ বিন্দু $BCD$ চাপের উপর থাকে। প্রথমে ধরি, $P$ আছে $C$ ও $D$-এর মাঝের চাপে (চিত্রের মতো)।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PAD=\dfrac12\angle BAD$ | $AP$, $\angle BAD$-এর সমদ্বিখণ্ডক |
| ২. $\angle PCD=\angle PAD$ | একই চাপ $PD$-এর উপর বৃত্তস্থ কোণ; উপপাদ্য ২১ |
| ৩. $\angle DCE=\angle BAD$ | বৃত্তস্থ চতুর্ভুজের বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের সমান; অনুসিদ্ধান্ত ৬ |
| ৪. $\angle PCD=\dfrac12\angle DCE$ | ধাপ ১, ২ ও ৩ |
| ৫. $CP$, বহিঃস্থ $\angle DCE$-এর সমদ্বিখণ্ডক | ধাপ ৪; $P$ ও $E$ বিন্দু $CD$-এর একই পাশে |
| ৬. $AP$ ও $CP$ রেখা $P$ বিন্দুতে ছেদ করে এবং $P$ বৃত্তের উপর | অঙ্কন ও ধাপ ৫ |

**$P$ যদি $B$ ও $C$-এর মাঝের চাপে থাকে:** $DC$ বাহুকে $F$ পর্যন্ত বর্ধিত করি। একই যুক্তিতে,

$$\begin{aligned}
\angle PCB &= \angle PAB && [\text{একই চাপ } PB] \\
&= \tfrac12\angle BAD \\
&= \tfrac12\angle BCF && [\text{অনুসিদ্ধান্ত ৬}]
\end{aligned}$$

অর্থাৎ $CP$, বহিঃস্থ $\angle BCF$-এর সমদ্বিখণ্ডক। $\angle BCF$ ও $\angle DCE$ বিপ্রতীপ কোণ, তাই এদের সমদ্বিখণ্ডক একই সরলরেখায় থাকে। সুতরাং এবারও বহির্দ্বিখণ্ডকটি $P$ দিয়ে যায়।

**$P$ যদি $C$-এর সাথে মিলে যায়:** তখন $\angle A$-এর সমদ্বিখণ্ডক $C$ দিয়ে যায়, আর $\angle C$-এর বহির্দ্বিখণ্ডক তো $C$ দিয়েই যায়। তাই ছেদবিন্দু $C$, যা বৃত্তের উপরেই আছে।

অতএব, সব ক্ষেত্রেই সমদ্বিখণ্ডক দুইটি বৃত্তের ওপর ছেদ করে। **(প্রমাণিত)**
:::
