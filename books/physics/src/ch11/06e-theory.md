### নকশা বদলে নতুন সার্কিট

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ৩২৫)
**উদ্দেশ্য:** বাসাবাড়ির বৈদ্যুতিক সার্কিটের নকশা বিশ্লেষণ করা।

চিত্র ১১.১৭-এর সার্কিটে এই পরিবর্তনগুলো করে নতুন সার্কিট আঁকো: (a) আরো দুইটি নতুন প্লাগ পয়েন্ট, (b) উপযুক্ত সার্কিট ব্রেকারসহ একটি পানির পাম্প, (c) লাইট ও ফ্যানের সাথে দ্বিতীয় একটি লাইট, যা দুইটি সুইচের যেকোনোটি দিয়ে জ্বালানো ও নেভানো যায়।

::: sol
**(a) দুইটি নতুন প্লাগ পয়েন্ট:** নতুন সকেট দুটি আগের রিংয়েই বসবে। প্রতিটির L লাল রিংয়ে, N নীল রিংয়ে, E সবুজ তারে যাবে। সব সকেট সমান্তরালে থাকে, তাই প্রতিটি $220\,\mathrm{V}$ পায়। ব্রেকার $30\,\mathrm{A}$-ই থাকবে, কারণ রিংয়ের তার ওই মান ধরেই বসানো। একসাথে মোট প্রবাহ $30\,\mathrm{A}$ ছাড়ালে ব্রেকার পড়বে।

**(b) পানির পাম্প:** পাম্পের জন্য কনজিউমার ইউনিট থেকে আলাদা লাইন ও আলাদা ব্রেকার দাও। তাহলে পাম্পে ত্রুটি হলে শুধু সেই লাইন বন্ধ হবে, বাকি বাসা চালু থাকবে। ধরো, পাম্পের ক্ষমতা $750\,\mathrm{W}$:

$$I = \frac PV = \frac{750}{220}\,\mathrm{A} = 3.4\,\mathrm{A}$$

মোটর চালু হওয়ার মুহূর্তে কিছুক্ষণ এর চেয়ে বেশি প্রবাহ নেয়। তাই একটু বড়, যেমন $10\,\mathrm{A}$ ব্রেকার বেছে নেওয়া যায়; লাইনের তারও $10\,\mathrm{A}$ বহনের উপযোগী হতে হবে। পাম্প পানির কাছে থাকে, তাই এর ধাতব কাঠামো অবশ্যই ভূমিতে যুক্ত করতে হবে।

**(c) দুই সুইচে এক লাইট:** সাধারণ একমুখী সুইচে হবে না। লাইভ তারে দুইটি **দ্বিমুখী সুইচ** বসিয়ে মাঝে দুটি তার দিয়ে জুড়তে হবে।

::: fig চিত্র: দুইটি দ্বিমুখী সুইচে একটি লাইট
<svg viewBox="0 0 560 240" width="540" class="anim">
<line x1="20" y1="100" x2="110" y2="100" class="s1" style="stroke:#d92d20;stroke-width:2.8"/>
<text x="60" y="88" class="bn tR s1" text-anchor="middle">লাইভ</text>
<line x1="172" y1="66" x2="300" y2="66" class="s3" style="stroke:#d92d20;stroke-width:2.8"/>
<line x1="172" y1="134" x2="300" y2="134" class="s3" style="stroke:#9aa3b0;stroke-width:2.2"/>
<circle cx="172" cy="66" r="4.5" class="fillW s2"/>
<circle cx="172" cy="134" r="4.5" class="fillW s2"/>
<circle cx="300" cy="66" r="4.5" class="fillW s4"/>
<circle cx="300" cy="134" r="4.5" class="fillW s4"/>
<circle cx="110" cy="100" r="4.5" class="fillW s2"/>
<line x1="114" y1="98" x2="168" y2="68" class="s2" style="stroke:#d92d20;stroke-width:4"/>
<circle cx="362" cy="100" r="4.5" class="fillW s4"/>
<line x1="358" y1="98" x2="304" y2="68" class="s4" style="stroke:#d92d20;stroke-width:4"/>
<text x="140" y="166" class="bn b s2" text-anchor="middle">সুইচ ১</text>
<text x="332" y="166" class="bn b s4" text-anchor="middle">সুইচ ২</text>
<text x="236" y="54" class="bn small s3" text-anchor="middle">তার P</text>
<text x="236" y="154" class="bn small s3" text-anchor="middle">তার Q</text>
<line x1="366" y1="100" x2="436" y2="100" class="s5" style="stroke:#d92d20;stroke-width:2.8"/>
<circle cx="452" cy="100" r="17" class="fillGold s5"/>
<line x1="439.981" y1="87.981" x2="464.019" y2="112.019" class="s5"/>
<line x1="439.981" y1="112.019" x2="464.019" y2="87.981" class="s5"/>
<line x1="471.4" y1="108.0" x2="476.9" y2="110.3" class="hl s5"/>
<line x1="460.0" y1="119.4" x2="462.3" y2="124.9" class="hl s5"/>
<line x1="444.0" y1="119.4" x2="441.7" y2="124.9" class="hl s5"/>
<line x1="432.6" y1="108.0" x2="427.1" y2="110.3" class="hl s5"/>
<line x1="432.6" y1="92.0" x2="427.1" y2="89.7" class="hl s5"/>
<line x1="444.0" y1="80.6" x2="441.7" y2="75.1" class="hl s5"/>
<line x1="460.0" y1="80.6" x2="462.3" y2="75.1" class="hl s5"/>
<line x1="471.4" y1="92.0" x2="476.9" y2="89.7" class="hl s5"/>
<text x="452" y="66" class="bn b s5" text-anchor="middle">বাল্ব</text>
<polyline points="469,100 520,100 520,206 20,206" class="s6" style="stroke:#1b6ca8;stroke-width:2.8"/>
<text x="270" y="226" class="bn tA s6" text-anchor="middle">নিউট্রাল</text>
<circle cx="50.9" cy="100.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-0.29s" repeatCount="indefinite" path="M-30.9 0.0 L59.1 0.0 L121.1 -34.0 L249.1 -34.0 L311.1 0.0 L384.1 0.0"/></circle>
<circle cx="112.3" cy="98.7" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-0.86s" repeatCount="indefinite" path="M-92.3 1.3 L-2.3 1.3 L59.7 -32.7 L187.7 -32.7 L249.7 1.3 L322.7 1.3"/></circle>
<circle cx="166.5" cy="69.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-1.43s" repeatCount="indefinite" path="M-146.5 31.0 L-56.5 31.0 L5.5 -3.0 L133.5 -3.0 L195.5 31.0 L268.5 31.0"/></circle>
<circle cx="227.5" cy="66.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-2.00s" repeatCount="indefinite" path="M-207.5 34.0 L-117.5 34.0 L-55.5 0.0 L72.5 0.0 L134.5 34.0 L207.5 34.0"/></circle>
<circle cx="289.3" cy="66.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-2.57s" repeatCount="indefinite" path="M-269.3 34.0 L-179.3 34.0 L-117.3 0.0 L10.7 0.0 L72.7 34.0 L145.7 34.0"/></circle>
<circle cx="344.8" cy="90.5" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-3.14s" repeatCount="indefinite" path="M-324.8 9.5 L-234.8 9.5 L-172.8 -24.5 L-44.8 -24.5 L17.2 9.5 L90.2 9.5"/></circle>
<circle cx="404.1" cy="100.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-3.71s" repeatCount="indefinite" path="M-384.1 0.0 L-294.1 0.0 L-232.1 -34.0 L-104.1 -34.0 L-42.1 0.0 L30.9 0.0"/></circle>
<circle cx="515.9" cy="100.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-0.29s" repeatCount="indefinite" path="M-46.9 0.0 L4.1 0.0 L4.1 106.0 L-495.9 106.0"/></circle>
<circle cx="520.0" cy="189.8" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-0.86s" repeatCount="indefinite" path="M-51.0 -89.8 L0.0 -89.8 L0.0 16.2 L-500.0 16.2"/></circle>
<circle cx="442.4" cy="206.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-1.43s" repeatCount="indefinite" path="M26.6 -106.0 L77.6 -106.0 L77.6 0.0 L-422.4 0.0"/></circle>
<circle cx="348.5" cy="206.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-2.00s" repeatCount="indefinite" path="M120.5 -106.0 L171.5 -106.0 L171.5 0.0 L-328.5 0.0"/></circle>
<circle cx="254.6" cy="206.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-2.57s" repeatCount="indefinite" path="M214.4 -106.0 L265.4 -106.0 L265.4 0.0 L-234.6 0.0"/></circle>
<circle cx="160.8" cy="206.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-3.14s" repeatCount="indefinite" path="M308.2 -106.0 L359.2 -106.0 L359.2 0.0 L-140.8 0.0"/></circle>
<circle cx="66.9" cy="206.0" r="3.4" class="s7" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion dur="4s" begin="-3.71s" repeatCount="indefinite" path="M402.1 -106.0 L453.1 -106.0 L453.1 0.0 L-46.9 0.0"/></circle>
</svg>
:::

::: fig চিত্র: চার অবস্থা; দুই সুইচ একই তারে থাকলে বাতি জ্বলে
<svg viewBox="0 0 560 250" width="450" class="anim">
<rect x="4" y="4" width="272" height="115" rx="9" class="fillY sB s1"/>
<line x1="14" y1="48" x2="48" y2="48" class="s1" style="stroke:#d92d20;stroke-width:2.4"/>
<line x1="48" y1="48" x2="84" y2="28" class="s1" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="84" y1="28" x2="154" y2="28" class="s1" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="84" cy="28" r="3.5" class="fillW s1"/>
<circle cx="154" cy="28" r="3.5" class="fillW s1"/>
<line x1="84" y1="68" x2="154" y2="68" class="s1" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="84" cy="68" r="3.5" class="fillW s1"/>
<circle cx="154" cy="68" r="3.5" class="fillW s1"/>
<line x1="190" y1="48" x2="154" y2="28" class="s1" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="190" y1="48" x2="224" y2="48" class="s1" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="238" cy="48" r="13" class="fillGold s1"/>
<line x1="228.809" y1="38.809" x2="247.191" y2="57.191" class="s1"/>
<line x1="228.809" y1="57.191" x2="247.191" y2="38.809" class="s1"/>
<line x1="253.7" y1="54.5" x2="259.2" y2="56.8" class="hl s1"/>
<line x1="244.5" y1="63.7" x2="246.8" y2="69.2" class="hl s1"/>
<line x1="231.5" y1="63.7" x2="229.2" y2="69.2" class="hl s1"/>
<line x1="222.3" y1="54.5" x2="216.8" y2="56.8" class="hl s1"/>
<line x1="222.3" y1="41.5" x2="216.8" y2="39.2" class="hl s1"/>
<line x1="231.5" y1="32.3" x2="229.2" y2="26.8" class="hl s1"/>
<line x1="244.5" y1="32.3" x2="246.8" y2="26.8" class="hl s1"/>
<line x1="253.7" y1="41.5" x2="259.2" y2="39.2" class="hl s1"/>
<text x="140" y="106" class="bn b tB s1" text-anchor="middle" style="font-size:13px">সুইচ ১: P, সুইচ ২: P → জ্বলে</text>
<rect x="284" y="4" width="272" height="115" rx="9" class="fillGray sG s2"/>
<line x1="294" y1="48" x2="328" y2="48" class="s2" style="stroke:#d92d20;stroke-width:2.4"/>
<line x1="328" y1="48" x2="364" y2="68" class="s2" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="364" y1="28" x2="434" y2="28" class="s2" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="364" cy="28" r="3.5" class="fillW s2"/>
<circle cx="434" cy="28" r="3.5" class="fillW s2"/>
<line x1="364" y1="68" x2="434" y2="68" class="s2" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="364" cy="68" r="3.5" class="fillW s2"/>
<circle cx="434" cy="68" r="3.5" class="fillW s2"/>
<line x1="470" y1="48" x2="434" y2="28" class="s2" style="stroke:#8a94a3;stroke-width:3.4"/>
<line x1="470" y1="48" x2="504" y2="48" class="s2" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="518" cy="48" r="13" class="fillW s2"/>
<line x1="508.809" y1="38.809" x2="527.191" y2="57.191" class="s2"/>
<line x1="508.809" y1="57.191" x2="527.191" y2="38.809" class="s2"/>
<text x="420" y="106" class="bn b s2" text-anchor="middle" style="font-size:13px">সুইচ ১: Q, সুইচ ২: P → নেভা</text>
<rect x="4" y="127" width="272" height="115" rx="9" class="fillY sB s3"/>
<line x1="14" y1="171" x2="48" y2="171" class="s3" style="stroke:#d92d20;stroke-width:2.4"/>
<line x1="48" y1="171" x2="84" y2="191" class="s3" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="84" y1="151" x2="154" y2="151" class="s3" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="84" cy="151" r="3.5" class="fillW s3"/>
<circle cx="154" cy="151" r="3.5" class="fillW s3"/>
<line x1="84" y1="191" x2="154" y2="191" class="s3" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="84" cy="191" r="3.5" class="fillW s3"/>
<circle cx="154" cy="191" r="3.5" class="fillW s3"/>
<line x1="190" y1="171" x2="154" y2="191" class="s3" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="190" y1="171" x2="224" y2="171" class="s3" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="238" cy="171" r="13" class="fillGold s3"/>
<line x1="228.809" y1="161.809" x2="247.191" y2="180.191" class="s3"/>
<line x1="228.809" y1="180.191" x2="247.191" y2="161.809" class="s3"/>
<line x1="253.7" y1="177.5" x2="259.2" y2="179.8" class="hl s3"/>
<line x1="244.5" y1="186.7" x2="246.8" y2="192.2" class="hl s3"/>
<line x1="231.5" y1="186.7" x2="229.2" y2="192.2" class="hl s3"/>
<line x1="222.3" y1="177.5" x2="216.8" y2="179.8" class="hl s3"/>
<line x1="222.3" y1="164.5" x2="216.8" y2="162.2" class="hl s3"/>
<line x1="231.5" y1="155.3" x2="229.2" y2="149.8" class="hl s3"/>
<line x1="244.5" y1="155.3" x2="246.8" y2="149.8" class="hl s3"/>
<line x1="253.7" y1="164.5" x2="259.2" y2="162.2" class="hl s3"/>
<text x="140" y="229" class="bn b tB s3" text-anchor="middle" style="font-size:13px">সুইচ ১: Q, সুইচ ২: Q → জ্বলে</text>
<rect x="284" y="127" width="272" height="115" rx="9" class="fillGray sG s4"/>
<line x1="294" y1="171" x2="328" y2="171" class="s4" style="stroke:#d92d20;stroke-width:2.4"/>
<line x1="328" y1="171" x2="364" y2="151" class="s4" style="stroke:#d92d20;stroke-width:3.6"/>
<line x1="364" y1="151" x2="434" y2="151" class="s4" style="stroke:#d92d20;stroke-width:2.4"/>
<circle cx="364" cy="151" r="3.5" class="fillW s4"/>
<circle cx="434" cy="151" r="3.5" class="fillW s4"/>
<line x1="364" y1="191" x2="434" y2="191" class="s4" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="364" cy="191" r="3.5" class="fillW s4"/>
<circle cx="434" cy="191" r="3.5" class="fillW s4"/>
<line x1="470" y1="171" x2="434" y2="191" class="s4" style="stroke:#8a94a3;stroke-width:3.4"/>
<line x1="470" y1="171" x2="504" y2="171" class="s4" style="stroke:#8a94a3;stroke-width:2"/>
<circle cx="518" cy="171" r="13" class="fillW s4"/>
<line x1="508.809" y1="161.809" x2="527.191" y2="180.191" class="s4"/>
<line x1="508.809" y1="180.191" x2="527.191" y2="161.809" class="s4"/>
<text x="420" y="229" class="bn b s4" text-anchor="middle" style="font-size:13px">সুইচ ১: P, সুইচ ২: Q → নেভা</text>
</svg>
:::

| সুইচ ১ | সুইচ ২ | পথ | বাতি |
|:---:|:---:|:---:|:---:|
| P | P | পূর্ণ | জ্বলে |
| Q | P | কাটা | নেভা |
| Q | Q | পূর্ণ | জ্বলে |
| P | Q | কাটা | নেভা |

যেকোনো একটি সুইচ বদলালেই "একই তার" আর "ভিন্ন তার" অদলবদল হয়। তাই যেকোনো সুইচ দিয়েই বাতি জ্বালানো বা নেভানো যায়। সিঁড়ির নিচে ও ওপরে এভাবেই দুই সুইচ বসানো হয়।

::: fig চিত্র: তিন পরিবর্তনসহ নতুন সার্কিট; হলুদ অংশগুলো নতুন; পাম্পের কাঠামোও সবুজ তারে ভূমিতে যুক্ত
<svg viewBox="0 0 890 600" width="570" class="anim">
<line x1="12" y1="20" x2="56" y2="20" class="" style="stroke:#2f7fc4;stroke-width:2.3"/>
<text x="64" y="25" class="bn" text-anchor="start" style="font-size:15px">নিউট্রাল</text>
<line x1="12" y1="42" x2="56" y2="42" class="" style="stroke:#d92d20;stroke-width:2.3"/>
<text x="64" y="47" class="bn" text-anchor="start" style="font-size:15px">লাইভ</text>
<line x1="12" y1="64" x2="56" y2="64" class="" style="stroke:#2f9e44;stroke-width:2.3"/>
<text x="64" y="69" class="bn" text-anchor="start" style="font-size:15px">গ্রাউন্ড</text>
<rect x="262" y="40" width="563" height="130" rx="8" class="fillGray s2" style="fill-opacity:.5"/>
<text x="543.5" y="30" class="bn b s2" text-anchor="middle" style="font-size:16px">কনজিউমার ইউনিট</text>
<polyline points="12,190 168,190 168,150" class="s1" style="stroke:#2f7fc4;stroke-width:2.3"/>
<polyline points="12,206 184,206 184,150" class="s1" style="stroke:#d92d20;stroke-width:2.3"/>
<text x="12" y="230" class="bn s1" text-anchor="start" style="font-size:15px">সাপ্লাই ক্যাবল</text>
<rect x="152" y="96" width="88" height="54" rx="6" class="fillD sD s1"/>
<rect x="170" y="112" width="16" height="20" rx="0" class="fillW sD s1"/>
<rect x="188" y="112" width="16" height="20" rx="0" class="fillW sD s1"/>
<rect x="206" y="112" width="16" height="20" rx="0" class="fillW sD s1"/>
<text x="178" y="127" class="num s1" text-anchor="middle" style="font-size:13px">0</text>
<text x="196" y="127" class="num s1" text-anchor="middle" style="font-size:13px">4</text>
<text x="214" y="127" class="num s1" text-anchor="middle" style="font-size:13px">7</text>
<text x="196" y="86" class="bn b s1" text-anchor="middle" style="font-size:15px">মিটার</text>
<polyline points="224,150 224,190 335,190 335,150" class="s2" style="stroke:#2f7fc4;stroke-width:2.3"/>
<polyline points="206,150 206,206 362,206 362,150" class="s2" style="stroke:#d92d20;stroke-width:2.3"/>
<circle cx="335" cy="150" r="3.6" class="s2" style="fill:#2f7fc4;stroke:none"/>
<circle cx="335" cy="104" r="3.6" class="s2" style="fill:#2f7fc4;stroke:none"/>
<line x1="335" y1="150" x2="335" y2="104" class="s2" style="stroke:#2f7fc4;stroke-width:4"/>
<circle cx="362" cy="150" r="3.6" class="s2" style="fill:#d92d20;stroke:none"/>
<circle cx="362" cy="104" r="3.6" class="s2" style="fill:#d92d20;stroke:none"/>
<line x1="362" y1="150" x2="362" y2="104" class="s2" style="stroke:#d92d20;stroke-width:4"/>
<line x1="335" y1="128" x2="362" y2="128" class="thick s2" style="stroke-width:4"/>
<text x="297" y="122" class="bn s2" text-anchor="middle" style="font-size:15px">মেইন</text>
<text x="297" y="142" class="bn s2" text-anchor="middle" style="font-size:15px">সুইচ</text>
<polyline points="335,104 335,58 790,58" class="s3" style="stroke:#2f7fc4;stroke-width:2.3"/>
<polyline points="362,104 362,80 765,80" class="s3" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="430" y1="80" x2="430" y2="170" class="s3" style="stroke:#d92d20;stroke-width:2.3"/>
<rect x="422" y="98" width="16" height="38" rx="2" class="fillW s3"/>
<line x1="430" y1="98" x2="430" y2="136" class="s3" style="stroke-width:1.2"/>
<text x="444" y="122" class="num b s3" text-anchor="start" style="font-size:15px">5 A</text>
<circle cx="430" cy="80" r="3.6" class="s3" style="fill:#d92d20;stroke:none"/>
<line x1="560" y1="80" x2="560" y2="170" class="s3" style="stroke:#d92d20;stroke-width:2.3"/>
<rect x="552" y="98" width="16" height="38" rx="2" class="fillW s3"/>
<line x1="560" y1="98" x2="560" y2="136" class="s3" style="stroke-width:1.2"/>
<text x="574" y="122" class="num b s3" text-anchor="start" style="font-size:15px">30 A</text>
<circle cx="560" cy="80" r="3.6" class="s3" style="fill:#d92d20;stroke:none"/>
<line x1="680" y1="80" x2="680" y2="170" class="s3" style="stroke:#d92d20;stroke-width:2.3"/>
<rect x="672" y="98" width="16" height="38" rx="2" class="fillW s3"/>
<line x1="680" y1="98" x2="680" y2="136" class="s3" style="stroke-width:1.2"/>
<text x="666" y="122" class="num b s3" text-anchor="end" style="font-size:15px">15 A</text>
<circle cx="680" cy="80" r="3.6" class="s3" style="fill:#d92d20;stroke:none"/>
<line x1="765" y1="80" x2="765" y2="170" class="s9" style="stroke:#d92d20;stroke-width:2.3"/>
<rect x="757" y="98" width="16" height="38" rx="2" class="fillY s9"/>
<line x1="765" y1="98" x2="765" y2="136" class="s9" style="stroke-width:1.2"/>
<text x="751" y="122" class="num b s9" text-anchor="end" style="font-size:15px">10 A</text>
<polyline points="400,58 400,262 36,262 36,410" class="s4" style="stroke:#2f7fc4;stroke-width:2.3"/>
<circle cx="400" cy="58" r="3.6" class="s4" style="fill:#2f7fc4;stroke:none"/>
<circle cx="36" cy="330" r="3.6" class="s4" style="fill:#2f7fc4;stroke:none"/>
<polyline points="430,170 430,410" class="s4" style="stroke:#d92d20;stroke-width:2.3"/>
<circle cx="430" cy="330" r="3.6" class="s4" style="fill:#d92d20;stroke:none"/>
<line x1="36" y1="330" x2="110" y2="330" class="s4" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="110" y1="330" x2="330" y2="330" class="s4" style="stroke:#3a4352;stroke-width:2.3"/>
<line x1="330" y1="330" x2="360" y2="312" class="thick s4"/>
<circle cx="330" cy="330" r="4" class="fillW s4"/>
<circle cx="365" cy="330" r="4" class="fillW s4"/>
<line x1="369" y1="330" x2="430" y2="330" class="s4" style="stroke:#d92d20;stroke-width:2.3"/>
<text x="235" y="320" class="bn s4" text-anchor="middle" style="font-size:15px">লাইট সার্কিট</text>
<text x="400" y="322" class="num tR s4" text-anchor="middle">L</text>
<line x1="36" y1="410" x2="110" y2="410" class="s4" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="110" y1="410" x2="330" y2="410" class="s4" style="stroke:#3a4352;stroke-width:2.3"/>
<line x1="330" y1="410" x2="360" y2="392" class="thick s4"/>
<circle cx="330" cy="410" r="4" class="fillW s4"/>
<circle cx="365" cy="410" r="4" class="fillW s4"/>
<line x1="369" y1="410" x2="430" y2="410" class="s4" style="stroke:#d92d20;stroke-width:2.3"/>
<text x="235" y="400" class="bn s4" text-anchor="middle" style="font-size:15px">ফ্যান সার্কিট</text>
<text x="400" y="402" class="num tR s4" text-anchor="middle">L</text>
<text x="218" y="254" class="num tA s4" text-anchor="middle">N</text>
<text x="348" y="302" class="bn s4" text-anchor="middle" style="font-size:13px">সুইচ</text>
<circle cx="110" cy="330" r="15" class="fillW s4"/>
<line x1="99.395" y1="319.395" x2="120.605" y2="340.605" class="s4"/>
<line x1="99.395" y1="340.605" x2="120.605" y2="319.395" class="s4"/>
<line x1="110" y1="410" x2="110" y2="436" class="thick s4"/>
<path d="M98 410 h24 l-5 10 h-14 z" class="fillGray s4"/>
<path d="M104 440 L50 432 L46 442 L102 447 Z" class="fillBlue sA s4"/>
<path d="M116 440 L170 432 L174 442 L118 447 Z" class="fillBlue sA s4"/>
<path d="M106 446 L98 466 L114 466 L114 446 Z" class="fillBlue sA s4"/>
<ellipse cx="110" cy="441" rx="13" ry="8" class="fillGray s4"/>
<line x1="680" y1="170" x2="680" y2="200" class="s5" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="705" y1="58" x2="705" y2="200" class="s5" style="stroke:#2f7fc4;stroke-width:2.3"/>
<circle cx="705" cy="58" r="3.6" class="s5" style="fill:#2f7fc4;stroke:none"/>
<rect x="652" y="200" width="82" height="32" rx="8" class="fillB sB s5"/>
<text x="693" y="222" class="bn b s5" text-anchor="middle" style="font-size:15px">চুলা</text>
<line x1="765" y1="170" x2="765" y2="200" class="s9" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="790" y1="58" x2="790" y2="200" class="s9" style="stroke:#2f7fc4;stroke-width:2.3"/>
<rect x="742" y="200" width="84" height="32" rx="8" class="fillY sB s9" style="stroke-width:2.6"/>
<line x1="826" y1="216" x2="850" y2="216" class="s9" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="850" cy="216" r="3.6" class="s9" style="fill:#2f9e44;stroke:none"/>
<text x="784" y="222" class="bn b tB s9" text-anchor="middle" style="font-size:14px">পাম্প (b)</text>
<line x1="530" y1="58" x2="530" y2="320" class="s6" style="stroke:#2f7fc4;stroke-width:2.3"/>
<circle cx="530" cy="58" r="3.6" class="s6" style="fill:#2f7fc4;stroke:none"/>
<circle cx="530" cy="320" r="3.6" class="s6" style="fill:#2f7fc4;stroke:none"/>
<line x1="560" y1="170" x2="560" y2="345" class="s6" style="stroke:#d92d20;stroke-width:2.3"/>
<circle cx="560" cy="345" r="3.6" class="s6" style="fill:#d92d20;stroke:none"/>
<rect x="500" y="320" width="285" height="180" rx="0" class="s6" style="stroke:#2f7fc4;stroke-width:2.3"/>
<rect x="525" y="345" width="235" height="130" rx="0" class="s6" style="stroke:#d92d20;stroke-width:2.3"/>
<text x="642.5" y="404" class="bn b s6" text-anchor="middle" style="font-size:15px">সকেটের রিং</text>
<text x="642.5" y="426" class="bn s6" text-anchor="middle" style="font-size:13px">(দুই পথ)</text>
<rect x="470" y="256" width="380" height="322" rx="0" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<line x1="825" y1="120" x2="864" y2="120" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<line x1="850" y1="120" x2="850" y2="256" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="850" cy="120" r="3.6" class="s7" style="fill:#2f9e44;stroke:none"/>
<circle cx="850" cy="256" r="3.6" class="s7" style="fill:#2f9e44;stroke:none"/>
<line x1="864" y1="107" x2="864" y2="133" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<line x1="870" y1="112" x2="870" y2="128" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<line x1="876" y1="117" x2="876" y2="123" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<text x="870" y="152" class="bn tC s7" text-anchor="middle" style="font-size:15px">আর্থ</text>
<line x1="614" y1="299" x2="614" y2="320" class="s6" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="636" y1="299" x2="636" y2="345" class="s6" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="625" y1="282" x2="625" y2="256" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="614" cy="320" r="3.6" class="s6" style="fill:#2f7fc4;stroke:none"/>
<circle cx="636" cy="345" r="3.6" class="s6" style="fill:#d92d20;stroke:none"/>
<circle cx="625" cy="256" r="3.6" class="s7" style="fill:#2f9e44;stroke:none"/>
<rect x="603" y="272" width="44" height="38" rx="5" class="fillW s6"/>
<circle cx="614" cy="299" r="4.6" class="fillW s6"/>
<circle cx="636" cy="299" r="4.6" class="fillW s6"/>
<circle cx="625" cy="282" r="4.6" class="fillW s6"/>
<text x="599" y="296" class="num tA s6" text-anchor="end" style="font-size:14px">N</text>
<text x="651" y="296" class="num tR s6" text-anchor="start" style="font-size:14px">L</text>
<text x="631" y="270" class="num tC s7" text-anchor="start" style="font-size:14px">E</text>
<line x1="810" y1="399" x2="785" y2="399" class="s6" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="810" y1="421" x2="760" y2="421" class="s6" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="828" y1="410" x2="850" y2="410" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="785" cy="399" r="3.6" class="s6" style="fill:#2f7fc4;stroke:none"/>
<circle cx="760" cy="421" r="3.6" class="s6" style="fill:#d92d20;stroke:none"/>
<circle cx="850" cy="410" r="3.6" class="s7" style="fill:#2f9e44;stroke:none"/>
<rect x="800" y="388" width="38" height="44" rx="5" class="fillW s6"/>
<circle cx="810" cy="399" r="4.6" class="fillW s6"/>
<circle cx="810" cy="421" r="4.6" class="fillW s6"/>
<circle cx="828" cy="410" r="4.6" class="fillW s6"/>
<text x="810" y="383" class="num tA s6" text-anchor="middle" style="font-size:14px">N</text>
<text x="810" y="447" class="num tR s6" text-anchor="middle" style="font-size:14px">L</text>
<text x="831" y="383" class="num tC s7" text-anchor="middle" style="font-size:14px">E</text>
<line x1="589" y1="526" x2="589" y2="500" class="s6" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="611" y1="526" x2="611" y2="475" class="s6" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="600" y1="543" x2="600" y2="578" class="s7" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="589" cy="500" r="3.6" class="s6" style="fill:#2f7fc4;stroke:none"/>
<circle cx="611" cy="475" r="3.6" class="s6" style="fill:#d92d20;stroke:none"/>
<circle cx="600" cy="578" r="3.6" class="s7" style="fill:#2f9e44;stroke:none"/>
<rect x="578" y="515" width="44" height="38" rx="5" class="fillW s6"/>
<circle cx="589" cy="526" r="4.6" class="fillW s6"/>
<circle cx="611" cy="526" r="4.6" class="fillW s6"/>
<circle cx="600" cy="543" r="4.6" class="fillW s6"/>
<text x="574" y="532" class="num tA s6" text-anchor="end" style="font-size:14px">N</text>
<text x="626" y="532" class="num tR s6" text-anchor="start" style="font-size:14px">L</text>
<text x="606" y="570" class="num tC s7" text-anchor="start" style="font-size:14px">E</text>
<line x1="724" y1="299" x2="724" y2="320" class="s8" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="746" y1="299" x2="746" y2="345" class="s8" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="735" y1="282" x2="735" y2="256" class="s8" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="724" cy="320" r="3.6" class="s8" style="fill:#2f7fc4;stroke:none"/>
<circle cx="746" cy="345" r="3.6" class="s8" style="fill:#d92d20;stroke:none"/>
<circle cx="735" cy="256" r="3.6" class="s8" style="fill:#2f9e44;stroke:none"/>
<rect x="713" y="272" width="44" height="38" rx="5" class="fillY sB s8"/>
<circle cx="724" cy="299" r="4.6" class="fillW s8"/>
<circle cx="746" cy="299" r="4.6" class="fillW s8"/>
<circle cx="735" cy="282" r="4.6" class="fillW s8"/>
<text x="709" y="296" class="num tA s8" text-anchor="end" style="font-size:14px">N</text>
<text x="761" y="296" class="num tR s8" text-anchor="start" style="font-size:14px">L</text>
<text x="741" y="270" class="num tC s8" text-anchor="start" style="font-size:14px">E</text>
<line x1="689" y1="526" x2="689" y2="500" class="s8" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="711" y1="526" x2="711" y2="475" class="s8" style="stroke:#d92d20;stroke-width:2.3"/>
<line x1="700" y1="543" x2="700" y2="578" class="s8" style="stroke:#2f9e44;stroke-width:2.3"/>
<circle cx="689" cy="500" r="3.6" class="s8" style="fill:#2f7fc4;stroke:none"/>
<circle cx="711" cy="475" r="3.6" class="s8" style="fill:#d92d20;stroke:none"/>
<circle cx="700" cy="578" r="3.6" class="s8" style="fill:#2f9e44;stroke:none"/>
<rect x="678" y="515" width="44" height="38" rx="5" class="fillY sB s8"/>
<circle cx="689" cy="526" r="4.6" class="fillW s8"/>
<circle cx="711" cy="526" r="4.6" class="fillW s8"/>
<circle cx="700" cy="543" r="4.6" class="fillW s8"/>
<text x="674" y="532" class="num tA s8" text-anchor="end" style="font-size:14px">N</text>
<text x="726" y="532" class="num tR s8" text-anchor="start" style="font-size:14px">L</text>
<text x="706" y="570" class="num tC s8" text-anchor="start" style="font-size:14px">E</text>
<text x="806" y="300" class="bn b tB s8" text-anchor="middle" style="font-size:13px">(a) নতুন</text>
<text x="766" y="538" class="bn b tB s8" text-anchor="middle" style="font-size:13px">(a) নতুন</text>
<line x1="36" y1="410" x2="36" y2="520" class="s10" style="stroke:#2f7fc4;stroke-width:2.3"/>
<circle cx="36" cy="410" r="3.6" class="s10" style="fill:#2f7fc4;stroke:none"/>
<line x1="36" y1="520" x2="96" y2="520" class="s10" style="stroke:#2f7fc4;stroke-width:2.3"/>
<line x1="110" y1="520" x2="190" y2="520" class="s10" style="stroke:#3a4352;stroke-width:2.3"/>
<circle cx="110" cy="520" r="15" class="fillW s10"/>
<line x1="99.395" y1="509.395" x2="120.605" y2="530.605" class="s10"/>
<line x1="99.395" y1="530.605" x2="120.605" y2="509.395" class="s10"/>
<circle cx="194" cy="520" r="4" class="fillW s10"/>
<line x1="198" y1="518" x2="226" y2="504" class="thick s10"/>
<circle cx="230" cy="502" r="4" class="fillW s10"/>
<circle cx="330" cy="502" r="4" class="fillW s10"/>
<line x1="234" y1="502" x2="326" y2="502" class="s10" style="stroke:#3a4352;stroke-width:2.3"/>
<circle cx="230" cy="538" r="4" class="fillW s10"/>
<circle cx="330" cy="538" r="4" class="fillW s10"/>
<line x1="234" y1="538" x2="326" y2="538" class="s10" style="stroke:#3a4352;stroke-width:2.3"/>
<circle cx="366" cy="520" r="4" class="fillW s10"/>
<line x1="362" y1="522" x2="334" y2="536" class="thick s10"/>
<polyline points="370,520 430,520 430,410" class="s10" style="stroke:#d92d20;stroke-width:2.3"/>
<circle cx="430" cy="410" r="3.6" class="s10" style="fill:#d92d20;stroke:none"/>
<text x="280" y="525" class="bn b tB s10" text-anchor="middle" style="font-size:13px">(c) দ্বিতীয় লাইট</text>
<text x="200" y="562" class="bn s10" text-anchor="middle" style="font-size:13px">দ্বিমুখী সুইচ ২</text>
<text x="366" y="562" class="bn s10" text-anchor="middle" style="font-size:13px">দ্বিমুখী সুইচ ১</text>
</svg>
:::
:::
:::
