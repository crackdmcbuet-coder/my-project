### সম্পাদ্য ১৪: চতুর্ভুজের সমান ত্রিভুজ

::: concept একটি কোনা "সোজা" করে দেওয়া
চতুর্ভুজ $ABCD$ কে কর্ণ $DB$ দিয়ে দুই ত্রিভুজে ভাগ করো। $\triangle ABD$ কে ছোঁব না। অন্য অংশ $\triangle BDC$ এর ভূমি $DB$ ধরে শীর্ষ $C$ কে $DB$ এর সমান্তরালে সরাতে থাকো, যতক্ষণ না তা $AB$ এর বর্ধিতাংশে পৌঁছায়। ক্ষেত্রফল একই থাকল, কিন্তু $B$ আর কোনা রইল না: $A,B,E$ এক সরলরেখায়। চারকোনা ক্ষেত্র হয়ে গেল ত্রিভুজ।
:::

::: formula সম্পাদ্য ১৪
এমন একটি ত্রিভুজ আঁকতে হবে, যার ক্ষেত্রফল একটি নির্দিষ্ট চতুর্ভুজক্ষেত্রের ক্ষেত্রফলের সমান।
:::

**বিশেষ নির্বচন:** $ABCD$ একটি নির্দিষ্ট চতুর্ভুজ। এমন ত্রিভুজ আঁকতে হবে, যার ক্ষেত্রফল $=$ চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল।

::: fig চিত্র: সম্পাদ্য ১৪ এর অঙ্কন — $\triangle DAE$
<svg viewBox="0 0 480 260" width="430" class="anim">
<polygon points="60,220 400,220 95,75" class="fillC s8"/>
<polygon points="60,220 240,220 275,95 95,75" class=""/>
<line x1="95" y1="75" x2="240" y2="220" pathLength="1" class="draw aux s1"/>
<line x1="240" y1="220" x2="460" y2="220" class="thin arrow s2"/>
<path d="M 250.2 183.4 A 38 38 0 0 0 213.1 193.1" pathLength="1" class="arc draw s3"/>
<path d="M 264.8 131.6 A 38 38 0 0 0 306.1 116.8" pathLength="1" class="arc draw s4"/>
<path d="M 303 128.8 A 38.4 38.4 0 0 0 299.5 115.3" pathLength="1" class="arc draw s5"/>
<line x1="275" y1="95" x2="411.3" y2="231.3" pathLength="1" class="draw aux s6"/>
<line x1="95" y1="75" x2="400" y2="220" pathLength="1" class="draw hl s7"/>
<text x="48" y="234" class="lbl" text-anchor="middle">A</text>
<text x="240" y="238" class="lbl" text-anchor="middle">B</text>
<text x="283" y="86" class="lbl" text-anchor="middle">C</text>
<text x="89" y="64" class="lbl" text-anchor="middle">D</text>
<text x="392" y="238" class="lbl s6" text-anchor="middle">E</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $D,B$ যোগ করি এবং $AB$ বাহুকে $B$ এর দিকে বর্ধিত করি।
2. $C$ বিন্দু দিয়ে $DB$ এর সমান্তরাল $CE$ টানি (এজন্য $C$ তে $\angle DBC$ এর সমান একান্তর কোণ $\angle BCE$ আঁকি)। এটি $AB$ এর বর্ধিতাংশকে $E$ বিন্দুতে ছেদ করে।
3. $D,E$ যোগ করি।

তাহলে $\triangle DAE$-ই উদ্দিষ্ট ত্রিভুজ।

::: fig চিত্র: সম্পাদ্য ১৪ এর প্রমাণ — $DB\parallel CE$
<svg viewBox="0 0 480 250" width="400" class="anim">
<polygon points="240,220 400,220 95,75" class="fillB s3"/>
<polygon points="240,220 275,95 95,75" class="fillC s2"/>
<polygon points="60,220 240,220 95,75" class="fillA s1"/>
<polygon points="60,220 240,220 275,95 95,75" class=""/>
<line x1="240" y1="220" x2="400" y2="220" class=""/>
<line x1="95" y1="75" x2="240" y2="220" class="aux thick"/>
<line x1="275" y1="95" x2="400" y2="220" class="aux thick"/>
<line x1="95" y1="75" x2="400" y2="220" pathLength="1" class="draw hl s3"/>
<text x="48" y="230" class="lbl" text-anchor="middle">A</text>
<text x="240" y="238" class="lbl" text-anchor="middle">B</text>
<text x="283" y="86" class="lbl" text-anchor="middle">C</text>
<text x="89" y="64" class="lbl" text-anchor="middle">D</text>
<text x="404" y="238" class="lbl" text-anchor="middle">E</text>
<text x="125" y="180" class="num b s1" text-anchor="middle">1</text>
<text x="222" y="115" class="num b s2" text-anchor="middle">2</text>
<text x="300" y="205" class="num b s3" text-anchor="middle">3</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BDC$ ও $\triangle BDE$ একই ভূমি $BD$ এর উপর এবং একই সমান্তরাল যুগল $DB$ ও $CE$ এর মধ্যে অবস্থিত | অঙ্কন অনুসারে $CE\parallel DB$ |
| ২. $\therefore\triangle BDC$ এর ক্ষেত্রফল $=\triangle BDE$ এর ক্ষেত্রফল | উপপাদ্য ৩৬ |
| ৩. $\triangle ABD+\triangle BDC=\triangle ABD+\triangle BDE$ (ক্ষেত্রফলে) | উভয়পক্ষে $\triangle ABD$ এর ক্ষেত্রফল যোগ করে |
| ৪. $\therefore$ চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল $=\triangle DAE$ এর ক্ষেত্রফল | $A,B,E$ একই সরলরেখায়, তাই $\triangle ABD$ ও $\triangle BDE$ মিলে $\triangle DAE$ |

অতএব, $\triangle DAE$-ই নির্ণেয় ত্রিভুজ। **(প্রমাণিত)**

::: warn কোনটি কার সমান্তরাল
$CE$ আঁকতে হবে কর্ণ **$DB$** এর সমান্তরাল; $AD$ বা $AC$ এর সমান্তরাল নয়। মনে রাখো: যে কর্ণ যোগ করেছ, বাকি শীর্ষ $C$ দিয়ে তারই সমান্তরাল টানবে।
:::

#### বিশেষ দ্রষ্টব্য: এমন ত্রিভুজ অসংখ্য

সম্পাদ্যটির উত্তর একটিমাত্র ত্রিভুজ নয়; একটি চতুর্ভুজের সমান ক্ষেত্রফলের **অসংখ্য** ত্রিভুজ আঁকা যায়। একবার $\triangle DAE$ পেয়ে গেলে $D$ দিয়ে $AE$ এর সমান্তরাল রেখা টানো। সেই রেখার যেকোনো বিন্দু $D_1,D_2,\ldots$ নিয়ে $\triangle D_1AE$, $\triangle D_2AE$, … আঁকলে উপপাদ্য ৩৬ অনুসারে প্রতিটির ক্ষেত্রফল $\triangle DAE$ এর, অর্থাৎ $ABCD$ এর সমান। রেখায় বিন্দু অসংখ্য, তাই ত্রিভুজও অসংখ্য।

::: fig চিত্র: ভূমি $AE$ একই, শীর্ষ সমান্তরাল রেখার যেকোনো বিন্দু
<svg viewBox="0 0 480 230" width="400" class="anim">
<line x1="20" y1="60" x2="460" y2="60" pathLength="1" class="draw aux s1"/>
<line x1="30" y1="190" x2="450" y2="190" class="thin"/>
<polygon points="60,190 400,190 95,60" class="fillA"/>
<polygon points="60,190 400,190 205,60" pathLength="1" class="draw sB s2"/>
<polygon points="60,190 400,190 325,60" pathLength="1" class="draw sC s3"/>
<text x="60" y="208" class="lbl" text-anchor="middle">A</text>
<text x="400" y="208" class="lbl" text-anchor="middle">E</text>
<text x="95" y="48" class="lbl" text-anchor="middle">D</text>
<text x="205" y="48" class="lbl s2" text-anchor="middle">D₁</text>
<text x="325" y="48" class="lbl s3" text-anchor="middle">D₂</text>
</svg>
:::

আবার শুরুতেই অন্য কর্ণ $AC$ যোগ করলে, বা $AB$ এর বদলে অন্য বাহু বাড়ালেও সাধারণত ভিন্ন আকৃতির কিন্তু সমান ক্ষেত্রফলের ত্রিভুজ পাওয়া যায়।

::: example উদাহরণ (নিজস্ব) ২: ছক কাগজে সম্পাদ্য ১৪
ছক কাগজে (প্রতি ঘর $1$ একক) চতুর্ভুজ $ABCD$ এর শীর্ষ $A(0,0)$, $B(4,0)$, $C(6,2)$, $D(2,4)$। সম্পাদ্য ১৪ অনুসারে $\triangle DAE$ আঁকো এবং দেখাও যে, দুই ক্ষেত্রফল সমান।

::: sol
::: fig চিত্র: $CE\parallel DB$, $E(7,0)$
<svg viewBox="0 0 370 205" width="350" class="anim">
<line x1="40" y1="175" x2="40" y2="16.6" class="grid"/>
<line x1="76" y1="175" x2="76" y2="16.6" class="grid"/>
<line x1="112" y1="175" x2="112" y2="16.6" class="grid"/>
<line x1="148" y1="175" x2="148" y2="16.6" class="grid"/>
<line x1="184" y1="175" x2="184" y2="16.6" class="grid"/>
<line x1="220" y1="175" x2="220" y2="16.6" class="grid"/>
<line x1="256" y1="175" x2="256" y2="16.6" class="grid"/>
<line x1="292" y1="175" x2="292" y2="16.6" class="grid"/>
<line x1="328" y1="175" x2="328" y2="16.6" class="grid"/>
<line x1="40" y1="175" x2="335.2" y2="175" class="grid"/>
<line x1="40" y1="139" x2="335.2" y2="139" class="grid"/>
<line x1="40" y1="103" x2="335.2" y2="103" class="grid"/>
<line x1="40" y1="67" x2="335.2" y2="67" class="grid"/>
<line x1="40" y1="31" x2="335.2" y2="31" class="grid"/>
<polygon points="40,175 184,175 256,103 112,31" class="fillA"/>
<line x1="112" y1="31" x2="184" y2="175" pathLength="1" class="draw aux s1"/>
<line x1="184" y1="175" x2="292" y2="175" pathLength="1" class="draw  s2"/>
<line x1="256" y1="103" x2="292" y2="175" pathLength="1" class="draw aux s2"/>
<line x1="112" y1="31" x2="292" y2="175" pathLength="1" class="draw hl s3"/>
<text x="30" y="189" class="lbl" text-anchor="middle">A</text>
<text x="184" y="193" class="lbl" text-anchor="middle">B</text>
<text x="269" y="99" class="lbl" text-anchor="middle">C</text>
<text x="108" y="23" class="lbl" text-anchor="middle">D</text>
<text x="296" y="193" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

**$E$ নির্ণয়:** $D$ থেকে $B$ তে যেতে $2$ ঘর ডানে ও $4$ ঘর নিচে নামতে হয়, অর্থাৎ $1$ ঘর ডানে গেলে $2$ ঘর নিচে। $CE\parallel DB$ বলে $C(6,2)$ থেকেও $1$ ঘর ডানে ও $2$ ঘর নিচে গেলে $AB$ এর বর্ধিতাংশে $E(7,0)$ পাওয়া যায়।

**ত্রিভুজের ক্ষেত্রফল:** ভূমি $AE=7$, উচ্চতা $=4$ ($D$ থেকে $AE$ এর লম্ব দূরত্ব)।
$$\triangle DAE=\frac12\times7\times4=14\text{ বর্গ একক}$$

**চতুর্ভুজের ক্ষেত্রফল:** $ABCD$ কে ঘিরে $6\times4$ আয়তক্ষেত্র ধরো এবং বাইরের তিনটি সমকোণী ত্রিভুজ বাদ দাও।
$$\begin{aligned}
ABCD &= 6\times4-\left(\frac12\times2\times4+\frac12\times4\times2+\frac12\times2\times2\right)\\
&=24-(4+4+2)\\
&=14\text{ বর্গ একক}
\end{aligned}$$
$\therefore$ দুই ক্ষেত্রফলই $14$ বর্গ একক। (দেখানো হলো)
:::
:::

### সম্পাদ্য ১৫: চতুর্ভুজের সমান সামান্তরিক

::: concept নতুন কিছু নয়, দুটি জানা কাজ পরপর
চতুর্ভুজ থেকে সরাসরি সামান্তরিকে যাওয়া কঠিন। কিন্তু সম্পাদ্য ১৪ চতুর্ভুজকে ত্রিভুজ বানাতে পারে, আর সম্পাদ্য ১৩ ত্রিভুজকে সামান্তরিক বানাতে পারে। দুটি পরপর করলেই কাজ শেষ।
:::

::: formula সম্পাদ্য ১৫
এমন একটি সামান্তরিক আঁকতে হবে, যার একটি কোণ দেওয়া আছে এবং যার ক্ষেত্রফল একটি নির্দিষ্ট চতুর্ভুজক্ষেত্রের ক্ষেত্রফলের সমান।
:::

**বিশেষ নির্বচন:** $ABCD$ একটি নির্দিষ্ট চতুর্ভুজ এবং $\angle x$ একটি নির্দিষ্ট কোণ। এমন সামান্তরিক আঁকতে হবে, যার একটি কোণ $=\angle x$ এবং ক্ষেত্রফল $=$ চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল।

::: fig চিত্র: সম্পাদ্য ১৫ এর অঙ্কন — সামান্তরিক $AGHK$
<svg viewBox="0 0 560 325" width="540" class="anim">
<polygon points="180,260 333.9,260 433.9,100 280,100" class="fillC s19"/>
<polygon points="180,260 389,260 449,151 332,100" class=""/>
<line x1="20" y1="260" x2="125" y2="260" class=""/>
<line x1="20" y1="260" x2="78.3" y2="166.7" class=""/>
<path d="M 70 260 A 50 50 0 0 0 46.5 217.6" class="arc"/>
<text x="48" y="250" class="lbl" text-anchor="middle">x</text>
<text x="72" y="284" class="bn" text-anchor="middle">দেওয়া কোণ</text>
<line x1="332" y1="100" x2="389" y2="260" pathLength="1" class="draw aux s1"/>
<line x1="389" y1="260" x2="545" y2="260" class="thin arrow s2"/>
<path d="M 403.5 233.7 A 30 30 0 0 0 378.9 231.7" pathLength="1" class="arc draw s2"/>
<path d="M 434.5 177.3 A 30 30 0 0 0 463.8 177.1" pathLength="1" class="arc draw s3"/>
<path d="M 457.5 186.1 A 24.6 24.6 0 0 0 458.6 172.3" pathLength="1" class="arc draw s4"/>
<line x1="449" y1="151" x2="492.5" y2="273.2" pathLength="1" class="draw aux s5"/>
<path d="M 336.5 218.1 A 162 162 0 0 0 330.9 201" pathLength="1" class="arc draw s6"/>
<path d="M 337 201 A 162 162 0 0 0 331.3 218.1" pathLength="1" class="arc draw s6"/>
<path d="M 330.9 319 A 162 162 0 0 0 336.5 301.9" pathLength="1" class="arc draw s6"/>
<path d="M 331.3 301.9 A 162 162 0 0 0 337 319" pathLength="1" class="arc draw s6"/>
<line x1="333.9" y1="199.5" x2="333.9" y2="320.5" class="dash aux s7"/>
<circle cx="333.9" cy="260" r="2.5" class="dot s7"/>
<path d="M 230 260 A 50 50 0 0 0 198.7 213.6" pathLength="1" class="arc draw s8"/>
<path d="M 212.8 214.7 A 48.5 48.5 0 0 0 200.6 221.4" pathLength="1" class="arc draw s9"/>
<line x1="180" y1="260" x2="303.8" y2="61.8" class="hl arrow s10"/>
<text x="222" y="251" class="lbl s10" text-anchor="middle">x</text>
<path d="M 383.9 260 A 50 50 0 0 0 352.6 213.6" pathLength="1" class="arc draw s11"/>
<path d="M 366.8 214.7 A 48.5 48.5 0 0 0 354.6 221.4" pathLength="1" class="arc draw s12"/>
<line x1="333.9" y1="260" x2="457.7" y2="61.8" class="hl arrow s13"/>
<text x="367.9" y="250" class="lbl s13" text-anchor="middle">x</text>
<path d="M 210 260 A 30 30 0 0 0 200.7 238.3" pathLength="1" class="arc draw s14"/>
<path d="M 302.5 94.8 A 30 30 0 0 0 311.3 121.7" pathLength="1" class="arc draw s15"/>
<path d="M 308.7 98.2 A 23.7 23.7 0 0 0 296.1 103.7" pathLength="1" class="arc draw s16"/>
<line x1="215" y1="100" x2="515" y2="100" class="aux arrow2 s17"/>
<line x1="332" y1="100" x2="487.8" y2="260" class="thin dash s18"/>
<text x="168" y="274" class="lbl" text-anchor="middle">A</text>
<text x="393" y="278" class="lbl" text-anchor="middle">B</text>
<text x="462" y="150" class="lbl" text-anchor="middle">C</text>
<text x="334" y="88" class="lbl" text-anchor="middle">D</text>
<text x="477.8" y="278" class="lbl s5" text-anchor="middle">F</text>
<text x="321.9" y="278" class="lbl s7" text-anchor="middle">G</text>
<text x="272" y="90" class="lbl s17" text-anchor="middle">K</text>
<text x="425.9" y="90" class="lbl s17" text-anchor="middle">H</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $B,D$ যোগ করি।
2. $C$ বিন্দু দিয়ে $CF\parallel DB$ টানি। এটি $AB$ এর বর্ধিতাংশকে $F$ বিন্দুতে ছেদ করে।
3. $AF$ রেখাংশের মধ্যবিন্দু $G$ নির্ণয় করি।
4. $AG$ রেখাংশের $A$ বিন্দুতে $\angle x$ এর সমান $\angle GAK$ আঁকি।
5. $G$ বিন্দু দিয়ে $GH\parallel AK$ টানি।
6. $D$ বিন্দু দিয়ে $AG$ এর সমান্তরাল $KDH$ রেখা টানি। এটি $AK$ ও $GH$ কে যথাক্রমে $K$ ও $H$ বিন্দুতে ছেদ করে।

তাহলে $AGHK$-ই উদ্দিষ্ট সামান্তরিক।

::: fig চিত্র: সম্পাদ্য ১৫ এর প্রমাণ — $DF$ ও $DG$ যোগ করা হলো
<svg viewBox="0 0 400 215" width="380" class="anim">
<polygon points="30,190 183.9,190 283.9,30 130,30" class="fillC s3"/>
<polygon points="30,190 183.9,190 182,30" class="fillB s2"/>
<polygon points="30,190 239,190 299,81 182,30" class=""/>
<line x1="182" y1="30" x2="239" y2="190" class="dash aux"/>
<line x1="239" y1="190" x2="337.8" y2="190" class=""/>
<line x1="299" y1="81" x2="337.8" y2="190" class="dash aux"/>
<polygon points="30,190 337.8,190 182,30" pathLength="1" class="draw sB s1"/>
<polygon points="30,190 183.9,190 283.9,30 130,30" pathLength="1" class="draw sC s3"/>
<line x1="182" y1="30" x2="183.9" y2="190" pathLength="1" class="draw thick s2"/>
<line x1="107" y1="184" x2="107" y2="196" class="thin s2"/>
<line x1="260.9" y1="184" x2="260.9" y2="196" class="thin s2"/>
<text x="20" y="204" class="lbl" text-anchor="middle">A</text>
<text x="243" y="207" class="lbl" text-anchor="middle">B</text>
<text x="312" y="81" class="lbl" text-anchor="middle">C</text>
<text x="182" y="21" class="lbl" text-anchor="middle">D</text>
<text x="341.8" y="207" class="lbl" text-anchor="middle">F</text>
<text x="183.9" y="207" class="lbl" text-anchor="middle">G</text>
<text x="126" y="21" class="lbl" text-anchor="middle">K</text>
<text x="287.9" y="21" class="lbl" text-anchor="middle">H</text>
</svg>
:::

**প্রমাণ:** $D,F$ এবং $D,G$ যোগ করি। (পাঠ্যবইয়ে প্রমাণটি খুব সংক্ষিপ্ত; এখানে প্রতিটি ধাপের কারণ দেওয়া হলো।)

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AGHK$ সামান্তরিক এবং $\angle GAK=\angle x$ | অঙ্কন অনুসারে $KH\parallel AG$, $GH\parallel AK$ |
| ২. $\triangle BDC$ এর ক্ষেত্রফল $=\triangle BDF$ এর ক্ষেত্রফল | একই ভূমি $BD$ এবং $CF\parallel DB$ [উপপাদ্য ৩৬] |
| ৩. $\therefore$ চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল $=\triangle DAF$ এর ক্ষেত্রফল | উভয়পক্ষে $\triangle ABD$ যোগ করে [সম্পাদ্য ১৪] |
| ৪. $\triangle DAG$ এর ক্ষেত্রফল $=\triangle DGF$ এর ক্ষেত্রফল | ভূমি $AG=GF$ এবং $D$ থেকে উচ্চতা একই |
| ৫. $\therefore\triangle DAF$ এর ক্ষেত্রফল $=2\times\triangle DAG$ এর ক্ষেত্রফল | $\triangle DAF=\triangle DAG+\triangle DGF$ (ক্ষেত্রফলে) |
| ৬. সামান্তরিকক্ষেত্র $AGHK$ এর ক্ষেত্রফল $=2\times\triangle DAG$ এর ক্ষেত্রফল | একই ভূমি $AG$ এবং একই সমান্তরাল যুগল $AG$ ও $KH$; $D$ বিন্দু $KH$ রেখায় [অনুসিদ্ধান্ত ২] |
| ৭. $\therefore$ সামান্তরিকক্ষেত্র $AGHK$ এর ক্ষেত্রফল $=\triangle DAF$ এর ক্ষেত্রফল $=$ চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল | ধাপ ৫, ৬ ও ৩ থেকে |

অতএব, $AGHK$-ই নির্ণেয় সামান্তরিক। **(প্রমাণিত)**

::: steps সম্পাদ্য ১৫ = সম্পাদ্য ১৪ + সম্পাদ্য ১৩
1. **চতুর্ভুজ $\rightarrow$ ত্রিভুজ (সম্পাদ্য ১৪):** $BD$ যোগ করো, $CF\parallel DB$ টানো; পেলে $\triangle DAF=ABCD$।
2. **ভূমি অর্ধেক (সম্পাদ্য ১৩ শুরু):** $\triangle DAF$ এর ভূমি $AF$ এর মধ্যবিন্দু $G$ নাও।
3. **কোণ বসাও:** ভূমির অর্ধেক $AG$ এর $A$ প্রান্তে $\angle GAK=\angle x$ আঁকো।
4. **সামান্তরিক সম্পূর্ণ করো:** $GH\parallel AK$ এবং শীর্ষ $D$ দিয়ে $KDH\parallel AG$ টানো; পেলে $AGHK=\triangle DAF=ABCD$।
:::

সম্পাদ্য ১৩ এর অক্ষরগুলো সম্পাদ্য ১৫-তে কোথায় গেল, মিলিয়ে দেখো:

::: compare একই কাজ, আলাদা অক্ষর
| ভূমিকা | সম্পাদ্য ১৩ | সম্পাদ্য ১৫ |
|---|---|---|
| যে ত্রিভুজের সমান করতে হবে | $\triangle ABC$ | $\triangle DAF$ |
| ত্রিভুজের শীর্ষ | $A$ | $D$ |
| ভূমি ও তার মধ্যবিন্দু | $BC$, $E$ | $AF$, $G$ |
| ভূমির যে অর্ধেক নেওয়া হয় | $EC$ (ডান অর্ধেক) | $AG$ (বাম অর্ধেক) |
| $\angle x$ যেখানে বসে | $E$ বিন্দুতে | $A$ বিন্দুতে |
| শীর্ষ দিয়ে সমান্তরাল রেখা | $AFG$ | $KDH$ |
| উদ্দিষ্ট সামান্তরিক | $ECGF$ | $AGHK$ |
:::

দুই অর্ধেকই সমান, তাই ডান বা বাম যেকোনো অর্ধেকের উপর আঁকলেই ক্ষেত্রফল ঠিক থাকে।

::: warn মধ্যবিন্দু $AB$ এর নয়, $AF$ এর
$G$ হলো $AF$ এর মধ্যবিন্দু। ভুল করে চতুর্ভুজের বাহু $AB$ এর মধ্যবিন্দু নিলে $\triangle BDC$ এর অংশটুকু বাদ পড়ে যায় এবং ক্ষেত্রফল কম আসে। আগে $F$, তারপর $G$।
:::

::: example উদাহরণ (নিজস্ব) ৩: ছক কাগজে সম্পাদ্য ১৫
উদাহরণ ২ এর চতুর্ভুজ $ABCD$ ($A(0,0)$, $B(4,0)$, $C(6,2)$, $D(2,4)$) এর সমান ক্ষেত্রফলের এমন সামান্তরিক $AGHK$ আঁকো, যার $\angle GAK=45^\circ$। $G,K,H$ এর স্থানাঙ্ক বের করে ক্ষেত্রফল মেলাও।

::: sol
::: fig চিত্র: $\angle GAK=45^\circ$, সামান্তরিক $AGHK$
<svg viewBox="0 0 370 205" width="350" class="anim">
<line x1="40" y1="175" x2="40" y2="16.6" class="grid"/>
<line x1="76" y1="175" x2="76" y2="16.6" class="grid"/>
<line x1="112" y1="175" x2="112" y2="16.6" class="grid"/>
<line x1="148" y1="175" x2="148" y2="16.6" class="grid"/>
<line x1="184" y1="175" x2="184" y2="16.6" class="grid"/>
<line x1="220" y1="175" x2="220" y2="16.6" class="grid"/>
<line x1="256" y1="175" x2="256" y2="16.6" class="grid"/>
<line x1="292" y1="175" x2="292" y2="16.6" class="grid"/>
<line x1="328" y1="175" x2="328" y2="16.6" class="grid"/>
<line x1="40" y1="175" x2="335.2" y2="175" class="grid"/>
<line x1="40" y1="139" x2="335.2" y2="139" class="grid"/>
<line x1="40" y1="103" x2="335.2" y2="103" class="grid"/>
<line x1="40" y1="67" x2="335.2" y2="67" class="grid"/>
<line x1="40" y1="31" x2="335.2" y2="31" class="grid"/>
<polygon points="40,175 166,175 310,31 184,31" class="fillC sC s5"/>
<polygon points="40,175 184,175 256,103 112,31" class=""/>
<line x1="112" y1="31" x2="184" y2="175" pathLength="1" class="draw aux s1"/>
<line x1="184" y1="175" x2="292" y2="175" pathLength="1" class="draw  s2"/>
<line x1="256" y1="103" x2="292" y2="175" pathLength="1" class="draw aux s2"/>
<line x1="112" y1="31" x2="292" y2="175" pathLength="1" class="draw hl s3"/>
<text x="30" y="189" class="lbl" text-anchor="middle">A</text>
<text x="184" y="193" class="lbl" text-anchor="middle">B</text>
<text x="269" y="99" class="lbl" text-anchor="middle">C</text>
<text x="108" y="23" class="lbl" text-anchor="middle">D</text>
<text x="296" y="193" class="lbl s2" text-anchor="middle">F</text>
<circle cx="166" cy="175" r="2.5" class="dot s4"/>
<text x="162" y="193" class="lbl s4" text-anchor="middle">G</text>
<text x="184" y="23" class="lbl s5" text-anchor="middle">K</text>
<text x="314" y="23" class="lbl s5" text-anchor="middle">H</text>
<path d="M 66 175 A 26 26 0 0 0 58.4 156.6" pathLength="1" class="arc draw s5"/>
<text x="82" y="166" class="num s5" text-anchor="middle">45°</text>
</svg>
:::

1. **$F$:** উদাহরণ ২ এর মতোই $CF\parallel DB$ থেকে $F(7,0)$; $AF=7$।
2. **$G$:** $AF$ এর মধ্যবিন্দু, তাই $G(3.5,0)$ এবং $AG=3.5$।
3. **$K$:** $D$ দিয়ে $AF$ এর সমান্তরাল রেখার সব বিন্দুর উচ্চতা $4$। $45^\circ$ কোণে যত উপরে ওঠা, তত ডানে সরা; তাই $K(4,4)$।
4. **$H$:** $KH=AG=3.5$, তাই $H(7.5,4)$।

সামান্তরিকের ক্ষেত্রফল $=AG\times$ উচ্চতা $=3.5\times4=14$ বর্গ একক, যা উদাহরণ ২-এ পাওয়া $ABCD$ এর ক্ষেত্রফলের সমান।

**উত্তর:** $G(3.5,0)$, $K(4,4)$, $H(7.5,4)$; ক্ষেত্রফল $14$ বর্গ একক।
:::
:::

::: tip পরীক্ষার খাতায়
- অঙ্কনের **চাপগুলো মুছবে না**; সেগুলোই দেখায় যে কোণ ও সমান্তরাল রেখা কম্পাস দিয়ে আঁকা হয়েছে।
- দেওয়া কোণ $\angle x$ ও দেওয়া ক্ষেত্রটি আলাদা করে এঁকে শুরু করো।
- প্রমাণে দুটি কথা অবশ্যই থাকবে: ক্ষেত্রফল কেন সমান, আর কোণটি কেন $\angle x$ এর সমান।
:::

### পুরো অধ্যায় এক নজরে

::: cards কী আছে, কী চাই — কোন সম্পাদ্য
- **ত্রিভুজ $\rightarrow$ সামান্তরিক**
  সম্পাদ্য ১৩: ভূমি অর্ধেক, কোণ, দুটি সমান্তরাল
- **ত্রিভুজ $\rightarrow$ আয়তক্ষেত্র**
  সম্পাদ্য ১৩, $\angle x=90^\circ$
- **চতুর্ভুজ $\rightarrow$ ত্রিভুজ**
  সম্পাদ্য ১৪: কর্ণ, তারপর কর্ণের সমান্তরাল
- **চতুর্ভুজ $\rightarrow$ সামান্তরিক**
  সম্পাদ্য ১৫: আগে ১৪, পরে ১৩
:::

::: summary
- আয়তক্ষেত্রের ক্ষেত্রফল $=ab$, বর্গক্ষেত্রের $=a^2$; সামান্তরিকের $=$ ভূমি $\times$ উচ্চতা, ত্রিভুজের $=\dfrac12\times$ ভূমি $\times$ উচ্চতা।
- সর্বসম ক্ষেত্রের ক্ষেত্রফল সমান, কিন্তু ক্ষেত্রফল সমান হলেই ক্ষেত্র দুটি সর্বসম নয়।
- **উপপাদ্য ৩৬:** একই ভূমি ও একই সমান্তরাল যুগলের মধ্যে সব ত্রিভুজক্ষেত্রের ক্ষেত্রফল সমান।
- **অনুসিদ্ধান্ত ১:** একই ভূমির একই পাশে সমান ক্ষেত্রফলের ত্রিভুজগুলো একই সমান্তরাল যুগলের মধ্যে থাকে।
- **অনুসিদ্ধান্ত ২:** একই ভূমি ও একই সমান্তরাল যুগলে ত্রিভুজ $=\dfrac12\times$ সামান্তরিক (ক্ষেত্রফলে)।
- **উপপাদ্য ৩৭:** একই ভূমি ও একই সমান্তরাল যুগলের মধ্যে সব সামান্তরিকক্ষেত্রের ক্ষেত্রফল সমান।
- **উপপাদ্য ৩৮ (পিথাগোরাস):** সমকোণী ত্রিভুজে অতিভুজের উপর অঙ্কিত বর্গক্ষেত্র $=$ অপর দুই বাহুর উপর অঙ্কিত বর্গক্ষেত্রদ্বয়ের যোগফল; $\angle C=90^\circ$ হলে $AB^2=BC^2+AC^2$।
- **সম্পাদ্য ১৩, ১৪, ১৫:** শীর্ষকে ভূমির সমান্তরালে সরালে ক্ষেত্রফল বদলায় না — এই একটি কৌশলেই ত্রিভুজ, চতুর্ভুজ ও সামান্তরিকের মধ্যে রূপান্তর।
:::
