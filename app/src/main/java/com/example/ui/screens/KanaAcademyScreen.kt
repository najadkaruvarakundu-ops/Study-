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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import com.example.data.content.KanaChar
import com.example.data.content.KanaContent
import com.example.data.content.KanaGroup
import com.example.data.content.KanaScript
import com.example.data.local.QuestionEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TtsAudioControls
import com.example.ui.components.WritingCanvasPad

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KanaAcademyScreen(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onQuizCompleted: (score: Int, total: Int, elapsedSeconds: Int, scriptName: String) -> Unit,
    onWritingPracticed: () -> Unit,
    onCompleteKanaLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedScript by remember { mutableStateOf(KanaScript.HIRAGANA) }
    var selectedGroup by remember { mutableStateOf(KanaGroup.BASIC) }
    val chars = remember(selectedScript, selectedGroup) {
        KanaContent.getChars(selectedScript, selectedGroup)
    }
    var selectedChar by remember(selectedScript, selectedGroup) { mutableStateOf(chars.first()) }
    var quizQuestions by remember { mutableStateOf<List<QuestionEntity>?>(null) }

    if (quizQuestions != null) {
        InteractiveQuizRunner(
            title = "${if (selectedScript == KanaScript.HIRAGANA) strings.hiragana else strings.katakana} ${strings.kanaQuiz}",
            subtitle = selectedGroup.name,
            questions = quizQuestions!!,
            language = language,
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onComplete = { s, t, elapsed ->
                onQuizCompleted(s, t, elapsed, selectedScript.name)
            },
            onClose = { quizQuestions = null }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.kanaAcademy,
            subtitle = "ひらがな • カタカナ",
            onBack = onBack,
            trailing = {
                OutlinedButton(
                    onClick = { quizQuestions = buildKanaQuizQuestions(chars) },
                    modifier = Modifier.testTag("start_kana_quiz_button")
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.kanaQuiz)
                }
            }
        )

        TabRow(selectedTabIndex = if (selectedScript == KanaScript.HIRAGANA) 0 else 1) {
            Tab(
                selected = selectedScript == KanaScript.HIRAGANA,
                onClick = { selectedScript = KanaScript.HIRAGANA },
                text = { Text("${strings.hiragana} (あ)") },
                modifier = Modifier.testTag("tab_hiragana")
            )
            Tab(
                selected = selectedScript == KanaScript.KATAKANA,
                onClick = { selectedScript = KanaScript.KATAKANA },
                text = { Text("${strings.katakana} (ア)") },
                modifier = Modifier.testTag("tab_katakana")
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedGroup == KanaGroup.BASIC,
                            onClick = { selectedGroup = KanaGroup.BASIC },
                            label = { Text(strings.basicKana, maxLines = 1) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGroup == KanaGroup.DAKUTEN,
                            onClick = { selectedGroup = KanaGroup.DAKUTEN },
                            label = { Text("゛゜", maxLines = 1) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGroup == KanaGroup.COMBINATION,
                            onClick = { selectedGroup = KanaGroup.COMBINATION },
                            label = { Text("きゃ/シャ", maxLines = 1) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGroup == KanaGroup.SPECIAL,
                            onClick = { selectedGroup = KanaGroup.SPECIAL },
                            label = { Text(strings.specialKana, maxLines = 1) },
                            modifier = Modifier.testTag("kana_chip_special")
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.size(72.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = selectedChar.symbol,
                                            fontSize = 36.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Column {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(selectedChar.romaji, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                        GoldBadge(text = selectedChar.malayalamSound)
                                    }
                                    Text(
                                        text = selectedChar.pronunciationTip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            TtsAudioControls(
                                textJa = selectedChar.symbol,
                                ttsStatus = ttsStatus,
                                strings = strings,
                                onSpeak = onSpeak,
                                compact = true
                            )
                        }

                        Text(strings.writingCanvas, style = MaterialTheme.typography.titleSmall)
                        WritingCanvasPad(
                            guideCharacter = selectedChar.symbol,
                            clearLabel = strings.clearCanvas,
                            onStrokeCompleted = onWritingPracticed
                        )
                    }
                }
            }

            item {
                Text(
                    text = "${chars.size} Characters — Tap any character to hear & trace",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    maxItemsInEachRow = if (selectedGroup == KanaGroup.COMBINATION || selectedGroup == KanaGroup.SPECIAL) 3 else 5
                ) {
                    chars.forEach { kana ->
                        val isSelected = kana.symbol == selectedChar.symbol
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .size(
                                    width = if (selectedGroup == KanaGroup.COMBINATION || selectedGroup == KanaGroup.SPECIAL) 104.dp else 62.dp,
                                    height = 68.dp
                                )
                                .clickable {
                                    selectedChar = kana
                                    onSpeak(kana.symbol, false)
                                }
                                .testTag("kana_cell_${kana.symbol}")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = kana.symbol,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${kana.romaji} • ${kana.malayalamSound}",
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
                Button(
                    onClick = {
                        val lessonId = when {
                            selectedGroup == KanaGroup.SPECIAL -> "les_kana_3"
                            selectedScript == KanaScript.HIRAGANA -> "les_kana_1"
                            else -> "les_kana_2"
                        }
                        onCompleteKanaLesson(lessonId)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(strings.markLessonComplete)
                }
            }
        }
    }
}

private fun buildKanaQuizQuestions(pool: List<KanaChar>): List<QuestionEntity> {
    if (pool.size < 4) return emptyList()
    val sampled = pool.shuffled().take(8)
    return sampled.mapIndexed { idx, target ->
        val distractors = pool.filter { it.symbol != target.symbol }.shuffled().take(3)
        val allOptions = (distractors + target).shuffled()
        val correctIdx = allOptions.indexOfFirst { it.symbol == target.symbol }
        QuestionEntity(
            id = "kana_q_$idx",
            examTrack = "KANA",
            section = target.script.name,
            promptJa = "「${target.symbol}」の読み方はどれですか？",
            promptEn = "Select the correct reading for '${target.symbol}'",
            promptMl = "'${target.symbol}' എന്ന അക്ഷരത്തിന്റെ ശരിയായ ഉച്ചാരണം തിരഞ്ഞെടുക്കുക",
            optionA = "${allOptions[0].romaji} (${allOptions[0].malayalamSound})",
            optionB = "${allOptions[1].romaji} (${allOptions[1].malayalamSound})",
            optionC = "${allOptions[2].romaji} (${allOptions[2].malayalamSound})",
            optionD = "${allOptions[3].romaji} (${allOptions[3].malayalamSound})",
            correctIndex = correctIdx,
            explanationEn = "${target.symbol} is pronounced '${target.romaji}' — ${target.pronunciationTip}.",
            explanationMl = "${target.symbol} എന്നത് '${target.romaji}' (${target.malayalamSound}) എന്നാണ് ഉച്ചരിക്കുന്നത്.",
            audioTextJa = target.symbol
        )
    }
}
