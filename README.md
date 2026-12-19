# BlockTech

A Fabric mod for Minecraft Java Edition 1.21.1, targeting Java 21. Android/Battly compatibility is a design goal and must be verified in the target launcher.

## Current foundation

- Registers the Television and Computer devices.
- Discovers declarative device-system packages from `.minecraft/config/blocktech/systems/`.
- Validates system manifests, device compatibility declarations, dependencies, and requested permissions as metadata.
- Loads a data-driven catalog of devices and replaceable component definitions from the mod resources.
- Includes initial printer, smart-bulb, and smartphone blueprints with component slots, durability values, and upgrade identifiers.
- Does not execute arbitrary scripts, JARs, native libraries, or downloaded code.

## Custom device systems

Each system lives in its own folder and contains `blocktech-system.json`. See
`config/blocktech/systems/README.md` and the example package.

## Device catalog

Built-in device and component definitions are JSON resources under:

- `src/main/resources/data/blocktech/devices/`
- `src/main/resources/data/blocktech/components/`

The initial printer blueprint includes black/color cartridges, print head, nozzle, wiper,
paper roller, feed motor, and controller board. The smart bulb and smartphone also have
component slots and upgrade identifiers.

**Current milestone:** definitions are loaded and validated at startup. In-game maintenance
screens, actual durability simulation, physical replacement recipes, 3D part selection,
system installation, dependency resolution, permission prompts, app rendering, and custom
system execution are not implemented yet.

## Build

Requires JDK 21 and Gradle 8.12.1 or compatible.

```bash
gradle build
```

The mod JAR is generated in `build/libs/`. GitHub Actions also builds the branch on every push
and supports manual runs from the repository's Actions tab.

## Planned milestones

1. Device system package discovery and manifest validation.
2. Data-driven device and component catalog.
3. In-game device manager and system selection UI.
4. Permission and library/dependency manager.
5. Interactive 3D device inspection and replaceable components.
6. Printer mechanics and photo printing workflow.
7. Smart-home scanner and automation engine.
8. BlockTech Studio visual system/app builder.
9. Android/Battly bridge for gallery access and real web/video surfaces.

Real Android features require launcher-specific integration and testing; a normal Fabric mod
cannot assume direct access to Android Activity or gallery APIs.

License: MIT.
