package de.lern.lernapp.data.model

data class UserProfile(
    val fullName: String = "Gucer Irice",
    val email: String = "gucer.irice@example.com",
    val phone: String = "+49 170 1234567",
    val targetTitle: String = "Android Developer / Mobile Software Engineer",
    val location: String = "Germany",
    val skills: List<String> = listOf(
        "Kotlin", "Android SDK", "Jetpack Compose", "Coroutines", "Flow",
        "REST API", "Retrofit", "Room", "MVVM", "Clean Architecture",
        "Git", "CI/CD", "Java", "Material Design"
    ),
    val minSalary: String = "60,000 €",
    val yearsExperience: Int = 3,
    val coverLetterIntro: String = "Sehr geehrte Damen und Herren,\n\nmit großem Interesse habe ich Ihre Stellenausschreibung gelesen.",
    val attachedDocuments: List<DocumentAttachment> = listOf(
        DocumentAttachment("1", "Lebenslauf_Gucer_Irice.pdf", "file:///C:/Users/USER/OneDrive/IU Academy/LebNeu/Lebenslauf_Gucer_Irice.pdf", DocumentType.RESUME),
        DocumentAttachment("2", "Zeugnisse_Zertifikate_korrigiert-2.pdf", "file:///C:/Users/USER/OneDrive/IU Academy/LebNeu/Zeugnisse_Zertifikate_korrigiert-2.pdf", DocumentType.CERTIFICATE),
        DocumentAttachment("3", "compressed_merged_Einzelzeugnis+oN.pdf", "file:///C:/Users/USER/OneDrive/IU Academy/Zeugnisse/compressed_merged_Einzelzeugnis+oN.pdf", DocumentType.TRANSCRIPT)
    )
)
