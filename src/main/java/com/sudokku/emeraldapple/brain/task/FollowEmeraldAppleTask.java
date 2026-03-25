package com.sudokku.emeraldapple.brain.task;

import com.google.common.collect.ImmutableMap;
import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.EntityTracker;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.npc.villager.Villager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FollowEmeraldAppleTask extends Behavior<Villager> {

    private static final Logger LOGGER = LoggerFactory.getLogger("emerald_apple");
    private static final float WALK_SPEED = 0.6f;
    private static final int CLOSE_ENOUGH_DIST = 2;

    public FollowEmeraldAppleTask() {
        super(ImmutableMap.of(
            ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER, MemoryStatus.VALUE_PRESENT,
            MemoryModuleType.IS_PANICKING, MemoryStatus.VALUE_ABSENT
        ));
    }

    @Override
    protected boolean timedOut(long gameTime) {
        return false; // task never clock-expires; runs as long as sensor sets the memory
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, Villager villager) {
        return !villager.isBaby(); // per D-02: baby villager no-op inside task
    }

    @Override
    protected boolean canStillUse(ServerLevel level, Villager villager, long gameTime) {
        // per D-05: memory absence covers both range and item-drop stop cases
        return villager.getBrain().hasMemoryValue(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER);
    }

    @Override
    protected void tick(ServerLevel level, Villager villager, long gameTime) {
        // per D-04: re-read memory every tick — no captured player reference
        villager.getBrain().getMemory(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER)
            .ifPresent(player -> {
                Brain<?> brain = villager.getBrain();
                // per D-06: write memories, no direct moveTo calls
                brain.setMemory(MemoryModuleType.LOOK_TARGET, new EntityTracker(player, true));
                if (villager.distanceToSqr(player) > (double) (CLOSE_ENOUGH_DIST * CLOSE_ENOUGH_DIST)) {
                    // per D-07: speed 0.6, close enough = 2 blocks
                    brain.setMemory(MemoryModuleType.WALK_TARGET,
                        new WalkTarget(new EntityTracker(player, false), WALK_SPEED, CLOSE_ENOUGH_DIST));
                } else {
                    // within 2 blocks: erase walk target to stop jitter
                    brain.eraseMemory(MemoryModuleType.WALK_TARGET);
                }
                LOGGER.debug("[EmeraldApple] Villager {} following player {}", villager.getUUID(), player.getName().getString());
            });
    }

    @Override
    protected void stop(ServerLevel level, Villager villager, long gameTime) {
        // per D-08: clean release — erase both memories
        Brain<?> brain = villager.getBrain();
        brain.eraseMemory(MemoryModuleType.WALK_TARGET);
        brain.eraseMemory(MemoryModuleType.LOOK_TARGET);
        LOGGER.debug("[EmeraldApple] Villager {} stopped following", villager.getUUID());
    }

    // Package-private helpers for unit testing (per D-11)
    boolean shouldStartForVillager(Villager villager) {
        return !villager.isBaby();
    }

    boolean shouldContinueForVillager(Villager villager) {
        return villager.getBrain().hasMemoryValue(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER);
    }
}
