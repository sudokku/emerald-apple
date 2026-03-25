# Emerald Apple

A Fabric mod for Minecraft Java Edition **1.21.11** that adds a single craftable item — the **Emerald Apple**. Use it to relocate villagers or earn stacking trade discounts.

<!-- BANNER: replace with a banner image (recommended: 800×200px, show item + villager following)
![Emerald Apple banner](https://raw.githubusercontent.com/sudokku/emerald-apple/main/docs/images/banner.png)
-->

---

## What It Does

### Villager Relocation

<!-- GIF: villager following the player through a village, then stopping when apple is put away -->

Hold an Emerald Apple in your hand and nearby villagers will follow you. Walk them wherever you need — to a new base, a trading hall, or away from a creeper — then put the apple away and they resume their routine.

- All adult villagers follow, including employed ones
- Villagers stop at ~2 blocks so they don't crowd you
- Follow stops automatically when you put the apple away or walk more than 16 blocks ahead
- Baby villagers are unaffected
- Panicking villagers (zombie nearby, raid active) stop following and flee — apple or not

### Stacking Hero of the Village

<!-- GIF or screenshot: eating multiple apples and watching the effect level climb in the HUD -->

Eating an Emerald Apple grants **Hero of the Village** for 2 minutes. Eat another while the effect is active to upgrade it by one level (up to Level V). Each apple also resets the timer, so you can maintain the effect indefinitely.

| Apples Eaten | Effect Level | Trade Discount |
|:---:|:---:|:---:|
| 1 | Hero of the Village I | ~30% off |
| 2 | Hero of the Village II | ~40% off |
| 3 | Hero of the Village III | ~50% off |
| 4 | Hero of the Village IV | ~60% off |
| 5+ | Hero of the Village V | ~68% off |

---

## Crafting

<!-- Screenshot: crafting table with 8 emeralds surrounding 1 apple -->

Shaped recipe — same pattern as a Golden Apple, but with emeralds:

```
[E] [E] [E]
[E] [A] [E]
[E] [E] [E]
```

- **E** = Emerald
- **A** = Apple

Yields **1 Emerald Apple**. Stackable up to 64.

---

## Configuration

A config file is created at `config/emerald_apple.json` on first launch:

```json
{
  "hero_effect_duration_seconds": 120,
  "villager_follow_range": 16,
  "max_hero_level": 5
}
```

| Key | Default | Description |
|-----|---------|-------------|
| `hero_effect_duration_seconds` | `120` | How long the Hero of the Village effect lasts (seconds) |
| `villager_follow_range` | `16` | How close you need to be for villagers to detect the apple |
| `max_hero_level` | `5` | Maximum Hero of the Village level the apple can stack to |

Changes take effect on the next game load.

---

## Requirements

- **Minecraft**: 1.21.11
- **Mod Loader**: [Fabric Loader](https://fabricmc.net/) 0.18.4+
- **Fabric API**: Required ([download](https://modrinth.com/mod/fabric-api))
- **Java**: 21

---

## Compatibility

- **Server-side**: The follow behavior and effect stacking run server-side. Clients without the mod installed can still play on a server running Emerald Apple, but they won't see the item's custom name/texture without the mod.
- **Singleplayer**: Fully supported.
- **Other mods**: No known conflicts. Uses Minecraft's Brain system (not Goal AI) for villager behavior, so it does not interfere with AI mods that use the Goal system.

---

## Source

[GitHub](https://github.com/sudokku/emerald-apple) · Built with [Fabric](https://fabricmc.net/)
