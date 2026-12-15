package com.hindustani_gaamer_fardin.weaker_day_zombie.gameplay;

import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombie;
import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombieConfig;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;

/**
 * Applies the sunlight weakness to a zombie.
 *
 * <p>While {@link net.minecraft.world.level.Level#isBrightOutside()} is true (i.e. it is day in a
 * dimension with a normal day/night cycle) the zombie receives two transient attribute modifiers:
 * a negative movement-speed modifier ("slightly slow") and a negative attack-damage modifier
 * ("weak"). The modifiers are removed again once it becomes dark. They use stable identifiers so
 * they can be added/removed without touching vanilla modifiers such as the baby speed penalty.
 */
public final class ZombieDayWeakness {
	private static final ResourceLocation SPEED_MODIFIER_ID = WeakerDayZombie.id("day_weakness_speed");
	private static final ResourceLocation ATTACK_MODIFIER_ID = WeakerDayZombie.id("day_weakness_attack_damage");

	private ZombieDayWeakness() {
	}

	/**
	 * Ticks the day weakness state for a single zombie. Called every tick from {@code ZombieTickMixin}.
	 *
	 * @param zombie the zombie to update
	 */
	public static void tick(Zombie zombie) {
		if (zombie.level().isClientSide()) {
			// Attributes are server authoritative; let the server drive them and sync to clients.
			return;
		}

		WeakerDayZombieConfig config = WeakerDayZombieConfig.get();

		AttributeInstance speed = zombie.getAttribute(Attributes.MOVEMENT_SPEED);
		AttributeInstance attack = zombie.getAttribute(Attributes.ATTACK_DAMAGE);

		boolean weakened = config.enableDayWeakening && zombie.level().isBrightOutside();

		if (weakened) {
			apply(speed, SPEED_MODIFIER_ID, config.dayMovementSpeedMultiplier);
			apply(attack, ATTACK_MODIFIER_ID, config.dayAttackDamageMultiplier);
		} else {
			remove(speed, SPEED_MODIFIER_ID);
			remove(attack, ATTACK_MODIFIER_ID);
		}
	}

	private static void apply(AttributeInstance instance, ResourceLocation id, double amount) {
		if (instance == null || amount == 0.0D) {
			return;
		}

		if (instance.getModifier(id) == null) {
			instance.addTransientModifier(
					new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
		}
	}

	private static void remove(AttributeInstance instance, ResourceLocation id) {
		if (instance != null) {
			instance.removeModifier(id);
		}
	}
}
