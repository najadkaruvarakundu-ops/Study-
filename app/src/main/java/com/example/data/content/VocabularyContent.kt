package com.example.data.content

import com.example.data.local.VocabularyEntity

object VocabularyContent {
    val categories: List<String> = listOf(
        "Greetings",
        "Everyday Life",
        "Numbers",
        "Time & Dates",
        "Food",
        "Shopping",
        "Transportation",
        "Family",
        "Work",
        "Factory",
        "Safety",
        "Manufacturing",
        "Communication"
    )

    val initialVocabulary: List<VocabularyEntity> = listOf(
        // Greetings (5)
        VocabularyEntity(
            id = "v01", wordJa = "おはようございます", readingHira = "おはようございます",
            romaji = "Ohayou gozaimasu", meaningEn = "Good morning (polite)",
            meaningMl = "സുപ്രഭാതം (മര്യാദയോടെ)", category = "Greetings", jlptLevel = "N5",
            exampleJa = "先生、おはようございます。", exampleReading = "せんせい、おはようございます。",
            exampleEn = "Good morning, teacher.", exampleMl = "അധ്യാപകനേ, സുപ്രഭാതം."
        ),
        VocabularyEntity(
            id = "v02", wordJa = "こんにちは", readingHira = "こんにちは",
            romaji = "Konnichiwa", meaningEn = "Hello / Good afternoon",
            meaningMl = "നമസ്കാരം / ശുഭ ഉച്ചനേരം", category = "Greetings", jlptLevel = "N5",
            exampleJa = "田中さん、こんにちは。", exampleReading = "たなかさん、こんにちは。",
            exampleEn = "Hello, Mr./Ms. Tanaka.", exampleMl = "തനക്ക സാൻ, നമസ്കാരം."
        ),
        VocabularyEntity(
            id = "v03", wordJa = "ありがとうございます", readingHira = "ありがとうございます",
            romaji = "Arigatou gozaimasu", meaningEn = "Thank you very much",
            meaningMl = "വളരെ നന്ദി", category = "Greetings", jlptLevel = "N5",
            exampleJa = "手伝ってくれてありがとうございます。", exampleReading = "てつだってくれてありがとうございます。",
            exampleEn = "Thank you very much for helping me.", exampleMl = "സഹായിച്ചതിന് വളരെ നന്ദി."
        ),
        VocabularyEntity(
            id = "v04", wordJa = "すみません", readingHira = "すみません",
            romaji = "Sumimasen", meaningEn = "Excuse me / I am sorry",
            meaningMl = "ക്ഷമിക്കണം / ശ്രദ്ധിക്കൂ", category = "Greetings", jlptLevel = "N5",
            exampleJa = "すみません、駅はどこですか。", exampleReading = "すみません、えきはどこですか。",
            exampleEn = "Excuse me, where is the station?", exampleMl = "ക്ഷമിക്കണം, സ്റ്റേഷൻ എവിടെയാണ്?"
        ),
        VocabularyEntity(
            id = "v05", wordJa = "よろしくお願いします", readingHira = "よろしくおねがいします",
            romaji = "Yoroshiku onegaishimasu", meaningEn = "Please treat me well / Nice to meet you",
            meaningMl = "എല്ലാവരുമായും നല്ല സഹകരണം പ്രതീക്ഷിക്കുന്നു", category = "Greetings", jlptLevel = "N5",
            exampleJa = "今日から働きます。よろしくお願いします。", exampleReading = "きょうからはたらきます。よろしくおねがいします。",
            exampleEn = "I start working today. Pleased to work with you.", exampleMl = "ഇന്ന് മുതൽ ഞാൻ ജോലി തുടങ്ങുന്നു. സഹകരണം പ്രതീക്ഷിക്കുന്നു.",
            isWorkplace = true
        ),

        // Everyday Life (5)
        VocabularyEntity(
            id = "v06", wordJa = "水", readingHira = "みず",
            romaji = "Mizu", meaningEn = "Water",
            meaningMl = "വെള്ളം", category = "Everyday Life", jlptLevel = "N5",
            exampleJa = "水をください。", exampleReading = "みずをください。",
            exampleEn = "Please give me water.", exampleMl = "ദയവായി വെള്ളം തരൂ."
        ),
        VocabularyEntity(
            id = "v07", wordJa = "家", readingHira = "いえ",
            romaji = "Ie", meaningEn = "House / Home",
            meaningMl = "വീട്", category = "Everyday Life", jlptLevel = "N5",
            exampleJa = "毎日六時に家へ帰ります。", exampleReading = "まいにちろくじにいえへかえります。",
            exampleEn = "I return home at 6 o'clock every day.", exampleMl = "ഞാൻ എല്ലാ ദിവസവും ആറ് മണിക്ക് വീട്ടിൽ മടങ്ങുന്നു."
        ),
        VocabularyEntity(
            id = "v08", wordJa = "勉強", readingHira = "べんきょう",
            romaji = "Benkyou", meaningEn = "Study",
            meaningMl = "പഠനം", category = "Everyday Life", jlptLevel = "N5",
            exampleJa = "毎日日本語を勉強します。", exampleReading = "まいにちにほんごをべんきょうします。",
            exampleEn = "I study Japanese every day.", exampleMl = "ഞാൻ എല്ലാ ദിവസവും ജാപ്പനീസ് പഠിക്കുന്നു."
        ),
        VocabularyEntity(
            id = "v09", wordJa = "病院", readingHira = "びょういん",
            romaji = "Byouin", meaningEn = "Hospital",
            meaningMl = "ആശുപത്രി", category = "Everyday Life", jlptLevel = "N5",
            exampleJa = "頭が痛いので、病院へ行きます。", exampleReading = "あたまがいたいので、びょういんへいきます。",
            exampleEn = "Because my head hurts, I am going to the hospital.", exampleMl = "തലവേദന ഉള്ളതിനാൽ ഞാൻ ആശുപത്രിയിലേക്ക് പോകുന്നു."
        ),
        VocabularyEntity(
            id = "v10", wordJa = "天気", readingHira = "てんき",
            romaji = "Tenki", meaningEn = "Weather",
            meaningMl = "കാലാവസ്ഥ", category = "Everyday Life", jlptLevel = "N5",
            exampleJa = "今日はいい天気ですね。", exampleReading = "きょうはいいてんきですね。",
            exampleEn = "Today is nice weather, isn't it?", exampleMl = "ഇന്ന് നല്ല കാലാവസ്ഥയാണല്ലേ?"
        ),

        // Numbers (5)
        VocabularyEntity(
            id = "v11", wordJa = "一", readingHira = "いち",
            romaji = "Ichi", meaningEn = "One (1)",
            meaningMl = "ഒന്ന് (1)", category = "Numbers", jlptLevel = "N5",
            exampleJa = "番号は一番です。", exampleReading = "ばんごうはいちばんです。",
            exampleEn = "The number is number one.", exampleMl = "നമ്പർ ഒന്നാണ്."
        ),
        VocabularyEntity(
            id = "v12", wordJa = "五", readingHira = "ご",
            romaji = "Go", meaningEn = "Five (5)",
            meaningMl = "അഞ്ച് (5)", category = "Numbers", jlptLevel = "N5",
            exampleJa = "五分待ってください。", exampleReading = "ごふんまってください。",
            exampleEn = "Please wait five minutes.", exampleMl = "ദയവായി അഞ്ച് മിനിറ്റ് കാത്തിരിക്കൂ."
        ),
        VocabularyEntity(
            id = "v13", wordJa = "十", readingHira = "じゅう",
            romaji = "Juu", meaningEn = "Ten (10)",
            meaningMl = "പത്ത് (10)", category = "Numbers", jlptLevel = "N5",
            exampleJa = "箱が十個あります。", exampleReading = "はこがじゅっこあります。",
            exampleEn = "There are ten boxes.", exampleMl = "പത്ത് പെട്ടികൾ ഉണ്ട്."
        ),
        VocabularyEntity(
            id = "v14", wordJa = "百", readingHira = "ひゃく",
            romaji = "Hyaku", meaningEn = "One hundred (100)",
            meaningMl = "നൂറ് (100)", category = "Numbers", jlptLevel = "N5",
            exampleJa = "このパンは百円です。", exampleReading = "このぱんはひゃくえんです。",
            exampleEn = "This bread costs 100 yen.", exampleMl = "ഈ റൊട്ടിക്ക് നൂറ് യെൻ ആണ്."
        ),
        VocabularyEntity(
            id = "v15", wordJa = "千", readingHira = "せん",
            romaji = "Sen", meaningEn = "One thousand (1,000)",
            meaningMl = "ആയിരം (1,000)", category = "Numbers", jlptLevel = "N5",
            exampleJa = "千円あります。", exampleReading = "せんえんあります。",
            exampleEn = "I have 1,000 yen.", exampleMl = "എന്റെ കയ്യിൽ ആയിരം യെൻ ഉണ്ട്."
        ),

        // Time & Dates (5)
        VocabularyEntity(
            id = "v16", wordJa = "今日", readingHira = "きょう",
            romaji = "Kyou", meaningEn = "Today",
            meaningMl = "ഇന്ന്", category = "Time & Dates", jlptLevel = "N5",
            exampleJa = "今日は月曜日です。", exampleReading = "きょうはげつようびです。",
            exampleEn = "Today is Monday.", exampleMl = "ഇന്ന് തിങ്കളാഴ്ചയാണ്."
        ),
        VocabularyEntity(
            id = "v17", wordJa = "明日", readingHira = "あした",
            romaji = "Ashita", meaningEn = "Tomorrow",
            meaningMl = "നാളെ", category = "Time & Dates", jlptLevel = "N5",
            exampleJa = "明日は休みです。", exampleReading = "あしたはやすみです。",
            exampleEn = "Tomorrow is a day off.", exampleMl = "നാളെ അവധി ദിവസമാണ്."
        ),
        VocabularyEntity(
            id = "v18", wordJa = "時間", readingHira = "じかん",
            romaji = "Jikan", meaningEn = "Time / Hour",
            meaningMl = "സമയം / മണിക്കൂർ", category = "Time & Dates", jlptLevel = "N5",
            exampleJa = "作業の時間を守ります。", exampleReading = "さぎょうのじかんをまもります。",
            exampleEn = "I follow the work schedule strictly.", exampleMl = "ഞാൻ ജോലിയുടെ സമയം കൃത്യമായി പാലിക്കുന്നു."
        ),
        VocabularyEntity(
            id = "v19", wordJa = "毎日", readingHira = "まいにち",
            romaji = "Mainichi", meaningEn = "Every day",
            meaningMl = "എല്ലാ ദിവസവും", category = "Time & Dates", jlptLevel = "N5",
            exampleJa = "毎日八時に出勤します。", exampleReading = "まいにちはちじにしゅっきんします。",
            exampleEn = "I arrive at work at 8 o'clock every day.", exampleMl = "ഞാൻ എല്ലാ ദിവസവും എട്ട് മണിക്ക് ജോലിക്ക് എത്തുന്നു."
        ),
        VocabularyEntity(
            id = "v20", wordJa = "来週", readingHira = "らいしゅう",
            romaji = "Raishuu", meaningEn = "Next week",
            meaningMl = "അടുത്ത ആഴ്ച", category = "Time & Dates", jlptLevel = "N5",
            exampleJa = "来週テストがあります。", exampleReading = "らいしゅうてすとがあります。",
            exampleEn = "There is a test next week.", exampleMl = "അടുത്ത ആഴ്ച പരീക്ഷയുണ്ട്."
        ),

        // Food (5)
        VocabularyEntity(
            id = "v21", wordJa = "ご飯", readingHira = "ごはん",
            romaji = "Gohan", meaningEn = "Cooked rice / Meal",
            meaningMl = "ചോറ് / ഭക്ഷണം", category = "Food", jlptLevel = "N5",
            exampleJa = "昼ご飯を食べましたか。", exampleReading = "ひるごはんをたべましたか。",
            exampleEn = "Did you eat lunch?", exampleMl = "ഉച്ചഭക്ഷണം കഴിച്ചോ?"
        ),
        VocabularyEntity(
            id = "v22", wordJa = "お茶", readingHira = "おちゃ",
            romaji = "Ocha", meaningEn = "Green tea",
            meaningMl = "ചായ (ഗ്രീൻ ടീ)", category = "Food", jlptLevel = "N5",
            exampleJa = "温かいお茶を飲みます。", exampleReading = "あたたかいおちゃをのみます。",
            exampleEn = "I drink warm green tea.", exampleMl = "ഞാൻ ചൂടുള്ള ചായ കുടിക്കുന്നു."
        ),
        VocabularyEntity(
            id = "v23", wordJa = "野菜", readingHira = "やさい",
            romaji = "Yasai", meaningEn = "Vegetables",
            meaningMl = "പച്ചക്കറികൾ", category = "Food", jlptLevel = "N5",
            exampleJa = "スーパーで野菜を買います。", exampleReading = "すーぱーでやさいをかいます。",
            exampleEn = "I buy vegetables at the supermarket.", exampleMl = "ഞാൻ സൂപ്പർമാർക്കറ്റിൽ നിന്ന് പച്ചക്കറികൾ വാങ്ങുന്നു."
        ),
        VocabularyEntity(
            id = "v24", wordJa = "魚", readingHira = "さかな",
            romaji = "Sakana", meaningEn = "Fish",
            meaningMl = "മത്സ്യം", category = "Food", jlptLevel = "N5",
            exampleJa = "日本の魚はおいしいです。", exampleReading = "にほんのさかなはおいしいです。",
            exampleEn = "Japanese fish is delicious.", exampleMl = "ജപ്പാനിലെ മത്സ്യം വളരെ രുചികരമാണ്."
        ),
        VocabularyEntity(
            id = "v25", wordJa = "弁当", readingHira = "べんとう",
            romaji = "Bentou", meaningEn = "Boxed lunch",
            meaningMl = "ഉച്ചഭക്ഷണപ്പെട്ടി (ബെന്റോ)", category = "Food", jlptLevel = "N5",
            exampleJa = "食堂で弁当を食べます。", exampleReading = "しょくどうでべんとうをたべます。",
            exampleEn = "I eat my boxed lunch in the cafeteria.", exampleMl = "ഞാൻ കാന്റീനിൽ ഇരുന്ന് ഉച്ചഭക്ഷണം കഴിക്കുന്നു."
        ),

        // Shopping (5)
        VocabularyEntity(
            id = "v26", wordJa = "いくら", readingHira = "いくら",
            romaji = "Ikura", meaningEn = "How much (price)?",
            meaningMl = "എത്ര രൂപയാണ് (വില)?", category = "Shopping", jlptLevel = "N5",
            exampleJa = "これはいくらですか。", exampleReading = "これはいくらですか。",
            exampleEn = "How much is this?", exampleMl = "ഇതിന് എത്രയാണ് വില?"
        ),
        VocabularyEntity(
            id = "v27", wordJa = "安い", readingHira = "やすい",
            romaji = "Yasui", meaningEn = "Inexpensive / Cheap",
            meaningMl = "വിലകുറഞ്ഞത്", category = "Shopping", jlptLevel = "N5",
            exampleJa = "この店は安くて便利です。", exampleReading = "このみせはやすくてべんりです。",
            exampleEn = "This shop is inexpensive and convenient.", exampleMl = "ഈ കട വിലകുറഞ്ഞതും സൗകര്യപ്രദവുമാണ്."
        ),
        VocabularyEntity(
            id = "v28", wordJa = "レシート", readingHira = "れしーと",
            romaji = "Reshiito", meaningEn = "Receipt",
            meaningMl = "രസീത്", category = "Shopping", jlptLevel = "N5",
            exampleJa = "レシートをください。", exampleReading = "れしーとをください。",
            exampleEn = "Please give me a receipt.", exampleMl = "ദയവായി രസീത് തരൂ."
        ),
        VocabularyEntity(
            id = "v29", wordJa = "袋", readingHira = "ふくろ",
            romaji = "Fukuro", meaningEn = "Bag",
            meaningMl = "സഞ്ചി / ബാഗ്", category = "Shopping", jlptLevel = "N5",
            exampleJa = "袋はいりません。", exampleReading = "ふくろはいりません。",
            exampleEn = "I do not need a bag.", exampleMl = "എനിക്ക് ബാഗ് ആവശ്യമില്ല."
        ),
        VocabularyEntity(
            id = "v30", wordJa = "カード", readingHira = "かーど",
            romaji = "Kaado", meaningEn = "Card (payment/ID)",
            meaningMl = "കാർഡ്", category = "Shopping", jlptLevel = "N5",
            exampleJa = "カードで払えますか。", exampleReading = "かーどではらえますか。",
            exampleEn = "Can I pay by card?", exampleMl = "കാർഡ് വഴി പണമടയ്ക്കാമോ?"
        ),

        // Transportation (5)
        VocabularyEntity(
            id = "v31", wordJa = "電車", readingHira = "でんしゃ",
            romaji = "Densha", meaningEn = "Train",
            meaningMl = "ട്രെയിൻ", category = "Transportation", jlptLevel = "N5",
            exampleJa = "電車で会社へ行きます。", exampleReading = "でんしゃでかいしゃへいきます。",
            exampleEn = "I go to the company by train.", exampleMl = "ഞാൻ ട്രെയിനിൽ കമ്പനിയിലേക്ക് പോകുന്നു."
        ),
        VocabularyEntity(
            id = "v32", wordJa = "駅", readingHira = "えき",
            romaji = "Eki", meaningEn = "Train station",
            meaningMl = "റെയിൽവേ സ്റ്റേഷൻ", category = "Transportation", jlptLevel = "N5",
            exampleJa = "次の駅で降ります。", exampleReading = "つぎのえきでおります。",
            exampleEn = "I get off at the next station.", exampleMl = "ഞാൻ അടുത്ത സ്റ്റേഷനിൽ ഇറങ്ങുന്നു."
        ),
        VocabularyEntity(
            id = "v33", wordJa = "切符", readingHira = "きっぷ",
            romaji = "Kippu", meaningEn = "Ticket",
            meaningMl = "ടിക്കറ്റ്", category = "Transportation", jlptLevel = "N5",
            exampleJa = "駅で切符を買います。", exampleReading = "えきできっぷをかいます。",
            exampleEn = "I buy a ticket at the station.", exampleMl = "ഞാൻ സ്റ്റേഷനിൽ നിന്ന് ടിക്കറ്റ് വാങ്ങുന്നു."
        ),
        VocabularyEntity(
            id = "v34", wordJa = "自転車", readingHira = "じてんしゃ",
            romaji = "Jitensha", meaningEn = "Bicycle",
            meaningMl = "സൈക്കിൾ", category = "Transportation", jlptLevel = "N5",
            exampleJa = "自転車で工場へ通います。", exampleReading = "じてんしゃでこうじょうへかよいます。",
            exampleEn = "I commute to the factory by bicycle.", exampleMl = "ഞാൻ സൈക്കിളിൽ ഫാക്ടറിയിലേക്ക് യാത്ര ചെയ്യുന്നു."
        ),
        VocabularyEntity(
            id = "v35", wordJa = "乗り換え", readingHira = "のりかえ",
            romaji = "Norikae", meaningEn = "Transfer (trains/buses)",
            meaningMl = "ട്രെയിൻ/ബസ് മാറി കയറൽ", category = "Transportation", jlptLevel = "N4",
            exampleJa = "東京駅で乗り換えます。", exampleReading = "とうきょうえきでのりかえます。",
            exampleEn = "I transfer at Tokyo Station.", exampleMl = "ഞാൻ ടോക്കിയോ സ്റ്റേഷനിൽ ട്രെയിൻ മാറി കയറുന്നു."
        ),

        // Family (5)
        VocabularyEntity(
            id = "v36", wordJa = "家族", readingHira = "かぞく",
            romaji = "Kazoku", meaningEn = "Family",
            meaningMl = "കുടുംബം", category = "Family", jlptLevel = "N5",
            exampleJa = "家族はインドに住んでいます。", exampleReading = "かぞくはいんどにすんでいます。",
            exampleEn = "My family lives in India.", exampleMl = "എന്റെ കുടുംബം ഇന്ത്യയിലാണ് താമസിക്കുന്നത്."
        ),
        VocabularyEntity(
            id = "v37", wordJa = "父", readingHira = "ちち",
            romaji = "Chichi", meaningEn = "My father",
            meaningMl = "എന്റെ അച്ഛൻ", category = "Family", jlptLevel = "N5",
            exampleJa = "父は元気です。", exampleReading = "ちちはげんきです。",
            exampleEn = "My father is doing well.", exampleMl = "എന്റെ അച്ഛന് സുഖമാണ്."
        ),
        VocabularyEntity(
            id = "v38", wordJa = "母", readingHira = "はは",
            romaji = "Haha", meaningEn = "My mother",
            meaningMl = "എന്റെ അമ്മ", category = "Family", jlptLevel = "N5",
            exampleJa = "毎週末、母に電話します。", exampleReading = "まいしゅうまつ、ははにでんわします。",
            exampleEn = "Every weekend, I call my mother.", exampleMl = "എല്ലാ വാരാന്ത്യത്തിലും ഞാൻ അമ്മയെ ഫോൺ ചെയ്യുന്നു."
        ),
        VocabularyEntity(
            id = "v39", wordJa = "兄", readingHira = "あに",
            romaji = "Ani", meaningEn = "My older brother",
            meaningMl = "എന്റെ ജ്യേഷ്ഠൻ", category = "Family", jlptLevel = "N5",
            exampleJa = "兄は大阪で働いています。", exampleReading = "あにはおおさかではたらいています。",
            exampleEn = "My older brother works in Osaka.", exampleMl = "എന്റെ ജ്യേഷ്ഠൻ ഒസാക്കയിൽ ജോലി ചെയ്യുന്നു."
        ),
        VocabularyEntity(
            id = "v40", wordJa = "友達", readingHira = "ともだち",
            romaji = "Tomodachi", meaningEn = "Friend",
            meaningMl = "സുഹൃത്ത്", category = "Family", jlptLevel = "N5",
            exampleJa = "友達と日本語を練習します。", exampleReading = "ともだちとにほんごをれんしゅうします。",
            exampleEn = "I practice Japanese with friends.", exampleMl = "ഞാൻ സുഹൃത്തുക്കളോടൊപ്പം ജാപ്പനീസ് പരിശീലിക്കുന്നു."
        ),

        // Work (5)
        VocabularyEntity(
            id = "v41", wordJa = "仕事", readingHira = "しごと",
            romaji = "Shigoto", meaningEn = "Work / Job",
            meaningMl = "ജോലി", category = "Work", jlptLevel = "N5",
            exampleJa = "仕事は午前八時に始まります。", exampleReading = "しごとはごぜんはちじにはじまります。",
            exampleEn = "Work begins at 8:00 AM.", exampleMl = "ജോലി രാവിലെ എട്ട് മണിക്ക് ആരംഭിക്കുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v42", wordJa = "お疲れ様でした", readingHira = "おつかれさまでした",
            romaji = "Otsukaresama deshita", meaningEn = "Thank you for your hard work today",
            meaningMl = "ഇന്നത്തെ കഠിനാധ്വാനത്തിന് നന്ദി (ജോലി കഴിയുമ്പോൾ പറയുന്നത്)", category = "Work", jlptLevel = "N4",
            exampleJa = "本日もお疲れ様でした。", exampleReading = "ほんじつもおつかれさまでした。",
            exampleEn = "Thank you for your hard work today as well.", exampleMl = "ഇന്നും നല്ല രീതിയിൽ ജോലി ചെയ്തതിന് നന്ദി.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v43", wordJa = "シフト", readingHira = "しふと",
            romaji = "Shifuto", meaningEn = "Work shift",
            meaningMl = "ജോലി ഷിഫ്റ്റ്", category = "Work", jlptLevel = "N4",
            exampleJa = "来週のシフトを確認しました。", exampleReading = "らいしゅうのしふとをかくにんしました。",
            exampleEn = "I checked next week's work shift.", exampleMl = "അടുത്ത ആഴ്ചത്തെ ഷിഫ്റ്റ് ഞാൻ പരിശോധിച്ചു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v44", wordJa = "休憩", readingHira = "きゅうけい",
            romaji = "Kyuukei", meaningEn = "Break / Rest period",
            meaningMl = "ഇടവേള / വിശ്രമം", category = "Work", jlptLevel = "N4",
            exampleJa = "十二時から休憩です。", exampleReading = "じゅうにじからきゅうけいです。",
            exampleEn = "The break starts at 12 o'clock.", exampleMl = "പന്ത്രണ്ട് മണി മുതൽ ഇടവേളയാണ്.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v45", wordJa = "上司", readingHira = "じょうし",
            romaji = "Joushi", meaningEn = "Supervisor / Boss",
            meaningMl = "മേലുദ്യോഗസ്ഥൻ / സൂപ്പർവൈസർ", category = "Work", jlptLevel = "N4",
            exampleJa = "問題があったら、すぐ上司に報告します。", exampleReading = "もんだいがあったら、すぐじょうしにほうこくします。",
            exampleEn = "If there is a problem, I immediately report it to my supervisor.", exampleMl = "പ്രശ്നമുണ്ടെങ്കിൽ ഉടൻ മേലുദ്യോഗസ്ഥനെ അറിയിക്കും.",
            isWorkplace = true
        ),

        // Factory (5)
        VocabularyEntity(
            id = "v46", wordJa = "工場", readingHira = "こうじょう",
            romaji = "Koujou", meaningEn = "Factory / Plant",
            meaningMl = "ഫാക്ടറി / നിർമ്മാണശാല", category = "Factory", jlptLevel = "N4",
            exampleJa = "工場の中をきれいに保ちます。", exampleReading = "こうじょうのなかをきれいにたもちます。",
            exampleEn = "We keep the inside of the factory clean.", exampleMl = "നാം ഫാക്ടറിയുടെ ഉൾവശം വൃത്തിയായി സൂക്ഷിക്കുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v47", wordJa = "機械", readingHira = "きかい",
            romaji = "Kikai", meaningEn = "Machine / Machinery",
            meaningMl = "യന്ത്രം", category = "Factory", jlptLevel = "N4",
            exampleJa = "機械の電源を切ってください。", exampleReading = "きかいのでんげんをきってください。",
            exampleEn = "Please turn off the machine power.", exampleMl = "ദയവായി യന്ത്രത്തിന്റെ പവർ ഓഫ് ചെയ്യൂ.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v48", wordJa = "倉庫", readingHira = "そうこ",
            romaji = "Souko", meaningEn = "Warehouse",
            meaningMl = "വെയർഹൗസ് / സംഭരണശാല", category = "Factory", jlptLevel = "N3",
            exampleJa = "荷物を倉庫へ運びます。", exampleReading = "にもつをそうこへはこびます。",
            exampleEn = "I carry the packages to the warehouse.", exampleMl = "ഞാൻ സാധനങ്ങൾ വെയർഹൗസിലേക്ക് കൊണ്ടുപോകുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v49", wordJa = "点検", readingHira = "てんけん",
            romaji = "Tenken", meaningEn = "Inspection / Equipment check",
            meaningMl = "പരിശോധന (യന്ത്ര പരിശോധന)", category = "Factory", jlptLevel = "N3",
            exampleJa = "作業の前に機械を点検します。", exampleReading = "さぎょうのまえにきかいをてんけんします。",
            exampleEn = "I inspect the machine before starting work.", exampleMl = "ജോലി തുടങ്ങുന്നതിന് മുൻപ് യന്ത്രം പരിശോധിക്കുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v50", wordJa = "作業服", readingHira = "さぎょうふく",
            romaji = "Sagyoufuku", meaningEn = "Work uniform",
            meaningMl = "ജോലി യൂണിഫോം", category = "Factory", jlptLevel = "N4",
            exampleJa = "正しい作業服を着てください。", exampleReading = "ただしいさぎょうふくをきてください。",
            exampleEn = "Please wear the proper work uniform.", exampleMl = "ദയവായി ശരിയായ ജോലി യൂണിഫോം ധരിക്കൂ.",
            isWorkplace = true
        ),

        // Safety (5)
        VocabularyEntity(
            id = "v51", wordJa = "安全第一", readingHira = "あんぜんだいいち",
            romaji = "Anzen daiichi", meaningEn = "Safety first",
            meaningMl = "സുരക്ഷയ്ക്ക് പ്രഥമ പരിഗണന", category = "Safety", jlptLevel = "N4",
            exampleJa = "安全第一で作業しましょう。", exampleReading = "あんぜんだいいちでさぎょうしましょう。",
            exampleEn = "Let's work with safety first.", exampleMl = "സുരക്ഷയ്ക്ക് പ്രഥമ പരിഗണന നൽകി ജോലി ചെയ്യാം.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v52", wordJa = "危険", readingHira = "きけん",
            romaji = "Kiken", meaningEn = "Danger / Hazard",
            meaningMl = "അപകടം", category = "Safety", jlptLevel = "N4",
            exampleJa = "ここは危険ですから入らないでください。", exampleReading = "ここはきけんですからはいらないでください。",
            exampleEn = "It is dangerous here, so please do not enter.", exampleMl = "ഇവിടെ അപകടകരമാണ്, ദയവായി അകത്ത് കടക്കരുത്.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v53", wordJa = "ヘルメット", readingHira = "へるめっと",
            romaji = "Herumetto", meaningEn = "Safety helmet",
            meaningMl = "സുരക്ഷാ ഹെൽമെറ്റ്", category = "Safety", jlptLevel = "N5",
            exampleJa = "必ずヘルメットをかぶってください。", exampleReading = "かならずへるめっとをかぶってください。",
            exampleEn = "Please make sure to wear a safety helmet.", exampleMl = "ദയവായി നിർബന്ധമായും ഹെൽമെറ്റ് ധരിക്കൂ.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v54", wordJa = "非常停止", readingHira = "ひじょうていし",
            romaji = "Hijou teishi", meaningEn = "Emergency stop",
            meaningMl = "അടിയന്തര സ്റ്റോപ്പ്", category = "Safety", jlptLevel = "N3",
            exampleJa = "異常があれば非常停止ボタンを押してください。", exampleReading = "いじょうがあればひじょうていしぼたんをおしてください。",
            exampleEn = "If there is an abnormality, press the emergency stop button.", exampleMl = "അസ്വാഭാവികത കണ്ടാൽ ഉടൻ എമർജൻസി സ്റ്റോപ്പ് ബട്ടൺ അമർത്തുക.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v55", wordJa = "保護メガネ", readingHira = "ほごめがね",
            romaji = "Hogo megane", meaningEn = "Safety goggles",
            meaningMl = "സുരക്ഷാ കണ്ണട", category = "Safety", jlptLevel = "N3",
            exampleJa = "保護メガネをつけてください。", exampleReading = "ほごめがねをつけてください。",
            exampleEn = "Please put on safety goggles.", exampleMl = "ദയവായി സുരക്ഷാ കണ്ണട ധരിക്കൂ.",
            isWorkplace = true
        ),

        // Manufacturing (5)
        VocabularyEntity(
            id = "v56", wordJa = "部品", readingHira = "ぶひん",
            romaji = "Buhin", meaningEn = "Parts / Components",
            meaningMl = "ഘടകഭാഗങ്ങൾ (പാർട്സ്)", category = "Manufacturing", jlptLevel = "N3",
            exampleJa = "部品の数を数えます。", exampleReading = "ぶひんのかずをかぞえます。",
            exampleEn = "I count the number of parts.", exampleMl = "ഞാൻ ഘടകഭാഗങ്ങളുടെ എണ്ണം എണ്ണുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v57", wordJa = "品質", readingHira = "ひんしつ",
            romaji = "Hinshitsu", meaningEn = "Quality",
            meaningMl = "ഗുണനിലവാരം", category = "Manufacturing", jlptLevel = "N3",
            exampleJa = "品質をチェックします。", exampleReading = "ひんしつをちぇっくします。",
            exampleEn = "I check the product quality.", exampleMl = "ഞാൻ ഉൽപ്പന്നത്തിന്റെ ഗുണനിലവാരം പരിശോധിക്കുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v58", wordJa = "不良品", readingHira = "ふりょうひん",
            romaji = "Furyouhin", meaningEn = "Defective product",
            meaningMl = "കേടുപാടുള്ള ഉൽപ്പന്നം", category = "Manufacturing", jlptLevel = "N3",
            exampleJa = "不良品を見つけました。", exampleReading = "ふりょうひんをみつけました。",
            exampleEn = "I found a defective product.", exampleMl = "ഞാൻ കേടുപാടുള്ള ഒരു ഉൽപ്പന്നം കണ്ടെത്തി.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v59", wordJa = "組み立て", readingHira = "くみたて",
            romaji = "Kumitate", meaningEn = "Assembly",
            meaningMl = "അസംബ്ലി (കൂട്ടിച്ചേർക്കൽ)", category = "Manufacturing", jlptLevel = "N3",
            exampleJa = "組み立てラインで働いています。", exampleReading = "くみたてらいんではたらいています。",
            exampleEn = "I work on the assembly line.", exampleMl = "ഞാൻ അസംബ്ലി ലൈനിൽ ജോലി ചെയ്യുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v60", wordJa = "整理整頓", readingHira = "せいりせいとん",
            romaji = "Seiri seiton", meaningEn = "Sorting and organizing (5S)",
            meaningMl = "ക്രമീകരണവും വൃത്തിയും (5S തത്വം)", category = "Manufacturing", jlptLevel = "N3",
            exampleJa = "工具を整理整頓します。", exampleReading = "こうぐをせいりせいとんします。",
            exampleEn = "I sort and organize the tools.", exampleMl = "ഞാൻ ഉപകരണങ്ങൾ ക്രമീകരിച്ചു സൂക്ഷിക്കുന്നു.",
            isWorkplace = true
        ),

        // Communication (5)
        VocabularyEntity(
            id = "v61", wordJa = "報告", readingHira = "ほうこく",
            romaji = "Houkoku", meaningEn = "Report (Ho-Ren-So)",
            meaningMl = "റിപ്പോർട്ട് ചെയ്യൽ (ഹോ-റെൻ-സോ)", category = "Communication", jlptLevel = "N4",
            exampleJa = "作業が終わったら報告します。", exampleReading = "さぎょうがおわったらほうこくします。",
            exampleEn = "I will report once the task is finished.", exampleMl = "ജോലി പൂർത്തിയായാൽ ഞാൻ റിപ്പോർട്ട് ചെയ്യാം.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v62", wordJa = "連絡", readingHira = "れんらく",
            romaji = "Renraku", meaningEn = "Contact / Inform",
            meaningMl = "ബന്ധപ്പെടൽ / വിവരം അറിയിക്കൽ", category = "Communication", jlptLevel = "N4",
            exampleJa = "遅れるときは必ず連絡してください。", exampleReading = "おくれるときはかならずれんらくしてください。",
            exampleEn = "Please be sure to contact us if you will be late.", exampleMl = "വൈകുകയാണെങ്കിൽ നിർബന്ധമായും വിവരം അറിയിക്കണം.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v63", wordJa = "相談", readingHira = "そうだん",
            romaji = "Soudan", meaningEn = "Consultation / Discussion",
            meaningMl = "ആലോചന / അഭിപ്രായം തേടൽ", category = "Communication", jlptLevel = "N4",
            exampleJa = "わからないことはすぐ相談します。", exampleReading = "わからないことはすぐそうだんします。",
            exampleEn = "I immediately consult when something is unclear.", exampleMl = "മനസ്സിലാകാത്ത കാര്യങ്ങൾ ഞാൻ ഉടൻ ചോദിച്ച് വ്യക്തത വരുത്തുന്നു.",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v64", wordJa = "確認", readingHira = "かくにん",
            romaji = "Kakunin", meaningEn = "Confirmation / Verification",
            meaningMl = "സ്ഥിരീകരണം / ഉറപ്പുവരുത്തൽ", category = "Communication", jlptLevel = "N4",
            exampleJa = "もう一度確認してもいいですか。", exampleReading = "もういちどかくにんしてもいいですか。",
            exampleEn = "May I confirm this one more time?", exampleMl = "ഒരിക്കൽ കൂടി ഉറപ്പുവരുത്താമോ?",
            isWorkplace = true
        ),
        VocabularyEntity(
            id = "v65", wordJa = "承知しました", readingHira = "しょうちしました",
            romaji = "Shouchi shimashita", meaningEn = "Understood / Certainly (formal)",
            meaningMl = "മനസ്സിലായി / തീർച്ചയായും (ഔദ്യോഗികമായി)", category = "Communication", jlptLevel = "N3",
            exampleJa = "はい、承知しました。すぐ対応します。", exampleReading = "はい、しょうちしました。すぐたいおうします。",
            exampleEn = "Yes, understood. I will handle it right away.", exampleMl = "അതെ, മനസ്സിലായി. ഞാൻ ഉടൻ തന്നെ ചെയ്യാം.",
            isWorkplace = true
        )
    )
}
