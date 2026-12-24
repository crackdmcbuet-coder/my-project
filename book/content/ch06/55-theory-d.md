## ৬.৪ লেখচিত্রের সাহায্যে সরল সহসমীকরণের সমাধান

::: easy ছবি এঁকে সমাধান
এতক্ষণ হিসাব কষে সমাধান বের করেছ। এবার একই সমাধান **ছবি এঁকে** বের করবে। ছক কাগজে প্রতিটি সমীকরণের জন্য একটি করে সরলরেখা আঁকা যায়। দুটি সমীকরণ মানে দুটি রেখা। রেখা দুটি যে বিন্দুতে একে অন্যকে কাটে (ছেদ করে), সেই বিন্দুর স্থানাঙ্কই সমাধান।

ভাবো, দুটি সোজা রাস্তা একটি মোড়ে এসে মিলেছে। মোড়টি দুই রাস্তারই অংশ। ঠিক তেমনি ছেদবিন্দুটি দুই রেখারই ওপরে আছে, তাই এটি দুই সমীকরণকেই সিদ্ধ করে।
:::

### আগে একটু ঝালাই: ছক কাগজে বিন্দু বসানো

সপ্তম শ্রেণিতে তুমি এগুলো শিখেছ। একবার মনে করে নাও।

::: def অক্ষ, মূলবিন্দু ও স্থানাঙ্ক
- আনুভূমিক (শোয়ানো) রেখা $XOX'$ হলো **$x$-অক্ষ**, আর উল্লম্ব (খাড়া) রেখা $YOY'$ হলো **$y$-অক্ষ**।
- অক্ষ দুটি যে বিন্দুতে ছেদ করে সেটি **মূলবিন্দু** $O$; এর স্থানাঙ্ক $(০, ০)$।
- কোনো বিন্দুর স্থানাঙ্ক $(x, y)$ লেখা হয়। প্রথম সংখ্যা $x$ হলো **ভুজ** — মূলবিন্দু থেকে ডানে ($+$) বা বামে ($-$) কত ঘর। দ্বিতীয় সংখ্যা $y$ হলো **কোটি** — উপরে ($+$) বা নিচে ($-$) কত ঘর।
- অক্ষ দুটি ছক কাগজকে চার ভাগ করে; প্রতিটি ভাগকে **চতুর্ভাগ** বলে।
:::

<svg viewBox="0 0 288 240" width="331" data-caption="চিত্র: দুই অক্ষ, মূলবিন্দু ও চারটি চতুর্ভাগ">
<rect x="24" y="24" width="240" height="192" fill="#ffffff" stroke="#cbd5e1" stroke-width="0.8"/>
<path d="M48 24V216M72 24V216M96 24V216M120 24V216M168 24V216M192 24V216M216 24V216M240 24V216M24 216H264M24 192H264M24 168H264M24 144H264M24 96H264M24 72H264M24 48H264M24 24H264" fill="none" stroke="#e2e8f0" stroke-width="0.7"/>
<path d="M24 24V216M144 24V216M264 24V216M24 120H264" fill="none" stroke="#cbd5e1" stroke-width="0.7"/>
<line x1="10" y1="120.0" x2="278" y2="120.0" stroke="#1e293b" stroke-width="1.4"/>
<line x1="144.0" y1="10" x2="144.0" y2="230" stroke="#1e293b" stroke-width="1.4"/>
<polygon points="283,120.0 273,116.5 273,123.5" fill="#1e293b"/>
<polygon points="5,120.0 15,116.5 15,123.5" fill="#1e293b"/>
<polygon points="144.0,5 140.5,15 147.5,15" fill="#1e293b"/>
<polygon points="144.0,235 140.5,225 147.5,225" fill="#1e293b"/>
<text x="276" y="113.0" font-size="12" font-style="italic" text-anchor="middle">X</text>
<text x="13" y="113.0" font-size="12" font-style="italic" text-anchor="middle">X′</text>
<text x="153.0" y="16" font-size="12" font-style="italic">Y</text>
<text x="153.0" y="233" font-size="12" font-style="italic">Y′</text>
<text x="48.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−৪</text><text x="48.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">−৪</text>
<text x="72.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−৩</text><text x="72.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">−৩</text>
<text x="96.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="96.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">−২</text>
<text x="120.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="120.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">−১</text>
<text x="168.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="168.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">১</text>
<text x="192.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="192.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">২</text>
<text x="216.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="216.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">৩</text>
<text x="240.0" y="131.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="240.0" y="131.5" font-size="9" text-anchor="middle" fill="#475569">৪</text>
<text x="139.5" y="171.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="139.5" y="171.2" font-size="9" text-anchor="end" fill="#475569">−২</text>
<text x="139.5" y="147.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="139.5" y="147.2" font-size="9" text-anchor="end" fill="#475569">−১</text>
<text x="139.5" y="99.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="139.5" y="99.2" font-size="9" text-anchor="end" fill="#475569">১</text>
<text x="139.5" y="75.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="139.5" y="75.2" font-size="9" text-anchor="end" fill="#475569">২</text>
<text x="139.0" y="132.0" font-size="12" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">O</tspan></text><text x="139.0" y="132.0" font-size="12" text-anchor="end" fill="#1e293b"><tspan font-style="italic">O</tspan></text>
<text x="206.4" y="43.2" font-size="11.5" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">প্রথম চতুর্ভাগ (+, +)</text><text x="206.4" y="43.2" font-size="11.5" text-anchor="middle" fill="#475569">প্রথম চতুর্ভাগ (+, +)</text>
<text x="81.6" y="43.2" font-size="11.5" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">দ্বিতীয় চতুর্ভাগ (−, +)</text><text x="81.6" y="43.2" font-size="11.5" text-anchor="middle" fill="#475569">দ্বিতীয় চতুর্ভাগ (−, +)</text>
<text x="81.6" y="199.2" font-size="11.5" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">তৃতীয় চতুর্ভাগ (−, −)</text><text x="81.6" y="199.2" font-size="11.5" text-anchor="middle" fill="#475569">তৃতীয় চতুর্ভাগ (−, −)</text>
<text x="206.4" y="199.2" font-size="11.5" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">চতুর্থ চতুর্ভাগ (+, −)</text><text x="206.4" y="199.2" font-size="11.5" text-anchor="middle" fill="#475569">চতুর্থ চতুর্ভাগ (+, −)</text>
<circle cx="216.0" cy="72.0" r="2.8" fill="#0f766e"/>
<circle cx="96.0" cy="96.0" r="2.8" fill="#0f766e"/>
<circle cx="72.0" cy="168.0" r="2.8" fill="#0f766e"/>
<circle cx="240.0" cy="144.0" r="2.8" fill="#0f766e"/>
<text x="223.0" y="67.0" font-size="10.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">P</tspan>(৩, ২)</text><text x="223.0" y="67.0" font-size="10.5" text-anchor="start" fill="#0f766e"><tspan font-style="italic">P</tspan>(৩, ২)</text>
<text x="89.0" y="91.0" font-size="10.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">Q</tspan>(−২, ১)</text><text x="89.0" y="91.0" font-size="10.5" text-anchor="end" fill="#0f766e"><tspan font-style="italic">Q</tspan>(−২, ১)</text>
<text x="80.0" y="163.0" font-size="10.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">R</tspan>(−৩, −২)</text><text x="80.0" y="163.0" font-size="10.5" text-anchor="start" fill="#0f766e"><tspan font-style="italic">R</tspan>(−৩, −২)</text>
<text x="240.0" y="159.0" font-size="10.5" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">S</tspan>(৪, −১)</text><text x="240.0" y="159.0" font-size="10.5" text-anchor="middle" fill="#0f766e"><tspan font-style="italic">S</tspan>(৪, −১)</text>
</svg>

| চতুর্ভাগ | ভুজ ($x$) | কোটি ($y$) | উদাহরণ |
|---|---|---|---|
| প্রথম | $+$ | $+$ | $P(৩, ২)$ |
| দ্বিতীয় | $-$ | $+$ | $Q(-২, ১)$ |
| তৃতীয় | $-$ | $-$ | $R(-৩, -২)$ |
| চতুর্থ | $+$ | $-$ | $S(৪, -১)$ |

::: tip বিন্দু বসানোর সহজ উপায়
$(৩, ২)$ বসাতে: মূলবিন্দু থেকে আগে ডানে ৩ ঘর, তারপর উপরে ২ ঘর। $(-৩, -২)$ বসাতে: বামে ৩ ঘর, তারপর নিচে ২ ঘর। সবসময় **আগে $x$ (ডানে-বামে), পরে $y$ (উপরে-নিচে)**। $x$-অক্ষের ওপরের সব বিন্দুর কোটি ০, আর $y$-অক্ষের ওপরের সব বিন্দুর ভুজ ০।
:::

### একটি সমীকরণ মানে একটি সরলরেখা

$x + y = ৫$ সমীকরণটি দেখো। এর সমাধান একটি নয়, অনেক: $(০, ৫),$ $(১, ৪),$ $(২, ৩),$ $(৩, ২),$ $(৪, ১),$ $(৫, ০)$ … কারণ প্রতিটিতে $x$ ও $y$ যোগ করলে ৫ হয়। এই বিন্দুগুলো ছক কাগজে বসালে দেখবে সবগুলো **এক সরলরেখায়** পড়েছে।

<svg viewBox="0 0 264 264" width="304" data-caption="চিত্র: x + y = ৫ সমীকরণের সব সমাধান একটি সরলরেখার ওপর">
<rect x="24" y="24" width="216" height="216" fill="#ffffff" stroke="#cbd5e1" stroke-width="0.8"/>
<path d="M24 24V240M48 24V240M96 24V240M120 24V240M144 24V240M168 24V240M216 24V240M240 24V240M24 240H240M24 216H240M24 168H240M24 144H240M24 120H240M24 96H240M24 48H240M24 24H240" fill="none" stroke="#e2e8f0" stroke-width="0.7"/>
<path d="M72 24V240M192 24V240M24 192H240M24 72H240" fill="none" stroke="#cbd5e1" stroke-width="0.7"/>
<line x1="10" y1="192.0" x2="254" y2="192.0" stroke="#1e293b" stroke-width="1.4"/>
<line x1="72.0" y1="10" x2="72.0" y2="254" stroke="#1e293b" stroke-width="1.4"/>
<polygon points="259,192.0 249,188.5 249,195.5" fill="#1e293b"/>
<polygon points="5,192.0 15,188.5 15,195.5" fill="#1e293b"/>
<polygon points="72.0,5 68.5,15 75.5,15" fill="#1e293b"/>
<polygon points="72.0,259 68.5,249 75.5,249" fill="#1e293b"/>
<text x="252" y="185.0" font-size="12" font-style="italic" text-anchor="middle">X</text>
<text x="13" y="185.0" font-size="12" font-style="italic" text-anchor="middle">X′</text>
<text x="81.0" y="16" font-size="12" font-style="italic">Y</text>
<text x="81.0" y="257" font-size="12" font-style="italic">Y′</text>
<text x="48.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="48.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">−১</text>
<text x="96.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="96.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">১</text>
<text x="120.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="120.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">২</text>
<text x="144.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="144.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">৩</text>
<text x="168.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="168.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">৪</text>
<text x="192.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="192.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">৫</text>
<text x="216.0" y="203.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="216.0" y="203.5" font-size="9" text-anchor="middle" fill="#475569">৬</text>
<text x="67.5" y="219.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="67.5" y="219.2" font-size="9" text-anchor="end" fill="#475569">−১</text>
<text x="67.5" y="171.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="67.5" y="171.2" font-size="9" text-anchor="end" fill="#475569">১</text>
<text x="67.5" y="147.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="67.5" y="147.2" font-size="9" text-anchor="end" fill="#475569">২</text>
<text x="67.5" y="123.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="67.5" y="123.2" font-size="9" text-anchor="end" fill="#475569">৩</text>
<text x="67.5" y="99.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="67.5" y="99.2" font-size="9" text-anchor="end" fill="#475569">৪</text>
<text x="67.5" y="51.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="67.5" y="51.2" font-size="9" text-anchor="end" fill="#475569">৬</text>
<text x="67.0" y="204.0" font-size="12" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">O</tspan></text><text x="67.0" y="204.0" font-size="12" text-anchor="end" fill="#1e293b"><tspan font-style="italic">O</tspan></text>
<line x1="31.2" y1="31.2" x2="232.8" y2="232.8" stroke="#0f766e" stroke-width="1.7"/>
<circle cx="72.0" cy="72.0" r="2.6" fill="#0f766e"/>
<circle cx="96.0" cy="96.0" r="2.6" fill="#0f766e"/>
<circle cx="120.0" cy="120.0" r="2.6" fill="#0f766e"/>
<circle cx="144.0" cy="144.0" r="2.6" fill="#0f766e"/>
<circle cx="168.0" cy="168.0" r="2.6" fill="#0f766e"/>
<circle cx="192.0" cy="192.0" r="2.6" fill="#0f766e"/>
<text x="210.9" y="229.4" font-size="11" text-anchor="end" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৫</text><text x="210.9" y="229.4" font-size="11" text-anchor="end" font-weight="600" fill="#0f766e"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৫</text>
<text x="76.2" y="66.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, ৫)</text><text x="76.2" y="66.0" font-size="9.5" text-anchor="start" fill="#0f766e">(০, ৫)</text>
<text x="100.2" y="90.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(১, ৪)</text><text x="100.2" y="90.0" font-size="9.5" text-anchor="start" fill="#0f766e">(১, ৪)</text>
<text x="124.2" y="114.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(২, ৩)</text><text x="124.2" y="114.0" font-size="9.5" text-anchor="start" fill="#0f766e">(২, ৩)</text>
<text x="148.2" y="138.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৩, ২)</text><text x="148.2" y="138.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৩, ২)</text>
<text x="172.2" y="162.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৪, ১)</text><text x="172.2" y="162.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৪, ১)</text>
<text x="196.2" y="186.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৫, ০)</text><text x="196.2" y="186.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৫, ০)</text>
</svg>

::: tip
- $ax + by = c$ আকারের প্রতিটি সমীকরণের লেখচিত্র একটি সরলরেখা। এ জন্যই এর নাম **সরল** সমীকরণ।
- রেখার ওপরের **প্রতিটি বিন্দু** সমীকরণটির একটি সমাধান; আর রেখার বাইরের কোনো বিন্দু সমাধান নয়।
- একটি সরলরেখা আঁকতে দুটি বিন্দুই যথেষ্ট। তবু অন্তত **তিনটি** বিন্দু নেওয়া ভালো — তিনটি এক রেখায় না পড়লে বুঝবে হিসাবে ভুল হয়েছে।
:::

### দুটি রেখার ছেদবিন্দুই সমাধান

সহসমীকরণে দুটি সমীকরণ থাকে, তাই ছক কাগজে দুটি সরলরেখা পাওয়া যায়। আমরা এমন $(x, y)$ খুঁজছি যা **দুটি সমীকরণকেই একসাথে** সিদ্ধ করে — অর্থাৎ এমন বিন্দু যা দুই রেখারই ওপরে আছে। সেটি হলো রেখা দুটির **ছেদবিন্দু**। দুটি ভিন্ন সরলরেখা একটির বেশি বিন্দুতে ছেদ করতে পারে না, তাই সমাধানও একটিই।

::: def লেখচিত্রে সমাধান
দুইটি সরল সমীকরণের লেখ দুইটি সরলরেখা। এদের ছেদবিন্দুর স্থানাঙ্ক $(x, y)$-ই সহসমীকরণের সমাধান (মূল): ছেদবিন্দুর **ভুজ** হলো $x$-এর মান এবং **কোটি** হলো $y$-এর মান।
:::

::: rule লেখচিত্রের সাহায্যে সমাধানের ধাপ
1. প্রতিটি সমীকরণকে $y = \ldots$ আকারে লেখো (যেমন $x + y = ৭$ থেকে $y = ৭ - x$)।
2. $x$-এর ৩–৪টি সুবিধাজনক মান নিয়ে প্রতিটির জন্য $y$ বের করো এবং একটি **ছক** বানাও। দুই সমীকরণের জন্য দুটি ছক।
3. ছক কাগজে $XOX'$ ও $YOY'$ অক্ষ আঁকো, মূলবিন্দু $O$ চিহ্নিত করো এবং **স্কেল** লেখো (যেমন: ক্ষুদ্রতম বর্গের প্রতি বাহু = ১ একক)।
4. প্রথম ছকের বিন্দুগুলো বসাও, স্কেল (রুলার) দিয়ে যোগ করো এবং দুই দিকে বাড়িয়ে দাও। এটি প্রথম সমীকরণের রেখা।
5. একই কাগজে দ্বিতীয় ছকের বিন্দুগুলো বসিয়ে দ্বিতীয় রেখা আঁকো।
6. রেখা দুটির ছেদবিন্দু চিহ্নিত করো (ধরো $A$) এবং এর ভুজ ও কোটি পড়ে নাও।
7. মান দুটি মূল সমীকরণে বসিয়ে যাচাই করো। তারপর লেখো: নির্ণেয় সমাধান $(x, y) = \ldots$
:::

::: tip $x$-এর মান বাছাইয়ের কৌশল
এমন $x$ নাও যাতে $y$ পূর্ণসংখ্যা হয় — ভগ্নাংশ বিন্দু বসানো কঠিন। যেমন $y = \dfrac{১০ - ৩x}{৪}$ হলে $x = ২$ নিলে $y = ১,$ $x = -২$ নিলে $y = ৪,$ $x = ৬$ নিলে $y = -২$। লবটি যেন হর দিয়ে ভাগ যায় — এভাবে মান খুঁজে নাও। বিন্দুগুলো একটু দূরে দূরে নিলে রেখা বেশি নিখুঁত হয়।
:::

::: example উদাহরণ ৬
লেখের সাহায্যে সমাধান করো:

$$\begin{aligned}
x + y &= ৭ \quad \cdots (i) \\
x - y &= ১ \quad \cdots (ii)
\end{aligned}$$

::: sol
**ধাপ ১: প্রথম সমীকরণের ছক।** সমীকরণ $(i)$ থেকে পাই, $y = ৭ - x \quad \cdots (iii)$

$x$-এর বিভিন্ন মানের জন্য $y$-এর মান বের করি (যেমন $x = -২$ হলে $y = ৭ - (-২) = ৯$):

| $x$ | $-২$ | $-১$ | $০$ | $১$ | $২$ | $৩$ | $৪$ |
|---|---|---|---|---|---|---|---|
| $y$ | $৯$ | $৮$ | $৭$ | $৬$ | $৫$ | $৪$ | $৩$ |

**ধাপ ২: দ্বিতীয় সমীকরণের ছক।** সমীকরণ $(ii)$ থেকে পাই, $y = x - ১ \quad \cdots (iv)$

| $x$ | $-২$ | $-১$ | $০$ | $১$ | $২$ | $৩$ | $৪$ |
|---|---|---|---|---|---|---|---|
| $y$ | $-৩$ | $-২$ | $-১$ | $০$ | $১$ | $২$ | $৩$ |

**ধাপ ৩: লেখ অঙ্কন।** মনে করি, $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ এবং $O$ মূলবিন্দু। উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহুর দৈর্ঘ্যকে একক ধরি।

<svg viewBox="0 0 290 356" width="334" data-caption="লেখচিত্র (উদাহরণ ৬) — স্কেল: উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহু = ১ একক">
<rect x="24" y="24" width="242" height="308" fill="#ffffff" stroke="#cbd5e1" stroke-width="0.8"/>
<path d="M24 24V332M46 24V332M68 24V332M112 24V332M134 24V332M156 24V332M178 24V332M222 24V332M244 24V332M266 24V332M24 332H266M24 310H266M24 288H266M24 266H266M24 222H266M24 200H266M24 178H266M24 156H266M24 112H266M24 90H266M24 68H266M24 46H266" fill="none" stroke="#e2e8f0" stroke-width="0.7"/>
<path d="M90 24V332M200 24V332M24 244H266M24 134H266M24 24H266" fill="none" stroke="#cbd5e1" stroke-width="0.7"/>
<line x1="10" y1="244.0" x2="280" y2="244.0" stroke="#1e293b" stroke-width="1.4"/>
<line x1="90.0" y1="10" x2="90.0" y2="346" stroke="#1e293b" stroke-width="1.4"/>
<polygon points="285,244.0 275,240.5 275,247.5" fill="#1e293b"/>
<polygon points="5,244.0 15,240.5 15,247.5" fill="#1e293b"/>
<polygon points="90.0,5 86.5,15 93.5,15" fill="#1e293b"/>
<polygon points="90.0,351 86.5,341 93.5,341" fill="#1e293b"/>
<text x="278" y="237.0" font-size="12" font-style="italic" text-anchor="middle">X</text>
<text x="13" y="237.0" font-size="12" font-style="italic" text-anchor="middle">X′</text>
<text x="99.0" y="16" font-size="12" font-style="italic">Y</text>
<text x="99.0" y="349" font-size="12" font-style="italic">Y′</text>
<text x="46.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="46.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">−২</text>
<text x="68.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="68.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">−১</text>
<text x="112.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="112.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">১</text>
<text x="156.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="156.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">৩</text>
<text x="178.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="178.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">৪</text>
<text x="200.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="200.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">৫</text>
<text x="222.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="222.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">৬</text>
<text x="244.0" y="255.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৭</text><text x="244.0" y="255.5" font-size="9" text-anchor="middle" fill="#475569">৭</text>
<text x="85.5" y="291.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="85.5" y="291.2" font-size="9" text-anchor="end" fill="#475569">−২</text>
<text x="85.5" y="225.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="85.5" y="225.2" font-size="9" text-anchor="end" fill="#475569">১</text>
<text x="85.5" y="203.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="85.5" y="203.2" font-size="9" text-anchor="end" fill="#475569">২</text>
<text x="85.5" y="181.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="85.5" y="181.2" font-size="9" text-anchor="end" fill="#475569">৩</text>
<text x="85.5" y="159.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="85.5" y="159.2" font-size="9" text-anchor="end" fill="#475569">৪</text>
<text x="85.5" y="137.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="85.5" y="137.2" font-size="9" text-anchor="end" fill="#475569">৫</text>
<text x="85.5" y="115.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="85.5" y="115.2" font-size="9" text-anchor="end" fill="#475569">৬</text>
<text x="85.5" y="71.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৮</text><text x="85.5" y="71.2" font-size="9" text-anchor="end" fill="#475569">৮</text>
<text x="85.5" y="49.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৯</text><text x="85.5" y="49.2" font-size="9" text-anchor="end" fill="#475569">৯</text>
<text x="85.0" y="256.0" font-size="12" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">O</tspan></text><text x="85.0" y="256.0" font-size="12" text-anchor="end" fill="#1e293b"><tspan font-style="italic">O</tspan></text>
<line x1="30.6" y1="30.6" x2="259.4" y2="259.4" stroke="#0f766e" stroke-width="1.7"/>
<line x1="30.6" y1="325.4" x2="259.4" y2="96.6" stroke="#1d4ed8" stroke-width="1.7"/>
<circle cx="46.0" cy="46.0" r="2.6" fill="#0f766e"/>
<circle cx="68.0" cy="68.0" r="2.6" fill="#0f766e"/>
<circle cx="90.0" cy="90.0" r="2.6" fill="#0f766e"/>
<circle cx="112.0" cy="112.0" r="2.6" fill="#0f766e"/>
<circle cx="134.0" cy="134.0" r="2.6" fill="#0f766e"/>
<circle cx="156.0" cy="156.0" r="2.6" fill="#0f766e"/>
<circle cx="178.0" cy="178.0" r="2.6" fill="#0f766e"/>
<circle cx="46.0" cy="310.0" r="2.6" fill="#1d4ed8"/>
<circle cx="68.0" cy="288.0" r="2.6" fill="#1d4ed8"/>
<circle cx="90.0" cy="266.0" r="2.6" fill="#1d4ed8"/>
<circle cx="112.0" cy="244.0" r="2.6" fill="#1d4ed8"/>
<circle cx="134.0" cy="222.0" r="2.6" fill="#1d4ed8"/>
<circle cx="156.0" cy="200.0" r="2.6" fill="#1d4ed8"/>
<circle cx="178.0" cy="178.0" r="2.6" fill="#1d4ed8"/>
<text x="187.0" y="181.8" font-size="11.5" text-anchor="start" font-weight="700" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">A</tspan>(৪, ৩)</text><text x="187.0" y="181.8" font-size="11.5" text-anchor="start" font-weight="700" fill="#dc2626"><tspan font-style="italic">A</tspan>(৪, ৩)</text>
<text x="220.2" y="238.7" font-size="11" text-anchor="end" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৭</text><text x="220.2" y="238.7" font-size="11" text-anchor="end" font-weight="600" fill="#0f766e"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৭</text>
<text x="238.9" y="105.2" font-size="11" text-anchor="end" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> − <tspan font-style="italic">y</tspan> = ১</text><text x="238.9" y="105.2" font-size="11" text-anchor="end" font-weight="600" fill="#1d4ed8"><tspan font-style="italic">x</tspan> − <tspan font-style="italic">y</tspan> = ১</text>
<text x="50.2" y="40.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−২, ৯)</text><text x="50.2" y="40.0" font-size="9.5" text-anchor="start" fill="#0f766e">(−২, ৯)</text>
<text x="63.8" y="79.7" font-size="9.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−১, ৮)</text><text x="63.8" y="79.7" font-size="9.5" text-anchor="end" fill="#0f766e">(−১, ৮)</text>
<text x="94.2" y="84.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, ৭)</text><text x="94.2" y="84.0" font-size="9.5" text-anchor="start" fill="#0f766e">(০, ৭)</text>
<text x="116.2" y="106.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(১, ৬)</text><text x="116.2" y="106.0" font-size="9.5" text-anchor="start" fill="#0f766e">(১, ৬)</text>
<text x="138.2" y="128.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(২, ৫)</text><text x="138.2" y="128.0" font-size="9.5" text-anchor="start" fill="#0f766e">(২, ৫)</text>
<text x="160.2" y="150.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৩, ৪)</text><text x="160.2" y="150.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৩, ৪)</text>
<text x="50.2" y="321.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−২, −৩)</text><text x="50.2" y="321.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(−২, −৩)</text>
<text x="63.8" y="282.0" font-size="9.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−১, −২)</text><text x="63.8" y="282.0" font-size="9.5" text-anchor="end" fill="#1d4ed8">(−১, −২)</text>
<text x="94.2" y="277.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, −১)</text><text x="94.2" y="277.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(০, −১)</text>
<text x="116.2" y="255.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(১, ০)</text><text x="116.2" y="255.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(১, ০)</text>
<text x="138.2" y="233.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(২, ১)</text><text x="138.2" y="233.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(২, ১)</text>
<text x="160.2" y="211.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৩, ২)</text><text x="160.2" y="211.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(৩, ২)</text>
<circle cx="178.0" cy="178.0" r="4.4" fill="none" stroke="#dc2626" stroke-width="1.2"/>
<circle cx="178.0" cy="178.0" r="2.4" fill="#dc2626"/>
</svg>

প্রথম ছকের $(-২, ৯),$ $(-১, ৮),$ $(০, ৭),$ $(১, ৬),$ $(২, ৫),$ $(৩, ৪)$ ও $(৪, ৩)$ বিন্দুগুলো ছক কাগজে স্থাপন করি। বিন্দুগুলো যোগ করে উভয় দিকে বর্ধিত করলে সমীকরণ $(i)$-এর সরলরেখাটি পাই।

আবার দ্বিতীয় ছকের $(-২, -৩),$ $(-১, -২),$ $(০, -১),$ $(১, ০),$ $(২, ১),$ $(৩, ২)$ ও $(৪, ৩)$ বিন্দুগুলো স্থাপন করে যোগ করি ও উভয় দিকে বর্ধিত করি। এটি সমীকরণ $(ii)$-এর সরলরেখা।

**ধাপ ৪: ছেদবিন্দু পড়া।** রেখা দুটি পরস্পরকে $A$ বিন্দুতে ছেদ করেছে। $A$ বিন্দু দুই রেখারই সাধারণ বিন্দু, তাই এর স্থানাঙ্ক দুই সমীকরণকেই সিদ্ধ করে। লেখ থেকে দেখা যায়, $A$ বিন্দুর ভুজ ৪ এবং কোটি ৩।

**যাচাই:** $৪ + ৩ = ৭$ এবং $৪ - ৩ = ১$ — দুটি সমীকরণই সিদ্ধ হয়েছে।

**উত্তর:** নির্ণেয় সমাধান $(x, y) = (৪, ৩)$
:::
:::

::: easy লক্ষ করো
দুটি ছকেই শেষ বিন্দুটি $(৪, ৩)$। যে বিন্দু দুই ছকেই আছে, সেটি দুই রেখার ওপরেই আছে — অর্থাৎ সেটিই ছেদবিন্দু। তবে সব সময় ছকে এমন মিল পাওয়া যাবে না; তখন রেখা এঁকে ছেদবিন্দু খুঁজে নিতে হবে। পরীক্ষায় এত বেশি বিন্দু নেওয়ার দরকার নেই, প্রতিটি রেখার জন্য ৩–৪টি বিন্দুই যথেষ্ট।
:::

::: example উদাহরণ ৭
লেখের সাহায্যে সমাধান করো:

$$\begin{aligned}
৩x + ৪y &= ১০ \quad \cdots (i) \\
x - y &= ১ \quad \cdots (ii)
\end{aligned}$$

::: sol
**ধাপ ১: প্রথম সমীকরণের ছক।** সমীকরণ $(i)$ থেকে পাই,

$$\begin{aligned}
৪y &= ১০ - ৩x \\
\therefore y &= \dfrac{১০ - ৩x}{৪}
\end{aligned}$$

$x$-এর বিভিন্ন মানের জন্য $y$-এর মান বের করি। যেমন $x = ০$ হলে $y = \dfrac{১০}{৪} = \dfrac{৫}{২},$ আর $x = ৪$ হলে $y = \dfrac{১০ - ১২}{৪} = -\dfrac{১}{২}$।

| $x$ | $-২$ | $০$ | $২$ | $৪$ | $৬$ |
|---|---|---|---|---|---|
| $y$ | $৪$ | $\dfrac{৫}{২}$ | $১$ | $-\dfrac{১}{২}$ | $-২$ |

**ধাপ ২: দ্বিতীয় সমীকরণের ছক।** সমীকরণ $(ii)$ থেকে পাই, $y = x - ১$

| $x$ | $-২$ | $০$ | $২$ | $৪$ | $৬$ |
|---|---|---|---|---|---|
| $y$ | $-৩$ | $-১$ | $১$ | $৩$ | $৫$ |

**ধাপ ৩: লেখ অঙ্কন।** মনে করি, $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ এবং $O$ মূলবিন্দু। উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহুর দৈর্ঘ্যকে একক ধরি।

প্রথম ছকের $(-২, ৪),$ $\left(০, \dfrac{৫}{২}\right),$ $(২, ১),$ $\left(৪, -\dfrac{১}{২}\right)$ ও $(৬, -২)$ বিন্দুগুলো স্থাপন করে যোগ করি ও উভয় দিকে বর্ধিত করি। এটি সমীকরণ $(i)$-এর সরলরেখা। ($\dfrac{৫}{২} = ২.৫,$ অর্থাৎ ২ ও ৩-এর ঠিক মাঝখানে; $-\dfrac{১}{২}$ হলো ০ ও $-১$-এর ঠিক মাঝখানে।)

আবার দ্বিতীয় ছকের $(-২, -৩),$ $(০, -১),$ $(২, ১),$ $(৪, ৩)$ ও $(৬, ৫)$ বিন্দুগুলো স্থাপন করে যোগ করি ও উভয় দিকে বর্ধিত করি। এটি সমীকরণ $(ii)$-এর সরলরেখা।

<svg viewBox="0 0 290 268" width="334" data-caption="লেখচিত্র (উদাহরণ ৭) — স্কেল: উভয় অক্ষে ক্ষুদ্রতম বর্গের প্রতি বাহু = ১ একক">
<rect x="24" y="24" width="242" height="220" fill="#ffffff" stroke="#cbd5e1" stroke-width="0.8"/>
<path d="M24 24V244M46 24V244M68 24V244M112 24V244M134 24V244M156 24V244M178 24V244M222 24V244M244 24V244M266 24V244M24 244H266M24 222H266M24 200H266M24 178H266M24 134H266M24 112H266M24 90H266M24 68H266M24 24H266" fill="none" stroke="#e2e8f0" stroke-width="0.7"/>
<path d="M90 24V244M200 24V244M24 156H266M24 46H266" fill="none" stroke="#cbd5e1" stroke-width="0.7"/>
<line x1="10" y1="156.0" x2="280" y2="156.0" stroke="#1e293b" stroke-width="1.4"/>
<line x1="90.0" y1="10" x2="90.0" y2="258" stroke="#1e293b" stroke-width="1.4"/>
<polygon points="285,156.0 275,152.5 275,159.5" fill="#1e293b"/>
<polygon points="5,156.0 15,152.5 15,159.5" fill="#1e293b"/>
<polygon points="90.0,5 86.5,15 93.5,15" fill="#1e293b"/>
<polygon points="90.0,263 86.5,253 93.5,253" fill="#1e293b"/>
<text x="278" y="149.0" font-size="12" font-style="italic" text-anchor="middle">X</text>
<text x="13" y="149.0" font-size="12" font-style="italic" text-anchor="middle">X′</text>
<text x="99.0" y="16" font-size="12" font-style="italic">Y</text>
<text x="99.0" y="261" font-size="12" font-style="italic">Y′</text>
<text x="46.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="46.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">−২</text>
<text x="68.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="68.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">−১</text>
<text x="112.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="112.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">১</text>
<text x="134.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="134.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">২</text>
<text x="156.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="156.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">৩</text>
<text x="200.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="200.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">৫</text>
<text x="222.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="222.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">৬</text>
<text x="244.0" y="167.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৭</text><text x="244.0" y="167.5" font-size="9" text-anchor="middle" fill="#475569">৭</text>
<text x="85.5" y="203.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−২</text><text x="85.5" y="203.2" font-size="9" text-anchor="end" fill="#475569">−২</text>
<text x="85.5" y="137.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="85.5" y="137.2" font-size="9" text-anchor="end" fill="#475569">১</text>
<text x="85.5" y="115.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="85.5" y="115.2" font-size="9" text-anchor="end" fill="#475569">২</text>
<text x="85.5" y="71.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="85.5" y="71.2" font-size="9" text-anchor="end" fill="#475569">৪</text>
<text x="85.5" y="49.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="85.5" y="49.2" font-size="9" text-anchor="end" fill="#475569">৫</text>
<text x="85.0" y="168.0" font-size="12" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">O</tspan></text><text x="85.0" y="168.0" font-size="12" text-anchor="end" fill="#1e293b"><tspan font-style="italic">O</tspan></text>
<line x1="30.6" y1="56.5" x2="259.4" y2="228.1" stroke="#0f766e" stroke-width="1.7"/>
<line x1="30.6" y1="237.4" x2="237.4" y2="30.6" stroke="#1d4ed8" stroke-width="1.7"/>
<circle cx="46.0" cy="68.0" r="2.6" fill="#0f766e"/>
<circle cx="90.0" cy="101.0" r="2.6" fill="#0f766e"/>
<circle cx="134.0" cy="134.0" r="2.6" fill="#0f766e"/>
<circle cx="178.0" cy="167.0" r="2.6" fill="#0f766e"/>
<circle cx="222.0" cy="200.0" r="2.6" fill="#0f766e"/>
<circle cx="46.0" cy="222.0" r="2.6" fill="#1d4ed8"/>
<circle cx="90.0" cy="178.0" r="2.6" fill="#1d4ed8"/>
<circle cx="134.0" cy="134.0" r="2.6" fill="#1d4ed8"/>
<circle cx="178.0" cy="90.0" r="2.6" fill="#1d4ed8"/>
<circle cx="222.0" cy="46.0" r="2.6" fill="#1d4ed8"/>
<text x="143.0" y="137.8" font-size="11.5" text-anchor="start" font-weight="700" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">A</tspan>(২, ১)</text><text x="143.0" y="137.8" font-size="11.5" text-anchor="start" font-weight="700" fill="#dc2626"><tspan font-style="italic">A</tspan>(২, ১)</text>
<text x="237.6" y="229.0" font-size="11" text-anchor="end" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩<tspan font-style="italic">x</tspan> + ৪<tspan font-style="italic">y</tspan> = ১০</text><text x="237.6" y="229.0" font-size="11" text-anchor="end" font-weight="600" fill="#0f766e">৩<tspan font-style="italic">x</tspan> + ৪<tspan font-style="italic">y</tspan> = ১০</text>
<text x="226.8" y="59.7" font-size="11" text-anchor="start" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> − <tspan font-style="italic">y</tspan> = ১</text><text x="226.8" y="59.7" font-size="11" text-anchor="start" font-weight="600" fill="#1d4ed8"><tspan font-style="italic">x</tspan> − <tspan font-style="italic">y</tspan> = ১</text>
<text x="50.2" y="62.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−২, ৪)</text><text x="50.2" y="62.0" font-size="9.5" text-anchor="start" fill="#0f766e">(−২, ৪)</text>
<text x="94.2" y="95.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, ৫/২)</text><text x="94.2" y="95.0" font-size="9.5" text-anchor="start" fill="#0f766e">(০, ৫/২)</text>
<text x="173.8" y="178.7" font-size="9.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৪, −১/২)</text><text x="173.8" y="178.7" font-size="9.5" text-anchor="end" fill="#0f766e">(৪, −১/২)</text>
<text x="226.2" y="194.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৬, −২)</text><text x="226.2" y="194.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৬, −২)</text>
<text x="50.2" y="233.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(−২, −৩)</text><text x="50.2" y="233.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(−২, −৩)</text>
<text x="94.2" y="189.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, −১)</text><text x="94.2" y="189.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(০, −১)</text>
<text x="182.2" y="101.7" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৪, ৩)</text><text x="182.2" y="101.7" font-size="9.5" text-anchor="start" fill="#1d4ed8">(৪, ৩)</text>
<text x="217.8" y="40.0" font-size="9.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৬, ৫)</text><text x="217.8" y="40.0" font-size="9.5" text-anchor="end" fill="#1d4ed8">(৬, ৫)</text>
<circle cx="134.0" cy="134.0" r="4.4" fill="none" stroke="#dc2626" stroke-width="1.2"/>
<circle cx="134.0" cy="134.0" r="2.4" fill="#dc2626"/>
</svg>

**ধাপ ৪: ছেদবিন্দু পড়া।** রেখা দুটি পরস্পরকে $A$ বিন্দুতে ছেদ করেছে। লেখ থেকে দেখা যায়, $A$ বিন্দুর ভুজ ২ এবং কোটি ১।

**যাচাই:** $৩ \times ২ + ৪ \times ১ = ১০$ এবং $২ - ১ = ১$ — দুটি সমীকরণই সিদ্ধ হয়েছে।

**উত্তর:** নির্ণেয় সমাধান $(x, y) = (২, ১)$
:::
:::

### রেখা দুটি সমান্তরাল হলে কী হবে?

::: rule পাঠ্যবইয়ের মন্তব্য
সরলরেখা দুইটি সমান্তরাল হলে, প্রদত্ত সহসমীকরণের কোনো সমাধান নেই।
:::

কারণটা সহজ। সমান্তরাল রেখা কখনো মেলে না, তাই ছেদবিন্দুই নেই — সমাধান আসবে কোথা থেকে? একটি উদাহরণ দেখো: $x + y = ৩$ এবং $x + y = ৬$। একই দুটি সংখ্যার যোগফল একসাথে ৩ এবং ৬ হতে পারে না। তাই এমন কোনো $(x, y)$ নেই যা দুটিকেই সিদ্ধ করে। লেখচিত্রেও দেখো রেখা দুটি পাশাপাশি চলেছে, ছেদ করেনি।

<svg viewBox="0 0 268 268" width="308" data-caption="চিত্র: সমান্তরাল দুই রেখা কখনো ছেদ করে না, তাই সমাধান নেই">
<rect x="24" y="24" width="220" height="220" fill="#ffffff" stroke="#cbd5e1" stroke-width="0.8"/>
<path d="M24 24V244M46 24V244M90 24V244M112 24V244M134 24V244M156 24V244M200 24V244M222 24V244M244 24V244M24 244H244M24 222H244M24 178H244M24 156H244M24 134H244M24 112H244M24 68H244M24 46H244M24 24H244" fill="none" stroke="#e2e8f0" stroke-width="0.7"/>
<path d="M68 24V244M178 24V244M24 200H244M24 90H244" fill="none" stroke="#cbd5e1" stroke-width="0.7"/>
<line x1="10" y1="200.0" x2="258" y2="200.0" stroke="#1e293b" stroke-width="1.4"/>
<line x1="68.0" y1="10" x2="68.0" y2="258" stroke="#1e293b" stroke-width="1.4"/>
<polygon points="263,200.0 253,196.5 253,203.5" fill="#1e293b"/>
<polygon points="5,200.0 15,196.5 15,203.5" fill="#1e293b"/>
<polygon points="68.0,5 64.5,15 71.5,15" fill="#1e293b"/>
<polygon points="68.0,263 64.5,253 71.5,253" fill="#1e293b"/>
<text x="256" y="193.0" font-size="12" font-style="italic" text-anchor="middle">X</text>
<text x="13" y="193.0" font-size="12" font-style="italic" text-anchor="middle">X′</text>
<text x="77.0" y="16" font-size="12" font-style="italic">Y</text>
<text x="77.0" y="261" font-size="12" font-style="italic">Y′</text>
<text x="46.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="46.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">−১</text>
<text x="90.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="90.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">১</text>
<text x="112.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="112.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">২</text>
<text x="134.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৩</text><text x="134.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">৩</text>
<text x="156.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="156.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">৪</text>
<text x="178.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="178.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">৫</text>
<text x="200.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৬</text><text x="200.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">৬</text>
<text x="222.0" y="211.5" font-size="9" text-anchor="middle" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৭</text><text x="222.0" y="211.5" font-size="9" text-anchor="middle" fill="#475569">৭</text>
<text x="63.5" y="225.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">−১</text><text x="63.5" y="225.2" font-size="9" text-anchor="end" fill="#475569">−১</text>
<text x="63.5" y="181.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">১</text><text x="63.5" y="181.2" font-size="9" text-anchor="end" fill="#475569">১</text>
<text x="63.5" y="159.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">২</text><text x="63.5" y="159.2" font-size="9" text-anchor="end" fill="#475569">২</text>
<text x="63.5" y="115.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৪</text><text x="63.5" y="115.2" font-size="9" text-anchor="end" fill="#475569">৪</text>
<text x="63.5" y="93.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৫</text><text x="63.5" y="93.2" font-size="9" text-anchor="end" fill="#475569">৫</text>
<text x="63.5" y="49.2" font-size="9" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">৭</text><text x="63.5" y="49.2" font-size="9" text-anchor="end" fill="#475569">৭</text>
<text x="63.0" y="212.0" font-size="12" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">O</tspan></text><text x="63.0" y="212.0" font-size="12" text-anchor="end" fill="#1e293b"><tspan font-style="italic">O</tspan></text>
<line x1="30.6" y1="96.6" x2="171.4" y2="237.4" stroke="#0f766e" stroke-width="1.7"/>
<line x1="30.6" y1="30.6" x2="237.4" y2="237.4" stroke="#1d4ed8" stroke-width="1.7"/>
<circle cx="68.0" cy="134.0" r="2.6" fill="#0f766e"/>
<circle cx="134.0" cy="200.0" r="2.6" fill="#0f766e"/>
<circle cx="68.0" cy="68.0" r="2.6" fill="#1d4ed8"/>
<circle cx="200.0" cy="200.0" r="2.6" fill="#1d4ed8"/>
<text x="150.9" y="235.4" font-size="11" text-anchor="end" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৩</text><text x="150.9" y="235.4" font-size="11" text-anchor="end" font-weight="600" fill="#0f766e"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৩</text>
<text x="69.8" y="57.9" font-size="11" text-anchor="start" font-weight="600" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৬</text><text x="69.8" y="57.9" font-size="11" text-anchor="start" font-weight="600" fill="#1d4ed8"><tspan font-style="italic">x</tspan> + <tspan font-style="italic">y</tspan> = ৬</text>
<text x="72.2" y="128.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, ৩)</text><text x="72.2" y="128.0" font-size="9.5" text-anchor="start" fill="#0f766e">(০, ৩)</text>
<text x="138.2" y="194.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৩, ০)</text><text x="138.2" y="194.0" font-size="9.5" text-anchor="start" fill="#0f766e">(৩, ০)</text>
<text x="63.8" y="79.7" font-size="9.5" text-anchor="end" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(০, ৬)</text><text x="63.8" y="79.7" font-size="9.5" text-anchor="end" fill="#1d4ed8">(০, ৬)</text>
<text x="204.2" y="194.0" font-size="9.5" text-anchor="start" fill="#ffffff" stroke="#ffffff" stroke-width="3" stroke-linejoin="round">(৬, ০)</text><text x="204.2" y="194.0" font-size="9.5" text-anchor="start" fill="#1d4ed8">(৬, ০)</text>
</svg>

::: warn লেখচিত্র আঁকার সময় যে ভুলগুলো বেশি হয়
- $(৩, ২)$ আর $(২, ৩)$ গুলিয়ে ফেলা। প্রথম সংখ্যা সবসময় $x$ (ডানে-বামে)।
- ঋণাত্মক মান ভুল দিকে বসানো: ঋণাত্মক $x$ বামে, ঋণাত্মক $y$ নিচে।
- ছক বানাতে চিহ্নের ভুল: $y = ৭ - x$-এ $x = -২$ বসালে $y = ৭ + ২ = ৯,$ $৫$ নয়।
- হাতে আঁকাবাঁকা রেখা টানা। সবসময় স্কেল দিয়ে সোজা রেখা টানো এবং দুই দিকে বাড়িয়ে দাও; একটু বাঁকা হলেই ছেদবিন্দু সরে যাবে।
- স্কেল, অক্ষের নাম ($X,$ $X',$ $Y,$ $Y'$), মূলবিন্দু $O$ এবং বিন্দুর স্থানাঙ্ক লিখতে ভুলে যাওয়া।
- ছেদবিন্দু পড়ার পর যাচাই না করা। মান দুটি সমীকরণে বসিয়ে দেখলেই ভুল ধরা পড়ে।
:::
