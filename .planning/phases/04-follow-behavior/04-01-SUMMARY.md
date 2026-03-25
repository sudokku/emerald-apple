---
phase: 04-follow-behavior
plan: 01
subsystem: brain
tags: [fabric, minecraft, brain-task, behavior, villager, memory, sensor]

# Dependency graph
requires:
  - phase: 03-brain-injection-scaffold
    provides: "VillagerMixin with skeleton task, ModMemoryModuleTypes.NEAREST_TEMPTING_PLAYER, FollowPlayerSensor wiring"
provides:
  - "FollowEmeraldAppleTask: real navigation Behavior<Villager> that makes villagers follow apple-holding players"
  - "Unit tests verifying precondition map, timedOut override, and task instantiability"
  - "VillagerMixin updated to use real task instead of skeleton"
  - "Skeleton file deleted — no dead code remains"
affects:
  - 04-follow-behavior
  - integration-testing
  - texture-and-assets

# Tech tracking
tech-stack:
  added: []
  patterns:
    - "Brain Behavior<E>: override timedOut() to return false for tasks that should run indefinitely until memory clears"
    - "Precondition map pattern: IS_PANICKING->VALUE_ABSENT guards panic state; NEAREST_TEMPTING_PLAYER->VALUE_PRESENT guards sensor output"
    - "Anti-jitter pattern: erase WALK_TARGET when within CLOSE_ENOUGH_DIST, keep LOOK_TARGET for visual tracking"
    - "Memory-driven stop: canStillUse checks hasMemoryValue rather than explicit player reference — covers both range and item-drop cases"
    - "TDD with fabric-loader-junit: use reflection on Behavior.entryCondition field to verify precondition map without real ServerLevel"

key-files:
  created:
    - src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTask.java
    - src/test/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskTest.java
  modified:
    - src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java
  deleted:
    - src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java

key-decisions:
  - "timedOut() returns false — task has no clock expiry; canStillUse handles all termination via memory absence"
  - "Baby villager check in checkExtraStartConditions only (D-02) — handles grow-up scenario correctly"
  - "WALK_SPEED=0.6f, CLOSE_ENOUGH_DIST=2 hardcoded constants (D-07) — sufficient for v1"
  - "Re-read NEAREST_TEMPTING_PLAYER every tick (D-04) — no captured player reference, handles player swap safely"

patterns-established:
  - "Brain task unit testing: use reflection on Behavior.entryCondition to verify precondition map without instantiating ServerLevel or Villager"
  - "Navigation memory writes: LOOK_TARGET uses EntityTracker(player, true), WALK_TARGET uses EntityTracker(player, false)"

requirements-completed: [VILL-07, VILL-08, VILL-09, VILL-10, VILL-11, VILL-12]

# Metrics
duration: 2min
completed: 2026-03-25
---

# Phase 4 Plan 1: Follow Behavior Implementation Summary

**FollowEmeraldAppleTask: Behavior<Villager> with IS_PANICKING guard, memory-driven navigation writes (WALK_TARGET/LOOK_TARGET), anti-jitter 2-block stop, and reflection-based unit tests**

## Performance

- **Duration:** 2 min
- **Started:** 2026-03-25T01:49:09Z
- **Completed:** 2026-03-25T01:51:32Z
- **Tasks:** 2
- **Files modified:** 4 (2 created, 1 updated, 1 deleted)

## Accomplishments
- Implemented complete `FollowEmeraldAppleTask` extending `Behavior<Villager>` with all guard conditions and navigation logic
- Added unit tests using reflection to verify precondition map entries without a running Minecraft server
- Updated `VillagerMixin` to use the real task instead of the scaffold skeleton
- Deleted `FollowEmeraldAppleTaskSkeleton.java` — no dead code remains in the codebase

## Task Commits

Each task was committed atomically:

1. **Task 1 (RED): Add failing tests** - `ce7ea68` (test)
2. **Task 1 (GREEN): Implement FollowEmeraldAppleTask** - `2910aaa` (feat)
3. **Task 2: Wire VillagerMixin and delete skeleton** - `ed43e1b` (feat)

_Note: TDD task had two commits (test RED then feat GREEN)_

## Files Created/Modified
- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTask.java` - Real follow task with navigation logic, baby guard, precondition map with IS_PANICKING->VALUE_ABSENT
- `src/test/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskTest.java` - Unit tests verifying timedOut, precondition map contents, and instantiability via reflection
- `src/main/java/com/sudokku/emeraldapple/mixin/VillagerMixin.java` - Updated import and constructor call to use FollowEmeraldAppleTask
- `src/main/java/com/sudokku/emeraldapple/brain/task/FollowEmeraldAppleTaskSkeleton.java` - Deleted

## Decisions Made
- Precondition map uses `ImmutableMap.of(NEAREST_TEMPTING_PLAYER, VALUE_PRESENT, IS_PANICKING, VALUE_ABSENT)` — no explicit panic check in tick() since Brain skips the task before it starts when villager is panicking
- `timedOut()` returns `false` unconditionally — the sensor drives termination by erasing the memory, canStillUse catches the erasure
- Unit tests use `Behavior.getDeclaredField("entryCondition")` reflection since Villager cannot be instantiated in fabric-loader-junit without a full server

## Deviations from Plan

None - plan executed exactly as written.

## Issues Encountered
None

## User Setup Required
None - no external service configuration required.

## Next Phase Readiness
- Follow behavior is fully implemented and wired into the brain system
- `./gradlew build` passes with all tests green
- Phase 4 Plan 1 is the final plan — phase 4 is complete when this summary is committed
- The mod is functionally complete for v1: item, effects, config, sensor, memory registration, and follow task are all in place

## Self-Check: PASSED

- FollowEmeraldAppleTask.java: FOUND
- FollowEmeraldAppleTaskTest.java: FOUND
- Skeleton.java: CONFIRMED DELETED
- Commit ce7ea68 (test RED): FOUND
- Commit 2910aaa (feat GREEN): FOUND
- Commit ed43e1b (mixin + delete): FOUND

---
*Phase: 04-follow-behavior*
*Completed: 2026-03-25*
