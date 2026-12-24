::: goals
- মোলের ধারণা দিয়ে ভর, গ্যাসের আয়তন ও কণার সংখ্যার সরল হিসাব করতে পারবে।
- নির্দিষ্ট ঘনমাত্রার দ্রবণ প্রস্তুত করতে পারবে।
- দেওয়া তথ্য-উপাত্ত থেকে যৌগে মৌলের শতকরা সংযুতি বের করতে পারবে।
- শতকরা সংযুতি থেকে স্থূল সংকেত ও আণবিক সংকেত নির্ণয় করতে পারবে।
- মৌল ও যৌগমূলকের প্রতীক, সংকেত ও যোজনী ব্যবহার করে রাসায়নিক সমীকরণ লিখতে ও তার সমতা বিধান করতে পারবে।
- সমীকরণের মাত্রিক তাৎপর্য থেকে বিক্রিয়ক ও উৎপাদের ভরের সমস্যা সমাধান করতে পারবে।
- তুঁতের কেলাস পানির শতকরা পরিমাণ নির্ণয় করতে পারবে।
- নিক্তি ব্যবহার করে রাসায়নিক দ্রব্য মাপতে পারবে।
:::

## ৬.১ মোল, গ্যাসের মোলার আয়তন এবং আণবিক সংকেত

এক চামচ পানিতে কতটি অণু আছে? একটি একটি করে গোনা অসম্ভব, অথচ রসায়নে সংখ্যাটা জানা দরকার, কারণ বিক্রিয়া ঘটে কণায় কণায়। এই অধ্যায়ে শিখবে গোনার একটি চমৎকার কৌশল: নিক্তিতে **ভর মেপেই কণার সংখ্যা জেনে ফেলা**। এই কৌশলের নাম **মোল**, আর পুরো অধ্যায় দাঁড়িয়ে আছে এর ওপর।

::: fig চিত্র: অধ্যায় ৬ এক ছবিতে: মোল থেকে উৎপাদের শতকরা পরিমাণ পর্যন্ত, শেষে হাতে-কলমে পরীক্ষণ
<svg viewBox="0 0 540 262" width="520" class="anim">
<rect x="6" y="16" width="118" height="100" rx="8" class="fillA sA s1"/>
<circle cx="65" cy="32" r="12" class="fillW s1"/>
<text x="65" y="37" class="bn b s1" text-anchor="middle">১</text>
<text x="65" y="72" class="bn b s1" text-anchor="middle">মোল</text>
<text x="65" y="105" class="num small s1" text-anchor="middle">n = w/M</text>
<line x1="124" y1="66" x2="142" y2="66" class="arrow s2"/>
<rect x="144" y="16" width="118" height="100" rx="8" class="fillC sC s2"/>
<circle cx="203" cy="32" r="12" class="fillW s2"/>
<text x="203" y="37" class="bn b s2" text-anchor="middle">২</text>
<text x="203" y="72" class="bn b s2" text-anchor="middle">মোলার দ্রবণ</text>
<text x="203" y="105" class="bn small s2" text-anchor="middle">মোলারিটি</text>
<line x1="262" y1="66" x2="280" y2="66" class="arrow s3"/>
<rect x="282" y="16" width="118" height="100" rx="8" class="fillB sB s3"/>
<circle cx="341" cy="32" r="12" class="fillW s3"/>
<text x="341" y="37" class="bn b s3" text-anchor="middle">৩</text>
<text x="341" y="64" class="bn b s3" text-anchor="middle">শতকরা সংযুতি</text>
<text x="341" y="82" class="bn b s3" text-anchor="middle">ও সংকেত</text>
<text x="341" y="105" class="bn small s3" text-anchor="middle">স্থূল → আণবিক</text>
<line x1="400" y1="66" x2="418" y2="66" class="arrow s4"/>
<rect x="420" y="16" width="118" height="100" rx="8" class="fillD sD s4"/>
<circle cx="479" cy="32" r="12" class="fillW s4"/>
<text x="479" y="37" class="bn b s4" text-anchor="middle">৪</text>
<text x="479" y="64" class="bn b s4" text-anchor="middle">রাসায়নিক</text>
<text x="479" y="82" class="bn b s4" text-anchor="middle">সমীকরণ</text>
<text x="479" y="105" class="bn small s4" text-anchor="middle">সমতাকরণ</text>
<line x1="479" y1="116" x2="479" y2="148" class="arrow s5"/>
<rect x="420" y="150" width="118" height="100" rx="8" class="fillY sG s5"/>
<circle cx="479" cy="166" r="12" class="fillW s5"/>
<text x="479" y="171" class="bn b s5" text-anchor="middle">৫</text>
<text x="479" y="206" class="bn b s5" text-anchor="middle">স্টয়কিওমিতি</text>
<text x="479" y="239" class="bn small s5" text-anchor="middle">সমীকরণ থেকে ভর</text>
<line x1="420" y1="200" x2="402" y2="200" class="arrow s6"/>
<rect x="282" y="150" width="118" height="100" rx="8" class="fillR sR s6"/>
<circle cx="341" cy="166" r="12" class="fillW s6"/>
<text x="341" y="171" class="bn b s6" text-anchor="middle">৬</text>
<text x="341" y="198" class="bn b s6" text-anchor="middle">লিমিটিং</text>
<text x="341" y="216" class="bn b s6" text-anchor="middle">বিক্রিয়ক</text>
<text x="341" y="239" class="bn small s6" text-anchor="middle">কে আগে ফুরায়?</text>
<line x1="282" y1="200" x2="264" y2="200" class="arrow s7"/>
<rect x="144" y="150" width="118" height="100" rx="8" class="fillC sC s7"/>
<circle cx="203" cy="166" r="12" class="fillW s7"/>
<text x="203" y="171" class="bn b s7" text-anchor="middle">৭</text>
<text x="203" y="198" class="bn b s7" text-anchor="middle">উৎপাদের</text>
<text x="203" y="216" class="bn b s7" text-anchor="middle">শতকরা পরিমাণ</text>
<text x="203" y="239" class="bn small s7" text-anchor="middle">কতটুকু পাওয়া গেল</text>
<line x1="144" y1="200" x2="126" y2="200" class="arrow s8"/>
<rect x="6" y="150" width="118" height="100" rx="8" class="fillA sA s8"/>
<circle cx="65" cy="166" r="12" class="fillW s8"/>
<text x="65" y="171" class="bn b s8" text-anchor="middle">৮</text>
<text x="65" y="206" class="bn b s8" text-anchor="middle">পরীক্ষণ</text>
<text x="65" y="239" class="bn small s8" text-anchor="middle">দ্রবণ, তুঁতের পানি</text>
</svg>
:::

### রাসায়নিক গণনা কী?

রসায়নে কোনো পদার্থ নিয়ে মূলত দুটি প্রশ্ন করা হয়: **এটা কী?** আর **এটা কতটুকু আছে?** প্রথম প্রশ্নের উত্তর দেয় গুণগত বিশ্লেষণ, দ্বিতীয়টির পরিমাণগত বিশ্লেষণ।

::: fig চিত্র: রসায়নের দুই ধরনের বিশ্লেষণ
<svg viewBox="0 0 540 218" width="520" class="anim">
<rect x="6" y="6" width="258" height="206" rx="8" class="fillA sA s1"/>
<text x="135" y="30" class="bn b s1" text-anchor="middle">গুণগত: কী আছে?</text>
<rect x="276" y="6" width="258" height="206" rx="8" class="fillB sB s2"/>
<text x="405" y="30" class="bn b s2" text-anchor="middle">পরিমাণগত: কতটুকু আছে?</text>
<path d="M55 100 V148 A15 15 0 0 0 85 148 V100 Z" class="nostroke s1" style="fill:#8fc3ee"/>
<path d="M55 58 V148 A15 15 0 0 0 85 148 V58" class="s1"/>
<line x1="51" y1="58" x2="89" y2="58" class="s1"/>
<path d="M120 100 V148 A15 15 0 0 0 150 148 V100 Z" class="nostroke s1" style="fill:#f7dc6f"/>
<path d="M120 58 V148 A15 15 0 0 0 150 148 V58" class="s1"/>
<line x1="116" y1="58" x2="154" y2="58" class="s1"/>
<path d="M185 100 V148 A15 15 0 0 0 215 148 V100 Z" class="nostroke s1" style="fill:#f4a8a8"/>
<path d="M185 58 V148 A15 15 0 0 0 215 148 V58" class="s1"/>
<line x1="181" y1="58" x2="219" y2="58" class="s1"/>
<text x="135" y="192" class="bn small s1" text-anchor="middle">রং, গন্ধ, বিক্রিয়া দেখে শনাক্ত</text>
<path d="M375 126 L405 84 L435 126 Z" class="s2" style="fill:#8fc3ee;stroke:#2b6cb0"/>
<rect x="345.0" y="138" width="120" height="30" rx="5" class="fillGray s2"/>
<rect x="353.0" y="145" width="104" height="17" rx="2" class="fillW s2"/>
<text x="405" y="158" class="num b small s2" text-anchor="middle">249.5 g</text>
<line x1="405" y1="138" x2="405" y2="130" class="s2"/>
<rect x="351.0" y="126" width="108" height="5" rx="2" class="fillGray s2"/>
<text x="405" y="192" class="bn small s2" text-anchor="middle">ওজন করে হিসাব (মোল এককে)</text>
</svg>
:::

::: compare গুণগত বনাম পরিমাণগত বিশ্লেষণ
| বৈশিষ্ট্য | গুণগত বিশ্লেষণ | পরিমাণগত বিশ্লেষণ |
|---|---|---|
| মূল প্রশ্ন | পদার্থটি কী? | পদার্থটি কতটুকু? |
| কাজ | পদার্থ ও তার ধর্ম শনাক্ত করা | পদার্থের পরিমাণ নির্ণয় করা |
| ফল প্রকাশ | নাম বা ধর্ম দিয়ে | সংখ্যা ও একক দিয়ে |
| হিসাব-নিকাশ | মুখ্য নয় | অপরিহার্য |
| উদাহরণ | নীল কেলাসটি তুঁতে কি না তা জানা | তুঁতের মধ্যে কেলাস পানি শতকরা কত তা জানা |
:::

::: formula রাসায়নিক গণনা (Chemical Counting)
পরিমাণগত বিশ্লেষণে যেসব হিসাব-নিকাশ করতে হয়, সেগুলোকে একত্রে **রাসায়নিক গণনা** বলে। এতে পদার্থের পরিমাণ অনেক সময় **মোল** এককে প্রকাশ করা হয়।
:::

### মোল (Mole)

::: concept মোল হলো রসায়নের "ডজন"
দোকানে ডিম কেনো ডজনে, খাতা গোনো শতকে। "এক ডজন" শুনলেই বোঝো $12$টি, জিনিসটা ডিম হোক বা কলা। পরমাণু-অণু এত ছোট যে ডজন বা হাজারে কুলায় না; তাই রসায়নে নেওয়া হয় বিশাল এক থোক, যার নাম **মোল**। অর্থাৎ মোল হলো রাসায়নিক পদার্থ পরিমাপের একক। এক মোল মানে $6.023\times10^{23}$টি, কণাটি যা-ই হোক।
:::

::: fig চিত্র: গোনার একক: প্রতিটি বিন্দু একটি $\mathrm{O_2}$ অণু; জিনিস একই, শুধু সংখ্যা আলাদা
<svg viewBox="0 0 540 192" width="520" class="anim">
<rect x="4" y="6" width="127" height="180" rx="8" class="fillA sA s1"/>
<text x="67.5" y="150" class="bn b s1" text-anchor="middle">1 ডজন</text>
<text x="67.5" y="173" class="bn s1" text-anchor="middle">= 12টি</text>
<circle cx="31.5" cy="42" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="55.5" cy="42" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="79.5" cy="42" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="103.5" cy="42" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="31.5" cy="66" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="55.5" cy="66" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="79.5" cy="66" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="103.5" cy="66" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="31.5" cy="90" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="55.5" cy="90" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="79.5" cy="90" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<circle cx="103.5" cy="90" r="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<rect x="139" y="6" width="127" height="180" rx="8" class="fillC sC s2"/>
<text x="202.5" y="150" class="bn b s2" text-anchor="middle">1 শতক</text>
<text x="202.5" y="173" class="bn s2" text-anchor="middle">= 100টি</text>
<circle cx="162.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="26" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="35" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="44" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="53" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="62" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="71" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="80" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="89" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="98" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="162.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="171.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="180.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="189.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="198.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="207.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="216.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="225.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="234.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<circle cx="243.0" cy="107" r="3.4" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:.6"/>
<rect x="274" y="6" width="127" height="180" rx="8" class="fillY sG s3"/>
<text x="337.5" y="150" class="bn b s3" text-anchor="middle">1 হাজার</text>
<text x="337.5" y="173" class="bn s3" text-anchor="middle">= 1000টি</text>
<path d="M282.5 20.0 h1.7M285.3 20.0 h1.7M288.1 20.0 h1.7M290.9 20.0 h1.7M293.7 20.0 h1.7M296.5 20.0 h1.7M299.3 20.0 h1.7M302.1 20.0 h1.7M304.9 20.0 h1.7M307.7 20.0 h1.7M310.5 20.0 h1.7M313.3 20.0 h1.7M316.1 20.0 h1.7M318.9 20.0 h1.7M321.7 20.0 h1.7M324.5 20.0 h1.7M327.3 20.0 h1.7M330.1 20.0 h1.7M332.9 20.0 h1.7M335.7 20.0 h1.7M338.5 20.0 h1.7M341.3 20.0 h1.7M344.1 20.0 h1.7M346.9 20.0 h1.7M349.7 20.0 h1.7M352.5 20.0 h1.7M355.3 20.0 h1.7M358.1 20.0 h1.7M360.9 20.0 h1.7M363.7 20.0 h1.7M366.5 20.0 h1.7M369.3 20.0 h1.7M372.1 20.0 h1.7M374.9 20.0 h1.7M377.7 20.0 h1.7M380.5 20.0 h1.7M383.3 20.0 h1.7M386.1 20.0 h1.7M388.9 20.0 h1.7M391.7 20.0 h1.7M282.5 24.4 h1.7M285.3 24.4 h1.7M288.1 24.4 h1.7M290.9 24.4 h1.7M293.7 24.4 h1.7M296.5 24.4 h1.7M299.3 24.4 h1.7M302.1 24.4 h1.7M304.9 24.4 h1.7M307.7 24.4 h1.7M310.5 24.4 h1.7M313.3 24.4 h1.7M316.1 24.4 h1.7M318.9 24.4 h1.7M321.7 24.4 h1.7M324.5 24.4 h1.7M327.3 24.4 h1.7M330.1 24.4 h1.7M332.9 24.4 h1.7M335.7 24.4 h1.7M338.5 24.4 h1.7M341.3 24.4 h1.7M344.1 24.4 h1.7M346.9 24.4 h1.7M349.7 24.4 h1.7M352.5 24.4 h1.7M355.3 24.4 h1.7M358.1 24.4 h1.7M360.9 24.4 h1.7M363.7 24.4 h1.7M366.5 24.4 h1.7M369.3 24.4 h1.7M372.1 24.4 h1.7M374.9 24.4 h1.7M377.7 24.4 h1.7M380.5 24.4 h1.7M383.3 24.4 h1.7M386.1 24.4 h1.7M388.9 24.4 h1.7M391.7 24.4 h1.7M282.5 28.8 h1.7M285.3 28.8 h1.7M288.1 28.8 h1.7M290.9 28.8 h1.7M293.7 28.8 h1.7M296.5 28.8 h1.7M299.3 28.8 h1.7M302.1 28.8 h1.7M304.9 28.8 h1.7M307.7 28.8 h1.7M310.5 28.8 h1.7M313.3 28.8 h1.7M316.1 28.8 h1.7M318.9 28.8 h1.7M321.7 28.8 h1.7M324.5 28.8 h1.7M327.3 28.8 h1.7M330.1 28.8 h1.7M332.9 28.8 h1.7M335.7 28.8 h1.7M338.5 28.8 h1.7M341.3 28.8 h1.7M344.1 28.8 h1.7M346.9 28.8 h1.7M349.7 28.8 h1.7M352.5 28.8 h1.7M355.3 28.8 h1.7M358.1 28.8 h1.7M360.9 28.8 h1.7M363.7 28.8 h1.7M366.5 28.8 h1.7M369.3 28.8 h1.7M372.1 28.8 h1.7M374.9 28.8 h1.7M377.7 28.8 h1.7M380.5 28.8 h1.7M383.3 28.8 h1.7M386.1 28.8 h1.7M388.9 28.8 h1.7M391.7 28.8 h1.7M282.5 33.2 h1.7M285.3 33.2 h1.7M288.1 33.2 h1.7M290.9 33.2 h1.7M293.7 33.2 h1.7M296.5 33.2 h1.7M299.3 33.2 h1.7M302.1 33.2 h1.7M304.9 33.2 h1.7M307.7 33.2 h1.7M310.5 33.2 h1.7M313.3 33.2 h1.7M316.1 33.2 h1.7M318.9 33.2 h1.7M321.7 33.2 h1.7M324.5 33.2 h1.7M327.3 33.2 h1.7M330.1 33.2 h1.7M332.9 33.2 h1.7M335.7 33.2 h1.7M338.5 33.2 h1.7M341.3 33.2 h1.7M344.1 33.2 h1.7M346.9 33.2 h1.7M349.7 33.2 h1.7M352.5 33.2 h1.7M355.3 33.2 h1.7M358.1 33.2 h1.7M360.9 33.2 h1.7M363.7 33.2 h1.7M366.5 33.2 h1.7M369.3 33.2 h1.7M372.1 33.2 h1.7M374.9 33.2 h1.7M377.7 33.2 h1.7M380.5 33.2 h1.7M383.3 33.2 h1.7M386.1 33.2 h1.7M388.9 33.2 h1.7M391.7 33.2 h1.7M282.5 37.6 h1.7M285.3 37.6 h1.7M288.1 37.6 h1.7M290.9 37.6 h1.7M293.7 37.6 h1.7M296.5 37.6 h1.7M299.3 37.6 h1.7M302.1 37.6 h1.7M304.9 37.6 h1.7M307.7 37.6 h1.7M310.5 37.6 h1.7M313.3 37.6 h1.7M316.1 37.6 h1.7M318.9 37.6 h1.7M321.7 37.6 h1.7M324.5 37.6 h1.7M327.3 37.6 h1.7M330.1 37.6 h1.7M332.9 37.6 h1.7M335.7 37.6 h1.7M338.5 37.6 h1.7M341.3 37.6 h1.7M344.1 37.6 h1.7M346.9 37.6 h1.7M349.7 37.6 h1.7M352.5 37.6 h1.7M355.3 37.6 h1.7M358.1 37.6 h1.7M360.9 37.6 h1.7M363.7 37.6 h1.7M366.5 37.6 h1.7M369.3 37.6 h1.7M372.1 37.6 h1.7M374.9 37.6 h1.7M377.7 37.6 h1.7M380.5 37.6 h1.7M383.3 37.6 h1.7M386.1 37.6 h1.7M388.9 37.6 h1.7M391.7 37.6 h1.7M282.5 42.0 h1.7M285.3 42.0 h1.7M288.1 42.0 h1.7M290.9 42.0 h1.7M293.7 42.0 h1.7M296.5 42.0 h1.7M299.3 42.0 h1.7M302.1 42.0 h1.7M304.9 42.0 h1.7M307.7 42.0 h1.7M310.5 42.0 h1.7M313.3 42.0 h1.7M316.1 42.0 h1.7M318.9 42.0 h1.7M321.7 42.0 h1.7M324.5 42.0 h1.7M327.3 42.0 h1.7M330.1 42.0 h1.7M332.9 42.0 h1.7M335.7 42.0 h1.7M338.5 42.0 h1.7M341.3 42.0 h1.7M344.1 42.0 h1.7M346.9 42.0 h1.7M349.7 42.0 h1.7M352.5 42.0 h1.7M355.3 42.0 h1.7M358.1 42.0 h1.7M360.9 42.0 h1.7M363.7 42.0 h1.7M366.5 42.0 h1.7M369.3 42.0 h1.7M372.1 42.0 h1.7M374.9 42.0 h1.7M377.7 42.0 h1.7M380.5 42.0 h1.7M383.3 42.0 h1.7M386.1 42.0 h1.7M388.9 42.0 h1.7M391.7 42.0 h1.7M282.5 46.4 h1.7M285.3 46.4 h1.7M288.1 46.4 h1.7M290.9 46.4 h1.7M293.7 46.4 h1.7M296.5 46.4 h1.7M299.3 46.4 h1.7M302.1 46.4 h1.7M304.9 46.4 h1.7M307.7 46.4 h1.7M310.5 46.4 h1.7M313.3 46.4 h1.7M316.1 46.4 h1.7M318.9 46.4 h1.7M321.7 46.4 h1.7M324.5 46.4 h1.7M327.3 46.4 h1.7M330.1 46.4 h1.7M332.9 46.4 h1.7M335.7 46.4 h1.7M338.5 46.4 h1.7M341.3 46.4 h1.7M344.1 46.4 h1.7M346.9 46.4 h1.7M349.7 46.4 h1.7M352.5 46.4 h1.7M355.3 46.4 h1.7M358.1 46.4 h1.7M360.9 46.4 h1.7M363.7 46.4 h1.7M366.5 46.4 h1.7M369.3 46.4 h1.7M372.1 46.4 h1.7M374.9 46.4 h1.7M377.7 46.4 h1.7M380.5 46.4 h1.7M383.3 46.4 h1.7M386.1 46.4 h1.7M388.9 46.4 h1.7M391.7 46.4 h1.7M282.5 50.8 h1.7M285.3 50.8 h1.7M288.1 50.8 h1.7M290.9 50.8 h1.7M293.7 50.8 h1.7M296.5 50.8 h1.7M299.3 50.8 h1.7M302.1 50.8 h1.7M304.9 50.8 h1.7M307.7 50.8 h1.7M310.5 50.8 h1.7M313.3 50.8 h1.7M316.1 50.8 h1.7M318.9 50.8 h1.7M321.7 50.8 h1.7M324.5 50.8 h1.7M327.3 50.8 h1.7M330.1 50.8 h1.7M332.9 50.8 h1.7M335.7 50.8 h1.7M338.5 50.8 h1.7M341.3 50.8 h1.7M344.1 50.8 h1.7M346.9 50.8 h1.7M349.7 50.8 h1.7M352.5 50.8 h1.7M355.3 50.8 h1.7M358.1 50.8 h1.7M360.9 50.8 h1.7M363.7 50.8 h1.7M366.5 50.8 h1.7M369.3 50.8 h1.7M372.1 50.8 h1.7M374.9 50.8 h1.7M377.7 50.8 h1.7M380.5 50.8 h1.7M383.3 50.8 h1.7M386.1 50.8 h1.7M388.9 50.8 h1.7M391.7 50.8 h1.7M282.5 55.2 h1.7M285.3 55.2 h1.7M288.1 55.2 h1.7M290.9 55.2 h1.7M293.7 55.2 h1.7M296.5 55.2 h1.7M299.3 55.2 h1.7M302.1 55.2 h1.7M304.9 55.2 h1.7M307.7 55.2 h1.7M310.5 55.2 h1.7M313.3 55.2 h1.7M316.1 55.2 h1.7M318.9 55.2 h1.7M321.7 55.2 h1.7M324.5 55.2 h1.7M327.3 55.2 h1.7M330.1 55.2 h1.7M332.9 55.2 h1.7M335.7 55.2 h1.7M338.5 55.2 h1.7M341.3 55.2 h1.7M344.1 55.2 h1.7M346.9 55.2 h1.7M349.7 55.2 h1.7M352.5 55.2 h1.7M355.3 55.2 h1.7M358.1 55.2 h1.7M360.9 55.2 h1.7M363.7 55.2 h1.7M366.5 55.2 h1.7M369.3 55.2 h1.7M372.1 55.2 h1.7M374.9 55.2 h1.7M377.7 55.2 h1.7M380.5 55.2 h1.7M383.3 55.2 h1.7M386.1 55.2 h1.7M388.9 55.2 h1.7M391.7 55.2 h1.7M282.5 59.6 h1.7M285.3 59.6 h1.7M288.1 59.6 h1.7M290.9 59.6 h1.7M293.7 59.6 h1.7M296.5 59.6 h1.7M299.3 59.6 h1.7M302.1 59.6 h1.7M304.9 59.6 h1.7M307.7 59.6 h1.7M310.5 59.6 h1.7M313.3 59.6 h1.7M316.1 59.6 h1.7M318.9 59.6 h1.7M321.7 59.6 h1.7M324.5 59.6 h1.7M327.3 59.6 h1.7M330.1 59.6 h1.7M332.9 59.6 h1.7M335.7 59.6 h1.7M338.5 59.6 h1.7M341.3 59.6 h1.7M344.1 59.6 h1.7M346.9 59.6 h1.7M349.7 59.6 h1.7M352.5 59.6 h1.7M355.3 59.6 h1.7M358.1 59.6 h1.7M360.9 59.6 h1.7M363.7 59.6 h1.7M366.5 59.6 h1.7M369.3 59.6 h1.7M372.1 59.6 h1.7M374.9 59.6 h1.7M377.7 59.6 h1.7M380.5 59.6 h1.7M383.3 59.6 h1.7M386.1 59.6 h1.7M388.9 59.6 h1.7M391.7 59.6 h1.7M282.5 64.0 h1.7M285.3 64.0 h1.7M288.1 64.0 h1.7M290.9 64.0 h1.7M293.7 64.0 h1.7M296.5 64.0 h1.7M299.3 64.0 h1.7M302.1 64.0 h1.7M304.9 64.0 h1.7M307.7 64.0 h1.7M310.5 64.0 h1.7M313.3 64.0 h1.7M316.1 64.0 h1.7M318.9 64.0 h1.7M321.7 64.0 h1.7M324.5 64.0 h1.7M327.3 64.0 h1.7M330.1 64.0 h1.7M332.9 64.0 h1.7M335.7 64.0 h1.7M338.5 64.0 h1.7M341.3 64.0 h1.7M344.1 64.0 h1.7M346.9 64.0 h1.7M349.7 64.0 h1.7M352.5 64.0 h1.7M355.3 64.0 h1.7M358.1 64.0 h1.7M360.9 64.0 h1.7M363.7 64.0 h1.7M366.5 64.0 h1.7M369.3 64.0 h1.7M372.1 64.0 h1.7M374.9 64.0 h1.7M377.7 64.0 h1.7M380.5 64.0 h1.7M383.3 64.0 h1.7M386.1 64.0 h1.7M388.9 64.0 h1.7M391.7 64.0 h1.7M282.5 68.4 h1.7M285.3 68.4 h1.7M288.1 68.4 h1.7M290.9 68.4 h1.7M293.7 68.4 h1.7M296.5 68.4 h1.7M299.3 68.4 h1.7M302.1 68.4 h1.7M304.9 68.4 h1.7M307.7 68.4 h1.7M310.5 68.4 h1.7M313.3 68.4 h1.7M316.1 68.4 h1.7M318.9 68.4 h1.7M321.7 68.4 h1.7M324.5 68.4 h1.7M327.3 68.4 h1.7M330.1 68.4 h1.7M332.9 68.4 h1.7M335.7 68.4 h1.7M338.5 68.4 h1.7M341.3 68.4 h1.7M344.1 68.4 h1.7M346.9 68.4 h1.7M349.7 68.4 h1.7M352.5 68.4 h1.7M355.3 68.4 h1.7M358.1 68.4 h1.7M360.9 68.4 h1.7M363.7 68.4 h1.7M366.5 68.4 h1.7M369.3 68.4 h1.7M372.1 68.4 h1.7M374.9 68.4 h1.7M377.7 68.4 h1.7M380.5 68.4 h1.7M383.3 68.4 h1.7M386.1 68.4 h1.7M388.9 68.4 h1.7M391.7 68.4 h1.7M282.5 72.8 h1.7M285.3 72.8 h1.7M288.1 72.8 h1.7M290.9 72.8 h1.7M293.7 72.8 h1.7M296.5 72.8 h1.7M299.3 72.8 h1.7M302.1 72.8 h1.7M304.9 72.8 h1.7M307.7 72.8 h1.7M310.5 72.8 h1.7M313.3 72.8 h1.7M316.1 72.8 h1.7M318.9 72.8 h1.7M321.7 72.8 h1.7M324.5 72.8 h1.7M327.3 72.8 h1.7M330.1 72.8 h1.7M332.9 72.8 h1.7M335.7 72.8 h1.7M338.5 72.8 h1.7M341.3 72.8 h1.7M344.1 72.8 h1.7M346.9 72.8 h1.7M349.7 72.8 h1.7M352.5 72.8 h1.7M355.3 72.8 h1.7M358.1 72.8 h1.7M360.9 72.8 h1.7M363.7 72.8 h1.7M366.5 72.8 h1.7M369.3 72.8 h1.7M372.1 72.8 h1.7M374.9 72.8 h1.7M377.7 72.8 h1.7M380.5 72.8 h1.7M383.3 72.8 h1.7M386.1 72.8 h1.7M388.9 72.8 h1.7M391.7 72.8 h1.7M282.5 77.2 h1.7M285.3 77.2 h1.7M288.1 77.2 h1.7M290.9 77.2 h1.7M293.7 77.2 h1.7M296.5 77.2 h1.7M299.3 77.2 h1.7M302.1 77.2 h1.7M304.9 77.2 h1.7M307.7 77.2 h1.7M310.5 77.2 h1.7M313.3 77.2 h1.7M316.1 77.2 h1.7M318.9 77.2 h1.7M321.7 77.2 h1.7M324.5 77.2 h1.7M327.3 77.2 h1.7M330.1 77.2 h1.7M332.9 77.2 h1.7M335.7 77.2 h1.7M338.5 77.2 h1.7M341.3 77.2 h1.7M344.1 77.2 h1.7M346.9 77.2 h1.7M349.7 77.2 h1.7M352.5 77.2 h1.7M355.3 77.2 h1.7M358.1 77.2 h1.7M360.9 77.2 h1.7M363.7 77.2 h1.7M366.5 77.2 h1.7M369.3 77.2 h1.7M372.1 77.2 h1.7M374.9 77.2 h1.7M377.7 77.2 h1.7M380.5 77.2 h1.7M383.3 77.2 h1.7M386.1 77.2 h1.7M388.9 77.2 h1.7M391.7 77.2 h1.7M282.5 81.6 h1.7M285.3 81.6 h1.7M288.1 81.6 h1.7M290.9 81.6 h1.7M293.7 81.6 h1.7M296.5 81.6 h1.7M299.3 81.6 h1.7M302.1 81.6 h1.7M304.9 81.6 h1.7M307.7 81.6 h1.7M310.5 81.6 h1.7M313.3 81.6 h1.7M316.1 81.6 h1.7M318.9 81.6 h1.7M321.7 81.6 h1.7M324.5 81.6 h1.7M327.3 81.6 h1.7M330.1 81.6 h1.7M332.9 81.6 h1.7M335.7 81.6 h1.7M338.5 81.6 h1.7M341.3 81.6 h1.7M344.1 81.6 h1.7M346.9 81.6 h1.7M349.7 81.6 h1.7M352.5 81.6 h1.7M355.3 81.6 h1.7M358.1 81.6 h1.7M360.9 81.6 h1.7M363.7 81.6 h1.7M366.5 81.6 h1.7M369.3 81.6 h1.7M372.1 81.6 h1.7M374.9 81.6 h1.7M377.7 81.6 h1.7M380.5 81.6 h1.7M383.3 81.6 h1.7M386.1 81.6 h1.7M388.9 81.6 h1.7M391.7 81.6 h1.7M282.5 86.0 h1.7M285.3 86.0 h1.7M288.1 86.0 h1.7M290.9 86.0 h1.7M293.7 86.0 h1.7M296.5 86.0 h1.7M299.3 86.0 h1.7M302.1 86.0 h1.7M304.9 86.0 h1.7M307.7 86.0 h1.7M310.5 86.0 h1.7M313.3 86.0 h1.7M316.1 86.0 h1.7M318.9 86.0 h1.7M321.7 86.0 h1.7M324.5 86.0 h1.7M327.3 86.0 h1.7M330.1 86.0 h1.7M332.9 86.0 h1.7M335.7 86.0 h1.7M338.5 86.0 h1.7M341.3 86.0 h1.7M344.1 86.0 h1.7M346.9 86.0 h1.7M349.7 86.0 h1.7M352.5 86.0 h1.7M355.3 86.0 h1.7M358.1 86.0 h1.7M360.9 86.0 h1.7M363.7 86.0 h1.7M366.5 86.0 h1.7M369.3 86.0 h1.7M372.1 86.0 h1.7M374.9 86.0 h1.7M377.7 86.0 h1.7M380.5 86.0 h1.7M383.3 86.0 h1.7M386.1 86.0 h1.7M388.9 86.0 h1.7M391.7 86.0 h1.7M282.5 90.4 h1.7M285.3 90.4 h1.7M288.1 90.4 h1.7M290.9 90.4 h1.7M293.7 90.4 h1.7M296.5 90.4 h1.7M299.3 90.4 h1.7M302.1 90.4 h1.7M304.9 90.4 h1.7M307.7 90.4 h1.7M310.5 90.4 h1.7M313.3 90.4 h1.7M316.1 90.4 h1.7M318.9 90.4 h1.7M321.7 90.4 h1.7M324.5 90.4 h1.7M327.3 90.4 h1.7M330.1 90.4 h1.7M332.9 90.4 h1.7M335.7 90.4 h1.7M338.5 90.4 h1.7M341.3 90.4 h1.7M344.1 90.4 h1.7M346.9 90.4 h1.7M349.7 90.4 h1.7M352.5 90.4 h1.7M355.3 90.4 h1.7M358.1 90.4 h1.7M360.9 90.4 h1.7M363.7 90.4 h1.7M366.5 90.4 h1.7M369.3 90.4 h1.7M372.1 90.4 h1.7M374.9 90.4 h1.7M377.7 90.4 h1.7M380.5 90.4 h1.7M383.3 90.4 h1.7M386.1 90.4 h1.7M388.9 90.4 h1.7M391.7 90.4 h1.7M282.5 94.8 h1.7M285.3 94.8 h1.7M288.1 94.8 h1.7M290.9 94.8 h1.7M293.7 94.8 h1.7M296.5 94.8 h1.7M299.3 94.8 h1.7M302.1 94.8 h1.7M304.9 94.8 h1.7M307.7 94.8 h1.7M310.5 94.8 h1.7M313.3 94.8 h1.7M316.1 94.8 h1.7M318.9 94.8 h1.7M321.7 94.8 h1.7M324.5 94.8 h1.7M327.3 94.8 h1.7M330.1 94.8 h1.7M332.9 94.8 h1.7M335.7 94.8 h1.7M338.5 94.8 h1.7M341.3 94.8 h1.7M344.1 94.8 h1.7M346.9 94.8 h1.7M349.7 94.8 h1.7M352.5 94.8 h1.7M355.3 94.8 h1.7M358.1 94.8 h1.7M360.9 94.8 h1.7M363.7 94.8 h1.7M366.5 94.8 h1.7M369.3 94.8 h1.7M372.1 94.8 h1.7M374.9 94.8 h1.7M377.7 94.8 h1.7M380.5 94.8 h1.7M383.3 94.8 h1.7M386.1 94.8 h1.7M388.9 94.8 h1.7M391.7 94.8 h1.7M282.5 99.2 h1.7M285.3 99.2 h1.7M288.1 99.2 h1.7M290.9 99.2 h1.7M293.7 99.2 h1.7M296.5 99.2 h1.7M299.3 99.2 h1.7M302.1 99.2 h1.7M304.9 99.2 h1.7M307.7 99.2 h1.7M310.5 99.2 h1.7M313.3 99.2 h1.7M316.1 99.2 h1.7M318.9 99.2 h1.7M321.7 99.2 h1.7M324.5 99.2 h1.7M327.3 99.2 h1.7M330.1 99.2 h1.7M332.9 99.2 h1.7M335.7 99.2 h1.7M338.5 99.2 h1.7M341.3 99.2 h1.7M344.1 99.2 h1.7M346.9 99.2 h1.7M349.7 99.2 h1.7M352.5 99.2 h1.7M355.3 99.2 h1.7M358.1 99.2 h1.7M360.9 99.2 h1.7M363.7 99.2 h1.7M366.5 99.2 h1.7M369.3 99.2 h1.7M372.1 99.2 h1.7M374.9 99.2 h1.7M377.7 99.2 h1.7M380.5 99.2 h1.7M383.3 99.2 h1.7M386.1 99.2 h1.7M388.9 99.2 h1.7M391.7 99.2 h1.7M282.5 103.6 h1.7M285.3 103.6 h1.7M288.1 103.6 h1.7M290.9 103.6 h1.7M293.7 103.6 h1.7M296.5 103.6 h1.7M299.3 103.6 h1.7M302.1 103.6 h1.7M304.9 103.6 h1.7M307.7 103.6 h1.7M310.5 103.6 h1.7M313.3 103.6 h1.7M316.1 103.6 h1.7M318.9 103.6 h1.7M321.7 103.6 h1.7M324.5 103.6 h1.7M327.3 103.6 h1.7M330.1 103.6 h1.7M332.9 103.6 h1.7M335.7 103.6 h1.7M338.5 103.6 h1.7M341.3 103.6 h1.7M344.1 103.6 h1.7M346.9 103.6 h1.7M349.7 103.6 h1.7M352.5 103.6 h1.7M355.3 103.6 h1.7M358.1 103.6 h1.7M360.9 103.6 h1.7M363.7 103.6 h1.7M366.5 103.6 h1.7M369.3 103.6 h1.7M372.1 103.6 h1.7M374.9 103.6 h1.7M377.7 103.6 h1.7M380.5 103.6 h1.7M383.3 103.6 h1.7M386.1 103.6 h1.7M388.9 103.6 h1.7M391.7 103.6 h1.7M282.5 108.0 h1.7M285.3 108.0 h1.7M288.1 108.0 h1.7M290.9 108.0 h1.7M293.7 108.0 h1.7M296.5 108.0 h1.7M299.3 108.0 h1.7M302.1 108.0 h1.7M304.9 108.0 h1.7M307.7 108.0 h1.7M310.5 108.0 h1.7M313.3 108.0 h1.7M316.1 108.0 h1.7M318.9 108.0 h1.7M321.7 108.0 h1.7M324.5 108.0 h1.7M327.3 108.0 h1.7M330.1 108.0 h1.7M332.9 108.0 h1.7M335.7 108.0 h1.7M338.5 108.0 h1.7M341.3 108.0 h1.7M344.1 108.0 h1.7M346.9 108.0 h1.7M349.7 108.0 h1.7M352.5 108.0 h1.7M355.3 108.0 h1.7M358.1 108.0 h1.7M360.9 108.0 h1.7M363.7 108.0 h1.7M366.5 108.0 h1.7M369.3 108.0 h1.7M372.1 108.0 h1.7M374.9 108.0 h1.7M377.7 108.0 h1.7M380.5 108.0 h1.7M383.3 108.0 h1.7M386.1 108.0 h1.7M388.9 108.0 h1.7M391.7 108.0 h1.7M282.5 112.4 h1.7M285.3 112.4 h1.7M288.1 112.4 h1.7M290.9 112.4 h1.7M293.7 112.4 h1.7M296.5 112.4 h1.7M299.3 112.4 h1.7M302.1 112.4 h1.7M304.9 112.4 h1.7M307.7 112.4 h1.7M310.5 112.4 h1.7M313.3 112.4 h1.7M316.1 112.4 h1.7M318.9 112.4 h1.7M321.7 112.4 h1.7M324.5 112.4 h1.7M327.3 112.4 h1.7M330.1 112.4 h1.7M332.9 112.4 h1.7M335.7 112.4 h1.7M338.5 112.4 h1.7M341.3 112.4 h1.7M344.1 112.4 h1.7M346.9 112.4 h1.7M349.7 112.4 h1.7M352.5 112.4 h1.7M355.3 112.4 h1.7M358.1 112.4 h1.7M360.9 112.4 h1.7M363.7 112.4 h1.7M366.5 112.4 h1.7M369.3 112.4 h1.7M372.1 112.4 h1.7M374.9 112.4 h1.7M377.7 112.4 h1.7M380.5 112.4 h1.7M383.3 112.4 h1.7M386.1 112.4 h1.7M388.9 112.4 h1.7M391.7 112.4 h1.7M282.5 116.8 h1.7M285.3 116.8 h1.7M288.1 116.8 h1.7M290.9 116.8 h1.7M293.7 116.8 h1.7M296.5 116.8 h1.7M299.3 116.8 h1.7M302.1 116.8 h1.7M304.9 116.8 h1.7M307.7 116.8 h1.7M310.5 116.8 h1.7M313.3 116.8 h1.7M316.1 116.8 h1.7M318.9 116.8 h1.7M321.7 116.8 h1.7M324.5 116.8 h1.7M327.3 116.8 h1.7M330.1 116.8 h1.7M332.9 116.8 h1.7M335.7 116.8 h1.7M338.5 116.8 h1.7M341.3 116.8 h1.7M344.1 116.8 h1.7M346.9 116.8 h1.7M349.7 116.8 h1.7M352.5 116.8 h1.7M355.3 116.8 h1.7M358.1 116.8 h1.7M360.9 116.8 h1.7M363.7 116.8 h1.7M366.5 116.8 h1.7M369.3 116.8 h1.7M372.1 116.8 h1.7M374.9 116.8 h1.7M377.7 116.8 h1.7M380.5 116.8 h1.7M383.3 116.8 h1.7M386.1 116.8 h1.7M388.9 116.8 h1.7M391.7 116.8 h1.7M282.5 121.2 h1.7M285.3 121.2 h1.7M288.1 121.2 h1.7M290.9 121.2 h1.7M293.7 121.2 h1.7M296.5 121.2 h1.7M299.3 121.2 h1.7M302.1 121.2 h1.7M304.9 121.2 h1.7M307.7 121.2 h1.7M310.5 121.2 h1.7M313.3 121.2 h1.7M316.1 121.2 h1.7M318.9 121.2 h1.7M321.7 121.2 h1.7M324.5 121.2 h1.7M327.3 121.2 h1.7M330.1 121.2 h1.7M332.9 121.2 h1.7M335.7 121.2 h1.7M338.5 121.2 h1.7M341.3 121.2 h1.7M344.1 121.2 h1.7M346.9 121.2 h1.7M349.7 121.2 h1.7M352.5 121.2 h1.7M355.3 121.2 h1.7M358.1 121.2 h1.7M360.9 121.2 h1.7M363.7 121.2 h1.7M366.5 121.2 h1.7M369.3 121.2 h1.7M372.1 121.2 h1.7M374.9 121.2 h1.7M377.7 121.2 h1.7M380.5 121.2 h1.7M383.3 121.2 h1.7M386.1 121.2 h1.7M388.9 121.2 h1.7M391.7 121.2 h1.7M282.5 125.6 h1.7M285.3 125.6 h1.7M288.1 125.6 h1.7M290.9 125.6 h1.7M293.7 125.6 h1.7M296.5 125.6 h1.7M299.3 125.6 h1.7M302.1 125.6 h1.7M304.9 125.6 h1.7M307.7 125.6 h1.7M310.5 125.6 h1.7M313.3 125.6 h1.7M316.1 125.6 h1.7M318.9 125.6 h1.7M321.7 125.6 h1.7M324.5 125.6 h1.7M327.3 125.6 h1.7M330.1 125.6 h1.7M332.9 125.6 h1.7M335.7 125.6 h1.7M338.5 125.6 h1.7M341.3 125.6 h1.7M344.1 125.6 h1.7M346.9 125.6 h1.7M349.7 125.6 h1.7M352.5 125.6 h1.7M355.3 125.6 h1.7M358.1 125.6 h1.7M360.9 125.6 h1.7M363.7 125.6 h1.7M366.5 125.6 h1.7M369.3 125.6 h1.7M372.1 125.6 h1.7M374.9 125.6 h1.7M377.7 125.6 h1.7M380.5 125.6 h1.7M383.3 125.6 h1.7M386.1 125.6 h1.7M388.9 125.6 h1.7M391.7 125.6 h1.7" class="s3" style="stroke:#b54848;stroke-width:2;stroke-linecap:butt;fill:none"/>
<rect x="409" y="6" width="127" height="180" rx="8" class="fillD sD s4"/>
<text x="472.5" y="150" class="bn b s4" text-anchor="middle">1 মোল</text>
<text x="472.5" y="173" class="bn s4" text-anchor="middle">= 6.023×10<tspan dy="-5" font-size="72%">23</tspan><tspan dy="5">টি</tspan></text>
<rect x="422.5" y="20" width="100" height="100" rx="6" class="s4" style="fill:#e58b8b;stroke:#b54848"/>
<text x="472.5" y="64" class="bn small s4" text-anchor="middle">এত বেশি যে</text>
<text x="472.5" y="84" class="bn small s4" text-anchor="middle">আঁকা অসম্ভব!</text>
</svg>
:::

সংখ্যাটি কত বড়? $6.023\times10^{23}$ লিখতে $6023$ এর পরে আরও $20$টি শূন্য বসাতে হয়।

::: formula অ্যাভোগেড্রোর সংখ্যা (Avogadro's Number)
$1$ মোল পদার্থে যত সংখ্যক কণা (পরমাণু, অণু বা আয়ন) থাকে, সেই সংখ্যাটি অর্থাৎ $6.023\times10^{23}$ কে **অ্যাভোগেড্রোর সংখ্যা** বলে।
:::

::: fig চিত্র: কণা যা-ই হোক, $1$ মোলে সংখ্যা একই (প্রতীকী ছবি: মাত্র কয়েকটি কণা আঁকা)
<svg viewBox="0 0 540 208" width="520" class="anim">
<rect x="6" y="6" width="168" height="196" rx="8" class="fillGray sN s1"/>
<text x="90" y="30" class="bn b s1" text-anchor="middle">1 মোল C পরমাণু</text>
<rect x="32" y="44" width="116" height="100" rx="10" class="fillW s1"/>
<circle cx="58.0" cy="66.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="90.0" cy="66.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="122.0" cy="66.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="58.0" cy="94.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="90.0" cy="94.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="122.0" cy="94.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="58.0" cy="122.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="90.0" cy="122.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<circle cx="122.0" cy="122.0" r="11" class="s1" style="fill:#a9b2bd;stroke:#4b5563;stroke-width:1.1"/>
<text x="90" y="166" class="bn b s1" text-anchor="middle">6.023×10<tspan dy="-5" font-size="72%">23</tspan><tspan dy="5">টি</tspan></text>
<text x="90" y="188" class="bn s1" text-anchor="middle">পরমাণু</text>
<rect x="186" y="6" width="168" height="196" rx="8" class="fillA sA s2"/>
<text x="270" y="30" class="bn b s2" text-anchor="middle">1 মোল H<tspan dy="4" font-size="72%">2</tspan><tspan dy="-4">O অণু</tspan></text>
<rect x="212" y="44" width="116" height="100" rx="10" class="fillW s2"/>
<circle cx="228.4" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="247.6" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="238.0" cy="63.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="260.4" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="279.6" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="270.0" cy="63.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="292.4" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="311.6" cy="69.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="302.0" cy="63.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="228.4" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="247.6" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="238.0" cy="91.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="260.4" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="279.6" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="270.0" cy="91.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="292.4" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="311.6" cy="97.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="302.0" cy="91.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="228.4" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="247.6" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="238.0" cy="119.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="260.4" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="279.6" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="270.0" cy="119.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<circle cx="292.4" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="311.6" cy="125.4" r="4.8" class="s2" style="fill:#ffffff;stroke:#666;stroke-width:1.1"/><circle cx="302.0" cy="119.0" r="8" class="s2" style="fill:#f4a8a8;stroke:#b54848;stroke-width:1.1"/>
<text x="270" y="166" class="bn b s2" text-anchor="middle">6.023×10<tspan dy="-5" font-size="72%">23</tspan><tspan dy="5">টি</tspan></text>
<text x="270" y="188" class="bn s2" text-anchor="middle">অণু</text>
<rect x="366" y="6" width="168" height="196" rx="8" class="fillB sB s3"/>
<text x="450" y="30" class="bn b s3" text-anchor="middle">1 মোল Na<tspan dy="-5" font-size="72%">+</tspan><tspan dy="5"> আয়ন</tspan></text>
<rect x="392" y="44" width="116" height="100" rx="10" class="fillW s3"/>
<circle cx="418.0" cy="66.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="418" y="70.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="450.0" cy="66.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="450" y="70.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="482.0" cy="66.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="482" y="70.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="418.0" cy="94.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="418" y="98.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="450.0" cy="94.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="450" y="98.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="482.0" cy="94.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="482" y="98.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="418.0" cy="122.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="418" y="126.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="450.0" cy="122.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="450" y="126.5" class="num b s3" text-anchor="middle">+</text>
<circle cx="482.0" cy="122.0" r="11" class="s3" style="fill:#f7b267;stroke:#a34f08;stroke-width:1.1"/>
<text x="482" y="126.5" class="num b s3" text-anchor="middle">+</text>
<text x="450" y="166" class="bn b s3" text-anchor="middle">6.023×10<tspan dy="-5" font-size="72%">23</tspan><tspan dy="5">টি</tspan></text>
<text x="450" y="188" class="bn s3" text-anchor="middle">আয়ন</text>
</svg>
:::

::: formula মোলের সংজ্ঞা: দুই দিক থেকে
**কণার সংখ্যা দিয়ে:** কোনো পদার্থের যে পরিমাণে $6.023\times10^{23}$টি পরমাণু, অণু বা আয়ন থাকে, সেই পরিমাণকে ঐ পদার্থের **এক মোল** বলে।

**ভর দিয়ে:** পারমাণবিক ভরকে (পরমাণুর ক্ষেত্রে) বা আণবিক ভরকে (অণুর ক্ষেত্রে) **গ্রাম এককে** প্রকাশ করলে যে পরিমাণ পাওয়া যায়, তা-ই ঐ পদার্থের **এক মোল**।
:::

দুটি সংজ্ঞা আসলে একই কথা বলে। কার্বনের পারমাণবিক ভর $12$, আর $12$ গ্রাম কার্বনেই থাকে $6.023\times10^{23}$টি $\mathrm{C}$ পরমাণু।

| পদার্থ | কণা | ভর | কণার সংখ্যা | মোল |
|---|---|---|---|---|
| $\mathrm{C}$ | পরমাণু | $12\,\mathrm{g}$ | $6.023\times10^{23}$ | $1$ |
| $\mathrm{H_2O}$ | অণু | $18\,\mathrm{g}$ | $6.023\times10^{23}$ | $1$ |

::: warn শুধু "এক মোল অক্সিজেন" বললে কণাটি স্পষ্ট হয় না
$1$ মোল $\mathrm{O}$ **পরমাণুর** ভর $16\,\mathrm{g}$, কিন্তু $1$ মোল $\mathrm{O_2}$ **অণুর** ভর $32\,\mathrm{g}$। আবার $1$ মোল $\mathrm{O_2}$ অণুতে পরমাণু থাকে $2$ মোল। তাই মোলের সাথে সব সময় সংকেত লেখো: পরমাণু, অণু, না আয়ন?
:::

