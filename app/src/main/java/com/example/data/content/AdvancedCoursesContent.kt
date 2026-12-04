package com.example.data.content

data class KeigoRow(
    val meaningEn: String,
    val meaningMl: String,
    val plainJa: String,
    val politeJa: String,
    val sonkeigoJa: String,
    val kenjougoJa: String,
    val exampleJa: String,
    val exampleEn: String,
    val exampleMl: String
)

data class BusinessTemplate(
    val id: String,
    val category: String,
    val titleJa: String,
    val titleEn: String,
    val titleMl: String,
    val bodyJa: String,
    val romaji: String,
    val translationEn: String,
    val translationMl: String
)

data class FillBlankExercise(
    val id: String,
    val level: String,
    val sentenceWithBlankJa: String,
    val promptEn: String,
    val promptMl: String,
    val options: List<String>,
    val correctAnswer: String,
    val completedSentenceJa: String,
    val explanationEn: String,
    val explanationMl: String
)

object AdvancedCoursesContent {

    val keigoMatrix: List<KeigoRow> = listOf(
        KeigoRow(
            meaningEn = "Go / Come / Be",
            meaningMl = "പോകുക / വരുക / ഉണ്ടായിരിക്കുക",
            plainJa = "行く・来る・いる",
            politeJa = "行きます・来ます・います",
            sonkeigoJa = "いらっしゃる",
            kenjougoJa = "参る (まいる) / おる",
            exampleJa = "部長は会議室にいらっしゃいます。私もすぐ参ります。",
            exampleEn = "The manager is in the meeting room. I will head there right away too.",
            exampleMl = "മാനേജർ മീറ്റിംഗ് മുറിയിലുണ്ട്. ഞാനും ഉടൻ അവിടെ എത്താം."
        ),
        KeigoRow(
            meaningEn = "Say / Tell",
            meaningMl = "പറയുക",
            plainJa = "言う (いう)",
            politeJa = "言います",
            sonkeigoJa = "おっしゃる",
            kenjougoJa = "申す / 申し上げる",
            exampleJa = "先ほど社長がおっしゃった通りに対応申し上げます。",
            exampleEn = "I will handle it exactly as the president stated earlier.",
            exampleMl = "പ്രസിഡന്റ് നേരത്തെ പറഞ്ഞതുപോലെ തന്നെ ഞാൻ ചെയ്യാം."
        ),
        KeigoRow(
            meaningEn = "See / Read / Look",
            meaningMl = "കാണുക / വായിക്കുക",
            plainJa = "見る (みる)",
            politeJa = "見ます",
            sonkeigoJa = "ご覧になる",
            kenjougoJa = "拝見する (はいけんする)",
            exampleJa = "添付の資料を拝見しました。ご確認のほどご覧ください。",
            exampleEn = "I reviewed the attached document. Please take a look to confirm.",
            exampleMl = "അയച്ച രേഖ ഞാൻ പരിശോധിച്ചു. ദയവായി താങ്കളും പരിശോധിക്കുക."
        ),
        KeigoRow(
            meaningEn = "Do",
            meaningMl = "ചെയ്യുക",
            plainJa = "する",
            politeJa = "します",
            sonkeigoJa = "なさる",
            kenjougoJa = "いたす",
            exampleJa = "承知いたしました。本日中に手配いたします。",
            exampleEn = "Certainly. I will arrange it within today.",
            exampleMl = "തീർച്ചയായും മനസ്സിലായി. ഇന്ന് തന്നെ ക്രമീകരിക്കാം."
        ),
        KeigoRow(
            meaningEn = "Ask / Visit / Hear",
            meaningMl = "ചോദിക്കുക / സന്ദർശിക്കുക / കേൾക്കുക",
            plainJa = "聞く・訪問する",
            politeJa = "聞きます・訪問します",
            sonkeigoJa = "お聞きになる",
            kenjougoJa = "伺う (うかがう)",
            exampleJa = "明日午後二時に御社へ伺ってもよろしいでしょうか。",
            exampleEn = "May I visit your company tomorrow at 2:00 PM?",
            exampleMl = "നാളെ ഉച്ചയ്ക്ക് 2 മണിക്ക് താങ്കളുടെ കമ്പനിയിൽ വരട്ടെ?"
        ),
        KeigoRow(
            meaningEn = "Eat / Drink / Receive",
            meaningMl = "കഴിക്കുക / കുടിക്കുക / സ്വീകരിക്കുക",
            plainJa = "食べる・飲む・もらう",
            politeJa = "食べます・もらいます",
            sonkeigoJa = "召し上がる",
            kenjougoJa = "いただく",
            exampleJa = "温かいお茶をどうぞ召し上がってください。ありがとうございます、いただきます。",
            exampleEn = "Please enjoy this warm tea. Thank you, I humbly accept.",
            exampleMl = "ചൂടുള്ള ചായ കുടിക്കൂ. നന്ദി, ഞാൻ സ്വീകരിക്കുന്നു."
        )
    )

    val businessTemplates: List<BusinessTemplate> = listOf(
        BusinessTemplate(
            id = "bt01",
            category = "Business Email",
            titleJa = "お礼・資料送付メール",
            titleEn = "Sending Documents & Polite Thanks",
            titleMl = "രേഖകൾ അയക്കുന്ന ഔദ്യോഗിക ഇമെയിൽ",
            bodyJa = "いつも大変お世話になっております。株式会社さくら製作所のアルンでございます。先ほどの打ち合わせの資料を添付いたしますので、ご確認のほどよろしくお願いいたします。",
            romaji = "Itsumo taihen osewa ni natte orimasu. Kabushikigaisha Sakura Seisakusho no Arun de gozaimasu. Sakihodo no uchiawase no shiryou o tenpu itashimasu node, gokakunin no hodo yoroshiku onegai itashimasu.",
            translationEn = "Thank you very much for your continued support. This is Arun from Sakura Manufacturing Co., Ltd. I have attached the materials from our earlier meeting; thank you for your review.",
            translationMl = "തുടർച്ചയായ പിന്തുണയ്ക്ക് വളരെ നന്ദി. സകുറ മാനുഫാക്ചറിംഗിൽ നിന്നുള്ള അരുൺ ആണ്. നേരത്തെ നടന്ന മീറ്റിംഗിലെ രേഖകൾ ഇതിനോടൊപ്പം ചേർക്കുന്നു; ദയവായി പരിശോധിക്കുക."
        ),
        BusinessTemplate(
            id = "bt02",
            category = "Phone Etiquette",
            titleJa = "丁寧な電話応対（クッション言葉）",
            titleEn = "Polite Phone Handling & Cushion Phrases",
            titleMl = "മാന്യമായ ഫോൺ സംഭാഷണം",
            bodyJa = "お電話ありがとうございます。恐れ入りますが、ただいま担当の田中は席を外しております。戻り次第、折り返しお電話させてもよろしいでしょうか。",
            romaji = "Odenwa arigatou gozaimasu. Osoreirimasu ga, tadaima tantou no Tanaka wa seki o hazushite orimasu. Modori shidai, orikaeshi odenwa sasete mo yoroshii deshou ka.",
            translationEn = "Thank you for calling. I'm sorry to trouble you, but Tanaka (in charge) is currently away from his desk. May I have him call you back as soon as he returns?",
            translationMl = "വിളിച്ചതിന് നന്ദി. ക്ഷമിക്കണം, ചുമതലയുള്ള തനക ഇപ്പോൾ സീറ്റിലില്ല. അദ്ദേഹം തിരിച്ചെത്തിയ ഉടൻ തിരിച്ചുവിളിക്കാൻ പറയട്ടെ?"
        ),
        BusinessTemplate(
            id = "bt03",
            category = "News & Formal Style",
            titleJa = "新聞・論説の「である」体",
            titleEn = "Formal 'De Aru' News & Report Style",
            titleMl = "പത്രവാർത്തകളിലെ ഔദ്യോഗിക 'である' ശൈലി",
            bodyJa = "近年の製造現場においては、デジタル技術の導入に伴い、安全教育の徹底が一層重要となっている。持続可能な発展を実現するためには、現場の意見を踏まえた改善が不可欠である。",
            romaji = "Kinnen no seizou genba ni oite wa, dejitaru gijutsu no dounyuu ni tomonai, anzen kyouiku no tettei ga issou juuyou to natte iru. Jizoku kanou na hatten o jitsugen suru tame ni wa, genba no iken o fumaeta kaizen ga fukaketsu de aru.",
            translationEn = "In recent manufacturing sites, alongside the introduction of digital technology, thorough safety training has become ever more important. To achieve sustainable development, improvements based on on-site feedback are indispensable.",
            translationMl = "സമീപകാല നിർമ്മാണ മേഖലകളിൽ ഡിജിറ്റൽ സാങ്കേതികവിദ്യയുടെ വരവോടെ സുരക്ഷാ പരിശീലനം കൂടുതൽ പ്രധാനമായിരിക്കുന്നു. സുസ്ഥിര വികസനത്തിനായി സൈറ്റിലെ അഭിപ്രായങ്ങൾ കണക്കിലെടുത്തുള്ള മെച്ചപ്പെടുത്തലുകൾ അത്യന്താപേക്ഷിതമാണ്."
        )
    )

    val expandedReadingPassages: List<ReadingPassage> = listOf(
        ReadingPassage(
            id = "r07", level = "N3",
            titleJa = "日本のゴミ分別ルール", titleEn = "Japanese Trash Sorting Rules", titleMl = "ജപ്പാനിലെ മാലിന്യ വേർതിരിക്കൽ നിയമങ്ങൾ",
            bodyJa = "日本の多くの地域では、燃えるゴミ、燃えないゴミ、資源ゴミを曜日ごとに分けて出します。ペットボトルはラベルをはがし、中を軽く洗ってから捨てることが決められています。",
            bodyReading = "にほんのおおくのちいきでは、もえるごみ、もえないごみ、しげんごみをようびごとにわけてだします。ぺっとぼとるはらべるをはがし、なかをかるくあらってからすてることがきめられています。",
            translationEn = "In many areas of Japan, burnable trash, non-burnable trash, and recyclables are put out separately by day of the week. For PET bottles, the rule is to peel off the label and lightly rinse the inside before disposing of them.",
            translationMl = "ജപ്പാനിലെ പല പ്രദേശങ്ങളിലും കത്തിക്കാവുന്ന മാലിന്യം, കത്തിക്കാത്തവ, പുനരുപയോഗിക്കാവുന്നവ എന്നിവ ആഴ്ചയിലെ നിശ്ചിത ദിവസങ്ങളിൽ വേർതിരിച്ചു നൽകണം. പ്ലാസ്റ്റിക് കുപ്പികളുടെ ലേബൽ മാറ്റി അകം കഴുകിയ ശേഷമാണ് നിക്ഷേപിക്കേണ്ടത്.",
            keyVocab = listOf("燃えるゴミ" to "Burnable trash", "資源ゴミ" to "Recyclables", "はがす" to "Peel off"),
            questionEn = "What should you do to a PET bottle before recycling it?",
            questionMl = "പ്ലാസ്റ്റിക് കുപ്പി റീസൈക്കിൾ ചെയ്യുന്നതിന് മുമ്പ് എന്ത് ചെയ്യണം?",
            options = listOf("Put it in burnable trash", "Peel off the label and rinse inside", "Leave the cap tightly sealed with drink", "Throw it out any night"),
            correctIndex = 1
        ),
        ReadingPassage(
            id = "r08", level = "N2",
            titleJa = "ヒヤリハット報告の重要性", titleEn = "Importance of Near-Miss Reports", titleMl = "അപകടസാധ്യത റിപ്പോർട്ടിംഗിന്റെ പ്രാധാന്യം",
            bodyJa = "重大な労働災害の背後には、数多くの小さな「ヒヤリハット」が存在すると言われている。怪我に至らなかった小さな危険であっても、迅速に共有し対策を講じることで、安全な職場環境を維持できる。",
            bodyReading = "じゅうだいなろうどうさいがいのはいごには、かずおおくのちいさな「ひやりはっと」がそんざいするといわれている。けがにいたらなかったちいさなきけんであっても、じんそくにきょうゆうしたいさくをこうじることで、あんぜんなしょくばかんきょうをいじできる。",
            translationEn = "Behind every major industrial accident, it is said there are many small near-miss incidents. Even for minor hazards that did not cause injury, sharing them promptly and taking countermeasures allows us to maintain a safe workplace.",
            translationMl = "വലിയ തൊഴിലിട അപകടങ്ങൾക്ക് പിന്നിൽ നിരവധി ചെറിയ അപകടസാധ്യതകൾ ഉണ്ടാകാറുണ്ട്. പരിക്കേൽക്കാത്ത ചെറിയ അപകടസാധ്യതകൾ പോലും വേഗത്തിൽ പങ്കുവയ്ക്കുകയും നടപടിയെടുക്കുകയും ചെയ്താൽ സുരക്ഷിത തൊഴിലിടം നിലനിർത്താം.",
            keyVocab = listOf("労働災害" to "Industrial accident", "迅速に" to "Promptly", "対策を講じる" to "Take countermeasures"),
            questionEn = "Why should even minor near-misses without injury be shared?",
            questionMl = "പരിക്കേൽക്കാത്ത ചെറിയ അപകടസാധ്യതകൾ പോലും എന്തുകൊണ്ട് പങ്കുവയ്ക്കണം?",
            options = listOf("To maintain a safe workplace and prevent major accidents", "To increase overtime hours", "To replace safety gear", "To delay delivery schedules"),
            correctIndex = 0
        ),
        ReadingPassage(
            id = "r09", level = "N1",
            titleJa = "多文化共生と職場コミュニケーション", titleEn = "Multicultural Teamwork in Japan", titleMl = "ബഹുസാംസ്കാരിക തൊഴിലിട ആശയവിനിമയം",
            bodyJa = "人手不足の深刻化に伴い、日本の多様な産業で外国人材の活躍が不可欠となっている。文化や言語の差異を単なる障壁と捉えるのではなく、互いの価値観を尊重し明確な表現を心がけることこそが、組織全体の革新を促す原動力となる。",
            bodyReading = "ひとでぶそくのしんこくかにともない、にほんのたようなさんぎょうでがいこくじんざいのかつやくがふかけつとなっている。ぶんかやげんごのさいをたんなるしょうへきととらえるのではなく、たがいのかちかんをそんちょうしめいかくなひょうげんをこころがけることこそが、そしきぜんたいのかくしんをうながすげんどうりょくとなる。",
            translationEn = "As labor shortages deepen, international talent has become indispensable across diverse Japanese industries. Rather than viewing cultural and linguistic differences merely as barriers, respecting mutual values and striving for clear expression becomes the driving force for organization-wide innovation.",
            translationMl = "തൊഴിലാളി ക്ഷാമം രൂക്ഷമാകുന്നതിനോടൊപ്പം ജപ്പാനിലെ വിവിധ വ്യവസായങ്ങളിൽ വിദേശ പ്രതിഭകളുടെ പങ്ക് അനിവാര്യമായിരിക്കുന്നു. സാംസ്കാരിക-ഭാഷാ വ്യത്യാസങ്ങളെ തടസ്സമായി കാണാതെ പരസ്പര ബഹുമാനവും വ്യക്തമായ ആശയവിനിമയവും പുലർത്തുന്നത് സ്ഥാപനത്തിന്റെ നവീകരണത്തിന് ശക്തി നൽകുന്നു.",
            keyVocab = listOf("不可欠" to "Indispensable", "障壁" to "Barrier", "原動力" to "Driving force"),
            questionEn = "According to the passage, what drives organization-wide innovation?",
            questionMl = "ലേഖനപ്രകാരം സ്ഥാപനത്തിന്റെ നവീകരണത്തിന് പ്രേരകമാകുന്നത് എന്താണ്?",
            options = listOf("Avoiding international hiring", "Respecting mutual values and clear communication", "Using only ambiguous expressions", "Reducing training time"),
            correctIndex = 1
        )
    )

    val expandedListeningExercises: List<ListeningExercise> = listOf(
        ListeningExercise(
            id = "l07", level = "N3",
            titleEn = "Meeting Schedule Change", titleMl = "മീറ്റിംഗ് സമയ മാറ്റം",
            audioScriptJa = "すみません、明日の品質会議ですが、午前十時から午後二時に変更になりました。会議室は三階のB室です。",
            romaji = "Sumimasen, ashita no hinshitsu kaigi desu ga, gozen juuji kara gogo niji ni henkou ni narimashita. Kaigishitsu wa sangai no B-shitsu desu.",
            translationEn = "Excuse me, regarding tomorrow's quality meeting, it has been changed from 10:00 AM to 2:00 PM. The room is 3rd floor Room B.",
            translationMl = "ക്ഷമിക്കണം, നാളത്തെ ക്വാളിറ്റി മീറ്റിംഗ് രാവിലെ 10-ൽ നിന്ന് ഉച്ചയ്ക്ക് 2 മണിയിലേക്ക് മാറ്റിയിരിക്കുന്നു. മൂന്നാം നിലയിലെ B മുറിയാണ്.",
            questionEn = "When and where will tomorrow's quality meeting be held?",
            questionMl = "നാളത്തെ ക്വാളിറ്റി മീറ്റിംഗ് എപ്പോൾ, എവിടെയാണ് നടക്കുന്നത്?",
            options = listOf("10:00 AM, 3F Room B", "2:00 PM, 3F Room B", "2:00 PM, 2F Room A", "10:00 AM, 1F Lobby"),
            correctIndex = 1
        ),
        ListeningExercise(
            id = "l08", level = "N2",
            titleEn = "Client Document Confirmation", titleMl = "ക്ലയന്റ് രേഖ സ്ഥിരീകരണം",
            audioScriptJa = "お送りいただいた見積書を拝見いたしました。内容に問題ございませんので、来週月曜日に正式にご契約をお願いしたく存じます。",
            romaji = "Ookuri itadaita mitsumorisho o haiken itashimashita. Naiyou ni mondai gozaimasen node, raishuu getsuyoubi ni seishiki ni gokeiyaku o onegai shitaku zonjimasu.",
            translationEn = "I have reviewed the quotation you sent. Since there are no issues with the contents, we would like to formally sign the contract next Monday.",
            translationMl = "താങ്കൾ അയച്ച ക്വട്ടേഷൻ ഞാൻ പരിശോധിച്ചു. ഉള്ളടക്കത്തിൽ പ്രശ്നങ്ങളൊന്നുമില്ലാത്തതിനാൽ അടുത്ത തിങ്കളാഴ്ച ഔദ്യോഗികമായി കരാർ ഒപ്പിടാൻ ആഗ്രഹിക്കുന്നു.",
            questionEn = "What is planned for next Monday?",
            questionMl = "അടുത്ത തിങ്കളാഴ്ച എന്താണ് തീരുമാനിച്ചിരിക്കുന്നത്?",
            options = listOf("Revising the quotation", "Canceling the project", "Formally signing the contract", "Touring the warehouse"),
            correctIndex = 2
        ),
        ListeningExercise(
            id = "l09", level = "N1",
            titleEn = "Typhoon Operational Notice", titleMl = "കൊടുങ്കാറ്റ് പ്രവർത്തന അറിയിപ്പ്",
            audioScriptJa = "大型台風の接近に伴い、明日の午前中は公共交通機関の運休が予想されます。従業員の安全を最優先とし、始業時間を正午に繰り下げることといたしました。",
            romaji = "Oogata taifuu no sekkin ni tomonai, ashita no gozenchuu wa koukyou koutsuu kikan no unkyuu ga yosou saremasu. Juugyouin no anzen o saiyuusen to shi, shigyou jikan o shougo ni kurisageru koto to itashimashita.",
            translationEn = "Due to the approaching major typhoon, public transit suspensions are expected tomorrow morning. Giving top priority to employee safety, we have decided to push back the start of work to noon.",
            translationMl = "വലിയ കൊടുങ്കാറ്റ് അടുക്കുന്നതിനാൽ നാളെ രാവിലെ പൊതുഗതാഗതം തടസ്സപ്പെടാൻ സാധ്യതയുണ്ട്. ജീവനക്കാരുടെ സുരക്ഷയ്ക്ക് മുൻഗണന നൽകി ജോലി തുടങ്ങുന്ന സമയം ഉച്ചയ്ക്ക് 12 മണിയിലേക്ക് മാറ്റിയിരിക്കുന്നു.",
            questionEn = "What time will work start tomorrow?",
            questionMl = "നാളെ എത്ര മണിക്കാണ് ജോലി തുടങ്ങുന്നത്?",
            options = listOf("8:00 AM", "9:00 AM", "12:00 PM (Noon)", "Closed all week"),
            correctIndex = 2
        )
    )

    val expandedWritingExercises: List<WritingExercise> = listOf(
        WritingExercise(
            id = "we07", level = "N4",
            promptEn = "Build: 'Please copy the documents before the meeting.'",
            promptMl = "നിർമ്മിക്കുക: 'മീറ്റിംഗിന് മുമ്പ് രേഖകൾ കോപ്പി ചെയ്തുവയ്ക്കുക.'",
            expectedSentenceJa = "会議の前に資料をコピーしておきます",
            tiles = listOf("コピーしておきます", "会議の前に", "を", "資料"),
            hintRomaji = "Kaigi no mae ni shiryou o kopii shite okimasu"
        ),
        WritingExercise(
            id = "we08", level = "N3",
            promptEn = "Build: 'Thanks to my teacher, I passed.'",
            promptMl = "നിർമ്മിക്കുക: 'അധ്യാപകന്റെ സഹായം കാരണം ഞാൻ ജയിച്ചു.'",
            expectedSentenceJa = "先生のおかげで合格できました",
            tiles = listOf("合格できました", "のおかげで", "先生"),
            hintRomaji = "Sensei no okage de goukaku dekimashita"
        ),
        WritingExercise(
            id = "we09", level = "N2",
            promptEn = "Build: 'We will inspect based on the manual.'",
            promptMl = "നിർമ്മിക്കുക: 'മാനുവലിനെ അടിസ്ഥാനമാക്കി പരിശോധന നടത്തും.'",
            expectedSentenceJa = "マニュアルに基づいて点検を実施します",
            tiles = listOf("点検を実施します", "マニュアル", "に基づいて"),
            hintRomaji = "Manyuaru ni motozuite tenken o jisshi shimasu"
        ),
        WritingExercise(
            id = "we10", level = "N1",
            promptEn = "Build: 'We will revise the plan taking feedback into account.'",
            promptMl = "നിർമ്മിക്കുക: 'അഭിപ്രായങ്ങൾ കണക്കിലെടുത്ത് പദ്ധതി പരിഷ്കരിക്കും.'",
            expectedSentenceJa = "意見を踏まえて計画を見直します",
            tiles = listOf("を見直します", "計画", "意見", "を踏まえて"),
            hintRomaji = "Iken o fumaete keikaku o minaoshimasu"
        )
    )

    val fillInTheBlankExercises: List<FillBlankExercise> = listOf(
        FillBlankExercise(
            id = "fb01", level = "N5",
            sentenceWithBlankJa = "毎日バス（　　）会社へ行きます。",
            promptEn = "Choose the particle meaning 'by (means of transport)'.",
            promptMl = "'ബസ്സിൽ (യാത്രാമാർഗ്ഗം)' എന്ന് സൂചിപ്പിക്കുന്ന ശരിയായ പദം തിരഞ്ഞെടുക്കുക.",
            options = listOf("で", "に", "を", "が"),
            correctAnswer = "で",
            completedSentenceJa = "毎日バスで会社へ行きます。",
            explanationEn = "Particle で indicates the means of transportation (バスで = by bus).",
            explanationMl = "യാത്രാമാർഗ്ഗം സൂചിപ്പിക്കാൻ で ഉപയോഗിക്കുന്നു (バスで = ബസ്സിൽ)."
        ),
        FillBlankExercise(
            id = "fb02", level = "N4",
            sentenceWithBlankJa = "毎日練習して、漢字が読める（　　）。",
            promptEn = "Express 'became able to read Kanji'.",
            promptMl = "'കാഞ്ചി വായിക്കാൻ കഴിയുന്ന നിലയിലെത്തി' എന്ന് പൂർത്തിയാക്കുക.",
            options = listOf("ようになりました", "ことにしました", "つもりでした", "はずです"),
            correctAnswer = "ようになりました",
            completedSentenceJa = "毎日練習して、漢字が読めるようになりました。",
            explanationEn = "Potential verb + ようになりました shows a newly gained ability.",
            explanationMl = "പുതിയ കഴിവ് നേടിയ മാറ്റത്തിന് ようになりました ഉപയോഗിക്കുന്നു."
        ),
        FillBlankExercise(
            id = "fb03", level = "N3",
            sentenceWithBlankJa = "忘れない（　　）メモを取っておきます。",
            promptEn = "Express 'before I forget / while I haven't forgotten'.",
            promptMl = "'മറക്കുന്നതിന് മുമ്പ് തന്നെ' എന്ന് പൂർത്തിയാക്കുക.",
            options = listOf("うちに", "せいで", "たびに", "わりに"),
            correctAnswer = "うちに",
            completedSentenceJa = "忘れないうちにメモを取っておきます。",
            explanationEn = "〜ないうちに means 'before ~ happens'.",
            explanationMl = "ഒരു കാര്യം സംഭവിക്കുന്നതിന് മുമ്പ് തന്നെ എന്ന് പറയാൻ 〜ないうちに ഉപയോഗിക്കുന്നു."
        ),
        FillBlankExercise(
            id = "fb04", level = "N2",
            sentenceWithBlankJa = "準備が整い（　　）、すぐにご連絡いたします。",
            promptEn = "Express 'as soon as preparations are ready'.",
            promptMl = "'തയ്യാറെടുപ്പുകൾ പൂർത്തിയായ ഉടൻ' എന്ന് പൂർത്തിയാക്കുക.",
            options = listOf("次第", "ながら", "ばかり", "どころか"),
            correctAnswer = "次第",
            completedSentenceJa = "準備が整い次第、すぐにご連絡いたします。",
            explanationEn = "Verb ます-stem + 次第 is the polite business expression for 'as soon as'.",
            explanationMl = "ബിസിനസ് ജാപ്പനീസിൽ 'ഉടൻ തന്നെ' എന്ന് പറയാൻ 次第 ഉപയോഗിക്കുന്നു."
        ),
        FillBlankExercise(
            id = "fb05", level = "N1",
            sentenceWithBlankJa = "部品不足により、生産計画の変更（　　）。",
            promptEn = "Express formal N1 'was forced to change the production plan'.",
            promptMl = "'ഉൽപ്പാദന പദ്ധതി മാറ്റാൻ നിർബന്ധിതമായി' (N1) എന്ന് പൂർത്തിയാക്കുക.",
            options = listOf("を余儀なくされた", "に先立った", "の極みだ", "極まりない"),
            correctAnswer = "を余儀なくされた",
            completedSentenceJa = "部品不足により、生産計画の変更を余儀なくされた。",
            explanationEn = "Noun + を余儀なくされる means 'be compelled/forced to ~' in formal reports.",
            explanationMl = "സാഹചര്യം കാരണം നിർബന്ധിതമാകാൻ を余儀なくされた ഉപയോഗിക്കുന്നു."
        )
    )
}
