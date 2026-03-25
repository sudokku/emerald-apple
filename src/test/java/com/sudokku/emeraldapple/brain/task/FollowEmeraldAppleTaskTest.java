package com.sudokku.emeraldapple.brain.task;

import com.sudokku.emeraldapple.brain.ModMemoryModuleTypes;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.schedule.Activity;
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
    void preconditionMapDoesNotContainIsPanicking() throws Exception {
        // IS_PANICKING is not in the Villager brain's memory map. Including it as a precondition
        // causes Brain.checkMemory to always return false (null key → returns 0), silently
        // blocking the task from ever starting. It must NOT be present in the precondition map.
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();

        Field entryConditionField = Behavior.class.getDeclaredField("entryCondition");
        entryConditionField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<MemoryModuleType<?>, MemoryStatus> entryCondition =
            (Map<MemoryModuleType<?>, MemoryStatus>) entryConditionField.get(task);

        assertFalse(entryCondition.containsKey(MemoryModuleType.IS_PANICKING),
            "Precondition map must NOT contain IS_PANICKING — it is absent from the Villager brain and would permanently block task start");
    }

    @Test
    void preconditionMapHasExactlyOneEntry() throws Exception {
        // The only valid precondition is NEAREST_TEMPTING_PLAYER=VALUE_PRESENT.
        // IS_PANICKING was removed because it is not in the Villager brain memory map.
        FollowEmeraldAppleTask task = new FollowEmeraldAppleTask();

        Field entryConditionField = Behavior.class.getDeclaredField("entryCondition");
        entryConditionField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<MemoryModuleType<?>, MemoryStatus> entryCondition =
            (Map<MemoryModuleType<?>, MemoryStatus>) entryConditionField.get(task);

        assertEquals(1, entryCondition.size(),
            "Precondition map must have exactly 1 entry: NEAREST_TEMPTING_PLAYER=VALUE_PRESENT");
    }

    @Test
    void panicActivityConstantExists() {
        // VILL-10: canStillUse guards against Activity.PANIC (zombie attack) so that
        // the villager stops following and is free to flee. Verify the Activity constant
        // is resolvable — a NoSuchFieldError at runtime would silently break the guard.
        assertNotNull(Activity.PANIC, "Activity.PANIC must exist in MC 1.21.11");
    }

    @Test
    void raidActivityConstantsExist() {
        // VILL-10: canStillUse also guards against RAID, PRE_RAID, and HIDE so that
        // villagers stop following during all combat/siege scenarios.
        assertNotNull(Activity.RAID,     "Activity.RAID must exist in MC 1.21.11");
        assertNotNull(Activity.PRE_RAID, "Activity.PRE_RAID must exist in MC 1.21.11");
        assertNotNull(Activity.HIDE,     "Activity.HIDE must exist in MC 1.21.11");
    }
}
