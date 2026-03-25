package com.sudokku.emeraldapple.mixin;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.sudokku.emeraldapple.brain.task.FollowEmeraldAppleTask;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.schedule.Activity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public abstract class VillagerMixin {

    @Inject(
        method = "registerBrainGoals(Lnet/minecraft/world/entity/ai/Brain;)V",
        at = @At("RETURN")
    )
    private void emeraldApple$injectBrainTasks(Brain<Villager> brain, CallbackInfo ci) {
        ImmutableList<Pair<Integer, FollowEmeraldAppleTask>> tasks = ImmutableList.of(
            Pair.of(4, new FollowEmeraldAppleTask())
        );
        // Register in all three waking activities so employed villagers follow during WORK
        // and MEET periods, not just IDLE. Villager schedule: IDLE(0-2000), WORK(2000-9000),
        // MEET(9000-11000), IDLE(11000-12000), REST(12000-24000). Priority 4 places follow
        // between vanilla gift/trade behaviors (priority 3) and look behaviors (priority 5).
        brain.addActivity(Activity.IDLE, tasks);
        brain.addActivity(Activity.WORK, tasks);
        brain.addActivity(Activity.MEET, tasks);
    }
}
