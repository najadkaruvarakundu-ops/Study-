package com.example.data.content

import com.example.data.local.KanjiEntity

object KanjiContent {
    val initialKanji: List<KanjiEntity> = listOf(
        KanjiEntity(
            id = "k01", character = "日", meaningEn = "Day / Sun", meaningMl = "ദിവസം / സൂര്യൻ",
            onyomi = "ニチ・ジツ", kunyomi = "ひ・か", strokeCount = 4, jlptLevel = "N5",
            strokeHints = "1. Left vertical down|2. Top-to-right corner hook|3. Middle horizontal left-to-right|4. Bottom closing horizontal",
            exampleVocab = "日本 (にほん - Japan) ・ 毎日 (まいにち - Every day)",
            exampleSentenceJa = "今日は日曜日です。", exampleSentenceEn = "Today is Sunday.",
            exampleSentenceMl = "ഇന്ന് ഞായറാഴ്ചയാണ്."
        ),
        KanjiEntity(
            id = "k02", character = "月", meaningEn = "Month / Moon", meaningMl = "മാസം / ചന്ദ്രൻ",
            onyomi = "ゲツ・ガツ", kunyomi = "つき", strokeCount = 4, jlptLevel = "N5",
            strokeHints = "1. Left curved vertical|2. Top horizontal and right hook|3. First inner bar|4. Second inner bar",
            exampleVocab = "一月 (いちがつ - January) ・ 月曜日 (げつようび - Monday)",
            exampleSentenceJa = "来月、日本へ行きます。", exampleSentenceEn = "Next month I am going to Japan.",
            exampleSentenceMl = "അടുത്ത മാസം ഞാൻ ജപ്പാനിലേക്ക് പോകുന്നു."
        ),
        KanjiEntity(
            id = "k03", character = "火", meaningEn = "Fire", meaningMl = "തീ",
            onyomi = "カ", kunyomi = "ひ", strokeCount = 4, jlptLevel = "N5",
            strokeHints = "1. Left dot|2. Right short flick|3. Center curve down-left|4. Right diagonal sweep",
            exampleVocab = "火曜日 (かようび - Tuesday) ・ 火事 (かじ - Fire hazard)",
            exampleSentenceJa = "火に気をつけてください。", exampleSentenceEn = "Please be careful with fire.",
            exampleSentenceMl = "തീയെ ശ്രദ്ധിക്കുക."
        ),
        KanjiEntity(
            id = "k04", character = "水", meaningEn = "Water", meaningMl = "വെള്ളം",
            onyomi = "スイ", kunyomi = "みず", strokeCount = 4, jlptLevel = "N5",
            strokeHints = "1. Center vertical with hook|2. Left horizontal-diagonal sweep|3. Top-right short diagonal|4. Bottom-right sweep",
            exampleVocab = "水曜日 (すいようび - Wednesday) ・ 水道 (すいどう - Water supply)",
            exampleSentenceJa = "冷たい水を飲みます。", exampleSentenceEn = "I drink cold water.",
            exampleSentenceMl = "ഞാൻ തണുത്ത വെള്ളം കുടിക്കുന്നു."
        ),
        KanjiEntity(
            id = "k05", character = "木", meaningEn = "Tree / Wood", meaningMl = "മരം / തടി",
            onyomi = "モク・ボク", kunyomi = "き", strokeCount = 4, jlptLevel = "N5",
            strokeHints = "1. Horizontal bar|2. Center vertical down|3. Left diagonal leg|4. Right diagonal leg",
            exampleVocab = "木曜日 (もくようび - Thursday) ・ 大木 (たいぼく - Large tree)",
            exampleSentenceJa = "公園に大きい木があります。", exampleSentenceEn = "There is a big tree in the park.",
            exampleSentenceMl = "പാർക്കിൽ വലിയൊരു മരമുണ്ട്."
        ),
        KanjiEntity(
            id = "k06", character = "金", meaningEn = "Gold / Money / Metal", meaningMl = "സ്വർണ്ണം / പണം / ലോഹം",
            onyomi = "キン・コン", kunyomi = "かね", strokeCount = 8, jlptLevel = "N5",
            strokeHints = "1. Left roof diagonal|2. Right roof diagonal|3. Upper horizontal|4. Middle horizontal|5. Center vertical|6. Left dot|7. Right flick|8. Base horizontal",
            exampleVocab = "お金 (おかね - Money) ・ 金曜日 (きんようび - Friday)",
            exampleSentenceJa = "銀行でお金をおろします。", exampleSentenceEn = "I withdraw money at the bank.",
            exampleSentenceMl = "ഞാൻ ബാങ്കിൽ നിന്ന് പണം പിൻവലിക്കുന്നു."
        ),
        KanjiEntity(
            id = "k07", character = "土", meaningEn = "Earth / Soil", meaningMl = "മണ്ണ് / ഭൂമി",
            onyomi = "ド・ト", kunyomi = "つち", strokeCount = 3, jlptLevel = "N5",
            strokeHints = "1. Short upper horizontal|2. Center vertical down|3. Long base horizontal",
            exampleVocab = "土曜日 (どようび - Saturday) ・ 土地 (とち - Land)",
            exampleSentenceJa = "土曜日に買い物します。", exampleSentenceEn = "I shop on Saturday.",
            exampleSentenceMl = "ഞാൻ ശനിയാഴ്ച ഷോപ്പിംഗ് നടത്തുന്നു."
        ),
        KanjiEntity(
            id = "k08", character = "人", meaningEn = "Person", meaningMl = "വ്യക്തി / മനുഷ്യൻ",
            onyomi = "ジン・ニン", kunyomi = "ひと", strokeCount = 2, jlptLevel = "N5",
            strokeHints = "1. Left sweeping curve|2. Right supporting diagonal",
            exampleVocab = "日本人 (にほんじん - Japanese person) ・ 三人 (さんにん - 3 people)",
            exampleSentenceJa = "あの人は親切です。", exampleSentenceEn = "That person is kind.",
            exampleSentenceMl = "ആ വ്യക്തി വളരെ ദയാലുവാണ്."
        ),
        KanjiEntity(
            id = "k09", character = "本", meaningEn = "Book / Origin", meaningMl = "പുസ്തകം / മൂലം",
            onyomi = "ホン", kunyomi = "もと", strokeCount = 5, jlptLevel = "N5",
            strokeHints = "1. Horizontal bar|2. Vertical stem|3. Left sweep|4. Right sweep|5. Short bottom crossing stroke",
            exampleVocab = "日本 (にほん - Japan) ・ 本屋 (ほんや - Bookstore)",
            exampleSentenceJa = "日本語の本を読みます。", exampleSentenceEn = "I read a Japanese book.",
            exampleSentenceMl = "ഞാൻ ജാപ്പനീസ് പുസ്തകം വായിക്കുന്നു."
        ),
        KanjiEntity(
            id = "k10", character = "学", meaningEn = "Study / Learning", meaningMl = "പഠനം / വിദ്യാഭ്യാസം",
            onyomi = "ガク", kunyomi = "まな(ぶ)", strokeCount = 8, jlptLevel = "N5",
            strokeHints = "1-3. Three top dots|4-5. Crown cover|6-8. Child radical (子) below",
            exampleVocab = "学校 (がっこう - School) ・ 学生 (がくせい - Student)",
            exampleSentenceJa = "私は日本語を学びます。", exampleSentenceEn = "I learn Japanese.",
            exampleSentenceMl = "ഞാൻ ജാപ്പനീസ് പഠിക്കുന്നു."
        ),
        KanjiEntity(
            id = "k11", character = "生", meaningEn = "Life / Birth / Student", meaningMl = "ജീവിതം / ജനനം",
            onyomi = "セイ・ショウ", kunyomi = "い(きる)・う(まれる)", strokeCount = 5, jlptLevel = "N5",
            strokeHints = "1. Upper-left diagonal|2. Top horizontal|3. Center vertical|4. Middle horizontal|5. Base horizontal",
            exampleVocab = "先生 (せんせい - Teacher) ・ 生活 (せいかつ - Daily life)",
            exampleSentenceJa = "日本の生活に慣れました。", exampleSentenceEn = "I got used to life in Japan.",
            exampleSentenceMl = "ജപ്പാനിലെ ജീവിതവുമായി ഞാൻ പൊരുത്തപ്പെട്ടു."
        ),
        KanjiEntity(
            id = "k12", character = "時", meaningEn = "Time / Hour", meaningMl = "സമയം / മണിക്കൂർ",
            onyomi = "ジ", kunyomi = "とき", strokeCount = 10, jlptLevel = "N5",
            strokeHints = "1-4. Left Sun radical (日)|5-7. Top Earth (土)|8-10. Bottom Measure (寸)",
            exampleVocab = "時間 (じかん - Time) ・ 九時 (くじ - 9 o'clock)",
            exampleSentenceJa = "今、何時ですか。", exampleSentenceEn = "What time is it now?",
            exampleSentenceMl = "ഇപ്പോൾ സമയം എത്രയായി?"
        ),
        KanjiEntity(
            id = "k13", character = "行", meaningEn = "Go / Carry out", meaningMl = "പോകുക / നടത്തുക",
            onyomi = "コウ・ギョウ", kunyomi = "い(く)・おこな(う)", strokeCount = 6, jlptLevel = "N5",
            strokeHints = "1-3. Left step radical (彳)|4. Right top bar|5. Right lower bar|6. Right vertical hook",
            exampleVocab = "銀行 (ぎんこう - Bank) ・ 旅行 (りょこう - Travel)",
            exampleSentenceJa = "明日、駅へ行きます。", exampleSentenceEn = "I will go to the station tomorrow.",
            exampleSentenceMl = "നാളെ ഞാൻ സ്റ്റേഷനിലേക്ക് പോകും."
        ),
        KanjiEntity(
            id = "k14", character = "食", meaningEn = "Eat / Food", meaningMl = "ഭക്ഷണം / കഴിക്കുക",
            onyomi = "ショク", kunyomi = "た(べる)", strokeCount = 9, jlptLevel = "N5",
            strokeHints = "1-2. Top roof (人)|3. Top dot|4-7. Center box (良)|8-9. Lower sweeping legs",
            exampleVocab = "食堂 (しょくどう - Cafeteria) ・ 食事 (しょくじ - Meal)",
            exampleSentenceJa = "朝ご飯を食べました。", exampleSentenceEn = "I ate breakfast.",
            exampleSentenceMl = "ഞാൻ പ്രഭാതഭക്ഷണം കഴിച്ചു."
        ),
        KanjiEntity(
            id = "k15", character = "見", meaningEn = "See / Look", meaningMl = "കാണുക / നോക്കുക",
            onyomi = "ケン", kunyomi = "み(る)", strokeCount = 7, jlptLevel = "N5",
            strokeHints = "1-5. Top Eye radical (目)|6. Left curved leg|7. Right hooked leg",
            exampleVocab = "見学 (けんがく - Observation tour) ・ 意見 (いけん - Opinion)",
            exampleSentenceJa = "マニュアルを見てください。", exampleSentenceEn = "Please look at the manual.",
            exampleSentenceMl = "ദയവായി മാനുവൽ നോക്കൂ."
        ),
        KanjiEntity(
            id = "k16", character = "電", meaningEn = "Electricity", meaningMl = "വൈദ്യുതി",
            onyomi = "デン", kunyomi = "—", strokeCount = 13, jlptLevel = "N5",
            strokeHints = "1-8. Top Rain radical (雨)|9-13. Bottom lightning tail",
            exampleVocab = "電車 (でんしゃ - Train) ・ 電源 (でんげん - Power supply)",
            exampleSentenceJa = "電源を確認してください。", exampleSentenceEn = "Please check the power supply.",
            exampleSentenceMl = "ദയവായി പവർ സപ്ലൈ പരിശോധിക്കൂ."
        ),
        // JLPT N4 Kanji
        KanjiEntity(
            id = "k17", character = "働", meaningEn = "Work / Labor", meaningMl = "ജോലി ചെയ്യുക",
            onyomi = "ドウ", kunyomi = "はたら(く)", strokeCount = 13, jlptLevel = "N4",
            strokeHints = "1-2. Person radical (亻)|3-11. Heavy (重)|12-13. Power (力)",
            exampleVocab = "労働 (ろうどう - Labor) ・ 働く (はたらく - To work)",
            exampleSentenceJa = "日本の工場で働いています。", exampleSentenceEn = "I work at a Japanese factory.",
            exampleSentenceMl = "ഞാൻ ഒരു ജാപ്പനീസ് ഫാക്ടറിയിൽ ജോലി ചെയ്യുന്നു."
        ),
        KanjiEntity(
            id = "k18", character = "安", meaningEn = "Safe / Peaceful / Cheap", meaningMl = "സുരക്ഷിതം / വിലകുറഞ്ഞത്",
            onyomi = "アン", kunyomi = "やす(い)", strokeCount = 6, jlptLevel = "N4",
            strokeHints = "1-3. Roof radical (宀)|4-6. Woman radical (女)",
            exampleVocab = "安全 (あんぜん - Safety) ・ 安心 (あんしん - Relief)",
            exampleSentenceJa = "安全を確認してから始めます。", exampleSentenceEn = "I begin after confirming safety.",
            exampleSentenceMl = "സുരക്ഷ ഉറപ്പാക്കിയ ശേഷം ഞാൻ തുടങ്ങുന്നു."
        ),
        KanjiEntity(
            id = "k19", character = "全", meaningEn = "Whole / All / Complete", meaningMl = "മുഴുവൻ / എല്ലാം",
            onyomi = "ゼン", kunyomi = "まった(く)・すべ(て)", strokeCount = 6, jlptLevel = "N4",
            strokeHints = "1-2. Top roof (人)|3-6. King radical (王)",
            exampleVocab = "全部 (ぜんぶ - All) ・ 安全 (あんぜん - Safety)",
            exampleSentenceJa = "全部で二十個あります。", exampleSentenceEn = "There are twenty in total.",
            exampleSentenceMl = "ആകെ ഇരുപതെണ്ണം ഉണ്ട്."
        ),
        KanjiEntity(
            id = "k20", character = "工", meaningEn = "Craft / Construction / Industry", meaningMl = "വ്യവസായം / നിർമ്മാണം",
            onyomi = "コウ・ク", kunyomi = "—", strokeCount = 3, jlptLevel = "N4",
            strokeHints = "1. Top horizontal bar|2. Center vertical down|3. Bottom horizontal bar",
            exampleVocab = "工場 (こうじょう - Factory) ・ 工具 (こうぐ - Tools)",
            exampleSentenceJa = "工具を元の場所に戻します。", exampleSentenceEn = "I return the tools to their original place.",
            exampleSentenceMl = "ഞാൻ ഉപകരണങ്ങൾ പഴയ സ്ഥലത്ത് തിരികെ വെക്കുന്നു."
        ),
        KanjiEntity(
            id = "k21", character = "場", meaningEn = "Place / Location / Site", meaningMl = "സ്ഥലം / തൊഴിലിടം",
            onyomi = "ジョウ", kunyomi = "ば", strokeCount = 12, jlptLevel = "N4",
            strokeHints = "1-3. Earth radical (土)|4-7. Top Sun (日)|8. Horizontal bar|9-12. Lower curved strokes",
            exampleVocab = "職場 (しょくば - Workplace) ・ 場所 (ばしょ - Location)",
            exampleSentenceJa = "職場のルールを守ります。", exampleSentenceEn = "I follow workplace rules.",
            exampleSentenceMl = "ഞാൻ തൊഴിലിടത്തെ നിയമങ്ങൾ പാലിക്കുന്നു."
        ),
        // JLPT N3 Kanji
        KanjiEntity(
            id = "k22", character = "危", meaningEn = "Dangerous / Fear", meaningMl = "അപകടകരം",
            onyomi = "キ", kunyomi = "あぶ(ない)", strokeCount = 6, jlptLevel = "N3",
            strokeHints = "1-2. Top hook (ク)|3-4. Cliff enclosure (厂)|5-6. Kneeling figure (厄)",
            exampleVocab = "危険 (きけん - Danger) ・ 危ない (あぶない - Dangerous)",
            exampleSentenceJa = "危ないですから気をつけてください。", exampleSentenceEn = "Please be careful because it is dangerous.",
            exampleSentenceMl = "അപകടകരമായതിനാൽ ദയവായി ശ്രദ്ധിക്കുക."
        ),
        KanjiEntity(
            id = "k23", character = "品", meaningEn = "Goods / Product / Quality", meaningMl = "ഉൽപ്പന്നം / ഗുണം",
            onyomi = "ヒン", kunyomi = "しな", strokeCount = 9, jlptLevel = "N3",
            strokeHints = "1-3. Top box (口)|4-6. Bottom-left box (口)|7-9. Bottom-right box (口)",
            exampleVocab = "品質 (ひんしつ - Quality) ・ 製品 (せいひん - Manufactured product)",
            exampleSentenceJa = "製品を一つずつ検査します。", exampleSentenceEn = "I inspect the products one by one.",
            exampleSentenceMl = "ഞാൻ ഉൽപ്പന്നങ്ങൾ ഓരോന്നായി പരിശോധിക്കുന്നു."
        ),
        KanjiEntity(
            id = "k24", character = "確", meaningEn = "Certain / Confirm / Verify", meaningMl = "ഉറപ്പ് / സ്ഥിരീകരിക്കുക",
            onyomi = "カク", kunyomi = "たし(か)", strokeCount = 15, jlptLevel = "N3",
            strokeHints = "1-5. Left Stone radical (石)|6-7. Crown cover|8-15. Bird radical (隹)",
            exampleVocab = "確認 (かくにん - Confirmation) ・ 正確 (せいかく - Accurate)",
            exampleSentenceJa = "番号を正確に確認しました。", exampleSentenceEn = "I confirmed the number accurately.",
            exampleSentenceMl = "ഞാൻ നമ്പർ കൃത്യമായി ഉറപ്പുവരുത്തി."
        )
    )
}
