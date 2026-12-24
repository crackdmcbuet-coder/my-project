## ৯.৩ অভেদ প্রমাণ ও শর্তাধীন মান নির্ণয়

আগের অংশে অনুপাতগুলোর সম্পর্ক আর তিনটি বর্গের অভেদ পেয়েছ। এবার সেগুলো কাজে লাগিয়ে দুই ধরনের সমস্যা করব: **(১)** নতুন অভেদ প্রমাণ, আর **(২)** একটি শর্ত দেওয়া থাকলে সেখান থেকে অন্য সম্পর্ক বা মান বের করা। এই অংশে সব কোণ সূক্ষ্মকোণ এবং প্রতিটি হর শূন্য নয় ধরা হয়েছে।

### অভেদ প্রমাণ মানে কী

::: concept একই জিনিসের দুই চেহারা
$6/8$ আর $0.75$ দেখতে আলাদা, কিন্তু মান এক। ত্রিকোণমিতিক অভেদও তাই: দুই পক্ষ দেখতে আলাদা, অথচ $\theta$ যা-ই হোক মান সমান।

$3,4,5$ বাহুর সমকোণী ত্রিভুজে $\theta$ এর বিপরীত বাহু $3$, সন্নিহিত বাহু $4$ হলে
$$\begin{aligned}
\tan\theta+\cot\theta &= \frac34+\frac43=\frac{25}{12} \\[5pt]
\sec\theta\cdot\operatorname{cosec}\theta &= \frac54\cdot\frac53=\frac{25}{12}
\end{aligned}$$
দুটি মিলে গেল। তবে একটি ত্রিভুজে মিললেই প্রমাণ হয় না; **সব** $\theta$ এর জন্য মিলবে তা দেখাতে হয় সূত্র দিয়ে।
:::

::: steps অভেদ প্রমাণের সাধারণ কৌশল
1. **জটিল পক্ষটি ধরো:** যে পক্ষে পদ বা ভগ্নাংশ বেশি, সেখান থেকে শুরু করো।
2. **$\sin$ ও $\cos$ এ বদলাও:** $\tan,\cot,\sec,\operatorname{cosec}$ থাকলে $\sin\theta,\cos\theta$ দিয়ে লেখো। বর্গের অভেদ সরাসরি খাটলে বদলানোর দরকার নেই।
3. **লসাগু নাও:** ভগ্নাংশগুলো একটি ভগ্নাংশে আনো।
4. **বর্গের অভেদ বসাও:** $\sin^2\theta+\cos^2\theta=1$ বা তার অন্য রূপ দিয়ে লব ও হর ছোট করো।
5. **মূলচিহ্ন থাকলে:** ভেতরের লব ও হরকে হরের অনুবন্ধী দিয়ে গুণ করো, যেন হর পূর্ণবর্গ হয়।
6. **অপর পক্ষে মেলাও:** লক্ষ্যের দিকে তাকিয়ে শেষ রূপটি লেখো।
:::

::: formula হাতের কাছে রাখার রূপগুলো
$$\begin{aligned}
\sin^2\theta+\cos^2\theta=1 &\;\Rightarrow\; 1-\sin^2\theta=\cos^2\theta,\quad 1-\cos^2\theta=\sin^2\theta \\
\sec^2\theta=1+\tan^2\theta &\;\Rightarrow\; \sec^2\theta-1=\tan^2\theta,\quad \sec^2\theta-\tan^2\theta=1 \\
\operatorname{cosec}^2\theta=1+\cot^2\theta &\;\Rightarrow\; \operatorname{cosec}^2\theta-1=\cot^2\theta,\quad \operatorname{cosec}^2\theta-\cot^2\theta=1
\end{aligned}$$
:::

::: warn
যা প্রমাণ করতে হবে, তাকে শুরুতেই সত্য ধরে দুই পাশে একসঙ্গে কাটাকাটি কোরো না। এক পক্ষ থেকে শুরু করে ধাপে ধাপে অন্য পক্ষে পৌঁছাও।
:::

### ধরন ১: $\sin$, $\cos$ এ বদলে লসাগু নেওয়া

::: example উদাহরণ ৫
প্রমাণ করো যে, $\tan\theta+\cot\theta=\sec\theta\cdot\operatorname{cosec}\theta$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \tan\theta+\cot\theta \\[6pt]
&= \frac{\sin\theta}{\cos\theta}+\frac{\cos\theta}{\sin\theta} \\[6pt]
&= \frac{\sin^2\theta+\cos^2\theta}{\sin\theta\cos\theta} && [\text{লসাগু } \sin\theta\cos\theta] \\[6pt]
&= \frac{1}{\sin\theta\cos\theta} && [\because \sin^2\theta+\cos^2\theta=1] \\[6pt]
&= \frac{1}{\cos\theta}\cdot\frac{1}{\sin\theta}=\sec\theta\cdot\operatorname{cosec}\theta=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: example উদাহরণ ৬
প্রমাণ করো যে, $\sec^2\theta+\operatorname{cosec}^2\theta=\sec^2\theta\cdot\operatorname{cosec}^2\theta$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \sec^2\theta+\operatorname{cosec}^2\theta \\[6pt]
&= \frac{1}{\cos^2\theta}+\frac{1}{\sin^2\theta} \\[6pt]
&= \frac{\sin^2\theta+\cos^2\theta}{\cos^2\theta\,\sin^2\theta} \\[6pt]
&= \frac{1}{\cos^2\theta\,\sin^2\theta} && [\because \sin^2\theta+\cos^2\theta=1] \\[6pt]
&= \frac{1}{\cos^2\theta}\cdot\frac{1}{\sin^2\theta}=\sec^2\theta\cdot\operatorname{cosec}^2\theta=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

**এক ছবিতে দুটি অভেদ।** নিচের $\triangle ABC$-এ $\angle C$ সমকোণ, $\angle A=\theta$, আর $CD\perp AB$ যেখানে $CD=1$ একক।

::: fig চিত্র: লম্ব $CD=1$ হলে অতিভুজ $AB=\cot\theta+\tan\theta$
<svg viewBox="0 0 400 240" width="380" class="anim">
<polygon points="40,190 338,190 240,50" pathLength="1" class="draw s1"/>
<path d="M231.8 55.7 L237.5 63.9 L245.7 58.2" class="thin s1"/>
<text x="26" y="196" class="lbl s1" text-anchor="middle">A</text>
<text x="352" y="196" class="lbl s1" text-anchor="middle">B</text>
<text x="240" y="38" class="lbl s1" text-anchor="middle">C</text>
<path d="M 76 190 A 36 36 0 0 0 69.5 169.4" class="arc s2"/>
<text x="87" y="181" class="lbl tB s2" text-anchor="middle">θ</text>
<line x1="240" y1="50" x2="240" y2="190" class="aux dash s3"/>
<path d="M240 180 h-10 v10" class="thin s3"/>
<text x="240" y="208" class="lbl s3" text-anchor="middle">D</text>
<text x="228" y="135" class="num tA s3" text-anchor="middle">1</text>
<path d="M 240 86 A 36 36 0 0 0 260.6 79.5" class="arc s4"/>
<text x="253" y="101" class="lbl tB s4" text-anchor="middle">θ</text>
<text x="140" y="211" class="num tC s5" text-anchor="middle">cot θ</text>
<text x="292" y="211" class="num tC s5" text-anchor="middle">tan θ</text>
<text x="118" y="104" class="num tD s6" text-anchor="middle">cosec θ</text>
<text x="300" y="112" class="num tD s6" text-anchor="start">sec θ</text>
</svg>
:::

$\triangle ACD$-এ $AD=\cot\theta$, $AC=\operatorname{cosec}\theta$। আবার $\angle BCD=90^\circ-\angle ACD=\theta$, তাই $\triangle BCD$-এ $BD=\tan\theta$ এবং $BC=\sec\theta$। অতএব

- **ক্ষেত্রফল দুভাবে:** $\dfrac12\cdot AB\cdot CD=\dfrac12\cdot BC\cdot AC$ থেকে $\tan\theta+\cot\theta=\sec\theta\cdot\operatorname{cosec}\theta$ (উদাহরণ ৫)।
- **পিথাগোরাস:** $BC^2+AC^2=AB^2$ থেকে $\sec^2\theta+\operatorname{cosec}^2\theta=(\tan\theta+\cot\theta)^2=\sec^2\theta\cdot\operatorname{cosec}^2\theta$ (উদাহরণ ৬)।

### ধরন ২: ভগ্নাংশের হরে ভগ্নাংশ

::: concept হর এক করে ফেলো
হরের ভেতরে $\dfrac1x$ $(x>0)$ থাকলে লব ও হরকে $x$ দিয়ে গুণ করো:
$$\frac{1}{1+\dfrac{1}{x}}=\frac{x}{x+1}
\qquad\text{তাই}\qquad
\frac{1}{1+x}+\frac{x}{x+1}=\frac{1+x}{1+x}=1$$
যেমন $x=2$ হলে $\dfrac13+\dfrac23=1$। পরের উদাহরণে $x$ এর জায়গায় আছে $\sin^2\theta$।
:::

::: example উদাহরণ ৭
প্রমাণ করো যে, $\dfrac{1}{1+\sin^2\theta}+\dfrac{1}{1+\operatorname{cosec}^2\theta}=1$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \frac{1}{1+\sin^2\theta}+\frac{1}{1+\operatorname{cosec}^2\theta} \\[8pt]
&= \frac{1}{1+\sin^2\theta}+\frac{1}{1+\dfrac{1}{\sin^2\theta}} \\[8pt]
&= \frac{1}{1+\sin^2\theta}+\frac{\sin^2\theta}{\sin^2\theta+1} && [\text{২য় ভগ্নাংশের লব ও হর} \times \sin^2\theta] \\[8pt]
&= \frac{1+\sin^2\theta}{1+\sin^2\theta} \\[8pt]
&= 1=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: example উদাহরণ ৮
প্রমাণ করো যে, $\dfrac{1}{2-\sin^2\theta}+\dfrac{1}{2+\tan^2\theta}=1$

::: sol
প্রথম ভগ্নাংশে শুধু $\sin^2\theta$ আছে, তাই দ্বিতীয়টিকেও $\sin^2\theta$ দিয়ে লেখার চেষ্টা করি।
$$\begin{aligned}
\frac{1}{2+\tan^2\theta} &= \frac{1}{2+\dfrac{\sin^2\theta}{\cos^2\theta}} \\[8pt]
&= \frac{\cos^2\theta}{2\cos^2\theta+\sin^2\theta} && [\text{লব ও হর} \times \cos^2\theta] \\[8pt]
&= \frac{1-\sin^2\theta}{2(1-\sin^2\theta)+\sin^2\theta} && [\because \cos^2\theta=1-\sin^2\theta] \\[8pt]
&= \frac{1-\sin^2\theta}{2-\sin^2\theta}
\end{aligned}$$
এখন
$$\begin{aligned}
\text{বামপক্ষ} &= \frac{1}{2-\sin^2\theta}+\frac{1-\sin^2\theta}{2-\sin^2\theta} \\[8pt]
&= \frac{2-\sin^2\theta}{2-\sin^2\theta} \\[8pt]
&= 1=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: warn
ভুল কোরো না: $\dfrac{1}{1+\operatorname{cosec}^2\theta}$ কে $\dfrac11+\dfrac{1}{\operatorname{cosec}^2\theta}$ লেখা যায় না। হরের যোগফল ভেঙে আলাদা ভগ্নাংশ করা ভুল; ভাঙা যায় শুধু লবের যোগফল।
:::

### ধরন ৩: বর্গের অভেদ সরাসরি বসানো

$\sec$ ও $\tan$ একসঙ্গে থাকলে $\sin,\cos$ এ না গিয়েও কাজ হয়, কারণ
$$(\sec A-1)(\sec A+1)=\sec^2A-1=\tan^2A$$

::: example উদাহরণ ৯
প্রমাণ করো যে, $\dfrac{\tan A}{\sec A+1}-\dfrac{\sec A-1}{\tan A}=0$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \frac{\tan A}{\sec A+1}-\frac{\sec A-1}{\tan A} \\[5pt]
&= \frac{\tan^2A-(\sec A-1)(\sec A+1)}{(\sec A+1)\tan A} \\[5pt]
&= \frac{\tan^2A-(\sec^2A-1)}{(\sec A+1)\tan A} \\[5pt]
&= \frac{\tan^2A-\tan^2A}{(\sec A+1)\tan A} && [\because \sec^2A-1=\tan^2A] \\[5pt]
&= \frac{0}{(\sec A+1)\tan A} \\[5pt]
&= 0=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: warn
বিয়োগের পরে বন্ধনী রাখতে ভুলো না: $\tan^2A-(\sec^2A-1)=\tan^2A-\sec^2A+1$। বন্ধনী ছাড়া $\tan^2A-\sec^2A-1$ লিখলে লব $0$ না হয়ে $-2$ হয়ে যায়।
:::

### ধরন ৪: মূলচিহ্নের ভেতরে ভগ্নাংশ

::: concept অনুবন্ধী দিয়ে গুণ
মূলচিহ্ন তুলতে হলে ভেতরে পূর্ণবর্গ চাই। হর $1+\sin A$ একা পূর্ণবর্গ নয়, কিন্তু এর **অনুবন্ধী** $1-\sin A$ দিয়ে গুণ করলে
$$(1+\sin A)(1-\sin A)=1-\sin^2A=\cos^2A$$
অর্থাৎ হর হয়ে গেল $\cos A$ এর বর্গ। লবকেও একই রাশি দিয়ে গুণ করলে সেটিও বর্গ হয়: $(1-\sin A)^2$।
:::

::: example উদাহরণ ১০
প্রমাণ করো যে, $\sqrt{\dfrac{1-\sin A}{1+\sin A}}=\sec A-\tan A$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= \sqrt{\frac{1-\sin A}{1+\sin A}} \\[5pt]
&= \sqrt{\frac{(1-\sin A)(1-\sin A)}{(1+\sin A)(1-\sin A)}} && [\text{ভেতরের লব ও হর} \times (1-\sin A)] \\[5pt]
&= \sqrt{\frac{(1-\sin A)^2}{1-\sin^2A}} \\[5pt]
&= \sqrt{\frac{(1-\sin A)^2}{\cos^2A}} && [\because 1-\sin^2A=\cos^2A] \\[5pt]
&= \frac{1-\sin A}{\cos A} \\[5pt]
&= \frac{1}{\cos A}-\frac{\sin A}{\cos A} \\[5pt]
&= \sec A-\tan A=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**

*মূল তোলা বৈধ কেন:* $A$ সূক্ষ্মকোণ বলে $\sin A<1$ ও $\cos A>0$; তাই $1-\sin A$ ও $\cos A$ দুটোই ধনাত্মক।
:::
:::

::: tip
হরে $1+\sin A$ থাকলে $1-\sin A$, আর $1-\cos A$ থাকলে $1+\cos A$ দিয়ে লব ও হর গুণ করো। কোন রাশি দিয়ে গুণ করবে তা **হর** দেখে ঠিক হয়, লব দেখে নয়।
:::

::: cards কী দেখলে কী করবে
- **$\tan\theta$ ও $\cot\theta$ এর যোগ**
  $\sin,\cos$ এ বদলাও, লসাগু নাও; লবে $\sin^2\theta+\cos^2\theta=1$ আসে।
- **হরের ভেতরে ভগ্নাংশ**
  লব ও হরকে ছোট হরটি দিয়ে গুণ করে এক তলার ভগ্নাংশ বানাও।
- **$\sec A\pm1$ ও $\tan A$**
  গুণফলে $\sec^2A-1=\tan^2A$ বানাও।
- **$\sqrt{\ }$ এর ভেতরে $1\pm\sin A$**
  হরের অনুবন্ধী দিয়ে গুণ করো; হর হয় $\cos^2A$।
:::

### শর্ত দেওয়া থাকলে

এতক্ষণ সম্পর্কগুলো সব কোণের জন্য সত্য ছিল। এবার একটি বাড়তি শর্ত দেওয়া থাকবে, আর সিদ্ধান্তটি সত্য হবে কেবল সেই শর্ত মানা কোণের জন্য।

::: compare অভেদ প্রমাণ বনাম শর্তাধীন প্রমাণ
| বৈশিষ্ট্য | অভেদ | শর্তাধীন সম্পর্ক |
|---|---|---|
| কোন কোণে সত্য | যেসব কোণে দুই পক্ষ সংজ্ঞায়িত, সব কটিতে | শুধু শর্ত মানা কোণে |
| শুরু করবে | জটিল পক্ষ থেকে | দেওয়া শর্ত থেকে, বা পক্ষটিতে শর্ত বসিয়ে |
| হাতিয়ার | জানা সূত্র | জানা সূত্র ও দেওয়া শর্ত |
| উদাহরণ | $\sec^2A-\tan^2A=1$ | $\sec A+\tan A=\dfrac52$ হলে $\sec A-\tan A=\dfrac25$ |
:::

::: example উদাহরণ ১১
$\tan A+\sin A=a$ এবং $\tan A-\sin A=b$ হলে, প্রমাণ করো যে, $a^2-b^2=4\sqrt{ab}$

::: sol
আগে বামপক্ষ:
$$\begin{aligned}
a^2-b^2 &= (\tan A+\sin A)^2-(\tan A-\sin A)^2 \\
&= 4\tan A\sin A && [\because (x+y)^2-(x-y)^2=4xy]
\end{aligned}$$
এবার $ab$ বের করি:
$$\begin{aligned}
ab &= (\tan A+\sin A)(\tan A-\sin A) \\
&= \tan^2A-\sin^2A \\
&= \tan^2A-\tan^2A\cos^2A && [\because \sin A=\tan A\cos A] \\
&= \tan^2A\,(1-\cos^2A) \\
&= \tan^2A\,\sin^2A
\end{aligned}$$
$A$ সূক্ষ্মকোণ হওয়ায় $\tan A$ ও $\sin A$ ধনাত্মক। তাই $\sqrt{ab}=\tan A\sin A$।

$\therefore\ a^2-b^2=4\tan A\sin A=4\sqrt{ab}$ **(প্রমাণিত)**
:::
:::

::: tip
এই উদাহরণের ভেতরের সম্পর্কটি আলাদা করে মনে রাখো: $\tan^2A-\sin^2A=\tan^2A\cdot\sin^2A$। এখানে বিয়োগফল আর গুণফল সমান!
:::

চতুর্থ ঘাতের শর্ত ভয় পাওয়ার মতো দেখালেও কৌশল একটিই: পদ সরিয়ে শর্তটিকে এমন রূপ দাও, যাতে এক পাশে একটি বর্গের অভেদ খাটে।

::: steps চতুর্থ ঘাতের শর্ত থেকে প্রমাণ
1. **পদ সরাও:** এক পাশে শুধু চতুর্থ ঘাতের পদটি রাখো।
2. **অভেদ খাটাও:** অন্য পাশকে $1+\cot^2A$ বা $1-\sin^2A$ এর মতো চেনা রূপে এনে একটি পদ বানাও।
3. **লক্ষ্যের অনুপাতে যাও:** $\sin,\cos$ এ বদলে গুণ করো, অথবা $\cos^4A$ এর মতো পদ দিয়ে দুই পাশ ভাগ করো।
4. **শেষ অভেদ:** আবার একটি বর্গের অভেদ বসিয়ে সাজাও।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮৩)
**(ক)** $\cot^4A-\cot^2A=1$ হলে, প্রমাণ করো যে, $\cos^4A+\cos^2A=1$

**(খ)** $\sin^4A+\sin^2A=1$ হলে, প্রমাণ করো যে, $\tan^4A-\tan^2A=1$

::: sol
**(ক)** দেওয়া আছে, $\cot^4A-\cot^2A=1$
$$\begin{aligned}
\text{বা, } \cot^4A &= 1+\cot^2A \\
\text{বা, } \cot^4A &= \operatorname{cosec}^2A && [\because 1+\cot^2A=\operatorname{cosec}^2A] \\[5pt]
\text{বা, } \frac{\cos^4A}{\sin^4A} &= \frac{1}{\sin^2A} \\[5pt]
\text{বা, } \cos^4A &= \sin^2A && [\text{উভয়পক্ষ} \times \sin^4A] \\
\text{বা, } \cos^4A &= 1-\cos^2A && [\because \sin^2A=1-\cos^2A]
\end{aligned}$$
$\therefore\ \cos^4A+\cos^2A=1$ **(প্রমাণিত)**

**(খ)** দেওয়া আছে, $\sin^4A+\sin^2A=1$
$$\begin{aligned}
\text{বা, } \sin^4A &= 1-\sin^2A \\
\text{বা, } \sin^4A &= \cos^2A && [\because 1-\sin^2A=\cos^2A] \\[5pt]
\text{বা, } \frac{\sin^4A}{\cos^4A} &= \frac{\cos^2A}{\cos^4A} && [\text{উভয়পক্ষ} \div \cos^4A] \\[5pt]
\text{বা, } \tan^4A &= \frac{1}{\cos^2A}=\sec^2A \\[5pt]
\text{বা, } \tan^4A &= 1+\tan^2A && [\because \sec^2A=1+\tan^2A]
\end{aligned}$$
$\therefore\ \tan^4A-\tan^2A=1$ **(প্রমাণিত)**
:::
:::

### যোগফল জানা থাকলে বিয়োগফল

::: formula উৎপাদকে ভাঙা অভেদ
$$(\sec A+\tan A)(\sec A-\tan A)=\sec^2A-\tan^2A=1$$
$$(\operatorname{cosec}A+\cot A)(\operatorname{cosec}A-\cot A)=\operatorname{cosec}^2A-\cot^2A=1$$
অর্থাৎ প্রতি জোড়ায় একটি অপরটির **গুণাত্মক বিপরীত**।
:::

::: fig চিত্র: ভূমি $AB=1$ হলে $AD=\sec A-\tan A$ এবং $AE=\sec A+\tan A$
<svg viewBox="0 0 400 270" width="370" class="anim">
<line x1="60" y1="240" x2="160" y2="240" pathLength="1" class="draw s1"/>
<line x1="160" y1="240" x2="160" y2="135" pathLength="1" class="draw s1 sC thick"/>
<line x1="60" y1="240" x2="160" y2="135" pathLength="1" class="draw s1"/>
<path d="M150 240 v-10 h10" class="thin s1"/>
<text x="46" y="247" class="lbl s1" text-anchor="middle">A</text>
<text x="168" y="257" class="lbl s1" text-anchor="middle">B</text>
<text x="147" y="129" class="lbl s1" text-anchor="middle">C</text>
<text x="110" y="258" class="num s2" text-anchor="middle">1</text>
<text x="168" y="194" class="num tC s2" text-anchor="start">tan A</text>
<circle cx="160" cy="135" r="105" pathLength="1" class="arc draw s3"/>
<line x1="160" y1="135" x2="232.4" y2="59" pathLength="1" class="draw s4 sC thick"/>
<circle cx="232.4" cy="59" r="2.5" class="dot s4"/>
<text x="243" y="52" class="lbl s4" text-anchor="middle">E</text>
<text x="206" y="108" class="num tC s4" text-anchor="start">tan A</text>
<circle cx="87.6" cy="211" r="2.5" class="dot s4"/>
<text x="67" y="213" class="lbl s4" text-anchor="middle">D</text>
<line x1="60" y1="240" x2="87.6" y2="211" class="hl thick s5"/>
<text x="286" y="120" class="num tA s5" text-anchor="start">AC = sec A</text>
<text x="286" y="146" class="num tC s5" text-anchor="start">CB = CD = CE</text>
<text x="286" y="172" class="num tB s6" text-anchor="start">AD × AE = 1</text>
</svg>
:::

$C$ কেন্দ্র ও $CB=\tan A$ ব্যাসার্ধের বৃত্তটি $AC$ ও তার বর্ধিতাংশকে $D$ ও $E$ বিন্দুতে ছেদ করেছে। তাই $AD=AC-CD=\sec A-\tan A$ এবং $AE=AC+CE=\sec A+\tan A$। পিথাগোরাস থেকে $AC^2-CB^2=AB^2=1$, অর্থাৎ $AD\cdot AE=1$।

::: example উদাহরণ ১২
$\sec A+\tan A=\dfrac52$ হলে, $\sec A-\tan A$ এর মান নির্ণয় করো।

::: sol
দেওয়া আছে, $\sec A+\tan A=\dfrac52\ \ldots\ (1)$

আমরা জানি,
$$\begin{aligned}
\sec^2A-\tan^2A &= 1 \\
\text{বা, } (\sec A+\tan A)(\sec A-\tan A) &= 1 \\[5pt]
\text{বা, } \frac52(\sec A-\tan A) &= 1 && [(1) \text{ থেকে}] \\[5pt]
\therefore\ \sec A-\tan A &= \frac25
\end{aligned}$$
**উত্তর:** $\dfrac25$
:::
:::

যোগফল আর বিয়োগফল দুটোই জানা হয়ে গেলে প্রতিটি অনুপাত আলাদা করেও পাওয়া যায়।

::: example অতিরিক্ত উদাহরণ: এক ধাপ এগিয়ে
$\sec A+\tan A=\dfrac52$ হলে $\sec A$, $\tan A$ ও $\sin A$ নির্ণয় করো।

::: sol
উদাহরণ ১২ থেকে $\sec A-\tan A=\dfrac25$।

**যোগ করে:** $2\sec A=\dfrac52+\dfrac25=\dfrac{29}{10}$, $\ \therefore\ \sec A=\dfrac{29}{20}$

**বিয়োগ করে:** $2\tan A=\dfrac52-\dfrac25=\dfrac{21}{10}$, $\ \therefore\ \tan A=\dfrac{21}{20}$

**ভাগ করে:** $\sin A=\dfrac{\sin A}{\cos A}\cdot\cos A=\dfrac{\tan A}{\sec A}=\dfrac{21}{20}\cdot\dfrac{20}{29}=\dfrac{21}{29}$

**যাচাই:** সন্নিহিত বাহু $20$, বিপরীত বাহু $21$, অতিভুজ $29$ ধরলে $20^2+21^2=400+441=841=29^2$, ঠিক আছে।

**উত্তর:** $\sec A=\dfrac{29}{20}$, $\tan A=\dfrac{21}{20}$, $\sin A=\dfrac{21}{29}$
:::
:::

::: warn
$\sec A+\tan A=\dfrac52$ দেখে $\sec A-\tan A=-\dfrac52$ বা $\sec^2A+\tan^2A=\dfrac{25}{4}$ লেখা ভুল। যোগফলের বর্গে মাঝের পদ $2\sec A\tan A$ থাকে; এই ধরনের অঙ্কে বর্গ নয়, উৎপাদকের অভেদটিই দরকার।
:::
