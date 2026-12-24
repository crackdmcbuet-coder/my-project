## ১২.২ ভেক্টরের যোগ, বিয়োগ, শূন্য ভেক্টর ও যোগের বিধিসমূহ

সংখ্যা যোগ করতে শুধু পরিমাণ লাগে। ভেক্টর যোগ করতে পরিমাণের সঙ্গে দিকও লাগে, তাই ভেক্টরের যোগ আসলে একটি *আঁকার নিয়ম*। এই পরিচ্ছেদে নিয়মটি শিখবে, তারপর দেখবে সংখ্যার যোগের চেনা বিধিগুলো ভেক্টরেও খাটে।

::: tree এই পরিচ্ছেদের মানচিত্র
- **ভেক্টরের যোগ-বিয়োগ**
  - **যোগ** — $\underline{u}+\underline{v}$
    - **ত্রিভুজবিধি** — মাথা থেকে লেজ জুড়ে আঁকা; সব ক্ষেত্রে চলে
    - **সামান্তরিক বিধি** — একই বিন্দু থেকে আঁকা; অসমান্তরাল ভেক্টরে চলে
  - **বিয়োগ** — $\underline{u}-\underline{v}=\underline{u}+(-\underline{v})$
  - **শূন্য ভেক্টর** — $\underline{u}+(-\underline{u})=\underline{0}$
  - **যোগের বিধি** — বিনিময়, সংযোগ, বর্জন
:::

### ভেক্টরের যোগ ও ত্রিভুজবিধি

::: concept পরপর দুটি হাঁটা, একটি মোট সরণ
তুমি $A$ থেকে সোজা হেঁটে $B$-তে গেলে, তারপর $B$ থেকে সোজা হেঁটে $C$-তে গেলে। পথে বাঁক থাকলেও শুরু আর শেষ দেখলে তোমার মোট সরণ হলো $A$ থেকে $C$। দুটি সরণ মিলে যে একটি সরণের কাজ করল, সেটিই তাদের *যোগফল*।
:::

::: formula সংজ্ঞা: দুই ভেক্টরের সমষ্টি
$\underline{u}$ ভেক্টরের প্রান্তবিন্দু থেকে $\underline{v}$ ভেক্টর আঁকো। তখন $\underline{u}$-এর **আদিবিন্দু** থেকে $\underline{v}$-এর **প্রান্তবিন্দু** পর্যন্ত আঁকা ভেক্টরটিই $\underline{u}+\underline{v}$।

অর্থাৎ $\overrightarrow{AB}=\underline{u}$ এবং $\overrightarrow{BC}=\underline{v}$ হলে
$$\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{AC}=\underline{u}+\underline{v}$$
$\overrightarrow{AC}$-কে $\underline{u}$ ও $\underline{v}$-এর **সমষ্টি** বলে।
:::

::: fig চিত্র: ত্রিভুজবিধি — $\underline{u}$-এর মাথা থেকে $\underline{v}$, শুরু থেকে শেষ পর্যন্ত $\underline{u}+\underline{v}$
<svg viewBox="0 0 340 215" width="310" class="anim">
<polygon points="50,180 230,180 290,50" class="fillA nostroke s3"/>
<line x1="50" y1="180" x2="230" y2="180" class="sA thick arrow s1"/>
<text x="140" y="201" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="230" y1="180" x2="290" y2="50" class="sC thick arrow s2"/>
<text x="270.9" y="125" class="lbl tC s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="180" x2="290" y2="50" class="hl thick arrow s3"/>
<text x="164.3" y="109.4" class="lbl tB s3" text-anchor="end"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<text x="36" y="189" class="lbl s1" text-anchor="middle">A</text>
<text x="240" y="201" class="lbl s1" text-anchor="middle">B</text>
<text x="304" y="51" class="lbl s2" text-anchor="middle">C</text>
</svg>
:::

::: formula ভেক্টর যোগের ত্রিভুজবিধি
কোনো ত্রিভুজের দুটি বাহু একই ক্রমে (একটির শেষে অপরটির শুরু) $\underline{u}$ ও $\underline{v}$ সূচিত করলে, প্রথমটির শুরু থেকে দ্বিতীয়টির শেষ পর্যন্ত তৃতীয় বাহুটি $\underline{u}+\underline{v}$ সূচিত করে।

**নামের কারণ:** $\underline{u}$ ও $\underline{v}$ সমান্তরাল না হলে $\underline{u}$, $\underline{v}$, $\underline{u}+\underline{v}$ মিলে একটি ত্রিভুজ তৈরি হয়।
:::

::: steps ত্রিভুজবিধিতে $\underline{u}+\underline{v}$ আঁকার ধাপ
1. **প্রথমটি আঁকো:** যেকোনো বিন্দু $A$ থেকে $\overrightarrow{AB}=\underline{u}$ নাও।
2. **মাথায় লেজ জোড়ো:** $B$ থেকে $\underline{v}$-এর সমান দৈর্ঘ্য ও একই দিক নিয়ে $\overrightarrow{BC}=\underline{v}$ আঁকো।
3. **শুরু-শেষ যোগ করো:** $A$ থেকে $C$ পর্যন্ত তীর টানো; $\overrightarrow{AC}=\underline{u}+\underline{v}$।
:::

::: tip অক্ষর দেখেই যোগ
$\overrightarrow{AB}+\overrightarrow{BC}$ লিখলে মাঝের $B$ অক্ষর দুটি পাশাপাশি বসে। পাশাপাশি একই অক্ষর থাকলে সেটি বাদ দিয়ে প্রথম ও শেষ অক্ষর নাও: $\overrightarrow{PQ}+\overrightarrow{QR}=\overrightarrow{PR}$।
:::

::: warn দৈর্ঘ্য যোগ করলেই ভেক্টর যোগ হয় না
সাধারণভাবে $\lvert\underline{u}+\underline{v}\rvert\neq\lvert\underline{u}\rvert+\lvert\underline{v}\rvert$। ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়, তাই $\underline{u}$, $\underline{v}$ অসমান্তরাল হলে $\lvert\underline{u}+\underline{v}\rvert<\lvert\underline{u}\rvert+\lvert\underline{v}\rvert$। দুটি অশূন্য ভেক্টরের দিক একই হলে তবেই দৈর্ঘ্য দুটি সরাসরি যোগ হয়।
:::

::: example বাড়তি উদাহরণ ঙ: লম্ব দুই সরণের যোগ
একজন $A$ থেকে পূর্ব দিকে $4$ মি গিয়ে $B$-তে এবং সেখান থেকে উত্তর দিকে $3$ মি গিয়ে $C$-তে পৌঁছাল। তার মোট সরণের মান ও দিক নির্ণয় করো।

::: sol
ত্রিভুজবিধি অনুযায়ী মোট সরণ $\overrightarrow{AC}=\overrightarrow{AB}+\overrightarrow{BC}$।

পূর্ব ও উত্তর দিক পরস্পর লম্ব, তাই $\angle ABC=90^\circ$। পিথাগোরাসের উপপাদ্য থেকে
$$\begin{aligned}
AC^2&=AB^2+BC^2\\
&=4^2+3^2\\
&=25
\end{aligned}$$
$\therefore AC=5$ মি।

::: fig চিত্র: পূর্ব দিকে $4$ মি, তারপর উত্তর দিকে $3$ মি
<svg viewBox="0 0 330 205" width="290" class="anim">
<line x1="50" y1="170" x2="210" y2="170" class="sA thick arrow s1"/>
<text x="130" y="192" class="bn tA s1" text-anchor="middle">4 মি</text>
<line x1="210" y1="170" x2="210" y2="50" class="sC thick arrow s2"/>
<text x="220" y="116" class="bn tC s2" text-anchor="start">3 মি</text>
<path d="M198 170 v-12 h12" class="thin s2"/>
<line x1="50" y1="170" x2="210" y2="50" class="hl thick arrow s3"/>
<text x="118" y="98" class="bn tB s3" text-anchor="end">5 মি</text>
<text x="36" y="177" class="lbl s1" text-anchor="middle">A</text>
<text x="222" y="187" class="lbl s1" text-anchor="middle">B</text>
<text x="222" y="47" class="lbl s2" text-anchor="middle">C</text>
<path d="M84 170 A34 34 0 0 0 77.2 149.6" class="arc s3"/>
<text x="92" y="160" class="lbl s3" text-anchor="start">θ</text>
</svg>
:::

$\overrightarrow{AC}$ পূর্ব দিকের সঙ্গে $\theta$ কোণ করলে $\tan\theta=\dfrac{BC}{AB}=\dfrac34$, অর্থাৎ $\theta\approx36.9^\circ$।

**উত্তর:** মোট সরণ $5$ মি; দিক পূর্ব থেকে উত্তরের দিকে প্রায় $36.9^\circ$। (হাঁটা পথ কিন্তু $4+3=7$ মি।)
:::
:::

### ভেক্টর যোগের সামান্তরিক বিধি

::: concept একই জায়গা থেকে দুই দিকে টান
একটি বাক্সে দুজন দড়ি বেঁধে একই সঙ্গে দুই দিকে টানছে। বাক্সটি কারও দিকেই পুরোপুরি যায় না, মাঝামাঝি একটি দিকে যায়। দুটি ভেক্টর যখন *একই বিন্দু থেকে* শুরু হয়, তখন এই মাঝামাঝি ভেক্টরটি সামান্তরিক এঁকে পাওয়া যায়।
:::

এটি আলাদা কোনো সংজ্ঞা নয়; ত্রিভুজবিধি থেকেই এটি পাওয়া যায়, অর্থাৎ এটি ত্রিভুজবিধির অনুসিদ্ধান্ত।

::: formula ভেক্টর যোগের সামান্তরিক বিধি
কোনো সামান্তরিকের দুটি সন্নিহিত বাহু দিয়ে $\underline{u}$ ও $\underline{v}$ ভেক্টরের মান ও দিক সূচিত হলে, ঐ দুই ভেক্টরের ধারক রেখার **ছেদবিন্দু দিয়ে যাওয়া কর্ণটি** $\underline{u}+\underline{v}$ ভেক্টরের মান ও দিক সূচিত করে।
$$\overrightarrow{OA}+\overrightarrow{OB}=\overrightarrow{OC}\qquad(OACB\text{ সামান্তরিক})$$
:::

::: fig চিত্র: সামান্তরিক বিধি — একই বিন্দু $O$ থেকে আঁকা $\underline{u}$, $\underline{v}$ এবং কর্ণ $\overrightarrow{OC}$
<svg viewBox="0 0 340 220" width="320" class="anim">
<polygon points="50,185 210,185 280,55 120,55" class="fillA nostroke s3"/>
<line x1="50" y1="185" x2="210" y2="185" class="sA thick arrow s1"/>
<text x="130" y="206" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="50" y1="185" x2="120" y2="55" class="sC thick arrow s1"/>
<text x="76.2" y="120.3" class="lbl tC s1" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="120" y1="55" x2="280" y2="55" pathLength="1" class="draw aux s2"/>
<line x1="210" y1="185" x2="280" y2="55" class="sC thick arrow dash s2"/>
<text x="253.8" y="129.7" class="lbl tC s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="185" x2="280" y2="55" class="hl thick arrow s3"/>
<text x="162.7" y="110.2" class="lbl tB s3" text-anchor="end"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<text x="36" y="194" class="lbl s1" text-anchor="middle">O</text>
<text x="220" y="206" class="lbl s1" text-anchor="middle">A</text>
<text x="110" y="50" class="lbl s1" text-anchor="middle">B</text>
<text x="294" y="54" class="lbl s2" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $O$ বিন্দু থেকে আঁকা $\overrightarrow{OA}=\underline{u}$ এবং $\overrightarrow{OB}=\underline{v}$। $OACB$ সামান্তরিক ও তার কর্ণ $OC$। প্রমাণ করতে হবে, $\overrightarrow{OC}=\underline{u}+\underline{v}$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OB$ ও $AC$ সমান ও সমান্তরাল | সামান্তরিকের বিপরীত বাহু |
| ২. $\therefore\ \overrightarrow{AC}=\overrightarrow{OB}=\underline{v}$ | দিকও একই, তাই ভেক্টর স্থানান্তর করা যায় |
| ৩. $\underline{u}+\underline{v}=\overrightarrow{OA}+\overrightarrow{OB}=\overrightarrow{OA}+\overrightarrow{AC}$ | ধাপ ২ থেকে $\overrightarrow{OB}$-এর বদলে $\overrightarrow{AC}$ |
| ৪. $\overrightarrow{OA}+\overrightarrow{AC}=\overrightarrow{OC}$ | $\triangle OAC$-এ ত্রিভুজবিধি |
| ৫. $\therefore\ \overrightarrow{OC}=\underline{u}+\underline{v}$ | **(প্রমাণিত)** |

**ভেক্টর স্থানান্তর** মানে দৈর্ঘ্য ও দিক ঠিক রেখে ভেক্টরকে অন্য জায়গায় সরানো। তাতে ভেক্টর বদলায় না।

::: warn কোন কর্ণটি যোগফল?
সামান্তরিকের দুটি কর্ণ। যোগফল সেই কর্ণ, যেটি $\underline{u}$ ও $\underline{v}$-এর **সাধারণ আদিবিন্দু** $O$ থেকে শুরু হয়, অর্থাৎ $OC$। অন্য কর্ণ $AB$ দিয়ে *বিয়োগফল* পাওয়া যায়; একটু পরেই তা দেখবে।
:::

::: formula দ্রষ্টব্য
- **লব্ধি:** দুই বা তার বেশি ভেক্টরের যোগফলকে তাদের **লব্ধি** বলে। একাধিক বল বা বেগের লব্ধি বের করতে ভেক্টর যোগের নিয়মই ব্যবহার করতে হয়।
- **সমান্তরাল ভেক্টর:** ভেক্টর দুটি সমান্তরাল হলে তাদের যোগে **সামান্তরিক বিধি প্রযোজ্য নয়**, কিন্তু **ত্রিভুজবিধি সকল ক্ষেত্রে প্রযোজ্য**।
:::

সমান্তরাল ভেক্টর একই বিন্দু থেকে আঁকলে দুটিই এক রেখায় পড়ে, তাই কোনো সামান্তরিক হয় না। কিন্তু একটির মাথায় অন্যটির লেজ জোড়া তখনও যায়।

::: fig চিত্র: সমান্তরাল ভেক্টরের যোগ — বামে একই দিক, ডানে বিপরীত দিক
<svg viewBox="0 0 560 150" width="540" class="anim">
<line x1="30" y1="60" x2="160" y2="60" class="sA thick arrow s1"/>
<text x="95" y="51" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="160" y1="60" x2="238" y2="60" class="sC thick arrow s2"/>
<text x="199" y="51" class="lbl tC s2" text-anchor="middle"><tspan text-decoration="underline">v</tspan></text>
<line x1="30" y1="105" x2="238" y2="105" class="hl thick arrow s3"/>
<text x="134" y="128" class="lbl tB s3" text-anchor="middle"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<text x="18" y="65" class="lbl s1" text-anchor="middle">A</text>
<text x="160" y="83" class="lbl s1" text-anchor="middle">B</text>
<text x="252" y="65" class="lbl s2" text-anchor="middle">C</text>
<line x1="340" y1="60" x2="470" y2="60" class="sA thick arrow s4"/>
<text x="405" y="51" class="lbl tA s4" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="470" y1="82" x2="392" y2="82" class="sC thick arrow s5"/>
<text x="431" y="73" class="lbl tC s5" text-anchor="middle"><tspan text-decoration="underline">v</tspan></text>
<line x1="340" y1="105" x2="392" y2="105" class="hl thick arrow s6"/>
<text x="366" y="128" class="lbl tB s6" text-anchor="middle"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<text x="328" y="65" class="lbl s4" text-anchor="middle">A</text>
<text x="484" y="65" class="lbl s4" text-anchor="middle">B</text>
<text x="380" y="87" class="lbl s5" text-anchor="middle">C</text>
</svg>
:::

(ডানের ছবিতে বোঝার সুবিধার জন্য $\underline{v}$ ও $\underline{u}+\underline{v}$-কে একটু নিচে নামিয়ে আঁকা হয়েছে; আসলে সবগুলো একই রেখায়।)

::: compare ত্রিভুজবিধি বনাম সামান্তরিক বিধি
| বিষয় | ত্রিভুজবিধি | সামান্তরিক বিধি |
|---|---|---|
| ভেক্টর দুটি কীভাবে বসে | প্রথমটির শেষে দ্বিতীয়টির শুরু | দুটিরই আদিবিন্দু এক |
| যোগফল কোনটি | তৃতীয় বাহু | সাধারণ আদিবিন্দুগামী কর্ণ |
| সূত্র | $\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{AC}$ | $\overrightarrow{OA}+\overrightarrow{OB}=\overrightarrow{OC}$ |
| সমান্তরাল ভেক্টরে | চলে | চলে না |
| কখন সুবিধা | পরপর সরণ | একসঙ্গে ক্রিয়াশীল বল বা বেগ |
:::

::: example বাড়তি উদাহরণ চ: বেগের লব্ধি
একটি নদীতে স্রোতের বেগ ঘণ্টায় $5$ কিমি। স্থির পানিতে ঘণ্টায় $12$ কিমি বেগের একটি নৌকা তীরের সঙ্গে লম্বভাবে নদী পার হতে চালানো হলো। নৌকার লব্ধি বেগ নির্ণয় করো।

::: sol
স্রোতের বেগ $\overrightarrow{OA}$ ও নৌকার নিজের বেগ $\overrightarrow{OB}$ একই সঙ্গে কাজ করছে, তাই সামান্তরিক বিধি ব্যবহার করি। $OACB$ সামান্তরিকের লব্ধি বেগ $\overrightarrow{OC}=\overrightarrow{OA}+\overrightarrow{OB}$।

এখানে $\angle AOB=90^\circ$, তাই $OACB$ একটি আয়ত এবং $AC=OB=12$। সমকোণী $\triangle OAC$ থেকে
$$\begin{aligned}
OC&=\sqrt{OA^2+AC^2}\\
&=\sqrt{5^2+12^2}\\
&=\sqrt{169}=13
\end{aligned}$$

::: fig চিত্র: স্রোত ও নৌকার বেগের লব্ধি
<svg viewBox="0 0 290 255" width="290" class="anim">
<line x1="20" y1="47" x2="270" y2="47" pathLength="1" class="draw aux thin s1"/>
<line x1="20" y1="215" x2="270" y2="215" pathLength="1" class="draw aux thin s1"/>
<text x="215" y="37" class="bn small s1" text-anchor="middle">ওপার</text>
<text x="235" y="234" class="bn small s1" text-anchor="middle">এপার</text>
<line x1="70" y1="215" x2="140" y2="215" class="sA thick arrow s2"/>
<text x="105" y="236" class="num tA s2" text-anchor="middle">5</text>
<line x1="70" y1="215" x2="70" y2="47" class="sC thick arrow s2"/>
<text x="60" y="136" class="num tC s2" text-anchor="end">12</text>
<line x1="70" y1="47" x2="140" y2="47" pathLength="1" class="draw aux s3"/>
<line x1="140" y1="215" x2="140" y2="47" pathLength="1" class="draw aux s3"/>
<line x1="70" y1="215" x2="140" y2="47" class="hl thick arrow s4"/>
<text x="88" y="132" class="num tB s4" text-anchor="middle">13</text>
<text x="60" y="234" class="lbl s2" text-anchor="middle">O</text>
<text x="146" y="236" class="lbl s2" text-anchor="middle">A</text>
<text x="58" y="42" class="lbl s2" text-anchor="middle">B</text>
<text x="154" y="42" class="lbl s3" text-anchor="middle">C</text>
<path d="M96 215 A26 26 0 0 0 80 191" class="arc s4"/>
<text x="97" y="200" class="lbl s4" text-anchor="start">θ</text>
</svg>
:::

স্রোতের দিকের সঙ্গে $\theta$ কোণ হলে $\tan\theta=\dfrac{AC}{OA}=\dfrac{12}{5}$, অর্থাৎ $\theta\approx67.4^\circ$।

**উত্তর:** লব্ধি বেগ ঘণ্টায় $13$ কিমি, স্রোতের দিকের সঙ্গে প্রায় $67.4^\circ$ কোণে।
:::
:::

::: example বাড়তি উদাহরণ ছ: সমান্তরাল ভেক্টরের যোগ
$\lvert\underline{u}\rvert=5$ এবং $\lvert\underline{v}\rvert=3$; $\underline{u}$ ও $\underline{v}$ সমান্তরাল। (ক) দিক একই হলে এবং (খ) দিক বিপরীত হলে $\underline{u}+\underline{v}$-এর মান ও দিক নির্ণয় করো।

::: sol
সমান্তরাল বলে সামান্তরিক বিধি চলবে না; ত্রিভুজবিধির মতো মাথায় লেজ জুড়ব। ধরি, $\overrightarrow{AB}=\underline{u}$ এবং $\overrightarrow{BC}=\underline{v}$; তাহলে $\underline{u}+\underline{v}=\overrightarrow{AC}$। (উপরের «সমান্তরাল ভেক্টরের যোগ» চিত্রটি দেখো।)

**(ক)** একই দিকে গেলে $B$ বিন্দুটি $A$ ও $C$-এর মাঝে থাকে। তাই $AC=AB+BC=5+3=8$। দিক $\underline{u}$-এর দিকেই।

**(খ)** বিপরীত দিকে গেলে $B$ থেকে $A$-এর দিকে $3$ একক ফিরে আসতে হয়। তাই $AC=AB-BC=5-3=2$। $C$ তখনও $A$-এর সেই পাশে যে পাশে $B$, তাই দিক $\underline{u}$-এর দিকেই।

**উত্তর:** (ক) মান $8$, দিক $\underline{u}$-এর দিক; (খ) মান $2$, দিক $\underline{u}$-এর দিক (বড় ভেক্টরটির দিক)।
:::
:::

### ভেক্টরের বিয়োগ

::: concept বিয়োগ মানে বিপরীতটি যোগ
সংখ্যায় $7-3$ আর $7+(-3)$ একই কথা। ভেক্টরেও তাই: $\underline{v}$ বিয়োগ করা মানে $\underline{v}$-এর উল্টো দিকের ভেক্টর $-\underline{v}$ যোগ করা।
:::

::: formula সংজ্ঞা: ভেক্টরের বিয়োগ
$$\underline{u}-\underline{v}=\underline{u}+(-\underline{v})$$
এখানে $-\underline{v}$ হলো $\underline{v}$-এর বিপরীত ভেক্টর; $\underline{v}=\overrightarrow{AC}$ হলে $-\underline{v}=\overrightarrow{CA}$।
:::

::: formula ভেক্টর বিয়োগের ত্রিভুজবিধি
$\underline{u}$ ও $\underline{v}$-এর **আদিবিন্দু একই** হলে $\underline{u}-\underline{v}$ সেই ভেক্টর, যার আদিবিন্দু $\underline{v}$-এর অন্তবিন্দু এবং অন্তবিন্দু $\underline{u}$-এর অন্তবিন্দু।

অর্থাৎ $\underline{u}=\overrightarrow{AB}$ এবং $\underline{v}=\overrightarrow{AC}$ হলে
$$\underline{u}-\underline{v}=\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$$
:::

::: fig চিত্র: একই আদিবিন্দুর $\underline{u}$ ও $\underline{v}$; $\underline{v}$-এর মাথা থেকে $\underline{u}$-এর মাথায় $\underline{u}-\underline{v}$
<svg viewBox="0 0 300 215" width="280" class="anim">
<polygon points="50,180 230,180 110,50" class="fillB nostroke s3"/>
<line x1="50" y1="180" x2="230" y2="180" class="sA thick arrow s1"/>
<text x="140" y="201" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="50" y1="180" x2="110" y2="50" class="sC thick arrow s2"/>
<text x="70.9" y="115.8" class="lbl tC s2" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="110" y1="50" x2="230" y2="180" class="hl thick arrow s3"/>
<text x="178.8" y="111.9" class="lbl tB s3" text-anchor="start"><tspan text-decoration="underline">u</tspan> − <tspan text-decoration="underline">v</tspan></text>
<text x="36" y="189" class="lbl s1" text-anchor="middle">A</text>
<text x="242" y="193" class="lbl s1" text-anchor="middle">B</text>
<text x="110" y="41" class="lbl s2" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\overrightarrow{AB}=\underline{u}$ এবং $\overrightarrow{AC}=\underline{v}$। প্রমাণ করতে হবে, $\underline{u}-\underline{v}=\overrightarrow{CB}$।

**অঙ্কন:** $CA$ রেখাংশকে $E$ পর্যন্ত বাড়াই যেন $AE=CA$ হয়। $AEFB$ সামান্তরিক এঁকে তার কর্ণ $AF$ যোগ করি।

::: fig চিত্র: বিয়োগের ত্রিভুজবিধির প্রমাণ
<svg viewBox="0 0 350 310" width="320" class="anim">
<polygon points="140,160 80,275 240,275 300,160" class="fillA nostroke s4"/>
<polygon points="140,160 240,275 300,160 200,45" class="fillB nostroke s6" style="fill-opacity:0.55"/>
<line x1="140" y1="160" x2="300" y2="160" class="sA thick arrow s1"/>
<text x="239.2" y="153" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="140" y1="160" x2="200" y2="45" class="sC thick arrow s1"/>
<text x="161.1" y="102.9" class="lbl tC s1" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="200" y1="45" x2="300" y2="160" class="hl thick arrow s2"/>
<line x1="140" y1="160" x2="80" y2="275" class="sC thick arrow dash s3"/>
<text x="101.1" y="217.9" class="lbl tC s3" text-anchor="end">−<tspan text-decoration="underline">v</tspan></text>
<line x1="80" y1="275" x2="240" y2="275" pathLength="1" class="draw aux s4"/>
<line x1="300" y1="160" x2="240" y2="275" pathLength="1" class="draw aux s4"/>
<line x1="140" y1="160" x2="240" y2="275" class="hl thick arrow s5"/>
<text x="180.9" y="230.4" class="lbl tB s5" text-anchor="end"><tspan text-decoration="underline">u</tspan> − <tspan text-decoration="underline">v</tspan></text>
<text x="126" y="161" class="lbl s1" text-anchor="middle">A</text>
<text x="314" y="167" class="lbl s1" text-anchor="middle">B</text>
<text x="200" y="36" class="lbl s1" text-anchor="middle">C</text>
<text x="66" y="284" class="lbl s3" text-anchor="middle">E</text>
<text x="254" y="288" class="lbl s4" text-anchor="middle">F</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{AE}=\overrightarrow{CA}=-\underline{v}$ | $AE=CA$, একই রেখায় ও একই দিকে |
| ২. $\overrightarrow{AB}+\overrightarrow{AE}=\overrightarrow{AF}$ | $AEFB$ সামান্তরিকে সামান্তরিক বিধি |
| ৩. $BF=AE=CA$ এবং $BF\parallel CA$ | $BF\parallel AE$, আর $C,A,E$ একই রেখায় |
| ৪. $\therefore AFBC$ একটি সামান্তরিক | এক জোড়া বিপরীত বাহু সমান ও সমান্তরাল |
| ৫. $\therefore\ \overrightarrow{AF}=\overrightarrow{CB}$ | বিপরীত বাহু; ভেক্টর স্থানান্তর |
| ৬. $\underline{u}-\underline{v}=\underline{u}+(-\underline{v})=\overrightarrow{AF}$ | বিয়োগের সংজ্ঞা এবং ধাপ ১ ও ২ |
| ৭. $\therefore\ \underline{u}-\underline{v}=\overrightarrow{CB}$ | ধাপ ৫ ও ৬ **(প্রমাণিত)** |

$\underline{u}$ ও $\underline{v}$ সমান্তরাল হলে সামান্তরিক আঁকা যায় না, তবু ফলটি সত্য: $\underline{u}-\underline{v}=\overrightarrow{CA}+\overrightarrow{AB}=\overrightarrow{CB}$, আর ত্রিভুজবিধি সব ক্ষেত্রেই চলে।

::: tip মনে রাখার দুটি উপায়
- **তীরের মাথা:** $\underline{u}-\underline{v}$ তীরটির মাথা থাকে $\underline{u}$-এর দিকে, অর্থাৎ যেটি *থেকে* বিয়োগ হচ্ছে তার মাথায়।
- **যোগ দিয়ে যাচাই:** $\overrightarrow{AC}+\overrightarrow{CB}=\overrightarrow{AB}$, অর্থাৎ $\underline{v}+(\underline{u}-\underline{v})=\underline{u}$। ঠিক যেমন $3+(7-3)=7$।
:::

::: warn দিক উল্টে ফেলা
$\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$, কিন্তু $\overrightarrow{BC}$ নয়। যোগের বেলায় অক্ষর পড়ে $A\to C$; বিয়োগের বেলায় অন্তবিন্দু দুটি পড়ে **উল্টো ক্রমে**: আগে $C$, পরে $B$। আর $\overrightarrow{AC}-\overrightarrow{AB}=\overrightarrow{BC}$, যা $\overrightarrow{CB}$-এর বিপরীত।
:::

::: cards একই $\triangle ABC$, তিনটি চেহারা
- **যোগ**
  $\overrightarrow{AC}+\overrightarrow{CB}=\overrightarrow{AB}$
- **বিয়োগ**
  $\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$
- **বিপরীত যোগ**
  $\overrightarrow{AB}+\overrightarrow{CA}=\overrightarrow{CB}$
:::

::: example বাড়তি উদাহরণ জ: লম্ব ভেক্টরের যোগফল ও বিয়োগফল
$\underline{u}$ ও $\underline{v}$ পরস্পর লম্ব, $\lvert\underline{u}\rvert=8$ এবং $\lvert\underline{v}\rvert=6$। $\lvert\underline{u}+\underline{v}\rvert$ ও $\lvert\underline{u}-\underline{v}\rvert$ নির্ণয় করো।

::: sol
::: fig চিত্র: লম্ব $\underline{u}$, $\underline{v}$-এর যোগফল ও বিয়োগফল একই আয়তের দুই কর্ণ
<svg viewBox="0 0 310 235" width="280" class="anim">
<line x1="50" y1="200" x2="258" y2="200" class="sA thick arrow s1"/>
<text x="154" y="221" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="50" y1="200" x2="50" y2="44" class="sC thick arrow s1"/>
<text x="38" y="127" class="lbl tC s1" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="258" y1="200" x2="258" y2="44" pathLength="1" class="draw aux s2"/>
<line x1="50" y1="44" x2="258" y2="44" pathLength="1" class="draw aux s2"/>
<line x1="50" y1="200" x2="258" y2="44" class="hl thick arrow s3"/>
<text x="197.6" y="76.8" class="lbl tB s3" text-anchor="end"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="44" x2="258" y2="200" class="sD thick arrow s4"/>
<text x="214.4" y="154.8" class="lbl tD s4" text-anchor="start"><tspan text-decoration="underline">u</tspan> − <tspan text-decoration="underline">v</tspan></text>
<text x="36" y="209" class="lbl s1" text-anchor="middle">A</text>
<text x="270" y="217" class="lbl s1" text-anchor="middle">B</text>
<text x="270" y="41" class="lbl s2" text-anchor="middle">C</text>
<text x="38" y="41" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

$A$ বিন্দু থেকে $\overrightarrow{AB}=\underline{u}$, $\overrightarrow{AD}=\underline{v}$ নিয়ে $ABCD$ সামান্তরিক আঁকি। $\angle BAD=90^\circ$, তাই এটি আয়ত।

সামান্তরিক বিধি অনুযায়ী $\underline{u}+\underline{v}=\overrightarrow{AC}$ এবং বিয়োগের ত্রিভুজবিধি অনুযায়ী $\underline{u}-\underline{v}=\overrightarrow{AB}-\overrightarrow{AD}=\overrightarrow{DB}$।

সমকোণী $\triangle ABC$-এ $BC=AD=6$, তাই
$$\lvert\underline{u}+\underline{v}\rvert=AC=\sqrt{8^2+6^2}=\sqrt{100}=10$$
সমকোণী $\triangle ABD$-এ
$$\lvert\underline{u}-\underline{v}\rvert=DB=\sqrt{8^2+6^2}=\sqrt{100}=10$$

**উত্তর:** দুটিরই মান $10$। মান সমান হলেও দিক আলাদা, তাই $\underline{u}+\underline{v}\neq\underline{u}-\underline{v}$।
:::
:::
