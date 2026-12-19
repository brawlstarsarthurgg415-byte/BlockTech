package com.blocktech.system;

import com.blocktech.BlockTech;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Discovers user-installed declarative device systems.
 * It deliberately does not execute scripts, bytecode, native libraries, or arbitrary JARs.
 */
public final class DeviceSystemManager {
    private static final String MANIFEST_NAME = "blocktech-system.json";
    private final Path systemsDirectory;
    private final List<DeviceSystemManifest> discovered = new ArrayList<>();

    public DeviceSystemManager() {
        this.systemsDirectory = FabricLoader.getInstance()
                .getConfigDir().resolve("blocktech").resolve("systems");
    }

    public void initialize() {
        try {
            Files.createDirectories(systemsDirectory);
            discover();
            BlockTech.LOGGER.info("BlockTech discovered {} device system package(s) in {}.",
                    discovered.size(), systemsDirectory);
        } catch (IOException exception) {
            BlockTech.LOGGER.error("Could not prepare the BlockTech systems directory.", exception);
        }
    }

    public void discover() {
        discovered.clear();
        if (!Files.isDirectory(systemsDirectory)) return;

        try (var folders = Files.list(systemsDirectory)) {
            folders.filter(Files::isDirectory)
                    .sorted(Comparator.comparing(path -> path.getFileName().toString()))
                    .forEach(this::readPackage);
        } catch (IOException exception) {
            BlockTech.LOGGER.error("Could not scan BlockTech systems directory.", exception);
        }
    }

    private void readPackage(Path folder) {
        Path manifest = folder.resolve(MANIFEST_NAME);
        if (!Files.isRegularFile(manifest)) return;

        try {
            DeviceSystemManifest parsed = DeviceSystemManifest.read(manifest);
            if (discovered.stream().anyMatch(system -> system.id().equals(parsed.id()))) {
                BlockTech.LOGGER.warn("Ignoring duplicate BlockTech system id '{}'.", parsed.id());
                return;
            }
            discovered.add(parsed);
            BlockTech.LOGGER.info("Found BlockTech system '{}' v{} for devices {}.",
                    parsed.name(), parsed.version(), parsed.devices());
        } catch (Exception exception) {
            BlockTech.LOGGER.warn("Ignoring invalid BlockTech system package at {}: {}",
                    folder, exception.getMessage());
        }
    }

    public Path getSystemsDirectory() {
        return systemsDirectory;
    }

    public List<DeviceSystemManifest> getDiscoveredSystems() {
        return List.copyOf(discovered);
    }
}
