::: q ১০
একটি রম্বসের পরিসীমা $180$ সেমি এবং ক্ষুদ্রতম কর্ণটি $54$ সেমি। এর অপর কর্ণ এবং ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
রম্বসের চার বাহু সমান এবং কর্ণ দুইটি পরস্পরকে **সমকোণে সমদ্বিখণ্ডিত** করে। তাই কর্ণ দুইটি রম্বসকে চারটি সমান সমকোণী ত্রিভুজে ভাগ করে।

::: fig চিত্র: রম্বস $ABCD$, কর্ণদ্বয়ের ছেদবিন্দু $O$ (মাপ সেমিতে)
<svg viewBox="0 0 380 280" width="320" class="anim">
<polygon points="46,140 190,248 334,140 190,32" class="fillA"/>
<line x1="190" y1="248" x2="190" y2="32" pathLength="1" class="draw aux s1"/>
<line x1="46" y1="140" x2="334" y2="140" pathLength="1" class="draw hl s2"/>
<path d="M201 140 L201 129 L190 129" class="thin s3"/>
<text x="32" y="145" class="lbl" text-anchor="middle">A</text>
<text x="190" y="266" class="lbl" text-anchor="middle">B</text>
<text x="348" y="145" class="lbl" text-anchor="middle">C</text>
<text x="190" y="24" class="lbl" text-anchor="middle">D</text>
<text x="179" y="157" class="lbl s3" text-anchor="middle">O</text>
<text x="198" y="202" class="num tA s1" text-anchor="start">27</text>
<text x="198" y="92" class="num tA s1" text-anchor="start">27</text>
<text x="120" y="132" class="num tB s2" text-anchor="middle">?</text>
<text x="270" y="78" class="num" text-anchor="start">45</text>
</svg>
:::

**ধাপ ১ (বাহু):** রম্বসের বাহু $AB=\dfrac{180}{4}=45$ সেমি

**ধাপ ২ (অপর কর্ণ):** ক্ষুদ্রতম কর্ণ $BD=54$ সেমি, তাই $OB=\dfrac{54}{2}=27$ সেমি

সমকোণী $\triangle AOB$-এ $\angle AOB=90^\circ$, অতিভুজ $AB=45$ সেমি। পিথাগোরাসের উপপাদ্য থেকে,
$$\begin{aligned}
OA &= \sqrt{AB^2-OB^2} \\
&= \sqrt{45^2-27^2} \\
&= \sqrt{2025-729} \\
&= \sqrt{1296} = 36
\end{aligned}$$
$\therefore$ অপর কর্ণ $AC=2\times OA=2\times 36=72$ সেমি

**ধাপ ৩ (ক্ষেত্রফল):** রম্বসের ক্ষেত্রফল $=\dfrac12\times$ কর্ণদ্বয়ের গুণফল
$$=\frac12\times 72\times 54=1944 \text{ বর্গ সেমি}$$

**উত্তর:** অপর কর্ণ $72$ সেমি এবং ক্ষেত্রফল $1944$ বর্গ সেমি
:::

::: q ১১
একটি ট্রাপিজিয়ামের সমান্তরাল বাহু দুইটির দৈর্ঘ্যের অন্তর $8$ সেমি এবং এদের লম্ব দূরত্ব $24$ সেমি। যদি ট্রাপিজিয়ামের ক্ষেত্রফল $312$ বর্গ সেমি হয় তবে বাহু দুইটির দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
::: fig চিত্র: ট্রাপিজিয়াম $ABCD$, $AB\parallel DC$
<svg viewBox="0 0 300 270" width="250" class="anim">
<polygon points="70,230 206,230 166,38 94,38" class="fillA"/>
<line x1="94" y1="38" x2="94" y2="230" class="aux dash s1"/>
<path d="M105 230 L105 219 L94 219" class="thin s1"/>
<text x="58" y="238" class="lbl" text-anchor="middle">A</text>
<text x="218" y="238" class="lbl" text-anchor="middle">B</text>
<text x="178" y="34" class="lbl" text-anchor="middle">C</text>
<text x="82" y="34" class="lbl" text-anchor="middle">D</text>
<text x="138" y="250" class="lbl" text-anchor="middle">x</text>
<text x="130" y="29" class="lbl" text-anchor="middle">x − 8</text>
<text x="104" y="140" class="num tA s1" text-anchor="start">24 সেমি</text>
</svg>
:::

মনে করি, বড় সমান্তরাল বাহুটি $x$ সেমি। তাহলে ছোটটি $(x-8)$ সেমি।

ট্রাপিজিয়ামের ক্ষেত্রফল $=\dfrac12\times$ সমান্তরাল বাহুদ্বয়ের যোগফল $\times$ লম্ব দূরত্ব।

প্রশ্নানুসারে,
$$\begin{aligned}
\frac12\{x+(x-8)\}\times 24 &= 312 \\
12(2x-8) &= 312 \\
2x-8 &= \frac{312}{12}=26 \\
2x &= 34 \\
x &= 17
\end{aligned}$$
$\therefore$ অপর বাহু $=17-8=9$ সেমি

**যাচাই:** $\dfrac12(17+9)\times24=13\times24=312$ ✓

**উত্তর:** বাহু দুইটির দৈর্ঘ্য $17$ সেমি ও $9$ সেমি
:::

::: q ১২
একটি ট্রাপিজিয়ামের সমান্তরাল বাহুদ্বয়ের দৈর্ঘ্য যথাক্রমে $31$ সেমি ও $11$ সেমি এবং অপর বাহু দুইটির দৈর্ঘ্য যথাক্রমে $10$ সেমি ও $12$ সেমি। এর ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
উচ্চতা দেওয়া নেই। তাই একটি তির্যক বাহুর সমান্তরাল রেখা টেনে এমন একটি ত্রিভুজ বানাই যার তিন বাহুই জানা, আর সেই ত্রিভুজ থেকে উচ্চতা বের করি।

::: fig চিত্র: ট্রাপিজিয়াম $ABCD$; $CE\parallel DA$, $CF\perp AB$ (মাপ সেমিতে, $EB=20$)
<svg viewBox="0 0 420 150" width="400" class="anim">
<polygon points="24,112 396,112 262.8,57.3 130.8,57.3" class=""/>
<polygon points="156,112 396,112 262.8,57.3" class="fillB s2"/>
<line x1="262.8" y1="57.3" x2="156" y2="112" pathLength="1" class="draw aux s1"/>
<line x1="262.8" y1="57.3" x2="262.8" y2="112" class="hl dash s3"/>
<path d="M271.8 112 L271.8 103 L262.8 103" class="thin s3"/>
<text x="12" y="120" class="lbl" text-anchor="middle">A</text>
<text x="408" y="120" class="lbl" text-anchor="middle">B</text>
<text x="268.8" y="49.3" class="lbl" text-anchor="middle">C</text>
<text x="124.8" y="49.3" class="lbl" text-anchor="middle">D</text>
<text x="156" y="130" class="lbl s1" text-anchor="middle">E</text>
<text x="262.8" y="130" class="lbl s3" text-anchor="middle">F</text>
<text x="67.4" y="80.6" class="num" text-anchor="middle">10</text>
<text x="196.8" y="49.3" class="num" text-anchor="middle">11</text>
<text x="341.4" y="80.6" class="num" text-anchor="middle">12</text>
<text x="197.4" y="82.6" class="num tA s1" text-anchor="middle">10</text>
<text x="90" y="130" class="num s1" text-anchor="middle">11</text>
<text x="329.4" y="130" class="num tB s2" text-anchor="middle">20 (= EB)</text>
<text x="268.8" y="98" class="lbl tB s3" text-anchor="start">h</text>
</svg>
:::

মনে করি, $ABCD$ ট্রাপিজিয়ামে $AB\parallel DC$, $AB=31$, $DC=11$, $AD=10$, $BC=12$ সেমি। $C$ থেকে $DA$ এর সমান্তরাল $CE$ আঁকি যা $AB$-কে $E$ বিন্দুতে ছেদ করে, এবং $CF\perp AB$ আঁকি।

$AECD$ একটি সামান্তরিক। তাই $AE=DC=11$ সেমি এবং $CE=AD=10$ সেমি

$\therefore EB=AB-AE=31-11=20$ সেমি

**ধাপ ১ ($\triangle CEB$ এর ক্ষেত্রফল):** বাহু তিনটি $20$, $10$, $12$ সেমি
$$\text{অর্ধপরিসীমা } s=\frac{20+10+12}{2}=21$$
$$\begin{aligned}
\triangle CEB &= \sqrt{s(s-a)(s-b)(s-c)} \\
&= \sqrt{21(21-20)(21-10)(21-12)} \\
&= \sqrt{21\times1\times11\times9} \\
&= \sqrt{2079} \approx 45.596 \text{ বর্গ সেমি}
\end{aligned}$$

**ধাপ ২ (উচ্চতা):** $CF=h$ হলে $\dfrac12\times EB\times h=45.596$
$$\therefore h=\frac{2\times45.596}{20}\approx4.5596 \text{ সেমি}$$
এটিই ট্রাপিজিয়ামের উচ্চতা।

**ধাপ ৩ (ট্রাপিজিয়ামের ক্ষেত্রফল):**
$$\begin{aligned}
\frac12(AB+DC)\times h &= \frac12(31+11)\times4.5596 \\
&= 21\times4.5596 \\
&\approx 95.75 \text{ বর্গ সেমি}
\end{aligned}$$

**উত্তর:** $95.75$ বর্গ সেমি (প্রায়)
:::

::: q ১৩
একটি সুষম অষ্টভুজের কেন্দ্র থেকে কৌণিক বিন্দুর দূরত্ব $1.5$ মিটার হলে, এর ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
কেন্দ্র $O$-এর সাথে আটটি শীর্ষ যোগ করলে অষ্টভুজটি $8$টি সর্বসম সমদ্বিবাহু ত্রিভুজে ভাগ হয়।

::: fig চিত্র: সুষম অষ্টভুজ, $OA=OB=1.5$ মিটার
<svg viewBox="0 0 300 290" width="250" class="anim">
<polygon points="256.2,189 194,251.2 106,251.2 43.8,189 43.8,101 106,38.8 194,38.8 256.2,101" class="fillA"/>
<polygon points="150,145 194,251.2 106,251.2" class="fillB s2"/>
<line x1="150" y1="145" x2="256.2" y2="189" pathLength="1" class="draw thin aux s1"/>
<line x1="150" y1="145" x2="194" y2="251.2" pathLength="1" class="draw aux s1"/>
<line x1="150" y1="145" x2="106" y2="251.2" pathLength="1" class="draw aux s1"/>
<line x1="150" y1="145" x2="43.8" y2="189" pathLength="1" class="draw thin aux s1"/>
<line x1="150" y1="145" x2="43.8" y2="101" pathLength="1" class="draw thin aux s1"/>
<line x1="150" y1="145" x2="106" y2="38.8" pathLength="1" class="draw thin aux s1"/>
<line x1="150" y1="145" x2="194" y2="38.8" pathLength="1" class="draw thin aux s1"/>
<line x1="150" y1="145" x2="256.2" y2="101" pathLength="1" class="draw thin aux s1"/>
<path d="M 159.2 167.2 A 24 24 0 0 1 140.8 167.2" class="arc s3"/>
<text x="150" y="187" class="num s3" text-anchor="middle">45°</text>
<text x="152" y="133" class="lbl" text-anchor="middle">O</text>
<text x="100" y="268.2" class="lbl" text-anchor="middle">A</text>
<text x="200" y="268.2" class="lbl" text-anchor="middle">B</text>
<text x="183" y="213.1" class="num tA s1" text-anchor="start">1.5</text>
</svg>
:::

একটি ত্রিভুজ $\triangle AOB$ নিই। এখানে $OA=OB=1.5$ মিটার এবং
$$\angle AOB=\frac{360^\circ}{8}=45^\circ$$

দুই বাহু ও তাদের অন্তর্ভুক্ত কোণ জানা, তাই
$$\begin{aligned}
\triangle AOB &= \frac12\cdot OA\cdot OB\cdot\sin45^\circ \\
&= \frac12\times1.5\times1.5\times\frac{1}{\sqrt2} \\
&= \frac{1.125}{\sqrt2} \text{ বর্গমিটার}
\end{aligned}$$

$$\begin{aligned}
\therefore \text{অষ্টভুজের ক্ষেত্রফল} &= 8\times\frac{1.125}{\sqrt2} = \frac{9}{\sqrt2} \\
&\approx 6.364 \text{ বর্গমিটার}
\end{aligned}$$

**উত্তর:** $6.364$ বর্গমিটার (প্রায়)

(পাঠ্যবইয়ের উত্তরমালায় $6.363$ দেওয়া আছে। প্রকৃত মান $6.36396\ldots$; সেখানে পরের অঙ্কগুলো কেটে দেওয়া হয়েছে, আসন্ন মান নেওয়া হয়নি।)
:::

::: q ১৪
একটি আয়তাকার জমির দৈর্ঘ্য $150$ মিটার এবং ক্ষেত্রফল $15000$ বর্গমিটার। এর বাইরে চারদিকে $3$ মিটার চওড়া রাস্তা আছে। জমিটির মধ্যে এর দৈর্ঘ্যের সমান ভূমিবিশিষ্ট একটি সমদ্বিবাহু ত্রিভুজাকৃতির জমিতে সবজি চাষ করা হলো। ত্রিভুজাকৃতি জমির ক্ষেত্রফল আয়তাকার জমিটির ক্ষেত্রফলের অর্ধেক।

(ক) একটি সুষম ষড়ভুজের বাহুর দৈর্ঘ্য $5$ সেমি হলে, এর ক্ষেত্রফল নির্ণয় করো।

(খ) রাস্তাটির ক্ষেত্রফল নির্ণয় করো।

(গ) সবজি চাষের জমিটির পরিসীমা নির্ণয় করো।
:::
::: sol
**(ক)** (এই অংশটি উদ্দীপকের উপর নির্ভর করে না।)

::: fig চিত্র: সুষম ষড়ভুজ $6$টি সমবাহু ত্রিভুজে বিভক্ত
<svg viewBox="0 0 260 220" width="210" class="anim">
<polygon points="220,105 175,182.9 85,182.9 40,105 85,27.1 175,27.1" class="fillA"/>
<polygon points="130,105 175,182.9 85,182.9" class="fillB s2"/>
<line x1="130" y1="105" x2="220" y2="105" pathLength="1" class="draw thin aux s1"/>
<line x1="130" y1="105" x2="175" y2="182.9" pathLength="1" class="draw thin aux s1"/>
<line x1="130" y1="105" x2="85" y2="182.9" pathLength="1" class="draw thin aux s1"/>
<line x1="130" y1="105" x2="40" y2="105" pathLength="1" class="draw thin aux s1"/>
<line x1="130" y1="105" x2="85" y2="27.1" pathLength="1" class="draw thin aux s1"/>
<line x1="130" y1="105" x2="175" y2="27.1" pathLength="1" class="draw thin aux s1"/>
<text x="130" y="201.9" class="num" text-anchor="middle">5 সেমি</text>
<text x="134" y="95" class="lbl" text-anchor="middle">O</text>
<path d="M 140 122.3 A 20 20 0 0 1 120 122.3" class="arc s3"/>
<text x="130" y="142" class="num s3" text-anchor="middle">60°</text>
</svg>
:::

$n$ বাহুবিশিষ্ট সুষম বহুভুজের বাহু $a$ হলে ক্ষেত্রফল $=\dfrac{na^2}{4}\cot\dfrac{180^\circ}{n}$। এখানে $n=6$, $a=5$ সেমি
$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac{6\times5^2}{4}\cot\frac{180^\circ}{6} \\
&= \frac{150}{4}\cot30^\circ \\
&= 37.5\times\sqrt3 \\
&\approx 64.95 \text{ বর্গ সেমি}
\end{aligned}$$

**উত্তর (ক):** $64.95$ বর্গ সেমি (প্রায়)

**(খ)** জমির প্রস্থ $=\dfrac{\text{ক্ষেত্রফল}}{\text{দৈর্ঘ্য}}=\dfrac{15000}{150}=100$ মিটার

রাস্তা বাইরে দুই পাশেই আছে, তাই দৈর্ঘ্য ও প্রস্থ দুটোই $2\times3=6$ মিটার করে বাড়ে।

রাস্তাসহ দৈর্ঘ্য $=150+6=156$ মিটার

রাস্তাসহ প্রস্থ $=100+6=106$ মিটার

::: fig চিত্র: জমি, বাইরের রাস্তা ও সবজির জমি $ABC$ (বোঝার সুবিধায় রাস্তা চওড়া করে আঁকা)
<svg viewBox="0 0 420 310" width="360" class="anim">
<rect x="46" y="26" width="328" height="228" class="fillB s1"/>
<rect x="60" y="40" width="300" height="200" class="fillW"/>
<polygon points="60,240 360,240 210,40" class="fillC s2"/>
<line x1="210" y1="40" x2="210" y2="240" class="aux dash s3"/>
<path d="M221 240 L221 229 L210 229" class="thin s3"/>
<text x="238" y="58" class="lbl s2" text-anchor="middle">A</text>
<text x="71" y="206" class="lbl s2" text-anchor="middle">B</text>
<text x="349" y="206" class="lbl s2" text-anchor="middle">C</text>
<text x="198" y="233" class="lbl s3" text-anchor="middle">D</text>
<text x="218" y="150" class="num tA s3" text-anchor="start">100 মি.</text>
<text x="138" y="233" class="num s3" text-anchor="middle">75 মি.</text>
<text x="285" y="233" class="num s3" text-anchor="middle">75 মি.</text>
<text x="108" y="128" class="num s4" text-anchor="middle">125 মি.</text>
<text x="312" y="128" class="num s4" text-anchor="middle">125 মি.</text>
<text x="210" y="272" class="num" text-anchor="middle">150 মি.</text>
<text x="210" y="21" class="bn small tB s1" text-anchor="middle">রাস্তা (3 মি. চওড়া)</text>
</svg>
:::

$$\begin{aligned}
\text{রাস্তার ক্ষেত্রফল} &= 156\times106-15000 \\
&= 16536-15000 \\
&= 1536 \text{ বর্গমিটার}
\end{aligned}$$

**উত্তর (খ):** $1536$ বর্গমিটার

**(গ)** ত্রিভুজের ক্ষেত্রফল $=\dfrac{15000}{2}=7500$ বর্গমিটার এবং ভূমি $BC=150$ মিটার।

উচ্চতা $AD=h$ মিটার হলে,
$$\begin{aligned}
\frac12\times150\times h &= 7500 \\
75h &= 7500 \\
h &= 100
\end{aligned}$$

সমদ্বিবাহু ত্রিভুজের শীর্ষ থেকে ভূমির উপর লম্ব ভূমিকে সমদ্বিখণ্ডিত করে, তাই $BD=\dfrac{150}{2}=75$ মিটার।

সমকোণী $\triangle ABD$ থেকে,
$$\begin{aligned}
AB &= \sqrt{AD^2+BD^2} = \sqrt{100^2+75^2} \\
&= \sqrt{10000+5625} = \sqrt{15625} = 125
\end{aligned}$$
$\therefore AB=AC=125$ মিটার

পরিসীমা $=125+125+150=400$ মিটার

**উত্তর (গ):** $400$ মিটার
:::
