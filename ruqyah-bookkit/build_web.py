#!/usr/bin/env python3
"""Build the web edition (web/index.html) from bn.txt and en.txt.

The page holds both languages, the full text, and the figures that the
manuscripts place with "@fig: name" lines. Styles and behaviour live in
web/style.css and web/app.js.

Usage: python3 build_web.py
"""
import html
import os
import re

HERE = os.path.dirname(os.path.abspath(__file__))
BN_DIGITS = str.maketrans("0123456789", "০১২৩৪৫৬৭৮৯")
TICK = '<svg viewBox="0 0 20 20" aria-hidden="true"><path d="M4 10.5l4 4 8-9"/></svg>'
CROSS = '<svg viewBox="0 0 20 20" aria-hidden="true"><path d="M5 5l10 10M15 5L5 15"/></svg>'


def dg(n, lang):
    return str(n).translate(BN_DIGITS) if lang == "bn" else str(n)


def quotes(s):
    s = re.sub(r'(^|[\s(\[—])"', r"\1“", s).replace('"', "”")
    s = re.sub(r"(^|[\s(\[—“-])'", r"\1‘", s).replace("'", "’")
    return s


def esc(s):
    return html.escape(quotes(s), quote=False)


# --------------------------------------------------------------------------
# Figures. Each takes the language and returns the inner HTML of a <figure>.
# Every string is (Bangla, English).
# --------------------------------------------------------------------------
FIG_ORDER = ["intents", "lawful", "diagnosis", "times", "eye", "line", "athar", "wird"]
FIG_TITLES = {
    "intents": ("নিয়ত বদলালে ফল বদলায়", "The intention changes the outcome"),
    "lawful": ("শরয়ী রুকইয়াহ চেনার উপায়", "Telling a lawful ruqyah from an unlawful one"),
    "diagnosis": ("অনুমান নয়, নথি", "A record, not a guess"),
    "times": ("যে সময়গুলোতে বাড়তি সতর্কতা", "Times for extra care"),
    "eye": ("নজর কীভাবে লাগে", "How the eye strikes"),
    "line": ("ইত্তিহাম আর তাখয়ীলের সীমারেখা", "The line between suspicion and imagining"),
    "athar": ("আসার নেওয়ার ধাপ", "Taking the trace, step by step"),
    "wird": ("দৈনিক অযীফা: সময় বেছে নিন, গুনে পড়ুন", "The daily portion: choose a time and count"),
}
FIG_SHORT = {
    "intents": ("নিয়ত", "Intention"), "lawful": ("শরয়ী রুকইয়াহ", "Lawful ruqyah"),
    "diagnosis": ("রোগ নির্ণয়", "Diagnosis"), "times": ("সতর্কতার সময়", "Times"),
    "eye": ("নজর", "The eye"), "line": ("ইত্তিহাম ও তাখয়ীল", "Suspicion and imagining"),
    "athar": ("আসার", "The trace"), "wird": ("দৈনিক অযীফা", "Daily portion"),
}


def seg(options, label):
    """Segmented control. options: [(value, text)], the first is selected."""
    out = [f'<div class="seg" role="group" aria-label="{html.escape(label)}">']
    for i, (val, text) in enumerate(options):
        out.append(f'<button type="button" data-val="{val}" aria-pressed="{"true" if i == 0 else "false"}">{esc(text)}</button>')
    return "".join(out) + "</div>"


def when(pairs):
    return "".join(f'<span data-when="{k}">{v}</span>' for k, v in pairs)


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
    out = ['<div class="two">']
    for cls, head, items, icon in (("y", t("যা থাকবে", "What it contains"), yes, TICK),
                                   ("x", t("যা থাকবে না", "What it never contains"), no, CROSS)):
        out.append(f'<div class="col {cls}"><h6>{esc(head)}</h6><ul>')
        out += [f"<li>{icon}<span>{esc(i)}</span></li>" for i in items]
        out.append("</ul></div>")
    out.append("</div>")
    cap = t("শর্তগুলো ড. নাসির আল-আকল ও শাইখ আব্দুল্লাহ আল-মানীর বক্তব্য থেকে, শাইখের গ্রন্থে যেভাবে এসেছে।",
            "The conditions are drawn from those of Dr. Nasir al-'Aql and Shaykh Abdullah al-Mani', as recorded in the Shaykh's book.")
    return "".join(out), cap, None


def steps(items, lang, arrow="arr"):
    out = ['<div class="flow steps">']
    for i, (head, sub) in enumerate(items, 1):
        if i > 1:
            out.append(f'<span class="{arrow}" aria-hidden="true"></span>')
        out.append(f'<div class="node"><span class="n">{dg(i, lang)}</span><b>{esc(head)}</b><small>{esc(sub)}</small></div>')
    return "".join(out) + "</div>"


def fig_diagnosis(t, lang):
    body = steps([
        (t("শুনুন ও লিখুন", "Listen and write"), t("সমস্যা, উপসর্গ ও রোগের ইতিহাস", "The problem, the symptoms, the history of the illness")),
        (t("সম্ভাবনা যাচাই করুন", "Weigh the possibilities"),
         t("ওয়াসওয়াসাজনিত মানসিক রোগ? নাকি শারীরিক রোগ, সঙ্গে শয়তানের হস্তক্ষেপ?",
           "A psychological illness of whispering? Or a bodily illness with the devil's interference?")),
        (t("তিলাওয়াত করুন", "Recite"), t("শিফা ও হিদায়াতের নিয়তে", "With the intention of healing and guidance")),
        (t("হাসপাতালে পাঠান", "Refer to the hospital"), t("আক্রান্ত অঙ্গের চিকিৎসার জন্য", "To treat the affected organ")),
    ], lang)
    body += f'<div class="bar-end">{esc(t("আরোগ্য আল্লাহর পক্ষ থেকে। ওষুধ ছাড়া যাবে না।", "Cure is from Allah. Medicine is not to be left."))}</div>'
    body += '<div class="chips no"><span class="lab">' + esc(t("এভাবে নয়", "Not like this")) + "</span>" + "".join(
        f"<span>{esc(c)}</span>" for c in (t('"কালো জাদু"', '"Black sorcery"'), t('"জিনের রাজত্ব"', '"Ruling jinn"'),
                                           t("মারধর", "Beating"), t("গলা চেপে ধরা", "Choking"))) + "</div>"
    cap = t("তৃতীয় ও চতুর্থ ধাপ সেই অবস্থার জন্য, যেখানে শারীরিক রোগের সঙ্গে শয়তানের সংযোগ আছে; শাইখের মতে এটিই সাধারণ অবস্থা।",
            "Steps three and four are for a bodily illness linked to a devil, which the Shaykh calls the common case.")
    return body, cap, None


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
    cols = [("y", t("ইত্তিহাম", "Suspicion"), t("হাদিসে ভিত্তি আছে", "Has a basis in the hadith"), 1),
            ("x", t("তাখয়ীল", "Imagining"), t("ফাতওয়া অনুযায়ী নিষিদ্ধ", "Forbidden by the fatwa"), 2)]
    body = '<div class="two">'
    for cls, head, badge, idx in cols:
        body += f'<div class="col {cls}"><h6>{esc(head)}</h6><span class="badge">{esc(badge)}</span><dl>'
        body += "".join(f"<div><dt>{esc(r[0])}</dt><dd>{esc(r[idx])}</dd></div>" for r in rows) + "</dl></div>"
    body += "</div>"
    cap = t("ভিত্তি: \"তোমরা কাকে সন্দেহ করো?\" হাদিস, স্থায়ী কমিটির ফাতওয়া নং ২০৩৬১ এবং ড. নাসির আল-আকলের ভূমিকা।",
            'Basis: the hadith "Whom do you suspect?", fatwa 20361 of the Permanent Committee, and the foreword of Dr. Nasir al-\'Aql.')
    return body, cap, None


def fig_athar(t, lang):
    body = steps([
        (t("রোগীকে জিজ্ঞেস করুন", "Ask the patient"),
         t("কাউকে সন্দেহ হয়? কেউ বর্ণনার কথা জানিয়েছে? স্বপ্নে কাউকে বা কোনো প্রাণীকে দেখেন?",
           "Does he suspect anyone? Was he told of a description? Does he see a person or an animal in dreams?")),
        (t("আসার নিন", "Take the trace"), t("খাবার বা পানীয়ের অবশিষ্টাংশ, অথবা দরজার হাতল মুছে", "What is left of food or drink, or a wiped door handle")),
        (t("পানিতে মেশান", "Mix it with water"), t("সামান্য আসারই যথেষ্ট", "A small trace is enough")),
        (t("ঢালুন ও পান করুন", "Pour and drink"), t("একবার মাথায় ঢালুন; নজর ভেতরে লাগলে কিছুটা পান করুন", "Pour once over the head; drink some if the eye struck inside")),
    ], lang)
    chips = [t("একবারই", "Once only"), t("সবার প্রতি সুধারণা", "A good opinion of everyone"), t("শত্রুতা নয়", "No enmity"),
             t("রাকী কারও নাম বলবেন না", "The raqi names no one"),
             t("কাউকে সন্দেহ না হলে সরাসরি রুকইয়াহ", "No one suspected? Go straight to ruqyah")]
    body += '<div class="chips yes"><span class="lab">' + esc(t("শর্ত", "Conditions")) + "</span>" + "".join(f"<span>{esc(c)}</span>" for c in chips) + "</div>"
    cap = t("শাইখের পদ্ধতি, তাঁর দেওয়া সীমারেখাসহ। পদ্ধতিটি সাহল ও আমির রাযিয়াল্লাহু আনহুমার হাদিসের ওপর প্রতিষ্ঠিত।",
            "The Shaykh's method, with the limits he sets on it. It rests on the hadith of Sahl and 'Amir, may Allah be pleased with them.")
    return body, cap, None


# (Bangla name, English name, Arabic, {slot: count}); count 0 = no fixed number.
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
    body = seg([("morning", t("সকাল", "Morning")), ("evening", t("সন্ধ্যা", "Evening")), ("sleep", t("ঘুমের সময়", "At sleep")),
                ("prayer", t("প্রতি ফরয সালাতের পর", "After each obligatory prayer")), ("any", t("উপলক্ষ ও সবসময়", "Occasions and always"))],
               t("সময় বেছে নিন", "Choose a time"))
    body += f'<p class="hint">{esc(t("গুনতে কার্ডে চাপ দিন।", "Tap a card to count."))}</p><div class="wird">'
    for bn, en, ar, slots, note in WIRD:
        attrs = "".join(f' data-{k}="{v}"' for k, v in slots.items())
        first = slots.get("morning")
        hidden = "" if first is not None else " hidden"
        label = f"{dg(0, lang)}/{dg(first, lang)}" if first else dg(0, lang)
        body += (f'<button type="button" class="w-item"{attrs}{hidden}>'
                 f'<svg viewBox="0 0 46 46" role="img" aria-label="{label}"><circle class="trk" cx="23" cy="23" r="18"/>'
                 f'<circle class="prg" cx="23" cy="23" r="18"/><text x="23" y="23">{label}</text></svg>'
                 f'<span><b>{esc(t(bn, en))}</b>'
                 + (f'<span class="wa" lang="ar">{ar}</span>' if ar else "")
                 + (f"<small>{esc(t(*note))}</small>" if note else "") + "</span></button>")
    body += f'</div><button type="button" class="reset">{esc(t("নতুন করে শুরু", "Start again"))}</button>'
    cap = t("সংখ্যাগুলো শাইখের বাছাই করা আযকারের ছক থেকে। গণনা কেবল এই পাতায় থাকে, কোথাও জমা হয় না।",
            "The counts are from the Shaykh's table of selected adhkar. The tally stays on this page and is not saved anywhere.")
    return body, cap, "morning"


FIGS = {"intents": fig_intents, "lawful": fig_lawful, "diagnosis": fig_diagnosis, "times": fig_times,
        "eye": fig_eye, "line": fig_line, "athar": fig_athar, "wird": fig_wird}


def figure(name, lang):
    t = lambda bn, en: bn if lang == "bn" else en
    body, cap, state = FIGS[name](t, lang)
    no = FIG_ORDER.index(name) + 1
    title = t(*FIG_TITLES[name])
    st = f' data-state="{state}"' if state else ""
    return (f'<figure class="fig fig-{name}" id="{lang}-fig-{name}"{st}>'
            f'<header><span class="no">{esc(t("চিত্র", "Figure"))} {dg(no, lang)}</span><h5>{esc(title)}</h5></header>'
            f"{body}<figcaption>{esc(cap)}</figcaption></figure>")


# --------------------------------------------------------------------------
# Manuscript -> HTML
# --------------------------------------------------------------------------
def load(lang):
    meta, lines, notes = {}, [], {}
    for raw in open(os.path.join(HERE, f"{lang}.txt"), encoding="utf-8").read().split("\n"):
        m = re.match(r"^%(\w+):\s*(.*)$", raw)
        if m:
            if m.group(1) != "toc":
                meta[m.group(1)] = m.group(2).strip()
            continue
        m = re.match(r"^\[\^(\w+)\]:\s*(.*)$", raw)
        if m:
            notes[m.group(1)] = m.group(2).strip()
            continue
        lines.append(raw.strip())
    return meta, lines, notes


def render(lang):
    meta, lines, notes = load(lang)
    t = lambda bn, en: bn if lang == "bn" else en
    out, toc, buf, items = [], [], [], []
    ch = {"n": -1, "fn": [], "open": False}

    def inline(text):
        s = esc(text)
        s = re.sub(r"\*\*(.+?)\*\*", r"<strong>\1</strong>", s)

        def note(m):
            ch["fn"].append(notes[m.group(1)])
            n = len(ch["fn"])
            return f'<sup><a href="#{lang}-n{ch["n"]}-{n}" id="{lang}-r{ch["n"]}-{n}">{dg(n, lang)}</a></sup>'

        return re.sub(r"\[\^(\w+)\]", note, s)

    def flush():
        if buf:
            out.append(f"<p>{inline(' '.join(buf))}</p>")
            buf.clear()
        if items:
            out.append('<ul class="li">' + "".join(items) + "</ul>")
            items.clear()

    def close():
        flush()
        if not ch["open"]:
            return
        if ch["fn"]:
            out.append('<aside class="notes"><ol>' + "".join(
                f'<li id="{lang}-n{ch["n"]}-{i}"><b><a href="#{lang}-r{ch["n"]}-{i}">{dg(i, lang)}</a></b><span>{esc(n)}</span></li>'
                for i, n in enumerate(ch["fn"], 1)) + "</ol></aside>")
        out.append("</section>")
        ch["fn"], ch["open"] = [], False

    for s in lines:
        if not s:
            if buf:
                flush()
            continue
        if s.startswith("# "):
            close()
            ch["n"] += 1
            ch["open"] = True
            title = s[2:]
            eyebrow, _, rest = title.partition(": ")
            if not rest:
                eyebrow, rest = "", title
            cid = f"{lang}-{ch['n']}"
            toc.append((cid, title))
            out.append(f'<section class="chapter" id="{cid}" data-ch="{ch["n"]}">'
                       + (f'<p class="eyebrow">{esc(eyebrow)}</p>' if eyebrow else "") + f"<h2>{esc(rest)}</h2>")
        elif s.startswith("@li:"):
            if buf:
                flush()
            mk, _, body = s[4:].strip().partition(" ")
            items.append(f'<li><span class="mk">{esc(mk)}</span><span>{inline(body)}</span></li>')
        elif not s.startswith(("## ", "@sub:", "@ar:", "@center:", "@fig:")):
            if items:
                flush()
            buf.append(s)
        else:
            flush()
            if s.startswith("## "):
                out.append(f"<h3>{inline(s[3:])}</h3>")
            elif s.startswith("@sub:"):
                out.append(f"<h4>{inline(s[5:].strip())}</h4>")
            elif s.startswith("@ar:"):
                out.append(f'<p class="ar" lang="ar" dir="rtl">{html.escape(s[4:].strip())}</p>')
            elif s.startswith("@center:"):
                out.append(f'<p class="tr">{inline(s[8:].strip())}</p>')
            elif s.startswith("@fig:"):
                out.append(figure(s[5:].strip(), lang))
            else:
                buf.append(s)
    close()

    figlinks = "".join(f'<a href="#{lang}-fig-{n}">{esc(t(*FIG_SHORT[n]))}</a>' for n in FIG_ORDER)
    hero = (f'<header class="hero"><p class="hero-ar" lang="ar" dir="rtl">{meta["title_ar"]}</p>'
            f'<h1>{esc(meta["title"])}</h1><p class="sub">{esc(meta["subtitle"])}</p>'
            f'<p class="credit"><span>{esc(meta["authorlabel"])} <strong>{esc(meta["author"])}</strong> {esc(meta["extra"])}</span>'
            f'<span>{esc(meta["translabel"])}: <strong>{esc(meta["translator"])}</strong></span>'
            f'<span>{esc(meta["publisher"])}</span></p>'
            f'<nav class="figindex" aria-label="{esc(t("চিত্রসূচি", "Figures"))}"><span>{esc(t("চিত্র", "Figures"))}</span>{figlinks}</nav></header>')
    toc_html = f'<ol class="lang-{lang}">' + "".join(f'<li><a href="#{c}">{esc(tt)}</a></li>' for c, tt in toc) + "</ol>"
    return meta, hero + "\n".join(out), toc_html


def main():
    bn_meta, bn_body, bn_toc = render("bn")
    en_meta, en_body, en_toc = render("en")
    page = f"""<!DOCTYPE html>
<html lang="bn" data-lang="bn">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ruqyah guide: as-Sadhan</title>
<meta name="claude:search" content="A bilingual Bangla and English book of ruqyah guidance drawn from the works of Shaykh Dr. Abdullah as-Sadhan. Readers switch language, move through eight chapters from a contents rail, and use eight animated figures, among them an evil-eye mechanism diagram and a daily adhkar counter. An interactive ebook, Islamic guide, ruqyah handbook.">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Amiri:wght@400;700&family=Anek+Bangla:wdth,wght@75..125,400..800&family=Tiro+Bangla:ital@0;1&display=swap">
<link rel="stylesheet" href="style.css">
<noscript><style>html[data-lang="bn"] main > .lang-en {{ display: block; }} .bar .seg, .tocbtn {{ display: none; }}</style></noscript>
</head>
<body>
<div class="bar">
  <span class="brand"><span class="lang-bn">{html.escape(bn_meta["title"])}</span><span class="lang-en">{html.escape(en_meta["title"])}</span></span>
  <button type="button" class="tocbtn" id="tocbtn" aria-controls="toc" aria-expanded="false"><span class="lang-bn">সূচিপত্র</span><span class="lang-en">Contents</span></button>
  <div class="seg" role="group" aria-label="ভাষা / Language">
    <button type="button" data-setlang="bn" lang="bn" aria-pressed="true">বাংলা</button>
    <button type="button" data-setlang="en" lang="en" aria-pressed="false">English</button>
  </div>
</div>
<div class="shell">
<nav class="toc" id="toc" aria-label="সূচিপত্র / Contents">
{bn_toc}
{en_toc}
</nav>
<main>
<div class="lang-bn" lang="bn">
{bn_body}
</div>
<div class="lang-en" lang="en">
{en_body}
</div>
</main>
</div>
<script src="app.js"></script>
</body>
</html>
"""
    dest = os.path.join(HERE, "web", "index.html")
    open(dest, "w", encoding="utf-8").write(page)
    print(f"built {dest} ({len(page) // 1024} KB)")


if __name__ == "__main__":
    main()
