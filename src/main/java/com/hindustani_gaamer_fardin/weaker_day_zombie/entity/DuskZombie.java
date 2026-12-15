package com.hindustani_gaamer_fardin.weaker_day_zombie.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

/**
 * The rare "Dusk Zombie" variant.
 *
 * <p>Apart from inheriting every vanilla zombie behaviour (targeting, reinforcements, baby
 * conversion, ...) it is a tougher, slightly faster mob with more health, damage and a little
 * armor, so that meeting one at night is a real threat. It uses the same custom texture on the
 * client through {@code DuskZombieRenderer}.
 */
public class DuskZombie extends Zombie {
	public DuskZombie(EntityType<? extends Zombie> entityType, Level level) {
		super(entityType, level);
	}

	/**
	 * Default attribute set for the Dusk Zombie. Built on top of the vanilla zombie attributes so
	 * the reinforcement/leader mechanics keep working, then boosted.
	 *
	 * @return the attribute builder registered by {@code ModEntities}
	 */
	public static AttributeSupplier.Builder createDuskZombieAttributes() {
		return Zombie.createAttributes()
				.add(Attributes.MAX_HEALTH, 30.0D)
				.add(Attributes.ATTACK_DAMAGE, 4.0D)
				.add(Attributes.MOVEMENT_SPEED, 0.25D)
				.add(Attributes.FOLLOW_RANGE, 42.0D)
				.add(Attributes.ARMOR, 3.0D);
	}
}
