---
phase: 03-brain-injection-scaffold
plan: 02
subsystem: ai
tags: [brain, task, mixin, villager, skeleton, fabric]

requires:
  - phase: 03-brain-injection-scaffold
    plan: 01
    provides: ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER, VillagerAccessor Mixin, brain scaffold wired in onInitialize

provides:
  - FollowEmeraldAppleTaskSkeleton: Behavior<Villager> skeleton that fires when NEAREST_TEMPTING_PLAYER memory is present
  - VillagerMixin: injects skeleton task into IDLE activity at priority 4 via registerBrainGoals RETURN injection

affects:
  - 04-follow-behavior (skeleton task replaced with full locomotion follow task)

tech-stack:
  added: []
  patterns:
    - "Behavior<Villager> base class (not MultiTickTask) for Brain tasks in Mojang-mapped 1.21.11"
    - "VillagerMixin @Inject at RETURN of registerBrainGoals to append to already-populated IDLE activity"
    - "brain.addActivity(Activity.IDLE, ImmutableList<Pair<Integer, BehaviorControl>>) for non-destructive task injection"
    - "MemoryStatus.VALUE_PRESENT (not MemoryModuleStatus) as ImmutableMap precondition in Behavior constructor"
    - "canStillUse() returning false causes task to exit immediately after start() fires"

key-files:
  created:
    - src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java
    - src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java
  modified:
    - src/main/resources/emerald_apple.mixins.json

key-decisions:
  - "Villager package is net.minecraft.world.entity.npc.villager.Villager (extra villager subpackage) — same finding as Plan 01"
  - "brain.addActivity() merges into availableBehaviorsByPriority without overwriting existing IDLE tasks"
  - "Priority 4 chosen for skeleton task — sits between vanilla social behaviors (3) and schedule updater (99)"

requirements-completed:
  - VILL-06

duration: 5min
completed: 2026-03-25
---

# Phase 3 Plan 2: Brain Injection Scaffold (Skeleton Task) Summary

**FollowEmeraldAppleTaskSkeleton injected into Villager's IDLE Brain activity via VillagerMixin at registerBrainGoals RETURN, completing the Phase 3 Brain injection pipeline end-to-end**

## Performance

- **Duration:** 5 min
- **Started:** 2026-03-25
- **Completed:** 2026-03-25
- **Tasks:** 1 auto + 1 checkpoint (human-verify pending)
- **Files modified:** 3

## Accomplishments

- `FollowEmeraldAppleTaskSkeleton` created — extends `Behavior<Villager>`, requires `NEAREST_TEMPTING_PLAYER` memory present, logs debug message in `start()`, exits immediately via `canStillUse() = false`
- `VillagerMixin` created — `@Mixin(Villager.class)`, injects at `@At("RETURN")` of `registerBrainGoals`, adds skeleton task to `Activity.IDLE` at priority 4 using `brain.addActivity()`
- `emerald_apple.mixins.json` updated — `VillagerMixin` added to `mixins` array alongside `VillagerAccessor`
- `./gradlew build` passes (BUILD SUCCESSFUL, all tests pass)

## Task Commits

Each task was committed atomically:

1. **Task 1: Create skeleton task and VillagerMixin** - `7c48031` (feat)

## Files Created/Modified

- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java` - Skeleton Behavior<Villager> task with NEAREST_TEMPTING_PLAYER precondition and debug log
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java` - Mixin injecting skeleton into IDLE activity at registerBrainGoals RETURN
- `src/main/resources/emerald_apple.mixins.json` - Added VillagerMixin to mixins array

## Decisions Made

- Priority 4 for the skeleton task in IDLE activity — confirmed appropriate gap between vanilla social (3) and schedule (99)
- `brain.addActivity()` used (not `brain.setTaskList()`) to non-destructively merge with existing IDLE tasks
- Villager import confirmed as `net.minecraft.world.entity.npc.villager.Villager` (same extra subpackage as Plan 01)

## Deviations from Plan

None - plan executed exactly as written. Mojang-mapped names from RESEARCH.md applied correctly on first attempt. Build passed without modification.

## Issues Encountered

None.

## User Setup Required

Task 2 (human-verify) requires running `./gradlew runClient` and verifying in-game that:
1. Game starts without crash (no IllegalStateException, no MixinError)
2. F3 Brain debug shows `emerald_apple:nearest_tempting_player` memory slot on a villager
3. Memory populates when holding Emerald Apple within 16 blocks
4. Memory clears when switching to non-apple item or moving out of range
5. Log contains `[EmeraldApple] FollowTask skeleton started for villager` when memory is present

## Next Phase Readiness

- Phase 3 complete once human-verify checkpoint passes
- Phase 4 can replace `FollowEmeraldAppleTaskSkeleton` with the full locomotion follow task
- All Brain scaffold infrastructure is in place: memory type, sensor type, Villager static list expansion, IDLE task injection

---
*Phase: 03-brain-injection-scaffold*
*Completed: 2026-03-25*

## Self-Check: PASSED

- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java` exists
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java` exists
- `src/main/resources/emerald_apple.mixins.json` updated with VillagerMixin
- Task commit 7c48031 verified in git log
- `./gradlew build` BUILD SUCCESSFUL
