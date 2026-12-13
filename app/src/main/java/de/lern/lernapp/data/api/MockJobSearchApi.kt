package de.lern.lernapp.data.api

import de.lern.lernapp.data.model.JobPosting

object MockJobSearchApi {

    fun getSampleJobs(): List<JobPosting> {
        return listOf(
            JobPosting(
                id = "stepstone_101",
                title = "Senior Android Developer (m/w/d)",
                company = "BMW Group",
                location = "Munich / Remote",
                description = "Wir suchen einen erfahrenen Senior Android Entwickler für unsere ConnectedDrive Platforms. Anforderungen: Kotlin, Jetpack Compose, Coroutines, Flow, Clean Architecture, MVVM, Unit Testing und CI/CD Pipelines. Erfahrung mit Bluetooth/CAN-Bus Schnittstellen ist von Vorteil.",
                salary = "75.000 € - 90.000 € / Jahr",
                portalSource = "StepStone",
                applyUrl = "https://www.stepstone.de/jobs/Android-Developer.html",
                applyEmail = "careers@bmwgroup.com",
                requiredSkills = listOf("Kotlin", "Jetpack Compose", "Coroutines", "Clean Architecture", "MVVM"),
                postedDate = "Heute",
                logoUrl = "https://logo.clearbit.com/bmwgroup.com"
            ),
            JobPosting(
                id = "indeed_202",
                title = "Android Mobile Engineer - Mobile Banking App",
                company = "N26 Bank GmbH",
                location = "Berlin / Hybrid",
                description = "Building next-generation digital banking features for millions of users worldwide. Requirements: Expert in Kotlin, Android SDK, Jetpack Compose, Room Database, Retrofit, Dependency Injection (Hilt/Koin), Reactive programming, Security & Cryptography.",
                salary = "70.000 € - 85.000 € / Jahr",
                portalSource = "Indeed",
                applyUrl = "https://de.indeed.com/viewjob?jk=n26android",
                applyEmail = "jobs@n26.com",
                requiredSkills = listOf("Kotlin", "Jetpack Compose", "Room", "Retrofit", "REST API", "Git"),
                postedDate = "Gestern",
                logoUrl = "https://logo.clearbit.com/n26.com"
            ),
            JobPosting(
                id = "linkedin_303",
                title = "Lead Mobile Software Developer (Android & Cross-Platform)",
                company = "SAP SE",
                location = "Walldorf / Remote",
                description = "Gestaltung von B2B Mobile Software. Erforderlich: Tiefgehendes Verständnis von Android UI Frameworks, Jetpack Compose, Kotlin, REST Services, Material Design Guidelines, Agile/Scrum Methodik.",
                salary = "80.000 € - 98.000 € / Jahr",
                portalSource = "LinkedIn",
                applyUrl = "https://www.linkedin.com/jobs/view/sap-android-lead",
                applyEmail = "recruiting@sap.com",
                requiredSkills = listOf("Kotlin", "Android SDK", "Jetpack Compose", "Material Design", "Agile"),
                postedDate = "Vor 2 Tagen",
                logoUrl = "https://logo.clearbit.com/sap.com"
            ),
            JobPosting(
                id = "xing_404",
                title = "Junior / Mid-Level Android App Entwickler (m/w/d)",
                company = "Zalando SE",
                location = "Berlin",
                description = "Weiterentwicklung der Zalando Fashion Shopping App. Du arbeitest in einem agilen Team mit Kotlin, Coroutines, Jetpack UI, GraphQL/REST APIs, Git und Jenkins. Gute Deutsch- und Englischkenntnisse erforderlich.",
                salary = "58.000 € - 68.000 € / Jahr",
                portalSource = "Xing",
                applyUrl = "https://jobs.zalando.com/de/jobs/zalando-android-dev",
                applyEmail = "jobs@zalando.de",
                requiredSkills = listOf("Kotlin", "Android SDK", "REST API", "Git", "Coroutines"),
                postedDate = "Vor 3 Tagen",
                logoUrl = "https://logo.clearbit.com/zalando.com"
            ),
            JobPosting(
                id = "direct_505",
                title = "Mobile App Developer - Android (m/f/d)",
                company = "Siemens AG",
                location = "Nürnberg / Hybrid",
                description = "Entwicklung industrieller IoT Steuerungs-Apps auf Android Basis. Kenntnisse in Kotlin, Java, Room Database, SQLite, Bluetooth Low Energy (BLE) und Android NDK erwünscht.",
                salary = "65.000 € - 80.000 € / Jahr",
                portalSource = "Direct Portal",
                applyUrl = "https://jobs.siemens.com/careers/android-iot",
                applyEmail = "bewerbung@siemens.com",
                requiredSkills = listOf("Kotlin", "Java", "Room", "SQLite", "Android SDK"),
                postedDate = "Vor 4 Tagen",
                logoUrl = "https://logo.clearbit.com/siemens.com"
            )
        )
    }
}
