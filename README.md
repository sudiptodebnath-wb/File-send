# File Send

Android app wrapper for the File Send interface in `app/src/main/assets/index.html`.

## Build

Install Gradle 8.9 and Android SDK platform 35, then run:

```sh
gradle assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. The
Android APK workflow also builds it and uploads it as an artifact.

On the first launch, Android asks for access to media. Documents and other
files are selected with Android's system file picker when you tap **File**;
the app does not request unrestricted access to all device storage. File
transfer and nearby-device discovery remain prototype simulations from the
original HTML interface.