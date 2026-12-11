# ScreenBlock

Android app that keeps the display awake, shows a black full-screen activity, and sets that activity window brightness to 0. A drag of at least 48dp in any direction dismisses the overlay. A Quick Settings tile can start or stop the overlay.

## Build

The project uses Android Gradle Plugin 8.5.2, Kotlin 1.9.24, compileSdk 34, and Java 17. Build the debug APK with `gradle assembleDebug` from this directory (or use the included GitHub Actions workflow after uploading this project).

## Quick Settings tile

After installing, edit the Android Quick Settings panel and add the ScreenBlock tile. Android may require opening the app once before the tile is available.

## Notes

The app changes only its own activity window brightness; it does not change system brightness settings or Wi-Fi, Bluetooth, location, mobile data, or background app settings. Actual power savings depend on the device and display.
