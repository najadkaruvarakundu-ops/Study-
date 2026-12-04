package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.ThemeMode
import com.example.core.i18n.UiStrings
import com.example.core.prefs.UserSettings
import com.example.data.local.AchievementEntity
import com.example.data.local.ContentImportBatchEntity
import com.example.domain.GamificationEngine
import com.example.ui.components.GoldBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.JadeSuccess
import com.example.ui.theme.WarmIvory
import com.example.ui.viewmodel.DashboardSummary

@Composable
fun ProfileScreen(
    summary: DashboardSummary,
    achievements: List<AchievementEntity>,
    settings: UserSettings,
    strings: UiStrings,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectTheme: (ThemeMode) -> Unit,
    onSelectDailyGoal: (Int) -> Unit,
    onSelectAudioSpeed: (Float) -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onToggleReminders: (Boolean) -> Unit,
    onResetProgress: () -> Unit,
    importBatches: List<ContentImportBatchEntity> = emptyList(),
    totalKanjiCount: Int = 0,
    totalVocabCount: Int = 0,
    totalGrammarCount: Int = 0,
    totalLessonCount: Int = 0,
    onRetryPendingBatches: () -> Unit = {}
) {
    val context = LocalContext.current
    var showResetDialog by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        onToggleReminders(granted)
    }

    val levelInfo = GamificationEngine.calculateLevel(summary.profile.totalXp)
    val xpProgress = (levelInfo.xpIntoLevel.toFloat() / levelInfo.xpForNextLevel.toFloat()).coerceIn(0f, 1f)

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(strings.resetProgress) },
            text = { Text(strings.resetProgressConfirm) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) { Text(strings.confirm, color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text(strings.cancel) }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("profile_settings_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Learner Profile Banner
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = DeepNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Surface(
                            shape = CircleShape,
                            color = AntiqueGold,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("日", style = MaterialTheme.typography.headlineSmall, color = DeepNavy, fontWeight = FontWeight.Bold)
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.appTitle, style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                            Text(
                                text = "${strings.currentLevel} ${levelInfo.levelNumber} • ${levelInfo.title}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = AntiqueGold
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { xpProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = AntiqueGold,
                        trackColor = WarmIvory.copy(alpha = 0.2f)
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${summary.profile.totalXp} XP", style = MaterialTheme.typography.labelMedium, color = WarmIvory)
                        Text(
                            text = "${strings.streakDays}: ${summary.profile.currentStreak} (Best: ${summary.profile.longestStreak})",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmIvory.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }

        // Daily Missions
        item {
            SectionHeader(title = strings.dailyMissions)
            Spacer(Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    MissionRow(
                        label = "Earn 20+ XP today (${summary.todayGoal.xpEarned}/20)",
                        done = summary.todayGoal.xpEarned >= 20
                    )
                    MissionRow(
                        label = "Review 5 vocabulary cards (${summary.todayGoal.wordsReviewed}/5)",
                        done = summary.todayGoal.wordsReviewed >= 5
                    )
                    MissionRow(
                        label = "Reach ${summary.profile.dailyGoalMinutes} min study goal (${summary.todayGoal.minutesStudied}/${summary.profile.dailyGoalMinutes})",
                        done = summary.todayGoal.goalMet
                    )
                }
            }
        }

        // Achievements & Badges
        item {
            SectionHeader(title = strings.achievements)
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                achievements.forEach { ach ->
                    val title = when (settings.language) {
                        AppLanguage.MALAYALAM -> ach.titleMl
                        AppLanguage.ENGLISH -> ach.titleEn
                        AppLanguage.JAPANESE -> ach.titleJa
                    }
                    val desc = if (settings.language == AppLanguage.MALAYALAM) ach.descriptionMl else ach.descriptionEn
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, if (ach.isUnlocked) AntiqueGold else MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = if (ach.isUnlocked) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.size(30.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            GoldBadge(text = "${ach.currentValue}/${ach.targetValue}")
                        }
                    }
                }
            }
        }

        // Complete Settings Panel
        item {
            SectionHeader(title = strings.settings)
            Spacer(Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    // Interface Language
                    Text(strings.interfaceLanguage, style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = settings.language == lang,
                                onClick = { onSelectLanguage(lang) },
                                label = { Text(lang.nativeLabel) },
                                modifier = Modifier.testTag("settings_lang_${lang.code}")
                            )
                        }
                    }

                    HorizontalDivider()

                    // Theme Selection
                    Text(strings.themeSelection, style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            ThemeMode.SYSTEM to strings.themeSystem,
                            ThemeMode.LIGHT to strings.themeLight,
                            ThemeMode.DARK to strings.themeDark
                        ).forEach { (mode, label) ->
                            FilterChip(
                                selected = settings.themeMode == mode,
                                onClick = { onSelectTheme(mode) },
                                label = { Text(label) },
                                modifier = Modifier.testTag("settings_theme_${mode.key}")
                            )
                        }
                    }

                    HorizontalDivider()

                    // Daily Learning Goal
                    Text("${strings.dailyGoalMinutes}: ${settings.dailyGoalMinutes} min", style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(10, 15, 20, 30).forEach { mins ->
                            FilterChip(
                                selected = settings.dailyGoalMinutes == mins,
                                onClick = { onSelectDailyGoal(mins) },
                                label = { Text("${mins}m") }
                            )
                        }
                    }

                    HorizontalDivider()

                    // Audio Speed
                    Text(strings.audioSpeed, style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            0.65f to strings.speedSlow,
                            1.0f to strings.speedNormal,
                            1.15f to strings.speedNatural
                        ).forEach { (spd, label) ->
                            FilterChip(
                                selected = kotlin.math.abs(settings.audioSpeed - spd) < 0.05f,
                                onClick = { onSelectAudioSpeed(spd) },
                                label = { Text(label, maxLines = 1) }
                            )
                        }
                    }

                    HorizontalDivider()

                    // Sound & Notifications Switches
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(strings.soundEffects, style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = settings.soundEffectsEnabled,
                            onCheckedChange = onToggleSound
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.studyReminders, style = MaterialTheme.typography.bodyLarge)
                            Text("WorkManager daily revision notification", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.remindersEnabled,
                            onCheckedChange = { wantEnabled ->
                                if (wantEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.POST_NOTIFICATIONS
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        onToggleReminders(true)
                                    } else {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    }
                                } else {
                                    onToggleReminders(wantEnabled)
                                }
                            },
                            modifier = Modifier.testTag("settings_reminders_switch")
                        )
                    }

                    HorizontalDivider()

                    // Data Management
                    Text(strings.dataManagement, style = MaterialTheme.typography.titleSmall)
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("reset_progress_button")
                    ) {
                        Icon(Icons.Default.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(strings.resetProgress)
                    }
                }
            }
        }

        // Curriculum Expansion & Batch Import Status
        item {
            val completedCount = importBatches.count { it.status == "COMPLETED" }
            val failedCount = importBatches.count { it.status == "FAILED" }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(strings.curriculumStatus, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        GoldBadge(text = "$completedCount/${importBatches.size} Batches")
                    }
                    Text(
                        text = "Kanji: $totalKanjiCount • Vocabulary: $totalVocabCount • Grammar: $totalGrammarCount • Lessons: $totalLessonCount",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (failedCount > 0) {
                        Text(
                            text = "$failedCount batch(es) pending retry. Existing content and progress remain safe.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    OutlinedButton(
                        onClick = onRetryPendingBatches,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("retry_batches_button")
                    ) {
                        Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(strings.retryPendingImports)
                    }
                }
            }
        }

        // About Application
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.OfflinePin, contentDescription = null, tint = JadeSuccess)
                        Text(strings.aboutApp, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text(strings.aboutDescription, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    GoldBadge(text = "${strings.offlineReady} • v2.0")
                }
            }
        }
    }
}

@Composable
private fun MissionRow(label: String, done: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Icon(
            imageVector = if (done) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
            contentDescription = null,
            tint = if (done) JadeSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
        Text(label, style = MaterialTheme.typography.bodyMedium)
    }
}
