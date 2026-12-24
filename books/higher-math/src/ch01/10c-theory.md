### ফাংশন বর্ণনার তিনটি উপায়

একই ফাংশনকে সূত্র দিয়ে, ক্রমজোড়ের সেট দিয়ে, অথবা তীর চিত্র দিয়ে বর্ণনা করা যায়। পরের তিনটি উদাহরণে তিনটি উপায় দেখো।

::: example উদাহরণ ২১ (সূত্র দিয়ে)
$f: x\to 2x+1,\ x\in Z$ ফাংশনটি $Z$ হতে $Z$ এ বর্ণিত। এর ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
$x$ এর প্রতিবিম্ব $y=f(x)=2x+1$। $x$ পূর্ণসংখ্যা হলে $2x+1$ ও একটি নির্দিষ্ট পূর্ণসংখ্যা, তাই $f$ সত্যিই $Z$ হতে $Z$ এ একটি ফাংশন।

**ডোমেন:** $x$ সব পূর্ণসংখ্যাই হতে পারে, $\therefore$ ডোম $f=Z$

**রেঞ্জ:** কয়েকটি মান দেখি:

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $f(x)=2x+1$ | $-5$ | $-3$ | $-1$ | $1$ | $3$ | $5$ | $7$ |

সবই বিজোড়। এটি যে সবসময় ঠিক, তা দুই দিক থেকে দেখাই:

- $2x$ জোড়, তাই $2x+1$ সবসময় বিজোড়। অর্থাৎ রেঞ্জে বিজোড় ছাড়া কিছু নেই।
- $y$ যেকোনো বিজোড় পূর্ণসংখ্যা হলে $y-1$ জোড়, তাই $x=\dfrac{y-1}{2}$ পূর্ণসংখ্যা এবং $f(x)=2\cdot\dfrac{y-1}{2}+1=y$। অর্থাৎ কোনো বিজোড় সংখ্যাই রেঞ্জ থেকে বাদ পড়ে না।

**উত্তর:** ডোম $f=Z$; রেঞ্জ $f=\{y: y=2x+1,\ x\in Z\}=$ সকল বিজোড় পূর্ণসংখ্যার সেট।
:::

::: fig চিত্র: $x=-3$ থেকে $2$ পর্যন্ত $f(x)=2x+1$; তীরগুলো শুধু বিজোড় সংখ্যায় (সবুজ) পৌঁছায়, জোড় সংখ্যা বাদ পড়ে
<svg viewBox="0 0 556 200" width="500" class="anim">
<line x1="20" y1="50" x2="520" y2="50" class="arrow2"/>
<line x1="20" y1="160" x2="520" y2="160" class="arrow2"/>
<text x="538" y="55" class="lbl" text-anchor="middle">x</text>
<text x="538" y="165" class="lbl" text-anchor="middle">y</text>
<circle cx="66" cy="50" r="3" class="dot"/>
<text x="66" y="34" class="num" text-anchor="middle">−6</text>
<circle cx="66" cy="160" r="3" class="dot"/>
<text x="66" y="188" class="num" text-anchor="middle">−6</text>
<circle cx="100" cy="50" r="3" class="dot"/>
<text x="100" y="34" class="num" text-anchor="middle">−5</text>
<circle cx="100" cy="160" r="3" class="dot"/>
<text x="100" y="188" class="num tC b" text-anchor="middle">−5</text>
<circle cx="134" cy="50" r="3" class="dot"/>
<text x="134" y="34" class="num" text-anchor="middle">−4</text>
<circle cx="134" cy="160" r="3" class="dot"/>
<text x="134" y="188" class="num" text-anchor="middle">−4</text>
<circle cx="168" cy="50" r="3" class="dot"/>
<text x="168" y="34" class="num" text-anchor="middle">−3</text>
<circle cx="168" cy="160" r="3" class="dot"/>
<text x="168" y="188" class="num tC b" text-anchor="middle">−3</text>
<circle cx="202" cy="50" r="3" class="dot"/>
<text x="202" y="34" class="num" text-anchor="middle">−2</text>
<circle cx="202" cy="160" r="3" class="dot"/>
<text x="202" y="188" class="num" text-anchor="middle">−2</text>
<circle cx="236" cy="50" r="3" class="dot"/>
<text x="236" y="34" class="num" text-anchor="middle">−1</text>
<circle cx="236" cy="160" r="3" class="dot"/>
<text x="236" y="188" class="num tC b" text-anchor="middle">−1</text>
<circle cx="270" cy="50" r="3" class="dot"/>
<text x="270" y="34" class="num" text-anchor="middle">0</text>
<circle cx="270" cy="160" r="3" class="dot"/>
<text x="270" y="188" class="num" text-anchor="middle">0</text>
<circle cx="304" cy="50" r="3" class="dot"/>
<text x="304" y="34" class="num" text-anchor="middle">1</text>
<circle cx="304" cy="160" r="3" class="dot"/>
<text x="304" y="188" class="num tC b" text-anchor="middle">1</text>
<circle cx="338" cy="50" r="3" class="dot"/>
<text x="338" y="34" class="num" text-anchor="middle">2</text>
<circle cx="338" cy="160" r="3" class="dot"/>
<text x="338" y="188" class="num" text-anchor="middle">2</text>
<circle cx="372" cy="50" r="3" class="dot"/>
<text x="372" y="34" class="num" text-anchor="middle">3</text>
<circle cx="372" cy="160" r="3" class="dot"/>
<text x="372" y="188" class="num tC b" text-anchor="middle">3</text>
<circle cx="406" cy="50" r="3" class="dot"/>
<text x="406" y="34" class="num" text-anchor="middle">4</text>
<circle cx="406" cy="160" r="3" class="dot"/>
<text x="406" y="188" class="num" text-anchor="middle">4</text>
<circle cx="440" cy="50" r="3" class="dot"/>
<text x="440" y="34" class="num" text-anchor="middle">5</text>
<circle cx="440" cy="160" r="3" class="dot"/>
<text x="440" y="188" class="num tC b" text-anchor="middle">5</text>
<circle cx="474" cy="50" r="3" class="dot"/>
<text x="474" y="34" class="num" text-anchor="middle">6</text>
<circle cx="474" cy="160" r="3" class="dot"/>
<text x="474" y="188" class="num" text-anchor="middle">6</text>
<line x1="272.1" y1="56.7" x2="301.3" y2="151.4" class="arrow hl s1"/>
<circle cx="304" cy="160" r="5.5" class="fillC sC s1"/>
<line x1="307.7" y1="56.0" x2="367.3" y2="152.3" class="arrow hl s2"/>
<circle cx="372" cy="160" r="5.5" class="fillC sC s2"/>
<line x1="236.0" y1="57.0" x2="236.0" y2="151.0" class="arrow hl s3"/>
<circle cx="236" cy="160" r="5.5" class="fillC sC s3"/>
<line x1="342.8" y1="55.1" x2="433.9" y2="153.4" class="arrow hl s4"/>
<circle cx="440" cy="160" r="5.5" class="fillC sC s4"/>
<line x1="199.9" y1="56.7" x2="170.7" y2="151.4" class="arrow hl s5"/>
<circle cx="168" cy="160" r="5.5" class="fillC sC s5"/>
<line x1="164.3" y1="56.0" x2="104.7" y2="152.3" class="arrow hl s6"/>
<circle cx="100" cy="160" r="5.5" class="fillC sC s6"/>
</svg>
:::
:::

এখানে কোডোমেন $Z$, কিন্তু রেঞ্জ শুধু বিজোড় সংখ্যা। যেমন $8\in Z$ এর কোনো প্রাক প্রতিবিম্ব নেই, কারণ $2x+1=8$ হলে $x=\dfrac72\notin Z$।

::: example উদাহরণ ২২ (ক্রমজোড়ের সেট দিয়ে)
$F=\{(0,0),(1,1),(-1,1),(2,4),(-2,4),(3,9),(-3,9)\}$ একটি ফাংশন বর্ণনা করে কি? করলে এর ডোমেন, রেঞ্জ ও সূত্র নির্ণয় করো।

::: sol
**ফাংশন কি না:** প্রথম অংশকগুলো হলো $0,1,-1,2,-2,3,-3$; সাতটিই ভিন্ন। অর্থাৎ প্রত্যেক প্রথম অংশকের সঙ্গী একটিই। $\therefore F$ একটি ফাংশন।

**ডোমেন** হলো প্রথম অংশকগুলোর সেট:

$$\text{ডোম } F=\{0,1,-1,2,-2,3,-3\}$$

**রেঞ্জ** হলো দ্বিতীয় অংশকগুলোর সেট। $1$, $4$, $9$ দুবার করে এলেও সেটে একবারই লিখি:

$$\text{রেঞ্জ } F=\{0,1,4,9\}$$

**সূত্র:** প্রতিটি জোড়ে দ্বিতীয় অংশক প্রথম অংশকের বর্গ: $0=0^2$, $1=(\pm1)^2$, $4=(\pm2)^2$, $9=(\pm3)^2$।

$$\therefore F(x)=x^2,\qquad x\in \text{ডোম } F$$

**উত্তর:** $F$ একটি ফাংশন; ডোম $F=\{0,1,-1,2,-2,3,-3\}$, রেঞ্জ $F=\{0,1,4,9\}$ এবং $F(x)=x^2$।
:::
:::

::: formula ক্রমজোড়ের সেট কখন ফাংশন
একটি ক্রমজোড়ের সেট কেবল তখনই ফাংশন বর্ণনা করে, যখন তার **ভিন্ন ভিন্ন ক্রমজোড়ের প্রথম অংশক ভিন্ন**। তখন

- ডোমেন $=$ প্রথম অংশকগুলোর সেট,
- রেঞ্জ $=$ দ্বিতীয় অংশকগুলোর সেট।
:::

কারণটি সহজ: $(x,y_1)$ ও $(x,y_2)$ দুটি ভিন্ন জোড়ই সেটে থাকলে একই $x$ এর দুটি ইমেজ $y_1$ ও $y_2$ হয়ে যায়, যা ফাংশনের সংজ্ঞায় নিষিদ্ধ।

::: warn
দ্বিতীয় অংশক মিলে গেলে সমস্যা নেই! $(2,4)$ ও $(-2,4)$ একসাথে থাকতে পারে। সমস্যা হয় **প্রথম** অংশক মিললে। তাই আগের কাজের অন্বয় $R=\{(0,0),(1,1),(1,-1),(4,2),(4,-2),\ldots\}$ ফাংশন নয়: $(1,1)$ ও $(1,-1)$ দুটিতেই প্রথম অংশক $1$।
:::

::: example উদাহরণ ২৩ (তীর চিত্র দিয়ে)
উদাহরণ ২২ এর ফাংশন $F$ কে তীর চিত্রে দেখাও: (ক) কোডোমেন হিসেবে রেঞ্জ $B$ নিয়ে; (খ) কোডোমেন হিসেবে বড় একটি সেট $Y=\{0,1,2,\ldots,9\}$ নিয়ে।

::: sol
ডোমেন $A=\{0,1,-1,2,-2,3,-3\}$ এবং রেঞ্জ $B=\{0,1,4,9\}$। $A$ এর প্রত্যেক উপাদান থেকে ঠিক একটি তীর টেনে তার বর্গে শেষ করি।

::: fig চিত্র: একই ফাংশন $F(x)=x^2$, দুই রকম কোডোমেন; কোডোমেনে সবুজ সংখ্যাগুলো রেঞ্জ
<svg viewBox="0 0 540 356" width="500" class="anim">
<ellipse cx="58" cy="170" rx="38" ry="112" class="fillA sA s1"/>
<ellipse cx="208" cy="170" rx="38" ry="112" class="fillC sC s1"/>
<text x="58" y="48" class="lbl tA s1" text-anchor="middle">A</text>
<text x="208" y="49" class="lbl tC s1" text-anchor="middle">B</text>
<text x="133" y="342" class="bn" text-anchor="middle">(ক) কোডোমেন = রেঞ্জ</text>
<text x="64" y="97" class="num s2" text-anchor="end">0</text>
<text x="64" y="123" class="num s2" text-anchor="end">1</text>
<text x="64" y="149" class="num s2" text-anchor="end">−1</text>
<text x="64" y="175" class="num s2" text-anchor="end">2</text>
<text x="64" y="201" class="num s2" text-anchor="end">−2</text>
<text x="64" y="227" class="num s2" text-anchor="end">3</text>
<text x="64" y="253" class="num s2" text-anchor="end">−3</text>
<text x="212" y="97" class="num b tC s2" text-anchor="middle">0</text>
<text x="212" y="136" class="num b tC s2" text-anchor="middle">1</text>
<text x="212" y="188" class="num b tC s2" text-anchor="middle">4</text>
<text x="212" y="240" class="num b tC s2" text-anchor="middle">9</text>
<line x1="70.0" y1="92.0" x2="199.0" y2="92.0" class="arrow s3 sA"/>
<line x1="70.0" y1="118.0" x2="199.0" y2="128.0" class="arrow s4 sB"/>
<line x1="70.0" y1="144.0" x2="199.0" y2="134.0" class="arrow s4 sB"/>
<line x1="70.0" y1="170.0" x2="199.0" y2="180.0" class="arrow s5 sD"/>
<line x1="70.0" y1="196.0" x2="199.0" y2="186.0" class="arrow s5 sD"/>
<line x1="70.0" y1="222.0" x2="199.0" y2="232.0" class="arrow s6 sC"/>
<line x1="70.0" y1="248.0" x2="199.0" y2="238.0" class="arrow s6 sC"/>
<ellipse cx="320" cy="170" rx="38" ry="112" class="fillA sA s1"/>
<ellipse cx="480" cy="170" rx="38" ry="146" class="fillC sC s1"/>
<text x="320" y="48" class="lbl tA s1" text-anchor="middle">A</text>
<text x="480" y="15" class="lbl tC s1" text-anchor="middle">Y</text>
<text x="400" y="342" class="bn" text-anchor="middle">(খ) কোডোমেন বড়</text>
<text x="326" y="97" class="num s2" text-anchor="end">0</text>
<text x="326" y="123" class="num s2" text-anchor="end">1</text>
<text x="326" y="149" class="num s2" text-anchor="end">−1</text>
<text x="326" y="175" class="num s2" text-anchor="end">2</text>
<text x="326" y="201" class="num s2" text-anchor="end">−2</text>
<text x="326" y="227" class="num s2" text-anchor="end">3</text>
<text x="326" y="253" class="num s2" text-anchor="end">−3</text>
<text x="484" y="58" class="num b tC s2" text-anchor="middle">0</text>
<text x="484" y="84" class="num b tC s2" text-anchor="middle">1</text>
<text x="484" y="110" class="num s2" text-anchor="middle">2</text>
<text x="484" y="136" class="num s2" text-anchor="middle">3</text>
<text x="484" y="162" class="num b tC s2" text-anchor="middle">4</text>
<text x="484" y="188" class="num s2" text-anchor="middle">5</text>
<text x="484" y="214" class="num s2" text-anchor="middle">6</text>
<text x="484" y="240" class="num s2" text-anchor="middle">7</text>
<text x="484" y="266" class="num s2" text-anchor="middle">8</text>
<text x="484" y="292" class="num b tC s2" text-anchor="middle">9</text>
<line x1="332.0" y1="92.0" x2="471.0" y2="53.0" class="arrow s3 sA"/>
<line x1="332.0" y1="118.0" x2="471.0" y2="76.0" class="arrow s4 sB"/>
<line x1="332.0" y1="144.0" x2="471.0" y2="82.0" class="arrow s4 sB"/>
<line x1="332.0" y1="170.0" x2="471.0" y2="154.0" class="arrow s5 sD"/>
<line x1="332.0" y1="196.0" x2="471.0" y2="160.0" class="arrow s5 sD"/>
<line x1="332.0" y1="222.0" x2="471.0" y2="284.0" class="arrow s6 sC"/>
<line x1="332.0" y1="248.0" x2="471.0" y2="290.0" class="arrow s6 sC"/>
</svg>
:::

- **(ক)** $F: A\to B$: $B$ এর প্রতিটি উপাদানে অন্তত একটি তীর এসেছে; কোডোমেন $=$ রেঞ্জ।
- **(খ)** $F: A\to Y$: $B\subseteq Y$, তাই $Y$ ও কোডোমেন হতে পারে। $2,3,5,6,7,8$ এ কোনো তীর আসেনি, এদের প্রাক প্রতিবিম্ব নেই। রেঞ্জ এখনও $\{0,1,4,9\}$।

দুই চিত্রেই $A$ এর প্রতিটি উপাদান থেকে একটি ও কেবল একটি তীর বেরিয়েছে, তাই দুটিই ফাংশন।
:::
:::

::: steps তীর চিত্র দেখে ফাংশন চেনা
1. **বাম সেট দেখো:** এটিই ডোমেন। এর প্রতিটি উপাদান থেকে কয়টি তীর বেরিয়েছে, গোনো।
2. **শূন্য তীর?** কোনো উপাদান থেকে তীর না বেরোলে ফাংশন নয়।
3. **দুই বা বেশি তীর?** কোনো উপাদান থেকে একাধিক তীর বেরোলে ফাংশন নয়।
4. **সিদ্ধান্ত:** প্রতিটি থেকে ঠিক একটি তীর বেরোলে ফাংশন। ডান সেটে কয়টি তীর ঢুকল, তা দেখার দরকার নেই।
:::

::: example বাড়তি উদাহরণ খ: কোনটি ফাংশন?
$A=\{1,2,3\}$ ও $B=\{4,5,6\}$। নিচের কোন অন্বয়গুলো $A$ হতে $B$ এ ফাংশন? কারণসহ লেখো।

(ক) $R_1=\{(1,4),(2,5),(3,6)\}$

(খ) $R_2=\{(1,5),(2,5),(3,5)\}$

(গ) $R_3=\{(1,4),(1,5),(2,6),(3,6)\}$

(ঘ) $R_4=\{(1,4),(2,5)\}$

::: sol
::: fig চিত্র: চারটি অন্বয়ের তীর চিত্র; কমলা উপাদানে নিয়ম ভেঙেছে
<svg viewBox="0 0 548 188" width="510" class="anim">
<ellipse cx="36" cy="90" rx="20" ry="58" class="fillA sA"/>
<ellipse cx="104" cy="90" rx="20" ry="58" class="fillC sC"/>
<text x="70" y="20" class="lbl" text-anchor="middle">R<tspan font-size="11" dy="4">1</tspan></text>
<text x="36" y="63" class="num" text-anchor="middle">1</text>
<text x="104" y="63" class="num" text-anchor="middle">4</text>
<text x="36" y="95" class="num" text-anchor="middle">2</text>
<text x="104" y="95" class="num" text-anchor="middle">5</text>
<text x="36" y="127" class="num" text-anchor="middle">3</text>
<text x="104" y="127" class="num" text-anchor="middle">6</text>
<line x1="47.0" y1="58.0" x2="95.0" y2="58.0" class="arrow s1"/>
<line x1="47.0" y1="90.0" x2="95.0" y2="90.0" class="arrow s1"/>
<line x1="47.0" y1="122.0" x2="95.0" y2="122.0" class="arrow s1"/>
<text x="70" y="174" class="bn tC b s1" text-anchor="middle">ফাংশন</text>
<ellipse cx="172" cy="90" rx="20" ry="58" class="fillA sA"/>
<ellipse cx="240" cy="90" rx="20" ry="58" class="fillC sC"/>
<text x="206" y="20" class="lbl" text-anchor="middle">R<tspan font-size="11" dy="4">2</tspan></text>
<text x="172" y="63" class="num" text-anchor="middle">1</text>
<text x="240" y="63" class="num" text-anchor="middle">4</text>
<text x="172" y="95" class="num" text-anchor="middle">2</text>
<text x="240" y="95" class="num" text-anchor="middle">5</text>
<text x="172" y="127" class="num" text-anchor="middle">3</text>
<text x="240" y="127" class="num" text-anchor="middle">6</text>
<line x1="183.0" y1="58.0" x2="231.0" y2="85.0" class="arrow s2"/>
<line x1="183.0" y1="90.0" x2="231.0" y2="90.0" class="arrow s2"/>
<line x1="183.0" y1="122.0" x2="231.0" y2="95.0" class="arrow s2"/>
<text x="206" y="174" class="bn tC b s2" text-anchor="middle">ফাংশন</text>
<ellipse cx="308" cy="90" rx="20" ry="58" class="fillA sA"/>
<ellipse cx="376" cy="90" rx="20" ry="58" class="fillC sC"/>
<text x="342" y="20" class="lbl" text-anchor="middle">R<tspan font-size="11" dy="4">3</tspan></text>
<circle cx="308" cy="58" r="11" class="hl fillB s3"/>
<text x="308" y="63" class="num" text-anchor="middle">1</text>
<text x="376" y="63" class="num" text-anchor="middle">4</text>
<text x="308" y="95" class="num" text-anchor="middle">2</text>
<text x="376" y="95" class="num" text-anchor="middle">5</text>
<text x="308" y="127" class="num" text-anchor="middle">3</text>
<text x="376" y="127" class="num" text-anchor="middle">6</text>
<line x1="319.0" y1="58.0" x2="367.0" y2="58.0" class="arrow hl s3"/>
<line x1="319.0" y1="58.0" x2="367.0" y2="90.0" class="arrow hl s3"/>
<line x1="319.0" y1="90.0" x2="367.0" y2="119.5" class="arrow s3"/>
<line x1="319.0" y1="122.0" x2="367.0" y2="124.5" class="arrow s3"/>
<text x="342" y="174" class="bn tB b s3" text-anchor="middle">ফাংশন নয়</text>
<ellipse cx="444" cy="90" rx="20" ry="58" class="fillA sA"/>
<ellipse cx="512" cy="90" rx="20" ry="58" class="fillC sC"/>
<text x="478" y="20" class="lbl" text-anchor="middle">R<tspan font-size="11" dy="4">4</tspan></text>
<circle cx="444" cy="122" r="11" class="hl fillB s4"/>
<text x="444" y="63" class="num" text-anchor="middle">1</text>
<text x="512" y="63" class="num" text-anchor="middle">4</text>
<text x="444" y="95" class="num" text-anchor="middle">2</text>
<text x="512" y="95" class="num" text-anchor="middle">5</text>
<text x="444" y="127" class="num" text-anchor="middle">3</text>
<text x="512" y="127" class="num" text-anchor="middle">6</text>
<line x1="455.0" y1="58.0" x2="503.0" y2="58.0" class="arrow s4"/>
<line x1="455.0" y1="90.0" x2="503.0" y2="90.0" class="arrow s4"/>
<text x="478" y="174" class="bn tB b s4" text-anchor="middle">ফাংশন নয়</text>
</svg>
:::

**(ক)** $1$, $2$, $3$ প্রত্যেকের একটি করে ইমেজ আছে। **ফাংশন**; রেঞ্জ $\{4,5,6\}$।

**(খ)** প্রত্যেকের একটিই ইমেজ, সবার ক্ষেত্রেই তা $5$। **ফাংশন**; রেঞ্জ $\{5\}$।

**(গ)** $1$ এর দুটি ইমেজ $4$ ও $5$। **ফাংশন নয়**।

**(ঘ)** $3$ এর কোনো ইমেজ নেই। তাই $A$ হতে $B$ এ **ফাংশন নয়**। (তবে ডোমেন $\{1,2\}$ ধরলে $R_4$ একটি ফাংশন, কারণ এর প্রথম অংশক দুটি ভিন্ন।)

**উত্তর:** $R_1$ ও $R_2$ ফাংশন; $R_3$ ও $R_4$ নয়।
:::
:::

::: example বাড়তি উদাহরণ গ: ইমেজ, প্রাক প্রতিবিম্ব ও রেঞ্জ
$A=\{-2,-1,0,1,2\}$ এবং $g: A\to Z$ ফাংশনটি $g(x)=x^2-1$ দ্বারা বর্ণিত। (ক) রেঞ্জ $g$, (খ) $3$ এর প্রাক প্রতিবিম্ব, (গ) $5$ এর প্রাক প্রতিবিম্ব নির্ণয় করো।

::: sol
**(ক)** ডোমেনের প্রতিটি উপাদানের ইমেজ বের করি:

$$\begin{aligned}
g(-2)&=(-2)^2-1=3 \\
g(-1)&=(-1)^2-1=0 \\
g(0)&=0^2-1=-1 \\
g(1)&=1^2-1=0 \\
g(2)&=2^2-1=3
\end{aligned}$$

$\therefore$ রেঞ্জ $g=\{-1,0,3\}$

**(খ)** $g(x)=3$ হলে $x^2-1=3$, বা $x^2=4$, বা $x=\pm2$। দুটিই $A$ তে আছে, তাই $3$ এর প্রাক প্রতিবিম্ব $-2$ ও $2$।

**(গ)** $g(x)=5$ হলে $x^2=6$, বা $x=\pm\sqrt6\notin A$। তাই $5$ এর কোনো প্রাক প্রতিবিম্ব নেই।

**উত্তর:** (ক) $\{-1,0,3\}$; (খ) $-2$ ও $2$; (গ) নেই।
:::
:::

::: tip
ইমেজ চাইলে $x$ এর জায়গায় মান **বসাও**; প্রাক প্রতিবিম্ব চাইলে $f(x)=y$ সমীকরণটি **সমাধান করো**, তারপর পাওয়া $x$ ডোমেনে আছে কি না মিলিয়ে নাও।
:::
