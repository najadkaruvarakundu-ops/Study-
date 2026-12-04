package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.audio.JapaneseSpeechRecognizer
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.content.AdvancedCoursesContent
import com.example.data.content.ReadingListeningWorkplaceContent
import com.example.data.local.FlashcardEntity
import com.example.data.local.VocabularyEntity
import com.example.domain.GamificationEngine
import com.example.domain.ReviewQuality
import com.example.domain.SpacedRepetitionEngine
import com.example.ui.components.GoldBadge
import com.example.ui.components.TtsAudioControls
import com.example.ui.theme.JadeSuccess

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeScreen(
    initialTab: Int = 0,
    vocabulary: List<VocabularyEntity>,
    flashcards: List<FlashcardEntity>,
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onReviewCard: (String, ReviewQuality) -> Unit,
    onPracticeAwarded: (Int) -> Unit
) {
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }
    var launchingSrsDeck by remember { mutableStateOf(false) }

    val vocabMap = remember(vocabulary) { vocabulary.associateBy { it.id } }
    val dueCards = remember(flashcards) { SpacedRepetitionEngine.prioritizeRevisionQueue(flashcards) }
    val dueVocab = remember(dueCards, vocabMap) { dueCards.mapNotNull { vocabMap[it.vocabId] } }

    if (launchingSrsDeck) {
        FlashcardStudyMode(
            deck = dueVocab.ifEmpty { vocabulary.take(10) },
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onRate = onReviewCard,
            onClose = { launchingSrsDeck = false }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(strings.navPractice, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = "SRS Revision • Listening • Speaking • Reading & Writing",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 16.dp) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text(strings.spacedRepetition) }, modifier = Modifier.testTag("practice_tab_srs"))
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text(strings.listeningPractice) }, modifier = Modifier.testTag("practice_tab_listening"))
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text(strings.speakingPractice) }, modifier = Modifier.testTag("practice_tab_speaking"))
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text(strings.readingPractice) }, modifier = Modifier.testTag("practice_tab_reading"))
            Tab(selected = selectedTab == 4, onClick = { selectedTab = 4 }, text = { Text(strings.writingPractice) }, modifier = Modifier.testTag("practice_tab_writing"))
        }

        when (selectedTab) {
            0 -> SrsRevisionTab(
                dueVocab = dueVocab,
                flashcards = flashcards,
                strings = strings,
                onStartReview = { launchingSrsDeck = true }
            )
            1 -> ListeningLabTab(
                language = language,
                strings = strings,
                ttsStatus = ttsStatus,
                onSpeak = onSpeak,
                onAwardXp = onPracticeAwarded
            )
            2 -> SpeakingStudioTab(
                language = language,
                strings = strings,
                ttsStatus = ttsStatus,
                onSpeak = onSpeak,
                onAwardXp = onPracticeAwarded
            )
            3 -> ReadingStoriesTab(
                language = language,
                strings = strings,
                ttsStatus = ttsStatus,
                onSpeak = onSpeak,
                onAwardXp = onPracticeAwarded
            )
            else -> WritingBuilderTab(
                language = language,
                strings = strings,
                ttsStatus = ttsStatus,
                onSpeak = onSpeak,
                onAwardXp = onPracticeAwarded
            )
        }
    }
}

@Composable
private fun SrsRevisionTab(
    dueVocab: List<VocabularyEntity>,
    flashcards: List<FlashcardEntity>,
    strings: UiStrings,
    onStartReview: () -> Unit
) {
    val difficultCount = flashcards.count { it.isDifficult }
    val masteredCount = flashcards.count { SpacedRepetitionEngine.isMastered(it) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(strings.spacedRepetition, style = MaterialTheme.typography.titleLarge)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("${dueVocab.size}", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                            Text("Due Queue", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Column {
                            Text("$difficultCount", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.error)
                            Text(strings.difficult, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Column {
                            Text("$masteredCount", style = MaterialTheme.typography.headlineSmall, color = JadeSuccess)
                            Text(strings.learned, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Button(
                        onClick = onStartReview,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("start_srs_review_button")
                    ) {
                        Text(strings.startReview)
                    }
                }
            }
        }

        items(dueVocab.take(12), key = { it.id }) { word ->
            val card = flashcards.firstOrNull { it.vocabId == word.id }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${word.wordJa} (${word.readingHira})", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Text("${word.meaningMl} • ${word.meaningEn}", style = MaterialTheme.typography.bodySmall)
                    }
                    GoldBadge(
                        text = when {
                            card?.isDifficult == true -> strings.difficult
                            (card?.lastReviewedAt ?: 0L) == 0L -> "New"
                            else -> "Due"
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ListeningLabTab(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    val exercises = remember {
        ReadingListeningWorkplaceContent.listeningExercises + AdvancedCoursesContent.expandedListeningExercises
    }
    val answeredMap = remember { mutableStateListOf<Pair<String, Int>>() }
    val showTranscriptIds = remember { mutableStateListOf<String>() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(exercises, key = { it.id }) { ex ->
            val selectedOpt = answeredMap.firstOrNull { it.first == ex.id }?.second
            val showTranscript = showTranscriptIds.contains(ex.id)

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        GoldBadge(text = ex.level)
                        Text(
                            text = if (language == AppLanguage.MALAYALAM) ex.titleMl else ex.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    TtsAudioControls(
                        textJa = ex.audioScriptJa,
                        ttsStatus = ttsStatus,
                        strings = strings,
                        onSpeak = onSpeak,
                        compact = false
                    )
                    OutlinedButton(
                        onClick = {
                            if (showTranscript) showTranscriptIds.remove(ex.id) else showTranscriptIds.add(ex.id)
                        }
                    ) {
                        Text(if (showTranscript) strings.hideTranscript else strings.showTranscript)
                    }
                    if (showTranscript) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(ex.audioScriptJa, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text(ex.romaji, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                                Text(ex.translationMl, style = MaterialTheme.typography.bodySmall)
                                Text(ex.translationEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }

                    Text(
                        text = if (language == AppLanguage.MALAYALAM) ex.questionMl else ex.questionEn,
                        style = MaterialTheme.typography.titleSmall
                    )

                    ex.options.forEachIndexed { idx, opt ->
                        val isChosen = selectedOpt == idx
                        val isCorrect = idx == ex.correctIndex
                        val bg = when {
                            selectedOpt == null -> MaterialTheme.colorScheme.surface
                            isCorrect -> JadeSuccess.copy(alpha = 0.14f)
                            isChosen -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = bg,
                            border = BorderStroke(1.dp, if (selectedOpt != null && isCorrect) JadeSuccess else MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = selectedOpt == null) {
                                    answeredMap.add(ex.id to idx)
                                    if (idx == ex.correctIndex) onAwardXp(15)
                                }
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SpeakingStudioTab(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    val context = LocalContext.current
    val recognizer = remember { JapaneseSpeechRecognizer(context) }
    val speechState by recognizer.state.collectAsStateWithLifecycle()
    DisposableEffect(Unit) {
        onDispose { recognizer.stopListening() }
    }

    var micPermissionGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        micPermissionGranted = granted
        if (granted) recognizer.startListening()
    }

    val practicePhrases = remember {
        ReadingListeningWorkplaceContent.conversationScenarios.flatMap { scenario ->
            scenario.lines.map { line -> scenario.titleEn to line }
        }
    }
    var phraseIndex by remember { mutableIntStateOf(0) }
    var selfChecked by remember { mutableStateOf(false) }

    val (scenarioLabel, line) = practicePhrases[phraseIndex]
    val similarity = if (speechState.recognizedText.isNotBlank()) {
        GamificationEngine.calculateJapaneseSpeechSimilarity(line.textJa, speechState.recognizedText)
    } else null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        GoldBadge(text = "$scenarioLabel • ${phraseIndex + 1}/${practicePhrases.size}")
                        TtsAudioControls(textJa = line.textJa, ttsStatus = ttsStatus, strings = strings, onSpeak = onSpeak, compact = true)
                    }
                    Text(strings.expectedPhrase, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    Text(line.textJa, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                    Text("${line.readingHira}\n${line.romaji}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        text = if (language == AppLanguage.MALAYALAM) "${line.meaningMl}\n(${line.meaningEn})" else "${line.meaningEn}\n(${line.meaningMl})",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = {
                                if (speechState.isListening) {
                                    recognizer.stopListening()
                                } else if (micPermissionGranted) {
                                    recognizer.startListening()
                                } else {
                                    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            },
                            enabled = speechState.isAvailable,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("speaking_mic_button")
                        ) {
                            Icon(if (speechState.isListening) Icons.Default.Stop else Icons.Default.Mic, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (speechState.isListening) strings.stopListening else strings.startSpeaking)
                        }
                    }

                    if (!speechState.isAvailable || speechState.errorMessage != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = speechState.errorMessage ?: strings.speechUnavailable,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (speechState.recognizedText.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(strings.recognizedPhrase, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                Text(speechState.recognizedText, style = MaterialTheme.typography.titleMedium)
                                similarity?.let { score ->
                                    Text(
                                        text = "${strings.accuracy}: $score%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (score >= 70) JadeSuccess else MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }

                    // Fallback / Self-check button so learners can always complete pronunciation practice
                    OutlinedButton(
                        onClick = {
                            if (!selfChecked) {
                                selfChecked = true
                                onAwardXp(10)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("speaking_self_check_button")
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = if (selfChecked) JadeSuccess else MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text(if (selfChecked) "✓ +10 XP Recorded" else strings.selfCheckPassed)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = {
                                phraseIndex = if (phraseIndex > 0) phraseIndex - 1 else practicePhrases.lastIndex
                                selfChecked = false
                                recognizer.resetText()
                            }
                        ) { Text("Prev") }
                        Button(
                            onClick = {
                                phraseIndex = (phraseIndex + 1) % practicePhrases.size
                                selfChecked = false
                                recognizer.resetText()
                            }
                        ) { Text(strings.nextQuestion) }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReadingStoriesTab(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    val passages = remember {
        ReadingListeningWorkplaceContent.readingPassages + AdvancedCoursesContent.expandedReadingPassages
    }
    val answers = remember { mutableStateListOf<Pair<String, Int>>() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(passages, key = { it.id }) { story ->
            val chosen = answers.firstOrNull { it.first == story.id }?.second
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
                        Column(modifier = Modifier.weight(1f)) {
                            GoldBadge(text = story.level)
                            Spacer(Modifier.height(4.dp))
                            Text(story.titleJa, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (language == AppLanguage.MALAYALAM) story.titleMl else story.titleEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        TtsAudioControls(textJa = story.bodyJa, ttsStatus = ttsStatus, strings = strings, onSpeak = onSpeak, compact = true)
                    }

                    Text(story.bodyJa, style = MaterialTheme.typography.bodyLarge)
                    Text(story.bodyReading, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        story.keyVocab.forEach { (jp, en) ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text("$jp: $en", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp))
                            }
                        }
                    }

                    if (chosen != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(story.translationMl, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                Text(story.translationEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }

                    Text(
                        text = if (language == AppLanguage.MALAYALAM) story.questionMl else story.questionEn,
                        style = MaterialTheme.typography.titleSmall
                    )

                    story.options.forEachIndexed { idx, opt ->
                        val isCorrect = idx == story.correctIndex
                        val bg = when {
                            chosen == null -> MaterialTheme.colorScheme.surface
                            isCorrect -> JadeSuccess.copy(alpha = 0.14f)
                            chosen == idx -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = bg,
                            border = BorderStroke(1.dp, if (chosen != null && isCorrect) JadeSuccess else MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = chosen == null) {
                                    answers.add(story.id to idx)
                                    if (idx == story.correctIndex) onAwardXp(15)
                                }
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WritingBuilderTab(
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    var isFillBlankMode by remember { mutableStateOf(false) }
    val exercises = remember {
        ReadingListeningWorkplaceContent.writingExercises + AdvancedCoursesContent.expandedWritingExercises
    }
    var currentIdx by remember { mutableIntStateOf(0) }
    val exercise = exercises[currentIdx]
    val selectedTiles = remember(exercise.id) { mutableStateListOf<Int>() }
    var checkState by remember(exercise.id) { mutableStateOf<Boolean?>(null) }

    val fillExercises = remember { AdvancedCoursesContent.fillInTheBlankExercises }
    var fillIdx by remember { mutableIntStateOf(0) }
    val fillItem = fillExercises[fillIdx]
    var fillSelectedOption by remember(fillItem.id) { mutableStateOf<String?>(null) }

    val builtSentence = selectedTiles.joinToString("") { exercise.tiles[it] }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = !isFillBlankMode,
                    onClick = { isFillBlankMode = false },
                    label = { Text("${strings.sentenceOrder} (${exercises.size})") },
                    modifier = Modifier.testTag("writing_mode_order")
                )
                FilterChip(
                    selected = isFillBlankMode,
                    onClick = { isFillBlankMode = true },
                    label = { Text("${strings.fillInTheBlank} (${fillExercises.size})") },
                    modifier = Modifier.testTag("writing_mode_fill")
                )
            }
        }

        if (isFillBlankMode) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GoldBadge(text = "${fillItem.level} • ${fillIdx + 1}/${fillExercises.size}")
                            TtsAudioControls(textJa = fillItem.completedSentenceJa, ttsStatus = ttsStatus, strings = strings, onSpeak = onSpeak, compact = true)
                        }
                        Text(
                            text = if (language == AppLanguage.MALAYALAM) fillItem.promptMl else fillItem.promptEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (fillSelectedOption == fillItem.correctAnswer) fillItem.completedSentenceJa else fillItem.sentenceWithBlankJa,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                        fillItem.options.forEach { option ->
                            val isChosen = fillSelectedOption == option
                            val isCorrect = option == fillItem.correctAnswer
                            val bg = when {
                                fillSelectedOption == null -> MaterialTheme.colorScheme.surface
                                isCorrect -> JadeSuccess.copy(alpha = 0.14f)
                                isChosen -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bg,
                                border = BorderStroke(1.dp, if (fillSelectedOption != null && isCorrect) JadeSuccess else MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = fillSelectedOption == null) {
                                        fillSelectedOption = option
                                        if (option == fillItem.correctAnswer) onAwardXp(15)
                                    }
                            ) {
                                Text(option, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(12.dp))
                            }
                        }
                        if (fillSelectedOption != null) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = if (fillSelectedOption == fillItem.correctAnswer) "✓ Correct (+15 XP)" else "Correct answer: ${fillItem.correctAnswer}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (fillSelectedOption == fillItem.correctAnswer) JadeSuccess else MaterialTheme.colorScheme.error
                                    )
                                    Text(
                                        text = if (language == AppLanguage.MALAYALAM) fillItem.explanationMl else fillItem.explanationEn,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Button(
                                onClick = {
                                    fillIdx = (fillIdx + 1) % fillExercises.size
                                    fillSelectedOption = null
                                }
                            ) {
                                Text(strings.nextQuestion)
                            }
                        }
                    }
                }
            }
        } else {
            item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        GoldBadge(text = "${exercise.level} • ${currentIdx + 1}/${exercises.size}")
                        TtsAudioControls(textJa = exercise.expectedSentenceJa, ttsStatus = ttsStatus, strings = strings, onSpeak = onSpeak, compact = true)
                    }
                    Text(
                        text = if (language == AppLanguage.MALAYALAM) exercise.promptMl else exercise.promptEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text("Romaji hint: ${exercise.hintRomaji}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(
                            1.5.dp,
                            when (checkState) {
                                true -> JadeSuccess
                                false -> MaterialTheme.colorScheme.error
                                null -> MaterialTheme.colorScheme.outline
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = builtSentence.ifBlank { "Tap word tiles below in order..." },
                                style = MaterialTheme.typography.titleMedium,
                                color = if (builtSentence.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        exercise.tiles.forEachIndexed { idx, tile ->
                            val used = selectedTiles.contains(idx)
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (used) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primaryContainer,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .clickable {
                                        checkState = null
                                        if (used) selectedTiles.remove(idx) else selectedTiles.add(idx)
                                    }
                                    .testTag("writing_tile_$idx")
                            ) {
                                Text(
                                    text = tile,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (used) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }

                    if (checkState != null) {
                        Text(
                            text = if (checkState == true) "✓ Perfect! ${exercise.expectedSentenceJa} (+15 XP)" else "Expected: ${exercise.expectedSentenceJa}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (checkState == true) JadeSuccess else MaterialTheme.colorScheme.error
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                selectedTiles.clear()
                                checkState = null
                            },
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.resetTiles)
                        }
                        Button(
                            onClick = {
                                val ok = builtSentence == exercise.expectedSentenceJa
                                if (ok && checkState != true) onAwardXp(15)
                                checkState = ok
                            },
                            enabled = selectedTiles.size == exercise.tiles.size,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("check_writing_button")
                        ) {
                            Text(strings.checkAnswer)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        OutlinedButton(
                            onClick = { currentIdx = (currentIdx + 1) % exercises.size }
                        ) {
                            Text(strings.nextQuestion)
                        }
                    }
                }
            }
        }
        }
    }
}
