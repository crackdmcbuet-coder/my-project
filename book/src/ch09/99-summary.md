## এক নজরে: অধ্যায় 9

পরীক্ষার আগে পুরো অধ্যায় ঝালিয়ে নেওয়ার পাতা। এখানে $\theta$ ও $A$ সূক্ষ্মকোণ; $0^\circ$ ও $90^\circ$ কোণের কথা ছকে আলাদা করে আছে।

::: tree ত্রিকোণমিতিক অনুপাত: পুরো অধ্যায়ের মানচিত্র
- **ত্রিকোণমিতিক অনুপাত**
  - **সংজ্ঞা** — সমকোণী ত্রিভুজের দুই বাহুর ভাগফল
    - **মূল তিনটি** — $\sin,\ \cos,\ \tan$
    - **উল্টানো তিনটি** — $\operatorname{cosec},\ \sec,\ \cot$
  - **সম্পর্ক** — ত্রিভুজ না এঁকেও কাজ চলে
    - **ভাগফল** — $\tan\theta=\frac{\sin\theta}{\cos\theta}$
    - **তিন অভেদ** — পিথাগোরাস থেকে
  - **মান** — শুধু কোণ জানলেই চলে
    - **পাঁচ কোণের ছক** — $0^\circ$ থেকে $90^\circ$
    - **পূরক কোণ** — $\theta$ ও $90^\circ-\theta$
:::

::: formula ছয়টি অনুপাত ও তাদের সম্পর্ক
$$\begin{aligned}
\sin\theta&=\frac{\text{বিপরীত}}{\text{অতিভুজ}} & \cos\theta&=\frac{\text{সন্নিহিত}}{\text{অতিভুজ}} & \tan\theta&=\frac{\text{বিপরীত}}{\text{সন্নিহিত}}=\frac{\sin\theta}{\cos\theta} \\[6pt]
\operatorname{cosec}\theta&=\frac1{\sin\theta} & \sec\theta&=\frac1{\cos\theta} & \cot\theta&=\frac1{\tan\theta}=\frac{\cos\theta}{\sin\theta}
\end{aligned}$$
:::

::: formula তিনটি অভেদ ও তাদের রূপ
| মূল অভেদ | অন্য রূপ | উৎপাদক রূপ |
|---|---|---|
| $\sin^2\theta+\cos^2\theta=1$ | $1-\sin^2\theta=\cos^2\theta$ | $(1+\sin\theta)(1-\sin\theta)=\cos^2\theta$ |
| $\sec^2\theta=1+\tan^2\theta$ | $\sec^2\theta-1=\tan^2\theta$ | $(\sec\theta+\tan\theta)(\sec\theta-\tan\theta)=1$ |
| $\operatorname{cosec}^2\theta=1+\cot^2\theta$ | $\operatorname{cosec}^2\theta-1=\cot^2\theta$ | $(\operatorname{cosec}\theta+\cot\theta)(\operatorname{cosec}\theta-\cot\theta)=1$ |
:::

::: formula বিশেষ কোণের মান
| অনুপাত | $0^\circ$ | $30^\circ$ | $45^\circ$ | $60^\circ$ | $90^\circ$ |
|---|---|---|---|---|---|
| $\sin$ | $0$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $\dfrac{\sqrt3}2$ | $1$ |
| $\cos$ | $1$ | $\dfrac{\sqrt3}2$ | $\dfrac1{\sqrt2}$ | $\dfrac12$ | $0$ |
| $\tan$ | $0$ | $\dfrac1{\sqrt3}$ | $1$ | $\sqrt3$ | অসংজ্ঞায়িত |
| $\cot$ | অসংজ্ঞায়িত | $\sqrt3$ | $1$ | $\dfrac1{\sqrt3}$ | $0$ |
| $\sec$ | $1$ | $\dfrac2{\sqrt3}$ | $\sqrt2$ | $2$ | অসংজ্ঞায়িত |
| $\operatorname{cosec}$ | অসংজ্ঞায়িত | $2$ | $\sqrt2$ | $\dfrac2{\sqrt3}$ | $1$ |
:::

::: formula পূরক কোণ
$$\begin{aligned}
\sin(90^\circ-\theta)&=\cos\theta & \tan(90^\circ-\theta)&=\cot\theta & \sec(90^\circ-\theta)&=\operatorname{cosec}\theta \\
\cos(90^\circ-\theta)&=\sin\theta & \cot(90^\circ-\theta)&=\tan\theta & \operatorname{cosec}(90^\circ-\theta)&=\sec\theta
\end{aligned}$$
:::

::: cards কোন প্রশ্নে কী করবে
- **একটি অনুপাত দেওয়া**
  ত্রিভুজ আঁকো, পিথাগোরাস দিয়ে তৃতীয় বাহু বের করো, তারপর বাকি অনুপাত লেখো।
- **অভেদ প্রমাণ**
  জটিল পক্ষ থেকে শুরু; $\sin,\cos$-এ বদলাও, লসাগু নাও, অভেদ বসাও।
- **মূলচিহ্ন আছে**
  ভেতরের লব ও হরকে হরের অনুবন্ধী দিয়ে গুণ করো।
- **যোগফল দেওয়া, বিয়োগফল চাই**
  উৎপাদক রূপ লাগাও: গুণফল $1$।
- **$\dfrac{\cos A-\sin A}{\cos A+\sin A}$ আকার**
  যোজন-বিয়োজন করো।
- **$A+B$ ও $A-B$ দেওয়া**
  ছক মিলিয়ে দুটি সমীকরণ বানাও, তারপর যোগ ও বিয়োগ করো।
- **বর্গযুক্ত সমীকরণ**
  এক অনুপাতে এনে উৎপাদক করো; শেষে কোণের শর্ত মেলাও।
:::

::: warn যেসব ভুলে নম্বর কাটা যায়
- সমকোণ সব সময় $B$ বিন্দুতে ধরে নেওয়া। আগে সমকোণ, পরে বেছে নেওয়া কোণ দেখে বাহুর নাম দাও।
- $\cos$-এর উল্টো $\operatorname{cosec}$ লেখা। ঠিক জোড়া: $\sin$–$\operatorname{cosec}$, $\cos$–$\sec$, $\tan$–$\cot$।
- $\sin^2\theta+\cos^2\theta=1$ থেকে $\sin\theta+\cos\theta=1$ লেখা।
- $\sin2A$-কে $2\sin A$, কিংবা $\sin(A+B)$-কে $\sin A+\sin B$ লেখা।
- $\tan90^\circ$, $\sec90^\circ$, $\cot0^\circ$ বা $\operatorname{cosec}0^\circ$-এর মান $0$ লেখা; এগুলো অসংজ্ঞায়িত।
- সমীকরণে $(1-\sin\theta)$-এর মতো উৎপাদক দিয়ে ভাগ করে সমাধান হারানো, অথবা শর্ত না দেখে বাড়তি কোণ রেখে দেওয়া।
:::

::: summary পরীক্ষার আগে ৫ মিনিট
- ছয়টি অনুপাতের সংজ্ঞা ও তিনটি উল্টানো জোড়া না দেখে লিখতে পারি।
- তিনটি অভেদ ও প্রতিটির উৎপাদক রূপ মনে আছে।
- $0,1,2,3,4$ কে $4$ দিয়ে ভাগ করে বর্গমূল নিয়ে $\sin$-এর সারি, আর তা উল্টে $\cos$-এর সারি বানাতে পারি।
- কোন চারটি মান অসংজ্ঞায়িত, তা জানি।
- পূরক কোণে $\sin\leftrightarrow\cos$, $\tan\leftrightarrow\cot$, $\sec\leftrightarrow\operatorname{cosec}$ বদল হয়।
- বর্গমূল নেওয়ার সময় “সূক্ষ্মকোণ, তাই ধনাত্মক” কারণটি লিখব।
- প্রমাণের শেষে “(প্রমাণিত)”, মান নির্ণয়ের শেষে একক ও শর্তের যাচাই লিখব।
:::
