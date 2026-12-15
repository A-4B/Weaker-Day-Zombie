package com.hindustani_gaamer_fardin.weaker_day_zombie;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Simple JSON backed configuration for Weaker Day Zombie.
 *
 * <p>The file is stored at {@code config/weaker-day-zombie.json} inside the game directory.
 * It is created with sensible defaults on first launch and can be edited freely; all values
 * are cached in memory after {@link #load()} so gameplay code never touches the disk.
 */
public final class WeakerDayZombieConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
	private static final Path CONFIG_PATH =
			FabricLoader.getInstance().getConfigDir().resolve("weaker-day-zombie.json");

	private static WeakerDayZombieConfig instance;

	/** When true, zombies never catch fire from the sun. */
	public boolean preventSunBurn = true;

	/** When true, zombies are slowed down / weakened while the sun is up. */
	public boolean enableDayWeakening = true;

	/**
	 * Movement speed change applied while it is day, as a multiplier of the final speed.
	 * Negative values slow the zombie down, e.g. {@code -0.15} = 15% slower.
	 */
	public double dayMovementSpeedMultiplier = -0.15D;

	/**
	 * Attack damage change applied while it is day, as a multiplier of the final damage.
	 * Negative values weaken the zombie, e.g. {@code -0.25} = 25% weaker.
	 */
	public double dayAttackDamageMultiplier = -0.25D;

	/** When true, a small share of naturally spawned night zombies become Dusk Zombies. */
	public boolean enableNightVariants = true;

	/**
	 * The chance (0.0 - 1.0) that a zombie spawned at night is replaced by a Dusk Zombie variant.
	 * The default {@code 0.015} equals roughly 1.5% of night-time zombie spawns.
	 */
	public double variantSpawnChance = 0.015D;

	private WeakerDayZombieConfig() {
	}

	/**
	 * @return the singleton config instance, loading it lazily if it has not been read yet
	 */
	public static WeakerDayZombieConfig get() {
		if (instance == null) {
			load();
		}

		return instance;
	}

	/**
	 * Reads the config from disk, falling back to (and writing out) defaults when the file is
	 * missing or corrupt. Safe to call more than once.
	 */
	public static void load() {
		WeakerDayZombieConfig loaded = null;

		if (Files.exists(CONFIG_PATH)) {
			try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
				loaded = GSON.fromJson(reader, WeakerDayZombieConfig.class);
			} catch (IOException | RuntimeException exception) {
				WeakerDayZombie.LOGGER.error("Could not read {}, falling back to defaults", CONFIG_PATH, exception);
			}
		}

		if (loaded == null) {
			loaded = new WeakerDayZombieConfig();
		}

		instance = loaded;
		save();
	}

	/**
	 * Writes the current config values back to disk.
	 */
	public static void save() {
		if (instance == null) {
			return;
		}

		try {
			Files.createDirectories(CONFIG_PATH.getParent());

			try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
				GSON.toJson(instance, writer);
			}
		} catch (IOException exception) {
			WeakerDayZombie.LOGGER.error("Could not save {}", CONFIG_PATH, exception);
		}
	}
}
