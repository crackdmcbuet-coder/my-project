::: q ৩
ভূমি, শিরঃকোণ ও অপর কোণদ্বয়ের সমষ্টি দেওয়া আছে, ত্রিভুজটি আঁকো।
:::
::: sol
মনে করি, ত্রিভুজের ভূমি $a$, শিরঃকোণ $\angle x$ এবং অপর কোণদ্বয়ের সমষ্টি $\angle y$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: প্রদত্ত ভূমি $a$, শিরঃকোণ $\angle x$ ও অপর দুই কোণের সমষ্টি $\angle y$
<svg viewBox="0 0 430 130" width="420" class="anim">
<line x1="28" y1="45" x2="148" y2="45" pathLength="1" class="draw s1"/>
<line x1="28" y1="49" x2="28" y2="41" pathLength="1" class="draw s1 thin"/>
<line x1="148" y1="49" x2="148" y2="41" pathLength="1" class="draw s1 thin"/>
<text x="14" y="50" class="lbl s1" text-anchor="middle">a</text>
<line x1="200" y1="90" x2="280" y2="90" pathLength="1" class="draw s1"/>
<line x1="200" y1="90" x2="226.7" y2="16.7" pathLength="1" class="draw s1"/>
<path d="M 220.0 90.0 A 20.0 20.0 0 0 0 206.8 71.2" pathLength="1" class="draw s1 arc"/>
<text x="227.0" y="76.1" class="lbl s1" text-anchor="middle">x</text>
<line x1="330" y1="90" x2="410" y2="90" pathLength="1" class="draw s1"/>
<line x1="330" y1="90" x2="303.3" y2="16.7" pathLength="1" class="draw s1"/>
<path d="M 350.0 90.0 A 20.0 20.0 0 0 0 323.2 71.2" pathLength="1" class="draw s1 arc"/>
<text x="348.9" y="68.0" class="lbl s1" text-anchor="middle">y</text>
<text x="88" y="117" class="bn s1" text-anchor="middle">প্রদত্ত উপাত্ত</text>
<text x="235" y="117" class="bn s1" text-anchor="middle">শিরঃকোণ</text>
<text x="365" y="117" class="bn s1" text-anchor="middle">সমষ্টি</text>
</svg>
:::

::: warn আগে উপাত্ত যাচাই করো
ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$, তাই $\angle x+\angle y=180^\circ$ হতেই হবে।

- $\angle x+\angle y\neq180^\circ$ হলে এমন কোনো ত্রিভুজ নেই।
- $\angle x+\angle y=180^\circ$ হলে $\angle y$ আসলে নতুন কোনো তথ্য দেয় না। তাই শর্ত মেনে **অসংখ্য** ত্রিভুজ আঁকা যায়; নিচে তার একটি আঁকা হলো।
:::

::: fig চিত্র: $\angle CBD=\angle y$ কোণকে $BE$ দিয়ে দুই ভাগ করে $\triangle ABC$
<svg viewBox="0 0 340 235" width="350" class="anim">
<polygon points="138.6,68.6 75,205 275,205" class="fillA s6"/>
<line x1="55" y1="205" x2="310" y2="205" pathLength="1" class="draw s1"/>
<line x1="75" y1="205" x2="23.7" y2="64.0" pathLength="1" class="draw s2"/>
<line x1="75" y1="205" x2="155.3" y2="32.8" pathLength="1" class="draw s3 aux"/>
<line x1="275" y1="205" x2="113.9" y2="43.9" pathLength="1" class="draw s5 hl"/>
<path d="M 101.0 205.0 A 26.0 26.0 0 0 0 66.1 180.6" pathLength="1" class="draw s2 arc"/>
<path d="M 67.2 175.3 A 22.0 22.0 0 0 0 66.3 185.9" pathLength="1" class="draw s2 arc"/>
<path d="M 97.0 157.9 A 52.0 52.0 0 0 0 57.2 156.1" pathLength="1" class="draw s4 arc"/>
<path d="M 238.2 168.2 A 52.0 52.0 0 0 0 223.0 205.0" pathLength="1" class="draw s4 arc"/>
<path d="M 235.8 157.8 A 44.0 44.0 0 0 0 243.1 177.8" pathLength="1" class="draw s4 arc"/>
<text x="75" y="224" class="lbl s1" text-anchor="middle">B</text>
<text x="275" y="224" class="lbl s1" text-anchor="middle">C</text>
<text x="175.0" y="222" class="lbl s1" text-anchor="middle">a</text>
<text x="13.7" y="64.0" class="lbl s2" text-anchor="middle">D</text>
<text x="166.3" y="34.8" class="lbl s3" text-anchor="middle">E</text>
<text x="103.9" y="43.9" class="lbl s5" text-anchor="middle">F</text>
<text x="155.6" y="73.6" class="lbl s5" text-anchor="middle">A</text>
<circle cx="75" cy="205" r="2.5" class="dot s1"/>
<circle cx="275" cy="205" r="2.5" class="dot s1"/>
<circle cx="138.6" cy="68.6" r="2.5" class="dot s5"/>
</svg>
:::

**অঙ্কনের বিবরণ:** (ধরি, $\angle x+\angle y=180^\circ$)

1. যেকোনো রেখা থেকে $BC=a$ কেটে নিই।
2. $B$ বিন্দুতে $\angle y$-এর সমান $\angle CBD$ আঁকি।
3. $\angle CBD$-এর ভিতরে যেকোনো একটি রশ্মি $BE$ আঁকি। এতে $\angle y$ দুই ভাগ হলো: $\angle CBE$ ও $\angle EBD$।
4. $BC$-এর যে পাশে $E$ আছে সেই পাশে $C$ বিন্দুতে $\angle EBD$-এর সমান $\angle BCF$ আঁকি।
5. $BE$ ও $CF$ পরস্পরকে $A$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$-ই একটি উদ্দিষ্ট ত্রিভুজ।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | অঙ্কনানুসারে |
| ২. $\angle ABC+\angle ACB=\angle CBE+\angle EBD$ | অঙ্কনানুসারে $\angle ACB=\angle BCF=\angle EBD$ |
| ৩. $\therefore \angle ABC+\angle ACB=\angle CBD=\angle y$ | অঙ্কনানুসারে $\angle CBD=\angle y$ |
| ৪. $\angle BAC=180^\circ-(\angle ABC+\angle ACB)=180^\circ-\angle y$ | ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ |
| ৫. $\therefore \angle BAC=\angle x$ | $\angle x+\angle y=180^\circ$ |

$\therefore \triangle ABC$-ই নির্ণেয় একটি ত্রিভুজ। **(প্রমাণিত)**

**ত্রিভুজটি অনন্য নয় কেন?** ৩ নং ধাপে $BE$ রশ্মি ইচ্ছামতো নেওয়া হয়েছে; অন্য রশ্মি নিলে অন্য ত্রিভুজ পাওয়া যেত। একই বৃত্তাংশস্থ কোণগুলো সমান, তাই $BC=a$-এর উপর যে বৃত্তচাপে $\angle x$ কোণ থাকে, তার যেকোনো বিন্দুই শীর্ষ হতে পারে। একটিমাত্র ত্রিভুজ পেতে আরও একটি তথ্য (যেমন একটি ভূমিসংলগ্ন কোণ বা উচ্চতা) লাগবে।

::: fig চিত্র: একই বৃত্তচাপের যেকোনো বিন্দু শীর্ষ হতে পারে; প্রতিটির শিরঃকোণ $\angle x$
<svg viewBox="0 0 300 200" width="300" class="anim">
<path d="M 250.0 170.0 A 106.4 106.4 0 1 0 50.0 170.0" pathLength="1" class="draw s1 aux"/>
<line x1="50" y1="170" x2="250" y2="170" pathLength="1" class="draw s1"/>
<line x1="50" y1="170" x2="68.5" y2="65.2" pathLength="1" class="draw s2"/>
<line x1="250" y1="170" x2="68.5" y2="65.2" pathLength="1" class="draw s2"/>
<circle cx="68.5" cy="65.2" r="2.5" class="dot s2"/>
<text x="50" y="57" class="lbl s2" text-anchor="middle">A₁</text>
<path d="M 65.7 81.0 A 16.0 16.0 0 0 0 82.3 73.2" pathLength="1" class="draw s2 arc"/>
<line x1="50" y1="170" x2="150.0" y2="27.2" pathLength="1" class="draw s3 hl"/>
<line x1="250" y1="170" x2="150.0" y2="27.2" pathLength="1" class="draw s3 hl"/>
<circle cx="150.0" cy="27.2" r="2.5" class="dot s3"/>
<text x="150.0" y="17.2" class="lbl s3" text-anchor="middle">A₂</text>
<path d="M 140.8 40.3 A 16.0 16.0 0 0 0 159.2 40.3" pathLength="1" class="draw s3 arc"/>
<line x1="50" y1="170" x2="218.4" y2="52.1" pathLength="1" class="draw s4 sC"/>
<line x1="250" y1="170" x2="218.4" y2="52.1" pathLength="1" class="draw s4 sC"/>
<circle cx="218.4" cy="52.1" r="2.5" class="dot s4"/>
<text x="235" y="43" class="lbl s4" text-anchor="middle">A₃</text>
<path d="M 205.3 61.3 A 16.0 16.0 0 0 0 222.5 67.5" pathLength="1" class="draw s4 arc"/>
<text x="40" y="184" class="lbl s1" text-anchor="middle">B</text>
<text x="260" y="184" class="lbl s1" text-anchor="middle">C</text>
<text x="150.0" y="187" class="lbl s1" text-anchor="middle">a</text>
</svg>
:::
:::

::: q ৪
ভূমি, শিরঃকোণ ও অপর কোণদ্বয়ের অন্তর দেওয়া আছে, ত্রিভুজটি আঁকো।
:::
::: sol
মনে করি, ত্রিভুজের ভূমি $a$, শিরঃকোণ $\angle x$ এবং অপর কোণদ্বয়ের অন্তর $\angle y$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: প্রদত্ত $a$, $\angle x$, $\angle y$ এবং ভূমিসংলগ্ন কোণ দুটি তৈরি
<svg viewBox="0 0 490 185" width="460" class="anim">
<line x1="28" y1="40" x2="138" y2="40" pathLength="1" class="draw s1"/>
<line x1="28" y1="44" x2="28" y2="36" pathLength="1" class="draw s1 thin"/>
<line x1="138" y1="44" x2="138" y2="36" pathLength="1" class="draw s1 thin"/>
<text x="14" y="45" class="lbl s1" text-anchor="middle">a</text>
<line x1="20" y1="140" x2="95" y2="140" pathLength="1" class="draw s1"/>
<line x1="20" y1="140" x2="63.0" y2="78.6" pathLength="1" class="draw s1"/>
<path d="M 44.0 140.0 A 24.0 24.0 0 0 0 33.8 120.3" pathLength="1" class="draw s1 arc"/>
<text x="52.8" y="126.9" class="lbl s1" text-anchor="middle">x</text>
<line x1="115" y1="140" x2="190" y2="140" pathLength="1" class="draw s1"/>
<line x1="115" y1="140" x2="183.0" y2="108.3" pathLength="1" class="draw s1"/>
<path d="M 139.0 140.0 A 24.0 24.0 0 0 0 136.8 129.9" pathLength="1" class="draw s1 arc"/>
<text x="163.8" y="133.2" class="lbl s1" text-anchor="middle">y</text>
<line x1="230" y1="140" x2="470" y2="140" pathLength="1" class="draw s2"/>
<line x1="350" y1="140" x2="413.1" y2="49.9" pathLength="1" class="draw s2"/>
<line x1="350" y1="140" x2="369.1" y2="31.7" pathLength="1" class="draw s3"/>
<path d="M 374.0 140.0 A 24.0 24.0 0 0 0 363.8 120.3" pathLength="1" class="draw s2 arc"/>
<path d="M 367.2 115.4 A 30.0 30.0 0 0 0 355.2 110.5" pathLength="1" class="draw s3 arc"/>
<text x="382.8" y="127.9" class="lbl s2" text-anchor="middle">x</text>
<text x="366.8" y="104.3" class="lbl s3" text-anchor="middle">y</text>
<path d="M 360.8 78.9 A 62.0 62.0 0 0 0 288.0 140.0" pathLength="1" class="draw s4 arc"/>
<path d="M 301.8 67.8 A 60.0 60.0 0 0 0 302.9 94.8" pathLength="1" class="draw s4 arc"/>
<path d="M 313.7 85.8 A 60.0 60.0 0 0 0 287.3 80.0" pathLength="1" class="draw s4 arc"/>
<line x1="350" y1="140" x2="271.6" y2="46.5" pathLength="1" class="draw s5 aux"/>
<text x="221" y="145" class="lbl s2" text-anchor="middle">P</text>
<text x="480" y="145" class="lbl s2" text-anchor="middle">Q</text>
<text x="350" y="157" class="lbl s2" text-anchor="middle">O</text>
<text x="422.1" y="49.9" class="lbl s2" text-anchor="middle">R</text>
<text x="373.1" y="25.7" class="lbl s3" text-anchor="middle">S</text>
<text x="262.6" y="46.5" class="lbl s5" text-anchor="middle">T</text>
<text x="100" y="172" class="bn s1" text-anchor="middle">প্রদত্ত উপাত্ত</text>
</svg>
:::

**কৌশল:** শিরঃকোণ $\angle x$ বলে $\angle B+\angle C=180^\circ-\angle x$, আর দেওয়া আছে $\angle B-\angle C=\angle y$। সমষ্টি থেকে অন্তর বাদ দিলে থাকে $2\angle C$। তাই সেটিকে সমদ্বিখণ্ডিত করলেই $\angle C$ পাওয়া যায়, আর $\angle B=\angle C+\angle y$।

::: fig চিত্র: $\angle CBE=\angle TOR$, $\angle BCF=\angle POT$ এঁকে $\triangle ABC$
<svg viewBox="0 0 310 260" width="310" class="anim">
<polygon points="93.4,49.3 45,230 245,230" class="fillA s4"/>
<line x1="25" y1="230" x2="280" y2="230" pathLength="1" class="draw s1"/>
<line x1="45" y1="230" x2="100.7" y2="22.3" pathLength="1" class="draw s2 aux"/>
<line x1="245" y1="230" x2="75.4" y2="27.9" pathLength="1" class="draw s3 hl"/>
<path d="M 81.0 230.0 A 36.0 36.0 0 0 0 54.3 195.2" pathLength="1" class="draw s2 arc"/>
<path d="M 59.7 190.2 A 30.4 30.4 0 0 0 50.3 201.4" pathLength="1" class="draw s2 arc"/>
<path d="M 221.9 202.4 A 36.0 36.0 0 0 0 209.0 230.0" pathLength="1" class="draw s3 arc"/>
<path d="M 220.8 195.1 A 30.4 30.4 0 0 0 224.6 209.3" pathLength="1" class="draw s3 arc"/>
<text x="45" y="249" class="lbl s1" text-anchor="middle">B</text>
<text x="245" y="249" class="lbl s1" text-anchor="middle">C</text>
<text x="145.0" y="247" class="lbl s1" text-anchor="middle">a</text>
<text x="111.7" y="24.3" class="lbl s2" text-anchor="middle">E</text>
<text x="65.4" y="29.9" class="lbl s3" text-anchor="middle">F</text>
<text x="110.4" y="54.3" class="lbl s3" text-anchor="middle">A</text>
<circle cx="45" cy="230" r="2.5" class="dot s1"/>
<circle cx="245" cy="230" r="2.5" class="dot s1"/>
<circle cx="93.4" cy="49.3" r="2.5" class="dot s3"/>
</svg>
:::

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো সরলরেখা $PQ$-এর উপর $O$ একটি বিন্দু নিই। $O$ বিন্দুতে $\angle QOR=\angle x$ আঁকি। তাহলে $\angle POR=180^\circ-\angle x$।
2. $\angle POR$-এর ভিতরে $\angle ROS=\angle y$ আঁকি।
3. $\angle POS$-কে $OT$ রেখা দিয়ে সমদ্বিখণ্ডিত করি।
4. অন্য একটি রেখা থেকে $BC=a$ কেটে নিই।
5. $BC$-এর একই পাশে $B$ বিন্দুতে $\angle TOR$-এর সমান $\angle CBE$ এবং $C$ বিন্দুতে $\angle POT$-এর সমান $\angle BCF$ আঁকি।
6. $BE$ ও $CF$ পরস্পরকে $A$ বিন্দুতে ছেদ করে।

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | অঙ্কনানুসারে |
| ২. $\angle ABC=\angle TOR$, $\angle ACB=\angle POT$ | অঙ্কনানুসারে |
| ৩. $\angle ABC+\angle ACB=\angle TOR+\angle POT=\angle POR$ $=180^\circ-\angle x$ | $\angle POR$ ও $\angle QOR$ পরস্পর সম্পূরক |
| ৪. $\therefore \angle BAC=180^\circ-(180^\circ-\angle x)=\angle x$ | ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ |
| ৫. $\angle TOR=\angle TOS+\angle ROS=\angle POT+\angle y$ | $OT$, $\angle POS$-এর সমদ্বিখণ্ডক |
| ৬. $\therefore \angle ABC-\angle ACB=\angle TOR-\angle POT=\angle y$ | ধাপ ২ ও ৫ |

অর্থাৎ $\triangle ABC$-এ ভূমি $BC=a$, শিরঃকোণ $\angle BAC=\angle x$ এবং অপর কোণদ্বয়ের অন্তর $\angle y$।

$\therefore \triangle ABC$-ই নির্ণেয় ত্রিভুজ। **(প্রমাণিত)**

::: warn অঙ্কনের শর্ত
$\angle x+\angle y<180^\circ$ হতে হবে; নইলে $\angle POR$-এর ভিতরে $\angle ROS=\angle y$ আঁকার পর $\angle C$-এর জন্য কিছু অবশিষ্ট থাকে না।
:::
:::
