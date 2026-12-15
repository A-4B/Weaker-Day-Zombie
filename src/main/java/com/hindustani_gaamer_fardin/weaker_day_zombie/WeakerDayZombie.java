package com.hindustani_gaamer_fardin.weaker_day_zombie;

import com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.NightVariantSpawner;
import com.hindustani_gaamer_fardin.weaker_day_zombie.registry.ModEntities;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common (server + client) entrypoint of the Weaker Day Zombie mod.
 *
 * <p>Responsibilities:
 * <ul>
 *     <li>Load the JSON configuration file.</li>
 *     <li>Register the custom {@code dusk_zombie} entity type and its attributes.</li>
 *     <li>Hook the night-time variant spawn logic.</li>
 * </ul>
 */
public class WeakerDayZombie implements ModInitializer {
	/**
	 * The mod id. Must match {@code fabric.mod.json} and the assets namespace.
	 */
	public static final String MOD_ID = "weaker-day-zombie";

	/**
	 * Shared logger, named after the mod id so log lines are easy to filter.
	 */
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Load (or create) the config before anything reads it.
		WeakerDayZombieConfig.load();

		// Register the Dusk Zombie entity type + its default attributes / spawn placement.
		ModEntities.register();

		// React to zombies that spawn naturally at night and turn a small share of them into variants.
		NightVariantSpawner.register();

		LOGGER.info("[Weaker Day Zombie] Loaded - zombies no longer burn in daylight, they grow weak and"
				+ " sluggish while the sun is up, and Dusk Zombies stalk the night ({}% of night spawns).",
				Math.round(WeakerDayZombieConfig.get().variantSpawnChance * 1000.0D) / 10.0D);
	}

	/**
	 * Builds a namespaced {@link ResourceLocation} inside this mod's namespace.
	 *
	 * @param path the resource path, e.g. {@code "dusk_zombie"}
	 * @return a {@link ResourceLocation} in the {@value #MOD_ID} namespace
	 */
	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
