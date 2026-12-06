# PixelDualCamera

**Bringing back the dual-camera experience I missed.**

PixelDualCamera is a personal Android camera project built on the foundations of [KomaDroid](https://github.com/takusan23/KomaDroid).

It started with a simple idea: I used to enjoy the dual-camera experience on my previous phone, but when I moved to a Google Pixel, I couldn't find the same experience I was looking for. Rather than give up on that feature, I decided to see if I could build something of my own.

## Download and installation

The latest signed APK is available through GitHub Releases.

**[Download PixelDualCamera v2.5.0 (APK)](https://github.com/Metalheadbhavesh/KomaDroidv2/releases/download/pixeldualcam-v2.5.0/PixelDualCamera-v2.5.0.apk)**

[View release notes and previous versions](https://github.com/Metalheadbhavesh/KomaDroidv2/releases)

### Compatibility

- Android 11 or later (API 30+)
- Application ID: `io.github.bhavesh.pixeldualcam`
- Current version: `2.5.0`
- Version code: `9`

### Installation

1. Download the APK using the link above.
2. Open the downloaded APK on your Android device.
3. Allow installation from your browser or file manager if Android asks.
4. Complete the installation and grant camera and microphone permissions when prompted.

This is an independently distributed APK, not a Play Store release.

## Screenshots

<div align="center">
<table>
<tr>
<td align="center">
<strong>Main camera</strong><br/>
<img src="screenshots/main-camera.jpg" width="220" alt="PixelDualCamera main camera interface"/>
</td>
<td align="center">
<strong>Floating camera preview</strong><br/>
<img src="screenshots/floating-preview.jpg" width="220" alt="PixelDualCamera floating camera preview"/>
</td>
</tr>
<tr>
<td align="center">
<strong>Zoom controls</strong><br/>
<img src="screenshots/zoom-controls.jpg" width="220" alt="PixelDualCamera zoom controls"/>
</td>
<td align="center">
<strong>Recording interface</strong><br/>
<img src="screenshots/recording-ui.jpg" width="220" alt="PixelDualCamera video recording interface"/>
</td>
</tr>
</table>
</div>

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

### Build a debug APK

Clone the repository:

```bash
git clone https://github.com/Metalheadbhavesh/KomaDroidv2.git
```

1. Open the project in Android Studio.
2. Allow Gradle synchronization to finish.
3. Open a terminal in the project folder.
4. Run:

```powershell
.\gradlew.bat assembleDebug
```

5. Wait for `BUILD SUCCESSFUL`.
6. Find the APK at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

This generates a debug build intended for testing.

## Privacy

For information about the app's privacy practices, please refer to [PRIVACY_POLICY.md](PRIVACY_POLICY.md).

The current release does not request the Android INTERNET permission.

## License

This project retains the original KomaDroid license and applicable copyright notices.

Please refer to the [`LICENSE`](LICENSE) file for the applicable licensing terms and attribution requirements.

---

**Built out of curiosity, powered by experimentation, and inspired by a camera feature I missed.**