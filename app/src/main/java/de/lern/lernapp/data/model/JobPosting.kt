package de.lern.lernapp.data.model

data class JobPosting(
    val id: String,
    val title: String,
    val company: String,
    val location: String,
    val description: String,
    val salary: String?,
    val portalSource: String, // e.g. "StepStone", "Indeed", "LinkedIn", "Direct"
    val applyUrl: String,
    val applyEmail: String?,
    val matchScore: Int = 0,
    val requiredSkills: List<String> = emptyList(),
    val postedDate: String = "Today",
    val logoUrl: String? = null
)
