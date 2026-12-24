## ১.৬ জ্যামিতিক প্যাটার্ন

::: easy কাঠি দিয়ে নকশা
দিয়াশলাইয়ের কাঠি বা সমান মাপের রেখাংশ পাশাপাশি বসিয়ে নকশা বানানো যায়। নকশাটি একটি নিয়মে বড় করতে থাকলে প্রতিবার কয়টি কাঠি লাগছে — সেই সংখ্যাগুলোও একটি প্যাটার্ন তৈরি করে। এখানে আমাদের কাজ তিনটি:

1. প্রতিটি চিত্রে কাঠি (রেখাংশ) গোনা;
2. সংখ্যাগুলোর নিয়ম ধরা;
3. নিয়মটিকে চলক 'ক' দিয়ে একটি **বীজগণিতীয় রাশি** হিসেবে লেখা — যাতে ১০০তম চিত্রেও কয়টি কাঠি লাগবে তা না এঁকেই বলা যায়।
:::

ক্যালকুলেটর বা ডিজিটাল ঘড়ির অঙ্কগুলো যেমন ছোট ছোট সমান রেখাংশ দিয়ে তৈরি, পাঠ্যবইয়ের চিত্রে তেমন তিনটি অঙ্কের (৪, ৬ ও ৮-এর মতো) নকশা পাশাপাশি জুড়ে জুড়ে প্যাটার্ন বানানো হয়েছে।

### প্রথম প্যাটার্ন: ৪, ৭, ১০, ১৩, …

<svg viewBox="0 0 414.6 106" width="415" data-caption="চিত্র: ৪ অঙ্কের মতো নকশা — প্রতি ধাপে নতুন যোগ হওয়া রেখাংশ রঙিন; ক-তম চিত্রে রেখাংশ (৩ক + ১)টি">
<line x1="33" y1="13" x2="33" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="34" x2="54" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="57" y1="13" x2="57" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="57" y1="37" x2="57" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="45" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ম চিত্র</text><text x="45" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ৪টি</text><line x1="117" y1="13" x2="117" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="120" y1="34" x2="138" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="141" y1="13" x2="141" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="141" y1="37" x2="141" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="144" y1="34" x2="162" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="165" y1="13" x2="165" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="165" y1="37" x2="165" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="141" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">২য় চিত্র</text><text x="141" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ৭টি</text><line x1="204.3" y1="13" x2="204.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="207.3" y1="34" x2="225.3" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="228.3" y1="13" x2="228.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="228.3" y1="37" x2="228.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="231.3" y1="34" x2="249.3" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="252.3" y1="13" x2="252.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="252.3" y1="37" x2="252.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="255.3" y1="34" x2="273.3" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="276.3" y1="13" x2="276.3" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<line x1="276.3" y1="37" x2="276.3" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="240.3" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৩য় চিত্র</text><text x="240.3" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১০টি</text><line x1="306.6" y1="13" x2="306.6" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="309.6" y1="34" x2="327.6" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="330.6" y1="13" x2="330.6" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="330.6" y1="37" x2="330.6" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="333.6" y1="34" x2="351.6" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="354.6" y1="13" x2="354.6" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="354.6" y1="37" x2="354.6" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="357.6" y1="34" x2="375.6" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="378.6" y1="13" x2="378.6" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="378.6" y1="37" x2="378.6" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="381.6" y1="34" x2="399.6" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="402.6" y1="13" x2="402.6" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="402.6" y1="37" x2="402.6" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<text x="354.6" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৪র্থ চিত্র</text><text x="354.6" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১৩টি</text>
</svg>

১ম চিত্রে রেখাংশ ৪টি। পরের প্রতিটি চিত্রে ডানে আরেকটি অংশ জুড়তে নতুন রেখাংশ লাগে মাত্র **৩টি** (একটি খাড়া রেখাংশ আগের চিত্রের সাথে ভাগাভাগি হয়ে যায়)। তাই সংখ্যাগুলো ৪, ৭, ১০, ১৩, … — প্রতিবার ৩ করে বাড়ে।

$$\begin{aligned}
\text{১ম চিত্রে} &: ৪ = ৩ \times ১ + ১ \\
\text{২য় চিত্রে} &: ৭ = ৩ \times ২ + ১ \\
\text{৩য় চিত্রে} &: ১০ = ৩ \times ৩ + ১ \\
\text{৪র্থ চিত্রে} &: ১৩ = ৩ \times ৪ + ১ \\
\text{ক-তম চিত্রে} &: ৩ \times \text{ক} + ১ = ৩\text{ক} + ১
\end{aligned}$$

### দ্বিতীয় প্যাটার্ন: ৬, ১১, ১৬, ২১, …

<svg viewBox="0 0 421.2 106" width="421" data-caption="চিত্র: ৬ অঙ্কের মতো নকশা — প্রতি ধাপে নতুন যোগ হওয়া রেখাংশ রঙিন; ক-তম চিত্রে রেখাংশ (৫ক + ১)টি">
<line x1="33" y1="13" x2="33" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="10" x2="54" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="33" y1="37" x2="33" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="34" x2="54" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="58" x2="54" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="57" y1="37" x2="57" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="45" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ম চিত্র</text><text x="45" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ৬টি</text>
<line x1="120.3" y1="13" x2="120.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="10" x2="141.3" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="120.3" y1="37" x2="120.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="34" x2="141.3" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="58" x2="141.3" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="144.3" y1="13" x2="144.3" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="147.3" y1="10" x2="165.3" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="144.3" y1="37" x2="144.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="147.3" y1="34" x2="165.3" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="147.3" y1="58" x2="165.3" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="168.3" y1="37" x2="168.3" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="144.3" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">২য় চিত্র</text><text x="144.3" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১১টি</text><line x1="210.9" y1="13" x2="210.9" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="213.9" y1="10" x2="231.9" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="210.9" y1="37" x2="210.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="213.9" y1="34" x2="231.9" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="213.9" y1="58" x2="231.9" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="234.9" y1="13" x2="234.9" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="237.9" y1="10" x2="255.9" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="234.9" y1="37" x2="234.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="237.9" y1="34" x2="255.9" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="237.9" y1="58" x2="255.9" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="258.9" y1="13" x2="258.9" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<line x1="261.9" y1="10" x2="279.9" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="258.9" y1="37" x2="258.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="261.9" y1="34" x2="279.9" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="261.9" y1="58" x2="279.9" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="282.9" y1="37" x2="282.9" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="246.9" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৩য় চিত্র</text><text x="246.9" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১৬টি</text><line x1="313.2" y1="13" x2="313.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="316.2" y1="10" x2="334.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="313.2" y1="37" x2="313.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="316.2" y1="34" x2="334.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="316.2" y1="58" x2="334.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="337.2" y1="13" x2="337.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="340.2" y1="10" x2="358.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="337.2" y1="37" x2="337.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="340.2" y1="34" x2="358.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="340.2" y1="58" x2="358.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="361.2" y1="13" x2="361.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="364.2" y1="10" x2="382.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="361.2" y1="37" x2="361.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="364.2" y1="34" x2="382.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="364.2" y1="58" x2="382.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="385.2" y1="13" x2="385.2" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="10" x2="406.2" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<line x1="385.2" y1="37" x2="385.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="34" x2="406.2" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="58" x2="406.2" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="409.2" y1="37" x2="409.2" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="361.2" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৪র্থ চিত্র</text><text x="361.2" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ২১টি</text>
</svg>

এখানে ১ম চিত্রে রেখাংশ ৬টি, আর প্রতিবার নতুন লাগে **৫টি**। তাই ৬, ১১, ১৬, ২১, …

$$৬ = ৫ \times ১ + ১,\quad ১১ = ৫ \times ২ + ১,\quad ১৬ = ৫ \times ৩ + ১,\quad ২১ = ৫ \times ৪ + ১$$

সুতরাং ক-তম চিত্রে রেখাংশ $৫\text{ক} + ১\text{টি}\text{।}$

### তৃতীয় প্যাটার্ন: ৭, ১২, ১৭, ২২, …

<svg viewBox="0 0 421.2 106" width="421" data-caption="চিত্র: ৮ অঙ্কের মতো নকশা — প্রতি ধাপে নতুন যোগ হওয়া রেখাংশ রঙিন; ক-তম চিত্রে রেখাংশ (৫ক + ২)টি">
<line x1="33" y1="13" x2="33" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="10" x2="54" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="33" y1="37" x2="33" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="34" x2="54" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="36" y1="58" x2="54" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="57" y1="13" x2="57" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="57" y1="37" x2="57" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="45" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ম চিত্র</text>
<text x="45" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ৭টি</text><line x1="120.3" y1="13" x2="120.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="10" x2="141.3" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="120.3" y1="37" x2="120.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="34" x2="141.3" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="123.3" y1="58" x2="141.3" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="144.3" y1="13" x2="144.3" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="147.3" y1="10" x2="165.3" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<line x1="144.3" y1="37" x2="144.3" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="147.3" y1="34" x2="165.3" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="147.3" y1="58" x2="165.3" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="168.3" y1="13" x2="168.3" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="168.3" y1="37" x2="168.3" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="144.3" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">২য় চিত্র</text><text x="144.3" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১২টি</text><line x1="210.9" y1="13" x2="210.9" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="213.9" y1="10" x2="231.9" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="210.9" y1="37" x2="210.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="213.9" y1="34" x2="231.9" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="213.9" y1="58" x2="231.9" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="234.9" y1="13" x2="234.9" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="237.9" y1="10" x2="255.9" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="234.9" y1="37" x2="234.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="237.9" y1="34" x2="255.9" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="237.9" y1="58" x2="255.9" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="258.9" y1="13" x2="258.9" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="261.9" y1="10" x2="279.9" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="258.9" y1="37" x2="258.9" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="261.9" y1="34" x2="279.9" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="261.9" y1="58" x2="279.9" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="282.9" y1="13" x2="282.9" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="282.9" y1="37" x2="282.9" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<text x="246.9" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৩য় চিত্র</text><text x="246.9" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ১৭টি</text><line x1="313.2" y1="13" x2="313.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="316.2" y1="10" x2="334.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="313.2" y1="37" x2="313.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="316.2" y1="34" x2="334.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="316.2" y1="58" x2="334.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="337.2" y1="13" x2="337.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="340.2" y1="10" x2="358.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="337.2" y1="37" x2="337.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="340.2" y1="34" x2="358.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="340.2" y1="58" x2="358.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="361.2" y1="13" x2="361.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="364.2" y1="10" x2="382.2" y2="10" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="361.2" y1="37" x2="361.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="364.2" y1="34" x2="382.2" y2="34" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="364.2" y1="58" x2="382.2" y2="58" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="385.2" y1="13" x2="385.2" y2="31" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="10" x2="406.2" y2="10" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="385.2" y1="37" x2="385.2" y2="55" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="34" x2="406.2" y2="34" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="388.2" y1="58" x2="406.2" y2="58" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="409.2" y1="13" x2="409.2" y2="31" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="409.2" y1="37" x2="409.2" y2="55" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/>
<text x="361.2" y="78" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৪র্থ চিত্র</text><text x="361.2" y="94" font-size="12" text-anchor="middle" fill="#475569">রেখাংশ ২২টি</text>
</svg>

এখানে ১ম চিত্রে রেখাংশ ৭টি, প্রতিবার নতুন লাগে **৫টি**। তাই ৭, ১২, ১৭, ২২, …

$$৭ = ৫ \times ১ + ২,\quad ১২ = ৫ \times ২ + ২,\quad ১৭ = ৫ \times ৩ + ২,\quad ২২ = ৫ \times ৪ + ২$$

সুতরাং ক-তম চিত্রে রেখাংশ $৫\text{ক} + ২\text{টি}\text{।}$

### প্যাটার্ন থেকে বীজগণিতীয় রাশি

উপরের তিনটি প্যাটার্নেই পাশাপাশি পদের পার্থক্য সমান। এ ধরনের প্যাটার্নকে **রৈখিক প্যাটার্ন** বলে। রৈখিক প্যাটার্নের ক-তম পদের রাশি বের করার নিয়ম সবসময় একই।

::: rule ক-তম পদের রাশি বের করার নিয়ম
ধরি প্যাটার্নটি ৪, ৭, ১০, ১৩, …

1. **পার্থক্য বের করো:** $৭ - ৪ = ৩\text{।}$ পার্থক্য ৩ মানে রাশিতে $৩\text{ক}$ থাকবে (৩-এর নামতা: ৩, ৬, ৯, ১২, …)।
2. **নামতার সাথে তুলনা করো:** প্যাটার্নের পদ ৪, ৭, ১০, ১৩ — প্রতিটি নামতার পদের চেয়ে ১ বেশি। এই বাড়তি অংশ $=$ প্রথম পদ $-$ পার্থক্য $= ৪ - ৩ = ১\text{।}$
3. **রাশি লেখো:** $৩\text{ক} + ১\text{।}$
4. **মিলিয়ে নাও:** ক = ১ বসালে ৪, ক = ২ বসালে ৭, ক = ৩ বসালে ১০ — ঠিক আছে।
:::

::: formula রৈখিক প্যাটার্নের ক-তম পদ
$$\text{ক-তম পদ} = \text{পার্থক্য} \times \text{ক} + (\text{প্রথম পদ} - \text{পার্থক্য})$$

যেমন ৭, ১২, ১৭, ২২, …: পার্থক্য ৫, প্রথম পদ ৭; তাই ক-তম পদ $= ৫\text{ক} + (৭ - ৫) = ৫\text{ক} + ২\text{।}$

(প্রথম পদ পার্থক্যের চেয়ে ছোট হলে বন্ধনীর মান ঋণাত্মক হবে; তখন বিয়োগ হবে। যেমন ৩, ৭, ১১, …: $৪\text{ক} + (৩ - ৪) = ৪\text{ক} - ১\text{।}$)
:::

::: tip রাশিতে 'ক' মানে কী?
ক হলো পদের **ক্রমিক নম্বর** — কততম পদ চাইছ সেটি। ১ম পদ চাইলে ক = ১, ১০ম পদ চাইলে ক = ১০, ১০০তম পদ চাইলে ক = ১০০ বসাও। $৩\text{ক}$ মানে $৩ \times \text{ক}$, আর $\text{ক}^{২}$ মানে $\text{ক} \times \text{ক}\text{।}$
:::

### রাশি থেকে প্যাটার্নের পদ

উল্টো কাজটিও করা যায়: রাশি দেওয়া থাকলে ক-এর জায়গায় ১, ২, ৩, … বসিয়ে পদগুলো বের করা। পাঠ্যবইয়ের সারণিটি নিচে দেওয়া হলো:

| ক্রমিক | রাশি | ১ম | ২য় | ৩য় | ৪র্থ | ৫ম | … | ১০ম | … | ১০০তম |
|---|---|---|---|---|---|---|---|---|---|---|
| ১ | $২\text{ক} + ১$ | ৩ | ৫ | ৭ | ৯ | ১১ | … | ২১ | … | ২০১ |
| ২ | $৩\text{ক} + ১$ | ৪ | ৭ | ১০ | ১৩ | ১৬ | … | ৩১ | … | ৩০১ |
| ৩ | $\text{ক}^{২} - ১$ | ০ | ৩ | ৮ | ১৫ | ২৪ | … | ৯৯ | … | ৯৯৯৯ |
| ৪ | $৪\text{ক} + ৩$ | ৭ | ১১ | ১৫ | ১৯ | ২৩ | … | ৪৩ | … | ৪০৩ |

**কীভাবে বের হলো** (কয়েকটি ঘর হিসাব করে দেখি):

- $২\text{ক} + ১$ রাশির ১ম পদ: $২ \times ১ + ১ = ৩$; ৫ম পদ: $২ \times ৫ + ১ = ১১$; ১০ম পদ: $২ \times ১০ + ১ = ২১$; ১০০তম পদ: $২ \times ১০০ + ১ = ২০১\text{।}$
- $৩\text{ক} + ১$ রাশির ১০ম পদ: $৩ \times ১০ + ১ = ৩১$; ১০০তম পদ: $৩ \times ১০০ + ১ = ৩০১\text{।}$
- $\text{ক}^{২} - ১$ রাশির ১ম পদ: $১^{২} - ১ = ০$; ৪র্থ পদ: $৪^{২} - ১ = ১৫$; ১০ম পদ: $১০^{২} - ১ = ৯৯$; ১০০তম পদ: $১০০^{২} - ১ = ১০০০০ - ১ = ৯৯৯৯\text{।}$
- $৪\text{ক} + ৩$ রাশির ১০ম পদ: $৪ \times ১০ + ৩ = ৪৩$; ১০০তম পদ: $৪ \times ১০০ + ৩ = ৪০৩\text{।}$

::: warn
- $\text{ক}^{২} - ১$ রাশির পদগুলো ০, ৩, ৮, ১৫, ২৪, … — এদের পার্থক্য ৩, ৫, ৭, ৯ (সমান নয়)। তাই এটি রৈখিক প্যাটার্ন **নয়**। রাশিতে $\text{ক}^{২}$ থাকলে পার্থক্য সমান থাকে না।
- $\text{ক}^{২}$ আর $২\text{ক}$ এক জিনিস নয়। ক = ১০ হলে $\text{ক}^{২} = ১০০$, কিন্তু $২\text{ক} = ২০\text{।}$
- ১০০তম পদ বের করতে ১০০টি পদ লেখার দরকার নেই — শুধু ক = ১০০ বসাও।
:::

::: example উদাহরণ ৪
<svg viewBox="0 0 286.8 98" width="287" data-caption="চিত্র: সমান দৈর্ঘ্যের কাঠি দিয়ে তৈরি প্যাটার্ন (উদাহরণ ৪)">
<line x1="23.4" y1="39" x2="23.4" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="24.9" y1="33.4" x2="36.9" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="26.4" y1="36" x2="50.4" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="26.4" y1="66" x2="50.4" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="39.9" y1="12.6" x2="51.9" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="53.4" y1="39" x2="53.4" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="38.4" y="86" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ম চিত্র</text><line x1="94.8" y1="39" x2="94.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="96.3" y1="33.4" x2="108.3" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="97.8" y1="36" x2="121.8" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="97.8" y1="66" x2="121.8" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="111.3" y1="12.6" x2="123.3" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="124.8" y1="39" x2="124.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="126.3" y1="33.4" x2="138.3" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="127.8" y1="36" x2="151.8" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="127.8" y1="66" x2="151.8" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="141.3" y1="12.6" x2="153.3" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="154.8" y1="39" x2="154.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="124.8" y="86" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">২য় চিত্র</text><line x1="184.8" y1="39" x2="184.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="186.3" y1="33.4" x2="198.3" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="187.8" y1="36" x2="211.8" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="187.8" y1="66" x2="211.8" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="201.3" y1="12.6" x2="213.3" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="214.8" y1="39" x2="214.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="216.3" y1="33.4" x2="228.3" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="217.8" y1="36" x2="241.8" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="217.8" y1="66" x2="241.8" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="231.3" y1="12.6" x2="243.3" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="244.8" y1="39" x2="244.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="246.3" y1="33.4" x2="258.3" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="247.8" y1="36" x2="271.8" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="247.8" y1="66" x2="271.8" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="261.3" y1="12.6" x2="273.3" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="274.8" y1="39" x2="274.8" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><text x="229.8" y="86" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৩য় চিত্র</text>
</svg>

উপরের জ্যামিতিক চিত্রগুলো একটি প্যাটার্ন তৈরি করছে যা সমান দৈর্ঘ্যের কাঠি দিয়ে তৈরি।

ক. প্যাটার্নে চতুর্থ চিত্রটি তৈরি করে কাঠির সংখ্যা নির্ণয় করো।

খ. প্যাটার্নটি কোন বীজগণিতীয় রাশিকে সমর্থন করে তা যুক্তিসহ উপস্থাপন করো।

গ. প্যাটার্নটির প্রথম পঞ্চাশটি চিত্র তৈরি করতে মোট কতটি কাঠি দরকার হবে তা নির্ণয় করো।

::: sol ক-এর সমাধান
চিত্রগুলো দেখি: ১ম চিত্রে একটি "ঘর" (নিচে বর্গ, উপরে ত্রিভুজাকার চাল), ২য় চিত্রে পাশাপাশি দুটি ঘর, ৩য় চিত্রে তিনটি ঘর। তাই ৪র্থ চিত্রে পাশাপাশি চারটি ঘর থাকবে।

<svg viewBox="0 0 264 114" width="264" data-caption="চিত্র: ৩য় চিত্রের ডানে আরেকটি ঘর জুড়লে ৪র্থ চিত্র; নতুন ৫টি কাঠি রঙিন">
<line x1="12" y1="39" x2="12" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="13.5" y1="33.4" x2="25.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="15" y1="36" x2="39" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="15" y1="66" x2="39" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="28.5" y1="12.6" x2="40.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="42" y1="39" x2="42" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="43.5" y1="33.4" x2="55.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="45" y1="36" x2="69" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="45" y1="66" x2="69" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="58.5" y1="12.6" x2="70.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="72" y1="39" x2="72" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="73.5" y1="33.4" x2="85.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="75" y1="36" x2="99" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="75" y1="66" x2="99" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="88.5" y1="12.6" x2="100.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="102" y1="39" x2="102" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<text x="57" y="86" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৩য় চিত্র</text><text x="57" y="102" font-size="12" text-anchor="middle" fill="#475569">কাঠি ১৬টি</text><line x1="132" y1="39" x2="132" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="133.5" y1="33.4" x2="145.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="135" y1="36" x2="159" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="135" y1="66" x2="159" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="148.5" y1="12.6" x2="160.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="162" y1="39" x2="162" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="163.5" y1="33.4" x2="175.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="165" y1="36" x2="189" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="165" y1="66" x2="189" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="178.5" y1="12.6" x2="190.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="192" y1="39" x2="192" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="193.5" y1="33.4" x2="205.5" y2="12.6" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="195" y1="36" x2="219" y2="36" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="195" y1="66" x2="219" y2="66" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/>
<line x1="208.5" y1="12.6" x2="220.5" y2="33.4" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="222" y1="39" x2="222" y2="63" stroke="#1e293b" stroke-width="2.4" stroke-linecap="round"/><line x1="223.5" y1="33.4" x2="235.5" y2="12.6" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="225" y1="36" x2="249" y2="36" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="225" y1="66" x2="249" y2="66" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="238.5" y1="12.6" x2="250.5" y2="33.4" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><line x1="252" y1="39" x2="252" y2="63" stroke="#c2410c" stroke-width="2.4" stroke-linecap="round"/><text x="192" y="86" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">৪র্থ চিত্র</text>
<text x="192" y="102" font-size="12" text-anchor="middle" fill="#475569">কাঠি ২১টি</text>
</svg>

কাঠি গুনি: ১ম চিত্রে ৬টি, ২য় চিত্রে ১১টি, ৩য় চিত্রে ১৬টি। প্রতিবার একটি ঘর বাড়াতে নতুন কাঠি লাগে ৫টি (চালে ২টি, উপরে-নিচে ২টি আড়াআড়ি, ডানে ১টি খাড়া; বাঁ দিকের খাড়া কাঠিটি আগের ঘরেরই)। তাই ৪র্থ চিত্রে কাঠি $১৬ + ৫ = ২১\text{টি}\text{।}$

**উত্তর:** ৪র্থ চিত্রে কাঠির সংখ্যা ২১।
:::

::: sol খ-এর সমাধান
প্রতিটি চিত্রের কাঠির সংখ্যাকে ৫-এর গুণিতকের সাহায্যে লিখি (কারণ প্রতিবার ৫টি করে বাড়ছে):

$$\begin{aligned}
\text{১ম চিত্রে কাঠির সংখ্যা} &= ৬ = ৫ + ১ = ৫ \times ১ + ১ \\
\text{২য় চিত্রে কাঠির সংখ্যা} &= ১১ = ১০ + ১ = ৫ \times ২ + ১ \\
\text{৩য় চিত্রে কাঠির সংখ্যা} &= ১৬ = ১৫ + ১ = ৫ \times ৩ + ১ \\
\text{৪র্থ চিত্রে কাঠির সংখ্যা} &= ২১ = ২০ + ১ = ৫ \times ৪ + ১
\end{aligned}$$

প্রতিবার গঠনটি একই: ৫ × (চিত্রের ক্রমিক নম্বর) + ১। সুতরাং একইভাবে,

$$\text{ক-তম চিত্রে কাঠির সংখ্যা} = ৫ \times \text{ক} + ১ = ৫\text{ক} + ১$$

**উত্তর:** প্যাটার্নটি $(৫\text{ক} + ১)$ বীজগণিতীয় রাশিকে সমর্থন করে।
:::

::: sol গ-এর সমাধান
'খ' থেকে পাই, ক-তম চিত্রে কাঠির সংখ্যা $৫\text{ক} + ১\text{।}$

**ধাপ ১ — শেষ (৫০তম) চিত্রের কাঠি:**

$$৫০\text{তম চিত্রে কাঠির সংখ্যা} = ৫ \times ৫০ + ১ = ২৫০ + ১ = ২৫১$$

**ধাপ ২ — সব চিত্রের কাঠি যোগ করি:** প্রথম ৫০টি চিত্রের মোট কাঠি

$$= ৬ + ১১ + ১৬ + ২১ + \cdots + ২৫১$$

এখানে পার্থক্য সমান (৫), তাই যোগফলের সূত্র খাটবে। প্রথম সংখ্যা ৬, শেষ সংখ্যা ২৫১, পদ সংখ্যা ৫০।

$$\begin{aligned}
\text{সমষ্টি} &= \dfrac{(\text{প্রথম সংখ্যা} + \text{শেষ সংখ্যা}) \times \text{পদ সংখ্যা}}{২} \\
&= \dfrac{(৬ + ২৫১) \times ৫০}{২} \\
&= ২৫৭ \times ২৫ \\
&= ৬৪২৫
\end{aligned}$$

**উত্তর:** প্রথম ৫০টি চিত্র তৈরি করতে মোট ৬৪২৫টি কাঠি দরকার হবে।

*যাচাই (আরেকভাবে):* প্রতিটি চিত্রে "৫ক" অংশ ও "১" অংশ আলাদা করে যোগ করি:

$$\begin{aligned}
৫ \times (১ + ২ + \cdots + ৫০) + ৫০ \times ১ &= ৫ \times \dfrac{৫১ \times ৫০}{২} + ৫০ \\
&= ৫ \times ১২৭৫ + ৫০ = ৬৩৭৫ + ৫০ = ৬৪২৫
\end{aligned}$$

মিলে গেছে।
:::
:::

::: tip সৃজনশীল প্রশ্নে তিন ধাপের ছক
জ্যামিতিক প্যাটার্নের সৃজনশীল প্রশ্ন প্রায় সবসময় এই তিন ধাপে আসে:

- **ক:** পরের চিত্র আঁকো ও কাঠি গোনো → চিত্রটি এঁকে আগের সংখ্যার সাথে পার্থক্য যোগ করো।
- **খ:** ক-তম পদের রাশি বের করো → পার্থক্য × ক + (প্রথম পদ − পার্থক্য)।
- **গ:** প্রথম অনেকগুলো চিত্রের মোট কাঠি → রাশি দিয়ে শেষ পদ বের করে (প্রথম + শেষ) × পদ সংখ্যা ÷ ২।
:::
