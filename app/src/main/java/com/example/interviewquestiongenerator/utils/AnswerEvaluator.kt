package com.example.interviewquestiongenerator.utils

data class ScoringResult(
    val score: Int,           // 0-100
    val level: String,        // Beginner, Intermediate, Advanced, Expert
    val feedback: String,     // Feedback message
    val matchedKeywords: List<String>,
    val missingKeywords: List<String>
)

class AnswerEvaluator {

    fun evaluateAnswer(userAnswer: String, correctAnswer: String): ScoringResult {

        if (userAnswer.trim().isEmpty()) {
            return ScoringResult(
                score = 0,
                level = "No Answer",
                feedback = "Please enter an answer to evaluate.",
                matchedKeywords = emptyList(),
                missingKeywords = emptyList()
            )
        }

        val keywords = extractKeywords(correctAnswer)
        val userAnswerLower = userAnswer.lowercase().trim()

        val matchedKeywords = keywords.filter { keyword ->
            userAnswerLower.contains(keyword.lowercase())
        }

        val score = if (keywords.isEmpty()) {
            50
        } else {
            (matchedKeywords.size * 100) / keywords.size
        }

        val missingKeywords =
            keywords.minus(matchedKeywords.toSet()).toList()

        val level = when {
            score >= 90 -> "Expert"
            score >= 75 -> "Advanced"
            score >= 60 -> "Intermediate"
            score >= 40 -> "Beginner"
            else -> "Poor"
        }

        val feedback = generateFeedback(
            score,
            matchedKeywords,
            missingKeywords
        )

        return ScoringResult(
            score = score,
            level = level,
            feedback = feedback,
            matchedKeywords = matchedKeywords,
            missingKeywords = missingKeywords
        )
    }

    private fun extractKeywords(text: String): List<String> {
        return text.split(Regex("[,;.\\s()\\-:]"))
            .map { it.trim() }
            .filter { it.length > 3 && !isCommonWord(it) }
            .distinct()
            .take(10)
    }

    private fun isCommonWord(word: String): Boolean {

        val commonWords = setOf(
            "the", "and", "for", "with", "that", "from", "this", "which",
            "class", "function", "method", "variable", "object", "data",
            "used", "type", "through", "such", "where", "when"
        )

        return commonWords.contains(word.lowercase())
    }

    private fun generateFeedback(
        score: Int,
        matchedKeywords: List<String>,
        missingKeywords: List<String>
    ): String {

        return buildString {

            when {
                score >= 90 ->
                    append("🌟 Excellent answer! You've covered all key points.")

                score >= 75 ->
                    append("👍 Great answer! You covered most important concepts.")

                score >= 60 ->
                    append("📚 Good attempt! You mentioned several key points.")

                score >= 40 ->
                    append("💡 Partial understanding. You mentioned some key concepts.")

                else ->
                    append("🤔 Your answer needs more detail and key concepts.")
            }

            if (missingKeywords.isNotEmpty()) {
                append("\n\nKey concepts to include: ")
                append(missingKeywords.take(3).joinToString(", "))
            }
        }
    }
}