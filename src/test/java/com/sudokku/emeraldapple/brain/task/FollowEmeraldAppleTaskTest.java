package com.sudokku.emeraldapple.brain.task;

import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FollowEmeraldAppleTaskTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void taskIsInstantiable() {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();
        assertNotNull(task, "FollowEmeraldAppleTask must be instantiable without errors");
    }

    @Test
    void timedOutAlwaysReturnsFalseForZero() {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();
        assertFalse(task.timedOut(0L), "timedOut(0) must return false — task never clock-expires");
    }

    @Test
    void timedOutAlwaysReturnsFalseForMaxValue() {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();
        assertFalse(task.timedOut(Long.MAX_VALUE), "timedOut(Long.MAX_VALUE) must return false — task never clock-expires");
    }

    @Test
    void preconditionMapContainsNearestTemptingPlayerValuePresent() throws Exception {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();

        // Access Behavior's entryCondition field via reflection
        Field entryConditionField = Behavior.class.getDeclaredField("entryCondition");
        entryConditionField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<MemoryModuleType<?>, MemoryStatus> entryCondition =
            (Map<MemoryModuleType<?>, MemoryStatus>) entryConditionField.get(task);

        assertTrue(entryCondition.containsKey(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER),
            "Precondition map must contain NEAREST_TEMPTING_PLAYER");
        assertEquals(MemoryStatus.VALUE_PRESENT,
            entryCondition.get(ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER),
            "NEAREST_TEMPTING_PLAYER must map to VALUE_PRESENT");
    }

    @Test
    void preconditionMapContainsIsPanickingValueAbsent() throws Exception {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();

        Field entryConditionField = Behavior.class.getDeclaredField("entryCondition");
        entryConditionField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<MemoryModuleType<?>, MemoryStatus> entryCondition =
            (Map<MemoryModuleType<?>, MemoryStatus>) entryConditionField.get(task);

        assertTrue(entryCondition.containsKey(MemoryModuleType.IS_PANICKING),
            "Precondition map must contain IS_PANICKING");
        assertEquals(MemoryStatus.VALUE_ABSENT,
            entryCondition.get(MemoryModuleType.IS_PANICKING),
            "IS_PANICKING must map to VALUE_ABSENT");
    }

    @Test
    void preconditionMapHasExactlyTwoEntries() throws Exception {
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();

        Field entryConditionField = Behavior.class.getDeclaredField("entryCondition");
        entryConditionField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<MemoryModuleType<?>, MemoryStatus> entryCondition =
            (Map<MemoryModuleType<?>, MemoryStatus>) entryConditionField.get(task);

        assertEquals(2, entryCondition.size(),
            "Precondition map must have exactly 2 entries: NEAREST_TEMPTING_PLAYER and IS_PANICKING");
    }
}
