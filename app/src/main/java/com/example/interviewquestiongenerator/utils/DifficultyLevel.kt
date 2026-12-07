package com.example.interviewquestiongenerator.utils

object DifficultyLevel {
    const val EASY = "Easy"
    const val MEDIUM = "Medium"
    const val HARD = "Hard"

    fun getColorResId(difficulty: String): Int = when (difficulty) {
        EASY -> com.example.interviewquestiongenerator.R.color.difficulty_easy
        HARD -> com.example.interviewquestiongenerator.R.color.difficulty_hard
        else -> com.example.interviewquestiongenerator.R.color.difficulty_medium
    }

    fun getAllLevels(): List<String> = listOf(EASY, MEDIUM, HARD)
}

