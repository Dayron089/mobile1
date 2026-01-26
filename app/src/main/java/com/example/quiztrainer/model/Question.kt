package com.example.quiztrainer.model

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

val sampleQuestions = listOf(
    Question(
        text = "Ключевое слово для объявления переменной только для чтения в Kotlin?",
        options = listOf("var", "val", "const", "let"),
        correctAnswerIndex = 1
    ),
    Question(
        text = "Какая функция используется для вывода текста в консоль?",
        options = listOf("console.log()", "printLine()", "println()", "System.out()"),
        correctAnswerIndex = 2
    ),
    Question(
        text = "Как определить функцию в Kotlin?",
        options = listOf("def", "func", "function", "fun"),
        correctAnswerIndex = 3
    ),
    Question(
        text = "Что используется для безопасного вызова (null-safe) в Kotlin?",
        options = listOf("!!", "?.", "?:", "&&"),
        correctAnswerIndex = 1
    ),
    Question(
        text = "Для чего в первую очередь используется 'Data Class'?",
        options = listOf("Хранение состояния", "Наследование", "Хранение данных", "Потоки (Threading)"),
        correctAnswerIndex = 2
    )
)
