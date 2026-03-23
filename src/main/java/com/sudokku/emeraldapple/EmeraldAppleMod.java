package com.sudokku.emeraldapple;

import com.sudokku.emeraldapple.item.ModItems;
import net.fabricmc.api.ModInitializer;

public class EmeraldAppleMod implements ModInitializer {
    public static final String MOD_ID = "emerald_apple";

    @Override
    public void onInitialize() {
        // Phase 1: items only
        ModItems.initialize();
        // Phase 2 adds: EmeraldAppleConfig.load()
        // Phase 3 adds: ModMemoryModuleTypes.register(), ModSensorTypes.register(),
        //               VillagerEntityAccessor list expansion
    }
}
