package de.lern.lernapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_applications")
data class JobApplication(
    @PrimaryKey val id: String,
    val jobId: String,
    val jobTitle: String,
    val company: String,
    val location: String,
    val portalSource: String,
    val applyUrl: String,
    val applyEmail: String?,
    val matchScore: Int,
    val status: ApplicationStatus = ApplicationStatus.SAVED,
    val appliedDate: Long = System.currentTimeMillis(),
    val customCoverLetter: String = "",
    val attachedDocNames: String = "",
    val notes: String = ""
)

enum class ApplicationStatus {
    SAVED,
    APPLIED,
    INTERVIEWING,
    OFFER,
    REJECTED
}
