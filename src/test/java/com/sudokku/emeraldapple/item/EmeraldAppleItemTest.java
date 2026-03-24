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
}
