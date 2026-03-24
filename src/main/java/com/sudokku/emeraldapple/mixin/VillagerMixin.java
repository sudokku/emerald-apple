package com.sudokku.emeraldapple.mixin;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.sudokku.emeraldapple.brain.task.FollowEmeraldAppleTaskSkeleton;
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
        brain.addActivity(
            Activity.IDLE,
            ImmutableList.of(
                Pair.of(4, new FollowEmeraldAppleTaskSkeleton())
            )
        );
    }
}
