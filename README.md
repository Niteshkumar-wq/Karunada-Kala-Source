# Karunada-Kala Source (ಕರುನಾಡ ಕಲಾ ಸೋರ್ಸ್)

A digital platform to preserve and promote Karnataka's rich cultural heritage — connecting traditional artisans with modern audiences.

## 🎭 Features

- **Art Form Explorer** — Browse Yakshagana, Kinnala Toys, Bidriware, Ilkal Weaving, Dollu Kunitha, Channapatna Toys
- **Artisan Map** — Find artisans on Google Maps with Workshop/Performance markers
- **Artisan Profiles** — View details, gallery, and Tap-to-Call functionality
- **Workshop Sign-Up** — Register for Guru-Shishya learning workshops (Firebase)
- **Event Feed** — Upcoming cultural performances and exhibitions
- **AI Cultural Guide** — Gemini-powered Q&A chatbot for Karnataka arts
- **Bilingual** — English + Kannada (ಕನ್ನಡ) support

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Maps | Google Maps Android SDK |
| Backend | Firebase Firestore |
| AI | Google Gemini API |
| Images | Coil |
| Video | ExoPlayer / WebView |

## 🎨 Design

Uses Karnataka flag colors:
- **Yellow** `#F7C948`
- **Red** `#CC2200`

## 🚀 Setup

1. Clone the repository
2. Open in Android Studio (Hedgehog or later)
3. Replace API keys in:
   - `AndroidManifest.xml` → Google Maps API key
   - `GeminiService.kt` → Gemini API key
   - `app/google-services.json` → Your Firebase config
4. Build and run on emulator or device (API 24+)

## 📁 Project Structure

```
app/src/main/java/com/karunadakala/source/
├── KarunadaKalaApp.kt          # Application class
├── MainActivity.kt              # Main activity
├── data/
│   ├── model/Models.kt          # Data classes
│   ├── SampleData.kt            # Seed data
│   ├── repository/              # Repository layer
│   └── service/GeminiService.kt # AI service
└── ui/
    ├── navigation/              # Nav routes & host
    ├── screens/                 # All composable screens
    └── theme/                   # Colors, Typography, Theme
```

## 📜 License

Built for Karnataka cultural preservation. Made with ❤️ for Karnataka.
