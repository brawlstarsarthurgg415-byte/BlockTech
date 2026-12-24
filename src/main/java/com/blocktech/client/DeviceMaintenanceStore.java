package com.blocktech.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.math.BlockPos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Client-local maintenance data, scoped to a device block position.
 * This does not synchronize with a multiplayer server or consume inventory items.
 */
public final class DeviceMaintenanceStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
        .resolve("blocktech").resolve("maintenance.json");
    private static JsonObject root = load();

    private static JsonObject load() {
        try {
            if (Files.isRegularFile(FILE)) {
                JsonElement parsed = GSON.fromJson(Files.readString(FILE), JsonElement.class);
                if (parsed != null && parsed.isJsonObject()) return parsed.getAsJsonObject();
            }
        } catch (Exception exception) {
            // A damaged local file must not prevent the client from starting.
        }
        return new JsonObject();
    }

    private static JsonObject child(JsonObject parent, String key) {
        JsonObject value = parent.has(key) && parent.get(key).isJsonObject()
            ? parent.getAsJsonObject(key) : new JsonObject();
        parent.add(key, value);
        return value;
    }

    private static JsonObject partData(String device, String location, String partId) {
        JsonObject locationData = child(root, location);
        if (!locationData.has(device) && root.has(device) && root.get(device).isJsonObject()) {
            // Preserve settings created by the previous device-global prototype.
            locationData.add(device, root.getAsJsonObject(device).deepCopy());
        }
        JsonObject part = child(child(locationData, device), partId);
        if (!part.has("condition")) part.addProperty("condition", 100);
        if (!part.has("level")) part.addProperty("level", 0);
        return part;
    }

    private static String locationKey(String dimension, BlockPos pos) {
        return dimension + "|" + pos.asLong();
    }

    public static MaintenancePartState state(String device, String dimension, BlockPos pos, String partId) {
        JsonObject data = partData(device, locationKey(dimension, pos), partId);
        return new MaintenancePartState(data.get("condition").getAsInt(), data.get("level").getAsInt());
    }

    public static boolean wear(String device, String dimension, BlockPos pos, String partId, int amount) {
        MaintenancePartState current = state(device, dimension, pos, partId);
        if (current.condition() == 0 || amount <= 0) return false;
        writeState(device, dimension, pos, partId, current.wear(amount));
        return save();
    }

    public static boolean repair(String device, String dimension, BlockPos pos, String partId) {
        MaintenancePartState current = state(device, dimension, pos, partId);
        if (!current.needsRepair()) return false;
        writeState(device, dimension, pos, partId, current.repair());
        return save();
    }

    public static boolean upgrade(String device, String dimension, BlockPos pos, String partId) {
        MaintenancePartState current = state(device, dimension, pos, partId);
        if (!current.canUpgrade()) return false;
        writeState(device, dimension, pos, partId, current.upgrade());
        return save();
    }

    private static void writeState(String device, String dimension, BlockPos pos,
                                   String partId, MaintenancePartState state) {
        JsonObject data = partData(device, locationKey(dimension, pos), partId);
        data.addProperty("condition", state.condition());
        data.addProperty("level", state.level());
    }

    private static boolean save() {
        Path temporary = FILE.resolveSibling(FILE.getFileName() + ".tmp");
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(temporary, GSON.toJson(root));
            try {
                Files.move(temporary, FILE, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicMoveUnavailable) {
                Files.move(temporary, FILE, StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (IOException exception) {
            try { Files.deleteIfExists(temporary); } catch (IOException ignored) {}
            return false;
        }
    }

    private DeviceMaintenanceStore() {}
}
