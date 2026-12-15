package com.hindustani_gaamer_fardin.weaker_day_zombie.client;

import com.hindustani_gaamer_fardin.weaker_day_zombie.client.render.DuskZombieRenderer;
import com.hindustani_gaamer_fardin.weaker_day_zombie.registry.ModEntities;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

/**
 * Client entrypoint of the Weaker Day Zombie mod.
 *
 * <p>Its only job is to give the Dusk Zombie a renderer so it is drawn with its own texture instead
 * of the default missing-model fallback. It goes through the Fabric {@link EntityRendererRegistry}
 * because vanilla's {@code EntityRenderers#register} is still package-private on Minecraft 1.21.7.
 */
public class WeakerDayZombieClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.DUSK_ZOMBIE, DuskZombieRenderer::new);
	}
}
