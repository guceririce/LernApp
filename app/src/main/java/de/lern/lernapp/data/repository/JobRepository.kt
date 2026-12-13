package de.lern.lernapp.data.repository

import de.lern.lernapp.data.api.MockJobSearchApi
import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.data.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class JobRepository {

    private val _jobs = MutableStateFlow<List<JobPosting>>(emptyList())
    val jobs: Flow<List<JobPosting>> = _jobs

    /**
     * Searches jobs and calculates candidate match score for each posting.
     */
    suspend fun searchJobs(query: String, location: String, userProfile: UserProfile): List<JobPosting> {
        val sampleList = MockJobSearchApi.getSampleJobs()

        val filtered = if (query.isBlank() && location.isBlank()) {
            sampleList
        } else {
            sampleList.filter { job ->
                val matchesQuery = query.isBlank() ||
                        job.title.contains(query, ignoreCase = true) ||
                        job.description.contains(query, ignoreCase = true) ||
                        job.company.contains(query, ignoreCase = true)

                val matchesLocation = location.isBlank() ||
                        job.location.contains(location, ignoreCase = true)

                matchesQuery && matchesLocation
            }
        }

        val scoredJobs = filtered.map { job ->
            val score = CoverLetterGenerator.calculateMatchScore(job, userProfile)
            job.copy(matchScore = score)
        }.sortedByDescending { it.matchScore }

        _jobs.value = scoredJobs
        return scoredJobs
    }
}
