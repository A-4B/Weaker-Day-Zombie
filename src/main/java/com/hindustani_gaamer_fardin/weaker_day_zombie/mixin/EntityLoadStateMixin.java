package com.hindustani_gaamer_fardin.weaker_day_zombie.mixin;

import com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.EntityLoadState;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.ValueInput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Implements {@link EntityLoadState} on every entity and flags entities that are deserialized from
 * disk, so {@link com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.NightVariantSpawner} can
 * tell a freshly spawned zombie apart from one that was merely read back when a chunk loaded.
 *
 * <p>This replaces Fabric's newer {@code EntityLoadData} view, which is not available on the
 * Fabric API build for Minecraft 1.21.7.
 */
@Mixin(Entity.class)
public abstract class EntityLoadStateMixin implements EntityLoadState {
	@Unique
	private EntitySpawnReason weakerDayZombie$spawnReason;

	@Unique
	private boolean weakerDayZombie$loadedFromDisk;

	@Override
	public EntitySpawnReason weakerDayZombie$spawnReason() {
		return this.weakerDayZombie$spawnReason;
	}

	@Override
	public void weakerDayZombie$setSpawnReason(EntitySpawnReason reason) {
		this.weakerDayZombie$spawnReason = reason;
	}

	@Override
	public boolean weakerDayZombie$loadedFromDisk() {
		return this.weakerDayZombie$loadedFromDisk;
	}

	@Inject(method = "load(Lnet/minecraft/world/level/storage/ValueInput;)V", at = @At("TAIL"))
	private void weakerDayZombie$markLoadedFromDisk(ValueInput input, CallbackInfo callbackInfo) {
		this.weakerDayZombie$loadedFromDisk = true;
	}
}
