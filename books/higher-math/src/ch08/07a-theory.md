## ৮.৫ চতুর্ভাগভেদে অনুপাতের চিহ্ন ও আদর্শ কোণের মান

সমকোণী ত্রিভুজে সব বাহুর দৈর্ঘ্য ধনাত্মক, তাই সূক্ষ্মকোণের সব অনুপাতও ধনাত্মক। কিন্তু ঘূর্ণায়মান রশ্মি প্রথম চতুর্ভাগ ছেড়ে গেলে কী হয়? এই অংশে সেটাই দেখব: কোন চতুর্ভাগে কোন অনুপাত ধনাত্মক, যেকোনো কোণের অনুপাতের সংজ্ঞা কী, আর $0^\circ, 30^\circ, 45^\circ, 60^\circ, 90^\circ$ কোণের মান কোথা থেকে আসে।

### বিভিন্ন চতুর্ভাগে অনুপাতের চিহ্ন

::: concept সহজ ভাষায়: ঠিকানার চিহ্ন বদলায়, দূরত্বের বদলায় না
মূলবিন্দু $O$ তোমার বাড়ি। ডানে গেলে $x$ ধনাত্মক, বাঁয়ে গেলে ঋণাত্মক; ওপরে গেলে $y$ ধনাত্মক, নিচে গেলে ঋণাত্মক। কিন্তু বাড়ি থেকে তুমি কত দূরে আছ, সেই দূরত্ব $r$ কখনো ঋণাত্মক হয় না।

অনুপাতগুলো তৈরি হয় $x$, $y$ ও $r$ দিয়ে। তাই কোন অনুপাতের চিহ্ন কী হবে, তা ঠিক করে শুধু $x$ ও $y$ এর চিহ্ন।
:::

$X'OX$ ও $Y'OY$ অক্ষ দুটি তলকে চার ভাগ করে: $XOY$ (১ম), $YOX'$ (২য়), $X'OY'$ (৩য়) ও $Y'OX$ (৪র্থ) চতুর্ভাগ। রশ্মি $OA$ আদি অবস্থান $OX$ থেকে ঘড়ির কাঁটার বিপরীত দিকে ঘুরে যেকোনো চতুর্ভাগে থামতে পারে। তার ওপর $O$ ছাড়া যেকোনো বিন্দু $P(x,y)$ নাও। তখন

$$r=OP=\sqrt{x^2+y^2}>0$$

::: fig চিত্র: চার চতুর্ভাগে $P(x,y)$ বিন্দুর ভুজ ও কোটির চিহ্ন
<svg viewBox="0 0 480 330" width="440" class="anim">
<line x1="55" y1="165" x2="425" y2="165" class="axis arrow2"/>
<line x1="240" y1="310" x2="240" y2="20" class="axis arrow2"/>
<text x="437" y="170" class="lbl" text-anchor="middle">X</text>
<text x="252" y="28" class="lbl" text-anchor="middle">Y</text>
<text x="229" y="181" class="lbl" text-anchor="middle">O</text>
<text x="42" y="170" class="lbl" text-anchor="middle">X′</text>
<text x="254" y="308" class="lbl" text-anchor="middle">Y′</text>
<line x1="240" y1="165" x2="330.4" y2="89.2" class="arrow sA s1"/>
<line x1="305.1" y1="110.4" x2="305.1" y2="165" class="dash s1"/>
<circle cx="305.1" cy="110.4" r="3" class="dot s1"/>
<text x="293.1" y="98.4" class="lbl s1" text-anchor="middle">P</text>
<text x="337.4" y="93.2" class="lbl s1" text-anchor="middle">A</text>
<text x="368" y="48" class="bn b tA s1" text-anchor="middle">১ম চতুর্ভাগ</text>
<text x="368" y="67" class="num tA s1" text-anchor="middle">x &gt; 0, y &gt; 0</text>
<line x1="240" y1="165" x2="149.6" y2="89.2" class="arrow sB s2"/>
<line x1="174.9" y1="110.4" x2="174.9" y2="165" class="dash s2"/>
<circle cx="174.9" cy="110.4" r="3" class="dot s2"/>
<text x="186.9" y="98.4" class="lbl s2" text-anchor="middle">P</text>
<text x="142.6" y="93.2" class="lbl s2" text-anchor="middle">A</text>
<text x="112" y="48" class="bn b tB s2" text-anchor="middle">২য় চতুর্ভাগ</text>
<text x="112" y="67" class="num tB s2" text-anchor="middle">x &lt; 0, y &gt; 0</text>
<line x1="240" y1="165" x2="149.6" y2="240.8" class="arrow sC s3"/>
<line x1="174.9" y1="219.6" x2="174.9" y2="165" class="dash s3"/>
<circle cx="174.9" cy="219.6" r="3" class="dot s3"/>
<text x="186.9" y="239.6" class="lbl s3" text-anchor="middle">P</text>
<text x="142.6" y="244.8" class="lbl s3" text-anchor="middle">A</text>
<text x="112" y="280" class="bn b tC s3" text-anchor="middle">৩য় চতুর্ভাগ</text>
<text x="112" y="299" class="num tC s3" text-anchor="middle">x &lt; 0, y &lt; 0</text>
<line x1="240" y1="165" x2="330.4" y2="240.8" class="arrow sD s4"/>
<line x1="305.1" y1="219.6" x2="305.1" y2="165" class="dash s4"/>
<circle cx="305.1" cy="219.6" r="3" class="dot s4"/>
<text x="293.1" y="239.6" class="lbl s4" text-anchor="middle">P</text>
<text x="337.4" y="244.8" class="lbl s4" text-anchor="middle">A</text>
<text x="368" y="280" class="bn b tD s4" text-anchor="middle">৪র্থ চতুর্ভাগ</text>
<text x="368" y="299" class="num tD s4" text-anchor="middle">x &gt; 0, y &lt; 0</text>
</svg>
:::

এবার প্রতিটি অনুপাতে চিহ্ন বসাও। $r$ সব সময় $(+)$, তাই:

- $\sin\theta=\dfrac yr$ ও $\operatorname{cosec}\theta=\dfrac ry$ এর চিহ্ন $y$ এর চিহ্নের মতো।
- $\cos\theta=\dfrac xr$ ও $\sec\theta=\dfrac rx$ এর চিহ্ন $x$ এর চিহ্নের মতো।
- $\tan\theta=\dfrac yx$ ও $\cot\theta=\dfrac xy$ ধনাত্মক হয় যখন $x$ ও $y$ একই চিহ্নের; বিপরীত চিহ্নের হলে ঋণাত্মক।

::: compare চতুর্ভাগ অনুযায়ী ছয়টি অনুপাতের চিহ্ন
| চতুর্ভাগ | $(x,\,y)$ | $\sin\theta,\ \operatorname{cosec}\theta$ | $\cos\theta,\ \sec\theta$ | $\tan\theta,\ \cot\theta$ |
|---|---|---|---|---|
| ১ম | $(+,\,+)$ | $+$ | $+$ | $+$ |
| ২য় | $(-,\,+)$ | $+$ | $-$ | $-$ |
| ৩য় | $(-,\,-)$ | $-$ | $-$ | $+$ |
| ৪র্থ | $(+,\,-)$ | $-$ | $+$ | $-$ |
:::

তৃতীয় চতুর্ভাগে $\tan\theta$ কেন ধনাত্মক, লক্ষ করো: লব ও হর দুটিই ঋণাত্মক, আর $\dfrac{(-)}{(-)}=(+)$। যেমন $P(-3,-4)$ হলে $\tan\theta=\dfrac{-4}{-3}=\dfrac43$।

::: fig চিত্র: চিহ্নের সারাংশ — কোন চতুর্ভাগে কারা ধনাত্মক
<svg viewBox="0 0 480 276" width="470" class="anim">
<rect x="255" y="30" width="180" height="96" rx="8" class="fillA sA s1"/>
<text x="345" y="58" class="bn b tA s1" text-anchor="middle">১ম চতুর্ভাগ</text>
<text x="345" y="84" class="bn s1" text-anchor="middle">সকল অনুপাত ধনাত্মক</text>
<text x="345" y="110" class="num tA s1" text-anchor="middle">(x, y): (+, +)</text>
<rect x="45" y="30" width="180" height="96" rx="8" class="fillB sB s2"/>
<text x="135" y="58" class="bn b tB s2" text-anchor="middle">২য় চতুর্ভাগ</text>
<text x="135" y="84" class="bn s2" text-anchor="middle">sin ও cosec ধনাত্মক</text>
<text x="135" y="110" class="num tB s2" text-anchor="middle">(x, y): (−, +)</text>
<rect x="45" y="150" width="180" height="96" rx="8" class="fillC sC s3"/>
<text x="135" y="178" class="bn b tC s3" text-anchor="middle">৩য় চতুর্ভাগ</text>
<text x="135" y="204" class="bn s3" text-anchor="middle">tan ও cot ধনাত্মক</text>
<text x="135" y="230" class="num tC s3" text-anchor="middle">(x, y): (−, −)</text>
<rect x="255" y="150" width="180" height="96" rx="8" class="fillD sD s4"/>
<text x="345" y="178" class="bn b tD s4" text-anchor="middle">৪র্থ চতুর্ভাগ</text>
<text x="345" y="204" class="bn s4" text-anchor="middle">cos ও sec ধনাত্মক</text>
<text x="345" y="230" class="num tD s4" text-anchor="middle">(x, y): (+, −)</text>
<line x1="28" y1="138" x2="452" y2="138" class="axis arrow2"/>
<line x1="240" y1="264" x2="240" y2="14" class="axis arrow2"/>
<text x="466" y="143" class="lbl" text-anchor="middle">X</text>
<text x="14" y="143" class="lbl" text-anchor="middle">X′</text>
<text x="254" y="18" class="lbl" text-anchor="middle">Y</text>
<text x="255" y="266" class="lbl" text-anchor="middle">Y′</text>
</svg>
:::

::: formula চিহ্নের নিয়ম
- **১ম চতুর্ভাগ:** সকল অনুপাত ধনাত্মক।
- **২য় চতুর্ভাগ:** শুধু $\sin$ ও $\operatorname{cosec}$ ধনাত্মক, অন্যগুলো ঋণাত্মক।
- **৩য় চতুর্ভাগ:** শুধু $\tan$ ও $\cot$ ধনাত্মক, অন্যগুলো ঋণাত্মক।
- **৪র্থ চতুর্ভাগ:** শুধু $\cos$ ও $\sec$ ধনাত্মক, অন্যগুলো ঋণাত্মক।
:::

::: tip মনে রাখার উপায়
১ম থেকে ৪র্থ চতুর্ভাগ পর্যন্ত ঘুরে পড়ো: **All – Sin – Tan – Cos**। প্রতিটির সঙ্গে তার বিপরীত অনুপাতও একই চিহ্নের হয়, কারণ $a$ ও $\dfrac1a$ এর চিহ্ন সব সময় এক।
:::

::: steps কোনো কোণের অনুপাতের চিহ্ন বের করার ধাপ
1. **কোণ ছোট করো:** দরকার হলে $360^\circ$ (বা $2\pi$) যোগ বা বিয়োগ করে কোণটিকে $0^\circ$ থেকে $360^\circ$ এর মধ্যে আনো। তাতে প্রান্তিক রশ্মি একই থাকে।
2. **চতুর্ভাগ চেনো:** $0^\circ$–$90^\circ$, $90^\circ$–$180^\circ$, $180^\circ$–$270^\circ$, $270^\circ$–$360^\circ$ — কোন ভাগে পড়ল দেখো।
3. **চিহ্ন বসাও:** All–Sin–Tan–Cos নিয়ম থেকে চিহ্ন লেখো।
:::

::: example অতিরিক্ত উদাহরণ: কোণ থেকে চিহ্ন
চিহ্ন নির্ণয় করো: (ক) $\cos 160^\circ$  (খ) $\tan 215^\circ$  (গ) $\sin\left(-70^\circ\right)$  (ঘ) $\sec\dfrac{15\pi}{4}$

::: sol
**(ক)** $90^\circ<160^\circ<180^\circ$, তাই কোণটি ২য় চতুর্ভাগে। সেখানে $\cos$ ঋণাত্মক। $\therefore\cos160^\circ<0$।

**(খ)** $180^\circ<215^\circ<270^\circ$, তাই কোণটি ৩য় চতুর্ভাগে। সেখানে $\tan$ ধনাত্মক। $\therefore\tan215^\circ>0$।

**(গ)** $-70^\circ+360^\circ=290^\circ$ এবং $270^\circ<290^\circ<360^\circ$, তাই প্রান্তিক রশ্মি ৪র্থ চতুর্ভাগে। সেখানে $\sin$ ঋণাত্মক। $\therefore\sin(-70^\circ)<0$।

**(ঘ)** $\dfrac{15\pi}4-2\pi=\dfrac{7\pi}4$ এবং $\dfrac{3\pi}2<\dfrac{7\pi}4<2\pi$, তাই প্রান্তিক রশ্মি ৪র্থ চতুর্ভাগে। সেখানে $\sec$ ধনাত্মক। $\therefore\sec\dfrac{15\pi}4>0$।

**উত্তর:** (ক) ঋণাত্মক  (খ) ধনাত্মক  (গ) ঋণাত্মক  (ঘ) ধনাত্মক
:::
:::

::: example অতিরিক্ত উদাহরণ: চিহ্ন থেকে চতুর্ভাগ
$\theta$ কোন চতুর্ভাগে আছে? (ক) $\sin\theta<0$ এবং $\tan\theta>0$  (খ) $\cos\theta<0$ এবং $\operatorname{cosec}\theta>0$

::: sol
প্রতিটি শর্তের জন্য সম্ভাব্য চতুর্ভাগ লেখো, তারপর সাধারণটি নাও।

**(ক)** $\sin\theta<0$ হয় ৩য় ও ৪র্থ চতুর্ভাগে; $\tan\theta>0$ হয় ১ম ও ৩য় চতুর্ভাগে। দুটিতেই আছে ৩য় চতুর্ভাগ।

**(খ)** $\cos\theta<0$ হয় ২য় ও ৩য় চতুর্ভাগে; $\operatorname{cosec}\theta>0$ হয় ১ম ও ২য় চতুর্ভাগে। দুটিতেই আছে ২য় চতুর্ভাগ।

**উত্তর:** (ক) ৩য় চতুর্ভাগ  (খ) ২য় চতুর্ভাগ
:::
:::

### অক্ষের ওপরে কোন অনুপাত সংজ্ঞায়িত নয়

প্রান্তিক রশ্মি ঠিক অক্ষের ওপর থাকলে কোণটি কোনো চতুর্ভাগেই পড়ে না। তখন $x$ বা $y$ এর একটি $0$ হয়, আর হরে $0$ এলে অনুপাতটির কোনো মান থাকে না।

::: cards কখন কোন অনুপাত নেই
- **রশ্মি $x$-অক্ষে** ($y=0$)
  $\operatorname{cosec}\theta=\dfrac ry$ ও $\cot\theta=\dfrac xy$ সংজ্ঞায়িত নয়। যেমন $\theta=0^\circ,\ 180^\circ$।
- **রশ্মি $y$-অক্ষে** ($x=0$)
  $\sec\theta=\dfrac rx$ ও $\tan\theta=\dfrac yx$ সংজ্ঞায়িত নয়। যেমন $\theta=90^\circ,\ 270^\circ$।
- **সব অবস্থানে আছে**
  $\sin\theta=\dfrac yr$ ও $\cos\theta=\dfrac xr$, কারণ হর $r$ কখনো $0$ নয়।
:::

::: warn
‘সংজ্ঞায়িত নয়’ আর ‘মান শূন্য’ এক কথা নয়। লব $0$ হলে মান $0$: $\tan0^\circ=\dfrac0r=0$ (এখানে $x=r$)। হর $0$ হলে কোনো মানই নেই: $\tan90^\circ$ অসংজ্ঞায়িত।
:::
