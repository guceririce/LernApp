package de.lern.lernapp.ui.profile

import androidx.lifecycle.ViewModel
import de.lern.lernapp.data.model.DocumentAttachment
import de.lern.lernapp.data.model.DocumentType
import de.lern.lernapp.data.model.UserProfile
import de.lern.lernapp.data.repository.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class ProfileViewModel(
    private val repository: UserProfileRepository = UserProfileRepository()
) : ViewModel() {

    private val _userProfile = MutableStateFlow(repository.getCurrentProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    fun updateProfile(newProfile: UserProfile) {
        _userProfile.value = newProfile
        repository.updateProfile(newProfile)
    }

    fun addDocumentAttachment(name: String, uriString: String, type: DocumentType) {
        val doc = DocumentAttachment(
            id = UUID.randomUUID().toString(),
            name = name,
            uriString = uriString,
            type = type
        )
        repository.addDocument(doc)
        _userProfile.value = repository.getCurrentProfile()
    }

    fun removeDocument(id: String) {
        repository.removeDocument(id)
        _userProfile.value = repository.getCurrentProfile()
    }
}
