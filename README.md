# BlockTech

BlockTech is a Fabric mod for Minecraft Java 1.21.1, built with Java 21. It adds technology-themed blocks and the foundation for interactive devices and smart-home systems.

## Current in-game blocks

All four blocks are registered in the **BlockTech** creative tab:

- **Computer** — registered computer block. Its desktop/browser interface is not implemented yet.
- **Television** — registered television block. Media playback is not implemented yet.
- **Smart Home Panel** — right-click scans a 16-block area around the panel and reports nearby BlockTech devices and their coordinates in chat.
- **House Mapper** — right-click scans a 25 × 13 × 25 area centered on the mapper and reports the total non-air block count and the six most common block types.

The panel and mapper are first functional prototypes: they perform real world scans, but do not yet show a graphical dashboard, room-by-room floor plan, saved map, remote device controls, or automation editor.

## Device platform foundation

- Device and component metadata is loaded from the device and component resource directories.
- External device-system manifests are discovered from `.minecraft/config/blocktech/systems/`.
- Manifest discovery is metadata-only. It does not execute arbitrary scripts, JARs, or native code.

## Planned work

- A graphical smart-home dashboard with device status, groups, and automation rules.
- A visual house map with rooms, floors, and device placement.
- Functional computer and TV interfaces.
- Device maintenance, component wear, replacement, and upgrade mechanics.
- Optional Android integrations only where the launcher provides a supported bridge. A normal Fabric mod cannot directly access the Android gallery or launch a full native browser.

## Build

Requirements: Java 21 and Gradle 8.12.1.

```sh
gradle build --no-daemon
```

The distributable JAR is generated in `build/libs/`.
