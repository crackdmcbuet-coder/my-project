## অনুশীলনী ৮.৩

::: tip এই অনুশীলনীতে যা যা লাগবে
- **উপপাদ্য ২৩:** বৃত্তে অন্তর্লিখিত চতুর্ভুজের বিপরীত কোণ দুইটির সমষ্টি দুই সমকোণ ($180^\circ$)।
- **উপপাদ্য ২৪:** চতুর্ভুজের দুইটি বিপরীত কোণ সম্পূরক হলে শীর্ষবিন্দু চারটি সমবৃত্ত।
- **অনুসিদ্ধান্ত ৬:** বৃত্তস্থ চতুর্ভুজের বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের সমান।
- **উপপাদ্য ২০, ২১, ২২:** কেন্দ্রস্থ কোণ $=2\times$ বৃত্তস্থ কোণ (একই চাপ); একই চাপের উপর বৃত্তস্থ কোণগুলো সমান; অর্ধবৃত্তস্থ কোণ এক সমকোণ।
- **কৌশল:** চারটি বিন্দু সমবৃত্ত দেখাতে হলে সেগুলো দিয়ে একটি চতুর্ভুজ ভাবো এবং তার বিপরীত কোণের যোগফল $180^\circ$ কি না দেখো।
:::

::: q ১
$\triangle ABC$-এ $\angle B$ ও $\angle C$-এর সমদ্বিখণ্ডকদ্বয় $P$ বিন্দুতে এবং বহির্দ্বিখণ্ডকদ্বয় $Q$ বিন্দুতে মিলিত হলে, প্রমাণ করো যে, $B, P, C, Q$ বিন্দু চারটি সমবৃত্ত।
:::
::: sol
::: fig চিত্র: $\angle B$, $\angle C$-এর অন্তর্দ্বিখণ্ডক $P$-তে ও বহির্দ্বিখণ্ডক $Q$-তে মিলিত
<svg viewBox="0 0 340 320" width="310" class="anim">
<line x1="135" y1="30" x2="47.5" y2="282.8" pathLength="1" class="draw s1"/>
<line x1="135" y1="30" x2="292.9" y2="235.3" pathLength="1" class="draw s1"/>
<line x1="90" y1="160" x2="235" y2="160" pathLength="1" class="draw s1"/>
<text x="135" y="23" class="lbl s1" text-anchor="middle">A</text>
<text x="76" y="163" class="lbl s1" text-anchor="middle">B</text>
<text x="249" y="161" class="lbl s1" text-anchor="middle">C</text>
<text x="37.5" y="293.8" class="lbl s1" text-anchor="middle">X</text>
<text x="304.9" y="244.3" class="lbl s1" text-anchor="middle">Y</text>
<line x1="90" y1="160" x2="149.3" y2="117.8" pathLength="1" class="draw s2 aux"/>
<line x1="235" y1="160" x2="149.3" y2="117.8" pathLength="1" class="draw s2 aux"/>
<circle cx="149.3" cy="117.8" r="2.5" class="dot s2"/>
<text x="149.3" y="109.8" class="lbl s2" text-anchor="middle">P</text>
<path d="M 114 160 A 24 24 0 0 0 109.6 146.1" class="arc s2"/>
<path d="M 113.6 143.2 A 29 29 0 0 0 99.5 132.6" class="arc s2"/>
<path d="M 213.5 149.4 A 24 24 0 0 0 211 160" class="arc s2"/>
<path d="M 217.3 137 A 29 29 0 0 0 209 147.2" class="arc s2"/>
<line x1="90" y1="160" x2="175.7" y2="280.4" pathLength="1" class="draw s3 hl"/>
<line x1="235" y1="160" x2="175.7" y2="280.4" pathLength="1" class="draw s3 hl"/>
<circle cx="175.7" cy="280.4" r="2.5" class="dot s3"/>
<text x="175.7" y="300.4" class="lbl s3" text-anchor="middle">Q</text>
<path d="M 99.8 153 L 106.7 162.8 L 97 169.8" class="thin s4"/>
<path d="M 224.2 154.7 L 218.9 165.5 L 229.7 170.8" class="thin s4"/>
<circle cx="162.5" cy="199.1" r="82.4" class="dash sC s5"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এর $AB$ ও $AC$ বাহুকে যথাক্রমে $X$ ও $Y$ পর্যন্ত বর্ধিত করা হলো। $\angle ABC$ ও $\angle ACB$-এর সমদ্বিখণ্ডক $BP$ ও $CP$ পরস্পর $P$ বিন্দুতে এবং বহিঃস্থ $\angle XBC$ ও $\angle YCB$-এর সমদ্বিখণ্ডক $BQ$ ও $CQ$ পরস্পর $Q$ বিন্দুতে মিলিত হয়েছে। প্রমাণ করতে হবে যে, $B,P,C,Q$ সমবৃত্ত।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PBC=\dfrac12\angle ABC$ এবং $\angle QBC=\dfrac12\angle XBC$ | $BP$ ও $BQ$ সমদ্বিখণ্ডক |
| ২. $\angle ABC+\angle XBC=180^\circ$ | $ABX$ সরলরেখা, রৈখিক যুগল কোণ |
| ৩. $\angle PBQ=\angle PBC+\angle QBC$ $=\dfrac12(\angle ABC+\angle XBC)$ $=\dfrac12\times180^\circ=90^\circ$ | ধাপ ১ ও ২ |
| ৪. একইভাবে, $\angle PCQ=\dfrac12(\angle ACB+\angle YCB)$ $=90^\circ$ | $CP$, $CQ$ সমদ্বিখণ্ডক এবং $ACY$ সরলরেখা |
| ৫. $\angle PBQ+\angle PCQ=90^\circ+90^\circ=180^\circ$ | ধাপ ৩ ও ৪ |
| ৬. $BPCQ$ চতুর্ভুজের বিপরীত কোণ $\angle PBQ$ ও $\angle PCQ$ সম্পূরক | ধাপ ৫ |
| ৭. $\therefore B,P,C,Q$ বিন্দু চারটি সমবৃত্ত | উপপাদ্য ২৪ |

**(প্রমাণিত)**
:::

::: q ২
$ABCD$ একটি বৃত্ত। $\angle CAB$ ও $\angle CBA$-এর সমদ্বিখণ্ডক দুইটি $P$ বিন্দুতে এবং $\angle DBA$ ও $\angle DAB$ কোণদ্বয়ের সমদ্বিখণ্ডক দুইটি $Q$ বিন্দুতে মিলিত হলে, প্রমাণ করো যে, $A, Q, P, B$ বিন্দু চারটি সমবৃত্ত।
:::
::: sol
::: steps প্রমাণের পরিকল্পনা
1. **কোণ বের করো:** $\angle APB$ ও $\angle AQB$-কে $\angle ACB$ ও $\angle ADB$ দিয়ে লেখো।
2. **সমান দেখাও:** $\angle ACB=\angle ADB$, তাই $\angle APB=\angle AQB$।
3. **সমবৃত্ত দেখাও:** $A,P,B$ দিয়ে যাওয়া বৃত্তে বিপরীত পাশে একটি বিন্দু $R$ নিয়ে উপপাদ্য ২৪ লাগাও।
:::

::: fig চিত্র: $A,Q,P,B$ বিন্দুগামী বৃত্ত (ড্যাশ রেখা)
<svg viewBox="0 0 320 355" width="310" class="anim">
<circle cx="160" cy="125" r="100" class="s1"/>
<line x1="78.1" y1="182.4" x2="241.9" y2="182.4" pathLength="1" class="draw s1"/>
<line x1="241.9" y1="182.4" x2="226.9" y2="50.7" pathLength="1" class="draw s1"/>
<line x1="226.9" y1="50.7" x2="122.5" y2="32.3" pathLength="1" class="draw s1"/>
<line x1="122.5" y1="32.3" x2="78.1" y2="182.4" pathLength="1" class="draw s1"/>
<line x1="78.1" y1="182.4" x2="226.9" y2="50.7" pathLength="1" class="draw s1 thin"/>
<line x1="241.9" y1="182.4" x2="122.5" y2="32.3" pathLength="1" class="draw s1 thin"/>
<text x="66.6" y="195.4" class="lbl s1" text-anchor="middle">A</text>
<text x="253.4" y="195.4" class="lbl s1" text-anchor="middle">B</text>
<text x="236.3" y="45.3" class="lbl s1" text-anchor="middle">C</text>
<text x="117.3" y="24.3" class="lbl s1" text-anchor="middle">D</text>
<line x1="78.1" y1="182.4" x2="193.1" y2="138.8" pathLength="1" class="draw s2 aux"/>
<line x1="241.9" y1="182.4" x2="193.1" y2="138.8" pathLength="1" class="draw s2 aux"/>
<circle cx="193.1" cy="138.8" r="2.5" class="dot s2"/>
<text x="202.1" y="133.8" class="lbl s2" text-anchor="middle">P</text>
<line x1="78.1" y1="182.4" x2="142.4" y2="134.3" pathLength="1" class="draw s3 hl"/>
<line x1="241.9" y1="182.4" x2="142.4" y2="134.3" pathLength="1" class="draw s3 hl"/>
<circle cx="142.4" cy="134.3" r="2.5" class="dot s3"/>
<text x="133.4" y="129.3" class="lbl s3" text-anchor="middle">Q</text>
<circle cx="160" cy="225" r="92.3" class="dash sC s4"/>
<line x1="78.1" y1="182.4" x2="136.1" y2="314.2" pathLength="1" class="draw s5 sD"/>
<line x1="241.9" y1="182.4" x2="136.1" y2="314.2" pathLength="1" class="draw s5 sD"/>
<circle cx="136.1" cy="314.2" r="2.5" class="dot s5"/>
<text x="132.5" y="332.7" class="lbl s5" text-anchor="middle">R</text>
</svg>
:::

**বিশেষ নির্বচন:** $A,B,C,D$ একই বৃত্তের উপর চারটি বিন্দু। $\triangle ABC$-এ $\angle CAB$ ও $\angle CBA$-এর সমদ্বিখণ্ডক $P$-তে এবং $\triangle ABD$-এ $\angle DAB$ ও $\angle DBA$-এর সমদ্বিখণ্ডক $Q$-তে মিলিত হয়েছে। প্রমাণ করতে হবে যে, $A,Q,P,B$ সমবৃত্ত।

**অঙ্কন:** $A,P,B$ বিন্দু তিনটি দিয়ে একটি বৃত্ত আঁকি। $AB$-এর যে পাশে $P$ আছে তার বিপরীত পাশে এই বৃত্তের উপর একটি বিন্দু $R$ নিই। $A,R$ ও $B,R$ যোগ করি।

**প্রমাণ:**

*প্রথম অংশ: $\angle APB=\angle AQB$।* $\triangle APB$ থেকে পাই,

$$\begin{aligned}
\angle APB &= 180^\circ-(\angle PAB+\angle PBA) \\
&= 180^\circ-\frac12(\angle CAB+\angle CBA) \\
&= 180^\circ-\frac12(180^\circ-\angle ACB) \\
&= 90^\circ+\frac12\angle ACB
\end{aligned}$$

একইভাবে $\triangle AQB$ ও $\triangle ADB$ থেকে, $\angle AQB=90^\circ+\dfrac12\angle ADB$।

কিন্তু $\angle ACB=\angle ADB$, কারণ কোণ দুইটি একই চাপ $AB$-এর উপর দণ্ডায়মান বৃত্তস্থ কোণ (উপপাদ্য ২১)। $\therefore \angle APB=\angle AQB$।

*দ্বিতীয় অংশ: চারটি বিন্দু সমবৃত্ত।*

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle APB+\angle ARB=180^\circ$ | $APBR$ বৃত্তস্থ চতুর্ভুজ; উপপাদ্য ২৩ |
| ২. $\angle AQB+\angle ARB=180^\circ$ | ধাপ ১ এবং $\angle APB=\angle AQB$ |
| ৩. $A,Q,B,R$ সমবৃত্ত | $AQBR$ চতুর্ভুজের বিপরীত কোণ সম্পূরক; উপপাদ্য ২৪ |
| ৪. $Q$ বিন্দু $A,R,B$ বিন্দুগামী বৃত্তের উপর আছে | ধাপ ৩ |
| ৫. $P$ বিন্দুও $A,R,B$ বিন্দুগামী বৃত্তের উপর আছে | অঙ্কন অনুসারে |
| ৬. $\therefore A,Q,P,B$ বিন্দু চারটি সমবৃত্ত | তিনটি অসমরেখ বিন্দু $A,R,B$ দিয়ে একটিমাত্র বৃত্ত যায় |

**(প্রমাণিত)**

::: tip একই পাশে সমান কোণ
দ্বিতীয় অংশের যুক্তিটি সাধারণ: $AB$ রেখাংশের **একই পাশে** দুইটি বিন্দু $P$ ও $Q$-তে $\angle APB=\angle AQB$ হলে $A,B,P,Q$ সব সময় সমবৃত্ত।
:::
:::

::: q ৩
$O$ কেন্দ্রবিশিষ্ট বৃত্তের $AB$ ও $CD$ জ্যা দুইটি বৃত্তের অভ্যন্তরে অবস্থিত কোনো বিন্দুতে সমকোণে মিলিত হয়েছে। প্রমাণ করো যে, $\angle AOD+\angle BOC=$ দুই সমকোণ।
:::
::: sol
::: fig চিত্র: $AB\perp CD$; $\angle AOD$ ও $\angle BOC$ রঙিন
<svg viewBox="0 0 320 280" width="300" class="anim">
<polygon points="160,140 54.8,172 125,244.3" class="fillA s3" style="stroke:none"/>
<polygon points="160,140 265.2,172 125,35.7" class="fillB s3" style="stroke:none"/>
<circle cx="160" cy="140" r="110" class="s1"/>
<circle cx="160" cy="140" r="2.5" class="dot s1"/>
<text x="169" y="162" class="lbl s1" text-anchor="middle">O</text>
<line x1="54.8" y1="172" x2="265.2" y2="172" pathLength="1" class="draw s1"/>
<line x1="125" y1="35.7" x2="125" y2="244.3" pathLength="1" class="draw s1"/>
<path d="M 135 172 L 135 182 L 125 182" class="thin s1"/>
<text x="115" y="190" class="lbl s1" text-anchor="middle">E</text>
<text x="41.4" y="181.1" class="lbl s1" text-anchor="middle">A</text>
<text x="278.6" y="181.1" class="lbl s1" text-anchor="middle">B</text>
<text x="120.5" y="27.4" class="lbl s1" text-anchor="middle">C</text>
<text x="120.5" y="262.6" class="lbl s1" text-anchor="middle">D</text>
<line x1="54.8" y1="172" x2="125" y2="35.7" pathLength="1" class="draw s2 hl"/>
<line x1="160" y1="140" x2="54.8" y2="172" pathLength="1" class="draw s3 aux"/>
<line x1="160" y1="140" x2="265.2" y2="172" pathLength="1" class="draw s3 aux"/>
<line x1="160" y1="140" x2="125" y2="35.7" pathLength="1" class="draw s3 aux"/>
<line x1="160" y1="140" x2="125" y2="244.3" pathLength="1" class="draw s3 aux"/>
<path d="M 66.7 148.9 A 26 26 0 0 1 80.8 172" class="arc s4"/>
<path d="M 111.3 62.4 A 30 30 0 0 0 125 65.7" class="arc s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ ও $CD$ জ্যা দুইটি বৃত্তের ভেতরে $E$ বিন্দুতে সমকোণে মিলিত হয়েছে, অর্থাৎ $\angle AEC=90^\circ$। প্রমাণ করতে হবে যে, $\angle AOD+\angle BOC=$ দুই সমকোণ।

**অঙ্কন:** $A,C$ যোগ করি। $OA, OB, OC, OD$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AOD=2\angle ACD$ | একই চাপ $AD$-এর উপর কেন্দ্রস্থ কোণ বৃত্তস্থ কোণের দ্বিগুণ (উপপাদ্য ২০) |
| ২. $\angle BOC=2\angle BAC$ | একই চাপ $BC$-এর উপর কেন্দ্রস্থ ও বৃত্তস্থ কোণ (উপপাদ্য ২০) |
| ৩. $\angle AOD+\angle BOC$ $=2(\angle ACD+\angle BAC)$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\triangle AEC$-এ $\angle ACE+\angle EAC=90^\circ$ | $\angle AEC=90^\circ$, আর ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ |
| ৫. $\angle ACD+\angle BAC=90^\circ$ | $E$ বিন্দু $CD$ ও $AB$-এর উপর, তাই $\angle ACE=\angle ACD$, $\angle EAC=\angle BAC$ |
| ৬. $\angle AOD+\angle BOC$ $=2\times90^\circ=180^\circ$ | ধাপ ৩ ও ৫ |

$\therefore \angle AOD+\angle BOC=$ দুই সমকোণ। **(প্রমাণিত)**
:::

::: q ৪
$ABCD$ চতুর্ভুজের বিপরীত কোণদ্বয় পরস্পর সম্পূরক। $AC$ রেখা যদি $\angle BAD$-এর সমদ্বিখণ্ডক হয়, তবে প্রমাণ করো যে, $BC=CD$।
:::
::: sol
::: fig চিত্র: $AC$, $\angle BAD$-এর সমদ্বিখণ্ডক
<svg viewBox="0 0 320 275" width="300" class="anim">
<line x1="69.1" y1="82.5" x2="79.6" y2="202.5" pathLength="1" class="draw s1"/>
<line x1="79.6" y1="202.5" x2="212.5" y2="225.9" pathLength="1" class="draw s1"/>
<line x1="212.5" y1="225.9" x2="258.7" y2="99.1" pathLength="1" class="draw s1"/>
<line x1="258.7" y1="99.1" x2="69.1" y2="82.5" pathLength="1" class="draw s1"/>
<text x="56.9" y="80.5" class="lbl s1" text-anchor="middle">A</text>
<text x="68.8" y="216.5" class="lbl s1" text-anchor="middle">B</text>
<text x="219.5" y="243.1" class="lbl s1" text-anchor="middle">C</text>
<text x="271.8" y="99.3" class="lbl s1" text-anchor="middle">D</text>
<line x1="69.1" y1="82.5" x2="212.5" y2="225.9" pathLength="1" class="draw s2 hl"/>
<path d="M 71.5 110.4 A 28 28 0 0 0 88.9 102.3" class="arc s2"/>
<path d="M 92.4 105.8 A 33 33 0 0 0 101.9 85.4" class="arc s2"/>
<circle cx="160" cy="135" r="105" class="dash s3"/>
<line x1="79.6" y1="202.5" x2="258.7" y2="99.1" pathLength="1" class="draw s4 aux"/>
<path d="M 105.2 207 A 26 26 0 0 0 102.1 189.5" class="arc s4"/>
<path d="M 236.2 112.1 A 26 26 0 0 0 249.8 123.5" class="arc s4"/>
<line x1="142.7" y1="218.7" x2="144.4" y2="208.9" class="thin s5"/>
<line x1="147.6" y1="219.6" x2="149.4" y2="209.7" class="thin s5"/>
<line x1="239.4" y1="166.6" x2="230" y2="163.1" class="thin s5"/>
<line x1="241.1" y1="161.9" x2="231.7" y2="158.5" class="thin s5"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজে বিপরীত কোণগুলো সম্পূরক এবং $\angle BAC=\angle CAD$। প্রমাণ করতে হবে যে, $BC=CD$।

**অঙ্কন:** $B,D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $A,B,C,D$ বিন্দু চারটি সমবৃত্ত | বিপরীত কোণ সম্পূরক; উপপাদ্য ২৪ |
| ২. $\angle CBD=\angle CAD$ | একই চাপ $CD$-এর উপর বৃত্তস্থ কোণ; উপপাদ্য ২১ |
| ৩. $\angle CDB=\angle BAC$ | একই চাপ $BC$-এর উপর বৃত্তস্থ কোণ; উপপাদ্য ২১ |
| ৪. $\angle BAC=\angle CAD$ | $AC$, $\angle BAD$-এর সমদ্বিখণ্ডক |
| ৫. $\triangle BCD$-এ $\angle CBD=\angle CDB$ | ধাপ ২, ৩ ও ৪ |
| ৬. $\therefore BC=CD$ | ত্রিভুজের সমান কোণের বিপরীত বাহু সমান |

**(প্রমাণিত)**
:::
