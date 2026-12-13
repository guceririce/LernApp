# LernApp

Eine Android-Lern-App, die umfangreiche Schul- und Vorlesungsskripte (PDF) analysiert, die wichtigsten prüfungsrelevanten Themen herausfiltert und gezielte Prüfungsfragen daraus generiert – damit du nicht das komplette Skript auswendig lernen musst (ähnlich dem Konzept von Syntea).

## Warum LernApp?

Vor Klausuren bleibt oft zu wenig Zeit, um Dutzende Seiten Skript komplett durchzuarbeiten. **LernApp** extrahiert die zentralen Themen aus deinen Unterlagen und verwandelt sie direkt in interaktive Übungs- und Prüfungsfragen für gezieltes Lernen.

## Funktionen

- **PDF-Skript-Upload:** Schul- und Unterrichtsskripte direkt als PDF in die App laden.
- **Relevanz-Filter:** Automatische Erkennung und Zusammenfassung der wichtigsten prüfungsrelevanten Kernthemen.
- **KI-gestützte Prüfungsfragen:** Generierung gezielter Verständnis- und Klausurfragen passend zum hochgeladenen Skript.
- **Kamera-Erfassung:** Gedruckte Arbeitsblätter oder Tafelbilder direkt abfotografieren.
- **Lokale Speicherung:** Lernstände und Inhalte werden lokal auf dem Gerät gespeichert.

## Screenshots

| PDF-Upload | Kernthemen | Prüfungsfragen |
| :---: | :---: | :---: |
| ![Upload](docs/screenshots/upload.png) | ![Themen](docs/screenshots/topics.png) | ![Quiz](docs/screenshots/quiz.png) |

## Tech-Stack

- **Sprache & UI:** Kotlin, Jetpack Compose (Material 3), Navigation Compose
- **Architektur:** Lifecycle ViewModel
- **PDF & Web-Rendering:** PDF.js, Android WebView (Tailwind, Google Fonts)
- **Netzwerk & API:** Retrofit, OkHttp, Gson
- **Lokale Datenbank:** Room (`room-runtime`, `room-ktx`)
- **Zielplattform:** Android 8.0+ (`minSdk = 26`, `targetSdk = 35`, Java 17)

## Voraussetzungen & Berechtigungen

- **Android Studio** (aktuell, mit JDK 17)
- **Internetverbindung (`INTERNET`):** Erforderlich für die Fragen-/Themen-Generierung sowie Web-Bibliotheken (PDF.js, Tailwind, Google Fonts)
- **Kamera (`CAMERA`):** Optional zum Abfotografieren von Lernunterlagen
- *(Optional je nach Backend)* API-Key für den verwendeten KI-Dienst

## Installation & Start

1. Repository klonen:
   ```bash
   git clone https://github.com<dein-nutzername>/LernApp.git
   ```
2. Projekt in **Android Studio** öffnen und **Gradle Sync** abwarten.
3. Falls ein API-Key genutzt wird, diesen sicher über `local.properties` (nicht ins Git-Repository committen) hinterlegen.
4. App auf einem Android-Gerät oder Emulator (ab Android 8.0) starten.

## Projektstruktur

```text
app/src/main/
├── java/de/lern/lernapp/
│   └── MainActivity.kt      # Einstiegspunkt, PDF-/Kamera-Steuerung
├── assets/                  # Web-Oberfläche & PDF.js-Integration
└── AndroidManifest.xml      # App-Konfiguration & Berechtigungen
```

## Status & Lizenz

- **Status:** Version 1.0 – Prototyp / in aktiver Entwicklung
- **Lizenz:** [MIT](LICENSE) *(bei privatem Repository durch „Alle Rechte vorbehalten“ ersetzen)*
