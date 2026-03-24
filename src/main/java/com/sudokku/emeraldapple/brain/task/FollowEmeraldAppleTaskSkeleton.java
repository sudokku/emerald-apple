package com.sudokku.emeraldapple.brain.task;

import com.google.common.collect.ImmutableMap;
import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.npc.villager.Villager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FollowEmeraldAppleTaskSkeleton extends Behavior<Villager> {

    private static final Logger LOGGER = LoggerFactory.getLogger("emerald_apple");

    public FollowEmeraldAppleTaskSkeleton() {
        super(
            ImmutableMap.of(
                ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER, MemoryStatus.VALUE_PRESENT
            ),
            1,  // minDuration: exit after 1 tick
            1   // maxDuration: same
        );
    }

    @Override
    protected void start(ServerLevel level, Villager villager, long gameTime) {
        LOGGER.debug("[EmeraldApple] FollowTask skeleton started for villager {}", villager.getUUID());
    }

    @Override
    protected boolean canStillUse(ServerLevel level, Villager villager, long gameTime) {
        return false; // skeleton: always exits immediately after start()
    }
}
