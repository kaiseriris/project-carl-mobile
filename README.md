# Burn Every Pixel — Android

Native Android arcade prototype inspired by your reference screenshots. Replaces the previous repository contents.

## Gameplay
- Landscape touch controls: left joystick movement, right-side aiming, FIRE to burn.
- Normal, gold, platinum, diamond and rainbow pixels with increasing coin rewards.
- Flame power, range and width upgrades.
- Companion pets and charms with gameplay bonuses.
- Chests roll collectible flame skins.
- Pixel Titan boss encounters and coin rewards.
- Local saving for coins, upgrades, pets and charms.

## Build APK
GitHub Actions builds a debug APK on every push to main and can be started manually from Actions → Build Android APK. Download the burn-every-pixel-debug-apk artifact. The APK is app/build/outputs/apk/debug/app-debug.apk inside the artifact.

Java, Android Canvas, Gradle, AGP 8.6.1, JDK 17. Original implementation and no third-party game assets.
