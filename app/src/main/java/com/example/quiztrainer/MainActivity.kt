package com.example.quiztrainer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.quiztrainer.ui.QuizApp
import com.example.quiztrainer.ui.QuizViewModel
import com.example.quiztrainer.ui.theme.QuizTrainerTheme

class MainActivity : ComponentActivity() {
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuizTrainerTheme {
                QuizApp(viewModel)
            }
        }
    }
}
