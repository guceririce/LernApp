package de.lern.lernapp.data.model

data class DocumentAttachment(
    val id: String,
    val name: String,
    val uriString: String,
    val type: DocumentType,
    val dateAdded: Long = System.currentTimeMillis()
)

enum class DocumentType {
    RESUME,
    CERTIFICATE,
    TRANSCRIPT,
    REFERENCE,
    OTHER
}
