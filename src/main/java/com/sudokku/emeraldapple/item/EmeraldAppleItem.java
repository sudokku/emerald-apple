package com.sudokku.emeraldapple.item;

import com.sudokku.emeraldapple.config.EmeraldAppleConfig;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EmeraldAppleItem extends Item {
    public EmeraldAppleItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        ItemStack result = super.finishUsingItem(stack, world, user);
        if (!world.isClientSide() && user instanceof Player player) {
            int maxLevel = EmeraldAppleConfig.get().max_hero_level;
            int durationTicks = durationToTicks(EmeraldAppleConfig.get().hero_effect_duration_seconds);

            MobEffectInstance existing = player.getEffect(MobEffects.HERO_OF_THE_VILLAGE);
            int currentAmplifier = (existing != null) ? existing.getAmplifier() : -1;
            int newAmplifier = computeNewAmplifier(currentAmplifier, maxLevel);

            player.removeEffect(MobEffects.HERO_OF_THE_VILLAGE);
            player.addEffect(new MobEffectInstance(
                MobEffects.HERO_OF_THE_VILLAGE,
                durationTicks,
                newAmplifier,
                false,  // ambient
                true,   // visible (particles)
                true    // showIcon (HUD icon)
            ));
        }
        return result;
    }

    static int computeNewAmplifier(int currentAmplifier, int maxLevel) {
        return Math.min(currentAmplifier + 1, maxLevel - 1);
    }

    static int durationToTicks(int seconds) {
        return seconds * 20;
    }
}
