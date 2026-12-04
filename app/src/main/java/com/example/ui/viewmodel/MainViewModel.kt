package com.example.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.audio.JapaneseAudioManager
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.ThemeMode
import com.example.core.prefs.PreferencesManager
import com.example.core.prefs.UserSettings
import com.example.core.reminders.ReminderScheduler
import com.example.data.local.AchievementEntity
import com.example.data.local.ContentImportBatchEntity
import com.example.data.local.DailyGoalEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.GrammarEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.LessonEntity
import com.example.data.local.QuestionEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserProfileEntity
import com.example.data.local.VocabularyEntity
import com.example.data.repository.NihongoRepository
import com.example.domain.ReviewQuality
import com.example.domain.SpacedRepetitionEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardSummary(
    val profile: UserProfileEntity = UserProfileEntity(),
    val wordsLearnedCount: Int = 0,
    val lessonsCompletedCount: Int = 0,
    val dueCardsCount: Int = 0,
    val difficultCardsCount: Int = 0,
    val todayGoal: DailyGoalEntity = DailyGoalEntity(epochDay = System.currentTimeMillis() / 86_400_000L),
    val weeklyGoals: List<DailyGoalEntity> = emptyList(),
    val nextLesson: LessonEntity? = null,
    val dailyWord: VocabularyEntity? = null
)

class MainViewModel(
    private val repository: NihongoRepository,
    private val preferencesManager: PreferencesManager,
    private val audioManager: JapaneseAudioManager
) : ViewModel() {

    private val _isSeeded = MutableStateFlow(false)
    val isSeeded: StateFlow<Boolean> = _isSeeded.asStateFlow()

    val settings: StateFlow<UserSettings> = preferencesManager.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserSettings())

    val ttsStatus: StateFlow<TtsStatus> = audioManager.status
    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking

    val userProfile: StateFlow<UserProfileEntity> = repository.userProfile
        .map { it ?: UserProfileEntity() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfileEntity())

    val lessons: StateFlow<List<LessonEntity>> = repository.lessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val vocabulary: StateFlow<List<VocabularyEntity>> = repository.vocabulary
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val kanji: StateFlow<List<KanjiEntity>> = repository.kanji
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val grammar: StateFlow<List<GrammarEntity>> = repository.grammar
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val questions: StateFlow<List<QuestionEntity>> = repository.questions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizResults: StateFlow<List<QuizResultEntity>> = repository.quizResults
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val learningProgress: StateFlow<List<LearningProgressEntity>> = repository.learningProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val flashcards: StateFlow<List<FlashcardEntity>> = repository.flashcards
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites: StateFlow<List<FavoriteEntity>> = repository.favorites
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val achievements: StateFlow<List<AchievementEntity>> = repository.achievements
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentDailyGoals: StateFlow<List<DailyGoalEntity>> = repository.recentDailyGoals
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val importBatches: StateFlow<List<ContentImportBatchEntity>> = repository.importBatches
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dashboardSummary: StateFlow<DashboardSummary> = combine(
        userProfile,
        lessons,
        vocabulary,
        learningProgress,
        flashcards,
        recentDailyGoals
    ) { values ->
        val profile = values[0] as UserProfileEntity
        @Suppress("UNCHECKED_CAST")
        val lessonList = values[1] as List<LessonEntity>
        @Suppress("UNCHECKED_CAST")
        val vocabList = values[2] as List<VocabularyEntity>
        @Suppress("UNCHECKED_CAST")
        val progressList = values[3] as List<LearningProgressEntity>
        @Suppress("UNCHECKED_CAST")
        val cardList = values[4] as List<FlashcardEntity>
        @Suppress("UNCHECKED_CAST")
        val dailyList = values[5] as List<DailyGoalEntity>

        val now = System.currentTimeMillis()
        val todayDay = now / 86_400_000L
        val completedKeys = progressList.filter { it.isCompleted }.map { it.itemKey }.toSet()
        val wordsLearned = cardList.count { it.correctCount > 0 }
        val lessonsDone = progressList.count { it.isCompleted && it.itemType != "VOCAB" }
        val dueQueue = SpacedRepetitionEngine.prioritizeRevisionQueue(cardList, now)
        val difficultCount = cardList.count { it.isDifficult }

        val dailyMap = dailyList.associateBy { it.epochDay }
        val last7Days = (6 downTo 0).map { offset ->
            val day = todayDay - offset
            dailyMap[day] ?: DailyGoalEntity(epochDay = day)
        }
        val todayGoal = dailyMap[todayDay] ?: DailyGoalEntity(epochDay = todayDay)
        val nextLesson = lessonList.firstOrNull { !completedKeys.contains(it.id) } ?: lessonList.firstOrNull()
        val dailyWord = if (vocabList.isNotEmpty()) {
            vocabList[(todayDay % vocabList.size).toInt().coerceIn(0, vocabList.lastIndex)]
        } else null

        DashboardSummary(
            profile = profile,
            wordsLearnedCount = wordsLearned,
            lessonsCompletedCount = lessonsDone,
            dueCardsCount = dueQueue.size,
            difficultCardsCount = difficultCount,
            todayGoal = todayGoal,
            weeklyGoals = last7Days,
            nextLesson = nextLesson,
            dailyWord = dailyWord
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DashboardSummary())

    init {
        viewModelScope.launch {
            repository.seedDatabaseIfNeeded()
            _isSeeded.value = true
        }
    }

    fun speakJapanese(text: String, slow: Boolean = false) {
        val rate = if (slow) 0.65f else settings.value.audioSpeed
        audioManager.speak(text, rate)
    }

    fun stopSpeaking() {
        audioManager.stop()
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { preferencesManager.setLanguage(language) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { preferencesManager.setThemeMode(mode) }
    }

    fun setDailyGoalMinutes(minutes: Int) {
        viewModelScope.launch {
            preferencesManager.setDailyGoalMinutes(minutes)
            repository.updateDailyGoalMinutes(minutes)
        }
    }

    fun setAudioSpeed(speed: Float) {
        viewModelScope.launch { preferencesManager.setAudioSpeed(speed) }
    }

    fun setSoundEffects(enabled: Boolean) {
        viewModelScope.launch { preferencesManager.setSoundEffectsEnabled(enabled) }
    }

    fun setRemindersEnabled(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setRemindersEnabled(enabled)
            ReminderScheduler.setDailyReminderEnabled(context, enabled)
        }
    }

    fun setLastModule(module: String) {
        viewModelScope.launch { preferencesManager.setLastModule(module) }
    }

    fun toggleFavorite(itemKey: String, itemType: String) {
        viewModelScope.launch { repository.toggleFavorite(itemKey, itemType) }
    }

    fun recordFlashcardReview(vocabId: String, quality: ReviewQuality) {
        viewModelScope.launch { repository.recordFlashcardReview(vocabId, quality) }
    }

    fun completeLesson(lessonKey: String, itemType: String, xpReward: Int = 25) {
        viewModelScope.launch { repository.completeLesson(lessonKey, itemType, xpReward) }
    }

    fun recordPracticeActivity(xpReward: Int = 10, minutesAdded: Int = 2) {
        viewModelScope.launch { repository.recordPracticeActivity(xpReward, minutesAdded) }
    }

    fun recordQuizResult(
        examType: String,
        level: String,
        score: Int,
        totalQuestions: Int,
        durationSeconds: Int,
        onSaved: (Int) -> Unit = {}
    ) {
        viewModelScope.launch {
            val xp = repository.recordQuizResult(
                examType = examType,
                level = level,
                score = score,
                totalQuestions = totalQuestions,
                durationSeconds = durationSeconds
            )
            onSaved(xp)
        }
    }

    fun resetProgress() {
        viewModelScope.launch { repository.resetUserProgress() }
    }

    fun retryPendingCurriculumBatches() {
        viewModelScope.launch { repository.retryPendingCurriculumBatches() }
    }

    class Factory(
        private val repository: NihongoRepository,
        private val preferencesManager: PreferencesManager,
        private val audioManager: JapaneseAudioManager
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, preferencesManager, audioManager) as T
        }
    }
}
