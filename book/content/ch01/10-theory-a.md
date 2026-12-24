## ১.১ প্যাটার্ন

::: easy প্যাটার্ন মানে কী?
সপ্তাহের দিনগুলো ভাবো: শনি, রবি, সোম, … শুক্র — তারপর আবার শনি। রাস্তার সিগন্যাল বাতি: লাল, হলুদ, সবুজ — আবার লাল। মায়ের শাড়ির পাড়ে একই ফুল একই দূরত্বে বারবার আঁকা। ৫-এর নামতার সংখ্যাগুলোর (৫, ১০, ১৫, ২০, …) শেষে সবসময় ০ বা ৫। এসব জায়গায় কিছু একটা **একটি নিয়ম মেনে** চলছে। নিয়মটা ধরতে পারলে তুমি না দেখেই বলে দিতে পারো এরপর কী আসবে।

নিয়ম মেনে এভাবে সাজানোকেই বলে **প্যাটার্ন**। গণিতে প্যাটার্ন খোঁজার মূল কাজ দুটি: (১) নিয়মটা খুঁজে বের করা, (২) সেই নিয়ম দিয়ে পরের বা অনেক দূরের সংখ্যাটি বলে দেওয়া।
:::

::: def প্যাটার্ন
কোনো নির্দিষ্ট নিয়ম মেনে সাজানো সংখ্যা, চিত্র বা বস্তুর বিন্যাসকে **প্যাটার্ন** বলে।

- সংখ্যা দিয়ে তৈরি হলে **সাংখ্যিক প্যাটার্ন** (যেমন: ৫, ১০, ১৫, ২০, …)।
- চিত্র বা নকশা দিয়ে তৈরি হলে **জ্যামিতিক প্যাটার্ন** (যেমন: টাইলসের নকশা, কাঠি দিয়ে বানানো চিত্র)।
- প্যাটার্নের প্রতিটি সংখ্যাকে একটি **পদ** বলে। প্রথমটি ১ম পদ, তার পরেরটি ২য় পদ — এভাবে।
:::

### পাঠ্যবইয়ের দুটি চিত্র

<svg viewBox="0 0 440 200" width="410" data-caption="চিত্র: দুই রকম প্যাটার্ন — বাঁয়ে টাইলস সাজানোর নিয়ম, ডানে সংখ্যা সাজানোর নিয়ম (১ + ৩ = ৪)">
<rect x="20" y="12" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="20" y="32" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="12" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="80" y="12" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="12" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="32" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="12" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="160" y="12" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/>
<rect x="20" y="52" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="40" y="52" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="52" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="72" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="52" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="120" y="52" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="52" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="72" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/>
<rect x="20" y="92" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="20" y="112" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="92" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="80" y="92" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="92" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="112" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="92" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="160" y="92" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/>
<rect x="20" y="132" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="40" y="132" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="132" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="60" y="152" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="100" y="132" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="120" y="132" width="20" height="40" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="132" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/><rect x="140" y="152" width="40" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.2"/>
<text x="100" y="192" font-size="12.5" text-anchor="middle" fill="#1e293b">১ম চিত্র: টাইলসের প্যাটার্ন</text><rect x="315" y="16" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="330" y="36" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="300" y="46" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="315" y="66" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="330" y="46" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="345" y="66" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="285" y="76" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/>
<text x="300" y="96" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="315" y="76" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="330" y="96" font-size="13" text-anchor="middle" fill="#1e293b">২</text><rect x="345" y="76" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="360" y="96" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="270" y="106" width="30" height="30" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/><text x="285" y="126" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="300" y="106" width="30" height="30" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/>
<text x="315" y="126" font-size="13" text-anchor="middle" fill="#1e293b">৩</text><rect x="330" y="106" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="345" y="126" font-size="13" text-anchor="middle" fill="#1e293b">৩</text><rect x="360" y="106" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="375" y="126" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="255" y="136" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="270" y="156" font-size="13" text-anchor="middle" fill="#1e293b">১</text><rect x="285" y="136" width="30" height="30" fill="#fef3c7" stroke="#1e293b" stroke-width="1.2"/>
<text x="300" y="156" font-size="13" text-anchor="middle" fill="#1e293b" font-weight="700">৪</text><rect x="315" y="136" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="330" y="156" font-size="13" text-anchor="middle" fill="#1e293b">৬</text><rect x="345" y="136" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="360" y="156" font-size="13" text-anchor="middle" fill="#1e293b">৪</text><rect x="375" y="136" width="30" height="30" fill="#ffffff" stroke="#1e293b" stroke-width="1.2"/><text x="390" y="156" font-size="13" text-anchor="middle" fill="#1e293b">১</text><path d="M288,129 L296,142 M296,142 L292.5,140 M296,142 L295.7,138" fill="none" stroke="#c2410c" stroke-width="1.2" stroke-linecap="round"/>
<path d="M312,129 L304,142 M304,142 L304.3,138 M304,142 L307.5,140" fill="none" stroke="#c2410c" stroke-width="1.2" stroke-linecap="round"/><text x="330" y="192" font-size="12.5" text-anchor="middle" fill="#1e293b">২য় চিত্র: সংখ্যার ত্রিভুজ</text>
</svg>

**১ম চিত্র (টাইলস):** এখানে প্রতিটি ছোট বর্গঘরে দুটি করে টাইলস আছে। একটি ঘরে টাইলস দুটি আড়াআড়ি (শোয়ানো) বসানো হলে তার পাশের ঘরে দুটি লম্বালম্বি (দাঁড় করানো) বসানো। ডানে গেলেও এই নিয়ম, নিচে গেলেও এই নিয়ম। "আড়াআড়ির পাশে লম্বালম্বি" — এটিই এই নকশার নিয়ম, তাই এটি একটি প্যাটার্ন।

**২য় চিত্র (সংখ্যার ত্রিভুজ):** এখানে সংখ্যাগুলো ত্রিভুজের মতো সাজানো। নিয়ম দুটি:

1. প্রতিটি সারির শুরুতে ও শেষে ১ থাকবে।
2. মাঝের প্রতিটি সংখ্যা তার ঠিক উপরের সারির পাশাপাশি দুটি সংখ্যার যোগফল।

যেমন পঞ্চম সারিটি এভাবে এসেছে: শুরুতে ১, তারপর $১ + ৩ = ৪$, $৩ + ৩ = ৬$, $৩ + ১ = ৪$, শেষে ১। অর্থাৎ ১, ৪, ৬, ৪, ১।

নিয়মটা জানা থাকলে পরের সারিও তুমি নিজেই লিখতে পারবে: ১, $১+৪$, $৪+৬$, $৬+৪$, $৪+১$, ১ অর্থাৎ **১, ৫, ১০, ১০, ৫, ১**।

### সংখ্যার প্যাটার্ন

**১, ৪, ৭, ১০, ১৩, …** — এখানে $৪ - ১ = ৩$, $৭ - ৪ = ৩$, $১০ - ৭ = ৩$, $১৩ - ১০ = ৩\text{।}$ নিয়ম: ১ থেকে শুরু করে প্রতিবার ৩ যোগ। তাই পরের দুটি পদ $১৩ + ৩ = ১৬$ এবং $১৬ + ৩ = ১৯\text{।}$

**২, ৪, ৮, ১৬, ৩২, …** — এখানে পার্থক্য সমান নয় (২, ৪, ৮, ১৬)। কিন্তু $২ \times ২ = ৪$, $৪ \times ২ = ৮$, $৮ \times ২ = ১৬$, $১৬ \times ২ = ৩২\text{।}$ নিয়ম: প্রতিটি পদ আগের পদের দ্বিগুণ। তাই পরের পদ $৩২ \times ২ = ৬৪\text{।}$

::: tip নিয়ম খোঁজার চারটি প্রশ্ন
নতুন কোনো সংখ্যার তালিকা পেলে নিজেকে এই প্রশ্নগুলো পরপর করো:

1. পাশাপাশি দুটি পদের **বিয়োগফল** কি প্রতিবার সমান? (যেমন ১, ৪, ৭, ১০, …)
2. বিয়োগফলগুলো নিজেরাই কি কোনো নিয়মে বাড়ছে? (যেমন ১, ৪, ৯, ১৬, … — পার্থক্য ৩, ৫, ৭)
3. প্রতিটি পদ কি আগের পদের **নির্দিষ্ট গুণ**? (যেমন ২, ৪, ৮, ১৬, …)
4. প্রতিটি পদ কি **আগের দুটি পদের যোগফল**? (যেমন ১, ১, ২, ৩, ৫, ৮, …)
:::

## ১.২ স্বাভাবিক সংখ্যার প্যাটার্ন

১, ২, ৩, ৪, ৫, … এই গণনার সংখ্যাগুলোকে স্বাভাবিক সংখ্যা বলে। এদের ভেতরে অনেক মজার প্যাটার্ন লুকিয়ে আছে। এই অনুচ্ছেদে আমরা চারটি জিনিস শিখব: মৌলিক সংখ্যা ছেঁকে বের করা, তালিকার পরের সংখ্যা বের করা, ক্রমিক সংখ্যার যোগফলের সূত্র, আর বিজোড় সংখ্যার যোগফলের সূত্র।

### মৌলিক সংখ্যা (Prime Number) নির্ণয়

::: def মৌলিক সংখ্যা
১-এর চেয়ে বড় যে সংখ্যাকে শুধু ১ এবং সেই সংখ্যাটি দিয়েই নিঃশেষে ভাগ করা যায় (অন্য কোনো গুণনীয়ক বা উৎপাদক নেই), তাকে **মৌলিক সংখ্যা** বলে। যেমন: ২, ৩, ৫, ৭, ১১।

১-এর চেয়ে বড় যে সংখ্যার আরও গুণনীয়ক আছে, তাকে **যৌগিক সংখ্যা** বলে। যেমন: $৬ = ২ \times ৩$, তাই ৬ যৌগিক।
:::

::: easy ছাঁকনি দিয়ে মৌলিক সংখ্যা ছাঁকা
চাল থেকে পাথর বাছতে যেমন চালনি ব্যবহার করা হয়, তেমনি গ্রিক গণিতবিদ ইরাটোস্থিনিস (Eratosthenes) সংখ্যার তালিকা থেকে যৌগিক সংখ্যাগুলো "ছেঁকে" ফেলে দেওয়ার একটি সহজ উপায় বের করেছিলেন। যা ছাঁকনিতে থেকে যায়, সেগুলোই মৌলিক সংখ্যা। ভাগ করে করে প্রতিটি সংখ্যা পরীক্ষা করার দরকার পড়ে না — শুধু গুণিতকগুলো কেটে দিলেই হয়।
:::

::: rule ইরাটোস্থিনিসের ছাঁকনি (১ থেকে ১০০)
1. ১ থেকে ১০০ পর্যন্ত সংখ্যাগুলো ১০টি করে সারিতে লেখো।
2. ১ মৌলিক নয় — এটিকে আলাদা করে গোল দাগ দাও।
3. সবচেয়ে ছোট মৌলিক সংখ্যা ২ রেখে দাও; ২ ছাড়া ২-এর বাকি সব গুণিতক (৪, ৬, ৮, …) কেটে দাও।
4. এরপর যে সংখ্যাটি কাটা পড়েনি সেটি ৩। ৩ রেখে ৩-এর বাকি গুণিতক (৬, ৯, ১২, …) কেটে দাও।
5. একইভাবে ৫ রেখে ৫-এর গুণিতক, তারপর ৭ রেখে ৭-এর গুণিতক কেটে দাও।
6. যে সংখ্যাগুলো কাটা পড়ল না, সেগুলোই মৌলিক সংখ্যা।
:::

<svg viewBox="0 0 392 346" width="400" data-caption="চিত্র: ইরাটোস্থিনিসের ছাঁকনি — ১ থেকে ১০০ পর্যন্ত মৌলিক সংখ্যা (প্রতিটি যৌগিক সংখ্যা যে মৌলিক সংখ্যার গুণিতক হিসেবে প্রথম কাটা পড়ে, সেই রঙে)">
<rect x="6" y="6" width="38" height="27" fill="#f1f5f9" stroke="#1e293b" stroke-width="1.2"/><circle cx="25" cy="19.5" r="10" fill="none" stroke="#1e293b" stroke-width="1.2"/><text x="25" y="24" font-size="12.5" text-anchor="middle" fill="#1e293b">১</text><rect x="44" y="6" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="48" y="9.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="63" y="24.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">২</text><rect x="82" y="6" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="9.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="101" y="24.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৩</text><rect x="120" y="6" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="24" font-size="12" text-anchor="middle" fill="#64748b">৪</text><line x1="128" y1="27" x2="150" y2="12" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="6" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="162" y="9.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="177" y="24.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৫</text><rect x="196" y="6" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="215" y="24" font-size="12" text-anchor="middle" fill="#64748b">৬</text><line x1="204" y1="27" x2="226" y2="12" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="6" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="9.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="253" y="24.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৭</text><rect x="272" y="6" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="24" font-size="12" text-anchor="middle" fill="#64748b">৮</text><line x1="280" y1="27" x2="302" y2="12" stroke="#64748b" stroke-width="0.9"/>
<rect x="310" y="6" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="329" y="24" font-size="12" text-anchor="middle" fill="#64748b">৯</text><line x1="318" y1="27" x2="340" y2="12" stroke="#64748b" stroke-width="0.9"/><rect x="348" y="6" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="24" font-size="12" text-anchor="middle" fill="#64748b">১০</text><line x1="356" y1="27" x2="378" y2="12" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="33" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="10" y="36.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="25" y="51.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">১১</text><rect x="44" y="33" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="51" font-size="12" text-anchor="middle" fill="#64748b">১২</text><line x1="52" y1="54" x2="74" y2="39" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="33" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="36.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="101" y="51.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">১৩</text><rect x="120" y="33" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="139" y="51" font-size="12" text-anchor="middle" fill="#64748b">১৪</text><line x1="128" y1="54" x2="150" y2="39" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="33" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="177" y="51" font-size="12" text-anchor="middle" fill="#64748b">১৫</text><line x1="166" y1="54" x2="188" y2="39" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="33" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="51" font-size="12" text-anchor="middle" fill="#64748b">১৬</text><line x1="204" y1="54" x2="226" y2="39" stroke="#64748b" stroke-width="0.9"/>
<rect x="234" y="33" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="36.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="253" y="51.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">১৭</text><rect x="272" y="33" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="51" font-size="12" text-anchor="middle" fill="#64748b">১৮</text><line x1="280" y1="54" x2="302" y2="39" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="33" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="314" y="36.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="329" y="51.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">১৯</text><rect x="348" y="33" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="51" font-size="12" text-anchor="middle" fill="#64748b">২০</text><line x1="356" y1="54" x2="378" y2="39" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="60" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="25" y="78" font-size="12" text-anchor="middle" fill="#64748b">২১</text><line x1="14" y1="81" x2="36" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="44" y="60" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="63" y="78" font-size="12" text-anchor="middle" fill="#64748b">২২</text><line x1="52" y1="81" x2="74" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="60" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="63.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="101" y="78.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">২৩</text><rect x="120" y="60" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="78" font-size="12" text-anchor="middle" fill="#64748b">২৪</text><line x1="128" y1="81" x2="150" y2="66" stroke="#64748b" stroke-width="0.9"/>
<rect x="158" y="60" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="78" font-size="12" text-anchor="middle" fill="#64748b">২৫</text><line x1="166" y1="81" x2="188" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="60" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="78" font-size="12" text-anchor="middle" fill="#64748b">২৬</text><line x1="204" y1="81" x2="226" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="60" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="253" y="78" font-size="12" text-anchor="middle" fill="#64748b">২৭</text>
<line x1="242" y1="81" x2="264" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="272" y="60" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="78" font-size="12" text-anchor="middle" fill="#64748b">২৮</text><line x1="280" y1="81" x2="302" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="60" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="314" y="63.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="329" y="78.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">২৯</text><rect x="348" y="60" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="367" y="78" font-size="12" text-anchor="middle" fill="#64748b">৩০</text><line x1="356" y1="81" x2="378" y2="66" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="87" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="10" y="90.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="25" y="105.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৩১</text><rect x="44" y="87" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩২</text><line x1="52" y1="108" x2="74" y2="93" stroke="#64748b" stroke-width="0.9"/>
<rect x="82" y="87" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="101" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৩</text><line x1="90" y1="108" x2="112" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="120" y="87" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৪</text><line x1="128" y1="108" x2="150" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="87" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৫</text>
<line x1="166" y1="108" x2="188" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="87" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৬</text><line x1="204" y1="108" x2="226" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="87" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="90.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="253" y="105.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৩৭</text><rect x="272" y="87" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="291" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৮</text><line x1="280" y1="108" x2="302" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="87" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="329" y="105" font-size="12" text-anchor="middle" fill="#64748b">৩৯</text><line x1="318" y1="108" x2="340" y2="93" stroke="#64748b" stroke-width="0.9"/><rect x="348" y="87" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="105" font-size="12" text-anchor="middle" fill="#64748b">৪০</text><line x1="356" y1="108" x2="378" y2="93" stroke="#64748b" stroke-width="0.9"/>
<rect x="6" y="114" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="10" y="117.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="25" y="132.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৪১</text><rect x="44" y="114" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪২</text><line x1="52" y1="135" x2="74" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="114" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="117.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="101" y="132.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৪৩</text><rect x="120" y="114" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪৪</text><line x1="128" y1="135" x2="150" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="114" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="177" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪৫</text><line x1="166" y1="135" x2="188" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="114" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="215" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪৬</text><line x1="204" y1="135" x2="226" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="114" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="117.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="253" y="132.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৪৭</text><rect x="272" y="114" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪৮</text><line x1="280" y1="135" x2="302" y2="120" stroke="#64748b" stroke-width="0.9"/>
<rect x="310" y="114" width="38" height="27" fill="#ede9fe" stroke="#94a3b8" stroke-width="1"/><text x="329" y="132" font-size="12" text-anchor="middle" fill="#64748b">৪৯</text><line x1="318" y1="135" x2="340" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="348" y="114" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="132" font-size="12" text-anchor="middle" fill="#64748b">৫০</text><line x1="356" y1="135" x2="378" y2="120" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="141" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="25" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫১</text>
<line x1="14" y1="162" x2="36" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="44" y="141" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫২</text><line x1="52" y1="162" x2="74" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="141" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="144.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="101" y="159.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৫৩</text><rect x="120" y="141" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="139" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫৪</text><line x1="128" y1="162" x2="150" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="141" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫৫</text><line x1="166" y1="162" x2="188" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="141" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫৬</text><line x1="204" y1="162" x2="226" y2="147" stroke="#64748b" stroke-width="0.9"/>
<rect x="234" y="141" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="253" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫৭</text><line x1="242" y1="162" x2="264" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="272" y="141" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="159" font-size="12" text-anchor="middle" fill="#64748b">৫৮</text><line x1="280" y1="162" x2="302" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="141" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="314" y="144.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="329" y="159.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৫৯</text><rect x="348" y="141" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="159" font-size="12" text-anchor="middle" fill="#64748b">৬০</text><line x1="356" y1="162" x2="378" y2="147" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="168" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="10" y="171.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="25" y="186.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৬১</text><rect x="44" y="168" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="63" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬২</text><line x1="52" y1="189" x2="74" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="168" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="101" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৩</text><line x1="90" y1="189" x2="112" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="120" y="168" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৪</text><line x1="128" y1="189" x2="150" y2="174" stroke="#64748b" stroke-width="0.9"/>
<rect x="158" y="168" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৫</text><line x1="166" y1="189" x2="188" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="168" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৬</text><line x1="204" y1="189" x2="226" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="168" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="171.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="253" y="186.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৬৭</text><rect x="272" y="168" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৮</text><line x1="280" y1="189" x2="302" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="168" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="329" y="186" font-size="12" text-anchor="middle" fill="#64748b">৬৯</text><line x1="318" y1="189" x2="340" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="348" y="168" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="367" y="186" font-size="12" text-anchor="middle" fill="#64748b">৭০</text><line x1="356" y1="189" x2="378" y2="174" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="195" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="10" y="198.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="25" y="213.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৭১</text><rect x="44" y="195" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭২</text><line x1="52" y1="216" x2="74" y2="201" stroke="#64748b" stroke-width="0.9"/>
<rect x="82" y="195" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="198.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="101" y="213.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৭৩</text><rect x="120" y="195" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭৪</text><line x1="128" y1="216" x2="150" y2="201" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="195" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="177" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭৫</text>
<line x1="166" y1="216" x2="188" y2="201" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="195" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭৬</text><line x1="204" y1="216" x2="226" y2="201" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="195" width="38" height="27" fill="#ede9fe" stroke="#94a3b8" stroke-width="1"/><text x="253" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭৭</text><line x1="242" y1="216" x2="264" y2="201" stroke="#64748b" stroke-width="0.9"/><rect x="272" y="195" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="291" y="213" font-size="12" text-anchor="middle" fill="#64748b">৭৮</text><line x1="280" y1="216" x2="302" y2="201" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="195" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="314" y="198.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="329" y="213.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৭৯</text><rect x="348" y="195" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="213" font-size="12" text-anchor="middle" fill="#64748b">৮০</text><line x1="356" y1="216" x2="378" y2="201" stroke="#64748b" stroke-width="0.9"/>
<rect x="6" y="222" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="25" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮১</text><line x1="14" y1="243" x2="36" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="44" y="222" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮২</text><line x1="52" y1="243" x2="74" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="222" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="86" y="225.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/>
<text x="101" y="240.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৮৩</text><rect x="120" y="222" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="139" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮৪</text><line x1="128" y1="243" x2="150" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="222" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮৫</text><line x1="166" y1="243" x2="188" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="222" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="215" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮৬</text><line x1="204" y1="243" x2="226" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="234" y="222" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="253" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮৭</text><line x1="242" y1="243" x2="264" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="272" y="222" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="240" font-size="12" text-anchor="middle" fill="#64748b">৮৮</text><line x1="280" y1="243" x2="302" y2="228" stroke="#64748b" stroke-width="0.9"/>
<rect x="310" y="222" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="314" y="225.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="329" y="240.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৮৯</text><rect x="348" y="222" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="240" font-size="12" text-anchor="middle" fill="#64748b">৯০</text><line x1="356" y1="243" x2="378" y2="228" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="249" width="38" height="27" fill="#ede9fe" stroke="#94a3b8" stroke-width="1"/><text x="25" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯১</text>
<line x1="14" y1="270" x2="36" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="44" y="249" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="63" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯২</text><line x1="52" y1="270" x2="74" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="82" y="249" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="101" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৩</text><line x1="90" y1="270" x2="112" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="120" y="249" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/>
<text x="139" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৪</text><line x1="128" y1="270" x2="150" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="158" y="249" width="38" height="27" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="177" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৫</text><line x1="166" y1="270" x2="188" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="196" y="249" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="215" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৬</text><line x1="204" y1="270" x2="226" y2="255" stroke="#64748b" stroke-width="0.9"/>
<rect x="234" y="249" width="38" height="27" fill="#ffffff" stroke="#94a3b8" stroke-width="1"/><rect x="238" y="252.5" width="30" height="20" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="253" y="267.3" font-size="13" text-anchor="middle" fill="#115e59" font-weight="700">৯৭</text><rect x="272" y="249" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="291" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৮</text><line x1="280" y1="270" x2="302" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="310" y="249" width="38" height="27" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/><text x="329" y="267" font-size="12" text-anchor="middle" fill="#64748b">৯৯</text>
<line x1="318" y1="270" x2="340" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="348" y="249" width="38" height="27" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="367" y="267" font-size="12" text-anchor="middle" fill="#64748b">১০০</text><line x1="356" y1="270" x2="378" y2="255" stroke="#64748b" stroke-width="0.9"/><rect x="6" y="6" width="380" height="270" fill="none" stroke="#1e293b" stroke-width="1.4"/><rect x="8" y="285" width="14" height="14" fill="#dbeafe" stroke="#94a3b8" stroke-width="1"/><text x="27" y="296" font-size="11.5" text-anchor="start" fill="#1e293b">২-এর গুণিতক</text><rect x="104" y="285" width="14" height="14" fill="#fef3c7" stroke="#94a3b8" stroke-width="1"/>
<text x="123" y="296" font-size="11.5" text-anchor="start" fill="#1e293b">৩-এর গুণিতক</text><rect x="200" y="285" width="14" height="14" fill="#fee2e2" stroke="#94a3b8" stroke-width="1"/><text x="219" y="296" font-size="11.5" text-anchor="start" fill="#1e293b">৫-এর গুণিতক</text><rect x="296" y="285" width="14" height="14" fill="#ede9fe" stroke="#94a3b8" stroke-width="1"/><text x="315" y="296" font-size="11.5" text-anchor="start" fill="#1e293b">৭-এর গুণিতক</text><rect x="8" y="307" width="22" height="16" rx="4" fill="#e6f4f1" stroke="#0f766e" stroke-width="1.4"/><text x="36" y="319.5" font-size="11.5" text-anchor="start" fill="#1e293b">সবুজ ঘর = মৌলিক সংখ্যা (কাটা পড়েনি);  কাটা দাগ = যৌগিক সংখ্যা</text><text x="36" y="337" font-size="11.5" text-anchor="start" fill="#1e293b">গোল দাগ দেওয়া ১ মৌলিকও নয়, যৌগিকও নয়</text>
</svg>

ছাঁকনিতে যে সংখ্যাগুলো টিকে রইল:

**২, ৩, ৫, ৭, ১১, ১৩, ১৭, ১৯, ২৩, ২৯, ৩১, ৩৭, ৪১, ৪৩, ৪৭, ৫৩, ৫৯, ৬১, ৬৭, ৭১, ৭৩, ৭৯, ৮৩, ৮৯, ৯৭**

অর্থাৎ ১ থেকে ১০০ পর্যন্ত মৌলিক সংখ্যা মোট **২৫টি**।

::: tip ৭ পর্যন্ত কেটেই থামলাম কেন?
৭-এর পরের মৌলিক সংখ্যা ১১। কিন্তু $১১ \times ১১ = ১২১$, যা ১০০-এর চেয়ে বড়। ১০০ বা তার ছোট কোনো যৌগিক সংখ্যাকে দুটি সংখ্যার গুণফল হিসেবে লিখলে অন্তত একটি সংখ্যা ১০ বা তার ছোট হবেই (দুটিই ১০-এর বড় হলে গুণফল ১০০ ছাড়িয়ে যেত)। আর ১০ পর্যন্ত মৌলিক সংখ্যা শুধু ২, ৩, ৫, ৭। তাই এই চারটির গুণিতক কাটলেই ১০০ পর্যন্ত সব যৌগিক সংখ্যা কাটা পড়ে যায়।
:::

::: warn
- **১ মৌলিক সংখ্যা নয়**, যৌগিকও নয়। মৌলিক সংখ্যা শুরু হয় ২ থেকে।
- **২ একমাত্র জোড় মৌলিক সংখ্যা।** বাকি সব জোড় সংখ্যা ২ দিয়ে ভাগ যায়, তাই যৌগিক।
- বিজোড় হলেই মৌলিক নয়: ৯, ১৫, ২১, ২৭, ৪৯, ৫১, ৫৭, ৮৭, ৯১ — এগুলো বিজোড় কিন্তু যৌগিক ($৫১ = ৩ \times ১৭$, $৫৭ = ৩ \times ১৯$, $৮৭ = ৩ \times ২৯$, $৯১ = ৭ \times ১৩$)।
:::

### সংখ্যা শ্রেণির নির্দিষ্ট সংখ্যা নির্ণয়

কোনো তালিকার পরের সংখ্যা বের করতে হলে প্রথম কাজ — **পাশাপাশি দুটি সংখ্যার পার্থক্য** (বড়টি থেকে ছোটটি বিয়োগ) লিখে ফেলা। পার্থক্যগুলো দেখলেই বেশিরভাগ সময় নিয়মটা ধরা পড়ে।

::: example উদাহরণ ১
সংখ্যাগুলোর পরবর্তী দুইটি সংখ্যা নির্ণয় করো: ৩, ১০, ১৭, ২৪, ৩১, …

::: sol
প্রথমে পাশাপাশি দুটি সংখ্যার পার্থক্য বের করি:

$১০ - ৩ = ৭,\quad ১৭ - ১০ = ৭,\quad ২৪ - ১৭ = ৭,\quad ৩১ - ২৪ = ৭$

<svg viewBox="0 0 506 80" width="460" data-caption="চিত্র: প্রতিবার পার্থক্য ৭ — তাই পরের দুটি সংখ্যা ৩৮ ও ৪৫">
<text x="8" y="25" font-size="12" text-anchor="start" fill="#475569">প্রদত্ত সংখ্যাগুলো</text><text x="8" y="67" font-size="12" text-anchor="start" fill="#475569">পাশাপাশি পদের পার্থক্য</text><text x="150" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৩</text><text x="200" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১০</text><text x="250" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১৭</text><text x="300" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">২৪</text><text x="350" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৩১</text><rect x="383" y="7" width="34" height="24" rx="5" fill="#fef3c7" stroke="#c2410c" stroke-width="1.2"/>
<text x="400" y="24" font-size="14" text-anchor="middle" fill="#c2410c" font-weight="700">৩৮</text><rect x="433" y="7" width="34" height="24" rx="5" fill="#fef3c7" stroke="#c2410c" stroke-width="1.2"/><text x="450" y="24" font-size="14" text-anchor="middle" fill="#c2410c" font-weight="700">৪৫</text><line x1="154" y1="33" x2="172" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="196" y1="33" x2="178" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="175" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৭</text><line x1="204" y1="33" x2="222" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="246" y1="33" x2="228" y2="49" stroke="#0f766e" stroke-width="1.1"/>
<text x="225" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৭</text><line x1="254" y1="33" x2="272" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="296" y1="33" x2="278" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="275" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৭</text><line x1="304" y1="33" x2="322" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="346" y1="33" x2="328" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="325" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৭</text><line x1="354" y1="33" x2="372" y2="49" stroke="#c2410c" stroke-width="1.1"/>
<line x1="396" y1="33" x2="378" y2="49" stroke="#c2410c" stroke-width="1.1"/><text x="375" y="66" font-size="13" text-anchor="middle" fill="#c2410c" font-weight="600">+৭</text><line x1="404" y1="33" x2="422" y2="49" stroke="#c2410c" stroke-width="1.1"/><line x1="446" y1="33" x2="428" y2="49" stroke="#c2410c" stroke-width="1.1"/><text x="425" y="66" font-size="13" text-anchor="middle" fill="#c2410c" font-weight="600">+৭</text><text x="484" y="24" font-size="14" text-anchor="middle" fill="#1e293b">…</text>
</svg>

প্রতিবার পার্থক্য ৭। অর্থাৎ নিয়ম হলো: আগের সংখ্যার সাথে ৭ যোগ করলে পরের সংখ্যা পাওয়া যায়।

$$\begin{aligned}
\text{পরবর্তী সংখ্যা} &= ৩১ + ৭ = ৩৮ \\
\text{তার পরবর্তী সংখ্যা} &= ৩৮ + ৭ = ৪৫
\end{aligned}$$

**উত্তর:** পরবর্তী দুইটি সংখ্যা ৩৮ ও ৪৫।
:::
:::

::: example উদাহরণ ২
সংখ্যাগুলোর পরবর্তী সংখ্যাটি নির্ণয় করো: ১, ৪, ৯, ১৬, ২৫, …

::: sol
পাশাপাশি দুটি সংখ্যার পার্থক্য বের করি:

$৪ - ১ = ৩,\quad ৯ - ৪ = ৫,\quad ১৬ - ৯ = ৭,\quad ২৫ - ১৬ = ৯$

<svg viewBox="0 0 456 80" width="456" data-caption="চিত্র: পার্থক্য প্রতিবার ২ করে বাড়ছে — তাই পরের পার্থক্য ১১, পরের সংখ্যা ৩৬">
<text x="8" y="25" font-size="12" text-anchor="start" fill="#475569">প্রদত্ত সংখ্যাগুলো</text><text x="8" y="67" font-size="12" text-anchor="start" fill="#475569">পাশাপাশি পদের পার্থক্য</text><text x="150" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১</text><text x="200" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৪</text><text x="250" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৯</text><text x="300" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১৬</text><text x="350" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">২৫</text><rect x="383" y="7" width="34" height="24" rx="5" fill="#fef3c7" stroke="#c2410c" stroke-width="1.2"/>
<text x="400" y="24" font-size="14" text-anchor="middle" fill="#c2410c" font-weight="700">৩৬</text><line x1="154" y1="33" x2="172" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="196" y1="33" x2="178" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="175" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৩</text><line x1="204" y1="33" x2="222" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="246" y1="33" x2="228" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="225" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৫</text><line x1="254" y1="33" x2="272" y2="49" stroke="#0f766e" stroke-width="1.1"/>
<line x1="296" y1="33" x2="278" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="275" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৭</text><line x1="304" y1="33" x2="322" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="346" y1="33" x2="328" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="325" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">+৯</text><line x1="354" y1="33" x2="372" y2="49" stroke="#c2410c" stroke-width="1.1"/><line x1="396" y1="33" x2="378" y2="49" stroke="#c2410c" stroke-width="1.1"/><text x="375" y="66" font-size="13" text-anchor="middle" fill="#c2410c" font-weight="600">+১১</text>
<text x="434" y="24" font-size="14" text-anchor="middle" fill="#1e293b">…</text>
</svg>

এবার পার্থক্যগুলো সমান নয়, কিন্তু সেগুলোও একটি নিয়ম মানছে: ৩, ৫, ৭, ৯ — প্রতিবার ২ করে বাড়ছে। তাই পরের পার্থক্য হবে $৯ + ২ = ১১\text{।}$

$$\text{পরবর্তী সংখ্যা} = ২৫ + (৯ + ২) = ২৫ + ১১ = ৩৬$$

**উত্তর:** পরবর্তী সংখ্যাটি ৩৬।

*আরেকভাবে দেখো:* $১ = ১^{২}$, $৪ = ২^{২}$, $৯ = ৩^{২}$, $১৬ = ৪^{২}$, $২৫ = ৫^{২}$ — সংখ্যাগুলো পরপর স্বাভাবিক সংখ্যার বর্গ। তাই পরের সংখ্যা $৬^{২} = ৩৬\text{।}$ দুইভাবেই একই উত্তর।
:::
:::

::: example উদাহরণ ৩
সংখ্যাগুলোর পরবর্তী সংখ্যাটি নির্ণয় করো: ১, ৫, ৬, ১১, ১৭, ২৮, …

::: sol
পার্থক্য বের করলে পাই ৪, ১, ৫, ৬, ১১ — এতে সরাসরি কোনো সহজ নিয়ম চোখে পড়ে না। তাই অন্য প্রশ্ন করি: পাশাপাশি দুটি সংখ্যা **যোগ** করলে কী হয়?

$১ + ৫ = ৬,\quad ৫ + ৬ = ১১,\quad ৬ + ১১ = ১৭,\quad ১১ + ১৭ = ২৮$

<svg viewBox="0 0 506 80" width="460" data-caption="চিত্র: পাশাপাশি দুটি সংখ্যার যোগফলই তার ঠিক পরের সংখ্যা — তাই পরের সংখ্যা ১৭ + ২৮ = ৪৫">
<text x="8" y="25" font-size="12" text-anchor="start" fill="#475569">প্রদত্ত সংখ্যাগুলো</text><text x="8" y="67" font-size="12" text-anchor="start" fill="#475569">পাশাপাশি দুটির যোগফল</text><text x="150" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১</text><text x="200" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৫</text><text x="250" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৬</text><text x="300" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১১</text><text x="350" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১৭</text><text x="400" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">২৮</text>
<rect x="433" y="7" width="34" height="24" rx="5" fill="#fef3c7" stroke="#c2410c" stroke-width="1.2"/><text x="450" y="24" font-size="14" text-anchor="middle" fill="#c2410c" font-weight="700">৪৫</text><line x1="154" y1="33" x2="172" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="196" y1="33" x2="178" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="175" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">৬</text><line x1="204" y1="33" x2="222" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="246" y1="33" x2="228" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="225" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">১১</text>
<line x1="254" y1="33" x2="272" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="296" y1="33" x2="278" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="275" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">১৭</text><line x1="304" y1="33" x2="322" y2="49" stroke="#0f766e" stroke-width="1.1"/><line x1="346" y1="33" x2="328" y2="49" stroke="#0f766e" stroke-width="1.1"/><text x="325" y="66" font-size="13" text-anchor="middle" fill="#0f766e" font-weight="600">২৮</text><line x1="354" y1="33" x2="372" y2="49" stroke="#c2410c" stroke-width="1.1"/><line x1="396" y1="33" x2="378" y2="49" stroke="#c2410c" stroke-width="1.1"/>
<text x="375" y="66" font-size="13" text-anchor="middle" fill="#c2410c" font-weight="600">৪৫</text><text x="484" y="24" font-size="14" text-anchor="middle" fill="#1e293b">…</text>
</svg>

দেখা যাচ্ছে, পরপর দুটি সংখ্যার যোগফলই তাদের ঠিক পরের সংখ্যা। তাই শেষ দুটি সংখ্যা যোগ করলেই পরের সংখ্যা পাব:

$$\text{পরবর্তী সংখ্যা} = ১৭ + ২৮ = ৪৫$$

**উত্তর:** পরবর্তী সংখ্যাটি ৪৫।
:::
:::

::: work কাজ (পৃষ্ঠা ৩)
০, ১, ১, ২, ৩, ৫, ৮, ১৩, ২১, ৩৪, … সংখ্যাগুলোকে ফিবোনাক্কি সংখ্যা বলা হয়। সংখ্যাগুলোতে কোনো প্যাটার্ন দেখতে পাও কি? পরবর্তী দশটি ফিবোনাক্কি সংখ্যা বের করো।

::: sol
**প্যাটার্ন:** হ্যাঁ, আছে। প্রথম দুটি সংখ্যা (০ ও ১) বাদে প্রতিটি সংখ্যা তার ঠিক **আগের দুটি সংখ্যার যোগফল**। যেমন: $০ + ১ = ১$, $১ + ১ = ২$, $১ + ২ = ৩$, $২ + ৩ = ৫$, $৮ + ১৩ = ২১$, <span class="nb" style="white-space:nowrap">$১৩ + ২১ = ৩৪\text{।}$</span>

এই নিয়মে শেষ দুটি সংখ্যা যোগ করে করে এগোই:

| আগের দুটির যোগ | নতুন সংখ্যা | আগের দুটির যোগ | নতুন সংখ্যা |
|---|---|---|---|
| $২১ + ৩৪$ | **৫৫** | $২৩৩ + ৩৭৭$ | **৬১০** |
| $৩৪ + ৫৫$ | **৮৯** | $৩৭৭ + ৬১০$ | **৯৮৭** |
| $৫৫ + ৮৯$ | **১৪৪** | $৬১০ + ৯৮৭$ | **১৫৯৭** |
| $৮৯ + ১৪৪$ | **২৩৩** | $৯৮৭ + ১৫৯৭$ | **২৫৮৪** |
| $১৪৪ + ২৩৩$ | **৩৭৭** | $১৫৯৭ + ২৫৮৪$ | **৪১৮১** |

**উত্তর:** পরবর্তী দশটি ফিবোনাক্কি সংখ্যা: ৫৫, ৮৯, ১৪৪, ২৩৩, ৩৭৭, ৬১০, ৯৮৭, ১৫৯৭, ২৫৮৪, ৪১৮১।
:::
:::

### স্বাভাবিক ক্রমিক সংখ্যার যোগফল নির্ণয়

::: easy এক এক করে যোগ না করে
ধরো, তুমি প্রথম দিন ১ টাকা, দ্বিতীয় দিন ২ টাকা, তৃতীয় দিন ৩ টাকা — এভাবে ১০ দিন মাটির ব্যাংকে টাকা জমালে। মোট কত জমল? $১ + ২ + ৩ + \cdots + ১০$ এক এক করে যোগ করা যায়, কিন্তু ১০০ দিন হলে? তখন একটা কৌশল লাগবে। কৌশলটা খুব সহজ: **সামনের একটি ও পেছনের একটি সংখ্যা নিয়ে জোড়া বাঁধো।**
:::

<svg viewBox="0 0 438 134" width="438" data-caption="চিত্র: প্রথম-শেষ, দ্বিতীয়-শেষের আগেরটি … এভাবে জোড়া বাঁধলে প্রতিটি জোড়ার যোগফল সমান">
<text x="30" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১</text><text x="51" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="72" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">২</text><text x="93" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="114" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৩</text><text x="135" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="156" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৪</text><text x="177" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text>
<text x="198" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৫</text><text x="219" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="240" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৬</text><text x="261" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="282" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৭</text><text x="303" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="324" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৮</text><text x="345" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text>
<text x="366" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">৯</text><text x="387" y="24" font-size="13" text-anchor="middle" fill="#64748b">+</text><text x="408" y="24" font-size="14" text-anchor="middle" fill="#1e293b" font-weight="700">১০</text><path d="M30,32 A189,70 0 0 0 408,32" fill="none" stroke="#0f766e" stroke-width="1.4"/><path d="M72,32 A147,56 0 0 0 366,32" fill="none" stroke="#1d4ed8" stroke-width="1.4"/><path d="M114,32 A105,42 0 0 0 324,32" fill="none" stroke="#b45309" stroke-width="1.4"/><path d="M156,32 A63,28 0 0 0 282,32" fill="none" stroke="#b91c1c" stroke-width="1.4"/><path d="M198,32 A21,14 0 0 0 240,32" fill="none" stroke="#6d28d9" stroke-width="1.4"/>
<text x="219" y="124" font-size="12.5" text-anchor="middle" fill="#1e293b">প্রতিটি জোড়ার যোগফল ১১; জোড়া ৫টি; মোট = ১১ × ৫ = ৫৫</text>
</svg>

১ থেকে ১০ পর্যন্ত সংখ্যাগুলোকে জোড়া বাঁধলে: $১ + ১০ = ১১$, $২ + ৯ = ১১$, $৩ + ৮ = ১১$, $৪ + ৭ = ১১$, $৫ + ৬ = ১১\text{।}$ মোট ৫টি জোড়া, প্রতিটির যোগফল ১১। তাই যোগফল $১১ \times ৫ = ৫৫\text{।}$

#### সূত্রটি কীভাবে এলো

ধরি, ১ থেকে ১০ পর্যন্ত ক্রমিক স্বাভাবিক সংখ্যাগুলোর যোগফল ক। একই যোগফল একবার সোজা ক্রমে, আরেকবার উল্টো ক্রমে লিখে দুটি লাইন উপর-নিচ যোগ করি:

$$\begin{array}{rcl}
\text{ক} &=& ১ + ২ + ৩ + \cdots + ৮ + ৯ + ১০ \\
\text{ক} &=& ১০ + ৯ + ৮ + \cdots + ৩ + ২ + ১ \\ \hline
২\text{ক} &=& ১১ + ১১ + ১১ + \cdots + ১১ + ১১ + ১১
\end{array}$$

উপর-নিচ প্রতিটি জোড়ার যোগফল $(১ + ১০) = ১১$, এবং এরকম জোড়া আছে ১০টি (যতগুলো পদ, ততগুলো)। তাই

$$\begin{aligned}
২\text{ক} &= (১ + ১০) \times ১০ \\
\text{বা, } \text{ক} &= \dfrac{(১ + ১০) \times ১০}{২} = \dfrac{১১ \times ১০}{২} = ৫৫
\end{aligned}$$

এখানে ১ হলো প্রথম সংখ্যা, ১০ হলো শেষ সংখ্যা, আর ১০টি হলো পদের সংখ্যা। তাই সাধারণভাবে:

::: formula ক্রমিক সংখ্যার যোগফল
$$\text{যোগফল} = \dfrac{(\text{প্রথম সংখ্যা} + \text{শেষ সংখ্যা}) \times \text{পদ সংখ্যা}}{২}$$

পাশাপাশি পদের পার্থক্য **সমান** হলেই (১ করে বাড়ুক, ৩ করে বাড়ুক বা ৫ করে বাড়ুক) এই সূত্র খাটে। কারণ উল্টো করে লিখে যোগ করলে তখনও প্রতিটি জোড়ার যোগফল (প্রথম সংখ্যা + শেষ সংখ্যা)-এর সমান হয় — এক লাইনে যতটা বাড়ে, অন্য লাইনে ঠিক ততটাই কমে।
:::

::: tip পদ সংখ্যা গোনার সহজ উপায়
১ থেকে শুরু করে ১ করে বাড়লে শেষ সংখ্যাটিই পদ সংখ্যা (১ থেকে ১০ পর্যন্ত ১০টি পদ)। অন্য ক্ষেত্রে:

$$\text{পদ সংখ্যা} = \dfrac{\text{শেষ সংখ্যা} - \text{প্রথম সংখ্যা}}{\text{পার্থক্য}} + ১$$

যেমন ৫, ৮, ১১, …, ৩২ তালিকায় পদ সংখ্যা $= \dfrac{৩২ - ৫}{৩} + ১ = ৯ + ১ = ১০\text{।}$
:::

::: warn
- সূত্রে ২ দিয়ে ভাগ করতে ভুলো না। (প্রথম + শেষ) × পদ সংখ্যা হলো যোগফলের **দ্বিগুণ**।
- পদ সংখ্যা গোনার সময় শেষে "+ ১" বাদ দিলে একটি পদ কম গোনা হয়। যেমন ৫ থেকে ৩২ পর্যন্ত ৩ করে লাফ দিতে হয় ৯ বার, কিন্তু পদ ১০টি।
- পার্থক্য সমান না হলে (যেমন ১, ৪, ৯, ১৬, …) এই সূত্র খাটবে না।
:::

::: work কাজ (পৃষ্ঠা ৪)
১ থেকে ১৫ পর্যন্ত ক্রমিক স্বাভাবিক সংখ্যাগুলোর যোগফল বের করে সূত্র প্রতিষ্ঠা করো।

::: sol
ধরি, যোগফল ক। সংখ্যাগুলো একবার সোজা ও একবার উল্টো ক্রমে লিখে যোগ করি:

$$\begin{array}{rcl}
\text{ক} &=& ১ + ২ + ৩ + \cdots + ১৩ + ১৪ + ১৫ \\
\text{ক} &=& ১৫ + ১৪ + ১৩ + \cdots + ৩ + ২ + ১ \\ \hline
২\text{ক} &=& ১৬ + ১৬ + ১৬ + \cdots + ১৬ + ১৬ + ১৬
\end{array}$$

এখানে ১৬ আছে ১৫ বার (কারণ পদ ১৫টি), এবং $১৬ = ১ + ১৫ =$ প্রথম সংখ্যা + শেষ সংখ্যা।

$$\begin{aligned}
২\text{ক} &= (১ + ১৫) \times ১৫ \\
\text{বা, } \text{ক} &= \dfrac{(১ + ১৫) \times ১৫}{২} \\
&= \dfrac{১৬ \times ১৫}{২} = \dfrac{২৪০}{২} = ১২০
\end{aligned}$$

এখানে ১ = প্রথম সংখ্যা, ১৫ = শেষ সংখ্যা, ১৫ = পদ সংখ্যা। সুতরাং সূত্রটি দাঁড়াল:

$$\text{যোগফল} = \dfrac{(\text{প্রথম সংখ্যা} + \text{শেষ সংখ্যা}) \times \text{পদ সংখ্যা}}{২}$$

**উত্তর:** যোগফল ১২০।

*যাচাই:* $১+২+৩+৪+৫ = ১৫$, $৬+৭+৮+৯+১০ = ৪০$, $১১+১২+১৩+১৪+১৫ = ৬৫$; মোট $১৫ + ৪০ + ৬৫ = ১২০\text{।}$ মিলে গেছে।
:::
:::

### প্রথম দশটি বিজোড় সংখ্যার (Odd Number) যোগফল নির্ণয়

প্রথম দশটি বিজোড় সংখ্যা হলো ১, ৩, ৫, ৭, ৯, ১১, ১৩, ১৫, ১৭, ১৯। এদের যোগফল:

$$১ + ৩ + ৫ + ৭ + ৯ + ১১ + ১৩ + ১৫ + ১৭ + ১৯ = ১০০$$

**জোড়া বেঁধে:** $১ + ১৯ = ২০$, $৩ + ১৭ = ২০$, $৫ + ১৫ = ২০$, $৭ + ১৩ = ২০$, $৯ + ১১ = ২০$ — এরকম ৫টি জোড়া। তাই যোগফল $৫ \times ২০ = ১০০\text{।}$

কিন্তু এখানে আরও সুন্দর একটি প্যাটার্ন আছে। ১ থেকে শুরু করে বিজোড় সংখ্যাগুলো একটি একটি করে যোগ করে দেখি:

| কয়টি বিজোড় সংখ্যা | যোগ | যোগফল | বর্গ আকারে |
|---|---|---|---|
| ১টি | $১$ | ১ | $১^{২}$ |
| ২টি | $১ + ৩$ | ৪ | $২^{২}$ |
| ৩টি | $১ + ৩ + ৫$ | ৯ | $৩^{২}$ |
| ৪টি | $১ + ৩ + ৫ + ৭$ | ১৬ | $৪^{২}$ |
| ৫টি | $১ + ৩ + ৫ + ৭ + ৯$ | ২৫ | $৫^{২}$ |

প্রতিবার যোগফল একটি পূর্ণবর্গ সংখ্যা — এবং **যতগুলো বিজোড় সংখ্যা যোগ করছি, যোগফল ঠিক সেই সংখ্যার বর্গ**।

#### চিত্র দিয়ে কারণটা বোঝা

<svg viewBox="0 0 412 134" width="412" data-caption="চিত্র: প্রতিবার নতুন বিজোড় সংখ্যক ছোট বর্গ ইংরেজি L-এর মতো করে বসালে আবার একটি বড় বর্গ তৈরি হয়">
<rect x="14" y="72" width="20" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.1"/><text x="24" y="110" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১</text><text x="24" y="126" font-size="11" text-anchor="middle" fill="#64748b">১ × ১ বর্গ</text><path d="M42,78 L60,78 M60,78 L56.5,79.9 M60,78 L56.5,76.1" fill="none" stroke="#64748b" stroke-width="1.2" stroke-linecap="round"/><rect x="74" y="72" width="20" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.1"/><rect x="94" y="72" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="74" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="94" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/>
<text x="94" y="110" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ + ৩ = ৪</text><text x="94" y="126" font-size="11" text-anchor="middle" fill="#64748b">২ × ২ বর্গ</text><path d="M122,78 L140,78 M140,78 L136.5,79.9 M140,78 L136.5,76.1" fill="none" stroke="#64748b" stroke-width="1.2" stroke-linecap="round"/><rect x="164" y="72" width="20" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.1"/><rect x="184" y="72" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="204" y="72" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="164" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="184" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/>
<rect x="204" y="52" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="164" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="184" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="204" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><text x="194" y="110" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ + ৩ + ৫ = ৯</text><text x="194" y="126" font-size="11" text-anchor="middle" fill="#64748b">৩ × ৩ বর্গ</text><path d="M232,78 L250,78 M250,78 L246.5,79.9 M250,78 L246.5,76.1" fill="none" stroke="#64748b" stroke-width="1.2" stroke-linecap="round"/><rect x="296" y="72" width="20" height="20" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.1"/>
<rect x="316" y="72" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="336" y="72" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="356" y="72" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="296" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="316" y="52" width="20" height="20" fill="#dbeafe" stroke="#1e293b" stroke-width="1.1"/><rect x="336" y="52" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="356" y="52" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="296" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/>
<rect x="316" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="336" y="32" width="20" height="20" fill="#fef3c7" stroke="#1e293b" stroke-width="1.1"/><rect x="356" y="32" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="296" y="12" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="316" y="12" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="336" y="12" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><rect x="356" y="12" width="20" height="20" fill="#fee2e2" stroke="#1e293b" stroke-width="1.1"/><text x="336" y="110" font-size="12" text-anchor="middle" fill="#1e293b" font-weight="600">১ + ৩ + ৫ + ৭ = ১৬</text>
<text x="336" y="126" font-size="11" text-anchor="middle" fill="#64748b">৪ × ৪ বর্গ</text>
</svg>

একটি ছোট বর্গ দিয়ে শুরু করো (১)। এর দুই পাশ ঘিরে ৩টি ছোট বর্গ বসালে $২ \times ২$ আকারের বড় বর্গ হয় — মোট ৪টি। তার দুই পাশ ঘিরে আরও ৫টি বসালে $৩ \times ৩$ বর্গ — মোট ৯টি। এরপর ৭টি বসালে $৪ \times ৪$ বর্গ — মোট ১৬টি।

অর্থাৎ প্রথম ২টি বিজোড় সংখ্যা যোগ করলে বর্গের প্রতি পাশে ২টি করে, প্রথম ৩টি যোগ করলে প্রতি পাশে ৩টি করে ছোট বর্গ থাকে। একইভাবে প্রথম ১০টি বিজোড় সংখ্যা যোগ করলে প্রতি পাশে ১০টি করে ছোট বর্গ থাকবে; মোট লাগবে $১০ \times ১০ = ১০^{২} = ১০০\text{টি}\text{।}$

::: formula বিজোড় সংখ্যার যোগফল
১ থেকে শুরু করে 'ক' সংখ্যক ক্রমিক স্বাভাবিক বিজোড় সংখ্যার যোগফল $= \text{ক}^{২}$

$$\underbrace{১ + ৩ + ৫ + ৭ + \cdots}_{\text{ক সংখ্যক পদ}} = \text{ক}^{২}$$

যেমন: প্রথম ৫০টি বিজোড় সংখ্যার যোগফল $= ৫০^{২} = ২৫০০\text{।}$
:::

::: tip ক-তম বিজোড় সংখ্যা কত?
বিজোড় সংখ্যাগুলো ১, ৩, ৫, ৭, … — এরা জোড় সংখ্যা ২, ৪, ৬, ৮, … থেকে ১ করে কম। তাই ক-তম বিজোড় সংখ্যা $= ২\text{ক} - ১\text{।}$ যেমন ১০ম বিজোড় সংখ্যা $= ২ \times ১০ - ১ = ১৯\text{।}$

উল্টোভাবে, শেষ বিজোড় সংখ্যাটি জানা থাকলে পদ সংখ্যা $= \dfrac{\text{শেষ সংখ্যা} + ১}{২}\text{।}$ যেমন $১ + ৩ + ৫ + \cdots + ৩৯$-এ পদ আছে $\dfrac{৩৯ + ১}{২} = ২০\text{টি}$, তাই যোগফল $২০^{২} = ৪০০\text{।}$
:::

::: warn
$\text{ক}^{২}$ সূত্রটি শুধু তখনই খাটে যখন বিজোড় সংখ্যাগুলো **১ থেকে শুরু** হয় এবং মাঝে কোনোটি বাদ পড়ে না। যেমন $৭ + ৯ + ১১$ এর যোগফল $৩^{২} = ৯$ নয়; এটি ২৭। এরকম ক্ষেত্রে (প্রথম + শেষ) × পদ সংখ্যা ÷ ২ সূত্র ব্যবহার করো: $\dfrac{(৭ + ১১) \times ৩}{২} = ২৭\text{।}$
:::

::: work কাজ (পৃষ্ঠা ৫)
যোগফল বের করো: $১ + ৪ + ৭ + ১০ + ১৩ + ১৬ + ১৯ + ২২ + ২৫ + ২৮ + ৩১$

::: sol
**ধাপ ১ — প্যাটার্ন দেখি:** $৪ - ১ = ৩$, $৭ - ৪ = ৩$, $১০ - ৭ = ৩$, … প্রতিবার পার্থক্য ৩। পার্থক্য সমান, তাই যোগফলের সূত্র ব্যবহার করা যাবে।

**ধাপ ২ — পদ সংখ্যা গুনি:** সংখ্যাগুলো গুনলে ১১টি। সূত্র দিয়েও মিলিয়ে নিই:

$$\text{পদ সংখ্যা} = \dfrac{৩১ - ১}{৩} + ১ = ১০ + ১ = ১১$$

**ধাপ ৩ — সূত্রে বসাই:** প্রথম সংখ্যা ১, শেষ সংখ্যা ৩১, পদ সংখ্যা ১১।

$$\begin{aligned}
\text{যোগফল} &= \dfrac{(\text{প্রথম সংখ্যা} + \text{শেষ সংখ্যা}) \times \text{পদ সংখ্যা}}{২} \\
&= \dfrac{(১ + ৩১) \times ১১}{২} \\
&= \dfrac{৩২ \times ১১}{২} = ১৬ \times ১১ = ১৭৬
\end{aligned}$$

**উত্তর:** ১৭৬

*যাচাই (জোড়া বেঁধে):* $১ + ৩১ = ৩২$, $৪ + ২৮ = ৩২$, $৭ + ২৫ = ৩২$, $১০ + ২২ = ৩২$, <span class="nb" style="white-space:nowrap">$১৩ + ১৯ = ৩২$</span> — ৫টি জোড়া, আর মাঝখানে একা রইল ১৬। মোট <span class="nb" style="white-space:nowrap">$৫ \times ৩২ + ১৬ = ১৬০ + ১৬ = ১৭৬\text{।}$</span>
:::
:::
