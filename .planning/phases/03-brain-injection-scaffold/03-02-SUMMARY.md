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

- **Duration:** ~15 min (including in-game verification)
- **Started:** 2026-03-25
- **Completed:** 2026-03-25
- **Tasks:** 1 auto + 1 human-verify checkpoint (approved)
- **Files modified:** 3

## Accomplishments

- `FollowEmeraldAppleTaskSkeleton` created — extends `Behavior<Villager>`, requires `NEAREST_TEMPTING_PLAYER` memory present, logs message in `start()`, exits immediately via `canStillUse() = false`
- `VillagerMixin` created — `@Mixin(Villager.class)`, injects at `@At("RETURN")` of `registerBrainGoals`, adds skeleton task to `Activity.IDLE` at priority 4 using `brain.addActivity()`
- `emerald_apple.mixins.json` updated — `VillagerMixin` added to `mixins` array alongside `VillagerAccessor`
- `./gradlew build` passes (BUILD SUCCESSFUL, all tests pass)
- Human-verified in-game: game starts without crash, F3 Brain debug shows custom memory and sensor, INFO log message appears 20 times/second confirming skeleton task fires when `NEAREST_TEMPTING_PLAYER` memory is present

## Task Commits

Each task was committed atomically:

1. **Task 1: Create skeleton task and VillagerMixin** - `7c48031` (feat)
2. **Debug fix: LOGGER.debug → LOGGER.info** - `36f0dac` (fix — deviation Rule 1)
3. **Task 2: In-game verification** — approved by human; no additional code commit

## Files Created/Modified

- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java` - Skeleton Behavior<Villager> task with NEAREST_TEMPTING_PLAYER precondition and INFO log
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java` - Mixin injecting skeleton into IDLE activity at registerBrainGoals RETURN
- `src/main/resources/emerald_apple.mixins.json` - Added VillagerMixin to mixins array

## Decisions Made

- Priority 4 for the skeleton task in IDLE activity — confirmed appropriate gap between vanilla social (3) and schedule (99)
- `brain.addActivity()` used (not `brain.setTaskList()`) to non-destructively merge with existing IDLE tasks
- Villager import confirmed as `net.minecraft.world.entity.npc.villager.Villager` (same extra subpackage as Plan 01)

## Deviations from Plan

### Auto-fixed Issues

**1. [Rule 1 - Bug] LOGGER.debug not visible in runClient log level**
- **Found during:** Task 2 (in-game verification)
- **Issue:** The skeleton task log message was absent in the terminal because `runClient` defaults to INFO log level and the original code used `LOGGER.debug(...)`
- **Fix:** Changed `LOGGER.debug` to `LOGGER.info` in `FollowEmeraldAppleTaskSkeleton.java`
- **Files modified:** `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java`
- **Verification:** INFO log message appeared 20 times/second in runClient output; human confirmed
- **Committed in:** `36f0dac`

---

**Total deviations:** 1 auto-fixed (Rule 1 — bug fix)
**Impact on plan:** Fix was necessary to satisfy the in-game verification acceptance criterion. No scope creep. Phase 4 should downgrade back to DEBUG once real navigation is wired.

## Issues Encountered

None beyond the debug log level deviation documented above.

## User Setup Required

None — in-game verification is complete and approved.

## Next Phase Readiness

- Phase 3 Brain injection pipeline proven end-to-end: registration (Plan 01) + injection (this plan) + runtime execution all verified
- Phase 4 (Follow Behavior) can replace `FollowEmeraldAppleTaskSkeleton` with the real follow task using `WalkToTarget`/`NavigateToEntity` and add behavioral guards (baby, sleeping, panicking)
- `VillagerMixin` injection point and priority 4 confirmed correct — Phase 4 only needs to swap the task class
- Consider reverting `LOGGER.info` back to `LOGGER.debug` in the final task once navigation is confirmed working

---
*Phase: 03-brain-injection-scaffold*
*Completed: 2026-03-25*

## Self-Check: PASSED

- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java` exists
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java` exists
- `src/main/resources/emerald_apple.mixins.json` updated with VillagerMixin
- Task commit `7c48031` verified in git log
- Debug fix commit `36f0dac` verified in git log
- Human verification approved — Brain injection pipeline confirmed working end-to-end
