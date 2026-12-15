package com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay;

import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombie;
import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombieConfig;
import com.hindustani_gaamer_fardin.weaker_day_zombie.entity.DuskZombie;
import com.hindustani_gaamer_fardin.weaker_day_zombie.registry.ModEntities;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;

/**
 * Turns a small percentage of the zombies that spawn at night into Dusk Zombie variants.
 *
 * <p>It listens to {@link ServerEntityEvents#ENTITY_LOAD}; when a freshly (naturally) spawned plain
 * zombie appears while it is dark outside, it rolls against the configured chance. On a success the
 * zombie is swapped for a {@link DuskZombie} at the exact same position and rotation. The swap is
 * deferred to the next server tick so the entity manager is not mutated while it is already adding
 * the original zombie.
 */
public final class NightVariantSpawner {
	private NightVariantSpawner() {
	}

	/**
	 * Registers the entity-load listener. Must be called from the common initializer.
	 */
	public static void register() {
		ServerEntityEvents.ENTITY_LOAD.register(NightVariantSpawner::onEntityLoad);
	}

	private static void onEntityLoad(Entity entity, ServerLevel level) {
		WeakerDayZombieConfig config = WeakerDayZombieConfig.get();

		if (!config.enableNightVariants) {
			return;
		}

		// Only plain vanilla zombies are eligible - never touch Drowned, Husks, Zombie Villagers or
		// our own Dusk Zombies (which would otherwise recurse).
		if (!(entity instanceof Zombie zombie) || zombie.getType() != EntityType.ZOMBIE) {
			return;
		}

		EntityLoadState loadState = (EntityLoadState) entity;

		// Ignore entities that were merely read back from disk when a chunk loaded.
		if (loadState.weakerDayZombie$loadedFromDisk()) {
			return;
		}

		// Only genuine world spawns - not spawners, spawn eggs, commands, breeding, etc.
		EntitySpawnReason reason = loadState.weakerDayZombie$spawnReason();

		if (reason != EntitySpawnReason.NATURAL && reason != EntitySpawnReason.CHUNK_GENERATION) {
			return;
		}

		// "Spawned during night": skip anything born while the sun is up.
		if (level.isBrightOutside()) {
			return;
		}

		if (level.getRandom().nextDouble() >= config.variantSpawnChance) {
			return;
		}

		DuskZombie variant = ModEntities.DUSK_ZOMBIE.create(level, EntitySpawnReason.EVENT);

		if (variant == null) {
			return;
		}

		variant.snapTo(zombie.getX(), zombie.getY(), zombie.getZ(), zombie.getYRot(), zombie.getXRot());
		variant.setBaby(zombie.isBaby());

		level.getServer().execute(() -> {
			if (zombie.isRemoved()) {
				return;
			}

			level.addFreshEntity(variant);
			zombie.discard();

			WeakerDayZombie.LOGGER.debug("Spawned a Dusk Zombie variant at {}", variant.blockPosition());
		});
	}
}
