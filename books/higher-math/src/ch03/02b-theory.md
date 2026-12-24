### উপপাদ্য ৫: অ্যাপোলোনিয়াসের উপপাদ্য

প্রাচীন গ্রিক গণিতবিদ অ্যাপোলোনিয়াস (জন্ম খ্রিষ্টপূর্ব $240$ – মৃত্যু খ্রিষ্টপূর্ব $190$) এই উপপাদ্যটি বর্ণনা করেন, তাই এটি তাঁর নামে পরিচিত। এটি উপপাদ্য ৩ ও ৪ এর উপর দাঁড়িয়ে আছে।

::: concept যোগ আর বিয়োগ কাটাকাটি
মধ্যমা $AD$ ভূমি $BC$ কে সমান দুই ভাগ করে। $D$ বিন্দুতে $\angle ADB$ ও $\angle ADC$ মিলে $180^\circ$। একটি স্থূল হলে অন্যটি সূক্ষ্ম। তাই $AB^2$-এ একটি বাড়তি অংশ *যোগ* হয়, আর $AC^2$-এ ঠিক ততটাই *বিয়োগ* হয়। দুটি যোগ করলে বাড়তি অংশ কেটে যায়; থাকে শুধু মধ্যমা আর অর্ধেক ভূমি।
:::

::: formula উপপাদ্য ৫ (অ্যাপোলোনিয়াসের উপপাদ্য)
**কথায়:** ত্রিভুজের যেকোনো দুই বাহুর বর্গের সমষ্টি = তৃতীয় বাহুর অর্ধেকের বর্গ ও ঐ বাহুর সমদ্বিখণ্ডক মধ্যমার বর্গের সমষ্টির দ্বিগুণ।

**প্রতীকে:** $\triangle ABC$ এর মধ্যমা $AD$ হলে ($BD=CD$)
$$AB^2+AC^2=2\left(AD^2+BD^2\right)$$
:::

::: fig চিত্র: $AD$ মধ্যমা, $AE$ লম্ব; বামে $E$ পড়েছে $BC$ এর উপর, ডানে $BC$ এর বর্ধিতাংশের উপর
<svg viewBox="0 0 480 220" width="470" class="anim">
<polygon points="195,40 20,190 220,190" class="fillA"/>
<line x1="70" y1="185" x2="70" y2="195" class="thin"/>
<line x1="170" y1="185" x2="170" y2="195" class="thin"/>
<line x1="195" y1="40" x2="120" y2="190" pathLength="1" class="draw s1 hl"/>
<line x1="195" y1="40" x2="195" y2="190" pathLength="1" class="draw s2 aux"/>
<path d="M195 180 L185 180 L185 190" class="thin s2"/>
<path d="M 105 190 A 15 15 0 0 1 126.7 176.6" class="arc s3"/>
<text x="195" y="31" class="lbl" text-anchor="middle">A</text>
<text x="16" y="208" class="lbl" text-anchor="middle">B</text>
<text x="222" y="208" class="lbl" text-anchor="middle">C</text>
<text x="120" y="208" class="lbl s1" text-anchor="middle">D</text>
<text x="197" y="208" class="lbl s2" text-anchor="middle">E</text>
<polygon points="455,40 290,190 410,190" class="fillA"/>
<line x1="320" y1="185" x2="320" y2="195" class="thin"/>
<line x1="380" y1="185" x2="380" y2="195" class="thin"/>
<line x1="455" y1="40" x2="350" y2="190" pathLength="1" class="draw s1 hl"/>
<line x1="410" y1="190" x2="455" y2="190" class="dash aux s2"/>
<line x1="455" y1="40" x2="455" y2="190" pathLength="1" class="draw s2 aux"/>
<path d="M455 180 L445 180 L445 190" class="thin s2"/>
<path d="M 335 190 A 15 15 0 0 1 358.6 177.7" class="arc s3"/>
<text x="455" y="31" class="lbl" text-anchor="middle">A</text>
<text x="286" y="208" class="lbl" text-anchor="middle">B</text>
<text x="412" y="208" class="lbl" text-anchor="middle">C</text>
<text x="350" y="208" class="lbl s1" text-anchor="middle">D</text>
<text x="457" y="208" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এর মধ্যমা $AD$, অর্থাৎ $D$ বিন্দু $BC$ কে সমদ্বিখণ্ডিত করে এবং $BD=CD$। প্রমাণ করতে হবে, $AB^2+AC^2=2(AD^2+BD^2)$।

**অঙ্কন:** $A$ থেকে $BC$ এর উপর (বাম চিত্র) অথবা $BC$ এর বর্ধিতাংশের উপর (ডান চিত্র) $AE$ লম্ব আঁকি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ADB$ স্থূলকোণ; বর্ধিত $BD$ এর<br>উপর $AD$ এর লম্ব অভিক্ষেপ $DE$ | $AE\perp BE$, $E$ আছে $D$ এর ডানে |
| ২. $AB^2=AD^2+BD^2+2\cdot BD\cdot DE$ | $\triangle ABD$-এ উপপাদ্য ৩ |
| ৩. $\angle ADC$ সূক্ষ্মকোণ; $DC$ (বা বর্ধিত $DC$) এর<br>উপর $AD$ এর লম্ব অভিক্ষেপ $DE$ | $\angle ADC=180^\circ-\angle ADB$ |
| ৪. $AC^2=AD^2+CD^2-2\cdot CD\cdot DE$ | $\triangle ACD$-এ উপপাদ্য ৪ |
| ৫. $AB^2+AC^2=2AD^2+BD^2+CD^2$<br>$+\,2\cdot BD\cdot DE-2\cdot CD\cdot DE$ | ধাপ ২ ও ৪ যোগ করে |
| ৬. $AB^2+AC^2=2AD^2+2BD^2$ | $BD=CD$; শেষ দুই পদ কেটে যায় |
| ৭. $\therefore AB^2+AC^2=2(AD^2+BD^2)$ | **(প্রমাণিত)** |

::: tip $AB=AC$ হলে
তখন মধ্যমা $AD$ নিজেই লম্ব, অর্থাৎ $E$ ও $D$ একই বিন্দু ও $DE=0$। পিথাগোরাস থেকে সরাসরি $AB^2=AC^2=AD^2+BD^2$; যোগ করলে একই সূত্র। আর $E$ যদি $D$ এর বাঁ দিকে পড়ে, তবে $B$ ও $C$ এর ভূমিকা অদলবদল করলেই একই প্রমাণ চলে।
:::

::: warn
- ডানপক্ষে $BD^2$ আছে, $BC^2$ নয়। $BC=8$ হলে বসাতে হবে $BD=4$।
- $AD$ **মধ্যমা** হতে হবে। মধ্যমার বদলে উচ্চতা বা কোণের সমদ্বিখণ্ডক বসালে সূত্রটি সাধারণত খাটে না।
- বন্ধনীর বাইরের $2$ দিয়ে দুটি পদই গুণ হবে।
:::

::: example উদাহরণ (নিজস্ব): তিন বাহু থেকে মধ্যমা
$\triangle ABC$-এ $AB=9$ সেমি, $AC=7$ সেমি, $BC=8$ সেমি। মধ্যমা $AD$ এর দৈর্ঘ্য নির্ণয় করো।

::: sol
::: fig চিত্র: $BD=CD=4$; মধ্যমা $AD$ অজানা
<svg viewBox="0 0 280 215" width="250" class="anim">
<polygon points="191,15.6 35,190 243,190" class="fillA"/>
<line x1="191" y1="15.6" x2="139" y2="190" pathLength="1" class="draw s1 hl"/>
<line x1="87" y1="185" x2="87" y2="195" class="thin"/>
<line x1="191" y1="185" x2="191" y2="195" class="thin"/>
<text x="201" y="15.6" class="lbl" text-anchor="middle">A</text>
<text x="25" y="204" class="lbl" text-anchor="middle">B</text>
<text x="253" y="204" class="lbl" text-anchor="middle">C</text>
<text x="139" y="210" class="lbl s1" text-anchor="middle">D</text>
<text x="101" y="102.8" class="num" text-anchor="middle">9</text>
<text x="229" y="102.8" class="num" text-anchor="middle">7</text>
<text x="87" y="210" class="num" text-anchor="middle">4</text>
<text x="191" y="210" class="num" text-anchor="middle">4</text>
<text x="155" y="106.8" class="num tB s1" text-anchor="middle">?</text>
</svg>
:::

$AD$ মধ্যমা, তাই $BD=\dfrac12\cdot8=4$। অ্যাপোলোনিয়াসের উপপাদ্য থেকে
$$\begin{aligned}
AB^2+AC^2 &= 2(AD^2+BD^2) \\
81+49 &= 2(AD^2+16) \\
65 &= AD^2+16 \\
AD^2 &= 49
\end{aligned}$$
**উত্তর:** $AD=7$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): দুই বাহু ও মধ্যমা থেকে তৃতীয় বাহু
$\triangle ABC$-এ $AB=11$ সেমি, $AC=7$ সেমি এবং মধ্যমা $AD=6$ সেমি। $BC$ কত?

::: sol
$$\begin{aligned}
11^2+7^2 &= 2(6^2+BD^2) \\
170 &= 2(36+BD^2) \\
85 &= 36+BD^2 \\
BD^2 &= 49 \\
BD &= 7
\end{aligned}$$
$BC=2BD=14$। ($11+7=18>14$, তাই এমন ত্রিভুজ সম্ভব।)

**উত্তর:** $BC=14$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): সামান্তরিকের কর্ণ
প্রমাণ করো যে, সামান্তরিকের দুই কর্ণের বর্গের সমষ্টি তার চার বাহুর বর্গের সমষ্টির সমান।

::: sol
::: fig চিত্র: সামান্তরিক $ABCD$ এর কর্ণদ্বয় $O$ বিন্দুতে ছেদ করেছে
<svg viewBox="0 0 340 210" width="310" class="anim">
<polygon points="40,180 230,180 300,50 110,50" class="fillA"/>
<line x1="40" y1="180" x2="300" y2="50" pathLength="1" class="draw s1 hl"/>
<line x1="230" y1="180" x2="110" y2="50" pathLength="1" class="draw s2 aux"/>
<text x="30" y="194" class="lbl" text-anchor="middle">A</text>
<text x="238" y="196" class="lbl" text-anchor="middle">B</text>
<text x="310" y="46" class="lbl" text-anchor="middle">C</text>
<text x="104" y="42" class="lbl" text-anchor="middle">D</text>
<text x="172" y="101" class="lbl s2" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ সামান্তরিকের কর্ণ $AC$ ও $BD$ পরস্পর $O$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে, $AC^2+BD^2=AB^2+BC^2+CD^2+DA^2$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BO=OD=\dfrac12BD$ এবং $AO=OC=\dfrac12AC$ | সামান্তরিকের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে |
| ২. $\triangle ABD$ এর মধ্যমা $AO$ | $O$ বিন্দু $BD$ এর মধ্যবিন্দু |
| ৩. $AB^2+DA^2=2(AO^2+BO^2)$ | অ্যাপোলোনিয়াসের উপপাদ্য |
| ৪. $2(AB^2+DA^2)=4AO^2+4BO^2$ | উভয়পক্ষকে $2$ দিয়ে গুণ করে |
| ৫. $2(AB^2+DA^2)=AC^2+BD^2$ | $2AO=AC$, $2BO=BD$ |
| ৬. $\therefore AC^2+BD^2=AB^2+BC^2+CD^2+DA^2$ | $AB=CD$, $BC=DA$ **(প্রমাণিত)** |
:::
:::

### ত্রিভুজের বাহু ও মধ্যমার সম্পর্ক

একটি ত্রিভুজের তিনটি মধ্যমা। প্রতিটির জন্য একবার করে অ্যাপোলোনিয়াসের উপপাদ্য লিখলে শুধু বাহু থেকেই তিন মধ্যমার দৈর্ঘ্য পাওয়া যায়।

::: fig চিত্র: $BC=a$, $CA=b$, $AB=c$; মধ্যমা $AD=d$, $BE=e$, $CF=f$
<svg viewBox="0 0 360 265" width="330" class="anim">
<polygon points="110,30 60,220 310,220" class="fillA"/>
<line x1="110" y1="30" x2="185" y2="220" pathLength="1" class="draw s1 hl"/>
<line x1="60" y1="220" x2="210" y2="125" pathLength="1" class="draw s2 sA"/>
<line x1="310" y1="220" x2="85" y2="125" pathLength="1" class="draw s3 sC"/>
<text x="110" y="21" class="lbl" text-anchor="middle">A</text>
<text x="48" y="232" class="lbl" text-anchor="middle">B</text>
<text x="322" y="232" class="lbl" text-anchor="middle">C</text>
<text x="185" y="238" class="lbl s1" text-anchor="middle">D</text>
<text x="220" y="119" class="lbl s2" text-anchor="middle">E</text>
<text x="72" y="127" class="lbl s3" text-anchor="middle">F</text>
<text x="186.5" y="196.4" class="lbl tB s1" text-anchor="middle">d</text>
<text x="103" y="181.5" class="lbl tA s2" text-anchor="middle">e</text>
<text x="244.5" y="182.5" class="lbl tC s3" text-anchor="middle">f</text>
<text x="185" y="258" class="lbl b" text-anchor="middle">a</text>
<text x="234" y="101" class="lbl b" text-anchor="middle">b</text>
<text x="51" y="129" class="lbl b" text-anchor="middle">c</text>
</svg>
:::

ধরি, $\triangle ABC$-এ $BC=a$, $CA=b$, $AB=c$ এবং এই তিন বাহুর উপর মধ্যমা যথাক্রমে $AD=d$, $BE=e$, $CF=f$।

**$d$ নির্ণয়:** মধ্যমা $AD$ এর জন্য $BD=\dfrac12a$। উপপাদ্য ৫ থেকে
$$\begin{aligned}
AB^2+AC^2 &= 2(AD^2+BD^2) \\
c^2+b^2 &= 2\left\{d^2+\left(\tfrac12a\right)^2\right\} \\
b^2+c^2 &= 2d^2+\frac{a^2}{2} \\
2(b^2+c^2) &= 4d^2+a^2 \\
\therefore d^2 &= \frac{2(b^2+c^2)-a^2}{4}
\end{aligned}$$

<div style="break-after:avoid">

**$e$ ও $f$ নির্ণয়:** একই নিয়মে অপর দুই মধ্যমার জন্য লিখি।

</div>

| | মধ্যমা $BE=e$ | মধ্যমা $CF=f$ |
|---|---|---|
| অর্ধেক বাহু | $CE=\dfrac12b$ | $AF=\dfrac12c$ |
| উপপাদ্য ৫ | $BC^2+AB^2=2(BE^2+CE^2)$ | $CA^2+BC^2=2(CF^2+AF^2)$ |
| মান বসিয়ে | $a^2+c^2=2e^2+\dfrac{b^2}{2}$ | $b^2+a^2=2f^2+\dfrac{c^2}{2}$ |
| ফল | $e^2=\dfrac{2(c^2+a^2)-b^2}{4}$ | $f^2=\dfrac{2(a^2+b^2)-c^2}{4}$ |

::: formula মধ্যমার দৈর্ঘ্যের সূত্র
$$d^2=\frac{2(b^2+c^2)-a^2}{4}$$
$$e^2=\frac{2(c^2+a^2)-b^2}{4}$$
$$f^2=\frac{2(a^2+b^2)-c^2}{4}$$
এখানে $d$, $e$, $f$ যথাক্রমে $a$, $b$, $c$ বাহুর উপর অঙ্কিত মধ্যমা। তিন বাহু জানা থাকলে তিন মধ্যমাই জানা যায়।
:::

::: tip মনে রাখার উপায়
যে বাহুর উপর মধ্যমা, সেই বাহুর বর্গ **বিয়োগ** হয়; অপর দুই বাহুর বর্গের আগে থাকে $2$; সবকিছুর নিচে $4$। তাই বাহু যত বড়, তার উপর মধ্যমা তত ছোট।
:::

এবার তিনটি সূত্র যোগ করি:
$$\begin{aligned}
d^2+e^2+f^2 &= \frac{2(b^2+c^2)-a^2+2(c^2+a^2)-b^2+2(a^2+b^2)-c^2}{4} \\
&= \frac{4(a^2+b^2+c^2)-(a^2+b^2+c^2)}{4} \\
&= \frac34\,(a^2+b^2+c^2)
\end{aligned}$$
লবে $a^2$, $b^2$, $c^2$ প্রতিটি $2$ বার করে দুই জায়গায় আছে, অর্থাৎ মোট $4$ বার, আর একবার করে বিয়োগ হয়েছে। তাই থাকে $3$ বার।

::: formula তিন বাহু ও তিন মধ্যমা
$$3(a^2+b^2+c^2)=4(d^2+e^2+f^2)$$
**কথায়:** যেকোনো ত্রিভুজের তিন বাহুর বর্গের সমষ্টির তিনগুণ, তিন মধ্যমার বর্গের সমষ্টির চারগুণের সমান।
:::

### সমকোণী ত্রিভুজের বিশেষ ক্ষেত্র

::: fig চিত্র: $\angle ACB=90^\circ$; $BC=a$, $CA=b$, অতিভুজ $AB=c$
<svg viewBox="0 0 250 240" width="230" class="anim">
<polygon points="50,32 176,200 50,200" class="fillA"/>
<path d="M50 189 L61 189 L61 200" class="thin"/>
<line x1="50" y1="32" x2="113" y2="200" pathLength="1" class="draw s1 hl"/>
<line x1="176" y1="200" x2="50" y2="116" pathLength="1" class="draw s2 sA"/>
<line x1="50" y1="200" x2="113" y2="116" pathLength="1" class="draw s3 sC"/>
<text x="50" y="23" class="lbl" text-anchor="middle">A</text>
<text x="188" y="212" class="lbl" text-anchor="middle">B</text>
<text x="38" y="212" class="lbl" text-anchor="middle">C</text>
<text x="113" y="218" class="lbl s1" text-anchor="middle">D</text>
<text x="37" y="120" class="lbl s2" text-anchor="middle">E</text>
<text x="124" y="110" class="lbl s3" text-anchor="middle">F</text>
<text x="117" y="186" class="lbl tB s1" text-anchor="middle">d</text>
<text x="136.7" y="167.5" class="lbl tA s2" text-anchor="middle">e</text>
<text x="65" y="166" class="lbl tC s3" text-anchor="middle">f</text>
<text x="122" y="84" class="lbl b" text-anchor="middle">c</text>
<text x="113" y="236" class="lbl b" text-anchor="middle">a</text>
<text x="18" y="120" class="lbl b" text-anchor="middle">b</text>
</svg>
:::

$\angle ACB$ সমকোণ এবং $AB=c$ অতিভুজ হলে $a^2+b^2=c^2$। সুতরাং
$$\begin{aligned}
a^2+b^2+c^2 &= c^2+c^2=2c^2 \\
\frac43(d^2+e^2+f^2) &= 2c^2 \qquad \left[\because a^2+b^2+c^2=\tfrac43(d^2+e^2+f^2)\right] \\
4(d^2+e^2+f^2) &= 6c^2 \\
\therefore 2(d^2+e^2+f^2) &= 3c^2
\end{aligned}$$

::: formula সমকোণী ত্রিভুজে মধ্যমার সম্পর্ক
$\angle ACB=90^\circ$ ও অতিভুজ $AB=c$ হলে
$$2(d^2+e^2+f^2)=3c^2$$
**কথায়:** সমকোণী ত্রিভুজের তিন মধ্যমার বর্গের সমষ্টির দ্বিগুণ, অতিভুজের বর্গের তিনগুণের সমান।
:::

::: tip অতিভুজের উপর মধ্যমা
সমকোণী ত্রিভুজে $f^2=\dfrac{2(a^2+b^2)-c^2}{4}=\dfrac{2c^2-c^2}{4}=\dfrac{c^2}{4}$, তাই $f=\dfrac c2$। অর্থাৎ অতিভুজের উপর মধ্যমা অতিভুজের ঠিক অর্ধেক।
:::

::: warn
$2(d^2+e^2+f^2)=3c^2$ শুধু সমকোণী ত্রিভুজে, এবং $c$ অবশ্যই **অতিভুজ**। অন্য ত্রিভুজে ব্যবহার করবে $4(d^2+e^2+f^2)=3(a^2+b^2+c^2)$।
:::

::: example উদাহরণ (নিজস্ব): তিন মধ্যমা ও সূত্র যাচাই
একটি ত্রিভুজের বাহু $a=6$, $b=8$, $c=10$ সেমি। মধ্যমা $d$, $e$, $f$ নির্ণয় করো এবং দেখাও যে $2(d^2+e^2+f^2)=3c^2$।

::: sol
$$\begin{aligned}
d^2 &= \frac{2(8^2+10^2)-6^2}{4}=\frac{328-36}{4}=73 \\
e^2 &= \frac{2(10^2+6^2)-8^2}{4}=\frac{272-64}{4}=52 \\
f^2 &= \frac{2(6^2+8^2)-10^2}{4}=\frac{200-100}{4}=25
\end{aligned}$$
সুতরাং $d=\sqrt{73}$, $e=\sqrt{52}=2\sqrt{13}$, $f=5$।

$6^2+8^2=10^2$, তাই ত্রিভুজটি সমকোণী এবং অতিভুজ $c=10$।

বামপক্ষ $=2(73+52+25)=2\cdot150=300$

ডানপক্ষ $=3\cdot10^2=300$

$\therefore$ বামপক্ষ $=$ ডানপক্ষ। (দেখানো হলো)

**উত্তর:** $d=\sqrt{73}$ সেমি, $e=2\sqrt{13}$ সেমি, $f=5$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): মধ্যমা থেকে বাহুর বর্গের সমষ্টি ও একটি বাহু
একটি ত্রিভুজের তিন মধ্যমা $d=9$, $e=12$, $f=15$ সেমি। (ক) তিন বাহুর বর্গের সমষ্টি কত? (খ) $f$ যে বাহুর উপর মধ্যমা, সেই বাহু $c$ কত?

::: sol
**(ক)** $d^2+e^2+f^2=81+144+225=450$। তাই
$$\begin{aligned}
3(a^2+b^2+c^2) &= 4\cdot450=1800 \\
a^2+b^2+c^2 &= 600
\end{aligned}$$

**(খ)** (ক) থেকে $a^2+b^2=600-c^2$। $f$ এর সূত্রে বসিয়ে
$$\begin{aligned}
4f^2 &= 2(a^2+b^2)-c^2 \\
4\cdot225 &= 2(600-c^2)-c^2 \\
900 &= 1200-3c^2 \\
c^2 &= 100 \\
c &= 10
\end{aligned}$$
**উত্তর:** (ক) $600$ বর্গ সেমি, (খ) $c=10$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব): মধ্যমা থেকে অতিভুজ
একটি সমকোণী ত্রিভুজের তিন মধ্যমার বর্গের সমষ্টি $96$ বর্গ সেমি। অতিভুজের দৈর্ঘ্য কত?

::: sol
$$\begin{aligned}
3c^2 &= 2(d^2+e^2+f^2)=2\cdot96=192 \\
c^2 &= 64 \\
c &= 8
\end{aligned}$$
**উত্তর:** $8$ সেমি
:::
:::

<div style="break-inside:avoid">

::: steps কোন সূত্র কখন
1. **দুই বাহু ও তাদের মাঝের কোণের ধরন:** উপপাদ্য ৩ বা ৪; অভিক্ষেপ বের করো।
2. **মাত্র একটি মধ্যমা জড়িত:** উপপাদ্য ৫, $AB^2+AC^2=2(AD^2+BD^2)$।
3. **তিনটি মধ্যমাই জড়িত:** $3(a^2+b^2+c^2)=4(d^2+e^2+f^2)$।
4. **তিন মধ্যমা ও সমকোণ:** $2(d^2+e^2+f^2)=3c^2$, $c$ অতিভুজ।
:::

</div>
