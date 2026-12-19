# Project C.A.R.L. — Android Port Investigation

This repository tracks an Android port investigation for the supplied Project C.A.R.L. 0.9.15 Windows demo.

## Target device and controls

Target: Samsung Galaxy S24 (Android / ARM64).

Planned touch layout:
- Left virtual joystick: movement.
- Drag anywhere on the gameplay area: camera look (no right joystick).
- Dedicated shoot button.
- Additional touch buttons only where the original PC game requires them.

The goal is to preserve the original game assets and visual quality, not create a downgraded remake.

## Input package inspected

The supplied `carl-windows-demo.zip` contains a Windows x64 Unity player:
- `CARL.exe`
- `UnityPlayer.dll`
- `GameAssembly.dll` (IL2CPP native game code)
- `CARL_Data/il2cpp_data/Metadata/global-metadata.dat`
- Unity data and resource files

The Unity player build strings identify **Unity 6000.6.1f1** (Unity 6). The archive does not contain a Unity Editor project: no `Assets/`, `Packages/manifest.json`, `ProjectSettings/`, or editable C# source tree is present.

## Current limitation

A Windows IL2CPP player is not an Android build. Its Windows executable, native game assembly, and Windows player libraries cannot be placed in an APK and expected to run on Android/ARM64. Android needs an Android-targeted Unity player and Android-compatible native code.

The archive may support further asset and metadata inspection, but it does not by itself provide the original Unity project needed to rebuild the game with Android input. This repository must not publish a fake APK or claim a successful port until an actual Android build has been produced and tested.

## Next technical work

1. Continue inspecting recoverable Unity assets and IL2CPP metadata from the supplied build.
2. Determine whether game logic and scene setup can be reconstructed sufficiently for a legally permitted Android build.
3. Once a buildable Unity project exists, add the touch controls and configure an ARM64 Android build.
4. Build and test on a physical Galaxy S24, then publish the APK from GitHub Actions.

## Build status

**No APK has been built.** GitHub Actions cannot compile this Windows player into an Android APK. A real Unity Android build requires a buildable Unity project and the required Unity Android Build Support modules.
