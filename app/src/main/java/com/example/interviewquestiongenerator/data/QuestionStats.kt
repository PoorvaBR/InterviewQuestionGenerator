package com.example.interviewquestiongenerator.data

data class QuestionStats(
    val categoryName: String,
    val totalQuestions: Int,
    val viewedQuestions: Int,
    val easyCount: Int,
    val mediumCount: Int,
    val hardCount: Int
)

