# RainShot X

Android Kotlin app for user-consented screen capture and recording, with Shizuku connection diagnostics.

## Features
- Shizuku binder and permission status; optional permission request.
- User-approved one-shot PNG screenshot capture.
- User-approved MP4 screen recording with a Stop action in the app.
- In-app list of RainShot X screenshots and recordings; tap to open in a compatible viewer.
- Media is saved in `Pictures/RainShotX` and `Movies/RainShotX` using MediaStore.

## Build
- Android Studio, JDK 17, Android SDK 35.
- Open this folder as a Gradle project and build the `app` debug variant.
- Install Shizuku separately if you want its status/permission integration. Capture itself uses Android MediaProjection and does not require Shizuku.

## Android behavior and limitations
Android displays the MediaProjection consent prompt for each capture session. Apps that set `FLAG_SECURE` and DRM-protected content remain protected; this app does not bypass those restrictions. Screen recording has no audio capture in this version. The app does not include a floating overlay button yet.

## Package
`com.amad.rainshotx`
