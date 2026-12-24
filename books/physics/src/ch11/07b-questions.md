### সংক্ষিপ্ত উত্তর প্রশ্ন

::: q ১
দূর-দূরান্তে বিদ্যুৎ সরবরাহ করার জন্য উচ্চ ভোল্টেজ প্রয়োগ করা হয় কেন?
:::
::: sol
সরবরাহ তারে তাপ হিসেবে শক্তির অপচয় কমানোর জন্য। তারের রোধ $R$ হলে প্রতি সেকেন্ডে $I^2R$ শক্তি তাপ হয়ে নষ্ট হয়; $R$ শূন্য করা সম্ভব নয়, তাই $I$ কমাতে হয়। প্রেরিত ক্ষমতা $P=VI$ বলে একই ক্ষমতা পাঠাতে $V$ দশ গুণ করলে $I$ দশ ভাগের এক ভাগ হয়, আর তাপের অপচয় হয় $\left(\dfrac{1}{10}\right)^2=\dfrac{1}{100}$ ভাগ।

::: fig চিত্র: উচ্চ ভোল্টেজে বিদ্যুৎ পাঠানোর ধাপ
<svg viewBox="0 0 612 146" width="520" class="anim">
<rect x="8" y="40" width="100" height="66" rx="8" class="fillY sB s1"/>
<text x="58" y="68" class="bn s1" text-anchor="middle">বিদ্যুৎকেন্দ্র</text>
<text x="58" y="90" class="bn s1" text-anchor="middle">উৎপাদন</text>
<rect x="132" y="40" width="100" height="66" rx="8" class="fillA sA s2"/>
<text x="182" y="68" class="bn s2" text-anchor="middle">স্টেপ আপ</text>
<text x="182" y="90" class="bn s2" text-anchor="middle">ট্রান্সফর্মার</text>
<text x="182" y="28" class="bn b tB s2" text-anchor="middle"><tspan font-style="italic">V</tspan> বাড়ে</text>
<line x1="110" y1="73" x2="129" y2="73" class="arrow s2"/>
<rect x="256" y="40" width="100" height="66" rx="8" class="fillR sR s3"/>
<text x="306" y="68" class="bn s3" text-anchor="middle">সঞ্চালন</text>
<text x="306" y="90" class="bn s3" text-anchor="middle">লাইন</text>
<text x="306" y="28" class="bn b tB s3" text-anchor="middle"><tspan font-style="italic">I</tspan> কম</text>
<line x1="234" y1="73" x2="253" y2="73" class="arrow s3"/>
<rect x="380" y="40" width="100" height="66" rx="8" class="fillA sA s4"/>
<text x="430" y="68" class="bn s4" text-anchor="middle">সাবস্টেশনে</text>
<text x="430" y="90" class="bn s4" text-anchor="middle">স্টেপ ডাউন</text>
<text x="430" y="28" class="bn b tB s4" text-anchor="middle"><tspan font-style="italic">V</tspan> কমে</text>
<line x1="358" y1="73" x2="377" y2="73" class="arrow s4"/>
<rect x="504" y="40" width="100" height="66" rx="8" class="fillC sC s5"/>
<text x="554" y="68" class="bn s5" text-anchor="middle">গ্রাহকের কাছে</text>
<text x="554" y="90" class="bn s5" text-anchor="middle">বিতরণ</text>
<line x1="482" y1="73" x2="501" y2="73" class="arrow s5"/>
<text x="306" y="132" class="bn tD s3" text-anchor="middle">তাপে লস প্রতি সেকেন্ডে I²R — I কম, তাই লসও কম</text>
</svg>
:::
:::

::: q ২
ও'মের সূত্র ব্যাখ্যা করো।
:::
::: sol
**সূত্র:** তাপমাত্রা স্থির থাকলে পরিবাহীর ভেতর দিয়ে বিদ্যুৎপ্রবাহ তার দুই প্রান্তের বিভব পার্থক্যের সমানুপাতিক:

$$I\propto V \qquad \text{বা,}\qquad I=\frac{V}{R}$$

এখানে $R$ হলো পরিবাহীর রোধ, একক ও'ম ($\Omega$)। বিভব পার্থক্য দ্বিগুণ করলে প্রবাহও দ্বিগুণ হয়, আর বিভব পার্থক্য উল্টে দিলে প্রবাহের দিকও উল্টে যায়। একই বিভব পার্থক্যে রোধ বেশি হলে প্রবাহ কম, রোধ কম হলে প্রবাহ বেশি। যেমন $1500\,\Omega$ রোধে $1.5\,\mathrm{V}$ দিলে $1\,\mathrm{mA}$, $3\,\mathrm{V}$ দিলে $2\,\mathrm{mA}$ প্রবাহ হয়; তাই $I$ বনাম $V$ লেখ মূলবিন্দুগামী সরলরেখা।

::: fig চিত্র: স্থির তাপমাত্রায় $I$ বনাম $V$ লেখ — মূলবিন্দুগামী সরলরেখা (এখানে $R=1500\,\Omega$ ধরা হয়েছে)
<svg viewBox="0 0 410 270" width="370" class="anim">
<line x1="160.0" y1="220" x2="160.0" y2="33.0" class="grid"/>
<line x1="250" y1="220" x2="250" y2="33.0" class="grid"/>
<line x1="340.0" y1="220" x2="340.0" y2="33.0" class="grid"/>
<line x1="70" y1="165" x2="364.0" y2="165" class="grid"/>
<line x1="70" y1="110" x2="364.0" y2="110" class="grid"/>
<line x1="70" y1="55" x2="364.0" y2="55" class="grid"/>
<line x1="70" y1="220" x2="385" y2="220" class="axis arrow"/>
<line x1="70" y1="220" x2="70" y2="20" class="axis arrow"/>
<text x="160.0" y="238" class="num" text-anchor="middle">1.5</text>
<text x="250" y="238" class="num" text-anchor="middle">3</text>
<text x="340.0" y="238" class="num" text-anchor="middle">4.5</text>
<text x="60" y="170" class="num" text-anchor="end">1</text>
<text x="60" y="115" class="num" text-anchor="end">2</text>
<text x="60" y="60" class="num" text-anchor="end">3</text>
<text x="60" y="236" class="num" text-anchor="middle">0</text>
<line x1="70" y1="220" x2="358" y2="44" pathLength="1" class="draw s4 hl thick"/>
<circle cx="160.0" cy="165" r="3" class="dot s1"/>
<circle cx="250.0" cy="110" r="3" class="dot s2"/>
<circle cx="340.0" cy="55" r="3" class="dot s3"/>
<text x="220" y="260" class="bn" text-anchor="middle">বিভব পার্থক্য V (V)</text>
<text x="84" y="24" class="bn" text-anchor="start">বিদ্যুৎপ্রবাহ I (mA)</text>
</svg>
:::
:::

::: q ৩
তাপমাত্রা বাড়লে পরিবাহীর রোধ বাড়ে কেন? ব্যাখ্যা করো।
:::
::: sol
পরিবাহীতে বিদ্যুৎ বহন করে মুক্ত ইলেকট্রন, আর রোধ হলো সেই ইলেকট্রনের চলার পথে বাধা। কঠিন পরিবাহীর অণু-পরমাণু নিজের জায়গায় থেকেই কাঁপে; তাপমাত্রা বাড়লে এই কাঁপন বাড়ে। কাঁপন যত বেশি, তাদের ভেতর দিয়ে যেতে ইলেকট্রন তত বেশি বাধা পায়। তাই পরিবাহীর আপেক্ষিক রোধ ও রোধ দুটোই বেড়ে যায়। এ কারণে কোনো পদার্থের রোধ বলার সময় তাপমাত্রাও উল্লেখ করতে হয়।

::: fig চিত্র: তাপমাত্রা বাড়লে পরমাণুর কাঁপন বাড়ে, তাই ইলেকট্রনের (কমলা পথ) চলায় বাধা বাড়ে (নকশামাত্র)
<svg viewBox="0 0 510 206" width="480">
<rect x="30" y="40" width="200" height="130" rx="8" class="fillA sA"/>
<text x="130" y="26" class="bn b tA" text-anchor="middle">কম তাপমাত্রা</text>
<circle cx="61" cy="62" r="11" class="dash thin"/>
<circle cx="61" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="58;64;58" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="107" cy="62" r="11" class="dash thin"/>
<circle cx="107" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="104;110;104" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="153" cy="62" r="11" class="dash thin"/>
<circle cx="153" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="150;156;150" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="199" cy="62" r="11" class="dash thin"/>
<circle cx="199" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="196;202;196" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="61" cy="105" r="11" class="dash thin"/>
<circle cx="61" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="58;64;58" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="107" cy="105" r="11" class="dash thin"/>
<circle cx="107" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="104;110;104" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="153" cy="105" r="11" class="dash thin"/>
<circle cx="153" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="150;156;150" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="199" cy="105" r="11" class="dash thin"/>
<circle cx="199" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="196;202;196" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="61" cy="148" r="11" class="dash thin"/>
<circle cx="61" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="58;64;58" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="107" cy="148" r="11" class="dash thin"/>
<circle cx="107" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="104;110;104" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="153" cy="148" r="11" class="dash thin"/>
<circle cx="153" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="150;156;150" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="199" cy="148" r="11" class="dash thin"/>
<circle cx="199" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="196;202;196" dur="0.64s" repeatCount="indefinite"/></circle>
<rect x="280" y="40" width="200" height="130" rx="8" class="fillR sR"/>
<text x="380" y="26" class="bn b tB" text-anchor="middle">বেশি তাপমাত্রা</text>
<circle cx="311" cy="62" r="18" class="dash thin"/>
<circle cx="311" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="301;321;301" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="357" cy="62" r="18" class="dash thin"/>
<circle cx="357" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="347;367;347" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="403" cy="62" r="18" class="dash thin"/>
<circle cx="403" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="393;413;393" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="449" cy="62" r="18" class="dash thin"/>
<circle cx="449" cy="62" r="8" class="fillGold"><animate attributeName="cx" values="439;459;439" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="311" cy="105" r="18" class="dash thin"/>
<circle cx="311" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="301;321;301" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="357" cy="105" r="18" class="dash thin"/>
<circle cx="357" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="347;367;347" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="403" cy="105" r="18" class="dash thin"/>
<circle cx="403" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="393;413;393" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="449" cy="105" r="18" class="dash thin"/>
<circle cx="449" cy="105" r="8" class="fillGold"><animate attributeName="cx" values="439;459;439" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="311" cy="148" r="18" class="dash thin"/>
<circle cx="311" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="301;321;301" dur="0.64s" repeatCount="indefinite"/></circle>
<circle cx="357" cy="148" r="18" class="dash thin"/>
<circle cx="357" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="347;367;347" dur="0.5s" repeatCount="indefinite"/></circle>
<circle cx="403" cy="148" r="18" class="dash thin"/>
<circle cx="403" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="393;413;393" dur="0.57s" repeatCount="indefinite"/></circle>
<circle cx="449" cy="148" r="18" class="dash thin"/>
<circle cx="449" cy="148" r="8" class="fillGold"><animate attributeName="cx" values="439;459;439" dur="0.64s" repeatCount="indefinite"/></circle>
<path d="M 14 83 L 244 83" class="hl arrow"/>
<path d="M 264 83 L 326 83 L 340 126 L 370 126 L 386 83 L 418 83 L 432 126 L 494 126" class="hl arrow"/>
<text x="130" y="194" class="bn" text-anchor="middle">কাঁপন কম, পথ সহজ</text>
<text x="380" y="194" class="bn" text-anchor="middle">কাঁপন বেশি, বাধা বেশি</text>
</svg>
:::
:::

::: q ৪
তড়িতের সিস্টেম লস বলতে কি বোঝায়?
:::
::: sol
বিদ্যুৎকেন্দ্র থেকে সাবস্টেশন হয়ে গ্রাহকের কাছে বিদ্যুৎ পৌঁছাতে যে পরিবাহী তার ব্যবহার করা হয়, তার কিছু না কিছু রোধ থাকে। সেই রোধ $R$-এর ভেতর দিয়ে $I$ প্রবাহ গেলে প্রতি সেকেন্ডে $I^2R$ তাপ উৎপন্ন হয় এবং ততটা বিদ্যুৎশক্তি নষ্ট হয়। বিদ্যুৎ পরিবহন ও বিতরণে শক্তির এই ক্ষয়কেই সিস্টেম লস বলে। লস কমাতে বিদ্যুৎকেন্দ্রে স্টেপ আপ ট্রান্সফর্মার দিয়ে ভোল্টেজ বাড়িয়ে বিদ্যুৎ পাঠানো হয়, আর গ্রাহকদের কাছে বিতরণের আগে স্টেপ ডাউন ট্রান্সফর্মার দিয়ে ভোল্টেজ কমানো হয়।
:::
