package com.example.core.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class TtsStatus {
    INITIALIZING,
    READY_JAPANESE,
    UNAVAILABLE
}

/**
 * Genuine Android TextToSpeech controller configured for Japanese (ja-JP).
 * Transparently reports TTS availability and never claims synthetic speech is a human recording.
 */
class JapaneseAudioManager(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null

    private val _status = MutableStateFlow(TtsStatus.INITIALIZING)
    val status: StateFlow<TtsStatus> = _status.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
        } catch (_: Exception) {
            _status.value = TtsStatus.UNAVAILABLE
        }
    }

    override fun onInit(initStatus: Int) {
        if (initStatus != TextToSpeech.SUCCESS) {
            _status.value = TtsStatus.UNAVAILABLE
            return
        }
        val engine = tts ?: run {
            _status.value = TtsStatus.UNAVAILABLE
            return
        }
        val result = engine.setLanguage(Locale.JAPAN)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            _status.value = TtsStatus.UNAVAILABLE
        } else {
            _status.value = TtsStatus.READY_JAPANESE
            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                }
            })
        }
    }

    fun speak(japaneseText: String, speed: Float = 1.0f) {
        val engine = tts ?: return
        if (_status.value != TtsStatus.READY_JAPANESE) return
        if (japaneseText.isBlank()) return

        engine.setSpeechRate(speed.coerceIn(0.5f, 1.5f))
        engine.speak(
            japaneseText,
            TextToSpeech.QUEUE_FLUSH,
            null,
            UUID.randomUUID().toString()
        )
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
