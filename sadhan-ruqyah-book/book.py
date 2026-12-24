"""This book's own material for the build kit in ../ruqyah-bookkit: the page
texts, the eight figures in their order, and the figures kept out of print.

The kit's build_web.py, shots.js and build_book.py read this file; README.md
there explains the figure kinds. Every text is (Bangla, English).
"""
from webkit import compare, counter, dg, do_dont, esc, seg, step_flow, when

PAGE = {
    "title": "Ruqyah guide: as-Sadhan",
    "search": "A bilingual Bangla and English book of ruqyah guidance drawn from the works of Shaykh Dr. Abdullah as-Sadhan. Readers switch language, move through eight chapters from a contents rail, and use eight animated figures, among them an evil-eye mechanism diagram and a daily adhkar counter. An interactive ebook, Islamic guide, ruqyah handbook.",
}


def fig_intents(t, lang):
    cards = [
        ("pa", t("শিফা", "Healing"), t("রোগের আরোগ্য", "Cure of the illness")),
        ("pa", t("হিদায়াত", "Guidance"), t("মানুষ ও ভর করা জিনের জন্য", "For people and the attached jinn")),
        ("pb", t("পোড়ানো", "Burning"), t("শরীরের ভেতরের জিনকে", "The jinn inside the body")),
    ]
    out = [seg([("a", t("শিফা ও হিদায়াতের নিয়ত", "Healing and guidance")), ("b", t("শুধু পোড়ানোর নিয়ত", "Burning only"))],
               t("নিয়ত বেছে নিন", "Choose the intention"))]
    out.append('<div class="cards">')
    for i, (cls, name, sub) in enumerate(cards, 1):
        out.append(f'<div class="card {cls}"><span class="n">{dg(i, lang)}</span><b>{esc(name)}</b><small>{esc(sub)}</small></div>')
    out.append("</div>")
    rows = [
        (t("জিনের প্রতিক্রিয়া", "The jinn's response"),
         t("অধিকাংশ ক্ষেত্রে দ্রুত সাড়া", "A quick response in most cases"),
         t("জেদ, ঔদ্ধত্য ও প্রতিশোধ", "Stubbornness, defiance and retaliation")),
        (t("রোগীর অবস্থা", "The patient"),
         t("আগের সুস্থতায় ফিরে আসে", "Returns to his former health"),
         t("কষ্ট ও ক্লান্তি; তিলাওয়াত বাড়তি পরীক্ষা হয়ে দাঁড়ায়", "Hardship and exhaustion; the recitation becomes an added trial")),
        (t("চিকিৎসার মেয়াদ", "Length of treatment"),
         t("তিন দিনের কম", "Under three days"),
         t("দীর্ঘ, কখনো বছরের পর বছর", "Long, sometimes years")),
    ]
    out.append('<div class="rows">')
    for label, a, b in rows:
        out.append(f'<div class="row"><span>{esc(label)}</span><span>'
                   + when([("a", f'<b class="good">{esc(a)}</b>'), ("b", f'<b class="bad">{esc(b)}</b>')]) + "</span></div>")
    out.append("</div>")
    cap = t("শাইখের বর্ণনা অনুযায়ী। বিরল ক্ষেত্রে, প্রয়োজন হলে, বের করে দেওয়ার নিয়তও করা যায়।",
            "As the Shaykh describes it. In rare cases, when needed, expulsion may also be intended.")
    return "".join(out), cap, "a"


def fig_lawful(t, lang):
    yes = [t("কুরআনের আয়াত", "Verses of the Qur'an"),
           t("হাদিসে বর্ণিত দুআ", "Supplications reported in the Sunnah"),
           t("শিরক ও বিদআতমুক্ত, বোধগম্য শব্দ", "Understood words, free of shirk and innovation"),
           t("আরোগ্যদাতা একমাত্র আল্লাহ, এই বিশ্বাস", "The belief that Allah alone heals"),
           t("খাঁটি নিয়ত ও আল্লাহমুখী অন্তর", "A sincere intention and a heart turned to Allah")]
    no = [t("ধাঁধা ও তাবিজ", "Riddles and talismans"),
          t("সাংকেতিক চিহ্ন ও দুর্বোধ্য মন্ত্র", "Symbols and unintelligible formulas"),
          t("অস্পষ্ট ইশারা", "Obscure gestures"),
          t("রোগীর কাপড়, নখ বা চুল চাওয়া", "A request for the patient's clothing, nails or hair"),
          t("পরিবারের খুঁটিনাটি জানতে চাওয়া", "Questions about the details of the family")]
    cap = t("শর্তগুলো ড. নাসির আল-আকল ও শাইখ আব্দুল্লাহ আল-মানীর বক্তব্য থেকে, শাইখের গ্রন্থে যেভাবে এসেছে।",
            "The conditions are drawn from those of Dr. Nasir al-'Aql and Shaykh Abdullah al-Mani', as recorded in the Shaykh's book.")
    return do_dont(lang, do=(t("যা থাকবে", "What it contains"), yes), dont=(t("যা থাকবে না", "What it never contains"), no), caption=cap)


def fig_diagnosis(t, lang):
    steps = [
        (t("শুনুন ও লিখুন", "Listen and write"), t("সমস্যা, উপসর্গ ও রোগের ইতিহাস", "The problem, the symptoms, the history of the illness")),
        (t("সম্ভাবনা যাচাই করুন", "Weigh the possibilities"),
         t("ওয়াসওয়াসাজনিত মানসিক রোগ? নাকি শারীরিক রোগ, সঙ্গে শয়তানের হস্তক্ষেপ?",
           "A psychological illness of whispering? Or a bodily illness with the devil's interference?")),
        (t("তিলাওয়াত করুন", "Recite"), t("শিফা ও হিদায়াতের নিয়তে", "With the intention of healing and guidance")),
        (t("হাসপাতালে পাঠান", "Refer to the hospital"), t("আক্রান্ত অঙ্গের চিকিৎসার জন্য", "To treat the affected organ")),
    ]
    result = t("আরোগ্য আল্লাহর পক্ষ থেকে। ওষুধ ছাড়া যাবে না।", "Cure is from Allah. Medicine is not to be left.")
    avoid = [t('"কালো জাদু"', '"Black sorcery"'), t('"জিনের রাজত্ব"', '"Ruling jinn"'), t("মারধর", "Beating"), t("গলা চেপে ধরা", "Choking")]
    cap = t("তৃতীয় ও চতুর্থ ধাপ সেই অবস্থার জন্য, যেখানে শারীরিক রোগের সঙ্গে শয়তানের সংযোগ আছে; শাইখের মতে এটিই সাধারণ অবস্থা।",
            "Steps three and four are for a bodily illness linked to a devil, which the Shaykh calls the common case.")
    return step_flow(lang, steps, result=result, avoid=avoid, caption=cap)


def fig_times(t, lang):
    # year: four arcs, each the 40 days before a season boundary
    year = ('<svg viewBox="0 0 120 96" aria-hidden="true"><circle cx="60" cy="48" r="38" fill="none" stroke="currentColor" stroke-width="6"/>'
            '<circle class="hot ring" cx="60" cy="48" r="38" fill="none" stroke-width="6" stroke-dasharray="26.2 33.5" stroke-dashoffset="26.2"/>'
            + "".join(f'<circle class="mut" cx="{x}" cy="{y}" r="2.6"/>' for x, y in ((98, 48), (60, 86), (22, 48), (60, 10))) + "</svg>")
    dots = []
    for d in range(30):
        cx, cy = 10 + (d % 10) * 11.1, 26 + (d // 10) * 22
        cls = "goldf" if d + 1 in (13, 14, 15) else ""
        fill = "" if cls else ' fill="currentColor"'
        dots.append(f'<circle class="{cls}" cx="{cx:.1f}" cy="{cy}" r="{4.6 if cls else 3.4}"{fill}/>')
    month = f'<svg viewBox="0 0 120 96" aria-hidden="true">{"".join(dots)}</svg>'
    days = t("শ র সো ম বু বৃ শু", "Sa Su Mo Tu We Th Fr").split()
    week = '<div class="week" aria-hidden="true">' + "".join(
        f'<span class="{"w" if i in (2, 5) else ""}">{d}</span>' for i, d in enumerate(days)) + "</div>"
    day = ('<svg viewBox="0 0 120 96" aria-hidden="true"><line x1="4" y1="70" x2="116" y2="70" stroke="currentColor" stroke-width="2"/>'
           '<path d="M12 70 A48 48 0 0 1 108 70" fill="none" stroke="currentColor" stroke-width="2" stroke-dasharray="3 4"/>'
           '<circle class="hotf" cx="12" cy="70" r="5"/><circle class="hotf" cx="60" cy="22" r="5"/><circle class="hotf" cx="108" cy="70" r="5"/>'
           '<circle class="sun" r="4"/></svg>')
    panels = [
        (t("বছর", "Year"), year, t("প্রতি ঋতু শুরুর আগের চল্লিশ দিন", "The forty days before each season")),
        (t("মাস", "Month"), month, t("মাসের মাঝামাঝি; ১৩, ১৪ ও ১৫ তারিখে সিয়াম সুন্নাত", "Mid-month; fasting the 13th, 14th and 15th is Sunnah")),
        (t("সপ্তাহ", "Week"), week, t("সোম ও বৃহস্পতিবার শয়তানের প্রভাব দুর্বল; বাকি দিনগুলোতে তা বাড়ে", "The devil's hold weakens on Monday and Thursday and grows on the other days")),
        (t("দিন", "Day"), day, t("সূর্যোদয়, ঠিক দুপুর ও সূর্যাস্ত", "Sunrise, high noon and sunset")),
    ]
    body = '<div class="times">' + "".join(
        f'<div class="tm"><b>{esc(k)}</b><div class="g">{g}</div><p>{esc(p)}</p></div>' for k, g, p in panels) + "</div>"
    cap = t("শাইখের বর্ণনা অনুযায়ী। ঝুঁকির সময়গুলোতে যিকিরে গাফলতি করা যাবে না।",
            "As the Shaykh describes. At the times of risk dhikr is not to be neglected.")
    return body, cap, None


def fig_eye(t, lang):
    body = seg([("a", t("যিকির ছাড়া বর্ণনা", "Described without dhikr")),
                ("b", t("বরকতের দুআসহ বর্ণনা", "Described with a prayer for blessing")),
                ("c", t("বর্ণিত ব্যক্তির সুরক্ষা আছে", "The one described has protection"))],
               t("অবস্থা বেছে নিন", "Choose the case"))
    plain = esc(t("বর্ণনা দিল, আল্লাহর নাম নিল না", "Describes him and does not mention Allah"))
    blessed = esc(t("আল্লাহর নাম নিল, বরকতের দুআ করল", "Mentions Allah and asks blessing"))
    seize = esc(t("বর্ণনাটি লুফে নেয়", "Seizes the description"))
    body += ('<div class="flow">'
             f'<div class="node n1"><span class="k">{esc(t("বর্ণনাকারী", "The describer"))}</span>'
             f'<b>{when([("a c", plain), ("b", blessed)])}</b></div>'
             '<span class="arr s e1" aria-hidden="true"></span>'
             f'<div class="node n2"><span class="k">{esc(t("উপস্থিত শয়তান", "A devil that is present"))}</span>'
             f'<b>{when([("a c", seize), ("b", esc(t("ধরার মতো কিছু পায় না", "Finds nothing to seize")))])}</b></div>'
             '<span class="arr s e2" aria-hidden="true"></span>'
             f'<div class="node n3"><span class="k">{esc(t("বর্ণিত ব্যক্তি", "The one described"))}</span><b>'
             + when([("a", f'<span class="bad">{esc(t("আল্লাহর অনুমতিতে ক্ষতি", "Harm, by Allah’s permission"))}</span>'),
                     ("b", f'<span class="good">{esc(t("নিরাপদ", "Safe"))}</span>'),
                     ("c", f'<span class="good">{esc(t("সুরক্ষা থাকায় ক্ষতি হয় না", "No harm, because he is protected"))}</span>')])
             + "</b></div></div>")
    body += '<div class="chips yes"><span>' + esc(t("চোখ কারণ নয়: অন্ধ ব্যক্তির নজরও লাগে", "The organ of sight is not the cause: a blind person can afflict")) + "</span></div>"
    cap = t("নজর সম্পর্কে শাইখের ব্যাখ্যা: যা বের হয় তা আল্লাহর যিকির ছাড়া উচ্চারিত একটি বর্ণনা।",
            "The Shaykh's explanation of the eye: what goes out is a description spoken without the remembrance of Allah.")
    return body, cap, "a"


def fig_line(t, lang):
    rows = [
        (t("কে চিহ্নিত করে", "Who identifies"), t("রোগী নিজে", "The patient himself"),
         t("রাকী, অথবা রাকীর নির্দেশে", "The raqi, or at the raqi's instruction")),
        (t("কীসের ভিত্তিতে", "On what basis"), t("মনে পড়া বাস্তব ঘটনা, কথা বা পরিস্থিতি", "A real incident, word or situation he recalls"),
         t("তিলাওয়াতের সময় জোর করে আনা কল্পনার ছবি", "An image forced up in the imagination during recitation")),
        (t("কতটা নিশ্চিত", "How certain"), t("ধারণামাত্র; কেবল ইঙ্গিত", "Conjecture; an indication only"),
         t("অকাট্য প্রমাণ ধরে নেওয়া হয়", "Treated as decisive proof")),
        (t("ফল", "What follows"), t("সুধারণা রেখে আসার নেওয়া", "A trace is taken, with a good opinion kept"),
         t("শত্রুতা ও ভয়; জিনদের খেলার সুযোগ", "Enmity and fear; room for the jinn to play")),
    ]
    cols = [(t("ইত্তিহাম", "Suspicion"), t("হাদিসে ভিত্তি আছে", "Has a basis in the hadith"), "good"),
            (t("তাখয়ীল", "Imagining"), t("ফাতওয়া অনুযায়ী নিষিদ্ধ", "Forbidden by the fatwa"), "bad")]
    cap = t("ভিত্তি: \"তোমরা কাকে সন্দেহ করো?\" হাদিস, স্থায়ী কমিটির ফাতওয়া নং ২০৩৬১ এবং ড. নাসির আল-আকলের ভূমিকা।",
            'Basis: the hadith "Whom do you suspect?", fatwa 20361 of the Permanent Committee, and the foreword of Dr. Nasir al-\'Aql.')
    return compare(lang, cols, rows, caption=cap)


def fig_athar(t, lang):
    steps = [
        (t("রোগীকে জিজ্ঞেস করুন", "Ask the patient"),
         t("কাউকে সন্দেহ হয়? কেউ বর্ণনার কথা জানিয়েছে? স্বপ্নে কাউকে বা কোনো প্রাণীকে দেখেন?",
           "Does he suspect anyone? Was he told of a description? Does he see a person or an animal in dreams?")),
        (t("আসার নিন", "Take the trace"), t("খাবার বা পানীয়ের অবশিষ্টাংশ, অথবা দরজার হাতল মুছে", "What is left of food or drink, or a wiped door handle")),
        (t("পানিতে মেশান", "Mix it with water"), t("সামান্য আসারই যথেষ্ট", "A small trace is enough")),
        (t("ঢালুন ও পান করুন", "Pour and drink"), t("একবার মাথায় ঢালুন; নজর ভেতরে লাগলে কিছুটা পান করুন", "Pour once over the head; drink some if the eye struck inside")),
    ]
    keep = [t("একবারই", "Once only"), t("সবার প্রতি সুধারণা", "A good opinion of everyone"), t("শত্রুতা নয়", "No enmity"),
            t("রাকী কারও নাম বলবেন না", "The raqi names no one"),
            t("কাউকে সন্দেহ না হলে সরাসরি রুকইয়াহ", "No one suspected? Go straight to ruqyah")]
    cap = t("শাইখের পদ্ধতি, তাঁর দেওয়া সীমারেখাসহ। পদ্ধতিটি সাহল ও আমির রাযিয়াল্লাহু আনহুমার হাদিসের ওপর প্রতিষ্ঠিত।",
            "The Shaykh's method, with the limits he sets on it. It rests on the hadith of Sahl and 'Amir, may Allah be pleased with them.")
    return step_flow(lang, steps, keep=keep, keep_label=t("শর্ত", "Conditions"), caption=cap)


# (Bangla name, English name, Arabic, {slot: count}, note); count 0 = no fixed number.
# "any" also carries the occasion text.
WIRD = [
    ("আয়াতুল কুরসী", "Ayat al-Kursi", "", {"morning": 1, "evening": 1, "sleep": 1, "prayer": 1}, None),
    ("সূরা আল-বাকারার শেষ দুই আয়াত", "The last two verses of al-Baqarah", "", {"evening": 1, "sleep": 1},
     ("সন্ধ্যায় অথবা ঘুমের আগে", "In the evening or before sleep")),
    ("সূরা আল-ইখলাস, আল-ফালাক ও আন-নাস", "Al-Ikhlas, al-Falaq and an-Nas", "", {"morning": 3, "evening": 3, "sleep": 1, "prayer": 1}, None),
    ("লা হাওলা ওয়া লা কুওয়াতা ইল্লা বিল্লাহ", "La hawla wa la quwwata illa billah", "لا حول ولا قوة إلا بالله", {"any": 0},
     ("নির্দিষ্ট সংখ্যা ছাড়া, বেশি বেশি", "Abundantly, with no set number")),
    ("সব ক্ষতি থেকে সুরক্ষা", "A guard from every harm", "بسم الله الذي لا يضر مع اسمه شيء في الأرض ولا في السماء وهو السميع العليم",
     {"morning": 3, "evening": 3}, None),
    ("আল্লাহর পরিপূর্ণ কালিমার আশ্রয়", "Refuge in Allah's perfect words", "أعوذ بكلمات الله التامات من شر ما خلق", {"evening": 3, "any": 1},
     ("সন্ধ্যায় তিনবার; কোনো জায়গায় অবতরণ করলে একবার", "Three times in the evening; once on stopping at any place")),
    ("হাসবিয়াল্লাহ", "Hasbiyallah", "حسبي الله لا إله إلا هو عليه توكلت وهو رب العرش العظيم", {"morning": 7, "evening": 7}, None),
    ("তাহলীল", "Tahlil", "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير", {"morning": 10, "evening": 10},
     ("অথবা দিনে একশ বার বা তার বেশি", "Or a hundred times a day or more")),
    ("ঘর থেকে বের হওয়ার দুআ", "On leaving the house", "بسم الله، توكلت على الله، ولا حول ولا قوة إلا بالله", {"any": 1},
     ("ঘর থেকে প্রতিবার বের হওয়ার সময়", "On every leaving of the house")),
    ("মসজিদে প্রবেশের দুআ", "On entering the mosque", "أعوذ بالله العظيم وبوجهه الكريم وسلطانه القديم من الشيطان الرجيم", {"any": 1},
     ("মসজিদে প্রবেশের সময়", "On entering the mosque")),
    ("ইস্তিগফার", "Seeking forgiveness", "أستغفر الله الذي لا إله إلا هو الحي القيوم وأتوب إليه", {"any": 0}, ("বেশি বেশি", "Abundantly")),
    ("দরূদ", "Salah upon the Prophet", "", {"morning": 10, "evening": 10},
     ("সর্বনিম্ন দশবার; ঊর্ধ্বসীমা নেই", "At least ten; no upper limit")),
    ("জামাআতের সঙ্গে পাঁচ ওয়াক্ত সালাত", "The five prayers in congregation", "", {"any": 5},
     ("প্রতিদিন, মসজিদে", "Every day, in the mosque")),
    ("আল্লাহর হিফাযতে সোপর্দ করা", "Entrusting to Allah's keeping", "أستودعكم الله الذي لا تضيع ودائعه", {"any": 1},
     ("যা হিফাযতে রাখতে চান তার ওপর", "Over anything you want kept safe")),
]


def fig_wird(t, lang):
    slots = [("morning", t("সকাল", "Morning")), ("evening", t("সন্ধ্যা", "Evening")), ("sleep", t("ঘুমের সময়", "At sleep")),
             ("prayer", t("প্রতি ফরয সালাতের পর", "After each obligatory prayer")), ("any", t("উপলক্ষ ও সবসময়", "Occasions and always"))]
    items = [(t(bn, en), ar, counts, t(*note) if note else None) for bn, en, ar, counts, note in WIRD]
    cap = t("সংখ্যাগুলো শাইখের বাছাই করা আযকারের ছক থেকে। গণনা কেবল এই পাতায় থাকে, কোথাও জমা হয় না।",
            "The counts are from the Shaykh's table of selected adhkar. The tally stays on this page and is not saved anywhere.")
    return counter(lang, slots, items, caption=cap)


# name (also in "@fig: name" and the image file names), title, short title for the index, function
FIGURES = [
    ("intents", ("নিয়ত বদলালে ফল বদলায়", "The intention changes the outcome"), ("নিয়ত", "Intention"), fig_intents),
    ("lawful", ("শরয়ী রুকইয়াহ চেনার উপায়", "Telling a lawful ruqyah from an unlawful one"), ("শরয়ী রুকইয়াহ", "Lawful ruqyah"), fig_lawful),
    ("diagnosis", ("অনুমান নয়, নথি", "A record, not a guess"), ("রোগ নির্ণয়", "Diagnosis"), fig_diagnosis),
    ("times", ("যে সময়গুলোতে বাড়তি সতর্কতা", "Times for extra care"), ("সতর্কতার সময়", "Times"), fig_times),
    ("eye", ("নজর কীভাবে লাগে", "How the eye strikes"), ("নজর", "The eye"), fig_eye),
    ("line", ("ইত্তিহাম আর তাখয়ীলের সীমারেখা", "The line between suspicion and imagining"), ("ইত্তিহাম ও তাখয়ীল", "Suspicion and imagining"), fig_line),
    ("athar", ("আসার নেওয়ার ধাপ", "Taking the trace, step by step"), ("আসার", "The trace"), fig_athar),
    ("wird", ("দৈনিক অযীফা: সময় বেছে নিন, গুনে পড়ুন", "The daily portion: choose a time and count"), ("দৈনিক অযীফা", "Daily portion"), fig_wird),
]

# the tap counter has no printed form; the chapter text carries the same list
WEB_ONLY = {"wird"}
