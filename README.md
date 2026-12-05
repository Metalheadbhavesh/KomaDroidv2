# PixelDualCamera

**Bringing back the dual-camera experience I missed.**

PixelDualCamera is a personal Android camera project built on the foundations of [KomaDroid](https://github.com/takusan23/KomaDroid).

It started with a simple idea: I used to enjoy the dual-camera experience on my previous phone, but when I moved to a Google Pixel, I couldn't find the same experience I was looking for. Rather than give up on that feature, I decided to see if I could build something of my own.

## Download and installation

**The APK is not currently attached as a GitHub download.** You can generate it by building the project locally.

### APK output location

After a successful debug build, find the APK here:

```text
app/build/outputs/apk/debug/app-debug.apk
```

From the project folder on Windows, the full relative path is:

```text
.\app\build\outputs\apk\debug\app-debug.apk
```

### Build the APK yourself

Clone the repository:

```bash
git clone https://github.com/Metalheadbhavesh/KomaDroidv2.git
```
1. Download or clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to finish.
4. Open a terminal in the project folder.
5. Run:

```powershell
.\gradlew.bat assembleDebug
```

6. Wait for `BUILD SUCCESSFUL`.
7. Open `app\build\outputs\apk\debug\` and locate `app-debug.apk`.
8. Transfer the APK to your Android device and install it. You may need to allow installation from your chosen file manager or browser.

This is a **debug build**, intended for testing. It is not a Play Store release.

## Screenshots

Screenshots from hands-on testing on a Google Pixel device will be added here.

The planned gallery includes:

### Main camera interface

<!-- Add screenshot: screenshots/main-camera.png -->

### Floating secondary camera preview

<!-- Add screenshot: screenshots/floating-preview.png -->

### Zoom controls

<!-- Add screenshot: screenshots/zoom-controls.png -->

### Settings and AMOLED theme

<!-- Add screenshot: screenshots/settings.png -->

## Why this project exists

I'm not a professional Android developer. I'm a technology enthusiast who missed a camera feature I genuinely enjoyed using.

What started as curiosity eventually turned into PixelDualCamera.

I began with the open-source KomaDroid project and started experimenting with its code, modifying the interface and working towards the camera experience I wanted.

Most of this project has been developed through AI-assisted coding, experimentation, trial and error, and hands-on testing on my own Google Pixel device. You could call it *vibe coding*, but there's also plenty of learning, debugging and testing involved.

I'm learning along the way. This project is as much a personal learning experience as it is an attempt to bring back a camera feature I missed.

## Features

- **Dual-camera experience:** Built around Android's Camera2 API and the original KomaDroid camera implementation.
- **Floating camera preview:** A movable and resizable preview window.
- **Gesture controls:** Pinch gestures for resizing the floating preview.
- **Independent zoom controls:** Separate front and rear camera zoom controls.
- **Quick zoom presets:** A Pixel-inspired zoom control interface.
- **AMOLED-friendly interface:** A pure-black dark theme.
- **Refreshed branding:** Custom application icon and splash screen.

Camera capabilities, including simultaneous camera operation, depend on device hardware and Android camera support.

## Project Background & Attribution

PixelDualCamera is an independently maintained fork of [KomaDroid](https://github.com/takusan23/KomaDroid), originally developed by [takusan23](https://github.com/takusan23).

The original project provided the foundation for this work, including its camera implementation and underlying architecture. PixelDualCamera builds upon that foundation with independent modifications, interface changes and project-specific improvements.

A sincere thank you to the original developer for creating and sharing KomaDroid as open-source software. Without that work, this project would not have started.

- **Original project:** [takusan23/KomaDroid](https://github.com/takusan23/KomaDroid)
- **Original developer:** [takusan23](https://github.com/takusan23)
- **Maintained fork:** [Metalheadbhavesh/KomaDroidv2](https://github.com/Metalheadbhavesh/KomaDroidv2)

## Build Requirements

The project uses Kotlin, Jetpack Compose and the Android Camera2 API.

- Android Studio
- JDK 25
- Android SDK 37
- Minimum Android SDK: 30
- Gradle wrapper included in the repository

## Privacy

For information about the app's privacy practices, please refer to [PRIVACY_POLICY.md](PRIVACY_POLICY.md).

## License

This project retains the original KomaDroid license and applicable copyright notices.

Please refer to the [`LICENSE`](LICENSE) file for the applicable licensing terms and attribution requirements.

---

**Built out of curiosity, powered by experimentation, and inspired by a camera feature I missed.**
