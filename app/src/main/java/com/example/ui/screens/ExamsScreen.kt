package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.local.QuestionEntity
import com.example.data.local.QuizResultEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.JadeSuccess
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class ActiveExamSession(
    val title: String,
    val examType: String,
    val level: String,
    val questions: List<QuestionEntity>,
    val timedSeconds: Int?
)

@Composable
fun ExamsScreen(
    allQuestions: List<QuestionEntity>,
    quizResults: List<QuizResultEntity>,
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onExamCompleted: (examType: String, level: String, score: Int, total: Int, durationSec: Int) -> Unit
) {
    var selectedJlptLevel by remember { mutableStateOf("N5") }
    var activeSession by remember { mutableStateOf<ActiveExamSession?>(null) }

    if (activeSession != null) {
        val session = activeSession!!
        InteractiveQuizRunner(
            title = session.title,
            subtitle = session.level,
            questions = session.questions,
            language = language,
            strings = strings,
            ttsStatus = ttsStatus,
            timedSeconds = session.timedSeconds,
            onSpeak = onSpeak,
            onComplete = { score, total, elapsed ->
                onExamCompleted(session.examType, session.level, score, total, elapsed)
            },
            onClose = { activeSession = null }
        )
        return
    }

    val jftQuestions = remember(allQuestions) { allQuestions.filter { it.examTrack == "JFT_A2" } }
    val jlptTrackKey = "JLPT_$selectedJlptLevel"
    val jlptQuestions = remember(allQuestions, jlptTrackKey) { allQuestions.filter { it.examTrack == jlptTrackKey } }
    val dateFormatter = remember { SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("exams_hub_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(strings.navExams, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "JFT-Basic A2 & JLPT N5 – N1 Practice Center",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Honest Independence Disclaimer
        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(20.dp))
                    Text(
                        text = strings.examDisclaimer,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // JFT-Basic A2 Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, AntiqueGold.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = AntiqueGold, modifier = Modifier.size(28.dp))
                        Column {
                            Text(strings.jftBasicTitle, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                            Text("Specified Skilled Worker (SSW) • Daily & Workplace A2", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Text(
                        text = "Sections: Vocabulary • Grammar • Listening • Reading • Situational Communication",
                        style = MaterialTheme.typography.bodySmall
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        val sections = listOf("Vocabulary", "Grammar", "Listening", "Reading", "Situational")
                        items(sections) { sec ->
                            val secQuestions = jftQuestions.filter { it.section == sec }
                            OutlinedButton(
                                onClick = {
                                    activeSession = ActiveExamSession(
                                        title = "JFT-Basic A2 • $sec",
                                        examType = "JFT-Basic Practice",
                                        level = "A2 ($sec)",
                                        questions = secQuestions.ifEmpty { jftQuestions },
                                        timedSeconds = null
                                    )
                                },
                                enabled = jftQuestions.isNotEmpty()
                            ) {
                                Text(sec)
                            }
                        }
                    }

                    Button(
                        onClick = {
                            activeSession = ActiveExamSession(
                                title = "JFT-Basic A2 Timed Mock",
                                examType = "JFT-Basic Mock",
                                level = "A2",
                                questions = jftQuestions.shuffled(),
                                timedSeconds = 8 * 60
                            )
                        },
                        enabled = jftQuestions.isNotEmpty(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("start_jft_mock_button")
                    ) {
                        Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("${strings.timedMockExam} (${jftQuestions.size} Qs • 8 min)")
                    }
                }
            }
        }

        // JLPT N5-N1 Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(strings.jlptTitle, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "Select your target JLPT level for focused practice or a timed mock examination.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("N5", "N4", "N3", "N2", "N1").forEach { lvl ->
                            FilterChip(
                                selected = selectedJlptLevel == lvl,
                                onClick = { selectedJlptLevel = lvl },
                                label = { Text(lvl) },
                                modifier = Modifier.testTag("jlpt_chip_$lvl")
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                activeSession = ActiveExamSession(
                                    title = "JLPT $selectedJlptLevel Practice",
                                    examType = "JLPT Practice",
                                    level = selectedJlptLevel,
                                    questions = jlptQuestions.shuffled(),
                                    timedSeconds = null
                                )
                            },
                            enabled = jlptQuestions.isNotEmpty(),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) {
                            Text(strings.sectionPractice)
                        }
                        Button(
                            onClick = {
                                activeSession = ActiveExamSession(
                                    title = "JLPT $selectedJlptLevel Timed Mock",
                                    examType = "JLPT Mock",
                                    level = selectedJlptLevel,
                                    questions = jlptQuestions.shuffled(),
                                    timedSeconds = 6 * 60
                                )
                            },
                            enabled = jlptQuestions.isNotEmpty(),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("start_jlpt_mock_button")
                        ) {
                            Text("${strings.timedMockExam} (${jlptQuestions.size})")
                        }
                    }
                }
            }
        }

        // Practice Score History
        item {
            SectionHeader(title = strings.recentExamResults, subtitle = strings.practiceScoreLabel)
        }

        if (quizResults.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = strings.noExamResultsYet,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        } else {
            items(quizResults, key = { it.id }) { res ->
                val pct = if (res.totalQuestions > 0) (res.score * 100) / res.totalQuestions else 0
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                GoldBadge(text = res.level)
                                Text(res.examType, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                            Text(
                                text = "${dateFormatter.format(Date(res.completedAt))} • ${res.durationSeconds}s • +${res.xpEarned} XP",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "${res.score}/${res.totalQuestions}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (pct >= 70) JadeSuccess else MaterialTheme.colorScheme.primary
                            )
                            Text("$pct%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
