### (খ) যেকোনো কোণের ত্রিকোণমিতিক অনুপাত

::: concept ত্রিভুজ কখন যথেষ্ট নয়
সমকোণী ত্রিভুজের ভেতরে $120^\circ$ বা $-300^\circ$ কোণ আঁকা যায় না। কিন্তু একটি রশ্মিকে ঘুরিয়ে এসব কোণ সহজেই বানানো যায়। তাই ত্রিভুজের বাহুর বদলে ঘূর্ণায়মান রশ্মির উপরের একটি বিন্দুর **স্থানাঙ্ক** ব্যবহার করি। ভূমির জায়গায় বসে $x$, লম্বের জায়গায় $y$, অতিভুজের জায়গায় মূলবিন্দু থেকে দূরত্ব $r$।
:::

::: formula কোণের প্রমিত বা আদর্শ অবস্থান (Standard position)
কোণের শীর্ষ মূলবিন্দু $O$-তে এবং ঘূর্ণনের শুরু ধনাত্মক $x$-অক্ষ $OX$ থেকে হলে কোণটি **প্রমিত অবস্থানে** আছে।

- **আদিবাহু (initial side):** যে রশ্মি থেকে ঘূর্ণন শুরু, অর্থাৎ $OX$।
- **প্রান্তিকবাহু (terminal side):** ঘূর্ণন শেষে রশ্মিটি যেখানে থামে, অর্থাৎ ছবির $OA$। একে **প্রান্তিক রশ্মি**-ও বলা হয়।

ঘড়ির কাঁটার বিপরীত দিকে (anticlockwise) ঘুরলে $\theta$ ধনাত্মক, ঘড়ির কাঁটার দিকে ঘুরলে ঋণাত্মক। $\theta$ এখানে ত্রিকোণমিতিক কোণ, তাই এর মান কোনো নির্দিষ্ট সীমায় আটকে নেই।
:::

প্রান্তিকবাহু $OA$-এর উপর $O$ ছাড়া যেকোনো বিন্দু $P(x,y)$ নাও। $P$ কোনো অক্ষের উপর না থাকলে $P$ থেকে $x$-অক্ষের উপর $PQ$ লম্ব টানো। সমকোণী $\triangle OPQ$-এর দুই বাহুর দৈর্ঘ্য $\lvert x\rvert$ ও $\lvert y\rvert$, তাই

$$r=OP=\sqrt{\lvert x\rvert^2+\lvert y\rvert^2}=\sqrt{x^2+y^2}$$

$P$ অক্ষের উপর থাকলে ত্রিভুজ হয় না, তবু সূত্রটি খাটে। যেমন $P(x,0)$ হলে $r=\sqrt{x^2}=\lvert x\rvert$।

::: fig চিত্র: প্রমিত অবস্থানে $\theta$ কোণ, প্রান্তিকবাহু দ্বিতীয় চতুর্ভাগে
<svg viewBox="0 0 400 320" width="380" class="anim">
<line x1="30" y1="170" x2="355" y2="170" class="axis arrow2"/>
<line x1="190" y1="300" x2="190" y2="15" class="axis arrow2"/>
<text x="367" y="175" class="lbl" text-anchor="middle">X</text>
<text x="17" y="175" class="lbl" text-anchor="middle">X′</text>
<text x="203" y="19" class="lbl" text-anchor="middle">Y</text>
<text x="205" y="302" class="lbl" text-anchor="middle">Y′</text>
<line x1="190" y1="170" x2="330" y2="170" pathLength="1" class="draw s1 sA thick"/>
<text x="285" y="192" class="bn tA s1" text-anchor="middle">আদিবাহু</text>
<path d="M 224 170 A 34 34 0 0 0 172 141.2" pathLength="1" class="draw arrow arc s2"/>
<text x="226" y="140" class="lbl s2" text-anchor="middle">θ</text>
<line x1="190" y1="170" x2="70.3" y2="17" class="s3 hl arrow"/>
<text x="57.3" y="19" class="lbl s3" text-anchor="middle">A</text>
<text x="86.3" y="25" class="bn tB s3" text-anchor="start">প্রান্তিকবাহু</text>
<circle cx="100" cy="55" r="3" class="dot s4"/>
<text x="90" y="59" class="lbl s4" text-anchor="end">P(x, y)</text>
<line x1="100" y1="55" x2="100" y2="170" class="s5 dash aux"/>
<path d="M 111 170 v -11 h -11" class="thin s5"/>
<text x="100" y="190" class="lbl s5" text-anchor="middle">Q</text>
<text x="90" y="122.5" class="lbl s5" text-anchor="end">|y|</text>
<text x="145" y="190" class="lbl s5" text-anchor="middle">|x|</text>
<text x="155" y="108.5" class="lbl s6" text-anchor="start">r</text>
<text x="203" y="189" class="lbl" text-anchor="middle">O</text>
</svg>
:::

::: formula যেকোনো কোণের ছয়টি অনুপাত
$P(x,y)$ প্রান্তিকবাহুর উপর মূলবিন্দু ছাড়া যেকোনো বিন্দু এবং $r=\sqrt{x^2+y^2}$ হলে

$$\begin{aligned}
\sin\theta&=\frac{y}{r} &\qquad \cosec\theta&=\frac{r}{y}\quad[y\neq0]\\[9pt]
\cos\theta&=\frac{x}{r} &\qquad \sec\theta&=\frac{r}{x}\quad[x\neq0]\\[9pt]
\tan\theta&=\frac{y}{x}\quad[x\neq0] &\qquad \cot\theta&=\frac{x}{y}\quad[y\neq0]
\end{aligned}$$
:::

::: warn
$x$ ও $y$ বসাতে হয় **চিহ্নসহ**, কিন্তু $r$ দূরত্ব বলে সবসময় **ধনাত্মক**। $(-3)^2=9$, $-9$ নয়; $r$ বের করতে এই ভুলটি প্রায়ই হয়।
:::

::: example উদাহরণ: প্রান্তিকবাহুর একটি বিন্দু জানা থাকলে
প্রমিত অবস্থানে $\theta$ কোণের প্রান্তিকবাহু $P(-3,4)$ বিন্দু দিয়ে যায়। $\theta$ কোণের ছয়টি অনুপাত নির্ণয় করো।

::: sol
এখানে $x=-3,\ y=4$।

$$r=\sqrt{(-3)^2+4^2}=\sqrt{9+16}=5$$

::: fig চিত্র: $P(-3,4)$ বিন্দুর জন্য $r=5$
<svg viewBox="0 0 290 212" width="300" class="anim">
<line x1="36" y1="10" x2="36" y2="170" class="grid"/>
<line x1="62" y1="10" x2="62" y2="170" class="grid"/>
<line x1="88" y1="10" x2="88" y2="170" class="grid"/>
<line x1="114" y1="10" x2="114" y2="170" class="grid"/>
<line x1="140" y1="10" x2="140" y2="170" class="grid"/>
<line x1="166" y1="10" x2="166" y2="170" class="grid"/>
<line x1="192" y1="10" x2="192" y2="170" class="grid"/>
<line x1="218" y1="10" x2="218" y2="170" class="grid"/>
<line x1="20" y1="166" x2="240" y2="166" class="grid"/>
<line x1="20" y1="140" x2="240" y2="140" class="grid"/>
<line x1="20" y1="114" x2="240" y2="114" class="grid"/>
<line x1="20" y1="88" x2="240" y2="88" class="grid"/>
<line x1="20" y1="62" x2="240" y2="62" class="grid"/>
<line x1="20" y1="36" x2="240" y2="36" class="grid"/>
<line x1="22" y1="140" x2="255" y2="140" class="axis arrow2"/>
<line x1="140" y1="188" x2="140" y2="12" class="axis arrow2"/>
<text x="267" y="145" class="lbl" text-anchor="middle">X</text>
<text x="9" y="145" class="lbl" text-anchor="middle">X′</text>
<text x="153" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="155" y="190" class="lbl" text-anchor="middle">Y′</text>
<line x1="140" y1="140" x2="62" y2="36" pathLength="1" class="draw s1 sC thick"/>
<circle cx="62" cy="36" r="3" class="dot s1"/>
<text x="52" y="26" class="num s1" text-anchor="middle">P(−3, 4)</text>
<line x1="62" y1="36" x2="62" y2="140" pathLength="1" class="draw s2 sB"/>
<line x1="62" y1="140" x2="140" y2="140" pathLength="1" class="draw s2 sA thick"/>
<path d="M 73 140 v -11 h -11" class="thin s2"/>
<text x="54" y="93" class="num tB s2" text-anchor="end">4</text>
<text x="101" y="158" class="num tA s2" text-anchor="middle">3</text>
<text x="109" y="84" class="num tC s3" text-anchor="start">5</text>
<path d="M 162 140 A 22 22 0 0 0 126.8 122.4" pathLength="1" class="draw arc s3"/>
<text x="167" y="126" class="lbl s3" text-anchor="middle">θ</text>
<text x="150" y="157" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$$\sin\theta=\frac yr=\frac45 \qquad \cos\theta=\frac xr=-\frac35 \qquad \tan\theta=\frac yx=-\frac43$$
$$\cosec\theta=\frac ry=\frac54 \qquad \sec\theta=\frac rx=-\frac53 \qquad \cot\theta=\frac xy=-\frac34$$

$\theta$ দ্বিতীয় চতুর্ভাগের কোণ। $x$ ঋণাত্মক বলেই $\cos\theta$, $\sec\theta$, $\tan\theta$ ও $\cot\theta$ ঋণাত্মক হয়েছে।
:::
:::

#### লক্ষণীয় ১: কোন অনুপাত কখন নেই

$P$ ও $O$ ভিন্ন বিন্দু, তাই $r>0$। $\sin\theta=\dfrac yr$ ও $\cos\theta=\dfrac xr$-এর হর কখনো শূন্য হয় না, অর্থাৎ **যেকোনো কোণের $\sin$ ও $\cos$ আছে**। বাকি চারটির হরে $x$ বা $y$ থাকে, যা অক্ষের উপর শূন্য হয়ে যায়। শূন্য দিয়ে ভাগ করা যায় না বলে সেখানে অনুপাতটি সংজ্ঞায়িত নয়।

::: fig চিত্র: প্রান্তিকবাহু অক্ষের উপর থাকলে $P$ বিন্দুর স্থানাঙ্ক
<svg viewBox="0 0 500 255" width="480" class="anim">
<line x1="35" y1="110" x2="205" y2="110" class="axis arrow2"/>
<line x1="120" y1="190" x2="120" y2="25" class="axis arrow2"/>
<text x="217" y="115" class="lbl" text-anchor="middle">X</text>
<text x="22" y="115" class="lbl" text-anchor="middle">X′</text>
<text x="133" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="135" y="192" class="lbl" text-anchor="middle">Y′</text>
<line x1="120" y1="110" x2="182" y2="110" pathLength="1" class="draw s1 hl thick"/>
<circle cx="182" cy="110" r="3" class="dot s1"/>
<text x="170" y="98" class="num s1" text-anchor="middle">(r, 0)</text>
<line x1="120" y1="110" x2="58" y2="110" pathLength="1" class="draw s2 aux thick"/>
<circle cx="58" cy="110" r="3" class="dot s2"/>
<text x="70" y="98" class="num s2" text-anchor="middle">(−r, 0)</text>
<text x="120" y="222" class="bn b" text-anchor="middle">x-অক্ষের উপর: y = 0</text>
<text x="120" y="243" class="bn small" text-anchor="middle">cosec θ, cot θ নেই</text>
<line x1="290" y1="110" x2="460" y2="110" class="axis arrow2"/>
<line x1="375" y1="190" x2="375" y2="25" class="axis arrow2"/>
<text x="472" y="115" class="lbl" text-anchor="middle">X</text>
<text x="277" y="115" class="lbl" text-anchor="middle">X′</text>
<text x="388" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="390" y="192" class="lbl" text-anchor="middle">Y′</text>
<line x1="375" y1="110" x2="375" y2="55" pathLength="1" class="draw s3 hl thick"/>
<circle cx="375" cy="55" r="3" class="dot s3"/>
<text x="385" y="60" class="num s3" text-anchor="start">(0, r)</text>
<line x1="375" y1="110" x2="375" y2="165" pathLength="1" class="draw s4 aux thick"/>
<circle cx="375" cy="165" r="3" class="dot s4"/>
<text x="385" y="158" class="num s4" text-anchor="start">(0, −r)</text>
<text x="375" y="222" class="bn b" text-anchor="middle">y-অক্ষের উপর: x = 0</text>
<text x="375" y="243" class="bn small" text-anchor="middle">sec θ, tan θ নেই</text>
</svg>
:::

::: compare প্রান্তিকবাহু অক্ষের উপর থাকলে
| বিষয় | $x$-অক্ষের উপর | $y$-অক্ষের উপর |
|---|---|---|
| কোন কোণে | $0^\circ,\ 180^\circ,\ 360^\circ,\ldots$ | $90^\circ,\ 270^\circ,\ldots$ |
| কে শূন্য | $y=0$ | $x=0$ |
| সংজ্ঞায়িত নয় | $\cosec\theta,\ \cot\theta$ | $\sec\theta,\ \tan\theta$ |
| সংজ্ঞায়িত | $\sin\theta,\ \cos\theta,\ \tan\theta,\ \sec\theta$ | $\sin\theta,\ \cos\theta,\ \cot\theta,\ \cosec\theta$ |
:::

::: example উদাহরণ: প্রান্তিকবাহু $y$-অক্ষের উপর
$\theta=270^\circ$ কোণের ছয়টি অনুপাতের কোনগুলো আছে? মান কত?

::: sol
$270^\circ$ ঘুরলে রশ্মিটি ঋণাত্মক $y$-অক্ষের উপর আসে। তার উপর $P(0,-2)$ বিন্দু নিই। তাহলে $x=0,\ y=-2$ এবং $r=\sqrt{0^2+(-2)^2}=2$।

$$\sin270^\circ=\frac{-2}{2}=-1 \qquad \cos270^\circ=\frac02=0$$
$$\cosec270^\circ=\frac{2}{-2}=-1 \qquad \cot270^\circ=\frac{0}{-2}=0$$

$\tan270^\circ=\dfrac yx$ ও $\sec270^\circ=\dfrac rx$-এর হর $x=0$, তাই এ দুটি **সংজ্ঞায়িত নয়**।
:::
:::

::: warn
$\dfrac{0}{-2}=0$, এর মান আছে। কিন্তু $\dfrac{-2}{0}$ সংজ্ঞায়িত নয়। লব শূন্য আর হর শূন্য এক কথা নয়।
:::

#### লক্ষণীয় ২: বিন্দু বদলালে কি মান বদলায়?

সংজ্ঞায় বলা হয়েছে প্রান্তিকবাহুর *যেকোনো* বিন্দু নেওয়া যায়। ভিন্ন বিন্দু নিলেও যে একই মান আসবে, তা প্রমাণ করা দরকার।

::: fig চিত্র: প্রান্তিকবাহুর উপর দুটি বিন্দু $P$ ও $P_1$ (বামে প্রথম চতুর্ভাগ, ডানে তৃতীয় চতুর্ভাগ)
<svg viewBox="0 0 560 260" width="540" class="anim">
<line x1="60" y1="170" x2="250" y2="170" class="axis arrow2"/>
<line x1="110" y1="220" x2="110" y2="30" class="axis arrow2"/>
<text x="262" y="175" class="lbl" text-anchor="middle">X</text>
<text x="47" y="175" class="lbl" text-anchor="middle">X′</text>
<text x="123" y="34" class="lbl" text-anchor="middle">Y</text>
<text x="125" y="222" class="lbl" text-anchor="middle">Y′</text>
<line x1="110" y1="170" x2="232.6" y2="59.6" class="s1 arrow"/>
<text x="244.6" y="59.6" class="lbl s1" text-anchor="middle">A</text>
<path d="M 136 170 A 26 26 0 0 0 129.3 152.6" pathLength="1" class="draw arc s1"/>
<text x="148" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="173.2" cy="113.1" r="3" class="dot s2"/>
<line x1="173.2" y1="113.1" x2="173.2" y2="170" pathLength="1" class="draw s2 sA thick"/>
<circle cx="211.8" cy="78.3" r="3" class="dot s3"/>
<line x1="211.8" y1="78.3" x2="211.8" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 165.2 170 v -8 h 8" class="thin s2"/>
<path d="M 203.8 170 v -8 h 8" class="thin s3"/>
<text x="173.2" y="189" class="lbl tA s2" text-anchor="middle">M</text>
<text x="211.8" y="189" class="lbl tB s3" text-anchor="middle">M<tspan dy="4" font-size="11">1</tspan></text>
<text x="164.2" y="106.1" class="lbl tA s2" text-anchor="end">P(x, y)</text>
<text x="202.8" y="69.3" class="lbl tB s3" text-anchor="end">P<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">(x</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">, y</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">)</tspan></text>
<text x="99" y="187" class="lbl" text-anchor="middle">O</text>
<line x1="300" y1="85" x2="510" y2="85" class="axis arrow2"/>
<line x1="445" y1="225" x2="445" y2="25" class="axis arrow2"/>
<text x="522" y="90" class="lbl" text-anchor="middle">X</text>
<text x="287" y="90" class="lbl" text-anchor="middle">X′</text>
<text x="458" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="460" y="227" class="lbl" text-anchor="middle">Y′</text>
<line x1="445" y1="85" x2="322.4" y2="195.4" class="s1 arrow"/>
<text x="310.4" y="203.4" class="lbl s1" text-anchor="middle">A</text>
<path d="M 471 85 A 26 26 0 1 0 425.7 102.4" pathLength="1" class="draw arc s1"/>
<text x="473" y="63" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="381.8" cy="141.9" r="3" class="dot s2"/>
<line x1="381.8" y1="141.9" x2="381.8" y2="85" pathLength="1" class="draw s2 sA thick"/>
<circle cx="343.2" cy="176.7" r="3" class="dot s3"/>
<line x1="343.2" y1="176.7" x2="343.2" y2="85" pathLength="1" class="draw s3 sB thick"/>
<path d="M 389.8 85 v 8 h -8" class="thin s2"/>
<path d="M 351.2 85 v 8 h -8" class="thin s3"/>
<text x="381.8" y="76" class="lbl tA s2" text-anchor="middle">M</text>
<text x="343.2" y="76" class="lbl tB s3" text-anchor="middle">M<tspan dy="4" font-size="11">1</tspan></text>
<text x="390.8" y="155.9" class="lbl tA s2" text-anchor="start">P(x, y)</text>
<text x="352.2" y="190.7" class="lbl tB s3" text-anchor="start">P<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">(x</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">, y</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">)</tspan></text>
<text x="458" y="102" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $\theta$ কোণের প্রান্তিকবাহু $OA$-এর উপর $P(x,y)$ ও $P_1(x_1,y_1)$ দুটি বিন্দু, কোনোটিই অক্ষের উপর নয়; $OP=r$, $OP_1=r_1$। দেখাতে হবে, দুটি বিন্দু থেকেই অনুপাতের মান একই।

**অঙ্কন:** $x$-অক্ষের উপর $PM$ ও $P_1M_1$ লম্ব আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OPM$ ও $\triangle OP_1M_1$-এ $\angle OMP=\angle OM_1P_1=90^\circ$ | অঙ্কন অনুসারে |
| ২. $\angle POM=\angle P_1OM_1$ | একই কোণ |
| ৩. $\triangle OPM\sim\triangle OP_1M_1$ | দুটি কোণ সমান |
| ৪. $\dfrac{\lvert x\rvert}{\lvert x_1\rvert}=\dfrac{\lvert y\rvert}{\lvert y_1\rvert}=\dfrac{r}{r_1}$ | সদৃশ ত্রিভুজের অনুরূপ বাহু সমানুপাতিক |
| ৫. $\dfrac{x}{x_1}=\dfrac{y}{y_1}=\dfrac{r}{r_1}$ | $P$ ও $P_1$ একই চতুর্ভাগে, তাই $x,x_1$ একই চিহ্নের এবং $y,y_1$ একই চিহ্নের |
| ৬. $\dfrac{x}{r}=\dfrac{x_1}{r_1}$ এবং $\dfrac{y}{r}=\dfrac{y_1}{r_1}$ | ৫ নম্বর ধাপ সাজিয়ে লিখে |

সুতরাং

$$\sin\theta=\frac yr=\frac{y_1}{r_1},\qquad \cos\theta=\frac xr=\frac{x_1}{r_1},\qquad \tan\theta=\frac yx=\frac{y_1}{x_1}$$

বাকি তিনটি অনুপাতেও একই কথা খাটে। **(দেখানো হলো)**

প্রান্তিকবাহু কোনো অক্ষের উপর থাকলে ত্রিভুজ হয় না। তখন $x$ বা $y$ শূন্য এবং অপরটি $r$ বা $-r$, তাই মান এমনিতেই বিন্দুর উপর নির্ভর করে না।

::: formula সিদ্ধান্ত
ত্রিকোণমিতিক অনুপাতের মান শুধু $\theta$ কোণের উপর নির্ভর করে; প্রান্তিকবাহুর উপর কোন বিন্দু $P$ নেওয়া হলো তার উপর নির্ভর করে না।
:::

সংখ্যা দিয়ে মিলিয়ে দেখো। $(-3,-4)$ ও $(-6,-8)$ তৃতীয় চতুর্ভাগের একই প্রান্তিকবাহুর দুটি বিন্দু।

| বিন্দু | $r$ | $\sin\theta$ | $\cos\theta$ | $\tan\theta$ |
|---|---|---|---|---|
| $(-3,-4)$ | $5$ | $-\dfrac45$ | $-\dfrac35$ | $\dfrac43$ |
| $(-6,-8)$ | $10$ | $-\dfrac{8}{10}=-\dfrac45$ | $-\dfrac{6}{10}=-\dfrac35$ | $\dfrac86=\dfrac43$ |

::: tip
যে বিন্দু নিলে হিসাব সহজ হয় সেটিই নাও। প্রান্তিকবাহু অক্ষের উপর থাকলে $r=1$ নেওয়া সবচেয়ে সুবিধার, যেমন $(0,1)$ বা $(-1,0)$।
:::

#### লক্ষণীয় ৩: সূক্ষ্মকোণে দুই সংজ্ঞা একই

$\theta$ সূক্ষ্মকোণ হলে প্রান্তিকবাহু প্রথম চতুর্ভাগে থাকে, তাই $x$ ও $y$ দুটিই ধনাত্মক।

::: fig চিত্র: সূক্ষ্মকোণে ভূমি $=x$, লম্ব $=y$, অতিভুজ $=r$
<svg viewBox="0 0 300 215" width="290" class="anim">
<polygon points="60,170 210,170 210,60" class="fillA s4"/>
<line x1="30" y1="170" x2="265" y2="170" class="axis arrow2"/>
<line x1="60" y1="198" x2="60" y2="35" class="axis arrow2"/>
<text x="277" y="175" class="lbl" text-anchor="middle">X</text>
<text x="73" y="39" class="lbl" text-anchor="middle">Y</text>
<line x1="60" y1="170" x2="250.5" y2="30.3" class="s1 arrow"/>
<text x="262" y="34" class="lbl s1" text-anchor="middle">A</text>
<path d="M 92 170 A 32 32 0 0 0 85.8 151.1" pathLength="1" class="draw arc s1"/>
<text x="103" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="210" cy="60" r="3" class="dot s2"/>
<text x="204" y="50" class="lbl s2" text-anchor="end">P(x, y)</text>
<line x1="210" y1="60" x2="210" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 199 170 v -11 h 11" class="thin s3"/>
<text x="210" y="189" class="lbl s3" text-anchor="middle">M</text>
<text x="219" y="120" class="lbl tB s3" text-anchor="start">y</text>
<text x="135" y="189" class="lbl tA s3" text-anchor="middle">x</text>
<text x="128" y="106" class="lbl tC s3" text-anchor="end">r</text>
<text x="48" y="188" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$\triangle OPM$-এ ভূমি $OM=x$, লম্ব $PM=y$, অতিভুজ $OP=r$। তাই যেমন

$$\sin\theta=\frac{\text{লম্ব}}{\text{অতিভুজ}}=\frac{PM}{OP}=\frac yr$$

অর্থাৎ (ক) অংশের ত্রিভুজের সংজ্ঞা আর (খ) অংশের স্থানাঙ্কের সংজ্ঞা একই মান দেয়। নতুন সংজ্ঞাটি পুরোনোটিকে বাতিল করে না, সব কোণের জন্য বাড়িয়ে নেয়।
