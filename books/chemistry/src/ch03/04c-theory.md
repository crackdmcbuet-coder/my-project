### পরমাণুতে ইলেকট্রন বিন্যাসের নীতি

ইলেকট্রন বিন্যাস তিনটি নীতি মেনে হয়। বিস্তারিত আলোচনা উচ্চ মাধ্যমিকে পাবে; এখন নাম আর মূল কথাটুকু জানলেই চলবে।

::: cards তিনটি নীতি
- **১. পাওলির বর্জন নীতি**
  একই পরমাণুর কোনো দুটি ইলেকট্রনের অবস্থা হুবহু এক হতে পারে না। তাই একটি উপশক্তিস্তরে ইচ্ছেমতো ইলেকট্রন ঢুকতে পারে না, সীমা থাকে।
- **২. আউফ-বাউ নীতি**
  ইলেকট্রন আগে সবচেয়ে কম শক্তির অরবিটালে ঢোকে, তারপর ধাপে ধাপে বেশি শক্তির অরবিটালে।
- **৩. হুন্ডস এর সূত্র**
  p, d-এর মতো একই উপশক্তিস্তরের ভেতরে ইলেকট্রনগুলো যতটা সম্ভব ছড়িয়ে, একা একা বসে; তারপর জোড়া বাঁধে।
:::

::: concept পানি আগে নিচের পাত্রে জমে
সিঁড়ির ধাপে ধাপে বাটি রাখা আছে। নিচ থেকে পানি ভরলে সবচেয়ে নিচের বাটি আগে ভরে, তারপর তার ওপরেরটি। অরবিটালগুলোও শক্তির সিঁড়িতে সাজানো বাটি। কোন বাটি কত উঁচুতে, তা বলে দেয় $(n+l)$-এর মান।
:::

::: formula $(n+l)$ নিয়ম
1. যে অরবিটালের $(n+l)$ কম, তার শক্তি কম; সেখানে ইলেকট্রন **আগে** ঢোকে।
2. দুটি অরবিটালের $(n+l)$ সমান হলে যার $n$ কম, তার শক্তি কম; সেখানে ইলেকট্রন **আগে** ঢোকে।

এখানে $n$ = প্রধান শক্তিস্তরের মান, $l$ = উপশক্তিস্তরের মান (s: $0$, p: $1$, d: $2$, f: $3$)।
:::

::: example উদাহরণ ২: 4s আগে, না 3d আগে?
::: sol
| অরবিটাল | $n$ | $l$ | $n+l$ |
|---|---|---|---|
| 4s | $4$ | $0$ | $4+0 = 4$ |
| 3d | $3$ | $2$ | $3+2 = 5$ |

4s-এর $(n+l)$ কম, তাই 4s-এর শক্তি কম।

**উত্তর:** ইলেকট্রন আগে 4s-এ, পরে 3d-তে ঢোকে।
:::
:::

::: example উদাহরণ ৩: 3d আগে, না 4p আগে?
::: sol
| অরবিটাল | $n$ | $l$ | $n+l$ |
|---|---|---|---|
| 3d | $3$ | $2$ | $3+2 = 5$ |
| 4p | $4$ | $1$ | $4+1 = 5$ |

$(n+l)$ সমান। এবার $n$ দেখো: 3d-এর $n = 3$, 4p-এর $n = 4$। 3d-এর $n$ ছোট, তাই 3d-এর শক্তি কম।

**উত্তর:** ইলেকট্রন আগে 3d-তে, পরে 4p-তে ঢোকে।
:::
:::

::: fig চিত্র: শক্তির সিঁড়ি: 3p, 4s, 3d, 4p
<svg viewBox="0 0 515 302" width="480" class="anim">
<line x1="34" y1="250" x2="34" y2="30" class="arrow" style="stroke:#d23b3b;stroke-width:2"/>
<text x="44" y="26" class="bn b" text-anchor="start">শক্তি বাড়ে</text>
<rect x="54" y="196" width="108" height="54" rx="4" class="fillA sA s1"/>
<text x="108" y="218" class="num b big s1" text-anchor="middle">3p</text>
<text x="108" y="238" class="num s1" text-anchor="middle">3 + 1 = 4</text>
<rect x="166" y="150" width="108" height="100" rx="4" class="fillB sB s2"/>
<text x="220" y="172" class="num b big s2" text-anchor="middle">4s</text>
<text x="220" y="192" class="num s2" text-anchor="middle">4 + 0 = 4</text>
<rect x="278" y="104" width="108" height="146" rx="4" class="fillC sC s3"/>
<text x="332" y="126" class="num b big s3" text-anchor="middle">3d</text>
<text x="332" y="146" class="num s3" text-anchor="middle">3 + 2 = 5</text>
<rect x="390" y="58" width="108" height="192" rx="4" class="fillD sD s4"/>
<text x="444" y="80" class="num b big s4" text-anchor="middle">4p</text>
<text x="444" y="100" class="num s4" text-anchor="middle">4 + 1 = 5</text>
<text x="166" y="270" class="num b" text-anchor="middle">n + l = 4</text>
<text x="390" y="270" class="num b" text-anchor="middle">n + l = 5</text>
<line x1="58" y1="256" x2="272" y2="256" class="thin"/>
<line x1="282" y1="256" x2="498" y2="256" class="thin"/>
<text x="278" y="292" class="bn" text-anchor="middle">সমান হলে যার n ছোট, তার ধাপ নিচে</text>
</svg>
:::

::: example বাড়তি উদাহরণ: 5p, 6s ও 4f সাজাও
::: sol
$$\begin{aligned}
\mathrm{5p} &: n+l = 5+1 = 6 \\
\mathrm{6s} &: n+l = 6+0 = 6 \\
\mathrm{4f} &: n+l = 4+3 = 7
\end{aligned}$$

5p ও 6s-এর $(n+l)$ সমান, কিন্তু 5p-এর $n$ ছোট, তাই 5p আগে। 4f-এর $(n+l)$ সবচেয়ে বেশি, তাই সে সবার শেষে।

**উত্তর:** $\mathrm{5p < 6s < 4f}$
:::
:::

### অরবিটালের শক্তিক্রম

::: formula শক্তির ক্রম (কম থেকে বেশি)
$$\begin{aligned}
&\mathrm{1s < 2s < 2p < 3s < 3p < 4s < 3d < 4p < 5s < 4d < 5p} \\
&\mathrm{< 6s < 4f < 5d < 6p < 7s < 5f < 6d < 7p < 8s}
\end{aligned}$$
:::

মুখস্থ করার দরকার নেই, চিত্র ৩.০৪-এর মতো একটি ছক খাতার কোণে এঁকে নিলেই ক্রমটি পড়া যায়।

::: fig চিত্র ৩.০৪: তীর ধরে অরবিটালের শক্তিক্রম (তীর ১ থেকে ৮)
<svg viewBox="0 0 400 390" width="370" class="anim">
<line x1="147.5" y1="35" x2="63.5" y2="82.04" class="arrow s1" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="88.04" class="bn b s1" text-anchor="middle" style="fill:#d23b3b">১</text>
<line x1="147.5" y1="77" x2="63.5" y2="124.04" class="arrow s2" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="130.04" class="bn b s2" text-anchor="middle" style="fill:#d23b3b">২</text>
<line x1="222.5" y1="77" x2="63.5" y2="166.04" class="arrow s3" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="172.04" class="bn b s3" text-anchor="middle" style="fill:#d23b3b">৩</text>
<line x1="222.5" y1="119" x2="63.5" y2="208.04" class="arrow s4" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="214.04" class="bn b s4" text-anchor="middle" style="fill:#d23b3b">৪</text>
<line x1="297.5" y1="119" x2="63.5" y2="250.04" class="arrow s5" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="256.04" class="bn b s5" text-anchor="middle" style="fill:#d23b3b">৫</text>
<line x1="297.5" y1="161" x2="63.5" y2="292.04" class="arrow s6" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="298.04" class="bn b s6" text-anchor="middle" style="fill:#d23b3b">৬</text>
<line x1="372.5" y1="161" x2="63.5" y2="334.04" class="arrow s7" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="340.04" class="bn b s7" text-anchor="middle" style="fill:#d23b3b">৭</text>
<line x1="372.5" y1="203" x2="63.5" y2="376.04" class="arrow s8" style="stroke:#d23b3b;stroke-width:1.8"/>
<text x="53.5" y="382.04" class="bn b s8" text-anchor="middle" style="fill:#d23b3b">৮</text>
<circle cx="110" cy="56" r="15" class="fillB sB"/>
<text x="110" y="61" class="num b" text-anchor="middle">1s</text>
<circle cx="110" cy="98" r="15" class="fillB sB"/>
<text x="110" y="103" class="num b" text-anchor="middle">2s</text>
<circle cx="110" cy="140" r="15" class="fillB sB"/>
<text x="110" y="145" class="num b" text-anchor="middle">3s</text>
<circle cx="110" cy="182" r="15" class="fillB sB"/>
<text x="110" y="187" class="num b" text-anchor="middle">4s</text>
<circle cx="110" cy="224" r="15" class="fillB sB"/>
<text x="110" y="229" class="num b" text-anchor="middle">5s</text>
<circle cx="110" cy="266" r="15" class="fillB sB"/>
<text x="110" y="271" class="num b" text-anchor="middle">6s</text>
<circle cx="110" cy="308" r="15" class="fillB sB"/>
<text x="110" y="313" class="num b" text-anchor="middle">7s</text>
<circle cx="110" cy="350" r="15" class="fillB sB"/>
<text x="110" y="355" class="num b" text-anchor="middle">8s</text>
<circle cx="185" cy="98" r="15" class="fillA sA"/>
<text x="185" y="103" class="num b" text-anchor="middle">2p</text>
<circle cx="185" cy="140" r="15" class="fillA sA"/>
<text x="185" y="145" class="num b" text-anchor="middle">3p</text>
<circle cx="185" cy="182" r="15" class="fillA sA"/>
<text x="185" y="187" class="num b" text-anchor="middle">4p</text>
<circle cx="185" cy="224" r="15" class="fillA sA"/>
<text x="185" y="229" class="num b" text-anchor="middle">5p</text>
<circle cx="185" cy="266" r="15" class="fillA sA"/>
<text x="185" y="271" class="num b" text-anchor="middle">6p</text>
<circle cx="185" cy="308" r="15" class="fillA sA"/>
<text x="185" y="313" class="num b" text-anchor="middle">7p</text>
<circle cx="260" cy="140" r="15" class="fillC sC"/>
<text x="260" y="145" class="num b" text-anchor="middle">3d</text>
<circle cx="260" cy="182" r="15" class="fillC sC"/>
<text x="260" y="187" class="num b" text-anchor="middle">4d</text>
<circle cx="260" cy="224" r="15" class="fillC sC"/>
<text x="260" y="229" class="num b" text-anchor="middle">5d</text>
<circle cx="260" cy="266" r="15" class="fillC sC"/>
<text x="260" y="271" class="num b" text-anchor="middle">6d</text>
<circle cx="335" cy="182" r="15" class="fillR sR"/>
<text x="335" y="187" class="num b" text-anchor="middle">4f</text>
<circle cx="335" cy="224" r="15" class="fillR sR"/>
<text x="335" y="229" class="num b" text-anchor="middle">5f</text>
</svg>
:::

::: steps ছকটি নিজে আঁকো
1. **প্রথম কলাম:** 1s থেকে 8s পর্যন্ত ওপর থেকে নিচে লেখো।
2. **দ্বিতীয় কলাম:** 2s-এর পাশ থেকে শুরু করে 2p থেকে 7p।
3. **তৃতীয় কলাম:** 3s-এর সারি থেকে 3d থেকে 6d।
4. **চতুর্থ কলাম:** 4s-এর সারি থেকে 4f, 5f।
5. **তীর টানো:** ডান-ওপর থেকে বাম-নিচে সমান্তরাল তীর আঁকো।
6. **পড়ো:** সবার ওপরের তীর থেকে শুরু করে প্রতিটি তীরের লেজ থেকে মাথার দিকে পড়ে যাও।
:::

| তীর | তীরে যা যা পড়ে | $n+l$ |
|---|---|---|
| ১ | 1s | $1$ |
| ২ | 2s | $2$ |
| ৩ | 2p → 3s | $3$ |
| ৪ | 3p → 4s | $4$ |
| ৫ | 3d → 4p → 5s | $5$ |
| ৬ | 4d → 5p → 6s | $6$ |
| ৭ | 4f → 5d → 6p → 7s | $7$ |
| ৮ | 5f → 6d → 7p → 8s | $8$ |

লক্ষ করো, একই তীরের সব অরবিটালের $(n+l)$ সমান, আর তীর বরাবর এগোলে $n$ বাড়ে। তাই ছকটি আসলে $(n+l)$ নিয়মেরই ছবি।

### K, Ca, Sc ও Ti: ব্যতিক্রমের ব্যাখ্যা মিলল

| মৌল | ইলেকট্রন বিন্যাস | শেষ ইলেকট্রন |
|:---|:---|---|
| K(19) | $\mathrm{1s^2\,2s^2\,2p^6\,3s^2\,3p^6\,4s^1}$ | 4s-এ |
| Ca(20) | $\mathrm{1s^2\,2s^2\,2p^6\,3s^2\,3p^6\,4s^2}$ | 4s-এ |
| Sc(21) | $\mathrm{1s^2\,2s^2\,2p^6\,3s^2\,3p^6\,3d^1\,4s^2}$ | 3d-তে |
| Ti(22) | $\mathrm{1s^2\,2s^2\,2p^6\,3s^2\,3p^6\,3d^2\,4s^2}$ | 3d-তে |

- **পটাশিয়াম:** $18$টি ইলেকট্রনে 3p পর্যন্ত ভরে যায়। $19$তমটির সামনে 4s ও 3d; 4s-এর শক্তি কম, তাই সে 4s-এ যায়। 4s চতুর্থ শেলের অংশ, তাই মনে হয় সে "M ফাঁকা রেখে N-এ" গেছে।
- **ক্যালসিয়াম:** 4s-এ ধরে $2$টি। তাই $20$তমটিও 4s-এ বসে, 4s পূর্ণ হয়।
- **স্ক্যানডিয়াম:** 4s ভরা, তাই $21$তমটি তার পরের শক্তির অরবিটাল 3d-তে যায়। 3d তৃতীয় শেলের অংশ, তাই M-এ হয় $8+1 = 9$টি।
- **টাইটেনিয়াম:** $22$তমটিও 3d-তে; M-এ $10$টি।
