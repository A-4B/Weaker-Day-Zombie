package com.hindustani_gaamer_fardin.weaker_day_zombie.registry;

import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombie;
import com.hindustani_gaamer_fardin.weaker_day_zombie.entity.DuskZombie;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Holds and registers the mod's custom entity types.
 *
 * <p>The Fabric entity builder takes care of registering the default attributes and the spawn
 * placement, so this class only has to supply the factory, the attributes and the spawn rules.
 */
public final class ModEntities {
	/** Registry key of the Dusk Zombie entity type. */
	public static final ResourceKey<EntityType<?>> DUSK_ZOMBIE_KEY =
			ResourceKey.create(Registries.ENTITY_TYPE, WeakerDayZombie.id("dusk_zombie"));

	/**
	 * The Dusk Zombie entity type. Assigned during {@link #register()}.
	 */
	public static EntityType<DuskZombie> DUSK_ZOMBIE;

	private ModEntities() {
	}

	/**
	 * Registers the Dusk Zombie entity type. Must be called from the common initializer.
	 */
	public static void register() {
		DUSK_ZOMBIE = Registry.register(
				BuiltInRegistries.ENTITY_TYPE,
				WeakerDayZombie.id("dusk_zombie"),
				FabricEntityType.Builder.createMob(
								DuskZombie::new,
								MobCategory.MONSTER,
								builder -> builder
										.spawnRestriction(
												SpawnPlacementTypes.ON_GROUND,
												Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
												ModEntities::checkDuskZombieSpawnRules)
										.defaultAttributes(DuskZombie::createDuskZombieAttributes)
						)
						.sized(0.6F, 1.95F)
						.clientTrackingRange(8)
						.build(DUSK_ZOMBIE_KEY));
	}

	/**
	 * Spawn rules for the Dusk Zombie. Mirrors the vanilla monster rules, which keeps the variant
	 * inside the usual dark-spawn constraints whenever it is spawned by the world or {@code /summon}.
	 *
	 * @param type   the entity type being spawned
	 * @param level  the world accessor
	 * @param reason why the entity is spawning
	 * @param pos    the candidate position
	 * @param random the world random
	 * @return true when the vanilla monster spawn rules are satisfied
	 */
	public static boolean checkDuskZombieSpawnRules(
			EntityType<DuskZombie> type,
			ServerLevelAccessor level,
			EntitySpawnReason reason,
			BlockPos pos,
			RandomSource random) {
		return Monster.checkMonsterSpawnRules(type, level, reason, pos, random);
	}
}
