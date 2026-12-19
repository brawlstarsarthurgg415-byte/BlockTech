package com.blocktech.system;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Safe, declarative description of a BlockTech device system.
 * Package manifests describe UI metadata and requirements; they are not executable code.
 */
public record DeviceSystemManifest(
        String id,
        String name,
        String version,
        List<String> devices,
        List<Dependency> dependencies,
        List<String> permissions,
        String entryScreen
) {
    private static final Pattern ID_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_.-]{1,63}");

    public record Dependency(String id, String version) {}

    public static DeviceSystemManifest read(Path file) throws IOException {
        try (Reader reader = Files.newBufferedReader(file)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            String id = requiredString(json, "id");
            if (!ID_PATTERN.matcher(id).matches()) {
                throw new IllegalArgumentException("Invalid system id: " + id);
            }

            List<String> devices = readStrings(json, "devices");
            List<String> permissions = readStrings(json, "permissions");
            List<Dependency> dependencies = new ArrayList<>();
            JsonArray dependencyArray = json.has("dependencies") && json.get("dependencies").isJsonArray()
                    ? json.getAsJsonArray("dependencies") : new JsonArray();
            for (JsonElement element : dependencyArray) {
                if (!element.isJsonObject()) continue;
                JsonObject dependency = element.getAsJsonObject();
                dependencies.add(new Dependency(
                        requiredString(dependency, "id"),
                        optionalString(dependency, "version", "*")
                ));
            }

            return new DeviceSystemManifest(
                    id,
                    requiredString(json, "name"),
                    requiredString(json, "version"),
                    List.copyOf(devices),
                    List.copyOf(dependencies),
                    List.copyOf(permissions),
                    optionalString(json, "entryScreen", "home")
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

    private static String optionalString(JsonObject json, String key, String fallback) {
        return json.has(key) && json.get(key).isJsonPrimitive()
                ? json.get(key).getAsString() : fallback;
    }

    private static List<String> readStrings(JsonObject json, String key) {
        List<String> values = new ArrayList<>();
        if (!json.has(key) || !json.get(key).isJsonArray()) return values;
        for (JsonElement element : json.getAsJsonArray(key)) {
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
                String value = element.getAsString().trim().toLowerCase(Locale.ROOT);
                if (!value.isEmpty()) values.add(value);
            }
        }
        return values;
    }
}
