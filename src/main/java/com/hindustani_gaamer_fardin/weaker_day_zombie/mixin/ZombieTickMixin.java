package com.hindustani_gaamer_fardin.weaker_day_zombie.mixin;

import com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay.ZombieDayWeakness;

import net.minecraft.world.entity.monster.Zombie;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Drives the day-time weakness applied to every zombie.
 *
 * <p>After the vanilla {@code Zombie#tick()} completes, {@link ZombieDayWeakness} adds or removes
 * the transient speed / attack-damage modifiers depending on whether the sun is currently out. This
 * mixin also covers the Dusk Zombie variant because it extends {@link Zombie} and does not override
 * {@code tick()}.
 */
@Mixin(Zombie.class)
public class ZombieTickMixin {
	@Inject(method = "tick()V", at = @At("TAIL"))
	private void weakerDayZombie$applyDayWeakness(CallbackInfo callbackInfo) {
		ZombieDayWeakness.tick((Zombie) (Object) this);
	}
}
