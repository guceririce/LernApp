package de.lern.lernapp.data.repository

import de.lern.lernapp.data.model.DocumentAttachment
import de.lern.lernapp.data.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class UserProfileRepository {

    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: Flow<UserProfile> = _userProfile

    fun getCurrentProfile(): UserProfile {
        return _userProfile.value
    }

    fun updateProfile(newProfile: UserProfile) {
        _userProfile.value = newProfile
    }

    fun addDocument(document: DocumentAttachment) {
        val current = _userProfile.value
        val updatedDocs = current.attachedDocuments + document
        _userProfile.value = current.copy(attachedDocuments = updatedDocs)
    }

    fun removeDocument(documentId: String) {
        val current = _userProfile.value
        val updatedDocs = current.attachedDocuments.filter { it.id != documentId }
        _userProfile.value = current.copy(attachedDocuments = updatedDocs)
    }
}
