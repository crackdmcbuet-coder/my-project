::: goals
- রেডিয়ান কী তা ব্যাখ্যা করতে পারবে এবং ডিগ্রি ও রেডিয়ানের একটিকে অন্যটিতে বদলাতে পারবে।
- যেকোনো ধনাত্মক বা ঋণাত্মক কোণ কোন চতুর্ভাগে আছে এবং সেখানে কোন ত্রিকোণমিতিক অনুপাতের চিহ্ন কী, তা বলতে পারবে।
- $2\pi$ পর্যন্ত যেকোনো কোণের ত্রিকোণমিতিক অনুপাত নির্ণয় করতে পারবে।
- $-\theta$ কোণের অনুপাতকে $\theta$ কোণের অনুপাত দিয়ে প্রকাশ করতে পারবে।
- পূর্ণসংখ্যা $n\leq 4$ এর জন্য $\dfrac{n\pi}{2}\pm\theta$ কোণের অনুপাত নির্ণয় ও প্রয়োগ করতে পারবে।
- সহজ ত্রিকোণমিতিক সমীকরণ সমাধান করতে পারবে।
:::

## ৮.১ জ্যামিতিক ও ত্রিকোণমিতিক কোণ, চতুর্ভাগ, ধনাত্মক ও ঋণাত্মক কোণ

নবম-দশমের সাধারণ গণিতে তুমি সমকোণী ত্রিভুজের সূক্ষ্মকোণ নিয়ে ত্রিকোণমিতি করো। এই অধ্যায়ে কোণের সেই সীমা উঠে যাবে: কোণ হতে পারবে $430^\circ$, এমনকি $-750^\circ$। শুরুতে শিখবে এমন কোণের অর্থ কী এবং তা কোথায় থাকে। পুরো অধ্যায়ের পথটা আগে দেখে নাও।

::: tree এক নজরে পুরো অধ্যায়
- **ত্রিকোণমিতি**
  - **কোণ ও তার মাপ**
    - **৮.১ কোণ** — ঘূর্ণন, চতুর্ভাগ, চিহ্ন
    - **৮.২ একক** — ডিগ্রি ও রেডিয়ান
    - **৮.৩ প্রয়োগ** — $s=r\theta$
  - **অনুপাত**
    - **৮.৪ সংজ্ঞা** — ছয়টি অনুপাত ও অভেদ
    - **৮.৫ চিহ্ন ও মান** — চতুর্ভাগভেদে চিহ্ন, আদর্শ কোণ
    - **৮.৬ প্রয়োগ** — মান নির্ণয় ও প্রমাণ
  - **যেকোনো কোণ ও সমীকরণ**
    - **৮.৭ রূপান্তর** — $-\theta$, পূরক, সম্পূরক
    - **৮.৮ বড়ো কোণ** — $\dfrac{n\pi}{2}\pm\theta$
    - **৮.৯ সমীকরণ** — অজানা কোণ বের করা
:::

### ত্রিকোণমিতি কী এবং কেন

::: concept নামের ভেতরেই অর্থ
**ত্রিকোণ + মিতি:** ত্রিকোণ মানে তিনটি কোণ, মিতি মানে পরিমাপ। ইংরেজি নাম **Trigonometry**-ও একইভাবে গড়া: গ্রিক *Trigon* অর্থ ত্রিভুজ, *Metry* অর্থ পরিমাপ।

সুতরাং শব্দটির সাধারণ অর্থ ত্রিভুজের তিন কোণের পরিমাপ। ব্যবহারের দিক থেকে বিষয়টি আরও বড়ো: ত্রিভুজের তিন কোণ, তিন বাহু এবং তাদের সম্পর্ক নিয়ে এর কাজ।
:::

::: cards কোথায় কাজে লাগে
- **উচ্চতা মাপা**
  গাছে না উঠে শুধু তার ছায়া মেপে গাছের উচ্চতা বের করা।
- **দূরত্ব মাপা**
  নদী পার না হয়ে এক পাড়ে দাঁড়িয়েই নদীর বিস্তার বের করা।
- **ক্ষেত্রফল মাপা**
  কোণাকার জমির ক্ষেত্রফল নির্ণয় করা।
- **গণিত ও বিজ্ঞান**
  গণিত ও বিজ্ঞানের প্রায় সব শাখায় এর ব্যবহার আছে।
:::

::: compare ত্রিকোণমিতির দুই শাখা
| বৈশিষ্ট্য | সমতলীয় (Plane) | গোলকীয় (Spherical) |
|---|---|---|
| ত্রিভুজ কোথায় আঁকা | সমতলে, যেমন খাতার পাতায় | গোলকের পৃষ্ঠে, যেমন ভূগোলকের গায়ে |
| এই বইয়ে | আলোচনা এই শাখাতেই সীমিত | আলোচনা নেই |
:::

### অক্ষরেখা ও চতুর্ভাগ

কোণটি “কোথায়” আছে বলতে হলে আগে একটি নির্দিষ্ট কাঠামো চাই। সমতলে পরস্পর লম্ব দুটি সরলরেখা $XOX'$ ও $YOY'$ আঁকলে $O$ বিন্দুতে চারটি সমকোণ হয়। সমতলটি তখন চার টুকরো হয়ে যায়।

::: formula চতুর্ভাগ (Quadrant)
$XOX'$ ও $YOY'$ রেখা দুটি $O$ বিন্দুতে সমকোণে ছেদ করলে উৎপন্ন চারটি সমকোণের প্রতিটির **অভ্যন্তরকে** একটি **চতুর্ভাগ** বলে। $OX$ থেকে শুরু করে **ঘড়ির কাঁটার বিপরীত দিকে** এদের ক্রম গোনা হয়।

| চতুর্ভাগ | প্রথম | দ্বিতীয় | তৃতীয় | চতুর্থ |
|---|---|---|---|---|
| কোন সমকোণের অভ্যন্তর | $\angle XOY$ | $\angle YOX'$ | $\angle X'OY'$ | $\angle XOY'$ |
:::

::: fig চিত্র: চার চতুর্ভাগ ও ঘূর্ণায়মান রশ্মি $OA$
<svg viewBox="0 0 360 325" width="350" class="anim">
<rect x="180" y="40" width="125" height="125" class="fillA s2" style="stroke:none"/>
<rect x="55" y="40" width="125" height="125" class="fillB s3" style="stroke:none"/>
<rect x="55" y="165" width="125" height="125" class="fillC s4" style="stroke:none"/>
<rect x="180" y="165" width="125" height="125" class="fillD s5" style="stroke:none"/>
<line x1="40" y1="165" x2="320" y2="165" class="axis arrow2 s1"/>
<line x1="180" y1="305" x2="180" y2="25" class="axis arrow2 s1"/>
<text x="331" y="169" class="lbl" text-anchor="middle">X</text>
<text x="29" y="169" class="lbl" text-anchor="middle">X′</text>
<text x="193" y="31" class="lbl" text-anchor="middle">Y</text>
<text x="193" y="305" class="lbl" text-anchor="middle">Y′</text>
<text x="189" y="197" class="lbl" text-anchor="middle">O</text>
<line x1="180" y1="165" x2="268.4" y2="76.6" pathLength="1" class="draw arrow s2"/>
<text x="280.4" y="68.6" class="lbl s2" text-anchor="middle">A₁</text>
<text x="264" y="133" class="bn small b s2" text-anchor="middle">১ম চতুর্ভাগ</text>
<line x1="180" y1="165" x2="91.6" y2="76.6" pathLength="1" class="draw arrow s3"/>
<text x="79.6" y="68.6" class="lbl s3" text-anchor="middle">A₂</text>
<text x="96" y="133" class="bn small b s3" text-anchor="middle">২য় চতুর্ভাগ</text>
<line x1="180" y1="165" x2="91.6" y2="253.4" pathLength="1" class="draw arrow s4"/>
<text x="79.6" y="269.4" class="lbl s4" text-anchor="middle">A₃</text>
<text x="96" y="205" class="bn small b s4" text-anchor="middle">৩য় চতুর্ভাগ</text>
<line x1="180" y1="165" x2="268.4" y2="253.4" pathLength="1" class="draw arrow s5"/>
<text x="280.4" y="269.4" class="lbl s5" text-anchor="middle">A₄</text>
<text x="264" y="205" class="bn small b s5" text-anchor="middle">৪র্থ চতুর্ভাগ</text>
<line x1="180" y1="165" x2="285" y2="165" class="thick hl"><animateTransform attributeName="transform" type="rotate" from="0 180 165" to="-360 180 165" dur="12s" repeatCount="indefinite"/></line>
<text x="280" y="158" class="lbl tB" text-anchor="middle">A</text>
<circle cx="180" cy="165" r="2.8" class="dot"/>
</svg>
:::

::: warn
চতুর্ভাগ মানে শুধু **ভেতরের** অংশ; $OX$, $OY$, $OX'$, $OY'$ রশ্মিগুলো কোনো চতুর্ভাগে পড়ে না। তাই রশ্মি ঠিক অক্ষরেখার ওপর থামলে “কোন চতুর্ভাগ” প্রশ্নের উত্তর হবে: কোনোটিতেই নয়, অমুক রেখার ওপর।
:::

### ঘূর্ণন থেকে কোণ

::: concept কোণ মানে কতটা ঘোরা হলো
দেয়ালঘড়ির মিনিটের কাঁটা $15$ মিনিটে এক সমকোণ ঘোরে, $60$ মিনিটে ঘোরে চার সমকোণ। $75$ মিনিট পরে কাঁটাটি আবার $15$ মিনিটের জায়গাতেই থাকে, অথচ মোট ঘুরেছে পাঁচ সমকোণ।

শুধু কাঁটার **অবস্থান** দেখলে দুটি ঘটনা একই। কিন্তু **ঘূর্ণন** মাপলে আলাদা। জ্যামিতি দেখে অবস্থান, ত্রিকোণমিতি মাপে ঘূর্ণন।
:::

জ্যামিতিতে দুটি ভিন্ন রশ্মি এক বিন্দুতে মিললেই সেখানে কোণ হয়। ত্রিকোণমিতিতে একটি রশ্মি $OX$ **স্থির** থাকে, আরেকটি রশ্মি $OA$ তার ওপর থেকে শুরু করে $O$ বিন্দুকে ঘিরে **ঘোরে**। $OA$ ঘড়ির কাঁটার বিপরীত দিকে ঘুরলে একে একে কী কী কোণ হয় দেখো।

::: fig চিত্র: একই দিকে ঘুরতে ঘুরতে $OA$ রশ্মি নানা কোণ তৈরি করে
<svg viewBox="0 0 708 476" width="590" class="anim">
<line x1="28" y1="130" x2="208" y2="130" class="axis arrow2"/>
<line x1="118" y1="220" x2="118" y2="40" class="axis arrow2"/>
<text x="218" y="134" class="lbl small" text-anchor="middle">X</text>
<text x="18" y="134" class="lbl small" text-anchor="middle">X′</text>
<text x="130" y="44" class="lbl small" text-anchor="middle">Y</text>
<text x="130" y="222" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 135.0 130.0 L 135.1 128.1 L 135.0 126.2 L 134.6 124.4 L 134.1 122.5 L 133.3 120.7 L 132.4 119.0 L 131.2 117.3 L 129.9 115.8" pathLength="1" class="draw arc arrow s1"/>
<line x1="118" y1="130" x2="159.1" y2="81.0" pathLength="1" class="draw thick hl arrow s2"/>
<circle cx="118" cy="130" r="2.5" class="dot"/>
<text x="168.1" y="74.2" class="lbl tB small s2" text-anchor="middle">A</text>
<text x="94" y="26" class="num b s1" text-anchor="end">50°</text>
<text x="104" y="26" class="bn s3">সূক্ষ্মকোণ</text>
<line x1="264" y1="130" x2="444" y2="130" class="axis arrow2"/>
<line x1="354" y1="220" x2="354" y2="40" class="axis arrow2"/>
<text x="454" y="134" class="lbl small" text-anchor="middle">X</text>
<text x="254" y="134" class="lbl small" text-anchor="middle">X′</text>
<text x="366" y="44" class="lbl small" text-anchor="middle">Y</text>
<text x="366" y="222" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 371.0 130.0 L 371.1 127.8 L 370.9 125.5 L 370.3 123.2 L 369.5 121.0 L 368.4 119.0 L 367.0 117.0 L 365.3 115.2 L 363.4 113.7 L 361.3 112.4 L 359.0 111.4 L 356.5 110.6 L 354.0 110.2" pathLength="1" class="draw arc arrow s4"/>
<line x1="354" y1="130" x2="354.0" y2="66.0" pathLength="1" class="draw thick hl arrow s5"/>
<circle cx="354" cy="130" r="2.5" class="dot"/>
<text x="368.0" y="72.0" class="lbl tB small s5" text-anchor="middle">A</text>
<text x="330" y="26" class="num b s4" text-anchor="end">90°</text>
<text x="340" y="26" class="bn s6">এক সমকোণ</text>
<line x1="500" y1="130" x2="680" y2="130" class="axis arrow2"/>
<line x1="590" y1="220" x2="590" y2="40" class="axis arrow2"/>
<text x="690" y="134" class="lbl small" text-anchor="middle">X</text>
<text x="490" y="134" class="lbl small" text-anchor="middle">X′</text>
<text x="602" y="44" class="lbl small" text-anchor="middle">Y</text>
<text x="602" y="222" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 607.0 130.0 L 607.1 127.8 L 606.9 125.6 L 606.4 123.5 L 605.7 121.4 L 604.6 119.3 L 603.3 117.4 L 601.8 115.7 L 600.0 114.1 L 598.0 112.8 L 595.9 111.7 L 593.6 110.9 L 591.1 110.4 L 588.7 110.2 L 586.1 110.3 L 583.6 110.7 L 581.1 111.5 L 578.8 112.6 L 576.5 113.9" pathLength="1" class="draw arc arrow s7"/>
<line x1="590" y1="130" x2="548.9" y2="81.0" pathLength="1" class="draw thick hl arrow s8"/>
<circle cx="590" cy="130" r="2.5" class="dot"/>
<text x="539.9" y="74.2" class="lbl tB small s8" text-anchor="middle">A</text>
<text x="566" y="26" class="num b s7" text-anchor="end">130°</text>
<text x="576" y="26" class="bn s9">স্থূলকোণ</text>
<line x1="28" y1="366" x2="208" y2="366" class="axis arrow2"/>
<line x1="118" y1="456" x2="118" y2="276" class="axis arrow2"/>
<text x="218" y="370" class="lbl small" text-anchor="middle">X</text>
<text x="18" y="370" class="lbl small" text-anchor="middle">X′</text>
<text x="130" y="280" class="lbl small" text-anchor="middle">Y</text>
<text x="130" y="458" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 135.0 366.0 L 135.1 363.8 L 134.9 361.7 L 134.4 359.5 L 133.7 357.4 L 132.6 355.4 L 131.4 353.5 L 129.8 351.7 L 128.1 350.2 L 126.1 348.8 L 123.9 347.7 L 121.6 346.9 L 119.2 346.4 L 116.8 346.2 L 114.2 346.3 L 111.7 346.7 L 109.3 347.4 L 106.9 348.5 L 104.6 349.9 L 102.6 351.5 L 100.7 353.4 L 99.1 355.6 L 97.7 358.0 L 96.6 360.5 L 95.9 363.2 L 95.5 366.0" pathLength="1" class="draw arc arrow s10"/>
<line x1="118" y1="366" x2="54.0" y2="366.0" pathLength="1" class="draw thick hl arrow s11"/>
<circle cx="118" cy="366" r="2.5" class="dot"/>
<text x="62.0" y="357.0" class="lbl tB small s11" text-anchor="middle">A</text>
<text x="94" y="262" class="num b s10" text-anchor="end">180°</text>
<text x="104" y="262" class="bn s12">সরলকোণ</text>
<line x1="264" y1="366" x2="444" y2="366" class="axis arrow2"/>
<line x1="354" y1="456" x2="354" y2="276" class="axis arrow2"/>
<text x="454" y="370" class="lbl small" text-anchor="middle">X</text>
<text x="254" y="370" class="lbl small" text-anchor="middle">X′</text>
<text x="366" y="280" class="lbl small" text-anchor="middle">Y</text>
<text x="366" y="458" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 371.0 366.0 L 371.1 363.9 L 370.9 361.7 L 370.5 359.6 L 369.7 357.5 L 368.8 355.6 L 367.5 353.7 L 366.0 351.9 L 364.3 350.4 L 362.4 349.0 L 360.4 347.9 L 358.1 347.1 L 355.8 346.5 L 353.4 346.2 L 350.9 346.2 L 348.5 346.5 L 346.0 347.2 L 343.7 348.1 L 341.4 349.3 L 339.3 350.9 L 337.4 352.6 L 335.7 354.7 L 334.2 356.9 L 333.1 359.3 L 332.2 361.9 L 331.7 364.6 L 331.4 367.4 L 331.6 370.2 L 332.0 373.0 L 332.9 375.7 L 334.0 378.4 L 335.5 380.8 L 337.4 383.2 L 339.5 385.2 L 341.8 387.1 L 344.4 388.6 L 347.2 389.8 L 350.2 390.7 L 353.2 391.2 L 356.3 391.3 L 359.5 391.0 L 362.6 390.4 L 365.6 389.3 L 368.5 387.9 L 371.2 386.1 L 373.7 384.0 L 376.0 381.6 L 377.9 378.8 L 379.5 375.9 L 380.7 372.7 L 381.6 369.4 L 382.0 366.0" pathLength="1" class="draw arc arrow s13"/>
<line x1="354" y1="366" x2="418.0" y2="366.0" pathLength="1" class="draw thick hl arrow s14"/>
<circle cx="354" cy="366" r="2.5" class="dot"/>
<text x="412.0" y="357.0" class="lbl tB small s14" text-anchor="middle">A</text>
<text x="330" y="262" class="num b s13" text-anchor="end">360°</text>
<text x="340" y="262" class="bn s15">চার সমকোণ</text>
<line x1="500" y1="366" x2="680" y2="366" class="axis arrow2"/>
<line x1="590" y1="456" x2="590" y2="276" class="axis arrow2"/>
<text x="690" y="370" class="lbl small" text-anchor="middle">X</text>
<text x="490" y="370" class="lbl small" text-anchor="middle">X′</text>
<text x="602" y="280" class="lbl small" text-anchor="middle">Y</text>
<text x="602" y="458" class="lbl small" text-anchor="middle">Y′</text>
<path d="M 607.0 366.0 L 607.1 363.9 L 606.9 361.7 L 606.5 359.6 L 605.7 357.5 L 604.7 355.5 L 603.5 353.7 L 602.0 351.9 L 600.3 350.4 L 598.4 349.0 L 596.3 347.9 L 594.1 347.1 L 591.8 346.5 L 589.3 346.2 L 586.9 346.2 L 584.4 346.5 L 582.0 347.2 L 579.6 348.1 L 577.4 349.4 L 575.3 350.9 L 573.3 352.7 L 571.6 354.7 L 570.2 357.0 L 569.0 359.4 L 568.2 362.0 L 567.6 364.7 L 567.4 367.5 L 567.6 370.3 L 568.1 373.1 L 568.9 375.8 L 570.1 378.5 L 571.6 381.0 L 573.5 383.3 L 575.6 385.3 L 578.0 387.2 L 580.6 388.7 L 583.4 389.9 L 586.3 390.7 L 589.4 391.2 L 592.5 391.3 L 595.7 391.0 L 598.8 390.3 L 601.8 389.3 L 604.7 387.8 L 607.4 386.0 L 609.9 383.8 L 612.1 381.4 L 614.0 378.6 L 615.6 375.7 L 616.8 372.5 L 617.6 369.2 L 618.0 365.7 L 618.0 362.3 L 617.5 358.8 L 616.6 355.4 L 615.3 352.1 L 613.6 349.0 L 611.5 346.0 L 609.0 343.4" pathLength="1" class="draw arc arrow s16"/>
<line x1="590" y1="366" x2="631.1" y2="317.0" pathLength="1" class="draw thick hl arrow s17"/>
<circle cx="590" cy="366" r="2.5" class="dot"/>
<text x="640.1" y="310.2" class="lbl tB small s17" text-anchor="middle">A</text>
<text x="566" y="262" class="num b s16" text-anchor="end">410°</text>
<text x="576" y="262" class="bn s18">চার সমকোণের বেশি</text>
</svg>
:::

::: steps $OA$ রশ্মির এক পাক এবং তার পরে
1. **শুরু:** $OA$ আছে $OX$ এর ওপর। এখনো ঘোরেনি, তাই ঘূর্ণন কোণ $0^\circ$।
2. **$OX$ ও $OY$ এর মাঝে ($OA_1$):** $\angle XOA_1$ সূক্ষ্মকোণ; রশ্মি প্রথম চতুর্ভাগে।
3. **$OY$ এর ওপর:** $\angle XOY=90^\circ$, অর্থাৎ এক সমকোণ।
4. **$OY$ ও $OX'$ এর মাঝে ($OA_2$):** $\angle XOA_2$ স্থূলকোণ; রশ্মি দ্বিতীয় চতুর্ভাগে।
5. **$OX'$ এর ওপর:** $\angle XOX'=180^\circ$, অর্থাৎ এক সরলকোণ বা দুই সমকোণ।
6. **$OX'$ পেরিয়ে ($OA_3$, $OA_4$):** কোণ $180^\circ$ এর বেশি; রশ্মি প্রথমে তৃতীয়, তারপর $OY'$ ($270^\circ$) পেরিয়ে চতুর্থ চতুর্ভাগে।
7. **আবার $OX$ এর ওপর:** পুরো এক পাক; কোণ $360^\circ$, অর্থাৎ দুই সরলকোণ বা চার সমকোণ।
8. **আরও ঘুরে আবার $OA_1$ এ:** কোণ এবার চার সমকোণের চেয়ে বড়ো।
:::

::: compare জ্যামিতিক কোণ বনাম ত্রিকোণমিতিক কোণ
| বৈশিষ্ট্য | জ্যামিতিক কোণ | ত্রিকোণমিতিক কোণ |
|---|---|---|
| কীভাবে হয় | দুটি ভিন্ন রশ্মি এক বিন্দুতে মিললে | স্থির রশ্মির সাপেক্ষে একটি রশ্মি ঘুরলে |
| মাপের সীমা | দুই সরলকোণ (চার সমকোণ) পর্যন্ত | সীমা নেই; চার সমকোণের বেশিও হয় |
| $\angle XOX$ | কোণ ধরা হয় না | কোণ, যার মাপ $0^\circ$ |
| ঘূর্ণনের দিক | বিবেচনা করা হয় না | দিক অনুযায়ী ধনাত্মক বা ঋণাত্মক |
:::

চার সমকোণের মধ্যে থাকলে একই কোণের জ্যামিতিক ও ত্রিকোণমিতিক মাপে কোনো পার্থক্য নেই; পার্থক্য দেখা দেয় এক পাকের বেশি ঘুরলে বা উল্টো দিকে ঘুরলে।
