# অধ্যায় ৯ «আলোর প্রতিসরণ» (Refraction of Light) — checklist
PDF 246-274 = printed 241-269. p.N = PDF page (printed page in brackets). Worked examples are NOT numbered in the textbook; the labels E1…E7 are ours, for cross-reference only (cite the printed page in the box title, not "E1"). Figures 9.01-9.31; one table 9.01. Computed checks (sympy/python) are marked [calc].

## p.246 (২৪১) — chapter opening
- Photo: a bundle of glowing blue optical fibres.
- শূন্যস্থানে আলোর বেগ প্রতি সেকেন্ডে 2.99792458×10⁸ m. On entering another medium light slows; the quantity defined to describe this = প্রতিসরণাঙ্ক. Because of the difference in speed the ray bends (changes direction) going from one medium to another.
- Because of refraction, পূর্ণ অভ্যন্তরীণ প্রতিফলন can happen; its uses are discussed. Rays from a point refracted by a উত্তল/অবতল lens form its বিম্ব; the image differs in different situations.

## p.247 (২৪২) — শিখনফল (8 bullets)
প্রতিসরণের সূত্র; প্রতিসরণাঙ্ক; পূর্ণ অভ্যন্তরীণ প্রতিফলন; অপটিক্যাল ফাইবারের ব্যবহার; লেন্স এবং এর প্রকারভেদ; আলোকরশ্মির ক্রিয়ারেখা অঙ্কন করে লেন্সসংক্রান্ত বিভিন্ন রাশি; লেন্সে সৃষ্ট প্রতিবিম্ব (ক্রিয়ারেখা অঙ্কন করে); লেন্সের ক্ষমতা।

## p.248 (২৪৩) — ৯.১ আলোর প্রতিসরণ (Refraction of Light)
- THREE things can happen when light goes from one medium towards another: (1) প্রতিফলন — some light returns to the first medium (previous chapter); (2) প্রতিসরণ — light enters the second medium (this chapter); (3) শোষণ — some light is absorbed by the second medium (not discussed).
- প্রতিসরণাঙ্ক (n): speed of light in vacuum 2.99×10⁸ m/s [ব্যবহারিক ক্ষেত্রে 3×10⁸ m/s ধরা হয়]; in every other medium less. "How many times smaller the speed in a medium is than in vacuum" = its refractive index.
- **Formula** n = c/v. c = শূন্যস্থানে আলোর বেগ (m/s), v = মাধ্যমে আলোর বেগ (m/s), n = প্রতিসরণাঙ্ক (একক নেই).
- 20°C পানিতে v = 2.26×10⁸ m/s → n = 3×10⁸/2.26×10⁸ = 1.33; i.e. speed in vacuum is 1.33 times that in 20°C water.
- ফাইবার অপটিক কেবলের কাচের তন্তু n = 1.5 → v = 3×10⁸ ms⁻¹/1.50 = 2.00×10⁸ ms⁻¹.
- n is a pure number, no unit. Since c is the highest speed, n always > 1.
- **টেবিল ৯.০১: ভিন্ন ভিন্ন মাধ্যমে আলোর প্রতিসরণাঙ্ক** — শূন্য মাধ্যম 1.00 | বাতাস 1.00029 | পানি (20°C) 1.33 | সাধারণ কাচ 1.52 | হীরা 2.42.
- Vacuum n = 1; air 1.00029 is so near 1 that we take it as 1.
- **E1 (উদাহরণ, p.248-249)** প্রশ্ন: 9.01 টেবিলে দেখানো মাধ্যমগুলোতে আলোর বেগ কত বের করো। উত্তর: v = c/n (list on next page).

## p.249 (২৪৪)
- E1 answers: শূন্য মাধ্যমে 3×10⁸/1.00 = 3×10⁸ ms⁻¹; বাতাসে /1.00029 = 3×10⁸; পানিতে /1.33 = 2.26×10⁸; সাধারণ কাচে /1.52 = 2×10⁸ (rounded; [calc] 1.97×10⁸); হীরাতে /2.42 = 1.24×10⁸ ms⁻¹.
- NOTE: for any medium but vacuum, the wavelength of light at which n was measured must be stated, because n depends on the তরঙ্গদৈর্ঘ্য of light.
- **৯.১.১ প্রতিসরণের সূত্র**: at the point where the ray falls imagine a লম্ব. আপতন কোণ = angle of the incident ray with the normal; প্রতিসরণ কোণ = angle of the refracted ray with the normal in the second medium.
- **চিত্র ৯.০১** প্রথম মাধ্যম থেকে দ্বিতীয় মাধ্যমে আলোর প্রতিসরণ: perspective view; horizontal blue interface plane, vertical plane (incident ray + normal) crossing it at 90°; labels θ₁, θ₂, 90°, প্রথম মাধ্যম (above), দ্বিতীয় মাধ্যম (below); refracted ray closer to the normal, in the same vertical plane.
- **BOX — প্রতিসরণের প্রথম সূত্র**: the refracted ray stays in the plane defined by the incident ray and the normal. **দ্বিতীয় সূত্র**: n₁ sinθ₁ = n₂ sinθ₂ (n₁, n₂ = প্রথম ও দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক; θ₁ আপতন কোণ; θ₂ প্রতিসরণ কোণ). (Textbook does not name it Snell's law.) This one formula solves all refraction problems.

## p.250 (২৪৫)
- If medium 1 is vacuum/air, n₁ = 1: **n₂ = sinθ₁/sinθ₂**. n₂ > 1 so θ₂ < θ₁: the ray moves toward the normal.
- 'ঘন মাধ্যম' = larger n (NOT greater mass density).
- হালকা → ঘন: bends toward the normal. ঘন → হালকা: moves away from the normal.
- **চিত্র ৯.০২** two panels. Left: ray from above, হালকা মাধ্যম n₁ (top, white), ঘন মাধ্যম n₂ (bottom, blue), θ₁ big, θ₂ small, toward normal. Right: ray from below in ঘন n₂ at θ₂, leaves into হালকা n₁ at larger θ₁, away from normal.
- Figures show only incident and refracted ray, but some light is ALWAYS reflected too. How much is reflected/refracted depends on the two media and on the angle of incidence; as আপতন কোণ grows, reflection always grows.
- Mass density has no direct relation with n; generally denser media have larger n, though exceptions exist. Denser air has a larger n than thinner air. (Needed later for মরীচিকা.)

## p.251 (২৪৬)
- **নিজে করো (মুদ্রা ও কাপ), চিত্র ৯.০৩** (caption printed "পানি ও কাচের ভেতর আলোর প্রতিসরণ।" — a misprint, the figure shows coin in a cup). Left panel: eye, empty cup, straight line of sight over the rim hits the opposite wall, coin on the bottom not visible, red "?". Right: cup with water, ray from coin goes up, bends away from the normal at the surface, into the eye; the extended line shows the raised (apparent) coin. STEPS: put a coin in a cup, place it so that the coin cannot be seen; don't move your head; pour water → coin becomes visible. Refracted light reaches the eye; the eye sees along the bent direction; the coin also seems raised.
- **E2** প্রশ্ন: বাতাস থেকে আলোক রশ্মি n = 1.6 মাধ্যমে 45° তে আপতিত হয়েছে (চিত্র ৯.০৪ a)। এটি কত ডিগ্রি কোণে দ্বিতীয় মাধ্যমে প্রবেশ করবে? উত্তর: sinθ₂ = (n₁/n₂) sinθ₁ = (1/1.6)×(1/√2) = 0.44; θ₂ = 26°. [calc 26.2°]
- **E3** প্রশ্ন (answer p.252): ৯.০৪(b): একটি রশ্মি 60° তে বাতাস থেকে একটি মাধ্যমে প্রবেশ করে 45° কোণে প্রতিসরিত হচ্ছে। দ্বিতীয় মাধ্যমটির প্রতিসরণাঙ্ক কত?

## p.252 (২৪৭)
- **চিত্র ৯.০৪** (a) বাতাস n₁=1, ভিন্ন মাধ্যম n₂=1.6, 45°, θ₂; (b) বাতাস n₁=1, ভিন্ন মাধ্যম n₂=?, 60°, 45°.
- E3 answer: 1×sin60° = n₂ sin45°; n₂ = sin60°/sin45° = 1.22. [calc 1.2247]
- **৯.১.২ আপেক্ষিক প্রতিসরণাঙ্ক**: n of a medium (w.r.t. vacuum) is always > 1. n of one medium compared with another may be < 1, depending on which is compared with which.
- পানি first, কাচ second (চিত্র ৯.০৫): n₁ sinθ₁ = n₂ sinθ₂; n₁ = 1.33; n₂ = 1.52. পানির সাপেক্ষে কাচের প্রতিসরণাঙ্ক = v₁/v₂ = (v₀/v₂)/(v₀/v₁) = n₂/n₁ = sinθ₁/sinθ₂ = **1.14** (>1). v₀ = শূন্য মাধ্যমে আলোর বেগ; v₁, v₂ speeds in medium 1, 2. DERIVATION to show step by step.

## p.253 (২৪৮)
- কাচের তুলনায় পানি: n₁/n₂ = sinθ₂/sinθ₁ = **0.88** (<1).
- RULE: divide the n of the medium wanted by the n of the medium it is relative to.
- List: পানির তুলনায় হীরা 1.82; হীরার তুলনায় পানি 0.55; কাচের তুলনায় হীরা 1.59; হীরার তুলনায় কাচ 0.63. [calc all agree]
- In physics n is normally given relative to vacuum, not between two media.
- **চিত্র ৯.০৫** পানি ও কাচের ভেতর আলোর প্রতিসরণ: পানি n₁ above, কাচ n₂ below; θ₁, θ₂ (θ₂<θ₁), normal dashed.
- **Thought box:** "ঘন মাধ্যমে আলোর বেগ কম, এ রকম অবস্থায় কোনো কিছু কি আলো থেকে দ্রুত যেতে পারবে?" (no answer printed. Physics: nothing exceeds c in vacuum, but in a medium a fast charged particle can exceed the light speed *in that medium*, e.g. v>2.26×10⁸ ms⁻¹ in water → Cherenkov glow.)
- **৯.২ পূর্ণ অভ্যন্তরীণ প্রতিফলন (Total Internal Reflection)**: when extremely perfect, complete reflection is needed, a fully transparent medium is used instead of a mirror. Just send the ray from ঘন to হালকা medium.
- n₁ sinθ₁ = n₂ sinθ₂; n₂ > n₁ ⇒ θ₁ > θ₂. NOTE NOTATION: here medium 2 (n₂, θ₂) is the DENSE medium where the light starts; medium 1 (n₁, θ₁) the light one.
- PROCESS: part reflected, part refracted → θ₂ raised little by little → θ₁ grows faster → while θ₂<90°, θ₁ becomes 90° → beyond that no refraction is possible.

## p.254 (২৪৯)
- When θ₁ = 90° onward all light must be reflected. **ক্রান্তি কোণ বা সংকট কোণ (Critical Angle) θ_c** = the value of θ₂ for which θ₁ = 90°.
- **চিত্র ৯.০৬** three panels (dense n₂ blue below, n₁ above), each with incident ray from below-left at θ₂ and reflected ray at θ₂: (1) θ₂<θ_c: refracted ray also emerges at θ₁; (2) θ₂=θ_c: refracted ray runs along the surface (θ₁=90°); (3) θ₂>θ_c: only the reflected ray.
- **DERIVATION** n₁ sin90° = n₂ sinθ_c ⇒ **sinθ_c = n₁/n₂** ⇒ **θ_c = sin⁻¹(n₁/n₂)**.
- কাচ n₂=1.52, বাতাস n₁=1.00: n₁/n₂ = 0.66; sin41.8° = 0.66 or sin⁻¹(0.66) = 41.8°; ক্রান্তি কোণ θ_c = **41.8°** as printed ([calc] exact 41.1°; use the textbook's 41.8°).
- **চিত্র ৯.০৭** সবচেয়ে পরিপূর্ণ প্রতিফলন হয় পূর্ণ অভ্যন্তরীণ প্রতিফলনে: girl with glasses looking through a right-angled prism; flower below, ray goes up, reflects at the hypotenuse to the eye; virtual flower seen straight ahead (dotted line); inset: 45°, 45°.

## p.255 (২৫০)
- Glass → air with incidence > 41.8° ⇒ fully reflected. Easily seen with a prism. In fig 9.07 incidence at the glass–air interface is 45° > 41.8° ⇒ TIR.
- **E4** প্রশ্ন: পানিতে ডুবে যদি এই পরীক্ষাটা করতে চাও তাহলে কী হবে? (কাচের n₂ = 1.52 এবং পানির n₁ = 1.33) উত্তর: n₁/n₂ = 0.88 ⇒ θ_c = 61.6° (sin61.6° = 0.88). আপতন কোণ 45° < 61.6° ⇒ TIR হবে না। [calc: asin(0.88)=61.6; unrounded ratio 61.0]
- **E5** প্রশ্ন: 1.45 প্রতিসরণাঙ্কের একটি মাধ্যমের ভেতর থেকে আলো 75° তে আপতিত হয়েছে (চিত্র ৯.০৮)। মাধ্যমটির অন্য পাশে বাতাস থাকলে আলোটি কত ডিগ্রি কোণে বের হয়ে আসবে। উত্তর: 1.45×sin75° = 1×sinθ₂ ⇒ sinθ₂ = 1.40, impossible (sin never > 1) ⇒ light is not refracted but totally internally reflected. Advice: when light goes dense → light, first find the critical angle; refraction only if incidence is less than θ_c. (NB here the dense medium is n₁ — notation is swapped relative to 9.2.)
- **চিত্র ৯.০৮** pink medium above n₁=1.45, white below n₂=1.00, ray from upper left at 75° to the dashed normal.

## p.256 (২৫১)
- E5 cont.: sinθ_c = 1/1.45 = 0.69, θ_c = 43.6°; 75° > 43.6° ⇒ TIR.
- **৯.২.১ রংধনু**: made by TIR in water. After rain when the sun comes out there are water drops in the air; while light is totally internally reflected in the drops, different colours bend by different amounts; these rays make the coloured bands (Band). The rainbow splits white light like a prism.
- **চিত্র ৯.০৯** রংধনু: sun (left), rainbow, boy looking; enlarged drop (circle): white ray enters, splits, reflects at the back, exits to the lower left as a red ray (drawn above) and a violet ray (drawn below).
- A rainbow is always seen in the part of the sky opposite the sun.
- **Thought box:** ভরদুপুরে রংধনু দেখা যায় না কেন? (no printed answer: rainbow lies opposite the sun; at noon the sun is overhead so the opposite side is below the horizon.)
- **৯.২.২ মরীচিকা**: also caused by TIR. Word used for hoping and not getting; originally a দৃষ্টি বিভ্রম in hot desert. Hot air is light and rises, yet due to the hot sand the layer near it can be hotter than the layers above. Picture the air as in fig 9.10.

## p.257 (২৫২)
- For simplicity 3 layers. Upper layer: denser ⇒ larger n. Lower: hot ⇒ less dense ⇒ smaller n. PROCESS: light from the tree → refracted at each layer, প্রতিসরণ কোণ grows → at some layer total internal reflection → up to the eye. From far away the incidence angle is large so critical angle is more likely exceeded ⇒ mirage seen from far, not from near. Person sees the tree directly AND an image below the tree; seems there is water; on going near, no water.
- **চিত্র ৯.১০** মরুভূমিতে বাতাসের ঘনত্বের পার্থক্যের কারণে মরীচিকা দেখা যায়: crawling thirsty man at left, palm tree at right, layer lines, red ray from tree bending through layers and turning up to the eye, dotted straight extension to inverted tree below ground.
- Hot day, hot road: dark wet-looking road far ahead, on arrival dry — also a mirage.
- **৯.৩ প্রতিসরণের ব্যবহার** — intro: examples follow.

## p.258 (২৫৩) — ৯.৩.১ অপটিক্যাল ফাইবার
- Thin glass fibre replaces electric wire in communication; light signals instead of electrical signals. Free light goes straight but light is trapped in the fibre, so it can be bent any way. Inner part = কোর (core), outer = ক্ল্যাড (clad). Both of the same glass, but core n > clad n ⇒ TIR keeps light in the core over long distance. Light can go hundreds of kilometres because absorption is very small. Visible light is absorbed more, so long-wavelength ইনফ্রারেড বা অবলাল রশ্মি is used.
- **চিত্র ৯.১১** (a) curved fibre with zig-zag rays by TIR (core white, clad blue); (b) straight: clad n₁=1.45, core n₂=1.50, incidence angle θ₁ (label) at core-clad surface, reflected ray.
- **E6** প্রশ্ন: কোরের প্রতিসরণাঙ্ক 1.50, ক্ল্যাডের 1.45 হলে (চিত্র ৯.১১b) TIR হওয়ার জন্য কত ডিগ্রিতে আপতিত হতে হবে? উত্তর: θ_c = sin⁻¹(1.45/1.50) = sin⁻¹(0.97) = 75°; 75° কিংবা তার চেয়ে বেশি কোণে। [calc 75.16°; asin(0.97) itself = 75.9°, so compute from the ratio]

## p.259 (২৫৪)
- **৯.৩.২ প্রিজম**: a transparent medium bounded by two non-parallel plane surfaces. Ray direction changes. PROCESS (চিত্র ৯.১২): entering first face → bends toward normal; second face not parallel, so on leaving it bends away from the normal but cannot return to the original direction.
- **চিত্র ৯.১২** (প্রিজমের আলোক রশ্মির দিক প্রিজমের ভূমির দিকে বেঁকে যায়): triangle, incident ray, ray inside, normals dashed at both faces, labels আলোর মূল দিক (dashed/straight extension), প্রতিসরিত আলোর দিক (bent toward base).
- More important: deviation depends on n of the prism; n depends on wavelength/colour; so colours separate on leaving; নিউটন first showed it.
- **৯.৩.৩ পেরিস্কোপ ও বাইনোকুলার**: submarine periscope — see above water from below. Prism + TIR makes a much more effective periscope than ordinary mirrors. Binocular: prisms with TIR inside to shorten its length.
- **চিত্র ৯.১৩** আধুনিক পেরিস্কোপে আয়নার পরিবর্তে প্রিজম ব্যবহার হয়: flower → horizontal ray → upper right-angled prism → down → lower prism → horizontal → girl's eye.

## p.260 (২৫৫)
- **৯.৩.৪ লেন্স (Lens)** definition: a transparent medium bounded by two curved surfaces, or one curved and one plane surface. Uses: চশমা, টেলিস্কোপ, মাইক্রোস্কোপ, ভিডিও প্রজেক্টর, ক্যামেরা.
- **৯.৪ লেন্সের প্রকারভেদ (Types of Lenses)**: mirrors converge (অভিসারী রশ্মি) or spread (অপসারী রশ্মি) light, giving real/virtual, small/large images; same for lenses.
- **চিত্র ৯.১৪** একটি উত্তল ও একটি অবতল লেন্সের প্রস্থচ্ছেদ (biconvex and biconcave).
- Spectacles: one kind makes very near things appear a little farther (usually বয়স্কদের) = উত্তল (Convex) বা অভিসারী লেন্স; other makes very distant things appear nearer (usually কম বয়সীদের) = অবতল (Concave) বা অপসারী লেন্স.

## p.261 (২৫৬)
- উত্তল: middle thicker than edge; অবতল: middle thinner than edge. Bounded by two spherical surfaces, radii equal or different. Centres of these spheres = বক্রতার কেন্দ্র (C₁, C₂ in fig 9.15). One spherical + one plane surface can also make a convex or concave lens.
- **চিত্র ৯.১৫** উত্তল এবং অবতল লেন্সকে দুটি গোলকের অংশ হিসেবে কল্পনা করা যায়: convex = overlap of two circles C₁ C₂; concave = region between two separate circles C₁ C₂.
- পাতলা ও পুরু লেন্স: only thin lenses in this book. In the very middle the two surfaces are nearly parallel; through parallel faces the ray is shifted sideways from the original (চিত্র ৯.১৬); thicker ⇒ larger shift; if faces are very close, taken as no shift. **পাতলা লেন্স** = a lens for which a ray through its centre can be taken as undeviated.
- **চিত্র ৯.১৬** পুরু কাচের ভেতর দিয়ে যাবার সময় প্রতিসরণের কারণে মূল রশ্মি থেকে আলোক রশ্মি বিচ্যুত হয়: slab with vertical faces, ray from upper right, inside bent, exits parallel to and displaced from the original; labels বিচ্যুত রশ্মির দিক, মূল রশ্মির দিক.

## p.262 (২৫৭)
- **লেন্সের কেন্দ্র / আলোকীয় কেন্দ্র (Optical Center)** = the point in the middle of a thin lens through which a ray passes without bending.
- **চিত্র ৯.১৭** thick convex, thick concave (ray emerges parallel but shifted), thin convex, thin concave (ray straight).
- **৯.৪.১ অবতল লেন্স (Concave lens)**: treated first because its images are of the same kind as those of উত্তল আয়না. Parallel light spreads out after refraction. Extended backwards the rays seem to come from one point = **ফোকাস বিন্দু (Focal Point)**; distance from lens centre to it = **ফোকাস দূরত্ব (Focal Length)**.
- **চিত্র ৯.১৮** five parallel rays from the left, diverging after the lens; dotted back-extensions meet at the focus on the left; ফোকাস দূরত্ব dimension from focus to lens centre line.

## p.263 (২৫৮)
- Light can fall on a lens from either side; focal length is the same from both sides. Reversibility of light: reversed diverging rays come out parallel.
- **চিত্র ৯.১৯** অবতল লেন্সের ভেতর দিয়ে যাবার সময় অভিসারী রশ্মি সমান্তরাল হয়ে যাবে: five converging rays from left → parallel to the right.
- **THREE RAY RULES (অবতল)** (চিত্র ৯.২০): (i) কেন্দ্রমুখী ray (YO or XO) goes straight; (ii) ray parallel to প্রধান অক্ষ (XP) seems after refraction to come (PS) from focus F; (iii) reversed: a ray (SP) directed to the focus leaves parallel to the axis (PX).
- IMAGE CONSTRUCTION: object XY, Y on the lens axis YR. At least two rays from a point are needed. For Y no need: its image is on the axis; drop a perpendicular from X's image.

## p.264 (২৫৯)
- Steps: (1) XP parallel to axis, spreads on leaving; line F→P extended gives FS. (2) XO through the centre goes straight XT. (3) XT and FS cross at X′ = image of X. (4) perpendicular from X′ to axis gives Y′; X′Y′ = image of XY.
- **চিত্র ৯.২০** অবতল লেন্সে একটি বস্তুকে ছোট দেখায়: pencil XY, F between Y and Y′, X′Y′ between F and O, P on lens, S, R, T ends of rays; F–P part dashed.
- **অবতল লেন্সের প্রতিবিম্ব**: (a) লেন্সের কেন্দ্র ও ফোকাস বিন্দুর মাঝখানে; (b) অবাস্তব; (c) সোজা; (d) বস্তুর তুলনায় ছোট.
- **৯.৪.২ উত্তল লেন্স (Convex Lens)**: gives various images like অবতল আয়না. Parallel rays converge at the focus (চিত্র ৯.২১), then spread again.

## p.265 (২৬০)
- **চিত্র ৯.২১** five parallel rays converge at the focus right of the lens and cross; ফোকাস দূরত্ব dimension. **চিত্র ৯.২২** point source at the focal distance (left) → parallel rays to the right.
- Source at focus ⇒ light emerges parallel (reversibility).
- **THREE RAY RULES (উত্তল)** (চিত্র ৯.২৩): (i) কেন্দ্রমুখী (YO, XO) goes straight; (ii) parallel to the প্রধান অক্ষ (XC) passes through focus F after refraction (CT); (iii) reversed: a ray through the focus (TC) leaves parallel to the axis (CX).

## p.266 (২৬১) — ফোকাস দূরত্ব থেকে কম দূরত্ব
- Object XY between the lens and F. XC → through F to T; XO straight to S. CFT and XOS cannot meet in front ⇒ no real image; produced backwards they meet at X′. Perpendicular to the axis: Y′.
- **চিত্র 9.23** ফোকাস দূরত্বের ভেতরে বস্তু রাখা হলে উত্তল লেন্সে বড় প্রতিবিম্ব দেখা যায়: labels X, Y, X′, Y′ (same side, larger, erect), C, O, F (right), T, S; back-extensions dashed.
- Nearer the lens ⇒ image smaller; nearer F ⇒ larger; exactly at F ⇒ size অসীম.
- Image: (a) বস্তু যে দিকে সেই দিকেই; (b) অবাস্তব; (c) সোজা; (d) বস্তুর তুলনায় বড়.

## p.267 (২৬২) — ফোকাস দূরত্বের বাইরে
- Three cases listed: (i) beyond f but within 2f; (ii) beyond 2f; (iii) exactly at 2f. (The detailed text then treats exactly 2f as (ii) and beyond 2f as (iii).)
- (i) **চিত্র ৯.২৪** f<u<2f: labels X, Y, C, O, F (left), F′ (right), X′, Y′, f f f dimensions. Image: (a) 2f দূরত্বের বাইরে; (b) বাস্তব; (c) উল্টো; (d) বস্তুর তুলনায় বড়.
- (ii) exactly 2f (চিত্র ৯.২৫): image same size, same distance from the lens centre. As object comes nearer F, image forms farther away…

## p.268 (২৬৩)
- …and grows. **চিত্র ৯.২৫** labels X, Y, C, O, F, X′, Y′, dimensions 2f, f, f. Real rays pass through the image ⇒ বাস্তব. Image: (a) 2f দূরত্বে; (b) বাস্তব; (c) উল্টো; (d) বস্তুর সমান আকারের.
- (iii) beyond 2f. **চিত্র ৯.২৬** labels X, Y, C, O, F, F′, X′, Y′, f f f. Object moves away ⇒

## p.269 (২৬৪)
- image shrinks and approaches the focus; object at infinity ⇒ image exactly at the focus. Image: (a) f ও 2f এর মাঝখানে; (b) বাস্তব; (c) উল্টো; (d) বস্তুর তুলনায় ছোট.
- **E7 (উদাহরণ)** প্রশ্ন: উত্তল লেন্সের ফোকাস দূরত্বের বাইরে কোনো বস্তু রাখা হলে তার বাস্তব প্রতিবিম্ব তৈরি হয়। প্রতিবিম্বটির জায়গায় বস্তুটি রাখা হলে তার প্রতিবিম্ব কোথায় হবে? উত্তর: আলোকরশ্মি দিক পরিবর্তন করলে একটি অন্যটিতে পরিবর্তিত হয় (i.e. the image forms where the object was).
- **নিজে করো — উত্তল লেন্সের ফোকাস দূরত্ব নির্ণয়**: light from far away focuses at the focal point. Steps: light source far from a wall → hold lens before the wall → move to and fro until the image is sharp on the wall → measure lens-to-wall distance = focal length. No lens? use spectacles; older people's are often convex; if it shows near things larger it is convex.
- **৯.৪.৩ লেন্সের ক্ষমতা (Power of a Lens)**: most common use is spectacles, some convex, some concave; we call it 'পাওয়ার'…

## p.270 (২৬৫)
- Idea: two convex lenses at the same distance from a thing: the one that shows it bigger has more power; shorter focal length ⇒ bigger (চিত্র ৯.২৭).
- **চিত্র ৯.২৭** two stacked ray diagrams, same object distance (u<f): top long f (image slightly larger), bottom short f (image much larger); labels X, Y, X′, Y′, C, O, F (right), F′ (left), T, S.
- **Formula** P ∝ 1/f, **P = 1/f**; f in metre ⇒ P in ডায়াপটার (D). Example: power 2.5 ⇒ f = 1/P = 1/2.5 m = 0.4 m.
- Concave: the smaller it shows a thing (same distance), the greater its power / the shorter f. Convex: power ধনাত্মক (পজিটিভ); concave: ঋণাত্মক (নেগেটিভ).

## p.271 (২৬৬) — নিজে করো (three ray-drawing tasks; no printed answer)
- **চিত্র ৯.২৮** concave lens, object XY (arrow up) just outside F, on the left. Measured: u ≈ 149, f ≈ 129 units (object height ≈ 28). [calc] image virtual, erect, 69 units left of lens, m ≈ 0.46.
- **চিত্র ৯.২৯(a)** convex lens, XY inside focal length: u ≈ 56, f ≈ 170, F marked on the right. [calc] virtual, erect, 83.5 units on the object side, m ≈ 1.49.
- **চিত্র ৯.২৯(b)** convex lens, XY outside focal length: u ≈ 54, f ≈ 41 (F marked on the right; f<u<2f). [calc] real, inverted, 170 units on the other side, m ≈ 3.15 (beyond 2f = 82).
- Task text for each: XY বস্তুর জন্য রশ্মিগুলো যতটুকু সম্ভব সঠিকভাবে এঁকে প্রতিবিম্ব কোথায় হবে দেখাও।

## p.272-274 (২৬৭-২৬৯) — নমুনা প্রশ্ন → see questions.md

## NOT in this chapter
No lens formula (1/v + 1/u = 1/f), no magnification formula for lenses. Writers may use it only to compute coordinates, not present it as textbook content.
