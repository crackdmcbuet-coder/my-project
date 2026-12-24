## অনুশীলনী ৪

::: tip এই অনুশীলনীতে যা যা লাগবে
- **সমান কোণ, সমান বাহু:** ত্রিভুজের দুটি কোণ সমান হলে তাদের বিপরীত বাহু দুটিও সমান। বাহুর সমষ্টি বা অন্তরকে একটিমাত্র রেখাংশ বানাতে এটিই মূল কৌশল।
- **বহিঃস্থ কোণ:** ত্রিভুজের বহিঃস্থ কোণ $=$ বিপরীত অন্তঃস্থ কোণ দুটির সমষ্টি; আর তিন কোণের সমষ্টি $180^\circ$।
- **লম্বদ্বিখণ্ডক:** এর যেকোনো বিন্দু রেখাংশটির দুই প্রান্ত থেকে সমদূরবর্তী (বৃত্তের কেন্দ্র খুঁজতে লাগে)।
- **স্পর্শক ও বৃত্ত:** স্পর্শক স্পর্শবিন্দুগামী ব্যাসার্ধের উপর লম্ব; দুটি বৃত্ত স্পর্শ করলে স্পর্শবিন্দু কেন্দ্রদ্বয়ের সংযোজক রেখায় থাকে।
- **লেখার ক্রম:** উপাত্তের চিত্র → অঙ্কনের বিবরণ → প্রমাণ। চিত্রে কম্পাসের দাগ মুছবে না।
:::

::: q ১
ত্রিভুজের দুটি কোণ ও তাদের বিপরীত বাহুদ্বয়ের অন্তর দেওয়া আছে, ত্রিভুজটি আঁকো।
:::
::: sol
মনে করি, ত্রিভুজের দুটি কোণ $\angle x$ ও $\angle y$ (যেখানে $\angle x>\angle y$) এবং এদের বিপরীত বাহুদ্বয়ের অন্তর $d$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: প্রদত্ত $\angle x$, $\angle y$, $d$ এবং $\frac12(\angle x+\angle y)$ কোণ তৈরি
<svg viewBox="0 0 460 205" width="440" class="anim">
<line x1="28" y1="20" x2="103" y2="20" pathLength="1" class="draw s1"/>
<line x1="28" y1="24" x2="28" y2="16" pathLength="1" class="draw s1 thin"/>
<line x1="103" y1="24" x2="103" y2="16" pathLength="1" class="draw s1 thin"/>
<text x="14" y="25" class="lbl s1" text-anchor="middle">d</text>
<line x1="25" y1="145" x2="100" y2="145" pathLength="1" class="draw s1"/>
<line x1="25" y1="145" x2="45.7" y2="67.7" pathLength="1" class="draw s1"/>
<path d="M 45.0 145.0 A 20.0 20.0 0 0 0 30.2 125.7" pathLength="1" class="draw s1 arc"/>
<text x="50.4" y="130.5" class="lbl s1" text-anchor="middle">x</text>
<line x1="125" y1="145" x2="200" y2="145" pathLength="1" class="draw s1"/>
<line x1="125" y1="145" x2="186.3" y2="93.6" pathLength="1" class="draw s1"/>
<path d="M 145.0 145.0 A 20.0 20.0 0 0 0 140.3 132.1" pathLength="1" class="draw s1 arc"/>
<text x="155.1" y="139.1" class="lbl s1" text-anchor="middle">y</text>
<line x1="300" y1="145" x2="440" y2="145" pathLength="1" class="draw s2"/>
<path d="M 324.0 145.0 A 24.0 24.0 0 0 0 318.4 129.6" pathLength="1" class="draw s2 arc"/>
<text x="333.8" y="137.7" class="lbl s2" text-anchor="middle">y</text>
<line x1="300" y1="145" x2="395.8" y2="64.7" pathLength="1" class="draw s2 thin"/>
<path d="M 315.3 132.1 A 20.0 20.0 0 0 0 291.5 126.9" pathLength="1" class="draw s3 arc"/>
<text x="299.2" y="118.0" class="lbl s3" text-anchor="middle">x</text>
<line x1="300" y1="145" x2="249.3" y2="36.2" pathLength="1" class="draw s3"/>
<path d="M 360.0 145.0 A 60.0 60.0 0 0 0 274.6 90.6" pathLength="1" class="draw s4 arc"/>
<path d="M 353.6 80.3 A 65.0 65.0 0 0 0 325.9 89.7" pathLength="1" class="draw s4 arc"/>
<path d="M 339.2 98.1 A 65.0 65.0 0 0 0 336.0 69.1" pathLength="1" class="draw s4 arc"/>
<line x1="300" y1="145" x2="372.5" y2="31.1" pathLength="1" class="draw s5 aux"/>
<text x="372.5" y="25.1" class="num tA s5" text-anchor="middle">½(x+y)</text>
<text x="100" y="185" class="bn s1" text-anchor="middle">প্রদত্ত উপাত্ত</text>
<text x="360" y="185" class="bn s2" text-anchor="middle">½(x+y) কোণ তৈরি</text>
</svg>
:::

**কৌশল:** ধরি, $\angle B=\angle x$ ও $\angle C=\angle y$। বড় কোণের বিপরীত বাহু বড়, তাই $AC>AB$। বড় বাহু $AC$ থেকে ছোট বাহু $AB$-এর সমান $AD$ কেটে নিলে বাকি থাকে $CD=d$। তখন $\triangle ABD$ সমদ্বিবাহু, যার শিরঃকোণ $\angle A=180^\circ-(\angle x+\angle y)$। তাই $\triangle ABD$-এর সমান কোণ দুটির প্রতিটি $\frac12(180^\circ-\angle A)=\frac12(\angle x+\angle y)$।

::: fig চিত্র: দুটি কোণ ও তাদের বিপরীত বাহুদ্বয়ের অন্তর থেকে $\triangle ABC$
<svg viewBox="0 0 360 220" width="360" class="anim">
<polygon points="252.2,190.0 189.1,54.8 28,190" class="fillA s6"/>
<line x1="28" y1="190" x2="328" y2="190" pathLength="1" class="draw s1"/>
<line x1="28" y1="190" x2="223.6" y2="25.9" pathLength="1" class="draw s2"/>
<line x1="103" y1="190" x2="201.0" y2="36.2" pathLength="1" class="draw s3 aux"/>
<line x1="189.1" y1="54.8" x2="252.2" y2="190.0" pathLength="1" class="draw s5 hl"/>
<path d="M 102.1 201.7 A 75.0 75.0 0 0 0 102.1 178.3" pathLength="1" class="draw s1 arc"/>
<path d="M 56.0 190.0 A 28.0 28.0 0 0 0 49.4 172.0" pathLength="1" class="draw s2 arc"/>
<path d="M 55.2 171.2 A 23.7 23.7 0 0 0 44.1 174.2" pathLength="1" class="draw s2 arc"/>
<path d="M 127.0 190.0 A 24.0 24.0 0 0 0 115.9 169.8" pathLength="1" class="draw s3 arc"/>
<path d="M 120.4 167.6 A 20.3 20.3 0 0 0 112.1 172.9" pathLength="1" class="draw s3 arc"/>
<path d="M 176.2 75.0 A 24.0 24.0 0 0 0 199.3 76.5" pathLength="1" class="draw s5 arc"/>
<path d="M 198.7 81.4 A 20.3 20.3 0 0 0 198.7 71.6" pathLength="1" class="draw s5 arc"/>
<text x="16" y="196" class="lbl s1" text-anchor="middle">C</text>
<text x="114" y="208" class="lbl s1" text-anchor="middle">D</text>
<text x="340" y="195" class="lbl s1" text-anchor="middle">X</text>
<text x="65.5" y="207" class="lbl s1" text-anchor="middle">d</text>
<text x="233.6" y="27.9" class="lbl s2" text-anchor="middle">Y</text>
<text x="65.6" y="181.3" class="lbl s2" text-anchor="middle">y</text>
<text x="201.0" y="28.0" class="lbl s3" text-anchor="middle">E</text>
<text x="179.1" y="46.8" class="lbl s3" text-anchor="middle">B</text>
<text x="252.2" y="210.0" class="lbl s5" text-anchor="middle">A</text>
<circle cx="28" cy="190" r="2.5" class="dot s1"/>
<circle cx="103" cy="190" r="2.5" class="dot s1"/>
<circle cx="189.1" cy="54.8" r="2.5" class="dot s3"/>
<circle cx="252.2" cy="190.0" r="2.5" class="dot s5"/>
</svg>
:::

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রশ্মি $CX$ থেকে $CD=d$ কেটে নিই।
2. $C$ বিন্দুতে $\angle y$-এর সমান $\angle XCY$ আঁকি।
3. $\angle x$ ও $\angle y$ পাশাপাশি এঁকে তাদের সমষ্টিকে সমদ্বিখণ্ডিত করি। $D$ বিন্দুতে $CX$-এর যে পাশে $CY$ আছে সেই পাশে $\angle XDE=\frac12(\angle x+\angle y)$ আঁকি। $DE$ রেখা $CY$-কে $B$ বিন্দুতে ছেদ করে।
4. $BD$ রেখার যে পাশে $X$ আছে সেই পাশে $B$ বিন্দুতে $\angle XDB$-এর সমান $\angle DBA$ আঁকি। $BA$ রেখা $CX$-কে $A$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ACB=\angle y$ | অঙ্কনানুসারে |
| ২. $\angle ADB=\angle ABD=\frac12(\angle x+\angle y)$ | অঙ্কনানুসারে |
| ৩. $\therefore AB=AD$ | সমান কোণের বিপরীত বাহু সমান |
| ৪. $\therefore AC-AB=AC-AD=CD=d$ | অঙ্কনানুসারে $CD=d$ |
| ৫. $\triangle BCD$-এ $\angle ADB=\angle DCB+\angle CBD$ | বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণদ্বয়ের সমষ্টি |
| ৬. $\therefore \angle CBD=\frac12(\angle x+\angle y)-\angle y=\frac12(\angle x-\angle y)$ | ধাপ ১, ২ ও ৫ |
| ৭. $\angle ABC=\angle CBD+\angle ABD$ $=\frac12(\angle x-\angle y)+\frac12(\angle x+\angle y)=\angle x$ | ধাপ ২ ও ৬ |

অর্থাৎ $\angle ABC=\angle x$, $\angle ACB=\angle y$ এবং এদের বিপরীত বাহু $AC$ ও $AB$-এর অন্তর $d$।

$\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ। **(প্রমাণিত)**

::: warn অঙ্কনের শর্ত
$\angle x+\angle y<180^\circ$ এবং $\angle x>\angle y$ হতে হবে। কোণ দুটি সমান হলে বিপরীত বাহু দুটিও সমান, তাই $d>0$ হওয়া সম্ভব নয়।
:::
:::

::: q ২
ত্রিভুজের ভূমি, ভূমিসংলগ্ন কোণদ্বয়ের অন্তর ও অপর বাহুদ্বয়ের সমষ্টি দেওয়া আছে, ত্রিভুজটি আঁকো।
:::
::: sol
মনে করি, ত্রিভুজের ভূমি $a$, ভূমিসংলগ্ন কোণদ্বয়ের অন্তর $\angle x$ এবং অপর বাহুদ্বয়ের সমষ্টি $s$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: প্রদত্ত ভূমি $a$, সমষ্টি $s$, অন্তর $\angle x$ এবং $\frac12\angle x$ তৈরি
<svg viewBox="0 0 480 150" width="455" class="anim">
<line x1="28" y1="25" x2="168" y2="25" pathLength="1" class="draw s1"/>
<line x1="28" y1="29" x2="28" y2="21" pathLength="1" class="draw s1 thin"/>
<line x1="168" y1="29" x2="168" y2="21" pathLength="1" class="draw s1 thin"/>
<text x="14" y="30" class="lbl s1" text-anchor="middle">a</text>
<line x1="28" y1="50" x2="276.5" y2="50" pathLength="1" class="draw s1"/>
<line x1="28" y1="54" x2="28" y2="46" pathLength="1" class="draw s1 thin"/>
<line x1="276.5" y1="54" x2="276.5" y2="46" pathLength="1" class="draw s1 thin"/>
<text x="14" y="55" class="lbl s1" text-anchor="middle">s</text>
<line x1="28" y1="115" x2="118" y2="115" pathLength="1" class="draw s1"/>
<line x1="28" y1="115" x2="78.8" y2="79.4" pathLength="1" class="draw s1"/>
<path d="M 52.0 115.0 A 24.0 24.0 0 0 0 47.7 101.2" pathLength="1" class="draw s1 arc"/>
<text x="62.3" y="109.2" class="lbl s1" text-anchor="middle">x</text>
<line x1="310" y1="105" x2="440" y2="105" pathLength="1" class="draw s2"/>
<line x1="310" y1="105" x2="412.4" y2="33.3" pathLength="1" class="draw s2"/>
<path d="M 380.0 105.0 A 70.0 70.0 0 0 0 367.3 64.8" pathLength="1" class="draw s3 arc"/>
<path d="M 418.0 80.9 A 45.0 45.0 0 0 0 403.6 66.7" pathLength="1" class="draw s3 arc"/>
<path d="M 408.6 82.7 A 45.0 45.0 0 0 0 412.3 62.8" pathLength="1" class="draw s3 arc"/>
<line x1="310" y1="105" x2="438.8" y2="64.4" pathLength="1" class="draw s4 aux"/>
<path d="M 336.0 105.0 A 26.0 26.0 0 0 0 334.8 97.2" pathLength="1" class="draw s4 arc"/>
<text x="451.8" y="63.4" class="num tA s4" text-anchor="middle">½x</text>
<text x="70" y="138" class="bn s1" text-anchor="middle">প্রদত্ত উপাত্ত</text>
<text x="375" y="138" class="bn s2" text-anchor="middle">∠x এর সমদ্বিখণ্ডন</text>
</svg>
:::

**কৌশল:** $BA$-কে $D$ পর্যন্ত এমনভাবে বাড়াই যেন $AD=AC$ হয়; তখন $BD=s$ এবং $\angle ACD=\angle ADC=\frac12\angle A$। $\angle B$ বড় ভূমিসংলগ্ন কোণ হলে $\angle B-\angle C=\angle x$, তাই

$$\begin{aligned}
\angle BCD &= \angle C+\tfrac12\angle A \\
&= \angle C+\tfrac12\left(180^\circ-\angle B-\angle C\right) \\
&= 90^\circ-\tfrac12(\angle B-\angle C) \\
&= 90^\circ-\tfrac12\angle x
\end{aligned}$$

অর্থাৎ $\angle BCD$ আগে থেকেই জানা, আর $BC=a$ ও $BD=s$ থেকে $D$ বিন্দু পাওয়া যায়।

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রেখা থেকে $BC=a$ কেটে নিই।
2. $C$ বিন্দুতে $BC$-এর উপর $CF$ লম্ব আঁকি।
3. $\angle x$-কে সমদ্বিখণ্ডিত করি। $\angle BCF$-এর ভিতরে $\angle FCE=\frac12\angle x$ আঁকি। তাহলে $\angle BCE=90^\circ-\frac12\angle x$।
4. $B$-কে কেন্দ্র করে $s$-এর সমান ব্যাসার্ধ নিয়ে একটি বৃত্তচাপ আঁকি, যা $CE$ রেখাকে $D$ বিন্দুতে ছেদ করে।
5. $B$, $D$ যোগ করি।
6. $\angle BCD$-এর ভিতরে $C$ বিন্দুতে $\angle BDC$-এর সমান $\angle DCA$ আঁকি। $CA$ রেখা $BD$-কে $A$ বিন্দুতে ছেদ করে।

::: fig চিত্র: $BD=s$, $\angle DCA=\angle BDC$ এঁকে $\triangle ABC$
<svg viewBox="0 0 280 315" width="290" class="anim">
<polygon points="70.7,189.1 45,285 185,285" class="fillA s7"/>
<line x1="30" y1="285" x2="240" y2="285" pathLength="1" class="draw s1"/>
<line x1="185" y1="285" x2="185" y2="35" pathLength="1" class="draw s2 thin"/>
<line x1="185" y1="285" x2="101.8" y2="21.1" pathLength="1" class="draw s3 aux"/>
<line x1="45" y1="285" x2="109.3" y2="45.0" pathLength="1" class="draw s5"/>
<line x1="185" y1="285" x2="70.7" y2="189.1" pathLength="1" class="draw s6 hl"/>
<path d="M 146.1 58.0 A 248.5 248.5 0 0 0 71.0 37.9" pathLength="1" class="draw s4 arc"/>
<path d="M185 273 h12 v12" class="thin s2"/>
<path d="M 185.0 190.0 A 95.0 95.0 0 0 0 156.4 194.4" pathLength="1" class="draw s3 arc"/>
<text x="166.1" y="166.4" class="num s3" text-anchor="middle">½x</text>
<path d="M 161.3 175.4 A 80.3 80.3 0 0 0 156.3 214.0" pathLength="1" class="draw s3 arc"/>
<path d="M 99.5 81.7 A 38.0 38.0 0 0 0 120.7 81.2" pathLength="1" class="draw s6 arc"/>
<path d="M 173.6 248.8 A 38.0 38.0 0 0 0 155.9 260.6" pathLength="1" class="draw s6 arc"/>
<path d="M 153.5 253.1 A 32.1 32.1 0 0 0 160.0 267.2" pathLength="1" class="draw s6 arc"/>
<text x="41" y="303" class="lbl s1" text-anchor="middle">B</text>
<text x="185" y="303" class="lbl s1" text-anchor="middle">C</text>
<text x="115.0" y="302" class="lbl s1" text-anchor="middle">a</text>
<text x="196" y="41" class="lbl s2" text-anchor="middle">F</text>
<text x="97.8" y="15.1" class="lbl s3" text-anchor="middle">E</text>
<text x="94.3" y="61.0" class="lbl s4" text-anchor="middle">D</text>
<text x="57.7" y="191.1" class="lbl s6" text-anchor="middle">A</text>
<circle cx="45" cy="285" r="2.5" class="dot s1"/>
<circle cx="185" cy="285" r="2.5" class="dot s1"/>
<circle cx="109.3" cy="45.0" r="2.5" class="dot s4"/>
<circle cx="70.7" cy="189.1" r="2.5" class="dot s6"/>
</svg>
:::

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | অঙ্কনানুসারে |
| ২. $\angle ACD=\angle ADC$ | অঙ্কনানুসারে |
| ৩. $\therefore AD=AC$ | সমান কোণের বিপরীত বাহু সমান |
| ৪. $\therefore BA+AC=BA+AD=BD=s$ | অঙ্কনানুসারে $BD=s$ |
| ৫. $\angle ACB=\angle BCD-\angle ACD$ $=90^\circ-\frac12\angle x-\angle ADC$ | অঙ্কনানুসারে $\angle BCD=90^\circ-\frac12\angle x$ |
| ৬. $\angle ABC=180^\circ-\angle BCD-\angle BDC$ $=90^\circ+\frac12\angle x-\angle ADC$ | $\triangle BCD$-এর তিন কোণের সমষ্টি $180^\circ$ |
| ৭. $\therefore \angle ABC-\angle ACB=\frac12\angle x+\frac12\angle x=\angle x$ | ধাপ ৬ থেকে ধাপ ৫ বিয়োগ করে |

অর্থাৎ $\triangle ABC$-এ ভূমি $BC=a$, ভূমিসংলগ্ন কোণদ্বয়ের অন্তর $\angle x$ এবং $AB+AC=s$।

$\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ। **(প্রমাণিত)**

::: warn অঙ্কনের শর্ত
ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বড়, তাই $s>a$ হতে হবে। এছাড়া $\angle x<180^\circ$।
:::
:::

