# BlockTech

A Fabric mod foundation for Minecraft Java Edition 1.21.1, targeting Java 21 and mobile-launcher compatibility as a design goal.

## 0.1.0 development foundation

- Registers placeable Television and Computer blocks.
- Right-clicking a device displays an in-game status message.
- Includes basic block models, item models, blockstates, and English names.

## Build

Requires JDK 21 and Gradle 8.12 or compatible.

```bash
gradle build
```

The mod JAR is generated in `build/libs/`.

## Planned features (not implemented yet)

- Local video playback from `.minecraft/config/blocktech/videos/`.
- Real website browsing inside the TV screen.
- Interactive desktop GUI and apps.
- Battly/Android native bridge.

A standard Fabric mod cannot assume access to Android Activity APIs. Real website rendering in the Minecraft world requires a launcher-specific Android bridge and a tested frame/input transport. This repository does not claim those features work yet.

License: MIT.
