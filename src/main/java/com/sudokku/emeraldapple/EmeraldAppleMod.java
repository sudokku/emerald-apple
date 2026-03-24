package com.sudokku.emeraldapple;

import com.google.common.collect.ImmutableList;
import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import com.sudokku.emeraldapple.brain.ModSensorTypes;
import com.sudokku.emeraldapple.config.EmeraldAppleConfig;
import com.sudokku.emeraldapple.item.ModItems;
import com.sudokku.emeraldapple.mixin.VillagerAccessor;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.npc.villager.Villager;

public class EmeraldAppleMod implements ModInitializer {
    public static final String MOD_ID = "emerald_apple";

    @Override
    public void onInitialize() {
        EmeraldAppleConfig.load();

        ModMemoryModuleTypes.register();
        ModSensorTypes.register();

        // Expand Villager static lists before any brain is constructed (per D-10)
        ImmutableList<MemoryModuleType<?>> existingMemory = VillagerAccessor.getMemoryTypes();
        VillagerAccessor.setMemoryTypes(
            ImmutableList.<MemoryModuleType<?>>builder()
                .addAll(existingMemory)
                .add(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER)
                .build()
        );

        ImmutableList<SensorType<? extends Sensor<? super Villager>>> existingSensors =
            VillagerAccessor.getSensorTypes();
        VillagerAccessor.setSensorTypes(
            ImmutableList.<SensorType<? extends Sensor<? super Villager>>>builder()
                .addAll(existingSensors)
                .add(ModSensorTypes.NEAREST_EMERALD_APPLE_PLAYER)
                .build()
        );

        ModItems.initialize();
    }
}
