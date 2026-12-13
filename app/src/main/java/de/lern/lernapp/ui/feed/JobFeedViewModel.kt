package de.lern.lernapp.ui.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.data.repository.JobRepository
import de.lern.lernapp.data.repository.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JobFeedViewModel(
    private val jobRepository: JobRepository = JobRepository(),
    private val profileRepository: UserProfileRepository = UserProfileRepository()
) : ViewModel() {

    private val _jobsState = MutableStateFlow<List<JobPosting>>(emptyList())
    val jobsState: StateFlow<List<JobPosting>> = _jobsState.asStateFlow()

    private val _searchQuery = MutableStateFlow("Android")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _locationQuery = MutableStateFlow("Germany")
    val locationQuery: StateFlow<String> = _locationQuery.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        performSearch()
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        performSearch()
    }

    fun onLocationQueryChanged(location: String) {
        _locationQuery.value = location
        performSearch()
    }

    fun performSearch() {
        viewModelScope.launch {
            _isLoading.value = true
            val profile = profileRepository.getCurrentProfile()
            val results = jobRepository.searchJobs(_searchQuery.value, _locationQuery.value, profile)
            _jobsState.value = results
            _isLoading.value = false
        }
    }
}
