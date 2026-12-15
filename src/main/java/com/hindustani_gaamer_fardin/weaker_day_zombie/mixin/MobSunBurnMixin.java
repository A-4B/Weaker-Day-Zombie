package com.hindustani_gaamer_fardin.weaker_day_zombie.mixin;

import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombieConfig;

import net.minecraft.world.entity.monster.Zombie;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Stops zombies (and every zombie sub-type such as Husks, Drowned, Zombie Villagers and Zombified
 * Piglins) from catching fire in daylight.
 *
 * <p>Vanilla only ignites a zombie from {@code Zombie#aiStep()} when
 * {@code isSunSensitive() && isSunBurnTick()} is {@code true}. {@code isSunSensitive()} is the
 * per-zombie daylight switch that a vanilla Husk already overrides to return {@code false}, so
 * forcing it to {@code false} here disables sun damage for every {@link Zombie} sub-type while
 * leaving every other undead mob (skeletons, phantoms, ...) untouched.
 */
@Mixin(Zombie.class)
public class MobSunBurnMixin {
	@Inject(method = "isSunSensitive()Z", at = @At("HEAD"), cancellable = true)
	private void weakerDayZombie$preventZombieSunBurn(CallbackInfoReturnable<Boolean> callbackInfo) {
		if (WeakerDayZombieConfig.get().preventSunBurn) {
			callbackInfo.setReturnValue(false);
		}
	}
}
