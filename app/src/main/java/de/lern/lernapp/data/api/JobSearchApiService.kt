package de.lern.lernapp.data.api

import de.lern.lernapp.data.model.JobPosting
import retrofit2.http.GET
import retrofit2.http.Query

interface JobSearchApiService {

    @GET("v1/jobs/search")
    suspend fun searchJobs(
        @Query("what") query: String,
        @Query("where") location: String = "Germany",
        @Query("page") page: Int = 1
    ): List<JobPosting>
}
