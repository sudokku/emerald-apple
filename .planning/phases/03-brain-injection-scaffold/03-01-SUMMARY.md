---
phase: 03-brain-injection-scaffold
plan: 01
subsystem: ai
tags: [brain, sensor, memory, mixin, villager, fabric]

requires:
  - phase: 02-eat-effect-and-config
    provides: EmeraldAppleConfig with villager_follow_range, ModItems.EMERALD_APPLE item reference

provides:
  - ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER registered to emerald_apple:nearest_tempting_player
  - ModSensorTypes.NEAREST_EMERALD_APPLE_PLAYER registered to emerald_apple:nearest_emerald_apple_player
  - FollowPlayerSensor that writes/erases NEAREST_TEMPTING_PLAYER memory based on apple-holding player proximity
  - VillagerAccessor @Mixin with @Accessor/@Mutable for MEMORY_TYPES and SENSOR_TYPES static fields
  - Villager static lists expanded in onInitialize() before any brain is constructed

affects:
  - 03-02-PLAN (skeleton task that reads NEAREST_TEMPTING_PLAYER memory)
  - 04-follow-behavior (full follow task that replaces skeleton)

tech-stack:
  added: []
  patterns:
    - "Minecraft Bootstrap.bootStrap() pattern for unit tests that touch MC registries"
    - "Mojang-mapped class names: Villager (not VillagerEntity), MEMORY_TYPES/SENSOR_TYPES (not MEMORY_MODULES/SENSORS)"
    - "MemoryModuleType registered with Optional.empty() for transient server-side memory (no codec)"
    - "SensorType registered with factory method reference (ClassName::new)"
    - "VillagerAccessor @Mixin(Villager.class) interface with @Accessor + @Mutable for static field read/write"
    - "onInitialize() order: Config -> register types -> expand Villager static lists -> ModItems"

key-files:
  created:
    - src/main/java/com/sudokku/emeraldapple/brain/ModMemoryModuleTypes.java
    - src/main/java/com/sudokku/emeraldapple/brain/ModSensorTypes.java
    - src/main/java/com/sudokku/emeraldapple/brain/sensor/FollowPlayerSensor.java
    - src/main/java/com/sudokku/emeraldapple/mixin/VillagerAccessor.java
    - src/test/java/com/sudokku/emeraldapple/brain/ModMemoryModuleTypesTest.java
    - src/test/java/com/sudokku/emeraldapple/brain/ModSensorTypesTest.java
  modified:
    - src/main/java/com/sudokku/emeraldapple/EmeraldAppleMod.java
    - src/main/resources/emerald_apple.mixins.json

key-decisions:
  - "Use net.minecraft.world.entity.npc.villager.Villager (extra villager subpackage) not net.minecraft.world.entity.npc.Villager"
  - "Use net.minecraft.resources.Identifier (Fabric Loom mapping) not net.minecraft.resources.ResourceLocation"
  - "Unit tests require SharedConstants.tryDetectVersion() + Bootstrap.bootStrap() to initialize MC registry before class loading"
  - "MEMORY_TYPES and SENSOR_TYPES field names confirmed correct (not Yarn-mapped MEMORY_MODULES/SENSORS)"

patterns-established:
  - "Bootstrap pattern: all MC-registry tests call SharedConstants.tryDetectVersion() + Bootstrap.bootStrap() in @BeforeAll"
  - "Brain scaffold: register type -> expand Villager static list -> verified by unit test"

requirements-completed:
  - VILL-01
  - VILL-02
  - VILL-03
  - VILL-04
  - VILL-05

duration: 4min
completed: 2026-03-24
---

# Phase 3 Plan 1: Brain Injection Scaffold Summary

**Custom MemoryModuleType and SensorType registered and injected into Villager's brain via VillagerAccessor Mixin, with FollowPlayerSensor that writes nearest apple-holding player to brain memory**

## Performance

- **Duration:** 4 min
- **Started:** 2026-03-24T21:55:11Z
- **Completed:** 2026-03-24T22:00:00Z
- **Tasks:** 1
- **Files modified:** 8

## Accomplishments

- `ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER` registered to `emerald_apple:nearest_tempting_player` using `MemoryModuleType<Player>` with no codec (transient server-side memory)
- `ModSensorTypes.NEAREST_EMERALD_APPLE_PLAYER` registered to `emerald_apple:nearest_emerald_apple_player` via `SensorType(FollowPlayerSensor::new)`
- `FollowPlayerSensor` implements `requires()` and `doTick()` with 20-tick scan rate, reading `NEAREST_PLAYERS` brain memory and writing/erasing `NEAREST_TEMPTING_PLAYER`
- `VillagerAccessor` Mixin interface with `@Accessor`/`@Mutable` for `MEMORY_TYPES` and `SENSOR_TYPES` static fields on `Villager` class
- `EmeraldAppleMod.onInitialize()` expanded to register types and expand Villager static lists in D-11 order before `ModItems.initialize()`
- Unit tests with Bootstrap initialization confirm static fields are non-null after class loading

## Task Commits

Each task was committed atomically:

1. **Task 1: Create registration classes, accessor, and sensor** - `8a3fc4b` (feat)

## Files Created/Modified

- `src/main/java/com/sudokku/emeraldapple/brain/ModMemoryModuleTypes.java` - NEAREST_TEMPTING_PLAYER MemoryModuleType registration
- `src/main/java/com/sudokku/emeraldapple/brain/ModSensorTypes.java` - NEAREST_EMERALD_APPLE_PLAYER SensorType registration
- `src/main/java/com/sudokku/emeraldapple/brain/sensor/FollowPlayerSensor.java` - Sensor detecting apple-holding players via NEAREST_PLAYERS memory
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerAccessor.java` - @Accessor/@Mutable Mixin for Villager MEMORY_TYPES/SENSOR_TYPES fields
- `src/main/java/com/sudokku/emeraldapple/EmeraldAppleMod.java` - Added type registration and Villager list expansion in onInitialize()
- `src/main/resources/emerald_apple.mixins.json` - Added VillagerAccessor to mixins array
- `src/test/java/com/sudokku/emeraldapple/brain/ModMemoryModuleTypesTest.java` - Unit test: NEAREST_TEMPTING_PLAYER non-null
- `src/test/java/com/sudokku/emeraldapple/brain/ModSensorTypesTest.java` - Unit test: NEAREST_EMERALD_APPLE_PLAYER non-null

## Decisions Made

- Villager class is at `net.minecraft.world.entity.npc.villager.Villager` (extra `villager` subpackage) not `npc.Villager` — verified from decompiled sources jar
- Fabric Loom remaps `ResourceLocation` to `Identifier` — must use `net.minecraft.resources.Identifier`
- Unit tests require `SharedConstants.tryDetectVersion()` + `Bootstrap.bootStrap()` in `@BeforeAll` to initialize the MC registry before any `BuiltInRegistries` access

## Deviations from Plan

### Auto-fixed Issues

**1. [Rule 1 - Bug] Used Identifier instead of ResourceLocation**
- **Found during:** Task 1 (compilation)
- **Issue:** Plan specified `ResourceLocation.fromNamespaceAndPath()` but Fabric Loom remaps to `Identifier`; class `net.minecraft.resources.ResourceLocation` does not exist in the mapped jar
- **Fix:** Changed import and usage to `net.minecraft.resources.Identifier.fromNamespaceAndPath()` matching existing codebase pattern (ModItems.java)
- **Files modified:** ModMemoryModuleTypes.java, ModSensorTypes.java
- **Verification:** `./gradlew compileJava` succeeded
- **Committed in:** 8a3fc4b

**2. [Rule 1 - Bug] Corrected Villager package to npc.villager subpackage**
- **Found during:** Task 1 (compilation)
- **Issue:** Plan specified `net.minecraft.world.entity.npc.Villager` but actual class is at `net.minecraft.world.entity.npc.villager.Villager` (extra `villager` subpackage) — verified from decompiled jar
- **Fix:** Updated all four files to use the correct fully-qualified package
- **Files modified:** FollowPlayerSensor.java, VillagerAccessor.java, EmeraldAppleMod.java
- **Verification:** `./gradlew compileJava` succeeded
- **Committed in:** 8a3fc4b

**3. [Rule 2 - Missing Critical] Added Bootstrap.bootStrap() to unit tests**
- **Found during:** Task 1 (test execution)
- **Issue:** Plan's test code did not include MC bootstrap initialization; tests failed with "Not bootstrapped" IllegalArgumentException when accessing BuiltInRegistries
- **Fix:** Added `SharedConstants.tryDetectVersion()` + `Bootstrap.bootStrap()` in `@BeforeAll` matching the pattern in existing `EmeraldAppleItemTest`
- **Files modified:** ModMemoryModuleTypesTest.java, ModSensorTypesTest.java
- **Verification:** `./gradlew test` passes all tests
- **Committed in:** 8a3fc4b

---

**Total deviations:** 3 auto-fixed (2 bugs in plan specifications, 1 missing critical test infrastructure)
**Impact on plan:** All fixes were necessary for compilation and test correctness. No scope creep.

## Issues Encountered

- The plan used Yarn-style package paths (corrected by the RESEARCH.md for Villager) but the `ResourceLocation` vs `Identifier` discrepancy and the extra `villager` subpackage in the Villager class path required direct source jar inspection to resolve
- Both issues were caught at compile time and fixed with zero ambiguity

## User Setup Required

None - no external service configuration required.

## Next Phase Readiness

- Brain scaffold complete: MemoryModuleType and SensorType registered, Villager lists expanded, sensor wired
- Plan 03-02 can now inject the skeleton task into Villager's IDLE activity via VillagerMixin targeting `registerBrainGoals`
- Phase 4 can replace the skeleton task class with full follow locomotion behavior

---
*Phase: 03-brain-injection-scaffold*
*Completed: 2026-03-24*

## Self-Check: PASSED

- All 6 new files exist on disk
- Task commit 8a3fc4b verified in git log
