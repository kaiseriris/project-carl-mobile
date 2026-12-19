# Inspection results — supplied archive

Archive SHA-256:

`b1dc9b452f74606b93b088575fb01468d41a90549b12dc22398711f44bb1c4b3`

## Verified contents

- 28 files (34 ZIP entries including directories)
- 109,696,239 uncompressed bytes
- Product string: `Independent Prototype / Project C.A.R.L. 0.9.15`
- Unity player version string: `6000.6.1f1 (7efac9f6c10e)`
- Windows executable architecture: PE32+ x86-64
- Windows player libraries: `UnityPlayer.dll` and `GameAssembly.dll`
- IL2CPP metadata version field: 108
- Managed assembly registration includes `Assembly-CSharp.dll`
- Startup registration names `ImpactLab.OfficialContent.Boot` and `ImpactLab.PlaytesterGate.EarlyLaunch`
- Additional protection library: `CARLProtect.dll`

## Why this is not yet an APK

The executable and both native player/game libraries are Windows x86-64 PE binaries. A Samsung Galaxy S24 runs Android on ARM64. Android needs a Unity Android player and Android/ARM64 native game code. Renaming or repackaging the Windows files cannot make them executable on Android.

The archive has Unity runtime data and assets, but not the Editor project structure (`Assets/`, `Packages/manifest.json`, `ProjectSettings/`) or an Android Gradle project. Its IL2CPP metadata is not the original C# source project.

## Next feasible investigation

- Inventory Unity serialized assets and scene references.
- Inspect IL2CPP metadata structure and determine what public type/method metadata is readable without defeating the game's protection mechanisms.
- Assess whether enough scene, asset, and gameplay information exists to reconstruct a clean Android project.
- Only then build and test an actual Android ARM64 APK.

## Mobile control target

- Left side: movement joystick.
- Main gameplay surface: touch and drag to look; no right joystick.
- Dedicated shoot button.
- Contextual buttons for additional original actions when identified.
- Preserve original assets and effects where technically possible; do not silently reduce quality.
