# অধ্যায় ১০ «স্থির বিদ্যুৎ» (Static Electricity) — checklist
PDF 275-302 = printed 270-297. p.N = PDF page (printed page in brackets). The worked examples are NOT numbered in the textbook (each is a প্রশ্ন/উত্তর under an "উদাহরণ" bar); labels E1…E9 are ours for cross-reference only — in the book cite the printed page, not "E1". Figures 10.01-10.16 (theory), 10.17-10.18 (questions). No numbered table. [calc] = recomputed by python.
The textbook uses আধান and চার্জ interchangeably, also পজিটিভ/ধনাত্মক, নেগেটিভ/ঋণাত্মক, তড়িৎ/বিদ্যুৎ, বিভব/পটেনশিয়াল/ভোল্টেজ, ধারক/ক্যাপাসিটর.

## p.275 (২৭০) — chapter opening
- Photo: lightning. Two everyday events caused by static electricity: (1) after combing hair in winter the comb attracts small bits of paper; (2) বজ্রপাত in a storm, flash + huge sound.
- Everything is made of atoms; nucleus at the centre, electrons moving outside. Electron charge ঋণাত্মক, nucleus charge ধনাত্মক. If one or more electrons are separated from the atom, স্থির বিদ্যুৎ is produced. The chapter also treats the force between two charges.

## p.276 (২৭১) — শিখনফল (10 bullets)
১ পরমাণু গঠনের ভিত্তিতে আধান প্রাপ্তির মৌলিক কারণ; ২ ঘর্ষণ ও আবেশ প্রক্রিয়ায় আধান প্রাপ্তি; ৩ তড়িৎবীক্ষণ যন্ত্রের সাহায্যে আধান শনাক্ত; ৪ কুলম্বের সূত্র ব্যবহার করে তড়িৎ বল পরিমাপ; ৫ তড়িৎ ক্ষেত্র সৃষ্টির কারণ; ৬ তড়িৎ বলরেখার দিক তড়িৎ ক্ষেত্রের দিককে কেমনভাবে নির্দেশ করে; ৭ তড়িৎ বিভব; ৮ তড়িৎ শক্তি সংরক্ষণে ধারকের কার্যক্রম; ৯ স্থির তড়িৎ ব্যবহার; ১০ স্থির তড়িৎজনিত বিপজ্জনক ঝুঁকি হতে রক্ষার কৌশল।

## p.277 (২৭২) — ১০.১ আধান বা চার্জ (Charge)
- Three opening events: comb attracts paper (আকর্ষণ); in cold countries in dry winter a baby crawling on a carpet has its hair standing up, as if one hair pushes another (বিকর্ষণ); lightning on a stormy night. The same thing is behind all three: চার্জ বা আধান.
- 118 different elements known so far; [printed: only ৪০টি have a stable atom (one or more isotopes) — a misprint, see NOTE]. Lakhs of different molecules are made from these few atoms. Examples: 1 O + 2 H → পানি; 1 Na + 1 Cl → লবণ; 1 C + 4 H → মিথেন গ্যাস. Analogy: Bangla has only পঞ্চাশটা বর্ণ but thousands of words.
- পরমাণু = গাঠনিক একক / বিল্ডিং ব্লক (Building Block). Centre: small নিউক্লিয়াস of প্রোটন + নিউট্রন, electrons around. প্রোটন ধনাত্মক/পজিটিভ, নিউট্রন no charge, ইলেকট্রন ঋণাত্মক/নেগেটিভ. Proton and electron charge equal and opposite, magnitude 1.6×10⁻¹⁹ Coulomb.
- Number of protons in nucleus = number of electrons outside → total charge zero → atom is বিদ্যুৎ নিরপেক্ষ / নিস্তড়িৎ / নিউট্রাল.
- Hydrogen (simplest): nucleus is one proton, one electron. Helium: 2 protons + 2 neutrons, 2 electrons. Nuclei generally have as many neutrons as protons or more. Only ¹H (no neutron) and helium-3 (³He) have more protons than neutrons.
- NOTE: "৪০টি" stable elements contradicts accepted fact (80; the Latin digits "80" look like Bangla ৪০, so it is almost surely a typesetting slip). Do NOT print the number 40 as a fact: say "এদের অল্প কিছু/সবগুলো স্থায়ী নয়" or omit the count.

## p.278 (২৭৩)
- Electrons are not all in one কক্ষপথ; one orbit fills, then electrons go to the next (চিত্র ১০.০১). Inner-orbit electrons are held very strongly; in some atoms outer-orbit electrons can be separated with a little effort. One way of separating electrons: ঘর্ষণ.
- **চিত্র ১০.০১** একটি আরগনের পরমাণুর মডেল। এক কক্ষপথ পূর্ণ করে ইলেকট্রন পরের কক্ষপথে যায়। — three concentric circles, red nucleus at centre, electrons as blue dots: 2 (inner; top & bottom), 8 (middle), 8 (outer), total 18. Labels: ইলেকট্রন, নিউক্লিয়াস.
- **আয়নিত / আহিত**: normally equal protons and electrons. Remove one outer electron → protons exceed electrons → one positive charge; remove two → two positive charges; the atom is then আয়নিত বা আহিত. Likewise if one or two free electrons attach to the atom → total charge negative (negatively ionised).
- Electron arrangement in orbits has definite rules (see the chemistry book).
- **বিদ্যুৎ সুপরিবাহী**: one or two electrons of the last orbit are almost free and move easily through the whole material: ধাতব পদার্থ — সোনা, রুপা, তামা. **বিদ্যুৎ অপরিবাহী**: no free electrons, those present are strongly bound: কাঠ, প্লাস্টিক, কাচ, রাবার.

## p.279 (২৭৪) — ১০.২ ঘর্ষণে স্থির বিদ্যুৎ তৈরি (Static Electricity due to Friction)
- কাচ + সিল্ক: electrons go from কাচ to সিল্ক → কাচ পজিটিভ, সিল্ক নেগেটিভ. Reason: silk's আসক্তি (affinity) for electrons is greater than glass's.
- প্লাস্টিক + ফ্লানেল (বা পশমি কাপড়): electrons go from ফ্লানেল to প্লাস্টিক → প্লাস্টিক নেগেটিভ, ফ্লানেল পজিটিভ. Reason: plastic attracts electrons more than flannel.
- **চিত্র ১০.০২** কাচকে সিল্ক দিয়ে এবং প্লাস্টিককে ফ্লানেল দিয়ে ঘষে পজিটিভ ও নেগেটিভ চার্জ গঠন করা যায়। Labels: কাচ (+), সিল্ক (−), প্লাস্টিক (−), ফ্লানেল (+); hands rubbing.
- **Experiment (চিত্র ১০.০৩)**: (1) two glass pieces charged + with silk; hang one by an insulating silk thread, bring the other near → the hanging one is repelled, moves away. (2) two plastic pieces charged − : hang one by silk thread, bring other near → repel. (3) plastic rod hanging, bring + glass rod → attract.
- Contrast with মহাকর্ষ বল: only one kind of force (attraction) because there is only one kind of mass, no negative mass. Here two kinds of charge and two kinds of force.

## p.280 (২৭৫)
- **Conclusion**: একই ধরনের চার্জ বিকর্ষণ করে, ভিন্ন ভিন্ন চার্জ আকর্ষণ করে।
- **চিত্র ১০.০৩** একই ধরনের চার্জ বিকর্ষণ করে এবং বিপরীত ধরনের চার্জ আকর্ষণ করে। Three panels, hanging bar on thread with rotation arrow, hand-held bar: (+ hanging, + in hand; arrow away), (− hanging, − in hand; arrow away), (− hanging, + in hand; arrow towards the held rod).

### ১০.৩ বৈদ্যুতিক আবেশ (Electrical Induction)
- Puzzle: comb has negative charge and attracts paper; but opposite charges attract and the paper bits have no charge — why attracted? Because of **বৈদ্যুতিক আবেশ**: bringing a charged object near an uncharged object makes a kind of charge arise in the uncharged one.
- **চিত্র ১০.০৪ description**: metal sphere on an insulating stand; glass rubbed with silk (+) brought near: sphere's negative charges are attracted to the near side, positives move to the far side; + rod and − near part attract each other.

## p.281 (২৭৬)
- **চিত্র ১০.০৪** চার্জবিহীন বস্তুর কাছে চার্জসহ বস্তু আনা হলে বিপরীত চার্জ আবেশিত হয়। Left: neutral sphere, ± pairs scattered. Right: hand with + rod near the left of the sphere, − on the left side, + on the right side; both on wooden stands (no printed labels).
- Comb and paper explained: negative comb near paper → near part gets positive induced charge, far part negative. Near + is attracted, far − is repelled; since + is nearer, attraction > repulsion → paper jumps to the comb (চিত্র ১০.০৫).
- After sticking, the bits almost at once fly off: on touching, the paper no longer stays induced; it fills with the comb's negative charge, becomes negative itself, is repelled and jumps down.
- **চিত্র ১০.০৫** শীতকালে চিরুনি দিয়ে চুল আঁচড়ে ছোট কাগজের কাছে ধরলে সেগুলো আকর্ষণ অনুভব করে। (comb, paper bits)

## p.282 (২৭৭)
- জলীয় বাষ্প in air makes stored charge leak away fast → these experiments work much better in winter.
- **E1 (উদাহরণ, পৃ ২৭৭)** প্রশ্ন: দুটি ধাতব গোলক রয়েছে। একটি পজিটিভ চার্জযুক্ত কাচের দণ্ড দিয়ে দুটি গোলকে কি দুই রকমের চার্জ তৈরি করতে পারবে? উত্তর: হ্যাঁ, চিত্র ১০.০৬-এ যেভাবে দেখানো হয়েছে সেভাবে দুটো গোলকে ভিন্ন চার্জ আবেশিত করে আলাদা করা সম্ভব।
- **চিত্র ১০.০৬** দুটি ধাতব গোলককে একসাথে রেখে তাদের ভেতরে ভিন্ন চার্জ আবেশিত করা সম্ভব। Left pair: spheres touching, + rod near the left sphere; left sphere − on its left side, right sphere + on its right side. Right pair: spheres separated; left one all −, right one all +, spread over. (Steps: touch spheres → bring + rod near one → separate the spheres while the rod is still there → take the rod away.)
- Three opening events explained: (1) comb — done; (2) baby: rubbing on the carpet charges its body, the charge spreads into the hair, every hair has the same charge, like charges repel → hairs push apart and stand up; (3) lightning: friction of cloud with cloud separates charge; a huge charge in the cloud induces opposite charge below; sometimes so much that it breaks through the air and joins with the cloud = **বজ্রপাত** (চিত্র ১০.০৭).

## p.283 (২৭৮) — ১০.৩.১ তড়িৎবীক্ষণ যন্ত্র (Electroscope)
- **চিত্র ১০.০৭** মেঘ থেকে বিপুল পরিমাণ চার্জ যখন মাটিতে নেমে আসে তাকে আমরা বজ্রপাত বলি। Cloud: + along the top, − along the bottom; branching lightning to the ground, + signs near the channel. (Belongs to the lightning explanation of p.282 → part 10.3.)
- Very good, simple instrument for testing static electricity. Construction: two very light পাত of সোনা, অ্যালুমিনিয়াম or other metal, attached by a সুপরিবাহী দণ্ড to a ধাতব চাকতি; the whole held by an অপরিবাহী ছিপি in a কাচের বোতল, so it can be seen from outside but air etc. does not disturb the thin leaves.
- **চার্জ আহিতকরণ** (by contact): glass rubbed with silk (+) touched to the disc → some charge goes to the disc, spreads through rod and gold leaves → leaves both + → repel → gap. Comb rubbed with flannel (−) touched → negative charge spreads to the leaves → gap.
- **চিত্র ১০.০৮** ইলেকট্রোস্কোপে চার্জের উপস্থিতির কারণে সূক্ষ্ম ধাতব পাত পরস্পর থেকে সরে যায়। + rod held near (not touching) the disc, disc − (near the rod side), stopper, rod, bottle, leaves + and apart. No printed labels; ours should carry: ধাতব চাকতি, অপরিবাহী ছিপি, সুপরিবাহী দণ্ড, কাচের বোতল, সোনার পাত, আহিত কাচ দণ্ড. The figure illustrates INDUCTION (p.284).
- **চার্জের প্রকৃতি বের করা** (starts here): first give the disc a KNOWN charge …

## p.284 (২৭৯)
- … e.g. + from glass rubbed with silk. Then touch the disc with the unknown object: leaves' gap decreases → the unknown charge is নেগেটিভ; gap increases → পজিটিভ.
- **চার্জের আবেশ** (without touching): + rod near the disc → − charge induced on the disc (চিত্র ১০.০৮); these − charges come from the other parts of the electroscope, so the leaves become + and separate. With a − object the leaves also separate, this time because of − charge collected there.
- **ভাবনার প্রশ্ন (boxed)**: বর্ষাকালে স্থির বিদ্যুতের পরীক্ষাগুলো ঠিক করে কাজ করে না কেন? (answer from p.282: water vapour in the air carries the charge away quickly.)

### ১০.৪ বৈদ্যুতিক বল (Electric Force)
- How much attraction/repulsion? বিজ্ঞানী কুলম্ব found the force between two বিন্দু চার্জ. Similar law already seen: Newton's gravitation F = G m₁m₂/r².
- **চিত্র ১০.০৯** দুটি চার্জ q₁ এবং q₂ এর ভেতর বল F, আকর্ষণ এবং বিকর্ষণ দুই-ই হতে পারে। Line with end points q₁, q₂, distance r.

## p.285 (২৮০)
- Replace m₁, m₂ by q₁, q₂ and G by k → **কুলম্বের সূত্র F = k q₁q₂/r²** (boxed). F বল (N); q₁, q₂ চার্জ (কুলম্ব C); r দূরত্ব (m); k ধ্রুবক, k = 9×10⁹ Nm²/C².
- **কুলম্ব**: চার্জের একক; চার্জের প্রবাহ = বৈদ্যুতিক প্রবাহ/কারেন্ট, unit অ্যাম্পিয়ার; এক সেকেন্ডব্যাপী এক অ্যাম্পিয়ার কারেন্ট প্রবাহিত হলে প্রবাহিত চার্জের পরিমাণ এক কুলম্ব (C).
- ইলেকট্রনের চার্জ −1.6×10⁻¹⁹ C; প্রোটনের চার্জ +1.6×10⁻¹⁹ C.
- **Sign rule**: both + or both − → F positive → বিকর্ষণ; one +, one − → F negative → direction changes → আকর্ষণ.
- **E2 (উদাহরণ, পৃ ২৮০-২৮১)** প্রশ্ন: একটি +1 কুলম্ব চার্জ এবং একটি −1 কুলম্ব চার্জ 10 cm দূরে রাখা হলো। দুটো চার্জের ভেতর বল কতটুকু? (চিত্র ১০.১০ a) q₁ = 1 C, q₂ = −1 C, r = 10 cm = 0.10 m, k = 9×10⁹. উত্তর: F = −9×10¹¹ N (attract). [calc ok]

## p.286 (২৮১)
- **চিত্র ১০.১০** (a) 10 cm দূরে অবস্থিত +1 C এবং −1 C চার্জ: circles +1C, −1C joined by a line "10 cm", force arrows F pointing inward to each other. (b) 1 m দূরে অবস্থিত +9 C এবং +16 C চার্জ: on a line +9 C, +q C, +16 C; dimensions 1m (total), x (from +9 C to q), 1−x (from q to +16 C).
- **E3 (পৃ ২৮১)** প্রশ্ন: একটি +9 C এবং +16 C চার্জ 1 m দূরে রাখা হয়েছে। এখন তৃতীয় একটি চার্জ +q এমনভাবে দুটি চার্জের মাঝখানে রাখো যেন সেটি কোনো বল অনুভব না করে। Solution: +9 C pushes right, +16 C pushes left; k(+9)q/x² = k(+16)q/(1−x)² → 9(1−x)² = 16x² → 7x²+18x−9 = 0 → (7x−3)(x+3) = 0 → x = 0.43 কিংবা −3. x must be between 0 and 1 → **x = 0.43 (m from +9 C)**. [calc: 3/7 = 0.4286]
- **নিজে চিন্তা করো** (in brackets): x যদি −3 হয় তাহলে কী হবে? (x = −3 is 3 m on the outer side of +9 C: distances 3 m and 4 m, the two forces are equal in size, 9/9 = 16/16, but BOTH push the same way, so they add, not cancel.)

## p.287 (২৮২)
- **E4 (পৃ ২৮২)** প্রশ্ন: হাইড্রোজেন পরমাণুর কেন্দ্রে একটা প্রোটন এবং বাইরে একটা ইলেকট্রন থাকে। প্রোটনের চার্জ +1.6×10⁻¹⁹ C, ইলেকট্রনের −1.6×10⁻¹⁹ C, নিউক্লিয়াস থেকে ইলেকট্রনের কক্ষপথের দূরত্ব 0.5×10⁻⁸ m হলে তাদের ভেতরে আকর্ষণ কতটুকু? উত্তর: F = −9.22×10⁻¹² N; negative = attraction. [calc −9.216×10⁻¹² ok with the printed radius; true radius is ~0.5×10⁻¹⁰ m, i.e. 0.5×10⁻⁸ cm. Keep the textbook's data and answer.]
- **E5 (পৃ ২৮২-২৮৩)** প্রশ্ন: পৃথিবীতে এবং চাঁদে কী পরিমাণ চার্জ জমা রাখলে মহাকর্ষ বল শূন্য হয়ে চাঁদ কক্ষপথ থেকে ছুটে বের হয়ে যাবে? F_G = G mM/r²; G = 6.67×10⁻¹¹ Nkg⁻²m², চাঁদের ভর m = 7.35×10²² kg, পৃথিবীর ভর M = 5.97×10²⁴ kg, r = 3.84×10⁵ km = 3.84×10⁸ m → F_G = 1.98×10²⁰ N.

## p.288 (২৮৩)
- E5 cont.: equal charge q on both: F_E = 9×10⁹ q²/(3.84×10⁸)² NC⁻²; F_G = F_E → q² = 3.24×10²⁷ C², **q = 5.69×10¹³ C**; number of electrons n = q/e = 5.69×10¹³/1.6×10⁻¹⁹ = 3.56×10³²; electron mass 9.11×10⁻³¹ kg → total 324 kg. অর্থাৎ পৃথিবী পৃষ্ঠে এবং চাঁদে মাত্র 324 kg ইলেকট্রন রেখে দিতে পারলে চাঁদ কক্ষপথ থেকে ছুটে বের হয়ে যাবে (একটা মাঝারি গরুর ভরের সমান)। [calc ok: 1.985×10²⁰, 5.696×10¹³, 324.3; 324 kg on EACH body]

### ১০.৫ তড়িৎ ক্ষেত্র (Electric Field)
- Analogy: for gravity we found মাধ্যাকর্ষণজনিত ত্বরণ (g) once and multiplied by mass to get force. Likewise define তড়িৎ ক্ষেত্র, multiply by charge q to get force F. Any charge q creates a তড়িৎ ক্ষেত্র around it.
- **E = k q/r²** (boxed): তড়িৎ ক্ষেত্র বা ক্ষেত্র প্রাবল্যের মান at distance r. (MCQ 3 calls it তড়িৎ তীব্রতা.)

## p.289 (২৮৪)
- Charge q placed in the field feels **F = Eq**. F ভেক্টর, q স্কেলার → E ভেক্টর; একক N/C.
- **Derivation to spell out**: E = F/q (force per unit charge); from Coulomb's law F = k q q′/r² on q′ → E = F/q′ = k q/r².
- **তড়িৎ বলরেখা**: field is invisible; completely কাল্পনিক রেখা drawn to show it; first done by মাইকেল ফ্যারাডে. Real lines spread in 3 dimensions, shown in a plane.
- **চিত্র ১০.১১** পজিটিভ চার্জ থেকে বলরেখা চারদিকে ছড়িয়ে পড়ে এবং নেগেটিভ চার্জের দিকে বলরেখা কেন্দ্রীভূত হয়। Two radial patterns of 16 lines: + (arrows out), − (arrows in).
- **Rules for drawing**: (a) lines come out of + and converge on −; tangent to the line at a point = direction of the electric field there. (b) the greater the charge, the more lines per unit আয়তন/ক্ষেত্রফল. (c) the closer the lines, the larger the field. (d) lines of one charge never pass over (cross) lines of another charge.

## p.290 (২৮৫)
- **চিত্র ১০.১২** (a) বিপরীত এবং (b) সমচার্জের জন্য তৈরি বলরেখা। (a) − on top, + at bottom; lines go from + to −, dense between, outer ones curve out; (b) two + one above the other; lines bend away from each other, empty region in the middle.
- (a): lines of one charge end on the other; where the field is stronger there are more lines; picture feels like the charges pull each other. (b): feels like pushing each other; in the middle the two fields cancel, few lines, and there is a point in the middle where the field is ZERO. If both were negative, only the direction of the lines would change, everything else the same.

## p.291 (২৮৬)
- **E6 (উদাহরণ, পৃ ২৮৬)** প্রশ্ন: 5 C চার্জের জন্য 10 m দূরে তড়িৎ ক্ষেত্রের মান কত? উত্তর: E = 9×10⁹×5/10² = **4.5×10⁸ N/C**. [ok]
- **E7 (পৃ ২৮৬)** প্রশ্ন: 3 C চার্জের একটি বস্তু 10 N বল অনুভব করছে, ঐ জায়গায় তড়িৎ ক্ষেত্রের মান কত? উত্তর: F = qE → E = F/q = 10 N/3 C = **3.33 N/C**.
- **E8 (পৃ ২৮৬)** প্রশ্ন: চার্জ এবং তার দ্বিগুণ পরিমাণ বিপরীত চার্জ থাকলে তার বলরেখা কেমন হয়? উত্তর: চিত্র ১০.১৩.
- **চিত্র ১০.১৩** চার্জ এবং দ্বিগুণ পরিমাণ বিপরীত চার্জের জন্য বলরেখা। −2q (left, blue), +q (right, red). All lines leaving +q (half as many) end on −2q; the other half of −2q's lines come in from infinity on the left/top/bottom. Printed figure also shows one line on the axis going right from +q. (−2q must have twice as many lines as +q. Compute the lines numerically.)

## p.292 (২৮৭) — ১০.৬ তড়িৎ বিভব (Electric Potential)
- In a field E a charge q feels F = qE. Near a positive charge q a small positive charge q₀ feels repulsion; to bring the small টেস্ট চার্জ q₀ along a straight line to distance r, work must be done against the repulsion. The closer to q, the greater the repulsion and the work. By Coulomb's law, at infinite distance no force acts.
- **চিত্র ১০.১৪** একটি ধনাত্মক আধান q থেকে r দূরত্বে একটি ক্ষুদ্র টেস্ট চার্জ q₀ কে আনা হলো। q with 16 radial outward lines; q₀ on the horizontal line to the right, labels টেস্ট চার্জ, বিকর্ষণ বল (arrow to the right), distance r.
- **Definition তড়িৎ বিভব V**: if W is the work done to bring a very small positive test charge q₀ সমবেগে from infinity to distance r from charge q, the work per unit test charge is the electric potential at that point due to q. Formula V = V(r) = W/q₀. [PRINTED as W/q — the text says "প্রতি একক টেস্ট চার্জের জন্য", so the denominator must be the test charge q₀; a notation slip.]

## p.293 (২৮৮)
- For a point charge (from Coulomb's law it can be shown; the textbook gives no derivation): **V(r) = k q/r**. তড়িৎ বিভব স্কেলার রাশি.
- **একক**: SI unit Volt (V). If 1 J of work is done in bringing 1 C positive charge from infinity to a point, the potential there is 1 V: 1 V = 1 J/1 C = J C⁻¹.
- **১০.৬.১ বিভব পার্থক্য (Potential Difference)**: warning on lines "বিপজ্জনক দশ হাজার ভোল্ট"; ইলেকট্রিক শক: where the potential is higher, touching it, your body's potential is lower → charge flows into your body; the size of this flow decides the harm. The touched thing may be at + or − potential: in one case charge (electrons) leave your body, in the other they come in; both are current, only direction differs.
- Charge flows because of বিভব পার্থক্য, not because of the value of বিভব. কাক on a high-voltage wire: wire and crow at equal potential → no shock. Workers from a helicopter work with bare hands on 10 000 or 20 000 V lines: being in the air, their body takes the wire's voltage → no difference → no charge flows.

## p.294 (২৮৯)
- The difference of voltage matters, not its value.
- **পৃথিবীর বিভব শূন্য** ধরা হয়: the Earth is so huge that giving it or taking from it some charge does not change its potential; everything is measured relative to it.
- **ভূমির সাথে লাগানো (Earthing)**: heavy electrical equipment is always well connected to the ground so that in an accident a large charge quickly and safely goes to earth, harming no one.

### ১০.৭ ধারক (Capacitor)
- Charge given to a metal/conductor → it becomes চার্জিত/আহিত and reaches সমবিভব (Equipotential). Other charged bodies nearby induce charge in it; so a conductor's potential also depends on things around it.
- Analogy: heat ↔ charge, তাপমাত্রা ↔ বিভব, তাপ ধারণ ক্ষমতা ↔ ধারকত্ব. High heat capacity: much heat, small temperature rise; low: small heat, big rise.
- **ধারকত্ব**: the property of a পরিবাহী ব্যবস্থা (System of Conductors) that decides how much its potential rises when charge is given; that system = **ধারক (Capacitor)**. একক ফ্যারাড (F). More capacitance: much charge, small rise of potential; small capacitance: little charge, big rise.
- **V = Q/C** (Q চার্জ C, C ধারকত্ব F, V বিভব V) — example given of a spherical capacitor. For a metal sphere of radius r: **C = r/k** (from V = kQ/r; textbook states without derivation).

## p.295 (২৯০)
- **চিত্র ১০.১৫** সমান্তরাল ধাতব প্লেট দিয়ে তৈরি ক্যাপাসিটর। Upper plate +, lower plate −, field arrows from upper to lower, wires to a battery (upper plate to the top terminal, lower plate to the bottom).
- Most familiar, simple and useful capacitor: two metal plates side by side. One ধনাত্মক, other ঋণাত্মক → electric field between them, in which energy is stored.
- **শক্তি = ½CV²** (boxed); C ধারকত্ব (F), V ভোল্টেজ (V), শক্তি (J).
- **E9 (উদাহরণ, পৃ ২৯০)** প্রশ্ন: একটা 20 μF ধারকে 10 V বৈদ্যুতিক বিভব দেওয়া হয়, তাহলে সেখানে কী পরিমাণ শক্তি সঞ্চিত থাকবে? উত্তর: ½×20×10⁻⁶×10² J = 10⁻³ J = **1 mJ**. [ok]

## p.296 (২৯১) — ১০.৮ স্থির বিদ্যুতের ব্যবহার (Uses of Static Electricity)
- Almost everywhere চলবিদ্যুৎ is used (next chapter), but in special places static electricity is still used:
- **১০.৮.১ ফটোকপি** — process: (1) light on the written page; its image is cast on a special রোলার; (2) static charge forms on the roller in the shape of the writing; (3) roller touches fine powder-like ink (কালি) → black ink sticks where charge is; (4) pressed on a new white sheet, ink is transferred; (5) heat fixes the ink so that it does not smudge.
- **১০.৮.২ ভ্যান ডি গ্রাফ মেশিন** — very high potential made with static electricity: (1) charge sprayed on a turning অপরিবাহী বেল্ট; (2) belt carries it into a ধাতব গোলক; (3) a স্পর্শক takes the charge from the belt to the sphere. Why it always works: charge flows from higher to lower potential; inside the metal sphere the potential always equals the sphere's; the extra charge on top of the belt creates extra voltage, so it is always above the sphere's voltage → charge inside always goes to the sphere's surface. A huge charge accumulates → very high potential.
- **চিত্র ১০.১৬** ভ্যান ডি গ্রাফ মেশিন। Labels: ধাতব গোলক (open below, + all around outside), স্পর্শক, অপরিবাহী বেল্ট, স্থির বিদ্যুৎ স্প্রে (bottom right, connected to a box = source). Two pulleys (upper inside the sphere, lower); right side of the belt goes UP carrying +, left side goes DOWN; charge from the contact comb to the sphere.

## p.297 (২৯২)
- **১০.৮.৩ জ্বালানি ট্রাক** — petrol/fuel trucks must avoid a sudden spark, which could cause an explosion. Friction of the wheels with the road can create static electricity. So a শিকল hangs from the tank behind, dragging on the road, and any charge goes to the ground at once.
- **১০.৮.৪ ইলেকট্রনিকস** — cold countries: very little water vapour, strong static effects. Some আইসি (Integrated Circuit) can be destroyed by a small voltage difference on their pins; just touching by hand can destroy a costly IC or circuit board. Protection: the whole table top of conducting material connected to the ground, and the worker's hand joined to the ground by a conducting স্ট্র্যাপ.
- **১০.৮.৫ বজ্রপাত ও বজ্রনিরোধক** — as water vapour rises while clouds form, friction frees some electrons, which collect in the LOWER clouds; the upper clouds lack electrons → ধনাত্মক. Charge large enough → big spark inside the cloud = বিজলি চমকানো. Sometimes so much charge that it ionises the air and comes down to the ground fast = বজ্রপাত. Passing through air it ionises it; great heat, light and sound; terrible damage where it arrives.
- Current of the order of লক্ষ অ্যাম্পিয়ার; air temperature 20 to 30 হাজার ডিগ্রি সেলসিয়াস, higher than the Sun's surface.

## p.298 (২৯৩)
- That temperature → নীলাভ সাদা flash. Heated air swells and spreads outward, next moment outside air fills the empty space; all in a very short time → গগনবিদারী শব্দ. If air moves faster than sound it is a **শকওয়েভ**; thunder is a kind of shock wave.
- Flash and sound form together, but we see light first. Sound 330 m/s → 1 km takes about 3 s. Seconds between flash and thunder → distance: about 1 km for every 3 seconds. [calc 1000/330 = 3.03 s]
- **বজ্রনিরোধক / বজ্রশলাকা**: lightning usually strikes tall things → on tall buildings several pointed metal শলাকা are fixed and led deep into the ground with a thick conducting wire. Science: charged cloud induces opposite charge; when lightning is about to occur positive charge collects on the rod; the points make a strong electric field; this ionises nearby air and water vapour, which rise and neutralise the cloud's negative charge → chance of lightning falls. Often the rod receives a real lightning strike and leads the huge charge safely into the ground through the thick wire.
- So the pointed rod does two jobs: takes the strike, and neutralises the cloud's charge.
- **১০.৮.৬ স্থির বৈদ্যুতিক রং স্প্রে** — for গাড়ি, সাইকেল, স্টিলের আলমারি and other metal goods. Spray makes tiny paint particles, charged as they leave → they repel each other, spread → a large area painted very smoothly.

## p.299 (২৯৪)
- The pointed nozzle of the spray is joined to a high-potential source; the object is joined to the opposite potential or to the ground. Charged particles are attracted to the object and stick firmly. Particles travel along the electric lines of force, so they reach even hidden places and coat them.
- **অনুসন্ধান ১০.০১ — ঘর্ষণ এবং আবেশ**. উদ্দেশ্য: ঘর্ষণ এবং আবেশের সাহায্যে চার্জ বা আধান তৈরি করা. যন্ত্রপাতি: চিরুনি, অ্যালুমিনিয়াম ফয়েলের টুকরো. তত্ত্ব: শীতকালে চিরুনি দিয়ে চুল আঁচড়ালে চিরুনিতে নেগেটিভ স্থির বিদ্যুৎ জমা হয়. কাজের ধারা: (a) roll a very small piece of foil into a little ball; (b) comb hair, bring the comb near the ball: enough negative charge on the comb induces positive charge on the front of the foil (foil is a conductor, so electrons of the front move easily to the back); the front is attracted, the ball jumps to the comb; (c) foil is a conductor, so it takes charge at once and is repelled, flying off the comb.

## p.300-302 (২৯৫-২৯৭) — নমুনা প্রশ্ন (see questions.md)
