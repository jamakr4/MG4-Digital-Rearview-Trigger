<img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="Digital-Rearview-Trigger app icon" width="140" align="left" hspace="20" vspace="6">

**One-tap digital rearview / maneuver mode trigger for the MG4 EV.**

Small companion launcher for the MG4 EV (AAOS 9, pre-2026 facelift) that sends a single external trigger to the [MG4-360-Camera-App](https://github.com/jamakr4/MG4-360-Camera-App), so it quickly toggles the digital rearview / maneuver mode without opening the full camera UI.

<br clear="left">

<p align="center">
  <img alt="Latest release" src="https://img.shields.io/github/v/release/jamakr4/MG4-Digital-Rearview-Trigger?label=release&color=1f6feb">
  <img alt="Platform" src="https://img.shields.io/badge/platform-MG4%20AAOS%209-0a7f5a">
  <img alt="Downloads" src="https://img.shields.io/github/downloads/jamakr4/MG4-Digital-Rearview-Trigger/total?color=5e9f3a">
  <a href="LICENSE"><img alt="License" src="https://img.shields.io/github/license/jamakr4/MG4-Digital-Rearview-Trigger?color=bd2c00"></a>
  <img alt="Stars" src="https://img.shields.io/github/stars/jamakr4/MG4-Digital-Rearview-Trigger">
</p>

<p align="center">
  <img alt="Android" src="https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white">
  <img alt="Java" src="https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white">
  <img alt="Gradle" src="https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white">
</p>

<p align="center">
  <a href="https://github.com/jamakr4/MG4-360-Camera-App"><strong>Main App</strong></a>
  &nbsp;·&nbsp;
  <a href="https://github.com/jamakr4/MG4-360-Camera-App/wiki"><strong>Wiki</strong></a>
  &nbsp;·&nbsp;
  <a href="https://github.com/users/jamakr4/projects/4"><strong>Project Board</strong></a>
  &nbsp;·&nbsp;
</p>

> [!IMPORTANT]
> This app is only useful together with a compatible, installed [MG4-360-Camera-App](https://github.com/jamakr4/MG4-360-Camera-App). It does not contain any camera or display logic of its own.

<p align="center">
  <a href="https://github.com/jamakr4/MG4-Digital-Rearview-Trigger/releases/latest"><img alt="Download latest APK" src="https://img.shields.io/badge/Download%20Latest%20APK-1F6FEB?style=for-the-badge&logo=android&logoColor=white&logoWidth=24"></a>
</p>

## What this app does

This app acts purely as a lightweight external trigger for the digital rearview / maneuver mode inside the `MG4-360-Camera-App`.

When launched from the sidebar or app icon:
- it does not open the full camera UI
- it does not render its own rear camera view
- it only sends an external trigger to the `MG4-360-Camera-App`

## How it works

`Digital-Rearview-Trigger` sends a broadcast intent:

`com.drivehub.kamera.action.SET_DIGITAL_REARVIEW`

If the installed `MG4-360-Camera-App` exposes a compatible receiver, that app handles the actual toggle of the digital rearview / maneuver mode.

## Requirements

For the trigger to work:
- the `MG4-360-Camera-App` must be installed
- the installed version must support the digital rearview broadcast receiver

If those conditions are not met, the launch action simply has no visible effect.

## Intended use

This app is meant for users who want a direct sidebar shortcut for quickly toggling the digital rearview / maneuver mode in the MG4, similar to other launcher-style companion apps such as [SmartEdge](https://github.com/Imtiaz-Official/Smart-Edge).

Typical flow:
1. The user taps `Digital-Rearview-Trigger` in the sidebar
2. The app sends `com.drivehub.kamera.action.SET_DIGITAL_REARVIEW`
3. The `MG4-360-Camera-App` toggles the digital rearview / maneuver mode

## Build

Open the project in Android Studio or run the Gradle wrapper:

```bash
./gradlew assembleDebug
```

## Safety and Disclaimer

> [!WARNING]
> Use at your own risk.
>
> This project involves modifying a production vehicle. The author(s) take no responsibility for any damage, malfunction, data loss, voided warranty, or any other consequences resulting from the use of these modifications. Modifying vehicle software may affect safety systems, so always test in a safe environment.

This is an independent community project and is **not affiliated with SAIC, MG Motor, or any of their subsidiaries**.
