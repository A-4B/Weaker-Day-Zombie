# Weaker Day Zombie — Documentation

**Mod ID:** `weaker-day-zombie`
**Name:** Weaker Day Zombie
**Author:** hindustani_gamer_fardin
**Package:** `com.hindustani_gaamer_fardin.weaker_day_zombie`
**Mod type:** client **and** server (`"environment": "*"`)
**Minecraft:** `1.21.7` · **Fabric Loader:** `0.20.1` · **Fabric API:** `0.129.0+1.21.7` · **Java:** 21
(**Mappings:** Mojang official, via `loom.officialMojangMappings()`)

---

## 1. What the mod does

Vanilla zombies are a daytime pest: they catch fire and die the moment the sun comes up. This mod
changes that, and adds a rarer night-time threat.

1. **Zombies never burn in daylight.**
   The sun no longer ignites any zombie (vanilla Zombie, Husk, Drowned, Zombie Villager and the
   custom Dusk Zombie). They simply keep walking around.

2. **Daylight makes them weak and sluggish.**
   While the sun is up (`Level#isBrightOutside()` is `true`) each zombie receives two negative
   attribute modifiers:
   - **Movement speed −15 %** → "slightly slow".
   - **Attack damage −25 %** → "weak".

   The modifiers are removed again as soon as it gets dark, so at night zombies are as dangerous as
   ever. This is applied to every zombie sub-type.

3. **Rare night-time variants.**
   About **1.5 %** of the zombies that spawn *naturally at night* are replaced by a **Dusk Zombie** —
   a tougher, faster, armored variant (30 HP, 4 attack damage, 0.25 speed, 42 follow range, 3 armor)
   with its own dark, sun-faded texture. The chance is configurable.

Everything above is controlled by a small JSON config file, so all of it can be turned off or tuned.

---

## 2. Java source files

| # | File | Purpose |
|---|------|---------|
| 1 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/WeakerDayZombie.java` | Common entrypoint (`ModInitializer`). Loads the config, registers the entity type and the night-spawn hook, and exposes `MOD_ID`, `LOGGER` and the `id(String)` helper. |
| 2 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/WeakerDayZombieConfig.java` | JSON configuration (`config/weaker-day-zombie.json`) with defaults, lazy `get()`, `load()` and `save()`. |
| 3 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/entity/DuskZombie.java` | The `DuskZombie` mob — a `Zombie` subclass with boosted default attributes. |
| 4 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/registry/ModEntities.java` | Registers the `weaker-day-zombie:dusk_zombie` entity type (sized, client-tracking, default attributes, spawn restriction + spawn rules). |
| 5 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/gameplay/ZombieDayWeakness.java` | Applies / removes the day-time speed & attack-damage modifiers on a zombie. |
| 6 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/gameplay/NightVariantSpawner.java` | Listens for night-time natural zombie spawns and swaps a small percentage for a Dusk Zombie. |
| 7 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/gameplay/EntityLoadState.java` | Duck-interface mixed into `Entity` exposing an entity's spawn reason and "restored from disk" flag (a stand-in for Fabric's newer `EntityLoadData`, which is not in the 1.21.7 Fabric API). |
| 8 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/EntityLoadStateMixin.java` | Mixin: implements `EntityLoadState` on `Entity` and flags entities deserialized from disk (`Entity#load`). |
| 9 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/MobSunBurnMixin.java` | Mixin: forces `Zombie#isSunSensitive()` to `false` for every zombie sub-type so they never ignite in the sun. |
| 10 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/ZombieTickMixin.java` | Mixin: calls `ZombieDayWeakness#tick` at the end of `Zombie#tick()`. |
| 11 | `src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/ZombieFinalizeSpawnMixin.java` | Mixin: records the `EntitySpawnReason` on every zombie in `Zombie#finalizeSpawn`. |
| 12 | `src/client/java/com/hindustani_gaamer_fardin/weaker_day_zombie/client/WeakerDayZombieClient.java` | Client entrypoint (`ClientModInitializer`). Registers the Dusk Zombie renderer via the Fabric `EntityRendererRegistry`. |
| 13 | `src/client/java/com/hindustani_gaamer_fardin/weaker_day_zombie/client/render/DuskZombieRenderer.java` | `ZombieRenderer` subclass that swaps in the Dusk Zombie texture. |

---

## 3. Assets & resources

| File | Content |
|------|---------|
| `src/main/resources/fabric.mod.json` | Mod metadata, entrypoints and mixin config list. |
| `src/main/resources/weaker-day-zombie.mixins.json` | Mixin config listing `EntityLoadStateMixin`, `MobSunBurnMixin`, `ZombieFinalizeSpawnMixin` and `ZombieTickMixin`. |
| `src/main/resources/assets/weaker-day-zombie/icon.png` | Mod icon (referenced by `fabric.mod.json`). |
| `src/main/resources/assets/weaker-day-zombie/lang/en_us.json` | Translation for the entity name. |
| `src/main/resources/assets/weaker-day-zombie/textures/entity/zombie/dusk_zombie.png` | Dusk Zombie texture (a darkened / dusk-tinted copy of the vanilla zombie skin, 64×64). |

`lang/en_us.json`:

```json
{
	"entity.weaker-day-zombie.dusk_zombie": "Dusk Zombie"
}
```

---

## 4. Where everything is registered

- **Entrypoints** — declared in `fabric.mod.json`:
  - `main` → `WeakerDayZombie#onInitialize()` (runs on both client and server).
  - `client` → `WeakerDayZombieClient#onInitializeClient()` (client only).
- **Config** — loaded first thing in `WeakerDayZombie#onInitialize()`.
- **Entity type** — `ModEntities#register()` inside `WeakerDayZombie#onInitialize()`, via
  `Registry.register(BuiltInRegistries.ENTITY_TYPE, …)`.
- **Default attributes** — supplied to the Fabric entity builder with
  `.defaultAttributes(DuskZombie::createDuskZombieAttributes)`.
- **Spawn restriction / spawn rules** — supplied with `.spawnRestriction(SpawnPlacementTypes.ON_GROUND,
  Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntities::checkDuskZombieSpawnRules)`.
- **Night variant hook** — `NightVariantSpawner#register()` registers the Fabric
  `ServerEntityEvents.ENTITY_LOAD` callback.
- **Mixins** — listed in `weaker-day-zombie.mixins.json` and enabled in `fabric.mod.json`.
- **Renderer** — `WeakerDayZombieClient#onInitializeClient()` calls
  `EntityRendererRegistry.register(ModEntities.DUSK_ZOMBIE, DuskZombieRenderer::new)` (Fabric's
  registry, because vanilla `EntityRenderers#register` is still package-private on 1.21.7).

---

## 5. How it works

### 5.1 No burning in the sun

In this Minecraft version the sunlight ignition of a zombie is decided inside `Zombie#aiStep()`, which
computes `boolean bl = isSunSensitive() && isSunBurnTick();` and only ignites (or applies head-slot
damage) when that is `true`. `isSunSensitive()` is the per-zombie daylight switch — a vanilla `Husk`
already overrides it to return `false` to stay immune, so the same hook is the cleanest place to
disable sun damage without touching any other mob.

[`MobSunBurnMixin.java`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/MobSunBurnMixin.java)
targets `Zombie` and injects at the `HEAD` of `isSunSensitive()Z`, returning `false` whenever the
feature is enabled.
Because `DuskZombie`, `Husk`, `Drowned`, `ZombieVillager` and `ZombifiedPiglin` all extend `Zombie`,
they are all covered, while other undead mobs (Skeletons, Phantoms, …) keep their normal behaviour.

### 5.2 Daylight weakness

[`ZombieTickMixin.java`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/mixin/ZombieTickMixin.java)
injects at the `TAIL` of `Zombie#tick()V` and calls
[`ZombieDayWeakness#tick(Zombie)`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/gameplay/ZombieDayWeakness.java).

That method:

- runs only on the server (`!level().isClientSide()`),
- checks `level().isBrightOutside()` (this version has no `isDay()`/`getDayTime()` on `Level`),
- adds **transient** modifiers (`weaker-day-zombie:day_weakness_speed` and
  `…:day_weakness_attack_damage`, operation `ADD_MULTIPLIED_TOTAL`) while bright,
- and removes those exact modifiers when it is dark.

Using stable modifier IDs means vanilla modifiers (e.g. the baby speed penalty) are never touched.

### 5.3 Night variant spawns

[`NightVariantSpawner.java`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/gameplay/NightVariantSpawner.java)
subscribes to `ServerEntityEvents.ENTITY_LOAD`. For each loaded entity it:

1. ignores entities read back from disk (`EntityLoadState#weakerDayZombie$loadedFromDisk()`),
2. accepts only plain vanilla zombies (`instanceof Zombie` **and** `getType() == EntityType.ZOMBIE`,
   so Drowned / Husk / Zombie Villager / Dusk Zombie are excluded and there is no recursion),
3. accepts only genuine world spawns (`EntitySpawnReason.NATURAL` / `CHUNK_GENERATION`, captured by
   `ZombieFinalizeSpawnMixin`),
4. requires that it is currently night (`!level.isBrightOutside()`),
5. rolls `level.getRandom().nextDouble() < variantSpawnChance` (default `0.015` ≈ 1.5 %).

> Fabric's newer `EntityLoadData` view (which exposes the spawn reason and the from-disk flag on the
> event) is **not** part of the Fabric API build for 1.21.7, so the mod supplies the same
> information itself through the `EntityLoadState` duck-interface and the two mixins above.

On success it creates a `DuskZombie`, copies position, rotation and baby state, and **defers** the
swap to the next server tick (`level.getServer().execute(...)`) so the entity manager is not mutated
while it is already adding the original zombie. The original zombie is then discarded.

### 5.4 The Dusk Zombie

[`DuskZombie`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/main/java/com/hindustani_gaamer_fardin/weaker_day_zombie/entity/DuskZombie.java)
extends `Zombie`, so it inherits every vanilla behaviour (targeting, reinforcement, baby conversion,
villager infection, …) and only overrides the default attributes on top of `Zombie.createAttributes()`:

| Attribute | Dusk Zombie |
|-----------|-------------|
| `MAX_HEALTH` | 30 |
| `ATTACK_DAMAGE` | 4 |
| `MOVEMENT_SPEED` | 0.25 |
| `FOLLOW_RANGE` | 42 |
| `ARMOR` | 3 |

Because it is a `Zombie`, it is also affected by the (de)buffing from §5.2 and by the burn
suppression from §5.1.

### 5.5 Rendering

[`DuskZombieRenderer`](file:///c:/Users/Sk%20Fardin%20Ahmed/Desktop/Modrinth/mods/weaker%20day%20zombie/weaker-day-zombie-template-26.3/src/client/java/com/hindustani_gaamer_fardin/weaker_day_zombie/client/render/DuskZombieRenderer.java)
extends `ZombieRenderer` and overrides `getTextureLocation(ZombieRenderState)` to return
`weaker-day-zombie:textures/entity/zombie/dusk_zombie.png`. No new model is needed — the Dusk Zombie
reuses the humanoid/zombie model and layers.

---

## 6. Configuration (`config/weaker-day-zombie.json`)

Created automatically on first launch with these defaults:

```json
{
  "preventSunBurn": true,
  "enableDayWeakening": true,
  "dayMovementSpeedMultiplier": -0.15,
  "dayAttackDamageMultiplier": -0.25,
  "enableNightVariants": true,
  "variantSpawnChance": 0.015
}
```

| Key | Meaning |
|-----|---------|
| `preventSunBurn` | If `true`, zombies never ignite in daylight. |
| `enableDayWeakening` | If `true`, zombies get the daylight modifiers. |
| `dayMovementSpeedMultiplier` | Speed change while it is day (multiplier of final speed; negative = slower). |
| `dayAttackDamageMultiplier` | Attack-damage change while it is day (negative = weaker). |
| `enableNightVariants` | If `true`, rare Dusk Zombie variants spawn at night. |
| `variantSpawnChance` | Chance (0.0–1.0) that a natural night zombie becomes a Dusk Zombie. `0.015` = 1.5 %. |

---

## 7. Build notes

- Built with Fabric Loom (`net.fabricmc.fabric-loom-remap`), `splitEnvironmentSourceSets()` → common
  code in `src/main`, client-only code in `src/client`.
- Mappings are the official Mojang mappings (`loom.officialMojangMappings()`); `fabric-loader` and
  `fabric-api` use the `modImplementation` configuration.
- Mixin compatibility level is `JAVA_21` (matching the project's Java 21 target).
- `fabric.mod.json` declares `minecraft ~1.21.7`, `java >=21` and depends on `fabric-api`.
- The Dusk Zombie can also be spawned manually with
  `/summon weaker-day-zombie:dusk_zombie` (its spawn placement mirrors the vanilla monster rules).

> **Honesty note:** every Java file was compiled successfully (`./gradlew build`) against the mapped
> Minecraft `1.21.7` and Fabric API `0.129.0+1.21.7` jars as a static verification step, producing
> `build/libs/weaker-day-zombie-1.0.0.jar`. The mod has **not** been launched in a live game client
> from this environment, so the behaviour is verified at the code/API level, not by in-game
> playtesting.
