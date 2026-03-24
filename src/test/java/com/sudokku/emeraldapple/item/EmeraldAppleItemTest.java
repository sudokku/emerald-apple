package com.sudokku.emeraldapple.item;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmeraldAppleItemTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test void firstEatNoEffect() { assertEquals(0, EmeraldAppleItem.computeNewAmplifier(-1, 5)); }
    @Test void levelOneToTwo() { assertEquals(1, EmeraldAppleItem.computeNewAmplifier(0, 5)); }
    @Test void levelTwoToThree() { assertEquals(2, EmeraldAppleItem.computeNewAmplifier(1, 5)); }
    @Test void levelFourToFive() { assertEquals(4, EmeraldAppleItem.computeNewAmplifier(3, 5)); }
    @Test void capsAtMaxLevel() { assertEquals(4, EmeraldAppleItem.computeNewAmplifier(4, 5)); }
    @Test void customMaxLevelThree() { assertEquals(2, EmeraldAppleItem.computeNewAmplifier(4, 3)); }
    @Test void maxLevelOne_firstEat() { assertEquals(0, EmeraldAppleItem.computeNewAmplifier(-1, 1)); }
    @Test void maxLevelOne_atCap() { assertEquals(0, EmeraldAppleItem.computeNewAmplifier(0, 1)); }
    @Test void durationTwoMinutes() { assertEquals(2400, EmeraldAppleItem.durationToTicks(120)); }
    @Test void durationOneSecond() { assertEquals(20, EmeraldAppleItem.durationToTicks(1)); }

    // --- computeDurationTicks tests ---

    @Test void computeNoneAmp0() { assertEquals(2400, EmeraldAppleItem.computeDurationTicks(120, 0, "none", 1.0)); }
    @Test void computeNoneAmp4() { assertEquals(2400, EmeraldAppleItem.computeDurationTicks(120, 4, "none", 1.0)); }
    @Test void computeAdditiveAmp0() { assertEquals(2400, EmeraldAppleItem.computeDurationTicks(120, 0, "additive", 30.0)); }
    @Test void computeAdditiveAmp1() { assertEquals(3000, EmeraldAppleItem.computeDurationTicks(120, 1, "additive", 30.0)); }
    @Test void computeAdditiveAmp4() { assertEquals(4800, EmeraldAppleItem.computeDurationTicks(120, 4, "additive", 30.0)); }
    @Test void computeMultiplyAmp0() { assertEquals(1200, EmeraldAppleItem.computeDurationTicks(60, 0, "multiply", 2.0)); }
    @Test void computeMultiplyAmp1() { assertEquals(2400, EmeraldAppleItem.computeDurationTicks(60, 1, "multiply", 2.0)); }
    @Test void computeMultiplyAmp3() { assertEquals(9600, EmeraldAppleItem.computeDurationTicks(60, 3, "multiply", 2.0)); }
    @Test void computeMultiplyFractional() { assertEquals(450, EmeraldAppleItem.computeDurationTicks(10, 2, "multiply", 1.5)); }
    @Test void computeUnknownTypeFallsToNone() { assertEquals(2400, EmeraldAppleItem.computeDurationTicks(120, 4, "unknown", 5.0)); }
}
