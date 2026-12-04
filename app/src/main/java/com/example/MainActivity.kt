package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ui.NihongoAcademyRoot
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        val app = application as NihongoAcademyApp
        MainViewModel.Factory(
            repository = app.repository,
            preferencesManager = app.preferencesManager,
            audioManager = app.audioManager
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NihongoAcademyRoot(viewModel = viewModel)
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.stopSpeaking()
    }
}
