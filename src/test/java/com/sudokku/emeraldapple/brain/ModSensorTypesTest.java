package com.sudokku.emeraldapple.brain;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ModSensorTypesTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void nearestEmeraldApplePlayerIsRegistered() {
        assertNotNull(ModSensorTypes.NEAREST_EMERALD_APPLE_PLAYER,
            "NEAREST_EMERALD_APPLE_PLAYER must be non-null after class loading");
    }
}
