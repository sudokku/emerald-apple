package com.sudokku.emeraldapple.mixin;

import com.google.common.collect.ImmutableList;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Villager.class)
public interface VillagerAccessor {

    @Accessor("MEMORY_TYPES")
    static ImmutableList<MemoryModuleType<?>> getMemoryTypes() { throw new AssertionError(); }

    @Accessor("MEMORY_TYPES")
    @Mutable
    static void setMemoryTypes(ImmutableList<MemoryModuleType<?>> types) { throw new AssertionError(); }

    @Accessor("SENSOR_TYPES")
    static ImmutableList<SensorType<? extends Sensor<? super Villager>>> getSensorTypes() { throw new AssertionError(); }

    @Accessor("SENSOR_TYPES")
    @Mutable
    static void setSensorTypes(ImmutableList<SensorType<? extends Sensor<? super Villager>>> types) { throw new AssertionError(); }
}
