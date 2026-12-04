package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.unit.sp
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.content.RomajiContent
import com.example.data.content.RomajiLetter
import com.example.data.local.QuestionEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TtsAudioControls

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RomajiAcademyScreen(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onQuizCompleted: (score: Int, total: Int, elapsedSeconds: Int) -> Unit,
    onCompleteLesson: () -> Unit,
    onBack: () -> Unit
) {
    val letters = remember { RomajiContent.lettersAZ }
    var selectedLetter by remember { mutableStateOf(letters.first()) }
    var activeQuiz by remember { mutableStateOf<List<QuestionEntity>?>(null) }

    if (activeQuiz != null) {
        InteractiveQuizRunner(
            title = "${strings.romajiAcademy} Quiz",
            subtitle = "A – Z Hepburn",
            questions = activeQuiz!!,
            language = language,
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onComplete = onQuizCompleted,
            onClose = { activeQuiz = null }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.romajiAcademy,
            subtitle = "A–Z • Hepburn & Malayalam Phonetics",
            onBack = onBack,
            trailing = {
                OutlinedButton(
                    onClick = { activeQuiz = buildRomajiQuiz(letters) },
                    modifier = Modifier.testTag("start_romaji_quiz_button")
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.startQuiz)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.size(68.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = selectedLetter.letter,
                                            fontSize = 34.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        GoldBadge(text = selectedLetter.malayalamSound)
                                        GoldBadge(text = if (selectedLetter.isCoreJapanese) "Core Hepburn" else "Loanword / Special")
                                    }
                                    Text(
                                        text = selectedLetter.kanaExamples,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            TtsAudioControls(
                                textJa = selectedLetter.sampleWordJa.substringBefore(" "),
                                ttsStatus = ttsStatus,
                                strings = strings,
                                onSpeak = onSpeak,
                                compact = true
                            )
                        }

                        Text(
                            text = if (language == AppLanguage.MALAYALAM) selectedLetter.phoneticNoteMl else selectedLetter.phoneticNoteEn,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "${selectedLetter.sampleWordJa}  •  ${selectedLetter.sampleWordRomaji}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${selectedLetter.sampleMeaningMl} — ${selectedLetter.sampleMeaningEn}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }

            item {
                SectionHeader(title = "Romaji A – Z Grid (26 Letters)", subtitle = "Tap any letter to inspect Kana mapping & listen")
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    maxItemsInEachRow = 6
                ) {
                    letters.forEach { item ->
                        val isSelected = item.letter == selectedLetter.letter
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                item.isCoreJapanese -> MaterialTheme.colorScheme.surface
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .size(width = 52.dp, height = 58.dp)
                                .clickable {
                                    selectedLetter = item
                                    onSpeak(item.sampleWordJa.substringBefore(" "), false)
                                }
                                .testTag("romaji_letter_${item.letter}")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = item.letter,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = item.malayalamSound.take(3),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            item {
                SectionHeader(title = "Hepburn Pronunciation Rules", subtitle = "Essential rules for Malayalam & English learners")
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    RomajiContent.hepburnRules.forEach { (title, desc) ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = onCompleteLesson,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("complete_romaji_lesson_button")
                ) {
                    Text(strings.markLessonComplete)
                }
            }
        }
    }
}

private fun buildRomajiQuiz(pool: List<RomajiLetter>): List<QuestionEntity> {
    val sampled = pool.filter { it.isCoreJapanese }.shuffled().take(8)
    return sampled.mapIndexed { idx, target ->
        val distractors = pool.filter { it.letter != target.letter }.shuffled().take(3)
        val options = (distractors + target).shuffled()
        val correctIdx = options.indexOfFirst { it.letter == target.letter }
        QuestionEntity(
            id = "romaji_q_$idx",
            examTrack = "ROMAJI",
            section = "Hepburn",
            promptJa = "「${target.sampleWordJa}」のローマ字表記はどれですか？",
            promptEn = "Choose the Romaji word for '${target.sampleWordJa}' (${target.sampleMeaningEn}):",
            promptMl = "'${target.sampleWordJa}' (${target.sampleMeaningMl}) എന്നതിന്റെ ശരിയായ റോമാജി തിരഞ്ഞെടുക്കുക:",
            optionA = options[0].sampleWordRomaji,
            optionB = options[1].sampleWordRomaji,
            optionC = options[2].sampleWordRomaji,
            optionD = options[3].sampleWordRomaji,
            correctIndex = correctIdx,
            explanationEn = "${target.sampleWordJa} is read '${target.sampleWordRomaji}' (${target.sampleMeaningEn}).",
            explanationMl = "${target.sampleWordJa} എന്നത് '${target.sampleWordRomaji}' (${target.sampleMeaningMl}) എന്നാണ് വായിക്കുന്നത്.",
            audioTextJa = target.sampleWordJa.substringBefore(" ")
        )
    }
}
