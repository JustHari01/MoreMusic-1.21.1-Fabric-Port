# More Music (UNOFFICIAL) — Fabric 1.21.1

An unofficial port of More Music by arthomnix. Configure the minimum and maximum time between background songs in the main menu, normal gameplay, creative mode and the End. The defaults are 20 to 40 ticks. The original behavior for credits and the dragon fight is retained.

## Installation

Use Minecraft Java 1.21.1, Java 21, Fabric Loader 0.16.14 or newer, Fabric API and Cloth Config API 15.0 or newer. This is a client-side mod. Mod Menu is optional. Open the settings through the sound options or Mod Menu and restart the game after changing delays.

## Verification

The release JAR builds successfully. An isolated Fabric client environment loaded the mixins and verified separate configured delays for menu, creative, End, game and underwater music, with credits and dragon delays unchanged. The automated probe exited successfully before opening a graphical window. Audio playback and visual settings layout remain unverified.

The separate `qa` Gradle project contains the probe. After building the release JAR, run `./gradlew -p qa runClient -x downloadAssets`. The probe writes `MOREMUSIC_PROBE_PASS` and exits before opening a window. A custom JAR path can be supplied with `-PreleaseJar=...`.

## Attribution

Original project by arthomnix, under the MIT License. The original icon and translations are retained. See [upstream source](https://github.com/arthomnix/moremusic) and `LICENSE`.

Port source and issues https://github.com/JustHari01/MoreMusic-1.21.1-Fabric-Port

AI tools assisted with adapting the code, testing and preparing the documentation.
