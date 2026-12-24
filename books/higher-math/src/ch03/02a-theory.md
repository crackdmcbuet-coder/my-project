## ৩.২ পিথাগোরাসের উপপাদ্যের বিস্তৃতি ও অ্যাপোলোনিয়াসের উপপাদ্য

পিথাগোরাসের উপপাদ্য কাজ করে শুধু সমকোণী ত্রিভুজে। কোণটি $90^\circ$ থেকে একটু কম বা বেশি হলে কী হবে? এই অংশের **কতিপয় গুরুত্বপূর্ণ উপপাদ্য** সেই প্রশ্নেরই উত্তর। হাতিয়ার মাত্র দুটি: পিথাগোরাসের উপপাদ্য আর আগের অংশে শেখা লম্ব অভিক্ষেপ।

::: tree পুরো অংশটি এক ছবিতে: কোনটি থেকে কোনটি আসে
- **উপপাদ্য ১ (পিথাগোরাস)** — সমকোণী ত্রিভুজ
  - **উপপাদ্য ৩** — স্থূলকোণের বিপরীত বাহু: $+\,2\cdot BC\cdot CD$
  - **উপপাদ্য ৪** — সূক্ষ্মকোণের বিপরীত বাহু: $-\,2\cdot BC\cdot CD$
  - **উপপাদ্য ৫ (অ্যাপোলোনিয়াস)** — উপপাদ্য ৩ ও ৪ যোগ করে; এখান থেকেই মধ্যমার সূত্র
:::

::: concept কোণ বদলালে বিপরীত বাহু কতটা বদলায়?
$3$ সেমি ও $4$ সেমি লম্বা দুটি কাঠি $C$ বিন্দুতে কব্জা দিয়ে জোড়া আছে। কাঠি দুটির অন্য প্রান্ত $A$ ও $B$। কব্জার কোণ $90^\circ$ হলে $AB^2=3^2+4^2=25$। কোণ ছোট করলে $A$ ও $B$ কাছে আসে, তাই $AB^2$ কমে যায়। কোণ বড় করলে তারা দূরে সরে, তাই $AB^2$ বাড়ে।

ঠিক কতটা বাড়ে বা কমে, সেটি বলে দেয় $AC$ কাঠির *লম্ব অভিক্ষেপ* $CD$। পরিমাণটি সব সময় $2\cdot BC\cdot CD$।
:::

::: fig চিত্র: একই দুই বাহু ($AC=3$, $BC=4$), কোণ $C$ তিন রকম
<svg viewBox="0 0 560 200" width="540" class="anim">
<polygon points="90,57.6 30,120 126,120" class="fillC s1"/>
<line x1="90" y1="57.6" x2="90" y2="120" class="dash aux s1"/>
<path d="M90 113 L83 113 L83 120" class="thin s1"/>
<text x="88" y="136" class="lbl s1" text-anchor="middle">D</text>
<path d="M 112 120 A 14 14 0 0 1 119 107.9" class="arc s1"/>
<text x="90" y="49.6" class="lbl s1" text-anchor="middle">A</text>
<text x="22" y="134" class="lbl s1" text-anchor="middle">B</text>
<text x="130" y="136" class="lbl s1" text-anchor="middle">C</text>
<text x="85" y="166" class="bn s1" text-anchor="middle">সূক্ষ্মকোণ 60°</text>
<text x="85" y="188" class="num b s1" text-anchor="middle">AB² = 13</text>
<polygon points="296,48 200,120 296,120" class="fillA s2"/>
<path d="M287 120 L287 111 L296 111" class="thin s2"/>
<text x="296" y="40" class="lbl s2" text-anchor="middle">A</text>
<text x="192" y="134" class="lbl s2" text-anchor="middle">B</text>
<text x="300" y="136" class="lbl s2" text-anchor="middle">C</text>
<text x="255" y="166" class="bn s2" text-anchor="middle">সমকোণ 90°</text>
<text x="255" y="188" class="num b s2" text-anchor="middle">AB² = 25</text>
<polygon points="502,57.6 370,120 466,120" class="fillB s3"/>
<line x1="502" y1="57.6" x2="502" y2="120" class="dash aux s3"/>
<path d="M502 113 L495 113 L495 120" class="thin s3"/>
<line x1="466" y1="120" x2="502" y2="120" class="dash s3"/>
<text x="506" y="136" class="lbl s3" text-anchor="middle">D</text>
<path d="M 452 120 A 14 14 0 0 1 473 107.9" class="arc s3"/>
<text x="502" y="49.6" class="lbl s3" text-anchor="middle">A</text>
<text x="362" y="134" class="lbl s3" text-anchor="middle">B</text>
<text x="470" y="136" class="lbl s3" text-anchor="middle">C</text>
<text x="425" y="166" class="bn s3" text-anchor="middle">স্থূলকোণ 120°</text>
<text x="425" y="188" class="num b s3" text-anchor="middle">AB² = 37</text>
</svg>
:::

ছবির মান মিলিয়ে দেখো। $60^\circ$ ও $120^\circ$ দুই ক্ষেত্রেই $CD=\dfrac32$, তাই $2\cdot BC\cdot CD=2\cdot4\cdot\dfrac32=12$। আর $25-12=13$, $25+12=37$।

### উপপাদ্য ৩: স্থূলকোণের বিপরীত বাহু

::: formula উপপাদ্য ৩
**কথায়:** স্থূলকোণী ত্রিভুজে স্থূলকোণের বিপরীত বাহুর বর্গ = অপর দুই বাহুর বর্গের সমষ্টি **+** ঐ দুই বাহুর যেকোনো একটি ও তার উপর অপরটির লম্ব অভিক্ষেপের গুণফলের দ্বিগুণ।

**প্রতীকে:** $\angle BCA$ স্থূলকোণ এবং $BC$ এর বর্ধিতাংশের উপর $AC$ এর লম্ব অভিক্ষেপ $CD$ হলে
$$AB^2=AC^2+BC^2+2\cdot BC\cdot CD$$
:::

এখানে "বাহুর বর্গ" মানে ঐ বাহুর উপর আঁকা বর্গক্ষেত্রের ক্ষেত্রফল। তেমনি $BC\cdot CD$ মানে $BC$ ও $CD$ বাহুবিশিষ্ট আয়তক্ষেত্রের ক্ষেত্রফল।

::: fig চিত্র: $\angle BCA$ স্থূলকোণ, তাই লম্বের পাদবিন্দু $D$ পড়ে $BC$ এর বর্ধিতাংশে
<svg viewBox="0 0 300 230" width="245" class="anim">
<polygon points="240,30 40,200 170,200" class="fillA"/>
<line x1="240" y1="30" x2="40" y2="200" pathLength="1" class="draw s1 hl"/>
<path d="M 150 200 A 20 20 0 0 1 177.6 181.5" class="arc s2"/>
<line x1="170" y1="200" x2="240" y2="200" class="dash aux s3"/>
<line x1="240" y1="30" x2="240" y2="200" pathLength="1" class="draw s4 aux"/>
<path d="M240 189 L229 189 L229 200" class="thin s4"/>
<text x="254" y="32" class="lbl" text-anchor="middle">A</text>
<text x="28" y="214" class="lbl" text-anchor="middle">B</text>
<text x="170" y="218" class="lbl" text-anchor="middle">C</text>
<text x="250" y="218" class="lbl s4" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle BCA$ স্থূলকোণ। $AB$ স্থূলকোণের বিপরীত বাহু; সন্নিহিত বাহু দুটি $BC$ ও $AC$। $BC$ এর বর্ধিতাংশের উপর $AC$ এর লম্ব অভিক্ষেপ $CD$, অর্থাৎ $AD\perp BD$। প্রমাণ করতে হবে, $AB^2=AC^2+BC^2+2\cdot BC\cdot CD$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ সমকোণী, $\angle ADB=90^\circ$ | $CD$ লম্ব অভিক্ষেপ, তাই $AD\perp BD$ |
| ২. $AB^2=AD^2+BD^2$ | $\triangle ABD$-এ পিথাগোরাসের উপপাদ্য |
| ৩. $BD=BC+CD$ | $C$ বিন্দুটি $B$ ও $D$ এর মাঝে |
| ৪. $AB^2=AD^2+(BC+CD)^2$ | ধাপ ৩ এর মান ধাপ ২-এ বসিয়ে |
| ৫. $AB^2=(AD^2+CD^2)+BC^2+2\cdot BC\cdot CD$ | $(x+y)^2=x^2+y^2+2xy$ |
| ৬. $AC^2=AD^2+CD^2$ | $\triangle ACD$ সমকোণী, $\angle ADC=90^\circ$ |
| ৭. $\therefore AB^2=AC^2+BC^2+2\cdot BC\cdot CD$ | ধাপ ৬ এর মান ধাপ ৫-এ বসিয়ে **(প্রমাণিত)** |

::: concept $2\cdot BC\cdot CD$ আসে কোথা থেকে?
প্রমাণের মূল কাজটি $BD=BC+CD$ এর বর্গ। $BD$ এর উপর বর্গক্ষেত্র আঁকলে তাতে থাকে $BC^2$, $CD^2$ এবং **দুটি** সমান আয়তক্ষেত্র, প্রতিটির ক্ষেত্রফল $BC\cdot CD$। এই দুটি আয়তক্ষেত্রই বাড়তি অংশ।

::: fig চিত্র: $BD$ এর উপর বর্গক্ষেত্রের চারটি টুকরো
<svg viewBox="0 0 300 240" width="280" class="anim">
<rect x="60" y="30" width="120" height="120" class="fillA s1"/>
<rect x="180" y="150" width="50" height="50" class="fillC s2"/>
<rect x="180" y="30" width="50" height="120" class="fillB s3"/>
<rect x="60" y="150" width="120" height="50" class="fillB s3"/>
<text x="120" y="94" class="num s1" text-anchor="middle">BC²</text>
<text x="205" y="179" class="num s2" text-anchor="middle">CD²</text>
<text x="120" y="179" class="num s3" text-anchor="middle">BC·CD</text>
<text x="205" y="94" class="num s3" text-anchor="middle" transform="rotate(-90 205 90)">BC·CD</text>
<text x="60" y="220" class="lbl" text-anchor="middle">B</text>
<text x="180" y="220" class="lbl" text-anchor="middle">C</text>
<text x="230" y="220" class="lbl" text-anchor="middle">D</text>
</svg>
:::
:::

::: warn
- $CD$ হলো $AC$ এর অভিক্ষেপ, $BD$ নয়। গুণফলে $BD$ বসালে উত্তর ভুল হবে।
- অভিক্ষেপ নিতে হয় সেই বাহুর রেখায়, যে বাহু গুণফলে আছে। $BC$ এর সাথে $AC$ এর অভিক্ষেপ; $AC$ নিলে তার সাথে $AC$ এর রেখায় $BC$ এর অভিক্ষেপ।
:::

::: example উদাহরণ (নিজস্ব): বাহু ও অভিক্ষেপ থেকে বিপরীত বাহু
$\triangle ABC$-এ $\angle ACB$ স্থূলকোণ, $AC=13$ সেমি, $BC=4$ সেমি এবং $BC$ এর বর্ধিতাংশের উপর $AC$ এর লম্ব অভিক্ষেপ $CD=5$ সেমি। $AB$ নির্ণয় করো।

::: sol
$\angle ACB$ স্থূলকোণ, তাই উপপাদ্য ৩ থেকে
$$\begin{aligned}
AB^2 &= AC^2+BC^2+2\cdot BC\cdot CD \\
&= 13^2+4^2+2\cdot 4\cdot 5 \\
&= 169+16+40 \\
&= 225 \\
\therefore AB &= 15
\end{aligned}$$
**যাচাই:** $AD^2=13^2-5^2=144$ এবং $BD=4+5=9$; সুতরাং $AB^2=144+81=225$।

**উত্তর:** $AB=15$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): কোণ দেওয়া আছে, অভিক্ষেপ নিজে বের করতে হবে
$\triangle ABC$-এ $\angle ACB=135^\circ$, $AC=3\sqrt2$ সেমি ও $BC=1$ সেমি। $AB$ এর দৈর্ঘ্য কত?

::: sol
$A$ থেকে $BC$ এর বর্ধিতাংশের উপর $AD$ লম্ব আঁকি।

$\angle ACD=180^\circ-135^\circ=45^\circ$ এবং $\angle ADC=90^\circ$, তাই $\angle CAD=45^\circ$। অতএব $AD=CD$।

$\triangle ACD$-এ পিথাগোরাসের উপপাদ্য থেকে
$$\begin{aligned}
AD^2+CD^2 &= AC^2 \\
2\,CD^2 &= (3\sqrt2)^2=18 \\
CD^2 &= 9 \\
CD &= 3
\end{aligned}$$
এখন উপপাদ্য ৩ থেকে
$$\begin{aligned}
AB^2 &= AC^2+BC^2+2\cdot BC\cdot CD \\
&= 18+1+2\cdot1\cdot3 \\
&= 25
\end{aligned}$$
**উত্তর:** $AB=5$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): তিন বাহু থেকে অভিক্ষেপ, উচ্চতা ও ক্ষেত্রফল
$\triangle ABC$-এ $AB=17$ সেমি, $AC=10$ সেমি, $BC=9$ সেমি এবং $\angle ACB$ স্থূলকোণ। $BC$ এর বর্ধিতাংশের উপর $AC$ এর লম্ব অভিক্ষেপ, $A$ থেকে উচ্চতা এবং ত্রিভুজটির ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: বাহু $17$, $10$, $9$; $CD$ ও $AD$ অজানা
<svg viewBox="0 0 290 180" width="290" class="anim">
<polygon points="235,46 40,150 157,150" class="fillA"/>
<line x1="157" y1="150" x2="235" y2="150" class="dash aux s1"/>
<line x1="235" y1="46" x2="235" y2="150" pathLength="1" class="draw s2 aux"/>
<path d="M235 140 L225 140 L225 150" class="thin s2"/>
<text x="243" y="40" class="lbl" text-anchor="middle">A</text>
<text x="30" y="164" class="lbl" text-anchor="middle">B</text>
<text x="157" y="168" class="lbl" text-anchor="middle">C</text>
<text x="245" y="166" class="lbl s2" text-anchor="middle">D</text>
<text x="127.5" y="92" class="num" text-anchor="middle">17</text>
<text x="183" y="98" class="num" text-anchor="middle">10</text>
<text x="98.5" y="168" class="num" text-anchor="middle">9</text>
<text x="196" y="168" class="lbl tA s1" text-anchor="middle">x</text>
<text x="255" y="102" class="lbl tA s2" text-anchor="middle">AD</text>
</svg>
:::

ধরি, $CD=x$ সেমি। উপপাদ্য ৩ থেকে
$$\begin{aligned}
17^2 &= 10^2+9^2+2\cdot9\cdot x \\
289 &= 181+18x \\
18x &= 108 \\
x &= 6
\end{aligned}$$
$\triangle ACD$-এ $\angle ADC=90^\circ$, তাই $AD=\sqrt{AC^2-CD^2}=\sqrt{100-36}=\sqrt{64}=8$।

ক্ষেত্রফল $=\dfrac12\cdot BC\cdot AD=\dfrac12\cdot9\cdot8=36$।

**উত্তর:** অভিক্ষেপ $6$ সেমি, উচ্চতা $8$ সেমি, ক্ষেত্রফল $36$ বর্গ সেমি
:::
:::

### উপপাদ্য ৪: সূক্ষ্মকোণের বিপরীত বাহু

::: formula উপপাদ্য ৪
**কথায়:** যেকোনো ত্রিভুজে সূক্ষ্মকোণের বিপরীত বাহুর বর্গ = অপর দুই বাহুর বর্গের সমষ্টি **−** ঐ দুই বাহুর যেকোনো একটি ও তার উপর অপরটির লম্ব অভিক্ষেপের গুণফলের দ্বিগুণ।

**প্রতীকে:** $\angle ACB$ সূক্ষ্মকোণ এবং $BC$ (বা বর্ধিত $CB$) এর উপর $AC$ এর লম্ব অভিক্ষেপ $CD$ হলে
$$AB^2=AC^2+BC^2-2\cdot BC\cdot CD$$
:::

"যেকোনো ত্রিভুজ" কথাটি খেয়াল করো। প্রতিটি ত্রিভুজে অন্তত দুটি সূক্ষ্মকোণ থাকে, তাই স্থূলকোণী ত্রিভুজের সূক্ষ্মকোণেও এই উপপাদ্য খাটে। তখনই লম্বের পাদবিন্দু বাহুর বাইরে পড়তে পারে। এ কারণে চিত্র দুটি।

::: fig চিত্র: বামে $D$ পড়েছে $BC$ বাহুর উপর; ডানে $D$ পড়েছে $CB$ এর বর্ধিতাংশের উপর
<svg viewBox="0 0 480 240" width="470" class="anim">
<polygon points="165,40 220,190 25,190" class="fillA"/>
<path d="M 49 190 A 24 24 0 0 0 41.4 172.5" class="arc s1"/>
<line x1="165" y1="40" x2="165" y2="190" pathLength="1" class="draw s3 aux"/>
<path d="M165 180 L155 180 L155 190" class="thin s3"/>
<text x="165" y="31" class="lbl" text-anchor="middle">A</text>
<text x="21" y="208" class="lbl" text-anchor="middle">C</text>
<text x="222" y="208" class="lbl" text-anchor="middle">B</text>
<text x="167" y="208" class="lbl s3" text-anchor="middle">D</text>
<polygon points="445,40 390,190 300,190" class="fillA"/>
<path d="M 324 190 A 24 24 0 0 0 316.7 172.7" class="arc s1"/>
<line x1="390" y1="190" x2="445" y2="190" class="dash aux s2"/>
<line x1="445" y1="40" x2="445" y2="190" pathLength="1" class="draw s3 aux"/>
<path d="M445 180 L435 180 L435 190" class="thin s3"/>
<text x="445" y="31" class="lbl" text-anchor="middle">A</text>
<text x="296" y="208" class="lbl" text-anchor="middle">C</text>
<text x="392" y="208" class="lbl" text-anchor="middle">B</text>
<text x="447" y="208" class="lbl s3" text-anchor="middle">D</text>
<text x="122" y="228" class="num s4" text-anchor="middle">BD = BC − CD</text>
<text x="372" y="228" class="num s4" text-anchor="middle">BD = CD − BC</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle ACB$ সূক্ষ্মকোণ এবং তার বিপরীত বাহু $AB$। অপর দুই বাহু $AC$ ও $BC$। $BC$ এর উপর (বাম চিত্র) অথবা $CB$ এর বর্ধিতাংশের উপর (ডান চিত্র) $AD$ লম্ব। উভয় ক্ষেত্রে $BC$ এর উপর $AC$ এর লম্ব অভিক্ষেপ $CD$। প্রমাণ করতে হবে, $AB^2=AC^2+BC^2-2\cdot BC\cdot CD$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB^2=AD^2+BD^2$ | $\triangle ADB$-এ $\angle ADB=90^\circ$; পিথাগোরাসের উপপাদ্য |
| ২. বাম চিত্রে $BD=BC-CD$ | $D$ বিন্দুটি $C$ ও $B$ এর মাঝে |
| ৩. ডান চিত্রে $BD=CD-BC$ | $B$ বিন্দুটি $C$ ও $D$ এর মাঝে |
| ৪. উভয় চিত্রে $BD^2=BC^2+CD^2-2\cdot BC\cdot CD$ | $(x-y)^2=(y-x)^2=x^2+y^2-2xy$ |
| ৫. $AB^2=(AD^2+CD^2)+BC^2-2\cdot BC\cdot CD$ | ধাপ ৪ এর মান ধাপ ১-এ বসিয়ে |
| ৬. $AC^2=AD^2+CD^2$ | $\triangle ADC$-এ $\angle ADC=90^\circ$; পিথাগোরাসের উপপাদ্য |
| ৭. $\therefore AB^2=AC^2+BC^2-2\cdot BC\cdot CD$ | ধাপ ৫ ও ৬ থেকে **(প্রমাণিত)** |

::: tip দুই ক্ষেত্র, এক উত্তর
$BD$ কোন দিক থেকে মাপলে তা বর্গ করার পর আর আলাদা থাকে না। তাই $D$ ভিতরে না বাইরে, সেটি সূত্রে কোনো প্রভাব ফেলে না। আর $D$ যদি ঠিক $B$ বিন্দুতে পড়ে, তবে $CD=BC$; সূত্র দেয় $AB^2=AC^2-BC^2$, যা $\angle B=90^\circ$ হলে পিথাগোরাসেরই কথা।
:::

**অন্য দিক থেকে লম্ব টানলে:** উপরে $A$ থেকে $BC$ এর উপর লম্ব টানা হয়েছে। $B$ থেকে $AC$ এর উপর $BE$ লম্ব টেনেও একইভাবে প্রমাণ করা যায়। তখন $AC$ এর উপর $BC$ এর লম্ব অভিক্ষেপ $CE$।

::: fig চিত্র: $B$ থেকে $AC$ এর উপর লম্ব $BE$; অভিক্ষেপ এবার $CE$
<svg viewBox="0 0 310 230" width="280" class="anim">
<polygon points="190,40 270,200 40,200" class="fillA"/>
<path d="M 64 200 A 24 24 0 0 0 56.4 182.5" class="arc s1"/>
<line x1="270" y1="200" x2="147.6" y2="85.2" pathLength="1" class="draw s2 aux"/>
<path d="M154.9 92.1 L148 99.4 L140.7 92.5" class="thin s2"/>
<text x="194" y="31" class="lbl" text-anchor="middle">A</text>
<text x="32" y="218" class="lbl" text-anchor="middle">C</text>
<text x="278" y="218" class="lbl" text-anchor="middle">B</text>
<text x="135.6" y="81.2" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

$$\begin{aligned}
AB^2 &= BE^2+AE^2 \\
&= BE^2+(AC-CE)^2 \\
&= (BE^2+CE^2)+AC^2-2\cdot AC\cdot CE \\
&= BC^2+AC^2-2\cdot AC\cdot CE \qquad [\because BC^2=BE^2+CE^2]
\end{aligned}$$
$\angle A$ স্থূলকোণ হলে $E$ পড়ে $CA$ এর বর্ধিতাংশে। তখন $AE=CE-AC$; বর্গ করলে মান একই থাকে, তাই ফলও একই।

::: example উদাহরণ (নিজস্ব): পাদবিন্দু বাহুর ভিতরে
$\triangle ABC$-এ $\angle ACB$ সূক্ষ্মকোণ, $AC=13$ সেমি, $BC=14$ সেমি এবং $BC$ এর উপর $AC$ এর লম্ব অভিক্ষেপ $CD=5$ সেমি। $AB$ কত?

::: sol
$$\begin{aligned}
AB^2 &= AC^2+BC^2-2\cdot BC\cdot CD \\
&= 169+196-2\cdot14\cdot5 \\
&= 365-140 \\
&= 225
\end{aligned}$$
**উত্তর:** $AB=15$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): পাদবিন্দু বর্ধিতাংশে
$\triangle ABC$-এ $\angle ACB$ সূক্ষ্মকোণ, $AC=15$ সেমি, $BC=4$ সেমি এবং $CB$ এর বর্ধিতাংশের উপর $AC$ এর লম্ব অভিক্ষেপ $CD=9$ সেমি। $AB$ কত?

::: sol
$CD>BC$, অর্থাৎ $D$ বাহুর বাইরে। তবু $\angle ACB$ সূক্ষ্মকোণ বলে উপপাদ্য ৪-ই খাটে।
$$\begin{aligned}
AB^2 &= AC^2+BC^2-2\cdot BC\cdot CD \\
&= 225+16-2\cdot4\cdot9 \\
&= 241-72 \\
&= 169
\end{aligned}$$
**যাচাই:** $AD^2=15^2-9^2=144$, $BD=9-4=5$; সুতরাং $AB^2=144+25=169$।

**উত্তর:** $AB=13$ সেমি
:::
:::

::: warn
যোগ হবে না বিয়োগ হবে, তা ঠিক করে $\angle ACB$ — অর্থাৎ যে বাহুর বর্গ চাও **তার বিপরীত কোণ**। "পাদবিন্দু বাইরে পড়েছে, তাই যোগ" — এই ধারণা ভুল। উপরের উদাহরণে পাদবিন্দু বাইরে, তবু বিয়োগ।
:::

::: example উদাহরণ (নিজস্ব): তিন বাহু থেকে উচ্চতা ও ক্ষেত্রফল
$\triangle ABC$-এ $AB=10$ সেমি, $BC=21$ সেমি, $AC=17$ সেমি। $BC$ এর উপর $AC$ এর লম্ব অভিক্ষেপ $CD$, উচ্চতা $AD$ এবং ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: বাহু $10$, $17$, $21$; $CD=x$
<svg viewBox="0 0 310 175" width="310" class="anim">
<polygon points="102,44 30,140 282,140" class="fillA"/>
<line x1="102" y1="44" x2="102" y2="140" pathLength="1" class="draw s1 aux"/>
<path d="M102 130 L112 130 L112 140" class="thin s1"/>
<text x="102" y="35" class="lbl" text-anchor="middle">A</text>
<text x="20" y="154" class="lbl" text-anchor="middle">B</text>
<text x="292" y="154" class="lbl" text-anchor="middle">C</text>
<text x="102" y="158" class="lbl s1" text-anchor="middle">D</text>
<text x="52" y="92" class="num" text-anchor="middle">10</text>
<text x="200" y="84" class="num" text-anchor="middle">17</text>
<text x="192" y="158" class="lbl tA s1" text-anchor="middle">x</text>
</svg>
:::

$AB^2=100$, আর $AC^2+BC^2=289+441=730$। যেহেতু $AB$ ত্রিভুজের ক্ষুদ্রতম বাহু, তাই বিপরীত $\angle ACB$ ক্ষুদ্রতম কোণ, অর্থাৎ সূক্ষ্মকোণ। ধরি $CD=x$ সেমি। উপপাদ্য ৪ থেকে
$$\begin{aligned}
100 &= 730-2\cdot21\cdot x \\
42x &= 630 \\
x &= 15
\end{aligned}$$
$AD=\sqrt{AC^2-CD^2}=\sqrt{289-225}=\sqrt{64}=8$

ক্ষেত্রফল $=\dfrac12\cdot BC\cdot AD=\dfrac12\cdot21\cdot8=84$

**যাচাই:** $BD=21-15=6$ এবং $6^2+8^2=100=AB^2$।

**উত্তর:** $CD=15$ সেমি, $AD=8$ সেমি, ক্ষেত্রফল $84$ বর্গ সেমি
:::
:::

<div style="break-inside:avoid">

::: steps উপপাদ্য ৩ ও ৪ দিয়ে অঙ্ক করার ধাপ
1. **বাহু চেনো:** কোন বাহুর বর্গ নিয়ে কাজ, তার বিপরীত কোণটি খোঁজো।
2. **কোণ দেখো:** কোণটি স্থূল হলে $+$, সূক্ষ্ম হলে $-$।
3. **লম্ব টানো:** অপর দুই বাহুর একটির (দরকারে বর্ধিত করে) উপর অন্যটির অভিক্ষেপ নাও।
4. **মান বসাও:** চারটি রাশির তিনটি জানা থাকলে চতুর্থটি বের হয়।
:::

</div>

### মন্তব্য ও গৃহীত সিদ্ধান্ত

**মন্তব্য ১ (সমকোণের ক্ষেত্র):** $\angle ACB=90^\circ$ হলে $AC\perp BC$। তখন $A$ থেকে $BC$ এর উপর লম্বের পাদবিন্দু $C$ নিজেই, অর্থাৎ $D$ ও $C$ একই বিন্দু এবং $CD=0$। সুতরাং $BC\cdot CD=0$, আর দুই সূত্রই হয়ে যায় $AB^2=AC^2+BC^2$।

**মন্তব্য ২ (অনুসিদ্ধান্ত):** উপপাদ্য ৩ ও ৪ এর প্রমাণে বীজগণিতের বর্গের সূত্র ছাড়া শুধু পিথাগোরাসের উপপাদ্যই লেগেছে। তাই এ দুটিকে উপপাদ্য ১ এর **অনুসিদ্ধান্ত** বলা যায়।

$2\cdot BC\cdot CD$ ধনাত্মক রাশি। যোগ হলে $AB^2$ সমষ্টির চেয়ে বড় হয়, বিয়োগ হলে ছোট। এ থেকেই নিচের তিন সিদ্ধান্ত।

::: cards গৃহীত সিদ্ধান্ত: $\triangle ABC$-এ $\angle ACB$ তিন রকম
- **(ক) স্থূলকোণ**
  $AB^2>AC^2+BC^2$ — উপপাদ্য ৩
- **(খ) সমকোণ**
  $AB^2=AC^2+BC^2$ — উপপাদ্য ১
- **(গ) সূক্ষ্মকোণ**
  $AB^2<AC^2+BC^2$ — উপপাদ্য ৪
:::

::: compare তিন উপপাদ্য পাশাপাশি
| বৈশিষ্ট্য | উপপাদ্য ৩ | উপপাদ্য ১ | উপপাদ্য ৪ |
|---|---|---|---|
| $\angle ACB$ | স্থূল | সমকোণ | সূক্ষ্ম |
| পাদবিন্দু $D$ | $BC$ এর বর্ধিতাংশে, $C$ এর ওপাশে | $C$ বিন্দুতেই | $C$ থেকে $B$ এর দিকে |
| অভিক্ষেপ $CD$ | ধনাত্মক | $0$ | ধনাত্মক |
| $AC^2+BC^2$ এর সাথে | $2\cdot BC\cdot CD$ যোগ | কিছুই না | $2\cdot BC\cdot CD$ বিয়োগ |
:::

::: tip উল্টো দিকেও কাজে লাগে
কোণটি স্থূল, সম বা সূক্ষ্ম — এই তিনটির ঠিক একটিই হতে পারে, আর প্রতিটির ফল আলাদা। তাই তিন বাহু জানা থাকলে **বৃহত্তম বাহুর বর্গ** ও অপর দুই বাহুর বর্গের সমষ্টি তুলনা করেই বলা যায় ত্রিভুজটি কোন ধরনের। বৃহত্তম কোণ থাকে বৃহত্তম বাহুর বিপরীতে, তাই শুধু ঐ একটি কোণ দেখাই যথেষ্ট।
:::

::: example উদাহরণ (নিজস্ব): বাহু দেখে ত্রিভুজের ধরন
নিচের বাহুগুলো দিয়ে গঠিত ত্রিভুজ কোন ধরনের? (ক) $4,\ 5,\ 7$  (খ) $5,\ 6,\ 7$  (গ) $8,\ 15,\ 17$

::: sol
| বাহু | বৃহত্তম বাহুর বর্গ | অপর দুইয়ের বর্গের সমষ্টি | তুলনা | ধরন |
|---|---|---|---|---|
| (ক) $4,5,7$ | $49$ | $16+25=41$ | $49>41$ | স্থূলকোণী |
| (খ) $5,6,7$ | $49$ | $25+36=61$ | $49<61$ | সূক্ষ্মকোণী |
| (গ) $8,15,17$ | $289$ | $64+225=289$ | সমান | সমকোণী |

**উত্তর:** (ক) স্থূলকোণী, (খ) সূক্ষ্মকোণী, (গ) সমকোণী
:::
:::

::: example উদাহরণ (নিজস্ব): বাহুর সীমা
$\triangle ABC$-এ $BC=5$ সেমি, $AC=12$ সেমি এবং $\angle ACB$ স্থূলকোণ। $AB=x$ সেমি হলে $x$ এর সীমা নির্ণয় করো।

::: sol
$\angle ACB$ স্থূলকোণ, তাই সিদ্ধান্ত (ক) থেকে $x^2>12^2+5^2=169$, অর্থাৎ $x>13$।

আবার ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়, তাই $x<12+5=17$।

**উত্তর:** $13<x<17$
:::
:::
