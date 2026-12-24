## ১.৩ সেট প্রক্রিয়ার প্রতিজ্ঞা ও প্রমাণ

সংখ্যার যোগ-গুণে যেমন $a+b=b+a$ বা $a(b+c)=ab+ac$ সব সময় খাটে, সেটের সংযোগ, ছেদ ও পূরকেরও তেমনি কিছু বাঁধা নিয়ম আছে। যে উক্তি সব সেটের জন্য সত্য এবং প্রমাণ করা যায়, তাকেই এখানে **প্রতিজ্ঞা** বলা হচ্ছে। এই অংশে আগে নিয়মগুলো চিনব ও উদাহরণ দিয়ে যাচাই করব, তারপর সেগুলো প্রমাণ করতে শিখব।

এই অংশে সর্বত্র $U$ সার্বিক সেট এবং $A,B,C$ তার উপসেট।

### সেট প্রক্রিয়ার কতিপয় প্রতিজ্ঞা

::: cards চারটি প্রধান বিধি এক নজরে
- **বিনিময়বিধি**
  কোন সেট আগে, কোনটি পরে — তাতে ফল বদলায় না।
- **সংযোগবিধি**
  একই চিহ্ন ($\cup$ বা $\cap$) পরপর থাকলে বন্ধনী যেখানেই দাও, ফল এক।
- **বণ্টনবিধি**
  বাইরের প্রক্রিয়াটি বন্ধনীর ভেতরের দুই সেটেই আলাদা করে ঢুকে যায়।
- **ডি মরগ্যানের সূত্র**
  পূরক ভেতরে ঢুকলে $\cup$ হয়ে যায় $\cap$, আর $\cap$ হয়ে যায় $\cup$।
:::

::: formula প্রধান চারটি বিধি
| বিধি | সংযোগের রূপ | ছেদের রূপ |
|:---|:---|:---|
| (ক) বিনিময়বিধি | $A\cup B=B\cup A$ | $A\cap B=B\cap A$ |
| (খ) সংযোগবিধি | $(A\cup B)\cup C=A\cup(B\cup C)$ | $(A\cap B)\cap C=A\cap(B\cap C)$ |
| (গ) বণ্টনবিধি | $A\cup(B\cap C)=(A\cup B)\cap(A\cup C)$ | $A\cap(B\cup C)=(A\cap B)\cup(A\cap C)$ |
| (ঘ) ডি মরগ্যানের সূত্র | $(A\cup B)'=A'\cap B'$ | $(A\cap B)'=A'\cup B'$ |
:::

::: tip
সংযোগের সাথে “অথবা”, ছেদের সাথে “এবং”, পূরকের সাথে “না” মিলিয়ে পড়ো। তাহলে প্রতিটি সূত্র একটি সাধারণ বাক্য হয়ে যায়। যেমন, $A\cup B=B\cup A$ মানে “$A$ তে অথবা $B$ তে” আর “$B$ তে অথবা $A$ তে” একই কথা।
:::

::: warn
বিনিময়বিধি অন্তরের বেলায় খাটে না। $A=\{1,2\}$, $B=\{2,3\}$ হলে $A\setminus B=\{1\}$, কিন্তু $B\setminus A=\{3\}$। তাই সাধারণভাবে $A\setminus B\neq B\setminus A$।
:::

::: formula (ঙ) অন্যান্য সূত্র
| ক্রম | সূত্র | কেন সত্য |
|:---|:---|:---|
| (১) | $A\cup A=A,\quad A\cap A=A$ | একই সেট দুবার নিলে নতুন কিছু যোগও হয় না, বাদও যায় না |
| (২) | $A\cup\varnothing=A,\quad A\cap\varnothing=\varnothing$ | $\varnothing$ এ যোগ করার মতো বা মিল হওয়ার মতো কোনো উপাদান নেই |
| (৩) | $A\cup U=U,\quad A\cap U=A$ | $A$ এর সব উপাদান আগে থেকেই $U$ তে আছে |
| (৪) | $A\subseteq B\Rightarrow B'\subseteq A'$ | যে $B$ তেই নেই, সে $B$ এর অংশ $A$ তেও নেই |
| (৫) | $A\subseteq B\Rightarrow A\cup B=B$ | $A$ যোগ করলে $B$ তে নতুন কিছু আসে না |
| (৬) | $A\subseteq B\Rightarrow A\cap B=A$ | $A$ এর সবাই $B$ তেও আছে, তাই সবাই সাধারণ |
| (৭) | $A\subseteq A\cup B$ | সংযোগে $A$ এর কেউ বাদ পড়ে না |
| (৮) | $A\cap B\subseteq A$ | সাধারণ উপাদান মানেই $A$ এর উপাদান |
| (৯) | $A\setminus B=A\cap B'$ | “$B$ তে নেই” আর “$B'$ এ আছে” একই কথা |
:::

(৪)–(৯) সূত্রের পুরো প্রমাণ এই অংশের পরের দিকে প্রতিজ্ঞা ও কাজের সমাধানে পাবে।

### বিনিময়বিধির যাচাইকরণ

::: concept ক্রম বদলালে কিছু যায় আসে না
দুই বন্ধুর গল্পের বই এক তাকে রাখলে, কার বই আগে রাখা হলো তাতে তাকের বইয়ের তালিকা বদলায় না। আবার দুজনের কাছেই আছে এমন বইয়ের তালিকাও একই থাকে, যার দিক থেকেই মেলানো শুরু করো।
:::

::: fig চিত্র: বামে গাঢ় অংশ $A\cup B$ এবং $B\cup A$ দুটিই; ডানে গাঢ় অংশ $A\cap B$ এবং $B\cap A$ দুটিই
<svg viewBox="0 0 508 170" width="500" class="anim">
<rect x="4" y="4" width="240" height="136" class="fillW s1"/>
<path d="M124.0 113.5A44 44 0 1 1 124.0 42.5A44 44 0 1 1 124.0 113.5z" fill-rule="evenodd" class="fillA nostroke s1"/>
<rect x="4" y="4" width="240" height="136" class="thin s1"/>
<circle cx="98" cy="78" r="44" class="s1"/>
<circle cx="150" cy="78" r="44" class="s1"/>
<text x="52" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="196" y="40" class="lbl s1" text-anchor="middle">B</text>
<text x="230" y="24" class="lbl s1" text-anchor="middle">U</text>
<text x="124" y="159" class="num b s1" text-anchor="middle">A ∪ B = B ∪ A</text>
<rect x="264" y="4" width="240" height="136" class="fillW s2"/>
<path d="M384.0 42.5A44 44 0 0 1 384.0 113.5A44 44 0 0 1 384.0 42.5z" fill-rule="evenodd" class="fillB nostroke s2"/>
<rect x="264" y="4" width="240" height="136" class="thin s2"/>
<circle cx="358" cy="78" r="44" class="s2"/>
<circle cx="410" cy="78" r="44" class="s2"/>
<text x="312" y="40" class="lbl s2" text-anchor="middle">A</text>
<text x="456" y="40" class="lbl s2" text-anchor="middle">B</text>
<text x="490" y="24" class="lbl s2" text-anchor="middle">U</text>
<text x="384" y="159" class="num b s2" text-anchor="middle">A ∩ B = B ∩ A</text>
</svg>
:::

::: example যাচাই: বিনিময়বিধি
$A=\{1,2,4\}$ এবং $B=\{2,3,5\}$ নিয়ে বিনিময়বিধি দুটি যাচাই করো।

::: sol
**সংযোগের জন্য:**
$$\begin{aligned}
A\cup B&=\{1,2,4\}\cup\{2,3,5\}=\{1,2,3,4,5\}\\
B\cup A&=\{2,3,5\}\cup\{1,2,4\}=\{1,2,3,4,5\}
\end{aligned}$$
$\therefore A\cup B=B\cup A$

**ছেদের জন্য:**
$$\begin{aligned}
A\cap B&=\{1,2,4\}\cap\{2,3,5\}=\{2\}\\
B\cap A&=\{2,3,5\}\cap\{1,2,4\}=\{2\}
\end{aligned}$$
$\therefore A\cap B=B\cap A$ (যাচাই করা হলো)
:::
:::

### সংযোগবিধির যাচাইকরণ

::: concept বন্ধনী কোথায়, তাতে কিছু যায় আসে না
তিন ঝুড়ির ফল এক ঝুড়িতে ঢালবে। আগে প্রথম দুটি মিশিয়ে পরে তৃতীয়টি ঢালো, কিংবা আগে শেষ দুটি মিশিয়ে প্রথমটিতে ঢালো — শেষে একই ফল পাবে। এ কারণেই বন্ধনী ছাড়া শুধু $A\cup B\cup C$ বা $A\cap B\cap C$ লেখা যায়।
:::

::: fig চিত্র: বামে তিন সেটের সংযোগ, ডানে তিন সেটের ছেদ; বন্ধনী যেভাবেই দাও, গাঢ় অংশ একই
<svg viewBox="0 0 450 190" width="480" class="anim">
<rect x="20" y="4" width="180" height="156" class="fillW s1"/>
<path d="M110.0 141.4A40 40 0 1 1 70.1 72.2A40 40 0 1 1 149.9 72.2A40 40 0 1 1 110.0 141.4z" fill-rule="evenodd" class="fillA nostroke s1"/>
<rect x="20" y="4" width="180" height="156" class="thin s1"/>
<circle cx="88" cy="108" r="40" class="s1"/>
<circle cx="132" cy="108" r="40" class="s1"/>
<circle cx="110" cy="70" r="40" class="s1"/>
<text x="47" y="146" class="lbl s1" text-anchor="middle">A</text>
<text x="173" y="146" class="lbl s1" text-anchor="middle">B</text>
<text x="66" y="40" class="lbl s1" text-anchor="middle">C</text>
<text x="187" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="110" y="179" class="num b s1" text-anchor="middle">(A ∪ B) ∪ C = A ∪ (B ∪ C)</text>
<rect x="250" y="4" width="180" height="156" class="fillW s2"/>
<path d="M340.0 74.6A40 40 0 0 1 357.9 105.8A40 40 0 0 1 322.1 105.8A40 40 0 0 1 340.0 74.6z" fill-rule="evenodd" class="fillB nostroke s2"/>
<rect x="250" y="4" width="180" height="156" class="thin s2"/>
<circle cx="318" cy="108" r="40" class="s2"/>
<circle cx="362" cy="108" r="40" class="s2"/>
<circle cx="340" cy="70" r="40" class="s2"/>
<text x="277" y="146" class="lbl s2" text-anchor="middle">A</text>
<text x="403" y="146" class="lbl s2" text-anchor="middle">B</text>
<text x="296" y="40" class="lbl s2" text-anchor="middle">C</text>
<text x="417" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="340" y="179" class="num b s2" text-anchor="middle">(A ∩ B) ∩ C = A ∩ (B ∩ C)</text>
</svg>
:::

::: example যাচাই: সংযোগবিধি
$A=\{a,b,c,d\}$, $B=\{b,c,f\}$ এবং $C=\{c,d,g\}$ নিয়ে সংযোগবিধি দুটি যাচাই করো।

::: sol
**সংযোগের জন্য:** আগে $B\cup C$ দিয়ে শুরু করি।
$$\begin{aligned}
B\cup C&=\{b,c,f\}\cup\{c,d,g\}=\{b,c,d,f,g\}\\
A\cup(B\cup C)&=\{a,b,c,d\}\cup\{b,c,d,f,g\}=\{a,b,c,d,f,g\}
\end{aligned}$$
এবার আগে $A\cup B$ দিয়ে শুরু করি।
$$\begin{aligned}
A\cup B&=\{a,b,c,d\}\cup\{b,c,f\}=\{a,b,c,d,f\}\\
(A\cup B)\cup C&=\{a,b,c,d,f\}\cup\{c,d,g\}=\{a,b,c,d,f,g\}
\end{aligned}$$
$\therefore (A\cup B)\cup C=A\cup(B\cup C)$

**ছেদের জন্য:**
$$\begin{aligned}
B\cap C&=\{b,c,f\}\cap\{c,d,g\}=\{c\}\\
A\cap(B\cap C)&=\{a,b,c,d\}\cap\{c\}=\{c\}\\
A\cap B&=\{a,b,c,d\}\cap\{b,c,f\}=\{b,c\}\\
(A\cap B)\cap C&=\{b,c\}\cap\{c,d,g\}=\{c\}
\end{aligned}$$
$\therefore (A\cap B)\cap C=A\cap(B\cap C)$ (যাচাই করা হলো)
:::
:::

::: warn
সংযোগবিধি চলে কেবল **একই** চিহ্ন পরপর থাকলে। $\cup$ ও $\cap$ মিশে থাকলে বন্ধনী সরানো যায় না। যেমন, $A=\{1\}$, $B=\{1,2\}$, $C=\{2\}$ হলে $(A\cup B)\cap C=\{2\}$, অথচ $A\cup(B\cap C)=\{1,2\}$।
:::

### বণ্টনবিধি

::: concept গুণের মতোই ছড়িয়ে দেওয়া
$2\times(3+4)=2\times3+2\times4$ — এখানে $2$ গুণটি যোগের দুই পদেই ছড়িয়ে যায়। ঠিক তেমনি $A\cap(B\cup C)$ তে “$A\cap$” অংশটি $B$ ও $C$ দুটিতেই ছড়িয়ে যায়।

একটি ছবি ভাবো: $A$ = ক্লাসের ছাত্রী, $B$ = যারা গান করে, $C$ = যারা নাচে। “ছাত্রী, যে গান বা নাচ করে” আর “ছাত্রী যে গান করে, অথবা ছাত্রী যে নাচে” — দুটি বাক্যে একই মানুষদের কথা বলা হচ্ছে।
:::

::: tip
পাঠ্যবইয়ের দ্রষ্টব্যের মূল কথা: $\cup$ বণ্টিত হয় $\cap$ এর উপর, আবার $\cap$ বণ্টিত হয় $\cup$ এর উপর। সংখ্যায় কিন্তু এমন দ্বিমুখী নিয়ম নেই: গুণ যোগের উপর বণ্টিত হয়, যোগ গুণের উপর হয় না। যেমন $2+(3\times4)=14$, কিন্তু $(2+3)\times(2+4)=30$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৮)
$A=\{1,2,3,6\}$, $B=\{2,3,4,5\}$ এবং $C=\{3,5,6,7\}$ নিয়ে বণ্টনবিধি যাচাই করো। যাচাইকরণ ভেনচিত্রের মাধ্যমেও দেখাও।

::: sol
**(১) $A\cup(B\cap C)=(A\cup B)\cap(A\cup C)$ এর যাচাই**

বামপক্ষ:
$$\begin{aligned}
B\cap C&=\{2,3,4,5\}\cap\{3,5,6,7\}=\{3,5\}\\
A\cup(B\cap C)&=\{1,2,3,6\}\cup\{3,5\}=\{1,2,3,5,6\}
\end{aligned}$$
ডানপক্ষ:
$$\begin{aligned}
A\cup B&=\{1,2,3,6\}\cup\{2,3,4,5\}=\{1,2,3,4,5,6\}\\
A\cup C&=\{1,2,3,6\}\cup\{3,5,6,7\}=\{1,2,3,5,6,7\}\\
(A\cup B)\cap(A\cup C)&=\{1,2,3,5,6\}
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ।

::: fig চিত্র: উপরে বামপক্ষ, নিচে ডানপক্ষ ধাপে ধাপে; শেষের দুটি সবুজ অংশ হুবহু এক ($1,2,3,5,6$)
<svg viewBox="0 0 560 382" width="560" class="anim">
<rect x="96" y="4" width="180" height="156" class="fillW s1"/>
<path d="M168.1 105.8A40 40 0 0 1 186.0 74.6A40 40 0 0 1 225.9 72.2A40 40 0 0 1 203.9 105.8A40 40 0 0 1 168.1 105.8z" fill-rule="evenodd" class="fillB nostroke s1"/>
<rect x="96" y="4" width="180" height="156" class="thin s1"/>
<circle cx="164" cy="108" r="40" class="s1"/>
<circle cx="208" cy="108" r="40" class="s1"/>
<circle cx="186" cy="70" r="40" class="s1"/>
<text x="123" y="146" class="lbl s1" text-anchor="middle">A</text>
<text x="249" y="146" class="lbl s1" text-anchor="middle">B</text>
<text x="142" y="40" class="lbl s1" text-anchor="middle">C</text>
<text x="263" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="149" y="122" class="num s1" text-anchor="middle">1</text>
<text x="186" y="130" class="num s1" text-anchor="middle">2</text>
<text x="162" y="87" class="num s1" text-anchor="middle">6</text>
<text x="186" y="101" class="num s1" text-anchor="middle">3</text>
<text x="223" y="122" class="num s1" text-anchor="middle">4</text>
<text x="186" y="54" class="num s1" text-anchor="middle">7</text>
<text x="210" y="87" class="num s1" text-anchor="middle">5</text>
<text x="186" y="179" class="num b s1" text-anchor="middle">B ∩ C</text>
<rect x="284" y="4" width="180" height="156" class="fillW s2"/>
<path d="M374.0 141.4A40 40 0 1 1 334.1 72.2A40 40 0 0 1 374.0 74.6A40 40 0 0 1 413.9 72.2A40 40 0 0 1 391.9 105.8A40 40 0 0 1 374.0 141.4z" fill-rule="evenodd" class="fillC nostroke s2"/>
<rect x="284" y="4" width="180" height="156" class="thin s2"/>
<circle cx="352" cy="108" r="40" class="s2"/>
<circle cx="396" cy="108" r="40" class="s2"/>
<circle cx="374" cy="70" r="40" class="s2"/>
<text x="311" y="146" class="lbl s2" text-anchor="middle">A</text>
<text x="437" y="146" class="lbl s2" text-anchor="middle">B</text>
<text x="330" y="40" class="lbl s2" text-anchor="middle">C</text>
<text x="451" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="337" y="122" class="num s2" text-anchor="middle">1</text>
<text x="374" y="130" class="num s2" text-anchor="middle">2</text>
<text x="350" y="87" class="num s2" text-anchor="middle">6</text>
<text x="374" y="101" class="num s2" text-anchor="middle">3</text>
<text x="411" y="122" class="num s2" text-anchor="middle">4</text>
<text x="374" y="54" class="num s2" text-anchor="middle">7</text>
<text x="398" y="87" class="num s2" text-anchor="middle">5</text>
<text x="374" y="179" class="num b tC s2" text-anchor="middle">A ∪ (B ∩ C)</text>
<rect x="3" y="196" width="180" height="156" class="fillW s3"/>
<path d="M93.0 333.4A40 40 0 1 1 53.1 264.2A40 40 0 0 1 93.0 266.6A40 40 0 0 1 132.9 264.2A40 40 0 1 1 93.0 333.4z" fill-rule="evenodd" class="fillA nostroke s3"/>
<rect x="3" y="196" width="180" height="156" class="thin s3"/>
<circle cx="71" cy="300" r="40" class="s3"/>
<circle cx="115" cy="300" r="40" class="s3"/>
<circle cx="93" cy="262" r="40" class="s3"/>
<text x="30" y="338" class="lbl s3" text-anchor="middle">A</text>
<text x="156" y="338" class="lbl s3" text-anchor="middle">B</text>
<text x="49" y="232" class="lbl s3" text-anchor="middle">C</text>
<text x="170" y="214" class="lbl s3" text-anchor="middle">U</text>
<text x="56" y="314" class="num s3" text-anchor="middle">1</text>
<text x="93" y="322" class="num s3" text-anchor="middle">2</text>
<text x="69" y="279" class="num s3" text-anchor="middle">6</text>
<text x="93" y="293" class="num s3" text-anchor="middle">3</text>
<text x="130" y="314" class="num s3" text-anchor="middle">4</text>
<text x="93" y="246" class="num s3" text-anchor="middle">7</text>
<text x="117" y="279" class="num s3" text-anchor="middle">5</text>
<text x="93" y="371" class="num b s3" text-anchor="middle">A ∪ B</text>
<rect x="190" y="196" width="180" height="156" class="fillW s4"/>
<path d="M280.0 333.4A40 40 0 1 1 240.1 264.2A40 40 0 1 1 319.9 264.2A40 40 0 0 1 297.9 297.8A40 40 0 0 1 280.0 333.4z" fill-rule="evenodd" class="fillB nostroke s4"/>
<rect x="190" y="196" width="180" height="156" class="thin s4"/>
<circle cx="258" cy="300" r="40" class="s4"/>
<circle cx="302" cy="300" r="40" class="s4"/>
<circle cx="280" cy="262" r="40" class="s4"/>
<text x="217" y="338" class="lbl s4" text-anchor="middle">A</text>
<text x="343" y="338" class="lbl s4" text-anchor="middle">B</text>
<text x="236" y="232" class="lbl s4" text-anchor="middle">C</text>
<text x="357" y="214" class="lbl s4" text-anchor="middle">U</text>
<text x="243" y="314" class="num s4" text-anchor="middle">1</text>
<text x="280" y="322" class="num s4" text-anchor="middle">2</text>
<text x="256" y="279" class="num s4" text-anchor="middle">6</text>
<text x="280" y="293" class="num s4" text-anchor="middle">3</text>
<text x="317" y="314" class="num s4" text-anchor="middle">4</text>
<text x="280" y="246" class="num s4" text-anchor="middle">7</text>
<text x="304" y="279" class="num s4" text-anchor="middle">5</text>
<text x="280" y="371" class="num b s4" text-anchor="middle">A ∪ C</text>
<rect x="377" y="196" width="180" height="156" class="fillW s5"/>
<path d="M467.0 333.4A40 40 0 1 1 427.1 264.2A40 40 0 0 1 467.0 266.6A40 40 0 0 1 506.9 264.2A40 40 0 0 1 484.9 297.8A40 40 0 0 1 467.0 333.4z" fill-rule="evenodd" class="fillC nostroke s5"/>
<rect x="377" y="196" width="180" height="156" class="thin s5"/>
<circle cx="445" cy="300" r="40" class="s5"/>
<circle cx="489" cy="300" r="40" class="s5"/>
<circle cx="467" cy="262" r="40" class="s5"/>
<text x="404" y="338" class="lbl s5" text-anchor="middle">A</text>
<text x="530" y="338" class="lbl s5" text-anchor="middle">B</text>
<text x="423" y="232" class="lbl s5" text-anchor="middle">C</text>
<text x="544" y="214" class="lbl s5" text-anchor="middle">U</text>
<text x="430" y="314" class="num s5" text-anchor="middle">1</text>
<text x="467" y="322" class="num s5" text-anchor="middle">2</text>
<text x="443" y="279" class="num s5" text-anchor="middle">6</text>
<text x="467" y="293" class="num s5" text-anchor="middle">3</text>
<text x="504" y="314" class="num s5" text-anchor="middle">4</text>
<text x="467" y="246" class="num s5" text-anchor="middle">7</text>
<text x="491" y="279" class="num s5" text-anchor="middle">5</text>
<text x="467" y="371" class="num b tC s5" text-anchor="middle">(A ∪ B) ∩ (A ∪ C)</text>
</svg>
:::

**(২) $A\cap(B\cup C)=(A\cap B)\cup(A\cap C)$ এর যাচাই**

বামপক্ষ:
$$\begin{aligned}
B\cup C&=\{2,3,4,5\}\cup\{3,5,6,7\}=\{2,3,4,5,6,7\}\\
A\cap(B\cup C)&=\{1,2,3,6\}\cap\{2,3,4,5,6,7\}=\{2,3,6\}
\end{aligned}$$
ডানপক্ষ:
$$\begin{aligned}
A\cap B&=\{1,2,3,6\}\cap\{2,3,4,5\}=\{2,3\}\\
A\cap C&=\{1,2,3,6\}\cap\{3,5,6,7\}=\{3,6\}\\
(A\cap B)\cup(A\cap C)&=\{2,3\}\cup\{3,6\}=\{2,3,6\}
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ।

::: fig চিত্র: উপরে বামপক্ষ, নিচে ডানপক্ষ; দুই সবুজ অংশেই আছে $2,3,6$
<svg viewBox="0 0 560 382" width="560" class="anim">
<rect x="96" y="4" width="180" height="156" class="fillW s1"/>
<path d="M186.0 141.4A40 40 0 0 1 168.1 105.8A40 40 0 0 1 146.1 72.2A40 40 0 1 1 225.9 72.2A40 40 0 1 1 186.0 141.4z" fill-rule="evenodd" class="fillB nostroke s1"/>
<rect x="96" y="4" width="180" height="156" class="thin s1"/>
<circle cx="164" cy="108" r="40" class="s1"/>
<circle cx="208" cy="108" r="40" class="s1"/>
<circle cx="186" cy="70" r="40" class="s1"/>
<text x="123" y="146" class="lbl s1" text-anchor="middle">A</text>
<text x="249" y="146" class="lbl s1" text-anchor="middle">B</text>
<text x="142" y="40" class="lbl s1" text-anchor="middle">C</text>
<text x="263" y="22" class="lbl s1" text-anchor="middle">U</text>
<text x="149" y="122" class="num s1" text-anchor="middle">1</text>
<text x="186" y="130" class="num s1" text-anchor="middle">2</text>
<text x="162" y="87" class="num s1" text-anchor="middle">6</text>
<text x="186" y="101" class="num s1" text-anchor="middle">3</text>
<text x="223" y="122" class="num s1" text-anchor="middle">4</text>
<text x="186" y="54" class="num s1" text-anchor="middle">7</text>
<text x="210" y="87" class="num s1" text-anchor="middle">5</text>
<text x="186" y="179" class="num b s1" text-anchor="middle">B ∪ C</text>
<rect x="284" y="4" width="180" height="156" class="fillW s2"/>
<path d="M334.1 72.2A40 40 0 0 1 374.0 74.6A40 40 0 0 1 391.9 105.8A40 40 0 0 1 374.0 141.4A40 40 0 0 1 356.1 105.8A40 40 0 0 1 334.1 72.2z" fill-rule="evenodd" class="fillC nostroke s2"/>
<rect x="284" y="4" width="180" height="156" class="thin s2"/>
<circle cx="352" cy="108" r="40" class="s2"/>
<circle cx="396" cy="108" r="40" class="s2"/>
<circle cx="374" cy="70" r="40" class="s2"/>
<text x="311" y="146" class="lbl s2" text-anchor="middle">A</text>
<text x="437" y="146" class="lbl s2" text-anchor="middle">B</text>
<text x="330" y="40" class="lbl s2" text-anchor="middle">C</text>
<text x="451" y="22" class="lbl s2" text-anchor="middle">U</text>
<text x="337" y="122" class="num s2" text-anchor="middle">1</text>
<text x="374" y="130" class="num s2" text-anchor="middle">2</text>
<text x="350" y="87" class="num s2" text-anchor="middle">6</text>
<text x="374" y="101" class="num s2" text-anchor="middle">3</text>
<text x="411" y="122" class="num s2" text-anchor="middle">4</text>
<text x="374" y="54" class="num s2" text-anchor="middle">7</text>
<text x="398" y="87" class="num s2" text-anchor="middle">5</text>
<text x="374" y="179" class="num b tC s2" text-anchor="middle">A ∩ (B ∪ C)</text>
<rect x="3" y="196" width="180" height="156" class="fillW s3"/>
<path d="M93.0 266.6A40 40 0 0 1 110.9 297.8A40 40 0 0 1 93.0 333.4A40 40 0 0 1 75.1 297.8A40 40 0 0 1 93.0 266.6z" fill-rule="evenodd" class="fillA nostroke s3"/>
<rect x="3" y="196" width="180" height="156" class="thin s3"/>
<circle cx="71" cy="300" r="40" class="s3"/>
<circle cx="115" cy="300" r="40" class="s3"/>
<circle cx="93" cy="262" r="40" class="s3"/>
<text x="30" y="338" class="lbl s3" text-anchor="middle">A</text>
<text x="156" y="338" class="lbl s3" text-anchor="middle">B</text>
<text x="49" y="232" class="lbl s3" text-anchor="middle">C</text>
<text x="170" y="214" class="lbl s3" text-anchor="middle">U</text>
<text x="56" y="314" class="num s3" text-anchor="middle">1</text>
<text x="93" y="322" class="num s3" text-anchor="middle">2</text>
<text x="69" y="279" class="num s3" text-anchor="middle">6</text>
<text x="93" y="293" class="num s3" text-anchor="middle">3</text>
<text x="130" y="314" class="num s3" text-anchor="middle">4</text>
<text x="93" y="246" class="num s3" text-anchor="middle">7</text>
<text x="117" y="279" class="num s3" text-anchor="middle">5</text>
<text x="93" y="371" class="num b s3" text-anchor="middle">A ∩ B</text>
<rect x="190" y="196" width="180" height="156" class="fillW s4"/>
<path d="M240.1 264.2A40 40 0 0 1 280.0 266.6A40 40 0 0 1 297.9 297.8A40 40 0 0 1 262.1 297.8A40 40 0 0 1 240.1 264.2z" fill-rule="evenodd" class="fillB nostroke s4"/>
<rect x="190" y="196" width="180" height="156" class="thin s4"/>
<circle cx="258" cy="300" r="40" class="s4"/>
<circle cx="302" cy="300" r="40" class="s4"/>
<circle cx="280" cy="262" r="40" class="s4"/>
<text x="217" y="338" class="lbl s4" text-anchor="middle">A</text>
<text x="343" y="338" class="lbl s4" text-anchor="middle">B</text>
<text x="236" y="232" class="lbl s4" text-anchor="middle">C</text>
<text x="357" y="214" class="lbl s4" text-anchor="middle">U</text>
<text x="243" y="314" class="num s4" text-anchor="middle">1</text>
<text x="280" y="322" class="num s4" text-anchor="middle">2</text>
<text x="256" y="279" class="num s4" text-anchor="middle">6</text>
<text x="280" y="293" class="num s4" text-anchor="middle">3</text>
<text x="317" y="314" class="num s4" text-anchor="middle">4</text>
<text x="280" y="246" class="num s4" text-anchor="middle">7</text>
<text x="304" y="279" class="num s4" text-anchor="middle">5</text>
<text x="280" y="371" class="num b s4" text-anchor="middle">A ∩ C</text>
<rect x="377" y="196" width="180" height="156" class="fillW s5"/>
<path d="M427.1 264.2A40 40 0 0 1 467.0 266.6A40 40 0 0 1 484.9 297.8A40 40 0 0 1 467.0 333.4A40 40 0 0 1 449.1 297.8A40 40 0 0 1 427.1 264.2z" fill-rule="evenodd" class="fillC nostroke s5"/>
<rect x="377" y="196" width="180" height="156" class="thin s5"/>
<circle cx="445" cy="300" r="40" class="s5"/>
<circle cx="489" cy="300" r="40" class="s5"/>
<circle cx="467" cy="262" r="40" class="s5"/>
<text x="404" y="338" class="lbl s5" text-anchor="middle">A</text>
<text x="530" y="338" class="lbl s5" text-anchor="middle">B</text>
<text x="423" y="232" class="lbl s5" text-anchor="middle">C</text>
<text x="544" y="214" class="lbl s5" text-anchor="middle">U</text>
<text x="430" y="314" class="num s5" text-anchor="middle">1</text>
<text x="467" y="322" class="num s5" text-anchor="middle">2</text>
<text x="443" y="279" class="num s5" text-anchor="middle">6</text>
<text x="467" y="293" class="num s5" text-anchor="middle">3</text>
<text x="504" y="314" class="num s5" text-anchor="middle">4</text>
<text x="467" y="246" class="num s5" text-anchor="middle">7</text>
<text x="491" y="279" class="num s5" text-anchor="middle">5</text>
<text x="467" y="371" class="num b tC s5" text-anchor="middle">(A ∩ B) ∪ (A ∩ C)</text>
</svg>
:::

দুটি রূপই তালিকা ও ভেনচিত্র দুভাবেই মিলে গেল। (যাচাই করা হলো)
:::
:::

::: tip
তিন সেটের ভেনচিত্রে উপাদান বসাও ভেতর থেকে বাইরে: আগে $A\cap B\cap C$ (এখানে $3$), তারপর ঠিক দুই সেটে থাকা উপাদান ($2,5,6$), শেষে কেবল এক সেটে থাকা উপাদান ($1,4,7$)।
:::
