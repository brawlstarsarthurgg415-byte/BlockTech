# BlockTech

A Fabric mod for Minecraft Java Edition 1.21.1, targeting Java 21. Android/Battly compatibility is a design goal and must be verified in the target launcher.

## Current foundation

- Registers the Television and Computer devices.
- Discovers declarative device-system packages from `.minecraft/config/blocktech/systems/`.
- Validates package manifests and reports discovered systems in the game log.
- Includes an example phone/tablet system manifest.
- Does not execute arbitrary scripts, JARs, native libraries, or downloaded code.

## Device system package format

Each system lives in its own folder and contains `blocktech-system.json`. See
`config/blocktech/systems/README.md` and the example package.

The first milestone is package discovery only. System installation, dependency resolution,
permission prompts, app rendering, and custom system execution are not implemented yet.

## Build

Requires JDK 21 and Gradle 8.12.1 or compatible.

```bash
gradle build
```

The mod JAR is generated in `build/libs/`.

## Planned milestones

1. Device system package discovery and manifest validation.
2. In-game device manager and system selection UI.
3. Permission and library/dependency manager.
4. Interactive 3D device inspection and replaceable components.
5. Smart-home scanner and automation engine.
6. BlockTech Studio visual system/app builder.
7. Android/Battly bridge for gallery access and real web/video surfaces.

Real Android features require launcher-specific integration and testing; a normal Fabric mod
cannot assume direct access to Android Activity or gallery APIs.

License: MIT.
