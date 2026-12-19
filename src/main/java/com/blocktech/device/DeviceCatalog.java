package com.blocktech.device;

import com.blocktech.BlockTech;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Loads the built-in data-driven device and component catalog. */
public final class DeviceCatalog {
    private final Map<String, DeviceDefinition> devices = new LinkedHashMap<>();
    private final Map<String, DeviceComponentDefinition> components = new LinkedHashMap<>();

    public void initialize() {
        FabricLoader.getInstance().getModContainer(BlockTech.MOD_ID).ifPresent(container -> {
            try {
                Path root = container.findPath("data/" + BlockTech.MOD_ID + "/devices").orElse(null);
                if (root == null || !Files.isDirectory(root)) {
                    BlockTech.LOGGER.warn("BlockTech device catalog resources were not found.");
                    return;
                }
                try (var files = Files.list(root)) {
                    files.filter(path -> path.getFileName().toString().endsWith(".json"))
                            .sorted()
                            .forEach(this::loadDevice);
                }
            } catch (IOException exception) {
                BlockTech.LOGGER.error("Could not load BlockTech device catalog.", exception);
            }
            try {
                Path root = container.findPath("data/" + BlockTech.MOD_ID + "/components").orElse(null);
                if (root == null || !Files.isDirectory(root)) return;
                try (var files = Files.list(root)) {
                    files.filter(path -> path.getFileName().toString().endsWith(".json"))
                            .sorted()
                            .forEach(this::loadComponent);
                }
            } catch (IOException exception) {
                BlockTech.LOGGER.error("Could not load BlockTech component catalog.", exception);
            }
        });
        BlockTech.LOGGER.info("Loaded {} device definitions and {} component definitions.",
                devices.size(), components.size());
    }

    private void loadDevice(Path file) {
        try {
            DeviceDefinition definition = DeviceDefinition.read(file);
            if (devices.putIfAbsent(definition.id(), definition) != null) {
                BlockTech.LOGGER.warn("Duplicate BlockTech device id '{}'.", definition.id());
            }
        } catch (Exception exception) {
            BlockTech.LOGGER.warn("Ignoring invalid device definition {}: {}", file, exception.getMessage());
        }
    }

    private void loadComponent(Path file) {
        try {
            DeviceComponentDefinition definition = DeviceComponentDefinition.read(file);
            if (components.putIfAbsent(definition.id(), definition) != null) {
                BlockTech.LOGGER.warn("Duplicate BlockTech component id '{}'.", definition.id());
            }
        } catch (Exception exception) {
            BlockTech.LOGGER.warn("Ignoring invalid component definition {}: {}", file, exception.getMessage());
        }
    }

    public Collection<DeviceDefinition> getDevices() {
        return Collections.unmodifiableCollection(devices.values());
    }

    public Collection<DeviceComponentDefinition> getComponents() {
        return Collections.unmodifiableCollection(components.values());
    }

    public DeviceDefinition getDevice(String id) {
        return devices.get(id);
    }

    public DeviceComponentDefinition getComponent(String id) {
        return components.get(id);
    }
}
