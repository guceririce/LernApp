package de.lern.lernapp.ui.tracker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.lern.lernapp.data.model.ApplicationStatus
import de.lern.lernapp.data.model.JobApplication
import de.lern.lernapp.data.repository.ApplicationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackerViewModel(
    private val repository: ApplicationRepository? = null
) : ViewModel() {

    private val _applications = MutableStateFlow<List<JobApplication>>(emptyList())
    val applications: StateFlow<List<JobApplication>> = _applications.asStateFlow()

    init {
        loadApplications()
    }

    fun loadApplications() {
        viewModelScope.launch {
            repository?.allApplications?.collect { list ->
                _applications.value = list
            }
        }
    }

    fun updateStatus(application: JobApplication, newStatus: ApplicationStatus) {
        viewModelScope.launch {
            repository?.updateApplication(application.copy(status = newStatus))
        }
    }

    fun deleteApplication(id: String) {
        viewModelScope.launch {
            repository?.deleteApplication(id)
        }
    }
}
