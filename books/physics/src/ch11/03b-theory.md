### সার্কিট বিশ্লেষণের তিন নিয়ম

মাত্র তিনটি কথা মনে রাখলেই ব্যাটারি ও রোধের যেকোনো বর্তনীর হিসাব শুরু করা যায়।

::: cards তিন নিয়ম (a), (b), (c)
- **(a) যত বের হয়, তত ফেরে**
  উৎসের (ব্যাটারি বা জেনারেটর) উচ্চ বিভব প্রান্ত থেকে যতটা প্রবাহ বের হয়, বর্তনী ঘুরে নিম্ন বিভব প্রান্তে ঠিক ততটাই ফেরে।
- **(b) যত ঢোকে, তত বেরোয়**
  বর্তনীর যেকোনো বিন্দুতে মোট যতটা প্রবাহ ঢোকে, মোট ঠিক ততটাই বের হয়।
- **(c) সব অংশে ও'মের সূত্র**
  যেকোনো অংশের দুই প্রান্তের বিভব পার্থক্যকে সেই অংশের রোধ দিয়ে ভাগ করলে সেই অংশের প্রবাহ মেলে।
:::

**(a) ও (b) সত্যি কেন?** আধান সৃষ্টিও হয় না, ধ্বংসও হয় না; শুধু এক জায়গা থেকে আরেক জায়গায় যায়। বর্তনীর কোনো বিন্দুতে আধান জমেও থাকে না। তাই প্রতি সেকেন্ডে যত আধান কোনো বিন্দুতে আসে, তত আধানই চলে যায়।

::: fig চিত্র: সংযোগ বিন্দু $B$-তে নিয়ম (b): যতটা ঢোকে, দুই পথ মিলিয়ে ততটাই বের হয়
<svg viewBox="0 0 540 250" width="540" class="anim">
<path d="M40 120 H230 L390 50 H500" style="stroke:#cfe3f7;stroke-width:22;stroke-linejoin:round"/>
<path d="M230 120 L390 190 H500" style="stroke:#cfe3f7;stroke-width:16;stroke-linejoin:round"/>
<path d="M40 120 H230 L390 50 H500" class="sA thin"/>
<path d="M230 120 L390 190 H500" class="sA thin"/>
<circle cx="230" cy="120" r="6" class="dot"/>
<text x="230" y="152" class="lbl b" text-anchor="middle">B</text>
<g class="s1">
<line x1="80" y1="92" x2="150" y2="92" class="sR thick arrow"/>
<text x="115" y="76" class="num b tR" text-anchor="middle">I = 3 A ঢোকে</text>
</g>
<g class="s2">
<line x1="420" y1="24" x2="480" y2="24" class="sC thick arrow"/>
<text x="410" y="30" class="num b tC" text-anchor="end">I<tspan dy="4" font-size="11">1</tspan><tspan dy="-4"> = 2 A বের হয়</tspan></text>
</g>
<g class="s3">
<line x1="420" y1="220" x2="480" y2="220" class="sD thick arrow"/>
<text x="410" y="226" class="num b tD" text-anchor="end">I<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> = 1 A বের হয়</tspan></text>
</g>
<g class="s4">
<rect x="370" y="98" width="166" height="44" rx="6" class="fillY sN"/>
<text x="453" y="125" class="num b" text-anchor="middle">I = I<tspan dy="4" font-size="11">1</tspan><tspan dy="-4"> + </tspan>I<tspan dy="4" font-size="11">2</tspan></text>
</g>
<circle cx="81.5" cy="120.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-41.5 0.0 L148.5 0.0 L308.5 -70.0 L418.5 -70.0" dur="6s" begin="-0.52s" repeatCount="indefinite"/></circle>
<circle cx="140.9" cy="120.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-100.9 0.0 L89.1 0.0 L249.1 -70.0 L359.1 -70.0" dur="6s" begin="-1.27s" repeatCount="indefinite"/></circle>
<circle cx="200.2" cy="120.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-160.2 0.0 L29.8 0.0 L189.8 -70.0 L299.8 -70.0" dur="6s" begin="-2.03s" repeatCount="indefinite"/></circle>
<circle cx="257.0" cy="108.2" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-217.0 11.8 L-27.0 11.8 L133.0 -58.2 L243.0 -58.2" dur="6s" begin="-2.78s" repeatCount="indefinite"/></circle>
<circle cx="311.4" cy="84.4" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-271.4 35.6 L-81.4 35.6 L78.6 -34.4 L188.6 -34.4" dur="6s" begin="-3.53s" repeatCount="indefinite"/></circle>
<circle cx="365.8" cy="60.6" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-325.8 59.4 L-135.8 59.4 L24.2 -10.6 L134.2 -10.6" dur="6s" begin="-4.28s" repeatCount="indefinite"/></circle>
<circle cx="422.9" cy="50.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-382.9 70.0 L-192.9 70.0 L-32.9 0.0 L77.1 0.0" dur="6s" begin="-5.03s" repeatCount="indefinite"/></circle>
<circle cx="482.2" cy="50.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-442.2 70.0 L-252.2 70.0 L-92.2 0.0 L17.8 0.0" dur="6s" begin="-5.78s" repeatCount="indefinite"/></circle>
<circle cx="51.9" cy="120.0" r="4.2" style="fill:#b9a3e6;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-11.9 0.0 L178.1 0.0 L338.1 70.0 L448.1 70.0" dur="6s" begin="-0.15s" repeatCount="indefinite"/></circle>
<circle cx="170.5" cy="120.0" r="4.2" style="fill:#b9a3e6;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-130.5 0.0 L59.5 0.0 L219.5 70.0 L329.5 70.0" dur="6s" begin="-1.65s" repeatCount="indefinite"/></circle>
<circle cx="284.2" cy="143.7" r="4.2" style="fill:#b9a3e6;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-244.2 -23.7 L-54.2 -23.7 L105.8 46.3 L215.8 46.3" dur="6s" begin="-3.15s" repeatCount="indefinite"/></circle>
<circle cx="393.2" cy="190.0" r="4.2" style="fill:#b9a3e6;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-353.2 -70.0 L-163.2 -70.0 L-3.2 0.0 L106.8 0.0" dur="6s" begin="-4.65s" repeatCount="indefinite"/></circle>
</svg>
:::

::: formula সংযোগ বিন্দু ও ও'মের সূত্র
সংযোগ বিন্দুতে $I$ ঢুকে $I_1$ ও $I_2$ হয়ে বের হলে

$$I = I_1 + I_2$$

যেকোনো অংশ $AB$-তে ($A$-র বিভব বেশি হলে)

$$I = \frac{V_A - V_B}{R} \qquad \text{বা} \qquad V_A - V_B = RI$$

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---|
| $I$ | অংশটির তড়িৎপ্রবাহ | অ্যাম্পিয়ার, $\mathrm{A}$ |
| $I_1,\ I_2$ | দুই শাখার তড়িৎপ্রবাহ | অ্যাম্পিয়ার, $\mathrm{A}$ |
| $V_A,\ V_B$ | অংশটির দুই প্রান্তের বিভব | ভোল্ট, $\mathrm{V}$ |
| $R$ | অংশটির রোধ | ও'ম, $\Omega$ |
:::

::: warn রোধ প্রবাহ "খেয়ে ফেলে" না
অনেকে ভাবে, একটি রোধ বা বাল্ব পার হলে প্রবাহ কমে যায়। না। এক পথে পরপর থাকা সব রোধে প্রবাহ $I$ একই। রোধ পার হলে কমে **বিভব**, প্রবাহ নয়।
:::

### একই বর্তনী, ভূমিসংযোগ দুই জায়গায়

ভূমির বিভব শূন্য ধরা হয়। বর্তনীর যে বিন্দু ভূমির সঙ্গে জোড়া (ভূমিসংলগ্ন), তার বিভবও তাই $0$। বাকি বিন্দুর বিভব সেখান থেকেই গোনা হয়। পাঠ্যবইয়ের চিত্র ১১.০৮-এ একটি ব্যাটারি $V$ আর একটি রোধ $R$, শুধু ভূমিসংযোগের জায়গা আলাদা।

::: fig চিত্র: (a) নিচের তার $DC$ ভূমিসংলগ্ন, (b) ওপরের তার $AB$ ভূমিসংলগ্ন (পাঠ্যবই চিত্র ১১.০৮ অবলম্বনে)
<svg viewBox="0 0 564 350" width="484" class="anim">
<path d="M78 145.0 V80 H218 V126.0" class="sR thick"/>
<path d="M78 155.0 V220 H218 V174.0" class="sA thick"/>
<line x1="61" y1="145" x2="95" y2="145" class="thick"/>
<line x1="69" y1="155" x2="87" y2="155" style="stroke-width:4"/>
<text x="56" y="141" class="num tR" text-anchor="middle">+</text>
<text x="58" y="170" class="num tA" text-anchor="middle">−</text>
<path d="M218 126 L226 130 L210 138 L226 146 L210 154 L226 162 L210 170 L218 174" class="sB thick"/>
<text x="40" y="155" class="lbl b" text-anchor="middle">V</text>
<text x="234" y="155" class="lbl b" text-anchor="start">R</text>
<g class="s1">
<line x1="148" y1="220" x2="148" y2="234" class="sC"/>
<line x1="135" y1="234" x2="161" y2="234" class="sC thick"/>
<line x1="140" y1="239" x2="156" y2="239" class="sC thick"/>
<line x1="144.5" y1="244" x2="151.5" y2="244" class="sC thick"/>
<rect x="49" y="230" width="50" height="23" rx="11" class="fillA sA"/>
<text x="74" y="246.5" class="num b tA" text-anchor="middle"><tspan font-style="italic">D</tspan>: 0</text>
<rect x="197" y="230" width="50" height="23" rx="11" class="fillA sA"/>
<text x="222" y="246.5" class="num b tA" text-anchor="middle"><tspan font-style="italic">C</tspan>: 0</text>
</g>
<g class="s2">
<rect x="49" y="48" width="50" height="23" rx="11" class="fillR sR"/>
<text x="74" y="64.5" class="num b tR" text-anchor="middle"><tspan font-style="italic">A</tspan>: V</text>
<rect x="197" y="48" width="50" height="23" rx="11" class="fillR sR"/>
<text x="222" y="64.5" class="num b tR" text-anchor="middle"><tspan font-style="italic">B</tspan>: V</text>
</g>
<g class="s3">
<path d="M144 116.0 A34 34 0 0 1 144 184.0" class="sD arrow"/>
<text x="148" y="156" class="lbl tD" text-anchor="middle">I</text>
</g>
<g class="s4">
<rect x="52" y="266" width="192" height="48" rx="6" class="fillY sN"/>
<text x="148" y="285" class="num" text-anchor="middle">R-এর দুই পাশে: V − 0 = V</text>
<text x="148" y="306" class="num b" text-anchor="middle">I = V/R</text>
</g>
<g class="s4">
<circle cx="89.7" cy="80.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-11.7 0.0 L128.3 0.0 L128.3 140.0 L-11.7 140.0 L-11.7 0.0" dur="7s" begin="-0.15s" repeatCount="indefinite"/></circle>
<circle cx="183.0" cy="80.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-105.0 0.0 L35.0 0.0 L35.0 140.0 L-105.0 140.0 L-105.0 0.0" dur="7s" begin="-1.31s" repeatCount="indefinite"/></circle>
<circle cx="218.0" cy="138.3" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-140.0 -58.3 L0.0 -58.3 L0.0 81.7 L-140.0 81.7 L-140.0 -58.3" dur="7s" begin="-2.48s" repeatCount="indefinite"/></circle>
<circle cx="206.3" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-128.3 -140.0 L11.7 -140.0 L11.7 0.0 L-128.3 0.0 L-128.3 -140.0" dur="7s" begin="-3.65s" repeatCount="indefinite"/></circle>
<circle cx="113.0" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-35.0 -140.0 L105.0 -140.0 L105.0 0.0 L-35.0 0.0 L-35.0 -140.0" dur="7s" begin="-4.81s" repeatCount="indefinite"/></circle>
<circle cx="78.0" cy="161.7" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M0.0 -81.7 L140.0 -81.7 L140.0 58.3 L0.0 58.3 L0.0 -81.7" dur="7s" begin="-5.98s" repeatCount="indefinite"/></circle>
</g>
<text x="148" y="336" class="bn b" text-anchor="middle">(a) DC তার ভূমিসংলগ্ন</text>
<path d="M366 145.0 V80 H506 V126.0" class="sA thick"/>
<path d="M366 155.0 V220 H506 V174.0" class="sD thick"/>
<line x1="349" y1="145" x2="383" y2="145" class="thick"/>
<line x1="357" y1="155" x2="375" y2="155" style="stroke-width:4"/>
<text x="344" y="141" class="num tR" text-anchor="middle">+</text>
<text x="346" y="170" class="num tA" text-anchor="middle">−</text>
<path d="M506 126 L514 130 L498 138 L514 146 L498 154 L514 162 L498 170 L506 174" class="sB thick"/>
<text x="328" y="155" class="lbl b" text-anchor="middle">V</text>
<text x="522" y="155" class="lbl b" text-anchor="start">R</text>
<g class="s1">
<path d="M422.0 80 V46 H452.0" class="sC"/>
<line x1="452" y1="46" x2="452" y2="58" class="sC"/>
<line x1="439" y1="58" x2="465" y2="58" class="sC thick"/>
<line x1="444" y1="63" x2="460" y2="63" class="sC thick"/>
<line x1="448.5" y1="68" x2="455.5" y2="68" class="sC thick"/>
<rect x="333" y="48" width="50" height="23" rx="11" class="fillA sA"/>
<text x="358" y="64.5" class="num b tA" text-anchor="middle"><tspan font-style="italic">A</tspan>: 0</text>
<rect x="489" y="48" width="50" height="23" rx="11" class="fillA sA"/>
<text x="514" y="64.5" class="num b tA" text-anchor="middle"><tspan font-style="italic">B</tspan>: 0</text>
</g>
<g class="s2">
<rect x="333" y="230" width="58" height="23" rx="11" class="fillD sD"/>
<text x="362" y="246.5" class="num b tD" text-anchor="middle"><tspan font-style="italic">D</tspan>: −V</text>
<rect x="481" y="230" width="58" height="23" rx="11" class="fillD sD"/>
<text x="510" y="246.5" class="num b tD" text-anchor="middle"><tspan font-style="italic">C</tspan>: −V</text>
</g>
<g class="s3">
<path d="M432 116.0 A34 34 0 0 1 432 184.0" class="sD arrow"/>
<text x="436" y="156" class="lbl tD" text-anchor="middle">I</text>
</g>
<g class="s4">
<rect x="340" y="266" width="192" height="48" rx="6" class="fillY sN"/>
<text x="436" y="285" class="num" text-anchor="middle">R-এর দুই পাশে: 0 − (−V) = V</text>
<text x="436" y="306" class="num b" text-anchor="middle">I = V/R</text>
</g>
<g class="s4">
<circle cx="377.7" cy="80.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-11.7 0.0 L128.3 0.0 L128.3 140.0 L-11.7 140.0 L-11.7 0.0" dur="7s" begin="-0.15s" repeatCount="indefinite"/></circle>
<circle cx="471.0" cy="80.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-105.0 0.0 L35.0 0.0 L35.0 140.0 L-105.0 140.0 L-105.0 0.0" dur="7s" begin="-1.31s" repeatCount="indefinite"/></circle>
<circle cx="506.0" cy="138.3" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-140.0 -58.3 L0.0 -58.3 L0.0 81.7 L-140.0 81.7 L-140.0 -58.3" dur="7s" begin="-2.48s" repeatCount="indefinite"/></circle>
<circle cx="494.3" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-128.3 -140.0 L11.7 -140.0 L11.7 0.0 L-128.3 0.0 L-128.3 -140.0" dur="7s" begin="-3.65s" repeatCount="indefinite"/></circle>
<circle cx="401.0" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-35.0 -140.0 L105.0 -140.0 L105.0 0.0 L-35.0 0.0 L-35.0 -140.0" dur="7s" begin="-4.81s" repeatCount="indefinite"/></circle>
<circle cx="366.0" cy="161.7" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M0.0 -81.7 L140.0 -81.7 L140.0 58.3 L0.0 58.3 L0.0 -81.7" dur="7s" begin="-5.98s" repeatCount="indefinite"/></circle>
</g>
<text x="436" y="336" class="bn b" text-anchor="middle">(b) AB তার ভূমিসংলগ্ন</text>
</svg>
:::

**(a) $DC$ ভূমিসংলগ্ন হলে:**

1. $C$ ও $D$ একই তারে, আর তারটি ভূমিসংলগ্ন; তাই $V_C = V_D = 0$।
2. ব্যাটারির $+$ প্রান্ত নিচের প্রান্তের চেয়ে $V$ বেশি; তাই $V_A = V$।
3. $A$ ও $B$ একই তারে; তাই $V_B = V$।
4. রোধ $R$ আছে $B$ ও $C$-এর মাঝে:

$$\begin{aligned}
V_B - V_C &= V - 0 = V \\
\therefore\ I &= \frac{V}{R}
\end{aligned}$$

**(b) $AB$ ভূমিসংলগ্ন হলে:**

1. $V_A = V_B = 0$।
2. ব্যাটারির দুই প্রান্তের পার্থক্য $V$ থাকতেই হবে: $V_A - V_D = V$, তাই $V_D = 0 - V = -V$।
3. $C$ ও $D$ একই তারে; তাই $V_C = -V$।
4. রোধের দুই প্রান্তে:

$$\begin{aligned}
V_B - V_C &= 0 - (-V) = V \\
\therefore\ I &= \frac{V}{R}
\end{aligned}$$

প্রতিটি বিন্দুর বিভব বদলে গেছে, কিন্তু বিভব **পার্থক্য** বদলায়নি; তাই প্রবাহও একই।

::: fig চিত্র: ভূমিসংযোগ সরালে পুরো বিভবের সিঁড়ি নিচে নামে, ধাপের উচ্চতা একই থাকে
<svg viewBox="0 0 540 248" width="540" class="anim">
<line x1="60" y1="50" x2="500" y2="50" class="grid"/>
<text x="50" y="55" class="num b" text-anchor="end">+V</text>
<line x1="60" y1="120" x2="500" y2="120" class="axis"/>
<text x="50" y="125" class="num b" text-anchor="end">0</text>
<line x1="60" y1="190" x2="500" y2="190" class="grid"/>
<text x="50" y="195" class="num b" text-anchor="end">−V</text>
<line x1="60" y1="215" x2="60" y2="24" class="axis arrow"/>
<text x="60" y="16" class="bn" text-anchor="middle">বিভব</text>
<g class="s1">
<line x1="110" y1="50" x2="220" y2="50" class="sR thick"/>
<line x1="110" y1="120" x2="220" y2="120" class="sA thick"/>
<text x="230" y="44" class="lbl" text-anchor="start">A, B</text>
<text x="230" y="138" class="lbl" text-anchor="start">D, C</text>
<line x1="150" y1="53" x2="150" y2="117" class="sB arrow2"/>
<text x="160" y="90" class="num b tB" text-anchor="start">পার্থক্য V</text>
<text x="165" y="236" class="bn b" text-anchor="middle">(a) DC ভূমিসংলগ্ন</text>
</g>
<g class="s2">
<line x1="330" y1="120" x2="440" y2="120" class="sA thick"/>
<line x1="330" y1="190" x2="440" y2="190" class="sD thick"/>
<text x="450" y="114" class="lbl" text-anchor="start">A, B</text>
<text x="450" y="184" class="lbl" text-anchor="start">D, C</text>
<line x1="370" y1="123" x2="370" y2="187" class="sB arrow2"/>
<text x="380" y="160" class="num b tB" text-anchor="start">পার্থক্য V</text>
<text x="385" y="236" class="bn b" text-anchor="middle">(b) AB ভূমিসংলগ্ন</text>
</g>
</svg>
:::

::: compare চিত্র (a) বনাম চিত্র (b)
| বিষয় | (a) $DC$ ভূমিসংলগ্ন | (b) $AB$ ভূমিসংলগ্ন |
|---|---|---|
| $A$ ও $B$-এর বিভব | $V$ | $0$ |
| $C$ ও $D$-এর বিভব | $0$ | $-V$ |
| $R$-এর বিভব পার্থক্য | $V$ | $V$ |
| তড়িৎপ্রবাহ | $\dfrac{V}{R}$ | $\dfrac{V}{R}$ |
| প্রবাহের দিক | ঘড়ির কাঁটার দিকে | ঘড়ির কাঁটার দিকে |
:::

::: compare বিভব বনাম বিভব পার্থক্য
| বিষয় | বিভব | বিভব পার্থক্য |
|---|---|---|
| কার থাকে | একটি বিন্দুর | দুটি বিন্দুর মধ্যে |
| কোথা থেকে মাপা | ভূমির (শূন্য বিভব) সাপেক্ষে | এক বিন্দুর সাপেক্ষে আরেক বিন্দু |
| ভূমিসংযোগ সরালে | বদলে যায় | একই থাকে |
| প্রবাহ ঠিক করে কি | একা পারে না | হ্যাঁ, $I = \dfrac{V}{R}$ |
| ঋণাত্মক হলে অর্থ | ভূমির চেয়ে কম বিভব | প্রথম বিন্দুর বিভব দ্বিতীয়টির চেয়ে কম |
| একক | $\mathrm{V}$ | $\mathrm{V}$ |
:::

::: warn ভূমির তারে প্রবাহ ধরো না
এসব চিত্রে ভূমিসংযোগ মাত্র এক জায়গায়। ভূমির তার দিয়ে প্রবাহ গিয়ে ফিরে আসার কোনো পথ নেই, তাই প্রবাহ শুধু মূল বর্তনীতেই ঘোরে। ভূমিসংযোগ এখানে কেবল জানায়, কোন বিন্দুর বিভব $0$।
:::

### যেভাবে যেকোনো বর্তনী বিশ্লেষণ করবে

::: steps বর্তনী বিশ্লেষণের ছয় ধাপ
1. **শূন্য খোঁজো:** ভূমিসংলগ্ন বিন্দু ও তার সঙ্গে একই তারে থাকা সব বিন্দুর বিভব $0$ লেখো।
2. **ব্যাটারি পার হও:** ব্যাটারির লম্বা দাগের প্রান্ত অন্য প্রান্তের চেয়ে $V$ ভোল্ট বেশি।
3. **তার ধরে ছড়াও:** একই তারের সব বিন্দুতে একই বিভব বসাও।
4. **খোলা শাখা বাদ দাও:** খোলা প্রান্তের শাখায় $I = 0$; হিসাবে তার রোধ যোগ কোরো না।
5. **প্রবাহ বের করো:** এক পথে একাধিক রোধ থাকলে মোট রোধ দিয়ে $I = \dfrac{V}{R}$; শাখা আলাদা হলে প্রতি শাখায় আলাদা করে।
6. **ধাপে ধাপে নামো ও মেলাও:** প্রতি রোধে $RI$ বিয়োগ করে পরের বিন্দুর বিভব লেখো; শেষে ভূমিতে $0$ এলে হিসাব ঠিক।
:::
