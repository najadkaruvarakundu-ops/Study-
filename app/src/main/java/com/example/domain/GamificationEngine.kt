package com.example.domain

import com.example.data.local.AchievementEntity
import com.example.data.local.UserProfileEntity
import kotlin.math.max

data class LevelInfo(
    val levelNumber: Int,
    val title: String,
    val xpIntoLevel: Int,
    val xpForNextLevel: Int
)

object GamificationEngine {
    private val levelThresholds = listOf(
        0 to "N5 Starter",
        100 to "N5 Apprentice",
        250 to "N5 Scholar",
        450 to "JFT A2 Ready",
        700 to "N4 Explorer",
        1000 to "N4 Communicator",
        1400 to "N3 Builder",
        1900 to "N2 Professional",
        2500 to "N1 Master"
    )

    fun calculateLevel(totalXp: Int): LevelInfo {
        val safeXp = max(0, totalXp)
        var currentIndex = 0
        for (i in levelThresholds.indices) {
            if (safeXp >= levelThresholds[i].first) {
                currentIndex = i
            }
        }
        val currentThreshold = levelThresholds[currentIndex].first
        val nextThreshold = levelThresholds.getOrNull(currentIndex + 1)?.first ?: (currentThreshold + 1000)
        return LevelInfo(
            levelNumber = currentIndex + 1,
            title = levelThresholds[currentIndex].second,
            xpIntoLevel = safeXp - currentThreshold,
            xpForNextLevel = max(1, nextThreshold - currentThreshold)
        )
    }

    /**
     * Updates streak ONLY when real learning XP > 0 is earned.
     */
    fun applyLearningActivity(
        profile: UserProfileEntity,
        xpEarned: Int,
        todayEpochDay: Long,
        nowMillis: Long = System.currentTimeMillis()
    ): UserProfileEntity {
        if (xpEarned <= 0) return profile

        val newStreak = when {
            profile.lastStudyDateEpochDay == todayEpochDay -> max(1, profile.currentStreak)
            profile.lastStudyDateEpochDay == todayEpochDay - 1L -> profile.currentStreak + 1
            else -> 1
        }
        val newXp = profile.totalXp + xpEarned
        val level = calculateLevel(newXp)

        return profile.copy(
            totalXp = newXp,
            currentLevel = level.title,
            currentStreak = newStreak,
            longestStreak = max(profile.longestStreak, newStreak),
            lastStudyDateEpochDay = todayEpochDay,
            updatedAt = nowMillis
        )
    }

    fun evaluateAchievements(
        existing: List<AchievementEntity>,
        totalXp: Int,
        wordsReviewed: Int,
        lessonsCompleted: Int,
        examsCompleted: Int,
        currentStreak: Int,
        nowMillis: Long = System.currentTimeMillis()
    ): List<AchievementEntity> {
        return existing.map { ach ->
            val progress = when (ach.id) {
                "ach_first_xp", "ach_xp_300" -> totalXp
                "ach_vocab_10" -> wordsReviewed
                "ach_lesson_3" -> lessonsCompleted
                "ach_exam_1" -> examsCompleted
                "ach_streak_3" -> currentStreak
                else -> ach.currentValue
            }
            val unlocked = ach.isUnlocked || progress >= ach.targetValue
            ach.copy(
                currentValue = progress.coerceAtMost(ach.targetValue),
                isUnlocked = unlocked,
                unlockedAt = if (unlocked && ach.unlockedAt == 0L) nowMillis else ach.unlockedAt
            )
        }
    }

    /**
     * Compares recognized Japanese speech with expected Japanese text (ignoring punctuation/spaces).
     * Returns similarity percentage 0..100.
     */
    fun calculateJapaneseSpeechSimilarity(expected: String, recognized: String): Int {
        val cleanExpected = normalizeJapanese(expected)
        val cleanRecognized = normalizeJapanese(recognized)
        if (cleanExpected.isEmpty() || cleanRecognized.isEmpty()) return 0
        if (cleanExpected == cleanRecognized) return 100

        val distance = levenshtein(cleanExpected, cleanRecognized)
        val maxLen = max(cleanExpected.length, cleanRecognized.length)
        val ratio = 1.0 - (distance.toDouble() / maxLen.toDouble())
        return (ratio * 100.0).toInt().coerceIn(0, 100)
    }

    private fun normalizeJapanese(input: String): String {
        return input
            .replace(Regex("[\\s。、！？.,!?「」『』・()（）]"), "")
            .trim()
            .lowercase()
    }

    private fun levenshtein(a: String, b: String): Int {
        val dp = IntArray(b.length + 1) { it }
        for (i in 1..a.length) {
            var prev = dp[0]
            dp[0] = i
            for (j in 1..b.length) {
                val temp = dp[j]
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[j] = minOf(dp[j] + 1, dp[j - 1] + 1, prev + cost)
                prev = temp
            }
        }
        return dp[b.length]
    }
}
