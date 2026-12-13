package de.lern.lernapp.data.repository

import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.data.model.UserProfile
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CoverLetterGenerator {

    private val STOP_WORDS = setOf(
        "und", "die", "der", "das", "den", "dem", "des", "ein", "eine", "einer", "eines",
        "mit", "für", "von", "zu", "im", "in", "auf", "an", "bei", "ist", "sind", "wir",
        "sie", "ihre", "ihr", "einen", "aus", "über", "als", "um", "auch", "oder",
        "dass", "sowie", "and", "or", "the", "a", "for", "with", "at",
        "to", "from", "of", "are", "you", "your", "our", "we", "be", "by"
    )

    /**
     * Extracts meaningful keywords from job description by filtering stop words and punctuation.
     */
    fun extractKeywords(description: String): List<String> {
        val rawTokens = description.lowercase(Locale.ROOT)
            .replace(Regex("[^a-zA-Z0-9äöüß+#\\-\\s]"), " ")
            .split(Regex("\\s+"))

        return rawTokens
            .filter { token -> token.length >= 3 && !STOP_WORDS.contains(token) }
            .distinct()
    }

    /**
     * Calculates match score (0-100) based on user profile skills found in job posting.
     */
    fun calculateMatchScore(posting: JobPosting, userProfile: UserProfile): Int {
        val jobText = (posting.title + " " + posting.description + " " + posting.requiredSkills.joinToString(" "))
            .lowercase(Locale.ROOT)

        var matchedCount = 0
        val totalSkills = userProfile.skills.size.coerceAtLeast(1)

        for (skill in userProfile.skills) {
            if (jobText.contains(skill.lowercase(Locale.ROOT))) {
                matchedCount++
            }
        }

        var titleBonus = 0
        val titleWords = userProfile.targetTitle.lowercase(Locale.ROOT).split(" ")
        for (word in titleWords) {
            if (word.length > 3 && posting.title.lowercase(Locale.ROOT).contains(word)) {
                titleBonus += 15
            }
        }

        val baseScore = ((matchedCount.toDouble() / totalSkills.toDouble()) * 70).toInt()
        return (baseScore + titleBonus).coerceIn(40, 98)
    }

    /**
     * Generates a tailored Cover Letter (Anschreiben) highlighting matching keywords and attached documents.
     */
    fun generateCoverLetter(posting: JobPosting, userProfile: UserProfile): String {
        val currentDate = SimpleDateFormat("dd.MM.yyyy", Locale.GERMANY).format(Date())
        val extractedKeywords = extractKeywords(posting.description)

        val matchingSkills = userProfile.skills.filter { skill ->
            posting.description.contains(skill, ignoreCase = true) ||
            posting.requiredSkills.any { req -> req.contains(skill, ignoreCase = true) }
        }

        val keyHighlights = if (matchingSkills.isNotEmpty()) {
            matchingSkills.take(5).joinToString(", ")
        } else {
            userProfile.skills.take(4).joinToString(", ")
        }

        val topJobRequirements = extractedKeywords.filter { it.length > 4 }.take(4).joinToString(", ") { word ->
            word.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.GERMANY) else it.toString() }
        }

        val docNames = userProfile.attachedDocuments.joinToString(", ") { it.name }

        return """
            ${userProfile.fullName}
            E-Mail: ${userProfile.email} | Tel: ${userProfile.phone}
            
            An: ${posting.company}
            Betreff: Bewerbung als ${posting.title} (Portal: ${posting.portalSource})
            Datum: $currentDate

            Sehr geehrte Damen und Herren,

            mit großer Begeisterung bewerbe ich mich auf die Position als ${posting.title} bei ${posting.company}.

            Aufgrund meiner fundierten Erfahrung im Bereich ${userProfile.targetTitle} passe ich hervorragend zu Ihrem Anforderungsprofil. Insbesondere bei den Qualifikationen $keyHighlights sowie $topJobRequirements bringe ich fundierte Praxiskenntnisse mit.

            In meinen bisherigen Projekten habe ich stets nach modernsten Qualitätsstandards gearbeitet. Zuverlässige Architektur, performante Implementierung und eine proaktive Arbeitsweise zeichnen meine Arbeitsweise aus.

            Anbei übersende ich Ihnen meine vollständigen Bewerbungsunterlagen ($docNames) als Anlagen zur Prüfung meiner Qualifikationen.

            Über die Gelegenheit zu einem persönlichen Kennenlernen freue ich mich sehr.

            Mit freundlichen Grüßen

            ${userProfile.fullName}
        """.trimIndent()
    }
}
