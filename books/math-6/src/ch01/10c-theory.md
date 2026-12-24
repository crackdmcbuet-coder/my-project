### ভগ্নাংশের সরলীকরণ

একটি রাশিতে যোগ, বিয়োগ, গুণ, ভাগ, 'এর' ও বন্ধনী একসাথে থাকলে ধাপে ধাপে কাজ করে একটিমাত্র মান বের করাই **সরলীকরণ**।

::: concept ক্রম মানতে হয় কেন?
তোমার কাছে $2$ টাকা ছিল। তারপর $3$টি চকলেট বেচে প্রতিটির জন্য $4$ টাকা পেলে। মোট কত হলো? হিসাবটি $2+3\times4$।

- আগে গুণ করলে: $2+12=14$ টাকা (**ঠিক**)
- আগে যোগ করলে: $5\times4=20$ টাকা (**ভুল**)

একই রাশি থেকে সবাই যেন একই উত্তর পায়, সেজন্য কাজের একটি নির্দিষ্ট ক্রম ঠিক করা আছে।
:::

<div style="break-inside:avoid">

::: steps কাজের ক্রম: BODMAS
1. **B, বন্ধনী (Brackets):** সবার আগে বন্ধনীর ভিতরের কাজ।
2. **O, এর (Of):** 'এর' মানে গুণ, কিন্তু এটি সাধারণ ভাগ ও গুণের আগে করতে হয়।
3. **D, ভাগ (Division):** $\div$ এর ডানের ভগ্নাংশটি উল্টে গুণ করো।
4. **M, গুণ (Multiplication):** $\times$ চিহ্নের কাজ।
5. **A, যোগ (Addition):** সমহর করে $+$ চিহ্নের পদগুলো যোগ।
6. **S, বিয়োগ (Subtraction):** শেষে $-$ চিহ্নের পদগুলো বাদ দাও।
:::

</div>

::: cards বন্ধনী তিন রকম, খুলতে হয় ভিতর থেকে বাইরে
- **১ম বন্ধনী $(\ )$**
  সবচেয়ে ভিতরে থাকে, সবার আগে এর কাজ।
- **২য় বন্ধনী $\{\ \}$**
  $(\ )$ এর কাজ শেষ হলে এর পালা।
- **৩য় বন্ধনী $[\ ]$**
  সবচেয়ে বাইরে থাকে, সবার শেষে এর কাজ।
:::

::: formula বন্ধনীর আগে কোনো চিহ্ন না থাকলে

<div style="break-inside:avoid">

বন্ধনীর ঠিক আগে কোনো চিহ্ন না থাকলে সেখানে **'এর'** আছে ধরে নিতে হয়। যেমন,

$$\frac25\left(\frac12+\frac13\right)=\frac25\text{ এর }\left(\frac12+\frac13\right)=\frac25\text{ এর }\frac56=\frac13$$

</div>

:::

::: compare 'এর' আর '×' এক জিনিস নয়
| বিষয় | 'এর' থাকলে | '×' থাকলে |
|---|---|---|
| রাশি | $\dfrac12\div\dfrac13\text{ এর }\dfrac34$ | $\dfrac12\div\dfrac13\times\dfrac34$ |
| আগে কোন কাজ | $\dfrac13\text{ এর }\dfrac34=\dfrac14$ | $\dfrac12\div\dfrac13=\dfrac12\times\dfrac31=\dfrac32$ |
| তারপর | $\dfrac12\div\dfrac14=\dfrac12\times\dfrac41$ | $\dfrac32\times\dfrac34$ |
| ফল | $2$ | $\dfrac98=1\dfrac18$ |
:::

::: warn যোগ-বিয়োগে চিহ্ন হারিয়ে ফেলো না
$10-3+2$ এর মান $9$, কিন্তু $10-(3+2)=5$। বিয়োগ চিহ্ন শুধু তার ঠিক ডানের $3$ এর জন্য, $2$ এর জন্য নয়।

তাই যোগ আগে করতে হলে **$+$ চিহ্নের** সংখ্যাগুলো একসাথে নাও ($10+2=12$), তারপর $-$ চিহ্নের সংখ্যাগুলো বাদ দাও ($12-3=9$)। বাম থেকে ডানে এক এক করে গেলেও একই ফল: $10-3=7$, $7+2=9$।
:::

::: example উদাহরণ ৭
সরল করো: $1\dfrac34-\dfrac34\text{ এর }\dfrac13\div\dfrac58-3\dfrac12+2\dfrac14$

::: sol

<div style="break-inside:avoid">

বন্ধনী নেই। তাই ক্রম হবে: 'এর' → ভাগ → যোগ ও বিয়োগ।

$$\begin{aligned}
&1\frac34-\frac34\text{ এর }\frac13\div\frac58-3\frac12+2\frac14\\[4pt]
&=\frac74-\frac34\text{ এর }\frac13\div\frac58-\frac72+\frac94 &&\text{[মিশ্র থেকে অপ্রকৃত]}\\[4pt]
&=\frac74-\frac14\div\frac58-\frac72+\frac94 &&\text{['এর' এর কাজ]}\\[4pt]
&=\frac74-\frac14\times\frac85-\frac72+\frac94 &&\text{[ভাজক উল্টে গুণ]}\\[4pt]
&=\frac74-\frac25-\frac72+\frac94 &&\text{[কাটাকাটি]}\\[4pt]
&=\frac{35-8-70+45}{20} &&\text{[4, 5, 2, 4 এর ল.সা.গু. 20]}\\[6pt]
&=\frac{80-78}{20} &&\text{[35+45=80, 8+70=78]}\\[6pt]
&=\frac2{20}=\frac1{10}
\end{aligned}$$

</div>

**উত্তর:** $\dfrac1{10}$
:::
:::

::: tip লবে যোগ-বিয়োগের সহজ কৌশল
$35-8-70+45$ এর মতো লবে মাঝপথে ছোট সংখ্যা থেকে বড় সংখ্যা বাদ দিতে হতে পারে। তাই আগে $+$ চিহ্নের সব সংখ্যা যোগ করো ($35+45=80$), তারপর $-$ চিহ্নের সব সংখ্যা যোগ করো ($8+70=78$), শেষে বিয়োগ করো ($80-78=2$)।
:::

<div style="break-inside:avoid">

::: example বন্ধনী খোলার প্রথম অনুশীলন
সরল করো: $\dfrac12\left[3-\left\{1\dfrac12-\left(\dfrac34-\dfrac12\right)\right\}\right]$

::: sol
$$\begin{aligned}
&\frac12\left[3-\left\{1\frac12-\left(\frac34-\frac12\right)\right\}\right]\\[4pt]
&=\frac12\left[3-\left\{\frac32-\frac{3-2}4\right\}\right] &&\text{[১ম বন্ধনীর কাজ]}\\[4pt]
&=\frac12\left[3-\left\{\frac32-\frac14\right\}\right]\\[4pt]
&=\frac12\left[3-\frac{6-1}4\right] &&\text{[২য় বন্ধনীর কাজ]}\\[4pt]
&=\frac12\left[3-\frac54\right]\\[4pt]
&=\frac12\text{ এর }\frac{12-5}4 &&\text{[৩য় বন্ধনীর কাজ]}\\[4pt]
&=\frac12\text{ এর }\frac74=\frac78
\end{aligned}$$

**উত্তর:** $\dfrac78$
:::
:::

</div>

::: warn বন্ধনীর অঙ্কে যে ভুলগুলো বেশি হয়
- $4-\dfrac14\left\{\dfrac83\right\}$ দেখে আগে $4-\dfrac14$ করে ফেলা **ভুল**। $\dfrac14$ ও বন্ধনীর মাঝে 'এর' আছে, সেটি বিয়োগের আগে।
- বন্ধনীর ভিতরের কাজ শেষ না করে বাইরের কাজ ধরা **ভুল**।
- ভাগের সময় $\div$ চিহ্নের **ডানের** ভগ্নাংশটি উল্টাতে হয়, বামেরটি নয়।
- মিশ্র ভগ্নাংশ রেখে গুণ বা ভাগ শুরু কোরো না; আগে অপ্রকৃত ভগ্নাংশ করে নাও।
:::

<div style="break-inside:avoid">

::: example উদাহরণ ৮
সরল করো: $\dfrac35\left[4-\dfrac14\left\{4-\dfrac25\left(4-\dfrac12-\dfrac16\right)\right\}\right]$

::: sol
তিনটি বন্ধনীর আগেই কোনো চিহ্ন নেই, শুধু ভগ্নাংশ আছে। তাই প্রতিটির আগে 'এর' ধরতে হবে। ভিতর থেকে বাইরে এগোই।

::: fig চিত্র: ভিতরের বাক্সের ফল বাইরের বাক্সে বসে (নিচের সমাধানের সাথে মিলিয়ে দেখো)
<svg viewBox="0 0 560 330" width="500" class="anim">
<rect x="10" y="10" width="540" height="310" rx="10" class="fillW"/>
<rect x="40" y="40" width="480" height="230" rx="10" class="fillA sA"/>
<rect x="75" y="75" width="410" height="145" rx="10" class="fillB sB"/>
<rect x="115" y="110" width="330" height="62" rx="10" class="fillC sC"/>
<text x="280" y="30" class="bn" text-anchor="middle">সবার বাইরে: 3/5 এর</text>
<text x="280" y="62" class="bn tA" text-anchor="middle">[ ] তৃতীয় বন্ধনী</text>
<text x="280" y="97" class="bn tB" text-anchor="middle">{ } দ্বিতীয় বন্ধনী</text>
<text x="280" y="132" class="bn tC" text-anchor="middle">( ) প্রথম বন্ধনী</text>
<text x="280" y="158" class="bn b s1" text-anchor="middle">4 − 1/2 − 1/6 = 10/3</text>
<text x="280" y="205" class="bn b s2" text-anchor="middle">4 − 2/5 এর 10/3 = 8/3</text>
<text x="280" y="254" class="bn b s3" text-anchor="middle">4 − 1/4 এর 8/3 = 10/3</text>
<text x="280" y="303" class="bn b s4" text-anchor="middle">3/5 এর 10/3 = 2</text>
</svg>
:::

$$\begin{aligned}
&\frac35\left[4-\frac14\left\{4-\frac25\left(4-\frac12-\frac16\right)\right\}\right]\\[4pt]
&=\frac35\left[4-\frac14\left\{4-\frac25\left(\frac{24-3-1}6\right)\right\}\right] &&\text{[1, 2, 6 এর ল.সা.গু. 6]}\\[4pt]
&=\frac35\left[4-\frac14\left\{4-\frac25\text{ এর }\frac{20}6\right\}\right] &&\text{[১ম বন্ধনী শেষ; 20/6 = 10/3]}\\[4pt]
&=\frac35\left[4-\frac14\left\{4-\frac43\right\}\right] &&\text{['এর' এর কাজ]}\\[4pt]
&=\frac35\left[4-\frac14\left\{\frac{12-4}3\right\}\right]\\[4pt]
&=\frac35\left[4-\frac14\text{ এর }\frac83\right] &&\text{[২য় বন্ধনী শেষ]}\\[4pt]
&=\frac35\left[4-\frac23\right] &&\text{['এর' এর কাজ]}\\[4pt]
&=\frac35\left[\frac{12-2}3\right]\\[4pt]
&=\frac35\text{ এর }\frac{10}3 &&\text{[৩য় বন্ধনী শেষ]}\\[4pt]
&=2
\end{aligned}$$

**উত্তর:** $2$
:::
:::

</div>

