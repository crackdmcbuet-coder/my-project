# অধ্যায় ১১ «চল বিদ্যুৎ» (Current Electricity) — checklist
PDF 303-333 = printed 298-328. p.N = PDF page (printed page in brackets). Worked examples are NOT numbered in the textbook (প্রশ্ন/উত্তর under an "উদাহরণ" bar); labels E1…E9 are ours for cross-reference only — in the book cite the printed page. Figures 11.01-11.18 (theory), 11.19 (questions). One table (টেবিল ১১.০১). [calc] = recomputed in python.
The textbook uses interchangeably: বিদ্যুৎ/তড়িৎ, বিভব/পটেনশিয়াল/ভোল্টেজ, আধান/চার্জ, বর্তনী/সার্কিট, রোধ/রেজিস্টর, কারেন্ট/বিদ্যুৎপ্রবাহ, ধারক/ক্যাপাসিটর.

## p.303 (২৯৮) — opening
Photo: transmission pylons at sunset. Life cannot run without electricity; all appliances need it. When the static charges of the last chapter flow through a পরিবাহক = চলবিদ্যুৎ বা ইলেকট্রিসিটি. The chapter: quantities that describe it, the rules it follows, how to find current and potential in a circuit.

## p.304 (২৯৯) — শিখনফল (17 bullets)
স্থির তড়িৎ হতে চল তড়িৎ সৃষ্টি প্রদর্শন; তড়িৎ প্রবাহের দিক ও ইলেকট্রন প্রবাহের দিক; তড়িৎ যন্ত্র ও উপকরণের প্রতীক ব্যবহার করে বর্তনী অঙ্কন; পরিবাহী, অপরিবাহী ও অর্ধপরিবাহী; লেখচিত্রের সাহায্যে তড়িৎ প্রবাহ ও বিভব পার্থক্যের সম্পর্ক; স্থির রোধ ও পরিবর্তনশীল রোধ; তড়িচ্চালক শক্তি ও বিভব পার্থক্য; রোধের নির্ভরশীলতা; আপেক্ষিক রোধ ও পরিবাহকত্ব; শ্রেণি ও সমান্তরাল রোধের সংযোগ ব্যবহার; বর্তনীতে তুল্য রোধ ব্যবহার; তড়িৎ ক্ষমতার হিসাব; সিস্টেম লস ও লোডশেডিং; তড়িতের নিরাপদ ও কার্যকর ব্যবহার বর্ণনা; বাসাবাড়ির উপযোগী বর্তনীর নকশা ও বিভিন্ন অংশে এসি উৎসের ব্যবহার; নিরাপদ ও কার্যকর ব্যবহারে সচেতনতা; অপচয় রোধ ও সংরক্ষণে পোস্টার অঙ্কন।

## p.305 (৩০০) — ১১.১ বিদ্যুৎপ্রবাহ (Electric Current)
- If two objects have different পটেনশিয়াল/বিভব, charge flows from higher to lower; flow continues until the potentials become equal. Flow of charge = তড়িৎ/বিদ্যুৎ প্রবাহ = "ইলেকট্রিসিটি" (lights, fans, phone charging).
- **চিত্র ১১.০১** চার্জ সংযুক্ত গোলক থেকে চার্জহীন গোলকে বিদ্যুৎ প্রবাহ। Two spheres A, B on wooden insulating stands joined by a wire. Left: A full of +, B empty, arrow A→B. Right: + shared equally, no arrow.
### ১১.১.১ তড়িৎ চালক শক্তি এবং বিভব পার্থক্য
- Current flows only while there is a potential difference; to keep it continuous the difference must be maintained. Two spheres: difference falls to zero in a moment. Charged parallel-plate ধারক joined by a wire: also discharges in a moment. So another method is needed that keeps making the difference though charge flows.

## p.306 (৩০১)
- Sources: **ব্যাটারি** — difference made by রাসায়নিক বিক্রিয়া; chemicals used up as charge flows; when finished the cell can no longer drive current. Ordinary cell: 1.5 V between its two ends (Pole). **জেনারেটর** — home/school supply has two points, one low, one high potential; the generator maintains the difference continuously.
- For continuous current the source must keep lifting charge from low to high potential → needs energy.
- **তড়িৎ চালক শক্তি / ইএমএফ (Electromotive Force)**: if W work is needed to bring charge Q from the low-potential end to the high-potential end of the battery, the p.d. between its ends is its EMF. **EMF = W/Q** (W: J, Q: C, EMF: V = J/C).
- EMF drives charge round the whole circuit. English calls it "force" (বল), Bangla "শক্তি", but it is neither বল nor শক্তি; it is the p.d. made by the source.
- **চিত্র ১১.০২** একটি ব্যাটারি সেল দিয়ে পজিটিভ বা নেগেটিভ ভোল্টেজ দুটোই তৈরি করা সম্ভব। (a) terminal +1.5 V at top, cell with long (+) plate up, bottom grounded. (b) terminal −1.5 V at top, cell reversed (short − plate up), bottom (+) grounded.

## p.307 (৩০২)
- Value of potential is not important, the difference is. One end's potential can be changed; the difference remains same.
- **E1 (উদাহরণ)** প্রশ্ন: একটা ব্যাটারির দুই প্রান্তের বিভবের পার্থক্য 1.5 V কিন্তু আসলে দুই প্রান্তের প্রকৃত বিভব কত? নেগেটিভটা শূন্য এবং পজিটিভটা 1.5 V নাকি নেগেটিভটা −1.5 V এবং পজিটিভটা শূন্য? উত্তর: দুটোই সত্য হতে পারে। 11.02a: নেগেটিভ শূন্য, পজিটিভ 1.5 V; 11.02b: পজিটিভ শূন্য, নেগেটিভ −1.5 V.
- **E2** প্রশ্ন: দুটি 1.5 V ব্যাটারি দিয়ে 1.5 V, 3.0 V, ±1.5 V, −3.0 V তৈরি করো। উত্তর: চিত্র ১১.০৩.
- **চিত্র ১১.০৩** দুটি ব্যাটারি সেল দিয়ে বিভিন্ন পজিটিভ বা নেগেটিভ ভোল্টেজ তৈরি করা। Four circuits: (1) 1.5 V: two cells in PARALLEL, + plates up joined to terminal, − joined and grounded. (2) 3 V: two in series, + up, bottom grounded. (3) ±1.5 V: two in series, the MIDPOINT grounded, top terminal +1.5 V, bottom terminal −1.5 V. (4) −3 V: two in series reversed (short plates up), bottom (+) grounded.
- **চিন্তার বাক্স (p.302)**: ধারক বা Capacitor-কে কি ব্যাটারি হিসেবে ব্যবহার করা সম্ভব? (no printed answer. Expected: it stores charge/energy and can supply current, but its p.d. falls as charge flows, so only for a short time; it cannot maintain a steady p.d.)
### ১১.১.২ পরিবাহী, অপরিবাহী এবং অর্ধপরিবাহী পদার্থ
- **পরিবাহী**: in a solid atoms sit fixed and only vibrate; in metals some electrons are almost free (ধাতব বন্ধন) and move about. সোনা, রুপা, তামা, অ্যালুমিনিয়াম = সুপরিবাহী.

## p.308 (৩০৩)
- In conductors charge is transferred by ELECTRONS (negative).
- **অপরিবাহী / অন্তরক**: no free electron for conduction: প্লাস্টিক, রাবার, কাঠ, কাচ; mainly অধাতু.
- **অর্ধপরিবাহী / সেমিকন্ডাক্টর**: conductivity at ordinary temperature between the two; increases when temperature rises: সিলিকন, জার্মেনিয়াম (more in the last chapter).
### ১১.১.৩ বিদ্যুৎপ্রবাহের দিক (Direction of Current Flow)
- Only electrons can move; positive ions are stuck. ইলেকট্রনের অভাব = positive charge; removing electrons = supplying positive charge. In চিত্র ১১.০১ "positive charge went A→B" really means electrons went B→A.
- **Definition**: rate of flow of charge with time. **I = Q/t** (Q: C, t: s, I: A).

## p.309 (৩০৪)
- Unit অ্যাম্পিয়ার, A = C/s. The coulomb was defined as the charge passing in one second at 1 A. 1 A from A to B = 1 C positive charge goes A→B [each second — printed text omits "প্রতি সেকেন্ডে"], really 1 C worth of electrons go B→A. **Direction of current is opposite to electron flow.** (If the electron's charge had been called positive there would be no trouble, too late now.)
- --- part 11.1 ends here ---
### ১১.২ বিভব পার্থক্য এবং তড়িৎপ্রবাহের মধ্যে সম্পর্ক (Relationship between Potential Difference and Electricity)
- How much current flows? Will a gold wire and an iron wire carry equal current for equal p.d.?
### ১১.২.১ ও'মের সূত্র (Ohm's Law) — experiment
- ভোল্টমিটার measures p.d.; অ্যামিটার measures current (one meter can do both by turning a switch). Use several cells: one 1.5 V, two 2×1.5 = 3 V, …
- **চিত্র ১১.০৪** রেজিস্ট্যান্সের কারণে বিভব পার্থক্যের সাপেক্ষে বিদ্যুৎপ্রবাহ। Graph: x = বিভব পার্থক্য (V) −3…3, y = বিদ্যুৎপ্রবাহ (mA) −3…3. Two straight lines through the origin: (a) steep, square points; (b) gentle, round points. Read-off slopes ≈ 1.6 mA/V for (a) and ≈ 0.64 mA/V for (b) (approximate, illustration only). Points at steps of about 0.5 V, (a) from about −1.5 to +1.5 V, (b) from about −2.5 to +3 V.

## p.310 (৩০৫)
- three cells 3×1.5 = 4.5 V. Reversing the cells reverses the p.d. Observations: (a) যত বেশি বিভব পার্থক্য তত বেশি বিদ্যুৎপ্রবাহ; (b) বিভব পার্থক্য নেগেটিভ হলে বিদ্যুৎপ্রবাহও দিক পরিবর্তন করে. So **I ∝ V**.
- Wire of another material → straight line of different slope (11.04 b): less current at the same V, i.e. more বাধা → quantity **রোধ (Resistance)**.
- **ও'মের সূত্র: I = V/R** (boxed). More R less I; less R more I.
- Unit of R: Ohm, Ω (ওমেগা). **1 Ω**: 1 V across an object gives 1 A. [Symbols: I A, V V, R Ω.]
- NOTE: the textbook does not write "নির্দিষ্ট তাপমাত্রায়" in the law, but its own questions/think-box assume it; state the law with "তাপমাত্রা স্থির থাকলে".
- **E3 (উদাহরণ p.305-306)** মজা করার জন্য V over (I × R): cover V, I or R with a finger; what is uncovered gives the value of the covered one.

## p.311 (৩০৬)
- **চিত্র ১১.০৫** four panels: V/(I×R); finger on I → V/R; finger on R → V/I; finger on V → I×R.
### ১১.২.২ রোধ
- Longer (L) → more R: **R ∝ L**. Wider প্রস্থচ্ছেদ (A) → less R: **R ∝ 1/A**. Together with constant ρ: **R = ρL/A**; **ρ = RA/L**.

## p.312 (৩০৭)
- ρ = **আপেক্ষিক রোধ** of the material, unit Ω m. **পরিবাহিতা** σ: more conducting → larger σ; **σ = 1/ρ**, unit (Ω m)⁻¹. (Learning outcomes call it পরিবাহকত্ব.)
- **টেবিল ১১.০১ পদার্থের আপেক্ষিক রোধ (Ω m)**: রুপা 1.59×10⁻⁸; তামা 1.68×10⁻⁸; সোনা 2.44×10⁻⁸; গ্রাফাইট 2.50×10⁻⁶; হীরা 1.00×10¹²; বাতাস 1.30×10¹⁶.
- Temperature: atoms vibrate more → electrons more hindered → conductor's ρ and R rise with temperature. So temperature must be stated with R or ρ.
- **স্থির মানের রোধ / রেজিস্টর**: fixed value, many shapes; value shown by coloured bands; the power it can bear is also specified.
- **চিত্র ১১.০৬** (a) স্থির (six resistors, colour bands) এবং (b) পরিবর্তী রোধ (rheostat: green wound cylinder, slider on a rod above, end terminals).

## p.313 (৩০৮)
- **পরিবর্তী রোধ / রিওস্টেট**: value can be changed within a limit; fixed one has two ends, the variable has a third terminal in the middle where the changed value is obtained.
- **E4 (উদাহরণ p.308-309)** রুপা, তামা, টাংস্টেন ও নাইক্রোম তারের ρ যথাক্রমে 1.6×10⁻⁸, 1.7×10⁻⁸, 5.5×10⁻⁸ ও 100×10⁻⁸ Ω m; 1 m² প্রস্থচ্ছেদের তার দিয়ে 1 Ω রোধ তৈরি করো। L = RA/ρ. Printed: রুপা 6.25×10⁷ m; তামা 5.9×10⁷ m; টাংস্টেন 1.8×10⁷ m; নাইক্রোম 10⁶ m [calc ok]. Comment: very long (প্রায় লক্ষ কিলোমিটার), real wires are thin.
  Second part: 0.1 mm ব্যাসার্ধ হলে 1 Ω-এর জন্য কত দীর্ঘ?

## p.314 (৩০৯)
- A = πr² = π(10⁻⁴)² m² = 3.14×10⁻⁸ m². Printed: রুপা 1.96 m; তামা 1.84 m; টাংস্টেন 0.57 m = 57 cm; নাইক্রোম 0.03 m = 3 cm. [calc: 1.9625, 1.847, 0.571, 0.0314. Copper rounds to 1.85; printed 1.84 is truncated.]
- Conductor: R rises with temperature; **semiconductor: R falls**, because it has no free electrons, only on heating do some become available.
- **চিন্তার বাক্স (p.309)**: ফিলামেন্ট যুক্ত লাইট বাল্বের ফিলামেন্ট ও'মের সূত্র মানছে কি না পরীক্ষা করা কঠিন কেন? (no printed answer; the current heats the filament strongly, so its R changes during the test; Ohm's law needs fixed temperature.)
- --- part 11.2 ends here ---
### ১১.২.৩ বর্তনী বা সার্কিট বিশ্লেষণ (Circuit Analysis)
- Every material has some resistance but the wires' is ignored; special resistors used when needed; পরিবর্তনশীল রোধ.

## p.315 (৩১০)
- **চিত্র ১১.০৭** symbols (18): কোষ (long+short plate), ব্যাটারি (two pairs), এ সি তড়িৎ উৎস (circle with ~), আড়াআড়ি তার (plain cross), সংযুক্ত তার (dot), সংযোগহীন তার (hop/bump), একমুখী সুইচ, দ্বিমুখী সুইচ, ফিউজ (rectangle with line through), বাল্ব (two symbols: circle with loop; circle with ×), ধারক (two equal plates), কুণ্ডলী (coil), পরিবর্তনশীল রোধ বা রিওস্টেট (zigzag with arrow), স্থির রোধ (zigzag), গ্যালভানোমিটার (G), অ্যামিটার (A), ভোল্টমিটার (V), ভূ-সংযোগ ধারক (earth sign).
- **Three rules**: (a) current leaving the source's high potential = current returning at the low potential; (b) at any point current in = current out; charge is neither created nor destroyed, only transferred; (c) Ohm's law is true for every part: p.d. of the part ÷ its resistance = its current.
- **চিত্র ১১.০৮** one battery and one resistor, two circuits. A top-left, B top-right, C bottom-right, D bottom-left; battery V on left (long plate up), R on right BC; current I clockwise. (a) bottom wire DC grounded; (b) top wire AB grounded.

## p.316 (৩১১)
- Circuit is understood when current through every part and p.d. of every part are known. Copper wire's resistance neglected → all points of one wire have the same potential.
- **Analysis 11.08a**: CD = 0, A = B = V; p.d. of R: V − 0 = V; I = V/R.
- **Analysis 11.08b**: A = B = 0, D = C = −V; p.d. 0 − (−V) = V; I = V/R, same. Potentials changed, difference did not.

## p.317 (৩১২)
- **চিত্র ১১.০৯** (a) 3 V on left, 1 Ω on top AB, 2 Ω on right BC, bottom wire DC grounded, I clockwise. (b) 6 V on left AD, D grounded; R₁ = 5 Ω on AB (p.d. V₁); R₂ = 10 Ω on BC (V₂); R₃ = 15 Ω on CD (V₃); from B a branch R₄ = 20 Ω to open terminal E.
- **E5** 11.09a: A, B, C, D ভোল্টেজ? C = D = 0, A = 3 V; I = 3/(1+2) = 1.0 A; drop AB = 1 Ω×1 A = 1 V; B = 2 V. (Check Ohm's law everywhere.)
- **E6** 11.09b: A, B, C, D, E ভোল্টেজ? D = 0, A = 6 V.

## p.318 (৩১৩)
- E6 cont.: no current can flow in branch BE (open), so E = B. I = 6/(5+10+15) = 1/5 A; V₁ = 1 V → B = 5 V = E; V₂ = 2 V → C = 3 V; V₃ = 3 V → D = 0 ✓.
- **চিত্র ১১.১০** সমান্তরালভাবে রাখা দুটি রোধের সার্কিট। 2 V battery on left (A top, D bottom, D grounded); B–E: R₁ = 3 Ω (I₁ down); C–F: R₂ = 6 Ω (I₂ down); I arrow right along AB, left along ED. Bottom labels D, E, F.
- **E7** 11.10: I₁ ও I₂ কত? A = B = C = 2 V; D = E = F = 0.

## p.319 (৩১৪)
- E7 cont.: I₁ = 2/3 A; I₂ = 2/6 = 1/3 A; I = 1 A.
- --- part 11.3 ends here ---
### ১১.২.৪ তুল্য রোধ: শ্রেণি সংযোগ (Series)
- **চিত্র ১১.১১** V on left, R₁ on top AB, R₂ on right BC, bottom wire grounded (C), I clockwise.
- **Derivation**: C = 0, A = V, B = V_B. I = (V−V_B)/R₁ ; I = (V_B−0)/R₂ = V_B/R₂ ; so (V−V_B)/R₁ = V_B/R₂

## p.320 (৩১৫)
- (V−V_B)R₂ = V_B R₁ → V_B(R₁+R₂) = V R₂ → V_B = R₂V/(R₁+R₂) → I = V_B/R₂ = V/(R₁+R₂) → **R = R₁+R₂**, I = V/R.
- **চিত্র ১১.১২** R₁, R₂, R₃ … R_n in series with battery (grounded) ⇒ single R.
- **তুল্য রোধ**: the one resistor that stands for the whole combination. **R = R₁+R₂+R₃+…+R_n** (শ্রেণি বর্তনী).
### ১১.২.৫ তুল্য রোধ: সমান্তরাল বর্তনী সংযোগ (Parallel)
- Points A–F; D, E, F grounded = 0; A, B, C = V.

## p.321 (৩১৬)
- **চিত্র ১১.১৩** V on left between A (top) and F (bottom, grounded); B–E: R₁ (I₁); C–D: R₂ (I₂); I right along AB, I left along EF. NB bottom labels are F, E, D (left to right), different from 11.10.
- **Derivation**: at B current splits, at E rejoins: I = I₁+I₂. I₁ = (V_B−V_E)/R₁ = V/R₁; I₂ = (V_C−V_D)/R₂ = V/R₂; I = V(1/R₁+1/R₂); I = V/R with **1/R = 1/R₁+1/R₂**.
- **চিত্র ১১.১৪** R₁, R₂, R₃ … R_n in parallel with V ⇒ single R.

## p.322 (৩১৭)
- **1/R = 1/R₁+1/R₂+1/R₃+…+1/R_n**. (Printed formula lacks the "+" between 1/R₂ and 1/R₃: misprint.)
- --- part 11.4 ends here (plus the চিত্র ১১.১৮ problems from p.330) ---
### ১১.৩ তড়িৎ ক্ষমতা (Electric Power)
- Moving charge Q through V: **W = VQ**. Power = work per second: **P = W/t = VQ/t = VI**. With V = RI: **P = I²R**; with I = V/R: **P = (V/R)²R = V²/R**. (W J, P W, t s.)
- In time t energy **Pt** goes into a resistor; it comes out as heat.
- Filament bulbs are going out of use: filament must be heated, most energy is lost as heat →

## p.323 (৩১৮)
- → waste. The bulb is very hot to touch; heat produced per second I²R or V²/R.
- Energy also runs fan, fridge, TV, computer, charger; use per second = VI. House meter measures V and I, P = VI, × time = total energy. Unit **কিলোওয়াট-ঘণ্টা (kWh)** = বোর্ড অব ট্রেড (BOT) ইউনিট = ইউনিট; bills use it. [1 kWh = 1000 W × 3600 s = 3.6×10⁶ J; not printed here.]
- **E8** 220 V-এ ব্যবহৃত 100 W বাল্বে ফিলামেন্টের রোধ কত? R = V²/P = 220²/100 = 484 Ω. কারেন্ট? I = V/R = 220/484 = 0.45 A; or I = P/V = 100/220 = 0.45 A [0.4545].
- **E9 (p.318-319)** 60 W বাল্ব প্রতিদিন 5 ঘণ্টা করে 30 দিন জ্বালালে কত শক্তি? প্রতি ইউনিট 10 টাকা হলে মোট ব্যয়?

## p.324 (৩১৯)
- E9: ব্যয়িত শক্তি = (P×t)/1000 ইউনিট (P in W, t in h) = 60×(5×30)/1000 = 9 ইউনিট; 9×10 = 90 টাকা.
### ১১.৪ বিদ্যুৎ সরবরাহ (Electrical Supply)
- Sent at very high voltage to cut loss. Loss per second in line = I²R; R cannot be zero; so reduce I. Power sent = VI: V 10× → I 1/10 for the same power → loss 1/100 (R same).
- Common doubt: why not V²/R → 100× more? Because in V²/R, V is the p.d. ACROSS the resistor; the transmission V is the line's potential, not the p.d. between the two ends of the wire, which is almost the same at both ends (negligible difference).
### ১১.৪.১ তড়িতের সিস্টেম লস (Electric System Loss)
- Power plants → substations of areas → distribution → consumers.

## p.325 (৩২০)
- Lines have some resistance, current produces I²R heat = loss: **সিস্টেম লস**. High voltage lowers it → **স্টেপ আপ ট্রান্সফর্মার** at the power station; **স্টেপ ডাউন ট্রান্সফর্মার** before distribution to usable low voltage.
### ১১.৪.২ লোডশেডিং (Load Shedding)
- All stations feed the জাতীয় গ্রিড; distributed via local সাবস্টেশন (বিদ্যুৎ উপকেন্দ্র) by demand. If demand > production, substations must stop supply to one area to supply another = **লোডশেডিং**; resumed when supply is available. For long shortage it is rotated (চক্রাকারে) among areas to make it bearable.
- --- part 11.5 ends here ---
### ১১.৫ বিদ্যুতের নিরাপদ ব্যবহার (Safe Use of Electricity)
- Uses: বাতি, ফ্যান, টেলিভিশন, কম্পিউটার, ফ্রিজ, ইস্ত্রি, মোবাইল চার্জ, এসি, ওয়াশিং মেশিন, ইলেকট্রিক হিটার, মাইক্রোওয়েভ ওভেন; outside: স্কুল, কলেজ, বিশ্ববিদ্যালয়, খেত-খামার, কারখানা, হাসপাতাল.

## p.326 (৩২১)
- Supply 220 V (AC): can shock, even kill. Only **10 mA** straight through the heart can kill. Dry skin ≈ 100,000 Ω, wet: thousand times less [= 100 Ω]. By Ohm's law 220 V is enough: dry 2.2 mA, wet 2.2 A [calc]. Most dangerous: standing on wet ground with wet feet. The victim cannot move hands/feet, so cannot get away.
- Safety items:
  **(a) বিদ্যুৎ অপরিবাহক আস্তরণ**: open wire dangerous, covered by plastic/insulator. **শর্ট সার্কিট** = + and − ends touching directly without any resistance → huge current → wire hot, plastic burns, fire. Keep covering intact.
  **(b) ভালো সংযোগ**: bad contact → extra resistance → I²R heat → insulation burns, connection damaged.
  **(c) আর্দ্রতা**: water conducts; water in a circuit → short circuit. Hair dryer / iron near water very dangerous (may fall in, someone touches the water).

## p.327 (৩২২)
  **(d) সার্কিট ব্রেকার এবং ফিউজ**: stop sudden excess current. Breaker breaks the circuit when current exceeds the safe limit. Fuse: thin wire (more R, more I²R, more heat) before the appliance; burns out and cuts supply.
  **(e) সঠিক সংযোগ**: two wires: **জীবন্ত/Live** (high potential, unsafe), **নিরপেক্ষ/Neutral** (no voltage, safe). Current goes Live → appliance → Neutral → source. The switch works in either wire but should be in the LIVE wire: then no high voltage inside the appliance when off.
- **চিত্র ১১.১৫** সুইচের সঠিক এবং ভুল সংযোগ। Two table fans, each with wires লাইভ (red, upper) and নিউট্রাল (lower) to plug labelled বিদ্যুৎ উৎস. Left (correct): open switch in লাইভ. Right (wrong): open switch in নিউট্রাল; the live and the part of the wire up to the switch remain red = still at high voltage.

## p.328 (৩২৩)
  **(f) গ্রাউন্ড**: costly appliances (কম্পিউটার, ফ্রিজ) have a third connection ভূমি সংযোগ / Ground, joined to the metal cover/frame. If the body becomes live by accident, current flows straight from cover to earth, fuse burns → appliance safe, no shock on touching.
- **চিত্র ১১.১৬** বিদ্যুৎ নিয়ে বিপজ্জনক কাজকর্ম। Cartoon: (1) plugged-in hair dryer lying in a wash basin, tap running, woman with wet hair reaches for it; (2) small child pokes fingers into a low wall socket; (3) man handles bare wire of a lighted bulb with bare hands, sparks.
- **নিজে করো ১ (p.323)**: ১১.১৬ ছবিতে বিদ্যুতের ব্যবহার নিয়ে কী কী বিপজ্জনক কাজ করা হচ্ছে?
### ১১.৬ বাসাবাড়িতে তড়িৎ বর্তনীর নকশা (Household Electric Circuit Diagram)
- Power station → supply cable (লাইভ: high, red; নিউট্রাল: zero, blue) → বৈদ্যুতিক মিটার (records use) → কনজিউমার ইউনিট → house.

## p.329 (৩২৪)
- Three circuit breakers/fuses 5 A, 15 A, 30 A, all joined to the **মেইন সুইচ**, which can cut the whole house. 5 A → light and fan; 15 A → electric cooker; 30 A → plug points, wired as a ring so current always has two paths. Earth (green) shown separately for sockets.
- **চিত্র ১১.১৭** একটি বাসায় বিদ্যুৎ সরবরাহ করার জন্য সম্ভাব্য বিদ্যুৎ বর্তনী। Legend NEUTRAL blue, LIVE red, GROUND green. Supply Cable → meter box → main switch (double pole, N and L) in CONSUMER UNIT → live bus with 5 A, 30 A, 15 A fuses in this left-right order; neutral bus. 5 A → LIGHTING CIRCUIT (switch L, bulb) and FAN CIRCUIT (switch L, ceiling fan), returning to N. 15 A → cooker. 30 A → live ring "Sockets", neutral ring around it, green earth ring outermost; three 3-pin sockets marked E, N, L. earth symbol at right, joined to consumer unit and earth ring. Errors in the print: the blue ring is labelled "L" at bottom-left (should be N) and the lowest socket's earth lead is drawn red (should be green). Draw correctly.
- **নিজে করো ২ (p.324)**: বিদ্যুৎশক্তির অপচয় রোধে কী কী করা যায় বর্ণনা করে পোস্টার; সেগুলো স্কুলে টাঙানোর ব্যবস্থা.

## p.330 (৩২৫)
- **নিজে করো ৩**: উদ্দেশ্য: বাসাবাড়ির সার্কিটের নকশা বিশ্লেষণ। কাজের ধারা: change 11.17 → (a) তিনটি প্লাগ পয়েন্ট যথেষ্ট নয় বলে আরো দুইটি নতুন প্লাগ পয়েন্ট; (b) একটি পানির পাম্প উপযুক্ত সার্কিট ব্রেকারসহ; (c) লাইট ও ফ্যানের সাথে দ্বিতীয় আরেকটি লাইটে দুইটি সুইচ এমনভাবে, যেন যেকোনো সুইচ দিয়েই জ্বালানো ও নেভানো যায় (two দ্বিমুখী সুইচ, live side).
- --- the items above belong to part 11.6; the next to part 11.4 ---
- **নিজে করো ৪**: **চিত্র ১১.১৮** (a) 6 V on left (A top, D bottom); R₁ = 2 Ω on AB; R₂ = 3 Ω on BC; R₃ = 7 Ω on CD; D grounded; I clockwise. (b) 3 V on left; R₁ = 2 Ω from A to node B; from B two branches to D: middle R₂ = 1 Ω then point C then R₃ = 1 Ω; right R₄ = 2 Ω; D grounded.
  (১) 11.18(a), D ভূমিসংলগ্ন: A, B, C, D-এর বিভব? I? [calc: I = 0.5 A; A 6, B 5, C 3.5, D 0 V]
  (২) 11.18(a), D-এর বদলে C ভূমিসংলগ্ন: বিভব? I? [calc: I = 0.5 A; A 2.5, B 1.5, C 0, D −3.5 V]
  (৩) 11.18(b), D ভূমিসংলগ্ন: A, B, C, D-এর বিভব? [calc: R = 2+(2∥2) = 3 Ω, I = 1 A; A 3, B 1, C 0.5, D 0 V; 0.5 A in each branch]

## p.331-333 (৩২৬-৩২৮) — নমুনা প্রশ্ন: see questions.md
