package com.example.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "Learner",
    val currentLevel: String = "N5 Beginner",
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyDateEpochDay: Long = 0L,
    val dailyGoalMinutes: Int = 15,
    val updatedAt: Long = System.currentTimeMillis(),
    val syncStatus: String = "LOCAL_ONLY"
)

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey val id: String,
    val moduleType: String, // KANA, VOCABULARY, KANJI, GRAMMAR, WORKPLACE, READING, LISTENING, ROMAJI, ADVANCED
    val titleJa: String,
    val titleEn: String,
    val titleMl: String,
    val level: String, // Beginner, N5, N4, N3, N2, N1, A2, Workplace, Advanced
    val summaryEn: String,
    val summaryMl: String,
    val summaryJa: String,
    val estimatedMinutes: Int,
    val sortOrder: Int
)

@Entity(tableName = "vocabulary")
data class VocabularyEntity(
    @PrimaryKey val id: String,
    val wordJa: String,
    val readingHira: String,
    val romaji: String,
    val meaningEn: String,
    val meaningMl: String,
    val category: String,
    val jlptLevel: String,
    val exampleJa: String,
    val exampleReading: String,
    val exampleEn: String,
    val exampleMl: String,
    val isWorkplace: Boolean = false
)

@Entity(tableName = "kanji")
data class KanjiEntity(
    @PrimaryKey val id: String,
    val character: String,
    val meaningEn: String,
    val meaningMl: String,
    val onyomi: String,
    val kunyomi: String,
    val strokeCount: Int,
    val jlptLevel: String,
    val strokeHints: String, // Pipe-separated stroke steps
    val exampleVocab: String,
    val exampleSentenceJa: String,
    val exampleSentenceEn: String,
    val exampleSentenceMl: String,
    @ColumnInfo(defaultValue = "'JOYO'")
    val kanjiCollection: String = "JOYO", // JOYO or JINMEIYO
    @ColumnInfo(defaultValue = "'CORE'")
    val grade: String = "CORE" // G1..G6, S (Secondary), JINMEIYO, CORE
)

@Entity(tableName = "grammar")
data class GrammarEntity(
    @PrimaryKey val id: String,
    val structure: String,
    val meaningEn: String,
    val meaningMl: String,
    val jlptLevel: String,
    val usageEn: String,
    val usageMl: String,
    val usageJa: String,
    val example1Ja: String,
    val example1Romaji: String,
    val example1En: String,
    val example1Ml: String,
    val example2Ja: String,
    val example2Romaji: String,
    val example2En: String,
    val example2Ml: String,
    val commonMistakeEn: String,
    val commonMistakeMl: String
)

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey val id: String,
    val examTrack: String, // JFT_A2, JLPT_N5, JLPT_N4, JLPT_N3, JLPT_N2, JLPT_N1, GRAMMAR, KANJI, WORKPLACE
    val section: String, // Vocabulary, Grammar, Kanji, Reading, Listening, Situational
    val promptJa: String,
    val promptEn: String,
    val promptMl: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationMl: String,
    val audioTextJa: String = "",
    val lessonId: String = ""
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examType: String,
    val level: String,
    val score: Int,
    val totalQuestions: Int,
    val durationSeconds: Int,
    val xpEarned: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val itemKey: String,
    val itemType: String, // LESSON, KANA, GRAMMAR, KANJI, VOCAB, WORKPLACE
    val isCompleted: Boolean,
    val masteryScore: Int, // 0..100
    val lastStudiedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcards")
data class FlashcardEntity(
    @PrimaryKey val vocabId: String,
    val easeFactor: Float = 2.5f,
    val intervalDays: Int = 0,
    val repetitions: Int = 0,
    val nextReviewAt: Long = 0L,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isDifficult: Boolean = false,
    val lastReviewedAt: Long = 0L
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val itemKey: String,
    val itemType: String, // VOCAB, KANJI, GRAMMAR
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "review_history")
data class ReviewHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemKey: String,
    val itemType: String,
    val wasCorrect: Boolean,
    val qualityRating: Int,
    val reviewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "daily_goals")
data class DailyGoalEntity(
    @PrimaryKey val epochDay: Long,
    val xpEarned: Int = 0,
    val minutesStudied: Int = 0,
    val wordsReviewed: Int = 0,
    val lessonsCompleted: Int = 0,
    val goalMet: Boolean = false
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val titleEn: String,
    val titleMl: String,
    val titleJa: String,
    val descriptionEn: String,
    val descriptionMl: String,
    val iconKey: String,
    val targetValue: Int,
    val currentValue: Int = 0,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long = 0L
)

@Entity(tableName = "content_import_batches")
data class ContentImportBatchEntity(
    @PrimaryKey val batchId: String,
    val datasetType: String, // KANJI_JOYO, KANJI_JINMEIYO, VOCABULARY, GRAMMAR, LESSONS, QUESTIONS
    val batchVersion: Int,
    val totalItems: Int,
    val insertedCount: Int,
    val skippedDuplicatesCount: Int,
    val invalidCount: Int,
    val status: String, // COMPLETED, PARTIAL, FAILED
    val errorMessage: String = "",
    val importedAt: Long = System.currentTimeMillis()
)
