# Vedio AI

Android app starter for an AI video creation experience.

## Features
- Prompt-based video creation interface
- Cinematic, Anime and Realistic style selection
- 16:9, 9:16 and 1:1 aspect ratios
- Duration selection
- My Videos and Profile screens
- GitHub Actions workflow to build a debug APK

## Build
Run `gradle assembleDebug` with JDK 17 and Gradle 8.9.

The current app is a UI starter. Actual video generation requires a video-generation provider and a secure backend API. Do not put provider secret keys in the Android app.
