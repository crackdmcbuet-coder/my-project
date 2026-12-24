### ত্রিভুজের দুই বাহুর দৈর্ঘ্যের যোগফল (পাঠ্যবই ৯.৬)

::: concept সোজা পথ সবচেয়ে ছোট
বাড়ি থেকে স্কুলে সোজা গেলে পথ কম। দোকান ঘুরে গেলে পথ বেশি। বাড়ি $B$, স্কুল $C$ আর দোকান $A$ হলে ঘুরপথ $BA+AC$, সোজা পথ $BC$। তাই $AB+AC>BC$। ত্রিভুজের যেকোনো দুই বাহু মিলে একটি ঘুরপথ, আর তৃতীয় বাহুটি সোজা পথ।
:::

::: fig চিত্র: ঘুরপথ $BA+AC$ সোজা পথ $BC$-এর চেয়ে লম্বা
<svg viewBox="0 0 380 175" width="340" class="anim">
<line x1="50" y1="130" x2="330" y2="130" pathLength="1" class="draw hl thick s1"/>
<line x1="50" y1="130" x2="190" y2="40" pathLength="1" class="draw aux thick s2"/>
<line x1="190" y1="40" x2="330" y2="130" pathLength="1" class="draw aux thick s2"/>
<text x="50" y="154.5" class="bn" text-anchor="middle">বাড়ি (B)</text>
<text x="330" y="154.5" class="bn" text-anchor="middle">স্কুল (C)</text>
<text x="190" y="26.5" class="bn" text-anchor="middle">দোকান (A)</text>
<text x="190" y="150.5" class="bn small tB s1" text-anchor="middle">সোজা পথ</text>
<text x="105.9" y="67.6" class="bn small tA s2" text-anchor="middle">ঘুরপথ</text>
<circle cx="50" cy="130" r="5" class="fillB sB"><animateMotion path="M0 0 L280 0" dur="5s" repeatCount="indefinite"/></circle>
<circle cx="50" cy="130" r="5" class="fillA sA"><animateMotion path="M0 0 L140 -90 L280 0" dur="6s" repeatCount="indefinite"/></circle>
</svg>
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ১৩৩)
বিভিন্ন মাপের $15$টি কাঠি জোগাড় করো। যেকোনো তিনটি নিয়ে ত্রিভুজ বানানোর চেষ্টা করো। প্রতিবারই কি পারা যায়? কখন পারা যায় না, ব্যাখ্যা করো।

::: sol
না, প্রতিবার পারা যায় না। $2$ সেমি ও $3$ সেমি কাঠি দুটি একই রেখে শুধু লম্বা কাঠিটি বদলে দেখি।

::: fig চিত্র: $2$ ও $3$ সেমি কাঠির সঙ্গে $6$, $5$ ও $4$ সেমি কাঠি
<svg viewBox="0 0 560 165" width="500" class="anim">
<line x1="20" y1="95" x2="188" y2="95" class="thick"/>
<text x="104" y="115.5" class="num" text-anchor="middle">6</text>
<line x1="20" y1="95" x2="71.9" y2="74" pathLength="1" class="draw aux thick s1"/>
<line x1="188" y1="95" x2="110.1" y2="63.5" pathLength="1" class="draw hl thick s1"/>
<text x="41.5" y="77.9" class="num tA s1" text-anchor="middle">2</text>
<text x="153.6" y="72.6" class="num tB s1" text-anchor="middle">3</text>
<line x1="232" y1="95" x2="372" y2="95" class="thick"/>
<text x="302" y="115.5" class="num" text-anchor="middle">5</text>
<line x1="232" y1="88" x2="288" y2="88" pathLength="1" class="draw aux thick s2"/>
<line x1="372" y1="88" x2="288" y2="88" pathLength="1" class="draw hl thick s2"/>
<text x="260" y="80.5" class="num tA s2" text-anchor="middle">2</text>
<text x="330" y="80.5" class="num tB s2" text-anchor="middle">3</text>
<line x1="420" y1="95" x2="532" y2="95" class="thick"/>
<text x="476" y="115.5" class="num" text-anchor="middle">4</text>
<line x1="420" y1="95" x2="458.5" y2="54.3" pathLength="1" class="draw aux thick s3"/>
<line x1="532" y1="95" x2="458.5" y2="54.3" pathLength="1" class="draw hl thick s3"/>
<text x="430.5" y="70.9" class="num tA s3" text-anchor="middle">2</text>
<text x="501.1" y="68.7" class="num tB s3" text-anchor="middle">3</text>
<text x="104" y="144.5" class="bn small s1" text-anchor="middle">মাঝে ফাঁক থাকে</text>
<text x="302" y="144.5" class="bn small s2" text-anchor="middle">সোজা শুয়ে পড়ে</text>
<text x="476" y="144.5" class="bn small s3" text-anchor="middle">ত্রিভুজ হয়</text>
<text x="104" y="160.5" class="num small s1" text-anchor="middle">2 + 3 &lt; 6</text>
<text x="302" y="160.5" class="num small s2" text-anchor="middle">2 + 3 = 5</text>
<text x="476" y="160.5" class="num small s3" text-anchor="middle">2 + 3 &gt; 4</text>
</svg>
:::

| তিনটি কাঠি (সেমি) | ছোট দুটির যোগফল | লম্বাটির সঙ্গে তুলনা | ত্রিভুজ হয়? |
|---|---|---|---|
| $2,\ 3,\ 6$ | $5$ | $5<6$ | না, আগা দুটি মেলে না |
| $2,\ 3,\ 5$ | $5$ | $5=5$ | না, সব কাঠি এক রেখায় শুয়ে পড়ে |
| $2,\ 3,\ 4$ | $5$ | $5>4$ | হ্যাঁ |

**উত্তর:** ছোট দুটি কাঠির দৈর্ঘ্যের যোগফল লম্বা কাঠিটির চেয়ে ছোট বা তার সমান হলে ত্রিভুজ তৈরি করা যায় না। যোগফল লম্বাটির চেয়ে বড় হলেই পারা যায়।
:::
:::

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ১৩৩)
যেকোনো তিনটি ত্রিভুজ $\triangle ABC$, $\triangle PQR$ ও $\triangle XYZ$ আঁকো। বাহুগুলো মেপে সারণিটি পূরণ করো।

::: sol
নমুনা হিসেবে নিচের মাপের তিনটি ত্রিভুজ নেওয়া হলো। তোমার আঁকা ত্রিভুজের মাপ আলাদা হবে, কিন্তু শেষ কলামে সব ঘরেই "সত্য" আসবে।

::: fig চিত্র: তিনটি নমুনা ত্রিভুজ (বাহুর মাপ সেমিতে)
<svg viewBox="0 0 612 210" width="540">
<polygon points="25,155 187,155 142,87.7" class="fillA"/>
<text x="12.4" y="162.6" class="lbl" text-anchor="middle">B</text>
<text x="199.4" y="163.5" class="lbl" text-anchor="middle">C</text>
<text x="148.1" y="80.7" class="lbl" text-anchor="middle">A</text>
<text x="174.5" y="119.2" class="num small" text-anchor="middle">3</text>
<text x="77.5" y="115.4" class="num small" text-anchor="middle">5</text>
<text x="106" y="171.5" class="num small" text-anchor="middle">6</text>
<polygon points="300,155 408,155 273,22.7" class="fillA"/>
<text x="293.2" y="170.6" class="lbl" text-anchor="middle">P</text>
<text x="419.4" y="165.7" class="lbl" text-anchor="middle">Q</text>
<text x="266.2" y="16.1" class="lbl" text-anchor="middle">R</text>
<text x="348.9" y="84.8" class="num small" text-anchor="middle">7</text>
<text x="274.7" y="95.8" class="num small" text-anchor="middle">5</text>
<text x="354" y="171.5" class="num small" text-anchor="middle">4</text>
<polygon points="472,155 580,155 580,74" class="fillA"/>
<text x="459.8" y="164.1" class="lbl" text-anchor="middle">X</text>
<text x="590.4" y="167.3" class="lbl" text-anchor="middle">Y</text>
<text x="587.2" y="67.7" class="lbl" text-anchor="middle">Z</text>
<text x="592" y="119" class="num small" text-anchor="middle">3</text>
<text x="518.8" y="109.4" class="num small" text-anchor="middle">5</text>
<text x="526" y="171.5" class="num small" text-anchor="middle">4</text>
<path d="M 570 155 v -10 h 10" class="thin"/>
<text x="106" y="202.5" class="bn" text-anchor="middle">(i)</text>
<text x="345" y="202.5" class="bn" text-anchor="middle">(ii)</text>
<text x="526" y="202.5" class="bn" text-anchor="middle">(iii)</text>
</svg>
:::

**$\triangle ABC$:** $AB=5$, $BC=6$, $CA=3$

| বিয়োগফলের উক্তি | মিলিয়ে যোগফলের উক্তি | সত্য/মিথ্যা |
|---|---|---|
| $AB-BC<CA$; $\ 5-6=-1<3$ | $BC+CA>AB$; $\ 6+3=9>5$ | সত্য |
| $BC-CA<AB$; $\ 6-3=3<5$ | $CA+AB>BC$; $\ 3+5=8>6$ | সত্য |
| $CA-AB<BC$; $\ 3-5=-2<6$ | $AB+BC>CA$; $\ 5+6=11>3$ | সত্য |

**$\triangle PQR$:** $PQ=4$, $QR=7$, $RP=5$

| বিয়োগফলের উক্তি | মিলিয়ে যোগফলের উক্তি | সত্য/মিথ্যা |
|---|---|---|
| $PQ-QR<RP$; $\ 4-7=-3<5$ | $QR+RP>PQ$; $\ 7+5=12>4$ | সত্য |
| $QR-RP<PQ$; $\ 7-5=2<4$ | $RP+PQ>QR$; $\ 5+4=9>7$ | সত্য |
| $RP-PQ<QR$; $\ 5-4=1<7$ | $PQ+QR>RP$; $\ 4+7=11>5$ | সত্য |

**$\triangle XYZ$:** $XY=4$, $YZ=3$, $ZX=5$

| বিয়োগফলের উক্তি | মিলিয়ে যোগফলের উক্তি | সত্য/মিথ্যা |
|---|---|---|
| $XY-YZ<ZX$; $\ 4-3=1<5$ | $YZ+ZX>XY$; $\ 3+5=8>4$ | সত্য |
| $YZ-ZX<XY$; $\ 3-5=-2<4$ | $ZX+XY>YZ$; $\ 5+4=9>3$ | সত্য |
| $ZX-XY<YZ$; $\ 5-4=1<3$ | $XY+YZ>ZX$; $\ 4+3=7>5$ | সত্য |

বিয়োগফল ঋণাত্মক হলে তা যেকোনো দৈর্ঘ্যের চেয়ে ছোট, তাই উক্তিটি নিজে থেকেই সত্য। আসল পরীক্ষা হয় বড় দৈর্ঘ্য থেকে ছোট দৈর্ঘ্য বিয়োগ করলে।

**উত্তর:** সব কটি উক্তিই সত্য। যেকোনো দুই বাহুর বিয়োগফল তৃতীয় বাহুর চেয়ে ছোট, আর যোগফল তৃতীয় বাহুর চেয়ে বড়।
:::
:::

::: formula তিন বাহুর দৈর্ঘ্যের সম্পর্ক
- যেকোনো দুই বাহুর দৈর্ঘ্যের **যোগফল** তৃতীয় বাহুর দৈর্ঘ্যের চেয়ে **বড়**।
- যেকোনো দুই বাহুর দৈর্ঘ্যের **বিয়োগফল** তৃতীয় বাহুর দৈর্ঘ্যের চেয়ে **ছোট**।

$$b+c>a,\qquad c+a>b,\qquad a+b>c$$
$$b-c<a,\qquad c-a<b,\qquad a-b<c$$
:::

**দ্বিতীয়টি প্রথমটি থেকেই আসে।** $a+c>b$ সত্য। দুই পাশ থেকে $c$ বাদ দিলে $a>b-c$, অর্থাৎ $b-c<a$। সারণির প্রতি সারিতে এ কারণেই উক্তি দুটি জোড়া বেঁধে আছে।

### তিনটি দৈর্ঘ্য দিয়ে ত্রিভুজ হবে কি না

::: steps এক ধাক্কায় যাচাই
1. **বড়টি খুঁজে নাও:** তিনটি দৈর্ঘ্যের মধ্যে বৃহত্তমটি আলাদা করো।
2. **বাকি দুটি যোগ করো:** ছোট দুটি দৈর্ঘ্যের যোগফল বের করো।
3. **তুলনা করো:** যোগফল বৃহত্তমটির চেয়ে বড় হলে ত্রিভুজ হবে; সমান বা ছোট হলে হবে না।
:::

::: tip একবার মেলালেই কেন চলে
শর্ত তিনটি, কিন্তু যে যোগফলে বৃহত্তম দৈর্ঘ্যটি আছে, তা তৃতীয়টির চেয়ে বড় হবেই। যেমন $4,3,5$-এ $5+3>4$ ও $5+4>3$ না ভেবেই বলা যায়। তাই শুধু $4+3>5$ যাচাই করলেই হয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩৩, শেষ কাজ)
কোন ক্ষেত্রে ত্রিভুজ আঁকা সম্ভব, ব্যাখ্যা দাও।

১. $1$ সেমি, $2$ সেমি ও $3$ সেমি

২. $1$ সেমি, $2$ সেমি ও $4$ সেমি

৩. $4$ সেমি, $3$ সেমি ও $5$ সেমি

::: sol
বৃহত্তম দৈর্ঘ্যকে ভূমি ধরি। ভূমির দুই প্রান্ত থেকে বাকি দুই দৈর্ঘ্যের সমান ব্যাসার্ধে দুটি বৃত্তচাপ আঁকি। চাপ দুটি ভূমির বাইরে কোনো বিন্দুতে ছেদ করলে তবেই ত্রিভুজের তৃতীয় শীর্ষ পাওয়া যায়।

::: fig চিত্র: তিন ক্ষেত্রে বৃত্তচাপ দুটি মেলে কি না
<svg viewBox="0 0 560 182" width="500" class="anim">
<line x1="35" y1="125" x2="125" y2="125" pathLength="1" class="draw thick s1"/>
<text x="80" y="145.5" class="num s1" text-anchor="middle">3</text>
<text x="80" y="172.5" class="bn small s1" text-anchor="middle">1, 2, 3 সেমি</text>
<path d="M 65 125 A 30 30 0 0 0 37.6 95.1" pathLength="1" class="draw arc s2"/>
<path d="M 65 125 A 60 60 0 0 1 104.5 68.6" pathLength="1" class="draw arc s3"/>
<text x="50" y="119.5" class="num small s2" text-anchor="middle">1</text>
<text x="95" y="119.5" class="num small s3" text-anchor="middle">2</text>
<line x1="170" y1="125" x2="290" y2="125" pathLength="1" class="draw thick s4"/>
<text x="230" y="145.5" class="num s4" text-anchor="middle">4</text>
<text x="230" y="172.5" class="bn small s4" text-anchor="middle">1, 2, 4 সেমি</text>
<path d="M 200 125 A 30 30 0 0 0 172.6 95.1" pathLength="1" class="draw arc s5"/>
<path d="M 230 125 A 60 60 0 0 1 269.5 68.6" pathLength="1" class="draw arc s6"/>
<text x="185" y="119.5" class="num small s5" text-anchor="middle">1</text>
<text x="260" y="119.5" class="num small s6" text-anchor="middle">2</text>
<line x1="375" y1="125" x2="525" y2="125" pathLength="1" class="draw thick s7"/>
<text x="450" y="145.5" class="num s7" text-anchor="middle">5</text>
<text x="450" y="172.5" class="bn small s7" text-anchor="middle">4, 3, 5 সেমি</text>
<path d="M 485.6 78.4 A 120 120 0 0 0 450.7 31.9" pathLength="1" class="draw arc s8"/>
<path d="M 455.2 68.2 A 90 90 0 0 1 490 42.1" pathLength="1" class="draw arc s9"/>
<line x1="375" y1="125" x2="471" y2="53" pathLength="1" class="draw aux s10"/>
<line x1="525" y1="125" x2="471" y2="53" pathLength="1" class="draw aux s10"/>
<text x="414.6" y="82.3" class="num small s10" text-anchor="middle">4</text>
<text x="509.2" y="85.1" class="num small s10" text-anchor="middle">3</text>
</svg>
:::

**১.** $1+2=3$। ছোট দুই দৈর্ঘ্যের যোগফল বৃহত্তমটির সমান। চাপ দুটি ভূমির উপরেই ছোঁয়, তাই তিনটি রেখাংশ এক রেখায় মিশে যায়। ত্রিভুজ আঁকা সম্ভব নয়।

**২.** $1+2=3<4$। যোগফল বৃহত্তমটির চেয়ে ছোট। চাপ দুটির মাঝে $4-3=1$ সেমি ফাঁক থাকে। ত্রিভুজ আঁকা সম্ভব নয়।

**৩.** $4+3=7>5$। যোগফল বৃহত্তমটির চেয়ে বড়। চাপ দুটি ভূমির বাইরে ছেদ করে। ত্রিভুজ আঁকা সম্ভব।

**উত্তর:** শুধু ৩ নম্বর ক্ষেত্রে ত্রিভুজ আঁকা সম্ভব।
:::
:::

::: warn
যোগফল তৃতীয় বাহুর **সমান** হলেও ত্রিভুজ হয় না। শর্তটি "বড়", "বড় বা সমান" নয়।
:::

### উপপাদ্য ৪: দুই বাহুর যোগফল তৃতীয় বাহুর চেয়ে বড়

::: formula উপপাদ্য ৪
ত্রিভুজের যেকোনো দুই বাহুর দৈর্ঘ্যের সমষ্টি এর তৃতীয় বাহুর দৈর্ঘ্যের চেয়ে বৃহত্তর।
:::

**প্রমাণের বুদ্ধি:** $AB$ ও $AC$ দুই দিকে ছড়িয়ে আছে। $AC$-কে ঘুরিয়ে $BA$-এর সোজা বসালে যোগফলটি একটিমাত্র রেখাংশ $BD$ হয়ে যায়। তখন উপপাদ্য ৩ দিয়ে $BD$ ও $BC$ তুলনা করা যায়।

::: fig চিত্র: উপপাদ্য ৪, $AD=AC$; কমলা কোণ দুটি সমান, বেগুনি কোণ $\angle BCD$
<svg viewBox="0 0 330 230" width="320" class="anim">
<polygon points="190,120 30,200 250,200" class="fillA"/>
<text x="182" y="107.5" class="lbl" text-anchor="middle">A</text>
<text x="16" y="210.5" class="lbl" text-anchor="middle">B</text>
<text x="262" y="214.5" class="lbl" text-anchor="middle">C</text>
<line x1="190" y1="120" x2="279.4" y2="75.3" pathLength="1" class="draw aux s1"/>
<text x="291.4" y="73.8" class="lbl s1" text-anchor="middle">D</text>
<line x1="235.2" y1="104.1" x2="229.8" y2="93.4" class="s1"/>
<line x1="239.6" y1="101.9" x2="234.3" y2="91.2" class="s1"/>
<line x1="213.7" y1="161.6" x2="223.3" y2="154.4" class="s1"/>
<line x1="216.7" y1="165.6" x2="226.3" y2="158.4" class="s1"/>
<line x1="250" y1="200" x2="279.4" y2="75.3" pathLength="1" class="draw aux s2"/>
<path d="M 235.6 180.8 A 24 24 0 0 1 255.5 176.6" class="arc s3"/>
<path d="M 261.6 84.2 A 20 20 0 0 0 274.8 94.7" class="arc s3"/>
<path d="M 214 200 A 36 36 0 0 1 258.3 165" class="sD s4"/>
</svg>
:::

**বিশেষ নির্বচন:** ধরি, $\triangle ABC$-এ $BC$ বৃহত্তম বাহু। প্রমাণ করতে হবে যে, $(AB+AC)>BC$।

**অঙ্কন:** $BA$-কে $D$ পর্যন্ত বাড়াই, যেন $AD=AC$ হয়। $C$, $D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADC$-এ $AD=AC$। $\therefore \angle ACD=\angle ADC$, অর্থাৎ $\angle ACD=\angle BDC$ | সমদ্বিবাহু ত্রিভুজের ভূমি সংলগ্ন কোণদ্বয় সমান; $BAD$ একটি সরলরেখা |
| ২. $\angle BCD>\angle ACD$। $\therefore \angle BCD>\angle BDC$ | $\angle ACD$ হলো $\angle BCD$-এর একটি অংশ; আর ধাপ ১ |
| ৩. $\triangle BCD$-এ $\angle BCD>\angle BDC$। $\therefore BD>BC$ | বৃহত্তর কোণের বিপরীত বাহু বৃহত্তর (উপপাদ্য ৩) |
| ৪. কিন্তু $BD=AB+AD=AB+AC$। $\therefore (AB+AC)>BC$ **(প্রমাণিত)** | যেহেতু $AD=AC$ |

::: tip শুধু বৃহত্তম বাহু নিলেই কেন প্রমাণ পুরো হয়
$BC$ বৃহত্তম বাহু হলে $BC$ একাই $AB$ বা $AC$-এর চেয়ে ছোট নয়। তার সঙ্গে আরেকটি বাহু যোগ করলে যোগফল অবশ্যই বড় হয়। অর্থাৎ $BC+AC>AB$ এবং $BC+AB>AC$ আলাদা করে প্রমাণ করতে হয় না।
:::

::: cards এই অংশের প্রমাণগুলো যেসব যুক্তির উপর দাঁড়িয়ে
- **সমান বাহু, সমান কোণ**
  উপপাদ্য ২, ৩ ও ৪, তিনটিতেই লাগে।
- **বহিঃস্থ কোণ বড়**
  উপপাদ্য ২-এ $\angle ADB>\angle ACB$ পেতে লাগে।
- **পুরো কোণ অংশের চেয়ে বড়**
  উপপাদ্য ২ ও ৪-এ লাগে।
- **আগের উপপাদ্য**
  উপপাদ্য ৩-এ লাগে উপপাদ্য ২; উপপাদ্য ৪-এ লাগে উপপাদ্য ৩।
:::

### সম্পর্কটির ব্যবহার

::: example উদাহরণ ১২ — তৃতীয় বাহুর সীমা
একটি ত্রিভুজের দুটি বাহু $7$ সেমি ও $4$ সেমি। তৃতীয় বাহুটি কত হতে পারে? দৈর্ঘ্যটি পূর্ণসংখ্যা হলে সম্ভাব্য মানগুলো লেখো।

::: sol
ধরি, তৃতীয় বাহু $x$ সেমি।

তৃতীয় বাহু অন্য দুই বাহুর যোগফলের চেয়ে ছোট: $x<7+4$, অর্থাৎ $x<11$।

তৃতীয় বাহু অন্য দুই বাহুর বিয়োগফলের চেয়ে বড়: $x>7-4$, অর্থাৎ $x>3$।

সুতরাং $x$ থাকবে $3$ ও $11$-এর মাঝে; $3$ বা $11$ নিজে হতে পারবে না।

::: fig চিত্র: ফাঁপা বৃত্তের মান দুটি বাদ
<svg viewBox="0 0 470 90" width="420" class="anim">
<line x1="20" y1="45" x2="455" y2="45" class="arrow"/>
<line x1="30" y1="41" x2="30" y2="49" class="thin"/>
<line x1="64" y1="41" x2="64" y2="49" class="thin"/>
<line x1="98" y1="41" x2="98" y2="49" class="thin"/>
<line x1="132" y1="41" x2="132" y2="49" class="thin"/>
<line x1="166" y1="41" x2="166" y2="49" class="thin"/>
<line x1="200" y1="41" x2="200" y2="49" class="thin"/>
<line x1="234" y1="41" x2="234" y2="49" class="thin"/>
<line x1="268" y1="41" x2="268" y2="49" class="thin"/>
<line x1="302" y1="41" x2="302" y2="49" class="thin"/>
<line x1="336" y1="41" x2="336" y2="49" class="thin"/>
<line x1="370" y1="41" x2="370" y2="49" class="thin"/>
<line x1="404" y1="41" x2="404" y2="49" class="thin"/>
<line x1="438" y1="41" x2="438" y2="49" class="thin"/>
<text x="30" y="68.5" class="num small" text-anchor="middle">0</text>
<text x="64" y="68.5" class="num small" text-anchor="middle">1</text>
<text x="98" y="68.5" class="num small" text-anchor="middle">2</text>
<text x="132" y="68.5" class="num small" text-anchor="middle">3</text>
<text x="166" y="68.5" class="num small" text-anchor="middle">4</text>
<text x="200" y="68.5" class="num small" text-anchor="middle">5</text>
<text x="234" y="68.5" class="num small" text-anchor="middle">6</text>
<text x="268" y="68.5" class="num small" text-anchor="middle">7</text>
<text x="302" y="68.5" class="num small" text-anchor="middle">8</text>
<text x="336" y="68.5" class="num small" text-anchor="middle">9</text>
<text x="370" y="68.5" class="num small" text-anchor="middle">10</text>
<text x="404" y="68.5" class="num small" text-anchor="middle">11</text>
<text x="438" y="68.5" class="num small" text-anchor="middle">12</text>
<line x1="137" y1="45" x2="399" y2="45" pathLength="1" class="draw hl thick s1"/>
<circle cx="132" cy="45" r="5" class="fillW hl s1"/>
<circle cx="404" cy="45" r="5" class="fillW hl s1"/>
<text x="268" y="28.5" class="bn small tB s1" text-anchor="middle">তৃতীয় বাহু এখানে থাকবে</text>
</svg>
:::

**উত্তর:** তৃতীয় বাহু $3$ সেমির চেয়ে বড় ও $11$ সেমির চেয়ে ছোট। পূর্ণসংখ্যায় $4, 5, 6, 7, 8, 9$ বা $10$ সেমি।
:::
:::

::: example উদাহরণ ১৩ — সমদ্বিবাহু ত্রিভুজের লুকানো ফাঁদ
একটি সমদ্বিবাহু ত্রিভুজের দুটি বাহু $3$ সেমি ও $8$ সেমি। এর পরিসীমা কত?

::: sol
সমদ্বিবাহু বলে তৃতীয় বাহু হয় $3$ সেমি, নয় $8$ সেমি।

- তৃতীয় বাহু $3$ সেমি হলে: $3+3=6<8$, তাই ত্রিভুজ হয় না।
- তৃতীয় বাহু $8$ সেমি হলে: $3+8=11>8$, তাই ত্রিভুজ হয়।

সুতরাং বাহু তিনটি $8$, $8$ ও $3$ সেমি। পরিসীমা $=8+8+3=19$ সেমি।

**উত্তর:** $19$ সেমি
:::
:::

::: example উদাহরণ ১৪ — প্রমাণে উপপাদ্য ৪
$ABCD$ একটি চতুর্ভুজ। প্রমাণ করো যে, $AB+BC+CD>AD$।

::: sol
::: fig চিত্র: চতুর্ভুজ $ABCD$ ও কর্ণ $AC$
<svg viewBox="0 0 330 235" width="205" class="anim">
<polygon points="90,40 40,185 245,205 285,75" class="fillA"/>
<text x="82" y="29.5" class="lbl" text-anchor="middle">A</text>
<text x="26" y="195.5" class="lbl" text-anchor="middle">B</text>
<text x="252" y="225.5" class="lbl" text-anchor="middle">C</text>
<text x="299" y="76.5" class="lbl" text-anchor="middle">D</text>
<line x1="90" y1="40" x2="245" y2="205" pathLength="1" class="draw aux s1"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ একটি চতুর্ভুজ। প্রমাণ করতে হবে যে, $AB+BC+CD>AD$।

**অঙ্কন:** $A$, $C$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$-এ $AB+BC>AC$ | উপপাদ্য ৪ |
| ২. $\therefore AB+BC+CD>AC+CD$ | উভয় পাশে $CD$ যোগ করে |
| ৩. $\triangle ACD$-এ $AC+CD>AD$ | উপপাদ্য ৪ |
| ৪. $\therefore AB+BC+CD>AD$ **(প্রমাণিত)** | ধাপ ২ ও ৩ থেকে |
:::
:::

::: cards প্রশ্ন দেখে কোন উপপাদ্য ধরবে
- **কোণের তুলনা**
  বিপরীত বাহু দুটি তুলনা করো (উপপাদ্য ২)।
- **বাহুর তুলনা**
  বিপরীত কোণ দুটি তুলনা করো (উপপাদ্য ৩)।
- **বাহুর যোগফল**
  উপপাদ্য ৪ ধরো; দরকারে একটি বাহু বাড়াও বা কর্ণ টানো।
- **ত্রিভুজ হবে কি?**
  ছোট দুটির যোগফল ও বড়টি তুলনা করো।
:::
