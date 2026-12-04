package com.example.data.repository

import com.example.data.content.GrammarContent
import com.example.data.content.KanjiContent
import com.example.data.content.ReadingListeningWorkplaceContent
import com.example.data.content.VocabularyContent
import com.example.data.importer.BatchImportSummary
import com.example.data.importer.ContentBatchImporter
import com.example.data.local.AchievementEntity
import com.example.data.local.ContentImportBatchEntity
import com.example.data.local.DailyGoalEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.GrammarEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.LessonEntity
import com.example.data.local.NihongoDao
import com.example.data.local.QuestionEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.ReviewHistoryEntity
import com.example.data.local.UserProfileEntity
import com.example.data.local.VocabularyEntity
import com.example.domain.GamificationEngine
import com.example.domain.ReviewQuality
import com.example.domain.SpacedRepetitionEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class NihongoRepository(
    private val dao: NihongoDao,
    private val batchImporter: ContentBatchImporter? = null
) {
    val userProfile: Flow<UserProfileEntity?> = dao.observeUserProfile()
    val lessons: Flow<List<LessonEntity>> = dao.observeLessons()
    val vocabulary: Flow<List<VocabularyEntity>> = dao.observeVocabulary()
    val kanji: Flow<List<KanjiEntity>> = dao.observeKanji()
    val grammar: Flow<List<GrammarEntity>> = dao.observeGrammar()
    val questions: Flow<List<QuestionEntity>> = dao.observeAllQuestions()
    val quizResults: Flow<List<QuizResultEntity>> = dao.observeQuizResults()
    val learningProgress: Flow<List<LearningProgressEntity>> = dao.observeLearningProgress()
    val flashcards: Flow<List<FlashcardEntity>> = dao.observeFlashcards()
    val favorites: Flow<List<FavoriteEntity>> = dao.observeFavorites()
    val recentDailyGoals: Flow<List<DailyGoalEntity>> = dao.observeRecentDailyGoals()
    val achievements: Flow<List<AchievementEntity>> = dao.observeAchievements()
    val importBatches: Flow<List<ContentImportBatchEntity>> = dao.observeImportBatches()

    suspend fun seedDatabaseIfNeeded(): BatchImportSummary? {
        if (dao.getUserProfileOnce() == null) {
            dao.upsertUserProfile(UserProfileEntity())
        }
        // Additive-only baseline seeding: never overwrites existing user or v1 content records
        if (dao.countVocabulary() == 0) {
            dao.insertVocabularyIgnore(VocabularyContent.initialVocabulary)
            dao.insertFlashcardsIgnore(
                VocabularyContent.initialVocabulary.map { FlashcardEntity(vocabId = it.id) }
            )
        }
        if (dao.countLessons() == 0) {
            dao.insertLessonsIgnore(ReadingListeningWorkplaceContent.initialLessons)
            dao.insertKanjiIgnore(KanjiContent.initialKanji)
            dao.insertGrammarIgnore(GrammarContent.initialGrammar)
            dao.insertQuestionsIgnore(ReadingListeningWorkplaceContent.initialQuestions)
            dao.insertAchievementsIgnore(ReadingListeningWorkplaceContent.initialAchievements)
        }
        return batchImporter?.importAllPendingBatches(forceRetryFailed = true)
    }

    suspend fun retryPendingCurriculumBatches(): BatchImportSummary? {
        return batchImporter?.importAllPendingBatches(forceRetryFailed = true)
    }

    suspend fun recordFlashcardReview(
        vocabId: String,
        quality: ReviewQuality,
        nowMillis: Long = System.currentTimeMillis()
    ) {
        val current = dao.getFlashcardOnce(vocabId) ?: FlashcardEntity(vocabId = vocabId)
        val updated = SpacedRepetitionEngine.calculateNextReview(current, quality, nowMillis)
        dao.upsertFlashcard(updated)
        dao.insertReviewHistory(
            ReviewHistoryEntity(
                itemKey = vocabId,
                itemType = "VOCAB",
                wasCorrect = quality.score >= 3,
                qualityRating = quality.score,
                reviewedAt = nowMillis
            )
        )
        val mastery = when {
            SpacedRepetitionEngine.isMastered(updated) -> 100
            updated.correctCount > 0 -> (updated.repetitions * 35).coerceIn(20, 85)
            else -> 10
        }
        dao.upsertProgress(
            LearningProgressEntity(
                itemKey = "vocab_$vocabId",
                itemType = "VOCAB",
                isCompleted = SpacedRepetitionEngine.isMastered(updated),
                masteryScore = mastery,
                lastStudiedAt = nowMillis
            )
        )
        val xp = if (quality.score >= 3) 8 else 3
        recordStudyActivity(
            xpEarned = xp,
            minutesAdded = 1,
            wordsReviewedAdded = 1,
            lessonsCompletedAdded = 0,
            nowMillis = nowMillis
        )
    }

    suspend fun toggleFavorite(itemKey: String, itemType: String) {
        if (dao.isFavorite(itemKey)) {
            dao.removeFavorite(itemKey)
        } else {
            dao.insertFavorite(FavoriteEntity(itemKey = itemKey, itemType = itemType))
        }
    }

    suspend fun completeLesson(
        lessonKey: String,
        itemType: String,
        xpReward: Int = 25,
        nowMillis: Long = System.currentTimeMillis()
    ) {
        val existing = dao.getProgressOnce(lessonKey)
        if (existing?.isCompleted == true) return
        dao.upsertProgress(
            LearningProgressEntity(
                itemKey = lessonKey,
                itemType = itemType,
                isCompleted = true,
                masteryScore = 100,
                lastStudiedAt = nowMillis
            )
        )
        recordStudyActivity(
            xpEarned = xpReward,
            minutesAdded = 5,
            wordsReviewedAdded = 0,
            lessonsCompletedAdded = 1,
            nowMillis = nowMillis
        )
    }

    suspend fun recordQuizResult(
        examType: String,
        level: String,
        score: Int,
        totalQuestions: Int,
        durationSeconds: Int,
        nowMillis: Long = System.currentTimeMillis()
    ): Int {
        val xpEarned = (score * 10) + if (totalQuestions > 0 && score * 100 / totalQuestions >= 70) 15 else 5
        dao.insertQuizResult(
            QuizResultEntity(
                examType = examType,
                level = level,
                score = score,
                totalQuestions = totalQuestions,
                durationSeconds = durationSeconds,
                xpEarned = xpEarned,
                completedAt = nowMillis
            )
        )
        recordStudyActivity(
            xpEarned = xpEarned,
            minutesAdded = (durationSeconds / 60).coerceAtLeast(2),
            wordsReviewedAdded = score,
            lessonsCompletedAdded = 0,
            nowMillis = nowMillis
        )
        return xpEarned
    }

    suspend fun recordPracticeActivity(
        xpReward: Int = 10,
        minutesAdded: Int = 2,
        nowMillis: Long = System.currentTimeMillis()
    ) {
        recordStudyActivity(
            xpEarned = xpReward,
            minutesAdded = minutesAdded,
            wordsReviewedAdded = 0,
            lessonsCompletedAdded = 0,
            nowMillis = nowMillis
        )
    }

    suspend fun updateDailyGoalMinutes(minutes: Int) {
        val current = dao.getUserProfileOnce() ?: UserProfileEntity()
        dao.upsertUserProfile(current.copy(dailyGoalMinutes = minutes, updatedAt = System.currentTimeMillis()))
    }

    suspend fun resetUserProgress() {
        dao.clearQuizResults()
        dao.clearLearningProgress()
        dao.clearReviewHistory()
        dao.clearDailyGoals()
        dao.clearFavorites()
        dao.clearFlashcards()
        val allVocabIds = dao.getAllVocabularyIds().ifEmpty {
            VocabularyContent.initialVocabulary.map { it.id }
        }
        dao.insertFlashcardsIgnore(allVocabIds.map { FlashcardEntity(vocabId = it) })
        dao.upsertUserProfile(UserProfileEntity())
        dao.upsertAchievements(ReadingListeningWorkplaceContent.initialAchievements)
    }

    private suspend fun recordStudyActivity(
        xpEarned: Int,
        minutesAdded: Int,
        wordsReviewedAdded: Int,
        lessonsCompletedAdded: Int,
        nowMillis: Long
    ) {
        val todayEpochDay = nowMillis / 86_400_000L
        val currentProfile = dao.getUserProfileOnce() ?: UserProfileEntity()
        val updatedProfile = GamificationEngine.applyLearningActivity(
            profile = currentProfile,
            xpEarned = xpEarned,
            todayEpochDay = todayEpochDay,
            nowMillis = nowMillis
        )
        dao.upsertUserProfile(updatedProfile)

        val todayGoal = dao.getDailyGoalOnce(todayEpochDay) ?: DailyGoalEntity(epochDay = todayEpochDay)
        val newMinutes = todayGoal.minutesStudied + minutesAdded
        dao.upsertDailyGoal(
            todayGoal.copy(
                xpEarned = todayGoal.xpEarned + xpEarned,
                minutesStudied = newMinutes,
                wordsReviewed = todayGoal.wordsReviewed + wordsReviewedAdded,
                lessonsCompleted = todayGoal.lessonsCompleted + lessonsCompletedAdded,
                goalMet = newMinutes >= updatedProfile.dailyGoalMinutes
            )
        )

        val allProgress = dao.observeLearningProgress().first()
        val allQuizzes = dao.observeQuizResults().first()
        val allFlashcards = dao.observeFlashcards().first()
        val totalReviewed = allFlashcards.sumOf { it.correctCount + it.incorrectCount }
        val completedLessons = allProgress.count { it.isCompleted && it.itemType != "VOCAB" }
        val existingAchievements = dao.getAchievementsOnce()
        if (existingAchievements.isNotEmpty()) {
            val updatedAch = GamificationEngine.evaluateAchievements(
                existing = existingAchievements,
                totalXp = updatedProfile.totalXp,
                wordsReviewed = totalReviewed,
                lessonsCompleted = completedLessons,
                examsCompleted = allQuizzes.size,
                currentStreak = updatedProfile.currentStreak,
                nowMillis = nowMillis
            )
            dao.upsertAchievements(updatedAch)
        }
    }
}
