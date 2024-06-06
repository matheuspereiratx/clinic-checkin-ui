# clinic-checkin-ui — Jetpack Compose UI for patients

## The problem

Reception captures a patient's face and the record opens on a match instead of a name search. Masks and bandages happen in clinics. Keep a manual lookup path, and do not treat a failed match as a reason to turn someone away.

## What this does

A small Compose app that walks a patient through pick, check and result, with the state held in one ViewModel.

`CheckViewModel` exposes a `StateFlow<CheckState>` (Idle, Working, Passed, Failed). The Compose screen renders each state, and the engine call runs on `FaceEngine.worker`, posting back to the flow.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Try it

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Plug in an arm64 phone and run the `app` configuration. Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## FAQ

**Do the photos leave the tablet?**
No. Templates and images stay in app-private storage on the device, and the only thing you would send anywhere is whatever result record you decide to.

**Why Compose for something this small?**
Mostly so the state handling is easy to read. The same ViewModel works with Views.

## More from FaceOnLive

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent. More on-device and server SDKs are at https://solutions.faceonlive.si.
