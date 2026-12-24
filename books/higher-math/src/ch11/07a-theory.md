## ১১.৪ সরলরেখার ঢাল

এতক্ষণ বিন্দু নিয়ে কাজ করেছ: দূরত্ব আর ক্ষেত্রফল। এবার পুরো একটি **সরলরেখা** নিয়ে কাজ। প্রথম প্রশ্ন: রেখাটি কতটা হেলে আছে? সেই হেলানোর মাপই **ঢাল (gradient বা slope)**।

::: cards বাকি অধ্যায়ের রূপরেখা
- **ঢাল**
  দুটি বিন্দু জানা থাকলে রেখা কতটা ও কোন দিকে হেলে আছে, তা একটি সংখ্যা দিয়ে বলা।
- **রেখার সমীকরণ**
  ঢাল কাজে লাগিয়ে রেখাটিকে $x$ ও $y$ এর সমীকরণে লেখা।
- **ছেদবিন্দু**
  দুটি রেখার সমীকরণ একসঙ্গে সমাধান করে মিলনবিন্দু বের করা।
- **তিন রেখার ত্রিভুজ**
  তিনটি ছেদবিন্দুকে শীর্ষ ধরে ত্রিভুজ নিয়ে কাজ করা।
:::

### বীজগণিত আর জ্যামিতির যোগসূত্র

::: concept সমীকরণ মানে রেখা, সমাধান মানে ছেদবিন্দু
$x+y=5$ সমীকরণকে সিদ্ধ করে এমন বিন্দু অনেক: $(0,5)$, $(1,4)$, $(3,2)$, $(5,0)$ …। বিন্দুগুলো ছক কাগজে বসালে সবগুলো একটি সরলরেখায় পড়ে।

এবার $x-y=1$ রেখাটিও আঁকো। যে বিন্দু **দুটি রেখাতেই** আছে, তার স্থানাঙ্ক **দুটি সমীকরণকেই** সিদ্ধ করে। অর্থাৎ ছেদবিন্দুটিই সমীকরণ দুটির সাধারণ সমাধান।
:::

::: formula সমীকরণ, রেখা ও ছেদবিন্দু
- $x$ ও $y$ দুই চলকের একঘাত সমীকরণ একটি **সরলরেখা** নির্দেশ করে।
- দুটি রেখা পরস্পরকে ছেদ করলে তাদের সমীকরণের **সাধারণ সমাধান** $(x,y)$ হলো রেখা দুটির **ছেদবিন্দু**।
:::

::: fig চিত্র: $x+y=5$ ও $x-y=1$ রেখার ছেদবিন্দু $(3,2)$
<svg viewBox="0 0 268 268" width="268" class="anim">
<line x1="29" y1="239" x2="29" y2="29" class="grid"/>
<line x1="59" y1="239" x2="59" y2="29" class="grid"/>
<line x1="89" y1="239" x2="89" y2="29" class="grid"/>
<line x1="119" y1="239" x2="119" y2="29" class="grid"/>
<line x1="149" y1="239" x2="149" y2="29" class="grid"/>
<line x1="179" y1="239" x2="179" y2="29" class="grid"/>
<line x1="209" y1="239" x2="209" y2="29" class="grid"/>
<line x1="239" y1="239" x2="239" y2="29" class="grid"/>
<line x1="29" y1="239" x2="239" y2="239" class="grid"/>
<line x1="29" y1="209" x2="239" y2="209" class="grid"/>
<line x1="29" y1="179" x2="239" y2="179" class="grid"/>
<line x1="29" y1="149" x2="239" y2="149" class="grid"/>
<line x1="29" y1="119" x2="239" y2="119" class="grid"/>
<line x1="29" y1="89" x2="239" y2="89" class="grid"/>
<line x1="29" y1="59" x2="239" y2="59" class="grid"/>
<line x1="29" y1="29" x2="239" y2="29" class="grid"/>
<line x1="21" y1="209" x2="247" y2="209" class="axis arrow2"/>
<line x1="59" y1="247" x2="59" y2="21" class="axis arrow2"/>
<text x="257" y="214" class="lbl" text-anchor="middle">X</text>
<text x="13" y="214" class="lbl" text-anchor="middle">X′</text>
<text x="46" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="45" y="247" class="lbl" text-anchor="middle">Y′</text>
<text x="53" y="223" class="lbl" text-anchor="end">O</text>
<text x="89" y="223" class="num small" text-anchor="middle">1</text>
<text x="119" y="223" class="num small" text-anchor="middle">2</text>
<text x="149" y="223" class="num small" text-anchor="middle">3</text>
<text x="179" y="223" class="num small" text-anchor="middle">4</text>
<text x="209" y="223" class="num small" text-anchor="middle">5</text>
<text x="54" y="183" class="num small" text-anchor="end">1</text>
<text x="54" y="153" class="num small" text-anchor="end">2</text>
<text x="54" y="123" class="num small" text-anchor="end">3</text>
<text x="54" y="93" class="num small" text-anchor="end">4</text>
<text x="54" y="63" class="num small" text-anchor="end">5</text>
<line x1="41" y1="41" x2="233" y2="233" pathLength="1" class="draw aux thick s1"/>
<line x1="68" y1="230" x2="236" y2="62" pathLength="1" class="draw hl thick s2"/>
<text x="97" y="83" class="num b tA s1" text-anchor="start">x + y = 5</text>
<text x="189" y="124" class="num b tB s2" text-anchor="start">x − y = 1</text>
<circle cx="149" cy="149" r="3.4" class="dot s3"/>
<text x="163" y="154" class="num b s3" text-anchor="start">(3, 2)</text>
</svg>
:::

যোগ করে মেলাও: $(x+y)+(x-y)=5+1$, অর্থাৎ $2x=6$, $x=3$ এবং $y=5-3=2$। চিত্রের ছেদবিন্দুর সঙ্গে মিলে গেল।

### ঢালের ধারণা: কত হাঁটলে কত ওঠা

::: concept পাহাড়ি পথে হাঁটা
ধরো দুটি পথ আছে। প্রথমটিতে সামনে $4$ মিটার এগোলে $1$ মিটার ওপরে ওঠা যায়, দ্বিতীয়টিতে সামনে $4$ মিটার এগোলে $4$ মিটার ওঠা যায়। দ্বিতীয় পথটি বেশি খাড়া।

তুলনার সহজ উপায়, **ওঠাকে হাঁটা দিয়ে ভাগ করা**: প্রথম পথে $\dfrac14$, দ্বিতীয় পথে $\dfrac44=1$। এই ভাগফলটিই ঢাল। ঢাল বলে দেয়, ডান দিকে $1$ একক এগোলে রেখা কত একক ওঠে বা নামে।
:::

এবার ছক কাগজে $A(2,3)$ ও $B(6,7)$ বিন্দু দিয়ে যাওয়া রেখাটি দেখো। $A$ থেকে $B$ তে যেতে প্রথমে ডানে হাঁটি, তারপর সোজা ওপরে উঠি।

::: fig চিত্র: $A(2,3)$ থেকে $B(6,7)$: হাঁটা $4$, ওঠা $4$, ঢাল $1$
<svg viewBox="0 0 358 328" width="358" class="anim">
<line x1="29" y1="299" x2="29" y2="29" class="grid"/>
<line x1="59" y1="299" x2="59" y2="29" class="grid"/>
<line x1="89" y1="299" x2="89" y2="29" class="grid"/>
<line x1="119" y1="299" x2="119" y2="29" class="grid"/>
<line x1="149" y1="299" x2="149" y2="29" class="grid"/>
<line x1="179" y1="299" x2="179" y2="29" class="grid"/>
<line x1="209" y1="299" x2="209" y2="29" class="grid"/>
<line x1="239" y1="299" x2="239" y2="29" class="grid"/>
<line x1="269" y1="299" x2="269" y2="29" class="grid"/>
<line x1="299" y1="299" x2="299" y2="29" class="grid"/>
<line x1="329" y1="299" x2="329" y2="29" class="grid"/>
<line x1="29" y1="299" x2="329" y2="299" class="grid"/>
<line x1="29" y1="269" x2="329" y2="269" class="grid"/>
<line x1="29" y1="239" x2="329" y2="239" class="grid"/>
<line x1="29" y1="209" x2="329" y2="209" class="grid"/>
<line x1="29" y1="179" x2="329" y2="179" class="grid"/>
<line x1="29" y1="149" x2="329" y2="149" class="grid"/>
<line x1="29" y1="119" x2="329" y2="119" class="grid"/>
<line x1="29" y1="89" x2="329" y2="89" class="grid"/>
<line x1="29" y1="59" x2="329" y2="59" class="grid"/>
<line x1="29" y1="29" x2="329" y2="29" class="grid"/>
<line x1="21" y1="269" x2="337" y2="269" class="axis arrow2"/>
<line x1="89" y1="307" x2="89" y2="21" class="axis arrow2"/>
<text x="347" y="274" class="lbl" text-anchor="middle">X</text>
<text x="13" y="274" class="lbl" text-anchor="middle">X′</text>
<text x="76" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="75" y="307" class="lbl" text-anchor="middle">Y′</text>
<text x="83" y="283" class="lbl" text-anchor="end">O</text>
<text x="119" y="283" class="num small" text-anchor="middle">1</text>
<text x="149" y="283" class="num small" text-anchor="middle">2</text>
<text x="179" y="283" class="num small" text-anchor="middle">3</text>
<text x="209" y="283" class="num small" text-anchor="middle">4</text>
<text x="239" y="283" class="num small" text-anchor="middle">5</text>
<text x="269" y="283" class="num small" text-anchor="middle">6</text>
<text x="299" y="283" class="num small" text-anchor="middle">7</text>
<text x="84" y="243" class="num small" text-anchor="end">1</text>
<text x="84" y="213" class="num small" text-anchor="end">2</text>
<text x="84" y="183" class="num small" text-anchor="end">3</text>
<text x="84" y="153" class="num small" text-anchor="end">4</text>
<text x="84" y="123" class="num small" text-anchor="end">5</text>
<text x="84" y="93" class="num small" text-anchor="end">6</text>
<text x="84" y="63" class="num small" text-anchor="end">7</text>
<polygon points="149,179 269,179 269,59" class="fillB nostroke s5"/>
<line x1="38" y1="290" x2="293" y2="35" pathLength="1" class="draw aux thick s2"/>
<line x1="149" y1="179" x2="269" y2="179" pathLength="1" class="draw hl s3"/>
<line x1="269" y1="179" x2="269" y2="59" pathLength="1" class="draw sC s4"/>
<path d="M 260 179 v -9 h 9" class="thin s4"/>
<circle cx="149" cy="179" r="3.4" class="dot s1"/>
<text x="140" y="173" class="num b s1" text-anchor="end">A(2, 3)</text>
<circle cx="269" cy="59" r="3.4" class="dot s1"/>
<text x="259" y="54" class="num b s1" text-anchor="end">B(6, 7)</text>
<text x="209" y="198" class="bn tB s3" text-anchor="middle">হাঁটা (run) = 4</text>
<text x="277" y="116" class="bn tC s4" text-anchor="start">ওঠা (rise)</text>
<text x="277" y="135" class="num b tC s4" text-anchor="start">= 4</text>
<path d="M 179 179 A 30 30 0 0 0 170.2 157.8" class="arc s5"/>
<text x="189.7" y="167.2" class="lbl tB s5" text-anchor="middle">θ</text>
<path d="M 85 269 A 26 26 0 0 0 77.4 250.6" class="arc s5"/>
<text x="96" y="258.7" class="lbl tB s5" text-anchor="middle">θ</text>
</svg>
:::

$$\begin{aligned}
\text{ওঠা (rise)} &= y \text{ স্থানাঙ্কের পরিবর্তন} = 7-3 = 4 \\
\text{হাঁটা (run)} &= x \text{ স্থানাঙ্কের পরিবর্তন} = 6-2 = 4 \\
\therefore\ m &= \frac{\text{ওঠা}}{\text{হাঁটা}} = \frac44 = 1
\end{aligned}$$

::: formula ঢালের সূত্র
$A(x_1,y_1)$ ও $B(x_2,y_2)$ বিন্দুগামী সরলরেখার ঢাল $m$ হলে
$$m=\frac{y_2-y_1}{x_2-x_1}=\frac{\text{rise}}{\text{run}}=\frac{\text{ওঠা}}{\text{হাঁটা}}, \qquad x_1\neq x_2$$
:::

::: concept রেখার যেকোনো দুটি বিন্দু নিলেই চলে
ওপরের রেখাতেই $(4,5)$ বিন্দুটি আছে। $A(2,3)$ আর $(4,5)$ নিলে ঢাল $\dfrac{5-3}{4-2}=\dfrac22=1$, একই মান। বিন্দু কাছে নিলে ওঠা আর হাঁটা একই অনুপাতে কমে (ত্রিভুজ দুটি সদৃশ), তাই ভাগফল বদলায় না। এ কারণেই ঢাল বিন্দুর নয়, **রেখার** বৈশিষ্ট্য।
:::

::: formula বিন্দুর ক্রম উল্টালেও ঢাল একই
$$m=\frac{y_2-y_1}{x_2-x_1}=\frac{y_1-y_2}{x_1-x_2}, \qquad x_1\neq x_2$$
**কেন:** দ্বিতীয় ভগ্নাংশের লব ও হর দুটিই প্রথমটির লব ও হরের $(-1)$ গুণ। লব ও হর থেকে $(-1)$ কেটে গেলে মান একই থাকে।
:::

::: warn ওপরে-নিচে একই ক্রম রাখো
লবে $y_2-y_1$ লিখলে হরেও $x_2-x_1$ লিখতে হবে। $\dfrac{y_2-y_1}{x_1-x_2}$ লিখলে চিহ্ন উল্টে যায়: $A(2,3)$, $B(6,7)$ এর জন্য পাবে $\dfrac{7-3}{2-6}=-1$, যা ভুল।

আরেকটি ভুল হলো $\dfrac{x_2-x_1}{y_2-y_1}$ লেখা। মনে রাখো, **$y$ এর পরিবর্তন ওপরে**।
:::

::: steps দুটি বিন্দু থেকে ঢাল বের করার ধাপ
1. **নাম দাও:** একটি বিন্দুকে $(x_1,y_1)$, অন্যটিকে $(x_2,y_2)$ ধরো।
2. **হর দেখো:** $x_1=x_2$ হলে থামো। রেখাটি খাড়া, ঢাল নেই।
3. **ভাগ করো:** $m=\dfrac{y_2-y_1}{x_2-x_1}$ এ মান বসাও; ঋণাত্মক সংখ্যা বন্ধনীতে লেখো।
4. **চিহ্ন মেলাও:** $m$ এর চিহ্ন দেখে রেখা উঠছে না নামছে, ছবির সঙ্গে মিলিয়ে নাও।
:::

### ঢাল ও কোণের সম্পর্ক: $m=\tan\theta$

রেখাটি $x$ অক্ষের **ধনাত্মক দিকের** সঙ্গে যে কোণ করে, তাকে $\theta$ বলি। কোণটি মাপা হয় $x$ অক্ষের ডান দিক থেকে ঘড়ির কাঁটার বিপরীতে ঘুরে রেখা পর্যন্ত। তাই $0^\circ\leq\theta<180^\circ$।

::: formula ঢাল ও কোণ
কোনো সরলরেখা $x$ অক্ষের ধনাত্মক দিকের সঙ্গে $\theta$ কোণ উৎপন্ন করলে তার ঢাল
$$m=\tan\theta, \qquad \theta\neq 90^\circ$$
:::

::: fig চিত্র: ঢাল ও $\theta$ এর সম্পর্ক: বাঁয়ে সূক্ষ্মকোণ, ডানে স্থূলকোণ
<svg viewBox="0 0 636 256" width="636" class="anim">
<line x1="21" y1="173" x2="277" y2="173" class="axis arrow2"/>
<line x1="91" y1="229" x2="91" y2="21" class="axis arrow2"/>
<text x="287" y="178" class="lbl" text-anchor="middle">X</text>
<text x="13" y="178" class="lbl" text-anchor="middle">X′</text>
<text x="78" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="77" y="229" class="lbl" text-anchor="middle">Y′</text>
<text x="86" y="189" class="lbl" text-anchor="end">O</text>
<line x1="77" y1="211.4" x2="269" y2="57.8" class="aux thick arrow2 s1"/>
<line x1="170.6" y1="136.5" x2="249.8" y2="136.5" class="hl s2"/>
<line x1="249.8" y1="136.5" x2="249.8" y2="73.2" class="sC s3"/>
<path d="M 240.8 136.5 v -9 h 9" class="thin s3"/>
<circle cx="170.6" cy="136.5" r="3.4" class="dot s1"/>
<text x="162.6" y="128.5" class="lbl s1" text-anchor="end">A(x₁, y₁)</text>
<circle cx="249.8" cy="73.2" r="3.4" class="dot s1"/>
<text x="241.8" y="65.2" class="lbl s1" text-anchor="end">B(x₂, y₂)</text>
<text x="254.8" y="150.5" class="lbl s2" text-anchor="start">C</text>
<text x="214.2" y="154.5" class="lbl tB s2" text-anchor="middle">x₂ − x₁</text>
<text x="256.8" y="109.8" class="lbl tC s3" text-anchor="start">y₂ − y₁</text>
<path d="M 147 173 A 22 22 0 0 0 142.2 159.3" class="arc s4"/>
<text x="157.1" y="166.7" class="lbl tB s4" text-anchor="middle">θ</text>
<path d="M 192.6 136.5 A 22 22 0 0 0 187.8 122.8" class="arc s4"/>
<text x="202.7" y="130.3" class="lbl tB s4" text-anchor="middle">θ</text>
<text x="149" y="235" class="bn b tA s1" text-anchor="middle">θ সূক্ষ্মকোণ</text>
<line x1="359" y1="173" x2="615" y2="173" class="axis arrow2"/>
<line x1="487" y1="229" x2="487" y2="21" class="axis arrow2"/>
<text x="625" y="178" class="lbl" text-anchor="middle">X</text>
<text x="351" y="178" class="lbl" text-anchor="middle">X′</text>
<text x="474" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="473" y="229" class="lbl" text-anchor="middle">Y′</text>
<text x="481" y="189" class="lbl" text-anchor="end">O</text>
<line x1="376.6" y1="42.4" x2="587.8" y2="211.4" class="aux thick arrow2 s5"/>
<line x1="508.6" y1="148" x2="410.2" y2="148" class="hl s6"/>
<line x1="410.2" y1="148" x2="410.2" y2="69.3" class="sC s7"/>
<path d="M 419.2 148 v -9 h -9" class="thin s7"/>
<circle cx="508.6" cy="148" r="3.4" class="dot s5"/>
<text x="516.6" y="135" class="lbl s5" text-anchor="start">A(x₁, y₁)</text>
<circle cx="410.2" cy="69.3" r="3.4" class="dot s5"/>
<text x="418.2" y="64.3" class="lbl s5" text-anchor="start">B(x₂, y₂)</text>
<text x="406.2" y="164" class="lbl s6" text-anchor="middle">C</text>
<text x="453.4" y="166" class="lbl tB s6" text-anchor="middle">x₁ − x₂</text>
<text x="404.2" y="113.7" class="lbl tC s7" text-anchor="end">y₂ − y₁</text>
<path d="M 557.8 173 A 18 18 0 0 0 525.7 161.8" class="arc s8"/>
<text x="564.8" y="165" class="lbl tB s8" text-anchor="middle">θ</text>
<path d="M 485.2 129.3 A 30 30 0 0 0 478.6 148" class="arc s8"/>
<text x="475" y="142" class="num small tB s8" text-anchor="end">180° − θ</text>
<text x="535" y="235" class="bn b tB s5" text-anchor="middle">θ স্থূলকোণ</text>
</svg>
:::

**কেন সত্য:** দুই চিত্রেই $AC\parallel x$ অক্ষ এবং $\angle C=90^\circ$।

- **$\theta$ সূক্ষ্মকোণ হলে:** $AC\parallel x$ অক্ষ বলে $\angle BAC=\theta$ (অনুরূপ কোণ)। সমকোণী $\triangle ABC$ থেকে
$$\tan\theta=\frac{\text{বিপরীত বাহু}}{\text{সন্নিহিত বাহু}}=\frac{BC}{AC}=\frac{y_2-y_1}{x_2-x_1}=m$$
- **$\theta$ স্থূলকোণ হলে:** এবার $B$ আছে $A$ এর বাঁয়ে, তাই $AC=x_1-x_2$ এবং $\angle BAC=180^\circ-\theta$। তাহলে
$$\begin{aligned}
\tan(180^\circ-\theta) &= \frac{BC}{AC}=\frac{y_2-y_1}{x_1-x_2} \\
\text{বা, } -\tan\theta &= -\frac{y_2-y_1}{x_2-x_1} && [\tan(180^\circ-\theta)=-\tan\theta] \\
\therefore\ \tan\theta &= \frac{y_2-y_1}{x_2-x_1}=m
\end{aligned}$$

আগের $A(2,3)$, $B(6,7)$ রেখায় $m=1$। তাই $\tan\theta=1=\tan45^\circ$, অর্থাৎ $\theta=45^\circ$, একটি সূক্ষ্মকোণ।

| $\theta$ | $0^\circ$ | $30^\circ$ | $45^\circ$ | $60^\circ$ | $90^\circ$ | $120^\circ$ | $135^\circ$ | $150^\circ$ |
|---|---|---|---|---|---|---|---|---|
| $m=\tan\theta$ | $0$ | $\dfrac{1}{\sqrt3}$ | $1$ | $\sqrt3$ | নেই | $-\sqrt3$ | $-1$ | $-\dfrac{1}{\sqrt3}$ |

::: example নিজে দেখো: ঢাল থেকে কোণ
নিচের বিন্দুদ্বয়গামী রেখা $x$ অক্ষের ধনাত্মক দিকের সঙ্গে কত ডিগ্রি কোণ করে?

(ক) $P(0,1)$ ও $Q(\sqrt3,4)$  (খ) $R(1,4)$ ও $S(4,1)$

::: sol
**(ক)** ঢাল
$$m=\frac{4-1}{\sqrt3-0}=\frac{3}{\sqrt3}=\sqrt3$$
$\therefore\ \tan\theta=\sqrt3=\tan60^\circ$, অর্থাৎ $\theta=60^\circ$।

**(খ)** ঢাল
$$m=\frac{1-4}{4-1}=\frac{-3}{3}=-1$$
ঢাল ঋণাত্মক, তাই $\theta$ স্থূলকোণ। $\tan45^\circ=1$ বলে
$$\tan\theta=-1=-\tan45^\circ=\tan(180^\circ-45^\circ)=\tan135^\circ$$
$\therefore\ \theta=135^\circ$

**উত্তর:** (ক) $60^\circ$, (খ) $135^\circ$
:::
:::
