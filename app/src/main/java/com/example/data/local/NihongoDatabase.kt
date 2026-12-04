package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        UserProfileEntity::class,
        LessonEntity::class,
        VocabularyEntity::class,
        KanjiEntity::class,
        GrammarEntity::class,
        QuestionEntity::class,
        QuizResultEntity::class,
        LearningProgressEntity::class,
        FlashcardEntity::class,
        FavoriteEntity::class,
        ReviewHistoryEntity::class,
        DailyGoalEntity::class,
        AchievementEntity::class,
        ContentImportBatchEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class NihongoDatabase : RoomDatabase() {
    abstract fun nihongoDao(): NihongoDao

    companion object {
        @Volatile
        private var INSTANCE: NihongoDatabase? = null

        /**
         * Safe additive v1 -> v2 migration.
         * Preserves all 13 existing tables, primary keys, user progress, quiz history,
         * flashcards, favorites, streaks, XP, and existing learning records.
         */
        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `kanji` ADD COLUMN `kanjiCollection` TEXT NOT NULL DEFAULT 'JOYO'")
                db.execSQL("ALTER TABLE `kanji` ADD COLUMN `grade` TEXT NOT NULL DEFAULT 'CORE'")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `content_import_batches` (
                        `batchId` TEXT NOT NULL,
                        `datasetType` TEXT NOT NULL,
                        `batchVersion` INTEGER NOT NULL,
                        `totalItems` INTEGER NOT NULL,
                        `insertedCount` INTEGER NOT NULL,
                        `skippedDuplicatesCount` INTEGER NOT NULL,
                        `invalidCount` INTEGER NOT NULL,
                        `status` TEXT NOT NULL,
                        `errorMessage` TEXT NOT NULL,
                        `importedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`batchId`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): NihongoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NihongoDatabase::class.java,
                    "nihongo_academy.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
