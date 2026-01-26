package com.example.quiztrainer.ui

import androidx.lifecycle.ViewModel
import com.example.quiztrainer.model.sampleQuestions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState(questions = sampleQuestions))
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun startQuiz() {
        _uiState.update { 
            it.copy(
                currentScreen = QuizScreen.Question,
                currentQuestionIndex = 0,
                selectedOptionIndex = null,
                score = 0,
                isQuizFinished = false
            ) 
        }
    }

    fun selectOption(index: Int) {
        _uiState.update { it.copy(selectedOptionIndex = index) }
    }

    fun moveToNextQuestion() {
        _uiState.update { currentState ->
            val isCorrect = currentState.selectedOptionIndex == currentState.currentQuestion?.correctAnswerIndex
            val newScore = if (isCorrect) currentState.score + 1 else currentState.score
            val nextIndex = currentState.currentQuestionIndex + 1

            if (nextIndex < currentState.questions.size) {
                currentState.copy(
                    currentQuestionIndex = nextIndex,
                    selectedOptionIndex = null,
                    score = newScore
                )
            } else {
                currentState.copy(
                    currentScreen = QuizScreen.Result,
                    score = newScore,
                    isQuizFinished = true
                )
            }
        }
    }

    fun resetQuiz() {
        _uiState.update { 
            QuizUiState(
                questions = sampleQuestions,
                currentScreen = QuizScreen.Welcome 
            ) 
        }
    }
}
