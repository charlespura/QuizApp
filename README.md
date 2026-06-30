# 🧠 QuizApp

A modern, lifecycle-aware Android quiz application built using Java/Kotlin and the Android Jetpack suite. This app is designed to provide a seamless, interactive learning experience.

## 🛠️ How It Works (The Technical Flow)

This app doesn't just show text on a screen; it uses a sophisticated architecture to ensure performance and reliability. Here is the step-by-step logic:

### 1. The Container (MainActivity & Fragments)
Instead of using many different screens (Activities), your app uses a **Single Activity Architecture** with `androidx.fragment`. 
*   **How:** The `MainActivity` acts as a host. When you move from the "Start Screen" to the "Quiz Screen," the app simply swaps one `Fragment` for another. This makes the app feel much faster and uses less battery.

### 2. The UI Layer (CardView & Material Design)
*   **How:** Questions are wrapped in `androidx.cardview`. This provides the "elevated" look with shadows, making the questions stand out. 
*   **Visuals:** It uses `VectorDrawables` for icons, ensuring that graphics look sharp and never pixelated, regardless of the screen size.

### 3. The "Brain" (ViewModel & LiveData)
This is the most important part of your code (`androidx.lifecycle`).
*   **State Persistence:** Because you are using `ViewModel`, the quiz doesn't reset if the user rotates their phone. The current question and score are stored in a memory space that survives configuration changes.
*   **Reactive UI:** Using `LiveData`, the UI "observes" the data. When the score increases in the background, the text on the screen updates **automatically** without needing to refresh the whole page.

### 4. Navigation & Layout
*   **DrawerLayout:** The app includes `androidx.drawerlayout`, which provides a slide-out navigation menu (usually from the left) to access settings, categories, or profile info.
*   **ConstraintLayout:** Every screen is built to be responsive. Whether the user has a small phone or a large tablet, the buttons and text align perfectly.

## 📦 Key Dependencies Explained

*   **AppCompat & Core-Ktx**: Ensures the app runs on older versions of Android (back to API 21) while using modern code features.
*   **SavedStateHandle**: If the user takes a phone call and the system temporarily closes the app, this component saves the quiz progress so they can pick up right where they left off.
*   **Interpolators**: Used for smooth animations when switching between questions or showing correct/incorrect feedback.

## 🚀 Installation

1.  Open **Android Studio Ladybug**.
2.  Import the **QuizApp** project.
3.  Sync Gradle (it will download the AndroidX libraries listed above).
4.  Run on an emulator or physical device with **API 21 or higher**.

## 📝 Project Structure
- `MainActivity`: The entry point.
- `Fragments`: Handle the Start, Quiz, and Result logic.
- `ViewModel`: Manages the score and question logic.
- `Layouts (XML)`: Uses CardViews for a modern look.

---
*Built with Android Jetpack Components*
