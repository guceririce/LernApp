package de.lern.lernapp.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.lern.lernapp.data.model.ApplicationStatus
import de.lern.lernapp.data.model.JobApplication
import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.data.model.UserProfile
import de.lern.lernapp.data.repository.ApplicationRepository
import de.lern.lernapp.data.repository.CoverLetterGenerator
import de.lern.lernapp.data.repository.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JobDetailViewModel(
    private val applicationRepository: ApplicationRepository? = null,
    private val profileRepository: UserProfileRepository = UserProfileRepository()
) : ViewModel() {

    private val _userProfile = MutableStateFlow(profileRepository.getCurrentProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    private val _coverLetterText = MutableStateFlow("")
    val coverLetterText: StateFlow<String> = _coverLetterText.asStateFlow()

    fun loadJobDetails(job: JobPosting) {
        val profile = profileRepository.getCurrentProfile()
        _userProfile.value = profile
        _coverLetterText.value = CoverLetterGenerator.generateCoverLetter(job, profile)
    }

    fun updateCustomCoverLetter(text: String) {
        _coverLetterText.value = text
    }

    fun saveJobApplication(job: JobPosting, status: ApplicationStatus = ApplicationStatus.SAVED) {
        viewModelScope.launch {
            val profile = _userProfile.value
            val docNames = profile.attachedDocuments.joinToString(", ") { it.name }

            val application = JobApplication(
                id = job.id,
                jobId = job.id,
                jobTitle = job.title,
                company = job.company,
                location = job.location,
                portalSource = job.portalSource,
                applyUrl = job.applyUrl,
                applyEmail = job.applyEmail,
                matchScore = job.matchScore,
                status = status,
                customCoverLetter = _coverLetterText.value,
                attachedDocNames = docNames
            )

            applicationRepository?.saveApplication(application)
        }
    }
}
