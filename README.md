# SOLO — Digital Identity (Android)

Native Android portfolio and digital identity experience built with Kotlin, Jetpack Compose, Material 3, Compose Canvas, Jetpack DataStore, and procedural `AudioTrack` synthesis.

## Features

- **Four Dynamic Themes**: Royal Purple, Cyber Blue, Cinematic Red, and Matrix Green with animated palette interpolation, DataStore persistence, and configurable 30–60s auto-rotation.
- **Original Portrait & Project Media**: Preserves exact proportions around the hero portrait with theme-reactive orbital rings, volumetric glow, touch parallax, and bundled showcase artwork.
- **Procedural Sound Engine**: Gesture-gated real-time PCM `AudioTrack` ambient harmonic synth (with smooth root pitch glides per theme) and rate-limited interface SFX with independent ambient/SFX channel toggles and volume sliders.
- **Full Interactive Experience**: Splash screen with skip, adaptive top bar & drawer, editorial About pillars, filterable Projects showcase with detail modal, 6-category Skills explorer, Services & interactive Creative Process stepper, Journey milestones, validated Contact form with clipboard copy, and 404 destination view.

## Build

```bash
gradle assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.
