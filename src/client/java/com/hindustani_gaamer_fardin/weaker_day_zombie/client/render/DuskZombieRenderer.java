package com.hindustani_gaamer_fardin.weaker_day_zombie.client.render;

import com.hindustani_gaamer_fardin.weaker_day_zombie.WeakerDayZombie;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.ResourceLocation;

/**
 * Renderer for the Dusk Zombie variant.
 *
 * <p>It reuses the vanilla {@link ZombieRenderer} (models, armor layers, baby scaling, ...) and only
 * swaps the texture for the mod's own dark, sun-faded zombie skin.
 */
public class DuskZombieRenderer extends ZombieRenderer {
	private static final ResourceLocation TEXTURE = WeakerDayZombie.id("textures/entity/zombie/dusk_zombie.png");

	public DuskZombieRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public ResourceLocation getTextureLocation(ZombieRenderState state) {
		return TEXTURE;
	}
}
