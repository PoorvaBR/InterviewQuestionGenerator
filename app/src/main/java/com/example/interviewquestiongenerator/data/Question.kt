package com.example.interviewquestiongenerator.data

data class Question(
    val category: String,
    val question: String,
    val answer: String,
    val difficulty: String = "Medium", // Easy, Medium, Hard
    val tags: List<String> = emptyList()
)