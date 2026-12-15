package com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay;

import net.minecraft.world.entity.EntitySpawnReason;

/**
 * Duck-interface mixed into every {@link net.minecraft.world.entity.Entity}.
 *
 * <p>Fabric API 1.21.7 does not yet ship the {@code EntityLoadData} view that
 * {@link net.minecraft.server.level.ServerLevel} entity-load events expose on newer Minecraft
 * versions, so the spawn reason and the "restored from disk" flag are tracked here instead. They
 * are filled in by {@code EntityLoadStateMixin} (on {@code Entity#load}) and
 * {@code ZombieFinalizeSpawnMixin} (on {@code Zombie#finalizeSpawn}) and read by
 * {@link NightVariantSpawner}.
 */
public interface EntityLoadState {
	/**
	 * @return the reason this entity was spawned, or {@code null} when it was not spawned through
	 * {@code Mob#finalizeSpawn} (for example a plain chunk load).
	 */
	EntitySpawnReason weakerDayZombie$spawnReason();

	/**
	 * Records the reason an entity was spawned.
	 *
	 * @param reason the spawn reason reported by {@code Mob#finalizeSpawn}
	 */
	void weakerDayZombie$setSpawnReason(EntitySpawnReason reason);

	/**
	 * @return {@code true} when the entity was deserialized from disk rather than freshly spawned
	 */
	boolean weakerDayZombie$loadedFromDisk();
}
