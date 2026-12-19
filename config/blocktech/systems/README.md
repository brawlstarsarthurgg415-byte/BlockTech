# BlockTech device systems

Place one folder per system in this directory. Each folder must contain
`blocktech-system.json`.

Example:

```text
config/blocktech/systems/
  my-phone-os/
    blocktech-system.json
    assets/
```

The manifest currently supports:

- `id`: unique lowercase package id.
- `name`: display name.
- `version`: package version.
- `devices`: supported device types, such as `phone`, `tablet`, or `computer`.
- `entryScreen`: planned initial screen identifier.
- `dependencies`: required BlockTech libraries by id and version.
- `permissions`: requested capabilities.

**Current milestone:** BlockTech discovers and validates manifests and lists their metadata
in the game log. It does not yet install systems, execute code, render their screens, or
grant permissions. Those features will be implemented behind explicit compatibility and
permission checks. Arbitrary JARs, native libraries, and scripts are not executed.
