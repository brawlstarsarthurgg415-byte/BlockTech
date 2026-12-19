package com.blocktech.device;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** Data-only definition of a replaceable or upgradeable device component. */
public record DeviceComponentDefinition(
        String id,
        String name,
        String slot,
        int maxDurability,
        boolean replaceable,
        List<String> upgrades
) {
    private static final Pattern ID_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_.-]{1,63}");

    public static DeviceComponentDefinition read(Path file) throws IOException {
        try (Reader reader = Files.newBufferedReader(file)) {
            return fromJson(JsonParser.parseReader(reader).getAsJsonObject());
        }
    }

    public static DeviceComponentDefinition fromJson(JsonObject json) {
        String id = requiredString(json, "id");
        if (!ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("Invalid component id: " + id);
        }
        int durability = json.has("maxDurability") ? json.get("maxDurability").getAsInt() : 100;
        if (durability < 1 || durability > 1_000_000) {
            throw new IllegalArgumentException("maxDurability must be between 1 and 1000000");
        }
        List<String> upgrades = new ArrayList<>();
        if (json.has("upgrades") && json.get("upgrades").isJsonArray()) {
            for (JsonElement value : json.getAsJsonArray("upgrades")) {
                if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
                    upgrades.add(value.getAsString());
                }
            }
        }
        return new DeviceComponentDefinition(
                id,
                requiredString(json, "name"),
                requiredString(json, "slot"),
                durability,
                !json.has("replaceable") || json.get("replaceable").getAsBoolean(),
                List.copyOf(upgrades)
        );
    }

    private static String requiredString(JsonObject json, String key) {
        if (!json.has(key) || !json.get(key).isJsonPrimitive()
                || !json.getAsJsonPrimitive(key).isString()) {
            throw new IllegalArgumentException("Missing string field: " + key);
        }
        String value = json.get(key).getAsString().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Empty field: " + key);
        return value;
    }
}
