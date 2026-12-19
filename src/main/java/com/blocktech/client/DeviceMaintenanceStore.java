package com.blocktech.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Client-side prototype store for the maintenance workbench.
 * This persists UI configuration locally; it does not yet change server-side
 * machine behavior or consume Minecraft inventory items.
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
        } catch (Exception ignored) {
            // A corrupt local settings file should not prevent the client from starting.
        }
        return new JsonObject();
    }

    private static JsonObject part(String device, String part) {
        JsonObject deviceData = root.has(device) && root.get(device).isJsonObject()
            ? root.getAsJsonObject(device) : new JsonObject();
        root.add(device, deviceData);
        JsonObject partData = deviceData.has(part) && deviceData.get(part).isJsonObject()
            ? deviceData.getAsJsonObject(part) : new JsonObject();
        deviceData.add(part, partData);
        if (!partData.has("condition")) partData.addProperty("condition", 100);
        if (!partData.has("level")) partData.addProperty("level", 0);
        return partData;
    }

    public static int condition(String device, String part) {
        return Math.max(0, Math.min(100, part(device, part).get("condition").getAsInt()));
    }

    public static int level(String device, String part) {
        return Math.max(0, Math.min(5, part(device, part).get("level").getAsInt()));
    }

    public static void repair(String device, String part) {
        part(device, part).addProperty("condition", 100);
        save();
    }

    public static boolean upgrade(String device, String part) {
        JsonObject data = part(device, part);
        int current = data.get("level").getAsInt();
        if (current >= 5) return false;
        data.addProperty("level", current + 1);
        save();
        return true;
    }

    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(root));
        } catch (IOException exception) {
            // Keep the UI responsive if Android or the launcher denies config writes.
        }
    }

    private DeviceMaintenanceStore() {}
}
