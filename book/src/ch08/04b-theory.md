### উপপাদ্য ২০: কেন্দ্রস্থ কোণ বৃত্তস্থ কোণের দ্বিগুণ

::: concept আগে সংখ্যা দিয়ে দেখি
ধরো, $\triangle AOB$-এ $OA=OB$ (ব্যাসার্ধ) এবং $\angle OAB=30^\circ$। তাহলে $\angle OBA=30^\circ$। $AO$-কে $D$ পর্যন্ত বাড়ালে বহিঃস্থ $\angle BOD=30^\circ+30^\circ=60^\circ$, অর্থাৎ $\angle OAB$ এর ঠিক দ্বিগুণ। পুরো উপপাদ্যটি এই একটি পর্যবেক্ষণের ওপর দাঁড়িয়ে আছে।
:::

::: formula উপপাদ্য ২০
বৃত্তের একই চাপের ওপর দণ্ডায়মান কেন্দ্রস্থ কোণ বৃত্তস্থ কোণের দ্বিগুণ।
$$\angle BOC = 2\angle BAC \qquad\text{বা}\qquad \angle BAC=\frac12\angle BOC$$
**অন্যভাবে:** একই চাপের ওপর দণ্ডায়মান বৃত্তস্থ কোণ কেন্দ্রস্থ কোণের অর্ধেক।
:::

::: fig চিত্র: উপপাদ্য ২০ — কেন্দ্র $O$ রয়েছে $\angle BAC$ এর ভেতরে
<svg viewBox="0 0 320 260" width="290" class="anim">
<circle cx="160" cy="130" r="95" pathLength="1" class="draw s1"/>
<circle cx="160" cy="130" r="2.8" class="dot s1"/>
<line x1="143.5" y1="36.4" x2="82.2" y2="184.5" pathLength="1" class="draw s2"/>
<line x1="143.5" y1="36.4" x2="232.8" y2="191.1" pathLength="1" class="draw s2"/>
<line x1="160" y1="130" x2="82.2" y2="184.5" pathLength="1" class="draw s3 hl"/>
<line x1="160" y1="130" x2="232.8" y2="191.1" pathLength="1" class="draw s3 hl"/>
<line x1="143.5" y1="36.4" x2="176.5" y2="223.6" class="s4 dash aux"/>
<text x="140.9" y="26.7" class="lbl s2" text-anchor="middle">A</text>
<text x="69.9" y="198.1" class="lbl s2" text-anchor="middle">B</text>
<text x="244.3" y="205.7" class="lbl s2" text-anchor="middle">C</text>
<text x="179.1" y="243.3" class="lbl s4" text-anchor="middle">D</text>
<path d="M 132 64.2 A 30 30 0 0 0 148.7 66" pathLength="1" class="draw s5 arc"/>
<path d="M 101.8 170.7 A 24 24 0 0 0 91.4 162.3" pathLength="1" class="draw s5 arc"/>
<path d="M 145.3 140.3 A 18 18 0 0 0 163.1 147.7" pathLength="1" class="draw s5 arc"/>
<path d="M 150.4 75.8 A 40 40 0 0 0 163.5 71.1" pathLength="1" class="draw s6 thin sA"/>
<path d="M 218.8 166.8 A 28 28 0 0 0 211.3 173.1" pathLength="1" class="draw s6 thin sA"/>
<path d="M 164.3 154.6 A 25 25 0 0 0 179.2 146.1" pathLength="1" class="draw s6 thin sA"/>
<text x="173" y="128" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তে একই উপচাপ $BC$ এর ওপর $\angle BAC$ বৃত্তস্থ এবং $\angle BOC$ কেন্দ্রস্থ কোণ। প্রমাণ করতে হবে যে, $\angle BOC=2\angle BAC$।

**অঙ্কন:** ধরি, $AB$ বা $AC$ কোনোটিই কেন্দ্রগামী নয় এবং কেন্দ্র $O$ রয়েছে $\angle BAC$ এর ভেতরে (বাকি দুটি ক্ষেত্র প্রমাণের পরে আছে)। $A$ থেকে কেন্দ্র $O$ দিয়ে $AD$ রেখাংশ আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle AOB$-এ বহিঃস্থ $\angle BOD=\angle BAO+\angle ABO$ | বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণ দুটির সমষ্টির সমান |
| ২. $OA=OB$, তাই $\angle BAO=\angle ABO$ | একই বৃত্তের ব্যাসার্ধ; সমান বাহুর বিপরীত কোণ সমান |
| ৩. $\therefore \angle BOD=2\angle BAO$ | ধাপ ১ ও ২ |
| ৪. একইভাবে $\triangle AOC$ থেকে $\angle COD=2\angle CAO$ | $OA=OC$ এবং $\angle COD$ বহিঃস্থ কোণ |
| ৫. $\angle BOD+\angle COD=2(\angle BAO+\angle CAO)$ | ধাপ ৩ ও ৪ যোগ করে |
| ৬. $\therefore \angle BOC=2\angle BAC$ | $O$ কোণটির ভেতরে, তাই অংশ দুটি যোগ হয় **(প্রমাণিত)** |

#### কেন্দ্রের অবস্থান অনুযায়ী তিনটি ক্ষেত্র

::: cards কেন্দ্র $O$ কোথায়?
- **কোণের বাহুর ওপর**
  $AC$ কেন্দ্রগামী। একটি ত্রিভুজেই প্রমাণ শেষ; নিচের কাজে করা হলো।
- **কোণের ভেতরে**
  দুই অংশ **যোগ** করতে হয়; ওপরের প্রমাণ।
- **কোণের বাইরে**
  দুই অংশ **বিয়োগ** করতে হয়; কাজের পরে দেখানো হলো।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৫৯)
$O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তের $AC$ রেখা কেন্দ্রগামী হলে উপপাদ্য ২০ প্রমাণ করো।

::: sol
::: fig চিত্র: $AC$ কেন্দ্রগামী, অর্থাৎ $AC$ একটি ব্যাস
<svg viewBox="0 0 320 260" width="290" class="anim">
<circle cx="160" cy="130" r="95" pathLength="1" class="draw s1"/>
<circle cx="160" cy="130" r="2.8" class="dot s1"/>
<line x1="98.9" y1="57.2" x2="82.2" y2="184.5" pathLength="1" class="draw s2"/>
<line x1="98.9" y1="57.2" x2="221.1" y2="202.8" pathLength="1" class="draw s2"/>
<line x1="160" y1="130" x2="82.2" y2="184.5" pathLength="1" class="draw s3 hl"/>
<text x="89.3" y="50.7" class="lbl s2" text-anchor="middle">A</text>
<text x="69.9" y="198.1" class="lbl s2" text-anchor="middle">B</text>
<text x="230.7" y="219.3" class="lbl s2" text-anchor="middle">C</text>
<path d="M 95.8 81 A 24 24 0 0 0 114.4 75.6" pathLength="1" class="draw s4 arc"/>
<path d="M 101.8 170.7 A 24 24 0 0 0 85.3 160.7" pathLength="1" class="draw s4 arc"/>
<path d="M 145.3 140.3 A 18 18 0 0 0 171.6 143.8" pathLength="1" class="draw s5 arc"/>
<text x="171" y="126" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $BC$ চাপের ওপর $\angle BAC$ বৃত্তস্থ ও $\angle BOC$ কেন্দ্রস্থ কোণ এবং $AC$ কেন্দ্র $O$ দিয়ে যায়। প্রমাণ করতে হবে যে, $\angle BOC=2\angle BAC$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle AOB$-এ $OA=OB$ | একই বৃত্তের ব্যাসার্ধ |
| ২. $\therefore \angle OAB=\angle OBA$ | সমান বাহুর বিপরীত কোণ সমান |
| ৩. $\angle BOC=\angle OAB+\angle OBA$ | $AO$ বাহু $C$ পর্যন্ত বর্ধিত, তাই $\angle BOC$ বহিঃস্থ কোণ |
| ৪. $\therefore \angle BOC=2\angle OAB$ | ধাপ ২ ও ৩ |
| ৫. $\therefore \angle BOC=2\angle BAC$ | $O$ বিন্দু $AC$ এর ওপর, তাই $\angle OAB=\angle BAC$ **(প্রমাণিত)** |
:::
:::

**কেন্দ্র কোণের বাইরে হলে:** পাঠ্যবইয়ের প্রমাণে এই ক্ষেত্রটি আলাদা করে নেই, তবে ধারণা একই।

::: fig চিত্র: কেন্দ্র $O$ রয়েছে $\angle BAC$ এর বাইরে
<svg viewBox="0 0 320 260" width="290" class="anim">
<circle cx="160" cy="130" r="95" pathLength="1" class="draw s1"/>
<circle cx="160" cy="130" r="2.8" class="dot s1"/>
<line x1="87.2" y1="68.9" x2="82.2" y2="184.5" pathLength="1" class="draw s2"/>
<line x1="87.2" y1="68.9" x2="192.5" y2="219.3" pathLength="1" class="draw s2"/>
<line x1="160" y1="130" x2="82.2" y2="184.5" pathLength="1" class="draw s3 hl"/>
<line x1="160" y1="130" x2="192.5" y2="219.3" pathLength="1" class="draw s3 hl"/>
<line x1="87.2" y1="68.9" x2="232.8" y2="191.1" class="s4 dash aux"/>
<text x="75.7" y="64.3" class="lbl s2" text-anchor="middle">A</text>
<text x="69.9" y="198.1" class="lbl s2" text-anchor="middle">B</text>
<text x="197.6" y="238.4" class="lbl s2" text-anchor="middle">C</text>
<text x="244.3" y="205.7" class="lbl s4" text-anchor="middle">D</text>
<path d="M 146.9 139.2 A 16 16 0 0 0 172.3 140.3" pathLength="1" class="draw s5 arc"/>
<path d="M 86.2 92.9 A 24 24 0 0 0 105.6 84.4" pathLength="1" class="draw s5 arc"/>
<path d="M 168.9 154.4 A 26 26 0 0 0 179.9 146.7" pathLength="1" class="draw s6 thin sA"/>
<path d="M 113.6 106.6 A 46 46 0 0 0 122.5 98.5" pathLength="1" class="draw s6 thin sA"/>
<text x="171" y="126" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

$A$ থেকে ব্যাস $AD$ আঁকি। ওপরের কাজ অনুযায়ী $\angle BOD=2\angle BAD$ এবং $\angle COD=2\angle CAD$। প্রথমটি থেকে দ্বিতীয়টি বিয়োগ করে পাই
$$\begin{aligned}
\angle BOD-\angle COD &= 2(\angle BAD-\angle CAD)\\
\therefore\ \angle BOC &= 2\angle BAC
\end{aligned}$$

::: tip অধিচাপেও সূত্রটি খাটে
$A$ যদি উপচাপ $BC$ এর ওপর থাকে, তবে $\angle BAC$ দাঁড়ায় অধিচাপের ওপর। তখনও ব্যাস $AD$ টেনে ধাপ ১–৫ হুবহু চলে, কেবল $\angle BOD+\angle COD$ যোগ করে পাওয়া যায় **প্রবৃদ্ধ** $\angle BOC$। তাই তখন $\angle BAC=\dfrac12\times$ প্রবৃদ্ধ $\angle BOC$।
:::

::: warn একই চাপ কি না দেখে নাও
সূত্রটি খাটাতে হলে দুটি কোণকেই **একই চাপের ওপর** দাঁড়াতে হবে। চাপ না মিলিয়ে সরাসরি অর্ধেক বা দ্বিগুণ করা সবচেয়ে প্রচলিত ভুল। আরেকটি ভুল হলো উল্টো করে ফেলা: বড়টি কেন্দ্রস্থ কোণ, ছোটটি বৃত্তস্থ কোণ।
:::

::: steps কোণ বের করার কৌশল
1. **চাপ চেনো:** জানা ও অজানা কোণ কোন চাপের ওপর দাঁড়িয়ে আছে দেখো।
2. **শীর্ষ দেখো:** শীর্ষ কেন্দ্রে হলে কেন্দ্রস্থ, বৃত্তের ওপর হলে বৃত্তস্থ।
3. **সম্পর্ক বসাও:** কেন্দ্রস্থ $=2\times$ বৃত্তস্থ।
4. **ব্যাসার্ধ কাজে লাগাও:** দুটি ব্যাসার্ধ থাকলে সমদ্বিবাহু ত্রিভুজ পাবে, তাতে ভূমির কোণ দুটি সমান।
:::

::: example উদাহরণ (অতিরিক্ত) — সরাসরি প্রয়োগ
$O$ কেন্দ্রবিশিষ্ট বৃত্তে একই উপচাপ $BC$ এর ওপর কেন্দ্রস্থ $\angle BOC$ ও বৃত্তস্থ $\angle BAC$ দণ্ডায়মান।

(ক) $\angle BOC=110^\circ$ হলে $\angle BAC$ কত? (খ) $\angle BAC=35^\circ$ হলে $\angle BOC$ কত? (গ) $\angle BOC=(5x+10)^\circ$ ও $\angle BAC=(3x-5)^\circ$ হলে $x$ কত?

::: sol
**(ক)** $\angle BAC=\dfrac12\angle BOC=\dfrac12\times110^\circ=55^\circ$

**(খ)** $\angle BOC=2\angle BAC=2\times35^\circ=70^\circ$

**(গ)** $\angle BOC=2\angle BAC$ থেকে
$$\begin{aligned}
5x+10 &= 2(3x-5)\\
5x+10 &= 6x-10\\
10+10 &= 6x-5x\\
\therefore\ x &= 20
\end{aligned}$$
যাচাই: $\angle BOC=110^\circ$, $\angle BAC=55^\circ$; প্রথমটি দ্বিতীয়টির দ্বিগুণ।

**উত্তর:** (ক) $55^\circ$ (খ) $70^\circ$ (গ) $x=20$
:::
:::

::: example উদাহরণ (অতিরিক্ত) — ব্যাসার্ধ থেকে বৃত্তস্থ কোণ
$O$ কেন্দ্রবিশিষ্ট বৃত্তে $\triangle ABC$ অন্তর্লিখিত। $O$ বিন্দু ত্রিভুজের ভেতরে এবং $\angle OBC=25^\circ$ হলে $\angle BAC$ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle OBC=25^\circ$
<svg viewBox="0 0 320 260" width="260">
<circle cx="160" cy="130" r="95"/>
<line x1="176.5" y1="36.4" x2="73.9" y2="170.1"/>
<line x1="176.5" y1="36.4" x2="246.1" y2="170.1"/>
<line x1="73.9" y1="170.1" x2="246.1" y2="170.1"/>
<line x1="160" y1="130" x2="73.9" y2="170.1" class="aux"/>
<line x1="160" y1="130" x2="246.1" y2="170.1" class="aux"/>
<circle cx="160" cy="130" r="2.8" class="dot"/>
<text x="160" y="118" class="lbl" text-anchor="middle">O</text>
<path d="M 107.9 170.1 A 34 34 0 0 0 104.7 155.8" class="arc"/>
<text x="124.7" y="163.9" class="num" text-anchor="middle">25°</text>
<path d="M 164.3 52.3 A 20 20 0 0 0 185.7 54.2" class="arc"/>
<text x="173.6" y="74.3" class="num" text-anchor="middle">?</text>
<text x="179.1" y="26.7" class="lbl" text-anchor="middle">A</text>
<text x="60.3" y="181.5" class="lbl" text-anchor="middle">B</text>
<text x="259.7" y="181.5" class="lbl" text-anchor="middle">C</text>
</svg>
:::

$OB=OC$ (একই বৃত্তের ব্যাসার্ধ), তাই $\angle OCB=\angle OBC=25^\circ$।

$\triangle OBC$-এর তিন কোণের সমষ্টি $180^\circ$ বলে
$$\angle BOC=180^\circ-25^\circ-25^\circ=130^\circ$$
$BC$ উপচাপের ওপর $\angle BOC$ কেন্দ্রস্থ ও $\angle BAC$ বৃত্তস্থ কোণ, তাই
$$\angle BAC=\frac12\times130^\circ=65^\circ$$
**উত্তর:** $65^\circ$
:::
:::

::: example উদাহরণ (অতিরিক্ত) — উপচাপ ও অধিচাপ দুই দিকের কোণ
$O$ কেন্দ্রবিশিষ্ট বৃত্তে $\angle AOB=100^\circ$। $P$ অধিচাপের ওপর এবং $Q$ উপচাপের ওপর একটি বিন্দু। $\angle APB$ ও $\angle AQB$ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle APB$ উপচাপের ওপর, $\angle AQB$ অধিচাপের ওপর দণ্ডায়মান
<svg viewBox="0 0 320 260" width="290" class="anim">
<circle cx="160" cy="130" r="95" pathLength="1" class="draw s1"/>
<circle cx="160" cy="130" r="2.8" class="dot s1"/>
<line x1="160" y1="130" x2="87.2" y2="191.1" pathLength="1" class="draw s2 aux"/>
<line x1="160" y1="130" x2="232.8" y2="191.1" pathLength="1" class="draw s2 aux"/>
<line x1="143.5" y1="36.4" x2="87.2" y2="191.1" pathLength="1" class="draw s3"/>
<line x1="143.5" y1="36.4" x2="232.8" y2="191.1" pathLength="1" class="draw s3"/>
<line x1="146.8" y1="224.1" x2="87.2" y2="191.1" pathLength="1" class="draw s4 hl"/>
<line x1="146.8" y1="224.1" x2="232.8" y2="191.1" pathLength="1" class="draw s4 hl"/>
<path d="M 147.7 140.3 A 16 16 0 0 0 172.3 140.3" pathLength="1" class="draw s2 arc"/>
<text x="160" y="167" class="num s2" text-anchor="middle">100°</text>
<path d="M 178.4 145.4 A 24 24 0 1 0 141.6 145.4" pathLength="1" class="draw s4 thin sB"/>
<text x="160" y="100" class="num tB s4" text-anchor="middle">260°</text>
<path d="M 137.3 53.4 A 18 18 0 0 0 152.5 52" pathLength="1" class="draw s3 arc"/>
<text x="75.7" y="205.7" class="lbl s1" text-anchor="middle">A</text>
<text x="244.3" y="205.7" class="lbl s1" text-anchor="middle">B</text>
<text x="140.9" y="26.7" class="lbl s3" text-anchor="middle">P</text>
<text x="144.7" y="243.9" class="lbl s4" text-anchor="middle">Q</text>
<text x="125" y="129" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

$\angle APB$ দাঁড়িয়ে আছে উপচাপ $AQB$ এর ওপর, যার কেন্দ্রস্থ কোণ $100^\circ$। তাই
$$\angle APB=\frac12\times100^\circ=50^\circ$$
$\angle AQB$ দাঁড়িয়ে আছে অধিচাপ $APB$ এর ওপর, যার কেন্দ্রে প্রবৃদ্ধ কোণ $360^\circ-100^\circ=260^\circ$। তাই
$$\angle AQB=\frac12\times260^\circ=130^\circ$$
**উত্তর:** $\angle APB=50^\circ$, $\angle AQB=130^\circ$
:::
:::
