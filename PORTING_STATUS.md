# Porting inspection — supplied Windows archive

- Archive: `carl-windows-demo.zip`
- Compressed size: approximately 50 MB
- Extracted contents: 34 entries, approximately 109.7 MB
- Product string in `CARL_Data/app.info`: Project C.A.R.L. 0.9.15
- Engine: Unity 6, build path string identifies 6000.6.1f1
- Scripting backend: IL2CPP
- Native game code: `GameAssembly.dll`
- Windows player: `CARL.exe`, `UnityPlayer.dll`
- Unity metadata: `CARL_Data/il2cpp_data/Metadata/global-metadata.dat`
- Scene path visible in global managers: `Assets/Scenes/PhysicsLab.unity`

## Missing project components

The archive has no editable Unity project layout:
- no `Assets/` directory
- no `Packages/manifest.json`
- no `ProjectSettings/` directory
- no C# source project

## Engineering conclusion

The Windows binaries are platform-specific. The Unity Android player must be built for Android/ARM64; Windows `GameAssembly.dll` and Windows player libraries are not compatible with the S24. Recovering some assets or type/method metadata is not equivalent to recovering the complete Unity project or being able to rebuild the game.

## Mobile interaction specification

- Movement: left virtual joystick.
- Camera: touch-drag on the gameplay area; no right joystick.
- Fire: dedicated on-screen shoot button.
- Other PC actions: map to contextual touch buttons after the original input actions are identified.
- Quality target: retain original assets and effects; tune resolution/performance only after testing on device.
