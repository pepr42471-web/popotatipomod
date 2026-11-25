/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.client.renderer.PopotatipoRenderer;
import net.popotatipodevs.popotatipomod.client.renderer.GenadiGorinShooterRenderer;
import net.popotatipodevs.popotatipomod.client.renderer.GenadiGorinRenderer;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class PopotatipomodModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(PopotatipomodModEntities.POPOTATIPO.get(), PopotatipoRenderer::new);
		event.registerEntityRenderer(PopotatipomodModEntities.GENADI_GORIN.get(), GenadiGorinRenderer::new);
		event.registerEntityRenderer(PopotatipomodModEntities.FLYING_HAMMER.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(PopotatipomodModEntities.GENADI_GORIN_SHOOTER.get(), GenadiGorinShooterRenderer::new);
	}
}