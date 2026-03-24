package com.sudokku.emeraldapple.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;

public class EmeraldAppleConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("emerald_apple");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static EmeraldAppleConfig INSTANCE = new EmeraldAppleConfig();

    public int hero_effect_duration_seconds = 120;
    public int villager_follow_range = 16;
    public int max_hero_level = 5;
    public String duration_multiplier_type = "multiply";
    public double duration_multiplier_value = 2.0;

    public static EmeraldAppleConfig get() {
        return INSTANCE;
    }

    public static void load() {
        loadFrom(FabricLoader.getInstance().getConfigDir().resolve("emerald_apple.json"));
    }

    static void loadFrom(Path path) {
        try {
            if (Files.notExists(path)) {
                Files.writeString(path, GSON.toJson(new EmeraldAppleConfig()));
                LOGGER.info("Emerald Apple config created with defaults");
                INSTANCE = new EmeraldAppleConfig();
                return;
            }
            EmeraldAppleConfig loaded = GSON.fromJson(Files.readString(path), EmeraldAppleConfig.class);
            if (loaded == null) throw new JsonParseException("null result");
            loaded.clamp();
            INSTANCE = loaded;
            LOGGER.info("Emerald Apple config loaded");
        } catch (Exception e) {
            LOGGER.error("Emerald Apple config failed to parse; reverting to defaults and overwriting", e);
            INSTANCE = new EmeraldAppleConfig();
            try { Files.writeString(path, GSON.toJson(INSTANCE)); } catch (Exception ignored) {}
        }
    }

    void clamp() {
        hero_effect_duration_seconds = Math.max(1, hero_effect_duration_seconds);
        villager_follow_range = Math.max(1, villager_follow_range);
        max_hero_level = Math.max(1, max_hero_level);
        duration_multiplier_value = Math.max(0.0, duration_multiplier_value);
        if (!"none".equals(duration_multiplier_type) && !"additive".equals(duration_multiplier_type) && !"multiply".equals(duration_multiplier_type)) {
            duration_multiplier_type = "none";
        }
    }
}
