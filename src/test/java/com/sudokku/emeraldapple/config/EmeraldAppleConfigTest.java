package com.sudokku.emeraldapple.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class EmeraldAppleConfigTest {

    @TempDir
    Path tempDir;

    // --- Default value tests ---

    @Test
    void defaultHeroDuration() {
        assertEquals(120, new EmeraldAppleConfig().hero_effect_duration_seconds);
    }

    @Test
    void defaultFollowRange() {
        assertEquals(16, new EmeraldAppleConfig().villager_follow_range);
    }

    @Test
    void defaultMaxLevel() {
        assertEquals(5, new EmeraldAppleConfig().max_hero_level);
    }

    // --- Clamping tests ---

    @Test
    void clampZeroDuration() {
        EmeraldAppleConfig cfg = new EmeraldAppleConfig();
        cfg.hero_effect_duration_seconds = 0;
        cfg.clamp();
        assertEquals(1, cfg.hero_effect_duration_seconds);
    }

    @Test
    void clampNegativeRange() {
        EmeraldAppleConfig cfg = new EmeraldAppleConfig();
        cfg.villager_follow_range = -5;
        cfg.clamp();
        assertEquals(1, cfg.villager_follow_range);
    }

    @Test
    void clampZeroMaxLevel() {
        EmeraldAppleConfig cfg = new EmeraldAppleConfig();
        cfg.max_hero_level = 0;
        cfg.clamp();
        assertEquals(1, cfg.max_hero_level);
    }

    // --- load() tests using loadFrom(Path) ---

    @Test
    void loadCreatesMissingFile() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        assertFalse(Files.exists(configPath), "File should not exist before loadFrom()");

        EmeraldAppleConfig.loadFrom(configPath);

        assertTrue(Files.exists(configPath), "Config file should have been created");
        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals(120, instance.hero_effect_duration_seconds);
        assertEquals(16, instance.villager_follow_range);
        assertEquals(5, instance.max_hero_level);
    }

    @Test
    void loadReadsValidFile() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        String json = "{\"hero_effect_duration_seconds\":60,\"villager_follow_range\":8,\"max_hero_level\":3}";
        Files.writeString(configPath, json);

        EmeraldAppleConfig.loadFrom(configPath);

        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals(60, instance.hero_effect_duration_seconds);
        assertEquals(8, instance.villager_follow_range);
        assertEquals(3, instance.max_hero_level);
    }

    @Test
    void loadOverwritesMalformedFile() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        Files.writeString(configPath, "not json{{{");

        EmeraldAppleConfig.loadFrom(configPath);

        // INSTANCE should have defaults
        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals(120, instance.hero_effect_duration_seconds);
        assertEquals(16, instance.villager_follow_range);
        assertEquals(5, instance.max_hero_level);

        // File should now be valid JSON (overwritten with defaults)
        String content = Files.readString(configPath);
        assertTrue(content.contains("hero_effect_duration_seconds"), "Overwritten file should contain valid JSON");
        assertTrue(content.contains("120"), "Overwritten file should have default duration value");
    }

    @Test
    void loadClampsOutOfRangeValues() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        String json = "{\"hero_effect_duration_seconds\":0,\"villager_follow_range\":-5,\"max_hero_level\":0}";
        Files.writeString(configPath, json);

        EmeraldAppleConfig.loadFrom(configPath);

        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals(1, instance.hero_effect_duration_seconds, "Zero duration should be clamped to 1");
        assertEquals(1, instance.villager_follow_range, "Negative range should be clamped to 1");
        assertEquals(1, instance.max_hero_level, "Zero max level should be clamped to 1");
    }

    // --- Multiplier type/value defaults ---

    @Test
    void defaultMultiplierType() {
        assertEquals("multiply", new EmeraldAppleConfig().duration_multiplier_type);
    }

    @Test
    void defaultMultiplierValue() {
        assertEquals(2.0, new EmeraldAppleConfig().duration_multiplier_value);
    }

    // --- Multiplier clamping ---

    @Test
    void clampNegativeMultiplierValue() {
        EmeraldAppleConfig cfg = new EmeraldAppleConfig();
        cfg.duration_multiplier_value = -1.0;
        cfg.clamp();
        assertEquals(0.0, cfg.duration_multiplier_value);
    }

    @Test
    void clampInvalidMultiplierType() {
        EmeraldAppleConfig cfg = new EmeraldAppleConfig();
        cfg.duration_multiplier_type = "garbage";
        cfg.clamp();
        assertEquals("none", cfg.duration_multiplier_type);
    }

    // --- Multiplier field load/round-trip ---

    @Test
    void loadReadsMultiplierFields() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        String json = "{\"duration_multiplier_type\":\"additive\",\"duration_multiplier_value\":30.0}";
        Files.writeString(configPath, json);

        EmeraldAppleConfig.loadFrom(configPath);

        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals("additive", instance.duration_multiplier_type);
        assertEquals(30.0, instance.duration_multiplier_value);
    }

    @Test
    void loadNormalizesInvalidType() throws Exception {
        Path configPath = tempDir.resolve("emerald_apple.json");
        String json = "{\"duration_multiplier_type\":\"garbage\"}";
        Files.writeString(configPath, json);

        EmeraldAppleConfig.loadFrom(configPath);

        EmeraldAppleConfig instance = EmeraldAppleConfig.get();
        assertEquals("none", instance.duration_multiplier_type);
    }
}
