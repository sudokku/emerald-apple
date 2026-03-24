package com.sudokku.emeraldapple.brain;

import com.sudokku.emeraldapple.brain.sensor.FollowPlayerSensor;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.sensing.SensorType;

public class ModSensorTypes {
    public static final SensorType<FollowPlayerSensor> NEAREST_EMERALD_APPLE_PLAYER =
        Registry.register(
            BuiltInRegistries.SENSOR_TYPE,
            Identifier.fromNamespaceAndPath("emerald_apple", "nearest_emerald_apple_player"),
            new SensorType<>(FollowPlayerSensor::new)
        );

    public static void register() { }
}
