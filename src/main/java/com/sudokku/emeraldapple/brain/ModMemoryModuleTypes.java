package com.sudokku.emeraldapple.brain;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public class ModMemoryModuleTypes {
    public static final MemoryModuleType<Player> NEAREST_TEMPTING_PLAYER =
        Registry.register(
            BuiltInRegistries.MEMORY_MODULE_TYPE,
            Identifier.fromNamespaceAndPath("emerald_apple", "nearest_tempting_player"),
            new MemoryModuleType<>(Optional.empty())
        );

    public static void register() { }
}
