package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.core.i18n.LocalizedStrings
import com.example.ui.screens.AdvancedCoursesScreen
import com.example.ui.screens.ExamsScreen
import com.example.ui.screens.GrammarAcademyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KanaAcademyScreen
import com.example.ui.screens.KanjiAcademyScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RomajiAcademyScreen
import com.example.ui.screens.VocabularyAcademyScreen
import com.example.ui.screens.WorkplaceAcademyScreen
import com.example.ui.theme.NihongoAcademyTheme
import com.example.ui.viewmodel.MainViewModel

object Routes {
    const val HOME = "home"
    const val LEARN = "learn"
    const val PRACTICE = "practice"
    const val EXAMS = "exams"
    const val PROFILE = "profile"
    const val KANA = "kana"
    const val VOCABULARY = "vocabulary"
    const val KANJI = "kanji"
    const val GRAMMAR = "grammar"
    const val WORKPLACE = "workplace"
    const val ROMAJI = "romaji"
    const val ADVANCED = "advanced"
}

private data class TopTabItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun NihongoAcademyRoot(viewModel: MainViewModel) {
    val context = LocalContext.current
    val isSeeded by viewModel.isSeeded.collectAsStateWithLifecycle()
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val ttsStatus by viewModel.ttsStatus.collectAsStateWithLifecycle()
    val summary by viewModel.dashboardSummary.collectAsStateWithLifecycle()
    val lessons by viewModel.lessons.collectAsStateWithLifecycle()
    val vocabulary by viewModel.vocabulary.collectAsStateWithLifecycle()
    val kanji by viewModel.kanji.collectAsStateWithLifecycle()
    val grammar by viewModel.grammar.collectAsStateWithLifecycle()
    val questions by viewModel.questions.collectAsStateWithLifecycle()
    val quizResults by viewModel.quizResults.collectAsStateWithLifecycle()
    val progress by viewModel.learningProgress.collectAsStateWithLifecycle()
    val flashcards by viewModel.flashcards.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val achievements by viewModel.achievements.collectAsStateWithLifecycle()
    val importBatches by viewModel.importBatches.collectAsStateWithLifecycle()

    val strings = remember(settings.language) { LocalizedStrings.forLanguage(settings.language) }
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Routes.HOME
    var practiceInitialTab by remember { mutableIntStateOf(0) }

    val topTabs = remember(strings) {
        listOf(
            TopTabItem(Routes.HOME, strings.navHome, Icons.Filled.Home, Icons.Outlined.Home),
            TopTabItem(Routes.LEARN, strings.navLearn, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
            TopTabItem(Routes.PRACTICE, strings.navPractice, Icons.Filled.Psychology, Icons.Outlined.Psychology),
            TopTabItem(Routes.EXAMS, strings.navExams, Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium),
            TopTabItem(Routes.PROFILE, strings.navProfile, Icons.Filled.Person, Icons.Outlined.Person)
        )
    }

    val topLevelRoutes = remember { setOf(Routes.HOME, Routes.LEARN, Routes.PRACTICE, Routes.EXAMS, Routes.PROFILE) }
    val showTopNav = currentRoute in topLevelRoutes

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openModuleByKey(moduleType: String) {
        viewModel.setLastModule(moduleType)
        when (moduleType.uppercase()) {
            "KANA" -> navController.navigate(Routes.KANA)
            "ROMAJI" -> navController.navigate(Routes.ROMAJI)
            "VOCABULARY" -> navController.navigate(Routes.VOCABULARY)
            "KANJI" -> navController.navigate(Routes.KANJI)
            "GRAMMAR" -> navController.navigate(Routes.GRAMMAR)
            "WORKPLACE" -> navController.navigate(Routes.WORKPLACE)
            "ADVANCED" -> navController.navigate(Routes.ADVANCED)
            "EXAMS" -> navigateTopTab(Routes.EXAMS)
            else -> navController.navigate(Routes.KANA)
        }
    }

    NihongoAcademyTheme(themeMode = settings.themeMode) {
        if (!isSeeded) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
            return@NihongoAcademyTheme
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    if (showTopNav && !useNavigationRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 4.dp
                        ) {
                            topTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    modifier = Modifier.testTag("nav_${tab.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showTopNav && useNavigationRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            topTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("nav_${tab.route}")
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 840.dp)
                        ) {
                            NavHost(
                                navController = navController,
                                startDestination = Routes.HOME
                            ) {
                                composable(Routes.HOME) {
                                    HomeScreen(
                                        summary = summary,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onLanguageSelected = { viewModel.setLanguage(it) },
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onContinueLearning = { openModuleByKey(settings.lastModule) },
                                        onOpenLessonModule = { openModuleByKey(it) },
                                        onOpenRevision = {
                                            practiceInitialTab = 0
                                            navigateTopTab(Routes.PRACTICE)
                                        },
                                        onOpenExams = { navigateTopTab(Routes.EXAMS) },
                                        onOpenWorkplace = { openModuleByKey("WORKPLACE") }
                                    )
                                }

                                composable(Routes.LEARN) {
                                    LearnScreen(
                                        lessons = lessons,
                                        progress = progress,
                                        vocabCount = vocabulary.size,
                                        kanjiCount = kanji.size,
                                        grammarCount = grammar.size,
                                        language = settings.language,
                                        strings = strings,
                                        onOpenKana = { openModuleByKey("KANA") },
                                        onOpenRomaji = { openModuleByKey("ROMAJI") },
                                        onOpenVocabulary = { openModuleByKey("VOCABULARY") },
                                        onOpenKanji = { openModuleByKey("KANJI") },
                                        onOpenGrammar = { openModuleByKey("GRAMMAR") },
                                        onOpenWorkplace = { openModuleByKey("WORKPLACE") },
                                        onOpenAdvanced = { openModuleByKey("ADVANCED") },
                                        onOpenLessonModule = { openModuleByKey(it) }
                                    )
                                }

                                composable(Routes.PRACTICE) {
                                    PracticeScreen(
                                        initialTab = practiceInitialTab,
                                        vocabulary = vocabulary,
                                        flashcards = flashcards,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onReviewCard = { id, q -> viewModel.recordFlashcardReview(id, q) },
                                        onPracticeAwarded = { xp -> viewModel.recordPracticeActivity(xp) }
                                    )
                                }

                                composable(Routes.EXAMS) {
                                    ExamsScreen(
                                        allQuestions = questions,
                                        quizResults = quizResults,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onExamCompleted = { type, lvl, score, total, duration ->
                                            viewModel.recordQuizResult(type, lvl, score, total, duration)
                                        }
                                    )
                                }

                                composable(Routes.PROFILE) {
                                    ProfileScreen(
                                        summary = summary,
                                        achievements = achievements,
                                        settings = settings,
                                        strings = strings,
                                        onSelectLanguage = { viewModel.setLanguage(it) },
                                        onSelectTheme = { viewModel.setThemeMode(it) },
                                        onSelectDailyGoal = { viewModel.setDailyGoalMinutes(it) },
                                        onSelectAudioSpeed = { viewModel.setAudioSpeed(it) },
                                        onToggleSound = { viewModel.setSoundEffects(it) },
                                        onToggleReminders = { enabled -> viewModel.setRemindersEnabled(context, enabled) },
                                        onResetProgress = { viewModel.resetProgress() },
                                        importBatches = importBatches,
                                        totalKanjiCount = kanji.size,
                                        totalVocabCount = vocabulary.size,
                                        totalGrammarCount = grammar.size,
                                        totalLessonCount = lessons.size,
                                        onRetryPendingBatches = { viewModel.retryPendingCurriculumBatches() }
                                    )
                                }

                                composable(Routes.KANA) {
                                    KanaAcademyScreen(
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onQuizCompleted = { score, total, elapsed, script ->
                                            viewModel.recordQuizResult("Kana Quiz", script, score, total, elapsed)
                                        },
                                        onWritingPracticed = { viewModel.recordPracticeActivity(2, 1) },
                                        onCompleteKanaLesson = { id -> viewModel.completeLesson(id, "KANA") },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.VOCABULARY) {
                                    VocabularyAcademyScreen(
                                        vocabulary = vocabulary,
                                        flashcards = flashcards,
                                        favorites = favorites,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onToggleFavorite = { id -> viewModel.toggleFavorite(id, "VOCAB") },
                                        onReviewCard = { id, q -> viewModel.recordFlashcardReview(id, q) },
                                        onQuizCompleted = { score, total, elapsed ->
                                            viewModel.recordQuizResult("Vocabulary Quiz", "N5-N3", score, total, elapsed)
                                        },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.KANJI) {
                                    KanjiAcademyScreen(
                                        kanjiList = kanji,
                                        favorites = favorites,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onToggleFavorite = { id -> viewModel.toggleFavorite(id, "KANJI") },
                                        onWritingPracticed = { viewModel.recordPracticeActivity(2, 1) },
                                        onQuizCompleted = { score, total, elapsed ->
                                            viewModel.recordQuizResult("Kanji Quiz", "N5-N1", score, total, elapsed)
                                        },
                                        onCompleteLesson = { lessonId -> viewModel.completeLesson(lessonId, "KANJI") },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.GRAMMAR) {
                                    GrammarAcademyScreen(
                                        grammarList = grammar,
                                        grammarQuestions = questions,
                                        progress = progress,
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onCompleteGrammarLesson = { gid ->
                                            viewModel.completeLesson("grammar_$gid", "GRAMMAR", 25)
                                            viewModel.completeLesson("les_gram_1", "GRAMMAR", 0)
                                        },
                                        onQuizCompleted = { score, total, elapsed ->
                                            viewModel.recordQuizResult("Grammar Quiz", "N5-N1", score, total, elapsed)
                                        },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.WORKPLACE) {
                                    WorkplaceAcademyScreen(
                                        workplaceVocab = vocabulary.filter { it.isWorkplace },
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onCompleteWorkplaceLesson = { viewModel.completeLesson("les_work_1", "WORKPLACE") },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.ROMAJI) {
                                    RomajiAcademyScreen(
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onQuizCompleted = { score, total, elapsed ->
                                            viewModel.recordQuizResult("Romaji Quiz", "A-Z", score, total, elapsed)
                                        },
                                        onCompleteLesson = { viewModel.completeLesson("les_romaji_1", "ROMAJI") },
                                        onBack = { navController.popBackStack() }
                                    )
                                }

                                composable(Routes.ADVANCED) {
                                    AdvancedCoursesScreen(
                                        language = settings.language,
                                        strings = strings,
                                        ttsStatus = ttsStatus,
                                        onSpeak = { text, slow -> viewModel.speakJapanese(text, slow) },
                                        onCompleteKeigoCourse = { viewModel.completeLesson("les_adv_keigo", "ADVANCED") },
                                        onCompleteNewsCourse = { viewModel.completeLesson("les_adv_news", "ADVANCED") },
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
