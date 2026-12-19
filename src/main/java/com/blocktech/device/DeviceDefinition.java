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

/** Data-only device blueprint. Models and interactive 3D views are separate client milestones. */
public record DeviceDefinition(
        String id,
        String name,
        String category,
        List<String> compatibleSystems,
        List<String> components
) {
    private static final Pattern ID_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_.-]{1,63}");

    public static DeviceDefinition read(Path file) throws IOException {
        try (Reader reader = Files.newBufferedReader(file)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            String id = requiredString(json, "id");
            if (!ID_PATTERN.matcher(id).matches()) {
                throw new IllegalArgumentException("Invalid device id: " + id);
            }
            return new DeviceDefinition(
                    id,
                    requiredString(json, "name"),
                    requiredString(json, "category"),
                    readStrings(json, "compatibleSystems"),
                    readStrings(json, "components")
            );
        }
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

    private static List<String> readStrings(JsonObject json, String key) {
        List<String> values = new ArrayList<>();
        if (!json.has(key) || !json.get(key).isJsonArray()) return values;
        for (JsonElement value : json.getAsJsonArray(key)) {
            if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
                String text = value.getAsString().trim();
                if (!text.isEmpty()) values.add(text);
            }
        }
        return List.copyOf(values);
    }
}
