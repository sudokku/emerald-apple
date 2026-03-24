package com.sudokku.emeraldapple.brain;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ModMemoryModuleTypesTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void nearestTemptingPlayerIsRegistered() {
        assertNotNull(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER,
            "NEAREST_TEMPTING_PLAYER must be non-null after class loading");
    }
}
