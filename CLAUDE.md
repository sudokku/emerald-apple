<!-- GSD:project-start source:PROJECT.md -->
## Project

**Emerald Apple**

A Fabric mod for Minecraft Java Edition 1.21.11 that adds a single new food item — the **Emerald Apple**. The mod serves two purposes: letting players relocate villagers by holding the apple (villagers follow the holder), and granting a stacking Hero of the Village effect when eaten (Level I–V, with each apple upgrading the level and resetting the 2-minute timer).

**Core Value:** Players can effortlessly relocate villagers and earn stackable trade discounts using a single craftable item that fits naturally into vanilla Minecraft mechanics.

### Constraints

- **Tech Stack**: Fabric (not Forge/NeoForge) — mod uses Fabric-specific APIs (Mixins, Fabric Registry, Fabric API)
- **Minecraft Version**: 1.21.11 only for v1 — the last obfuscated release before 26.1
- **No external config libs**: Gson (bundled with Minecraft) is sufficient for 3 config values
- **Brain system only**: No Goal injection for villagers — Brain Tasks + Sensors + MemoryModules exclusively
<!-- GSD:project-end -->

<!-- GSD:stack-start source:research/STACK.md -->
## Technology Stack

## Recommended Stack
### Core Technologies
| Technology | Version | Purpose | Why Recommended |
|------------|---------|---------|-----------------|
| Java (JDK) | 21 (LTS) | Compile target and runtime | Minecraft 1.21.x requires Java 21; Loom itself requires Java 21 to run. Use JDK 21, not 17 or 8 — the example mod sets `JavaVersion.VERSION_21` and compiler `--release 21`. |
| Gradle | 9.2.1 | Build orchestration | Fabric Loom 1.9+ requires Gradle 8.11+; Loom 1.14 requires Gradle 9.2. The official example mod's `gradle-wrapper.properties` pins `9.2.1`. Using the Gradle wrapper (never a system Gradle install) is the only supported approach. |
| Fabric Loom | 1.15.5 | Minecraft dev environment plugin | Provides deobfuscation, remapping, run configs, mixin processing, and datagen. 1.15.5 is the latest stable as of 2026-03-13 on the Fabric Maven. The example mod's branch still references `1.14-SNAPSHOT` but that predates the 1.15 stable series — use the pinned stable instead. |
| Fabric Loader | 0.18.4 | Runtime mod loader | Latest stable as of 2025-12-24. 0.18.x added full support for Minecraft's unobfuscated versions (26.1+), which means it correctly handles 1.21.11 (last obfuscated) as well. Do not use 0.16.x or earlier. |
| Fabric API | 0.141.3+1.21.11 | Core mod hooks (events, registries, networking) | Latest stable for 1.21.11 as of 2026-02-03 (Modrinth). Provides item registration hooks, registry sync, resource loading, and the GameTest API. Pull the whole `fabric-api` artifact in development — only tree-shake to individual modules for distribution optimization if needed. |
| Minecraft | 1.21.11 | The platform being modded | Loom pulls this from Mojang's CDN automatically via the `minecraft` dependency in `build.gradle`. |
### Mappings
| Option | Config Snippet | When to Use |
|--------|---------------|-------------|
| **Mojang Official (recommended)** | `mappings loom.officialMojangMappings()` | This project. Mojang mappings are the default for 1.21.10+ in the official example mod. Yarn ends after 1.21.11; Mojang mappings are the only choice for 26.1+, so migrating now avoids a remapping pass later. |
| Yarn | `mappings "net.fabricmc:yarn:${yarn_mappings}:v2"` | Only if you have an existing Yarn codebase and are not planning to upgrade past 1.21.11. Yarn will not be published for 26.1+. |
| Mojang + Parchment | `mappings loom.layered() { officialMojangMappings(); parchment("org.parchmentmc.data:parchment-1.21.x:YYYY.MM.DD@zip") }` | If you want parameter names and Javadoc on top of Mojang mappings. Adds a build step and Maven repo. Overkill for a single-item mod. |
### Supporting Libraries
| Library | Version | Purpose | When to Use |
|---------|---------|---------|-------------|
| Fabric Loader JUnit | `${loader_version}` (matches Loader) | Unit testing without a running Minecraft instance | Use for testing pure-Java logic: config deserialization, effect amplifier calculations, math helpers. Add as `testImplementation "net.fabricmc:fabric-loader-junit:${loader_version}"`. |
| Gson | Bundled with Minecraft | JSON config file read/write | Minecraft ships Gson 2.10.x. No additional dependency needed for reading/writing `config/emerald_apple.json`. |
| Mixin (SpongePowered) | Bundled via Fabric Loader | Bytecode injection into Minecraft classes | Included automatically by Fabric Loader. Define mixins in `src/main/resources/emerald_apple.mixins.json`. No explicit dependency declaration needed. |
### Development Tools
| Tool | Purpose | Notes |
|------|---------|-------|
| IntelliJ IDEA | IDE | The only first-class IDE for Fabric development. Loom generates run configurations for `runClient`, `runServer`, and `runDatagen` automatically. Import via `build.gradle`, not as a Maven project. |
| `./gradlew genSources` | Decompile Minecraft for navigation | Run once after project setup to generate sources JAR for IDE source attachment. Loom 1.15 removed FernFlower; it uses Vineflower (a fork) by default. |
| `./gradlew runClient` | Launch Minecraft dev client | Starts a dev environment with your mod loaded. Faster than full build. |
| `./gradlew build` | Produce distributable JAR | Runs tests, then produces a remapped mod JAR in `build/libs/`. |
| Modrinth / CurseForge | Distribution | Upload the remapped JAR from `build/libs/`. Do not upload the `-dev` or `-sources` JARs to players. |
## Canonical `gradle.properties`
# Fabric build toolchain
# Mod identity
## Canonical `settings.gradle`
## Canonical `build.gradle` (key sections)
## Alternatives Considered
| Recommended | Alternative | When to Use Alternative |
|-------------|-------------|-------------------------|
| Mojang official mappings | Yarn | Only for mods targeting 1.21.9 or older with no upgrade plans. Yarn ends after 1.21.11. |
| Mojang official mappings | Parchment overlay | If you need parameter names for readability on a large multi-person project. Not worth the extra Maven repo + lockfile complexity for a solo single-item mod. |
| Fabric Loom 1.15.5 | 1.14-SNAPSHOT | Never use SNAPSHOT in production builds. The 1.14 and 1.15 stable series are both correct for 1.21.11; use 1.15 because it is the latest stable and includes mapping improvements for Minecraft's obfuscated-to-named remapping path. |
| Full `fabric-api` artifact | Individual API modules | Individual modules reduce JAR size but require knowing exact module names and versions. Premature optimization — use the full artifact during development. |
| Gradle 9.2.1 (wrapper) | System Gradle install | Never use a system Gradle — wrapper guarantees reproducible builds across machines. |
| IntelliJ IDEA | Eclipse / VS Code | Both work but Loom's run config generation and Minecraft-specific plugins (Minecraft Development plugin) are best supported in IDEA. |
## What NOT to Use
| Avoid | Why | Use Instead |
|-------|-----|-------------|
| Forge / NeoForge | Different mod loader, different API surface, incompatible with Fabric | Fabric Loader + Fabric API (as specified) |
| TemptGoal / Goal-based AI for villager follow | Villagers use the Brain system exclusively; GoalSelector is not consulted for Villager entities — injecting Goals produces no effect or erratic behavior | Brain Task + SensorType + MemoryModuleType via Mixin into `VillagerEntity.initBrain()` |
| Cloth Config / AutoConfig | Adds a runtime dependency for only 3 config values; not justified | Gson (bundled) + manual `JsonObject` read/write |
| Yarn mappings | Not published for MC 26.1+; migrating later requires `./gradlew migrateMappings` which can produce merge conflicts | `loom.officialMojangMappings()` |
| Loom SNAPSHOTs in `gradle.properties` | Non-reproducible; resolves to different code on different days | Pin to a stable release: `1.15.5` |
| `accessWidener` on production fields | Should not be needed for this mod's scope; Brain injection via Mixin covers all necessary access | `VillagerEntityAccessor` Mixin with `@Accessor` for static SENSORS/MEMORY_MODULES lists |
## Stack Patterns by Variant
- Keep a single `ModItems` registry class initialized in `onInitialize()`
- Use `Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item)` for each item
- Do not create separate entry points per item
- Use `splitEnvironmentSourceSets()` (already in the canonical build.gradle above)
- Put client-only code (model overrides, particle rendering) in `src/client/`
- Gate with `@Environment(EnvType.CLIENT)`
- Change plugin ID in `build.gradle` from `'fabric-loom'` to `'net.fabricmc.fabric-loom'`
- Update `settings.gradle` plugin management accordingly
- Mappings become exclusively Mojang (Yarn is gone); no config change needed if already on `officialMojangMappings()`
- Switch Java toolchain to 25 (26.1's target)
- Verify Brain/Task/Sensor class names against unobfuscated source (class names may change)
## Version Compatibility Matrix
| Component | Version | Compatible With | Notes |
|-----------|---------|----------------|-------|
| Fabric Loom | 1.15.5 | Gradle 9.2.1, Java 21 | Requires Gradle 9.2+ (inherited from 1.14 series requirement); mods can still target Java 8 runtime if needed |
| Fabric Loader | 0.18.4 | Minecraft 1.21.11, Loom 1.15.x | 0.18.x added proper support for date-versioned unobfuscated MC; backward-compatible with all 1.21.x |
| Fabric API | 0.141.3+1.21.11 | Loader 0.18.x, MC 1.21.11 | Version suffix `+1.21.11` is binding — do not use a `+1.21.1` build for `1.21.11` |
| Java JDK | 21 | Loom 1.15.x, MC 1.21.11 | Java 21 is the minimum to run Loom itself; matches MC 1.21.x's runtime requirement |
| Gradle | 9.2.1 | Loom 1.14+, 1.15+ | Loom 1.14 was the first to require Gradle 9.2; the example mod pins 9.2.1 |
| Mojang Mappings | (Loom built-in) | Loom any version, MC 1.14+ | No external artifact; Loom downloads from Mojang CDN. Available for 1.21.11 and all future versions. |
## Fabric API Modules Used by This Mod
| Module | Why Needed |
|--------|-----------|
| `fabric-registry-sync-v0` | Syncs custom `MemoryModuleType` and `SensorType` registrations between client and server |
| `fabric-item-api-v1` | Item settings, `FabricItem` interface (if needed for custom `getMaxCount` or use predicates) |
| `fabric-resource-loader-v0` | Loads the `assets/emerald_apple/` texture, model, and lang JSON |
| `fabric-lifecycle-events-v1` | `ServerTickEvents` if polling for follow-range checks outside the Brain task itself |
| `fabric-api-base` | Foundation; pulled transitively by all other modules |
## Sources
- Fabric Maven repository (`https://maven.fabricmc.net/net/fabricmc/fabric-loom/`) — confirmed Loom 1.15.5 as latest stable (2026-03-13). HIGH confidence.
- [Fabric for Minecraft 1.21.11 blog post](https://fabricmc.net/2025/12/05/12111.html) — confirmed Loader 0.18.1 (at post time), Loom 1.14+ requirement, Mojang mappings recommendation, Yarn deprecation announcement. HIGH confidence.
- [fabric-example-mod `1.21` branch `gradle.properties`](https://github.com/FabricMC/fabric-example-mod/blob/1.21/gradle.properties) — confirmed `minecraft_version=1.21.11`, `loader_version=0.18.2`, `loom_version=1.14-SNAPSHOT`, `fabric_version=0.139.4+1.21.11`. MEDIUM confidence (snapshot reference — use stable 1.15.5 instead).
- [fabric-example-mod `1.21` branch `gradle-wrapper.properties`](https://github.com/FabricMC/fabric-example-mod) — confirmed Gradle 9.2.1. HIGH confidence.
- [Fabric Loader releases](https://github.com/FabricMC/fabric-loader/releases) — confirmed 0.18.4 as latest (2025-12-24). HIGH confidence.
- [Fabric API on Modrinth (1.21.11)](https://modrinth.com/mod/fabric-api/version/0.141.3+1.21.11) — confirmed 0.141.3+1.21.11 as latest stable for 1.21.11 (2026-02-03). HIGH confidence.
- [Fabric Loom releases](https://github.com/FabricMC/fabric-loom/releases) — confirmed 1.15 released 2025-01-22. HIGH confidence.
- [Fabric Wiki: Mappings](https://wiki.fabricmc.net/tutorial:mappings) — confirmed Yarn deprecation timeline and `loom.officialMojangMappings()` syntax. HIGH confidence.
- [Fabric Docs: Automatic Testing](https://docs.fabricmc.net/develop/automatic-testing) — confirmed `fabric-loader-junit` dependency and `fabricApi { configureTests {} }` for GameTest. HIGH confidence.
<!-- GSD:stack-end -->

<!-- GSD:conventions-start source:CONVENTIONS.md -->
## Conventions

Conventions not yet established. Will populate as patterns emerge during development.
<!-- GSD:conventions-end -->

<!-- GSD:architecture-start source:ARCHITECTURE.md -->
## Architecture

Architecture not yet mapped. Follow existing patterns found in the codebase.
<!-- GSD:architecture-end -->

<!-- GSD:workflow-start source:GSD defaults -->
## GSD Workflow Enforcement

Before using Edit, Write, or other file-changing tools, start work through a GSD command so planning artifacts and execution context stay in sync.

Use these entry points:
- `/gsd:quick` for small fixes, doc updates, and ad-hoc tasks
- `/gsd:debug` for investigation and bug fixing
- `/gsd:execute-phase` for planned phase work

Do not make direct repo edits outside a GSD workflow unless the user explicitly asks to bypass it.
<!-- GSD:workflow-end -->



<!-- GSD:profile-start -->
## Developer Profile

> Profile not yet configured. Run `/gsd:profile-user` to generate your developer profile.
> This section is managed by `generate-claude-profile` -- do not edit manually.
<!-- GSD:profile-end -->
