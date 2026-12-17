# Souls Mod (`soulsmod`) 0.1.0

Fabric mod for Minecraft 1.16.5 (Java 8, Loader 0.14.21, Fabric API 0.42.0+1.16, Yarn 1.16.5+build.10).

* **Souls counter**: +1 soul whenever a player kills a `MobEntity`. Stored in `SoulsState` (Overworld, key `souls_state`), and shown on the action bar.
  Note: Fabric API 0.42.0 has no `ServerLivingEntityEvents.AFTER_DEATH`, so `ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY` is used instead.
* **Jigsaw dungeon**: `DungeonFeature` / `DungeonFeatureConfig` / `DungeonPiece`, pools in
  `data/soulsmod/worldgen/template_pool/dungeon/{start_pool,rooms}.json`, wired into every biome by `GenerationSettingsMixin` (mutable `ArrayList` copy).
  Generates underground (Y=24, see `DungeonFeature.START_Y`), only outside Nether/End. It does nothing, with one log warning, until `entrance.nbt` exists.

## Install

Put `soulsmod-0.1.0.jar` and `fabric-api-0.42.0+1.16.jar` in `.minecraft/mods/` (Fabric Loader 0.14.21, MC 1.16.5).

## Build

* GitHub: push this folder to a repo, open **Actions > build**, download the artifact `soulsmod-0.1.0-jdk8` (or `-jdk17` if the JDK 8 job fails).
* Local: install JDK 8 and Gradle 7.6, then run `gradle build`. The jar is `build/libs/soulsmod-0.1.0.jar`.

## Creating the `.nbt` structures

Needed files (in `src/main/resources/data/soulsmod/structures/dungeon/`):
`entrance.nbt` (required), `room_small.nbt`, `room_large.nbt` (named in `rooms.json`).

1. In a creative world run `/give @s minecraft:structure_block` and `/give @s minecraft:jigsaw`.
2. Build the room. Place a Structure Block in **Corner** mode at one corner and a second in **Corner** mode at the opposite corner, with the same name, e.g. `soulsmod:dungeon/entrance`.
3. Add **Jigsaw Blocks** where rooms should connect. Set them as follows:
   * Target pool: `soulsmod:dungeon/rooms`
   * Name: `soulsmod:door`, Target name: `soulsmod:door`
   * Joint type: Rollable (or Aligned). Rooms in `rooms.json` need a matching jigsaw block.
   * Final state: the block this jigsaw becomes, e.g. `minecraft:stone_bricks` or `minecraft:air`.
4. Switch a Structure Block to **Save**, enter the name (`soulsmod:dungeon/entrance`), tick *Include entities* if needed, and click SAVE.
5. Copy `<world>/generated/soulsmod/structures/dungeon/entrance.nbt` into `src/main/resources/data/soulsmod/structures/dungeon/` and rebuild.
   (For quick tests you can drop the file into a world's `generated/` folder.)
6. Repeat for `room_small` and `room_large`. Rooms with no jigsaw blocks act as dead ends. Pool names and element locations can be changed in the JSON.

Spacing, salt and recursion depth: `ModStructures.java` (`defaultConfig(20, 8, salt)` and size `6`). Use `/locate soulsmod:dungeon` to find one.
