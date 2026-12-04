package com.example.core.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SpeechState(
    val isAvailable: Boolean = false,
    val isListening: Boolean = false,
    val recognizedText: String = "",
    val errorMessage: String? = null
)

class JapaneseSpeechRecognizer(private val context: Context) {
    private var recognizer: SpeechRecognizer? = null

    private val _state = MutableStateFlow(
        SpeechState(isAvailable = SpeechRecognizer.isRecognitionAvailable(context.applicationContext))
    )
    val state: StateFlow<SpeechState> = _state.asStateFlow()

    fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(context.applicationContext)) {
            _state.value = SpeechState(
                isAvailable = false,
                isListening = false,
                errorMessage = "Speech recognition unavailable"
            )
            return
        }

        stopListening()
        try {
            val sr = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
            sr.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) {
                    _state.value = _state.value.copy(isListening = true, errorMessage = null)
                }

                override fun onBeginningOfSpeech() = Unit
                override fun onRmsChanged(rmsdB: Float) = Unit
                override fun onBufferReceived(buffer: ByteArray?) = Unit
                override fun onEndOfSpeech() {
                    _state.value = _state.value.copy(isListening = false)
                }

                override fun onError(error: Int) {
                    _state.value = _state.value.copy(
                        isListening = false,
                        errorMessage = "Could not recognize Japanese speech (code $error). Try again or use self-check."
                    )
                }

                override fun onResults(results: Bundle?) {
                    val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val best = matches?.firstOrNull().orEmpty()
                    _state.value = _state.value.copy(
                        isListening = false,
                        recognizedText = best,
                        errorMessage = null
                    )
                }

                override fun onPartialResults(partialResults: Bundle?) {
                    val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val partial = matches?.firstOrNull()
                    if (!partial.isNullOrBlank()) {
                        _state.value = _state.value.copy(recognizedText = partial)
                    }
                }

                override fun onEvent(eventType: Int, params: Bundle?) = Unit
            })

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ja-JP")
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "ja-JP")
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
            }
            recognizer = sr
            _state.value = _state.value.copy(isListening = true, recognizedText = "", errorMessage = null)
            sr.startListening(intent)
        } catch (_: Exception) {
            _state.value = _state.value.copy(
                isAvailable = false,
                isListening = false,
                errorMessage = "Speech recognition unavailable"
            )
        }
    }

    fun stopListening() {
        recognizer?.stopListening()
        recognizer?.destroy()
        recognizer = null
        _state.value = _state.value.copy(isListening = false)
    }

    fun resetText() {
        _state.value = _state.value.copy(recognizedText = "", errorMessage = null)
    }
}
