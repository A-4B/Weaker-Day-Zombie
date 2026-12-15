package com.hindustani_gaamer_fardin.weaker_day_zombie.mixin;

import com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.EntityLoadState;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.ServerLevelAccessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Records the {@link EntitySpawnReason} on every zombie that is spawned.
 *
 * <p>{@link Zombie} overrides {@code Mob#finalizeSpawn}, so the injection is placed on the zombie
 * override. The captured reason lets {@link com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.NightVariantSpawner}
 * only convert genuine world spawns and ignore spawners, spawn eggs, commands and the like - the
 * behaviour Fabric's newer {@code EntityLoadData#spawnReason()} provides on later versions.
 */
@Mixin(Zombie.class)
public abstract class ZombieFinalizeSpawnMixin {
	@Inject(
			method = "finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;",
			at = @At("HEAD"))
	private void weakerDayZombie$captureSpawnReason(
			ServerLevelAccessor level,
			DifficultyInstance difficulty,
			EntitySpawnReason reason,
			SpawnGroupData spawnGroupData,
			CallbackInfoReturnable<SpawnGroupData> callbackInfo) {
		((EntityLoadState) (Object) this).weakerDayZombie$setSpawnReason(reason);
	}
}
