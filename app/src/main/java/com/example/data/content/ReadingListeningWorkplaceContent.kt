package com.example.data.content

import com.example.data.local.AchievementEntity
import com.example.data.local.LessonEntity
import com.example.data.local.QuestionEntity

data class ReadingPassage(
    val id: String,
    val level: String,
    val titleJa: String,
    val titleEn: String,
    val titleMl: String,
    val bodyJa: String,
    val bodyReading: String,
    val translationEn: String,
    val translationMl: String,
    val keyVocab: List<Pair<String, String>>,
    val questionEn: String,
    val questionMl: String,
    val options: List<String>,
    val correctIndex: Int
)

data class ListeningExercise(
    val id: String,
    val level: String,
    val titleEn: String,
    val titleMl: String,
    val audioScriptJa: String,
    val romaji: String,
    val translationEn: String,
    val translationMl: String,
    val questionEn: String,
    val questionMl: String,
    val options: List<String>,
    val correctIndex: Int
)

data class DialogueLine(
    val speaker: String,
    val textJa: String,
    val readingHira: String,
    val romaji: String,
    val meaningEn: String,
    val meaningMl: String
)

data class ConversationScenario(
    val id: String,
    val isWorkplace: Boolean,
    val rolePairEn: String,
    val rolePairMl: String,
    val titleJa: String,
    val titleEn: String,
    val titleMl: String,
    val contextEn: String,
    val contextMl: String,
    val lines: List<DialogueLine>
)

data class WritingExercise(
    val id: String,
    val level: String,
    val promptEn: String,
    val promptMl: String,
    val expectedSentenceJa: String,
    val tiles: List<String>,
    val hintRomaji: String
)

data class WorkplaceRule(
    val id: String,
    val titleJa: String,
    val titleEn: String,
    val titleMl: String,
    val explanationEn: String,
    val explanationMl: String,
    val keyPhraseJa: String
)

object ReadingListeningWorkplaceContent {
    val readingPassages: List<ReadingPassage> = listOf(
        ReadingPassage(
            id = "r01", level = "N5",
            titleJa = "わたしの毎日", titleEn = "My Daily Routine", titleMl = "എന്റെ ദൈനംദിന ദിനചര്യ",
            bodyJa = "わたしは毎朝六時半に起きます。朝ご飯を食べてから、七時半に家を出ます。電車で会社へ行きます。仕事は九時から五時までです。夜、家で三十分日本語を勉強します。",
            bodyReading = "わたしはまいあさろくじはんにおきます。あさごはんをたべてから、しちじはんにいえをでます。でんしゃでかいしゃへいきます。しごとはくじからごじまでです。よる、いえでさんじゅっぷんにほんごをべんきょうします。",
            translationEn = "I wake up at 6:30 every morning. After eating breakfast, I leave home at 7:30. I go to the company by train. Work is from 9:00 to 5:00. At night, I study Japanese for 30 minutes at home.",
            translationMl = "ഞാൻ എല്ലാ ദിവസവും രാവിലെ 6:30-ന് എഴുന്നേൽക്കും. പ്രഭാതഭക്ഷണം കഴിച്ച ശേഷം 7:30-ന് വീട്ടിൽ നിന്നിറങ്ങും. ട്രെയിനിൽ കമ്പനിയിലേക്ക് പോകും. ജോലി 9 മുതൽ 5 വരെയാണ്. രാത്രി വീട്ടിൽ 30 മിനിറ്റ് ജാപ്പനീസ് പഠിക്കും.",
            keyVocab = listOf("毎朝 (まいあさ)" to "Every morning", "出ます (でます)" to "Leave", "三十分 (さんじゅっぷん)" to "30 minutes"),
            questionEn = "How does the speaker go to the company?",
            questionMl = "വ്യക്തി എങ്ങനെയാണ് കമ്പനിയിലേക്ക് പോകുന്നത്?",
            options = listOf("By bus (バス)", "By train (電車)", "By bicycle (自転車)", "On foot (歩いて)"),
            correctIndex = 1
        ),
        ReadingPassage(
            id = "r02", level = "N5",
            titleJa = "スーパーで買い物", titleEn = "Shopping at the Supermarket", titleMl = "സൂപ്പർമാർക്കറ്റിലെ ഷോപ്പിംഗ്",
            bodyJa = "日曜日、駅の近くのスーパーへ行きました。りんごを三つと野菜を買いました。全部で八百円でした。袋はいりませんでした。エコバッグを使いました。",
            bodyReading = "にちようび、えきのちかくのすーぱーへいきました。りんごをみっつとやさいをかいました。ぜんぶではっぴゃくえんでした。ふくろはいりませんでした。えこばっぐをつかいました。",
            translationEn = "On Sunday, I went to the supermarket near the station. I bought three apples and vegetables. The total was 800 yen. I did not need a bag. I used my reusable eco-bag.",
            translationMl = "ഞായറാഴ്ച ഞാൻ സ്റ്റേഷന് അടുത്തുള്ള സൂപ്പർമാർക്കറ്റിൽ പോയി. മൂന്ന് ആപ്പിളും പച്ചക്കറികളും വാങ്ങി. ആകെ 800 യെൻ ആയി. എനിക്ക് പ്ലാസ്റ്റിക് ബാഗ് വേണ്ടിയിരുന്നില്ല; എന്റെ ഇക്കോ ബാഗ് ഉപയോഗിച്ചു.",
            keyVocab = listOf("近く (ちかく)" to "Near", "全部で (ぜんぶで)" to "In total", "使いました" to "Used"),
            questionEn = "How much did the groceries cost in total?",
            questionMl = "സാധനങ്ങൾക്ക് ആകെ എത്ര യെൻ ആയി?",
            options = listOf("300 yen", "500 yen", "800 yen", "1,000 yen"),
            correctIndex = 2
        ),
        ReadingPassage(
            id = "r03", level = "A2 / N4",
            titleJa = "工場の休憩室のお知らせ", titleEn = "Factory Break Room Notice", titleMl = "ഫാക്ടറി വിശ്രമമുറിയിലെ അറിയിപ്പ്",
            bodyJa = "みなさんへ：来週の火曜日、午後二時から三時まで休憩室の掃除があります。その時間は二階の会議室を使ってください。ゴミは必ず分別して捨ててください。",
            bodyReading = "みなさんへ：らいしゅうのかようび、ごごにじからさんじまできゅうけいしつのそうじがあります。そのじかんはにかいのかいぎしつをつかってください。ごみはかならずぶんべつしてすててください。",
            translationEn = "To everyone: Next Tuesday from 2:00 PM to 3:00 PM, the break room will be cleaned. Please use the 2nd-floor meeting room during that time. Please be sure to separate trash before throwing it away.",
            translationMl = "എല്ലാവർക്കും: അടുത്ത ചൊവ്വാഴ്ച ഉച്ചയ്ക്ക് 2 മുതൽ 3 വരെ വിശ്രമമുറി വൃത്തിയാക്കുന്നതാണ്. ആ സമയത്ത് രണ്ടാം നിലയിലെ മീറ്റിംഗ് റൂം ഉപയോഗിക്കുക. മാലിന്യം നിർബന്ധമായും വേർതിരിച്ച് നിക്ഷേപിക്കുക.",
            keyVocab = listOf("掃除 (そうじ)" to "Cleaning", "会議室 (かいぎしつ)" to "Meeting room", "分別 (ぶんべつ)" to "Sorting trash"),
            questionEn = "Where should staff take a break next Tuesday at 2:30 PM?",
            questionMl = "അടുത്ത ചൊവ്വാഴ്ച ഉച്ചയ്ക്ക് 2:30-ന് ജീവനക്കാർ എവിടെയാണ് വിശ്രമിക്കേണ്ടത്?",
            options = listOf("In the break room", "In the 2nd-floor meeting room", "In the warehouse", "Outside the station"),
            correctIndex = 1
        ),
        ReadingPassage(
            id = "r04", level = "N4",
            titleJa = "病院の予約", titleEn = "Clinic Appointment", titleMl = "ആശുപത്രി അപ്പോയിന്റ്മെന്റ്",
            bodyJa = "昨日から少し熱があります。今朝、会社のリーダーに連絡して休みました。これから近くの病院へ行きます。保険証と在留カードを持って行きます。",
            bodyReading = "きのうからすこしねつがあります。けさ、かいしゃのりーだーにれんらくしてやすみました。これからちかくのびょういんへいきます。ほけんしょうとざいりゅうかーどをもっていきます。",
            translationEn = "I have had a slight fever since yesterday. This morning, I contacted my team leader at work and took leave. I am going to a nearby clinic now. I will bring my health insurance card and residence card.",
            translationMl = "ഇന്നലെ മുതൽ ചെറിയ പനിയുണ്ട്. ഇന്ന് രാവിലെ കമ്പനിയിലെ ലീഡറെ വിവരം അറിയിച്ച് അവധിയെടുത്തു. ഇപ്പോൾ അടുത്തുള്ള ആശുപത്രിയിലേക്ക് പോകുകയാണ്. ഹെൽത്ത് ഇൻഷുറൻസ് കാർഡും റെസിഡൻസ് കാർഡും കൂടെ കരുതുന്നു.",
            keyVocab = listOf("熱 (ねつ)" to "Fever", "保険証 (ほけんしょう)" to "Health insurance card", "在留カード" to "Residence card"),
            questionEn = "What did the writer do before going to the clinic?",
            questionMl = "ആശുപത്രിയിൽ പോകുന്നതിന് മുൻപ് എഴുത്തുകാരൻ എന്തു ചെയ്തു?",
            options = listOf("Went to the factory first", "Contacted the team leader", "Took a bullet train", "Bought a helmet"),
            correctIndex = 1
        ),
        ReadingPassage(
            id = "r05", level = "N3",
            titleJa = "五S（ごエス）活動", titleEn = "5S Workplace Activity", titleMl = "5S തൊഴിലിട പ്രവർത്തനം",
            bodyJa = "日本の職場では「整理・整頓・清掃・清潔・躾」の五Sを大切にします。道具を決められた場所に戻すことで、事故を防ぎ、仕事の効率が上がります。",
            bodyReading = "にほんのしょくばでは「せいり・せいとん・せいそう・せいけつ・しつけ」のごえすをたいせつにします。どうぐをきめられたばしょにもどすことで、じこをふせぎ、しごとのこうりつがあがります。",
            translationEn = "In Japanese workplaces, 5S (Sort, Set in order, Shine, Standardize, Sustain) is highly valued. Returning tools to their designated place prevents accidents and improves work efficiency.",
            translationMl = "ജാപ്പനീസ് തൊഴിലിടങ്ങളിൽ 5S (ക്രമീകരണം, അടുക്കും ചിട്ടയും, വൃത്തിയാക്കൽ, ശുചിത്വം, അച്ചടക്കം) വളരെ പ്രധാനമാണ്. ഉപകരണങ്ങൾ നിശ്ചിത സ്ഥലത്ത് തിരികെ വെക്കുന്നത് അപകടങ്ങൾ തടയുകയും ജോലിയുടെ കാര്യക്ഷമത വർദ്ധിപ്പിക്കുകയും ചെയ്യുന്നു.",
            keyVocab = listOf("道具 (どうぐ)" to "Tools", "事故を防ぐ" to "Prevent accidents", "効率 (こうりつ)" to "Efficiency"),
            questionEn = "What is a benefit of returning tools to their designated place?",
            questionMl = "ഉപകരണങ്ങൾ നിശ്ചിത സ്ഥലത്ത് തിരികെ വെക്കുന്നതിന്റെ പ്രയോജനം എന്താണ്?",
            options = listOf("Longer shift hours", "Prevents accidents & improves efficiency", "Skips morning inspection", "Avoids wearing uniforms"),
            correctIndex = 1
        ),
        ReadingPassage(
            id = "r06", level = "N5",
            titleJa = "週末の予定", titleEn = "Weekend Plans", titleMl = "വാരാന്ത്യ പദ്ധതികൾ",
            bodyJa = "土曜日はケララ出身の友達と会います。いっしょにカレーを作って食べます。日曜日は図書館でJFT-Basicのテストを勉強する予定です。",
            bodyReading = "どようびはけららしゅっしんのともだちとあいます。いっしょにかれーをつくってたべます。にちようびはとしょかんでJFT-Basicのてすとをべんきょうするよていです。",
            translationEn = "On Saturday I will meet a friend from Kerala. We will cook and eat curry together. On Sunday I plan to study for the JFT-Basic test at the library.",
            translationMl = "ശനിയാഴ്ച ഞാൻ കേരളത്തിൽ നിന്നുള്ള സുഹൃത്തിനെ കാണും. ഞങ്ങൾ ഒരുമിച്ച് കറി വെച്ച് കഴിക്കും. ഞായറാഴ്ച ലൈബ്രറിയിൽ വെച്ച് JFT-Basic പരീക്ഷയ്ക്കായി പഠിക്കാൻ പ്ലാൻ ചെയ്യുന്നു.",
            keyVocab = listOf("出身 (しゅっしん)" to "Hometown / Origin", "図書館 (としょかん)" to "Library", "予定 (よてい)" to "Plan"),
            questionEn = "Where does the speaker plan to study on Sunday?",
            questionMl = "ഞായറാഴ്ച എവിടെ വെച്ച് പഠിക്കാനാണ് പ്ലാൻ ചെയ്യുന്നത്?",
            options = listOf("At the factory", "At the library (図書館)", "At the station", "At the supermarket"),
            correctIndex = 1
        )
    )

    val listeningExercises: List<ListeningExercise> = listOf(
        ListeningExercise(
            id = "l01", level = "N5",
            titleEn = "Train Departure Time", titleMl = "ട്രെയിൻ പുറപ്പെടുന്ന സമയം",
            audioScriptJa = "すみません、大阪行きの電車は何時ですか。次は八時十五分です。二番線から出ます。",
            romaji = "Sumimasen, Oosaka-yuki no densha wa nanji desu ka. Tsugi wa hachiji juugofun desu. Nibansen kara demasu.",
            translationEn = "Excuse me, what time is the train bound for Osaka? The next one is at 8:15. It departs from platform 2.",
            translationMl = "ക്ഷമിക്കണം, ഒസാക്കയിലേക്കുള്ള ട്രെയിൻ എത്ര മണിക്കാണ്? അടുത്തത് 8:15-നാണ്. പ്ലാറ്റ്ഫോം 2-ൽ നിന്ന് പുറപ്പെടും.",
            questionEn = "Which platform does the 8:15 train depart from?",
            questionMl = "8:15-നുള്ള ട്രെയിൻ ഏത് പ്ലാറ്റ്ഫോമിൽ നിന്നാണ് പുറപ്പെടുന്നത്?",
            options = listOf("Platform 1", "Platform 2", "Platform 5", "Platform 8"),
            correctIndex = 1
        ),
        ListeningExercise(
            id = "l02", level = "N5",
            titleEn = "Convenience Store Checkout", titleMl = "കടയിലെ പണമടയ്ക്കൽ",
            audioScriptJa = "いらっしゃいませ。お弁当は温めますか。はい、お願いします。合計六百五十円になります。",
            romaji = "Irasshaimase. Obentou wa atatamemasu ka. Hai, onegaishimasu. Goukei roppyaku gojuu en ni narimasu.",
            translationEn = "Welcome. Would you like your bento box warmed up? Yes, please. The total is 650 yen.",
            translationMl = "സ്വാഗതം. ബെന്റോ ഭക്ഷണം ചൂടാക്കണോ? അതെ, ദയവായി ചൂടാക്കൂ. ആകെ 650 യെൻ ആണ്.",
            questionEn = "What did the customer agree to?",
            questionMl = "ഉപഭോക്താവ് എന്തിനാണ് സമ്മതിച്ചത്?",
            options = listOf("Buying a plastic bag", "Warming up the boxed lunch", "Paying with points", "Canceling the order"),
            correctIndex = 1
        ),
        ListeningExercise(
            id = "l03", level = "A2",
            titleEn = "Factory Morning Safety Check", titleMl = "ഫാക്ടറിയിലെ പ്രഭാത സുരക്ഷാ പരിശോധന",
            audioScriptJa = "おはようございます。今日の作業を始める前に、ヘルメットと安全靴を確認してください。機械の周りに物を置かないでください。",
            romaji = "Ohayou gozaimasu. Kyou no sagyou o hajimeru mae ni, herumetto to anzengutsu o kakunin shite kudasai. Kikai no mawari ni mono o okanaide kudasai.",
            translationEn = "Good morning. Before starting today's work, please check your helmet and safety shoes. Do not place objects around the machine.",
            translationMl = "സുപ്രഭാതം. ഇന്നത്തെ ജോലി തുടങ്ങുന്നതിന് മുൻപ് ഹെൽമെറ്റും സുരക്ഷാ ഷൂസും പരിശോധിക്കുക. യന്ത്രത്തിന് ചുറ്റും സാധനങ്ങൾ വെക്കരുത്.",
            questionEn = "What must workers check before starting work?",
            questionMl = "ജോലി തുടങ്ങുന്നതിന് മുൻപ് ജീവനക്കാർ എന്താണ് പരിശോധിക്കേണ്ടത്?",
            options = listOf("Lunch menu", "Helmet and safety shoes", "Train tickets", "Shift calendar"),
            correctIndex = 1
        ),
        ListeningExercise(
            id = "l04", level = "A2",
            titleEn = "Reporting a Machine Sound", titleMl = "യന്ത്രത്തിന്റെ ശബ്ദം റിപ്പോർട്ട് ചെയ്യൽ",
            audioScriptJa = "リーダー、すみません。三番の機械から変な音がします。わかりました。すぐ止めて確認しましょう。",
            romaji = "Riidaa, sumimasen. Sanban no kikai kara henna oto ga shimasu. Wakarimashita. Sugu tomete kakunin shimashou.",
            translationEn = "Leader, excuse me. Machine number 3 is making a strange sound. Understood. Let's stop it right away and inspect it.",
            translationMl = "ലീഡർ, ക്ഷമിക്കണം. മൂന്നാം നമ്പർ യന്ത്രത്തിൽ നിന്ന് അസ്വാഭാവിക ശബ്ദം കേൾക്കുന്നു. മനസ്സിലായി. ഉടൻ നിർത്തി പരിശോധിക്കാം.",
            questionEn = "Which machine is making an unusual sound?",
            questionMl = "ഏത് യന്ത്രത്തിൽ നിന്നാണ് അസ്വാഭാവിക ശബ്ദം വരുന്നത്?",
            options = listOf("Machine 1", "Machine 2", "Machine 3", "Machine 5"),
            correctIndex = 2
        ),
        ListeningExercise(
            id = "l05", level = "N4",
            titleEn = "Doctor's Medicine Instruction", titleMl = "ഡോക്ടറുടെ മരുന്ന് നിർദ്ദേശം",
            audioScriptJa = "この薬は毎日、朝ご飯と晩ご飯のあとで飲んでください。三日間続けてください。",
            romaji = "Kono kusuri wa mainichi, asagohan to bangohan no ato de nonde kudasai. Mikkakan tsuzukete kudasai.",
            translationEn = "Please take this medicine every day after breakfast and dinner. Continue for three days.",
            translationMl = "ഈ മരുന്ന് എല്ലാ ദിവസവും പ്രഭാതഭക്ഷണത്തിനും അത്താഴത്തിനും ശേഷം കഴിക്കുക. മൂന്ന് ദിവസം തുടരുക.",
            questionEn = "When should the patient take the medicine?",
            questionMl = "രോഗി എപ്പോഴാണ് മരുന്ന് കഴിക്കേണ്ടത്?",
            options = listOf("Before sleep only", "After breakfast and dinner", "Before lunch only", "Once a week"),
            correctIndex = 1
        ),
        ListeningExercise(
            id = "l06", level = "N4",
            titleEn = "Shift Handover Update", titleMl = "ഷിഫ്റ്റ് കൈമാറ്റ അറിയിപ്പ്",
            audioScriptJa = "お疲れ様でした。午後のラインは部品を五十個作りました。残りは二十個です。よろしくお願いします。",
            romaji = "Otsukaresama deshita. Gogo no rain wa buhin o gojukko tsukurimashita. Nokori wa nijukko desu. Yoroshiku onegaishimasu.",
            translationEn = "Good work today. The afternoon line produced 50 parts. There are 20 remaining. Thank you in advance.",
            translationMl = "ഇന്നത്തെ ജോലിക്ക് നന്ദി. ഉച്ചയ്ക്ക് ശേഷമുള്ള ലൈൻ 50 പാർട്സുകൾ നിർമ്മിച്ചു. ബാക്കി 20 എണ്ണം ഉണ്ട്. തുടർന്നും സഹകരണം പ്രതീക്ഷിക്കുന്നു.",
            questionEn = "How many parts are remaining to be made?",
            questionMl = "നിർമ്മിക്കാൻ ബാക്കി എത്ര പാർട്സുകൾ ഉണ്ട്?",
            options = listOf("10 parts", "20 parts", "50 parts", "70 parts"),
            correctIndex = 1
        )
    )

    val conversationScenarios: List<ConversationScenario> = listOf(
        // 4 Beginner Everyday Scenarios
        ConversationScenario(
            id = "c01", isWorkplace = false,
            rolePairEn = "Learner & New Colleague", rolePairMl = "പഠിതാവും പുതിയ സഹപ്രവർത്തകനും",
            titleJa = "はじめての自己紹介", titleEn = "First Self-Introduction", titleMl = "ആദ്യത്തെ സ്വയം പരിചയപ്പെടുത്തൽ",
            contextEn = "Introducing yourself politely when meeting someone for the first time in Japan.",
            contextMl = "ജപ്പാനിൽ ഒരാളെ ആദ്യമായി കാണുമ്പോൾ മര്യാദയോടെ സ്വയം പരിചയപ്പെടുത്തുന്ന രീതി.",
            lines = listOf(
                DialogueLine("You", "はじめまして。アルンと申します。", "はじめまして。あるんともうします。", "Hajimemashite. Arun to moushimasu.", "Nice to meet you. My name is Arun.", "പരിചയപ്പെട്ടതിൽ സന്തോഷം. എന്റെ പേര് അരുൺ."),
                DialogueLine("Sato", "はじめまして。佐藤です。どちらから来ましたか。", "はじめまして。さとうです。どちらからきましたか。", "Hajimemashite. Satou desu. Dochira kara kimashita ka.", "Nice to meet you. I am Sato. Where are you from?", "സന്തോഷം. ഞാൻ സാത്തോ. നിങ്ങൾ എവിടെ നിന്നാണ് വരുന്നത്?"),
                DialogueLine("You", "インドのケララ州から来ました。よろしくお願いします。", "いんどのけららしゅうからきました。よろしくおねがいします。", "Indo no Kerara-shuu kara kimashita. Yoroshiku onegaishimasu.", "I came from Kerala, India. Pleased to meet you.", "ഞാൻ ഇന്ത്യയിലെ കേരളത്തിൽ നിന്നാണ് വരുന്നത്. നല്ല സഹകരണം പ്രതീക്ഷിക്കുന്നു.")
            )
        ),
        ConversationScenario(
            id = "c02", isWorkplace = false,
            rolePairEn = "Customer & Store Staff", rolePairMl = "ഉപഭോക്താവും കടയിലെ ജീവനക്കാരനും",
            titleJa = "コンビニで買い物", titleEn = "At the Convenience Store", titleMl = "കൺവീനിയൻസ് സ്റ്റോറിൽ",
            contextEn = "Asking about payment and bags smoothly during daily shopping.",
            contextMl = "ദൈനംദിന ഷോപ്പിംഗിൽ ബാഗും കാർഡ് പേയ്മെന്റും സംസാരിക്കുന്ന വിധം.",
            lines = listOf(
                DialogueLine("Staff", "いらっしゃいませ。袋はお使いになりますか。", "いらっしゃいませ。ふくろはおつかいになりますか。", "Irasshaimase. Fukuro wa otsukai ni narimasu ka.", "Welcome. Will you need a bag?", "സ്വാഗതം. ബാഗ് ആവശ്യമുണ്ടോ?"),
                DialogueLine("You", "いいえ、大丈夫です。カードで払えますか。", "いいえ、だいじょうぶです。かーどではらえますか。", "Iie, daijoubu desu. Kaado de haraemasu ka.", "No, I'm fine. Can I pay by card?", "വേണ്ട, കുഴപ്പമില്ല. കാർഡ് വഴി പണമടയ്ക്കാമോ?"),
                DialogueLine("Staff", "はい、こちらにタッチしてください。", "はい、こちらにたっちしてください。", "Hai, kochira ni tacchi shite kudasai.", "Yes, please tap here.", "അതെ, ദയവായി ഇവിടെ ടാപ്പ് ചെയ്യൂ.")
            )
        ),
        ConversationScenario(
            id = "c03", isWorkplace = false,
            rolePairEn = "Commuter & Station Staff", rolePairMl = "യാത്രക്കാരനും സ്റ്റേഷൻ ജീവനക്കാരനും",
            titleJa = "駅で道を聞く", titleEn = "Asking Directions at the Station", titleMl = "സ്റ്റേഷനിൽ വഴി ചോദിക്കൽ",
            contextEn = "Finding the right train platform when commuting.",
            contextMl = "യാത്ര ചെയ്യുമ്പോൾ ശരിയായ പ്ലാറ്റ്ഫോം കണ്ടെത്താൻ ചോദിക്കുന്ന രീതി.",
            lines = listOf(
                DialogueLine("You", "すみません、名古屋行きの電車はどこですか。", "すみません、なごやゆきのでんしゃはどこですか。", "Sumimasen, Nagoya-yuki no densha wa doko desu ka.", "Excuse me, where is the train to Nagoya?", "ക്ഷമിക്കണം, നഗോയയിലേക്കുള്ള ട്രെയിൻ എവിടെയാണ്?"),
                DialogueLine("Staff", "四番線です。階段を上って右です。", "よんばんせんです。かいだんをのぼってみぎです。", "Yonbansen desu. Kaidan o nobotte migi desu.", "Platform 4. Go up the stairs and turn right.", "പ്ലാറ്റ്ഫോം 4 ആണ്. പടികൾ കയറി വലത്തോട്ട് തിരിയുക."),
                DialogueLine("You", "ありがとうございます。", "ありがとうございます。", "Arigatou gozaimasu.", "Thank you very much.", "വളരെ നന്ദി.")
            )
        ),
        ConversationScenario(
            id = "c04", isWorkplace = false,
            rolePairEn = "Patient & Receptionist", rolePairMl = "രോഗിയും ആശുപത്രി റിസപ്ഷനിസ്റ്റും",
            titleJa = "病院の受付", titleEn = "Clinic Check-in", titleMl = "ആശുപത്രിയിലെ രജിസ്ട്രേഷൻ",
            contextEn = "Checking in at a local Japanese clinic when feeling unwell.",
            contextMl = "സുഖമില്ലാതാകുമ്പോൾ ജാപ്പനീസ് ക്ലിനിക്കിൽ വിവരങ്ങൾ പറയുന്ന രീതി.",
            lines = listOf(
                DialogueLine("You", "すみません、昨日から喉が痛いです。", "すみません、きのうからのどがいたいです。", "Sumimasen, kinou kara nodo ga itai desu.", "Excuse me, my throat has hurt since yesterday.", "ക്ഷമിക്കണം, ഇന്നലെ മുതൽ തൊണ്ടവേദനയുണ്ട്."),
                DialogueLine("Staff", "保険証を見せてください。少しお待ちください。", "ほけんしょうをみせてください。すこしおまちください。", "Hokenshou o misete kudasai. Sukoshi omachi kudasai.", "Please show your health insurance card. Please wait a moment.", "ദയവായി ഹെൽത്ത് ഇൻഷുറൻസ് കാർഡ് കാണിക്കൂ. അല്പസമയം കാത്തിരിക്കൂ.")
            )
        ),

        // 4 Workplace Conversation Scenarios
        ConversationScenario(
            id = "w01", isWorkplace = true,
            rolePairEn = "Employee & Supervisor", rolePairMl = "ജീവനക്കാരനും സൂപ്പർവൈസറും",
            titleJa = "機械の異常を報告する", titleEn = "Reporting a Machine Problem", titleMl = "യന്ത്രത്തകരാർ റിപ്പോർട്ട് ചെയ്യൽ",
            contextEn = "Applying Ho-Ren-So (Report immediately) when a factory machine shows an error.",
            contextMl = "ഫാക്ടറി യന്ത്രത്തിൽ തകരാർ കണ്ടാൽ ഉടൻ സൂപ്പർവൈസറെ അറിയിക്കുന്ന രീതി (ഹോ-റെൻ-സോ).",
            lines = listOf(
                DialogueLine("Employee", "鈴木さん、今よろしいでしょうか。二番ラインの機械が止まりました。", "すずきさん、いまよろしいでしょうか。にばんらいんのきかいがとまりました。", "Suzuki-san, ima yoroshii deshou ka. Niban rain no kikai ga tomarimashita.", "Mr. Suzuki, do you have a moment? The machine on Line 2 stopped.", "സുസുക്കി സാൻ, ഇപ്പോൾ സംസാരിക്കാമോ? ലൈൻ 2-ലെ യന്ത്രം നിന്നുപോയി."),
                DialogueLine("Supervisor", "報告ありがとう。エラー番号は出ていますか。", "ほうこくありがとう。えらーばんごうはでていますか。", "Houkoku arigatou. Eraa bangou wa dete imasu ka.", "Thank you for reporting. Is an error code showing?", "അറിയിച്ചതിന് നന്ദി. എറർ നമ്പർ കാണിക്കുന്നുണ്ടോ?"),
                DialogueLine("Employee", "はい、E-04が出ています。非常停止ボタンを押して電源を確認しました。", "はい、E-04がでています。ひじょうていしぼたんをおしてでんげんをかくにんしました。", "Hai, E-zero-yon ga dete imasu. Hijou teishi botan o oshite dengen o kakunin shimashita.", "Yes, E-04 is displayed. I pressed emergency stop and checked the power.", "അതെ, E-04 കാണിക്കുന്നു. എമർജൻസി സ്റ്റോപ്പ് അമർത്തി പവർ പരിശോധിച്ചു."),
                DialogueLine("Supervisor", "よく対応しました。すぐ見に行きますから、そのまま待ってください。", "よくたいおうしました。すぐみにいきますから、そのまままってください。", "Yoku taiou shimashita. Sugu mi ni ikimasu kara, sono mama matte kudasai.", "Good handling. I will come check right away, so please wait there.", "നല്ല പ്രതികരണം. ഞാൻ ഉടൻ വന്നു നോക്കാം, അതുവരെ അവിടെ കാത്തിരിക്കൂ.")
            )
        ),
        ConversationScenario(
            id = "w02", isWorkplace = true,
            rolePairEn = "New Employee & Trainer", rolePairMl = "പുതിയ ജീവനക്കാരനും പരിശീലകനും",
            titleJa = "作業手順の確認", titleEn = "Confirming Assembly Steps", titleMl = "ജോലി ക്രമം ഉറപ്പുവരുത്തൽ",
            contextEn = "Asking a trainer to repeat instructions politely so there are zero quality mistakes.",
            contextMl = "തെറ്റുകൾ ഒഴിവാക്കാൻ പരിശീലകനോട് നിർദ്ദേശങ്ങൾ ഒരിക്കൽ കൂടി മര്യാദയോടെ ചോദിക്കുന്ന രീതി.",
            lines = listOf(
                DialogueLine("Trainer", "最初に部品の傷を確認して、次にこの箱に入れてください。", "さいしょにぶひんのきずをかくにんして、つぎにこのはこにいれてください。", "Saisho ni buhin no kizu o kakunin shite, tsugi ni kono hako ni irete kudasai.", "First check the part for scratches, then put it in this box.", "ആദ്യം പാർട്ടിൽ പോറലുകൾ ഉണ്ടോ എന്ന് നോക്കി, ശേഷം ഈ പെട്ടിയിൽ വെക്കുക."),
                DialogueLine("Trainee", "すみません、確認してもいいですか。傷がある部品は赤い箱ですね。", "すみません、かくにんしてもいいですか。きずがあるぶひんはあかいはこですね。", "Sumimasen, kakunin shite mo ii desu ka. Kizu ga aru buhin wa akai hako desu ne.", "Excuse me, may I confirm? Scratched parts go into the red box, right?", "ക്ഷമിക്കണം, ഒന്ന് ഉറപ്പുവരുത്താമോ? പോറലുള്ള പാർട്സ് ചുവന്ന പെട്ടിയിലല്ലേ വെക്കേണ്ടത്?"),
                DialogueLine("Trainer", "はい、その通りです。赤い箱が不良品用です。", "はい、そのとおりです。あかいはこがふりょうひんようです。", "Hai, sono toori desu. Akai hako ga furyouhin-you desu.", "Yes, that's right. The red box is for defective items.", "അതെ, കൃത്യമാണ്. ചുവന്ന പെട്ടി കേടുപാടുള്ള ഉൽപ്പന്നങ്ങൾക്കുള്ളതാണ്."),
                DialogueLine("Trainee", "承知しました。丁寧に作業します。", "しょうちしました。ていねいにさぎょうします。", "Shouchi shimashita. Teinei ni sagyou shimasu.", "Understood. I will work carefully.", "മനസ്സിലായി. ഞാൻ ശ്രദ്ധയോടെ ജോലി ചെയ്യാം.")
            )
        ),
        ConversationScenario(
            id = "w03", isWorkplace = true,
            rolePairEn = "Coworkers (Shift Handover)", rolePairMl = "സഹപ്രവർത്തകർ (ഷിഫ്റ്റ് കൈമാറ്റം)",
            titleJa = "シフトの引き継ぎ", titleEn = "Warehouse Shift Handover", titleMl = "വെയർഹൗസ് ഷിഫ്റ്റ് കൈമാറ്റം",
            contextEn = "Passing clear inventory counts and pending tasks to the next shift.",
            contextMl = "അടുത്ത ഷിഫ്റ്റിലെ സഹപ്രവർത്തകന് സ്റ്റോക്കും ബാക്കി ജോലികളും കൃത്യമായി കൈമാറുന്ന രീതി.",
            lines = listOf(
                DialogueLine("Day Shift", "お疲れ様です。午前の出荷は全部終わりました。", "おつかれさまです。ごぜんのしゅっかはぜんぶおわりました。", "Otsukaresama desu. Gozen no shukka wa zenbu owarimashita.", "Good work. All morning shipments are finished.", "നമസ്കാരം. രാവിലത്തെ ഷിപ്മെന്റുകൾ എല്ലാം പൂർത്തിയായി."),
                DialogueLine("Evening Shift", "ありがとうございます。倉庫の在庫は足りますか。", "ありがとうございます。そうこのざいこはたりますか。", "Arigatou gozaimasu. Souko no zaiko wa tarimasu ka.", "Thank you. Is the warehouse stock sufficient?", "നന്ദി. വെയർഹൗസിൽ സ്റ്റോക്ക് മതിയാകുമോ?"),
                DialogueLine("Day Shift", "はい、B棚に三十箱残っています。お願いします。", "はい、Bだなにさんじゅっぱこのこっています。おねがいします。", "Hai, B-dana ni sanjuppako nokotte imasu. Onegaishimasu.", "Yes, 30 boxes remain on Shelf B. Over to you.", "അതെ, B ഷെൽഫിൽ 30 പെട്ടികൾ ബാക്കിയുണ്ട്. ഇനി നിങ്ങളുടെ ചുമതലയാണ്.")
            )
        ),
        ConversationScenario(
            id = "w04", isWorkplace = true,
            rolePairEn = "Manager & Employee", rolePairMl = "മാനേജറും ജീവനക്കാരനും",
            titleJa = "品質チェックと改善相談", titleEn = "Quality Control & Consultation", titleMl = "ഗുണനിലവാര പരിശോധനയും ആലോചനയും",
            contextEn = "Discussing quality standards and proposing a small workplace improvement (Kaizen).",
            contextMl = "ഗുണനിലവാരം മെച്ചപ്പെടുത്താൻ മാനേജറുമായി ആലോചന നടത്തുന്ന രീതി (കൈസൻ).",
            lines = listOf(
                DialogueLine("Manager", "今月の品質データはとても良かったです。ありがとう。", "こんげつのひんしつでーたはとてもよかったです。ありがとう。", "Kongetsu no hinshitsu deeta wa totemo yokatta desu. Arigatou.", "This month's quality data was very good. Thank you.", "ഈ മാസത്തെ ഗുണനിലവാര ഡാറ്റ വളരെ മികച്ചതായിരുന്നു. നന്ദി."),
                DialogueLine("Employee", "ありがとうございます。一点、相談してもよろしいでしょうか。", "ありがとうございます。いってん、そうだんしてもよろしいでしょうか。", "Arigatou gozaimasu. Itten, soudan shite mo yoroshii deshou ka.", "Thank you. May I consult you on one point?", "നന്ദി. ഒരു കാര്യം ചോദിച്ച് ആലോചിക്കാമോ?"),
                DialogueLine("Employee", "ラベルを貼る位置に目印をつけると、もっと正確になると思います。", "らべるをはるいちにめじるしをつけると、もっとせいかくになるとおもいます。", "Raberu o haru ichi ni mejirushi o tsukeru to, motto seikaku ni naru to omoimasu.", "I think adding a marker for the label position will make it more accurate.", "ലേബൽ ഒട്ടിക്കുന്നിടത്ത് ഒരു അടയാളം വെച്ചാൽ കൂടുതൽ കൃത്യത ഉണ്ടാകുമെന്ന് ഞാൻ കരുതുന്നു."),
                DialogueLine("Manager", "いい提案ですね。明日の朝礼で共有しましょう。", "いいていあんですね。あしたのちょうれいできょうゆうしましょう。", "Ii teian desu ne. Ashita no chourei de kyouyuu shimashou.", "That is a great suggestion. Let's share it at tomorrow's morning meeting.", "വളരെ നല്ല നിർദ്ദേശമാണ്. നാളത്തെ രാവിലത്തെ മീറ്റിംഗിൽ ഇത് പങ്കുവെക്കാം.")
            )
        )
    )

    val workplaceRules: List<WorkplaceRule> = listOf(
        WorkplaceRule(
            id = "wr01",
            titleJa = "報連相（ほうれんそう）",
            titleEn = "Ho-Ren-So: Report, Contact, Consult",
            titleMl = "ഹോ-റെൻ-സോ: റിപ്പോർട്ട്, ബന്ധപ്പെടൽ, ആലോചന",
            explanationEn = "Always Report task completion or issues early (報告), Contact promptly if delayed (連絡), and Consult before guessing (相談).",
            explanationMl = "ജോലി പൂർത്തിയായാലോ പ്രശ്നം കണ്ടാലോ ഉടൻ റിപ്പോർട്ട് ചെയ്യുക (報告), വൈകുകയാണെങ്കിൽ അറിയിക്കുക (連絡), സംശയമുണ്ടെങ്കിൽ ചോദിക്കുക (相談).",
            keyPhraseJa = "問題があったら、すぐ報告します。"
        ),
        WorkplaceRule(
            id = "wr02",
            titleJa = "安全確認と保護具（PPE）",
            titleEn = "Safety Checks & Protective Gear",
            titleMl = "സുരക്ഷാ പരിശോധനയും സുരക്ഷാ ഉപകരണങ്ങളും",
            explanationEn = "Wear helmet (ヘルメット), safety goggles (保護メガネ), and safety shoes (安全靴) at all times in designated factory zones.",
            explanationMl = "നിശ്ചിത ഫാക്ടറി മേഖലകളിൽ എപ്പോഴും ഹെൽമെറ്റ്, സുരക്ഷാ കണ്ണട, സുരക്ഷാ ഷൂസ് എന്നിവ നിർബന്ധമായും ധരിക്കുക.",
            keyPhraseJa = "安全第一で作業しましょう。"
        ),
        WorkplaceRule(
            id = "wr03",
            titleJa = "五分前行動（時間厳守）",
            titleEn = "Punctuality: Ready 5 Minutes Early",
            titleMl = "സമയനിഷ്ഠ: 5 മിനിറ്റ് മുൻപേ തയ്യാറാവുക",
            explanationEn = "Arrive at your station in full uniform at least 5 minutes before the shift or morning meeting (朝礼) begins.",
            explanationMl = "ഷിഫ്റ്റോ പ്രഭാത മീറ്റിംഗോ (朝礼) തുടങ്ങുന്നതിന് കുറഞ്ഞത് 5 മിനിറ്റ് മുൻപെങ്കിലും യൂണിഫോമിൽ ഹാജരാകുക.",
            keyPhraseJa = "五分前に集合します。"
        ),
        WorkplaceRule(
            id = "wr04",
            titleJa = "5S（整理・整頓・清掃・清潔・躾）",
            titleEn = "5S Workplace Organization",
            titleMl = "5S തൊഴിലിട വൃത്തിയും അച്ചടക്കവും",
            explanationEn = "Keep walkways clear, separate defective parts cleanly, and return every tool to its marked home after use.",
            explanationMl = "നടപ്പാതകൾ തടസ്സമില്ലാതെ സൂക്ഷിക്കുക, കേടുപാടുള്ളവ വേർതിരിക്കുക, ഉപകരണങ്ങൾ ഉപയോഗശേഷം യഥാസ്ഥാനത്ത് വെക്കുക.",
            keyPhraseJa = "工具を整理整頓します。"
        )
    )

    val writingExercises: List<WritingExercise> = listOf(
        WritingExercise(
            id = "we01", level = "N5",
            promptEn = "Build: 'I study Japanese every day.'",
            promptMl = "നിർമ്മിക്കുക: 'ഞാൻ എല്ലാ ദിവസവും ജാപ്പനീസ് പഠിക്കുന്നു.'",
            expectedSentenceJa = "毎日日本語を勉強します",
            tiles = listOf("勉強します", "毎日", "を", "日本語"),
            hintRomaji = "Mainichi Nihongo o benkyou shimasu"
        ),
        WritingExercise(
            id = "we02", level = "N5",
            promptEn = "Build: 'Please give me water.'",
            promptMl = "നിർമ്മിക്കുക: 'ദയവായി വെള്ളം തരൂ.'",
            expectedSentenceJa = "水をください",
            tiles = listOf("ください", "水", "を"),
            hintRomaji = "Mizu o kudasai"
        ),
        WritingExercise(
            id = "we03", level = "N5",
            promptEn = "Build: 'I go to the company by train.'",
            promptMl = "നിർമ്മിക്കുക: 'ഞാൻ ട്രെയിനിൽ കമ്പനിയിലേക്ക് പോകുന്നു.'",
            expectedSentenceJa = "電車で会社へ行きます",
            tiles = listOf("行きます", "電車", "会社", "へ", "で"),
            hintRomaji = "Densha de kaisha e ikimasu"
        ),
        WritingExercise(
            id = "we04", level = "A2 / Workplace",
            promptEn = "Build: 'Please do not touch this machine.'",
            promptMl = "നിർമ്മിക്കുക: 'ദയവായി ഈ യന്ത്രത്തിൽ തൊടരുത്.'",
            expectedSentenceJa = "この機械に触らないでください",
            tiles = listOf("触らないで", "この", "ください", "機械", "に"),
            hintRomaji = "Kono kikai ni sawaranaide kudasai"
        ),
        WritingExercise(
            id = "we05", level = "A2 / Workplace",
            promptEn = "Build: 'I inspect the machine before work.'",
            promptMl = "നിർമ്മിക്കുക: 'ജോലിക്ക് മുൻപ് ഞാൻ യന്ത്രം പരിശോധിക്കുന്നു.'",
            expectedSentenceJa = "作業の前に機械を点検します",
            tiles = listOf("点検します", "作業の", "前に", "機械を"),
            hintRomaji = "Sagyou no mae ni kikai o tenken shimasu"
        )
    )

    val initialLessons: List<LessonEntity> = listOf(
        LessonEntity("les_kana_1", "KANA", "ひらがな基礎", "Hiragana Foundations", "ഹിരാഗാന അടിസ്ഥാനം", "Beginner", "Master all 46 Gojūon characters with audio and writing practice.", "46 ഹിരാഗാന അക്ഷരങ്ങൾ ശബ്ദവും എഴുത്തും സഹിതം പഠിക്കുക.", "五十音46文字の読み書きを習得します。", 10, 1),
        LessonEntity("les_kana_2", "KANA", "カタカナと濁音", "Katakana & Dakuten", "കതക്കാനയും ദകുതെനും", "Beginner", "Read workplace loanwords like ヘルメット and シフト accurately.", "തൊഴിലിടങ്ങളിലെ കതക്കാന പദങ്ങൾ എളുപ്പത്തിൽ വായിക്കാം.", "職場で使うカタカナ語を正確に読みます。", 12, 2),
        LessonEntity("les_vocab_1", "VOCABULARY", "毎日のあいさつ", "Essential Greetings", "അത്യാവശ്യ അഭിവാദ്യങ്ങൾ", "N5", "Polite daily greetings for school, shops, and offices.", "ദൈനംദിന ജീവിതത്തിലെ മര്യാദയുള്ള അഭിവാദ്യങ്ങൾ.", "毎日使う丁寧な挨拶表現を学びます。", 8, 3),
        LessonEntity("les_gram_1", "GRAMMAR", "AはBです・ます形", "Polite Sentences (Desu & Masu)", "മര്യാദയുള്ള വാക്യങ്ങൾ (です・ます)", "N5", "Build natural polite Japanese sentences from scratch.", "ലളിതവും മര്യാദയുള്ളതുമായ ജാപ്പനീസ് വാക്യങ്ങൾ നിർമ്മിക്കാം.", "丁寧な基本文型「です・ます」を習得します。", 12, 4),
        LessonEntity("les_kanji_1", "KANJI", "曜日と生活の漢字", "Days & Core N5 Kanji", "ദിവസങ്ങളും അടിസ്ഥാന കാഞ്ചിയും", "N5", "Recognize 日・月・火・水・木・金・土 and daily signs.", "ദിവസങ്ങളും ദൈനംദിന കാഞ്ചികളും തിരിച്ചറിയാം.", "曜日と日常の基本漢字を学びます。", 15, 5),
        LessonEntity("les_work_1", "WORKPLACE", "工場の安全と報連相", "Factory Safety & Ho-Ren-So", "ഫാക്ടറി സുരക്ഷയും ഹോ-റെൻ-സോയും", "Workplace", "Essential safety warnings, PPE, and supervisor reporting.", "ഫാക്ടറി സുരക്ഷാ നിയമങ്ങളും മേലുദ്യോഗസ്ഥരോടുള്ള സംഭാഷണവും.", "安全確認と報連相の実践会話を学びます。", 15, 6),
        LessonEntity("les_exam_1", "EXAMS", "JFT-Basic A2 総合対策", "JFT-Basic A2 Readiness", "JFT-Basic A2 തയ്യാറെടുപ്പ്", "A2", "Situational communication, listening, and reading drills.", "തൊഴിൽ വിസയ്ക്കുള്ള JFT-Basic A2 മാതൃകാ പരിശീലനം.", "生活と仕事に役立つA2レベルの総合練習。", 20, 7)
    )

    val initialAchievements: List<AchievementEntity> = listOf(
        AchievementEntity("ach_first_xp", "First Steps", "ആദ്യ ചുവട്", "はじめの一歩", "Earn your first 20 XP through study or quizzes.", "പഠനത്തിലൂടെ ആദ്യ 20 XP നേടുക.", "star", 20),
        AchievementEntity("ach_vocab_10", "Word Collector", "പദ സമാഹർത്താവ്", "語彙コレクター", "Review 10 vocabulary flashcards.", "10 പദാവലി ഫ്ലാഷ്‌കാർഡുകൾ ആവർത്തിക്കുക.", "book", 10),
        AchievementEntity("ach_lesson_3", "Dedicated Scholar", "സമർപ്പിത പഠിതാവ്", "熱心な学習者", "Complete 3 structured Academy lessons.", "3 അക്കാദമി പാഠങ്ങൾ പൂർത്തിയാക്കുക.", "school", 3),
        AchievementEntity("ach_exam_1", "Exam Challenger", "പരീക്ഷാ ജേതാവ്", "試験チャレンジャー", "Complete your first JFT-Basic or JLPT practice exam.", "ആദ്യ JFT-Basic അല്ലെങ്കിൽ JLPT മോക്ക് പരീക്ഷ പൂർത്തിയാക്കുക.", "trophy", 1),
        AchievementEntity("ach_streak_3", "3-Day Momentum", "3 ദിവസത്തെ തുടർച്ച", "3日連続学習", "Maintain a 3-day learning streak.", "തുടർച്ചയായി 3 ദിവസം പഠിക്കുക.", "flame", 3),
        AchievementEntity("ach_xp_300", "Nihongo Rising", "നിഹോംഗോ വളർച്ച", "日本語マスターへの道", "Accumulate 300 total XP.", "ആകെ 300 XP നേടുക.", "award", 300)
    )

    val initialQuestions: List<QuestionEntity> = listOf(
        // JFT-Basic A2 Questions (10)
        QuestionEntity(
            id = "q_jft_01", examTrack = "JFT_A2", section = "Vocabulary",
            promptJa = "工場で頭を守るために、必ず（　　）をかぶります。",
            promptEn = "To protect your head in the factory, always wear a (   ).",
            promptMl = "ഫാക്ടറിയിൽ തല സംരക്ഷിക്കാൻ നിർബന്ധമായും (   ) ധരിക്കണം.",
            optionA = "ヘルメット (Helmet)", optionB = "レシート (Receipt)", optionC = "切符 (Ticket)", optionD = "弁当 (Bento)",
            correctIndex = 0,
            explanationEn = "ヘルメット means safety helmet.",
            explanationMl = "ヘルメット എന്നാൽ സുരക്ഷാ ഹെൽമെറ്റ് എന്നാണ് അർത്ഥം."
        ),
        QuestionEntity(
            id = "q_jft_02", examTrack = "JFT_A2", section = "Grammar",
            promptJa = "この機械は危ないですから、（　　）ください。",
            promptEn = "Because this machine is dangerous, please (   ).",
            promptMl = "ഈ യന്ത്രം അപകടകരമായതിനാൽ ദയവായി (   ).",
            optionA = "触って", optionB = "触らないで", optionC = "触ります", optionD = "触った",
            correctIndex = 1,
            explanationEn = "〜ないでください politely says 'Please do not ~'.",
            explanationMl = "〜ないでください എന്നാൽ 'ദയവായി ചെയ്യരുത്' എന്നാണ്."
        ),
        QuestionEntity(
            id = "q_jft_03", examTrack = "JFT_A2", section = "Situational",
            promptJa = "仕事が終わって帰るとき、職場の人に何と言いますか。",
            promptEn = "What do you say to coworkers when leaving after work finishes?",
            promptMl = "ജോലി കഴിഞ്ഞ് മടങ്ങുമ്പോൾ സഹപ്രവർത്തകരോട് എന്ത് പറയും?",
            optionA = "おはようございます", optionB = "いただきます", optionC = "お疲れ様でした", optionD = "はじめまして",
            correctIndex = 2,
            explanationEn = "お疲れ様でした is the standard Japanese phrase thanking colleagues after work.",
            explanationMl = "ജോലി കഴിയുമ്പോൾ സഹപ്രവർത്തകരോട് നന്ദി പറയാൻ お疲れ様でした ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_jft_04", examTrack = "JFT_A2", section = "Listening",
            promptJa = "音声を聞いて答えてください：電車は何番線から出ますか。",
            promptEn = "Listen and answer: Which platform does the train depart from?",
            promptMl = "ശ്രദ്ധിച്ചു കേട്ട് ഉത്തരം നൽകുക: ട്രെയിൻ ഏത് പ്ലാറ്റ്ഫോമിൽ നിന്ന് പുറപ്പെടും?",
            optionA = "一番線 (Platform 1)", optionB = "二番線 (Platform 2)", optionC = "三番線 (Platform 3)", optionD = "四番線 (Platform 4)",
            correctIndex = 1,
            explanationEn = "The speaker stated '二番線から出ます' (Departs from Platform 2).",
            explanationMl = "സംഭാഷണത്തിൽ '二番線から出ます' (പ്ലാറ്റ്ഫോം 2) എന്ന് വ്യക്തമാക്കി.",
            audioTextJa = "次の東京行きの電車は、九時十分に二番線から出ます。"
        ),
        QuestionEntity(
            id = "q_jft_05", examTrack = "JFT_A2", section = "Reading",
            promptJa = "『火曜日の午後、休憩室を掃除します。二階の会議室を使ってください。』火曜日の午後はどこで休みますか。",
            promptEn = "'Tuesday afternoon the break room will be cleaned. Use the 2nd-floor meeting room.' Where should you rest?",
            promptMl = "'ചൊവ്വാഴ്ച ഉച്ചയ്ക്ക് വിശ്രമമുറി വൃത്തിയാക്കും. രണ്ടാം നിലയിലെ മീറ്റിംഗ് റൂം ഉപയോഗിക്കുക.' എവിടെ വിശ്രമിക്കാം?",
            optionA = "休憩室 (Break room)", optionB = "二階の会議室 (2nd-floor meeting room)", optionC = "倉庫 (Warehouse)", optionD = "一階の受付 (1st-floor reception)",
            correctIndex = 1,
            explanationEn = "The notice directs staff to use 二階の会議室 during cleaning.",
            explanationMl = "അറിയിപ്പ് പ്രകാരം രണ്ടാം നിലയിലെ മീറ്റിംഗ് റൂം (二階の会議室) ഉപയോഗിക്കണം."
        ),
        QuestionEntity(
            id = "q_jft_06", examTrack = "JFT_A2", section = "Situational",
            promptJa = "上司の説明が少し早くてわかりませんでした。何と言いますか。",
            promptEn = "Your supervisor spoke quickly and you missed a part. What should you say?",
            promptMl = "സൂപ്പർവൈസർ വേഗത്തിൽ പറഞ്ഞതിനാൽ വ്യക്തമായില്ല. എന്ത് പറയും?",
            optionA = "もう一度ゆっくりお願いします。", optionB = "さようなら。", optionC = "袋はいりません。", optionD = "ごちそうさまでした。",
            correctIndex = 0,
            explanationEn = "もう一度ゆっくりお願いします politely asks someone to repeat slowly.",
            explanationMl = "'ഒരിക്കൽ കൂടി സാവധാനം പറയാമോ' എന്ന് മര്യാദയോടെ ചോദിക്കുന്ന രീതിയാണ് もう一度ゆっくりお願いします."
        ),
        QuestionEntity(
            id = "q_jft_07", examTrack = "JFT_A2", section = "Vocabulary",
            promptJa = "傷があって使えない製品を何と言いますか。",
            promptEn = "What do you call a scratched, unusable product?",
            promptMl = "പോറലുള്ളതും ഉപയോഗശൂന്യവുമായ ഉൽപ്പന്നത്തെ എന്തു വിളിക്കും?",
            optionA = "不良品 (Defective product)", optionB = "作業服 (Uniform)", optionC = "図書館 (Library)", optionD = "切符 (Ticket)",
            correctIndex = 0,
            explanationEn = "不良品 (furyouhin) means defective product.",
            explanationMl = "不良品 എന്നാൽ കേടുപാടുള്ള ഉൽപ്പന്നം."
        ),
        QuestionEntity(
            id = "q_jft_08", examTrack = "JFT_A2", section = "Listening",
            promptJa = "音声を聞いて答えてください：薬はいつ飲みますか。",
            promptEn = "Listen: When should the medicine be taken?",
            promptMl = "കേട്ട് ഉത്തരം നൽകുക: മരുന്ന് എപ്പോഴാണ് കഴിക്കേണ്ടത്?",
            optionA = "朝ご飯の前 (Before breakfast)", optionB = "ご飯のあと (After meals)", optionC = "寝る前だけ (Only before bed)", optionD = "休みの日だけ (Only on holidays)",
            correctIndex = 1,
            explanationEn = "The doctor said 'ご飯のあとで飲んでください' (Take after meals).",
            explanationMl = "'ഭക്ഷണത്തിന് ശേഷം കഴിക്കുക' (ご飯のあとで) എന്നാണ് നിർദ്ദേശിച്ചത്.",
            audioTextJa = "この薬は毎日、ご飯のあとで飲んでください。"
        ),

        // JLPT N5 Questions (8)
        QuestionEntity(
            id = "q_n5_01", examTrack = "JLPT_N5", section = "Vocabulary",
            promptJa = "『電車』の読み方はどれですか。",
            promptEn = "What is the reading of 電車?",
            promptMl = "『電車』 എന്നതിന്റെ ശരിയായ വായന ഏതാണ്?",
            optionA = "てんしゃ", optionB = "でんしゃ", optionC = "でんくるま", optionD = "じんしゃ",
            correctIndex = 1,
            explanationEn = "電車 is read でんしゃ (densha - train).",
            explanationMl = "電車 എന്നത് でんしゃ (ട്രെയിൻ) എന്നാണ് വായിക്കുന്നത്."
        ),
        QuestionEntity(
            id = "q_n5_02", examTrack = "JLPT_N5", section = "Grammar",
            promptJa = "毎日バス（　　）学校へ行きます。",
            promptEn = "I go to school (   ) bus every day.",
            promptMl = "ഞാൻ എല്ലാ ദിവസവും ബസ്സിൽ (   ) സ്കൂളിൽ പോകുന്നു.",
            optionA = "を", optionB = "が", optionC = "で", optionD = "の",
            correctIndex = 2,
            explanationEn = "Particle で marks means of transportation.",
            explanationMl = "യാത്രാ മാർഗ്ഗം സൂചിപ്പിക്കാൻ で ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_n5_03", examTrack = "JLPT_N5", section = "Kanji",
            promptJa = "『あした』はどの漢字ですか。",
            promptEn = "Which Kanji writes 'ashita' (tomorrow)?",
            promptMl = "'അഷിത' (നാളെ) എന്നതിന്റെ ശരിയായ കാഞ്ചി ഏത്?",
            optionA = "今日", optionB = "昨日", optionC = "明日", optionD = "毎日",
            correctIndex = 2,
            explanationEn = "明日 is read あした (tomorrow).",
            explanationMl = "明日 എന്നാൽ നാളെ (あした)."
        ),
        QuestionEntity(
            id = "q_n5_04", examTrack = "JLPT_N5", section = "Grammar",
            promptJa = "ここで写真を（　　）もいいですか。",
            promptEn = "May I (   ) a photo here?",
            promptMl = "എനിക്ക് ഇവിടെ ഫോട്ടോ (   ) എടുക്കാമോ?",
            optionA = "とる", optionB = "とって", optionC = "とらない", optionD = "とります",
            correctIndex = 1,
            explanationEn = "Permission pattern uses Te-form + もいいですか -> とってもいいですか.",
            explanationMl = "അനുമതി ചോദിക്കാൻ Te-രൂപം + もいいですか (とってもいいですか) ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_n5_05", examTrack = "JLPT_N5", section = "Reading",
            promptJa = "『わたしは毎朝七時に起きます。八時に家を出ます。』何時に家を出ますか。",
            promptEn = "'I wake at 7 every morning and leave home at 8.' What time do they leave home?",
            promptMl = "'ഞാൻ രാവിലെ 7-ന് എഴുന്നേറ്റ് 8-ന് വീട്ടിൽ നിന്നിറങ്ങും.' എത്ര മണിക്കാണ് ഇറങ്ങുന്നത്?",
            optionA = "六時 (6:00)", optionB = "七時 (7:00)", optionC = "八時 (8:00)", optionD = "九時 (9:00)",
            correctIndex = 2,
            explanationEn = "八時に家を出ます states leaving home at 8 o'clock.",
            explanationMl = "八時に家を出ます (8 മണിക്ക് വീട്ടിൽ നിന്നിറങ്ങുന്നു)."
        ),
        QuestionEntity(
            id = "q_n5_06", examTrack = "JLPT_N5", section = "Listening",
            promptJa = "音声を聞いて答えてください：パンはいくらですか。",
            promptEn = "Listen: How much is the bread?",
            promptMl = "കേട്ട് ഉത്തരം നൽകുക: റൊട്ടിക്ക് എത്ര വിലയാണ്?",
            optionA = "百円 (100 yen)", optionB = "二百円 (200 yen)", optionC = "三百円 (300 yen)", optionD = "五百円 (500 yen)",
            correctIndex = 1,
            explanationEn = "The audio states このパンは二百円です (200 yen).",
            explanationMl = "ഓഡിയോയിൽ 二百円 (200 യെൻ) എന്ന് പറഞ്ഞു.",
            audioTextJa = "すみません、このパンはいくらですか。二百円です。"
        ),

        // JLPT N4 Questions (5)
        QuestionEntity(
            id = "q_n4_01", examTrack = "JLPT_N4", section = "Grammar",
            promptJa = "日本の新幹線に（　　）ことがありますか。",
            promptEn = "Have you ever (   ) the Japanese bullet train?",
            promptMl = "നിങ്ങൾ മുൻപ് ജാപ്പനീസ് ബുള്ളറ്റ് ട്രെയിനിൽ (   ) യാത്ര ചെയ്തിട്ടുണ്ടോ?",
            optionA = "乗る", optionB = "乗った", optionC = "乗って", optionD = "乗ります",
            correctIndex = 1,
            explanationEn = "Past experience uses Ta-form + ことがあります (乗ったことがあります).",
            explanationMl = "മുൻകാല അനുഭവം പറയാൻ Ta-രൂപം (乗った) + ことがあります ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_n4_02", examTrack = "JLPT_N4", section = "Vocabulary",
            promptJa = "『働く』の正しい読み方はどれですか。",
            promptEn = "What is the correct reading of 働く?",
            promptMl = "『働く』 എന്നതിന്റെ ശരിയായ വായന ഏതാണ്?",
            optionA = "うごく", optionB = "はたらく", optionC = "あるく", optionD = "みがく",
            correctIndex = 1,
            explanationEn = "働く is read はたらく (hataraku - to work).",
            explanationMl = "働く എന്നാൽ はたらく (ജോലി ചെയ്യുക)."
        ),
        QuestionEntity(
            id = "q_n4_03", examTrack = "JLPT_N4", section = "Grammar",
            promptJa = "この方法が一番安全（　　）と思います。",
            promptEn = "I think this method is the safest.",
            promptMl = "ഈ രീതിയാണ് ഏറ്റവും സുരക്ഷിതമെന്ന് ഞാൻ കരുതുന്നു.",
            optionA = "だ", optionB = "に", optionC = "を", optionD = "な",
            correctIndex = 0,
            explanationEn = "Na-adjectives take だ before と思います (安全だと思います).",
            explanationMl = "Na-വിശേഷണങ്ങൾക്ക് ശേഷം と思います-ന് മുൻപ് だ ചേർക്കണം."
        ),
        QuestionEntity(
            id = "q_n4_04", examTrack = "JLPT_N4", section = "Kanji",
            promptJa = "『あんぜん』の漢字はどれですか。",
            promptEn = "Which Kanji writes 'anzen' (safety)?",
            promptMl = "'അൻസെൻ' (സുരക്ഷ) എന്നതിന്റെ കാഞ്ചി ഏതാണ്?",
            optionA = "安全", optionB = "安心", optionC = "工場", optionD = "職場",
            correctIndex = 0,
            explanationEn = "安全 means safety.",
            explanationMl = "安全 എന്നാൽ സുരക്ഷ."
        ),

        // JLPT N3 Questions (4)
        QuestionEntity(
            id = "q_n3_01", examTrack = "JLPT_N3", section = "Grammar",
            promptJa = "遅刻しない（　　）してください。",
            promptEn = "Please make sure not to be late.",
            promptMl = "വൈകാതിരിക്കാൻ പ്രത്യേകം ശ്രദ്ധിക്കുക.",
            optionA = "ために", optionB = "ように", optionC = "そうに", optionD = "みたいに",
            correctIndex = 1,
            explanationEn = "〜ようにしてください expresses making a conscious effort.",
            explanationMl = "പ്രത്യേകം ശ്രദ്ധിക്കാൻ നിർദ്ദേശിക്കാൻ 〜ようにしてください ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_n3_02", examTrack = "JLPT_N3", section = "Vocabulary",
            promptJa = "作業の前に必ず機械の（　　）を行います。",
            promptEn = "Before work, we always perform a machine (   ).",
            promptMl = "ജോലിക്ക് മുൻപ് നിർബന്ധമായും യന്ത്രത്തിന്റെ (   ) നടത്തുന്നു.",
            optionA = "点検 (Inspection)", optionB = "散歩 (Walk)", optionC = "旅行 (Travel)", optionD = "料理 (Cooking)",
            correctIndex = 0,
            explanationEn = "点検 (tenken) means inspection/check.",
            explanationMl = "点検 എന്നാൽ യന്ത്ര പരിശോധന."
        ),
        QuestionEntity(
            id = "q_n3_03", examTrack = "JLPT_N3", section = "Kanji",
            promptJa = "『品質』の読み方はどれですか。",
            promptEn = "How is 品質 (quality) read?",
            promptMl = "『品質』 (ഗുണനിലവാരം) എങ്ങനെയാണ് വായിക്കുന്നത്?",
            optionA = "ひんしつ", optionB = "しなもの", optionC = "せいひん", optionD = "ぶひん",
            correctIndex = 0,
            explanationEn = "品質 is read ひんしつ (hinshitsu - quality).",
            explanationMl = "品質 എന്നാൽ ひんしつ (ഗുണനിലവാരം)."
        ),

        // JLPT N2 Questions (3)
        QuestionEntity(
            id = "q_n2_01", examTrack = "JLPT_N2", section = "Grammar",
            promptJa = "大雪（　　）、電車は時間通りに動いた。",
            promptEn = "(   ) the heavy snow, the trains ran on time.",
            promptMl = "കനത്ത മഞ്ഞുവീഴ്ച (   ) ട്രെയിനുകൾ കൃത്യസമയത്ത് ഓടി.",
            optionA = "にしたがって", optionB = "にもかかわらず", optionC = "おかげで", optionD = "について",
            correctIndex = 1,
            explanationEn = "にもかかわらず means 'despite / in spite of'.",
            explanationMl = "にもかかわらず എന്നാൽ 'ഉണ്ടായിരുന്നിട്ടും' എന്നാണ്."
        ),
        QuestionEntity(
            id = "q_n2_02", examTrack = "JLPT_N2", section = "Vocabulary",
            promptJa = "作業の（　　）を上げるために、道具を整理した。",
            promptEn = "To raise work (   ), we organized the tools.",
            promptMl = "ജോലിയുടെ (   ) വർദ്ധിപ്പിക്കാൻ ഉപകരണങ്ങൾ ക്രമീകരിച്ചു.",
            optionA = "効率 (Efficiency)", optionB = "季節 (Season)", optionC = "住所 (Address)", optionD = "気温 (Temperature)",
            correctIndex = 0,
            explanationEn = "効率 (kouritsu) means efficiency.",
            explanationMl = "効率 എന്നാൽ കാര്യക്ഷമത."
        ),
        QuestionEntity(
            id = "q_n2_03", examTrack = "JLPT_N2", section = "Reading",
            promptJa = "『会議の資料は前日までにメールで共有すること。』資料はいつ送りますか。",
            promptEn = "'Share meeting materials by email by the day before.' When must you send them?",
            promptMl = "'മീറ്റിംഗ് രേഖകൾ തലേദിവസത്തിനകം ഇമെയിൽ വഴി പങ്കുവെക്കുക.' എപ്പോഴാണ് അയക്കേണ്ടത്?",
            optionA = "会議の当日 (Day of meeting)", optionB = "会議の前日まで (By the day before)", optionC = "会議のあと (After meeting)", optionD = "来月 (Next month)",
            correctIndex = 1,
            explanationEn = "前日まで means by the day before.",
            explanationMl = "前日まで എന്നാൽ തലേദിവസത്തിനകം."
        ),

        // JLPT N1 Questions (3)
        QuestionEntity(
            id = "q_n1_01", examTrack = "JLPT_N1", section = "Grammar",
            promptJa = "安全基準を（　　）行動は、いかなる理由があっても認められない。",
            promptEn = "Actions that violate safety standards cannot be permitted for any reason.",
            promptMl = "സുരക്ഷാ മാനദണ്ഡങ്ങൾ ലംഘിക്കുന്ന പ്രവൃത്തികൾ ഒരു കാരണവശാലും അനുവദിക്കില്ല.",
            optionA = "踏まえた", optionB = "逸脱した", optionC = "兼ね備えた", optionD = "網羅した",
            correctIndex = 1,
            explanationEn = "逸脱する (itsudatsu suru) means to deviate from or violate rules/standards.",
            explanationMl = "逸脱する എന്നാൽ മാനദണ്ഡങ്ങളിൽ നിന്ന് വ്യതിചലിക്കുക / ലംഘിക്കുക."
        ),
        QuestionEntity(
            id = "q_n1_02", examTrack = "JLPT_N1", section = "Vocabulary",
            promptJa = "新製品の欠陥を（　　）に防ぐ体制を整えた。",
            promptEn = "We established a system to prevent defects (   ).",
            promptMl = "പുതിയ ഉൽപ്പന്നത്തിലെ തകരാറുകൾ (   ) തടയാനുള്ള സംവിധാനം ഒരുക്കി.",
            optionA = "未然 (Beforehand)", optionB = "依然 (Still)", optionC = "偶然 (By chance)", optionD = "突然 (Suddenly)",
            correctIndex = 0,
            explanationEn = "未然に防ぐ (mizen ni fusegu) is a key N1 collocation meaning 'prevent before it occurs'.",
            explanationMl = "未然に防ぐ എന്നാൽ സംഭവിക്കുന്നതിന് മുൻപേ തടയുക."
        ),
        QuestionEntity(
            id = "q_n1_03", examTrack = "JLPT_N1", section = "Grammar",
            promptJa = "彼は現場の経験を活かして、見事に課題を解決して（　　）。",
            promptEn = "Leveraging his on-site experience, he admirably resolved the issue.",
            promptMl = "തന്റെ പ്രായോഗിക അനുഭവം ഉപയോഗിച്ച് അദ്ദേഹം പ്രശ്നം മികച്ച രീതിയിൽ പരിഹരിച്ചു.",
            optionA = "みせた", optionB = "かねた", optionC = "がちだ", optionD = "ざるを得ない",
            correctIndex = 0,
            explanationEn = "〜てみせる expresses accomplishing something impressive to demonstrate skill/resolve.",
            explanationMl = "കഴിവും നിശ്ചയദാർഢ്യവും തെളിയിച്ച് ഒരു കാര്യം മികച്ചതായി ചെയ്തുതീർക്കുന്നതിനാണ് 〜てみせる ഉപയോഗിക്കുന്നത്."
        ),

        // Grammar & Kanji Quiz Track extras (4)
        QuestionEntity(
            id = "q_gram_01", examTrack = "GRAMMAR", section = "Grammar",
            promptJa = "私（　　）エンジニアです。",
            promptEn = "I am an engineer.",
            promptMl = "ഞാൻ ഒരു എഞ്ചിനീയറാണ്.",
            optionA = "は", optionB = "を", optionC = "で", optionD = "へ",
            correctIndex = 0,
            explanationEn = "Use は to mark the sentence topic.",
            explanationMl = "വിഷയം സൂചിപ്പിക്കാൻ は ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_gram_02", examTrack = "GRAMMAR", section = "Grammar",
            promptJa = "工場では安全靴を履か（　　）なりません。",
            promptEn = "You must wear safety shoes in the factory.",
            promptMl = "ഫാക്ടറിയിൽ നിർബന്ധമായും സുരക്ഷാ ഷൂസ് ധരിക്കണം.",
            optionA = "ても", optionB = "なければ", optionC = "ないで", optionD = "たら",
            correctIndex = 1,
            explanationEn = "〜なければなりません expresses obligation ('must').",
            explanationMl = "നിർബന്ധിത നിയമത്തിന് 〜なければなりません ഉപയോഗിക്കുന്നു."
        ),
        QuestionEntity(
            id = "q_kanji_01", examTrack = "KANJI", section = "Kanji",
            promptJa = "『水曜日』は何曜日ですか。",
            promptEn = "Which day of the week is 水曜日?",
            promptMl = "『水曜日』 ഏത് ദിവസമാണ്?",
            optionA = "Monday", optionB = "Tuesday", optionC = "Wednesday", optionD = "Thursday",
            correctIndex = 2,
            explanationEn = "水 (water) -> 水曜日 is Wednesday.",
            explanationMl = "水曜日 എന്നാൽ ബുധനാഴ്ച."
        ),
        QuestionEntity(
            id = "q_kanji_02", examTrack = "KANJI", section = "Kanji",
            promptJa = "『職場』の意味はどれですか。",
            promptEn = "What does 職場 mean?",
            promptMl = "『職場』 എന്നതിന്റെ അർത്ഥം എന്താണ്?",
            optionA = "Hospital", optionB = "Workplace", optionC = "Train station", optionD = "Bookstore",
            correctIndex = 1,
            explanationEn = "職場 (shokuba) means workplace.",
            explanationMl = "職場 എന്നാൽ തൊഴിലിടം."
        )
    )
}
