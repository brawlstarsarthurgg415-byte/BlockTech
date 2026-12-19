# BlockTech

Fabric mod for Minecraft Java 1.21.1 / Java 21.

## Creative tab: BlockTech

Current catalog (17 blocks):
- Computer
- Television
- Smart Home Panel
- House Mapper
- Wi-Fi Router
- Smart Bulb
- Smart Speaker
- Security Camera
- Smart Plug
- Smart Thermostat
- Smart Doorbell
- Smart Display
- Motion Sensor
- Smart Smoke Alarm
- Floodlight Camera
- Smart Pet Feeder
- Smart Lock

All items are registered in the BlockTech creative tab. The new device blocks have initial Minecraft blockstate, block-model and item-model JSON resources.

## Prototype behavior

- Smart Home Panel: scans a 16-block radius and lists nearby BlockTech devices and coordinates.
- House Mapper: scans a 25 × 13 × 25 area and reports block counts and the six most common block IDs.
- Computer, TV, router and other newly added devices are registered prototypes. Their full graphical interfaces, networking, remote controls, sensor automation, lock actuation, feeding logic and media/browser functions are not implemented yet.

## External 3D model research

See [MODEL_CREDITS.md](MODEL_CREDITS.md) for the external smart-home model collection and its CC BY 4.0 attribution terms. The external GLB meshes have not yet been imported or converted; the current block JSON models are prototype geometry and should not be mistaken for those downloaded meshes.

## Build

Requires Java 21 and Gradle 8.12.1:

```sh
gradle build --no-daemon
```

Output: `build/libs/`.
