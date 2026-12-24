### ছেদের ক্ষুদ্রতম ও বৃহত্তম মান

::: concept দুই দলের মিল কত কম বা কত বেশি হতে পারে?
$24$ জনের ঘরে $18$ জন ও $12$ জনের দুটি দল বানাতে হবে। মোট $18+12=30$টি জায়গা, কিন্তু মানুষ $24$ জন। তাই অন্তত $30-24=6$ জনকে দুই দলেই থাকতে হবে। আবার ছোট দলে মাত্র $12$ জন, তাই দুই দলে একসঙ্গে $12$ জনের বেশি থাকা অসম্ভব।
:::

::: cards ছেদ কখন ক্ষুদ্রতম, কখন বৃহত্তম
- **ক্ষুদ্রতম ছেদ**
  সংযোগ সেট যত বড় হয়, ছেদ তত ছোট হয়। $n(A)+n(B)\geq n(U)$ হলে $A\cup B=U$ অবস্থায় ছেদ ক্ষুদ্রতম: $n(A)+n(B)-n(U)$।
- **যোগফল $n(U)$ এর কম হলে**
  $n(A)+n(B)<n(U)$ হলে দল দুটি নিশ্ছেদ হতে পারে; তখন ছেদের ক্ষুদ্রতম মান $0$।
- **বৃহত্তম ছেদ**
  ছোট সেটটি বড়টির ভেতরে পুরো ঢুকে গেলে ছেদ বৃহত্তম: $n(A)$ ও $n(B)$ এর মধ্যে যেটি ছোট।
:::

::: example উদাহরণ ১৭
$24$ জন ছাত্রের $18$ জন বাস্কেটবল এবং $12$ জন ভলিবল খেলা পছন্দ করে। $U=$ শ্রেণির ছাত্রদের সেট, $B=$ বাস্কেটবল পছন্দ করা ছাত্রদের সেট, $V=$ ভলিবল পছন্দ করা ছাত্রদের সেট এবং $n(B\cap V)=x$। ভেনচিত্রের সাহায্যে:

(ক) $B\cup V$ সেটের বর্ণনা দাও এবং $n(B\cup V)$ কে $x$ এর মাধ্যমে প্রকাশ করো।

(খ) $x$ এর সম্ভাব্য ক্ষুদ্রতম মান নির্ণয় করো।

(গ) $x$ এর সম্ভাব্য বৃহত্তম মান নির্ণয় করো।

::: sol
::: fig চিত্র: মাঝে $x$ বসালে দুই পাশে থাকে $18-x$ ও $12-x$
<svg viewBox="0 0 320 215" width="310" class="anim">
<rect x="20" y="24" width="280" height="172" class="s1"/>
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="20" y="16" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">24</tspan></text>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">B</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">V</text>
<text x="92" y="106" class="lbl s4" text-anchor="middle">B∖V</text>
<text x="92" y="126" class="lbl s4" text-anchor="middle"><tspan class="num" font-style="normal">18</tspan> − x</text>
<text x="160" y="106" class="lbl s3" text-anchor="middle">B∩V</text>
<text x="160" y="126" class="lbl s3" text-anchor="middle">x</text>
<text x="228" y="106" class="lbl s5" text-anchor="middle">V∖B</text>
<text x="228" y="126" class="lbl s5" text-anchor="middle"><tspan class="num" font-style="normal">12</tspan> − x</text>
</svg>
:::

**(ক)** $B\cup V$ হলো সেই সব ছাত্রের সেট, যারা বাস্কেটবল ও ভলিবলের অন্তত একটি পছন্দ করে। তিনটি অঞ্চল যোগ করে,
$$\begin{aligned}
n(B\cup V)&=(18-x)+x+(12-x)\\
&=30-x
\end{aligned}$$

**(খ)** $B\cup V\subseteq U$, তাই $n(B\cup V)\leq n(U)$।
$$\begin{aligned}
30-x&\leq 24\\
30-24&\leq x\\
x&\geq 6
\end{aligned}$$
$B\cup V=U$ হলে $30-x=24$, অর্থাৎ $x=6$ সত্যিই পাওয়া যায়। তাই ক্ষুদ্রতম মান $6$।

**(গ)** কোনো অঞ্চলের সদস্যসংখ্যা ঋণাত্মক হতে পারে না।
$$\begin{aligned}
12-x&\geq 0 \ \Rightarrow\ x\leq 12\\
18-x&\geq 0 \ \Rightarrow\ x\leq 18
\end{aligned}$$
দুটি শর্তই মানতে হলে $x\leq 12$। $V\subset B$ হলে $n(B\cap V)=n(V)=12$, অর্থাৎ $x=12$ পাওয়া যায়। তাই বৃহত্তম মান $12$।

::: fig চিত্র: দুই চরম অবস্থা — বাঁয়ে ক্ষুদ্রতম $x$, ডানে বৃহত্তম $x$
<svg viewBox="0 0 440 215" width="440" class="anim">
<rect x="12" y="30" width="196" height="136" class="s1"/>
<path d="M 105 62.5 A 48 48 0 0 1 105 137.5 A 48 48 0 0 1 105 62.5 Z" class="fillB s3"/>
<circle cx="75" cy="100" r="48" pathLength="1" class="draw s2 sA"/>
<circle cx="135" cy="100" r="48" pathLength="1" class="draw s2 sC"/>
<text x="12" y="22" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">24</tspan></text>
<text x="32" y="62" class="lbl tA s2" text-anchor="middle">B</text>
<text x="180" y="62" class="lbl tC s2" text-anchor="middle">V</text>
<text x="54" y="105" class="num s3" text-anchor="middle">12</text>
<text x="105" y="105" class="num s3" text-anchor="middle">6</text>
<text x="157" y="105" class="num s3" text-anchor="middle">6</text>
<text x="198" y="158" class="num s3" text-anchor="middle">0</text>
<text x="110" y="190" class="bn s3" text-anchor="middle"><tspan class="lbl">B∪V</tspan> = <tspan class="lbl">U</tspan>, তাই <tspan class="lbl">x</tspan> = <tspan class="num">6</tspan></text>
<rect x="232" y="30" width="196" height="136" class="s4"/>
<circle cx="320" cy="98" r="58" pathLength="1" class="draw s5 sA"/>
<circle cx="335" cy="106" r="34" class="fillB sC s6"/>
<text x="232" y="22" class="lbl s4" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">24</tspan></text>
<text x="258" y="56" class="lbl tA s5" text-anchor="middle">B</text>
<text x="335" y="90" class="lbl tC s6" text-anchor="middle">V</text>
<text x="335" y="112" class="num s6" text-anchor="middle">12</text>
<text x="281" y="105" class="num s6" text-anchor="middle">6</text>
<text x="412" y="158" class="num s6" text-anchor="middle">6</text>
<text x="330" y="190" class="bn s6" text-anchor="middle"><tspan class="lbl">V⊂B</tspan>, তাই <tspan class="lbl">x</tspan> = <tspan class="num">12</tspan></text>
</svg>
:::

**যাচাই:** $x=6$ হলে $12+6+6=24$; $x=12$ হলে $6+12+0=18$ এবং $24-18=6$ জন কোনোটিই পছন্দ করে না।

**উত্তর:** (ক) $n(B\cup V)=30-x$; (খ) $6$; (গ) $12$।
:::
:::

::: warn
$x$ এর ক্ষুদ্রতম মান চট করে $0$ লিখে দিও না। $x=0$ হলে $n(B\cup V)=30$ হতো, অথচ ছাত্রই আছে $24$ জন। আগে সংযোগ সেট $U$ এর মধ্যে ধরে কি না দেখো।
:::

### পাঠ্যবইয়ের কাজ: পৃষ্ঠা ১৮

::: task কাজ (ক) (পাঠ্যবই পৃষ্ঠা ১৮)
কোনো শ্রেণির $30$ জন ছাত্রের $20$ জন ফুটবল এবং $15$ জন দাবা পছন্দ করে। প্রত্যেক ছাত্র খেলা দুটির অন্তত একটি পছন্দ করে। কতজন দুটি খেলাই পছন্দ করে?

::: sol
ধরি, সব ছাত্রের সেট $U$, ফুটবল পছন্দ করা ছাত্রদের সেট $F$, দাবা পছন্দ করা ছাত্রদের সেট $C$ এবং $n(F\cap C)=x$।

প্রত্যেকে অন্তত একটি পছন্দ করে, তাই $n(F\cup C)=n(U)=30$।
$$\begin{aligned}
n(F\cup C)&=n(F)+n(C)-n(F\cap C)\\
30&=20+15-x\\
x&=35-30\\
x&=5
\end{aligned}$$

::: fig চিত্র: শুধু ফুটবল $20-5=15$, শুধু দাবা $15-5=10$
<svg viewBox="0 0 320 215" width="250" class="anim">
<rect x="20" y="24" width="280" height="172" class="s1"/>
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="20" y="16" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">30</tspan></text>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">F</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">C</text>
<text x="92" y="116" class="num s4" text-anchor="middle">15</text>
<text x="160" y="116" class="num s3" text-anchor="middle">5</text>
<text x="228" y="116" class="num s5" text-anchor="middle">10</text>
</svg>
:::

**যাচাই:** $15+5+10=30$।

**উত্তর:** $5$ জন।
:::
:::

::: task কাজ (খ) (পাঠ্যবই পৃষ্ঠা ১৮)
কিছু সংখ্যক লোকের মধ্যে $50$ জন বাংলা, $20$ জন ইংরেজি এবং $10$ জন বাংলা ও ইংরেজি বলতে পারে। ভাষা দুটির অন্তত একটি কতজন বলতে পারে?

::: sol
ধরি, বাংলা বলতে পারা লোকের সেট $B$ এবং ইংরেজি বলতে পারা লোকের সেট $E$। তাহলে $n(B)=50$, $n(E)=20$, $n(B\cap E)=10$।

অন্তত একটি ভাষা বলতে পারা লোকের সেট $B\cup E$।
$$\begin{aligned}
n(B\cup E)&=n(B)+n(E)-n(B\cap E)\\
&=50+20-10\\
&=60
\end{aligned}$$

::: fig চিত্র: শুধু বাংলা $50-10=40$, শুধু ইংরেজি $20-10=10$
<svg viewBox="0 0 320 215" width="250" class="anim">
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">B</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">E</text>
<text x="92" y="116" class="num s4" text-anchor="middle">40</text>
<text x="160" y="116" class="num s3" text-anchor="middle">10</text>
<text x="228" y="116" class="num s5" text-anchor="middle">10</text>
</svg>
:::

**যাচাই:** $40+10+10=60$।

**উত্তর:** $60$ জন।
:::
:::

::: task কাজ (গ) (পাঠ্যবই পৃষ্ঠা ১৮)
ঢাকা বিশ্ববিদ্যালয়ের আধুনিক ভাষা ইনস্টিটিউটের $100$ জন শিক্ষার্থীর মধ্যে $42$ জন ফ্রেঞ্চ, $30$ জন জার্মান এবং $28$ জন স্প্যানিশ নিয়েছে। $10$ জন ফ্রেঞ্চ ও স্প্যানিশ, $8$ জন জার্মান ও স্প্যানিশ, $5$ জন জার্মান ও ফ্রেঞ্চ এবং $3$ জন তিনটি ভাষাই নিয়েছে।

(১) কতজন তিনটি ভাষার একটিও নেয়নি?

(২) কতজন কেবল একটি ভাষা নিয়েছে?

(৩) কতজন কেবল দুটি ভাষা নিয়েছে?

::: sol
ধরি, সব শিক্ষার্থীর সেট $U$ এবং ফ্রেঞ্চ, জার্মান ও স্প্যানিশ নেওয়া শিক্ষার্থীদের সেট যথাক্রমে $F$, $G$, $S$। কেন্দ্র থেকে বাইরের দিকে এগোই।

**কেন্দ্র:** $n(F\cap G\cap S)=3$।

**কেবল দুটি ভাষা:** প্রতিটি জোড়া থেকে কেন্দ্রের $3$ বাদ দিই।

- ফ্রেঞ্চ ও স্প্যানিশ, জার্মান নয়: $10-3=7$
- জার্মান ও স্প্যানিশ, ফ্রেঞ্চ নয়: $8-3=5$
- জার্মান ও ফ্রেঞ্চ, স্প্যানিশ নয়: $5-3=2$

**কেবল একটি ভাষা:** প্রতিটি বৃত্ত থেকে তার ভেতরের বাকি তিনটি অঞ্চল বাদ দিই।

- শুধু ফ্রেঞ্চ: $42-(7+2+3)=42-12=30$
- শুধু জার্মান: $30-(5+2+3)=30-10=20$
- শুধু স্প্যানিশ: $28-(7+5+3)=28-15=13$

::: fig চিত্র: ফ্রেঞ্চ ($F$), জার্মান ($G$) ও স্প্যানিশ ($S$)
<svg viewBox="0 0 360 300" width="320" class="anim">
<rect x="20" y="28" width="320" height="256" class="s1"/>
<text x="20" y="20" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">100</tspan></text>
<path d="M 180 249.9 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 108.1 125.4 A 72 72 0 1 0 180 249.9 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 0 251.9 125.4 A 72 72 0 1 1 180 249.9 Z" class="fillA s5"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 1 251.9 125.4 A 72 72 0 1 0 108.1 125.4 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 0 180 249.9 Z" class="fillC s4"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 0 148.1 185.6 A 72 72 0 0 1 108.1 125.4 Z" class="fillC s4"/>
<path d="M 251.9 125.4 A 72 72 0 0 0 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 0 251.9 125.4 Z" class="fillC s4"/>
<path d="M 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 180 130.1 Z" class="fillB s3"/>
<circle cx="140" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="220" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="180" cy="121" r="72" pathLength="1" class="draw s2"/>
<text x="72" y="254" class="lbl s2" text-anchor="middle">F</text>
<text x="288" y="254" class="lbl s2" text-anchor="middle">G</text>
<text x="252" y="78" class="lbl s2" text-anchor="middle">S</text>
<text x="180" y="173" class="num s3" text-anchor="middle">3</text>
<text x="180" y="219" class="num s4" text-anchor="middle">2</text>
<text x="137" y="148" class="num s4" text-anchor="middle">7</text>
<text x="223" y="148" class="num s4" text-anchor="middle">5</text>
<text x="106" y="220" class="num s5" text-anchor="middle">30</text>
<text x="254" y="220" class="num s5" text-anchor="middle">20</text>
<text x="180" y="88" class="num s5" text-anchor="middle">13</text>
<text x="312" y="274" class="num s6" text-anchor="middle">20</text>
</svg>
:::

**(১)** অন্তত একটি ভাষা নিয়েছে
$$n(F\cup G\cup S)=(30+20+13)+(7+5+2)+3=63+14+3=80$$
একটিও নেয়নি $=100-80=20$ জন।

**(২)** কেবল একটি ভাষা নিয়েছে $=30+20+13=63$ জন।

**(৩)** কেবল দুটি ভাষা নিয়েছে $=7+5+2=14$ জন।

**যাচাই (সূত্র দিয়ে):** $n(F\cup G\cup S)=42+30+28-10-8-5+3=80$।

**উত্তর:** (১) $20$ জন; (২) $63$ জন; (৩) $14$ জন।
:::
:::

::: tip
শুধু (৩) চাইলে জোড়াগুলোর যোগফল থেকে কেন্দ্রের তিন গুণ বাদ দাও, কারণ প্রতিটি জোড়ায় কেন্দ্র একবার করে আছে: $(10+8+5)-3\times 3=23-9=14$।
:::

::: task কাজ (ঘ) (পাঠ্যবই পৃষ্ঠা ১৮)
কোনো স্কুলের নবম শ্রেণির বিজ্ঞান শাখার $50$ জন শিক্ষার্থীর মধ্যে $29$ জন জীববিজ্ঞান, $24$ জন উচ্চতর গণিত এবং $11$ জন উভয় বিষয় নিয়েছে। কতজন বিষয় দুটির কোনোটিই নেয়নি?

::: sol
ধরি, সব শিক্ষার্থীর সেট $U$, জীববিজ্ঞান নেওয়া শিক্ষার্থীদের সেট $B$ এবং উচ্চতর গণিত নেওয়া শিক্ষার্থীদের সেট $H$।
$$\begin{aligned}
n(B\cup H)&=n(B)+n(H)-n(B\cap H)\\
&=29+24-11\\
&=42
\end{aligned}$$
কোনোটিই নেয়নি এমন শিক্ষার্থীদের সেট $(B\cup H)'$।
$$\begin{aligned}
n\big((B\cup H)'\big)&=n(U)-n(B\cup H)\\
&=50-42\\
&=8
\end{aligned}$$

::: fig চিত্র: শুধু জীববিজ্ঞান $29-11=18$, শুধু উচ্চতর গণিত $24-11=13$, বাইরে $8$
<svg viewBox="0 0 320 215" width="250" class="anim">
<rect x="20" y="24" width="280" height="172" class="s1"/>
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="20" y="16" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">50</tspan></text>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">B</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">H</text>
<text x="92" y="116" class="num s4" text-anchor="middle">18</text>
<text x="160" y="116" class="num s3" text-anchor="middle">11</text>
<text x="228" y="116" class="num s5" text-anchor="middle">13</text>
<text x="272" y="186" class="num s6" text-anchor="middle">8</text>
</svg>
:::

**যাচাই:** $18+11+13+8=50$।

**উত্তর:** $8$ জন।
:::
:::

::: warn
প্রশ্নে “প্রত্যেকে অন্তত একটি” কথাটি **না** থাকলে $n(A\cup B)=n(U)$ ধরে নেওয়া যাবে না। কাজ (ক)-তে কথাটি আছে, তাই সংযোগ সেটে $30$ জন সবাই; কাজ (ঘ)-তে নেই, তাই $8$ জন বাইরে থেকে গেছে।
:::
