package com.sudokku.emeraldapple.brain.sensor;

import com.google.common.collect.ImmutableSet;
import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import com.sudokku.emeraldapple.config.EmeraldAppleConfig;
import com.sudokku.emeraldapple.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

import java.util.Comparator;
import java.util.Optional;
import java.util.Set;

public class FollowPlayerSensor extends Sensor<Villager> {

    public FollowPlayerSensor() {
        super(20); // scan rate: once per second (20 ticks) per D-05
    }

    @Override
    public Set<MemoryModuleType<?>> requires() {
        return ImmutableSet.of(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER);
    }

    @Override
    protected void doTick(ServerLevel level, Villager villager) {
        var brain = villager.getBrain();
        double range = EmeraldAppleConfig.get().villager_follow_range;

        Optional<Player> holder = brain.getMemory(MemoryModuleType.NEAREST_PLAYERS)
            .flatMap(players -> players.stream()
                .filter(p -> isHoldingApple(p) && p.distanceToSqr(villager) <= range * range)
                .min(Comparator.comparingDouble(p -> p.distanceToSqr(villager))));

        holder.ifPresentOrElse(
            p -> brain.setMemory(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER, p),
            () -> brain.eraseMemory(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER)
        );
    }

    private boolean isHoldingApple(Player player) {
        return player.getMainHandItem().is(ModItems.EMERALD_APPLE)
            || player.getOffhandItem().is(ModItems.EMERALD_APPLE);
    }
}
