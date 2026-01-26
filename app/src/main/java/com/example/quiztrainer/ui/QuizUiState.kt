package com.example.quiztrainer.ui

import com.example.quiztrainer.model.Question

enum class QuizScreen {
    Welcome,
    Question,
    Result
}

data class QuizUiState(
    val currentScreen: QuizScreen = QuizScreen.Welcome,
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val score: Int = 0,
    val questions: List<Question> = emptyList(),
    val isQuizFinished: Boolean = false
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)

    val progress: String
        get() = "Вопрос ${currentQuestionIndex + 1} из ${questions.size}"

    val finalScorePercentage: Int
        get() = if (questions.isNotEmpty()) (score * 100) / questions.size else 0

    val feedbackMessage: String
        get() = when {
            finalScorePercentage > 80 -> "Отлично! Вы настоящий профи!"
            finalScorePercentage >= 50 -> "Хорошая работа! Продолжайте практиковаться."
            else -> "Не сдавайтесь! Попробуйте еще раз."
        }
}
